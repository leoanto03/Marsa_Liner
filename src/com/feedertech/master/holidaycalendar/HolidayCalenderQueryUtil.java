package com.feedertech.master.holidaycalendar;

public class HolidayCalenderQueryUtil {

 
	public static final String ADDHOLIDAY = "insert into holiday_calendar (holiday_id , fromdate , todate, port, description,created_by,created_date,active_flag,office_function,option  )  values (?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,now(),?,?,?) ";

	public static final String UPDATE_HOLIDAY_DETAILS = "Update holiday_calendar set fromdate =to_date(?,'dd/mm/yyyy') ,todate=to_date(?,'dd/mm/yyyy') , port = ? , description = ?,modified_by = ?,active_flag = ?,office_function = ?,option =?,modified_date = now() where holiday_id = ?";

	public static final String DELETE_HOLIDAY_DATA = " delete from holiday_calendar where holiday_id = ? ";

	public static final String GETHOLIDAYLIST = "select holiday_id as holidayId,to_char(fromdate,'DD/MM/YYYY') as fromDate,to_char(todate, 'DD/MM/YYYY') as toDate,port as port,description as description,active_flag as activeFlag,office_function as officeFunction,option as option from holiday_calendar where port in (?) order by holiday_id asc ";

	public static final String SELECT_HOLIDAY_LIST = "select holiday_id as holidayId,to_char(fromdate,'yyyy-mm-dd HH24:MM:SS') as start, "
			+ "to_char(todate, 'yyyy-mm-dd HH24:MM:SS') as end, "
			+ "COALESCE(port || ' : ' || description, port) as title, (SELECT DATE_PART('day', todate::timestamp - fromdate::timestamp)) as days "
			+ ",active_flag as activeFlag,office_function as officeFunction,option as option from holiday_calendar order by holiday_id asc";

	public static final String HOLIDAY_DETAILS_UPLOAD = "insert into holiday_calendar (holiday_id , fromdate , todate, port, description,active_flag,office_function,created_by,created_date  )  values (?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,now()) ";

	public static final String HOLIDAY_DETAILS_UPLOAD_FILE = "insert into holiday_calendar_upload_files (insert_count,file_path,created_by,created_date) values (?,?,?,now())";

	public static final String SELECT_HOLIDAY_MESSAGE = "SELECT string_agg( "
			+ "    ( CASE "
			+ "        WHEN office_function = 'N' and active_flag='Y' THEN "
			+ "            CONCAT(port, ' - Office will be closed on ', TO_CHAR( fromdate, 'DY DD/MM/YYYY'), ' till ', TO_CHAR( todate, 'DY DD/MM/YYYY')) "
			+ "        WHEN office_function = 'Y' and active_flag='N' THEN "
			+ "            CONCAT(port, ' - Port will be closed on ', TO_CHAR( fromdate, 'DY DD/MM/YYYY'), ' till ', TO_CHAR( todate, 'DY DD/MM/YYYY')) "
			+ "        ELSE "
			+ "            CONCAT(port, ' - Office & Port will be closed on  ', TO_CHAR( fromdate, 'DY DD/MM/YYYY'), ' till ', TO_CHAR( todate, 'DY DD/MM/YYYY')) "
			+ "    end),'    🌟         ' order by fromdate asc ) AS holidayMessage "
			+ "FROM "
			+ "    holiday_calendar "
			+ "WHERE "
			+ "    (fromdate::date,todate::date) overlaps (CURRENT_DATE ,CURRENT_DATE + INTERVAL '21 days') "
			+ "    AND (active_flag = 'N' OR office_function = 'N')";

	public static final String GET_HOLIDAY_VALUE = "select holiday_id as holidayId,to_char(fromdate,'DD/MM/YYYY') as fromDate,to_char(todate, 'DD/MM/YYYY') as toDate,port as port,description as description,active_flag as activeFlag,office_function as officeFunction,option as option from holiday_calendar where holiday_id = ? ";


 
	public static String GET_ID  = "SELECT CASE WHEN MAX(holiday_id) IS NULL THEN 'HC001' ELSE  'HC' ||lpad((coalesce(max( substring(holiday_id, 3)::int),0)+1)::text,6,'0') END FROM holiday_calendar";

 
}
