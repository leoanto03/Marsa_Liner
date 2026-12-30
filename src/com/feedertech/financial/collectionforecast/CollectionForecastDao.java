package com.feedertech.financial.collectionforecast;

import java.util.List;

import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseResultBean;

public interface CollectionForecastDao {

	public CollectionForecastResultBean getcollectionForecastList(
			CollectionForecastResultBean List);
	
	CorgCustomerWiseResultBean getMLOList(Integer sortBy);
	
	public CollectionForecastResultBean getPopupDtls(String custName,String date);
	
	public List<CollectionForecastBean> getCustomer();

}
