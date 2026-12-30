package com.feedertech.commercial.general.commercialInvoice;

public class CommercialInvoiceQueryUtil {

	public static final String GET_LIST =  "select CI_NO as ciNo, YEAR as finYear,INVOICE_NO as invoiceNo, "
        +" to_Char(INVOICE_DT,'dd/MM/yyyy')  as dateReceived, "
        +" COMPANY as company,VESSEL as vessel,SECTION as section ,AMOUNT as amount,DETAILS as details,REMARKS as remarks FROM COMMERCIAL_INVOICE where year=? order by ci_no desc "; 


	public static final String ADD_COMMERCIAL_INV =  "   INSERT "
													+"  INTO COMMERCIAL_INVOICE "
													+"  ( CI_NO,"
													+"    YEAR, "
													+"    INVOICE_NO, "
													+"    INVOICE_DT, "
													+"    COMPANY, "
													+"    VESSEL, "
													+"    SECTION, "
													+"    AMOUNT, "
													+"    DETAILS, "
													+"    REMARKS,"
													+"	CREATED_BY,"
													+"  CREATED_DT "
													+"  ) "
													+"  VALUES "
													+"  ( ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ? , "
													+"    ? , "
													+"    ?, "
													+" 	  ?,"
													+"    now()"
													+"  )";

	public static final String UPDATE_COMMERCIAL_INV =   "   UPDATE COMMERCIAL_INVOICE "
													+"  SET YEAR  = ?, "
													+"  INVOICE_NO  = ?, "
													+"  INVOICE_DT  = ?, "
													+"  COMPANY   = ?, "
													+"  VESSEL  = ?, "
													+"  SECTION = ?, "
													+"  AMOUNT  = ?, "
													+"  DETAILS = ?, "
													+"  REMARKS = ?, "
													+"  MODIFIED_BY = ?, "
													+"  MODIFIED_DT = now() "
													+"  WHERE CI_NO = ?";

	public static final String GET_INS_CLAIM_LIST_FOR_REPORT ="SELECT "
			  +"INS_CLAIM_REF_ID, "
			  +"IC.INS_CLAIM_REF_NO, "
			  +"IC.CLUB_CODE, "
			  +"(SELECT DISTINCT CLUB_NAME "
			  +"FROM INSURANCE_CLUB_MASTER INC "
			  +"WHERE INC.CLUB_CODE = IC.CLUB_CODE "
			  +") AS CLUB_NAME, "
			  +"IC.CLAIM_VESSEL, "			  
			  +"TO_CHAR(IC.INCIDENT_DATE,'dd/mm/yyyy') AS INCIDENT_DATE, "
			  +"IC.CLAIMS_DESC, "
			  +"IC.REMARKS, "
			  +"IC.TOTAL_LOSS, "
			  +"IC.CLUB_REIMBURSEMENT, "
			  +"IC.SIMATECH_LOSS, "
			  +"IC.STATUS_CODE, "
			  +"(SELECT DISTINCT STATUS_NAME "
			  +"FROM INSURANCE_STATUS_MASTER "
			  +"WHERE STATUS_CODE = IC.STATUS_CODE "
			  +") STATUS_NAME "
			  +"FROM INSURANCE_CLAIMS IC ";

	
	public static final String GENERATE_AUTO_NUMBER=//"SELECT CASE WHEN MAX(CI_NO) IS NULL THEN 'CI00001' ELSE rpad(TO_CHAR(rPAD('CI',2)),2) ||lpad(TO_CHAR(MAX(TO_NUMBER(SUBSTR(CI_NO,3))+1)),5,0) END  AS ciNo FROM commercial_invoice";
			
			" SELECT CASE WHEN MAX(CI_NO) IS NULL THEN 'CI00001' ELSE rpad(max(CI_NO),2,'CI')  ||lpad(cast(cast((SUBSTRING(MAX(CI_NO),3)) as int)+1  as text),5,'0')  END  AS ciNo FROM commercial_invoice ";

	public static final String DELETE_COMMERCIAL_INV ="DELETE from commercial_invoice WHERE CI_NO = ?";
	
	public static final String DELETE_COMMERCIAL_INVOICE ="DELETE from commercial_invoice WHERE section = ?";

}
