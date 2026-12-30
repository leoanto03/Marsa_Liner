package com.feedertech.salesmktg.dfDocumentReport;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping("dfdoc/dfDocumentLib")
public class DFDocumentReportController {

	@Autowired
	DFDocumentReportService dfdocumentReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${report.export.files.absolutePath}")
	private String dfdocpath;
	
	
	@RequestMapping(value = "/docList", method = RequestMethod.GET)
    public DFDocumentReportResultBean getAgentList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException{
		DFDocumentReportResultBean resultBean = new DFDocumentReportResultBean();
        try {
            resultBean.setDfdocList(dfdocumentReportService.getDfdocList(limit, offset));
            resultBean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setMessage("Error retrieving agent list.");
        } finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3836", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
        return resultBean;
    }

	@RequestMapping("/uploadfile")
	public @ResponseBody DFDocumentReportResultBean uploadFile(@RequestParam("file") MultipartFile file)
			throws CustomException {
		DFDocumentReportResultBean dfdocumentReportBean = new DFDocumentReportResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {

					String msg = dfdocumentReportService.uploadFile(file);

					String filepath = dfdocpath + "DF_Summary/";

					String path = filepath + "/" + file.getOriginalFilename();

					File directory = new File(filepath);
					if (!directory.exists()) {
						directory.mkdirs();

					}
					File checkfile = new File(filepath);
					if (!checkfile.exists())
						checkfile.mkdir();

					File convFile = new File(path);

					FileOutputStream fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
					if (msg.equalsIgnoreCase("Excel file uploaded successfully")) {
						dfdocumentReportBean.setSuccess(true);
						dfdocumentReportBean.setMessage(msg);
					} else {
						dfdocumentReportBean.setSuccess(false);
						dfdocumentReportBean.setMessage(msg);
					}

				} else {
					dfdocumentReportBean.setSuccess(false);
					dfdocumentReportBean.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				dfdocumentReportBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dfdocumentReportBean;
	}
	
	
	@RequestMapping(value = "/competitionExcelExport")
	public @ResponseBody DFDocumentReportResultBean DOCExcelExport(@RequestBody DFDocumentReportBean documentReportBean,HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		DFDocumentReportResultBean competitionResultBean = new DFDocumentReportResultBean();

		try {
			dfdocumentReportService.DOCExcelExport(ConfigurationProps.exportFilesPath,documentReportBean);
			competitionResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return competitionResultBean;
	}
	
	
	@RequestMapping("/save")
	public @ResponseBody DFDocumentReportResultBean saveCustomer(@RequestBody DFDocumentReportBean dfdocumentReportBean){
		DFDocumentReportResultBean result = new DFDocumentReportResultBean();
		try {
			result = dfdocumentReportService.saveDF(dfdocumentReportBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	@RequestMapping("/editAgent")
	public DFDocumentReportBean editCustomer(@RequestParam("dfCode") String dfCode) {
		DFDocumentReportBean dfdocumentReportBean = new DFDocumentReportBean();
		try {
			dfdocumentReportBean = dfdocumentReportService.editDF(dfCode);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dfdocumentReportBean;
	}
    
    @RequestMapping("/updateAgent")
	public DFDocumentReportResultBean updateCustomer(@RequestBody DFDocumentReportBean dfdocumentReportBean) {
    	DFDocumentReportResultBean result = new DFDocumentReportResultBean();
		try {
			result = dfdocumentReportService.updateDF(dfdocumentReportBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
    
    @RequestMapping("/verifyflag")
	public @ResponseBody boolean verifyflag(@RequestParam String dfCode,@RequestParam String flag) throws CustomException {
		boolean delete = false;
		try {
			dfdocumentReportService.verifyFlag(dfCode, flag);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
    
    @RequestMapping(value = "/searchReport", method = RequestMethod.POST)
	public @ResponseBody DFDocumentReportResultBean searchReport(@RequestBody DFDocumentReportBean documentReportBean) throws CustomException {
    	DFDocumentReportResultBean dfReportResultBean = new DFDocumentReportResultBean();

		try {
			dfReportResultBean.setlDFDocumentReportBean(dfdocumentReportService.searchReport(documentReportBean));
			dfReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return dfReportResultBean;

	}
    
    @RequestMapping("/deletedoc")
	public @ResponseBody boolean deletedoc(@RequestParam String dfid) throws CustomException {
		boolean delete = false;
		try {
			delete =dfdocumentReportService.deletedoc(dfid);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
    
    
	@RequestMapping("/saveuploadfile")
	public @ResponseBody DFDocumentReportResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("dfid") String dfid, HttpServletRequest request) throws CustomException {
		DFDocumentReportResultBean resultBean = new DFDocumentReportResultBean();
		try {

			String filepath = dfdocpath + "DF_DOC/" + dfid;
			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename());

			File directory = new File(filepath);
			if (!directory.exists()) {
				directory.mkdirs();

			}

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			dfdocumentReportService.insertFiles(dfid, FileNameUtil.sanitize(file.getOriginalFilename()), filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

}
