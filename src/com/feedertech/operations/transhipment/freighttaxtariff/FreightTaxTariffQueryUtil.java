package com.feedertech.operations.transhipment.freighttaxtariff;

public class FreightTaxTariffQueryUtil {

	public static final String getFreightTaxTariffCodeAutoIncrement = " SELECT CASE WHEN MAX(cost_id) IS NULL THEN 'FT00001' ELSE rpad(MAX(cost_id),'3','FT') " +
			" ||lpad(cast(cast((SUBSTRING(MAX(cost_id),4)) as int)+1 as text),4,'0') END AS cost_id  FROM freight_tax_tariff  where cost_id like 'FT%' ";
	public static final String sAddFreightTaxControl = ""
			+ "INSERT into freight_tax_tariff "
			+ "(cost_id, pol, pod, from_dt, to_dt, currency,rate, created_by,created_dt) "
			+ "VALUES(?,?,?,?,?,?,?,?,now())";
	public static final String sGetFreightTaxTariffList =  ""
			+ "select COST_ID as rateControlCode,POL as pol,POD as pod,to_char(FROM_DT,'dd/mm/yyyy') as fromdate,to_char(TO_DT,'dd/mm/yyyy') as todate,currency,rate  FROM freight_tax_tariff  ORDER BY COST_ID desc";
	public static final String sGetEditList = ""
			+ "select COST_ID as rateControlCode,POL as pol,POD as pod,to_char(FROM_DT,'dd/MM/yyyy') as fromdate,to_char(TO_DT,'dd/MM/yyyy') as todate,currency,rate FROM freight_tax_tariff R where COST_ID= ?";
	public static final String supdateFreightTaxControl = "update freight_tax_tariff set pol=?,pod=?,from_dt=?,to_dt=?,currency=? ,rate = ?, MODIFIED_BY=?,MODIFIED_DT= now() where COST_ID = ?";
	public static final String sDeleteTax = "delete from freight_tax_tariff where COST_ID = ?";

}
