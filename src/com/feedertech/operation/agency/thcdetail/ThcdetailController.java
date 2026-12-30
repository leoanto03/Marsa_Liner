package com.feedertech.operation.agency.thcdetail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "app/thcdetail")
public class ThcdetailController {
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	
	
	@RequestMapping("/deletePortTariff")
	public @ResponseBody boolean deletePortTariff(@RequestBody String code) throws CustomException {
		boolean delete = false;
		try {
			PortTariffDetailsService.deletePortTariff(code);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

}
