package com.feedertech.commercial.knrlohapproval;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value="app/knrlohApproval")
public class KNRLOHApprovalController {
	@Autowired
	KNRLOHApprovalService awrApprovalService;
	
	@RequestMapping("/list")
	public @ResponseBody KNRLOHApprovalResultBean getAWRPApprovalList(@RequestBody String selYear) {
		KNRLOHApprovalResultBean HMApprovalResultBean = new KNRLOHApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPApprovalList(selYear);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/vslDtllist")
	public @ResponseBody KNRLOHApprovalResultBean getAWRPVslApprovalList(@RequestParam String year, @RequestParam String vessel,@RequestParam String voyage) {
		KNRLOHApprovalResultBean HMApprovalResultBean = new KNRLOHApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPVslApprovalList(year,vessel, voyage);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	
	@RequestMapping("/voyDtllist")
	public @ResponseBody KNRLOHApprovalResultBean getAWRPVoyApprovalList(@RequestParam String year, @RequestParam String vessel) {
		KNRLOHApprovalResultBean HMApprovalResultBean = new KNRLOHApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPVoyApprovalList(year,vessel);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/getDtllist")
	public @ResponseBody KNRLOHApprovalResultBean getAWRPDtlList(@RequestParam String year, @RequestParam String vessel,@RequestParam String voyage,@RequestParam String port) {
		KNRLOHApprovalResultBean HMApprovalResultBean = new KNRLOHApprovalResultBean();
		try {
			HMApprovalResultBean = awrApprovalService.getAWRPDtlList(year,vessel, voyage, port);
			System.out.println("after");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return HMApprovalResultBean;

	}
	
	@RequestMapping("/save")
	public @ResponseBody KNRLOHApprovalResultBean saveAWRPDetail(@RequestBody KNRLOHApprovalBean awrApprovalBean){
		KNRLOHApprovalResultBean hmApprovalResultBean = new KNRLOHApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.saveAWRPDetail(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody KNRLOHApprovalResultBean updateAWRPDetail(@RequestBody KNRLOHApprovalBean awrApprovalBean){
		KNRLOHApprovalResultBean hmApprovalResultBean = new KNRLOHApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.updateAWRPDetail(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/approveawrp")
	public @ResponseBody KNRLOHApprovalResultBean approveAWRPDetail(@RequestBody KNRLOHApprovalBean awrApprovalBean){
		KNRLOHApprovalResultBean hmApprovalResultBean = new KNRLOHApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.approveAWRPDetail(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@RequestMapping("/exportawrp")
	public @ResponseBody KNRLOHApprovalResultBean exportAWRP(@RequestBody KNRLOHApprovalBean awrApprovalBean){
		KNRLOHApprovalResultBean hmApprovalResultBean = new KNRLOHApprovalResultBean();
		try{
			hmApprovalResultBean=awrApprovalService.exportAWRP(awrApprovalBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

}
