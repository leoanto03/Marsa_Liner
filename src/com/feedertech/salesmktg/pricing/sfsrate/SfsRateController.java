package com.feedertech.salesmktg.pricing.sfsrate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

/**
 * SFS Rate (F3895) -- customer-wise minimum rate filing, plus the two lookups
 * the Customer Rate Request screens use to auto-populate and to block a request
 * filed below the customer's agreed floor.
 */
@Controller
@RequestMapping(value = "app/sfsRate")
public class SfsRateController {

	private static final Logger LOGGER = Logger.getLogger(SfsRateController.class);

	@Autowired
	private SfsRateService sfsRateService;

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody SfsRateResultBean getList(@RequestBody SfsRateBean filter) {
		try {
			return sfsRateService.getList(filter);
		} catch (Exception e) {
			LOGGER.error("Error in getList()", e);
			return failed("Unable to load the SFS rate list.");
		}
	}

	@RequestMapping(value = "/masterData", method = RequestMethod.GET)
	public @ResponseBody SfsRateResultBean getMasterData() {
		try {
			return sfsRateService.getMasterData();
		} catch (Exception e) {
			LOGGER.error("Error in getMasterData()", e);
			return failed("Unable to load the master data.");
		}
	}

	@RequestMapping(value = "/view", method = RequestMethod.GET)
	public @ResponseBody SfsRateResultBean view(@RequestParam String sfsNo) {
		try {
			return sfsRateService.getSfsRate(sfsNo);
		} catch (Exception e) {
			LOGGER.error("Error in view()", e);
			return failed("Unable to load SFS rate " + sfsNo + ".");
		}
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody SfsRateResultBean save(@RequestBody SfsRateBean bean) {
		try {
			return sfsRateService.save(bean);
		} catch (Exception e) {
			LOGGER.error("Error in save()", e);
			return failed("Unable to save the SFS rate.");
		}
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody SfsRateResultBean update(@RequestBody SfsRateBean bean) {
		try {
			return sfsRateService.update(bean);
		} catch (Exception e) {
			LOGGER.error("Error in update()", e);
			return failed("Unable to update the SFS rate.");
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.GET)
	public @ResponseBody SfsRateResultBean delete(@RequestParam String sfsNo) {
		try {
			return sfsRateService.delete(sfsNo);
		} catch (Exception e) {
			LOGGER.error("Error in delete()", e);
			return failed("Unable to delete the SFS rate.");
		}
	}

	@RequestMapping(value = "/deletePortPair", method = RequestMethod.GET)
	public @ResponseBody SfsRateResultBean deletePortPair(@RequestParam String sfsNo, @RequestParam long sppId) {
		try {
			return sfsRateService.deletePortPair(sfsNo, sppId);
		} catch (Exception e) {
			LOGGER.error("Error in deletePortPair()", e);
			return failed("Unable to delete the row.");
		}
	}

	/**
	 * Vertical spreadsheet upload. Nothing is written unless every row passes,
	 * so a rejected file leaves the existing rate sheets untouched.
	 */
	@RequestMapping(value = "/uploadfile", method = RequestMethod.POST)
	public @ResponseBody SfsRateResultBean uploadFile(@RequestParam MultipartFile file, HttpServletRequest request) {
		try {
			return sfsRateService.uploadFile(file, request == null ? "" : request.getRemoteAddr());
		} catch (Exception e) {
			LOGGER.error("Error in uploadFile()", e);
			return failed("The file could not be read. Check that it is a valid Excel file and try again.");
		}
	}

	/**
	 * The blank upload template, generated from the parser's own column list so
	 * the sample always matches what the upload accepts.
	 */
	@RequestMapping(value = "/template", method = RequestMethod.GET)
	public void downloadTemplate(HttpServletResponse response) {
		try {
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=\"SFS_Rate_Upload_Template.xlsx\"");
			SfsRateUploadParser.writeTemplate(response.getOutputStream());
		} catch (Exception e) {
			LOGGER.error("Error in downloadTemplate()", e);
		}
	}

	/* ====================================================== CRR integration */

	/** Auto-populate: the filed floor rates for one CRR port-pair line. */
	@RequestMapping(value = "/getCrrRate", method = RequestMethod.POST)
	public @ResponseBody SfsRateResultBean getCrrRate(@RequestBody SfsRateBean bean) {
		try {
			return sfsRateService.getRateForCrr(bean.getMloCode(), bean.getPol(), bean.getPod(), bean.getSector(),
					bean.getValidFrom(), bean.getValidTill());
		} catch (Exception e) {
			LOGGER.error("Error in getCrrRate()", e);
			return failed("Unable to load the SFS rate for this port pair.");
		}
	}

	/**
	 * Floor check. {@code success = false} with a populated {@code lViolation}
	 * means the CRR is below the customer's SFS rate and must not be saved.
	 */
	@RequestMapping(value = "/checkCrrRates", method = RequestMethod.POST)
	public @ResponseBody SfsRateResultBean checkCrrRates(@RequestBody SfsRateCheckBean bean) {
		try {
			return sfsRateService.checkCrrRates(bean);
		} catch (Exception e) {
			LOGGER.error("Error in checkCrrRates()", e);
			// A failure here must not stop the user from saving.
			SfsRateResultBean result = new SfsRateResultBean();
			result.setSuccess(true);
			return result;
		}
	}

	private SfsRateResultBean failed(String message) {
		SfsRateResultBean result = new SfsRateResultBean();
		result.setSuccess(false);
		result.setMessage(message);
		return result;
	}
}
