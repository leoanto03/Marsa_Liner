package com.feedertech.commercial.insurance.claim;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.commercial.insurance.InsuranceMasterService;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;

@Controller
@RequestMapping(value = "app/insclaim")
public class InsClaimCtrl {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InsClaimCtrl.class);

	@Autowired
	InsClaimService insClaimService;

	@Autowired
	InsuranceMasterService insuranceMasterService;

	@Autowired
	ServletContext context;

	@RequestMapping("/list")
	public @ResponseBody InsClaimResultBean getInsClaimList(@RequestParam("finYear") String finYear) throws CustomException {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
		insClaimResultBean.setInsClaimList(insClaimService.getInsClaimList(finYear));
		insClaimResultBean.setSuccess(true);
		return insClaimResultBean;
	}

	@RequestMapping("/get/{insClaimRefId}")
	public @ResponseBody InsClaimResultBean getInsClaim(@PathVariable("insClaimRefId") Long insClaimRefId) throws CustomException {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
		if (insClaimRefId > 0) {
			insClaimResultBean.setInsClaimBean(insClaimService.getInsClaim(insClaimRefId));
		}
		insClaimResultBean.setlStatusBean(insClaimService.getStatusCodes());
		insClaimResultBean.setlClubBean(insuranceMasterService.getClubList());
		insClaimResultBean.setlVesselBean(insuranceMasterService.getVesselListMinimal());
		// insClaimResultBean.setlClaimVesselBean(insuranceMasterService.getClaimVesselList());
		insClaimResultBean.setInsFinYearBean(insuranceMasterService.getFinancialYearList());
		insClaimResultBean.setSuccess(true);
		return insClaimResultBean;
	}

	@RequestMapping("/getClaimVesselList")
	public @ResponseBody InsClaimResultBean getClaimVesselList() throws CustomException {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();

		insClaimResultBean.setlClaimVesselBean(insuranceMasterService.getClaimVesselList());
		insClaimResultBean.setSuccess(true);
		return insClaimResultBean;
	}

	@RequestMapping("/getEditData")
	public @ResponseBody InsClaimResultBean getEditInsClaimData(@RequestParam("insClaimRefId") Long insClaimRefId) throws CustomException {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
		if (insClaimRefId > 0) {
			insClaimResultBean.setInsClaimBean(insClaimService.getInsClaim(insClaimRefId));
			insClaimResultBean.setSuccess(true);
		} else {
			insClaimResultBean.setSuccess(false);
		}

		return insClaimResultBean;
	}

	@RequestMapping("/insert")
	public @ResponseBody InsClaimResultBean insertInsClaim(@RequestBody InsClaimBean insClaimBean) throws CustomException {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
		insClaimResultBean.setSuccess(insClaimService.insertInsClaim(insClaimBean));
		return insClaimResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody InsClaimResultBean updateInsClaim(@RequestBody InsClaimBean insClaimBean) throws CustomException {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
		insClaimResultBean.setSuccess(insClaimService.updateInsClaim(insClaimBean));
		return insClaimResultBean;
	}

	@RequestMapping(value = "/delete/{insClaimRefId}")
	public @ResponseBody InsClaimResultBean deleteInsClaim(@PathVariable("insClaimRefId") Long insClaimRefId) throws CustomException {
		InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
		insClaimResultBean.setSuccess(insClaimService.deleteInsClaim(insClaimRefId));
		return insClaimResultBean;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody InsClaimResultBean exportExcel(@RequestBody InsClaimBean insClaimBean, HttpServletRequest request) throws Exception {
		InsClaimResultBean result = new InsClaimResultBean();
		try {
			InsClaimResultBean insClaimResultBean = new InsClaimResultBean();
			insClaimResultBean = insClaimService.getInsListForReport(insClaimBean);
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			insClaimService.exportExcel(insClaimResultBean, filePath);
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@RequestMapping("/getInsClaimHeaderList")
	public @ResponseBody InsClaimResultBean getInsClaimHeaderList(@RequestParam("formCode") String formCode) throws CustomException {
		InsClaimResultBean objBean = new InsClaimResultBean();
		try {
			objBean.setClaimHeaderList(XmlDomParser.getReportHeader(context, "ClaimsReportBuilder.xml"));
			objBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/viewClaimReport")
	public @ResponseBody InsClaimResultBean viewClaimReport(@RequestBody InsClaimReportBean objInsClaimReportBean) throws CustomException {
		InsClaimResultBean objBean = new InsClaimResultBean();
		try {
			objBean.setlClaimReportBuilderBean(insClaimService.viewClaimReport(objInsClaimReportBean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/addClaimVessel")
	public @ResponseBody InsClaimResultBean addClaimVessel(@RequestParam("newClaimVesselValue") String claimVessel) throws CustomException {
		boolean isSuccess = false;
		InsClaimResultBean objResultBean = new InsClaimResultBean();
		isSuccess = insClaimService.addClaimVessel(claimVessel);
		if (isSuccess)
			objResultBean.setSuccess(true);
		else
			objResultBean.setSuccess(false);

		return objResultBean;
	}

}
