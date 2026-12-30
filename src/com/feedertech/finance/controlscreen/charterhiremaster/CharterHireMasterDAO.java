package com.feedertech.finance.controlscreen.charterhiremaster;

import java.util.List;
import java.util.Set;

import com.feedertech.operations.vesselapproval.VACharterHireHDRBean;
import com.feedertech.operations.vesselapproval.VAInsuranceBean;

/**
 * 
 * @author paragon
 *
 */

public interface CharterHireMasterDAO {

	public List getVesselList();

	public List getCharterList();

	public List getCurrencyList();

	public double getExchangeRateValue(String CurrencyCode);

	public String getOwnername(String VesselName);

	public boolean insertCharterHireMaster(VACharterHireHDRBean objCharterhdrbean);

	public boolean updateCharterHireMaster(VACharterHireHDRBean objCharterHireHDRBean);

	public boolean deleteCharterHireMaster(String charterCode);

	public List<VACharterHireHDRBean> getCharterHireMasterList();

	public VACharterHireHDRBean getCharterHireEditList(String CharterHireCoe);

	public boolean insertVAInsuranceBean(List<VAInsuranceBean> saveList);

	public boolean updateVAInsuranceBean(List<VAInsuranceBean> updateList);

	public boolean deleteVAInsuranceBean(Set<Long> insIdSetDel);

	public List<VAInsuranceBean> getVAInsuranceBeanList(String charterHireCoe);

	public List<VACharterHireHDRBean> generateDynamicExcel(VACharterHireHDRBean bean);

	
}
