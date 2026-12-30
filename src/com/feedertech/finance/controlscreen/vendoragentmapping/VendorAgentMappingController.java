package com.feedertech.finance.controlscreen.vendoragentmapping;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping("app/vendorAgentMapping")
public class VendorAgentMappingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VendorAgentMappingController.class);
	@Autowired
	private VendorAgentMappingService objvendorAgentService;

	
	@RequestMapping("/getEmpList")
	public @ResponseBody List<VendorAgentMappingBean> getEmpList() throws CustomException {
		List<VendorAgentMappingBean> lEmpList = new ArrayList<>();

		try {
			lEmpList = objvendorAgentService.getEmpList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lEmpList;
	}
	
	@RequestMapping("/getVendorList")
	public @ResponseBody List<VendorAgentMappingBean> getVendorList() throws CustomException {
		List<VendorAgentMappingBean> lvenList = new ArrayList<>();

		try {
			lvenList = objvendorAgentService.getVendorList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lvenList;
	}
	

	@RequestMapping("/add")
	public @ResponseBody VendorAgentMappingResultBean insertVendoragentMappingDetails(@RequestBody VendorAgentMappingResultBean objBean) {
		VendorAgentMappingResultBean Bean= new VendorAgentMappingResultBean();
		try {
			Bean = objvendorAgentService.sInsertVendoragentMappingDetails(objBean);
		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return Bean;
	}
	
	
	
	
	@RequestMapping("/list")
	public @ResponseBody List getVendorAgentMappingList() {
		List alresult = new ArrayList();
		try {
			alresult = objvendorAgentService.getVendorAgentMappingList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			
		}
		return alresult;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody VendorAgentMappingResultBean deleteVendorAgentMapping(@RequestParam String empId, @RequestParam String vendorCode) {
		VendorAgentMappingResultBean resBean = new VendorAgentMappingResultBean();
		resBean.setSuccess(true);
		try {
			objvendorAgentService.deleteVendorAgentMapping(empId, vendorCode);
		} catch(Exception e) {
			resBean.setSuccess(false);
		}
		return resBean;
	}
	
	
	
	
	
	
}
