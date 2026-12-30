package com.feedertech.finance.controlscreen;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

public interface ExchangeRateDAO {

	List<ExchangeRateBean> getExchangeRateList(int limit, int offset);

	ExchangeRateResultBean getCurrencyList();

	boolean saveExchangeRateData(ExchangeRateBean objExchangeRateBean, String userId);

	ExchangeRateResultBean getBookCurrencyList();

	ExchangeRateBean getExchangeRateEditList(String exchangeRateCode);

	boolean updateExchangeRateData(ExchangeRateBean objExchangeRateBean, String userId);

	boolean copyExchangeRate(ExchangeRateBean objExchangeRateBean, String userId);

	boolean deleteExchangeRate(String eRCode);

	public void uploadFile(MultipartFile file);
	
	List<Map<String, Object>> generateExcelExport();

}
