package com.feedertech.controlscreen.closingaccounts;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/closingAccount")
public class ClosingAccountsController {

	private static Logger LOGGER = LoggerFactory.getLogger(ClosingAccountsController.class);

	@Autowired
	ClosingAccountsService objClosingAccountsService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/list")
	public @ResponseBody ClosingAccountsResultBean getClosingList() throws CustomException {

		ClosingAccountsResultBean objClosingAccountsResultBean = null;

		try {
			objClosingAccountsResultBean = new ClosingAccountsResultBean();
			objClosingAccountsResultBean.setlClosingAccount(objClosingAccountsService.getClosingList());
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0254","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objClosingAccountsResultBean;

	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean delete(@RequestParam String closingAccountCode) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = objClosingAccountsService.delete(closingAccountCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}

	@RequestMapping("/save")
	public @ResponseBody boolean save(@RequestBody ClosingAccountsBean objClosingAccountsBean) throws CustomException {
		boolean isSuccess = false;

		try {

			isSuccess = objClosingAccountsService.save(objClosingAccountsBean);

		} catch (Exception e) {
			//LOGGER.error("error", e);
			throw new CustomException();
		}
		return isSuccess;

	}

	@RequestMapping("/chkDate")
	public @ResponseBody boolean chkDate(@RequestParam String cbReceiptDate ) throws CustomException {
		boolean isSuccess = false;

		try {

			isSuccess = objClosingAccountsService.chkDate(cbReceiptDate);

		} catch (Exception e) {
			//LOGGER.error("error", e);
			throw new CustomException();
		}
		return isSuccess;

	}

}
