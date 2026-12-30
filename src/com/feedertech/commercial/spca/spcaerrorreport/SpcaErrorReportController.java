package com.feedertech.commercial.spca.spcaerrorreport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;


@Controller
@RequestMapping(value="app/spcaErrorReport")

public class SpcaErrorReportController {
	
//private final static Logger LOGGER = LoggerFactory.getLogger(SpcaErrorReportController .class);

	@Autowired SpcaErrorReportService SpcaErrorReportService;
	
	@RequestMapping("/getVessel")
	public @ResponseBody List<SpcaErrorReportBean> getVesselList() throws CustomException {
		List<SpcaErrorReportBean> vesselList = new ArrayList<SpcaErrorReportBean>();

		try {
			vesselList = SpcaErrorReportService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	
	
	@RequestMapping("/getVoyage")
	public @ResponseBody List<SpcaErrorReportBean> getVoyageList(@RequestBody String vesselCode) throws CustomException {
		List<SpcaErrorReportBean> vesselList = new ArrayList<SpcaErrorReportBean>();

		try {
			vesselList = SpcaErrorReportService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/search")
	public @ResponseBody SpcaErrorReportResultBean doSearch(@RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage,
			 HttpServletRequest request) throws CustomException
	 {
		SpcaErrorReportResultBean bSpcaErrorReportResultBean = new SpcaErrorReportResultBean();
		try {
			List<spcaErrorReportBeanDtl> spcaErrorReportData = SpcaErrorReportService.doSearch(voyage, vessel);
			bSpcaErrorReportResultBean.setlSpcaErrorReportBeanDtl(spcaErrorReportData);
			bSpcaErrorReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaErrorReportResultBean;
	}
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String code) throws CustomException {
		boolean delete = false;
		try {
			SpcaErrorReportService.delete(code);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	@RequestMapping("/editDetails")
	public @ResponseBody SpcaErrorReportResultBean editDetails(@RequestBody String id) throws CustomException {
		SpcaErrorReportResultBean bSpcaErrorReportResultBean = new SpcaErrorReportResultBean();
		try {
			List<spcaErrorReportBeanDtl> spcaErrorReportData = SpcaErrorReportService.editDetails(id);
			bSpcaErrorReportResultBean.setlSpcaErrorReportBeanDtl(spcaErrorReportData);
			bSpcaErrorReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaErrorReportResultBean;
	}
	@RequestMapping("/update")
	public @ResponseBody SpcaErrorReportResultBean update(@RequestBody spcaErrorReportBeanDtl bean) throws CustomException {
		SpcaErrorReportResultBean bSpcaErrorReportResultBean = new SpcaErrorReportResultBean();
		try {

			bSpcaErrorReportResultBean.setSuccess(SpcaErrorReportService.update(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaErrorReportResultBean;
	}
	
	@RequestMapping("/saveDept")
	public @ResponseBody SpcaErrorReportResultBean saveDept(@RequestBody spcaErrorReportBeanDtl bean) throws CustomException {
		SpcaErrorReportResultBean bSpcaErrorReportResultBean = new SpcaErrorReportResultBean();
		try {

			bSpcaErrorReportResultBean.setSuccess(SpcaErrorReportService.saveDept(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaErrorReportResultBean;
	}
	
	
	@RequestMapping("/saveArr")
	public @ResponseBody SpcaErrorReportResultBean saveArr(@RequestBody spcaErrorReportBeanDtl bean) throws CustomException {
		SpcaErrorReportResultBean bSpcaErrorReportResultBean = new SpcaErrorReportResultBean();
		try {

			bSpcaErrorReportResultBean.setSuccess(SpcaErrorReportService.saveArr(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaErrorReportResultBean;
	}
	

	@RequestMapping("/editArrOrDep")
	public @ResponseBody spcaErrorReportBeanDtl editArrOrDep(@RequestParam("Id") Integer id, @RequestParam("type") String type) throws CustomException {
		spcaErrorReportBeanDtl spcaErrorReportBeanDtl = new spcaErrorReportBeanDtl();
		try {

			spcaErrorReportBeanDtl = SpcaErrorReportService.editArrOrDep(id,type);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return spcaErrorReportBeanDtl;
	}
	
	


}
