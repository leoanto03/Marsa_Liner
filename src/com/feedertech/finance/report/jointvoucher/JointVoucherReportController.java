package com.feedertech.finance.report.jointvoucher;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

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
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.invoice.InvoiceController;

@Controller
@RequestMapping(value = "app/jointvoureport")
public class JointVoucherReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceController.class);

	@Autowired
	private JointVoucherReportService jointVoucherReportService;

	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/reportDesign")
	public @ResponseBody JointVoucherReportResultBean reportDesign() throws CustomException {
		JointVoucherReportResultBean transRevenueReportResultBean = new JointVoucherReportResultBean();

		try {
			transRevenueReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "transrevenuereport.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transRevenueReportResultBean;
	}

	@RequestMapping("/accountreportDesign")
	public @ResponseBody JointVoucherReportResultBean accountreportDesign() throws CustomException {
		JointVoucherReportResultBean transRevenueReportResultBean = new JointVoucherReportResultBean();

		try {
			transRevenueReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "transacctrevposting.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transRevenueReportResultBean;
	}


	@RequestMapping(value = "/excel", method = RequestMethod.POST)
	public @ResponseBody JointVoucherReportResultBean exportExcel(@RequestBody JointVoucherReportResultBean jointVoucherReportResultBean,
			HttpServletRequest request) throws CustomException {

		try {
			String alert=jointVoucherReportService.exportExcel(jointVoucherReportResultBean, ConfigurationProps.exportFilesPath);
			if(!alert.isEmpty()){
				jointVoucherReportResultBean.setMessage(alert);
				jointVoucherReportResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jointVoucherReportResultBean.setSuccess(false);
			jointVoucherReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3481", "", "Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return jointVoucherReportResultBean;

	}
	
	@RequestMapping(value = "/cashflowexcel", method = RequestMethod.POST)
	public @ResponseBody JointVoucherReportResultBean cashflowexportExcel(@RequestBody JointVoucherReportResultBean jointVoucherReportResultBean,
			HttpServletRequest request) throws CustomException {

		try {
			jointVoucherReportService.excellexportCashflow(jointVoucherReportResultBean, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			jointVoucherReportResultBean.setSuccess(false);
			jointVoucherReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3482", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return jointVoucherReportResultBean;

	}
	@RequestMapping(value = "/jvallocation", method = RequestMethod.POST)
	public @ResponseBody JointVoucherReportResultBean jvallocation(@RequestParam("voyage") String voyage,@RequestParam("amount") double  total,
			@RequestParam("jvDate") String  jvDate,HttpServletRequest request)   {
		JointVoucherReportResultBean bean=new JointVoucherReportResultBean();
		try {
			System.out.println(total);
		bean=	jointVoucherReportService.jvallocation(voyage,total, jvDate);
	 
		
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
			

		}

		return bean;

	}
	

}