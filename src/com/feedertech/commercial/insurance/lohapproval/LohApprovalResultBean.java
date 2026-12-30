package com.feedertech.commercial.insurance.lohapproval;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class LohApprovalResultBean extends BasicResultBean {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	private List<LohApproval> insuraneLohList = new ArrayList<LohApproval>();
	
	private List<LohApprovalDtl> lohPeriodList = new ArrayList<LohApprovalDtl>();
	
	private List<LohApprovalDtl> lohDetailList = new ArrayList<LohApprovalDtl>();
	
	private List<LohApprovalDtl> lohAprdDetailList = new ArrayList<LohApprovalDtl>();
	
	private String year;

	public List<LohApproval> getInsuraneLohList() {
		return insuraneLohList;
	}

	public void setInsuraneLohList(List<LohApproval> insuraneLohList) {
		this.insuraneLohList = insuraneLohList;
	}

	public List<LohApprovalDtl> getLohPeriodList() {
		return lohPeriodList;
	}

	public void setLohPeriodList(List<LohApprovalDtl> lohPeriodList) {
		this.lohPeriodList = lohPeriodList;
	}

	public List<LohApprovalDtl> getLohDetailList() {
		return lohDetailList;
	}

	public void setLohDetailList(List<LohApprovalDtl> lohDetailList) {
		this.lohDetailList = lohDetailList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public List<LohApprovalDtl> getLohAprdDetailList() {
		return lohAprdDetailList;
	}

	public void setLohAprdDetailList(List<LohApprovalDtl> lohAprdDetailList) {
		this.lohAprdDetailList = lohAprdDetailList;
	}
	
	
	
}
