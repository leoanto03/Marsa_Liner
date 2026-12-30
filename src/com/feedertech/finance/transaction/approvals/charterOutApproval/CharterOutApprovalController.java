package com.feedertech.finance.transaction.approvals.charterOutApproval;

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
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/CharterOutApproval")
public class CharterOutApprovalController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CharterOutApprovalController.class);

	@Autowired
	CharterOutApprovalService CharterOutApprovalService;
	
	@RequestMapping("/list")
	public @ResponseBody CharterOutApprovalResultBean getInvoiceForOwnerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws Exception {
		CharterOutApprovalResultBean objInvoiceForOwnerResultBean = new CharterOutApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objInvoiceForOwnerResultBean.setInvoiceList(CharterOutApprovalService.getInvoiceList(limit, offset, formCode, userId));
		objInvoiceForOwnerResultBean.setSuccess(true);
		return objInvoiceForOwnerResultBean;
	}
	
	@RequestMapping("/save")
	public @ResponseBody boolean saveInvoiceForOwner(@RequestBody CharterOutApproval objInvoiceForOwnerBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = CharterOutApprovalService.saveInvoiceForOwner(objInvoiceForOwnerBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/getInvoiceView")
	public @ResponseBody PrintCharterOutApprovalBean getInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
		PrintCharterOutApprovalBean objInvoiceForOwner = new PrintCharterOutApprovalBean();
		objInvoiceForOwner = CharterOutApprovalService.getInvoiceForView(invoiceNo);
		return objInvoiceForOwner;

	}

	@RequestMapping("/print")
	public ModelAndView PrintInvoiceForOwnerBean(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/invoice/invoiceForOwner/printForOwner");
		PrintCharterOutApprovalBean objInvoiceForOwner = new PrintCharterOutApprovalBean();
		objInvoiceForOwner = CharterOutApprovalService.getInvoiceForView(invoiceNo);
		obj.addObject("invoiceList", objInvoiceForOwner);

		return obj;
	}
	

	@RequestMapping("/ApproveVoucher")
	public @ResponseBody boolean ApproveVoucher(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
		boolean isSuccess = false;
		try{
		isSuccess = CharterOutApprovalService.ApproveVoucher(invoiceNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;

	}
	
	@RequestMapping("/RejectVoucher")
	public @ResponseBody boolean RejectVoucher(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
		boolean isSuccess = false;
		try{
		isSuccess = CharterOutApprovalService.RejectVoucSher(invoiceNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;

	}

	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrintGeneralInvoice(@RequestParam("invoiceNos") String invoiceNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/invoice/invoiceForOwner/printForOwnerBulk");
		CharterOutApprovalResultBean printResultBean =  new CharterOutApprovalResultBean();
		String[] gInvoiceNo = invoiceNo.split(",");
		List<PrintCharterOutApprovalBean> alInvResultBean = new ArrayList<PrintCharterOutApprovalBean>();
		for(String invNo : gInvoiceNo){
			System.out.println("invoiceNo:::::::::::"+invNo);
			PrintCharterOutApprovalBean objInvoiceForOwner = new PrintCharterOutApprovalBean();
			objInvoiceForOwner = CharterOutApprovalService.getInvoiceForView(invNo);	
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
		CharterOutApprovalResultBean objInvoiceForOwnerResultBean = new CharterOutApprovalResultBean();
		PrintCharterOutApprovalBean objInvoiceForOwner = new PrintCharterOutApprovalBean();
		objInvoiceForOwner = CharterOutApprovalService.getInvoiceForView(invoiceNo);
		objInvoiceForOwnerResultBean.setPrintInvoice(objInvoiceForOwner);

		// get user mail
		BunkerRateEmployeeBean objEmployeeBean = CharterOutApprovalService.getUserMail(userDetails.getUserId());

		// get payer email
		String userMailId = objEmployeeBean.getEmployeeEmailId();
		String sPayerMailId = CharterOutApprovalService.getPayerMail(objInvoiceForOwner.getMloCode());
		String path = ConfigurationProps.exportFilesPath;
		// email.setFromEmailAddress(objEmployeeBean.getEmployeeEmailId());
		//email.setFromEmailAddress("appsupport@marsaocean.com");

		//sPayerMailId = sPayerMailId + "," + objEmployeeBean.getEmployeeEmailId() ;
		//String[] toEmailIds = sPayerMailId.split(",");
		String[] toEmailIds =  null;
		//String[] toEmailIds = "rvraghavan.it@gmail.com,sjkkannan@gmail.com".split(",");
		//email.setToEmailAddress(toEmailIds);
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
		String sFilePath = CharterOutApprovalService.generatePDF(email, objInvoiceForOwner, request,response,path);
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