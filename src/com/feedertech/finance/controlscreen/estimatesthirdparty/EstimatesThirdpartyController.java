package com.feedertech.finance.controlscreen.estimatesthirdparty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/*import com.feedertech.core.util.CustomException;*/
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;

@RestController
@RequestMapping(value = "app/estimatesthirdparty")
public class EstimatesThirdpartyController {
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
	@Autowired
	private EstimatesService estimatesService;
	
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
	
	@RequestMapping("/save")
	public @ResponseBody EstimatesResultBean saveEstimates(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.saveEstimates(estimatesObj);
			if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Estimates saved successfully!"+estimatesResultBean.getMessage());
				else
				estimatesResultBean.setMessage("Estimates saved successfully!");	
			} else {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Estimates not saved !"+estimatesResultBean.getMessage());
					else
				estimatesResultBean.setMessage("Estimates not saved !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody EstimatesResultBean deleteSubGroupAcct(@RequestBody String estimateCode) throws Exception {
		boolean isDeleted = false;
		EstimatesResultBean objResultBean = new EstimatesResultBean();
		isDeleted = estimatesService.deleteEstimatesData(estimateCode);
		if (isDeleted)
			objResultBean.setSuccess(isDeleted);
		else
			objResultBean.setSuccess(isDeleted);

		return objResultBean;
	}

}
