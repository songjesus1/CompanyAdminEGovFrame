/* /js/common/api.js */

window.ApiClient = window.ApiClient || {};

// layout.tag에서 주입받은 .env 기반 URL 사용
ApiClient.BASE_URL = (window.APP_CONFIG && window.APP_CONFIG.API_BASE_URL) || '';

(function($) {
    let isRefreshing = false;   // 현재 토큰 재발급 진행 중 여부
    let failedQueue = [];       // 재발급 완료를 기다리는 요청 대기열

    // 대기열에 쌓인 요청들을 일괄 재실행하거나 에러 처리하는 함수
    function processQueue(error, newToken) {
        failedQueue.forEach(function(prom) {
            if (error) {
                prom.reject(error);
            } else {
                prom.resolve(newToken);
            }
        });
        failedQueue = [];
    }

    // 로그아웃 및 로그인 페이지 이동 공통 처리
    function forceLogout() {
        localStorage.removeItem('accessToken');
        localStorage.removeItem('refreshToken');
        alert('인증이 만료되었습니다. 다시 로그인해 주세요.');
        location.href = '/auth/login';
    }

    // 요청 전 인터셉터: URL 결합 및 Access Token 자동 주입
    $.ajaxPrefilter("*", function(options, originalOptions, jqXHR) {
        // 이미 재시도 중인 요청(_retry)은 URL 중복 결합 방지
        if (!originalOptions._retry && options.url && options.url.indexOf('http') !== 0) {
            options.url = ApiClient.BASE_URL + options.url;
        }

        // 재발급 API 자체가 아닌 경우에만 Access Token 헤더 첨부
        if (!options.isRefreshRequest) {
            let token = localStorage.getItem('accessToken');
            if (token) {
                jqXHR.setRequestHeader('Authorization', 'Bearer ' + token);
            }
        }
    });

    // 공통 API 호출 래퍼 (401 감지 및 자동 재시도 지원)
    ApiClient.request = function(options) {
        let deferred = $.Deferred();

        $.ajax(options)
            .done(function(data, textStatus, jqXHR) {
                deferred.resolve(data, textStatus, jqXHR);
            })
            .fail(function(jqXHR, textStatus, errorThrown) {
                // 401 에러이고, 재발급 요청 자체가 아니며, 아직 재시도하지 않은 요청인 경우
                if (jqXHR.status === 401 && !options.isRefreshRequest && !options._retry) {

                    // 이미 다른 요청이 토큰 재발급을 진행 중이라면 대기열에 넣고 기다림
                    if (isRefreshing) {
                        failedQueue.push({
                            resolve: function() {
                                options._retry = true;
                                $.ajax(options).done(deferred.resolve).fail(deferred.reject);
                            },
                            reject: function(err) {
                                deferred.reject(err);
                            }
                        });
                        return;
                    }

                    // 첫 번째 401 요청이 재발급 프로세스 시작
                    options._retry = true;
                    isRefreshing = true;

                    let refreshToken = localStorage.getItem('refreshToken');
                    if (!refreshToken) {
                        isRefreshing = false;
                        forceLogout();
                        return deferred.reject(jqXHR, textStatus, errorThrown);
                    }

                    // Refresh Token 재발급 API 호출 (백엔드 명세에 맞게 경로/헤더 수정)
                    $.ajax({
                        url: '/api/auth/refresh',
                        method: 'POST',
                        isRefreshRequest: true,
                        headers: {
                            'Authorization': 'Bearer ' + refreshToken
                        }
                    })
                        .done(function(res) {
                            // 백엔드 응답 구조(res.data.accessToken 등)에 맞게 추출
                            let newAccessToken = res.data && res.data.accessToken;
                            let newRefreshToken = res.data && res.data.refreshToken;

                            if (newAccessToken) {
                                localStorage.setItem('accessToken', newAccessToken);
                                if (newRefreshToken) {
                                    localStorage.setItem('refreshToken', newRefreshToken);
                                }

                                // 대기 중이던 다른 API 요청들도 모두 재실행
                                processQueue(null, newAccessToken);

                                // 현재 실패했던 원래 요청 재실행
                                $.ajax(options).done(deferred.resolve).fail(deferred.reject);
                            } else {
                                processQueue(new Error('Invalid token response'), null);
                                forceLogout();
                            }
                        })
                        .fail(function(refreshErr) {
                            // Refresh Token마저 만료된 경우 강제 로그아웃
                            processQueue(refreshErr, null);
                            forceLogout();
                            deferred.reject(refreshErr);
                        })
                        .always(function() {
                            isRefreshing = false;
                        });

                } else {
                    // 401 이외의 일반 에러(400, 403, 500 등)는 그대로 실패 처리
                    deferred.reject(jqXHR, textStatus, errorThrown);
                }
            });

        return deferred.promise();
    };
})(jQuery);
