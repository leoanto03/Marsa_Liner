package com.feedertech.commercial.insurance.claim;

import java.util.List;

import com.feedertech.commercial.insurance.ClubBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class InsClaimResultBean extends BasicResultBean {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private InsClaimBean insClaimBean;
	private List<InsClaimBean> lInsClaimBean;
	private List<SelectivityBean> lStatusBean;
	private List<SelectivityBean> lVesselBean;
	private List<SelectivityBean> lClaimVesselBean;
	private List<SelectivityBean> insFinYearBean;
	private List<ClubBean> lClubBean;
	private InsClaimBean insClaimCount;
	private List<ReportHeaderBean> claimHeaderList;
	private List<InsClaimReportBean> lClaimReportBuilderBean;

	/**
	 * @return the lInsClaimBean
	 */
	public List<InsClaimBean> getInsClaimList() {
		return lInsClaimBean;
	}

	/**
	 * @param lInsClaimBean
	 *            the lInsClaimBean to set
	 */
	public void setInsClaimList(List<InsClaimBean> lInsClaimBean) {
		this.lInsClaimBean = lInsClaimBean;
	}

	/**
	 * @return the insClaimBean
	 */
	public InsClaimBean getInsClaimBean() {
		return insClaimBean;
	}

	/**
	 * @param insClaimBean
	 *            the insClaimBean to set
	 */
	public void setInsClaimBean(InsClaimBean insClaimBean) {
		this.insClaimBean = insClaimBean;
	}

	/**
	 * @return the lStatusBean
	 */
	public List<SelectivityBean> getlStatusBean() {
		return lStatusBean;
	}

	/**
	 * @param lStatusBean
	 *            the lStatusBean to set
	 */
	public void setlStatusBean(List<SelectivityBean> lStatusBean) {
		this.lStatusBean = lStatusBean;
	}

	/**
	 * @return the lVesselBean
	 */
	public List<SelectivityBean> getlVesselBean() {
		return lVesselBean;
	}

	/**
	 * @param lVesselBean
	 *            the lVesselBean to set
	 */
	public void setlVesselBean(List<SelectivityBean> lVesselBean) {
		this.lVesselBean = lVesselBean;
	}

	/**
	 * @return the lClubBean
	 */
	public List<ClubBean> getlClubBean() {
		return lClubBean;
	}

	/**
	 * @param lClubBean
	 *            the lClubBean to set
	 */
	public void setlClubBean(List<ClubBean> lClubBean) {
		this.lClubBean = lClubBean;
	}

	public InsClaimBean getInsClaimCount() {
		return insClaimCount;
	}

	public void setInsClaimCount(InsClaimBean insClaimCount) {
		this.insClaimCount = insClaimCount;
	}

	public List<InsClaimBean> getlInsClaimBean() {
		return lInsClaimBean;
	}

	public List<SelectivityBean> getInsFinYearBean() {
		return insFinYearBean;
	}

	public void setlInsClaimBean(List<InsClaimBean> lInsClaimBean) {
		this.lInsClaimBean = lInsClaimBean;
	}

	public void setInsFinYearBean(List<SelectivityBean> insFinYearBean) {
		this.insFinYearBean = insFinYearBean;
	}

	public List<ReportHeaderBean> getClaimHeaderList() {
		return claimHeaderList;
	}

	public void setClaimHeaderList(List<ReportHeaderBean> claimHeaderList) {
		this.claimHeaderList = claimHeaderList;
	}

	public List<InsClaimReportBean> getlClaimReportBuilderBean() {
		return lClaimReportBuilderBean;
	}

	public void setlClaimReportBuilderBean(List<InsClaimReportBean> lClaimReportBuilderBean) {
		this.lClaimReportBuilderBean = lClaimReportBuilderBean;
	}

	public List<SelectivityBean> getlClaimVesselBean() {
		return lClaimVesselBean;
	}

	public void setlClaimVesselBean(List<SelectivityBean> lClaimVesselBean) {
		this.lClaimVesselBean = lClaimVesselBean;
	}

}
