package com.feedertech.master.porttariffmaster;

import java.util.List;

public interface PortTariffMasterDAO {

	PortTariffMasterBean add(PortTariffMasterBean porttariffData);

	List<PortTariffMasterBean> getList(int limit, int offset);

	PortTariffMasterBean getRateControlEditList(String ptmidcode);

	PortTariffMasterBean update(PortTariffMasterBean porttariffData);

	boolean delete(String ptmidcode);

	List<PortTariffBean> getTariffNew(String port);

}
