package com.feedertech.operations.loading.finalloadingsummary;

import java.io.Serializable;
import java.util.HashSet;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.operations.vesselreport.terminaldepaturereport.TerminalDepartureBean;

public class FinalLoadingSummaryResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<LoadingSummaryBean> getLoadingSummaryDetails;
	private List<LoadingSummaryContainerBean> getLoadingSummaryDetailsWthCont;
	private List<LoadingSummarySlotBean> slotTotalLoadingSummary;
	private List<FinalLoadingSummaryContainerBean> containerMapValues;
	private List<LoadingSummarySlotBean> slotPortWiseLoadingSummary;
	private List<LoadingSummaryContainerBean> utilizedList;
	private FinalLoadingSummaryBean objflsBean;
	private List slotHeaderList;
	private List<ReportHeaderBean> headerList;
	private TerminalDepartureBean tdrHeader;
	private HashSet<Integer> uniqueContainerpair;
	private FinalLoadingSummaryAuditBean rowAuditTrail;

	/**
	 * @return the rowAuditTrail
	 */
	public FinalLoadingSummaryAuditBean getRowAuditTrail() {
		return rowAuditTrail;
	}

	/**
	 * @param rowAuditTrail
	 *            the rowAuditTrail to set
	 */
	public void setRowAuditTrail(FinalLoadingSummaryAuditBean rowAuditTrail) {
		this.rowAuditTrail = rowAuditTrail;
	}

	/**
	 * @return the getLoadingSummaryDetails
	 */
	public List<LoadingSummaryBean> getGetLoadingSummaryDetails() {
		return getLoadingSummaryDetails;
	}

	/**
	 * @param getLoadingSummaryDetails
	 *            the getLoadingSummaryDetails to set
	 */
	public void setGetLoadingSummaryDetails(List<LoadingSummaryBean> getLoadingSummaryDetails) {
		this.getLoadingSummaryDetails = getLoadingSummaryDetails;
	}

	/**
	 * @return the slotTotalLoadingSummary
	 */
	public List<LoadingSummarySlotBean> getSlotTotalLoadingSummary() {
		return slotTotalLoadingSummary;
	}

	/**
	 * @param slotTotalLoadingSummary
	 *            the slotTotalLoadingSummary to set
	 */
	public void setSlotTotalLoadingSummary(List<LoadingSummarySlotBean> slotTotalLoadingSummary) {
		this.slotTotalLoadingSummary = slotTotalLoadingSummary;
	}

	/**
	 * @return the slotPortWiseLoadingSummary
	 */
	public List<LoadingSummarySlotBean> getSlotPortWiseLoadingSummary() {
		return slotPortWiseLoadingSummary;
	}

	/**
	 * @param slotPortWiseLoadingSummary
	 *            the slotPortWiseLoadingSummary to set
	 */
	public void setSlotPortWiseLoadingSummary(List<LoadingSummarySlotBean> slotPortWiseLoadingSummary) {
		this.slotPortWiseLoadingSummary = slotPortWiseLoadingSummary;
	}

	/**
	 * @return the slotHeaderList
	 */
	public List getSlotHeaderList() {
		return slotHeaderList;
	}

	/**
	 * @param slotHeaderList
	 *            the slotHeaderList to set
	 */
	public void setSlotHeaderList(List slotHeaderList) {
		this.slotHeaderList = slotHeaderList;
	}

	/**
	 * @return the objflsBean
	 */
	public FinalLoadingSummaryBean getObjflsBean() {
		return objflsBean;
	}

	/**
	 * @param objflsBean
	 *            the objflsBean to set
	 */
	public void setObjflsBean(FinalLoadingSummaryBean objflsBean) {
		this.objflsBean = objflsBean;
	}

	/**
	 * @return the serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * @return the containerMapValues
	 */
	public List<FinalLoadingSummaryContainerBean> getContainerMapValues() {
		return containerMapValues;
	}

	/**
	 * @param containerMapValues
	 *            the containerMapValues to set
	 */
	public void setContainerMapValues(List<FinalLoadingSummaryContainerBean> containerMapValues) {
		this.containerMapValues = containerMapValues;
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
	 * @return the getLoadingSummaryDetailsWthCont
	 */
	public List<LoadingSummaryContainerBean> getGetLoadingSummaryDetailsWthCont() {
		return getLoadingSummaryDetailsWthCont;
	}

	/**
	 * @param getLoadingSummaryDetailsWthCont
	 *            the getLoadingSummaryDetailsWthCont to set
	 */
	public void setGetLoadingSummaryDetailsWthCont(List<LoadingSummaryContainerBean> getLoadingSummaryDetailsWthCont) {
		this.getLoadingSummaryDetailsWthCont = getLoadingSummaryDetailsWthCont;
	}

	public List<LoadingSummaryContainerBean> getUtilizedList() {
		return utilizedList;
	}

	public void setUtilizedList(List<LoadingSummaryContainerBean> utilizedList) {
		this.utilizedList = utilizedList;
	}

	public TerminalDepartureBean getTdrHeader() {
		return tdrHeader;
	}

	public void setTdrHeader(TerminalDepartureBean tdrHeader) {
		this.tdrHeader = tdrHeader;
	}

	public HashSet<Integer> getUniqueContainerpair() {
		return uniqueContainerpair;
	}

	public void setUniqueContainerpair(HashSet<Integer> uniqueContainerpair) {
		this.uniqueContainerpair = uniqueContainerpair;
	}

	

}
