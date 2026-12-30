package com.feedertech.operation.dpa.portnet;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.operation.dpa.portmsg.PortMsgBean;

@AuditLoggableType(tableName = "Portnet Upload", formCode = "F0112")
public class PortNetBean {
	private String id;
	private String text;

	private String vessel;
	private String voyage;
	private String stowage;
	private String mlo;
	private String stack;
	private String slotact;
	private String containerNo;
	private String size;
	private String isoCode;
	private String contType;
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
	private String podseq;
	private String port;
	private String subslot;
	private String vgm;
	private String signing_Party;
	private String weight_Method;
	private String refNumber;
	private String shipmentterm;
	private String special;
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

	@AuditLoggable(fieldName = "Voyage", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	@AuditLoggable(fieldName = "Pol", displayName = "Pol")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	@AuditLoggable(fieldName = "Pod", displayName = "Pod")
	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getStowage() {
		return stowage;
	}

	public void setStowage(String stowage) {
		this.stowage = stowage;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getSlotact() {
		return slotact;
	}

	public void setSlotact(String slotact) {
		this.slotact = slotact;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public String getIsoCode() {
		return isoCode;
	}

	public void setIsoCode(String isoCode) {
		this.isoCode = isoCode;
	}

	public String getContType() {
		return contType;
	}

	public void setContType(String contType) {
		this.contType = contType;
	}

	@AuditLoggable(fieldName = "Pol Seq", displayName = "Pol Seq")
	public String getPolseq() {
		return polseq;
	}

	public void setPolseq(String polseq) {
		this.polseq = polseq;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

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

	public String getSlotLoss() {
		return slotLoss;
	}

	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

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

	public String getPodseq() {
		return podseq;
	}

	public void setPodseq(String podseq) {
		this.podseq = podseq;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getVgm() {
		return vgm;
	}

	public void setVgm(String vgm) {
		this.vgm = vgm;
	}

	public String getSigning_Party() {
		return signing_Party;
	}

	public void setSigning_Party(String signing_Party) {
		this.signing_Party = signing_Party;
	}

	public String getWeight_Method() {
		return weight_Method;
	}

	public void setWeight_Method(String weight_Method) {
		this.weight_Method = weight_Method;
	}

	public String getRefNumber() {
		return refNumber;
	}

	public void setRefNumber(String refNumber) {
		this.refNumber = refNumber;
	}

	public String getShipmentterm() {
		return shipmentterm;
	}

	public void setShipmentterm(String shipmentterm) {
		this.shipmentterm = shipmentterm;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public String getUnNo() {
		return unNo;
	}

	public void setUnNo(String unNo) {
		this.unNo = unNo;
	}

}
