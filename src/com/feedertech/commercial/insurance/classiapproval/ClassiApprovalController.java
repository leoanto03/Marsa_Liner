package com.feedertech.commercial.insurance.classiapproval;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/classiapproval")
public class ClassiApprovalController {

	@Autowired
	ClassiApprovalService classiApprovalService;

	@Autowired
	ServletContext context;

	@RequestMapping("/classiApprovalList")
	public @ResponseBody ClassiApprovalResultBean getClassiApprovalList(@RequestParam String year) throws CustomException {
		ClassiApprovalResultBean classiApprovalResultBean = new ClassiApprovalResultBean();
		classiApprovalResultBean = classiApprovalService.getClassiApprovalList(year, "");
		classiApprovalResultBean.setSuccess(true);
		return classiApprovalResultBean;
	}
	
	@RequestMapping("/getClassBasedOnPeriod")
	public @ResponseBody ClassiApprovalResultBean getClassiPeriodList(@RequestParam String year, @RequestParam Integer period) throws CustomException {
		ClassiApprovalResultBean classiApprovalResultBean = new ClassiApprovalResultBean();
		classiApprovalResultBean = classiApprovalService.getClassiPeriodList(year, period);
		classiApprovalResultBean.setSuccess(true);
		return classiApprovalResultBean;
	}
	
	@RequestMapping("/getClassBasedOnVslPeriod")
	public @ResponseBody ClassiApprovalResultBean getClassBasedOnVslPeriod(@RequestParam String year, @RequestParam Integer period, @RequestParam String vessel) throws CustomException {
		ClassiApprovalResultBean classiApprovalResultBean = new ClassiApprovalResultBean();
		classiApprovalResultBean = classiApprovalService.getClassBasedOnVslPeriod(year, period, vessel);
		classiApprovalResultBean.setSuccess(true);
		return classiApprovalResultBean;
	}
	
	@RequestMapping("/saveClassApproval")
	public @ResponseBody ClassiApprovalResultBean saveClassApproval(@RequestBody classApprovalDtlBean objClassApprovalDtlBean) throws CustomException {
		ClassiApprovalResultBean classiApprovalResultBean = new ClassiApprovalResultBean();
		classiApprovalResultBean = classiApprovalService.saveClassPeriodList(objClassApprovalDtlBean);
		classiApprovalResultBean.setSuccess(true);
		return classiApprovalResultBean;
	}
	
	@RequestMapping("/saveClass12Approval")
	public @ResponseBody ClassiApprovalResultBean saveClass12Approval(@RequestBody classApprovalDtlBean objClassApprovalDtlBean) throws CustomException {
		ClassiApprovalResultBean classiApprovalResultBean = new ClassiApprovalResultBean();
		classiApprovalResultBean = classiApprovalService.saveClass12Approval(objClassApprovalDtlBean);
		classiApprovalResultBean.setSuccess(true);
		return classiApprovalResultBean;
	}
	
	@RequestMapping("/saveClass3Approval")
	public @ResponseBody ClassiApprovalResultBean saveClass3Approval(@RequestBody classApprovalDtlBean objClassApprovalDtlBean) throws CustomException {
		ClassiApprovalResultBean classiApprovalResultBean = new ClassiApprovalResultBean();
		classiApprovalResultBean = classiApprovalService.saveClass3Approval(objClassApprovalDtlBean);
		classiApprovalResultBean.setSuccess(true);
		return classiApprovalResultBean;
	}

	@RequestMapping("/approveClassApproval")
	public @ResponseBody ClassiApprovalResultBean approveClassApproval(@RequestBody ClassiApprovalResultBean resultBean) throws CustomException {
		System.out.println("Approve ctrl");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		resultBean.setApprovedBy(userDetails.getUserId());
		ClassiApprovalResultBean classiApprovalResultBean = new ClassiApprovalResultBean();
		classiApprovalResultBean = classiApprovalService.approveClassPeriodList(resultBean);
		classiApprovalResultBean.setSuccess(true);
		return classiApprovalResultBean;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody ClassiApproval sendMail(@RequestBody ClassiApproval hmApproval){
		ClassiApproval hmApprovalResultBean =new ClassiApproval();
		try{
			hmApprovalResultBean = classiApprovalService.sendMail(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
		
	}
	
	@RequestMapping("/uploadfile")
	public @ResponseBody ClassiApprovalResultBean uploadFile(@RequestParam MultipartFile file)
			throws CustomException {
		ClassiApprovalResultBean classiApprovalResultBean =new ClassiApprovalResultBean();
		String errorMessage = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					errorMessage = classiApprovalService.uploadFile(file);
					System.out.println("Valid fle format");
				} else {
					System.out.println("Not a valid file format");
				}

			} else {
				System.out.println("No file");
			}
			
			System.out.println(errorMessage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return classiApprovalResultBean;
	}
}
