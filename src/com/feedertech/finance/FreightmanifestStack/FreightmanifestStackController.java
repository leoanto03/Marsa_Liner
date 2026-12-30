package com.feedertech.finance.FreightmanifestStack;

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

	@RequestMapping(value = "app/freightmanifeststack")
	public class FreightmanifestStackController {
		
		@Autowired
		private FreightmanifestStackService ObjFreightmanifestStackService;

		@Autowired
		AuditLogDAO auditLogDao;

		@RequestMapping("/list")
		public @ResponseBody List<FreightmanifestStackBean> List() {
			
			System.out.println("Get all list...");
			List<FreightmanifestStackBean> list = new ArrayList<>();
			try {
				list = ObjFreightmanifestStackService.List();
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3596", "", "LIST");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}

			return list;
		}
		
		@RequestMapping(value = "/searchlist", method = RequestMethod.POST)
		public @ResponseBody FreightmanifestStackResultBean searchportDtl(@RequestBody FreightmanifestStackBean objFreightmanifestStackBean) throws Exception {
			FreightmanifestStackResultBean objFreightmanifestStackResultBean = new FreightmanifestStackResultBean();
			objFreightmanifestStackResultBean.setSearchList(ObjFreightmanifestStackService.searchportDtl(objFreightmanifestStackBean));
			objFreightmanifestStackResultBean.setSuccess(true);
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3596", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return objFreightmanifestStackResultBean;
		}
		
		


		@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
		public @ResponseBody FreightmanifestStackResultBean getExcelReportExportList(
				@RequestBody FreightmanifestStackBean objFreightmanifestStackBean, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			FreightmanifestStackResultBean objCostReportResultBean = new FreightmanifestStackResultBean();

			try {
			
				System.out.println("List Of  fee excel");

				objCostReportResultBean.setSearchList(ObjFreightmanifestStackService.searchportDtl(objFreightmanifestStackBean));
				ObjFreightmanifestStackService.excellExport(objCostReportResultBean, objFreightmanifestStackBean,
						ConfigurationProps.exportFilesPath);

				objCostReportResultBean.setSuccess(true);
			} catch (Exception e) {
				System.out.println(e);

			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3596", "", "EXPORT");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objCostReportResultBean;
		}
		
	


}
