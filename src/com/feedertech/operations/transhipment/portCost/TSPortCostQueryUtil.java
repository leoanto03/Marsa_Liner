package com.feedertech.operations.transhipment.portCost;

public class TSPortCostQueryUtil {

	public static final String GetPort = "select port_code as portCode,port_name as portName from port_master";

	public static String sGetRateControlList = "select COST_ID as rateControlCode,POL as pol,POD as pod,stack,shipment,to_char(FROM_DT,'dd/mm/yyyy') as fromdate,to_char(TO_DT,'dd/mm/yyyy') as todate,currency,rate_type as rateType,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40,DI20,DI40,MI20,MI40," +
			"M20_aed,M40_aed,M45_aed,D20_aed,D40_aed,D45_aed,R20_aed,R40_aed,OOG20_aed,OOG40_aed,IMCO_20_aed,IMCO_40_aed,FLEXI_20_aed,FLEXI_40_aed,DI20_aed,DI40_aed,MI20_AED,MI40_AED,exchange_rate as exchangeRate,coalesce(port_type,'') as port_type  FROM TS_PORT_COST R ORDER BY COST_ID desc";

	public static String sGetRateControlEditList = "select COST_ID as rateControlCode,POL as pol,POD as pod,to_char(FROM_DT,'dd/MM/yyyy') as fromdate,to_char(TO_DT,'dd/MM/yyyy') as todate,currency,rate_type as rateType,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40,DI20,DI40,MI20,MI40, " +
			" M20_AED,M40_AED,M45_AED,D20_AED,D40_AED,D45_AED,R20_AED,R40_AED,OOG20_AED,OOG40_AED,IMCO_20_AED,IMCO_40_AED,FLEXI_20_AED,FLEXI_40_AED,DI20_AED,DI40_AED,MI20_AED,MI40_AED,exchange_rate as exchangeRate,stack,shipment,coalesce(port_type,'') as port_type " +
			" FROM TS_PORT_COST R where COST_ID=?";

	public static String GetContainerTypeList = "select CONTAINER_TYPE_ID as containertypeId,CONTAINER_TYPE as containertype from ts_port_container order by container_type_id ";

	public static String getRateControlCodeAutoIncrement = " SELECT CASE WHEN MAX(COST_ID) IS NULL THEN 'TC00001' ELSE rpad(MAX(COST_ID),'3','TC') " +
			" ||lpad(cast(cast((SUBSTRING(MAX(COST_ID),4)) as int)+1 as text),4,'0') END AS COST_ID  FROM TS_PORT_COST  where COST_ID like 'TC%' "; 
			//"SELECT CASE WHEN MAX(COST_ID) IS NULL THEN 'TC0001' ELSE rpad(to_char(rpad('TC',2)),2)|| lpad(to_char(MAX(TO_NUMBER(SUBSTR(COST_ID,3))+1)),4,0) END from TS_PORT_COST";

	public static String sAddRateControl = "insert into TS_PORT_COST(COST_ID,POL,FROM_DT,TO_DT,CURRENCY,RATE_TYPE, " +
			" M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40, " +
			" M20_AED,M40_AED,M45_AED,D20_AED,D40_AED,D45_AED,R20_AED,R40_AED,OOG20_AED,OOG40_AED,IMCO_20_AED,IMCO_40_AED,FLEXI_20_AED,FLEXI_40_AED," +
			" CREATED_BY,CREATED_DT,exchange_rate,stack,shipment,DI20,DI40,DI20_AED,DI40_AED,MI20,MI40,MI20_AED,MI40_AED,port_type)VALUES (?,?,?,?,?,?, " +
			" ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, " +
			" ?,now(),?,?,?,?,?,?,?,?,?,?,?,?)";

	//public static String sAddRateControlDetails = "insert into RATE_CONTROL_DTL(RATE_CTRL_ID,CONTAINER_TYPE,FLOOR_RATE,CEIL_RATE)values(?,?,?,?)";

	public static String sGetRateControlDetailList = "select CONTAINER_TYPE as containerTypeId,FLOOR_RATE as floorrate,CEIL_RATE as ceilrate from RATE_CONTROL_DTL where RATE_CTRL_ID=?";

	public static String sGetRateControlDetailEditList = "select rc.CONTAINER_TYPE as containerTypeId,rc.FLOOR_RATE as floorrate,rc.CEIL_RATE as ceilrate,c.container_type as containertype from RATE_CONTROL_DTL rc left join container_type c on c.CONTAINER_TYPE_ID = rc.CONTAINER_TYPE where rc.RATE_CTRL_ID=?";

/*	public static String sDeleteRateControlDetails = "delete from TS_PORT_COST where RATE_CTRL_ID = ?";*/

	public static String sDeleteRateControl = "delete from TS_PORT_COST where COST_ID = ?";

	public static String sUpdateRateControlDetails = "update rate_control_dtl set FLOOR_RATE =:floorrate ,CEIL_RATE = :ceilrate where RATE_CTRL_ID = :rateControlCode and container_type= :containertypeId";

	public static String sUpdateRateControl = "update TS_PORT_COST set POL=?,FROM_DT=?,TO_DT=?,CURRENCY=?,RATE_TYPE=?,M20=?,M40=?,M45=?,D20=?,D40=?,D45=?,R20=?,R40=?,OOG20=?,OOG40=?,IMCO_20=?,IMCO_40=?,FLEXI_20=?,FLEXI_40=?, " +
			" M20_AED=?,M40_AED=?,M45_AED=?,D20_AED=?,D40_AED=?,D45_AED=?,R20_AED=?,R40_AED=?,OOG20_AED=?,OOG40_AED=?,IMCO_20_AED=?,IMCO_40_AED=?,FLEXI_20_AED=?,FLEXI_40_AED=?, " +
			" MODIFIED_BY=?,MODIFIED_DT= now(),exchange_rate = ?, shipment = ?, DI20 = ?, DI40 = ?, DI20_AED = ?, DI40_AED = ?, MI20 = ?, MI40 = ?, MI20_AED = ?, MI40_AED = ? , port_type = ?, stack = ?  where COST_ID = ? ";
	
	public static String addEmailBAnk = "insert into email_bank  (email_bank_id,customer_category,customer_name,mail_id,mlo_active,created_by,created_dt)values(?,?,?,?,?,?,now())";
	
	public static String code="	SELECT CASE WHEN MAX(email_bank_id) IS NULL  THEN 'EB001' ELSE rpad(MAX(email_bank_id),2,'EB')|| lpad(cast(cast((SUBSTRING(MAX(email_bank_id),3)) as int)+1  as text),3,'0') END FROM email_bank";
	
	public static String list="select mm.mlo_code as customercode, email_bank_id as emailBankID,customer_category as customerCategory,mlo_name as customer,mm.mlo_short_name as customerShortName from email_bank eb  join MLO_MASTER mm on mm.mlo_code=eb.customer_name and eb.mlo_active not in ('N') order by email_bank_id desc";
	
	public static String emailbank_list_excel="select mm.mlo_code as customercode, email_bank_id as emailBankID,customer_category as customerCategory,mlo_name as customer,mail_id as emailid,mm.mlo_short_name as customerShortName from email_bank eb  join MLO_MASTER mm on mm.mlo_code=eb.customer_name and eb.mlo_active not in ('N') order by email_bank_id desc";

	public static String edit="select email_bank_id as customercode,customer_category as customerCategory,customer_name as customer,mail_id as emailid from email_bank where email_bank_id=?";
	
	public static String update="update email_bank set customer_name=?,customer_category=?,mail_id=?,modified_by=?,modified_dt=now() where email_bank_id=?";
	
	public static String delete="delete from email_bank where email_bank_id=? ";
	
	public static final String EXCEL_LIST="select stack as stack,COST_ID as rateControlCode,POL as port,to_char(FROM_DT,'dd/mm/yyyy') as fromdate,to_char(TO_DT,'dd/mm/yyyy') as todate,currency,rate_type as rateType,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40,DI20,DI40, " + 
			" M20_aed,M40_aed,M45_aed,D20_aed,D40_aed,D45_aed,R20_aed,R40_aed,OOG20_aed,OOG40_aed,IMCO_20_aed,IMCO_40_aed,FLEXI_20_aed,FLEXI_40_aed,DI20_aed,DI40_aed,exchange_rate as exchangeRate,to_char(created_dt,'dd/mm/yyyy') as createddt,coalesce(GET_EMPNAME(R.CREATED_BY),'') createdby FROM TS_PORT_COST R  ORDER BY COST_ID desc";

	public static final String MISSING_TARIFF_ALERT = "select vp.voyage_id as voyage, vp.from_port_id || '-' || vp.port_sequence as port, TO_CHAR(vp.eta, 'DD/MM/YYYY') as etaDate from voyage_port vp where vp.eta > now() + interval '2 hours' and vp.eta < now() + interval '10 days' and vp.is_next_voyage = 'N' "
			+ "and vp.from_port_id not in (SELECT DISTINCT ON (pol) pol FROM TS_PORT_COST tdc WHERE from_dt < now() and to_dt > now() ORDER BY pol, to_dt DESC) "
			+ "order by eta asc";
	
	public static final String ADD_JVT = "call sp_add_jvt(?, ?, ?, ?)";

	public static final String ADD_TS_THC_BREAKUP = "INSERT INTO ts_thc_tariff_charge_amount (loading_no, voyage, port, port_sequence, customer, system_narration, bc_amount, tc_amount, created_by, created_date, approved_from) "
			+ "SELECT loading_no, voyage_id, port1, portseq, customer, systemnarration1, credit, 0 AS debit, 'M001'::text, NOW(), 'CORRECTION APPROVAL-' || ? "
			+ "FROM "
			+ "fn_jv_ts_port_cost_by_loading(?) AS lcost "
			+ "WHERE account_head = '20050017' AND NULL_OR_EMPTY(systemnarration1) = FALSE";
	
	public static final String GET_VOYAGE_BY_LOADING = "select voyage_id from loading_summary ls where ls.loading_id = ?";
	
	public static final String GET_APPROVED_COUNT = "select count(*) from journalvoucher_dtl jd where jd.journal_account_head = '20050017' and (jd.journal_no like 'MJVTS%' or jd.journal_no like 'SJVTS%') and jd.journal_narration like ?";
	
	public static final String GET_REVERSED_COUNT = "select count(*) from journalvoucher_dtl jd where jd.journal_account_head = '20050017' and (jd.journal_no like 'RMJVTS%' or jd.journal_no like 'RSJVTS%') and jd.journal_narration like ?";
	
	public static final String GET_TS_THC_DEBIT_ACCOUNT_HEAD = "select account_head from fn_get_ts_thc_debit_account_head(?)";
	
}
