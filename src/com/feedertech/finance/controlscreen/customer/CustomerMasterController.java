package com.feedertech.finance.controlscreen.customer;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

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
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.master.lead.LeadMasterService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/customer")
public class CustomerMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CurrencyController.class);
	@Autowired
	private CustomerMasterService customerMasterService;

	@Autowired
	private LeadMasterService leadMasterService;
	
	@Value("${report.export.files.absolutePath}")
	private String customerPath;

	@Autowired
	AuditLogDAO auditLogDao;
	// Getting List

	@RequestMapping("/customerList")
	public @ResponseBody CustomerMasterResultBean getCustomerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws Exception {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(beanLog,"F0200","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userDetails.isAgent();
		System.out.println("list of customers");
		CustomerMasterResultBean objCustomerMasterResultBean = new CustomerMasterResultBean();
		objCustomerMasterResultBean.setCustomerList(customerMasterService.getCustomerList(limit, offset));
		objCustomerMasterResultBean.setCustomerNames(customerMasterService.getCustomerShortNames());
		objCustomerMasterResultBean.setSuccess(true);
		objCustomerMasterResultBean.setAgent(userDetails.isAgent());
		return objCustomerMasterResultBean;

	}

	@RequestMapping("/getListOfDropdowns")
	public @ResponseBody CustomerMasterResultBean getListOfDropdowns() throws Exception {
		CustomerMasterResultBean objCustomerMasterResultBean = new CustomerMasterResultBean();
		objCustomerMasterResultBean.setCountryList(customerMasterService.getCountryList());
		objCustomerMasterResultBean.setPaymentCenterList(customerMasterService.getPaymentCenterList());
		objCustomerMasterResultBean.setCurrencyList(customerMasterService.getCurrencyList());
		objCustomerMasterResultBean.setPortList(customerMasterService.getPortList());
		objCustomerMasterResultBean.setPayerList(customerMasterService.getPayerList());
		objCustomerMasterResultBean.setCustomerTypeList(customerMasterService.getCustomerTypeList());
		objCustomerMasterResultBean.setCustomerNames(customerMasterService.getCustomerShortNames());
		objCustomerMasterResultBean.setEmployeeList(leadMasterService.getEmployeeList());
		objCustomerMasterResultBean.setReferralList(customerMasterService.getReferralList());
		objCustomerMasterResultBean.setSuccess(true);
		return objCustomerMasterResultBean;
	}
	
	@RequestMapping("/getcountrybasedport")
	public @ResponseBody CustomerMasterResultBean getcountrybasedport(@RequestParam String country) throws Exception {
		CustomerMasterResultBean objCustomerMasterResultBean = new CustomerMasterResultBean();
		objCustomerMasterResultBean.setPortList(customerMasterService.getcountrybasedport(country));
		return objCustomerMasterResultBean;
	}

	@RequestMapping("/saveCustomer")
	public @ResponseBody CustomerMasterResultBean saveCustomer(@RequestBody CustomMasterBean customerMasterBean) throws Exception {
		CustomerMasterResultBean result = new CustomerMasterResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = customerMasterService.saveCustomer(customerMasterBean,userDetails.getUserId());
		String mloCode = customerMasterService.getMloCode(customerMasterBean.getCustomerShortName());
		if (customerMasterBean.isLeadStatus() && isSaved) {
			isSaved = leadMasterService.processLead(customerMasterBean.getLeadId(), 3, mloCode);
		}
		if (isSaved) {
			result.setCustomerCode(mloCode);
			result.setMessage("Inserted Sucessfully");
			result.setSuccess(true);
			result.setType("sucess");
		}else {
			result.setMessage("Customer Category existing for this date.");
			result.setSuccess(false);
		}
		return result;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody CustomerMasterResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("customercode") String code, HttpServletRequest request) throws CustomException {
		CustomerMasterResultBean resultBean= new CustomerMasterResultBean();
		try {
			 
//			String filepath = ConfigurationProps.cashbankpaymentModelData+"/"+cashbankpaymentModelData;
			//String filepath = "/home/iwsfeedertech/NASIR/GeneratedFiles/supportingfiles/"+cashbankpaymentModelData;
			
			//String filepath = "/home/paragon/iwsfeedertech/NASIR/GeneratedFiles/supportingfiles/"+purInvoiceNo;
			
			String filepath = customerPath+"Customer/" +code;

			
			String path = filepath +"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			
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
			
			customerMasterService.insertFiles(code, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping("/getCurrency")
	public @ResponseBody Double getCurrency(@RequestParam("currencyCode") String currencyCode) throws Exception {
		Double exRate = customerMasterService.getCurrency(currencyCode);
		return exRate;
	}

	@RequestMapping("/deleteCustomer")
	public @ResponseBody boolean deleteCustomer(@RequestParam("customerCode") String customerCode) throws Exception {
		boolean isDelete = customerMasterService.deleteCustomer(customerCode);
		return isDelete;
	}

	@RequestMapping("/editCustomer")
	public @ResponseBody CustomMasterBean editCustomer(@RequestParam("customerCode") String customerCode) throws Exception {

		CustomMasterBean customMasterBean = new CustomMasterBean();
		customMasterBean = customerMasterService.editCustomer(customerCode);
		return customMasterBean;
	}

	@RequestMapping("/checkCustomerExist")
	public @ResponseBody CustomerMasterResultBean checkCustomerExist(@RequestBody CustomMasterBean customerMasterBean) throws Exception {
		CustomerMasterResultBean customerMasterResultBean = new CustomerMasterResultBean();
		try {
			boolean isExist = customerMasterService.checkCustomerExist(customerMasterBean);
			boolean isCustomerNameExists = customerMasterService.checkCustomerNameExist(customerMasterBean);
			customerMasterResultBean.setIsExists(isExist);
			customerMasterResultBean.setCustomerNameExists(isCustomerNameExists);
			customerMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			customerMasterResultBean.setSuccess(false);
		}
		return customerMasterResultBean;
	}

	@RequestMapping("/viewCustomer")
	public @ResponseBody CustomMasterBean viewCustomer(@RequestParam("customerCode") String customerCode) throws Exception {

		CustomMasterBean customMasterBean = new CustomMasterBean();
		if(customerCode.startsWith("CP")) {
			customMasterBean = customerMasterService.viewCustomerCP(customerCode);
		}else {
		customMasterBean = customerMasterService.viewCustomer(customerCode);
		List<CustomerMasterCommDetail> customerMasterCommDetails = customerMasterService.getCustomCommDetail(customerCode)
				.getCustomerMasterCommDetails();
		//List<CustomerMasterCategoryDtlBean> customerMasterCategoryDetails = customerMasterService.getCategory(customerCode).getlCustomerCategory();
		customerMasterCommDetails.addAll(leadMasterService.getCustomerCommDetail(customerCode).getCustomerMasterCommDetails());
		customMasterBean.setCustomerMasterCommDetails(customerMasterCommDetails);
		//customMasterBean.setlCustomerCategory(customerMasterCategoryDetails);
		}
		return customMasterBean;
	}
	
	@RequestMapping("/viewCustomerWithPayer")
	public @ResponseBody CustomMasterBean viewCustomerWithPayerName(@RequestParam("customerCode") String customerCode) throws Exception {
		
		CustomMasterBean customMasterBean = new CustomMasterBean();
		if(customerCode.startsWith("CP")) {
			customMasterBean = customerMasterService.viewCustomerCP(customerCode);
		}else {
			customMasterBean = customerMasterService.viewCustomerWithPayerName(customerCode);
			List<CustomerMasterCommDetail> customerMasterCommDetails = customerMasterService.getCustomCommDetail(customerCode)
					.getCustomerMasterCommDetails();
			//List<CustomerMasterCategoryDtlBean> customerMasterCategoryDetails = customerMasterService.getCategory(customerCode).getlCustomerCategory();
			customerMasterCommDetails.addAll(leadMasterService.getCustomerCommDetail(customerCode).getCustomerMasterCommDetails());
			customMasterBean.setCustomerMasterCommDetails(customerMasterCommDetails);
			//customMasterBean.setlCustomerCategory(customerMasterCategoryDetails);
		}
		return customMasterBean;
	}

	@RequestMapping("/saveCustomerDetail")
	public @ResponseBody CustomerMasterResultBean saveLeadDetail(@RequestBody CustomerMasterCommDetail customerMasterCommDetail) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		CustomerMasterResultBean customMaster = new CustomerMasterResultBean();
		boolean isSaved = customerMasterService.saveCustomCommDetail(customerMasterCommDetail,userDetails.getUserId());
		if (isSaved) {
			List<CustomerMasterCommDetail> customerMasterCommDetails = customerMasterService.getCustomCommDetail(
					customerMasterCommDetail.getCustomId()).getCustomerMasterCommDetails();
			customerMasterCommDetails.addAll(leadMasterService.getCustomerCommDetail(customerMasterCommDetail.getCustomId())
					.getCustomerMasterCommDetails());
			customMaster.setCustomerMasterCommDetails(customerMasterCommDetails);
			customMaster.setMessage("Inseretd Sucessfully");
			customMaster.setSuccess(true);
			customMaster.setType("sucess");
		}
		return customMaster;
	}

	@RequestMapping("/updateCustomerDetail")
	public @ResponseBody CustomerMasterResultBean updateLeadDetail(@RequestBody CustomerMasterCommDetail customerMasterCommDetail) throws Exception {
		CustomerMasterResultBean customMaster = new CustomerMasterResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = customerMasterService.updateCustomerCommDetail(customerMasterCommDetail,userDetails.getUserId());
		if (isSaved) {
			List<CustomerMasterCommDetail> customerMasterCommDetails = customerMasterService.getCustomCommDetail(
					customerMasterCommDetail.getCustomId()).getCustomerMasterCommDetails();
			customerMasterCommDetails.addAll(leadMasterService.getCustomerCommDetail(customerMasterCommDetail.getCustomId())
					.getCustomerMasterCommDetails());
			customMaster.setCustomerMasterCommDetails(customerMasterCommDetails);
			customMaster.setMessage("Updated Sucessfully");
			customMaster.setSuccess(true);
			customMaster.setType("sucess");
		}
		return customMaster;
	}

	@RequestMapping("/deleteCustomerComm")
	public @ResponseBody CustomerMasterResultBean deleteLeadComm(@RequestParam("customCommId") String customCommId,
			@RequestParam("customId") String mloCode) throws Exception {
		CustomerMasterResultBean customMaster = new CustomerMasterResultBean();
		boolean isDelete = customerMasterService.deleteCustomerComm(customCommId, mloCode);
		if (isDelete) {
			customMaster.setCustomerMasterCommDetails(customerMasterService.getCustomCommDetail(mloCode).getCustomerMasterCommDetails());
			customMaster.setMessage("Deleted Sucessfully");
			customMaster.setSuccess(true);
			customMaster.setType("sucess");
		}
		return customMaster;
	}
	
	/*@RequestMapping("/deleteCustomerCategory")
	public @ResponseBody CustomerMasterResultBean deleteCategory(@RequestParam("customId") String mloCode) throws Exception {
		CustomerMasterResultBean customMaster = new CustomerMasterResultBean();
		boolean isDelete = customerMasterService.deleteCategory(mloCode);
		if (isDelete) {
			customMaster.setCustomerCategoryList(customerMasterService.getCategory(mloCode).getCustomerCategoryList());
			customMaster.setMessage("Deleted Sucessfully");
			customMaster.setSuccess(true);
			customMaster.setType("sucess");
		}
		return customMaster;
	}*/
	
	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody CustomerMasterResultBean exportExcel( HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CustomerMasterResultBean reportBuilderResultBean = new CustomerMasterResultBean();
		try {
			customerMasterService.excellexport(ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/checkRights")
	public @ResponseBody boolean checkRights() throws Exception {
		boolean check = customerMasterService.checkRights();
		return check;
	}
	
	/*@RequestMapping("/saveCustomerCategory")
	public @ResponseBody CustomerMasterResultBean saveCategory(@RequestBody CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception {
		CustomerMasterResultBean bean = new CustomerMasterResultBean();
		try {
			bean = customerMasterService.saveCustomerCategory(customerMasterCategory);
			bean.setMessage("Inserted Sucessfully");
			bean.setSuccess(true);
			bean.setType("success");
			
		}catch (Exception e) {
			e.printStackTrace();				
		}
		return bean;
	}

	@RequestMapping("/updateCustomerCategory")
	public @ResponseBody CustomerMasterResultBean updateCategory(@RequestBody CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception {
		CustomerMasterResultBean result = new CustomerMasterResultBean();
		//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = customerMasterService.updateCategory(customerMasterCategory);
		//String mloCode = customerMasterService.getMloCode(customerMasterBean.getCustomerShortName());
		
		if (isSaved) {
			//result.setCustomerCode(mloCode);
			result.setMessage("Updated Sucessfully");
			result.setSuccess(true);
			result.setType("sucess");
		}
		return result;
	}*/

	@RequestMapping("/getCustCatHistory")
	public @ResponseBody CustomerMasterResultBean getCustCatHistory(@RequestParam("customerCode") String customerCode) throws Exception {
		CustomerMasterResultBean bean = new CustomerMasterResultBean();
		bean.setSuccess(false);
		try {
			bean = customerMasterService.getCustCatHistory(customerCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody CustomMasterBean objcustomer) {
		boolean isdeleted = false;
		try {
			isdeleted = customerMasterService.delete(objcustomer);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	@RequestMapping("/getCustRank")
	public @ResponseBody CustomerMasterResultBean getCustRank(@RequestParam("customerCode") String customerCode) throws Exception {
		CustomerMasterResultBean bean = new CustomerMasterResultBean();
		bean.setSuccess(false);
		try {
			bean = customerMasterService.getCustRank(customerCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}


	@RequestMapping("/updateCustomerCredtCont")
	public @ResponseBody CustomerMasterResultBean updateCustomerCredtCont(@RequestBody CustomMasterBean customerMasterBean) throws Exception {
		CustomerMasterResultBean result = new CustomerMasterResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = customerMasterService.updateCustomerCredtCont(customerMasterBean,userDetails.getUserId());
		String mloCode = customerMasterService.getMloCode(customerMasterBean.getCustomerShortName());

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
	
	@RequestMapping("/saveuploadfileCCA")
	public @ResponseBody CustomerMasterResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("customercode") String code,@RequestParam("passkey") String passkey, HttpServletRequest request) throws CustomException {
		CustomerMasterResultBean resultBean= new CustomerMasterResultBean();
		try {
			
			String filepath = customerPath+"Customer/" +code;

			
			String path = filepath +"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			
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
			
			customerMasterService.insertFilesCCA(code, FileNameUtil.sanitize(file.getOriginalFilename()),filepath,passkey);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	

	@RequestMapping(value = "/getCrrListByCustomer", method = RequestMethod.GET)
    public @ResponseBody List<QuotationBean> getCrrListByCustomer(@RequestParam("customerCode") String customerCode) {
        List<QuotationBean> crrList = new ArrayList<>();
        try {
            // Pull tracking metrics out of the core context thread
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String currentUserId = userDetails.getUserId();
            
            if (customerCode != null && !customerCode.trim().isEmpty()) {
                crrList = customerMasterService.getCrrListForCustomerProfile(customerCode, currentUserId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return crrList;
    }

	
	@RequestMapping(value = "/getbookingListByCustomer", method = RequestMethod.GET)
	public @ResponseBody BookingRequestResultBean listForCustomerProfile(
	        @RequestParam("customerCode") String customerCode) throws CustomException {
	    
	    BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    
	    try {
	        String userId = userDetails.getUserId();
	        // Route down to the service layer passing the exact targeted customer profile identifier
	        bookingRequestResultBean.setlBookingRequest(
	        		customerMasterService.getBookingRequestListForCustomerProfile( userId, customerCode)
	        );
	        bookingRequestResultBean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        throw new CustomException();
	    }
	    
	    return bookingRequestResultBean;
	}
	
	@RequestMapping(value = "/getInvoiceListByCustomer", method = RequestMethod.GET)
	public @ResponseBody InvoiceResultBean getInvoiceListByCustomer(
	        @RequestParam("customerCode") String customerCode) throws CustomException {
	    
	    InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    
	    try {
	        if (customerCode != null && !customerCode.trim().isEmpty()) {
	            List<InvoiceBean> list = customerMasterService.getInvoiceListForCustomerProfile(customerCode, userDetails.getUserId());
	            invoiceResultBean.setInvoiceBean(list);
	            invoiceResultBean.setSuccess(true);
	        } else {
	            invoiceResultBean.setSuccess(false);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        invoiceResultBean.setSuccess(false);
	        throw new CustomException();
	    }
	    
	    return invoiceResultBean;
	}
	
	

	@RequestMapping(value = "/getQuoteListByCustomer", method = RequestMethod.GET)
    public @ResponseBody List<QuotationBean> getQuoteListByCustomer(@RequestParam("customerCode") String customerCode) {
        List<QuotationBean> crrList = new ArrayList<>();
        try {
            // Pull tracking metrics out of the core context thread
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String currentUserId = userDetails.getUserId();
            
            if (customerCode != null && !customerCode.trim().isEmpty()) {
                crrList = customerMasterService.getQuoteListByCustomerProfile(customerCode, currentUserId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return crrList;
    }
}
