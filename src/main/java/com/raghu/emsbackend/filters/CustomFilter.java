package com.raghu.emsbackend.filters;

import jakarta.servlet.*;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("Custom Filter before doFilter");
        filterChain.doFilter(servletRequest, servletResponse);
        System.out.println("Custom Filter after doFilter");
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
