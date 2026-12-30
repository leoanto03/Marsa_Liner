package com.feedertech.commercial.insurance.ewri;

import java.util.List;

import com.feedertech.commercial.EWApproval.EWApproval;
import com.feedertech.commercial.insurance.BrokerBean;
import com.feedertech.commercial.insurance.ClubBean;
import com.feedertech.commercial.insurance.InsuranceMasterReportBean;
import com.feedertech.commercial.insurance.InsurerBean;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;

public interface EwriMasterService {

	public List<EWApproval> getInsuranceMasterList();

	EwriMasterResultBean getFromToDate(String voyageCode);
	
//	public List<EWApproval> getInsuranceMaster(String vesselCode);

	public boolean deleteInsuranceMaster(Long insuranceMasterId);

	public EwriMasterResultBean saveInsuranceMaster(EwriMasterBean objInsuranceMasterBean) throws Exception;

	public EwriMasterResultBean checkOverlap(EwriMasterBean objInsuranceMasterBean) throws Exception;
	
	public List<BrokerBean> getBrokerList();

	public List<ClubBean> getClubList();

	public List<InsurerBean> getInsurerList();

	public List<SpcaReportBean> getVesselList();

	public EwriMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean);
	
	public boolean addInsurerOrBroker(String code,String type);

	EwriMasterResultBean edit(String ewTypeId);
}
