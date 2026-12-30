package com.feedertech.finance.controlscreen.tariff.agencytariff;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface AgencyTariffService {

	List<AgencyTariffBean> getAgencyTariffList(int limit, int offset) throws CustomException;

	AgencyTariffResultBean getvoyage(String serviceId);

	AgencyTariffResultBean getPol();

	AgencyTariffResultBean getService();

	AgencyTariffResultBean getCurrency();

	AgencyTariffResultBean getAgentName();

	boolean deleteAgencyTatiffDetail(int agentCode);

	AgencyTariffResultBean addAgencyTariff(AgencyTariffBean objAgencyTariffBean);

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

	boolean CheckAgfDateRange(AgencyTariffBean objAgencyTariffBean) throws CustomException;

	double calcFoOPeningStock(String nxtvoyage, String voyage, boolean checkOnHire, double closingStockFO,String fuelType,String bunkerType) throws Exception;

	double calcGoOPeningStock(String nxtVoyage,String voyage, boolean hire, double closingStockGO,String fuelType,String bunkerType,String completionDate) throws Exception;
	
	public List getCompanyList(String agentCode);
	
	public List getPortList(String agentCode);
	
	public List getSectorList(String companyCode);
	
//	public void insertFiles(String agencyTariffId, String  filename,String  path);

//	boolean deleteFile(AgencyTariffBean objAgencyTariffBean);
	
	public List<AgencyTariffBean> getAgencyRefreshData();
	
	public List<AgencyTariffBean> getAgencyTPRefreshData();

}
