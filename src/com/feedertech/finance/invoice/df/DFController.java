package com.feedertech.finance.invoice.df;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.jvoucher.JournalVoucherService;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/dfexclusion")
public class DFController {

	@Autowired
	private DFService dfService;
	
	@Autowired
	private JournalVoucherService objJournalService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody DFResultBean gettfListBean(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		DFResultBean objPurInvLstHdrResultBean = new DFResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setTfList(dfService.gettfListBean(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3685", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/save")
	public @ResponseBody DFResultBean save(@RequestBody DFBean objLpoBean) throws Exception {
		boolean isAdded = false;
		DFResultBean objResultBean = new DFResultBean();
		try {
		
			objResultBean = dfService.addtf(objLpoBean);
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return objResultBean;
	}
	
	@RequestMapping("/invoicenolist")
	public @ResponseBody List<SelectivityBean> getinvoiceNoList() throws CustomException {
		List<SelectivityBean> invoiceNoList = new ArrayList<>();
		try {
			invoiceNoList = dfService.getinvoiceNoList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return invoiceNoList;
	}
	
	@RequestMapping("/voyageList")
	public @ResponseBody List<CommonUtilityBean> getvoyageList(@RequestParam("vesselCode") String vessel) {
		
		List<CommonUtilityBean> portList = new ArrayList<>();		
		try {
			portList = dfService.getvoyageList(vessel);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return portList;
	}
	
	@RequestMapping("/getPortByVoyage")
	public @ResponseBody List<CommonUtilityBean> getportList(@RequestParam("voyage") String voyage) {
		
		List<CommonUtilityBean> portList = new ArrayList<>();		
		try {
			portList = dfService.getPortByVoyage(voyage);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return portList;
	}
	
	@RequestMapping(value ="/viewSubmitReport" , method = RequestMethod.POST)
	public @ResponseBody DFResultBean generateLoadingSummaryDetails(@RequestBody DFBean bean)
	      throws CustomException {
		DFResultBean objFinalLoadingSummaryResultBean = new DFResultBean();
		try {
			objFinalLoadingSummaryResultBean = dfService.getViewLoadingSummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3789","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody DFResultBean generateExcelReport(@RequestBody DFBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		DFResultBean objresultBean = new DFResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			dfService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("Df_Excess_loading_report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}
	
	@RequestMapping("/generateQuotInvoice")
	public @ResponseBody DFResultBean generateInvoice(@RequestBody DFBean bean) throws CustomException {

		DFResultBean objsummarybean = new DFResultBean();
		try {
			objsummarybean = dfService.generateInvoice(bean);
		} catch (Exception e) {
			if (e.getMessage() != null) {
				e.printStackTrace();
				objsummarybean.setMessage(e.getMessage());
				objsummarybean.setSuccess(false);
			}
		}

		return objsummarybean;
	}
	
	@RequestMapping(value ="/viewLoading" , method = RequestMethod.POST)
	public @ResponseBody DFResultBean viewLoading(@RequestBody DFBean bean)
	      throws CustomException {
		DFResultBean objFinalLoadingSummaryResultBean = new DFResultBean();
		try {
			objFinalLoadingSummaryResultBean = dfService.viewLoading(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping(value = "/dfJvInsert")
	public @ResponseBody DFResultBean dfJvInsert(@RequestBody DFBean objJournalVoucherData)
			throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		DFResultBean objResultBean = new DFResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objResultBean = dfService.dfJvInsert(objJournalVoucherData, userId);
		} catch (Exception e) {
			if (e.getCause() != null) {
				String exce = e.getCause().toString();
				objResultBean.setMessage(exce.replace("org.postgresql.util.PSQLException: ERROR:", " "));
				objResultBean.setSuccess(false);
			}
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3789","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objResultBean;
	}
	
	@RequestMapping(value ="/viewApprovedLoading" , method = RequestMethod.POST)
	public @ResponseBody DFResultBean viewApprovedLoading()
	      throws CustomException {
		DFResultBean objFinalLoadingSummaryResultBean = new DFResultBean();
		try {
			objFinalLoadingSummaryResultBean = dfService.viewApprovedLoading();
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3789","","Approved List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping(value ="/viewBOX" , method = RequestMethod.POST)
	public @ResponseBody DFResultBean viewBOX(@RequestBody DFBean bean)
	      throws CustomException {
		DFResultBean objFinalLoadingSummaryResultBean = new DFResultBean();
		try {
			objFinalLoadingSummaryResultBean = dfService.viewBOX(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3789","","BOX Loadings");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
}
