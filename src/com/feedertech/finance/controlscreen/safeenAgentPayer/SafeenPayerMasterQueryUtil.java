package com.feedertech.finance.controlscreen.safeenAgentPayer;

public class SafeenPayerMasterQueryUtil {
	/*public static final String GET_CUSTOMER_LIST = "SELECT * from (select m.acct_head_code as acctCode ,m.PAYER_CODE as customerCode , m.PAYER_NAME as customerName, m.PAYER_SHORT_NAME as customerShortName, cm.COUNTRY_NAME as countryName,case when payer_active='Y' then 'YES' else 'NO' end as active from safeen_payer_master m,COUNTRY_MASTER cm where m.PAYER_COUNTRY_ID=cm.COUNTRY_ID and  payer_country_id  in (" + 
			" select distinct vendor_country_id from vendor_master where vendor_code in (select vendor_code from vendor_agent_mapping where emp_id = ? )) order by m.PAYER_CODE desc) as temp ";*/
	
	public static final String GET_CUSTOMER_LIST = "SELECT * from (select m.acct_head_code as acctCode ,m.PAYER_CODE as customerCode , m.PAYER_NAME as customerName, m.PAYER_SHORT_NAME as customerShortName, cm.COUNTRY_NAME as countryName,case when payer_active='Y' then 'YES' else 'NO' end as active from safeen_payer_master m,COUNTRY_MASTER cm where m.PAYER_COUNTRY_ID =cm.COUNTRY_ID and  payer_country_id  in ( "
			+ "select distinct vendor_country_id from vendor_master where vendor_code in (select vendor_code from vendor_agent_mapping where emp_id = ? )) order by m.PAYER_CODE desc) as temp "
			+ "union "
			+ "SELECT * from (select m.acct_head_code as acctCode ,m.PAYER_CODE as customerCode , m.PAYER_NAME as customerName, m.PAYER_SHORT_NAME as customerShortName, cm.payment_country as countryName,case when payer_active='Y' then 'YES' else 'NO' end as active from safeen_payer_master m,payment_master cm where m.payment_center_country =cm.payment_code and  payment_center_country  in ( "
			+ "select distinct vendor_country_id from vendor_master where vendor_code in (select vendor_code from vendor_agent_mapping where emp_id = ? )) order by m.PAYER_CODE desc) as temp";
	
	public static final String GET_CUSTOMER_LIST1 = "SELECT * from (select m.acct_head_code as acctCode ,m.PAYER_CODE as customerCode , m.PAYER_NAME as customerName, m.PAYER_SHORT_NAME as customerShortName, cm.COUNTRY_NAME as countryName,case when payer_active='Y' then 'YES' else 'NO' end as active from safeen_payer_master m,COUNTRY_MASTER cm where m.PAYER_COUNTRY_ID=cm.COUNTRY_ID  order by m.PAYER_CODE desc) as temp";
	
	public static final String GET_CUSTOMER_excel  = "select safeen_payer_master.Payer_CODE as customerCode,PAYER_NAME as customerName,PAYER_ADDRESS as address,acct_head_code as acctCode,"
			+  " sales_person as salesPerson,"
			+ " credit_days AS creditLimitDays, credit_amnt AS creditLimitAmt,"
			+ "PAYER_ADDRESS1 as address1,c.country_name as countryName,PAYER_OFF_TEL_NUM as telOfficeNum,PAYER_FAX_NUM as faxNo,"
			+ "PAYER_TELEX_NUM as telexNum,PAYER_EMAIL as email,PAYER_CREDIT_LIMIT as crLimit,PAYER_CURR_CODE as currency,"
			+ "PAYER_EXG_RATE as exchangeRate,PAYER_CONTACT_TEL_NUM as teleNumber,PAYER_CONTACT_FAX_NUM as faxNum,PAYER_TYPE as customerType,"
			+ "PAYER_ACTIVE as active,PAYER_JV_TYPE_SHARE_RVC as shareOfRVC,PAYER_JV_TYPE_SLOT_SWAP as slotSwap,"
			+ "PAYER_JV_TYPE_COST as costRevenueSpaceShare,PAYER_JV_TYPE_DEAD_FREIGHT as deadFreight,EMAIL_BOOKING as emailBooking,"
			+ "EMAIL_PRICING_SALES as emailPricing,EMAIL_OPERATIONS as emailOperations,EMAIL_FINANCE as emailFinance,"
			+ "PAYER_BOOKING_CONTACT_PERSON as bookingCntctPrsn,PAYER_PRICING_CONTACT_PERSON as pricingCntctPrsn,"
			+ "PAYER_OPERATION_CONTACT_PERSON as operationsCntctPrsn,PAYER_FINANCE_CONTACT_PERSON as financeCntctPrsn"
			+ ",PAYER_BOOKING_EMAIL as bookingCntctPrsnEmail,PAYER_PRICING_EMAIL as pricingCntctPrsnEmail,PAYER_OPERATION_EMAIL as operationsCntctPrsnEmail,"
			+ "PAYER_FINANCE_EMAIL as financeCntctPrsnEmail,PAYER_SHORT_NAME as customerShortName,"
			+ "to_char(CREATED_DATE,'dd/mm/yyyy') as createdDate,"
			+ "to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate,bl_related as blRelated,type_of_cust as typeOfCustGrp,"
			+ "mlo_city as city,COMPANY_TYPE as companyTypeGrp,MLO_AREA as area,ATTACH_FILE_FORMAT as attachFileGroup,CATEGORY as categoryWise ,DEPOSITAMT as depositAmt,"
			+ "CONTROLLING_AGENT as controllingAgent,SLOT_TYPE as slotOperator,credit_block_status as creditBlkStatus,credit_mlo_type as creditCustType,"
			+ "MLO_OR_PAYER as typeofCustomer,"
			+ " PAYMENT_CENTER_COUNTRY,PAYMENT_MASTER.payment_country  as paymentCenter,IS_VSL_OPERATOR as "
			+ " isVesselGrp,PAYER_CATEGORY as customer_category, case when pf.count>0 then 'Y' else 'N' end as fileAttachment from safeen_payer_master   "
			+ " left join country_master c on  payer_country_id=country_id "
            + " LEFT JOIN PAYMENT_MASTER  ON PAYMENT_MASTER.PAYMENT_CODE = safeen_payer_master.PAYMENT_CENTER_COUNTRY"
            + " LEFT JOIN (select count(*),pf.payer_code from payerdata_files pf group by pf.payer_code) pf ON pf.payer_code= safeen_payer_master.Payer_CODE ";      
			
	public static final String GET_CUSTOMER_SHORTNAME_LIST = "Select payer_Name as text,payer_short_name as id from safeen_payer_master order by payer_short_name";

	public static final String GET_COUNTRY_FOR_PAYMENT = "select payment_CODE as id, PAYMENT_COUNTRY as text from payment_master";
			//"select COMPANY_CODE as id, LOCATION as text from company_master order by LOCATION";

	public static final String GET_CURREENCY = "select CURRENCY_CODE as id, CURRENCY_NAME as text from currency_master order by CURRENCY_NAME";

	public static final String GET_PORT_LIST = "select PORT_CODE as id, PORT_NAME as text from port_master order by port_name";

	public static final String GET_COUNTRY_LIST = "select COUNTRY_ID as id, COUNTRY_NAME as text from country_master order by COUNTRY_NAME";
	
	public static final String GET_Location_LIST = "select location_code as id, location_name as text from location_master order by location_name";

	public static final String PAYER_NAME = "select PAYER_code as id,PAYER_name as text,acct_head_code from safeen_payer_master ORDER BY payer_NAME";

	public static final String CHECK_CUSTOMER_SHORTNAME = "select count(PAYER_short_name) from payer_master where PAYER_short_name = ? ";

	public static final String CHECK_CUSTOME_SHORTNAME_FORUPDATE = "select count(PAYER_short_name)"
			+ " from safeen_payer_master where PAYER_short_name = ? and " + "PAYER_code != ? ";

	public static final String INSERT_CUSTOMER = "insert into safeen_payer_master(PAYER_CODE,PAYER_NAME, PAYER_ADDRESS, PAYER_ADDRESS1, "
			+ "PAYER_COUNTRY_ID,  PAYER_OFF_TEL_NUM, PAYER_FAX_NUM, PAYER_TELEX_NUM, "
			+ "PAYER_EMAIL, PAYER_CREDIT_LIMIT, PAYER_CURR_CODE, PAYER_EXG_RATE, "
			+ "PAYER_CONTACT_TEL_NUM, PAYER_CONTACT_FAX_NUM, PAYER_TYPE,  PAYER_ACTIVE,"
			+ " PAYER_JV_TYPE_SHARE_RVC, PAYER_JV_TYPE_SLOT_SWAP, PAYER_JV_TYPE_COST,"
			+ " PAYER_JV_TYPE_DEAD_FREIGHT, EMAIL_BOOKING, EMAIL_PRICING_SALES, "
			+ "EMAIL_OPERATIONS, EMAIL_FINANCE, PAYER_BOOKING_CONTACT_PERSON, "
			+ "PAYER_PRICING_CONTACT_PERSON, PAYER_OPERATION_CONTACT_PERSON, "
			+ "PAYER_FINANCE_CONTACT_PERSON, PAYER_BOOKING_EMAIL, PAYER_PRICING_EMAIL"
			+ ", PAYER_OPERATION_EMAIL, PAYER_FINANCE_EMAIL, PAYER_SHORT_NAME,"
			+ "created_by,created_date,acct_head_code,bl_related,type_of_cust,"
			+ "mlo_CITY,COMPANY_TYPE,MLO_AREA,ATTACH_FILE_FORMAT,CATEGORY,DEPOSITAMT,"
			+ "CONTROLLING_AGENT,SLOT_TYPE,CREDIT_mlo_TYPE,mlo_OR_PAYER,PAYMENT_CENTER_COUNTRY,IS_VSL_OPERATOR,"
			+ "PAYER_CATEGORY,credit_amnt ,credit_days,sales_person,related_party,vat_no,payer_location) "
			+ "values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
			+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,current_timestamp,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String INSERT_Payer_Master_CUSTOMER = "insert into payer_master(PAYER_CODE,PAYER_NAME, PAYER_ADDRESS, PAYER_ADDRESS1, "
			+ "PAYER_COUNTRY_ID,  PAYER_OFF_TEL_NUM, PAYER_FAX_NUM, PAYER_TELEX_NUM, "
			+ "PAYER_EMAIL, PAYER_CREDIT_LIMIT, PAYER_CURR_CODE, PAYER_EXG_RATE, "
			+ "PAYER_CONTACT_TEL_NUM, PAYER_CONTACT_FAX_NUM, PAYER_TYPE,  PAYER_ACTIVE,"
			+ " PAYER_JV_TYPE_SHARE_RVC, PAYER_JV_TYPE_SLOT_SWAP, PAYER_JV_TYPE_COST,"
			+ " PAYER_JV_TYPE_DEAD_FREIGHT, EMAIL_BOOKING, EMAIL_PRICING_SALES, "
			+ "EMAIL_OPERATIONS, EMAIL_FINANCE, PAYER_BOOKING_CONTACT_PERSON, "
			+ "PAYER_PRICING_CONTACT_PERSON, PAYER_OPERATION_CONTACT_PERSON, "
			+ "PAYER_FINANCE_CONTACT_PERSON, PAYER_BOOKING_EMAIL, PAYER_PRICING_EMAIL"
			+ ", PAYER_OPERATION_EMAIL, PAYER_FINANCE_EMAIL, PAYER_SHORT_NAME,"
			+ "created_by,created_date,acct_head_code,bl_related,type_of_cust,"
			+ "mlo_CITY,COMPANY_TYPE,MLO_AREA,ATTACH_FILE_FORMAT,CATEGORY,DEPOSITAMT,"
			+ "CONTROLLING_AGENT,SLOT_TYPE,CREDIT_mlo_TYPE,mlo_OR_PAYER,PAYMENT_CENTER_COUNTRY,IS_VSL_OPERATOR,"
			+ "PAYER_CATEGORY,credit_amnt ,credit_days,sales_person,related_party,vat_no,payer_location,principal_agent) "
			+ "values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
			+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,current_timestamp,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GENERATE_CUSTOMER_CODE = "SELECT CASE WHEN MAX(payer_code) IS NULL  THEN 'P00000' ELSE rpad(MAX(payer_code),1,'P')|| lpad(cast(cast((SUBSTRING(MAX(payer_code),3)) as int)+1  as text),5,'0') END FROM safeen_payer_master";

	public static final String GET_COUNTRY_NAME = "select COUNTRY_NAME from country_master where COUNTRY_ID=?";

	public static final String GET_EXRATE = "select currency_default from currency_master where currency_code= ?";

	public static final String DELETE_MLO = "delete from safeen_payer_master where PAYER_CODE =?";

	/*public static final String SELECT_MLO = "select Payer_CODE as customerCode,PAYER_NAME as customerName,PAYER_ADDRESS as address,"
			+ "credit_days AS creditLimitDays, credit_amnt AS creditLimitAmt, employee_master.EMP_ID as salesPerson,"
			+ "PAYER_ADDRESS1 as address1,PAYER_COUNTRY_ID as countryName,PAYER_OFF_TEL_NUM as telOfficeNum,PAYER_FAX_NUM as faxNo,"
			+ "PAYER_TELEX_NUM as telexNum,PAYER_EMAIL as email,PAYER_CREDIT_LIMIT as crLimit,PAYER_CURR_CODE as currency,"
			+ "PAYER_EXG_RATE as exchangeRate,PAYER_CONTACT_TEL_NUM as teleNumber,PAYER_CONTACT_FAX_NUM as faxNum,PAYER_TYPE as customerType,"
			+ "PAYER_ACTIVE as active,PAYER_JV_TYPE_SHARE_RVC as shareOfRVC,PAYER_JV_TYPE_SLOT_SWAP as slotSwap,"
			+ "PAYER_JV_TYPE_COST as costRevenueSpaceShare,PAYER_JV_TYPE_DEAD_FREIGHT as deadFreight,EMAIL_BOOKING as emailBooking,"
			+ "EMAIL_PRICING_SALES as emailPricing,EMAIL_OPERATIONS as emailOperations,EMAIL_FINANCE as emailFinance,"
			+ "PAYER_BOOKING_CONTACT_PERSON as bookingCntctPrsn,PAYER_PRICING_CONTACT_PERSON as pricingCntctPrsn,"
			+ "PAYER_OPERATION_CONTACT_PERSON as operationsCntctPrsn,PAYER_FINANCE_CONTACT_PERSON as financeCntctPrsn"
			+ ",PAYER_BOOKING_EMAIL as bookingCntctPrsnEmail,PAYER_PRICING_EMAIL as pricingCntctPrsnEmail,PAYER_OPERATION_EMAIL as operationsCntctPrsnEmail,"
			+ "PAYER_FINANCE_EMAIL as financeCntctPrsnEmail,PAYER_SHORT_NAME as customerShortName,"
			+ "to_char(CREATED_DATE,'dd/mm/yyyy') as createdDate,"
			+ "to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate,bl_related as blRelated,type_of_cust as typeOfCustGrp,"
			+ "mlo_city as city,COMPANY_TYPE as companyTypeGrp,MLO_AREA as area,ATTACH_FILE_FORMAT as attachFileGroup,CATEGORY as categoryWise ,DEPOSITAMT as depositAmt,"
			+ "CONTROLLING_AGENT as controllingAgent,SLOT_TYPE as slotOperator,credit_block_status as creditBlkStatus,"
			+ "credit_mlo_type as creditCustType,MLO_OR_PAYER as typeofCustomer,PAYMENT_CENTER_COUNTRY "
			+ " as paymentCenter,IS_VSL_OPERATOR as isVesselGrp,PAYER_CATEGORY as customer_category "
			+  " from safeen_payer_master  left join employee_master on safeen_payer_master.sales_person = employee_master.emp_id "		
			+  " where PAYER_CODE = ?";*/
	

	public static final String SELECT_MLO = "select Payer_CODE as customerCode,PAYER_NAME as customerName,PAYER_ADDRESS as address,"
			+ " credit_days AS creditLimitDays, credit_amnt AS creditLimitAmt, sales_person as salesPerson,"
			+ " PAYER_ADDRESS1 as address1,PAYER_COUNTRY_ID as countryName,PAYER_OFF_TEL_NUM as telOfficeNum,PAYER_FAX_NUM as faxNo,"
			+ " PAYER_TELEX_NUM as telexNum,PAYER_EMAIL as email,PAYER_CREDIT_LIMIT as crLimit,PAYER_CURR_CODE as currency,"
			+ " PAYER_EXG_RATE as exchangeRate,PAYER_CONTACT_TEL_NUM as teleNumber,PAYER_CONTACT_FAX_NUM as faxNum,PAYER_TYPE as customerType,"
			+ " PAYER_ACTIVE as active,PAYER_JV_TYPE_SHARE_RVC as shareOfRVC,PAYER_JV_TYPE_SLOT_SWAP as slotSwap,"
			+ " PAYER_JV_TYPE_COST as costRevenueSpaceShare,PAYER_JV_TYPE_DEAD_FREIGHT as deadFreight,EMAIL_BOOKING as emailBooking,"
			+ " EMAIL_PRICING_SALES as emailPricing,EMAIL_OPERATIONS as emailOperations,EMAIL_FINANCE as emailFinance,"
			+ " PAYER_BOOKING_CONTACT_PERSON as bookingCntctPrsn,PAYER_PRICING_CONTACT_PERSON as pricingCntctPrsn,"
			+ " PAYER_OPERATION_CONTACT_PERSON as operationsCntctPrsn,PAYER_FINANCE_CONTACT_PERSON as financeCntctPrsn"
			+ " ,PAYER_BOOKING_EMAIL as bookingCntctPrsnEmail,PAYER_PRICING_EMAIL as pricingCntctPrsnEmail,PAYER_OPERATION_EMAIL as operationsCntctPrsnEmail,"
			+ " PAYER_FINANCE_EMAIL as financeCntctPrsnEmail,PAYER_SHORT_NAME as customerShortName,"
			+ " to_char(CREATED_DATE,'dd/mm/yyyy') as createdDate,"
			+ " emm.emp_name as modifiedBy, emc.emp_name  as createdBy ,"
			
			+ " to_char(MODIFIED_DATE,'dd/mm/yyyy') as modifiedDate,bl_related as blRelated,type_of_cust as typeOfCustGrp,"
			+  " mlo_city as city,COMPANY_TYPE as companyTypeGrp,MLO_AREA as area,ATTACH_FILE_FORMAT as attachFileGroup,CATEGORY as categoryWise ,DEPOSITAMT as depositAmt,"
			+ " CONTROLLING_AGENT as controllingAgent,SLOT_TYPE as slotOperator,credit_block_status as creditBlkStatus,"
			+ " credit_mlo_type as creditCustType,MLO_OR_PAYER as typeofCustomer,PAYMENT_CENTER_COUNTRY "
			+ "  as paymentCenter,IS_VSL_OPERATOR as isVesselGrp,PAYER_CATEGORY as customer_category,related_party relatedParty, vat_no vatNo,payer_location as location "
			+  " from safeen_payer_master   LEFT JOIN EMPLOYEE_MASTER "  
            +  " EMM ON safeen_payer_master.MODIFIED_BY = EMM.EMP_ID  LEFT JOIN EMPLOYEE_MASTER  EMC ON safeen_payer_master.CREATED_BY  = EMC.EMP_ID "	
			+  " where PAYER_CODE = ? ";

	public static final String INSERT_PAYER_UPDATE_REASON = "insert into safeen_payer_master_remarks(payer_code, created_by, created_date, remarks) values(?, ?, now(), ?)";

	public static final String UPDATE_MLO_QUERY = "update safeen_payer_master set PAYER_NAME=?, PAYER_ADDRESS=?, PAYER_ADDRESS1=?, "
			+ "PAYER_COUNTRY_ID=?, PAYER_OFF_TEL_NUM=?,  PAYER_FAX_NUM=?, "
			+ "PAYER_TELEX_NUM=?, PAYER_EMAIL=?, PAYER_CREDIT_LIMIT=?, "
			+ "PAYER_CURR_CODE=?, PAYER_EXG_RATE=?, PAYER_CONTACT_TEL_NUM=?, "
			+ "PAYER_CONTACT_FAX_NUM=?, PAYER_TYPE=?, PAYER_ACTIVE=?, "
			+ "PAYER_JV_TYPE_SHARE_RVC=?, PAYER_JV_TYPE_SLOT_SWAP=?, "
			+ "PAYER_JV_TYPE_COST=?, PAYER_JV_TYPE_DEAD_FREIGHT=?, EMAIL_BOOKING=?,"
			+ " EMAIL_PRICING_SALES = ?, EMAIL_OPERATIONS = ?, "
			+ "EMAIL_FINANCE = ?, PAYER_BOOKING_CONTACT_PERSON = ?, "
			+ "PAYER_PRICING_CONTACT_PERSON = ?, PAYER_OPERATION_CONTACT_PERSON = ?"
			+ ", PAYER_FINANCE_CONTACT_PERSON = ?, PAYER_BOOKING_EMAIL = ?, "
			+ "PAYER_PRICING_EMAIL = ?, PAYER_OPERATION_EMAIL = ?, "
			+ "PAYER_FINANCE_EMAIL = ?, PAYER_SHORT_NAME = ?,modified_by = ?,"
			+ "modified_date=current_timestamp ,bl_related=?,type_of_cust=?,mlo_city=?,"
			+ "COMPANY_TYPE=?,MLO_AREA=?,ATTACH_FILE_FORMAT=?,CATEGORY=?,"
			+ "DEPOSITAMT=?,CONTROLLING_AGENT=?, SLOT_TYPE= ?, "
			+ "credit_block_status=?,credit_mlo_type=?,MLO_OR_PAYER=?,PAYMENT_CENTER_COUNTRY=?,"
			+ "IS_VSL_OPERATOR=?,PAYER_CATEGORY=?, credit_amnt = ?, credit_days = ?, sales_person = ?,related_party=?, vat_no = ?, payer_location = ?  where PAYER_CODE = ?";
	
	public static final String UPDATE_MLO_CC_QUERY = " update safeen_payer_master set type_of_cust=?,DEPOSITAMT=?,credit_amnt=?,credit_days=?, modified_by=?,modified_date=now() where PAYER_CODE = ?  ";
	
	public static final String UPDATE_PAYER_FINANCE_NEW = "update safeen_payer_master set PAYER_CREDIT_LIMIT=?,credit_amnt=?,credit_days = ? ,type_of_cust = ?  ,PAYER_FINANCE_EMAIL = ?, "
			+ " modified_by = ?, modified_date=current_timestamp , COMPANY_TYPE=? where PAYER_CODE = ?";	

	public static final String SELECT_MLO_OUT = "select company_id,sum(LOCALTOTAL) as Outstanding,sum(OTHERTOTAL) as AMOUNT_USD "
			+ "from PROCFORACCREC_VW where INVOICE_DT >= TO_DATE(?,'yyyy/mm/dd') " + "and INVOICE_DT <= TO_DATE(?,'yyyy/mm/dd') and company_id=? "
			+ "and CUSTOMER in (select customer_code from customer_group_detail_master where "
			+ "customer_group_id = (select customer_group_id from customer_group_detail_master where customer_code=?)) "
			+ "group by company_id order by 2 desc";
	
	public static final String get_oldRemarks = "SELECT array_to_string(array_agg(distinct remarks),', ') AS remarks FROM safeen_payer_master_remarks where payer_code=? GROUP BY payer_code;";

	public static final String SELECT_COUNTRYFORPAYMENT_TERMS_NAME = "select LOCATION from company_master where COMPANY_CODE=?";

	public static final String SELECT_MLO_TTEUS = "select * from ( select  customer_group_id, company_id, total, ranking as ranking from "
			+ "( select distinct customer_group_id, company_id, sum(cast(total as int)) as total,ranking as ranking from mlo_teus_ranking r, "
			+ "(select customer_group_id, mlo_short_name from customer_group_detail_master cd, mlo_master m "
			+ "where cd.customer_code=m.mlo_code) temp where r.mlo=temp.mlo_short_name group by customer_group_id, company_id ,ranking "
			+ "order by 3 desc) ttemp) rtemp where customer_group_id = (select customer_group_id from customer_group_detail_master cd, "
			+ "mlo_master m "
			+ "where m.mlo_code=cd.customer_code and m.mlo_short_name=? limit 1) and "
			+ "company_id = ?";

	public static final String SELECT_MLO_INCOME = "select * from ( select  customer_group_id, company_id, total, ranking as ranking from "
			+ "( select distinct customer_group_id, company_id, sum(cast(total as int)) as total,ranking as ranking from MLO_income_ranking r, "
			+ "(select customer_group_id, mlo_short_name from customer_group_detail_master cd, mlo_master m "
			+ "where cd.customer_code=m.mlo_code) temp where r.mlo=temp.mlo_short_name group by customer_group_id, company_id,ranking "
			+ "order by 3 desc) ttemp) rtemp where customer_group_id = (select customer_group_id from customer_group_detail_master cd, "
			+ " mlo_master m where m.mlo_code=cd.customer_code and m.mlo_short_name=? limit 1) and company_id = ?";

	public static final String SELECT_MLO_OUSTANDING_AMOUNT = "select * from ( "
			+ "select  customer_group_id, company_id, totalamount, ranking as rank from ( "
			+ "select distinct customer_group_id, company_id, sum(cast(totalamount as int))as totalamount,ranking ranking "
			+ "from MLO_Outstanding_Amount_Ranking r,(select customer_group_id, mlo_short_name "
			+ "from customer_group_detail_master cd, mlo_master m where cd.customer_code=m.mlo_code) temp "
			+ "where r.mlo=temp.mlo_short_name group by customer_group_id, company_id,ranking order by 3 desc) ttemp) rtemp "
			+ "where customer_group_id = (select customer_group_id from customer_group_detail_master cd, "
			+ "mlo_master m where m.mlo_code=cd.customer_code and m.mlo_short_name=? limit 1) and company_id = ?";

	public static final String FETCHING_CREDITLIMIT_DETAILS = "select upper(group_name) ,credit_limit_amt ,credit_limit_days from credit_group_hdr b,credit_group_dtl c where c.GROUP_ID=b.GROUP_ID and mlo=?";

	public static final String GET_MLO_CODE = "select PAYER_CODE from safeen_payer_master where PAYER_SHORT_NAME = ? ";

	public static final String CHECK_CUSTOMER_NAME = "select count(PAYER_NAME) from payer_master where PAYER_NAME = ? ";

	public static final String CHECK_CUSTOMER_NAME_FORUPDATE = "select count(PAYER_NAME)" + " from safeen_payer_master where PAYER_NAME = ? and "
			+ "PAYER_code != ? ";

	public static final String GET_CONNECTED_CUSTOMERS =  "select md.mlo_code as customerCode , mh.mlo_curr_code as currency ,c.country_name, md.port_code pol,md.pod pod,"
			+ " mh.mlo_name as customerName  from mlo_master mh join  mlo_master_dtl md on md.mlo_code =  mh.mlo_code "
			+ " join  country_master c on c.country_id =  mh.mlo_country_id where md.payer_id = ? ";
	public static final String SELECT_HEAD_COUNT = "select count(acct_head_code) from safeen_payer_master where acct_head_code = ?";
		
	public static final String CHECK_PAYER_ACCT_HEAD = "SELECT distinct CASE WHEN (select max(acct_head_code )from safeen_payer_master where acct_head_code~*?) IS NULL  THEN '0001' ELSE  lpad(cast(cast((SUBSTRING((select max(acct_head_code) from safeen_payer_master where acct_head_code~*?),5)) as int)+1  as text),4,'0') END FROM safeen_payer_master";
	
	public static String INSERT_FILES="insert into payerdata_files(PAYER_CODE,file_name,file_path) values(?,?,?)";

	public static String getFileList="select file_name as filename,PAYER_CODE customerCode from payerdata_files where PAYER_CODE= ?";
	
	public static final String delete_Files = "delete from payerdata_files where PAYER_CODE = ? and file_name=? ";
	
	public static final String delete_file = "delete from payerdata_files where PAYER_CODE = ?";

	public static final String UPDATE_New_MLO_QUERY = "update PAYER_master set PAYER_NAME=?, PAYER_ADDRESS=?, PAYER_ADDRESS1=?, "
			+ "PAYER_COUNTRY_ID=?, PAYER_OFF_TEL_NUM=?,  PAYER_FAX_NUM=?, "
			+ "PAYER_TELEX_NUM=?, PAYER_EMAIL=?, PAYER_CREDIT_LIMIT=?, "
			+ "PAYER_CURR_CODE=?, PAYER_EXG_RATE=?, PAYER_CONTACT_TEL_NUM=?, "
			+ "PAYER_CONTACT_FAX_NUM=?, PAYER_TYPE=?, PAYER_ACTIVE=?, "
			+ "PAYER_JV_TYPE_SHARE_RVC=?, PAYER_JV_TYPE_SLOT_SWAP=?, "
			+ "PAYER_JV_TYPE_COST=?, PAYER_JV_TYPE_DEAD_FREIGHT=?, EMAIL_BOOKING=?,"
			+ " EMAIL_PRICING_SALES = ?, EMAIL_OPERATIONS = ?, "
			+ "EMAIL_FINANCE = ?, PAYER_BOOKING_CONTACT_PERSON = ?, "
			+ "PAYER_PRICING_CONTACT_PERSON = ?, PAYER_OPERATION_CONTACT_PERSON = ?"
			+ ", PAYER_FINANCE_CONTACT_PERSON = ?, PAYER_BOOKING_EMAIL = ?, "
			+ "PAYER_PRICING_EMAIL = ?, PAYER_OPERATION_EMAIL = ?, "
			+ "PAYER_FINANCE_EMAIL = ?, PAYER_SHORT_NAME = ?,modified_by = ?,"
			+ "modified_date=current_timestamp ,bl_related=?,type_of_cust=?,mlo_city=?,"
			+ "COMPANY_TYPE=?,MLO_AREA=?,ATTACH_FILE_FORMAT=?,CATEGORY=?,"
			+ "DEPOSITAMT=?,CONTROLLING_AGENT=?, SLOT_TYPE= ?, "
			+ "credit_block_status=?,credit_mlo_type=?,MLO_OR_PAYER=?,PAYMENT_CENTER_COUNTRY=?,"
			+ "IS_VSL_OPERATOR=?,PAYER_CATEGORY=?, credit_amnt = ?, credit_days = ?, sales_person = ?,related_party=?, vat_no = ?, payer_location = ?,principal_agent=?  where PAYER_CODE = ?";

}
