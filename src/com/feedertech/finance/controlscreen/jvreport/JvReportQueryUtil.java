package com.feedertech.finance.controlscreen.jvreport;

public class JvReportQueryUtil {

	public static String GET_JV_TARIFF_DATA = "select a.voyage_id,a.pol,b.JV_TARIFF_PARTNER_ID,b.JV_TYPE_NAME,b.pod,a.mlo,a.mlo_short_name,b.slot_short_name,a.M20  M20qty,a.M40 M40qty,a.M45 M45qty,a.R20 R20qty, "
			+ " a.R40 as R40qty,a.D20 D20qty, a.D40 D40qty,a.D45 D45qty,a.RI20 RI20qty,a.RI40 RI40qty,a.OOG20 OOG20qty,a.OOG40 OOG40qty,sailing_dt , "
			+ " b.M20 M20rte,b.M40 M40rte,b.M45 M45rte,b.R20 R20rte,b.R40 as R40rte,b.D20 D20rte,b.sur_name, b.D40 D40rte,b.D45 D45rte, "
			+ " b.RI20 RI20rte,b.RI40 RI40rte,b.OOG20 OOG20rte,b.OOG40 OOG40rte ,(a.M20+a.R20+a.D20+a.RI20+a.OOG20)+2*(a.M40+a.M45+a.D40+a.D45+a.R40+a.RI40+a.OOG40) totalteus,((b.M20*a.M20)+(b.M40*a.M40)+(b.M45*a.M45)+(b.D20*a.D20)+(b.D40*a.D40)+(b.D45*a.D45)+(b.R20*a.R20)+(b.R40*a.R40)+(b.RI20*a.RI20)+(b.RI40*a.RI40)+(b.OOG20*a.OOG20)+(b.OOG40*a.OOG40)) rev from (select voyage_id,POL,POD,MLO,mlo_short_name,M20,M40,M45,R20,R40,D20,D40,D45,RI20,RI40,OOG20,OOG40,sailing_dt from loading_summary,mlo_master m where m.MLO_code=loading_summary.MLO)a, "
			+ "(select JV_TARIFF.JV_TARIFF_PARTNER_ID,JV_TARIFF.JV_TARIFF_NO,JV_TARIFF.CUSTOMER,sur_short_name,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod, JV_TARIFF_PORT_PAIR.slot,JVM.JV_TYPE_NAME,m.mlo_short_name slot_short_name,surcharge_master.sur_name, M20,M40,M45,case when surcharge_id not in ('SC0003','SC0004','SC0006') THEN D20 ELSE 0.0 END D20, case when surcharge_id not in ('SC0003','SC0004','SC0006') THEN D40 ELSE 0.0 END D40, case when surcharge_id not in ('SC0003','SC0004','SC0006') THEN D45 ELSE 0.0 END D45, case when surcharge_id in ('SC0003') THEN D20 ELSE 0.0 END R20, case when surcharge_id in ('SC0003') THEN D40 ELSE 0.0 END R40, case when surcharge_id in ('SC0004') THEN D20 ELSE 0.0 END RI20, case when surcharge_id in ('SC0004') THEN D40 ELSE 0.0 END RI40, case when surcharge_id in ('SC0006') THEN D20 ELSE 0.0 END OOG20, case when surcharge_id in ('SC0006') THEN D40 ELSE 0.0 END OOG40 from JV_TARIFF_CONTAINER_CHARGES,surcharge_master,JV_TARIFF_PORT_PAIR, JV_TARIFF,mlo_master m,JV_TYPE_MASTER JVM where  m.mlo_code=JV_TARIFF_PORT_PAIR.slot and JV_TARIFF_CONTAINER_CHARGES.surcharge_id=surcharge_master.sur_code and JV_TARIFF.JV_TARIFF_NO=JV_TARIFF_PORT_PAIR.JV_TARIFF_NO and JVM.JV_TYPE_CODE = JV_TARIFF_PARTNER_ID and JV_TARIFF_PORT_PAIR.JV_TARIFF_NO =JV_TARIFF_CONTAINER_CHARGES.JV_TARIFF_NO and "
			+ " JV_TARIFF_PORT_PAIR.JVT_ID =JV_TARIFF_CONTAINER_CHARGES.JVT_ID)b where a.MLO=B.CUSTOMER and a.POL=B.POL and a.POD=b.POD";

	public static String GET_VOYAGE = " select voyage_id as id,voyage_id as text from voyage order by voyage_id";

	public static String GET_JV_PARTNER = "select JV_SHARE from JV_TYPE_SHARE_SERVICE "
			+ "INNER join JV_TYPE_DEFINITION on JV_TYPE_SHARE_SERVICE.JV_TYPE_DEFN_CODE=JV_TYPE_DEFINITION.JV_TYPE_DEFN_CODE "
			+ "where jv_type_code =? and JV_PARNER_NAME=? and JV_SERVICE_CODE=?";

	public static String INSERT_JOUR_HDR = "INSERT INTO JOURNALVOUCHER_HDR (JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, REF_NO)"
			+ " values(?,?,?,?,?,?)";

	public static String INSERT_JOUR_DTL = "INSERT INTO JOURNALVOUCHER_DTL(JOURNAL_NO, JOURNAL_ACCOUNT_HEAD, JOURNAL_CURRENCY, JOURNAL_EXCHANGE_RATE, JOURNAL_DEBIT,"
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION, JOURNAL_VOYAGE, JOURNAL_VESSEL, JOURNAL_SECTOR, "
			+ " SUB_GROUP_CODE, JOURNAL_DEBITUSD, JOURNAL_CREDITUSD, SL_NO, SUB_ACCOUNT_CODE, COMPANY, REF_NO)"
			+ " values(?,?,'USD',1,?,?,?,?,?,?,"
			+ " ?,?,?,?,?,?,?)";

	public static String VW_JV_TARIFF = "select * from vw_jv_report(?,?) ";
	public static String GET_EXCEL_QUERY = " select distinct quotrev,quotation_no,JV_TARIFF_NO,loading_id,MLO_CATEGORY,JV_TYPE_NAME,voyage_id,sector_id,POL,pod,to_char(sailing_dt,'dd/MM/yyyy') sailing_dt,mlo_short_name,SLOT slotname,R20,R40,"
			+ " DI20,DI40,RI20,RI40,MI20,MI40, TOTAL_EMPTY_20  ,TOTALTEUS,oog20,oog40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40, TOTAL_EMPTY_40, TOTAL_LADEN_20, TOTAL_LADEN_40,OOG_SLOT_LOSS, "
			+ " M20qty,M40qty,M45qty,D20qty,D40qty,D45qty,R20qty,R40qty,IMCOD20qty ,REMARKS,OOG20qty,OOG40qty,IMCOD40qty,FLEXID20qty,FLEXID40qty,CBRD20qty CBRD20,CBRD40qty CBRD40, rev "
			+ " ,THCM20qty,THCM40qty,THCD20qty,THCD40qty,CRSM20qty,CRSM40qty,CRSD20qty,CRSD40qty,ECRSM20qty,ECRSM40qty,ECRSM45qty,ECRSD20qty"
			+ " ,ECRSD40qty,ECRSD45qty,CBRM20qty,CBRM40qty,CBRD20qty,CBRD40qty,EWRIM20qty,EWRIM40qty,EWRIM45qty,EWRID20qty,EWRID40qty,EWRID45qty,imco51D20qty ,imco51D40qty,fpod,IMCOTHCD20qty, IMCOTHCD40qty,IMCOTHCD45qty,RFTHCD20qty, RFTHCD40qty,RFTHCD45qty,OOGTHCD20qty,OOGTHCD40qty,subslotname, case when not null_or_empty(special)  then special when  null_or_empty(special)  then '-' end as special,quoteremarks,BAFD20qty,BAFD40qty ,BAFD45qty,BAFM20qty,BAFM40qty ,BAFM45qty ,BAFR20qty,BAFR40qty ,BAFOOG20qty,BAFOOG40qty ,BAFRI20qty ,BAFRI40qty";
			


	public static String VW_PQ_TARIFF = "select * from vw_pq_rev_report_new(?) ";
	public static String GET_EXCEL_QUERY_PQ = " select distinct quotrev,quotation_no,bl_pqno,loading_id,MLO_CATEGORY,voyage_id,sector_id,POL,pod,to_char(sailing_dt,'dd/MM/yyyy') sailing_dt,mlo_short_name,SLOT slotname,m20,m40,m45,d20,d40,d45,R20,R40,"
			+ " DI20,DI40,RI20,RI40,MI20,MI40, TOTAL_EMPTY_20  ,TOTALTEUS,oog20,oog40,IMCO_20,IMCO_40,FLEXI_20,FLEXI_40, TOTAL_EMPTY_40, TOTAL_LADEN_20, TOTAL_LADEN_40,OOG_SLOT_LOSS, "
			+ " M20qty,M40qty,M45qty,D20qty,D40qty,D45qty,R20qty,R40qty,IMCOD20qty ,REMARKS,OOG20qty,OOG40qty,IMCOD40qty,FLEXID20qty,FLEXID40qty,CBRD20qty CBRD20,CBRD40qty CBRD40, rev "
			+ " ,THCM20qty,THCM40qty,THCD20qty,THCD40qty,CRSM20qty,CRSM40qty,CRSD20qty,CRSD40qty,ECRSM20qty,ECRSM40qty,ECRSM45qty,ECRSD20qty"
			+ " ,ECRSD40qty,ECRSD45qty,CBRM20qty,CBRM40qty,CBRD20qty,CBRD40qty,EWRIM20qty,EWRIM40qty,EWRIM45qty,EWRID20qty,EWRID40qty,EWRID45qty,imco51D20qty ,imco51D40qty,fpod,IMCOTHCD20qty, IMCOTHCD40qty,IMCOTHCD45qty,RFTHCD20qty, RFTHCD40qty,RFTHCD45qty,OOGTHCD20qty,OOGTHCD40qty,subslotname, case when not null_or_empty(special)  then special when  null_or_empty(special)  then '-' end as special   from ( " + VW_PQ_TARIFF + ") a  where voyage_id is not null";

	
	public static String GET_JV_POSTING = "select voyage_id,sum(rev) sum,SIMSectorComp(sector_id) companyId,sector_id,get_Vendor_short_account(slotname) slotaccounthead,slotname,JV_TYPE_NAME from ( select distinct JV_TARIFF_NO,loading_id,MLO_CATEGORY,JV_TYPE_NAME,voyage_id,sector_id,POL,pod, "
			+ " to_char(sailing_dt,'dd/MM/yyyy') sailing_dt,mlo_short_name,SLOT slotname,R20,R40, "
			+ "			 DI20,DI40,RI20,RI40, TOTAL_EMPTY_20  ,TOTALTEUS,oog20,oog40, TOTAL_EMPTY_40, TOTAL_LADEN_20, TOTAL_LADEN_40,OOG_SLOT_LOSS, "
			+ "			 M20qty,M40qty,D20qty,D40qty,R20qty,R40qty,IMCOD20qty ,REMARKS,OOG20qty,OOG40qty,IMCOD40qty,FLEXID20qty,FLEXID40qty,THCM20qty,THCM40qty,THCD20qty,THCD40qty,CBRD20qty CBRD20,CBRD40qty CBRD40, "
			+ "         rev,subslotname from ( " + VW_JV_TARIFF + ") a  where voyage_id is not null" + "			 ";

	public static String GET_TOTAL = "select sum(rev) total  from ( select distinct JV_TARIFF_NO,loading_id,MLO_CATEGORY,JV_TYPE_NAME,voyage_id,sector_id,POL,pod, "
			+ " to_char(sailing_dt,'dd/MM/yyyy') sailing_dt,mlo_short_name,SLOT slotname,R20,R40, "
			+ "			 DI20,DI40,RI20,RI40, TOTAL_EMPTY_20  ,TOTALTEUS,oog20,oog40, TOTAL_EMPTY_40, TOTAL_LADEN_20, TOTAL_LADEN_40,OOG_SLOT_LOSS, "
			+ "			 M20qty,M40qty,D20qty,D40qty,R20qty,R40qty,IMCOD20qty ,REMARKS,OOG20qty,OOG40qty,IMCOD40qty,FLEXID20qty,FLEXID40qty,THCM20qty,THCM40qty,THCD20qty,THCD40qty,CBRD20qty CBRD20,CBRD40qty CBRD40, "
			+ "        rev,subslotname " + "			  from (" + VW_JV_TARIFF + ") a   where voyage_id is not null ";
	
	public static String JV_EXIST="select count(*) from JOURNALVOUCHER_DTL   where JOURNAL_VOYAGE=? and JOURNAL_NARRATION like '%System Jv Revenue Transaction%'";
	
	public static String JV_VOYAGE_OWNER="select vessel_optr from voyage where voyage_id=?";
	
	public static String BI_JV_PARTNER="select GET_CUST_SHORT_ACCOUNT(jv_parner_name) jv_parner_nameaccount,jv_parner_name from jv_type_share_service,jv_type_definition where  "+
" jv_type_definition.jv_type_defn_code=jv_type_definition.jv_type_defn_code  and jv_service_code=?"+
 "and jv_type_code=? and jv_parner_name <> ? limit 1";
	
	public static String DELETE_JV_ALLOCATION="DELETE FROM jv_revenue_allocation  where    jv_cost='0' and  voyage_id in ";
	
	public static String INSERT_JV_ALLOCATION="insert into jv_revenue_allocation (voyage_id,rev_cost,slot,diff,jv_share_rev,jv_type,jv_cost) values (?,?,?,?,?,?,?)";

}
