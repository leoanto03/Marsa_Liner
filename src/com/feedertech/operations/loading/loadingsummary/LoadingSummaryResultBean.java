package com.feedertech.operations.loading.loadingsummary;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class LoadingSummaryResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 645007645361946003L;

	private List<LoadingSummaryBean> addLoadingSummary;
	private List<LoadingSummaryCorrectionBean> getcorrectionList;
	private List<LoadingSummaryCorrectionBean> getPendingList;
	private List<LoadingSummarySlotBean> slotLoadingSummary;
	private List<LoadingSummaryCorrectionBean> lforexcel;
	private List<LoadingSummarySlotBean> slotPortLoadingSummary;
	private List<LoadingSummarySlotIterateBean> printslotIterateBeanExport;
	private List<LoadingSummarySlotBean> printslotSubTotalExport;
	private List vesselList;
	private List voyageList;
	private String vessel;
	private String vesselName;
	private String voyage;
	private String pol;
	private String sailingDate;
	private String companyCode;
	private String mloName;

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	private boolean isExistSailingDate;
	private int countDays;
	private List listLoadingSummaryDetails;
	private List slotList;
	private List subslotList;
	private List custList;
	private List<ReportHeaderBean> headerList;
	private List<LoadingSummaryBean> listPolList;
	private List<LoadingSummaryBean> listPodList;
	private List<LoadingSummaryCorrectionBean> alLoadingSummaryCorrectionBeansBean; 
	private List<LoadingSummarySlotNtApBean> slotWiseDetails;
	private List<LoadingSummarySlotBean> subTotalslotWiseDetails;
	private boolean partialApprove;
	private boolean finalApprpve;
	private Boolean voyageAlert;

	/**
	 * @return the vesselList
	 */
	public List getVesselList() {
		return vesselList;
	}

	/**
	 * @param vesselList
	 *            the vesselList to set
	 */
	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	/**
	 * @return the voyageList
	 */
	public List getVoyageList() {
		return voyageList;
	}

	/**
	 * @param voyageList
	 *            the voyageList to set
	 */
	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	/**
	 * @return the addLoadingSummary
	 */
	public List<LoadingSummaryBean> getAddLoadingSummary() {
		return addLoadingSummary;
	}

	/**
	 * @param addLoadingSummary
	 *            the addLoadingSummary to set
	 */
	public void setAddLoadingSummary(List<LoadingSummaryBean> addLoadingSummary) {
		this.addLoadingSummary = addLoadingSummary;
	}

	/**
	 * @return the sailingDate
	 */
	public String getSailingDate() {
		return sailingDate;
	}

	/**
	 * @param sailingDate
	 *            the sailingDate to set
	 */
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	/**
	 * @return the countDays
	 */
	public int getCountDays() {
		return countDays;
	}

	/**
	 * @param countDays
	 *            the countDays to set
	 */
	public void setCountDays(int countDays) {
		this.countDays = countDays;
	}

	/**
	 * @return the serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * @return the listLoadingSummaryDetails
	 */
	public List getListLoadingSummaryDetails() {
		return listLoadingSummaryDetails;
	}

	/**
	 * @return the vessel
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @param vessel
	 *            the vessel to set
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @return the voyage
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @param voyage
	 *            the voyage to set
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/**
	 * @return the pol
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @param pol
	 *            the pol to set
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @param listLoadingSummaryDetails
	 *            the listLoadingSummaryDetails to set
	 */
	public void setListLoadingSummaryDetails(List listLoadingSummaryDetails) {
		this.listLoadingSummaryDetails = listLoadingSummaryDetails;
	}

	/**
	 * @return the slotLoadingSummary
	 */
	public List<LoadingSummarySlotBean> getSlotLoadingSummary() {
		return slotLoadingSummary;
	}

	/**
	 * @param slotLoadingSummary
	 *            the slotLoadingSummary to set
	 */
	public void setSlotLoadingSummary(List<LoadingSummarySlotBean> slotLoadingSummary) {
		this.slotLoadingSummary = slotLoadingSummary;
	}

	/**
	 * @return the slotList
	 */
	public List getSlotList() {
		return slotList;
	}

	/**
	 * @param slotList
	 *            the slotList to set
	 */
	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	/**
	 * @return the slotPortLoadingSummary
	 */
	public List<LoadingSummarySlotBean> getSlotPortLoadingSummary() {
		return slotPortLoadingSummary;
	}

	/**
	 * @param slotPortLoadingSummary
	 *            the slotPortLoadingSummary to set
	 */
	public void setSlotPortLoadingSummary(List<LoadingSummarySlotBean> slotPortLoadingSummary) {
		this.slotPortLoadingSummary = slotPortLoadingSummary;
	}

	/**
	 * @return the isExistSailingDate
	 */
	public boolean isExistSailingDate() {
		return isExistSailingDate;
	}

	/**
	 * @param isExistSailingDate
	 *            the isExistSailingDate to set
	 */
	public void setExistSailingDate(boolean isExistSailingDate) {
		this.isExistSailingDate = isExistSailingDate;
	}

	/**
	 * @return the printslotIterateBeanExport
	 */
	public List<LoadingSummarySlotIterateBean> getPrintslotIterateBeanExport() {
		return printslotIterateBeanExport;
	}

	/**
	 * @param printslotIterateBeanExport
	 *            the printslotIterateBeanExport to set
	 */
	public void setPrintslotIterateBeanExport(List<LoadingSummarySlotIterateBean> printslotIterateBeanExport) {
		this.printslotIterateBeanExport = printslotIterateBeanExport;
	}

	/**
	 * @return the printslotSubTotalExport
	 */
	public List<LoadingSummarySlotBean> getPrintslotSubTotalExport() {
		return printslotSubTotalExport;
	}

	/**
	 * @param printslotSubTotalExport
	 *            the printslotSubTotalExport to set
	 */
	public void setPrintslotSubTotalExport(List<LoadingSummarySlotBean> printslotSubTotalExport) {
		this.printslotSubTotalExport = printslotSubTotalExport;
	}

	/**
	 * @return the headerList
	 */
	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	/**
	 * @param headerList
	 *            the headerList to set
	 */
	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	/**
	 * @return the listPolList
	 */
	public List<LoadingSummaryBean> getListPolList() {
		return listPolList;
	}

	/**
	 * @param listPolList
	 *            the listPolList to set
	 */
	public void setListPolList(List<LoadingSummaryBean> listPolList) {
		this.listPolList = listPolList;
	}

	/**
	 * @return the listPodList
	 */
	public List<LoadingSummaryBean> getListPodList() {
		return listPodList;
	}

	/**
	 * @param listPodList
	 *            the listPodList to set
	 */
	public void setListPodList(List<LoadingSummaryBean> listPodList) {
		this.listPodList = listPodList;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public List<LoadingSummaryCorrectionBean> getAlLoadingSummaryCorrectionBeansBean() {
		return alLoadingSummaryCorrectionBeansBean;
	}

	public void setAlLoadingSummaryCorrectionBeansBean(List<LoadingSummaryCorrectionBean> alLoadingSummaryCorrectionBeansBean) {
		this.alLoadingSummaryCorrectionBeansBean = alLoadingSummaryCorrectionBeansBean;
	}

	public List<LoadingSummaryCorrectionBean> getGetcorrectionList() {
		return getcorrectionList;
	}

	public void setGetcorrectionList(List<LoadingSummaryCorrectionBean> getcorrectionList) {
		this.getcorrectionList = getcorrectionList;
	}

	public List<LoadingSummaryCorrectionBean> getGetPendingList() {
		return getPendingList;
	}

	public void setGetPendingList(List<LoadingSummaryCorrectionBean> getPendingList) {
		this.getPendingList = getPendingList;
	}

	public List<LoadingSummaryCorrectionBean> getLforexcel() {
		return lforexcel;
	}

	public void setLforexcel(List<LoadingSummaryCorrectionBean> lforexcel) {
		this.lforexcel = lforexcel;
	}

	public List<LoadingSummarySlotBean> getSubTotalslotWiseDetails() {
		return subTotalslotWiseDetails;
	}

	public void setSubTotalslotWiseDetails(List<LoadingSummarySlotBean> subTotalslotWiseDetails) {
		this.subTotalslotWiseDetails = subTotalslotWiseDetails;
	}

	public List<LoadingSummarySlotNtApBean> getSlotWiseDetails() {
		return slotWiseDetails;
	}

	public void setSlotWiseDetails(List<LoadingSummarySlotNtApBean> slotWiseDetails) {
		this.slotWiseDetails = slotWiseDetails;
	}

	public List getCustList() {
		return custList;
	}

	public void setCustList(List custList) {
		this.custList = custList;
	}

	public boolean isPartialApprove() {
		return partialApprove;
	}

	public void setPartialApprove(boolean partialApprove) {
		this.partialApprove = partialApprove;
	}

	public boolean isFinalApprpve() {
		return finalApprpve;
	}

	public void setFinalApprpve(boolean finalApprpve) {
		this.finalApprpve = finalApprpve;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public Boolean getVoyageAlert() {
		return voyageAlert;
	}

	public void setVoyageAlert(Boolean voyageAlert) {
		this.voyageAlert = voyageAlert;
	}

	public List getSubslotList() {
		return subslotList;
	}

	public void setSubslotList(List subslotList) {
		this.subslotList = subslotList;
	}
	
	
}