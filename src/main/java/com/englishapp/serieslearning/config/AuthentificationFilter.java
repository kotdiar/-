package com.englishapp.serieslearning.config;

import com.englishapp.serieslearning.entity.Admin;
import com.englishapp.serieslearning.entity.Token;
import com.englishapp.serieslearning.entity.User;
import com.englishapp.serieslearning.repository.TokenRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.WebUtils;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Component
public class AuthentificationFilter extends OncePerRequestFilter {


    @Autowired
    TokenRepository tokenRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        Cookie tokenCookies = WebUtils.getCookie(request, "Authorization");

        if (tokenCookies == null) {
            filterChain.doFilter(request, response);
            return;
        }

        Optional<Token> token = tokenRepository.findByValue(tokenCookies.getValue());

        if (token.isEmpty()) {
            ResponseCookie expired = ResponseCookie.from("Authorization", "")
                    .httpOnly(true)
                    .secure(false)
                    .path("/")
                    .maxAge(0)
                    .sameSite("Lax")
                    .build();

            response.addHeader(HttpHeaders.SET_COOKIE, expired.toString());
            filterChain.doFilter(request, response);
            return;
        }

        User user = token.get().getUser();

        String role = switch (user) {
            case Admin a -> "ROLE_ADMIN";
            default -> "ROLE_USER";
        };

        List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(role));

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                user,
                null,
                authorities
        );

        SecurityContextHolder.getContext().setAuthentication(authToken);

        filterChain.doFilter(request, response);

    }
}
