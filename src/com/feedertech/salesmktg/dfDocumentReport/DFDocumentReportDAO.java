package com.feedertech.salesmktg.dfDocumentReport;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DFDocumentReportDAO {

	public void dfdocumentReportadd(List<DFDocumentReportBean> dfdocumentReportBean) throws Exception;

	public List<DFDocumentReportBean> DOCExcelExport() throws Exception;

	public List<DFDocumentReportBean> getDfdocList(int limit, int offset) throws CustomException;

	public DFDocumentReportBean editDF(String dfCode);

	public DFDocumentReportResultBean updateDF(DFDocumentReportBean dfdocumentReportBean);

	public DFDocumentReportResultBean saveDF(DFDocumentReportBean dfdocumentReportBean);

	public void insertFiles(String dfid, String filename, String path);

	public void verifyFlag(String dfCode, String flag);

	public List<DFDocumentReportBean> searchReport(DFDocumentReportBean documentReportBean);

	public String getchecknewmloisexists(String customer);

	public String getcheckServiceisexists(String sector);

	public String getcheckpolpodisexists(String port);

	public boolean deletedoc(String dfid);

}
