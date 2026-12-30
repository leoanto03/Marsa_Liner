package com.feedertech.financial.collectionforecast;

import java.io.IOException;
import java.util.List;

import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseResultBean;

public interface CollectionForecastService {

	/*List<Map<String, Double>> getcollectionForecastList(
			List<String> customerList);*/

	public String collectionforecastExcel(String exportFilesPath,
			CollectionForecastResultBean List) throws IOException;

	public CollectionForecastResultBean getcollectionForecastList(CollectionForecastResultBean List);
	
	CorgCustomerWiseResultBean getMLOList(Integer sortBy);
	
	CollectionForecastResultBean getPopupDtls(String custName,String date);
	
	List<CollectionForecastBean> getCustomer();
}
