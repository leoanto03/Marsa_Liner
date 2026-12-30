package com.feedertech.commercial.HMApproval;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value="app/hmApproval")
public class HMApprovalController {
	@Autowired
	HMApprovalService hmApprovalService;
	
	@RequestMapping("/list")
	public @ResponseBody HMApprovalResultBean getHMApprovalList(@RequestBody String selYear) {
		HMApprovalResultBean HMApprovalResultBean = new HMApprovalResultBean();
		try {
			HMApprovalResultBean = hmApprovalService.getHMApprovalList(selYear);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/getVesselQtrAmt")
	public @ResponseBody HMApprovalResultBean getVesselQtrAmt(@RequestParam("year") String selYear,@RequestParam("vessel") String vessel) {
		HMApprovalResultBean HMApprovalResultBean = new HMApprovalResultBean();
		try {
			HMApprovalResultBean = hmApprovalService.getVesselQtrAmt(selYear,vessel);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	
	@RequestMapping("/save")
	public @ResponseBody HMApprovalResultBean saveHMDetail(@RequestBody HMApproval hmApproval){
		HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
		try{
			hmApprovalResultBean=hmApprovalService.saveHMDetail(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	
	@RequestMapping("/update")
	public @ResponseBody HMApprovalResultBean update(@RequestBody HMApprovalDtlBean hmApproval){
		HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
		try{
			hmApprovalResultBean=hmApprovalService.update(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/ApproveHM")
	public @ResponseBody HMApprovalResultBean ApproveHM(@RequestBody HMApproval hmApproval){
		HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
		try{
			hmApprovalResultBean=hmApprovalService.ApproveHM(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/AprroveWarRisk")
	public @ResponseBody HMApprovalResultBean AprroveWarRisk(@RequestBody HMApproval hmApproval){
		HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
		try{
			hmApprovalResultBean=hmApprovalService.AprroveWarRisk(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

	
	@RequestMapping("/sendMail")
	public @ResponseBody HMApprovalResultBean sendMail(@RequestBody HMApprovalDtlBean hmApproval){
		HMApprovalResultBean hmApprovalResultBean =new HMApprovalResultBean();
		try{
			hmApprovalResultBean = hmApprovalService.sendMail(hmApproval);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
		
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody HMApprovalResultBean uploadFile(@RequestParam MultipartFile file)
			throws CustomException {
		HMApprovalResultBean hmApprovalResultBean =new HMApprovalResultBean();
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
}
