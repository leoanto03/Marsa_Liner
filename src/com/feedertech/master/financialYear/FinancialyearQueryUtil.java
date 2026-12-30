package com.feedertech.master.financialYear;

public class FinancialyearQueryUtil {

	public static String sViewFinancialYear = "select FINYEAR_ID fyId ,to_char(FINYEAR_START_DT,'dd/mm/yyyy') fyFrom,to_char(FINYEAR_END_DT,'dd/mm/yyyy') fyTo,FINYEAR_SHORT_ID fyShortId,REMARKS remarks from FINYEAR_DEFN ";

	public static final String FY_CODE = "select 'FY'|| nvl(lpad(to_char(max(to_number(substr(FINYEAR_SHORT_ID,3)))+1), decode(length(to_char(max(to_number(substr(FINYEAR_SHORT_ID,3)))+1)),1,3,2,3,3,3,4,3,3,3, length(to_char(max(to_number(substr(FINYEAR_SHORT_ID,3)))+1))),'0'),'01') AS fyCode from FINYEAR_DEFN";

	public static final String SAVE_FY = "INSERT INTO FINYEAR_DEFN(FINYEAR_ID, FINYEAR_START_DT, FINYEAR_END_DT, FINYEAR_SHORT_ID, REMARKS) VALUES (?, to_date(?,'DD-MM-YY'), to_date(?,'DD-MM-YY'), ?, ?)";

	public static final String UPDATE_FY = "UPDATE FINYEAR_DEFN SET FINYEAR_START_DT=to_date(?,'DD-MM-YY'), FINYEAR_END_DT=to_date(?,'DD-MM-YY'), FINYEAR_ID=?, REMARKS=? WHERE FINYEAR_SHORT_ID=?";

	public static final String DELETE_FY = "Delete from FINYEAR_DEFN where FINYEAR_SHORT_ID=?";

	public static String FY_EDIT = "select FINYEAR_ID fyId ,to_char(FINYEAR_START_DT,'dd/mm/yyyy') fyFrom,to_char(FINYEAR_END_DT,'dd/mm/yyyy') fyTo,FINYEAR_SHORT_ID fyShortId,REMARKS remarks from FINYEAR_DEFN  where FINYEAR_SHORT_ID =?";
	
	public static String FY_EDIT_old = "select FINYEAR_ID fyId ,to_char(FINYEAR_START_DT,'dd/mm/yyyy') fyFrom,to_char(FINYEAR_END_DT,'dd/mm/yyyy') fyTo,FINYEAR_SHORT_ID fyShortId,REMARKS remarks from FINYEAR_DEFN  where FINYEAR_SHORT_ID =?";

}
