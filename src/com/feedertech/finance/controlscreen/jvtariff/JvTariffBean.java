package com.feedertech.finance.controlscreen.jvtariff;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "Jv Tariff", formCode = "F0342")
public class JvTariffBean implements Serializable {
	private String jvpartner;
	private String jvType;
	private String vessel;
	private String voyage;
	private List sector;
	private String pol;
	private String active;
	private String pod;
	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	private String subValidFrom;
	private String subValidTo;
	private String id;
	private String text;
	private List portList;
	private String dataOfIssues;
	private String jvTariffNo;
	private ArrayList charges;
	private String jvPartnerName;
	private int jvpp_id;
	private ArrayList handson;
	private ArrayList chargesDetails;
	private String remarks;
	private String customer;
	private String customerName;
	private List slot;
	private String subslot;
	private List<CommonUtilityBean> selectedCustomer;
	private List<CommonUtilityBean> selectedCustomerCategory;
	private String sSlots;
	private String category;
	private String sSector;
	private String createdby;
	private String createddt;
	private String modifiedby;
	private String modifieddt;
	private String validFrom;
	private String validTo;
	private String filename;
	private String detailList;
	private String endDate;
	private boolean tbltariff;
	private List<QuotationFileBean> files;
	private MultipartFile file;
	private String poliso;
	private String podiso;
	private String tbl;
	private String tblspecial;
	private String downloadOption;
	private String verifyflag;
	private String editflag;
	private String rateType;
	private String attachedfile;
	public String getAttachedfile() {
		return attachedfile;
	}

	public void setAttachedfile(String attachedfile) {
		this.attachedfile = attachedfile;
	}

	public String getRateType() {
		return rateType;
	}

	public void setRateType(String rateType) {
		this.rateType = rateType;
	}

	@AuditLoggable(fieldName = "Customer Name", displayName = "Customer Name")
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getsSlots() {
		return sSlots;
	}

	public void setsSlots(String sSlots) {
		this.sSlots = sSlots;
	}

	public String getJvpartner() {
		return jvpartner;
	}

	public void setJvpartner(String jvpartner) {
		this.jvpartner = jvpartner;
	}
	@AuditLoggable(fieldName = "JvType", displayName = "JvType")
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

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}
	
	public List<CommonUtilityBean> getSelectedCustomer() {
		return selectedCustomer;
	}

	public void setSelectedCustomer(List<CommonUtilityBean> selectedCustomer) {
		this.selectedCustomer = selectedCustomer;
	}
	
	public List<CommonUtilityBean> getSelectedCustomerCategory() {
		return selectedCustomerCategory;
	}

	public void setSelectedCustomerCategory(List<CommonUtilityBean> selectedCustomerCategory) {
		this.selectedCustomerCategory = selectedCustomerCategory;
	}
	
	

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getCreateddt() {
		return createddt;
	}

	public void setCreateddt(String createddt) {
		this.createddt = createddt;
	}

	public String getModifiedby() {
		return modifiedby;
	}

	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}

	public String getModifieddt() {
		return modifieddt;
	}

	public void setModifieddt(String modifieddt) {
		this.modifieddt = modifieddt;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	@AuditLoggable(fieldName = "Detail List", displayName = "Detail List")
	public String getDetailList() {
		return detailList;
	}

	public void setDetailList(String detailList) {
		this.detailList = detailList;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public boolean isTbltariff() {
		return tbltariff;
	}

	public void setTbltariff(boolean tbltariff) {
		this.tbltariff = tbltariff;
	}

	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}

	public MultipartFile getFile() {
		return file;
	}

	public void setFile(MultipartFile file) {
		this.file = file;
	}

	public String getPoliso() {
		return poliso;
	}

	public void setPoliso(String poliso) {
		this.poliso = poliso;
	}

	public String getPodiso() {
		return podiso;
	}

	public void setPodiso(String podiso) {
		this.podiso = podiso;
	}

	public String getTbl() {
		return tbl;
	}

	public void setTbl(String tbl) {
		this.tbl = tbl;
	}

	public String getTblspecial() {
		return tblspecial;
	}

	public void setTblspecial(String tblspecial) {
		this.tblspecial = tblspecial;
	}

	public List getSector() {
		return sector;
	}

	public void setSector(List sector) {
		this.sector = sector;
	}

	public List getSlot() {
		return slot;
	}

	public void setSlot(List slot) {
		this.slot = slot;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getsSector() {
		return sSector;
	}

	public void setsSector(String sSector) {
		this.sSector = sSector;
	}

	public String getDownloadOption() {
		return downloadOption;
	}

	public void setDownloadOption(String downloadOption) {
		this.downloadOption = downloadOption;
	}

	public String getVerifyflag() {
		return verifyflag;
	}

	public void setVerifyflag(String verifyflag) {
		this.verifyflag = verifyflag;
	}

	public String getEditflag() {
		return editflag;
	}

	public void setEditflag(String editflag) {
		this.editflag = editflag;
	}
	
	


}
