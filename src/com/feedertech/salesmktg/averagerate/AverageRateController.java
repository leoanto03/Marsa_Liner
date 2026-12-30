package com.feedertech.salesmktg.averagerate;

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
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/averagerate")
public class AverageRateController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AverageRateController.class);

	@Autowired
	private AverageRateService averageRateService;

	// Populate Grid
	@RequestMapping("/list")
	public @ResponseBody AverageRateResultBean AverageRateList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		AverageRateResultBean objAverageRateResultBean = new AverageRateResultBean();
		if (offset < 5000) {
			try {
				objAverageRateResultBean.setlAverageRateBean(averageRateService.getAverageRateList(limit, offset));
				objAverageRateResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objAverageRateResultBean;
	}
	
	@RequestMapping("/getlist")
	public @ResponseBody AverageRateResultBean AverageRateNewList(@RequestBody AverageRateBean objWholeData) throws CustomException {
		AverageRateResultBean objAverageRateResultBean = new AverageRateResultBean();
			try {
				objAverageRateResultBean.setlAverageRateBean(averageRateService.AverageRateNewList(objWholeData));
				objAverageRateResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		return objAverageRateResultBean;
	}

	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
	public @ResponseBody AverageRateResultBean excelExport(@RequestBody AverageRateBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		AverageRateResultBean averageRateResultBean = new AverageRateResultBean();
		try {
			averageRateResultBean.setlAverageRateBean(averageRateService.AverageRateNewList(objWholeData));
			averageRateService.excelExport( ConfigurationProps.exportFilesPath, averageRateResultBean.getlAverageRateBean(),objWholeData.getFilename());

			averageRateResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return averageRateResultBean;
	}
	
	
	// Fetching Port Dropdown
	@RequestMapping("/getpol")
	public @ResponseBody List getPol() throws CustomException {
		List sAvgrate = new ArrayList();
		try {
			sAvgrate = averageRateService.getPol();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sAvgrate;
	}

	// Fetching Port Dropdown
	@RequestMapping("/getpod")
	public @ResponseBody List getPod() throws CustomException {
		List spod = new ArrayList();
		try {
			spod = averageRateService.getPod();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return spod;
	}

	// Save
	@RequestMapping(value = "/add")
	public @ResponseBody boolean addAverageRate(@RequestBody AverageRate objWholeData) throws Exception {
		boolean isAdded = false;
		try {
			isAdded = averageRateService.addAverageRate(objWholeData);
			return isAdded;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
	}

	// Delete
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteAverageRate(@RequestBody String averagecode) throws Exception {
		boolean isDeleted = false;
		isDeleted = averageRateService.deleteAverageRate(averagecode);
		return isDeleted;
	}

	// Edit
	@RequestMapping(value = "/edit")
	public @ResponseBody AverageRateBean editAverageRate(@RequestBody String averagecode) throws Exception {
		try {
			return averageRateService.editAverageRate(averagecode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	// Update
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateAverageRate(@RequestBody AverageRate objWholeData) throws Exception {
		boolean isAdded = false;
		try {
			isAdded = averageRateService.updateAverageRate(objWholeData);
			return isAdded;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
	}
}
