package com.feedertech.salesmktg.stackusage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "stack_usage", formCode = "F0376")
public class StackUsageBean {
	private ArrayList charges;
	private String stackflag;
	public String getStackflag() {
		return stackflag;
	}

	public void setStackflag(String stackflag) {
		this.stackflag = stackflag;
	}

	private String dischargeDt;
	private String fromDate;
	private String toDate;
	private String customer;
	private BigDecimal quantity;
	private String stackUsageId;
	private String createdDate;
	private String createdBy;
	private String modifiedDate;
	private String modifiedBy;
	private String id;
	private String text;
	private boolean isEdit;
	private String vesselname;
	private String exvoyage;
	private int d20;
	private int d40;
	private int d45;
	private int m20;
	private int m40;
	private int m45;
	private int r20;
	private int r40;
	private int ri20;
	private int ri40;
	private int imco20;
	private int imco40;
	private int oog20;
	private int oog40;
	private String containerNo;
	private String checkdigit;
	private String designation;
	private String originport;
	private String loadport;
	private String disport;
	private String oog;
	private String imco;
	private String unno;
	private int imco5120;
	private int imco5140;
	private String stackInvoice;
	private String filename;

	private String pol;

	private String pod;

	private String type;

	private String voyage;
	private String stackclose;
	private boolean select;
	private String currvoyage;
	private String currrotation;
	private String shipmentterms;
	private String rotationNo;
	private String loadrotationno;
	private String payerName;
	private String approval;
	private List<StackUsageBean> list;
	private List<StackUsageBean> containerlist;
	private String stackusg_type;
	

	public List<StackUsageBean> getContainerlist() {
		return containerlist;
	}

	public void setContainerlist(List<StackUsageBean> containerlist) {
		this.containerlist = containerlist;
	}

	private String invoiceno;
	private String sailingdt;
	private String payer;
	private String requestforApproval;
	private List<StackUsageBean> containerdtl;
	private String movecontainerNo;
	private String moverotation;
	private String moveactivityType;
	private String movereason;
	private String disLoadId;
	private String stackCaId;
	private String caNo;
	private String status;
	private String requestedBy;
	private String requestedDt;
	private String approvedBy;
	private String approvedDt;
	private String rejectedBy;
	private String rejectedDt;
	private String reason;
	private String caFlag;
	private String apprreason;
	private String billtype;
	private String remarkspop;
	private String gauge;
	private String pot1;
	private String pot2;
	
	@AuditLoggable(fieldName = "customer", displayName = "Customer")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	@AuditLoggable(fieldName = "voyage_name", displayName = "Next-Voyage")
	public String getNextvoyage() {
		return nextvoyage;
	}

	public void setNextvoyage(String nextvoyage) {
		this.nextvoyage = nextvoyage;
	}

	private String mlo;
	private String nextvoyage;

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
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

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getStackUsageId() {
		return stackUsageId;
	}

	public void setStackUsageId(String stackUsageId) {
		this.stackUsageId = stackUsageId;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getVesselname() {
		return vesselname;
	}

	public void setVesselname(String vesselname) {
		this.vesselname = vesselname;
	}

	@AuditLoggable(fieldName = "ex_voyage_name", displayName = "Ex-Voyage")
	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	@AuditLoggable(fieldName = "d20", displayName = "D20")
	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	@AuditLoggable(fieldName = "d40", displayName = "D40")
	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	@AuditLoggable(fieldName = "d45", displayName = "D45")
	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	@AuditLoggable(fieldName = "m20", displayName = "M20")
	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	@AuditLoggable(fieldName = "m40", displayName = "M40")
	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	@AuditLoggable(fieldName = "m45", displayName = "M45")
	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	@AuditLoggable(fieldName = "r20", displayName = "R20")
	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	@AuditLoggable(fieldName = "r40", displayName = "R40")
	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	@AuditLoggable(fieldName = "ri20", displayName = "RI20")
	public int getRi20() {
		return ri20;
	}

	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	@AuditLoggable(fieldName = "ri40", displayName = "RI40")
	public int getRi40() {
		return ri40;
	}

	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	@AuditLoggable(fieldName = "imco_20", displayName = "IMCO20")
	public int getImco20() {
		return imco20;
	}

	public void setImco20(int imco20) {
		this.imco20 = imco20;
	}

	@AuditLoggable(fieldName = "imco_40", displayName = "IMCO40")
	public int getImco40() {
		return imco40;
	}

	public void setImco40(int imco40) {
		this.imco40 = imco40;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getCheckdigit() {
		return checkdigit;
	}

	public void setCheckdigit(String checkdigit) {
		this.checkdigit = checkdigit;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getOriginport() {
		return originport;
	}

	public void setOriginport(String originport) {
		this.originport = originport;
	}

	public String getLoadport() {
		return loadport;
	}

	public void setLoadport(String loadport) {
		this.loadport = loadport;
	}

	public String getDisport() {
		return disport;
	}

	public void setDisport(String disport) {
		this.disport = disport;
	}

	public String getOog() {
		return oog;
	}

	public void setOog(String oog) {
		this.oog = oog;
	}

	public String getImco() {
		return imco;
	}

	public void setImco(String imco) {
		this.imco = imco;
	}

	public String getUnno() {
		return unno;
	}

	public void setUnno(String unno) {
		this.unno = unno;
	}

	@AuditLoggable(fieldName = "oog20", displayName = "OOG20")
	public int getOog20() {
		return oog20;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	@AuditLoggable(fieldName = "oog40", displayName = "OOG40")
	public int getOog40() {
		return oog40;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	@AuditLoggable(fieldName = "imco_40", displayName = "IMCO40")
	public int getImco5120() {
		return imco5120;
	}

	public void setImco5120(int imco5120) {
		this.imco5120 = imco5120;
	}

	public int getImco5140() {
		return imco5140;
	}

	public void setImco5140(int imco5140) {
		this.imco5140 = imco5140;
	}

	public String getStackInvoice() {
		return stackInvoice;
	}

	public void setStackInvoice(String stackInvoice) {
		this.stackInvoice = stackInvoice;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getDischargeDt() {
		return dischargeDt;
	}

	public void setDischargeDt(String dischargeDt) {
		this.dischargeDt = dischargeDt;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getStackclose() {
		return stackclose;
	}

	public void setStackclose(String stackclose) {
		this.stackclose = stackclose;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public String getCurrvoyage() {
		return currvoyage;
	}

	public void setCurrvoyage(String currvoyage) {
		this.currvoyage = currvoyage;
	}

	public String getCurrrotation() {
		return currrotation;
	}

	public void setCurrrotation(String currrotation) {
		this.currrotation = currrotation;
	}

	public String getShipmentterms() {
		return shipmentterms;
	}

	public void setShipmentterms(String shipmentterms) {
		this.shipmentterms = shipmentterms;
	}

	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public String getLoadrotationno() {
		return loadrotationno;
	}

	public void setLoadrotationno(String loadrotationno) {
		this.loadrotationno = loadrotationno;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getApproval() {
		return approval;
	}

	public void setApproval(String approval) {
		this.approval = approval;
	}

	public List<StackUsageBean> getList() {
		return list;
	}

	public void setList(List<StackUsageBean> list) {
		this.list = list;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

	public String getSailingdt() {
		return sailingdt;
	}

	public void setSailingdt(String sailingdt) {
		this.sailingdt = sailingdt;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public ArrayList getCharges() {
		return charges;
	}

	public void setCharges(ArrayList charges) {
		this.charges = charges;
	}

	public List<StackUsageBean> getContainerdtl() {
		return containerdtl;
	}

	public void setContainerdtl(List<StackUsageBean> containerdtl) {
		this.containerdtl = containerdtl;
	}

	public String getRequestforApproval() {
		return requestforApproval;
	}

	public void setRequestforApproval(String requestforApproval) {
		this.requestforApproval = requestforApproval;
	}

	public String getMovecontainerNo() {
		return movecontainerNo;
	}

	public void setMovecontainerNo(String movecontainerNo) {
		this.movecontainerNo = movecontainerNo;
	}

	public String getMoverotation() {
		return moverotation;
	}

	public void setMoverotation(String moverotation) {
		this.moverotation = moverotation;
	}

	public String getMoveactivityType() {
		return moveactivityType;
	}

	public void setMoveactivityType(String moveactivityType) {
		this.moveactivityType = moveactivityType;
	}

	public String getMovereason() {
		return movereason;
	}

	public void setMovereason(String movereason) {
		this.movereason = movereason;
	}

	public String getDisLoadId() {
		return disLoadId;
	}

	public void setDisLoadId(String disLoadId) {
		this.disLoadId = disLoadId;
	}

	public String getCaNo() {
		return caNo;
	}

	public void setCaNo(String caNo) {
		this.caNo = caNo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRequestedBy() {
		return requestedBy;
	}

	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getRequestedDt() {
		return requestedDt;
	}

	public void setRequestedDt(String requestedDt) {
		this.requestedDt = requestedDt;
	}

	public String getApprovedDt() {
		return approvedDt;
	}

	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}

	public String getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public String getRejectedDt() {
		return rejectedDt;
	}

	public void setRejectedDt(String rejectedDt) {
		this.rejectedDt = rejectedDt;
	}

	public String getStackCaId() {
		return stackCaId;
	}

	public void setStackCaId(String stackCaId) {
		this.stackCaId = stackCaId;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getCaFlag() {
		return caFlag;
	}

	public void setCaFlag(String caFlag) {
		this.caFlag = caFlag;
	}

	public String getApprreason() {
		return apprreason;
	}

	public void setApprreason(String apprreason) {
		this.apprreason = apprreason;
	}

	public String getBilltype() {
		return billtype;
	}

	public void setBilltype(String billtype) {
		this.billtype = billtype;
	}

	public String getRemarkspop() {
		return remarkspop;
	}

	public void setRemarkspop(String remarkspop) {
		this.remarkspop = remarkspop;
	}

	public String getGauge() {
		return gauge;
	}

	public void setGauge(String gauge) {
		this.gauge = gauge;
	}

	public String getStackusg_type() {
		return stackusg_type;
	}

	public void setStackusg_type(String stackusg_type) {
		this.stackusg_type = stackusg_type;
	}

	public String getPot1() {
		return pot1;
	}

	public void setPot1(String pot1) {
		this.pot1 = pot1;
	}

	public String getPot2() {
		return pot2;
	}

	public void setPot2(String pot2) {
		this.pot2 = pot2;
	}

	
	
}
