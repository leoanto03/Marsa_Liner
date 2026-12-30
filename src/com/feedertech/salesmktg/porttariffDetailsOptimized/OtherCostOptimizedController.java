package com.feedertech.salesmktg.porttariffDetailsOptimized;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/otherCostDetails")
public class OtherCostOptimizedController {
	
	@Autowired
	OtherCostOptimizedService OtherCostDetailsService;
	
	@RequestMapping("/otherCostCalcOptimized")
	public @ResponseBody OtherCostOptimizedResultBean otherCostCalcOptimized(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		OtherCostOptimizedResultBean bPortTariffDetailsResultBean = new OtherCostOptimizedResultBean();
		try {
			bPortTariffDetailsResultBean.setlCalcTariffBean(OtherCostDetailsService.otherCostCalcOptimized(vessel, voyage));
			bPortTariffDetailsResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}

}
