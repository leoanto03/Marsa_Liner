package com.feedertech.commercial.vesselcharteringdetail;

public class VesselcharteringdetailQueryUtil {

	public static final String addhdr = "Insert into Vessel_chartering_Det_header(vessel_code) values(?)";
	public static final String GETVESSELCHARTERINGLIST = "select vessel_code as vesselCode from  Vessel_chartering_Det_header";
	public static final String EDIT = "select vessel_code as vesselCode ,chartertype as charterty, to_char(from_date, 'dd/mm/yyyy') as fromdate, to_char(to_date, 'dd/mm/yyyy' )as todate  from Vessel_chartering_Det_Detail where vessel_code= ?";
	public static final String UPDATE = "update  Vessel_chartering_Det_Detail set from_date= to_timestamp(?,'dd/mm/yyyy'), to_date=to_timestamp(?,'dd/mm/yyyy'), chartertype= ? where vessel_code= ?";
	public static String adddetils = "Insert into Vessel_chartering_Det_Detail(vessel_code,from_date,to_date, chartertype) values(?, to_timestamp(?,'dd/mm/yyyy'),to_timestamp(?,'dd/mm/yyyy'),?)";
	public static String deletel = "delete from Vessel_chartering_Det_Detail where vessel_code= ? ";
	public static String deletedr = "delete from Vessel_chartering_Det_header where vessel_code= ? ";
   
}