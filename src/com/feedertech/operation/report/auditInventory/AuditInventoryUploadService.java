package com.feedertech.operation.report.auditInventory;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface AuditInventoryUploadService {

	String uploadFile(MultipartFile file, String filepath);
	public void excellexport(AuditInventoryUploadBean objWholeData, String filepath, String fileNme);
	List<AuditInventoryUploadBean> search(AuditInventoryUploadBean objWholeData);
	public String bulkDelete(List<AuditInventoryUploadBean> list) ;
	public String uploadFileCont(MultipartFile file, String filepath);
	List<AuditInventoryContBean> searchcont(AuditInventoryContBean objWholeData);
	void contexcelexport(AuditInventoryContBean objWholeData, String exportFilesPath, String filename);
}
