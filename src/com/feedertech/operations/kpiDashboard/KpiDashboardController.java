package com.feedertech.operations.kpiDashboard;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.operation.report.voyageCosting.VoyageCostingService;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Controller
@RequestMapping(value = "app/kpiDashboard")
public class KpiDashboardController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportController.class);

	@Autowired
	KpiDashboardService kpiDashboardService;
	@Autowired
	private VoyageCostingService VoyageCostingService;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;
 
	@Autowired
	private EstimatesService estimatesService;
	
	
	@Autowired
	CommonUtilityService commService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
	@Autowired
	ExportLogDAO exportdao;
	   
	
	@RequestMapping("/getberthDelayChart")
	public @ResponseBody KpiDashboardResultBean getberthDelayChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getberthDelayChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getWaitingChart")
	public @ResponseBody KpiDashboardResultBean getWaitingChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getWaitingChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getProductivityChart")
	public @ResponseBody KpiDashboardResultBean getProductivityChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getProductivityChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	
	@RequestMapping("/getBunkerChart")
	public @ResponseBody KpiDashboardResultBean getBunkerChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getBunkerChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getBunkerDrill")
	public @ResponseBody KpiDashboardResultBean getBunkerDrill(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getBunkerDrill(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getBunkerCostDrill")
	public @ResponseBody KpiDashboardResultBean getBunkerCostDrill(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getBunkerCostDrill(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
			
		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getCharterChart")
	public @ResponseBody KpiDashboardResultBean getCharterChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getCharterChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getCharterDrill")
	public @ResponseBody KpiDashboardResultBean getCharterChartDrill(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getCharterChartDrill(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	
	
	@RequestMapping("/getPortCostChart")
	public @ResponseBody KpiDashboardResultBean getPortCostChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getPortCostChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getPortCostChartDrill")
	public @ResponseBody KpiDashboardResultBean getPortCostChartDrill(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getPortCostChartDrill(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getMiscCostChart")
	public @ResponseBody KpiDashboardResultBean getMiscCostChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getMiscCostChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/getMiscCostChartDrill")
	public @ResponseBody KpiDashboardResultBean getMiscCostChartDrill(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getMiscCostChartDrill(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/voyageList")
	public @ResponseBody KpiDashboardResultBean getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getVoyageList(vesselCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	
	@RequestMapping("/getRateChart")
	public @ResponseBody KpiDashboardResultBean getRateChart(@RequestBody KpiDashboardtBean vesselPerf) throws CustomException {
		KpiDashboardResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = kpiDashboardService.getRateChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/bunkerExcelNew")
	public @ResponseBody KpiDashboardtBean exportExcelNew(@RequestBody KpiDashboardtBean reffbean) throws CustomException {
		try {
			kpiDashboardService.bunkerExcelNew(reffbean);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return reffbean;
	}
	
	
	
	@RequestMapping(value = "/bunkerExcel", method = RequestMethod.POST)
	public @ResponseBody KpiDashboardtBean ExportExcel(@RequestBody KpiDashboardtBean reffbean) throws Exception { 
		try { 
			List<KpiDashboardtBean> list = kpiDashboardService.getBunkerExcel(reffbean);
			if (list.size() == 0) {
				KpiDashboardtBean bean = new KpiDashboardtBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/KpiDashboardBunker.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage Number", "Sector Code", 
					"FOHS Cons", "GO Cons", "FOVLS Cons",
					"ISMGO Cons","Proforma FO Cons","Proforma MGO Cons","Proforma FOVLS Cons","Proforma LSMGO Cons", "Completion Date", "Week No", "Month", "Quater Part");
					Context context = new Context();
					context.putVar("VesselCharter", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "voyage_no,sector_id,"
					 + "fohs_cons,go_cons,fovls_cons,lsmgo_cons,proforma_fo_cons,proforma_go_cons,proforma_fovls_cons,proforma_lsmgo_cons,completiondate,weekno,monthd,quarterpart", os);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}
	
	
	@RequestMapping(value = "/charterExcel", method = RequestMethod.POST)
	public @ResponseBody KpiDashboardtBean Exportcharter(@RequestBody KpiDashboardtBean reffbean) throws Exception { 
		try { 
			
			
			String Formcode = "F3780";
			String Exporttype=".xls";
			String ExportName="KpiDashboardCharter";
			
			List<KpiDashboardtBean> list = kpiDashboardService.getcharterExcel(reffbean);
			if (list.size() == 0) {
				KpiDashboardtBean bean = new KpiDashboardtBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/KpiDashboardCharter.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage Number", "Charter Hire Cost", "Completion Date",
					"Sector Code", "Week No", "Month", "Quater Part");
					Context context = new Context();
					context.putVar("VesselCharter", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "voyage_no,charterCost,completiondate,sector_id,weekno,monthd,quarterpart", os);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}
	
	@RequestMapping(value = "/portExcel", method = RequestMethod.POST)
	public @ResponseBody KpiDashboardtBean Exportport(@RequestBody KpiDashboardtBean reffbean) throws Exception { 
		try { 
			String Formcode = "F3780";
			String Exporttype=".xls";
			String ExportName="KpiDashboardPortCost";
			
			List<KpiDashboardtBean> list = kpiDashboardService.getPortExcel(reffbean);
			if (list.size() == 0) {
				KpiDashboardtBean bean = new KpiDashboardtBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/KpiDashboardPortCost.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage Number", "Port Cost", "Completion Date",
					"Sector Code", "Week No", "Month", "Quater Part");
					Context context = new Context();
					context.putVar("VesselCharter", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "voyage_no,portCost,completiondate,sector_id,weekno,monthd,quarterpart", os);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}
	
	@RequestMapping(value = "/miscExcel", method = RequestMethod.POST)
	public @ResponseBody KpiDashboardtBean Exportmisc(@RequestBody KpiDashboardtBean reffbean) throws Exception { 
		try { 
			
			String Formcode = "F3780";
			String Exporttype=".xls";
			String ExportName="KpiDashboardMisc";
			
			List<KpiDashboardtBean> list = kpiDashboardService.getmiscExcel(reffbean);
			if (list.size() == 0) {
				KpiDashboardtBean bean = new KpiDashboardtBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/KpiDashboardMisc.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage Number", "Miscellaneous cost",
							"Agency Monitoring Fee","ITT Charges","Barging Fee","Lashing/Unlashing","Dardanelles",
							"Port Change Charge","Suez Canal Transit Charges","Restow Cost","Reefer Cost","Hazardous Surcharge Cost",
							"Lashing Unlashing Cost","ITT Cost", "Completion Date",
					"Sector Code", "Week No", "Month", "Quater Part");
					Context context = new Context();
					context.putVar("VesselCharter", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "voyage_no,miscCost,agencyCost,ittCharges,bargingFee,"
							+ "lashAndunlashChrg,dardanellesCharges,portChangeChrg,suezCanalCharges,"
							+ "restowCost,reeferCost,hazardousSurCost,"
							+ "lashAndunlashCost,ittCost,completiondate,sector_id,weekno,monthd,quarterpart", os);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}
	
	 
	
}
