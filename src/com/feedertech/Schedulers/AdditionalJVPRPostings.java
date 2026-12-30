package com.feedertech.Schedulers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.DatagramSocket;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceQueryUtil;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingService;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.feedertech.salesmktg.porttariff.PortTariffBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Component("AdditionalJVPRPostings")
public class AdditionalJVPRPostings extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	private AgencyTariffDetailService agencyTariffService;

	@Autowired
	PortTariffDetailsService PortTariffDetailsService;

	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;

	@Autowired
	private DisbursementAccountingService disbursementAccountingService;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;

	final DecimalFormat dfNew = new DecimalFormat("0.00");

	private static String scheduleId;

	@Value("${scheduler.AdditionalJVPRPostings}")
	public void setScheduleId(String val) {
		AdditionalJVPRPostings.scheduleId = val;
	}

	List<String> agencyTariffList = new ArrayList<>();
	List<String> portTariffList = new ArrayList<>();
	List<String> rvcCaptureList = new ArrayList<>();
	List<String> aqabaCaptureList = new ArrayList<>();
	String fileName = "", fileNameAqaba = "";

	public void runScheduleJob() throws Exception {

		Connection conn = null;
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {

			System.out.println("Additional JVPR Posting Scheduler ####START####");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rs = null, rsSeqmanual = null;
			PreparedStatement pst = null;
			Statement stq1 = null;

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

			/*PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Additional JVPR Posting Scheduler Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();*/

			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			String query1 = "set datestyle to DMY";
			stq1 = conn.createStatement();
			stq1.executeUpdate(query1);
			stq1.close();

			String primaryQuery = " select distinct vessel_id, lo.voyage_id, pol, port_sequence, pod, pod_seq, company_wise, third_party, vessel_optr, activity_code, "
					+ " sector_id from loading_summary lo, voyage vy where lo.voyage_id = vy.voyage_id and sector_id not in ('IWCS','SMILE','CCG SERVICE') "
					+ " and approved_dt between now() - interval '24 hours' and now() and lo.slot_code ='BA1000' ";

			pst = conn.prepareStatement(primaryQuery);
			List<CommonUtilityBean> list = new ArrayList<>();
			rs = pst.executeQuery();
			
			while (rs.next()) {

				CommonUtilityBean schBean = new CommonUtilityBean();

				String vessel = rs.getString("vessel_id");
				String voyage = rs.getString("voyage_id");
				String pol = rs.getString("pol");
				String portSeq = rs.getString("port_sequence");
				String pod = rs.getString("pod");
				String podSeq = rs.getString("pod_seq");
				String companyCode = rs.getString("company_wise");
				String thirdParty = rs.getString("third_party");
				String vesselOperator = rs.getString("vessel_optr");
				String activityCode = rs.getString("activity_code");
				String sectorCode = rs.getString("sector_id");

				schBean.setVesselCode(vessel.trim());
				schBean.setVoyageCode(voyage.trim());
				schBean.setPortCode(pol.trim());
				schBean.setPortseq(portSeq.trim());
				schBean.setPod(pod.trim());
				schBean.setPodSeq(podSeq.trim());
				schBean.setCompanycode(companyCode.trim());
				schBean.setActivityCode(activityCode.trim());
				schBean.setThirdParty(thirdParty.trim());
				schBean.setVesselOperator(vesselOperator.trim());
				schBean.setSectorCode(sectorCode.trim());

				list.add(schBean);

			}

			for (CommonUtilityBean bean : list) {

				boolean isEstimatesExists = estimatesExists(bean.getVoyageCode());
				if (isEstimatesExists) {
					getAdditionalJVPRCostWiseApproval(bean);
				}

			}

			System.out.println("Additional JVPR Posting Scheduler End............");

			jvMailAlert(schedularSeqId, ip);
			pst.close();
			rs.close();

		} catch (Exception e) {
			System.out.println("Additional JVPR Posting Scheduler ####ERROR####");
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}

	}

	private boolean estimatesExists(String voyageCode) {
		boolean isEstimateExists = false;
		int estimatesHdrCount = 0, estimatesDtlCount = 0, rvcApproveCheck = 0, actualVoyageCloseCheck = 0,
				activityFlag = 0;
		String voyageType = "", activityType = "";
		try {
			estimatesHdrCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ESTIMATES_COUNT,
					new Object[] { voyageCode.trim() }, Integer.class);
			estimatesDtlCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ESTIMATES_DTL_COUNT,
					new Object[] { voyageCode.trim() }, Integer.class);
			activityType = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ACTIVITY_TYPE,
					new Object[] { voyageCode.trim() }, String.class);
			voyageType = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_VOYAGE_TYPE,
					new Object[] { voyageCode.trim() }, String.class);
			if (voyageType.trim().equalsIgnoreCase("S")) {
				rvcApproveCheck = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_OWN_VOYAGE_APPROVE_COUNT,
						new Object[] { voyageCode.trim() }, Integer.class);
			} else if (voyageType.trim().equalsIgnoreCase("T")) {
				actualVoyageCloseCheck = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_TP_VOYAGE_APPROVE_COUNT,
						new Object[] { voyageCode.trim() }, Integer.class);
			} else if (activityType.trim().equalsIgnoreCase("A0003")) {
				activityFlag = 1;
			}
			if (estimatesHdrCount > 0 && estimatesDtlCount > 0
					&& (rvcApproveCheck > 0 || actualVoyageCloseCheck > 0 || activityFlag > 0)) {
				isEstimateExists = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isEstimateExists;
	}

	private void getAdditionalJVPRCostWiseApproval(CommonUtilityBean bean) {
		// TODO Auto-generated method stub
		boolean isSuccess = false, jointlyNonGFS = false, sectorGalexExclude = false, bargeVoyageFlag = false,
				sectorGalexExcludePod = false;
		try {

			if (bean.getActivityCode().trim().equalsIgnoreCase("A0002")
					&& !bean.getVesselOperator().trim().equalsIgnoreCase("MARSALINER")) {
				jointlyNonGFS = true;
			}

			if (bean.getThirdParty().trim().equalsIgnoreCase("T")
					&& bean.getVesselOperator().trim().equalsIgnoreCase("ITC C")) {
				bargeVoyageFlag = true;
			}

			// Pol Wise Posting Starts

			if (bean.getPortCode().trim().equalsIgnoreCase("AEKHL")
					&& !bean.getSectorCode().trim().equalsIgnoreCase("GALEX")) {
				sectorGalexExclude = true;
			}

			// AGENCY COST APPROVAL STARTS

			String queryAgency = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Agency Cost' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int agencyApprovedCount = jdbcTemplate.queryForObject(queryAgency, Integer.class);

			String breakUpCountCheck = " select count(*) from agency_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int breakUpCount = jdbcTemplate.queryForObject(breakUpCountCheck, Integer.class);

			String queryPIACheck = " select count(*) from agency_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and null_or_empty(pia_no) = false ";
			int agencyPIACount = jdbcTemplate.queryForObject(queryPIACheck, Integer.class);

			if (agencyApprovedCount > 0 && breakUpCount > 0) {
				if (agencyPIACount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveAgency(bean);
						if (isSuccess) {
							System.out.println("Agency Approval Successfully Completed");
						} else {
							System.out.println("####Agency Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Agency Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// AGENCY COST APPROVAL ENDS

			// PORT COST APPROVAL STARTS

			String queryPort = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Port Cost' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int portApprovedCount = jdbcTemplate.queryForObject(queryPort, Integer.class);

			String portBreakUpCountCheck = " select count(*) from port_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int portBreakUpCount = jdbcTemplate.queryForObject(portBreakUpCountCheck, Integer.class);

			String queryPIACheckPort = " select count(*) from port_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and null_or_empty(pia_no) = false ";
			int portPIACount = jdbcTemplate.queryForObject(queryPIACheckPort, Integer.class);

			if (portApprovedCount > 0 && portBreakUpCount > 0 && !jointlyNonGFS && !sectorGalexExclude) {
				if (portPIACount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApprovePort(bean);
						if (isSuccess) {
							System.out.println("Port Cost Approval Successfully Completed");
						} else {
							System.out.println("####Port Cost Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Port Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// PORT COST APPROVAL ENDS

			// THC COST APPROVAL STARTS

			String queryTHC = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'THC Cost' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int thcApprovedCount = jdbcTemplate.queryForObject(queryTHC, Integer.class);

			String queryPIACheckTHC = " select count(*) from voyage_provi_alloc_dtl where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and acct_code = '20050004' ";
			int thcPIACount = jdbcTemplate.queryForObject(queryPIACheckTHC, Integer.class);

			if (thcApprovedCount > 0 && !jointlyNonGFS) {
				if (thcPIACount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveTHC(bean);
						if (isSuccess) {
							System.out.println("THC Cost Approval Successfully Completed");
						} else {
							System.out.println("####THC Cost Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So THC Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// THC COST APPROVAL ENDS

			// Tally COST APPROVAL STARTS

			String queryTally = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Tally' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int tallyApprovedCount = jdbcTemplate.queryForObject(queryTally, Integer.class);

			String breakUpCountCheckTally = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'Tally' ";
			int breakUpCountTally = jdbcTemplate.queryForObject(breakUpCountCheckTally, Integer.class);

			String queryPIACheckTally = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'Tally' and null_or_empty(pia_no) = false ";
			int agencyPIACountTally = jdbcTemplate.queryForObject(queryPIACheckTally, Integer.class);

			if (tallyApprovedCount > 0 && breakUpCountTally > 0 && !jointlyNonGFS) {
				if (agencyPIACountTally == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveTally(bean);
						if (isSuccess) {
							System.out.println("Tally Approval Successfully Completed");
						} else {
							System.out.println("####Tally Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Tally Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Tally COST APPROVAL ENDS

			// Agency CRC COST APPROVAL STARTS

			String queryAgencyCRC = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Agency Crc' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int agencyCRCApprovedCount = jdbcTemplate.queryForObject(queryAgencyCRC, Integer.class);

			String breakUpCountCheckAgencyCRC = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'Agency Crc' ";
			int breakUpCountAgencyCRC = jdbcTemplate.queryForObject(breakUpCountCheckAgencyCRC, Integer.class);

			String queryPIACheckAgencyCRC = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'Agency Crc' and null_or_empty(pia_no) = false ";
			int agencyPIACountAgencyCRC = jdbcTemplate.queryForObject(queryPIACheckAgencyCRC, Integer.class);

			if (agencyCRCApprovedCount > 0 && breakUpCountAgencyCRC > 0 && !jointlyNonGFS) {
				if (agencyPIACountAgencyCRC == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveAgencyCRC(bean);
						if (isSuccess) {
							System.out.println("Agency CRC Approval Successfully Completed");
						} else {
							System.out.println("####Agency CRC Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Agency CRC Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Agency CRC COST APPROVAL ENDS

			// Lashing COST APPROVAL STARTS

			String queryLashing = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Lashing' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int lashingApprovedCount = jdbcTemplate.queryForObject(queryLashing, Integer.class);

			String breakUpCountCheckLashing = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'Lashing' ";
			int breakUpCountLashing = jdbcTemplate.queryForObject(breakUpCountCheckLashing, Integer.class);

			String queryPIACheckLashing = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'Lashing' and null_or_empty(pia_no) = false ";
			int agencyPIACountLashing = jdbcTemplate.queryForObject(queryPIACheckLashing, Integer.class);

			if (lashingApprovedCount > 0 && breakUpCountLashing > 0 && !jointlyNonGFS) {
				if (agencyPIACountLashing == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveLashing(bean);
						if (isSuccess) {
							System.out.println("Lashing Approval Successfully Completed");
						} else {
							System.out.println("####Lashing Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Lashing Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Lashing COST APPROVAL ENDS

			// Terminal Stevedore COST APPROVAL STARTS

			String queryTerminalStevedore = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Terminal Stevedore' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int terminalStevedoreApprovedCount = jdbcTemplate.queryForObject(queryTerminalStevedore, Integer.class);

			String breakUpCountCheckTerminalStevedore = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'Terminal Stevedore' ";
			int breakUpCountTerminalStevedore = jdbcTemplate.queryForObject(breakUpCountCheckTerminalStevedore,
					Integer.class);

			String queryPIACheckTerminalStevedore = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'Terminal Stevedore' and null_or_empty(pia_no) = false ";
			int agencyPIACountTerminalStevedore = jdbcTemplate.queryForObject(queryPIACheckTerminalStevedore,
					Integer.class);

			if (terminalStevedoreApprovedCount > 0 && breakUpCountTerminalStevedore > 0 && !jointlyNonGFS) {
				if (agencyPIACountTerminalStevedore == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveTerminalStevedore(bean);
						if (isSuccess) {
							System.out.println("Terminal Stevedore Approval Successfully Completed");
						} else {
							System.out.println("####Terminal Stevedore Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Terminal Stevedore Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Terminal Stevedore COST APPROVAL ENDS

			// Lashing/Unlashing COST APPROVAL STARTS

			String queryLashingUnlashing = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'LASHING/UNLASHING' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int lashingUnlashingApprovedCount = jdbcTemplate.queryForObject(queryLashingUnlashing, Integer.class);

			String breakUpCountCheckLashingUnlashing = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'LASHING/UNLASHING' ";
			int breakUpCountLashingUnlashing = jdbcTemplate.queryForObject(breakUpCountCheckLashingUnlashing,
					Integer.class);

			String queryPIACheckLashingUnlashing = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'LASHING/UNLASHING' and null_or_empty(pia_no) = false ";
			int agencyPIACountLashingUnlashing = jdbcTemplate.queryForObject(queryPIACheckLashingUnlashing,
					Integer.class);

			if (lashingUnlashingApprovedCount > 0 && breakUpCountLashingUnlashing > 0 && !jointlyNonGFS) {
				if (agencyPIACountLashingUnlashing == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						List<String> turkeyPortList = new ArrayList<>();
						turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST,
								String.class);
						if (turkeyPortList.contains(bean.getPortCode().trim())) {
							isSuccess = getAdditionalApproveLashingUnlashing(bean);
							if (isSuccess) {
								System.out.println("Lashing/Unlashing Approval Successfully Completed");
							} else {
								System.out.println("####Lashing/Unlashing Approval Error####");
							}
						} else {
							System.out.println("Lashing/Unlashing Cost Not Applicable");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Lashing/Unlashing Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Lashing/Unlashing COST APPROVAL ENDS

			// Port Change Charge COST APPROVAL STARTS

			String queryPortChangeCharge = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'PORT CHANGE CHARGE' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int portChangeChargeApprovedCount = jdbcTemplate.queryForObject(queryPortChangeCharge, Integer.class);

			String breakUpCountCheckPortChangeCharge = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'PORT CHANGE CHARGE' ";
			int breakUpCountPortChangeCharge = jdbcTemplate.queryForObject(breakUpCountCheckPortChangeCharge,
					Integer.class);

			String queryPIACheckPortChangeCharge = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'PORT CHANGE CHARGE' and null_or_empty(pia_no) = false ";
			int agencyPIACountPortChangeCharge = jdbcTemplate.queryForObject(queryPIACheckPortChangeCharge,
					Integer.class);

			if (portChangeChargeApprovedCount > 0 && breakUpCountPortChangeCharge > 0 && !jointlyNonGFS) {
				if (agencyPIACountPortChangeCharge == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {
							isSuccess = getAdditionalApprovePortChangeCharge(bean);
							if (isSuccess) {
								System.out.println("Port Change Charge Approval Successfully Completed");
							} else {
								System.out.println("####Port Change Charge Approval Error####");
							}
						} else {
							System.out.println("Port Change Charge Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Port Change Charge Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Port Change Charge COST APPROVAL ENDS

			// IPA Stevedore COST APPROVAL STARTS

			String queryIpaStevedore = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'IPA STEVEDORING Cost' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int ipaStevedoreApprovedCount = jdbcTemplate.queryForObject(queryIpaStevedore, Integer.class);

			String queryPIACheckIpaStevedore = " select count(*) from voyage_provi_alloc_dtl where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and acct_code = '20050026' ";
			int ipaStevedorePIACount = jdbcTemplate.queryForObject(queryPIACheckIpaStevedore, Integer.class);

			if (ipaStevedoreApprovedCount > 0 && !jointlyNonGFS) {
				if (ipaStevedorePIACount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveIPAStevedore(bean);
						if (isSuccess) {
							System.out.println("IPA Stevedore Cost Approval Successfully Completed");
						} else {
							System.out.println("####IPA Stevedore Cost Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So IPA Stevedore Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// IPA Stevedore COST APPROVAL ENDS

			// Agency Monitoring Fee APPROVAL STARTS

			String queryAgencyMonitoringFee = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Agency Monitoring Fee' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int agencyMonitoringFeeApprovedCount = jdbcTemplate.queryForObject(queryAgencyMonitoringFee, Integer.class);

			String queryPIACheckAgencyMonitoringFee = " select count(*) from voyage_provi_alloc_dtl where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and acct_code = '20050031' ";
			int agencyMonitoringFeePIACount = jdbcTemplate.queryForObject(queryPIACheckAgencyMonitoringFee,
					Integer.class);

			if (agencyMonitoringFeeApprovedCount > 0 && !jointlyNonGFS) {
				if (agencyMonitoringFeePIACount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveAgencyMonitoringFee(bean);
						if (isSuccess) {
							System.out.println("Agency Monitoring Fee Approval Successfully Completed");
						} else {
							System.out.println("####Agency Monitoring Fee Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Agency Monitoring Fee Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Agency Monitoring Fee APPROVAL ENDS

			// Freight Tax COST APPROVAL STARTS

			String queryFreightTax = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Freight Tax' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int freightTaxApprovedCount = jdbcTemplate.queryForObject(queryFreightTax, Integer.class);

			String breakUpCountCheckFreightTax = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'Freight Tax' ";
			int breakUpCountFreightTax = jdbcTemplate.queryForObject(breakUpCountCheckFreightTax, Integer.class);

			String queryPIACheckFreightTax = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'Freight Tax' and null_or_empty(pia_no) = false ";
			int agencyPIACountFreightTax = jdbcTemplate.queryForObject(queryPIACheckFreightTax, Integer.class);

			if (freightTaxApprovedCount > 0 && breakUpCountFreightTax > 0 && !jointlyNonGFS) {
				if (agencyPIACountFreightTax == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {
							isSuccess = getAdditionalApproveFreightTax(bean);
							if (isSuccess) {
								System.out.println("Freight Tax Approval Successfully Completed");
							} else {
								System.out.println("####Freight Tax Approval Error####");
							}
						} else {
							System.out.println("Freight Tax Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Freight Tax Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Port Change Charge COST APPROVAL ENDS

			// AQABA COST APPROVAL STARTS

			String queryAqabaCost = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'AQABA Cost' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int aqabaCostApprovedCount = jdbcTemplate.queryForObject(queryAqabaCost, Integer.class);

			String breakUpCountCheckAqabaCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'AQABA Cost' ";
			int breakUpCountAqabaCost = jdbcTemplate.queryForObject(breakUpCountCheckAqabaCost, Integer.class);

			String queryPIACheckAqabaCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'AQABA Cost' and null_or_empty(pia_no) = false ";
			int agencyPIACountAqabaCost = jdbcTemplate.queryForObject(queryPIACheckAqabaCost, Integer.class);

			if (aqabaCostApprovedCount > 0 && breakUpCountAqabaCost > 0 && !jointlyNonGFS) {
				if (agencyPIACountAqabaCost == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPortCode().trim().equalsIgnoreCase("AQABA")) {
							isSuccess = getAdditionalApproveAQABACost(bean);
							if (isSuccess) {
								System.out.println("AQABA Cost Approval Successfully Completed");
							} else {
								System.out.println("####AQABA Cost Approval Error####");
							}
						} else {
							System.out.println("AQABA Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So AQABA Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// AQABA COST APPROVAL ENDS

			// ITT COST APPROVAL STARTS

			String queryIttCost = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'ITT CHARGES' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPortCode() + "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim())
					+ "' ";
			int ittCostApprovedCount = jdbcTemplate.queryForObject(queryIttCost, Integer.class);

			String breakUpCountCheckIttCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'ITT CHARGES' ";
			int breakUpCountIttCost = jdbcTemplate.queryForObject(breakUpCountCheckIttCost, Integer.class);

			String queryPIACheckIttCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'ITT CHARGES' and null_or_empty(pia_no) = false ";
			int agencyPIACountIttCost = jdbcTemplate.queryForObject(queryPIACheckIttCost, Integer.class);

			if (ittCostApprovedCount > 0 && breakUpCountIttCost > 0 && !jointlyNonGFS) {
				if (agencyPIACountIttCost == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPortCode().trim().equalsIgnoreCase("SAGT")
								|| bean.getPortCode().trim().equalsIgnoreCase("CICT")
								|| bean.getPortCode().trim().equalsIgnoreCase("AEJE1")
								|| bean.getPortCode().trim().equalsIgnoreCase("AEJE2")
								|| bean.getPortCode().trim().equalsIgnoreCase("AEJE3")
								|| bean.getPortCode().trim().equalsIgnoreCase("AEJE4")) {
							isSuccess = getAdditionalApproveIttCharges(bean);
							if (isSuccess) {
								System.out.println("ITT Cost Approval Successfully Completed");
							} else {
								System.out.println("####ITT Cost Approval Error####");
							}
						} else {
							System.out.println("ITT Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So ITT Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// ITT COST APPROVAL ENDS

			// Dardanelles COST APPROVAL STARTS

			String queryDardanellesCost = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'DARDANELLES' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int dardanellesCostApprovedCount = jdbcTemplate.queryForObject(queryDardanellesCost, Integer.class);

			String breakUpCountCheckDardanellesCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'DARDANELLES' ";
			int breakUpCountDardanellesCost = jdbcTemplate.queryForObject(breakUpCountCheckDardanellesCost,
					Integer.class);

			String queryPIACheckDardanellesCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'DARDANELLES' and null_or_empty(pia_no) = false ";
			int agencyPIACountDardanellesCost = jdbcTemplate.queryForObject(queryPIACheckDardanellesCost,
					Integer.class);

			if (dardanellesCostApprovedCount > 0 && breakUpCountDardanellesCost > 0 && !jointlyNonGFS) {
				if (agencyPIACountDardanellesCost == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						List<String> turkeyPortList = new ArrayList<>();
						turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST,
								String.class);
						if (turkeyPortList.contains(bean.getPortCode().trim())) {
							isSuccess = getAdditionalApproveDardanellesCharges(bean);
							if (isSuccess) {
								System.out.println("Dardanelles Cost Approval Successfully Completed");
							} else {
								System.out.println("####Dardanelles Cost Approval Error####");
							}
						} else {
							System.out.println("Dardanelles Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Dardanelles Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// ITT COST APPROVAL ENDS

			// Suez Canal Transit COST APPROVAL STARTS

			String querySuezCanalTransitCost = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'SUEZ CANAL TRANSIT CHARGES' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int suezCanalTransitCostApprovedCount = jdbcTemplate.queryForObject(querySuezCanalTransitCost,
					Integer.class);

			String breakUpCountCheckSuezCanalTransitCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'SUEZ CANAL TRANSIT CHARGES' ";
			int breakUpCountSuezCanalTransitCost = jdbcTemplate.queryForObject(breakUpCountCheckSuezCanalTransitCost,
					Integer.class);

			String queryPIACheckSuezCanalTransitCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'SUEZ CANAL TRANSIT CHARGES' and null_or_empty(pia_no) = false ";
			int agencyPIACountSuezCanalTransitCost = jdbcTemplate.queryForObject(queryPIACheckSuezCanalTransitCost,
					Integer.class);

			if (suezCanalTransitCostApprovedCount > 0 && breakUpCountSuezCanalTransitCost > 0 && !jointlyNonGFS) {
				if (agencyPIACountSuezCanalTransitCost == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPortCode().trim().equalsIgnoreCase("EGSUZ")) {
							isSuccess = getAdditionalApproveSuezCanalTransitCharges(bean);
							if (isSuccess) {
								System.out.println("Suez Canal Transit Cost Approval Successfully Completed");
							} else {
								System.out.println("####Suez Canal Transit Cost Approval Error####");
							}
						} else {
							System.out.println("Suez Canal Transit Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Suez Canal Transit Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Suez Canal Transit COST APPROVAL ENDS

			// Overtime COST APPROVAL STARTS

			String queryOvertimeCost = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Overtime' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPortCode()
					+ "' and port_sequence = '" + Integer.parseInt(bean.getPortseq().trim()) + "' ";
			int overtimeCostApprovedCount = jdbcTemplate.queryForObject(queryOvertimeCost, Integer.class);

			String breakUpCountCheckOvertimeCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim()) + "' and charge_type = 'Overtime' ";
			int breakUpCountOvertimeCost = jdbcTemplate.queryForObject(breakUpCountCheckOvertimeCost, Integer.class);

			String queryPIACheckOvertimeCost = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPortCode() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPortseq().trim())
					+ "' and charge_type = 'Overtime' and null_or_empty(pia_no) = false ";
			int agencyPIACountOvertimeCost = jdbcTemplate.queryForObject(queryPIACheckOvertimeCost, Integer.class);

			if (overtimeCostApprovedCount > 0 && breakUpCountOvertimeCost > 0 && !jointlyNonGFS) {
				if (agencyPIACountOvertimeCost == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						isSuccess = getAdditionalApproveOvertimeCost(bean);
						if (isSuccess) {
							System.out.println("Overtime Cost Approval Successfully Completed");
						} else {
							System.out.println("####Overtime Cost Approval Error####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Overtime Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Overtime COST APPROVAL ENDS

			// Pol Wise Posting Ends

			// Pod Wise Posting Starts

			if (bean.getPod().trim().equalsIgnoreCase("AEKHL")
					&& !bean.getSectorCode().trim().equalsIgnoreCase("GALEX")) {
				sectorGalexExcludePod = true;
			}

			// AGENCY COST POD WISE APPROVAL STARTS

			String queryAgencyPod = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Agency Cost' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPod() + "' and port_sequence = '" + Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int agencyPodApprovedCount = jdbcTemplate.queryForObject(queryAgencyPod, Integer.class);

			String breakUpPodCountCheck = " select count(*) from agency_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int breakUpPodCount = jdbcTemplate.queryForObject(breakUpPodCountCheck, Integer.class);

			String queryPIAPodCheck = " select count(*) from agency_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and null_or_empty(pia_no) = false ";
			int agencyPIAPodCount = jdbcTemplate.queryForObject(queryPIAPodCheck, Integer.class);

			if (agencyPodApprovedCount > 0 && breakUpPodCount > 0) {
				if (agencyPIAPodCount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveAgency(bean);
						if (isSuccess) {
							System.out.println("Agency Cost Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Agency Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Agency Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// AGENCY COST POD WISE APPROVAL ENDS

			// PORT COST POD WISE APPROVAL STARTS

			String queryPortPod = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Port Cost' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPod() + "' and port_sequence = '" + Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int portPodApprovedCount = jdbcTemplate.queryForObject(queryPortPod, Integer.class);

			String portBreakUpPodCountCheck = " select count(*) from port_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int portPodBreakUpCount = jdbcTemplate.queryForObject(portBreakUpPodCountCheck, Integer.class);

			String queryPIAPodCheckPort = " select count(*) from port_tariff_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and null_or_empty(pia_no) = false ";
			int portPIAPodCount = jdbcTemplate.queryForObject(queryPIAPodCheckPort, Integer.class);

			if (portPodApprovedCount > 0 && portPodBreakUpCount > 0 && !jointlyNonGFS && !sectorGalexExcludePod) {
				if (portPIAPodCount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApprovePort(bean);
						if (isSuccess) {
							System.out.println("Port Cost Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Port Cost Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Agency Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// PORT COST POD WISE APPROVAL ENDS

			// THC COST POD WISE APPROVAL STARTS

			String queryTHCPod = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'THC Cost' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPod() + "' and port_sequence = '" + Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int thcPodApprovedCount = jdbcTemplate.queryForObject(queryTHCPod, Integer.class);

			String queryPIAPodCheckTHC = " select count(*) from voyage_provi_alloc_dtl where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and acct_code = '20050004' ";
			int thcPIAPodCount = jdbcTemplate.queryForObject(queryPIAPodCheckTHC, Integer.class);

			if (thcPodApprovedCount > 0 && !jointlyNonGFS) {
				if (thcPIAPodCount == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveTHC(bean);
						if (isSuccess) {
							System.out.println("THC Cost Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####THC Cost Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So THC Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// THC COST POD WISE APPROVAL ENDS

			// Tally COST POD WISE APPROVAL STARTS

			String queryTallyPod = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Tally' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPod() + "' and port_sequence = '" + Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int tallyPodApprovedCount = jdbcTemplate.queryForObject(queryTallyPod, Integer.class);

			String breakUpPodCountCheckTally = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'Tally' ";
			int breakUpPodCountTally = jdbcTemplate.queryForObject(breakUpPodCountCheckTally, Integer.class);

			String queryPIAPodCheckTally = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'Tally' and null_or_empty(pia_no) = false ";
			int agencyPIAPodCountTally = jdbcTemplate.queryForObject(queryPIAPodCheckTally, Integer.class);

			if (tallyPodApprovedCount > 0 && breakUpPodCountTally > 0 && !jointlyNonGFS) {
				if (agencyPIAPodCountTally == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveTally(bean);
						if (isSuccess) {
							System.out.println("Tally Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Tally Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Tally Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Tally COST POD WISE APPROVAL ENDS

			// Agency CRC COST POD WISE APPROVAL STARTS

			String queryAgencyCRCPod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Agency Crc' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int agencyCRCApprovedCountPod = jdbcTemplate.queryForObject(queryAgencyCRCPod, Integer.class);

			String breakUpCountCheckAgencyCRCPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'Agency Crc' ";
			int breakUpCountAgencyCRCPod = jdbcTemplate.queryForObject(breakUpCountCheckAgencyCRCPod, Integer.class);

			String queryPIACheckAgencyCRCPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'Agency Crc' and null_or_empty(pia_no) = false ";
			int agencyPIACountAgencyCRCPod = jdbcTemplate.queryForObject(queryPIACheckAgencyCRCPod, Integer.class);

			if (agencyCRCApprovedCountPod > 0 && breakUpCountAgencyCRCPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountAgencyCRCPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveAgencyCRC(bean);
						if (isSuccess) {
							System.out.println("Agency CRC Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Agency CRC Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Agency CRC Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Agency CRC COST POD WISE APPROVAL ENDS

			// Lashing COST POD WISE APPROVAL STARTS

			String queryLashingPod = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'Lashing' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPod() + "' and port_sequence = '" + Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int lashingApprovedCountPod = jdbcTemplate.queryForObject(queryLashingPod, Integer.class);

			String breakUpCountCheckLashingPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'Lashing' ";
			int breakUpCountLashingPod = jdbcTemplate.queryForObject(breakUpCountCheckLashingPod, Integer.class);

			String queryPIACheckLashingPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'Lashing' and null_or_empty(pia_no) = false ";
			int agencyPIACountLashingPod = jdbcTemplate.queryForObject(queryPIACheckLashingPod, Integer.class);

			if (lashingApprovedCountPod > 0 && breakUpCountLashingPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountLashingPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveLashing(bean);
						if (isSuccess) {
							System.out.println("Lashing Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Lashing Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Lashing Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Lashing COST POD WISE APPROVAL ENDS

			// Terminal Stevedore COST POD WISE APPROVAL STARTS

			String queryTerminalStevedorePod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Terminal Stevedore' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int terminalStevedoreApprovedCountPod = jdbcTemplate.queryForObject(queryTerminalStevedorePod,
					Integer.class);

			String breakUpCountCheckTerminalStevedorePod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'Terminal Stevedore' ";
			int breakUpCountTerminalStevedorePod = jdbcTemplate.queryForObject(breakUpCountCheckTerminalStevedorePod,
					Integer.class);

			String queryPIACheckTerminalStevedorePod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'Terminal Stevedore' and null_or_empty(pia_no) = false ";
			int agencyPIACountTerminalStevedorePod = jdbcTemplate.queryForObject(queryPIACheckTerminalStevedorePod,
					Integer.class);

			if (terminalStevedoreApprovedCountPod > 0 && breakUpCountTerminalStevedorePod > 0 && !jointlyNonGFS) {
				if (agencyPIACountTerminalStevedorePod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveTerminalStevedore(bean);
						if (isSuccess) {
							System.out.println("Terminal Stevedore Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Terminal Stevedore Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Terminal Stevedore Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Terminal Stevedore COST POD WISE APPROVAL ENDS

			// Lashing/Unlashing COST POD WISE APPROVAL STARTS

			String queryLashingUnlashingPod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'LASHING/UNLASHING' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int lashingUnlashingApprovedCountPod = jdbcTemplate.queryForObject(queryLashingUnlashingPod, Integer.class);

			String breakUpCountCheckLashingUnlashingPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'LASHING/UNLASHING' ";
			int breakUpCountLashingUnlashingPod = jdbcTemplate.queryForObject(breakUpCountCheckLashingUnlashingPod,
					Integer.class);

			String queryPIACheckLashingUnlashingPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'LASHING/UNLASHING' and null_or_empty(pia_no) = false ";
			int agencyPIACountLashingUnlashingPod = jdbcTemplate.queryForObject(queryPIACheckLashingUnlashingPod,
					Integer.class);

			if (lashingUnlashingApprovedCountPod > 0 && breakUpCountLashingUnlashingPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountLashingUnlashingPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						List<String> turkeyPortList = new ArrayList<>();
						turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST,
								String.class);
						if (turkeyPortList.contains(bean.getPod().trim())) {
							bean.setPortCode(bean.getPod());
							bean.setPortseq(bean.getPodSeq());
							isSuccess = getAdditionalApproveLashingUnlashing(bean);
							if (isSuccess) {
								System.out.println("Lashing/Unlashing Pod Wise Approval Successfully Completed");
							} else {
								System.out.println("####Lashing/Unlashing Approval Error - Pod Wise####");
							}
						} else {
							System.out.println("Lashing/Unlashing Cost Not Applicable");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Lashing/Unlashing Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Lashing/Unlashing COST POD WISE APPROVAL ENDS

			// Port Change Charge COST POD WISE APPROVAL STARTS

			String queryPortChangeChargePod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'PORT CHANGE CHARGE' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int portChangeChargeApprovedCountPod = jdbcTemplate.queryForObject(queryPortChangeChargePod, Integer.class);

			String breakUpCountCheckPortChangeChargePod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'PORT CHANGE CHARGE' ";
			int breakUpCountPortChangeChargePod = jdbcTemplate.queryForObject(breakUpCountCheckPortChangeChargePod,
					Integer.class);

			String queryPIACheckPortChangeChargePod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'PORT CHANGE CHARGE' and null_or_empty(pia_no) = false ";
			int agencyPIACountPortChangeChargePod = jdbcTemplate.queryForObject(queryPIACheckPortChangeChargePod,
					Integer.class);

			if (portChangeChargeApprovedCountPod > 0 && breakUpCountPortChangeChargePod > 0 && !jointlyNonGFS) {
				if (agencyPIACountPortChangeChargePod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPod().trim().equalsIgnoreCase("THLCH")) {
							bean.setPortCode(bean.getPod());
							bean.setPortseq(bean.getPodSeq());
							isSuccess = getAdditionalApprovePortChangeCharge(bean);
							if (isSuccess) {
								System.out.println("Port Change Charge Pod Wise Approval Successfully Completed");
							} else {
								System.out.println("####Port Change Charge Approval Error - Pod Wise####");
							}
						} else {
							System.out.println("Port Change Charge Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Port Change Charge Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Port Change Charge COST POD WISE APPROVAL ENDS

			// IPA Stevedore COST POD WISE APPROVAL STARTS

			String queryIpaStevedorePod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'IPA STEVEDORING Cost' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int ipaStevedoreApprovedCountPod = jdbcTemplate.queryForObject(queryIpaStevedorePod, Integer.class);

			String queryPIACheckIpaStevedorePod = " select count(*) from voyage_provi_alloc_dtl where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and acct_code = '20050026' ";
			int ipaStevedorePIACountPod = jdbcTemplate.queryForObject(queryPIACheckIpaStevedorePod, Integer.class);

			if (ipaStevedoreApprovedCountPod > 0 && !jointlyNonGFS) {
				if (ipaStevedorePIACountPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveIPAStevedore(bean);
						if (isSuccess) {
							System.out.println("IPA Stevedore Cost Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####IPA Stevedore Cost Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So IPA Stevedore Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// IPA Stevedore COST POD WISE APPROVAL ENDS

			// Agency Monitoring Fee POD WISE APPROVAL STARTS

			String queryAgencyMonitoringFeePod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Agency Monitoring Fee' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int agencyMonitoringFeeApprovedCountPod = jdbcTemplate.queryForObject(queryAgencyMonitoringFeePod,
					Integer.class);

			String queryPIACheckAgencyMonitoringFeePod = " select count(*) from voyage_provi_alloc_dtl where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and acct_code = '20050031' ";
			int agencyMonitoringFeePIACountPod = jdbcTemplate.queryForObject(queryPIACheckAgencyMonitoringFeePod,
					Integer.class);

			if (agencyMonitoringFeeApprovedCountPod > 0 && !jointlyNonGFS) {
				if (agencyMonitoringFeePIACountPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveAgencyMonitoringFee(bean);
						if (isSuccess) {
							System.out.println("Agency Monitoring Fee Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Agency Monitoring Fee Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Agency Monitoring Fee Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Agency Monitoring Fee POD WISE APPROVAL ENDS

			// Freight Tax COST POD WISE APPROVAL STARTS

			String queryFreightTaxPod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Freight Tax' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int freightTaxApprovedCountPod = jdbcTemplate.queryForObject(queryFreightTaxPod, Integer.class);

			String breakUpCountCheckFreightTaxPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'Freight Tax' ";
			int breakUpCountFreightTaxPod = jdbcTemplate.queryForObject(breakUpCountCheckFreightTaxPod, Integer.class);

			String queryPIACheckFreightTaxPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'Freight Tax' and null_or_empty(pia_no) = false ";
			int agencyPIACountFreightTaxPod = jdbcTemplate.queryForObject(queryPIACheckFreightTaxPod, Integer.class);

			if (freightTaxApprovedCountPod > 0 && breakUpCountFreightTaxPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountFreightTaxPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPod().trim().equalsIgnoreCase("THLCH")) {
							bean.setPortCode(bean.getPod());
							bean.setPortseq(bean.getPodSeq());
							isSuccess = getAdditionalApproveFreightTax(bean);
							if (isSuccess) {
								System.out.println("Freight Tax Pod Wise Approval Successfully Completed");
							} else {
								System.out.println("####Freight Tax Approval Error - Pod Wise####");
							}
						} else {
							System.out.println("Freight Tax Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Freight Tax Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Port Change Charge COST POD WISE APPROVAL ENDS

			// AQABA COST POD WISE APPROVAL STARTS

			String queryAqabaCostPod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'AQABA Cost' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int aqabaCostApprovedCountPod = jdbcTemplate.queryForObject(queryAqabaCostPod, Integer.class);

			String breakUpCountCheckAqabaCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'AQABA Cost' ";
			int breakUpCountAqabaCostPod = jdbcTemplate.queryForObject(breakUpCountCheckAqabaCostPod, Integer.class);

			String queryPIACheckAqabaCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'AQABA Cost' and null_or_empty(pia_no) = false ";
			int agencyPIACountAqabaCostPod = jdbcTemplate.queryForObject(queryPIACheckAqabaCostPod, Integer.class);

			if (aqabaCostApprovedCountPod > 0 && breakUpCountAqabaCostPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountAqabaCostPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPod().trim().equalsIgnoreCase("AQABA")) {
							bean.setPortCode(bean.getPod());
							bean.setPortseq(bean.getPodSeq());
							isSuccess = getAdditionalApproveAQABACost(bean);
							if (isSuccess) {
								System.out.println("AQABA Cost Pod Wise Approval Successfully Completed");
							} else {
								System.out.println("####AQABA Cost Approval Error - Pod Wise####");
							}
						} else {
							System.out.println("AQABA Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So AQABA Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// AQABA COST POD WISE APPROVAL ENDS

			// ITT COST POD WISE APPROVAL STARTS

			String queryIttCostPod = " select count(*) from estimates_dtl where voyage_code = '" + bean.getVoyageCode()
					+ "' and costtype = 'ITT CHARGES' " + " and null_or_empty(journal_no) = false and port = '"
					+ bean.getPod() + "' and port_sequence = '" + Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int ittCostApprovedCountPod = jdbcTemplate.queryForObject(queryIttCostPod, Integer.class);

			String breakUpCountCheckIttCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'ITT CHARGES' ";
			int breakUpCountIttCostPod = jdbcTemplate.queryForObject(breakUpCountCheckIttCostPod, Integer.class);

			String queryPIACheckIttCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'ITT CHARGES' and null_or_empty(pia_no) = false ";
			int agencyPIACountIttCostPod = jdbcTemplate.queryForObject(queryPIACheckIttCostPod, Integer.class);

			if (ittCostApprovedCountPod > 0 && breakUpCountIttCostPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountIttCostPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPod().trim().equalsIgnoreCase("SAGT")
								|| bean.getPod().trim().equalsIgnoreCase("CICT")
								|| bean.getPod().trim().equalsIgnoreCase("AEJE1")
								|| bean.getPod().trim().equalsIgnoreCase("AEJE2")
								|| bean.getPod().trim().equalsIgnoreCase("AEJE3")
								|| bean.getPod().trim().equalsIgnoreCase("AEJE4")) {
							bean.setPortCode(bean.getPod());
							bean.setPortseq(bean.getPodSeq());
							isSuccess = getAdditionalApproveIttCharges(bean);
							if (isSuccess) {
								System.out.println("ITT Cost Pod Wise Approval Successfully Completed");
							} else {
								System.out.println("####ITT Cost Approval Error - Pod Wise####");
							}
						} else {
							System.out.println("ITT Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So ITT Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// ITT COST POD WISE APPROVAL ENDS

			// Dardanelles COST POD WISE APPROVAL STARTS

			String queryDardanellesCostPod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'DARDANELLES' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int dardanellesCostApprovedCountPod = jdbcTemplate.queryForObject(queryDardanellesCostPod, Integer.class);

			String breakUpCountCheckDardanellesCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'DARDANELLES' ";
			int breakUpCountDardanellesCostPod = jdbcTemplate.queryForObject(breakUpCountCheckDardanellesCostPod,
					Integer.class);

			String queryPIACheckDardanellesCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'DARDANELLES' and null_or_empty(pia_no) = false ";
			int agencyPIACountDardanellesCostPod = jdbcTemplate.queryForObject(queryPIACheckDardanellesCostPod,
					Integer.class);

			if (dardanellesCostApprovedCountPod > 0 && breakUpCountDardanellesCostPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountDardanellesCostPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						List<String> turkeyPortList = new ArrayList<>();
						turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST,
								String.class);
						if (turkeyPortList.contains(bean.getPod().trim())) {
							bean.setPortCode(bean.getPod());
							bean.setPortseq(bean.getPodSeq());
							isSuccess = getAdditionalApproveDardanellesCharges(bean);
							if (isSuccess) {
								System.out.println("Dardanelles Cost Pod Wise Approval Successfully Completed");
							} else {
								System.out.println("####Dardanelles Cost Approval Error - Pod Wise####");
							}
						} else {
							System.out.println("Dardanelles Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Dardanelles Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// ITT COST POD WISE APPROVAL ENDS

			// Suez Canal Transit COST POD WISE APPROVAL STARTS

			String querySuezCanalTransitCostPod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'SUEZ CANAL TRANSIT CHARGES' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int suezCanalTransitCostApprovedCountPod = jdbcTemplate.queryForObject(querySuezCanalTransitCostPod,
					Integer.class);

			String breakUpCountCheckSuezCanalTransitCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'SUEZ CANAL TRANSIT CHARGES' ";
			int breakUpCountSuezCanalTransitCostPod = jdbcTemplate
					.queryForObject(breakUpCountCheckSuezCanalTransitCostPod, Integer.class);

			String queryPIACheckSuezCanalTransitCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'SUEZ CANAL TRANSIT CHARGES' and null_or_empty(pia_no) = false ";
			int agencyPIACountSuezCanalTransitCostPod = jdbcTemplate
					.queryForObject(queryPIACheckSuezCanalTransitCostPod, Integer.class);

			if (suezCanalTransitCostApprovedCountPod > 0 && breakUpCountSuezCanalTransitCostPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountSuezCanalTransitCostPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						if (bean.getPod().trim().equalsIgnoreCase("EGSUZ")) {
							bean.setPortCode(bean.getPod());
							bean.setPortseq(bean.getPodSeq());
							isSuccess = getAdditionalApproveSuezCanalTransitCharges(bean);
							if (isSuccess) {
								System.out.println("Suez Canal Transit Cost Pod Wise Approval Successfully Completed");
							} else {
								System.out.println("####Suez Canal Transit Cost Approval Error - Pod Wise####");
							}
						} else {
							System.out.println("Suez Canal Transit Cost Not Applicable####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Suez Canal Transit Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Suez Canal Transit COST POD WISE APPROVAL ENDS

			// Overtime COST POD WISE APPROVAL STARTS

			String queryOvertimeCostPod = " select count(*) from estimates_dtl where voyage_code = '"
					+ bean.getVoyageCode() + "' and costtype = 'Overtime' "
					+ " and null_or_empty(journal_no) = false and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' ";
			int overtimeCostApprovedCountPod = jdbcTemplate.queryForObject(queryOvertimeCostPod, Integer.class);

			String breakUpCountCheckOvertimeCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim()) + "' and charge_type = 'Overtime' ";
			int breakUpCountOvertimeCostPod = jdbcTemplate.queryForObject(breakUpCountCheckOvertimeCostPod,
					Integer.class);

			String queryPIACheckOvertimeCostPod = " select count(*) from other_expenses_charge_amount where voyage = '"
					+ bean.getVoyageCode() + "' and port = '" + bean.getPod() + "' and port_sequence = '"
					+ Integer.parseInt(bean.getPodSeq().trim())
					+ "' and charge_type = 'Overtime' and null_or_empty(pia_no) = false ";
			int agencyPIACountOvertimeCostPod = jdbcTemplate.queryForObject(queryPIACheckOvertimeCostPod,
					Integer.class);

			if (overtimeCostApprovedCountPod > 0 && breakUpCountOvertimeCostPod > 0 && !jointlyNonGFS) {
				if (agencyPIACountOvertimeCostPod == 0) {
					if (!bean.getActivityCode().trim().equalsIgnoreCase("A0003")
							|| (bean.getActivityCode().trim().equalsIgnoreCase("A0003") && !bargeVoyageFlag)) {
						bean.setPortCode(bean.getPod());
						bean.setPortseq(bean.getPodSeq());
						isSuccess = getAdditionalApproveOvertimeCost(bean);
						if (isSuccess) {
							System.out.println("Overtime Cost Pod Wise Approval Successfully Completed");
						} else {
							System.out.println("####Overtime Cost Approval Error - Pod Wise####");
						}
					} else {
						System.out.println("####This is Barge Voyage, So Overtime Cost Not Applicable####");
					}
				} else {
					System.out.println("####Already PIA Allocated., So we don't push the additional JVPR's...####");
				}
			}

			// Overtime COST POD WISE APPROVAL ENDS

			// Pod Wise Posting Ends

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private boolean getAdditionalApproveAgency(CommonUtilityBean bean) {
		boolean successFlag = false, isSuccess = false;
		Double agencyCost = 0.0, agencyCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, agencyCostOldCount = 0;
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		List<DisbursementInvoiceBean> correctedList = new ArrayList<>();
		List<DisbursementInvoiceBean> mismatchedList = new ArrayList<>();
		List<String> existingIds = new ArrayList<>();
		List<DisbursementInvoiceBean> newItemsToAdd = new ArrayList<>();

		try {

			agencyCostOldCount = jdbcTemplate
					.queryForObject(
							EstimatesQueryUtil.GET_COST_OLD_COUNT, new Object[] { bean.getVoyageCode(), "Agency Cost",
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (agencyCostOldCount > 0) {
				agencyCostOld = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_COST_OLD, new Object[] { bean.getVoyageCode(), "Agency Cost",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			if (!agencyTariffList.contains(bean.getVoyageCode())) {
				successFlag = agencyTariffService.refreshDataForAutoApproval(bean.getVoyageCode());
				agencyTariffList.add(bean.getVoyageCode());
			} else {
				successFlag = true;
			}
			if (successFlag) {
				Boolean vesselFlagCheck = jdbcTemplate.queryForObject(EstimatesQueryUtil.VSL_FLAG_CHK,
						new Object[] { bean.getVoyageCode() }, Boolean.class);
				if (vesselFlagCheck) {
					agencyCost = jdbcTemplate.queryForObject(
							EstimatesQueryUtil.GET_AGENCY_AMOUNT_PKG_MKTG, new Object[] { bean.getVoyageCode(),
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Double.class);
				} else {
					agencyCost = jdbcTemplate.queryForObject(
							EstimatesQueryUtil.GET_AGENCY_AMOUNT_WITHOUT_PKG_MKTG, new Object[] { bean.getVoyageCode(),
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Double.class);
				}
			}
			if (!agencyCost.equals(agencyCostOld) && agencyCost != 0 && agencyCost != 0.0 && agencyCostOld != 0
					&& agencyCostOld != 0.0 && (agencyCost > agencyCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateAgencyAmount = (agencyCost > agencyCostOld)
						? (agencyCostOld + (agencyCost - agencyCostOld))
						: (agencyCostOld + (agencyCostOld - agencyCost));
				Double differAgencyAmount = (agencyCost > agencyCostOld) ? (agencyCost - agencyCostOld)
						: (agencyCostOld - agencyCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateAgencyAmount, updateAgencyAmount, updateAgencyAmount, updateAgencyAmount,
								journalNumber, journalNumber, bean.getVoyageCode(), "Agency Cost",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_AGENCY_COST,
						new Object[] { bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()) },
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));

				correctedList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_CORRECTED_AGENCY_COST,
						new Object[] { bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()),
								bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()) },
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));

				for (DisbursementInvoiceBean estimated : lDisbursementInvoiceList) {
					boolean matchFound = false;
					for (DisbursementInvoiceBean corrected : correctedList) {
						if (estimated.getChargeType().equalsIgnoreCase(corrected.getChargeType())) {
							matchFound = true;
							estimated.setBcAmountCorrected(round(corrected.getBcAmountCorrected(), 2));
							if (estimated.getBcAmount() != estimated.getBcAmountCorrected()) {
								jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE,
										new Object[] { estimated.getBcAmountCorrected(), bean.getVoyageCode().trim(),
												bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()),
												estimated.getChargeType().trim() });
							}
							break;
						}
					}
					if (!matchFound) {
						mismatchedList.add(estimated);
					}
				}

				for (DisbursementInvoiceBean estimated : mismatchedList) {
					jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_DELETE_CHARGES_AGENCY,
							new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
									Integer.parseInt(bean.getPortseq().trim()), estimated.getChargeType().trim() });
				}

				for (DisbursementInvoiceBean invoice : lDisbursementInvoiceList) {
					existingIds.add(invoice.getChargeType());
				}

				for (DisbursementInvoiceBean item : correctedList) {
					if (!existingIds.contains(item.getChargeType())) {
						newItemsToAdd.add(item);
					}
				}

				for (DisbursementInvoiceBean correctedFinal : newItemsToAdd) {
					for (DisbursementInvoiceBean corrected : correctedList) {
						if (correctedFinal.getChargeType().equalsIgnoreCase(corrected.getChargeType())) {
							jdbcTemplate.update(EstimatesQueryUtil.AGENCY_TARIFF_CHARGE_SAVE,
									bean.getVoyageCode().trim(), bean.getPortCode().trim(),
									Integer.parseInt(bean.getPortseq().trim()), corrected.getChargeType().trim(),
									corrected.getBcAmountCorrected(), "M001");
						}
					}
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode(), "M001",
								bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50010002", "USD", 1, differAgencyAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY COST FOR " + bean.getVoyageCode(), null,
								bean.getVoyageCode(), bean.getVesselCode().trim(), bean.getSectorCode(), "5001",
								differAgencyAmount, 0, sl_no, null, null, bean.getPortCode().trim(), null, null, null,
								null, null, bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(),
								referenceNo, null, null, null });
				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050001", "USD", 1, 0, differAgencyAmount,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY COST FOR " + bean.getVoyageCode(), null,
								bean.getVoyageCode(), bean.getVesselCode().trim(), bean.getSectorCode(), "2005", 0,
								differAgencyAmount, sl_no, null, null, bean.getPortCode().trim(), null, null, null,
								null, null, bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(),
								referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Agency Cost", journalNumber, agencyCostOld,
								agencyCost, differAgencyAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApprovePort(CommonUtilityBean bean) {
		boolean successFlag = false, isSuccess = false;
		Double portCost = 0.0, portCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, portCostOldCount = 0;
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		List<PortTariffBean> approvelist = new ArrayList<>();
		List<PortTariffDetailsBean> objlist = new ArrayList<>();
		List<PortTariffDetailsBean> test = new ArrayList<>();
		List<DisbursementInvoiceBean> mismatchedList = new ArrayList<>();
		List<PortTariffBean> newItemsToAdd = new ArrayList<>();
		List<String> existingIds = new ArrayList<>();

		try {

			portCostOldCount = jdbcTemplate
					.queryForObject(
							EstimatesQueryUtil.GET_COST_OLD_COUNT, new Object[] { bean.getVoyageCode(), "Port Cost",
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (portCostOldCount > 0) {
				portCostOld = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_COST_OLD, new Object[] { bean.getVoyageCode(), "Port Cost",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			if (!portTariffList.contains(bean.getVoyageCode())) {
				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, bean.getVoyageCode(),
						bean.getVesselCode().trim(), objlist, false);
				successFlag = PortTariffDetailsService.refreshdata(objlist, bean.getVesselCode().trim(),
						bean.getVoyageCode());
				portTariffList.add(bean.getVoyageCode());
			} else {
				successFlag = true;
			}

			if (successFlag) {
				portCost = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_PORT_AMOUNT, new Object[] { bean.getVoyageCode(),
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			if (!portCost.equals(portCostOld) && portCost != 0 && portCost != 0.0 && portCostOld != 0
					&& portCostOld != 0.0 && (portCost > portCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updatePortAmount = (portCost > portCostOld) ? (portCostOld + (portCost - portCostOld))
						: (portCostOld + (portCostOld - portCost));
				Double differPortAmount = (portCost > portCostOld) ? (portCost - portCostOld)
						: (portCostOld - portCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updatePortAmount, updatePortAmount, updatePortAmount, updatePortAmount,
								journalNumber, journalNumber, bean.getVoyageCode(), "Port Cost",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_PORT_COST_AMOUNT,
						new Object[] { bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()) },
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));

				approvelist = PortTariffDetailExcelService.portTariffExcelExportCorrected("", bean.getVoyageCode(),
						bean.getVesselCode().trim(), test, Integer.parseInt(bean.getPortseq().trim()));

				for (DisbursementInvoiceBean estimated : lDisbursementInvoiceList) {
					boolean matchFound = false;
					for (PortTariffBean corrected : approvelist) {
						if (estimated.getChargeType().equalsIgnoreCase(corrected.getChargetype1())) {
							matchFound = true;
							estimated.setBcAmountCorrected(round(corrected.getPortTypeAmt(), 2));
							if (estimated.getBcAmount() != estimated.getBcAmountCorrected()) {
								jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_PORT,
										new Object[] { round(corrected.getPortTypeAmtBc(), 2),
												round(corrected.getPortTypeAmtTc(), 2), corrected.getTax(),
												corrected.getExchange(), bean.getVoyageCode().trim(),
												bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()),
												estimated.getChargeType().trim() });
							}
							break;
						}
					}
					if (!matchFound) {
						mismatchedList.add(estimated);
					}
				}

				for (DisbursementInvoiceBean estimated : mismatchedList) {
					jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_DELETE_CHARGES,
							new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
									Integer.parseInt(bean.getPortseq().trim()), estimated.getChargeType().trim() });
				}

				for (DisbursementInvoiceBean invoice : lDisbursementInvoiceList) {
					existingIds.add(invoice.getChargeType());
				}

				for (PortTariffBean item : approvelist) {
					if (!existingIds.contains(item.getChargetype1())) {
						newItemsToAdd.add(item);
					}
				}

				for (PortTariffBean correctedFinal : newItemsToAdd) {
					for (PortTariffBean corrected : approvelist) {
						if (correctedFinal.getChargetype1().equalsIgnoreCase(corrected.getChargetype1())) {
							jdbcTemplate.update(PortTariffDetailsQueryUtil.PORT_TARIFF_CHARGE_SAVE,
									corrected.getVoyage(), corrected.getPort(), corrected.getPortSeq(),
									corrected.getChargetype1(), round(corrected.getPortTypeAmtBc(), 2),
									round(corrected.getPortTypeAmtTc(), 2), corrected.getTax(),
									corrected.getExchange());
						}
					}
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode(), "M001",
								bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080001", "USD", 1, differPortAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET PORT COST FOR " + bean.getVoyageCode(), null,
								bean.getVoyageCode(), bean.getVesselCode().trim(), bean.getSectorCode(), "5008",
								differPortAmount, 0, sl_no, null, null, bean.getPortCode().trim(), null, null, null,
								null, null, bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(),
								referenceNo, null, null, null });
				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050005", "USD", 1, 0, differPortAmount,
								"ADDITIONAL SYSTEM GENERATED - NET PORT COST FOR " + bean.getVoyageCode(), null,
								bean.getVoyageCode(), bean.getVesselCode().trim(), bean.getSectorCode(), "2005", 0,
								differPortAmount, sl_no, null, null, bean.getPortCode().trim(), null, null, null, null,
								null, bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(),
								referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Port Cost", journalNumber, portCostOld,
								portCost, differPortAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveTHC(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double thcCost = 0.0, thcCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, thcCostOldCount = 0, thcCostCount = 0;

		try {

			thcCostOldCount = jdbcTemplate
					.queryForObject(
							EstimatesQueryUtil.GET_COST_OLD_COUNT, new Object[] { bean.getVoyageCode().trim(),
									"THC Cost", bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (thcCostOldCount > 0) {
				thcCostOld = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_COST_OLD, new Object[] { bean.getVoyageCode().trim(), "THC Cost",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			thcCostCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (thcCostCount > 0) {
				thcCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AMOUNT, new Object[] {
						bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
						Double.class);
			}

			if (!thcCost.equals(thcCostOld) && thcCost != 0 && thcCost != 0.0 && thcCostOld != 0 && thcCostOld != 0.0
					&& (thcCost > thcCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateTHCAmount = (thcCost > thcCostOld) ? (thcCostOld + (thcCost - thcCostOld))
						: (thcCostOld + (thcCostOld - thcCost));
				Double differTHCAmount = (thcCost > thcCostOld) ? (thcCost - thcCostOld) : (thcCostOld - thcCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateTHCAmount, updateTHCAmount, updateTHCAmount, updateTHCAmount,
								journalNumber, journalNumber, bean.getVoyageCode().trim(), "THC Cost",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50130013", "USD", 1, differTHCAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET THC COST FOR " + bean.getVoyageCode().trim(), null,
								bean.getVoyageCode().trim(), bean.getVesselCode().trim(), bean.getSectorCode().trim(),
								"5013", differTHCAmount, 0, sl_no, null, null, bean.getPortCode().trim(), null, null,
								null, null, null, bean.getCompanycode().trim(), null, null, null,
								bean.getPortseq().trim(), referenceNo, null, null, null });
				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050004", "USD", 1, 0, differTHCAmount,
								"ADDITIONAL SYSTEM GENERATED - NET THC COST FOR " + bean.getVoyageCode().trim(), null,
								bean.getVoyageCode().trim(), bean.getVesselCode().trim(), bean.getSectorCode().trim(),
								"2005", 0, differTHCAmount, sl_no, null, null, bean.getPortCode().trim(), null, null,
								null, null, null, bean.getCompanycode().trim(), null, null, null,
								bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "THC Cost", journalNumber, thcCostOld,
								thcCost, differTHCAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveTally(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double tallyCost = 0.0, tallyCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, tallyCostOldCount = 0, tallyCostCount = 0;

		try {

			tallyCostOldCount = jdbcTemplate
					.queryForObject(
							EstimatesQueryUtil.GET_COST_OLD_COUNT, new Object[] { bean.getVoyageCode().trim(), "Tally",
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (tallyCostOldCount > 0) {
				tallyCostOld = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_COST_OLD, new Object[] { bean.getVoyageCode().trim(), "Tally",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			tallyCostCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_TALLY_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (tallyCostCount > 0) {
				tallyCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_TALLY_AMOUNT, new Object[] {
						bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
						Double.class);
			}

			if (!tallyCost.equals(tallyCostOld) && tallyCost != 0 && tallyCost != 0.0 && tallyCostOld != 0
					&& tallyCostOld != 0.0 && (tallyCost > tallyCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateTallyAmount = (tallyCost > tallyCostOld) ? (tallyCostOld + (tallyCost - tallyCostOld))
						: (tallyCostOld + (tallyCostOld - tallyCost));
				Double differTallyAmount = (tallyCost > tallyCostOld) ? (tallyCost - tallyCostOld)
						: (tallyCostOld - tallyCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateTallyAmount, updateTallyAmount, updateTallyAmount, updateTallyAmount,
								journalNumber, journalNumber, bean.getVoyageCode().trim(), "Tally",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateTallyAmount, bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Tally" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080002", "USD", 1, differTallyAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET TALLY COST FOR " + bean.getVoyageCode().trim(), null,
								bean.getVoyageCode().trim(), bean.getVesselCode().trim(), bean.getSectorCode().trim(),
								"5008", differTallyAmount, 0, sl_no, null, null, bean.getPortCode().trim(), null, null,
								null, null, null, bean.getCompanycode().trim(), null, null, null,
								bean.getPortseq().trim(), referenceNo, null, null, null });
				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050002", "USD", 1, 0, differTallyAmount,
								"ADDITIONAL SYSTEM GENERATED - NET TALLY COST FOR " + bean.getVoyageCode().trim(), null,
								bean.getVoyageCode().trim(), bean.getVesselCode().trim(), bean.getSectorCode().trim(),
								"2005", 0, differTallyAmount, sl_no, null, null, bean.getPortCode().trim(), null, null,
								null, null, null, bean.getCompanycode().trim(), null, null, null,
								bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Tally", journalNumber, tallyCostOld,
								tallyCost, differTallyAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveAgencyCRC(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double agencyCRCCost = 0.0, agencyCRCCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, agencyCRCCostOldCount = 0, agencyCRCCostCount = 0;

		try {

			agencyCRCCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT, new Object[] {
					bean.getVoyageCode().trim(), "Agency Crc", bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (agencyCRCCostOldCount > 0) {
				agencyCRCCostOld = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_COST_OLD, new Object[] { bean.getVoyageCode().trim(),
										"Agency Crc", bean.getPortCode().trim(), bean.getPortseq().trim() },
								Double.class);
			}

			agencyCRCCostCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AGENCY_CRC_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (agencyCRCCostCount > 0) {
				agencyCRCCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AGENCY_CRC_AMOUNT, new Object[] {
						bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
						Double.class);
			}

			if (!agencyCRCCost.equals(agencyCRCCostOld) && agencyCRCCost != 0 && agencyCRCCost != 0.0
					&& agencyCRCCostOld != 0 && agencyCRCCostOld != 0.0 && (agencyCRCCost > agencyCRCCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateAgencyCRCAmount = (agencyCRCCost > agencyCRCCostOld)
						? (agencyCRCCostOld + (agencyCRCCost - agencyCRCCostOld))
						: (agencyCRCCostOld + (agencyCRCCostOld - agencyCRCCost));
				Double differAgencyCRCAmount = (agencyCRCCost > agencyCRCCostOld) ? (agencyCRCCost - agencyCRCCostOld)
						: (agencyCRCCostOld - agencyCRCCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateAgencyCRCAmount, updateAgencyCRCAmount, updateAgencyCRCAmount,
								updateAgencyCRCAmount, journalNumber, journalNumber, bean.getVoyageCode().trim(),
								"Agency Crc", bean.getPortCode().trim(), bean.getPortseq().trim() });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateAgencyCRCAmount, bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								bean.getPortseq().trim(), "Agency Crc" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080002", "USD", 1, differAgencyCRCAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY CRC COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5008", differAgencyCRCAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050002", "USD", 1, 0, differAgencyCRCAmount,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY CRC COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differAgencyCRCAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Agency Crc", journalNumber,
								agencyCRCCostOld, agencyCRCCost, differAgencyCRCAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveLashing(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double lashingCost = 0.0, lashingCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, lashingCostOldCount = 0, lashingCostCount = 0;

		try {

			lashingCostOldCount = jdbcTemplate
					.queryForObject(
							EstimatesQueryUtil.GET_COST_OLD_COUNT, new Object[] { bean.getVoyageCode().trim(),
									"Lashing", bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (lashingCostOldCount > 0) {
				lashingCostOld = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_COST_OLD, new Object[] { bean.getVoyageCode().trim(), "Lashing",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			lashingCostCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_LASHING_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (lashingCostCount > 0) {
				lashingCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_LASHING_AMOUNT, new Object[] {
						bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
						Double.class);
			}

			if (!lashingCost.equals(lashingCostOld) && lashingCost != 0 && lashingCost != 0.0 && lashingCostOld != 0
					&& lashingCostOld != 0.0 && (lashingCost > lashingCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateLashingAmount = (lashingCost > lashingCostOld)
						? (lashingCostOld + (lashingCost - lashingCostOld))
						: (lashingCostOld + (lashingCostOld - lashingCost));
				Double differLashingAmount = (lashingCost > lashingCostOld) ? (lashingCost - lashingCostOld)
						: (lashingCostOld - lashingCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateLashingAmount, updateLashingAmount, updateLashingAmount,
								updateLashingAmount, journalNumber, journalNumber, bean.getVoyageCode().trim(),
								"Lashing", bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateLashingAmount, bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Lashing" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080002", "USD", 1, differLashingAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET LASHING COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5008", differLashingAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });
				sl_no++;
				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050002", "USD", 1, 0, differLashingAmount,
								"ADDITIONAL SYSTEM GENERATED - NET LASHING COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differLashingAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Lashing", journalNumber, lashingCostOld,
								lashingCost, differLashingAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveTerminalStevedore(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double terminalStevedoreCost = 0.0, terminalStevedoreCostOld = 0.0, bcAmtInccu = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, terminalStevedoreCostOldCount = 0, terminalStevedoreCostCount = 0;

		try {

			terminalStevedoreCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
					new Object[] { bean.getVoyageCode().trim(), "Terminal Stevedore", bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()) },
					Integer.class);
			if (terminalStevedoreCostOldCount > 0) {
				terminalStevedoreCostOld = jdbcTemplate
						.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
								new Object[] { bean.getVoyageCode().trim(), "Terminal Stevedore",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			String sailingDate = "";
			List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(
					DisbursementAccountingQueryUtil.GET_SAILING_DATE, new Object[] { bean.getVoyageCode().trim(),
							bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });
			for (Map row : sailingDtRow) {
				sailingDate = String.valueOf(row.get("SAILING_DT"));
			}
			if (sailingDate.equalsIgnoreCase("")) {
				List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(
						DisbursementAccountingQueryUtil.GET_ETA_DATE, new Object[] { bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });
				for (Map row : etaDtRow) {
					sailingDate = String.valueOf(row.get("ETA_DT"));
				}
			}
			DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();

			if (bean.getPortCode().trim().equalsIgnoreCase("INCCU")) {

				if (!sailingDate.equalsIgnoreCase("")) {
					Date dateSailed = sdf.parse(sailingDate);
					Date dateForTerminalActive = sdf.parse("01/03/2023");
					if (dateSailed.after(dateForTerminalActive) || dateSailed.equals(dateForTerminalActive)) {
						String vesselOptr = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE,
								new Object[] { bean.getVoyageCode().trim() }, String.class);
						if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
							objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("INR",
									sailingDate);
							Double exRate = objCommonUtilityBean.getExchangeRate();
							bcAmtInccu = 9440.00 / exRate; // (9440.00 - Tc Amount)
							terminalStevedoreCost = Double.parseDouble(dfNew.format(bcAmtInccu));
						}
					} else {
						terminalStevedoreCostCount = jdbcTemplate.queryForObject(
								EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
										bean.getPortseq().trim() },
								Integer.class);
						if (terminalStevedoreCostCount > 0) {
							terminalStevedoreCost = jdbcTemplate.queryForObject(
									EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_AMOUNT,
									new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
											bean.getPortseq().trim() },
									Double.class);
						}
					}
				} else {
					terminalStevedoreCostCount = jdbcTemplate.queryForObject(
							EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_COUNT, new Object[] { bean.getVoyageCode().trim(),
									bean.getPortCode().trim(), bean.getPortseq().trim() },
							Integer.class);
					if (terminalStevedoreCostCount > 0) {
						terminalStevedoreCost = jdbcTemplate.queryForObject(
								EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_AMOUNT,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
										bean.getPortseq().trim() },
								Double.class);
					}
				}

			} else if (bean.getPortCode().trim().equalsIgnoreCase("ESBST")) {

				Integer totalteus = 0;
				double bcAmtEsbst = 0.0;
				totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES, new Object[] {
						bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
						Integer.class);
				if (totalteus < 80) {
					if (!sailingDate.equalsIgnoreCase("")) {
						objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR",
								sailingDate.trim());
						Double exRate = objCommonUtilityBean.getExchangeRate();
						bcAmtEsbst = 8045.36 / exRate; // (8045.36 - Tc Amount)
						terminalStevedoreCost = Double.parseDouble(dfNew.format(bcAmtEsbst));
					} else {
						terminalStevedoreCostCount = jdbcTemplate.queryForObject(
								EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
										bean.getPortseq().trim() },
								Integer.class);
						if (terminalStevedoreCostCount > 0) {
							terminalStevedoreCost = jdbcTemplate.queryForObject(
									EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_AMOUNT,
									new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
											bean.getPortseq().trim() },
									Double.class);
						}
					}

				} else {
					terminalStevedoreCostCount = jdbcTemplate.queryForObject(
							EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_COUNT, new Object[] { bean.getVoyageCode().trim(),
									bean.getPortCode().trim(), bean.getPortseq().trim() },
							Integer.class);
					if (terminalStevedoreCostCount > 0) {
						terminalStevedoreCost = jdbcTemplate.queryForObject(
								EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_AMOUNT,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
										bean.getPortseq().trim() },
								Double.class);
					}
				}

			} else if (bean.getPortCode().trim().equalsIgnoreCase("ESBCN")) {

				Integer totalteus = 0;
				double bcAmtEsbcn = 0.0;
				totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES, new Object[] {
						bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
						Integer.class);
				if (totalteus < 50) {
					if (!sailingDate.equalsIgnoreCase("")) {
						objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR",
								sailingDate.trim());
						Double exRate = objCommonUtilityBean.getExchangeRate();
						bcAmtEsbcn = 8045.36 / exRate; // (8045.36 - Tc Amount)
						terminalStevedoreCost = Double.parseDouble(dfNew.format(bcAmtEsbcn));
					} else {
						terminalStevedoreCostCount = jdbcTemplate.queryForObject(
								EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
										bean.getPortseq().trim() },
								Integer.class);
						if (terminalStevedoreCostCount > 0) {
							terminalStevedoreCost = jdbcTemplate.queryForObject(
									EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_AMOUNT,
									new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
											bean.getPortseq().trim() },
									Double.class);
						}
					}

				} else {
					terminalStevedoreCostCount = jdbcTemplate.queryForObject(
							EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_COUNT, new Object[] { bean.getVoyageCode().trim(),
									bean.getPortCode().trim(), bean.getPortseq().trim() },
							Integer.class);
					if (terminalStevedoreCostCount > 0) {
						terminalStevedoreCost = jdbcTemplate.queryForObject(
								EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_AMOUNT,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
										bean.getPortseq().trim() },
								Double.class);
					}
				}

			} else {

				terminalStevedoreCostCount = jdbcTemplate.queryForObject(
						EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_COUNT, new Object[] { bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), bean.getPortseq().trim() },
						Integer.class);
				if (terminalStevedoreCostCount > 0) {
					terminalStevedoreCost = jdbcTemplate.queryForObject(
							EstimatesQueryUtil.GET_TERMINAL_STEVEDORE_AMOUNT, new Object[] {
									bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
							Double.class);
				}

			}

			if (!terminalStevedoreCost.equals(terminalStevedoreCostOld) && terminalStevedoreCost != 0
					&& terminalStevedoreCost != 0.0 && terminalStevedoreCostOld != 0 && terminalStevedoreCostOld != 0.0
					&& (terminalStevedoreCost > terminalStevedoreCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateTerminalStevedoreAmount = (terminalStevedoreCost > terminalStevedoreCostOld)
						? (terminalStevedoreCostOld + (terminalStevedoreCost - terminalStevedoreCostOld))
						: (terminalStevedoreCostOld + (terminalStevedoreCostOld - terminalStevedoreCost));
				Double differTerminalStevedoreAmount = (terminalStevedoreCost > terminalStevedoreCostOld)
						? (terminalStevedoreCost - terminalStevedoreCostOld)
						: (terminalStevedoreCostOld - terminalStevedoreCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateTerminalStevedoreAmount, updateTerminalStevedoreAmount,
								updateTerminalStevedoreAmount, updateTerminalStevedoreAmount, journalNumber,
								journalNumber, bean.getVoyageCode().trim(), "Terminal Stevedore",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateTerminalStevedoreAmount, bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()),
								"Terminal Stevedore" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50130013", "USD", 1, differTerminalStevedoreAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET TERMINAL STEVEDORE COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5013", differTerminalStevedoreAmount, 0, sl_no, null,
								null, bean.getPortCode().trim(), null, null, null, null, null,
								bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(), referenceNo,
								null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050004", "USD", 1, 0, differTerminalStevedoreAmount,
								"ADDITIONAL SYSTEM GENERATED - NET TERMINAL STEVEDORE COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differTerminalStevedoreAmount, sl_no, null,
								null, bean.getPortCode().trim(), null, null, null, null, null,
								bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(), referenceNo,
								null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Terminal Stevedore", journalNumber,
								terminalStevedoreCostOld, terminalStevedoreCost, differTerminalStevedoreAmount,
								"M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveLashingUnlashing(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double lashingUnlashingCost = 0.0, lashingUnlashingCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, lashingUnlashingCostOldCount = 0;

		try {

			lashingUnlashingCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
					new Object[] { bean.getVoyageCode().trim(), "LASHING/UNLASHING", bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()) },
					Integer.class);
			if (lashingUnlashingCostOldCount > 0) {
				lashingUnlashingCostOld = jdbcTemplate
						.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
								new Object[] { bean.getVoyageCode().trim(), "LASHING/UNLASHING",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			String lashingUnlashingCharges = "";
			lashingUnlashingCharges = jdbcTemplate.queryForObject(
					VoyageCostingQueryUtil.GET_TOTAL_CONTAINER_COUNT_FOR_SAPH,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim() }, String.class);

			lashingUnlashingCost = Double.parseDouble(lashingUnlashingCharges);

			if (!lashingUnlashingCost.equals(lashingUnlashingCostOld) && lashingUnlashingCost != 0
					&& lashingUnlashingCost != 0.0 && lashingUnlashingCostOld != 0 && lashingUnlashingCostOld != 0.0
					&& (lashingUnlashingCost > lashingUnlashingCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateLashingUnlashingAmount = (lashingUnlashingCost > lashingUnlashingCostOld)
						? (lashingUnlashingCostOld + (lashingUnlashingCost - lashingUnlashingCostOld))
						: (lashingUnlashingCostOld + (lashingUnlashingCostOld - lashingUnlashingCost));
				Double differLashingUnlashingAmount = (lashingUnlashingCost > lashingUnlashingCostOld)
						? (lashingUnlashingCost - lashingUnlashingCostOld)
						: (lashingUnlashingCostOld - lashingUnlashingCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateLashingUnlashingAmount, updateLashingUnlashingAmount,
								updateLashingUnlashingAmount, updateLashingUnlashingAmount, journalNumber,
								journalNumber, bean.getVoyageCode().trim(), "LASHING/UNLASHING",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateLashingUnlashingAmount, bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()),
								"LASHING/UNLASHING" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080005", "USD", 1, differLashingUnlashingAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET LASHING/UNLASHING COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5008", differLashingUnlashingAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050002", "USD", 1, 0, differLashingUnlashingAmount,
								"ADDITIONAL SYSTEM GENERATED - NET LASHING/UNLASHING COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differLashingUnlashingAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "LASHING/UNLASHING", journalNumber,
								lashingUnlashingCostOld, lashingUnlashingCost, differLashingUnlashingAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApprovePortChangeCharge(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double portChangeChargeCost = 0.0, portChangeChargeCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, portChangeChargeCostOldCount = 0;

		try {

			portChangeChargeCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
					new Object[] { bean.getVoyageCode().trim(), "PORT CHANGE CHARGE", bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()) },
					Integer.class);
			if (portChangeChargeCostOldCount > 0) {
				portChangeChargeCostOld = jdbcTemplate
						.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
								new Object[] { bean.getVoyageCode().trim(), "PORT CHANGE CHARGE",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			String portChangeCharges = "";
			portChangeCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_FOR_PORT_CHANGE_CHARGE,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					String.class);

			portChangeChargeCost = Double.parseDouble(portChangeCharges);

			if (!portChangeChargeCost.equals(portChangeChargeCostOld) && portChangeChargeCost != 0
					&& portChangeChargeCost != 0.0 && portChangeChargeCostOld != 0 && portChangeChargeCostOld != 0.0
					&& (portChangeChargeCost > portChangeChargeCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updatePortChangeChargeAmount = (portChangeChargeCost > portChangeChargeCostOld)
						? (portChangeChargeCostOld + (portChangeChargeCost - portChangeChargeCostOld))
						: (portChangeChargeCostOld + (portChangeChargeCostOld - portChangeChargeCost));
				Double differPortChangeChargeAmount = (portChangeChargeCost > portChangeChargeCostOld)
						? (portChangeChargeCost - portChangeChargeCostOld)
						: (portChangeChargeCostOld - portChangeChargeCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updatePortChangeChargeAmount, updatePortChangeChargeAmount,
								updatePortChangeChargeAmount, updatePortChangeChargeAmount, journalNumber,
								journalNumber, bean.getVoyageCode().trim(), "PORT CHANGE CHARGE",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updatePortChangeChargeAmount, bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()),
								"PORT CHANGE CHARGE" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080002", "USD", 1, differPortChangeChargeAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET PORT CHANGE CHARGE COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5008", differPortChangeChargeAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050002", "USD", 1, 0, differPortChangeChargeAmount,
								"ADDITIONAL SYSTEM GENERATED - NET PORT CHANGE CHARGE COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differPortChangeChargeAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "PORT CHANGE CHARGE", journalNumber,
								portChangeChargeCostOld, portChangeChargeCost, differPortChangeChargeAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveIPAStevedore(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double ipaStevedoreCost = 0.0, ipaStevedoreCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, ipaStevedoreCostOldCount = 0, ipaStevedoreCostCount = 0;

		try {

			ipaStevedoreCostOldCount = jdbcTemplate
					.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
							new Object[] { bean.getVoyageCode().trim(), "IPA STEVEDORING Cost",
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (ipaStevedoreCostOldCount > 0) {
				ipaStevedoreCostOld = jdbcTemplate
						.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
								new Object[] { bean.getVoyageCode().trim(), "IPA STEVEDORING Cost",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			ipaStevedoreCostCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORE_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (ipaStevedoreCostCount > 0) {
				ipaStevedoreCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORE_AMOUNT,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								bean.getPortseq().trim() },
						Double.class);
			}

			if (!ipaStevedoreCost.equals(ipaStevedoreCostOld) && ipaStevedoreCost != 0 && ipaStevedoreCost != 0.0
					&& ipaStevedoreCostOld != 0 && ipaStevedoreCostOld != 0.0
					&& (ipaStevedoreCost > ipaStevedoreCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateIpaStevedoreAmount = (ipaStevedoreCost > ipaStevedoreCostOld)
						? (ipaStevedoreCostOld + (ipaStevedoreCost - ipaStevedoreCostOld))
						: (ipaStevedoreCostOld + (ipaStevedoreCostOld - ipaStevedoreCost));
				Double differIpaStevedoreAmount = (ipaStevedoreCost > ipaStevedoreCostOld)
						? (ipaStevedoreCost - ipaStevedoreCostOld)
						: (ipaStevedoreCostOld - ipaStevedoreCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateIpaStevedoreAmount, updateIpaStevedoreAmount, updateIpaStevedoreAmount,
								updateIpaStevedoreAmount, journalNumber, journalNumber, bean.getVoyageCode().trim(),
								"IPA STEVEDORING Cost", bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50130013", "USD", 1, differIpaStevedoreAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET IPA STEVEDORE COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5013", differIpaStevedoreAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });
				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050026", "USD", 1, 0, differIpaStevedoreAmount,
								"ADDITIONAL SYSTEM GENERATED - NET IPA STEVEDORE COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differIpaStevedoreAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "IPA STEVEDORING Cost", journalNumber,
								ipaStevedoreCostOld, ipaStevedoreCost, differIpaStevedoreAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveAgencyMonitoringFee(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double agencyMonitoringFee = 0.0, agencyMonitoringFeeOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, agencyMonitoringFeeOldCount = 0, agencyMonitoringFeeCount = 0;

		try {

			agencyMonitoringFeeOldCount = jdbcTemplate
					.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
							new Object[] { bean.getVoyageCode().trim(), "Agency Monitoring Fee",
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (agencyMonitoringFeeOldCount > 0) {
				agencyMonitoringFeeOld = jdbcTemplate
						.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
								new Object[] { bean.getVoyageCode().trim(), "Agency Monitoring Fee",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			agencyMonitoringFeeCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORE_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (agencyMonitoringFeeCount > 0) {
				agencyMonitoringFee = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORE_AMOUNT,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								bean.getPortseq().trim() },
						Double.class);
			}

			if (!agencyMonitoringFee.equals(agencyMonitoringFeeOld) && agencyMonitoringFee != 0
					&& agencyMonitoringFee != 0.0 && agencyMonitoringFeeOld != 0 && agencyMonitoringFeeOld != 0.0
					&& (agencyMonitoringFee > agencyMonitoringFeeOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateAgencyMonitoringFeeAmount = (agencyMonitoringFee > agencyMonitoringFeeOld)
						? (agencyMonitoringFeeOld + (agencyMonitoringFee - agencyMonitoringFeeOld))
						: (agencyMonitoringFeeOld + (agencyMonitoringFeeOld - agencyMonitoringFee));
				Double differAgencyMonitoringFeeAmount = (agencyMonitoringFee > agencyMonitoringFeeOld)
						? (agencyMonitoringFee - agencyMonitoringFeeOld)
						: (agencyMonitoringFeeOld - agencyMonitoringFee);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateAgencyMonitoringFeeAmount, updateAgencyMonitoringFeeAmount,
								updateAgencyMonitoringFeeAmount, updateAgencyMonitoringFeeAmount, journalNumber,
								journalNumber, bean.getVoyageCode().trim(), "Agency Monitoring Fee",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50010006", "USD", 1, differAgencyMonitoringFeeAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY MONITORING FEE FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5011", differAgencyMonitoringFeeAmount, 0, sl_no, null,
								null, bean.getPortCode().trim(), null, null, null, null, null,
								bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(), referenceNo,
								null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050031", "USD", 1, 0, differAgencyMonitoringFeeAmount,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY MONITORING FEE FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differAgencyMonitoringFeeAmount, sl_no, null,
								null, bean.getPortCode().trim(), null, null, null, null, null,
								bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(), referenceNo,
								null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "40020007", "USD", 1, 0, differAgencyMonitoringFeeAmount,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY MONITORING FEE FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "4002", 0, differAgencyMonitoringFeeAmount, sl_no, null,
								null, bean.getPortCode().trim(), null, null, null, null, null, "C0028", null, null,
								null, bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "10090030", "USD", 1, differAgencyMonitoringFeeAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET AGENCY MONITORING FEE FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "1009", differAgencyMonitoringFeeAmount, 0, sl_no, null,
								null, bean.getPortCode().trim(), null, null, null, null, null, "C0028", null, null,
								null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Agency Monitoring Fee", journalNumber,
								agencyMonitoringFeeOld, agencyMonitoringFee, differAgencyMonitoringFeeAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveFreightTax(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double freightTaxCost = 0.0, freightTaxCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, freightTaxCostOldCount = 0;

		try {

			freightTaxCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
					new Object[] { bean.getVoyageCode().trim(), "Freight Tax", bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()) },
					Integer.class);
			if (freightTaxCostOldCount > 0) {
				freightTaxCostOld = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
						new Object[] { bean.getVoyageCode().trim(), "Freight Tax", bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()) },
						Double.class);
			}

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FreightTax_Teus,
					new Object[] { bean.getVoyageCode().trim() });

			double totalteus = 0.0;

			for (Map row : rows1) {
				totalteus = totalteus + Double.parseDouble(row.get("sector_wise_rate").toString());
			}

			String invoiceamt = "";
			invoiceamt = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_FreightTax_invoiceamt,
					new Object[] { bean.getVoyageCode().trim() }, String.class);
			double invoiceAmtDouble = Double.parseDouble(invoiceamt);
			double totalAmount = totalteus + invoiceAmtDouble;
			freightTaxCost = (totalAmount * 1.5) / 100;

			if (!freightTaxCost.equals(freightTaxCostOld) && freightTaxCost != 0 && freightTaxCost != 0.0
					&& freightTaxCostOld != 0 && freightTaxCostOld != 0.0 && (freightTaxCost > freightTaxCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateFreightTaxCostAmount = (freightTaxCost > freightTaxCostOld)
						? (freightTaxCostOld + (freightTaxCost - freightTaxCostOld))
						: (freightTaxCostOld + (freightTaxCostOld - freightTaxCost));
				Double differFreightTaxCostAmount = (freightTaxCost > freightTaxCostOld)
						? (freightTaxCost - freightTaxCostOld)
						: (freightTaxCostOld - freightTaxCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateFreightTaxCostAmount, updateFreightTaxCostAmount,
								updateFreightTaxCostAmount, updateFreightTaxCostAmount, journalNumber, journalNumber,
								bean.getVoyageCode().trim(), "Freight Tax", bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateFreightTaxCostAmount, bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "Freight Tax" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "80000004", "USD", 1, differFreightTaxCostAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET FREIGHT TAX COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "8000", differFreightTaxCostAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050002", "USD", 1, 0, differFreightTaxCostAmount,
								"ADDITIONAL SYSTEM GENERATED - NET FREIGHT TAX COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differFreightTaxCostAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Freight Tax", journalNumber,
								freightTaxCostOld, freightTaxCost, differFreightTaxCostAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveAQABACost(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double aqabaCost = 0.0, aqabaCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, aqabaCostOldCount = 0, aqabaCostCount = 0;

		try {

			aqabaCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
					new Object[] { bean.getVoyageCode().trim(), "AQABA Cost", bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()) },
					Integer.class);
			if (aqabaCostOldCount > 0) {
				aqabaCostOld = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
						new Object[] { bean.getVoyageCode().trim(), "AQABA Cost", bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()) },
						Double.class);
			}

			aqabaCostCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AQABA_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim() }, Integer.class);
			if (aqabaCostCount > 0) {
				aqabaCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AQABA_AMOUNT,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim() }, Double.class);
			}

			if (!aqabaCost.equals(aqabaCostOld) && aqabaCost != 0 && aqabaCost != 0.0 && aqabaCostOld != 0
					&& aqabaCostOld != 0.0 && (aqabaCost > aqabaCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				if (!aqabaCaptureList.contains(bean.getVoyageName())) {
					fileNameAqaba = VoyageCostingServiceOptmzd.rebateExcelExport(ConfigurationProps.exportFilesRVCPath,
							bean.getVoyageCode());
					aqabaCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateAqabaCostAmount = (aqabaCost > aqabaCostOld) ? (aqabaCostOld + (aqabaCost - aqabaCostOld))
						: (aqabaCostOld + (aqabaCostOld - aqabaCost));
				Double differAqabaCostAmount = (aqabaCost > aqabaCostOld) ? (aqabaCost - aqabaCostOld)
						: (aqabaCostOld - aqabaCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateAqabaCostAmount, updateAqabaCostAmount, updateAqabaCostAmount,
								updateAqabaCostAmount, journalNumber, journalNumber, bean.getVoyageCode().trim(),
								"AQABA Cost", bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateAqabaCostAmount, bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "AQABA Cost" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "10090021", "USD", 1, differAqabaCostAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET AQABA COST FOR " + bean.getVoyageCode().trim(), null,
								bean.getVoyageCode().trim(), bean.getVesselCode().trim(), bean.getSectorCode().trim(),
								"1009", differAqabaCostAmount, 0, sl_no, null, null, bean.getPortCode().trim(), null,
								null, null, null, null, bean.getCompanycode().trim(), null, null, null,
								bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "40070002", "USD", 1, 0, differAqabaCostAmount,
								"ADDITIONAL SYSTEM GENERATED - NET AQABA COST FOR " + bean.getVoyageCode().trim(), null,
								bean.getVoyageCode().trim(), bean.getVesselCode().trim(), bean.getSectorCode().trim(),
								"4007", 0, differAqabaCostAmount, sl_no, null, null, bean.getPortCode().trim(), null,
								null, null, null, null, bean.getCompanycode().trim(), null, null, null,
								bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "AQABA Cost", journalNumber, aqabaCostOld,
								aqabaCost, differAqabaCostAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveIttCharges(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double ittChargeCost = 0.0, ittChargeCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, ittChargeCostOldCount = 0;

		try {

			ittChargeCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
					new Object[] { bean.getVoyageCode().trim(), "ITT CHARGES", bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()) },
					Integer.class);
			if (ittChargeCostOldCount > 0) {
				ittChargeCostOld = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
						new Object[] { bean.getVoyageCode().trim(), "ITT CHARGES", bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()) },
						Double.class);
			}

			String ittCharges = "";
			ittCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_TOTAL_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					String.class);

			ittChargeCost = Double.parseDouble(ittCharges);

			if (!ittChargeCost.equals(ittChargeCostOld) && ittChargeCost != 0 && ittChargeCost != 0.0
					&& ittChargeCostOld != 0 && ittChargeCostOld != 0.0 && (ittChargeCost > ittChargeCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateIttChargesAmount = (ittChargeCost > ittChargeCostOld)
						? (ittChargeCostOld + (ittChargeCost - ittChargeCostOld))
						: (ittChargeCostOld + (ittChargeCostOld - ittChargeCost));
				Double differIttChargesAmount = (ittChargeCost > ittChargeCostOld) ? (ittChargeCost - ittChargeCostOld)
						: (ittChargeCostOld - ittChargeCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateIttChargesAmount, updateIttChargesAmount, updateIttChargesAmount,
								updateIttChargesAmount, journalNumber, journalNumber, bean.getVoyageCode().trim(),
								"ITT CHARGES", bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateIttChargesAmount, bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "ITT CHARGES" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080007", "USD", 1, differIttChargesAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET ITT CHARGE COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5008", differIttChargesAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050032", "USD", 1, 0, differIttChargesAmount,
								"ADDITIONAL SYSTEM GENERATED - NET ITT CHARGE COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differIttChargesAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "ITT CHARGES", journalNumber,
								ittChargeCostOld, ittChargeCost, differIttChargesAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveDardanellesCharges(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double dardanellesChargeCost = 0.0, dardanellesChargeCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, dardanellesChargeCostOldCount = 0;

		try {

			dardanellesChargeCostOldCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
					new Object[] { bean.getVoyageCode().trim(), "DARDANELLES", bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()) },
					Integer.class);
			if (dardanellesChargeCostOldCount > 0) {
				dardanellesChargeCostOld = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
						new Object[] { bean.getVoyageCode().trim(), "DARDANELLES", bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()) },
						Double.class);
			}

			String arr1[] = bean.getVoyageCode().trim().split("-");
			String vesselCode = arr1[0];

			String dardanellesCharges = "";
			dardanellesCharges = jdbcTemplate.queryForObject(
					VoyageCostingQueryUtil.GET_TOTAL_DARDANELLES_AMOUNT, new Object[] { vesselCode.trim(),
							bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					String.class);

			dardanellesChargeCost = Double.parseDouble(dardanellesCharges);

			if (!dardanellesChargeCost.equals(dardanellesChargeCostOld) && dardanellesChargeCost != 0
					&& dardanellesChargeCost != 0.0 && dardanellesChargeCostOld != 0 && dardanellesChargeCostOld != 0.0
					&& (dardanellesChargeCost > dardanellesChargeCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateDardanellesChargesAmount = (dardanellesChargeCost > dardanellesChargeCostOld)
						? (dardanellesChargeCostOld + (dardanellesChargeCost - dardanellesChargeCostOld))
						: (dardanellesChargeCostOld + (dardanellesChargeCostOld - dardanellesChargeCost));
				Double differDardanellesChargesAmount = (dardanellesChargeCost > dardanellesChargeCostOld)
						? (dardanellesChargeCost - dardanellesChargeCostOld)
						: (dardanellesChargeCostOld - dardanellesChargeCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateDardanellesChargesAmount, updateDardanellesChargesAmount,
								updateDardanellesChargesAmount, updateDardanellesChargesAmount, journalNumber,
								journalNumber, bean.getVoyageCode().trim(), "DARDANELLES", bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateDardanellesChargesAmount, bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "DARDANELLES" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate
						.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "50110016", "USD", 1, differDardanellesChargesAmount, 0,
										"ADDITIONAL SYSTEM GENERATED - NET DARDANELLES COST FOR "
												+ bean.getVoyageCode().trim(),
										null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
										bean.getSectorCode().trim(), "5011", differDardanellesChargesAmount, 0, sl_no,
										null, null, bean.getPortCode().trim(), null, null, null, null, null,
										bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(),
										referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate
						.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "20050002", "USD", 1, 0, differDardanellesChargesAmount,
										"ADDITIONAL SYSTEM GENERATED - NET DARDANELLES COST FOR "
												+ bean.getVoyageCode().trim(),
										null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
										bean.getSectorCode().trim(), "2005", 0, differDardanellesChargesAmount, sl_no,
										null, null, bean.getPortCode().trim(), null, null, null, null, null,
										bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(),
										referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "DARDANELLES", journalNumber,
								dardanellesChargeCostOld, dardanellesChargeCost, differDardanellesChargesAmount,
								"M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveSuezCanalTransitCharges(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double suezCanalTransitChargeCost = 0.0, suezCanalTransitChargeCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, suezCanalTransitChargeCostOldCount = 0, suezCanalTransitChargeCostCount = 0;

		try {

			suezCanalTransitChargeCostOldCount = jdbcTemplate
					.queryForObject(EstimatesQueryUtil.GET_COST_OLD_COUNT,
							new Object[] { bean.getVoyageCode().trim(), "SUEZ CANAL TRANSIT CHARGES",
									bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (suezCanalTransitChargeCostOldCount > 0) {
				suezCanalTransitChargeCostOld = jdbcTemplate
						.queryForObject(EstimatesQueryUtil.GET_COST_OLD,
								new Object[] { bean.getVoyageCode().trim(), "SUEZ CANAL TRANSIT CHARGES",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			suezCanalTransitChargeCostCount = jdbcTemplate.queryForObject(
					VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES_DEPARTURE_COUNT,
					new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (suezCanalTransitChargeCostCount > 0) {
				suezCanalTransitChargeCost = jdbcTemplate.queryForObject(
						VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES, new Object[] {
								bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },
						Double.class);
			}

			if (!suezCanalTransitChargeCost.equals(suezCanalTransitChargeCostOld) && suezCanalTransitChargeCost != 0
					&& suezCanalTransitChargeCost != 0.0 && suezCanalTransitChargeCostOld != 0
					&& suezCanalTransitChargeCostOld != 0.0
					&& (suezCanalTransitChargeCost > suezCanalTransitChargeCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateSuezCanalTransitChargesAmount = (suezCanalTransitChargeCost > suezCanalTransitChargeCostOld)
						? (suezCanalTransitChargeCostOld + (suezCanalTransitChargeCost - suezCanalTransitChargeCostOld))
						: (suezCanalTransitChargeCostOld
								+ (suezCanalTransitChargeCostOld - suezCanalTransitChargeCost));
				Double differSuezCanalTransitChargesAmount = (suezCanalTransitChargeCost > suezCanalTransitChargeCostOld)
						? (suezCanalTransitChargeCost - suezCanalTransitChargeCostOld)
						: (suezCanalTransitChargeCostOld - suezCanalTransitChargeCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateSuezCanalTransitChargesAmount, updateSuezCanalTransitChargesAmount,
								updateSuezCanalTransitChargesAmount, updateSuezCanalTransitChargesAmount, journalNumber,
								journalNumber, bean.getVoyageCode().trim(), "SUEZ CANAL TRANSIT CHARGES",
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateSuezCanalTransitChargesAmount, bean.getVoyageCode().trim(),
								bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()),
								"SUEZ CANAL TRANSIT CHARGES" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50110015", "USD", 1, differSuezCanalTransitChargesAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET SUEZ CANAL TRANSIT CHARGES COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5011", updateSuezCanalTransitChargesAmount, 0, sl_no,
								null, null, bean.getPortCode().trim(), null, null, null, null, null,
								bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(), referenceNo,
								null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050033", "USD", 1, 0, updateSuezCanalTransitChargesAmount,
								"ADDITIONAL SYSTEM GENERATED - NET SUEZ CANAL TRANSIT CHARGES COST FOR "
										+ bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, updateSuezCanalTransitChargesAmount, sl_no,
								null, null, bean.getPortCode().trim(), null, null, null, null, null,
								bean.getCompanycode().trim(), null, null, null, bean.getPortseq().trim(), referenceNo,
								null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "SUEZ CANAL TRANSIT CHARGES", journalNumber,
								suezCanalTransitChargeCostOld, suezCanalTransitChargeCost,
								differSuezCanalTransitChargesAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean getAdditionalApproveOvertimeCost(CommonUtilityBean bean) {
		boolean isSuccess = false;
		Double overtimeCost = 0.0, overtimeCostOld = 0.0;
		String journalNumber = "", referenceNo = "", sCurrentYear = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		sCurrentYear = dateFormat.format(new Date());
		int sl_no = 1, overtimeCostOldCount = 0, overtimeCostCount = 0;

		try {

			overtimeCostOldCount = jdbcTemplate
					.queryForObject(
							EstimatesQueryUtil.GET_COST_OLD_COUNT, new Object[] { bean.getVoyageCode().trim(),
									"Overtime", bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
							Integer.class);
			if (overtimeCostOldCount > 0) {
				overtimeCostOld = jdbcTemplate
						.queryForObject(
								EstimatesQueryUtil.GET_COST_OLD, new Object[] { bean.getVoyageCode().trim(), "Overtime",
										bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) },
								Double.class);
			}

			overtimeCostCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_OVERTIME_CHARGES_COUNT,
					new Object[] { bean.getPortCode().trim() }, Integer.class);
			if (overtimeCostCount > 0) {
				overtimeCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_OVERTIME_CHARGES,
						new Object[] {bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() },Double.class);
			}

			if (!overtimeCost.equals(overtimeCostOld) && overtimeCost != 0 && overtimeCost != 0.0
					&& overtimeCostOld != 0 && overtimeCostOld != 0.0 && (overtimeCost > overtimeCostOld)) {
				
				if (!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath,
							"https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageCode(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageCode());
				}
				
				journalNumber = generateJournalNumber(bean.getCompanycode().trim(), bean);
				referenceNo = getReferenceNo(bean.getCompanycode().trim(), journalNumber);
				Double updateOvertimeCostAmount = (overtimeCost > overtimeCostOld)
						? (overtimeCostOld + (overtimeCost - overtimeCostOld))
						: (overtimeCostOld + (overtimeCostOld - overtimeCost));
				Double differOvertimeCostAmount = (overtimeCost > overtimeCostOld) ? (overtimeCost - overtimeCostOld)
						: (overtimeCostOld - overtimeCost);

				jdbcTemplate.update(EstimatesQueryUtil.ESTIMATES_DTL_UPDATE,
						new Object[] { updateOvertimeCostAmount, updateOvertimeCostAmount, updateOvertimeCostAmount,
								updateOvertimeCostAmount, journalNumber, journalNumber, bean.getVoyageCode().trim(),
								"Overtime", bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

				jdbcTemplate.update(EstimatesQueryUtil.BREAKUP_UPDATE_OTHER,
						new Object[] { updateOvertimeCostAmount, bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Overtime" });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, sCurrentYear,
								"Auto Approved Estimate Additional Accounting for - " + bean.getVoyageCode().trim(),
								"M001", bean.getCompanycode().trim(), referenceNo, null });
				
				String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
				String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
				String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

				String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName + "&journalNumber="
						+ journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba + "&fileAqabaName="
						+ fileNameAqaba;

				System.out.println("Request URL: " + requestUrl);

				try {
					URL url = new URL(requestUrl);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");

					int responseCode = connection.getResponseCode();
					System.out.println("Response Code: " + responseCode);

					if (responseCode == HttpURLConnection.HTTP_OK) {
						try (InputStream inputStream = connection.getInputStream();
								FileOutputStream outputStream = new FileOutputStream(new File("localFile.xlsx"))) {
							byte[] buffer = new byte[4096];
							int bytesRead;
							while ((bytesRead = inputStream.read(buffer)) != -1) {
								outputStream.write(buffer, 0, bytesRead); // Write bytes to file
							}
							System.out.println("File downloaded successfully.");
						}
					} else {
						System.out.println("Error: HTTP response code " + responseCode);

						InputStream errorStream = connection.getErrorStream();
						if (errorStream != null) {
							StringBuilder errorResponse = new StringBuilder();
							BufferedReader reader = new BufferedReader(
									new InputStreamReader(errorStream, StandardCharsets.UTF_8));
							String line;
							while ((line = reader.readLine()) != null) {
								errorResponse.append(line).append("\n");
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "50080002", "USD", 1, differOvertimeCostAmount, 0,
								"ADDITIONAL SYSTEM GENERATED - NET OVERTIME COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "5008", differOvertimeCostAmount, 0, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				sl_no++;

				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "20050002", "USD", 1, 0, differOvertimeCostAmount,
								"ADDITIONAL SYSTEM GENERATED - NET OVERTIME COST FOR " + bean.getVoyageCode().trim(),
								null, bean.getVoyageCode().trim(), bean.getVesselCode().trim(),
								bean.getSectorCode().trim(), "2005", 0, differOvertimeCostAmount, sl_no, null, null,
								bean.getPortCode().trim(), null, null, null, null, null, bean.getCompanycode().trim(),
								null, null, null, bean.getPortseq().trim(), referenceNo, null, null, null });

				jdbcTemplate.update(EstimatesQueryUtil.ADD_ADDITIONAL_JVPR_DETAILS,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(),
								Integer.parseInt(bean.getPortseq().trim()), "Overtime", journalNumber, overtimeCostOld,
								overtimeCost, differOvertimeCostAmount, "M001" });

				isSuccess = true;
			} else {
				System.out.println("Approved Amount & Corrected Approved Amount Are Same...");
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private String generateJournalNumber(String companyCode, CommonUtilityBean bean) {
		// TODO Auto-generated method stub
		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate
				.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { companyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			sCurrentYear = dateFormat.format(new Date());
			sCurrentYear = sCurrentYear.substring(8);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName + "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN,
						new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
					System.out.println("JournalNo:" + journalNo);
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO,
						new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
					System.out.println("JournalNo1:" + journalNo);
				}
			}
		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	private String getReferenceNo(String companyCode, String journalNumber) {
		// TODO Auto-generated method stub
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(companyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(companyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}
		return refno;
	}

	public static double round(double value, int places) {
		if (places < 0)
			throw new IllegalArgumentException();
		long factor = (long) Math.pow(10, places);
		value = value * factor;
		long tmp = Math.round(value);
		return (double) tmp / factor;
	}

	private void jvMailAlert(String schedularSeqId, String ip) throws Exception {
		Connection conn = null;
		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			Email email = new Email();

			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date dateobj = new Date();
			System.out.println(df.format(dateobj));

			boolean flag = false;
			System.out.println("Additional JVPR Posting Scheduler, Row count is flag:" + flag);

			StringBuffer st = new StringBuffer();

			st.append("<html><body>");

			st.append("\n\n\n\n Dear All,<br>");
			st.append(
					"\n\n &nbsp;&nbsp;&nbsp;  Please Find the Additional Approved Journal Voucher Details.,<br><br><br><br> ");

			st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<tr style='background-color: yellow;'><td align='center' height='22' colspan = '8'><FONT face=Verdana size=2><b>Additional Approved Estimate JVPR Details.</b></FONT></td></tr>"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL NO.</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL DATE</b></font></TD>"
							+ "<TD align='center' width='25%' height='22' ><FONT face=Verdana size=2><b>JOURNAL NARRATION</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></td>"
							+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>PORT</b></font></TD>"
							+ "</TR>");

			String finalquery = " select a.journal_no as journal_no, to_char(journal_date,'DD/MM/YYYY') as journal_date, b.journal_narration as journal_narration, "
					+ " journal_voyage, concat(b.port_sequence,'-',COALESCE(b.port,'') ) as port, sum(journal_creditusd) as amount from journalvoucher_hdr a "
					+ " inner join journalvoucher_dtl b on a.journal_no=b.journal_no where a.journal_no like '%MJVPR%' and journal_created_dt::date =now()::date "
					+ " and a.journal_narration like 'Auto Approved Estimate Additional Accounting%' group by a.journal_no, journal_date, b.journal_narration, "
					+ " journal_voyage, port, port_sequence order by a.journal_no ";

			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			ResultSet rs3 = pst3.executeQuery();

			flag = false;

			while (rs3.next()) {

				st.append(
						"<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("journal_no")
								+ "</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("journal_date")
								+ "</font></TD><TD align='left' style='padding-left: 10px'; width='25%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("journal_narration")
								+ "</font></TD><TD align='left' style='padding-left: 10px';  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("journal_voyage")
								+ "</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString("port") + "</font></TD></TR>");
				flag = true;
			}

			if (!flag) {

				st.append("<tr>");
				st.append(
						"<TD align='center'  width='100%' height='22' colspan = '8'  > <FONT face=Verdana size=2 color='Red'>No Records Found!</font></TD>");
				st.append("</tr>");

			}

			st.append("</table>");
			st.append("\n\n\n\nThanks,\n\n<br>");
			st.append("\n\n Team - Feeder Support");
			st.append("</body></html>");
			System.out.println("Row count is flag:" + flag);

			rs3.close();
			pst3.close();

			String from = "appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in" };

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("MARSALINER Additional Automated JVPR List - " + df.format(dateobj));

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			/*PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Additional JVPR Posting Scheduler End");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();*/

			sendMail(email, "");

			System.out.println("Additional JVPR Posting Scheduler ###END###");

			String msg = "Success";
			/*schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);*/

		} catch (Exception e) {
			e.printStackTrace();
			/*schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());*/
			throw e;
		} finally {
			conn.close();
		}
	}

}
