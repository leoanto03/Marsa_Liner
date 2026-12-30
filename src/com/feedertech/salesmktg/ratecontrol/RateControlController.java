package com.feedertech.salesmktg.ratecontrol;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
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
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceController;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/ratecontrol")
public class RateControlController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceController.class);

	@Autowired
	private RateControlService rateControlService;

	// Getting List
	@RequestMapping("/list")
	public @ResponseBody RateControlResultBean getRateControlList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		RateControlResultBean objRateControlResultBean = new RateControlResultBean();

		if (offset < 5000) {
			try {
				objRateControlResultBean.setlRateControlBean(rateControlService.getRateControlList(limit, offset));
				objRateControlResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objRateControlResultBean;
	}

	@RequestMapping("/validlist")
	public @ResponseBody RateControlResultBean getRateControlValidList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		RateControlResultBean objRateControlResultBean = new RateControlResultBean();

	 
			try {
				objRateControlResultBean.setlRateControlBean(rateControlService.getRateControlValidList(limit, offset));
				objRateControlResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
	 

		return objRateControlResultBean;
	}
	@RequestMapping("/getContainerTypeList")
	public @ResponseBody RateControlResultBean getContainerTypeList() throws CustomException {
		List lgetContainerTypeList = new ArrayList();
		RateControlResultBean obj = new RateControlResultBean();
		try {

			lgetContainerTypeList = rateControlService.getContainerTypeList();
			System.out.println("Controller List Size:" + lgetContainerTypeList.size());
			obj.setListRateControlBean(lgetContainerTypeList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return obj;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody RateControlResultBean addRateControl(@RequestBody RateControlBean objRateControlBean) throws CustomException {
		boolean isSuccess = false;
		RateControlResultBean objRateControlResultBean = new RateControlResultBean();
		try {
			int count=rateControlService.checkRateControl(objRateControlBean);
			if(count==0){
				isSuccess = rateControlService.addRateControl(objRateControlBean);
				System.out.println("Result" + isSuccess);
				objRateControlResultBean.setSuccess(isSuccess);
				objRateControlResultBean.setMessage("Rate Control Saved Successfully");
			}else{
				objRateControlResultBean.setSuccess(false);
				objRateControlResultBean.setMessage("Data already exists for port pair.");
			}
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			objRateControlResultBean.setSuccess(false);
			objRateControlResultBean.setMessage("Unable to save "+e.getMessage());
		
			throw new CustomException();
		}

		return objRateControlResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateRateControl(@RequestBody RateControlBean objRateControlBean) throws CustomException {
		boolean isSuccess = false;
		RateControlResultBean objRateControlResultBean = new RateControlResultBean();
		try {

			isSuccess = rateControlService.updateRateControl(objRateControlBean);
			objRateControlResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	
	@RequestMapping(value = "/savePayerDetail", method = RequestMethod.POST)
	public @ResponseBody boolean savePayerDetail(@RequestBody RateControlBean objRateControlBean,@RequestParam String mlocode) throws CustomException {
		boolean isSuccess = false;
		RateControlResultBean objRateControlResultBean = new RateControlResultBean();
		try {

			isSuccess = rateControlService.savePayerDetail(objRateControlBean,mlocode);
			objRateControlResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getRateControlEditList")
	public @ResponseBody RateControlBean getRateControlEditList(@RequestParam("rateControlCode") String rateControlCode) throws Exception {
		RateControlBean objControlBean = new RateControlBean();
		objControlBean = rateControlService.getRateControlEditList(rateControlCode);
		return objControlBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDistance(@RequestBody String rCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = rateControlService.deleteRateControl(rCode);
		return isDeleted;
	}

	@RequestMapping("/getPort")
	public @ResponseBody RateControlResultBean getSlot() throws CustomException {
		List lgetPortList = new ArrayList();
		RateControlResultBean obj = new RateControlResultBean();
		try {

			lgetPortList = rateControlService.getPort();
			System.out.println("Controller List Size:" + lgetPortList.size());
			obj.setListRateControlBean(lgetPortList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return obj;
	}
	
	@RequestMapping("/bulkdelete")
	public @ResponseBody boolean bulkdelete(@RequestBody RateControlResultBean  obj) throws Exception {
		boolean isDeleted = false;
		List<RateControlBean> list =obj.getlRateControlBean();
		if(list.size()>0){
			for(int i=0;i<list.size();i++){			
				System.out.println(list.get(i).getRateControlCode());
			isDeleted = rateControlService.deleteRateControl(list.get(i).getRateControlCode());
			}
		}
		
		return isDeleted;
	}
	@RequestMapping("/bulkuploadfile")
	public @ResponseBody QuotationResultBean bulkuploadfile(MultipartFile file, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean = new QuotationResultBean();
		try {
			String msg = "Not a valid file format";
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toUpperCase().endsWith("XLS") || fileName.toUpperCase().endsWith("XLSX")) {

					msg = rateControlService.bulkUploadFile(file,request);
					System.out.println(msg +""+msg.trim().equals("Excel file uploaded successfully"));
					if (msg.trim().equalsIgnoreCase("Excel file uploaded successfully")) {
						objQuotationResultBean.setSuccess(true);
						objQuotationResultBean.setMessage(msg);
					} else {
						objQuotationResultBean.setSuccess(false);
						objQuotationResultBean.setMessage(msg);
					}

				} else {
					objQuotationResultBean.setSuccess(false);
					objQuotationResultBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				objQuotationResultBean.setSuccess(false);
			}
			writeExcel(msg, ConfigurationProps.exportFilesPath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	private void writeExcel(String alert, String path) {
		String l_str_file_out = path + "/bulkuploadresult.txt";
		FileOutputStream fileOut = null;
		
		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	
	@RequestMapping("/excelexport")
	public @ResponseBody void excelExport(@RequestBody String filename, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			rateControlService.exportExcel( filename,ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/selectExtend")
	public @ResponseBody RateControlResultBean selectExtend(@RequestBody RateControlBean  bean) throws Exception {
 	 
		RateControlResultBean rbean=new RateControlResultBean();
		 try{
			 rbean= rateControlService.selectExtend(bean);
		 }catch(Exception e){
			 e.printStackTrace();
		 }	 
		
		return rbean;
	}
	@RequestMapping("/extendRate")
	public @ResponseBody RateControlResultBean extendRate(@RequestBody RateControlResultBean  bean) throws Exception {
 	 
		RateControlResultBean rbean=new RateControlResultBean();
		 try{
			 rbean= rateControlService.extendRate(bean);
		 }catch(Exception e){
			 e.printStackTrace();
		 }	 
		
		return rbean;
	}
	
	
}
