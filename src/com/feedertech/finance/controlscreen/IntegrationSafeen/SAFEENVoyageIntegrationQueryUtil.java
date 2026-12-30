package com.feedertech.finance.controlscreen.IntegrationSafeen;

public class SAFEENVoyageIntegrationQueryUtil {

	public static String inserLog_Safeen_Voyage = " insert into safeen_voyage_sync_log_detail (voyage,status,error_code,description,resp_description,service,created_dt) values (?,?,?,?,?,?,now()) ";

}
