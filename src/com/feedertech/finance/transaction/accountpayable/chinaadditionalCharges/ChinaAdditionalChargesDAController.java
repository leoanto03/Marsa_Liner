package com.feedertech.finance.transaction.accountpayable.chinaadditionalCharges;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/chinaadditionalChargeDA")
public class ChinaAdditionalChargesDAController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ChinaAdditionalChargesDAController.class);

	@Autowired
	private ChinaAdditionalChargesDAService disbursementAccountingService;

	// Populate Grid
	
	@Autowired
	AuditLogDAO auditLogDao;
	

	

	

	@RequestMapping("/expensesDelete")
	public @ResponseBody boolean deleteExpences(@RequestParam("exDescCode") int exDescCode) throws CustomException {
		boolean isSuccess = false;
		try {
			System.out.println("edit expense");
			isSuccess = disbursementAccountingService.deleteExpences(exDescCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/exRateWithSailing")
	public @ResponseBody ChinaAdditionalChargesDABean exRateWithSailing(@RequestParam("currencyCode") String CurrencyCode,@RequestParam("sailedDate") String sailedDate) throws CustomException {
		ChinaAdditionalChargesDABean objCommonUtilityBean = new ChinaAdditionalChargesDABean();
		try {
			objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed(CurrencyCode,sailedDate);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/supplier")
	public @ResponseBody List<ChinaAdditionalChargesDABean> getSupplierList() throws CustomException {
		List<ChinaAdditionalChargesDABean> supplierList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// objBean = objLoadingSummaryService.getVoyagePortList(voyageCode,
			// userDetails.isAgent(), userDetails.getUserPortStr());

			supplierList = disbursementAccountingService.getSupplierList(userDetails);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return supplierList;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List<ChinaAdditionalChargesDABean> getVesselList() throws CustomException {
		List<ChinaAdditionalChargesDABean> vesselList = new ArrayList<>();

		try {
			vesselList = disbursementAccountingService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getSector")
	public @ResponseBody List<ChinaAdditionalChargesDABean> getSectorList(@RequestParam("voyageNo") String voyageNo) throws CustomException {
		List<ChinaAdditionalChargesDABean> sectorList = new ArrayList<>();

		try {
			sectorList = disbursementAccountingService.getSectorList(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sectorList;
	}

	@RequestMapping("/slotAccList")
	public @ResponseBody List<ChinaAdditionalChargesDABean> getSlotAccList() throws CustomException {
		List<ChinaAdditionalChargesDABean> slotAccList = new ArrayList<>();

		try {
			slotAccList = disbursementAccountingService.getSlotAcc();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return slotAccList;
	}

	@RequestMapping("/getVoyage")
	public @ResponseBody List<ChinaAdditionalChargesDABean> getVoyageList(@RequestBody String vesselCode) throws CustomException {
		List<ChinaAdditionalChargesDABean> vesselList = new ArrayList<>();

		try {
			vesselList = disbursementAccountingService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/currency")
	public @ResponseBody List<ChinaAdditionalChargesDABean> getCurrency() throws CustomException {
		List<ChinaAdditionalChargesDABean> currencyList = new ArrayList<>();

		try {
			currencyList = disbursementAccountingService.getCurrencyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return currencyList;
	}

	@RequestMapping("/port")
	public @ResponseBody List<ChinaAdditionalChargesDABean> getPortList(@RequestParam("voyageNo") String voyage,
			@RequestParam("supplierCode") String supplierCode) throws CustomException {
		List<ChinaAdditionalChargesDABean> portList = new ArrayList<>();
		System.out.println("port=" + supplierCode);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			portList = disbursementAccountingService.getPortList(voyage, supplierCode, userDetails);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/getExchangeRate")
	public @ResponseBody ChinaAdditionalChargesDABean getExchangeRate(@RequestBody String currencyCode) throws CustomException {
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

		try {
			disbursementAccountingBean = disbursementAccountingService.getExchangeRate(currencyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	@RequestMapping("/getAcctHead")
	public @ResponseBody List<ChinaAdditionalChargesDADetailBean> getAcctHeadList(@RequestBody String acctType) throws CustomException {
		List<ChinaAdditionalChargesDADetailBean> acctHeadList = new ArrayList<>();

		try {
			acctHeadList = disbursementAccountingService.getAcctHeadList(acctType);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctHeadList;
	}

	@RequestMapping("/getExpense")
	public @ResponseBody List<SelectivityBean> getExpense() throws CustomException {
		List<SelectivityBean> expnseTypeList = new ArrayList<>();

		try {
			expnseTypeList = disbursementAccountingService.getDisbursementExpense();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return expnseTypeList;
	}
	
	@RequestMapping("/getOperationExpense")
	public @ResponseBody List<SelectivityBean> getOperationExpense() throws CustomException {
		List<SelectivityBean> OperationexpnseTypeList = new ArrayList<>();

		try {
			OperationexpnseTypeList = disbursementAccountingService.getOperationExpense();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return OperationexpnseTypeList;
	}


	@RequestMapping("/subGroupAcctList")
	public @ResponseBody List<ChinaAdditionalChargesDADetailBean> getSubGroupAcctHeadList() throws CustomException {
		List<ChinaAdditionalChargesDADetailBean> subGroupAcctList = new ArrayList<>();

		try {
			subGroupAcctList = disbursementAccountingService.getSubGroupAcctHeadList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return subGroupAcctList;
	}

	@RequestMapping("/containerQtyList")
	public @ResponseBody ChinaAdditionalChargesDAResultBean getDisbursementLoadingList(@RequestBody ChinaAdditionalChargesDABean disbursementAccountingBean)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		ChinaAdditionalChargesDABean disbursementAccountingBean1 = new ChinaAdditionalChargesDABean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String currency=disbursementAccountingBean.getCurrencyCode();
		try {
			disbursementAccountingResultBean.setAgencyTariffList(disbursementAccountingService.getAgencyTariffAmount(disbursementAccountingBean));
			disbursementAccountingBean1 = disbursementAccountingService.DisbursementAcctingListForCheck(disbursementAccountingBean);

			disbursementAccountingBean= disbursementAccountingService.getDisbursementLoadingList(disbursementAccountingBean.getVoyageNo(),
					disbursementAccountingBean.getPortCode(), disbursementAccountingBean.getSlotAccCode(),
					disbursementAccountingBean.getPortSequence());
			disbursementAccountingResultBean.setDisbursementAcctBean(disbursementAccountingBean);
			disbursementAccountingResultBean.setDisbursementAcctBean1(disbursementAccountingBean1);
			
			ChinaAdditionalChargesDABean objCommonUtilityBean = new ChinaAdditionalChargesDABean();
			objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed(currency,disbursementAccountingResultBean.getDisbursementAcctBean().getSailedDate());
			
			disbursementAccountingResultBean.setExchangeRate(objCommonUtilityBean.getExchangeRate());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}

	

	@RequestMapping("/getdisbursementExpList")
	public @ResponseBody ChinaAdditionalChargesDAResultBean getdisbursementExpList(@RequestBody String expenseCode) throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();

		try {
			disbursementAccountingResultBean = disbursementAccountingService.getExpensesList(expenseCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingResultBean;
	}

	

	
	@RequestMapping("/finalSave")
	public @ResponseBody ChinaAdditionalChargesDAResultBean finalSave(@RequestBody ChinaAdditionalChargesDABean disbursementAccountingBean)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingResultBean.setDisbursementAccountingList(disbursementAccountingService.finalSave(
					disbursementAccountingBean, userId));
			disbursementAccountingResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}
	
	
	
	
	
	@RequestMapping("/finalUpdate")
	public @ResponseBody ChinaAdditionalChargesDAResultBean finalUpdate(@RequestBody ChinaAdditionalChargesDABean disbursementAccountingBean)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingResultBean.setDisbursementAccountingList(disbursementAccountingService.finalUpdate(
					disbursementAccountingBean, userId));
			disbursementAccountingResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}
	

	

	@RequestMapping("/approve")
	public @ResponseBody ChinaAdditionalChargesDAResultBean approveDisbursementAccting(@RequestBody String disbursementAcctCode) throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			String msg = disbursementAccountingService.approveDisbursementAccting(userId, disbursementAcctCode);
			if ("Success".equalsIgnoreCase(msg)) {
				disbursementAccountingResultBean.setSuccess(true);
				disbursementAccountingResultBean.setMessage("Disbursement Account approved successfully!");
			} else {
				disbursementAccountingResultBean.setSuccess(false);
				disbursementAccountingResultBean.setMessage("Disbursement Account Can't Approve");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			disbursementAccountingResultBean.setSuccess(false);
			disbursementAccountingResultBean.setMessage("Disbursement Account Can't Approve");
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}

	/*@RequestMapping("/delete")
	public @ResponseBody DisbursementAccountingBean deleteDisbursementAccting(@RequestBody String disbursementAcctCode) throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingBean = disbursementAccountingService.deleteDisbursementAccting(disbursementAcctCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingBean;
	}*/
	
	
	
	@RequestMapping(value = "/excelExport")
	public @ResponseBody ChinaAdditionalChargesDAResultBean excelExport(@RequestBody ChinaAdditionalChargesDABean disbursementAccountingBean,HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbResultBean = new ChinaAdditionalChargesDAResultBean();

		try {
			System.out.println("Dis Message excel");
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			disbResultBean= disbursementAccountingService.excelExport(disbursementAccountingBean, imgPath, ConfigurationProps.exportFilesPath);
			disbResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbResultBean;
	}
	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("disbursementId") String disbursementId, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		try {
			 
//			String path = ConfigurationProps.exportFilesPath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
//			String filepath = ConfigurationProps.quotationFilesPath+"/"+disbursementId;
			
			String filepath = ConfigurationProps.exportFilesPath+"/"+disbursementId;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			disbursementAccountingService.insertFiles(disbursementId, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	
	
	
	/*@RequestMapping("/getOprExpenses")
	public @ResponseBody DisbursementAccountingBean getOprExpenses(@RequestParam ("expenseTypeOpr") String expenseTypeOpr ,@RequestParam ("voyageNo") String voyageNo,@RequestParam ("portCode") String portCode,@RequestParam ("supplierCode") String supplierCode)
			throws CustomException {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			disbursementAccountingBean = disbursementAccountingService.getOprExpensesAmount(expenseTypeOpr,voyageNo,portCode,supplierCode);

			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingBean;
	}*/
	
	@RequestMapping("/getOprExpenses")
	public @ResponseBody ChinaAdditionalChargesDAResultBean getOprExpenses(@RequestParam ("expenseTypeOpr") String expenseTypeOpr ,@RequestParam ("voyageNo") String voyageNo,@RequestParam ("portCode") String portCode,@RequestParam ("supplierCode") String supplierCode)throws CustomException {
			
		ChinaAdditionalChargesDAResultBean resultBean = new ChinaAdditionalChargesDAResultBean();
		try {
			resultBean=disbursementAccountingService.getOprExpenses(expenseTypeOpr,voyageNo,portCode,supplierCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/getOptExpenses")
	public @ResponseBody ChinaAdditionalChargesDAResultBean getOptExpenses()throws CustomException {
			
		ChinaAdditionalChargesDAResultBean resultBean = new ChinaAdditionalChargesDAResultBean();
		try {
			resultBean=disbursementAccountingService.getOptExpenses();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/getExpCode")
	public @ResponseBody ChinaAdditionalChargesDAResultBean getExpCode(@RequestParam ("expName") String expName)throws CustomException {
			
		ChinaAdditionalChargesDAResultBean resultBean = new ChinaAdditionalChargesDAResultBean();
		try {
			resultBean=disbursementAccountingService.getExpCode(expName);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	
	/*@RequestMapping("/getOprExpenses")
	public @ResponseBody List<DisbursementAccountingBean> getOprExpenses(@RequestParam ("expenseTypeOpr") String expenseTypeOpr ,@RequestParam ("voyageNo") String voyageNo,@RequestParam ("portCode") String portCode,@RequestParam ("supplierCode") String supplierCode) throws CustomException {
		List<DisbursementAccountingBean> disbursementAccountingBean = new ArrayList<DisbursementAccountingBean>();
		try {
			disbursementAccountingBean = disbursementAccountingService.getOprExpenses(expenseTypeOpr,voyageNo,portCode,supplierCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}*/
	
	@RequestMapping("/getVesselOperator")
	public @ResponseBody ChinaAdditionalChargesDABean getVesselOperator(@RequestParam("voyageNo") String voyageNo) throws CustomException {
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

		try {
			disbursementAccountingBean = disbursementAccountingService.getVesselOperator(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	@RequestMapping("/getvoyagecount")
	public @ResponseBody ChinaAdditionalChargesDABean getvoyagecount(@RequestParam("voyageNo") String voyageNo,@RequestParam("portCode") String portCode )throws CustomException {
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

		try {
			disbursementAccountingBean = disbursementAccountingService.getvoyagecount(voyageNo,portCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	
	@RequestMapping("/agencytariffList")
	public @ResponseBody ChinaAdditionalChargesDAResultBean agencytariffList(@RequestBody ChinaAdditionalChargesDABean disbursementAccountingBean)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		ChinaAdditionalChargesDABean disbursementAccountingBean1 = new ChinaAdditionalChargesDABean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingResultBean.setAgencyExpList(disbursementAccountingService.agencytariffList(disbursementAccountingBean));
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}

	
	@RequestMapping("/checkMsaForDisDate")
	public @ResponseBody ChinaAdditionalChargesDABean checkMsaForDisDate(@RequestParam("agent") String agent,@RequestParam("month") int month,@RequestParam("year") int year) throws CustomException {
		
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		try {
			disbursementAccountingBean = disbursementAccountingService.checkMsaForDisDate(agent,month,year);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	@RequestMapping("/checkagentinMSA")
	public @ResponseBody ChinaAdditionalChargesDABean checkagentinMSA(@RequestParam("agent") String agent) throws CustomException {
		
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		try {
			disbursementAccountingBean = disbursementAccountingService.checkagentinMSA(agent);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	
	@RequestMapping("/deleteuploadfile")
	public @ResponseBody boolean deleteJournalVoucherfile(@RequestBody String objJournalVoucherId) throws Exception {
		boolean isDeleted = false;
		isDeleted = disbursementAccountingService.deleteJournalVoucherfile(objJournalVoucherId);
		return isDeleted;
	}
	
	@RequestMapping("/mda")
	public @ResponseBody ChinaAdditionalChargesDABean getmda(@RequestParam("supplierCode") String supplierCode) throws CustomException {
		
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		try {
			disbursementAccountingBean = disbursementAccountingService.getmda(supplierCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	
	@RequestMapping("/getCharges")
	public @ResponseBody List<ChinaAdditionalChargesDADetailBean> getCharges(@RequestBody ChinaAdditionalChargesDADetailBean disbursementAccountingBean) throws CustomException {
		List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
		try {
			chargesList=disbursementAccountingService.getCharges(disbursementAccountingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}
	
	/////////////////      Additional Charge     /////////////////////////
	
	
	@RequestMapping("/additionalCharge")
	public @ResponseBody List<ChinaAdditionalChargesDADetailBean> additionalCharge(@RequestBody ChinaAdditionalChargesDADetailBean disbursementAccountingBean) throws CustomException {
		List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
		try {
			chargesList=disbursementAccountingService.additionalCharge(disbursementAccountingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}
	
	
	
	@RequestMapping("/save")
	public @ResponseBody ChinaAdditionalChargesDAResultBean saveDisbursementAccting(@RequestBody ChinaAdditionalChargesDABean disbursementAccountingBean)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingResultBean.setDisbursementAccountingList(disbursementAccountingService.saveDisbursementAccting(
					disbursementAccountingBean, userId));
			disbursementAccountingResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}
	
	
	@RequestMapping("/list")
	public @ResponseBody ChinaAdditionalChargesDAResultBean getDisbursementAccList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}
		if (offset < 5000) {

			try {
				disbursementAccountingResultBean.setDisbursementAccountingList(disbursementAccountingService.getDisbursementAccList(limit, offset));
				disbursementAccountingResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3633", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		return disbursementAccountingResultBean;
	}
	
	
	@RequestMapping("/edit")
	public @ResponseBody ChinaAdditionalChargesDABean saveDisbursementAccting(@RequestBody String disbursementAcctCode) throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingBean = disbursementAccountingService.editDisbursementAccting(disbursementAcctCode);
			//System.out.println("vessel " + disbursementAccountingBean.getCredittables().get(0).getVesselCode());
			//System.out.println("voyage " + disbursementAccountingBean.getCredittables().get(0).getVoyageCode());
			//System.out.println("Arrival date: "+disbursementAccountingBean.getArrivalDate());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingBean;
	}
	
	
	@RequestMapping("/update")
	public @ResponseBody ChinaAdditionalChargesDAResultBean updateDisbursementAccting(@RequestBody ChinaAdditionalChargesDABean disbursementAccountingBean)
			throws CustomException {
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingResultBean.setDisbursementAccountingList(disbursementAccountingService.updateDisbursementAccting(
					disbursementAccountingBean, userId));
			disbursementAccountingResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}
	
	
	@RequestMapping("/delete")
	public boolean deleteDisbursementAccting(@RequestBody String disbursementAcctCode) {
		boolean result = false;
		try {
			result = disbursementAccountingService.deleteDisbursementAccting(disbursementAcctCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	@RequestMapping("/loadList")
	public @ResponseBody List<ChinaAdditionalChargesDADetailBean> loadList(@RequestBody ChinaAdditionalChargesDADetailBean disbursementAccountingBean) throws CustomException {
		List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
		try {
			chargesList=disbursementAccountingService.loadList(disbursementAccountingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}
	
	
	@RequestMapping("/dischargeList")
	public @ResponseBody List<ChinaAdditionalChargesDADetailBean> dischargeList(@RequestBody ChinaAdditionalChargesDADetailBean disbursementAccountingBean) throws CustomException {
		List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
		try {
			chargesList=disbursementAccountingService.dischargeList(disbursementAccountingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}

	@RequestMapping("/portList")
	public @ResponseBody ChinaAdditionalChargesDAResultBean getPort(@RequestBody String voyage) throws CustomException {
		ChinaAdditionalChargesDAResultBean ChinaAdditionalChargesDAResultBean = new ChinaAdditionalChargesDAResultBean();
		try {
			ChinaAdditionalChargesDAResultBean.setlAgencyTariffDetailBean(disbursementAccountingService.getPort(voyage));
			ChinaAdditionalChargesDAResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return ChinaAdditionalChargesDAResultBean;
	}
}
