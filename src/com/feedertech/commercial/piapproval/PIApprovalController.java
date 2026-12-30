package com.feedertech.commercial.piapproval;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value="app/piApproval")
public class PIApprovalController {
	@Autowired
	PIApprovalService piApprovalService;
@RequestMapping("/list")
public @ResponseBody PIApprovalResultBean getPIApproval(@RequestBody String yearValue){
	PIApprovalResultBean piApprovalResult =new PIApprovalResultBean();
	try{
		piApprovalResult = piApprovalService.getPIApproval(yearValue);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResult;
	
}
@RequestMapping("/approvedList")
public @ResponseBody PIApprovalResultBean approvedList(@RequestBody String yearValue){
	PIApprovalResultBean piApprovalResult =new PIApprovalResultBean();
	try{
		piApprovalResult = piApprovalService.approvedList(yearValue);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResult;
	
}

@RequestMapping("/vslPIlist")
public @ResponseBody PIApprovalResultBean getVslPIApproval(@RequestParam String year, @RequestParam String vessel){
	PIApprovalResultBean piApprovalResult =new PIApprovalResultBean();
	try{
		piApprovalResult = piApprovalService.getVslPIApproval(year,vessel);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResult;
	
}

@RequestMapping("/approve")
public @ResponseBody PIApprovalResultBean approveDetail(@RequestBody PIApproveBeanDto PIApprovalBean){
	PIApprovalResultBean piApprovalResult =new PIApprovalResultBean();
	try{
		piApprovalResult = piApprovalService.approveDetail(PIApprovalBean);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResult;
	
}

@RequestMapping("/update")
public @ResponseBody PIApprovalResultBean updateDetail(@RequestBody PIApprovalDtlBean PIApprovalBean){
	PIApprovalResultBean piApprovalResult =new PIApprovalResultBean();
	try{
		piApprovalResult = piApprovalService.updateDetail(PIApprovalBean);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResult;
	
}

@RequestMapping("/AprrovePi")
public @ResponseBody PIApprovalResultBean AprrovePi(@RequestBody PIApproveBeanDto PIApprovalBean){
	PIApprovalResultBean piApprovalResult =new PIApprovalResultBean();
	try{
		piApprovalResult = piApprovalService.AprrovePi(PIApprovalBean);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResult;
	
}

@RequestMapping("/sendMail")
public @ResponseBody PIApprovalResultBean sendMail(@RequestBody PIApproveBeanDto PIApprovalBean){
	PIApprovalResultBean piApprovalResult =new PIApprovalResultBean();
	try{
		piApprovalResult = piApprovalService.sendMail(PIApprovalBean);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResult;
	
}


@RequestMapping("/uploadfile")
public @ResponseBody PIApprovalResultBean uploadFile(@RequestParam MultipartFile file)
		throws CustomException {
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	String message = "";
	try {
		if (!file.isEmpty()) {
			String fileName = file.getOriginalFilename();
			if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
				message = piApprovalService.uploadFile(file);
				if (message.contains("uploaded successfully!")) {
					piApprovalResultBean.setSuccess(true);
				} else {
					piApprovalResultBean.setSuccess(false);
				}

				piApprovalResultBean.setMessage(message);
			} else {
				piApprovalResultBean.setSuccess(false);
				message = "Not a valid file format";
				piApprovalResultBean.setMessage(message);
			}
			}else {
				piApprovalResultBean.setMessage("Not a valid file Content");
				piApprovalResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			piApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return piApprovalResultBean;
}
	
}
