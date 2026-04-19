package com.practice.taskandprojectmanager.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ApiKeyInterceptor implements HandlerInterceptor {

    @Value("${api.key}")
    private String apiKeyValue;

    private static final String API_KEY_HEADER="X-API-KEY";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception
    {
        String method=request.getMethod();

        if(isWriteMethod(method)) {

            String apiKey=request.getHeader(API_KEY_HEADER);

            if(apiKey==null || !apiKey.equals(apiKeyValue)) {

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

                response.setContentType("application/json");

                response.getWriter().write("{\"error\":\"Missing or invalid API key.\"}");

                return false;
            }
        }

        return true;
    }

    private boolean isWriteMethod(String method)
    {
        return method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("DELETE");
    }
}