package com.feedertech.salesmktg.generalRateIncrease;

public class GRIQueryUtil {

	public static String getSurcharge = " select sur_code id,sur_name as text " + " from surcharge_master  order by TRID ";

	public static String GET_BULK_DATA = "select distinct H.quotation_no,h.mlo_id,get_company(mlo_id) mloname,get_company(D.shipper_id) payerName, "
			+ " to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTill,sector_code,sector_name,pol,pod,D.QPP_ID ,"
			+ " C.SURCHARGE_ID,su.SUR_NAME"
			+ " FROM quotation H,quotation_port_pair D ,QUOTATION_CONTAINER_CHARGES C,Sector_master s,SURCHARGE_MASTER su"
			+ " WHERE H.QUOTATION_NO=D.quotation_NO and  D.QUOTATION_NO=C.QUOTATION_NO  and D.QPP_ID=C.QPP_ID and sector=s.SECTOR_CODE"
			+ " and c.SURCHARGE_ID=su.SUR_CODE  and upper(C.Nil_val) <>'NIL' and H.QUOTATION_NO like '%QO%' ";

	public static String UPDATE_CHARGES = "update QUOTATION_CONTAINER_CHARGES set M20=M20+?,M40=M40+?,M45=M45+?,D20=D20+?,D40=D40+?,D45=D45+? where QUOTATION_NO=? and QPP_ID=?  and SURCHARGE_ID=?";

	public static String containerQuery = " select container_type_id,"
			+ " container_type from container_type where container_type in('M20','M40','M45','D20','D40','D45','OOG20','OOG40','RI20','RI40') order by container_type_id ";

}
