package com.feedertech.finance.invoice.phcinvoicenew;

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
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateService;
import com.feedertech.finance.phcinvoice.PHCInvoiceServiceNew;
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
@RequestMapping(value = "app/PHCInvoice")
public class PHCInvoiceNewController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PHCInvoiceNewController.class);

	@Autowired
	private PHCInvoiceNewService objPHCInvoiceService;
	@Autowired
	public InvoiceGenerateService invoiceGenerateService;
	@Autowired
	private PHCInvoiceServiceNew objPhcInvoiceServiceNew;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getVoyage")
	public @ResponseBody List<PHCInvoiceNewBean> getVoyage(@RequestParam("vesselCode") String vesselCode,@RequestParam("basedon") String basedon) {
		List<PHCInvoiceNewBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getVoyageList(vesselCode,basedon);

		return lInvoiceNoList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<CommonUtilityBean> getVoyageList() {
		List<CommonUtilityBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getVoyageAllList();

		return lInvoiceNoList;
	}

	@RequestMapping("/getPort")
	public @ResponseBody List<PHCInvoiceNewBean> getPort(@RequestParam("voyageCode") String voyageCode) {
		List<PHCInvoiceNewBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getPortList(voyageCode);
		
		


		return lInvoiceNoList;
	}

	@RequestMapping("/getcustomer")
	public @ResponseBody List<PHCInvoiceNewBean> getMloList(@RequestBody PHCFilterBean objPHCInvoiceBean) {
		List<PHCInvoiceNewBean> lMloList = new ArrayList<>();
		lMloList = objPHCInvoiceService.getMloList(objPHCInvoiceBean);

		return lMloList;
	}

	@RequestMapping("/getBlList")
	public @ResponseBody List<PHCInvoiceNewBean> getBlList(@RequestBody PHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<PHCInvoiceNewBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.getBlList(objPHCInvoiceBean);
		return lBlList;
	}

	@RequestMapping("/getPayerList")
	public @ResponseBody List<PHCInvoiceNewBean> getPayerList(@RequestBody PHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<PHCInvoiceNewBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.getPayerList(objPHCInvoiceBean);
		return lBlList;
	}

	@RequestMapping("/getFeeDetail")
	public @ResponseBody PHCInvoiceNewBean getFeeDetail(@RequestBody PHCFilterBean objPHCFilterBean) throws CustomException {
		PHCInvoiceNewBean objPHCInvoiceBean = new PHCInvoiceNewBean();
		objPHCInvoiceBean.setPol(objPHCFilterBean.getPol());
		objPHCInvoiceBean.setPod(objPHCFilterBean.getPod());
		objPHCInvoiceBean.setAccountName(objPHCFilterBean.getPayer());
		objPHCInvoiceBean.setBlNo(objPHCFilterBean.getBlNo());

		List<PHCInvoiceNewBean> lBlList = new ArrayList<>();
		objPHCInvoiceBean = objPHCInvoiceService.getFeeRate(objPHCInvoiceBean);
		objPHCInvoiceBean.setSucess(true);
		return objPHCInvoiceBean;
	}

	@RequestMapping("/getPHCExchangeRate")
	public @ResponseBody PHCInvoiceNewBean getPHCExchangeRate(@RequestBody String blNo) throws CustomException {
		PHCInvoiceNewBean objPHCInvoiceBean = new PHCInvoiceNewBean();
		objPHCInvoiceBean.setBlNo(blNo);

		List<PHCInvoiceNewBean> lBlList = new ArrayList<>();
		objPHCInvoiceBean = objPHCInvoiceService.getPHCExchangeRate(objPHCInvoiceBean);
		objPHCInvoiceBean.setSucess(true);
		return objPHCInvoiceBean;
	}
	
	@RequestMapping("/getPHCRate")
	public @ResponseBody PHCInvoiceNewDetailBean getPHCRate(@RequestBody PHCFilterBean objPHCFilterBean) throws CustomException {
		PHCInvoiceNewDetailBean objPHCInvoiceBean = new PHCInvoiceNewDetailBean();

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
	public @ResponseBody List<PHCInvoiceNewBean> getAcctHeadComboList() {
		List<PHCInvoiceNewBean> lAcctHeadList = null;
		lAcctHeadList = objPHCInvoiceService.getAcctHeadComboList();

		return lAcctHeadList;
	}

	@RequestMapping("/getInvoiceNo")
	public @ResponseBody List<PHCInvoiceNewBean> getInvoiceNo(@RequestParam("acctHeadCode") String sAcctHeadCode) {
		List<PHCInvoiceNewBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getInvoiceNoList(sAcctHeadCode);

		return lInvoiceNoList;
	}

	@RequestMapping("/cnlist")
	public @ResponseBody PHCInvoiceNewResultBean getPHCInvoiceHeaderList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("basedon") String basedon) throws CustomException {
		PHCInvoiceNewResultBean objPHCInvoiceResultBean = new PHCInvoiceNewResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPHCInvoiceResultBean.setlPHCInvoiceBean(objPHCInvoiceService.getPHCInvoiceList(limit, offset, formCode, userId,basedon));
			objPHCInvoiceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0259", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		System.out.println(new Date());
		return objPHCInvoiceResultBean;
	}
	
	
	@RequestMapping("/phcfilterlist")
	public @ResponseBody PHCInvoiceNewResultBean getPHCInvoiceHeaderList(@RequestBody PHCFilterBean objPHCInvoiceBean) throws CustomException {
		PHCInvoiceNewResultBean objPHCInvoiceResultBean = new PHCInvoiceNewResultBean();
		try {
			objPHCInvoiceResultBean.setlPHCInvoiceBean(objPHCInvoiceService.getPHCInvoiceListtemp(objPHCInvoiceBean));
			objPHCInvoiceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F0410", "", "Search");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println(new Date());
		return objPHCInvoiceResultBean;
	}

	
	
	@RequestMapping("/save")
	public @ResponseBody PHCInvoiceNewResultBean saveCRData(@RequestBody PHCInvoiceNewBean objPHCInvoiceBean) throws CustomException {
		PHCInvoiceNewResultBean objPHCInvoiceResultBean = new PHCInvoiceNewResultBean();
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
	public @ResponseBody PHCInvoiceNewResultBean saveTEMPData(@RequestBody PHCInvoiceNewBean objPHCInvoiceBean) throws CustomException {
		PHCInvoiceNewResultBean objPHCInvoiceResultBean = new PHCInvoiceNewResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("PHC SAVE saveTEMP");
		try {
			boolean isExist=objPhcInvoiceServiceNew.checkBlExistWthSamePayer(objPHCInvoiceBean.getBlNo(),objPHCInvoiceBean.getAccountName(),objPHCInvoiceBean.getVoyage());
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
	public @ResponseBody PHCInvoiceNewBean getPHCInvoiceforView(@RequestParam("phcinvoiceNo") String phcinvoiceNo) throws CustomException {
		PHCInvoiceNewBean objBean = new PHCInvoiceNewBean();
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
			obj = new ModelAndView("finance/invoice/phcinvoice/printPHCInvoiceBoth");
		} else if (selectedPrintOption.equals("usd")) {
			obj = new ModelAndView("finance/invoice/phcinvoice/printPHCInvoiceUSD");
		} else if (selectedPrintOption.equals("local")) {
			obj = new ModelAndView("finance/invoice/phcinvoice/printPHCInvoiceLocal");
		}
		PHCInvoiceNewBean phcInvoiceBean = new PHCInvoiceNewBean();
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
		obj = new ModelAndView("finance/invoice/phcinvoice/printPHCInvoiceBulk");
		
		PHCInvoiceNewResultBean printResultBean =  new PHCInvoiceNewResultBean();
		String[] phcInvoiceNo = invoiceNo.split(",");
		List<PHCInvoiceNewBean> alInvResultBean = new ArrayList<>();
		for(String invNo : phcInvoiceNo){
			System.out.println("invoiceNo:::::::::::"+invNo);
			PHCInvoiceNewBean phcInvoiceBean = new PHCInvoiceNewBean();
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
	public @ResponseBody PHCInvoiceNewResultBean sendMail(@RequestParam("phcInvoiceNo") String phcInvoiceNo,
			@RequestParam("selectedDropDown") String selectedInvDropDown, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PHCInvoiceNewResultBean resultBean = new PHCInvoiceNewResultBean();
		resultBean = objPHCInvoiceService.sendMailForPHCInvoice(phcInvoiceNo, userDetails.getCompanyCode(),userDetails.getEmail(),userDetails.getUserId(), selectedInvDropDown );

		return resultBean;
	}
	
	@RequestMapping("/sendBulkMail")
	public @ResponseBody PHCInvoiceNewResultBean sendBulkMail(@RequestParam("phcInvoiceNos") String invoiceNo,
			@RequestParam("selectedDropDown") String selectedInvDropDown, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PHCInvoiceNewResultBean resultBean = new PHCInvoiceNewResultBean();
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
	public @ResponseBody PHCInvoiceNewResultBean deleteInvoice(@RequestParam("phcInvoiceNo") String phcInvoiceNo, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PHCInvoiceNewResultBean resultBean = new PHCInvoiceNewResultBean();
		boolean flag = objPHCInvoiceService.deleteInvoice(phcInvoiceNo);
		resultBean.setSuccess(flag);
		return resultBean;
	}
	
	@RequestMapping("/viewPhcPendingList")
	public  List<PendingPhcBean> viewPhcPendingList(@RequestBody PHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<PendingPhcBean> lBlList = new ArrayList<>();
		lBlList = objPHCInvoiceService.viewPhcPendingList(objPHCInvoiceBean);
		return lBlList;
	}
	
	@RequestMapping("/filterPhcBil")
	public  PHCInvoiceNewResultBean viewPhcPendingList(@RequestParam("blNo") String blNo,@RequestParam("flag") String flag,@RequestParam("bookdtlid") String bookdtlid) throws CustomException {
		PHCInvoiceNewResultBean objPhcInvoiceNewResultBean= objPHCInvoiceService.viewPhcPendingList(blNo,Integer.valueOf(flag),bookdtlid);
		return objPhcInvoiceNewResultBean;
	}
	
	
	@RequestMapping("/checkSlotStatus")
	public  PHCInvoiceNewResultBean getSlotStaus(@RequestBody String blNo) throws CustomException {
		PHCInvoiceNewResultBean objNewResultBean=new PHCInvoiceNewResultBean();
		objNewResultBean.setStatus(objPHCInvoiceService.getSlotstatus(blNo));
		return objNewResultBean;
	}
	
	@RequestMapping("/getPayerNewList")
	public @ResponseBody List<PHCInvoiceNewBean> getPayerDetails(@RequestBody PHCFilterBean objPHCInvoiceBean) throws CustomException {
		List<PHCInvoiceNewBean> lBlList = new ArrayList<>();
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
	public  PHCInvoiceNewResultBean activityAndCmpAndService(@RequestParam(value="voyageId") String voyageId) throws CustomException {
		ArrayList<Object> activityList = new ArrayList<>();
		PHCInvoiceNewResultBean resultBean = new PHCInvoiceNewResultBean();
		activityList = invoiceGenerateService.getActivityList(voyageId);
		resultBean.setService(activityList.get(0).toString());
		resultBean.setActivity(activityList.get(1).toString());
		resultBean.setCompany(activityList.get(2).toString());		
		return resultBean;
	}
	
	@RequestMapping("/getVoyageFilter")
	public @ResponseBody List<PHCInvoiceNewBean> getVoyageFilter(@RequestParam("vesselCode") String vesselCode) {
		List<PHCInvoiceNewBean> lInvoiceNoList = null;
		lInvoiceNoList = objPHCInvoiceService.getVoyageFilerList(vesselCode);

		return lInvoiceNoList;
	}
	
	@RequestMapping("/searchPHCInvoiceDtl")
	public @ResponseBody PHCInvoiceNewResultBean searchportDtl(@RequestBody PHCInvoiceNewBean objPHCInvoiceNewBean) throws Exception {
		PHCInvoiceNewResultBean objPHCInvoiceNewResultBean = new PHCInvoiceNewResultBean();
		objPHCInvoiceNewResultBean.setSearchList(objPHCInvoiceService.searchportDtl(objPHCInvoiceNewBean));
		objPHCInvoiceNewResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F0259", "", "SEARCH");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objPHCInvoiceNewResultBean;
	}


	@RequestMapping("/ExportExcel")
	public @ResponseBody PHCInvoiceNewResultBean getExcelReportExportList(
			@RequestBody PHCInvoiceNewBean objPHCInvoiceNewBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		PHCInvoiceNewResultBean objPHCInvoiceNewResultBean = new PHCInvoiceNewResultBean();

		try {
		
			System.out.println("List Of  fee excel");
			//objPHCInvoiceNewResultBean.setSearchList(objPHCInvoiceService.searchportDtl(objVesselReportBean));

			objPHCInvoiceNewResultBean.setSearchList(objPHCInvoiceService.searchportDtl(objPHCInvoiceNewBean));

			objPHCInvoiceService.excellExport(objPHCInvoiceNewResultBean, objPHCInvoiceNewBean,
					ConfigurationProps.exportFilesPath);

			objPHCInvoiceNewResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);

		}
		return objPHCInvoiceNewResultBean;
	}
	
	@RequestMapping("/getVesselphcList")
	public @ResponseBody List<PHCInvoiceNewBean> getVesselphcList() throws CustomException {
		List<PHCInvoiceNewBean> vesselphcList = new ArrayList<>();
		try {
			vesselphcList = objPHCInvoiceService.getVesselphcList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselphcList;
	}
	
	
	
	@RequestMapping("/getPortphcList")
	public @ResponseBody List<PHCInvoiceNewBean> getPortphcList() throws CustomException {
		List<PHCInvoiceNewBean> portphcList = new ArrayList<>();
		try {
			portphcList = objPHCInvoiceService.getPortphcList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portphcList;
	}
}
