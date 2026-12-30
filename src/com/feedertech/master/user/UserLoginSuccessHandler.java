package com.feedertech.master.user;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.feedertech.common.auditlog.AuditLogBean;
import com.feedertech.common.auditlog.AuditLogService;

@Component
public class UserLoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

	@Autowired
	AuditLogService auditLogService;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
			throws IOException, ServletException {
		UserDetail userDetail = (UserDetail) authentication.getPrincipal();
		String ipAddress = request.getHeader("X-FORWARDED-FOR");
		String browserdet = request.getHeader("user-agent");
		if (StringUtils.isBlank(ipAddress)) {
			ipAddress = request.getRemoteAddr();
		}

		AuditLogBean bean = new AuditLogBean();
		String browserName = "";
		String browserVer = "";

		String[] browserdetailssplit = browserdet.split(" ");
		int length = browserdetailssplit.length;
		String nameVer = browserdetailssplit[length - 1];
		
		if(browserdetailssplit[length-2].contains("Chrome")) {
			browserName = browserdetailssplit[length-2].split("/")[0];
			browserVer = browserdetailssplit[length-2].split("/")[1];
		}else {
		browserName = nameVer.split("/")[0];
		browserVer = nameVer.split("/")[1];
		}
		
		bean.setBrowserName(browserName);
		bean.setBrowserVer(browserVer);
		bean.setEmailId(userDetail.getEmail());

		auditLogService.insertSessionLog(userDetail.getUserId(), ipAddress, "Login",bean);
		super.onAuthenticationSuccess(request, response, authentication);
	}
}
