package com.feedertech.commercial.insurance.clapproval;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Controller
@RequestMapping(value = "app/clapproval")
public class ClApprovalController {

	@Autowired
	ClApprovalService lohApprovalService;

	@Autowired
	ServletContext context;
	
	@RequestMapping("/clList")
	public @ResponseBody ClApprovalResultBean getInsClList(@RequestParam String year, @RequestParam Integer period,String vessel) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.getClList(year, "",vessel);
		System.out.println("clapproval called");
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/clFullList")
	public @ResponseBody ClApprovalResultBean getInsClFullList(@RequestParam String year, @RequestParam String vessel) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.getClFullList(year, vessel);
		System.out.println("cl full list called");
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/approvedList")
	public @ResponseBody ClApprovalResultBean ApprovedList(@RequestParam String year,@RequestParam String vessel) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.ApprovedList(year,vessel);
	
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/ApprovedListWithFilter")
	public @ResponseBody ClApprovalResultBean ApprovedListWithFilter(@RequestParam String year,@RequestParam String vessel,@RequestParam String fromDate,@RequestParam String toDate) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.ApprovedListWithFilter(year,vessel,fromDate,toDate);
	
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/getclBasedOnPeriod")
	public @ResponseBody ClApprovalResultBean getclBasedOnQuarter(@RequestParam String year, @RequestParam Integer period) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.getClPeriodList(year, period);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/getClBasedOnVslPeriod")
	public @ResponseBody ClApprovalResultBean getClBasedOnVslPeriod(@RequestParam String year, @RequestParam Integer period,@RequestParam String vessel) throws CustomException {
		System.out.println("CL DTL VSL");
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.getClVslPeriodList(year, period,vessel);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/saveCl")
	public @ResponseBody ClApprovalResultBean saveClDetailList(@RequestBody ClApproval lohApproval) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.saveClDetailList(lohApproval);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/saveClNewScreen")
	public @ResponseBody ClApprovalResultBean saveClDetailNewScreen(@RequestBody ClApproval lohApproval) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.saveClDetailNewScreen(lohApproval);
		return lohApprovalResultBean;
	}

	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("insuranceID") String surveyorNo, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		try {
			 
			String filepath = ConfigurationProps.quotationFilesPath+"/CLINSURANCE/"+surveyorNo;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			lohApprovalService.insertFiles(surveyorNo, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
			objQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objQuotationResultBean.setSuccess(false);
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/editCl")
	public @ResponseBody ClApprovalResultBean editClDetailList(@RequestBody ClApproval lohApproval) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.editClDetailList(lohApproval);
		lohApprovalResultBean.setSuccess(true);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/approveCl")
	public @ResponseBody ClApprovalResultBean approveClApproval(@RequestBody ClApprovalResultBean resultBean) throws CustomException {
		ClApprovalResultBean lohApprovalResultBean = new ClApprovalResultBean();
		lohApprovalResultBean = lohApprovalService.approveClDetailList(resultBean);
		return lohApprovalResultBean;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody ClApprovalDtl sendMail(@RequestBody ClApprovalDtl lohApprovalDtl){
		ClApprovalDtl hmApprovalResultBean =new ClApprovalDtl();
		try{
			hmApprovalResultBean = lohApprovalService.sendMail(lohApprovalDtl);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
		
	}
	
	@RequestMapping("/uploadfile")
	public @ResponseBody ClApprovalResultBean uploadFile(@RequestParam MultipartFile file)
			throws CustomException {
		ClApprovalResultBean clApprovalResultBean =new ClApprovalResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = lohApprovalService.uploadFile(file);
					if (message.contains("uploaded successfully!")) {
						clApprovalResultBean.setSuccess(true);
					} else {
						clApprovalResultBean.setSuccess(false);
					}

					clApprovalResultBean.setMessage(message);
				} else {
					clApprovalResultBean.setSuccess(false);
					message = "Not a valid file format";
					clApprovalResultBean.setMessage(message);
				}
				}else {
					clApprovalResultBean.setMessage("Not a valid file Content");
					clApprovalResultBean.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
				clApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
		return clApprovalResultBean;
	}

	@RequestMapping("/getCLVessel")
	public @ResponseBody CommonUtilityResultBean getCLVessel()  {
		// System.out.println(new Date());
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
//		String value = "getMlo";
		try {
			commonUtilityResultBean=(lohApprovalService.getCLVessel());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// System.out.println(new Date());
		return commonUtilityResultBean;
	}
	
	@RequestMapping("/deleteCl")
	public @ResponseBody CommonUtilityResultBean deleteCL(@RequestParam String clApprovalDtlId)
			throws Exception {
		CommonUtilityResultBean objVesselApprovalResultBean = new CommonUtilityResultBean();
		try {
			boolean isSuccess = lohApprovalService.deleteStmt(clApprovalDtlId);
			objVesselApprovalResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVesselApprovalResultBean;
	}
}
