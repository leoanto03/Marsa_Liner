package com.feedertech.operations.transhipment.otherPortCost;

public class OtherPortCostQueryUtil {
	public static final String GetPort = "select port_code as portCode,port_name as portName from port_master";

	public static String sGetRateControlList = "select COST_ID as rateControlCode,POL as pol,POD as pod,stack,to_char(FROM_DT,'dd/mm/yyyy') as fromdate,to_char(TO_DT,'dd/mm/yyyy') as todate,currency,rate_type as rateType,load_type as loadType,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40," +
			"M20_aed,M40_aed,M45_aed,D20_aed,D40_aed,D45_aed,R20_aed,R40_aed,OOG20_aed,OOG40_aed,IMCO_20_aed,IMCO_40_aed,FLEXI_20_aed,FLEXI_40_aed,coalesce(DI20,0) DI20,coalesce(DI40,0) DI40,coalesce(DI20_AED,0) DI20_AED,coalesce(DI40_AED,0) DI40_AED,exchange_rate as exchangeRate,load_type as loadType  FROM OTHER_PORT_COST R ORDER BY COST_ID desc";

	public static String sGetRateControlEditList = "select COST_ID as rateControlCode,POL as pol,POD as pod,to_char(FROM_DT,'dd/MM/yyyy') as fromdate,to_char(TO_DT,'dd/MM/yyyy') as todate,currency,rate_type as rateType,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40, " +
			" M20_AED,M40_AED,M45_AED,D20_AED,D40_AED,D45_AED,R20_AED,R40_AED,OOG20_AED,OOG40_AED,IMCO_20_AED,IMCO_40_AED,FLEXI_20_AED,FLEXI_40_AED,coalesce(DI20,0) DI20,coalesce(DI40,0) DI40,coalesce(DI20_AED,0) DI20_AED,coalesce(DI40_AED,0) DI40_AED,coalesce(MI20,0) MI20,coalesce(MI40,0) MI40,coalesce(MI20_AED,0) MI20_AED,coalesce(MI40_AED,0) MI40_AED,exchange_rate as exchangeRate,stack,load_type as loadType " +
			" FROM OTHER_PORT_COST R where COST_ID=?";

	public static String GetContainerTypeList = "select CONTAINER_TYPE_ID as containertypeId,CONTAINER_TYPE as containertype from ts_port_container order by container_type_id ";

	public static String getRateControlCodeAutoIncrement = " SELECT CASE WHEN MAX(COST_ID) IS NULL THEN 'OC00001' ELSE rpad(MAX(COST_ID),'3','OC') " +
			" ||lpad(cast(cast((SUBSTRING(MAX(COST_ID),4)) as int)+1 as text),4,'0') END AS COST_ID  FROM OTHER_PORT_COST  where COST_ID like 'OC%' "; 
			//"SELECT CASE WHEN MAX(COST_ID) IS NULL THEN 'TC0001' ELSE rpad(to_char(rpad('TC',2)),2)|| lpad(to_char(MAX(TO_NUMBER(SUBSTR(COST_ID,3))+1)),4,0) END from OTHER_PORT_COST";

	public static String sAddRateControl = "insert into OTHER_PORT_COST(COST_ID,POL,FROM_DT,TO_DT,CURRENCY,RATE_TYPE,LOAD_TYPE," +
			" M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40, " +
			" M20_AED,M40_AED,M45_AED,D20_AED,D40_AED,D45_AED,R20_AED,R40_AED,OOG20_AED,OOG40_AED,IMCO_20_AED,IMCO_40_AED,FLEXI_20_AED,FLEXI_40_AED," +
			" CREATED_BY,CREATED_DT,exchange_rate,stack,DI20,DI40,DI20_AED,DI40_AED,MI20,MI40,MI20_AED,MI40_AED)VALUES (?,?,?,?,?,?,?, " +
			" ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, " +
			" ?,now(),?,?,?,?,?,?,?,?,?,?)";

	//public static String sAddRateControlDetails = "insert into RATE_CONTROL_DTL(RATE_CTRL_ID,CONTAINER_TYPE,FLOOR_RATE,CEIL_RATE)values(?,?,?,?)";

	public static String sGetRateControlDetailList = "select CONTAINER_TYPE as containerTypeId,FLOOR_RATE as floorrate,CEIL_RATE as ceilrate from RATE_CONTROL_DTL where RATE_CTRL_ID=?";

	public static String sGetRateControlDetailEditList = "select rc.CONTAINER_TYPE as containerTypeId,rc.FLOOR_RATE as floorrate,rc.CEIL_RATE as ceilrate,c.container_type as containertype from RATE_CONTROL_DTL rc left join container_type c on c.CONTAINER_TYPE_ID = rc.CONTAINER_TYPE where rc.RATE_CTRL_ID=?";

/*	public static String sDeleteRateControlDetails = "delete from OTHER_PORT_COST where RATE_CTRL_ID = ?";*/

	public static String sDeleteRateControl = "delete from OTHER_PORT_COST where COST_ID = ?";

	public static String sUpdateRateControlDetails = "update rate_control_dtl set FLOOR_RATE =:floorrate ,CEIL_RATE = :ceilrate where RATE_CTRL_ID = :rateControlCode and container_type= :containertypeId";

	public static String sUpdateRateControl = "update OTHER_PORT_COST set POL=?,FROM_DT=?,TO_DT=?,CURRENCY=?,RATE_TYPE=?,LOAD_TYPE=?,M20=?,M40=?,M45=?,D20=?,D40=?,D45=?,R20=?,R40=?,OOG20=?,OOG40=?,IMCO_20=?,IMCO_40=?,FLEXI_20=?,FLEXI_40=?, " +
			" M20_AED=?,M40_AED=?,M45_AED=?,D20_AED=?,D40_AED=?,D45_AED=?,R20_AED=?,R40_AED=?,OOG20_AED=?,OOG40_AED=?,IMCO_20_AED=?,IMCO_40_AED=?,FLEXI_20_AED=?,FLEXI_40_AED=?, " +
			" MODIFIED_BY=?,MODIFIED_DT= now(),exchange_rate = ?, DI20 = ?, DI40 = ?, DI20_AED = ?, DI40_AED = ?, MI20 = ?, MI40 = ?, MI20_AED = ?, MI40_AED = ? where COST_ID = ? ";
	
	public static String addEmailBAnk = "insert into email_bank  (email_bank_id,customer_category,customer_name,mail_id,created_by,created_dt)values(?,?,?,?,?,now())";
	
	public static String code="	SELECT CASE WHEN MAX(email_bank_id) IS NULL  THEN 'EB001' ELSE rpad(MAX(email_bank_id),2,'EB')|| lpad(cast(cast((SUBSTRING(MAX(email_bank_id),3)) as int)+1  as text),3,'0') END FROM email_bank";
	
	public static String list="select email_bank_id as customercode,customer_category as customerCategory,mlo_name as customer from email_bank eb  join MLO_MASTER mm on mm.mlo_code=eb.customer_name and eb.mlo_active not in ('N') order by email_bank_id desc";
	
	public static String edit="select email_bank_id as customercode,customer_category as customerCategory,customer_name as customer,mail_id as emailid from email_bank where email_bank_id=?";
	
	public static String update="update email_bank set customer_name=?,customer_category=?,mail_id=?,modified_by=?,modified_dt=now() where email_bank_id=?";
	
	public static String delete="delete from email_bank where email_bank_id=? ";

}
