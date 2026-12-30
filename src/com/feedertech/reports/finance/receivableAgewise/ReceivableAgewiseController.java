package com.feedertech.reports.finance.receivableAgewise;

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
@RequestMapping(value = "app/arAgewise")
public class ReceivableAgewiseController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ReceivableAgewiseController.class);

	@Autowired
	private ReceivableAgewiseService objReceivableAgewiseService;

	// User Type scope (Agent / Principal / Both), shared with SOA Customer
	@Autowired
	private com.feedertech.finance.reports.receivable.SoaAgentScope soaAgentScope;

	@RequestMapping(value = "/getArAgewiseHdr", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean getArAgewiseHdr(@RequestBody ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		ReceivableAgewiseResultBean objReceivableAgewiseResultBean = new ReceivableAgewiseResultBean();
		try {
			try {
				
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objReceivableAgewiseBean.setUserId(userId);
				objReceivableAgewiseBean.setAgent(isAgent);
				
				lReceivableAgewiseHdrList = soaAgentScope.run(objReceivableAgewiseBean.getUserType(), objReceivableAgewiseBean.getAgentGroup(),
							() -> objReceivableAgewiseService.getReceivableAgewiseHdr(objReceivableAgewiseBean));
				objReceivableAgewiseResultBean.setlReceivableAgewiseHdrList(lReceivableAgewiseHdrList);
				
				objReceivableAgewiseResultBean.setSuccess(true);
				objReceivableAgewiseResultBean.setUserId(userId);
				
				//objReceivableAgewiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objReceivableAgewiseResultBean;
	}

	@RequestMapping(value = "/getArAgewiseDtl", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean getArAgewiseDtl(@RequestBody ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseDtlList = new ArrayList<>();
		ReceivableAgewiseResultBean objReceivableAgewiseResultBean = new ReceivableAgewiseResultBean();
		try {
			try {
				lReceivableAgewiseDtlList = soaAgentScope.run(objReceivableAgewiseBean.getUserType(), objReceivableAgewiseBean.getAgentGroup(),
							() -> objReceivableAgewiseService.getArAgewiseDtl(objReceivableAgewiseBean));
				objReceivableAgewiseResultBean.setlReceivableAgewiseDtlList(lReceivableAgewiseDtlList);
				objReceivableAgewiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objReceivableAgewiseResultBean;
	}

	@RequestMapping(value = "/exportARAgewiseExcel", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean exportARAgewiseExcel(@RequestBody ReceivableAgewiseBean objReceivableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		ReceivableAgewiseResultBean objReceivableAgewiseResultBean = new ReceivableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objReceivableAgewiseBean.setUserId(userId);
				objReceivableAgewiseBean.setAgent(isAgent);
				
				isSuccess = soaAgentScope.run(objReceivableAgewiseBean.getUserType(), objReceivableAgewiseBean.getAgentGroup(),
							() -> objReceivableAgewiseService.exportARAgewiseExcel(ConfigurationProps.exportFilesPath, objReceivableAgewiseBean));
				objReceivableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objReceivableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/exportARReceivableAgewiseSecondary", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean exportARReceivableAgewiseSecondary(@RequestBody ReceivableAgewiseBean objReceivableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		ReceivableAgewiseResultBean objReceivableAgewiseResultBean = new ReceivableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objReceivableAgewiseBean.setUserId(userId);
				objReceivableAgewiseBean.setAgent(isAgent);
				
				isSuccess = soaAgentScope.run(objReceivableAgewiseBean.getUserType(), objReceivableAgewiseBean.getAgentGroup(),
							() -> objReceivableAgewiseService.exportARReceivableAgewiseSecondary(ConfigurationProps.exportFilesPath, objReceivableAgewiseBean));
				objReceivableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objReceivableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/exportARReceivableAgewiseFormat3", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean exportARReceivableAgewiseFormat3(@RequestBody ReceivableAgewiseBean objReceivableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		ReceivableAgewiseResultBean objReceivableAgewiseResultBean = new ReceivableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				boolean isAgent = userDetails.isAgent();
				String userId = userDetails.getUserId();
				objReceivableAgewiseBean.setUserId(userId);
				objReceivableAgewiseBean.setAgent(isAgent);
				isSuccess = soaAgentScope.run(objReceivableAgewiseBean.getUserType(), objReceivableAgewiseBean.getAgentGroup(),
						() -> objReceivableAgewiseService.exportARReceivableAgewiseFormat3(ConfigurationProps.exportFilesPath, objReceivableAgewiseBean));
				objReceivableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objReceivableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value="/saveReceivableForeCasting" ,method=RequestMethod.POST)
	public  @ResponseBody  ReceivableAgewiseResultBean saveReceivableForeCasting(@RequestBody ReceivableAgewiseResultBean agewiseResultBean){
		System.out.println(agewiseResultBean.getFromDate());
		ReceivableAgewiseResultBean resultBean =new ReceivableAgewiseResultBean();
		resultBean=objReceivableAgewiseService.saveReceivableForeCasting(agewiseResultBean);
		return resultBean;
	}
	
	@RequestMapping(value = "/getArAgewiseHdrForEntry", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean getArAgewiseHdrForEntry(@RequestBody ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		ReceivableAgewiseResultBean objReceivableAgewiseResultBean = new ReceivableAgewiseResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			boolean isAgent = userDetails.isAgent();
			String userId = userDetails.getUserId();
			objReceivableAgewiseBean.setUserId(userId);
			objReceivableAgewiseBean.setAgent(isAgent);
			
			try {
				lReceivableAgewiseHdrList = objReceivableAgewiseService.getArAgewiseHdrForEntry(objReceivableAgewiseBean);
				objReceivableAgewiseResultBean.setlReceivableAgewiseHdrList(lReceivableAgewiseHdrList);
				objReceivableAgewiseResultBean.setSuccess(true);
				objReceivableAgewiseResultBean.setUserId(userId);
				
			} catch (Exception e) {
				objReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/getArAgewiseHdrForEntryProject", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean getArAgewiseHdrForEntryProject(@RequestBody ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		ReceivableAgewiseResultBean objReceivableAgewiseResultBean = new ReceivableAgewiseResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			boolean isAgent = userDetails.isAgent();
			String userId = userDetails.getUserId();
			objReceivableAgewiseBean.setUserId(userId);
			objReceivableAgewiseBean.setAgent(isAgent);
			
			try {
				lReceivableAgewiseHdrList = objReceivableAgewiseService.getArAgewiseHdrForEntryProject(objReceivableAgewiseBean);
				objReceivableAgewiseResultBean.setlReceivableAgewiseHdrList(lReceivableAgewiseHdrList);
				objReceivableAgewiseResultBean.setSuccess(true);
				objReceivableAgewiseResultBean.setUserId(userId);
				
			} catch (Exception e) {
				objReceivableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objReceivableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/getPayerSoaBreakup", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean getPayerSoaBreakup(@RequestBody ReceivableAgewiseBean bean) {
		ReceivableAgewiseResultBean result = new ReceivableAgewiseResultBean();
		try {
			result = objReceivableAgewiseService.getPayerSoaBreakup(bean);
		} catch (Exception e) {
			result.setSuccess(false);
		}
		return result;
	}

	@RequestMapping(value = "/exportPayerSoaBreakup", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean exportPayerSoaBreakup(@RequestBody ReceivableAgewiseBean bean,
			HttpServletRequest request, HttpServletResponse response) {
		ReceivableAgewiseResultBean result = new ReceivableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				bean.setUserId(userDetails.getUserId());
				bean.setAgent(userDetails.isAgent());
				isSuccess = objReceivableAgewiseService.exportPayerSoaBreakup(ConfigurationProps.exportFilesPath, bean);
				result.setSuccess(isSuccess);
			} catch (Exception e) {
				result.setSuccess(false);
				throw new CustomException();
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return result;
	}

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody ReceivableAgewiseResultBean exportExcel(@RequestBody ReceivableAgewiseResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ReceivableAgewiseResultBean reportBuilderResultBean = new ReceivableAgewiseResultBean();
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
	public @ResponseBody ReceivableAgewiseResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String companyCode,@RequestParam String fromDate)
			throws CustomException {
		ReceivableAgewiseResultBean bookingRequest = new ReceivableAgewiseResultBean();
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
