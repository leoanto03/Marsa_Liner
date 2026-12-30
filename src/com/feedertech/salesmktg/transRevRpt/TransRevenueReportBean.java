package com.feedertech.salesmktg.transRevRpt;

public class TransRevenueReportBean {

	private String id;
	private String text;
	private String vessel;
	private String fromdate;
	private String surchargeCode;
	private String voyage;
	private String todate;
	private String quotation;
	private String pol;
	private String pod;
	private String loadingNo;
	private String sailingdate;
	private double rate;
	private double qty;
	private double amount;
	private double localamount;
	private double invoiceamount;
	private double invoicelocalamount;
	private String tsleg;
	private String customer;
	private String exvoyage;
	private String surcode;
	private String journalNarration;
	private String invoice;
	private String rotation;
	private String filname;
	private int M20;
	private int M40;
	private int M45;
	private int D20;
	private int D40;
	private int D45;
	private int R20;
	private int R40;
	private int DI20;
	private int DI40;
	private int MI20;
	private int MI40;
	private int OOG20;
	private int OOG40;
	private int RI20;
	private int RI40;
	private String REMARKS;
	private int OOG_SLOT_LOSS;
	private int FLEXI_20;
	private int FLEXI_40;
	private int IMCO_20;
	private int IMCO_40;
	private double TSD20QTY;
	private double TSD40QTY;
	private double TSD45QTY;
	private double TSM20QTY;
	private double TSM40QTY;
	private double TSM45QTY;
	private double THCTSD20QTY;
	private double THCTSD40QTY;
	private double THCTSD45QTY;
	private double THCTSM20QTY;
	private double THCTSM40QTY;
	private double THCTSM45QTY;
	private double D20QTY;
	private double D40QTY;
	private double D45QTY;
	private double M20QTY;
	private double M40QTY;
	private double M45QTY;
	private double VD20QTY;
	private double VD40QTY;
	private double VD45QTY;
	private double R20QTY;
	private double R40QTY;
	private double RI20QTY;
	private double RI40QTY;
	private double OOG20QTY;
	private double OOG40QTY;
	private double IMCOD20QTY;
	private double IMCOD40QTY;
	private double IMCO51D20QTY;
	private double IMCO51D40QTY;
	private int TOTAL_EMPTY_20;
	private int TOTAL_EMPTY_40;
	private int TOTAL_LADEN_20;
	private int TOTAL_LADEN_40;
	private int TOTAL_TEUS;
	private double REV;	
	private String exvessel;
	private String pot;
	private String linecode;
	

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

	/**
	 * @return the vessel
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @return the fromdate
	 */
	public String getFromdate() {
		return fromdate;
	}

	/**
	 * @return the voyage
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @return the todate
	 */
	public String getTodate() {
		return todate;
	}

	/**
	 * @return the quotation
	 */
	public String getQuotation() {
		return quotation;
	}

	/**
	 * @return the pol
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @return the pod
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return the loadingNo
	 */
	public String getLoadingNo() {
		return loadingNo;
	}

	/**
	 * @return the sailingdate
	 */
	public String getSailingdate() {
		return sailingdate;
	}

	/**
	 * @return the rate
	 */
	public double getRate() {
		return rate;
	}

	/**
	 * @return the qty
	 */
	public double getQty() {
		return qty;
	}

	/**
	 * @return the amount
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * @return the localamount
	 */
	public double getLocalamount() {
		return localamount;
	}

	/**
	 * @return the invoiceamount
	 */
	public double getInvoiceamount() {
		return invoiceamount;
	}

	/**
	 * @return the invoicelocalamount
	 */
	public double getInvoicelocalamount() {
		return invoicelocalamount;
	}

	/**
	 * @return the tsleg
	 */
	public String getTsleg() {
		return tsleg;
	}

	/**
	 * @param vessel
	 *            the vessel to set
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @param fromdate
	 *            the fromdate to set
	 */
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	/**
	 * @param voyage
	 *            the voyage to set
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/**
	 * @param todate
	 *            the todate to set
	 */
	public void setTodate(String todate) {
		this.todate = todate;
	}

	/**
	 * @param quotation
	 *            the quotation to set
	 */
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}

	/**
	 * @param pol
	 *            the pol to set
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param loadingNo
	 *            the loadingNo to set
	 */
	public void setLoadingNo(String loadingNo) {
		this.loadingNo = loadingNo;
	}

	/**
	 * @param sailingdate
	 *            the sailingdate to set
	 */
	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	/**
	 * @param rate
	 *            the rate to set
	 */
	public void setRate(double rate) {
		this.rate = rate;
	}

	/**
	 * @param qty
	 *            the qty to set
	 */
	public void setQty(double qty) {
		this.qty = qty;
	}

	/**
	 * @param amount
	 *            the amount to set
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}

	/**
	 * @param localamount
	 *            the localamount to set
	 */
	public void setLocalamount(double localamount) {
		this.localamount = localamount;
	}

	/**
	 * @param invoiceamount
	 *            the invoiceamount to set
	 */
	public void setInvoiceamount(double invoiceamount) {
		this.invoiceamount = invoiceamount;
	}

	/**
	 * @param invoicelocalamount
	 *            the invoicelocalamount to set
	 */
	public void setInvoicelocalamount(double invoicelocalamount) {
		this.invoicelocalamount = invoicelocalamount;
	}

	/**
	 * @param tsleg
	 *            the tsleg to set
	 */
	public void setTsleg(String tsleg) {
		this.tsleg = tsleg;
	}

	/**
	 * @return the customer
	 */
	public String getCustomer() {
		return customer;
	}

	/**
	 * @param customer
	 *            the customer to set
	 */
	public void setCustomer(String customer) {
		this.customer = customer;
	}

	/**
	 * @return the exvoyage
	 */
	public String getExvoyage() {
		return exvoyage;
	}

	/**
	 * @param exvoyage
	 *            the exvoyage to set
	 */
	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	/**
	 * @return the surcode
	 */
	public String getSurcode() {
		return surcode;
	}

	/**
	 * @param surcode
	 *            the surcode to set
	 */
	public void setSurcode(String surcode) {
		this.surcode = surcode;
	}

	/**
	 * @return the invoice
	 */
	public String getInvoice() {
		return invoice;
	}

	/**
	 * @param invoice
	 *            the invoice to set
	 */
	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}

	/**
	 * @return the rotation
	 */
	public String getRotation() {
		return rotation;
	}

	/**
	 * @param rotation
	 *            the rotation to set
	 */
	public void setRotation(String rotation) {
		this.rotation = rotation;
	}

	public String getFilname() {
		return filname;
	}

	public void setFilname(String filname) {
		this.filname = filname;
	}

	/**
	 * @return the m20
	 */
	public int getM20() {
		return M20;
	}

	/**
	 * @return the m40
	 */
	public int getM40() {
		return M40;
	}

	/**
	 * @return the m45
	 */
	public int getM45() {
		return M45;
	}

	/**
	 * @return the d20
	 */
	public int getD20() {
		return D20;
	}

	/**
	 * @return the d40
	 */
	public int getD40() {
		return D40;
	}

	/**
	 * @return the d45
	 */
	public int getD45() {
		return D45;
	}

	/**
	 * @return the r20
	 */
	public int getR20() {
		return R20;
	}

	/**
	 * @return the r40
	 */
	public int getR40() {
		return R40;
	}

	/**
	 * @return the dI20
	 */
	public int getDI20() {
		return DI20;
	}

	/**
	 * @return the dI40
	 */
	public int getDI40() {
		return DI40;
	}

	/**
	 * @return the mI20
	 */
	public int getMI20() {
		return MI20;
	}

	/**
	 * @return the mI40
	 */
	public int getMI40() {
		return MI40;
	}

	/**
	 * @return the oOG20
	 */
	public int getOOG20() {
		return OOG20;
	}

	/**
	 * @return the oOG40
	 */
	public int getOOG40() {
		return OOG40;
	}

	/**
	 * @return the rI20
	 */
	public int getRI20() {
		return RI20;
	}

	/**
	 * @return the rI40
	 */
	public int getRI40() {
		return RI40;
	}

	/**
	 * @return the rEMARKS
	 */
	public String getREMARKS() {
		return REMARKS;
	}

	/**
	 * @return the oOG_SLOT_LOSS
	 */
	public int getOOG_SLOT_LOSS() {
		return OOG_SLOT_LOSS;
	}

	/**
	 * @return the fLEXI_20
	 */
	public int getFLEXI_20() {
		return FLEXI_20;
	}

	/**
	 * @return the fLEXI_40
	 */
	public int getFLEXI_40() {
		return FLEXI_40;
	}

	/**
	 * @return the iMCO_20
	 */
	public int getIMCO_20() {
		return IMCO_20;
	}

	/**
	 * @return the iMCO_40
	 */
	public int getIMCO_40() {
		return IMCO_40;
	}

	/**
	 * @return the tSD20QTY
	 */
	public double getTSD20QTY() {
		return TSD20QTY;
	}

	/**
	 * @return the tSD40QTY
	 */
	public double getTSD40QTY() {
		return TSD40QTY;
	}

	/**
	 * @return the tSD45QTY
	 */
	public double getTSD45QTY() {
		return TSD45QTY;
	}

	/**
	 * @return the tSM20QTY
	 */
	public double getTSM20QTY() {
		return TSM20QTY;
	}

	/**
	 * @return the tSM40QTY
	 */
	public double getTSM40QTY() {
		return TSM40QTY;
	}

	/**
	 * @return the tSM45QTY
	 */
	public double getTSM45QTY() {
		return TSM45QTY;
	}

	/**
	 * @return the tHCTSD20QTY
	 */
	public double getTHCTSD20QTY() {
		return THCTSD20QTY;
	}

	/**
	 * @return the tHCTSD40QTY
	 */
	public double getTHCTSD40QTY() {
		return THCTSD40QTY;
	}

	/**
	 * @return the tHCTSD45QTY
	 */
	public double getTHCTSD45QTY() {
		return THCTSD45QTY;
	}

	/**
	 * @return the tHCTSM20QTY
	 */
	public double getTHCTSM20QTY() {
		return THCTSM20QTY;
	}

	/**
	 * @return the tHCTSM40QTY
	 */
	public double getTHCTSM40QTY() {
		return THCTSM40QTY;
	}

	/**
	 * @return the tHCTSM45QTY
	 */
	public double getTHCTSM45QTY() {
		return THCTSM45QTY;
	}

	/**
	 * @return the d20QTY
	 */
	public double getD20QTY() {
		return D20QTY;
	}

	/**
	 * @return the d40QTY
	 */
	public double getD40QTY() {
		return D40QTY;
	}

	/**
	 * @return the d45QTY
	 */
	public double getD45QTY() {
		return D45QTY;
	}

	/**
	 * @return the m20QTY
	 */
	public double getM20QTY() {
		return M20QTY;
	}

	/**
	 * @return the m40QTY
	 */
	public double getM40QTY() {
		return M40QTY;
	}

	/**
	 * @return the m45QTY
	 */
	public double getM45QTY() {
		return M45QTY;
	}

	/**
	 * @return the vD20QTY
	 */
	public double getVD20QTY() {
		return VD20QTY;
	}

	/**
	 * @return the vD40QTY
	 */
	public double getVD40QTY() {
		return VD40QTY;
	}

	/**
	 * @return the vD45QTY
	 */
	public double getVD45QTY() {
		return VD45QTY;
	}

	/**
	 * @return the r20QTY
	 */
	public double getR20QTY() {
		return R20QTY;
	}

	/**
	 * @return the r40QTY
	 */
	public double getR40QTY() {
		return R40QTY;
	}

	/**
	 * @return the rI20QTY
	 */
	public double getRI20QTY() {
		return RI20QTY;
	}

	/**
	 * @return the rI40QTY
	 */
	public double getRI40QTY() {
		return RI40QTY;
	}

	/**
	 * @return the oOG20QTY
	 */
	public double getOOG20QTY() {
		return OOG20QTY;
	}

	/**
	 * @return the oOG40QTY
	 */
	public double getOOG40QTY() {
		return OOG40QTY;
	}

	/**
	 * @return the iMCOD20QTY
	 */
	public double getIMCOD20QTY() {
		return IMCOD20QTY;
	}

	/**
	 * @return the iMCOD40QTY
	 */
	public double getIMCOD40QTY() {
		return IMCOD40QTY;
	}

	/**
	 * @return the iMCO51D20QTY
	 */
	public double getIMCO51D20QTY() {
		return IMCO51D20QTY;
	}

	/**
	 * @return the iMCO51D40QTY
	 */
	public double getIMCO51D40QTY() {
		return IMCO51D40QTY;
	}

	/**
	 * @return the tOTAL_EMPTY_20
	 */
	public int getTOTAL_EMPTY_20() {
		return TOTAL_EMPTY_20;
	}

	/**
	 * @return the tOTAL_EMPTY_40
	 */
	public int getTOTAL_EMPTY_40() {
		return TOTAL_EMPTY_40;
	}

	/**
	 * @return the tOTAL_LADEN_20
	 */
	public int getTOTAL_LADEN_20() {
		return TOTAL_LADEN_20;
	}

	/**
	 * @return the tOTAL_LADEN_40
	 */
	public int getTOTAL_LADEN_40() {
		return TOTAL_LADEN_40;
	}

	/**
	 * @return the tOTAL_TEUS
	 */
	public int getTOTAL_TEUS() {
		return TOTAL_TEUS;
	}

	/**
	 * @return the rEV
	 */
	public double getREV() {
		return REV;
	}

	/**
	 * @param m20
	 *            the m20 to set
	 */
	public void setM20(int m20) {
		M20 = m20;
	}

	/**
	 * @param m40
	 *            the m40 to set
	 */
	public void setM40(int m40) {
		M40 = m40;
	}

	/**
	 * @param m45
	 *            the m45 to set
	 */
	public void setM45(int m45) {
		M45 = m45;
	}

	/**
	 * @param d20
	 *            the d20 to set
	 */
	public void setD20(int d20) {
		D20 = d20;
	}

	/**
	 * @param d40
	 *            the d40 to set
	 */
	public void setD40(int d40) {
		D40 = d40;
	}

	/**
	 * @param d45
	 *            the d45 to set
	 */
	public void setD45(int d45) {
		D45 = d45;
	}

	/**
	 * @param r20
	 *            the r20 to set
	 */
	public void setR20(int r20) {
		R20 = r20;
	}

	/**
	 * @param r40
	 *            the r40 to set
	 */
	public void setR40(int r40) {
		R40 = r40;
	}

	/**
	 * @param dI20
	 *            the dI20 to set
	 */
	public void setDI20(int dI20) {
		DI20 = dI20;
	}

	/**
	 * @param dI40
	 *            the dI40 to set
	 */
	public void setDI40(int dI40) {
		DI40 = dI40;
	}

	/**
	 * @param mI20
	 *            the mI20 to set
	 */
	public void setMI20(int mI20) {
		MI20 = mI20;
	}

	/**
	 * @param mI40
	 *            the mI40 to set
	 */
	public void setMI40(int mI40) {
		MI40 = mI40;
	}

	/**
	 * @param oOG20
	 *            the oOG20 to set
	 */
	public void setOOG20(int oOG20) {
		OOG20 = oOG20;
	}

	/**
	 * @param oOG40
	 *            the oOG40 to set
	 */
	public void setOOG40(int oOG40) {
		OOG40 = oOG40;
	}

	/**
	 * @param rI20
	 *            the rI20 to set
	 */
	public void setRI20(int rI20) {
		RI20 = rI20;
	}

	/**
	 * @param rI40
	 *            the rI40 to set
	 */
	public void setRI40(int rI40) {
		RI40 = rI40;
	}

	/**
	 * @param rEMARKS
	 *            the rEMARKS to set
	 */
	public void setREMARKS(String rEMARKS) {
		REMARKS = rEMARKS;
	}

	/**
	 * @param oOG_SLOT_LOSS
	 *            the oOG_SLOT_LOSS to set
	 */
	public void setOOG_SLOT_LOSS(int oOG_SLOT_LOSS) {
		OOG_SLOT_LOSS = oOG_SLOT_LOSS;
	}

	/**
	 * @param fLEXI_20
	 *            the fLEXI_20 to set
	 */
	public void setFLEXI_20(int fLEXI_20) {
		FLEXI_20 = fLEXI_20;
	}

	/**
	 * @param fLEXI_40
	 *            the fLEXI_40 to set
	 */
	public void setFLEXI_40(int fLEXI_40) {
		FLEXI_40 = fLEXI_40;
	}

	/**
	 * @param iMCO_20
	 *            the iMCO_20 to set
	 */
	public void setIMCO_20(int iMCO_20) {
		IMCO_20 = iMCO_20;
	}

	/**
	 * @param iMCO_40
	 *            the iMCO_40 to set
	 */
	public void setIMCO_40(int iMCO_40) {
		IMCO_40 = iMCO_40;
	}

	/**
	 * @param tSD20QTY
	 *            the tSD20QTY to set
	 */
	public void setTSD20QTY(double tSD20QTY) {
		TSD20QTY = tSD20QTY;
	}

	/**
	 * @param tSD40QTY
	 *            the tSD40QTY to set
	 */
	public void setTSD40QTY(double tSD40QTY) {
		TSD40QTY = tSD40QTY;
	}

	/**
	 * @param tSD45QTY
	 *            the tSD45QTY to set
	 */
	public void setTSD45QTY(double tSD45QTY) {
		TSD45QTY = tSD45QTY;
	}

	/**
	 * @param tSM20QTY
	 *            the tSM20QTY to set
	 */
	public void setTSM20QTY(double tSM20QTY) {
		TSM20QTY = tSM20QTY;
	}

	/**
	 * @param tSM40QTY
	 *            the tSM40QTY to set
	 */
	public void setTSM40QTY(double tSM40QTY) {
		TSM40QTY = tSM40QTY;
	}

	/**
	 * @param tSM45QTY
	 *            the tSM45QTY to set
	 */
	public void setTSM45QTY(double tSM45QTY) {
		TSM45QTY = tSM45QTY;
	}

	/**
	 * @param tHCTSD20QTY
	 *            the tHCTSD20QTY to set
	 */
	public void setTHCTSD20QTY(double tHCTSD20QTY) {
		THCTSD20QTY = tHCTSD20QTY;
	}

	/**
	 * @param tHCTSD40QTY
	 *            the tHCTSD40QTY to set
	 */
	public void setTHCTSD40QTY(double tHCTSD40QTY) {
		THCTSD40QTY = tHCTSD40QTY;
	}

	/**
	 * @param tHCTSD45QTY
	 *            the tHCTSD45QTY to set
	 */
	public void setTHCTSD45QTY(double tHCTSD45QTY) {
		THCTSD45QTY = tHCTSD45QTY;
	}

	/**
	 * @param tHCTSM20QTY
	 *            the tHCTSM20QTY to set
	 */
	public void setTHCTSM20QTY(double tHCTSM20QTY) {
		THCTSM20QTY = tHCTSM20QTY;
	}

	/**
	 * @param tHCTSM40QTY
	 *            the tHCTSM40QTY to set
	 */
	public void setTHCTSM40QTY(double tHCTSM40QTY) {
		THCTSM40QTY = tHCTSM40QTY;
	}

	/**
	 * @param tHCTSM45QTY
	 *            the tHCTSM45QTY to set
	 */
	public void setTHCTSM45QTY(double tHCTSM45QTY) {
		THCTSM45QTY = tHCTSM45QTY;
	}

	/**
	 * @param d20qty
	 *            the d20QTY to set
	 */
	public void setD20QTY(double d20qty) {
		D20QTY = d20qty;
	}

	/**
	 * @param d40qty
	 *            the d40QTY to set
	 */
	public void setD40QTY(double d40qty) {
		D40QTY = d40qty;
	}

	/**
	 * @param d45qty
	 *            the d45QTY to set
	 */
	public void setD45QTY(double d45qty) {
		D45QTY = d45qty;
	}

	/**
	 * @param m20qty
	 *            the m20QTY to set
	 */
	public void setM20QTY(double m20qty) {
		M20QTY = m20qty;
	}

	/**
	 * @param m40qty
	 *            the m40QTY to set
	 */
	public void setM40QTY(double m40qty) {
		M40QTY = m40qty;
	}

	/**
	 * @param m45qty
	 *            the m45QTY to set
	 */
	public void setM45QTY(double m45qty) {
		M45QTY = m45qty;
	}

	/**
	 * @param vD20QTY
	 *            the vD20QTY to set
	 */
	public void setVD20QTY(double vD20QTY) {
		VD20QTY = vD20QTY;
	}

	/**
	 * @param vD40QTY
	 *            the vD40QTY to set
	 */
	public void setVD40QTY(double vD40QTY) {
		VD40QTY = vD40QTY;
	}

	/**
	 * @param vD45QTY
	 *            the vD45QTY to set
	 */
	public void setVD45QTY(double vD45QTY) {
		VD45QTY = vD45QTY;
	}

	/**
	 * @param r20qty
	 *            the r20QTY to set
	 */
	public void setR20QTY(double r20qty) {
		R20QTY = r20qty;
	}

	/**
	 * @param r40qty
	 *            the r40QTY to set
	 */
	public void setR40QTY(double r40qty) {
		R40QTY = r40qty;
	}

	/**
	 * @param rI20QTY
	 *            the rI20QTY to set
	 */
	public void setRI20QTY(double rI20QTY) {
		RI20QTY = rI20QTY;
	}

	/**
	 * @param rI40QTY
	 *            the rI40QTY to set
	 */
	public void setRI40QTY(double rI40QTY) {
		RI40QTY = rI40QTY;
	}

	/**
	 * @param oOG20QTY
	 *            the oOG20QTY to set
	 */
	public void setOOG20QTY(double oOG20QTY) {
		OOG20QTY = oOG20QTY;
	}

	/**
	 * @param oOG40QTY
	 *            the oOG40QTY to set
	 */
	public void setOOG40QTY(double oOG40QTY) {
		OOG40QTY = oOG40QTY;
	}

	/**
	 * @param iMCOD20QTY
	 *            the iMCOD20QTY to set
	 */
	public void setIMCOD20QTY(double iMCOD20QTY) {
		IMCOD20QTY = iMCOD20QTY;
	}

	/**
	 * @param iMCOD40QTY
	 *            the iMCOD40QTY to set
	 */
	public void setIMCOD40QTY(double iMCOD40QTY) {
		IMCOD40QTY = iMCOD40QTY;
	}

	/**
	 * @param iMCO51D20QTY
	 *            the iMCO51D20QTY to set
	 */
	public void setIMCO51D20QTY(double iMCO51D20QTY) {
		IMCO51D20QTY = iMCO51D20QTY;
	}

	/**
	 * @param iMCO51D40QTY
	 *            the iMCO51D40QTY to set
	 */
	public void setIMCO51D40QTY(double iMCO51D40QTY) {
		IMCO51D40QTY = iMCO51D40QTY;
	}

	/**
	 * @param tOTAL_EMPTY_20
	 *            the tOTAL_EMPTY_20 to set
	 */
	public void setTOTAL_EMPTY_20(int tOTAL_EMPTY_20) {
		TOTAL_EMPTY_20 = tOTAL_EMPTY_20;
	}

	/**
	 * @param tOTAL_EMPTY_40
	 *            the tOTAL_EMPTY_40 to set
	 */
	public void setTOTAL_EMPTY_40(int tOTAL_EMPTY_40) {
		TOTAL_EMPTY_40 = tOTAL_EMPTY_40;
	}

	/**
	 * @param tOTAL_LADEN_20
	 *            the tOTAL_LADEN_20 to set
	 */
	public void setTOTAL_LADEN_20(int tOTAL_LADEN_20) {
		TOTAL_LADEN_20 = tOTAL_LADEN_20;
	}

	/**
	 * @param tOTAL_LADEN_40
	 *            the tOTAL_LADEN_40 to set
	 */
	public void setTOTAL_LADEN_40(int tOTAL_LADEN_40) {
		TOTAL_LADEN_40 = tOTAL_LADEN_40;
	}

	/**
	 * @param tOTAL_TEUS
	 *            the tOTAL_TEUS to set
	 */
	public void setTOTAL_TEUS(int tOTAL_TEUS) {
		TOTAL_TEUS = tOTAL_TEUS;
	}

	/**
	 * @param rEV
	 *            the rEV to set
	 */
	public void setREV(double rEV) {
		REV = rEV;
	}

	/**
	 * @return the exvessel
	 */
	public String getExvessel() {
		return exvessel;
	}

	/**
	 * @param exvessel the exvessel to set
	 */
	public void setExvessel(String exvessel) {
		this.exvessel = exvessel;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

	public String getSurchargeCode() {
		return surchargeCode;
	}

	public void setSurchargeCode(String surchargeCode) {
		this.surchargeCode = surchargeCode;
	}

	public String getJournalNarration() {
		return journalNarration;
	}

	public void setJournalNarration(String journalNarration) {
		this.journalNarration = journalNarration;
	}

	public String getLinecode() {
		return linecode;
	}

	public void setLinecode(String linecode) {
		this.linecode = linecode;
	}

}
