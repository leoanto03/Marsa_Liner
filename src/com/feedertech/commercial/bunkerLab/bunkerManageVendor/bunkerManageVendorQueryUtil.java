package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

public class bunkerManageVendorQueryUtil {

	public static final String GET_PORTNAME_LIST = "select port_code as id,port_name as text from port_master order by port_name asc";
	
	public static final String GET_SURVEYNAME_LIST = " select v.vendor_code as id,v.vendor_name as text from MANAGE_SURVEYOR s "
			+ "inner join vendor_master v on v.vendor_code = s.m_name  ";

	public static final String sDeleteVendorPOLMapping = "DELETE FROM MANAGE_VENDOR_POL_MAPPING WHERE v_id = ?";

	public static final String sDeleteSurveyorDetail = "DELETE FROM BUNKER_MANAGE_VENDOR WHERE bm_id = ?";

	public static final String sEditSurveyorDetails = " select bm_id as bmId, m_name as name, mail_id as emailId, address as address, port_id as portCode, contact_person as contactperson from BUNKER_MANAGE_VENDOR where bm_id=? ";

	public static final String GET_SURVEYOR_POL_MAPPING = "SELECT V_ID as bmId, PORT_ID as id, port_master.port_name as text FROM MANAGE_VENDOR_POL_MAPPING surveypol "
			+ "left join port_master on port_master.PORT_CODE = surveypol.port_id WHERE V_ID=?";

	public static final String sUpdateSurveyorDetail = " update BUNKER_MANAGE_VENDOR set m_name=?, mail_id=?, address=?, port_id=?,contact_person=? where bm_id=? ";

	public static final String SAVE_MANAGE_SURVEYOR_POL_MAPPING = "INSERT INTO MANAGE_VENDOR_POL_MAPPING (V_ID,PORT_ID) VALUES(?,?)";

	public static final String SAVE_MANAGE_SURVEYOR = "insert into BUNKER_MANAGE_VENDOR (m_name, mail_id, address, port_id,contact_person) values (?,?,?,?,?)  returning bm_id ";

	public static final String sGetSupplierList = "select VENDOR_CODE as id,VENDOR_NAME as text from vendor_master order by VENDOR_NAME asc";

	public static final String GET_SURVEYOR_DETAILS = "select COALESCE(vendor_contact_person,'') as contactperson, COALESCE(vendor_contact_email,'') as emailId, COALESCE(VENDOR_ADDRESS,'') as address "
			+ "from vendor_master where vendor_code=? ";

	public static String sGetManageVendorList = "select  distinct bmv.bm_id as bmId,  bmv.m_name as name, vm.vendor_name as vendor, "
			+ "bmv.port_id as portCode, bmv.mail_id as emailId, bmv.address as address,contact_person as contactperson  "
			+ "from BUNKER_MANAGE_VENDOR bmv left join MANAGE_VENDOR_POL_MAPPING mvp on bmv.bm_id=mvp.v_id   "
			+ "left join vendor_master vm on vm.vendor_code = bmv.m_name order by bmv.bm_id desc ";

	
	
	
	

	

}
