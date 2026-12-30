package com.feedertech.finance.controlscreen.currency;

import java.util.List;

public interface CurrencyService {

	List<CurrencyBean> getCurrencyList(int limit, int offset) throws Exception;

	public CurrencyResultBean addcurrency(CurrencyBean objCurrencyBean) throws Exception;

	public boolean deleteCurrency(String currencyCode) throws Exception;

	public boolean updateCurrency(CurrencyBean objCurrencyBean) throws Exception;

	void excellexport(String exportFilesPath,  String fileNme) throws Exception;

	/*
	 * public boolean addCurrency(CurrencyBean objCurrencyBean) throws
	 * Exception;
	 * 
	 * 
	 * 
	 * public boolean updateCurrency(CurrencyBean objCurrencyBean) throws
	 * Exception;
	 */
}
