package com.feedertech.commercial.insurance;

import java.util.List;
import java.util.Map;

import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.util.BasicResultBean;

public class InsuranceMasterResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Map<String, List<SpcaReportBean>> mVesselList;
	private InsuranceMasterBean insuranceMasterBean;
	private InsuranceMasterOtBean insuranceMasterOtBean;
	private List<InsuranceMasterBean> lInsuranceMasterBean;
	private List<InsuranceMasterOtBean> lInsuranceMasterOtBean;
	private List<AllocationTypeBean> lAllocationType;
	private List<OwnerBean> lOwnerBean;
	private List<BrokerBean> lBrokerBean;
	private List<ClubBean> lClubBean;
	private List<InsurerBean> lInsurerBean;

	private List<InsuranceTypeHMBean> hmTypeList;

	private List<InsuranceTypePIBean> piTypeList;

	private List<InsuranceTypeAWRBean> awrTypeList;

	private List<InsuranceTypeKNRLOHBean> knrlohTypeList;

	private List<InsuranceTypeLOHBean> insuranceTypeLOHBean;

	private List<InsuranceTypeClassOTBean> insuranceTypeClassOTBean;

	private List<InsuranceTypeClassTBean> insuranceTypeClassTBean;

	private List<InsuranceTypeCLBean> clTypeList;

	public List<InsuranceTypeHMBean> getHmTypeList() {
		return hmTypeList;
	}

	public void setHmTypeList(List<InsuranceTypeHMBean> hmTypeList) {
		this.hmTypeList = hmTypeList;
	}

	public List<InsuranceTypePIBean> getPiTypeList() {
		return piTypeList;
	}

	public void setPiTypeList(List<InsuranceTypePIBean> piTypeList) {
		this.piTypeList = piTypeList;
	}

	public List<InsuranceTypeAWRBean> getAwrTypeList() {
		return awrTypeList;
	}

	public void setAwrTypeList(List<InsuranceTypeAWRBean> awrTypeList) {
		this.awrTypeList = awrTypeList;
	}

	public List<InsuranceTypeKNRLOHBean> getKnrlohTypeList() {
		return knrlohTypeList;
	}

	public void setKnrlohTypeList(List<InsuranceTypeKNRLOHBean> knrlohTypeList) {
		this.knrlohTypeList = knrlohTypeList;
	}

	public List<InsuranceTypeCLBean> getClTypeList() {
		return clTypeList;
	}

	public void setClTypeList(List<InsuranceTypeCLBean> clTypeList) {
		this.clTypeList = clTypeList;
	}

	public List<OwnerBean> getlOwnerBean() {
		return lOwnerBean;
	}

	public void setlOwnerBean(List<OwnerBean> lOwnerBean) {
		this.lOwnerBean = lOwnerBean;
	}

	public List<BrokerBean> getlBrokerBean() {
		return lBrokerBean;
	}

	public void setlBrokerBean(List<BrokerBean> lBrokerBean) {
		this.lBrokerBean = lBrokerBean;
	}

	public List<ClubBean> getlClubBean() {
		return lClubBean;
	}

	public void setlClubBean(List<ClubBean> lClubBean) {
		this.lClubBean = lClubBean;
	}

	public List<InsurerBean> getlInsurerBean() {
		return lInsurerBean;
	}

	public void setlInsurerBean(List<InsurerBean> lInsurerBean) {
		this.lInsurerBean = lInsurerBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<InsuranceMasterBean> getlInsuranceMasterBean() {
		return lInsuranceMasterBean;
	}

	public void setlInsuranceMasterBean(List<InsuranceMasterBean> lInsuranceMasterBean) {
		this.lInsuranceMasterBean = lInsuranceMasterBean;
	}

	public InsuranceMasterBean getInsuranceMasterBean() {
		return insuranceMasterBean;
	}

	public void setInsuranceMasterBean(InsuranceMasterBean insuranceMasterBean) {
		this.insuranceMasterBean = insuranceMasterBean;
	}

	public List<AllocationTypeBean> getlAllocationType() {
		return lAllocationType;
	}

	public void setlAllocationType(List<AllocationTypeBean> lAllocationType) {
		this.lAllocationType = lAllocationType;
	}

	public Map<String, List<SpcaReportBean>> getmVesselList() {
		return mVesselList;
	}

	public void setmVesselList(Map<String, List<SpcaReportBean>> mVesselList) {
		this.mVesselList = mVesselList;
	}

	public List<InsuranceMasterOtBean> getlInsuranceMasterOtBean() {
		return lInsuranceMasterOtBean;
	}

	public void setlInsuranceMasterOtBean(List<InsuranceMasterOtBean> lInsuranceMasterOtBean) {
		this.lInsuranceMasterOtBean = lInsuranceMasterOtBean;
	}

	public InsuranceMasterOtBean getInsuranceMasterOtBean() {
		return insuranceMasterOtBean;
	}

	public void setInsuranceMasterOtBean(InsuranceMasterOtBean insuranceMasterOtBean) {
		this.insuranceMasterOtBean = insuranceMasterOtBean;
	}

	public List<InsuranceTypeLOHBean> getInsuranceTypeLOHBean() {
		return insuranceTypeLOHBean;
	}

	public void setInsuranceTypeLOHBean(List<InsuranceTypeLOHBean> insuranceTypeLOHBean) {
		this.insuranceTypeLOHBean = insuranceTypeLOHBean;
	}

	public List<InsuranceTypeClassOTBean> getInsuranceTypeClassOTBean() {
		return insuranceTypeClassOTBean;
	}

	public void setInsuranceTypeClassOTBean(List<InsuranceTypeClassOTBean> insuranceTypeClassOTBean) {
		this.insuranceTypeClassOTBean = insuranceTypeClassOTBean;
	}

	public List<InsuranceTypeClassTBean> getInsuranceTypeClassTBean() {
		return insuranceTypeClassTBean;
	}

	public void setInsuranceTypeClassTBean(List<InsuranceTypeClassTBean> insuranceTypeClassTBean) {
		this.insuranceTypeClassTBean = insuranceTypeClassTBean;
	}
}
