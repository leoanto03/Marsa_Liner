package com.feedertech.common.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.QuantityRateReportBean;
import com.feedertech.common.model.QuantityRateReportResultBean;
import com.feedertech.common.service.QuantityRateReportService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;

@Controller
@RequestMapping(value = "app/quantityRate")
public class QuantityRateReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuantityRateReportController.class);

	@Autowired
	private QuantityRateReportService qantityRateReportService;

	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/reportDesign")
	public @ResponseBody QuantityRateReportResultBean reportDesign() throws CustomException {
		QuantityRateReportResultBean quantityRateReportResultBean = new QuantityRateReportResultBean();

		try {
			quantityRateReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "QtyVsRate.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quantityRateReportResultBean;
	}

	@RequestMapping("/list")
	public @ResponseBody QuantityRateReportResultBean getQuatityRateList(@RequestBody QuantityRateReportBean bean) throws CustomException {
		QuantityRateReportResultBean quantityRateReportResultBean = new QuantityRateReportResultBean();

		try {
			quantityRateReportResultBean.setlQuantityRateReportBean(qantityRateReportService.getQuatityRateList(bean));
			quantityRateReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0205", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return quantityRateReportResultBean;
	}

	@RequestMapping(value = "/viewExcel", method = RequestMethod.POST)
	public @ResponseBody QuantityRateReportResultBean exportExcel(@RequestBody QuantityRateReportResultBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		QuantityRateReportResultBean quantityRateReportResultBean = new QuantityRateReportResultBean();
		try {
			List<QuantityRateReportBean> ob = bean.getlQuantityRateReportBean();
			if(bean.getlQuantityRateReportBean()==null || bean.getlQuantityRateReportBean().size()==0){
				ob = qantityRateReportService.getQuatityRateList(bean.getBean());
			}
			
			qantityRateReportService.excellexport(ob, ConfigurationProps.exportFilesPath, bean.getBean().getFilename());

			quantityRateReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0205", "", "EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return quantityRateReportResultBean;
	}

	@RequestMapping("/getQuotation")
	public @ResponseBody List getQuotation() throws CustomException {
		List sQuotation = new ArrayList();

		try {
			sQuotation = qantityRateReportService.getQuotation();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sQuotation;
	}
}
