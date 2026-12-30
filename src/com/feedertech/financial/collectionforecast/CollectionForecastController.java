package com.feedertech.financial.collectionforecast;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseResultBean;

@Controller
@RequestMapping(value = "app/collectionforecast")
public class CollectionForecastController {

	@Autowired
	CollectionForecastService collectionForecastService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	
	@RequestMapping("/getCollectionForeCast")
	public @ResponseBody CollectionForecastResultBean getCharterHireStmtReportData(@RequestBody CollectionForecastResultBean List)
			throws CustomException {
		CollectionForecastResultBean bean =new CollectionForecastResultBean();
		//List<Map<String, Double>> collectionForecastBean  = new ArrayList<Map<String,Double>>();
		try {
			bean= collectionForecastService.getcollectionForecastList(List);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3729", "", "View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return bean;
	}
	
	 
	@RequestMapping(value = "/collectionforecastExcel", method = RequestMethod.POST)
	public @ResponseBody CollectionForecastResultBean collectionforecastExcel(@RequestBody CollectionForecastResultBean List, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {

			collectionForecastService.collectionforecastExcel(ConfigurationProps.exportFilesPath, List);
			List.setFileName("Collectionforecast_GFS.xlsx");
			List.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3729", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return List;
	}
	
	@RequestMapping("/getCustomerList")
	public @ResponseBody CorgCustomerWiseResultBean getMLOList(@RequestParam Integer sortBy) throws CustomException {
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			objCorgCustomerWiseResultBean = collectionForecastService.getMLOList(sortBy);
		} catch (Exception e) {
			objCorgCustomerWiseResultBean.setSuccess(false);
			e.printStackTrace();
		}
		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping("/getPopupDtls")
	public @ResponseBody CollectionForecastResultBean getPopupDtls(@RequestBody CollectionForecastResultBean List) throws CustomException {
		CollectionForecastResultBean objCorgCustomerWiseResultBean = new CollectionForecastResultBean();
		try {
			objCorgCustomerWiseResultBean = collectionForecastService.getPopupDtls(List.getCustname(),List.getDate());
		} catch (Exception e) {
			objCorgCustomerWiseResultBean.setSuccess(false);
			e.printStackTrace();
		}
		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping("/getCustomer")
	public @ResponseBody List getCustomer() throws CustomException {
		List getpayer = new ArrayList();
		try {
			getpayer = collectionForecastService.getCustomer();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return getpayer;
	}
	
}
