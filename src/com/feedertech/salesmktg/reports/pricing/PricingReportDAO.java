package com.feedertech.salesmktg.reports.pricing;

import java.util.List;
import java.util.Map;

public interface PricingReportDAO {

	List<Map<String, Object>> getCurrentRateOnFile(PricingReportBean bean);
	
	List<Map<String, Object>> getPol(PricingReportBean bean);
	
	List<Map<String, Object>> getPod(PricingReportBean bean);
	public List<PricingReportBean> getdfpolpod(String voyage);
	
	public List<PricingReportBean> getVoyage();

	public List<Map<String, Object>> getCurrentThroughCargo(PricingReportBean bean);

	public List<Map<String, Object>> getCurrentPemoc(PricingReportBean bean);

	public List<Map<String, Object>> getCurrentTermsCYFO(PricingReportBean bean);

	public List<Map<String, Object>> getTendorShareVolume(PricingReportBean bean);

	public List<Map<String, Object>> getTransCost(PricingReportBean bean);

	public List<Map<String, Object>> getCustomerWise(PricingReportBean bean);

	List<Map<String, Object>> getDateWise(PricingReportBean bean);

	public List<Map<String, Object>> getRateCompareWithJvTariff(PricingReportBean bean);
	public List<Map<String, Object>> jvvsinvoiceamount(JvTariffReportBean bean);
	public List<Map<String, Object>> getCurrentRateVsJv(PricingReportBean bean);
	public List<Map<String, Object>> jvvspendinginvoice(JvTariffReportBean bean);
	
	public Double teus(String pol, String pod,String polseq,String podseq, String voyage, String customerid,String slotid);
	
	public Double weight(String pol, String pod,String polseq,String podseq, String voyage,String customerid,String slotid);
	
	public Integer m20(String pol, String pod, String voyage);
	
	public Integer m40(String pol, String pod, String voyage);
	
	public Integer d20(String pol, String pod, String voyage);
	
	public Integer d40(String pol, String pod, String voyage);
	
	public String teusBasedonPOL(String pol);
	
	public String refteus(String pol, String voyage,String customerid);
	
	public String refrate(String pol,String customerid);
	
	public String imcoteus(String pol, String voyage,String customerid);
	
	public Double imcoweight(String pol,String customerid);
	
	public String imcorate(String pol,String customerid);
	
	public String flexiteus(String pol, String voyage,String customerid);
	
	public String flexirate(String pol,String customerid);

	Integer teusBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid);

	Double twgtBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid);

	Double m20rateBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid);

	Double d20rateBasedonPOLPOD(String pol, String pod, String voyage,String customerid,String slotid);

	Integer teusBasedonPOLPOD1(String dfpol, String voyage,String customerid);
	
	Double twgtBasedonPOLPOD1(String pol, String voyage,String customerid);

	Double m20rateBasedonPOLPOD1(String pol, String voyage,String customerid);

	Double m40rateBasedonPOLPOD1(String pol, String voyage,String customerid);

	String refteus1(String dfpol, String dfpod, String voyage,String customerid,String slotid);

	String refrate1(String dfpol, String dfpod,String customerid,String slotid);

	String imcoteus1(String dfpol, String dfpod, String voyage,String customerid,String slotid);

	Double imcoweight1(String dfpol, String dfpod,String customerid);

	String imcorate1(String dfpol, String dfpod,String customerid,String slotid);

	String flexiteus1(String dfpol, String dfpod, String voyage,String customerid);

	String flexirate1(String dfpol, String dfpod,String customerid);

	Double teusRob(String pod, String voyage, String customerid,String slotid);

	Double weightRob(String pod, String voyage, String customerid,String slotid);

	int countnectVoy(String voyage);

	List<PricingReportBean> getdfpolpodREFER(String voyage);

	Double mtteusBasedonPOLPOD(String dfpol, String dfpod, String voyage, String customerid, String slotid);

	List<PricingReportBean> getdfpolpodIMCO(String voyage);

	String imcoteus5one(String dfpol, String dfpod, String voyage, String customerid,String slotid);

	String imcorate5one(String dfpol, String dfpod, String customerid,String slotid);
	
	public List<PricingReportBean> getContainerReportData(String voyage,String custid,String slotid);

	public String getCustName(String custid);
	
	public int getDfCount(String voyage,String custid,String slotid );

	Double teusMtRob(String pod, String voyage, String customerid,String slotid);

	Double teusLDRob(String pod, String voyage, String customerid,String slotid);

	Double Mtteus (String pol, String pod,String polseq,String podseq, String voyage, String customerid,String slotid);

	Double Ldteus (String pol, String pod,String polseq,String podseq, String voyage, String customerid,String slotid);

	public Integer dfmtrate(String customerid, String slotid);
	
	public Integer dfmtvolume(String customerid, String slotid);
	
	public Integer dfldnrate(String customerid, String slotid);
	
	public Integer dfldnvolume(String customerid, String slotid);
}
