package com.feedertech.finance.transaction.jvaccounts.jvType;

public class JvTypeQueryUtil {

	

	public static final String GET_JV_TYPE_LIST = "select JV_TYPE_CODE as jvTypeCode,JV_TYPE_NAME as jvTypeName,JV_TYPE as jvType from JV_TYPE_MASTER ORDER BY JV_TYPE_CODE DESC";

	public static final String GET_JV_PARTNER_LIST = "select mlo_code jvPartnerCode,mlo_NAME jvPartnerName,MLO_SHORT_NAME jvPartnerShortName, "+
				"MLO_SHORT_NAME id, MLO_SHORT_NAME as name from mlo_master where SLOT_TYPE='Y' ORDER BY MLO_SHORT_NAME ASC";

	public static final String SAVE_JV_TYPE_HDR = "INSERT INTO JV_TYPE_MASTER (JV_TYPE_CODE,JV_TYPE,JV_TYPE_NAME) VALUES(?,?,?)";

	

	public static final String GET_JV_TYPE_NO = "SELECT CASE WHEN MAX(JV_TYPE_CODE) IS NULL THEN 'JT00001' ELSE rpad (max(JV_TYPE_CODE),2,'JT') || lpad(cast(cast((substring(MAX(JV_TYPE_CODE),5)) as int)+1 as text),5,'0') END AS JV_TYPE_CODE FROM JV_TYPE_MASTER";
	
	public static final String GET_JV_TYPE_EDIT_LIST = "SELECT JV_TYPE_CODE jvTypeCode, JV_TYPE jvType, JV_TYPE_NAME jvTypeName FROM Jv_Type_Master WHERE JV_TYPE_CODE=?";

	public static final String UPDATE_JV_TYPE_HDR = "UPDATE JV_TYPE_MASTER SET JV_TYPE=?,JV_TYPE_NAME=? WHERE JV_TYPE_CODE=? ";

	public static final String DELETE_JV_TYPE_HDR = "DELETE FROM JV_TYPE_MASTER WHERE JV_TYPE_CODE=? ";

	public static final String GET_JV_TYPE_NAME_LIST = "SELECT JV_TYPE_CODE as id, JV_TYPE_NAME as text FROM Jv_Type_Master order by JV_TYPE_NAME ASC ";

	public static final String GET_JV_TYPE_DEFN_NO = "SELECT CASE WHEN MAX(JV_TYPE_DEFN_CODE) IS NULL THEN 'JTD0001'  ELSE  'JTD' || lpad((max(to_number(substr(JV_TYPE_DEFN_CODE,4),'999999999999'))+1)::text,5,'0') END As JV_TYPE_DEFN_CODE FROM JV_TYPE_DEFINITION ";

	public static final String SAVE_JV_TYPE_DEFN_HDR = "INSERT INTO JV_TYPE_DEFINITION (JV_TYPE_DEFN_CODE,JV_TYPE_CODE,VALID_FROM,VALID_TO) VALUES(?,?,to_date(?,'dd-mm-yy'),to_date(?,'dd-mm-yy')) ";

	public static final String SAVE_JV_TYPE_SHARE = "INSERT INTO JV_TYPE_SHARE (JV_TYPE_DEFN_CODE,JV_PARNER_CODE,JV_PARNER_NAME,JV_SHARE) VALUES(?,?,?,?)";

	public static final String SAVE_JV_TYPE_SHARE_SERVICE = "INSERT INTO JV_TYPE_SHARE_SERVICE (JV_TYPE_DEFN_CODE,JV_PARNER_CODE,JV_PARNER_NAME,JV_SERVICE_CODE,JV_SHARE) "+ 
			"VALUES(?,?,?,?,?)";

	public static final String GET_JV_TYPE_DEFN_LIST ="select array_to_string(array_agg(distinct jv_service_code), ',') AS jvservicecode,jtd.JV_TYPE_DEFN_CODE as jvTypeDefnCode, jtd.JV_TYPE_CODE as jvTypeCode, "
			+ "			 JV_TYPE_NAME as jvTypeName,JV_TYPE as jvType, TO_CHAR(VALID_FROM,'DD/MM/YYYY') AS validFromDate, TO_CHAR(VALID_TO,'DD/MM/YYYY') AS validToDate from JV_TYPE_DEFINITION jtd "
			+ "			 INNER JOIN JV_TYPE_MASTER jt on Jt.Jv_Type_Code = Jtd.Jv_Type_Code "
			+ "			 INNER JOIN jv_type_share_service  on jtd.jv_type_defn_code=jv_type_share_service.jv_type_defn_code "
			+ "			 group by jtd.JV_TYPE_DEFN_CODE,jtd.JV_TYPE_CODE,JV_TYPE_NAME,VALID_FROM,VALID_TO,JV_TYPE "
			+ "			 ORDER BY jtd.JV_TYPE_DEFN_CODE DESC;";

	public static final String GET_JV_TYPE_DEFN_EDIT_LIST = "select JV_TYPE_DEFN_CODE as jvTypeDefnCode, JV_TYPE_CODE jvTypeCode, TO_CHAR(VALID_FROM,'DD/MM/YYYY') AS validFromDate, TO_CHAR(VALID_TO,'DD/MM/YYYY') AS validToDate "+
			"from JV_TYPE_DEFINITION where JV_TYPE_DEFN_CODE=? ";

	public static final String GET_JV_TYPE_SHARE_EDIT_LIST = "select distinct JV_TYPE_DEFN_CODE as jvTypeDefnCode, JV_PARNER_CODE jvCode, JV_PARNER_NAME jvName, JV_SHARE jvShare "+
			"from Jv_Type_Share_Service where JV_SERVICE_CODE in (select distinct  "+
			"first_value(JV_SERVICE_CODE) over (partition by JV_TYPE_DEFN_CODE order by JV_SERVICE_CODE DESC) as JV_SERVICE_CODE "+
			"from  Jv_Type_Share_Service) and JV_TYPE_DEFN_CODE=?";

	public static final String GET_JV_TYPE_SERVICE_EDIT_LIST = "select distinct JV_SERVICE_CODE serviceCode,JV_TYPE_DEFN_CODE from  Jv_Type_Share_Service where JV_TYPE_DEFN_CODE=?";

	public static final String GET_JV_TYPE_Partner_EDIT_LIST = "select distinct JV_PARNER_CODE jvPartnerCode, mlo_NAME jvPartnerName, JV_PARNER_NAME jvPartnerShortName, "+  
		 "JV_PARNER_NAME id,  JV_PARNER_NAME as name from Jv_Type_Share_Service  inner join mlo_master mlo on mlo.mlo_code = JV_PARNER_CODE where JV_SERVICE_CODE in (select distinct "+
		 "first_value(JV_SERVICE_CODE) over (partition by JV_TYPE_DEFN_CODE order by JV_SERVICE_CODE DESC) as JV_SERVICE_CODE  "+
		 "from  Jv_Type_Share_Service)  and JV_TYPE_DEFN_CODE=?";

	public static final String UPDATE_JV_TYPE_DEFN_HDR = "UPDATE JV_TYPE_DEFINITION SET JV_TYPE_CODE=?,VALID_FROM=TO_DATE(?,'dd-mm-yy'),VALID_TO=TO_DATE(?,'dd-mm-yy') WHERE JV_TYPE_DEFN_CODE =?";

	public static final String DELETE_JV_TYPE_DEFN_SHARE_SERVICE_HDR = "DELETE FROM JV_TYPE_SHARE_SERVICE WHERE JV_TYPE_DEFN_CODE=? ";
	public static final String DELETE_JV_TYPE_DEFN_HDR = "DELETE FROM JV_TYPE_DEFINITION WHERE JV_TYPE_DEFN_CODE=? ";
	
}
