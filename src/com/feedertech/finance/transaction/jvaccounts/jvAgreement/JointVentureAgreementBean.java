package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "jv_acct_hdr", formCode = "F0211")

public class JointVentureAgreementBean {

	private String jvAgreementNo;
	private String jvPartnerCode;
	private ArrayList jvPartner;
	private List<String> jvPartner1;

	private String jvPartnerName;

	private String jvPartnerShortName;
	private String vesselCode;
	private String vesselName;
	private String commencementDate;
	private String completionDate;
	private String id; // jvPartnerShortName
	private String name; // jvPartnerShortName

	private String jvTypes;
	private String percentageOfShare;
	private String jvRemarks;

	private String jvVesselCode;
	private String jvVoyageCode;

	private ArrayList jvSharePercent;
	private ArrayList jvVessel;
	private ArrayList voyage;
	private ArrayList jvagreetables;
	private String jvAgreementDtlNo;
	
	

	public List<String> getJvPartner1() {
		return jvPartner1;
	}

	public void setJvPartner1(List<String> jvPartner1) {
		this.jvPartner1 = jvPartner1;
	}

	public String getJvAgreementNo() {
		return jvAgreementNo;
	}

	public void setJvAgreementNo(String jvAgreementNo) {
		this.jvAgreementNo = jvAgreementNo;
	}

	public ArrayList getJvPartner() {
		return jvPartner;
	}

	public void setJvPartner(ArrayList jvPartner) {
		this.jvPartner = jvPartner;
	}

	public String getJvPartnerName() {
		return jvPartnerName;
	}

	public void setJvPartnerName(String jvPartnerName) {
		this.jvPartnerName = jvPartnerName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "COMMENCE_DATE", displayName = "Commencement Date")
	public String getCommencementDate() {
		return commencementDate;
	}

	public void setCommencementDate(String commencementDate) {
		this.commencementDate = commencementDate;
	}

	@AuditLoggable(fieldName = "COMPLETION_DATE", displayName = "Completion Date")
	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	@AuditLoggable(fieldName = "jv_code", displayName = "JV Partner")
	public String getJvPartnerCode() {
		return jvPartnerCode;
	}

	public void setJvPartnerCode(String jvPartnerCode) {
		this.jvPartnerCode = jvPartnerCode;
	}

	public String getJvPartnerShortName() {
		return jvPartnerShortName;
	}

	public void setJvPartnerShortName(String jvPartnerShortName) {
		this.jvPartnerShortName = jvPartnerShortName;
	}

	// jvPartnerShortName
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@AuditLoggable(fieldName = "type_id", displayName = "JV Type")
	public String getJvTypes() {
		return jvTypes;
	}

	public void setJvTypes(String jvTypes) {
		this.jvTypes = jvTypes;
	}

	public String getPercentageOfShare() {
		return percentageOfShare;
	}

	public void setPercentageOfShare(String percentageOfShare) {
		this.percentageOfShare = percentageOfShare;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getJvRemarks() {
		return jvRemarks;
	}

	public void setJvRemarks(String jvRemarks) {
		this.jvRemarks = jvRemarks;
	}

	@AuditLoggable(fieldName = "vessel_id", displayName = "Vessel")
	public String getJvVesselCode() {
		return jvVesselCode;
	}

	public void setJvVesselCode(String jvVesselCode) {
		this.jvVesselCode = jvVesselCode;
	}

	@AuditLoggable(fieldName = "VOYAGE_ID", displayName = "Voyage")
	public String getJvVoyageCode() {
		return jvVoyageCode;
	}

	public void setJvVoyageCode(String jvVoyageCode) {
		this.jvVoyageCode = jvVoyageCode;
	}

	public ArrayList getJvSharePercent() {
		return jvSharePercent;
	}

	public void setJvSharePercent(ArrayList jvSharePercent) {
		this.jvSharePercent = jvSharePercent;
	}

	public ArrayList getJvVessel() {
		return jvVessel;
	}

	public void setJvVessel(ArrayList jvVessel) {
		this.jvVessel = jvVessel;
	}

	public ArrayList getVoyage() {
		return voyage;
	}

	public void setVoyage(ArrayList voyage) {
		this.voyage = voyage;
	}

	public ArrayList getJvagreetables() {
		return jvagreetables;
	}

	public void setJvagreetables(ArrayList jvagreetables) {
		this.jvagreetables = jvagreetables;
	}

	public String getJvAgreementDtlNo() {
		return jvAgreementDtlNo;
	}

	public void setJvAgreementDtlNo(String jvAgreementDtlNo) {
		this.jvAgreementDtlNo = jvAgreementDtlNo;
	}

}
