package com.feedertech.reports.insuranceDocReg;

public class insuranceDocRegQueryUtil {

    public static final String GET_LIST = "select INS_DOC_ID as insDocId,COMPANY as company,POLICY_NUMBER as policyNumber,INSURANCE_TYPE as insuranceType,\r\n" + 
    		"INSURANCE_COMPANY as insuranceCompany,to_char(POLICY_START_DATE,'DD/MM/YYYY') as policyStartDate,to_char(POLICY_EXPIRY_DATE,'DD/MM/YYYY') as policyExpiryDate,\r\n" +
    		"COVERAGE_AMOUNT as coverageAmount,PREMIUM_AMOUNT as premiumAmount,PAYMENT_INTERVAL as paymentInterval,\r\n" + 
    		"POLICY_STATUS as policyStatus,ATTACHMENT_PATH as attachmentPath\r\n" + 
    		"from INSURANCE_DOCUMENTS_REGISTER order by INS_DOC_ID desc";

    public static final String GET_MAX_SEQ =
            "SELECT COALESCE(MAX(SUBSTRING(ins_doc_id,4)::INTEGER),0) FROM INSURANCE_DOCUMENTS_REGISTER";

    public static final String DELETE = "delete from INSURANCE_DOCUMENTS_REGISTER where INS_DOC_ID =?";

    public static final String DELETE_ATTACHMENT = "delete from document_attachment where DOCUMENT_ID =?";

    
    public static final String EDIT = "select INS_DOC_ID as insDocId,COMPANY as company,POLICY_NUMBER as policyNumber,INSURANCE_TYPE as insuranceType,\r\n" + 
    		"INSURANCE_COMPANY as insuranceCompany,to_char(POLICY_START_DATE,'DD/MM/YYYY') as policyStartDate,to_char(POLICY_EXPIRY_DATE,'DD/MM/YYYY') as policyExpiryDate,\r\n" +
    		"COVERAGE_AMOUNT as coverageAmount,PREMIUM_AMOUNT as premiumAmount,PAYMENT_INTERVAL as paymentInterval,\r\n" + 
    		"POLICY_STATUS as policyStatus,ATTACHMENT_PATH as attachmentPath\r\n" + 
    		"from INSURANCE_DOCUMENTS_REGISTER where INS_DOC_ID=?";

    public static final String INSERT_HDR = "INSERT INTO INSURANCE_DOCUMENTS_REGISTER (INS_DOC_ID,COMPANY,POLICY_NUMBER,INSURANCE_TYPE,INSURANCE_COMPANY,POLICY_START_DATE,POLICY_EXPIRY_DATE,\r\n" + 
    		"COVERAGE_AMOUNT,PREMIUM_AMOUNT,PAYMENT_INTERVAL,POLICY_STATUS,\r\n" + 
    		"CREATED_BY,CREATED_DATE) VALUES (?,?,?,?,?,to_date(?,'DD/MM/YYYY'),to_date(?,'DD/MM/YYYY'),?,?,?,?,?,now())";

    public static final String UPDATE_HDR = "UPDATE INSURANCE_DOCUMENTS_REGISTER SET COMPANY=?,POLICY_NUMBER=?,INSURANCE_TYPE=?,INSURANCE_COMPANY=?,POLICY_START_DATE=to_date(?,'DD/MM/YYYY'),POLICY_EXPIRY_DATE=to_date(?,'DD/MM/YYYY'),\r\n" +
    		"COVERAGE_AMOUNT=?,PREMIUM_AMOUNT=?,PAYMENT_INTERVAL=?,POLICY_STATUS=?,\r\n" + 
    		"UPDATED_BY=?,UPDATED_DATE=now() WHERE INS_DOC_ID=?";

    public static final String SAVE_DOCUMENT_DTL = "insert into document_attachment (DOCUMENT_ID, file_name, file_path, uploaded_by, uploaded_date)"
            + "values (?, ?, ?, ?, now())";

    public static final String EDIT_File = "select file_name as fileName, file_path as filePath from document_attachment where document_id =?";

    // -----------------------------------------------------------------
    // 2026-05-22 (UAT review):  Insurance Master screen was merged into
    // Insurance Documents Register, so the policy header is now joined
    // by a deductible-detail grid tagged with claim type.  Legal Claim
    // uses these rows for the (policy, claim_type) -> deductible auto-fill.
    // -----------------------------------------------------------------

    public static final String INSERT_DTL =
        "INSERT INTO insurance_documents_register_dtl(ins_doc_id, claim_type, risk_type, risk_reference, "
        + "deductible_amount_usd, nil_deductible, lol_amount_usd, lol, loy_amount_usd, nil_loy) "
        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public static final String UPDATE_DTL =
        "UPDATE insurance_documents_register_dtl SET claim_type=?, risk_type=?, risk_reference=?, "
        + "deductible_amount_usd=?, nil_deductible=?, lol_amount_usd=?, lol=?, loy_amount_usd=?, nil_loy=? "
        + "WHERE id=?";

    public static final String EDIT_DTL =
        "SELECT imd.id AS dtlId, imd.claim_type AS claimType, imd.risk_type AS riskType, "
        + "rt.risk_name AS riskTypeName, imd.risk_reference AS riskReference, "
        + "rr.risk_ref_name AS riskReferenceName, imd.deductible_amount_usd AS deductibleUsd, "
        + "imd.nil_deductible AS nilDeductible, imd.lol_amount_usd AS limitOfLiability, "
        + "imd.lol AS nilLoL, imd.loy_amount_usd AS limitPerYear, imd.nil_loy AS nilLpY "
        + "FROM insurance_documents_register_dtl imd "
        + "LEFT JOIN risk_type      rt ON rt.risk_code = imd.risk_type "
        + "LEFT JOIN risk_reference rr ON rr.risk_ref_id::varchar = imd.risk_reference "
        + "WHERE imd.ins_doc_id = ?";

    public static final String DELETE_DTL =
        "DELETE FROM insurance_documents_register_dtl WHERE id::varchar IN (SELECT unnest(string_to_array(?,',')))";

    public static final String DELETE_DTL_ALL =
        "DELETE FROM insurance_documents_register_dtl WHERE ins_doc_id = ?";

    // Dropdowns used by the detail grid.
    public static final String GET_RISK_TYPE_DROPDOWN =
        "select risk_code as id, risk_name as text from risk_type order by risk_name";

    public static final String GET_RISK_REFERENCE_DROPDOWN =
        "select risk_ref_id as id, risk_ref_name as text from risk_reference order by risk_ref_name";

    public static final String GET_CLAIM_TYPE_DROPDOWN =
        "select ct_name as id, ct_name as text from claim_type where ct_name is not null order by ct_name";

}
