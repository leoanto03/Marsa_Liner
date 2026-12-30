package com.feedertech.finance.controlscreen.vendoragentmapping;

public class VendorAgentMappingQueryUtil {

	public static final String sCheckVendorNameandShortName = "SELECT count(*) FROM vendor_master WHERE  VENDOR_NAME=? OR VENDOR_SHORT_NAME =?";

	public static final String sCheckUpdateVendorNameandShortName = "SELECT count(*) FROM vendor_master WHERE VENDOR_CODE <> ? AND( VENDOR_NAME=? OR VENDOR_SHORT_NAME =?)";

	public static final String check_voyage_operator = "select count(*) From voyage where vessel_optr  = ?";

	public static final String GET_VENDOR_ID = "select vendor_code from vendor_master where acct_head_code = ?";

	public static final String DELETE_VENDOR_AGENT_MAPPING = "delete from vendor_agent_mapping where emp_id = ? and vendor_code = ? and acct_head_code = ?";
	
	public static String sGetVendorMasterList = " select VENDOR_CODE as vendorCode,VENDOR_NAME as vendorName, VENDOR_ADDRESS  as vendorAddress, VENDOR_ADDRESS1 as vendorAddress1, VENDOR_COUNTRY_ID as countryId, VENDOR_OFF_TEL_NUM as vendorOfficTelephno, VENDOR_FAX_NUM as vendorFaxNumber, VENDOR_EMAIL as vendorEmail, VENDOR_TELEX_NUM as telexNo, VENDOR_CREDIT_LIMIT as vendorCreditLimit, VENDOR_CURR_CODE as currencyCode, VENDOR_EXG_RATE as exchangrRate, VENDOR_CONTACT_PERSON as vendorContactPerson, VENDOR_CONTACT_EMAIL as vendorContactEmail, VENDOR_CONTACT_TEL_NUM as vendorContatcTelephno, VENDOR_CONTACT_FAX_NUM as vendorContactFaxNumber, VENDOR_TYPE , VENDOR_JV_TYPE, VENDOR_ACTIVE as vendorActive,VENDOR_CREDIT_PERIOD as vendorCreditPeriod, VENDOR_CREDIT_PERIOD_TYPE as vendorCreditPeriodType, VENDOR_CREDIT_AMT as vendorCreditAmount,VENDOR_CREDIT_AMT_TYPE as vendorCreditAmtType,BENE_BANK_ACCT_NUM as beneBankAcctNumber, BENE_BANK_ACCT_NAME , BENE_ADDRESS, BENE_SWIFT_CODE as beneSwiftCode, CORRES_BANK_ACCT_NUM as corressBankAccountNumner, CORRES_BANK_ACCT_NAME as corressBankAccountName, CORRES_BANK_ACCT_ADDR as corressBankAccountAddr, CORRES_BANK_SWIFT_CODE as corressBankSwiftCode,VENDOR_SHORT_NAME,BUNKER_SUPPLIER,acct_head_code accountHeadCode,country_name countryName, vat_no as vatNo, related_party as relatedParty from VENDOR_MASTER left join country_master co on co.country_id= VENDOR_COUNTRY_ID  order by vendor_code  desc" ;

	//VENDOR_ADDRESS , VENDOR_ADDRESS1, VENDOR_COUNTRY_ID, VENDOR_OFF_TEL_NUM, VENDOR_FAX_NUM , VENDOR_EMAIL , VENDOR_TELEX_NUM , VENDOR_CREDIT_LIMIT, VENDOR_CURR_CODE, VENDOR_EXG_RATE, VENDOR_CONTACT_PERSON, VENDOR_CONTACT_EMAIL, VENDOR_CONTACT_TEL_NUM, VENDOR_CONTACT_FAX_NUM, VENDOR_TYPE, VENDOR_JV_TYPE, VENDOR_ACTIVE,VENDOR_CREDIT_PERIOD, VENDOR_CREDIT_PERIOD_TYPE, VENDOR_CREDIT_AMT,VENDOR_CREDIT_AMT_TYPE,BENE_BANK_ACCT_NUM, BENE_BANK_ACCT_NAME, BENE_ADDRESS, BENE_SWIFT_CODE, CORRES_BANK_ACCT_NUM, CORRES_BANK_ACCT_NAME, CORRES_BANK_ACCT_ADDR, CORRES_BANK_SWIFT_CODE,VENDOR_SHORT_NAME,BUNKER_SUPPLIER from VENDOR_MASTER where VENDOR_CODE = ?";

	
	
	
	public static String sGetCurrencyList = "SELECT CURRENCY_CODE as id,CURRENCY_NAME as text FROM CURRENCY_MASTER ORDER BY CURRENCY_NAME ";

	public static String sGetCountryList = "SELECT COUNTRY_ID as id, COUNTRY_NAME as text FROM COUNTRY_MASTER ORDER BY COUNTRY_NAME";

	public static String sGetExchangeRate = "select currency_default from currency_master where currency_code =?";

	// public static String sAutoGenerateNumber =
	// "select 'V'||
	// nvl(lpad(to_char(max(to_number(substr(VENDOR_CODE,2)))+1),decode(length(to_char(max(to_number(substr(VENDOR_CODE,2)))+1)),1,5,2,5,3,5,4,5,5,5,length(to_char(max(to_number(substr(VENDOR_CODE,2)))+1))),'0'),'00001')
	// from vendor_master where VENDOR_CODE like 'V%'";
	public static String sAutoGenerateNumber = "SELECT CASE WHEN MAX(vendor_code) IS NULL  THEN 'V00000' ELSE rpad(MAX(vendor_code),1,'V')|| lpad(cast(cast((SUBSTRING(MAX(vendor_code),3)) as int)+1  as text),5,'0') END as vendor_code FROM vendor_master";
	public static String sInsertVendorMasterDetails = "INSERT INTO VENDOR_MASTER (VENDOR_CODE,VENDOR_NAME,VENDOR_ADDRESS,VENDOR_ADDRESS1,VENDOR_COUNTRY_ID,	VENDOR_OFF_TEL_NUM,	VENDOR_FAX_NUM,	VENDOR_EMAIL,VENDOR_TELEX_NUM,VENDOR_CREDIT_LIMIT,VENDOR_CURR_CODE,VENDOR_EXG_RATE,VENDOR_CONTACT_PERSON,VENDOR_CONTACT_EMAIL,VENDOR_CONTACT_TEL_NUM,VENDOR_CONTACT_FAX_NUM,VENDOR_TYPE,VENDOR_JV_TYPE,	VENDOR_ACTIVE,	VENDOR_CREDIT_PERIOD,VENDOR_CREDIT_PERIOD_TYPE,	VENDOR_CREDIT_AMT,VENDOR_CREDIT_AMT_TYPE,BENE_BANK_ACCT_NUM,BENE_BANK_ACCT_NAME,BENE_ADDRESS,BENE_SWIFT_CODE,CORRES_BANK_ACCT_NUM,CORRES_BANK_ACCT_NAME,CORRES_BANK_ACCT_ADDR,CORRES_BANK_SWIFT_CODE,VENDOR_SHORT_NAME,BUNKER_SUPPLIER,Acct_head_code,CREATED_BY,CREATED_DATE) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,sysdate)";

	public static String sUpdateVendorMasterDetails = "";

	public static String sDeleteVendorMasterDetails = "DELETE FROM VENDOR_MASTER WHERE  VENDOR_CODE = ?";

	public static String sGetVendorMasterDetails = "select VENDOR_CODE ,VENDOR_NAME, VENDOR_ADDRESS , VENDOR_ADDRESS1, VENDOR_COUNTRY_ID, VENDOR_OFF_TEL_NUM, VENDOR_FAX_NUM , VENDOR_EMAIL , VENDOR_TELEX_NUM , VENDOR_CREDIT_LIMIT, VENDOR_CURR_CODE, VENDOR_EXG_RATE, VENDOR_CONTACT_PERSON, VENDOR_CONTACT_EMAIL, VENDOR_CONTACT_TEL_NUM, VENDOR_CONTACT_FAX_NUM, VENDOR_TYPE, VENDOR_JV_TYPE, VENDOR_ACTIVE,VENDOR_CREDIT_PERIOD, VENDOR_CREDIT_PERIOD_TYPE, VENDOR_CREDIT_AMT,VENDOR_CREDIT_AMT_TYPE,BENE_BANK_ACCT_NUM, BENE_BANK_ACCT_NAME, BENE_ADDRESS, BENE_SWIFT_CODE, CORRES_BANK_ACCT_NUM, CORRES_BANK_ACCT_NAME, CORRES_BANK_ACCT_ADDR, CORRES_BANK_SWIFT_CODE,VENDOR_SHORT_NAME,BUNKER_SUPPLIER,VAT_NO, related_party as relatedParty from VENDOR_MASTER where VENDOR_CODE = ?";

	// public static String CHECKEXISTSACCOUNTHEAD =
	// "SELECT COUNT(*) FROM VENDOR_MASTER WHERE ACCT_HEAD_CODE like ? ";
	public static String CHECKEXISTSACCOUNTHEAD = "SELECT distinct CASE WHEN (select max(acct_head_code )from vendor_master where acct_head_code~*?) IS NULL  THEN '0001' ELSE "
			+" lpad(cast(cast((SUBSTRING((select max(acct_head_code) from vendor_master where acct_head_code~*?),5)) as int)+1  as text),4,'0') END FROM vendor_master ";

	public static String CHECK_VO_FOR_VESSEL = "select case when count(*)>0 then true else false end from vessel_master where owners = ?";

	//public static Object GET_EMPLOYEE_LIST="";

	public static String GETEMPLIST="select e.emp_id as id,e.emp_id || ' - ' || e.emp_name as text,e.port as port from employee_master e where e.status ='Y' and e.sa_right='Y'\r\n" + 
			"";

	public static String GETVENDORLIST="select v.acct_head_code as id,v.vendor_name as text,c.country_name as vendorCountry from vendor_master v\r\n" + 
			"inner join country_master c on country_id = v.vendor_country_id";

	public static String SAVE_VENDORAGENTMAPPING="insert into vendor_agent_mapping (emp_id,vendor_code,acct_head_code)values(?,?,?)";


	public static String CHECK_VENDORID="select vendor_code  from vendor_master where acct_head_code=?";

	public static String sGetVendorAgentMappingList="select e.emp_id as empId,e.emp_name as empName,e.port as port,vm.acct_head_code as vendorCode,vm.vendor_name as vendorName,c.country_name as vendorCountry from employee_master e\r\n" + 
			"left join vendor_agent_mapping v on v.emp_id = e.emp_id\r\n" + 
			"left join vendor_master vm on vm.vendor_code=v.vendor_code\r\n" + 
			"inner join country_master c on country_id = vm.vendor_country_id order by v.vendor_agent_mapping_no desc";


	public static String GET_COUNT="\r\n" + 
			"select count (*) from vendor_agent_mapping  where emp_id=? and acct_head_code=? ";
	
}
