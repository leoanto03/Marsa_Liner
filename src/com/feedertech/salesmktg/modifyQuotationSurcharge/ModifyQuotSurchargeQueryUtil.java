package com.feedertech.salesmktg.modifyQuotationSurcharge;

public class ModifyQuotSurchargeQueryUtil {

	public static String getSurcharge = " select sur_code id,sur_name as  text " + " from surcharge_master  order by TRID ";

	public static String GET_BULK_DATA = "with a as ( select H.quotation_no,mlo_id,m.mlo_category,get_company(mlo_id) mloname,get_company(coalesce(D.shipper_id,H.shipper_id)) payerName,to_char(VALID_FROM,'dd/mm/yyyy') validFrom," + "to_char(VALID_TILL,'dd/mm/yyyy') validTill,sector_code,sector_name,pol,pod,D.QPP_ID,string_agg(surcharge_id,',') surcharge FROM  quotation H join quotation_port_pair D on H.QUOTATION_NO=D.quotation_NO join mlo_master m on m.mlo_code=h.mlo_id join Sector_master s on sector=sector_code join quotation_container_charges qcc on D.quotation_no=qcc.quotation_no WHERE h.quotation_type!='ONEOFF' ";
	
	public static String GET_BULK_DATA_FOR_MODIFY = "select distinct H.quotation_no,mlo_id,m.mlo_category,get_company(mlo_id) mloname,get_company(coalesce(D.shipper_id,H.shipper_id)) payerName,to_char(VALID_FROM,'dd/mm/yyyy') validFrom," + "to_char(VALID_TILL,'dd/mm/yyyy') validTill,sector_code,sector_name,pol,pod,D.QPP_ID FROM quotation H join quotation_port_pair D on H.QUOTATION_NO=D.quotation_NO join mlo_master m on  m.mlo_code=h.mlo_id join Sector_master s on sector=sector_code join quotation_container_charges qcc on  D.quotation_no=qcc.quotation_no WHERE h.quotation_type!='ONEOFF' and surcharge_id =? ";

	public static String GET_DEFAULT_LIST ="select distinct string_agg(H.QUOTATION_NO,',')as quotationNo,pol,pod,Q.m20,Q.m40,Q.m45,Q.d20,Q.d40,Q.d45 FROM quotation H join quotation_port_pair D on H.QUOTATION_NO=D.quotation_NO  join mlo_master m on m.mlo_code=h.mlo_id  join Sector_master s on sector=sector_code join quotation_container_charges Q on D.quotation_no=Q.quotation_no and D.qpp_id=Q.qpp_id where surcharge_id=? ";
	
	public static String INSERT_CHARGES = "insert into quotation_charges(quotation_no,qpp_id," + "container_type_id,surcharge_id,rate) values (?,?,?,?,?)";

	public static String containerQuery = " select container_type_id," + " container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45','OOG20','OOG40','RI20','RI40') order by container_type_id ";
	public static String DELETE_CHARGES = "delete from QUOTATION_CONTAINER_CHARGES where " + "quotation_no=? and qpp_id=? and " + "surcharge_id=?";
	public static String bulkupdatesquerysur = "update quotation_port_pair set remarks=? ,valid_from =to_date(?,'dd-mm-yyyy'),valid_till=to_date(?,'dd-mm-yyyy') where " + " quotation_no=? and QPP_ID=? ";
	
	public static String remarksOld="select remarks from quotation_port_pair where quotation_no=? and QPP_ID=?";
	
	public static String updatesurwiseRemarks = "UPDATE QUOTATION " + "SET REMARKS = coalesce(substr(coalesce(remarks,''),0,  (case WHEN strpos(substr(coalesce(remarks,''), 1),'<>') =0  THEN length(coalesce(remarks,'')) ELSE  strpos(substr(coalesce(remarks,''), 1),'<>')-1 END)+1),'') ||'M.D:'||" + "current_date ||',M.B:'|| ?||',VT:'||?||'/',MODIFIED_BY=?,MODIFIED_DT=now() WHERE QUOTATION_NO = ? ";
	
	public static String category = "select mlo_code,mlo_short_name ||'-'||mlo_name as mlo_name from mlo_master where mlo_active  ='Y' and mlo_category = ? order by mlo_short_name ";
	
	public static final String New_quote_creation_with_modified_Charge = "select * from direct_quote_copy_baf(?,?,?,?) ";
	
	public static final String Modify_quote_log = " insert into quotation_modify_log(modify_mode,quotation_no,qpp_id,surcharge,new_quotation_no,date_of_modification,log_date,modified_by,remarks) values(?,?,?,?,?,to_date(?,'dd/mm/yyyy'),now(),?,?)";
	
	public static final String Check_inv_count = "select count(*) cnt from singleinvoice_hdr where quotation_no = any(string_to_array(?, ','))";
	
	public static final String get_invoiced_quotes = "select string_agg(distinct quotation_no,',')  quotes from singleinvoice_hdr where quotation_no = any(string_to_array(?, ','))";
	
}
