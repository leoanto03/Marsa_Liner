package com.feedertech.master.agency;

public class PortAndAgencyQueryUtil {

	public final static String GETPORTANDAGENCYLIST = "select simvesselname(vessel_code) vessel_name,vessel_code,port_code as portName,sl_no,port_dues,agency_charges from vessel_port_relationship order by sl_no desc";

	public final static String UPDATE_PORT_AGENCY = "update vessel_port_relationship set VESSEL_CODE=?,PORT_CODE=?,port_dues = ?, agency_charges = ? , MODIFIED_BY = ? where sl_no = ?";

	public final static String EDITPORTANDAGENCY = "select simvesselname(vessel_code) vesselName,vessel_code vesselCode,port_code portName,sl_no slNo,"
			+ "port_dues portDues,agency_charges agencyCharges from vessel_port_relationship where sl_no = ";

	public final static String GET_VESSEL = "SELECT VESSEL_CODE as id ,VESSEL_NAME as text,VESSEL_CODE as vesselCode FROM VESSEL_MASTER order by VESSEL_NAME asc";

	public final static String GET_PORT = "select distinct port_code as id, port_code as text from voyage_port,port_master where from_port_id = port_code order by port_code asc ";

	public final static String INSERT_PORT_AGENCY = "INSERT INTO VESSEL_PORT_RELATIONSHIP (VESSEL_CODE,PORT_CODE,PORT_DUES, AGENCY_CHARGES, SL_NO,VESSEL_CAPACITY, CREATED_BY, CREATED_DT, MODIFIED_BY, MODIFIED_DT) VALUES (?,?,?,?,?,null,?,NOW(), null,null)";

	public final static String PORT_AGENCY_SL_NO = "select coalesce(max(sl_no)+1,1) as maxval from VESSEL_PORT_RELATIONSHIP";

	public final static String DELPORT = "delete from vessel_port_relationship where sl_no=?";

}
