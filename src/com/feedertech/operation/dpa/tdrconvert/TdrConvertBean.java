package com.feedertech.operation.dpa.tdrconvert;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.operation.dpa.portmsg.PortMsgBean;

@AuditLoggableType(tableName = "TdrConvert", formCode = "F0111")
public class TdrConvertBean implements Serializable {
	private String id;
	private String text;
	private String vessel;
	private String voyage;
	private String stowage;
	private String mlo;
	private String stack;
	private String slotact;
	private double m20;
	private double m40;
	private double m45;
	private double d20;
	private double d40;
	private double d45;
	private double r20;
	private double r40;
	private double oog20;
	private double oog40;
	private double ri20;
	private double ri40;
	private double dh40;
	private double rh40;
	private double mh40;
	private double di20;
	private double di40;
	private double mi20;
	private double mi40;
	private String pol;
	private String polseq;
	private String pod;
	private String pot;
	private String fpod;
	private String weight;
	private String clas;
	private String temp;
	private String slotLoss;
	private String remarks;
	private String sailedDate;
	private String msgId;
	private String ftMlo;
	private List<PortMsgBean> mloList;
	private String dataExists;
	private double teu;
	private String mloCode;
	private String flexi;
	private String tdrcovertflag;
	private String bookingDtlId;
	private String bookingStack;
	private String podseq;
	private double flexi20;
	private double flexi40;
	private double imco5120;
	private double imco5140;
	private String special;
	private String shipmentTermDpa;
	private String subslot;
	private String bookSlotLoss;
	private double di45;
	private double odo20;
	private double odo40;
	private double oogi20;
	private double oogi40;
	private double totalmoves;
	private String portnet_msg_id;
	private String unNo;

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

	public String getStowage() {
		return stowage;
	}

	public void setStowage(String stowage) {
		this.stowage = stowage;
	}
	@AuditLoggable(fieldName = "Mlo", displayName = "Mlo")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	@AuditLoggable(fieldName = "Stack", displayName = "Stack")
	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}
	@AuditLoggable(fieldName = "Slot", displayName = "Slot")
	public String getSlotact() {
		return slotact;
	}

	public void setSlotact(String slotact) {
		this.slotact = slotact;
	}
	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public double getM20() {
		return m20;
	}

	public void setM20(double m20) {
		this.m20 = m20;
	}
	@AuditLoggable(fieldName = "M40", displayName = "M40")
	public double getM40() {
		return m40;
	}

	public void setM40(double m40) {
		this.m40 = m40;
	}
	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public double getM45() {
		return m45;
	}

	public void setM45(double m45) {
		this.m45 = m45;
	}
	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public double getD20() {
		return d20;
	}

	public void setD20(double d20) {
		this.d20 = d20;
	}
	@AuditLoggable(fieldName = "D40", displayName = "D40")
	public double getD40() {
		return d40;
	}

	public void setD40(double d40) {
		this.d40 = d40;
	}
	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public double getD45() {
		return d45;
	}

	public void setD45(double d45) {
		this.d45 = d45;
	}
	@AuditLoggable(fieldName = "R20", displayName = "R20")
	public double getR20() {
		return r20;
	}

	public void setR20(double r20) {
		this.r20 = r20;
	}
	@AuditLoggable(fieldName = "R40", displayName = "R40")
	public double getR40() {
		return r40;
	}

	public void setR40(double r40) {
		this.r40 = r40;
	}
	@AuditLoggable(fieldName = "OOG20", displayName = "OOG20")
	public double getOog20() {
		return oog20;
	}

	public void setOog20(double oog20) {
		this.oog20 = oog20;
	}
	@AuditLoggable(fieldName = "OOG40", displayName = "OOG40")
	public double getOog40() {
		return oog40;
	}

	public void setOog40(double oog40) {
		this.oog40 = oog40;
	}
	@AuditLoggable(fieldName = "RI20", displayName = "RI20")
	public double getRi20() {
		return ri20;
	}

	public void setRi20(double ri20) {
		this.ri20 = ri20;
	}
	@AuditLoggable(fieldName = "RI40", displayName = "RI40")
	public double getRi40() {
		return ri40;
	}

	public void setRi40(double ri40) {
		this.ri40 = ri40;
	}
	@AuditLoggable(fieldName = "DH40", displayName = "DH40")
	public double getDh40() {
		return dh40;
	}

	public void setDh40(double dh40) {
		this.dh40 = dh40;
	}
	@AuditLoggable(fieldName = "RH40", displayName = "RH40")
	public double getRh40() {
		return rh40;
	}

	public void setRh40(double rh40) {
		this.rh40 = rh40;
	}
	@AuditLoggable(fieldName = "MH40", displayName = "MH40")
	public double getMh40() {
		return mh40;
	}

	public void setMh40(double mh40) {
		this.mh40 = mh40;
	}
	@AuditLoggable(fieldName = "DI20", displayName = "DI20")
	public double getDi20() {
		return di20;
	}

	public void setDi20(double di20) {
		this.di20 = di20;
	}
	@AuditLoggable(fieldName = "DI40", displayName = "DI40")
	public double getDi40() {
		return di40;
	}

	public void setDi40(double di40) {
		this.di40 = di40;
	}
	@AuditLoggable(fieldName = "MI20", displayName = "MI40")
	public double getMi20() {
		return mi20;
	}

	public void setMi20(double mi20) {
		this.mi20 = mi20;
	}
	@AuditLoggable(fieldName = "MI40", displayName = "MI40")
	public double getMi40() {
		return mi40;
	}

	public void setMi40(double mi40) {
		this.mi40 = mi40;
	}
	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}
	@AuditLoggable(fieldName = "POL SEQ", displayName = "POL SEQ")
	public String getPolseq() {
		return polseq;
	}

	public void setPolseq(String polseq) {
		this.polseq = polseq;
	}
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}
	@AuditLoggable(fieldName = "POT", displayName = "POT")
	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}
	@AuditLoggable(fieldName = "Fpod", displayName = "Fpod")
	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	@AuditLoggable(fieldName = "Weight", displayName = "Weight")
	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getClas() {
		return clas;
	}

	public void setClas(String clas) {
		this.clas = clas;
	}

	public String getTemp() {
		return temp;
	}

	public void setTemp(String temp) {
		this.temp = temp;
	}
	@AuditLoggable(fieldName = "Slotloss", displayName = "Slot Loss")
	public String getSlotLoss() {
		return slotLoss;
	}
	
	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}
	@AuditLoggable(fieldName = "Remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	@AuditLoggable(fieldName = "Sailed Date", displayName = "Sailed Date")
	public String getSailedDate() {
		return sailedDate;
	}

	public void setSailedDate(String sailedDate) {
		this.sailedDate = sailedDate;
	}

	public String getMsgId() {
		return msgId;
	}

	public void setMsgId(String msgId) {
		this.msgId = msgId;
	}
	@AuditLoggable(fieldName = "FT Mlo", displayName = "FT Mlo")
	public String getFtMlo() {
		return ftMlo;
	}

	public void setFtMlo(String ftMlo) {
		this.ftMlo = ftMlo;
	}

	public List<PortMsgBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<PortMsgBean> mloList) {
		this.mloList = mloList;
	}
	@AuditLoggable(fieldName = "Data Exists", displayName = "Data Exists")
	public String getDataExists() {
		return dataExists;
	}

	public void setDataExists(String dataExists) {
		this.dataExists = dataExists;
	}
	@AuditLoggable(fieldName = "Teu", displayName = "Teus")
	public double getTeu() {
		return teu;
	}

	public void setTeu(double teu) {
		this.teu = teu;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getFlexi() {
		return flexi;
	}

	public void setFlexi(String flexi) {
		this.flexi = flexi;
	}

	public String getTdrcovertflag() {
		return tdrcovertflag;
	}

	public void setTdrcovertflag(String tdrcovertflag) {
		this.tdrcovertflag = tdrcovertflag;
	}

	public String getBookingDtlId() {
		return bookingDtlId;
	}

	public void setBookingDtlId(String bookingDtlId) {
		this.bookingDtlId = bookingDtlId;
	}

	public String getBookingStack() {
		return bookingStack;
	}

	public void setBookingStack(String bookingStack) {
		this.bookingStack = bookingStack;
	}
	@AuditLoggable(fieldName = "POd Seq", displayName = "Pod Seq")
	public String getPodseq() {
		return podseq;
	}

	public void setPodseq(String podseq) {
		this.podseq = podseq;
	}
	@AuditLoggable(fieldName = "Flexi20", displayName = "Flexi20")
	public double getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(double flexi20) {
		this.flexi20 = flexi20;
	}
	@AuditLoggable(fieldName = "Flexi40", displayName = "Flexi40")
	public double getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(double flexi40) {
		this.flexi40 = flexi40;
	}
	@AuditLoggable(fieldName = "Imco5120", displayName = "Imco5120")
	public double getImco5120() {
		return imco5120;
	}

	public void setImco5120(double imco5120) {
		this.imco5120 = imco5120;
	}
	@AuditLoggable(fieldName = "Imco5140", displayName = "Imco5140")
	public double getImco5140() {
		return imco5140;
	}

	public void setImco5140(double imco5140) {
		this.imco5140 = imco5140;
	}
	@AuditLoggable(fieldName = "Special", displayName = "Special")
	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}
	@AuditLoggable(fieldName = "SubSlot", displayName = "SubSlot")
	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	/**
	 * @return the bookSlotLoss
	 */
	public String getBookSlotLoss() {
		return bookSlotLoss;
	}

	/**
	 * @param bookSlotLoss
	 *            the bookSlotLoss to set
	 */
	public void setBookSlotLoss(String bookSlotLoss) {
		this.bookSlotLoss = bookSlotLoss;
	}

	public double getDi45() {
		return di45;
	}

	public void setDi45(double di45) {
		this.di45 = di45;
	}

	public double getOdo20() {
		return odo20;
	}

	public void setOdo20(double odo20) {
		this.odo20 = odo20;
	}

	public double getOdo40() {
		return odo40;
	}

	public void setOdo40(double odo40) {
		this.odo40 = odo40;
	}

	public double getOogi20() {
		return oogi20;
	}

	public void setOogi20(double oogi20) {
		this.oogi20 = oogi20;
	}

	public double getOogi40() {
		return oogi40;
	}

	public void setOogi40(double oogi40) {
		this.oogi40 = oogi40;
	}

	public double getTotalmoves() {
		return totalmoves;
	}

	public void setTotalmoves(double totalmoves) {
		this.totalmoves = totalmoves;
	}

	public String getPortnet_msg_id() {
		return portnet_msg_id;
	}

	public void setPortnet_msg_id(String portnet_msg_id) {
		this.portnet_msg_id = portnet_msg_id;
	}

	public String getShipmentTermDpa() {
		return shipmentTermDpa;
	}

	public void setShipmentTermDpa(String shipmentTermDpa) {
		this.shipmentTermDpa = shipmentTermDpa;
	}
	@AuditLoggable(fieldName = "un_no", displayName = "UN Number")
	public String getUnNo() {
		return unNo;
	}

	public void setUnNo(String unNo) {
		this.unNo = unNo;
	}

}
