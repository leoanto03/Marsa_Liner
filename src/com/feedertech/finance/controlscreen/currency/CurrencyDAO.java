package com.feedertech.finance.controlscreen.currency;

import java.util.List;
import java.util.Map;

public interface CurrencyDAO {

	public CurrencyBean getCurrency(String currencyCode) throws Exception;

	List<CurrencyBean> getCurrencyList(int limit, int offset) throws Exception;

	public CurrencyResultBean addcurrency(CurrencyBean objCurrencyBean) throws Exception;

	public boolean deleteCurrency(String currencyCode) throws Exception;

	public boolean updateCurrency(CurrencyBean objCurrencyBean) throws Exception;

	public List<Map<String, Object>> generateExcelExport()throws Exception;

}
