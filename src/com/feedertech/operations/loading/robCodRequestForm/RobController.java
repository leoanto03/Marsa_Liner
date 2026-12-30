package com.feedertech.operations.loading.robCodRequestForm;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.country.CountryController;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/robcod")
public class RobController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CountryController.class);

	@Autowired
	private RobService distanceService;

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody RobResultBean addDistance(@RequestBody RobBean objDistanceBean) throws CustomException {
		boolean isSuccess = false;
		RobResultBean objDistanceResultBean = new RobResultBean();
		try {

			objDistanceResultBean = distanceService.addDistance(objDistanceBean);
			if (objDistanceResultBean.getRobNo() > 0)
			{
				isSuccess =true;
			System.out.println("Result" + isSuccess);
			objDistanceResultBean.setSuccess(isSuccess);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objDistanceResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody RobBean editRobValues(@RequestBody String robNo) throws CustomException {
		RobBean robList = new RobBean();
		try {
			robList = distanceService.getrobValues(robNo);
			robList.setEdit(true);
		} catch (Exception e) {
			robList.setEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return robList;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody RobResultBean updateDistance(@RequestBody RobBean updateRowData) throws CustomException {
		boolean isSuccess = false;
		RobResultBean objDistanceResultBean = new RobResultBean();
		try {

			objDistanceResultBean = distanceService.updateRob(updateRowData);
//			objDistanceResultBean.setSuccess(isSuccess);

		}
		catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return objDistanceResultBean;
	}

	// Getting List 

	@RequestMapping("/list")
	public @ResponseBody RobResultBean getRobList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		RobResultBean objDistanceResultBean = new RobResultBean();

		if (offset < 5000) {
			try {
				objDistanceResultBean.setlRobBean(distanceService.getRobList(limit, offset));
				objDistanceResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDistanceResultBean;
	}

	/*// Type Drop Down

	@RequestMapping("/getPort")
	public @ResponseBody RobResultBean getPort() throws CustomException {
		RobResultBean objBean = null;
		try {
			objBean = distanceService.getPort();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}
*/
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteRob(@RequestBody String dNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = distanceService.deleteRob(dNo);
		return isDeleted;
	}
	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("robId") String robId, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		try {
			 
//			String path = ConfigurationProps.exportFilesPath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
//			String filepath = ConfigurationProps.quotationFilesPath+"/"+disbursementId;
			
			String filepath = ConfigurationProps.exportFilesPath;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			distanceService.insertFiles(robId, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	
	@RequestMapping("/getdropList")
	public @ResponseBody RobResultBean getdropdown() throws Exception {
		RobResultBean ResultBean = null;

		try {
			
			ResultBean = new RobResultBean();
			
			
			ResultBean = distanceService.getdropdown();
		

			
		} catch (CustomException e) {

			e.printStackTrace();
		}
		return ResultBean;

	}
	
	@RequestMapping("/requestForReport")
	public @ResponseBody RobResultBean requestForCorrection(@RequestBody RobReportBean obj) throws CustomException {
		RobResultBean objResultBean = new RobResultBean();
		try {
			objResultBean.setGetreportList(distanceService.requestForCorrection(obj)) ;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objResultBean;
	}
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody RobResultBean exportExcel(@RequestBody RobReportBean objCorrection, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		RobResultBean reportBuilderResultBean = new RobResultBean();
		RobResultBean objWholeData = new RobResultBean();
		objWholeData.setMessage("ExcelDetail");
		try {
			distanceService.excellexport(objWholeData,ConfigurationProps.exportFilesPath,objCorrection);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping("/voyagePort")
	public @ResponseBody RobResultBean getVoyagePort(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		RobResultBean objBean = new RobResultBean();
		List vessellIst = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			objBean = distanceService.getVoyagePortList(voyageCode, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}


}
