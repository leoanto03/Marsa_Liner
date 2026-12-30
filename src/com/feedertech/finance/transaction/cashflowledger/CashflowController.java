package com.feedertech.finance.transaction.cashflowledger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossBean;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossService;

@Controller
@RequestMapping(value = "app/cashflowledger")
public class CashflowController {
	
//private final static Logger LOGGER = LoggerFactory.getLogger(CashflowController.class);
	
	@Autowired
	CashflowService CashflowService;
	
	@Autowired
	ProfitAndLossService objProfitAndLossService;
	
	@RequestMapping("/list")
	public @ResponseBody CashflowResultBean  list(){

		CashflowResultBean ResultBean = new CashflowResultBean();
		 
		try {
			ResultBean.setList(CashflowService.getList());

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ResultBean;

	}
	
	
	@RequestMapping(value = "/expenseType")
	public @ResponseBody CashflowResultBean gettype() {
		CashflowResultBean ResultBean = null;

		try {
			
			ResultBean = new CashflowResultBean();
			
			
			ResultBean = CashflowService.selectivity();
			
		} catch (CustomException e) {

			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		return ResultBean;

	}
	
	@RequestMapping("/save")
	public @ResponseBody Object save(@RequestBody CashflowBean  bean) throws CustomException {

		CashflowResultBean ResultBean;
		Object isSuccess;
		try {

			ResultBean = new CashflowResultBean();

			isSuccess = CashflowService.save(bean);

		} catch (Exception e) {
			//LOGGER.error("error on closing account" + e);
			throw new CustomException();
		}

		return isSuccess;

	}
		
	@RequestMapping("/edit")
	public @ResponseBody CashflowBean  editvalue(@RequestBody int rowid) throws CustomException {
		CashflowBean bean = new CashflowBean();
		try {
			bean = CashflowService.edit(rowid);
			
		} catch (Exception e) {
			
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody boolean update(@RequestBody CashflowBean update) throws CustomException {
		boolean isSuccess = false;
		
		try {
			isSuccess = CashflowService.update(update);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody int rowid) throws Exception {
		boolean isDeleted = false;
		isDeleted = CashflowService.delete(rowid);
		return isDeleted;
	}
	
	@RequestMapping("/searchList")
	public @ResponseBody CashflowResultBean printbean(@RequestParam("fromdate") String fromdate,@RequestParam("todate") String todate,@RequestParam("vendorCode") String vendorCode) throws CustomException {
		CashflowResultBean ResultBean = new CashflowResultBean();
		
		try {
			//ResultBean.setHeaderList(fuelvoucherService.printbean(rowid));
			ResultBean = new CashflowResultBean();

			ResultBean.setList(CashflowService.getListSearch(fromdate, todate, vendorCode));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		

		return ResultBean;
	}
	
	@RequestMapping(value = "/exportExcelCash", method = RequestMethod.POST)
	public @ResponseBody CashflowBean exportDailyLoadinReportExcel(@RequestParam("fromdate") String fromdate,@RequestParam("todate") String todate,@RequestParam("vendorCode") String vendorCode, HttpServletRequest request,
			
			HttpServletResponse response) {

		CashflowBean  bean = new CashflowBean();
		
		try {
			bean = CashflowService.exportCashflowBean(ConfigurationProps.exportFilesPath, fromdate,todate,vendorCode);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping(value = "/supplier")
	public @ResponseBody CashflowResultBean getlocation() {
		CashflowResultBean ResultBean = null;

		try {
			
			ResultBean = new CashflowResultBean();
			ResultBean = CashflowService.selectivity1();
			
		} catch (CustomException e) {

			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		return ResultBean;

	}


	@RequestMapping("/paymentList")
	public @ResponseBody CashflowResultBean paymentList() throws CustomException {
		CashflowResultBean objBean = null;
		try {
			objBean = new CashflowResultBean();
			objBean = CashflowService.paymentList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/getPaymentDtls")
	public @ResponseBody CashflowResultBean getPaymentDtls(@RequestBody String paymentCode) throws CustomException {
		List<CashflowBean> supplierCur = new ArrayList<>();
		CashflowResultBean objBean = null;

		try {
			objBean = new CashflowResultBean();

			supplierCur = CashflowService.getPaymentDtls(paymentCode);
			objBean.setSupplierListdp(supplierCur);
			
			if(objBean.getSupplierListdp().size()==1){
				objBean.setId(supplierCur.get(0).getId());
			}
			else if(objBean.getSupplierListdp().size()>1){
				
				objBean.setVouchervalue(supplierCur.get(0).getId());
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	
	
	@RequestMapping("/getPaymentDtlsSupplier")
	public @ResponseBody CashflowResultBean getPaymentDtlsSupplier(@RequestParam("supplierCode") String supplierCode,@RequestParam("voucherNo") String voucherNo) throws CustomException {
		List<CashflowBean> supplierCur = new ArrayList<>();
		CashflowResultBean objBean = null;

		try {
			objBean = new CashflowResultBean();

			supplierCur = CashflowService.getPaymentDtlsSupplier(supplierCode,voucherNo);
			objBean.setSupplierListdp1(supplierCur);
			
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/exportPLExcel")
	public @ResponseBody boolean exportPLExcel(@RequestBody ProfitAndLossBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProfitAndLossService.exportPLExcel(ConfigurationProps.exportFilesPath, objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	
}
