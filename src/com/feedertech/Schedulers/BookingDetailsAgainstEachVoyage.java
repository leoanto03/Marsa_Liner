package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.salesmktg.bksummary.BookingSummary;
import com.feedertech.salesmktg.bksummary.BookingSummaryResultBean;
import com.feedertech.salesmktg.bksummary.BookingSummaryService;

@Component("BookingDetailsAgainstEachVoyage")
public class BookingDetailsAgainstEachVoyage {

	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy");

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ServletContext context;

	@Autowired
	private BookingSummaryService bookingSummaryService;

	private static String scheduleId;

	@Value("${scheduler.BookingDetailsAgainstEachVoyage}")
	public void setScheduleId(String val) {
		BookingDetailsAgainstEachVoyage.scheduleId = val;
	}

	public void runScheduleMethod() throws Exception {

		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String schedularSeqId = null;
		BookingSummaryResultBean rBean = new BookingSummaryResultBean();

		try {

			System.out.println("Method BookingDetailsAgainstEachVoyage48Hrs Calling START .................." + dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = pgConn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

				PreparedStatement pslSeq = pgConn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Booking Details Against Each Voyage Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			Email email = new Email();

//			String checkQuery = "select coalesce(to_char(get_sailing_date(vp.voyage_id, from_port_id, port_sequence::text),'dd/mm/yyyy'),'-') dateprm,vp.voyage_id,from_port_id,port_sequence, "
//					+ " case when (select count(*) from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id = brd.book_req_id where brh.voyage_no = vp.voyage_id "
//					+ " and brd.pol= from_port_id and brd.polseq = port_sequence)>0 then true else false end as bookcount " + " from voyage_port vp "
//					+ " left join voyage v on v.voyage_id = vp.voyage_id "
//					+ " where to_char(get_sailing_date(vp.voyage_id, from_port_id, port_sequence::text),'dd/mm/yyyy') in (select to_char(t_month,'dd/mm/yyyy') from generate_series(to_char(current_date,'yyyy-mm-dd')::date,to_char(current_date+interval '48 hours','yyyy-mm-dd')::date,'48 hours') as t_month) "
//					+ " and v.sector_id in ('ECS 2') and to_char(get_sailing_date(vp.voyage_id, from_port_id, port_sequence::text),'dd/mm/yyyy') <> to_char(current_date,'dd/mm/yyyy') ";

			String checkQuery = "with dd as ( "
					+ " select t_month::date from generate_series(to_char(current_date,'yyyy-mm-dd')::date,to_char(current_date+interval '48 hours','yyyy-mm-dd')::date,'48 hours') as t_month "
					+ " ) "
					+ " select to_char(dd.t_month,'dd/mm/yyyy') dateprm,coalesce(vp.voyage_id,'-') voyage_id,coalesce(from_port_id,'-') from_port_id,coalesce(port_sequence::text,'-') port_sequence, case when (select count(*) from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id = brd.book_req_id where brh.voyage_no = vp.voyage_id and brd.pol= from_port_id and brd.polseq = port_sequence)>0 then true else false end as bookcount  "
					+ " from dd left join voyage_port vp on eta::date = dd.t_month::date  "
					+ " left join voyage v on v.voyage_id = vp.voyage_id  "
					+ " where  v.sector_id in ('ECS 2') and vp.is_next_voyage in ('N')  "
					+ " order by port_sequence asc";
			
			List<Map<String, Object>> checkrows = jdbcTemplate.queryForList(checkQuery);

			if (!checkrows.isEmpty()) {
				
			for (Map crow : checkrows) {
				
				 Date currentDate = new Date();

				String formattedDate = dateTimeFormat.format(currentDate);

				if(!formattedDate.equalsIgnoreCase(crow.get("dateprm").toString())) {

					if (Boolean.parseBoolean(crow.get("bookcount").toString())) {

						String listQuery = "select distinct bh.voyage_no as voyage_no,bh.vessel_id as vessel,v.sector_id,bd.pol,bd.polseq,bd.created_by,emp.email_id  "
								+ " from  BOOKING_REQUEST_DETAIL bd  " + " INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID left join voyage_port vp on vp.voyage_id = bh.voyage_no and vp.from_port_id = bd.pol and vp.port_sequence::text = bd.polseq::text "
								+ " join voyage v on v.voyage_id = bh.voyage_no " + " left join employee_master emp on emp.emp_id = bd.created_by "
								+ " where  v.sector_id in ('ECS 2') and to_char(vp.eta,'dd/mm/yyyy') = to_char((current_date + interval '2 days'),'dd/mm/yyyy') and vp.is_next_voyage in ('N') ";

						List<Map<String, Object>> rows = jdbcTemplate.queryForList(listQuery);

						for (Map row : rows) {

							BookingSummary bookingSummary = new BookingSummary();

							List<String> pollist = new ArrayList<>();
							List<String> podlist = new ArrayList<>();
							List<String> fpodlist = new ArrayList<>();
							pollist.add(row.get("polseq").toString() + "-" + row.get("pol").toString());

							bookingSummary.setVoyageNo(row.get("voyage_no").toString());
							bookingSummary.setVesselName(row.get("vessel").toString());
							bookingSummary.setSectorId(row.get("sector_id").toString());
							bookingSummary.setPolMultiSelectList(pollist);
							bookingSummary.setPodMultiSelectList(podlist);
							bookingSummary.setFpodMultiSelectList(fpodlist);
							bookingSummary.setSlot("");
							bookingSummary.setStack("");
							bookingSummary.setSubSlot("");

							rBean.setHeaderDetails(bookingSummary);
							rBean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "bookingSummary.xml"));
							rBean.setlBookingSummary(bookingSummaryService.getBookingSummaryReportSchedule(bookingSummary));
							rBean.setGrandReportList(bookingSummaryService.grandReportListSchedule(bookingSummary));
							rBean.setSlotSet(rBean.getGrandReportList().getSlotSet());
							rBean.setResultList(rBean.getGrandReportList().getResultList());

							bookingSummaryService.excellexport(rBean, ConfigurationProps.exportFilesPath, "Booking_Details_(CBF)_48--" + row.get("voyage_no").toString(),
									"Schedule");
							String pathName = ConfigurationProps.exportFilesPath + "/Booking_Details_(CBF)_48--" + row.get("voyage_no").toString() + ".xlsx";

							String from = "support@paragondynamics.in";
							email.setFromEmailAddress(from);
//							String[] to = { "sathiyamoorthy@paragondynamics.in" };
							 String[] to = { "appsupport@marsaocean.com,leo@paragondynamics.in" };
							 String[] cc = { "support@paragondynamics.in" };
							email.setToEmailAddress(to);
							 email.setCcEmailAddress(cc);
							email.setSubject("Booking Details (CBF) 48 Hrs @Voyage" + row.get("voyage_no").toString() + "- @POL - " + row.get("pol").toString());

							StringBuffer st = new StringBuffer();

							st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
							st.append("\n\n\n Thanks,\n Team - marsashipping");

							email.setBodyText(st.toString());

							MailUtility.sendMail(email, pathName);

						}
					} else {

						Date currentDate1 = new Date();

						// Create a Calendar instance and set it to the current
						// date
						Calendar calendar = Calendar.getInstance();
						calendar.setTime(currentDate1);
						// Add 2 days to the current date
						calendar.add(Calendar.DAY_OF_MONTH, 2);
						// Get the new date after adding 2 days
						Date newDate = calendar.getTime();

						String formattedDate1 = dateTimeFormat.format(newDate);

						String from = "support@paragondynamics.in";
						email.setFromEmailAddress(from);
//						String[] to = { "sathiyamoorthy@paragondynamics.in" };
						 String[] to = { "appsupport@marsaocean.com,leo@paragondynamics.in" };
						 String[] cc = { "support@paragondynamics.in" };
						email.setToEmailAddress(to);
						 email.setCcEmailAddress(cc);
						email.setSubject("Booking Details (CBF) 48 Hrs voyage @" + crow.get("voyage_id").toString() + "- @POL - " + crow.get("from_port_id").toString());

						StringBuffer st = new StringBuffer();

						st.append("No Booking Details available for the Date - " + formattedDate1);
						st.append("\n\n\n Thanks,\n Team - marsashipping");

						email.setBodyText(st.toString());

						MailUtility.sendMail(email, "");

					}
				}  else {

					 currentDate = new Date();
					
					 // Create a Calendar instance and set it to the current  date
					 Calendar calendar = Calendar.getInstance();
					 calendar.setTime(currentDate);
					 // Add 2 days to the current date
					 calendar.add(Calendar.DAY_OF_MONTH, 2);
					 // Get the new date after adding 2 days
					 Date newDate = calendar.getTime();
					
					 formattedDate = dateTimeFormat.format(newDate);

					String from = "support@paragondynamics.in";
					email.setFromEmailAddress(from);
//					String[] to = { "sathiyamoorthy@paragondynamics.in" };
					 String[] to = { "support@paragondynamics.in" };
//					 String[] cc = { "support@paragondynamics.in" };
					email.setToEmailAddress(to);
//					 email.setCcEmailAddress(cc);
					email.setSubject("Bookings Details (CBF) - No sailings for the date @" + formattedDate + " (MARSALINER)");

					StringBuffer st = new StringBuffer();

					st.append("Bookings Details (CBF) - No sailings for the date @" + formattedDate);
					st.append("\n\n\n Thanks,\n Team - marsashipping");

					email.setBodyText(st.toString());

					MailUtility.sendMail(email, "");

				}
				

			}
			
			} else {

				 Date currentDate = new Date();
				
				 // Create a Calendar instance and set it to the current  date
				 Calendar calendar = Calendar.getInstance();
				 calendar.setTime(currentDate);
				 // Add 2 days to the current date
				 calendar.add(Calendar.DAY_OF_MONTH, 2);
				 // Get the new date after adding 2 days
				 Date newDate = calendar.getTime();
				
				 String formattedDate = dateTimeFormat.format(newDate);

				String from = "support@paragondynamics.in";
				email.setFromEmailAddress(from);
 				 String[] to = { "support@paragondynamics.in" };
 				email.setToEmailAddress(to);
 				email.setSubject("Bookings Details (CBF) - No sailings for the date @" + formattedDate + " (MARSALINER)");

				StringBuffer st = new StringBuffer();

				st.append("Bookings Details (CBF) - No sailings for the date @" + formattedDate);
				st.append("\n\n\n Thanks,\n Team - marsashipping");

				email.setBodyText(st.toString());

				MailUtility.sendMail(email, "");

			}

			System.out.println("Method BookingDetailsAgainstEachVoyage48hrs Calling END .................." + dateTimeFormat.format(new Date()));

			runScheduleMethod24Hrs(pgConn);

			psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Booking Details Against Each Voyage end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
		} finally {
			try {
				if (pgConn != null && !pgConn.isClosed()) {
					if (pgPreStatement != null) {
						pgPreStatement.close();
					}
					pgConn.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}

	public void runScheduleMethod24Hrs(Connection pgConn) throws Exception {

		BookingSummaryResultBean rBean = new BookingSummaryResultBean();

		try {

			System.out.println("Method BookingDetailsAgainstEachVoyage24hrs Calling START .................." + dateTimeFormat.format(new Date()));

			Email email = new Email();

//			String checkQuery = "select coalesce(to_char(get_sailing_date(vp.voyage_id, from_port_id, port_sequence::text),'dd/mm/yyyy'),'-') dateprm,vp.voyage_id,from_port_id,port_sequence, "
//					+ " case when (select count(*) from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id = brd.book_req_id where brh.voyage_no = vp.voyage_id "
//					+ " and brd.pol= from_port_id and brd.polseq = port_sequence)>0 then true else false end as bookcount " + " from voyage_port vp "
//					+ " left join voyage v on v.voyage_id = vp.voyage_id "
//					+ " where to_char(get_sailing_date(vp.voyage_id, from_port_id, port_sequence::text),'dd/mm/yyyy') in (select to_char(t_month,'dd/mm/yyyy') from generate_series(to_char(current_date,'yyyy-mm-dd')::date,to_char(current_date+interval '24 hours','yyyy-mm-dd')::date,'24 hours') as t_month) "
//					+ " and v.sector_id in ('ECS 2') and to_char(get_sailing_date(vp.voyage_id, from_port_id, port_sequence::text),'dd/mm/yyyy') <> to_char(current_date,'dd/mm/yyyy') ";

			String checkQuery = "with dd as ( "
					+ " select t_month::date from generate_series(to_char(current_date,'yyyy-mm-dd')::date,to_char(current_date+interval '24 hours','yyyy-mm-dd')::date,'24 hours') as t_month "
					+ " ) "
					+ " select to_char(dd.t_month,'dd/mm/yyyy') dateprm,coalesce(vp.voyage_id,'-') voyage_id,coalesce(from_port_id,'-') from_port_id,coalesce(port_sequence::text,'-') port_sequence, case when (select count(*) from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id = brd.book_req_id where brh.voyage_no = vp.voyage_id and brd.pol= from_port_id and brd.polseq = port_sequence)>0 then true else false end as bookcount  "
					+ " from dd left join voyage_port vp on eta::date = dd.t_month::date  "
					+ " left join voyage v on v.voyage_id = vp.voyage_id  "
					+ " where  v.sector_id in ('ECS 2') and vp.is_next_voyage in ('N') "
					+ " order by port_sequence asc";
			
			List<Map<String, Object>> checkrows = jdbcTemplate.queryForList(checkQuery);

			if (!checkrows.isEmpty()) {

				for (Map crow : checkrows) {
					
					Date currentDate = new Date();

					String formattedDate = dateTimeFormat.format(currentDate);

					if(!formattedDate.equalsIgnoreCase(crow.get("dateprm").toString())) {

					if (Boolean.parseBoolean(crow.get("bookcount").toString())) {

						String listQuery = "select distinct bh.voyage_no as voyage_no,bh.vessel_id as vessel,v.sector_id,bd.pol,bd.polseq,bd.created_by,emp.email_id  "
								+ " from  BOOKING_REQUEST_DETAIL bd  " + " INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID left join voyage_port vp on vp.voyage_id = bh.voyage_no and vp.from_port_id = bd.pol and vp.port_sequence::text = bd.polseq::text "
								+ " join voyage v on v.voyage_id = bh.voyage_no " + " left join employee_master emp on emp.emp_id = bd.created_by "
								+ " where  v.sector_id in ('ECS 2') and to_char(vp.eta,'dd/mm/yyyy') = to_char((current_date + interval '1 days'),'dd/mm/yyyy') and vp.is_next_voyage in ('N') ";

						List<Map<String, Object>> rows = jdbcTemplate.queryForList(listQuery);

						for (Map row : rows) {

							BookingSummary bookingSummary = new BookingSummary();

							List<String> pollist = new ArrayList<>();
							List<String> podlist = new ArrayList<>();
							List<String> fpodlist = new ArrayList<>();
							pollist.add(row.get("polseq").toString() + "-" + row.get("pol").toString());

							bookingSummary.setVoyageNo(row.get("voyage_no").toString());
							bookingSummary.setVesselName(row.get("vessel").toString());
							bookingSummary.setSectorId(row.get("sector_id").toString());
							bookingSummary.setPolMultiSelectList(pollist);
							bookingSummary.setPodMultiSelectList(podlist);
							bookingSummary.setFpodMultiSelectList(fpodlist);
							bookingSummary.setSlot("");
							bookingSummary.setStack("");
							bookingSummary.setSubSlot("");

							rBean.setHeaderDetails(bookingSummary);
							rBean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "bookingSummary.xml"));
							rBean.setlBookingSummary(bookingSummaryService.getBookingSummaryReportSchedule(bookingSummary));
							rBean.setGrandReportList(bookingSummaryService.grandReportListSchedule(bookingSummary));
							rBean.setSlotSet(rBean.getGrandReportList().getSlotSet());
							rBean.setResultList(rBean.getGrandReportList().getResultList());

							bookingSummaryService.excellexport(rBean, ConfigurationProps.exportFilesPath, "Booking_Details_(CBF)_24--" + row.get("voyage_no").toString(),
									"Schedule");
							String pathName = ConfigurationProps.exportFilesPath + "/Booking_Details_(CBF)_24--" + row.get("voyage_no").toString() + ".xlsx";

							String from = "support@paragondynamics.in";
							email.setFromEmailAddress(from);
 							 String[] to = { "appsupport@marsaocean.com,leo@paragondynamics.in" };
							 String[] cc = { "support@paragondynamics.in" };
							email.setToEmailAddress(to);
							 email.setCcEmailAddress(cc);
							email.setSubject("Booking Details (CBF) 24 Hrs @Voyage" + row.get("voyage_no").toString() + "- @POL - " + row.get("pol").toString());

							StringBuffer st = new StringBuffer();

							st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
							st.append("\n\n\n Thanks,\n Team - marsashipping");

							email.setBodyText(st.toString());

							MailUtility.sendMail(email, pathName);

						}
					} else {

						Date currentDate1 = new Date();

						// Create a Calendar instance and set it to the current
						// date
						Calendar calendar = Calendar.getInstance();
						calendar.setTime(currentDate1);
						// Add 2 days to the current date
						calendar.add(Calendar.DAY_OF_MONTH, 1);
						// Get the new date after adding 1 days
						Date newDate = calendar.getTime();

						String formattedDate1 = dateTimeFormat.format(newDate);

						String from = "support@paragondynamics.in";
						email.setFromEmailAddress(from);
 						 String[] to = { "appsupport@marsaocean.com,leo@paragondynamics.in" };
						 String[] cc = { "support@paragondynamics.in" };
						email.setToEmailAddress(to);
						 email.setCcEmailAddress(cc);
						email.setSubject("Booking Details (CBF) 24 Hrs voyage @" + crow.get("voyage_id").toString() + "- @POL - " + crow.get("from_port_id").toString());

						StringBuffer st = new StringBuffer();

						st.append("No Booking Details available for the Date - " + formattedDate1);
						st.append("\n\n\n Thanks,\n Team - marsashipping");

						email.setBodyText(st.toString());

						MailUtility.sendMail(email, "");

					}
					} else {

						currentDate = new Date();

						// Create a Calendar instance and set it to the current date
						Calendar calendar = Calendar.getInstance();
						calendar.setTime(currentDate);
						// Add 2 days to the current date
						calendar.add(Calendar.DAY_OF_MONTH, 1);
						// Get the new date after adding 1 days
						Date newDate = calendar.getTime();

						formattedDate = dateTimeFormat.format(newDate);

						String from = "support@paragondynamics.in";
						email.setFromEmailAddress(from);
						String[] to = { "support@paragondynamics.in" };
						email.setToEmailAddress(to);
//						 email.setCcEmailAddress(cc);
						email.setSubject("Bookings Details (CBF) - No sailings for the date @" + formattedDate + " (MARSALINER)");

						StringBuffer st = new StringBuffer();

						st.append("Bookings Details (CBF) - No sailings for the date @" + formattedDate);
						st.append("\n\n\n Thanks,\n Team - marsashipping");

						email.setBodyText(st.toString());

						MailUtility.sendMail(email, "");

					}

				}

			} else {

				Date currentDate = new Date();

				// Create a Calendar instance and set it to the current date
				Calendar calendar = Calendar.getInstance();
				calendar.setTime(currentDate);
				// Add 2 days to the current date
				calendar.add(Calendar.DAY_OF_MONTH, 1);
				// Get the new date after adding 1 days
				Date newDate = calendar.getTime();

				String formattedDate = dateTimeFormat.format(newDate);

				String from = "support@paragondynamics.in";
				email.setFromEmailAddress(from);
				String[] to = { "support@paragondynamics.in" };

				email.setToEmailAddress(to);
//				 email.setCcEmailAddress(cc);
				email.setSubject("Bookings Details (CBF) - No sailings for the date @" + formattedDate + " (MARSALINER)");

				StringBuffer st = new StringBuffer();

				st.append("Bookings Details (CBF) - No sailings for the date @" + formattedDate);
				st.append("\n\n\n Thanks,\n Team - marsashipping");

				email.setBodyText(st.toString());

				MailUtility.sendMail(email, "");

			}

			System.out.println("Method BookingDetailsAgainstEachVoyage24hrs Calling END .................." + dateTimeFormat.format(new Date()));

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
