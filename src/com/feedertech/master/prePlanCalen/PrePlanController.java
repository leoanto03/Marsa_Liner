package com.feedertech.master.prePlanCalen;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;



@RestController
@RequestMapping(value = "app/preplan")
public class PrePlanController {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(PrePlanController.class);

	@Autowired
	PrePlanService prePlanService;
	
	@RequestMapping(value = "/save")
	public PrePlanResultBean save(@RequestBody PrePlanBean bean) {
		PrePlanResultBean resultBean = new PrePlanResultBean();
		try {
			resultBean = prePlanService.insertPrePlan(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return resultBean;

	}
	
	@RequestMapping("/list")
	public @ResponseBody PrePlanResultBean getList(@RequestBody PrePlanBean bean) throws CustomException {
		PrePlanResultBean resultBean = new PrePlanResultBean();

		try {
			resultBean = prePlanService.getList(bean);

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value = "/edit")
	public @ResponseBody PrePlanResultBean edit( @RequestParam ("calCode") String calCode,@RequestParam("prePlanId") Integer prePlanId) {
		PrePlanResultBean rsltBean = new PrePlanResultBean();
		try {
			rsltBean = prePlanService.edit(calCode,prePlanId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsltBean;
	}
	
	@RequestMapping("/getCustomer")
	public @ResponseBody List getCustomer() throws CustomException {
		List customerList = new ArrayList();

		try {
			customerList = prePlanService.getCustomer();

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return customerList;
	}
	
	
	//EXPORT PDF..............................
	@RequestMapping(value = "/ExportPDF", method = RequestMethod.POST)
	public @ResponseBody PrePlanResultBean ExportPDF(@RequestBody PrePlanBean rbean,HttpServletRequest request, HttpServletResponse response) throws Exception {
		PrePlanResultBean bean = new PrePlanResultBean();
		
		try {
			bean = prePlanService.pdfExport(rbean,ConfigurationProps.exportFilesPath) ;

			}catch(Exception e) {
			e.printStackTrace();
		}


		return bean;
	}
}
