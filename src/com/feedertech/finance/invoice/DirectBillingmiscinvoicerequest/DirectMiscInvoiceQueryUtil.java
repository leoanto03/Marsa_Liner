package com.feedertech.finance.invoice.DirectBillingmiscinvoicerequest;

public class DirectMiscInvoiceQueryUtil {

	

	public static final String GET_LIST = " select distinct mir.reference_no as refernceNo, mir.customer as customerCode,string_agg(mir.container_no,',') as containerNo, "
			+ " mir.disc_rotation as disc_rotation,dm.file_name as fileName "
			+ " from direct_misc_invoice_request mir "
			+ " left join direct_misc_mail_upload_files dm on dm.reference_no=mir.reference_no "
			+ " group by mir.reference_no,mir.customer,mir.disc_rotation,dm.file_name order by mir.reference_no desc";
 
	public static String save="insert into direct_misc_invoice_request (reference_no,size,container_no,cust_code,pol,  "
      +"disc_rotation,imco,unno,oog,temp,activity_type,customer,created_dt) values (?,?,?,?,?,?,?,?,?,?,?,?,now())";
	public static String check_Customer="";
	public static String get_Container_Validation="with a as(select count(CONCAT(container_no,check_digit))  from trans_discharge_load where  (CONCAT(container_no,check_digit))= ?  and  rotation_number=? ) select case when count=0 then 'NOTVALID' else 'VALID' end as chk from a";
	public static String get_Container_Duplication="with a as (select count(*) from misc_invoice_request where container_no=? and disc_rotation = ? and cust_code = ?)select case when count=0 then 'VALID' else 'NOTVALID' end as chk from a";

	public static final String GENERATE_CODE ="SELECT CASE WHEN MAX(reference_no) IS NULL  THEN 'GDIRECTMISC00001' ELSE rpad(MAX(reference_no),11,'DIRECTMISC')|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(reference_no),12)) as int)+1  as text),5,'0') END as reference_no FROM direct_misc_invoice_request";
	public static final String Delete = "delete from misc_invoice_request where reference_no=?";;
	public static final String Delete_file = "delete from misc_mail_upload_files where reference_no=?";
	
	public static final String CHECK_ACTIVITYTYPE_COUNT_20 = " select count(*) from direct_misc_invoice_request where reference_no = ?"
			+ " and activity_type = ? ";
	
	public static final String CHECK_ACTIVITYTYPE_COUNT_40 = " select count(*) from direct_misc_invoice_request where reference_no = ?"
			+ " and activity_type = ?  ";
	
	public static String deletefileupload = " delete from direct_misc_mail_upload_files where reference_no = ?  ";
	
	public static String INSERT_FILES="insert into direct_misc_mail_upload_files(reference_no,file_name,file_path) values(?,?,?)";

	public static String GET_REFERENCE_NO_LIST = "SELECT distinct reference_no as id, reference_no as text  from direct_misc_invoice_request ";
	public static String GET_ACTIVITY_TYPE_LIST = "select activity_code as id, activity_name as text from direct_billing_misc_activity_type ";
	
	public static String Check_valid_file_name = "select count(*) from direct_misc_mail_upload_files where reference_no = ? and file_name = ? ";
	public static String GET_ACTIVITY_NAME = "select activity_name from direct_billing_misc_activity_type where activity_code = ? ";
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

}
