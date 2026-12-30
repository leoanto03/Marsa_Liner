package com.feedertech.finance.controlscreen.jvtariffcategory;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.CommonUtilityBean;

@AuditLoggableType(tableName = "Jv Tariff", formCode = "F0342")
public class JvTariffCategoryBean implements Serializable {
	private String jvpartner;
	private String jvType;
	private String vessel;
	private String voyage;
	private String sector;
	private String pol;
	private String pod;
	private String subValidFrom;
	private String subValidTo;
	private String id;
	private String text;
	private List portList;
	private String dataOfIssues;
	private String dataOfIssues1;
	private String jvTariffNo;
	private ArrayList charges;
	private String jvPartnerName;
	private int jvpp_id;
	private ArrayList handson;
	private ArrayList chargesDetails;
	private String remarks;
	private String jvCategory;
	private String slot;
	private String detailList;
	private List<CommonUtilityBean> selectedCustomerCategory;

	public String getJvpartner() {
		return jvpartner;
	}

	public void setJvpartner(String jvpartner) {
		this.jvpartner = jvpartner;
	}
	@AuditLoggable(fieldName = "Jv Type", displayName = "JvType")
	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}
	@AuditLoggable(fieldName = "Vessel", displayName = "Vessel")
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	@AuditLoggable(fieldName = "Voyage", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getSubValidFrom() {
		return subValidFrom;
	}

	public void setSubValidFrom(String subValidFrom) {
		this.subValidFrom = subValidFrom;
	}

	public String getSubValidTo() {
		return subValidTo;
	}

	public void setSubValidTo(String subValidTo) {
		this.subValidTo = subValidTo;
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

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public String getDataOfIssues() {
		return dataOfIssues;
	}

	public void setDataOfIssues(String dataOfIssues) {
		this.dataOfIssues = dataOfIssues;
	}

	public String getJvTariffNo() {
		return jvTariffNo;
	}

	public void setJvTariffNo(String jvTariffNo) {
		this.jvTariffNo = jvTariffNo;
	}

	public ArrayList getCharges() {
		return charges;
	}

	public void setCharges(ArrayList charges) {
		this.charges = charges;
	}

	public String getJvPartnerName() {
		return jvPartnerName;
	}

	public void setJvPartnerName(String jvPartnerName) {
		this.jvPartnerName = jvPartnerName;
	}

	public int getJvpp_id() {
		return jvpp_id;
	}

	public void setJvpp_id(int jvpp_id) {
		this.jvpp_id = jvpp_id;
	}
	
	public ArrayList getHandson() {
		return handson;
	}

	public void setHandson(ArrayList handson) {
		this.handson = handson;
	}

	
	public ArrayList getChargesDetails() {
		return chargesDetails;
	}

	public void setChargesDetails(ArrayList chargesDetails) {
		this.chargesDetails = chargesDetails;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getJvCategory() {
		return jvCategory;
	}

	public void setJvCategory(String jvCategory) {
		this.jvCategory = jvCategory;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}
	
	public List<CommonUtilityBean> getSelectedCustomerCategory() {
		return selectedCustomerCategory;
	}

	public void setSelectedCustomerCategory(List<CommonUtilityBean> selectedCustomerCategory) {
		this.selectedCustomerCategory = selectedCustomerCategory;
	}
	@AuditLoggable(fieldName = "Detail List", displayName = "Detail List")
	public String getDetailList() {
		return detailList;
	}

	public void setDetailList(String detailList) {
		this.detailList = detailList;
	}

	public String getDataOfIssues1() {
		return dataOfIssues1;
	}

	public void setDataOfIssues1(String dataOfIssues1) {
		this.dataOfIssues1 = dataOfIssues1;
	}

}
