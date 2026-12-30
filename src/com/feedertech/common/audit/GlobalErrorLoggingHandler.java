package com.feedertech.common.audit;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

/**
 * 2-Nov-2026 (Error Log): sees every exception that reaches the MVC layer and records it in public.error_log - and changes nothing else.
 * <p>
 * Why a {@link HandlerExceptionResolver} and not a third {@code @RestControllerAdvice}: the application already has two advices that both handle
 * {@code Exception} ({@code ExceptionHandlerController} answers HTTP 202 {@code {success:false, message:"Error:Please Try Again"}}, {@code PageErrorHandler}
 * answers the error pages). Spring uses the FIRST advice that matches, so another one for {@code Exception} would either never run or would replace the
 * answer every screen of the application relies on. A resolver with the highest precedence runs first, records the exception, returns {@code null}
 * ("not handled here") and lets the advices build the answer exactly as before - the same pattern as Spring Boot's own {@code DefaultErrorAttributes}.
 * It also sees the exceptions that the advices handle, which a plain {@code @ExceptionHandler} would not.
 */
@Component
public class GlobalErrorLoggingHandler implements HandlerExceptionResolver, Ordered {

	@Autowired
	private ErrorLogCapture capture;

	@Override
	public int getOrder() {
		return Ordered.HIGHEST_PRECEDENCE + 5;   // after Boot's DefaultErrorAttributes (HIGHEST_PRECEDENCE), before the composite that holds the advices
	}

	@Override
	public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
		try {
			capture.captureException(request, handler, ex);
		} catch (Throwable ignored) {
			// recording a failure must never become a second failure
		}
		return null;
	}
}
