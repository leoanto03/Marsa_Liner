package com.feedertech.salesmktg.modifyQuotationSurcharge;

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
@RequestMapping(value = "app/modifyQuotSurcharge")
public class ModifyQuotSurchargeController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ModifyQuotSurchargeController.class);
	@Autowired
	ModifyQuotSurchargeService sGRIService;

	@RequestMapping("/surcharge")
	public @ResponseBody ModifyQuotSurchargeResultBean getSurcharges() throws CustomException {
		ModifyQuotSurchargeResultBean bGRIResultBean = new ModifyQuotSurchargeResultBean();
		try {
			bGRIResultBean.setlGRIBean(sGRIService.getSurcharges());
			bGRIResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}

	@RequestMapping("/insertGRI")
	public @ResponseBody ModifyQuotSurchargeResultBean getquotationsRecords(@RequestBody ModifyQuotSurchargeBean bean) throws CustomException {
		ModifyQuotSurchargeResultBean bGRIResultBean = new ModifyQuotSurchargeResultBean();
		try {
			bGRIResultBean.setlGRIBean(sGRIService.getquotationsRecords(bean));
			bGRIResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}
	
	@RequestMapping("/modifyGRI")
	public @ResponseBody ModifyQuotSurchargeResultBean getquotationsRecordsModify(@RequestBody ModifyQuotSurchargeBean bean) throws CustomException {
		ModifyQuotSurchargeResultBean bGRIResultBean = new ModifyQuotSurchargeResultBean();
		try {
			bGRIResultBean.setlGRIBean(sGRIService.getquotationsRecordsForModify(bean));
			bGRIResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}
	
	@RequestMapping("/defaultList")
	public @ResponseBody ModifyQuotSurchargeResultBean getDefaultList(@RequestBody ModifyQuotSurchargeBean bean) throws CustomException {
		ModifyQuotSurchargeResultBean bGRIResultBean = new ModifyQuotSurchargeResultBean();
		try {
			bGRIResultBean.setDefaultList(sGRIService.getDefaultList(bean));
			bGRIResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}

	@RequestMapping("/grincreament")
	public @ResponseBody ModifyQuotSurchargeResultBean increaseQuotSurcharges(@RequestBody ModifyQuotSurchargeBean lbean) throws Exception {
		ModifyQuotSurchargeResultBean bGRIResultBean = new ModifyQuotSurchargeResultBean();
		try {
			bGRIResultBean = sGRIService.increaseQuotSurcharges(lbean);
		} catch (Exception e) {
			e.printStackTrace();
			bGRIResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}
	
	@RequestMapping("/grincreamentCreateNew")
	public @ResponseBody ModifyQuotSurchargeResultBean grincreamentCreateNew(@RequestBody ModifyQuotSurchargeBean lbean) throws Exception {
		ModifyQuotSurchargeResultBean bGRIResultBean = new ModifyQuotSurchargeResultBean();
		try {
			bGRIResultBean = sGRIService.grincreamentCreateNew(lbean);
		} catch (Exception e) {
			e.printStackTrace();
			bGRIResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bGRIResultBean;
	}
	
	@RequestMapping(value="/CustomerList")
	public @ResponseBody List getCustomerList(@RequestParam("category") String category) throws CustomException {
		List CustomerList = new ArrayList();
        try {
			CustomerList = sGRIService.getCustomerList(category);
         } catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
        return CustomerList;
	}

}
