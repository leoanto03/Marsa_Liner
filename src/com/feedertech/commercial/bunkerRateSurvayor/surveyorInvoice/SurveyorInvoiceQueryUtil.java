package com.feedertech.commercial.bunkerRateSurvayor.surveyorInvoice;

public class SurveyorInvoiceQueryUtil {

	public static final String GET_ARRANGED_BUNKER_CONF_LIST = "SELECT Bun_Conf_No as id, Bun_Conf_No AS text FROM surveyor_Report_entry "
			+ "WHERE Bun_Conf_No not in (SELECT Bun_Conf_No FROM Surveyor_Invoice_Dtl  where status='Approved') ORDER BY Bun_Conf_No DESC";

	public static final String SAVE_SI_ENTRY_HDR = "INSERT INTO Surveyor_Invoice_Dtl (SURVEYOR_INVOICE_NO, SURVEYOR_INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ "BUN_CONF_NO,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,CREATED_BY, CREATED_DT)   "
			+ "VALUES(?,TO_DATE(?,'DD/MM/YYYY'),?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?,now())";

	public static final String AUTO_GEN_SUR_INV_NO = "SELECT CASE WHEN MAX(SURVEYOR_INVOICE_NO) IS NULL THEN ? "
			+ "ELSE ? || LPAD((substring (MAX(SURVEYOR_INVOICE_NO) from 8)::integer + 1)::character varying,5,'0') END AS SURVEYOR_INVOICE_NO "
			+ "FROM Surveyor_Invoice_Dtl where SURVEYOR_INVOICE_NO like ?";

	public static final String GET_SURVEYINVOICE_HDR_LIST = "SELECT Surveyor_Invoice_No AS surveyorInvoiceNo, TO_CHAR(Surveyor_Invoice_Dt,'DD/MM/YYYY') AS surveyorInvoiceDate, Purchase_No AS purchaseOrderNo, "
			+ "surin.Supplier AS supplier,survm.vendor_name as supplierName, Due_Dt, Currency AS currency, Exchange_Rate AS exchangeRate,Description AS description, "
			+ "Tc_Amount AS tcAmount, Bc_Amount AS bcAmount, Partyinvoice_No AS partyInvoiceNo, TO_CHAR(Partyinvoice_Dt,'DD/MM/YYYY') AS partyInvoiceDate, "
			+ "Surin.Bun_Conf_No AS bunkerConfNo, TRIM(surin.STATUS) as status, pohdr.VESSEL_ID AS vesselCode, vess.vessel_name AS vesselName, "
			+ "pohdr.voyage_id as voyage "
			+ "FROM Surveyor_Invoice_Dtl surin "
			+ "LEFT JOIN Po_Bunker_Supplied pohdr on pohdr.PURCHASE_REF_NO = surin.BUN_CONF_NO "
			+ "LEFT JOIN Bunker_Surveyor bs on bs.bun_ref_no = pohdr.purchase_ref_no "
			+ "LEFT JOIN MANAGE_SURVEYOR ms on ms.MANAGE_ID = bs.MANAGE_ID "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = pohdr.vessel_id "
			+ "LEFT JOIN VENDOR_MASTER survm on survm.vendor_code = surin.SUPPLIER " + "ORDER BY Surveyor_Invoice_No DESC ";

	public static final String GET_SURVEYOR_INVOICE_DETAILS_FOR_EDIT = "SELECT Surveyor_Invoice_No AS surveyorInvoiceNo, TO_CHAR(Surveyor_Invoice_Dt,'DD/MM/YYYY') AS surveyorInvoiceDate, "
			+ "sidtl.Purchase_No as purchaseOrderNo,sidtl.supplier as supplierCode, "
			+ "sidtl.PARTYINVOICE_NO AS partyInvoiceNo, TO_CHAR(sidtl.PARTYINVOICE_DT,'DD/MM/YYYY') as partyInvoiceDate, "
			+ "sidtl.BUN_CONF_NO AS bunkerConfNo, sidtl.STATUS as status, sidtl.COMPANY_CODE as company, "
			+ "TO_CHAR(sidtl.DUE_DT,'DD/MM/YYYY') AS dueDate, sidtl.CURRENCY AS currency, sidtl.EXCHANGE_RATE AS exchangeRate, "
			+ "sidtl.DESCRIPTION AS description, sidtl.TC_AMOUNT AS tcAmount, sidtl.BC_AMOUNT AS bcAmount, "
			+ "pohdr.VESSEL_ID AS vesselCode, vess.vessel_name AS vesselName, pohdr.voyage_id as voyage, SUPPLIED_PORT portCode, "
			+ "ms.m_name as surveyorCode, surname.vendor_name as surveyorName FROM Surveyor_Invoice_Dtl sidtl "
			+ "LEFT JOIN Po_Bunker_Supplied pohdr on pohdr.PURCHASE_REF_NO = sidtl.BUN_CONF_NO "
			+ "LEFT JOIN Bunker_Surveyor bs on bs.bun_ref_no = pohdr.purchase_ref_no "
			+ "LEFT JOIN MANAGE_SURVEYOR ms on ms.MANAGE_ID = bs.MANAGE_ID "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = pohdr.vessel_id "
			+ "LEFT JOIN VENDOR_MASTER surname on surname.vendor_code = ms.m_name " + "where Surveyor_Invoice_No=?";

	public static final String UPDATE_SI_ENTRY_HDR = "UPDATE Surveyor_Invoice_Dtl SET SURVEYOR_INVOICE_DT=TO_DATE(?,'DD/MM/YYYY'),PURCHASE_NO=?,SUPPLIER=?, DUE_DT=TO_DATE(?,'DD/MM/YYYY'),"
			+ "CURRENCY=?,EXCHANGE_RATE=?, BUN_CONF_NO=?,PARTYINVOICE_NO=?,PARTYINVOICE_DT=TO_DATE(?,'DD/MM/YYYY'),BC_AMOUNT=?,TC_AMOUNT=?, "
			+ "STATUS=?,COMPANY_CODE=?,DESCRIPTION=?,MODIFIED_BY=?,MODIFIED_DT=now() WHERE SURVEYOR_INVOICE_NO=?   ";

	public static final String UPDATE_SI_ENTRY_STATUS = "UPDATE Surveyor_Invoice_Dtl SET STATUS=?, APPROVED_BY=?, APPROVED_DT=now() WHERE SURVEYOR_INVOICE_NO=?";

	public static final String DELETE_SUR_INVOICES = "DELETE  FROM Surveyor_Invoice_Dtl WHERE  SURVEYOR_INVOICE_NO=?";

}
