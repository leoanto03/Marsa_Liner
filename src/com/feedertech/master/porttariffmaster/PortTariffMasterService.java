package com.feedertech.master.porttariffmaster;

import java.util.List;

public interface PortTariffMasterService {

	PortTariffMasterBean add(PortTariffMasterBean porttariffData);

	List<PortTariffMasterBean> getList(int limit, int offset);

	PortTariffMasterBean getRateControlEditList(String ptmidcode);

	PortTariffMasterBean update(PortTariffMasterBean porttariffData);

	boolean delete(String ptmidcode);

	void portTariffExcelExport(String filepath, String port);

}
