package com.feedertech.legal.handOverRequest;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping( value ="/app/legal/handOverRequest" )
public class HandOverRequestController {
	
	@Autowired
	private HandOverRequestService service;

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody HandOverRequestBean insert(@RequestBody HandOverRequestBean bean) {
		HandOverRequestBean objBean = new HandOverRequestBean();
		try {
			objBean = service.insert(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objBean;

	}
	
	
	@RequestMapping(value = "/SaveDraft", method = RequestMethod.POST)
	public @ResponseBody HandOverRequestBean SaveDraft(@RequestBody HandOverRequestBean bean) {
		HandOverRequestBean rbean = new HandOverRequestBean();
		try {
			rbean = service.SaveDraft(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;

	}
	 
	
	@RequestMapping(value = "/submit", method = RequestMethod.POST)
	public @ResponseBody HandOverRequestBean sumbit(@RequestBody HandOverRequestBean bean) {
		HandOverRequestBean objBean = new HandOverRequestBean();
		try {
			objBean = service.sumbit(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objBean;

	}
	

	@RequestMapping("/list")
	public List<HandOverRequestBean> getList() {
		List<HandOverRequestBean> bean = new ArrayList<>();
		bean = service.getList();
		return bean;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody HandOverRequestBean getedit(@RequestParam("sno") Integer sno) {
		HandOverRequestBean bean = new HandOverRequestBean();
		try {
			bean = service.getEdit(sno);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody HandOverRequestBean update(@RequestBody HandOverRequestBean bean) {
		HandOverRequestBean obean = new HandOverRequestBean();
		try {
			obean = service.update(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obean;
	}

	
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody Integer id) {
	    try {
	        return service.delete(id);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	
	@RequestMapping(value = "/view", method = RequestMethod.GET)
	public @ResponseBody HandOverRequestBean getView(@RequestParam("sno") Integer id) {
		HandOverRequestBean bean = new HandOverRequestBean();
		try {
			bean = service.getView(id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;

	}
	
	
/// DD			
	 
//	@RequestMapping(value = "/dropDownList", method = RequestMethod.GET)
//	public @ResponseBody HandOverRequestBean getDropDownList() {
//
//		List preActiveAgent = new ArrayList();
//		HandOverRequestBean dropdownbean = new HandOverRequestBean();
//		try {
//
//			dropdownbean.setPreActiveAgentList(service.getPreActiveAgentList());
//			dropdownbean.setActiveAgentList(service.getActiveAgentList());
//			dropdownbean.setIsSuccess(true);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return dropdownbean;
//	}
//	
	
	@RequestMapping(value = "/dropDownList", method = RequestMethod.GET)
	public @ResponseBody HandOverRequestBean getDropDownList() {
	    HandOverRequestBean dropdownbean = new HandOverRequestBean();
	    try {
	        dropdownbean.setPreActiveAgentList(service.getPreActiveAgentList());
	        dropdownbean.setActiveAgentList(service.getActiveAgentList());
	        
	        
	        dropdownbean.setCountryList(service.getCountryList()); 
	        
	        dropdownbean.setIsSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return dropdownbean;
	}
	
//reasonChange
	
	@RequestMapping(value = "/reasonChange", method = RequestMethod.GET)
	public @ResponseBody HandOverRequestBean getReasonChangeList() {

		List reasonChange = new ArrayList();
		HandOverRequestBean dropdownbean = new HandOverRequestBean();
		try {

			dropdownbean.setReasonChangeList(service.getReasonChangeList());
			
			dropdownbean.setIsSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return dropdownbean;
	}

	@RequestMapping(value = "/getPreActive", method = RequestMethod.GET)
	public @ResponseBody HandOverRequestBean getAgentDetails(@RequestParam("preAgtId") String preAgtId) {
		HandOverRequestBean bean = new HandOverRequestBean();
		try {
			bean = service.getPreActive(preAgtId);
			bean.setIsSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setIsSuccess(false);
			bean.setMessage("Error fetching agent details");
		}
		return bean;
	}

	@RequestMapping(value = "/getActive", method = RequestMethod.GET)
	public @ResponseBody HandOverRequestBean getAgentDetail(@RequestParam("agtId") String agtId) {
		HandOverRequestBean bean = new HandOverRequestBean();
		try {
			bean = service.getActive(agtId);
			bean.setIsSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setIsSuccess(false);
			bean.setMessage("Error fetching agent details");
		}
		return bean;
	}
	
	

	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public @ResponseBody HandOverRequestBean approve(@RequestBody HandOverRequestBean bean) {
		HandOverRequestBean obean = new HandOverRequestBean();
		try {
			obean = service.approve(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obean;
	}

	@RequestMapping(value = "/reject", method = RequestMethod.POST)
	public @ResponseBody HandOverRequestBean reject(@RequestBody HandOverRequestBean bean) {
		HandOverRequestBean obean = new HandOverRequestBean();
		try {
			obean = service.reject(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obean;
	}
 	
	
	/*
	 * @RequestMapping("/saveuploadfile") public @ResponseBody HandOverRequestBean
	 * saveuploadfile(@RequestParam("file") MultipartFile file,
	 * 
	 * @RequestParam("partnerCode") String dbCode, HttpServletRequest request)
	 * throws CustomException { HandOverRequestBean Bean= new HandOverRequestBean();
	 * FileOutputStream fos =null;
	 * 
	 * try {
	 * 
	 * 
	 * String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode; String path
	 * = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
	 * 
	 * File checkfile = new File(filepath); if (!checkfile.exists())
	 * checkfile.mkdir();
	 * 
	 * File convFile = new File(path);
	 * 
	 * fos = new FileOutputStream(convFile); fos.write(file.getBytes());
	 * fos.close();
	 * 
	 * service.insertFiles(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath); } catch
	 * (Exception e) { e.printStackTrace(); }finally { try { fos.close(); } catch
	 * (Exception e) { e.printStackTrace(); }
	 * 
	 * } return Bean; }
	 */
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody HandOverRequestBean saveuploadfile(@RequestParam("file") MultipartFile file,
	        @RequestParam("partnerCode") String dbCode, HttpServletRequest request) throws CustomException {
	    
	    HandOverRequestBean Bean = new HandOverRequestBean();
	    
	    String baseFolder = ConfigurationProps.exportFilesPath; 
	    String filepath = baseFolder + File.separator + dbCode;

	    try {
	        File directory = new File(filepath);
	        if (!directory.exists()) {
	            directory.mkdirs(); 
	        }

	        String fileName = FileNameUtil.sanitize(file.getOriginalFilename());
	        File convFile = new File(directory, fileName);
	        try (FileOutputStream fos = new FileOutputStream(convFile)) {
	            fos.write(file.getBytes());
	        }
	        service.insertFiles(dbCode, fileName, filepath);
	        
	        Bean.setIsSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        Bean.setIsSuccess(false);
	        Bean.setMessage("Error saving file: " + e.getMessage());
	    }
	    
	    return Bean;
	}
 	
 	
 	
	


}
