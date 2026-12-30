package com.feedertech.finance.controlscreen.controltower;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;

/**
 * Finance Control Tower: lists wrong ledger entries and fixes them.
 * Rights come from the screen's menu row: V to look, M to fix.
 */
@Controller
@RequestMapping(value = "app/financeControlTower")
public class ControlTowerController {

	/** Part of the screen's page path, which the menu row holds (form_list_page_url). */
	private static final String PAGE = "finance/controlscreen/controltower/financeControlTower";

	@Autowired
	ControlTowerService controlTowerService;

	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping(value = "/scan", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> scan(@RequestBody final ControlTowerBean request) {
		return run("V", false, user -> {
			Map<String, Object> result = controlTowerService.scan(user.getCompanyCode(), request);
			result.put("canFix", formCode(user, "M") != null);
			return result;
		});
	}

	@RequestMapping(value = "/voucherLines", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> voucherLines(@RequestBody final ControlTowerBean request) {
		return run("V", false, user -> one("lines", controlTowerService.voucherLines(user.getCompanyCode(), request.getVoucherNo())));
	}

	@RequestMapping(value = "/history", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> history() {
		return run("V", false, user -> one("history", controlTowerService.history(user.getCompanyCode())));
	}

	@RequestMapping(value = "/fixLineAed", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> fixLineAed(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			String where = controlTowerService.fixLineAed(user.getCompanyCode(), user.getUserId(), request);
			return one("message", "AED amount corrected on " + request.getVoucherNo() + where);
		});
	}

	@RequestMapping(value = "/fixVoucherAed", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> fixVoucherAed(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			int lines = controlTowerService.fixVoucherAed(user.getCompanyCode(), user.getUserId(), request);
			return one("message", request.getVoucherNo() + ": AED recalculated on " + lines + " line(s)");
		});
	}

	@RequestMapping(value = "/fixLineTc", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> fixLineTc(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			String where = controlTowerService.fixLineTc(user.getCompanyCode(), user.getUserId(), request);
			return one("message", "TC amount corrected on " + request.getVoucherNo() + where);
		});
	}

	@RequestMapping(value = "/fixLineRate", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> fixLineRate(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			String where = controlTowerService.fixLineRate(user.getCompanyCode(), user.getUserId(), request);
			return one("message", "Ex-rate posted on " + request.getVoucherNo() + where);
		});
	}

	@RequestMapping(value = "/fixDifferences", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> fixDifferences(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			int rows = controlTowerService.fixDifferences(user.getCompanyCode(), user.getUserId(), request);
			return one("message", rows + " difference(s) settled");
		});
	}

	@RequestMapping(value = "/suppliers", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> suppliers() {
		return run("V", false, user -> one("suppliers", controlTowerService.suppliers()));
	}

	@RequestMapping(value = "/fixParty", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> fixParty(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			int lines = controlTowerService.fixParty(user.getCompanyCode(), user.getUserId(), request);
			return one("message", lines + " line(s) corrected in the voucher and the ledger");
		});
	}

	@RequestMapping(value = "/useVoucherValue", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> useVoucherValue(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			int lines = controlTowerService.useVoucherValue(user.getCompanyCode(), user.getUserId(), request);
			return one("message", request.getVoucherNo() + ": " + request.getField() + " copied from the voucher on "
					+ lines + " line(s)");
		});
	}

	@RequestMapping(value = "/updateVoucher", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> updateVoucher(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			controlTowerService.updateVoucher(user.getCompanyCode(), user.getUserId(), request);
			return one("message", request.getVoucherNo() + ": the voucher now holds the ledger's TC amount");
		});
	}

	@RequestMapping(value = "/undo", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> undo(@RequestBody final ControlTowerBean request) {
		return run("M", true, user -> {
			controlTowerService.undo(user.getCompanyCode(), user.getUserId(), request);
			return one("message", "Fix undone");
		});
	}

	private interface Action {
		Map<String, Object> run(UserDetail user);
	}

	private Map<String, Object> run(String right, boolean changes, Action action) {
		UserDetail user = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String formCode = formCode(user, right);
		if (formCode == null) {
			return failure("You do not have the right to do this on Finance Control Tower.");
		}
		try {
			Map<String, Object> result = action.run(user);
			result.put("success", true);
			if (changes) {
				auditLogDao.auditLogForInsertList(new ControlTowerBean(), formCode, "general_ledger", "UPDATE");
			}
			return result;
		} catch (IllegalStateException e) {
			return failure(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			return failure("Something went wrong. Nothing was saved.");
		}
	}

	/** The screen's form code when the user holds the right on it, else null. */
	private static String formCode(UserDetail user, String right) {
		for (Map.Entry<String, String> page : user.getListUrlFormCodeMap().entrySet()) {
			if (page.getKey().contains(PAGE)) {
				String role = "ROLE_" + page.getValue() + "_" + right;
				for (GrantedAuthority authority : user.getAuthorities()) {
					if (role.equals(authority.getAuthority())) {
						return page.getValue();
					}
				}
			}
		}
		return null;
	}

	private static Map<String, Object> one(String key, Object value) {
		Map<String, Object> result = new LinkedHashMap<>();
		result.put(key, value);
		return result;
	}

	private static Map<String, Object> failure(String message) {
		Map<String, Object> result = one("message", message);
		result.put("success", false);
		return result;
	}
}
