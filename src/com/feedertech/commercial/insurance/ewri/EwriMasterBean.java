package com.feedertech.commercial.insurance.ewri;

import java.util.List;

import com.feedertech.commercial.insurance.InsuranceTypeAWRBean;
import com.feedertech.commercial.insurance.InsuranceTypeCLBean;
import com.feedertech.commercial.insurance.InsuranceTypeClassOTBean;
import com.feedertech.commercial.insurance.InsuranceTypeClassTBean;
import com.feedertech.commercial.insurance.InsuranceTypeClassTWOBean;
import com.feedertech.commercial.insurance.InsuranceTypeHMBean;
import com.feedertech.commercial.insurance.InsuranceTypeKNRLOHBean;
import com.feedertech.commercial.insurance.InsuranceTypeLOHBean;
import com.feedertech.commercial.insurance.InsuranceTypePIBean;

public class EwriMasterBean {

	private Long insuranceMasterId;
	private String vesselCode;
	private String insuranceTypeCode;
	private String ownerType;
	private String ownerName;
	private String forYear;
	private String vesselName;
	private String ewInType;
	private String ewVoyage;

	private InsuranceTypeHMBean insuranceTypeHMBean;
	private InsuranceTypePIBean insuranceTypePIBean;
	private InsuranceTypeCLBean insuranceTypeCLBean;
	private List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean;
	private List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean;
	private InsuranceTypeLOHBean insuranceTypeLOHBean;
	private InsuranceTypeClassOTBean insuranceTypeClassOTBean;
	private InsuranceTypeClassTWOBean insuranceTypeClassTWOBean;
	private InsuranceTypeClassTBean insuranceTypeClassTBean;
	
	private String insurer;
	private String insurerName;
	private String broker;
	private String brokerName;

	public Long getInsuranceMasterId() {
		return insuranceMasterId;
	}

	public void setInsuranceMasterId(Long insuranceMasterId) {
		this.insuranceMasterId = insuranceMasterId;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getOwnerType() {
		return ownerType;
	}

	public void setOwnerType(String ownerType) {
		this.ownerType = ownerType;
	}

	public InsuranceTypeCLBean getInsuranceTypeCLBean() {
		return insuranceTypeCLBean;
	}

	public void setInsuranceTypeCLBean(InsuranceTypeCLBean insuranceTypeCLBean) {
		this.insuranceTypeCLBean = insuranceTypeCLBean;
	}

	public InsuranceTypeHMBean getInsuranceTypeHMBean() {
		return insuranceTypeHMBean;
	}

	public void setInsuranceTypeHMBean(InsuranceTypeHMBean insuranceTypeHMBean) {
		this.insuranceTypeHMBean = insuranceTypeHMBean;
	}

	public InsuranceTypePIBean getInsuranceTypePIBean() {
		return insuranceTypePIBean;
	}

	public void setInsuranceTypePIBean(InsuranceTypePIBean insuranceTypePIBean) {
		this.insuranceTypePIBean = insuranceTypePIBean;
	}

	public List<InsuranceTypeAWRBean> getlInsuranceTypeAWRBean() {
		return lInsuranceTypeAWRBean;
	}

	public void setlInsuranceTypeAWRBean(List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean) {
		this.lInsuranceTypeAWRBean = lInsuranceTypeAWRBean;
	}

	public List<InsuranceTypeKNRLOHBean> getlInsuranceTypeKNRLOHBean() {
		return lInsuranceTypeKNRLOHBean;
	}

	public void setlInsuranceTypeKNRLOHBean(List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean) {
		this.lInsuranceTypeKNRLOHBean = lInsuranceTypeKNRLOHBean;
	}

	public String getForYear() {
		return forYear;
	}

	public void setForYear(String forYear) {
		this.forYear = forYear;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getInsuranceTypeCode() {
		return insuranceTypeCode;
	}

	public void setInsuranceTypeCode(String insuranceTypeCode) {
		this.insuranceTypeCode = insuranceTypeCode;
	}

	public InsuranceTypeLOHBean getInsuranceTypeLOHBean() {
		return insuranceTypeLOHBean;
	}

	public void setInsuranceTypeLOHBean(InsuranceTypeLOHBean insuranceTypeLOHBean) {
		this.insuranceTypeLOHBean = insuranceTypeLOHBean;
	}

	public InsuranceTypeClassOTBean getInsuranceTypeClassOTBean() {
		return insuranceTypeClassOTBean;
	}

	public void setInsuranceTypeClassOTBean(InsuranceTypeClassOTBean insuranceTypeClassOTBean) {
		this.insuranceTypeClassOTBean = insuranceTypeClassOTBean;
	}

	public InsuranceTypeClassTWOBean getInsuranceTypeClassTWOBean() {
		return insuranceTypeClassTWOBean;
	}

	public void setInsuranceTypeClassTWOBean(InsuranceTypeClassTWOBean insuranceTypeClassTWOBean) {
		this.insuranceTypeClassTWOBean = insuranceTypeClassTWOBean;
	}

	public InsuranceTypeClassTBean getInsuranceTypeClassTBean() {
		return insuranceTypeClassTBean;
	}

	public void setInsuranceTypeClassTBean(InsuranceTypeClassTBean insuranceTypeClassTBean) {
		this.insuranceTypeClassTBean = insuranceTypeClassTBean;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getInsurer() {
		return insurer;
	}

	public void setInsurer(String insurer) {
		this.insurer = insurer;
	}

	public String getInsurerName() {
		return insurerName;
	}

	public void setInsurerName(String insurerName) {
		this.insurerName = insurerName;
	}

	public String getBroker() {
		return broker;
	}

	public void setBroker(String broker) {
		this.broker = broker;
	}

	public String getBrokerName() {
		return brokerName;
	}

	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}

	public String getEwInType() {
		return ewInType;
	}

	public void setEwInType(String ewInType) {
		this.ewInType = ewInType;
	}

	public String getEwVoyage() {
		return ewVoyage;
	}

	public void setEwVoyage(String ewVoyage) {
		this.ewVoyage = ewVoyage;
	}
	
	

}
