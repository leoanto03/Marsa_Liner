package com.feedertech.master.deadFreightModule;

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

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "/app/deadFreightModule")

public class DeadFreightModuleController {

	@Autowired
	private DeadFreightModuleService service;
	
	@RequestMapping(value="/save", method = RequestMethod.POST)
	public @ResponseBody DeadFreightModuleBean save(@RequestBody DeadFreightModuleBean bean) {
		DeadFreightModuleBean result = new DeadFreightModuleBean(); 
	    try {
	        result = service.save(bean); 
	    } catch (Exception e) {
	        e.printStackTrace();
	        result.setMessage("Error: " + e.getMessage());
	    }
	    return result;
	}
	
	
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody DeadFreightModuleBean saveuploadfile(
	        @RequestParam("file") MultipartFile file,
	        @RequestParam("code") String freightID, 
	        
	        HttpServletRequest request) throws CustomException {
	    DeadFreightModuleBean bean = new DeadFreightModuleBean();
	    String baseFolder = ConfigurationProps.exportFilesPath; 
	    String filepath = baseFolder + File.separator + freightID;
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
	       
	        	service.insertFiles(freightID, fileName, filepath);
	        
	        
	        bean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        bean.setSuccess(false);
	        bean.setMessage("Error saving file: " + e.getMessage());
	    }
	    return bean;
	}

	@RequestMapping("/uploadSigned")
	public @ResponseBody DeadFreightModuleBean uploadSigned(
	        @RequestParam("file") MultipartFile file,
	        @RequestParam("code") String code,
	        HttpServletRequest request) throws CustomException {
	    DeadFreightModuleBean bean = new DeadFreightModuleBean();
	    String filepath = ConfigurationProps.exportFilesPath + File.separator + "DeadFreightSigned" + File.separator + code;
	    try {
	        File directory = new File(filepath);
	        if (!directory.exists()) {
	            directory.mkdirs();
	        }
	        String fileName = file.getOriginalFilename();
	        File convFile = new File(directory, fileName);
	        try (FileOutputStream fos = new FileOutputStream(convFile)) {
	            fos.write(file.getBytes());
	        }
	        service.uploadSigned(code, fileName, "DeadFreightSigned/" + code + "/" + fileName);
	        bean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        bean.setSuccess(false);
	        bean.setMessage("Error saving signed file: " + e.getMessage());
	    }
	    return bean;
	}

	@RequestMapping("/getSignedDocs")
	public @ResponseBody List<DeadFreightSignedBean> getSignedDocs(@RequestParam("code") String code) {
	    List<DeadFreightSignedBean> list = new ArrayList<>();
	    try {
	        list = service.getSignedList(code);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	@RequestMapping("/deleteSignedDoc")
	public @ResponseBody boolean deleteSignedDoc(@RequestParam("signedId") String signedId) {
	    try {
	        return service.deleteSigned(signedId);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	@RequestMapping("/downloadDoc")
	public @ResponseBody DeadFreightModuleBean downloadDoc(@RequestParam("code") String code, HttpServletRequest request) {
	    DeadFreightModuleBean bean = new DeadFreightModuleBean();
	    try {
	        String dir = ConfigurationProps.exportFilesPath + File.separator + "DeadFreightDoc" + File.separator + code;
	        File directory = new File(dir);
	        if (!directory.exists()) {
	            directory.mkdirs();
	        }
	        String outPath = dir + File.separator + "DeadFreight_" + code;
	        String generated = service.generateDoc(code, outPath);
	        bean.setFilePath(generated);
	        bean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        bean.setSuccess(false);
	        bean.setMessage("Error generating document: " + e.getMessage());
	    }
	    return bean;
	}
	
	@RequestMapping(value="/edit",method = RequestMethod.POST)
	public @ResponseBody DeadFreightModuleBean getEdit(@RequestParam("code") String id){
		DeadFreightModuleBean edit = new DeadFreightModuleBean();
		try {
			edit = service.getEdit(id);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return edit;
		
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody DeadFreightModuleBean  update(@RequestBody DeadFreightModuleBean updateBean) {
		try {
			updateBean = service.update(updateBean);
			 

		} catch(Exception e) {
			e.printStackTrace();
		}

		return updateBean;

	}
	
	 @RequestMapping(value="/delete")
	    public @ResponseBody boolean getDelete(@RequestParam("code") String id){
		boolean isDeleted = false;

		try {
			isDeleted = service.delete(id);	
			}catch(Exception e) {
				e.printStackTrace();
			}
		return isDeleted;
	}
	 
	 @RequestMapping("/list")
		public @ResponseBody List<DeadFreightModuleBean> getList() {	
			List<DeadFreightModuleBean> list = new ArrayList<>();
			try {
				list = service.getList();
			} catch (Exception e) {
				e.printStackTrace();
			}

			return list;
		}
		
	 @RequestMapping(value="/getPartyList", method = RequestMethod.GET)
	    public @ResponseBody List<SelectivityBean> getPartyList() {     
	        return service.getPartyList();
	    }

	    @RequestMapping(value="/getServiceList", method = RequestMethod.GET)
	    public @ResponseBody List<SelectivityBean> getServiceList() {     
	        return service.getServiceList();
	    }

	    @RequestMapping(value="/getRotation", method = RequestMethod.POST)
	    public @ResponseBody List<SelectivityBean> getRotation(@RequestBody DeadFreightModuleBean bean) {
	        List<SelectivityBean> result = new ArrayList<>();
	        try {
	            if (bean.getService() != null && !bean.getService().isEmpty()) {
	                result = service.getRotation(bean.getService());
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return result;
	    }

	    @RequestMapping(value="/getVesselList", method = RequestMethod.GET)
	    public @ResponseBody List<SelectivityBean> getVesselList() {
	        return service.getVesselList();
	    }

	    // 2. Existing APIs (Changed to SelectivityBean)
	    @RequestMapping(value="/gettermlist", method = RequestMethod.POST)
	    public @ResponseBody List<SelectivityBean> getTerminalList(@RequestBody DeadFreightModuleBean bean) {     
	        List<SelectivityBean> result = new ArrayList<>();
	        try {
	            if (bean.getService() != null && !bean.getService().isEmpty()) {
	                result = service.getTermlist(bean.getService()); 
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return result;
	    }
	    
	    @RequestMapping(value="/getPortList", method = RequestMethod.POST)
	    public @ResponseBody List<SelectivityBean> getPortList(@RequestBody DeadFreightModuleBean bean) {       
	        List<SelectivityBean> result = new ArrayList<>();
	        try {
	            if (bean.getPolterminal() != null && !bean.getPolterminal().isEmpty()) {
	                result = service.getPortList(bean.getPolterminal());
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return result;
	    }


}
