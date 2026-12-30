package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
 
@Component("TransScheduleCsr")
public class TransScheduleCsr extends MailUtility{

	@Autowired
	SchedularSummary schedularSummary;

	 Connection connection=null;
	private static TransScheduleCsr objTransScheduleCsr = new TransScheduleCsr();
	public static void main(String a[]){
		try{
		//	objTransScheduleCsr.mailBody();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private static String scheduleId;
	@Value("${scheduler.TransScheduleCSR}")
	public void setScheduleId(String val) {
		objTransScheduleCsr.scheduleId = val;
	}
	
	private static String scheduleIdNew;
	@Value("${scheduler.TransScheduleCSRNew}")
	public void setScheduleIdNew(String valNew) {
		objTransScheduleCsr.scheduleIdNew = valNew;
	}

	public void runScheduleJob(){
		String html="";
		StringBuffer st=new StringBuffer();
		String schedularSeqId = null;

		try{
			connection=getConnection();
			
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			 
			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = connection.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}
			
			PreparedStatement psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "T/S Pending scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			st.append("<html><body>");

			st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "

					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b> T/S Pending Allocation"
					+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: yellow;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EX VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETA</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT</b></font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TWENTYS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FORTYS</b></font></TD>"
								/*+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FLS STATUS</b></font></TD>"
								 + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TBL UPLOAD</b></font></TD>"*/
					+ "</TR>");

			String PERVIOUS_LEG_APPROVE= "select  count(*) countdta from loading_summary where book_dtl_id in "
					+ " (select max(booking_request_detail.book_dtl_id) as book_dtl_id "
					+ "from TRANSHIPMENT_REQUEST_DETAIL,booking_request_detail,booking_request_header where (booking_request_detail.book_dtl_id=TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID "
					+ " or booking_request_detail.TRANSHIPMENT_DTL_ID=TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID) "
					+ " and  TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=?  "
					+ "and booking_request_header.book_req_id=booking_request_detail.book_req_id  and booking_request_header.voyage_no<>'ITT') "
					+ " and loading_summary.APPROVED_BY is not null";

			String pendingList="select   * from (select distinct coalesce(hold_but,false) holdbut,array_to_string(array_agg(distinct transhipment_dtl_id), ''',''') transdtlid,pol,pod,exvoyage,eta,etd,mlo,sum(twentys) twentys,sum(fortys) fortys from (select distinct hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage, case when lbd.port_sequence is not null then  to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%'  and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%'  and voyage_port.port_sequence::int>ls.polseq::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta ,  case when lbd.port_sequence is not null then  to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour  from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id like 'JEA%'  	"
					+ "and  voyage_port.port_sequence::int>lbd.port_sequence::int   and VOYAGE_id=trans_exvoyage and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo )  group by VOYAGE_id)),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>ls.polseq::int   and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.polseq::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.polseq::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo ) group by VOYAGE_id)),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end      etd,a.mlo,get_pending_alloc_count(a.transhipment_dtl_id,a.pol,a.pod,'20') twentys,get_pending_alloc_count(a.transhipment_dtl_id,'SASCT','SAJED','40') fortys  from (SELECT * FROM tRANS_PENDING_ASSIGNINGA) a  "
					+ "INNER JOIN booking_request_detail ls on ls.book_dtl_id=a.booking_req_dtl_id and get_port_iso(ls.pod)<>get_port_iso(ls.fpod) "
					+ " LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id  "
					+ " LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage  "
					+ "left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port "
					+ " where voyage_port.from_port_id like 'JEA%' group by VOYAGE_id,is_next_voyage) voyage_port"
					+ " on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'  "
					+ " left join (select * from voyage_port"
					+ " where (port_sequence,VOYAGE_id) in (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id like 'JEA%'  	and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage  and voyage_port1.is_next_voyage='N' "
					+ "INNER join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='') and stackusg_type not like 'ONE SIDE ACTIVITY' and stackusg_type not like 'NOT LANDED CONTAINERS' ) tl  on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode and (tl.pot2=a.pod or distination_port=a.pod)      where  a.pol<>a.pod and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY')   and a.pol like 'JEA%' and  a.pol <> a.pod and (get_port_iso(ls.pol) in (select port_iso_code from port_master) or get_port_iso(bd.pol)   in (select port_iso_code from port_master)) UNION select distinct  hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage, case when lbd.port_sequence is not null then  to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%'  and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%'  and voyage_port.port_sequence::int>ls.port_sequence::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta ,  case when lbd.port_sequence is not null then  to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour  from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>lbd.port_sequence::int   and VOYAGE_id=trans_exvoyage and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo )  group by VOYAGE_id)),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>ls.port_sequence::int   and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo ) group by VOYAGE_id)),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end      etd,a.mlo,get_pending_alloc_count(a.transhipment_dtl_id,a.pol,a.pod,'20') twentys,get_pending_alloc_count(a.transhipment_dtl_id,'SASCT','SAJED','40') fortys  from (SELECT * FROM tRANS_PENDING_ASSIGNINGA_PRMOC) a   INNER JOIN loading_summary ls on ls.book_dtl_id=a.booking_req_dtl_id and no_of_teus<>0       LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id   LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage  left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port  where voyage_port.from_port_id like 'JEA%' group by VOYAGE_id,is_next_voyage) voyage_port on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'   left join (select * from voyage_port where (port_sequence,VOYAGE_id) in (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id like 'JEA%'  	and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage  and voyage_port1.is_next_voyage='N' left join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')) tl  on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode  and (tl.pot2=a.pod or distination_port=a.pod)    where  ls.approved_by is not null and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY')   and a.pol like 'JEA%' and  a.pol <> a.pod and (get_port_iso(a.pol)=get_port_iso(a.POD) or (upper(trim(ls.special)) ='PRMOC' or  upper(trim(ls.stack_type)) ='PRMOC') ) ) a where a.pol like 'JEA%'  group by pol,pod,exvoyage,eta,etd,hold_but,mlo  ) A order by  to_date(eta,'dd/MM/YYYY hh24:mi') asc";

			  String GET_TRANSHIPMENT_DATA="select VOYAGE_NO,DI45,ODO20,ODO40,OOGI20,OOGI40,tSPECIAL,transhipvoyage,TRANSHIPMENT_DTL_ID,slotname,mlo,mloname,POL,POT1,POT2,POT3,POT4,FPOD,POLSEQ, "
					+ "M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI20,FLEXI40,WEIGHT,IM5120,IM5140,oog_slot_loss, "
					+ "STACK,REMARKS,WO_NO,SHIPPER,IMCHARGE,INVOICE_TO,total_tues,shipment,sub_slot,STATUS,TRANSHIPMENT_FLAG_COMBO,FLAG01,FLAG12,FLAG23,FLAG34,FLAG4F,SLOT_AC,TRANSHIPMENT_TYPE,SECTOR_ID,billing_terms from ( "
					+ " select coalesce(DI45,0) DI45, coalesce(ODO20,0) ODO20,coalesce(ODO40,0) ODO40, coalesce(OOGI20,0) OOGI20, coalesce(OOGI40,0) OOGI40 ,tSPECIAL,transhipvoyage,a.BOOK_REQ_ID,SPECIAL, "
					+ " TO_CHAR(a.BOOK_REQ_DT,'dd/mm/yyyy') BOOK_REQ_DT,a.VOYAGE_NO,a.BOOK_REQ_ID,a.TRANSHIPMENT_DTL_ID,a.slotname,a.mlo,a.mloname,a.POL,a.POT1,a.POT2,a.POT3,a.POT4,a.FPOD,a.POLSEQ, "
					+ "coalesce(a.M20,0)  M20,coalesce(M40,0)  M40,coalesce(M45,0)  M45,coalesce(D20,0)  D20,coalesce(D40,0) D40,coalesce(D45,0)  D45, "
					+ "coalesce(a.R20,0) R20,coalesce(R40,0)  R40,coalesce(OOG20,0) OOG20,coalesce(OOG40,0)  OOG40,coalesce(RI20,0)  RI20,coalesce(RI40,0)  RI40, "
					+ "coalesce(a.MH40,0) MH40,coalesce(DH40,0) DH40,coalesce(RH40,0) RH40,coalesce(DI20,0)  DI20,coalesce(DI40,0) DI40,coalesce(MI20,0)  MI20, "
					+ "coalesce(a.MI40,0) MI40, coalesce(FLEXI_20,0) FLEXI20,coalesce(FLEXI_40,0)  FLEXI40,coalesce(WEIGHT,0)  WEIGHT,coalesce(IM51_20,0)  IM5120,coalesce(IM51_40,0) IM5140 , SPECIAL, "
					+ "coalesce(oog_slot_loss,0) oog_slot_loss,STACK,a.REMARKS,a.WO_NO,a.SHIPPER,a.IMCHARGE,SIMCOMPANYNAME(a.INVOICE_TO) INVOICE_TO,total_tues,a.shipment,coalesce(get_company(a.sub_slot),'SSF') sub_slot, "
					+ "a.STATUS,a.TRANSHIPMENT_FLAG_COMBO,a.FLAG01,  a.FLAG12, a.FLAG23,  a.FLAG34,  a.FLAG4F,a.SLOT_AC,a.TRANSHIPMENT_TYPE,a.SECTOR_ID,a.billing_terms "
					+ "			 from (select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
					+ "			 hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
					+ "			 hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, coalesce(hdr.SLOT_AC,dtl.slot) SLOT_AC,sm.mlo_short_name as slotname, "
					+ "			 dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2,dtl.SPECIAL tSPECIAL, "
					+ "			 dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID, "
					+ "			 dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
					+ "			 LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.NO_OF_TEUS TOTAL_TUES,  LS.TOTAL_WEIGHT WEIGHT, "
					+ "			 LS.OOG_SLOT_LOSS,  dtl.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IMCO_20 IM51_20, LS.IMCO_40 IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
					+ "			 dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
					+ "			 dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
					+ "			 dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F, "
					+ "			 dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO, dtl.DI45, dtl.ODO20,dtl.ODO40, dtl.OOGI20 , dtl.OOGI40,ls.billing_terms "
					+ "			 from TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,mlo_master m ,mlo_master sm,LOADING_SUMMARY LS "
					+ "			 where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and m.mlo_code=dtl.MLO and LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID "
					+ "			 and (sm.mlo_code=hdr.SLOT_AC or sm.mlo_code=dtl.SLOT)  and TRANSHIPMENT_DTL_ID =?) A "
					+ "			 ) T "
					+ "			 			 where m20>=0 or m40>=0  or m45>=0  or d20>=0  or d40>=0  or d45>=0  or r20>=0  or r40>=0 "
					+ "			 			 or oog20>=0  or oog40>=0  or ri20>=0  or ri40>=0 "
					+ "			 			 or flexi20>=0  or flexi40>=0  or IM5120>=0  or IM5140>=0  ";
			  String GET_TRANS_lOAD="select count(*) countdata from trans_discharge_load  where origin_port=? and  pot1=? and (pot2=? or distination_port=?) and mlo=? and agent_voyage_number=? and shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')";

			ResultSet rss=null;
			PreparedStatement pss=connection.prepareStatement(pendingList);
			rss=pss.executeQuery();
			while(rss.next()){
				ResultSet rss1=null;
				PreparedStatement pss1=connection.prepareStatement(GET_TRANSHIPMENT_DATA);
				//pss1.setString(1, rss.getString("TRANSHIPMENT_DTL_ID"));
				//rss1=pss1.executeQuery();
				/*while(rss1.next()){
					String special = checkStringData(String.valueOf(rss1.getString("tSPECIAL")));
					String exvoyage = checkStringData(String.valueOf(rss.getString("exvoyage")));
					String fpol=checkStringData(String.valueOf(rss1.getString("POL")));

					String pol=checkStringData(String.valueOf(rss.getString("pol")));
					String pod=checkStringData(String.valueOf(rss.getString("pod")));
					String mlo=checkStringData(String.valueOf(rss1.getString("mlo")));

					ResultSet rss2=null;
					PreparedStatement pss2=connection.prepareStatement(GET_TRANS_lOAD);
					pss2.setString(1, fpol);
					pss2.setString(2, pol);
					pss2.setString(3, pod);
					pss2.setString(4, pod);
					pss2.setString(5, mlo);
					pss2.setString(6, exvoyage);
					rss2=pss2.executeQuery();
					int counttransload=0;
					while(rss2.next()){
						counttransload = Integer.valueOf(checkIntegerData(String.valueOf(rss2.getString("countdata"))));
					}*/
					ResultSet rss3=null;
					PreparedStatement pss3=connection.prepareStatement(PERVIOUS_LEG_APPROVE);
				//	pss3.setString(1, rss.getString("TRANSHIPMENT_DTL_ID"));

					// rss3=pss3.executeQuery();
					 int countfls=0;
					 //while(rss3.next()){
					 //	countfls = Integer.valueOf(checkIntegerData(String.valueOf(rss3.getString("countdta"))));
					 //}
			//	if(counttransload > 0){
					/*	st.append( "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>UPLOADED </font></TD>");
				else{
						st.append( "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>T/S Discharge Load not uploaded  </font></TD>");
					}*/


					st.append( "<TR >"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("exvoyage")))+"</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("eta")))+"</font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("etd")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("pol")))+"</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("pod")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("mlo")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("twentys")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("fortys")))+"</font></TD>"
							);


				/*	if(countfls > 0 ){
						st.append( "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>FLS APPROVED FOR PERIVOUS VOYAGE .ASSIGN VOYAGE"+rss.getString("TRANSHIPMENT_DTL_ID")+" </font></TD>");
					}else{
						st.append( "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>PERVIOUS LEG NOT APPROVED"+rss.getString("TRANSHIPMENT_DTL_ID")+" </font></TD>");
					}
					*/



					st.append( "</TR>");
					//	}
					pss3.close();



			//	}

				pss1.close();
			}
			st.append("</body>");
st.append("</table>");
			pss.close();
			rss.close();

			st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "

					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b> CYFO Pending Allocation"
					+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: yellow;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EX VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETA</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT</b></font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
								/*+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FLS STATUS</b></font></TD>"*/

					+ "</TR>");

			 String PENDING_CYFO_ALLOCATION="select * from (select DISTINCT coalesce(hold_but,false) holdbut,array_to_string(array_agg(distinct dis_load_id), ',') transdtlid,AGENT_VOYAGE_NUMBER exvoyage,EXP_ARRIVE_DATE,POT1 POL,case when (pot2 is null or coalesce(trim(pot2),'')='') then DISTINATION_PORT else pot2 end  as  pod,  DISTINATION_PORT fpod,  to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi'),'DD/MM/YYYY hh24:mi') eta,  to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')+ interval '1h' *  48,'DD/MM/YYYY hh24:mi') etd   from trans_discharge_load  A  LEFT JOIN VOYAGE_PORT VOY ON A.AGENT_VOYAGE_NUMBER=VOY.VOYAGE_ID AND A.POT1=VOY.FROM_PORT_ID where SHIPMENT_TERM  in ('CYFO') and (book_dtl_id is null or coalesce(trim(book_dtl_id),'')='') and stackusg_type not like 'ONE SIDE ACTIVITY' and stackusg_type not like 'NOT LANDED CONTAINERS'  group by AGENT_VOYAGE_NUMBER,EXP_ARRIVE_DATE,POT1,pot2,DISTINATION_PORT,hold_but,eta,stay_hrs  ) A";
			  rss=null;
				 pss=connection.prepareStatement(PENDING_CYFO_ALLOCATION);
				rss=pss.executeQuery();
				while(rss.next()){
					st.append( "<TR >"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("exvoyage")))+"</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("eta")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("etd")))+"</font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("pol")))+"</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("pod")))+"</font></TD>"
						);
					st.append( "</TR>");
				}
			html=st.toString();
//			System.out.println(html);
			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
					" values (?,?,?,?,now()) ";

					 PreparedStatement pstInsert = connection.prepareStatement(insert_SCHEDULE_MAIL_LOG);
					 pstInsert.setString(1, " Pending Allocation ");
					 pstInsert.setString(2, "appsupport@marsaocean.com");
				     pstInsert.setString(3, "appsupport@marsaocean.com");
					 pstInsert.setString(4, "N");
					 int affectedRows = pstInsert.executeUpdate();
					 System.out.println(affectedRows + " row(s) affected !!");
					 pstInsert.close();
					 
					 psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
						psl.setString(1, scheduleId);
						psl.setString(2, "T/S Pending scheduler end");
						psl.setString(3, schedularSeqId);
						psl.setString(4, ip);
						psl.execute();
						
						psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
						psl.setString(1, scheduleId);
						psl.execute();
						connection.close();
			getEmail(html);
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		}catch(Exception e){
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

		}


		///return html;
	}

	public void getEmail(String data){
		try{
			Email email = new Email();
			String from ="appsupport@marsaocean.com";
			String emails="appsupport@marsaocean.com";
			String[] to =emails.split(",");
 			
			String[] bccMail = { "support@paragondynamics.in"  };
			email.setBccEmailAddress(bccMail);

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			Calendar cal=Calendar.getInstance();
			email.setBodyHtml(data);
			email.setSubject(" Pending Allocation ");

			sendMail(email, "");
			
			
		}catch(Exception  e){
			e.printStackTrace();
		}
	}

	public String checkStringData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public String checkIntegerData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "0" : value;
		} catch (Exception e) {

			return "0";
		}

		return value;
	}


	private Connection getConnection()   {
		Connection conn=null;
		try {


			 
			 String db = ConfigurationProps.DBConnection;
		     String user = ConfigurationProps.DBuserName;
		     String password = ConfigurationProps.DBpassword;
		     Class.forName("org.postgresql.Driver");
				conn = DriverManager.getConnection(db,user,password);


		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}

	

	public void runScheduleJobforOtherPorts(){
		String html="";
		String schedularSeqId = null;

		try{
			connection=getConnection();
			
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			 
			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = connection.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleIdNew);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}
			
			PreparedStatement psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleIdNew);
			psl.setString(2, "T/S Pending scheduler for Oman & Saudi Ports start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			String[] ports = { "OMSLL","SARGT","SASCT" };

			for (String portbean : ports) {
				StringBuffer st=new StringBuffer();
			st.append("<html><body>");

			st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "

					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#3399ff'><b> T/S Pending Allocation - "+portbean+"</b></FONT></td></tr></TABLE><br> ");
			st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color:#ff9966;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EX VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETA</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT</b></font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TWENTY's</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FORTY's</b></font></TD>"
								/*+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FLS STATUS</b></font></TD>"
								 + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TBL UPLOAD</b></font></TD>"*/
					+ "</TR>");

			String pendingList="select   * from (select distinct coalesce(hold_but,false) holdbut,array_to_string(array_agg(distinct transhipment_dtl_id), ''',''') transdtlid,pol,pod,exvoyage,eta,etd,mlo,sum(twentys) twentys,sum(fortys) fortys "
					+ "from (select distinct hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage, case when lbd.port_sequence is not null then  to_char(COALESCE((select min(eta) mineta  "
					+ "from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') "
					+ "else  to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id in ('"+ portbean +"')  and voyage_port.port_sequence::int>ls.polseq::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta ,  "
					+ "case when lbd.port_sequence is not null then  to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour  "
					+ "from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') and  voyage_port.port_sequence::int>lbd.port_sequence::int   and VOYAGE_id=trans_exvoyage and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 "
					+ "from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence "
					+ "from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int "
					+ "and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) and voyage_port.from_port_id not in ('"+ portbean +"')) vo )  group by VOYAGE_id)),  "
					+ "to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour "
					+ "from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') and  voyage_port.port_sequence::int>ls.polseq::int  "
					+ " and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 "
					+ "from voyage_port where voyage_port.port_sequence::int>ls.polseq::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence "
					+ "from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.polseq::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) "
					+ "and voyage_port.from_port_id not in ('"+ portbean +"')) vo ) group by VOYAGE_id)),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end      etd,a.mlo,get_pending_alloc_count(a.transhipment_dtl_id,a.pol,a.pod,'20') twentys,get_pending_alloc_count(a.transhipment_dtl_id,'SASCT','SAJED','40') fortys  "
					+ "from (SELECT * FROM tRANS_PENDING_ASSIGNINGA) a INNER JOIN booking_request_detail ls on ls.book_dtl_id=a.booking_req_dtl_id and get_port_iso(ls.pod)<>get_port_iso(ls.fpod) LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id  "
					+ "LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage  left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') group by VOYAGE_id,is_next_voyage) voyage_port on  voyage_port.VOYAGE_id=a.trans_exvoyage "
					+ " and voyage_port.is_next_voyage='N' left join (select * from voyage_port where (port_sequence,VOYAGE_id) in (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage  and voyage_port1.is_next_voyage='N' INNER join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='') and stackusg_type not like 'ONE SIDE ACTIVITY' and stackusg_type not like 'NOT LANDED CONTAINERS' ) tl  on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode and (tl.pot2=a.pod or distination_port=a.pod)      where  a.pol<>a.pod and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY')   and a.pol in ('"+ portbean +"') and  a.pol <> a.pod and (get_port_iso(ls.pol) in (select port_iso_code from port_master) or get_port_iso(bd.pol)   in (select port_iso_code from port_master)) UNION select distinct  hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage, case when lbd.port_sequence is not null then  to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') and voyage_port.port_sequence::int>ls.port_sequence::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta ,  case when lbd.port_sequence is not null then  to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour  from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id in ('"+ portbean +"')	and  voyage_port.port_sequence::int>lbd.port_sequence::int   and VOYAGE_id=trans_exvoyage and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) and voyage_port.from_port_id not in ('"+ portbean +"')) vo )  group by VOYAGE_id)),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *    stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id   from voyage_port where voyage_port.from_port_id in ('"+ portbean +"')and  voyage_port.port_sequence::int>ls.port_sequence::int   and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence > (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id in ('"+ portbean +"')) and voyage_port.from_port_id not in ('"+ portbean +"')) vo ) group by VOYAGE_id)),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end      etd"
					+ ",a.mlo,get_pending_alloc_count(a.transhipment_dtl_id,a.pol,a.pod,'20') twentys,get_pending_alloc_count(a.transhipment_dtl_id,'SASCT','SAJED','40') fortys  from (SELECT * FROM tRANS_PENDING_ASSIGNINGA_PRMOC) a   INNER JOIN loading_summary ls on ls.book_dtl_id=a.booking_req_dtl_id and no_of_teus<>0       LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id   LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage  left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port  where voyage_port.from_port_id in ('"+ portbean +"') group by VOYAGE_id,is_next_voyage) voyage_port on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'   left join (select * from voyage_port where (port_sequence,VOYAGE_id) in (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id in ('"+ portbean +"') and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage  and voyage_port1.is_next_voyage='N' left join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')) tl  on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode  and (tl.pot2=a.pod or distination_port=a.pod)    where  ls.approved_by is not null and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY')   and a.pol in ('"+ portbean +"') and  a.pol <> a.pod and (get_port_iso(a.pol)=get_port_iso(a.POD) or (upper(trim(ls.special)) ='PRMOC' or  upper(trim(ls.stack_type)) ='PRMOC') ) "
					+ " UNION "
					+ " select distinct  hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage,  case when lbd.port_sequence is not null then   to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id= a.pol  and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id),    to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else   to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id=a.pol   and voyage_port.port_sequence::int>ls.port_sequence::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta ,   case when lbd.port_sequence is not null then    to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *     stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour   from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id    from voyage_port where voyage_port.from_port_id =a.pol    and  voyage_port.port_sequence::int>lbd.port_sequence::int    and VOYAGE_id=trans_exvoyage and  voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id  =a.pol) else port_sequence end from   (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >  (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and  VOYAGE_id=trans_exvoyage and voyage_port.from_port_id  =a.pol) ) vo )  group by VOYAGE_id)),   to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else    to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *     stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where  (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id    from voyage_port where voyage_port.from_port_id  =a.pol 	and  voyage_port.port_sequence::int>ls.port_sequence::int     and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null  or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id =a.pol) else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from  voyage_port where voyage_id =trans_exvoyage and   voyage_port.port_sequence >  (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id =a.pol)  ) vo ) group by VOYAGE_id)),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end        etd "
					+ ",a.mlo,get_pending_alloc_count(a.transhipment_dtl_id,a.pol,a.pod,'20') twentys,get_pending_alloc_count(a.transhipment_dtl_id,'SASCT','SAJED','40') fortys from (SELECT * FROM trans_pending_assign_ts_ot_ports    ) a    INNER JOIN loading_summary ls on ls.book_dtl_id=a.booking_req_dtl_id and no_of_teus<>0        LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id    LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage   left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port   where voyage_port.from_port_id in('SARGT','OMSLL','SASCT') group by VOYAGE_id,is_next_voyage) voyage_port   on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'    left join (select * from voyage_port where (port_sequence,VOYAGE_id) in  (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id in('SARGT','OMSLL','SASCT') and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage   and voyage_port1.is_next_voyage='N'   left join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')) tl   on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode  and (tl.pot2=a.pod or distination_port=a.pod)     where  ls.approved_by is not null and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY')   and (a.pol in('SARGT','OMSLL','SASCT') )  and  a.pol <> a.pod "
					+ " ) a where a.pol in ('"+ portbean +"') group by pol,pod,exvoyage,eta,etd,hold_but,mlo) A order by  to_date(eta,'dd/MM/YYYY hh24:mi') asc";
//			System.out.println(pendingList);
			ResultSet rss=null;
			PreparedStatement pss=connection.prepareStatement(pendingList);
			rss=pss.executeQuery();
			while(rss.next()){
					st.append( "<TR >"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("exvoyage")))+"</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("eta")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("etd")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("pol")))+"</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("pod")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("mlo")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("twentys")))+"</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"+checkStringData(String.valueOf(rss.getString("fortys")))+"</font></TD>"
							);

					st.append( "</TR>");
			}
			st.append("</body>");
			st.append("</table>");
			html=st.toString();
			ResultSet rsNew = null;
			String emailTo = null;
			PreparedStatement pss1 = connection.prepareStatement("select email from email_bank_service where sector_code=?  order by created_dt limit 1 ");
			pss1.setString(1, portbean);
			rsNew = pss1.executeQuery();
			while (rsNew.next()) {
				emailTo = rsNew.getString("email");
			}
			getEmailNew(html, portbean, emailTo);
			pss.close();
			rss.close();
			pss1.close();
			rsNew.close();
			}
//			System.out.println(html);
			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
					" values (?,?,?,?,now()) ";

					 PreparedStatement pstInsert = connection.prepareStatement(insert_SCHEDULE_MAIL_LOG);
					 pstInsert.setString(1, " Pending Allocation - OMSLL & SAJED");
					 pstInsert.setString(2, "appsupport@marsaocean.com");
				     pstInsert.setString(3, "appsupport@marsaocean.com,support@paragondynamics.in");
					 pstInsert.setString(4, "N");
					 int affectedRows = pstInsert.executeUpdate();
					 System.out.println(affectedRows + " row(s) affected !!");
					 pstInsert.close();
					 
					 psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
						psl.setString(1, scheduleIdNew);
						psl.setString(2, "T/S Pending scheduler for Oman & Saudi Ports end");
						psl.setString(3, schedularSeqId);
						psl.setString(4, ip);
						psl.execute();
						
						psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
						psl.setString(1, scheduleIdNew);
						psl.execute();
						connection.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleIdNew, schedularSeqId,msg );
		}catch(Exception e){
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleIdNew, schedularSeqId, e.toString());

		}
		///return html;
	}


	public void getEmailNew(String data, String port, String emailTo){
		try{
			Email email = new Email();
			String from ="appsupport@marsaocean.com";
			String[] to =emailTo.split(",");
			
			String emailsCC= "appsupport@marsaocean.com, support@paragondynamics.in"; 			
			String[] ccMail =emailsCC.split(",");
			email.setCcEmailAddress(ccMail);

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			Calendar cal=Calendar.getInstance();
			email.setBodyHtml(data);
			email.setSubject(" Pending Allocation - "+port);

			sendMail(email, "");
			
			
		}catch(Exception  e){
			e.printStackTrace();
		}
	}

}
