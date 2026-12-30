package com.feedertech.master.user;

import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

@Component
public class UserLoginFailureHandler implements AuthenticationFailureHandler {

	@Override
	public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException exception) throws IOException, ServletException {
		// TODO Auto-generated method stub

		request.getSession().setAttribute("SPRING_SECURITY_LAST_EXCEPTION", exception);
		System.out.print("/MARSALINER/login?error=" + URLEncoder.encode(exception.getMessage(), "UTF-8"));
		response.sendRedirect("/MARSALINER/login?error=" + URLEncoder.encode(exception.getMessage(), "UTF-8"));
	}

}
