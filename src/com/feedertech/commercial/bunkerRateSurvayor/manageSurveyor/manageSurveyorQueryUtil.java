package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

public class manageSurveyorQueryUtil {

	public static final String GET_PORTNAME_LIST = "select port_code as id,port_name as text from port_master order by port_name asc";

	public static final String GET_SURVEYNAME_LIST = " select v.vendor_code as id,v.vendor_name as text from MANAGE_SURVEYOR s "
			+ "inner join vendor_master v on v.vendor_code = s.m_name  ";

	public static final String SAVE_MANAGE_SURVEYOR = "insert into manage_surveyor (m_name, mail_id, address, port_id,contact_person) values (?,?,?,?,?)  returning manage_id ";

	public static final String SAVE_MANAGE_SURVEYOR_POL_MAPPING = "INSERT INTO MANAGE_SURVEYOR_POL_MAPPING (MANAGE_ID,PORT_ID) VALUES(?,?)";

	public static final String sDeleteSurveyorPOLMapping = "DELETE FROM MANAGE_SURVEYOR_POL_MAPPING WHERE manage_id = ?";

	public static final String GET_SURVEYOR_POL_MAPPING = "SELECT MANAGE_ID as manageId, PORT_ID as id, port_master.port_name as text FROM MANAGE_SURVEYOR_POL_MAPPING surveypol "
			+ "left join port_master on port_master.PORT_CODE = surveypol.port_id WHERE MANAGE_ID=?";

	public static String sGetManageSurveyorList = "select  distinct ms.manage_id as manageId,  ms.m_name as name, vm.vendor_name as surveyor, "
			+ "ms.port_id as portCode, ms.mail_id as emailId, ms.address as address,contact_person as contactperson  "
			+ "from manage_surveyor ms left join MANAGE_SURVEYOR_POL_MAPPING msp on ms.manage_id=msp.manage_id   "
			+ "left join vendor_master vm on vm.vendor_code = ms.m_name order by ms.m_name desc ";

	public static final String sDeleteSurveyorDetail = "DELETE FROM MANAGE_SURVEYOR WHERE manage_id = ?";

	public static final String sEditSurveyorDetails = " select manage_id manageId, m_name as name, mail_id as emailId, address as address, port_id as portCode, contact_person as contactperson from MANAGE_SURVEYOR where manage_id=? ";

	public static final String sUpdateSurveyorDetail = " update MANAGE_SURVEYOR set m_name=?, mail_id=?, address=?, port_id=?,contact_person=? where manage_id=? ";

	public static final String sGetSupplierList = "select VENDOR_CODE as id,VENDOR_NAME as text from vendor_master order by VENDOR_NAME asc";

	public static final String GET_SURVEYOR_DETAILS = "select COALESCE(vendor_contact_person,'') as contactperson, COALESCE(vendor_contact_email,'') as emailId, COALESCE(VENDOR_ADDRESS,'') as address "
			+ "from vendor_master where vendor_code=? ";

}
