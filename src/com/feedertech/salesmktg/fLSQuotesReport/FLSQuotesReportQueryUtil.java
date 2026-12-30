package com.feedertech.salesmktg.fLSQuotesReport;

public class FLSQuotesReportQueryUtil {

	public static String loadings = "select * from ( select CAST(sum(CASE con WHEN  11 THEN r ELSE 0 END) AS DECIMAL(10,2)) As D20rate ,CAST(SUM(CASE con WHEN  11 THEN q ELSE 0 END) AS DECIMAL(10,2)) As D20q,mlo,CAST(Avg(CASE con WHEN  11 THEN r ELSE 0 END) AS DECIMAL(10,2)) D20Avg,count(*),sum(teus) totalteus from "
			+ " (select  m. container_id con, m.rate r,m.QTY q,m.invoice_no, l.pol,l.pod,l.fpod, simcompanyname(l.mlo) mlo, SIMCOMPANYNAME(l.SLOT_CODE), "
			+ " QUOTATION_NO, sd.INVOICE_NO s, b.bl_no,loading_no,VOYAGE_id,sh.TOTAL,sh.QUOTATION_NO,loading_id,l.no_of_teus teus	"
			+ " from loading_summary l, bill_of_lading_hdr b,SINGLEINVOICE_BL_DTL sd,invoice_con_dtl m, "
			+ " SINGLEINVOICE_HDR sh where loading_id=loading_no and b.bl_no = sd.bl_no "
			+ " and sd.INVOICE_NO = sh.INVOICE_NO	and sd.INVOICE_NO = m.INVOICE_NO	and  l.pol = ? and l.pod = ?  and sailing_dt >= TO_DATE(?,'dd/mm/yyyy') and sailing_dt <= TO_DATE(?,'dd/mm/yyyy' ) and m. container_id=11 )A group by mlo order by D20rate desc ) where rownum<=10";

	public static String TotalLoad = "select CAST(sum(CASE con WHEN  11 THEN r ELSE 0 END) AS DECIMAL(10,2)),count(*),CAST(Avg(CASE con WHEN  11 THEN r ELSE 0 END) AS DECIMAL(10,2)) totalavg from  "
			+ " (select  m. container_id con, m.rate r,m.QTY q,m.invoice_no, l.pol,l.pod,l.fpod, simcompanyname(l.mlo) mlo, SIMCOMPANYNAME(l.SLOT_CODE), "
			+ "  QUOTATION_NO, sd.INVOICE_NO s, b.bl_no,loading_no,VOYAGE_id,sh.TOTAL,sh.QUOTATION_NO,loading_id"
			+ "  from loading_summary l, bill_of_lading_hdr b,SINGLEINVOICE_BL_DTL sd,invoice_con_dtl m,"
			+ "  SINGLEINVOICE_HDR sh where loading_id=loading_no and b.bl_no = sd.bl_no "
			+ "  and sd.INVOICE_NO = sh.INVOICE_NO	and sd.INVOICE_NO = m.INVOICE_NO	and  l.pol = ? and l.pod = ?  and sailing_dt >= TO_DATE(?,'dd/mm/yyyy') and sailing_dt <= TO_DATE(?,'dd/mm/yyyy' ) and m. container_id=11)A ";

}
