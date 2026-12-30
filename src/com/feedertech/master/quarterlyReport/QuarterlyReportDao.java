package com.feedertech.master.quarterlyReport;

import java.util.List;

public interface QuarterlyReportDao {

	public List<QuarterlyReportBean> getList(QuarterlyReportBean bean);

	public QuarterlyReportBean insert(QuarterlyReportBean bean);

	public QuarterlyReportBean getEdit(String qrId);

	public QuarterlyReportBean update(QuarterlyReportBean bean);

	public boolean delete(String qrId);
}
