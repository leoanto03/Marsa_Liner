package com.feedertech.operations.loading.transhipmentloading;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "Trans Loading", formCode = "F0081")
public class TransLoadingBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6311046422826500405L;
	private boolean select = false;
	private String bookingRequestId;
	private String bookingDetailId;
	private String bookReqDt;
	private String transDetailId;
	private String combineFlag;
	private String sailingDt;
	private String sector;
	private String pol;
	private String pod;
	private String pot1;
	private String pot2;
	private String pot3;
	private String pot4;
	private String fpod;
	private String slotshortName;
	private String transhipmentSelect;
	private String voyageNo;
	private String exvoyageNo;
	private String mlo;
	private String mloshort;
	private Integer polSequence;
	private Integer podSequence;
	private String flagName;
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int oog20;
	private int oog40;
	private int ri20;
	private int ri40;
	private int mh40;
	private int dh40;
	private int rh40;
	private int di20;
	private int di40;
	private int mi20;
	private int mi40;
	private int flexi20;
	private int flexi40;
	private int total20;
	private int total40;
	private double weight;
	private int oogsl;
	private String remarks;
	private String poldtl;
	private int wo;
	private int im5120;
	private int im5140;
	private String stack;
	private String imCharge;
	private String invoiceTo;
	private String shipment;
	private String id;
	private String text;
	private int totalTues;
	private String slot;
	private Integer flag01;
	private Integer flag12;
	private Integer flag23;
	private Integer flag34;
	private Integer flag4f;
	private String transhipmentType;
	private Integer po1seq;
	private String tvesselId;
	private String tvoygaeId;
	private String tpol;
	private String tpod;
	private String tmlo;
	private String tpolIso;
	private String tpodIso;
	private int tpolseq;
	private String containerNo;
	private String size;
	private List<TransLoadingBean> slotList;
	private int teus20;
	private int teus40;
	private String vesselId;
	private String exvoyage;
	private int totalcontainers;
	private String specialrate;
	private String transhipvoyage;
	private String oldpod;
	private String reason;
	private String flsApprove;
	private String caStatus;
	private String flagStatus;
	private String subslot;
    
   private String transflag;

	
	private int di45;
	private int odo20;
	private int odo40;
	private int oogi20;
	private int oogi40;
	private int flag;
	private String flagname;

	private String eta;
	private String etd;
	private String rotationno;
	private String billingTerms;
private int nextvoyageAss;
	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public void setExvoyageNo(String exvoyageNo) {
		this.exvoyageNo = exvoyageNo;
	}

	public String getBookingRequestId() {
		return bookingRequestId;
	}

	public String getBookReqDt() {
		return bookReqDt;
	}
	@AuditLoggable(fieldName = "TransDetailId", displayName = "TransDetailId")
	public String getTransDetailId() {
		return transDetailId;
	}

	public String getCombineFlag() {
		return combineFlag;
	}
	@AuditLoggable(fieldName = "Sector", displayName = "Sector")
	public String getSector() {
		return sector;
	}
	
	@AuditLoggable(fieldName = "Pol", displayName = "Pol")
	public String getPol() {
		return pol;
	}
	@AuditLoggable(fieldName = "Pot1", displayName = "Pot1")
	public String getPot1() {
		return pot1;
	}
	@AuditLoggable(fieldName = "Pot2", displayName = "Pot2")
	public String getPot2() {
		return pot2;
	}
	@AuditLoggable(fieldName = "Pot3", displayName = "Pot3")
	public String getPot3() {
		return pot3;
	}
	@AuditLoggable(fieldName = "Pot4", displayName = "Pot4")
	public String getPot4() {
		return pot4;
	}
	@AuditLoggable(fieldName = "Fpod", displayName = "Fpod")
	public String getFpod() {
		return fpod;
	}

	public boolean isSelect() {
		return select;
	}

	public String getSlotshortName() {
		return slotshortName;
	}

	public String getTranshipmentSelect() {
		return transhipmentSelect;
	}

	public String getMlo() {
		return mlo;
	}

	public String getMloshort() {
		return mloshort;
	}

	public Integer getPolSequence() {
		return polSequence;
	}

	public Integer getPodSequence() {
		return podSequence;
	}

	public int getM20() {
		return m20;
	}

	public int getM40() {
		return m40;
	}

	public int getM45() {
		return m45;
	}

	public int getD20() {
		return d20;
	}

	public int getD40() {
		return d40;
	}

	public int getD45() {
		return d45;
	}

	public int getR20() {
		return r20;
	}

	public int getR40() {
		return r40;
	}

	public int getOog20() {
		return oog20;
	}

	public int getOog40() {
		return oog40;
	}

	public int getRi20() {
		return ri20;
	}

	public int getRi40() {
		return ri40;
	}

	public int getMh40() {
		return mh40;
	}

	public int getDh40() {
		return dh40;
	}

	public int getRh40() {
		return rh40;
	}

	public int getDi20() {
		return di20;
	}

	public int getDi40() {
		return di40;
	}

	public int getMi20() {
		return mi20;
	}

	public int getMi40() {
		return mi40;
	}

	public int getTotal20() {
		return total20;
	}

	public int getTotal40() {
		return total40;
	}

	public int getOogsl() {
		return oogsl;
	}
	@AuditLoggable(fieldName = "Remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public String getPoldtl() {
		return poldtl;
	}
	@AuditLoggable(fieldName = "Wo", displayName = "Wo")
	public int getWo() {
		return wo;
	}
	@AuditLoggable(fieldName = "Stack", displayName = "Stack")
	public String getStack() {
		return stack;
	}
	@AuditLoggable(fieldName = "Imcharges", displayName = "Imcharges")
	public String getImCharge() {
		return imCharge;
	}
	@AuditLoggable(fieldName = "Invoice To", displayName = "Invoice To")
	public String getInvoiceTo() {
		return invoiceTo;
	}
	@AuditLoggable(fieldName = "Shipment", displayName = "Shipment")
	public String getShipment() {
		return shipment;
	}

	public String getId() {
		return id;
	}

	public String getText() {
		return text;
	}
	@AuditLoggable(fieldName = "Slot", displayName = "Slot")
	public String getSlot() {
		return slot;
	}

	public Integer getFlag01() {
		return flag01;
	}

	public Integer getFlag12() {
		return flag12;
	}

	public Integer getFlag23() {
		return flag23;
	}

	public Integer getFlag34() {
		return flag34;
	}
	@AuditLoggable(fieldName = "Flag4f", displayName = "Flag4f")
	public Integer getFlag4f() {
		return flag4f;
	}

	public String getTranshipmentType() {
		return transhipmentType;
	}
	@AuditLoggable(fieldName = "Polseq", displayName = "Polseq")
	public Integer getPo1seq() {
		return po1seq;
	}

	public void setBookingRequestId(String bookingRequestId) {
		this.bookingRequestId = bookingRequestId;
	}

	public void setBookReqDt(String bookReqDt) {
		this.bookReqDt = bookReqDt;
	}

	public void setTransDetailId(String transDetailId) {
		this.transDetailId = transDetailId;
	}

	public void setCombineFlag(String combineFlag) {
		this.combineFlag = combineFlag;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPot1(String pot1) {
		this.pot1 = pot1;
	}

	public void setPot2(String pot2) {
		this.pot2 = pot2;
	}

	public void setPot3(String pot3) {
		this.pot3 = pot3;
	}

	public void setPot4(String pot4) {
		this.pot4 = pot4;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public void setSlotshortName(String slotshortName) {
		this.slotshortName = slotshortName;
	}

	public void setTranshipmentSelect(String transhipmentSelect) {
		this.transhipmentSelect = transhipmentSelect;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public void setMloshort(String mloshort) {
		this.mloshort = mloshort;
	}

	public void setPolSequence(Integer polSequence) {
		this.polSequence = polSequence;
	}

	public void setPodSequence(Integer podSequence) {
		this.podSequence = podSequence;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	public void setMh40(int mh40) {
		this.mh40 = mh40;
	}

	public void setDh40(int dh40) {
		this.dh40 = dh40;
	}

	public void setRh40(int rh40) {
		this.rh40 = rh40;
	}

	public void setDi20(int di20) {
		this.di20 = di20;
	}

	public void setDi40(int di40) {
		this.di40 = di40;
	}

	public void setMi20(int mi20) {
		this.mi20 = mi20;
	}

	public void setMi40(int mi40) {
		this.mi40 = mi40;
	}

	public void setTotal20(int total20) {
		this.total20 = total20;
	}

	public void setTotal40(int total40) {
		this.total40 = total40;
	}
	@AuditLoggable(fieldName = "Weight", displayName = "Weight")
	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public void setOogsl(int oogsl) {
		this.oogsl = oogsl;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public void setPoldtl(String poldtl) {
		this.poldtl = poldtl;
	}

	public void setWo(int wo) {
		this.wo = wo;
	}
	@AuditLoggable(fieldName = "Flexi20", displayName = "Flexi40")
	public int getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}
	@AuditLoggable(fieldName = "Flexi40", displayName = "Flexi40")
	public int getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}
	@AuditLoggable(fieldName = "Imco5120", displayName = "Imco5120")
	public int getIm5120() {
		return im5120;
	}

	public void setIm5120(int im5120) {
		this.im5120 = im5120;
	}
	@AuditLoggable(fieldName = "Imco5140", displayName = "Imco5140")
	public int getIm5140() {
		return im5140;
	}

	public void setIm5140(int im5140) {
		this.im5140 = im5140;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public void setImCharge(String imCharge) {
		this.imCharge = imCharge;
	}

	public void setInvoiceTo(String invoiceTo) {
		this.invoiceTo = invoiceTo;
	}
	
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setText(String text) {
		this.text = text;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public void setFlag01(Integer flag01) {
		this.flag01 = flag01;
	}

	public void setFlag12(Integer flag12) {
		this.flag12 = flag12;
	}

	public void setFlag23(Integer flag23) {
		this.flag23 = flag23;
	}

	public void setFlag34(Integer flag34) {
		this.flag34 = flag34;
	}

	public void setFlag4f(Integer flag4f) {
		this.flag4f = flag4f;
	}
	@AuditLoggable(fieldName = "TrashipmentType", displayName = "Transhipment Type")
	public void setTranshipmentType(String transhipmentType) {
		this.transhipmentType = transhipmentType;
	}

	public void setPo1seq(Integer po1seq) {
		this.po1seq = po1seq;
	}
	@AuditLoggable(fieldName = "TotalTeus", displayName = "TotalTeus")
	public int getTotalTues() {
		return totalTues;
	}

	public void setTotalTues(int totalTues) {
		this.totalTues = totalTues;
	}
	@AuditLoggable(fieldName = "Pod", displayName = "Pod")
	public String getPod() {
		return pod;
	}
	
	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getFlagName() {
		return flagName;
	}

	public void setFlagName(String flagName) {
		this.flagName = flagName;
	}
	@AuditLoggable(fieldName = "BookingDetailId", displayName = "BookDetailId")
	public String getBookingDetailId() {
		return bookingDetailId;
	}

	public void setBookingDetailId(String bookingDetailId) {
		this.bookingDetailId = bookingDetailId;
	}

	public String getExvoyageNo() {
		return exvoyageNo;
	}
	@AuditLoggable(fieldName = "Voyage", displayName = "voyage")
	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getTvesselId() {
		return tvesselId;
	}

	public void setTvesselId(String tvesselId) {
		this.tvesselId = tvesselId;
	}

	public String getTvoygaeId() {
		return tvoygaeId;
	}

	public void setTvoygaeId(String tvoygaeId) {
		this.tvoygaeId = tvoygaeId;
	}

	public String getTpol() {
		return tpol;
	}

	public void setTpol(String tpol) {
		this.tpol = tpol;
	}

	public String getTpod() {
		return tpod;
	}

	public void setTpod(String tpod) {
		this.tpod = tpod;
	}

	public String getTmlo() {
		return tmlo;
	}

	public void setTmlo(String tmlo) {
		this.tmlo = tmlo;
	}

	public String getTpolIso() {
		return tpolIso;
	}

	public void setTpolIso(String tpolIso) {
		this.tpolIso = tpolIso;
	}

	public String getTpodIso() {
		return tpodIso;
	}

	public void setTpodIso(String tpodIso) {
		this.tpodIso = tpodIso;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public List<TransLoadingBean> getSlotList() {
		return slotList;
	}

	public void setSlotList(List<TransLoadingBean> slotList) {
		this.slotList = slotList;
	}
	@AuditLoggable(fieldName = "Tpotseq", displayName = "Tpotseq")
	public int getTpolseq() {
		return tpolseq;
	}

	public void setTpolseq(int tpolseq) {
		this.tpolseq = tpolseq;
	}
	@AuditLoggable(fieldName = "Total20", displayName = "Total20")
	public int getTeus20() {
		return teus20;
	}

	public void setTeus20(int teus20) {
		this.teus20 = teus20;
	}
	@AuditLoggable(fieldName = "Total40", displayName = "Total40")
	public int getTeus40() {
		return teus40;
	}

	public void setTeus40(int teus40) {
		this.teus40 = teus40;
	}
	@AuditLoggable(fieldName = "VesselId", displayName = "Vessel")
	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	@AuditLoggable(fieldName = "ExVoyage", displayName = "Exvoyage")
	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public int getTotalcontainers() {
		return totalcontainers;
	}

	public void setTotalcontainers(int totalcontainers) {
		this.totalcontainers = totalcontainers;
	}

	public String getSpecialrate() {
		return specialrate;
	}

	public void setSpecialrate(String specialrate) {
		this.specialrate = specialrate;
	}

	public String getTranshipvoyage() {
		return transhipvoyage;
	}

	public void setTranshipvoyage(String transhipvoyage) {
		this.transhipvoyage = transhipvoyage;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getOldpod() {
		return oldpod;
	}

	public void setOldpod(String oldpod) {
		this.oldpod = oldpod;
	}

	/**
	 * @return the flsApprove
	 */
	public String getFlsApprove() {
		return flsApprove;
	}

	/**
	 * @param flsApprove
	 *            the flsApprove to set
	 */
	public void setFlsApprove(String flsApprove) {
		this.flsApprove = flsApprove;
	}

	/**
	 * @return the flagStatus
	 */
	public String getFlagStatus() {
		return flagStatus;
	}

	/**
	 * @param flagStatus
	 *            the flagStatus to set
	 */
	public void setFlagStatus(String flagStatus) {
		this.flagStatus = flagStatus;
	}

	/**
	 * @return the subslot
	 */
	@AuditLoggable(fieldName = "SubSlot", displayName = "SubSlot")
	public String getSubslot() {
		return subslot;
	}

	/**
	 * @param subslot
	 *            the subslot to set
	 */
	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	/**
	 * @return the di45
	 */
	public int getDi45() {
		return di45;
	}

	/**
	 * @return the odo20
	 */
	public int getOdo20() {
		return odo20;
	}

	/**
	 * @return the odo40
	 */
	public int getOdo40() {
		return odo40;
	}

	/**
	 * @return the oogi20
	 */
	public int getOogi20() {
		return oogi20;
	}

	/**
	 * @return the oogi40
	 */
	public int getOogi40() {
		return oogi40;
	}

	/**
	 * @param di45 the di45 to set
	 */
	public void setDi45(int di45) {
		this.di45 = di45;
	}

	/**
	 * @param odo20 the odo20 to set
	 */
	public void setOdo20(int odo20) {
		this.odo20 = odo20;
	}

	/**
	 * @param odo40 the odo40 to set
	 */
	public void setOdo40(int odo40) {
		this.odo40 = odo40;
	}

	/**
	 * @param oogi20 the oogi20 to set
	 */
	public void setOogi20(int oogi20) {
		this.oogi20 = oogi20;
	}

	/**
	 * @param oogi40 the oogi40 to set
	 */
	public void setOogi40(int oogi40) {
		this.oogi40 = oogi40;
	}

	public int getFlag() {
		return flag;
	}

	public void setFlag(int flag) {
		this.flag = flag;
	}

	public String getFlagname() {
		return flagname;
	}

	public void setFlagname(String flagname) {
		this.flagname = flagname;
	}

	public String getSailingDt() {
		return sailingDt;
	}

	public void setSailingDt(String sailingDt) {
		this.sailingDt = sailingDt;
	}

	public String getRotationno() {
		return rotationno;
	}

	public void setRotationno(String rotationno) {
		this.rotationno = rotationno;
	}

	public String getTransflag() {
		return transflag;
	}

	public void setTransflag(String transflag) {
		this.transflag = transflag;
	}

	public int getNextvoyageAss() {
		return nextvoyageAss;
	}

	public void setNextvoyageAss(int nextvoyageAss) {
		this.nextvoyageAss = nextvoyageAss;
	}

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}

	public String getCaStatus() {
		return caStatus;
	}

	public void setCaStatus(String caStatus) {
		this.caStatus = caStatus;
	}

	 
 

}