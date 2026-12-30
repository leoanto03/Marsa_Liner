/**
 *
 */
package com.feedertech.master.user;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.AESEncrypt;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

/**
 * @author paragon
 *
 */

@Component
@Qualifier(value = "userProvider")
public class UserProvider implements AuthenticationProvider {

	@Autowired
	UserMasterDAO userMasterServiceDAO;

	@Autowired
	UserMasterService userMasterService;
	
	 

	@Value("${profileimg.upload.serverPath}")
	private String profileImgSrvPath;

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		AESEncrypt commonEncyptDecrypt = new AESEncrypt();

		try {
			String username = "";
			String password = "";

			//HttpServletRequest req;
		//	String url = req.getRequestURL().toString();
			username = commonEncyptDecrypt.decryptCBC(authentication.getName());
			username = username.toUpperCase();
			password = commonEncyptDecrypt.decryptCBC((String) authentication.getCredentials());
			
//			
//			String username = authentication.getName().toUpperCase();
//			String password = (String) authentication.getCredentials();
			//customerlogin
			Integer count=userMasterService.getCount(username);
			if (count > 0){
			UserDetail user = userMasterServiceDAO.loadUserByUsername(username);
			WebAuthenticationDetails wad=(WebAuthenticationDetails) authentication.getDetails();
			user.setUserIpAddress(wad.getRemoteAddress());
		 
			if (StringUtils.isBlank(user.getUserId())) {
				throw new BadCredentialsException("Username not found.");
			}
			Integer worngPasswordCountCheck=userMasterService.checkUserLoginCout(user.getUserId()); 
			
//			if (worngPasswordCountCheck < 3) {
				if (!(user.getPassword()).equals(CommonUtil.encrypt(password))) {
					String msg="Invalid username or password.";
					userMasterServiceDAO.insertUserCout(user.getUserId());
//					msg=sendLoginFailureEmail(user, password, wad.getRemoteAddress(), worngPasswordCountCheck);
					throw new BadCredentialsException(msg);
				}
//			} else {
//				String msg="";
//				msg=sendLoginInvalidCheck(user);
//				throw new BadCredentialsException(msg);
//			}
			System.out.println("----");
			System.out.println( user.getUserId().equals("E479") && !wad.getRemoteAddress().equals("94.206.81.50"));
			if(user.getUserId().equals("E479") && !wad.getRemoteAddress().equals("94.206.81.50")){
				throw new BadCredentialsException("Feedertech Application cannot be accessed from outside office");
			}
			user.setProfileImg(profileImgSrvPath + "/" + user.getProfileImg());
			user.setCompanyUserId(userMasterServiceDAO.getCompanyUserId(user.getCompanyCode(), user.getUserId()));
			user.setAuthorities(userMasterServiceDAO.loadPermissionsByUsername(user.getCompanyUserId(), user.isAgent()));
			user.setlFormMasterBean(userMasterService.getFormMasterListAll(user.getCompanyUserId(), user.isAgent()));
			user.setListUrlFormCodeMap(userMasterServiceDAO.getFormCodeUrlMap());
			user.setAddUrlFormCodeMap(userMasterServiceDAO.getAddUrlFormCodeMap());
			
			userMasterService.insertUserLogIp(user,"LOGIN");
			userMasterService.checkUserLogin(user.getUserId()); 
			return new UsernamePasswordAuthenticationToken(user, password, user.getAuthorities());
			}
			//customerlogin//same as employee master except method name and table name
			else {
			UserDetail user = userMasterServiceDAO.loadCustomerByUsername(username);
			WebAuthenticationDetails wad=(WebAuthenticationDetails) authentication.getDetails();
			user.setUserIpAddress(wad.getRemoteAddress());
		 
			if (StringUtils.isBlank(user.getUserId())) {
				throw new BadCredentialsException("Username not found.");
			}
			
//			Integer worngPasswordCountCheck=userMasterService.checkUserLoginCout(user.getUserId()); 

//			if (worngPasswordCountCheck < 3) {
				if (!(user.getPassword()).equals(CommonUtil.encrypt(password))) {
					String msg="Invalid username or password.";
					userMasterServiceDAO.insertUserCout(user.getUserId());
//					msg=sendLoginFailureEmail(user, password, wad.getRemoteAddress(), worngPasswordCountCheck);
					throw new BadCredentialsException(msg);
				}
//			} else {
//				String msg="";
//				msg=sendLoginInvalidCheck(user);
//				throw new BadCredentialsException(msg);
//			}
			System.out.println("----");
			System.out.println( user.getUserId().equals("E479") && !wad.getRemoteAddress().equals("94.206.81.50"));
			if(user.getUserId().equals("E479") && !wad.getRemoteAddress().equals("94.206.81.50")){
				throw new BadCredentialsException("Feedertech Application cannot be accessed from outside office");
			}
			user.setProfileImg(profileImgSrvPath + "/" + user.getProfileImg());
			user.setCompanyUserId(userMasterServiceDAO.getCustomerCompanyUserId(user.getCompanyCode(), user.getUserId()));
			user.setAuthorities(userMasterServiceDAO.loadPermissionsByCustomerUsername(user.getCompanyUserId(), user.isAgent()));
			user.setlFormMasterBean(userMasterService.getCustomertFormMasterListAll(user.getCompanyUserId(), user.isAgent()));
			user.setListUrlFormCodeMap(userMasterServiceDAO.getCustomerFormCodeUrlMap());
			user.setAddUrlFormCodeMap(userMasterServiceDAO.getCustAddUrlFormCodeMap());
			
			userMasterService.insertUserLogIp(user,"LOGIN");
			userMasterService.checkUserLogin(user.getUserId()); 
			return new UsernamePasswordAuthenticationToken(user, password, user.getAuthorities());}

		} catch (BadCredentialsException e) {
			throw e;
		} catch (Exception e) {
			throw new BadCredentialsException("Please contact feedertech support.");
		}
	}

	private String sendLoginInvalidCheck(UserDetail user) {
		String msg = "";
		try {
			Integer worngPasswordCountCheck = userMasterService.checkUserCount(user.getUserId());
			msg = worngPasswordCountCheck + " - minutes remaining to unlock";
		} catch (Exception e) {
			e.printStackTrace();
		}

		return msg;
	}

	private String sendLoginFailureEmail(UserDetail user, String password, String wad, Integer worngPasswordCountCheck) {

		String msg="";
		try {
			

			final Email email = new Email();
			String userEmail = "support@paragondynamics.in";
			email.setFromEmailAddress(userEmail);
			email.setToEmailAddress(new String[] { "marsafeeders@gmail.com", "sgopes@gmail.com" });
//			email.setToEmailAddress(new String[] { "kavashkar@paragondynamics.in" });
			email.setSubject(user.getUserId() + " - MARSALINER User wrong password attempted ");
			
			String bodytext = " Client IP : " + wad + ";\n UserName :" + user.getUsername() + ";\n UserId :" + user.getUserId()
			+ ";\n User Login Password : User is trying with wrong password - " + password ;
			
			email.setBodyText(bodytext);
			MailUtility.sendMail(email, "");
			
			if (worngPasswordCountCheck == 0) {
			    msg = "Incorrect password. 1st attempt.";
			} else if (worngPasswordCountCheck == 1) {
			    msg = "Incorrect password. 2nd attempt. One more wrong attempt will lock your account.";
			} else if (worngPasswordCountCheck == 2) {
			    msg = "Your account has been locked for 30 minutes due to 3 failed login attempts.Please try again later.";
			   
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return msg;
	}

	@Override
	public boolean supports(Class<?> arg0) {
		return true;
	}
}