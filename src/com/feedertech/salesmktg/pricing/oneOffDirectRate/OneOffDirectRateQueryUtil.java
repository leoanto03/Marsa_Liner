package com.feedertech.salesmktg.pricing.oneOffDirectRate;

public class OneOffDirectRateQueryUtil {

	public static String getIDAutoIncrement = "SELECT CASE WHEN MAX(odrId) IS NULL THEN 'ODR00001' ELSE rpad(MAX(odrId),'3','ODR') "
			+ " ||lpad(cast(cast((SUBSTRING(MAX(odrId),5)) as int)+1 as text),5,'0') END AS odrId  FROM ONE_OFF_DIRECT_RATE_HDR  where odrId like 'ODR%'";

	public static final String INSERT_HDR = "insert into ONE_OFF_DIRECT_RATE_HDR(odrId,customer_name,customer_category,vessel,voyage,pol_iso,pod_iso,pol,pod,sailing_date,volume_tues,template_type,con_type,con_size,laden_type,shipment,utilization,created_by,created_on) values (?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyy'),?,?,?,?,?,?,?,?,now())";

	public static final String INSERT_DTL = "select * from sp_add_one_off_rate(?,?,?,?,?,?,?,?)";

	public static final String list = "select odrId as odrId, m.mlo_name as customerName, voyage as voyage, template_type as type , con_type as conType , con_size as conSize , laden_type as ladenType , shipment as shipment,send_draft as senddraft,status_draft as statusdraft from ONE_OFF_DIRECT_RATE_HDR left join mlo_master m on m.mlo_code = customer_name order by odrId desc";

	public static final String Edit_HDR = "select odrId as odrId , customer_name as customerName , customer_category as custCategory , vessel as vessel , voyage as voyage ,pol_iso as poliso,pod_iso as podiso , pol as pol , pod as pod , TO_CHAR(sailing_date,'dd/MM/yyyy') as sailingDate , volume_tues as vTues , template_type as type , con_type as conType , con_size as conSize , laden_type as ladenType , shipment as shipment , utilization as utilization,remarks as remarks,mail_content as mailcontent from ONE_OFF_DIRECT_RATE_HDR where odrId = ? ";

	public static final String Edit_viewHDR = "select odrId as odrId , customer_name as customerName , customer_category as custCategory , vessel as vessel , voyage as voyage ,pol_iso as poliso,pod_iso as podiso , pol as pol , pod as pod , TO_CHAR(sailing_date,'dd/MM/yyyy') as sailingDate , volume_tues as vTues , template_type as type , con_type as conType , con_size as conSize , laden_type as ladenType , shipment as shipment , utilization as utilization,remarks as remarks,mail_content as mailcontent,status_draft as statusdraft from ONE_OFF_DIRECT_RATE_HDR where odrId = ? ";

	public static final String EDIT_DTL = "select odrid,ratetype ,(slot_rate_m_20+slot_rate_d_20+slot_rate_m_40+slot_rate_d_40+slot_rate_m_teu+slot_rate_d_teu) slotRate,(ewri_m_20+ewri_m_40+ewri_m_teu+ewri_d_20+ewri_d_40+ewri_d_teu) ewri,(baf_m_20+baf_m_40+baf_m_teu+baf_d_20+baf_d_40+baf_d_teu) baf, total,COALESCE(conttype_value,0) as conttypevalue from one_off_direct_rate_dtl where odrid=? order by seq_order";
	
	public static final String update_HDR = "update  ONE_OFF_DIRECT_RATE_HDR set customer_name = ? ,customer_category = ?,vessel = ?,voyage = ?,pol_iso = ?,pod_iso = ? ,pol = ? ,pod = ? ,sailing_date = to_date(?,'dd/mm/yyy'),volume_tues = ? ,template_type = ?,con_type = ?,con_size = ? ,laden_type = ? ,shipment = ? ,utilization = ?,modified_by =? ,modified_on= now() where odrId = ?";

	public static final String update_HDRdraft = "update  ONE_OFF_DIRECT_RATE_HDR set customer_name = ? ,customer_category = ?,vessel = ?,voyage = ?,pol_iso = ?,pod_iso = ? ,pol = ? ,pod = ? ,sailing_date = to_date(?,'dd/mm/yyy'),volume_tues = ? ,template_type = ?,con_type = ?,con_size = ? ,laden_type = ? ,shipment = ? ,utilization = ?,modified_by =? ,modified_on= now(),mail_content=?,status=?,send_draft=?,send_draft_date=now() where odrId = ?";

	public static final String update_HDRdraftM = "update  ONE_OFF_DIRECT_RATE_HDR set customer_name = ? ,customer_category = ?,vessel = ?,voyage = ?,pol_iso = ?,pod_iso = ? ,pol = ? ,pod = ? ,sailing_date = to_date(?,'dd/mm/yyy'),volume_tues = ? ,template_type = ?,con_type = ?,con_size = ? ,laden_type = ? ,shipment = ? ,utilization = ?,modified_by =? ,modified_on= now(),content=?,status=? where odrId = ?";

	public static final String update_HDRapprovedraft = "update  ONE_OFF_DIRECT_RATE_HDR set customer_name = ? ,customer_category = ?,vessel = ?,voyage = ?,pol_iso = ?,pod_iso = ? ,pol = ? ,pod = ? ,sailing_date = to_date(?,'dd/mm/yyy'),volume_tues = ? ,template_type = ?,con_type = ?,con_size = ? ,laden_type = ? ,shipment = ? ,utilization = ?,modified_by =? ,modified_on= now(),mail_content=?,status=?,remarks=?,approved_by=?,approved_date=now(),status_draft=? where odrId = ?";

	public static final String update_HDRapprovedraftM = "update  ONE_OFF_DIRECT_RATE_HDR set customer_name = ? ,customer_category = ?,vessel = ?,voyage = ?,pol_iso = ?,pod_iso = ? ,pol = ? ,pod = ? ,sailing_date = to_date(?,'dd/mm/yyy'),volume_tues = ? ,template_type = ?,con_type = ?,con_size = ? ,laden_type = ? ,shipment = ? ,utilization = ?,modified_by =? ,modified_on= now(),content=?,status=?,remarks=?,approved_by=?,approved_date=now(),status_draft=? where odrId = ?";

	public static final String update_HDRrejectdraft = "update  ONE_OFF_DIRECT_RATE_HDR set customer_name = ? ,customer_category = ?,vessel = ?,voyage = ?,pol_iso = ?,pod_iso = ? ,pol = ? ,pod = ? ,sailing_date = to_date(?,'dd/mm/yyy'),volume_tues = ? ,template_type = ?,con_type = ?,con_size = ? ,laden_type = ? ,shipment = ? ,utilization = ?,modified_by =? ,modified_on= now(),mail_content=?,status=?,remarks=?,reject_by=?,reject_date=now(),status_draft=? where odrId = ?";
	
	public static final String update_HDRrejectdraftM = "update  ONE_OFF_DIRECT_RATE_HDR set customer_name = ? ,customer_category = ?,vessel = ?,voyage = ?,pol_iso = ?,pod_iso = ? ,pol = ? ,pod = ? ,sailing_date = to_date(?,'dd/mm/yyy'),volume_tues = ? ,template_type = ?,con_type = ?,con_size = ? ,laden_type = ? ,shipment = ? ,utilization = ?,modified_by =? ,modified_on= now(),content=?,status=?,remarks=?,reject_by=?,reject_date=now(),status_draft=? where odrId = ?";


	public static final String delete_HDR = "delete from ONE_OFF_DIRECT_RATE_HDR where odrId = ?";

	public static final String delete_DTL = "delete from one_off_direct_rate_dtl where odrId = ?";
	
	public static final String delete_Files = "delete from one_off_files where odrId = ?";

	public static final String GET_PORT_BY_ISO = "select port_code as id,port_name as text from port_master  where port_status  ='Y' and port_iso_code  = ? order by port_code ";

	public static final String get_sailing_date =  "select to_char(get_sailing_date(?,?,''),'dd/mm/yyyy') as sailingDate";

	public static final String GET_PORT_ISO = "select distinct port_iso_code as id,port_iso_code as text from port_master where port_status='Y' order by 1";

	public static String get_Customer_Catgo = "select mlo_category,mlo_short_name ||'-'||mlo_name as mlo_name from mlo_master where MLO_CODE = ? ";

	public static String INSERT_FILES = "insert into one_off_files(odrId,file_name,file_path) values(?,?,?)";
	
	public static String getcustomer_name="select mlo_name from mlo_master where mlo_code=?";
	
	public static String getemailid="SELECT EMAIL_ID  FROM EMPLOYEE_MASTER  EMPLOYEE_MASTER where EMP_ID =?";

	public static String getempold="SELECT EMAIL_ID  FROM EMPLOYEE_MASTER  where EMP_ID in (select created_by from  ONE_OFF_DIRECT_RATE_HDR where odrid=?)";

	public static String getempomodifyld="SELECT EMAIL_ID  FROM EMPLOYEE_MASTER   where EMP_ID=?";

	public static String getmodifyid="select case when modified_by is not null then modified_by else null end empId from  ONE_OFF_DIRECT_RATE_HDR where odrid=?";

	

}
