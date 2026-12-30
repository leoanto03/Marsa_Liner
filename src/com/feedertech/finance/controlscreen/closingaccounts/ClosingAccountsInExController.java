package com.feedertech.finance.controlscreen.closingaccounts;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/closingaccountinex")
public class ClosingAccountsInExController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ClosingAccountsInExController.class);

	@Autowired
	ClosingAccountsInExService objClosingAccountsInExService;

	@Autowired
	ServletContext context;

	@RequestMapping("/getData")
	public @ResponseBody ClosingAccountsInExResultBean viewAccountdetalis(@RequestBody ClosingAccountsInExBean bean) {
		ClosingAccountsInExResultBean beand = new ClosingAccountsInExResultBean();
		System.out.println(new Date());
		try {
			beand.setlClosingAccountsInExBean(objClosingAccountsInExService.viewAccountdetalis(bean));
			beand.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}

	@RequestMapping("/list")
	public @ResponseBody ClosingAccountsInExResultBean getClosingList() {
		ClosingAccountsInExResultBean beand = new ClosingAccountsInExResultBean();
		System.out.println(new Date());
		try {
			beand.setlClosingAccountsInExBean(objClosingAccountsInExService.getClosingList());
			beand.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean delete(@RequestParam String closingAccountCode) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = objClosingAccountsInExService.delete(closingAccountCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}

	@RequestMapping("/save")
	public @ResponseBody ClosingAccountsInExResultBean saveList(@RequestBody ClosingAccountsInExBean bean) {
		ClosingAccountsInExResultBean beand = new ClosingAccountsInExResultBean();
		System.out.println(new Date());
		try {
			beand.setSuccess(objClosingAccountsInExService.saveList(bean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return beand;
	}

	@RequestMapping("/groupHeadList")
	public @ResponseBody List<SelectivityBean> groupHeadList() {
		ClosingAccountsInExResultBean beand = new ClosingAccountsInExResultBean();
		System.out.println(new Date());
		List<SelectivityBean>  list = new ArrayList<>();
		try {
			list = objClosingAccountsInExService.groupHeadList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return list;
	}
}
