package com.feedertech.operations.reports.productivityAnalysis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Service
public class ProductivityAnalysisServiceImpl implements ProductivityAnalysisService {

	@Autowired
	ProductivityAnalysisDAO reportdao;

	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public String generateExcelReport(ProductivityAnalysisBean bean, String exportFilesPath, String number) throws Exception {
		// TODO Auto-generated method stub
		String Formcode = "F0011";
		String Exporttype = ".xlsx";
		String ExportName = "Productivity_Analysis_Report";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			
			auditLogDao.auditLogForInsertList("",Formcode,"","LIST");
			} catch (Exception e) {
			e.printStackTrace();
			}
		
		return reportdao.generateExcelReport(bean, exportFilesPath, number);
	}

	@Override
	public ProductivityAnalysisResultBean getWeekYearList() {
		// TODO Auto-generated method stub
		return reportdao.getWeekYearList();
	}

}
