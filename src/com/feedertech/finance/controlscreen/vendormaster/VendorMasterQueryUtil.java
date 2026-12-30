package com.feedertech.finance.controlscreen.vendormaster;

public class VendorMasterQueryUtil {

	public static final String sCheckVendorNameandShortName = "SELECT count(*) FROM vendor_master WHERE  VENDOR_NAME=? OR VENDOR_SHORT_NAME =?";

	public static final String sCheckUpdateVendorNameandShortName = "SELECT count(*) FROM vendor_master WHERE VENDOR_CODE <> ? AND( VENDOR_NAME=? OR VENDOR_SHORT_NAME =?)";

	public static final String check_voyage_operator = "select count(*) From voyage where vessel_optr  = ?";

	public static final String GET_VENDOR_CODE = "select vendor_code from vendor_master where vendor_short_name =? ";
			
	public static String INSERT_FILES="insert into vendor_master_files(vendor_code,file_name,file_path) values(?,?,?)";
	
	public static String sGetVendorMasterList = "select VENDOR_CODE as vendorCode,VENDOR_NAME as vendorName, VENDOR_ADDRESS  as vendorAddress, VENDOR_ADDRESS1 as vendorAddress1, "
			+ "VENDOR_COUNTRY_ID as countryId, VENDOR_OFF_TEL_NUM as vendorOfficTelephno, VENDOR_FAX_NUM as vendorFaxNumber, "
			+ "VENDOR_EMAIL as vendorEmail, VENDOR_TELEX_NUM as telexNo, VENDOR_CREDIT_LIMIT as vendorCreditLimit, VENDOR_CURR_CODE as currencyCode, "
			+ "VENDOR_EXG_RATE as exchangrRate, VENDOR_CONTACT_PERSON as vendorContactPerson, VENDOR_CONTACT_EMAIL as vendorContactEmail, "
			+ "VENDOR_CONTACT_TEL_NUM as vendorContatcTelephno, VENDOR_CONTACT_FAX_NUM as vendorContactFaxNumber, VENDOR_TYPE , VENDOR_JV_TYPE, "
			+ "VENDOR_ACTIVE as vendorActive,VENDOR_CREDIT_PERIOD as vendorCreditPeriod, VENDOR_CREDIT_PERIOD_TYPE as vendorCreditPeriodType, "
			+ "VENDOR_CREDIT_AMT as vendorCreditAmount,VENDOR_CREDIT_AMT_TYPE as vendorCreditAmtType,BENE_BANK_ACCT_NUM as beneBankAcctNumber, "
			+ "BENE_BANK_ACCT_NAME , BENE_ADDRESS, BENE_SWIFT_CODE as beneSwiftCode, CORRES_BANK_ACCT_NUM as corressBankAccountNumner, "
			+ "CORRES_BANK_ACCT_NAME as corressBankAccountName, CORRES_BANK_ACCT_ADDR as corressBankAccountAddr, "
			+ "CORRES_BANK_SWIFT_CODE as corressBankSwiftCode,VENDOR_SHORT_NAME,BUNKER_SUPPLIER,v.acct_head_code accountHeadCode, "
			+ "co.country_name countryName, vat_no as vatNo, related_party as relatedParty,em1.emp_name as createdBy,em2.emp_name as modifiedBy, "
			+ "to_char(v.created_date,'dd/mm/yyyy hh24:mi') as createdDate,to_char(v.modified_date,'dd/mm/yyyy hh24:mi') as modifiedDate,"
			+ "idtype typeID,idtypedesc idType,tin tinNumber,city_name cityName,post_code postalCode,v.country_code countryCode,cmm.country_name stateCode"
			+ " from VENDOR_MASTER v "
			+ "left join country_master co on co.country_id= VENDOR_COUNTRY_ID "
			+ "left join employee_master em1 on em1.emp_id = v.created_by "
			+ "left join employee_master em2 on em2.emp_id = v.modified_by "
			+ "left join country_master_myr cmm on cmm.country_code =v.country_code "
			+ "order by vendor_code  desc";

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

	public static String sGetVendorMasterDetails = "select VENDOR_CODE ,VENDOR_NAME, VENDOR_ADDRESS , VENDOR_ADDRESS1, VENDOR_COUNTRY_ID, VENDOR_OFF_TEL_NUM, VENDOR_FAX_NUM , VENDOR_EMAIL , VENDOR_TELEX_NUM , VENDOR_CREDIT_LIMIT, VENDOR_CURR_CODE, VENDOR_EXG_RATE, VENDOR_CONTACT_PERSON, VENDOR_CONTACT_EMAIL, VENDOR_CONTACT_TEL_NUM, VENDOR_CONTACT_FAX_NUM, VENDOR_TYPE, VENDOR_JV_TYPE, VENDOR_ACTIVE,VENDOR_CREDIT_PERIOD, VENDOR_CREDIT_PERIOD_TYPE, VENDOR_CREDIT_AMT,VENDOR_CREDIT_AMT_TYPE,BENE_BANK_ACCT_NUM, BENE_BANK_ACCT_NAME, BENE_ADDRESS, BENE_SWIFT_CODE, CORRES_BANK_ACCT_NUM, CORRES_BANK_ACCT_NAME, CORRES_BANK_ACCT_ADDR, CORRES_BANK_SWIFT_CODE,VENDOR_SHORT_NAME,BUNKER_SUPPLIER,VAT_NO, related_party as relatedParty,idtype,idtypedesc,tin,city_name,post_code,country_code,state_code from VENDOR_MASTER where VENDOR_CODE = ?";

	// public static String CHECKEXISTSACCOUNTHEAD =
	// "SELECT COUNT(*) FROM VENDOR_MASTER WHERE ACCT_HEAD_CODE like ? ";
	public static String CHECKEXISTSACCOUNTHEAD = "SELECT distinct CASE WHEN (select max(acct_head_code )from vendor_master where acct_head_code~*?) IS NULL  THEN '0001' ELSE "
			+" lpad(cast(cast((SUBSTRING((select max(acct_head_code) from vendor_master where acct_head_code~*?),5)) as int)+1  as text),4,'0') END FROM vendor_master ";

	public static String CHECK_VO_FOR_VESSEL = "select case when count(*)>0 then true else false end from vessel_master where owners = ?";

	public static String getFileList = " select file_name as filename,vendor_code vendorCode from vendor_master_files where vendor_code= ? ";

	public static String delete_Files =" delete from vendor_master_files where vendor_code = ? and file_name=?";

	public static String delete_file =" delete from vendor_master_files where vendor_code = ? ";

	public static String getCountryCodeList ="select country_code as id, country_name as text from country_master_myr order by country_name";

	public static String CHECK_VENDOR_NAME = "select count(VENDOR_NAME) from VENDOR_MASTER where VENDOR_NAME = ? ";
	
	public static final String CHECK_VENDOR_NAME_FORUPDATE = "select count(VENDOR_NAME)" + " from VENDOR_MASTER where VENDOR_NAME = ? and "
			+ "VENDOR_CODE != ? ";
	
	public static final String CHECK_VENDOR_SHORTNAME = "select count(vendor_short_name) from VENDOR_MASTER where vendor_short_name = ? ";

	public static final String CHECK_VENDOR_SHORTNAME_FORUPDATE = "select count(vendor_short_name)" + " from VENDOR_MASTER where vendor_short_name = ? and "
			+ "VENDOR_CODE != ? ";
}
