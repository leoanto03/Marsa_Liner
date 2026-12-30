package com.feedertech.finance.invoice.dfPurchaseLoad;

import java.util.List;

public class DFPurchaseLoadBean {

	private String voyage_id;
	private String sector_id;
	private String startport;
	private String mlo;
	private String slot;
	private String subslot;
	private String dueDate;
	private String saildate;
	private String quotation_no;
	private String createdby;
	private String remarks;
	private String invoice_no;
	private double inv_amount;
	private String invoiceDt;
	// DF EXCESS LOADING REPORT START
	private String vessel;
	private String voyageid;	
	private String pol;
	private String sectorid;
	private String customer;
	private String excessmtteus;
	private String mtrate;
	private String excessladenteus;
	private String ladenrate;
	private String excessmtdfamt;
	private String excesslddfamt;
	private String dfsailingdate;
	private String fromDate;
	private String toDate;
	private String pod;
	private String df_teus;
	private String mt_teus;
	private String loadingMtyTeus;
	private String loadingladentues;
	private List<DFPurchaseLoadBean> rowList;
	private String payer;
	private String currency;
	private String exrate;
	private String blno;
	private String tcamount;
	private String loadingid;
	private String invoiced;
	private boolean quoteFlag; 
	private String giInv;
	private String excessInv;
	private String m20;
	private String m40;
	private String m45;
	private String d20;
	private String d40;
	private String d45;
	private String r20;
	private String r40;
	private String imco_20;
	private String imco_40;
	private String imco51_20;
	private String imco51_40;
	private String flexi_20;
	private String flexi_40;
	private String loadteus;
	private String loadtons;
	private String slotLoss;
	private String week;
	private String supplier;
	private String accountCode;
	private double prov_amount;
	private String exc_jv_number;
	private String jv_number;
	private String jvDate;
	private String chargeflag;
	private String chargeflag1;
	private String exc_quotation_no;
	private String draftFlag;
	private String draftFlag1;
	private String changeDF;
	private String changeExDf;
	
	// DF EXCESS LOADING REPORT END
	
	

	public String getVessel() {
		return vessel;
	}

	public String getDraftFlag() {
		return draftFlag;
	}

	public void setDraftFlag(String draftFlag) {
		this.draftFlag = draftFlag;
	}

	public String getDraftFlag1() {
		return draftFlag1;
	}

	public void setDraftFlag1(String draftFlag1) {
		this.draftFlag1 = draftFlag1;
	}

	public String getChangeDF() {
		return changeDF;
	}

	public void setChangeDF(String changeDF) {
		this.changeDF = changeDF;
	}

	public String getChangeExDf() {
		return changeExDf;
	}

	public void setChangeExDf(String changeExDf) {
		this.changeExDf = changeExDf;
	}

	public String getChargeflag1() {
		return chargeflag1;
	}

	public void setChargeflag1(String chargeflag1) {
		this.chargeflag1 = chargeflag1;
	}

	public String getExc_quotation_no() {
		return exc_quotation_no;
	}

	public void setExc_quotation_no(String exc_quotation_no) {
		this.exc_quotation_no = exc_quotation_no;
	}

	public String getChargeflag() {
		return chargeflag;
	}

	public void setChargeflag(String chargeflag) {
		this.chargeflag = chargeflag;
	}

	public double getProv_amount() {
		return prov_amount;
	}

	public void setProv_amount(double prov_amount) {
		this.prov_amount = prov_amount;
	}

	public String getExc_jv_number() {
		return exc_jv_number;
	}

	public void setExc_jv_number(String exc_jv_number) {
		this.exc_jv_number = exc_jv_number;
	}

	public String getJv_number() {
		return jv_number;
	}

	public void setJv_number(String jv_number) {
		this.jv_number = jv_number;
	}

	public String getJvDate() {
		return jvDate;
	}

	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
	}

	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}

	public String getWeek() {
		return week;
	}

	public void setWeek(String week) {
		this.week = week;
	}

	public double getInv_amount() {
		return inv_amount;
	}

	public void setInv_amount(double inv_amount) {
		this.inv_amount = inv_amount;
	}

	public String getInvoiceDt() {
		return invoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}

	public String getM20() {
		return m20;
	}

	public void setM20(String m20) {
		this.m20 = m20;
	}

	public String getM40() {
		return m40;
	}

	public void setM40(String m40) {
		this.m40 = m40;
	}

	public String getM45() {
		return m45;
	}

	public void setM45(String m45) {
		this.m45 = m45;
	}

	public String getD20() {
		return d20;
	}

	public void setD20(String d20) {
		this.d20 = d20;
	}

	public String getD40() {
		return d40;
	}

	public void setD40(String d40) {
		this.d40 = d40;
	}

	public String getD45() {
		return d45;
	}

	public void setD45(String d45) {
		this.d45 = d45;
	}

	public String getR20() {
		return r20;
	}

	public void setR20(String r20) {
		this.r20 = r20;
	}

	public String getR40() {
		return r40;
	}

	public void setR40(String r40) {
		this.r40 = r40;
	}

	public String getImco_20() {
		return imco_20;
	}

	public void setImco_20(String imco_20) {
		this.imco_20 = imco_20;
	}

	public String getImco_40() {
		return imco_40;
	}

	public void setImco_40(String imco_40) {
		this.imco_40 = imco_40;
	}

	public String getImco51_20() {
		return imco51_20;
	}

	public void setImco51_20(String imco51_20) {
		this.imco51_20 = imco51_20;
	}

	public String getImco51_40() {
		return imco51_40;
	}

	public void setImco51_40(String imco51_40) {
		this.imco51_40 = imco51_40;
	}

	public String getFlexi_20() {
		return flexi_20;
	}

	public void setFlexi_20(String flexi_20) {
		this.flexi_20 = flexi_20;
	}

	public String getFlexi_40() {
		return flexi_40;
	}

	public void setFlexi_40(String flexi_40) {
		this.flexi_40 = flexi_40;
	}

	public String getLoadteus() {
		return loadteus;
	}

	public void setLoadteus(String loadteus) {
		this.loadteus = loadteus;
	}

	public String getLoadtons() {
		return loadtons;
	}

	public void setLoadtons(String loadtons) {
		this.loadtons = loadtons;
	}

	public String getSlotLoss() {
		return slotLoss;
	}

	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}

	public String getGiInv() {
		return giInv;
	}

	public void setGiInv(String giInv) {
		this.giInv = giInv;
	}

	public String getExcessInv() {
		return excessInv;
	}

	public void setExcessInv(String excessInv) {
		this.excessInv = excessInv;
	}

	public boolean isQuoteFlag() {
		return quoteFlag;
	}

	public void setQuoteFlag(boolean quoteFlag) {
		this.quoteFlag = quoteFlag;
	}

	public String getInvoiced() {
		return invoiced;
	}

	public void setInvoiced(String invoiced) {
		this.invoiced = invoiced;
	}

	public String getLoadingid() {
		return loadingid;
	}

	public void setLoadingid(String loadingid) {
		this.loadingid = loadingid;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getBlno() {
		return blno;
	}

	public void setBlno(String blno) {
		this.blno = blno;
	}

	public String getTcamount() {
		return tcamount;
	}

	public void setTcamount(String tcamount) {
		this.tcamount = tcamount;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public List<DFPurchaseLoadBean> getRowList() {
		return rowList;
	}

	public void setRowList(List<DFPurchaseLoadBean> rowList) {
		this.rowList = rowList;
	}

	public String getLoadingMtyTeus() {
		return loadingMtyTeus;
	}

	public void setLoadingMtyTeus(String loadingMtyTeus) {
		this.loadingMtyTeus = loadingMtyTeus;
	}

	public String getLoadingladentues() {
		return loadingladentues;
	}

	public void setLoadingladentues(String loadingladentues) {
		this.loadingladentues = loadingladentues;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getDf_teus() {
		return df_teus;
	}

	public void setDf_teus(String df_teus) {
		this.df_teus = df_teus;
	}

	public String getMt_teus() {
		return mt_teus;
	}

	public void setMt_teus(String mt_teus) {
		this.mt_teus = mt_teus;
	}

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

	public String getDfsailingdate() {
		return dfsailingdate;
	}

	public void setDfsailingdate(String dfsailingdate) {
		this.dfsailingdate = dfsailingdate;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyageid() {
		return voyageid;
	}

	public void setVoyageid(String voyageid) {
		this.voyageid = voyageid;
	}

	public String getSectorid() {
		return sectorid;
	}

	public void setSectorid(String sectorid) {
		this.sectorid = sectorid;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getExcessmtteus() {
		return excessmtteus;
	}

	public void setExcessmtteus(String excessmtteus) {
		this.excessmtteus = excessmtteus;
	}

	public String getMtrate() {
		return mtrate;
	}

	public void setMtrate(String mtrate) {
		this.mtrate = mtrate;
	}

	public String getExcessladenteus() {
		return excessladenteus;
	}

	public void setExcessladenteus(String excessladenteus) {
		this.excessladenteus = excessladenteus;
	}

	public String getLadenrate() {
		return ladenrate;
	}

	public void setLadenrate(String ladenrate) {
		this.ladenrate = ladenrate;
	}

	public String getExcessmtdfamt() {
		return excessmtdfamt;
	}

	public void setExcessmtdfamt(String excessmtdfamt) {
		this.excessmtdfamt = excessmtdfamt;
	}

	public String getExcesslddfamt() {
		return excesslddfamt;
	}

	public void setExcesslddfamt(String excesslddfamt) {
		this.excesslddfamt = excesslddfamt;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getInvoice_no() {
		return invoice_no;
	}

	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getQuotation_no() {
		return quotation_no;
	}

	public void setQuotation_no(String quotation_no) {
		this.quotation_no = quotation_no;
	}

	public String getVoyage_id() {
		return voyage_id;
	}

	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	public String getSector_id() {
		return sector_id;
	}

	public void setSector_id(String sector_id) {
		this.sector_id = sector_id;
	}

	public String getStartport() {
		return startport;
	}

	public void setStartport(String startport) {
		this.startport = startport;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getSaildate() {
		return saildate;
	}

	public void setSaildate(String saildate) {
		this.saildate = saildate;
	}

	public String getExrate() {
		return exrate;
	}

	public void setExrate(String exrate) {
		this.exrate = exrate;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

}
