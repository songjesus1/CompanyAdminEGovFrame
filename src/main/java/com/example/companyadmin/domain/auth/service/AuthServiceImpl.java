package com.example.companyadmin.domain.auth.service;

import com.example.companyadmin.domain.auth.dto.login.LoginRequest;
import com.example.companyadmin.domain.auth.dto.login.LoginResponse;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.repository.AdminUserAuthRepository;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.global.config.security.JwtTokenProvider;
import com.example.companyadmin.global.error.CustomException;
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
    public LoginResponse login(LoginRequest request) {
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

            return new LoginResponse(accessToken, refreshToken);
        }

        //유저가 없거나 password가 일치하지 않음
        throw new CustomException(INVALID_LOGIN_CREDENTIALS);
    }
}
