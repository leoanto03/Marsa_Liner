package com.feedertech.finance.transaction.paymentInformation;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceService;

@Controller
@RequestMapping(value = "app/paymentInformation")
public class PaymentInformationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PaymentOrderController.class);

	@Autowired
	public PaymentInformationService paymentInformationService;
	
	@Autowired
	DisbursementInvoiceService objDisbursementInvoiceService;
	
	@RequestMapping("/getCompanyList")
	public @ResponseBody List<PaymentInformationBean> getCompanyList()
			throws CustomException, InterruptedException {
		List<PaymentInformationBean> companyList = new ArrayList<>();
		try {
			companyList = paymentInformationService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return companyList;
	}

	@RequestMapping("/paymentInformationList")
	public @ResponseBody PaymentInformationResultBean getPaymentInformationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(paymentInformationService.getPaymentInformationList(limit, offset));
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}

	@RequestMapping("/searchByFilter")
	public @ResponseBody PaymentInformationResultBean searchByFilter(@RequestBody PaymentInformationBean objPaymentInformationBean)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(paymentInformationService.searchByFilter(objPaymentInformationBean));
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	@RequestMapping("/getSupplierList")
	public @ResponseBody List<PaymentInformationBean> getSupplierList() throws CustomException {
		List<PaymentInformationBean> lSupplierList = new ArrayList<>();

		try {
			lSupplierList = paymentInformationService.getSupplierList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSupplierList;
	}

	@RequestMapping("/showPendingPaymentInformationList")
	public @ResponseBody PaymentInformationResultBean showPendingPaymentInformationList(@RequestBody PaymentInformationBean objPaymentInformationBean)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(paymentInformationService
					.showPendingPaymentInformationList(objPaymentInformationBean));
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	
	@RequestMapping("/showPaymentInformationExcel")
	public @ResponseBody PaymentInformationResultBean showPaymentInformationExcel(@RequestBody PaymentInformationBean objPaymentInformationBean)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(paymentInformationService
					.showPendingPaymentInformationList(objPaymentInformationBean));
			objPaymentInformationResultBean.setBean(paymentInformationService.bean(objPaymentInformationBean));
			System.out.println(objPaymentInformationBean.getTotalPayAmount());
			System.out.println(objPaymentInformationBean.getTotalPayTCAmount());
			paymentInformationService.paymentExportExcel(objPaymentInformationResultBean,objPaymentInformationBean, ConfigurationProps.exportFilesPath, null);
			
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	
	
	
	
	
	
	
	
	
	@RequestMapping("/showPendingPaymentSetOff")
	public @ResponseBody PaymentInformationResultBean showPendingPaymentSetOff(@RequestBody PaymentInformationBean objPaymentInformationBean)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(paymentInformationService
					.showPendingPaymentSetOff(objPaymentInformationBean));
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}

	@RequestMapping("/savePaymentInformation")
	public @ResponseBody PaymentInformationResultBean savePaymentInformation(@RequestBody List<PaymentInformationBean> alPaymentInformationList)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		boolean isSucess = false;
		try {
			isSucess = paymentInformationService.savePaymentInformation(alPaymentInformationList);
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}

	@RequestMapping("/getPaymentOrderDetail")
	public @ResponseBody PaymentInformationBean getPaymentOrderDetail(@RequestParam("paymentOrderNo") String sPaymentNo) throws CustomException,
			InterruptedException {
		PaymentInformationBean objPaymentInformationBean = new PaymentInformationBean();
		try {
			objPaymentInformationBean = paymentInformationService.getPaymentOrderDetail(sPaymentNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationBean;
	}

	@RequestMapping("/deletePaymentInformation")
	public @ResponseBody PaymentInformationResultBean deletePaymentInformation(@RequestParam("paymentOrderNo") String sPaymentNo)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = paymentInformationService.deletePaymentInformation(sPaymentNo);
			objPaymentInformationResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}

	@RequestMapping("/updatePaymentInformation")
	public @ResponseBody PaymentInformationResultBean updatePaymentInformation(@RequestBody PaymentInformationBean objPaymentInformationBean)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = paymentInformationService.updatePaymentInformation(objPaymentInformationBean);
			objPaymentInformationResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}

	@RequestMapping("/approvePaymentInformation")
	public @ResponseBody PaymentInformationResultBean approvePaymentInformation(@RequestParam("approvedList") List<String> alApprovedList)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = paymentInformationService.approvePaymentOrder(alApprovedList);
			objPaymentInformationResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	@RequestMapping("/rejectPaymentInformation")
	public @ResponseBody PaymentInformationResultBean rejectPaymentInformation(@RequestParam("rejectList") List<String> alApprovedList)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = paymentInformationService.rejectPaymentInformation(alApprovedList);
			objPaymentInformationResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}

	@RequestMapping("/print")
	public ModelAndView printPaymentInformation(@RequestParam("paymentOrderNo") String paymentOrderNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printPaymentInformation");

		PaymentInformationBean objPaymentInformationBean = new PaymentInformationBean();

		objPaymentInformationBean = paymentInformationService.getPaymentOrderDetail(paymentOrderNo);

		obj.addObject("paymentInfoList", objPaymentInformationBean);
		// String images = "img/marsalogo.png";
		// obj.addObject("image", images);
		return obj;
	}
	

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody PaymentInformationResultBean exportExcel(@RequestParam("paymentOrderNo") String paymentOrderNo, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		PaymentInformationResultBean reportBuilderResultBean = new PaymentInformationResultBean();
		try {

			PaymentInformationBean objPaymentInformationBean = new PaymentInformationBean();

			objPaymentInformationBean = paymentInformationService.getPaymentOrderDetail(paymentOrderNo);
			System.out.println(objPaymentInformationBean.getTotalPayAmount());
			System.out.println(objPaymentInformationBean.getTotalPayTCAmount());
			paymentInformationService.excellexport(objPaymentInformationBean, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/outStanding")
	public @ResponseBody PaymentInformationBean getOutStanding(@RequestParam("supplierCode") String supplierCode,@RequestParam("company") String company) throws CustomException,
			InterruptedException {
		PaymentInformationBean objPaymentInformationBean = new PaymentInformationBean();
		try {
			objPaymentInformationBean = paymentInformationService.getOutStanding(supplierCode,company);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationBean;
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
	
}
