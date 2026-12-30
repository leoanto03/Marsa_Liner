package com.feedertech.common.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.ContainerInvoiceReportBean;
import com.feedertech.common.model.ContainerInvoiceReportResultBean;
import com.feedertech.common.service.ContainerInvoiceReportService;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/containerInvoice")
public class ContainerInvoiceReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ContainerInvoiceReportController.class);

	@Autowired
	private ContainerInvoiceReportService containerInvoiceReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody ContainerInvoiceReportResultBean getContainerInvoiceList(@RequestBody ContainerInvoiceReportBean bean) throws CustomException {
		ContainerInvoiceReportResultBean containerInvoiceReportResultBean = new ContainerInvoiceReportResultBean();
		System.out.println(new Date());
		try {
			containerInvoiceReportResultBean.setlContainerInvoiceReportBean(containerInvoiceReportService.getslotmsghdr(bean));
			containerInvoiceReportResultBean.setSuccess(true);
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
		System.out.println(new Date());
		return containerInvoiceReportResultBean;
	}

	@RequestMapping(value = "/viewExcel", method = RequestMethod.POST)
	public void exportExcel(@RequestBody ContainerInvoiceReportBean bean, HttpServletRequest request, HttpServletResponse response) throws CustomException {

		try {
			List<ContainerInvoiceReportBean> ob = new ArrayList<ContainerInvoiceReportBean>();
			String filepath = request.getServletContext().getRealPath("/tempdoc");
			ob = containerInvoiceReportService.getslotmsghdr(bean);
			containerInvoiceReportService.excellexport(ob, filepath);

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

	}

	@RequestMapping(value = "/invoice", method = RequestMethod.GET)
	public @ResponseBody ContainerInvoiceReportResultBean getInvoice(@RequestParam String invoice) throws CustomException {
		ContainerInvoiceReportResultBean containerInvoiceReportResultBean = new ContainerInvoiceReportResultBean();
		try {
			containerInvoiceReportResultBean.setlContainerInvoiceReportBean(containerInvoiceReportService.getInvoice(invoice));
			containerInvoiceReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return containerInvoiceReportResultBean;

	}

	@RequestMapping(value = "/container", method = RequestMethod.GET)
	public @ResponseBody ContainerInvoiceReportResultBean getContainer(@RequestParam String container) throws CustomException {
		ContainerInvoiceReportResultBean containerInvoiceReportResultBean = new ContainerInvoiceReportResultBean();
		try {
			containerInvoiceReportResultBean.setlContainerInvoiceReportBean(containerInvoiceReportService.getContainer(container));
			containerInvoiceReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return containerInvoiceReportResultBean;

	}

	@RequestMapping(value = "/blnumber", method = RequestMethod.GET)
	public @ResponseBody ContainerInvoiceReportResultBean getBlNumber(@RequestParam String blnumber) throws CustomException {
		ContainerInvoiceReportResultBean containerInvoiceReportResultBean = new ContainerInvoiceReportResultBean();
		try {
			containerInvoiceReportResultBean.setlContainerInvoiceReportBean(containerInvoiceReportService.getBlNumber(blnumber));
			containerInvoiceReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return containerInvoiceReportResultBean;

	}

}
