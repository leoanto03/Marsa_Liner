package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface AgencyTariffDetailDAO {

	List<AgencyTariffDetailBean> getVessel();

	List<AgencyTariffDetailBean> getVoyage(String vessel);

	List<AgencyTariffDetailBean> getPort(String voyage);

	List<AgencyTariffDetailBean> getAgencyTariffDetail(AgencyTariffDetailBean agencyTariffDetailBean);

	AgencyTariffDetailResultBean getAgencyTariffDetailView(String agencyTariffCode);
	
	//
	AgencyTariffDetailResultBean getAgencyTariffviewBreakUp(String agencyTariffCode);

	AgencyTariffDetailResultBean saveEstimate(AgencyTariffDetailBean agencyTariffBean);

	boolean refreshData(String voyage,String check) throws Exception;

	List<Map<String, Object>>  agencyTariffExcelExport(String voyage);

	List<Map<String, Object>> agencyTariffRObDetal(String voyage, String port, String portSeq);
	
	public AgencyTariffDetailResultBean checkShiftBooking(AgencyTariffDetailBean agencyTariffBean,String approveFrom) throws CustomException;

	int ignoreServiceTax(String voyage, String valueOf);
	
	boolean refreshDataForAutoApproval(String voyage,String check) throws Exception;

	void refreshPortData(String voyage, String port, String check);

}
