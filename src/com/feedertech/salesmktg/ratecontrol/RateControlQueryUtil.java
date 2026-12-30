package com.feedertech.salesmktg.ratecontrol;

public class RateControlQueryUtil {

	public static final String GetPort = "select port_code as portCode,port_name as portName from port_master";

	public static String sGetRateControlList =  " select  category,RATE_CTRL_ID as rateControlCode,POL as pol,POD as pod,to_char(FROM_DT,'dd/mm/yyyy') as fromdate, "+
  " to_char(TO_DT,'dd/mm/yyyy') as todate,m20 , m40 , m45 , d20 , d40 , d45 , c_m20 cm20 ,c_m40 cm40 ,c_m45 cm45 ,c_d20 cd20 ,c_d40 cd40 ,c_d45 cd45 from"+
  " vw_rate_control";
	
	public static String sGetRateControlValidList =  " select  category,RATE_CTRL_ID as rateControlCode,POL as pol,POD as pod,to_char(FROM_DT,'dd/mm/yyyy') as fromdate, "+
			  " to_char(TO_DT,'dd/mm/yyyy') as todate,m20 , m40 , m45 , d20 , d40 , d45 , c_m20 cm20 ,c_m40 cm40 ,c_m45 cm45 ,c_d20 cd20 ,c_d40 cd40 ,c_d45 cd45 from"+
			  " vw_rate_control where TO_DT>=now() and FROM_DT<=now()";

	public static final String INSERT_CUSTOMER_DTL = "insert into mlo_master_dtl(MLO_CODE, PORT_CODE, POD, PAYER_ID,  sl_no) values(?, ?, ?, ?, '1')";


	public static String sGetRateControlEditList = "select RATE_CTRL_ID as rateControlCode,POL as pol,POD as pod,to_char(FROM_DT,'dd/MM/yyyy') as fromdate,to_char(TO_DT,'dd/MM/yyyy') as todate,category FROM RATE_CONTROL R where RATE_CTRL_ID=?";

	public static String GetContainerTypeList = "select CONTAINER_TYPE as containertypeId,CONTAINER_TYPE as containertype from container_type where CONTAINER_TYPE in ('D20','M20','D40','M40','D45','M45')";

	public static String getRateControlCodeAutoIncrement = "SELECT CASE WHEN MAX(RATE_CTRL_ID) IS NULL THEN 'RC1001'  ELSE  'RC' ||    (max(to_number(substr(RATE_CTRL_ID,3),'999999999999'))+1) END   FROM RATE_CONTROL";
	 
	public static String sAddRateControl = "insert into rate_control(RATE_CTRL_ID,POL,POD,FROM_DT,TO_DT,CREATED_BY,CREATED_DT,category)VALUES (?,?,?,to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,now(),?)";

	public static String sAddRateControlDetails = "insert into RATE_CONTROL_DTL(RATE_CTRL_ID,CONTAINER_TYPE,FLOOR_RATE,CEIL_RATE)values(?,?,?,?)";

	public static String sGetRateControlDetailList = " SELECT * "
+ "FROM crosstab( "
+ "  'select * from (select rate_ctrl_id, container_type, floor_rate "
+ "   from RATE_CONTROL_DTL     "
+ "union "
+ "select rate_ctrl_id, ''c''||container_type, ceil_rate "
+ "   from RATE_CONTROL_DTL) t order by 1,2 desc') "
+ "AS RATE_CONTROL_DTL(rate_ctrl_id character varying, m20 numeric, m40 numeric, m45 numeric, d20 numeric, d40 numeric, d45 numeric, "
+ " cm20 numeric, cm40 numeric, cm45 numeric, cd20 numeric, cd40 numeric, cd45 numeric) where rate_ctrl_id=? ";

	public static String sGetRateControlDetailEditList = "select lower(rc.CONTAINER_TYPE) as containerTypeId,rc.FLOOR_RATE as floorrate,rc.CEIL_RATE as ceilrate,upper(rc.container_type) as containertype from RATE_CONTROL_DTL rc    where rc.RATE_CTRL_ID=? and upper(rc.CONTAINER_TYPE)=?";

	public static String sDeleteRateControlDetails = "delete from RATE_CONTROL_DTL where RATE_CTRL_ID = ?";

	public static String sDeleteRateControl = "delete from RATE_CONTROL where RATE_CTRL_ID = ?";

	public static String sUpdateRateControlDetails = "update rate_control_dtl set FLOOR_RATE =? ,CEIL_RATE = ? where RATE_CTRL_ID = ? and container_type= ?";

	public static String sUpdateRateControl = "update rate_control set POL=?,POD=?,FROM_DT=to_date(?,'dd-mm-yyyy'),TO_DT=to_date(?,'dd-mm-yyyy'),MODIFIED_BY=?,MODIFIED_DT= now(),category=? where RATE_CTRL_ID=?";
	public static String GET_CONTAINER_DATA="select count(*) countdate from vw_rate_control where pol=? and pod=? and category =?";
	
	public static String EXTEND_RateControl = "update rate_control set TO_DT=to_date(?,'dd-mm-yyyy'),MODIFIED_BY=?,MODIFIED_DT= now() where RATE_CTRL_ID=?";
}
