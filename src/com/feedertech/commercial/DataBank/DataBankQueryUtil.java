package com.feedertech.commercial.DataBank;

public class DataBankQueryUtil {
	public static final String UPDATE_TENDER_CALENDAR_STATUS = "update tender_calendar set status = 'false' where tender_calendar_id = ? ";

	public static final String GENERATE_CODE ="SELECT CASE WHEN MAX(db_code) IS NULL  THEN 'DB00001' ELSE rpad(MAX(db_code),2,'DB')|| lpad(cast(cast((SUBSTRING(MAX(db_code),3)) as int)+1  as text),5,'0') END as db_code FROM data_bank";

	public static final String Editfilename = "select file_name   from databank_files where db_code=?";
	public static  String EDIT = "select db_code as dbCode, customer as customer,sector as sector ,to_char(valid_date,'dd/mm/yyyy') as validFrom,to_char(valid_till,'dd/mm/yyyy') as validTo ,remarks as remarks,df_swap as companyCode  from data_bank where db_code=?";

	public static  String UPDATE_TENDER_CALENDAR = "update data_bank set db_code = ? ,customer = ? ,sector = ?,valid_date = to_date(?,'dd/mm/yyyy'),valid_till = to_date(?,'dd/mm/yyyy')  ,remarks = ?,modified_by =? ,modified_on= now(),df_swap =?  where db_code = ?";

	public static  String DELETE_TENDER_CALENDAR = "DELETE  FROM tender_calendar  WHERE tender_calendar_id=?";

	public static  String GET_TENDER_LIST = "select db.db_code as dbCode, c.mlo_name as customer,sm.sector_name as sector ,to_char(valid_date,'dd/mm/yyyy') as validFrom,to_char(valid_till,'dd/mm/yyyy') as validTo ,db.remarks as remarks  from data_bank db left join MLO_MASTER c on c.mlo_code=db.customer left join sector_master sm on sm.sector_code=db.sector order by dbCode";

	public static  String ADD_TENDER_CALENDAR = "insert into data_bank(db_code,customer,sector,valid_date,valid_till,remarks,df_swap,created_by,created_on)   values (?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,now())";

	public static String select_previous_id = "SELECT  case when (select max(db_code)from data_bank where db_code~*?)"
				+"	 is null then '00001' ELSE   lpad(cast(cast((SUBSTRING((select max(db_code) from data_bank where db_code~*?),2)) "
				+"		 as int)+1  as text),4,'0')  END";

	public static String delete="delete from data_bank where db_code=?";

	public static String INSERT_FILES="insert into databank_files(db_code,file_name,file_path) values(?,?,?)";

	

	public static String deletedatabankfile="delete from databank_files where db_code=?;";


}
