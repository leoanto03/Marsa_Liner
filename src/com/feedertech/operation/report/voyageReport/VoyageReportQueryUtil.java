package com.feedertech.operation.report.voyageReport;

public class VoyageReportQueryUtil {

	public static String GET_LAST_WEEK_DATA = "SELECT * FROM " + " ( " + " with L AS " + "( " + " select POL, POD, LOADING_DT,to_char(LOADING_DT + 2, 'IW') Wk , M20 + M40 + M45 + D20 + D40+ D45 + R20 + R40 + OOG20 + OOG40 + RI20 + RI40 moves " + "  from LOADING_SUMMARY LS, VOYAGE V        " + " where LS.Voyage_id = V.Voyage_id " + "       and sector_id = 'NISC' " +

	"    and LOADING_DT between to_date('30-09-2014', 'dd-mm-yyyy')-35 and   to_date('30-09-2014', 'dd-mm-yyyy')  " + ")," + "T1 as" + "(" + " select POL port, Wk, moves,LOADING_DT from L " + " union all " + " select POD port, Wk, moves,LOADING_DT from L " + " ) " + " select port, Wk as week, sum(moves) moves,max(LOADING_DT)  as loaddate from T1 group by port, Wk  order by port" + " ) where  port=? ";

	public static String GET_SECTOR_PORT = "select distinct port_id as port from SECTOR_PORT where sector_id = 'NISC'";
}
