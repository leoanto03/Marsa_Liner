package com.feedertech.reports.leaseDocReg;

public class leaseDocRegQueryUtil {

    public static final String GET_LIST = "select DOCUMENT_ID as documentId, DOCUMENT_NAME as documentName, DOCUMENT_NUMBER as documentNumber, "
            + "ISSUE_DATE as issueDate, EXPIRY_DATE as expiryDate, STATUS as status from lease_document_register order by DOCUMENT_ID desc";

    public static final String GET_MAX_SEQ =
            "SELECT COALESCE(MAX(SUBSTRING(DOCUMENT_ID,4)::INTEGER),0) FROM lease_document_register";

    public static final String DELETE = "delete from lease_document_register where DOCUMENT_ID =?";

    public static final String DELETE_ATTACHMENT = "delete from lease_document_attachment where DOCUMENT_ID =?";

    
    public static final String EDIT = "select DOCUMENT_ID as documentId, DOCUMENT_NAME as documentName, DOCUMENT_NUMBER as documentNumber, " + 
            "ISSUE_DATE as issueDate, EXPIRY_DATE as expiryDate, STATUS as status, REMARKS as remarks, ISSUING_AUTHORITY as issuingAuthority from lease_document_register"
            + " where DOCUMENT_ID =?";

    public static final String INSERT_HDR = "INSERT INTO lease_document_register\r\n" + 
            "(DOCUMENT_ID, DOCUMENT_NAME, DOCUMENT_NUMBER, ISSUING_AUTHORITY, ISSUE_DATE, EXPIRY_DATE, STATUS, REMARKS, CREATED_BY, CREATED_DATE)\r\n" + 
            "VALUES (?, ?, ?, ?, to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY'), ?, ?, ?, now())";

    public static final String UPDATE_HDR = "UPDATE lease_document_register SET DOCUMENT_NAME=?, DOCUMENT_NUMBER=?,"
            + "ISSUING_AUTHORITY=?, ISSUE_DATE=to_date(?,'DD/MM/YYYY'), EXPIRY_DATE=to_date(?,'DD/MM/YYYY'), STATUS=?, REMARKS=?, UPDATED_BY=?, UPDATED_DATE=now() WHERE DOCUMENT_ID=? \r\n" + 
            "";

    public static final String SAVE_DOCUMENT_DTL = "insert into lease_document_attachment (DOCUMENT_ID, file_name, file_path, uploaded_by, uploaded_date)"
            + "values (?, ?, ?, ?, now())";

    public static final String EDIT_File = "select file_name as fileName, file_path as filePath from lease_document_attachment where document_id =?";



}
