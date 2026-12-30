package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface AgencyTariffDetailService {

	List<AgencyTariffDetailBean> getVessel();

	List<AgencyTariffDetailBean> getVoyage(String vessel);

	List<AgencyTariffDetailBean> getPort(String voyage);

	List<AgencyTariffDetailBean> getAgencyTariffDetail(AgencyTariffDetailBean agencyTariffDetailBean);

	AgencyTariffDetailResultBean getAgencyTariffDetailView(String agencyTariffCode);
	//
	AgencyTariffDetailResultBean getAgencyTariffviewBreakUp(String agencyTariffCode);
	
	AgencyTariffDetailResultBean saveEstimate(AgencyTariffDetailBean agencyTariffDetailBean);

	boolean refreshData(String voyage) throws Exception;

	void agencyTariffExcelExport(String exportFilesPath, String voyage);
	
	public AgencyTariffDetailResultBean checkShiftBooking(AgencyTariffDetailBean agencyTariffDetailBean,String approveFrom) throws CustomException;
	
	boolean refreshDataForAutoApproval(String voyage) throws Exception;

	void refreshPortData(String voyage, String port);

}
