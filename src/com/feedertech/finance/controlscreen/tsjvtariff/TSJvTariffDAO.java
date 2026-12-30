package com.feedertech.finance.controlscreen.tsjvtariff;

import java.util.List;
import java.util.Map;

public interface TSJvTariffDAO {
 
	public List<TSJvTariffBean> getJvTariffList(int limit, int offset);
  
	
	public String updateExtendTariff(TSJvTariffResultBean lJvTariffResultBean);

	public String generateJVTariffNo();

	public List<TSJvTariffBean> saveJVTariffHeader(TSJvTariffBean lJvTariffBean) throws Exception;

	public List<TSJvTariffBean> updateJvTariffHeader(TSJvTariffBean lJvTariffBean)  throws Exception;

	public List<TSJvTariffBean> editJVHeader(String jvTariffNo);

	public List<TSJvTariffBean> getJvSummary(String jvTariffNo);

	public void deleteJvTariff(String jvTariffNo);
	 

	public List<TSJvTariffBean> search(TSJvTariffBean bean);

	public List<Map<String, Object>> generateExcelData(TSJvTariffBean bean);

	public List<TSJvTariffBean> getJvTariff(String jvno);
	
	public List<TSJvTariffBean> selectTariff(TSJvTariffBean bean) ;
}
