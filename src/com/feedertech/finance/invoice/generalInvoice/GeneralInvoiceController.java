package com.feedertech.finance.invoice.generalInvoice;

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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceDAO;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Controller
@RequestMapping(value = "app/generalinvoice")
public class GeneralInvoiceController {
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	//private final static Logger LOGGER = LoggerFactory.getLogger(GeneralInvoiceController.class);

	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;
	
	@Autowired
	private InvoiceService invoiceService;
	
	@Autowired
	InvoiceDAO invoicedao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody GeneralInvoiceResultBean getGeneralInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objGeneralInvoiceResultBean.setlGeneralInvoiceList(objGeneralInvoiceService.getGeneralInvoiceList(limit, offset, formCode, userId));
		
		objGeneralInvoiceResultBean.setPayerList(objGeneralInvoiceService.getpayerList());
		objGeneralInvoiceResultBean.setSuccess(true);
		return objGeneralInvoiceResultBean;
	}
	
	
	
	@RequestMapping("/eInvoiceList")
	public @ResponseBody GeneralInvoiceResultBean getEInvoiceList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset, @RequestParam("formCode") String formCode) throws Exception {
		GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objGeneralInvoiceResultBean.setlEInvoiceList(objGeneralInvoiceService.getEInvoiceList(limit, offset, formCode, userId));
			objGeneralInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objGeneralInvoiceResultBean;
	}
	
	
	@RequestMapping("/getGIListAll")
	public @ResponseBody GeneralInvoiceResultBean getGeneralInvoiceListAll(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objGeneralInvoiceResultBean.setlGeneralInvoiceList(objGeneralInvoiceService.getGeneralInvoiceListAll(limit, offset, formCode, userId));
		
		objGeneralInvoiceResultBean.setPayerList(objGeneralInvoiceService.getpayerList());
		objGeneralInvoiceResultBean.setSuccess(true);
		return objGeneralInvoiceResultBean;
	}

	@RequestMapping("/getMloList")
	public @ResponseBody List<GeneralInvoiceBean> getMloMaster(@RequestParam("CustomerCode") String sCustomerCode,@RequestParam("pol") String sPol) throws CustomException {
		List<GeneralInvoiceBean> lMLOList = new ArrayList<>();

		try {
			lMLOList = objGeneralInvoiceService.getMloMaster(sCustomerCode,sPol);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		
		return lMLOList;
	}
	
	@RequestMapping("/getMloListNew")
	public @ResponseBody List<GeneralInvoiceBean> getMloListNew(@RequestParam("CustomerCode") String sCustomerCode,@RequestParam("pol") String sPol) throws CustomException {
		List<GeneralInvoiceBean> lMLOList = new ArrayList<>();

		try {
			lMLOList = objGeneralInvoiceService.getMloListNew(sCustomerCode,sPol);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		
		return lMLOList;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<GeneralInvoiceBean> getCompanyList() throws CustomException {
		List<GeneralInvoiceBean> lCompanyList = new ArrayList<>();

		try {
			lCompanyList = objGeneralInvoiceService.getCompanyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/getCompanyCurrency")
	public @ResponseBody GeneralInvoiceBean getCompanyCurrency(@RequestParam("CompanyCode") String sCompanyCode) throws CustomException {
		String sCompanyCurrency = "";
		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
		try {
			sCompanyCurrency = objGeneralInvoiceService.getCompanyCurrency(sCompanyCode);
			objGeneralInvoiceBean.setCurrencyCode(sCompanyCurrency);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}

	@RequestMapping("/getCustomerList")
	public @ResponseBody List<GeneralInvoiceBean> getCustomerList() throws CustomException {
		List<GeneralInvoiceBean> lCustomerList = new ArrayList<>();

		try {
			lCustomerList = objGeneralInvoiceService.getCustomerList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}
	
	@RequestMapping("/getQuotationList") 
	public @ResponseBody List<GeneralInvoiceBean> getQuotationList(@RequestParam("customerName") String customerName, @RequestParam("pol") String sPol,@RequestParam("pod") String sPod) throws CustomException {
		List<GeneralInvoiceBean> lQuotationList = new ArrayList<>();
		try {
			lQuotationList = objGeneralInvoiceService.getQuotationList(customerName,sPol,sPod);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lQuotationList;
	}

	@RequestMapping("/getCustomerListByVoyage")
	public @ResponseBody List<GeneralInvoiceBean> getCustomerListByVoyage(@RequestParam("VoyageCode") String VoyageCode) throws CustomException {
		List<GeneralInvoiceBean> lCustomerList = new ArrayList<>();

		try {
			lCustomerList = objGeneralInvoiceService.getCustomerListByVoyage(VoyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}
	@RequestMapping("/getVesselList")
	public @ResponseBody List<GeneralInvoiceBean> getVesselList() throws CustomException {
		List<GeneralInvoiceBean> lVoyageVesselList = new ArrayList<>();

		try {
			lVoyageVesselList = objGeneralInvoiceService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageVesselList;
	}
	
	@RequestMapping("/getVesselListFilter")
	public @ResponseBody List<GeneralInvoiceBean> getVesselListFilter(@RequestParam("companyCode") String companyCode) throws CustomException {
		List<GeneralInvoiceBean> lVoyageVesselList = new ArrayList<>();

		try {
			lVoyageVesselList = objGeneralInvoiceService.getVesselListFilter(companyCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageVesselList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<GeneralInvoiceBean> getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List<GeneralInvoiceBean> lVoyageVesselList = new ArrayList<>();

		try {
			lVoyageVesselList = objGeneralInvoiceService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageVesselList;
	}

	
	@RequestMapping("/getSailingDate")
	public @ResponseBody GeneralInvoiceBean getSailingDate(@RequestParam("voyageCode") String sVoyageCode,@RequestParam("pol") String sPol,@RequestParam("customer") String sCustomer) throws CustomException {
		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
		String sSailingDate ="";
		try {
			sSailingDate = objGeneralInvoiceService.getSailingDate(sVoyageCode,sPol,sCustomer);
			objGeneralInvoiceBean.setSailingDate(sSailingDate);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}
	
	@RequestMapping("/getSailingDateByBl")
	public @ResponseBody GeneralInvoiceBean getSailingDateByBl(@RequestParam("bl") String bl) throws CustomException {
		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
		String sSailingDate ="";
		try {
			sSailingDate = objGeneralInvoiceService.getSailingDateByBl(bl);
			objGeneralInvoiceBean.setSailingDate(sSailingDate);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}
	
	@RequestMapping("/getBlList")
	public @ResponseBody List<GeneralInvoiceBean> getBlList(@RequestParam("voyageCode") String sVoyageCode,@RequestParam("pol") String sPol,@RequestParam("customer") String sCustomer) throws CustomException {
		List<GeneralInvoiceBean> lBlList = new ArrayList<>();

		try {
			lBlList = objGeneralInvoiceService.getBlList(sVoyageCode,sPol,sCustomer);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBlList;
	}

	@RequestMapping("/getportList")
	public @ResponseBody List<GeneralInvoiceBean> getportList(@RequestParam("voyageCode") String sVoyageCode) throws CustomException {
		List<GeneralInvoiceBean> lPortList = new ArrayList<>();

		try {
			lPortList = objGeneralInvoiceService.getportList(sVoyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getAccountHeadList")
	public @ResponseBody List<GeneralInvoiceBean> getAccountHeadList() throws CustomException {
		List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();

		try {
			lAccountHeadList = objGeneralInvoiceService.getAccountHeadList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAccountHeadList;
	}
	
	@RequestMapping("/getAccountHeadListFilter")
	public @ResponseBody List<GeneralInvoiceBean> getAccountHeadListFilter() throws CustomException {
		List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();

		try {
			lAccountHeadList = objGeneralInvoiceService.getAccountHeadListFilter();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAccountHeadList;
	}

	@RequestMapping("/save")
	public @ResponseBody GeneralInvoiceResultBean saveGeneralInvoice(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
		GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
		try {
			resultBean = objGeneralInvoiceService.saveGeneralInvoice(objGeneralInvoiceBean, userDetails.getUserId(),"M");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	
	

	@RequestMapping("/saveAutoGI")
	public @ResponseBody GeneralInvoiceResultBean saveAutoGeneralInvoice(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
		GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
		try {
			resultBean = objGeneralInvoiceService.saveAutoGeneralInvoice(objGeneralInvoiceBean, userDetails.getUserId(),"M");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/saveAutoGIFinal")
	public @ResponseBody GeneralInvoiceResultBean saveAutoGIFinal(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
		GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
		try {
			resultBean = objGeneralInvoiceService.saveAutoGIFinal(objGeneralInvoiceBean, userDetails.getUserId(),"M");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/savepreview")
	public @ResponseBody GeneralInvoiceResultBean saveGeneralInvoicePreview(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
		GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
		try {
			resultBean = objGeneralInvoiceService.saveGeneralInvoicePreview(objGeneralInvoiceBean, userDetails.getUserId(),"M");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/checkDupInvoice")
	public @ResponseBody GeneralInvoiceResultBean checkDuplicateInvoice(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		
		GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
		try {
			resultBean = objGeneralInvoiceService.checkDuplicateInvoice(objGeneralInvoiceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

	@RequestMapping("/vatAccount")
	public @ResponseBody GeneralInvoiceResultBean getVatAccountGeneralInvoice(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		
		GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
		try {
			resultBean = objGeneralInvoiceService.getVatAccountGeneralInvoice(objGeneralInvoiceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	

	@RequestMapping("/edit")
	public @ResponseBody GeneralInvoiceBean edit(@RequestParam("generalInvoiceNo") String generalInvoiceNo) throws CustomException {

		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.edit(generalInvoiceNo);
		return objGeneralInvoiceBean;

	}

	@RequestMapping("/fetchDetailList")
	public @ResponseBody GeneralInvoiceBean fetchDetailList(@RequestParam("bl") String sBlno) throws CustomException {

		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.fetchDetailList(sBlno);
		return objGeneralInvoiceBean;

	}
	
	@RequestMapping("/update")
	public @ResponseBody boolean updateGeneralInvoice(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
		try {
			isSuccess = objGeneralInvoiceService.updateGeneralInvoice(objGeneralInvoiceBean,userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteGiData(@RequestParam("invoiceNo") String generalInvoiceNo) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objGeneralInvoiceService.deleteGiData(generalInvoiceNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getGeneralInvoiceView")
	public @ResponseBody PrintGeneralInvoiceBean getGeneralInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {

		PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoiceNo);
		return objGeneralInvoiceBean;

	}

	@RequestMapping("/print")
	//public @ResponseBody CoprarEdiResultBean getScheduleVoyageList(@RequestParam("voyage") String voyage,@RequestParam("pol") String pol, HttpServletRequest request) throws Exception {

	public ModelAndView printGeneralInvoice(@RequestParam("invoiceNo") String invoiceNo, @RequestParam("chkvoyage") boolean chkvoyage) throws Exception {
		ModelAndView obj = null;
		boolean ccgService = false;
		boolean sigi = false;
		boolean hapGroupInvoice = false;
		try {
			hapGroupInvoice = objGeneralInvoiceService.checkHAPGroupInvoice(invoiceNo);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (hapGroupInvoice) {
				obj = new ModelAndView("finance/transaction/print/printGeneralInvoiceHAPBoth");
				String payerForIndiaBankDetails = objGeneralInvoiceService.checkPayerForIndiaBankDetails(invoiceNo);
				PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
				BillOfLaddingBean newbean = new BillOfLaddingBean();

				objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForViewHAP(invoiceNo);
				objGeneralInvoiceBean.setIssuerProfile(objGeneralInvoiceService.getGeneralInvoiceIssuerProfile(invoiceNo, false));
				newbean = objGeneralInvoiceService.printBLGI(invoiceNo, "BL");
				ccgService = objGeneralInvoiceService.checkCCGService(invoiceNo);
				sigi = objGeneralInvoiceService.sigiService(invoiceNo);

				newbean.setChkvoyage(chkvoyage);

				// obj.addObject("setEditData", newbean);
				obj.addObject("setEditData", newbean);
				obj.addObject("ccgServiceCheck", ccgService);
				obj.addObject("sigiinvoice", sigi);
				obj.addObject("generalInvoiceList", objGeneralInvoiceBean);
				obj.addObject("payerIndia", payerForIndiaBankDetails);
				obj.addObject("Email", userDetails.getEmail());
			} else {
				obj = new ModelAndView("finance/transaction/print/printGeneralInvoiceBoth");
				String payerForIndiaBankDetails = objGeneralInvoiceService.checkPayerForIndiaBankDetails(invoiceNo);
				PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
				BillOfLaddingBean newbean = new BillOfLaddingBean();

				objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoiceNo);
				objGeneralInvoiceBean.setIssuerProfile(objGeneralInvoiceService.getGeneralInvoiceIssuerProfile(invoiceNo, false));
				newbean = objGeneralInvoiceService.printBLGI(invoiceNo, "BL");
				ccgService = objGeneralInvoiceService.checkCCGService(invoiceNo);
				sigi = objGeneralInvoiceService.sigiService(invoiceNo);

				newbean.setChkvoyage(chkvoyage);

				// obj.addObject("setEditData", newbean);
				obj.addObject("setEditData", newbean);
				obj.addObject("ccgServiceCheck", ccgService);
				obj.addObject("sigiinvoice", sigi);
				obj.addObject("generalInvoiceList", objGeneralInvoiceBean);
				obj.addObject("payerIndia", payerForIndiaBankDetails);
				obj.addObject("Email", userDetails.getEmail());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return obj;
	}
	
	@RequestMapping("/printPreview")
	public ModelAndView printGeneralInvoicePreview(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		boolean ccgService = false;
		boolean sigi = false;

		obj = new ModelAndView("finance/transaction/print/printPreviewGeneralInvoiceBoth");
		String payerForIndiaBankDetails = objGeneralInvoiceService.checkPayerForIndiaBankDetailsPreview(invoiceNo);
		PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
		BillOfLaddingBean newbean = new BillOfLaddingBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForViewPreview(invoiceNo);
		objGeneralInvoiceBean.setIssuerProfile(objGeneralInvoiceService.getGeneralInvoiceIssuerProfile(invoiceNo, true));
		newbean=objGeneralInvoiceService.printBLGIPreview(invoiceNo, "BL");
		ccgService = objGeneralInvoiceService.checkCCGServiceDraft(invoiceNo);
		sigi = objGeneralInvoiceService.sigiService(invoiceNo);

		
		obj.addObject("setEditData", newbean);
		obj.addObject("ccgServiceCheck", ccgService);
        obj.addObject("sigiinvoice",sigi);
		obj.addObject("generalInvoiceList", objGeneralInvoiceBean);
		obj.addObject("payerIndia", payerForIndiaBankDetails);


		return obj;
	}

	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrintGeneralInvoice(@RequestParam("invoiceNos") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printGeneralInvoiceBulk");
		GeneralInvoiceResultBean printResultBean =  new GeneralInvoiceResultBean();
		String[] gInvoiceNo = invoiceNo.split(",");
		List<PrintGeneralInvoiceBean> alInvResultBean = new ArrayList<>();
		for(String invNo : gInvoiceNo){
			System.out.println("invoiceNo:::::::::::"+invNo);
			PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
			objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invNo);
			objGeneralInvoiceBean.setIssuerProfile(objGeneralInvoiceService.getGeneralInvoiceIssuerProfile(invNo, false));
			alInvResultBean.add(objGeneralInvoiceBean);
		}
		
		printResultBean.setlBulkInvBean(alInvResultBean);
		obj.addObject("printBulkGenInvoiceList", printResultBean);

		return obj;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody boolean sendMail(@RequestParam("invoiceNo") String invoiceNo,@RequestParam("chkvoyage") boolean chkvoyage,HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		boolean isSuccess = false;  
		boolean hapGroupInvoice = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
		Email email = new Email();  
		GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();  
		PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();  
		
		hapGroupInvoice = objGeneralInvoiceService.checkHAPGroupInvoice(invoiceNo);
		if (hapGroupInvoice) {
			objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForViewHAP(invoiceNo);
		} else {
			objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoiceNo);  
		}		
		
		objGeneralInvoiceResultBean.setPrintGLInvoice(objGeneralInvoiceBean);  
		// get user mail  
		BunkerRateEmployeeBean objEmployeeBean = objGeneralInvoiceService.getUserMail(userDetails.getUserId());  
		// get payer email  
		String userMailId = objEmployeeBean.getEmployeeEmailId();   
		String sPayerMailId = objGeneralInvoiceService.getPayerMail(objGeneralInvoiceBean.getMloCode());     
		
	    String path = ConfigurationProps.exportFilesPath; 
	     
		String[] toEmailIds =  null;   
		
		////////<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< Included on 11-03-2025 with respect to Sherry's request on chat >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>////////
		if(objGeneralInvoiceBean.getSubject().contains("DF") || objGeneralInvoiceBean.getQuotationNumber().startsWith("DF") || objGeneralInvoiceBean.getDfRelated().equalsIgnoreCase("Y")) {
			email.setSubject("Dead Freight Invoice NO:" + invoiceNo);
		}else {
		email.setSubject("Invoice NO:" + invoiceNo);
		}
		
		
		if (!sPayerMailId.isEmpty()) {
			if(objGeneralInvoiceBean.getCustomerCode().equals("C00843") && objGeneralInvoiceBean.getDfRelated().equals("Y") ){
				sPayerMailId = userMailId+",appsupport@marsaocean.com";
			}else{
				sPayerMailId = sPayerMailId + "," + userMailId+"";
			}
			
			if(userDetails.getUserId().equals("M001")){
				sPayerMailId = sPayerMailId + ",appsupport@marsaocean.com";
				
			}
			
			
			
			String id = new String(userMailId);
			int index = id.indexOf('@');
			String ext = id.substring(index + 1);
			System.out.println(ext);
 		
		if (!ext.equalsIgnoreCase("@paragondynamics.in"))
			userMailId = "appsupport@marsaocean.com";
		
		else{
 			userMailId = "appsupport@marsaocean.com";
		}
			
			
		toEmailIds = sPayerMailId.split(",");
			
		
 		email.setFromEmailAddress(userMailId);
 		email.setToEmailAddress(toEmailIds);
		}
		
		
		StringBuffer sb = new StringBuffer();


		sb.append("Dear " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()) + "\n\n");
		sb.append("Please find the attachment for Invoice details:\n\n");
		if(objGeneralInvoiceBean.getCustomerName().startsWith("EVERGREEN")){
			 sb.append("Vessel :" +objGeneralInvoiceBean.getVesselName()+ "\n");
			 sb.append("Voyage :" +objGeneralInvoiceBean.getVoyage()+ "\n");
			 sb.append("Amount :" +objGeneralInvoiceBean.getTotalBCamount()+ "\n\n");
		 }

		sb.append("Best Regards" + "\n\n");

		sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n\n"
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
		sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n\n");
		sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n\n");
		sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\n\nF: "
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "\n\nEmail: "
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

		email.setBodyText(sb.toString());

		// email.setBodyText("Please find the attachment for Invoice details");

		// method to generate PDF and send mail
	//	String filename = objGeneralInvoiceService.getGeneralInvoiceForViewMail(invoiceNo);

	//	String filepath = ConfigurationProps.quotationFilesPath+"/"+invoiceNo +"/"+filename;
		List <String> files = new ArrayList<>();

		  String sFilePath1="";
		  String sFilePath ="";
			if (hapGroupInvoice) {
				sFilePath = objGeneralInvoiceService.generategeneralinvoiceHAPPDF(  objGeneralInvoiceBean, path,chkvoyage);
			} else {
				sFilePath = objGeneralInvoiceService.generategeneralinvoicePDF(  objGeneralInvoiceBean, path,chkvoyage);  
			}		
			if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y") && (objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0012")  || objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0011"))) {
				 sFilePath1 = objGeneralInvoiceService.generatedcontainerdoc1(  path, path,objGeneralInvoiceBean,objGeneralInvoiceBean.getSlotMsgContainerList());
			} else if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N") && (objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0012")  || objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0011"))) {
				 sFilePath1 = objGeneralInvoiceService.generatedcontainerdoc1(  path, path,objGeneralInvoiceBean,objGeneralInvoiceBean.getStackUsageContList());

			}
			
		  if(sFilePath!=null ){
		   files.add(sFilePath);
		  }
		  String smfilepathdoc = "";
		  try{
		  QuotationFileBean bean=new QuotationFileBean();
	    	String filepathdoc = ConfigurationProps.quotationFilesPath +"/"+invoiceNo;
			  File folder = new File(filepathdoc);
			  smfilepathdoc = filepathdoc;
			  File[] listfiles= folder.listFiles();
			  String filePath="";
			  int i=0;
			  if(folder.listFiles()!=null){ 
				
			  for (File fileEntry : folder.listFiles()) {
		        	
			        if (fileEntry.isDirectory()) {
			           
			        } else {
		        		filePath = listfiles[i].toString();
                        files.add(filePath);
			       
			        }
			     
			        i++;
			    }
			  

			  }              
			 files.add(sFilePath1);

		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  int mailseq = 0;
		try {
			int seq = invoiceService.insertMailSentDetails(invoiceNo, userDetails.getUserId(), smfilepathdoc, userMailId,	sPayerMailId);
			mailseq = seq;
			MailUtility.sendMailMultipleAttachments(email, files);
			
			if (seq != 0) {
				invoicedao.updateMailSentDetails(seq);
			}
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
			invoicedao.updateMailSentErrorDetails(mailseq, "Mail not sent");
			return isSuccess;
		}

		return isSuccess;
	}



	
	@RequestMapping("/toVerify")
	public @ResponseBody boolean toVerify(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws Exception {
		boolean toVerify = false;
		try {
			toVerify = objGeneralInvoiceService.toVerify(objGeneralInvoiceBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return toVerify;
	}
	@RequestMapping("/checkblalreadyexist")
	public @ResponseBody GeneralInvoiceBean checkblalreadyexist(@RequestParam("bl") String sBlno) throws CustomException {

		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.checkblalreadyexist(sBlno);
		return objGeneralInvoiceBean;

	}
	@RequestMapping("/saveMiscInvoice")
	public @ResponseBody GeneralInvoiceResultBean saveMiscInvoice(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		
		GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
		try {
			resultBean = objGeneralInvoiceService.saveMiscInvoice(objGeneralInvoiceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/MiscInvoicelist")
	public @ResponseBody GeneralInvoiceResultBean MiscInvoicelist(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objGeneralInvoiceResultBean.setlGeneralInvoiceList(objGeneralInvoiceService.MiscInvoicelist(limit, offset, formCode, userId));
		objGeneralInvoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3557", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objGeneralInvoiceResultBean;
	}
	
	@RequestMapping("/printMiscInvoice")
	public ModelAndView printMiscInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printMiscInvoice");
		String payerForIndiaBankDetails = objGeneralInvoiceService.checkMISCPayerForIndiaBankDetails(invoiceNo);
		PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
		objGeneralInvoiceBean = objGeneralInvoiceService.MiscInvoiceForView(invoiceNo);
		
		obj.addObject("generalInvoiceList", objGeneralInvoiceBean);
		obj.addObject("payerIndia", payerForIndiaBankDetails);

		return obj;
	}
	
	@RequestMapping("/MiscInvoiceView")
	public @ResponseBody PrintGeneralInvoiceBean MiscInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {

		PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.MiscInvoiceForView(invoiceNo);
		return objGeneralInvoiceBean;

	}
	
	@RequestMapping("/editMiscInvoice")
	public @ResponseBody GeneralInvoiceBean editMiscInvoice(@RequestParam("generalInvoiceNo") String generalInvoiceNo) throws CustomException {

		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.editMiscInvoice(generalInvoiceNo);
		return objGeneralInvoiceBean;

	}
	
	@RequestMapping("/updateMiscInvoice")
	public @ResponseBody boolean updateMiscInvoice(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objGeneralInvoiceService.updateMiscInvoice(objGeneralInvoiceBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/getAccountHeadListRevenue")
	public @ResponseBody List<GeneralInvoiceBean> getAccountHeadListRevenue() throws CustomException {
		List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();

		try {
			lAccountHeadList = objGeneralInvoiceService.getAccountHeadListRevenue();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAccountHeadList;
	}

	@RequestMapping("/getMLOMisc")
	public @ResponseBody List<GeneralInvoiceBean> getMLOMisc() throws CustomException {
		List<GeneralInvoiceBean> lCompanyList = new ArrayList<>();

		try {
			lCompanyList = objGeneralInvoiceService.getMLOMisc();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	@RequestMapping(value = "/searchInvoiceDtl", method = RequestMethod.POST)
	public @ResponseBody GeneralInvoiceResultBean searchInvoiceDtl(@RequestBody GeneralInvoiceBean invoiceBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		GeneralInvoiceResultBean invoiceResultBean = new GeneralInvoiceResultBean();
		invoiceResultBean.setlGeneralInvoiceList(objGeneralInvoiceService.searchInvoiceDtl(invoiceBean,userId));
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}


@RequestMapping(value = "/generateExcelNew", method = RequestMethod.POST)
public @ResponseBody boolean exportExcelNew(@RequestBody GeneralInvoiceBean invoiceBean, HttpServletRequest request, HttpServletResponse response) {
	GeneralInvoiceResultBean invoiceResultBean = new GeneralInvoiceResultBean();

	boolean isSuccess = false;
	try {
		List<GeneralInvoiceBean> generalInvoiceBeanList = new ArrayList<>();
		isSuccess=	excellexportNew(ConfigurationProps.exportFilesPath, invoiceBean);
		//isSuccess = excellexportNew(objGeneralInvoiceService.getInvoiceReport(invoiceBean), ConfigurationProps.exportFilesPath);
		invoiceResultBean.setSuccess(true);

	} catch (Exception e) {
		//LOGGER.error("Error", e);
	}
	return isSuccess;
}

public boolean excellexportNew(String sFilePath, 	GeneralInvoiceBean invoiceBean) {
	try {
		List<GeneralInvoiceBean> generalInvoiceBeanList = objGeneralInvoiceService.getInvoiceReport(invoiceBean);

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
		SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("GENERAL INVOICE");
		excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in
													// memory,

		// HSSFSheet excelSheet = workbook.createSheet("General Ledger");

		// set main header
		setExcelMainHeadergi(excelSheet, my_style);

		// set header
		setExcelHeaderBygi(excelSheet, my_style1);

		/*for (int i = 0; i < 21; i++) {
			excelSheet.autoSizeColumn(i);
		}*/

		// set Data
		setExcelRowsBygi(workbook, excelSheet, generalInvoiceBeanList, my_style1, my_style2, my_style3, my_style4);
		String fileName = null;

		fileName = "GeneralInvoice";

		writeExcelNew(workbook, sFilePath, fileName);

		// export excell
		// String sFileUrl = writeExcelNew(workbook, sFilePath);

	} catch (Exception e) {
	}
	return true;
}

public void setExcelMainHeadergi(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
	Row row = excelSheet.createRow(0);
	excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
	Cell cell = row.createCell(0);
	cell.setCellValue("GENERAL INVOICE");
	cell.setCellStyle(my_style);
}

public void setExcelHeaderBygi(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
	try {

		Row row = excelSheet.createRow(2);
		row.setHeight((short) 350);

		Cell cell0 = row.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("INVOICE NUMBER");
		excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

		Cell cell1 = row.createCell(1);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("INVOICE DATE");
		excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));

		Cell cell2 = row.createCell(2);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("CUSTOMER");
		excelSheet.setColumnWidth(2, (short) ((30 * 15) / ((double) 1 / 20)));

		
		Cell cell3 = row.createCell(3);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("PAYER");
		excelSheet.setColumnWidth(3, (short) ((30 * 15) / ((double) 1 / 20)));

		Cell cell4 = row.createCell(4);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("NARRATION");
		excelSheet.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));

		Cell cell5 = row.createCell(5);
		cell5.setCellStyle(my_style1);
		cell5.setCellValue("BL Rel");
		excelSheet.setColumnWidth(5, (short) ((30 * 10) / ((double) 1 / 20)));

		Cell cell6 = row.createCell(6);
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

		
	} catch (Exception e) {
		e.printStackTrace();
	}
}

public void setExcelRowsBygi(SXSSFWorkbook workbook, SXSSFSheet excelSheet, List<GeneralInvoiceBean> lpinregInvoicesList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
		XSSFCellStyle my_style3, XSSFCellStyle my_style4) {
	int record = 3, sno = 1;
	try {

		for (GeneralInvoiceBean generalInvoiceBean : lpinregInvoicesList) {
			Row row = excelSheet.createRow(record++);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue((generalInvoiceBean.getInvoiceNo()));

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue((generalInvoiceBean.getInvoiceDate()));

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue(generalInvoiceBean.getCustomerName());

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue(generalInvoiceBean.getMloName());

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue(generalInvoiceBean.getSubject());

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue(generalInvoiceBean.getBlRelated());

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

			
		}

	} catch (Exception e) {
		e.printStackTrace();
	}
}

private void writeExcelNew(SXSSFWorkbook myWorkBook, String path, String filePathName) {
	String fileName = null;

	if (!filePathName.equals("GeneralInvoice")) {
		fileName = path + "/" + "GeneralInvoice.xlsx";
	} else {
		fileName = path + "/GeneralInvoice.xlsx";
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

@RequestMapping("/getAccountHeadListGL")
public @ResponseBody List<GeneralInvoiceBean> getAccountHeadListGL() throws CustomException {
	List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();

	try {
		lAccountHeadList = objGeneralInvoiceService.getAccountHeadListGL();

	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return lAccountHeadList;
}

@RequestMapping("/getDFBlList")
public @ResponseBody GeneralInvoiceBean getDFBlList(@RequestParam("VoyageCode") String VoyageCode,@RequestParam("customer") String customer,@RequestParam("subslot") String subslot) throws CustomException {
	GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();

	try {
		objGeneralInvoiceBean = objGeneralInvoiceService.getDFBlList(VoyageCode,customer , subslot);

	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return objGeneralInvoiceBean;
}

@RequestMapping("/getDFBlListByInvoiceNo")
public @ResponseBody GeneralInvoiceBean getDFBlListByInvoiceNo(@RequestParam("InvoiceNo") String InvoiceNo) throws CustomException {
	GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();

	try {
		objGeneralInvoiceBean = objGeneralInvoiceService.getDFBlListByInvoiceNo(InvoiceNo);

	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return objGeneralInvoiceBean;
}

@RequestMapping("/getSelectedDFBlListByInvoiceNo")
public @ResponseBody GeneralInvoiceBean getSelectedDFBlListByInvoiceNo(@RequestParam("InvoiceNo") String InvoiceNo) throws CustomException {
	GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();

	try {
		objGeneralInvoiceBean = objGeneralInvoiceService.getSelectedDFBlListByInvoiceNo(InvoiceNo);

	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return objGeneralInvoiceBean;
}

@RequestMapping("/AllocateDfBL")
public @ResponseBody GeneralInvoiceResultBean allocateDfBL(@RequestBody GeneralInvoiceBean objGeneralInvoiceBean) throws CustomException {
	
	GeneralInvoiceResultBean resultBean=new GeneralInvoiceResultBean();
	try {
		resultBean = objGeneralInvoiceService.allocateDfBL(objGeneralInvoiceBean);
		resultBean.setSuccess(true);
	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return resultBean;
}

@RequestMapping("/checkMalaysianService")
public @ResponseBody boolean checkMalaysianService(@RequestParam("serviceCode") String serviceCode) throws CustomException {
	boolean isSuccess = false;
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
	try {
		isSuccess = objGeneralInvoiceService.checkMalaysianService(serviceCode,userDetails.getUserId());
	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return isSuccess;
}

@RequestMapping("/getWorkOrderNo")
public @ResponseBody GeneralInvoiceBean getWorkOrderNo(@RequestParam("blNo") String blNo) throws CustomException {
	String workOrderNo = "";
	GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
	try {
		workOrderNo = objGeneralInvoiceService.getWorkOrderNo(blNo);
		objGeneralInvoiceBean.setWorkOrderCode(workOrderNo);
	} catch (Exception e) {
		//LOGGER.error("Error", e);
		throw new CustomException();
	}

	return objGeneralInvoiceBean;
}

@RequestMapping("/getdraftlist")
public @ResponseBody GeneralInvoiceResultBean getGeneralInvoiceDraftList() throws Exception {
	GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();
	try {
	objGeneralInvoiceResultBean.setlGeneralInvoiceList(objGeneralInvoiceService.getGeneralInvoiceDraftList());
	objGeneralInvoiceResultBean.setSuccess(true);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return objGeneralInvoiceResultBean;
}


@RequestMapping("/getdraftfilerlist")
public @ResponseBody GeneralInvoiceResultBean getdraftfilterlist(@RequestParam ("type") String type) throws Exception {
	GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();
	try {
	objGeneralInvoiceResultBean.setlGeneralInvoiceList(objGeneralInvoiceService.getdraftfilterlist(type));
	objGeneralInvoiceResultBean.setSuccess(true);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return objGeneralInvoiceResultBean;
}

@RequestMapping("/getdraftView") 
public @ResponseBody GeneralInvoiceBean getdraftView(@RequestParam ("draft") String draftno) throws Exception {
	GeneralInvoiceBean objBean = new GeneralInvoiceBean();
	try {
		objBean = objGeneralInvoiceService.getdraftView(draftno);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return objBean;
}

@RequestMapping("/saveDraft")
public @ResponseBody GeneralInvoiceResultBean saveDraft(@RequestBody GeneralInvoiceBean objBean) throws Exception {
	GeneralInvoiceResultBean rBean = new GeneralInvoiceResultBean();
	try {
		rBean = objGeneralInvoiceService.saveDraft(objBean);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rBean;
}


@RequestMapping("/submitinvoice")
public @ResponseBody GeneralInvoiceResultBean submitEInvoice(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
	GeneralInvoiceResultBean bean = new GeneralInvoiceResultBean();
	try {
		bean = objGeneralInvoiceService.submitEInvoice(invoiceNo);
	} catch (Exception e) {
		e.printStackTrace();
	}

	return bean;
}

@RequestMapping("/submitinvoiceProd")
public @ResponseBody GeneralInvoiceResultBean submitinvoiceProd(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
	GeneralInvoiceResultBean bean = new GeneralInvoiceResultBean();
	try {
		bean = objGeneralInvoiceService.submitinvoiceProd(invoiceNo);
	} catch (Exception e) {
		e.printStackTrace();
	}

	return bean;
}

@RequestMapping("/cancelInvoice")
public @ResponseBody GeneralInvoiceResultBean cancelInvoice(@RequestParam("uuid") String uuid) throws CustomException {
	GeneralInvoiceResultBean bean = new GeneralInvoiceResultBean();
	try {
		bean = objGeneralInvoiceService.cancelInvoice(uuid);
	} catch (Exception e) {
		e.printStackTrace();
	}

	return bean;
}


@RequestMapping("/cancelInvoiceProd")
public @ResponseBody GeneralInvoiceResultBean cancelInvoiceProd(@RequestParam("uuid") String uuid) throws CustomException {
	GeneralInvoiceResultBean bean = new GeneralInvoiceResultBean();
	try {
		bean = objGeneralInvoiceService.cancelInvoiceProd(uuid);
	} catch (Exception e) {
		e.printStackTrace();
	}

	return bean;
}

}