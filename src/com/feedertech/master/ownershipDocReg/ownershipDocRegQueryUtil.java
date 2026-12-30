package com.feedertech.master.ownershipDocReg;

public class ownershipDocRegQueryUtil {
    public static final String GET_LIST = "select DOCUMENT_ID as documentId, DOCUMENT_NAME as documentName, DOCUMENT_NUMBER as documentNumber, asset_type as assetType, "
            + "to_char(ISSUE_DATE, 'DD-MM-YYYY') as issueDate, to_char(EXPIRY_DATE, 'DD-MM-YYYY') as expiryDate, STATUS as status, COALESCE(is_registered,false) as registered, signed_doc_path as signedDocPath, signed_file_name as signedFileName from ownership_document_register order by DOCUMENT_ID desc";

    public static final String GET_MAX_SEQ = "SELECT COALESCE(MAX(CAST(SUBSTRING(DOCUMENT_ID FROM 4) AS INTEGER)),0) FROM ownership_document_register";

    public static final String INSERT_HDR = "INSERT INTO ownership_document_register "
            + "(DOCUMENT_ID, DOCUMENT_NAME, DOCUMENT_NUMBER, asset_type, ISSUING_AUTHORITY, ISSUE_DATE, EXPIRY_DATE, STATUS, REMARKS, CREATED_BY, CREATED_DATE) "
            + "VALUES (?, ?, ?, ?, ?, to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY'), ?, ?, ?, now())";

    public static final String SAVE_DOCUMENT_DTL = "insert into ownership_document_attachment (DOCUMENT_ID, file_name, file_path, uploaded_by, uploaded_date) "
            + "values (?, ?, ?, ?, now())";
    
    public static final String DELETE_ATTACHMENT = "delete from ownership_document_attachment where DOCUMENT_ID = ?";

    public static final String DELETE = "delete from ownership_document_register where DOCUMENT_ID = ?";

    public static final String EDIT = "select DOCUMENT_ID as documentId, DOCUMENT_NAME as documentName, DOCUMENT_NUMBER as documentNumber, asset_type as assetType, "
            + "to_char(ISSUE_DATE, 'YYYY-MM-DD') as issueDate, to_char(EXPIRY_DATE, 'YYYY-MM-DD') as expiryDate, STATUS as status, REMARKS as remarks, "
            + "ISSUING_AUTHORITY as issuingAuthority from ownership_document_register where DOCUMENT_ID = ?";
    
    public static final String EDIT_File = "select file_name as fileName, file_path as filePath from ownership_document_attachment where document_id = ?";

    public static final String UPDATE_HDR = "UPDATE ownership_document_register SET DOCUMENT_NAME=?, DOCUMENT_NUMBER=?, asset_type=?, "
            + "ISSUING_AUTHORITY=?, ISSUE_DATE=to_date(?,'DD/MM/YYYY'), EXPIRY_DATE=to_date(?,'DD/MM/YYYY'), STATUS=?, REMARKS=?, UPDATED_BY=?, UPDATED_DATE=now() "
            + "WHERE DOCUMENT_ID=?";

    public static final String UPLOAD_SIGNED = "UPDATE ownership_document_register SET signed_doc_path=?, signed_file_name=?, is_registered=true WHERE DOCUMENT_ID=?";


}
