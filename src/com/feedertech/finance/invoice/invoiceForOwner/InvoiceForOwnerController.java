package com.feedertech.finance.invoice.invoiceForOwner;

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
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/InvoiceForOwner")
public class InvoiceForOwnerController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceForOwnerController.class);

	@Autowired
	InvoiceForOwnerService InvoiceForOwnerService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody InvoiceForOwnerResultBean getInvoiceForOwnerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		InvoiceForOwnerResultBean objInvoiceForOwnerResultBean = new InvoiceForOwnerResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objInvoiceForOwnerResultBean.setInvoiceList(InvoiceForOwnerService.getInvoiceList(limit, offset, formCode, userId));
		objInvoiceForOwnerResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3499", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objInvoiceForOwnerResultBean;
	}
	
	@RequestMapping("/save")
	public @ResponseBody boolean saveInvoiceForOwner(@RequestBody InvoiceForOwner objInvoiceForOwnerBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = InvoiceForOwnerService.saveInvoiceForOwner(objInvoiceForOwnerBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/getInvoiceView")
	public @ResponseBody PrintInvoiceForOwnerBean getInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
		PrintInvoiceForOwnerBean objInvoiceForOwner = new PrintInvoiceForOwnerBean();
		objInvoiceForOwner = InvoiceForOwnerService.getInvoiceForView(invoiceNo);
		return objInvoiceForOwner;

	}

	@RequestMapping("/print")
	public ModelAndView PrintInvoiceForOwnerBean(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/invoice/invoiceForOwner/printForOwner");
		PrintInvoiceForOwnerBean objInvoiceForOwner = new PrintInvoiceForOwnerBean();
		objInvoiceForOwner = InvoiceForOwnerService.getInvoiceForView(invoiceNo);
		obj.addObject("invoiceList", objInvoiceForOwner);

		return obj;
	}

	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrintGeneralInvoice(@RequestParam("invoiceNos") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/invoice/invoiceForOwner/printForOwnerBulk");
		InvoiceForOwnerResultBean printResultBean =  new InvoiceForOwnerResultBean();
		String[] gInvoiceNo = invoiceNo.split(",");
		List<PrintInvoiceForOwnerBean> alInvResultBean = new ArrayList<PrintInvoiceForOwnerBean>();
		for(String invNo : gInvoiceNo){
			System.out.println("invoiceNo:::::::::::"+invNo);
			PrintInvoiceForOwnerBean objInvoiceForOwner = new PrintInvoiceForOwnerBean();
			objInvoiceForOwner = InvoiceForOwnerService.getInvoiceForView(invNo);	
			alInvResultBean.add(objInvoiceForOwner);
		}
		
		printResultBean.setlBulkInvBean(alInvResultBean);
		obj.addObject("printBulkInvoiceList", printResultBean);

		return obj;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody boolean sendMail(@RequestParam("invoiceNo") String invoiceNo, HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		InvoiceForOwnerResultBean objInvoiceForOwnerResultBean = new InvoiceForOwnerResultBean();
		PrintInvoiceForOwnerBean objInvoiceForOwner = new PrintInvoiceForOwnerBean();
		objInvoiceForOwner = InvoiceForOwnerService.getInvoiceForView(invoiceNo);
		objInvoiceForOwnerResultBean.setPrintInvoice(objInvoiceForOwner);

		// get user mail
		BunkerRateEmployeeBean objEmployeeBean = InvoiceForOwnerService.getUserMail(userDetails.getUserId());

		// get payer email
		String userMailId = objEmployeeBean.getEmployeeEmailId();
		String sPayerMailId = InvoiceForOwnerService.getPayerMail(objInvoiceForOwner.getMloCode());
		String path = ConfigurationProps.exportFilesPath; 
		String[] toEmailIds =  null; 
		email.setSubject("Invoice NO:" + invoiceNo);

		if (!sPayerMailId.isEmpty()) {
			sPayerMailId = sPayerMailId + "," + userMailId;
			String id = new String(userMailId);
			int index = id.indexOf('@');
			String ext = id.substring(index + 1);
			System.out.println(ext);
			if (!ext.equalsIgnoreCase("simatech.com")) {
				userMailId = "appsupport@marsaocean.com";
			}

			toEmailIds = sPayerMailId.split(",");
			//email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(toEmailIds);
		}
		
		
		StringBuffer sb = new StringBuffer();


		sb.append("Dear " + CommonUtil.returnEmptyForNull(objInvoiceForOwner.getMloName()) + "\n\n");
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

		// email.setBodyText("Please find the attachment for Invoice details");

		// method to generate PDF and send mail
		String sFilePath = InvoiceForOwnerService.generatePDF(email, objInvoiceForOwner, request,response,path);
		try {

			//MailUtility.sendMail(email, sFilePath);
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
		}

		return isSuccess;
	}
	
}