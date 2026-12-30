package com.feedertech.Schedulers;


import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;



@Component("BookingCreatedWithOutQuotationPortWise")
@Async
public class BookingCreatedWithOutQuotationPortWise extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.BookingCreated.WithoutQuotationPortWise}")
	public void setScheduleId(String val) {
		BookingCreatedWithOutQuotationPortWise.scheduleId = val;
	}
	
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {

			 String probFile = ConfigurationProps.exportFilesPath;

			/*Properties prop = new Properties();
			InputStream input = new FileInputStream(probFile);
			prop.load(input);*/

			/*String dbUrl = prop.getProperty("database");
			String dbUname = prop.getProperty("dbuser");
			String dbPwd = prop.getProperty("dbpassword");*/
			//String dbDecPwd = base64decode(dbPwd);


			
			//conn = DriverManager.getConnection(dbUrl, dbUname, dbDecPwd);

			 Class.forName("org.postgresql.Driver");
 			
			//conn = jdbcTemplate.getDataSource().getConnection();
			 
			 conn = DriverManager.getConnection(db,user,password);
				
				/*String schedularSeqId = null;
				ResultSet rsSeq=null;
				PreparedStatement pslSeq=conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq= pslSeq.executeQuery();
				while(rsSeq.next()){
					schedularSeqId = rsSeq.getString("scheduler_id");
				}*/
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			 
			 ResultSet rsSeqmanual = null;

				PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

					PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
					rsSeq = pslSeq.executeQuery();
					while (rsSeq.next()) {
						schedularSeqId = rsSeq.getString("scheduler_id");
					}
				}

				PreparedStatement psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Booking Created WithOut Quotation PortWise scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();

			ResultSet rs = null;

			PreparedStatement pst = null;
			// boolean flag = false;
			String date = null;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

		 	String query = "delete from temp_fls_slot_mail3";
			Statement stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			/*String loadquery  =
					"  SELECT DISTINCT vessel, voyage, service, pol, pod,    mlo, voyage_hub, emp_name, created_date, Checkfpod,ts,subSlot  "+
							 " from  "+
							 " (  "+
							 " select DISTINCT vessel, voyage, service, pol, pod, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot   "+
							  "  from   "+
							   "  ( select b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod,   "+
							  "     mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name,  "+
							  "      date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs,   "+
							  "    ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,   "+
							   "   (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code,  "+
							   "   (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot    "+
							   "   FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e   "+
							  "   WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo   "+
							   "       AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1    "+
							   "       AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and SEC_COMPANY_CODE='C0001' "+
							  "  ) T  "+
							   " where (mlo_code, pol, Checkfpod)  NOT IN    "+
							   "       ( SELECT DISTINCT mlo_id, pol, pod from  quotation q, quotation_port_pair pp   "+
							   "          WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y'AND pp.active='Y' AND now()::date-1 BETWEEN valid_from AND valid_till )   "+
							 " ) T  "+
							 " ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name  ";*/
			

			/*String loadquery  = " select * from (SELECT DISTINCT vessel, voyage, service, pol, pod,    mlo, voyage_hub, emp_name, created_date, Checkfpod,ts,subSlot,null as quotation_no,book_dtl_id,false as OOGcheck,false as flexicheck,false as imcocheck,false as reefercheck,null as OOGCharge,null as IMCOCharge,null as reeferCharge,null as flexiCharge from (select DISTINCT book_dtl_id,vessel, voyage, service, pol,polseq, pod,podseq, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot from ( select b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,polseq,pod,podseq,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot ,s.sector_code   FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e  WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and SEC_COMPANY_CODE='C0001') T  where (mlo_code, pol, Checkfpod)  NOT IN  ( SELECT DISTINCT mlo_id, pol, pod from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y'  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =T.voyage and from_port_id =T.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till)) and ( (sector_code, get_port_iso(pol), get_port_iso(fpod)) not in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) "
					+ " union "
					+ " select DISTINCT book_dtl_id,vessel, voyage, service, pol, polseq, pod,podseq, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot from ( select b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,polseq,pod,podseq,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot,s.sector_code    FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e  WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and SEC_COMPANY_CODE='C0001') T  where (mlo_code, get_port_iso(pol), get_port_iso(Checkfpod))  NOT IN  ( SELECT DISTINCT mlo_id, get_port_iso(pol), get_port_iso(pod) from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y'  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =T.voyage and from_port_id =T.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till)) and ( (sector_code, get_port_iso(pol), get_port_iso(fpod)) in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) )) T "  
					+ " union  "
					+ " select * from (with quotation as ( SELECT DISTINCT mlo_id, pol, pod,q.quotation_no, valid_from, valid_till from quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y'AND pp.active='Y' ), booking as (SELECT DISTINCT vessel, voyage, service, pol, pod, mlo, voyage_hub, emp_name, created_date, Checkfpod,ts,subSlot,quotation_no,book_dtl_id,case when (oog20>0 or oog40>0) then true else false end as OOGcheck,case when (flexi_20>0 or flexi_40>0) then true else false end as flexicheck,case when (di20>0 or di40>0) then true else false end as imcocheck,case when (r20>0 or r40>0) then true else false end as reefercheck from (select DISTINCT book_dtl_id,vessel, voyage, service, T.pol, T.pod, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot,quotation_no,rank,oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40 from ( select oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,b.pol,b.pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days, date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot ,q.quotation_no ,RANK () OVER ( PARTITION BY a.voyage_no , b.pol, (case when b.FPOD <> b.pod then b.FPOD else b.pod end), mlo,b.SUBSLOT ORDER BY q.quotation_no DESC) as rank FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo, mlo_master, sector_master s, employee_master e,quotation q WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced') and SEC_COMPANY_CODE='C0001' and q.mlo_id=b.mlo and q.pol=b.pol and q.pod= (case when b.FPOD <> b.pod then b.FPOD else b.pod end)  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =a.voyage_no and from_port_id =b.pol and port_sequence::text=b.polseq::text) BETWEEN q.valid_from AND q.valid_till) and ( (sector_code, get_port_iso(b.pol), get_port_iso(b.fpod)) not in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) and (case when b.flag='0' then q.quotation_no like '%QO%' else true end) " 
					+ " union  "
					+ " select oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,b.pol,b.pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days, date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot ,q.quotation_no ,RANK () OVER ( PARTITION BY a.voyage_no , b.pol, (case when b.FPOD <> b.pod then b.FPOD else b.pod end), mlo,b.SUBSLOT,s.sector_code ORDER BY q.quotation_no DESC) as rank FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo, mlo_master, sector_master s, employee_master e,quotation q WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced') and SEC_COMPANY_CODE='C0001' and q.mlo_id=b.mlo and get_port_iso(q.pol)=get_port_iso(b.pol) and get_port_iso(q.pod)= get_port_iso((case when b.FPOD <> b.pod then b.FPOD else b.pod end))  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =a.voyage_no and from_port_id =b.pol and port_sequence::text=b.polseq::text) BETWEEN q.valid_from AND q.valid_till) and (case when b.flag='0' then q.quotation_no like '%QO%' else true end)  and ( (sector_code, get_port_iso(b.pol), get_port_iso(b.fpod))  in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) ) T ) U where rank=1 ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name) select *,case when booking.OOGcheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0006')>0 then 'YES' else 'NO' end as OOGCharge,case when booking.imcocheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0002')>0 then 'YES' else 'NO' end as IMCOCharge,case when booking.reefercheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0003')>0 then 'YES' else 'NO' end as  reeferCharge,case when booking.flexicheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0032')>0 then 'YES' else 'NO' end as flexiCharge from booking) new ) mail_query ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name ";*/

	/*		String loadquery  = " select * from (SELECT DISTINCT vessel, voyage, service, pol, pod,    mlo, voyage_hub, emp_name, created_date, Checkfpod,ts,subSlot,null as quotation_no,book_dtl_id,false as OOGcheck,false as flexicheck,false as imcocheck,false as reefercheck,null as OOGCharge,null as IMCOCharge,null as reeferCharge,null as flexiCharge from (select DISTINCT book_dtl_id,vessel, voyage, service, pol,polseq, pod,podseq, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot from ( select  s.sector_code as sector,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,polseq,pod,podseq,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot ,s.sector_code   FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e  WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date =now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and SEC_COMPANY_CODE='C0001') T  where ((mlo_code, pol, Checkfpod)  NOT IN  ( SELECT DISTINCT mlo_id, pol, pod from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y'  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =T.voyage and from_port_id =T.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till))  and ((mlo_code, get_port_iso(pol), get_port_iso(Checkfpod))  NOT IN (SELECT DISTINCT mlo_id, get_port_iso(pol), get_port_iso(pod) from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y' AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =t.voyage and from_port_id =t.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till) and (CASE WHEN get_port_iso(coalesce(replace(t.fpod,'-',null), t.pod)::text)::text = 'AEJEA'::text THEN pp.pol::text = t.pol::text ELSE get_port_iso(pp.pol::text)::text = get_port_iso(t.pol::text)::text END AND CASE WHEN get_port_iso(t.pol::text)::text = 'AEJEA'::text THEN pp.pod::text = coalesce(replace(t.fpod,'-',null), t.pod)::text ELSE get_port_iso(pp.pod::text)::text = get_port_iso(coalesce(replace(t.fpod,'-',null), t.pod)::text)::text END AND null_or_empty(T.sector::text::character varying) = false AND (T.sector::text = ANY (ARRAY['UAE-UMQ'::character varying::text])) AND (get_port_iso(t.pol::text)::text = 'AEJEA'::text OR get_port_iso(coalesce(replace(t.fpod,'-',null), t.pod)::text)::text = 'AEJEA'::text))))) and ( (sector_code, get_port_iso(pol), get_port_iso(fpod)) not in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) )  "
					+ " union "
					+ " select DISTINCT book_dtl_id,vessel, voyage, service, pol, polseq, pod,podseq, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot from ( select b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,polseq,pod,podseq,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot,s.sector_code    FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e  WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and SEC_COMPANY_CODE='C0001') T  where (mlo_code, get_port_iso(pol), get_port_iso(Checkfpod))  NOT IN  ( SELECT DISTINCT mlo_id, get_port_iso(pol), get_port_iso(pod) from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y'  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =T.voyage and from_port_id =T.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till)) and ( (sector_code, get_port_iso(pol), get_port_iso(fpod)) in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) )) T  "  
					+ " union  "
					+ " select * from (with quotation as ( SELECT DISTINCT mlo_id, pol, pod,q.quotation_no, valid_from, valid_till from quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y'AND pp.active='Y' ), booking as (SELECT DISTINCT vessel, voyage, service, pol, pod, mlo, voyage_hub, emp_name, created_date, Checkfpod,ts,subSlot,quotation_no,book_dtl_id,case when (oog20>0 or oog40>0) then true else false end as OOGcheck,case when (flexi_20>0 or flexi_40>0) then true else false end as flexicheck,case when (di20>0 or di40>0) then true else false end as imcocheck,case when (r20>0 or r40>0) then true else false end as reefercheck from (select DISTINCT book_dtl_id,vessel, voyage, service, T.pol, T.pod, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot,quotation_no,rank,oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40 from ( select oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,b.pol,b.pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days, date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot ,q.quotation_no ,RANK () OVER ( PARTITION BY a.voyage_no , b.pol, (case when b.FPOD <> b.pod then b.FPOD else b.pod end), mlo,b.SUBSLOT ORDER BY q.quotation_no DESC) as rank FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo, mlo_master, sector_master s, employee_master e,quotation q WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced') and SEC_COMPANY_CODE='C0001' and q.mlo_id=b.mlo and ((q.pol=b.pol and q.pod= (case when b.FPOD <> b.pod then b.FPOD else b.pod end)) or (CASE WHEN get_port_iso(coalesce(replace(b.fpod,'-',null), b.pod)::text)::text = 'AEJEA'::text THEN q.pol::text = b.pol::text ELSE get_port_iso(q.pol::text)::text = get_port_iso(b.pol::text)::text END AND CASE WHEN get_port_iso(b.pol::text)::text = 'AEJEA'::text THEN q.pod::text = coalesce(replace(b.fpod,'-',null), b.pod)::text ELSE get_port_iso(q.pod::text)::text = get_port_iso(coalesce(replace(b.fpod,'-',null), b.pod)::text)::text END AND null_or_empty(s.sector_code::text::character varying) = false AND (s.sector_code::text = ANY (ARRAY['UAE-UMQ'::character varying::text])) AND (get_port_iso(b.pol::text)::text = 'AEJEA'::text OR get_port_iso(coalesce(replace(b.fpod,'-',null), b.pod)::text)::text = 'AEJEA'::text)))  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =a.voyage_no and from_port_id =b.pol and port_sequence::text=b.polseq::text) BETWEEN q.valid_from AND q.valid_till) and ( (sector_code, get_port_iso(b.pol), get_port_iso(b.fpod)) not in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) and (case when b.flag='0' then q.quotation_no like '%QO%' else true end) " 
					+ " union  "
					+ " select oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,b.pol,b.pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days, date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot ,q.quotation_no ,RANK () OVER ( PARTITION BY a.voyage_no , b.pol, (case when b.FPOD <> b.pod then b.FPOD else b.pod end), mlo,b.SUBSLOT,s.sector_code ORDER BY q.quotation_no DESC) as rank FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo, mlo_master, sector_master s, employee_master e,quotation q WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced') and SEC_COMPANY_CODE='C0001' and q.mlo_id=b.mlo and get_port_iso(q.pol)=get_port_iso(b.pol) and get_port_iso(q.pod)= get_port_iso((case when b.FPOD <> b.pod then b.FPOD else b.pod end))  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =a.voyage_no and from_port_id =b.pol and port_sequence::text=b.polseq::text) BETWEEN q.valid_from AND q.valid_till) and (case when b.flag='0' then q.quotation_no like '%QO%' else true end)  and ( (sector_code, get_port_iso(b.pol), get_port_iso(b.fpod))  in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) ) T ) U where rank=1 ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name) select *,case when booking.OOGcheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0006')>0 then 'YES' else 'NO' end as OOGCharge,case when booking.imcocheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0002')>0 then 'YES' else 'NO' end as IMCOCharge,case when booking.reefercheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0003')>0 then 'YES' else 'NO' end as  reeferCharge,case when booking.flexicheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0032')>0 then 'YES' else 'NO' end as flexiCharge from booking) new ) mail_query ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name ";*/
			
			/*String loadquery  = " select * from (SELECT DISTINCT vessel, voyage, service, pol, pod, fpod,   mlo, emp_name, created_date, voyage_hub, ts,Checkfpod,subSlot,null as quotation_no,book_dtl_id,sailingDate,false as OOGcheck,false as flexicheck,false as imcocheck,false as reefercheck,null as OOGCharge,null as IMCOCharge,null as reeferCharge,null as flexiCharge from (  "
					+ " select DISTINCT book_dtl_id,vessel, voyage, service, pol,polseq,pod,podseq, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot,sailingDate from (select b.total_tues,b.special,b.billing_terms,s.sector_code as sector,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,polseq,pod,podseq,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot,s.sector_code,booking_saildate(a.voyage_no,pol,polseq::text ) sailingDate FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and SEC_COMPANY_CODE='C0001') T where (((mlo_code, pol, Checkfpod)  NOT IN (SELECT DISTINCT mlo_id, pol, pod from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y' AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =t.voyage and from_port_id =t.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till and ((case when null_or_empty(T.special)=false then (case when upper(T.special)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and t.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=T.voyage) else true end) else true end) and (case when null_or_empty(T.billing_terms)=false then (case when upper(T.billing_terms)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and t.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=T.voyage) else true end) else true end)))))  and ((mlo_code, get_port_iso(pol), get_port_iso(Checkfpod))  NOT IN (SELECT DISTINCT mlo_id, get_port_iso(pol), get_port_iso(pod) from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y' AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =t.voyage and from_port_id =t.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till) and (CASE WHEN get_port_iso(coalesce(replace(t.fpod,'-',null), t.pod)::text)::text = 'AEJEA'::text THEN pp.pol::text = t.pol::text ELSE get_port_iso(pp.pol::text)::text = get_port_iso(t.pol::text)::text END AND CASE WHEN get_port_iso(t.pol::text)::text = 'AEJEA'::text THEN pp.pod::text = coalesce(replace(t.fpod,'-',null), t.pod)::text ELSE get_port_iso(pp.pod::text)::text = get_port_iso(coalesce(replace(t.fpod,'-',null), t.pod)::text)::text END AND null_or_empty(T.sector::text::character varying) = false AND (T.sector::text = ANY (ARRAY['UAE-UMQ'::character varying::text])) AND (get_port_iso(t.pol::text)::text = 'AEJEA'::text OR get_port_iso(coalesce(replace(t.fpod,'-',null), t.pod)::text)::text = 'AEJEA'::text)) and ((case when null_or_empty(T.special)=false then (case when upper(T.special)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and t.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=T.voyage) else true end) else true end) and (case when null_or_empty(T.billing_terms)=false then (case when upper(T.billing_terms)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and t.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=T.voyage) else true end) else true end))))) and ((sector_code, get_port_iso(pol), get_port_iso(case when FPOD='-' then pod else fpod end)) not in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso)) "
					+ " union "
					+ " select DISTINCT book_dtl_id,vessel, voyage, service, pol,polseq,pod,podseq, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot,sailingDate from (select b.total_tues,b.special,b.billing_terms,s.sector_code as sector,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,polseq,pod,podseq,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot,s.sector_code,booking_saildate(a.voyage_no,pol,polseq::text ) sailingDate FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and SEC_COMPANY_CODE='C0001') T where ((mlo_code, get_port_iso(pol), get_port_iso(Checkfpod))  NOT IN (SELECT DISTINCT mlo_id, get_port_iso(pol), get_port_iso(pod)  from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y'  AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =t.voyage and from_port_id =t.pol and port_sequence::text=t.polseq::text) BETWEEN pp.valid_from AND pp.valid_till) and ((case when null_or_empty(T.special)=false then (case when upper(T.special)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and t.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=T.voyage) else true end) else true end) and (case when null_or_empty(T.billing_terms)=false then (case when upper(T.billing_terms)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and t.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=T.voyage) else true end) else true end)))) and ((sector_code, get_port_iso(pol), get_port_iso(case when FPOD='-' then pod else fpod end))  in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso))  "
					+ " ) T  "
					+ " union "  
					+ " select * from (with quotation as ( SELECT DISTINCT quotation_type,quot_teus,voyage,mlo_id, pol, pod,q.quotation_no,valid_from,valid_till from  quotation q, quotation_port_pair pp WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y' ),booking as (SELECT DISTINCT vessel, voyage, service, pol, pod, fpod,   mlo, emp_name, created_date, voyage_hub, ts,Checkfpod,subSlot,quotation_no,book_dtl_id,sailingDate,case when (oog20>0 or oog40>0) then true else false end as OOGcheck,case when (flexi_20>0 or flexi_40>0) then true else false end as flexicheck,case when (di20>0 or di40>0) then true else false end as imcocheck,case when (r20>0 or r40>0) then true else false end as reefercheck from (select DISTINCT book_dtl_id,book_req_id ,vessel, voyage, service, pol, pod, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot,quotation_no,rank,oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40,sailingDate from ( "
					+ " select oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,b.pol,b.pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot,q.quotation_no ,RANK () OVER ( PARTITION BY a.voyage_no , b.pol, (case when b.FPOD <> b.pod then b.FPOD else b.pod end), mlo,b.SUBSLOT ORDER BY q.quotation_no DESC) as rank,s.sector_code,booking_saildate(a.voyage_no,b.pol,b.polseq::text ) sailingDate FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e,quotation q WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced') and SEC_COMPANY_CODE='C0001' and q.mlo_id=b.mlo AND ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =a.voyage_no and from_port_id =b.pol and port_sequence::text=b.polseq::text) BETWEEN q.valid_from AND q.valid_till) and ((q.pol=b.pol and q.pod= (case when b.FPOD <> b.pod then b.FPOD else b.pod end) ) or (CASE WHEN get_port_iso(coalesce(replace(b.fpod,'-',null), b.pod)::text)::text = 'AEJEA'::text THEN q.pol::text = b.pol::text ELSE get_port_iso(q.pol::text)::text = get_port_iso(b.pol::text)::text END AND CASE WHEN get_port_iso(b.pol::text)::text = 'AEJEA'::text THEN q.pod::text = coalesce(replace(b.fpod,'-',null), b.pod)::text ELSE get_port_iso(q.pod::text)::text = get_port_iso(coalesce(replace(b.fpod,'-',null), b.pod)::text)::text END AND null_or_empty(s.sector_code::text::character varying) = false AND (s.sector_code::text = ANY (ARRAY['UAE-UMQ'::character varying::text])) AND (get_port_iso(b.pol::text)::text = 'AEJEA'::text OR get_port_iso(coalesce(replace(b.fpod,'-',null), b.pod)::text)::text = 'AEJEA'::text))) 	and ((case when null_or_empty(b.special)=false then (case when upper(b.special)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and b.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=a.voyage_no) else true end) else true end) and (case when null_or_empty(b.billing_terms)=false then (case when upper(b.billing_terms)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and b.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=a.voyage_no) else true end) else true end)) and ( (sector_code, get_port_iso(b.pol), get_port_iso(case when b.FPOD='-' then b.pod else b.fpod end)) not in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) and (case when b.flag='0' then q.quotation_no like '%QO%' else true end)  " 
					+ " union  "
					+ " select oog20,oog40,flexi_20,flexi_40,di20,di40,r20,r40,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,b.pol,b.pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot,q.quotation_no ,RANK () OVER ( PARTITION BY a.voyage_no , b.pol, (case when b.FPOD <> b.pod then b.FPOD else b.pod end), mlo,b.SUBSLOT ORDER BY q.quotation_no DESC) as rank,s.sector_code,booking_saildate(a.voyage_no,b.pol,b.polseq::text ) sailingDate FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e,quotation q WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced') and SEC_COMPANY_CODE='C0001' and q.mlo_id=b.mlo and get_port_iso(q.pol)=get_port_iso(b.pol) and get_port_iso(q.pod)= get_port_iso((case when b.FPOD <> b.pod then b.FPOD else b.pod end)) and ((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port where voyage_id =a.voyage_no and from_port_id =b.pol and port_sequence::text=b.polseq::text) BETWEEN q.valid_from AND q.valid_till) 	and ((case when null_or_empty(b.special)=false then (case when upper(b.special)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and b.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=a.voyage_no) else true end) else true end) and (case when null_or_empty(b.billing_terms)=false then (case when upper(b.billing_terms)=upper('One-Off Rate') then (q.quotation_type='ONEOFF' and b.total_tues=COALESCE(NULLIF(q.quot_teus,''),null)::integer AND q.voyage=a.voyage_no) else true end) else true end)) and (case when b.flag='0' then q.quotation_no like '%QO%' else true end) and ( (sector_code, get_port_iso(b.pol), get_port_iso(case when b.FPOD='-' then b.pod else b.fpod end))  in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) )  " 
					+ " ) T where rank=1 ) T where rank=1 ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name)  select *,case when booking.OOGcheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0006')>0 then 'YES' else 'NO' end as OOGCharge,case when booking.imcocheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0002')>0 then 'YES' else 'NO' end as IMCOCharge,case when booking.reefercheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0003')>0 then 'YES' else 'NO' end as  reeferCharge,case when booking.flexicheck and (SELECT count(*) from quotation_container_charges qc WHERE booking.quotation_no = qc.quotation_no AND qc.surcharge_id='SC0032')>0 then 'YES' else 'NO' end as flexiCharge from booking  " 
					+ " ) new ) mail_query ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name ";*/

			//To get One-Off Rate booking and remove them
			String excludeBookingsQuery = " with bookings as ( "
					+ "select * from booking_request_detail brd "
					+ "		where (get_port_iso(pol)='AEJEA' or get_port_iso(pol)='INNSA' or get_port_iso(pol)='INMUN' or get_port_iso(pol)='SAJED') and (brd.special='One-Off Rate' or brd.billing_terms='One-Off Rate') and brd.created_date::date = 		now()::date-1 AND brd.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and slot = 'BA1000' "
					+ "), excludeOneBookfromGrou as ( "
					+ "	select split_part(bookings,',',1) as excludebookings from ( "
					+ "		select count(*) "
					+ " count,string_agg(brd.book_dtl_id,',') as bookings "
					+ "		from bookings brd group by 	brd.book_req_id,get_port_iso(pol),get_port_iso(pod),get_port_iso(fpod),mlo "
					+ "	) booking where count>1 "
					+ ") "
					+ ", totalOneOffbookings as ( "
					+ "	select UNNEST(STRING_TO_ARRAY(bookingexclude.bookings, ',')) as bookings from ( "
					+ "		select count(*),string_agg(brd.book_dtl_id,',') as bookings "
					+ "		from bookings brd  group by brd.book_req_id,get_port_iso(pol),get_port_iso(pod),get_port_iso(fpod),mlo "
					+ "	) bookingexclude where count>1 "
					+ " ) "
					+ "select concat('''',string_agg(bookings, ''','''),'''')  from totalOneOffbookings where bookings not in (select *  from excludeOneBookfromGrou) ";
			
			String excludeBookings = "", excludeBookingCondition = "";
			excludeBookings = jdbcTemplate.queryForObject(excludeBookingsQuery, String.class);
			if (excludeBookings != null && !excludeBookings.isEmpty() && !excludeBookings.equals("") && excludeBookings.contains("BD")) {
				excludeBookingCondition = " bd.book_dtl_id not in ( "+excludeBookings+")";
			} else {
				excludeBookingCondition = " 1=1 ";
			}
			
			// new
			String loadquery = " select distinct * from (select v.vessel_name as vessel,bh.voyage_no voyage,s.sector_code as service,pol,pod,(case when bd.FPOD <> bd.pod then bd.FPOD else '-' end) as fpod,mlo_short_name as mlo,emp_name,TO_CHAR(bd.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,(case when bd.FPOD <> bd.pod then 'YES' else 'NO' end) as TS ,(case when bd.FPOD <> bd.pod then bd.FPOD else bd.pod end) as Checkfpod,get_company(bd.SUBSLOT) as subSlot, total_tues as totalTues, get_sailing_date(bh.voyage_no,pol,polseq::text )  sailingDate,coalesce((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),null) as quotation_no,book_dtl_id,coalesce(get_quotation_remarks(book_dtl_id,coalesce((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),null)),null) remarks,coalesce(get_booking_sepcial_container_remarks(book_dtl_id),null) as bookingContainerSpecial from booking_request_detail bd inner join booking_request_header bh on bh.book_req_id=bd.book_req_id inner join voyage vo on vo.voyage_id=bh.voyage_no inner join vessel_master v on v.vessel_code=vo.vessel_id inner join sector_master s on vo.sector_id=s.sector_code inner join employee_master e on e.emp_id=bd.created_by inner join mlo_master mlo on mlo.mlo_code=bd.mlo where "+excludeBookingCondition+" and bd.total_tues>0 and bd.remarks not like '%NIL Loading%' and bd.created_date::date = now()::date-1 AND bd.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and slot = 'BA1000') booking ";
			loadquery = " select distinct * from (select v.vessel_name as vessel,bh.voyage_no voyage,s.sector_code as service,pol,pod,(case when bd.FPOD <> bd.pod then bd.FPOD else '-' end) as fpod,mlo_short_name as mlo,emp_name,TO_CHAR(bd.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,(case when bd.FPOD <> bd.pod then 'YES' else 'NO' end) as TS ,(case when bd.FPOD <> bd.pod then bd.FPOD else bd.pod end) as Checkfpod,get_company(bd.SUBSLOT) as subSlot, total_tues as totalTues, get_sailing_date(bh.voyage_no,pol,polseq::text )  sailingDate,coalesce((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),null) as quotation_no, coalesce((select get_crr_by_booking_for_alert(book_dtl_id) order by get_crr_by_booking_for_alert limit 1),'') as crr_no, book_dtl_id,  coalesce(get_quotation_remarks(book_dtl_id,coalesce((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),null)),null) remarks,coalesce(get_booking_sepcial_container_remarks(book_dtl_id),null) as bookingContainerSpecial, concat(case when upper(special) like '%ONE-OFF RATE%' then 'Special updated as ONE-OFF RATE<br>' else '' end,case when upper(billing_terms) like '%ONE-OFF RATE%' then 'Billing Term updated as ONE-OFF RATE<br>' else '' end) as specialbillingStatus from booking_request_detail bd inner join booking_request_header bh on bh.book_req_id=bd.book_req_id inner join voyage vo on vo.voyage_id=bh.voyage_no inner join vessel_master v on v.vessel_code=vo.vessel_id inner join sector_master s on vo.sector_id=s.sector_code inner join employee_master e on e.emp_id=bd.created_by inner join mlo_master mlo on mlo.mlo_code=bd.mlo where "+excludeBookingCondition+" and bd.total_tues>0 and bd.remarks not like '%NIL Loading%' and bd.created_date::date = now()::date-1 AND bd.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and slot = 'BA1000') booking ";

			String insertquery = "insert into TEMP_FLS_SLOT_MAIL3 (vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,created_date,fpod,ts,subslot,quotation_no,book_dtl_id,remarks,container_special_con,total_tues,special_billing_status,crr_no)VALUES(?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?,?,?,?,?)";

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();

			int count=0;
			while (rs.next()) {
//				System.out.println("rs size :"+ ++count);
				PreparedStatement pstinsert = conn.prepareStatement(insertquery);
				pstinsert.setString(1, rs.getString("vessel"));
				pstinsert.setString(2, rs.getString("voyage"));
				pstinsert.setString(3, rs.getString("service"));
				pstinsert.setString(4, rs.getString("pol"));
				pstinsert.setString(5, rs.getString("pod"));
				pstinsert.setString(6, rs.getString("mlo"));
				pstinsert.setString(7, rs.getString("voyage_hub"));
				pstinsert.setString(8, rs.getString("emp_name"));
				pstinsert.setString(9, rs.getString("CREATED_DATE"));
				pstinsert.setString(10, rs.getString("Checkfpod"));
				pstinsert.setString(11, rs.getString("TS"));
				pstinsert.setString(12, rs.getString("subslot"));
				pstinsert.setString(13, rs.getString("quotation_no"));
				pstinsert.setString(14, rs.getString("book_dtl_id"));
				pstinsert.setString(15, rs.getString("remarks"));
				pstinsert.setString(16, rs.getString("bookingContainerSpecial"));
				pstinsert.setInt(17, rs.getInt("totalTues"));
				pstinsert.setString(18, rs.getString("specialbillingStatus"));
				pstinsert.setString(19, rs.getString("crr_no"));
				pstinsert.execute();
				pstinsert.close();
			}
			pst.close();
			rs.close();


			PreparedStatement psEmail = null;
			ResultSet rsEmail = null;

			psEmail = conn.prepareStatement("select distinct pol from TEMP_FLS_SLOT_MAIL3 order by pol");
			rsEmail = psEmail.executeQuery();

			while (rsEmail.next()) {

				/*String finalquery =" SELECT DISTINCT vessel, voyage, service, pol, pod,    mlo, voyage_hub, created_by,to_char(created_date,'dd/mm/yyyy') created_date,  fpod,ts,subSlot  " +
						  "  from TEMP_FLS_SLOT_MAIL3 where pol= ?    ";*/
				
				String finalquery = "SELECT DISTINCT tfl.vessel, tfl.voyage, tfl.service, tfl.pol, tfl.pod,    tfl.mlo, tfl.voyage_hub, tfl.created_by,to_char(tfl.created_date,'dd/mm/yyyy') created_date,  tfl.fpod,tfl.ts,tfl.subSlot,em.email_id,container_special_con,total_tues,special_billing_status, crr_no " + 
							"		 from TEMP_FLS_SLOT_MAIL3 tfl " + 
							"		 inner join employee_master em on em.emp_name = tfl.created_by where pol= ?  and quotation_no is null";
				PreparedStatement pst3 = conn.prepareStatement(finalquery);
				pst3.setString(1, rsEmail.getString(1));

				ResultSet rs3 = pst3.executeQuery();
				createEmail(rs3, date,conn,rsEmail.getString(1));
			}
			
			 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Booking Created WithOut Quotation PortWise scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;

		}finally{
			conn.close();
		}
	}

	private static String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}


	public static void  createEmail(ResultSet rs3, String date, Connection conn, String port)
			throws Exception {
		try{
		Email email = new Email();
		email.setBookingrequest(true);
		String[] cc = {"Makhdoom@marsaocean.com"};
		email.setCcEmailAddress(cc);
		StringBuffer sb = new StringBuffer();
		StringBuffer sbNew = new StringBuffer();
		int count = 0;
		String countQuery = "SELECT count(*) from TEMP_FLS_SLOT_MAIL3 tfl " + 
				"		 inner join employee_master em on em.emp_name = tfl.created_by where pol= ?  and quotation_no is null ";
		PreparedStatement pst1 = conn.prepareStatement(countQuery);
		pst1.setString(1, port);

		ResultSet rs1 = pst1.executeQuery();

		while (rs1.next()) {
			count = rs1.getInt("count") ;
		}
		String pol="";
		String empMail="";
		if (count>0) {
			sb.append("<html><body>");
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "The following Bookings are Created but quotation not yet created in the system</b></FONT></td></tr></TABLE><br> ");

			sb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TEUS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE_HUB</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special Container Available Remarks</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ONE OFF STATUS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CRR NO</b></font></TD>"
							+ "</TR>");



			while (rs3.next()) {

				  sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("vessel")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("service")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pol")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("fpod")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("MLO")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("subslot")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("total_tues")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("created_by")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("CREATED_DATE")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage_hub")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("ts")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("container_special_con")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("special_billing_status")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("crr_no")
							 + "</font></TD></TR>");

				  pol = rs3.getString("pol") ;
				  empMail = rs3.getString("email_id") ;
				  
				}
		sb.append("</table></body></html>");
		}

		int count1 = 0;
		String countQuery1 = "SELECT count(*) from TEMP_FLS_SLOT_MAIL3 tfl " + 
				"		 inner join employee_master em on em.emp_name = tfl.created_by where pol= ? and quotation_no is not null and null_or_empty(remarks)=false ";
		PreparedStatement pst2 = conn.prepareStatement(countQuery1);
		pst2.setString(1, port);

		ResultSet rs2 = pst2.executeQuery();

		while (rs2.next()) {
			count1 = rs2.getInt("count") ;
		}
		if (count1>0) {
		sbNew = createEmailNew(port, date, conn);
		sb.append(sbNew);
		String finalquery = "SELECT DISTINCT tfl.vessel, tfl.voyage, tfl.service, tfl.pol, tfl.pod,    tfl.mlo, tfl.voyage_hub, tfl.created_by,to_char(tfl.created_date,'dd/mm/yyyy') created_date,  tfl.fpod,tfl.ts,tfl.subSlot,em.email_id,quotation_no,book_dtl_id,oog_charge,imco_charge,flexi_charge,reefer_charge,remarks,total_tues " + 
				"		 from TEMP_FLS_SLOT_MAIL3 tfl " + 
				"		 inner join employee_master em on em.emp_name = tfl.created_by where pol= ? and quotation_no is not null and null_or_empty(remarks)=false ";
		PreparedStatement pst3 = conn.prepareStatement(finalquery);
		pst3.setString(1, port);

		ResultSet rs4 = pst3.executeQuery();

		while (rs4.next()) {
			  pol = rs4.getString("pol") ;
			  empMail = rs4.getString("email_id") ;			
		}
		}
			String from = "appsupport@marsaocean.com";


		String toEmail="";
		String getemailquery = " select email from email_bank_service inner join port_master on port_code=sector_code where port_code= '"+pol+"'  " ;
		PreparedStatement psEmail1 =  conn.prepareStatement(getemailquery);
		ResultSet rsEmail1 = psEmail1.executeQuery();
		while (rsEmail1.next()) {
			toEmail = 	rsEmail1.getString("email");
		}

		if("".equalsIgnoreCase(toEmail)){
			toEmail = empMail ;
		}

		if (pol.equalsIgnoreCase("PICT") || pol.equalsIgnoreCase("KICT") || pol.equalsIgnoreCase("SAPT") || pol.equalsIgnoreCase("QICT")) {
			if("".equalsIgnoreCase(toEmail)){
				toEmail = "gopi@paragondynamics.in,Makhdoom@marsaocean.com" ;
			} else {
				toEmail = toEmail + ", gopi@paragondynamics.in,Makhdoom@marsaocean.com" ;
			}
		}
		
		
		String[] value = getMailIdSeparate(toEmail) ;
		
		ArrayList<String> toMailAddress1 = new ArrayList<>();
//		toMailAddress1.add("support@paragondynamics.in");
//        System.out.println(toMailAddress1);
        
        Collections.addAll(toMailAddress1, value);
        
        String[] toMailAddress=toMailAddress1.toArray(new String[0]);

//        System.out.println(Arrays.toString(toMailAddress));
	

			/* 	if("SINGAPORE".equalsIgnoreCase(location)){
				String toCCMailIds = "sales@paragondynamics.in.sg,support@paragondynamics.in";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
					email.setCcEmailAddress(ccEmailAddress);
				}else{*/
				String toCCMailIds = "";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
//				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
				// 	email.setCcEmailAddress(ccEmailAddress);
			//	}

				email.setFromEmailAddress(from);
				 email.setToEmailAddress(toMailAddress);
				email.setBodyHtml(sb.toString());
				String[] bccMail = { "support@paragondynamics.in"  };
				email.setBccEmailAddress(bccMail);
				email.setSubject("Booking Created Without Valid Quotation for (MARSALINER) -"+pol);

				if (count>0 || count1>0) {
					sendMail(email, "");
				}
				String finalstring="";
				for (int i = 0; i<toMailAddress.length; i++) {
					finalstring += toMailAddress[i]+",";
					}
				finalstring = finalstring.substring(0,finalstring.length()-1);
//				System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

  			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
			" values (?,?,?,?,now()) ";

			 PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			 pstInsert.setString(1, email.getSubject());
			 pstInsert.setString(2, email.getFromEmailAddress());
		     pstInsert.setString(3, finalstring);
			 pstInsert.setString(4, "N");
			 int affectedRows = pstInsert.executeUpdate();
//			 System.out.println(affectedRows + " row(s) affected !!");
			 pstInsert.close();

		}catch(Exception e){
			e.printStackTrace();
		}
	}


	public static StringBuffer  createEmailNew(String port, String date, Connection conn)
			throws Exception {
		StringBuffer sb = new StringBuffer();
		try{
			String finalquery = "SELECT DISTINCT tfl.vessel, tfl.voyage, tfl.service, tfl.pol, tfl.pod,    tfl.mlo, tfl.voyage_hub, tfl.created_by,to_char(tfl.created_date,'dd/mm/yyyy') created_date,  tfl.fpod,tfl.ts,tfl.subSlot,em.email_id,quotation_no,book_dtl_id,oog_check,imco_check,flexi_check,reefer_check,oog_charge,imco_charge,flexi_charge,reefer_charge,remarks,container_special_con,total_tues,special_billing_status " + 
					"		 from TEMP_FLS_SLOT_MAIL3 tfl " + 
					"		 inner join employee_master em on em.emp_name = tfl.created_by where pol= ? and quotation_no is not null  and null_or_empty(remarks)=false ";
			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			pst3.setString(1, port);

			ResultSet rs3 = pst3.executeQuery();
	
			sb.append("<br><br><html><body>");
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "The following Bookings are Created with quotation and missing surcharge details.</b></FONT></td></tr></TABLE><br> ");

			sb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TEUS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE_HUB</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TS</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>Remarks</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>Special Container Available Remarks</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>Quotation No</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>ONE OFF STATUS</b></font></TD>"
							+ "</TR>");

			while (rs3.next()) {
				/*
				 * String remarks = ""; if (rs3.getBoolean("oog_check") &&
				 * rs3.getString("oog_charge").equalsIgnoreCase("NO")) { remarks
				 * +=
				 * "OOG Container Available & OOG Surcharge not available <br>";
				 * } if (rs3.getBoolean("imco_check") &&
				 * rs3.getString("imco_charge").equalsIgnoreCase("NO")) {
				 * remarks +=
				 * "DG Container Available & DG Surcharge not available <br>"; }
				 * if (rs3.getBoolean("flexi_check") &&
				 * rs3.getString("flexi_charge").equalsIgnoreCase("NO")) {
				 * remarks +=
				 * "FLEXI Container Available & FLEXI Surcharge not available <br>"
				 * ; } if (rs3.getBoolean("reefer_check") &&
				 * rs3.getString("reefer_charge").equalsIgnoreCase("NO")) {
				 * remarks +=
				 * "REEFER Container Available & REEFER Surcharge not available"
				 * ; }
				 */
				  sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("vessel")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("service")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pol")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("fpod")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("MLO")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("subslot")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("total_tues")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("created_by")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("CREATED_DATE")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage_hub")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("ts")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("remarks")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("container_special_con")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("quotation_no")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("special_billing_status")
							 + "</font></TD></TR>");
				  
				}

		sb.append("</table></body></html>");

		}catch(Exception e){
			e.printStackTrace();
		}
		return sb;
	}



}