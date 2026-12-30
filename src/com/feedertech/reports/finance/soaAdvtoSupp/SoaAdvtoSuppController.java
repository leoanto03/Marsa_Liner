package com.feedertech.reports.finance.soaAdvtoSupp;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/soaAdvtoSupp")

public class SoaAdvtoSuppController {

	@Autowired
	SoaAdvtoSuppService objSoaAdvtoSuppService;
	
	@RequestMapping(value = "/getsoaAdvtoSuppReport", method = RequestMethod.POST)
	public @ResponseBody SoaAdvtoSuppResultBean getsoaAdvtoSuppReport(@RequestBody SoaAdvtoSuppBean soaAdvtoSuppBean) {
		
		SoaAdvtoSuppResultBean objSoaAdvtoSuppResultBean = new SoaAdvtoSuppResultBean();
		try {
			try {
				objSoaAdvtoSuppResultBean = objSoaAdvtoSuppService.getsoaAdvtoSuppReport(soaAdvtoSuppBean);
				objSoaAdvtoSuppResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaAdvtoSuppResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objSoaAdvtoSuppResultBean;
	}
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody String exportTBExcel(@RequestBody SoaAdvtoSuppBean soaAdvtoSuppBean, HttpServletRequest request,
			HttpServletResponse response) {
		String exportedFilename = "";
		try {
			exportedFilename = objSoaAdvtoSuppService.exportExcel(ConfigurationProps.exportFilesPath, soaAdvtoSuppBean);
		} catch (Exception e) {
//			LOGGER.error("Error", e);
		}
//		wrap in quotes to make it valid JSON string
		return "\"" + exportedFilename + "\"";
	}
	
	@RequestMapping(value = "/getsoaAdvtoSuppReportBreakUp", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> getsoaAdvtoSuppReportBreakUp(
	        @RequestBody SoaAdvtoSuppBean soaAdvtoSuppBean) {

	    Map<String, Object> response = new HashMap<>();
	    try {
	        SoaAdvtoSuppResultBean result = 
	        		objSoaAdvtoSuppService.getsoaAdvtoSuppReportBreakUp(soaAdvtoSuppBean);

	        if (result != null
	                && result.getSoaAdvtoSuppBeanList() != null
	                && !result.getSoaAdvtoSuppBeanList().isEmpty()) {

	            response.put("success",              true);
	            response.put("soaAdvtoSuppBeanList", result.getSoaAdvtoSuppBeanList()); // ageing
	            response.put("soaBreakupBeanList",   result.getSoaBreakupBeanList());   // lines
	        } else {
	            response.put("success", false);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        response.put("success", false);
	        response.put("message", e.getMessage());
	    }
	    return response;
	}
}
