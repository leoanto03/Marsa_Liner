package com.feedertech.finance.invoice.eInvoice;

public class EInvoiceQueryUtil {
	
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

	public static String getCountryCodeList = "select country_code as id, country_name as text from country_master_myr order by country_name";

	public static String sGetVendorMasterDetails ="select VENDOR_NAME vendorname,VENDOR_CODE vendorCode,idtype,idtypedesc,tin,city_name,post_code,country_code,state_code,sst_number,vendor_off_tel_num,vendor_email from VENDOR_MASTER where VENDOR_CODE=?";
	
	public static String sGetPayerMasterDetails ="select payer_name payername,payer_code payercode,idtype,idtypedesc,tin,city_name,post_code,country_code,state_code,sst_number,payer_off_tel_num,payer_email from payer_master where payer_code=?";

	public static String getList ="select prod_uuid,prod_submissionuid ,invoice_no invoiceno from generalinvoice_hdr gh  where invoice_no like '%MAGI25%' and  gh.CREATED_DT > DATE '2025-06-30' and prod_uuid is not null "
			+ "union "
			+ "select prod_uuid,prod_submissionuid,pur_creditnote_no invoiceno from purchase_creditnote_hdr pch where pur_creditnote_no like '%MAPDN25%' and  pur_creditnote_date > DATE '2025-06-30' and prod_uuid is not null "
			+ "union "
			+ "select prod_uuid,prod_submissionuid,creditnote_no invoiceno from creditnote_hdr ch where creditnote_no like '%MACN25%' and  creditnote_date > DATE '2025-06-30' and prod_uuid is not null ";

	public static String getList1="select uuid, submissionuid, invoice_no as invoiceno from generalinvoice_hdr gh where invoice_no like '%MAGI25%' and gh.created_dt > date '2025-06-30' and uuid is not null and uuid <> '' "
			+ "union "
			+ "select uuid, submissionuid, pur_creditnote_no as invoiceno from purchase_creditnote_hdr pch where pur_creditnote_no like '%MAPDN25%' and pur_creditnote_date > date '2025-06-30' and uuid is not null and uuid <> '' "
			+ "union "
			+ "select uuid, submissionuid, creditnote_no as invoiceno from creditnote_hdr ch where creditnote_no like '%MACN25%' and creditnote_date > date '2025-06-30' and uuid is not null and uuid <> ''";

}
