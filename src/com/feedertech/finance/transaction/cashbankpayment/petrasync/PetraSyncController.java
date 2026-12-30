package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

/**
 * Petra Sync for Cash and Bank Payment. One shared button on both list screens; the list
 * screen passes its own payment type ("C" / "B") so each shows only its vouchers.
 */
@Controller
@RequestMapping(value = "app/cashbankPaymentPetraSync")
public class PetraSyncController {

	@Autowired
	private PetraSyncService petraSyncService;

	/** Eligible vouchers with their current Petra status. */
	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public @ResponseBody PetraSyncResultBean getList(
			@RequestParam(value = "paymentType", required = false, defaultValue = "") String paymentType)
			throws CustomException {
		PetraSyncResultBean result = new PetraSyncResultBean();
		try {
			result.setList(petraSyncService.getSyncList(paymentType));
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return result;
	}

	/** Uploads only the attachments Petra does not have yet, for vouchers that are already Synced. */
	@RequestMapping(value = "/syncFiles", method = RequestMethod.POST)
	public @ResponseBody PetraSyncResultBean syncFiles(@RequestBody PetraSyncRequestBean request) throws CustomException {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			return petraSyncService.syncFilesOnly(request.getVoucherNos(), userDetails.getUserId());
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}

	/** Syncs the ticked vouchers; the reply has one row per voucher with its new status. */
	@RequestMapping(value = "/sync", method = RequestMethod.POST)
	public @ResponseBody PetraSyncResultBean sync(@RequestBody PetraSyncRequestBean request) throws CustomException {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			return petraSyncService.syncVouchers(request.getVoucherNos(), userDetails.getUserId());
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}
}
