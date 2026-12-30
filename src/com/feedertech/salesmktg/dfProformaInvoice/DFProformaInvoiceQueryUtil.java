package com.feedertech.salesmktg.dfProformaInvoice;

public class DFProformaInvoiceQueryUtil {
	
	public static String GET_BOOKING_ID = " SELECT DISTINCT book_dtl_id as id, book_dtl_id as text FROM booking_request_detail brd WHERE (approved_by IS NULL OR approved_by = '') AND approved_date IS null and billing_terms = 'DF'; ";
	
	public static String DF_PROFORMA_LIST = " SELECT \r\n"
			+ "    dhdr.invoice_no AS invoiceNo, \r\n"
			+ "    TO_CHAR(dhdr.invoice_dt, 'DD/MM/YYYY') AS invoiceDate, \r\n"
			+ "    dhdr.customer AS customer, \r\n"
			+ "    dhdr.subject AS subject, \r\n"
			+ "    dhdr.currency AS currencyCode, \r\n"
			+ "    dhdr.exchange_rate AS exchangeRate, \r\n"
			+ "    dhdr.voyage_code AS voyage, \r\n"
			+ "    dhdr.vessel AS vessel, \r\n"
			+ "    dhdr.quotation_no AS quotation,\r\n"
			+ "    ddtl.tc_amount AS tcAmount,\r\n"
			+ "    ddtl.bc_amount AS bcAmount\r\n"
			+ "FROM dfproforma_invoice_hdr dhdr\r\n"
			+ "LEFT JOIN dfproforma_invoice_dtl ddtl ON ddtl.invoice_no = dhdr.invoice_no\r\n"
			+ "ORDER BY dhdr.invoice_dt DESC; ";
	
	public static String GET_BOOKING_ID_VALUES = " SELECT brh.voyage_no AS voyage, vm.vessel_code || '-' || vm.vessel_name AS vessel, brd.pol, brd.pod, brd.fpod,\r\n"
			+ "mm.mlo_name AS customer, mm1.mlo_name AS payer, vsm.sector_code AS sector,mm.mlo_code as customercode\r\n"
			+ "FROM booking_request_detail brd\r\n"
			+ "JOIN booking_request_header brh ON brh.book_req_id = brd.book_req_id\r\n"
			+ "JOIN mlo_master mm ON mm.mlo_code = brd.mlo JOIN mlo_master mm1 ON mm1.mlo_code = brd.shipper\r\n"
			+ "JOIN vessel_service_master vsm ON vsm.vessel_code = brh.vessel_id\r\n"
			+ "left join vessel_master vm on vm.vessel_code = brh.vessel_id\r\n"
			+ "WHERE brd.book_dtl_id = ? AND (brd.approved_by IS NULL OR TRIM(brd.approved_by) = '')\r\n"
			+ "AND brd.approved_date IS NULL AND brd.billing_terms = 'DF'\r\n"
			+ "ORDER BY brd.book_dtl_id; ";
	
	public static String GET_CURRENCY_DETAILS = " select currency_code as id, CURRENCY_CODE || '-' || currency_name as text from currency_master cm ";
	
	public static String GET_EXCHANGE_RATES_DETAILS = "SELECT cm.currency_code AS currencycode, \r\n"
			+ "			       cm.currency_name AS currencyname,         ert.value AS exchangerate\r\n"
			+ "			FROM currency_master cm JOIN exchange_rate_table ert \r\n"
			+ "			  ON cm.currency_code = ert.currency\r\n"
			+ "			  AND ert.created_dt = (       SELECT MAX(created_dt) \r\n"
			+ "			      FROM exchange_rate_table        WHERE currency = ?   ); ";
	
	public static String GET_BOOKING_ID_QUOTATION_VALUES = " select df_amount from df_quotation dq where quotation_no = ? ";
	
	public static String GET_QUOTATION_DETAILS = " SELECT  quotation_no as id,quotation_no as text  FROM df_quotation  WHERE df_service = ? AND df_voyage = ? AND customer = ? ";

	public static String GETMLOLIST = "SELECT  ACCT_HEAD_CODE as id,ACCT_HEAD_CODE||'-'||PAYER_NAME as text,PAYER_CURR_CODE as currencyCode,"
			+ " PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,port_code as pol,pod,payer_short_name as payerShortName    FROM "
			+ "	(SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,s.port_code,s.pod,payer_short_name" + " FROM PAYER_MASTER PA "
			+ "	JOIN MLO_MASTER_DTL S ON S.PAYER_ID = PA.PAYER_CODE  AND S.MLO_CODE= ? and payer_active = 'Y') TEMP";

	public static String GETMLOLISTBYPOL = "SELECT  ACCT_HEAD_CODE as id,ACCT_HEAD_CODE||'-'||PAYER_NAME as text,PAYER_CURR_CODE as currencyCode,"
			+ " PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,port_code as pol,pod,payer_short_name as payerShortName   FROM "
			+ "	(SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,s.port_code,s.pod,payer_short_name  " + " FROM PAYER_MASTER PA "
			+ "	JOIN MLO_MASTER_DTL S ON S.PAYER_ID = PA.PAYER_CODE  AND S.MLO_CODE= ? and payer_active = 'Y') TEMP WHERE port_code=? ";
	
	public static String SAVE_DFPROFORMA_INVOICE_HDR = "Insert into dfproforma_invoice_hdr (INVOICE_NO,INVOICE_DT,CUSTOMER,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,CREATED_BY,CREATED_DT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,FPOD,mode,work_order) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?) ";
	
	public static String GET_DFPROFORMA_INVOICE_NO = "SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? ELSE rpad(MAX(invoice_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(invoice_no),?)) as int)+1 as text),4,'0') END AS invoice_no " + " FROM dfproforma_invoice_hdr where invoice_no like ?";
	
	public static String GET_DFPROFORMA_INV_LOCATION = "select country as location from company_master where company_code = ?";
	
	public static String SAVE_DFPROFORMA_INVOICE_DTL = "insert into dfproforma_invoice_dtl (INVOICE_NO,SL_NO,ACCOUNT_HEAD,SUB_ACCOUNT_CODE,DESCRIPTION,TC_AMOUNT,BC_AMOUNT,TOTAL_BC_AMOUNT,TOTAL_TC_AMOUNT,PORT_SEQUENCE,VESSEL,VOYAGE,SECTOR)values (?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String SEARCH_LIST_DF_PROFORMA_INVOICE = "SELECT TO_CHAR(a.Invoice_dt, 'DD-MM-YYYY') AS InvoiceDate,a.invoice_no AS InvoiceNo,  \r\n"
			+ "        a.customer AS customer, a.subject AS subject,  \r\n"
			+ "        a.currency AS currencyCode, a.exchange_rate AS exchangeRate,  \r\n"
			+ "        a.voyage_code AS voyage, a.sector AS sector,  \r\n"
			+ "        a.tues_20 AS tuestwo, a.tues_40 AS tuesfour,  \r\n"
			+ "        a.mlo AS mlo, a.vessel AS vessel, a.pol AS pol,  \r\n"
			+ "        a.pod AS pod, a.quotation_no AS quotation,  \r\n"
			+ "        a.fpod AS fpod, a.work_order AS workOrder,  \r\n"
			+ "        b.account_head AS accountHead, b.sub_account_code AS subAccount,  \r\n"
			+ "        b.description AS description, b.tc_amount AS tcAmount,  \r\n"
			+ "        b.bc_amount AS bcAmount, b.tc_amount AS totalTcAmount,  \r\n"
			+ "        b.bc_amount AS totalBcAmount  \r\n"
			+ "        FROM dfproforma_invoice_hdr a  \r\n"
			+ "        LEFT JOIN dfproforma_invoice_dtl b ON a.invoice_no = b.invoice_no";
	
	public final static String  GETPAYE_COUNTRY = "select  pm.payment_center_country paymentCenter \r\n"
			+ "from  dfproforma_invoice_hdr  dfp \r\n"
			+ "left join payer_master pm  \r\n"
			+ "on pm.acct_head_code = dfp.mlo where dfp.invoice_no = ?";
	
	public static final String GET_DF_PROFORMA_INVOICE_DTL_VIEW = "SELECT distinct dfhdr.invoice_no as invoiceNo,dfhdr.invoice_dt as invoiceDate,dfhdr.work_order as wo_no,dfhdr.customer as customer,dfhdr.pol as pol,dfhdr.pod as pod,dfhdr.fpod as fpod,dfhdr.created_dt as createdt,dfhdr.created_dt as posteddate, dfdtl.SL_NO AS slNo, dfdtl.account_head AS accountHead, dfdtl.account_head || '-' || ahm.acct_head_name AS accountHeadName, dfdtl.DESCRIPTION AS narration,\r\n"
			+ "(SELECT account_head || '-' || ahm2.acct_head_name FROM dfproforma_invoice_dtl sub LEFT JOIN ACCOUNT_HEAD_MASTER ahm2 ON ahm2.acct_head_code = sub.account_head WHERE sub.invoice_no = dfdtl.invoice_no AND sub.DESCRIPTION = dfdtl.account_head AND sub.sl_no = dfdtl.sl_no + 1 LIMIT 1) AS vatAccount,\r\n"
			+ "case when vat_tc is null or vat_tc =0 then  null_or_empty((select tc_amount from dfproforma_invoice_dtl where invoice_no=dfdtl.invoice_no and  sl_no=dfdtl.sl_no+1 limit 1),0) else vat_tc end vattcamount, \r\n"
			+ "case when vat_bc is null or vat_bc =0 then  null_or_empty((select bc_amount from dfproforma_invoice_dtl where invoice_no=dfdtl.invoice_no and  sl_no=dfdtl.sl_no+1 limit 1),0) else vat_bc end vatbcamount,\r\n"
			+ "dfdtl.BC_AMOUNT AS bcAmount, dfdtl.TC_AMOUNT AS tcAmount, dfdtl.VESSEL AS vesselCode, COALESCE(vess.Vessel_Name, '') AS vesselName, dfdtl.VOYAGE AS voyageCode, dfhdr.SECTOR AS sectorCode, COALESCE(serv.Sector_Name, '') AS sectorName,pm.payer_address as customerAddress,pm.payer_address1 as customerAddress1,\r\n"
			+ "sg.Sub_group_Acct_Code AS subGroupCode, sg.sub_group_acct_name AS subGroupName, dfdtl.SUB_ACCOUNT_CODE AS subAccountCode, dfdtl.SUB_ACCOUNT_CODE || '-' || COALESCE(mlo.mlo_name, '') || COALESCE(vend.vendor_name, '') || COALESCE(payer.payer_name, '') AS subAccountName,dfhdr.currency as currencyName,dfhdr.gi_company_code as location,\r\n"
			+ "CASE WHEN null_or_empty(dfdtl.PORT_SEQUENCE) = FALSE THEN dfdtl.PORT_SEQUENCE || '-' || dfhdr.pol ELSE dfhdr.pol END AS portCode, dfhdr.mlo AS agentCode, dfhdr.customer AS customerCode, COALESCE(dfdtl.PORT_SEQUENCE, '0') AS portSequence\r\n"
			+ "FROM dfproforma_invoice_dtl dfdtl\r\n"
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.acct_head_code = dfdtl.account_head\r\n"
			+ "LEFT JOIN dfproforma_invoice_hdr dfhdr ON dfhdr.invoice_no = dfdtl.invoice_no\r\n"
			+ "LEFT JOIN Sub_Group_Acct_Master sg ON sg.Sub_Group_Acct_Code = ahm.Subgroup_Acct_Code\r\n"
			+ "LEFT JOIN mlo_master mlo ON mlo.ACCT_HEAD_CODE = dfdtl.Sub_Account_Code\r\n"
			+ "LEFT JOIN Vendor_Master vend ON vend.ACCT_HEAD_CODE = dfdtl.Sub_Account_Code\r\n"
			+ "LEFT JOIN PAYER_MASTER payer ON payer.ACCT_HEAD_CODE = dfdtl.Sub_Account_Code\r\n"
			+ "LEFT JOIN PAYER_MASTER pm ON pm.payer_name = dfhdr.customer\r\n"
			+ "LEFT JOIN VESSEL_MASTER vess ON vess.vessel_code = dfdtl.Vessel\r\n"
			+ "LEFT JOIN Sector_Master serv ON serv.Sector_Code = dfdtl.SECTOR\r\n"
			+ "LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = dfhdr.GI_COMPANY_CODE\r\n"
			+ "WHERE dfdtl.invoice_no = ? AND dfdtl.account_head NOT IN (SELECT tax_account_id FROM tax)\r\n"
			+ "ORDER BY dfdtl.SL_NO asc";

	public static final String GET_DF_PROFORMA_INVOICE_DTL_TOTAL = "select COALESCE(sum(TC_AMOUNT),0.0) as tcAmount,COALESCE(sum(BC_AMOUNT),0.0)as bcAmount from dfproforma_invoice_dtl where INVOICE_NO =?";

	public static final String GET_DF_PROFORMA_INVOICE_DTL_TOTAL1 = "select COALESCE(sum(TC_AMOUNT),0.0) as tcAmount,COALESCE(sum(BC_AMOUNT),0.0)as bcAmount from dfproforma_invoice_dtl where INVOICE_NO =?  and  ACCOUNT_HEAD not in (select tax_account_id from tax)";

	public static String getvattype="select vat_type ||' @ '||vat_perc||' % ' as vattype  from  dfproforma_invoice_dtl where invoice_no =? and sl_no =1";

	public static final String CCG_SERVICE_TYPE_CHECK = " select count(*) from dfproforma_invoice_dtl dfdtl inner join voyage v on v.voyage_id=dfdtl.voyage where invoice_no like '%SIGI%' and invoice_no=? and null_or_empty(voyage)=false and v.sector_id='CSC' ";

	public static final String GET_DF_PROFORMA_INVOICE_HDR_VIEWS = "SELECT TO_CHAR(dfhdr.invoice_dt, 'DD/MM/YYYY') AS invoiceDate, dfdtl.SL_NO AS slNo,\r\n"
			+ "dfdtl.account_head || '-' || ahm.acct_head_name AS accountHeadName, dfdtl.DESCRIPTION AS narration, TO_CHAR(dfhdr.created_dt, 'DD/MM/YYYY') AS createdDate,\r\n"
			+ "dfdtl.BC_AMOUNT AS bcAmount, dfdtl.TC_AMOUNT AS tcAmount, COALESCE(vess.Vessel_Name, '') AS vesselName,cm.company_name AS Company,work_order AS workOrder,\r\n"
			+ "dfdtl.VOYAGE AS voyageCode, dfhdr.sector AS serviceName, dfhdr.customer AS customer,pm.payer_name AS payer,dfhdr.exchange_rate AS exchangeRate, dfhdr.tues_20 AS unit20,dfhdr.tues_40 AS unit40,\r\n"
			+ "dfhdr.currency AS currencyName, dfhdr.pol AS pol, dfhdr.pod AS pod, dfhdr.fpod AS fpod, dfhdr.quotation_no AS quotation,subject AS subject,\r\n"
			+ "CASE WHEN null_or_empty(dfdtl.PORT_SEQUENCE) = FALSE THEN dfdtl.PORT_SEQUENCE || '-' || dfhdr.pol ELSE dfhdr.pol END AS portCode\r\n"
			+ "FROM dfproforma_invoice_dtl dfdtl\r\n"
			+ "LEFT JOIN dfproforma_invoice_hdr dfhdr ON dfhdr.invoice_no = dfdtl.invoice_no\r\n"
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.acct_head_code = dfdtl.account_head\r\n"
			+ "LEFT JOIN company_master cm ON cm.company_code = dfhdr.gi_company_code\r\n"
			+ "LEFT JOIN payer_master pm ON pm.acct_head_code = dfhdr.mlo\r\n"
			+ "LEFT JOIN VESSEL_MASTER vess ON vess.vessel_code = dfdtl.Vessel\r\n"
			+ "LEFT JOIN Sector_Master serv ON serv.Sector_Code = dfdtl.SECTOR\r\n"
			+ "WHERE dfdtl.invoice_no = ? AND dfdtl.account_head NOT IN (SELECT tax_account_id FROM tax)\r\n"
			+ "ORDER BY dfdtl.SL_NO ASC;";

	public static final String GET_DF_PROFORMA_INVOICE_DTL_VIEWS = "SELECT dfhdr.invoice_dt AS invoiceDate, dfdtl.SL_NO AS slNo,\r\n"
			+ "dfdtl.account_head || '-' || ahm.acct_head_name AS accountHead,ahm.acct_head_code AS subAccountCode, dfdtl.DESCRIPTION AS narration,\r\n"
			+ "dfdtl.BC_AMOUNT AS bcAmount, dfdtl.TC_AMOUNT AS tcAmount, COALESCE(vess.Vessel_Name, '') AS vesselName,\r\n"
			+ "dfdtl.VOYAGE AS voyageCode, dfhdr.sector AS service, dfhdr.customer AS customer,\r\n"
			+ "dfhdr.currency AS currencyName, dfhdr.pol AS pol, dfhdr.pod AS pod, dfhdr.fpod AS fpod, dfhdr.quotation_no AS quotation,\r\n"
			+ "CASE WHEN null_or_empty(dfdtl.PORT_SEQUENCE) = FALSE THEN dfdtl.PORT_SEQUENCE || '-' || dfhdr.pol ELSE dfhdr.pol END AS portCode\r\n"
			+ "FROM dfproforma_invoice_dtl dfdtl\r\n"
			+ "LEFT JOIN dfproforma_invoice_hdr dfhdr ON dfhdr.invoice_no = dfdtl.invoice_no\r\n"
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.acct_head_code = dfdtl.account_head\r\n"
			+ "LEFT JOIN VESSEL_MASTER vess ON vess.vessel_code = dfdtl.Vessel\r\n"
			+ "LEFT JOIN Sector_Master serv ON serv.Sector_Code = dfdtl.SECTOR\r\n"
			+ "WHERE dfdtl.invoice_no = ? AND dfdtl.account_head NOT IN (SELECT tax_account_id FROM tax)\r\n"
			+ "ORDER BY dfdtl.SL_NO ASC;";

	
}
