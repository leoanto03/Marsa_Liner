package com.feedertech.commercial.insurance.ewri;

import java.util.List;
import java.util.Map;

import com.feedertech.commercial.EWApproval.EWApproval;
import com.feedertech.commercial.insurance.AllocationTypeBean;
import com.feedertech.commercial.insurance.BrokerBean;
import com.feedertech.commercial.insurance.ClubBean;
import com.feedertech.commercial.insurance.InsuranceMasterOtBean;
import com.feedertech.commercial.insurance.InsuranceTypeAWRBean;
import com.feedertech.commercial.insurance.InsuranceTypeCLBean;
import com.feedertech.commercial.insurance.InsuranceTypeClassOTBean;
import com.feedertech.commercial.insurance.InsuranceTypeClassTBean;
import com.feedertech.commercial.insurance.InsuranceTypeHMBean;
import com.feedertech.commercial.insurance.InsuranceTypeKNRLOHBean;
import com.feedertech.commercial.insurance.InsuranceTypeLOHBean;
import com.feedertech.commercial.insurance.InsuranceTypePIBean;
import com.feedertech.commercial.insurance.InsurerBean;
import com.feedertech.commercial.insurance.OwnerBean;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.util.BasicResultBean;

public class EwriMasterResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Map<String, List<SpcaReportBean>> mVesselList;
	private EwriMasterBean insuranceMasterBean;
	private InsuranceMasterOtBean insuranceMasterOtBean;
	private List<EwriMasterBean> lEwriMasterBean;
	private List<InsuranceMasterOtBean> lInsuranceMasterOtBean;
	private List<AllocationTypeBean> lAllocationType;
	private List<OwnerBean> lOwnerBean;
	private List<BrokerBean> lBrokerBean;
	private List<ClubBean> lClubBean;
	private List<InsurerBean> lInsurerBean;
	private List<EWApproval> EWApprovalList;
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

	public List<EwriMasterBean> getlEwriMasterBean() {
		return lEwriMasterBean;
	}

	public void setlEwriMasterBean(List<EwriMasterBean> lEwriMasterBean) {
		this.lEwriMasterBean = lEwriMasterBean;
	}

	public EwriMasterBean getEwriMasterBean() {
		return insuranceMasterBean;
	}

	public void setEwriMasterBean(EwriMasterBean insuranceMasterBean) {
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

	public List<EWApproval> getEWApprovalList() {
		return EWApprovalList;
	}

	public void setEWApprovalList(List<EWApproval> eWApprovalList) {
		EWApprovalList = eWApprovalList;
	}
}
