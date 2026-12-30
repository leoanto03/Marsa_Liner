package com.feedertech.master.crmCustomer;


import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;




@Controller
@RequestMapping(value = "api/customer")
public class CRMCustomerController {
	
	@Autowired
	private CRMCustomerService customerService;
	
	@RequestMapping("/list")
	public List<CRMCustomer> getCustomerList() {
		//System.out.println("Get all Customer...");

		List<CRMCustomer> customerList = new ArrayList<>();
		
		customerList=customerService.getCustomerList();

		return customerList;
	}
	
	
	@RequestMapping("/detailslist")
	public List<CRMCustomer> getCustdtlist() {
		//System.out.println("Get cust dtl list..");

		List<CRMCustomer> details = new ArrayList<>();

		details = customerService.getCustdtlist();

		return details;
	}
	
	
	@RequestMapping("/getCustomerprofilelist")
	public List<CRMCustomer> getCustAlllist() {
		//System.out.println("Get cust dtl list..");

		List<CRMCustomer> details = new ArrayList<>();

		details = customerService.getCustAlllist();

		return details;
	}
	
	
	//searchRatequote
	@RequestMapping(value = "/searchRatequote", method = RequestMethod.POST)
	public List<CRMCustomer> getsearchRatequote(@RequestBody CRMCustomer customer) {
		//System.out.println("Get cust dtl list..");

		List<CRMCustomer> details = new ArrayList<>();

		details = customerService.getsearchRatequote(customer);

		return details;
	}
	
	@RequestMapping(value = "/getSearchExcel")
	public 		boolean getSearchExcel(@RequestBody CRMCustomer customer) {
		CRMCustomerResultBean rb = new CRMCustomerResultBean();
		
		CRMCustomer rbean=new CRMCustomer();
		boolean isSuccess = false;
 		try {		
 			
 				
 			isSuccess=customerService.exportSearchExcel( customer,ConfigurationProps.exportFilesPath);	
 			
 			
 		
 		
 		
		
 		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	
	
	
	
	@RequestMapping(value = "/create" ,method = RequestMethod.POST)
	public @ResponseBody CRMCustomer save(@RequestBody CRMCustomer customer) {
		CRMCustomer objbranchResultBean = new CRMCustomer();
		try {
			objbranchResultBean = customerService.insert(customer);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	
	@RequestMapping("/countrydropdown")
	public List<CRMCustomer> getDropDown() {
	
		List<CRMCustomer> List = new ArrayList<>();
		
		List=customerService.getCountryDropDown();

		return List;
	}
	
	
	
	@RequestMapping("/payerdropdown")
	public List<CRMCustomer> getpayerDropDown() {
	
		List<CRMCustomer> List = new ArrayList<>();
		
		List=customerService.getpayerDropDown();

		return List;
	}

	
	@RequestMapping("/territory")
	public List<CRMCustomer> getTerDropDown() {
	
		List<CRMCustomer> List = new ArrayList<>();
		
		List=customerService.getTerDropDown();

		return List;
	}
	@RequestMapping("/getsales")
	public @ResponseBody List<SelectivityBean> getportisocde (@RequestParam("code") String bookingNo) throws CustomException {
		/////////////////ports loaded along with sequence////////////////
		List<SelectivityBean> voyageLst = new ArrayList<SelectivityBean>();
	
			voyageLst = customerService.getportisocde(bookingNo);
		
		return voyageLst;
	}
	
	

	
	
	@RequestMapping("/currencydropdown")
	public List<CRMCustomer> getCurrencyDropDown() {
	
		List<CRMCustomer> List = new ArrayList<>();
		
		List=customerService.getCurrencyDropDown();

		return List;
	}
	
	@RequestMapping("/statedropdown")
	public List<CRMCustomer> getStateDropDown() {
	
		List<CRMCustomer> List = new ArrayList<>();
		
		List=customerService.getStateDropDown();

		return List;
	}
	
	@RequestMapping("/creditApprovedBy")
	public List<CRMCustomer> creditApprovedBy() {
	
		List<CRMCustomer> List = new ArrayList<>();
		
		List=customerService.creditApprovedBy();

		return List;
	}
	
	@RequestMapping(value="/delete") 
	public @ResponseBody CRMCustomer deleteCustomer(@RequestBody String customerCode)
	 {
		CRMCustomer customerBean = new CRMCustomer();
		customerBean = customerService.delete(customerCode);
		return customerBean;
		
	}
	
	@RequestMapping(value="/deleteWebRegisterDetail") 
	public @ResponseBody CRMCustomer deleteWebRegisterDetail(@RequestBody Integer webRegUniqId)
	 {
		CRMCustomer customerBean = new CRMCustomer();
		customerBean = customerService.deleteWebRegisterDetail(webRegUniqId);
		return customerBean;
		
	}
	
	
	
	@RequestMapping(value="/edit") 
	public CRMCustomer getCustomerEdit(@RequestParam("custCode") String custCode) {
	
		CRMCustomer customerBean = new CRMCustomer();
		
		customerBean=customerService.getCustomerEdit(custCode);
		

		return customerBean;
	}
	
	@RequestMapping(value = "/update" ,method = RequestMethod.POST)
	public @ResponseBody CRMCustomer Update(@RequestBody CRMCustomer customer) {
		CRMCustomer objbranchResultBean = new CRMCustomer();
		try {
			objbranchResultBean = customerService.update(customer);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	@RequestMapping("/saveuploadfile")
	public @ResponseBody CRMCustomerResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("custCode") String dbCode, HttpServletRequest request) throws CustomException {
		CRMCustomerResultBean objDataBankResultBean= new CRMCustomerResultBean();
		FileOutputStream fos = null;
		try {

			
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			customerService.insertFiles(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return objDataBankResultBean;
	}
	@RequestMapping("/saveuploadfile1")
	public @ResponseBody CRMCustomerResultBean saveuploadfile1(@RequestParam("file1") MultipartFile file,@RequestParam("custCode") String dbCode, HttpServletRequest request) throws CustomException {
		CRMCustomerResultBean objDataBankResultBean= new CRMCustomerResultBean();
		FileOutputStream fos = null;
		try {

			
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			customerService.insertFiles1(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return objDataBankResultBean;
	}
	
	@RequestMapping("/saveuploadfiletax")
	public @ResponseBody CRMCustomerResultBean saveuploadfiletax(@RequestParam("filestax") MultipartFile file,@RequestParam("custCode") String dbCode, HttpServletRequest request) throws CustomException {
		CRMCustomerResultBean objDataBankResultBean= new CRMCustomerResultBean();
		FileOutputStream fos = null;
		
		try {

			
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			customerService.insertFilesTax(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return objDataBankResultBean;
	}
	
	
	
	
	@RequestMapping("/saveuploadfilegst")
	public @ResponseBody CRMCustomerResultBean saveuploadfilegst(@RequestParam("filesgst") MultipartFile file,@RequestParam("custCode") String dbCode, HttpServletRequest request) throws CustomException {
		CRMCustomerResultBean objDataBankResultBean= new CRMCustomerResultBean();
		FileOutputStream fos = null;
		
		try {

			
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			customerService.insertFilesGst(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return objDataBankResultBean;
	}
	
	@RequestMapping("/saveuploadfile2")
	public @ResponseBody CRMCustomerResultBean saveuploadfile2(@RequestParam("file2") MultipartFile file,@RequestParam("custCode") String dbCode, HttpServletRequest request) throws CustomException {
		CRMCustomerResultBean objDataBankResultBean= new CRMCustomerResultBean();
		FileOutputStream fos = null;
		
		try {

			
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			customerService.insertFiles2(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return objDataBankResultBean;
	}
	
	@RequestMapping("/saveuploadfile3")
	public @ResponseBody CRMCustomerResultBean saveuploadfile3(@RequestParam("file3") MultipartFile file,@RequestParam("custCode") String dbCode, HttpServletRequest request) throws CustomException {
		CRMCustomerResultBean objDataBankResultBean= new CRMCustomerResultBean();
		FileOutputStream fos = null;
		try {

			
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			customerService.insertFiles3(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return objDataBankResultBean;
	}
	
	
	
	@RequestMapping(value = "/getExcel")
	public CRMCustomerResultBean getExcel(@RequestBody CRMCustomer bean) {
		CRMCustomerResultBean rb = new CRMCustomerResultBean();
		
		CRMCustomer rbean=new CRMCustomer();
 		try {		
 			String	filename="";
 				
 				filename=customerService.exportExcel( bean,ConfigurationProps.exportFilesPath);	
 			
 			
 		
 		rb.setFilePath(filename);
 		rb.setSuccess(true);
		
 		} catch (Exception e) {
			e.printStackTrace();
		}
		return rb;
	}	
	
	
	@RequestMapping(value = "/CustomerWebRegister" ,method = RequestMethod.POST)
	public CRMCustomer CustomerWebRegister(@RequestBody CRMCustomer UserAdminMasterBean) {
		CRMCustomer objbranchResultBean = new CRMCustomer();
		try {
			objbranchResultBean = customerService.CustomerWebRegister(UserAdminMasterBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	
	
	

	@RequestMapping(value = "/website" ,method = RequestMethod.POST)
	public CRMCustomer approve(@RequestBody CRMCustomer UserAdminMasterBean) {
		CRMCustomer objbranchResultBean = new CRMCustomer();
		try {
			objbranchResultBean = customerService.approve(UserAdminMasterBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	
	
	

	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody CRMCustomerResultBean search(@RequestBody CRMcustomerListBean bean) throws Exception {
		CRMCustomerResultBean resbean = new CRMCustomerResultBean();
		try {
			resbean = customerService.search(bean);
			resbean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resbean.setSuccess(false);

		}
		return resbean;

	}
	//CustomerTransaction search
	@RequestMapping(value = "/searchCustomerTransaction", method = RequestMethod.POST)
	public List<CRMCustomer> getsearchCustomerTransaction(@RequestBody CRMCustomer customer) {
		//System.out.println("Get cust tran list..");

		List<CRMCustomer> details = new ArrayList<>();

		details = customerService.getsearchCustomerTransaction(customer);

		return details;
	}
	
	@RequestMapping(value = "/searchRateQ", method = RequestMethod.POST)
	public List<CRMCustomer> getsearchRateQ(@RequestBody CRMCustomer customer) {
		//System.out.println("Get cust tran list..");

		List<CRMCustomer> details = new ArrayList<>();

		details = customerService.getsearchRateQ(customer);

		return details;
	}
	
	@RequestMapping("/getInvType")
	public @ResponseBody CRMCustomerResultBean getInvType (@RequestParam("invoiceNo") String bookingNo) throws CustomException {
		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
	
		rbean = customerService.getInvType(bookingNo);
		
		return rbean;
	}
	
	@RequestMapping(value = "/searchDetention", method = RequestMethod.POST)
	public List<CRMCustomer> getsearchDetention(@RequestBody CRMCustomer customer) {
		//System.out.println("Get cust tran list..");

		List<CRMCustomer> details = new ArrayList<>();

		details = customerService.getsearchDetention(customer);

		return details;
	}
	
	
	@RequestMapping("/creditApproved")
	public @ResponseBody CRMCustomerResultBean creditApproved (@RequestParam("userID") String userID) throws CustomException {
		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
	
		rbean = customerService.creditApproved(userID);
		
		return rbean;
	}
	
	@RequestMapping("/creditReject")
	public @ResponseBody CRMCustomerResultBean creditReject (@RequestParam("userID") String userID) throws CustomException {
		CRMCustomerResultBean  rbean = new CRMCustomerResultBean ();
	
		rbean = customerService.creditReject(userID);
		
		return rbean;
	}
	
	
	//bookingcancellationlist
		@RequestMapping(value = "/bookingcancellationlist", method = RequestMethod.POST)
		public List<CRMCustomer> getbookingcancellationlist(@RequestBody CRMCustomer customer) {
			//System.out.println("Get cust tran list..");

			List<CRMCustomer> details = new ArrayList<>();

			details = customerService.getbookingcancellationlist(customer);

			return details;
		}
		
		//bookingcancellationlist
		@RequestMapping(value = "/getsalescallEntryList", method = RequestMethod.POST)
		public List<CRMCustomer> getsalescallEntryList(@RequestBody CRMCustomer customer) {
			//System.out.println("Get cust tran list..");

			List<CRMCustomer> getsalescallEntryList = new ArrayList<>();

			getsalescallEntryList = customerService.getsalescallEntryList(customer);

			return getsalescallEntryList;
		}			
}

