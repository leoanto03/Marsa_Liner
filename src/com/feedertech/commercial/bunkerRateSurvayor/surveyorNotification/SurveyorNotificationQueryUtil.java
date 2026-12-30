package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

public class SurveyorNotificationQueryUtil {

	public static final String SELECT_BUNKER_NOTIFICATION_LIST = 
			 "  select distinct * from (SELECT PURCHASE_ORDER_NO as purchaseOrderNo, "+
					 "  PURCHASE_REF_NO AS bunkerConf,  TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate,  REQUEST_NO as requestNo,  "+
					 " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName,  SUPPLIER_ID as supplierCode,   "+
					 " SUPPLIED_DT AS supplyDate,  bca.BUN_QUO_NO as bunkerQuotId,  "+
					 " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel,  VESSEL_ID as vesselId, VOYAGE_ID AS voyage,   "+
					 " 	 pbs.CONTACT_PERSON as contactPerson,  pbs.remarks as remarks,  VERIFY_REMARKS as verifyRemarks,  VERIFY_FLAG as verifyFlag,  "+
					 " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address,  SUPPLIED_PORT AS port,  "+
					 " bca.bun_ref_no bunkerRefNo,  bs.manage_id manageId, surname.VENDOR_NAME manageName ,filePath,pbs.company_code as company,mailId as emailId,bsc.remarks as emailRemarks  FROM   "+
					 " 	 po_bunker_supplied pbs inner join  bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO   "+
					 " left join bunker_surveyor bs  on bca.bun_ref_no=bs.bun_ref_no   left join MANAGE_SURVEYOR ms on   "+
					 " 	 ms.manage_id=bs.manage_id  "+
					 " left join vendor_master surname on surname.vendor_code = ms.m_name "+
					 " left join bunker_surveyor_captian_dtl bsc on bsc.bcno=PURCHASE_REF_NO "+
					 " inner join view_user_rights_for_list ur on   "+
					 "  ur.company_code=pbs.company_code  where po_cancel is null    and ur.form_code=? and ur.user_id=?   "+
					 "   ) t order by bunkerConf desc ";
	
	public static final String SELECT_BUNKER_NOTIFICATION_NTARGD_LIST = 
			 "  select distinct * from (SELECT PURCHASE_ORDER_NO as purchaseOrderNo, "+
					 "  PURCHASE_REF_NO AS bunkerConf,  TO_CHAR(supplied_dt,'dd/mm/yyyy') AS supplierDate,  REQUEST_NO as requestNo,  "+
					 " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName,  SUPPLIER_ID as supplierCode,   "+
					 " TO_CHAR(supply_date_to::date,'dd/mm/yyyy') AS supplyDate,  bca.BUN_QUO_NO as bunkerQuotId,  "+
					 " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel,  VESSEL_ID as vesselId, VOYAGE_ID AS voyage,   "+
					 " 	 pbs.CONTACT_PERSON as contactPerson,  pbs.remarks as remarks,  VERIFY_REMARKS as verifyRemarks,  VERIFY_FLAG as verifyFlag,  "+
					 " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address,  SUPPLIED_PORT AS port,  "+
					 " bca.bun_ref_no bunkerRefNo,  bs.manage_id manageId, surname.VENDOR_NAME manageName ,filePath,pbs.company_code as company,mailId as emailId,bsc.remarks as emailRemarks  FROM   "+
					 " 	 po_bunker_supplied pbs inner join  bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO   "+
					 " left join bunker_surveyor bs  on bca.bun_ref_no=bs.bun_ref_no     "+
					 " left join MANAGE_SURVEYOR ms on ms.manage_id=bs.manage_id  "+
					 " left join vendor_master surname on surname.vendor_code = ms.m_name "+
					 " left join bunker_surveyor_captian_dtl bsc on bsc.bcno=PURCHASE_REF_NO "+
					 " inner join view_user_rights_for_list ur on   "+
					 "  ur.company_code=pbs.company_code  where po_cancel is null and VENDOR_NAME is null and PURCHASE_REF_NO not in (select bun_ref_no from bunker_surveyor where manage_id='0')  and ur.form_code=? and ur.user_id=?   "+
					 "   ) t order by bunkerConf desc   ";
	
	public static final String SELECT_BUNKER_NOTIFICATION_ARGD_LIST = 
			 "  select distinct * from (SELECT PURCHASE_ORDER_NO as purchaseOrderNo, "+
					 "  PURCHASE_REF_NO AS bunkerConf,  TO_CHAR(supplied_dt,'dd/mm/yyyy') AS supplierDate,  REQUEST_NO as requestNo,  "+
					 " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName,  SUPPLIER_ID as supplierCode,   "+
					 " TO_CHAR(supply_date_to::date,'dd/mm/yyyy') AS supplyDate,  bca.BUN_QUO_NO as bunkerQuotId,  "+
					 " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel,  VESSEL_ID as vesselId, VOYAGE_ID AS voyage,   "+
					 " 	 pbs.CONTACT_PERSON as contactPerson,  pbs.remarks as remarks,  VERIFY_REMARKS as verifyRemarks,  VERIFY_FLAG as verifyFlag,  "+
					 " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address,  SUPPLIED_PORT AS port,  "+
					 " bca.bun_ref_no bunkerRefNo,  bs.manage_id manageId, surname.VENDOR_NAME manageName ,filePath,pbs.company_code as company,mailId as emailId,bsc.remarks as emailRemarks  FROM   "+
					 " 	 po_bunker_supplied pbs inner join  bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO   "+
					 " left join bunker_surveyor bs  on bca.bun_ref_no=bs.bun_ref_no   left join MANAGE_SURVEYOR ms on   "+
					 " 	 ms.manage_id=bs.manage_id  "+
					 " left join vendor_master surname on surname.vendor_code = ms.m_name "+
					 " left join bunker_surveyor_captian_dtl bsc on bsc.bcno=PURCHASE_REF_NO "+
					 " inner join view_user_rights_for_list ur on   "+
					 "  ur.company_code=pbs.company_code  where po_cancel is null and VENDOR_NAME is not null and ur.form_code=? and ur.user_id=?   "+
					 
					 "union "
					 + " SELECT PURCHASE_ORDER_NO as purchaseOrderNo, "+
					 "  PURCHASE_REF_NO AS bunkerConf,  TO_CHAR(supplied_dt,'dd/mm/yyyy') AS supplierDate,  REQUEST_NO as requestNo,  "+
					 " (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName,  SUPPLIER_ID as supplierCode,   "+
					 " TO_CHAR(supply_date_to::date,'dd/mm/yyyy') AS supplyDate,  bca.BUN_QUO_NO as bunkerQuotId,  "+
					 " (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel,  VESSEL_ID as vesselId, VOYAGE_ID AS voyage,   "+
					 " 	 pbs.CONTACT_PERSON as contactPerson,  pbs.remarks as remarks,  VERIFY_REMARKS as verifyRemarks,  VERIFY_FLAG as verifyFlag,  "+
					 " (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address,  SUPPLIED_PORT AS port,  "+
					 " bca.bun_ref_no bunkerRefNo,  bs.manage_id manageId, '-' manageName ,filePath,pbs.company_code as company,mailId as emailId,bsc.remarks as emailRemarks  FROM   "+
					 " 	 po_bunker_supplied pbs inner join  bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO   "+
					 " left join bunker_surveyor bs  on bca.bun_ref_no=bs.bun_ref_no and bs.manage_id = 0    "+
					 " left join bunker_surveyor_captian_dtl bsc on bsc.bcno=PURCHASE_REF_NO "+
					 " where po_cancel is null and bs.manage_id =0 "+
					 
					 "   ) t order by bunkerConf desc    ";
			
			/*" select distinct * from (SELECT PURCHASE_ORDER_NO as purchaseOrderNo,"
			+ "PURCHASE_REF_NO AS bunkerConf, " + "TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, " + "REQUEST_NO as requestNo, "
			+ "(SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, " + "SUPPLIER_ID as supplierCode, "
			+ "SUPPLIED_DT AS supplyDate, " + "bca.BUN_QUO_NO as bunkerQuotId, "
			+ "(SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, " + "VESSEL_ID as vesselId, " + "VOYAGE_ID AS voyage, "
			+ "pbs.CONTACT_PERSON as contactPerson, " + "remarks as remarks, " + "VERIFY_REMARKS as verifyRemarks, " + "VERIFY_FLAG as verifyFlag, "
			+ "(SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, " + "SUPPLIED_PORT AS port,"
			+ "bca.bun_ref_no bunkerRefNo, " + "bs.manage_id manageId," + "surname.VENDOR_NAME manageName ,filePath,pbs.company_code as company " + "FROM "
			+ "po_bunker_supplied pbs inner join " + "bunkerconfirm_approve bca " + "on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO "
			+ "left join bunker_surveyor bs " + "on bca.bun_ref_no=bs.bun_ref_no " + " left join MANAGE_SURVEYOR ms on "
			+ "ms.manage_id=bs.manage_id "
			+ "left join vendor_master surname on surname.vendor_code = ms.m_name inner join view_user_rights_for_list ur on "
			+ "ur.company_code=pbs.company_code " + "where po_cancel is null  " + "and ur.form_code=? and ur.user_id=? "
			+ " ) t order by bunkerConf desc ";*/
			
			
	
	
	public static final String BUNKER_SURVEYOR_REPORT_LIST = " select distinct * from (SELECT PURCHASE_ORDER_NO as purchaseOrderNo, "
			+ "PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
			+ "(SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, SUPPLIER_ID as supplierCode, "
			+ "SUPPLIED_DT AS supplyDate, bca.BUN_QUO_NO as bunkerQuotId, "
			+ "(SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage, "
			+ "pbs.CONTACT_PERSON as contactPerson, remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
			+ "(SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, SUPPLIED_PORT AS port, "
			+ "bca.bun_ref_no bunkerRefNo, bs.manage_id manageId, surname.VENDOR_NAME manageName ,filePath,m_name as surveyorCode FROM "
			+ "po_bunker_supplied pbs inner join bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO "
			+ "left join bunker_surveyor bs on bca.bun_ref_no=bs.bun_ref_no  left join MANAGE_SURVEYOR ms on "
			+ "ms.manage_id=bs.manage_id "
			+ "left join vendor_master surname on surname.vendor_code = ms.m_name inner join view_user_rights_for_list ur on "
			+ "ur.company_code=pbs.company_code where po_cancel is null ? ";
			//+ "and PURCHASE_ORDER_DT  >= ? and PURCHASE_ORDER_DT  <= ? and m_name = ?"
			//+ " and (PURCHASE_ORDER_DT  >=  ? or ? is null) and (PURCHASE_ORDER_DT  <=  ? or ? is null) and (SUPPLIER_ID  =  ? or ? is null) "
			//+ " ) t order by bunkerConf desc";
	

	public static final String SELECT_SURVEYOR_LIST = "select ms.manage_id as id,vm.vendor_name as text  from MANAGE_SURVEYOR ms "
			+ "inner join MANAGE_SURVEYOR_POL_MAPPING msp on ms.manage_id=msp.manage_id "
			+ "INNER join vendor_master vm on vm.vendor_code = ms.m_name " + "where msp.port_id=? and m_name is not null";

	public static final String INSERT_BUNKER_SURVEYOR = "insert into " + "bunker_surveyor (manage_id,bun_ref_no,arranged_dt) "
			+ "values(?,?,now())";

	public static final String SELECT_MANAGE_NAME_BY_ID = "select surname.vendor_name from MANAGE_SURVEYOR ms left join vendor_master surname on surname.vendor_code = ms.m_name "
			+ "where manage_id=?";

	public static final String GET_SURVEYOR_MAIL_ID = "select vendor_contact_email mailId,surname.vendor_name manageName, ms.CONTACT_PERSON as contactPerson from MANAGE_SURVEYOR ms "
			+ "left join vendor_master surname on surname.vendor_code = ms.m_name where MANAGE_ID= ?";

	public static final String SELECT_GRADE_QTY = "select grade,quantity from po_bunker_supplied_dtl where purchase_order_no=?  and BUNKER_TYPE_ID in ('BT001','BT002') ";

	public static final String SUpadatesurveyorUploadFile = "update po_bunker_supplied set filepath = ? , empid = ? , upload_date=now() where PURCHASE_REF_NO= ? ";

	public static final String sgetDownloadFileePath = " select filepath from po_bunker_supplied where  PURCHASE_REF_NO= ? ";
	
	public static final String getCompanyCode = " select company_code from po_bunker_supplied where request_no= ? ";
	
	public static final String GET_BUNKERCONF_PO_SUPPLY_DETAILS_FOR_MAIL=
		" SELECT podtl.BUNKER_TYPE_ID as bunkerTypeId,COALESCE(grade,'-') as grade,  "+
		"CASE WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT001' THEN 'Fuel Oil'  "+
		" WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT002' THEN 'Gas Oil' else '' END as typeOfFuel,  "+
		" COALESCE(br.QUANTITY,'0') as supplyQty,approve_port as port, supply_dt  as supplyDate, bq.supply_date_to  as supplyDateto, "+
		"vendor_name as supplierName,vendor_contact_email as mailId "+
		"FROM Po_Bunker_Supplied pohdr  inner join Po_Bunker_Supplied_Dtl podtl on Podtl.Purchase_Order_No = Pohdr.Purchase_Order_No  "+
		"inner join bunkerconfirm_approve bca on bca.bun_ref_no= pohdr.purchase_ref_no "+
		"inner join bunker_quotation bq on bca.bun_quo_no = bq.bunker_quot_id "+
		"inner join vendor_master on pohdr.supplier_id=vendor_code "+
		" inner join bunker_request_dtl br on pohdr.request_no= br.request_id and br.BUNKER_TYPE_ID=podtl.BUNKER_TYPE_ID "+
		" where Pohdr.Purchase_Ref_No= ? and br.QUANTITY<>0 " ;


	public static final String GET_SURVEYOR_MAIL_ID_by_BCNO = " select vendor_contact_email mailId,surname.vendor_name manageName, ms.CONTACT_PERSON as contactPerson from MANAGE_SURVEYOR ms "+ 
    " left join vendor_master surname on surname.vendor_code = ms.m_name left join  bunker_surveyor bs  on bs.MANAGE_ID=ms.MANAGE_ID where   bun_ref_no= ? ";
	
	public static final String INSERT_BUNKER_SURVEYOR_Capt_dtl = "insert into  bunker_surveyor_captian_dtl (BCNO,mailId,remarks) "
			+ "values(?,?,?)";
	
}
