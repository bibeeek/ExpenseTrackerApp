package com.bibek.expencetracker.Security;

import com.bibek.expencetracker.Entity.User;
import com.bibek.expencetracker.Repository.UserRepository;
import com.bibek.expencetracker.Services.AuthUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;
    private final AuthUtil authUtil;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("incoming request: {}",request.getRequestURI());

        final String requestTokenHeader= request.getHeader("Authorization");
        if (requestTokenHeader==null || !requestTokenHeader.startsWith("Bearer")){
            filterChain.doFilter(request,response);
            return;
        }
        String token= requestTokenHeader.split("Bearer")[1];
        //Bearer asdksvjndkjvnd..sfsdf.sfsf 1st index

        String username= authUtil.getUserNameFromToken( token);
        if (username!=null&& SecurityContextHolder.getContext().getAuthentication()==null){

            User user=userRepository.findByEmail(username).orElseThrow();
            UsernamePasswordAuthenticationToken token1=new UsernamePasswordAuthenticationToken(user,null,null);
            SecurityContextHolder.getContext().setAuthentication(token1);
        }
        filterChain.doFilter(request,response);


    }
}
