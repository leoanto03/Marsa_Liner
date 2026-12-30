package com.feedertech.commercial.insurance;

import java.util.HashMap;
import java.util.List;

import com.feedertech.commercial.insurance.lohapproval.LohApproval;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.model.SelectivityBean;

public interface InsuranceMasterDao {

	List<InsuranceMasterBean> getInsuranceMasterList();

	List<InsuranceMasterBean> getInsuranceMaster(String vesselCode);

	boolean deleteInsuranceTypes(Long insuranceMasterId);

	InsuranceTypeHMBean getInsuranceTypeHM(Long insuranceMasterId);

	List<InsuranceTypeKNRLOHBean> getInsuranceTypeKNRLOH(Long insuranceMasterId);

	List<InsuranceTypeAWRBean> getInsuranceTypeAWR(Long insuranceMasterId);

	InsuranceTypePIBean getInsuranceTypePI(Long insuranceMasterId);

	InsuranceTypeCLBean getInsuranceTypeCL(Long insuranceMasterId);

	boolean saveInsuranceTypeHM(InsuranceTypeHMBean insuranceTypeHMBean, Long insuranceMasterId) throws Exception;

	boolean saveInsuranceTypeKNRLOH(List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean, Long insuranceMasterId);

	boolean saveInsuranceTypeAWR(List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean, Long insuranceMasterId);

	boolean saveInsuranceTypePI(InsuranceTypePIBean insuranceTypePIBean, Long insuranceMasterId);

	boolean saveInsuranceTypeCL(InsuranceTypeCLBean insuranceTypeCLBean, Long insuranceMasterId);

	List<BrokerBean> getBrokerList();

	List<InsurerBean> getInsurerList();

	List<ClubBean> getClubList();

	boolean updateInsuranceTypeCL(InsuranceTypeCLBean insuranceTypeCLBean);

	boolean updateInsuranceTypePI(InsuranceTypePIBean insuranceTypePIBean);

	boolean updateInsuranceTypeAWR(List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean);

	boolean updateInsuranceTypeKNRLOH(List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean);

	boolean updateInsuranceTypeHM(InsuranceTypeHMBean insuranceTypeHMBean);

	Long saveInsuranceMaster(InsuranceMasterBean objInsuranceMasterBean);

	List<SpcaReportBean> getVesselList();

	boolean deleteInsuranceMaster(Long insuranceMasterId);

	List<InsuranceMasterOtBean> getInsuranceMasterOtList();

	InsuranceMasterOtBean getInsuranceMasterOt(Long insuranceMasterId);

	int updateInsuranceMasterOt(InsuranceMasterOtBean objInsuranceMasterOtBean);

	Long saveInsuranceMasterOt(InsuranceMasterOtBean objInsuranceMasterOtBean);

	boolean deleteInsuranceMasterOt(Long insuranceMasterId);

	public InsuranceMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean);
	
	public boolean addInsurerOrBroker(String code,String type);

	boolean saveInsuranceTypeLOH(InsuranceTypeLOHBean insuranceTypeLOHBean, Long insuranceMasterId);

	boolean updateInsuranceTypeLOH(InsuranceTypeLOHBean insuranceTypeLOHBean);

	InsuranceTypeLOHBean getInsuranceTypeLOH(Long insuranceMasterId);

	boolean saveInsuranceTypeClassOT(InsuranceTypeClassOTBean classOTBean, Long insuranceMasterId);
	
	boolean saveInsuranceTypeClassTWO(InsuranceTypeClassTWOBean classTWOBean, Long insuranceMasterId);

	boolean saveInsuranceTypeClassT(InsuranceTypeClassTBean classTBean, Long insuranceMasterId);

	boolean updateInsuranceTypeClassOT(InsuranceTypeClassOTBean insuranceTypeClassOTBean);
	
	boolean updateInsuranceTypeClassTWO(InsuranceTypeClassTWOBean insuranceTypeClassTWOBean);

	boolean updateInsuranceTypeClassT(InsuranceTypeClassTBean insuranceTypeClassTBean);

	InsuranceTypeClassOTBean getInsuranceTypeClassOT(Long insuranceMasterId);
	
	InsuranceTypeClassTWOBean getInsuranceTypeClassTWO(Long insuranceMasterId);

	InsuranceTypeClassTBean getInsuranceTypeClassT(Long insuranceMasterId);

	/**
	 * @return
	 */
	List<SelectivityBean> getVesselListMinimal();

	List<SelectivityBean> getFinancialYearList();

	List<SelectivityBean> getClaimVesselList();

	String getBrokerName(String quarterg);

	String getInsurerName(String insu);
	
	String getClubrName(String club);

	String getVesselName(String vessel);

	String insertUploadData(List<InsuranceTypeHMBean> list);
	
	String insertClassUploadData(List<InsuranceTypeClassOTBean> list);
	
	String insertPIUploadData(List<InsuranceTypePIBean> list);

	String   insertUploadDataCL(List<InsuranceTypeCLBean> list);
	
	public HashMap<String, String> gevesselList();

	public HashMap<String, String> getBrokerMap();

	public HashMap<String, String> getInsurerMap();
	
	public HashMap<String, String> getClubMap();

	public String insertLohUploadData(List<LohApproval> list);
}
