package com.feedertech.common.exportLog;

public class ExportLogQueryUtil {

	public static final String INSERT_DTL = "INSERT INTO Export_log_dtl (form_code,export_type,emp_id,export_date,export_name) VALUES(?,?,?,now(),?)";

}