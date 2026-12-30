package com.feedertech.common.util;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class ExceptionHandlerController {

	private static final Logger LOG = LoggerFactory.getLogger(ExceptionHandlerController.class);

	@ExceptionHandler(CustomException.class)
	@ResponseBody
	public BasicResultBean handleCustomException(CustomException ex) {
		LOG.error("Custom exception handler executed", ex);
		BasicResultBean result = new BasicResultBean();
		result.setMessage(ex.getCustomMessage());
		result.setSuccess(false);
		result.setType("error");
		return result;
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	@ResponseStatus(value = HttpStatus.ACCEPTED)
	@ResponseBody
	public BasicResultBean handleIntegrityException(Exception ex) {
		LOG.error("DataIntegrityViolationException handler executed", ex);
		BasicResultBean result = new BasicResultBean();
		result.setMessage("Record can not be deleted - related records exist");
		result.setSuccess(false);
		result.setType("error");
		return result;
	}

	@ExceptionHandler(Exception.class)
	@ResponseStatus(value = HttpStatus.ACCEPTED)
	@ResponseBody
	public BasicResultBean handleException(Exception ex) {
		LOG.error("Generic Exception handler executed", ex);
		BasicResultBean result = new BasicResultBean();
		result.setMessage("Error:Please Try Again");
		result.setSuccess(false);
		result.setType("error");
		return result;
	}
	
	@ExceptionHandler(IOException.class)
	@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
	public Object exceptionHandler(IOException e) {
	    if (StringUtils.containsIgnoreCase(ExceptionUtils.getRootCauseMessage(e), "Broken pipe")) { 
	      return null;        //socket is closed, cannot return any response    
	    } else {
	      return new HttpEntity<>(e.getMessage()); 
	    }
	}
}
