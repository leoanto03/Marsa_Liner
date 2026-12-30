package com.feedertech.master.agencytariffmaster;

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
@RequestMapping(value = "app/agencyTariffMaster")
public class AgencyTariffMasterController {
	
	@Autowired
	AgencyTariffMasterService agencyTariffMasterService;
	
	@RequestMapping(value = "/add")
	public @ResponseBody AgencyTariffMasterBean create(@RequestBody AgencyTariffMasterBean agencytariffData) {
		AgencyTariffMasterBean Bean = new AgencyTariffMasterBean();
		try {
			Bean = agencyTariffMasterService.add(agencytariffData);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}
	
	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody AgencyTariffMasterResultBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		AgencyTariffMasterResultBean objAgencyTariffMasterResultBean = new AgencyTariffMasterResultBean();
		try {
			objAgencyTariffMasterResultBean.setlRateControlBean(agencyTariffMasterService.getList(limit, offset));
			objAgencyTariffMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objAgencyTariffMasterResultBean;
	}
	
	@RequestMapping("/getEditList")
	public @ResponseBody AgencyTariffMasterBean getRateControlEditList(@RequestParam("atmidcode") String atmidcode) throws Exception {
		AgencyTariffMasterBean objControlBean = new AgencyTariffMasterBean();
		objControlBean = agencyTariffMasterService.getRateControlEditList(atmidcode);
		return objControlBean;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody AgencyTariffMasterBean Update(@RequestBody AgencyTariffMasterBean agencytariffData) {
		AgencyTariffMasterBean bean = new AgencyTariffMasterBean();
		try {
			bean = agencyTariffMasterService.update(agencytariffData);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String atmidcode) {
		boolean isdeleted = false;
		try {
			isdeleted = agencyTariffMasterService.delete(atmidcode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	@RequestMapping(value = "/generateExcel")
	public @ResponseBody AgencyTariffMasterBean portTariffExcelExport(@RequestParam("port") String port,@RequestParam("fromdate") String fromdate,@RequestParam("todate") String todate,HttpServletRequest request, HttpServletResponse response) throws Exception {
		AgencyTariffMasterBean objPortTariffResultBean = new AgencyTariffMasterBean();
		try {
			
			objPortTariffResultBean =	agencyTariffMasterService.portTariffExcelExport(ConfigurationProps.exportFilesPath,port,fromdate,todate);

			//objPortTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPortTariffResultBean;
	}


}
