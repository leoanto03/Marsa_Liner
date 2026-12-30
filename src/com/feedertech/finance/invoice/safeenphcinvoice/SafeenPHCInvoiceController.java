package com.feedertech.finance.invoice.safeenphcinvoice;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

/**
 * This class Dispatches the user's action according to the Controller he/she
 * wants to perform for example the action may be get,add,update,delete and so
 * on.
 * 
 * @author raghavan
 * @version 1.0
 * @revision 12-June-2015; Created
 */

@RestController
@RequestMapping(value = "app/SafeenPHCInvoice")
public class SafeenPHCInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PHCInvoiceNewController.class);

	@Autowired
	private SafeenPHCInvoiceService objPHCInvoiceService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vwPendingBlList")
	public  List<SafeenPHCInvoiceBean> viewPhcPendingListNew(@RequestBody SafeenPHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<SafeenPHCInvoiceBean> lPendingPhcToBl = new ArrayList<>();
		lPendingPhcToBl = objPHCInvoiceService.viewPendingPhcToInvoiceList(objPHCInvoiceBean,"M");
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3798", "", "VIEW");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lPendingPhcToBl;
	}
	
	@RequestMapping("/viewPhcPendingList")
	public  List<PendingPhcBean> viewPhcPendingList(@RequestBody SafeenPHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<PendingPhcBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.viewPhcPendingList(objPHCInvoiceBean);
		return lBlList;
	}
	
	@RequestMapping("/getPhcDetailBasedBil")
	public  SafeenPHCInvoiceResultBean viewPhcPendingList(@RequestParam("blNo") String blNo,@RequestParam("flag") String flag,@RequestParam("bookdtlid") String bookdtlid,@RequestParam("slNo") String slNo,@RequestParam("pr") String pr,@RequestParam("sp") String sp) throws CustomException {
		SafeenPHCInvoiceResultBean objPhcInvoiceNewResultBean= objPHCInvoiceService.viewPhcDetail(blNo,Integer.valueOf(flag),bookdtlid,slNo,pr,sp,"M");
		return objPhcInvoiceNewResultBean;
	}
	
	@RequestMapping("/getVoyage")
	public @ResponseBody List<SafeenPHCInvoiceBean> getVoyage(@RequestParam("vesselCode") String vesselCode) {
		List<SafeenPHCInvoiceBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getVoyageList(vesselCode);

		return lInvoiceNoList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<CommonUtilityBean> getVoyageList() {
		List<CommonUtilityBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getVoyageAllList();

		return lInvoiceNoList;
	}

	@RequestMapping("/getPort")
	public @ResponseBody List<SafeenPHCInvoiceBean> getPort(@RequestParam("voyageCode") String voyageCode) {
		List<SafeenPHCInvoiceBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getPortList(voyageCode);
		
		


		return lInvoiceNoList;
	}

	@RequestMapping("/getcustomer")
	public @ResponseBody List<SafeenPHCInvoiceBean> getMloList(@RequestBody SafeenPHCFilterBean objPHCInvoiceBean) {
		List<SafeenPHCInvoiceBean> lMloList = new ArrayList<>();
		lMloList = objPHCInvoiceService.getMloList(objPHCInvoiceBean);

		return lMloList;
	}

	@RequestMapping("/getBlList")
	public @ResponseBody List<SafeenPHCInvoiceBean> getBlList(@RequestBody SafeenPHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<SafeenPHCInvoiceBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.getBlList(objPHCInvoiceBean);
		return lBlList;
	}

	@RequestMapping("/getPayerList")
	public @ResponseBody List<SafeenPHCInvoiceBean> getPayerList(@RequestBody SafeenPHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<SafeenPHCInvoiceBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.getPayerList(objPHCInvoiceBean);
		return lBlList;
	}

	@RequestMapping("/getFeeDetail")
	public @ResponseBody SafeenPHCInvoiceBean getFeeDetail(@RequestBody SafeenPHCFilterBean objPHCFilterBean) throws CustomException {
		SafeenPHCInvoiceBean objPHCInvoiceBean = new SafeenPHCInvoiceBean();
		objPHCInvoiceBean.setPol(objPHCFilterBean.getPol());
		objPHCInvoiceBean.setPod(objPHCFilterBean.getPod());
		objPHCInvoiceBean.setAccountName(objPHCFilterBean.getPayer());
		objPHCInvoiceBean.setBlNo(objPHCFilterBean.getBlNo());

		List<SafeenPHCInvoiceBean> lBlList = new ArrayList<>();
		objPHCInvoiceBean = objPHCInvoiceService.getFeeRate(objPHCInvoiceBean);
		objPHCInvoiceBean.setSucess(true);
		return objPHCInvoiceBean;
	}

	@RequestMapping("/getPHCExchangeRate")
	public @ResponseBody SafeenPHCInvoiceBean getPHCExchangeRate(@RequestBody String blNo) throws CustomException {
		SafeenPHCInvoiceBean objPHCInvoiceBean = new SafeenPHCInvoiceBean();
		objPHCInvoiceBean.setBlNo(blNo);

		List<SafeenPHCInvoiceBean> lBlList = new ArrayList<>();
		objPHCInvoiceBean = objPHCInvoiceService.getPHCExchangeRate(objPHCInvoiceBean);
		objPHCInvoiceBean.setSucess(true);
		return objPHCInvoiceBean;
	}
	
	@RequestMapping("/getPHCRate")
	public @ResponseBody SafeenPHCInvoiceDetailBean getPHCRate(@RequestBody SafeenPHCFilterBean objPHCFilterBean) throws CustomException {
		SafeenPHCInvoiceDetailBean objPHCInvoiceBean = new SafeenPHCInvoiceDetailBean();

		String port = "";

		if (("PSA".equals(objPHCFilterBean.getPol().trim())) || ("PSA".equals(objPHCFilterBean.getPod().trim()))) {
			port = "PSA";
		} else if (("JUR".equals(objPHCFilterBean.getPol().trim())) || ("JUR".equals(objPHCFilterBean.getPod().trim()))) {
			port = "JUR";
		}

		objPHCInvoiceBean.setPortCode(port);
		objPHCInvoiceBean.setService(objPHCFilterBean.getService());
		objPHCInvoiceBean.setConType(objPHCFilterBean.getConType());

		String conRate = objPHCInvoiceService.getPHCRate(objPHCInvoiceBean);
		System.out.println("Rate = " + conRate);
		objPHCInvoiceBean.setConRate(Double.parseDouble(conRate));
		objPHCInvoiceBean.setSucess(true);
		return objPHCInvoiceBean;
	}

	@SuppressWarnings("unchecked")
	@RequestMapping("/getAcctHeadCombo")
	public @ResponseBody List<SafeenPHCInvoiceBean> getAcctHeadComboList() {
		List<SafeenPHCInvoiceBean> lAcctHeadList = null;
		lAcctHeadList = objPHCInvoiceService.getAcctHeadComboList();

		return lAcctHeadList;
	}

	@RequestMapping("/getInvoiceNo")
	public @ResponseBody List<SafeenPHCInvoiceBean> getInvoiceNo(@RequestParam("acctHeadCode") String sAcctHeadCode) {
		List<SafeenPHCInvoiceBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getInvoiceNoList(sAcctHeadCode);

		return lInvoiceNoList;
	}

	@RequestMapping("/cnlist")
	public @ResponseBody SafeenPHCInvoiceResultBean getPHCInvoiceHeaderList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		SafeenPHCInvoiceResultBean objPHCInvoiceResultBean = new SafeenPHCInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPHCInvoiceResultBean.setlPHCInvoiceBean(objPHCInvoiceService.getPHCInvoiceList(limit, offset, formCode, userId));
			objPHCInvoiceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3798", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		System.out.println(new Date());
		return objPHCInvoiceResultBean;
	}
	
	
	@RequestMapping("/phcfilterlist")
	public @ResponseBody SafeenPHCInvoiceResultBean getPHCInvoiceHeaderList(@RequestBody SafeenPHCFilterBean objPHCInvoiceBean) throws CustomException {
		SafeenPHCInvoiceResultBean objPHCInvoiceResultBean = new SafeenPHCInvoiceResultBean();
		try {
			objPHCInvoiceResultBean.setlPHCInvoiceBean(objPHCInvoiceService.getPHCInvoiceListtemp(objPHCInvoiceBean));
			objPHCInvoiceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		System.out.println(new Date());
		return objPHCInvoiceResultBean;
	}

	
	
	@RequestMapping("/save")
	public @ResponseBody SafeenPHCInvoiceResultBean saveCRData(@RequestBody SafeenPHCInvoiceBean objPHCInvoiceBean) throws CustomException {
		SafeenPHCInvoiceResultBean objPHCInvoiceResultBean = new SafeenPHCInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("PHC SAVE saveCRDAta");
		try {
			objPHCInvoiceResultBean.setlPHCInvoiceBean(objPHCInvoiceService.saveCRData(objPHCInvoiceBean, userId));

			if(objPHCInvoiceResultBean.getlPHCInvoiceBean().size() > 0){
				objPHCInvoiceResultBean.setSuccess(true);
			}else{
				objPHCInvoiceResultBean.setSuccess(false);	
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPHCInvoiceResultBean;
	}
	
	@RequestMapping("/saveTEMP")
	public @ResponseBody SafeenPHCInvoiceResultBean saveTEMPData(@RequestBody SafeenPHCInvoiceBean objPHCInvoiceBean) throws CustomException {
		SafeenPHCInvoiceResultBean objPHCInvoiceResultBean = new SafeenPHCInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("PHC SAVE saveTEMP");
		try {
			boolean isExist=objPHCInvoiceService.checkBlExistWthSamePayer(objPHCInvoiceBean.getBlNo(),objPHCInvoiceBean.getAccountName(),objPHCInvoiceBean.getVoyage());
			if(!isExist){
				objPHCInvoiceResultBean.setlPHCInvoiceBean(objPHCInvoiceService.saveTempData(objPHCInvoiceBean, userId,"M"));
				objPHCInvoiceResultBean.setSuccess(true);
				objPHCInvoiceResultBean.setMessage(objPHCInvoiceResultBean.getlPHCInvoiceBean().get(0).getText());
			}else{
				objPHCInvoiceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			objPHCInvoiceResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objPHCInvoiceResultBean;
	}

	@RequestMapping("/logindetail")
	public @ResponseBody UserDetail getLoginDetails() throws CustomException {
		UserDetail objDetail = new UserDetail();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			objDetail.setUserId(userDetails.getUserId());
			objDetail.setUsername(userDetails.getUsername());

			System.out.println("login details" + objDetail.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDetail;
	}

	@RequestMapping("/getPHCInvoiceforView")
	public @ResponseBody SafeenPHCInvoiceBean getPHCInvoiceforView(@RequestParam("phcinvoiceNo") String phcinvoiceNo) throws CustomException {
		SafeenPHCInvoiceBean objBean = new SafeenPHCInvoiceBean();
		try {
			objBean = objPHCInvoiceService.getPHCInvoiceForView(phcinvoiceNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}


	@RequestMapping("/print")
	public ModelAndView printInvoice(@RequestParam("phcInvoiceNo") String phcInvoiceNo,
			@RequestParam("selectedPrintOption") String selectedPrintOption) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		if (selectedPrintOption.equals("both")) {
			obj = new ModelAndView("finance/invoice/safeenphcinvoice/printSafeenPHCInvoiceBoth");
		} else if (selectedPrintOption.equals("usd")) {
			obj = new ModelAndView("finance/invoice/safeenphcinvoice/printSafeenPHCInvoiceUSD");
		} else if (selectedPrintOption.equals("local")) {
			obj = new ModelAndView("finance/invoice/safeenphcinvoice/printSafeenPHCInvoiceLocal");
		}
		SafeenPHCInvoiceBean phcInvoiceBean = new SafeenPHCInvoiceBean();
		System.out.println("phcInvoiceNo::::::::;" + phcInvoiceNo);
		phcInvoiceBean = objPHCInvoiceService.getPHCInvoiceForView(phcInvoiceNo);
		String payerForIndiaBankDetails = objPHCInvoiceService.checkPayerForIndiaBankDetails(phcInvoiceNo);
		obj.addObject("phcInvoiceList", phcInvoiceBean);
		obj.addObject("payerIndia", payerForIndiaBankDetails);

		return obj;
	}


	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrintPHCInvoice(@RequestParam("phcInvoiceNos") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/invoice/safeenphcinvoice/printSafeenPHCInvoiceBulk");
		
		SafeenPHCInvoiceResultBean printResultBean =  new SafeenPHCInvoiceResultBean();
		String[] phcInvoiceNo = invoiceNo.split(",");
		List<SafeenPHCInvoiceBean> alInvResultBean = new ArrayList<>();
		for(String invNo : phcInvoiceNo){
			System.out.println("invoiceNo:::::::::::"+invNo);
			SafeenPHCInvoiceBean phcInvoiceBean = new SafeenPHCInvoiceBean();
			phcInvoiceBean = objPHCInvoiceService.getPHCInvoiceForView(invNo);
			String payerForIndiaBankDetails = objPHCInvoiceService.checkPayerForIndiaBankDetails(invNo);
			phcInvoiceBean.setPayerForIndiaBankDetails(payerForIndiaBankDetails); 
			alInvResultBean.add(phcInvoiceBean);
		}
		
		printResultBean.setlBulkInvBean(alInvResultBean);
		obj.addObject("printBulkPhcInvoiceList", printResultBean);

		return obj;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody SafeenPHCInvoiceResultBean sendMail(@RequestParam("phcInvoiceNo") String phcInvoiceNo,
			@RequestParam("selectedDropDown") String selectedInvDropDown, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SafeenPHCInvoiceResultBean resultBean = new SafeenPHCInvoiceResultBean();
		resultBean = objPHCInvoiceService.sendMailForPHCInvoice(phcInvoiceNo, userDetails.getCompanyCode(),userDetails.getEmail(),userDetails.getUserId(), selectedInvDropDown );

		return resultBean;
	}
	
	@RequestMapping("/sendBulkMail")
	public @ResponseBody SafeenPHCInvoiceResultBean sendBulkMail(@RequestParam("phcInvoiceNos") String invoiceNo,
			@RequestParam("selectedDropDown") String selectedInvDropDown, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SafeenPHCInvoiceResultBean resultBean = new SafeenPHCInvoiceResultBean();
		String[] phcInvoiceNo = invoiceNo.split(",");
		try{
		for(String invNo : phcInvoiceNo){
			selectedInvDropDown = invNo.split("-")[1];
			resultBean = objPHCInvoiceService.sendMailForPHCInvoice(invNo.split("-")[0], userDetails.getCompanyCode(),userDetails.getEmail(),userDetails.getUserId(), selectedInvDropDown);
		}
		}catch(Exception e){
			e.printStackTrace();
		}

		return resultBean;
	}
	
	
	@RequestMapping("/deleteInvoice")
	public @ResponseBody SafeenPHCInvoiceResultBean deleteInvoice(@RequestParam("phcInvoiceNo") String phcInvoiceNo, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SafeenPHCInvoiceResultBean resultBean = new SafeenPHCInvoiceResultBean();
		boolean flag = objPHCInvoiceService.deleteInvoice(phcInvoiceNo);
		resultBean.setSuccess(flag);
		return resultBean;
	}
	
	@RequestMapping("/filterPhcBil")
	public  SafeenPHCInvoiceResultBean viewPhcPendingList(@RequestParam("blNo") String blNo,@RequestParam("flag") String flag,@RequestParam("bookdtlid") String bookdtlid) throws CustomException {
		SafeenPHCInvoiceResultBean objPhcInvoiceNewResultBean= objPHCInvoiceService.viewPhcPendingList(blNo,Integer.valueOf(flag),bookdtlid);
		return objPhcInvoiceNewResultBean;
	}
	
	
	@RequestMapping("/checkSlotStatus")
	public  SafeenPHCInvoiceResultBean getSlotStaus(@RequestBody String blNo) throws CustomException {
		SafeenPHCInvoiceResultBean objNewResultBean=new SafeenPHCInvoiceResultBean();
		objNewResultBean.setStatus(objPHCInvoiceService.getSlotstatus(blNo));
		return objNewResultBean;
	}
	
	@RequestMapping("/getPayerNewList")
	public @ResponseBody List<SafeenPHCInvoiceBean> getPayerDetails(@RequestBody SafeenPHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<SafeenPHCInvoiceBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.getPayerDetails(objPHCInvoiceBean);
		return lBlList;
	}
	
	@RequestMapping("/getPayerFullList")
	public @ResponseBody List<SelectivityBean> getPayerListBasedOnMlo() throws CustomException {
		List<SelectivityBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.getPayerListDtls();
		return lBlList;
	}
	
	
	@RequestMapping("/activityAndCmpAndService")
	public  SafeenPHCInvoiceResultBean activityAndCmpAndService(@RequestParam(value="voyageId") String voyageId) throws CustomException {
		ArrayList<Object> activityList = new ArrayList<>();
		SafeenPHCInvoiceResultBean resultBean = new SafeenPHCInvoiceResultBean();
		activityList = objPHCInvoiceService.getActivityList(voyageId);
		resultBean.setService(activityList.get(0).toString());
		resultBean.setActivity(activityList.get(1).toString());
		resultBean.setCompany(activityList.get(2).toString());		
		return resultBean;
	}
	
	@RequestMapping("/getVoyageFilter")
	public @ResponseBody List<SafeenPHCInvoiceBean> getVoyageFilter(@RequestParam("vesselCode") String vesselCode) {
		List<SafeenPHCInvoiceBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getVoyageFilerList(vesselCode);

		return lInvoiceNoList;
	}
	
	@RequestMapping("/searchPHCInvoiceDtl")
	public @ResponseBody SafeenPHCInvoiceResultBean searchportDtl(@RequestBody SafeenPHCInvoiceBean objPHCInvoiceNewBean) throws Exception {
		SafeenPHCInvoiceResultBean objPHCInvoiceNewResultBean = new SafeenPHCInvoiceResultBean();
		objPHCInvoiceNewResultBean.setSearchList(objPHCInvoiceService.searchportDtl(objPHCInvoiceNewBean));
		objPHCInvoiceNewResultBean.setSuccess(true);
		return objPHCInvoiceNewResultBean;
	}


	@RequestMapping("/ExportExcel")
	public @ResponseBody SafeenPHCInvoiceResultBean getExcelReportExportList(
			@RequestBody SafeenPHCInvoiceBean objPHCInvoiceNewBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		SafeenPHCInvoiceResultBean objPHCInvoiceNewResultBean = new SafeenPHCInvoiceResultBean();

		try {
		
			System.out.println("List Of  fee excel");
			//objPHCInvoiceNewResultBean.setSearchList(objPHCInvoiceService.searchportDtl(objVesselReportBean));

			objPHCInvoiceNewResultBean.setSearchList(objPHCInvoiceService.searchportDtl(objPHCInvoiceNewBean));

			objPHCInvoiceService.excellExport(objPHCInvoiceNewResultBean, objPHCInvoiceNewBean,
					ConfigurationProps.exportFilesPath);

			objPHCInvoiceNewResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3798", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPHCInvoiceNewResultBean;
	}

	@RequestMapping("/getVesselList")
	public @ResponseBody List<CommonUtilityBean> getVesselList() throws CustomException {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = objPHCInvoiceService.getVesselList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getVesselphcList")
	public @ResponseBody List<SafeenPHCInvoiceBean> getVesselphcList() throws CustomException {
		List<SafeenPHCInvoiceBean> vesselphcList = new ArrayList<>();
		try {
			vesselphcList = objPHCInvoiceService.getVesselphcList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselphcList;
	}
	
	
	
	@RequestMapping("/getPortphcList")
	public @ResponseBody List<SafeenPHCInvoiceBean> getPortphcList() throws CustomException {
		List<SafeenPHCInvoiceBean> portphcList = new ArrayList<>();
		try {
			portphcList = objPHCInvoiceService.getPortphcList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portphcList;
	}
}
