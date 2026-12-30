package com.feedertech.reports.finance.cashBook;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;

@RestController
@RequestMapping(value = "finance/cash")
public class CashBookController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CashBookController.class);

	@Autowired
	private CashBookService objCashBookService;

	@RequestMapping(value = "/getMainGrid")
	public @ResponseBody CashBookResultBean getCashBookList(@RequestBody CashBook objCashBook) {
		CashBookResultBean objCashBookResultBean = new CashBookResultBean();
		System.out.println("Inside Controller");
		System.out.println(objCashBook);
		try {
			objCashBookResultBean.setlCashBook(objCashBookService.getCashBookList(objCashBook));
			objCashBookResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCashBookResultBean;
	}

	@RequestMapping(value = "/getSubGrid")
	public CashBookResultBean getBankBookAccountList(@RequestBody CashBook objCashBook) {

		CashBookResultBean objCashBookResultBean = new CashBookResultBean();
		try {
			objCashBookResultBean.setlCashBook(objCashBookService.getCashBookAccountList(objCashBook));
			objCashBookResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCashBookResultBean;
	}

	@RequestMapping(value = "/getAccountList")
	public CashBookResultBean getAccountList() throws Exception {

		CashBookResultBean objCashBookResultBean = new CashBookResultBean();
		try {
			objCashBookResultBean.setlAccountList(objCashBookService.getAccountList());
			objCashBookResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCashBookResultBean;
	}
	
	@RequestMapping(value = "/exportCashBookExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportCashBookExcel(@RequestBody CashBook objCashBook, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			//String sFilePath = request.getServletContext().getRealPath("assets/tempdoc");
			isSuccess = objCashBookService.exportCashBookExcel(ConfigurationProps.exportFilesPath, objCashBook);
			//isSuccess = objCashBookService.exportCashBookExcel(sFilePath, objCashBook);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
}