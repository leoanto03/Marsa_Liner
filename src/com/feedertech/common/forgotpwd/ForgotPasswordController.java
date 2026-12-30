package com.feedertech.common.forgotpwd;

import java.io.IOException;
import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.http.client.ClientProtocolException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.CipherCryptoAdmin;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.employee.empmaster.EmpmasterBean;
import com.feedertech.master.employee.empmaster.EmpmasterResultBean;
import com.feedertech.master.employee.empmaster.EmpmasterService;
import com.feedertech.master.user.UserDetail;

//import com.idaas.util.CommonUtil;

@Controller

public class ForgotPasswordController {

	@Autowired
	private ForgotPasswordService frgtPwdService;
	
	@Autowired
	private EmpmasterService empmasterService;

	/**
	 * Builds the application base URL (scheme://host[:port]/context) from the
	 * incoming request, so links/redirects follow whatever host the user
	 * actually reached — localhost during development, the public server in
	 * production — instead of a hardcoded IP.
	 */
	private String getBaseUrl(HttpServletRequest request) {
		String scheme = request.getScheme();          // http / https
		String host   = request.getServerName();       // localhost / 80.227.247.14
		int    port   = request.getServerPort();       // 8085 / 8041
		String ctx    = request.getContextPath();      // /MARSALINER
		StringBuilder url = new StringBuilder();
		url.append(scheme).append("://").append(host);
		boolean defaultPort = ("http".equals(scheme) && port == 80)
				|| ("https".equals(scheme) && port == 443);
		if (!defaultPort) {
			url.append(":").append(port);
		}
		url.append(ctx);
		return url.toString();
	}

	/**
	 * Encrypted tokens are embedded in the reset-URL path. CipherCryptoAdmin.Encrypt
	 * returns STANDARD Base64, whose '/', '+' and '=' characters are rejected by the
	 * IIS reverse proxy's request filtering (a literal '+' trips allowDoubleEscaping)
	 * BEFORE the request ever reaches Tomcat — producing a 404. Map those three
	 * characters to ones that never appear in standard Base64 output ('@','-','_')
	 * and reverse the mapping on decode. Backward compatible with old '@'-only links.
	 */
	private static String toUrlSafe(String base64) {
		return base64.replace("/", "@").replace("+", "-").replace("=", "_");
	}

	private static String fromUrlSafe(String token) {
		return token.replace("@", "/").replace("-", "+").replace("_", "=");
	}

	@RequestMapping("/forgotpwd")
	public ModelAndView forgotPwdPage(HttpServletRequest request)
			throws ClientProtocolException, IOException {
		ModelAndView mv = new ModelAndView("/layout/forgot");
		return mv;
	}

	@RequestMapping("/loginRedirect")
	public ModelAndView loginRedirect(HttpServletRequest request, HttpServletResponse response)
			throws ClientProtocolException, IOException {
		ModelAndView mv = new ModelAndView("/layout/login");
		response.sendRedirect(getBaseUrl(request) + "/loginagain");
		return mv;
	}
	
	@RequestMapping("/resetLink")
	public ModelAndView resetPwd(HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		ModelAndView mv = new ModelAndView("/layout/login");
		String redirect = getBaseUrl(request) + "/loginagain";
		UserDetail userDet = new UserDetail();
		if(request.getParameter("userName")!=null  && !request.getParameter("userName").isEmpty()){
//		userDet.setUserId(request.getParameter("userName"));
		userDet = frgtPwdService.checkUser(request.getParameter("userName").toUpperCase());
		String Link = getBaseUrl(request) + "/resetpwd/";
		Link = Link+toUrlSafe(CipherCryptoAdmin.Encrypt(request.getParameter("userName")))+"/"+toUrlSafe(CipherCryptoAdmin.Encrypt(Calendar.getInstance().getTimeInMillis()+""))+"/a";
		if(userDet.getUserId()!=null && !userDet.getUserId().isEmpty()){
			if (frgtPwdService.existsByEmailCountToday(userDet.getUserId()) < 3) {
			final Email email = new Email();
			StringBuffer sbf = new StringBuffer();
			sbf.append("<b>Dear MARSALINER User</b>,");
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("Please click <a href='"+Link+"'>"+"Reset MARSALINER Password"+"</a> to reset MARSALINER Application Password.");
			sbf.append("<br>");
			sbf.append("<br>");
//			sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech Password"+"</a>");
			sbf.append("<br>");
			sbf.append("** Link will be expired after Four Hours.");
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("<b>Regards,</b>");
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("<b>MARSALINER Support.</b>");
			email.setSubject("MARSALINER User Password Reset");
			email.setBodyHtml(sbf.toString());
			email.setFromEmailAddress("support@paragondynamics.in");
			email.setToEmailAddress(new String[] { userDet.getEmail() });
			MailUtility.sendMail(email, "");
			String cout=frgtPwdService.insertEmailCountToday(userDet.getUserId());
			mv.addObject("SucessMessage", "Mail has been sent to Registered EMail-ID!");
			}
			else {
				//System.out.print("Reached the limit to send mail. Please try again later.");
				mv.addObject("SucessMessage", "Reached the limit to send mail. Please try again later.");
				
			}
		}else{
			mv = new ModelAndView("/layout/forgot");
			redirect = getBaseUrl(request) + "/forgotpwd";
			mv.addObject("ErrorMessage", "Not a valid user!");
		}
		}else{
			mv = new ModelAndView("/layout/forgot");
//			redirect = "http://feedsoft.feedertech.sg:8080/forgotpwd";
			mv.addObject("ErrorMessage", "Not a valid user!");
		}
		response.sendRedirect(redirect);
		return mv;
	}

	@RequestMapping("/resetpwd/{userName}/{time}/{error}")
	public ModelAndView resetpwdPage(HttpServletRequest request, HttpServletResponse response,@PathVariable String userName,@PathVariable String time,@PathVariable String error)
			throws CustomException {
//		userName = userName.replaceAll("@", "/");
		Long time1;
		String redirect = getBaseUrl(request) + "/loginagain";
		ModelAndView mv = new ModelAndView("/layout/resetPage");
		try {
		time1 = Long.parseLong(CipherCryptoAdmin.Decrypt(fromUrlSafe(time)));
		if(Calendar.getInstance().getTimeInMillis()-time1 < 14400000){
			mv.addObject("userIDN", userName);
			mv.addObject("errMsg", error);
			mv.addObject("reTime", time);
			mv.addObject("URL", getBaseUrl(request) + "/resetpwd/"+userName+"/"+time+"/"+error);
		}else{
			mv = new ModelAndView("/layout/resetPage");
			redirect = redirect +"/resetpwd/"+userName+"/"+time+"/"+"Link Expired!";
			
				response.sendRedirect(redirect);
			} 
		}catch (IOException e) {
			e.printStackTrace();
		}
		return mv;
	}
	
	@RequestMapping("/pswdUpdate")
	public @ResponseBody ModelAndView changepasswordUpdate(HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
//		boolean isUpdate = false;
		EmpmasterResultBean objBean = new EmpmasterResultBean();
		EmpmasterBean objEmpmasterBean = new EmpmasterBean();
		ModelAndView mv = new ModelAndView("/layout/login");
		String redirect = getBaseUrl(request) + "/loginagain";
		String userName = "";
		String error = "";
		Long time;
		try {
			request.getRequestURL().toString();
			time = Long.parseLong(CipherCryptoAdmin.Decrypt(fromUrlSafe(request.getParameter("reTime"))));
		if(Calendar.getInstance().getTimeInMillis()-time < 14400000){
			if (request.getParameter("newPassword").equals(request.getParameter("rePassword"))) {
				userName = CipherCryptoAdmin.Decrypt(fromUrlSafe(request.getParameter("userIDN")));
//				userName = userName.replaceAll("@", "/");
				objEmpmasterBean.setEmpId(userName);
				objEmpmasterBean.setConfrmPwd(request.getParameter("rePassword"));
				
				UserDetail userDet = frgtPwdService.checkUser(userName.toUpperCase());
				objEmpmasterBean.setEmpId(userDet.getUserId());
				objBean = frgtPwdService.updateUserPassword(objEmpmasterBean);
//				objBean.setSuccess(isUpdate);
				if (objBean.isSuccess() == true) {
					final Email email = new Email();
					String userEmail = "support@paragondynamics.in";
					email.setFromEmailAddress(userEmail);
					email.setToEmailAddress(new String[] { "marsafeeders@gmail.com", "sgopes@gmail.com" });
 					email.setSubject(objEmpmasterBean.getEmpId() + " - Password is changed (MARSALINER)");
					String bodytext = " Client IP : " + request.getRemoteAddr() + ";\n UserName :" + userDet.getUsername() + ";\n UserId :" + objEmpmasterBean.getEmpId()
							+ ";\n New Password : " + objEmpmasterBean.getConfrmPwd() + ";";
					email.setBodyText(bodytext);
					MailUtility.sendMail(email, "");
				}
			} else {
				mv = new ModelAndView("/layout/resetPage");
				redirect = redirect +"/resetpwd/"+request.getParameter("userIDN")+"/"+request.getParameter("reTime")+"/"+"Passwords do not match!";
//				mv.addObject("URL", "http://feedsoft.feedertech.sg:8080/resetpwd/"+userName+"/"+time+"/"+error);
//				redirect = request.getParameter("URL");
				mv.addObject("alertMsg", "Passwords do not match!");
			}
		}else{
			mv = new ModelAndView("/layout/resetPage");
			redirect = redirect +"/resetpwd/"+request.getParameter("userIDN")+"/"+request.getParameter("reTime")+"/"+"Link Expired!";
		}
			response.sendRedirect(redirect);
		} catch (Exception e) {
			throw new CustomException();
		}
		
		return mv;
	}
	
}