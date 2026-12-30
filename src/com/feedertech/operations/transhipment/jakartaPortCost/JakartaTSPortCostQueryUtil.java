package com.feedertech.operations.transhipment.jakartaPortCost;

public class JakartaTSPortCostQueryUtil {
	
	public static final String getRateControlCodeAutoIncrement = "SELECT CASE WHEN MAX(COST_ID) IS NULL THEN 'JTC00001' ELSE rpad(MAX(COST_ID),'4','JTC') ||lpad(cast(cast((SUBSTRING(MAX(COST_ID),4)) as int)+1 as text),4,'0') END AS COST_ID  FROM ts_port_cost_idjkt where COST_ID like 'JTC%' ";
	
	public static final String EXCEL_LIST="select * from vw_excel_jakarta";

	public static final String insertCharges =  "insert into ts_port_cost_idjkt_charges (cost_id,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,TRANS_PORT_ID) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_CHARGES_SUR = " select distinct cost_id,QPP_ID, SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,trid from (select  sm.trid,cost_id,QPP_ID, SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from ts_port_cost_idjkt_charges qc , surcharge_master sm WHERE cost_id=?  and qc.SURCHARGE_ID =sm.SUR_CODE ) a order by trid";

	public static final String INSERT_FILES = "insert into jakarta_files(quotation_no,file_name,file_path) values(?,?,?)";

	public static String sGetRateControlList = "select COST_ID as rateControlCode,mlo_short_name||'-'||mlo_name as mlo, payer_short_name||'-'||payer_name as payer, POL as pol,stack,shipment,to_char(FROM_DT,'dd/mm/yyyy') as fromdate,to_char(TO_DT,'dd/mm/yyyy') as todate,currency, "
			+ " rate_type as rateType,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40,DI20,DI40,MI20,MI40,M20_aed,M40_aed,M45_aed,D20_aed,D40_aed,D45_aed,R20_aed,R40_aed,OOG20_aed,OOG40_aed,IMCO_20_aed,IMCO_40_aed,FLEXI_20_aed,FLEXI_40_aed,DI20_aed,DI40_aed,MI20_AED,MI40_AED,exchange_rate as exchangeRate,coalesce(port_type,'') as port_type  FROM ts_port_cost_idjkt R left join mlo_master  mm on mm.mlo_code = R.cust_code left join payer_master pm on pm.payer_code = R.payer_id ORDER BY COST_ID desc";

	public static String sGetRateControlEditList = "select COST_ID as rateControlCode,cust_code as mlo,mm.mlo_short_name||'-'||mm.mlo_name as mloName, payer_id as payer,pm.payer_short_name||'-'||pm.payer_name as payerName,POL as pol,to_char(FROM_DT,'dd/MM/yyyy') as fromdate,to_char(TO_DT,'dd/MM/yyyy') as todate,currency,rate_type as rateType,exchange_rate as exchangeRate,stack,shipment,coalesce(port_type,'') as port_type,em.emp_id||'-'||em.emp_name as empname,to_char(R.created_dt,'dd/mm/yyyy') createddt  FROM ts_port_cost_idjkt R left join employee_master em on em.emp_id = R.created_by left join mlo_master mm on mm.mlo_code = cust_code left join payer_master pm on pm.payer_code = payer_id  where COST_ID=?";

	public static String GetContainerTypeList = "select CONTAINER_TYPE_ID as containertypeId,CONTAINER_TYPE as containertype from ts_port_container order by container_type_id ";

	public static String sAddRateControl = "insert into ts_port_cost_idjkt(COST_ID,cust_code,payer_id,POL,FROM_DT,TO_DT,CURRENCY,RATE_TYPE, " +
			" CREATED_BY,CREATED_DT,exchange_rate,stack,shipment,port_type)VALUES (?,?,?,?,?,?,?,?,?,now(),?,?,?,?)";
	
	public static String sDeleteRateControl = "delete from ts_port_cost_idjkt where COST_ID = ?";
	
	public static String sUpdateRateControl = "update ts_port_cost_idjkt set cust_code = ?, payer_id = ?, POL=?,FROM_DT=?,TO_DT=?,CURRENCY=?,RATE_TYPE=?, " +
			" MODIFIED_BY=?,MODIFIED_DT= now(),exchange_rate = ?, shipment = ?, port_type = ? ,stack = ? where COST_ID = ? ";

	public static String sDeleteRateControlCharges = "delete from ts_port_cost_idjkt_charges where COST_ID = ?";

	public static String getSurcharge = "select sur_code,sur_name from surcharge_master where sur_code in ('SC0027','SC0025','SC0026','SC0089','SC0090') and active='Y' order by TRID ";
	

}
