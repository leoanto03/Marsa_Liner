package com.feedertech.operations.vesselreport.mosbudget;

import java.io.IOException;
import java.util.Locale;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

/**
 * MOS Budget vs Actual (F3896) and MOS Projection vs Actual (F3904): one controller, the plan chosen by the
 * {@code kind} parameter (BUDGET when left out). Upload and Delete rights are checked on the plan's own form.
 */
@Controller
@RequestMapping(value = "app/mosbudget")
public class MosBudgetController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MosBudgetController.class);
	private static final String BUDGET_FORM_CODE = "F3896";
	private static final String PROJECTION_FORM_CODE = "F3904";

	@Autowired
	private MosBudgetService mosBudgetService;

	@RequestMapping(value = "/status", method = RequestMethod.GET)
	public @ResponseBody MosBudgetResult status(@RequestParam("financialYear") int financialYear,
			@RequestParam(value = "kind", defaultValue = MosBudgetUploadType.BUDGET) String kind) {
		MosBudgetResult result = new MosBudgetResult();
		try {
			result.setStatuses(mosBudgetService.getUploadStatus(kind, financialYear));
			result.setSuccess(true);
		} catch (IllegalArgumentException exception) {
			result.setSuccess(false);
			result.setMessage(exception.getMessage());
		}
		return result;
	}

	@RequestMapping(value = "/chartData", method = RequestMethod.GET)
	public @ResponseBody MosBudgetResult chartData(@RequestParam("financialYear") int financialYear,
			@RequestParam(value = "kind", defaultValue = MosBudgetUploadType.BUDGET) String kind) {
		MosBudgetResult result = new MosBudgetResult();
		try {
			result.setChartData(mosBudgetService.getChartData(kind, financialYear));
			result.setSuccess(true);
		} catch (IllegalArgumentException exception) {
			result.setSuccess(false);
			result.setMessage(exception.getMessage());
		} catch (Exception exception) {
			LOGGER.error("Unable to load MOS " + kind + " charts for financial year " + financialYear, exception);
			result.setSuccess(false);
			result.setMessage("Unable to load the " + MosBudgetUploadType.word(kind) + " vs Actual charts.");
		}
		return result;
	}

	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	public @ResponseBody MosBudgetResult upload(@RequestParam("financialYear") int financialYear,
			@RequestParam(value = "kind", defaultValue = MosBudgetUploadType.BUDGET) String kind,
			@RequestParam(value = "uploadType", defaultValue = MosBudgetUploadType.OPERATION) String uploadType,
			@RequestParam("period") String period, @RequestParam("file") MultipartFile file) {
		MosBudgetResult result = new MosBudgetResult();
		boolean admin = MosBudgetUploadType.ADMIN.equals(uploadType);
		String word = MosBudgetUploadType.word(kind);
		String lowerWord = word.toLowerCase(Locale.ENGLISH);
		try {
			if (!hasAuthority(formCode(kind) + "_UP")) {
				throw new IllegalArgumentException("You are not authorised to upload a " + lowerWord + ".");
			}
			if (file == null || file.isEmpty()) {
				throw new IllegalArgumentException(admin ? "Please select the completed HR & Admin " + lowerWord + " file."
						: "Please select a completed MOS " + word + " Upload Template.");
			}
			mosBudgetService.upload(kind, uploadType, financialYear, period, file.getOriginalFilename(), file.getBytes(), currentUser());
			result.setStatuses(mosBudgetService.getUploadStatus(kind, financialYear));
			result.setSuccess(true);
			result.setMessage((admin ? "Admin cost" : "Operation " + lowerWord) + " uploaded. "
					+ (MosBudgetUploadType.FULL_YEAR.equals(period) ? "The whole year has been replaced." : "Quarter " + period + " has been replaced."));
		} catch (IllegalArgumentException exception) {
			result.setSuccess(false);
			result.setMessage(exception.getMessage());
		} catch (Exception exception) {
			LOGGER.error("MOS " + kind + " upload failed for financial year " + financialYear + ", type " + uploadType + ", period " + period, exception);
			result.setSuccess(false);
			result.setMessage(word + " upload failed. No " + lowerWord + " data was changed.");
		}
		return result;
	}

	@RequestMapping(value = "/uploadedFile", method = RequestMethod.GET)
	public void uploadedFile(@RequestParam("uploadId") int uploadId, HttpServletResponse response) throws IOException {
		try {
			MosBudgetUploadedFile file = mosBudgetService.getUploadedFile(uploadId);
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getFileName().replaceAll("[^A-Za-z0-9._() -]", "_") + "\"");
			response.setContentLength(file.getContent().length);
			response.getOutputStream().write(file.getContent());
			response.getOutputStream().flush();
		} catch (IllegalArgumentException exception) {
			response.reset();
			response.sendError(HttpServletResponse.SC_NOT_FOUND, exception.getMessage());
		} catch (Exception exception) {
			LOGGER.error("Unable to download MOS budget upload " + uploadId, exception);
			response.reset();
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to download the uploaded file.");
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody MosBudgetResult delete(@RequestParam("uploadId") int uploadId, @RequestParam("financialYear") int financialYear,
			@RequestParam(value = "kind", defaultValue = MosBudgetUploadType.BUDGET) String kind) {
		MosBudgetResult result = new MosBudgetResult();
		String word = MosBudgetUploadType.word(kind);
		try {
			// The right is checked on the upload's own plan, so a budget right cannot delete a projection and the other way round.
			if (!kind.equals(mosBudgetService.getUploadKind(uploadId)) || !hasAuthority(formCode(kind) + "_D")) {
				throw new IllegalArgumentException("You are not authorised to delete this upload.");
			}
			mosBudgetService.deleteUpload(uploadId, currentUser());
			result.setStatuses(mosBudgetService.getUploadStatus(kind, financialYear));
			result.setSuccess(true);
			result.setMessage(word + " upload deleted. It is no longer included in the charts or the export.");
		} catch (IllegalArgumentException exception) {
			result.setSuccess(false);
			result.setMessage(exception.getMessage());
		} catch (Exception exception) {
			LOGGER.error("MOS " + kind + " delete failed for upload " + uploadId, exception);
			result.setSuccess(false);
			result.setMessage(word + " delete failed. No data was changed.");
		}
		return result;
	}

	/** The screen whose rights govern the plan. */
	private String formCode(String kind) {
		return MosBudgetUploadType.PROJECTION.equals(MosBudgetUploadType.validKind(kind)) ? PROJECTION_FORM_CODE : BUDGET_FORM_CODE;
	}

	/** Authorities are stored as ROLE_<formCode>_<propertyCode>; tolerate either form. */
	private boolean hasAuthority(String authority) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null || authentication.getAuthorities() == null) {
			return false;
		}
		for (GrantedAuthority granted : authentication.getAuthorities()) {
			String name = granted.getAuthority();
			if (authority.equals(name) || ("ROLE_" + authority).equals(name)) {
				return true;
			}
		}
		return false;
	}

	@RequestMapping(value = "/downloadTemplate", method = RequestMethod.GET)
	public void downloadTemplate(@RequestParam(value = "kind", defaultValue = MosBudgetUploadType.BUDGET) String kind,
			HttpServletResponse response) throws IOException {
		String word = MosBudgetUploadType.word(kind);
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		response.setHeader("Content-Disposition", "attachment; filename=MOS_" + word + "_Upload_Template.xlsx");
		try {
			mosBudgetService.writeUploadTemplate(kind, response.getOutputStream());
		} catch (Exception exception) {
			LOGGER.error("Unable to generate MOS " + kind + " upload template", exception);
			response.reset();
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to generate the MOS " + word + " Upload Template.");
		}
	}

	@RequestMapping(value = "/downloadAdminTemplate", method = RequestMethod.GET)
	public void downloadAdminTemplate(@RequestParam("financialYear") int financialYear,
			@RequestParam(value = "kind", defaultValue = MosBudgetUploadType.BUDGET) String kind, HttpServletResponse response) throws IOException {
		String word = MosBudgetUploadType.word(kind);
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		response.setHeader("Content-Disposition", "attachment; filename=HR_Admin_" + word + "_Template_FY" + financialYear + ".xlsx");
		try {
			mosBudgetService.writeAdminTemplate(kind, financialYear, response.getOutputStream());
		} catch (IllegalArgumentException exception) {
			response.reset();
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, exception.getMessage());
		} catch (Exception exception) {
			LOGGER.error("Unable to generate HR & Admin " + kind + " template", exception);
			response.reset();
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to generate the HR & Admin " + word.toLowerCase(Locale.ENGLISH) + " template.");
		}
	}

	@RequestMapping(value = "/export", method = RequestMethod.GET)
	public void export(@RequestParam("financialYear") int financialYear,
			@RequestParam(value = "kind", defaultValue = MosBudgetUploadType.BUDGET) String kind, HttpServletResponse response) throws IOException {
		String word = MosBudgetUploadType.word(kind);
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		response.setHeader("Content-Disposition", "attachment; filename=MOS_" + word + "_vs_Actual_FY" + financialYear + ".xlsx");
		try {
			mosBudgetService.writeBudgetVsActualExport(kind, financialYear, response.getOutputStream());
		} catch (IllegalArgumentException exception) {
			response.reset();
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, exception.getMessage());
		} catch (Exception exception) {
			LOGGER.error("Unable to generate MOS " + kind + " vs actual export for financial year " + financialYear, exception);
			response.reset();
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to generate MOS " + word + " vs Actual export.");
		}
	}

	private String currentUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null || authentication.getName() == null || authentication.getName().trim().isEmpty()) {
			return "SYSTEM";
		}
		return authentication.getName().trim();
	}
}
