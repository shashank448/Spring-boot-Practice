package com.example.SpringBootConceptsPractice.JWT;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;


    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String jwtToken = request.getHeader("token");
        boolean result = jwtUtil.validateToken(jwtToken);
        if(!result) {
            response.getWriter().write("Invalid Token");
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
        }
        return result;
    }

}
