package com.feedertech.commercial.spca.spcaerrorreport;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class SpcaErrorReportServiceImpl implements SpcaErrorReportService {
	@Autowired
	SpcaErrorReportDAO spcaErrorReportDAO;

	@Override
	public List<SpcaErrorReportBean> getVesselList() {
		return spcaErrorReportDAO.getVesselList();
	}
	
	@Override
	public List<SpcaErrorReportBean> getVoyageList(String vesselCode) {
		return spcaErrorReportDAO.getVoyageList(vesselCode);
	}

	
	

	
	@Override
	public List<spcaErrorReportBeanDtl> doSearch(String vessel,String voyage)throws Exception  {
		return spcaErrorReportDAO.doSearch(vessel,voyage);
	}

	@Override
	public void delete(String code) {
		spcaErrorReportDAO.delete(code);
	}

	@Override
	public List<spcaErrorReportBeanDtl> editDetails(String id) {
		return spcaErrorReportDAO.editDetails(id);
	}
	
	@Override
	public boolean update(spcaErrorReportBeanDtl bean) {
		return spcaErrorReportDAO.update(bean);
	}

	@Override
	public spcaErrorReportBeanDtl editArrOrDep(Integer Id,String type) {
		return spcaErrorReportDAO.editArrOrDep(Id,type);
	}
	
	
	@Override
	public boolean saveDept(spcaErrorReportBeanDtl bean) {
		return spcaErrorReportDAO.saveDept(bean);
	}
	
	@Override
	public boolean saveArr(spcaErrorReportBeanDtl bean) {
		return spcaErrorReportDAO.saveArr(bean);
	}

	
	
	
}
