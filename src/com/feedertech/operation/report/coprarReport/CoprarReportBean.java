package com.feedertech.operation.report.coprarReport;

import java.util.List;

import com.feedertech.master.user.UserDetail;

public class CoprarReportBean {

	private String vesselId;
	private String voyageId;
	private String slot;
	private List<String> pol;
	private List<String> pod;
	private List<String> fpod;
	private List<String> mloShtName;
	private UserDetail userDetail;
	private String mlo;
	private String mloshort;
	private List<CoprarReport> payerList;
	private String subslot;
	private String id;
	private String text;
	private String subSlot;

	
	
	public List<String> getMloShtName() {
		return mloShtName;
	}

	public void setMloShtName(List<String> mloShtName) {
		this.mloShtName = mloShtName;
	}

	public List<String> getFpod() {
		return fpod;
	}

	public void setFpod(List<String> fpod) {
		this.fpod = fpod;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public List<String> getPol() {
		return pol;
	}

	public void setPol(List<String> pol) {
		this.pol = pol;
	}

	public UserDetail getUserDetail() {
		return userDetail;
	}

	public void setUserDetail(UserDetail userDetail) {
		this.userDetail = userDetail;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public List<CoprarReport> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<CoprarReport> payerList) {
		this.payerList = payerList;
	}

	public String getMloshort() {
		return mloshort;
	}

	public void setMloshort(String mloshort) {
		this.mloshort = mloshort;
	}

	public List<String> getPod() {
		return pod;
	}

	public void setPod(List<String> pod) {
		this.pod = pod;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public List<String> getPolListhands() {
		// TODO Auto-generated method stub
		return null;
	}

}
