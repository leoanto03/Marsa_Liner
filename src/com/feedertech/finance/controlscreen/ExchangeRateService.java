package com.feedertech.finance.controlscreen;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ExchangeRateService {

	List<ExchangeRateBean> getExchangeRateList(int limit, int offset);

	ExchangeRateResultBean getCurrencyList();

	boolean saveExchangeRateData(ExchangeRateBean objExchangeRateBean, String userId);

	ExchangeRateResultBean getBookCurrencyList();

	ExchangeRateBean getExchangeRateEditList(String exchangeRateCode);

	boolean updateExchangeRateData(ExchangeRateBean objExchangeRateBean, String userId);

	boolean copyExchangeRate(ExchangeRateBean objExchangeRateBean, String userId);

	boolean deleteExchangeRate(String eRCode);

	public void uploadFile(MultipartFile file);
	public void excellexport(String filepath, String fileNme);

}
