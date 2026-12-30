package com.feedertech.salesmktg.chargetype;

public class ChargeTypesQueryUtil {

	public static String CHARGES_TYPE = "select distinct CHARGE_CODE id,CHARGE_NAME text,STATUS status,CHARGE_DESC remarks from PORT_CHARGE_TYPES where STATUS = 'Y' order by CHARGE_NAME";

	public static String CHECK_CHARGE_TYPE = " select count(*) from PORT_CHARGE_TYPES " + " where CHARGE_CODE<>? and CHARGE_NAME = ";

	public static String geChargeTypeCode = "SELECT CASE WHEN MAX(CHARGE_CODE) IS NULL THEN 'CT001'" + "  ELSE rpad(to_char(rPAD('CT',2)),2)||"
			+ " lpad(to_char(MAX(TO_NUMBER(SUBSTR(CHARGE_CODE,3))+1)),3,0)" + " END FROM PORT_CHARGE_TYPES";

	public static String INSERT = "insert into PORT_CHARGE_TYPES (CHARGE_CODE,CHARGE_NAME,CHARGE_DESC,"
			+ "STATUS,CREATED_BY,CREATED_DT) values(?,?,?,?,?,sysdate) ";

	public static String UPDATE = "update PORT_CHARGE_TYPES set  CHARGE_NAME =? ,CHARGE_DESC=?,STATUS=? ,MODIFIED_BY=?,MODIFIED_DT=sysdate where CHARGE_CODE=?";

	public static String DELETE = "delete from PORT_CHARGE_TYPES where  CHARGE_CODE=?";

	public static String EDIT_CHARGES_TYPE = "select distinct CHARGE_CODE id,CHARGE_NAME text,STATUS status,CHARGE_DESC remarks from PORT_CHARGE_TYPES where STATUS = 'Y' and CHARGE_CODE=? order by CHARGE_NAME";

}
