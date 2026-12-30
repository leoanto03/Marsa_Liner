package com.feedertech.commercial.insurance.lohapproval;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/lohapproval")
public class LohApprovalController {

	@Autowired
	LohApprovalService lohApprovalService;

	@Autowired
	ServletContext context;

	@RequestMapping("/lohList")
	public @ResponseBody LohApprovalResultBean getInsClaimList(@RequestParam String year, @RequestParam Integer period) throws CustomException {
		LohApprovalResultBean lohApprovalResultBean = new LohApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.getLohList(year, "");
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/getLohBasedOnPeriod")
	public @ResponseBody LohApprovalResultBean getLohBasedOnQuarter(@RequestParam String year, @RequestParam Integer period) throws CustomException {
		LohApprovalResultBean lohApprovalResultBean = new LohApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.getLohPeriodList(year, period);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	
	@RequestMapping("/getLohBasedOnVslPeriod")
	public @ResponseBody LohApprovalResultBean getLohBasedOnVslPeriod(@RequestParam String year, @RequestParam Integer period,@RequestParam String vessel) throws CustomException {
		LohApprovalResultBean lohApprovalResultBean = new LohApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.getLohVslPeriodList(year, period,vessel);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/saveLoh")
	public @ResponseBody LohApprovalResultBean saveLohDetailList(@RequestBody LohApproval lohApproval) throws CustomException {
		LohApprovalResultBean lohApprovalResultBean = new LohApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.saveLohDetailList(lohApproval);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/editLoh")
	public @ResponseBody LohApprovalResultBean editLohDetailList(@RequestBody LohApproval lohApproval) throws CustomException {
		LohApprovalResultBean lohApprovalResultBean = new LohApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.editLohDetailList(lohApproval);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/approveLoh")
	public @ResponseBody LohApprovalResultBean approveClassApproval(@RequestBody LohApprovalResultBean resultBean) throws CustomException {
		LohApprovalResultBean lohApprovalResultBean = new LohApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.approveLohDetailList(resultBean);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody LohApprovalDtl sendMail(@RequestBody LohApprovalDtl lohApprovalDtl){
		LohApprovalDtl hmApprovalResultBean =new LohApprovalDtl();
		try{
			hmApprovalResultBean = lohApprovalService.sendMail(lohApprovalDtl);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
		
	}	
}
