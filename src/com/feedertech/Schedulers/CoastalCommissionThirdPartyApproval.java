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
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.costingschedulerlog.CostingSchedulerLog;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportDAO;

@Component("CoastalCommissionThirdPartyApproval")
public class CoastalCommissionThirdPartyApproval extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	TransRevenueReportDAO resn;

	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;

	@Autowired
	CostingSchedulerLog costingLog;
		
	private static int costingSchedulerId;
	
	private static String scheduleId;

	@Value("${scheduler.CoastalCommissionThirdPartyApproval}")
	public void setScheduleId(String val) {
		CoastalCommissionThirdPartyApproval.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {
			System.out.println("Estimate Coastal Commission Slot Approval ####START####");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rs = null, rs1 = null, rs2 = null, rs3 = null, rs4 = null, rs5 = null, rs6 = null, rs7 = null, rsSeqmanual = null;
			PreparedStatement pst = null, pst1 = null, pst2 = null, pst3 = null, pst4 = null, pst5 = null, pst6 = null, pst7 = null;
			Statement stq = null;
			Statement stq1 = null;

			// Log Updation Start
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
			psl.setString(2, "CoastalCommissionThirdPartyVoyage scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();*/

			StringBuffer st = new StringBuffer();
			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();
			// Log Updation End

			String query1 = "set datestyle to DMY";
			stq1 = conn.createStatement();
			stq1.executeUpdate(query1);
			stq1.close();

//			String piaquery = " with approved as(select distinct voyage_code from estimates where status = 'A' order by voyage_code) "
//					+ " select distinct lo.voyage_id,pol,port_sequence,pod,pod_seq,coalesce(loading_id,'') loading_id, company_wise from loading_summary lo, voyage vy where lo.voyage_id = vy.voyage_id "
//					+ " and activity_code in ('A0003') and sector_id not in ('IWCS','SMILE','CCG SERVICE','TCT') and loading_id in (select loading_id from loading_summary "
//					+ " where coalesce(estimated_tax, 'N') = 'N') and approved_dt :: date >= '2023-12-24'  and loading_id not in ( select loading_id  from pq_estimate_missed_charges) "
//					+ " and lo.slot_code ='BA1000' and loading_id not in (select loading_id from loading_summary where coalesce(estimated_tax, 'N') = 'N' and pol like 'JEA%' and pod like 'AECSP%') "
//					+ " and lo.voyage_id not in (select * from approved) order by lo.voyage_id,pol,port_sequence ";
			
//			String piaquery = " select distinct lo.voyage_id,pol,port_sequence,pod,pod_seq,coalesce(loading_id,'') loading_id, company_wise from loading_summary lo, voyage vy where lo.voyage_id = vy.voyage_id "
//					+ " and activity_code in ('A0003') and sector_id not in ('IWCS','SMILE','CCG SERVICE','TCT') and loading_id in (select loading_id from loading_summary "
//					+ " where coalesce(estimated_tax, 'N') = 'N') and approved_dt :: date >= '2023-12-24'  and loading_id not in ( select loading_id  from pq_estimate_missed_charges) "
//					+ " and lo.slot_code ='BA1000' and loading_id not in (select loading_id from loading_summary where coalesce(estimated_tax, 'N') = 'N' and pol like 'JEA%' and pod like 'AECSP%') order by lo.voyage_id,pol,port_sequence ";
			
			costingSchedulerId = costingLog.addSchedulerStartLog("CoastalCommissionThirdPartyApproval");

			String piaquery = " select distinct lo.voyage_id,pol,port_sequence,pod,pod_seq,coalesce(loading_id,'') loading_id, company_wise from loading_summary lo, voyage vy where lo.voyage_id = vy.voyage_id "
					+ " and activity_code in ('A0003') and sector_id not in ('IWCS','SMILE','CCG SERVICE','TCT') and loading_id in (select loading_id from loading_summary "
					+ " where coalesce(estimated_tax, 'N') = 'N') and approved_dt :: date >= '2024-01-01' and loading_id not in (select loading_id  from pq_estimate_missed_charges) "
					+ " and lo.slot_code ='BA1000' and loading_id not in (select loading_id from loading_summary where coalesce(estimated_tax, 'N') = 'N' and pol like 'JEA%' and pod like 'AECSP%') "
					+ " and loading_id in (select loading_id from rebate_applicable_loadings) order by lo.voyage_id,pol,port_sequence ";

			pst = conn.prepareStatement(piaquery);
			List<CommonUtilityBean> pialist = new ArrayList<>();
			rs = pst.executeQuery();
			int i = 1;
			
			List<String> rvcCaptureList = new ArrayList<>();
			List<String> voyagesLog = new ArrayList<>();

			while (rs.next()) {
				CommonUtilityBean schBean = new CommonUtilityBean();
				String voyage = rs.getString("voyage_id");
				String port = rs.getString("pol");
				String portSeq = rs.getString("port_sequence");
				String pod = rs.getString("pod");
				String podSeq = rs.getString("pod_seq");
				String loadingId = rs.getString("loading_id");
				String companyCode = rs.getString("company_wise");
				voyagesLog.add(rs.getString("voyage_id"));

				schBean.setLoading_id(loadingId);
				schBean.setCompanycode(companyCode);

				String slotCost = " select quotation_no, coalesce(sum(total),0) as tcAmountOpr, coalesce(sum(rebate),0) as rebate from vw_pq_report_with_loading(?,?) "
						+ " group by quotation_no, loading_id having coalesce(sum(rebate), 0) > 0 ";
				pst1 = conn.prepareStatement(slotCost);
				pst1.setString(1, voyage);
				pst1.setString(2, loadingId);
				rs1 = pst1.executeQuery();

				while (rs1.next()) {

					schBean.setVoyageName(voyage);
					schBean.setPortCode(port);
					schBean.setPortseq(portSeq);
					schBean.setPod(pod);
					schBean.setPodSeq(podSeq);
					schBean.setRevenue(rs1.getDouble("tcAmountOpr"));
					schBean.setRebate(rs1.getDouble("rebate"));
					schBean.setPaymentTerm(rs1.getString("quotation_no"));

				}

				if (schBean.getPaymentTerm() != null && schBean.getLoading_id() != null) {
					pialist.add(schBean);
				}
				System.out.println("Completed The Count : " + i);
				i++;
			}
			
			costingLog.addVoyagesLog(costingSchedulerId, voyagesLog);

			String fileName = "";

			for (CommonUtilityBean bean : pialist) {
				
				try {
				
				if(!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath, "https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageName(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageName());
				}
				
				String approveDate = "";
				
				int count = 0;
				int loadingApprovedCount = 0;
				
				// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
				
				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate.queryForObject(
							"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
							+ " between fromdate::date and todate::date ",
							new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}

				// END

				String coastalCommissionCostCheckEstimate = " select count(*) as count from estimates_dtl where costtype = 'Coastal Commission Cost' and VOYAGE_CODE = ? "
						+ " and port = ? and PORT_SEQUENCE = ? and PURCHASE_QUOT = ? and loading_id = ? and journal_no is not null and journal_no !='' ";

				Integer coastalCommissionDuplicateEstimateCount = jdbcTemplate.queryForObject(coastalCommissionCostCheckEstimate,
						new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), 
								bean.getPaymentTerm().trim(), bean.getLoading_id().trim() }, Integer.class);

				if (bean.getRebate() > 0 && coastalCommissionDuplicateEstimateCount == 0) {

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code, vessel_code, sector_code from estimates where voyage_code = ? ";

						pst2 = conn.prepareStatement(chkEstimate);
						pst2.setString(1, bean.getVoyageName());
						rs2 = pst2.executeQuery();

						while (rs2.next()) {
							estimateCode = rs2.getString("estimate_code");
							vesselCode = rs2.getString("vessel_code");
							sectorCode = rs2.getString("sector_code");
						}

						if (estimateCode != null && !"".equalsIgnoreCase(estimateCode)) {

							Estimates estimatesObj = new Estimates();

							estimatesObj.setVesselCode(vesselCode);
							estimatesObj.setSectorCode(sectorCode);
							estimatesObj.setSectorName(sectorCode);
							estimatesObj.setVoyageId(bean.getVoyageName());
							estimatesObj.setCurrencyCode("USD");
							estimatesObj.setExchangeRate(1);
							estimatesObj.setPortCode(bean.getPortCode());
							estimatesObj.setPortSeq(bean.getPortseq().trim());
							estimatesObj.setEstimateCode(estimateCode);
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype = 'Coastal Commission Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? "
									+ " and port = ? and PORT_SEQUENCE =? and pod = ? and pod_sequence = ? and purchase_quot = ? and loading_id = ? ";

							jdbcTemplate.update(deleteExisting, new Object[] { estimateCode.trim(), bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()),
									bean.getPod().trim(), Integer.parseInt(bean.getPodSeq().trim()), bean.getPaymentTerm().trim(), bean.getLoading_id().trim() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot,loading_id) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Coastal Commission Cost");
							estimatesDtlBean.setBcAmount(bean.getRebate());
							String remarks = "SYSTEM GENERATED - COASTAL COMMISSION REBATE RECEIVABLE FOR THIRD PARTY VOYAGE - " + bean.getVoyageName(), drAccountHead = "10090018",
									crAccountHead = "40000011";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							estimatesDtlBean.setPod(bean.getPod());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
							else
								estimatesDtlBean.setPodSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Coastal Commission Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead,
											bean.getVoyageName(), estimatesDtlBean.getPolSeq(), null, estimatesDtlBean.getPod(), estimatesDtlBean.getPodSeq(), null,
											estimatesDtlBean.getPurchasequotno().trim(), bean.getLoading_id().trim() });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");

						} else {

							Estimates estimatesObj = new Estimates();
							estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
							estimatesObj.setPortCode(bean.getPortCode());
							estimatesObj.setPortSeq(bean.getPortseq().trim());
							estimatesObj.setEstimateCode(estimateCode);

							Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS, new BeanPropertyRowMapper<>(Estimates.class),
									bean.getVoyageName());
							String query = " set datestyle to DMY";
							jdbcTemplate.execute(query);
							estimatesObj.setSectorCode(expectedDay.getSectorCode());
							estimatesObj.setSectorName(expectedDay.getSectorName());
							estimatesObj.setExpectedRvDays(expectedDay.getExpectedRvDays());
							estimatesObj.setActivity(expectedDay.getActivity());
							estimatesObj.setVesselOperator(expectedDay.getVesselOperator());
							estimatesObj.setCompanyLocation(expectedDay.getCompanyLocation());
							estimatesObj.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
							estimatesObj.setVesselCode(expectedDay.getVesselCode());
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { bean.getVoyageName() });
							for (Map row : rows) {
								if (row.get("total_no_voy_days") != null && !row.get("total_no_voy_days").toString().trim().isEmpty()) {
									double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
									if (actualRvDays > 0) {
										estimatesObj.setActualRvDays(roundTwoDecimals(actualRvDays));
									} else {
										estimatesObj.setActualRvDays(0);
									}
								} else {
									estimatesObj.setActualRvDays(0);
								}
								estimatesObj.setVoyCommenceDt(row.get("commence_date") == null ? "" : String.valueOf(row.get("commence_date")));
								estimatesObj.setVoyCompletionDt(row.get("completion_date") == null ? "" : String.valueOf(row.get("completion_date")));
								System.out.println("Commence date: " + estimatesObj.getVoyCommenceDt());

							}
							if (expectedDay.getExpectedRvDays() > 0) {
								estimatesObj.setExpectedRvDays(roundTwoDecimals(expectedDay.getExpectedRvDays()));
							} else {
								estimatesObj.setExpectedRvDays(0);
							}

							estimatesObj.setVoyageId(bean.getVoyageName());
							estimatesObj.setCurrencyCode("USD");
							estimatesObj.setExchangeRate(1);
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
									+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
									+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

							jdbcTemplate.update(insertEstimateQuery,
									new Object[] { estimateCode, estimatesObj.getVesselCode(), estimatesObj.getVoyageId(), estimatesObj.getSectorCode(),
											String.valueOf(estimatesObj.getExpectedRvDays()), String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
											"Auto Approved Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001", estimatesObj.getCompanyCode(), "P",
											estimatesObj.getPortCode(), estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot,loading_id) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Coastal Commission Cost");
							estimatesDtlBean.setBcAmount(bean.getRebate());
							String remarks = "SYSTEM GENERATED - COASTAL COMMISSION REBATE RECEIVABLE FOR THIRD PARTY VOYAGE - " + bean.getVoyageName(), drAccountHead = "10090018",
									crAccountHead = "40000011";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							estimatesDtlBean.setPod(bean.getPod());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
							else
								estimatesDtlBean.setPodSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Coastal Commission Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead,
											estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), null, estimatesDtlBean.getPod(), estimatesDtlBean.getPodSeq(), null,
											estimatesDtlBean.getPurchasequotno(), bean.getLoading_id().trim() });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						}
						
						if (bean.getRebate() > 0)
							loadingStatusUpdate(bean.getLoading_id());
					}
				
			} catch(Exception e) {
				e.printStackTrace();
				costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(CommonUtil.checkEmptyString(bean.getPortseq())), "Coastal Commission Cost", e);
				
			}

			}

			System.out.println("Estimate Coastal Commission Slot Approval End................");
			costingLog.addSchedulerEndLog(costingSchedulerId);

			jvMailAlert(schedularSeqId, ip);
			pst.close();
			rs.close();

		} catch (Exception e) {
			System.out.println("Estimate Coastal Commission Slot ####ERROR####");
			costingLog.addSchedulerErrorLog(costingSchedulerId, e);
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}
	}

	public boolean ApproveEstimate(EstimatesDtlBean estimatesDtlBean, Estimates estimatesObj, String drAccountHead, String crAccountHead, String fileName, String fileNameAqaba) {

		try {

			System.out.println("cost type =" + estimatesDtlBean.getCostType() + ": " + estimatesDtlBean.getJournalNo());

			String userId = "M001";
			String companycode = estimatesObj.getCompanyCode().trim();
			String journalNumber = "";
			String refernceNo = "";
			String queryChk = "select count(*) from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
					+ "where journal_voyage=? and port=? and port_sequence=?	and journal_date::date = now()::date and jvd.journal_no like 'MJVPR%'";
			String queryChk1 = "select jvh.journal_no from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
					+ "where journal_voyage=? and port=? and port_sequence=?	and journal_date::date = now()::date and jvd.journal_no like 'MJVPR%' limit 1";
			String queryChk2 = "select jvh.ref_no from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
					+ "where journal_voyage=? and port=? and port_sequence=?	and journal_date::date = now()::date and jvd.journal_no like 'MJVPR%' limit 1";

			Integer count = jdbcTemplate.queryForObject(queryChk, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq() },
					Integer.class);
			if (count == 0) {
				journalNumber = generateJournalNumber(companycode, estimatesObj);
				refernceNo = getRefernceNo(companycode, journalNumber);
			} else {
				journalNumber = jdbcTemplate.queryForObject(queryChk1, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq() },
						String.class);
				refernceNo = jdbcTemplate.queryForObject(queryChk2, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq() },
						String.class);

			}

			String remarks = estimatesObj.getRemarks() + " " + estimatesObj.getVoyageId() + " Actual Days: " + estimatesObj.getActualRvDays();

			estimatesDtlBean.setCurrency("USD");
			estimatesDtlBean.setExchangeRate(1);
			estimatesObj.setJvDate(estimatesObj.getCreated_date());

			if (estimatesDtlBean.getBcAmount() != 0) {

				boolean isJvHeader = true;
				int iJvDtlCount = 1;

				if (count == 0) {
					if (isJvHeader) {
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, estimatesObj.getJvDate(),
								"Auto Approved Estimate accounting for - " + estimatesObj.getVoyageId(), userId, estimatesObj.getCompanyCode(), refernceNo, null });
						isJvHeader = false;
						
						// ADDED BY SUNDAR FOR RVC FILE CAPTURING (Supporting _ JVPR Entries) -- (Supporting File _ System Entry)
						
						String baseUrl = "https://80.227.247.14:8041/MARSALINER/app/vendorPortMapping/downloadFile";
						String fileUrl = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileName.trim();
						String fileUrlAqaba = "http://213.42.28.16:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();

						// Directly construct the full URL as a plain string
						String requestUrl = baseUrl + "?fileURLPath=" + fileUrl + "&fileName=" + fileName
								+ "&journalNumber=" + journalNumber.trim() + "&fileAqabaURLPath=" + fileUrlAqaba
								+ "&fileAqabaName=" + fileNameAqaba;

						System.out.println("Request URL: " + requestUrl);

						try {
							URL url = new URL(requestUrl);
							HttpURLConnection connection = (HttpURLConnection) url.openConnection();
							connection.setRequestMethod("POST");

							int responseCode = connection.getResponseCode();
							System.out.println("Response Code: " + responseCode);

							if (responseCode == HttpURLConnection.HTTP_OK) {
								// Reading input stream and writing to a file
								try (InputStream inputStream = connection.getInputStream();
										FileOutputStream outputStream = new FileOutputStream(
												new File("localFile.xlsx"))) {
									byte[] buffer = new byte[4096];
									int bytesRead;
									while ((bytesRead = inputStream.read(buffer)) != -1) {
										outputStream.write(buffer, 0, bytesRead); // Write bytes to file
									}
									System.out.println("File downloaded successfully.");
								}
							} else {
								System.out.println("Error: HTTP response code " + responseCode);

								// Reading error stream
								InputStream errorStream = connection.getErrorStream();
								if (errorStream != null) {
									StringBuilder errorResponse = new StringBuilder();
									BufferedReader reader = new BufferedReader(
											new InputStreamReader(errorStream, StandardCharsets.UTF_8));
									String line;
									while ((line = reader.readLine()) != null) {
										errorResponse.append(line).append("\n");
									}
									/*System.out.println("Error Content: " + errorResponse.toString());*/
								}
							}
						} catch (Exception e) {
							e.printStackTrace();
						}
						
						// END
						
					}
				}

				System.out.println("port " + estimatesDtlBean.getPort() + "draccoount: " + drAccountHead + " : ");
				int sl_no = 0;
				if (count > 0) {

					if (estimatesDtlBean.getOtherRemarks().contains("NET AGENCY COST") || estimatesDtlBean.getOtherRemarks().contains("NET THC COST")) {

						String queryChkDup = "select count(*) from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
								+ "where journal_voyage=? and port=? and port_sequence=? and journal_date::date = now()::date and jvd.journal_narration = ? and jvd.journal_no like 'MJVPR%'";

						int dtlCnt = jdbcTemplate.queryForObject(queryChkDup,
								new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq(), estimatesDtlBean.getOtherRemarks() },
								Integer.class);

						if (dtlCnt > 0) {
							String queryChkDup1 = "select string_agg(sl_no::text,',') slNo from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
									+ "where journal_voyage=? and port=? and port_sequence=? and journal_date::date = now()::date and jvd.journal_narration = ? and jvd.journal_no like 'MJVPR%'";

							String slNo = jdbcTemplate.queryForObject(queryChkDup1,
									new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq(), estimatesDtlBean.getOtherRemarks() },
									String.class);

							String delDuplicate = "delete from JOURNALVOUCHER_DTL where journal_no = ? and sl_no in (" + slNo + ")";

							jdbcTemplate.update(delDuplicate, new Object[] { journalNumber });
						}

					}

					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from JOURNALVOUCHER_DTL where journal_no = ? ", new Object[] { journalNumber },
							Integer.class);

					iJvDtlCount = 1 + sl_no;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, drAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), estimatesDtlBean.getBcAmount(), 0,
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									drAccountHead.substring(0, 4), estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, crAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									crAccountHead.substring(0, 4), 0, estimatesDtlBean.getBcAmount(), iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });

					iJvDtlCount++;

					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ? and port_sequence =? ",
							new Object[] { estimatesObj.getEstimateCode(), Integer.parseInt(estimatesObj.getPortSeq().trim()) }, Integer.class);

					jdbcTemplate.update(EstimatesQueryUtil.UPDATE_ESTIMATES_DTL_JOURNALNO_THIRDPARTY,
							new Object[] { journalNumber, estimatesDtlBean.getBcAmount(), estimatesObj.getEstimateCode(), sl_no });
				} else {
					
					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from JOURNALVOUCHER_DTL where journal_no = ? ", new Object[] { journalNumber },
							Integer.class);

					iJvDtlCount = 1 + sl_no;

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, drAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), estimatesDtlBean.getBcAmount(), 0,
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									drAccountHead.substring(0, 4), estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, crAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									crAccountHead.substring(0, 4), 0, estimatesDtlBean.getBcAmount(), iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });

					iJvDtlCount++;

					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ? and port_sequence =? ",
							new Object[] { estimatesObj.getEstimateCode(), Integer.parseInt(estimatesObj.getPortSeq().trim()) }, Integer.class);

					jdbcTemplate.update(EstimatesQueryUtil.UPDATE_ESTIMATES_DTL_JOURNALNO_THIRDPARTY,
							new Object[] { journalNumber, estimatesDtlBean.getBcAmount(), estimatesObj.getEstimateCode(), sl_no });
				}

				int approvedCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_EST_STATUS_COUNT, new Object[] { estimatesObj.getEstimateCode() }, Integer.class);
				System.out.println("Approved Count: " + approvedCount);
				if (approvedCount == 0) {
					jdbcTemplate.update(EstimatesQueryUtil.UPDATE_ESTIMATES_HDR_STATUS, new Object[] { "A", userId, estimatesObj.getEstimateCode() });
				} else {
					jdbcTemplate.update(EstimatesQueryUtil.UPDATE_ESTIMATES_HDR_STATUS, new Object[] { "PA", userId, estimatesObj.getEstimateCode() });
				}
			}

		} catch (Exception ex) {
			costingLog.insertErrorLog(costingSchedulerId, estimatesObj.getVoyageId(), estimatesDtlBean.getPort() != null ? estimatesDtlBean.getPort() : estimatesObj.getPortCode(), CommonUtil.checkEmptyString(estimatesObj.getPortSeq()), crAccountHead, ex);
			ex.printStackTrace();
		}

		return true;
	}

	public boolean loadingStatusUpdate(String loadingId) {
		try {
			System.out.println("Loading No: " + loadingId);
			if (!"".equalsIgnoreCase(loadingId) && loadingId != null) {
				jdbcTemplate.update(EstimatesQueryUtil.UPDATE_LOADING_TAX_STATUS, new Object[] { "A", loadingId });
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}

	public String generateJournalNumber(String sCompanyCode, Estimates estObj) {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {

			if (estObj.getJvDate() != null) {

				sCurrentYear = estObj.getJvDate();
			} else {
				sCurrentYear = estObj.getCreated_date();

			}
			sCurrentYear = sCurrentYear.substring(8);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName + "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	public void jvMailAlert(String schedularSeqId, String ip) throws Exception {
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
			System.out.println("Slot Estimate Mails Scheduler , Row count is flag:" + flag);

			StringBuffer st = new StringBuffer();

			st.append("<html><body>");

			st.append("\n\n\n\n Dear All,<br>");
			st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the estimate approved journal voucher details.,<br><br><br><br> ");

			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "</b></FONT></td></tr></TABLE><br> ");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
					+ "<tr style='background-color: yellow;'><td align='center' height='22' colspan = '8'><FONT face=Verdana size=2><b>Approved Estimate JVPR Details.</b></FONT></td></tr>"
					+ "<TR style='background-color: yellow;'>" + "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL NO.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL DATE</b></font></TD>"
					+ "<TD align='center' width='25%' height='22' ><FONT face=Verdana size=2><b>JOURNAL NARRATION</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></td>"
					+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>PORT</b></font></TD>" + "</TR>");

			String finalquery = "select a.journal_no as journal_no,to_char(journal_date,'DD/MM/YYYY') as journal_date,b.journal_narration as journal_narration,journal_voyage,"
					+ "concat(b.port_sequence,'-',COALESCE(b.port,'') ) as port,sum(journal_creditusd) as amount from journalvoucher_hdr a inner join journalvoucher_dtl b on"
					+ " a.journal_no=b.journal_no where a.journal_no like '%MJVPR%' and journal_created_dt::date =now()::date and a.journal_narration "
					+ "like 'Auto Approved Estimate%' group by a.journal_no,journal_date,b.journal_narration,journal_voyage,port,port_sequence order by a.journal_no ";

			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			ResultSet rs3 = pst3.executeQuery();

			flag = false;

			while (rs3.next()) {

				st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("journal_no")
						+ "</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("journal_date")
						+ "</font></TD><TD align='left' style='padding-left: 10px'; width='25%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("journal_narration")
						+ "</font></TD><TD align='left' style='padding-left: 10px';  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("journal_voyage")
						+ "</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("port")
						+ "</font></TD></TR>");
				flag = true;
			}

			if (!flag) {

				st.append("<tr>");
				st.append("<TD align='center'  width='100%' height='22' colspan = '8'  > <FONT face=Verdana size=2 color='Red'>No Records Found!</font></TD>");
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
			String[] to = { "appsupport@marsaocean.com" };

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("MARSALINER Automated Coastal Commission JVPR List - " + df.format(dateobj));
			String[] bccMail = { "support@paragondynamics.in", "marsafeeders@gmail.com" };
			email.setBccEmailAddress(bccMail);

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			/*PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "CoastalCommissionThirdPartyVoyage scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();

			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);*/
			
			sendMail(email, "");

			System.out.println("CoastalCommissionThirdPartyVoyage scheduler end");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}
	}

	double roundTwoDecimals(double d) {
		DecimalFormat twoDForm = new DecimalFormat("#.##");
		return Double.valueOf(twoDForm.format(d));
	}

}
