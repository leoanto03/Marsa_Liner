package com.feedertech.operations.transhipment.aqabatariff;

public class AqabaTariffQueryUtil {

	public static final String getAutoIncrement = " SELECT CASE WHEN MAX(cost_id) IS NULL THEN 'AT00001' ELSE rpad(MAX(cost_id),'3','AT') " +
			" ||lpad(cast(cast((SUBSTRING(MAX(cost_id),4)) as int)+1 as text),4,'0') END AS cost_id  FROM aqaba_port_tariff  where cost_id like 'AT%' ";
	public static final String sAddaqabatariff = "insert into aqaba_port_tariff(COST_ID,Port,FROM_DT,TO_DT,CURRENCY,TYPE,mlo_category,D20,D40,DG20,DG40,CREATED_BY,CREATED_DT) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,now())";

	public static final String sGetEditList = "select COST_ID as rateControlCode,port as pol,to_char(FROM_DT,'dd/MM/yyyy') as fromdate,to_char(TO_DT,'dd/MM/yyyy') as todate,currency,type,mlo_category as CusCategory,d20,d40,dg20,dg40 FROM aqaba_port_tariff where COST_ID=?";
			
	public static final String GetContainerTypeList = "select CONTAINER_TYPE_ID as containertypeId,CONTAINER_TYPE as containertype from aq_port_container order by container_type_id ";
	public static final String sGetList = "select COST_ID as rateControlCode,port as pol,to_char(FROM_DT,'dd/MM/yyyy') as fromdate,to_char(TO_DT,'dd/MM/yyyy') as todate,currency,type,mlo_category as CusCategory,d20,d40,dg20,dg40 FROM aqaba_port_tariff ORDER BY COST_ID desc";
	
	public static final String sUpdate = "update aqaba_port_tariff set port=?,FROM_DT=?,TO_DT=?,CURRENCY=?,TYPE=?,mlo_category=?,D20=?,D40=?,dg20 = ? ,dg40 = ?,MODIFIED_BY=?,MODIFIED_DT= now() where COST_ID = ?";
	
	public static final String sDelete = "delete from aqaba_port_tariff where COST_ID = ?";
	

}