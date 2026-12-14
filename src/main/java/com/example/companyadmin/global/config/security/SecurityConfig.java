package com.example.companyadmin.global.config.security;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtTokenProvider jwtTokenProvider;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**", "/favicon.ico").permitAll()
                        .requestMatchers("/", "/auth/login", "/api/auth/**").permitAll()
                        // Swagger UI 접근 허용 경로 추가
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        // 컴포넌트 테스트 페이지 접근 허용 경로 추가
                        .requestMatchers("/test/**").permitAll()

                        // 세부 권한 코드(detail_code_id) 기반 경로 접근 제어
                        .requestMatchers("/api/approval/proposal-write/**").hasAuthority("APPROVAL_WRITE")
                        .requestMatchers("/api/approval/pending/**").hasAuthority("APPROVAL_PENDING_READ")
                        .requestMatchers("/api/approval/history/**").hasAuthority("APPROVAL_HISTORY_READ")
                        .requestMatchers("/api/asset/manager/**").hasAuthority("ASSET_ALL_READ")
                        .requestMatchers("/api/asset/retention/**").hasAuthority("ASSET_MY_READ")
                        .requestMatchers("/api/system/users/**").hasAuthority("USER_ROLE_MANAGE")
                        .requestMatchers("/api/system/codes/**").hasAuthority("COMMON_CODE_MANAGE")

                        .requestMatchers("/api/**").authenticated()
                        .anyRequest().permitAll()
                )

                // 인증 실패(401) 및 권한 부족(403) JSON 응답 처리 추가
                .exceptionHandling(exception -> exception
                        // 토큰 없음 / 만료 / 위조 시 -> 401 Unauthorized 반환
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write(
                                    "{\"success\":false,\"code\":\"AUTH_002\",\"message\":\"인증이 필요하거나 토큰이 만료되었습니다.\"}"
                            );
                        })
                        // 토큰은 유효하지만 권한(예: ROLE_ADMIN)이 없을 때 -> 403 Forbidden 반환
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write(
                                    "{\"success\":false,\"code\":\"AUTH_003\",\"message\":\"접근 권한이 없습니다.\"}"
                            );
                        })
                )
                .addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}



