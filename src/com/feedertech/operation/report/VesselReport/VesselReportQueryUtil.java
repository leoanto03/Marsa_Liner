package com.feedertech.operation.report.VesselReport;

public class VesselReportQueryUtil {

/*	public static String list= "SELECT voyage_id, vessel, vessel_master_name,to_port, to_char(vessel_arrived_harbour,'dd/mm/yyyy ') as vessel_arrived_harbour, "
+ "			        to_char(vessel_pilot_station,'dd/mm/yyyy hh24:mi') as vessel_pilot_station, to_char(anchored,'dd/mm/yyyy') as anchored,"
+ "                 to_char(anchored ,'dd/mm/yyyy hh24:mi') as anchored,"
+ "			        to_char(pilot_on_board,'dd/mm/yyyy hh24:mi') as pilot_on_board,to_char(berthed,'dd/mm/yyyy hh24:mi') as berthed, berth_no, "
+ "			        no_of_tugs, draff_fwd, draff_aft, "
+ "			        to_char(etd,'dd/mm/yyyy hh24:mi')as etd, sailing_delay_hrs, sailing_delay_min, sailing_delay_sec, "
+ "			        vessel_related_delay_hrs, vessel_related_delay_min, vessel_related_delay_sec, "
+ "			        port_sequence, tdr_remarks, portcall_remarks, comments, created_by, "
+ "			        created_date, tug_berthing_hrs, to_char(anchored_away,'dd/mm/yyyy hh24:mi') as anchored_away, tug_1_hour, tug_1_min, "
+ "			        tug_2_hour, tug_2_min, tug_3_hour, tug_3_min, tug_4_hour, tug_4_min, "
+ "			        to_char(pilot_away,'dd/mm/yyyy hh24:mi') as pilot_away "
+ "			        FROM vessel_arrival_hdr where 1=1";

	*/
	
	public static String list="with loads as ( "
			+ "select voyage_id,pol,port_sequence,sum(  M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20) T20, "
			+ "SUM(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40) T40 from loading_summary "
			+ "group by voyage_id,pol,port_sequence order by voyage_id,port_sequence,pol ), "
			+ "discharge as ( "
			+ "select voyage_id,pod,pod_seq  ,sum(  M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20) T20, "
			+ "SUM(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40) T40 from loading_summary "
			+ " group by voyage_id,pod,pod_seq order by voyage_id,pod_seq,pod ) "
			+ "SELECT vah.voyage_id, vessel, vessel_master_name,to_port, to_char(vessel_arrived_harbour,'dd/mm/yyyy ') as vessel_arrived_harbour, "
			+ "to_char(vessel_pilot_station,'dd/mm/yyyy hh24:mi') as vessel_pilot_station, to_char(anchored,'dd/mm/yyyy') as anchored, "
			+ "to_char(anchored ,'dd/mm/yyyy hh24:mi') as anchored, "
			+ "to_char(pilot_on_board,'dd/mm/yyyy hh24:mi') as pilot_on_board,to_char(berthed,'dd/mm/yyyy hh24:mi') as berthed, berth_no, "
			+ " no_of_tugs, draff_fwd, draff_aft, "
			+ "to_char(etd,'dd/mm/yyyy hh24:mi')as etd, "
			+ "sailing_delay_hrs, sailing_delay_min, sailing_delay_sec, "
			+ "vessel_related_delay_hrs, vessel_related_delay_min, vessel_related_delay_sec, "
			+ "vah.port_sequence, tdr_remarks, portcall_remarks, comments, created_by, "
			+ "created_date, tug_berthing_hrs, to_char(anchored_away,'dd/mm/yyyy hh24:mi') as anchored_away, tug_1_hour, tug_1_min, "
			+ "tug_2_hour, tug_2_min, tug_3_hour, tug_3_min, tug_4_hour, tug_4_min, "
			+ "to_char(pilot_away,'dd/mm/yyyy hh24:mi') as pilot_away,coalesce(l.t20,0) lt20,coalesce(l.t40,0) lt40,coalesce(d.t20,0) dt20, "
			+ "coalesce(d.t40,0) dt40  FROM vessel_arrival_hdr  vah left join loads l on l.voyage_id=vah.voyage_id and l.pol=to_port "
			+ " and l.port_sequence=vah.port_sequence left join discharge d on d.voyage_id=vah.voyage_id and d.pod=to_port and d.pod_seq=vah.port_sequence  where 1=1";
}
