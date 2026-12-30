package com.feedertech.operations.loading.finalloadingsummary;

import java.util.ArrayList;

public class FinalLoadingSummaryReportBean {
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
	private String vesseName1 = null;
	private String slotACName = null;
	private String slotACCode = null;
	private String sailing_dt = null;
	private String sectorCode = null;
	private String sectorName = null;
	private ArrayList sectorList;
	private ArrayList slotList;
	private ArrayList polList;
	private String service1 = null;
	// Holds the container list
	private ArrayList containerList = new ArrayList();
	private ArrayList vesselCodeList;
	private ArrayList vesselNameList;

	// hidden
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

}
