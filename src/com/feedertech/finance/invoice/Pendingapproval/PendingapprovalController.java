package com.feedertech.finance.invoice.Pendingapproval;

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

	@RequestMapping(value = "app/pendingapproval")
	public class PendingapprovalController {
		
		@Autowired
		private PendingapprovalService ObjPendingapprovalService;

		@Autowired
		AuditLogDAO auditLogDao;
	 

		@RequestMapping("/list")
		public @ResponseBody List<PendingapprovalBean> List() {
			
			System.out.println("Get all list...");
			List<PendingapprovalBean> list = new ArrayList<>();
			try {
				list = ObjPendingapprovalService.List();
			} catch (Exception e) {
				e.printStackTrace();
			}

			return list;
		}
		
		

@RequestMapping(value = "/list", method = RequestMethod.POST)
	
	public @ResponseBody List<PendingapprovalBean> getList(@RequestBody PendingapprovalBean list) throws CustomException {
		List<PendingapprovalBean> bean = new ArrayList<>();

		try {
			System.out.println("List showing");
			bean = ObjPendingapprovalService.getList(list);

		} catch (Exception e) {
			
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3600", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return bean;
	}
		




@RequestMapping(value = "/searchlist", method = RequestMethod.POST)
public @ResponseBody PendingapprovalResultBean searchportDtl(@RequestBody PendingapprovalBean objPendingapprovalBean) throws Exception {
	PendingapprovalResultBean objPendingapprovalResultBean = new PendingapprovalResultBean();
	objPendingapprovalResultBean.setSearchList(ObjPendingapprovalService.searchportDtl(objPendingapprovalBean));
	objPendingapprovalResultBean.setSuccess(true);
	try {
		Object beanLog = new Object();
		auditLogDao.auditLogForInsertList(new Object(), "F3600", "", "SEARCH");
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
	return objPendingapprovalResultBean;
}


@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
public @ResponseBody PendingapprovalResultBean getExcelReportExportList(
		@RequestBody PendingapprovalBean objPendingapprovalBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	PendingapprovalResultBean objPendingapprovalResultBean = new PendingapprovalResultBean();
	List<PendingapprovalBean> lQuotationBean = new ArrayList<>();

	try {
	
		System.out.println("List Of  fee excel");
		//quotationResultBean.setlQuotationBean(ObjPendingapprovalService.getList(objPendingapprovalBean));
		objPendingapprovalResultBean.setSearchList(ObjPendingapprovalService.searchportDtl(objPendingapprovalBean));

		ObjPendingapprovalService.excellExport(objPendingapprovalResultBean, objPendingapprovalBean,
				ConfigurationProps.exportFilesPath);

		objPendingapprovalResultBean.setSuccess(true);
	} catch (Exception e) {
		System.out.println(e);

	} finally {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3600", "", "EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	return objPendingapprovalResultBean;
}
}
