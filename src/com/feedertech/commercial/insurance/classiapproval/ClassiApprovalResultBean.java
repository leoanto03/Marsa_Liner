package com.feedertech.commercial.insurance.classiapproval;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ClassiApprovalResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	
	private List<ClassiApproval> insuraneClassiList = new ArrayList<ClassiApproval>();
	
	private List<ClassiApproval> classPeriodList;
	private List<ClassiApproval> classITDtlPeriodList;
	private List<ClassiApproval> classTDtlPeriodList;
	
	private String year;
	private int period;
	private String approvedBy;

	public List<ClassiApproval> getInsuraneClassiList() {
		return insuraneClassiList;
	}



	public void setInsuraneClassiList(List<ClassiApproval> insuraneClassiList) {
		this.insuraneClassiList = insuraneClassiList;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	public List<ClassiApproval> getClassPeriodList() {
		return classPeriodList;
	}



	public void setClassPeriodList(List<ClassiApproval> classPeriodList) {
		this.classPeriodList = classPeriodList;
	}



	public String getYear() {
		return year;
	}



	public void setYear(String year) {
		this.year = year;
	}



	public int getPeriod() {
		return period;
	}



	public void setPeriod(int period) {
		this.period = period;
	}



	public String getApprovedBy() {
		return approvedBy;
	}



	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}



	public List<ClassiApproval> getClassITDtlPeriodList() {
		return classITDtlPeriodList;
	}



	public void setClassITDtlPeriodList(List<ClassiApproval> classITDtlPeriodList) {
		this.classITDtlPeriodList = classITDtlPeriodList;
	}



	public List<ClassiApproval> getClassTDtlPeriodList() {
		return classTDtlPeriodList;
	}



	public void setClassTDtlPeriodList(List<ClassiApproval> classTDtlPeriodList) {
		this.classTDtlPeriodList = classTDtlPeriodList;
	}

	
	
}
