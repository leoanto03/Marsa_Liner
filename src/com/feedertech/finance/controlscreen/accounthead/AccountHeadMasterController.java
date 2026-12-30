package com.feedertech.finance.controlscreen.accounthead;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.Schedulers.WeeklyBilling_GFS_IWS_Separate;
/*import com.feedertech.core.util.CustomException;*/
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/accounthead")
public class AccountHeadMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AccountHeadMasterController.class);

	@Autowired
	private AccountHeadMasterService accountHeadMasterService;
	
	@Autowired
	private WeeklyBilling_GFS_IWS_Separate week;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addAcctHead(@RequestBody AccountHeadMasterBean objAccountHeadMasterBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		AccountHeadMasterResultBean objAccountHeadMasterResultBean = new AccountHeadMasterResultBean();
		try {
			isSuccess = accountHeadMasterService.addAcctHeadMaster(objAccountHeadMasterBean, userId);
			objAccountHeadMasterResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}
	
	@RequestMapping("/getSubGroupname")
	public @ResponseBody AccountHeadMasterResultBean getSubGroupHeadsgrp() throws CustomException {
		AccountHeadMasterResultBean sGroupHead = null;
		try {
			sGroupHead = accountHeadMasterService.getSubGroupHeadsgrp();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sGroupHead;
	}

	@RequestMapping("/edit")
	public @ResponseBody AccountHeadMasterBean editAccountHeadValues(@RequestBody int subGroupAcctCode) throws CustomException {
		AccountHeadMasterBean objAccountHeadMasterBean = new AccountHeadMasterBean();
		try {
			objAccountHeadMasterBean = accountHeadMasterService.getAccountHeadValues(subGroupAcctCode);
			objAccountHeadMasterBean.setEdit(true);
		} catch (Exception e) {
			objAccountHeadMasterBean.setEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAccountHeadMasterBean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateAcctHead(@RequestBody AccountHeadMasterBean objAccountHeadMasterBean) throws CustomException {
		boolean isSuccess = false;
		AccountHeadMasterResultBean objAccountHeadMasterResultBean = new AccountHeadMasterResultBean();
		try {
			isSuccess = accountHeadMasterService.updateAcctHeadMaster(objAccountHeadMasterBean);
			objAccountHeadMasterResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping("/list")
	public @ResponseBody AccountHeadMasterResultBean getAcctHeadList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		AccountHeadMasterResultBean objAccountHeadMasterResultBean = new AccountHeadMasterResultBean();
		try {
			objAccountHeadMasterResultBean.setlAccountHeadMasterBeanBean(accountHeadMasterService.getAcctHeadMasterList(limit, offset));
			objAccountHeadMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAccountHeadMasterResultBean;
	}

	/*
	 * @RequestMapping("/getGroupHead") public @ResponseBody List getGroupHead()
	 * throws CustomException { List sGroupHead = new ArrayList(); try {
	 * sGroupHead = subGroupAccountService.getGroupHead(); } catch (Exception e)
	 * { //LOGGER.error("Error", e); throw new CustomException(); } return
	 * sGroupHead; }
	 */

	@RequestMapping("/getSubGroup")
	public @ResponseBody AccountHeadMasterResultBean getSubGroupHeads() throws CustomException {
		AccountHeadMasterResultBean sGroupHead = null;
		try {
			sGroupHead = accountHeadMasterService.getSubGroupHead();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sGroupHead;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteSubGroupAcct(@RequestBody String subGrpAcctCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = accountHeadMasterService.deleteAcctHeadMaster(subGrpAcctCode);
		return isDeleted;
	}

	@RequestMapping("/getAttributeList")
	public @ResponseBody AccountHeadMasterBean getAttributeList() throws Exception {
		AccountHeadMasterBean objAccountHeadMasterBean = new AccountHeadMasterBean();
		objAccountHeadMasterBean.setlAttributeList(accountHeadMasterService.getAttributeList());
		return objAccountHeadMasterBean;
	}

	@RequestMapping("/getSubgroupAttributeMapping")
	public @ResponseBody List<String> getSubgroupAttributeMapping(@RequestBody String subGrpAcctCode) throws Exception {
		AccountHeadMasterBean objAccountHeadMasterBean = new AccountHeadMasterBean();
		List<String> lAttributeList = accountHeadMasterService.getSGAttributeList(subGrpAcctCode);
		return lAttributeList;
	}
	
	@RequestMapping("/checkAccHeadNameExist")
	public @ResponseBody AccountHeadMasterResultBean checkAccHeadNameExist(@RequestBody AccountHeadMasterBean accountHeadMasterBean) throws Exception {
		AccountHeadMasterResultBean accountHeadMasterResultBean = new AccountHeadMasterResultBean();
		try {
			boolean isExist = accountHeadMasterService.checkAccHeadNameExist(accountHeadMasterBean);
			accountHeadMasterResultBean.setExists(isExist);
			accountHeadMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			accountHeadMasterResultBean.setSuccess(false);
		}
		return accountHeadMasterResultBean;
	}

	@RequestMapping("/weekSch")
	public void weekSch() throws Exception  {
		week.runScheduleJob();
	}
}
