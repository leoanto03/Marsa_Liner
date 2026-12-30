package com.feedertech.finance.invoice.dfPurchaseLoad;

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
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/dfPurchaseLoading")
public class DFPurchaseLoadController {

	@Autowired
	private DFPurchaseLoadService dfService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody DFPurchaseLoadResultBean gettfListBean(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		DFPurchaseLoadResultBean objPurInvLstHdrResultBean = new DFPurchaseLoadResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setTfList(dfService.gettfListBean(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/save")
	public @ResponseBody DFPurchaseLoadResultBean save(@RequestBody DFPurchaseLoadBean objLpoBean) throws Exception {
		boolean isAdded = false;
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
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
	public @ResponseBody DFPurchaseLoadResultBean generateLoadingSummaryDetails(@RequestBody DFPurchaseLoadBean bean)
	      throws CustomException {
		DFPurchaseLoadResultBean objFinalLoadingSummaryResultBean = new DFPurchaseLoadResultBean();
		try {
			objFinalLoadingSummaryResultBean = dfService.getViewLoadingSummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3790","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody DFPurchaseLoadResultBean generateExcelReport(@RequestBody DFPurchaseLoadBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		DFPurchaseLoadResultBean objresultBean = new DFPurchaseLoadResultBean();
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
	public @ResponseBody DFPurchaseLoadResultBean generateInvoice(@RequestBody DFPurchaseLoadBean bean) throws CustomException {

		DFPurchaseLoadResultBean objsummarybean = new DFPurchaseLoadResultBean();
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
	public @ResponseBody DFPurchaseLoadResultBean viewLoading(@RequestBody DFPurchaseLoadBean bean)
	      throws CustomException {
		DFPurchaseLoadResultBean objFinalLoadingSummaryResultBean = new DFPurchaseLoadResultBean();
		try {
			objFinalLoadingSummaryResultBean = dfService.viewLoading(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping(value = "/dfJvprInsert")
	public @ResponseBody DFPurchaseLoadResultBean dfJvprInsert(@RequestBody DFPurchaseLoadBean objJournalVoucherData)
			throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objResultBean = dfService.dfJvprInsert(objJournalVoucherData, userId);
		} catch (Exception e) {
			if (e.getCause() != null) {
				String exce = e.getCause().toString();
				objResultBean.setMessage(exce.replace("org.postgresql.util.PSQLException: ERROR:", " "));
				objResultBean.setSuccess(false);
			}
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@RequestMapping(value ="/viewApprovedLoading" , method = RequestMethod.POST)
	public @ResponseBody DFPurchaseLoadResultBean viewApprovedLoading()
	      throws CustomException {
		DFPurchaseLoadResultBean objFinalLoadingSummaryResultBean = new DFPurchaseLoadResultBean();
		try {
			//objFinalLoadingSummaryResultBean = dfService.viewApprovedLoading();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping("/excessExport")
	public @ResponseBody DFPurchaseLoadResultBean excessExport(@RequestBody DFPurchaseLoadBean objBean) throws Exception{
		DFPurchaseLoadResultBean rBean = new DFPurchaseLoadResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			rBean.setMessage(dfService.excessPurchaseExport(objBean, ConfigurationProps.exportFilesPath, number));
			
			if(rBean.getMessage().equalsIgnoreCase("")) {
			rBean.setFilePath(ConfigurationProps.exportFilesPath);
			rBean.setFileName("Provision_Report" + number + ".xlsx");
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
}
