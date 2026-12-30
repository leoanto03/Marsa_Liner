package com.feedertech.danaos.cashtomaster;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.portagebill.PortageBillController;

@Controller
@RequestMapping(value = "app/cashtomaster")
public class CashToMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PortageBillController.class);

	@Autowired
	private CashToMasterService cashToMasterService;

	@RequestMapping("/list")
	public @ResponseBody CashToMasterResultBean getCashToMasterList() {
		System.out.println("list");
		CashToMasterResultBean resultBean = new CashToMasterResultBean();
		try {
			resultBean.setCashToMasterList(cashToMasterService.getCashToMasterList());
			resultBean.setSuccess(true);
		} catch (CustomException e) {

			e.printStackTrace();
		}

		return resultBean;
	}

	@RequestMapping("/view")
	public @ResponseBody CashToMasterBean viewData(@RequestBody CashToMasterBean cashToMasterBean) throws Exception {
		System.out.println("view");
		CashToMasterBean resultBean = new CashToMasterBean();
		try{		
			resultBean = cashToMasterService.viewData(cashToMasterBean);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;

	}
	@RequestMapping("/approve")
	public @ResponseBody CashToMasterResultBean saveCashToMaster(@RequestBody CashToMasterBean cashToMasterBean)
			throws Exception {
		System.out.println("save ctm bill");
		CashToMasterResultBean resultBean = new CashToMasterResultBean();

		try {
			resultBean=cashToMasterService.saveCashToMaster(cashToMasterBean);
			/*if(resultBean.getMessage().equalsIgnoreCase("success")){
				resultBean.setSuccess(true);
				resultBean.setMessage("Cash To Master approved successfully!");
			}else
			{
				resultBean.setSuccess(false);
			}*/

		} catch (Exception e) {
			resultBean.setSuccess(false);
			resultBean.setMessage("Unable to approve Cash To Master !");
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
}
