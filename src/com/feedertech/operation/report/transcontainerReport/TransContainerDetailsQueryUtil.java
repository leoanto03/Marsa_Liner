package com.feedertech.operation.report.transcontainerReport;

public class TransContainerDetailsQueryUtil {

	public static String GET_VESSEL = "select * from vessel_master order by vessel_name";

	public static String GET_VOYAGE = "select * from voyage where vessel_id=? order by voyage_id";

	public static String GET_PORT = "select port_sequence||'-'||from_port_id as portdetails ,port_sequence||'-'||port_iso_code portisocode from voyage_port ,port_master where port_master.port_code=voyage_port.from_port_id and voyage_id=? ";
	
	public static String GET_PORT_MAS="select port_code  from port_master";

	
	public static String GET_LOADING_DATA =  "select m.mlo_short_name,to_char(vdh.vessel_sailed, 'dd/mm/yyyy hh24:mi') vessel_sailed,to_char(SAILING_DT, 'dd/mm/yyyy hh24:mi') SAILING_DT,BOOKING_REQUEST_DETAIL.POLSEQ, BOOKING_REQUEST_DETAIL.EX_VOYAGE exvoyage,BOOKING_REQUEST_DETAIL.mlo,BOOKING_REQUEST_HEADER.VOYAGE_NO assignvoyage,TRANSHIPMENT_REQUEST_HEADER.VOYAGE_NO actual_voyage, "
			+ "(to_date(to_char(coalesce(SAILING_DT,now()), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as delay_date,CASE WHEN "
			+ "TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT like '1%' THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.FPOD WHEN  TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT like '2%' THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.FPOD WHEN TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT like '3%'  THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'||  TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT3 ||'-'||   TRANSHIPMENT_REQUEST_DETAIL.FPOD  WHEN TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT like '4%'  THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT3  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT4 ||'-'||   TRANSHIPMENT_REQUEST_DETAIL.FPOD END  Rotation,BOOKING_REQUEST_DETAIL.pol poliso,BOOKING_REQUEST_DETAIL.pod podIso,BOOKING_REQUEST_DETAIL.fpod fpodiso  from BOOKING_REQUEST_DETAIL INNER JOIN  BOOKING_REQUEST_HEADER on BOOKING_REQUEST_DETAIL.BOOK_REQ_ID=BOOKING_REQUEST_HEADER.BOOK_REQ_ID  INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on (TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID  or  TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID=BOOKING_REQUEST_DETAIL.BOOK_DTL_ID)   INNER JOIN TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID LEFT JOIN loading_summary  ON loading_summary.BOOK_DTL_ID = BOOKING_REQUEST_DETAIL.BOOK_DTL_ID LEFT JOIN VESSEL_DEPARTURE_HDR vdh on vdh.voyage_no=BOOKING_REQUEST_HEADER.voyage_no and vdh.port_id=BOOKING_REQUEST_DETAIL.POL LEFT join mlo_master m on m.mlo_code=BOOKING_REQUEST_DETAIL.mlo  where (FLAG12 =0 or FLAG23 =0 or FLAG34=0 or FLAG4F=0) and (BOOKING_REQUEST_DETAIL.shipment not like 'CY/FO' or BOOKING_REQUEST_DETAIL.shipment is null)";;

	public static String GET_TRACE_LOADING_DATA = "select m.mlo_short_name,to_char(coalesce(vdh.vessel_sailed,''), 'dd/mm/yyyy hh24:mi') vessel_sailed,to_char(coalesce(SAILING_DT,''), 'dd/mm/yyyy hh24:mi') SAILING_DT,BOOKING_REQUEST_DETAIL.POLSEQ, BOOKING_REQUEST_DETAIL.EX_VOYAGE exvoyage,BOOKING_REQUEST_DETAIL.mlo,BOOKING_REQUEST_HEADER.VOYAGE_NO assignvoyage,TRANSHIPMENT_REQUEST_HEADER.VOYAGE_NO actual_voyage, "
			+ " (to_date(to_char(to_date(coalesce(SAILING_DT,SYSDATE), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(to_date(vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as delay_date,CASE WHEN  TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT =1 THEN"
			+ " TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.FPOD WHEN  TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT =2 THEN"
			+ " TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.FPOD"
			+ " WHEN TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT =3  THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| "
			+ " TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT3 ||'-'||   TRANSHIPMENT_REQUEST_DETAIL.FPOD "
			+ " WHEN TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT =4  THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'||"
			+ " TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT3  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT4 ||'-'||   TRANSHIPMENT_REQUEST_DETAIL.FPOD"
			+ " END  Rotation,BOOKING_REQUEST_DETAIL.pol poliso,BOOKING_REQUEST_DETAIL.pod podIso,BOOKING_REQUEST_DETAIL.fpod fpodiso "
			+ " from BOOKING_REQUEST_DETAIL"
			+ " INNER JOIN  BOOKING_REQUEST_HEADER on BOOKING_REQUEST_DETAIL.BOOK_REQ_ID=BOOKING_REQUEST_HEADER.BOOK_REQ_ID "
			+ " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on (TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID"
			+ "  or  TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID=BOOKING_REQUEST_DETAIL.BOOK_DTL_ID)  "
			+ " INNER JOIN TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID"
			+ " LEFT JOIN loading_summary  ON loading_summary.BOOK_DTL_ID = BOOKING_REQUEST_DETAIL.BOOK_DTL_ID"
			+ " LEFT JOIN VESSEL_DEPARTURE_HDR vdh on vdh.voyage_no=BOOKING_REQUEST_HEADER.voyage_no and vdh.port_id=BOOKING_REQUEST_DETAIL.POL"
			+ " LEFT join mlo_master m on m.mlo_code=BOOKING_REQUEST_DETAIL.mlo  where FLAG12>0   and (BOOKING_REQUEST_DETAIL.shipment not like 'CY/FO' or BOOKING_REQUEST_DETAIL.shipment is null) ";

	public final static String GET_CONTAINER_DATA = "select SLOT_MSG_DTL.CONTAINER_NO,SLOT_MSG_DTL.SLOT_SIZE,SLOT_MSG_DTL.POL,SLOT_MSG_DTL.POD,SLOT_MSG_DTL.STACK_TYPE,SLOT_MSG_DTL.Mlo_code"
			+ " from SLOT_MSG_DTL"
			+ " where   slot_msg_id in(select slot_msg_id from  SLOT_MSG_HDR"
			+ " where  voyage_no=?) and SLOT_MSG_DTL.pol=? and SLOT_MSG_DTL.pod=? and SLOT_MSG_DTL.fpod=? and SLOT_MSG_DTL.mlo_code=? and SLOT_MSG_DTL.pol_seq=?";
	
	public final static String GET_TRANS_VOLUMN_REPORT="select   rotation,vessel, voyage, origin_port,get_port_iso(origin_port) origin_port_iso_code,sector,  to_date(to_char(sailing_dt,'DD-MON-YYYY'),'DD-MON-YYYY') sailing_dt, pol, pod, get_port_iso(pol) polIsoCode,get_port_iso(pod) podIsoCode,fpod, to_date(to_char(sailing_dt,'MON-YYYY'),'MON-YYYY')  sailingmonth, "
			+ "            simcompanyname(customer) customer, simcompanyname(slot) slot, simcompanyname(subslot) subslot, coalesce(m20,0) AS m20, "
			+ "            coalesce(m40,0) AS m40, coalesce(m45,0) AS m45, coalesce(d20,0) AS d20, coalesce(d40,0) AS d40, "
			+ "            coalesce(d45,0) AS d45, coalesce(r20,0) AS r20,coalesce(r40,0) AS r40, coalesce(oog20,0) AS oog20, "
			+ "            coalesce(oog40,0) AS oog40,   coalesce(ri20,0) AS ri20,    coalesce(ri40,0) AS ri40,    coalesce(mh40,0) AS mh40, "
			+ "            coalesce(dh40,0) AS dh40,    coalesce(rh40,0) AS rh40,   coalesce(di20,0) AS di20, coalesce(di40,0) AS di40,   coalesce(mi20,0) AS mi20, "
			+ "            coalesce(mi40,0) AS mi40,  coalesce(flexi_20,0) AS flexi_20, coalesce(flexi_40,0) AS flexi_40, coalesce(imco_20,0) AS imco_20, "
			+ "            coalesce(imco_40,0) AS imco_40,  coalesce(slot_loss,0) AS slot_loss,no_of_teus, tot_20s, tot_40s, "
			+ "            total_dry, total_rfs,total_mtys, total_oog,total_imco, coalesce(total_weight,0) AS total_weight, "
			+ "            coalesce(remarks,'') remarks, coalesce(incharge,'') incharge,coalesce(invoice_to,'') invoice_to, coalesce(shipment,'') shipment, "
			+ "            coalesce(special,'') special, stack, wo_no,billing_terms,exvoyage from VW_TS_VOLUMN_REPORT where exvoyage is not  null";

}
