package com.feedertech.salesmktg.customerEmails;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping("customerService/customerEmail")
public class CustomerEmailController {

	@Autowired
	private CustomerEmailService customerEmailService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/customerList")
	public CustomerEmailResultBean getCustomerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		CustomerEmailResultBean customerEmailResultBean = new CustomerEmailResultBean();
		try {
			customerEmailResultBean.setCustomerList(customerEmailService.getCustomerList(limit, offset));
			customerEmailResultBean.setCustomerNames(customerEmailService.getCustomerShortNames());
			customerEmailResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customerEmailResultBean;
	}
	
	@RequestMapping("/customerListNew")
	public CustomerEmailResultBean getCustomerListNew(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		CustomerEmailResultBean customerEmailResultBean = new CustomerEmailResultBean();
		try {
			customerEmailResultBean.setCustomerList(customerEmailService.getCustomerListNew(limit, offset));
			customerEmailResultBean.setCustomerNames(customerEmailService.getCustomerShortNames());
			customerEmailResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3430", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return customerEmailResultBean;
	}

	@RequestMapping("/editCustomer")
	public CustomMasterBean editCustomer(@RequestParam("customerCode") String customerCode) {
		CustomMasterBean customMasterBean = new CustomMasterBean();
		try {
			customMasterBean = customerEmailService.editCustomer(customerCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customMasterBean;
	}

	@RequestMapping("/updateCustomer")
	public CustomerEmailResultBean updateCustomer(@RequestBody CustomMasterBean customMasterBean) {
		CustomerEmailResultBean result = new CustomerEmailResultBean();
		try {
			result = customerEmailService.updateCustomer(customMasterBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	// excel
		@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
		public @ResponseBody CustomerMasterResultBean exportExcel( HttpServletRequest request,HttpServletResponse response) throws CustomException {
			CustomerMasterResultBean reportBuilderResultBean = new CustomerMasterResultBean();
			try {
				customerEmailService.excellexport(ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}

}
