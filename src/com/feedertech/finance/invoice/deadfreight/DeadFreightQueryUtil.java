package com.feedertech.finance.invoice.deadfreight;

public class DeadFreightQueryUtil {

	public static final String GETCUSTOMERLIST = "select MLO_CODE as id ,MLO_NAME as text from mlo_master order by MLO_NAME limit 100";
	public static final String GETVESSELLIST = "select vessel_code as id, vessel_name as text from vessel_master order by vessel_name ";
	public static final String GETVOYAGELIST = "select VESSEL_ID as id , VOYAGE_ID as text from voyage where VESSEL_ID=? order by VOYAGE_ID";
	public static final String GETSLOTLIST = " select mlo_code as id ,mlo_name as text from mlo_master where SLOT_TYPE='Y'order by mlo_name";

}
