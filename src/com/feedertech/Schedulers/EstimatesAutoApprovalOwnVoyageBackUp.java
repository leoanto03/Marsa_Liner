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
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingQueryUtilOptmzd;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;

@Component("EstimatesAutoApprovalOwnVoyageBackUp")
public class EstimatesAutoApprovalOwnVoyageBackUp extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	private PortTariffDetailExcelService portTariffDetailExcelService;
	
	@Autowired
	private DisbursementAccountingService disbursementAccountingService;
	
	@Autowired
	private AgencyTariffDetailService agencyTariffService;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;
	
	@Autowired
	private EstimatesDAO estimatesDao;
	
	@Autowired
	CostingSchedulerLog costingLog;
	
	private static int costingSchedulerId;

	final DecimalFormat dfNew = new DecimalFormat("0.00");

	private static String scheduleId;

	private String voyageId;
	private String pol;
	private String pol_seq;

	@Value("${scheduler.EstimatesAutoApprovalOwnVoyage}")
	public void setScheduleId(String val) {
		EstimatesAutoApprovalOwnVoyageBackUp.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {

		Connection conn = null;
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {

			System.out.println("Estimate Auto Approval Own Voyage Scheduler ####START####");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rs = null, rs1 = null, rs2 = null, rsSeqmanual = null;
			PreparedStatement pst = null, pst1 = null, pst2 = null;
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
			psl.setString(2, "Estimate Auto Approval Own Voyage Scheduler Start");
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

//			String piaquery = " with a as(select distinct voyage_code from estimates where status = 'A' order by voyage_code), "
//					+ " b as(select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id "
//					+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command "
//					+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') "
//					+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) "
//					+ " and lo.approved_dt::date >= '2023-11-01' and third_party = 'S' and activity_code not in ('A0003') order by v.voyage_id, port_sequence asc) "
//					+ " select * from b where voyage_id not in (select * from a) ";
			
//			String piaquery = " with a as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar, company_wise from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
//					+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
//					+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
//					+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) " 
//					+ " and lo.approved_dt::date >= '2023-12-17' and third_party = 'S' and activity_code not in ('A0002','A0003') and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc) "
//					+ " ,b as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar, company_wise from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
//					+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
//					+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
//					+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) " 
//					+ " and lo.approved_dt::date >= '2023-12-24' and third_party = 'S' and activity_code in ('A0002') and vessel_optr = 'MARSALINER' and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc) "
//					+ " select * from a union select * from b ";
			
//			String piaquery = " select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar, company_wise, activity_code, third_party, vessel_optr from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
//					+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
//					+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
//					+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) " 
//					+ " and lo.approved_dt::date >= '2023-12-24' and third_party = 'S' and activity_code not in ('A0003') and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc ";
			costingSchedulerId = costingLog.addSchedulerStartLog("EstimatesAutoApprovalOwnVoyage");

			String piaquery = " with approved as(select distinct voyage_code from estimates where status = 'A' order by voyage_code), "
					+ " a as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar, company_wise, activity_code, third_party, vessel_optr, sector_id " 
					+ " from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id inner join loading_summary lo on lo.voyage_id = v.voyage_id " 
					+ " where v.voyage_id in (select voyage from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y') " 
					+ " and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
					+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id)  " 
					+ " and lo.approved_dt::date >= '2023-12-24' and third_party = 'S' and activity_code not in ('A0003') and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc)" 
					+ " ,without_loading_summary as (select t1.voyage_id from voyage t1 left join (select voyage_id, count(*) as cnt from loading_summary group by voyage_id) " 
					+ " t2 on t1.voyage_id = t2.voyage_id where t2.voyage_id is null or t2.cnt = 0 order by t1.voyage_id asc)" 
					+ " ,b as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar, company_wise, activity_code, third_party, vessel_optr, sector_id " 
					+ " from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
					+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE')" 
					+ " and v.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id)" 
					+ " and third_party = 'S' and activity_code not in ('A0003') and v.voyage_id in (select voyage_id from without_loading_summary) " 
					+ " and v.voyage_id not in (select voyage_id from a) and v.sch_start_date::date >= '2023-12-24' order by v.voyage_id, port_sequence asc)" 
					+ " select * from a where voyage_id not in (select * from approved) union select * from b where voyage_id not in (select * from approved) order by voyage_id, port_sequence asc ";

			pst = conn.prepareStatement(piaquery);
			List<CommonUtilityBean> pialist = new ArrayList<>();
			rs = pst.executeQuery();
			int i = 1;
			
			List<String> agencyTariffList = new ArrayList<>();
			List<String> rvcCaptureList = new ArrayList<>();
			List<String> aqabaCaptureList = new ArrayList<>();
			List<String> voyagesLog = new ArrayList<>();

			while (rs.next()) {

				CommonUtilityBean schBean = new CommonUtilityBean();

				String voyage = rs.getString("voyage_id");
				String port = rs.getString("from_port_id");
				String portSeq = rs.getString("port_sequence");
				String companyCode = rs.getString("company_wise");
				String activityCode = rs.getString("activity_code");
				String thirdParty = rs.getString("third_party");
				String vesselOperator = rs.getString("vessel_optr");
				String sectorCode = rs.getString("sector_id");

				schBean.setVoyageName(voyage);
				schBean.setPortCode(port);
				schBean.setPortseq(portSeq);
				schBean.setCompanycode(companyCode);
				schBean.setActivityCode(activityCode);
				schBean.setThirdParty(thirdParty);
				schBean.setVesselOperator(vesselOperator);
				schBean.setSectorCode(sectorCode);
				voyagesLog.add(rs.getString("voyage_id"));

				if(!agencyTariffList.contains(voyage)) {
					agencyTariffService.refreshData(voyage);
					agencyTariffList.add(voyage);
				}

				if (voyageId == null && pol == null && pol_seq == null) {

					voyageId = voyage;
					pol = port;
					pol_seq = portSeq;

				} else if (voyageId.equalsIgnoreCase(voyage) && pol.equalsIgnoreCase(port) && pol_seq.equalsIgnoreCase(portSeq)) {

				} else {

					voyageId = voyage;
					pol = port;
					pol_seq = portSeq;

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
							+ "then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,from_port_id,vp.port_sequence::text)) "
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
							+ "WHERE  vp.voyage_id= ? and FROM_PORT_ID=? and vp.port_sequence=? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null)   order by vp.voyage_id,vp.PORT_SEQUENCE asc";
				} else {
					agencyCost = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
							+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
							+ "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
							+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
							+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
							+ "coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
							+ "(select case when vp.PORT_SEQUENCE::text is not null "
							+ "then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,from_port_id,vp.port_sequence::text)) "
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
							+ "WHERE  vp.voyage_id= ? and FROM_PORT_ID=? and vp.port_sequence=? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null)   order by vp.voyage_id,vp.PORT_SEQUENCE asc";
				}

				pst1 = conn.prepareStatement(agencyCost);
				pst1.setString(1, voyage);
				pst1.setString(2, port);
				pst1.setInt(3, Integer.parseInt(portSeq.trim()));
				rs1 = pst1.executeQuery();

				while (rs1.next()) {

					schBean.setAgencyCost(rs1.getDouble("AGENCY_CHARGES"));
					schBean.setPortCost(rs1.getInt("port_tariff"));

					/*if ("PSA".equalsIgnoreCase(port))
						schBean.setThcCost(rs1.getDouble("thcCostPsa"));
					else*/
						schBean.setThcCost(rs1.getDouble("thccost"));

				}

				pialist.add(schBean);
				System.out.println("Completed The Count : " + i);
				i++;

			}
			
			costingLog.addVoyagesLog(costingSchedulerId, voyagesLog);

			String fileName = "";

			for (CommonUtilityBean bean : pialist) {
				
				if(!rvcCaptureList.contains(bean.getVoyageName())) {
					fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesRVCPath, "https://80.227.247.14:8041/MARSALINER/MARSALINER/img", bean.getVoyageName(), "FALSE", "YES");
					rvcCaptureList.add(bean.getVoyageName());
				}

				String userId = "M001", approveDate = "";
				
				int count = 0;
				int rvcApprovedCount = 0;
				boolean jointlyNonGFS = false, sectorGalexExclude = false;
				
				// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
				
				rvcApprovedCount = jdbcTemplate.queryForObject(
						"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
						new Object[] { bean.getVoyageName() }, Integer.class);

				if (rvcApprovedCount > 0) {

					count = jdbcTemplate.queryForObject(
							"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
									+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
							new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

					approveDate = jdbcTemplate.queryForObject(
							"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
							+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
							new Object[] { bean.getVoyageName() }, String.class);

				}

				// END
				
				// ADDED BY SUNDAR FOR ACTIVITY CODE & VESSEL OPTR (system auto approval)
				
				if (bean.getActivityCode().trim().equalsIgnoreCase("A0002") && !bean.getVesselOperator().trim().equalsIgnoreCase("MARSALINER")) {
					jointlyNonGFS = true;
				}
				
				// END
				
				// ADDED BY SUNDAR FOR ACTIVITY CODE & VESSEL OPTR (Port Cost _ GALEX _ AEKHL)
				
				if (bean.getPortCode().trim().equalsIgnoreCase("AEKHL") && bean.getSectorCode().trim().equalsIgnoreCase("GALEX")) {
					sectorGalexExclude = true;
				}
				
				// END
				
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

				if (agencyDuplicateCount == 0 && agencyCostBreakUpDuplicateCount == 0 && agencyJournalDuplicateCount == 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Agency Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Agency Cost");
							estimatesDtlBean.setBcAmount(bean.getAgencyCost());
							String remarks = "SYSTEM GENERATED - NET AGENCY COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50010002",
									crAccountHead = "20050001";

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

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Agency Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							estimatesDtlBean.setCostType("Agency Cost");
							estimatesDtlBean.setBcAmount(bean.getAgencyCost());
							String remarks = "SYSTEM GENERATED - NET AGENCY COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50010002",
									crAccountHead = "20050001";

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

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Agency Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}
					}

				} else {
					System.out
							.println("Already Agency Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
				}catch(Exception e) {
					costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Agency Cost", e);
					e.printStackTrace();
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

				if (thcDuplicateCount == 0 && !jointlyNonGFS && thcJournalDuplicateCount == 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='THC Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("THC Cost");
							estimatesDtlBean.setBcAmount(bean.getThcCost());
							String remarks = "SYSTEM GENERATED - NET THC COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50130013",
									crAccountHead = "20050004";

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
							System.out.println("Estimate THC Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							estimatesDtlBean.setCostType("THC Cost");
							estimatesDtlBean.setBcAmount(bean.getThcCost());
							String remarks = "SYSTEM GENERATED - NET THC COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50130013",
									crAccountHead = "20050004";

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
							System.out.println("Estimate THC Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}
					}

				} else {
					System.out.println("Already THC Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
				}catch(Exception e) {
					costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "THC Cost", e);
					e.printStackTrace();
				}
				// THC COST END

				// PORT COST START

				try {
				String portCostCheck = " select count(*) as count from estimates_dtl where costtype ='Port Cost' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

				Integer portDuplicateCount = jdbcTemplate.queryForObject(portCostCheck,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
				
				String portCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050005' and journal_no ilike '%JVPR%' ";

				Integer portJournalDuplicateCount = jdbcTemplate.queryForObject(portCostCheckJournal,
						new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

				String portCostBreakUpCheck = " select count(*) from port_tariff_charge_amount where voyage = ? and port_sequence = ? ";

				Integer portCostBreakUpDuplicateCount = jdbcTemplate.queryForObject(portCostBreakUpCheck,
						new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				if (portDuplicateCount == 0 && portCostBreakUpDuplicateCount == 0 && !jointlyNonGFS && portJournalDuplicateCount == 0 && !sectorGalexExclude) {

					if (bean.getPortCost() > 0) {

						String estimateCode = "", vesselCode = "", sectorCode = "", path = "",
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
							List<PortTariffDetailsBean> test = new ArrayList<>();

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
//							if(count == 0) {
//								estimatesObj.setCreated_date(approveDate);
//							} else {
								estimatesObj.setCreated_date(dateFormat.format(new Date()));
//							}

							int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
									Integer.class);

							String deleteExisting = "delete from estimates_dtl where costtype ='Port Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Port Cost");
							estimatesDtlBean.setBcAmount(bean.getPortCost());
							String remarks = "SYSTEM GENERATED - NET PORT COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080001",
									crAccountHead = "20050005";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Port Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

							portTariffDetailExcelService.portTariffExcelExportapprove(path, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), test,
									estimatesDtlBean.getPolSeq(), estimatesDtlBean.getBcAmount());

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Port Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());

						} else {

							Estimates estimatesObj = new Estimates();
							List<PortTariffDetailsBean> test = new ArrayList<>();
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

							estimatesDtlBean.setCostType("Port Cost");
							estimatesDtlBean.setBcAmount(bean.getPortCost());
							String remarks = "SYSTEM GENERATED - NET PORT COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080001",
									crAccountHead = "20050005";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Port Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

							portTariffDetailExcelService.portTariffExcelExportapprove(path, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), test,
									estimatesDtlBean.getPolSeq(), estimatesDtlBean.getBcAmount());

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Port Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}
					}

				} else {
					System.out.println("Already Port Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
				}catch(Exception e) {
					costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Port Cost", e);
					e.printStackTrace();
				}
				// PORT COST END

				getCharterHireCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getBunkerFocost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getBunkerGocost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getBunkerVLSFOcost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getBunkerLSMGOcost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getTallyCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getAgencyCrcCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getLashingCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getTerminalStevedoreCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

//				getAwrpCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

//				getEwriCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getMiscCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getChaterHireOffHireCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

//				getBunkerLowSulphurFuelOil(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

//				getBunkerLowSulphurGasOil(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getBunkerFuelOilOffHire(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getBunkerGasOilOffHire(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getBunkerLowSulphurGasOilOffHire(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getBunkerVeryLowSulphurFuelOilOffHire(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getMiscCostCharge(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getCharterLiabilityCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getAWRPCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getEWRICost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getKRCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getLohCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getArmedGuardCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getCrewBonusCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
//				getFreightTax(bean, conn, pst2, rs2, jointlyNonGFS);

				getAQABAPort(bean, conn, pst2, rs2, jointlyNonGFS, fileName, aqabaCaptureList);
				
				getITTCharges(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getLashingUnlashingCharges(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getDardanellesCharges(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getPortChangeCharges(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getSuezCanalTransitCharges(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getIpaStevedoreCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getAuditCost(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getOvertimeCharges(bean, conn, pst2, rs2, jointlyNonGFS, fileName);
				
				getAgencyMonitoringFee(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

				getStateAgentEmptyMonitoring(bean, conn, pst2, rs2, jointlyNonGFS, fileName);

			}
			
			System.out.println("Estimate Auto Approval Own Voyage Scheduler End............");
			
			costingLog.addSchedulerEndLog(costingSchedulerId);
			jvMailAlert(schedularSeqId,ip);
			pst.close();
			rs.close();

		} catch (Exception e) {
			System.out.println("Estimate Auto Approval Own Voyage Scheduler ####ERROR####");
			costingLog.addSchedulerErrorLog(costingSchedulerId, e);
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}

	}
	
	private void getStateAgentEmptyMonitoring(CommonUtilityBean bean, Connection conn, PreparedStatement pst2,
			ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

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
			
			if (stateAgentEmptyMonitoringDuplicateCount == 0 && !jointlyNonGFS && stateAgentEmptyMonitoringCostBreakUpDuplicateCount == 0 && stateAgentEmptyMonitoringJournalDuplicateCount == 0) {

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

						String remarks = "SYSTEM GENERATED - NET STATE AGENT EMPTY MONITORING FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080002",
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
						String remarks = "SYSTEM GENERATED - NET STATE AGENT EMPTY MONITORING FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080002",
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
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "STATE AGENT EMPTY MONITORING", e);
			e.printStackTrace();
		}		
	}

	private void getAgencyMonitoringFee(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";

			String AgencyMonitoringFeeCheck = " select count(*) as count from estimates_dtl where costtype = 'Agency Monitoring Fee' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

			Integer AgencyMonitoringFeeDuplicateCount = jdbcTemplate.queryForObject(AgencyMonitoringFeeCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String AgencyMonitoringFeeCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050031' and journal_narration ilike '%AGENCY MONITORING FEE%' and journal_no ilike '%JVPR%' ";

			Integer AgencyMonitoringFeeJournalDuplicateCount = jdbcTemplate.queryForObject(AgencyMonitoringFeeCheckJournal,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String AgencyMonitoringFeeCharges = "";

			int countAgencyMonitoringFee = 0;
			
			countAgencyMonitoringFee = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_AGENCYMONITORINGFEE_COUNT, 
					new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);
			
			if(countAgencyMonitoringFee > 0) {
				
				AgencyMonitoringFeeCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_TUES_AGENCYMONITORINGFEE,
						new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, String.class);
				
			}

			if (AgencyMonitoringFeeCharges != null && !AgencyMonitoringFeeCharges.equalsIgnoreCase("")) {
				bean.setAgencyMonitoringFee(Double.parseDouble(AgencyMonitoringFeeCharges));
			} else {
				bean.setAgencyMonitoringFee(Double.parseDouble("0"));
			}

			if (AgencyMonitoringFeeDuplicateCount == 0 && !jointlyNonGFS && AgencyMonitoringFeeJournalDuplicateCount == 0) {

				if (bean.getAgencyMonitoringFee() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='Agency Monitoring Fee' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Agency Monitoring Fee");
						estimatesDtlBean.setBcAmount(bean.getAgencyMonitoringFee());

						String remarks = "SYSTEM GENERATED - AGENCY MONITORING FEE - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50010006",
								crAccountHead = "20050031";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Agency Monitoring Fee", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Agency Monitoring Fee Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("Agency Monitoring Fee");
						estimatesDtlBean.setBcAmount(bean.getAgencyMonitoringFee());
						
						String remarks = "SYSTEM GENERATED - AGENCY MONITORING FEE - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50010006",
								crAccountHead = "20050031";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Agency Monitoring Fee", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Agency Monitoring Fee Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println(
						"Already Agency Monitoring Fee approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Agency Monitoring Fee", e);
			e.printStackTrace();
		}
	}

	private void getOvertimeCharges(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		
		try {

			String approveDate = "", userId = "M001";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			int countOvertime = 0;

			String overtimeCostCheck = " select count(*) as count from estimates_dtl where costtype = 'Overtime' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE =? and journal_no is not null and journal_no !='' ";

			Integer overtimeCostDuplicateCount = jdbcTemplate.queryForObject(overtimeCostCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String overtimeCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050002' and journal_narration ilike '%overtime%' and journal_no ilike '%JVPR%' ";

			Integer overtimeJournalDuplicateCount = jdbcTemplate.queryForObject(overtimeCostCheckJournal, new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String overTimeCost = "";

			countOvertime = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_OVERTIME_CHARGES_COUNT, Integer.class, bean.getPortCode().trim());

			if (countOvertime > 0) {
				
				overTimeCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_OVERTIME_CHARGES,
						new Object[] {bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, String.class);

			}

			if (overTimeCost != null && !overTimeCost.equalsIgnoreCase("")) {
				bean.setOverTimeCost(Double.parseDouble(overTimeCost));
			} else {
				bean.setOverTimeCost(Double.parseDouble("0"));
			}

			if (overtimeCostDuplicateCount == 0 && !jointlyNonGFS && overtimeJournalDuplicateCount == 0) {

				if (bean.getOverTimeCost() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype = 'Overtime' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Overtime");
						estimatesDtlBean.setBcAmount(bean.getOverTimeCost());

						String remarks = "SYSTEM GENERATED - NET OVERTIME COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Overtime", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });
						
						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
								estimatesDtlBean.getPolSeq(), "Overtime", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Overtime Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("Overtime");
						estimatesDtlBean.setBcAmount(bean.getOverTimeCost());
						String remarks = "SYSTEM GENERATED - NET OVERTIME COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Overtime", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });
						
						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
								estimatesDtlBean.getPolSeq(), "Overtime", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Overtime Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println(
						"Already Overtime Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Overtime", e);
			e.printStackTrace();
		}
		
	}

	private void getAuditCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {

		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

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

			if (auditCostDuplicateCount == 0 && !jointlyNonGFS && auditJournalDuplicateCount == 0 && auditApplicablePortList.contains(bean.getPortCode().trim())) {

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

						String remarks = "SYSTEM GENERATED - NET AUDIT COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080002",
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
						String remarks = "SYSTEM GENERATED - NET AUDIT COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080002",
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
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Audit Fee", e);
			e.printStackTrace();
		}
	}

	private void getIpaStevedoreCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING
			// (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			int countIPA = 0;

			String ipStevedoreCostCheck = " select count(*) as count from estimates_dtl where costtype = 'IPA STEVEDORING Cost' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE =? and journal_no is not null and journal_no !='' ";

			Integer ipStevedoreCostDuplicateCount = jdbcTemplate.queryForObject(ipStevedoreCostCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String ipStevedoreCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050026' and journal_no ilike '%JVPR%' ";

			Integer ipaStevedoreJournalDuplicateCount = jdbcTemplate.queryForObject(ipStevedoreCostCheckJournal,
					new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String ipaStevedoreCost = "";

			countIPA = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORE_COUNT, Integer.class, bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim());

			if (countIPA > 0) {

				ipaStevedoreCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORING_NEW,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() }, String.class);

			}

			if (ipaStevedoreCost != null && !ipaStevedoreCost.equalsIgnoreCase("")) {
				bean.setIpaStevedoreCost(Double.parseDouble(ipaStevedoreCost));
			} else {
				bean.setIpaStevedoreCost(Double.parseDouble("0"));
			}

			if (ipStevedoreCostDuplicateCount == 0 && !jointlyNonGFS && ipaStevedoreJournalDuplicateCount == 0) {

				if (bean.getIpaStevedoreCost() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype = 'IPA STEVEDORING Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("IPA STEVEDORING Cost");
						estimatesDtlBean.setBcAmount(bean.getIpaStevedoreCost());

						String remarks = "SYSTEM GENERATED - NET IPA STEVEDORING COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50130013",
								crAccountHead = "20050026";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "IPA STEVEDORING Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate IPA STEVEDORING Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("IPA STEVEDORING");
						estimatesDtlBean.setBcAmount(bean.getIpaStevedoreCost());
						String remarks = "SYSTEM GENERATED - NET IPA STEVEDORING COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50130013",
								crAccountHead = "20050026";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "IPA STEVEDORING", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate IPA STEVEDORING Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println(
						"Already IPA STEVEDORING Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "IPA STEVEDORING", e);
			e.printStackTrace();
		}
	}

	private void getITTCharges(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";

			String ittChargesCheck = " select count(*) as count from estimates_dtl where costtype = 'ITT CHARGES' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

			Integer ittChargesDuplicateCount = jdbcTemplate.queryForObject(ittChargesCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String ittChargesCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050032' and journal_no ilike '%JVPR%' ";

			Integer ittChargesJournalDuplicateCount = jdbcTemplate.queryForObject(ittChargesCheckJournal,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String ittChargesBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'ITT CHARGES' ";

			Integer ittChargesBreakUpDuplicateCount = jdbcTemplate.queryForObject(ittChargesBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String ittCharges = "";

			if (bean.getPortCode().equalsIgnoreCase("SAGT") || bean.getPortCode().equalsIgnoreCase("CICT") || bean.getPortCode().equalsIgnoreCase("AEJE1")
					|| bean.getPortCode().equalsIgnoreCase("AEJE2") || bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("IMICT")) {

				ittCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_TOTAL_COUNT,
						new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() }, String.class);

			}

			if (ittCharges != null && !ittCharges.equalsIgnoreCase("")) {
				bean.setIttCharges(Double.parseDouble(ittCharges));
			} else {
				bean.setIttCharges(Double.parseDouble("0"));
			}

			if (ittChargesDuplicateCount == 0 && ittChargesBreakUpDuplicateCount == 0 && !jointlyNonGFS && ittChargesJournalDuplicateCount == 0) {

				if (bean.getIttCharges() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='ITT CHARGES' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("ITT CHARGES");
						estimatesDtlBean.setBcAmount(bean.getIttCharges());

						String remarks = "SYSTEM GENERATED - NET ITT CHARGES FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080007",
								crAccountHead = "20050032";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "ITT CHARGES", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
								new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(), "ITT CHARGES", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate ITT CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("ITT CHARGES");
						estimatesDtlBean.setBcAmount(bean.getIttCharges());
						String remarks = "SYSTEM GENERATED - NET ITT CHARGES FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080007",
								crAccountHead = "20050032";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "ITT CHARGES", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
								new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(), "ITT CHARGES", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate ITT CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println("Already ITT CHARGES approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "ITT CHARGES", e);
			e.printStackTrace();
		}
	}

	private void getLashingUnlashingCharges(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";

			String lashingUnlashingChargesCheck = " select count(*) as count from estimates_dtl where costtype = 'LASHING/UNLASHING' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

			Integer lashingUnlashingChargesDuplicateCount = jdbcTemplate.queryForObject(lashingUnlashingChargesCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String lashingUnlashingChargesCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050002' and journal_narration ilike '%lashing/unlashing%' and journal_no ilike '%JVPR%' ";

			Integer lashingUnlashingChargesJournalDuplicateCount = jdbcTemplate.queryForObject(lashingUnlashingChargesCheckJournal,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String lashingUnlashingChargesBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'LASHING/UNLASHING' ";

			Integer lashingUnlashingChargesBreakUpDuplicateCount = jdbcTemplate.queryForObject(lashingUnlashingChargesBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String lashingUnlashingCharges = "";
			
			List<String> turkeyPortList = new ArrayList<>();

			turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST, String.class);

			if (turkeyPortList.contains(bean.getPortCode().trim())) {

				lashingUnlashingCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_CONTAINER_COUNT_FOR_SAPH,
						new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim() }, String.class);

			}

			if (lashingUnlashingCharges != null && !lashingUnlashingCharges.equalsIgnoreCase("")) {
				bean.setLashingUnlashingCharges(Double.parseDouble(lashingUnlashingCharges));
			} else {
				bean.setLashingUnlashingCharges(Double.parseDouble("0"));
			}

			if (lashingUnlashingChargesDuplicateCount == 0 && lashingUnlashingChargesBreakUpDuplicateCount == 0 && !jointlyNonGFS && lashingUnlashingChargesJournalDuplicateCount == 0) {

				if (bean.getLashingUnlashingCharges() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='LASHING/UNLASHING' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("LASHING/UNLASHING");
						estimatesDtlBean.setBcAmount(bean.getLashingUnlashingCharges());

						String remarks = "SYSTEM GENERATED - NET LASHING/UNLASHING FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080005",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "LASHING/UNLASHING", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"LASHING/UNLASHING", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate LASHING/UNLASHING CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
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

						estimatesDtlBean.setCostType("LASHING/UNLASHING");
						estimatesDtlBean.setBcAmount(bean.getLashingUnlashingCharges());
						String remarks = "SYSTEM GENERATED - NET LASHING/UNLASHING FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080005",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "LASHING/UNLASHING", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"LASHING/UNLASHING", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate LASHING/UNLASHING CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
								+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println("Already LASHING/UNLASHING CHARGES approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:"
						+ bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "LASHING/UNLASHING", e);
			e.printStackTrace();
		}
	}

	private void getDardanellesCharges(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";

			String dardanellesChargesCheck = " select count(*) as count from estimates_dtl where costtype = 'DARDANELLES' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

			Integer dardanellesChargesDuplicateCount = jdbcTemplate.queryForObject(dardanellesChargesCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String dardanellesChargesCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050002' and journal_narration ilike '%dardanelles%' and journal_no ilike '%JVPR%' ";

			Integer dardanellesChargesJournalDuplicateCount = jdbcTemplate.queryForObject(dardanellesChargesCheckJournal,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String dardanellesChargesBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'DARDANELLES' ";

			Integer dardanellesChargesBreakUpDuplicateCount = jdbcTemplate.queryForObject(dardanellesChargesBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String dardanellesCharges = "";

			List<String> turkeyPortList = new ArrayList<>();

			turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST, String.class);

			if (turkeyPortList.contains(bean.getPortCode().trim())) {

				String arr[] = bean.getVoyageName().split("-");
				String vesselCode = arr[0];

				dardanellesCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_DARDANELLES_AMOUNT,
						new Object[] { vesselCode.trim(), bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, String.class);

			}

			if (dardanellesCharges != null && !dardanellesCharges.equalsIgnoreCase("")) {
				bean.setDardanellesCharges(Double.parseDouble(dardanellesCharges));
			} else {
				bean.setDardanellesCharges(Double.parseDouble("0"));
			}

			if (dardanellesChargesDuplicateCount == 0 && dardanellesChargesBreakUpDuplicateCount == 0 && !jointlyNonGFS && dardanellesChargesJournalDuplicateCount == 0) {

				if (bean.getDardanellesCharges() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='DARDANELLES' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("DARDANELLES");
						estimatesDtlBean.setBcAmount(bean.getDardanellesCharges());

						String remarks = "SYSTEM GENERATED - NET DARDANELLES FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50110016",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "DARDANELLES", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"DARDANELLES", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate DARDANELLES CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("DARDANELLES");
						estimatesDtlBean.setBcAmount(bean.getDardanellesCharges());
						String remarks = "SYSTEM GENERATED - NET DARDANELLES FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50110016",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "DARDANELLES", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"DARDANELLES", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate DARDANELLES CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println(
						"Already DARDANELLES CHARGES approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "DARDANELLES", e);
			e.printStackTrace();
		}
	}

	private void getPortChangeCharges(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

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

			if (portChangeChargesDuplicateCount == 0 && portChangeChargesBreakUpDuplicateCount == 0 && !jointlyNonGFS && portChangeChargesJournalDuplicateCount == 0) {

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

						String remarks = "SYSTEM GENERATED - NET PORT CHANGE CHARGE FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080002",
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
						String remarks = "SYSTEM GENERATED - NET PORT CHANGE CHARGE FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080002",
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

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "PORT CHANGE CHARGE", e);
			e.printStackTrace();
		}
	}

	private void getSuezCanalTransitCharges(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";

			String suezCanalTransitChargesCheck = " select count(*) as count from estimates_dtl where costtype = 'SUEZ CANAL TRANSIT CHARGES' and VOYAGE_CODE = ? and port = ? "
					+ " and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' ";

			Integer suezCanalTransitChargesDuplicateCount = jdbcTemplate.queryForObject(suezCanalTransitChargesCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String suezCanalTransitChargesCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050033' and journal_no ilike '%JVPR%' ";

			Integer suezCanalTransitChargesJournalDuplicateCount = jdbcTemplate.queryForObject(suezCanalTransitChargesCheckJournal,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String suezCanalTransitChargesBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'SUEZ CANAL TRANSIT CHARGES' ";

			Integer suezCanalTransitChargesBreakUpDuplicateCount = jdbcTemplate.queryForObject(suezCanalTransitChargesBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String suezCanalTransitCharges = "";

			if (bean.getPortCode().equalsIgnoreCase("EGSUZ")) {

				int suezCanalTransitChargesDepartureCount = 0;

				suezCanalTransitChargesDepartureCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES_DEPARTURE_COUNT, Integer.class,
						bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim());

				if (suezCanalTransitChargesDepartureCount > 0) {

					suezCanalTransitCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, String.class);

				}

			}

			if (suezCanalTransitCharges != null && !suezCanalTransitCharges.equalsIgnoreCase("")) {
				bean.setSuezCanalTransitCharges(Double.parseDouble(suezCanalTransitCharges));
			} else {
				bean.setSuezCanalTransitCharges(Double.parseDouble("0"));
			}

			if (suezCanalTransitChargesDuplicateCount == 0 && suezCanalTransitChargesBreakUpDuplicateCount == 0 && !jointlyNonGFS && suezCanalTransitChargesJournalDuplicateCount == 0) {

				if (bean.getSuezCanalTransitCharges() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='SUEZ CANAL TRANSIT CHARGES' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("SUEZ CANAL TRANSIT CHARGES");
						estimatesDtlBean.setBcAmount(bean.getSuezCanalTransitCharges());

						String remarks = "SYSTEM GENERATED - NET SUEZ CANAL TRANSIT CHARGES FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50110015",
								crAccountHead = "20050033";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "SUEZ CANAL TRANSIT CHARGES", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead,
										bean.getVoyageName(), estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"SUEZ CANAL TRANSIT CHARGES", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate SUEZ CANAL TRANSIT CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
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

						estimatesDtlBean.setCostType("SUEZ CANAL TRANSIT CHARGES");
						estimatesDtlBean.setBcAmount(bean.getSuezCanalTransitCharges());
						String remarks = "SYSTEM GENERATED - NET SUEZ CANAL TRANSIT CHARGES FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50110015",
								crAccountHead = "20050033";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "SUEZ CANAL TRANSIT CHARGES", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead,
										estimatesObj.getVoyageId(), estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"SUEZ CANAL TRANSIT CHARGES", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate SUEZ CANAL TRANSIT CHARGES Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
								+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println("Already SUEZ CANAL TRANSIT CHARGES approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:"
						+ bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "SUEZ CANAL TRANSIT CHARGES", e);
			e.printStackTrace();
		}
	}

	private void getCharterHireCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String setDateStyleQuery = "set Datestyle to DMY";
			jdbcTemplate.execute(setDateStyleQuery);

			String charterHireCostCheck = " select count(*) as count from estimates_dtl where costtype ='Charter Hire Cost' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer charterHireDuplicateCount = jdbcTemplate.queryForObject(charterHireCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String charterHireCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10070004' and journal_narration ilike '%charter hire cost%' and journal_no ilike '%JVPR%' ";

			Integer charterHireJournalDuplicateCount = jdbcTemplate.queryForObject(charterHireCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String chCost = "";
			int chCount = 0;
//			chCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_CHARTER_HIRE_COST, new Object[] { bean.getVoyageName(), bean.getVoyageName() }, String.class);
			
			chCount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_CHARTER_HIRE_COST_WITH_OFF_HIRE_DEDUCTION_COUNT,
					new Object[] { bean.getVoyageName().trim(), bean.getVoyageName().trim(), bean.getVoyageName().trim(), bean.getVoyageName().trim() }, Integer.class);
			if (chCount > 0) {
				chCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_CHARTER_HIRE_COST_WITH_OFF_HIRE_DEDUCTION,
						new Object[] { bean.getVoyageName().trim(), bean.getVoyageName().trim(), bean.getVoyageName().trim(), bean.getVoyageName().trim() }, String.class);
			}
			
			if (chCost != null && !chCost.equalsIgnoreCase("")) {
				bean.setCharterHireCost(Double.parseDouble(chCost));
			} else {
				bean.setCharterHireCost(Double.parseDouble("0"));
			}

			if (charterHireDuplicateCount == 0 && !jointlyNonGFS && charterHireJournalDuplicateCount == 0) {

				if (bean.getCharterHireCost() > 0) {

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
						estimatesObj.setPortCode(bean.getPortCode());
						estimatesObj.setPortSeq("0");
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

						String deleteExisting = "delete from estimates_dtl where costtype ='Charter Hire Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						String bk = bean.getVoyageName();
						String temp[] = bk.split("-");

						System.out.println(temp[0]);

						estimatesDtlBean.setCostType("Charter Hire Cost");
						estimatesDtlBean.setBcAmount(bean.getCharterHireCost());

						String remarks = "SYSTEM GENERATED - NET CHARTER HIRE COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50000001",
								crAccountHead = "10070004", drSubAcctCode = null, crSubAcctCode = temp[0];

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Charter Hire Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null, null });

						ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
						System.out.println("Estimate Charter Hire Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						String bk = bean.getVoyageName();
						String temp[] = bk.split("-");

						System.out.println(temp[0]);

						estimatesDtlBean.setCostType("Charter Hire Cost");
						estimatesDtlBean.setBcAmount(bean.getCharterHireCost());
						String remarks = "SYSTEM GENERATED - NET CHARTER HIRE COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50000001",
								crAccountHead = "10070004", drSubAcctCode = null, crSubAcctCode = temp[0];

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Charter Hire Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

						ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
						System.out.println("Estimate Charter Hire Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println(
						"Already Charter Hire Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Charter Hire Cost", e);
			e.printStackTrace();
		}
	}

	private void getBunkerFocost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String bunkerFoCostCheck = " select count(*) as count from estimates_dtl where costtype ='Bunker FO Cost' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer bunkerFoDuplicateCount = jdbcTemplate.queryForObject(bunkerFoCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String bunkerFoCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050001' and journal_no ilike '%JVPR%' ";

			Integer bunkerFoJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerFoCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (bunkerFoDuplicateCount == 0 && !jointlyNonGFS && bunkerFoJournalDuplicateCount == 0) {

				String bunkerFoCost = "";

				String bunkerFoCountCheck = " select count(*) from voyage_details where voyage = ? and null_or_empty(fo_bunker_consumption_cost)=false ";

				Integer bunkerFoCount = jdbcTemplate.queryForObject(bunkerFoCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (bunkerFoCount > 0) {

					bunkerFoCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BUNKER_FO_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (bunkerFoCost != null && !bunkerFoCost.equalsIgnoreCase("")) {
						bean.setFuelOilCost(Double.parseDouble(bunkerFoCost));
					} else {
						bean.setFuelOilCost(Double.parseDouble("0"));
					}

					if (bean.getFuelOilCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker FO Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker FO Cost");
							estimatesDtlBean.setBcAmount(bean.getFuelOilCost());

							String remarks = "SYSTEM GENERATED - NET BUNKER FO COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50020001",
									crAccountHead = "10050001", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker FO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker FO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());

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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker FO Cost");
							estimatesDtlBean.setBcAmount(bean.getFuelOilCost());
							String remarks = "SYSTEM GENERATED - NET BUNKER FO COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50020001",
									crAccountHead = "10050001", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker FO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker FO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("Bunker FO Cost is 0");
					}

				} else {
					System.out.println("Bunker FO Cost Details Not Available");
				}

			} else {
				System.out
						.println("Already Bunker FO Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker FO Cost", e);
			e.printStackTrace();
		}
	}

	private void getBunkerGocost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String bunkerGoCostCheck = " select count(*) as count from estimates_dtl where costtype ='Bunker GO Cost' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer bunkerGoDuplicateCount = jdbcTemplate.queryForObject(bunkerGoCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String bunkerGoCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050002' and journal_no ilike '%JVPR%' ";

			Integer bunkerGoJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerGoCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (bunkerGoDuplicateCount == 0 && !jointlyNonGFS && bunkerGoJournalDuplicateCount == 0) {

				String bunkerGoCountCheck = " select count(*) from voyage_details where voyage = ? and null_or_empty(go_bunker_consumption_cost)=false ";

				Integer bunkerGoCount = jdbcTemplate.queryForObject(bunkerGoCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (bunkerGoCount > 0) {

					String bunkerGoCost = "";

					bunkerGoCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BUNKER_GO_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (bunkerGoCost != null && !bunkerGoCost.equalsIgnoreCase("")) {
						bean.setGasOilCost(Double.parseDouble(bunkerGoCost));
					} else {
						bean.setGasOilCost(Double.parseDouble("0"));
					}

					if (bean.getGasOilCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker GO Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker GO Cost");
							estimatesDtlBean.setBcAmount(bean.getGasOilCost());

							String remarks = "SYSTEM GENERATED - NET BUNKER GO COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50020002",
									crAccountHead = "10050002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker GO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker GO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());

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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker GO Cost");
							estimatesDtlBean.setBcAmount(bean.getGasOilCost());
							String remarks = "SYSTEM GENERATED - NET BUNKER GO COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50020002",
									crAccountHead = "10050002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker GO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker GO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("Bunker GO Cost is 0");
					}

				} else {
					System.out.println("Bunker GO Cost Details Not Available");
				}

			} else {
				System.out
						.println("Already Bunker GO Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker GO Cost", e);
			e.printStackTrace();
		}
	}

	private void getBunkerVLSFOcost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String bunkerVLSFOCostCheck = " select count(*) as count from estimates_dtl where costtype ='Bunker VLSFO Cost' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer bunkerVLSFODuplicateCount = jdbcTemplate.queryForObject(bunkerVLSFOCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String bunkerVLSFOCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050006' and journal_no ilike '%JVPR%' ";

			Integer bunkerVLSFOJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerVLSFOCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (bunkerVLSFODuplicateCount == 0 && !jointlyNonGFS && bunkerVLSFOJournalDuplicateCount == 0) {

				String bunkerVLSFOCountCheck = " select count(*) from voyage_details where voyage = ? and null_or_empty(fovls_bunker_consumption_cost)=false ";

				Integer bunkerVLSFOCount = jdbcTemplate.queryForObject(bunkerVLSFOCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (bunkerVLSFOCount > 0) {

					String bunkerVLSFOCost = "";

					bunkerVLSFOCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BUNKER_VLSFO_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (bunkerVLSFOCost != null && !bunkerVLSFOCost.equalsIgnoreCase("")) {
						bean.setVlsfoCost(Double.parseDouble(bunkerVLSFOCost));
					} else {
						bean.setVlsfoCost(Double.parseDouble("0"));
					}

					if (bean.getVlsfoCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker VLSFO Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker VLSFO Cost");
							estimatesDtlBean.setBcAmount(bean.getVlsfoCost());

							String remarks = "SYSTEM GENERATED - NET BUNKER VLSFO COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50020001",
									crAccountHead = "10050006", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker VLSFO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker VLSFO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker VLSFO Cost");
							estimatesDtlBean.setBcAmount(bean.getVlsfoCost());
							String remarks = "SYSTEM GENERATED - NET BUNKER VLSFO COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50020001",
									crAccountHead = "10050006", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker VLSFO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker VLSFO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("Bunker VLSFO Cost is 0");
					}

				} else {
					System.out.println("Bunker VLSFO Cost Details Not Available");
				}

			} else {
				System.out.println(
						"Already Bunker VLSFO Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker VLSFO Cost", e);
			e.printStackTrace();
		}
	}

	private void getBunkerLSMGOcost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String bunkerLSMGOCostCheck = " select count(*) as count from estimates_dtl where costtype ='Bunker LSMGO Cost' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer bunkerLSMGODuplicateCount = jdbcTemplate.queryForObject(bunkerLSMGOCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String bunkerLSMGOCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '10050007' and journal_no ilike '%JVPR%' ";

			Integer bunkerLSMGOJournalDuplicateCount = jdbcTemplate.queryForObject(bunkerLSMGOCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (bunkerLSMGODuplicateCount == 0 && !jointlyNonGFS && bunkerLSMGOJournalDuplicateCount == 0) {

				String bunkerLSMGOCountCheck = " select count(*) from voyage_details where voyage = ? and null_or_empty(gols_bunker_consumption_cost)=false ";

				Integer bunkerLSMGOCount = jdbcTemplate.queryForObject(bunkerLSMGOCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (bunkerLSMGOCount > 0) {

					String bunkerLSMGOCost = "";
					bunkerLSMGOCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_BUNKER_LSMGO_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (bunkerLSMGOCost != null && !bunkerLSMGOCost.equalsIgnoreCase("")) {
						bean.setLsmgoCost(Double.parseDouble(bunkerLSMGOCost));
					} else {
						bean.setLsmgoCost(Double.parseDouble("0"));
					}

					if (bean.getLsmgoCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Bunker LSMGO Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker LSMGO Cost");
							estimatesDtlBean.setBcAmount(bean.getLsmgoCost());

							String remarks = "SYSTEM GENERATED - NET BUNKER LSMGO COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50020002",
									crAccountHead = "10050007", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker LSMGO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker LSMGO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							estimatesDtlBean.setCostType("Bunker LSMGO Cost");
							estimatesDtlBean.setBcAmount(bean.getLsmgoCost());
							String remarks = "SYSTEM GENERATED - NET BUNKER LSMGO COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50020002",
									crAccountHead = "10050007", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Bunker LSMGO Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Bunker LSMGO Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("Bunker LSMGO Cost is 0");
					}

				} else {
					System.out.println("Bunker LSMGO Cost Details Not Available");
				}

			} else {
				System.out.println(
						"Already Bunker LSMGO Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker LSMGO Cost", e);
			e.printStackTrace();
		}
	}

	private void getTallyCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";

			String tallyCostCheck = " select count(*) as count from estimates_dtl where costtype ='Tally' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

			Integer tallyDuplicateCount = jdbcTemplate.queryForObject(tallyCostCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String tallyCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050002' and journal_narration ilike '%tally%' and journal_no ilike '%JVPR%' ";

			Integer tallyJournalDuplicateCount = jdbcTemplate.queryForObject(tallyCostCheckJournal,
					new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String tallyCostBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'Tally' ";

			Integer tallyCostBreakUpDuplicateCount = jdbcTemplate.queryForObject(tallyCostBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String tallyCost = "";
			tallyCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.TALLY_NEW, new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() },
					String.class);

			if (tallyCost != null && !tallyCost.equalsIgnoreCase("")) {
				bean.setTallyCost(Double.parseDouble(tallyCost));
			} else {
				bean.setTallyCost(Double.parseDouble("0"));
			}

			if (tallyDuplicateCount == 0 && tallyCostBreakUpDuplicateCount == 0 && !jointlyNonGFS && tallyJournalDuplicateCount == 0) {

				if (bean.getTallyCost() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='Tally' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Tally");
						estimatesDtlBean.setBcAmount(bean.getTallyCost());

						String remarks = "SYSTEM GENERATED - NET TALLY COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Tally", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
								new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(), "Tally", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Tally Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("Tally");
						estimatesDtlBean.setBcAmount(bean.getTallyCost());
						String remarks = "SYSTEM GENERATED - NET TALLY COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Tally", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
								new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(), "Tally", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Tally Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println("Already Tally Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Tally", e);
			e.printStackTrace();
		}
	}

	private void getAgencyCrcCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";

			String agencyCRCCostCheck = " select count(*) as count from estimates_dtl where costtype ='Agency Crc' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

			Integer agencyCRCDuplicateCount = jdbcTemplate.queryForObject(agencyCRCCostCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String agencyCRCCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050002' and journal_narration ilike '%agency crc%' and journal_no ilike '%JVPR%' ";

			Integer agencyCRCJournalDuplicateCount = jdbcTemplate.queryForObject(agencyCRCCostCheckJournal,
					new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String agencyCRCCostBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'Agency Crc' ";

			Integer agencyCRCCostBreakUpDuplicateCount = jdbcTemplate.queryForObject(agencyCRCCostBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String agencyCRCCost = "";
			agencyCRCCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.AGENYC_CRC_NEW, new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() },
					String.class);

			if (agencyCRCCost != null && !agencyCRCCost.equalsIgnoreCase("")) {
				bean.setAgencyCrc(Double.parseDouble(agencyCRCCost));
			} else {
				bean.setAgencyCrc(Double.parseDouble("0"));
			}

			if (agencyCRCDuplicateCount == 0 && agencyCRCCostBreakUpDuplicateCount == 0 && !jointlyNonGFS && agencyCRCJournalDuplicateCount == 0) {

				if (bean.getAgencyCrc() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='Agency Crc' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Agency Crc");
						estimatesDtlBean.setBcAmount(bean.getAgencyCrc());

						String remarks = "SYSTEM GENERATED - NET AGENCY CRC COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Agency Crc", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"Agency Crc", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Agency Crc Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("Agency Crc");
						estimatesDtlBean.setBcAmount(bean.getAgencyCrc());
						String remarks = "SYSTEM GENERATED - NET AGENCY CRC COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Agency Crc", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq(),
								"Agency Crc", estimatesDtlBean.getBcAmount(), userId });

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Agency Crc Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out
						.println("Already Agency CRC Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Agency Crc", e);
			e.printStackTrace();
		}
	}

	private void getLashingCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String userId = "M001";
			DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();

			String lashingCostCheck = " select count(*) as count from estimates_dtl where costtype ='Lashing' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

			Integer lashingDuplicateCount = jdbcTemplate.queryForObject(lashingCostCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);
			
			String lashingCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and port = ? and port_sequence = ? and journal_account_head = '20050002' and journal_narration ilike '%lashing%' and journal_no ilike '%JVPR%' ";

			Integer lashingJournalDuplicateCount = jdbcTemplate.queryForObject(lashingCostCheckJournal,
					new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

			String lashingCostBreakUpCheck = " select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence = ? and charge_type = 'Lashing' ";

			Integer lashingCostBreakUpDuplicateCount = jdbcTemplate.queryForObject(lashingCostBreakUpCheck,
					new Object[] { bean.getVoyageName(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			String lashingCost = "";
			lashingCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.LASHING_GALEX_CIX_NEW_ONE,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), bean.getPortseq().trim() }, String.class);

			if (lashingCost != null && !lashingCost.equalsIgnoreCase("")) {
				bean.setLashingCost(Double.parseDouble(lashingCost));
			} else {
				bean.setLashingCost(Double.parseDouble("0"));
			}

			if (lashingDuplicateCount == 0 && lashingCostBreakUpDuplicateCount == 0 && !jointlyNonGFS && lashingJournalDuplicateCount == 0) {

				if (bean.getLashingCost() > 0) {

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

						String deleteExisting = "delete from estimates_dtl where costtype ='Lashing' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting, new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

						estimatesDtlBean.setCostType("Lashing");
						estimatesDtlBean.setBcAmount(bean.getLashingCost());

						String remarks = "SYSTEM GENERATED - NET LASHING COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Lashing", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						if (bean.getPortCode().equalsIgnoreCase("PSA")) {

							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.LASHING_GALEX_CIX_LOAD,
									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Lashing", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });

							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.LASHING_GALEX_CIX_DISCHARGE,
									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "UnLashing", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });

						} else {

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Lashing", estimatesDtlBean.getBcAmount(), userId });

						}

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Lashing Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

						estimatesDtlBean.setCostType("Lashing");
						estimatesDtlBean.setBcAmount(bean.getLashingCost());
						String remarks = "SYSTEM GENERATED - NET LASHING COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50080002",
								crAccountHead = "20050002";

						estimatesDtlBean.setOtherRemarks(remarks);
						estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean.setPolSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Lashing", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
										estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
										estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

						if (bean.getPortCode().equalsIgnoreCase("PSA")) {

							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.LASHING_GALEX_CIX_LOAD,
									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Lashing", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });

							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(EstimatesQueryUtil.LASHING_GALEX_CIX_DISCHARGE,
									new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(), estimatesDtlBean.getPolSeq() },
									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "UnLashing", resultBean.getDisbursementAccountingDetailBean().getBcAmountOpr(), userId });

						} else {

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { estimatesObj.getVoyageId(), bean.getPortCode(),
									estimatesDtlBean.getPolSeq(), "Lashing", estimatesDtlBean.getBcAmount(), userId });

						}

						ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
						System.out.println("Estimate Lashing Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}

				}

			} else {
				System.out.println("Already Lashing Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Lashing", e);
			e.printStackTrace();
		}
	}

	private void getTerminalStevedoreCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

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

			if (terminalDuplicateCount == 0 && terminalCostBreakUpDuplicateCount == 0 && !jointlyNonGFS && terminalJournalDuplicateCount == 0) {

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

						String remarks = "SYSTEM GENERATED - NET TERMINAL STEVEDORE COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50130013",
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
						String remarks = "SYSTEM GENERATED - NET TERMINAL STEVEDORE COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50130013",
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
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Terminal Stevedore", e);
			e.printStackTrace();
		}
	}

	private void getAwrpCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String awrpCostCheck = " select count(*) as count from estimates_dtl where costtype ='AWRP' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer awrpDuplicateCount = jdbcTemplate.queryForObject(awrpCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String awrpCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '20050029' and journal_narration ilike '%awrp%' ";

			Integer awrpJournalDuplicateCount = jdbcTemplate.queryForObject(awrpCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (awrpDuplicateCount == 0 && !jointlyNonGFS && awrpJournalDuplicateCount == 0) {

				String awrpCost = "";

				String awrpCountCheck = " select count(*) from voyage_details where voyage = ? and awrp is not null ";

				Integer awrpCount = jdbcTemplate.queryForObject(awrpCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (awrpCount > 0) {

					awrpCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AWRP_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (awrpCost != null && !awrpCost.equalsIgnoreCase("")) {
						bean.setAwrpCost(Double.parseDouble(awrpCost));
					} else {
						bean.setAwrpCost(Double.parseDouble("0"));
					}

					if (bean.getAwrpCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='AWRP' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("AWRP");
							estimatesDtlBean.setBcAmount(bean.getAwrpCost());

							String remarks = "SYSTEM GENERATED - NET AWRP COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AWRP", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate AWRP Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("AWRP");
							estimatesDtlBean.setBcAmount(bean.getAwrpCost());
							String remarks = "SYSTEM GENERATED - NET AWRP COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AWRP", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate AWRP Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("AWRP Cost is 0");
					}

				} else {
					System.out.println("AWRP Details Not Available");
				}

			} else {
				System.out.println("Already AWRP approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void getEwriCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String ewriCostCheck = " select count(*) as count from estimates_dtl where costtype ='EWRI' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer ewriDuplicateCount = jdbcTemplate.queryForObject(ewriCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String ewriCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '20050029' and journal_narration ilike '%ewri%' ";

			Integer ewriJournalDuplicateCount = jdbcTemplate.queryForObject(ewriCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (ewriDuplicateCount == 0 && !jointlyNonGFS && ewriJournalDuplicateCount == 0) {

				String ewriCost = "";

				String ewriCountCheck = " select count(*) from voyage_details where voyage = ? and ewri is not null ";

				Integer ewriCount = jdbcTemplate.queryForObject(ewriCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (ewriCount > 0) {

					ewriCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_EWRI_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (ewriCost != null && !ewriCost.equalsIgnoreCase("")) {
						bean.setEwriCost(Double.parseDouble(ewriCost));
					} else {
						bean.setEwriCost(Double.parseDouble("0"));
					}

					if (bean.getEwriCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='EWRI' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("EWRI");
							estimatesDtlBean.setBcAmount(bean.getEwriCost());

							String remarks = "SYSTEM GENERATED - NET EWRI COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "EWRI", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate EWRI Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("EWRI");
							estimatesDtlBean.setBcAmount(bean.getEwriCost());
							String remarks = "SYSTEM GENERATED - NET EWRI COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "EWRI", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate EWRI Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("EWRI Cost is 0");
					}

				} else {
					System.out.println("EWRI Cost Details Not Available");
				}

			} else {
				System.out.println("Already EWRI Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void getMiscCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String miscCostCheck = " select count(*) as count from estimates_dtl where costtype ='Misc Cost' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer miscDuplicateCount = jdbcTemplate.queryForObject(miscCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String miscCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '20050013' and journal_no ilike '%JVPR%' ";

			Integer miscJournalDuplicateCount = jdbcTemplate.queryForObject(miscCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (miscDuplicateCount == 0 && !jointlyNonGFS && miscJournalDuplicateCount == 0) {

				String miscCost = "";

				String miscCountCheck = " select count(*) from voyage_details where voyage = ? and misc_cost is not null ";

				Integer miscCount = jdbcTemplate.queryForObject(miscCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (miscCount > 0) {

					miscCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (miscCost != null && !miscCost.equalsIgnoreCase("")) {
						bean.setMiscCost(Double.parseDouble(miscCost));
					} else {
						bean.setMiscCost(Double.parseDouble("0"));
					}

					if (bean.getMiscCost() > 0) {

						String miscCostAlreadyCheck = " select count(*) as count from estimates_dtl where costtype = 'Misc Cost' and VOYAGE_CODE = ? and null_or_empty(journal_no) = true and null_or_empty(is_approved) = true and null_or_empty(approved_amount::varchar) = true ";

						Integer miscAlreadyDuplicateCount = jdbcTemplate.queryForObject(miscCostAlreadyCheck, new Object[] { bean.getVoyageName() }, Integer.class);

						if (miscAlreadyDuplicateCount == 0) {

							String deleteExisting = " delete from estimates_dtl where costtype = 'Misc Cost' and VOYAGE_CODE = ? and null_or_empty(journal_no) = true and null_or_empty(is_approved) = true and null_or_empty(approved_amount::varchar) = true ";

							jdbcTemplate.update(deleteExisting, new Object[] { bean.getVoyageName() });

						}

						String deleteExistingChargesZero = " delete from estimates_dtl where costtype = 'Misc Cost' and VOYAGE_CODE = ? and charges = 0 and null_or_empty(journal_no) = true ";

						jdbcTemplate.update(deleteExistingChargesZero, new Object[] { bean.getVoyageName() });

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Misc Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Misc Cost");
							estimatesDtlBean.setBcAmount(bean.getMiscCost());

							String remarks = "SYSTEM GENERATED - NET MISC COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50090006",
									crAccountHead = "20050013";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Misc Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Misc Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("Misc Cost");
							estimatesDtlBean.setBcAmount(bean.getMiscCost());
							String remarks = "SYSTEM GENERATED - NET MISC COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50090006",
									crAccountHead = "20050013";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Misc Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate Misc Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("Misc Cost is 0");
					}

				} else {
					System.out.println("Misc Cost Details Not Available");
				}

			} else {
				System.out.println("Already Misc Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			e.printStackTrace();
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Misc Cost", e);
		}
	}

	private void getChaterHireOffHireCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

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

				if (charterOffHireDuplicateCount == 0 && !jointlyNonGFS && charterOffHireJournalDuplicateCount == 0) {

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
									+ estimatesObj.getOFFHIRE_fromdate() + " to " + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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

							estimatesDtlBean.setCostType("Charter Hire - Off Hire Cost");
							estimatesDtlBean.setBcAmount(bean.getOffhiredeductions());
							String remarks = "SYSTEM GENERATED - Charter hire expense during Vessel " + bean.getVoyageName() + " off hired for the period from "
									+ estimatesObj.getOFFHIRE_fromdate() + " to " + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Charter Hire - Off Hire Cost", e);
		}
	}

	/*private void getBunkerLowSulphurFuelOil(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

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

				if (LowSulphurFuelOilcheckDuplicateCount == 0 && !jointlyNonGFS && bunkerVLSFOOffJournalDuplicateCount == 0) {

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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Fuel Oil");
							estimatesDtlBean.setBcAmount(bean.getLowSulphurFuelOil());
							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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
	}

	private void getBunkerLowSulphurGasOil(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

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

				if (LowSulphurGasOilcheckDuplicateCount == 0 && !jointlyNonGFS && bunkerLSMGOOffJournalDuplicateCount == 0) {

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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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

							estimatesDtlBean.setCostType("Bunker Cost - Low Sulphur Gas Oil");
							estimatesDtlBean.setBcAmount(bean.getOffhireLowSulphurGasOil());
							String remarks = "SYSTEM GENERATED - Fuel oil consumption of MT during the vessel " + estimatesObj.getVoyageId() + " off hire period from"
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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
	}*/

	private void getMiscCostCharge(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			String userId = "M001";
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String MiscCostChargeCheck = " select count(*) as count from estimates_dtl where costtype ='Misc Port Cost' and VOYAGE_CODE =? and port =? and PORT_SEQUENCE =?  and journal_no is not null and journal_no !='' ";

			Integer MiscCostChargeCount = jdbcTemplate.queryForObject(MiscCostChargeCheck,
					new Object[] { bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

			if (MiscCostChargeCount == 0 && !jointlyNonGFS) {

				int reStowCount = 0, reeferCount = 0, hazardousCount = 0, lashingunlashingCount = 0, ittCount = 0, othersCount = 0, etsEmissionTradingSchemeCount = 0;

				double reStowCost = 0, reeferCost = 0, hazardousCost = 0, lashingUnlashingCost = 0, ittCost = 0, othersCost = 0, etsEmissionTradingScheme = 0;

				String otherRemarks = "";

				String miscCountCheck = " with a as( with t1 as ( select departure_id, round((cost / exchange)::numeric) as amount from departure_des_detail "
						+ " where cost_type = 'MARSALINER Expenses' group by departure_id,cost,exchange ) "
						+ " select distinct hdr.voyage_no, hdr.port_id, hdr.port_sequence, coalesce(sum(amount),0) as total from vessel_departure_hdr hdr "
						+ " left join t1 on t1.departure_id = hdr.departure_id where hdr.voyage_no = '" + bean.getVoyageName().trim() + "' and hdr.port_id = '"
						+ bean.getPortCode().trim() + "' and hdr.port_sequence = '" + bean.getPortseq().trim() + "'"
						+ " group by hdr.voyage_no,hdr.port_id,hdr.port_sequence order by port_sequence ) "
						+ " select coalesce(a.total,0) as total from voyage_port vp left join a on a.voyage_no= vp.voyage_id and a.port_sequence::int = vp.port_sequence::int "
						+ " where is_next_voyage != 'Y' and voyage_id =  '" + bean.getVoyageName().trim() + "' and vp.from_port_id = '" + bean.getPortCode().trim()
						+ "' and vp.port_sequence::varchar = '" + bean.getPortseq().trim() + "'  order by vp.port_sequence::int ";

				Double MiscCostChargeCount1 = jdbcTemplate.queryForObject(miscCountCheck, new Object[] {}, Double.class);

				if (MiscCostChargeCount1 > 0) {

					String miscportcost = "";

					miscportcost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_PORT_COST,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, String.class);

					Double miscportcost1 = Double.parseDouble(miscportcost);

					reStowCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_RESTOW_COUNT,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Integer.class);

					if (reStowCount > 0) {

						reStowCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_RESTOW,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Double.class);

					}

					reeferCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_REEFER_COUNT,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Integer.class);

					if (reeferCount > 0) {

						reeferCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_REEFER,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Double.class);

					}

					hazardousCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_HAZARDOUSCOUNT_COUNT,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Integer.class);

					if (hazardousCount > 0) {

						hazardousCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_HAZARDOUSCOUNT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Double.class);

					}

					lashingunlashingCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_LASHING_UNLASHING_COUNT,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Integer.class);

					if (lashingunlashingCount > 0) {

						lashingUnlashingCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_LASHING_UNLASHING,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Double.class);

					}

					ittCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_ITT_COUNT,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Integer.class);

					if (ittCount > 0) {

						ittCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_ITT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Double.class);

					}

					othersCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_OTHERS_COUNT,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Integer.class);

					if (othersCount > 0) {

						othersCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_OTHERS,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Double.class);

						otherRemarks = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_OTHERS_REMARKS,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, String.class);

					}
					
					etsEmissionTradingSchemeCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_ETS_EMISSION_TRADING_SCHEME_COUNT,
							new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Integer.class);

					if (etsEmissionTradingSchemeCount > 0) {

						etsEmissionTradingScheme = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_DEPARTURE_REPORT_ETS_EMISSION_TRADING_SCHEME,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), String.valueOf(bean.getPortseq().trim()) }, Double.class);

					}

					String estimateCode = "", vesselCode = "", sectorCode = "", path = "",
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

						Estimates estimatesObj1 = new Estimates();
						List<PortTariffDetailsBean> test = new ArrayList<>();
						estimatesObj1.setVesselCode(vesselCode);
						estimatesObj1.setVoyageId(bean.getVoyageName());
						estimatesObj1.setCurrencyCode("USD");
						estimatesObj1.setExchangeRate(1);
						estimatesObj1.setPortCode(bean.getPortCode());
						estimatesObj1.setPortSeq(bean.getPortseq().trim());
						estimatesObj1.setEstimateCode(estimateCode);
						estimatesObj1.setCompanyCode(bean.getCompanycode().trim());
						estimatesObj1.setSectorCode(sectorCode);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
						estimatesObj1.setCreated_date(dateFormat.format(new Date()));

						int sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from estimates_dtl where ESTIMATECODE = ?", new Object[] { estimateCode },
								Integer.class);

						String deleteExisting = "delete from estimates_dtl where costtype ='Misc Port Cost' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

						jdbcTemplate.update(deleteExisting,
								new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()) });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean1 = new EstimatesDtlBean();

						estimatesDtlBean1.setCostType("Misc Port Cost");
						estimatesDtlBean1.setBcAmount(miscportcost1);
						String remarks = "SYSTEM GENERATED - Misc Cost - " + bean.getVoyageName() + "- OWN VOYAGE", drAccountHead = "50080002", crAccountHead = "20050002";

						estimatesDtlBean1.setOtherRemarks(remarks);
						estimatesDtlBean1.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean1.setPodSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean1.setPodSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Misc Port Cost", estimatesDtlBean1.getBcAmount(), estimatesDtlBean1.getBcAmount(), estimatesDtlBean1.getBcAmount(),
										estimatesDtlBean1.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode().trim(), crAccountHead, bean.getVoyageName(),
										estimatesDtlBean1.getPodSeq(), null, null, 0, null, null });
						
						int restow_refer_hazard_other_CountOtherDuplicate = 0, lashingunlashingCountOtherDuplicate = 0, ittCountOtherDuplicate = 0;

						restow_refer_hazard_other_CountOtherDuplicate = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_COST_DUPLICATE_OTHER_COUNT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "50080002", "20050002" },
								Integer.class);

						lashingunlashingCountOtherDuplicate = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_COST_DUPLICATE_OTHER_COUNT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "50080005", "20050002" },
								Integer.class);

						ittCountOtherDuplicate = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_COST_DUPLICATE_OTHER_COUNT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "50080007", "20050002" },
								Integer.class);
						
						if (reStowCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "reStowCost", reStowCost, userId });

							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision For Re-Stow Cost For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(reStowCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");

						}

						if (reeferCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "reeferPlug", reeferCost, userId });
							
							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision For Reefer Plug For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(reeferCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");
						}

						if (hazardousCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "hazardousSurcharge", hazardousCost, userId });
							
							estimatesDtlBean1
									.setOtherRemarks("SYSTEM GENERATED - Provision For IMCO Units - T/S Hardous Surcharge For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(hazardousCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");
						}

						if (lashingUnlashingCost > 0 && lashingunlashingCountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "lashingunlashingCharge", lashingUnlashingCost, userId });
							
							estimatesDtlBean1
									.setOtherRemarks("SYSTEM GENERATED - Provision for Lashing and Unlashing Labour Charges For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(lashingUnlashingCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080005", "20050002", fileName, "");
						}

						if (ittCost > 0 && ittCountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "ittCost", ittCost, userId });

							
							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision for ITT Charges For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(ittCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080007", "20050002", fileName, "");
						}

						if (othersCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "others", othersCost, userId });

							
							estimatesDtlBean1
									.setOtherRemarks("SYSTEM GENERATED - Provision for " + otherRemarks + " Charges For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(othersCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");
						}

						if (etsEmissionTradingScheme > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(),
									Integer.parseInt(bean.getPortseq().trim()), "etsEmissionTradingScheme", etsEmissionTradingScheme, userId });

							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision for Est Emission Trading Scheme For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(etsEmissionTradingScheme);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080010", "20050036", fileName, "");
						}

						System.out.println("Estimate Misc Port Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());

					} else {

						Estimates estimatesObj1 = new Estimates();
						List<PortTariffDetailsBean> test = new ArrayList<>();
						estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
						estimatesObj1.setPortCode(bean.getPortCode());
						estimatesObj1.setPortSeq(bean.getPortseq().trim());
						estimatesObj1.setEstimateCode(estimateCode);

						Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS, new BeanPropertyRowMapper<>(Estimates.class),
								bean.getVoyageName());
						String query = " set datestyle to DMY";
						jdbcTemplate.execute(query);
						estimatesObj1.setSectorCode(expectedDay.getSectorCode());
						estimatesObj1.setSectorName(expectedDay.getSectorName());
						estimatesObj1.setExpectedRvDays(expectedDay.getExpectedRvDays());
						estimatesObj1.setActivity(expectedDay.getActivity());
						estimatesObj1.setVesselOperator(expectedDay.getVesselOperator());
						estimatesObj1.setCompanyLocation(expectedDay.getCompanyLocation());
						estimatesObj1.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
						estimatesObj1.setVesselCode(expectedDay.getVesselCode());
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { bean.getVoyageName() });
						for (Map row : rows) {
							if (row.get("total_no_voy_days") != null && !row.get("total_no_voy_days").toString().trim().isEmpty()) {
								double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
								if (actualRvDays > 0) {
									estimatesObj1.setActualRvDays(roundTwoDecimals(actualRvDays));
								} else {
									estimatesObj1.setActualRvDays(0);
								}
							} else {
								estimatesObj1.setActualRvDays(0);
							}
							estimatesObj1.setVoyCommenceDt(row.get("commence_date") == null ? "" : String.valueOf(row.get("commence_date")));
							estimatesObj1.setVoyCompletionDt(row.get("completion_date") == null ? "" : String.valueOf(row.get("completion_date")));
							System.out.println("Commence date: " + estimatesObj1.getVoyCommenceDt());

						}
						if (expectedDay.getExpectedRvDays() > 0) {
							estimatesObj1.setExpectedRvDays(roundTwoDecimals(expectedDay.getExpectedRvDays()));
						} else {
							estimatesObj1.setExpectedRvDays(0);
						}

						estimatesObj1.setVoyageId(bean.getVoyageName());
						estimatesObj1.setCurrencyCode("USD");
						estimatesObj1.setExchangeRate(1);
						estimatesObj1.setCompanyCode(bean.getCompanycode().trim());

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
						estimatesObj1.setCreated_date(dateFormat.format(new Date()));

						String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
								+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
								+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

						jdbcTemplate.update(insertEstimateQuery,
								new Object[] { estimateCode, estimatesObj1.getVesselCode(), estimatesObj1.getVoyageId(), estimatesObj1.getSectorCode(),
										String.valueOf(estimatesObj1.getExpectedRvDays()), String.valueOf(estimatesObj1.getActualRvDays()), estimatesObj1.getCurrencyCode(),
										"Auto Approved Estimate for the voyage - " + estimatesObj1.getVoyageId(), "M001", estimatesObj1.getCompanyCode(), "P",
										bean.getPortseq().trim() + "-" + bean.getPod().trim(), estimatesObj1.getExchangeRate() });

						String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

						EstimatesDtlBean estimatesDtlBean1 = new EstimatesDtlBean();

						estimatesDtlBean1.setCostType("Misc Port Cost");
						estimatesDtlBean1.setBcAmount(miscportcost1);
						String remarks = "SYSTEM GENERATED - Misc Cost - " + bean.getVoyageName() + "- OWN VOYAGE", drAccountHead = "50080002", crAccountHead = "20050002";

						estimatesDtlBean1.setOtherRemarks(remarks);
						estimatesDtlBean1.setPurchasequotno(bean.getPaymentTerm());

						if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
							estimatesDtlBean1.setPodSeq(Integer.parseInt(bean.getPortseq().trim()));
						else
							estimatesDtlBean1.setPodSeq(0);

						jdbcTemplate.update(insertEstimateDtlQuery,
								new Object[] { estimateCode, "Misc Port Cost", estimatesDtlBean1.getBcAmount(), estimatesDtlBean1.getBcAmount(), estimatesDtlBean1.getBcAmount(),
										estimatesDtlBean1.getOtherRemarks(), drAccountHead, 1, bean.getPod(), crAccountHead, estimatesObj1.getVoyageId(),
										estimatesDtlBean1.getPodSeq(), null, null, 0, null, null });
						
						int restow_refer_hazard_other_CountOtherDuplicate = 0, lashingunlashingCountOtherDuplicate = 0, ittCountOtherDuplicate = 0;

						restow_refer_hazard_other_CountOtherDuplicate = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_COST_DUPLICATE_OTHER_COUNT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "50080002", "20050002" },
								Integer.class);

						lashingunlashingCountOtherDuplicate = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_COST_DUPLICATE_OTHER_COUNT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "50080005", "20050002" },
								Integer.class);

						ittCountOtherDuplicate = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_COST_DUPLICATE_OTHER_COUNT,
								new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "50080007", "20050002" },
								Integer.class);

						if (reStowCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "reStowCost", reStowCost, userId });

							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision For Re-Stow Cost For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(reStowCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");

						}

						if (reeferCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "reeferPlug", reeferCost, userId });
							
							
							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision For Reefer Plug For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(reeferCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");
						}

						if (hazardousCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "hazardousSurcharge", hazardousCost, userId });
							
							estimatesDtlBean1
									.setOtherRemarks("SYSTEM GENERATED - Provision For IMCO Units - T/S Hardous Surcharge For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(hazardousCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");
						}

						if (lashingUnlashingCost > 0 && lashingunlashingCountOtherDuplicate == 0) {
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "lashingunlashingCharge", lashingUnlashingCost, userId });
							
							estimatesDtlBean1
									.setOtherRemarks("SYSTEM GENERATED - Provision for Lashing and Unlashing Labour Charges For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(lashingUnlashingCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080005", "20050002", fileName, "");
						}

						if (ittCost > 0 && ittCountOtherDuplicate == 0) {
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "ittCost", ittCost, userId });
							
							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision for ITT Charges For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(ittCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080007", "20050002", fileName, "");
						}

						if (othersCost > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "others", othersCost, userId });
							
							estimatesDtlBean1
									.setOtherRemarks("SYSTEM GENERATED - Provision for " + otherRemarks + " Charges For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(othersCost);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080002", "20050002", fileName, "");
						}

						if (etsEmissionTradingScheme > 0 && restow_refer_hazard_other_CountOtherDuplicate == 0) {
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP, new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(),
									Integer.parseInt(bean.getPortseq().trim()), "etsEmissionTradingScheme", etsEmissionTradingScheme, userId });

							estimatesDtlBean1.setOtherRemarks("SYSTEM GENERATED - Provision for Est Emission Trading Scheme For Voyage - " + bean.getVoyageName() + "- OWN VOYAGE");
							estimatesDtlBean1.setBcAmount(etsEmissionTradingScheme);
							ApproveEstimate(estimatesDtlBean1, estimatesObj1, "50080010", "20050036", fileName, "");
						}

						System.out.println("Estimate Misc Port Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
								+ ",PortSequence:" + bean.getPortseq());
					}
				} else {
					System.out.println("Misc Port Cost Details Not Available");
				}
			} else {
				System.out
						.println("Already Misc Port Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}
		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Misc Port Cost", e);
			e.printStackTrace();
		}
	}

	private void getCharterLiabilityCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String CharterersLiabilityCovercheck = " select count(*) as count from estimates_dtl where costtype ='Charterers Liability Cover'  and VOYAGE_CODE = ?  and journal_no is not null and journal_no !='' ";

			Integer CharterersLiabilityCovercheckDuplicateCount = jdbcTemplate.queryForObject(CharterersLiabilityCovercheck, new Object[] { bean.getVoyageName() }, Integer.class);

			String CharterersLiabilityCoverCount1 = "select count(cl) from VOYAGE_DETAILS where VOYAGE= ? ";

			Integer countCharterersLiabilityCoverCount1 = jdbcTemplate.queryForObject(CharterersLiabilityCoverCount1, new Object[] { bean.getVoyageName() }, Integer.class);
			if (countCharterersLiabilityCoverCount1 > 0) {
				String CharterersLiabilityCover = "";
				CharterersLiabilityCover = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_CharterersLiabilityCover, new Object[] { bean.getVoyageName() }, String.class);

				if (CharterersLiabilityCover != null && !CharterersLiabilityCover.equalsIgnoreCase("")) {
					bean.setCharterersLiabilityCover(Double.parseDouble(CharterersLiabilityCover));
				} else {
					bean.setCharterersLiabilityCover(Double.parseDouble("0"));
				}

				if (CharterersLiabilityCovercheckDuplicateCount == 0 && !jointlyNonGFS) {

					if (bean.getCharterersLiabilityCover() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Charterers Liability Cover' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Charterers Liability Cover");
							estimatesDtlBean.setBcAmount(bean.getCharterersLiabilityCover());

							String remarks = "SYSTEM GENERATED - INSURANCE COST FOR-" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50060004",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Charterers Liability Cover", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate Charterers Liability Cover Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Charterers Liability Cover");
							estimatesDtlBean.setBcAmount(bean.getCharterersLiabilityCover());

							String remarks = "SYSTEM GENERATED - INSURANCE COST FOR-" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50060004",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Charterers Liability Cover", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getBcAmount(), estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(),
											0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Charterers Liability Cover Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:"
									+ bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already Charterers Liability Cover approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:"
							+ bean.getPortseq());
				}
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Charterers Liability Cover", e);
			e.printStackTrace();
		}
	}

	private void getAWRPCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String awrpCostCheck = " select count(*) as count from estimates_dtl where costtype ='AWRP' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer awrpDuplicateCount = jdbcTemplate.queryForObject(awrpCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String awrpCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '20050029' and journal_narration ilike '%awrp%' and journal_no ilike '%JVPR%' ";

			Integer awrpJournalDuplicateCount = jdbcTemplate.queryForObject(awrpCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (awrpDuplicateCount == 0 && !jointlyNonGFS && awrpJournalDuplicateCount == 0) {

				String awrpCost = "";

				String awrpCountCheck = " select count(*) from voyage_details where voyage = ? and awrp is not null ";

				Integer awrpCount = jdbcTemplate.queryForObject(awrpCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (awrpCount > 0) {

					awrpCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AWRP_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (awrpCost != null && !awrpCost.equalsIgnoreCase("")) {
						bean.setAwrpCost(Double.parseDouble(awrpCost));
					} else {
						bean.setAwrpCost(Double.parseDouble("0"));
					}

					if (bean.getAwrpCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='AWRP' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("AWRP");
							estimatesDtlBean.setBcAmount(bean.getAwrpCost());

							String remarks = "SYSTEM GENERATED - NET AWRP COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AWRP", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate AWRP Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("AWRP");
							estimatesDtlBean.setBcAmount(bean.getAwrpCost());
							String remarks = "SYSTEM GENERATED - NET AWRP COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AWRP", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate AWRP Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("AWRP Cost is 0");
					}

				} else {
					System.out.println("AWRP Details Not Available");
				}

			} else {
				System.out.println("Already AWRP approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "AWRP", e);
			e.printStackTrace();
		}
	}

	private void getEWRICost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String ewriCostCheck = " select count(*) as count from estimates_dtl where costtype ='EWRI' and VOYAGE_CODE =? and journal_no is not null and journal_no !='' ";

			Integer ewriDuplicateCount = jdbcTemplate.queryForObject(ewriCostCheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String ewriCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '20050029' and journal_narration ilike '%ewri%' and journal_no ilike '%JVPR%' ";

			Integer ewriJournalDuplicateCount = jdbcTemplate.queryForObject(ewriCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			if (ewriDuplicateCount == 0 && !jointlyNonGFS && ewriJournalDuplicateCount == 0) {

				String ewriCost = "";

				String ewriCountCheck = " select count(*) from voyage_details where voyage = ? and ewri is not null ";

				Integer ewriCount = jdbcTemplate.queryForObject(ewriCountCheck, new Object[] { bean.getVoyageName() }, Integer.class);

				if (ewriCount > 0) {

					ewriCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_EWRI_COST, new Object[] { bean.getVoyageName() }, String.class);

					if (ewriCost != null && !ewriCost.equalsIgnoreCase("")) {
						bean.setEwriCost(Double.parseDouble(ewriCost));
					} else {
						bean.setEwriCost(Double.parseDouble("0"));
					}

					if (bean.getEwriCost() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='EWRI' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("EWRI");
							estimatesDtlBean.setBcAmount(bean.getEwriCost());

							String remarks = "SYSTEM GENERATED - NET EWRI COST FOR - " + bean.getVoyageName() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "EWRI", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate EWRI Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							estimatesDtlBean.setCostType("EWRI");
							estimatesDtlBean.setBcAmount(bean.getEwriCost());
							String remarks = "SYSTEM GENERATED - NET EWRI COST FOR - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050029";

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "EWRI", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
							System.out.println("Estimate EWRI Cost Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					} else {
						System.out.println("EWRI Cost is 0");
					}

				} else {
					System.out.println("EWRI Cost Details Not Available");
				}

			} else {
				System.out.println("Already EWRI Cost approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "EWRI", e);
			e.printStackTrace();
		}
	}

	private void getKRCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String krcheck = " select count(*) as count from estimates_dtl where costtype ='KR'  and VOYAGE_CODE = ?  and journal_no is not null and journal_no !='' ";

			Integer krcheckDuplicateCount = jdbcTemplate.queryForObject(krcheck, new Object[] { bean.getVoyageName() }, Integer.class);

			String krCount1 = "select count(kr) from VOYAGE_DETAILS where VOYAGE= ? ";

			Integer krCount = jdbcTemplate.queryForObject(krCount1, new Object[] { bean.getVoyageName() }, Integer.class);
			if (krCount > 0) {
				String kr = "";
				kr = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_KR, new Object[] { bean.getVoyageName() }, String.class);

				if (kr != null && !kr.equalsIgnoreCase("")) {
					bean.setKR(Double.parseDouble(kr));
				} else {
					bean.setKR(Double.parseDouble("0"));
				}

				if (krcheckDuplicateCount == 0 && !jointlyNonGFS) {

					if (bean.getKR() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='KR' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("KR");
							estimatesDtlBean.setBcAmount(bean.getKR());

							String remarks = "SYSTEM GENERATED - INSURANCE COST FOR-" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "KR", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate KR Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("KR");
							estimatesDtlBean.setBcAmount(bean.getKR());

							String remarks = "SYSTEM GENERATED - INSURANCE COST FOR-" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "KR", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("KR Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:"
									+ bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already KR approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "KR", e);
			e.printStackTrace();
		}
	}

	private void getLohCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String lohcheck = " select count(*) as count from estimates_dtl where costtype ='LOH'  and VOYAGE_CODE = ?  and journal_no is not null and journal_no !='' ";

			Integer lohcheckDuplicateCount = jdbcTemplate.queryForObject(lohcheck, new Object[] { bean.getVoyageName() }, Integer.class);

			String lohCount1 = "select count(loh) from VOYAGE_DETAILS where VOYAGE= ? ";

			Integer lohCount = jdbcTemplate.queryForObject(lohCount1, new Object[] { bean.getVoyageName() }, Integer.class);
			if (lohCount > 0) {
				String loh = "";
				loh = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_LOH, new Object[] { bean.getVoyageName() }, String.class);

				if (loh != null && !loh.equalsIgnoreCase("")) {
					bean.setLOH(Double.parseDouble(loh));
				} else {
					bean.setLOH(Double.parseDouble("0"));
				}

				if (lohcheckDuplicateCount == 0 && !jointlyNonGFS) {

					if (bean.getLOH() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='LOH' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("LOH");
							estimatesDtlBean.setBcAmount(bean.getLOH());

							String remarks = "SYSTEM GENERATED - OTHER INSURANCE COST -" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50110012",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "LOH", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate LOH Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("LOH");
							estimatesDtlBean.setBcAmount(bean.getLOH());

							String remarks = "SYSTEM GENERATED - OTHER INSURANCE COST -" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50110012",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "LOH", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("LOH Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:"
									+ bean.getPortseq());
						}

					}

				} else {
					System.out.println("Already loh approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "LOH", e);
			e.printStackTrace();
		}
	}

	private void getArmedGuardCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String armed_guard_costcheck = " select count(*) as count from estimates_dtl where costtype ='ARMED GUARDS'  and VOYAGE_CODE = ?  and journal_no is not null and journal_no !='' ";

			Integer armed_guard_costcheckDuplicateCount = jdbcTemplate.queryForObject(armed_guard_costcheck, new Object[] { bean.getVoyageName() }, Integer.class);

			String armed_guard_costCount1 = "select count(armed_guard_cost) from VOYAGE_DETAILS where VOYAGE= ? ";

			Integer armed_guard_costCount = jdbcTemplate.queryForObject(armed_guard_costCount1, new Object[] { bean.getVoyageName() }, Integer.class);
			if (armed_guard_costCount > 0) {
				String armed_guard_cost = "";
				armed_guard_cost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ARMED_GUARDS, new Object[] { bean.getVoyageName() }, String.class);

				if (armed_guard_cost != null && !armed_guard_cost.equalsIgnoreCase("")) {
					bean.setARMEDGUARDS(Double.parseDouble(armed_guard_cost));
				} else {
					bean.setARMEDGUARDS(Double.parseDouble("0"));
				}

				if (armed_guard_costcheckDuplicateCount == 0 && !jointlyNonGFS) {

					if (bean.getARMEDGUARDS() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='ARMED GUARDS' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("ARMED GUARDS");
							estimatesDtlBean.setBcAmount(bean.getARMEDGUARDS());

							String remarks = "SYSTEM GENERATED - INSURANCE COST FOR -" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "ARMED GUARDS", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate ARMED GUARDS Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("ARMED GUARDS");
							estimatesDtlBean.setBcAmount(bean.getARMEDGUARDS());

							String remarks = "SYSTEM GENERATED - INSURANCE COST FOR -" + estimatesObj.getVoyageId() + "- OWN VOYAGE", drAccountHead = "50110004",
									crAccountHead = "20050021", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "ARMED GUARDS", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("ARMED GUARDS Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out.println(
							"Already ARMED GUARDS approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "ARMED GUARDS", e);
			e.printStackTrace();
		}
	}

	private void getCrewBonusCost(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String crew_bonuscheck = " select count(*) as count from estimates_dtl where costtype ='CREW BONUS'  and VOYAGE_CODE = ?  and journal_no is not null and journal_no !='' ";

			Integer crew_bonuscheckDuplicateCount = jdbcTemplate.queryForObject(crew_bonuscheck, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String crewBonusCostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '20050027' and journal_no ilike '%JVPR%' ";

			Integer crewBonusJournalDuplicateCount = jdbcTemplate.queryForObject(crewBonusCostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String crew_bonusCount1 = "select count(crew_bonus) from VOYAGE_DETAILS where VOYAGE= ? ";

			Integer crew_bonusCount = jdbcTemplate.queryForObject(crew_bonusCount1, new Object[] { bean.getVoyageName() }, Integer.class);
			if (crew_bonusCount > 0) {
				String crew_bonus = "";
				crew_bonus = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_CREW_BONUS, new Object[] { bean.getVoyageName() }, String.class);

				if (crew_bonus != null && !crew_bonus.equalsIgnoreCase("")) {
					bean.setCREWBONUS(Double.parseDouble(crew_bonus));
				} else {
					bean.setCREWBONUS(Double.parseDouble("0"));
				}

				if (crew_bonuscheckDuplicateCount == 0 && !jointlyNonGFS && crewBonusJournalDuplicateCount == 0) {

					if (bean.getCREWBONUS() > 0) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='CREW BONUS' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("CREW BONUS");
							estimatesDtlBean.setBcAmount(bean.getCREWBONUS());

							String remarks = "SYSTEM GENERATED - CREW BONUS -" + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50040003",
									crAccountHead = "20050027", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "CREW BONUS", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("Estimate CREW BONUS Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("CREW BONUS");
							estimatesDtlBean.setBcAmount(bean.getCREWBONUS());

							String remarks = "SYSTEM GENERATED - CREW BONUS -" + estimatesObj.getVoyageId() + " - OWN VOYAGE", drAccountHead = "50040003",
									crAccountHead = "20050027", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "CREW BONUS", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							ApproveEstimateForSubAccountMandatory(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, drSubAcctCode, crSubAcctCode, fileName, "");
							System.out.println("CREW BONUS Approval Completed ..................." + "Voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode()
									+ ",PortSequence:" + bean.getPortseq());
						}

					}

				} else {
					System.out
							.println("Already CREW BONUS approved for this voyage:" + bean.getVoyageName() + ",Port:" + bean.getPortCode() + ",PortSequence:" + bean.getPortseq());
				}
			}

		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "CREW BONUS", e);
			e.printStackTrace();
		}
	}
	
	private void getAQABAPort(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName, List<String> aqabaCaptureList) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject("select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject("select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ", new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String AQABAPort = " select count(*) as count from estimates_dtl where costtype ='AQABA Cost' and VOYAGE_CODE = ? and journal_no is not null and journal_no !='' ";

			Integer AQABAPortDuplicateCount = jdbcTemplate.queryForObject(AQABAPort, new Object[] { bean.getVoyageName() }, Integer.class);
			
			String AQABACostCheckJournal = " select count(*) as count from journalvoucher_dtl where journal_voyage = ? and journal_account_head = '40070002' and journal_no ilike '%JVPR%' ";

			Integer AQABAJournalDuplicateCount = jdbcTemplate.queryForObject(AQABACostCheckJournal, new Object[] { bean.getVoyageName().trim() }, Integer.class);

			String AQABAPortCount1 = "select count(*) from get_Aqaba_port_RebateAmt(?,?)";

			Integer countAQABAPort = jdbcTemplate.queryForObject(AQABAPortCount1, new Object[] { bean.getVoyageName(), bean.getPortCode() }, Integer.class);
			if (countAQABAPort > 0) {
				String AQABAPortc = "";
				AQABAPortc = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_get_Aqaba_port_RebateAmt, new Object[] { bean.getVoyageName(), bean.getPortCode() }, String.class);

				if (AQABAPortc != null && !AQABAPortc.equalsIgnoreCase("")) {
					bean.setAQABAPortAmt(Double.parseDouble(AQABAPortc));
				} else {
					bean.setAQABAPortAmt(Double.parseDouble("0"));
				}

				if (AQABAPortDuplicateCount == 0 && !jointlyNonGFS && AQABAJournalDuplicateCount == 0) {

					if (bean.getAQABAPortAmt() > 0) {
						
						String fileNameAqaba = "";
						
						if (!aqabaCaptureList.contains(bean.getVoyageName())) {
							fileNameAqaba = VoyageCostingServiceOptmzd
									.rebateExcelExport(ConfigurationProps.exportFilesRVCPath, bean.getVoyageName());
							aqabaCaptureList.add(bean.getVoyageName());
						}
						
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
							estimatesObj.setPortSeq(bean.getPortseq().trim());
							estimatesObj.setEstimateCode(estimateCode);
							estimatesObj.setCompanyCode(bean.getCompanycode().trim());
							estimatesObj.setSectorCode(sectorCode);

							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//							if (count == 0) {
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

							String remarks = "SYSTEM GENERATED - Rebate receivable from AQABA Port for Voyage-" + bean.getVoyageName() + " - OWN VOYAGE",
									drAccountHead = "10090021", crAccountHead = "40070002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AQABA Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, bean.getPortCode(), crAccountHead, bean.getVoyageName(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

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
							String remarks = "SYSTEM GENERATED - Rebate receivable from AQABA Port for Voyage-" + bean.getVoyageName() + " - OWN VOYAGE",
									drAccountHead = "10090021", crAccountHead = "40070002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "AQABA Cost", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, bean.getPortCode(), crAccountHead, estimatesObj.getVoyageId(),
											estimatesDtlBean.getPolSeq(), null, null, 0, null, null });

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
		} catch (Exception e) {
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "AQABA Cost", e);
			e.printStackTrace();
		}

	}

	private void getFreightTax(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		String userId = "M001";
		try {
			
			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

			}

			// END

			String FreightTaxcheck = " select count(*) as count from estimates_dtl where costtype ='Freight Tax' and VOYAGE_CODE = ? and journal_no is not null and journal_no !='' ";

			Integer FreightTaxDuplicateCount = jdbcTemplate.queryForObject(FreightTaxcheck, new Object[] { bean.getVoyageName() }, Integer.class);

//			String FreightTaxCount1 = "select count(*)  from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH'  and lo.billing_terms = 'DF'";
//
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

				if (FreightTaxDuplicateCount == 0 && !jointlyNonGFS) {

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

							String deleteExisting = "delete from estimates_dtl where costtype ='Freight Tax' and ESTIMATECODE = ? and VOYAGE_CODE =? and port = ? and PORT_SEQUENCE =? ";

							jdbcTemplate.update(deleteExisting,
									new Object[] { estimateCode, bean.getVoyageName(), bean.getPortCode(), Integer.parseInt(bean.getPortseq().trim()) });

							String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Freight Tax");
							estimatesDtlBean.setBcAmount(freightTaxAmt);

							String remarks = "SYSTEM GENERATED - Freight Tax payable for Voyage-" + bean.getVoyageName() + "  for Loading from Thailand - OWN VOYAGE", drAccountHead = "80000004",
									crAccountHead = "20050002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Freight Tax", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, sl_no + 1, null, crAccountHead, bean.getVoyageName(), 0, null, null, 0, null,
											null });
							
							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "Freight Tax", estimatesDtlBean.getBcAmount(), userId });

							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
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

							EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();

							String bk = bean.getVoyageName();
							String temp[] = bk.split("-");

							System.out.println(temp[0]);

							estimatesDtlBean.setCostType("Freight Tax");
							estimatesDtlBean.setBcAmount(freightTaxAmt);
							String remarks = "SYSTEM GENERATED - Freight Tax payable for Voyage-" + bean.getVoyageName() + "  for Loading from Thailand - OWN VOYAGE", drAccountHead = "80000004",
									crAccountHead = "20050002", drSubAcctCode = null, crSubAcctCode = temp[0];

							estimatesDtlBean.setOtherRemarks(remarks);
							estimatesDtlBean.setPurchasequotno(bean.getPaymentTerm());

							if (bean.getPortseq() != null && !"".equalsIgnoreCase(bean.getPortseq()))
								estimatesDtlBean.setPolSeq(Integer.parseInt(bean.getPortseq().trim()));
							else
								estimatesDtlBean.setPolSeq(0);

							jdbcTemplate.update(insertEstimateDtlQuery,
									new Object[] { estimateCode, "Freight Tax", estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(), estimatesDtlBean.getBcAmount(),
											estimatesDtlBean.getOtherRemarks(), drAccountHead, 1, null, crAccountHead, estimatesObj.getVoyageId(), 0, null, null, 0, null, null });

							jdbcTemplate.update(EstimatesQueryUtil.ADD_OTHER_COST_BREAKUP,
									new Object[] { bean.getVoyageName().trim(), bean.getPortCode().trim(), Integer.parseInt(bean.getPortseq().trim()), "Freight Tax", estimatesDtlBean.getBcAmount(), userId });
							
							ApproveEstimate(estimatesDtlBean, estimatesObj, drAccountHead, crAccountHead, fileName, "");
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
	
	private void getBunkerFuelOilOffHire(CommonUtilityBean bean, Connection conn, PreparedStatement pst2,
			ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";
			
			int count = 0;
			int rvcApprovedCount = 0;
			
			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)
			
			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
						+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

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

				if (FuelOilcheckDuplicateCount == 0 && !jointlyNonGFS && bunkerFOOffJournalDuplicateCount == 0) {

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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate() + "- OWN VOYAGE", drAccountHead = "10070008",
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
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker Cost - Fuel Oil", e);
			e.printStackTrace();
		}
	}
	
	private void getBunkerGasOilOffHire(CommonUtilityBean bean, Connection conn, PreparedStatement pst2, ResultSet rs2,
			boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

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

				if (GasOilcheckDuplicateCount == 0 && !jointlyNonGFS && bunkerGOOffJournalDuplicateCount == 0) {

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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate()
									+ "- OWN VOYAGE", drAccountHead = "10070008", crAccountHead = "10050007",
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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate()
									+ "- OWN VOYAGE", drAccountHead = "10070008", crAccountHead = "10050007",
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
			ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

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

				if (LowSulphurGasOilcheckDuplicateCount == 0 && !jointlyNonGFS
						&& bunkerLSMGOOffJournalDuplicateCount == 0) {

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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate()
									+ "- OWN VOYAGE", drAccountHead = "10070008", crAccountHead = "10050007",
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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate()
									+ "- OWN VOYAGE", drAccountHead = "10070008", crAccountHead = "10050007",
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
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker Cost - Low Sulphur Gas Oil", e);
			e.printStackTrace();
		}
	}
	
	private void getBunkerVeryLowSulphurFuelOilOffHire(CommonUtilityBean bean, Connection conn, PreparedStatement pst2,
			ResultSet rs2, boolean jointlyNonGFS, String fileName) {
		// TODO Auto-generated method stub
		try {

			String approveDate = "";

			int count = 0;
			int rvcApprovedCount = 0;

			// ADDED BY SUNDAR FOR ACCOUNT PERIOD / RVC APPROVED DATE WISE DATE PICKING (Date Change request)

			rvcApprovedCount = jdbcTemplate.queryForObject(
					"select count(approved_date) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ?",
					new Object[] { bean.getVoyageName() }, Integer.class);

			if (rvcApprovedCount > 0) {

				count = jdbcTemplate.queryForObject(
						"select count(*) from closing_account where company_code = ? and (select approved_date::date from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ?) between fromdate::date and todate::date ",
						new Object[] { bean.getCompanycode(), bean.getVoyageName() }, Integer.class);

				approveDate = jdbcTemplate.queryForObject(
						"select to_char(approved_date,'dd/MM/yyyy') as approvedDate from voyage_rvc_review_command "
								+ " where null_or_empty(approve_status,'N')='Y' and voyage = ? ",
						new Object[] { bean.getVoyageName() }, String.class);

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

				if (VLSFOcheckDuplicateCount == 0 && !jointlyNonGFS && bunkerVLSFOOffJournalDuplicateCount == 0) {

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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate()
									+ "- OWN VOYAGE", drAccountHead = "10070008", crAccountHead = "10050006",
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
									+ estimatesObj.getOFFHIRE_fromdate() + "to" + estimatesObj.getOFFHIRE_todate()
									+ "- OWN VOYAGE", drAccountHead = "10070008", crAccountHead = "10050006",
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
			costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageName(), bean.getPortCode(), String.valueOf(bean.getPortseq()), "Bunker Cost - Very Low Sulphur Fuel Oil", e);
			e.printStackTrace();
		}
	}

	double roundTwoDecimals(double d) {
		DecimalFormat twoDForm = new DecimalFormat("#.##");
		return Double.valueOf(twoDForm.format(d));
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
						
						/*String baseUrl = "http://192.168.5.79:8086/MARSALINER/app/vendorPortMapping/downloadFile";
						String fileUrl = "http://192.168.5.18:8082/MARSALINER/fileRVCPath/" + fileName.trim();
						String fileUrlAqaba = "http://192.168.5.18:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();
						fileName = "VoyageCosting-SMNY-0445.xlsx";*/
						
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
					
					// ADDED BY SUNDAR FOR AGENCY MONITORING FEE INCOME POSTING (Accrual for Agency monitoring income - GALXY-02414 / DWAV-2418 / GALXY-02422)

					if (crAccountHead.trim().equalsIgnoreCase("20050031") && estimatesDtlBean.getCostType().trim().equalsIgnoreCase("Agency Monitoring Fee")) {
						
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "40020007", estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
										"SYSTEM GENERATED - AGENCY MONITORING FEE INCOME - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(), "4002", 0,
										estimatesDtlBean.getBcAmount(), iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null, null, "C0028", null, null,
										null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
						iJvDtlCount++;

						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "10090030", estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), estimatesDtlBean.getBcAmount(), 0,
										"SYSTEM GENERATED - AGENCY MONITORING FEE INCOME - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(), "1009",
										estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null, null, "C0028", null, null,
										null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
						iJvDtlCount++;

					}

					// END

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
					
					// ADDED BY SUNDAR FOR AGENCY MONITORING FEE INCOME POSTING (Accrual for Agency monitoring income - GALXY-02414 / DWAV-2418 / GALXY-02422)

					if (crAccountHead.trim().equalsIgnoreCase("20050031") && estimatesDtlBean.getCostType().trim().equalsIgnoreCase("Agency Monitoring Fee")) {

						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "40020007", estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), 0, estimatesDtlBean.getBcAmount(),
										"SYSTEM GENERATED - AGENCY MONITORING FEE INCOME - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(), "4002", 0,
										estimatesDtlBean.getBcAmount(), iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null, null, "C0028", null, null,
										null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
						iJvDtlCount++;

						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "10090030", estimatesDtlBean.getCurrency(), estimatesDtlBean.getExchangeRate(), estimatesDtlBean.getBcAmount(), 0,
										"SYSTEM GENERATED - AGENCY MONITORING FEE INCOME - " + estimatesObj.getVoyageId() + " - OWN VOYAGE", null, estimatesObj.getVoyageId(), estimatesObj.getVesselCode(), estimatesObj.getSectorCode(), "1009",
										estimatesDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, estimatesObj.getPortCode(), null, null, null, null, null, "C0028", null, null,
										null, estimatesObj.getPortSeq(), refernceNo, null, null, null });
						iJvDtlCount++;

					}

					// END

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
						
						/*String baseUrl = "http://192.168.5.79:8086/MARSALINER/app/vendorPortMapping/downloadFile";
						String fileUrl = "http://192.168.5.18:8082/MARSALINER/fileRVCPath/VoyageCosting-SMNY-0445.xlsx";
						String fileUrlAqaba = "http://192.168.5.18:8082/MARSALINER/fileRVCPath/" + fileNameAqaba.trim();
						fileName = "VoyageCosting-SMNY-0445.xlsx";*/
						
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
			email.setSubject("MARSALINER Automated JVPR List (OWN Voyage) - " + df.format(dateobj));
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
			psl.setString(2, "Estimate Auto Approval Own Voyage Scheduler End");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);*/
			
			sendMail(email, "");

			System.out.println("Estimate Auto Approval Own Voyage Scheduler ###END###");

		} catch (Exception e) {
			e.printStackTrace();
			/*schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());*/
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
