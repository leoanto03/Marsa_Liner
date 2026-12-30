package com.feedertech.finance.controlscreen.disbursementInvoice;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PrintPurchaseInvoiceBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.reports.finance.generalLedger.GeneralLedgerBean;
import com.feedertech.reports.finance.generalLedger.GeneralLedgerDao;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsResultBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/disbursementinvoice")
public class DisbursementInvoiceController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DocumentInfoDAOImpl.class);

	@Autowired
	DisbursementInvoiceService objDisbursementInvoiceService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	GeneralLedgerDao objGeneralLedgerDao;
	
	@Autowired
	private CommonUtilityService commonUtilityService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@RequestMapping("/list")
	public @ResponseBody DisbursementInvoiceResultBean getDisbursemenrInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(objDisbursementInvoiceService.getDisbursemenrInvoiceList(formCode, userId));
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/searchlist")
	public @ResponseBody DisbursementInvoiceResultBean getDisbursemenrSerachInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("allocno") String allocno) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(objDisbursementInvoiceService.getDisbursemenrSerachInvoiceList(formCode, userId,allocno));
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping(value = "/getdisbursementinvoice" , method = RequestMethod.GET)
	public @ResponseBody DisbursementInvoiceResultBean  getdisbursementinvoice(@RequestParam("allocno") String pocode)  throws CustomException {
		
		DisbursementInvoiceResultBean  bean = new DisbursementInvoiceResultBean() ;
		try {
			bean.setlBean( objDisbursementInvoiceService.getdisbursementinvoice(pocode));
			
		} catch (Exception e) {
			throw new CustomException();
		}
		return bean;

	}
	
	
	
	@RequestMapping("/getSavedAllocationList")
	public @ResponseBody DisbursementInvoiceResultBean getSavedAllocationList(@RequestParam("formCode") String formCode) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(objDisbursementInvoiceService.getDisbursemenrInvoiceList(formCode, userId));
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/allocateInvoice")
	public @ResponseBody DisbursementInvoiceResultBean allocateInvoice(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.allocateInvoice(objDisbursementInvoiceBean);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/getDisPortCostSplit")
	public @ResponseBody DisbursementInvoiceResultBean getDisPortCostSplit(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();

		try {
			
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getDisPortCostSplit(objDisbursementInvoiceBean);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/getDisAgencyCostSplit")
	public @ResponseBody DisbursementInvoiceResultBean getDisAgencyCostSplit(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();

		try {
			
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getDisAgencyCostSplit(objDisbursementInvoiceBean);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	//added by gokul
		@RequestMapping("/getAgencyMonFeeSplit")
		public @ResponseBody DisbursementInvoiceResultBean getAgencyMonFeeSplit(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
			List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
			DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();

			try {
				
				objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getAgencyMonFeeSplit(objDisbursementInvoiceBean);
				
			} catch (Exception e) {
				e.printStackTrace();
				throw new CustomException();
			}
			return objDisbursementInvoiceResultBean;
		}
	
	@RequestMapping("/getDisOtherCostSplit")
	public @ResponseBody DisbursementInvoiceResultBean getDisOtherCostSplit(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();

		try {
			
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getDisOtherCostSplit(objDisbursementInvoiceBean);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/getDisTHCCostSplit")
	public @ResponseBody DisbursementInvoiceResultBean getDisTHCCostSplit(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();

		try {
			
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getDisTHCCostSplit(objDisbursementInvoiceBean);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/getDisTSTHCCostSplit")
	public @ResponseBody DisbursementInvoiceResultBean getDisTSTHCCostSplit(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();

		try {
			
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getDisTSTHCCostSplit(objDisbursementInvoiceBean);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	
	@RequestMapping("/saveProvisionAlloc")
	public @ResponseBody DisbursementInvoiceResultBean saveProvisionAlloc(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			boolean isSuccess=objDisbursementInvoiceService.saveProvisionAlloc(objDisbursementInvoiceBean);
			objDisbursementInvoiceResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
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
	
	@RequestMapping("/getViewPIAData")
	public @ResponseBody DisbursementInvoiceBean getViewPIAData(@RequestParam("disbursementNo") String disbursementNo) throws CustomException {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {
			objDisbursementInvoiceBean=objDisbursementInvoiceService.getViewPIAData(disbursementNo);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceBean;
	}
	
	@RequestMapping("/approve")
	public @ResponseBody DisbursementInvoiceResultBean approve(@RequestParam("purInvNo") String disbursementNo, @RequestParam("invoiceDate") String invoiceDate) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.approve(disbursementNo,invoiceDate);
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objDisbursementInvoiceResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/approveNew")
	public @ResponseBody DisbursementInvoiceResultBean approve(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.approveNew(objDisbursementInvoiceBean);
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objDisbursementInvoiceResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/reject")
	public @ResponseBody DisbursementInvoiceResultBean reject(@RequestParam("purInvNo") String disbursementNo) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {
			objDisbursementInvoiceBean=objDisbursementInvoiceService.reject(disbursementNo);
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/getEstAmount")
	public @ResponseBody DisbursementInvoiceDtlBean getEstAmount(@RequestBody DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean) throws CustomException {
		DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBeanResult = new DisbursementInvoiceDtlBean();
		try {
			objDisbursementInvoiceDtlBeanResult=objDisbursementInvoiceService.getEstAmount(objDisbursementInvoiceDtlBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceDtlBeanResult;
	}
	
	@RequestMapping("/getProvisionalList")
	public @ResponseBody DisbursementInvoiceResultBean getProvisionalList(@RequestBody ProvisionalAllocationBean objProvisionalAllocationBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getProvisionalList(objProvisionalAllocationBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/getDisbEstAmount")
	public @ResponseBody List<ProvisionalAllocationDtlBean> getDisbEstAmount(@RequestBody ProvisionalAllocationBean objProvisionalAllocationBean) throws CustomException {
		List<ProvisionalAllocationDtlBean>  provAllocList = new ArrayList<>();
		try {
			provAllocList=objDisbursementInvoiceService.getDisbEstAmount(objProvisionalAllocationBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return provAllocList;
	}
	
	@RequestMapping("/getDisbEstAmountOthers")
	public @ResponseBody double getDisbEstAmountOthers(@RequestBody ProvisionalAllocationBean objProvisionalAllocationBean) throws CustomException {
		double estAmt=0;
		try {
			estAmt=objDisbursementInvoiceService.getDisbEstAmountOthers(objProvisionalAllocationBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estAmt;
	}
	
	@RequestMapping("/allocateProvInvoices")
	public @ResponseBody DisbursementInvoiceResultBean allocateProvInvoices(@RequestBody ProvisionalAllocationBean objProvisionalAllocationBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			boolean isSuccess=false;
			isSuccess=objDisbursementInvoiceService.allocateProvisionalInvoice(objProvisionalAllocationBean);
			objDisbursementInvoiceResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/saveDisAllocation")
	public @ResponseBody DisbursementInvoiceResultBean saveDisAllocation(@RequestBody ProvisionalAllocationBean objProvisionalAllocationBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {

			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.saveDisAllocation(objProvisionalAllocationBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	//added by gokul
	@RequestMapping("/approveMonitoringFee")
	public @ResponseBody DisbursementInvoiceResultBean approveMonitoringFee(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {

			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.approveMonitoringFee(objDisbursementInvoiceBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/getSavedAllocationListold")
	public @ResponseBody DisbursementInvoiceResultBean getSavedAllocationListold() throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean.setlProvisionalAllocationList(objDisbursementInvoiceService.getSavedAllocationList());
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	@RequestMapping("/getMonthlyDisbList")
	public @ResponseBody DisbursementInvoiceResultBean getDisbursemenrInvoiceList(@RequestParam("agent") String agentCode) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(objDisbursementInvoiceService.getMonthlyDisbursementList(agentCode));
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	@RequestMapping("/getAgentDisbList")
	public @ResponseBody DisbursementInvoiceResultBean getAgentDisbList() throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(objDisbursementInvoiceService.getAgentDisbList());
			//System.out.println(objDisbursementInvoiceResultBean.getlDisbursementInvoiceList().get(1).getStatus()+": "+objDisbursementInvoiceResultBean.getlDisbursementInvoiceList().get(1).getSupplierName());
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/getMonthlyDisbVoyageList")
	public @ResponseBody DisbursementInvoiceResultBean getMonthlyDisbursementVoyageList(@RequestParam("agent") String agentCode, @RequestParam("month") String month) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			System.out.println(agentCode+"="+month);
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getMonthlyDisbursementVoyageList(agentCode,month);
			objDisbursementInvoiceResultBean.setSuccess(true);
			System.out.println(objDisbursementInvoiceResultBean.getlDisbursementAccountingBeanList().size());
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/print")
	public ModelAndView printInvoice(@RequestParam("invoiceNo") String sInvoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printVAInvoice");

		PrintPurchaseInvoiceBean objBean = new PrintPurchaseInvoiceBean();
		objBean = objDisbursementInvoiceService.getPurchaseInvoiceForView(sInvoiceNo);

		obj.addObject("purchaseInvoiceList", objBean);

		return obj;
	}
	
	@RequestMapping("/getEstAmtList")
	public @ResponseBody DisbursementInvoiceResultBean getEstAmtList(@RequestParam("acctHdCode") String acctHdCode, @RequestParam("voyage") String voyage){
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			System.out.println(acctHdCode+"="+voyage);
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.getEstAmtList(acctHdCode,voyage);
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/updateProvisionAllocDraft")
	public @ResponseBody DisbursementInvoiceResultBean updateProvisionAllocDraft(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			boolean isSuccess=objDisbursementInvoiceService.updateProvisionAllocDraft(objDisbursementInvoiceBean);
			objDisbursementInvoiceResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/approveProvisionAlloc")
	public @ResponseBody DisbursementInvoiceResultBean approveProvisionAlloc(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			boolean isSuccess=objDisbursementInvoiceService.approveProvisionAlloc(objDisbursementInvoiceBean);
			objDisbursementInvoiceResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/updateProvisionAlloc")
	public @ResponseBody DisbursementInvoiceResultBean updateProvisionAlloc(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			boolean isSuccess=objDisbursementInvoiceService.updateProvisionAlloc(objDisbursementInvoiceBean);
			objDisbursementInvoiceResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/checkDraft")
	public @ResponseBody DisbursementInvoiceResultBean checkDraft(@RequestParam("acctHead") String acctHead,@RequestParam("voyage") String voyage,@RequestParam("port") String port,@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.checkDraft(acctHead,voyage,port,invoiceNo);
			//objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objDisbursementInvoiceResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/checkPartyInv")
	public @ResponseBody PurchaseInvoiceResultBean checkPartyInv(@RequestBody String partyInvNo) throws CustomException {
		PurchaseInvoiceResultBean objPurchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		String sInvoiceNo = "";
		try {
			sInvoiceNo = objDisbursementInvoiceService.checkPartyInv(partyInvNo);
			if(sInvoiceNo!=""){
				objPurchaseInvoiceResultBean.setPurchaseInvoiceNo(sInvoiceNo);
				objPurchaseInvoiceResultBean.setSuccess(true);
			}else{
				objPurchaseInvoiceResultBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			objPurchaseInvoiceResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objPurchaseInvoiceResultBean;
	}
	
	@RequestMapping("/rejectDisAllocation")
	public @ResponseBody DisbursementInvoiceResultBean rejectDisAllocation(@RequestBody ProvisionalAllocationBean objProvisionalAllocationBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {

			objDisbursementInvoiceResultBean=objDisbursementInvoiceService.rejectDisAllocation(objProvisionalAllocationBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/getCharges")
	public @ResponseBody List<ProvisionalAllocationBean> getCharges(@RequestBody DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) throws CustomException {
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		try {
			chargesList=objDisbursementInvoiceService.getCharges(disbursementInvoiceDtlBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}
	
	
	@RequestMapping("/getAllocateCharges")
	public @ResponseBody List<ProvisionalAllocationBean> getAllocateCharges(@RequestBody DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) throws CustomException {
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		try {
			chargesList=objDisbursementInvoiceService.getAllocateCharges(disbursementInvoiceDtlBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}
	
	@RequestMapping("/getAmount")
	public @ResponseBody DisbursementInvoiceResultBean getAmount(@RequestBody DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) throws CustomException {
		DisbursementInvoiceResultBean chargesList = new DisbursementInvoiceResultBean();
		try {
			chargesList=objDisbursementInvoiceService.getAmount(disbursementInvoiceDtlBean);
		} catch (Exception e) {
e.printStackTrace();		}
		return chargesList;
	}
	
	

	@RequestMapping("/delete")
	public @ResponseBody DisbursementInvoiceDtlBean deleteRob(@RequestBody String dNo) throws Exception {
		//boolean isDeleted = false;
		DisbursementInvoiceDtlBean newbean = new DisbursementInvoiceDtlBean();
		//String message;
		newbean=objDisbursementInvoiceService.deletePIA(dNo);
		return newbean;
	}
	@RequestMapping("/unAllotedlist")
	public @ResponseBody DisbursementInvoiceResultBean getvoyageUnallocatedList() throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DisbursementInvoiceBean invoiceBean = new DisbursementInvoiceBean();
		try {
			String userId = userDetails.getUserId();
			objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(objDisbursementInvoiceService.getvoyageUnallocatedList(invoiceBean));
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/unAllotedlist1")
	public @ResponseBody DisbursementInvoiceBean getvoyageUnallocatedList(@RequestBody DisbursementInvoiceBean invoiceBean,HttpServletRequest request, HttpServletResponse response) {
		DisbursementInvoiceBean objDisbursementInvoice = new DisbursementInvoiceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objDisbursementInvoice= objDisbursementInvoiceService.getvoyageUnallocatedList1(invoiceBean);
			objDisbursementInvoice.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoice;
	}
	
	@RequestMapping(value = "/ExcelExport")
		public @ResponseBody boolean exportExcelNew(@RequestBody DisbursementInvoiceBean invoiceBean,HttpServletRequest request, HttpServletResponse response) {
			
		DisbursementInvoiceBean invoiceResultBean = new DisbursementInvoiceBean();

		boolean isSuccess = false;
		try {
			List<DisbursementInvoiceBean> DisbursementInvoiceBean = new ArrayList<>();
			isSuccess=	excellexport(ConfigurationProps.exportFilesPath, invoiceBean);
			//isSuccess = excellexportNew(objGeneralInvoiceService.getInvoiceReport(invoiceBean), ConfigurationProps.exportFilesPath);
//			invoiceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

public boolean excellexport(String sFilePath, 	DisbursementInvoiceBean invoiceBean) {
	try {
		List<DisbursementInvoiceBean> DisbursementInvoiceBean1 =  new ArrayList<>();
		List<DisbursementInvoiceBean> DisbursementInvoiceBean2 =  new ArrayList<>();
		DisbursementInvoiceBean DisbursementInvoiceBean = objDisbursementInvoiceService.getvoyageUnallocatedList1(invoiceBean);
		DisbursementInvoiceBean1 = DisbursementInvoiceBean.getDisbursementInvoiceList();
		DisbursementInvoiceBean2 = DisbursementInvoiceBean.getDisbursementInvoiceListTerm();
		Double openingbalancebc = DisbursementInvoiceBean.getOpeningbalancebc();
//				objGeneralInvoiceService.getInvoiceReport(invoiceBean);
		
		GeneralLedgerBean invoiceBean2 = new GeneralLedgerBean();
		
		invoiceBean2.setCompanyCode(invoiceBean.getCompanyCode());
		invoiceBean2.setFromDate(invoiceBean.getFromDate());
		invoiceBean2.setToDate(invoiceBean.getToDate());
		invoiceBean2.setGroupCode("");
		invoiceBean2.setSubGroupCode("");
		invoiceBean2.setMainAccountCode("");
		invoiceBean2.setSubAccountCode("");
		invoiceBean2.setVoyageCode("");
		invoiceBean2.setVesselCode("");
		invoiceBean2.setSectorCode("");
		

		//List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getConsolidatedGeneralLedgerList(invoiceBean2);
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
		
		CellStyle cellDateStyle = workbook.createCellStyle();
		CreationHelper createHelper = workbook.getCreationHelper();
		cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
		cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

		
		// Create a blank sheet
		SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("UN ALLOCATED ENTRIES");
		//SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("UN ALLOCATED ENTRIES ITEM WISE");
		excelSheet.setRandomAccessWindowSize(100);
		//excelSheet1.setRandomAccessWindowSize(100);// keep 100 rows in memory,
		
		// Create a blank sheet GL
//		SXSSFSheet excelSheet2 = (SXSSFSheet) workbook.createSheet("General Ledger");
//		excelSheet2.setRandomAccessWindowSize(100);// keep 100 rows in memory,
//
//		SXSSFSheet excelSheet3 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
//		excelSheet3.protectSheet("password");
//		workbook.setSheetHidden(workbook.getSheetIndex(excelSheet3), XSSFWorkbook.SHEET_STATE_HIDDEN);

		// HSSFSheet excelSheet = workbook.createSheet("General Ledger");

		// set main header
		setExcelMainHeadergi(excelSheet, my_style);
		//setExcelMainHeadergi1(excelSheet1, my_style);
		// set main header GL
		//setExcelMainHeaderByAccountHead(excelSheet2, my_style, invoiceBean2);

		// set header
		setExcelHeaderBygi(excelSheet, my_style1);
		//setExcelHeaderBygi1(excelSheet1, my_style1);

		// set header GL
		//setExcelHeaderByAccountHead(excelSheet2, excelSheet3, my_style1, invoiceBean2);

		/*for (int i = 0; i < 21; i++) {
			excelSheet.autoSizeColumn(i);
		}*/

		// set Data
		setExcelRowsBygi(workbook, excelSheet, DisbursementInvoiceBean1, my_style1, my_style2, my_style3, my_style4,my_style6,openingbalancebc);
		
		//setExcelRowsBygi1(workbook, excelSheet1,DisbursementInvoiceBean2, my_style1, my_style2, my_style3, my_style4,my_style6);
//		
//		for (int i = 0; i < 29; i++) {
//			excelSheet2.autoSizeColumn(i);
//		}
//		for (int i = 0; i < 29; i++) {
//			excelSheet3.autoSizeColumn(i);
//		}
		
		// set Data
		//setExcelRowsByAccountHead(workbook,excelSheet2,invoiceBean2,lGeneralLedgerList, my_style1, my_style2, my_style3,cellDateStyle);


		String fileName = null;

		fileName = "UnAllocatedEntries";

		writeExcelNew(workbook, sFilePath, fileName);
		
		

		// export excell
		// String sFileUrl = writeExcelNew(workbook, sFilePath);

	} catch (Exception e) {
		e.printStackTrace();
	}
	return true;
}

public void setExcelMainHeadergi(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
	Row row = excelSheet.createRow(0);
	excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
	Cell cell = row.createCell(0);
	cell.setCellValue("UN ALLOCATED ENTRIES");
	cell.setCellStyle(my_style);
}

public void setExcelMainHeadergi1(SXSSFSheet excelSheet1, XSSFCellStyle my_style) {
	Row row = excelSheet1.createRow(0);
	excelSheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 5));
	Cell cell = row.createCell(0);
	cell.setCellValue("UN ALLOCATED ENTRIES ITEM WISE");
	cell.setCellStyle(my_style);
}

public void setExcelMainHeaderByAccountHead(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean) {
	Row row = excelSheet.createRow( 0);
	excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 25));
	if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));
	}
	Cell cell = row.createCell( 0);
	cell.setCellValue("General Ledger");
	cell.setCellStyle(my_style);
}

public void setExcelHeaderBygi(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
	try {

		Row row = excelSheet.createRow(2);
		row.setHeight((short) 350);

		/*Cell cell0 = row.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("SECTOR");
		excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));*/

		Cell cell1 = row.createCell(0);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("VESSEL");
		excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

		Cell cell2 = row.createCell(1);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("VOYAGE");
		excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));

		
		Cell cell3 = row.createCell(2);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("POL");
		excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell4 = row.createCell(3);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("POL Sailing Date");
		excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell5 = row.createCell(4);
		cell5.setCellStyle(my_style1);
		cell5.setCellValue("ACCOUNT HEAD");
		excelSheet.setColumnWidth(3, (short) ((30 * 25) / ((double) 1 / 20)));

		Cell cell6 = row.createCell(5);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("BC CREDIT");
		excelSheet.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));
		
		Cell cell7 = row.createCell(6);
		cell7.setCellStyle(my_style1);
		cell7.setCellValue("BC DEBIT");
		excelSheet.setColumnWidth(5, (short) ((30 * 10) / ((double) 1 / 20)));
		
		
		
		/*Cell cell6 = row.createCell(5);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("Item Description");
		excelSheet.setColumnWidth(5, (short) ((30 * 10) / ((double) 1 / 20)));*/

		Cell cell8 = row.createCell(7);
		cell8.setCellStyle(my_style1);
		cell8.setCellValue("DIFFERENCE AMOUNT");
		excelSheet.setColumnWidth(6, (short) ((30 * 10) / ((double) 1 / 20)));

		/*Cell cell6 = row.createCell(6);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("VESSEL");
		excelSheet.setColumnWidth(6, (short) ((30 * 10) / ((double) 1 / 20)));

		

		Cell cell7 = row.createCell(7);
		cell7.setCellStyle(my_style1);
		cell7.setCellValue("VOYAGE");
		excelSheet.setColumnWidth(7, (short) ((30 * 10) / ((double) 1 / 20)));

		Cell cell8 = row.createCell(8);
		cell8.setCellStyle(my_style1);
		cell8.setCellValue("POL");
		excelSheet.setColumnWidth(8, (short) ((30 * 5) / ((double) 1 / 20)));

		
		Cell cell9 = row.createCell(9);
		cell9.setCellStyle(my_style1);
		cell9.setCellValue("POD");
		excelSheet.setColumnWidth(9, (short) ((30 * 5) / ((double) 1 / 20)));



		Cell cell10 = row.createCell(10);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("BL NUMBER");
		excelSheet.setColumnWidth(10, (short) ((30 * 5) / ((double) 1 / 20)));

		Cell cell11 = row.createCell(11);
		cell11.setCellStyle(my_style1);
		cell11.setCellValue("QUOTATION NUMBER");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell12 = row.createCell(12);
		cell12.setCellStyle(my_style1);
		cell12.setCellValue("CURRENCY");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell13 = row.createCell(13);
		cell13.setCellStyle(my_style1);
		cell13.setCellValue("EXCHANGE RATE");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell14 = row.createCell(14);
		cell14.setCellStyle(my_style1);
		cell14.setCellValue("TC AMOUNT");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell15 = row.createCell(15);
		cell15.setCellStyle(my_style1);
		cell15.setCellValue("BC AMOUNT");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
*/
		
	} catch (Exception e) {
		e.printStackTrace();
	}
}

public void setExcelRowsBygi(SXSSFWorkbook workbook, SXSSFSheet excelSheet, List<DisbursementInvoiceBean> DisbursementInvoiceBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
		XSSFCellStyle my_style3, XSSFCellStyle my_style4,XSSFCellStyle my_style6, double openingbalancebc) {
	int record = 3, sno = 1;
	try {

		for (DisbursementInvoiceBean generalInvoiceBean : DisbursementInvoiceBean) {
			Row row = excelSheet.createRow(record++);
			row.setHeight((short) 350);

			/*Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue((generalInvoiceBean.getJournalSector()));*/

			Cell cell2 = row.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue((generalInvoiceBean.getJournalVessel()));

			Cell cell3 = row.createCell(1);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue(generalInvoiceBean.getJournalVoyage());

			Cell cell4 = row.createCell(2);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue(generalInvoiceBean.getPortSequence());
			
			Cell cell5 = row.createCell(3);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue(generalInvoiceBean.getSailingdt());

			Cell cell6 = row.createCell(4);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue(generalInvoiceBean.getAccountHeadCode()+" - "+generalInvoiceBean.getAccountHeadName());
			
			Cell cell7 = row.createCell(5);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue(generalInvoiceBean.getCr());
			
			Cell cell8 = row.createCell(6);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue(generalInvoiceBean.getDr());

			/*Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue(generalInvoiceBean.getChargeType());*/
			
			
			Cell cell9 = row.createCell(7);
			cell9.setCellStyle(my_style4);
			cell9.setCellValue(generalInvoiceBean.getJournalCredit());
/*
			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue(generalInvoiceBean.getVesselCode());

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue(generalInvoiceBean.getVoyage());
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style2);
			cell9.setCellValue(generalInvoiceBean.getPol());
			
			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style2);
			cell10.setCellValue(generalInvoiceBean.getPod());

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style2);
			cell11.setCellValue(generalInvoiceBean.getBl());

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue(generalInvoiceBean.getQuotationNumber());
			
			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style2);
			cell13.setCellValue(generalInvoiceBean.getCurrencyCode());
			
			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style4);
			cell14.setCellValue(generalInvoiceBean.getExchangeRate());
			
			Cell cell15 = row.createCell(14);
			cell15.setCellStyle(my_style4);
			cell15.setCellValue(generalInvoiceBean.getTotalTCamount());
			
			Cell cell16 = row.createCell(15);
			cell16.setCellStyle(my_style4);
			cell16.setCellValue(generalInvoiceBean.getTotalBCamount());

			*/
		}
		
		int Rowrf= 4;
	
		record++;
		
		Row row = excelSheet.createRow(record++);
		row.setHeight((short) 350);

		/*Cell cell1 = row.createCell(0);
		cell1.setCellStyle(my_style2);
		cell1.setCellValue((generalInvoiceBean.getJournalSector()));*/

		Cell cell2 = row.createCell(6);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("UN ALLOCATED TOTAL(Dr. & Cr.");

		Cell cell3 = row.createCell(7);
		cell3.setCellStyle(my_style2);
		cell3.setCellFormula("SUM(H"+(Rowrf)+":H"+(record-2)+")");
		
		record++;
		
		row = excelSheet.createRow(record++);
		row.setHeight((short) 350);

		Cell cell4 = row.createCell(6);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("OPENING BALANCE");
		
		Cell cell5 = row.createCell(7);
		cell5.setCellStyle(my_style2);
		cell5.setCellValue(openingbalancebc);
		
		record++;
		
		row = excelSheet.createRow(record++);
		row.setHeight((short) 350);
		
		Cell cell6 = row.createCell(6);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("TOTAL");
		
		Cell cell7 = row.createCell(7);
		cell7.setCellStyle(my_style2);
		cell7.setCellFormula("H" + (record - 2) + "+H" + (record - 4));
		
		

	} catch (Exception e) {
		e.printStackTrace();
	}
}

public void setExcelHeaderByAccountHead(SXSSFSheet excelSheet, SXSSFSheet excelSheet1, XSSFCellStyle my_style1,GeneralLedgerBean objGeneralLedgerBean) {
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {

		String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
		String compCode = "";
		if (companyCodes.length > 1) {
			for (int i = 0; i < companyCodes.length; i++) {
				if (compCode == "") {
					compCode = "'" + companyCodes[i] + "'";
				} else {
					compCode += "," + "'" + companyCodes[i] + "'";
				}
			}
		} else {
			for (int i = 0; i < companyCodes.length; i++) {
				compCode = "'" + companyCodes[i] + "'";
			}
		}
		
		String companyName = jdbcTemplate.queryForObject(
				"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
		Row row = excelSheet.createRow( 2);
		row.setHeight( (short) 350);

		Cell cell0 = row.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("Sl #");
		
		

		Cell cell1 = row.createCell(1);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("Ledger Number");
		
		Cell cell2 = row.createCell(2);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("Company");
		
		Cell cell3 = row.createCell(3);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("Company Name");
		
		Cell cell4 = row.createCell(4);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("Main Account code");

		Cell cell5 = row.createCell(5);
		cell5.setCellStyle(my_style1);
		cell5.setCellValue("Main Account name");

		Cell cell6 = row.createCell(6);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("Sub Account code");

		Cell cell7 = row.createCell(7);
		cell7.setCellStyle(my_style1);
		cell7.setCellValue("Sub Account Name");

		Cell cell8 = row.createCell(8);
		cell8.setCellStyle(my_style1);
		cell8.setCellValue("Transaction No");
		
		Cell cell76 = row.createCell(9);
		cell76.setCellStyle(my_style1);
		cell76.setCellValue("Intra Company Voucher No");

		Cell cell9 = row.createCell(10);
		cell9.setCellStyle(my_style1);
		cell9.setCellValue("Transaction Dt");
		
		Cell cell10 = row.createCell(11);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("Party Inv No");
		
		Cell cell11 = row.createCell(12);
		cell11.setCellStyle(my_style1);
		cell11.setCellValue("Narration");

		Cell cell12 = row.createCell(13);
		cell12.setCellStyle(my_style1);
		cell12.setCellValue("Currency");

		Cell cell13 = row.createCell(14);
		cell13.setCellStyle(my_style1);
		cell13.setCellValue("Ex Rate");

		Cell cell14 = row.createCell(15);
		cell14.setCellStyle(my_style1);
		if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029")){
			cell14.setCellValue("Debit(MYR)");
		}else{
		cell14.setCellValue("TC Debit");
		}
		
		Cell cell15 = row.createCell(16);
		cell15.setCellStyle(my_style1);
		if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029")){
			cell15.setCellValue("Debit(USD)");
		}else{
			cell15.setCellValue("BC Debit");				
		}
		
		Cell cell16 = row.createCell(17);
		cell16.setCellStyle(my_style1);
		if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029")){
			cell16.setCellValue("Credit(MYR)");
		}else{
		cell16.setCellValue("TC Credit");
		}
		
		Cell cell17 = row.createCell(18);
		cell17.setCellStyle(my_style1);
		if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029")){
		cell17.setCellValue("Credit(USD)");
		}else{
			cell17.setCellValue("BC Credit");	
		}
		
		Cell cell18 = row.createCell(19);
		cell18.setCellStyle(my_style1);
		cell18.setCellValue("Vessel");

		Cell cell19 = row.createCell(20);
		cell19.setCellStyle(my_style1);
		cell19.setCellValue("Voyage");
		

		
		Cell cell20 = row.createCell(21);
		cell20.setCellStyle(my_style1);
		cell20.setCellValue("Service");
		
		Cell cell21 = row.createCell(22);
		cell21.setCellStyle(my_style1);
		cell21.setCellValue("Status");
		
		
		Cell cell22 = row.createCell(23);
		cell22.setCellStyle(my_style1);
		cell22.setCellValue("Allocated To");
		
		Cell cell2122 = row.createCell(24);
		cell2122.setCellStyle(my_style1);
		cell2122.setCellValue("Allocated To2");
		
		Cell cell23 = row.createCell(25);
		cell23.setCellStyle(my_style1);
		cell23.setCellValue("Posted By");
		
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
		Cell cell24 = row.createCell(26);
		cell24.setCellStyle(my_style1);
		cell24.setCellValue("Activity Type");
		}
		
		// Second Sheet
		
					Row row1 = excelSheet1.createRow((short) 2);
					row1.setHeight((short) 350);
					
					Cell cellOne = row1.createCell(2);
					cellOne.setCellStyle(my_style1);
					cellOne.setCellValue("FROM DATE");
					
					Cell cellTwo = row1.createCell(3);
					cellTwo.setCellStyle(my_style1);
					cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());
					
					Row row2 = excelSheet1.createRow((short) 3);
					row2.setHeight((short) 350);
					
					Cell cellThree = row2.createCell(2);
					cellThree.setCellStyle(my_style1);
					cellThree.setCellValue("TO DATE");
					
					Cell cellFour = row2.createCell(3);
					cellFour.setCellStyle(my_style1);
					cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());
					
					Row row3 = excelSheet1.createRow((short) 4);
					row3.setHeight((short) 350);
					
					Cell cellFive = row3.createCell(2);
					cellFive.setCellStyle(my_style1);
					cellFive.setCellValue("COMPANY");
					
					Cell cellSix = row3.createCell(3);
					cellSix.setCellStyle(my_style1);
					cellSix.setCellValue(companyName.trim());
					
					Row row4 = excelSheet1.createRow((short) 5);
					row4.setHeight((short) 350);
					
					Cell cellSeven = row4.createCell(2);
					cellSeven.setCellStyle(my_style1);
					cellSeven.setCellValue("DOWNLOADED USER");
					
					Cell cellEight = row4.createCell(3);
					cellEight.setCellStyle(my_style1);
					cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());
					
					Row row5 = excelSheet1.createRow((short) 6);
					row5.setHeight((short) 350);
					
					Cell cellNine = row5.createCell(2);
					cellNine.setCellStyle(my_style1);
					cellNine.setCellValue("EXPORTED TIME");
					
					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
					LocalDateTime now = LocalDateTime.now();
					
					Cell cellTen = row5.createCell(3);
					cellTen.setCellStyle(my_style1);
					cellTen.setCellValue(dtf.format(now));
	} catch (Exception e) {
		e.printStackTrace();
	}
}


public void setExcelHeaderBygi1(SXSSFSheet excelSheet1, XSSFCellStyle my_style1) {
	try {

		Row row = excelSheet1.createRow(2);
		row.setHeight((short) 350);

		/*Cell cell0 = row.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("SECTOR");
		excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));*/

		Cell cell1 = row.createCell(0);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("VESSEL");
		excelSheet1.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

		Cell cell2 = row.createCell(1);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("VOYAGE");
		excelSheet1.setColumnWidth(1, (short) ((30 * 15) / ((double) 1 / 20)));

		
		/*Cell cell3 = row.createCell(2);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("PORT SEQUENCE");
		excelSheet1.setColumnWidth(2, (short) ((30 * 15) / ((double) 1 / 20)));*/

		Cell cell4 = row.createCell(2);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("PORT");
		excelSheet1.setColumnWidth(2, (short) ((30 * 10) / ((double) 1 / 20)));
		
		Cell cell7 = row.createCell(3);
		cell7.setCellStyle(my_style1);
		cell7.setCellValue("ACCOUNT HEAD");
		excelSheet1.setColumnWidth(3, (short) ((30 * 10) / ((double) 1 / 20)));
		
		Cell cell6 = row.createCell(4);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("CHARGE TYPE");
		excelSheet1.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));

		Cell cell5 = row.createCell(5);
		cell5.setCellStyle(my_style1);
		cell5.setCellValue("AMOUNT");
		excelSheet1.setColumnWidth(5, (short) ((30 * 10) / ((double) 1 / 20)));

		/*Cell cell6 = row.createCell(6);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("VESSEL");
		excelSheet.setColumnWidth(6, (short) ((30 * 10) / ((double) 1 / 20)));

		

		Cell cell7 = row.createCell(7);
		cell7.setCellStyle(my_style1);
		cell7.setCellValue("VOYAGE");
		excelSheet.setColumnWidth(7, (short) ((30 * 10) / ((double) 1 / 20)));

		Cell cell8 = row.createCell(8);
		cell8.setCellStyle(my_style1);
		cell8.setCellValue("POL");
		excelSheet.setColumnWidth(8, (short) ((30 * 5) / ((double) 1 / 20)));

		
		Cell cell9 = row.createCell(9);
		cell9.setCellStyle(my_style1);
		cell9.setCellValue("POD");
		excelSheet.setColumnWidth(9, (short) ((30 * 5) / ((double) 1 / 20)));



		Cell cell10 = row.createCell(10);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("BL NUMBER");
		excelSheet.setColumnWidth(10, (short) ((30 * 5) / ((double) 1 / 20)));

		Cell cell11 = row.createCell(11);
		cell11.setCellStyle(my_style1);
		cell11.setCellValue("QUOTATION NUMBER");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell12 = row.createCell(12);
		cell12.setCellStyle(my_style1);
		cell12.setCellValue("CURRENCY");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell13 = row.createCell(13);
		cell13.setCellStyle(my_style1);
		cell13.setCellValue("EXCHANGE RATE");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell14 = row.createCell(14);
		cell14.setCellStyle(my_style1);
		cell14.setCellValue("TC AMOUNT");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
		
		Cell cell15 = row.createCell(15);
		cell15.setCellStyle(my_style1);
		cell15.setCellValue("BC AMOUNT");
		excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
*/
		
	} catch (Exception e) {
		e.printStackTrace();
	}
}


public void setExcelRowsBygi1(SXSSFWorkbook workbook, SXSSFSheet excelSheet1, List<DisbursementInvoiceBean> DisbursementInvoiceBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
		XSSFCellStyle my_style3, XSSFCellStyle my_style4,XSSFCellStyle my_style6) {
	int record = 3, sno = 1;
	try {

		for (DisbursementInvoiceBean generalInvoiceBean : DisbursementInvoiceBean) {
			Row row = excelSheet1.createRow(record++);
			row.setHeight((short) 350);

			/*Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue((generalInvoiceBean.getJournalSector()));*/

			Cell cell2 = row.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue((generalInvoiceBean.getJournalVessel()));

			Cell cell3 = row.createCell(1);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue(generalInvoiceBean.getJournalVoyage());

			/*Cell cell4 = row.createCell(2);
			cell4.setCellStyle(my_style2);
			if(generalInvoiceBean.getPortSeq()==null){
				cell4.setCellValue("");
			}else{
				cell4.setCellValue(" "+generalInvoiceBean.getPortSeq());
			}*/
			

			Cell cell5 = row.createCell(2);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue(generalInvoiceBean.getPortSequence());

			Cell cell8 = row.createCell(3);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue(generalInvoiceBean.getAccountHeadCode()+" - "+generalInvoiceBean.getAccountHeadName());
			
			Cell cell6 = row.createCell(4);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue(generalInvoiceBean.getChargeType());
			
			
			Cell cell7 = row.createCell(5);
			cell7.setCellStyle(my_style6);
			cell7.setCellValue(generalInvoiceBean.getJournalCredit());
/*
			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue(generalInvoiceBean.getVesselCode());

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue(generalInvoiceBean.getVoyage());
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style2);
			cell9.setCellValue(generalInvoiceBean.getPol());
			
			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style2);
			cell10.setCellValue(generalInvoiceBean.getPod());

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style2);
			cell11.setCellValue(generalInvoiceBean.getBl());

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue(generalInvoiceBean.getQuotationNumber());
			
			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style2);
			cell13.setCellValue(generalInvoiceBean.getCurrencyCode());
			
			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style4);
			cell14.setCellValue(generalInvoiceBean.getExchangeRate());
			
			Cell cell15 = row.createCell(14);
			cell15.setCellStyle(my_style4);
			cell15.setCellValue(generalInvoiceBean.getTotalTCamount());
			
			Cell cell16 = row.createCell(15);
			cell16.setCellStyle(my_style4);
			cell16.setCellValue(generalInvoiceBean.getTotalBCamount());

			*/
		}

	} catch (Exception e) {
		e.printStackTrace();
	}
}

public void setExcelRowsByAccountHead(SXSSFWorkbook workbook,SXSSFSheet excelSheet,GeneralLedgerBean objbean, List<GeneralLedgerBean> lGeneralLedgerList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
		XSSFCellStyle my_style3, CellStyle cellDateStyle) {
	int record = 3, sno = 1;

	double dTotalTCDebitAmt = 0.0, dTotalTCCreditAmt = 0.0;
	double dTotalBCDebitAmt = 0.0, dTotalBCCreditAmt = 0.0;
	try {
		String companyCodes[] = objbean.getCompanyCode().split(",");
		String compCode = "";
		if (companyCodes.length > 1) {
			for (int i = 0; i < companyCodes.length; i++) {
				if (compCode == "") {
					compCode = "'" + companyCodes[i] + "'";
				} else {
					compCode += "," + "'" + companyCodes[i] + "'";
				}
			}
		} else {
			for (int i = 0; i < companyCodes.length; i++) {
				compCode = "'" + companyCodes[i] + "'";
			}
		}
		
		String companyName = jdbcTemplate.queryForObject(
				"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
		CreationHelper createHelper = workbook.getCreationHelper();
		CellStyle dateCellStyle2 = workbook.createCellStyle();
		dateCellStyle2.setDataFormat(
			    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
		dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
		for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {
			Row row = excelSheet.createRow(record++);
			row.setHeight( (short)  350);
			

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue(sno++);

			Cell cell109 = row.createCell(1);
			cell109.setCellStyle(my_style2);
			cell109.setCellValue(objGeneralLedgerBean.getLedgerNo());
			
			
			
			Cell cell1 = row.createCell(2);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyCode()));
			
			Cell cell2 = row.createCell(3);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyName()));

			Cell cell3 = row.createCell(4);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadCode()));

			Cell cell4 = row.createCell(5);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadName()));

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountCode()));

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountName()));

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionNo()));
			
			Cell cell74 = row.createCell(9);
			cell74.setCellStyle(my_style2);
			cell74.setCellValue(checkNullValue(objGeneralLedgerBean.getVoucherNo()));

			/*Cell cell8 = row.createCell(8);
			cell8.setCellStyle(cellDateStyle);
			DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
			Date date = format.parse(objGeneralLedgerBean.getTransactionDate());
			cell8.setCellValue(date);*/
			
			DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
			Date date = format.parse(checkNullValue(objGeneralLedgerBean.getTransactionDate()));
			Cell cell8 = row.createCell(10);
			cell8.setCellStyle(dateCellStyle2);
			cell8.setCellValue(date);	
			
			Cell cell9 = row.createCell(11);
			cell9.setCellStyle(my_style2);
			cell9.setCellValue(checkNullValue(objGeneralLedgerBean.getPartyInvoiceNo()));
			
			Cell cell10 = row.createCell(12);
			cell10.setCellStyle(my_style2);
			cell10.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));
			
			Cell cell11 = row.createCell(13);
			cell11.setCellStyle(my_style2);
			cell11.setCellValue(checkNullValue(objGeneralLedgerBean.getCurrency()));
			
			Cell cell12 = row.createCell(14);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue(objGeneralLedgerBean.getExchangeRate());
			
			
			Cell cell13 = row.createCell(15);
			cell13.setCellStyle(my_style2);
			cell13.setCellValue(objGeneralLedgerBean.getTcDebit());
		
			Cell cell14 = row.createCell(16);
			cell14.setCellStyle(my_style2);
			cell14.setCellValue(objGeneralLedgerBean.getBcDebit());
			
			Cell cell15 = row.createCell(17);
			cell15.setCellStyle(my_style2);
			cell15.setCellValue(objGeneralLedgerBean.getTcCredit());
			
			Cell cell16 = row.createCell(18);
			cell16.setCellStyle(my_style2);
			cell16.setCellValue(objGeneralLedgerBean.getBcCredit());
			
			Cell cell17 = row.createCell(19);
			cell17.setCellStyle(my_style2);
			cell17.setCellValue(objGeneralLedgerBean.getVesselCode());
			
			Cell cell18 = row.createCell(20);
			cell18.setCellStyle(my_style2);
			cell18.setCellValue(objGeneralLedgerBean.getVoyageCode());
			
			Cell cell19 = row.createCell(21);
			cell19.setCellStyle(my_style2);
			cell19.setCellValue(objGeneralLedgerBean.getSectorCode());
			
			Cell cell20 = row.createCell(22);
			cell20.setCellStyle(my_style2);
			cell20.setCellValue(objGeneralLedgerBean.getAllocationStatus());
			
			Cell cell21 = row.createCell(23);
			cell21.setCellStyle(my_style2);
			cell21.setCellValue(objGeneralLedgerBean.getAllocatedTo());
			
			
			Cell cell212 = row.createCell(24);
			cell212.setCellStyle(my_style2);
			cell212.setCellValue(objGeneralLedgerBean.getAllocatedTo2());

			Cell cell22 = row.createCell(25);
			cell22.setCellStyle(my_style2);
			cell22.setCellValue(objGeneralLedgerBean.getCreatedBy());
			
			if(objbean.getActivityCode()!=null&&!"".equalsIgnoreCase(objbean.getActivityCode())){
				Cell cell24 = row.createCell(26);
				cell24.setCellStyle(my_style2);
				cell24.setCellValue(checkNullValue(objbean.getActivityname()));
				}

			dTotalBCCreditAmt = dTotalBCCreditAmt + objGeneralLedgerBean.getBcCredit();
			dTotalTCDebitAmt = dTotalTCDebitAmt + objGeneralLedgerBean.getTcDebit();
			dTotalBCDebitAmt = dTotalBCDebitAmt + objGeneralLedgerBean.getBcDebit();
			dTotalTCCreditAmt = dTotalTCCreditAmt + objGeneralLedgerBean.getTcCredit();
		}

		// Create total row
		Row rowTotal = excelSheet.createRow( record++);
		rowTotal.setHeight( (short)  350);

		rowTotal.createCell(0).setCellStyle(my_style1);
		rowTotal.createCell(1).setCellStyle(my_style1);
		rowTotal.createCell(2).setCellStyle(my_style1);
		rowTotal.createCell(3).setCellStyle(my_style1);
		rowTotal.createCell(4).setCellStyle(my_style1);
		rowTotal.createCell(5).setCellStyle(my_style1);
		rowTotal.createCell(6).setCellStyle(my_style1);
		rowTotal.createCell(7).setCellStyle(my_style1);
		rowTotal.createCell(8).setCellStyle(my_style1);
		rowTotal.createCell(9).setCellStyle(my_style1);
		rowTotal.createCell(10).setCellStyle(my_style1);
		rowTotal.createCell(11).setCellStyle(my_style1);
		rowTotal.createCell(12).setCellStyle(my_style1);
		rowTotal.createCell(13).setCellStyle(my_style1);
		rowTotal.createCell(14).setCellStyle(my_style1);

		
		
		Cell cellah1 = rowTotal.createCell(1);
		cellah1.setCellStyle(my_style1);
		cellah1.setCellValue("Total");

		Cell cellahTcdbt13 = rowTotal.createCell(15);
		cellahTcdbt13.setCellStyle(my_style1);
		cellahTcdbt13.setCellValue(dTotalTCDebitAmt);
		
		Cell cellahBcdbt14 = rowTotal.createCell(16);
		cellahBcdbt14.setCellStyle(my_style1);
		cellahBcdbt14.setCellValue(dTotalBCDebitAmt);

		Cell cellahTcCrdt15 = rowTotal.createCell(17);
		cellahTcCrdt15.setCellStyle(my_style1);
		cellahTcCrdt15.setCellValue(dTotalTCCreditAmt);
		
		Cell cellahBcCrdt16 = rowTotal.createCell(18);
		cellahBcCrdt16.setCellStyle(my_style1);
		cellahBcCrdt16.setCellValue(dTotalBCCreditAmt);
		
//		rowTotal.createCell(18).setCellStyle(my_style1);
		rowTotal.createCell(19).setCellStyle(my_style1);
		rowTotal.createCell(20).setCellStyle(my_style1);
		rowTotal.createCell(21).setCellStyle(my_style1);
		rowTotal.createCell(22).setCellStyle(my_style1);
		rowTotal.createCell(23).setCellStyle(my_style1);

		rowTotal.createCell(24).setCellStyle(my_style1);
		rowTotal.createCell(25).setCellStyle(my_style1);
		if(objbean.getActivityCode()!=null&&!"".equalsIgnoreCase(objbean.getActivityCode())){
		rowTotal.createCell(26).setCellStyle(my_style1);
		}
		// ADDITIONAL CHANGES
		
					record = record + 2;
					
					Row row1 = excelSheet.createRow((short) record++);
					row1.setHeight((short) 350);

					Cell cellOne = row1.createCell(2);
					cellOne.setCellStyle(my_style1);
					cellOne.setCellValue("FROM DATE");

					Cell cellTwo = row1.createCell(3);
					cellTwo.setCellStyle(my_style1);
					cellTwo.setCellValue(objbean.getFromDate().trim());

					Row row2 = excelSheet.createRow((short) record++);
					row2.setHeight((short) 350);

					Cell cellThree = row2.createCell(2);
					cellThree.setCellStyle(my_style1);
					cellThree.setCellValue("TO DATE");

					Cell cellFour = row2.createCell(3);
					cellFour.setCellStyle(my_style1);
					cellFour.setCellValue(objbean.getToDate().trim());

					Row row3 = excelSheet.createRow((short) record++);
					row3.setHeight((short) 350);

					Cell cellFive = row3.createCell(2);
					cellFive.setCellStyle(my_style1);
					cellFive.setCellValue("COMPANY");

					Cell cellSix = row3.createCell(3);
					cellSix.setCellStyle(my_style1);
					cellSix.setCellValue(companyName.trim());
					
					Row row4 = excelSheet.createRow((short) record++);
					row4.setHeight((short) 350);

					Cell cellSeven = row4.createCell(2);
					cellSeven.setCellStyle(my_style1);
					cellSeven.setCellValue("DATE TAKEN");

					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
					LocalDateTime now = LocalDateTime.now();

					Cell cellEight = row4.createCell(3);
					cellEight.setCellStyle(my_style1);
					cellEight.setCellValue(dtf.format(now));
					
	} catch (Exception e) {
		e.printStackTrace();
	}
}

private String checkNullValue(String value) {

	String t = "";
	try {
		if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
			value = "";
		}
	} catch (Exception e) {
		return t;
	}

	return value;
}

private void writeExcelNew(SXSSFWorkbook myWorkBook, String path, String filePathName) {
	String fileName = null;
	//path = "D:/Ubir";
	if (!filePathName.equals("UnAllocatedEntries")) {
		fileName = path + "/" + "UnAllocatedEntries.xlsx";
	} else {
		fileName = path + "/UnAllocatedEntries.xlsx";
	} 

	System.out.println("file name");
	System.out.println(fileName);
	FileOutputStream fileOut = null;
	try {
		fileOut = new FileOutputStream(fileName);
		System.out.println(fileName);
		myWorkBook.write(fileOut);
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

@RequestMapping("/getVPListAll")
public @ResponseBody DisbursementInvoiceResultBean getGeneralInvoiceListAll(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
		@RequestParam("formCode") String formCode) throws Exception {
	DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(objDisbursementInvoiceService.getDisbursemenrInvoiceListAll(formCode, userId));
	
	objDisbursementInvoiceResultBean.setSuccess(true);
	return objDisbursementInvoiceResultBean;
}

@RequestMapping("/saveuploadfile")
public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("piano") String piano, HttpServletRequest request) throws CustomException {
	QuotationResultBean objQuotationResultBean= new QuotationResultBean();
	String claim_id = "";
	String filepath = "";
	try {
		
			filepath = ConfigurationProps.vpaPath+"/"+piano;
	
		String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

		File checkfile = new File(filepath);
		if (!checkfile.exists())
			checkfile.mkdir();

		File convFile = new File(path);

		FileOutputStream fos = new FileOutputStream(convFile);
		fos.write(file.getBytes());
		fos.close();
		
		objDisbursementInvoiceService.insertFiles(piano, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
	} catch (Exception e) {
		e.printStackTrace();
	}
	return objQuotationResultBean;
}

@RequestMapping(value="/PortList")
public @ResponseBody List getCustomerList(@RequestParam("voyage") String voyage) throws CustomException {
	List PortList = new ArrayList();
    try {
    	PortList = objDisbursementInvoiceService.getPortList(voyage);
     } catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}
    return PortList;
}

@RequestMapping(value="/PortList1")
public @ResponseBody List<DisbursementInvoiceBean>getCustomerList() throws CustomException {
	List PortList = new ArrayList();
    try {
    	PortList = objDisbursementInvoiceService.getPortList1();
     } catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}
    return PortList;
}

//Controller Change
@RequestMapping("/editDetails")
public @ResponseBody PortTariffDetailsResultBean editDetails(@RequestBody String tariffcode) throws CustomException {
	PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
	try {
		bPortTariffDetailsResultBean.setlPortTariffBean(PortTariffDetailsService.editDetails(tariffcode));
		bPortTariffDetailsResultBean.setSuccess(true);
	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();

	}
	return bPortTariffDetailsResultBean;
}

@RequestMapping("/saveuploadfilefordisbursement")
public @ResponseBody QuotationResultBean saveuploadfilefordisbursement(@RequestParam("file") MultipartFile file,@RequestParam("piano") String piano, @RequestParam("dacode") String dacode,HttpServletRequest request) throws CustomException {
	QuotationResultBean objQuotationResultBean= new QuotationResultBean();
	String claim_id = "";
	String filepath = "";
	try {
		
		filepath = ConfigurationProps.exportFilesPath+"/"+dacode;
	
		String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

		File checkfile = new File(filepath);
		if (!checkfile.exists())
			checkfile.mkdir();

		File convFile = new File(path);

		FileOutputStream fos = new FileOutputStream(convFile);
		fos.write(file.getBytes());
		fos.close();
		
		objDisbursementInvoiceService.insertFiles(piano, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
	} catch (Exception e) {
		e.printStackTrace();
	}
	return objQuotationResultBean;
}

	@RequestMapping("/getSmileCcgSeviceVoyagesList")
	public @ResponseBody List<DisbursementInvoiceBean> getSmileCcgSeviceVoyagesList() throws CustomException {
		List<DisbursementInvoiceBean> listVendormaster = new ArrayList<>();
		try {
			listVendormaster = objDisbursementInvoiceService.getSmileCcgSeviceVoyagesList();
		} catch (Exception e) {
			throw new CustomException();
		}
		return listVendormaster;
	}

	@RequestMapping("/getWPRDisabledAccountHeads")
	public @ResponseBody List<String> getWPRDisabledAccountHeads() throws CustomException {
		List<String> wprDisabledAccountHeads = new ArrayList<>();
		try {
			wprDisabledAccountHeads = objDisbursementInvoiceService.getWPRDisabledAccountHeads();
		} catch (Exception e) {
			throw new CustomException();
		}
		return wprDisabledAccountHeads;
	}
	
	
	
	@RequestMapping(value = "/allocateInvoiceWithFile", method = RequestMethod.POST)
	public @ResponseBody DisbursementInvoiceResultBean allocateInvoiceWithFile(
	        @RequestPart("disbursementInvoiceBean") DisbursementInvoiceBean disbursementInvoiceBean,
	        @RequestPart(value = "file", required = false) MultipartFile[] files,
	        HttpServletRequest request) {

	    DisbursementInvoiceResultBean disbursementInvoiceResultBean = new DisbursementInvoiceResultBean();

	    try {
	        // Return early if no files uploaded
	        if (files == null || files.length == 0) return disbursementInvoiceResultBean;

	        disbursementInvoiceResultBean = objDisbursementInvoiceService.allocateInvoice(disbursementInvoiceBean);

	        if (disbursementInvoiceResultBean.isHasError() == true) {
	            throw new Exception("Error while allocating invoice");
	        }

	        String folderPath = ConfigurationProps.vpaPath + "/" + disbursementInvoiceResultBean.getCode();
	        List<String> fileNames = commonUtilityService.saveUploadFiles(files, folderPath, false);
	        objDisbursementInvoiceService.insertInvoiceFile(disbursementInvoiceResultBean.getCode(), fileNames, folderPath);

	    } catch (Exception e) {
	        // Rollback in case of failure
	        objDisbursementInvoiceService.deleteInvoice(disbursementInvoiceResultBean.getCode());
	        disbursementInvoiceResultBean.setSuccess(false);
	        e.printStackTrace();
	    }

	    return disbursementInvoiceResultBean;
	}
	

}
