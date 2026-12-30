package com.feedertech.operations.loading.finalloadingsummary;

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
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateService;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageHdrBean;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Component("FinalLoadingSummaryEstimation")
public class FinalLoadingSummaryEstimation extends MailUtility {

	public static String scheduleId;

	@Value("${scheduler.estimateGenerateAuto}")
	public void setScheduleId(String val) {
		FinalLoadingSummaryEstimation.scheduleId = val;
	}

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	InvoiceGenerateService invoiceGenerateService;
	@Autowired
	private EstimatesService estimatesService;
	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	private GeneralInvoiceService objGeneralInvoiceService;
	@Autowired
	private ActualVoyageService actualVoyageService;
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;

	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;

	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@Value("${export.files.path.schedulers}")
	public String path;

	public void runScheduleJob() throws Exception {

		System.out.println("Estimate Third Party Automation Start-" + System.currentTimeMillis());
		boolean status = false;
		EstimatesResultBean resultBean = null;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Estimates estimate = new Estimates();
		boolean isSuccess = true;
		Connection conn = null;
		try {

			String db = ConfigurationProps.DBConnection;
			String user = ConfigurationProps.DBuserName;
			String password = ConfigurationProps.DBpassword;
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			ResultSet rsSeqmanual = null;
			String schedularSeqId = null;

			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (CommonUtil.returnEmptyForNull(schedularSeqId).contains("SC")) {
					schedularSeqId = null;
				}
			}

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			// ResultSet rs=null;
			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "EstimationAutomation scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			List<ActualVoyageHdrBean> actualvoyageList = new ArrayList<>();

			actualvoyageList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_LOADING_LIST, new BeanPropertyRowMapper<>(ActualVoyageHdrBean.class));

			for (ActualVoyageHdrBean actualVoyageHdrBean : actualvoyageList) {
				ActualVoyageHdrBean objBean = new ActualVoyageHdrBean();
				List<EstimatesDtlBean> slotCostList = new ArrayList<EstimatesDtlBean>();

				List<PortTariffDetailsBean> objlist = new ArrayList<PortTariffDetailsBean>();
				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getVesselCode(), objlist, false);
				PortTariffDetailsService.refreshdata(objlist, actualVoyageHdrBean.getVoyageId(), actualVoyageHdrBean.getVesselCode());
				agencyTariffDetailsService.refreshData(actualVoyageHdrBean.getVoyageId());
				objBean = actualVoyageService.checkVoyage(actualVoyageHdrBean.getVoyageId());
				String vessel = actualVoyageService.getvesselFromVoyage(objBean.getVoyageId());
				if (objBean.getSavethirdpartyflag().equals(true)) {
					resultBean = estimatesService.getVoyageDetails(actualVoyageHdrBean.getVoyageId());
					resultBean.getEstimates().setCompanyCode("C0001");
					resultBean.getEstimates().setVesselOwner(objBean.getVesselOwner());
					resultBean.getEstimates().setVesselOperator(objBean.getVesselOpr());
					resultBean.getEstimates().setVoyageId(actualVoyageHdrBean.getVoyageId());
					resultBean.getEstimates().setVesselCode(vessel);
					resultBean.getEstimates().setAgencyCostList(resultBean.getAgencyCostList());
					resultBean.getEstimates().setThcCostList(resultBean.getThcCostList());
					double slotAmt = 0;
					String purchaseno = "";
					String port = null, pod = null;
					int portSeq = 0, podSeq = 0;
					List<EstimatesDtlBean> slotCosts = resultBean.getSlotCostList();
					for (EstimatesDtlBean slotCost : slotCosts) {
						String portArr[] = slotCost.getPort().trim().split("-");
						podSeq = Integer.parseInt(portArr[0].trim());
						pod = portArr[1];
						if (pod.equals(actualVoyageHdrBean.getPol()) && podSeq == Integer.parseInt(actualVoyageHdrBean.getPolSequence().trim())) {
							slotAmt = slotCost.getBcAmount();
							purchaseno = slotCost.getPurchasequotno();
							EstimatesDtlBean slotCostObj = new EstimatesDtlBean();
							slotCostObj.setCostType("Slot Cost");
							slotCostObj.setPort(slotCost.getPort());
							slotCostObj.setPod(slotCost.getPod());
							slotCostObj.setAccountHeadCode("");
							slotCostObj.setCurrency("USD");
							slotCostObj.setExchangeRate(1);
							slotCostObj.setBcAmount(slotAmt);
							slotCostObj.setTcAmount(slotAmt);
							slotCostObj.setOtherRemarks("NET SLOT COST FOR - " + actualVoyageHdrBean.getVoyageId());
							slotCostObj.setPurchasequotno(purchaseno);
							slotCostList.add(slotCostObj);
						}
					}

					resultBean.getEstimates().setSlotCostList(slotCostList);
					resultBean.getEstimates().setChartercostcheck(true);
					resultBean.getEstimates().setChartercostcheckap(true);
					resultBean.getEstimates().setMisccalcostcheck(true);
					resultBean.getEstimates().setMisccalcostcheckap(true);
					resultBean.getEstimates().setFuelOilCostcheckap(true);
					resultBean.getEstimates().setBunkercostcheck(true);
					resultBean.getEstimates().setGasOilCostcheckap(true);
					resultBean.getEstimates().setAgentcostcheck(false);
					resultBean.getEstimates().setAgentcostcheckap(true);
					resultBean.getEstimates().setPortcostcheck(true);
					resultBean.getEstimates().setPortcostcheckap(true);
					resultBean.getEstimates().setCurrencyCode("USD");
					resultBean.getEstimates().setExchangeRate(1);
					DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					Date date = new Date();
					System.out.println(dateFormat.format(date));
			        String strDate = dateFormat.format(date);
					resultBean.getEstimates().setEntryDate(strDate);
					estimatesResultBean = estimatesService.saveThirdPartyEstimatesAuto(resultBean.getEstimates());
					objBean = actualVoyageService.checkVoyage(actualVoyageHdrBean.getVoyageId());

					if (isSuccess) {

						estimate = estimatesService.editEstimates("M001", objBean.getEstimatecode());
						estimate.setVesselOperator(objBean.getVesselOpr());

						estimate.setChartercostcheck(true);
						estimate.setChartercostcheckap(true);
						estimate.setMisccalcostcheck(true);
						estimate.setMisccalcostcheckap(true);
						estimate.setFuelOilCostcheckap(true);
						estimate.setBunkercostcheck(true);
						estimate.setGasOilCostcheckap(true);
						estimate.setAgentcostcheck(false);
						estimate.setAgentcostcheckap(true);
						estimate.setPortcostcheck(true);
						estimate.setPortcostcheckap(true);
						estimatesResultBean = estimatesService.approveThirdPartyEstimatesAuto(estimate, "Actual Voyage");

					}
				}

				else if (objBean.getApprovethirdpartyflag().equals(true)) {
					resultBean = estimatesService.getVoyageDetails(actualVoyageHdrBean.getVoyageId());
					objBean = actualVoyageService.checkVoyage(actualVoyageHdrBean.getVoyageId());

					resultBean.getEstimates().setVesselOwner(objBean.getVesselOwner());
					resultBean.getEstimates().setVesselOperator(objBean.getVesselOpr());
					resultBean.getEstimates().setVoyageId(actualVoyageHdrBean.getVoyageId());
					resultBean.getEstimates().setEstimateCode(objBean.getEstimatecode());
					resultBean.getEstimates().setAgencyCostList(resultBean.getAgencyCostList());
					resultBean.getEstimates().setThcCostList(resultBean.getThcCostList());
					String port = null, pod = null;
					int portSeq = 0, podSeq = 0;
					double slotAmt = 0;
					String purchaseno = "";
					List<EstimatesDtlBean> slotCosts = resultBean.getSlotCostList();
					for (EstimatesDtlBean slotCost : slotCosts) {
						String portArr[] = slotCost.getPort().trim().split("-");
						podSeq = Integer.parseInt(portArr[0].trim());
						pod = portArr[1];
						if (pod.equals(actualVoyageHdrBean.getPol()) && podSeq == Integer.parseInt(actualVoyageHdrBean.getPolSequence().trim())) {
							slotAmt = slotCost.getBcAmount();
							purchaseno = slotCost.getPurchasequotno();
							EstimatesDtlBean slotCostObj = new EstimatesDtlBean();
							slotCostObj.setCostType("Slot Cost");
							slotCostObj.setPort(slotCost.getPort());
							slotCostObj.setPod(slotCost.getPod());
							slotCostObj.setAccountHeadCode("");
							slotCostObj.setCurrency("USD");
							slotCostObj.setExchangeRate(1);
							slotCostObj.setBcAmount(slotAmt);
							slotCostObj.setTcAmount(slotAmt);
							slotCostObj.setOtherRemarks("NET SLOT COST FOR - " + actualVoyageHdrBean.getVoyageId());
							slotCostObj.setPurchasequotno(purchaseno);
							slotCostList.add(slotCostObj);
						}
					}

					resultBean.getEstimates().setSlotCostList(slotCostList);
					resultBean.getEstimates().setCompanyCode("C0001");
					resultBean.getEstimates().setChartercostcheck(true);
					resultBean.getEstimates().setChartercostcheckap(true);
					resultBean.getEstimates().setMisccalcostcheck(true);
					resultBean.getEstimates().setMisccalcostcheckap(true);
					resultBean.getEstimates().setFuelOilCostcheckap(true);
					resultBean.getEstimates().setBunkercostcheck(true);
					resultBean.getEstimates().setGasOilCostcheckap(true);
					resultBean.getEstimates().setAgentcostcheck(false);
					resultBean.getEstimates().setAgentcostcheckap(true);
					resultBean.getEstimates().setPortcostcheck(true);
					resultBean.getEstimates().setPortcostcheckap(true);
					// resultBean.getEstimates().setoth

					//estimatesResultBean = estimatesService.updateThirdPartyEstimatesAuto(resultBean.getEstimates());
					estimate = estimatesService.editEstimates("M001", objBean.getEstimatecode());
					estimate.setVesselOperator(objBean.getVesselOpr());

					estimate.setChartercostcheck(true);
					estimate.setChartercostcheckap(true);
					estimate.setMisccalcostcheck(true);
					estimate.setMisccalcostcheckap(true);
					estimate.setFuelOilCostcheckap(true);
					estimate.setBunkercostcheck(true);
					estimate.setGasOilCostcheckap(true);
					estimate.setAgentcostcheck(false);
					estimate.setAgentcostcheckap(true);
					estimate.setPortcostcheck(true);
					estimate.setPortcostcheckap(true);
					estimatesResultBean = estimatesService.approveThirdPartyEstimatesAuto(estimate, "Actual Voyage");

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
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
