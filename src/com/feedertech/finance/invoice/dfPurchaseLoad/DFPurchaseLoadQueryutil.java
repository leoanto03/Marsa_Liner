package com.feedertech.finance.invoice.dfPurchaseLoad;

public class DFPurchaseLoadQueryutil {
	
	
	public static final String DFListQuery=""
			+ "with a1 as ( "
			+ "select  dfq.quotation_no, get_cust_gen_code(customer) mlo,df_voyage,df_start_pol,   "
			+ "   nvl_tmpstmp(nvl_tmpstmp(get_sailing_date(df_voyage,split_part(df_start_pol, '-', 2),     split_part(df_start_pol, '-', 1)),   "
			+ " df_sailing_date),now()::timestamp without time zone)::date sailing_dt,   to_date(case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001'   "
			+ " then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end,'dd/mm/yyyy') validFrom,      to_date(case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' "
			+ "then ''    else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end,'dd/mm/yyyy') validTill,    qpp.pol,qpp.pod  from df_quotation  dfq  "
			+ " join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=dfq.quotation_no         join payer_master on payer_code= df_payer_code where  is_df_draft ='N'"
			+ " and dfq.quotation_no not in('DF1025')"
			+ "),vp as ( "
			+ "select voyage_id,from_port_id startport,sector_id from voyage_port join voyage using(voyage_id) where  port_sequence=1  "
			+ "),loading_all as ( "
			+ "select * from loading_summary  l  where flag::int<=1 and (l.special='DF' or l.billing_terms='DF')    and l.sailing_dt::date>=('2023-01-01')::date "
			+ "),loading as ( "
			+ "select distinct l.voyage_id,(case when null_or_empty(l.subslot,'BA1000') in ('BA1000','C00982')   then l.mlo else l.subslot end) mlo,  l.subslot,"
			+ "l.slot_code  slot,  nvl_tmpstmp(nvl_tmpstmp((select min(lss.sailing_dt) from loading_all lss where lss.voyage_id =l.voyage_id and "
			+ " lss.pol =null_or_empty(dmsp.port,startport) ),get_sailing_date(l.voyage_id,null_or_empty(dmsp.port,startport),'1')),"
			+ "get_sailing_date_isowise(l.voyage_id,null_or_empty(dmsp.port,startport)))   as sailDate, to_char(l.approved_dt,'dd/mm/yyyy') as approveddate,"
			+ "null_or_empty(dmsp.port,startport)  startport ,sector_id     from  loading_all l       inner join vp on vp.voyage_id = l.voyage_id "
			+ " left join df_mlo_start_port dmsp on dmsp.mlo_name=l.mlo and dmsp.sector=sector_id   where flag::int<=1 and (l.special='DF' or l.billing_terms='DF')  "
			+ "  and l.sailing_dt::date>=('2023-01-01')::date  "
			+ "),a2 as ( "
			+ "select distinct l.voyage_id,  l.mlo,sector_id,    startport,sailDate, approveddate, subslot,slot,   case when null_or_empty(a1.quotation_no) then 'N/A'"
			+ " else a1.quotation_no end as quotation_no       from  loading l     left join a1 on a1.mlo=l.mlo and  l.voyage_id =a1.df_voyage where "
			+ " ((sector_id,l.mlo) not in (select 'WIS'::text,'C00325'::text union select 'CCG SERVICE'::text,'C00039'::text )) and  a1.quotation_no is null  "
			+ "  and ((l.voyage_id, startport, l.mlo) not in(select df_voyage,df_port,df_mlo from exclusion_df_bl where df_voyage is not null and df_port is not null and "
			+ "df_mlo is not null    union select ed.voyage_id,ed.startport,get_company_code(ed.mlo ) from exclusion_df ed where ed.voyage_id is not null and "
			+ "ed.sector_id is not null and ed.startport is not null   )) order by sailDate desc "
			+ ") select a2.voyage_id,sector_id,startport,simcompanyname(mlo) mlo,simcompanyname(slot) slot,simcompanyname(subslot) subslot,"
			+ "to_char(min(saildate),'dd/mm/yyyy')  saildate,quotation_no from a2 left join voyage_port vp on a2.voyage_id=vp.voyage_id  and "
			+ "get_port_iso(a2.startport)=get_port_iso(vp.from_port_id)  where a2.voyage_id not in('MAHI-0048','PRIME-0058','JUNO-0033','VRDA-0059','PRIME-0061') and "
			+ "null_or_empty(vp.from_port_id)=false group by a2.voyage_id,sector_id,startport,mlo,slot,subslot,quotation_no  order by sector_id,saildate";
	
	public static final String DFAddQuery="insert into exclusion_df(voyage_id,sector_id,startport,mlo,slot,subslot,saildate,quotation_no,created_by,exclusion_remarks,invoice_no,created_date)values(?,?,?,?,?,?,?,?,?,?,?,now())";
	

	public static final String INVIOCENO_LIST="select invoice_no as id,invoice_no as text from generalinvoice_hdr gh where gh.created_dt ::date>(now()-interval'360 days')::date   and gh.invoice_no not like '%SUGI%'  ";

	public static final String sGetPort = "select Distinct from_port_id as id ,from_port_id as text from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by from_port_id asc";

	public static final String sGetVoyage = "SELECT Distinct v.voyage_id AS id,  v.voyage_id AS text FROM  voyage v inner join loading_summary ls on ls.voyage_id = v.voyage_id  WHERE vessel_id=?  AND v.voyage_id is not null AND (ls.billing_terms in ('DF', 'D/F') or ls.special in ('DF','D/F')) ORDER BY v.voyage_id";

	public static final String VIEW_LIST = " select v.voyage_id voyageid,vessel_id vessel,sector_id sectorId,to_char(min(ls.sailing_dt),'dd/mm/yyyy') dfsailingdate,vm.vendor_name supplier,vm.acct_head_code accountCode from voyage v left join loading_summary ls on ls.voyage_id  = v.voyage_id left join vendor_master vm on vm.vendor_short_name = v.vessel_optr where v.activity_code in ('A0009','A0014') and null_or_empty(ls.sailing_dt::text) = false  ";
			
			
//			"select df.vessel,df.sectorId,df.voyageid,df.customer,df.pol,df.pod ,to_char(dfSailingDate,'dd/mm/yyyy') dfSailingDate,mt_teus,df_teus,loadingMtyTeus,loadingladentues,df.slot, df.quotation_no,case when null_or_empty(gih.inv_quotation)=true then  '' else gih.invoice_no end as giInv,case when null_or_empty(gen_inv_no)=true then '' else gen_inv_no end as excessInv,excessmtTeus,mtrate,excessLadenTeus,ladenRate,excessmtdfamt,excesslddfamt from df_loading_excess_rate_calc_with_rob() df left join quoteandinv on quote_no = df.quotation_no left join generalinvoice_hdr gih on gih.inv_quotation = df.quotation_no where voyageid is not null "
//			+ " and null_or_empty(gen_inv_no)=false and null_or_empty(gih.inv_quotation)=false ";
	
	public static final String VIEW_LIST_non_invoiced = "select df.vessel,df.sectorId,df.voyageid,df.customer ,to_char(dfSailingDate,'dd/mm/yyyy') dfSailingDate,sum(df_teus) df_teus from df_loading_excess_rate_calc_with_rob() df "
			+ " where voyageid is not null and df.quotation_no not in (select distinct  df.quotation_no from df_loading_excess_rate_calc_with_rob() df left join quoteandinv on quote_no = df.quotation_no left join generalinvoice_hdr gih on gih.inv_quotation = df.quotation_no where voyageid is not null and null_or_empty(gen_inv_no)=false and null_or_empty(gih.inv_quotation)=false ) and null_or_empty(df_teus::varchar)=false  group by df.vessel,df.sectorId,df.voyageid,df.customer,dfSailingDate order by df.voyageid,dfSailingDate desc ";

	public static final String GetPayer = "select acct_head_code from payer_master where payer_code in (select df_payer_code from df_quotation where quotation_no = ?)";

	public static final String GetMlo = "select mlo_code from mlo_master where acct_head_code in (select customer from df_quotation where quotation_no = ?)";

	public static final String VIEW_EXC_LIST = "select case when null_or_empty(df_pur_jv_number) = false then df_pur_jv_amount else coalesce(tot_excess_amt,0) end as tot_excess_amt,case when null_or_empty(df_pur_inv_number)=false then coalesce(df_pur_inv_number,'-') else coalesce(df_pur_jv_number,'-') end as jvno from df_purchase_excess_jv_posted where supplier = ? and voyage = ?";

	public static final String VIEW_PRE_INV_LIST = "select distinct df.quotation_no quotation_no,df.customer customer,SUBSTRING(djp.dfp_voyage FROM '^(.*?)\\-') vessel,djp.dfp_voyage voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,dftype as dftype,df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,coalesce(dfp_jv_no,'-') as jv_number from df_declare_quotation df left outer join df_purcahse_jv_posted djp on df.quotation_no = djp.quot_no where customer = ? and df.voyage = ? and  df.df_service = ? and dftype = '1'";

	public static final String VIEW_INV_LIST_1 = "select distinct df.quotation_no quotation_no,df.customer customer,df_vessel vessel,? voyage, '-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,type as dftype,df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_quot_container_charges dqc where dqc.quotation_no = df.quotation_no) chargeflag,(select coalesce(dfp_jv_no,'-') from df_purcahse_jv_posted djp where quot_no = df.quotation_no and djp.dfp_voyage = ?) as jv_number  from df_quotation df where df.quotation_no  in (select max(quotation_no) quotation from df_quotation dq where  df.active not in ('N') and df.customer = ? and df_service = ? and type = '1')";

	public static final String VIEW_PRE_INV_LIST_1 = "select distinct df.quotation_no quotation_no,df.customer customer,SUBSTRING(? FROM '^(.*?)\\-') vessel,? voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,dftype as dftype,df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,(select coalesce(dfp_jv_no,'-') from df_purcahse_jv_posted djp where quot_no = df.quotation_no and djp.dfp_voyage = ?) as jv_number from df_declare_quotation df where df.quotation_no  in (select max(quotation_no) quotation from df_declare_quotation dq where customer = ? and df_service = ? and dftype = '1')";

	public static final String VIEW_INV_LIST_2 = "select distinct df.quotation_no quotation_no,df.customer customer,df_vessel vessel,? voyage, '-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,type as dftype,df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_quot_container_charges dqc where dqc.quotation_no = df.quotation_no) chargeflag,(select coalesce(dfp_jv_no,'-') from df_purcahse_jv_posted djp where df.quotation_no = djp.quot_no and djp.dfp_voyage = ?) as jv_number  from df_quotation df  where df.quotation_no  in (select max(quotation_no) quotation from df_quotation dq where  df.active not in ('N') and df_service = ? and type = '1')";

	public static final String VIEW_PRE_INV_LIST_2 = "select distinct df.quotation_no quotation_no,df.customer customer,SUBSTRING(? FROM '^(.*?)\\\\-') vessel,? voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,dftype as dftype,df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,(select coalesce(dfp_jv_no,'-') from df_purcahse_jv_posted djp where df.quotation_no = djp.quot_no and djp.dfp_voyage = ?) as jv_number from df_declare_quotation df  where df.quotation_no  in (select max(quotation_no) quotation from df_declare_quotation dq where df_service = ? and dftype = '1' and active in ('Y'))";

	public static final String GET_JOURNAL_VOUCHER_HDR_for_df_prov = "select 'Provision for DF Purchase '||''||quotation_no||'- Teus -'||coalesce(df_teus,'0')||'- Rate -'||coalesce(df_rate,'0')||'- '||vm.vendor_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_declare_quotation df left join voyage v on v.voyage_id = ? left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ?";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_prov = "select '50000003 - SLOT FREIGHT EXPENSES' as accountCode ,'USD' as currency,1 as exchangeRate, df_amount as tcDebitAmount,0 as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.df_rate||'- '||vm.vendor_short_name as narration,'' as departmentCode,'5000' as subGroupAccount,df_amount as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_declare_quotation df left join voyage v on v.voyage_id = ? left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ? "
			+ "	union "
			+ "	select '20050003 - ACCRUALS-SLOT PURCHASE' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,df_amount as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.df_rate||'- '||vm.vendor_short_name as narration,'' as departmentCode,'2005' as subGroupAccount, 0 as bcDebitAmount,df_amount as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_declare_quotation df left join voyage v on v.voyage_id = ? left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ? ";

	public static final String GET_JOURNAL_VOUCHER_HDR_for_df = "select 'Provision for DF Purchase '||''||quotation_no||'- Teus -'||df_teus||'- Rate -'||rate||'- '||vm.vendor_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_quotation df left join voyage v on v.voyage_id = df.df_voyage left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ?";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df = "select '50000003 - SLOT FREIGHT EXPENSES' as accountCode ,'USD' as currency,1 as exchangeRate, df_amount as tcDebitAmount,0 as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.rate||'- '||vm.vendor_short_name as narration,'' as departmentCode,'5000' as subGroupAccount, "
			+ "			 df_amount as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_quotation df left join voyage v on v.voyage_id = ? left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ? "
			+ "			 union "
			+ "			 select '20050003 - ACCRUALS-SLOT PURCHASE' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,df_amount as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.rate||'- '||vm.vendor_short_name  as narration,'' as departmentCode,'2005' as subGroupAccount, "
			+ "			 0 as bcDebitAmount,df_amount as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_quotation df left join voyage v on v.voyage_id = ?  left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ? ";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_excess = "select '50000003 - SLOT FREIGHT EXPENSES' as accountCode ,'USD' as currency,1 as exchangeRate, tot_excess_amt as tcDebitAmount,0 as tcCreditAmount,djv.df_pur_quot ||'- Excess Teus - '|| bill_excess	||'- Excess Amount - '|| excess_amt ||'- Surcharges - '|| surcharge_amt ||'- Total Excess - '|| tot_excess_amt as narration,'' as departmentCode,'5000' as subGroupAccount, "
			+ "			  tot_excess_amt as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_purchase_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage where djv.df_pur_quot = ? and djv.voyage = ? "
			+ "			  union "
			+ "			  select '20050003 - ACCRUALS-SLOT PURCHASE' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,tot_excess_amt as tcCreditAmount,djv.df_pur_quot ||'- Excess Teus - '|| bill_excess	||'- Excess Amount - '|| excess_amt ||'- Surcharges - '|| surcharge_amt ||'- Total Excess - '|| tot_excess_amt as narration,'' as departmentCode,'2005' as subGroupAccount, "
			+ "			  0 as bcDebitAmount,tot_excess_amt as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_purchase_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage where djv.df_pur_quot = ? and djv.voyage = ? ";
	
	public static final String GET_JOURNAL_VOUCHER_HDR_for_df_excess = "select 'Provision for DF Excess Purchase'||''||quotation_no||'- Teus -'||df_teus||'- Rate -'||rate||'- '||vm.vendor_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_quotation df left join voyage v on v.voyage_id = df.df_voyage left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ?";

	public static final String ADD_DF_purchase_JV = "update df_purchase_excess_jv_posted set df_pur_jv_number = ?,df_pur_jv_amount = ?,df_pur_jv_date = to_timestamp(?,'dd/mm/yyyy') where supplier = ? and voyage = ?";
	
	public static String VIEW_Load_LIST = "SELECT ls.voyage_id voyageid,v.sector_id sectorid,v.vessel_id vessel, to_char(sailing_dt,'dd/mm/yyyy') dfsailingdate,ls.pol, ls.pod,ls.fpod,sum(m20) m20,sum(m40) m40, sum(m45) m45, "
			+ " sum(d20) d20,sum(d40) d40,sum(d45) d45,sum(r20) r20,sum(r40) r40, sum(mi20+di20+ri20+oogi20) imco_20,sum(mi40+di40+ri40+oogi40+di45) imco_40,sum(imco_20) imco51_20, "
			+ " sum(imco_40) imco51_40,sum(flexi_20) flexi_20, sum(flexi_40) flexi_40,sum(oog_slot_loss) slotLoss,sum(no_of_teus) loadteus,sum(total_weight) loadtons "
			+ " FROM voyage v  "
			+ " left outer join loading_summary ls on v.voyage_id = ls.voyage_id "
			+ " WHERE v.voyage_id = ? and v.sector_id = ? and v.vessel_optr in (select vendor_short_name from vendor_master where acct_head_code = ?)  "
			+ " group by ls.voyage_id,ls.pol,ls.pod,ls.fpod,sailing_dt,v.sector_id,v.vessel_id "
			+ " ORDER BY ls.voyage_id,ls.pol,ls.pod";
			
			
//			"select df.quotation_no quotation_no,df.customer customer,df_vessel vessel,df_voyage voyage,case when null_or_empty(inv_quotation) = false then gh.invoice_no else '-' end as invoice_no,case when null_or_empty(inv_quotation) = false then to_char(gh.invoice_dt,'dd/mm/yyyy') else '-' end as invoiceDt,case when null_or_empty(inv_quotation) = false then gh.bc_amount else 0 end as inv_amount,case when null_or_empty(inv_quotation) = false then 'Approved' else 'Pending' end as status,'DF' as type,type as dftype,df.df_amount as prov_amount from df_quotation df left join generalinvoice_hdr gh on gh.inv_quotation = df.quotation_no where df.active not in ('N') and df.customer = ? and df_voyage = ?\r\n"
//			+ "and df_service = ? and type = '1' ";

	public static String VIEW_INV_LIST = "select distinct df.quotation_no quotation_no,df.customer customer,df_vessel vessel,df_voyage voyage,case when null_or_empty(df_quot) = false then gh.invoice_no else '-' end as invoice_no, case when null_or_empty(df_quot) = false then to_char(gh.invoice_dt,'dd/mm/yyyy') else '-' end as invoiceDt,case when null_or_empty(df_quot) = false then gh.bc_amount else 0 end as inv_amount, case when null_or_empty(df_quot) = false then 'Approved' else 'Pending' end as status,'DF' as type,type as dftype,case when null_or_empty(df_quot) = false then 0 else df.df_amount end as prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_quot_container_charges dqc where dqc.quotation_no = df.quotation_no) chargeflag,coalesce(dfp_jv_no,'-') as jv_number from df_quotation df left outer join voyage_provi_alloc gh on gh.df_quot = df.quotation_no left outer join df_purcahse_jv_posted djp on df.quotation_no = djp.quot_no where df.active not in ('N') "
			+ " and df.customer = ? and df_voyage = ? and df_service = ? and type = '1' ";
	
	public static String getId = "select df_un_no from df_purchase_excess_jv_posted where supplier = ? and voyage = ? and df_pur_quot = ?";

	public static String updateDFExcess = "update df_purchase_excess_jv_posted set bill_excess = ?,excess_amt = ?,surcharge_amt = ?,tot_excess_amt = ?,df_pur_exc_quot=? where df_un_no = ?  and supplier = ? and voyage = ? and df_pur_quot = ?";
	
	public static final String exc_prov_quot = " select distinct coalesce(df.quotation_no,'') quotation_no from (  SELECT '-' as dummy ) dummy_row left join df_declare_quotation df on quotation_no in (select distinct coalesce(df.quotation_no,'') quotation_no from df_declare_quotation where customer = ? and df.voyage = ? and  df.df_service = ? and dftype = '1') ";

	public static final String insert_DF_JV = "insert into df_purcahse_jv_posted (quot_no,dfp_customer,dfp_voyage,dfp_jv_no,dfp_jv_created_by,dfp_jv_created_date) values(?,?,?,?,?,now())";

	public static final String VIEW_INV_LIST_JV_APPROVED = "select distinct df.quot_no quotation_no,df.dfp_customer customer,SUBSTRING(df.dfp_voyage FROM '^(.*?)\\-') vessel,df.dfp_voyage voyage,case when null_or_empty(dfp_invoice) = false then dfp_invoice else '-' end as invoice_no,case when null_or_empty(dfp_invoice) = false then to_char(gh.invoice_dt,'dd/mm/yyyy') else '-' end as invoiceDt,case when null_or_empty(dfp_invoice) = false then gh.bc_amount else 0 end as inv_amount,case when null_or_empty(dfp_invoice) = false then 'Approved' else 'Pending' end as status,'DF' as type,'0' as dftype,case when null_or_empty(dfp_invoice) = false then 0 else jd.journal_debit end as prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_quot_container_charges dqc where dqc.quotation_no = df.quot_no) chargeflag,(select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges dqc where dqc.quotation_no = df.quot_no) chargeflag1,coalesce(dfp_jv_no,'-') as jv_number from df_purcahse_jv_posted df left outer join voyage_provi_alloc gh on dfp_invoice = gh.invoice_no and gh.df_quot = df.quot_no left outer join journalvoucher_dtl jd on jd.journal_no = df.dfp_jv_no where df.dfp_customer = ? and df.dfp_voyage = ? and jd.journal_account_head = '50000003'";

	public static final String GET_JOURNAL_VOUCHER_HDR_for_df_Excess_prov = "select 'Provision for DF Excess Purchase'||''||quotation_no||'- Teus -'||coalesce(df_teus,'0')||'- Rate -'||coalesce(df_rate,'0')||'- '||vm.vendor_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_declare_quotation df left join voyage v on v.voyage_id = ?  left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ?";

	public static final String Delete_FILES = "delete from df_excess_pur_rpt_files where df_voy = ? and file_name like (?) ";

	public static final String INSERT_FILES = "insert into df_excess_pur_rpt_files (df_voy,file_name,file_path) values (?,?,?) ";

	public static final String getFileList = " select file_name as filename,df_voy invoiceno from df_excess_pur_rpt_files where df_voy = ? ";

	public static final String get_first_port = "select coalesce(from_port_id,'') from voyage_port where voyage_id = ? and port_sequence = 1";

	public static final String VIEW_PRE_INV_LIST_withSailDt = "select distinct df.quotation_no quotation_no,df.customer customer,SUBSTRING( djp.dfp_voyage  FROM '^(.*?)\\-') vessel, case when null_or_empty(df.voyage) = false then df.voyage else djp.dfp_voyage  end as voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,dftype as dftype,df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,coalesce(dfp_jv_no,'-') as jv_number from df_declare_quotation df left outer join df_purcahse_jv_posted djp on df.quotation_no = djp.quot_no and djp.dfp_voyage = df.voyage  where customer = ? and df.voyage = ? and  df.df_service = ? and dftype = '1' and active in ('Y') and to_timestamp(?,'dd/mm/yyy') between df.valid_from and df.valid_till ";

	public static final String VIEW_PRE_INV_LIST_1_withSailDt = "select distinct df.quotation_no quotation_no,df.customer customer,SUBSTRING( ?  FROM '^(.*?)\\-') vessel, ?  voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,dftype as dftype,null_or_empty(df_amount,0) as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,coalesce((select coalesce(dfp_jv_no,'-') from df_purcahse_jv_posted djp where quot_no = df.quotation_no and djp.dfp_voyage = ?),'-') as jv_number from df_declare_quotation df where df.quotation_no  in (select max(quotation_no) quotation from df_declare_quotation dq where customer = ? and df_service = ? and dftype = '1' and active in ('Y') and to_timestamp(?,'dd/mm/yyy') between dq.valid_from and dq.valid_till and null_or_empty(dq.voyage) = true)";

	public static final String VIEW_PRE_INV_LIST_2_withSailDt = "select distinct df.quotation_no quotation_no,df.customer customer,SUBSTRING( ?  FROM '^(.*?)\\\\-') vessel, ?  voyage,'-' as invoice_no,'-' as invoice_dt,0 as amount,'Pending' as status,'DF' as type,dftype as dftype,df_amount as  prov_amount,(select case when count(*)>0 then 'Y' else 'N' end flag from df_decl_container_charges ddcc where ddcc.quotation_no = df.quotation_no) chargeflag,coalesce((select coalesce(dfp_jv_no,'-') from df_purcahse_jv_posted djp where quot_no = df.quotation_no and djp.dfp_voyage = ?),'-') as jv_number from df_declare_quotation df where  df.quotation_no  in (select max(quotation_no) quotation from df_declare_quotation dq where df_service = ? and dftype = '1' and active in ('Y') and to_timestamp(?,'dd/mm/yyy') between dq.valid_from and dq.valid_till and null_or_empty(dq.voyage) = true)";
	
	public static String exc_quot_1 = "select distinct coalesce(df.quotation_no,'')  quotation_no  from (  SELECT '-' as dummy ) dummy_row left join  df_quotation df  on df.quotation_no  in (select max(quotation_no) quotation from df_quotation dq where  df.active not in ('N') and df.customer = ? and df_service = ? and type = '1')";

	public static String exc_prov_quot_1 = " select distinct coalesce(df.quotation_no,'')  quotation_no from (  SELECT '-' as dummy ) dummy_row left join  df_declare_quotation df on df.quotation_no  in (select max(quotation_no) quotation from df_declare_quotation dq where customer = ? and df_service = ? and dftype = '1')";

	public static String exc_quot_2 = "select distinct coalesce(df.quotation_no,'')  quotation_no  from (  SELECT '-' as dummy ) dummy_row left join  df_quotation df  on df.quotation_no  in (select max(quotation_no) quotation from df_quotation dq where  df.active not in ('N') and df_service = ? and type = '1') ";

	public static String exc_prov_quot_2 = "select distinct coalesce(df.quotation_no,'')  quotation_no from (  SELECT '-' as dummy ) dummy_row left join  df_declare_quotation df on df.quotation_no  in (select max(quotation_no) quotation from df_declare_quotation dq where  df_service = ? and dftype = '1') ";

	public static String SELECT_EXPECTED_DAYS = "select v.vsl_operation_flag as operationFlag,sector_code as sectorcode,sector_name as sectorname,"
			+" coalesce(date_part('epoch'::text, sch_end_date-sch_start_date) / 86400::double precision,'0')::numeric(18,3) AS expectedrvdays, "
			+" activity_name as activity,vessel_optr as vesseloperator,vn.acct_head_code as vesselopeatoracctcode,location as companylocation, vessel_id as vesselCode, s.sec_company_code as companyCode " 
			+" from voyage v " 
			+" left join sector_master s on  s.sector_code=v.sector_id " 
			+" left join activity_master a on v.activity_code=a.activity_code " 
			+" left join company_master m on m.company_code=s.sec_company_code " 
			+" left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where v.voyage_id = ?";
	
}
