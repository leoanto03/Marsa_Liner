package com.feedertech.operations.report.storageInvoiceReport;

public class StorageInvoiceReportQueryUtil {

	public static String VIEW_LIST = "select mlo as mlo,container_no as conNo,linecode as lCode,cont_type as conType,rotation as rotation,diff as diff,prodt as prodt,provision as provision, dischdt as dDate,loadt_dt as lDate, d20 as d20 , d40 as d40, d45 as d45, m20 as m20, m40 as m40 , m45 as m45, dayspercontainer as days, weight as weight,shipment_term as sTerm from vw_storage_invoice_containers_list where dischdt::date  >=to_date(?,'dd/mm/yyyy') and dischdt::date  <to_date(?,'dd/mm/yyyy') order by dischdt,rotation,mlo,container_no";
	
	
	

}
