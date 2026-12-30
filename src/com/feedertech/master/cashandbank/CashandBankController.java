package com.feedertech.master.cashandbank;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/cashAndBank")
public class CashandBankController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CashandBankController.class);

	@Autowired
	CashAndBankService objCashAndBankService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addVesselSector(@RequestBody CashandBankBean objCashandBankBean) throws CustomException {
		boolean isSuccess = false;
		CashandBankResultBean objCashandBankResultBean = new CashandBankResultBean();
		try {

			isSuccess = objCashAndBankService.addCashandBank(objCashandBankBean);
			objCashandBankResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateVesselSector(@RequestBody CashandBankBean objCashandBankBean) throws CustomException {
		boolean isSuccess = false;
		CashandBankResultBean objCashandBankResultBean = new CashandBankResultBean();
		try {

			isSuccess = objCashAndBankService.updateCashandBank(objCashandBankBean);
			objCashandBankResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getAccountheadList")
	public @ResponseBody List getSector() throws CustomException {
		List lgetAccountHeadList = new ArrayList();

		try {

			lgetAccountHeadList = objCashAndBankService.getAccountHeadList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lgetAccountHeadList;
	}

	@RequestMapping("/list")
	public @ResponseBody CashandBankResultBean getCashandBankList() throws CustomException {
		CashandBankResultBean objCashandBankResultBean = new CashandBankResultBean();
		try {
			objCashandBankResultBean.setListcashAndBankBean(objCashAndBankService.getCashandBankList());
			objCashandBankResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F0027", "", "List");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return objCashandBankResultBean;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteVesselSector(@RequestParam("bankCode") String bankCode) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = objCashAndBankService.deleteCashandBank(bankCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}

}
