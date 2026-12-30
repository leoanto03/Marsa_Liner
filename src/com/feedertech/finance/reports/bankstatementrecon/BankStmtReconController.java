package com.feedertech.finance.reports.bankstatementrecon;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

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
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;

/** Bank Statement Reconciliation, screen F3903. */
@Controller
@RequestMapping(value = "app/bankStmtRecon")
public class BankStmtReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BankStmtReconController.class);
	private static final String FORM_CODE = "F3903";

	@Autowired
	BankStmtReconService service;

	@Autowired
	AuditLogDAO auditLogDao;

	/** The ticked rows of a manual match. */
	public static class ManualMatchRequest {
		private String bankAcct;
		private List<Integer> txnIds;
		private List<String> voucherNos;

		public String getBankAcct() {
			return bankAcct;
		}

		public void setBankAcct(String bankAcct) {
			this.bankAcct = bankAcct;
		}

		public List<Integer> getTxnIds() {
			return txnIds;
		}

		public void setTxnIds(List<Integer> txnIds) {
			this.txnIds = txnIds;
		}

		public List<String> getVoucherNos() {
			return voucherNos;
		}

		public void setVoucherNos(List<String> voucherNos) {
			this.voucherNos = voucherNos;
		}
	}

	private interface Action {
		Map<String, Object> run() throws Exception;
	}

	/** Turns any failure into a message the screen can show. */
	private Map<String, Object> respond(Action action) {
		try {
			return action.run();
		} catch (ReconException e) {
			return BankStmtReconServiceImpl.result(false, e.getMessage());
		} catch (Exception e) {
			LOGGER.error("Bank statement reconciliation failed", e);
			return BankStmtReconServiceImpl.result(false, "Something went wrong and nothing was saved. Please inform IT support.");
		}
	}

	@RequestMapping(value = "/getBankList", method = RequestMethod.GET)
	public @ResponseBody List<Map<String, Object>> getBankList() {
		return service.getBanks();
	}

	@RequestMapping(value = "/load", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> load(
			@RequestParam(value = "bankAcct", required = false, defaultValue = "") final String bankAcct,
			@RequestParam("fromDate") final String fromDate, @RequestParam("toDate") final String toDate,
			@RequestParam(value = "currency", required = false, defaultValue = "") final String currency) {
		return respond(new Action() {
			@Override
			public Map<String, Object> run() {
				return service.load(bankAcct, fromDate, toDate, currency);
			}
		});
	}

	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> upload(@RequestParam("file") final MultipartFile file,
			@RequestParam("bankAcct") final String bankAcct, @RequestParam("fromDate") final String fromDate,
			@RequestParam("toDate") final String toDate, @RequestParam("fileType") final String fileType) {
		return respond(new Action() {
			@Override
			public Map<String, Object> run() throws Exception {
				if (file.isEmpty()) {
					throw new ReconException("The file is empty.");
				}
				try (InputStream in = file.getInputStream()) {
					return done("Upload Statement",
							service.upload(bankAcct, fromDate, toDate, fileType, file.getOriginalFilename(), in,
									userId()));
				}
			}
		});
	}

	@RequestMapping(value = "/reconcile", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> reconcile(@RequestParam("bankAcct") final String bankAcct,
			@RequestParam("fromDate") final String fromDate, @RequestParam("toDate") final String toDate,
			@RequestParam("txnIds") final List<Integer> txnIds, @RequestParam("voucherNos") final List<String> voucherNos) {
		return respond(new Action() {
			@Override
			public Map<String, Object> run() {
				return done("Reconcile", service.reconcile(bankAcct, fromDate, toDate, txnIds, voucherNos, userId()));
			}
		});
	}

	@RequestMapping(value = "/manualMatch", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> manualMatch(@RequestBody final ManualMatchRequest request) {
		return respond(new Action() {
			@Override
			public Map<String, Object> run() {
				return done("Manual Match",
						service.manualMatch(request.getBankAcct(), request.getTxnIds(), request.getVoucherNos(), userId()));
			}
		});
	}

	@RequestMapping(value = "/unmatch", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> unmatch(@RequestParam("bankAcct") final String bankAcct,
			@RequestParam("matchId") final int matchId) {
		return respond(new Action() {
			@Override
			public Map<String, Object> run() {
				return done("Undo Match", service.unmatch(bankAcct, matchId));
			}
		});
	}

	@RequestMapping(value = "/deleteUpload", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> deleteUpload(@RequestParam("bankAcct") final String bankAcct,
			@RequestParam("uploadId") final int uploadId) {
		return respond(new Action() {
			@Override
			public Map<String, Object> run() {
				return done("Delete Upload", service.deleteUpload(bankAcct, uploadId));
			}
		});
	}

	private Map<String, Object> done(String action, String message) {
		try {
			auditLogDao.auditLogForInsertList(new Object(), FORM_CODE, "", action);
		} catch (Exception e) {
			LOGGER.warn("Audit log failed for " + action, e);
		}
		return BankStmtReconServiceImpl.result(true, message);
	}

	private String userId() {
		return ((UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUserId();
	}
}
