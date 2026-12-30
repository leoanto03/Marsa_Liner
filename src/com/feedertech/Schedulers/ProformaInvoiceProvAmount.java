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
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.proformaInvoiceAmount.ProformaInvoiceAmountQueryUtil;
import com.feedertech.finance.invoice.proformaInvoiceAmount.ProformaInvoiceAmountService;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateService;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationList;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("ProformaInvoiceProvAmount")
@Async
public class ProformaInvoiceProvAmount {

	private static String scheduleId;

	@Value("${scheduler.ProformaInvoiceProvAmount}")
	public void setScheduleId(String val) {
		ProformaInvoiceProvAmount.scheduleId = val;
	}

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	ProformaInvoiceAmountService proformaInvoiceAmountService;

	@Autowired
	ProformaInvoiceGenerateService invoiceGenerateService;

	public void runScheduleJob() throws Exception {

		Connection conn = null;
		StringBuffer st = new StringBuffer();
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		try {

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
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

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "ProformaInvoiceProvAmount");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			try {

				String userId = "M001";
				ProformaInvoiceGenerationList generateList = new ProformaInvoiceGenerationList();
				ProformaInvoiceGenerationList invoiceList = new ProformaInvoiceGenerationList();
				
				DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");
		        System.out.println("ProformaInvoiceProvAmount Start:"+FILE_DATE_FORMAT.format(new Date()));
				
				List<Map<String, Object>> bookingList = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.BookingList);
				
				System.out.println("ProformaInvoiceProvAmount End:"+FILE_DATE_FORMAT.format(new Date()));
				
				System.out.println("ProformaInvoiceProvAmount Start:"+FILE_DATE_FORMAT.format(new Date()));
				
				for (Map<String, Object> row : bookingList) {

					generateList.setSubmitBlno(row.get("book_dtl_id").toString());
					generateList.setQuotationNo(row.get("quotation_no").toString());
					generateList.setSubmitVessel(row.get("vessel_id").toString());
					generateList.setSubmitVoyageId(row.get("voyage_id").toString());
					generateList.setSubmitPol(row.get("pol").toString());
					generateList.setSubmitPod(row.get("pod").toString());
					generateList.setSubmitMlo(row.get("mlo").toString());

				
				String comanycode = invoiceGenerateService.getcompcodebyVoyage(generateList.getSubmitVoyageId());
				
				generateList.setCompanyCode(comanycode);

				invoiceList = proformaInvoiceAmountService.showListOfInvoice(generateList, userId,generateList.getSubmitVoyageId(),generateList.getSubmitVessel(),  comanycode, "M");
				}
				System.out.println("ProformaInvoiceProvAmount End:"+FILE_DATE_FORMAT.format(new Date()));

			} catch (Exception e) {
				e.printStackTrace();
			}
			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "ProformaInvoiceProvAmount");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();

			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

	}

}
