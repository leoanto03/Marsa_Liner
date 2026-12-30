package com.feedertech.master.user;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

public class LoggingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        if ("HEAD".equalsIgnoreCase(req.getMethod())) {
            System.out.println("<<<<<<<<<<<<< LoggingFilter HEAD request received: " + req.getMethod() + ", URI: " + req.getRequestURI()+" >>>>>>>>>>>>");
            // Optional: you can respond early or just log and continue
        }
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
