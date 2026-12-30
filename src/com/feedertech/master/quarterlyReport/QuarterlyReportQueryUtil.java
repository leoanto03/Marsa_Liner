package com.feedertech.master.quarterlyReport;

public class QuarterlyReportQueryUtil {

	public static final String edit_code =
		"SELECT CASE WHEN MAX(qr_id) IS NULL THEN 'QR0001' " +
		"ELSE 'QR' || LPAD(CAST(CAST(SUBSTRING(MAX(qr_id),3) AS INT)+1 AS TEXT),4,'0') END " +
		"FROM quarterly_report";

	public static final String insert =
		"INSERT INTO quarterly_report " +
		"(qr_id, sr_number, quarter_code, report_date, open_date, close_date, status, remarks, created_by, created_date) " +
		"VALUES (?, ?, ?, to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY'), ?, ?, ?, now())";

	public static final String list =
		"SELECT q.qr_id AS qrId, q.sr_number AS srNumber, q.quarter_code AS quarterCode, " +
		"to_char(q.report_date,'DD/MM/YYYY') AS reportDate, " +
		"to_char(q.open_date,'DD/MM/YYYY') AS openDate, " +
		"to_char(q.close_date,'DD/MM/YYYY') AS closeDate, " +
		"COALESCE(q.status,true) AS status, " +
		"CASE WHEN COALESCE(q.status,true)=true THEN 'Active' ELSE 'InActive' END AS liststatus, " +
		"q.remarks AS remarks, " +
		"emc.emp_name AS createdby, to_char(q.created_date,'DD/MM/YYYY') AS createddate, " +
		"emm.emp_name AS modifiedby, to_char(q.modified_date,'DD/MM/YYYY') AS modifieddate " +
		"FROM quarterly_report q " +
		"LEFT JOIN employee_master emc ON emc.emp_id = q.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = q.modified_by " +
		"ORDER BY q.qr_id DESC";

	public static final String edit =
		"SELECT q.qr_id AS qrId, q.sr_number AS srNumber, q.quarter_code AS quarterCode, " +
		"to_char(q.report_date,'DD/MM/YYYY') AS reportDate, " +
		"to_char(q.open_date,'DD/MM/YYYY') AS openDate, " +
		"to_char(q.close_date,'DD/MM/YYYY') AS closeDate, " +
		"COALESCE(q.status,true) AS status, q.remarks AS remarks, " +
		"emc.emp_name AS createdby, to_char(q.created_date,'DD/MM/YYYY') AS createddate, " +
		"emm.emp_name AS modifiedby, to_char(q.modified_date,'DD/MM/YYYY') AS modifieddate " +
		"FROM quarterly_report q " +
		"LEFT JOIN employee_master emc ON emc.emp_id = q.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = q.modified_by " +
		"WHERE q.qr_id = ?";

	public static final String update =
		"UPDATE quarterly_report " +
		"SET sr_number=?, quarter_code=?, report_date=to_date(?,'DD/MM/YYYY'), " +
		"    open_date=to_date(?,'DD/MM/YYYY'), close_date=to_date(?,'DD/MM/YYYY'), " +
		"    status=?, remarks=?, modified_by=?, modified_date=now() " +
		"WHERE qr_id=?";

	public static final String delete = "DELETE FROM quarterly_report WHERE qr_id = ?";
}
