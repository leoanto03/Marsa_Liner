package com.feedertech.mis.vesselFinDetail;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/vslFinDet")
public class VslFinController {
	
	@Autowired
	private VslFinService service;

	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody VslFinResultBean getList(@RequestBody VslFinBean list) throws CustomException {
	VslFinResultBean rsBean = new VslFinResultBean();
		try {
			rsBean.setHdrList(service.getList(list));
			rsBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3658","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rsBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody VslFinResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String actionFlag)
			throws CustomException {
		VslFinResultBean rsBean = new VslFinResultBean();
		System.out.println(actionFlag);
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")|| fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {
					rsBean=service.uploadFile(file);
				} else {
					rsBean.setSuccess(false);
					rsBean.setMessage("Not a valid file format");
				}

			} else {
				rsBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody VslFinResultBean edit(@RequestBody String uId) throws Exception {
		VslFinResultBean rsBean = new VslFinResultBean();
		try{
			rsBean = service.edit(uId);
			rsBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody VslFinResultBean delete(@RequestParam String uId) throws Exception {
		VslFinResultBean rsBean = new VslFinResultBean();
		try {
			rsBean = service.delete(uId);
			rsBean.setSuccess(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}
	
}
