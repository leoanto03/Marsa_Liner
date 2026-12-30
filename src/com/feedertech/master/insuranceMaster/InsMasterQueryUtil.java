package com.feedertech.master.insuranceMaster;

public class InsMasterQueryUtil {

    public static final String GET_LIST = "select insurance_master_id as insDocId,COMPANY as company,POLICY_NUMBER as policyNumber,INSURANCE_TYPE as insuranceType,\r\n" + 
    		"INSURANCE_COMPANY as insuranceCompany,POLICY_START_DATE as policyStartDate,POLICY_EXPIRY_DATE as policyExpiryDate,\r\n" + 
    		"COVERAGE_AMOUNT as coverageAmount,PREMIUM_AMOUNT as premiumAmount,PAYMENT_INTERVAL as paymentInterval,\r\n" + 
    		"POLICY_STATUS as policyStatus,ATTACHMENT_PATH as attachmentPath\r\n" + 
    		"from insurance_master order by insurance_master_id desc";

    public static final String GET_MAX_SEQ =
            "SELECT COALESCE(MAX(SUBSTRING(insurance_master_id,4)::INTEGER),0) FROM insurance_master";

    public static final String DELETE_DTL_ALL = "delete from insurance_master_dtl where insurance_master_id =?";

    public static final String DELETE = "delete from insurance_master where insurance_master_id =?";

    public static final String DELETE_DTL = " delete from insurance_master_dtl where id::varchar in (select unnest(string_to_array(?,','))) ";
    
    public static final String DELETE_ATTACHMENT = "delete from insurance_document_attachment where DOCUMENT_ID =?";

    
    public static final String EDIT = "select insurance_master_id as insDocId,COMPANY as company,POLICY_NUMBER as policyNumber,INSURANCE_TYPE as insuranceType,\r\n" + 
    		"INSURANCE_COMPANY as insuranceCompany,POLICY_START_DATE as policyStartDate,POLICY_EXPIRY_DATE as policyExpiryDate,\r\n" + 
    		"COVERAGE_AMOUNT as coverageAmount,PREMIUM_AMOUNT as premiumAmount,PAYMENT_INTERVAL as paymentInterval,\r\n" + 
    		"POLICY_STATUS as policyStatus,ATTACHMENT_PATH as attachmentPath\r\n" + 
    		"from insurance_master where insurance_master_id=?";

    public static final String INSERT_HDR = "INSERT INTO insurance_master (insurance_master_id,COMPANY,POLICY_NUMBER,INSURANCE_TYPE,INSURANCE_COMPANY,POLICY_START_DATE,POLICY_EXPIRY_DATE,\r\n" + 
    		"COVERAGE_AMOUNT,PREMIUM_AMOUNT,PAYMENT_INTERVAL,POLICY_STATUS,\r\n" + 
    		"CREATED_BY,CREATED_DATE) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,now())";

    // Item 10 (Option A, 2026-05-08): added claim_type so each deductible row
    // is tagged by claim type. Legal Claim looks this up by (policy, claim_type).
    public static final String INSERT_DTL = " INSERT INTO insurance_master_dtl(insurance_master_id, claim_type, risk_type, risk_reference, deductible_amount_usd, nil_deductible, lol_amount_usd, lol, loy_amount_usd, nil_loy) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";

    public static final String EDIT_DTL = " select imd.id as dtlId, imd.claim_type as claimType, imd.risk_type as riskType, rt.risk_name as riskTypeName, imd.risk_reference as riskReference, rr.risk_ref_name as riskReferenceName, imd.deductible_amount_usd as deductibleUsd, imd.nil_deductible as nilDeductible, imd.lol_amount_usd as limitOfLiability, imd.lol as nilLoL, imd.loy_amount_usd as limitPerYear, imd.nil_loy as nilLpY from insurance_master_dtl imd left join risk_type rt on rt.risk_code = imd.risk_type left join risk_reference rr on rr.risk_ref_id::varchar = imd.risk_reference where insurance_master_id = ? ";

    public static final String UPDATE_DTL = " update insurance_master_dtl set claim_type = ?, risk_type = ?, risk_reference = ?, deductible_amount_usd = ?, nil_deductible = ?, lol_amount_usd = ?, lol = ?, loy_amount_usd = ?, nil_loy = ? where id = ? ";

    public static final String UPDATE_HDR = "UPDATE insurance_master SET COMPANY=?,POLICY_NUMBER=?,INSURANCE_TYPE=?,INSURANCE_COMPANY=?,POLICY_START_DATE=?,POLICY_EXPIRY_DATE=?,\r\n" + 
    		"COVERAGE_AMOUNT=?,PREMIUM_AMOUNT=?,PAYMENT_INTERVAL=?,POLICY_STATUS=?,\r\n" + 
    		"UPDATED_BY=?,UPDATED_DATE=now() WHERE insurance_master_id=?";

    public static final String SAVE_DOCUMENT_DTL = "insert into insurance_document_attachment (DOCUMENT_ID, file_name, file_path, uploaded_by, uploaded_date)"
            + "values (?, ?, ?, ?, now())";

    public static final String EDIT_File = "select file_name as fileName, file_path as filePath from insurance_document_attachment where document_id =?";

    public static final String GET_RISK_TYPE_DROPDOWN = " select risk_code as id, risk_name as text from risk_type ";
    
    public static final String GET_RISK_REFERENCE_DROPDOWN = " select risk_ref_id as id, risk_ref_name as text from risk_reference ";

    

}
