package com.feedertech.finance.controlscreen.payer;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.PayerCustomMasterBean;
import com.feedertech.common.model.PayerMasterResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/payer")
public class PayerMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CurrencyController.class);
	@Autowired
	private PayerMasterService payerMasterService;
	
	@Value("${report.export.files.absolutePath}")
	private String payerPath;

	@Autowired
	AuditLogDAO auditLogDao;
	// Getting List

	@RequestMapping("/payerList")
	public @ResponseBody PayerMasterResultBean getCustomerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userDetails.isAgent();
		System.out.println("list of customers");
		PayerMasterResultBean objCustomerMasterResultBean = new PayerMasterResultBean();
		objCustomerMasterResultBean.setCustomerList(payerMasterService.getCustomerList(limit, offset));
		objCustomerMasterResultBean.setCustomerNames(payerMasterService.getCustomerShortNames());
		objCustomerMasterResultBean.setlPortMasterBeanExcel(payerMasterService.getExcelDetails());
		objCustomerMasterResultBean.setSuccess(true);
		objCustomerMasterResultBean.setAgent(userDetails.isAgent());
		try {
			auditLogDao.auditLogForInsertList(new Object(), "F0288", "", "List");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objCustomerMasterResultBean;
	}

	@RequestMapping("/getListOfDropdowns")
	public @ResponseBody PayerMasterResultBean getListOfDropdowns() throws Exception {
		PayerMasterResultBean objCustomerMasterResultBean = new PayerMasterResultBean();
		objCustomerMasterResultBean.setCountryList(payerMasterService.getCountryList());
		objCustomerMasterResultBean.setPaymentCenterList(payerMasterService.getPaymentCenterList());
		objCustomerMasterResultBean.setCurrencyList(payerMasterService.getCurrencyList());
		objCustomerMasterResultBean.setPortList(payerMasterService.getPortList());
		objCustomerMasterResultBean.setPayerList(payerMasterService.getPayerList());
		objCustomerMasterResultBean.setCustomerTypeList(payerMasterService.getCustomerTypeList());
		objCustomerMasterResultBean.setCustomerNames(payerMasterService.getCustomerShortNames());
		objCustomerMasterResultBean.setLocationList(payerMasterService.getLocationList());
		objCustomerMasterResultBean.setListCountryCodeList(payerMasterService.getListCountryCodeList());
		objCustomerMasterResultBean.setSuccess(true);
		return objCustomerMasterResultBean;
	}

	@RequestMapping("/saveCustomer")
	public @ResponseBody PayerMasterResultBean saveCustomer(@RequestBody PayerCustomMasterBean customerMasterBean) throws Exception {
		PayerMasterResultBean result = new PayerMasterResultBean();
		boolean isSaved = payerMasterService.saveCustomer(customerMasterBean);
		String payerCode = payerMasterService.getMloCode(customerMasterBean.getCustomerShortName());
		if (isSaved) {
			result.setMessage("Inserted Sucessfully");
			result.setCustomerCode(payerCode);
			result.setSuccess(true);
			result.setType("sucess");
		}
		return result;
	}

	@RequestMapping("/updatePayerCredtCont")
	public @ResponseBody PayerMasterResultBean updatePayerCredtCont(@RequestBody PayerCustomMasterBean customerMasterBean) throws Exception {
		PayerMasterResultBean result = new PayerMasterResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = payerMasterService.updatePayerCredtCont(customerMasterBean,userDetails.getUserId());
		String mloCode = payerMasterService.getMloCode(customerMasterBean.getCustomerShortName());

		if (isSaved) {
			result.setCustomerCode(mloCode);
			result.setMessage("Updated Sucessfully");
			result.setSuccess(true);
			result.setType("sucess");
		}else {
			result.setMessage("Customer not updated.");
			result.setSuccess(false);
		}
		return result;
	}
	
	@RequestMapping("/updatePayerFinanceDtl")
	public @ResponseBody PayerMasterResultBean updatePayerFinanceDtl(@RequestBody PayerCustomMasterBean customerMasterBean) throws Exception {
		PayerMasterResultBean result = new PayerMasterResultBean();
		boolean isSaved = payerMasterService.updatePayerFinanceDtl(customerMasterBean);
		if (isSaved) {
			result.setMessage("Updated Sucessfully");
			result.setSuccess(true);
			result.setType("sucess");
		}
		return result;
	}	

	@RequestMapping("/getCurrency")
	public @ResponseBody Double getCurrency(@RequestParam("currencyCode") String currencyCode) throws Exception {
		Double exRate = payerMasterService.getCurrency(currencyCode);
		return exRate;
	}

	@RequestMapping("/deleteCustomer")
	public @ResponseBody HashMap<Boolean,String> deleteCustomer(@RequestParam("customerCode") String customerCode) throws Exception {
		HashMap<Boolean,String> res = payerMasterService.deleteCustomer(customerCode);
		return res;
	}

	@RequestMapping("/editCustomer")
	public @ResponseBody PayerCustomMasterBean editCustomer(@RequestParam("customerCode") String customerCode) throws Exception {

		PayerCustomMasterBean customMasterBean = new PayerCustomMasterBean();
		customMasterBean = payerMasterService.editCustomer(customerCode);
		return customMasterBean;
	}

	@RequestMapping("/checkCustomerExist")
	public @ResponseBody PayerMasterResultBean checkCustomerExist(@RequestBody PayerCustomMasterBean customerMasterBean) throws Exception {
		PayerMasterResultBean customerMasterResultBean = new PayerMasterResultBean();
		try {
			boolean isExist = payerMasterService.checkCustomerExist(customerMasterBean);
			boolean isCustomerNameExists = payerMasterService.checkCustomerNameExist(customerMasterBean);
			customerMasterResultBean.setIsExists(isExist);
			customerMasterResultBean.setCustomerNameExists(isCustomerNameExists);
			customerMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			customerMasterResultBean.setSuccess(false);
		}
		return customerMasterResultBean;
	}

	@RequestMapping("/viewCustomer")
	public @ResponseBody PayerCustomMasterBean viewCustomer(@RequestParam("customerCode") String customerCode) throws Exception {

		PayerCustomMasterBean customMasterBean = new PayerCustomMasterBean();
		if(customerCode.startsWith("CP")) {
			customMasterBean = payerMasterService.viewCustomerCP(customerCode);
		}else {
		customMasterBean = payerMasterService.viewCustomer(customerCode);
		customMasterBean.setConnectedCustomerList(payerMasterService.getrelatedCustomer(customerCode));
		}
		return customMasterBean;
	}
	
	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody PayerMasterResultBean exportExcel(@RequestBody PayerMasterResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		PayerMasterResultBean reportBuilderResultBean = new PayerMasterResultBean();
		try {
			payerMasterService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody PayerMasterResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("customercode") String code, HttpServletRequest request) throws CustomException {
		PayerMasterResultBean resultBean= new PayerMasterResultBean();
		try {
			 
//			String filepath = ConfigurationProps.cashbankpaymentModelData+"/"+cashbankpaymentModelData;
			//String filepath = "/home/iwsfeedertech/NASIR/GeneratedFiles/supportingfiles/"+cashbankpaymentModelData;
			
			//String filepath = "/home/paragon/iwsfeedertech/NASIR/GeneratedFiles/supportingfiles/"+purInvoiceNo;
			
			String filepath = payerPath+"Payer/" +code;

			
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			
			 File directory = new File(filepath);
			    if (! directory.exists()){
			        directory.mkdirs();
			        
			    }

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			payerMasterService.insertFiles(code, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody PayerCustomMasterBean objcustomer) {
		boolean isdeleted = false;
		try {
			isdeleted = payerMasterService.delete(objcustomer);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}

}
