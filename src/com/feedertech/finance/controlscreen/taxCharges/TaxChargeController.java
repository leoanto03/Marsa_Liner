package com.feedertech.finance.controlscreen.taxCharges;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "/hospital/accounts/manageTax")
public class TaxChargeController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TaxChargeController.class);

	@Autowired
	private TaxChargeService manageTaxService;
	
	@Autowired
	AuditLogDAO auditLogDao;


	@RequestMapping(value = "/list")
	public  TaxChargeResultBean getList() {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {

			taxchargeResultBean.setTaxList(manageTaxService.getTaxList());
			taxchargeResultBean.setSuccess(true);
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3549", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return taxchargeResultBean;

	}

	@RequestMapping(value = "/subTaxList")
	public @ResponseBody TaxChargeResultBean getSubTaxList() {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {
			taxchargeResultBean = manageTaxService.getSubTaxList();
			taxchargeResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return taxchargeResultBean;
	}

	@RequestMapping(value = "/methodList")
	public @ResponseBody TaxChargeResultBean getMethodList() {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {
			taxchargeResultBean = manageTaxService.getValueList();
			taxchargeResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return taxchargeResultBean;
	}

	@RequestMapping(value = "/acctList")
	public @ResponseBody TaxChargeResultBean getAcctList(@RequestParam("subGrp") String subGrp) {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {
			taxchargeResultBean = manageTaxService.getAcctList(subGrp);
			taxchargeResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return taxchargeResultBean;
	}

	@RequestMapping(value = "/typeList")
	public @ResponseBody TaxChargeResultBean getTypeList() {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {
			taxchargeResultBean = manageTaxService.getTypeList();
			taxchargeResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return taxchargeResultBean;
	}

	@RequestMapping(value = "/save")
	public @ResponseBody TaxChargeResultBean save(@RequestBody TaxChargeBean taxchargeBean) {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		boolean isSuccess = false;
		try {

			taxchargeResultBean = manageTaxService.insertManageTax(taxchargeBean);

		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return taxchargeResultBean;

	}

	@RequestMapping(value = "/delete")
	public @ResponseBody TaxChargeResultBean deleteTax(@RequestBody Integer taxId) {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {
			taxchargeResultBean.setSuccess(manageTaxService.deleteTax(taxId));

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return taxchargeResultBean;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody TaxChargeBean editManageTax(@RequestBody Integer taxId) throws Exception {
		try {
			return manageTaxService.editManageTax(taxId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean update(@RequestBody TaxChargeBean taxchargeBean) {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = manageTaxService.updateManageTax(taxchargeBean);

		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return isSuccess;

	}

	@RequestMapping(value = "/checkAccount")
	public @ResponseBody TaxChargeResultBean checkAccount(@RequestParam("taxTypeId") int taxTypeId, @RequestParam("formCode") String formCode) {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {
			taxchargeResultBean.setAccountCode(manageTaxService.checkAccount(taxTypeId, formCode));
			taxchargeResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return taxchargeResultBean;
	}

	@RequestMapping(value = "/getChildTaxDetails")
	public @ResponseBody TaxChargeResultBean getChildTaxDetails(@RequestParam("subTaxId") int subTaxId) {
		TaxChargeResultBean taxchargeResultBean = new TaxChargeResultBean();
		try {
			taxchargeResultBean.setManageTax(manageTaxService.getChildTaxDetails(subTaxId));
			taxchargeResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return taxchargeResultBean;

	}
	}
