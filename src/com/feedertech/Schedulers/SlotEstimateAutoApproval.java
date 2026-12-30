package com.feedertech.Schedulers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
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
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
import com.feedertech.finance.controlscreen.estimates.EstimatesDAO;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.finance.costingschedulerlog.CostingSchedulerLog;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingDetailBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingResultBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingService;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportDAO;

@Component("SlotEstimateAutoApproval")
public class SlotEstimateAutoApproval extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransRevenueReportDAO resn;

	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	private AgencyTariffDetailService agencyTariffService;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;
	
	@Autowired
	private DisbursementAccountingService disbursementAccountingService;
	
	@Autowired
	private EstimatesDAO estimatesDao;
	
	@Autowired
	CostingSchedulerLog costingLog;
	
	final DecimalFormat dfNew = new DecimalFormat("0.00");

	private static String scheduleId;
	
	private static int costingSchedulerId;
	
	@Value("${scheduler.SlotEstimateAutoApproval}")
	public void setScheduleId(String val) {
		SlotEstimateAutoApproval.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {
			System.out.println("Estimate Slot Approval ####START####");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			costingSchedulerId = costingLog.addSchedulerStartLog("SlotEstimateAutoApproval");

			
			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rs = null, rs1 = null, rs2 = null, rsSeqmanual = null;
			PreparedStatement pst = null, pst1 = null, pst2 = null;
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
			psl.setString(2, "EstimatesAutoApprovalThirdPartyVoyage scheduler start");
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
			// Log Updation End

			String query1 = "set datestyle to DMY";
			stq1 = conn.createStatement();
			stq1.executeUpdate(query1);
			stq1.close();

			String piaquery = " with a as (select distinct lo.voyage_id,pol,port_sequence,pod,pod_seq,coalesce(loading_id,'') as loading_id,company_wise,third_party,vessel_optr from loading_summary lo, voyage vy where lo.voyage_id = vy.voyage_id "
					+ " and activity_code in ('A0003') and sector_id not in ('IWCS','SMILE','CCG SERVICE','TCT') and loading_id in (select loading_id from loading_summary where coalesce(estimated, 'N') = 'N') "
					+ " and approved_dt :: date >= '2023-12-24'  and loading_id not in ( select loading_id  from pq_estimate_missed_charges) and lo.slot_code ='BA1000' "
					+ " and lo.voyage_id not in ('BFTR-2313W','BFTR-FT2314W','CELS-21310','CELS-21313','CJKT-W831','DANG-022A','DVEN-225D','GSEZ-003N','GSEZ-003N','GSEZ-N006','MPNG-23MG120N','MSGP-23SG016N', "
					+ " 'MUTA-348','NPAN-02346W','NPAN-02346W','PRZE-058','PRZE-058','PRZE-058','SPRM-014','SPTC5-0131','STPN-2305W','XTCG-277S','XTCG-277S') order by lo.voyage_id,pol,port_sequence) "
					+ " ,without_loading_summary as (select t1.voyage_id from voyage t1 left join (select voyage_id, count(*) as cnt from loading_summary group by voyage_id)  " 
					+ " t2 on t1.voyage_id = t2.voyage_id where t2.voyage_id is null or t2.cnt = 0 order by t1.voyage_id asc) " 
					+ " ,b as (select distinct v.voyage_id as voyage_id, from_port_id as pol, vp.port_sequence::varchar as port_sequence, null_or_empty(to_port_id,'') as pod, " 
					+ " (vp.port_sequence::integer + 1)::varchar as pod_seq, '' as loading_id, company_wise, third_party, vessel_optr from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
					+ " where sector_id not in ('IWCS','SMILE','CCG SERVICE') and activity_code in ('A0003') and v.voyage_id in (select voyage_id from without_loading_summary) "
					+ " and v.voyage_id not in (select voyage_id from a) and v.sch_start_date::date >= '2023-12-24' order by v.voyage_id, port_sequence asc) " 
					+ " select * from a union select * from b order by voyage_id, port_sequence asc ";

			pst = conn.prepareStatement(piaquery);
			List<CommonUtilityBean> pialist = new ArrayList<>();
			Set<String> approvedSlotEntries = new HashSet<>();
			rs = pst.executeQuery();
			int i = 1;
			
			List<String> agencyTariffList = new ArrayList<>();
			List<String> rvcCaptureList = new ArrayList<>();
			List<String> aqabaCaptureList = new ArrayList<>();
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
				String thirdParty = rs.getString("third_party");
				String vesselOperator = rs.getString("vessel_optr");
				voyagesLog.add(rs.getString("voyage_id"));

				schBean.setLoading_id(loadingId);
				schBean.setCompanycode(companyCode);
				schBean.setThirdParty(thirdParty);
				schBean.setVesselOperator(vesselOperator);
				
				if(!agencyTariffList.contains(voyage)) {
					agencyTariffService.refreshData(voyage);
					agencyTariffList.add(voyage);
				}

				costingLog.addVoyagesLog(costingSchedulerId, voyagesLog);

				String slotCost = "select quotation_no, coalesce(sum(total),0) as tcAmountOpr, coalesce(sum(rebate),0) as rebate from VW_PQ_Report(?) where pol = ? and pod = ? and loading_id = ? group by quotation_no ";
				pst1 = conn.prepareStatement(slotCost);
				pst1.setString(1, voyage);
				pst1.setString(2, port);
				pst1.setString(3, pod);
				pst1.setString(4, loadingId);
				rs1 = pst1.executeQuery();
				schBean.setVoyageName(voyage);
				schBean.setPortCode(port);
				schBean.setPortseq(portSeq);
				schBean.setPod(CommonUtil.convertNullEmpty(pod));
				schBean.setPodSeq(podSeq);
				schBean.setRevenue(0);
				schBean.setRebate(0);
				schBean.setPaymentTerm("");

				while (rs1.next()) {

					schBean.setVoyageName(voyage);
					schBean.setPortCode(port);
					schBean.setPortseq(portSeq);
					schBean.setPod(pod);
					schBean.setPodSeq(podSeq);
					schBean.setRevenue(rs1.getDouble("tcAmountOpr"));
					schBean.setRebate(rs1.getDouble("rebate"));
					schBean.setPaymentTerm(CommonUtil.convertNullEmpty(rs1.getString("quotation_no")));

				}
				
				Boolean vesselFlagCheck = jdbcTemplate.queryForObject(EstimatesQueryUtil.VSL_FLAG_CHK, new Object[] { voyage }, Boolean.class);
				String agencyCost = "";
				if (vesselFlagCheck) {
					agencyCost = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
							+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
							+ "CASE WHEN FROM_PORT_ID = 'MYPKG' THEN 0::double precision WHEN FROM_PORT_ID = 'MYPKL' THEN 0::double precision ELSE coalesce(a.total,0)+coalesce(b.total,0) end as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
							+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
							+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
							+ "coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,CASE WHEN FROM_PORT_ID = 'MYPKG' THEN 0::double precision WHEN FROM_PORT_ID = 'MYPKL' THEN 0::double precision  ELSE coalesce(AGENCY_TARIFF_USD,'0') end as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
							+ "(select case when vp.PORT_SEQUENCE::text is not null "
							+ "then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
							+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost, " + " "
							+ "case when (select count(*) from (select distinct pol_code, pol_seq,voyage_no from outbound_tans_local_dtl union select distinct pol_code, pol_seq ,voyage_no from inbound_tans_local_dtl)t where voyage_no in (vp.voyage_id) and pol_code in (FROM_PORT_ID) and pol_seq in (vp.PORT_SEQUENCE)) > 0 then "
							+ "(select case when vp.PORT_SEQUENCE::text is not null "
							+ "then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
							+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) else (select case when vp.PORT_SEQUENCE::text is not null "
							+ "then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
							+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) end as thcCostPsa " + " "
							+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
							+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
							+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
							+ "left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
							+ "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
							+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
							+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
							+ "WHERE  vp.voyage_id= ? and FROM_PORT_ID=? and vp.port_sequence=? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) and FROM_PORT_ID not in ('MYPKG','MYPKL')  order by vp.voyage_id,vp.PORT_SEQUENCE asc limit 1";
				} else {
					agencyCost = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
							+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
							+ "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
							+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
							+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
							+ "coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
							+ "(select case when vp.PORT_SEQUENCE::text is not null "
							+ "then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
							+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost, " + " "
							+ "case when (select count(*) from (select distinct pol_code, pol_seq,voyage_no from outbound_tans_local_dtl union select distinct pol_code, pol_seq ,voyage_no from inbound_tans_local_dtl)t where voyage_no in (vp.voyage_id) and pol_code in (FROM_PORT_ID) and pol_seq in (vp.PORT_SEQUENCE)) > 0 then "
							+ "(select case when vp.PORT_SEQUENCE::text is not null "
							+ "then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
							+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) else (select case when vp.PORT_SEQUENCE::text is not null "
							+ "then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
							+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) end as thcCostPsa " + " "
							+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
							+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
							+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
							+ "left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
							+ "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
							+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
							+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
							+ "WHERE  vp.voyage_id= ? and FROM_PORT_ID=? and vp.port_sequence=? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null)   order by vp.voyage_id,vp.PORT_SEQUENCE asc limit 1";
				}

				pst1 = conn.prepareStatement(agencyCost);
				pst1.setString(1, voyage);
				pst1.setString(2, port);
				pst1.setInt(3, Integer.parseInt(portSeq.trim()));
				rs1 = pst1.executeQuery();
				
				while (rs1.next()) {
					schBean.setAgencyCost(rs1.getDouble("AGENCY_CHARGES"));
					/*if ("PSA".equalsIgnoreCase(port))
						schBean.setThcCost(rs1.getDouble("thcCostPsa"));
					else*/
						schBean.setThcCost(rs1.getDouble("thccost"));
				}
				
				//POD Agency cost details ..............
				
				if(!schBean.getPod().equalsIgnoreCase("")) {
					
					pst2 = conn.prepareStatement(agencyCost);
					pst2.setString(1, voyage);
					pst2.setString(2, pod);
					pst2.setInt(3, Integer.parseInt(podSeq.trim()));
					rs2 = pst2.executeQuery();

					while (rs2.next()) {

						schBean.setAgencyCostPod(rs2.getDouble("AGENCY_CHARGES"));
						schBean.setThcCostPod(rs2.getDouble("thccost"));

						/*if ("PSA".equalsIgnoreCase(pod))
							schBean.setThcCostPod(rs2.getDouble("thcCostPsa"));
						else*/
							schBean.setThcCostPod(rs2.getDouble("thccost"));

					}
					
				}

//				if (schBean.getPaymentTerm() != null && schBean.getLoading_id() != null) {
					pialist.add(schBean);
//				}
				System.out.println("Completed The Count : " + i);
				i++;
			}
			
			String fileName = "";

			for (CommonUtilityBean bean : pialist) {
				
				if(!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath, "https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageName(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageName());
				}
				
				String approveDate = "";
				
				int count = 0;
				int loadingApprovedCount = 0;
				Integer slotDuplicateEstimateCount = 0, slotDuplicateEstimateCountNew = 0;
				boolean bargeVoyageFlag = false;
				
				// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
				
				if(!bean.getLoading_id().trim().equalsIgnoreCase("")) {
					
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
					
				} else {
					
					count = 1;
					
				}
				
				// END
				
				// ADDED BY SUNDAR FOR BARGE VOYAGE AGENCY EXCLUSION (Barge voyage - costing)
				
				if (bean.getThirdParty().trim().equalsIgnoreCase("T") && bean.getVesselOperator().trim().equalsIgnoreCase("ITC C")) {
					bargeVoyageFlag = true;
				}
				
				// END

				String slotCostCheckEstimate = " select count(*) as count from estimates_dtl where costtype = 'Slot Cost' and VOYAGE_CODE = ? "
						+ " and port = ? and PORT_SEQUENCE = ? and PURCHASE_QUOT = ? and loading_id = ? and journal_no is not null and journal_no !='' ";
				
				if(!bean.getPaymentTerm().trim().equalsIgnoreCase("")) {
					
					slotDuplicateEstimateCount = jdbcTemplate.queryForObject(slotCostCheckEstimate, new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(),
							Integer.parseInt(bean.getPortseq().trim()), bean.getPaymentTerm().trim(), bean.getLoading_id().trim() }, Integer.class);
					
				}
				
				String slotCostCheckEstimateNew = " select count(*) as count from estimates_dtl where costtype = 'Slot Cost' and VOYAGE_CODE = ? "
						+ " and port = ? and PORT_SEQUENCE = ? and pod = ? and pod_sequence = ? and acct_head_code = '50000003' "
						+ " and acct_head_code_cr = '20050003' and journal_no is not null and journal_no != '' and narration like 'NET SLOT COST FOR%' ";
				
				slotDuplicateEstimateCountNew = jdbcTemplate.queryForObject(slotCostCheckEstimateNew, new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(),
						Integer.parseInt(bean.getPortseq().trim()), bean.getPod().trim(), Integer.parseInt(bean.getPodSeq().trim()) }, Integer.class);

				if (bean.getRevenue() > 0 && slotDuplicateEstimateCount == 0 && slotDuplicateEstimateCountNew == 0) {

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
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = "delete from estimates_dtl where costtype ='Slot Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? and pod = ? and pod_sequence =? and purchase_quot = ? and loading_id = ? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()),
								bean.getPod(), Integer.parseInt(bean.getPodSeq().trim()), bean.getPaymentTerm(), bean.getLoading_id().trim() });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot,loading_id) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Slot Cost");
						estimatesDtlBean.setBcAmount(bean.getRevenue());
						String remarks = "SYSTEM GENERATED - NET SLOT COST FOR - " + bean.getVoyageName() + " - " + bean.getLoading_id().trim(), drAccountHead = "50000003", crAccountHead = "20050003";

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
								new Object[] { estimateCode, "Slot Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, estimatesDtlBean.getPod(), estimatesDtlBean.getPodSeq(), null, estimatesDtlBean.getPurchasequotno(),
										bean.getLoading_id().trim() });

						boolean isSlotApproved = ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						if (isSlotApproved) {
							approvedSlotEntries.add(bean.getVoyageName().trim() + "~" + bean.getPortCode().trim() + "~"
									+ bean.getPod());
						}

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
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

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

						estimatesDtlBean.setCostType("Slot Cost");
						estimatesDtlBean.setBcAmount(bean.getRevenue());
						String remarks = "SYSTEM GENERATED - NET SLOT COST FOR - " + estimatesObj.getVoyageId() + " - " + bean.getLoading_id().trim(), drAccountHead = "50000003", crAccountHead = "20050003";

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
								new Object[] { estimateCode, "Slot Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, estimatesDtlBean.getPod(), estimatesDtlBean.getPodSeq(), null, estimatesDtlBean.getPurchasequotno(),
										bean.getLoading_id().trim() });

						boolean isSlotApproved = ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						if (isSlotApproved) {
							approvedSlotEntries.add(bean.getVoyageName().trim() + "~" + bean.getPortCode().trim() + "~"
									+ bean.getPod());
						}
					}
				} else {

					System.out.println("Already slot cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());

				}
				
				String userId = "M001";

				// AGENCY COST START
				
				try {
					
				String agencyCostCheck = " select count(*) as count from estimates_dtl where costtype ='Agency Cost' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

				Integer agencyDuplicateCount = jdbcTemplate.queryForObject(agencyCostCheck,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
				
				String agencyCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050001' and journal_no ilike '%JVPR%' ";

				Integer agencyJournalDuplicateCount = jdbcTemplate.queryForObject(agencyCostCheckJournal,
						new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

				String agencyCostBreakUpCheck = " select count(*) from agency_tariff_charge_amount where voyage = ? and port_sequence = ? ";

				Integer agencyCostBreakUpDuplicateCount = jdbcTemplate.queryForObject(agencyCostBreakUpCheck,
						new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				if (agencyDuplicateCount == 0 && agencyCostBreakUpDuplicateCount == 0 && agencyJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getAgencyCost() > 0) {

						boolean check = false;

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
							estimatesObj.setVoyageId(bean.getVoyageName());
							estimatesObj.setCurrencyCode("USD");
							estimatesObj.setExchangeRate(1);
							estimatesObj.setPortCode(bean.getPortCode());
							estimatesObj.setPortSeq(bean.getPortseq().trim());
							estimatesObj.setEstimateCode(estimateCode);
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Agency Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Agency Cost");
							estimatesDtlBean.setBcAmount(bean.getAgencyCost());
							String remarks = "SYSTEM GENERATED - NET AGENCY COST FOR - " + bean.getVoyageName(), drAccountHead = "50010002", crAccountHead = "20050001";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Agency Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

							// ADDED BY SUNDAR FOR BREAKUP CAPTURED

							check = jdbcTemplate.queryForObject(EstimatesQueryUtil.AGENCY_COST_CHK, Boolean.class, estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(),
									estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount());

							if (check) {
								
								estimatesDao.addAgencyCostBreakup(estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), userId);
							}

							// END

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Agency Cost Approval Completed ...................");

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

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Agency Cost");
							estimatesDtlBean.setBcAmount(bean.getAgencyCost());
							String remarks = "SYSTEM GENERATED - NET AGENCY COST FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50010002", crAccountHead = "20050001";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Agency Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

							// ADDED BY SUNDAR FOR BREAKUP CAPTURED

							check = jdbcTemplate.queryForObject(EstimatesQueryUtil.AGENCY_COST_CHK, Boolean.class, estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(),
									estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), estimatesObj.getVoyageId(),
									estimatesDtlBean.getPolSeq(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount());

							if (check) {
								
								estimatesDao.addAgencyCostBreakup(estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), userId);
							}

							// END

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Agency Cost Approval Completed ...................");
						}
					}

				} else {
					System.out
							.println("Already Agency Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
				
				/////////// Agency POD ////////////////////////////////
				
				String agencyCostCheckPod = " select count(*) as count from estimates_dtl where costtype ='Agency Cost' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

				Integer agencyPodDuplicateCount = jdbcTemplate.queryForObject(agencyCostCheckPod,
						new Object[] { bean.getVoyageName(), bean.getPod(), Integer.parseInt(bean.getPodSeq().trim()) }, Integer.class);
				
				String agencyCostPodCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050001' and journal_no ilike '%JVPR%' ";

				Integer agencyJournalPodDuplicateCount = jdbcTemplate.queryForObject(agencyCostPodCheckJournal,
						new Object[] { bean.getVoyageName().trim(), bean.getPod().trim(), bean.getPodSeq().trim() }, Integer.class);

				String agencyCostPodBreakUpCheck = " select count(*) from agency_tariff_charge_amount where voyage = ? and port_sequence = ? ";

				Integer agencyCostPodBreakUpDuplicateCount = jdbcTemplate.queryForObject(agencyCostPodBreakUpCheck,
						new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPodSeq().trim()) }, Integer.class);

				if (bean.getAgencyCostPod() > 0 && agencyPodDuplicateCount == 0 && agencyCostPodBreakUpDuplicateCount == 0 && agencyJournalPodDuplicateCount == 0 && !bargeVoyageFlag) {
					
					boolean check = false;

					String estimateCode = "", vesselCode = "", sectorCode = "", chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
						estimatesObj.setVoyageId(bean.getVoyageName());
						estimatesObj.setCurrencyCode("USD");
						estimatesObj.setExchangeRate(1);
						estimatesObj.setPortCode(bean.getPod());
						estimatesObj.setPortSeq(bean.getPodSeq().trim());
						estimatesObj.setEstimateCode(estimateCode);
						String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
						estimatesObj.setCompanyCode(company);
						estimatesObj.setSectorCode(sectorCode);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = "delete from estimates_dtl where costtype ='Agency Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPod(), Integer.parseInt(bean.getPodSeq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Agency Cost");
						estimatesDtlBean.setBcAmount(bean.getAgencyCostPod());
						String remarks = "SYSTEM GENERATED - NET AGENCY COST FOR - " + bean.getVoyageName(), drAccountHead = "50010002", crAccountHead = "20050001";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPodSeq() != null && !"".equalsIgnoreCase(bean.getPodSeq()))
							estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
						else
							estimatesDtlBean.setPodSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Agency Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPod(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPodSeq(), null, null, 0, null, null });

						// ADDED BY SUNDAR FOR BREAKUP CAPTURED

						check = jdbcTemplate.queryForObject(EstimatesQueryUtil.AGENCY_COST_CHK, Boolean.class, estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount());

						if (check) {
							
							estimatesDao.addAgencyCostBreakup(estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), userId);
						}

						// END

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Agency Cost Approval Completed ...................");

					} else {

						Estimates estimatesObj = new Estimates();
						estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
						estimatesObj.setPortCode(bean.getPod());
						estimatesObj.setPortSeq(bean.getPodSeq().trim());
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
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
								+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
								+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

						jdbcTemplate.update(insertEstimateQuery,
								new Object[] { estimateCode, estimatesObj.getVesselCode(), estimatesObj.getVoyageId(), estimatesObj.getSectorCode(),
										String.valueOf(estimatesObj.getExpectedRvDays()), String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
										"Auto Approved Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001", estimatesObj.getCompanyCode(), "P", estimatesObj.getPod(),
										estimatesObj.getExchangeRate() });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Agency Cost");
						estimatesDtlBean.setBcAmount(bean.getAgencyCostPod());
						String remarks = "SYSTEM GENERATED - NET AGENCY COST FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50010002", crAccountHead = "20050001";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPodSeq() != null && !"".equalsIgnoreCase(bean.getPodSeq()))
							estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
						else
							estimatesDtlBean.setPodSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Agency Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPod(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPodSeq(), null, null, 0, null, null });

						// ADDED BY SUNDAR FOR BREAKUP CAPTURED

						check = jdbcTemplate.queryForObject(EstimatesQueryUtil.AGENCY_COST_CHK, Boolean.class, estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), 
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
								estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(),
								estimatesDtlBean.getPodSeq(), estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount());

						if (check) {
							
							estimatesDao.addAgencyCostBreakup(estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(), userId);
						}

						// END

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Agency Cost Approval Completed ...................");
					}
				}
			}catch(Exception e) {
				e.printStackTrace();
				costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "AGENCY COST", e);
			}
				// AGENCY COST END

				// THC COST START
				
				try {
					
				String thcCostCheck = " select count(*) as count from estimates_dtl where costtype ='THC Cost' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

				Integer thcDuplicateCount = jdbcTemplate.queryForObject(thcCostCheck,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
				
				String thcCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050004' and journal_narration ilike '%thc%' and journal_no ilike '%JVPR%' ";

				Integer thcJournalDuplicateCount = jdbcTemplate.queryForObject(thcCostCheckJournal,
						new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

				if (thcDuplicateCount == 0 && thcJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getThcCost() > 0) {
						
						DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
							estimatesObj.setVoyageId(bean.getVoyageName());
							estimatesObj.setCurrencyCode("USD");
							estimatesObj.setExchangeRate(1);
							estimatesObj.setPortCode(bean.getPortCode());
							estimatesObj.setPortSeq(bean.getPortseq().trim());
							estimatesObj.setEstimateCode(estimateCode);
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='THC Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("THC Cost");
							estimatesDtlBean.setBcAmount(bean.getThcCost());
							String remarks = "SYSTEM GENERATED - NET THC COST FOR - " + bean.getVoyageName(), drAccountHead = "50130013", crAccountHead = "20050004";

							if ("PSA".equalsIgnoreCase(bean.getPortCode()))
								drAccountHead = "50130006";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "THC Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });
							
//							if (bean.getPortCode().equalsIgnoreCase("PSA")) {
//
//								String thcCostLoadBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC LOAD' ";
//
//								Integer thcCostLoadBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostLoadBreakUpCheck,
//										new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq() }, Integer.class);
//
//								String thcCostDisBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC DISCHARGE' ";
//
//								Integer thcCostDisBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostDisBreakUpCheck,
//										new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq() }, Integer.class);
//
//								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD,
//										new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
//										new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//								if (thcCostLoadBreakUpDuplicateCount == 0) {
//
//									jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//											estimatesDtlBean.getPolSeq(), "THC LOAD", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//								}
//
//								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_DIS,
//										new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
//										new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//								if (thcCostDisBreakUpDuplicateCount == 0) {
//
//									jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//											estimatesDtlBean.getPolSeq(), "THC DISCHARGE", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//								}
//
//							}

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate THC Approval Completed ...................");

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

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("THC Cost");
							estimatesDtlBean.setBcAmount(bean.getThcCost());
							String remarks = "SYSTEM GENERATED - NET THC COST FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50130013", crAccountHead = "20050004";

							if ("PSA".equalsIgnoreCase(bean.getPortCode()))
								drAccountHead = "50130006";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "THC Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });
							
//							if (bean.getPortCode().equalsIgnoreCase("PSA")) {
//
//								String thcCostLoadBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC LOAD' ";
//
//								Integer thcCostLoadBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostLoadBreakUpCheck,
//										new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq() }, Integer.class);
//
//								String thcCostDisBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC DISCHARGE' ";
//
//								Integer thcCostDisBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostDisBreakUpCheck,
//										new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq() }, Integer.class);
//
//								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD,
//										new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
//										new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//								if (thcCostLoadBreakUpDuplicateCount == 0) {
//
//									jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//											estimatesDtlBean.getPolSeq(), "THC LOAD", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//								}
//
//								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_DIS,
//										new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
//										new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//								if (thcCostDisBreakUpDuplicateCount == 0) {
//
//									jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//											estimatesDtlBean.getPolSeq(), "THC DISCHARGE", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//								}
//
//							}

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate THC Approval Completed ...................");
						}
					}

				} else {

					System.out.println("Already THC Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());

				}
				
				////////// THC Cost POD ////////
				
				String thcCostPodCheck = " select count(*) as count from estimates_dtl where costtype ='THC Cost' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

				Integer thcPodDuplicateCount = jdbcTemplate.queryForObject(thcCostPodCheck,
						new Object[] { bean.getVoyageName(), bean.getPod(), Integer.parseInt(bean.getPodSeq().trim()) }, Integer.class);
				
				String thcCostPodCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050004' and journal_narration ilike '%thc%' and journal_no ilike '%JVPR%' ";

				Integer thcJournalPodDuplicateCount = jdbcTemplate.queryForObject(thcCostPodCheckJournal,
						new Object[] { bean.getVoyageName().trim(), bean.getPod().trim(), bean.getPodSeq().trim() }, Integer.class);

				if (bean.getThcCostPod() > 0 && thcPodDuplicateCount == 0 && thcJournalPodDuplicateCount == 0 && !bargeVoyageFlag) {
					
					DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();

					String estimateCode = "", vesselCode = "", sectorCode = "", chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
						estimatesObj.setVoyageId(bean.getVoyageName());
						estimatesObj.setCurrencyCode("USD");
						estimatesObj.setExchangeRate(1);
						estimatesObj.setPortCode(bean.getPod());
						estimatesObj.setPortSeq(bean.getPodSeq().trim());
						estimatesObj.setEstimateCode(estimateCode);
						String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
						estimatesObj.setCompanyCode(company);
						estimatesObj.setSectorCode(sectorCode);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = "delete from estimates_dtl where costtype ='THC Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPod(), Integer.parseInt(bean.getPodSeq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("THC Cost");
						estimatesDtlBean.setBcAmount(bean.getThcCostPod());
						String remarks = "SYSTEM GENERATED - NET THC COST FOR - " + bean.getVoyageName(), drAccountHead = "50130013", crAccountHead = "20050004";

						if ("PSA".equalsIgnoreCase(bean.getPod()))
							drAccountHead = "50130006";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPodSeq() != null && !"".equalsIgnoreCase(bean.getPodSeq()))
							estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
						else
							estimatesDtlBean.setPodSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "THC Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPod(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPodSeq(), null, null, 0, null, null });
						
//						if (bean.getPortCode().equalsIgnoreCase("PSA")) {
//
//							String thcCostLoadBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC LOAD' ";
//
//							Integer thcCostLoadBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostLoadBreakUpCheck,
//									new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq() }, Integer.class);
//
//							String thcCostDisBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC DISCHARGE' ";
//
//							Integer thcCostDisBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostDisBreakUpCheck,
//									new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq() }, Integer.class);
//
//							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD,
//									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPodSeq() },
//									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//							if (thcCostLoadBreakUpDuplicateCount == 0) {
//
//								jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//										estimatesDtlBean.getPodSeq(), "THC LOAD", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//							}
//
//							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_DIS,
//									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPodSeq() },
//									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//							if (thcCostDisBreakUpDuplicateCount == 0) {
//
//								jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//										estimatesDtlBean.getPodSeq(), "THC DISCHARGE", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//							}
//
//						}

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate THC Approval Completed ...................");

					} else {

						Estimates estimatesObj = new Estimates();
						estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
						estimatesObj.setPortCode(bean.getPod());
						estimatesObj.setPortSeq(bean.getPodSeq().trim());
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
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
								+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
								+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

						jdbcTemplate.update(insertEstimateQuery,
								new Object[] { estimateCode, estimatesObj.getVesselCode(), estimatesObj.getVoyageId(), estimatesObj.getSectorCode(),
										String.valueOf(estimatesObj.getExpectedRvDays()), String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
										"Auto Approved Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001", estimatesObj.getCompanyCode(), "P",
										estimatesObj.getPortCode(), estimatesObj.getExchangeRate() });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("THC Cost");
						estimatesDtlBean.setBcAmount(bean.getThcCostPod());
						String remarks = "SYSTEM GENERATED - NET THC COST FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50130013", crAccountHead = "20050004";

						if ("PSA".equalsIgnoreCase(bean.getPod()))
							drAccountHead = "50130006";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPodSeq() != null && !"".equalsIgnoreCase(bean.getPodSeq()))
							estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
						else
							estimatesDtlBean.setPodSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "THC Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPod(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPodSeq(), null, null, 0, null, null });
						
//						if (bean.getPortCode().equalsIgnoreCase("PSA")) {
//
//							String thcCostLoadBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC LOAD' ";
//
//							Integer thcCostLoadBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostLoadBreakUpCheck,
//									new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq() }, Integer.class);
//
//							String thcCostDisBreakUpCheck = " select count(*) from thc_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'THC DISCHARGE' ";
//
//							Integer thcCostDisBreakUpDuplicateCount = jdbcTemplate.queryForObject(thcCostDisBreakUpCheck,
//									new Object[] { estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq() }, Integer.class);
//
//							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD,
//									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPodSeq() },
//									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//							if (thcCostLoadBreakUpDuplicateCount == 0) {
//
//								jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//										estimatesDtlBean.getPodSeq(), "THC LOAD", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//							}
//
//							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_DIS,
//									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPodSeq() },
//									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//							if (thcCostDisBreakUpDuplicateCount == 0) {
//
//								jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
//										estimatesDtlBean.getPodSeq(), "THC DISCHARGE", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });
//
//							}
//
//						}

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate THC Approval Completed ...................");
					}
				}				}catch(Exception e) {
					e.printStackTrace();
					costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "THC COST", e);
				}
				// THC COST END

				getAQABAPort(bean, conn, pst2, rs2, fileName, bargeVoyageFlag, aqabaCaptureList);

				getChaterHireOffHireCost(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);

//				getBunkerLowSulphurFuelOil(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);

//				getBunkerLowSulphurGasOil(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);
				
				getBunkerFuelOilOffHire(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);

				getBunkerGasOilOffHire(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);

				getBunkerLowSulphurGasOilOffHire(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);

				getBunkerVeryLowSulphurFuelOilOffHire(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);
				
				getAuditCost(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);
				
				getTerminalStevedoreCost(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);
				
				getPortChangeCharges(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);
				
				getStateAgentEmptyMonitoring(bean, conn, pst2, rs2, fileName, bargeVoyageFlag);

				if (bean.getRevenue() > 0)
					loadingStatusUpdate(bean.getLoading_id());
				
				approveAdditionalSlotPosting(bean, approvedSlotEntries);
				approvedSlotEntries.clear();

			}

			System.out.println("Slot Estimate Approval Completed ...................");

			costingLog.addSchedulerEndLog(costingSchedulerId);

			
			jvMailAlert(schedularSeqId, ip);
			pst.close();
			rs.close();

		} catch (Exception e) {
			System.out.println("Estimate Slot ####ERROR####");
			e.printStackTrace();
			costingLog.addSchedulerErrorLog(costingSchedulerId, e);
			throw e;
		} finally {
			conn.close();
		}
	}
	
	
	private void getStateAgentEmptyMonitoring(CommonUtilityBean bean, Connection conn, PreparedStatement pst2,
			ResultSet rs2, String fileName, boolean bargeVoyageFlag) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0, loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String userId = "M001";
			
			String stateAgentEmptyMonitoringCostCheck = " select count(*) as count from estimates_dtl where costtype = 'STATE AGENT EMPTY MONITORING' and VOYAGE_CODE = ? and port = ? and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

			Integer stateAgentEmptyMonitoringDuplicateCount = jdbcTemplate.queryForObject(stateAgentEmptyMonitoringCostCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String stateAgentEmptyMonitoringCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and (journal_account_head = '20050005' or journal_account_head= '20050002') and journal_narration ilike '%state agent empty monitoring%' and journal_no ilike '%JVPR%' ";

			Integer stateAgentEmptyMonitoringJournalDuplicateCount = jdbcTemplate.queryForObject(stateAgentEmptyMonitoringCostCheckJournal,
					new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String stateAgentEmptyMonitoringCostBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'STATE AGENT EMPTY MONITORING' ";

			Integer stateAgentEmptyMonitoringCostBreakUpDuplicateCount = jdbcTemplate.queryForObject(stateAgentEmptyMonitoringCostBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			double stateAgentEmptyMonitoringAmt = 0;
			int stateAgentEmptyMonitoringCount = 0;
			
			if (bean.getPortCode().trim().trim().equalsIgnoreCase("ICT") || bean.getPortCode().trim().trim().equalsIgnoreCase("IQBGT") || bean.getPortCode().trim().trim().equalsIgnoreCase("UQR")) {
				
				stateAgentEmptyMonitoringCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COUNT, Integer.class,
						bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim(), "IQD");

				if (stateAgentEmptyMonitoringCount > 0) {

					stateAgentEmptyMonitoringAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_FOR_STATE_AGENT_EMPTY_MONITORING, 
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim(), "IQD" }, Double.class);

				}
			}

			bean.setStateAgentEmptyMonitoring(stateAgentEmptyMonitoringAmt);
			
			if (stateAgentEmptyMonitoringDuplicateCount == 0 && stateAgentEmptyMonitoringCostBreakUpDuplicateCount == 0 && stateAgentEmptyMonitoringJournalDuplicateCount == 0 && !bargeVoyageFlag) {

				if (bean.getStateAgentEmptyMonitoring() > 0) {

					String estimateCode = "", vesselCode = "", sectorCode = "", chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
						estimatesObj.setVoyageId(bean.getVoyageName());
						estimatesObj.setCurrencyCode("USD");
						estimatesObj.setExchangeRate(1);
						estimatesObj.setPortCode(bean.getPortCode());
						estimatesObj.setPortSeq(bean.getPortseq().trim());
						estimatesObj.setEstimateCode(estimateCode);
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());
						estimatesObj.setSectorCode(sectorCode);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = "delete from estimates_dtl where costtype = 'STATE AGENT EMPTY MONITORING' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("STATE AGENT EMPTY MONITORING");
						estimatesDtlBean.setBcAmount(bean.getStateAgentEmptyMonitoring());

						String remarks = "SYSTEM GENERATED - NET STATE AGENT EMPTY MONITORING FOR - " + bean.getVoyageName(), drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "STATE AGENT EMPTY MONITORING", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });
						
						double stateAgentEmptyMonitoringTcAmt = 0, exchangeRate = 1;

						stateAgentEmptyMonitoringTcAmt = jdbcTemplate
								.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_TC_FOR_STATE_AGENT_EMPTY_MONITORING,
										new Object[] { estimatesObj.getVoyageId().trim(), bean.getPortCode().trim(),
												String.valueOf(estimatesDtlBean.getPolSeq()).trim(), "IQD" },
										Double.class);

						exchangeRate = jdbcTemplate
								.queryForObject(VoyageCostingQueryUtil.GET_EXG_RATE_FOR_STATE_AGENT_EMPTY_MONITORING,
										new Object[] { estimatesObj.getVoyageId().trim(), bean.getPortCode().trim(),
												String.valueOf(estimatesDtlBean.getPolSeq()).trim(), "IQD" },
										Double.class);

//						jdbcTemplate.update(PortTariffDetailsQueryUtil.PORT_TARIFF_CHARGE_SAVE, estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
//								"STATE AGENT EMPTY MONITORING", estimatesDtlBean.getBcAmount(), stateAgentEmptyMonitoringTcAmt, 0, exchangeRate);

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, estimatesObj.getVoyageId(),bean.getPortCode(), estimatesDtlBean.getPolSeq(),"STATE AGENT EMPTY MONITORING",estimatesDtlBean.getBcAmount(),userId);
						
						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate STATE AGENT EMPTY MONITORING Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());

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
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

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

						estimatesDtlBean.setCostType("STATE AGENT EMPTY MONITORING");
						estimatesDtlBean.setBcAmount(bean.getStateAgentEmptyMonitoring());
						String remarks = "SYSTEM GENERATED - NET STATE AGENT EMPTY MONITORING FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "STATE AGENT EMPTY MONITORING", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });
						
						double stateAgentEmptyMonitoringTcAmt = 0, exchangeRate = 1;

						stateAgentEmptyMonitoringTcAmt = jdbcTemplate
								.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_TC_FOR_STATE_AGENT_EMPTY_MONITORING,
										new Object[] { estimatesObj.getVoyageId().trim(), bean.getPortCode().trim(),
												String.valueOf(estimatesDtlBean.getPolSeq()).trim(), "IQD" },
										Double.class);

						exchangeRate = jdbcTemplate
								.queryForObject(VoyageCostingQueryUtil.GET_EXG_RATE_FOR_STATE_AGENT_EMPTY_MONITORING,
										new Object[] { estimatesObj.getVoyageId().trim(), bean.getPortCode().trim(),
												String.valueOf(estimatesDtlBean.getPolSeq()).trim(), "IQD" },
										Double.class);

//						jdbcTemplate.update(PortTariffDetailsQueryUtil.PORT_TARIFF_CHARGE_SAVE, estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
//								"STATE AGENT EMPTY MONITORING", estimatesDtlBean.getBcAmount(), stateAgentEmptyMonitoringTcAmt, 0, exchangeRate);

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, estimatesObj.getVoyageId(),bean.getPortCode(), estimatesDtlBean.getPolSeq(),"STATE AGENT EMPTY MONITORING",estimatesDtlBean.getBcAmount(),userId);
						
						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate STATE AGENT EMPTY MONITORING Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out
						.println("Already STATE AGENT EMPTY MONITORING approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "STATE AGENT EMPTY MONITORING", e);

		}		
	}
	
	private void approveAdditionalSlotPosting(CommonUtilityBean bean, Set<String> approvedSlotEntries) {
		try {
			estimatesDao.approveAdditionalSlotPosting(approvedSlotEntries);
		} catch(Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "ADDITIONAL SLOT POSTING WEIGHTOVER TUE", e);
		}
	}

	private void getPortChangeCharges(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName, boolean bargeVoyageFlag) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0, loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END
			
			String userId = "M001";

			String portChangeChargesCheck = " select count(*) as count from estimates_dtl where costtype = 'PORT CHANGE CHARGE' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

			Integer portChangeChargesDuplicateCount = jdbcTemplate.queryForObject(portChangeChargesCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String portChangeChargesCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050002' and journal_narration ilike '%port change charge%' and journal_no ilike '%JVPR%' ";

			Integer portChangeChargesJournalDuplicateCount = jdbcTemplate.queryForObject(portChangeChargesCheckJournal,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String portChangeChargesBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'PORT CHANGE CHARGE' ";

			Integer portChangeChargesBreakUpDuplicateCount = jdbcTemplate.queryForObject(portChangeChargesBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String portChangeCharges = "";

			if (bean.getPortCode().equalsIgnoreCase("THLCH")) {

				portChangeCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_FOR_PORT_CHANGE_CHARGE,
						new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, String.class);

			}

			if (portChangeCharges != null && !portChangeCharges.equalsIgnoreCase("")) {
				bean.setPortChangeCharges(Double.parseDouble(portChangeCharges));
			} else {
				bean.setPortChangeCharges(Double.parseDouble("0"));
			}

			if (portChangeChargesDuplicateCount == 0 && portChangeChargesBreakUpDuplicateCount == 0 && portChangeChargesJournalDuplicateCount == 0 && !bargeVoyageFlag) {

				if (bean.getPortChangeCharges() > 0) {

					String estimateCode = "", vesselCode = "", sectorCode = "", chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
						estimatesObj.setVoyageId(bean.getVoyageName());
						estimatesObj.setCurrencyCode("USD");
						estimatesObj.setExchangeRate(1);
						estimatesObj.setPortCode(bean.getPortCode());
						estimatesObj.setPortSeq(bean.getPortseq().trim());
						estimatesObj.setEstimateCode(estimateCode);
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());
						estimatesObj.setSectorCode(sectorCode);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if (count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = "delete from estimates_dtl where costtype ='PORT CHANGE CHARGE' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("PORT CHANGE CHARGE");
						estimatesDtlBean.setBcAmount(bean.getPortChangeCharges());

						String remarks = "SYSTEM GENERATED - NET PORT CHANGE CHARGE FOR - " + bean.getVoyageName(), drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "PORT CHANGE CHARGE", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"PORT CHANGE CHARGE", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate PORT CHANGE CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());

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
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if (count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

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

						estimatesDtlBean.setCostType("PORT CHANGE CHARGE");
						estimatesDtlBean.setBcAmount(bean.getPortChangeCharges());
						String remarks = "SYSTEM GENERATED - NET PORT CHANGE CHARGE FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "PORT CHANGE CHARGE", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"PORT CHANGE CHARGE", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate PORT CHANGE CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println(
						"Already PORT CHANGE CHARGES approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}
			
		}catch(Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "PORT CHANGE CHARGES", e);

		}
	}

	private void getTerminalStevedoreCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName, boolean bargeVoyageFlag) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0, loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}
			
			String userId = "M001";
			double bcAmtInccu = 0.0;
			double termAmt = 0.0;

			String terminalCostCheck = " select count(*) as count from estimates_dtl where costtype ='Terminal Stevedore' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

			Integer terminalDuplicateCount = jdbcTemplate.queryForObject(terminalCostCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String terminalCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050004' and journal_narration ilike '%terminal stevedore%' and journal_no ilike '%JVPR%' ";

			Integer terminalJournalDuplicateCount = jdbcTemplate.queryForObject(terminalCostCheckJournal,
					new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String terminalCostBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'Terminal Stevedore' ";

			Integer terminalCostBreakUpDuplicateCount = jdbcTemplate.queryForObject(terminalCostBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String terminalCost = "";
			if (bean.getPortCode().trim().equalsIgnoreCase("INCCU")) {

				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				String sailingDate = "";
				List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });
				for (Map row : sailingDtRow) {
					sailingDate = String.valueOf(row.get("SAILING_DT"));
				}
				if (sailingDate.equalsIgnoreCase("")) {
					List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ETA_DATE,
							new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });
					for (Map row : etaDtRow) {
						sailingDate = String.valueOf(row.get("ETA_DT"));
					}
				}
				if (!sailingDate.equalsIgnoreCase("")) {
					Date dateSailed = sdf.parse(sailingDate);
					Date dateForTerminalActive = sdf.parse("01/03/2023");
					if (dateSailed.after(dateForTerminalActive) || dateSailed.equals(dateForTerminalActive)) {
						String vesselOptr = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE, new Object[] { bean.getVoyageName().trim() }, String.class);
						if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
							DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
							objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("INR", sailingDate);
							Double exRate = objCommonUtilityBean.getExchangeRate();
							bcAmtInccu = 9440.00 / exRate; // (9440.00 - Tc
															// Amount)
							termAmt = Double.parseDouble(dfNew.format(bcAmtInccu));
							bean.setTerminalCost(termAmt);
						}
					} else {
						terminalCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
								new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() }, String.class);

						if (terminalCost != null && !terminalCost.equalsIgnoreCase("")) {
							bean.setTerminalCost(Double.parseDouble(terminalCost));
						} else {
							bean.setTerminalCost(Double.parseDouble("0"));
						}
					}
				} else {
					terminalCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
							new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() }, String.class);

					if (terminalCost != null && !terminalCost.equalsIgnoreCase("")) {
						bean.setTerminalCost(Double.parseDouble(terminalCost));
					} else {
						bean.setTerminalCost(Double.parseDouble("0"));
					}
				}

			} else if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {
				
				terminalCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW_THLCH,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() }, String.class);

				if (terminalCost != null && !terminalCost.equalsIgnoreCase("")) {
					bean.setTerminalCost(Double.parseDouble(terminalCost));
				} else {
					bean.setTerminalCost(Double.parseDouble("0"));
				}
			
			} else {
				terminalCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() }, String.class);

				if (terminalCost != null && !terminalCost.equalsIgnoreCase("")) {
					bean.setTerminalCost(Double.parseDouble(terminalCost));
				} else {
					bean.setTerminalCost(Double.parseDouble("0"));
				}
			}

			if (terminalDuplicateCount == 0 && terminalCostBreakUpDuplicateCount == 0 && terminalJournalDuplicateCount == 0 && !bargeVoyageFlag) {

				if (bean.getTerminalCost() > 0) {

					String estimateCode = "", vesselCode = "", sectorCode = "", chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
						estimatesObj.setVoyageId(bean.getVoyageName());
						estimatesObj.setCurrencyCode("USD");
						estimatesObj.setExchangeRate(1);
						estimatesObj.setPortCode(bean.getPortCode());
						estimatesObj.setPortSeq(bean.getPortseq().trim());
						estimatesObj.setEstimateCode(estimateCode);
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());
						estimatesObj.setSectorCode(sectorCode);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = "delete from estimates_dtl where costtype ='Terminal Stevedore' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Terminal Stevedore");
						estimatesDtlBean.setBcAmount(bean.getTerminalCost());

						String remarks = "SYSTEM GENERATED - NET TERMINAL STEVEDORE COST FOR - " + bean.getVoyageName(), drAccountHead = "50130013",
								// crAccountHead = "20050002";
								crAccountHead = "20050004"; // ESTIMATE AMOUNT ZERO -THLCH PORTS

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Terminal Stevedore", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						if (bean.getPortCode().contains("CNDCB") || bean.getPortCode().contains("CNXMN") || bean.getPortCode().contains("CNTSN")
								|| bean.getPortCode().contains("CNHUA") || bean.getPortCode().contains("CNTAO") || bean.getPortCode().contains("CNSHA")
								|| bean.getPortCode().contains("CNSHK") || bean.getPortCode().contains("CNNGB") || bean.getPortCode().contains("CNXGG")
								|| bean.getPortCode().contains("KRINC") || bean.getPortCode().contains("KRPUS") || bean.getPortCode().contains("KRKAN")
								|| bean.getPortCode().contains("CNNSA")) {

							jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Terminal Stevedore", estimatesDtlBean.getBcAmount(), userId });

						} else {

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Terminal Stevedore", estimatesDtlBean.getBcAmount(), userId });

						}

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Terminal Stevedore Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
								+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());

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
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if(count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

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

						estimatesDtlBean.setCostType("Terminal Stevedore");
						estimatesDtlBean.setBcAmount(bean.getTerminalCost());
						String remarks = "SYSTEM GENERATED - NET TERMINAL STEVEDORE COST FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50130013",
								// crAccountHead = "20050002";
								crAccountHead = "20050004"; // ESTIMATE AMOUNT ZERO -THLCH PORTS

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Terminal Stevedore", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						if (bean.getPortCode().contains("CNDCB") || bean.getPortCode().contains("CNXMN") || bean.getPortCode().contains("CNTSN")
								|| bean.getPortCode().contains("CNHUA") || bean.getPortCode().contains("CNTAO") || bean.getPortCode().contains("CNSHA")
								|| bean.getPortCode().contains("CNSHK") || bean.getPortCode().contains("CNNGB") || bean.getPortCode().contains("CNXGG")
								|| bean.getPortCode().contains("KRINC") || bean.getPortCode().contains("KRPUS") || bean.getPortCode().contains("KRKAN")
								|| bean.getPortCode().contains("CNNSA")) {

							jdbcTemplate.update(EstimatesQueryUtil.ADD_THC_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Terminal Stevedore", estimatesDtlBean.getBcAmount(), userId });

						} else {

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Terminal Stevedore", estimatesDtlBean.getBcAmount(), userId });

						}

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Terminal Stevedore Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
								+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println(
						"Already Terminal Stevedore Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Terminal Stevedore Cost", e);

		}
	}

	double roundTwoDecimals(double d) {
		DecimalFormat twoDForm = new DecimalFormat("#.##");
		return Double.valueOf(twoDForm.format(d));
	}
	
	private void getAuditCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName, boolean bargeVoyageFlag) {

		try {

			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String auditCostCheck = " select count(*) as count from estimates_dtl where costtype = 'Audit Fee' and VOYAGE_CODE = ? and journal_no is not null and journal_no !='' ";

			Integer auditCostDuplicateCount = jdbcTemplate.queryForObject(auditCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String auditCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '20050002' and journal_narration ilike '%audit cost%' and journal_no ilike '%JVPR%' ";

			Integer auditJournalDuplicateCount = jdbcTemplate.queryForObject(auditCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);
			
			List<String> auditApplicablePortList = new ArrayList<>();

			auditApplicablePortList = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_AUDIT_COST_APPLICABLE_PORT_LIST, String.class);

			int countAudit = 0, countAuditNew = 0;

			String auditCost = "";
			countAudit = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AUDIT_COST_COUNT, Integer.class, bean.getVoyageName());
			countAuditNew = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AUDIT_COST_COUNT_NEW, Integer.class, bean.getVoyageName());

			if (countAudit > 0) {
				auditCost = String.valueOf(12.00);
			} else {
				if (countAuditNew > 0) {
					auditCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AUDIT_COST, new Object[] { bean.getVoyageName() }, String.class);
				} else {
					auditCost = String.valueOf(0.00);
				}
			}

			if (auditCost != null && !auditCost.equalsIgnoreCase("")) {
				bean.setAuditCost(Double.parseDouble(auditCost));
			} else {
				bean.setAuditCost(Double.parseDouble("0"));
			}

			if (auditCostDuplicateCount == 0 && auditJournalDuplicateCount == 0 && !bargeVoyageFlag && auditApplicablePortList.contains(bean.getPortCode().trim())) {

				if (bean.getAuditCost() > 0) {

					String estimateCode = "", vesselCode = "", sectorCode = "", chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
						estimatesObj.setPortCode(bean.getPortCode().trim());
						estimatesObj.setPortSeq(bean.getPortseq().trim());
						estimatesObj.setEstimateCode(estimateCode);
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());
						estimatesObj.setSectorCode(sectorCode);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if (count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = " delete from estimates_dtl where costtype = 'Audit Fee' and ESTIMATECODE = ? and VOYAGE_CODE = ? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName() });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						String bk = bean.getVoyageName();
						String temp[] = bk.split("-");

						System.out.println(temp[0]);

						estimatesDtlBean.setCostType("Audit Fee");
						estimatesDtlBean.setBcAmount(bean.getAuditCost());

						String remarks = "SYSTEM GENERATED - NET AUDIT COST FOR - " + bean.getVoyageName(), drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Audit Fee", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode().trim(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Audit Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());

					} else {

						Estimates estimatesObj = new Estimates();
						estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
						estimatesObj.setPortCode(bean.getPortCode().trim());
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
						estimatesObj.setCompanyCode(bean.getCompanycode().trim());

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//						if (count == 0) {
//							estimatesObj.setCreated_date(approveDate);
//						} else {
							estimatesObj.setCreated_date(dateFormat.format(new Date()));
//						}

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

						estimatesDtlBean.setCostType("Audit Fee");
						estimatesDtlBean.setBcAmount(bean.getAuditCost());
						String remarks = "SYSTEM GENERATED - NET AUDIT COST FOR - " + estimatesObj.getVoyageId(), drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Audit Fee", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode().trim(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Audit Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println("Already Audit Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Audit Cost", e);

		}
	}
	
	private void getAQABAPort(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName, boolean bargeVoyageFlag, List<String> aqabaCaptureList) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String AQABAPort = " select count(*) as count from estimates_dtl where costtype ='AQABA Cost' and VOYAGE_CODE = ? and journal_no is not null and journal_no !='' ";

			Integer AQABAPortDuplicateCount = jdbcTemplate.queryForObject(AQABAPort, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String AQABACostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '40070002' and journal_no ilike '%JVPR%' ";

			Integer AQABAJournalDuplicateCount = jdbcTemplate.queryForObject(AQABACostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String AQABAPortCount1 = "select count(*) from get_Aqaba_port_RebateAmt(?,?)";

			Integer countAQABAPort = jdbcTemplate.queryForObject(AQABAPortCount1, new Object[] { bean.getVoyageName(),bean.getPortCode() }, Integer.class);
			if (countAQABAPort > 0) {
				String AQABAPortc = "";
				AQABAPortc = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_get_Aqaba_port_RebateAmt, new Object[] { bean.getVoyageName(),bean.getPortCode() }, String.class);

				if (AQABAPortc != null && !AQABAPortc.equalsIgnoreCase("")) {
					bean.setAQABAPortAmt(Double.parseDouble(AQABAPortc));
				} else {
					bean.setAQABAPortAmt(Double.parseDouble("0"));
				}

				if (AQABAPortDuplicateCount == 0 && AQABAJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getAQABAPortAmt() > 0) {
						
						String fileNameAqaba = "";
						
						if (!aqabaCaptureList.contains(bean.getVoyageName())) {
							fileNameAqaba = VoyageCostingServiceOptmzd
									.rebateExcelExport(ConfigurationProps.exportFilesRVCPath, bean.getVoyageName());
							aqabaCaptureList.add(bean.getVoyageName());
						}

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
							estimatesObj.setVoyageId(bean.getVoyageName());
							estimatesObj.setCurrencyCode("USD");
							estimatesObj.setExchangeRate(1);
							estimatesObj.setPortCode(bean.getPortCode());
							estimatesObj.setPortSeq(bean.getPortseq().trim());
							estimatesObj.setEstimateCode(estimateCode);
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='AQABA Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("AQABA Cost");
							estimatesDtlBean.setBcAmount(bean.getAQABAPortAmt());

							String remarks = "SYSTEM GENERATED - Rebate receivable from AQABA Port for Voyage-" + bean.getVoyageName(),
									drAccountHead = "10090021", crAccountHead = "40070002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AQABA Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),estimatesDtlBean.getPolSeq(), null, null, 0, null,
											null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, fileNameAqaba);
							System.out.println("Estimate AQABA Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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
											bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(), estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("AQABA Cost");
							estimatesDtlBean.setBcAmount(bean.getAQABAPortAmt());
							String remarks = "SYSTEM GENERATED - Rebate receivable from AQABA Port for Voyage-" + bean.getVoyageName(),
									drAccountHead = "10090021", crAccountHead = "40070002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AQABA Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, fileNameAqaba);
							System.out.println("Estimate AQABA Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out
							.println("Already AQABA port approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			}
			
			// Pod Wise Start
			
			Integer countAQABAPod = jdbcTemplate.queryForObject(AQABAPortCount1,
					new Object[] { bean.getVoyageName(), bean.getPod() }, Integer.class);
			if (countAQABAPod > 0) {
				String AQABAPortc = "";
				AQABAPortc = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_get_Aqaba_port_RebateAmt,
						new Object[] { bean.getVoyageName(), bean.getPod() }, String.class);

				if (AQABAPortc != null && !AQABAPortc.equalsIgnoreCase("")) {
					bean.setAQABAPortAmt(Double.parseDouble(AQABAPortc));
				} else {
					bean.setAQABAPortAmt(Double.parseDouble("0"));
				}

				if (AQABAPortDuplicateCount == 0 && AQABAJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getAQABAPortAmt() > 0) {

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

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
							estimatesObj.setVoyageId(bean.getVoyageName());
							estimatesObj.setCurrencyCode("USD");
							estimatesObj.setExchangeRate(1);
							estimatesObj.setPortCode(bean.getPod());
							estimatesObj.setPortSeq(bean.getPodSeq().trim());
							estimatesObj.setEstimateCode(estimateCode);
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class,
									bean.getVoyageName());
							estimatesObj.setCompanyCode(company);
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject(
									"select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?",
									new Object[] { estimateCode }, Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='AQABA Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(),
									bean.getPod(), Integer.parseInt(bean.getPodSeq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("AQABA Cost");
							estimatesDtlBean.setBcAmount(bean.getAQABAPortAmt());

							String remarks = "SYSTEM GENERATED - Rebate receivable from AQABA Port for Voyage-"
									+ bean.getVoyageName(), drAccountHead = "10090021", crAccountHead = "40070002",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPodSeq() != null && !"".equalsIgnoreCase(bean.getPodSeq()))
								estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
							else
								estimatesDtlBean.setPodSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AQABA Cost", estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPod(),
											crAccountHead, bean.getVoyageName(), estimatesDtlBean.getPodSeq(), null,
											null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate AQABA Cost Approval Completed ..................." + "Voyage:"
									+ bean.getVoyageName() + ",Port:" + bean.getPod() + ",PortSequence:"
									+ bean.getPodSeq());

						} else {

							Estimates estimatesObj = new Estimates();
							estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery,
									String.class);
							estimatesObj.setPortCode(bean.getPod());
							estimatesObj.setPortSeq(bean.getPodSeq().trim());
							estimatesObj.setEstimateCode(estimateCode);

							Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS,
									new BeanPropertyRowMapper<>(Estimates.class), bean.getVoyageName());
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
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(
									EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { bean.getVoyageName() });
							for (Map row : rows) {
								if (row.get("total_no_voy_days") != null
										&& !row.get("total_no_voy_days").toString().trim().isEmpty()) {
									double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
									if (actualRvDays > 0) {
										estimatesObj.setActualRvDays(roundTwoDecimals(actualRvDays));
									} else {
										estimatesObj.setActualRvDays(0);
									}
								} else {
									estimatesObj.setActualRvDays(0);
								}
								estimatesObj.setVoyCommenceDt(row.get("commence_date") == null ? ""
										: String.valueOf(row.get("commence_date")));
								estimatesObj.setVoyCompletionDt(row.get("completion_date") == null ? ""
										: String.valueOf(row.get("completion_date")));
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
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class,
									bean.getVoyageName());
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

							jdbcTemplate.update(insertEstimateQuery, new Object[] { estimateCode,
									estimatesObj.getVesselCode(), estimatesObj.getVoyageId(),
									estimatesObj.getSectorCode(), String.valueOf(estimatesObj.getExpectedRvDays()),
									String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
									"Auto Approved Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001",
									estimatesObj.getCompanyCode(), "P",
									bean.getPodSeq().trim() + "-" + estimatesObj.getPod().trim(),
									estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("AQABA Cost");
							estimatesDtlBean.setBcAmount(bean.getAQABAPortAmt());
							String remarks = "SYSTEM GENERATED - Rebate receivable from AQABA Port for Voyage-"
									+ bean.getVoyageName(), drAccountHead = "10090021", crAccountHead = "40070002",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPodSeq() != null && !"".equalsIgnoreCase(bean.getPodSeq()))
								estimatesDtlBean.setPodSeq(Integer.parseInt(bean.getPodSeq().trim()));
							else
								estimatesDtlBean.setPodSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AQABA Cost", estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPod(),
											crAccountHead, estimatesObj.getVoyageId(), estimatesDtlBean.getPodSeq(),
											null, null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate AQABA Cost Approval Completed ..................." + "Voyage:"
									+ bean.getVoyageName() + ",Port:" + bean.getPod() + ",PortSequence:"
									+ bean.getPodSeq());
						}

					}

				} else {
					System.out.println("Already AQABA port approved for this voyage:" + bean.getVoyageName() + ",Port:"
							+ bean.getPod() + ",PortSequence:" + bean.getPodSeq());
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "AQABA port", e);

		}

	}
	
	/*private void getBunkerLowSulphurGasOil(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName, boolean bargeVoyageFlag) {

		try {
			
			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String BunkerLowSulphurGasOilcheck = " select count(*) as count from estimates_dtl where (costtype ='Bunker Cost - Low Sulphur Gas Oil' or costtype='Other Cost') and VOYAGE_CODE = ? and acct_head_code='10070008' and journal_no is not null and journal_no !='' ";

			Integer LowSulphurGasOilcheckDuplicateCount = jdbcTemplate.queryForObject(BunkerLowSulphurGasOilcheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String bunkerLSMGOOffCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050007' and journal_narration ilike '%off hire%' and journal_no ilike '%JVPR%' ";

			Integer bunkerLSMGOOffJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerLSMGOOffCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String LowSulphurGasOilCount1 = "select count(*) from VIEW_VOY_OFF_DAYS where voyage_id= ? ";

			Integer countLowSulphurGasOilCount1 = jdbcTemplate.queryForObject(LowSulphurGasOilCount1, new Object[] { bean.getVoyageName() }, Integer.class);
			if (countLowSulphurGasOilCount1 > 0) {
				String offHire = "";
				offHire = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BunkerLowSulphurGasOil, new Object[] { bean.getVoyageName() }, String.class);

				if (offHire != null && !offHire.equalsIgnoreCase("")) {
					bean.setOffhireLowSulphurGasOil(Double.parseDouble(offHire));
				} else {
					bean.setOffhireLowSulphurGasOil(Double.parseDouble("0"));
				}

				if (LowSulphurGasOilcheckDuplicateCount == 0 && bunkerLSMGOOffJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getOffhireLowSulphurGasOil() > 0) {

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
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker Cost - Low Sulphur Gas Oil' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Gas Oil");
							estimatesDtlBean.setBcAmount(bean.getOffhireLowSulphurGasOil());

							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10050007", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Low Sulphur Gas Oil", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker Cost - Low Sulphur Fuel Oil Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());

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
											bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(), estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Gas Oil");
							estimatesDtlBean.setBcAmount(bean.getOffhireLowSulphurGasOil());
							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10050007", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Low Sulphur Gas Oil", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Bunker Cost - Low Sulphur Gas Oil Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already Bunker Cost - Low Sulphur Gas Oil approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
							+ ",PortSequence:" + bean.getPortseq());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void getBunkerLowSulphurFuelOil(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName, boolean bargeVoyageFlag) {

		try {
			
			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String BunkerLowSulphurFuelOilcheck = "select count(*) as count from estimates_dtl where (costtype ='Bunker Cost - Low Sulphur Fuel Oil' or costtype='Other Cost') and VOYAGE_CODE = ? and acct_head_code='10070008' and journal_no is not null and journal_no !='' ";

			Integer LowSulphurFuelOilcheckDuplicateCount = jdbcTemplate.queryForObject(BunkerLowSulphurFuelOilcheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String bunkerVLSFOOffCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050006' and journal_narration ilike '%off hire%' and journal_no ilike '%JVPR%' ";

			Integer bunkerVLSFOOffJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerVLSFOOffCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String LowSulphurFuelOilCount1 = "select count(*) from VIEW_VOY_OFF_DAYS where  voyage_id= ?";

			Integer countoffhire = jdbcTemplate.queryForObject(LowSulphurFuelOilCount1, new Object[] { bean.getVoyageName() }, Integer.class);

			if (countoffhire > 0) {
				String offHire = "";
				offHire = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_LowSulphurFuelOil, new Object[] { bean.getVoyageName() }, String.class);

				if (offHire != null && !offHire.equalsIgnoreCase("")) {
					bean.setLowSulphurFuelOil(Double.parseDouble(offHire));
				} else {
					bean.setLowSulphurFuelOil(Double.parseDouble("0"));
				}

				if (LowSulphurFuelOilcheckDuplicateCount == 0 && bunkerVLSFOOffJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getLowSulphurFuelOil() > 0) {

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
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker Cost - Low Sulphur Fuel Oil' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Fuel Oil");
							estimatesDtlBean.setBcAmount(bean.getLowSulphurFuelOil());

							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10050006", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Low Sulphur Fuel Oil", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker Cost - Low Sulphur Fuel Oil Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());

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
											bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(), estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Fuel Oil");
							estimatesDtlBean.setBcAmount(bean.getLowSulphurFuelOil());
							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10050006", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Low Sulphur Fuel Oil", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker Cost - Low Sulphur Fuel Oil Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already Bunker Cost - Low Sulphur Fuel Oil approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
							+ ",PortSequence:" + bean.getPortseq());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}*/

	private void getChaterHireOffHireCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, String fileName, boolean bargeVoyageFlag) {

		try {
			
			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String Offhiredeductionscheck = " select count(*) as count from estimates_dtl where (costtype ='Charter Hire - Off Hire Cost' or costtype='Other Cost') and VOYAGE_CODE = ? and acct_head_code='10070008' and journal_no is not null and journal_no !='' ";

			Integer charterOffHireDuplicateCount = jdbcTemplate.queryForObject(Offhiredeductionscheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String charterOffHireCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10070004' and journal_narration ilike '%off hire%' and journal_no ilike '%JVPR%' ";

			Integer charterOffHireJournalDuplicateCount = jdbcTemplate.queryForObject(charterOffHireCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String charterOffHireDuplicateCount1 = "select count(*) from calc_off_hire(?)";

			Integer countoffhire = jdbcTemplate.queryForObject(charterOffHireDuplicateCount1, new Object[] { bean.getVoyageName() }, Integer.class);
			if (countoffhire > 0) {
				String offHire = "";
				offHire = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_off_HIRE_COST, new Object[] { bean.getVoyageName() }, String.class);

				if (offHire != null && !offHire.equalsIgnoreCase("")) {
					bean.setOffhiredeductions(Double.parseDouble(offHire));
				} else {
					bean.setOffhiredeductions(Double.parseDouble("0"));
				}

				if (charterOffHireDuplicateCount == 0 && charterOffHireJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getOffhiredeductions() > 0) {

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
							String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, bean.getVoyageName());
							estimatesObj.setCompanyCode(company);
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Charter Hire - Off Hire Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Charter Hire - Off Hire Cost");
							estimatesDtlBean.setBcAmount(bean.getOffhiredeductions());

							String remarks = "SYSTEM GENERATED - Charter hire expense during Vessel " + bean.getVoyageName() + " off hired for the period from "
									+ estimatesObj.getOFFHIRE_fromdate() + " to " + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10070004", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Charter Hire - Off Hire Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Charter Hire - Off Hire Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());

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
											bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(), estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Charter Hire - Off Hire Cost");
							estimatesDtlBean.setBcAmount(bean.getOffhiredeductions());
							String remarks = "SYSTEM GENERATED - Charter hire expense during Vessel " + bean.getVoyageName() + " off hired for the period from "
									+ estimatesObj.getOFFHIRE_fromdate() + " to " + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10070004", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Charter Hire - Off Hire Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Charter - Off Hire Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already Charter - Off Hire Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:"
							+ bean.getPortseq());
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Off Hire Cost", e);

		}

	}
	
	private void getBunkerFuelOilOffHire(CommonUtilityBean bean, Connection conn, PreparedStatement pst2,
			ResultSet rs2, String fileName, boolean bargeVoyageFlag) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String BunkerFuelOilcheck = "select count(*) as count from estimates_dtl where (costtype = 'Bunker Cost - Fuel Oil' or costtype = 'Other Cost') and VOYAGE_CODE = ? and acct_head_code = '10070008' and journal_no is not null and journal_no !='' ";

			Integer FuelOilcheckDuplicateCount = jdbcTemplate.queryForObject(BunkerFuelOilcheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String bunkerFOOffCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050006' and journal_narration ilike '%off hire%' and journal_no ilike '%JVPR%' ";

			Integer bunkerFOOffJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerFOOffCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String FuelOilCount1 = " select count(*) from VIEW_VOY_OFF_DAYS where  voyage_id = ? ";

			Integer countoffhire = jdbcTemplate.queryForObject(FuelOilCount1, new Object[] { bean.getVoyageName() }, Integer.class);

			if (countoffhire > 0) {
				String offHire = "";
				offHire = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BunkerFuelOil, new Object[] { bean.getVoyageName() }, String.class);

				if (offHire != null && !offHire.equalsIgnoreCase("")) {
					bean.setLowSulphurFuelOil(Double.parseDouble(offHire));
				} else {
					bean.setLowSulphurFuelOil(Double.parseDouble("0"));
				}

				if (FuelOilcheckDuplicateCount == 0 && bunkerFOOffJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getLowSulphurFuelOil() > 0) {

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
							estimatesObj.setPortCode(null);
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker Cost - Fuel Oil' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Fuel Oil");
							estimatesDtlBean.setBcAmount(bean.getLowSulphurFuelOil());

							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10050006", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Fuel Oil", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker Cost - Fuel Oil Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());

						} else {

							Estimates estimatesObj = new Estimates();
							estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
							estimatesObj.setPortCode(null);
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
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());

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

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Fuel Oil");
							estimatesDtlBean.setBcAmount(bean.getLowSulphurFuelOil());
							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), drAccountHead = "10070008",
									crAccountHead = "10050006", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Fuel Oil", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker Cost - Fuel Oil Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already Bunker Cost - Fuel Oil approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
							+ ",PortSequence:" + bean.getPortseq());
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker Cost - Fuel Oil", e);
		}
	}
	
	private void getBunkerGasOilOffHire(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2,
			String fileName, boolean bargeVoyageFlag) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String BunkerGasOilcheck = " select count(*) as count from estimates_dtl where (costtype = 'Bunker Cost - Gas Oil' or costtype = 'Other Cost') and VOYAGE_CODE = ? and acct_head_code = '10070008' and journal_no is not null and journal_no !='' ";

			Integer GasOilcheckDuplicateCount = jdbcTemplate.queryForObject(BunkerGasOilcheck,
					new Object[] { bean.getVoyageName() }, Integer.class);

			String bunkerGOOffCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050007' and journal_narration ilike '%off hire%' and journal_no ilike '%JVPR%' ";

			Integer bunkerGOOffJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerGOOffCostCheckJournal,
					new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String GasOilCount1 = " select count(*) from VIEW_VOY_OFF_DAYS where voyage_id = ? ";

			Integer countGasOilCount1 = jdbcTemplate.queryForObject(GasOilCount1, new Object[] { bean.getVoyageName() },
					Integer.class);

			if (countGasOilCount1 > 0) {

				String offHire = "";
				offHire = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BunkerGasOil,
						new Object[] { bean.getVoyageName() }, String.class);

				if (offHire != null && !offHire.equalsIgnoreCase("")) {
					bean.setOffhireGasOil(Double.parseDouble(offHire));
				} else {
					bean.setOffhireGasOil(Double.parseDouble("0"));
				}

				if (GasOilcheckDuplicateCount == 0 && bunkerGOOffJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getOffhireGasOil() > 0) {

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

						List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(chkEstimate,
								new Object[] { bean.getVoyageName() });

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
							estimatesObj.setPortCode(null);
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if (count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject(
									"select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?",
									new Object[] { estimateCode }, Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype = 'Bunker Cost - Gas Oil' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(),
									bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(
									EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Gas Oil");
							estimatesDtlBean.setBcAmount(bean.getOffhireGasOil());

							String remarks = "SYSTEM GENERATED - Gas oil consumption of MT during the vessel "
									+ estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), 
									drAccountHead = "10070008", crAccountHead = "10050007",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Gas Oil",
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(),
											drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0,
											null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead,
									crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker Cost - Gas Oil Approval Completed ..................."
									+ "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());

						} else {

							Estimates estimatesObj = new Estimates();
							estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery,
									String.class);
							estimatesObj.setPortCode(null);
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);

							Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS,
									new BeanPropertyRowMapper<>(Estimates.class), bean.getVoyageName());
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
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(
									EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { bean.getVoyageName() });
							for (Map row : rows) {
								if (row.get("total_no_voy_days") != null
										&& !row.get("total_no_voy_days").toString().trim().isEmpty()) {
									double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
									if (actualRvDays > 0) {
										estimatesObj.setActualRvDays(roundTwoDecimals(actualRvDays));
									} else {
										estimatesObj.setActualRvDays(0);
									}
								} else {
									estimatesObj.setActualRvDays(0);
								}
								estimatesObj.setVoyCommenceDt(row.get("commence_date") == null ? ""
										: String.valueOf(row.get("commence_date")));
								estimatesObj.setVoyCompletionDt(row.get("completion_date") == null ? ""
										: String.valueOf(row.get("completion_date")));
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
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if (count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
									+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
									+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

							jdbcTemplate.update(insertEstimateQuery, new Object[] { estimateCode,
									estimatesObj.getVesselCode(), estimatesObj.getVoyageId(),
									estimatesObj.getSectorCode(), String.valueOf(estimatesObj.getExpectedRvDays()),
									String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
									"Auto Approved Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001",
									estimatesObj.getCompanyCode(), "P",
									bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(),
									estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(
									EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Gas Oil");
							estimatesDtlBean.setBcAmount(bean.getOffhireGasOil());
							String remarks = "SYSTEM GENERATED - Gas oil consumption of MT during the vessel "
									+ estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), 
									drAccountHead = "10070008", crAccountHead = "10050007",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Gas Oil",
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(),
											drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null,
											null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead,
									crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Bunker Cost - Gas Oil Approval Completed ..................."
									+ "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already Bunker Cost - Gas Oil approved for this voyage:" + bean.getVoyageName()
							+ ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker Cost - Gas Oil", e);
		}
	}
	
	private void getBunkerLowSulphurGasOilOffHire(CommonUtilityBean bean, Connection conn, PreparedStatement pst2,
			ResultSet rs2, String fileName, boolean bargeVoyageFlag) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END	

			String BunkerLowSulphurGasOilcheck = " select count(*) as count from estimates_dtl where (costtype = 'Bunker Cost - Low Sulphur Gas Oil' or costtype = 'Other Cost') and VOYAGE_CODE = ? and acct_head_code = '10070008' and journal_no is not null and journal_no !='' ";

			Integer LowSulphurGasOilcheckDuplicateCount = jdbcTemplate.queryForObject(BunkerLowSulphurGasOilcheck,
					new Object[] { bean.getVoyageName() }, Integer.class);

			String bunkerLSMGOOffCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050007' and journal_narration ilike '%off hire%' and journal_no ilike '%JVPR%' ";

			Integer bunkerLSMGOOffJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerLSMGOOffCostCheckJournal,
					new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String LowSulphurGasOilCount1 = " select count(*) from VIEW_VOY_OFF_DAYS where voyage_id= ? ";

			Integer countLowSulphurGasOilCount1 = jdbcTemplate.queryForObject(LowSulphurGasOilCount1,
					new Object[] { bean.getVoyageName() }, Integer.class);
			
			if (countLowSulphurGasOilCount1 > 0) {
				String offHire = "";
				offHire = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BunkerLowSulphurGasOil,
						new Object[] { bean.getVoyageName() }, String.class);

				if (offHire != null && !offHire.equalsIgnoreCase("")) {
					bean.setOffhireLowSulphurGasOil(Double.parseDouble(offHire));
				} else {
					bean.setOffhireLowSulphurGasOil(Double.parseDouble("0"));
				}

				if (LowSulphurGasOilcheckDuplicateCount == 0 && bunkerLSMGOOffJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getOffhireLowSulphurGasOil() > 0) {

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

						List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(chkEstimate,
								new Object[] { bean.getVoyageName() });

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
							estimatesObj.setPortCode(null);
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if (count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject(
									"select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?",
									new Object[] { estimateCode }, Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype = 'Bunker Cost - Low Sulphur Gas Oil' and ESTIMATECODE = ? and VOYAGE_CODE = ? and port = ? and PORT_SEQUENCE = ? ";

							jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(),
									bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(
									EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Gas Oil");
							estimatesDtlBean.setBcAmount(bean.getOffhireLowSulphurGasOil());

							String remarks = "SYSTEM GENERATED - Low Sulpher Gas Oil consumption of MT during the vessel "
									+ estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), 
									drAccountHead = "10070008", crAccountHead = "10050007",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Low Sulphur Gas Oil",
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(),
											drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0,
											null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead,
									crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println(
									"Estimate Bunker Cost - Low Sulphur Gas Oil Approval Completed ..................."
											+ "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
											+ ",PortSequence:" + bean.getPortseq());

						} else {

							Estimates estimatesObj = new Estimates();
							estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery,
									String.class);
							estimatesObj.setPortCode(null);
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);

							Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS,
									new BeanPropertyRowMapper<>(Estimates.class), bean.getVoyageName());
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
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(
									EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { bean.getVoyageName() });
							for (Map row : rows) {
								if (row.get("total_no_voy_days") != null
										&& !row.get("total_no_voy_days").toString().trim().isEmpty()) {
									double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
									if (actualRvDays > 0) {
										estimatesObj.setActualRvDays(roundTwoDecimals(actualRvDays));
									} else {
										estimatesObj.setActualRvDays(0);
									}
								} else {
									estimatesObj.setActualRvDays(0);
								}
								estimatesObj.setVoyCommenceDt(row.get("commence_date") == null ? ""
										: String.valueOf(row.get("commence_date")));
								estimatesObj.setVoyCompletionDt(row.get("completion_date") == null ? ""
										: String.valueOf(row.get("completion_date")));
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
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if (count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
									+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
									+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

							jdbcTemplate.update(insertEstimateQuery, new Object[] { estimateCode,
									estimatesObj.getVesselCode(), estimatesObj.getVoyageId(),
									estimatesObj.getSectorCode(), String.valueOf(estimatesObj.getExpectedRvDays()),
									String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
									"Auto Approved Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001",
									estimatesObj.getCompanyCode(), "P",
									bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(),
									estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(
									EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Gas Oil");
							estimatesDtlBean.setBcAmount(bean.getOffhireLowSulphurGasOil());
							String remarks = "SYSTEM GENERATED - Low Sulphur Gas Oil consumption of MT during the vessel "
									+ estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), 
									drAccountHead = "10070008", crAccountHead = "10050007",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Low Sulphur Gas Oil",
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(),
											drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null,
											null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead,
									crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out
									.println("Bunker Cost - Low Sulphur Gas Oil Approval Completed ..................."
											+ "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
											+ ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println(
							"Already Bunker Cost - Low Sulphur Gas Oil approved for this voyage:" + bean.getVoyageName()
									+ ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker Cost - Low Sulphur Gas Oil", e);

		}
	}
	
	private void getBunkerVeryLowSulphurFuelOilOffHire(CommonUtilityBean bean, Connection conn, PreparedStatement pst2,
			ResultSet rs2, String fileName, boolean bargeVoyageFlag) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";
			
			int count = 0;
			int loadingApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			if (!bean.getLoading_id().trim().equalsIgnoreCase("")) {

				loadingApprovedCount = jdbcTemplate.queryForObject("select count(approved_dt) from loading_summary where loading_id = ?",
						new Object[] { bean.getLoading_id().trim() }, Integer.class);

				if (loadingApprovedCount > 0) {

					count = jdbcTemplate
							.queryForObject(
									"select count(*) from closing_account where company_code = ? and (select approved_dt::date from loading_summary where loading_id = ?) "
											+ " between fromdate::date and todate::date ",
									new Object[] { bean.getCompanycode().trim(), bean.getLoading_id().trim() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject("select to_char(approved_dt::date,'dd/MM/yyyy') from loading_summary where loading_id = ? ",
							new Object[] { bean.getLoading_id().trim() }, String.class);

				}
			} else {

				count = 1;

			}

			// END

			String BunkerVLSFOcheck = "select count(*) as count from estimates_dtl where (costtype = 'Bunker Cost - Very Low Sulphur Fuel Oil' or costtype = 'Other Cost') and VOYAGE_CODE = ? and acct_head_code = '10070008' and journal_no is not null and journal_no !='' ";

			Integer VLSFOcheckDuplicateCount = jdbcTemplate.queryForObject(BunkerVLSFOcheck,
					new Object[] { bean.getVoyageName() }, Integer.class);

			String bunkerVLSFOOffCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050006' and journal_narration ilike '%off hire%' and journal_no ilike '%JVPR%' ";

			Integer bunkerVLSFOOffJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerVLSFOOffCostCheckJournal,
					new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String VLSFOCount1 = " select count(*) from VIEW_VOY_OFF_DAYS where voyage_id = ? ";

			Integer countoffhire = jdbcTemplate.queryForObject(VLSFOCount1, new Object[] { bean.getVoyageName() },
					Integer.class);

			if (countoffhire > 0) {
				String offHire = "";
				offHire = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BunkerLowSulphurFuelOil,
						new Object[] { bean.getVoyageName() }, String.class);

				if (offHire != null && !offHire.equalsIgnoreCase("")) {
					bean.setLowSulphurFuelOil(Double.parseDouble(offHire));
				} else {
					bean.setLowSulphurFuelOil(Double.parseDouble("0"));
				}

				if (VLSFOcheckDuplicateCount == 0 && bunkerVLSFOOffJournalDuplicateCount == 0 && !bargeVoyageFlag) {

					if (bean.getLowSulphurFuelOil() > 0) {

						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

						List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(chkEstimate,
								new Object[] { bean.getVoyageName() });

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
							estimatesObj.setPortCode(null);
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if (count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject(
									"select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?",
									new Object[] { estimateCode }, Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker Cost - Very Low Sulphur Fuel Oil' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(),
									bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(
									EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Very Low Sulphur Fuel Oil");
							estimatesDtlBean.setBcAmount(bean.getLowSulphurFuelOil());

							String remarks = "SYSTEM GENERATED - Very Low Sulphur Fuel Oil consumption of MT during the vessel "
									+ estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), 
									drAccountHead = "10070008", crAccountHead = "10050006",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Very Low Sulphur Fuel Oil",
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(),
											drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0,
											null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead,
									crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println(
									"Estimate Bunker Cost - Very Low Sulphur Fuel Oil Approval Completed ..................."
											+ "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
											+ ",PortSequence:" + bean.getPortseq());

						} else {

							Estimates estimatesObj = new Estimates();
							estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery,
									String.class);
							estimatesObj.setPortCode(null);
							estimatesObj.setPortSeq("0");
							estimatesObj.setEstimateCode(estimateCode);

							Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS,
									new BeanPropertyRowMapper<>(Estimates.class), bean.getVoyageName());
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
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(
									EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { bean.getVoyageName() });
							for (Map row : rows) {
								if (row.get("total_no_voy_days") != null
										&& !row.get("total_no_voy_days").toString().trim().isEmpty()) {
									double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
									if (actualRvDays > 0) {
										estimatesObj.setActualRvDays(roundTwoDecimals(actualRvDays));
									} else {
										estimatesObj.setActualRvDays(0);
									}
								} else {
									estimatesObj.setActualRvDays(0);
								}
								estimatesObj.setVoyCommenceDt(row.get("commence_date") == null ? ""
										: String.valueOf(row.get("commence_date")));
								estimatesObj.setVoyCompletionDt(row.get("completion_date") == null ? ""
										: String.valueOf(row.get("completion_date")));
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
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if (count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
									+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
									+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

							jdbcTemplate.update(insertEstimateQuery, new Object[] { estimateCode,
									estimatesObj.getVesselCode(), estimatesObj.getVoyageId(),
									estimatesObj.getSectorCode(), String.valueOf(estimatesObj.getExpectedRvDays()),
									String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
									"Auto Approved Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001",
									estimatesObj.getCompanyCode(), "P",
									bean.getPortseq().trim() + "-" + estimatesObj.getPortCode().trim(),
									estimatesObj.getExchangeRate() });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(
									EstimatesQueryUtil.GET_OFF_HIRE_DATE, new Object[] { bean.getVoyageName() });

							for (Map row : rows1) {
								estimatesObj.setOFFHIRE_fromdate(row.get("OFFHIRE_fromdate").toString());
								estimatesObj.setOFFHIRE_todate(row.get("OFFHIRE_todate").toString());
							}

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Bunker Cost - Very Low Sulphur Fuel Oil");
							estimatesDtlBean.setBcAmount(bean.getLowSulphurFuelOil());
							String remarks = "SYSTEM GENERATED - Very Low Sulphur Fuel Oil consumption of MT during the vessel "
									+ estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate(), 
									drAccountHead = "10070008", crAccountHead = "10050006",
									drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker Cost - Very Low Sulphur Fuel Oil",
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(),
											drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null,
											null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead,
									crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println(
									"Estimate Bunker Cost - Very Low Sulphur Fuel Oil Approval Completed ..................."
											+ "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
											+ ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already Bunker Cost - Very Low Sulphur Fuel Oil approved for this voyage:"
							+ bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:"
							+ bean.getPortseq());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker Cost - Very Low Sulphur Fuel Oil", e);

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
						
						/*String originalPath = ConfigurationProps.exportFilesPath;
						String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + journalNumber;

						File checkfile1 = new File(DestinationPath);
						if (!checkfile1.exists())
							checkfile1.mkdir();
 
						int fileCheck = checkFileExists(originalPath,fileName);
                        System.out.println("fileCheck :"+fileCheck);

						if (fileCheck == 1) {
							
							File original = new File(originalPath + "/" + fileName);
							File destination = new File(DestinationPath + "/" + fileName);
							
							Files.copy(original, destination);
							jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { journalNumber, fileName, DestinationPath });
							
						}*/
						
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
	
	public boolean ApproveEstimateForSubAccountMandatory(EstimatesDtlBean estimatesDtlBean, Estimates estimatesObj, String drAccountHead, String crAccountHead,
			String drSubAcctCode, String crSubAcctCode, String fileName, String fileNameAqaba) {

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

			Integer count = jdbcTemplate.queryForObject(queryChk, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq() },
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
				journalNumber = jdbcTemplate.queryForObject(queryChk1, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq() },
						String.class);
				refernceNo = jdbcTemplate.queryForObject(queryChk2, new Object[] { estimatesObj.getVoyageId(), estimatesObj.getPortCode(), estimatesObj.getPortSeq() },
						String.class);

			}

			// END

			String remarks = estimatesObj.getRemarks() + " " + estimatesObj.getVoyageId() + " Actual Days: " + estimatesObj.getActualRvDays();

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
						System.out.println("MJVPR - " + journalNumber + " Created for OWN VOYAGE - " + estimatesObj.getVoyageId() + " PORT - " + estimatesDtlBean.getPort()
								+ "PORT SEQ - " + estimatesObj.getPortSeq() + " COMPANY CODE - " + estimatesObj.getCompanyCode());
						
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
						
						/*String originalPath = ConfigurationProps.exportFilesPath;
						String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + journalNumber;

						File checkfile1 = new File(DestinationPath);
						if (!checkfile1.exists())
							checkfile1.mkdir();
 
						int fileCheck = checkFileExists(originalPath,fileName);
                        System.out.println("fileCheck :"+fileCheck);

						if (fileCheck == 1) {
							
							File original = new File(originalPath + "/" + fileName);
							File destination = new File(DestinationPath + "/" + fileName);
							
							Files.copy(original, destination);
							jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { journalNumber, fileName, DestinationPath });
							
						}*/
						
						// END
					}
				}

				System.out.println("port " + estimatesDtlBean.getPort() + "draccoount: " + drAccountHead + " : ");
				int sl_no = 0;
				if (count > 0 || duplicateCount > 0) {

					sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from JOURNALVOUCHER_DTL where journal_no = ? ", new Object[] { journalNumber },
							Integer.class);

					iJvDtlCount = 1 + sl_no;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, drAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), estimatesDtlBean.getBcAmount(), 0,
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									drAccountHead.substring(0, 4), estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, drSubAcctCode, null, estimatesObj.getPortCode(), null, null,
									null, null, null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, crAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									crAccountHead.substring(0, 4), 0, estimatesDtlBean.getBcAmount(), iJvDtlCount, crSubAcctCode, null, estimatesObj.getPortCode(), null, null,
									null, null, null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });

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
									drAccountHead.substring(0, 4), estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, drSubAcctCode, null, estimatesObj.getPortCode(), null, null,
									null, null, null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, crAccountHead, estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
									estimatesDtlBean.getOtherRemarks(), null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(),
									crAccountHead.substring(0, 4), 0, estimatesDtlBean.getBcAmount(), iJvDtlCount, crSubAcctCode, null, estimatesObj.getPortCode(), null, null,
									null, null, null, estimatesObj.getCompanyCode(), null, null, null, estimatesObj.getPortSeq(), refernceNo, null, null, null });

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
			ex.printStackTrace();
		}
		return true;
	}

	public boolean loadingStatusUpdate(String loadingId) {
		try {

			System.out.println("Loading No: " + loadingId);
			if (!"".equalsIgnoreCase(loadingId) && loadingId != null) {
				jdbcTemplate.update(EstimatesQueryUtil.UPDATE_LOADING_STATUS, new Object[] { "A", loadingId });
			}

		} catch (Exception e) {
			// TODO: handle exception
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
			email.setSubject("MARSALINER Automated Third Party JVPR List - " + df.format(dateobj));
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
			psl.setString(2, "EstimatesAutoApprovalThirdPartyVoyage scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();

			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);*/
			
			sendMail(email, "");

			System.out.println("EstimatesAutoApprovalThirdPartyVoyage scheduler end");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}
	}
	
	public int checkFileExists(String originalPath,String  argv) throws IOException {
		int flag = 0;
		try {
			// Create an object of the File class
			// Replace the file path with path of the directory
			File directory = new File( originalPath);

			// store all names with same name
			// with/without extension
			String[] flist = directory.list();
			
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {

				// Linear search in the array
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}

			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
}