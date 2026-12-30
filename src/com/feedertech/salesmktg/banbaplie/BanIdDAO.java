package com.feedertech.salesmktg.banbaplie;

import java.util.List;

import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

public interface BanIdDAO {

	public List getList(String userId);

	public BanIdResultBean insertintoTable(List<BanIdbean> uploadBeanList, BanIdbean bean, String userId, String fileNameNew);
	
	public BanIdResultBean insertintoTableNew(List<BanIdbean> uploadBeanList, BanIdbean bean, String userId, String fileNameNew);
	
	public boolean checkPrefixAvailable(BanIdbean bean);

	List<BanIdbean> getVoyageList(String prefixId);

	public List<BanIdbean> getBanid(BanIdbean bean);

	public List<BanIdbean> getBanConNo(BanIdbean bean);

	public LoadingSummaryResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList);

}