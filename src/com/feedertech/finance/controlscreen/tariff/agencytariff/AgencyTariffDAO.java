package com.feedertech.finance.controlscreen.tariff.agencytariff;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface AgencyTariffDAO {

	List<AgencyTariffBean> getAgencyTariffList(int limit, int offset) throws CustomException;

	AgencyTariffResultBean getvoyage(String serviceId);

	AgencyTariffResultBean getPol();

	AgencyTariffResultBean getService();

	AgencyTariffResultBean getCurrency();

	AgencyTariffResultBean getAgentName();

	public boolean deleteAgencyTatiffDetail(int agentCode);

	public AgencyTariffResultBean addAgencyTariff(AgencyTariffBean objAgencyTariffBean);

	AgencyTariffBean editAgencyTariff(int agentCode);

	AgencyTariffResultBean updateAgencyTariff(AgencyTariffBean objAgencyTariffBean) throws CustomException;

	void uploadFile(MultipartFile file);

	AgencyTariffResultBean getPrincipal();

	AgencyTariffResultBean getMLO();

	AgencyTariffResultBean getSlot();

	AgencyTariffResultBean copyAgent(String agentId, String copyAgentId,int agencyTariffId) throws CustomException;

	AgencyTariffResultBean getActiveAgentName();

	AgencyTariffResultBean getCommonFunctionForList();
	
	List<AgencyCommissionBean> getAgencyCommissionList(AgencyCommissionBean commissionBean);
	
	List<SelectivityBean> getAgentList();

	boolean CheckAgfDateRange(AgencyTariffBean objAgencyTariffBean)  throws CustomException;

	public List getCompanyList(String agentCode);
	
	public List getPortList(String agentCode);
	
	public List getSectorList(String companyCode);
	
	public List<AgencyTariffBean> getAgencyRefreshData();
	
	public List<AgencyTariffBean> getAgencyTPRefreshData();
	
}
