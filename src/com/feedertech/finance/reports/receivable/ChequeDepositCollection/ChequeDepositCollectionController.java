package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value="app/chqDepsit")
public class ChequeDepositCollectionController {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(ChequeDepositCollectionController.class);
	
	@Autowired
	private ChequeDepositCollectionService objChqDepoCollectionService;
	

	@RequestMapping(value = "/getChqDepoCollReport", method = RequestMethod.POST)
	public @ResponseBody ChequeDepositCollectionResultBean getChqDepoCollReport(@RequestBody ChequeDepositCollectionBean objChqDepCollecBean) {
		List<ChequeDepositCollectionBean> lChqDepoList = new ArrayList<>();
		ChequeDepositCollectionResultBean objSoaCustomerResultBean = new ChequeDepositCollectionResultBean();
		try {
			try {
				lChqDepoList = objChqDepoCollectionService.getChqDepoCollReport(objChqDepCollecBean);
				objSoaCustomerResultBean.setlChqDepoReportList(lChqDepoList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}
	@RequestMapping(value = "/exportChqDepoCollReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportChqDepoCollReport(@RequestBody ChequeDepositCollectionBean objChqDepCollecBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objChqDepoCollectionService.exportChqDepoCollReport(ConfigurationProps.exportFilesPath, objChqDepCollecBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/exportChqDepoCollReportUMQ_OTHER", method = RequestMethod.POST)
	public @ResponseBody boolean exportChqDepoCollReportUMQ_OTHER(@RequestBody ChequeDepositCollectionBean objChqDepCollecBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objChqDepoCollectionService.exportChqDepoCollReportUMQ_OTHER(ConfigurationProps.exportFilesPath, objChqDepCollecBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/sendCheque", method = RequestMethod.POST)	
	public @ResponseBody ChequeDepositCollectionResultBean sendSOA(@RequestBody ChequeDepositCollectionBean objChequeDepositCollectionBean, HttpServletRequest request, HttpServletResponse response) {
			ChequeDepositCollectionResultBean objSoaCustomerResultBean = new ChequeDepositCollectionResultBean();
			boolean isSuccess = false;
			try {
			
				isSuccess = objChqDepoCollectionService.bulkMailcheck(objChequeDepositCollectionBean,request,response);
				objSoaCustomerResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return objSoaCustomerResultBean;
	}
	
	@RequestMapping(value = "/preview", method = RequestMethod.POST)
	public @ResponseBody ChequeDepositCollectionBean preview(@RequestBody ChequeDepositCollectionBean objChequeDepositCollectionBean, HttpServletRequest request, HttpServletResponse response) {
	
		ChequeDepositCollectionBean som = new ChequeDepositCollectionBean();
		try {
		
			 som.setSom(objChqDepoCollectionService.preview(objChequeDepositCollectionBean,request,response));
			 System.out.println("som +++++++");
			 System.out.println(som);
	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return som;
	}
	@RequestMapping(value = "/saveremarks", method = RequestMethod.POST)
	public @ResponseBody ChequeDepositCollectionResultBean saveRemarks(@RequestBody ChequeDepositCollectionBean objChequeDepositCollectionBean, HttpServletRequest request, HttpServletResponse response)
	{
		ChequeDepositCollectionResultBean objresultBean = new ChequeDepositCollectionResultBean();
		boolean isSuccess  = false;
		try
		{
			isSuccess = objChqDepoCollectionService.saveremarks(objChequeDepositCollectionBean,request,response);
			objresultBean.setSuccess(isSuccess);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return objresultBean;
	}

	@RequestMapping("/getPayerBasedonCompany")
	public @ResponseBody ChequeDepositCollectionResultBean getPayerBasedonCompany(@RequestParam String companyCodes) throws CustomException {
		ChequeDepositCollectionResultBean objPendingBlResultBean = new ChequeDepositCollectionResultBean();
		try {
			objPendingBlResultBean = objChqDepoCollectionService.getPayerBasedonCompany(companyCodes);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objPendingBlResultBean;
	} 
	@RequestMapping("/getPayerBasedonCompany1")
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(@RequestParam String companyCodes) throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = objChqDepoCollectionService.getSubAccountCodeListTradeDebtorsCR(companyCodes);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}

	
	
	@RequestMapping(value = "/getViewData")
	public @ResponseBody ChequeDepositCollectionResultBean getViewData(@RequestParam("payerCode") String payerCode) {
		List<ChequeDepositCollectionBean> lChqDepoList = new ArrayList<>();
		ChequeDepositCollectionResultBean objSoaCustomerResultBean = new ChequeDepositCollectionResultBean();
		try {
			try {
				lChqDepoList = objChqDepoCollectionService.getViewData(payerCode);
				objSoaCustomerResultBean.setlChqDepoReportList(lChqDepoList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}
	
	

	@RequestMapping("/getCountryList")
	public @ResponseBody List<CommonUtilityBean> getCountryList() throws CustomException {
		List<CommonUtilityBean> lCountryList = new ArrayList<>();
		try {
			lCountryList = objChqDepoCollectionService.getCountryList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCountryList;
	}
	
	
	
}
