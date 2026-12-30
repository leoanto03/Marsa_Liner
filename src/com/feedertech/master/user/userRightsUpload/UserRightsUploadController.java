package com.feedertech.master.user.userRightsUpload;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/rightsUpload")
public class UserRightsUploadController {

	@Autowired
	UserRightsUploadService userService;

	@RequestMapping(value = "/userCompany")
	public @ResponseBody UserRightsUploadResultBean getuserCompanyList() {

		UserRightsUploadResultBean Bean = new UserRightsUploadResultBean();
		try {

			Bean = userService.getUserCompanyList();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Bean;
	}

	@RequestMapping(value = "/checkProperty")
	public @ResponseBody boolean checkPropertyRights(@RequestParam("file") MultipartFile file, @RequestParam("user") String user, @RequestParam("companyCode") String company,
	HttpServletRequest request, HttpServletResponse response) throws CustomException  {

		boolean isCheck = false;
		try {

			isCheck = userService.checkPropertyRights(file,user,company);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isCheck;
	}
	
	@RequestMapping("/uploadfile")
	public @ResponseBody BasicResultBean uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("user") String user, @RequestParam("companyCode") String company,
			@RequestParam("uploadType") String uploadType, HttpServletRequest request, HttpServletResponse response) throws CustomException {

		BasicResultBean objBasicResultBean = new BasicResultBean();
		UserRightsUploadResultBean insertBean = new UserRightsUploadResultBean();
		String msg = "";

		try {
			if (!file.isEmpty()) {
				insertBean = userService.getUploadFile(file,user,company);
				msg = insertBean.getErrorMsg();
				if (msg == "" || msg.isEmpty()) {
					objBasicResultBean.setSuccess(true);
					objBasicResultBean.setMessage("Success");
				} else {
					objBasicResultBean.setMessage(msg);
				}
			} else {
				objBasicResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBasicResultBean;
	}
	
}
