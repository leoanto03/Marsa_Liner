package com.feedertech.salesmktg.averagerate;

public class AverageRateQueryUtil {

	public static String sViewAverageRate = "select POL pol,POD pod,VALID_FROM validfromDate,VALID_TILL validtillDate,coalesce(M20,0) m20,coalesce(M40,0) m40,coalesce(D20,0) d20,coalesce(D40,0) d40,coalesce(R20,0) r20,coalesce(R40,0) r40,AVG_CODE avgratecode from average_rate_master ";

	public static String ports = "select port_code pol from port_master where upper(port_status)='Y' order by pol ASC";

	public static String sSearchAverageRate = "select POL pol,POD pod,VALID_FROM validfromDate,VALID_TILL validtillDate,M20 m20,M40 m40,D20 d20,D40 d40,R20 r20,R40 r40,AVG_CODE avgratecode from average_rate_master where POL='BAB'";

	public static String sAddAverageRate = "INSERT INTO average_rate_master (POL, POD,VALID_FROM,VALID_TILL,M20,M40,D20,D40,R20,R40,AVG_CODE,created_by,created_dt)VALUES(:pol,:pod,to_date(:validfromDate,'dd-mm-yyyy'),to_date(:validtillDate,'dd-mm-yyyy'),:m20,:m40,:d20,:d40,:r20,:r40,'AVG'||nextval('AVG_CODE_SEQ'),:userId,now()) ";

	public static String sDeleteAverageRate = "DELETE  FROM AVERAGE_RATE_MASTER WHERE AVG_CODE = ?";

	public static String sEditAverageRate = " select POL pol,POD pod,VALID_FROM validfromDate,VALID_TILL validtillDate,coalesce(M20,0) m20,coalesce(M40,0) m40,coalesce(D20,0) d20,coalesce(D40,0) d40,coalesce(R20,0) r20,coalesce(R40,0) r40,AVG_CODE avgratecode  FROM average_rate_master where AVG_CODE=?";

	public static String sUpdateAverageRate = "UPDATE AVERAGE_RATE_MASTER SET  POL=:pol,POD=:pod,VALID_FROM=to_date(:validfromDate,'dd-mm-yyyy'),VALID_TILL=to_date(:validtillDate,'dd-mm-yyyy'),M20=:m20,M40=:m40,D20=:d20,D40=:d40,R20=:r20,R40=:r40 WHERE AVG_CODE=:avgratecode";

	public static final String Get_Code_Id ="SELECT CASE WHEN MAX(AVG_CODE) IS NULL  THEN 'ARM00001' ELSE "
			+"rpad(MAX(AVG_CODE),3,'ARM')|| lpad(cast(cast((SUBSTRING(MAX(AVG_CODE),5)) as int)+1  as text),5,'0') END FROM average_rate_master";
}
