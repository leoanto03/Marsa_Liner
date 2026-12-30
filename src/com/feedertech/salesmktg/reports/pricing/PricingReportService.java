package com.feedertech.salesmktg.reports.pricing;

import java.util.List;

public interface PricingReportService {
	public String currentRateOnFile(PricingReportBean bean, String path) throws Exception;;
	
	public String voyageDetails(PricingReportBean bean, String path) throws Exception;
	
	public List<PricingReportBean> getVoyage();

	public String currentRateOnFileThroughCargo(PricingReportBean bean, String path) throws Exception;

	public String currentRateOnFilePrmoc(PricingReportBean bean, String path) throws Exception;

	public String currentRateOnFileCYFO(PricingReportBean bean, String path) throws Exception;;

	public String getTendorShareVolume(PricingReportBean bean, String path) throws Exception;

	public String getTransCost(PricingReportBean bean, String path) throws Exception;

	public String getCustomerWise(PricingReportBean bean, String path) throws Exception;

	public String getDateWise(PricingReportBean lPricingReportBean, String exportFilesPath) throws Exception;

	public String rateCompareWithJvTariff(PricingReportBean bean, String path) throws Exception;
	public void jvvsinvoiceamount(JvTariffReportBean bean, String filepath, String fileNme);
	
	public void getCurrentRateVsJv(PricingReportBean bean, String path);

	public void jvvspendinginvoice(JvTariffReportBean bean, String filepath, String fileNme);

	public int getDfCount(String voyage,String custid,String slotid );
}
