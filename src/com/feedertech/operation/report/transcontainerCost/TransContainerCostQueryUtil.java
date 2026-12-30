package com.feedertech.operation.report.transcontainerCost;

public class TransContainerCostQueryUtil {

	public static String GET_VESSEL = "select * from vessel_master order by vessel_name";

	public final static String GET_PORT_CODE = "select port_code  from port_master where port_iso_code=?";

	public static String GET_VOYAGE = "select * from voyage where vessel_id=? order by voyage_id";

	public static String GET_PORT = "select port_sequence||'-'||from_port_id as portdetails ,port_sequence||'-'||port_iso_code portisocode from voyage_port ,port_master where port_master.port_code=voyage_port.from_port_id and voyage_id=? order by port_sequence ";

	public static String GET_PORT_ISOCODE = "select distinct port_iso_code portisocode from port_master  where port_status='Y'  order by port_iso_code";
	
	public final static String INSERT_CONTAINER_DATA = "INSERT INTO TRANS_CONTAINER_COST "
			+ "  ( ROTATION,    VOYAGE,    POL,    POD,    FPOD,    POL_SEQ,    CUSTOMER, "
			+ "    STACK_TYPE,    SLOT,    ACCOUNT,    CURRENCY,    RENOMINATION, "
			+ "    ITT,    REMARKS,    CONTAINER_NO,    STORAGE_CHARGES,    DELETION_CHARGES, "
			+ "    OTHER_CHARGES,    TOTAL_bc,TOTAL_tc,ex_rate,created_by,created_date " + ",invoice_no,loading_id  ) VALUES " + "  ( " + "    ?,?,?,?,?,?,?, "
			+ "    ?,?,?,?,?, " + "    ?,?,?,?,?,?,?,?,?,?,now() " + "     " + ",? ,? )";

	public final static String DELETE_CONTAINER_DATA = "DELETE FROM TRANS_CONTAINER_COST  WHERE VOYAGE =? and POL=? and POD=? and FPOD=? and POL_SEQ=? and CUSTOMER=? and ( STACK_TYPE=? or STACK_TYPE is null )and SLOT=? and CONTAINER_NO=? and ACCOUNT=? and loading_id=?";

	public final static String UPDATE_CONTAINER_DATA = "UPDATE  TRANS_CONTAINER_COST set approved_by=?,approved_date=now()  WHERE VOYAGE =? and POL=? and POD=? and FPOD=? and POL_SEQ=? and CUSTOMER=? and ( STACK_TYPE=? or STACK_TYPE is null )and SLOT=? and CONTAINER_NO=? and ACCOUNT=? ";

	public final static String GET_CONTAINER_DATA = /*
													 * "select distinct VESSEL_ID,VOYAGE_NO,SLOT_MSG_DTL.POL,SLOT_MSG_DTL.POD,SLOT_MSG_DTL.FPOD,SLOT_MSG_DTL.POL_SEQ,SLOT_MSG_DTL.SLOT,SLOT_MASTER.MLO_SHORT_NAME SLOT_SHORT_NAME,SLOT_MSG_DTL.MLO_CODE, "
													 * +
													 * " MLO_MASTER.MLO_SHORT_NAME MLO_SHORT_NAME,SLOT_MSG_DTL.STACK_TYPE,SLOT_MSG_DTL.CONTAINER_NO,"
													 * +
													 * " cost.ACCOUNT, cost.currency   ,cost.renomination, cost.itt   ,cost.ex_rate,"
													 * +
													 * "cost.remarks  ,cost.STORAGE_CHARGES ,cost.approved_by  ,cost.DELETION_CHARGES,cost.OTHER_CHARGES,cost.total_bc,cost.total_tc from SLOT_MSG_DTL"
													 * +
													 * " INNER JOIN SLOT_MSG_HDR on SLOT_MSG_DTL.SLOT_MSG_ID=SLOT_MSG_HDR.SLOT_MSG_ID "
													 * +
													 * " LEFT JOIN MLO_MASTER on MLO_MASTER.MLO_CODE=SLOT_MSG_DTL.MLO_CODE"
													 * +
													 * " LEFT JOIN MLO_MASTER SLOT_MASTER on SLOT_MSG_DTL.SLOT=SLOT_MASTER.MLO_CODE"
													 * +
													 * " LEFT JOIN TRANS_CONTAINER_COST cost on cost.VOYAGE=SLOT_MSG_HDR.VOYAGE_NO  and cost.pol=SLOT_MSG_DTL.POL and"
													 * +
													 * " cost.pod =SLOT_MSG_DTL.POD and ((cost.stack_type=SLOT_MSG_DTL.STACK_TYPE) or (cost.stack_type is null and SLOT_MSG_DTL.STACK_TYPE is null))"
													 * +
													 * " and cost.customer=SLOT_MSG_DTL.MLO_CODE and cost.slot =SLOT_MSG_DTL.slot  "
													 * +
													 * " and cost.POL_SEQ=SLOT_MSG_DTL.POL_SEQ and cost.CONTAINER_NO=SLOT_MSG_DTL.CONTAINER_NO "
													 * +
													 * " where SLOT_MSG_DTL.MLO_CODE IS NOT NULL and SLOT_MSG_HDR.VOYAGE_NO=? and "
													 * +
													 * "SLOT_MSG_DTL.pol=? and SLOT_MSG_DTL.fpod=?  and SLOT_MSG_DTL.pod=?  and SLOT_MSG_DTL.mlo_code=? and SLOT_MSG_DTL.pol_seq=?  and SLOT_MSG_DTL.SLOT='BA1000'"
													 * ;
													 */

	"SELECT * FROM (select distinct VESSEL_ID,VOYAGE_NO,SLOT_MSG_DTL.POL,SLOT_MSG_DTL.POD,SLOT_MSG_DTL.FPOD,SLOT_MSG_DTL.POL_SEQ,SLOT_MSG_DTL.SLOT,SLOT_MASTER.MLO_SHORT_NAME SLOT_SHORT_NAME,SLOT_MSG_DTL.MLO_CODE, "
			+ " MLO_MASTER.MLO_SHORT_NAME MLO_SHORT_NAME,SLOT_MSG_DTL.STACK_TYPE,SLOT_MSG_DTL.CONTAINER_NO,"
			+ " 'Customer' as ACCOUNT, cost.currency   ,cost.renomination, cost.itt   ,cost.ex_rate,cost.invoice_no,"
			+ "cost.remarks  ,cost.STORAGE_CHARGES ,cost.approved_by  ,cost.DELETION_CHARGES,cost.OTHER_CHARGES,cost.total_bc,cost.total_tc from SLOT_MSG_DTL"
			+ " INNER JOIN SLOT_MSG_HDR on SLOT_MSG_DTL.SLOT_MSG_ID=SLOT_MSG_HDR.SLOT_MSG_ID "
			+ " LEFT JOIN MLO_MASTER on MLO_MASTER.MLO_CODE=SLOT_MSG_DTL.MLO_CODE"
			+ " LEFT JOIN MLO_MASTER SLOT_MASTER on SLOT_MSG_DTL.SLOT=SLOT_MASTER.MLO_CODE"
			+ " LEFT JOIN TRANS_CONTAINER_COST cost on cost.VOYAGE=SLOT_MSG_HDR.VOYAGE_NO and cost.account='Customer' and cost.pol=SLOT_MSG_DTL.POL and"
			+ " cost.pod =SLOT_MSG_DTL.POD and coalesce(cost.stack_type,'')=coalesce(SLOT_MSG_DTL.STACK_TYPE,'')"
			+ " and cost.customer=SLOT_MSG_DTL.MLO_CODE and cost.slot =SLOT_MSG_DTL.slot  "
			+ " and cost.POL_SEQ=SLOT_MSG_DTL.POL_SEQ and cost.CONTAINER_NO=SLOT_MSG_DTL.CONTAINER_NO "
			+ " where SLOT_MSG_DTL.MLO_CODE IS NOT NULL and SLOT_MSG_HDR.VOYAGE_NO=? and "
			+ "SLOT_MSG_DTL.pol=? and SLOT_MSG_DTL.fpod=?  and SLOT_MSG_DTL.pod=?  and SLOT_MSG_DTL.mlo_code=? and SLOT_MSG_DTL.pol_seq=?  and SLOT_MSG_DTL.SLOT='BA1000'"
			+ " UNION all"
			+ " select distinct VESSEL_ID,VOYAGE_NO,SLOT_MSG_DTL.POL,SLOT_MSG_DTL.POD,SLOT_MSG_DTL.FPOD,SLOT_MSG_DTL.POL_SEQ,SLOT_MSG_DTL.SLOT,SLOT_MASTER.MLO_SHORT_NAME SLOT_SHORT_NAME,SLOT_MSG_DTL.MLO_CODE, "
			+ " MLO_MASTER.MLO_SHORT_NAME MLO_SHORT_NAME,SLOT_MSG_DTL.STACK_TYPE,SLOT_MSG_DTL.CONTAINER_NO,"
			+ " 'MARSALINER' as ACCOUNT, cost.currency   ,cost.renomination, cost.itt   ,cost.ex_rate,cost.invoice_no,"
			+ "cost.remarks  ,cost.STORAGE_CHARGES ,cost.approved_by  ,cost.DELETION_CHARGES,cost.OTHER_CHARGES,cost.total_bc,cost.total_tc from SLOT_MSG_DTL"
			+ " INNER JOIN SLOT_MSG_HDR on SLOT_MSG_DTL.SLOT_MSG_ID=SLOT_MSG_HDR.SLOT_MSG_ID "
			+ " LEFT JOIN MLO_MASTER on MLO_MASTER.MLO_CODE=SLOT_MSG_DTL.MLO_CODE"
			+ " LEFT JOIN MLO_MASTER SLOT_MASTER on SLOT_MSG_DTL.SLOT=SLOT_MASTER.MLO_CODE"
			+ " LEFT JOIN TRANS_CONTAINER_COST cost on cost.VOYAGE=SLOT_MSG_HDR.VOYAGE_NO and cost.account='MARSALINER' and cost.pol=SLOT_MSG_DTL.POL and"
			+ " cost.pod =SLOT_MSG_DTL.POD and coalesce(cost.stack_type,'')=coalesce(SLOT_MSG_DTL.STACK_TYPE,'')"
			+ " and cost.customer=SLOT_MSG_DTL.MLO_CODE and cost.slot =SLOT_MSG_DTL.slot  "
			+ " and cost.POL_SEQ=SLOT_MSG_DTL.POL_SEQ and cost.CONTAINER_NO=SLOT_MSG_DTL.CONTAINER_NO "
			+ " where SLOT_MSG_DTL.MLO_CODE IS NOT NULL and SLOT_MSG_HDR.VOYAGE_NO=? and "
			+ "SLOT_MSG_DTL.pol=? and SLOT_MSG_DTL.fpod=?  and SLOT_MSG_DTL.pod=?  and SLOT_MSG_DTL.mlo_code=? and SLOT_MSG_DTL.pol_seq=?  and SLOT_MSG_DTL.SLOT='BA1000') a where CONTAINER_NO is not null ";

	public static String GET_LOADING_DATA = "select distinct LOADING_SUMMARY.LOADING_ID,m.mlo_short_name,BOOKING_REQUEST_DETAIL.POLSEQ, BOOKING_REQUEST_DETAIL.EX_VOYAGE exvoyage, "
			+ " BOOKING_REQUEST_DETAIL.mlo,BOOKING_REQUEST_HEADER.VOYAGE_NO assignvoyage,BOOKING_REQUEST_HEADER.VOYAGE_NO actual_voyage, "
			+ "			CASE WHEN  TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT ='1' THEN "
			+ "			 TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.FPOD WHEN  TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT ='2' THEN "
			+ "			 TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.FPOD "
			+ "			 WHEN TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT ='3'  THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| "
			+ "			 TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT3 ||'-'||   TRANSHIPMENT_REQUEST_DETAIL.FPOD "
			+ "			 WHEN TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENTSELECT ='4'  THEN TRANSHIPMENT_REQUEST_DETAIL.POL ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT1 ||'-'|| "
			+ "			 TRANSHIPMENT_REQUEST_DETAIL.POT2  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT3  ||'-'|| TRANSHIPMENT_REQUEST_DETAIL.POT4 ||'-'||   TRANSHIPMENT_REQUEST_DETAIL.FPOD "
			+ "			 END  Rotation,BOOKING_REQUEST_DETAIL.pol poliso,BOOKING_REQUEST_DETAIL.pod podIso,BOOKING_REQUEST_DETAIL.fpod,BOOKING_REQUEST_DETAIL.pol  "
			+ "			 from BOOKING_REQUEST_DETAIL "
			+ "			 INNER JOIN  BOOKING_REQUEST_HEADER on BOOKING_REQUEST_DETAIL.BOOK_REQ_ID=BOOKING_REQUEST_HEADER.BOOK_REQ_ID "
			+"            INNER JOIN LOADING_SUMMARY ON LOADING_SUMMARY.BOOK_DTL_ID=BOOKING_REQUEST_DETAIL.BOOK_DTL_ID  "
			+ "			 INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on (TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID "
			+ "			  or  TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID=BOOKING_REQUEST_DETAIL.BOOK_DTL_ID) "
			+ "			 INNER JOIN TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID "

			+ "			 INNER JOIN  mlo_master m on BOOKING_REQUEST_DETAIL.mlo=m.mlo_code ";

}
