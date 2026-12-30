package com.feedertech.mis.uploadreport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/uploadreport")
public class UploadReportController {
	
	@Autowired
	private UploadReportService UploadReportService;

	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;

@RequestMapping(value = "/list", method = RequestMethod.POST)
	
	public @ResponseBody List<UploadReportBean> getList(@RequestBody UploadReportBean list) throws CustomException {
		List<UploadReportBean> bean = new ArrayList<>();

		try {
			bean = UploadReportService.getList(list);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return bean;
	}

	@RequestMapping(value = "/ExcelExport", method = RequestMethod.POST)
	public @ResponseBody UploadReportResultBean pendingAssignCOntainer(@RequestBody UploadReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		UploadReportResultBean transReportResultBean = new UploadReportResultBean();
		try {

			UploadReportService.pendingAssignCOntainer(bean,bean.getFilename(), ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			////LOGGER.error("Error", e);
			throw new CustomException();
		}
		return transReportResultBean;
	}
	@RequestMapping("/SearchList")
	public @ResponseBody List<Map<String, Object>>  SearchList(@RequestBody UploadReportBean bean) {
		
		System.out.println("Get all list...");
		List<Map<String, Object>>  list = new ArrayList<>();
		try {
			list = UploadReportService.list(bean);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3601", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return list;
	}
	@RequestMapping("/voyageNo")
	public  @ResponseBody List<SelectivityBean> getContainerNoDropDown() {
	
		List<SelectivityBean> List = new ArrayList<>();
		
		List=UploadReportService.getDropDown();

		return List;
	}
	
	@RequestMapping(value = "/popuplist")
	public @ResponseBody UploadReportBean getStatusList(@RequestParam("scontainerno") String containerId) {

		UploadReportBean bean = new UploadReportBean();
		try {
			bean = UploadReportService.getStatus(containerId);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
}
