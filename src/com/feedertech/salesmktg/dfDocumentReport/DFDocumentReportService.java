package com.feedertech.salesmktg.dfDocumentReport;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface DFDocumentReportService {

	public List<DFDocumentReportBean> getDfdocList(int limit, int offset) throws CustomException;

	public String uploadFile(MultipartFile file) throws CustomException;

	public void DOCExcelExport(String exportFilesPath,DFDocumentReportBean documentReportBean)throws CustomException;

	public DFDocumentReportBean editDF(String dfCode) throws CustomException;

	public DFDocumentReportResultBean updateDF(DFDocumentReportBean dfdocumentReportBean) throws CustomException;

	public DFDocumentReportResultBean saveDF(DFDocumentReportBean dfdocumentReportBean) throws CustomException;

	public void insertFiles(String dfid, String originalFilename, String filepath);

	public void verifyFlag(String dfCode, String flag);

	public List<DFDocumentReportBean> searchReport(DFDocumentReportBean documentReportBean);

	public boolean deletedoc(String dfid);

}
