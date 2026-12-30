package com.feedertech.commercial.insurance.claim;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface InsClaimDao {

	List<InsClaimBean> getInsClaimList(String finYear);

	InsClaimBean getInsClaim(Long insClaimRefId);

	boolean updateInsClaim(InsClaimBean insClaimBean);

	boolean deleteInsClaim(Long insClaimRefId);

	boolean insertInsClaim(InsClaimBean insClaimBean);

	List<SelectivityBean> getStatusCodes();

	public InsClaimResultBean getInsListForReport(InsClaimBean claimBean);

	List<InsClaimReportBean> viewClaimReport(InsClaimReportBean objInsClaimReportBean);

	boolean addClaimVessel(String claimVessel);
}
