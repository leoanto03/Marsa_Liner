package com.feedertech.finance.transaction.accountpayable.disbursementaccountingsubmit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;

@Controller
@RequestMapping(value = "app/disbursementaccountingsubmit")
public class DisbursementAccountingSubmitController {
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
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
