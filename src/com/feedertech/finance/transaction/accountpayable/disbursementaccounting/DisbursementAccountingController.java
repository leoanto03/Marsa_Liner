package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsResultBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/disbursementaccounting")
public class DisbursementAccountingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DisbursementAccountingController.class);

	@Autowired
	private DisbursementAccountingService disbursementAccountingService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	// Populate Grid
	@RequestMapping("/list")
	public @ResponseBody DisbursementAccountingResultBean getDisbursementAccList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}
		if (offset < 5000) {

			try {
				disbursementAccountingResultBean.setDisbursementAccountingList(disbursementAccountingService.getDisbursementAccList(limit, offset));
				disbursementAccountingResultBean.setSuccess(true);
				disbursementAccountingResultBean.setUserAgent(isAgent);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return disbursementAccountingResultBean;
	}

	
	@RequestMapping("/expensesType")
	public @ResponseBody ExpensesResultBean getExpensesType() throws CustomException {
		ExpensesResultBean expensesList = null;
		try {
			expensesList = disbursementAccountingService.getExpensesType();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return expensesList;

	}

	@RequestMapping("/expensesAdd")
	public @ResponseBody boolean addExpences(@RequestBody ExpensesBean objExpensesBean) throws CustomException {
		boolean isSuccess = false;
		ExpensesResultBean objExpensesResultBean = new ExpensesResultBean();
		try {

			isSuccess = disbursementAccountingService.addExpences(objExpensesBean);
			objExpensesResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/expensesEdit")
	public @ResponseBody boolean editExpences(@RequestBody ExpensesBean objExpensesBean) throws CustomException {
		boolean isSuccess = false;
		try {
			System.out.println("edit expense");
			isSuccess = disbursementAccountingService.editExpences(objExpensesBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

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
	public @ResponseBody DisbursementAccountingBean exRateWithSailing(@RequestParam("currencyCode") String CurrencyCode,@RequestParam("sailedDate") String sailedDate) throws CustomException {
		DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
		try {
			objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed(CurrencyCode,sailedDate);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}

	@RequestMapping("/supplier")
	public @ResponseBody List<DisbursementAccountingBean> getSupplierList() throws CustomException {
		List<DisbursementAccountingBean> supplierList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// objBean = objLoadingSummaryService.getVoyagePortList(voyageCode,
			// userDetails.isAgent(), userDetails.getUserPortStr());

			supplierList = disbursementAccountingService.getSupplierList(userDetails);
			supplierList.get(0).setUserId(userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return supplierList;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List<DisbursementAccountingBean> getVesselList() throws CustomException {
		List<DisbursementAccountingBean> vesselList = new ArrayList<>();

		try {
			vesselList = disbursementAccountingService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getSector")
	public @ResponseBody List<DisbursementAccountingBean> getSectorList(@RequestParam("voyageNo") String voyageNo) throws CustomException {
		List<DisbursementAccountingBean> sectorList = new ArrayList<>();

		try {
			sectorList = disbursementAccountingService.getSectorList(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sectorList;
	}

	@RequestMapping("/slotAccList")
	public @ResponseBody List<DisbursementAccountingBean> getSlotAccList() throws CustomException {
		List<DisbursementAccountingBean> slotAccList = new ArrayList<>();

		try {
			slotAccList = disbursementAccountingService.getSlotAcc();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return slotAccList;
	}

	@RequestMapping("/getVoyage")
	public @ResponseBody List<DisbursementAccountingBean> getVoyageList(@RequestParam("vessel") String vessel, @RequestParam("company") String company) throws CustomException {
		List<DisbursementAccountingBean> vesselList = new ArrayList<>();

		try {
			vesselList = disbursementAccountingService.getVoyageList(vessel,company);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/currency")
	public @ResponseBody List<DisbursementAccountingBean> getCurrency() throws CustomException {
		List<DisbursementAccountingBean> currencyList = new ArrayList<>();

		try {
			currencyList = disbursementAccountingService.getCurrencyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return currencyList;
	}

	@RequestMapping("/port")
	public @ResponseBody List<DisbursementAccountingBean> getPortList(@RequestParam("voyageNo") String voyage,
			@RequestParam("supplierCode") String supplierCode) throws CustomException {
		List<DisbursementAccountingBean> portList = new ArrayList<>();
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
	public @ResponseBody DisbursementAccountingBean getExchangeRate(@RequestBody String currencyCode) throws CustomException {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

		try {
			disbursementAccountingBean = disbursementAccountingService.getExchangeRate(currencyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	@RequestMapping("/getAcctHead")
	public @ResponseBody List<DisbursementAccountingDetailBean> getAcctHeadList(@RequestBody String acctType) throws CustomException {
		List<DisbursementAccountingDetailBean> acctHeadList = new ArrayList<>();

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
	public @ResponseBody List<DisbursementAccountingDetailBean> getSubGroupAcctHeadList() throws CustomException {
		List<DisbursementAccountingDetailBean> subGroupAcctList = new ArrayList<>();

		try {
			subGroupAcctList = disbursementAccountingService.getSubGroupAcctHeadList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return subGroupAcctList;
	}

	@RequestMapping("/containerQtyList")
	public @ResponseBody DisbursementAccountingResultBean getDisbursementLoadingList(@RequestBody DisbursementAccountingBean disbursementAccountingBean)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		DisbursementAccountingBean disbursementAccountingBean1 = new DisbursementAccountingBean();
		List<DisbursementAccountingDetailBean> creditTableList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String currency=disbursementAccountingBean.getCurrencyCode();
		try {
			String agencyTariffCurrency = disbursementAccountingService.getAgencyTariffCurrency(disbursementAccountingBean);
			disbursementAccountingResultBean.setAgencyTariffCurrency(agencyTariffCurrency);
			disbursementAccountingResultBean.setAgencyTariffList(disbursementAccountingService.getAgencyTariffAmount(disbursementAccountingBean));
			disbursementAccountingBean1 = disbursementAccountingService.DisbursementAcctingListForCheck(disbursementAccountingBean);
			disbursementAccountingResultBean.setCreditTableList(disbursementAccountingService.checkCredittable(disbursementAccountingBean));
			disbursementAccountingResultBean.setOprTableList(disbursementAccountingService.checkOprtable(disbursementAccountingBean));


			disbursementAccountingBean= disbursementAccountingService.getDisbursementLoadingList(disbursementAccountingBean.getVoyageNo(),
					disbursementAccountingBean.getPortCode(), disbursementAccountingBean.getSlotAccCode(),
					disbursementAccountingBean.getPortSequence());
			disbursementAccountingResultBean.setDisbursementAcctBean(disbursementAccountingBean);
			disbursementAccountingResultBean.setDisbursementAcctBean1(disbursementAccountingBean1);
			
			DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
			objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed(currency,disbursementAccountingResultBean.getDisbursementAcctBean().getSailedDate());
			
			disbursementAccountingResultBean.setExchangeRate(objCommonUtilityBean.getExchangeRate());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			e.getMessage();
			throw new CustomException();
			
		}
		return disbursementAccountingResultBean;
	}
	
	
	@RequestMapping("/exportContainerDetails")
	public @ResponseBody DisbursementAccountingResultBean exportContainerDetails(@RequestBody DisbursementAccountingBean disbursementAccountingBean,HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
	//	DisbursementAccountingBean disbursementAccountingBean1 = new DisbursementAccountingBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String imgPath = "";
	//	String currency=disbursementAccountingBean.getCurrencyCode();
		try {
			/*disbursementAccountingResultBean.setAgencyTariffList(disbursementAccountingService.getAgencyTariffAmount(disbursementAccountingBean));
			disbursementAccountingBean1 = disbursementAccountingService.DisbursementAcctingListForCheck(disbursementAccountingBean);*/

			//disbursementAccountingBean= disbursementAccountingService.getDisbursementExportLoadingList(disbursementAccountingBean,ConfigurationProps.exportFilesPath);
			disbursementAccountingResultBean =disbursementAccountingService.getDisbursementExportLoadingList(disbursementAccountingBean, imgPath,ConfigurationProps.exportFilesPath);
		//	disbursementAccountingResultBean.setDisbursementAcctBean1(disbursementAccountingBean1);
			
		/*	DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
			objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed(currency,disbursementAccountingResultBean.getDisbursementAcctBean().getSailedDate());
			
			disbursementAccountingResultBean.setExchangeRate(objCommonUtilityBean.getExchangeRate());*/
			
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}

	@RequestMapping("/expensesTypeList")
	public @ResponseBody ExpensesResultBean getExpensesTypeList() throws CustomException {
		ExpensesResultBean expensesResultBean = new ExpensesResultBean();
		try {
			expensesResultBean.setlExpensesList(disbursementAccountingService.getExpensesTypeList());
			expensesResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return expensesResultBean;
	}

	@RequestMapping("/getdisbursementExpList")
	public @ResponseBody DisbursementAccountingResultBean getdisbursementExpList(@RequestBody String expenseCode) throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();

		try {
			disbursementAccountingResultBean = disbursementAccountingService.getExpensesList(expenseCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody DisbursementAccountingResultBean saveDisbursementAccting(@RequestBody DisbursementAccountingBean disbursementAccountingBean)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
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

	
	@RequestMapping("/finalSave")
	public @ResponseBody DisbursementAccountingResultBean finalSave(@RequestBody DisbursementAccountingBean disbursementAccountingBean)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			disbursementAccountingResultBean.setDisbursementAccountingList(disbursementAccountingService.finalSave(disbursementAccountingBean, userId));
			disbursementAccountingResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingResultBean;
	}
	
	
	@RequestMapping("/update")
	public @ResponseBody DisbursementAccountingResultBean updateDisbursementAccting(@RequestBody DisbursementAccountingBean disbursementAccountingBean)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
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
	
	
	@RequestMapping("/finalUpdate")
	public @ResponseBody DisbursementAccountingResultBean finalUpdate(@RequestBody DisbursementAccountingBean disbursementAccountingBean)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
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
	

	@RequestMapping("/edit")
	public @ResponseBody DisbursementAccountingBean saveDisbursementAccting(@RequestBody String disbursementAcctCode) throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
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

	@RequestMapping("/approve")
	public @ResponseBody DisbursementAccountingResultBean approveDisbursementAccting(@RequestBody String disbursementAcctCode) throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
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
	
	@RequestMapping(value = "/excelExport")
	public @ResponseBody DisbursementAccountingResultBean excelExport(@RequestBody DisbursementAccountingBean disbursementAccountingBean,HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		DisbursementAccountingResultBean disbResultBean = new DisbursementAccountingResultBean();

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
	public @ResponseBody DisbursementAccountingResultBean getOprExpenses(@RequestParam ("expenseTypeOpr") String expenseTypeOpr ,@RequestParam ("voyageNo") String voyageNo,@RequestParam ("portCode") String portCode,@RequestParam ("supplierCode") String supplierCode,@RequestParam ("companyCode") String companyCode,@RequestParam ("slotAccCode") String slotAccCode)throws CustomException {
			
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();
	
		try {
			
			System.out.println("Port Code : "+portCode);
			String sPortCode = null;
			int iPortSeq = 0;
			if (portCode != null && !portCode.trim().isEmpty() && !"".equalsIgnoreCase(portCode) && !"undefined".equalsIgnoreCase(portCode)) {
				String portArr[] = portCode.trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			
			disbursementAccountingBean= disbursementAccountingService.getArrivalSailingDate(voyageNo,sPortCode,iPortSeq);
			resultBean=disbursementAccountingService.getOprExpenses(expenseTypeOpr,voyageNo,portCode,supplierCode,companyCode, slotAccCode);
			resultBean.setDisbursementAcctBean(disbursementAccountingBean);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			e.getMessage();
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/getOptExpenses")
	public @ResponseBody DisbursementAccountingResultBean getOptExpenses()throws CustomException {
			
		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();
		try {
			resultBean=disbursementAccountingService.getOptExpenses();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/getExpCode")
	public @ResponseBody DisbursementAccountingResultBean getExpCode(@RequestParam ("expName") String expName)throws CustomException {
			
		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();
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
	public @ResponseBody DisbursementAccountingBean getVesselOperator(@RequestParam("voyageNo") String voyageNo) throws CustomException {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

		try {
			disbursementAccountingBean = disbursementAccountingService.getVesselOperator(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	@RequestMapping("/getvoyagecount")
	public @ResponseBody DisbursementAccountingBean getvoyagecount(@RequestParam("voyageNo") String voyageNo,@RequestParam("portCode") String portCode )throws CustomException {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

		try {
			disbursementAccountingBean = disbursementAccountingService.getvoyagecount(voyageNo,portCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	
	@RequestMapping("/agencytariffList")
	public @ResponseBody DisbursementAccountingResultBean agencytariffList(@RequestBody DisbursementAccountingBean disbursementAccountingBean)
			throws CustomException {
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		DisbursementAccountingBean disbursementAccountingBean1 = new DisbursementAccountingBean();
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
	public @ResponseBody DisbursementAccountingBean checkMsaForDisDate(@RequestParam("agent") String agent,@RequestParam("month") int month,@RequestParam("year") int year,@RequestParam("companyCode") String companyCode) throws CustomException {
		
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		try {
			disbursementAccountingBean = disbursementAccountingService.checkMsaForDisDate(agent,month,year,companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	@RequestMapping("/checkagentinMSA")
	public @ResponseBody DisbursementAccountingBean checkagentinMSA(@RequestParam("agent") String agent,@RequestParam("companyCode") String companyCode) throws CustomException {
		
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		try {
			disbursementAccountingBean = disbursementAccountingService.checkagentinMSA(agent,companyCode);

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
	
	@RequestMapping("/isAgent")
	public @ResponseBody boolean getAgent(){
		
		boolean Agent=false;
try {
		
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if(userDetails.isAgent()){
			
			Agent=true;
		}
		
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
			return Agent;
		}
		
		
	
	@RequestMapping("/mda")
	public @ResponseBody DisbursementAccountingBean getmda(@RequestParam("supplierCode") String supplierCode,@RequestParam("companyCode") String companyCode) throws CustomException {
		
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		try {
			disbursementAccountingBean = disbursementAccountingService.getmda(supplierCode, companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	
	@RequestMapping("/getCharges")
	public @ResponseBody List<DisbursementAccountingDetailBean> getCharges(@RequestBody DisbursementAccountingDetailBean disbursementAccountingBean) throws CustomException {
		List<DisbursementAccountingDetailBean> chargesList = new ArrayList<>();
		try {
			chargesList=disbursementAccountingService.getCharges(disbursementAccountingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}
	
	
	@RequestMapping("/additionalCharge")
	public @ResponseBody DisbursementAccountingBean additionalCharge(@RequestBody DisbursementAccountingDetailBean disbursementAccountingBean) throws CustomException {
		
		DisbursementAccountingBean disbursementAccountingBean1 = new DisbursementAccountingBean();
		List<DisbursementAccountingDetailBean> chargesList = new ArrayList<>();
		try {
			disbursementAccountingBean1=disbursementAccountingService.additionalCharge(disbursementAccountingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return disbursementAccountingBean1;
	}

	
	/*@RequestMapping(value = "/refresh")
	public @ResponseBody DisbursementAccountingBean refresh(
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		try {
			List<DisbursementAccountingDetailBean> objlist=new ArrayList<>();
			//disbursementAccountingService.refreshaccounting(ConfigurationProps.exportFilesPath, voyage, vessel,port, objlist);			
			disbursementAccountingService.refreshdata(objlist);
			disbursementAccountingBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return disbursementAccountingBean;
	}*/
	
	
	
	
	
	@RequestMapping("/refresh")
	public @ResponseBody DisbursementAccountingResultBean refresh()throws CustomException {
			
		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();
		try {
			resultBean=disbursementAccountingService.refresh();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}


	@RequestMapping("/getdebitNoteNo")
	public @ResponseBody DisbursementAccountingBean getDebitNoteNo(@RequestParam("voyageNo") String voyage,
			@RequestParam("vessel") String vessel,
			@RequestParam("port") String port,
			@RequestParam("expense") String expense,
			@RequestParam("DAnum") String DAnum) throws CustomException {
		DisbursementAccountingBean DisbursementAccountingBean = new DisbursementAccountingBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			DisbursementAccountingBean = disbursementAccountingService.getDebitNoteNo(voyage, vessel, port,expense,DAnum);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return DisbursementAccountingBean;
	}
	
	
	@RequestMapping("/checkFileUpload")
	public @ResponseBody DisbursementAccountingBean checkFileUpload(@RequestParam("daCode") String daCode) throws CustomException {
		
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		try {
			disbursementAccountingBean = disbursementAccountingService.checkFileUpload(daCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return disbursementAccountingBean;
	}
	
	
	@RequestMapping("/getVoyageCmpy")
	public @ResponseBody List<DisbursementAccountingBean> getVoyageCmpy(@RequestParam("company") String company) throws CustomException {
		List<DisbursementAccountingBean> vesselList = new ArrayList<>();

		try {
			vesselList = disbursementAccountingService.getVoyageCmpy(company);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	
	@RequestMapping("/getVesselDa")
	public @ResponseBody List<DisbursementAccountingBean> getVesselDa(@RequestParam("port") String port,@RequestParam("month") String month,@RequestParam("year") String year,@RequestParam("agent") String agent,@RequestParam("companyCode") String companyCode) throws CustomException {
		List<DisbursementAccountingBean> vesselList = new ArrayList<>();

		try {
			vesselList = disbursementAccountingService.getVesselDa(port,month,year,agent,companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	//Controller Change
	
	@RequestMapping("/updatetraiff")
	public @ResponseBody PortTariffDetailsResultBean updatePortTariff(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {

			bPortTariffDetailsResultBean.setSuccess(PortTariffDetailsService.updatePortTariff(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	//Controller Change
	@RequestMapping("/refreshtraiff")
	public @ResponseBody AgencyTariffDetailResultBean refresh(@RequestParam("voyage") String voyage) throws  Exception {
		AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
		try {
			 agencyTariffDetailsService.refreshData(voyage);
			bAgencyTariffDetailResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bAgencyTariffDetailResultBean;
	}
	
	@RequestMapping("/daRestriction")
	public @ResponseBody DisbursementAccountingResultBean getdaRestriction(@RequestParam("supplierCode") String supplierCode) throws CustomException {
		DisbursementAccountingResultBean daRestrictionBEean = new DisbursementAccountingResultBean();
		try {
			daRestrictionBEean = disbursementAccountingService.getdaRestriction(supplierCode);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return daRestrictionBEean;
	}

}
