package com.feedertech.reports.creditAgreementReg;

public class creditAgreementRegQueryUtil {

    public static final String List_Page = "select CREDIT_ID as creditId,PAYER_CODE as payerCode,PAYER_NAME as payerName,"
            + "to_char(AGREEMENT_DATE,'DD/MM/YYYY') as agreementDate,CURRENCY_CODE as currencyCode,CREDIT_LIMIT as creditLimit,"
            + "CREDIT_DAYS as creditDays,STATUS as status from credit_agreement_register order by CREDIT_ID desc";

    public static final String GET_MAX_SEQ =
            "SELECT COALESCE(MAX(SUBSTRING(CREDIT_ID,4)::INTEGER),0) FROM CREDIT_AGREEMENT_REGISTER";

    public static final String DELETE = "delete from credit_agreement_register where CREDIT_ID =?";

    public static final String EDIT = "select CREDIT_ID as creditId,PAYER_CODE as payerCode,PAYER_NAME as payerName,"
            + "to_char(AGREEMENT_DATE,'DD/MM/YYYY') as agreementDate,CURRENCY_CODE as currencyCode,CREDIT_LIMIT as creditLimit,"
            + "CREDIT_DAYS as creditDays,STATUS as status,REMARKS as remarks from credit_agreement_register where CREDIT_ID =?";

    public static final String INSERT_HDR = "INSERT INTO credit_agreement_register\r\n"
            + "(CREDIT_ID,PAYER_CODE,PAYER_NAME,AGREEMENT_DATE,CURRENCY_CODE,CREDIT_LIMIT,CREDIT_DAYS,STATUS,REMARKS,CREATED_BY,CREATED_DATE)\r\n"
            + "VALUES (?,?,?,to_date(?,'DD/MM/YYYY'),?,?,?,?,?,?,now())";

    public static final String UPDATE_HDR = "UPDATE credit_agreement_register SET PAYER_CODE=?,PAYER_NAME=?,"
            + "AGREEMENT_DATE=to_date(?,'DD/MM/YYYY'),CURRENCY_CODE=?,CREDIT_LIMIT=?,CREDIT_DAYS=?,STATUS=?,REMARKS=?,"
            + "UPDATED_BY=?,UPDATED_DATE=now() WHERE CREDIT_ID=?";

    public static final String SAVE_DOCUMENT_DTL = "insert into credit_agreement_attachment (CREDIT_ID,file_name,file_path,uploaded_by,uploaded_date)"
            + "values (?,?,?,?,now())";

    public static final String EDIT_File = "select file_name as fileName, file_path as filePath from credit_agreement_attachment where credit_id =?";

    // Customer (payer) dropdown — the invoiced revenue party.
    public static final String GET_PAYER_LIST = "select PAYER_CODE as id,(PAYER_CODE || ' - ' || PAYER_NAME) as text "
            + "from payer_master where PAYER_CODE is not null and payer_active='Y' order by PAYER_NAME asc";

    // Currency dropdown (status stored as mixed-case Y/y in this DB).
    public static final String GET_CURRENCY_LIST = "select CURRENCY_CODE as id,(CURRENCY_CODE || ' - ' || CURRENCY_NAME) as text "
            + "from currency_master where lower(CURRENCY_STATUS)='y' order by CURRENCY_CODE asc";

    // Auto-fill the credit fields when a payer is picked (defaults; user can override).
    public static final String GET_PAYER_CREDIT = "select PAYER_NAME as payerName,PAYER_CURR_CODE as currencyCode,"
            + "PAYER_CREDIT_LIMIT as creditLimit,CREDIT_DAYS as creditDays from payer_master where PAYER_CODE =?";
}
