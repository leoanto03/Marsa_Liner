package com.feedertech.operations.opsreports.onhire;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;


@AuditLoggableType(tableName = "ON_HIRE", formCode = "F0099")
public class OnHireBean {
	private String onHireId;
	private String voyageId;
	private String portId;
	private int portSeq;
	private String fromPort;
	private int fromPortSeq;
	private String toPort;
	private String onHireFrom;
	private String onHireTo;
	private String reasonOnHire;
	private String totalOnHire;
	private double bunkerHireFromFo;
	private double bunkerHireFromDo;
	private double bunkerOnHireFromFo;
	private double bunkerOnHireFromDo;
	private String companyWise;
	private String vesselName;
	private String vesselCode;
	private String vesselFlag;
	private String sectorName;
	private double bunkerOnHireFromQty;
	private double bunkerOnHireDoQty;
	private double redeilveryFoQty;
	private double redeilveryDoQty;
	
	private double lsfoQty;
	private double lsfoRate;
	private double lsmgoQty;
	private double lsmgoRate;
	private boolean otherPort;
	
	
	@AuditLoggable(fieldName = "OtherPort", displayName = "OtherPort")
	public boolean isOtherPort() {
		return otherPort;
	}

	public void setOtherPort(boolean otherPort) {
		this.otherPort = otherPort;
	}

	@AuditLoggable(fieldName = "LsfoQty", displayName = "LsfoQty")
	public double getLsfoQty() {
		return lsfoQty;
	}

	public void setLsfoQty(double lsfoQty) {
		this.lsfoQty = lsfoQty;
	}

	public double getLsfoRate() {
		return lsfoRate;
	}

	public void setLsfoRate(double lsfoRate) {
		this.lsfoRate = lsfoRate;
	}

	@AuditLoggable(fieldName = "LsmgoQty", displayName = "LsmgoQty")
	public double getLsmgoQty() {
		return lsmgoQty;
	}

	public void setLsmgoQty(double lsmgoQty) {
		this.lsmgoQty = lsmgoQty;
	}

	@AuditLoggable(fieldName = "LsmgoRate", displayName = "LsmgoRate")
	public double getLsmgoRate() {
		return lsmgoRate;
	}

	public void setLsmgoRate(double lsmgoRate) {
		this.lsmgoRate = lsmgoRate;
	}

	@AuditLoggable(fieldName = "HsfoQty", displayName = "HsfoQty")
	public double getHsfoQty() {
		return hsfoQty;
	}

	public void setHsfoQty(double hsfoQty) {
		this.hsfoQty = hsfoQty;
	}

	@AuditLoggable(fieldName = "HsfoRate", displayName = "HsfoRate")
	public double getHsfoRate() {
		return hsfoRate;
	}

	public void setHsfoRate(double hsfoRate) {
		this.hsfoRate = hsfoRate;
	}

	@AuditLoggable(fieldName = "VlsfoQty", displayName = "VlsfoQty")
	public double getVlsfoQty() {
		return vlsfoQty;
	}

	public void setVlsfoQty(double vlsfoQty) {
		this.vlsfoQty = vlsfoQty;
	}
	
	@AuditLoggable(fieldName = "VlsfoRate", displayName = "VlsfoRate")
	public double getVlsfoRate() {
		return vlsfoRate;
	}

	public void setVlsfoRate(double vlsfoRate) {
		this.vlsfoRate = vlsfoRate;
	}

	private double hsfoQty;
	private double hsfoRate;
	private double vlsfoQty;
	private double vlsfoRate;
	
	@AuditLoggable(fieldName = "OnHireId", displayName = "OnHireId")
	public String getOnHireId() {
		return onHireId;
	}

	public void setOnHireId(String onHireId) {
		this.onHireId = onHireId;
	}
	
	@AuditLoggable(fieldName = "VoyageId", displayName = "VoyageId")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	
	@AuditLoggable(fieldName = "PortId", displayName = "PortId")
	public String getPortId() {
		return portId;
	}

	public void setPortId(String portId) {
		this.portId = portId;
	}

	@AuditLoggable(fieldName = "PortSeq", displayName = "PortSeq")
	public int getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(int portSeq) {
		this.portSeq = portSeq;
	}

	public String getFromPort() {
		return fromPort;
	}

	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}

	public int getFromPortSeq() {
		return fromPortSeq;
	}

	public void setFromPortSeq(int fromPortSeq) {
		this.fromPortSeq = fromPortSeq;
	}

	public String getToPort() {
		return toPort;
	}

	public void setToPort(String toPort) {
		this.toPort = toPort;
	}

	public String getOnHireFrom() {
		return onHireFrom;
	}

	public void setOnHireFrom(String onHireFrom) {
		this.onHireFrom = onHireFrom;
	}

	public String getOnHireTo() {
		return onHireTo;
	}

	public void setOnHireTo(String onHireTo) {
		this.onHireTo = onHireTo;
	}

	@AuditLoggable(fieldName = "ReasonOnHire", displayName = "ReasonOnHire")
	public String getReasonOnHire() {
		return reasonOnHire;
	}

	public void setReasonOnHire(String reasonOnHire) {
		this.reasonOnHire = reasonOnHire;
	}

	public String getTotalOnHire() {
		return totalOnHire;
	}

	public void setTotalOnHire(String totalOnHire) {
		this.totalOnHire = totalOnHire;
	}

	@AuditLoggable(fieldName = "BunkerHireFromFo", displayName = "BunkerHireFromFo")
	public double getBunkerHireFromFo() {
		return bunkerHireFromFo;
	}

	public void setBunkerHireFromFo(double bunkerHireFromFo) {
		this.bunkerHireFromFo = bunkerHireFromFo;
	}

	@AuditLoggable(fieldName = "BunkerHireFromDo", displayName = "BunkerHireFromDo")
	public double getBunkerHireFromDo() {
		return bunkerHireFromDo;
	}

	public void setBunkerHireFromDo(double bunkerHireFromDo) {
		this.bunkerHireFromDo = bunkerHireFromDo;
	}

	@AuditLoggable(fieldName = "BunkerOnHireFromFo", displayName = "BunkerOnHireFromFo")
	public double getBunkerOnHireFromFo() {
		return bunkerOnHireFromFo;
	}

	public void setBunkerOnHireFromFo(double bunkerOnHireFromFo) {
		this.bunkerOnHireFromFo = bunkerOnHireFromFo;
	}

	@AuditLoggable(fieldName = "BunkerOnHireFromDo", displayName = "BunkerOnHireFromDo")
	public double getBunkerOnHireFromDo() {
		return bunkerOnHireFromDo;
	}

	public void setBunkerOnHireFromDo(double bunkerOnHireFromDo) {
		this.bunkerOnHireFromDo = bunkerOnHireFromDo;
	}

	public String getCompanyWise() {
		return companyWise;
	}

	public void setCompanyWise(String companyWise) {
		this.companyWise = companyWise;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselFlag() {
		return vesselFlag;
	}

	public void setVesselFlag(String vesselFlag) {
		this.vesselFlag = vesselFlag;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	@AuditLoggable(fieldName = "BunkerOnHireFromQty", displayName = "BunkerOnHireFromQty")
	public double getBunkerOnHireFromQty() {
		return bunkerOnHireFromQty;
	}

	public void setBunkerOnHireFromQty(double bunkerOnHireFromQty) {
		this.bunkerOnHireFromQty = bunkerOnHireFromQty;
	}

	@AuditLoggable(fieldName = "BunkerOnHireDoQty", displayName = "BunkerOnHireDoQty")
	public double getBunkerOnHireDoQty() {
		return bunkerOnHireDoQty;
	}

	public void setBunkerOnHireDoQty(double bunkerOnHireDoQty) {
		this.bunkerOnHireDoQty = bunkerOnHireDoQty;
	}

	@AuditLoggable(fieldName = "RedeilveryFoQty", displayName = "RedeilveryFoQty")
	public double getRedeilveryFoQty() {
		return redeilveryFoQty;
	}

	public void setRedeilveryFoQty(double redeilveryFoQty) {
		this.redeilveryFoQty = redeilveryFoQty;
	}

	@AuditLoggable(fieldName = "RedeilveryDoQty", displayName = "RedeilveryDoQty")
	public double getRedeilveryDoQty() {
		return redeilveryDoQty;
	}

	public void setRedeilveryDoQty(double redeilveryDoQty) {
		this.redeilveryDoQty = redeilveryDoQty;
	}

}
