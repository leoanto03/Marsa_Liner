package com.feedertech.salesmktg.emailBankService;

public class EmailBankServiceQueryUtil {
					
	public static final String GET_EMAIL_BANK_SERVICE_LIST = "select * from (select  sector_code as id, coalesce(mlo_short_name,sector_code) as text,"
			+ "  type_of_email as typeofMails,countryCode from email_bank_service "
			+ "  left join mlo_master on mlo_code=sector_code) temp order by typeofMails";
	
	public static final String GET_TDR_EMAIL_BANK_SERVICE_LIST = "select * from (select  sector_code as id, coalesce(mlo_short_name,sector_code) as text,"
			+ "  type_of_email as typeofMails from tdr_mlo_email_bank_service "
			+ "  left join mlo_master on mlo_code=sector_code) temp order by typeofMails";

	public static final String GET_EMAIL_BANK_SERVICE_DATA = " select type_of_email typeofMails,sector_code id,	coalesce(mlo_short_name,sector_code) as serviceCode,  email as emailId,cm.country_id as countryCode,cm.country_name as country_name \r\n" + 
			"					from email_bank_service       left join mlo_master on mlo_code=sector_code\r\n" + 
			"					 left join country_master cm on countrycode= cm.country_id ";

	public static final String GET_SERVICE_LIST = "select coalesce(mlo_short_name,sector_code) as id,  	coalesce(mlo_short_name,sector_code) as text "
			+ "			from email_bank_service " + "      left join mlo_master on mlo_code=sector_code";

	/*
	 * "select " + "vs.SECTOR_CODE AS id," + "vs.sector_code as text  " +
	 * "from vessel_service_master vs,sector_master s " +
	 * "where vs.sector_code=s.sector_code  " + "order by vs.sector_code";
	 */
	public static final String INSERT_EMAIL_BANK_SERVICE = "insert " + "into "
			+ "email_bank_service (type_of_email,sector_code,countryCode,email,created_by,created_dt)" + "values(?,?,?,?,?,now())";

	public static final String UPDATE_EMAIL_BANK_SERVICE = "update " + "email_bank_service " + "set " + "email=?, countryCode=?, modified_by=?,modified_dt=now()"
			+ " where sector_code=?";

	public static final String DELETE_EMAIL_BANK_SERVICE = "delete from email_bank_service where sector_code =?";
	
	public static final String CHECK_SERVICE="select count(*) from email_bank_service where sector_code =?";

	
	
	public static final String GET_TDR_EMAIL_BANK_SERVICE_DATA = "select type_of_email typeofMails,sector_code id,	coalesce(mlo_short_name,sector_code) as serviceCode,  email as emailId "
			+ "			from tdr_mlo_email_bank_service " + "      left join mlo_master on mlo_code=sector_code";

	public static final String INSERT_TDR_EMAIL_BANK_SERVICE = "insert " + "into "
			+ "tdr_mlo_email_bank_service (type_of_email,sector_code,email,created_by,created_dt)" + "values(?,?,?,?,now())";

	public static final String UPDATE_TDR_EMAIL_BANK_SERVICE = "update " + "tdr_mlo_email_bank_service " + "set " + "email=?,modified_by=?,modified_dt=now()"
			+ " where sector_code=?";

	public static final String CHECK_TDR_SERVICE = "select count(*) from tdr_mlo_email_bank_service where sector_code =?";
}
