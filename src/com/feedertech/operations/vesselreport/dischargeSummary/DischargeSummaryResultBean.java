package com.feedertech.operations.vesselreport.dischargeSummary;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class DischargeSummaryResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<LoadingSummaryBean> getLoadingSummaryDetails;
	private List<LoadingSummarySlotBean> slotTotalLoadingSummary;
	private List<LoadingSummarySlotBean> slotPortWiseLoadingSummary;
	private DischargeSummaryBean objflsBean;
	private List slotHeaderList;
	private List<ReportHeaderBean> headerList;
	private boolean isConfirmed;

	/**
	 * @return the getLoadingSummaryDetails
	 */
	public List<LoadingSummaryBean> getGetLoadingSummaryDetails() {
		return getLoadingSummaryDetails;
	}

	public boolean isConfirmed() {
		return isConfirmed;
	}

	public void setConfirmed(boolean isConfirmed) {
		this.isConfirmed = isConfirmed;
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
	public DischargeSummaryBean getObjflsBean() {
		return objflsBean;
	}

	/**
	 * @param objflsBean
	 *            the objflsBean to set
	 */
	public void setObjflsBean(DischargeSummaryBean objflsBean) {
		this.objflsBean = objflsBean;
	}

	/**
	 * @return the serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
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

}
