package com.feedertech.salesmktg.transRevRpt;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceService;
import com.feedertech.finance.invoice.InvoiceController;

@Controller
@RequestMapping(value = "app/transRevRpt")
public class TransRevenueReportController {

	private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceController.class);

	@Autowired
	private TransRevenueReportService transRevenueReportService;
	
	@Autowired
	DisbursementInvoiceService objDisbursementInvoiceService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/reportDesign")
	public @ResponseBody TransRevenueReportResultBean reportDesign() throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "transrevenuereport.xml"));

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transRevenueReportResultBean;
	}

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean exportExcel(@RequestBody TransRevenueReportResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransRevenueReportResultBean reportBuilderResultBean = new TransRevenueReportResultBean();
		try {
			transRevenueReportService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	@RequestMapping("/rotationNumber")
	public @ResponseBody CommonUtilityResultBean rotationNumber(@RequestBody String voyageNo) throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(transRevenueReportService.getRotationNumber(voyageNo));

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/lineCode")
	public @ResponseBody CommonUtilityResultBean lineCode() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();

		try {
			commonUtilityResultBean.setCommonUtilityBean(transRevenueReportService.getLineCode());

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}
	
	@RequestMapping("/accountreportDesign")
	public @ResponseBody TransRevenueReportResultBean accountreportDesign() throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "transacctrevposting.xml"));

		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transRevenueReportResultBean;
	}

	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean search(@RequestBody TransRevenueReportBean transRevenueReportBean) throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setLtransRevenueReportBean(transRevenueReportService.search(transRevenueReportBean));
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3440", "", "Submit");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return transRevenueReportResultBean;

	}

	@RequestMapping(value = "/accountPosting", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean searchaccountposting(@RequestBody TransRevenueReportBean transRevenueReportBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setLtransAccountPostingBean(transRevenueReportService.accountPosting(transRevenueReportBean));
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3467", "", "Submit");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return transRevenueReportResultBean;

	}
	
	@RequestMapping(value = "/unallocatewithoutVoyage", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean unallocatewithoutVoyage(@RequestBody TransRevenueReportBean transRevenueReportBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean = transRevenueReportService.unallocatewithoutVoyage(transRevenueReportBean);
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	
	
	
	@RequestMapping(value = "/unallocatevoyagespecific", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean unallocatevoyagespecific(@RequestBody TransRevenueReportBean transRevenueReportBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();
System.out.println("helooooooooooooo");
		try {
			transRevenueReportResultBean = transRevenueReportService.unallocatevoyagespecific(transRevenueReportBean);
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
		
	
	@RequestMapping(value = "/accountTHCPosting", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean accountTHCPosting(@RequestBody TransRevenueReportBean transRevenueReportBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setLtransAccountPostingBean(transRevenueReportService.accountTHCPosting(transRevenueReportBean));
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3486", "", "Submit");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return transRevenueReportResultBean;

	}
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean exportExcel(@RequestBody TransRevenueReportResultBean transRevenueReportResultBean,
			HttpServletRequest request) throws CustomException {

		try {
			transRevenueReportService.exportExcel(transRevenueReportResultBean, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	@RequestMapping(value = "/exportTranscostExcel", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean exportTranscostExcel(@RequestBody TransRevenueReportResultBean transRevenueReportResultBean,
			HttpServletRequest request) throws CustomException {

		try {
			transRevenueReportService.exportTranscostExcel(transRevenueReportResultBean, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	
	
	@RequestMapping(value = "/exportTranscostAllDataExcel", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean exportTranscostAllDataExcel(@RequestBody TransRevenueReportResultBean transRevenueReportResultBean,
			HttpServletRequest request) throws CustomException {

		try {
			transRevenueReportService.exportTranscostAllDataExcel(transRevenueReportResultBean, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}

	@RequestMapping(value = "/postingexportExcel", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean postingexportExcel(@RequestBody TransRevenueReportResultBean transRevenueReportResultBean,
			HttpServletRequest request) throws CustomException {

		try {
			transRevenueReportService.postingexportExcel(transRevenueReportResultBean, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	
	@RequestMapping(value = "/thcpostingexportExcel", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean thcpostingexportExcel(@RequestBody TransRevenueReportResultBean transRevenueReportResultBean,
			HttpServletRequest request) throws CustomException {

		try {
			transRevenueReportService.thcpostingexportExcel(transRevenueReportResultBean, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	@RequestMapping(value = "/splitJv", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean accountSplitJv(@RequestBody TransAccountPostingBean transAccountPostingBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setLtransAccountPostingBean(transRevenueReportService.accountSplitJv(transAccountPostingBean));
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	
	@RequestMapping(value = "/invoiceApproval", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean invoiceApproval(@RequestBody TransRevenueReportBean transRevenueReportBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setlInvoiceApprovalBean(transRevenueReportService.invoiceApproval(transRevenueReportBean));
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	 
	
	@RequestMapping(value = "/insertinvoiceApproval", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean insertinvoiceApproval(@RequestBody TransRevenueReportResultBean bean)
			  {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean=transRevenueReportService.insertinvoiceApproval(bean.getlInvoiceApprovalBean());
		
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
		 

		}

		return transRevenueReportResultBean;

	}
	
	@RequestMapping(value = "/containerdetails", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean getContainerDetails(@RequestBody InvoiceApprovalBean bean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setlInvoiceApprovalBean(transRevenueReportService.getContainerDetails(bean));
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	
	 
	
	@RequestMapping(value = "/invoiceApprovalList", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean invoiceApprovalList(@RequestBody TransRevenueReportBean transRevenueReportBean,
			HttpServletRequest request) throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean =new TransRevenueReportResultBean();
		try {
			transRevenueReportService.invoiceApprovalList(transRevenueReportBean, ConfigurationProps.exportFilesPath,transRevenueReportBean.getFilname());
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	
	
	@RequestMapping(value = "/portInvoice", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean portInvoice(@RequestBody TransRevenueReportBean transRevenueReportBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean=transRevenueReportService.portInvoice(transRevenueReportBean);
			
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}
		return transRevenueReportResultBean;
	}
	
	@RequestMapping(value = "/piaSchedulerInvoiceApproval", method = RequestMethod.POST)
	public @ResponseBody TransRevenueReportResultBean piaSchedulerInvoiceApproval(@RequestBody TransRevenueReportBean transRevenueReportBean)
			throws CustomException {
		TransRevenueReportResultBean transRevenueReportResultBean = new TransRevenueReportResultBean();

		try {
			transRevenueReportResultBean.setlInvoiceApprovalBean(transRevenueReportService.piaSchedulerInvoiceApproval(transRevenueReportBean));
			transRevenueReportResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			transRevenueReportResultBean.setSuccess(false);
			transRevenueReportResultBean.setMessage(e.getMessage());
			throw new CustomException();

		}

		return transRevenueReportResultBean;

	}
	
	//Controller change
	@RequestMapping("/getViewData")
	public @ResponseBody DisbursementInvoiceBean getViewData(@RequestParam("disbursementNo") String disbursementNo) throws CustomException {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {
			objDisbursementInvoiceBean=objDisbursementInvoiceService.getViewData(disbursementNo);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceBean;
	}
	
	@RequestMapping("/getCount")
	public @ResponseBody int getLoading(@RequestParam("loading") String formCode) throws CustomException {
		int lCompanyList =0;

		try {
			lCompanyList = transRevenueReportService.getLoading(formCode);
			System.out.println(lCompanyList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lCompanyList;
	}
}