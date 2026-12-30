package com.feedertech.finance.invoice.storageinvoice;

public class StorageInvoiceQueryUtil {

	public static final String GET_LIST = "select  storage_invoice_no invoice,rotation_no rotation, line_code linecode, container_no,check_digit,full_container," + 
			"			case when charge_no='511' then '511 - Storage Charges'" + 
			"			     when charge_no='515' then '515 - Reefer Monitoring Charges'" + 
			"			     else charge_no end as charge_no," + 
			"			     CASE " + 
			"			WHEN substring(container_type::text, 0, 2) = '2'::text THEN '20'::text " + 
			"			WHEN substring(container_type::text, 0, 2) = '4'::text THEN '40'::text " + 
			"			WHEN substring(container_type::text, 0, 2) = '9'::text THEN '45'::text " + 
			"			WHEN substring(container_type::text, 0, 2) = 'L'::text THEN '45'::text " + 
			"			ELSE container_type::text END AS container_type,con_category,con_status," + 
			"			qty,rate,net_amount,total_amount,con_detail condetail,days,from_date fromdt,to_date todt,coalesce(GET_EMPNAME(created_by),'') uploadePic, " + 
			"			to_char(coalesce(created_dt),'dd/MM/YYYY') uploadedDt,created_dt as createdDt " + 
			"			from storage_invoice_tdl where 1=1  " + 
			"			order by createdDt desc,container_no ";
 
	public static String save="insert into misc_invoice_request (reference_no,size,container_no,cust_code,pol,pod,pot,load_rotation,  "
      +"disc_rotation,imco,unno,oog,temp,activity_type,pic,customer,created_dt) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
	public static String check_Customer="";
	public static String get_Container_Validation="with a as(select count(CONCAT(container_no,check_digit))  from trans_discharge_load where  (CONCAT(container_no,check_digit))= ?  and  rotation_number=? ) select case when count=0 then 'NOTVALID' else 'VALID' end as chk from a";
	public static String get_Container_Duplication="with a as (select count(*) from misc_invoice_request where container_no=? and disc_rotation = ? and cust_code = ?)select case when count=0 then 'VALID' else 'NOTVALID' end as chk from a";

	public static final String GENERATE_CODE ="SELECT CASE WHEN MAX(reference_no) IS NULL  THEN 'PAPHOSMISC00001' ELSE rpad(MAX(reference_no),10,'PAPHOSMISC')|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(reference_no),11)) as int)+1  as text),5,'0') END as reference_no FROM misc_invoice_request";
	public static final String Delete = "delete from misc_invoice_request where reference_no=?";;
	public static final String Delete_file = "delete from misc_mail_upload_files where reference_no=?";
	
	public static final String CHECK_ACTIVITYTYPE_COUNT_20 = " select count(*) from misc_invoice_request where reference_no = ?"
			+ " and activity_type = ? and size = ? ";
	
	public static final String CHECK_ACTIVITYTYPE_COUNT_40 = " select count(*) from misc_invoice_request where reference_no = ?"
			+ " and activity_type = ? and size = ? ";
	
	public static String deletefileupload = " delete from misc_mail_upload_files where reference_no = ?  ";
	
	public static String INSERT_FILES="insert into misc_mail_upload_files(reference_no,file_name,file_path) values(?,?,?)";

	public static String GET_REFERENCE_NO_LIST = "SELECT distinct reference_no as id, reference_no as text  from misc_invoice_request ";
	public static String GET_ACTIVITY_TYPE_LIST = "select activity_code as id, activity_name as text from misc_activity_type ";
	
	public static String Check_valid_file_name = "select count(*) from misc_mail_upload_files where reference_no = ? and file_name = ? ";
	public static String GET_ACTIVITY_NAME = "select activity_name from misc_activity_type where activity_code = ? ";
	public static String GET_CUSTOMER_NAME = "select mlo_name from mlo_master where mlo_short_name = ? ";
	
	public static String EXCEL_LIST = "select reference_no as refernceNo, size as size, container_no as containerNo, cust_code as customerCode, customer as customer, "
			+ "pol as pol, pod as pod, pot as pot, coalesce(imco,'') as imco, coalesce(unno,'') as unno, coalesce(oog,'') as oog, coalesce(temp,'') as temp, activity_type as activity_type, "
			+ " (select activity_name from misc_activity_type where activity_code = misc_invoice_request.activity_type ) as activityName,  "
			+ "to_char(created_dt,'dd/mm/yyyy') as date, disc_rotation as disc_rotation, pic as pic, load_rotation as load_rotation from misc_invoice_request "
			+ "where ";
			//+ "to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy') and cust_code = ?  order by reference_no, container_no, created_dt ";
			//+ "where created_dt between to_date(?, 'yyyy/mm/dd') and to_date(?, 'yyyy/mm/dd') and cust_code = ? order by reference_no, container_no, created_dt "; 
    public static String GET_MLO_CODE = "SELECT mlo_code FROM MLO_MASTER WHERE mlo_short_name = ? ";
	
    public static String EXCEL_OUTBOUND_CARRIER_LIST_ALL = "select GET_COMPANY_NAME(bktdl.mlo) as customer,bktdl.container_no as containerNo,bktdl.rotation_number as disc_rotation,bktdl.size_type as size, "
    		+ "su.discharge_dt as dischargeDt,bktdl.origin_port as pol, bktdl.distination_port as pod, bktdl.pot1 as pot1 ,string_agg(distinct bktdl.curr_rotation, ','), "
    		+ "count(distinct bktdl.curr_rotation) as noOfOutBount, tdl.curr_rotation as load_rotation from bk.trans_discharge_load bktdl "
    		+ "inner join trans_discharge_load tdl on tdl.container_no = bktdl.container_no and tdl.rotation_number= bktdl.rotation_number "
    		+ "inner join stack_usage su on tdl.stack_usage_id = su.stack_usage_id "
    		+ "where bktdl.created_dt between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy') and bktdl.mlo=? and bktdl.reversed is null and "
    		+ "bktdl.curr_rotation is not null and bktdl.curr_rotation <> '' group by bktdl.mlo,bktdl.container_no,bktdl.rotation_number, "
    		+ "bktdl.size_type,bktdl.origin_port,bktdl.distination_port,bktdl.pot1,tdl.curr_rotation,su.discharge_dt order by bktdl.container_no ";

    public static String EXCEL_OUTBOUND_CARRIER_LIST_DATE = "select GET_COMPANY_NAME(bktdl.mlo) as customer,bktdl.container_no as containerNo,bktdl.rotation_number as disc_rotation,bktdl.size_type as size, "
    		+ "su.discharge_dt as dischargeDt,bktdl.origin_port as pol, bktdl.distination_port as pod, bktdl.pot1 as pot1 ,string_agg(distinct bktdl.curr_rotation, ','), "
    		+ "count(distinct bktdl.curr_rotation) as noOfOutBount, tdl.curr_rotation as load_rotation from bk.trans_discharge_load bktdl "
    		+ "inner join trans_discharge_load tdl on tdl.container_no = bktdl.container_no and tdl.rotation_number= bktdl.rotation_number "
    		+ "inner join stack_usage su on tdl.stack_usage_id = su.stack_usage_id "
    		+ "where bktdl.created_dt between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy') and bktdl.reversed is null and "
    		+ "bktdl.curr_rotation is not null and bktdl.curr_rotation <> '' group by bktdl.mlo,bktdl.container_no,bktdl.rotation_number, "
    		+ "bktdl.size_type,bktdl.origin_port,bktdl.distination_port,bktdl.pot1,tdl.curr_rotation,su.discharge_dt order by bktdl.container_no ";

    public static String EXCEL_OUTBOUND_CARRIER_LIST_CUSTOMER = "select GET_COMPANY_NAME(bktdl.mlo) as customer,bktdl.container_no as containerNo,bktdl.rotation_number as disc_rotation,bktdl.size_type as size, "
    		+ "su.discharge_dt as dischargeDt,bktdl.origin_port as pol, bktdl.distination_port as pod, bktdl.pot1 as pot1 ,string_agg(distinct bktdl.curr_rotation, ','), "
    		+ "count(distinct bktdl.curr_rotation) as noOfOutBount, tdl.curr_rotation as load_rotation from bk.trans_discharge_load bktdl "
    		+ "inner join trans_discharge_load tdl on tdl.container_no = bktdl.container_no and tdl.rotation_number= bktdl.rotation_number "
    		+ "inner join stack_usage su on tdl.stack_usage_id = su.stack_usage_id "
    		+ "where  bktdl.mlo=? and bktdl.reversed is null and "
    		+ "bktdl.curr_rotation is not null and bktdl.curr_rotation <> '' group by bktdl.mlo,bktdl.container_no,bktdl.rotation_number, "
    		+ "bktdl.size_type,bktdl.origin_port,bktdl.distination_port,bktdl.pot1,tdl.curr_rotation,su.discharge_dt order by bktdl.container_no ";
    
    
   
    
    public static String INSERT_PDF_FILE = "insert into storage_invoice_tdl(storage_invoice_no , rotation_no , line_code , full_container, container_no , check_digit,charge_no, container_type, con_category, con_status,"
    		+ "qty, rate, net_amount, total_amount, con_detail, days, from_date, to_date, created_by, created_dt) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, now())";
	public static String GET_DUPLICATE_INVOICE = "SELECT COUNT(*) from storage_invoice_tdl where storage_invoice_no = ? and rotation_no = ? and container_no = ? and line_code  =? ";
	public static String GET_PORT_INVOICE = 
			 "C as("
			+ "select A.port_invoice_no as port_invoice_no, A.container_no as missingContainer,A.rotation_no, A.charge_details, A.check_digit, "
			+ "A.size_type, A.iso_code, A.designation, A.CASE as isMissing, "
			+ "B.container_no as excessContainer,B.rotation_number, B.tdlCheckDigit, B.tdlSizeType, "
			+ "B.tdlIsoCode, B.tdlDesignation, B.CASE  as isExcess from  A "
			+ "left join B on B.container_no = A.container_no "
			+ "UNION"
			+ " select A.port_invoice_no as port_invoice_no, A.container_no as missingContainer,A.rotation_no, A.charge_details, A.check_digit, "
			+ "A.size_type, A.iso_code, A.designation, A.CASE as isMissing, "
			+ "B.container_no as excessContainer,B.rotation_number, B.tdlCheckDigit, B.tdlSizeType, "
			+ "B.tdlIsoCode, B.tdlDesignation, B.CASE as isExcess from B "
			+ "left join A on B.container_no = A.container_no) "
			+ "select C.port_invoice_no as port_invoice_no, C.missingContainer as misContainerNo, C.rotation_no as misRotationNo, "
			+ "C.charge_details as misChargeDetails, C.check_digit as misCheckDigit, "
			+ "C.size_type as misSizeType, C.iso_code as misIsoCode, C.designation as misDesignation, "
			+ "C.isMissing as isMissing, C.excessContainer excContainerNo, C.rotation_number as excRotationNo, "
			+ "C.tdlCheckDigit as excCheckDigit, "
			+ "C.tdlSizeType as excSizeType, C.tdlIsoCode as excIsoCode, C.tdlDesignation as excDesignation, "
			+ "C.isExcess as isExcess from C ";

	
	//STORAGEINVOICE start//
	
	/*public final static String GET_TGX_TDL_STK_CM = "with tdl as (select rotation_number,line_code,simcompanyname(mlo),origin_port pol,port_code_dis pod,container_no||check_digit as tdlcontainer_no,agent_voyage_number from trans_discharge_load  where   null_or_empty(rotation_number)=false and shipment_term='TBL' and line_code='TGX'),   cm as (select  rotation, activity_type, container_no,substring(line,1,3) line from container_moves where line like 'TGX%' and created_date  ::date >=(now()-interval '700 day')::date ) " + 
			"					select *,case when null_or_empty(container_no)=true  then 'Container Move not found!' else 'Container Move available!' end remarks  from cm left join  tdl on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no and tdl.line_code=cm.line)   order by  cm.rotation,cm.container_no";
*/

	public final static String GET_STORAGE_INVOICE_ONLY_detail = "with cm as (select substring(line,1,3) line  ,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '700 day')::date ),  " + 
			"									tdl as (select storage_invoice_no,rotation_no,sit.container_no||sit.check_digit as invoicecontainer,sit.line_code, td.container_no || td.check_digit as tdlcontainer,  " + 
			"									CASE  WHEN substring(container_type::text, 0, 2) = '2'::text THEN '20'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text THEN '40'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text THEN '45'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text THEN '45'::text 	ELSE container_type::text END AS container_type,  " + 
			"									SIMCOMPANYNAME(mlo) as mlo,  " + 
			"									case when charge_no='511' then '511 - Storage Charges' 	when charge_no='515' then '515 - Reefer Monitoring Charges' 	else charge_no end as invoicetype,  " + 
			"									CASE  WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='515' THEN '155'::text  " +
			"									WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='511' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='511' THEN '24'::text " +
			"									WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='T/S' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='T/S' THEN '24'::text  " + 
			"									WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='IMP' THEN '82'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='IMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '164'::text  " + 
			"									WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='EXP' THEN '31'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '62'::text  " + 
			"									" + 
			"			  " + 
			"									ELSE container_type::text END AS dpwtariff,  " + 
			"									case when (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end) > 0 then (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end)" + 
			"									 when (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) > 0 then (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) else 0 end as noofdays,  " + 
			"										    " + 
			"									case when con_category='MT' then 'MT' when con_category like '%T%' then 'FULL' else 'U' end cntrtype  " + 
			"									from  storage_invoice_tdl sit  " + 
			"									join trans_discharge_load  td on td.curr_rotation=sit.rotation_no and td.line_code=sit.line_code and td.container_no = sit.container_no),  " + 
			"									result  as(select (dpwtariff::int * noofdays) as totaltariff,* from tdl)  " + 
			"								select *  from result where (invoicecontainer, rotation_no, line_code) not in(select container_no,rotation,line from cm ) order by storage_invoice_no,rotation_no,mlo,line_code,invoicecontainer ";
	
	public final static String GET_STORAGE_INVOICE_MATCH_detail = "with cm as (select substring(line,1,3) line  ,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '700 day')::date ),   " + 
			"												tdl as (select storage_invoice_no,rotation_no,sit.container_no||sit.check_digit as invoicecontainer,sit.line_code, td.container_no || td.check_digit as tdlcontainer,   " + 
			"												CASE  WHEN substring(container_type::text, 0, 2) = '2'::text THEN '20'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text THEN '40'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text THEN '45'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text THEN '45'::text 	ELSE container_type::text END AS container_type,   " + 
			"												SIMCOMPANYNAME(mlo) as mlo,   " + 
			"												case when charge_no='511' then '511 - Storage Charges' 	when charge_no='515' then '515 - Reefer Monitoring Charges' 	else charge_no end as invoicetype,   " + 
			"												CASE  WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='515' THEN '155'::text   " +
			"												WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='511' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='511' THEN '24'::text " +
			"												WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='T/S' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='T/S' THEN '24'::text   " + 
			"												WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='IMP' THEN '82'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='IMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '164'::text   " + 
			"												WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='EXP' THEN '31'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '62'::text   " + 
			"												 " + 
			"						   " + 
			"												ELSE container_type::text END AS dpwtariff,   " + 
			"												case when (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end) > 0 then (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end) " + 
			"												 when (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) > 0 then (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) else 0 end as noofdays,   " + 
			"													     " + 
			"												case when con_category='MT' then 'MT' when con_category like '%T%' then 'FULL' else 'U' end cntrtype   " + 
			"												from  storage_invoice_tdl sit   " + 
			"												join trans_discharge_load  td on td.curr_rotation=sit.rotation_no and td.line_code=sit.line_code and td.container_no = sit.container_no),   " + 
			"												result  as(select (dpwtariff::int * noofdays) as totaltariff,* from tdl)   " + 
			"											select *  from result where (invoicecontainer, rotation_no, line_code) in(select container_no,rotation,line from cm ) order by storage_invoice_no,rotation_no,mlo,line_code,invoicecontainer ";	
	
	public final static String getStorageInvoiceCntMovesSummary = "with tdl as ( " + 
			"				select distinct su.storage_invoice_no, su.rotation_no surotation,simcompanyname(tdl.mlo) tdlmlo,su.container_no||su.check_digit as sucontainer_no,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation tdlcurrrotation,su.line_code as storageline from storage_invoice_tdl su " + 
			"				left join container_moves mv on mv.rotation =su.rotation_no and substring(line,1,3)=su.line_code and mv.container_no=su.container_no " + 
			"				join trans_discharge_load  tdl on tdl.curr_rotation=su.rotation_no where null_or_empty(su.rotation_no)=false and tdl.container_no = su.container_no and tdl.line_code=su.line_code " + 
			"				order by su.storage_invoice_no, su.rotation_no,su.line_code), " + 
			"			cm as ( " + 
			"				select  rotation, activity_type, container_no,substring(line,1,3) as line from container_moves where activity_type in('LOAD','EXPORT') and created_date  ::date >=(now()-interval '500 day')::date ), " + 
			"			finl as( " + 
			"				select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move available!' end remarks  from tdl left join  cm on (cm.rotation = tdl.surotation and tdl.sucontainer_no =cm.container_no and tdl.storageline = cm.line)   order by  surotation,tdlmlo), " + 
			"			stk_cnt as ( " + 
			"				select surotation,count(surotation) as tdlcount,tdlmlo as mlo,storage_invoice_no,storageline from  tdl group by storage_invoice_no,surotation,mlo,storageline), " + 
			"			cm_cnt as ( " + 
			"				 select surotation,count(surotation) as cmcount,storageline,tdlmlo,storage_invoice_no from finl where null_or_empty(sucontainer_no) =false group by storage_invoice_no,surotation,storageline,tdlmlo) " + 
			"			select stk_cnt.storage_invoice_no,stk_cnt.surotation,tdlcount,null_or_empty(cmcount,0) cmcount,tdlcount-null_or_empty(cmcount,0) as unmatchedcnt,stk_cnt.mlo,stk_cnt.storageline from stk_cnt left join cm_cnt on stk_cnt.surotation=cm_cnt.surotation and stk_cnt.mlo=cm_cnt.tdlmlo " + 
			"			order by stk_cnt,surotation,storageline,mlo ";
	
	public static String GET_ROTATION="select distinct rotation_no as rotation,rotation_no as id, rotation_no as text  from storage_invoice_tdl";
	
	//TGX end//
	
	
	
	public final static String GET_STORAGE_INVOICE_ONLY_detailSepInv = "with cm as (select substring(line,1,3) line  ,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '700 day')::date ),   " + 
			"															tdl as (select storage_invoice_no,rotation_no,sit.container_no||sit.check_digit as invoicecontainer,sit.line_code, td.container_no || td.check_digit as tdlcontainer,   " + 
			"															CASE  WHEN substring(container_type::text, 0, 2) = '2'::text THEN '20'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text THEN '40'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text THEN '45'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text THEN '45'::text 	ELSE container_type::text END AS container_type,   " + 
			"															SIMCOMPANYNAME(mlo) as mlo,   " + 
			"															case when charge_no='511' then '511 - Storage Charges' 	when charge_no='515' then '515 - Reefer Monitoring Charges' 	else charge_no end as invoicetype,   " + 
			"															CASE  WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='515' THEN '155'::text   " +
			"												WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='511' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='511' THEN '24'::text " +
			"															WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='T/S' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='T/S' THEN '24'::text   " + 
			"															WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='IMP' THEN '82'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='IMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '164'::text   " + 
			"															WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='EXP' THEN '31'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '62'::text   " + 
			"															 " + 
			"									   " + 
			"															ELSE container_type::text END AS dpwtariff,   " + 
			"															case when (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end) > 0 then (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end) " + 
			"															 when (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) > 0 then (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) else 0 end as noofdays,   " + 
			"																     " + 
			"															case when con_category='MT' then 'MT' when con_category like '%T%' then 'FULL' else 'U' end cntrtype   " + 
			"															from  storage_invoice_tdl sit   " + 
			"															join trans_discharge_load  td on td.curr_rotation=sit.rotation_no and td.line_code=sit.line_code and td.container_no = sit.container_no),   " + 
			"															result  as(select (dpwtariff::int * noofdays) as totaltariff,* from tdl)   " + 
			"														select *  from result where (invoicecontainer, rotation_no, line_code) not in(select container_no,rotation,line from cm ) and storage_invoice_no=? and line_code=? and rotation_no=? order by mlo,line_code ";
	
	public final static String GET_STORAGE_INVOICE_MATCH_detailSepInv = "with cm as (select substring(line,1,3) line  ,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '700 day')::date ),   " + 
			"															tdl as (select storage_invoice_no,rotation_no,sit.container_no||sit.check_digit as invoicecontainer,sit.line_code, td.container_no || td.check_digit as tdlcontainer,   " + 
			"															CASE  WHEN substring(container_type::text, 0, 2) = '2'::text THEN '20'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text THEN '40'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text THEN '45'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text THEN '45'::text 	ELSE container_type::text END AS container_type,   " + 
			"															SIMCOMPANYNAME(mlo) as mlo,   " + 
			"															case when charge_no='511' then '511 - Storage Charges' 	when charge_no='515' then '515 - Reefer Monitoring Charges' 	else charge_no end as invoicetype,   " + 
			"															CASE  WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='515' THEN '155'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='515' THEN '155'::text   " +
			"												WHEN substring(container_type::text, 0, 2) = '2'::text and  charge_no='511' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  charge_no='511' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  charge_no='511' THEN '24'::text " +
			"															WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='T/S' THEN '12'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='T/S' THEN '24'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='T/S' THEN '24'::text   " + 
			"															WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='IMP' THEN '82'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='IMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EMP' THEN '164'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '164'::text   " + 
			"															WHEN substring(container_type::text, 0, 2) = '2'::text and  con_category='EXP' THEN '31'::text 	WHEN substring(container_type::text, 0, 2) = '4'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = '9'::text and  con_category='EXP' THEN '62'::text 	WHEN substring(container_type::text, 0, 2) = 'L'::text and  con_category='IMP' THEN '62'::text   " + 
			"															 " + 
			"									   " + 
			"															ELSE container_type::text END AS dpwtariff,   " + 
			"															case when (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end) > 0 then (case  when charge_no='515' and days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int   when charge_no='515' and days like '%DAYS' then btrim(days,'DAYS')::int  end) " + 
			"															 when (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) > 0 then (case  when days like 'r%' then btrim(ltrim(days,'r'),'DAYS')::int -10  when days like '%DAYS' then btrim(days,'DAYS')::int -10 end) else 0 end as noofdays,   " + 
			"																     " + 
			"															case when con_category='MT' then 'MT' when con_category like '%T%' then 'FULL' else 'U' end cntrtype   " + 
			"															from  storage_invoice_tdl sit   " + 
			"															join trans_discharge_load  td on td.curr_rotation=sit.rotation_no and td.line_code=sit.line_code and td.container_no = sit.container_no),   " + 
			"															result  as(select (dpwtariff::int * noofdays) as totaltariff,* from tdl)   " + 
			"														select *  from result where (invoicecontainer, rotation_no, line_code) in(select container_no,rotation,line from cm ) and storage_invoice_no=? and line_code=? and rotation_no=? order by mlo,line_code ";
	
	public final static String getStorageInvoiceCntMovesSummarySepInv = "with tdl as ( " + 
			"				select distinct su.storage_invoice_no, su.rotation_no surotation,simcompanyname(tdl.mlo) tdlmlo,su.container_no||su.check_digit as sucontainer_no,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation tdlcurrrotation,su.line_code as storageline from storage_invoice_tdl su " + 
			"				left join container_moves mv on mv.rotation =su.rotation_no and substring(line,1,3)=su.line_code and mv.container_no=su.container_no " + 
			"				join trans_discharge_load  tdl on tdl.curr_rotation=su.rotation_no where null_or_empty(su.rotation_no)=false and tdl.container_no = su.container_no and tdl.line_code=su.line_code " + 
			"				order by su.storage_invoice_no, su.rotation_no,su.line_code), " + 
			"			cm as ( " + 
			"				select  rotation, activity_type, container_no,substring(line,1,3) as line from container_moves where activity_type in('LOAD','EXPORT') and created_date  ::date >=(now()-interval '500 day')::date ), " + 
			"			finl as( " + 
			"				select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move available!' end remarks  from tdl left join  cm on (cm.rotation = tdl.surotation and tdl.sucontainer_no =cm.container_no and tdl.storageline = cm.line)   order by  surotation,tdlmlo), " + 
			"			stk_cnt as ( " + 
			"				select surotation,count(surotation) as tdlcount,tdlmlo as mlo,storage_invoice_no,storageline from  tdl group by storage_invoice_no,surotation,mlo,storageline), " + 
			"			cm_cnt as ( " + 
			"				 select surotation,count(surotation) as cmcount,storageline,tdlmlo,storage_invoice_no from finl where null_or_empty(sucontainer_no) =false group by storage_invoice_no,surotation,storageline,tdlmlo) " + 
			"			select stk_cnt.storage_invoice_no,stk_cnt.surotation,tdlcount,null_or_empty(cmcount,0) cmcount,tdlcount-null_or_empty(cmcount,0) as unmatchedcnt,stk_cnt.mlo,stk_cnt.storageline from stk_cnt left join cm_cnt on stk_cnt.surotation=cm_cnt.surotation and stk_cnt.mlo=cm_cnt.tdlmlo " + 
			"			where stk_cnt.storage_invoice_no=? and stk_cnt.storageline=? and stk_cnt.surotation=? order by stk_cnt.mlo,stk_cnt.storageline ";
}
