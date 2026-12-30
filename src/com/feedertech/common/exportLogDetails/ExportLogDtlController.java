package com.feedertech.common.exportLogDetails;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Controller
@RequestMapping(value = "app/exportlogdtl")
public class ExportLogDtlController {

	@Autowired
	private ExportLogDtlService exportlogdtlservice;
	
	@Autowired
	ExportLogDAO exportdao;

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody ExportLogDtlBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		ExportLogDtlBean objBean = new ExportLogDtlBean();
		try {
			objBean.setlExportLogListBean(exportlogdtlservice.getList(limit, offset));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
		}

		return objBean;
	}
	
	@RequestMapping(value = "/searchQuoation", method = RequestMethod.POST)
	public @ResponseBody ExportLogDtlBean searchQuoation(@RequestBody ExportLogDtlBean exportlogbean) throws Exception {
		ExportLogDtlBean objBean  = new ExportLogDtlBean();

		try {
			objBean.setlExportLogListBean(exportlogdtlservice.searchQuoation(exportlogbean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objBean;

	}
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody ExportLogDtlBean ExportExcel(@RequestBody ExportLogDtlBean reffbean) throws Exception {
		// TODO Auto-generated method stub
		try {
			
			String Formcode = "F3714";
			String Exporttype=".xls";
			String ExportName="ExportLogDetails";
			List<ExportLogDtlBean> list = exportlogdtlservice.gllist(reffbean);
			if (list.size() == 0) {
				ExportLogDtlBean bean = new ExportLogDtlBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/ExportLogDetails.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Form Name","User Name","Export Name", "Export Type","Export Date");
					Context context = new Context();
					context.putVar("ExportLog", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "formname,empname,exportname,exporttype,exportdate", os);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}

}
