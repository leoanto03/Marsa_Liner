package com.feedertech.Schedulers.BunkerPlattsDifferenceScheduler;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.IsoFields;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.Schedulers.SchedularSummary;
import com.feedertech.commercial.bunkerPlatt.BunkerPlatts;
import com.feedertech.commercial.bunkerPlatt.BunkerPlattsQueryUtil;
import com.feedertech.commercial.bunkerPlatt.BunkerPlattsResultBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("BunkerPlattsDifferenceNotification")
@Async
public class BunkerPlattsDifferenceNotification extends MailUtility{
	private static String scheduleId;

	@Value("${scheduler.bunkerPlattsScheduler}")
	public void setScheduleId(String val) {
		BunkerPlattsDifferenceNotification.scheduleId = val;
	}

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;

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
			psl.setString(2, "Bunker Platts Difference Notification scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;
			PreparedStatement pst = null;
			
			String date = null;
			String month = null;
			String year = null;
			String fullDate = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(b2.from_date,'dd/mm/yyyy') as fromdate, TO_CHAR(b2.from_date, 'DD') date,TO_CHAR(b2.from_date, 'Mon') AS month_name,TO_CHAR(b2.from_date, 'YYYY') AS year "
					+ "from bunker_platts b2,(select * from bunker_platts b1) b1 where b2.port =b1.port and b2.from_date>b1.from_date "
					+ "order by b2.from_date desc limit 1");
			ResultSet	rsw = ps2.executeQuery();
			while (rsw.next()) {
				fullDate = rsw.getString(1);
				date = rsw.getString(2);
				month = rsw.getString(3);
				year = rsw.getString(4);
			}
			rsw.close();
			ps2.close();

			BunkerPlattsResultBean Bean = new BunkerPlattsResultBean();
			String condition = " and 1=1 and from_date::date in (select b2.from_date::date from bunker_platts b2,(select * from bunker_platts b1) b1 where b2.port =b1.port and b2.from_date>b1.from_date order by b2.from_date desc limit 1)";
			condition += " group by from_date  order by from_date desc ";
			Bean.setDataList(jdbcTemplate.query(BunkerPlattsQueryUtil.GET_TENDER_LIST_NEW_WITH_DIFFERENCE + condition, new BeanPropertyRowMapper<>(BunkerPlatts.class)));
		    
			for (BunkerPlatts beanInn : Bean.getDataList()) {
				if (beanInn.getPort().contains("-")) {
					String[] portValues = beanInn.getPort().split("-");
					String[] lowSulphur = beanInn.getLowsulphur().split("-");
					String[] mgSulphur = beanInn.getMgsulphur().split("-");
					String[] mgoHighSulphur = beanInn.getMgohighsulphur().split("-");
					String[] highSulphur = beanInn.getHighsulphur().split("-");
					String[] mopsSulphur = beanInn.getMopssulphur().split("-");

					String[] lowSulphurDiff = beanInn.getLowsulphurDiff().split("#");
					String[] mgSulphurDiff = beanInn.getMgsulphurDiff().split("#");
					String[] mgoHighSulphurDiff = beanInn.getMgohighsulphurDiff().split("#");
					String[] highSulphurDiff = beanInn.getHighsulphurDiff().split("#");
					String[] mopsSulphurDiff = beanInn.getMopssulphurDiff().split("#");
					String[] mopsSulphurPrevValue = beanInn.getMopssulphurPrevValue().split("#");
					for (int i=0; i<portValues.length; i++) {
						if (portValues[i].equalsIgnoreCase("AEFUJ")) {
							beanInn.setVlsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsFUJ(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsFUJPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("SGSIN")) {
							beanInn.setVlsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsSIN(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsSINPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("INNSA")) {
							beanInn.setVlsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsMUM(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsMUMPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("LKCMB")) {
							beanInn.setVlsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsCOL(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsCOLPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("ESALG")) {
							beanInn.setVlsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoALG(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoALG(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsALG(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsALGPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("GIGIB")) {
							beanInn.setVlsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsGIB(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsGIBPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("INCOK")) {
							beanInn.setVlsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoINC(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));
							beanInn.setMgoINC(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphur[i].toString())));
							beanInn.setHsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(highSulphur[i].toString())));
							beanInn.setMopsINC(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphur[i].toString())));

							beanInn.setVlsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
							beanInn.setMgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgoHighSulphurDiff[i].toString())));
							beanInn.setHsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(highSulphurDiff[i].toString())));
							beanInn.setMopsINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurDiff[i].toString())));
							beanInn.setMopsINCPrevValue(Double.valueOf(CommonUtil.returnZeroForNull(mopsSulphurPrevValue[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("GRPIR")) {
							beanInn.setVlsfoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));

							beanInn.setVlsfoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
						} else if (portValues[i].equalsIgnoreCase("TGLFW")) {
							beanInn.setVlsfoLOME(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphur[i].toString())));
							beanInn.setLsmgoLOME(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphur[i].toString())));

							beanInn.setVlsfoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(lowSulphurDiff[i].toString())));
							beanInn.setLsmgoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(mgSulphurDiff[i].toString())));
						}
					}					
				} else {
					if (beanInn.getPort().equalsIgnoreCase("AEFUJ")) {
						beanInn.setVlsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFUJ(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsFUJDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("SGSIN")) {
						beanInn.setVlsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSIN(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsSINDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("INNSA")) {
						beanInn.setVlsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMUM(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsMUMDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("LKCMB")) {
						beanInn.setVlsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCOL(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsCOLDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("ESALG")) {
						beanInn.setVlsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsALG(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsALGDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("GIGIB")) {
						beanInn.setVlsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGIB(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsGIBDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("INCOK")) {
						beanInn.setVlsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsINC(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));

						beanInn.setVlsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));
						beanInn.setMgoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgohighsulphur().toString())));
						beanInn.setHsfoINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getHighsulphur().toString())));
						beanInn.setMopsINCDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMopssulphur().toString())));
					} else if (beanInn.getPort().equalsIgnoreCase("GRPIR")) {
						beanInn.setVlsfoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoPIRAE(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));

						beanInn.setVlsfoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoPIRAEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));					
					} else if (beanInn.getPort().equalsIgnoreCase("TGLFW")) {
						beanInn.setVlsfoLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLOME(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));

						beanInn.setVlsfoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getLowsulphur().toString())));
						beanInn.setLsmgoLOMEDiff(Double.valueOf(CommonUtil.returnZeroForNull(beanInn.getMgsulphur().toString())));					
					}
				}
			}
			
			Email email = new Email();

			Integer jea1Value = 0;
			Integer jea2Value = 0;
			Integer jeddahValue = 0;
			Integer cochinValue = 0;
			Integer vizagValue = 0;
			Integer cochinPerc = 0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select term_deal_jea1,term_deal_jea2,term_deal_jeddah,cochin_duty_paid,vizag_duty_paid,cochin_duty_paid_per "
					+ " from bunker_platts_special_calculation bpsc where bpsc.port='PSA' and to_date(?,'DD/MM/YYYY') between from_date and to_date",new Object[] { fullDate });
			for (Map<String, Object> row : rows) {
				jea1Value = Integer.parseInt(row.get("term_deal_jea1").toString());
				jea2Value = Integer.parseInt(row.get("term_deal_jea2").toString());
				jeddahValue = Integer.parseInt(row.get("term_deal_jeddah").toString());
				cochinValue = Integer.parseInt(row.get("cochin_duty_paid").toString());
				vizagValue = Integer.parseInt(row.get("vizag_duty_paid").toString());
				cochinPerc = Integer.parseInt(row.get("cochin_duty_paid_per").toString());
			}
			
			boolean flag = false;
			DecimalFormat f = new DecimalFormat("##.00");
			for (BunkerPlatts beanInn : Bean.getDataList()) {
				Double incokMops = 0.0;
				Double incokvizagMops = 0.0;
				Double incokPreValMops = 0.0;
				Double incokvizagPreValMops = 0.0;
				Double jea1Mops = 0.0;
				Double jea2Mops = 0.0;
				Double jeddahMops = 0.0;
				if (beanInn.getMopsSIN() != 0) {
					incokMops = beanInn.getMopsSIN();
					incokMops += cochinValue;
					incokvizagMops = beanInn.getMopsSIN();
					incokvizagMops += vizagValue;
					if (cochinPerc != 0) {
						incokMops += (incokMops / 100) * cochinPerc;
						incokvizagMops += (incokvizagMops / 100) * cochinPerc;
					}
					jea1Mops = beanInn.getMopsSIN() + jea1Value;
					jea2Mops = beanInn.getMopsSIN() + jea2Value;
					jeddahMops = beanInn.getMopsSIN() + jeddahValue;
				} else {
					incokMops = beanInn.getMopsSIN();
					jea1Mops = beanInn.getMopsSIN();
					jea2Mops = beanInn.getMopsSIN();
					jeddahMops = beanInn.getMopsSIN();
				}

				if (beanInn.getMopsSINPrevValue() != 0) {
					incokPreValMops = beanInn.getMopsSINPrevValue();
					incokPreValMops += cochinValue;
					incokvizagPreValMops = beanInn.getMopsSINPrevValue();
					incokvizagPreValMops += vizagValue;
					if (cochinPerc != 0) {
						incokPreValMops += (incokPreValMops / 100) * cochinPerc;
						incokvizagPreValMops += (incokvizagPreValMops / 100) * cochinPerc;
					}
				} else {
					incokPreValMops = beanInn.getMopsSINPrevValue();
					incokvizagPreValMops = beanInn.getMopsSINPrevValue();
				}

				LocalDate localDate = LocalDate.now();  // Given date

				int currentQuarter = localDate.get(IsoFields.QUARTER_OF_YEAR);  // returns 1, 2, 3 or 4

				String currentQuarterStr1 = localDate.format(DateTimeFormatter.ofPattern("QQQ"));
				String currentQuarterStr2 = localDate.format(DateTimeFormatter.ofPattern("QQQQ"));

				System.out.println(currentQuarterStr1);
				System.out.println(currentQuarterStr2);
						
				st.append("<html><body>");
				st.append("<div> "
						+ "	<h4>"+date+" "+month+" closing:</h4> "
						+ " <span style=\"font-weight: bold;\">BW - VLSFO</span><br> "
						+ " <span>Fujairah :  "+beanInn.getVlsfoFUJ()+" ("+beanInn.getVlsfoFUJDiff()+")</span><br> "
						+ " <span>Singapore :  "+beanInn.getVlsfoSIN()+" ("+beanInn.getVlsfoSINDiff()+")</span><br> "
						+ " <span>Algeciras :  "+beanInn.getVlsfoALG()+" ("+beanInn.getVlsfoALGDiff()+")</span><br> "
						+ " <span>Piraeus :  "+beanInn.getVlsfoPIRAE()+" ("+beanInn.getVlsfoPIRAEDiff()+")</span><br> "
						+ " <span>Lome :  "+beanInn.getVlsfoLOME()+" ("+beanInn.getVlsfoLOMEDiff()+")</span><br> "
						+ " <span>Colombo :  "+beanInn.getVlsfoCOL()+" ("+beanInn.getVlsfoCOLDiff()+")</span><br> "
						+ " <span>Mumbai :  "+beanInn.getVlsfoMUM()+" ("+beanInn.getVlsfoMUMDiff()+")</span><br> "
						+ "	<br> "
						+ " <span style=\"font-weight: bold;\">BW LSMGO</span><br> "
						+ " <span>Fujairah :  "+beanInn.getLsmgoFUJ()+" ("+beanInn.getLsmgoFUJDiff()+")</span><br> "
						+ " <span>Singapore :  "+beanInn.getLsmgoSIN()+" ("+beanInn.getLsmgoSINDiff()+")</span><br> "
						+ " <span>Algeciras : "+beanInn.getLsmgoALG()+" ("+beanInn.getLsmgoALGDiff()+")</span><br> "
						+ " <span>Piraeus :  "+beanInn.getLsmgoPIRAE()+" ("+beanInn.getLsmgoPIRAEDiff()+")</span><br> "
						+ " <span>Lome :  "+beanInn.getLsmgoLOME()+" ("+beanInn.getLsmgoLOMEDiff()+")</span><br> "
						+ " <span>Colombo :  "+beanInn.getLsmgoCOL()+" ("+beanInn.getLsmgoCOLDiff()+")</span><br> "
						+ " <span>Mumbai : "+beanInn.getLsmgoMUM()+" ("+beanInn.getLsmgoMUMDiff()+")</span><br> "
						+ "	<br> "
						+ " <span>FUJ BW - HSFO :  "+beanInn.getHsfoFUJ()+" ("+beanInn.getHsfoFUJDiff()+")</span><br> "
						+ " <span>MOPS - VLSFO 0.5 :  "+beanInn.getMopsSIN() +" ("+beanInn.getMopsSINDiff()+")</span><br> "
						+ "	<br> "
						//+ " <span style=\"font-weight: bold;\">["+year+" "+currentQuarterStr1+" Term Deal]</span><br> "
						+ " <span style=\"font-weight: bold;\">["+year+ " " +currentQuarterStr1 +" Term Deal]</span><br> "
						//+ " <span>JEA – Monjasa (MOPS VF+"+jea1Value+") :  $ "+ jea1Mops +" ("+beanInn.getMopsSINDiff()+")</span><br> "
						+ " <span>JEA – (MOPS VF+"+jea2Value+") :  $ "+ jea2Mops +" ("+beanInn.getMopsSINDiff()+")</span><br> "
						//+ " <span>Nhava Sheva (MOPS VF+"+jeddahValue+") :  $ "+ jeddahMops +" ("+beanInn.getMopsSINDiff()+")</span><br> "
						//+ " <span>1- Pearl Marine/ 2- Monjasa </span><br> "
						+ " <span style=\"font-weight: bold;\">[Cochin duty paid ]</span><br> "
						+ " <span>COK (MOPS VF+"+cochinValue+"+"+cochinPerc+"%) :  $ "+f.format(incokMops)+" ("+f.format((incokMops - incokPreValMops))+")</span><br> "
						//Commented based on Shareen advise in Whatsapp group
						//+ " <span style=\"font-weight: bold;\">[Mangalore duty paid ]</span><br> "
						//+ " <span>INIXE (MOPS VF+"+vizagValue+"+"+cochinPerc+"%) :  $ "+f.format(incokvizagMops)+" ("+f.format((incokvizagMops - incokvizagPreValMops))+")</span><br> "
						+ " </div>"
						+ " </body></html>");
				
				flag = true;
			}


			String from = "appsupport@marsaocean.com";
			String[] to = { "appsupport@marsaocean.com" };

 			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			System.out.print("Current date: "+date);
			email.setBodyHtml(st.toString());
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			email.setSubject("Bunker Platts - "+date + " " + month +" "+year);
			if (flag) {
				sendMail(email, "");
			}
			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) " + " values (?,?,?,?,now()) ";

			PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			pstInsert.setString(1, email.getSubject());
			pstInsert.setString(2, email.getFromEmailAddress());
			pstInsert.setString(3, finalstring);
			pstInsert.setString(4, "N");
			int affectedRows = pstInsert.executeUpdate();
			System.out.println(affectedRows + " row(s) affected !!");
			pstInsert.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Bunker Platts Difference Notification scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

			throw e;
		}finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
	}

}
