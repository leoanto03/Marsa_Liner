package com.feedertech.master.quarterlyReport;

import java.util.List;

public interface QuarterlyReportService {

	public List<QuarterlyReportBean> getList(QuarterlyReportBean bean);

	public QuarterlyReportBean insert(QuarterlyReportBean bean);

	public QuarterlyReportBean getEdit(String qrId);

	public QuarterlyReportBean update(QuarterlyReportBean bean);

	public boolean delete(String qrId);

	public boolean exportExcel(String exportFilesPath, QuarterlyReportBean bean) throws Exception;
}
