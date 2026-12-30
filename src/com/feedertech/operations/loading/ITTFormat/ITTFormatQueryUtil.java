package com.feedertech.operations.loading.ITTFormat;

public class ITTFormatQueryUtil {
	
	public static String CHECK_VOYAGE="select count(*) from voyage where voyage_id=?";
	
	public static String INSERT ="insert into itt_transfer(slno,ittdate,lineCode,stackCode,containerNo,"
														+ "size,category,ittType,inboundCarrier,outboundCarrier,accountof,created_by,created_dt)"
														+ "values (?,?,?,?,?,?,?,?,?,?,?,?,now())";
	
	
	public static String LIST="select id,slno,ittdate,lineCode,stackCode,containerNo,"
							 + "size,category,ittType,inboundCarrier,outboundCarrier,accountof,created_by,created_dt from itt_transfer where 1=1";
	
 
	public static String DELETE ="delete from itt_transfer where id=?";
}
