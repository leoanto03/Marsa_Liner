package com.feedertech.operations.StackcaReport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;


	

	@Controller

	@RequestMapping(value = "app/stackusageca")
	public class StackcaReportController {
		
		@Autowired
		private StackcaReportService ObjStackcaReportService;

		@Autowired
		AuditLogDAO auditLogDao;

		@RequestMapping("/list")
		public @ResponseBody List<StackcaReportBean> List() {
			
			System.out.println("Get all list...");
			List<StackcaReportBean> list = new ArrayList<>();
			try {
				list = ObjStackcaReportService.List();
			} catch (Exception e) {
				e.printStackTrace();
			}

			return list;
		}
		
		
		
		

		@RequestMapping("/sublist")
		public @ResponseBody List<StackcaReportBean> SubList() {
			
			System.out.println("Get all list...");
			List<StackcaReportBean> list = new ArrayList<>();
			try {
				list = ObjStackcaReportService.SubList();
			} catch (Exception e) {
				e.printStackTrace();
			}

			return list;
		}


@RequestMapping(value = "/searchlist", method = RequestMethod.POST)
public @ResponseBody StackcaReportResultBean searchportDtl(@RequestBody StackcaReportBean objStackcaReportBean) throws Exception {
	StackcaReportResultBean objStackcaReportResultBean = new StackcaReportResultBean();
	objStackcaReportResultBean.setSearchList(ObjStackcaReportService.searchportDtl(objStackcaReportBean));
	objStackcaReportResultBean.setSuccess(true);
	return objStackcaReportResultBean;
}



@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
public @ResponseBody StackcaReportResultBean getExcelReportExportList(
		@RequestBody StackcaReportBean objStackcaReportBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	StackcaReportResultBean objStackcaReportResultBean = new StackcaReportResultBean();
	List<StackcaReportBean> lQuotationBean = new ArrayList<>();

	try {
	
		System.out.println("List Of  fee excel");
		//quotationResultBean.setlQuotationBean(ObjPendingapprovalService.getList(objPendingapprovalBean));
		objStackcaReportResultBean.setSearchList(ObjStackcaReportService.searchportDtl(objStackcaReportBean));

		ObjStackcaReportService.excellExport(objStackcaReportResultBean, objStackcaReportBean,
				ConfigurationProps.exportFilesPath);

		objStackcaReportResultBean.setSuccess(true);
	} catch (Exception e) {
		System.out.println(e);

	}
	return objStackcaReportResultBean;
}


@RequestMapping("/InvoiceAuditExportExcel")
public @ResponseBody StackcaReportResultBean exportAsExcel(@RequestBody StackcaReportBean objWholeData, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	StackcaReportResultBean ResultBean = new StackcaReportResultBean();
	try {
		ResultBean= ObjStackcaReportService.exportAsExcel(ConfigurationProps.exportFilesPath, objWholeData);
		
		
	} catch (Exception e) {
		////LOGGER.error("Error", e);
	} finally {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3613", "", "Export");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	return ResultBean;
}


@RequestMapping("/getVoyage")
public @ResponseBody StackcaReportResultBean getVoyage() throws CustomException {
	StackcaReportResultBean objBean = null;
	try {
		objBean = ObjStackcaReportService.getVoyage();
	} catch (Exception e) {
		throw new CustomException();
	}
	return objBean;
}




}
	
