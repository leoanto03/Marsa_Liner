package com.feedertech.master.porttariffmaster;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;


@RestController
@RequestMapping(value = "app/portTariffMaster")
public class PortTariffMasterController {
	
	@Autowired
	PortTariffMasterService portTariffMasterService;
	
	@RequestMapping(value = "/add")
	public @ResponseBody PortTariffMasterBean create(@RequestBody PortTariffMasterBean porttariffData) {
		PortTariffMasterBean Bean = new PortTariffMasterBean();
		try {
			Bean = portTariffMasterService.add(porttariffData);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}
	
	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody PortTariffMasterResultBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		PortTariffMasterResultBean objPortTariffMasterResultBean = new PortTariffMasterResultBean();
		try {
			objPortTariffMasterResultBean.setlRateControlBean(portTariffMasterService.getList(limit, offset));
			objPortTariffMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objPortTariffMasterResultBean;
	}
	
	@RequestMapping("/getEditList")
	public @ResponseBody PortTariffMasterBean getRateControlEditList(@RequestParam("ptmidcode") String ptmidcode) throws Exception {
		PortTariffMasterBean objControlBean = new PortTariffMasterBean();
		objControlBean = portTariffMasterService.getRateControlEditList(ptmidcode);
		return objControlBean;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody PortTariffMasterBean Update(@RequestBody PortTariffMasterBean porttariffData) {
		PortTariffMasterBean bean = new PortTariffMasterBean();
		try {
			bean = portTariffMasterService.update(porttariffData);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String ptmidcode) {
		boolean isdeleted = false;
		try {
			isdeleted = portTariffMasterService.delete(ptmidcode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	@RequestMapping(value = "/generateExcel")
	public @ResponseBody PortTariffMasterBean portTariffExcelExport(@RequestParam("port") String port,HttpServletRequest request, HttpServletResponse response) throws Exception {
		PortTariffMasterBean objPortTariffResultBean = new PortTariffMasterBean();
		try {
			
			portTariffMasterService.portTariffExcelExport(ConfigurationProps.exportFilesPath,port);

			objPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPortTariffResultBean;
	}

}
