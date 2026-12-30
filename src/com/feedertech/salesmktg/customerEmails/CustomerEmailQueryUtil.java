package com.feedertech.salesmktg.customerEmails;

public class CustomerEmailQueryUtil {

	public static final String GET_CUSTOMER_LIST = "SELECT * from (select m.MLO_CODE as customerCode, m.MLO_NAME as customerName, "
			+ " m.MLO_SHORT_NAME as customerShortName,m.FINANCE_ATTN financeAttn , INVOICE_MAIL invoiceEmailId, "
			+ " cm.COUNTRY_NAME as countryName,m.mlo_email mloemail,m.mlo_booking_email arrivalnoticeemail,m.arrival_notice_email mlobookingemail"
			+ " from mlo_master m,COUNTRY_MASTER cm where m.MLO_COUNTRY_ID=cm.COUNTRY_ID " 
			+ " order by m.MLO_CODE desc) as aa";
	
	public static String getCustomerListNew = " SELECT * from (select m.MLO_CODE as customerCode, m.MLO_NAME as customerName, "
			+ " m.MLO_SHORT_NAME as customerShortName,m.FINANCE_ATTN financeAttn , INVOICE_MAIL invoiceEmailId, "
			+ " cm.COUNTRY_NAME as countryName,REPLACE(m.MLO_EMAIL, ',', ';') mloemail,REPLACE(m.MLO_BOOKING_EMAIL, ',', ';') arrivalnoticeemail,"
			+ " REPLACE(m.arrival_notice_email, ',', ';') mlobookingemail "
			+ " from mlo_master m,COUNTRY_MASTER cm where m.MLO_COUNTRY_ID=cm.COUNTRY_ID order by m.MLO_CODE desc) as aa ";

	public static final String GET_CUSTOMER_SHORTNAME_LIST = "Select mlo_name as text,mlo_short_name as id from mlo_master where mlo_name is not null and mlo_short_name is not null order by mlo_short_name";

	public static final String SELECT_MLO_BY_ID = "select MLO_CODE as customerCode,MLO_NAME as customerName "
			+ "			 ,MLO_EMAIL as email,MLO_CREDIT_LIMIT as crLimit,MLO_CURR_CODE as currency, "
			+ "			 MLO_EXG_RATE as exchangeRate,MLO_CONTACT_TEL_NUM as teleNumber,MLO_CONTACT_FAX_NUM as faxNum,MLO_TYPE as customerType, "
			+ "			 MLO_ACTIVE as active,MLO_JV_TYPE_SHARE_RVC as shareOfRVC,MLO_JV_TYPE_SLOT_SWAP as slotSwap, "
			+ "			 MLO_JV_TYPE_COST as costRevenueSpaceShare,MLO_JV_TYPE_DEAD_FREIGHT as deadFreight,EMAIL_BOOKING as emailBooking, "
			+ "			 EMAIL_PRICING_SALES as emailPricing,EMAIL_OPERATIONS as emailOperations,EMAIL_FINANCE as emailFinance, "
			+ "			 MLO_BOOKING_CONTACT_PERSON as bookingCntctPrsn,MLO_PRICING_CONTACT_PERSON as pricingCntctPrsn, "
			+ "			 MLO_OPERATION_CONTACT_PERSON as operationsCntctPrsn,MLO_FINANCE_CONTACT_PERSON as financeCntctPrsn "
			+ "			 ,MLO_BOOKING_EMAIL as bookingCntctPrsnEmail,MLO_PRICING_EMAIL as pricingCntctPrsnEmail,MLO_OPERATION_EMAIL as operationsCntctPrsnEmail, "
			+ "			 MLO_FINANCE_EMAIL as financeCntctPrsnEmail,MLO_SHORT_NAME as customerShortName,upper(CREATED_BY) as createdBy "
			+ "			 ,to_char(CREATED_DATE,'dd/mm/yyyy') as createdDate,upper(MODIFIED_BY) as modifiedBy, "
			+ "			 to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate,bl_related as blRelated,type_of_cust as typeOfCustGrp, "
			+ "			 mlo_city as city,COMPANY_TYPE as companyTypeGrp,MLO_AREA as area,ATTACH_FILE_FORMAT as attachFileGroup,CATEGORY as categoryWise ,DEPOSITAMT as depositAmt, "
			+ "			 CONTROLLING_AGENT as controllingAgent,SLOT_TYPE as slotOperator,credit_block_status as creditBlkStatus, "
			+ "       credit_mlo_type as creditCustType,MLO_OR_PAYER as typeofCustomer,PAYMENT_CENTER_COUNTRY as paymentCenter, "
			+ "       IS_VSL_OPERATOR as isVesselGrp,MLO_CATEGORY as customer_category,RELATED_PARTY as relatedParty , "
			+ "        FINANCE_ATTN as financeAttn , INVOICE_MAIL as invoiceEmailId,arrival_notice_Email as arrivalnoticeEmail "
			+ "       from mlo_master where MLO_CODE = ?";
	
	public static final String Excel =  "select m.MLO_CODE as customerCode,m.MLO_NAME as customerName,m.MLO_ADDRESS as address,cm.COUNTRY_NAME as countryName ,"
			+ "m.MLO_ADDRESS1 as address1,m.MLO_COUNTRY_ID as countryId,m.MLO_OFF_TEL_NUM as telOfficeNum,m.MLO_FAX_NUM as faxNo,"
			+ "m.MLO_TELEX_NUM as telexNum,m.MLO_EMAIL as email,m.arrival_notice_email arrivalnoticeemail,m.MLO_CREDIT_LIMIT as crLimit,m.MLO_CURR_CODE as currency,"
			+ "m.MLO_EXG_RATE as exchangeRate,m.MLO_CONTACT_TEL_NUM as teleNumber,m.MLO_CONTACT_FAX_NUM as faxNum,array_to_string(ARRAY[ CASE WHEN MLO_TYPE LIKE '%S%' THEN 'Shipper' ELSE NULL END,CASE WHEN MLO_TYPE LIKE '%C%' THEN 'Consignee' ELSE NULL END,CASE WHEN MLO_TYPE LIKE '%NP%' THEN 'Notify Party' ELSE NULL end,CASE WHEN MLO_TYPE LIKE '%AP%' THEN 'Agreement Party' ELSE NULL end,CASE WHEN MLO_TYPE LIKE '%JP%' THEN 'JV Partner' ELSE NULL END], ',') as customerType,"
			+ "m.MLO_ACTIVE as active,m.MLO_JV_TYPE_SHARE_RVC as shareOfRVC,m.MLO_JV_TYPE_SLOT_SWAP as slotSwap,"
			+ "m.MLO_JV_TYPE_COST as costRevenueSpaceShare,m.MLO_JV_TYPE_DEAD_FREIGHT as deadFreight,m.EMAIL_BOOKING as emailBooking,"
			+ "m.EMAIL_PRICING_SALES as emailPricing,m.EMAIL_OPERATIONS as emailOperations,m.EMAIL_FINANCE as emailFinance,"
			+ "m.MLO_BOOKING_CONTACT_PERSON as bookingCntctPrsn,m.MLO_PRICING_CONTACT_PERSON as pricingCntctPrsn,"
			+ "m.MLO_OPERATION_CONTACT_PERSON as operationsCntctPrsn,m.MLO_FINANCE_CONTACT_PERSON as financeCntctPrsn"
			+ ",m.MLO_BOOKING_EMAIL as bookingCntctPrsnEmail,m.MLO_PRICING_EMAIL as pricingCntctPrsnEmail,m.MLO_OPERATION_EMAIL as operationsCntctPrsnEmail,"
			+ "m.MLO_FINANCE_EMAIL as financeCntctPrsnEmail,m.MLO_SHORT_NAME as customerShortName,em.EMP_NAME as createdBy"
			+ ",to_char(m.CREATED_DATE,'dd/mm/yyyy') as createdDate,m.MODIFIED_BY as modifiedBy, e.EMP_NAME as empName,"
			+ "to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate,m.bl_related as blRelated,m.type_of_cust as typeOfCustGrp,"
			+ "m.mlo_city as city,m.COMPANY_TYPE as companyTypeGrp,m.MLO_AREA as area,m.ATTACH_FILE_FORMAT as attachFileGroup,m.CATEGORY as categoryWise ,m.DEPOSITAMT as depositAmt,"
			+ "m.CONTROLLING_AGENT as controllingAgent,m.SLOT_TYPE as slotOperator,m.IS_SUB_SLOT  as subSlot,m.credit_block_status as creditBlkStatus,"
			+ "m.credit_mlo_type as creditCustType,m.MLO_OR_PAYER as typeofCustomer,"
			+ " m.PAYMENT_CENTER_COUNTRY ,PAYMENT_MASTER.payment_country  as paymentCenter,     "                             
			+ " m.IS_VSL_OPERATOR as isVesselGrp,m.MLO_CATEGORY as customer_category,m.RELATED_PARTY as relatedParty, "                                   
            + "  m.CREDIT_AMNT AS creditLimitAmt,m.CREDIT_DAYS AS creditLimitDays, case when cf.count>0 then 'Y' else 'N' end as file   "
            + " ,case when (null_or_empty(cpt.mlo_code) = false or m.legal_approve = 'Y') then 'Y' else 'N' end as legalapprove, mr.remarks "
            + " from mlo_master m               " 
            + " left join CustomerPayerCode_Temp cpt on cpt.mlo_code = m.mlo_code "
            + " left join mlo_master_remarks mr on mr.mlo_code = m.mlo_code "
            + " LEFT JOIN EMPLOYEE_MASTER e ON m.MODIFIED_BY = e.EMP_ID   "                                
            + " LEFT JOIN EMPLOYEE_MASTER em ON em.CREATED_BY = em.EMP_ID   "                                
            + " LEFT JOIN  COUNTRY_MASTER cm on m.MLO_COUNTRY_ID=cm.COUNTRY_ID  "
            + " LEFT JOIN PAYMENT_MASTER  ON PAYMENT_MASTER.PAYMENT_CODE = m.PAYMENT_CENTER_COUNTRY  "
            + " LEFT JOIN (select count(*),mlo_code from customerdata_files group by mlo_code) cf ON cf.mlo_code= m.mlo_code  ";  

	public static final String UPDATE_MLO_QUERY = "update mlo_master set MLO_TYPE=?, MLO_EMAIL=?, MLO_BOOKING_EMAIL=?," + " MLO_PRICING_EMAIL = ?, "
			+ "MLO_OPERATION_EMAIL = ?, MLO_FINANCE_EMAIL = ?," + "modified_date=now() ,  FINANCE_ATTN = ? , INVOICE_MAIL = ?,arrival_notice_Email=?   "
					+ "   where MLO_CODE = ?";

	public static final String Excel_NEW = " select m.MLO_CODE as customerCode,m.MLO_NAME as customerName,m.MLO_SHORT_NAME as customerShortName,m.MLO_EMAIL,m.arrival_notice_email,m.MLO_BOOKING_EMAIL,"
			+ " REPLACE(m.MLO_BOOKING_EMAIL, ',', ';') AS bookingCntctPrsnEmail,REPLACE(m.MLO_EMAIL, ',', ';') AS email,REPLACE(m.arrival_notice_email, ',', ';') AS arrivalnoticeemail,"
			+ " array_to_string(ARRAY[ CASE WHEN MLO_TYPE LIKE '%S%' THEN 'Shipper' ELSE NULL END,CASE WHEN MLO_TYPE LIKE '%C%' THEN 'Consignee' ELSE NULL END,"
			+ " CASE WHEN MLO_TYPE LIKE '%NP%' THEN 'Notify Party' ELSE NULL end,CASE WHEN MLO_TYPE LIKE '%AP%' THEN 'Agreement Party' ELSE NULL end,"
			+ " CASE WHEN MLO_TYPE LIKE '%JP%' THEN 'JV Partner' ELSE NULL END], ',') as customerType from mlo_master m ";

	

}
