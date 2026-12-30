package com.feedertech.salesmktg.dfDocumentReport;

public class DFDocumentReportQueryUtil {

	public static final String GET_DF_DOC_REPORT = "SELECT df_id as dfid,sector AS sector, customer AS customer, contract_type AS contractType, port AS port, bsa_tue AS bsateu, bsa_wgt AS bsawgt, bsa_rate AS bsarate, shipping_term AS shippment, TO_CHAR(effective_from, 'DD-MM-YYYY') AS effectivefrom, end_on AS endon, due_month AS durationMonth, termination_days AS durationDays, remarks AS remarks,case when df_type='1' then 'Sell by MARSALINER' when df_type = '2' then 'Buy by MARSALINER' else '-' END as dftype, created_by AS filename FROM df_document_report order by created_dt desc ";

	public static final String GET_DOC_LIST = "SELECT df_id as dfid,sector AS sector, mm.mlo_name AS customer, case when contract_type='1' then 'Multiple Port Pair' when contract_type = '2' then 'Round Trip' when contract_type = '3' then 'Legwise'  else '-' END as contractType, port AS port, bsa_tue AS bsateu, bsa_wgt AS bsawgt, bsa_rate AS bsarate, shipping_term AS shippment, TO_CHAR(effective_from, 'DD/MM/YYYY') AS effectivefrom, TO_CHAR(end_on, 'DD/MM/YYYY') AS endon, due_month AS durationMonth, termination_days AS durationDays, remarks AS remarks,case when df_type='1' then 'Sell by MARSALINER' when df_type = '2' then 'Buy by MARSALINER' else '-' END as dftype,case when dfcount>0 then 'Y' else 'N' end attachedfile,null_or_empty(verify_flag,'N')  verifyflag FROM df_document_report ddr left join mlo_master mm on mm.mlo_code =ddr.customer left join (select count(*) dfcount,df_code from df_doc_files group by df_code) ddf on ddf.df_code=df_id where active='Y' order by created_dt desc ";

	public static final String GET_DF_DOC_ID = " SELECT CASE WHEN MAX(df_id) IS NULL THEN 'DF00001'ELSE 'DF' || lpad((CAST(SUBSTRING(MAX(df_id), 3) AS INTEGER) + 1)::text, 5, '0') END AS df_id FROM df_document_report WHERE df_id LIKE 'DF%' ";

	public static final String INSERT_DF_DOC = " INSERT INTO df_document_report (df_id,sector, customer, contract_type, port, bsa_tue, bsa_wgt, bsa_rate, shipping_term,due_month, termination_days, remarks,active,df_type, effective_from, end_on,created_by, created_dt) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,to_date(?,'DD-MM-YYYY'),to_date(?,'DD-MM-YYYY'), ?, now())";

	public static final String Check_mlo_code_new = "select mlo_code from mlo_master where MLO_ACTIVE='Y' and mlo_short_name=?";

	public static final String Check_sector_code_new = "select sector_code from sector_master where (sector_name=? or sector_code=?)";

	public static final String DF_Exists_Count = " select count(*) from  df_document_report where sector =? and customer =? and contract_type =? and effective_from::date = to_date(?,'dd/mm/yyyy') and end_on = to_date(?,'dd/mm/yyyy')";

	public static String checkport = "select port_code from port_master where port_code=?";

	public static String INSERT_FILES = "insert into df_doc_files(df_code,file_name,file_path) values(?,?,?)";

	public static String editDF = "SELECT df_id as dfid,sector AS sector, customer AS customer, contract_type AS contractType, port AS port, bsa_tue AS bsateu, bsa_wgt AS bsawgt, bsa_rate AS bsarate, shipping_term AS shippment, TO_CHAR(effective_from, 'DD-MM-YYYY') AS effectivefrom, TO_CHAR(end_on, 'DD-MM-YYYY') AS endon, due_month AS durationMonth, termination_days AS durationDays, remarks AS remarks,df_type dftype, created_by AS filename FROM df_document_report where df_id=?";

	public static String updateDF = "update df_document_report set sector=?, customer=?, contract_type=?, port=?, bsa_tue=?, bsa_wgt=?, bsa_rate=?, shipping_term=?, end_on=to_date(?,'DD-MM-YYYY'), due_month=?, termination_days=?, remarks=?,df_type=?, effective_from=to_date(?,'DD-MM-YYYY'),modified_by=?,modified_dt=now() where df_id=? ";

	public static String getFileList = "select file_name as filename,df_code dfid from df_doc_files where df_code= ?";

	public static String UPDATE_VERIFY_DFDOC = "update df_document_report set verify_flag=?,VERIFIED_BY=?,VERIFIED_dt=now() where df_id=?";

	public static String deleteDF ="update df_document_report set active='N' where df_id =?";

}
