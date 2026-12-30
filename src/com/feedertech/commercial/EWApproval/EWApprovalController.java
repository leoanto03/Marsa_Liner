package com.feedertech.commercial.EWApproval;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value="app/ewApproval")
public class EWApprovalController {
	@Autowired
	EWApprovalService hmApprovalService;
	
	@RequestMapping("/list")
	public @ResponseBody EWApprovalResultBean getHMApprovalList(@RequestParam String selYear,String selVessel) {
		EWApprovalResultBean HMApprovalResultBean = new EWApprovalResultBean();
		try {
			HMApprovalResultBean = hmApprovalService.getHMApprovalList(selYear,selVessel);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/getVesselQtrAmt")
	public @ResponseBody EWApprovalResultBean getVesselQtrAmt(@RequestParam("year") String selYear,@RequestParam("vessel") String vessel) {
		EWApprovalResultBean HMApprovalResultBean = new EWApprovalResultBean();
		try {
			HMApprovalResultBean = hmApprovalService.getVesselQtrAmt(selYear,vessel);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	
	@RequestMapping("/save")
	public @ResponseBody EWApprovalResultBean saveHMDetail(@RequestBody EWApproval hmApproval){
		EWApprovalResultBean hmApprovalResultBean = new EWApprovalResultBean();
		try{
			hmApprovalResultBean=hmApprovalService.saveHMDetail(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	
	@RequestMapping("/update")
	public @ResponseBody EWApprovalResultBean update(@RequestBody EWApprovalDtlBean hmApproval){
		EWApprovalResultBean hmApprovalResultBean = new EWApprovalResultBean();
		try{
			hmApprovalResultBean=hmApprovalService.update(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/AprroveWarRisk")
	public @ResponseBody EWApprovalResultBean AprroveWarRisk(@RequestBody EWApproval hmApproval){
		EWApprovalResultBean hmApprovalResultBean = new EWApprovalResultBean();
		try{
			hmApprovalResultBean=hmApprovalService.AprroveWarRisk(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

	
	@RequestMapping("/sendMail")
	public @ResponseBody EWApprovalResultBean sendMail(@RequestBody EWApprovalDtlBean hmApproval){
		EWApprovalResultBean hmApprovalResultBean =new EWApprovalResultBean();
		try{
			hmApprovalResultBean = hmApprovalService.sendMail(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
		
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody EWApprovalResultBean uploadFile(@RequestParam MultipartFile file)
			throws CustomException {
		EWApprovalResultBean hmApprovalResultBean =new EWApprovalResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = hmApprovalService.uploadFile(file);
					
					if (message.contains("uploaded successfully!")) {
						hmApprovalResultBean.setSuccess(true);
					} else {
						hmApprovalResultBean.setSuccess(false);
					}

					hmApprovalResultBean.setMessage(message);
				} else {
					hmApprovalResultBean.setSuccess(false);
					message = "Not a valid file format";
					hmApprovalResultBean.setMessage(message);
				}
				}else {
					hmApprovalResultBean.setMessage("Not a valid file Content");
					hmApprovalResultBean.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
				hmApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
			return hmApprovalResultBean;
	}
	
	@RequestMapping("/getCLVessel")
	public @ResponseBody CommonUtilityResultBean getCLVessel()  {
		// System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
//		String value = "getMlo";
		try {
			commonUtilityResultBean=(hmApprovalService.getCLVessel());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// System.out.println(new Date());
		return commonUtilityResultBean;
	}
	
	@RequestMapping("/approvedList")
	public @ResponseBody EWApprovalResultBean ApprovedList(@RequestParam String year,@RequestParam String vessel) throws CustomException {
		EWApprovalResultBean lohApprovalResultBean = new EWApprovalResultBean();
		lohApprovalResultBean = hmApprovalService.ApprovedList(year,vessel);
	
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
}
