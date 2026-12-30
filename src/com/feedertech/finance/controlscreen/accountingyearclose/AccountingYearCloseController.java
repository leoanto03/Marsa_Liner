package com.feedertech.finance.controlscreen.accountingyearclose;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "accountingYearClose")
public class AccountingYearCloseController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AccountingYearCloseController.class);

	@Autowired
	AccountingYearCloseService objAccountingYearCloseService;

	@RequestMapping("/save")
	public @ResponseBody AccountingYearCloseResultBean save(@RequestBody AccountingYearCloseBean objAccountingYearCloseBean) throws CustomException {

		AccountingYearCloseResultBean objAccountingYearCloseResultBean;
		Object isSuccess;
		try {

			objAccountingYearCloseResultBean = new AccountingYearCloseResultBean();

			objAccountingYearCloseResultBean = objAccountingYearCloseService.save(objAccountingYearCloseBean);

		} catch (Exception e) {
			//LOGGER.error("error on closing account" + e);
			throw new CustomException();
		}

		return objAccountingYearCloseResultBean;

	}
	
	@RequestMapping("/list")
	public @ResponseBody AccountingYearCloseResultBean list() throws CustomException {

		AccountingYearCloseResultBean objAccountingYearCloseResultBean;
		 
		try {

			objAccountingYearCloseResultBean = new AccountingYearCloseResultBean();

			objAccountingYearCloseResultBean.setList(objAccountingYearCloseService.getList());

		} catch (Exception e) {
			//LOGGER.error("error on closing account" + e);
			throw new CustomException();
		}

		return objAccountingYearCloseResultBean;

	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody AccountingYearCloseResultBean update(@RequestBody AccountingYearCloseBean objAccountingYearCloseBean) throws Exception {
		AccountingYearCloseResultBean objAccountingYearCloseResultBean= new AccountingYearCloseResultBean();
		//boolean isSuccess = false;
		objAccountingYearCloseResultBean = objAccountingYearCloseService.update(objAccountingYearCloseBean);
		return objAccountingYearCloseResultBean;
	}
	
}
