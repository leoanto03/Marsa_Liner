package com.feedertech.operations.loading.transhipmentLoadingSummary;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/transLoadingSummaryController")
public class TransShimpentLoadingSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransShimpentLoadingSummaryController.class);

	@Autowired
	private TranshipmentLoadingSummaryService TranshipmentLoadingSummaryService;

	@RequestMapping("/getVessel")
	public @ResponseBody TransshipmentLoadingSummaryResultBean getVessel() throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();

		try {
			objBean = TranshipmentLoadingSummaryService.getvessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getPort")
	public @ResponseBody TransshipmentLoadingSummaryResultBean getPort() throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();

		try {
			objBean = TranshipmentLoadingSummaryService.getPort();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getCustomer")
	public @ResponseBody TransshipmentLoadingSummaryResultBean getCustomer() throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();

		try {
			objBean = TranshipmentLoadingSummaryService.getCustomer();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getvoyage")
	public @ResponseBody TransshipmentLoadingSummaryResultBean getvoyage(@RequestParam String vesselId) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();

		try {
			objBean = TranshipmentLoadingSummaryService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getDpwEdiTxtFile")
	public @ResponseBody TransshipmentLoadingSummaryResultBean getDpwEdiTxtFile(
			@RequestBody TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, HttpServletRequest request, HttpServletResponse response)
					throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		List<TranshipmentLoadingSummaryDTO> lList = new ArrayList<TranshipmentLoadingSummaryDTO>();
		try {
			System.out.println("test");
			String sFileName = TranshipmentLoadingSummaryService.getDpwEdiTxtFile(objTranshipmentLoadingSummaryDTO,
					ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDpwEdiTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}

	@RequestMapping("/getDischargeTxtFile")
	public @ResponseBody TransshipmentLoadingSummaryResultBean getDischargeTxtFile(
			@RequestBody TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, HttpServletRequest request, HttpServletResponse response)
					throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		List<TranshipmentLoadingSummaryDTO> lList = new ArrayList<TranshipmentLoadingSummaryDTO>();
		try {
			System.out.println("test");
			String sFileName = TranshipmentLoadingSummaryService.getDischargeTxtFile(objTranshipmentLoadingSummaryDTO,
					ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}

	@RequestMapping("/exportCSV")
	public @ResponseBody TransshipmentLoadingSummaryResultBean exportCSV(@RequestBody TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TransshipmentLoadingSummaryResultBean objBean = new TransshipmentLoadingSummaryResultBean();
		try {

			String sFileName = TranshipmentLoadingSummaryService.exportCSV(objTranshipmentLoadingSummaryDTO, ConfigurationProps.exportFilesPath);
			objBean.setFileName(ConfigurationProps.exportFilesPath + "/" + sFileName);
			objBean.setSuccess(true);
			// objBean.setFileName(sFileName);
		} catch (Exception e) {
			//LOGGER.error("Error in getDischargeTxtFile", e);
			throw new CustomException();
		}
		return objBean;

	}
}
