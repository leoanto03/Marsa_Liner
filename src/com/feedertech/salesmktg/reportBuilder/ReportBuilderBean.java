package com.feedertech.salesmktg.reportBuilder;

import java.util.List;

import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class ReportBuilderBean {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
    private String vesselCode;
    private String charterCode;
    private String  onhireDate;
    private Double charterAmount;
    private Double   jvAmount;
    private Double  totalcharges;
	private double charterExpenses;
	private double netDueAmount;
    
    
    public double getCharterExpenses() {
		return charterExpenses;
	}

	public void setCharterExpenses(double charterExpenses) {
		this.charterExpenses = charterExpenses;
	}

	public double getNetDueAmount() {
		return netDueAmount;
	}

	public void setNetDueAmount(double netDueAmount) {
		this.netDueAmount = netDueAmount;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getCharterCode() {
		return charterCode;
	}

	public void setCharterCode(String charterCode) {
		this.charterCode = charterCode;
	}

	public String getOnhireDate() {
		return onhireDate;
	}

	public void setOnhireDate(String onhireDate) {
		this.onhireDate = onhireDate;
	}

	public Double getCharterAmount() {
		return charterAmount;
	}

	public void setCharterAmount(Double charterAmount) {
		this.charterAmount = charterAmount;
	}

	public Double getJvAmount() {
		return jvAmount;
	}

	public void setJvAmount(Double jvAmount) {
		this.jvAmount = jvAmount;
	}

	public Double getTotalcharges() {
		return totalcharges;
	}

	public void setTotalcharges(Double totalcharges) {
		this.totalcharges = totalcharges;
	}

	
	public String getCommission() {
		return commission;
	}

	public void setCommission(String commission) {
		this.commission = commission;
	}

	public Double getCommunication() {
		return communication;
	}

	public void setCommunication(Double communication) {
		this.communication = communication;
	}

	public Double getLashing() {
		return lashing;
	}

	public void setLashing(Double lashing) {
		this.lashing = lashing;
	}

	public Double getOwnerExpnses() {
		return ownerExpnses;
	}

	public void setOwnerExpnses(Double ownerExpnses) {
		this.ownerExpnses = ownerExpnses;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private String   commission;
    private Double communication;
    private Double   lashing;
    private Double ownerExpnses;
    private Double  netAmount;
	private String vessel;
	private String voyage;
	private String customer;
	private String slotact;
	private String pod;
	private String pol;
	private String pot;
	private String service;
	private String location;
	private String toDate;
	private String fromDate;
	private String activity;
	private String topnum;
	private String groupBy;
	private String costCenter;
	private double d20;
	private double d40;
	private double d45;
	private double m20;
	private double m40;
	private double m45;
	private double r20;
	private double r40;
	private double ri20;
	private double ri40;
	private double oog20;
	private double oog40;
	private double di20;
	private double di40;
	private double mh40;
	private double dh40;
	private double rh40;
	private double mi20;
	private double mi40;
	private double oogSlotLoss;
	private double totalteus;

	private double totalWeight;
	private double flexi;
	private String remarks;
	private String woNo;
	private String im51;
	private String stack;
	private String imCharge;
	private String invoiceTo;
	private String shipment;
	private double totalEmpty;
	private double totalReefer;
	private double totaloogSlot;
	private double totalEmptyMoves;
	private double totalLatentMoves;
	private double totalMoves;

	private List<ReportHeaderBean> headerList;
	private List<ReportHeaderBean> groupHeaderList;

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

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getSlotact() {
		return slotact;
	}

	public void setSlotact(String slotact) {
		this.slotact = slotact;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public String getTopnum() {
		return topnum;
	}

	public void setTopnum(String topnum) {
		this.topnum = topnum;
	}

	public String getGroupBy() {
		return groupBy;
	}

	public void setGroupBy(String groupBy) {
		this.groupBy = groupBy;
	}

	public String getCostCenter() {
		return costCenter;
	}

	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}

	public double getD20() {
		return d20;
	}

	public void setD20(double d20) {
		this.d20 = d20;
	}

	public double getD40() {
		return d40;
	}

	public void setD40(double d40) {
		this.d40 = d40;
	}

	public double getD45() {
		return d45;
	}

	public void setD45(double d45) {
		this.d45 = d45;
	}

	public double getM20() {
		return m20;
	}

	public void setM20(double m20) {
		this.m20 = m20;
	}

	public double getM40() {
		return m40;
	}

	public void setM40(double m40) {
		this.m40 = m40;
	}

	public double getM45() {
		return m45;
	}

	public void setM45(double m45) {
		this.m45 = m45;
	}

	public double getR20() {
		return r20;
	}

	public void setR20(double r20) {
		this.r20 = r20;
	}

	public double getR40() {
		return r40;
	}

	public void setR40(double r40) {
		this.r40 = r40;
	}

	public double getRi20() {
		return ri20;
	}

	public void setRi20(double ri20) {
		this.ri20 = ri20;
	}

	public double getRi40() {
		return ri40;
	}

	public void setRi40(double ri40) {
		this.ri40 = ri40;
	}

	public double getOog20() {
		return oog20;
	}

	public void setOog20(double oog20) {
		this.oog20 = oog20;
	}

	public double getOog40() {
		return oog40;
	}

	public void setOog40(double oog40) {
		this.oog40 = oog40;
	}

	public double getDi20() {
		return di20;
	}

	public void setDi20(double di20) {
		this.di20 = di20;
	}

	public double getDi40() {
		return di40;
	}

	public void setDi40(double di40) {
		this.di40 = di40;
	}

	public double getMh40() {
		return mh40;
	}

	public void setMh40(double mh40) {
		this.mh40 = mh40;
	}

	public double getDh40() {
		return dh40;
	}

	public void setDh40(double dh40) {
		this.dh40 = dh40;
	}

	public double getRh40() {
		return rh40;
	}

	public void setRh40(double rh40) {
		this.rh40 = rh40;
	}

	public double getOogSlotLoss() {
		return oogSlotLoss;
	}

	public void setOogSlotLoss(double oogSlotLoss) {
		this.oogSlotLoss = oogSlotLoss;
	}

	public double getTotalteus() {
		return totalteus;
	}

	public void setTotalteus(double totalteus) {
		this.totalteus = totalteus;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<ReportHeaderBean> getGroupHeaderList() {
		return groupHeaderList;
	}

	public void setGroupHeaderList(List<ReportHeaderBean> groupHeaderList) {
		this.groupHeaderList = groupHeaderList;
	}

	public double getMi20() {
		return mi20;
	}

	public void setMi20(double mi20) {
		this.mi20 = mi20;
	}

	public double getMi40() {
		return mi40;
	}

	public double getTotalWeight() {
		return totalWeight;
	}

	public double getFlexi() {
		return flexi;
	}

	public void setFlexi(double flexi) {
		this.flexi = flexi;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public String getIm51() {
		return im51;
	}

	public void setIm51(String im51) {
		this.im51 = im51;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getImCharge() {
		return imCharge;
	}

	public void setImCharge(String imCharge) {
		this.imCharge = imCharge;
	}

	public String getInvoiceTo() {
		return invoiceTo;
	}

	public void setInvoiceTo(String invoiceTo) {
		this.invoiceTo = invoiceTo;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public double getTotalEmpty() {
		return totalEmpty;
	}

	public void setTotalEmpty(double totalEmpty) {
		this.totalEmpty = totalEmpty;
	}

	public double getTotalReefer() {
		return totalReefer;
	}

	public void setTotalReefer(double totalReefer) {
		this.totalReefer = totalReefer;
	}

	public double getTotaloogSlot() {
		return totaloogSlot;
	}

	public void setTotaloogSlot(double totaloogSlot) {
		this.totaloogSlot = totaloogSlot;
	}

	public double getTotalEmptyMoves() {
		return totalEmptyMoves;
	}

	public void setTotalEmptyMoves(double totalEmptyMoves) {
		this.totalEmptyMoves = totalEmptyMoves;
	}

	public double getTotalLatentMoves() {
		return totalLatentMoves;
	}

	public void setTotalLatentMoves(double totalLatentMoves) {
		this.totalLatentMoves = totalLatentMoves;
	}

	public double getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(double totalMoves) {
		this.totalMoves = totalMoves;
	}

	public void setMi40(double mi40) {
		this.mi40 = mi40;
	}

	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}

}