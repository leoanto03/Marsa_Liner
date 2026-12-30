package com.feedertech.salesmktg.stackcost;

public class StackCostQueryUtil {

	public static String VIEW_DATA = "select  STACK_COST_ID stackCostId,SIMCOMPANYNAME(CUSTOMER) CUSTOMER ,to_char(from_date,'dd/mm/yyyy') fromDate, to_char(to_date,'dd/mm/yyyy') toDate, coalesce(D20,0) D20,coalesce(D40,0) D40,coalesce(D45,0) D45, coalesce(M20,0) M20,coalesce(M40,0) M40,coalesce(M45,0) M45, coalesce(R20,0) R20,coalesce(R40,0) R40,coalesce(OOG20,0) OOG20,coalesce(OOG40,0) OOG40, coalesce(RI20,0) RI20,coalesce(RI40,0) RI40,coalesce(IMCO_20,0) imco20,coalesce(IMCO_40,0) imco40,coalesce(IMCO_51_20,0) imco5120,coalesce(IMCO_51_40,0) imco5140,get_payer_shortname(payer_id) payer,activity_type as activitytype,to_char(created_dt,'dd/mm/yyyy') as createdDate,coalesce(GET_EMPNAME(CREATED_BY),'') createdby,(case when deactive  IS NOT NULL then true else false end) deactive from STACK_COST  order by deactive,STACK_COST_ID desc";

	public static String getCustomerList = "select MLO_CODE as customerCode,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as customer ,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as id,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as text"
			+ " from MLO_MASTER order by MLO_MASTER.MLO_CODE";

	public static String getBillIdAutoIncrement = "select 'SC'|| nextval('STACK_COST_ID_SEQ') ";

	public static String sAddStackCost = "INSERT INTO STACK_COST (STACK_COST_ID,CUSTOMER,FROM_DATE,TO_DATE, D20,D40,D45, M20,M40,M45, R20,R40,OOG20,OOG40, RI20,RI40,created_by,created_dt,IMCO_51_20,IMCO_51_40,payer_id,IMCO_20,IMCO_40,activity_type)"
			+ " VALUES (?,?,to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'), ?,?,?, ?,?,?, ?,?,?,?, ?,?,?,now(),?,?,?,?,?,?)";

	public static String sUpdateStackCost = "update STACK_COST set CUSTOMER=?,FROM_DATE= to_date(?,'dd-mm-yy'),TO_DATE=to_date(?,'dd-mm-yy'), D20=?,D40=?,D45=?, M20=?,M40=?,M45=?, R20=?,R40=?,OOG20=?,OOG40=?, RI20=?,RI40=?,MODIFIED_BY=?,MODIFIED_DT=now(),IMCO_51_20=?,IMCO_51_40=?,payer_id=?,IMCO_20=?,IMCO_40=?,activity_type=? where STACK_COST_ID=?";

	public static String EDIT_DATA = "select  STACK_COST_ID stackCostId,CUSTOMER mlo ,to_char(from_date,'dd/mm/yyyy') fromDate,"
			+ " to_char(to_date,'dd/mm/yyyy') toDate, coalesce(D20,0) D20,coalesce(D40,0) D40,coalesce(D45,0) D45, coalesce(M20,0) M20,coalesce(M40,0) M40,coalesce(M45,0) M45, coalesce(R20,0) R20,coalesce(R40,0) R40,coalesce(OOG20,0) OOG20,coalesce(OOG40,0) OOG40, "
			+ "coalesce(RI20,0) RI20,coalesce(RI40,0) RI40,coalesce(IMCO_20,0) imco20,coalesce(IMCO_40,0) imco40,coalesce(IMCO_51_20,0) imco5140,coalesce(IMCO_51_40,0) imco5120,payer_id payer,null_or_empty(activity_type,'FULL') as activitytype,deactive from STACK_COST where STACK_COST_ID=?";

	public static String updateActivate = " update STACK_COST set deactive = ? where STACK_COST_ID=? ";

	public static String getMailId = "select email_id as emailId,emp_name as createdBy,to_char(now(),'dd/mm/yyyy hh:mm') as createdDate from employee_master where emp_id = ?";

	public final static String DELPORT = "delete from STACK_COST where STACK_COST_ID=?";
	
	public final static String GET_MAX_INVOICEDT="SELECT "+
			"  to_char(max(to_date(a.exp_arrive_date::text, 'dd-mon-yyyy'::text)),'dd/mm/yyyy') AS created_dt "+
            " FROM stack_usage s  "+
       "JOIN ( SELECT DISTINCT null_or_empty(trans_discharge_load.stackusg_type, 'FULL'::character varying) AS stackusg_type, "+
        "             trans_discharge_load.stack_usage_id, "+
         "            trans_discharge_load.book_dtl_id, "+
          "           trans_discharge_load.line_code, "+
           "          trans_discharge_load.payer_id, "+
            "         trans_discharge_load.exp_arrive_date"+
              "      FROM trans_discharge_load"+
               "    WHERE trans_discharge_load.shipment_term::text = 'STACKUSAGE'::text) a ON a.stack_usage_id::text = s.stack_usage_id::text"+
      " WHERE (s.stack_invoice_id IS NOT NULL AND s.stack_invoice_id::text <> ''::text) and stackusg_type not in ('ONE SIDE ACTIVITY')  and stack_cost_id=?";
	
	public final static String GET_STACK_COUNT="select count(*) from stack_usage where stack_cost_id=?";
	
	public static final String EXCEL_LIST="select stack as stack,COST_ID as rateControlCode,POL as port,to_char(FROM_DT,'dd/mm/yyyy') as fromdate,to_char(TO_DT,'dd/mm/yyyy') as todate,currency,rate_type as rateType,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40,DI20,DI40, " + 
			" M20_aed,M40_aed,M45_aed,D20_aed,D40_aed,D45_aed,R20_aed,R40_aed,OOG20_aed,OOG40_aed,IMCO_20_aed,IMCO_40_aed,FLEXI_20_aed,FLEXI_40_aed,DI20_aed,DI40_aed,exchange_rate as exchangeRate,to_char(created_dt,'dd/mm/yyyy') as createddt,coalesce(GET_EMPNAME(R.CREATED_BY),'') createdby FROM TS_PORT_COST R  ORDER BY COST_ID desc";

	public static final String getMlo = "select mlo_name from mlo_master where mlo_code = ?";

	public static final String getPayer = "select payer_name from payer_master where payer_code = ?";


}
