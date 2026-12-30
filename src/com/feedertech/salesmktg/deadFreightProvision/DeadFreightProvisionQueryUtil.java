package com.feedertech.salesmktg.deadFreightProvision;

public class DeadFreightProvisionQueryUtil {

//	public static final String GETCODESTANDARDALL = "select * from (select distinct gh.invoice_no dfInvoiceNo,case when gh.bc_amount is null then 0 else gh.bc_amount end as dfInvoiceAmt,"
//			+ " qi.gen_inv_no as excessInvoiceNo,case when gh2.bc_amount is null then 0 else gh2.bc_amount end as excessInvoiceAmt,"
//			+ " QPP.qpp_id,qpp.voyage voyage,case when a.df_option ='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' when a.df_option='3' then 'Legwise' end as option,"
//			+ " a.df_service  sectorName,a.created_dt,a.quotation_no quotationNo,qpp.df_amount  dfAmount,qpp.df_teus dfTeus,qpp.df_rate  dfRate,a.remarks,"
//			+ " qpp.pol,a.customer,   qpp.pod,mlo.mlo_name as customerCode, a.is_df_draft  as isDraft,"
//			+ " case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,to_char(a.created_dt,'dd/mm/yyyy') createdDate  "
//			+ " from df_declare_quotation a "
//			+ " join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no  "
//			+ " left join mlo_master mlo on mlo.acct_head_code=a.customer  "
//			+ " left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no "
//			+ " not in(select qiv.gen_inv_no from quoteandinv qiv ) )  gh on gh.inv_quotation =a.quotation_no "
//			+ " left join quoteandinv qi on qi.quote_no= a.quotation_no  left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no  "
//			+ " where  a.active='Y'  order by a.created_dt desc) a ";
	
public static final String GETCODESTANDARDALL = "with dfNor as ( "
		+ " select quot_no,df_voyage as voyage,df_invoice invNo,df_inv_amount,'DF' type from df_jv_posted where null_or_empty(df_invoice) = false "
		+ " ), dfExc as ( "
		+ " select df_ex_quot_no as quot_no,voyage,df_inv_number invNo,df_inv_amount,'Excess' type from df_excess_jv_posted dejp where null_or_empty(df_inv_number) = false "
		+ " ),invunion as ( "
		+ " select * from (select * from dfNor "
		+ " union "
		+ " select * from dfExc) a order by voyage asc "
		+ " ),invVoyage as ( "
		+ " select quot_no,string_agg(voyage,'/') voyage,string_agg(invNo,'/') invNo from invunion group by quot_no "
		+ " ) "
		+ " select * from (select distinct a.quotation_no quotationNo,a.voyage voyage,case when a.df_option ='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' "
		+ " when a.df_option='3' then 'Legwise' end as option, a.df_service  sectorName,a.created_dt,a.df_teus dfTeus,a.df_rate  dfRate,a.remarks, a.customer, "
		+ " case when a.customer like ('C%') then mlo.mlo_name  else v.vendor_name end as customerCode, a.is_df_draft  as isDraft, case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft, "
		+ " to_char(a.created_dt,'dd/mm/yyyy') createdDate, case when dftype = '1' then 'Buy' else 'Sell' end as type,coalesce(inv.voyage,'-') as invVoy,coalesce(invNo,'-') invNo "
		+ " from df_declare_quotation a join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no left join mlo_master mlo on mlo.acct_head_code=a.customer "
		+ " left join vendor_master v on v.acct_head_code=a.customer left join invVoyage inv on quot_no = a.quotation_no where  a.active='Y'  order by a.created_dt desc) a ";



//"select * from (select distinct a.quotation_no quotationNo,a.voyage voyage,case when a.df_option ='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' when a.df_option='3' then 'Legwise' end as option, "
//		+ "					 a.df_service  sectorName,a.created_dt,a.df_teus dfTeus,a.df_rate  dfRate,a.remarks, "
//		+ "					 a.customer,case when a.customer like ('C%') then mlo.mlo_name  else v.vendor_name end as customerCode, a.is_df_draft  as isDraft, "
//		+ "					 case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,to_char(a.created_dt,'dd/mm/yyyy') createdDate,   "
//		+ "		          case when dftype = '1' then 'Buy' else 'Sell' end as type   "
//		+ "					 from df_declare_quotation a   "
//		+ "					 join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no   "
//		+ "					 left join mlo_master mlo on mlo.acct_head_code=a.customer   "
//		+ "					 left join vendor_master v on v.acct_head_code=a.customer  "
//		+ "					 where  a.active='Y'  order by a.created_dt desc) a";


//"select * from (select distinct gh.invoice_no dfInvoiceNo,case when gh.bc_amount is null then 0 else gh.bc_amount end as dfInvoiceAmt,"
//		+ "			 qi.gen_inv_no as excessInvoiceNo,case when gh2.bc_amount is null then 0 else gh2.bc_amount end as excessInvoiceAmt,"
//		+ "			 a.voyage voyage,case when a.df_option ='1' then 'ROB' when a.df_option='2' then 'Pol Pod Wise' when a.df_option='3' then 'Legwise' end as option,"
//		+ "			 a.df_service  sectorName,a.created_dt,a.quotation_no quotationNo,a.df_teus dfTeus,a.df_rate  dfRate,a.remarks,"
//		+ "			 a.customer,case when a.customer like ('C%') then mlo.mlo_name  else v.vendor_name end as customerCode, a.is_df_draft  as isDraft,"
//		+ "			 case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,to_char(a.created_dt,'dd/mm/yyyy') createdDate,  "
//		+ "          case when dftype = '1' then 'Buy' else 'Sell' end as type  "
//		+ "			 from df_declare_quotation a " 
//		+ "			 join df_decl_port_pair QPP on qpp.quotation_no=a.quotation_no  "
//		+ "			 left join mlo_master mlo on mlo.acct_head_code=a.customer " 
//		+ "			 left join vendor_master v on v.acct_head_code=a.customer "
//		+ "			 left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no "
//		+ "			 not in(select qiv.gen_inv_no from quoteandinv qiv ) )  gh on gh.inv_quotation =a.quotation_no "
//		+ "			 left join quoteandinv qi on qi.quote_no= a.quotation_no  left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no  "
//		+ "			 where  a.active='Y'  order by a.created_dt desc) a ";

	public static final String GET_QUOTATION = "select * from (select distinct a.quotation_no quotationNo,a.created_dt createDate from df_declare_quotation a "
			+ "			where a.active='Y'  order by a.created_dt desc) a";

	public static final String GET_CHARGES_SUR = "select QUOTATION_NO,QPP_ID,"
			+ "			 SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40 from (select  QUOTATION_NO,QPP_ID,"
			+ "			 SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40  from df_decl_container_charges qc,"
			+ "			 surcharge_master sm WHERE QUOTATION_NO=?  and QPP_ID=?    and qc.SURCHARGE_ID  =sm.SUR_CODE) a ";

	public static final String GET_Weights_SUR =  " select QUOTATION_NO,QPP_ID, SURCHARGE_ID,sur_name,weight from "
			+ " (select  QUOTATION_NO,QPP_ID, SURCHARGE_ID,SURCHARGE_ID as sur_name,weight " + " from df_declare_container_weights qc  WHERE  QUOTATION_NO=?  and QPP_ID=?) a ";

	public static final String GET_PRE_VESSEL = " select vessel_id  from  voyage where voyage_id =?";


	public static String quotationNoQuery = "SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'DFP1001'  ELSE  'DFP' ||    (max(to_number(substr(quotation_no,3),'999999999999'))+1) END As Quotation FROM df_declare_quotation ";

	public static String checkDate = "select count(*) from voyage where voyage_id = ?  AND  to_timestamp(?,'dd/mm/yyyy hh24:mi') between sch_start_date AND sch_end_date";

	public static String insertQuotationQuery = "insert into df_declare_quotation(quotation_no,created_by,created_dt,dftype,currency,customer,df_service,slot_operator,df_option,remarks,is_df_draft,active,dfinvoice_type,valid_from,valid_till,voyage,df_teus,df_weight,df_rate,df_amount,payer_code,df_sailing_date,df_start_port,df_vessel) values(?,?,now(),?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),?,?)";
	
	public static String saveAsQuotationQuery = "insert into df_declare_quotation(quotation_no,created_by,created_dt,dftype,currency,customer,df_service,slot_operator,df_option,remarks,is_df_draft,active,dfinvoice_type,valid_from,valid_till,voyage,df_teus,df_weight,df_rate,df_amount,payer_code,df_sailing_date,df_start_port,df_vessel,old_df_quote) values(?,?,now(),?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?)";

	public static String updateQuotationQuery = "update df_declare_quotation set dftype=?,currency=?,customer=?,df_service=?,slot_operator=?,df_option=?,remarks=?,is_df_draft=?,modified_by=?,modified_dt=now(),dfinvoice_type=?,valid_from = to_timestamp(?,'dd/mm/yyyy'),valid_till = to_timestamp(?,'dd/mm/yyyy'),voyage=?,df_teus=?,df_rate=?,df_weight=?,df_amount=?,payer_code =?,df_sailing_date = to_timestamp(?,'dd/mm/yyyy'),df_start_port = ?,df_vessel = ? where quotation_no=?";

	public static String fetchQuotHeader = "select quotation_no,case when df_declare_quotation.customer like ('C%') then mm.mlo_name else v.vendor_name end as customer ,case when df_declare_quotation.customer like ('C%') then mm.acct_head_code else v.acct_head_code end as acctCode,df_service,remarks,slot_operator,currency,df_option ,dfinvoice_type dfinvoice,"
			+ "			 case when df_declare_quotation.customer like ('C%') then (select mlo_short_name from mlo_master m where m.acct_head_code = df_declare_quotation.slot_operator) else (select mlo_short_name from mlo_master m where m.acct_head_code = df_declare_quotation.slot_operator) end as mlo_short_name, "
			+ "			 case when dftype  = '1' then (select vendor_short_name as customerName from vendor_master m where m.acct_head_code = df_declare_quotation.customer) "
			+ "			 else (select mlo_short_name as customerName from mlo_master m where m.acct_head_code = df_declare_quotation.customer) end as customerName,voyage, dftype, dftype,df_service service,is_df_draft isDraft,to_char(df_declare_quotation.valid_from,'dd/mm/yyyy') validfrom,to_char(df_declare_quotation.valid_till,'dd/mm/yyyy') validtill,"
			+ "          df_amount dfAmount,df_teus dfteus,df_weight dfWeight,df_rate dfrate,df_declare_quotation.payer_code payercode,pm.payer_name payername,to_char(df_sailing_date,'dd/mm/yyyy') sailDate, df_start_port sport ,df_vessel  "
			+ "			 from df_declare_quotation  left outer join mlo_master mm on mm.acct_head_code=df_declare_quotation.customer left outer join vendor_master v on v.acct_head_code=df_declare_quotation.customer  "
			+ "          left outer join payer_master pm on pm.payer_code =df_declare_quotation.payer_code where QUOTATION_NO= ?";

	public static String deleteQuotation = "update df_declare_quotation set active='N'where QUOTATION_NO = ? ";

	public static String insertQuotationChargesQuery = " insert into df_decl_container_charges (QUOTATION_NO,QPP_ID,SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String insertQuotationPortPair = " insert into df_decl_port_pair(qpp_id,quotation_no,payer_code,pol,pod,remarks,per_teu_wgt,poliso,podiso,alloctw,ldnRate,mtyRate) values	(?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String fetchPortPairView ="select a.qpp_id, a.pod,a.pol,a.polIso,a.podIso,a.quotation_no,a.payer_code as payercode,pm.payer_name as payername,"
			+ "a.df_weight as dfWeight,a.remarks,a.per_teu_wgt,a.alloctw,a.ldnrate,a.mtyrate from df_decl_port_pair a "
			+ " left outer join payer_master pm on pm.payer_code=a.payer_code  where  a.QUOTATION_NO =?   order by a.qpp_id";

	public static String deleteCharges ="delete from  df_decl_container_charges where quotation_no =?";

	public static String deletePortPair ="delete from  df_decl_port_pair where quotation_no =?";

	public static String insertDFQuotationCreate ="insert into df_quotation(quotation_no,created_by,created_dt,type,currency,customer,df_service,slot_operator,option,remarks,is_df_draft,active,df_vessel,df_voyage,df_start_pol,df_payer_code,df_teus,rate,dfweight,df_amount,ptr_teus,df_sailing_date) values(?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy')) ";

	public static String insertDFQuotationPortPair ="insert into df_quotation_port_pair(qpp_id,quotation_no,pol,pod,valid_from,valid_till,remarks) values	(?,?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?)";

	public static String updatedfquoteno ="update df_decl_port_pair set df_quotation=? where quotation_no=?";

	public static String getcompany ="select company_wise,vessel_id  from  voyage where voyage_id =?";

	public static String insertJVHdr ="insert into journalvoucher_hdr (journal_no,journal_date,journal_narration,journal_company_code, "
			+ " journal_created_by, journal_created_dt,REF_NO,journal_approved_by,journal_approved_dt) values(?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,?,now())";

	public static String insertJVDtl ="insert into journalvoucher_dtl (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "	JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_CREDIT, JOURNAL_NARRATION ,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,"
			+ "	JOURNAL_VESSEL ,JOURNAL_SECTOR ,SUB_GROUP_CODE,SUB_ACCOUNT_CODE,journal_debitusd,journal_creditusd, sl_no,COMPANY,ref_no,port,port_sequence) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,(select from_port_id from voyage_port where voyage_id = ? and port_sequence = 1),'1')";

	public static String insertQuotationWeightsQuery =" insert into df_declare_container_weights(QUOTATION_NO,QPP_ID,SURCHARGE_ID,weight) values(?,?,?,?)  ";

	public static String updateHDR ="update df_declare_quotation set is_df_draft=? where quotation_no=? ";

	public static String getId = "select df_un_no from df_excess_jv_posted where customer = get_cust_short_account(?) and voyage = ? and df_quot = ?";

	public static String updateDFExcess = "update df_excess_jv_posted set bill_excess = ?,excess_amt = ?,surcharge_amt = ?,tot_excess_amt = ?,df_ex_quot_no = ? where df_un_no = ?  and customer = get_cust_short_account(?) and voyage = ? and df_quot = ?";
	
	public static String GET_PORT = " select PORT_CODE as id,PORT_NAME as text from PORT_MASTER where  PORT_STATUS = 'Y' order by PORT_CODE asc ";

	public static String INSERT_FILES = "insert into df_excess_rpt_files (df_voy,file_name,file_path) values (?,?,?) ";

	public static String Delete_FILES = "delete from df_excess_rpt_files where df_voy = ? and file_name like (?) ";



	public static String getFileList = " select file_name as fileName,quotation_no quotationNo from quotation_files where quotation_no= ? ";

	public static final String portPairQuerySeq_withSector = "select distinct port_iso_code id,port_iso_code text from  sector_port sp left join port_master pm on pm.port_code =sp.port_id where sp.sector_id =? order by port_iso_code asc";

	public static final String CHECK_DETAILS = " select case when count(*)>0 then true else false end from df_declare_quotation where customer=?  and df_service=? and  valid_from = to_timestamp(?,'dd/mm/yyyy') and valid_till = to_timestamp(?,'dd/mm/yyyy')  and active='Y' ";
	
	public static final String CHECK_DETAILS2 = " select case when count(*)>0 then true else false end from df_declare_quotation where customer=?  and df_service=? and valid_from = to_timestamp(?,'dd/mm/yyyy') and valid_till = to_timestamp(?,'dd/mm/yyyy')  and voyage =? and active='Y' ";

	public static final String CHECK_DETAILS3 = " select case when count(*)>0 then true else false end as count   from df_declare_quotation d  "
			+ " join df_decl_port_pair dqp on dqp.quotation_no = d.quotation_no "
			+ " where d.customer=? and dqp.pol=? and dqp.pod=? and "
			+ " d.df_service=? and d.voyage=?  and d.active='Y' and  d.valid_from = to_timestamp(?,'dd/mm/yyyy') and d.valid_till = to_timestamp(?,'dd/mm/yyyy')  ";

	public static final String CHECK_DETAILS1 = " select case when count(*)>0 then true else false end as count   from df_declare_quotation d  "
			+ " join df_decl_port_pair dqp on dqp.quotation_no = d.quotation_no "
			+ " where d.customer=? and dqp.poliso=? and dqp.podiso=? and "
			+ " d.df_service=?  and d.active='Y' and  d.valid_from = to_timestamp(?,'dd/mm/yyyy') and d.valid_till = to_timestamp(?,'dd/mm/yyyy')  ";

	public static final String CustomerList = "select distinct acct_head_code as id,MLO_SHORT_NAME || ' - ' || mlo_name as text,mlo_name  from df_declare_quotation dq left join mlo_master mm on mm.acct_head_code = dq.customer where null_or_empty(customer) = false and customer not like 'V%' order by mlo_name asc";

	public static final String SectorList = " select distinct sector_code as id,sector_code||'-'||sector_name as text,sector_name FROM df_declare_quotation dq  left join sector_master sm on sm.sector_code = dq.df_service order by sector_name";

	public static final String SupplierList = "select distinct acct_head_code as id,vendor_short_name || ' - ' || vendor_name as text,vendor_name  from df_declare_quotation dq left join vendor_master vm on vm.acct_head_code = dq.customer where null_or_empty(customer) = false and customer not like 'C%' order by vendor_name asc";


}
