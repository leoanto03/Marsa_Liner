package com.feedertech.master.portform;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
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
import com.feedertech.master.user.UserDetail;







@RestController
@RequestMapping(value = "{tenantid}/api/portform")
public class PortController {

	private final static Logger LOGGER = LoggerFactory.getLogger(PortController.class);
	
	@Autowired
	private PortService PortService;

	@RequestMapping("/list")
	public List<PortBean> getPortformList() {
		//System.out.println("Get all Ports...");

		List<PortBean> portformlist = new ArrayList<>();

		portformlist = PortService.getPortformList();

		return portformlist;
	}
	
	
	@RequestMapping("/depotptilist")
	public List<PortBean> getdepotptilist() {
		//System.out.println("Get all Ports...");

		List<PortBean> portformlist = new ArrayList<>();

		portformlist = PortService.getdepotptilist();

		return portformlist;
	}
	
	
	@RequestMapping(value="/exportExcel")
	public @ResponseBody boolean exportExcel(){
		PortBean objPortmasterBean= new PortBean();
		boolean isSuccess = false;
		 String formCode = "F0177";
		try{
			isSuccess = PortService.exportExcel(ConfigurationProps.exportFilesPath,objPortmasterBean,formCode);
			
		}catch(Exception e){

			e.printStackTrace();
			LOGGER.error("Error",e);
			
		}
		return isSuccess;
	}
	
	@RequestMapping("/countrylist")
	public List<SelectivityBean> getDropdown() {
		//System.out.println("Get all Country...");

		List<SelectivityBean> portformlist = new ArrayList<>();

		portformlist = PortService.getDropdown();

		return portformlist;
	}
      
	@RequestMapping(value = "/create", method = RequestMethod.POST)
	public PortBean save(@RequestBody PortBean portform) {
		PortBean objbranchResultBean = new PortBean();
		try {
			objbranchResultBean = PortService.insert(portform);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objbranchResultBean;

	}

	@RequestMapping("/delete")
	public boolean deleteLine(@RequestParam("portcode") String portcode) {
		boolean isDeleted = false;
		try{
		  isDeleted = PortService.delete(portcode);
		}
		catch(Exception e){
			e.printStackTrace();
		}

		return isDeleted;
	}
	@RequestMapping(value="/edit") 
	public PortBean getEdit(@RequestParam("portcode") String portcode) {
	
		PortBean portbean = new PortBean();
		
		portbean=PortService.getEdit(portcode);

		return portbean;
	}
	
	@RequestMapping(value = "/update" ,method = RequestMethod.POST)
	public PortBean Update(@RequestBody PortBean portform) {
		PortBean objbranchResultBean = new PortBean();
		try {
			objbranchResultBean = PortService.update(portform);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	
	
	@RequestMapping(value = "/approve" ,method = RequestMethod.POST)
	public PortBean approve(@RequestBody PortBean portform) {
		PortBean objbranchResultBean = new PortBean();
		try {
			objbranchResultBean = PortService.approve(portform);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	
	
	@RequestMapping(value = "/deactivate" ,method = RequestMethod.POST)
	public PortBean deactivate(@RequestBody PortBean portform) {
		PortBean objbranchResultBean = new PortBean();
		try {
			objbranchResultBean = PortService.deactivate(portform);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	
	
	
	
	
	
	@RequestMapping("/queryAdd")
	public @ResponseBody PortFreeDaysBean queryMasterInfo(@RequestBody PortBean bean) throws Exception {
		PortFreeDaysBean rb =null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		rb = PortService.queryMasterInfo(bean, userId);
		return rb;
	}
	
	@RequestMapping(value = "/exportQuery")
	public @ResponseBody PortFreeDaysBean exportVoyageConsumptionExcel(@RequestBody PortBean objWholeData,HttpServletRequest request, HttpServletResponse response) throws Exception {
		PortFreeDaysBean objQueryEditorResultBean = new PortFreeDaysBean();
		try {
			
			PortService.exportQueryEditor(ConfigurationProps.exportFilesPath,objWholeData);
			
			objQueryEditorResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objQueryEditorResultBean;
	}
	
	@RequestMapping("/uploadfile")
	public @ResponseBody PortBean uploadFile(MultipartFile file) throws CustomException {
		PortBean resultBean = new PortBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || 
						fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {					
					resultBean = PortService.uploadFile(file);
				} else {
					resultBean.setSuccess(false);
					resultBean.setMessage("Not a valid file format");
					//System.out.println("Not a valid file format");
				}

			} else {
				resultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/getRegionBaseCountry")
	public List<SelectivityBean> getCountry(@RequestParam("region") String region) {

		List<SelectivityBean> selectivityBean = new ArrayList<>();

		selectivityBean = PortService.getCountry(region);

		return selectivityBean;
	}
	
	
	
	@RequestMapping("/getPortcodeList")
	public @ResponseBody List<SelectivityBean> getPortDepot() throws CustomException {
		List<SelectivityBean> selectivityBean = new ArrayList<>();
		
		try {
			selectivityBean = PortService.getPortcodeList();
			
 		} catch (Exception e) {
 			e.printStackTrace();
		}

		return selectivityBean;
	}
	
	
	@RequestMapping("/getnearbyhubList")
	public @ResponseBody List<SelectivityBean> getPortcslDepot() throws CustomException {
		List<SelectivityBean> selectivityBean = new ArrayList<>();
		
		try {
			selectivityBean = PortService.getPortcslDepot();
			
 		} catch (Exception e) {
 			e.printStackTrace();
		}

		return selectivityBean;
	}
	
	
}
