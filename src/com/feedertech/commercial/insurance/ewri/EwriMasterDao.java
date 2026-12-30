package com.feedertech.commercial.insurance.ewri;

import java.util.HashMap;
import java.util.List;

import com.feedertech.commercial.EWApproval.EWApproval;
import com.feedertech.commercial.insurance.BrokerBean;
import com.feedertech.commercial.insurance.ClubBean;
import com.feedertech.commercial.insurance.InsuranceMasterReportBean;
import com.feedertech.commercial.insurance.InsuranceTypeHMBean;
import com.feedertech.commercial.insurance.InsurerBean;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.model.SelectivityBean;

public interface EwriMasterDao {

	List<EWApproval> getInsuranceMasterList();

//	List<EWApproval> getInsuranceMaster(String vesselCode);


	InsuranceTypeHMBean getInsuranceTypeHM(Long insuranceMasterId);


	boolean saveInsuranceTypeHM(EwriMasterBean insuranceTypeHMBean, Long insuranceMasterId) throws Exception;

	boolean updateInsuranceTypeHM(EwriMasterBean insuranceTypeHMBean);

	boolean checkOverlap(EwriMasterBean insuranceTypeHMBean, Long insuranceMasterId);
	
	List<BrokerBean> getBrokerList();

	List<InsurerBean> getInsurerList();

	List<ClubBean> getClubList();

	Long saveInsuranceMaster(EwriMasterBean objInsuranceMasterBean);

	List<SpcaReportBean> getVesselList();

	boolean deleteInsuranceMaster(Long insuranceMasterId);

	public EwriMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean);
	
	public boolean addInsurerOrBroker(String code,String type);

	List<SelectivityBean> getVesselListMinimal();

	List<SelectivityBean> getFinancialYearList();

	List<SelectivityBean> getClaimVesselList();

	String getBrokerName(String quarterg);

	String getInsurerName(String insu);
	
	String getClubrName(String club);

	String getVesselName(String vessel);

	public HashMap<String, String> gevesselList();

	public HashMap<String, String> getBrokerMap();

	public HashMap<String, String> getInsurerMap();
	
	public HashMap<String, String> getClubMap();

	public EwriMasterResultBean getFromToDate(String voyageCode);
	
	EwriMasterResultBean edit(String ewTypeId);
	
}
