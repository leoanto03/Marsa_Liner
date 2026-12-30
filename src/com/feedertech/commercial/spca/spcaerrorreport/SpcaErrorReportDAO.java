package com.feedertech.commercial.spca.spcaerrorreport;

import java.util.List;




public interface SpcaErrorReportDAO {
	
	List<SpcaErrorReportBean> getVesselList();

	List<SpcaErrorReportBean> getVoyageList(String vesselCode);

    List<spcaErrorReportBeanDtl> doSearch(String voyage, String vessel);

	public void delete(String code);

	public List<spcaErrorReportBeanDtl> editDetails(String id);

	public boolean update(spcaErrorReportBeanDtl bean);

    public boolean saveDept(spcaErrorReportBeanDtl bean);
	
	public boolean saveArr(spcaErrorReportBeanDtl bean);
	
	public spcaErrorReportBeanDtl editArrOrDep(Integer Id,String type);
	


	
}
