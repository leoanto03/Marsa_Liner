package com.feedertech.master.country;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CountryServiceImpl implements CountryService {

	@Autowired
	CountryDAO objCountryDAO;

	@Override
	public List<CountryBean> getCountryList(int limit, int offset) throws Exception {
		return objCountryDAO.getCountryList(limit, offset);
	}

	@Override
	public boolean addCountry(CountryBean objCountryBean) throws Exception {
		return objCountryDAO.addCountry(objCountryBean);
	}

	@Override
	public List getCountry() {
		return objCountryDAO.getCountry();
	}

	@Override
	public boolean updateCountry(CountryBean objCountryBean) throws Exception {
		return objCountryDAO.updateCountry(objCountryBean);
	}

	@Override
	public CountryBean getcountryValues(String conId) throws Exception {
		return objCountryDAO.getcountryValues(conId);
	}

	@Override
	public boolean deleteCountry(String counId) throws Exception {
		return objCountryDAO.deleteCountry(counId);
	}

	@Override
	public CountryResultBean queryMasterInfo(CountryBean bean, String userId) {
		
		return objCountryDAO.queryMasterInfo(bean, userId);
	}

}
