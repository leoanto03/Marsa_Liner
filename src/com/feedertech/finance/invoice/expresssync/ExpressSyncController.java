package com.feedertech.finance.invoice.expresssync;

import java.util.LinkedHashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

/** Express Sync: one invoice at a time. Every answer is HTTP 200 with success / message, so the screen can show it. */
@RestController
@RequestMapping(value = "/app/expresssync")
public class ExpressSyncController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ExpressSyncController.class);

	@Autowired
	private ExpressSyncService expressSyncService;

	@Autowired
	private ExpressSyncAccess access;

	/** Whether the invoice view shows "Sync to Express". */
	@RequestMapping(value = "/button", method = RequestMethod.GET)
	public Map<String, Object> button(@RequestParam("invoiceNo") String invoiceNo) {
		Map<String, Object> answer = new LinkedHashMap<String, Object>();
		answer.put("success", true);
		answer.put("show", false);
		try {
			if (access.has(access.user(), ExpressSyncAccess.VIEW)) {
				answer.put("show", expressSyncService.showButton(invoiceNo));
			}
		} catch (CustomException e) {
			answer.put("success", false);
		} catch (RuntimeException e) {
			LOGGER.error("Express sync button for {}", invoiceNo, e);
			answer.put("success", false);
		}
		return answer;
	}

	@RequestMapping(value = "/view", method = RequestMethod.GET)
	public ExpressSyncViewBean view(@RequestParam("invoiceNo") String invoiceNo) {
		return handle(ExpressSyncAccess.VIEW, invoiceNo, null);
	}

	/** Express validates everything and rolls back: nothing is saved. */
	@RequestMapping(value = "/check", method = RequestMethod.POST)
	public ExpressSyncViewBean check(@RequestParam("invoiceNo") String invoiceNo) {
		return handle(ExpressSyncAccess.VIEW, invoiceNo, Boolean.TRUE);
	}

	@RequestMapping(value = "/sync", method = RequestMethod.POST)
	public ExpressSyncViewBean sync(@RequestParam("invoiceNo") String invoiceNo) {
		return handle(ExpressSyncAccess.SYNC, invoiceNo, Boolean.FALSE);
	}

	private ExpressSyncViewBean handle(String right, String invoiceNo, Boolean checkOnly) {
		UserDetail user = access.user();
		String refusal = access.refusal(user, right);
		if (refusal != null) {
			return ExpressSyncViewBean.failure(refusal);
		}
		try {
			ExpressSyncViewBean view = checkOnly == null ? expressSyncService.view(invoiceNo)
					: expressSyncService.run(invoiceNo, checkOnly, user.getUserId());
			view.setSyncRight(access.has(user, ExpressSyncAccess.SYNC));
			view.setCanSync(view.isCanSync() && view.isSyncRight());
			return view;
		} catch (CustomException e) {
			return ExpressSyncViewBean.failure(e.getMessage());
		} catch (RuntimeException e) {
			LOGGER.error("Express sync of {} failed", invoiceNo, e);
			return ExpressSyncViewBean.failure("The Express sync failed unexpectedly: " + e.getMessage());
		}
	}
}
