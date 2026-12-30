package com.feedertech.reports.finance.receivableAgewise;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ReceivableAgewiseService {
 

	public String uploadFile(MultipartFile file , String companyCode , String fromDate);
	public List<ReceivableAgewiseBean> getReceivableAgewiseHdr(ReceivableAgewiseBean objReceivableAgewiseBean);

	public List<ReceivableAgewiseBean> getArAgewiseDtl(ReceivableAgewiseBean objReceivableAgewiseBean);

	public boolean exportARAgewiseExcel(String sFilePath, ReceivableAgewiseBean objReceivableAgewiseBean);

	public boolean exportARReceivableAgewiseSecondary(String sFilePath, ReceivableAgewiseBean objReceivableAgewiseBean);

	public boolean exportARReceivableAgewiseFormat3(String exportFilesPath, ReceivableAgewiseBean objReceivableAgewiseBean);

	
	 ReceivableAgewiseResultBean saveReceivableForeCasting(ReceivableAgewiseResultBean agewiseResultBean);

	 List<ReceivableAgewiseBean> getArAgewiseHdrForEntry(ReceivableAgewiseBean objReceivableAgewiseBean);
	 
	 List<ReceivableAgewiseBean> getArAgewiseHdrForEntryProject(ReceivableAgewiseBean objReceivableAgewiseBean);

	 

		public void excellexport(ReceivableAgewiseResultBean objWholeData, String filepath, String fileNme);

		ReceivableAgewiseResultBean getPayerSoaBreakup(ReceivableAgewiseBean bean);

		boolean exportPayerSoaBreakup(String sFilePath, ReceivableAgewiseBean bean);

}
