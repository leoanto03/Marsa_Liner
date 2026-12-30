package com.feedertech.commercial.spca.spcareport;

import java.util.List;
import java.util.Map;

public interface SpcaReportDAO {

	List<SpcaReportBean> getVesselList();

	List<SpcaReportBean> getVoyageList(String vesselCode);
	
	SpcaReportResultBean getVoyageByVessel(String vesselCode);

	List<SpcaReportBeanDtl> getSPCAReportData(SpcaReportBean spcaReportBean);

	List<SpcaReportBean> getVoyageListEOSP(String vesselCode);

	List<SpcaReportBeanDtl> getAverageSPCAReportData(SpcaReportBean spcaReportBean);

	List<SpcaReportBean> getInActiveVesselList();
	
	List<SpcaReportBeanDtl> doSearch(String voyage);

	public void delete(String code);

	public List<SpcaReportBeanDtl> editDetails(String id);

	public boolean update(SpcaReportBeanDtl bean);

	public boolean saveDept(SpcaReportBeanDtl bean);
	
	public boolean saveArr(SpcaReportBeanDtl bean);
	
	public SpcaReportBeanDtl editArrOrDep(Integer Id,String type);
	
	public boolean updateArr(SpcaReportBeanDtl bean);
	
	public boolean updateDept(SpcaReportBeanDtl bean);
	
	List<SpcaReportBeanDtl> searchForError(String vessel,String voyage);
	
	public SpcaReportBeanDtl editArrOrDepForInvalid(Integer Id,String type);

	List<Map<String, Object>> noonReport(SpcaReportBean spcaReportData);

}
