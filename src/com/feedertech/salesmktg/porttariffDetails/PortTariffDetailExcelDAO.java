package com.feedertech.salesmktg.porttariffDetails;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.salesmktg.porttariff.PortTariffBean;

public interface PortTariffDetailExcelDAO {
	public List<PortTariffDetailsBean> getPortDetails(String vessel, String voyage,String manaulCalcParam);
	
	public List<PortTariffDetailsBean> getPortDetailsApprove(String vessel, String voyage,Integer portSeq);
	public PortTariffDetailsResultBean getamount(String acctHdCode,String voyage, String port,String portseq);

	
	public List<PortTariffDetailsBean> getPortDetailsNewCalc(PortTariffDetailsBean objPortTariffDetailsBean );

	public String getExcelHeading(PortTariffDetailsBean port);
	
	public List getNewPorttariff(PortTariffDetailsBean bean, HashMap map, boolean refreshFlag);
	
	public List getNewPorttariffNew(PortTariffDetailsBean bean, HashMap map, boolean refreshFlag);

	public List getNewPorttariff1(PortTariffDetailsBean bean, HashMap map,String expense);

	public List getSHBSHKPorttariff1(PortTariffDetailsBean bean, HashMap map, String expense);

	public List getSOHARPorttariff(PortTariffDetailsBean bean, HashMap map);
	
	public double getContainerDetails(String voyage,String port,String type,String portseq);
	
	public List getUQRIQSKPorttariff(PortTariffDetailsBean bean, HashMap map, boolean refreshFlag);
	
	
	public void savePortTariffDetails(List<PortTariffBean> bean);

	
	public List getCMBPorttariff(PortTariffDetailsBean bean, HashMap map) ;
	public double getStevedorageDetails(String voyage,String port,String type,String portseq);
	public int NoOfdays(String startdate,String endDate);

	public List getCNSHAPorttariff(PortTariffDetailsBean bean, HashMap map);

	public double getnoofday(String departureDate, String berthedDate);

	public double getOndecLashen(String charge, String voyage, String port ,String portseq );

	List getSHBSHKPorttariff(PortTariffDetailsBean bean, HashMap map);

	public List getCMBPorttariff1(PortTariffDetailsBean bean, HashMap map, String expense);

	public List getUQRIQSKPorttariff1(PortTariffDetailsBean bean, HashMap map, String expense);

	public List getSOHARPorttariff1(PortTariffDetailsBean bean, HashMap map, String expense);

	public List<Map<String, Object>> getPortTariffChargeAmountOthers(String voyage, String port, int parseInt);

	public List<String> getPortTariffChargeAmountCostType(String voyageCode, String portCode, int parseInt);

	public List<Map<String, Object>> getPortCost(String voyageCode, String portCode, int parseInt, String aprv);

	public double getTotalCargoWeight(String voyage, String port);

	public Integer getOtherCostCheck(String voyageCode, String portCode, int parseInt);



}
