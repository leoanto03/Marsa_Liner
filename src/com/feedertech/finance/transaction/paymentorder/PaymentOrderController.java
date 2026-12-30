package com.feedertech.finance.transaction.paymentorder;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/paymentorder")
public class PaymentOrderController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PaymentOrderController.class);
	@Autowired
	private PaymentOrderService paymentOrderService;

	@RequestMapping("/orderList")
	public @ResponseBody PaymentOrderResultBean getOrderList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		PaymentOrderResultBean objPaymentOrderResultBean = new PaymentOrderResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("User Id Is Needed :::::::::::::::::::::::::::::   " + userId);
		if (offset < 5000) {
			try {
				objPaymentOrderResultBean.setlPaymentOrderBean(paymentOrderService.getOrderList(limit, offset));
				objPaymentOrderResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objPaymentOrderResultBean;
	}

	@RequestMapping("/acctHead")
	public @ResponseBody PaymentOrderBean getAccountHead() throws CustomException {
		PaymentOrderBean objsummarybean = null;

		try {
			objsummarybean = paymentOrderService.getAccountHead();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/CurrList")
	public @ResponseBody PaymentOrderBean getCurrencyRateList(@RequestBody String acctHeadCode) throws CustomException {
		PaymentOrderBean objsummarybean = null;

		try {
			objsummarybean = paymentOrderService.getCurrencyRateList(acctHeadCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping(value = "/generatePayment")
	public @ResponseBody PaymentOrderResultBean generatePaymentVoucher(@RequestBody List<PaymentOrderBean> alPaymentOrderList) throws CustomException {

		PaymentOrderResultBean objPaymentOrderResultBean = new PaymentOrderResultBean();
		try {

			objPaymentOrderResultBean = paymentOrderService.generatePaymentVoucher(alPaymentOrderList);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objPaymentOrderResultBean;
	}

}
