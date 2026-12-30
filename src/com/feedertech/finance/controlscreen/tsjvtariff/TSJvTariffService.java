package com.feedertech.finance.controlscreen.tsjvtariff;

import java.util.List;

public interface TSJvTariffService {
	public List<TSJvTariffBean> getJvTariffList(int limit, int offset);
	 

	public List<TSJvTariffBean> saveJVTariffHeader(TSJvTariffBean lJvTariffBean) throws Exception;

	public List<TSJvTariffBean> getJvSummary(String jvTariffNo);

	public List<TSJvTariffBean> editJvSummary(String jvTariffNo); 

	public void deleteJvTariff(String jvTariffNo);

	public List<TSJvTariffBean> updateJvTariffHeader(TSJvTariffBean lJvTariffBean) throws Exception; 

	public List<TSJvTariffBean> search(TSJvTariffBean bean);

	public String jvTariffSubmitExpotExcel(TSJvTariffBean bean, String path) throws Exception;

	public List<TSJvTariffBean> getJvTariff(String jvno);
	
	public List<TSJvTariffBean> selectTariff(TSJvTariffBean bean) ;
	
	public String updateExtendTariff(TSJvTariffResultBean lJvTariffResultBean);

}
