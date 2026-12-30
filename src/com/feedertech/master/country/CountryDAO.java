package com.feedertech.master.country;

import java.util.List;

public interface CountryDAO {

	List<CountryBean> getCountryList(int limit, int offset) throws Exception;

	public boolean addCountry(CountryBean objCountryBean) throws Exception;

	public boolean updateCountry(CountryBean objCountryBean) throws Exception;

	public CountryBean getcountryValues(String conId) throws Exception;

	public boolean deleteCountry(String counId) throws Exception;

	public List getCountry();
	
	public CountryResultBean queryMasterInfo(CountryBean bean, String userId);
}
