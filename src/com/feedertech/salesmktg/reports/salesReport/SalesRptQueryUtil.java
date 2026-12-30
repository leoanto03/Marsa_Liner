package com.feedertech.salesmktg.reports.salesReport;

public class SalesRptQueryUtil {

	public final static String getPortList = "select port_code from port_master where PORT_STATUS='Y' order by  port_code";
	
	public final static String getSectorList = "select sector_code,sector_name from sector_master  where sector_active ='Y'  order by  sector_code";


	public final static String getEmpDetails = "select COMPANY_CODE,LOGIN_FLAG,PORT from employee_master where emp_id = ?";
	
	public final static String getSalesReportBoth = "select  VESSEL,  VOYAGE_ID, SECTOR, " + " SAILING_DT,  MLO as CUSTOMER, STACK, "
			+ "  pol, POL_ISO_CODE, pod,  POD_ISO_CODE, fpod, fpod_iso_code ,(case when POD_ISO_CODE = fpod_iso_code then 'N' else 'Y' end) as TS,TO_CHAR(to_date(SAILING_DT,'dd-mon-yyyy') ,'Mon-yyyy') as month, SLOP_CODE as SLOT,SUBSLOT, m20,m40, m45, d20, d40,d45, "
			+ " r20,r40,  oog20, oog40, RI20,RI40, mh40,dh40,rh40, di20,di40,mi20,mi40, " + " FLEXI_20,FLEXI_40,IMCO_20 as IMCO51_20,IMCO_40 as IMCO51_40,SLOT_LOSS, TOT_20S, "
			+ " TOT_40S, " + " total_teus,TOTAL_DRY , TOTAL_RFS , " + " TOTAL_MTYS,TOTAL_OOG, " + " TOTAL_IMCO , "
			+ " weight,week as WEEK,remarks,INCHARGE,INVOICE_TO,case when null_or_empty(shipment) then 'FI/FO' else shipment end as SHIPMENT," + " SPECIAL,WO_NO,VESSEL_OPTR, "
			+ " ACTIVITY_NAME,MLO_CATEGORY,coalesce((select customer_group_name from customer_group_master  where customer_group_id  in (select customer_group_id from customer_group_detail_master where  customer_code  in (select mlo_code  from mlo_master  where  mlo_short_name=MLO))),MLO) as mloGroupName   from VW_SALES_RPT_CONSOLIDATED where rownum < 200000 ";

	public final static String getSalesReportNew = "select  VESSEL,  VW_SALES_RPT_NEW_FEEDER.VOYAGE_ID as Voyage, SECTOR, (select v.sector_id from voyage v where v.voyage_id = VW_SALES_RPT_NEW_FEEDER.VOYAGE_ID) as sector_code, TO_CHAR(to_date(SAILING_DT,'dd-mon-yyyy') ,'dd mon YYYY') as SailingDate, "
			+ " MLO as CUSTOMER, STACK, VW_SALES_RPT_NEW_FEEDER.pol, POL_ISO_CODE , pod,  POD_ISO_CODE , fpod, fpod_iso_code ,(case when POD_ISO_CODE = fpod_iso_code then 'N' else 'Y' end) as TS, "
			+ " TO_CHAR(to_date(SAILING_DT,'dd-mon-yyyy') ,'Mon-yyyy') as month, SLOP_CODE as SLOT,SUBSLOT, m20,m40, m45, d20, d40,d45,  r20,r40, oog20, oog40, RI20,RI40, mh40,dh40,rh40, di20,"
			+ " di40,mi20,mi40, FLEXI_20,FLEXI_40,IMCO_20 as IMCO51_20,IMCO_40 as IMCO51_40,SLOT_LOSS as slotLoss, TOT_20S,  TOT_40S,  total_teus as TOTALTEUS, TOTAL_MTYS, TOTAL_DRY ,TOTAL_RFS, "
			+ " TOTAL_OOG,  TOTAL_IMCO , weight,week as WEEK,remarks,INCHARGE,INVOICE_TO,case when null_or_empty(shipment) then 'FI/FO' else shipment end as SHIPMENT, SPECIAL,billing_terms,WO_NO,VESSEL_OPTR, ACTIVITY_NAME,MLO_CATEGORY ,VW_SALES_RPT_NEW_FEEDER.bl_no,"
			+ " hub as Service_Hub,TO_CHAR(to_date(APPROVED_DT,'dd-mon-yyyy') ,'dd mon YYYY') as ApprovedDate,TOTAL_LADEN, total_mtys_moves_20 mtys_moves_20, total_mtys_moves_40 mtys_moves_40, "
			+ " total_laden_moves_20 laden_moves_20, total_laden_moves_40 laden_moves_40, total_moves,GET_VOYAGE_MKTG(VW_SALES_RPT_NEW_FEEDER.VOYAGE_ID) Flag,"
			+ " coalesce((select customer_group_name from customer_group_master  where customer_group_id  in (select customer_group_id from customer_group_detail_master where  customer_code "
			+ " in (select mlo_code  from mlo_master  where  mlo_short_name=MLO))),MLO) as mloGroupName, vp.leg_dec as bound from VW_SALES_RPT_NEW_FEEDER "
			+ " left join (select loading_no,bl_no from bill_of_lading_hdr) bolh on bolh.bl_no=VW_SALES_RPT_NEW_FEEDER.bl_no "
			+ " left join (select loading_id,voyage_id, port_sequence::int,pol from loading_summary) ls on ls.loading_id=bolh.loading_no "
			+ " left join voyage_port vp on vp.voyage_id=ls.voyage_id and vp.port_sequence=ls.port_sequence and vp.from_port_id=ls.pol where 1=1 ";

	public final static String getSalesReportOld = "select  VESSEL,  VOYAGE_ID as Voyage, SECTOR, " + " TO_CHAR(to_date(SAILING_DT,'dd-mon-yyyy') ,'dd mon YYYY') SailingDate,  MLO as CUSTOMER, STACK, "
			+ "  pol, POL_ISO_CODE, pod,  POD_ISO_CODE, fpod,fpod_iso_code ,(case when POD_ISO_CODE = fpod_iso_code then 'N' else 'Y' end) as TS, TO_CHAR(to_date(SAILING_DT,'dd-mon-yyyy') ,'Mon-yyyy') as month, SLOP_CODE as SLOT,SUBSLOT, m20,m40, m45, d20, d40,d45, "
			+ " r20,r40,  oog20, oog40, RI20,RI40, mh40,dh40,rh40, di20,di40,mi20,mi40, " + " FLEXI_20,FLEXI_40,IMCO_20 as IMCO51_20,IMCO_40 as IMCO51_40,SLOT_LOSS, TOT_20S, "
			+ " TOT_40S, " + " total_teus,TOTAL_DRY , TOTAL_RFS , " + " TOTAL_MTYS,TOTAL_OOG, " + " TOTAL_IMCO , "
			+ " weight,week as WEEK,remarks,INCHARGE,INVOICE_TO,case when null_or_empty(shipment) then 'FI/FO' else shipment end as SHIPMENT," + " SPECIAL,WO_NO,VESSEL_OPTR, "
			+ " ACTIVITY_NAME,MLO_CATEGORY,coalesce((select customer_group_name from customer_group_master  where customer_group_id  in (select customer_group_id from customer_group_detail_master where  customer_code  in (select mlo_code  from mlo_master  where  mlo_short_name=MLO))),MLO) as mloGroupName   from VW_SALES_RPT_OLD_FEEDER where 1=1 ";

	// public final static String getSalesReport1="select voyage_id, pol, pod,
	// mlo, d20, d40, m20, m40 from loading_summary where rownum < 100 ";

}
