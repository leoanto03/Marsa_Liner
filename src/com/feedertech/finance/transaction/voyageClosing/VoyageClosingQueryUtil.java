package com.feedertech.finance.transaction.voyageClosing;

public class VoyageClosingQueryUtil {

	public static final String SELECT_LIST = "with t as(select voyage_id as voyage,vm.vessel_name as vessel,vo.sch_start_date as scdate,vo.sector_id as service from voyage vo inner join vessel_master vm on vm.vessel_code= vo.vessel_id) select t.service,vm.consolidate_voyage_name,t.voyage,vessel,(SELECT extract(week from scdate))as week,(SELECT extract(year from scdate))as year,(SELECT extract(month from scdate))as month from t  left join voyage_closing_mapping vm on vm.voyage = t.voyage";

	public static final String SELECT_APPROVED_LIST = "with t as(select voyage_id as voyage,vm.vessel_name as vessel,vo.sch_start_date as scdate,vo.sector_id as service from voyage vo inner join vessel_master vm on vm.vessel_code= vo.vessel_id) select t.service,vm.consolidate_voyage_name,t.voyage,vessel,(SELECT extract(week from scdate))as week,(SELECT extract(year from scdate))as year,(SELECT extract(month from scdate))as month from t inner join voyage_closing_mapping vm  on vm.voyage = t.voyage";
	
	public static final String SAVE = "insert into voyage_closing_mapping (voyage,consolidate_voyage_name) values (?,?)";

	public final static String sgetPortPerformanceNCost = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod,"
			+ " coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ " coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST,"
			+ " coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ " coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ " coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ " (select case when is_next_voyage!='Y' "
			+ " then (select coalesce((sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)),0) as thccost  from cal_thc_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ " else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost  "
			+ " from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ " left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ " left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ " left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ " left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ " left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ " left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq " + " WHERE  vp.voyage_id= ? ";

	/*
	 * public static final String SELECT_ESTIMATES_LIST =
	 * " select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName,SECTOR_ID,s.SECTOR_NAME as sectorName,"
	 * +
	 * "case when flag='T' then 'Third Party' when flag = 'J' then 'Chartered - JV' when flag = 'O' then 'Owned - Chartered out'  when flag = 'C' then 'Chartered - SSF'  when flag = 'S' then 'Owned - SSF' when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' else '' END  as vesselOwner, vc.voyage,"
	 * +
	 * "(case  when  vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, "
	 * +
	 * " e.voyage_code,(case  when  e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus,e.ESTIMATE_CODE as estimateCode, "
	 * +
	 * " ed.journal_no as jvNo,ed.journal_no as jvNoList,e.status,(select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on::date,DATE '0001-01-01'),coalesce(e.modified_on::date,DATE '0001-01-01'),coalesce(e.approved_on::date,DATE '0001-01-01')]) maxdate) as maximumdate from voyage v "
	 * + " left join VOYAGE_DETAILS vc on v.voyage_id=vc.voyage " +
	 * " left join ESTIMATES e on v.voyage_id=e.voyage_code " +
	 * " join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID " +
	 * " join sector_master s on  s.sector_code=v.SECTOR_ID " +
	 * " left join (select estimatecode,array_to_string(array_agg(distinct journal_no), ' ') as journal_no  from estimates_dtl group by estimatecode)   ed on e.estimate_code=ed.estimatecode "
	 * +
	 * " where (THIRD_PARTY='S' or THIRD_PARTY='T')  order by maximumdate desc";
	 */

	public static final String SELECT_ESTIMATES_LIST = "select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName,SECTOR_ID,s.SECTOR_NAME as sectorName,"
			+ " case when v.vsl_operation_flag='T' then 'Third Party' when v.vsl_operation_flag = 'J' then 'Chartered - JV' when v.vsl_operation_flag = 'O' then 'Owned - Chartered out'  when v.vsl_operation_flag = 'C' then 'Chartered - MARSALINER'  when v.vsl_operation_flag = 'S' then 'Owned - MARSALINER' when v.vsl_operation_flag = 'R' then 'Owners Trading' when v.vsl_operation_flag = 'U' then 'Owners - ThirdParty' when v.vsl_operation_flag = 'V' then 'Owned Tonnage' else '' END  as vesselOwner, vc.voyage, "
			+ " (case  when  vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, "
			+ " e.voyage_code,(case  when  e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus,e.ESTIMATE_CODE as estimateCode, "
			+ " ed.journal_no as jvNo,ed.journal_no as jvNoList,e.status,(select distinct journal_no from journalvoucher_dtl where journal_narration like 'System JV Cost Allocation -%' and journal_voyage=e.voyage_code limit 1) as jvCostPostJvNo, "
			+ "  (select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on,timestamp '0001-01-01 01:00:00'),coalesce(e.modified_on,timestamp '0001-01-01 01:00:00'),coalesce(e.approved_on,timestamp '0001-01-01 01:00:00')]) maxdate) as maximumdate from voyage v "
			+ " left join VOYAGE_DETAILS vc on v.voyage_id=vc.voyage "
			+ " left join ESTIMATES e on v.voyage_id=e.voyage_code "
			+ " join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID "
			+ " join sector_master s on  s.sector_code=v.SECTOR_ID "
			+ " left join (select estimatecode,array_to_string(array_agg(distinct journal_no), ' ') as journal_no  from estimates_dtl group by estimatecode)   ed on e.estimate_code=ed.estimatecode "
			+ " where (v.vsl_operation_flag not like 'T') and (v.vsl_operation_flag not like 'O') and s.sec_company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = ? and user_id = ?) group by  v.voyage_id,v.VESSEL_ID,vm.VESSEL_NAME,s.SECTOR_NAME,vm.flag,vc.voyage,SECTOR_ID,e.voyage_code,e.estimate_code,ed.journal_no "
			+ " order by maximumdate desc ";

	public static final String SELECT_ESTIMATES_THIRD_PARTY_LIST = "select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName,SECTOR_ID,s.SECTOR_NAME as sectorName,"
			+ " case when v.vsl_operation_flag='T' then 'Third Party' when v.vsl_operation_flag = 'J' then 'Chartered - JV' when v.vsl_operation_flag = 'O' then 'Owned - Chartered out'  when v.vsl_operation_flag = 'C' then 'Chartered - MARSALINER'  when v.vsl_operation_flag = 'S' then 'Owned - MARSALINER' when v.vsl_operation_flag = 'R' then 'Owners Trading' when v.vsl_operation_flag = 'U' then 'Owners - ThirdParty' when v.vsl_operation_flag = 'V' then 'Owned Tonnage' else '' END  as vesselOwner, vc.voyage, "
			+ " (case  when  vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, "
			+ " e.voyage_code,(case  when  e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus,e.ESTIMATE_CODE as estimateCode, "
			+ " ed.journal_no as jvNo,ed.journal_no as jvNoList,e.status,e.jv_cost_posting_no as jvCostPostJvNo, "
			+ "  (select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on,timestamp '0001-01-01 01:00:00'),coalesce(e.modified_on,timestamp '0001-01-01 01:00:00'),coalesce(e.approved_on,timestamp '0001-01-01 01:00:00')]) maxdate) as maximumdate from voyage v "
			+ " left join VOYAGE_DETAILS vc on v.voyage_id=vc.voyage "
			+ " left join ESTIMATES e on v.voyage_id=e.voyage_code "
			+ " join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID "
			+ " join sector_master s on  s.sector_code=v.SECTOR_ID "
			+ " left join (select estimatecode,array_to_string(array_agg(distinct journal_no), ' ') as journal_no  from estimates_dtl group by estimatecode)   ed on e.estimate_code=ed.estimatecode "
			+ " where (v.vsl_operation_flag='T' or v.vsl_operation_flag = 'O') and s.sec_company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = ? and user_id = ?) group by  v.voyage_id,vm.VESSEL_NAME,s.SECTOR_NAME,vm.flag,vc.voyage,e.voyage_code,e.estimate_code,ed.journal_no "
			+ " order by maximumdate desc ";

	// e.ESTIMATE_CODE desc nulls last, (case when vc.voyage is not null then
	// 'Y' else 'N' end) desc, v.vessel_id,v.voyage_id,e.estimate_code asc ";
	// and flag in('J','S')
	public static final String SELECT_ALL_CURREENCY = "select CURRENCY_CODE as id, CURRENCY_NAME as text from currency_master";

	public static final String SELECT_ALL_COMPANY = "select company_code AS id, company_name as text from company_master where IS_OPERATION='Y' order by company_name";
	public final static String GET_PORT = "select distinct PORT_SEQUENCE||'-'||from_port_id as id,PORT_SEQUENCE||'-'||from_port_id as text,PORT_SEQUENCE from voyage_port,port_master "
			+ " where from_port_id = port_code and voyage_id = ? order by PORT_SEQUENCE";
	/*
	 * public static final String SELECT_ACTIVE_VESSELS = "SELECT " +
	 * "DISTINCT bkr.vessel_id as id, " + "v.VESSEL_NAME as text " + "FROM " +
	 * "booking_request_hdr bkr, " + "vessel_master v " + "WHERE " +
	 * "bkr.vessel_id = v.vessel_code " + "AND vessel_name is not null " +
	 * "ORDER BY " + "v.vessel_name";
	 */
	public static final String SELECT_ACTIVE_VESSELS = "select VESSEL_CODE as id,(VESSEL_MASTER.VESSEL_CODE ||chr(45)||VESSEL_MASTER.VESSEL_NAME) as text from VESSEL_MASTER order by VESSEL_MASTER.VESSEL_NAME";
	public static final String SELECT_VOYAGE_BY_VESSEL_ID = "select VOYAGE_ID as id,VOYAGE_ID as text from voyage where  VESSEL_ID =?  order by VOYAGE_ID";

	public static final String GET_VOYAGE_COSTING = "SELECT 'CHARTER COST FOR - ' || ? as charterRemarks, "
			+ "round(COALESCE(FO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) as fuelOilCost, 'FUEL OIL COST FOR - ' || ? as fuelRemarks, "
			+ "round(COALESCE(GO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) as gasOilCost,'GAS OIL COST FOR - ' || ? as gastOilRemarks, "
			+ "NET_PORT_COST as portCost,'NET PORT COST FOR - ' || ? as portRemarks,round(COALESCE(cl,0)::numeric,2) as cl,round(COALESCE(awrp,0)::numeric,2) as  awrp,round(COALESCE(ewri,0)::numeric,2) as ewri, "
			+ " round(COALESCE(kr,0)::numeric,2) as kr,round(COALESCE(loh,0)::numeric,2) as loh, round(COALESCE(armed_guard_cost,0)::numeric,2) as armed_guard_cost, round(COALESCE(charter_hire_cost,'0')::numeric,2) as charter_hire_cost "
			+ "FROM VOYAGE_DETAILS WHERE VOYAGE=?";
	/*
	 * public static final String GET_CHARTER_HIRE_COST=
	 * "select round(COALESCE(charter_hire_amount,0),2) as charterHireCost from VIEW_CHARTER_HIRE_MASTER_NEW where voyage_id=? limit 1"
	 * ;
	 */

	public static final String GET_CHARTER_HIRE_COST = "select round(COALESCE(charter_hire_amount,0),2) as charterHireCost from VIEW_CHARTER_HIRE_MASTER_NEW where voyage_id=? "
			+ " union " + " select 0 where NOT EXISTS(select round(COALESCE(charter_hire_amount,0),2) as charterHireCost from VIEW_CHARTER_HIRE_MASTER_NEW where voyage_id=?) "
			+ " limit 1";

	/*
	 * public static final String GET_CHARTER_HIRE_COST=
	 * "select c.voyage_id,total_no_voy_days,actual_charter_amt,round(coalesce( total_no_voy_days,0)::numeric*COALESCE( actual_charter_amt,0),2) as charterHireCost from view_statement_vsl_particulars v join view_charter_hire_master_new c "
	 * +" on v.voyage_id=c.voyage_id where c.voyage_id=? ";
	 */

	/*
	 * public static final String SELECT_VOYAGE_BY_VESSEL_ID = "SELECT " +
	 * "DISTINCT voyage_no as id, " + "voyage_no as text " + "FROM " +
	 * "booking_request_hdr " + "WHERE " + "vessel_id= ? " +
	 * "AND voyage_no is not null " + "ORDER BY " + "voyage_no";
	 */
	/*
	 * public static final String SELECT_ACTUAL_DAYS =
	 * "select  to_date(sch_end_date,'dd/mm/yyyy')-" +
	 * "to_date(sch_start_date,'dd/mm/yyyy') AS actualRvDays " +
	 * "from voyage_actuals_rpt where voyage_id = ?";
	 */

	/*
	 * public static final String SELECT_EXPECTED_DAYS =
	 * "select sector_code as sectorCode,sector_name as sectorName,((to_char(sch_end_date,'yyyy/mm/dd')::date)-(to_char(sch_start_date,'yyyy/mm/dd') ::date)) as expectedRvDays "
	 * + " from voyage,sector_master  where" +
	 * " sector_code=sector_id and voyage_id = ?";
	 */

	public static final String SELECT_EXPECTED_DAYS = "select sector_code as sectorcode,sector_name as sectorname,"
			+ " coalesce(date_part('epoch'::text, sch_end_date-sch_start_date) / 86400::double precision,'0')::numeric(18,3) AS expectedrvdays, "
			+ " activity_name as activity,vessel_optr as vesseloperator,vn.acct_head_code as vesselopeatoracctcode,location as companylocation " + " from voyage v "
			+ " left join sector_master s on  s.sector_code=v.sector_id " + " left join activity_master a on v.activity_code=a.activity_code "
			+ " left join company_master m on m.company_code=s.sec_company_code " + " left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where v.voyage_id = ?";

	public static final String SELECT_ACTUAL_DAYS = "SELECT  commence_date,completion_date,VOYAGE_ID,SECTOR_NAME, VESSEL_NAME,  VESSEL_CODE,  commence_date, completion_date ,"
			+ " total_no_voy_days,actual_voy_days from view_statement_vsl_particulars where voyage_id=?";

	/*
	 * final static String estimateCodeCreationQuery =
	 * "SELECT CASE WHEN MAX(estimate_code)" +
	 * " IS NULL THEN 'E0001' ELSE rpad(to_char(rPAD('E',1)),1)" +
	 * "	||lpad(to_char(MAX(TO_NUMBER" +
	 * "	(SUBSTR(estimate_code,2))+1)),4,0) END as estimateCode FROM Estimates";
	 */

	public final static String estimateCodeCreationQuery = "SELECT CASE WHEN MAX(estimate_code) IS NULL  THEN 'E0001' ELSE 'E'|| lpad(cast(max(cast(SUBSTRING(estimate_code,2,5) as int)+1) as text),5,'0') END as estimateCode from "
			+ " Estimates ";
	final static String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
			+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
			+ " values(?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,now(),?,?,?,?)";

	final static String countEstimateQuery = "select count(*) from estimates where " + "voyage_code =? and sector_code =? ";

	final static String insertJvQuery = "insert into JOURNALVOUCHER_HDR (journal_no,journal_date,journal_narration,"
			+ "journal_created_by,journal_created_dt,journal_company_code) values " + "(?,to_date(?,'dd/mm/yyyy'),?,?,now(),?)";

	// Query to insert the values into JV detail
	public static final String insertJvDetail = "INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,"
			+ "JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE,"
			+ "JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	final static String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	final static String insertBunkerQuery = "insert into estimates_dtl values (?,?,?,'0',?,?,?,?,'2')";

	public static final String GET_ESTIMATES_HDR_ON_EDIT = "select Estimate_Code as estimateCode, e.Vessel_Code as vesselCode,v.VESSEL_NAME vesselName,e.Voyage_Code as voyageId,e.Sector_Code as sectorCode,"
			+ " Expected_Days as expectedRvDays,Actual_Days as actualRvDays,e.Currency as currencyCode,cur.CURRENCY_NAME as currencyName ,to_char(ENTRY_DT,'DD/MM/YYYY') as entryDate, "
			+ " e.Remarks as remarks,e.company_code as companyCode,c.SHORT_NAME as companyName,port as portCode,exchange_rate as exchangeRate,e.status from Estimates e "
			+ " left join VESSEL_MASTER v on v.Vessel_Code=e.Vessel_Code "
			+ " left join COMPANY_MASTER c on c.company_code=e.company_code "
			+ " left join CURRENCY_MASTER cur on cur.CURRENCY_CODE=e.Currency " + " WHERE Estimate_Code=? ";

	public static final String GET_ESTIMATES_DTL_ON_EDIT = "select ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode,ac.ACCT_HEAD_NAME as accountHeadName,ac1.ACCT_HEAD_NAME as crAccountHeadName, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod,"
			+ " JOURNAL_NO journalNo,sl_no as slNo,ed.sub_account_code as crSubAccountCode,ed.sub_account_code_dr as drSubAccountCode from Estimates_Dtl ed "
			+ " left join account_head_master ac on ed.ACCT_HEAD_CODE=ac.ACCT_HEAD_CODE "
			+ " left join account_head_master ac1 on ed.ACCT_HEAD_CODE_cr=ac1.ACCT_HEAD_CODE "
			+ " WHERE EstimateCode=? order by SL_NO,COSTTYPE ";

	public static final String GET_ESTIMATES_DTL_ON_EDIT_DT = "select ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode,ac.ACCT_HEAD_NAME as accountHeadName,ac1.ACCT_HEAD_NAME as crAccountHeadName, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod,"
			+ " ed.JOURNAL_NO journalNo,sl_no as slNo,ed.sub_account_code as crSubAccountCode,ed.sub_account_code_dr as drSubAccountCode,to_char(jd.journal_created_dt,'dd/MM/yyyy') as jvCreatedDate,ed.voyage_code as voyageCode from Estimates_Dtl ed "
			+ " left join account_head_master ac on ed.ACCT_HEAD_CODE=ac.ACCT_HEAD_CODE "
			+ " left join account_head_master ac1 on ed.ACCT_HEAD_CODE_cr=ac1.ACCT_HEAD_CODE "
			+ " left join journalvoucher_hdr jd on ed.journal_no = jd.journal_no " + " WHERE EstimateCode=? order by SL_NO,COSTTYPE ";

	public static final String UPDATE_ESTIMATE_DATA = "update Estimates set VESSEL_CODE=?,voyage_code=?,SECTOR_CODE=?,"
			+ "EXPECTED_DAYS=?,ACTUAL_DAYS=?,CURRENCY=?,ENTRY_DT=to_date(?,'dd/mm/yyyy'),REMARKS=?,MODIFIED_BY=?,MODIFIED_ON=now(),COMPANY_CODE=?,port=? where ESTIMATE_CODE=?";

	public static final String UPDATE_ESTIMATE_DTL = "update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=?,NARRATION=?,ACCT_HEAD_CODE=?,port=?,ACCT_HEAD_CODE_CR=?,VOYAGE_CODE=?"
			+ " ,PORT_SEQUENCE=?,SUB_ACCOUNT_CODE=?,pod=?,pod_sequence=?,sub_account_code_dr=? where estimatecode=? and sl_no=? and journal_no is null";

	public static final String UPDATE_ESTIMATE_INSU_DTL = "update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=?,NARRATION=?,ACCT_HEAD_CODE=?,port=?,ACCT_HEAD_CODE_CR=?,VOYAGE_CODE=?"
			+ " ,PORT_SEQUENCE=?,SUB_ACCOUNT_CODE=?,pod=?,pod_sequence=?,sub_account_code_dr=? where estimatecode=? and costtype=? and journal_no is null";

	public static final String deleteEstimateDtlQuery = "DELETE FROM estimates_dtl WHERE ESTIMATECODE=?";

	public static final String deleteEstimateDtlQuery_thirdparty = "DELETE FROM estimates_dtl WHERE ESTIMATECODE=? and sl_no=? and JOURNAL_NO is null";

	public static final String deleteJournalVoucherHeaderQuery = "DELETE FROM JOURNALVOUCHER_HDR WHERE journal_no=?";

	public static final String deleteJournalVoucherDtlQuery = "DELETE FROM Journalvoucher_Dtl WHERE journal_no=?";

	public static final String deleteGeneralLedgerQuery = "DELETE FROM GENERAL_LEDGER WHERE PARTICULARS=?";

	public static final String GET_ESTIMATE_JOURNAL_NO = "select DISTINCT JOURNAL_NO from estimates_dtl where EstimateCode=? ";

	public static final String DELETE_ESTIMATE_DTL = "DELETE FROM estimates_dtl WHERE EstimateCode=?";
	public static final String DELETE_ESTIMATE_HDR = "DELETE FROM estimates WHERE ESTIMATE_CODE=?";

	public static final String GET_JOURNAL_STATUS = "select COALESCE(IS_REVERSED,'N') as isReversed from JOURNALVOUCHER_HDR WHERE JOURNAL_NO =?";

	public static final String UPDATE_JOURNALVOUCHER_HDR_STATUS = "UPDATE JOURNALVOUCHER_HDR SET IS_REVERSED='Y', REVERSE_JV=? WHERE JOURNAL_NO=?";

	public static final String REVERSE_GENERAL_LEDGER_RECORDS = "INSERT INTO GENERAL_LEDGER(LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,DEBIT,CREDIT,BALANCE,FINANCIAL_YEAR, "
			+ "SUB_GROUP_CODE,CURRENCY_CODE,CONVERSION_RATE,LOCAL_DEBIT,LOCAL_CREDIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE) "
			+ "select LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,CREDIT,DEBIT,BALANCE,FINANCIAL_YEAR,SUB_GROUP_CODE,  "
			+ "CURRENCY_CODE,CONVERSION_RATE,LOCAL_CREDIT,LOCAL_DEBIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE from GENERAL_LEDGER " + "WHERE PARTICULARS=?";

	public static final String UPDATE_ESTIMATES_HDR_STATUS = "update estimates set status=?,approved_by=?,approved_on=now() where ESTIMATE_CODE=?";

	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO = "update estimates_dtl set JOURNAL_NO=? where ESTIMATECODE=?";
	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO_THIRDPARTY = "update estimates_dtl set JOURNAL_NO=? where ESTIMATECODE=? AND sl_no=?";
	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO_COSTTYPE = "update estimates_dtl set JOURNAL_NO=? where ESTIMATECODE=? AND costtype=?";

	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO_ALL = "update estimates_dtl set JOURNAL_NO=? where ESTIMATECODE=? AND JOURNAL_NO is null and DEBIT>0";

	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,pod,pod_seq,vessel_operator)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String ADD_JOURNAL_VOUCHER_HEADER = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?) ";

	/*
	 * public static final String AUTO_GEN_JOURNAL_NO_SIN =
	 * "select ? || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,7)))+1), "
	 * +
	 * "decode(length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5,  "
	 * +
	 * "length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)) ),'0'),'00001') as JOURNAL_NO  "
	 * +
	 * "from JOURNALVOUCHER_HDR where JOURNAL_NO like ? ORDER BY JOURNAL_NO DESC"
	 * ;
	 * 
	 * public static final String AUTO_GEN_JOURNAL_NO =
	 * "select ? || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,5)))+1), "
	 * +
	 * "decode(length(to_char(max(to_number(substr(JOURNAL_NO,5)))+1)),1,5,2,5,3,5,4,5,5,5,  "
	 * +
	 * "length(to_char(max(to_number(substr(JOURNAL_NO,5)))+1)) ),'0'),'00001') as JOURNAL_NO  "
	 * +
	 * "from JOURNALVOUCHER_HDR where JOURNAL_NO like ? ORDER BY JOURNAL_NO DESC"
	 * ;
	 */

	public static final String AUTO_GEN_JOURNAL_NO_SIN = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' "
			+ " ELSE rpad(MAX(JOURNAL_NO),9,?)|| lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),9)) as int)+1 as text),4,'0') END AS JOURNAL_NO "
			+ " FROM journalvoucher_hdr where JOURNAL_NO like ?";

	public static final String AUTO_GEN_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text),4,'0') END AS JOURNAL_NO " + "FROM journalvoucher_hdr where JOURNAL_NO like ?";

	public static final String GET_REF_NO_FEEDER = " select replace( 'MJV18' || to_char( COALESCE(max(substr(REF_NO,7,5))::int,0) +1,'00000'),' ','') from JOURNALVOUCHER_HDR where substr(REF_NO,0,6) like 'MJV18'";

	public static final String GET_REF_NO_OWNERS = "select replace( 'OJV18' || to_char( COALESCE(max(substr(REF_NO,7,5))::int,0) +1,'00000'),' ','') from JOURNALVOUCHER_HDR where substr(REF_NO,0,6) like 'OJV18%'";
	public static final String GET_JV_NO = "select distinct journal_no as id,journal_no as text  from estimates_dtl where journal_no is not null order by journal_no desc";

	public static final String GET_SLOT_COST = "select array_to_string(array_agg(distinct quotation_no), ',') as purchasequotno, pol as port,pod,coalesce(sum(total),0) as bcAmount from VW_PQ_Report(?) group by pol,pod";

	public static final String GET_THC_COST = "select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost))::text as thccost from cal_thc_cost(?,?,?) group by port_sequence, voyage_id,port";

	public static final String GET_SAVED_ESTIMATES = "select costtype as costType,charges as bcAmount ,port_sequence||'-'||port as port,pod_sequence||'-'||pod as pod,port_sequence as polSeq,pod_sequence as podSeq from estimates_dtl where voyage_code=?";

	public static final String GET_EST_DTL_COUNT_JV_NULL = "select count(*) from estimates_dtl where journal_no is null and estimatecode=?";

	public static final String GET_SL_NO_ESTIMATES = "select coalesce(max(sl_no),0) as sl_no from estimates_dtl where estimatecode=?";

	public static final String CHK_ESTIMATES_DTL_DPL = "select count(*) from estimates_dtl where estimatecode = ? and costtype = ? and port = ? and pod = ? and port_sequence::text = ?::text and pod_sequence::text = ?::text";

	public static final String CHK_ESTIMATES_DTL_PRT_DPL = "select count(*) from estimates_dtl where estimatecode = ? and costtype = ? and port = ? and port_sequence::text = ?::text";

	public static final String GET_SLOT_COST_DTL = "select  stack,voyage_id as voyage,sector_id as sector, pol,pod,sc.mlo_short_name as mloName,slot_code as slotId,c.mlo_short_name as slotName,"
			+ "coalesce(m20,0) as m20,coalesce( m40,0) as m40,coalesce(m45,0) as m45,coalesce(d20,0) as d20,coalesce(d40,0) as d40,coalesce(d45,0) as d45,"
			+ "coalesce(r20,0) as r20,coalesce(r40,0) as r40,coalesce(di20,0) as dI20,coalesce(di40,0) as dI40,coalesce(mi20,0) as mI20,coalesce(mi40,0) as mI40,"
			+ "coalesce(oog20,0)  as OOG20,coalesce(oog40,0)  as OOG40,coalesce( ri20,0)  as rI20,coalesce(ri40,0)  as rI40,coalesce(oog_slot_loss,0)  as oogSlotLoss,coalesce(flexi_20,0)  as flexi20,"
			+ "coalesce( flexi_40,0)  as flexi40,coalesce(imco_20,0) as  im20,coalesce(imco_40,0) as im40,coalesce( d20_rate,0) as d20Rate,"
			+ "coalesce(d40_rate,0) as d40Rate,coalesce(d45_rate,0) as d45Rate,"
			+ "coalesce(m20_rate,0) as m20Rate, coalesce(m40_rate,0) as m40Rate,coalesce(m45_rate,0) as m45Rate,"
			+ "coalesce( r20_rate,0) as r20Rate,coalesce(r40_rate,0) as r40Rate,coalesce(oog20_rate,0) as OOG20Rate,coalesce(oog40_rate,0) as OOG40Rate,"
			+ "coalesce(ri20_rate,0) as rI20Rate,coalesce(ri40_rate,0) as rI40Rate,coalesce(total,0) as totalCost,quotation_no as pqNo, coalesce(rev,0) as rev, coalesce(rebate,0) as rebate "
			+ " from VW_PQ_Report(?) sc join mlo_master c on sc.slot_code=c.mlo_code  where pol=? and pod=? order by  pol,pod";

	public static final String GET_EST_STATUS_COUNT = "select count(*) from estimates_dtl where estimatecode=? and costtype !='Other Cost' and journal_no is null and charges>0 ";

	public static final String GET_FLS_PORT_PAIR = "select distinct * from (select distinct port_sequence||'-'||pol as pol_with_seq,pod_seq||'-'||pod as pod_with_seq,pol,pod,port_sequence,pod_seq from loading_summary where voyage_id=?"
			+ " and loading_id not in (select loading_id from loading_summary where flag::int<=1 and pod  in (select port_code from port_master where country_id='C0017') and pol  in (select port_code from port_master where country_id='C0017') and fpod  in (select port_code from port_master where country_id='C0017') and voyage_id in (select voyage_id from voyage where sector_id ='IWCS') ))ls order by port_sequence,pod_seq";

	public static final String GET_SLOT_COST_EXCELEXPORT = "select quotation_no,pol,pod,mlo_short_name,stack,get_company(slot_CODE) slot,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,DI20,DI40,OOG_SLOT_LOSS, "
			+ "FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,MI20,MI40 "
			+ "M20_RATE,M40_RATE,M45_RATE,D20_RATE,D40_RATE,D45_RATE,R20_RATE,R40_RATE,OOG20_RATE,OOG40_RATE,RI20_RATE,RI40_RATE,DI20_RATE,DI40_RATE, "
			+ "FLEXI20_RATE,FLEXI40_RATE,IM20_RATE,IM40_RATE,   oog_loss_rate,MI20_RATE,MI40_RATE, "
			+ "M20*M20_RATE M20_REV,M40*M40_RATE M40_REV,M45*M45_RATE as M45_REV,D20*D20_RATE D20_REV,D40*D40_RATE as D40_REV, "
			+ "D45*D45_RATE as D45_REV,R20*R20_RATE R20_REV,R40*R40_RATE as R40_REV,OOG20*OOG20_RATE OOG20_REV,OOG40*OOG40_RATE OOG40_REV,RI20*RI20_RATE RI20_REV, "
			+ "RI40*RI40_RATE RI40_REV,DI20*DI20_RATE DI20_REV,DI40*DI40_RATE DI40_REV,OOG_SLOT_LOSS*oog_loss_rate oog_loss_rev,MI20*MI20_RATE MI20_REV,MI40*MI40_RATE MI40_REV, "
			+ "FLEXI_20*FLEXI20_RATE FLEXI20_REV,FLEXI_40*FLEXI40_RATE FLEXI40_REV,IMCO_20*IM20_RATE IM20_REV,IMCO_40*IM40_RATE IM40_REV ,rev,total, "
			+ "(M20+D20+R20+OOG20+RI20+FLEXI_20+OOG_SLOT_LOSS+IMCO_20)+ 2*(M40+M45+D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40) noofteus,rev,total,rebate "
			+ " from vw_pq_report(?)    where pol=? and pod=? order by  pol,pod";

	public static final String GET_COMPANY = "select company_wise from voyage   where voyage_id =?";
}
