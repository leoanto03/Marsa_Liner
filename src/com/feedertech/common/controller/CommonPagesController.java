package com.feedertech.common.controller;

import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.HandlerMapping;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogUtil;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterService;

@Controller
public class CommonPagesController {

	@Autowired
	CommonUtilityService commonUtilityService;

	@Autowired
	AuditLogUtil auditLogUtil;

	@Autowired
	UserMasterService userMasterService;

	@RequestMapping(value = "/keepalive", method = RequestMethod.GET)
	public @ResponseBody boolean keepAlive() {
		boolean keepAlive = false;

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (userDetails != null) {
			keepAlive = true;
		}
		return keepAlive;
	}

	@RequestMapping(value = "/userdetailsjson", method = RequestMethod.GET)
	public @ResponseBody UserDetail userDetailsJson() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return userDetails;
	}

	@RequestMapping(value = "logout", method = RequestMethod.GET)
	@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
	public ModelAndView invalidateSession(HttpServletRequest request) throws ServletException {
		ModelAndView mvLoginLayout = new ModelAndView("layout/login");
		System.out.println("Log Out!");
		mvLoginLayout.addObject("Reason", "Session Timeout");
		request.logout();
		System.out.println("Log Out1!");
		return mvLoginLayout;
	}

	//customelogin
	
	@RequestMapping(value = "customerlogin", method = RequestMethod.GET)
	@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
	public ModelAndView customerloginPage(HttpServletRequest request, HttpServletResponse response) throws ServletException {
		ModelAndView mvLoginLayout = new ModelAndView("layout/customerlogin");
		request.logout();
		return mvLoginLayout;
	}
	
	@RequestMapping(value = "login", method = RequestMethod.GET)
	@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
	public ModelAndView loginPage(HttpServletRequest request, HttpServletResponse response) throws ServletException {
		ModelAndView mvLoginLayout = new ModelAndView("layout/login");
		request.logout();
		return mvLoginLayout;
	}

	@RequestMapping(value = "views/**", method = RequestMethod.GET)
	public ModelAndView getFoo(final HttpServletRequest request) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String path = (String) request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE);
		Map<String, String> listUrlFormCodeMap = userDetails.getListUrlFormCodeMap();
		Map<String, String> addUrlFormCodeMap = userDetails.getAddUrlFormCodeMap();
		String formCode = "";

		if (listUrlFormCodeMap.containsKey(path)) {
			formCode = listUrlFormCodeMap.get(path);
		}
		if (formCode == null || formCode.isEmpty()) {
			if (addUrlFormCodeMap.containsKey(path)) {
				formCode = addUrlFormCodeMap.get(path);
			}
		}

		String bestMatchPattern = (String) request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE);
		AntPathMatcher apm = new AntPathMatcher();
		String finalPath = apm.extractPathWithinPattern(bestMatchPattern, path);
		ModelAndView mv = new ModelAndView(finalPath);
		mv.addObject("form_code", formCode);
		return mv;
	}

}
