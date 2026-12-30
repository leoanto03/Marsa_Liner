package com.feedertech.operation.report.auditInventory;

import java.util.List;


public interface AuditInventoryUploadDAO {
	public int checkTransEntry(String pol, String pod, String mlo, String exvoyage, String d20, String d40, String m20, String m40, String voyageno,String shipmentterms);
	
	public String insert(List<AuditInventoryUploadBean> list,String filename,String filepath) ;
	public List<AuditInventoryUploadBean> searchData(AuditInventoryUploadBean bean);
	public int getVoyage(String voyageCode);
	public String bulkDelete(List<AuditInventoryUploadBean> list) ;
	public List<AuditInventoryUploadBean> availableData(AuditInventoryUploadBean bean);
	public List<AuditInventoryUploadBean> pendingData(AuditInventoryUploadBean bean);
	public String insertConta(List<AuditInventoryContBean> list,String filename,String filepath);
	public int checkContainerPending(String containers);

	public List<AuditInventoryContBean> searchcont(AuditInventoryContBean objWholeData);
}

