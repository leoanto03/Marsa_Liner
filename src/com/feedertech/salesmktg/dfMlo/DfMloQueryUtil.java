package com.feedertech.salesmktg.dfMlo;

public class DfMloQueryUtil {

	public static final String getIDAutoIncrement = "SELECT CASE WHEN MAX(df_id) IS NULL  THEN 'DF001' ELSE rpad(MAX(df_id),2,'DF')|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(df_id),3)) as int)+1  as text),3,'0') END as df_id FROM DF_MLO_START_PORT";
	
	public static final String list = "select df_id as dfId , simcompanyName(mlo_name) as customerName , sector as sector , port as port from DF_MLO_START_PORT order by df_id desc" ;
	
	public static final String EDIT = "select df_id as dfId , mlo_name as customerName , sector as sector , port as port from DF_MLO_START_PORT where df_id = ?";
	
	public static final String UPDATE = "update DF_MLO_START_PORT set mlo_name = ? , sector = ? , port = ? where df_id = ?" ;
	
	public static final String delete = "delete from DF_MLO_START_PORT where df_id = ? ";

	public static final String CHECK = "select count(*) from DF_MLO_START_PORT where mlo_name = ? AND sector = ?  AND port = ? ";
	
	public static String add = "insert into DF_MLO_START_PORT (df_id,mlo_name,sector,port) values (?,?,?,?)";

}
