package com.feedertech.master.general.customerPayerCodeCreation;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/customerCC")
public class CustPayCodeController {

	@Autowired
	CustPayCodeService custPayCodeService;
	
	@RequestMapping(value = "/list")
	public @ResponseBody CustPayCodeResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();		
		try {
			
			rbean.setlCustomerDet(custPayCodeService.getList(limit,offset));
			rbean.setSuccess(true);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody CustPayCodeResultBean save(@RequestBody CustPayCodeBean objBean) throws Exception {
		
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();		
		try {
			
			rbean = custPayCodeService.save(objBean);			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping(value = "/edit")
	public @ResponseBody CustPayCodeResultBean getEditList(@RequestBody String customercode) throws Exception {
		
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();		
		try {
			
			rbean.setCustPayBean(custPayCodeService.getEditList(customercode));
			rbean.setSuccess(true);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody CustPayCodeResultBean update(@RequestBody CustPayCodeBean objBean) throws Exception {
		
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();		
		try {
			
			rbean = custPayCodeService.update(objBean);			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody CustPayCodeResultBean delete(@RequestBody String customercode) throws Exception {
		
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();		
		try {
			
			rbean = custPayCodeService.delete(customercode);
			rbean.setSuccess(true);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping(value = "/sendMailLegal", method = RequestMethod.POST)
	public @ResponseBody boolean sendMailToLegal(@RequestBody CustPayCodeBean objBean) throws Exception {
		boolean issuccess = false;		
		try {
			
			issuccess = custPayCodeService.sendMailToLegal(objBean);			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return issuccess;
	}
	
	@RequestMapping(value = "/sendMailPricing", method = RequestMethod.POST)
	public @ResponseBody boolean sendMailToPricing(@RequestBody CustPayCodeBean objBean) throws Exception {
		boolean issuccess = false;		
		try {
			
			issuccess = custPayCodeService.sendMailToPricing(objBean);			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return issuccess;
	}
	
	@RequestMapping(value = "/reqMoreInformation", method = RequestMethod.POST)
	public @ResponseBody boolean reqMoreInformation(@RequestBody CustPayCodeBean objBean) throws Exception {
		boolean issuccess = false;		
		try {
			
			issuccess = custPayCodeService.reqMoreInformation(objBean);			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return issuccess;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody CustPayCodeResultBean saveuploadfile(@RequestParam("files") MultipartFile file,@RequestParam("refcode") Integer refCode ,@RequestParam("code") String customercode,@RequestParam("refid") String refId, HttpServletRequest request) throws CustomException {
		CustPayCodeResultBean rbean= new CustPayCodeResultBean();
		try {
			
			String filepath = ConfigurationProps.quotationFilesPath+"/"+customercode;
			
			 if(file != null && !file.isEmpty() && !FileNameUtil.sanitize(file.getOriginalFilename()).equalsIgnoreCase("filename.txt")) {				 
			
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			 }
			
			 rbean = custPayCodeService.insertFiles(customercode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath,refCode,refId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
	
	@RequestMapping(value = "/deleteFiles")
	public @ResponseBody CustPayCodeResultBean delete(@RequestParam("fileName") String file,@RequestParam("refId") String refCode ,@RequestParam("custpay") String customercode) throws Exception {
		
		CustPayCodeResultBean rbean = new CustPayCodeResultBean();		
		try {
			
			rbean = custPayCodeService.deleteFiles(file,refCode,customercode);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rbean;
	}
		
}
