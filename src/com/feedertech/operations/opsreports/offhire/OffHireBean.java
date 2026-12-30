package com.feedertech.operations.opsreports.offhire;

import java.math.BigInteger;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;


@AuditLoggableType(tableName = "OFF_HIRE", formCode = "F0097")
public class OffHireBean {

	private String offHireId;
	private String voyageId;
	private String portId;
	private BigInteger portSeq;
	private BigInteger fromPortSeq;
	private String fromPort;
	private String toPort;
	private String offHireFrom;
	private String offHireTo;
	private String offHireFrom1;
	private String offHireTo1;
	private String reasonOffHire;
	private String totalOffHire;
	private String vesselName;

	private String companyWise;
	private String vesselCode;
	private String vesselFlag;
	private boolean edit;
	private String totalConsumptionFo;
	private String totalConsumptionDo;
	
	private String totalConsumptionLsfo;
	private String totalConsumptionHsfo;
	
	private String totalConsumptionLsmgo;
	private String totalConsumptionVlsfo;
	
	private String totalOffHireAmnt ="0.0";
	private String charterHireRate;
	private String bunkerGoRate;
	private String bunkerFoRate;
	private String bunkerAmntFo;
	private String bunkerAmntDo;
	
	private String bunkerHsfoRate;
	private String bunkerLsfoRate;
	private String bunkerAmntLsfo;
	private String bunkerAmntHsfo;
	
	
	private String bunkerVlsfoRate;
	private String bunkerLsmgoRate;
	private String bunkerAmntLsmgo;
	private String bunkerAmntVlsfo;
	
	private String offHireAmnt;
	private String sectorName;
	private Double slno;
	//values
	

	private Double bunkerOffHireFromFo;
	private Double bunkerOffHireFromDo;
	private Double bunkerRecordFromFo;
	private Double bunkerRecordFromDo;
	private Double bunkerOnHireFromFo;
	private Double bunkerOnHireFromDo;
	private Double bunkerOffHireFromFoRate;
	private Double bunkerOffHireFromDoRate;
	private Double bunkerRecordFromFoRate;
	private Double bunkerRecordFromDoRate;
	private Double bunkerOnHireFromFoRate;
	private Double bunkerOnHireFromDoRate;
	
	private Double bunkerOffHireFromLsfo;
	private Double bunkerOffHireFromHsfo;
	private Double bunkerRecordFromLsfo;
	private Double bunkerRecordFromHsfo;
	private Double bunkerOnHireFromLsfo;
	private Double bunkerOnHireFromHsfo;
	private Double bunkerOffHireFromLsfoRate;
	private Double bunkerOffHireFromHsfoRate;
	private Double bunkerRecordFromLsfoRate;
	private Double bunkerRecordFromHsfoRate;
	private Double bunkerOnHireFromLsfoRate;
	private Double bunkerOnHireFromHsfoRate;
	
	
	private Double bunkerOffHireFromLsmgo;
	private Double bunkerOffHireFromVlsfo;
	private Double bunkerRecordFromLsmgo;
	private Double bunkerRecordFromVlsfo;
	private Double bunkerOnHireFromLsmgo;
	private Double bunkerOnHireFromVlsfo;
	private Double bunkerOffHireFromLsmgoRate;
	private Double bunkerOffHireFromVlsfoRate;
	private Double bunkerRecordFromLsmgoRate;
	private Double bunkerRecordFromVlsfoRate;
	private Double bunkerOnHireFromLsmgoRate;
	private Double bunkerOnHireFromVlsfoRate;
	
	private Double  dlsopFo ;
	private Double dlsopGo ;
	
	private Double  dlsopLsfo ;
	private Double dlsopHsfo ;
	
	private Double  dlsopLsmgo ;
	private Double dlsopVlsfo ;
	
	private String dlsopTime;
	private String uploadPhoto;
	private String uploadOffhirePath;
	private String vesselreturned;
	
	private Double miscCost;
	private Double bunkerClaim;
	
	private Double bunkerMgoVlsfoClaim;
	
	
	private String totCharterOffHire;	
	private String totOffHireAmt;
	
	private Double totalOffHireOPS;
	private Double consumptionOps;
	
	private Double charter_hire_amount;
	private Double fullcharter_hire_amt;
	private Double bunkerConAmtForate;
	private Double bunkerConAmtDorate;
	private Double bunkerConAmtVLSFOrate;
	private Double bunkerConAmtLSMGOrate;
	private Double TotalOffHireAmount;
	
	
	

	public Double getCharter_hire_amount() {
		return charter_hire_amount;
	}

	public void setCharter_hire_amount(Double charter_hire_amount) {
		this.charter_hire_amount = charter_hire_amount;
	}

	public Double getFullcharter_hire_amt() {
		return fullcharter_hire_amt;
	}

	public void setFullcharter_hire_amt(Double fullcharter_hire_amt) {
		this.fullcharter_hire_amt = fullcharter_hire_amt;
	}

	public Double getBunkerConAmtForate() {
		return bunkerConAmtForate;
	}

	public void setBunkerConAmtForate(Double bunkerConAmtForate) {
		this.bunkerConAmtForate = bunkerConAmtForate;
	}

	public Double getBunkerConAmtDorate() {
		return bunkerConAmtDorate;
	}

	public void setBunkerConAmtDorate(Double bunkerConAmtDorate) {
		this.bunkerConAmtDorate = bunkerConAmtDorate;
	}

	public Double getBunkerConAmtVLSFOrate() {
		return bunkerConAmtVLSFOrate;
	}

	public void setBunkerConAmtVLSFOrate(Double bunkerConAmtVLSFOrate) {
		this.bunkerConAmtVLSFOrate = bunkerConAmtVLSFOrate;
	}

	public Double getBunkerConAmtLSMGOrate() {
		return bunkerConAmtLSMGOrate;
	}

	public void setBunkerConAmtLSMGOrate(Double bunkerConAmtLSMGOrate) {
		this.bunkerConAmtLSMGOrate = bunkerConAmtLSMGOrate;
	}

	public Double getTotalOffHireAmount() {
		return TotalOffHireAmount;
	}

	public void setTotalOffHireAmount(Double totalOffHireAmount) {
		TotalOffHireAmount = totalOffHireAmount;
	}

	private String offHireID;
	private String filename;
	private String filepath;
	private List<OffHireBean> files;
	
	
	public List<OffHireBean> getFiles() {
		return files;
	}

	public void setFiles(List<OffHireBean> files) {
		this.files = files;
	}

	public String getOffHireID() {
		return offHireID;
	}

	public void setOffHireID(String offHireID) {
		this.offHireID = offHireID;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	@AuditLoggable(fieldName = "upload_off_hire_file", displayName = "Off Hire Files")
	public String getUploadOffhirePath() {
		return uploadOffhirePath;
	}

	public void setUploadOffhirePath(String uploadOffhirePath) {
		this.uploadOffhirePath = uploadOffhirePath;
	}

	@AuditLoggable(fieldName = "bunker_claim", displayName = "bunkerClaim")
	public Double getBunkerClaim() {
		return bunkerClaim;
	}

	public void setBunkerClaim(Double bunkerClaim) {
		this.bunkerClaim = bunkerClaim;
	}

	@AuditLoggable(fieldName = "ROB_DLLSOB_FO", displayName = "DLSOP FO")
	public Double getDlsopFo() {
		return dlsopFo;
	}
	
	public void setDlsopFo(Double dlsopFo) {
		this.dlsopFo = dlsopFo;
	}

	@AuditLoggable(fieldName = "ROB_DLLSOB_GO", displayName = "DLSOP GO")
	public Double getDlsopGo() {
		return dlsopGo;
	}

	public void setDlsopGo(Double dlsopGo) {
		this.dlsopGo = dlsopGo;
	}
	
//
	
	@AuditLoggable(fieldName = "ROB_DLLSOB_LSFO", displayName = "DLSOP LSFO")
	public Double getDlsopLsfo() {
		return dlsopLsfo;
	}
	
	public void setDlsopLsfo(Double dlsopLsfo) {
		this.dlsopLsfo = dlsopLsfo;
	}

	@AuditLoggable(fieldName = "ROB_DLLSOB_HSFO", displayName = "DLSOP HSFO")
	public Double getDlsopHsfo() {
		return dlsopHsfo;
	}

	public void setDlsopHsfo(Double dlsopHsfo) {
		this.dlsopHsfo = dlsopHsfo;
	}
	
	@AuditLoggable(fieldName = "dlosb_time", displayName = "DLSOP TIME")
	public String getDlsopTime() {
		return dlsopTime;
	}

	// vlsfo
	
	@AuditLoggable(fieldName = "ROB_DLLSOB_LSMGO", displayName = "DLSOP LSMGO")
	public Double getDlsopLsmgo() {
		return dlsopLsmgo;
	}
	
	public void setDlsopLsmgo(Double dlsopLsmgo) {
		this.dlsopLsmgo = dlsopLsmgo;
	}

	@AuditLoggable(fieldName = "ROB_DLLSOB_VLSFO", displayName = "DLSOP VLSFO")
	public Double getDlsopVlsfo() {
		return dlsopVlsfo;
	}

	public void setDlsopVlsfo(Double dlsopVlsfo) {
		this.dlsopVlsfo = dlsopVlsfo;
	}
	
	
	
	public void setDlsopTime(String dlsopTime) {
		this.dlsopTime = dlsopTime;
	}

	@AuditLoggable(fieldName = "upload_survey", displayName = "Upload Photo")
	public String getUploadPhoto() {
		return uploadPhoto;
	}

	public void setUploadPhoto(String uploadPhoto) {
		this.uploadPhoto = uploadPhoto;
	}


	@AuditLoggable(fieldName = "FROM_FO", displayName = "Bunker Offhire From Fo")
	public Double getBunkerOffHireFromFo() {
		return bunkerOffHireFromFo;
	}

	public void setBunkerOffHireFromFo(Double bunkerOffHireFromFo) {
		this.bunkerOffHireFromFo = bunkerOffHireFromFo;
	}
	@AuditLoggable(fieldName = "FROM_DO", displayName = "Bunker Offhire From Do")
	public Double getBunkerOffHireFromDo() {
		return bunkerOffHireFromDo;
	}

	public void setBunkerOffHireFromDo(Double bunkerOffHireFromDo) {
		this.bunkerOffHireFromDo = bunkerOffHireFromDo;
	}
	@AuditLoggable(fieldName = "RECD_FO", displayName = "Bunker Record From Fo")
	public Double getBunkerRecordFromFo() {
		return bunkerRecordFromFo;
	}

	public void setBunkerRecordFromFo(Double bunkerRecordFromFo) {
		this.bunkerRecordFromFo = bunkerRecordFromFo;
	}
	@AuditLoggable(fieldName = "RECD_DO", displayName = "Bunker Record From Do")
	public Double getBunkerRecordFromDo() {
		return bunkerRecordFromDo;
	}

	public void setBunkerRecordFromDo(Double bunkerRecordFromDo) {
		this.bunkerRecordFromDo = bunkerRecordFromDo;
	}
	@AuditLoggable(fieldName = "TO_FO", displayName = "Bunker OnHire FRom Fo")
	public Double getBunkerOnHireFromFo() {
		return bunkerOnHireFromFo;
	}

	public void setBunkerOnHireFromFo(Double bunkerOnHireFromFo) {
		this.bunkerOnHireFromFo = bunkerOnHireFromFo;
	}
	@AuditLoggable(fieldName = "TO_DO", displayName = "Bunker OnHire From Do")
	public Double getBunkerOnHireFromDo() {
		return bunkerOnHireFromDo;
	}

	public void setBunkerOnHireFromDo(Double bunkerOnHireFromDo) {
		this.bunkerOnHireFromDo = bunkerOnHireFromDo;
	}
	@AuditLoggable(fieldName = "from_fo_rate", displayName = "Bunker OffHire FromFoRate")
	public Double getBunkerOffHireFromFoRate() {
		return bunkerOffHireFromFoRate;
	}

	public void setBunkerOffHireFromFoRate(Double bunkerOffHireFromFoRate) {
		this.bunkerOffHireFromFoRate = bunkerOffHireFromFoRate;
	}
	@AuditLoggable(fieldName = "from_to_rate", displayName = "Bunker OffHire From DoRate")
	public Double getBunkerOffHireFromDoRate() {
		return bunkerOffHireFromDoRate;
	}

	public void setBunkerOffHireFromDoRate(Double bunkerOffHireFromDoRate) {
		this.bunkerOffHireFromDoRate = bunkerOffHireFromDoRate;
	}
	@AuditLoggable(fieldName = "RECD_FO_rate", displayName = "Bunker RecordFromFoRate")
	public Double getBunkerRecordFromFoRate() {
		return bunkerRecordFromFoRate;
	}

	public void setBunkerRecordFromFoRate(Double bunkerRecordFromFoRate) {
		this.bunkerRecordFromFoRate = bunkerRecordFromFoRate;
	}
	@AuditLoggable(fieldName = "RECD_TO_rate", displayName = "Bunker RecordFromDoRate")
	public Double getBunkerRecordFromDoRate() {
		return bunkerRecordFromDoRate;
	}

	public void setBunkerRecordFromDoRate(Double bunkerRecordFromDoRate) {
		this.bunkerRecordFromDoRate = bunkerRecordFromDoRate;
	}
	@AuditLoggable(fieldName = "TO_FO_rate", displayName = "Bunker OnHire FromFoRate")
	public Double getBunkerOnHireFromFoRate() {
		return bunkerOnHireFromFoRate;
	}

	public void setBunkerOnHireFromFoRate(Double bunkerOnHireFromFoRate) {
		this.bunkerOnHireFromFoRate = bunkerOnHireFromFoRate;
	}
	@AuditLoggable(fieldName = "TO_DO_rate", displayName = "Bunker OnHire FromDoRate")
	public Double getBunkerOnHireFromDoRate() {
		return bunkerOnHireFromDoRate;
	}
	public void setBunkerOnHireFromDoRate(Double bunkerOnHireFromDoRate) {
		this.bunkerOnHireFromDoRate = bunkerOnHireFromDoRate;
	}
	
	//
	
	@AuditLoggable(fieldName = "FROM_LSFO", displayName = "Bunker Offhire From Lsfo")
	public Double getBunkerOffHireFromLsfo() {
		return bunkerOffHireFromLsfo;
	}

	public void setBunkerOffHireFromLsfo(Double bunkerOffHireFromLsfo) {
		this.bunkerOffHireFromLsfo = bunkerOffHireFromLsfo;
	}
	@AuditLoggable(fieldName = "FROM_HSFO", displayName = "Bunker Offhire From HSFO")
	public Double getBunkerOffHireFromHsfo() {
		return bunkerOffHireFromHsfo;
	}

	public void setBunkerOffHireFromHsfo(Double bunkerOffHireFromHsfo) {
		this.bunkerOffHireFromHsfo = bunkerOffHireFromHsfo;
	}
	@AuditLoggable(fieldName = "RECD_LSFO", displayName = "Bunker Record From Lsfo")
	public Double getBunkerRecordFromLsfo() {
		return bunkerRecordFromLsfo;
	}

	public void setBunkerRecordFromLsfo(Double bunkerRecordFromLsfo) {
		this.bunkerRecordFromLsfo = bunkerRecordFromLsfo;
	}
	@AuditLoggable(fieldName = "RECD_HSFO", displayName = "Bunker Record From Hsfo")
	public Double getBunkerRecordFromHsfo() {
		return bunkerRecordFromHsfo;
	}

	public void setBunkerRecordFromHsfo(Double bunkerRecordFromHsfo) {
		this.bunkerRecordFromHsfo = bunkerRecordFromHsfo;
	}
	@AuditLoggable(fieldName = "TO_LSFO", displayName = "Bunker OnHire FRom Lsfo")
	public Double getBunkerOnHireFromLsfo() {
		return bunkerOnHireFromLsfo;
	}

	public void setBunkerOnHireFromLsfo(Double bunkerOnHireFromLsfo) {
		this.bunkerOnHireFromLsfo = bunkerOnHireFromLsfo;
	}
	@AuditLoggable(fieldName = "TO_HSFO", displayName = "Bunker OnHire From Hsfo")
	public Double getBunkerOnHireFromHsfo() {
		return bunkerOnHireFromHsfo;
	}

	public void setBunkerOnHireFromHsfo(Double bunkerOnHireFromHsfo) {
		this.bunkerOnHireFromHsfo = bunkerOnHireFromHsfo;
	}
	@AuditLoggable(fieldName = "from_lsfo_rate", displayName = "Bunker OffHire FromLsfoRate")
	public Double getBunkerOffHireFromLsfoRate() {
		return bunkerOffHireFromLsfoRate;
	}

	public void setBunkerOffHireFromLsfoRate(Double bunkerOffHireFromLsfoRate) {
		this.bunkerOffHireFromLsfoRate = bunkerOffHireFromLsfoRate;
	}
	@AuditLoggable(fieldName = "from_hsfo_rate", displayName = "Bunker OffHire From HsfoRate")
	public Double getBunkerOffHireFromHsfoRate() {
		return bunkerOffHireFromHsfoRate;
	}

	public void setBunkerOffHireFromHsfoRate(Double bunkerOffHireFromHsfoRate) {
		this.bunkerOffHireFromHsfoRate = bunkerOffHireFromHsfoRate;
	}
	@AuditLoggable(fieldName = "RECD_LSFO_rate", displayName = "Bunker RecordFromLsfoRate")
	public Double getBunkerRecordFromLsfoRate() {
		return bunkerRecordFromLsfoRate;
	}

	public void setBunkerRecordFromLsfoRate(Double bunkerRecordFromLsfoRate) {
		this.bunkerRecordFromLsfoRate = bunkerRecordFromLsfoRate;
	}
	@AuditLoggable(fieldName = "RECD_HSFO_rate", displayName = "Bunker RecordFromHsfoRate")
	public Double getBunkerRecordFromHsfoRate() {
		return bunkerRecordFromHsfoRate;
	}

	public void setBunkerRecordFromHsfoRate(Double bunkerRecordFromHsfoRate) {
		this.bunkerRecordFromHsfoRate = bunkerRecordFromHsfoRate;
	}
	@AuditLoggable(fieldName = "TO_LSFO_rate", displayName = "Bunker OnHire FromLsfoRate")
	public Double getBunkerOnHireFromLsfoRate() {
		return bunkerOnHireFromLsfoRate;
	}

	public void setBunkerOnHireFromLsfoRate(Double bunkerOnHireFromLsfoRate) {
		this.bunkerOnHireFromLsfoRate = bunkerOnHireFromLsfoRate;
	}
	@AuditLoggable(fieldName = "TO_HSFO_rate", displayName = "Bunker OnHire FromHsfoRate")
	public Double getBunkerOnHireFromHsfoRate() {
		return bunkerOnHireFromHsfoRate;
	}
	public void setBunkerOnHireFromHsfoRate(Double bunkerOnHireFromHsfoRate) {
		this.bunkerOnHireFromHsfoRate = bunkerOnHireFromHsfoRate;
	}
	
	
	@AuditLoggable(fieldName = "FROM_LSMGO", displayName = "Bunker Offhire From Lsmgo")
	public Double getBunkerOffHireFromLsmgo() {
		return bunkerOffHireFromLsmgo;
	}

	public void setBunkerOffHireFromLsmgo(Double bunkerOffHireFromLsmgo) {
		this.bunkerOffHireFromLsmgo = bunkerOffHireFromLsmgo;
	}
	@AuditLoggable(fieldName = "FROM_VLSFO", displayName = "Bunker Offhire From VLSFO")
	public Double getBunkerOffHireFromVlsfo() {
		return bunkerOffHireFromVlsfo;
	}

	public void setBunkerOffHireFromVlsfo(Double bunkerOffHireFromVlsfo) {
		this.bunkerOffHireFromVlsfo = bunkerOffHireFromVlsfo;
	}
	@AuditLoggable(fieldName = "RECD_LSMGO", displayName = "Bunker Record From Lsmgo")
	public Double getBunkerRecordFromLsmgo() {
		return bunkerRecordFromLsmgo;
	}

	public void setBunkerRecordFromLsmgo(Double bunkerRecordFromLsmgo) {
		this.bunkerRecordFromLsmgo = bunkerRecordFromLsmgo;
	}
	@AuditLoggable(fieldName = "RECD_VLSFO", displayName = "Bunker Record From Vlsfo")
	public Double getBunkerRecordFromVlsfo() {
		return bunkerRecordFromVlsfo;
	}

	public void setBunkerRecordFromVlsfo(Double bunkerRecordFromVlsfo) {
		this.bunkerRecordFromVlsfo = bunkerRecordFromVlsfo;
	}
	@AuditLoggable(fieldName = "TO_LSMGO", displayName = "Bunker OnHire FRom Lsmgo")
	public Double getBunkerOnHireFromLsmgo() {
		return bunkerOnHireFromLsmgo;
	}

	public void setBunkerOnHireFromLsmgo(Double bunkerOnHireFromLsmgo) {
		this.bunkerOnHireFromLsmgo = bunkerOnHireFromLsmgo;
	}
	@AuditLoggable(fieldName = "TO_VLSFO", displayName = "Bunker OnHire From Vlsfo")
	public Double getBunkerOnHireFromVlsfo() {
		return bunkerOnHireFromVlsfo;
	}

	public void setBunkerOnHireFromVlsfo(Double bunkerOnHireFromVlsfo) {
		this.bunkerOnHireFromVlsfo = bunkerOnHireFromVlsfo;
	}
	@AuditLoggable(fieldName = "from_lsmgo_rate", displayName = "Bunker OffHire FromLsmgoRate")
	public Double getBunkerOffHireFromLsmgoRate() {
		return bunkerOffHireFromLsmgoRate;
	}

	public void setBunkerOffHireFromLsmgoRate(Double bunkerOffHireFromLsmgoRate) {
		this.bunkerOffHireFromLsmgoRate = bunkerOffHireFromLsmgoRate;
	}
	@AuditLoggable(fieldName = "from_vlsfo_rate", displayName = "Bunker OffHire From VlsfoRate")
	public Double getBunkerOffHireFromVlsfoRate() {
		return bunkerOffHireFromVlsfoRate;
	}

	public void setBunkerOffHireFromVlsfoRate(Double bunkerOffHireFromVlsfoRate) {
		this.bunkerOffHireFromVlsfoRate = bunkerOffHireFromVlsfoRate;
	}
	@AuditLoggable(fieldName = "RECD_LSMGO_rate", displayName = "Bunker RecordFromLsmgoRate")
	public Double getBunkerRecordFromLsmgoRate() {
		return bunkerRecordFromLsmgoRate;
	}

	public void setBunkerRecordFromLsmgoRate(Double bunkerRecordFromLsmgoRate) {
		this.bunkerRecordFromLsmgoRate = bunkerRecordFromLsmgoRate;
	}
	@AuditLoggable(fieldName = "RECD_VLSFO_rate", displayName = "Bunker RecordFromVlsfoRate")
	public Double getBunkerRecordFromVlsfoRate() {
		return bunkerRecordFromVlsfoRate;
	}

	public void setBunkerRecordFromVlsfoRate(Double bunkerRecordFromVlsfoRate) {
		this.bunkerRecordFromVlsfoRate = bunkerRecordFromVlsfoRate;
	}
	@AuditLoggable(fieldName = "TO_LSMGO_rate", displayName = "Bunker OnHire FromLsmgoRate")
	public Double getBunkerOnHireFromLsmgoRate() {
		return bunkerOnHireFromLsmgoRate;
	}

	public void setBunkerOnHireFromLsmgoRate(Double bunkerOnHireFromLsmgoRate) {
		this.bunkerOnHireFromLsmgoRate = bunkerOnHireFromLsmgoRate;
	}
	@AuditLoggable(fieldName = "TO_VLSFO_rate", displayName = "Bunker OnHire FromVlsfoRate")
	public Double getBunkerOnHireFromVlsfoRate() {
		return bunkerOnHireFromVlsfoRate;
	}
	public void setBunkerOnHireFromVlsfoRate(Double bunkerOnHireFromVlsfoRate) {
		this.bunkerOnHireFromVlsfoRate = bunkerOnHireFromVlsfoRate;
	}

	@AuditLoggable(fieldName = "OFF_HIRE_SL", displayName = "OffHireId")
	public String getOffHireId() {
		return offHireId;
	}

	public void setOffHireId(String offHireId) {
		this.offHireId = offHireId;
	}
	@AuditLoggable(fieldName = "VOYAGE_ID", displayName = "Voyage Id")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	@AuditLoggable(fieldName = "PORT_ID", displayName = "Port Id")
	public String getPortId() {
		return portId;
	}

	public void setPortId(String portId) {
		this.portId = portId;
	}

	@AuditLoggable(fieldName = "FROM_PORT", displayName = "From port")
	public String getFromPort() {
		return fromPort;
	}

	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}

	@AuditLoggable(fieldName = "TO_PORT", displayName = "To Port")
	public String getToPort() {
		return toPort;
	}

	public void setToPort(String toPort) {
		this.toPort = toPort;
	}
	@AuditLoggable(fieldName = "OFF_HIRE_FROM", displayName = "OffHire FRom")
	public String getOffHireFrom() {
		return offHireFrom;
	}

	public void setOffHireFrom(String offHireFrom) {
		this.offHireFrom = offHireFrom;
	}
	@AuditLoggable(fieldName = "OFF_HIRE_TO", displayName = "OffHire To")
	public String getOffHireTo() {
		return offHireTo;
	}

	public void setOffHireTo(String offHireTo) {
		this.offHireTo = offHireTo;
	}
	@AuditLoggable(fieldName = "REASONS_FOR_OFF_HIRE", displayName = "Reason Off Hire")
	public String getReasonOffHire() {
		return reasonOffHire;
	}

	public void setReasonOffHire(String reasonOffHire) {
		this.reasonOffHire = reasonOffHire;
	}
	@AuditLoggable(fieldName = "TOTAL_OFF_HIRE", displayName = "Total Off Hire")
	public String getTotalOffHire() {
		return totalOffHire;
	}

	public void setTotalOffHire(String totalOffHire) {
		this.totalOffHire = totalOffHire;
	}

	@AuditLoggable(fieldName = "COMPANY_WISE", displayName = "Company Wise")
	public String getCompanyWise() {
		return companyWise;
	}

	public void setCompanyWise(String companyWise) {
		this.companyWise = companyWise;
	}

	@AuditLoggable(fieldName = "VESSEL_ID", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public boolean isEdit() {
		return edit;
	}

	public void setEdit(boolean edit) {
		this.edit = edit;
	}

	public String getVesselFlag() {
		return vesselFlag;
	}

	public void setVesselFlag(String vesselFlag) {
		this.vesselFlag = vesselFlag;
	}

	public String getTotalConsumptionFo() {
		return totalConsumptionFo;
	}

	public void setTotalConsumptionFo(String totalConsumptionFo) {
		this.totalConsumptionFo = totalConsumptionFo;
	}
	
	public String getTotalConsumptionDo() {
		return totalConsumptionDo;
	}

	public void setTotalConsumptionDo(String totalConsumptionDo) {
		this.totalConsumptionDo = totalConsumptionDo;
	}
	
	
	
	public String getTotalConsumptionLsfo() {
		return totalConsumptionLsfo;
	}

	public void setTotalConsumptionLsfo(String totalConsumptionLsfo) {
		this.totalConsumptionLsfo = totalConsumptionLsfo;
	}
	
	public String getTotalConsumptionHsfo() {
		return totalConsumptionHsfo;
	}

	public void setTotalConsumptionHsfo(String totalConsumptionHsfo) {
		this.totalConsumptionHsfo = totalConsumptionHsfo;
	}
	
	
	public String getTotalConsumptionLsmgo() {
		return totalConsumptionLsmgo;
	}

	public void setTotalConsumptionLsmgo(String totalConsumptionLsmgo) {
		this.totalConsumptionLsmgo = totalConsumptionLsmgo;
	}
	
	public String getTotalConsumptionVlsfo() {
		return totalConsumptionVlsfo;
	}

	public void setTotalConsumptionVlsfo(String totalConsumptionVlsfo) {
		this.totalConsumptionVlsfo = totalConsumptionVlsfo;
	}
	
	@AuditLoggable(fieldName = "total_off_hire", displayName = "Total Off Hire Amount")
	public String getTotalOffHireAmnt() {
		return totalOffHireAmnt;
	}

	public void setTotalOffHireAmnt(String totalOffHireAmnt) {
		this.totalOffHireAmnt = totalOffHireAmnt;
	}

	public String getCharterHireRate() {
		return charterHireRate;
	}

	public void setCharterHireRate(String charterHireRate) {
		this.charterHireRate = charterHireRate;
	}

	public String getBunkerGoRate() {
		return bunkerGoRate;
	}

	public void setBunkerGoRate(String bunkerGoRate) {
		this.bunkerGoRate = bunkerGoRate;
	}

	public String getBunkerFoRate() {
		return bunkerFoRate;
	}

	public void setBunkerFoRate(String bunkerFoRate) {
		this.bunkerFoRate = bunkerFoRate;
	}

	public String getBunkerAmntFo() {
		return bunkerAmntFo;
	}

	public void setBunkerAmntFo(String bunkerAmntFo) {
		this.bunkerAmntFo = bunkerAmntFo;
	}

	public String getBunkerAmntDo() {
		return bunkerAmntDo;
	}

	public void setBunkerAmntDo(String bunkerAmntDo) {
		this.bunkerAmntDo = bunkerAmntDo;
	}
	
	
	public String getBunkerHsfoRate() {
		return bunkerHsfoRate;
	}

	public void setBunkerHsfoRate(String bunkerHsfoRate) {
		this.bunkerHsfoRate = bunkerHsfoRate;
	}

	public String getBunkerLsfoRate() {
		return bunkerLsfoRate;
	}

	public void setBunkerLsfoRate(String bunkerLsfoRate) {
		this.bunkerLsfoRate = bunkerLsfoRate;
	}

	public String getBunkerAmntLsfo() {
		return bunkerAmntLsfo;
	}

	public void setBunkerAmntLsfo(String bunkerAmntLsfo) {
		this.bunkerAmntLsfo = bunkerAmntLsfo;
	}

	public String getBunkerAmntHsfo() {
		return bunkerAmntHsfo;
	}

	public void setBunkerAmntHsfo(String bunkerAmntHsfo) {
		this.bunkerAmntHsfo = bunkerAmntHsfo;
	}

	
	
	public String getBunkerVlsfoRate() {
		return bunkerVlsfoRate;
	}

	public void setBunkerVlsfoRate(String bunkerVlsfoRate) {
		this.bunkerVlsfoRate = bunkerVlsfoRate;
	}

	public String getBunkerLsmgoRate() {
		return bunkerLsmgoRate;
	}

	public void setBunkerLsmgoRate(String bunkerLsmgoRate) {
		this.bunkerLsmgoRate = bunkerLsmgoRate;
	}

	public String getBunkerAmntLsmgo() {
		return bunkerAmntLsmgo;
	}

	public void setBunkerAmntLsmgo(String bunkerAmntLsmgo) {
		this.bunkerAmntLsmgo = bunkerAmntLsmgo;
	}

	public String getBunkerAmntVlsfo() {
		return bunkerAmntHsfo;
	}

	public void setBunkerAmntVlsfo(String bunkerAmntVlsfo) {
		this.bunkerAmntVlsfo = bunkerAmntVlsfo;
	}
	
	
	public String getOffHireAmnt() {
		return offHireAmnt;
	}

	public void setOffHireAmnt(String offHireAmnt) {
		this.offHireAmnt = offHireAmnt;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	@AuditLoggable(fieldName = "port_seq", displayName = "Port Seq")
	public BigInteger getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(BigInteger portSeq) {
		this.portSeq = portSeq;
	}
	@AuditLoggable(fieldName = "from_port_seq", displayName = "From Port Seq")
	public BigInteger getFromPortSeq() {
		return fromPortSeq;
	}

	public void setFromPortSeq(BigInteger fromPortSeq) {
		this.fromPortSeq = fromPortSeq;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselreturned() {
		return vesselreturned;
	}

	public void setVesselreturned(String vesselreturned) {
		this.vesselreturned = vesselreturned;
	}

	public Double getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(Double miscCost) {
		this.miscCost = miscCost;
	}

	public String getOffHireFrom1() {
		return offHireFrom1;
	}

	public void setOffHireFrom1(String offHireFrom1) {
		this.offHireFrom1 = offHireFrom1;
	}

	public String getOffHireTo1() {
		return offHireTo1;
	}

	public void setOffHireTo1(String offHireTo1) {
		this.offHireTo1 = offHireTo1;
	}
	
	private String voyagereturned;


	public String getVoyagereturned() {
		return voyagereturned;
	}

	public void setVoyagereturned(String voyagereturned) {
		this.voyagereturned = voyagereturned;
	}

	public String getTotCharterOffHire() {
		return totCharterOffHire;
	}

	public void setTotCharterOffHire(String totCharterOffHire) {
		this.totCharterOffHire = totCharterOffHire;
	}

	public String getTotOffHireAmt() {
		return totOffHireAmt;
	}

	public void setTotOffHireAmt(String totOffHireAmt) {
		this.totOffHireAmt = totOffHireAmt;
	}

	public Double getTotalOffHireOPS() {
		return totalOffHireOPS;
	}

	public void setTotalOffHireOPS(Double totalOffHireOPS) {
		this.totalOffHireOPS = totalOffHireOPS;
	}

	public Double getConsumptionOps() {
		return consumptionOps;
	}

	public void setConsumptionOps(Double consumptionOps) {
		this.consumptionOps = consumptionOps;
	}

	public Double getSlno() {
		return slno;
	}

	public void setSlno(Double slno) {
		this.slno = slno;
	}
	
	private String fromDate;
	private String toDate;
	private String monthYear;
	private String sectorCode;
	private String voyageCode;
	private String vesselId;
	private String stopVoyageFlag;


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

	public String getMonthYear() {
		return monthYear;
	}

	public void setMonthYear(String monthYear) {
		this.monthYear = monthYear;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getStopVoyageFlag() {
		return stopVoyageFlag;
	}

	public void setStopVoyageFlag(String stopVoyageFlag) {
		this.stopVoyageFlag = stopVoyageFlag;
	}

	public Double getBunkerMgoVlsfoClaim() {
		return bunkerMgoVlsfoClaim;
	}

	public void setBunkerMgoVlsfoClaim(Double bunkerMgoVlsfoClaim) {
		this.bunkerMgoVlsfoClaim = bunkerMgoVlsfoClaim;
	}
	
}