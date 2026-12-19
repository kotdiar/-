package com.englishapp.serieslearning.config;

import com.englishapp.serieslearning.entity.Admin;
import com.englishapp.serieslearning.entity.User;
import com.englishapp.serieslearning.exception.BadRequestException;
import com.englishapp.serieslearning.exception.NotFoundException;
import com.englishapp.serieslearning.repository.TokenRepository;
import com.englishapp.serieslearning.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.WebUtils;

import java.io.IOException;
import java.util.List;

@Component
public class AuthentificationFilter extends OncePerRequestFilter {


    @Autowired
    TokenRepository tokenRepository;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        Cookie tokenCookies = WebUtils.getCookie(request, "Authorization");

        if (tokenCookies == null && SecurityContextHolder.getContext().getAuthentication() == null) {
            filterChain.doFilter(request, response);
            return;
        }

        User user = tokenRepository.findByValue(tokenCookies.getValue()).orElseThrow(
                () -> new NotFoundException("Пользователь не найден")).getUser();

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
