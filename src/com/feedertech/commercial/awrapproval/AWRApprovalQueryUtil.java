package com.feedertech.commercial.awrapproval;

public class AWRApprovalQueryUtil {

	public static final String GET_HM_APPROVAL_LIST = "SELECT im.INSURANCE_MASTER_ID insuranceMasterId ,v.vessel_name vesselName,im.vessel_code, INSURANCE_TYPE_ID insuranceTypeId, BROKER_CODE brokerCode, INSURER_CODE insurerCode,"  
			+"TO_CHAR(awr.FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(awr.TO_DATE,'dd/mm/yyyy') as TO_DATE , ALLOCATION_TYPE_CODE as allocType," 
			+"COUNT, PORT_ROTATION as rotation, PREMIUM  as premiumValue, REMARKS_WITH_CALC as remarks, PORT as PORT FROM INSURANCE_TYPE_AWR awr "
			+" join INSURANCE_MASTER im on im.INSURANCE_MASTER_ID=awr.INSURANCE_MASTER_ID "
			+" join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ?";
	
	public static final String GET_PORT_VOYAGE = "select v.vessel_code as vesselCode,vo.voyage_id as voyageId,vp.port_sequence as portsequence,vp.from_port_id as pol, vp.to_port_id as pod,to_char(vah.vessel_arrived_harbour,'DD-MM-YYYY') as stdate,to_char(vdr.bosp_dt,'DD-MM-YYYY') as endate "
			+" from vessel_master v "
			+" inner join voyage vo on v.vessel_code = vo.vessel_id" 
			+" inner join voyage_port vp on vo.voyage_id = vp.voyage_id "
			+" inner join vessel_arrival_hdr vah on vah.voyage_id = vo.voyage_id and vah.to_port = vp.from_port_id and vp.port_sequence::bigint = vah.port_sequence::bigint "
			+" inner join vessel_departure_hdr vdr on vdr.voyage_no = vo.voyage_id and vdr.port_id = vp.from_port_id and vp.port_sequence::bigint = vdr.port_sequence::bigint "
			+" where lower(v.vessel_name) = lower(?) and to_char(vo.sch_start_date,'YYYY') = ?  and vo.voyage_id =?";
	
	public static final String GET_PORT_ROTATION = "select v.vessel_code as vesselCode,vo.voyage_id as voyageId,vp.port_sequence as portsequence,vp.from_port_id as pol, vp.to_port_id as pod,to_char(vah.vessel_arrived_harbour,'DD-MM-YYYY') as stdate,to_char(vdr.bosp_dt,'DD-MM-YYYY') as endate "
			+" from vessel_master v "
			+" inner join voyage vo on v.vessel_code = vo.vessel_id" 
			+" inner join voyage_port vp on vo.voyage_id = vp.voyage_id "
			+" inner join vessel_arrival_hdr vah on vah.voyage_id = vo.voyage_id and vah.to_port = vp.from_port_id and vp.port_sequence::bigint = vah.port_sequence::bigint "
			+" inner join vessel_departure_hdr vdr on vdr.voyage_no = vo.voyage_id and vdr.port_id = vp.from_port_id and vp.port_sequence::bigint = vdr.port_sequence::bigint "
			+" where vo.voyage_id =?";
	
	public static final String SAVE_HM_APPROVAL_HEADER_DETAIL = "INSERT INTO hm_approval_hdr(for_year, from_date, to_date, created_by,created_dt) VALUES (?, ?, ?, ?,now()) returning hm_id";

	public static final String SAVE_HM_APPROVAL_IV_DETAIL = "INSERT INTO hm_approval_dtl(hm_id, insurance_type, quarter, invoice_no, due_date, cal_amount,actual_amount, remarks) VALUES (?, ?, ?, ?, to_date(?,'dd/mm/yyyy'), ?,?, ?)";

	public static final String SAVE_HM_APPROVAL_WAR_RISK_DETAIL = "INSERT INTO hm_approval_dtl(hm_id, insurance_type, quarter, invoice_no, due_date, cal_amount,actual_amount, remarks) VALUES (?, ?, ?, ?, to_date(?,'dd/mm/yyyy'), ?,?, ?)";

	public static final String SAVE_HM_APPROVAL_INSURANCE_ID = "INSERT INTO hm_approval_map(hm_id, insurance_master_id) VALUES (?, ?)";
	
	public static final String  GET_INSURANCE_DATA="select broker_name,port,case when allocation_type_code ='PD' then 'Per Day' when allocation_type_code ='PM' then 'Per Month' "
			+ "when allocation_type_code ='PV' then 'Per Voyage' when allocation_type_code ='PR' then 'Per Rotation' when allocation_type_code ='PY' then 'Per Year end period,REMARKS_WITH_CALC, insurance_type_id as insTypeID, vessel_code as vessel, premium as premium "
			+ "from INSURANCE_TYPE_AWR  awr join insurance_broker_master on insurance_broker_master.broker_code=awr.broker_code "
			+ " join INSURANCE_MASTER im on im.INSURANCE_MASTER_ID=awr.INSURANCE_MASTER_ID and im.for_year =?";

}
