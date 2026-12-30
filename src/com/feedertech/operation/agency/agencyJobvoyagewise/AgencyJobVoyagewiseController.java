package com.feedertech.operation.agency.agencyJobvoyagewise;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsResultBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "app/agencyjobvoyagewise")
public class AgencyJobVoyagewiseController {
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
	@RequestMapping("/update")
	public @ResponseBody PortTariffDetailsResultBean updatePortTariff(@RequestBody PortTariffDetailsBean bean) throws CustomException {
		PortTariffDetailsResultBean bPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		try {

			bPortTariffDetailsResultBean.setSuccess(PortTariffDetailsService.updatePortTariff(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bPortTariffDetailsResultBean;
	}
	
	//Controller Change
		@RequestMapping("/refresh")
		public @ResponseBody AgencyTariffDetailResultBean refresh(@RequestParam("voyage") String voyage) throws  Exception {
			AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
			try {
				 agencyTariffDetailsService.refreshData(voyage);
				bAgencyTariffDetailResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();

			}
			return bAgencyTariffDetailResultBean;
		}

}
