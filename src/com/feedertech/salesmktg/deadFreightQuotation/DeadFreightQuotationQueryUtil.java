package com.feedertech.salesmktg.deadFreightQuotation;

public class DeadFreightQuotationQueryUtil {

	public static String MLO_MASTER = "SELECT MLO_NAME,MLO_SHORT_NAME,MLO_CODE,MLO_CREDIT_LIMIT FROM " + "MLO_MASTER where mlo_active='Y' ";

	public static String GET_VOYAGE = "Select * from voyage ";
	// public static String GETCODESTANDARDALL = "select * from (select distinct
	// a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,df_teus
	// dfTeus,rate dfRate,a.remarks,pol,a.customer,pod,case when
	// TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else
	// TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end validFrom,case when
	// TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else
	// TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill from df_quotation a,
	// df_QUOTATION_PORT_PAIR QPP where a.active='Y' AND
	// a.QUOTATION_NO=QPP.QUOTATION_NO order by a.created_dt desc) a limit 100
	// ";
	/*
	 * "select * from (select quotation_no quotationNo," +
	 * " from df_quotation  where df_quotation.active='Y' order by  created_dt desc) a "
	 * + " limit 100";
	 */
	/*
	 * "select * from (select " +
	 * "distinct a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,df_teus dfTeus,rate dfRate,a.remarks,pol,pod,"
	 * + "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom," +
	 * "TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill " +
	 * "from df_quotation a," +
	 * " df_QUOTATION_PORT_PAIR QPP where a.active='Y'  " +
	 * "AND a.QUOTATION_NO=QPP.QUOTATION_NO order by a.created_dt desc) a limit 100"
	 * ;
	 */

	public static String GETCODESTANDARDALL = "select * from (select distinct gh.invoice_no dfInvoiceNo,null_or_empty(ch1.creditnote_no,'-') cnNo,null_or_empty(dh1.debitnote_no,'-') dbNo,null_or_empty(ch2.creditnote_no,'-') cnNoExc,null_or_empty(dh2.debitnote_no,'-') dbNoExc,case when gh.bc_amount is null then 0 else gh.bc_amount end as dfInvoiceAmt,qi.gen_inv_no as excessInvoiceNo,case when gh2.bc_amount is null then 0 else gh2.bc_amount end as excessInvoiceAmt,qpp.hold_release as holdrelease,QPP.qpp_id,a.df_vessel vesselId,a.df_voyage voyage,to_char(a.df_sailing_date,'dd/mm/yyyy') sailingDate,"
			+ " case when a.option='1' then 'Multiple Port Pair' when a.option='2' then 'Round Trip' when a.option='3' then 'Legwise' end as option,df_service sectorName,a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,"
			+ " df_teus dfTeus,rate dfRate,a.remarks,a.df_start_pol pol,a.customer,   qpp.pod,case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end  validFrom, "
			+ "  case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill,case when a.customer like 'C%'then mlo_name else vendor_name end as customerCode,"
			+ " case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,to_char(a.created_dt,'dd/mm/yyyy') createdDate,old_df_quote refQuote  "
			+ " ,case when EXISTS (SELECT 1 FROM quotation_files qf WHERE qf.quotation_no = a.quotation_no) then 'Y' else 'N' end isFileAtta "
    	    + " ,COALESCE(avt.completion_date, 'Not Yet Completed') AS completionDate, coalesce(bill_excess::int,0) dfExcTeus  "
			+ " from df_quotation a"
			+ " join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=a.quotation_no   left join mlo_master mlo on mlo.acct_head_code=a.customer left join vendor_master vm on vm.acct_head_code = a.customer  "
			+ " left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no  not in(select qiv.gen_inv_no from quoteandinv qiv ) )  gh on gh.inv_quotation =a.quotation_no "
			+ " left join quoteandinv qi on qi.quote_no= a.quotation_no  left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no "
			+ " left join creditnote_hdr ch1 on ch1.creditnote_invoice_no = gh.invoice_no left join debitnote_hdr dh1 on dh1.debitnote_invoice_no = gh.invoice_no left join creditnote_hdr ch2 on ch2.creditnote_invoice_no = qi.gen_inv_no left join debitnote_hdr dh2 on  dh2.debitnote_invoice_no = qi.gen_inv_no "
			+ " LEFT JOIN actual_voyage_time avt ON avt.voyage_no = a.df_voyage "
			+ " left join df_excess_jv_posted dejp on dejp.df_quot = a.quotation_no and null_or_empty(df_inv_number) = false  "
			+ " where a.active='Y'   AND a.QUOTATION_NO=QPP.QUOTATION_NO   order by a.created_dt desc) a "
			+ " limit 1000";

	public static final String GETCODESTANDARDALL_SIN =  "select * from (select distinct gh.invoice_no dfInvoiceNo,null_or_empty(ch1.creditnote_no,'-') cnNo,null_or_empty(dh1.debitnote_no,'-') dbNo,null_or_empty(ch2.creditnote_no,'-') cnNoExc,null_or_empty(dh2.debitnote_no,'-') dbNoExc,case when gh.bc_amount is null then 0 else gh.bc_amount end as dfInvoiceAmt,qi.gen_inv_no as excessInvoiceNo,case when gh2.bc_amount is null then 0 else gh2.bc_amount end as excessInvoiceAmt,qpp.hold_release as holdrelease,QPP.qpp_id,a.df_vessel vesselId,a.df_voyage voyage,to_char(a.df_sailing_date,'dd/mm/yyyy') sailingDate,"
			+ " case when a.option='1' then 'Multiple Port Pair' when a.option='2' then 'Round Trip' when a.option='3' then 'Legwise' end as option,df_service sectorName,a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,"
			+ " df_teus dfTeus,rate dfRate,a.remarks,a.df_start_pol pol,a.customer,   qpp.pod,case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end  validFrom, "
			+ "  case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill,case when a.customer like 'C%'then mlo_name else vendor_name end as customerCode,"
			+ " case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,to_char(a.created_dt,'dd/mm/yyyy') createdDate,old_df_quote refQuote  "
			+ " ,case when EXISTS (SELECT 1 FROM quotation_files qf WHERE qf.quotation_no = a.quotation_no) then 'Y' else 'N' end isFileAtta "
			+ " ,COALESCE(avt.completion_date, 'Not Yet Completed') AS completionDate, coalesce(bill_excess::int,0) dfExcTeus  "
			+ " from df_quotation a"
			+ " join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=a.quotation_no   left join mlo_master mlo on mlo.acct_head_code=a.customer left join vendor_master vm on vm.acct_head_code = a.customer  "
			+ " left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no  not in(select qiv.gen_inv_no from quoteandinv qiv ) )  gh on gh.inv_quotation =a.quotation_no "
			+ " left join quoteandinv qi on qi.quote_no= a.quotation_no  left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no "
			+ " left join creditnote_hdr ch1 on ch1.creditnote_invoice_no = gh.invoice_no left join debitnote_hdr dh1 on dh1.debitnote_invoice_no = gh.invoice_no left join creditnote_hdr ch2 on ch2.creditnote_invoice_no = qi.gen_inv_no left join debitnote_hdr dh2 on  dh2.debitnote_invoice_no = qi.gen_inv_no "
			+ " LEFT JOIN actual_voyage_time avt ON avt.voyage_no = a.df_voyage "
			+ " left join df_excess_jv_posted dejp on dejp.df_quot = a.quotation_no and null_or_empty(df_inv_number) = false "
			+ " where a.active='Y'   AND a.QUOTATION_NO=QPP.QUOTATION_NO and  a.df_service in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX')  order by a.created_dt desc) a "
			+ " limit 1000";

	public static String GET_QUOTATION = "select * from (select " + "distinct a.quotation_no quotationNo,a.created_dt createDate,"
			+ "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom," + "TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill " + "from df_quotation a,"
			+ " df_QUOTATION_PORT_PAIR QPP where a.active='Y'   " + "AND a.QUOTATION_NO=QPP.QUOTATION_NO order by a.created_dt desc) a";

	public static String GET_CURRENCY = "select CURRENCY_CODE,NVL(Value,0.0) Value From CURRENCY_MASTER C LEFT JOIN ("
			+ " select distinct A.Value ,A.created_dt,A.Currency from EXCHANGE_RATE_TABLE A Inner join( "
			+ " select max(created_dt) created_dt,Currency from EXCHANGE_RATE_TABLE group by Currency) B "
			+ " on A.created_dt=B.created_dt and A.Currency=B.Currency) E on C.CURRENCY_CODE=E.CURRENCY";

	public static String GET_PAYER = "select distinct shipper_id,mlo_name from " + "quotation,mlo_master where shipper_id = mlo_code order by mlo_name";

	public static String getMLOName = " SELECT DISTINCT MM.MLO_Name," + "MM.MLO_CODE,MMD.PAYER_ID, MMPN.MLO_NAME as payer,shrt.MLO_SHORT_NAME "
			+ "from MLO_MASTER MM, MLO_MASTER_DTL MMD, MLO_MASTER MMPN,mlo_master shrt "
			+ "where MMD.PAYER_ID=MMPN.MLO_CODE and MM.MLO_CODE=MMD.MLO_CODE and shrt.mlo_code=mmd.PAYER_ID ";

	public static String ports = "select port_code from port_master where " + "upper(port_status)='Y'";

	public static String portPairQuery = " select distinct port_id from sector_port " + "where sector_id in ";

	/*
	 * public static String containerQuery = " select container_type_id," +
	 * " container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45') order by container_type_id "
	 * ;
	 */

	public static String containerQuery = " select container_type_id,container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45') " + " union "
			+ " select distinct 99 as container_type_id,'Weight' as container_type from container_type order by container_type_id ";

	public static String getSurcharge = " select sur_code,sur_name " + " from surcharge_master  order by TRID ";

	public static String quotationNoQuery = "SELECT CASE WHEN MAX(Quotation_no) IS NULL THEN 'DF1001'  ELSE  'DF' ||    (max(to_number(substr(quotation_no,3),'999999999999'))+1) END As Quotation FROM df_quotation ";

	public static String insertQuotationQuery = "insert into df_quotation(quotation_no,df_amount,df_teus,rate,remarks,created_by,created_dt,active,slot_operator,customer,dftype,baf,bafDetails,type,option,dfweight,mt_rate,mt_teus,df_payer_code "
			+ ",currency,auto_invoice,df_service,df_vessel,df_voyage,df_sailing_date,df_start_pol,old_df_quote,is_df_draft,ptr_teus,approved_by,approved_dt,df_end_pod,spl_quote) "
			+ "values(?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,now(),?,?)";

	public static String updateQuotationQuery = "update df_quotation set df_amount=?,df_teus=?,rate=?,remarks=?,active='Y',modified_by=?,modified_dt=now(),slot_operator=?,customer=? ,dftype=? ,baf=? ,bafDetails=?,type = ?,option=?,dfweight=?,mt_rate =?,mt_teus =?,df_payer_code=?,currency=?,auto_invoice=?,df_service=?,df_vessel=?,df_voyage=?,df_sailing_date=to_timestamp(?,'dd/mm/yyyy'),df_start_pol=?,is_df_draft=?,ptr_teus=?,df_end_pod=?,spl_quote=?  where quotation_no=?";
	public static String findSurchargeCode = "select sur_code from surcharge_master where sur_name=upper(?)";

	public static String findcontainerId = " select container_type_id," + " container_type from container_type where  container_type=upper(?) ";

	public static String insertQuotationChargesQuery = " insert into DF_QUOT_CONTAINER_CHARGES (QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String insertQuotationWeightsQuery = " insert into DF_QUOT_CONTAINER_Weights(QUOTATION_NO,QPP_ID,SURCHARGE_ID,weight) values(?,?,?,?)  ";

	public static String GET_CHARGES_SUR = "  select QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40 from (select  QUOTATION_NO,QPP_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40" + " from DF_QUOT_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE QUOTATION_NO=?  and QPP_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a ";

	public static String GET_Weights_SUR = " select QUOTATION_NO,QPP_ID, SURCHARGE_ID,sur_name,weight from "
			+ " (select  QUOTATION_NO,QPP_ID, SURCHARGE_ID,SURCHARGE_ID as sur_name,weight " + " from df_quot_container_weights qc  WHERE  QUOTATION_NO=?  and QPP_ID=?) a ";

//	public static String insertQuotationPortPair = " insert into " + " df_quotation_port_pair(qpp_id,QUOTATION_NO," + " pol,pod,sector,"
//            + " valid_from,valid_till,remarks,hold_release,hold_by, hold_date,df_rate_tue ) values	(?,?,?,?,?," + " to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,to_date(?,'dd/mm/yyyy'),?) ";
	
	public static String insertQuotationPortPairHold = "INSERT INTO df_quotation_port_pair (qpp_id, QUOTATION_NO, pol, pod, sector, valid_from, valid_till, remarks, hold_release, hold_by, hold_date, released_by, released_date, df_rate_tue) "
			+ "VALUES (?, ?, ?, ?, ?, TO_DATE(?, 'DD/MM/YYYY'), TO_DATE(?, 'DD/MM/YYYY'), ?, ?, ?, to_timestamp(?,'dd/mm/yyyy HH24:mi:ss'), null, null, ?)";
	
	public static String insertQuotationPortPairRelease = "INSERT INTO df_quotation_port_pair (qpp_id, QUOTATION_NO, pol, pod, sector, valid_from, valid_till, remarks, hold_release, hold_by, hold_date, released_by, released_date, df_rate_tue) "
			+ "VALUES (?, ?, ?, ?, ?, TO_DATE(?, 'DD/MM/YYYY'), TO_DATE(?, 'DD/MM/YYYY'), ?, ?, null, null, ?,to_timestamp(?,'dd/mm/yyyy HH24:mi:ss'), ?)";

	public static String fetchQuotHeader = "" + "select quotation_no,df_amount,df_teus,mt_teus,ptr_teus,mt_rate,rate,remarks,slot_operator,currency, "
			+ "(select mlo_short_name from mlo_master m where m.acct_head_code = df_quotation.slot_operator), "
			+ "case when type = '1' then(select vendor_short_name as customerName from vendor_master m where m.acct_head_code = df_quotation.customer) "
			+ "when type = '2' then (select mlo_short_name as customerName from mlo_master m where m.acct_head_code = df_quotation.customer) else '' "
			+ "end customerName, customer, dftype, baf, bafDetails,type,option,dfweight,df_payer_code,p.payer_name,case when auto_invoice is null then false else auto_invoice "
			+ "end as auto_invoice ,df_service service,df_vessel,df_voyage,to_char(df_sailing_date,'dd/mm/yyyy') df_sailing_date,df_start_pol,is_df_draft isDraft,df_end_pod,case when spl_quote = 'Y' then true else false end as splquote  "
			+ "from df_quotation " + "left outer join payer_master p on p.payer_code=df_quotation.df_payer_code " + " where QUOTATION_NO=?";

	public static String fetchPortPairView = " select a.qpp_id, a.pod,a.pol,to_char(a.valid_from,'dd/mm/yyyy') validfrom, " + "to_char(a.valid_till,'dd/mm/yyyy') validtill,"
			+ "SIMPortName(a.pol) as loading, " + " SIMPortName(a.pod) as departure,sector,active,a.teus,"
			+ "a.weight,a.per_teu_empty,a.per_teu_laden,a.remarks,a.ex_vol, a.hold_release as holdrelease,coalesce(hold_by,'') hold_by,coalesce(to_char(hold_date,'dd/mm/yyyy'),'') hold_date,df_rate_tue dftues from df_quotation_port_pair a where " + "a.QUOTATION_NO = ?  order by a.qpp_id";

	public static String quotationChargesQuery = "  select chargekey,sum(value) value from (select qc.QPP_ID || '$$' ||sm.sur_name || '$$' || "
			+ " ct.CONTAINER_TYPE_ID as chargekey,nvl(qc.rate,0) value" + " from df_quotation_charges qc, container_type ct, " + " surcharge_master sm WHERE QUOTATION_NO=? "
			+ " and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a group by chargekey";

	public static String editquotationChargesQuery = "select chargekey, value from (select qc.QPP_ID || '$$' || sm.sur_name || '$$' ||  ct.CONTAINER_TYPE_ID  as chargekey,nvl(qc.rate,0) value from df_quotation_charges qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.QPP_ID=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE) a ";

	public static String existsurcharge = "select count(*) " + "  from (select sur_code,sur_name "
			+ "   from df_quotation_charges qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and sur_code=? and  qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  ) a ";

	public static String editquotationChargQuery = "select sur_code,sur_name " + "  from (select sur_code,sur_name "
			+ "   from QUOTATION_CHARGES qc, container_type ct,  surcharge_master sm WHERE QUOTATION_NO=? and qc.CONTAINER_TYPE_ID = ct.CONTAINER_TYPE_ID and qc.SURCHARGE_ID  =sm.SUR_CODE  and DEFAULT_VALUE='N' ) a ";

	public static String getSurcharge_Defalut = " select sur_code,sur_name " + " from surcharge_master where active='Y' and DEFAULT_VALUE='Y' order by TRID ";

	public static String getSurcharge_NDefalut = " select sur_code,sur_name " + " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String deleteCharges = " delete from DF_QUOT_CONTAINER_CHARGES " + " where QUOTATION_NO=? ";

	public static String deleteWeights = " delete from DF_QUOT_CONTAINER_WEIGHTS " + " where QUOTATION_NO=? ";

	public static String deletePortPair = " delete from df_quotation_port_pair where QUOTATION_NO = ? ";

	public static String deleteQuotation = "update df_quotation set active='N'" + " where QUOTATION_NO = ? ";

	public static String getSlotOpertor = "select acct_head_code, mlo_short_name from mlo_master where mlo_active = 'Y' and slot_type = 'Y' order by mlo_short_name";

	public static String getCustomer = "select acct_head_code, mlo_short_name from mlo_master where mlo_active = 'Y' order by mlo_short_name";

	public static String getSupplier = "select acct_head_code, vendor_short_name mlo_short_name from vendor_master where vendor_active = 'Y' and null_or_empty(vendor_short_name) = false order by vendor_short_name";

	public static String INSERT_FILES = "insert into quotation_files(quotation_no,file_name,file_path) values(?,?,?)";

	public static String delete_FILES = "delete from quotation_files where quotation_no=? and file_name not in (?)";

	public static final String list1 = "select  file_name as fileName,file_path as filePath from quotation_files where quotation_no=?";

	public static final String polandpodq = "select port_code as id,port_code as text from port_master where port_status ='Y' order by port_name asc";

	public static final String CUSTOMER_LIST_ACCT = "select acct_head_code as id,MLO_SHORT_NAME || ' - ' || mlo_name as text  from mlo_master order by mlo_name asc";

	public static String payer_bycustomer_accthead = "select distinct payer_id as id,payer_short_name||' - '||payer_name as text from mlo_master_dtl md join mlo_master m using(mlo_code)  join   payer_master pm on pm.payer_code=md.payer_id where m.acct_head_code in('?') order by payer_short_name||' - '||payer_name";

	public static String updatePop_Up_hold="update df_quotation_port_pair set hold_release=true, hold_by=?, hold_date=now(),released_by=null,released_date=null where quotation_no=? and qpp_id=?";
	
	public static String updatePop_Up_release="update df_quotation_port_pair set hold_release=false, hold_by=null, hold_date=null,released_by=?,released_date=now() where quotation_no=? and qpp_id=?";
	
	public static String get_holded_user = "select coalesce(hold_by,'') as hold_by from df_quotation_port_pair where quotation_no = ? and qpp_id = ?";
	
	public static String get_is_quotation_holded = "select total != 0 from (select count(*) as total from (select hold_by from df_quotation_port_pair where quotation_no = ? and null_or_empty(hold_by) = false) as hold_users) as no_of_hold_users";

	public static String hold_release_information = "select hold_by, to_char(hold_date,'dd/mm/yyyy hh24:mi') hold_date, released_by, to_char(released_date,'dd/mm/yyyy hh24:mi') released_date from df_quotation_port_pair where quotation_no = ?";

	public static String get_files_count = "select  count(*) as count from quotation_files where quotation_no=?";

	public static String DELETE_FILES = "delete from quotation_files where quotation_no=?";

	public static String updateProvision = "update df_declare_quotation set is_df_draft = 'N',approved_by = ?,approved_dt = now() where quotation_no = ?";

	//public static final String CHECK_DETAILS = "select case when count(*)>0 then true else false end from df_quotation where active='Y' and remarks=?::character varying and rate=?::character varying and df_teus=?::character varying and mt_rate=?::character varying and mt_teus=?::character varying and dfweight=?::character varying and df_amount= ?::numeric and slot_operator=?::character varying and customer=?::character varying and dftype=?::character varying and baf=?::character varying and bafDetails=?::character varying and option=?::character varying and df_payer_code=? and df_service=?::character varying and df_vessel=?::character varying and df_voyage=?::character varying ";
	
	
	public static final String CHECK_DETAILS = "select case when count(*)>0 then true else false end from df_quotation where customer=?::character varying and df_voyage=?::character varying and active='Y' ";
	
	public static final String CHECK_DETAILS_SPL = "select case when count(*)>0 then true else false end from df_quotation where customer=?::character varying and df_voyage=?::character varying and spl_quote = 'Y' and active='Y' ";

	public static final String CHECK_DETAILS1 = "select case when count(*)>0 then true else false end as count   from df_quotation d  "
			+ " join df_quotation_port_pair dqp on dqp.quotation_no = d.quotation_no "
			+ " where d.customer=?::character varying and d.df_voyage=?::character varying and dqp.pol=?::character varying and dqp.pod=?::character varying and dqp.sector=?::character varying   and d.active='Y' ";
	
	public static final String getSailDate = "select null_or_empty(to_char (get_sailing_date(?,?,?),'dd/mm/yyyy hh24:mi'), to_char((eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min)), 'dd/mm/yyyy hh24:mi')) as sailingDate from voyage a join voyage_port b on  a.voyage_id = b.voyage_id where a.voyage_id = ? and b.from_port_id = ? order by port_sequence limit 1";

	public static final String checkDate = "with a as ( "
			+ " SELECT COUNT(*) count FROM voyage WHERE voyage_id = ? AND DATE(to_timestamp(?,'dd/mm/yyyy')) BETWEEN DATE(sch_start_date) AND DATE(sch_end_date)) "
			+ " select case when a.count > 0 then a.count else (select count(*) from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ? and to_char(to_date(?,'dd/mm/yyyy'),'dd/mm/yyyy') = to_char(vessel_sailed,'dd/mm/yyyy')) end as count from a"; 
		
//			"SELECT COUNT(*) FROM voyage WHERE voyage_id = ? AND DATE(to_timestamp(?,'dd/mm/yyyy')) BETWEEN DATE(sch_start_date) AND DATE(sch_end_date)";

	public static final String portPairQuerySeq = "select distinct port_sequence||'-'||from_port_id as pol,port_sequence from voyage_port where voyage_id in (?) order by port_sequence asc";

	public static final String portPairQuerySeq_withSector = "select distinct sl_no||'-'||port_id as pol,sl_no from sector_port sp where sector_id = ? order by sl_no asc";

	public static final String deletefiles = "delete from quotation_files where quotation_no = ? and file_name = ?";

	public static final String Check_Voyage = "select count(*) from voyage where voyage_id = ? and sector_id = ?";

	public static final String get_sector_based_on_voyage = "select coalesce(sm.sector_code||'~'||sm.sector_name,'') as sector from voyage v left join sector_master sm on sm.sector_code = v.sector_id where v.voyage_id = ?";

	public static final String insertQuotationQueryDraft = "insert into df_quotation(quotation_no,df_amount,df_teus,rate,remarks,draft_created_by,draft_created_dt,active,slot_operator,customer,dftype,baf,bafDetails,type,option,dfweight,mt_rate,mt_teus,df_payer_code "
			+ ",currency,auto_invoice,df_service,df_vessel,df_voyage,df_sailing_date,df_start_pol,old_df_quote,is_df_draft,ptr_teus,created_by,created_dt,df_end_pod,spl_quote) "
			+ "values(?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,now(),?,?)";

	public static final String approveQuotationQuery = "update df_quotation set df_amount=?,df_teus=?,rate=?,remarks=?,active='Y',modified_by=?,modified_dt=now(),slot_operator=?,customer=? ,dftype=? ,baf=? ,bafDetails=?,type = ?,option=?,dfweight=?, "
			+ "mt_rate =?,mt_teus =?,df_payer_code=?,currency=?,auto_invoice=?,df_service=?,df_vessel=?,df_voyage=?,df_sailing_date=to_timestamp(?,'dd/mm/yyyy'),df_start_pol=?,is_df_draft=?,ptr_teus=?, "
			+ "approved_by=?,approved_dt=now(),df_end_pod=?,spl_quote=? where quotation_no=?";

	public static final String getDfVoyageList = "select distinct df_voyage as id,df_voyage as text from df_quotation dq where null_or_empty(df_voyage) = false order by df_voyage asc";

	public static final String getFileList = "select file_name as filename from quotation_files where quotation_no = ? ";

	public static String insertQuotationPortPair(int qppId, String quotationNo, String pol, String pod,
			String sector, String validfrom, String validtill, String remarks, Object holdrelease, String holdby,
			String holddate, String dfratetue) {
		// TODO Auto-generated method stub
		if (holddate != null && holddate != "null") {
		return " insert into " + " df_quotation_port_pair(qpp_id,QUOTATION_NO," + " pol,pod,sector,"
	            + " valid_from,valid_till,remarks,hold_release,hold_by, hold_date,df_rate_tue ) values	("+qppId+",'"+quotationNo+"','"+pol+"','"+pod+"','"+sector+"',to_date('"+validfrom+"','dd/mm/yyyy'),to_date('"+validtill+"','dd/mm/yyyy'),'"+remarks+"',"+holdrelease+",'"+holdby+"',to_date('"+holddate+"','dd/mm/yyyy'),'"+dfratetue+"') ";
		}else {
			return " insert into df_quotation_port_pair(qpp_id,QUOTATION_NO, pol,pod,sector,"
		            + " valid_from,valid_till,remarks,hold_release,df_rate_tue ) values	("+qppId+",'"+quotationNo+"','"+pol+"','"+pod+"','"+sector+"',to_date('"+validfrom+"','dd/mm/yyyy'),to_date('"+validtill+"','dd/mm/yyyy'),'"+remarks+"',"+holdrelease+",'"+dfratetue+"') ";
		}
	}

	// public static String payer_bycustomer_accthead = "select distinct
	// payer_id as id,payer_short_name||' - '||payer_name as text from
	// mlo_master_dtl md join mlo_master m using(mlo_code) join payer_master pm
	// on pm.payer_code=md.payer_id where m.mlo_code in(?) order by
	// payer_short_name||' - '||payer_name";
	/*
	 * public static final String
	 * save_pol="insert into df_polquot(pol_id,quotation_no) values(?,?)";
	 * 
	 * public static final String
	 * save_pod="insert into df_podquot(pod_id,quotation_no) values(?,?)";
	 */

	/*
	 * public static String get_pol =
	 * "Select pol_id pol from df_polquot where quotation_no=?";
	 * 
	 * public static String get_pod =
	 * "Select pod_id pod from df_podquot where quotation_no=?";
	 */

	/*
	 * public static String delete_pol =
	 * "delete from df_polquot where quotation_no=?";
	 * 
	 * public static String delete_pod =
	 * "delete from df_podquot where quotation_no=?";
	 */

}
