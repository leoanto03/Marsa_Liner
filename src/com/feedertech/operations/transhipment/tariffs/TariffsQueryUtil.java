package com.feedertech.operations.transhipment.tariffs;

public class TariffsQueryUtil {

	public static final String GetPort = "select port_code as portCode,port_name as portName from port_master";


	public static String list = "select cost_id as costId,pol as pol, pod as pod ,m20 as m20,m40 as m40,m45 as m45,d20 as d20,d40 as d40,d45 as d45, r20 as r20,r40 as r40,oog20 as oogr20,oog40 as oogr40,imco20 as imco20,imco40 as imco40,flexi20 as flexi20,flexi40 as flexi40,di20 as di20,di40 as di40 from tariffs_cost order by costId desc";
	
	
	public static String getcostIDAutoIncrement = " SELECT CASE WHEN MAX(cost_id) IS NULL THEN 'TSC00001' ELSE rpad(MAX(cost_id),'3','TSC') " +
			" ||lpad(cast(cast((SUBSTRING(MAX(cost_id),4)) as int)+1 as text),4,'0') END AS cost_id  FROM Tariffs_cost  where cost_id like 'TSC%' ";
	
	
	public static String UPDATE = "update tariffs_cost set pol = ? , m20 = ?, m40 = ?, m45 = ?, d20 = ?, d40 = ?, d45 = ? , r20 = ?, r40 = ?, oog20 = ?, oog40 = ?, imco20 = ?, imco40 = ?, flexi20 = ?, flexi40 = ?, di20 = ?, di40 = ? , pod = ? , stack = ? , shipment = ? , linetype = ? , containertype = ?  where cost_id = ? ";
	
	
	public static String EDIT = "select cost_id as costId,pol as pol,m20 as m20,m40 as m40,m45 as m45,d20 as d20,d40 as d40,d45 as d45, r20 as r20,r40 as r40,oog20 as oogr20,oog40 as oogr40,imco20 as imco20,imco40 as imco40,flexi20 as flexi20,flexi40 as flexi40,di20 as di20,di40 as di40, pod as pod , stack as stack, shipment as shipment , linetype as lType , containertype as cType  from tariffs_cost where cost_id=?";
	
	
	public static String delete = "delete from tariffs_cost where cost_id = ?";
	
	
	public static String add = " INSERT INTO tariffs_cost( cost_id,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco20,imco40,flexi20,flexi40,di20,di40,pod,stack,shipment,linetype,containertype) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	
	
	
	

	

}
