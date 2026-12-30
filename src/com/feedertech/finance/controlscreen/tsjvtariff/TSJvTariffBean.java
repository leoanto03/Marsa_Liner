package com.feedertech.finance.controlscreen.tsjvtariff;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "Jv Tariff", formCode = "F0342")
public class TSJvTariffBean implements Serializable {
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
	private String customer;
	private String customerName;
	private String slot;
	private List<CommonUtilityBean> selectedCustomer;
	private List<CommonUtilityBean> selectedCustomerCategory;
	private String sSlots;
	private String category;

	private String createdby;
	private String createddt;
	private String modifiedby;
	private String modifieddt;
	private String validFrom;
	private String validTo;
	private String validFrom1;
	private String validTo1;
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
	private String type;
	private ArrayList potList;
	private ArrayList heading;
	private ArrayList partnerList;
	private String termsofshipment;
	private String subslot;
	private String downloadOption;
	private String verifyflag;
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
	
	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public ArrayList getPotList() {
		return potList;
	}

	public void setPotList(ArrayList potList) {
		this.potList = potList;
	}

	public ArrayList getHeading() {
		return heading;
	}

	public void setHeading(ArrayList heading) {
		this.heading = heading;
	}

	public String getTermsofshipment() {
		return termsofshipment;
	}

	public void setTermsofshipment(String termsofshipment) {
		this.termsofshipment = termsofshipment;
	}

	public ArrayList getPartnerList() {
		return partnerList;
	}

	public void setPartnerList(ArrayList partnerList) {
		this.partnerList = partnerList;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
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

	public String getDataOfIssues1() {
		return dataOfIssues1;
	}

	public void setDataOfIssues1(String dataOfIssues1) {
		this.dataOfIssues1 = dataOfIssues1;
	}

	public String getValidFrom1() {
		return validFrom1;
	}

	public void setValidFrom1(String validFrom1) {
		this.validFrom1 = validFrom1;
	}

	public String getValidTo1() {
		return validTo1;
	}

	public void setValidTo1(String validTo1) {
		this.validTo1 = validTo1;
	}
 


}
