package com.feedertech.commercial.bunkerPlattReport;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;
@Service
public class BunkerPlattReportServiceImpl implements BunkerPlattReportService{
	
	@Autowired
	BunkerPlattReportDAO BunkerPlattReportDAO;

	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<BunkerPlattReportBean> getList(BunkerPlattReportBean list) throws CustomException {
		String Formcode = "F3608";
		String Exporttype=".xls";
		String ExportName="BunkerPlattReport";
		
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		}catch (Exception e) {
			// TODO: handle exception
		}
		
		
		return BunkerPlattReportDAO.getList(list);
	}
}
