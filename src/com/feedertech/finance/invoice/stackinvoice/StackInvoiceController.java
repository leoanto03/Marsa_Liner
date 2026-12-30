package com.feedertech.finance.invoice.stackinvoice;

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
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/stackinvoice")
public class StackInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(StackInvoiceController.class);

	@Autowired
	StackInvoiceService objGeneralInvoiceService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/search")
	public @ResponseBody StackInvoiceResultBean getSearch(@RequestBody StackInvoiceBean bean) throws Exception {
		StackInvoiceResultBean objGeneralInvoiceResultBean = new StackInvoiceResultBean();
		objGeneralInvoiceResultBean.setlStackInvoiceBean(objGeneralInvoiceService.getPendingInvoiceList(bean));
		objGeneralInvoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3469", "", "SEARCH");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objGeneralInvoiceResultBean;
	}

	@RequestMapping("/list")
	public @ResponseBody StackInvoiceResultBean getGeneralInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		StackInvoiceResultBean objGeneralInvoiceResultBean = new StackInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objGeneralInvoiceResultBean.setlStackInvoiceBean(objGeneralInvoiceService.getGeneralInvoiceList(limit, offset, formCode, userId));
		objGeneralInvoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3469", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objGeneralInvoiceResultBean;
	}
	
	@RequestMapping("/viewall")
	public @ResponseBody StackInvoiceResultBean getGeneralInvoiceViewList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		StackInvoiceResultBean objGeneralInvoiceResultBean = new StackInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objGeneralInvoiceResultBean.setlStackInvoiceBean(objGeneralInvoiceService.getGeneralInvoiceViewList(limit, offset, formCode, userId));
		objGeneralInvoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3469", "", "VIEW");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objGeneralInvoiceResultBean;
	}
	
	@RequestMapping(value = "/getinvoiceNo" , method = RequestMethod.GET)
	public @ResponseBody StackInvoiceResultBean  getPonumber(@RequestParam("invoiceNo") String pocode)  throws CustomException {
		
		StackInvoiceResultBean  bean = new StackInvoiceResultBean() ;
		try {
			bean.setlBean( objGeneralInvoiceService.getinvoiceNo(pocode));
			
		} catch (Exception e) {
			throw new CustomException();
		}
		return bean;

	}
	
	
	@RequestMapping("/searchlist")
	public @ResponseBody StackInvoiceResultBean getGeneralInvoiceSerachList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		StackInvoiceResultBean objGeneralInvoiceResultBean = new StackInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objGeneralInvoiceResultBean.setlStackInvoiceBean(objGeneralInvoiceService.getGeneralInvoiceSearchList(limit, offset, formCode, userId,invoiceNo));
		objGeneralInvoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3469", "", "FETCH");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objGeneralInvoiceResultBean;
	}

	@RequestMapping("/getMloList")
	public @ResponseBody List<StackInvoiceBean> getMloMaster(@RequestParam("CustomerCode") String sCustomerCode, @RequestParam("pol") String sPol)
			throws CustomException {
		List<StackInvoiceBean> lMLOList = new ArrayList<StackInvoiceBean>();

		try {
			lMLOList = objGeneralInvoiceService.getMloMaster(sCustomerCode, sPol);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lMLOList;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<StackInvoiceBean> getCompanyList() throws CustomException {
		List<StackInvoiceBean> lCompanyList = new ArrayList<>();

		try {
			lCompanyList = objGeneralInvoiceService.getCompanyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/getCompanyCurrency")
	public @ResponseBody StackInvoiceBean getCompanyCurrency(@RequestParam("CompanyCode") String sCompanyCode) throws CustomException {
		String sCompanyCurrency = "";
		StackInvoiceBean objGeneralInvoiceBean = new StackInvoiceBean();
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
	public @ResponseBody List<StackInvoiceBean> getCustomerList() throws CustomException {
		List<StackInvoiceBean> lCustomerList = new ArrayList<StackInvoiceBean>();

		try {
			lCustomerList = objGeneralInvoiceService.getCustomerList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCustomerList;
	}

	@RequestMapping("/getVesselList")
	public @ResponseBody List<StackInvoiceBean> getVesselList() throws CustomException {
		List<StackInvoiceBean> lVoyageVesselList = new ArrayList<StackInvoiceBean>();

		try {
			lVoyageVesselList = objGeneralInvoiceService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageVesselList;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<StackInvoiceBean> getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		List<StackInvoiceBean> lVoyageVesselList = new ArrayList<StackInvoiceBean>();

		try {
			lVoyageVesselList = objGeneralInvoiceService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageVesselList;
	}

	@RequestMapping("/getBlList")
	public @ResponseBody List<StackInvoiceBean> getBlList(@RequestParam("voyageCode") String sVoyageCode, @RequestParam("pol") String sPol,
			@RequestParam("customer") String sCustomer) throws CustomException {
		List<StackInvoiceBean> lBlList = new ArrayList<StackInvoiceBean>();

		try {
			lBlList = objGeneralInvoiceService.getBlList(sVoyageCode, sPol, sCustomer);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBlList;
	}

	@RequestMapping("/getportList")
	public @ResponseBody List<StackInvoiceBean> getportList(@RequestParam("voyageCode") String sVoyageCode) throws CustomException {
		List<StackInvoiceBean> lPortList = new ArrayList<StackInvoiceBean>();

		try {
			lPortList = objGeneralInvoiceService.getportList(sVoyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getAccountHeadList")
	public @ResponseBody List<StackInvoiceBean> getAccountHeadList() throws CustomException {
		List<StackInvoiceBean> lAccountHeadList = new ArrayList<StackInvoiceBean>();

		try {
			lAccountHeadList = objGeneralInvoiceService.getAccountHeadList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAccountHeadList;
	}

	@RequestMapping("/generateInvoice")
	public @ResponseBody StackInvoiceResultBean saveGeneralInvoice(@RequestBody StackInvoiceResultBean obj) throws CustomException {
		boolean isSuccess = false;
		StackInvoiceResultBean bean= new StackInvoiceResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for(StackInvoiceBean objGeneralInvoiceBean:obj.getlStackInvoiceBean()){
				bean = objGeneralInvoiceService.saveGeneralInvoice(objGeneralInvoiceBean,userId,"M");
			}
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return bean;
	}

	@RequestMapping("/edit")
	public @ResponseBody StackInvoiceBean edit(@RequestParam("generalInvoiceNo") String generalInvoiceNo) throws CustomException {

		StackInvoiceBean objGeneralInvoiceBean = new StackInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.edit(generalInvoiceNo);
		return objGeneralInvoiceBean;

	}

	@RequestMapping("/fetchDetailList")
	public @ResponseBody StackInvoiceBean fetchDetailList(@RequestParam("bl") String sBlno) throws CustomException {

		StackInvoiceBean objGeneralInvoiceBean = new StackInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.fetchDetailList(sBlno);
		return objGeneralInvoiceBean;

	}

	@RequestMapping("/getGeneralInvoiceView")
	public @ResponseBody PrintStackInvoiceBean getGeneralInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {

		PrintStackInvoiceBean objGeneralInvoiceBean = new PrintStackInvoiceBean();

		objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoiceNo);
		return objGeneralInvoiceBean;

	}
	@RequestMapping("/reverseInvoice")
	public @ResponseBody StackInvoiceResultBean reverseInvoice(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {

		StackInvoiceResultBean objGeneralInvoiceBean = new StackInvoiceResultBean();

		boolean issuccess = objGeneralInvoiceService.reverseInvoice(invoiceNo);
		objGeneralInvoiceBean.setSuccess(issuccess);
		return objGeneralInvoiceBean;

	}

	@RequestMapping("/print")
	public ModelAndView printGeneralInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printGeneralInvoiceBoth");

		PrintStackInvoiceBean objGeneralInvoiceBean = new PrintStackInvoiceBean();
		objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoiceNo);

		obj.addObject("generalInvoiceList", objGeneralInvoiceBean);

		return obj;
	}

	@RequestMapping("/sendMail")
	public @ResponseBody boolean sendMail(@RequestParam("invoiceNo") String invoiceNo, HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		StackInvoiceResultBean objGeneralInvoiceResultBean = new StackInvoiceResultBean();
		PrintStackInvoiceBean objGeneralInvoiceBean = new PrintStackInvoiceBean();
		objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoiceNo);
		objGeneralInvoiceResultBean.setPrintStackInvoiceBean(objGeneralInvoiceBean);

		// get user mail
		BunkerRateEmployeeBean objEmployeeBean = objGeneralInvoiceService.getUserMail(userDetails.getUserId());

		// get payer email
		String sPayerMailId = objGeneralInvoiceService.getPayerMail(objGeneralInvoiceBean.getMloCode());
		String path = ConfigurationProps.exportFilesPath;
		// email.setFromEmailAddress(objEmployeeBean.getEmployeeEmailId());
		email.setFromEmailAddress("appsupport@marsaocean.com");

		sPayerMailId = sPayerMailId + "," + objEmployeeBean.getEmployeeEmailId();
		String[] toEmailIds = sPayerMailId.split(",");
 		email.setToEmailAddress(toEmailIds);
		email.setSubject("Invoice NO:" + invoiceNo);

		StringBuffer sb = new StringBuffer();

		sb.append("Dear " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()) + "\n\n");
		sb.append("Please find the attachment for Invoice details:\n\n");

		sb.append("Best Regards" + "\n\n");

		sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n\n"
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
		sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n\n");
		sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n\n");
		sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\n\nF: "
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "\n\nEmail: "
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

		email.setBodyText(sb.toString());

 
		// method to generate PDF and send mail
		String sFilePath = objGeneralInvoiceService.generatePDF(email, objGeneralInvoiceBean, path);
		try {

			MailUtility.sendMail(email, sFilePath);
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
		}

		return isSuccess;
	}

}
