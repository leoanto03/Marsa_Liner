package com.feedertech.finance.transaction.drydock;

public class DryDockQueryUtil {
	public static final String UPDATE_TENDER_CALENDAR_STATUS = "update tender_calendar set status = 'false' where tender_calendar_id = ? ";


	public static final String GENERATE_CODE ="SELECT CASE WHEN MAX(code) IS NULL  THEN 'DD00001' ELSE rpad(MAX(code),2,'DD')|| lpad(cast(cast((SUBSTRING(MAX(code),3)) as int)+1  as text),5,'0') END as db_code FROM dry_dock";
	public static  String EDIT = "select code as code, vessel as vessel,size as size,to_char(built_yr,'dd/mm/yyyy') as builtyr,to_char(next_due,'dd/mm/yyyy') as nextdueyr ,budget as budget,bwts_installed as bwtstobeinstalled,total_budget as totalbudget,bwts_installed as bwtstobeinstalled,bwts_budget as bwtsbudget,  "
 +"	scrap_age as scrapage,nsn_financed as nsnfinanced ,montly_reserve as monthlyreserve,days_to_drydock as daystodrydock,months_to_drydock as monthstodrydock,reservefor_thismonth as reserveforthismonth from dry_dock  where code=?";

	public static  String UPDATE_TENDER_CALENDAR = "update dry_dock set code = ? ,vessel = ? ,size = ?,built_yr = to_date(?,'dd/mm/yyyy'),next_due = to_date(?,'dd/mm/yyyy')  ,budget = ?,bwts_installed =? ,bwts_budget=?,total_budget=?,scrap_age=?,nsn_financed=?,montly_reserve=?,days_to_drydock=?,months_to_drydock=?,reservefor_thismonth=?,modified_by =? ,modified_on= now() where code = ?";

	public static  String DELETE_TENDER_CALENDAR = "DELETE  FROM tender_calendar  WHERE tender_calendar_id=?";

	public static  String GET_TENDER_LIST = "select code as code, vessel as vessel,size as size,to_char(built_yr,'dd/mm/yyyy') as builtyr,to_char(next_due,'dd/mm/yyyy') as nextdueyr ,budget as budget,bwts_installed as bwtstobeinstalled,total_budget as totalbudget,bwts_installed as bwtstobeinstalled,bwts_budget as bwtsbudget,  "
  +"	case when scrap_age = 'true' Then 'YES'  else 'NO' end as scrapage,case when nsn_financed = 'true' Then 'YES'  else 'NO' end as nsnfinanced  ,montly_reserve as monthlyreserve,days_to_drydock as daystodrydock,months_to_drydock as monthstodrydock,reservefor_thismonth as reserveforthismonth , e.emp_name as createdby from dry_dock d join employee_master e on e.emp_id=d.created_by";

	public static  String ADD = "insert into dry_dock(code,vessel,size,built_yr,next_due,budget,bwts_installed,bwts_budget,total_budget,scrap_age,nsn_financed,montly_reserve,days_to_drydock,months_to_drydock,reservefor_thismonth,created_on,created_by)   values (?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,now(),?)";
	public static String select_previous_id = "SELECT  case when (select max(db_code)from data_bank where db_code~*?)"
				+"	 is null then '00001' ELSE   lpad(cast(cast((SUBSTRING((select max(db_code) from data_bank where db_code~*?),2)) "
				+"		 as int)+1  as text),4,'0')  END";

	public static String delete="delete from dry_dock where code=?";
}
