package com.feedertech.finance.controlscreen.coastalCommission;

public class CoastalCommissionQueryUtil {

	public static String GET_COASTAL_COMMISSION_LIST = " select * from vw_coastal_commission_list ";

	public static String GET_VESSEL_LIST = " select distinct vessel_id as id, vessel_id||'-'||vessel_master.vessel_name as text from voyage, vessel_master "
			+ " where sector_id = 'UAE COASTAL' and voyage.vessel_id = vessel_master.vessel_code order by vessel_id asc ";

	public static String GET_VOYAGE_LIST = " select distinct voyage_id from voyage where vessel_id = ? order by voyage_id asc ";

	public static String GET_PORT_LIST = " select distinct port_code portCode, port_sequence portseq from voyage_port, port_master where voyage_id = ? and port_code = from_port_id order by port_sequence ";

	public static String GET_PROVISION_COUNT = " select count(*) from estimates_dtl where voyage_code in (?) and costtype = 'Coastal Commission Cost' ";

	public static String GET_PROVISION_AMOUNT = " select coalesce(sum(charges),0) from estimates_dtl where voyage_code in (?) and costtype = 'Coastal Commission Cost' ";

	public static String GET_VOYAGE_DETAILS = " select company_wise, sector_id from voyage where voyage_id = ? ";

	public static String GET_SECTOR_DETAILS = " select sector_id from voyage where voyage_id = ? ";

	public static final String GET_JOURNAL_VOUCHER_DTL_ON_EDIT = " select JOURNAL_ACCOUNT_HEAD as accountCode ,JOURNAL_CURRENCY as currency,JOURNAL_EXCHANGE_RATE as exchangeRate, "
			+ " JOURNAL_DEBIT as tcDebitAmount,JOURNAL_CREDIT as tcCreditAmount,JOURNAL_NARRATION as narration,JOURNAL_DEPARTMENT as departmentCode, "
			+ " JOURNAL_VOYAGE as voyageCode,JOURNAL_VESSEL as vesselCode,JOURNAL_SECTOR as sectorCode,SUB_GROUP_CODE as subGroupAccount, "
			+ " JOURNAL_DEBITUSD as bcDebitAmount,JOURNAL_CREDITUSD as bcCreditAmount,local_debit_amt as localDebitAmount,local_credit_amt as localCreditAmount,SL_NO as slNo,SUB_ACCOUNT_CODE as subAccountCode, "
			+ " EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
			+ " PORT_SEQUENCE as portSequence FROM JOURNALVOUCHER_DTL where JOURNAL_NO = ? and JOURNAL_VOYAGE = ? and PORT = ? and PORT_SEQUENCE = ? "
			+ " and journal_narration ilike '%COASTAL COMMISSION REBATE RECEIVABLE FOR THIRD PARTY VOYAGE%' order by SL_NO ASC ";

	public static String SAVE_COASTAL_COMMISSION = " insert into coastal_commission (cc_invoice_no, invoice_dt, vessel_code, voyage_code, company_code, total_provision_amount, "
			+ " total_actual_amount, is_draft, created_by, created_dt) values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,now()) ";

	public static String SAVE_COASTAL_COMMISSION_DTL = " insert into coastal_commission_dtl (cc_invoice_no, sl_no, voyage_code, port_code, port_sequence, "
			+ " pod_code, pod_sequence, provision_amount, actual_amount, journal_no) values (?,?,?,?,?,?,?,?,?,?) ";

	public static String GET_COASTAL_COMMISSION_INVOICE_NO = " SELECT CASE WHEN MAX(cc_invoice_no) IS NULL THEN ? ELSE rpad(MAX(cc_invoice_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(cc_invoice_no),?)) as int)+1 as text),4,'0') END AS cc_invoice_no " + " FROM coastal_commission where cc_invoice_no like ? ";

	public static String UPDATE_GI_NO = " update coastal_commission SET gi_invoice_no = ? WHERE cc_invoice_no = ? ";

	public static String UPDATE_DRAFT_GI_NO = " update coastal_commission SET gi_draft_no = ? WHERE cc_invoice_no = ? ";

	public static String UPDATE_REVERSED_JV_NO = " update coastal_commission_dtl set reversed_jv = ? WHERE cc_invoice_no = ? and sl_no = ? and journal_no = ? ";

	public static String UPDATE_REVERSED_JV_NO_NEW = " update coastal_commission_dtl set reversed_jv = ? WHERE cc_invoice_no = ? and journal_no = ? and actual_amount = ? ";

	public static String GET_PROVISION_APPROVED_COUNT = " select count(*) from coastal_commission where vessel_code = ? and voyage_code = ? and port_code = ? and port_sequence = ? ";

	public static String INSERT_FILES = " insert into coastal_commission_files (invoice_no,file_name,file_path) values(?,?,?) ";

	public static String GET_CC_VIEW = " select vessel_code as vesselCode, coastal_commission_dtl.voyage_code as voyageCodeDtl, port_sequence||'-'||port_code as portCodeDtl, "
			+ " pod_sequence||'-'||pod_code as podCodeDtl, provision_amount as provisionAmount,actual_amount as actualAmount, journal_no as journalNo, "
			+ " reversed_jv as reversedJV from coastal_commission_dtl, coastal_commission where coastal_commission.cc_invoice_no = coastal_commission_dtl.cc_invoice_no "
			+ " and coastal_commission.cc_invoice_no = ? order by coastal_commission_dtl.voyage_code, port_sequence||'-'||port_code, pod_sequence||'-'||pod_sequence ";

	public static String getFileListCoastalCommission = " select file_name as filename, file_path as filepath from coastal_commission_files where invoice_no = ? ";

}

