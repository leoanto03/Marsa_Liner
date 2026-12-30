package com.feedertech.finance.transaction.freightmanifest;

import java.util.ArrayList;
import java.util.List;

public class FreightManifestBean {
	private String portcode;
	private String status;
	private String dischargedate;
	private String unbilledQuotatioNo;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	private String pol;
	private String vesselId;
	private String voyageId;
	private String vesselName;
	private String mode;
	private String pod;
	private String voyageNo;
	private String slotId;
	private String slotAc;
	private String subSlotCode;
	private String sectorId;
	private String sectorName;
	private String mloId;
	private String mloName;
	private String mloShortName;
	private String sailingFromDate;
	private String sailingToDate;
	private String voucherFromDate;
	private String voucherToDate;
	private String id;
	private String text;
	private String filename;
	private List<String> polList;
	private List<String> podList;
	private Double unbilledInvoiceAmount;
	private String invoiceNo;
	private String quotation;
	private String debitnoteNo;
	
	///newly added by balaji for RR
	private ArrayList<FreightManifestBean> voyageName;
	private ArrayList<FreightManifestBean> vesselid;
	private double vesselAllocationTeus;
	private double vesselTotalWeight;
	private double vesselTotalCap;
	private double vesselAllocationTeusPer;
	private double vesselAllocationMtPer;
	private double  totalAvgTeus;
	private double  totalAvgMt;
	private double  totalteuscoastal;
	private double  revperteucoastal;
	private double  invamtusdcoastal;
	private double dfGiInvAmt;
	private double swapRev;
	private double  totalteusexim;
	private double  MTteusexim;
	private double  invamtusdexim;
	private double  revperteuexim;
	private double  revpermtcoastal;
	private double  revpermtexim;
	private double  mtteuscoastal;
	private double  eximdfteus;
	private double  eximdfmt;
	private double  dfrev;
	private double  dfTuesGfs;
	private double  dfweightGfs;
	private double  dfrevGfs;
	private double  revperteueximdf;
	private double  revpermteximdf;
	private double  revperteueximGfsdf;
	private double  revpermteximGfsdf;
	private double emptyTeus;
	private double emptyweight;
	private double  coastaleximTues;
	private double coastaleximweight;
	private double coastaleximrev;
	private double  revperteucoastalexim;
	private double  revpermtcoastalexim;
	private double  totalMtPol;
	private double  totalTeusPol;
	private double  unbilled;
	private double  billedRev;
	private double  unbilledGST;
	private double  eximRevGST;
	private double coastalLaden;
	private double coastalemptyTeus;
	private double feederEmpty;
	private double feederLaden;
	private double totalRev;
	private double exchangeRate;
	private double feederLaden20;
	private double feederLaden40;
	private double feederemptyTeus20;
	private double feederemptyTeus40;
	private double coastalLaden20;
	private double coastalLaden40;
	private double coastalemptyTeus20;
	private double coastalemptyTeus40;
	private double coastaleximLaden20;
	private double coastaleximLaden40;
	private double coastaleximemptyTeus20;
	private double coastaleximemptyTeus40;
	private double coastalrev;
	private double eximrev;
	private double eximFeederinvamt;
	private double swaprev;
	private double FeederDfRev;
	private double creditAmt;
	private double debitAmt;
	private String narration;
	private String loadingNumber;
	private String blNo;
	private String quotationNo;
	
	private double coastalemptyteus20;
	private double coastalemptyteus40;
	private double swapempty20;
	private double swapempty40;
	private double swapladen20;
	private double swapladen40;
	
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getQuotation() {
		return quotation;
	}

	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}

	public Double getUnbilledInvoiceAmount() {
		return unbilledInvoiceAmount;
	}

	public void setUnbilledInvoiceAmount(Double unbilledInvoiceAmount) {
		this.unbilledInvoiceAmount = unbilledInvoiceAmount;
	}

	public String getPortcode() {
		return portcode;
	}

	public void setPortcode(String portcode) {
		this.portcode = portcode;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getSlotId() {
		return slotId;
	}

	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}

	public String getSlotAc() {
		return slotAc;
	}

	public void setSlotAc(String slotAc) {
		this.slotAc = slotAc;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getMloId() {
		return mloId;
	}

	public void setMloId(String mloId) {
		this.mloId = mloId;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getSailingFromDate() {
		return sailingFromDate;
	}

	public void setSailingFromDate(String sailingFromDate) {
		this.sailingFromDate = sailingFromDate;
	}

	public String getSailingToDate() {
		return sailingToDate;
	}

	public void setSailingToDate(String sailingToDate) {
		this.sailingToDate = sailingToDate;
	}

	public String getVoucherFromDate() {
		return voucherFromDate;
	}

	public void setVoucherFromDate(String voucherFromDate) {
		this.voucherFromDate = voucherFromDate;
	}

	public String getVoucherToDate() {
		return voucherToDate;
	}

	public void setVoucherToDate(String voucherToDate) {
		this.voucherToDate = voucherToDate;
	}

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

	public List<String> getPolList() {
		return polList;
	}

	public void setPolList(List<String> polList) {
		this.polList = polList;
	}

	public List<String> getPodList() {
		return podList;
	}

	public void setPodList(List<String> podList) {
		this.podList = podList;
	}

	public String getSubSlotCode() {
		return subSlotCode;
	}

	public void setSubSlotCode(String subSlotCode) {
		this.subSlotCode = subSlotCode;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getDebitnoteNo() {
		return debitnoteNo;
	}

	public void setDebitnoteNo(String debitnoteNo) {
		this.debitnoteNo = debitnoteNo;
	}

	public double getVesselAllocationTeus() {
		return vesselAllocationTeus;
	}

	public void setVesselAllocationTeus(double vesselAllocationTeus) {
		this.vesselAllocationTeus = vesselAllocationTeus;
	}

	public double getVesselTotalWeight() {
		return vesselTotalWeight;
	}

	public void setVesselTotalWeight(double vesselTotalWeight) {
		this.vesselTotalWeight = vesselTotalWeight;
	}

	public double getVesselTotalCap() {
		return vesselTotalCap;
	}

	public void setVesselTotalCap(double vesselTotalCap) {
		this.vesselTotalCap = vesselTotalCap;
	}

	public double getVesselAllocationTeusPer() {
		return vesselAllocationTeusPer;
	}

	public void setVesselAllocationTeusPer(double vesselAllocationTeusPer) {
		this.vesselAllocationTeusPer = vesselAllocationTeusPer;
	}

	public double getVesselAllocationMtPer() {
		return vesselAllocationMtPer;
	}

	public void setVesselAllocationMtPer(double vesselAllocationMtPer) {
		this.vesselAllocationMtPer = vesselAllocationMtPer;
	}

	public double getTotalAvgTeus() {
		return totalAvgTeus;
	}

	public void setTotalAvgTeus(double totalAvgTeus) {
		this.totalAvgTeus = totalAvgTeus;
	}

	public double getTotalAvgMt() {
		return totalAvgMt;
	}

	public void setTotalAvgMt(double totalAvgMt) {
		this.totalAvgMt = totalAvgMt;
	}

	public double getTotalteuscoastal() {
		return totalteuscoastal;
	}

	public void setTotalteuscoastal(double totalteuscoastal) {
		this.totalteuscoastal = totalteuscoastal;
	}

	public double getRevperteucoastal() {
		return revperteucoastal;
	}

	public void setRevperteucoastal(double revperteucoastal) {
		this.revperteucoastal = revperteucoastal;
	}

	public double getInvamtusdcoastal() {
		return invamtusdcoastal;
	}

	public void setInvamtusdcoastal(double invamtusdcoastal) {
		this.invamtusdcoastal = invamtusdcoastal;
	}

	public double getDfGiInvAmt() {
		return dfGiInvAmt;
	}

	public void setDfGiInvAmt(double dfGiInvAmt) {
		this.dfGiInvAmt = dfGiInvAmt;
	}

	public double getSwapRev() {
		return swapRev;
	}

	public void setSwapRev(double swapRev) {
		this.swapRev = swapRev;
	}

	public double getTotalteusexim() {
		return totalteusexim;
	}

	public void setTotalteusexim(double totalteusexim) {
		this.totalteusexim = totalteusexim;
	}

	public double getMTteusexim() {
		return MTteusexim;
	}

	public void setMTteusexim(double mTteusexim) {
		MTteusexim = mTteusexim;
	}

	public double getInvamtusdexim() {
		return invamtusdexim;
	}

	public void setInvamtusdexim(double invamtusdexim) {
		this.invamtusdexim = invamtusdexim;
	}

	public double getRevperteuexim() {
		return revperteuexim;
	}

	public void setRevperteuexim(double revperteuexim) {
		this.revperteuexim = revperteuexim;
	}

	public double getRevpermtcoastal() {
		return revpermtcoastal;
	}

	public void setRevpermtcoastal(double revpermtcoastal) {
		this.revpermtcoastal = revpermtcoastal;
	}

	public double getRevpermtexim() {
		return revpermtexim;
	}

	public void setRevpermtexim(double revpermtexim) {
		this.revpermtexim = revpermtexim;
	}

	public double getMtteuscoastal() {
		return mtteuscoastal;
	}

	public void setMtteuscoastal(double mtteuscoastal) {
		this.mtteuscoastal = mtteuscoastal;
	}

	public double getEximdfteus() {
		return eximdfteus;
	}

	public void setEximdfteus(double eximdfteus) {
		this.eximdfteus = eximdfteus;
	}

	public double getEximdfmt() {
		return eximdfmt;
	}

	public void setEximdfmt(double eximdfmt) {
		this.eximdfmt = eximdfmt;
	}

	public double getDfrev() {
		return dfrev;
	}

	public void setDfrev(double dfrev) {
		this.dfrev = dfrev;
	}

	public double getDfTuesGfs() {
		return dfTuesGfs;
	}

	public void setDfTuesGfs(double dfTuesGfs) {
		this.dfTuesGfs = dfTuesGfs;
	}

	public double getDfweightGfs() {
		return dfweightGfs;
	}

	public void setDfweightGfs(double dfweightGfs) {
		this.dfweightGfs = dfweightGfs;
	}

	public double getDfrevGfs() {
		return dfrevGfs;
	}

	public void setDfrevGfs(double dfrevGfs) {
		this.dfrevGfs = dfrevGfs;
	}

	public double getRevperteueximdf() {
		return revperteueximdf;
	}

	public void setRevperteueximdf(double revperteueximdf) {
		this.revperteueximdf = revperteueximdf;
	}

	public double getRevpermteximdf() {
		return revpermteximdf;
	}

	public void setRevpermteximdf(double revpermteximdf) {
		this.revpermteximdf = revpermteximdf;
	}

	public double getRevperteueximGfsdf() {
		return revperteueximGfsdf;
	}

	public void setRevperteueximGfsdf(double revperteueximGfsdf) {
		this.revperteueximGfsdf = revperteueximGfsdf;
	}

	public double getRevpermteximGfsdf() {
		return revpermteximGfsdf;
	}

	public void setRevpermteximGfsdf(double revpermteximGfsdf) {
		this.revpermteximGfsdf = revpermteximGfsdf;
	}

	public double getEmptyTeus() {
		return emptyTeus;
	}

	public void setEmptyTeus(double emptyTeus) {
		this.emptyTeus = emptyTeus;
	}

	public double getEmptyweight() {
		return emptyweight;
	}

	public void setEmptyweight(double emptyweight) {
		this.emptyweight = emptyweight;
	}

	public double getCoastaleximTues() {
		return coastaleximTues;
	}

	public void setCoastaleximTues(double coastaleximTues) {
		this.coastaleximTues = coastaleximTues;
	}

	public double getCoastaleximweight() {
		return coastaleximweight;
	}

	public void setCoastaleximweight(double coastaleximweight) {
		this.coastaleximweight = coastaleximweight;
	}

	public double getCoastaleximrev() {
		return coastaleximrev;
	}

	public void setCoastaleximrev(double coastaleximrev) {
		this.coastaleximrev = coastaleximrev;
	}

	public double getRevperteucoastalexim() {
		return revperteucoastalexim;
	}

	public void setRevperteucoastalexim(double revperteucoastalexim) {
		this.revperteucoastalexim = revperteucoastalexim;
	}

	public double getRevpermtcoastalexim() {
		return revpermtcoastalexim;
	}

	public void setRevpermtcoastalexim(double revpermtcoastalexim) {
		this.revpermtcoastalexim = revpermtcoastalexim;
	}

	public double getTotalMtPol() {
		return totalMtPol;
	}

	public void setTotalMtPol(double totalMtPol) {
		this.totalMtPol = totalMtPol;
	}

	public double getTotalTeusPol() {
		return totalTeusPol;
	}

	public void setTotalTeusPol(double totalTeusPol) {
		this.totalTeusPol = totalTeusPol;
	}

	public double getUnbilled() {
		return unbilled;
	}

	public void setUnbilled(double unbilled) {
		this.unbilled = unbilled;
	}

	public double getBilledRev() {
		return billedRev;
	}

	public void setBilledRev(double billedRev) {
		this.billedRev = billedRev;
	}

	public double getUnbilledGST() {
		return unbilledGST;
	}

	public void setUnbilledGST(double unbilledGST) {
		this.unbilledGST = unbilledGST;
	}

	public double getEximRevGST() {
		return eximRevGST;
	}

	public void setEximRevGST(double eximRevGST) {
		this.eximRevGST = eximRevGST;
	}

	public double getCoastalLaden() {
		return coastalLaden;
	}

	public void setCoastalLaden(double coastalLaden) {
		this.coastalLaden = coastalLaden;
	}

	public double getCoastalemptyTeus() {
		return coastalemptyTeus;
	}

	public void setCoastalemptyTeus(double coastalemptyTeus) {
		this.coastalemptyTeus = coastalemptyTeus;
	}

	public double getFeederEmpty() {
		return feederEmpty;
	}

	public void setFeederEmpty(double feederEmpty) {
		this.feederEmpty = feederEmpty;
	}

	public double getFeederLaden() {
		return feederLaden;
	}

	public void setFeederLaden(double feederLaden) {
		this.feederLaden = feederLaden;
	}

	public double getTotalRev() {
		return totalRev;
	}

	public void setTotalRev(double totalRev) {
		this.totalRev = totalRev;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public double getFeederLaden20() {
		return feederLaden20;
	}

	public void setFeederLaden20(double feederLaden20) {
		this.feederLaden20 = feederLaden20;
	}

	public double getFeederLaden40() {
		return feederLaden40;
	}

	public void setFeederLaden40(double feederLaden40) {
		this.feederLaden40 = feederLaden40;
	}

	public double getFeederemptyTeus20() {
		return feederemptyTeus20;
	}

	public void setFeederemptyTeus20(double feederemptyTeus20) {
		this.feederemptyTeus20 = feederemptyTeus20;
	}

	public double getFeederemptyTeus40() {
		return feederemptyTeus40;
	}

	public void setFeederemptyTeus40(double feederemptyTeus40) {
		this.feederemptyTeus40 = feederemptyTeus40;
	}

	public double getCoastalLaden20() {
		return coastalLaden20;
	}

	public void setCoastalLaden20(double coastalLaden20) {
		this.coastalLaden20 = coastalLaden20;
	}

	public double getCoastalLaden40() {
		return coastalLaden40;
	}

	public void setCoastalLaden40(double coastalLaden40) {
		this.coastalLaden40 = coastalLaden40;
	}

	public double getCoastalemptyTeus20() {
		return coastalemptyTeus20;
	}

	public void setCoastalemptyTeus20(double coastalemptyTeus20) {
		this.coastalemptyTeus20 = coastalemptyTeus20;
	}

	public double getCoastalemptyTeus40() {
		return coastalemptyTeus40;
	}

	public void setCoastalemptyTeus40(double coastalemptyTeus40) {
		this.coastalemptyTeus40 = coastalemptyTeus40;
	}

	public double getCoastaleximLaden20() {
		return coastaleximLaden20;
	}

	public void setCoastaleximLaden20(double coastaleximLaden20) {
		this.coastaleximLaden20 = coastaleximLaden20;
	}

	public double getCoastaleximLaden40() {
		return coastaleximLaden40;
	}

	public void setCoastaleximLaden40(double coastaleximLaden40) {
		this.coastaleximLaden40 = coastaleximLaden40;
	}

	public double getCoastaleximemptyTeus20() {
		return coastaleximemptyTeus20;
	}

	public void setCoastaleximemptyTeus20(double coastaleximemptyTeus20) {
		this.coastaleximemptyTeus20 = coastaleximemptyTeus20;
	}

	public double getCoastaleximemptyTeus40() {
		return coastaleximemptyTeus40;
	}

	public void setCoastaleximemptyTeus40(double coastaleximemptyTeus40) {
		this.coastaleximemptyTeus40 = coastaleximemptyTeus40;
	}

	public double getCoastalrev() {
		return coastalrev;
	}

	public void setCoastalrev(double coastalrev) {
		this.coastalrev = coastalrev;
	}

	public double getEximrev() {
		return eximrev;
	}

	public void setEximrev(double eximrev) {
		this.eximrev = eximrev;
	}

	public double getEximFeederinvamt() {
		return eximFeederinvamt;
	}

	public void setEximFeederinvamt(double eximFeederinvamt) {
		this.eximFeederinvamt = eximFeederinvamt;
	}

	public double getSwaprev() {
		return swaprev;
	}

	public void setSwaprev(double swaprev) {
		this.swaprev = swaprev;
	}

	public double getFeederDfRev() {
		return FeederDfRev;
	}

	public void setFeederDfRev(double feederDfRev) {
		FeederDfRev = feederDfRev;
	}

	public double getCreditAmt() {
		return creditAmt;
	}

	public void setCreditAmt(double creditAmt) {
		this.creditAmt = creditAmt;
	}

	public double getDebitAmt() {
		return debitAmt;
	}

	public void setDebitAmt(double debitAmt) {
		this.debitAmt = debitAmt;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getLoadingNumber() {
		return loadingNumber;
	}

	public void setLoadingNumber(String loadingNumber) {
		this.loadingNumber = loadingNumber;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public double getCoastalemptyteus20() {
		return coastalemptyteus20;
	}

	public void setCoastalemptyteus20(double coastalemptyteus20) {
		this.coastalemptyteus20 = coastalemptyteus20;
	}

	public double getCoastalemptyteus40() {
		return coastalemptyteus40;
	}

	public void setCoastalemptyteus40(double coastalemptyteus40) {
		this.coastalemptyteus40 = coastalemptyteus40;
	}

	public double getSwapempty20() {
		return swapempty20;
	}

	public void setSwapempty20(double swapempty20) {
		this.swapempty20 = swapempty20;
	}

	public double getSwapempty40() {
		return swapempty40;
	}

	public void setSwapempty40(double swapempty40) {
		this.swapempty40 = swapempty40;
	}

	public double getSwapladen20() {
		return swapladen20;
	}

	public void setSwapladen20(double swapladen20) {
		this.swapladen20 = swapladen20;
	}

	public double getSwapladen40() {
		return swapladen40;
	}

	public void setSwapladen40(double swapladen40) {
		this.swapladen40 = swapladen40;
	}

	public ArrayList<FreightManifestBean> getVoyageName() {
		return voyageName;
	}

	public void setVoyageName(ArrayList<FreightManifestBean> voyageName) {
		this.voyageName = voyageName;
	}

	public ArrayList<FreightManifestBean> getVesselid() {
		return vesselid;
	}

	public void setVesselid(ArrayList<FreightManifestBean> vesselid) {
		this.vesselid = vesselid;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

}
