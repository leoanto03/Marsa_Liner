package com.feedertech.finance.controlscreen.currency;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/currency")
public class CurrencyController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CurrencyController.class);
	@Autowired
	private CurrencyService currencyService;

	// Getting List

	@RequestMapping("/list")
	// @PreAuthorize("hasRole('F0012_L')")
	public @ResponseBody CurrencyResultBean getCurrencyList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		CurrencyResultBean objCurrencyResultBean = new CurrencyResultBean();

		if (offset < 5000) {
			try {
				objCurrencyResultBean.setlCurrencyBean(currencyService.getCurrencyList(limit, offset));
				objCurrencyResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objCurrencyResultBean;
	}

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody CurrencyResultBean addCostCentre(@RequestBody CurrencyBean objCurrencyBean) throws CustomException {
		CurrencyResultBean objCurrencyResultBean = new CurrencyResultBean();
		try {

			objCurrencyResultBean = currencyService.addcurrency(objCurrencyBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return objCurrencyResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteConfignee(@RequestBody String currencyCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = currencyService.deleteCurrency(currencyCode);
		return isDeleted;
	}

	/*
	 * // delete
	 * 
	 * @RequestMapping(value = "/delete") public @ResponseBody boolean
	 * deleteConfignee(@RequestParam("currencyCode") String currencyCode) throws
	 * CustomException { boolean isDeleted = false; try { isDeleted =
	 * currencyService.deleteCurrency(currencyCode); } catch (Exception e) {
	 * //LOGGER.error("Error", e); throw new CustomException(); }
	 * 
	 * return isDeleted; }
	 */

	// update

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateCurrency(@RequestBody CurrencyBean objCurrencyBean) throws CustomException {
		boolean isSuccess = false;
		CurrencyResultBean objCurrencyResultBean = new CurrencyResultBean();
		try {

			isSuccess = currencyService.updateCurrency(objCurrencyBean);
			objCurrencyResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody CurrencyResultBean exportExcel( HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CurrencyResultBean reportBuilderResultBean = new CurrencyResultBean();
		try {
			currencyService.excellexport(ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

}
