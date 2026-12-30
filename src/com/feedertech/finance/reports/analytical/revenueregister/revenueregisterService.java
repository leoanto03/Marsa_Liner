package com.feedertech.finance.reports.analytical.revenueregister;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface revenueregisterService {

	void excellexport(revenueregisterResultBean objWholeData, String filepath, String fileNme);

	List<revenueregister> getRevenueReport(revenueregister objrevenueregister) throws CustomException;
	List<revenueregister> getportIsoCode();

	List<revenueregister> getpayer();
	
	List<revenueregister> getCustomer();

	void generateExcelByVoyCompletdt(revenueregister objWholeData, String filepath, String fileNme);


}
