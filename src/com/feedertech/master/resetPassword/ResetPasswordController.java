package com.feedertech.master.resetPassword;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.employee.empmaster.EmpmasterResultBean;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/password")
public class ResetPasswordController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ResetPasswordController.class);
	@Autowired
	ResetPasswordService objResetPasswordService;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody ResetPasswordResultBean submitNewPassWord(@RequestBody ResetPasswordBean objResetPasswordBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		ResetPasswordResultBean objResetPasswordResultBean = new ResetPasswordResultBean();
		try {

			String regex = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%]).{8,20}$";
			objResetPasswordResultBean = passCheck(objResetPasswordBean.getPwdName(), regex);

			if (objResetPasswordResultBean.isSuccess()) {
				isSuccess = objResetPasswordService.submitNewPassWord(objResetPasswordBean);
				objResetPasswordResultBean.setSuccess(isSuccess);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				final Email email = new Email();
				String userEmail = "support@paragondynamics.in";
				email.setFromEmailAddress(userEmail);
				email.setToEmailAddress(new String[] { "marsafeeders@gmail.com", "sgopes@gmail.com" });
				email.setSubject(userDetails.getUserId() + " - Password is changed (MARSALINER)");
				String bodytext = " Client IP : " + request.getRemoteAddr() + ";\n UserName :"
						+ userDetails.getUsername() + ";\n UserId :" + userDetails.getUserId() + ";\n New Password : " + objResetPasswordBean.getPwdName();
						
				email.setBodyText(bodytext);

				// Send the notification mail off the request thread so the
				// Reset Password response returns immediately instead of
				// blocking on the SMTP call.
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							MailUtility.sendMail(email, "");
						} catch (Exception mailEx) {
							mailEx.printStackTrace();
						}
					}
				}, "ResetPassword-MailSender").start();

			} else {
				objResetPasswordResultBean.setSuccess(isSuccess);
				objResetPasswordResultBean.setMessage(objResetPasswordResultBean.getMessage());
			}

		} catch (Exception e) {
			// LOGGER.error("Error", e);

			throw new CustomException();
		}

		return objResetPasswordResultBean;
	}
	
	
	public ResetPasswordResultBean passCheck(String password,String regex)
    {
		ResetPasswordResultBean bean = new ResetPasswordResultBean();
		 Pattern pattern = Pattern.compile(regex);
	     Matcher matcher = pattern.matcher(password);
	     System.out.print(matcher);
	     
		if(!matcher.matches()) {
 		String regex1 = "^(?=.*[a-z]).+$";
		if (password.matches(regex1)) {
			String regex2 = "^(?=.*[A-Z]).+$";
			if (password.matches(regex2)) {
				String regex3 = "^(?=.*\\d).+$";
				if (password.matches(regex3)) {
					String regex4 = "^(?=.*[@#$%]).+$"; 
					if (password.matches(regex4)) {
						String regex5 = "^(\\w{8,20}).+$"; 
						if (password.matches(regex5)) {
						bean.setSuccess(true);
						bean.setMessage("");
						} else {
							bean.setMessage("Password Should contain Minimum of 8 Letters, Maximum of 20 Letters!");
							bean.setSuccess(false);
						}
					} else {
						bean.setMessage("Password Should Contain atleast One Special Characters like @#$% !");
						bean.setSuccess(false);
					}
				} else {
					bean.setMessage("Password Should Contain Numbers!");
					bean.setSuccess(false);
				}
			} else {
				bean.setMessage("Password should have Aleast One Capital Letter!");
				bean.setSuccess(false);
			}
		} else {
			bean.setMessage("Password should have Aleast One Small Letter!");
			bean.setSuccess(false);
		}
		}else {
			bean.setSuccess(true);
			bean.setMessage("");
		}
		
        return bean;
    }

}
