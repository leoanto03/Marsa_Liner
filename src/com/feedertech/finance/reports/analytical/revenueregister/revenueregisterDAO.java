package com.feedertech.finance.reports.analytical.revenueregister;

import java.util.ArrayList;
import java.util.List;

public interface revenueregisterDAO {

	public List<revenueregister> geRevenueRegisterList(revenueregister objrevenueregister);

	List<revenueregister> getportIsoCode();


	public List<revenueregister> getpayer();
	
	public List<revenueregister> getCustomer();

	public List<revenueregister> generateExcelByVoyCompletdt(revenueregister objWholeData);

	public ArrayList getContainerList(revenueregister objWholeData);
	
}
