package com.feedertech.finance.transaction.freightmanifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FreightManifestReportBean {

	private String vesselName = null;
	private String vesselName1 = null;
	private String voyage = null;
	private String service = null;
	private String slotAC = null;
	private String fpod = null;
	private String pol = null;
	private String pod = null;
	private int mi40;
	private int mi20;
	private int flexi;
	private String polCode = null;
	private String podCode = null;
	private String slotACCode1 = null;

	// private String txtSearch = null;
	// private String searchColumn = null;
	private String caReqNo = null;
	private String vesseName1 = null;
	private String slotACName = null;
	private String slotACCode = null;
	private String sailing_dt = null;
	private String invoiceDt = null;
	private String sectorCode = null;
	private String sectorName = null;
	private ArrayList sectorList;
	private ArrayList slotList;
	private ArrayList polList;
	private String service1 = null;
	private String dischargeDate ;
	private String checkDischargeDate ;
	// Holds the container list
	private ArrayList containerList = new ArrayList();
	private ArrayList vesselCodeList;
	private ArrayList vesselNameList;

	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int OOG20;
	private int OOG40;
	private int rI20;
	private int rI40;
	private int flexi20;
	private int flexi40;
	private int imco20;
	private int imco40;
	private String dischargedate=null;
	private String unbilledQuotatioNo;
	private String caStatus;
	
	private List<Map<String, Object>> revenueList;

	public List<Map<String, Object>> getRevenueList() {
	    return revenueList;
	}

	public void setRevenueList(List<Map<String, Object>> revenueList) {
	    this.revenueList = revenueList;
	}

	public String getDischargedate() {
		return dischargedate;
	}

	public void setDischargedate(String dischargedate) {
		this.dischargedate = dischargedate;
	}

	public String getUnbilledQuotatioNo() {
		return unbilledQuotatioNo;
	}

	public void setUnbilledQuotatioNo(String unbilledQuotatioNo) {
		this.unbilledQuotatioNo = unbilledQuotatioNo;
	}
	private String vesselId;
	private String polId;
	private String podId;
	private String mlo;
	private String slotAc;
	private String weight;
	private String mh40;
	private String dh40;
	private String rh40;
	private String d120;
	private String d140;
	private String oogSlotAc;
	private String oceanFreight;
	private String remarks;
	private String containerTypeId;
	private String containerType;
	private ArrayList quantityList = new ArrayList();
	private int twenty = 0;
	private int forty = 0;
	private int totalTeus = 0;
	private String polValue;
	private String podValue;
	private String slotValue;
	private String tues20Value;
	private String tues40Value;
	private String tuesValue;
	private String prevPol;
	ArrayList totalList = new ArrayList();

	// ArrayList slotList = new ArrayList();
	ArrayList slotTotal = new ArrayList();
	ArrayList loadingList = new ArrayList();
	ArrayList portList = new ArrayList();
	private String phcAmt = null;
	private String phcNo = null;
	private String debitAmt = null;
	private String debitNo = null;
	private String creditNoteAmt = null;
	private String creditNoteNo = null;
	private String invoiceAmt = null;
	private String invoiceNo = null;
	private String quotationNO = null;
	private String giAmt = null;
	private String giNo = null;

	private boolean chkselect = false;
	private String companyCode = null;
	private String companyName = null;
	private String companyShortName = null;
	private String mlocode = null;
	private String mloShortName = null;

	private String fromDayName = null;
	private String fromMonthName = null;
	private String fromYearName = null;

	private String toDayName = null;
	private String toMonthName = null;
	private String toYearName = null;

	private String vfromDayName = null;
	private String vfromMonthName = null;
	private String vfromYearName = null;

	private String vtoDayName = null;
	private String vtoMonthName = null;
	private String vtoYearName = null;
	private String tsFlag;
	private String originalPOL;
	private String originalPOD;
	private String blNo;
	private String loadingNo;
	private String subSlotCode;
	private String subSlotName;
	private String stackCode;
	private double totalAmt = 0;
	private String shipment;
	private String exvoyage;
	private String billingTerms;
	private String tInvoiceNo;
	private double thcrev;
	private double cmbcost;
	private double jeacost;
	private double freightinvoi;
	private double firstleg;
	private double secleg;
	private Double unbilledInvoiceAmount;
	private Double first_leg;
	private Double second_leg;
	private Double third_leg;
	private Double fourth_leg;
	private Double final_leg;
	public Double getFirst_leg() {
		return first_leg;
	}

	public Double getSecond_leg() {
		return second_leg;
	}

	public Double getThird_leg() {
		return third_leg;
	}

	public Double getFourth_leg() {
		return fourth_leg;
	}

	public Double getFinal_leg() {
		return final_leg;
	}

	public void setFirst_leg(Double first_leg) {
		this.first_leg = first_leg;
	}

	public void setSecond_leg(Double second_leg) {
		this.second_leg = second_leg;
	}

	public void setThird_leg(Double third_leg) {
		this.third_leg = third_leg;
	}

	public void setFourth_leg(Double fourth_leg) {
		this.fourth_leg = fourth_leg;
	}

	public void setFinal_leg(Double final_leg) {
		this.final_leg = final_leg;
	}
	private String mloCategory;
	private String woNo;
	private String special;
	
	private String voucherDate;
	private String voucherNo;
	private String description;
	private String payerName;
	private String vesselCode;
	private String voyageId;
	private String polport;
	private String podport;
	private String usdCredit;
	private String usdDebit;
	
	
	
	public String getVoucherDate() {
		return voucherDate;
	}

	public void setVoucherDate(String voucherDate) {
		this.voucherDate = voucherDate;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPolport() {
		return polport;
	}

	public void setPolport(String polport) {
		this.polport = polport;
	}

	public String getPodport() {
		return podport;
	}

	public void setPodport(String podport) {
		this.podport = podport;
	}

	public String getUsdCredit() {
		return usdCredit;
	}

	public void setUsdCredit(String usdCredit) {
		this.usdCredit = usdCredit;
	}

	public String getUsdDebit() {
		return usdDebit;
	}

	public void setUsdDebit(String usdDebit) {
		this.usdDebit = usdDebit;
	}

	public String getMloCategory() {
		return mloCategory;
	}

	public void setMloCategory(String mloCategory) {
		this.mloCategory = mloCategory;
	}

	/**
	 * constructor for value bean
	 */
	
	public FreightManifestReportBean() {
		super();
		// TODO Auto-generated constructor stub
	}


	


	public Double getUnbilledInvoiceAmount() {
		return unbilledInvoiceAmount;
	}





	public void setUnbilledInvoiceAmount(Double unbilledInvoiceAmount) {
		this.unbilledInvoiceAmount = unbilledInvoiceAmount;
	}





	public int getMi40() {
		return mi40;
	}

	public void setMi40(int mi40) {
		this.mi40 = mi40;
	}

	public int getMi20() {
		return mi20;
	}

	public void setMi20(int mi20) {
		this.mi20 = mi20;
	}

	public int getFlexi() {
		return flexi;
	}

	public void setFlexi(int flexi) {
		this.flexi = flexi;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselName1() {
		return vesselName1;
	}

	public void setVesselName1(String vesselName1) {
		this.vesselName1 = vesselName1;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getSlotAC() {
		return slotAC;
	}

	public void setSlotAC(String slotAC) {
		this.slotAC = slotAC;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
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

	public String getPolCode() {
		return polCode;
	}

	public void setPolCode(String polCode) {
		this.polCode = polCode;
	}

	public String getPodCode() {
		return podCode;
	}

	public void setPodCode(String podCode) {
		this.podCode = podCode;
	}

	public String getSlotACCode1() {
		return slotACCode1;
	}

	public void setSlotACCode1(String slotACCode1) {
		this.slotACCode1 = slotACCode1;
	}

	public String getVesseName1() {
		return vesseName1;
	}

	public void setVesseName1(String vesseName1) {
		this.vesseName1 = vesseName1;
	}

	public String getSlotACName() {
		return slotACName;
	}

	public void setSlotACName(String slotACName) {
		this.slotACName = slotACName;
	}

	public String getSlotACCode() {
		return slotACCode;
	}

	public void setSlotACCode(String slotACCode) {
		this.slotACCode = slotACCode;
	}

	public String getSailing_dt() {
		return sailing_dt;
	}

	public void setSailing_dt(String sailing_dt) {
		this.sailing_dt = sailing_dt;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public ArrayList getSectorList() {
		return sectorList;
	}

	public void setSectorList(ArrayList sectorList) {
		this.sectorList = sectorList;
	}

	public ArrayList getSlotList() {
		return slotList;
	}

	public void setSlotList(ArrayList slotList) {
		this.slotList = slotList;
	}

	public ArrayList getPolList() {
		return polList;
	}

	public void setPolList(ArrayList polList) {
		this.polList = polList;
	}

	public String getService1() {
		return service1;
	}

	public void setService1(String service1) {
		this.service1 = service1;
	}

	public ArrayList getContainerList() {
		return containerList;
	}

	public void setContainerList(ArrayList containerList) {
		this.containerList = containerList;
	}

	public ArrayList getVesselCodeList() {
		return vesselCodeList;
	}

	public void setVesselCodeList(ArrayList vesselCodeList) {
		this.vesselCodeList = vesselCodeList;
	}

	public ArrayList getVesselNameList() {
		return vesselNameList;
	}

	public void setVesselNameList(ArrayList vesselNameList) {
		this.vesselNameList = vesselNameList;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getPolId() {
		return polId;
	}

	public void setPolId(String polId) {
		this.polId = polId;
	}

	public String getPodId() {
		return podId;
	}

	public void setPodId(String podId) {
		this.podId = podId;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getSlotAc() {
		return slotAc;
	}

	public void setSlotAc(String slotAc) {
		this.slotAc = slotAc;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getMh40() {
		return mh40;
	}

	public void setMh40(String mh40) {
		this.mh40 = mh40;
	}

	public String getDh40() {
		return dh40;
	}

	public void setDh40(String dh40) {
		this.dh40 = dh40;
	}

	public String getRh40() {
		return rh40;
	}

	public void setRh40(String rh40) {
		this.rh40 = rh40;
	}

	public String getD120() {
		return d120;
	}

	public void setD120(String d120) {
		this.d120 = d120;
	}

	public String getD140() {
		return d140;
	}

	public void setD140(String d140) {
		this.d140 = d140;
	}

	public String getOogSlotAc() {
		return oogSlotAc;
	}

	public void setOogSlotAc(String oogSlotAc) {
		this.oogSlotAc = oogSlotAc;
	}

	public String getOceanFreight() {
		return oceanFreight;
	}

	public void setOceanFreight(String oceanFreight) {
		this.oceanFreight = oceanFreight;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getContainerTypeId() {
		return containerTypeId;
	}

	public void setContainerTypeId(String containerTypeId) {
		this.containerTypeId = containerTypeId;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public ArrayList getQuantityList() {
		return quantityList;
	}

	public void setQuantityList(ArrayList quantityList) {
		this.quantityList = quantityList;
	}

	public int getTwenty() {
		return twenty;
	}

	public void setTwenty(int twenty) {
		this.twenty = twenty;
	}

	public int getForty() {
		return forty;
	}

	public void setForty(int forty) {
		this.forty = forty;
	}

	public int getTotalTeus() {
		return totalTeus;
	}

	public void setTotalTeus(int totalTeus) {
		this.totalTeus = totalTeus;
	}

	public String getPolValue() {
		return polValue;
	}

	public void setPolValue(String polValue) {
		this.polValue = polValue;
	}

	public String getPodValue() {
		return podValue;
	}

	public void setPodValue(String podValue) {
		this.podValue = podValue;
	}

	public String getSlotValue() {
		return slotValue;
	}

	public void setSlotValue(String slotValue) {
		this.slotValue = slotValue;
	}

	public String getTues20Value() {
		return tues20Value;
	}

	public void setTues20Value(String tues20Value) {
		this.tues20Value = tues20Value;
	}

	public String getTues40Value() {
		return tues40Value;
	}

	public void setTues40Value(String tues40Value) {
		this.tues40Value = tues40Value;
	}

	public String getTuesValue() {
		return tuesValue;
	}

	public void setTuesValue(String tuesValue) {
		this.tuesValue = tuesValue;
	}

	public String getPrevPol() {
		return prevPol;
	}

	public void setPrevPol(String prevPol) {
		this.prevPol = prevPol;
	}

	public ArrayList getTotalList() {
		return totalList;
	}

	public void setTotalList(ArrayList totalList) {
		this.totalList = totalList;
	}

	public ArrayList getSlotTotal() {
		return slotTotal;
	}

	public void setSlotTotal(ArrayList slotTotal) {
		this.slotTotal = slotTotal;
	}

	public ArrayList getLoadingList() {
		return loadingList;
	}

	public void setLoadingList(ArrayList loadingList) {
		this.loadingList = loadingList;
	}

	public ArrayList getPortList() {
		return portList;
	}

	public void setPortList(ArrayList portList) {
		this.portList = portList;
	}

	public String getPhcAmt() {
		return phcAmt;
	}

	public void setPhcAmt(String phcAmt) {
		this.phcAmt = phcAmt;
	}

	public String getPhcNo() {
		return phcNo;
	}

	public void setPhcNo(String phcNo) {
		this.phcNo = phcNo;
	}

	public String getDebitAmt() {
		return debitAmt;
	}

	public void setDebitAmt(String debitAmt) {
		this.debitAmt = debitAmt;
	}

	public String getDebitNo() {
		return debitNo;
	}

	public void setDebitNo(String debitNo) {
		this.debitNo = debitNo;
	}

	public String getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(String invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getQuotationNO() {
		return quotationNO;
	}

	public void setQuotationNO(String quotationNO) {
		this.quotationNO = quotationNO;
	}

	public String getGiAmt() {
		return giAmt;
	}

	public void setGiAmt(String giAmt) {
		this.giAmt = giAmt;
	}

	public String getGiNo() {
		return giNo;
	}

	public void setGiNo(String giNo) {
		this.giNo = giNo;
	}

	public boolean isChkselect() {
		return chkselect;
	}

	public void setChkselect(boolean chkselect) {
		this.chkselect = chkselect;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyShortName() {
		return companyShortName;
	}

	public void setCompanyShortName(String companyShortName) {
		this.companyShortName = companyShortName;
	}

	public String getMlocode() {
		return mlocode;
	}

	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getFromDayName() {
		return fromDayName;
	}

	public void setFromDayName(String fromDayName) {
		this.fromDayName = fromDayName;
	}

	public String getFromMonthName() {
		return fromMonthName;
	}

	public void setFromMonthName(String fromMonthName) {
		this.fromMonthName = fromMonthName;
	}

	public String getFromYearName() {
		return fromYearName;
	}

	public void setFromYearName(String fromYearName) {
		this.fromYearName = fromYearName;
	}

	public String getToDayName() {
		return toDayName;
	}

	public void setToDayName(String toDayName) {
		this.toDayName = toDayName;
	}

	public String getToMonthName() {
		return toMonthName;
	}

	public void setToMonthName(String toMonthName) {
		this.toMonthName = toMonthName;
	}

	public String getToYearName() {
		return toYearName;
	}

	public void setToYearName(String toYearName) {
		this.toYearName = toYearName;
	}

	public String getVfromDayName() {
		return vfromDayName;
	}

	public void setVfromDayName(String vfromDayName) {
		this.vfromDayName = vfromDayName;
	}

	public String getVfromMonthName() {
		return vfromMonthName;
	}

	public void setVfromMonthName(String vfromMonthName) {
		this.vfromMonthName = vfromMonthName;
	}

	public String getVfromYearName() {
		return vfromYearName;
	}

	public void setVfromYearName(String vfromYearName) {
		this.vfromYearName = vfromYearName;
	}

	public String getVtoDayName() {
		return vtoDayName;
	}

	public void setVtoDayName(String vtoDayName) {
		this.vtoDayName = vtoDayName;
	}

	public String getVtoMonthName() {
		return vtoMonthName;
	}

	public void setVtoMonthName(String vtoMonthName) {
		this.vtoMonthName = vtoMonthName;
	}

	public String getVtoYearName() {
		return vtoYearName;
	}

	public void setVtoYearName(String vtoYearName) {
		this.vtoYearName = vtoYearName;
	}

	@Override
	public String toString() {
		return slotValue;
	}

	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	public int getOOG20() {
		return OOG20;
	}

	public void setOOG20(int oOG20) {
		OOG20 = oOG20;
	}

	public int getOOG40() {
		return OOG40;
	}

	public void setOOG40(int oOG40) {
		OOG40 = oOG40;
	}

	public int getrI20() {
		return rI20;
	}

	public void setrI20(int rI20) {
		this.rI20 = rI20;
	}

	public int getrI40() {
		return rI40;
	}

	public void setrI40(int rI40) {
		this.rI40 = rI40;
	}

	public String getTsFlag() {
		return tsFlag;
	}

	public void setTsFlag(String tsFlag) {
		this.tsFlag = tsFlag;
	}

	public int getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	public int getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	public int getImco20() {
		return imco20;
	}

	public void setImco20(int imco20) {
		this.imco20 = imco20;
	}

	public int getImco40() {
		return imco40;
	}

	public void setImco40(int imco40) {
		this.imco40 = imco40;
	}

	public String getOriginalPOL() {
		return originalPOL;
	}

	public void setOriginalPOL(String originalPOL) {
		this.originalPOL = originalPOL;
	}

	public String getOriginalPOD() {
		return originalPOD;
	}

	public void setOriginalPOD(String originalPOD) {
		this.originalPOD = originalPOD;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getLoadingNo() {
		return loadingNo;
	}

	public void setLoadingNo(String loadingNo) {
		this.loadingNo = loadingNo;
	}

	public String getSubSlotCode() {
		return subSlotCode;
	}

	public void setSubSlotCode(String subSlotCode) {
		this.subSlotCode = subSlotCode;
	}

	public String getSubSlotName() {
		return subSlotName;
	}

	public void setSubSlotName(String subSlotName) {
		this.subSlotName = subSlotName;
	}

	public String getStackCode() {
		return stackCode;
	}

	public void setStackCode(String stackCode) {
		this.stackCode = stackCode;
	}

	public double getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(double totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public String getCreditNoteAmt() {
		return creditNoteAmt;
	}

	public void setCreditNoteAmt(String creditNoteAmt) {
		this.creditNoteAmt = creditNoteAmt;
	}

	public String getCreditNoteNo() {
		return creditNoteNo;
	}

	public void setCreditNoteNo(String creditNoteNo) {
		this.creditNoteNo = creditNoteNo;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}

	public String gettInvoiceNo() {
		return tInvoiceNo;
	}

	public void settInvoiceNo(String tInvoiceNo) {
		this.tInvoiceNo = tInvoiceNo;
	}

	public double getThcrev() {
		return thcrev;
	}

	public void setThcrev(double thcrev) {
		this.thcrev = thcrev;
	}

	public double getCmbcost() {
		return cmbcost;
	}

	public void setCmbcost(double cmbcost) {
		this.cmbcost = cmbcost;
	}

	public double getJeacost() {
		return jeacost;
	}

	public void setJeacost(double jeacost) {
		this.jeacost = jeacost;
	}

	public double getFreightinvoi() {
		return freightinvoi;
	}

	public void setFreightinvoi(double freightinvoi) {
		this.freightinvoi = freightinvoi;
	}

	public double getFirstleg() {
		return firstleg;
	}

	public void setFirstleg(double firstleg) {
		this.firstleg = firstleg;
	}

	public double getSecleg() {
		return secleg;
	}

	public void setSecleg(double secleg) {
		this.secleg = secleg;
	}





	public String getInvoiceDt() {
		return invoiceDt;
	}





	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}





	public String getDischargeDate() {
		return dischargeDate;
	}





	public void setDischargeDate(String dischargeDate) {
		this.dischargeDate = dischargeDate;
	}





	public String getCheckDischargeDate() {
		return checkDischargeDate;
	}





	public void setCheckDischargeDate(String checkDischargeDate) {
		this.checkDischargeDate = checkDischargeDate;
	}

	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public String getCaReqNo() {
		return caReqNo;
	}

	public void setCaReqNo(String caReqNo) {
		this.caReqNo = caReqNo;
	}

	public String getCaStatus() {
		return caStatus;
	}

	public void setCaStatus(String caStatus) {
		this.caStatus = caStatus;
	}



	

	

	





 

	

	

}
