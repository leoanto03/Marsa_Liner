package com.feedertech.finance.controlscreen.mda;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/mdaaccounting")
public class MDAAccountingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(MDAAccountingController.class);

	@Autowired
	MDAAccountingService objMDAAccountingService;

//get list
	@RequestMapping("/getMdaList")
	public @ResponseBody MDAAccountingResultBean getMDAList(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		List<MDAAccountingBean> lMdaList = new ArrayList<>();
		try {
			//System.out.println("getMdaList"+agentCode);
			lMdaList = objMDAAccountingService.getMDAList(objMDAAccountingBean);
			objMDAAccountingResultBean.setlMdaList(lMdaList);
			objMDAAccountingResultBean.setSuccess(true);
			objMDAAccountingResultBean.setUserAgent(isAgent);
			objMDAAccountingResultBean.setUserId(userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	
	@RequestMapping("/getSupplierYear")
	public @ResponseBody MDAAccountingResultBean getSupplierYear(@RequestParam("agent") String agentCode,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		List<MDAAccountingBean> lSupplierYearList = new ArrayList<>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		try {
			
			lSupplierYearList = objMDAAccountingService.getSupplierYear(agentCode,companyCode);
			objMDAAccountingResultBean.setlSupplierYearList(lSupplierYearList);
			objMDAAccountingResultBean.setUserAgent(isAgent);
			objMDAAccountingResultBean.setUserId(userDetails.getUserId());
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	@RequestMapping("/getSupplierMonth")
	public @ResponseBody MDAAccountingResultBean getSupplierMonth(@RequestParam("agent") String agentCode,@RequestParam("companyCode") String companyCode,@RequestParam("year") String year) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		List<MDAAccountingBean> lSupplierMonthList = new ArrayList<>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		try {
			
			lSupplierMonthList = objMDAAccountingService.getSupplierMonth(agentCode,companyCode,year);
			objMDAAccountingResultBean.setlSupplierMonthList(lSupplierMonthList);
			objMDAAccountingResultBean.setUserAgent(isAgent);
			objMDAAccountingResultBean.setUserId(userDetails.getUserId());
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	@RequestMapping("/getMdaListAgent")
	public @ResponseBody MDAAccountingResultBean getMDAListAgent(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		List<MDAAccountingBean> lMdaAgentList = new ArrayList<>();
		try {
			//System.out.println("getMdaList"+agentCode);
			lMdaAgentList = objMDAAccountingService.getMDAListAgent(objMDAAccountingBean);
			objMDAAccountingResultBean.setlMdaList(lMdaAgentList);
			objMDAAccountingResultBean.setSuccess(true);
			objMDAAccountingResultBean.setUserAgent(isAgent);
			objMDAAccountingResultBean.setUserId(userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	@RequestMapping("/getMdaAgentList")
	public @ResponseBody MDAAccountingResultBean getMdaAgentList() throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		List<MDAAccountingBean> lMdaList = new ArrayList<>();
		try {
			lMdaList = objMDAAccountingService.getMdaAgentList();
			objMDAAccountingResultBean.setlMdaList(lMdaList);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	@RequestMapping("/getPostponedList")
	public @ResponseBody MDAAccountingResultBean getPostponedList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		List<MDAAccountingBean> lMdaMonthlyList = new ArrayList<>();
		List<MDAAccountingBean> postponedlist = new ArrayList<>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		try {
			
			int originalmonth = month;
			int originalyear = year;
						
			if(month == 1){
				int mon = 12;
				int lastyear = year - 1;
				postponedlist =	objMDAAccountingService.getPostPonedList(agentCode,mon,lastyear,companyCode,originalmonth,originalyear);
			}else{
				postponedlist =	objMDAAccountingService.getPostPonedList(agentCode,month-1,year,companyCode,originalmonth,originalyear);
			}
			
			
			objMDAAccountingResultBean.setlMdaMonthlyList(lMdaMonthlyList);
			objMDAAccountingResultBean.setPostPonedList(postponedlist);
			objMDAAccountingResultBean.setUserAgent(isAgent);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	@RequestMapping("/getRejectedDAList")
	public @ResponseBody MDAAccountingResultBean getRejectedDAList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		List<MDAAccountingBean> rejectedDAList = new ArrayList<>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		try {
						
//			if(month == 1){
//				int mon = 12;
//				int lastyear = year - 1;
//				rejectedDAList =	objMDAAccountingService.getRejectedDAList(agentCode,mon,lastyear,companyCode);
//			}else{
				rejectedDAList =	objMDAAccountingService.getRejectedDAList(agentCode,month,year,companyCode);
//			}
			
			
			objMDAAccountingResultBean.setRejectedDAList(rejectedDAList);
			objMDAAccountingResultBean.setUserAgent(isAgent);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	@RequestMapping("/getMonthlyDisbursementAgent")
	public @ResponseBody MDAAccountingResultBean getMonthlyDisbursementAgent(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		List<MDAAccountingBean> lMdaMonthlyList = new ArrayList<>();
		List<MDAAccountingBean> postponedlist = new ArrayList<>();
		List<MDAAccountingBean> rejectedDAList = new ArrayList<>();
		int originalmonth = month;
	    int originalyear = year;
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		try {
			
			lMdaMonthlyList = objMDAAccountingService.getMDAMonthlyList(agentCode,month,year,companyCode);
			
			if(month == 1){
				int mon = 12;
				int lastyear = year - 1;
				postponedlist =	objMDAAccountingService.getPostPonedList(agentCode,mon,lastyear,companyCode,originalmonth,originalyear);
			}else{
				postponedlist =	objMDAAccountingService.getPostPonedList(agentCode,month-1,year,companyCode,originalmonth,originalyear);
			}
			
//			if(month == 1){
//				int mon = 12;
//				int lastyear = year - 1;
//				rejectedDAList = objMDAAccountingService.getRejectedDAList(agentCode,mon,lastyear,companyCode);
//			}else{
				rejectedDAList = objMDAAccountingService.getRejectedDAList(agentCode,month,year,companyCode);
			//}
			
			
			
			objMDAAccountingResultBean.setRejectedDAList(rejectedDAList);
			objMDAAccountingResultBean.setlMdaMonthlyList(lMdaMonthlyList);
			objMDAAccountingResultBean.setPostPonedList(postponedlist);
			objMDAAccountingResultBean.setUserAgent(isAgent);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	
	
	@RequestMapping("/getUnbudgetCostForAgent")
	public @ResponseBody MDAAccountingResultBean getUnbudgetCostForAgent(@RequestParam("agent") String agentCode,@RequestParam("month") int month,@RequestParam("year") int year,@RequestParam("companyCode") String companyCode ) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		List<MDAAccountingDtlBean> unBudgetedCostList = new ArrayList<>();
		try {
			unBudgetedCostList = objMDAAccountingService.getUnbudgetCostForAgent(agentCode,month,year,companyCode);
			objMDAAccountingResultBean.setUnBudgetedCostList(unBudgetedCostList);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	
	
	//get edit
	@RequestMapping("/getMDADetails")
	public @ResponseBody MDAAccountingBean getMDADetails(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		try {
			objMDAAccountingBean = objMDAAccountingService.getMDADetails(agentCode,month,year,companyCode);
			objMDAAccountingBean.setUserAgent(isAgent);
			objMDAAccountingBean.setUserID(userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingBean;
	}
	@RequestMapping("/exportExcelNew")
	public @ResponseBody MDAAccountingResultBean exportExcelnew(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objAccountingResultBean = new MDAAccountingResultBean();
		boolean isSuccess=false;
		try {
			
			isSuccess = objMDAAccountingService.exportExcelnew(agentCode,month,year,ConfigurationProps.exportFilesPath,companyCode);
			objAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objAccountingResultBean;
	}
	
	@RequestMapping("/exportExcel")
	public @ResponseBody MDAAccountingResultBean exportExcel(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objAccountingResultBean = new MDAAccountingResultBean();
		boolean isSuccess=false;
		try {
			
			isSuccess = objMDAAccountingService.exportExcel(agentCode,month,year,ConfigurationProps.exportFilesPath,companyCode);
			objAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objAccountingResultBean;
	}
	
	 @RequestMapping(value ="/Excel",method = RequestMethod.POST)
		public @ResponseBody MDAAccountingResultBean excellexport(@RequestBody List<MDAAccountingDtlBean> rowCollectionsplit, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
		 MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			try {
				objMDAAccountingService.excellexport(rowCollectionsplit, ConfigurationProps.exportFilesPath);
				objMDAAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return objMDAAccountingResultBean;
		}
	
	@RequestMapping("/getAgentCollectionList")
	public @ResponseBody MDAAccountingResultBean getAgentCollectionList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		
		List<MDAAccountingDtlBean> lAgentCollectionList = new ArrayList<>();
		try {
			lAgentCollectionList = objMDAAccountingService.getAgentCollectionList(agentCode,month,year,companyCode);
			objMDAAccountingResultBean.setlAgentCollectionList(lAgentCollectionList);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
	
	@RequestMapping("/getOtherCreditlist")
	public @ResponseBody MDAAccountingResultBean getOtherCreditlist(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		
		List<MDAAccountingDtlBean> lOtherCreditList = new ArrayList<>();
		try {
			lOtherCreditList = objMDAAccountingService.getOtherCreditlist(agentCode,month,year,companyCode);
			objMDAAccountingResultBean.setlOtherCreditList(lOtherCreditList);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	
   @RequestMapping("/saveMda")
	public @ResponseBody MDAAccountingResultBean saveMda(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		boolean isSuccess =false;
		try {
			isSuccess = objMDAAccountingService.saveMda(objMDAAccountingBean);
			objMDAAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
   
   @RequestMapping("/saveSubmitMda")
  	public @ResponseBody MDAAccountingResultBean saveSubmitMda(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
  		boolean isSuccess =false;
  		try {
  			isSuccess = objMDAAccountingService.saveSubmitMda(objMDAAccountingBean);
  			objMDAAccountingResultBean.setSuccess(isSuccess);
  		} catch (Exception e) {
  			//LOGGER.error("Error", e);
  			throw new CustomException();
  		}

  		return objMDAAccountingResultBean;
  	}
   
   
   
	
   @RequestMapping("/updateMda")
  	public @ResponseBody MDAAccountingResultBean updateMda(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
  		boolean isSuccess =false;
  		try {
  			isSuccess = objMDAAccountingService.updateMda(objMDAAccountingBean);
  			objMDAAccountingResultBean.setSuccess(isSuccess);
  		} catch (Exception e) {
  			//LOGGER.error("Error", e);
  			throw new CustomException();
  		}

  		return objMDAAccountingResultBean;
  	}
   
   
   @RequestMapping("/updateSubmitMda")
 	public @ResponseBody MDAAccountingResultBean updateSubmitMda(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
 		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
 		boolean isSuccess =false;
 		try {
 			isSuccess = objMDAAccountingService.updateSubmitMda(objMDAAccountingBean);
 			objMDAAccountingResultBean.setSuccess(isSuccess);
 		} catch (Exception e) {
 			//LOGGER.error("Error", e);
 			throw new CustomException();
 		}

 		return objMDAAccountingResultBean;
 	}
  
   
   
   
   
   
   @RequestMapping("/approve")
	public @ResponseBody MDAAccountingResultBean approve(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		boolean isSuccess =false;
		try {
			isSuccess = objMDAAccountingService.approve(objMDAAccountingBean);
			objMDAAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
   
   @RequestMapping("/approveClaim")
  	public @ResponseBody MDAAccountingResultBean approveClaim(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
  		boolean isSuccess =false;
  		try {
  			objMDAAccountingResultBean = objMDAAccountingService.approveClaim(objMDAAccountingBean);
  		} catch (Exception e) {
  			e.printStackTrace();
  			throw new CustomException();
  		}

  		return objMDAAccountingResultBean;
  	}

	@RequestMapping("/dropDown")
	public @ResponseBody MDAAccountingResultBean getDropDown() throws CustomException {
		
		MDAAccountingResultBean accountingResultBean = new MDAAccountingResultBean();
		try {

			accountingResultBean = objMDAAccountingService.getDropDown();
		} catch (Exception e) {
			throw new CustomException();
		}
		return accountingResultBean;
	}
	
	
	 @RequestMapping("/updateClosingBalance")
	  	public @ResponseBody MDAAccountingResultBean updateClosingBalance(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			isSuccess = objMDAAccountingService.updateClosingBalance(objMDAAccountingBean);
	  			objMDAAccountingResultBean.setSuccess(isSuccess);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
	 
	 
	 @RequestMapping("/getMatchTcBc")
		public @ResponseBody MDAAccountingResultBean getMatchTcBc(@RequestParam("agent") String agentCode,@RequestParam("month") int month,@RequestParam("year") int year,@RequestParam("companyCode") String companyCode) throws CustomException {
			MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			List<MDAAccountingBean> objMDAAccountingBean = new ArrayList<>();
			try {
				objMDAAccountingBean = objMDAAccountingService.getMatchTcBc(agentCode,month,year,companyCode);
				objMDAAccountingResultBean.setlMdaList(objMDAAccountingBean);
				objMDAAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return objMDAAccountingResultBean;
		}
	 
	 
	 @RequestMapping("/getApproveMda")
	 	public @ResponseBody MDAAccountingResultBean getApproveMda(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
	 		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	 		boolean isSuccess =false;
	 		try {
	 			isSuccess = objMDAAccountingService.getApproveMda(objMDAAccountingBean);
	 			objMDAAccountingResultBean.setSuccess(isSuccess);
	 		} catch (Exception e) {
	 			//LOGGER.error("Error", e);
	 			throw new CustomException();
	 		}

	 		return objMDAAccountingResultBean;
	 	}
	   
	 @RequestMapping("/getRemittancePaidList")
		public @ResponseBody MDAAccountingResultBean getRemittancePaidList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
			MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			
			List<MDAAccountingDtlBean> lRemittancePaidList = new ArrayList<>();
			try {
				lRemittancePaidList = objMDAAccountingService.getRemittancePaidList(agentCode,month,year,companyCode);
				objMDAAccountingResultBean.setlRemittancePaidList(lRemittancePaidList);
				objMDAAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return objMDAAccountingResultBean;
		}
	 
	 @RequestMapping("/getOtherDebitsList")
		public @ResponseBody MDAAccountingResultBean getOtherDebitsList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
			MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			
			List<MDAAccountingDtlBean> lOtherdebitslist = new ArrayList<>();
			try {
				lOtherdebitslist = objMDAAccountingService.getlOtherdebitslist(agentCode,month,year,companyCode);
				objMDAAccountingResultBean.setlOtherdebitslist(lOtherdebitslist);
				objMDAAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				//throw new CustomException();
				e.printStackTrace();			}

			return objMDAAccountingResultBean;
		}
	
	 @RequestMapping("/getRemittanceReceivedList")
		public @ResponseBody MDAAccountingResultBean getRemittanceReceivedList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
			MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			
			List<MDAAccountingDtlBean> lRemittanceReceivedList = new ArrayList<>();
			try {
				lRemittanceReceivedList = objMDAAccountingService.getRemittanceReceivedList(agentCode,month,year,companyCode);
				objMDAAccountingResultBean.setlRemittanceReceivedList(lRemittanceReceivedList);
				objMDAAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return objMDAAccountingResultBean;
		}
	 
	 @RequestMapping("/getOverDueFreightCollectionList")
		public @ResponseBody MDAAccountingResultBean getOverDueFreightCollectionList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
			MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			
			List<MDAAccountingDtlBean> lOverdueFreightList = new ArrayList<>();
			try {
				lOverdueFreightList = objMDAAccountingService.getOverDueFreightCollectionList(agentCode,month,year,companyCode);
				objMDAAccountingResultBean.setlOverDueFreightList(lOverdueFreightList);
				objMDAAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return objMDAAccountingResultBean;
		}

	 @RequestMapping("/approveAC")
	  	public @ResponseBody MDAAccountingResultBean approveAC(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			objMDAAccountingResultBean = objMDAAccountingService.approveAC(objMDAAccountingBean);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
   
	 
	 @RequestMapping("/approveOCR")
	  	public @ResponseBody MDAAccountingResultBean approveOCR(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			objMDAAccountingResultBean = objMDAAccountingService.approveOCR(objMDAAccountingBean);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
	 
	 
	 @RequestMapping("/getSubmitNilMsa")
		public @ResponseBody MDAAccountingResultBean getSubmitNilMsa(@RequestParam("agent") String agentCode,@RequestParam("companyCode") String companyCode) throws CustomException {
			MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			List<MDAAccountingBean> lMdaMonthlyList = new ArrayList<>();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String isAgent="False";
			if(userDetails.isAgent()){
				
				isAgent="True";
			}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
				
				isAgent="True";
			}
			
			try {
				
				lMdaMonthlyList = objMDAAccountingService.getSubmitNilMsa(agentCode,companyCode);
				objMDAAccountingResultBean.setNilMSaList(lMdaMonthlyList);
				objMDAAccountingResultBean.setUserAgent(isAgent);
				objMDAAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				//throw new CustomException();
				e.printStackTrace();
			}

			return objMDAAccountingResultBean;
		}
	 
	 
	 @RequestMapping("/voyageOPR")
	  	public @ResponseBody MDAAccountingResultBean voyageOPR(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			isSuccess = objMDAAccountingService.voyageOPR(objMDAAccountingBean);
	  			objMDAAccountingResultBean.setSuccess(isSuccess);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
	 
	 @RequestMapping("/uploadOtherCreditsFiles")
	  	public @ResponseBody MDAAccountingResultBean uploadOtherCreditsFiles(@RequestParam("file") MultipartFile[] multiFile) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			isSuccess = objMDAAccountingService.uploadOtherCreditsFiles(multiFile);
	  			objMDAAccountingResultBean.setSuccess(isSuccess);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
	 
	 @RequestMapping("/uploadOtherDebitsFiles")
	  	public @ResponseBody MDAAccountingResultBean uploadOtherDebitsFiles(@RequestParam("file") MultipartFile[] multiFile) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			isSuccess = objMDAAccountingService.uploadOtherDebitsFiles(multiFile);
	  			objMDAAccountingResultBean.setSuccess(isSuccess);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
	 
	 @RequestMapping("/approveOD")
	  	public @ResponseBody MDAAccountingResultBean approveOD(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			isSuccess = objMDAAccountingService.approveOD(objMDAAccountingBean);
	  			objMDAAccountingResultBean.setSuccess(isSuccess);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
	 
	 @RequestMapping("/rejectOD")
		public @ResponseBody MDAAccountingResultBean rejectOD(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode, @RequestParam("invoiceNo") String invoiceNo) throws CustomException {
			MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
			boolean isSuccess = false;
			
			try {
				isSuccess = objMDAAccountingService.rejectOD(agentCode,month,year,companyCode,invoiceNo);
				objMDAAccountingResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
				
			}

			return objMDAAccountingResultBean;
		}
	 
	 
	 // ADDED BY SUGAND FOR MULTI-VOYAGE
	 @RequestMapping("/approveOCRNew")
	 public @ResponseBody MDAAccountingResultBean approveOCRNew(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
	  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
	  		boolean isSuccess =false;
	  		try {
	  			objMDAAccountingResultBean = objMDAAccountingService.approveOCRNew(objMDAAccountingBean);
	  		} catch (Exception e) {
	  			//LOGGER.error("Error", e);
	  			throw new CustomException();
	  		}

	  		return objMDAAccountingResultBean;
	  	}
	 
	 // ADDED BY SUNDAR FOR UNALLOCATED EXPORT LIST
	 
	@RequestMapping(value = "/ExcelExport")
	public @ResponseBody boolean exportExcelNew(@RequestBody MDAAccountingBean invoiceBean, HttpServletRequest request, HttpServletResponse response) {

		MDAAccountingBean invoiceResultBean = new MDAAccountingBean();

		boolean isSuccess = false;
		try {
			List<MDAAccountingBean> MDAAccountingBean = new ArrayList<>();
			isSuccess = excellexport(ConfigurationProps.exportFilesPath, invoiceBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	public boolean excellexport(String sFilePath, MDAAccountingBean invoiceBean) {
		try {
			List<MDAAccountingBean> MDAAccountingBean1 = new ArrayList<>();
			List<MDAAccountingBean> MDAAccountingBean2 = new ArrayList<>();
			MDAAccountingBean MDAAccountingBean = objMDAAccountingService.getvoyageUnallocatedList1(invoiceBean);
			MDAAccountingBean1 = MDAAccountingBean.getMdaAccoutingList();
			MDAAccountingBean2 = MDAAccountingBean.getMdaAccoutingListTerm();
			// objGeneralInvoiceService.getInvoiceReport(invoiceBean);

			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);

			// HSSFWorkbook workbook = new HSSFWorkbook();
			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style6 = (XSSFCellStyle) workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style6.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style4 = (XSSFCellStyle) workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(my_style.ALIGN_RIGHT);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("UN ALLOCATED ENTRIES");
			SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("UN ALLOCATED ENTRIES ITEM WISE");
			excelSheet.setRandomAccessWindowSize(100);
			excelSheet1.setRandomAccessWindowSize(100);// keep 100 rows in
														// memory,

			// HSSFSheet excelSheet = workbook.createSheet("General Ledger");

			// set main header
			setExcelMainHeadergi(excelSheet, my_style);
			setExcelMainHeadergi1(excelSheet1, my_style);

			// set header
			setExcelHeaderBygi(excelSheet, my_style1);
			setExcelHeaderBygi1(excelSheet1, my_style1);

			/*
			 * for (int i = 0; i < 21; i++) { excelSheet.autoSizeColumn(i); }
			 */

			// set Data
			setExcelRowsBygi(workbook, excelSheet, MDAAccountingBean1, my_style1, my_style2, my_style3, my_style4, my_style6);

			setExcelRowsBygi1(workbook, excelSheet1, MDAAccountingBean2, my_style1, my_style2, my_style3, my_style4, my_style6);
			
			for (int i = 0; i < 6; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (int j = 0; j < 7; j++) {
				excelSheet1.autoSizeColumn(j);
			}

			String fileName = null;

			fileName = "UnAllocatedEntries";

			writeExcelNew(workbook, sFilePath, fileName);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}

	public void setExcelMainHeadergi(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 5));
		Cell cell = row.createCell(0);
		cell.setCellValue("UN ALLOCATED ENTRIES");
		cell.setCellStyle(my_style);
	}

	public void setExcelMainHeadergi1(SXSSFSheet excelSheet1, XSSFCellStyle my_style) {
		Row row = excelSheet1.createRow(0);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 6));
		Cell cell = row.createCell(0);
		cell.setCellValue("UN ALLOCATED ENTRIES ITEM WISE");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderBygi(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow(2);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
//			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("VOYAGE");
//			excelSheet.setColumnWidth(1, (short) ((30 * 15) / ((double) 1 / 20)));

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("PORT");
//			excelSheet.setColumnWidth(2, (short) ((30 * 15) / ((double) 1 / 20)));

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("ACCOUNT HEAD");
//			excelSheet.setColumnWidth(3, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("AMOUNT");
//			excelSheet.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("MONTH-YEAR");
//			excelSheet.setColumnWidth(0, (short) ((30 * 10) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderBygi1(SXSSFSheet excelSheet1, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet1.createRow(2);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
//			excelSheet1.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("VOYAGE");
//			excelSheet1.setColumnWidth(1, (short) ((30 * 15) / ((double) 1 / 20)));

			Cell cell4 = row.createCell(2);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("PORT");
//			excelSheet1.setColumnWidth(2, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell7 = row.createCell(3);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("ACCOUNT HEAD");
//			excelSheet1.setColumnWidth(3, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell6 = row.createCell(4);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("CHARGE TYPE");
//			excelSheet1.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("AMOUNT");
//			excelSheet1.setColumnWidth(5, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell8 = row.createCell(6);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("MONTH-YEAR");
//			excelSheet1.setColumnWidth(0, (short) ((30 * 10) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsBygi(SXSSFWorkbook workbook, SXSSFSheet excelSheet, List<MDAAccountingBean> MDAAccountingBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style6) {
		int record = 3, sno = 1;
		try {

			for (MDAAccountingBean MDAAccountingBean1 : MDAAccountingBean) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);

				Cell cell2 = row.createCell(0);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue((MDAAccountingBean1.getJournalVessel()));

				Cell cell3 = row.createCell(1);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(MDAAccountingBean1.getJournalVoyage());

				Cell cell4 = row.createCell(2);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(MDAAccountingBean1.getPortSequence());

				Cell cell5 = row.createCell(3);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(MDAAccountingBean1.getAccountHeadCode() + " - " + MDAAccountingBean1.getAccountHeadName());

				Cell cell7 = row.createCell(4);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue(MDAAccountingBean1.getJournalCredit());

				Cell cell8 = row.createCell(5);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(MDAAccountingBean1.getMonthOfYear());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsBygi1(SXSSFWorkbook workbook, SXSSFSheet excelSheet1, List<MDAAccountingBean> MDAAccountingBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style6) {
		int record = 3, sno = 1;
		try {

			for (MDAAccountingBean MDAAccountingBean1 : MDAAccountingBean) {
				Row row = excelSheet1.createRow(record++);
				row.setHeight((short) 350);

				Cell cell2 = row.createCell(0);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue((MDAAccountingBean1.getJournalVessel()));

				Cell cell3 = row.createCell(1);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(MDAAccountingBean1.getJournalVoyage());

				Cell cell5 = row.createCell(2);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(MDAAccountingBean1.getPortSequence());

				Cell cell8 = row.createCell(3);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(MDAAccountingBean1.getAccountHeadCode() + " - " + MDAAccountingBean1.getAccountHeadName());

				Cell cell6 = row.createCell(4);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(MDAAccountingBean1.getChargeType());

				Cell cell7 = row.createCell(5);
				cell7.setCellStyle(my_style6);
				cell7.setCellValue(MDAAccountingBean1.getJournalCredit());

				Cell cell9 = row.createCell(6);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(MDAAccountingBean1.getMonthOfYear());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcelNew(SXSSFWorkbook myWorkBook, String path, String filePathName) {
		String sOutFile = path + "/UnAllocatedEntries.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/UnAllocatedEntries.xls";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	 
	 // END
	
	@RequestMapping("/getSetOffList")
	public @ResponseBody MDAAccountingResultBean getSetOffList(@RequestParam("agent") String agentCode, @RequestParam("month") int month,@RequestParam("year") int year ,@RequestParam("companyCode") String companyCode) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		
		List<MDAAccountingDtlBean> lOverdueFreightList = new ArrayList<>();
		try {
			lOverdueFreightList = objMDAAccountingService.getSetOffList(agentCode,month,year,companyCode);
			objMDAAccountingResultBean.setlSetOffList(lOverdueFreightList);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	@RequestMapping("/getAgencyMonitoringList")
	public @ResponseBody MDAAccountingResultBean getAgencyMonitoringList(@RequestParam("agent") String agentCode, @RequestParam("month") int month, @RequestParam("year") int year)
			throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();

		List<MDAAccountingDtlBean> lAgencyMonitoringList = new ArrayList<>();
		try {
			lAgencyMonitoringList = objMDAAccountingService.getAgencyMonitoringList(agentCode, month, year);
			objMDAAccountingResultBean.setlAgencyMonitoringFeeList(lAgencyMonitoringList);
			objMDAAccountingResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			e.printStackTrace();
		}

		return objMDAAccountingResultBean;
	}
	
	// ADDED BY SUGAND
	
	@RequestMapping("/entirePostpone")
	public @ResponseBody MDAAccountingResultBean entirePostpone(@RequestBody DisbursementAccountingBean objDAAccountingBean) throws CustomException {
		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
		boolean isSuccess =false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			isSuccess = objMDAAccountingService.entirePostpone(objDAAccountingBean,userDetails.getUserId());
			objMDAAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objMDAAccountingResultBean;
	}
	
	// END
	
	//Added by Gokul
	@RequestMapping("/approveOtherCredit")
  	public @ResponseBody MDAAccountingResultBean approveOtherCredit(@RequestBody MDAAccountingBean objMDAAccountingBean) throws CustomException {
  		MDAAccountingResultBean objMDAAccountingResultBean = new MDAAccountingResultBean();
  		boolean isSuccess =false;
  		try {
  			objMDAAccountingResultBean = objMDAAccountingService.approveOtherCredit(objMDAAccountingBean);
  		} catch (Exception e) {
  			//LOGGER.error("Error", e);
  			throw new CustomException();
  		}

  		return objMDAAccountingResultBean;
  	}
	
//	@RequestMapping("/exportMsaValues")
//	public @ResponseBody MDAAccountingResultBean exportValues() {
//		MDAAccountingResultBean bean = new MDAAccountingResultBean();
//		String exportFilesPath = ConfigurationProps.exportFilesPath;
//		try {
//			bean.setDataList(objMDAAccountingService.getMsaList());
//			if (bean.getDataList().size() > 0) {
//				String fName = "/MsaExportedList.xls";
//				String fileName = exportFilesPath + fName;
//				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
//				workbook.createSheet("List", 0);
////				WritableSheet sheet1 = workbook.createSheet("List", 0);
////				for(int targetRowNum = 0; targetRowNum < 8; targetRowNum++) {
////					CellView rowView = sheet1.getRowView(targetRowNum);
////					rowView.setAutosize(true);
////				}
//				workbook.write();
//				workbook.close();
//				try (OutputStream os = new FileOutputStream(fileName)) {
//					List<String> headers = Arrays.asList("Sl.No", "Company", "Port", "Agent Name", "Last MSA Submitted Month", "Last MSA Submitted Year", "Last MSA Submitted Date", "Closing Balance(USD)", "Due To");
//					Context context = new Context();
//					context.putVar("msaList", bean.getDataList());
//					SimpleExporter exporter = new SimpleExporter();
//					exporter.gridExport(headers, bean.getDataList(), "slNo,companyCode,portCode,supplierName,lastSubmittedMonth,lastSubmittedYear,submittedDate,closingBalance,dueToStatus", os);
//					bean.setSuccess(true);
//				} catch (Exception e) {
//					bean.setSuccess(false);
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return bean;
//	}
	
	@RequestMapping("/exportMsaValues")
	public @ResponseBody MDAAccountingResultBean exportValues() throws CustomException {
		MDAAccountingResultBean bean = new MDAAccountingResultBean();
		try {
			
			
			bean = objMDAAccountingService.getMsaList();
		
			objMDAAccountingService.exportMSAExcel(bean.getDataList(), ConfigurationProps.exportFilesPath);
			bean.setFileName("/MsaExportedList.xls");
			bean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping("/approveAMF")
	public @ResponseBody CommonUtilityBean approveAMF(@RequestBody MDAAccountingBean objMDAAccountingBean) {
		CommonUtilityBean responseBean = new CommonUtilityBean();
		try {
			
			responseBean = objMDAAccountingService.approveAMF(objMDAAccountingBean);
			responseBean.setSuccess(true);
			
		} catch(Exception e) {
			responseBean.setSuccess(false);
			e.printStackTrace();
		}
		
		return responseBean;
	}
	 
}