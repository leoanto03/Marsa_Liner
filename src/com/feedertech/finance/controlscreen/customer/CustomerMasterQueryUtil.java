package com.feedertech.finance.controlscreen.customer;

public class CustomerMasterQueryUtil {
	public static final String GET_CUSTOMER_LIST = "SELECT * from (select m.MLO_CODE as customerCode, acct_head_code as acctHead ,case when m.IS_VSL_OPERATOR='Y' then 'YES' else 'NO' end as isVesselGrp,m.MLO_NAME as customerName, m.MLO_SHORT_NAME as customerShortName, cm.COUNTRY_NAME as countryName, m.created_by as createdby, "
					+" PAYMENT_COUNTRY paymentCenter,case when (null_or_empty(ct.mlo_code) = false or m.legal_approve = 'Y') then 'YES' else 'NO' end as approvedby,case when mlo_active ='Y' then 'YES' else 'NO' end as active from mlo_master m"
					+" left join payment_master pm"
					+" on m.PAYMENT_CENTER_COUNTRY=pm.payment_CODE"
					+" inner join COUNTRY_MASTER cm"
					+" on m.MLO_COUNTRY_ID=cm.COUNTRY_ID "
					+ "  left join customerpayercode_temp ct on ct.mlo_code=m.mlo_code "
					+" order by m.MLO_CODE desc ) as temp";
	
	public static final String GET_CUSTOMER_LIST_for_Agent = "SELECT * from (select m.MLO_CODE as customerCode, acct_head_code as acctHead ,case when m.IS_VSL_OPERATOR='Y' then 'YES' else 'NO' end as isVesselGrp,m.MLO_NAME as customerName, m.MLO_SHORT_NAME as customerShortName, cm.COUNTRY_NAME as countryName,  m.created_by as createdby, "
			+" PAYMENT_COUNTRY paymentCenter,case when (null_or_empty(ct.mlo_code) = false or m.legal_approve = 'Y') then 'YES' else 'NO' end as approvedby,case when mlo_active ='Y' then 'YES' else 'NO' end as active from mlo_master m"
			+" left join payment_master pm"
			+" on m.PAYMENT_CENTER_COUNTRY=pm.payment_CODE"
			+" inner join COUNTRY_MASTER cm"
			+" on m.MLO_COUNTRY_ID=cm.COUNTRY_ID "
			+ "  left join customerpayercode_temp ct on ct.mlo_code=m.mlo_code "
			+"  where m.created_by=? "
			+" order by m.MLO_CODE desc ) as temp";
	
	
	public static final String GET_CUSTOMER_SHORTNAME_LIST = "Select mlo_Name as text,mlo_short_name as id from mlo_master order by mlo_short_name";
	public static final String GET_COUNTRY_FOR_PAYMENT = "select payment_CODE as id, PAYMENT_COUNTRY as text from payment_master";
	// "select COMPANY_CODE as id, LOCATION as text from company_master order by LOCATION";
	public static final String GET_CURREENCY = "select CURRENCY_CODE as id, CURRENCY_NAME as text from currency_master order by CURRENCY_NAME";
	public static final String GET_PORT_LIST = "select PORT_CODE as id, PORT_CODE as text from port_master order by port_name";
	public static final String getcountrybasedport = "select PORT_CODE as id, PORT_CODE as text from port_master where country_id = ? order by port_name";

	public static final String GET_COUNTRY_LIST = "select COUNTRY_ID as id, COUNTRY_NAME as text from country_master order by COUNTRY_NAME";

	public static final String PAYER_NAME = "select payer_code as id,payer_short_name ||'-'||payer_name as text from PAYER_MASTER where payer_active='Y' and  principal_agent not in ('Y') ORDER BY payer_name";
	public static final String CHECK_CUSTOMER_SHORTNAME = "select count(mlo_short_name) from mlo_master where mlo_short_name = ? ";

	public static final String CHECK_CUSTOME_SHORTNAME_FORUPDATE = "select count(mlo_short_name)" + " from mlo_master where mlo_short_name = ? and "
			+ "mlo_code != ? ";

	public static final String INSERT_CUSTOMER = "insert into mlo_master(MLO_CODE, MLO_NAME, MLO_ADDRESS, MLO_ADDRESS1, "
			+ "MLO_COUNTRY_ID,  MLO_OFF_TEL_NUM, MLO_FAX_NUM, MLO_TELEX_NUM, " + "MLO_EMAIL, MLO_CREDIT_LIMIT, MLO_CURR_CODE, MLO_EXG_RATE, "
			+ "MLO_CONTACT_TEL_NUM, MLO_CONTACT_FAX_NUM, MLO_TYPE,  MLO_ACTIVE," + " MLO_JV_TYPE_SHARE_RVC, MLO_JV_TYPE_SLOT_SWAP, MLO_JV_TYPE_COST,"
			+ " MLO_JV_TYPE_DEAD_FREIGHT, EMAIL_BOOKING, EMAIL_PRICING_SALES, " + "EMAIL_OPERATIONS, EMAIL_FINANCE, MLO_BOOKING_CONTACT_PERSON, "
			+ "MLO_PRICING_CONTACT_PERSON, MLO_OPERATION_CONTACT_PERSON, " + "MLO_FINANCE_CONTACT_PERSON, MLO_BOOKING_EMAIL, MLO_PRICING_EMAIL"
			+ ", MLO_OPERATION_EMAIL, MLO_FINANCE_EMAIL, MLO_SHORT_NAME," + "created_by,created_date,acct_head_code,bl_related,type_of_cust,"
			+ "MLO_CITY,COMPANY_TYPE,MLO_AREA,ATTACH_FILE_FORMAT,CATEGORY,DEPOSITAMT,"
			+ "CONTROLLING_AGENT,SLOT_TYPE,CREDIT_MLO_TYPE,MLO_OR_PAYER,PAYMENT_CENTER_COUNTRY,"
			+ "IS_VSL_OPERATOR,MLO_CATEGORY,RELATED_PARTY,IS_SUB_SLOT,CREDIT_AMNT,CREDIT_DAYS ,FINANCE_ATTN, INVOICE_MAIL,VAT_NO,centralized_active,arrival_notice_email,legal_approve,territory_code,sales_person) " + "values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
			+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, LTRIM(RTRIM (?)), ?,current_timestamp,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	/*
	 * public static final String GENERATE_CUSTOMER_CODE =
	 * "select 'ML'|| nvl(lpad(to_char(max" +
	 * "(to_number(substr(mlo_code,3)))+1),decode(length(to_char(max" +
	 * "(to_number(substr(mlo_code,3)))+1)),1,4,2,4,3,4,4,4,4,4, " +
	 * "length(to_char(max(to_number(substr(mlo_code,3)))+1))),'0'),'00001')" +
	 * "from mlo_master where mlo_code like 'ML%'";
	 */
	public static final String GENERATE_CUSTOMER_CODE = "SELECT distinct CASE WHEN (select max(mlo_code )from mlo_master where mlo_code~*?) IS NULL  THEN '00001' ELSE  lpad(cast(cast((SUBSTRING((select max(mlo_code) from mlo_master where mlo_code~*?),2)) as int)+1  as text),5,'0') END FROM mlo_master";
	
	public static final String GET_COUNTRY_NAME = "select COUNTRY_NAME from country_master where COUNTRY_ID=?";
	
	public static final String SL_NO = "select coalesce(max(cast(sl_no as integer)),0)+1 as slNo from mlo_master_dtl where mlo_code = ?";
	
	public static final String INSERT_CUSTOMER_DTL = "insert into mlo_master_dtl(MLO_CODE, PORT_CODE, POD, PAYER_ID,  sl_no) values(?, ?, ?, ?, ?)";
	
	public static final String INSERT_CUSTOMER_UPDATE_REASON = "insert into mlo_master_remarks(mlo_code, created_by, created_date, remarks) values(?, ?, now(), ?)";

	public static final String GET_EXRATE = "select currency_default from currency_master where currency_code= ?";
	public static final String DELETE_MLO = "delete from mlo_master where MLO_CODE =?";

	public static final String DELETE_MLO_DTL = "delete from mlo_master_dtl where MLO_CODE =?";
	
	public static final String Excel =  "select m.MLO_CODE as customerCode,m.MLO_NAME as customerName,m.MLO_ADDRESS as address,cm.COUNTRY_NAME as countryName ,"
			+ "m.MLO_ADDRESS1 as address1,m.MLO_COUNTRY_ID as countryId,m.MLO_OFF_TEL_NUM as telOfficeNum,m.MLO_FAX_NUM as faxNo,"
			+ "m.MLO_TELEX_NUM as telexNum,m.MLO_EMAIL as email,m.arrival_notice_email arrivalnoticeemail,m.MLO_CREDIT_LIMIT as crLimit,m.MLO_CURR_CODE as currency,"
			+ "m.MLO_EXG_RATE as exchangeRate,m.MLO_CONTACT_TEL_NUM as teleNumber,m.MLO_CONTACT_FAX_NUM as faxNum,m.MLO_TYPE as customerType,"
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
            + " LEFT JOIN EMPLOYEE_MASTER em ON m.CREATED_BY = em.EMP_ID   "                                
                    + " LEFT JOIN  COUNTRY_MASTER cm on m.MLO_COUNTRY_ID=cm.COUNTRY_ID  "
                    + " LEFT JOIN PAYMENT_MASTER  ON PAYMENT_MASTER.PAYMENT_CODE = m.PAYMENT_CENTER_COUNTRY  "
                    + " LEFT JOIN (select count(*),mlo_code from customerdata_files group by mlo_code) cf ON cf.mlo_code= m.mlo_code  ";                            ;


	public static final String SELECT_MLO = "select mm.MLO_CODE as customerCode,MLO_NAME as customerName,MLO_ADDRESS as address,"
			+ "MLO_ADDRESS1 as address1,MLO_COUNTRY_ID as countryName,MLO_OFF_TEL_NUM as telOfficeNum,MLO_FAX_NUM as faxNo,"
			+ "MLO_TELEX_NUM as telexNum,MLO_EMAIL as email,MLO_CREDIT_LIMIT as crLimit,MLO_CURR_CODE as currency,"
			+ "MLO_EXG_RATE as exchangeRate,MLO_CONTACT_TEL_NUM as teleNumber,MLO_CONTACT_FAX_NUM as faxNum,MLO_TYPE as customerType,"
			+ "MLO_ACTIVE as active,MLO_JV_TYPE_SHARE_RVC as shareOfRVC,MLO_JV_TYPE_SLOT_SWAP as slotSwap,"
			+ "MLO_JV_TYPE_COST as costRevenueSpaceShare,MLO_JV_TYPE_DEAD_FREIGHT as deadFreight,EMAIL_BOOKING as emailBooking,"
			+ "EMAIL_PRICING_SALES as emailPricing,EMAIL_OPERATIONS as emailOperations,EMAIL_FINANCE as emailFinance,"
			+ "MLO_BOOKING_CONTACT_PERSON as bookingCntctPrsn,MLO_PRICING_CONTACT_PERSON as pricingCntctPrsn,"
			+ "MLO_OPERATION_CONTACT_PERSON as operationsCntctPrsn,MLO_FINANCE_CONTACT_PERSON as financeCntctPrsn"
			+ ",MLO_BOOKING_EMAIL as bookingCntctPrsnEmail,MLO_PRICING_EMAIL as pricingCntctPrsnEmail,MLO_OPERATION_EMAIL as operationsCntctPrsnEmail,"
			+ "MLO_FINANCE_EMAIL as financeCntctPrsnEmail,MLO_SHORT_NAME as customerShortName, emc.emp_name  as createdBy "
			+ ",to_char(CREATED_DATE,'dd/mm/yyyy') as createdDate, emm.emp_name as modifiedBy,"
			+ "to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate,bl_related as blRelated,type_of_cust as typeOfCustGrp,"
			+ "mlo_city as city,COMPANY_TYPE as companyTypeGrp,MLO_AREA as area,ATTACH_FILE_FORMAT as attachFileGroup,CATEGORY as categoryWise ,DEPOSITAMT as depositAmt,"
			+ "CONTROLLING_AGENT as controllingAgent,SLOT_TYPE as slotOperator,IS_SUB_SLOT  as subSlot,credit_block_status as creditBlkStatus,"
			+ "credit_mlo_type as creditCustType,MLO_OR_PAYER as typeofCustomer,PAYMENT_CENTER_COUNTRY as paymentCenter,"
			+ "IS_VSL_OPERATOR as isVesselGrp,MLO_CATEGORY as customer_category,RELATED_PARTY as relatedParty, "
			+ " CREDIT_AMNT AS creditLimitAmt,CREDIT_DAYS AS creditLimitDays , FINANCE_ATTN as financeAttn , INVOICE_MAIL as invoiceEmailId,VAT_NO as vatNo, "
			+ " mm.acct_head_code acctHead,centralized_active as centralizedactive,arrival_notice_email as arrivalnoticeEmail "
			+ " ,case when (null_or_empty(cpt.mlo_code) = false or mm.legal_approve = 'Y') then 'Y' else 'N' end as legalapprove ,territory_code as territoryCode ,sales_person as salesPerson"
			+ " from mlo_master mm "
			+ " left join CustomerPayerCode_Temp cpt on cpt.mlo_code = mm.mlo_code "
			+ " LEFT JOIN EMPLOYEE_MASTER  EMM ON mm.MODIFIED_BY = EMM.EMP_ID "
			+ " LEFT JOIN EMPLOYEE_MASTER  EMC ON mm.CREATED_BY  = EMC.EMP_ID  where mm.MLO_CODE = ?";

	public static final String SELECT_MLO_DTL = "select PORT_CODE as polCode,POD as podCode,PAYER_ID as payerCode,EMAIL as email"
			+ " from mlo_master_dtl where MLO_CODE = ?";
	
	public static final String SELECT_MLO_DTL_WITH_PAYER = "select PAYER_SHORT_NAME || '-' || PAYER_NAME as payerName, PORT_CODE as polCode,POD as podCode,PAYER_ID as payerCode,EMAIL as email from mlo_master_dtl mmd join payer_master pm on mmd.payer_id = pm.payer_code where MLO_CODE = ?";
	
	public static final String UPDATE_MLO_QUERY = "update mlo_master set MLO_NAME=?, MLO_ADDRESS=?, MLO_ADDRESS1=?, "
			+ "MLO_COUNTRY_ID=?, MLO_OFF_TEL_NUM=?,  MLO_FAX_NUM=?, "
			+ "MLO_TELEX_NUM=?, MLO_EMAIL=?, MLO_CREDIT_LIMIT=?, "
			+ "MLO_CURR_CODE=?, MLO_EXG_RATE=?, MLO_CONTACT_TEL_NUM=?, "
			+ "MLO_CONTACT_FAX_NUM=?, MLO_TYPE=?, MLO_ACTIVE=?, "
			+ "MLO_JV_TYPE_SHARE_RVC=?, MLO_JV_TYPE_SLOT_SWAP=?, "
			+ "MLO_JV_TYPE_COST=?, MLO_JV_TYPE_DEAD_FREIGHT=?, EMAIL_BOOKING=?,"
			+ " EMAIL_PRICING_SALES = ?, EMAIL_OPERATIONS = ?, "
			+ "EMAIL_FINANCE = ?, MLO_BOOKING_CONTACT_PERSON = ?, "
			+ "MLO_PRICING_CONTACT_PERSON = ?, MLO_OPERATION_CONTACT_PERSON = ?"
			+ ", MLO_FINANCE_CONTACT_PERSON = ?, MLO_BOOKING_EMAIL = ?, "
			+ "MLO_PRICING_EMAIL = ?, MLO_OPERATION_EMAIL = ?, "
			+ "MLO_FINANCE_EMAIL = ?, MLO_SHORT_NAME = ?,modified_by = ?,"
			+ "modified_date=current_timestamp ,bl_related=?,type_of_cust=?,mlo_city=?,"
			+ "COMPANY_TYPE=?,MLO_AREA=?,ATTACH_FILE_FORMAT=?,CATEGORY=?,"
			+ "DEPOSITAMT=?,CONTROLLING_AGENT=?, SLOT_TYPE= ?, "
			+ "credit_block_status=?,credit_mlo_type=?,MLO_OR_PAYER=?,PAYMENT_CENTER_COUNTRY=?,IS_VSL_OPERATOR=?,MLO_CATEGORY=?,RELATED_PARTY = ?,IS_SUB_SLOT =?, "
			+ " CREDIT_AMNT = ?,CREDIT_DAYS = ? , FINANCE_ATTN = ? ,INVOICE_MAIL = ?, VAT_NO = ?,centralized_active=?,arrival_notice_email=?,legal_approve = ?,territory_code = ?,sales_person = ? where MLO_CODE = ?";
	
	public static final String UPDATE_MLO_CC_QUERY = " update mlo_master set type_of_cust=?, DEPOSITAMT=?, CREDIT_AMNT=?, CREDIT_DAYS=?, modified_by=?,modified_date=now() where MLO_CODE = ? ";
	
	/*
	 * public static final String SELECT_MLO_OUT =
	 * "select company_id,sum(LOCALTOTAL) as Outstanding,sum(OTHERTOTAL) as AMOUNT_USD,mlo_short_name from PROCFORACCREC_VW,mlo_master"
	 * +
	 * " where INVOICE_DT >= TO_DATE(?,'yyyy/mm/dd') and INVOICE_DT <= TO_DATE(?,'yyyy/mm/dd') and mlo_short_name=? and  company_id=? and CUSTOMER=? group by company_id ,mlo_short_name order by 2 desc	"
	 * ;
	 */

	// public static final String SELECT_MLO_OUT_OLD =
	// "select company_id,sum(LOCALTOTAL) as Outstanding,sum(OTHERTOTAL) as
	// AMOUNT_USD "
	// + "from PROCFORACCREC_VW where INVOICE_DT >= TO_DATE(?,'yyyy/mm/dd') " +
	// "and INVOICE_DT <= TO_DATE(?,'yyyy/mm/dd') and company_id=? " +
	// "and CUSTOMER in (select customer_code from customer_group_detail_master
	// where "
	// +
	// "customer_group_id = (select customer_group_id from
	// customer_group_detail_master where customer_code=?)) "
	// + "group by company_id order by 2 desc";
	public static final String get_oldRemarks = "SELECT array_to_string(array_agg(distinct remarks),', ') AS remarks FROM mlo_master_remarks where mlo_code=? GROUP BY mlo_code;";
	
	public static final String SELECT_COUNTRYFORPAYMENT_TERMS_NAME = "select LOCATION from company_master where COMPANY_CODE=?";

	/*
	 * public static final String SELECT_MLO_TTEUS =
	 * "select * from MLO_teus_ranking where MLO=? and company_id=?";
	 */
	public static final String SELECT_MLO_TTEUS = "select * from ( " + "select  customer_group_id, company_id, total, ranking from ( "
			+ "select distinct customer_group_id, company_id, sum(cast(total as integer)) as total,ranking as ranking from mlo_teus_ranking r, "
			+ "(select customer_group_id, mlo_short_name from customer_group_detail_master cd, mlo_master m "
			+ "where cd.customer_code=m.mlo_code) temp where r.mlo=temp.mlo_short_name "
			+ "group by customer_group_id, company_id,ranking order by 3 desc) ttemp) rtemp "
			+ "where customer_group_id = (select customer_group_id from customer_group_detail_master cd, mlo_master m "
			+ "where m.mlo_code=cd.customer_code and m.mlo_short_name=? limit 1) and company_id = ?";
	/*
	 * public static final String SELECT_MLO_INCOME =
	 * "select * from MLO_income_ranking where MLO=? and company_id=?";
	 */
	public static final String SELECT_MLO_INCOME = "select * from ( " + "select  customer_group_id, company_id, total, ranking from ( "
			+ "select distinct customer_group_id, company_id, sum(cast(total as integer)) as total,ranking as ranking from MLO_income_ranking r, "
			+ "(select customer_group_id, mlo_short_name from customer_group_detail_master cd, mlo_master m "
			+ "where cd.customer_code=m.mlo_code) temp where r.mlo=temp.mlo_short_name "
			+ "group by customer_group_id, company_id,ranking  order by 3 desc) ttemp) rtemp "
			+ "where customer_group_id = (select customer_group_id from customer_group_detail_master cd, mlo_master m "
			+ "where m.mlo_code=cd.customer_code and m.mlo_short_name=? limit 1) and company_id = ?";

	/*
	 * public static final String SELECT_MLO_OUSTANDING_AMOUNT =
	 * "select * from MLO_Outstanding_Amount_Ranking where MLO=? and company_id=?"
	 * ;
	 */
	
	public static final String SELECT_MLO_TTEUS_RANK = "select * from cust_teus_income_outstanding_rank(?) ";

	public static final String SELECT_MLO_OUSTANDING_AMOUNT = "select * from ( "
			+ "select  customer_group_id, company_id, totalamount, ranking as rank from ( "
			+ "select distinct customer_group_id, company_id, sum(cast(totalamount as integer)) as totalamount, ranking as ranking "
			+ "from MLO_Outstanding_Amount_Ranking r,(select customer_group_id, mlo_short_name "
			+ "from customer_group_detail_master cd, mlo_master m where cd.customer_code=m.mlo_code) temp "
			+ "where r.mlo=temp.mlo_short_name group by customer_group_id, company_id, ranking order by 3 desc) ttemp) rtemp "
			+ "where customer_group_id = (select customer_group_id from customer_group_detail_master cd, "
			+ "mlo_master m where m.mlo_code=cd.customer_code and m.mlo_short_name=? limit 1) and company_id = ?";

	public static final String FETCHING_CREDITLIMIT_DETAILS = "select upper(group_name) ,credit_limit_amt ,credit_limit_days from credit_group_hdr b,credit_group_dtl c where c.GROUP_ID=b.GROUP_ID and mlo=?";

	public static final String INSERT_CUSTOMER_COMM_DETAIL = "insert into MLO_COMMUNICATION_DTL (MLO_COMM_ID ,MLO_CODE,"
			+ "MLO_COMM_MEDIUM,MLO_INBOUND_OUTBOUND,MLO_SUBJECT,MLO_MESSAGE,MLO_MEET_CALL_DATE,MLO_REFERRAL,"
			+ "MLO_NEXT_FOLLOWUP_DATE,MLO_ASSIGNED_TO,CREATED_BY,PERSON_MET) values (?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String GET_MLOCOMMID = "SELECT \r\n" + 
			"  CASE \r\n" + 
			"    WHEN MAX(MLO_COMM_ID) IS NULL THEN '00001'\r\n" + 
			"    ELSE LPAD(CAST(CAST(SUBSTRING(MAX(MLO_COMM_ID), 3) AS INT) + 1 AS TEXT), 5, '0')\r\n" + 
			"  END AS NEW_MLO_COMM_ID\r\n" + 
			"FROM MLO_COMMUNICATION_DTL\r\n" + 
			"WHERE MLO_COMM_ID ~* ?;";

	public static final String SELECT_CUSTOMER_COMM_DETAIL = "select * from"
			+ " (select MLO_COMM_ID as customCommId,MLO_CODE as customId ,MLO_COMM_MEDIUM as"
			+ " customCommunicate,MLO_INBOUND_OUTBOUND as customBound,MLO_SUBJECT as subject,MLO_MESSAGE as message,"
			+ " to_char(MLO_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,MLO_REFERRAL as referral ,"
			+ " to_char(MLO_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,MLO_ASSIGNED_TO as assignedTo ,e.EMP_NAME as assignedName,person_met personmet"
			+ " from MLO_COMMUNICATION_DTL Inner join employee_master e on" + " e.EMP_ID = MLO_COMMUNICATION_DTL.MLO_ASSIGNED_TO where MLO_CODE = ?"
			+ " UNION" + " (select MLO_COMM_ID as customCommId,MLO_CODE as customId ,MLO_COMM_MEDIUM as"
			+ " customCommunicate,MLO_INBOUND_OUTBOUND as customBound,MLO_SUBJECT as subject,MLO_MESSAGE as message,"
			+ " to_char(MLO_MEET_CALL_DATE, 'dd/mm/yyyy hh:mm')  AS meetCallDate,MLO_REFERRAL as referral ,"
			+ " to_char(MLO_NEXT_FOLLOWUP_DATE ,'dd/mm/yyyy hh:mm') as  nextFollowUpDate ,MLO_ASSIGNED_TO as assignedTo ,"
			+ " MLO_ASSIGNED_TO as assignedName,person_met personmet"
			+ " from MLO_COMMUNICATION_DTL  where MLO_CODE = ? and (mlo_assigned_to is null or mlo_assigned_to='')) ) as temp order by customCommId Desc";

	public static final String UPDATE_CUSTOMER_COMM_DETAIL = "update  MLO_COMMUNICATION_DTL set MLO_COMM_MEDIUM = ?,"
			+ " MLO_INBOUND_OUTBOUND = ?,MLO_SUBJECT = ?,MLO_MESSAGE = ?  , MLO_MEET_CALL_DATE = ?, "
			+ " MLO_REFERRAL = ? , MLO_NEXT_FOLLOWUP_DATE = ? , MLO_ASSIGNED_TO = ?,"
			+ "MODIFIED_BY=?,"
			+ "MODIFIED_ON=current_timestamp,person_met=? " 
			+ "  where MLO_comm_id = ? and MLO_CODE = ? ";

	public static final String DELETE_CUSTOMER_COMM_DETAIL = "delete from MLO_COMMUNICATION_DTL where MLO_COMM_ID = ? and MLO_CODE =?";

	public static final String GET_REFERRAL_LIST = "select distinct MLO_REFERRAL as id , MLO_REFERRAL as text from MLO_COMMUNICATION_DTL" + " where "
			+ " MLO_REFERRAL NOT in('Manager','Media') and MLO_REFERRAL is not null order by MLO_REFERRAL";

	public static final String GET_MLO_CODE = "select MLO_CODE from mlo_master where MLO_SHORT_NAME = ? ";

	public static final String CHECK_CUSTOMER_NAME = "select count(MLO_NAME) from mlo_master where MLO_NAME = ? ";

	public static final String CHECK_CUSTOMER_NAME_FORUPDATE = "select count(MLO_NAME)" + " from mlo_master where MLO_NAME = ? and "
			+ "mlo_code != ? ";
	
	public static final String SELECT_CUSTOMER_CATEGORY_DETAIL = "SELECT mlo_code,to_char(from_date,'dd/mm/yyyy') as fromDate,to_char(to_date,'dd/mm/yyyy') as toDate,mlo_category as customer_category FROM MLO_CATEGORY_DTL WHERE mlo_code = ?";
	
	public static final String INSERT_CUSTOMER_CATEGORY_DETAIL = "insert into MLO_CATEGORY_DTL(mlo_code,from_date,mlo_category) VALUES(?,to_timestamp(?,'dd/mm/yyyy HH24:MI'),?)";
	
	public static final String UPDATE_CUSTOMER_CATEGORY_DETAIL = "update  mlo_category_dtl set  to_date = to_timestamp(?,'dd/mm/yyyy HH24:MI') - interval '1 day'  where mlo_code = ? AND from_date = to_timestamp(?,'dd/mm/yyyy HH24:MI')";
	
	public static final String DELETE_CUSTOMER_Categroy_DETAIL = " delete from MLO_CATEGORY_DTL where mlo_code = ? ";
	
	public static final String Check = "select count(*) from MLO_CATEGORY_DTL where mlo_code = ? and mlo_category = ?";
	
	public static final String CheckCategoryCount = "select count(*) from mlo_category_dtl  where from_date::date >= to_date(?,'dd/mm/yyyy') and mlo_code = ?";
	
	public static final String INSERT_OLD_CUSTOMER_CATEGORY_DETAIL = "insert into MLO_CATEGORY_DTL(mlo_code,to_date,mlo_category) VALUES(?,to_timestamp(?,'dd/mm/yyyy HH24:MI') - interval '1 day',?)";
	
	public static final String GET_Check_Category = "SELECT mlo_code, mlo_category 	FROM mlo_master WHERE EXISTS (SELECT 1 FROM mlo_category_dtl WHERE mlo_code = ? and  mlo_code = ?)";
	
	public static final String GET_Date = "select to_char(max(from_date),'dd/mm/yyyy HH24:MI') as from_date ,mlo_code from mlo_category_dtl  where mlo_code = ? group by mlo_code limit 1";
	
	//public static final String UPDATE_CUSTOMER_CATEGORY_DETAIL = "update MLO_CATEGORY_DTL set mlo_code = ? ,from_date = ? ,to_date = ? ,mlo_category = ? where mlo_code = ?";

	public static String CHECK_CUSTOMER_ACCT_HEAD = "SELECT distinct CASE WHEN (select max(acct_head_code )from mlo_master where acct_head_code~*?) IS NULL  THEN '0001' ELSE  lpad(cast(cast((SUBSTRING((select max(acct_head_code) from mlo_master where acct_head_code~*?),5)) as int)+1  as text),4,'0') END FROM mlo_master";
	
	//public static String CHECK_RIGHTS = "select  count(*) from user_rights_new  where form_property_id in (select form_property_id from form_property  where form_code  ='F0200' and property_code='C') and company_user_id in (select company_user_id from company_user  where user_id =? and company_code=?);";
	
	public static String CHECK_RIGHTS = "select  count(*) from user_rights_new  where form_property_id in (select form_property_id from form_property  where form_code  ='F3838' and property_code='C') and company_user_id in (select company_user_id from company_user  where user_id =? and company_code=?);";
	
	public static String GET_Category = " SELECT mlo_code, mlo_category FROM mlo_master WHERE mlo_code=?";

	public static String GET_COUNT_Category_DTL = " select count(*) from mlo_category_dtl  where mlo_code=? ";
	
	public static String GET_Category_DTL = " select from_date as fromDate,to_date as toDate,mlo_category as oldCategory from (select coalesce(to_char(from_date,'DD-MM-YYYY'),'01-01-2018'::varchar) as from_date,coalesce(to_char(to_date,'DD-MM-YYYY'),'Till Date'::varchar) as to_date,mlo_category from mlo_category_dtl  where mlo_code=?) x order by to_date(from_date,'DD-MM-YYYY') asc " ;
	
	public static String INSERT_FILES="insert into customerdata_files(MLO_CODE,file_name,file_path) values(?,?,?)";

	public static String getFileList="select file_name as filename,MLO_CODE customerCode from customerdata_files where MLO_CODE= ?";
	
	public static final String delete_Files = "delete from customerdata_files where MLO_CODE = ? and file_name=? ";
	public static final String delete_file = "delete from customerdata_files where MLO_CODE = ?";

	public static final String SELECT_CP = "select customerCode  as customerCode,customerName  as customerName,tradeAddress  as address,location  as countryName, "
			+ " teleFax  as telOfficeNum,email  as email, emc.emp_name  as createdBy,'Y' as active "
			+ " ,to_char(cp.CREATED_DT,'dd/mm/yyyy') as createdDate, emm.emp_name as modifiedBy, "
			+ " to_char(cp.MODIFIED_DT,'dd/mm/yyyy') as modifiedDate,vatgst as vatNo "
			+ " from CustomerPayerCode_Temp cp "
			+ " LEFT JOIN EMPLOYEE_MASTER  EMM ON cp.modified_by = EMM.EMP_ID "
			+ " LEFT JOIN EMPLOYEE_MASTER  EMC ON cp.created_by = EMC.EMP_ID  where customerCode = ?";
	
	public static final String INSERT_FILES_CCA = "insert into customerdata_files_cca(MLO_CODE,file_name,file_path,passkey,original_pass_key,file_added_by,file_added_dt) values(?,?,?,?,?,?,now())";

	public static final String DELETE_MLO_EMAIL_BANK = " delete from  email_bank where customer_name = ? ";

	public static final String Update_Email_Bank = " update email_bank set mlo_active=? where customer_name = ? ";

	public static final String CheckE_mail_Bank = "select count(*) from  email_bank where customer_name=? ";
			
	
	public static String getFileListCCA="select file_name as filename,file_path as filepath,MLO_CODE customerCode,passkey,original_pass_key orgpasskey,false newFile from customerdata_files_cca where MLO_CODE= ?";

	
	public static String GETBOOKINGREQUESTLIST_FOR_PROFILE() {
	    return " select mlo_master.mlo_code,\r\n" + 
	    		"       dtl.ex_voyage AS exvoyage,\r\n" + 
	    		"       dtl.weight,\r\n" + 
	    		"       hdr.book_req_id AS bookingRequestNo,\r\n" + 
	    		"       hdr.voyage_no,\r\n" + 
	    		"       vm.VESSEL_NAME AS vesselId,\r\n" + 
	    		"       dtl.book_dtl_id AS bookingDetailId,\r\n" + 
	    		"       dtl.total_tues AS totTeus,\r\n" + 
	    		"       dtl.stack AS stackCode,\r\n" + 
	    		"       dtl.POL AS pol,\r\n" + 
	    		"       dtl.POD AS pod,\r\n" + 
	    		"       mlo_master.mlo_name AS mloname,\r\n" + 
	    		"       TO_CHAR(dtl.BOOK_REQ_DT, 'dd/MM/yyyy') AS bookReqDt\r\n" + 
	    		"FROM BOOKING_REQUEST_DETAIL dtl\r\n" + 
	    		"JOIN mlo_master\r\n" + 
	    		"     ON mlo_master.mlo_code = dtl.mlo\r\n" + 
	    		"JOIN BOOKING_REQUEST_HEADER hdr\r\n" + 
	    		"     ON hdr.book_req_id = dtl.book_req_id\r\n" + 
	    		"JOIN sector_master s\r\n" + 
	    		"     ON s.sector_code = hdr.sector_id\r\n" + 
	    		"JOIN VESSEL_MASTER vm\r\n" + 
	    		"     ON vm.VESSEL_CODE = hdr.VESSEL_ID\r\n" + 
	    		"WHERE dtl.POD IS NOT NULL\r\n" + 
	    		"AND mlo_master.mlo_code = ?\r\n" + 
	    		"ORDER BY hdr.CREATED_DATE DESC ";
	}


	

}
