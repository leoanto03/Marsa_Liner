package com.feedertech.finance.invoice.dfInvoice.copy;

public class DfInvoiceQueryUtil {

	public static final String Excess_inv_Dtl = "select acchead accountHead,shortdetail as narration,bcamount bcAmount,tcamount tcAmount,df_voyage voyageCode,get_sector(df_voyage) sectorCode,"
			+ "df_vessel vesselCode,'ZR' vatType,'0' vatPerc,'20020024' vatAccount " + "from df_excess_inv_dtl did join df_excess_inv_header dei on did.ex_no =dei.ex_no "
			+ " join df_quotation df on df.quotation_no =dei.quotation " + " where null_or_empty(dei.excess_invoice_no)=true and dei.status ='Approved' and quotation_no=? ";

	public static final String update_with_excess_inv = "update df_excess_inv_header set excess_invoice_no=? where quotation=? ";

	public static String getFileList = " select file_name as filename,ex_no invoiceno from exratedata_files where ex_no= ? ";

	public static String GET_Files_COUNT = "select count(*) from exratedata_files where ex_no=?";

	public static String insertMapInv = "Insert into group_invoice_mapping_gi (general_inv_no,single_inv_no) values (?,?)";

	public static String getPayer = "Select payer_code from payer_master where acct_head_code = ?";

	public static final String GET_EXNO = "select ex_no from df_excess_inv_header where quotation=?";

	// public static final String DF_LIST_HDR = "select * from
	// df_Det_For_GI_HDR(?)";
	//
	// public static final String DF_LIST_DTL = "select * from ("
	// + " SELECT 1 as slNo, '40000001' as accounthead,'40000001 - VOYAGE
	// FREIGHT' as accountheadName, 'DF Excess Teus '||'-
	// '||bill_excess||',Excess amount '||'- '||excess_amt||',Surcharges '||'-
	// '||surcharge_amt||' - '|| mm.mlo_short_name as narration, tot_excess_amt
	// as bcAmount, 0 as tcAmount,SUBSTRING(voyage FROM '^(.*?)\\\\-') as
	// vesselcode,voyage as voyagecode ,v.sector_id as sectorcode,'' as
	// subGrpCode ,1 as siNo FROM df_excess_jv_posted djv left outer join voyage
	// v on v.voyage_id = djv.voyage left outer join mlo_master mm on
	// mm.acct_head_code = djv.customer where df_quot = ? "
	// + " union "
	// + " SELECT 1 as slNo, '40000001' as accounthead,'40000001 - VOYAGE
	// FREIGHT' as accountheadName, 'DF Provision '||'- '|| mm.mlo_short_name as
	// narration, jv.journal_debit as bcAmount, 0 as
	// tcAmount,SUBSTRING(djv.df_voyage FROM '^(.*?)\\\\-') as
	// vesselcode,df_voyage as voyagecode ,v.sector_id as sectorcode,'' as
	// subGrpCode ,1 as siNo FROM df_jv_posted djv left outer join voyage v on
	// v.voyage_id = djv.df_voyage left outer join mlo_master mm on
	// mm.acct_head_code = get_cust_short_account(djv.df_customer) left outer
	// join journalvoucher_dtl jv on jv.journal_no = djv.jv_no where quot_no = ?
	// and jv.journal_account_head = '10090018' "
	// + ") a order by siNo asc";

	public static final String getJVDet = "select df_jv_number,to_char(df_jv_date,'dd/mm/yyyy') as jvdate from df_excess_jv_posted where (df_ex_quot_no = ? or df_quot = ?) and voyage = ? and customer = get_cust_code_account_head(?)";

	public static final String UPDATE_JVNO = "update df_excess_jv_posted set df_inv_number=?,df_inv_amount=?,df_inv_date=to_timestamp(?,'dd/mm/yyyy'),df_reverse_jv=? where (df_ex_quot_no = ? or df_quot = ?) and df_jv_number = ?";

	public static final String getIDAutoIncrement = "SELECT CASE WHEN MAX(gen_draft_no) IS NULL  THEN 'GID0001' ELSE rpad(MAX(gen_draft_no),3,'GID')|| lpad(cast(cast((SUBSTRING(MAX(gen_draft_no),4)) as int)+1  as text),4,'0') END as gen_draft_no FROM gen_invoice_draft_hdr";

	public static final String addGIDraftHDR = "insert into gen_invoice_draft_hdr (gen_draft_no,draft_dt,blrelated,customer,subject,currency,exchange_rate,voyage_code,sector,tues_20,tues_40,bc_amount,tc_amount,created_by,created_dt,payer,vessel,pol,pod,gi_company_code,quotation_no,main_account_code,sub_group_code,inv_quotation,fpod,dfrelated,draft_type,prov_amt) values (?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?::numeric,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,null,null,null,null,?,?,?)";

	public static final String addGIDraftDTL = "insert into gen_invoice_draft_dtl (gen_draft_no,sl_no,particulars,description,bc_amount,tc_amount,sub_account_code,voyage,sector,vessel,port,port_sequence) values (?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String insert_creditNote_hdr = " INSERT INTO creditnote_temp_hdr (creditnote_no, creditnote_date, creditnote_account_head, creditnote_currency, creditnote_exchange_rate, creditnote_invoice_no, creditnote_narration, created_by, created_date, modified_by, modified_date, approved_by, approved_date, company_code, approve_status, bc_amount, tc_amount, without_inv_no) (select ?,now(),agent,currency,exchange_rate,invoice_no,'','M001',now(),null,null::timestamp,null,null::timestamp,?,'N',total,amttotal,'N' from singleinvoice_hdr where invoice_no =?) ";

	public static String insert_creditNote_dtl = " INSERT INTO creditnote_temp_dtl (creditnote_no, creditnote_account_head, creditnote_currency, creditnote_exchnage_rate, creditnote_amount, creditnote_narration, creditnote_amountusd, creditnote_slno, sub_account_code, employee, port, agent, \"location\", customer, supplier, designation, company, cost_center, quantity_go, quantity_fo, port_sequence, department, voyage, vessel, sector, vat_code, vat_usd, vat_aed, vat_perc) (select ?,SUR_NO,sh.currency ,sh.exchange_rate ,vw.local ::numeric,trim(SUBTITLE1) as narration,vw.usd::numeric , row_number() OVER (ORDER BY vw.sl_no) as seNo,null,'',null,'', '', '', '', '', '', '', '', '', '', '',vw.voyagecode ,vw.vesselcode ,v.sector_id ,vw.sur_id ,0,0,0  FROM VW_INVOICE_QTY_DESC_ROW vw join singleinvoice_hdr sh on sh.invoice_no =vw.invoice_no join singleinvoice_bl_dtl sbd on sbd.invoice_no =sh.invoice_no join voyage v on v.voyage_id =sbd.voyage  WHERE vw.INVOICE_NO =? order by vw.sl_no) ";

	public static String insert_creditNote_hdr_new = " INSERT INTO creditnote_temp_hdr (creditnote_no, creditnote_date, creditnote_account_head, creditnote_currency, creditnote_exchange_rate, creditnote_invoice_no, creditnote_narration, created_by, created_date, modified_by, modified_date, approved_by, approved_date, company_code, approve_status, bc_amount, tc_amount, without_inv_no) (select ?,now(),agent,currency,exchange_rate,invoice_no,'',?,now(),null,null::timestamp,null,null::timestamp,?,'N',total,amttotal,'N' from singleinvoice_hdr where invoice_no =?) ";

	public static final String IS_DF_Invoiced = "select case when count(*)>0 then true else false end from generalinvoice_hdr where inv_quotation= ? ";

	public static final String DF_LIST_HDR_DFQUOT = "select quotation_no as quotNo,TO_CHAR(now(),'DD-MM-YYYY') as invDate,v.company_wise as company,cm.company_code||'-'||cm.short_name as companyName,df.df_service as service,df.df_vessel as vessel, vm.vessel_code||'-'||vm.vessel_name as vesselName,df.df_voyage as voyage,'DF Direct Pending'||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = df.df_sailing_date),(select currency_default::varchar from currency_master where currency_code = pm.payer_curr_code)) as exRate "
			+ "	from df_quotation df " + "	left outer join mlo_master mm on mm.acct_head_code = df.customer " + "	left outer join voyage v on v.voyage_id  = df.df_voyage "
			+ "	left outer join vessel_master vm on vm.vessel_code = v.vessel_id " + "	left outer join company_master cm on cm.company_code = v.company_wise "
			+ "	left outer join payer_master pm on pm.payer_code = df.df_payer_code " + "	where quotation_no = ?";

	public static final String DF_LIST_HDR_Excess = "select df_quot as quotNo,TO_CHAR(now(),'DD-MM-YYYY') as invDate,v.company_wise as company,cm.company_code||'-'||cm.short_name as companyName,v.sector_id as service,vm.vessel_code as vessel, vm.vessel_code||'-'||vm.vessel_name as vesselName,djv.voyage as voyage,'DF Excess Teus '||'- '||bill_excess||',Excess amount '||'- '||excess_amt||',Surcharges '||'- '||surcharge_amt||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = df.df_sailing_date),(select currency_default::varchar from currency_master where currency_code = pm.payer_curr_code)) as exRate "
			+ "	from df_excess_jv_posted djv " + "	left outer join df_quotation df on df.quotation_no  = djv.df_quot "
			+ "	left outer join mlo_master mm on mm.acct_head_code = djv.customer " + "	left outer join voyage v on v.voyage_id  = djv.voyage "
			+ "	left outer join vessel_master vm on vm.vessel_code = v.vessel_id " + "	left outer join company_master cm on cm.company_code = v.company_wise "
			+ "	left outer join payer_master pm on pm.payer_code = df.df_payer_code " + "	where df_quot = ? and djv.voyage = ? and null_or_empty(djv.customer) = false and djv.customer = get_cust_short_account(?)";

	public static final String DF_LIST_HDR_DFPROV = "select quot_no as quotNo,TO_CHAR(now(),'DD-MM-YYYY') as invDate,v.company_wise as company,cm.company_code||'-'||cm.short_name as companyName,v.sector_id as service,vm.vessel_code as vessel, vm.vessel_code||'-'||vm.vessel_name as vesselName,djv.df_voyage as voyage,'DF Provision'||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = df.df_sailing_date),(select currency_default::varchar from currency_master where currency_code = pm.payer_curr_code)) as exRate "
			+ "	 from df_jv_posted djv " + "	left outer join df_quotation df on df.quotation_no  = djv.quot_no "
			+ "	left outer join mlo_master mm on mm.acct_head_code = get_cust_short_account(djv.df_customer) " + "	left outer join voyage v on v.voyage_id  = djv.df_voyage "
			+ "	left outer join vessel_master vm on vm.vessel_code = v.vessel_id " + "	left outer join company_master cm on cm.company_code = v.company_wise "
			+ "	left outer join payer_master pm on pm.payer_code = df.df_payer_code " + "	where quot_no = ? and djv.df_voyage = ?  and djv.df_customer = ?";

	public static final String DF_LIST_DTL_DFQUOT = "SELECT 1 as slNo, '40000001' as accounthead,'40000001 - VOYAGE FREIGHT' as accountheadName, 'DF Direct Pending '||'- '|| mm.mlo_short_name as narration,"
			+ " case when (null_or_empty(jv.ref_jv) = true or null_or_empty(jv.jv_no) = true) then df.df_amount else (select journal_debit from journalvoucher_dtl jd where journal_no = jv.jv_no and journal_account_head = '10090018') end as bcAmount, 0 as tcAmount,SUBSTRING(df.df_voyage FROM '^(.*?)\\-') as vesselcode,df.df_voyage as voyagecode ,v.sector_id as sectorcode,"
			+ " '' as subGrpCode ,1 as siNo FROM df_quotation df left outer join voyage v on v.voyage_id  = df.df_voyage "
			+ " left outer join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = df.df_voyage  where quotation_no = ?";

	public static final String DF_LIST_DTL_Excess = "SELECT 1 as slNo, '40000001' as accounthead,'40000001 - VOYAGE FREIGHT' as accountheadName, "
			+ " 'DF Excess Teus '||'- '||bill_excess||',Excess amount '||'- '||excess_amt||',Surcharges '||'- '||surcharge_amt||' - '|| mm.mlo_short_name as narration,"
			+ " case when (null_or_empty(ref_ex_jv) = false or null_or_empty(djv.df_jv_number) = false) then (select journal_debit from journalvoucher_dtl where journal_no = djv.df_jv_number and journal_account_head = '10090018' ) else tot_excess_amt end as bcAmount, 0 as tcAmount,SUBSTRING(voyage FROM '^(.*?)\\-') as vesselcode,voyage as voyagecode ,v.sector_id as sectorcode,'' as subGrpCode"
			+ " ,1 as siNo FROM df_excess_jv_posted djv left outer join voyage v on v.voyage_id  = djv.voyage left outer join mlo_master mm on mm.acct_head_code = djv.customer "
			+ " where (df_ex_quot_no = ? or df_quot = ?) and djv.voyage = ? and djv.customer = get_cust_short_account(?) ";

	public static final String DF_LIST_DTL_DFPROV = " SELECT 1 as slNo, '40000001' as accounthead,'40000001 - VOYAGE FREIGHT' as accountheadName,"
			+ " 'DF Provision '||'- '|| mm.mlo_short_name as narration, jv.journal_debit as bcAmount, 0 as tcAmount,SUBSTRING(djv.df_voyage FROM '^(.*?)\\-') as vesselcode,"
			+ " df_voyage as voyagecode ,v.sector_id as sectorcode,'' as subGrpCode ,1 as siNo FROM df_jv_posted djv left outer join voyage v on v.voyage_id  = djv.df_voyage "
			+ " left outer join mlo_master mm on mm.acct_head_code = get_cust_short_account(djv.df_customer) "
			+ " left outer join journalvoucher_dtl jv on jv.journal_no = djv.jv_no " + " where quot_no = ? and djv.df_voyage = ? and djv.df_customer = ? and jv.journal_account_head = '10090018' ";

	public static final String getJVProvDet = "select jv_no from df_jv_posted djp where quot_no = ? and df_voyage = ? and df_customer in (select mlo_short_name from mlo_master where (mlo_code = ? or acct_head_code = get_cust_short_account(?)))";

	public static final String UPDATE_JVNO_PROV = " update df_jv_posted djp set df_invoice = ?, df_inv_amount = ?, df_inv_date = to_timestamp(?,'dd/mm/yyyy'), reverse_jv = ? where quot_no = ? and jv_no = ?";

	public static final String DF_LIST_HDR_DFEXQUOT = "select quotation as quotNo,TO_CHAR(now(),'DD-MM-YYYY') as invDate,v.company_wise as company,cm.company_code||'-'||cm.short_name as companyName,v.sector_id as service,v.vessel_id  as vessel, vm.vessel_code||'-'||vm.vessel_name as vesselName,df.voyage as voyage,'DF Excess Pending'||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = dq.df_sailing_date),(select currency_default::varchar from currency_master where currency_code = pm.payer_curr_code)) as exRate "
			+ "				from df_excess_inv_header df left outer join df_quotation dq on dq.quotation_no = df.quotation 	left outer join mlo_master mm on mm.acct_head_code = df.customercode  	left outer join voyage v on v.voyage_id  = df.voyage "
			+ "				left outer join vessel_master vm on vm.vessel_code = v.vessel_id  	left outer join company_master cm on cm.company_code = v.company_wise "
			+ "			left outer join payer_master pm on pm.acct_head_code  = df.payercode  	where quotation = ?";

	public static final String DF_LIST_DTL_DFEXQUOT = "SELECT 1 as slNo, '40000001' as accounthead,'40000001 - VOYAGE FREIGHT' as accountheadName, 'DF Excess Pending '||'- '|| mm.mlo_short_name as narration, "
			+ "			 totalbcamount as bcAmount, 0 as tcAmount,SUBSTRING(df.voyage FROM '^(.*?)\\-') as vesselcode,df.voyage as voyagecode ,v.sector_id as sectorcode, "
			+ "			 '' as subGrpCode ,1 as siNo FROM df_excess_inv_header df left outer join voyage v on v.voyage_id  = df.voyage "
			+ "			 left outer join mlo_master mm on mm.acct_head_code = df.customercode  where quotation = ?";

	public static final String updateExInv = "update df_excess_inv_header set status = 'Approved',excess_invoice_no = ? where quotation = ?";

	public static final String getPayerStatus = "select payer_active as flag from payer_master where acct_head_code = ? ";

	public static final String DF_LIST_HDR_DFPROV_master = "select quot_no as quotNo,TO_CHAR(now(),'DD-MM-YYYY') as invDate,v.company_wise as company,cm.company_code||'-'||cm.short_name as companyName,v.sector_id as service,vm.vessel_code as vessel, vm.vessel_code||'-'||vm.vessel_name as vesselName,djv.df_voyage as voyage,'DF Provision'||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = df.df_sailing_date),(select currency_default::varchar from currency_master where currency_code = pm.payer_curr_code)) as exRate "
			+ "	 from df_jv_posted djv " + "	left outer join df_declare_quotation df on df.quotation_no  = djv.quot_no "
			+ "	left outer join mlo_master mm on mm.acct_head_code = get_cust_short_account(djv.df_customer) " + "	left outer join voyage v on v.voyage_id  = djv.df_voyage "
			+ "	left outer join vessel_master vm on vm.vessel_code = v.vessel_id " + "	left outer join company_master cm on cm.company_code = v.company_wise "
			+ "	left outer join payer_master pm on pm.payer_code = df.payer_code " + "	where quot_no = ? and djv.df_voyage = ? and djv.df_customer = ?";

	public static final String DF_LIST_HDR_Excess_master = "select null_or_empty(df_ex_quot_no,df_quot) as quotNo,TO_CHAR(now(),'DD-MM-YYYY') as invDate,v.company_wise as company,cm.company_code||'-'||cm.short_name as companyName,v.sector_id as service,vm.vessel_code as vessel, vm.vessel_code||'-'||vm.vessel_name as vesselName,djv.voyage as voyage,'DF Excess Teus '||'- '||bill_excess||',Excess amount '||'- '||excess_amt||',Surcharges '||'- '||surcharge_amt||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = df.df_sailing_date),(select currency_default::varchar from currency_master where currency_code = pm.payer_curr_code)) as exRate "
			+ "	from df_excess_jv_posted djv " + "	left outer join df_declare_quotation df on df.quotation_no  = null_or_empty(df_ex_quot_no,df_quot)"
			+ "	left outer join mlo_master mm on mm.acct_head_code = djv.customer " + "	left outer join voyage v on v.voyage_id  = djv.voyage "
			+ "	left outer join vessel_master vm on vm.vessel_code = v.vessel_id " + "	left outer join company_master cm on cm.company_code = v.company_wise "
			+ "	left outer join payer_master pm on pm.payer_code = df.payer_code " + "	where (df_ex_quot_no = ? or df_quot = ?) and djv.voyage = ? and null_or_empty(djv.customer) = false and djv.customer = get_cust_short_account(?)";
	
	public static final String addGIDraftHDRCC = " insert into gen_invoice_draft_hdr (gen_draft_no,draft_dt,blrelated,customer,subject,currency,exchange_rate,"
			+ " voyage_code,sector,tues_20,tues_40,bc_amount,tc_amount,created_by,created_dt,payer,vessel,pol,pod,gi_company_code,quotation_no,main_account_code,"
			+ " sub_group_code,inv_quotation,fpod,dfrelated,draft_type,prov_amt) values (?,now(),?,?,?,?,?::numeric,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String DF_LIST_HDR_CONSOLIDATED = "select TO_CHAR(now(),'DD-MM-YYYY') as invDate,'DF Consolidated Invoice'||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = df.df_sailing_date),'1') as exRate from df_quotation df left outer join mlo_master mm on mm.acct_head_code = df.customer left outer join payer_master pm on pm.payer_code = df.df_payer_code where quotation_no = ? "
			+ " union "
			+ " select TO_CHAR(now(),'DD-MM-YYYY') as invDate,'DF Consolidated Invoice'||' - '|| mm.mlo_short_name as subject,mm.mlo_name as customerName,mm.mlo_code as customer,pm.payer_short_name ||'-'||pm.payer_name as payerName,coalesce(pm.acct_head_code,'-') as payer,payer_curr_code as currency,coalesce((select value from exchange_rate_table ert where currency = pm.payer_curr_code and ex_date = df.df_sailing_date),'1') as exRate from df_declare_quotation df left outer join mlo_master mm on mm.acct_head_code = df.customer left outer join payer_master pm on pm.payer_code = df.payer_code where quotation_no = ? ";

	public static final String get_payer = "select distinct pm.acct_head_code as id, pm.payer_short_name||'-'||pm.payer_name as text from mlo_master_dtl md left join payer_master pm on pm.payer_code = md.payer_id where mlo_code = ?";

	public static final String update_consol_quot_in_GI = "update generalinvoice_hdr set df_consol_inv_quot = ? where invoice_no = ?";
}
