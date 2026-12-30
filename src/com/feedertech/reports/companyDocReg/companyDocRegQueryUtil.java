package com.feedertech.reports.companyDocReg;

public class companyDocRegQueryUtil {

	public static final String List_Page = "select DOCUMENT_ID as documentId,DOCUMENT_NAME as documentName,DOCUMENT_NUMBER as documentNumber,"
			+ "to_char(ISSUE_DATE,'DD/MM/YYYY') as issueDate,to_char(EXPIRY_DATE,'DD/MM/YYYY') as expiryDate,STATUS as status ,document_type as docType from company_document_register order by DOCUMENT_ID desc";
	
	public static final String GET_MAX_SEQ =
			"SELECT COALESCE(MAX(SUBSTRING(DOCUMENT_ID,4)::INTEGER),0) FROM COMPANY_DOCUMENT_REGISTER";

	
	public static final String DELETE = "delete from company_document_register where DOCUMENT_ID =?";

	public static final String EDIT = "select DOCUMENT_ID as documentId,DOCUMENT_NAME as documentName,DOCUMENT_NUMBER as documentNumber, " + 
			"	to_char(ISSUE_DATE,'DD/MM/YYYY') as issueDate,to_char(EXPIRY_DATE,'DD/MM/YYYY') as expiryDate,STATUS as status,REMARKS as remarks,ISSUING_AUTHORITY as issuingAuthority ,document_type as docType from company_document_register"
			+ " where DOCUMENT_ID =?";

	public static final String INSERT_HDR = "INSERT INTO Company_document_register\r\n" + 
			"(DOCUMENT_ID,DOCUMENT_NAME,DOCUMENT_NUMBER,ISSUING_AUTHORITY,ISSUE_DATE,EXPIRY_DATE,STATUS,REMARKS,document_type,CREATED_BY,CREATED_DATE)\r\n" + 
			"VALUES (?,?,?,?,to_date(?,'DD/MM/YYYY'),to_date(?,'DD/MM/YYYY'),?,?,?,?,now())";

	public static final String UPDATE_HDR = "UPDATE Company_document_register SET DOCUMENT_NAME=?,DOCUMENT_NUMBER=?,"
			+ "ISSUING_AUTHORITY=?,ISSUE_DATE=to_date(?,'DD/MM/YYYY'),EXPIRY_DATE=to_date(?,'DD/MM/YYYY'),STATUS=?,REMARKS=?,document_type=?,UPDATED_BY=?,UPDATED_DATE=now() WHERE DOCUMENT_ID=? \r\n" + 
			"";

	public static final String SAVE_DOCUMENT_DTL = "insert into company_document_attachment (DOCUMENT_ID,file_name,file_path,uploaded_by,uploaded_date)"
			+ "values (?,?,?,?,now())";

	public static final String EDIT_File = "select file_name as fileName, file_path as filePath from company_document_attachment where document_id =?";
	
	




}
