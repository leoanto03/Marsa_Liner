package com.feedertech.master.agencytariffmaster;

import java.util.List;

public interface AgencyTariffMasterService {

	AgencyTariffMasterBean add(AgencyTariffMasterBean agencytariffData);

	List<AgencyTariffMasterBean> getList(int limit, int offset);

	AgencyTariffMasterBean getRateControlEditList(String atmidcode);

	AgencyTariffMasterBean update(AgencyTariffMasterBean agencytariffData);

	boolean delete(String atmidcode);

	AgencyTariffMasterBean portTariffExcelExport(String filepath, String port, String fromdate, String todate);

	
}
