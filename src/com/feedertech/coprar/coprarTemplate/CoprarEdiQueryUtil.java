package com.feedertech.coprar.coprarTemplate;

public class CoprarEdiQueryUtil {

	public static String GET_VOYAGE_LIST="select  voyage_id as id,voyage_id as text from voyage order by voyage_id ";
	
	public static String GET_POL_LIST="select port_sequence as portsequence,port_sequence || '-' || from_port_id as pol,from_port_id as id, port_sequence || '-' ||  from_port_id as text from voyage_port  where voyage_id =?";

	public static String GET_POd_LIST="select port_sequence as portsequence,port_sequence || '-' || from_port_id as pol,from_port_id as id, port_sequence || '-' ||  from_port_id as text from voyage_port where voyage_id =?";

	public static String GET_HDR_LIST="  select  voyage_id as  voyage,vessel_id as vesselname,pol as pol,port_sequence as portsequence,vessel_optr as vesseloptrcode,vessel_imo as vesselimonumber," + 
			"  sector_id as sector,eta as estarrival, etd as estdeparture from edi_loading_hdr(?,?,?)";

	public static String GET_DTL_LIST="select container_no as containerno,container_type as conttype,IE as ie,contr_type as containertype,bookingno as bookingnumber,movementtype as movementtype," + 
			"discharge as discharge,delivery as delivery,weight as weight,stowage as stowage,shipment_term as shipmentterms,curr_rotation  as loadrotno,vessel_optr as vesseloptrcode from edi_loading_dtl(?,?,?,?)";

	public static String GET_DIS_HDR_LIST="select voyage_id as  voyage, vessel_id as vesselname, pod as pod,pod_seq as portsequence, vessel_optr as vesseloptrcode, vessel_imo as vesselimonumber, sector_id as sector,eta as estarrival, etd as estdeparture from edi_discharge_hdr(?,?,?) ";

	public static String GET_DIS_DTL_LIST=" select container_no as containerno, container_type as conttype, ie as ie, contr_type as containertype, bookingno as bookingnumber,movementtype as movementtype, place_loading as discharge , loading as delivery, weight as weight,stowage as stowage,shipment_term as shipmentterms,disch_rotation as disrotno,vessel_optr as vesseloptrcode  from edi_discharge_dtl(?,?,?,?)";
	
}
