package com.feedertech.mis.uploadreport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
@Service
public class UploadReportServiceImpl implements UploadReportService {
	

	@Autowired
	UploadReportDAO UploadReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<SelectivityBean> getDropDown() {
		// TODO Auto-generated method stub
		return UploadReportDAO.getDropDown();
	}
	@Override
	public List<UploadReportBean> getList(UploadReportBean list) throws CustomException {
		// TODO Auto-generated method stub
		return UploadReportDAO.getList(list);
	}
	
	@Override
	public 	List<Map<String, Object>>  list(UploadReportBean bean)  {
		// TODO Auto-generated method stub
		return UploadReportDAO.list(bean);
	}
	@Override
	public void pendingAssignCOntainer(UploadReportBean bean,String fileNme,String filepath) {
		
		String Formcode = "F3601";
		String Exporttype = ".XLS";
		String ExportName = "TSUploadPending";
	
		try {
			List<Map<String, Object>> list=UploadReportDAO.list(bean);
			if (list.size() == 0) {
				list =new ArrayList<>();
			}
			
		 
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("VOYAGE","LOADING ID","MLO","CONTAINERNO","POL","POD","ETA","FPOD");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage_id,loading_id,mlo_name,scontainerno,pol,pod,eta,fpod", os);
				} catch (Exception e) {
				}
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	@Override
	public UploadReportBean getStatus(String containerId) throws Exception {
		// TODO Auto-generated method stub
		return UploadReportDAO.getStatus(containerId);
	}

}
