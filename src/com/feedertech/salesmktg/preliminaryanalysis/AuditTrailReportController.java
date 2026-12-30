package com.feedertech.salesmktg.preliminaryanalysis;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Controller
@RequestMapping(value = "app/auditreportquote")
public class AuditTrailReportController {

	@Autowired
	AuditTrailReportService auditreportservice;
	
	
	@Autowired
	ExportLogDAO exportdao;
	
	
	
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody AuditTrailReportBean ExportExcel(@RequestBody AuditTrailReportBean bean) throws Exception {
		
		
		String Formcode = "F3747";
		String Exporttype=".xls";
		String ExportName="AuditTrailReport";

		try {

			List<AuditTrailReportBean> list = auditreportservice.getExceldetail(bean);
			if (list.size() == 0) {
				AuditTrailReportBean prelbean = new AuditTrailReportBean();
				list.add(prelbean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/AuditTrailReport.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("CRR Quotation", "CRR Created Date", "Quotation", "Quotation Created Date","Approved Date","Total Days","CRR Created BY","Quotation Created BY","Service");
					Context context = new Context();
					context.putVar("VesselCharter", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "crrquotation,crrcreatedDt,quotation,quotcreateddt,approvedDate,totaldays,crrcreatedByname,quotecreatedByname,sector", os);

				} catch (Exception e) {
				}
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return bean;

	}
	
	@RequestMapping("/viewReport")
	public @ResponseBody AuditTrailReportBean viewReport(@RequestBody AuditTrailReportBean bean) throws CustomException {
		AuditTrailReportBean objBean = new AuditTrailReportBean();
		try {
			objBean.setViewauditreportbean(auditreportservice.getExceldetail(bean));
			
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
}
