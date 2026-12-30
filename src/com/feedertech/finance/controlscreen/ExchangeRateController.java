package com.feedertech.finance.controlscreen;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/exchangerate")
public class ExchangeRateController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ExchangeRateController.class);

	@Autowired
	private ExchangeRateService exchangeRateService;

	@RequestMapping("/list")
	public @ResponseBody ExchangeRateResultBean getExchangeRateList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		ExchangeRateResultBean objExchangeRateResultBean = new ExchangeRateResultBean();
		try {
			objExchangeRateResultBean.setlExchangeRateBean(exchangeRateService.getExchangeRateList(limit, offset));
			objExchangeRateResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objExchangeRateResultBean;
	}

	@RequestMapping("/getCurrencyList")
	public @ResponseBody ExchangeRateResultBean getCurrencyList() throws CustomException {
		ExchangeRateResultBean objBean = null;
		try {
			objBean = exchangeRateService.getCurrencyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/getBookCurrencyList")
	public @ResponseBody ExchangeRateResultBean getBookCurrencyList() throws CustomException {
		ExchangeRateResultBean objBean = null;
		try {
			objBean = exchangeRateService.getBookCurrencyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/save")
	public @ResponseBody boolean saveExchangeRateData(@RequestBody ExchangeRateBean objExchangeRateBean) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		ExchangeRateResultBean objExchangeRateResultBean = new ExchangeRateResultBean();
		try {

			isSuccess = exchangeRateService.saveExchangeRateData(objExchangeRateBean, userId);
			objExchangeRateResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateExchangeRateData(@RequestBody ExchangeRateBean objExchangeRateBean) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		ExchangeRateResultBean objExchangeRateResultBean = new ExchangeRateResultBean();
		try {

			isSuccess = exchangeRateService.updateExchangeRateData(objExchangeRateBean, userId);
			objExchangeRateResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getExchangeRateListOnEdit")
	public @ResponseBody ExchangeRateBean getExchangeRateEditList(@RequestBody String exchangeRateCode) throws Exception {
		ExchangeRateBean objRateBean = new ExchangeRateBean();
		objRateBean = exchangeRateService.getExchangeRateEditList(exchangeRateCode);

		return objRateBean;
	}

	@RequestMapping("/copyExgRate")
	public @ResponseBody boolean copyExchangeRate(@RequestBody ExchangeRateBean objExchangeRateBean) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		ExchangeRateResultBean objExchangeRateResultBean = new ExchangeRateResultBean();
		try {

			isSuccess = exchangeRateService.copyExchangeRate(objExchangeRateBean, userId);
			objExchangeRateResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteExchangeRate(@RequestBody String eRCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = exchangeRateService.deleteExchangeRate(eRCode);
		return isDeleted;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody BasicResultBean uploadFile(MultipartFile file) throws CustomException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		ExchangeRateResultBean objExchangeRateResultBean = new ExchangeRateResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					exchangeRateService.uploadFile(file);
					objBasicResultBean.setSuccess(true);
				} else {
					objBasicResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objBasicResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBasicResultBean;
	}
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody ExchangeRateResultBean exportExcel( HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ExchangeRateResultBean reportBuilderResultBean = new ExchangeRateResultBean();
		try {
			exchangeRateService.excellexport(ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
}