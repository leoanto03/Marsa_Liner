package com.feedertech.commercial.awrapproval;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value="app/awrApproval")
public class AWRApprovalController {
	@Autowired
	AWRApprovalService awrApprovalService;
	
	@RequestMapping("/list")
	public @ResponseBody AWRApprovalResultBean getAWRPApprovalList(@RequestBody String selYear) {
		AWRApprovalResultBean HMApprovalResultBean = new AWRApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPApprovalList(selYear);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/vslDtllist")
	public @ResponseBody AWRApprovalResultBean getAWRPVslApprovalList(@RequestParam String year, @RequestParam String vessel, @RequestParam String voyage) {
		AWRApprovalResultBean HMApprovalResultBean = new AWRApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPVslApprovalList(year, vessel, voyage);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/voyDtllist")
	public @ResponseBody AWRApprovalResultBean getAWRPVoyApprovalList(@RequestParam String vessel) {
		AWRApprovalResultBean HMApprovalResultBean = new AWRApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPVoyApprovalList(vessel);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/getDtllist")
	public @ResponseBody AWRApprovalResultBean getAWRPDtlList(@RequestParam String year, @RequestParam String vessel, @RequestParam String voyage, @RequestParam String port) {
		AWRApprovalResultBean HMApprovalResultBean = new AWRApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPDtlList(year,vessel,voyage, port);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/save")
	public @ResponseBody AWRApprovalResultBean saveAWRPDetail(@RequestBody AWRApprovalBean awrApprovalBean){
		AWRApprovalResultBean hmApprovalResultBean = new AWRApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.saveAWRPDetail(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody AWRApprovalResultBean updateAWRPDetail(@RequestBody AWRApprovalBean awrApprovalBean){
		AWRApprovalResultBean hmApprovalResultBean = new AWRApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.updateAWRPDetail(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/approveawrp")
	public @ResponseBody AWRApprovalResultBean approveAWRPDetail(@RequestBody AWRApprovalBean awrApprovalBean){
		AWRApprovalResultBean hmApprovalResultBean = new AWRApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.approveAWRPDetail(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/exportawrp")
	public @ResponseBody AWRApprovalResultBean exportAWRP(@RequestBody AWRApprovalBean awrApprovalBean){
		AWRApprovalResultBean hmApprovalResultBean = new AWRApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.exportAWRP(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

}
