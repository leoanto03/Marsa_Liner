package com.feedertech.operations.opsreports.offhire;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping("app/offHire")
public class OffHireController {

	@Autowired
	OffHireService offHireService;

	@RequestMapping("/offList")
	public OffHireResultBean getOffHireList() throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();
		offHireResultBean.setSuccess(true);
		offHireResultBean.setOffHireList(offHireService.offHireList());
		return offHireResultBean;
	}

	@RequestMapping("/getVesselList")
	public OffHireResultBean getVesselList() throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();
		offHireResultBean.setSuccess(true);
		offHireResultBean.setVesselList(offHireService.getVesselList());
		return offHireResultBean;
	}

	@RequestMapping("/getVoyageList")
	public OffHireResultBean getVoyageList(@RequestParam String vesselCode) throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();
		offHireResultBean.setSuccess(true);
		offHireResultBean.setVoyageList(offHireService.getVoyageList(vesselCode));
		return offHireResultBean;
	}

	@RequestMapping("/getDropDownList")
	public OffHireResultBean getDropDownList(@RequestParam String voyageCode) throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();
		offHireResultBean.setSuccess(true);
		offHireResultBean.setStreamFromSourcePort(offHireService.getStreamFromPort(voyageCode));
		offHireResultBean.setStreamToSourcePort(offHireService.getStreamToPort(voyageCode));
		return offHireResultBean;
	}

	@RequestMapping("/editOffHireList")
	public OffHireBean editOffHireLis1t(@RequestParam String offHireId) throws Exception {
		OffHireBean offHireResultBean = new OffHireBean();
		offHireResultBean = offHireService.editOffHire(offHireId);
		return offHireResultBean;
	}

	@RequestMapping("/viewOffHire")
	public OffHireBean viewOffHireLis1t(@RequestParam String offHireId) throws Exception {
		OffHireBean offHireResultBean = new OffHireBean();
		offHireResultBean = offHireService.editOffHire(offHireId);
		return offHireResultBean;
	}

	@RequestMapping("/saveOffHire")
	public OffHireResultBean saveOffHire(@RequestBody OffHireBean offHireBean) throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();
		offHireResultBean = offHireService.saveOffHire(offHireBean);
		if (offHireResultBean.isSuccess()) {
			offHireResultBean.setOffHireList(offHireService.offHireList());
			offHireResultBean.setSuccess(true);
			offHireResultBean.setMessage("Inserted Successfully");
			offHireResultBean.setType("sucess");
		}
		return offHireResultBean;
	}

	@RequestMapping("/updateOffHire")
	public OffHireResultBean updateOffHire(@RequestBody OffHireBean offHireBean) throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();
		boolean isUpdated = offHireService.updateOffHire(offHireBean);
		if (isUpdated) {
			offHireResultBean.setOffHireList(offHireService.offHireList());
			offHireResultBean.setSuccess(true);
			offHireResultBean.setMessage("Updated SuccessFully");
			offHireResultBean.setType("success");
			offHireResultBean.setOffHireId(offHireBean.getOffHireId());
		}
		return offHireResultBean;
	}

	@RequestMapping("/deleteOffHire")
	public OffHireResultBean deleteOffHire(@RequestParam String offHireId) throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();
		boolean isDeleted = offHireService.deleteOffHire(offHireId);
		if (isDeleted) {
			offHireResultBean.setOffHireList(offHireService.offHireList());
			offHireResultBean.setSuccess(true);
			offHireResultBean.setMessage("Updated SuccessFully");
			offHireResultBean.setType("success");
		}
		return offHireResultBean;
	}

	@RequestMapping("/viewDetailOffHire")
	public OffHireResultBean viewDetailOffHire(@RequestParam String offHireId) throws Exception {
		OffHireResultBean offHireResultBean = new OffHireResultBean();

		offHireResultBean.setOffHireBean(offHireService.viewDetailOffHireBean(offHireId));
		offHireResultBean.setSuccess(true);

		return offHireResultBean;
	}
	

	@RequestMapping(value = "/uploadfile")
	public OffHireResultBean uploadFile(MultipartFile file, @RequestParam("fileName") String fileName) throws IOException {
		OffHireResultBean resumeResultBean = new OffHireResultBean();
		
		System.out.println("filename++++++++++++++++++" +fileName);
		try {
			resumeResultBean = offHireService.uploadFile(file, fileName);
			resumeResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resumeResultBean;
	}
	

	@RequestMapping(value = "/uploadOffhirefile")
	public OffHireResultBean uploadOffhireFile(MultipartFile file, @RequestParam("fileName") String fileName, @RequestParam("offHireId") String offHireID) throws IOException {
		OffHireResultBean resumeResultBean = new OffHireResultBean();
		
		System.out.println("filename++++++++++++++++++" +fileName);
		try {
			resumeResultBean = offHireService.uploadOffhireFile(file, fileName, offHireID);
			resumeResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resumeResultBean;
	}

	@RequestMapping("/saveuploadfile")
	public @ResponseBody OffHireResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("offHireId") String offHireID, HttpServletRequest request) throws CustomException {
		OffHireResultBean objQuotationResultBean= new OffHireResultBean();
		try {
			 
			String filepath = ConfigurationProps.quotationFilesPath+"/OffHire/"+offHireID;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			offHireService.insertFiles(offHireID, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
			objQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objQuotationResultBean.setSuccess(false);
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/exportOffhireValues")
	public @ResponseBody OffHireResultBean exportValues() throws CustomException {
		OffHireResultBean bean = new OffHireResultBean();
		try {
			
			
			bean = offHireService.getOffhireList();
		
			offHireService.exportOffhireExcel(bean.getDataList(), ConfigurationProps.exportFilesPath);
			bean.setFileName("/OffhireExportedList.xls");
			bean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping("/getOffHireExcelReport")
	public @ResponseBody OffHireResultBean getOffHireExcelReport(@RequestBody OffHireBean offHireBean) {
		OffHireResultBean objOffHireResultBean = new OffHireResultBean();
		List<OffHireBean> objOffHireBeanList = new ArrayList<>();
		try {
			objOffHireBeanList = offHireService.getOffHireExcelReportList(offHireBean);
			if (objOffHireBeanList.size() > 0) {
				offHireService.exportOffhireExcel(objOffHireBeanList, ConfigurationProps.exportFilesPath);
				objOffHireResultBean.setFileName("/OffhireExportedList.xls");
				objOffHireResultBean.setSuccess(true);
				objOffHireResultBean.setMessage("");
			} else {
				objOffHireResultBean.setSuccess(false);
				objOffHireResultBean.setMessage("No Records Found!!!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objOffHireResultBean;
	}

}
