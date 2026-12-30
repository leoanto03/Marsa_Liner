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
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportDAO;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;

@Component("EstimatesAutoApprovalFreight")
public class EstimatesAutoApprovalFreight extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransRevenueReportDAO resn;

	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;

	private static String scheduleId;

	@Value("${scheduler.EstimatesAutoApprovalFreight}")
	public void setScheduleId(String val) {
		EstimatesAutoApprovalFreight.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {
			System.out.println("EstimatesAutoApprovalFreight ####START####");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rs = null, rs2 = null, rsSeqmanual = null;
			PreparedStatement pst = null, pst2 = null;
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

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "EstimatesAutoApprovalFreightTax scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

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

			String piaquery =""
					+ "select distinct lo.voyage_id, pol, lo.port_sequence, company_wise, v.activity_code, third_party ,'' as loading_id "
					+ " from loading_summary lo, voyage_port vy, Voyage v "
					+ " where lo.voyage_id = vy.voyage_id and lo.voyage_id = v.voyage_id "
					+ " and lo.pol = 'THLCH' and lo.voyage_id in (select voyage from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y') "
					+ " and third_party = 'S' and activity_code not in ('A0003') and lo.slot_code ='BA1000' and approved_dt::date >= '2023-12-24' "
					+ " union "
					+ " select distinct lo.voyage_id, pol, lo.port_sequence, company_wise, v.activity_code, third_party ,'' as loading_id "
					+ " from loading_summary lo, voyage_port vy, Voyage v "
					+ " where lo.voyage_id = vy.voyage_id and lo.voyage_id = v.voyage_id "
					+ " and lo.pol = 'THLCH' and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) "
					+ " and lo.slot_code = 'BA1000' and third_party = 'T' and activity_code not in ('A0003') and approved_dt::date >= '2023-12-24' "
					+ " union "
					+ " select distinct lo.voyage_id, pol, lo.port_sequence, company_wise, v.activity_code, third_party ,coalesce(loading_id,'') as loading_id"
					+ " from loading_summary lo, voyage_port vy, Voyage v "
					+ " where lo.voyage_id = vy.voyage_id and lo.voyage_id = v.voyage_id "
					+ " and lo.pol = 'THLCH' and lo.slot_code ='BA1000'  and activity_code in ('A0003') "
					+ " and approved_dt::date >= '2023-12-24' "
					+ " order by voyage_id ";

			pst = conn.prepareStatement(piaquery);
			List<CommonUtilityBean> pialist = new ArrayList<>();
			rs = pst.executeQuery();
			
			List<String> rvcCaptureList = new ArrayList<>();

			while (rs.next()) {
				CommonUtilityBean schBean = new CommonUtilityBean();

				String voyage = rs.getString("voyage_id");
				String port = rs.getString("pol");
				String portSeq = rs.getString("port_sequence");
				String companywise = rs.getString("company_wise");
				String activitycode = rs.getString("activity_code");
				String thirdparty = rs.getString("third_party");
				String loading_id = rs.getString("loading_id");

				//schBean.setLoading_id(loadingId);

				schBean.setVoyageName(voyage);
				schBean.setPortCode(port);
				schBean.setPortseq(portSeq);
				schBean.setCompanywise(companywise);
				schBean.setActivitycode(activitycode);
				schBean.setThirdparty(thirdparty);
				schBean.setLoading_id(loading_id);

				pialist.add(schBean);
			}
			
			String fileName = "";

			for (CommonUtilityBean bean : pialist) {
				
				if(!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath, "https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageName(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageName());
				}

				getFreightTax(bean, conn, pst2, rs2, fileName); // ADDED BY MOHAMED FOR Freight Tax

			}

			System.out.println("EstimatesAutoApprovalFreight Completed ...................");

			jvMailAlert(schedularSeqId, ip);
			pst.close();
			rs.close();

		} catch (Exception e) {
			System.out.println("EstimatesAutoApprovalFreight ####ERROR####");
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}
	}

	private void getFreightTax(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName) {
		// TODO Auto-generated method stub
		String userId = "M001";
		try {
			int count = 0;
			String  approveDate = "";

			if (bean.getActivitycode().trim().equalsIgnoreCase("A0003")) {		
			
				int loadingApprovedCount = 0;
			
				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate.queryForObject(
							"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
							+ " between fromdate::date and todate::date ",
							new Object[] { bean.getCompanywise().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			}
			else if(bean.getThirdparty().trim().equalsIgnoreCase("S")) {
				
				int rvcApprovedCount = 0;
				
				rvcApprovedCount = jdbcTemplate.queryForObject(
						"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
						new Object[] { bean.getVoyageName() }, Integer.class);

				if (rvcApprovedCount > 0) {

					count = jdbcTemplate.queryForObject(
							"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
									+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
							new Object[] { bean.getCompanywise(), bean.getVoyageName() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject(
							"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
							+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
							new Object[] { bean.getVoyageName() }, String.class);

				}
			}
			else if(bean.getThirdparty().trim().equalsIgnoreCase("T")){
				
				
				int voyageClosingApprovedCount = 0;
				
				voyageClosingApprovedCount = jdbcTemplate.queryForObject(
						"select count(completion_date) from actual_voyage_time where completion_date is not null and voyage_no = ?",
						new Object[] { bean.getVoyageName() }, Integer.class);

				if (voyageClosingApprovedCount > 0) {
					
					String query= "set datestyle to DMY";
					jdbcTemplate.execute(query);

					count = jdbcTemplate.queryForObject(
							"select count(*) from closing_account where company_code = ? and (select completion_date::date from actual_voyage_time "
							+ " where completion_date is not null and voyage_no = ?) between fromdate::date and todate::date ",
							new Object[] { bean.getCompanywise(), bean.getVoyageName() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject(
							"select to_char(completion_date::date,'dd/MM/yyyy') as approvedDate from actual_voyage_time where completion_date is not null and voyage_no = ? ",
							new Object[] { bean.getVoyageName() }, String.class);

				}
			}
			

			String FreightTaxcheck = " select count(*) as count from estimates_dtl where costtype ='Freight Tax' and VOYAGE_CODE = ? and journal_no is not null and journal_no !='' ";

			Integer FreightTaxDuplicateCount = jdbcTemplate.queryForObject(FreightTaxcheck, new Object[] { bean.getVoyageName() }, Integer.class);

			//String FreightTaxCount1 = "select count(*)  from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH'  and lo.billing_terms = 'DF'";

//			Integer countFreightTax = jdbcTemplate.queryForObject(FreightTaxCount1, new Object[] { bean.getVoyageName() }, Integer.class);
//			if (countFreightTax > 0) {
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FreightTax_Teus, new Object[] { bean.getVoyageName() });

				double totalteus = 0.0;

				for (Map row : rows1) {
					bean.setSector_wise_rate(row.get("sector_wise_rate").toString());
					totalteus = totalteus + Double.parseDouble(row.get("sector_wise_rate").toString());
				}

				// GET_FreightTax_invoiceamt
				String invoiceamt = "";
				invoiceamt = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_FreightTax_invoiceamt, new Object[] { bean.getVoyageName() }, String.class);

				// Parse invoiceamt to double
				double invoiceAmtDouble = Double.parseDouble(invoiceamt);

				// Calculate total amount
				double totalAmount = totalteus + invoiceAmtDouble;

				// Calculate FreightTaxamt
				double freightTaxAmt = (totalAmount * 1.5) / 100;

				if (FreightTaxDuplicateCount == 0) {

					if (freightTaxAmt > 0) {

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

						List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(chkEstimate, new Object[] { bean.getVoyageName() });

						for (Map row : rows11) {
							estimateCode = row.get("estimate_code").toString();
							vesselCode = row.get("vessel_code").toString();
							sectorCode = row.get("sector_code").toString();
						}

						if (estimateCode != null && !"".equalsIgnoreCase(estimateCode)) {

							Estimates estimatesObj = new Estimates();

							estimatesObj.setVesselCode(vesselCode);
							estimatesObj.setVoyageId(bean.getVoyageName());
							estimatesObj.setCurrencyCode("USD");
							estimatesObj.setExchangeRate(1);
							estimatesObj.setPortCode(bean.getPortCode());
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);
							estimatesObj.setCompanyCode(bean.getCompanywise().trim());
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Freight Tax' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ?";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Freight Tax");
							estimatesDtlBean.setBcAmount(freightTaxAmt);

							String remarks = "SYSTEM GENERATED - Freight Tax payable for Voyage-" + bean.getVoyageName() + "  for Loading from Thailand - OWN VOYAGE", drAccountHead = "80000004",
									crAccountHead = "20050002";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Freight Tax", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode().trim(), crAccountHead, bean.getVoyageName(), Long.parseLong(bean.getPortseq().trim()), null, null, 0, null,
											null });
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "Freight Tax", estimatesDtlBean.getBcAmount(), userId });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, bean, fileName, "");
							System.out.println("Estimate Freight Tax Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());

						} else {

							Estimates estimatesObj = new Estimates();
							estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
							estimatesObj.setPortCode(bean.getPortCode());
							estimatesObj.setPortSeq("0");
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
							estimatesObj.setCompanyCode(bean.getCompanywise().trim());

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
											bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(), estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Freight Tax");
							estimatesDtlBean.setBcAmount(freightTaxAmt);
							String remarks = "SYSTEM GENERATED - Freight Tax payable for Voyage-" + bean.getVoyageName() + "  for Loading from Thailand - OWN VOYAGE", drAccountHead = "80000004",
									crAccountHead = "20050002";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Freight Tax", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode().trim(), crAccountHead, estimatesObj.getVoyageId(),Long.parseLong(bean.getPortseq().trim()), null, null, 0, null, null });
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "Freight Tax", estimatesDtlBean.getBcAmount(), userId });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, bean, fileName, "");
							System.out.println("Estimate Freight Tax Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out
							.println("Already Freight Tax approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			//}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	double roundTwoDecimals(double d) {
		DecimalFormat twoDForm = new DecimalFormat("#.##");
		return Double.valueOf(twoDForm.format(d));
	}

	public boolean ApproveEstimate(EstimatesDtlBean estimatesDtlBean, Estimates estimatesObj, String drAccountHead, String crAccountHead, CommonUtilityBean bean, String fileName, String fileNameAqaba) {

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

			// ADDED BY SUNDAR FOR RESTIRCTED THE DUPLICATE JVPR CREATION

			String queryChkForDuplicateJVPR = " select count(*) from journalvoucher_dtl jvd left join journalvoucher_hdr jvh on jvh.journal_no = jvd.journal_no "
					+ " where journal_voyage = ? and jvd.journal_no like 'MJVPR%' and jvd.journal_narration like 'SYSTEM GENERATED%' and journal_date::date = now()::date ";

			String getJournalNo = " select distinct jvd.journal_no from journalvoucher_dtl jvd left join journalvoucher_hdr jvh on jvh.journal_no = jvd.journal_no "
					+ " where journal_voyage = ? and jvd.journal_no like 'MJVPR%' and jvd.journal_narration like 'SYSTEM GENERATED%' and journal_date::date = now()::date limit 1 ";

			String getRefNo = " select distinct jvd.ref_no from journalvoucher_dtl jvd left join journalvoucher_hdr jvh on jvh.journal_no = jvd.journal_no "
					+ " where journal_voyage = ? and jvd.journal_no like 'MJVPR%' and jvd.journal_narration like 'SYSTEM GENERATED%' and journal_date::date = now()::date limit 1 ";

			Integer duplicateCount = jdbcTemplate.queryForObject(queryChkForDuplicateJVPR, new Object[] { estimatesObj.getVoyageId() }, Integer.class);

			Integer count = jdbcTemplate.queryForObject(queryChk, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode().trim(), bean.getPortseq().trim() },
					Integer.class);
			if (count == 0) {
				if (duplicateCount > 0 && estimatesDtlBean.getOtherRemarks().contains("OWN VOYAGE")) {
					journalNumber = jdbcTemplate.queryForObject(getJournalNo, new Object[] { estimatesObj.getVoyageId() }, String.class);
					refernceNo = jdbcTemplate.queryForObject(getRefNo, new Object[] { estimatesObj.getVoyageId() }, String.class);
				} else {
					journalNumber = generateJournalNumber(companycode, estimatesObj);
					refernceNo = getRefernceNo(companycode, journalNumber);
				}
			} else {
				journalNumber = jdbcTemplate.queryForObject(queryChk1, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode().trim(), bean.getPortseq().trim() },
						String.class);
				refernceNo = jdbcTemplate.queryForObject(queryChk2, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode().trim(), bean.getPortseq().trim() },
						String.class);

			}

			// END

			estimatesDtlBean.setCurrency("USD");
			estimatesDtlBean.setExchangeRate(1);
			estimatesObj.setJvDate(estimatesObj.getCreated_date());

			if (estimatesDtlBean.getBcAmount() != 0) {

				boolean isJvHeader = true;
				int iJvDtlCount = 1;

				if (count == 0 && duplicateCount == 0) {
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
						
						System.out.println("MJVPR - " + journalNumber + " Created for OWN VOYAGE - " + estimatesObj.getVoyageId() + " PORT - " + estimatesObj.getPortCode().trim()
								+ "PORT SEQ - " + bean.getPortseq().trim() + " COMPANY CODE - " + estimatesObj.getCompanyCode());
					}
				}

				System.out.println("port " + estimatesObj.getPortCode().trim() + "draccoount: " + drAccountHead + " : ");
				int sl_no = 0;
				if (count > 0 || duplicateCount > 0) {

					if (estimatesDtlBean.getOtherRemarks().contains("NET AGENCY COST") || estimatesDtlBean.getOtherRemarks().contains("NET THC COST")) {

						String queryChkDup = "select count(*) from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
								+ "where journal_voyage=? and port=? and port_sequence=? and journal_date::date = now()::date and jvd.journal_narration = ? and jvd.journal_no like 'MJVPR%'";

						int dtlCnt = jdbcTemplate.queryForObject(queryChkDup,
								new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode().trim(), bean.getPortseq().trim(), estimatesDtlBean.getOtherRemarks() },
								Integer.class);

						if (dtlCnt > 0) {
							String queryChkDup1 = "select string_agg(sl_no::text,',') slNo from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
									+ "where journal_voyage=? and port=? and port_sequence=? and journal_date::date = now()::date and jvd.journal_narration = ? and jvd.journal_no like 'MJVPR%'";

							String slNo = jdbcTemplate.queryForObject(queryChkDup1,
									new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode().trim(), bean.getPortseq().trim(), estimatesDtlBean.getOtherRemarks() },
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
									drAccountHead.substring(0, 4), estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, estimatesObj.getPortCode().trim(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, bean.getPortseq().trim(), refernceNo, null, null, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, crAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									crAccountHead.substring(0, 4), 0, estimatesDtlBean.getBcAmount(), iJvDtlCount, null, null, estimatesObj.getPortCode().trim(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, bean.getPortseq().trim(), refernceNo, null, null, null });

					iJvDtlCount++;

					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ? and port_sequence =? ",
							new Object[] { estimatesObj.getEstimateCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

					jdbcTemplate.update(EstimatesQueryUtil.UPDATE_ESTIMATES_DTL_JOURNALNO_THIRDPARTY,
							new Object[] { journalNumber, estimatesDtlBean.getBcAmount(), estimatesObj.getEstimateCode(), sl_no });
				} else {
					
					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from JOURNALVOUCHER_DTL where journal_no = ? ", new Object[] { journalNumber },
							Integer.class);

					iJvDtlCount = 1 + sl_no;

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, drAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), estimatesDtlBean.getBcAmount(), 0,
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									drAccountHead.substring(0, 4), estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, estimatesObj.getPortCode().trim(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, bean.getPortseq().trim(), refernceNo, null, null, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, crAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									crAccountHead.substring(0, 4), 0, estimatesDtlBean.getBcAmount(), iJvDtlCount, null, null, estimatesObj.getPortCode().trim(), null, null, null, null,
									null, estimatesObj.getCompanyCode(), null, null, null, bean.getPortseq().trim(), refernceNo, null, null, null });

					iJvDtlCount++;

					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ? and port_sequence =? ",
							new Object[] { estimatesObj.getEstimateCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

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
			ex.printStackTrace();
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
					System.out.println("JournalNo:" + journalNo);
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
					System.out.println("JournalNo1:" + journalNo);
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
			email.setSubject("MARSALINER Automated JVPR List - " + df.format(dateobj));
			String[] bccMail = { "support@paragondynamics.in", "marsafeeders@gmail.com" };
			email.setBccEmailAddress(bccMail);

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "EstimatesAutoApprovalFreightTax scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			
			sendMail(email, "");

			System.out.println("EstimatesAutoApprovalFreight scheduler end");

			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		} finally {
			conn.close();
		}
	}
}
