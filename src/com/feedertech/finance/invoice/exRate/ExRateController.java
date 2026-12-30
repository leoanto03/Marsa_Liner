package com.feedertech.finance.invoice.exRate;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/invoice/exrate")
public class ExRateController {

	@Autowired
	private ExRateService exrateservice;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${report.export.files.absolutePath}")
	private String exratePath;

	@RequestMapping("/getVoyageList")
	public @ResponseBody List<SelectivityBean> getVoyageList() throws CustomException {
		List<SelectivityBean> ActualVoyageResultBean = new ArrayList<>();
		try {
			ActualVoyageResultBean = exrateservice.getVoyageListNew();
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return ActualVoyageResultBean;
	}
	
	
	
	@RequestMapping("/getPayerList")
	public @ResponseBody List<SelectivityBean> getPayerList() throws CustomException {
		List<SelectivityBean> ActualVoyageResultBean = new ArrayList<>();
		try {
			ActualVoyageResultBean = exrateservice.getPayerList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return ActualVoyageResultBean;
	}

	@RequestMapping(value = "/getQuotation", method = RequestMethod.GET)
	public @ResponseBody ExRateResultBean getQuotation() throws CustomException {
		ExRateResultBean quotationResultBean = new ExRateResultBean();
		try {
			quotationResultBean.setlQuotationBean(exrateservice.getQuotation());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}

	@RequestMapping("/save")
	public @ResponseBody ExRateResultBean create(@RequestBody ExRateListBean excbean) {
		ExRateResultBean Bean = new ExRateResultBean();
		try {
			Bean = exrateservice.add(excbean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Bean;
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody ExRateListBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		ExRateListBean objBean = new ExRateListBean();
		try {
			objBean.setlExRateListBean(exrateservice.getList(limit, offset));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3711", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody ExRateListBean getEdit(@RequestBody String dfID) throws Exception {
		try {
			return exrateservice.edit(dfID);
		} catch (Exception e) {
			throw new CustomException();
		}
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody ExRateResultBean Update(@RequestBody ExRateListBean excbean) {

		ExRateResultBean bean = new ExRateResultBean();
		try {
			bean = exrateservice.update(excbean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String dfID) {

		boolean isdeleted = false;
		try {
			isdeleted = exrateservice.delete(dfID);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;
	}

	@RequestMapping("/getHeadcode")
	public @ResponseBody List<ExRateListBean> getDeadCode(@RequestBody String quotation) throws CustomException {
		List<ExRateListBean> supplierCur = new ArrayList<>();
		try {
			supplierCur = exrateservice.getDeadCode(quotation);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			e.printStackTrace();
		}

		return supplierCur;
	}

	@RequestMapping(value = "/approveupdate", method = RequestMethod.POST)
	public @ResponseBody ExRateResultBean approveupdate(@RequestBody ExRateListBean excbean) {
		ExRateResultBean bean = new ExRateResultBean();
		try {
			bean = exrateservice.approve(excbean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	@RequestMapping(value = "/rejectupdate", method = RequestMethod.POST)
	public @ResponseBody ExRateResultBean RejectListBean(@RequestBody ExRateListBean excbean) {

		ExRateResultBean bean = new ExRateResultBean();
		try {
			bean = exrateservice.reject(excbean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody ExRateResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("dfID") String code, HttpServletRequest request) throws CustomException {
		ExRateResultBean resultBean= new ExRateResultBean();
		try {
			 
			String filepath = exratePath+"Exrate/" +code;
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
			
			exrateservice.insertFiles(code, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean; 
	}
	
	@RequestMapping(value = "/deletefile")
	public @ResponseBody boolean deleteline(@RequestBody ExRateListBean objcustomer) {
		boolean isdeleted = false;
		try {
			isdeleted = exrateservice.deletefile(objcustomer);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	@RequestMapping(value = "/getViewDetails")
	public @ResponseBody ExRateListBean getViewDetails(@RequestBody String dfID) throws Exception {

		try {
			return exrateservice.getViewDetails(dfID);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

}
