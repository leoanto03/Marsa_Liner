package com.feedertech.operations.loading.loadingsummary;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class LoadingSummaryDTOBean {

	private String vessel;
	private String vesselName;
	private String voyage;
	private String pol;
	private String pod;
	private String slot;
	private String blNo;
	private String stack;
	private String methodName;
	private String rotationNo;
	private String sailingDate;
	private List<LoadingSummaryBean> listLoadingSummary;
	private List<LoadingSummarySlotIterateBean> slotIterateBeanExport;
	private List<LoadingSummarySlotIterateBean> slotIterateBeanExportSubTotal;
	private List<LoadingSummarySlotBean> slotSubTotalExport;
	private LoadingSummarySlotIterateBean slotFinalTotalExport;
	private String loadingId;
	private String fileName;
	private String email;
	private String companyCode;
	private List<LoadingSummaryCorrectionBean> listLoadingSummaryCorrectionBean;
	private List<String> polList;
	private List<String> podList;
	private String invoice;
	private String polSeq;
	private String podSeq;

	private String mloName;
	
	private List<MultipartFile> files;
	
	private String exceededLoadingIds;
	private String reason;
	
	//For Loadings Approved without Purchase Quotation Schedular
	private String vendorName;
	private String sector;
	private String fpod;

	

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public List<MultipartFile> getFiles() {
		return files;
	}

	public void setFiles(List<MultipartFile> files) {
		this.files = files;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	/**
	 * @return the loadingId
	 */
	public String getLoadingId() {
		return loadingId;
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

	/**
	 * @param loadingId
	 *            the loadingId to set
	 */
	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	/**
	 * @return the slotSubTotalExport
	 */
	public List<LoadingSummarySlotBean> getSlotSubTotalExport() {
		return slotSubTotalExport;
	}

	/**
	 * @param slotSubTotalExport
	 *            the slotSubTotalExport to set
	 */
	public void setSlotSubTotalExport(List<LoadingSummarySlotBean> slotSubTotalExport) {
		this.slotSubTotalExport = slotSubTotalExport;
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
	 * @return the rotationNo
	 */
	public String getRotationNo() {
		return rotationNo;
	}

	/**
	 * @param rotationNo
	 *            the rotationNo to set
	 */
	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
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
	 * @return the listLoadingSummary
	 */
	public List<LoadingSummaryBean> getListLoadingSummary() {
		return listLoadingSummary;
	}

	/**
	 * @param listLoadingSummary
	 *            the listLoadingSummary to set
	 */
	public void setListLoadingSummary(List<LoadingSummaryBean> listLoadingSummary) {
		this.listLoadingSummary = listLoadingSummary;
	}

	/**
	 * @return the pod
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @return the methodName
	 */
	public String getMethodName() {
		return methodName;
	}

	/**
	 * @param methodName
	 *            the methodName to set
	 */
	public void setMethodName(String methodName) {
		this.methodName = methodName;
	}

	/**
	 * @return the slot
	 */
	public String getSlot() {
		return slot;
	}

	/**
	 * @param slot
	 *            the slot to set
	 */
	public void setSlot(String slot) {
		this.slot = slot;
	}

	/**
	 * @return the slotIterateBeanExport
	 */
	public List<LoadingSummarySlotIterateBean> getSlotIterateBeanExport() {
		return slotIterateBeanExport;
	}

	/**
	 * @param slotIterateBeanExport
	 *            the slotIterateBeanExport to set
	 */
	public void setSlotIterateBeanExport(List<LoadingSummarySlotIterateBean> slotIterateBeanExport) {
		this.slotIterateBeanExport = slotIterateBeanExport;
	}

	/**
	 * @return the slotIterateBeanExportSubTotal
	 */
	public List<LoadingSummarySlotIterateBean> getSlotIterateBeanExportSubTotal() {
		return slotIterateBeanExportSubTotal;
	}

	/**
	 * @param slotIterateBeanExportSubTotal
	 *            the slotIterateBeanExportSubTotal to set
	 */
	public void setSlotIterateBeanExportSubTotal(List<LoadingSummarySlotIterateBean> slotIterateBeanExportSubTotal) {
		this.slotIterateBeanExportSubTotal = slotIterateBeanExportSubTotal;
	}

	/**
	 * @return the fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName
	 *            the fileName to set
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email
	 *            the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	public LoadingSummarySlotIterateBean getSlotFinalTotalExport() {
		return slotFinalTotalExport;
	}

	public void setSlotFinalTotalExport(LoadingSummarySlotIterateBean slotFinalTotalExport) {
		this.slotFinalTotalExport = slotFinalTotalExport;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public List<LoadingSummaryCorrectionBean> getListLoadingSummaryCorrectionBean() {
		return listLoadingSummaryCorrectionBean;
	}

	public void setListLoadingSummaryCorrectionBean(List<LoadingSummaryCorrectionBean> listLoadingSummaryCorrectionBean) {
		this.listLoadingSummaryCorrectionBean = listLoadingSummaryCorrectionBean;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getInvoice() {
		return invoice;
	}

	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}

	public String getPolSeq() {
		return polSeq;
	}

	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}

	public String getPodSeq() {
		return podSeq;
	}

	public void setPodSeq(String podSeq) {
		this.podSeq = podSeq;
	}
	
	public String getExceededLoadingIds() {
		return exceededLoadingIds;
	}

	public void setExceededLoadingIds(String exceededLoadingIds) {
		this.exceededLoadingIds = exceededLoadingIds;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	
}