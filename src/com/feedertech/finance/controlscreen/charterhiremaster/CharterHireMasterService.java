package com.feedertech.finance.controlscreen.charterhiremaster;

import java.util.List;

import com.feedertech.operations.vesselapproval.VACharterHireHDRBean;
import com.feedertech.operations.vesselapproval.VAInsuranceBean;

public interface CharterHireMasterService {

	public List getVesselList();

	public List getCharterList();

	public List getCurrencyList();

	public double getExchangeRateValue(String CurrencyCode);

	public String getOwnername(String VesselName);

	public boolean insertCharterHireMaster(VACharterHireHDRBean objCharterHiremasterdto);

	public boolean updateCharterHireMaster(VACharterHireHDRBean objupdaCharterHireHDRBean);

	public boolean deleteCharterHireMaster(String charterCode);

	public List<VACharterHireHDRBean> getCharterHireMasterList();

	public VACharterHireHDRBean getCharterHireEditList(String CharterHireCoe);

	public boolean saveVAInsuranceBean(List<VAInsuranceBean> lInsuranceBean);

	public List<VAInsuranceBean> getVAInsuranceBeanList(String CharterHireCoe);

	public List<VACharterHireHDRBean> exportExcel(VACharterHireHDRBean reffbean, String filepath);
}
