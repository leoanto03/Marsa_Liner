package com.feedertech.master.lead;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.controlscreen.customer.CustomerMasterService;

@RestController
@RequestMapping("app/lead")
public class LeadMasterController {

	@Autowired
	private CustomerMasterService customerMasterService;

	@Autowired
	private LeadMasterService leadMasterService;

	@RequestMapping("/leadList")
	public LeadMasterResultBean getLeadList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		System.out.println("list of leads");
		LeadMasterResultBean objLeadMasterResultBean = new LeadMasterResultBean();
		objLeadMasterResultBean.setLeadMastList(leadMasterService.getLeadList(limit, offset));
		// objLeadMasterResultBean.setLeadNames(leadMasterService.getLeadShortNames());
		objLeadMasterResultBean.setSuccess(true);
		return objLeadMasterResultBean;
	}

	@RequestMapping("/getListOfDropdowns")
	public LeadMasterResultBean getListOfDropdowns() throws Exception {
		LeadMasterResultBean objLeadMasterResultBean = new LeadMasterResultBean();
		objLeadMasterResultBean.setCountryList(customerMasterService.getCountryList());
		objLeadMasterResultBean.setCurrencyList(customerMasterService.getCurrencyList());
		objLeadMasterResultBean.setPortList(customerMasterService.getPortList());
		objLeadMasterResultBean.setPayerList(customerMasterService.getPayerList());
		objLeadMasterResultBean.setEmployeeList(leadMasterService.getEmployeeList());
		objLeadMasterResultBean.setReferralList(leadMasterService.getReferralList());
		objLeadMasterResultBean.setSuccess(true);
		return objLeadMasterResultBean;
	}

	@RequestMapping("/saveLead")
	public BasicResultBean saveCustomer(@RequestBody LeadMaster leadMaster) throws Exception {
		LeadMasterResultBean result = new LeadMasterResultBean();
		boolean isSaved = leadMasterService.saveLead(leadMaster);
		if (isSaved) {
			result.setLeadID(leadMasterService.getLeadId(leadMaster));
			result.setMessage("Inserted Sucessfully");
			result.setSuccess(true);
			result.setType("sucess");
		}
		return result;
	}

	@RequestMapping("/deleteLead")
	public boolean deleteCustomer(@RequestParam("leadId") int leadId) throws Exception {
		boolean isDelete = leadMasterService.deleteLead(leadId);
		return isDelete;
	}

	@RequestMapping("/editLead")
	public LeadMaster editLead(@RequestParam("leadId") int leadId) throws Exception {

		LeadMaster leadMaster = new LeadMaster();
		leadMaster = leadMasterService.editLead(leadId);
		return leadMaster;
	}

	@RequestMapping("/checkLeadExist")
	public boolean checkLeadExist(@RequestBody LeadMaster leadMaster) throws Exception {

		boolean isExist = leadMasterService.checkLeadExist(leadMaster);

		return isExist;
	}

	@RequestMapping("/viewLeadCustomer")
	public CustomMasterBean viewLead(@RequestParam("leadId") int leadId) throws Exception {

		CustomMasterBean customMasterBean = new CustomMasterBean();
		customMasterBean = leadMasterService.viewLead(leadId);
		return customMasterBean;
	}

	@RequestMapping("/saveLeadDetail")
	public LeadMasterResultBean saveLeadDetail(@RequestBody LeadMasterCommDetail leadMasterCommDetail) throws Exception {
		LeadMasterResultBean leadMaster = new LeadMasterResultBean();
		boolean isSaved = leadMasterService.saveLeadCommDetail(leadMasterCommDetail);
		if (isSaved) {
			leadMaster.setLeadMasterCommDetails(leadMasterService.getLeadCommDetail(leadMasterCommDetail.getLeadId()).getLeadMasterCommDetails());
			leadMaster.setMessage("Inseretd Sucessfully");
			leadMaster.setSuccess(true);
			leadMaster.setType("sucess");
		}
		return leadMaster;
	}

	@RequestMapping("/updateLeadDetail")
	public LeadMasterResultBean updateLeadDetail(@RequestBody LeadMasterCommDetail leadMasterCommDetail) throws Exception {
		LeadMasterResultBean leadMaster = new LeadMasterResultBean();
		boolean isSaved = leadMasterService.updateLeadCommDetail(leadMasterCommDetail);
		if (isSaved) {
			leadMaster.setLeadMasterCommDetails(leadMasterService.getLeadCommDetail(leadMasterCommDetail.getLeadId()).getLeadMasterCommDetails());
			leadMaster.setMessage("Updated Sucessfully");
			leadMaster.setSuccess(true);
			leadMaster.setType("sucess");
		}
		return leadMaster;
	}

	@RequestMapping("/deleteLeadComm")
	public LeadMasterResultBean deleteLeadComm(@RequestParam("leadCommId") int leadCommId, @RequestParam("leadId") int leadId) throws Exception {
		LeadMasterResultBean leadMaster = new LeadMasterResultBean();
		boolean isDelete = leadMasterService.deleteLeadComm(leadCommId, leadId);
		if (isDelete) {
			leadMaster.setLeadMasterCommDetails(leadMasterService.getLeadCommDetail(leadId).getLeadMasterCommDetails());
			leadMaster.setMessage("Deleted Sucessfully");
			leadMaster.setSuccess(true);
			leadMaster.setType("sucess");
		}
		return leadMaster;
	}

}
