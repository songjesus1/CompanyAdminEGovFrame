package com.example.companyadmin.domain.auth.service;

import com.example.companyadmin.domain.auth.dto.login.LoginRequest;
import com.example.companyadmin.domain.auth.dto.login.TokenResponse;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.repository.AdminUserAuthRepository;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.global.config.security.JwtTokenProvider;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

import static com.example.companyadmin.global.config.security.AuthUtils.resolveToken;
import static com.example.companyadmin.global.error.ErrorCode.INVALID_LOGIN_CREDENTIALS;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthServiceImpl extends EgovAbstractServiceImpl implements AuthService{
    private final AdminUserRepository adminUserRepository;
    private final AdminUserAuthRepository adminUserAuthRepository;

    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public TokenResponse login(LoginRequest request) {
        //사번으로 유저를 먼저 찾는다.
        AdminUser adminUser = adminUserRepository.findByUserNumberEqualsAndUseYnEquals(
                request.userNumber(), "Y"
        );
        //유저 유무와 password 비교
        if(
            adminUser != null
            && passwordEncoder.matches(request.password(), adminUser.getPassword())
        ){
            //토큰 발급 과정
            List<String> authCodes = adminUserAuthRepository.findAuthCodesByAdminUserId(adminUser.getId());
            List<SimpleGrantedAuthority> authorities = authCodes.stream()
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());
            Authentication authentication = new UsernamePasswordAuthenticationToken(
                    adminUser.getUserNumber(),
                    null,
                    authorities
            );

            String accessToken = jwtTokenProvider.createAccessToken(authentication);
            String refreshToken = jwtTokenProvider.createRefreshToken(authentication);

            return new TokenResponse(accessToken, refreshToken);
        }

        //유저가 없거나 password가 일치하지 않음
        throw new CustomException(INVALID_LOGIN_CREDENTIALS);
    }

    @Override
    public TokenResponse tokenRefresh(HttpServletRequest request) {
        // request Header에서 refresh Token을 가져온다.
        String refreshToken = resolveToken(request);

        // Refresh Token 서명 및 만료 시간 검증
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            throw new CustomException(ErrorCode.INVALID_TOKEN);
        }

        // 토큰에서 사번 추출 후 DB 사용자 조회
        String userNumber = jwtTokenProvider.getSubject(refreshToken);
        //활성화된 사용자 중 사번이 맞는 사용자가 있는지 체크
        AdminUser user = adminUserRepository.findByUserNumberEqualsAndUseYnEquals(userNumber, "Y");

        // 사용자가 없다면 인증 예외 반환
        if (user == null) {
            throw new CustomException(ErrorCode.INVALID_TOKEN);
        }

        // 최신 권한 목록을 다시 조회하여 새로운 Authentication 객체 생성
        List<String> authCodes = adminUserAuthRepository.findAuthCodesByAdminUserId(user.getId());
        List<SimpleGrantedAuthority> authorities = authCodes.stream()
                .map(SimpleGrantedAuthority::new)
                .toList();

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                user.getUserNumber(),
                null,
                authorities
        );

        // 새로운 Access Token & Refresh Token 동시 발급 (Refresh Token Rotation)
        String newAccessToken = jwtTokenProvider.createAccessToken(authentication);
        String newRefreshToken = jwtTokenProvider.createRefreshToken(authentication);

        return new TokenResponse(newAccessToken, newRefreshToken);
    }
}
