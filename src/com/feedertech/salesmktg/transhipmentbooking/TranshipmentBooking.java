package com.feedertech.salesmktg.transhipmentbooking;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Transhipment Booking Request", formCode = "F0168")
public class TranshipmentBooking implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7713457914482976995L;
	private int returnVal;
	private int selected;
	private String mlo;
	private String mloshort;
	private String portCode;
	private int polSequence;
	private int podSequence;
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
	private String slotActName;
	private double mh40;
	private double dh40;
	private double rh40;
	private double di20;
	private double di40;
	private double mi20;
	private double mi40;
	private String subslotname;
	private List invoiceListPayer;
	private double totTues;
	private double flexi20;
	private double flexi40;

	private double weight;
	private double oogsl;
	private String remarks;
	private String wo;

	private double im5120;
	private double im5140;
	private String special;
	private String stackCode;
	private String imCharge;
	private String invoiceTo;
	private String invoiceToShort;
	private String quotationNo;
	private String shipment;
	private String pol;
	private String pot1;
	private String pot2;
	private String pot3;
	private String pot4;
	private String subSlot;
	private String billingTerms;
	private String fpod;
	private int polseq;
	private int po1seq;
	private int po2seq;
	private int po3seq;
	private int po4seq;
	private int flag01;
	private int flag12;
	private int flag23;
	private int flag34;
	private int flag4f;
	private String transhipmentDetailId;
	private String totalTransactions;
	private String completedTransactions;
	private String bookingDetailId;
	private String exvoyage;
	private String mlocode;

	public int getOdo20() {
		return odo20;
	}

	public void setOdo20(int odo20) {
		this.odo20 = odo20;
	}

	public int getOdo40() {
		return odo40;
	}

	public void setOdo40(int odo40) {
		this.odo40 = odo40;
	}

	public int getOogi20() {
		return oogi20;
	}

	public void setOogi20(int oogi20) {
		this.oogi20 = oogi20;
	}

	public int getOogi40() {
		return oogi40;
	}

	public void setOogi40(int oogi40) {
		this.oogi40 = oogi40;
	}

	public int getDi45() {
		return di45;
	}

	public void setDi45(int di45) {
		this.di45 = di45;
	}


	private int odo20;
	private int odo40;
	private int oogi20;
	private int oogi40;
	private int di45;




	public int getFlag01() {
		return flag01;
	}

	public int getFlag12() {
		return flag12;
	}

	public int getFlag23() {
		return flag23;
	}

	public int getFlag34() {
		return flag34;
	}

	public int getFlag4f() {
		return flag4f;
	}

	public void setFlag01(int flag01) {
		this.flag01 = flag01;
	}

	public void setFlag12(int flag12) {
		this.flag12 = flag12;
	}

	public void setFlag23(int flag23) {
		this.flag23 = flag23;
	}

	public void setFlag34(int flag34) {
		this.flag34 = flag34;
	}

	public void setFlag4f(int flag4f) {
		this.flag4f = flag4f;
	}

	public int getPo1seq() {
		return po1seq;
	}

	public int getPo2seq() {
		return po2seq;
	}

	public int getPo3seq() {
		return po3seq;
	}

	public int getPo4seq() {
		return po4seq;
	}

	public void setPo1seq(int po1seq) {
		this.po1seq = po1seq;
	}

	public void setPo2seq(int po2seq) {
		this.po2seq = po2seq;
	}

	public void setPo3seq(int po3seq) {
		this.po3seq = po3seq;
	}

	public void setPo4seq(int po4seq) {
		this.po4seq = po4seq;
	}

	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}

	@AuditLoggable(fieldName = "POT1", displayName = "POT1")
	public String getPot1() {
		return pot1;
	}

	@AuditLoggable(fieldName = "POT2", displayName = "POT2")
	public String getPot2() {
		return pot2;
	}

	@AuditLoggable(fieldName = "POT3", displayName = "POT3")
	public String getPot3() {
		return pot3;
	}

	@AuditLoggable(fieldName = "FPOD", displayName = "FPOD")
	public String getFpod() {
		return fpod;
	}

	public int getPolseq() {
		return polseq;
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

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public void setPolseq(int polseq) {
		this.polseq = polseq;
	}

	@AuditLoggable(fieldName = "IMCHARGE", displayName = "IMCHARGE")
	public String getImCharge() {
		return imCharge;
	}

	public void setImCharge(String imCharge) {
		this.imCharge = imCharge;
	}

	@AuditLoggable(fieldName = "INVOICE TO", displayName = "INVOICE TO")
	public String getInvoiceTo() {
		return invoiceTo;
	}

	public void setInvoiceTo(String invoiceTo) {
		this.invoiceTo = invoiceTo;
	}

	public String getShipment() {
		return shipment;
	}

	@AuditLoggable(fieldName = "SHIPMENT", displayName = "SHIPMENT")
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public int getReturnVal() {
		return returnVal;
	}

	public void setReturnVal(int returnVal) {
		this.returnVal = returnVal;
	}

	public int getSelected() {
		return selected;
	}

	public void setSelected(int selected) {
		this.selected = selected;
	}

	@AuditLoggable(fieldName = "Customer", displayName = "Customer")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getMloshort() {
		return mloshort;
	}

	public void setMloshort(String mloshort) {
		this.mloshort = mloshort;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public int getPolSequence() {
		return polSequence;
	}

	public void setPolSequence(int polSequence) {
		this.polSequence = polSequence;
	}

	public int getPodSequence() {
		return podSequence;
	}

	public void setPodSequence(int podSequence) {
		this.podSequence = podSequence;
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

	@AuditLoggable(fieldName = "00G40", displayName = "OOG40")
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

	@AuditLoggable(fieldName = "MH40", displayName = "MH40")
	public double getMh40() {
		return mh40;
	}

	public void setMh40(double mh40) {
		this.mh40 = mh40;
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

	@AuditLoggable(fieldName = "MI20", displayName = "MI20")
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

	@AuditLoggable(fieldName = "TOTAL TEUS", displayName = "TOTAL TEUS")
	public double getTotTues() {
		return totTues;
	}

	public void setTotTues(double totTues) {
		this.totTues = totTues;
	}

	@AuditLoggable(fieldName = "FLEXI20", displayName = "FLEXI20")
	public double getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(double flexi20) {
		this.flexi20 = flexi20;
	}

	@AuditLoggable(fieldName = "FLEXI40", displayName = "FLEXI40")
	public double getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(double flexi40) {
		this.flexi40 = flexi40;
	}

	@AuditLoggable(fieldName = "WEIGHT", displayName = "WEIGHT")
	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	@AuditLoggable(fieldName = "SLOT LOSS", displayName = "SLOT LOSS")
	public double getOogsl() {
		return oogsl;
	}

	public void setOogsl(double oogsl) {
		this.oogsl = oogsl;
	}

	@AuditLoggable(fieldName = "REMARKS", displayName = "REMARKS")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}



	@AuditLoggable(fieldName = "IM5120", displayName = "IM5120")
	public double getIm5120() {
		return im5120;
	}

	public void setIm5120(double im5120) {
		this.im5120 = im5120;
	}

	@AuditLoggable(fieldName = "IM5140", displayName = "IM5140")
	public double getIm5140() {
		return im5140;
	}

	public void setIm5140(double im5140) {
		this.im5140 = im5140;
	}

	@AuditLoggable(fieldName = "SPECIAL", displayName = "SPECIAL")
	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	@AuditLoggable(fieldName = "STACK", displayName = "STACK")
	public String getStackCode() {
		return stackCode;
	}

	public void setStackCode(String stackCode) {
		this.stackCode = stackCode;
	}

	public String getInvoiceToShort() {
		return invoiceToShort;
	}

	public void setInvoiceToShort(String invoiceToShort) {
		this.invoiceToShort = invoiceToShort;
	}

	@AuditLoggable(fieldName = "POT4", displayName = "POT4")
	public String getPot4() {
		return pot4;
	}

	public void setPot4(String pot4) {
		this.pot4 = pot4;
	}

	public String getTranshipmentDetailId() {
		return transhipmentDetailId;
	}

	public void setTranshipmentDetailId(String transhipmentDetailId) {
		this.transhipmentDetailId = transhipmentDetailId;
	}

	public String getTotalTransactions() {
		return totalTransactions;
	}

	public void setTotalTransactions(String totalTransactions) {
		this.totalTransactions = totalTransactions;
	}

	public String getCompletedTransactions() {
		return completedTransactions;
	}

	public void setCompletedTransactions(String completedTransactions) {
		this.completedTransactions = completedTransactions;
	}

	public String getBookingDetailId() {
		return bookingDetailId;
	}

	public void setBookingDetailId(String bookingDetailId) {
		this.bookingDetailId = bookingDetailId;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	/**
	 * @return the mlocode
	 */
	public String getMlocode() {
		return mlocode;
	}

	/**
	 * @return the slotActName
	 */
	@AuditLoggable(fieldName = "SUB SLOT", displayName = "SUB SLOT")
	public String getSlotActName() {
		return slotActName;
	}

	/**
	 * @param slotActName
	 *            the slotActName to set
	 */
	public void setSlotActName(String slotActName) {
		this.slotActName = slotActName;
	}

	/**
	 * @param mlocode
	 *            the mlocode to set
	 */
	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}



	/**
	 * @return the subslotname
	 */
	public String getSubslotname() {
		return subslotname;
	}

	/**
	 * @param subslotname
	 *            the subslotname to set
	 */
	public void setSubslotname(String subslotname) {
		this.subslotname = subslotname;
	}
	@AuditLoggable(fieldName = "WO", displayName = "WO")
	public String getWo() {
		return wo;
	}

	public void setWo(String wo) {
		this.wo = wo;
	}

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}


	public List getInvoiceListPayer() {
		return invoiceListPayer;
	}


	public void setInvoiceListPayer(List invoiceListPayer) {
		this.invoiceListPayer = invoiceListPayer;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

}