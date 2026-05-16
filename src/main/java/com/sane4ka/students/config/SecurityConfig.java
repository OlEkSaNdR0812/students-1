package com.sane4ka.students.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.authority.mapping.GrantedAuthoritiesMapper;
import org.springframework.security.oauth2.core.oidc.user.OidcUserAuthority;
import org.springframework.security.web.SecurityFilterChain;

import java.util.*;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, GrantedAuthoritiesMapper authoritiesMapper) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/students/**").hasAnyRole("ADMIN", "CUSTOMER")
                        .anyRequest().authenticated()
                )
                .oauth2Login(oauth2 -> oauth2
                        // ВИПРАВЛЕНО: передаємо з параметрів методу filterChain
                        .userInfoEndpoint(userInfo -> userInfo.userAuthoritiesMapper(authoritiesMapper))
                        .defaultSuccessUrl("/students", true)
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("http://localhost:8180/realms/students_realm/protocol/openid-connect/logout?redirect_uri=http://localhost:8080/")
                );

        return http.build();
    }

    @Bean
    public GrantedAuthoritiesMapper userAuthoritiesMapper() {
        return (authorities) -> {
            Set<GrantedAuthority> mappedAuthorities = new HashSet<>();
            authorities.forEach(authority -> {
                if (authority instanceof OidcUserAuthority oidcAuth) {
                    // ВИПРАВЛЕНО: перемкнулися на getUserInfo(), щоб точно бачити realm_access
                    var userInfo = oidcAuth.getUserInfo();

                    if (userInfo != null) {
                        Map<String, Object> realmAccess = userInfo.getClaim("realm_access");
                        if (realmAccess != null && realmAccess.containsKey("roles")) {
                            List<String> roles = (List<String>) realmAccess.get("roles");

                            // .toUpperCase() захищає від розбіжностей у регістрі ("admin" -> "ADMIN")
                            roles.forEach(role -> mappedAuthorities.add(
                                    new SimpleGrantedAuthority("ROLE_" + role.toUpperCase())
                            ));
                        }
                    }
                }
            });
            return mappedAuthorities;
        };
    }
}