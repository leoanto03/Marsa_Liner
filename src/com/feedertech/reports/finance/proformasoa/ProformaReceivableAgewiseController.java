package com.feedertech.reports.finance.proformasoa;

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
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/proformaReceivable")
public class ProformaReceivableAgewiseController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProformaReceivableAgewiseController.class);

	@Autowired
	private ProformaReceivableAgewiseService objReceivableAgewiseService;

	@RequestMapping(value = "/getArAgewiseHdr", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean getArAgewiseHdr(@RequestBody ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		ProformaReceivableAgewiseResultBean objProformaReceivableAgewiseResultBean = new ProformaReceivableAgewiseResultBean();
		try {
			try {
				
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objProformaReceivableAgewiseBean.setUserId(userId);
				objProformaReceivableAgewiseBean.setAgent(isAgent);
				
				lReceivableAgewiseHdrList = objReceivableAgewiseService.getReceivableAgewiseHdr(objProformaReceivableAgewiseBean);
				objProformaReceivableAgewiseResultBean.setlReceivableAgewiseHdrList(lReceivableAgewiseHdrList);
				
				objProformaReceivableAgewiseResultBean.setSuccess(true);
				objProformaReceivableAgewiseResultBean.setUserId(userId);
				
				//objProformaReceivableAgewiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objProformaReceivableAgewiseResultBean;
	}

	@RequestMapping(value = "/getArAgewiseDtl", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean getArAgewiseDtl(@RequestBody ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseDtlList = new ArrayList<>();
		ProformaReceivableAgewiseResultBean objProformaReceivableAgewiseResultBean = new ProformaReceivableAgewiseResultBean();
		try {
			try {
				lReceivableAgewiseDtlList = objReceivableAgewiseService.getArAgewiseDtl(objProformaReceivableAgewiseBean);
				objProformaReceivableAgewiseResultBean.setlReceivableAgewiseDtlList(lReceivableAgewiseDtlList);
				objProformaReceivableAgewiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objProformaReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objProformaReceivableAgewiseResultBean;
	}

	@RequestMapping(value = "/exportARAgewiseExcel", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean exportARAgewiseExcel(@RequestBody ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		ProformaReceivableAgewiseResultBean objProformaReceivableAgewiseResultBean = new ProformaReceivableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objProformaReceivableAgewiseBean.setUserId(userId);
				objProformaReceivableAgewiseBean.setAgent(isAgent);
				
				isSuccess = objReceivableAgewiseService.exportARAgewiseExcel(ConfigurationProps.exportFilesPath, objProformaReceivableAgewiseBean);
				objProformaReceivableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objProformaReceivableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objProformaReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/exportARReceivableAgewiseSecondary", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean exportARReceivableAgewiseSecondary(@RequestBody ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		ProformaReceivableAgewiseResultBean objProformaReceivableAgewiseResultBean = new ProformaReceivableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objProformaReceivableAgewiseBean.setUserId(userId);
				objProformaReceivableAgewiseBean.setAgent(isAgent);
				
				isSuccess = objReceivableAgewiseService.exportARReceivableAgewiseSecondary(ConfigurationProps.exportFilesPath, objProformaReceivableAgewiseBean);
				objProformaReceivableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objProformaReceivableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objProformaReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/exportARReceivableAgewiseFormat3", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean exportARReceivableAgewiseFormat3(@RequestBody ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		ProformaReceivableAgewiseResultBean objProformaReceivableAgewiseResultBean = new ProformaReceivableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objProformaReceivableAgewiseBean.setUserId(userId);
				objProformaReceivableAgewiseBean.setAgent(isAgent);
				isSuccess = objReceivableAgewiseService.exportARReceivableAgewiseFormat3(ConfigurationProps.exportFilesPath, objProformaReceivableAgewiseBean);
				objProformaReceivableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objProformaReceivableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objProformaReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value="/saveReceivableForeCasting" ,method=RequestMethod.POST)
	public  @ResponseBody  ProformaReceivableAgewiseResultBean saveReceivableForeCasting(@RequestBody ProformaReceivableAgewiseResultBean agewiseResultBean){
		System.out.println(agewiseResultBean.getFromDate());
		ProformaReceivableAgewiseResultBean resultBean =new ProformaReceivableAgewiseResultBean();
		resultBean=objReceivableAgewiseService.saveReceivableForeCasting(agewiseResultBean);
		return resultBean;
	}
	
	@RequestMapping(value = "/getArAgewiseHdrForEntry", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean getArAgewiseHdrForEntry(@RequestBody ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		ProformaReceivableAgewiseResultBean objProformaReceivableAgewiseResultBean = new ProformaReceivableAgewiseResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			boolean isAgent = userDetails.isAgent();
			String userId = userDetails.getUserId();
			objProformaReceivableAgewiseBean.setUserId(userId);
			objProformaReceivableAgewiseBean.setAgent(isAgent);
			
			try {
				lReceivableAgewiseHdrList = objReceivableAgewiseService.getArAgewiseHdrForEntry(objProformaReceivableAgewiseBean);
				objProformaReceivableAgewiseResultBean.setlReceivableAgewiseHdrList(lReceivableAgewiseHdrList);
				objProformaReceivableAgewiseResultBean.setSuccess(true);
				objProformaReceivableAgewiseResultBean.setUserId(userId);
				
			} catch (Exception e) {
				objProformaReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objProformaReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/getArAgewiseHdrForEntryProject", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean getArAgewiseHdrForEntryProject(@RequestBody ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		ProformaReceivableAgewiseResultBean objProformaReceivableAgewiseResultBean = new ProformaReceivableAgewiseResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			boolean isAgent = userDetails.isAgent();
			String userId = userDetails.getUserId();
			objProformaReceivableAgewiseBean.setUserId(userId);
			objProformaReceivableAgewiseBean.setAgent(isAgent);
			
			try {
				lReceivableAgewiseHdrList = objReceivableAgewiseService.getArAgewiseHdrForEntryProject(objProformaReceivableAgewiseBean);
				objProformaReceivableAgewiseResultBean.setlReceivableAgewiseHdrList(lReceivableAgewiseHdrList);
				objProformaReceivableAgewiseResultBean.setSuccess(true);
				objProformaReceivableAgewiseResultBean.setUserId(userId);
				
			} catch (Exception e) {
				objProformaReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objProformaReceivableAgewiseResultBean;
	}
	
	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody ProformaReceivableAgewiseResultBean exportExcel(@RequestBody ProformaReceivableAgewiseResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ProformaReceivableAgewiseResultBean reportBuilderResultBean = new ProformaReceivableAgewiseResultBean();
		try {
			objReceivableAgewiseService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	// UPLOAD FILE
	@RequestMapping("/uploadfile")
	public @ResponseBody ProformaReceivableAgewiseResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String companyCode,@RequestParam String fromDate)
			throws CustomException {
		ProformaReceivableAgewiseResultBean bookingRequest = new ProformaReceivableAgewiseResultBean();
		String errorMessage = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					errorMessage = objReceivableAgewiseService.uploadFile(file , companyCode , fromDate);
					if (errorMessage.isEmpty()) {
						bookingRequest.setSuccess(true);
					} else {
						bookingRequest.setMessage(errorMessage);
						bookingRequest.setSuccess(false);
					}
				} else {
					bookingRequest.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				bookingRequest.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequest;
	}
	
}
