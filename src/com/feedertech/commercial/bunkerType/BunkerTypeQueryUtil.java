package com.feedertech.commercial.bunkerType;

public class BunkerTypeQueryUtil {

	public static final String GETBUNKERLIST = "select bunker_id,bunker_Description,Active_flag from bunker_type order by bunker_Description asc ";

	public static final String ADDBUNKERTYPE = "insert into bunker_type (bunker_id , bunker_Description , Active_flag  )  values (?,?,?) ";

	public static final String UPDATEBUNKERTYPE = "Update bunker_type set bunker_Description =? ,Active_flag=? where bunker_id = ?";

	public static final String UPDATEBUNKERTYPES = "Update bunker_type set Active_flag='N' where bunker_id = ?";

	public static final String DELETEBUNKERTYPE = " delete from bunker_type where bunker_id = ? ";

	public static String SELECTBUNKERTYP = "Select count(bunker_id) from bunker_type where bunker_Description = ?";
	
public static String GETBUNKERLIST_OLD = "select bunker_id,bunker_Description,Active_flag from bunker_type  where bunker_id = ?";
	
	public static String GET_ID  = "(SELECT CASE WHEN MAX(bunker_id) IS NULL THEN 'BT001' ELSE rpad(max(bunker_id),3,'BT') "
   + " ||lpad(cast(cast((SUBSTRING(MAX(bunker_id),5)) as int)+1  as text),2,'0') END FROM bunker_type);";

	public static String SELECTBUNKERTYPUP = "Select count(bunker_id) from bunker_type where bunker_Description = ? and bunker_id!=?";

}
