package com.feedertech.commercial.bunkerRate;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "bunkerRate")
public class BunkerRateController {

	private static Logger LOGGER = LoggerFactory.getLogger(BunkerRateController.class);

	@Autowired
	BunkerRateService objBunkerRateService;

	@RequestMapping(value = "/list")
	public @ResponseBody BunkerRateResultBean getBunkerRateList() throws CustomException {

		BunkerRateResultBean objBunkerRateResultBean = null;

		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean.setlBunkerRate(objBunkerRateService.getBunkerRateList());
			objBunkerRateResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerRateResultBean;

	}

	@RequestMapping(value = "/getSupplierName")
	public @ResponseBody BunkerRateResultBean getSupplierName() throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean.setSupplierName(objBunkerRateService.getSupplierName());
			objBunkerRateResultBean.setSuccess(true);

		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerRateResultBean;

	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody BunkerRateResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("bunkerCode") String bunkerCode, HttpServletRequest request) throws CustomException {
		BunkerRateResultBean objBunkerPlattsResultBean= new BunkerRateResultBean();
		try {

			long maxSize = (long) (10 * 1024 * 1024);
			if (file.getSize() > maxSize) {
				throw new CustomException("File size exceeds 10 MB");
			}

			String originalName = FileNameUtil.sanitize(file.getOriginalFilename());
			String extension = originalName.substring(originalName.lastIndexOf(".")).toLowerCase();

			List<String> allowedExtensions = Arrays.asList(".pdf", ".xlsx", ".xls", ".png", ".jpg", ".jpeg", ".msg", ".eml");
			if (!allowedExtensions.contains(extension)) {
				throw new CustomException("Invalid file format.");
			}

			String filepath = ConfigurationProps.exportFilesPath+"/"+bunkerCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdirs();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			objBunkerRateService.insertFiles(bunkerCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
			objBunkerPlattsResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBunkerPlattsResultBean.setSuccess(false);
		}
		return objBunkerPlattsResultBean;
	}

	@RequestMapping(value = "/getBunkerList")
	public @ResponseBody BunkerRateResultBean getBunkerRequest() throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean.setBunkerRequest(objBunkerRateService.getBunkerRequest());
			objBunkerRateResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerRateResultBean;

	}

//	@RequestMapping(value = "/add", method = RequestMethod.POST)
//	public @ResponseBody BunkerRateResultBean addBunkerRate(@RequestBody BunkerRateBean objBunkerRateBean) throws CustomException {
//		BunkerRateResultBean objBunkerRateResultBean = null;
//
//		boolean isSuccess = false;
//		try {
//			objBunkerRateResultBean = new BunkerRateResultBean();
//			isSuccess = objBunkerRateService.addBunkerRate(objBunkerRateBean);
//			objBunkerRateResultBean.setSuccess(isSuccess);
//		} catch (Exception e) {
//
//			//LOGGER.error("Error", e);
//			throw new CustomException();
//
//		}
//
//		return objBunkerRateResultBean;
//
//	}
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	@ResponseBody
	public BunkerRateResultBean addBunkerRate(
	        @RequestBody BunkerRateBean objBunkerRateBean) throws CustomException {

	    BunkerRateResultBean result = new BunkerRateResultBean();

	    boolean isSuccess = objBunkerRateService.addBunkerRate(objBunkerRateBean);
	    //boolean isSuccess = false;


	    result.setSuccess(isSuccess);

	    if (isSuccess) {
	        result.setBunkerRate(objBunkerRateBean); // 🔥 SAME bean, now populated
	    }

	    return result;
	}

	

	@RequestMapping(value = "/onChangeSuppName", method = RequestMethod.GET)
	public @ResponseBody BunkerRateBean onChangeSupplier(@RequestParam("supplierName") String supplierName) throws CustomException {
		BunkerRateBean onChangeSupplier = null;
		try {
			onChangeSupplier = new BunkerRateBean();
			onChangeSupplier = objBunkerRateService.onChangeSupplier(supplierName);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return onChangeSupplier;
	}

	@RequestMapping(value = "/getBunkerRequestDetails")
	public @ResponseBody BunkerRateBean getBunkerRequestDetails(@RequestParam("bunkerRequestNo") String bunkerRequestNo) {
		BunkerRateBean objBean = new BunkerRateBean();
		try {

			objBean = objBunkerRateService.getBunkerRequestDetails(bunkerRequestNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return objBean;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody BunkerRateResultBean deleteQuotation(@RequestBody String QuotationId) throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		BunkerRateBean objBunkerRateBean = null;

		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateBean = new BunkerRateBean();
			objBunkerRateBean = objBunkerRateService.delete(QuotationId);
			objBunkerRateResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerRateResultBean;

	}

	@RequestMapping("/edit")
	public @ResponseBody BunkerRateBean editQuotation(@RequestParam("quotationId") String quotationId) throws CustomException {
		BunkerRateBean objBunkerRateBean = new BunkerRateBean();

		objBunkerRateBean = objBunkerRateService.edit(quotationId);

		return objBunkerRateBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody BunkerRateResultBean updateBunkerRate(@RequestBody BunkerRateBean objBunkerRateBean) throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		boolean isSuccess = false;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			isSuccess = objBunkerRateService.updateBunkerRate(objBunkerRateBean);
			objBunkerRateResultBean.setSuccess(isSuccess);
			 if (isSuccess) {
				 objBunkerRateResultBean.setBunkerRate(objBunkerRateBean); // 🔥 SAME bean, now populated
			    }
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBunkerRateResultBean;
	}
	
	@RequestMapping(value = "/draftupdate", method = RequestMethod.POST)
	public @ResponseBody BunkerRateResultBean draftupdate(@RequestBody BunkerRateBean objBunkerRateBean) throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		boolean isSuccess = false;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			isSuccess = objBunkerRateService.draftupdate(objBunkerRateBean);
			objBunkerRateResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBunkerRateResultBean;
	}

	@RequestMapping(value = "/uploadfile")
	public @ResponseBody BunkerRateResultBean uploadFile(HttpServletRequest request, HttpServletResponse response, MultipartFile file)
			throws CustomException {
		BunkerRateResultBean bunkerRateResultfile = new BunkerRateResultBean();
		try {
			if (!file.isEmpty()) {
				bunkerRateResultfile = objBunkerRateService.uploadBunkerFile(file, ConfigurationProps.exportFilesPath);
			}
			bunkerRateResultfile.setSuccess(true);
			// patientResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bunkerRateResultfile;
	}

	@RequestMapping(value = "/getBargingFuelType")
	public @ResponseBody BunkerRateResultBean getBargingFuelType(@RequestBody String bunkerNo) throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean.setBargingFuelTypeBean(objBunkerRateService.getBargingFuelType(bunkerNo));
			objBunkerRateResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerRateResultBean;

	}

	@RequestMapping(value = "/getPolList")
	public @ResponseBody BunkerRateResultBean getPolList() throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean = objBunkerRateService.getPolList();
			objBunkerRateResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerRateResultBean;

	}

	@RequestMapping(value = "/draftapproveBunker")
	public @ResponseBody boolean draftapproveBunker(@RequestBody BunkerRateBean BunkerRateBean) throws CustomException {
		boolean isDraft = false;
		try {

			isDraft = objBunkerRateService.draftapproveBunker(BunkerRateBean);

		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isDraft;
	}

	@RequestMapping(value = "/approveBunker")
	public @ResponseBody BunkerRateResultBean approveBunker(@RequestBody BunkerRateBean BunkerRateBean) throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean.setBargingFuelTypeBean(objBunkerRateService.approveBunker(BunkerRateBean));
			if (objBunkerRateResultBean.getBargingFuelTypeBean().isSuccess()) {
				objBunkerRateResultBean.setSuccess(true);				
			}
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			objBunkerRateResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objBunkerRateResultBean;
	}

	@RequestMapping(value = "/bunkerConfirmList")
	public @ResponseBody BunkerRateResultBean getBunkerConfirmList() throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean = objBunkerRateService.getBunkerConfirmList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objBunkerRateResultBean;
	}

	@RequestMapping("/sendMailToBunkerSupplier")
	public @ResponseBody BunkerRateResultBean sendMailToBunkerSupplier(@RequestParam("bunkerConfRefNo") String bunkerConfRefNo,
			HttpServletRequest request) throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		ServletContext context = request.getServletContext();
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean = objBunkerRateService.sendMailToBunkerSupplier(bunkerConfRefNo, context);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objBunkerRateResultBean;
	}

	@RequestMapping("/printbunkerconfirm")
	public ModelAndView printBunkerConfirmation(@RequestParam("bunkerRequestNo") String bunkerRequestNo,
			@RequestParam("quotationId") String quotationId) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String userName = userDetails.getUsername();
		obj = new ModelAndView("commercial/BunkerRate/printBunkerConfirmation");

		BunkerRateBean objBunkerRateBean = new BunkerRateBean();

		objBunkerRateBean = objBunkerRateService.printBunkerConfirmation(bunkerRequestNo, quotationId);

		obj.addObject("bunkerConfirmList", objBunkerRateBean);
		obj.addObject("userName", userName);

		return obj;
	}
	
	@RequestMapping("/search")
	public @ResponseBody BunkerRateResultBean searchlist(@RequestBody BunkerRateBean refbean)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateResultBean refresultbean = null;
		List<BunkerRateBean> searchList = new ArrayList<>();
		try {
			refresultbean = new BunkerRateResultBean();
			refresultbean = objBunkerRateService.searchlist(refbean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return refresultbean; 
	}
	
	
	@RequestMapping(value = "/allbunkerQuoteList")
	public @ResponseBody BunkerRateResultBean getallbunkerQuoteList() throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean = objBunkerRateService.getallbunkerQuoteList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objBunkerRateResultBean;
	}

	@RequestMapping(value = "/requestSurvey", method = RequestMethod.POST)
	public @ResponseBody BunkerRateResultBean requestSurvey(@RequestBody BunkerRateBean objBunkerRateBean) throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = new BunkerRateResultBean();
		try {
			objBunkerRateResultBean = new BunkerRateResultBean();
			objBunkerRateResultBean = objBunkerRateService.requestSurvey(objBunkerRateBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBunkerRateResultBean;
	}
	
	@RequestMapping(value = "/downloadFile", method = RequestMethod.GET)
	public void downloadFile(@RequestParam("filePath") String filePath, @RequestParam("fileName") String fileName,
			HttpServletResponse response) throws Exception {

		if (fileName.contains("..") || filePath.contains("..")) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid path");
			return;
		}

		File file = new File(filePath, fileName);

		if (!file.exists() || !file.isFile()) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found: " + file.getAbsolutePath());
			return;
		}

		String mimeType = URLConnection.guessContentTypeFromName(fileName);
		if (mimeType == null) {
			mimeType = "application/octet-stream";
		}

		response.setContentType(mimeType);
		response.setContentLength((int) file.length());
		response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

		FileInputStream fis = new FileInputStream(file);
		try {
			FileCopyUtils.copy(fis, response.getOutputStream());
		} finally {
			fis.close();
		}
		response.flushBuffer();
	}

	
}
