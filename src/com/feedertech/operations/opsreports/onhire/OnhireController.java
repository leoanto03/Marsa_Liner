package com.feedertech.operations.opsreports.onhire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping("app/onHire")
public class OnhireController {

	@Autowired
	OnHireService onHireService;

	@RequestMapping("/list")
	public OnHireResultBean getOffHireList() throws Exception {
		UserDetail userDetail = new UserDetail();
		userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		onHireResultBean.setSuccess(true);
		onHireResultBean.setOnHireList(onHireService.onHireList(userDetail.getCompanyCode(), userDetail.getUserId()));
		return onHireResultBean;
	}

	@RequestMapping("/getVesselList")
	public OnHireResultBean getVesselList() throws Exception {
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		UserDetail userDetail = new UserDetail();
		userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		onHireResultBean.setSuccess(true);
		onHireResultBean.setVesselList(onHireService.getVesselList());
		onHireResultBean.setUserCode(userDetail.getUserId());
		return onHireResultBean;
	}

	@RequestMapping("/getVoyageList")
	public OnHireResultBean getVoyageList(@RequestParam String vesselCode) throws Exception {
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		onHireResultBean.setSuccess(true);
		onHireResultBean.setVoyageList(onHireService.getVoyageList(vesselCode));
		onHireResultBean.setVoyageSectorList(onHireService.getVoyageSectorList(vesselCode));
		return onHireResultBean;
	}

	@RequestMapping("/getPortOfCall")
	public OnHireResultBean getPortOfCall(@RequestParam String voyageId) throws Exception {
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		onHireResultBean.setSuccess(true);
		onHireResultBean.setPortOfCall(onHireService.getportOfCallList(voyageId));
		return onHireResultBean;
	}
	
	@RequestMapping("/getOtherPlanVoyagePort")
	public OnHireResultBean getOtherPlanVoyagePort() throws Exception {
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		onHireResultBean.setSuccess(true);
		onHireResultBean.setPortOfCall(onHireService.getOtherPlanVoyagePort());
		return onHireResultBean;
	}

	@RequestMapping("/viewOnHire")
	public OnHireResultBean viewOnHire(@RequestParam String onHireId) throws Exception {
		OnHireResultBean onHireResultBean = new OnHireResultBean();

		onHireResultBean.setOnHireBean(onHireService.viewDetailOnHireBean(onHireId));
		onHireResultBean.setSuccess(true);

		return onHireResultBean;
	}

	@RequestMapping("/editOnHire")
	public OnHireResultBean editOffHireLis1t(@RequestParam String onHireId) throws Exception {
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		onHireResultBean.setOnHireBean(onHireService.viewDetailOnHireBean(onHireId));
		onHireResultBean.setUserCode(userDetails.getUserId());
		return onHireResultBean;
	}

	@RequestMapping("/saveOnHire")
	public OnHireResultBean saveOffHire(@RequestBody OnHireBean onHireBean) throws Exception {
		UserDetail userDetail = new UserDetail();
		userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		boolean isSaved = onHireService.saveOnHire(userDetail.getCompanyCode(), userDetail.getUserId(), onHireBean);
		if (isSaved) {
			onHireResultBean.setOnHireList(onHireService.onHireList(userDetail.getCompanyCode(), userDetail.getUserId()));
			onHireResultBean.setSuccess(true);
			onHireResultBean.setMessage("Inserted Successfully");
			onHireResultBean.setType("sucess");
		}
		return onHireResultBean;
	}

	@RequestMapping("/updateOnHire")
	public OnHireResultBean updateOffHire(@RequestBody OnHireBean onHireBean) throws Exception {
		UserDetail userDetail = new UserDetail();
		userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		boolean isUpdated = onHireService.updateOnHire(userDetail.getCompanyCode(), userDetail.getUserId(), onHireBean);
		if (isUpdated) {
			onHireResultBean.setOnHireList(onHireService.onHireList(userDetail.getCompanyCode(), userDetail.getUserId()));
			onHireResultBean.setSuccess(true);
			onHireResultBean.setMessage("Updated SuccessFully");
			onHireResultBean.setType("success");
		}
		return onHireResultBean;
	}

	@RequestMapping("/deleteOnHire")
	public OnHireResultBean deleteOnHire(@RequestParam String onHireId) throws Exception {
		UserDetail userDetail = new UserDetail();
		userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		boolean isDeleted = onHireService.deleteOnHire(onHireId);
		if (isDeleted) {
			onHireResultBean.setOnHireList(onHireService.onHireList(userDetail.getCompanyCode(), userDetail.getUserId()));
			onHireResultBean.setSuccess(true);
			onHireResultBean.setMessage("Updated SuccessFully");
			onHireResultBean.setType("success");
		}
		return onHireResultBean;
	}
	
	
	@RequestMapping("/checkVoyage")
	public OnHireResultBean checkVoyage(@RequestBody OnHireBean onHireBean) throws Exception {
		UserDetail userDetail = new UserDetail();
		userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		onHireResultBean = onHireService.checkVoyage(onHireBean);
		/*if (isSaved) {
			onHireResultBean.setOnHireList(onHireService.onHireList(userDetail.getCompanyCode(), userDetail.getUserId()));
			onHireResultBean.setSuccess(true);
			onHireResultBean.setMessage("Inserted Successfully");
			onHireResultBean.setType("sucess");
		}*/
		return onHireResultBean;
	}

}
