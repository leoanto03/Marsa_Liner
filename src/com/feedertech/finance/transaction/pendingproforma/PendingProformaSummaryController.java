package com.feedertech.finance.transaction.pendingproforma;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/pendingproforma")
public class PendingProformaSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PendingProformaSummaryController.class);

	@Autowired
	private PendingProformaSummaryService pendingProformaService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${file.upload.serverPath}")
	private String uploadFileSrvPath;

	@Value("${file.upload.absolutePath}")
	private String uploadFileAbsPath;
	
	
	
	@RequestMapping("/vessel")
	public @ResponseBody PendingProformaSummaryResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		PendingProformaSummaryResultBean objsummarybean = null;
		try {
			objsummarybean = pendingProformaService.getvessel(formCode);
			//objsummarybean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "proformaBookingSummary.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}
	
	
	@RequestMapping("/voyageList")
	public @ResponseBody List getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = pendingProformaService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}
	
	
	
	
	@RequestMapping("/slot")
	public @ResponseBody PendingProformaSummaryResultBean getslot() throws CustomException {
		PendingProformaSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = pendingProformaService.getslot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}
	
	
	
	@RequestMapping("/stack")
	public @ResponseBody PendingProformaSummaryResultBean getStack() throws CustomException {
		PendingProformaSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = pendingProformaService.getStack();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}
	
	
	
	
	@RequestMapping("/pol")
	public @ResponseBody PendingProformaSummaryResultBean getpol(@RequestBody String voyageNo) throws CustomException {
		PendingProformaSummaryResultBean objsummarybean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objsummarybean = pendingProformaService.getpol(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objsummarybean;
	}

	
	
	@RequestMapping("/pod")
	public @ResponseBody PendingProformaSummaryResultBean getpod(@RequestBody String voyageNo) throws CustomException {
		PendingProformaSummaryResultBean objsummarybean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objsummarybean = pendingProformaService.getpod(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objsummarybean;
	}
	
	
	
	@RequestMapping("/bookingdtlList")
	public @ResponseBody PendingProformaSummaryResultBean getBookingdtl() throws CustomException {
		PendingProformaSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = pendingProformaService.getBookingdtl();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}
	
	
	@RequestMapping(value = "/searchInvoiceDtl", method = RequestMethod.POST)
	public @ResponseBody PendingProformaSummaryResultBean searchInvoiceDtl(@RequestBody PendingProformaSummary pendingProformaSummary) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		pendingProformaSummary.setUserId(userId);
		PendingProformaSummaryResultBean pendingProformaSummaryResultBean = new PendingProformaSummaryResultBean();
		pendingProformaSummaryResultBean.setInvoiceBean(pendingProformaService.searchInvoiceDtl(pendingProformaSummary));
		pendingProformaSummaryResultBean.setSuccess(true);
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3592", "", "SEARCH INVOICE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		return pendingProformaSummaryResultBean;
	}
	
	
	
	
	@RequestMapping(value = "/searchFreightDtl", method = RequestMethod.POST)
	public @ResponseBody PendingProformaSummaryResultBean searchfreightDtl(@RequestBody PendingProformaSummary pendingProformaSummary) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		pendingProformaSummary.setUserId(userId);
		PendingProformaSummaryResultBean pendingProformaSummaryResultBean = new PendingProformaSummaryResultBean();
		pendingProformaSummaryResultBean.setInvoiceBean(pendingProformaService.searchFreightDtl(pendingProformaSummary));
		pendingProformaSummaryResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3592", "", "SEARCH FREIHHT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return pendingProformaSummaryResultBean;
	}
	
	
	
	
	
	
	
}
