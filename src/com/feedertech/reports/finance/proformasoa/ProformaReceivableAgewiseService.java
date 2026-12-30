package com.feedertech.reports.finance.proformasoa;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ProformaReceivableAgewiseService {
 

	public String uploadFile(MultipartFile file , String companyCode , String fromDate);
	public List<ProformaReceivableAgewiseBean> getReceivableAgewiseHdr(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean);

	public List<ProformaReceivableAgewiseBean> getArAgewiseDtl(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean);

	public boolean exportARAgewiseExcel(String sFilePath, ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean);

	public boolean exportARReceivableAgewiseSecondary(String sFilePath, ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean);

	public boolean exportARReceivableAgewiseFormat3(String exportFilesPath, ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean);

	
	 ProformaReceivableAgewiseResultBean saveReceivableForeCasting(ProformaReceivableAgewiseResultBean agewiseResultBean);

	 List<ProformaReceivableAgewiseBean> getArAgewiseHdrForEntry(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean);
	 
	 List<ProformaReceivableAgewiseBean> getArAgewiseHdrForEntryProject(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean);

	 

		public void excellexport(ProformaReceivableAgewiseResultBean objWholeData, String filepath, String fileNme);
		
	

}
