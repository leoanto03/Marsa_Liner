package com.feedertech.operations.voyage.actualVoyage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFCreationHelper;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFFormulaEvaluator;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.dashboardscreen.access.DashboardAccessService;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingDAO;
import com.feedertech.operation.report.voyageCosting.VoyageCostingService;
import com.feedertech.operations.opsreports.offhire.OffHireBean;
import com.feedertech.operations.opsreports.offhire.OffHireDao;
import com.feedertech.operations.voyage.actualVoyageSlotSwap.ActualVoyageSlotSwapService;
import com.feedertech.salesmktg.bksummary.BookingSummary;
import com.feedertech.salesmktg.bksummary.BookingSummaryService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@RestController
@RequestMapping(value = "/voyage/actualVoyage")
public class ActualVoyageController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ActualVoyageController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	private DashboardAccessService dashboardAccessService;

	@Autowired
	private ActualVoyageService actualVoyageService;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	private ActualVoyageSlotSwapService actualVoyageSlotSwpService;
	
	@Autowired
	private EstimatesService estimatesService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	@Autowired
	private VoyageCostingService VoyageCostingService;
 
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
	@Autowired
	private OffHireDao objOffHireDao;
	
	@Autowired
	VoyageCostingDAO VoyageCostingDAO;
	
	@Autowired
	ActualVoyageDAO ActualVoyageDAO;
	
	@Autowired
	BookingSummaryService bookingSummaryService;
	
	@Autowired
	AuditLogDAO auditLogDao;

    private boolean canAccessDashboardWidget(String... widgetCodes) {
        UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return dashboardAccessService.canViewAnyWidget(userDetail, widgetCodes);
    }

    private ActualVoyageResultBean dashboardAccessDenied() {
        ActualVoyageResultBean resultBean = new ActualVoyageResultBean();
        resultBean.setSuccess(false);
        resultBean.setMessage("You do not have access to this dashboard heading.");
        return resultBean;
    }
	@RequestMapping(value = "/getActualVoyageList", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyageList(@RequestBody ActualVoyageHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageHdrBean> voyageList = new ArrayList<>();

		try {
			actualVoyageList = actualVoyageService.getActualVoyageList(actualVoyageHdrBean.getVoyageId());
			voyageList = actualVoyageService.getVoyageList();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0106", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyagefilterList", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyagefilterList(@RequestBody ActualVoyageHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageList(actualVoyageHdrBean);
			voyageList = actualVoyageService.getVoyageList();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3639", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}
	
	
	
	

	@RequestMapping(value = "/getActualVoyageViewList", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyageViewList(@RequestBody ActualVoyageHdrBean voyageBean) throws Exception {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageHdrList = new ArrayList<>();
		List<ActualVoyageDtlBean> actualVoyageDtlList = new ArrayList<>();
		ActualVoyageHdrBean completionDateBean = new ActualVoyageHdrBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			actualVoyageHdrList = actualVoyageService.getActualVoyageHdrList(voyageBean.getVoyageId());
			actualVoyageDtlList = actualVoyageService.getActualVoyageDtlList(voyageBean.getVoyageId());
			completionDateBean = actualVoyageService.getCompletionDate(voyageBean.getVoyageId());
			voyageBean.setActualStartDate(actualVoyageHdrList.get(0).getActualStartDate());
//			actualVoyageResultBean.setPrevStartComplDate(actualVoyageSlotSwpService.getStartCompDate(voyageBean.getVoyageId()));
			actualVoyageResultBean.setAverageSpeed(actualVoyageService.getAverageSpeed(voyageBean));
			actualVoyageResultBean.setActualVoyageHdrList(actualVoyageHdrList);
			actualVoyageResultBean.setActualVoyageDtlList(actualVoyageDtlList);
			actualVoyageResultBean.setCompletionDateBean(completionDateBean);
			actualVoyageResultBean.setUserid(userDetails.getUserId());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}
	@RequestMapping(value = "/getActualVoyageViewList1", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyageViewList1(@RequestBody ActualVoyageHdrBean voyageBean) throws Exception {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageHdrList = new ArrayList<>();
		List<ActualVoyageDtlBean> actualVoyageDtlList = new ArrayList<>();
		ActualVoyageHdrBean completionDateBean = new ActualVoyageHdrBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			actualVoyageHdrList = actualVoyageService.getActualVoyageHdrList(voyageBean.getVoyageId());
			actualVoyageDtlList = actualVoyageService.getActualVoyageDtlList1(voyageBean.getVoyageId());
			completionDateBean = actualVoyageService.getCompletionDate(voyageBean.getVoyageId());
			voyageBean.setActualStartDate(actualVoyageHdrList.get(0).getActualStartDate());
			actualVoyageResultBean.setAverageSpeed(actualVoyageService.getAverageSpeed(voyageBean));
			actualVoyageResultBean.setActualVoyageHdrList(actualVoyageHdrList);
			actualVoyageResultBean.setActualVoyageDtlList(actualVoyageDtlList);
			actualVoyageResultBean.setCompletionDateBean(completionDateBean);
			actualVoyageResultBean.setUserid(userDetails.getUserId());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody ActualVoyageResultBean exportExcel(@RequestBody ActualVoyageResultBean objWholeData, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		ActualVoyageResultBean reportBuilderResultBean = new ActualVoyageResultBean();
		try {
			actualVoyageService.excellexport(objWholeData, ConfigurationProps.exportFilesPath);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/closeVoyage")
	public ActualVoyageResultBean closeVoyage(@RequestBody ActualVoyageHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		ActualVoyageResultBean resultBean = new ActualVoyageResultBean();
		ActualVoyageResultBean checkBean = new ActualVoyageResultBean();
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Estimates estimate = new Estimates();
		boolean isSuccess = true ; 
		resultBean.setSuccess(false);
		BookingSummary bookingSummary = new BookingSummary();
		try {
			
			bookingSummary.setVoyageNo(actualVoyageHdrBean.getVoyageId());
			isSuccess = bookingSummaryService.getvoyagecheck(bookingSummary);
			
			if(isSuccess) {
			
			checkBean = actualVoyageService.checkLoadingsAvailable(actualVoyageHdrBean.getVoyageId(),"O");
			
			if (checkBean.isSuccess()) {

				if (actualVoyageService.checkTdrClose(actualVoyageHdrBean).isSuccess()) {
					status = actualVoyageService.closeVoyage(actualVoyageHdrBean);
					resultBean.setSuccess(status);
				} else {
					resultBean.setSuccess(false);
					resultBean.setMessage("TDR is pending to be approved! Voyage cannot be closed");
				}
			} else {
				resultBean.setSuccess(checkBean.isSuccess());
				resultBean.setMessage(checkBean.getErrorMessage());
			}
			
			} else {
				resultBean.setSuccess(isSuccess);
				resultBean.setMessage("Port Sequences are not matching with the Booking and Loadings! Voyage cannot be closed");
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/getActualVoyageListfordash", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyageListfordash() throws Exception {
        if (!canAccessDashboardWidget("ACTUAL_VOYAGE_ASSIGNMENT", "ACTUAL_VOYAGE_STATUS", "CSR_COMPLETED_VOYAGE")) {
            return dashboardAccessDenied();
        }
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();		
		try {
			String vayageId ="";
			actualVoyageList = actualVoyageService.getActualVoyageListfordash(vayageId);			
			actualVoyageResultBean.setGetActualVoyageListfordash(actualVoyageList);			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}
	
	
	@RequestMapping(value = "/getActualVoyagecopyList", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyagecopyList() throws Exception {
        if (!canAccessDashboardWidget("ACTUAL_VOYAGE_ASSIGNMENT", "ACTUAL_VOYAGE_STATUS")) {
            return dashboardAccessDenied();
        }
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();		
		try {
			String vayageId ="";
			actualVoyageList = actualVoyageService.getActualVoyagecopyList();			
			actualVoyageResultBean.setGetActualVoyagecopyList(actualVoyageList);				
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}
	
	@RequestMapping("/saveassignVoyage")
	public @ResponseBody ActualVoyageResultBean save(@RequestBody ActualVoyageHdrBean  bean) throws CustomException {
		ActualVoyageResultBean ResultBean = new ActualVoyageResultBean();
		try {
			ResultBean = actualVoyageService.save(bean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return ResultBean;
	}
	
	@RequestMapping("/saveassignVoyageMultiple")
	public @ResponseBody ActualVoyageResultBean saveMultiple(@RequestBody List<ActualVoyageHdrBean> list) throws CustomException {
		ActualVoyageResultBean ResultBean = new ActualVoyageResultBean();
		try {
			ResultBean = actualVoyageService.saveMultiple(list);
		} catch (Exception e) {
			throw new CustomException();
		}
		return ResultBean;
	}
	

	@RequestMapping(value = "/getActualVoyageDashBoard", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyageDashBoard() throws Exception {
        if (!canAccessDashboardWidget("ACTUAL_VOYAGE_STATUS")) {
            return dashboardAccessDenied();
        }
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();		
		try {
			String vayageId ="";
			actualVoyageList = actualVoyageService.getActualVoyageDashBoard();			
			actualVoyageResultBean.setGetActualVoyagecopyList(actualVoyageList);				
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}
	
	
	@RequestMapping(value = "/getActualVoyageDashBoardparam", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyageDashBoard(@RequestParam(value = "year") String yearvalue, @RequestParam(value = "week") String weekvalue, @RequestParam(value = "type") String type) throws Exception {
        if (!canAccessDashboardWidget("ACTUAL_VOYAGE_STATUS")) {
            return dashboardAccessDenied();
        }
		
		
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();				
		try {
			String vayageId ="";
			actualVoyageList = actualVoyageService.getActualVoyageDashBoardparam(yearvalue,weekvalue,type);			
			actualVoyageResultBean.setGetActualVoyagecopyList(actualVoyageList);				
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}
	
	
	@RequestMapping(value = "/getActualVoyageDashBoardparamWpr", method = RequestMethod.POST)
	public ActualVoyageResultBean getActualVoyageDashBoardWpr(@RequestParam(value = "year") String yearvalue, @RequestParam(value = "week") String weekvalue, @RequestParam(value = "type") String type, @RequestParam(value = "voyage") String voyage) throws Exception {
		// Not gated: the Pending WPR screen calls this, not only the dashboard.
		
		
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualVoyageList = new ArrayList<>();				
		try {
			String vayageId ="";
			actualVoyageList = actualVoyageService.getActualVoyageDashBoardparamWpr(yearvalue,weekvalue,type,voyage);			
			actualVoyageResultBean.setGetActualVoyagecopyList(actualVoyageList);				
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3650","","Show");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}
	
	@RequestMapping("/getdropdownList")
	public @ResponseBody ActualVoyageResultBean getdropdownList() throws CustomException {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();

		try {
			actualVoyageResultBean = actualVoyageService.getPlanninglist();
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return actualVoyageResultBean;
	}
	
	@RequestMapping("/getbookingList")
	public @ResponseBody ActualVoyageHdrBean getbookingList(@RequestParam("voyageId") String voyageId) throws CustomException {
		ActualVoyageHdrBean objCommonUtilityBean = new ActualVoyageHdrBean();
		try {
			objCommonUtilityBean = actualVoyageService.getbookingList(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objCommonUtilityBean;
	}

	/** Port-wise booking / loading / BL progress behind the list info icon. */
	@RequestMapping("/getVoyagePortProgress")
	public @ResponseBody List<VoyagePortStatusBean> getVoyagePortProgress(@RequestParam("voyageId") String voyageId) {
		List<VoyagePortStatusBean> portList = new ArrayList<VoyagePortStatusBean>();
		try {
			portList = actualVoyageService.getVoyagePortProgress(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return portList;
	}

	/** Roll-up for the voyages the list is showing, used to colour the icon. */
	@RequestMapping(value = "/getVoyageProgressRollup", method = RequestMethod.POST)
	public @ResponseBody List<VoyageProgressRollupBean> getVoyageProgressRollup(@RequestBody List<String> voyageIds) {
		List<VoyageProgressRollupBean> rollupList = new ArrayList<VoyageProgressRollupBean>();
		try {
			rollupList = actualVoyageService.getVoyageProgressRollup(voyageIds);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return rollupList;
	}

	/**
	 * Actual Voyage list to Excel: the current search, one sheet per tab (Own / Third Party), with the
	 * Ops. / Fin. Status columns. Styled like the Performance WPR export (WeeklyPerformanceController.excellExport).
	 */
	@RequestMapping(value = "/exportActualVoyageList", method = RequestMethod.POST)
	public @ResponseBody ActualVoyageResultBean exportActualVoyageList(@RequestBody ActualVoyageHdrBean searchBean) {
		ActualVoyageResultBean resultBean = new ActualVoyageResultBean();
		try {
			List<ActualVoyageHdrBean> voyages = actualVoyageService.getActualVoyageList(searchBean);
			List<String> voyageIds = new ArrayList<>();
			for (ActualVoyageHdrBean voyage : voyages) {
				voyageIds.add(voyage.getVoyageId());
			}
			Map<String, VoyageProgressRollupBean> progressByVoyage = new java.util.HashMap<>();
			if (!voyageIds.isEmpty()) {
				for (VoyageProgressRollupBean progress : actualVoyageService.getVoyageProgressRollup(voyageIds)) {
					progressByVoyage.put(progress.getVoyageId(), progress);
				}
			}

			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String fileName = "Actual_Voyage_List_" + userDetail.getUserId() + ".xlsx";
			writeActualVoyageListExcel(ConfigurationProps.exportFilesPath + "/" + fileName, voyages, progressByVoyage);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode("F0106");
			exportLogBean.setExporttype(".xlsx");
			exportLogBean.setExportName("Actual_Voyage_List");
			exportdao.InsertExportLog(exportLogBean);

			resultBean.setFilePath(fileName);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setErrorMessage("Unable to export the Actual Voyage list.");
		}
		return resultBean;
	}

	/** Cell styles for the Actual Voyage list export. */
	private static class VoyageListExcelStyles {
		XSSFCellStyle title;
		XSSFCellStyle header;
		XSSFCellStyle text;
		XSSFCellStyle center;
		XSSFCellStyle number;
		XSSFCellStyle completed;
		XSSFCellStyle partial;
		XSSFCellStyle pending;
	}

	private static final String[] VOYAGE_LIST_EXCEL_HEADERS = { "Vessel", "Voyage", "Service", "Schedule Start Date",
			"Schedule End Date", "Voyage Status", "Completion Date", "Ops. Status", "Booking Lines", "Loaded", "BL Raised",
			"BL Expected", "Fin. Status", "Freight Invoiced", "Freight To Invoice", "Estimate" };

	private void writeActualVoyageListExcel(String file, List<ActualVoyageHdrBean> voyages,
			Map<String, VoyageProgressRollupBean> progressByVoyage) throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();
		VoyageListExcelStyles styles = new VoyageListExcelStyles();

		// Title: white, centred, Calibri 16 bold dark blue, as the Performance WPR export
		styles.title = workbook.createCellStyle();
		styles.title.setFillForegroundColor(HSSFColor.WHITE.index);
		styles.title.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		styles.title.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		styles.title.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		org.apache.poi.ss.usermodel.Font titleFont = workbook.createFont();
		titleFont.setFontName("Calibri");
		titleFont.setColor(HSSFColor.DARK_BLUE.index);
		titleFont.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		titleFont.setFontHeightInPoints((short) 16);
		styles.title.setFont(titleFont);

		// Header: navy fill (38, 53, 72), Calibri 9 bold white, thin borders, as the Performance WPR export
		styles.header = workbook.createCellStyle();
		styles.header.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		styles.header.setBorderRight(XSSFCellStyle.BORDER_THIN);
		styles.header.setBorderTop(XSSFCellStyle.BORDER_THIN);
		styles.header.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		styles.header.setFillForegroundColor(new org.apache.poi.xssf.usermodel.XSSFColor(new java.awt.Color(38, 53, 72)));
		styles.header.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		styles.header.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		styles.header.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		styles.header.setWrapText(true);
		org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
		headerFont.setFontName("Calibri");
		headerFont.setColor(HSSFColor.WHITE.index);
		headerFont.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		headerFont.setFontHeightInPoints((short) 9);
		styles.header.setFont(headerFont);

		// Body: Calibri 10, thin borders; statuses coloured green / orange / red like the WPR profit-loss figures
		styles.text = voyageListBodyStyle(workbook, XSSFCellStyle.ALIGN_LEFT, HSSFColor.BLACK.index, false);
		styles.center = voyageListBodyStyle(workbook, XSSFCellStyle.ALIGN_CENTER, HSSFColor.BLACK.index, false);
		styles.number = voyageListBodyStyle(workbook, XSSFCellStyle.ALIGN_RIGHT, HSSFColor.BLACK.index, false);
		styles.number.setDataFormat(workbook.createDataFormat().getFormat("#,##0"));
		styles.completed = voyageListBodyStyle(workbook, XSSFCellStyle.ALIGN_CENTER, HSSFColor.GREEN.index, true);
		styles.partial = voyageListBodyStyle(workbook, XSSFCellStyle.ALIGN_CENTER, HSSFColor.ORANGE.index, true);
		styles.pending = voyageListBodyStyle(workbook, XSSFCellStyle.ALIGN_CENTER, HSSFColor.RED.index, true);

		List<ActualVoyageHdrBean> own = new ArrayList<>();
		List<ActualVoyageHdrBean> thirdParty = new ArrayList<>();
		for (ActualVoyageHdrBean voyage : voyages) {
			if ("T".equals(voyage.getThirdParty())) {
				thirdParty.add(voyage);
			} else {
				own.add(voyage);
			}
		}
		String generatedOn = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date());
		addActualVoyageListSheet(workbook, "Own", "ACTUAL VOYAGE - OWN", generatedOn, own, progressByVoyage, styles);
		addActualVoyageListSheet(workbook, "Third Party", "ACTUAL VOYAGE - THIRD PARTY", generatedOn, thirdParty,
				progressByVoyage, styles);

		File out = new File(file);
		if (out.exists()) {
			out.delete();
		}
		FileOutputStream stream = new FileOutputStream(out);
		try {
			workbook.write(stream);
		} finally {
			stream.close();
		}
	}

	private void addActualVoyageListSheet(XSSFWorkbook workbook, String sheetName, String title, String generatedOn,
			List<ActualVoyageHdrBean> voyages, Map<String, VoyageProgressRollupBean> progressByVoyage,
			VoyageListExcelStyles styles) {
		String[] headers = VOYAGE_LIST_EXCEL_HEADERS;
		XSSFSheet sheet = workbook.createSheet(sheetName);

		// Title over rows 0-1, then a navy band on row 2, as the Performance WPR export
		Cell titleCell = sheet.createRow(0).createCell(0);
		titleCell.setCellValue(title);
		titleCell.setCellStyle(styles.title);
		sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 1, 0, headers.length - 1));

		Row bandRow = sheet.createRow(2);
		for (int col = 0; col < headers.length; col++) {
			Cell bandCell = bandRow.createCell(col);
			bandCell.setCellValue(col == 0 ? voyages.size() + (voyages.size() == 1 ? " voyage" : " voyages") + ", generated on " + generatedOn : "");
			bandCell.setCellStyle(styles.header);
		}
		sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(2, 2, 0, headers.length - 1));

		Row headerRow = sheet.createRow(3);
		headerRow.setHeightInPoints(28);
		for (int col = 0; col < headers.length; col++) {
			Cell cell = headerRow.createCell(col);
			cell.setCellValue(headers[col]);
			cell.setCellStyle(styles.header);
		}

		int rowIndex = 4;
		for (ActualVoyageHdrBean voyage : voyages) {
			VoyageProgressRollupBean progress = progressByVoyage.get(voyage.getVoyageId());
			Row row = sheet.createRow(rowIndex++);
			int col = 0;
			voyageListTextCell(row, col++, voyage.getVesselName(), styles.text);
			voyageListTextCell(row, col++, voyage.getVoyageId(), styles.text);
			voyageListTextCell(row, col++, voyage.getSectorName(), styles.text);
			voyageListTextCell(row, col++, voyage.getActualStartDate(), styles.center);
			voyageListTextCell(row, col++, voyage.getActualEndDate(), styles.center);
			voyageListTextCell(row, col++, voyageStatusLabel(voyage), styles.center);
			voyageListTextCell(row, col++, formatCompletionDate(voyage.getCompletionDate()), styles.center);
			if (progress == null) {
				// No port calls, so no progress roll-up: the list shows '-' too
				for (; col < headers.length; col++) {
					voyageListTextCell(row, col, null, styles.center);
				}
				continue;
			}
			voyageListTextCell(row, col++, progressStatusLabel(progress.getOpsStatus()), progressStatusStyle(progress.getOpsStatus(), styles));
			voyageListNumberCell(row, col++, progress.getBookedTotal(), styles.number);
			voyageListNumberCell(row, col++, progress.getLoadedTotal(), styles.number);
			voyageListNumberCell(row, col++, progress.getBlCreatedTotal(), styles.number);
			voyageListNumberCell(row, col++, progress.getBlExpectedTotal(), styles.number);
			voyageListTextCell(row, col++, progressStatusLabel(progress.getFinStatus()), progressStatusStyle(progress.getFinStatus(), styles));
			voyageListNumberCell(row, col++, progress.getInvDoneTotal(), styles.number);
			voyageListNumberCell(row, col++, progress.getInvExpectedTotal(), styles.number);
			voyageListTextCell(row, col, estimateStatusLabel(progress), styles.center);
		}

		sheet.createFreezePane(2, 4);
		if (!voyages.isEmpty()) {
			sheet.setAutoFilter(new org.apache.poi.ss.util.CellRangeAddress(3, rowIndex - 1, 0, headers.length - 1));
		}
		for (int col = 0; col < headers.length; col++) {
			sheet.autoSizeColumn(col);
			sheet.setColumnWidth(col, Math.max(sheet.getColumnWidth(col) + 512, 12 * 256));
		}
	}

	private static XSSFCellStyle voyageListBodyStyle(XSSFWorkbook workbook, short align, short fontColor, boolean bold) {
		XSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		style.setBorderRight(XSSFCellStyle.BORDER_THIN);
		style.setBorderTop(XSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		style.setAlignment(align);
		style.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		org.apache.poi.ss.usermodel.Font font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 10);
		font.setColor(fontColor);
		font.setBoldweight(bold ? org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD : org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_NORMAL);
		style.setFont(font);
		return style;
	}

	private static void voyageListTextCell(Row row, int col, String value, XSSFCellStyle style) {
		Cell cell = row.createCell(col);
		cell.setCellValue(value == null || value.trim().isEmpty() ? "-" : value.trim());
		cell.setCellStyle(style);
	}

	private static void voyageListNumberCell(Row row, int col, int value, XSSFCellStyle style) {
		Cell cell = row.createCell(col);
		cell.setCellValue(value);
		cell.setCellStyle(style);
	}

	/** Same rule as the Voyage Status column on the list page. */
	private static String voyageStatusLabel(ActualVoyageHdrBean voyage) {
		if ("Close".equals(voyage.getStatus())) {
			return "Closed";
		}
		java.util.Date now = new java.util.Date();
		java.util.Date end = parseVoyageListDate(voyage.getActualEndDate());
		boolean completed = (voyage.getCompletionDate() != null && !voyage.getCompletionDate().trim().isEmpty())
				|| (end != null && end.before(now));
		if (completed) {
			return "Completed";
		}
		java.util.Date start = parseVoyageListDate(voyage.getActualStartDate());
		return start != null && start.after(now) ? "Scheduled" : "Ongoing";
	}

	private static java.util.Date parseVoyageListDate(String value) {
		if (value == null || value.trim().isEmpty()) {
			return null;
		}
		try {
			return new SimpleDateFormat("dd/MM/yyyy HH:mm").parse(value.trim());
		} catch (java.text.ParseException e) {
			return null;
		}
	}

	private static String formatCompletionDate(String value) {
		if (value == null || value.trim().isEmpty()) {
			return null;
		}
		try {
			return new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(value.trim()));
		} catch (java.text.ParseException e) {
			return value;
		}
	}

	private static String progressStatusLabel(String code) {
		if ("C".equals(code)) {
			return "Completed";
		}
		if ("A".equals(code)) {
			return "Partial";
		}
		return "Pending";
	}

	private static XSSFCellStyle progressStatusStyle(String code, VoyageListExcelStyles styles) {
		if ("C".equals(code)) {
			return styles.completed;
		}
		if ("A".equals(code)) {
			return styles.partial;
		}
		return styles.pending;
	}

	/** Same wording as the list page: estimate lines posted out of those with an amount. */
	private static String estimateStatusLabel(VoyageProgressRollupBean progress) {
		String code = progress.getEstimateStatus();
		if ("N".equals(code)) {
			return "Not created";
		}
		String count = progress.getEstLinesTotal() > 0 ? " " + progress.getEstPostedTotal() + "/" + progress.getEstLinesTotal() : "";
		if ("C".equals(code)) {
			return "Posted" + count;
		}
		if ("A".equals(code)) {
			return "Partially posted" + count;
		}
		return "Not posted" + count;
	}
	
	@RequestMapping("/save")
	public @ResponseBody ActualVoyageResultBean save(@RequestBody FeedbackActualVoyageBean feedbackData)
			throws CustomException {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			actualVoyageResultBean= actualVoyageService.saveFeedback(feedbackData);
			actualVoyageResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;
	}
	
	@RequestMapping(value="/getQuantity")
	public @ResponseBody ActualVoyageHdrBean getQuantity(@RequestParam ("voyageId") String voyageId) {
		ActualVoyageHdrBean actualvoyagebean =new ActualVoyageHdrBean();
		try{
			
			actualvoyagebean=actualVoyageService.getQuantity(voyageId);
		}catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return actualvoyagebean;
		
	}
	
	@RequestMapping("/getEditList")
	public @ResponseBody FeedbackActualVoyageBean getEditList(@RequestParam("voyageId") String voyageId) throws CustomException {
		FeedbackActualVoyageBean feedbackActualVoyageBean = new FeedbackActualVoyageBean();
		try {
			feedbackActualVoyageBean = actualVoyageService.getEditList(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return feedbackActualVoyageBean;
	}
	@RequestMapping("/getvoyagecount")
	public @ResponseBody FeedbackActualVoyageBean getvoyagecount(@RequestParam("voyageId") String voyageId) throws CustomException {
		FeedbackActualVoyageBean feedbackActualVoyageBean = new FeedbackActualVoyageBean();
		try {
			feedbackActualVoyageBean = actualVoyageService.getvoyagecount(voyageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return feedbackActualVoyageBean;
	}
	
	@RequestMapping("/saveopsremarks")
	public @ResponseBody ActualVoyageResultBean saveopsremarks(@RequestBody ActualVoyageDtlBean  bean) throws CustomException {

		ActualVoyageResultBean ResultBean;
		
		try {

			ResultBean = new ActualVoyageResultBean();

			ResultBean = actualVoyageService.saveDtl(bean);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return ResultBean;

	}

	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public ActualVoyageResultBean getexportExcel(@RequestBody ActualVoyageHdrBean actualVoyageHdrBean, String voyageId) throws Exception {
		ActualVoyageResultBean ResultBean = new ActualVoyageResultBean();
		List<ActualVoyageDtlBean> actualVoyageList = new ArrayList<>();
		//ResultBean.setSuccess(false);
		try {
			System.out.println(actualVoyageHdrBean.getVoyageId());
			actualVoyageList = actualVoyageService.getopsremarks(actualVoyageHdrBean, voyageId);
			excelExport(ConfigurationProps.exportFilesPath, actualVoyageList, actualVoyageHdrBean);
			ResultBean.setSuccess(true);
			/*
			 * // actualVoyageService.excellexport(actualVoyageList,
			 * ConfigurationProps.exportFilesPath); if (actualVoyageList.size()
			 * > 0) { ResultBean.setSuccess(true); //String fileName =
			 * ConfigurationProps.exportFilesPath + "/OPS_Remarks.xls"; String
			 * fileName = "F:\\uploads\\OPS_Remarks.xls";
			 * System.out.println(fileName); WritableWorkbook workbook =
			 * jxl.Workbook.createWorkbook(new File(fileName)); //
			 * workbook.createSheet("Report", 0); WritableSheet excelSheet =
			 * workbook.createSheet("Report", 0); workbook.write();
			 * workbook.close(); try (OutputStream os = new
			 * FileOutputStream(fileName)) { List<String> headers =
			 * Arrays.asList("VOYAGE","PORT","ACTUAL ETA/ARRIVED","ETB/BERTHED",
			 * "ETA/SAILED","DIS Moves","Load Moves","TTL Moves","Port Stay"
			 * ,"Berth Prod.","OPERATIONAL REMARKS"); Context context = new
			 * Context(); context.putVar("Details", actualVoyageList);
			 * SimpleExporter exporter = new SimpleExporter();
			 * 
			 * exporter.gridExport(headers, actualVoyageList,
			 * "voyageId1,fromPort,actualArrival,actualBerthing,actualDeparture,disMoves,loadMoves,ttlMoves,portStay,berthProd,remarks",
			 * os);
			 * 
			 * } catch (Exception e) { } } else { ResultBean.setSuccess(false);
			 * ResultBean.setErrorMessage("No Data Available!"); }
			 */
			//}
			} catch (Exception e) {
			e.printStackTrace();
			//ResultBean.setSuccess(false);
			//ResultBean.setErrorMessage(e.getMessage());
		}
		return ResultBean;
	}

	private void excelExport(String exportFilesPath, List<ActualVoyageDtlBean> actualVoyageList, ActualVoyageHdrBean actualVoyageHdrBean) {
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle my_style = wb.createCellStyle();
			XSSFCellStyle my_style1 = wb.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			//font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setBold( true );
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font1 = wb.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			//font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setBold( true );
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFSheet sheet = wb.createSheet("OPS REMARKS");
			sheet.setZoom(4, 5);
			sheet.setFitToPage(true);
			sheet.createFreezePane(0, 1);

			PrintSetup pst = sheet.getPrintSetup();

			XSSFCellStyle style8 = wb.createCellStyle();
			style8.setWrapText(true);
			style8.setDataFormat(wb.createDataFormat().getFormat("0.00"));
			style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			XSSFCellStyle style11 = wb.createCellStyle();
			XSSFFont font11 = wb.createFont();
			font11.setColor(IndexedColors.WHITE.getIndex());
			style11.setFont(font11);

			XSSFCellStyle dateCellStyle = wb.createCellStyle();
			XSSFDataFormat dataFormat = wb.createDataFormat();
			short format = dataFormat.getFormat("dd/MM/yyyy HH24:mm");
			 dateCellStyle.setDataFormat(format);
			 SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH24:mm");
			 

				XSSFCreationHelper createHelper = wb.getCreationHelper();
				XSSFCellStyle style9 = wb.createCellStyle();
				style9.setWrapText(true);
				style9.setDataFormat(createHelper.createDataFormat().getFormat("dd/mm/yyyy hh24:mi:ss"));
				
				
				

			Row row1 = sheet.createRow((short) 0);
			Row row2 = sheet.createRow((short) 1);
			
			String string = actualVoyageList.get(0).getVoyageId1();
			String[] parts = string.split("-");
			String vsl = parts[0]; 
			String voy = parts[1];
			
			Cell cell = row1.createCell((short) 0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Vessel Name : " + vsl);
			
			cell = row2.createCell((short) 0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Voyage : " + voy);	
			
			
			Row row = sheet.createRow((short) 2);
			
			cell = row.createCell((short) 0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("VOYAGE");

			cell = row.createCell((short) 1);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PORT");
			
			/*cell = row.createCell((short) 2);
			cell.setCellStyle(my_style1);
			cell.setCellValue("ACTUAL WINDOW");*/

			cell = row.createCell((short) 2);
			cell.setCellStyle(my_style1);
			cell.setCellValue("ACTUAL ETA/ARRIVED");

			cell = row.createCell((short) 3);
			cell.setCellStyle(my_style1);
			cell.setCellValue("ETB/BERTHED");

			cell = row.createCell((short) 4);
			cell.setCellStyle(my_style1);
			cell.setCellValue("ETA/SAILED");
			
			cell = row.createCell((short) 5);
			cell.setCellStyle(my_style1);
			cell.setCellValue("BERTH DELAYS IN DAYS");
			
			cell = row.createCell((short) 6);
			cell.setCellStyle(my_style1);
			cell.setCellValue("BERTH DELAYS IN HRS	");

			cell = row.createCell((short) 7);
			cell.setCellStyle(my_style1);
			cell.setCellValue("DIS MOVES");
			
			cell = row.createCell((short) 8);
			cell.setCellStyle(my_style1);
			cell.setCellValue("DIS TEUS");
			
			cell = row.createCell((short) 9);
			cell.setCellStyle(my_style1);
			cell.setCellValue("DIS TONNAGE");

			cell = row.createCell((short) 10);
			cell.setCellStyle(my_style1);
			cell.setCellValue("LOAD MOVES");
			
			cell = row.createCell((short) 11);
			cell.setCellStyle(my_style1);
			cell.setCellValue("LOAD TEUS");
			
			cell = row.createCell((short) 12);
			cell.setCellStyle(my_style1);
			cell.setCellValue("LOAD TONNAGE");

			cell = row.createCell((short) 13);
			cell.setCellStyle(my_style1);
			cell.setCellValue("TTL MOVES");
			
			cell = row.createCell((short) 14);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PROFOMO MOVES");

			cell = row.createCell((short) 15);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PORT STAY");
			
			cell = row.createCell((short) 16);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PROFOMO PORT STAY");
			
			cell = row.createCell((short) 17);
			cell.setCellStyle(my_style1);
			cell.setCellValue("TOTAL OPS HRS");

			cell = row.createCell((short) 18);
			cell.setCellStyle(my_style1);
			cell.setCellValue("BERTH PROD.");
			
			cell = row.createCell((short) 19);
			cell.setCellStyle(my_style1);
			cell.setCellValue("OFFHIRE DETAILS");
			
			cell = row.createCell((short) 20);
			cell.setCellStyle(my_style1);
			cell.setCellValue("BUNKER LEG WISE BASIS PROFOMA");
			
			cell = row.createCell((short) 21);
			cell.setCellStyle(my_style1);
			cell.setCellValue("BUNKER LEG WISE BASIS ACTUAL");

			cell = row.createCell((short) 22);
			cell.setCellStyle(my_style1);
			cell.setCellValue("OPERATIONAL REMARKS");

			setExcelRows(wb, sheet,actualVoyageHdrBean, actualVoyageList,style8,style9,my_style1,style11);

			for (int colIndex = 0; colIndex < 22; colIndex++) {
				sheet.autoSizeColumn(colIndex);
			}

			writeExcel(wb, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

	}
	
	

	public void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet,ActualVoyageHdrBean actualVoyageHdrBean, List<ActualVoyageDtlBean> actualVoyageList,XSSFCellStyle style8
			,XSSFCellStyle style9,XSSFCellStyle my_style1,XSSFCellStyle style11) {

		int record = 3, sno = 1;
		XSSFCellStyle dateCellStyle = workbook.createCellStyle();
		XSSFDataFormat dataFormat = workbook.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy HH:mm");
		 dateCellStyle.setDataFormat(format);
		 SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		 XSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();
		 String voyage = "";
		 String tempWindowdate="";
		 String nextWindowdate="";
		 String nextWindowdate1="";
		 String tempWindowday="";
		 String value="";
		 
		try {
			
			
			for (ActualVoyageDtlBean bean : actualVoyageList) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);
				
				voyage = bean.getVoyageId1();

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue(bean.getVoyageId1());

				cell1 = row1.createCell((short) 1);
				cell1.setCellValue(bean.getFromPort());
				
				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(dateCellStyle);
				if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getActualArrival()))) {
				cell1.setCellValue(dt1.parse(bean.getActualArrival()));
					//datestyle conversion start //
					XSSFCellStyle dateCellStyle1 = workbook.createCellStyle();
					XSSFDataFormat dataFormat1 = workbook.createDataFormat();
					short format1 = dataFormat1.getFormat("ddd dd mmm yyyy h:mm");
					dateCellStyle1.setDataFormat(format1);
					//datestyle conversion end //
				cell1.setCellStyle(dateCellStyle1);
			
				}else {
					cell1.setCellValue("");
				}

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(dateCellStyle);
				if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getActualBerthing()))) {
				cell1.setCellValue(dt1.parse(bean.getActualBerthing()));
					//datestyle conversion start //
					XSSFCellStyle dateCellStyle1 = workbook.createCellStyle();
					XSSFDataFormat dataFormat1 = workbook.createDataFormat();
					short format1 = dataFormat1.getFormat("ddd dd mmm yyyy h:mm");
					dateCellStyle1.setDataFormat(format1);
					//datestyle conversion end //
				cell1.setCellStyle(dateCellStyle1);
				}else {
					cell1.setCellValue("");
				}
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(dateCellStyle);
				if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getActualDeparture()))) {
				cell1.setCellValue(dt1.parse(bean.getActualDeparture()));
					//datestyle conversion start //
					XSSFCellStyle dateCellStyle1 = workbook.createCellStyle();
					XSSFDataFormat dataFormat1 = workbook.createDataFormat();
					short format1 = dataFormat1.getFormat("ddd dd mmm yyyy h:mm");
					dateCellStyle1.setDataFormat(format1);
					//datestyle conversion end //
				cell1.setCellStyle(dateCellStyle1);
				}else {
					cell1.setCellValue("");
				}
				
				cell1 = row1.createCell((short) 5);
				cell1.setCellValue(bean.getDelayDays());
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellValue(bean.getDelayHrs());

				cell1 = row1.createCell((short) 7);
				cell1.setCellValue(bean.getDisMoves());
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellValue(bean.getDisTeus());
				
				cell1 = row1.createCell((short) 9);
				cell1.setCellValue(bean.getDisTonnage());				

				cell1 = row1.createCell((short) 10);
				cell1.setCellValue(bean.getLoadMoves());
				
				cell1 = row1.createCell((short) 11);
				cell1.setCellValue(bean.getLoadTeus());
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellValue(bean.getLoadTonnage());

				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(style8);
				cell1.setCellFormula("SUM(H" + record + "+K" + record + ")");
				cell1.setCellFormula("IF(ISERROR(SUM(H" + record + "+K" + record + ")),0,SUM(H" + record + "+K" + record + "))");
				
				cell1 = row1.createCell((short) 14);
				cell1.setCellValue(bean.getProformaMoves());

				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(style8);
				cell1.setCellFormula("IF(ISERROR(SUM(E" + record + "-D" + record + ")*24),0,SUM(E" + record + "-D" + record + ")*24)");
				
				cell1 = row1.createCell((short) 16);
				cell1.setCellValue(bean.getOptrnHrs());
				
				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(style8);
				cell1.setCellValue(bean.getTotalOPS());

				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(style8);
				cell1.setCellFormula("IF(ISERROR(SUM(N" + record + "/R" + record + ")),0,SUM(N" + record + "/R" + record + "))");
				
				cell1 = row1.createCell((short) 19);
				
				// get offHire Cost
				
				   OffHireBean offHireBean=new OffHireBean();
				   offHireBean= objOffHireDao.viewOffHire(bean.getVoyageId1(),bean.getPortSequence());
					cell1.setCellValue(offHireBean.getTotalOffHireOPS());
				//
			
				cell1 = row1.createCell((short) 20);
				cell1.setCellValue(bean.getBunkerLegProfoma());
				
				cell1 = row1.createCell((short) 21);
				cell1.setCellValue(offHireBean.getConsumptionOps());	

				cell1 = row1.createCell((short) 22);
				cell1.setCellValue(bean.getRemarks());
				
			}
			
			Double proformaCharterCost = 0.0,fullCharterHireAmount = 0.0,diffCharterCost = 0.0,
					proformaBunkerCost= 0.0, actualBunker = 0.0, diffBunker = 0.0,
					proformaPortCost= 0.0, actualPortCost = 0.0, diffPortCost = 0.0,
					actualOffhireCost= 0.0;
			
			DecimalFormat f = new DecimalFormat("##.00");
			
			List<Map<String, Object>> lCharter = VoyageCostingDAO.getCharterAmt(voyage);
			
			for (Map<String, Object> values : lCharter) {

				 proformaCharterCost = (Double.parseDouble((String.valueOf(values.get("PROFORMA_CHARTER_COST")))));

				 fullCharterHireAmount = (Double.parseDouble((String.valueOf(values.get("full_charter_hire_amount")))));
				
				 diffCharterCost = (Double.parseDouble((String.valueOf(values.get("diff")))));
				 
				 actualOffhireCost = (Double.parseDouble((String.valueOf(values.get("off_hire_charter_amount"))))); 

			}
			
			
			List<Map<String, Object>> lvoyageCosting = VoyageCostingDAO.getbunkerCostStockValues(voyage);
			
			List<Map<String, Object>> lvoyageCosting1 = ActualVoyageDAO.getActualbunkerCostStockValues(voyage);
			
			for (Map<String, Object> values : lvoyageCosting) {

				proformaBunkerCost = (Double.parseDouble((String.valueOf(values.get("FO_RVBUNKER_COST"))))) + (Double.parseDouble((String.valueOf(values.get("GO_RVBUNKER_COST"))))) +
									 (Double.parseDouble((String.valueOf(values.get("lsmgo_rvbunker_cost"))))) + (Double.parseDouble((String.valueOf(values.get("vlsfo_rvbunker_cost")))));
				

			}
			
			for (Map<String, Object> values : lvoyageCosting1) {

				actualBunker = (Double.parseDouble((String.valueOf(values.get("actual_bunker")))));
				
				actualPortCost = (Double.parseDouble((String.valueOf(values.get("net_port_cost")))));
				
			}
			
		String a = f.format(proformaBunkerCost - actualBunker);
		
		diffBunker = Double.parseDouble(a);
		
		
		
		List<Map<String, Object>> list = VoyageCostingDAO.getTeusMtyLadenVal(voyage);
		
		for (Map<String, Object> values : list) {

			proformaPortCost = (Double.parseDouble((String.valueOf(values.get("PROFORMA_TOATAL_COST")))));

		}
			
		String b = f.format(proformaPortCost - actualPortCost);
		
		diffPortCost = Double.parseDouble(b);
		
//			if(actualVoyageList.size() == record){
				
				Row row1 = excelSheet.createRow((short) record+2);
				
				Cell cell2 = row1.createCell((short) 1);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Profomo Charter Hire");
				
				cell2 = row1.createCell((short) 3);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Profomo Bunker Cost");
				
				cell2 = row1.createCell((short) 5);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Profomo Port Cost");
				
				
				Row row2 = excelSheet.createRow((short) record+3);
				
				cell2 = row2.createCell((short) 1);
				cell2.setCellValue("USD "+proformaCharterCost);
				
				cell2 = row2.createCell((short) 3);
				cell2.setCellValue("USD "+proformaBunkerCost);
				
				cell2 = row2.createCell((short) 5);
				cell2.setCellValue("USD "+proformaPortCost);
				
				
				Row row3 = excelSheet.createRow((short) record+5);

				cell2 = row3.createCell((short) 1);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Actual Charter Hire");
				
				cell2 = row3.createCell((short) 3);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Actual Bunker Cost");
				
				cell2 = row3.createCell((short) 5);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Actual Port Cost");
				
				cell2 = row3.createCell((short) 7);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Actual Offhire Cost");
				
				Row row4 = excelSheet.createRow((short) record+6);

				cell2 = row4.createCell((short) 1);
				cell2.setCellValue("USD "+fullCharterHireAmount);
				
				cell2 = row4.createCell((short) 3);
				cell2.setCellValue("USD "+actualBunker);
				
				cell2 = row4.createCell((short) 5);
				cell2.setCellValue("USD "+actualPortCost);
				
				cell2 = row4.createCell((short) 7);
				cell2.setCellValue("USD "+actualOffhireCost);
				
				Row row5 = excelSheet.createRow((short) record+8);

				cell2 = row5.createCell((short) 1);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Difference");
				
				cell2 = row5.createCell((short) 3);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Difference");
				
				cell2 = row5.createCell((short) 5);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Difference");
				
				cell2 = row5.createCell((short) 7);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Difference");
				
				Row row6 = excelSheet.createRow((short) record+9);

				cell2 = row6.createCell((short) 1);
				cell2.setCellStyle(style8);
				cell2.setCellValue("USD "+diffCharterCost);
				
				cell2 = row6.createCell((short) 3);
				cell2.setCellValue("USD "+diffBunker);
				
				cell2 = row6.createCell((short) 5);
				cell2.setCellValue("USD "+diffPortCost);
				
				cell2 = row6.createCell((short) 7);
				cell2.setCellValue("USD "+actualOffhireCost);
				
	//		}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static String writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		//filePath = "F:\\uploads";
		String l_str_file_out = filePath + "/OPS_Remarks.xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				System.out.println(file.getName() + " is deleted");
			} else {
				System.out.println("delete failed");
			}

			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return l_str_file_out;
	}
	
	
	//Actual window new report start //
	
	@RequestMapping(value = "/actualWindowExportExcel", method = RequestMethod.POST)
	public ActualVoyageResultBean getactualWindowExportExcel(@RequestBody ActualVoyageHdrBean actualVoyageHdrBean, String voyageId) throws Exception {
		ActualVoyageResultBean ResultBean = new ActualVoyageResultBean();
		List<ActualVoyageHdrBean> actualWindowList = new ArrayList<>();
		try {
			System.out.println(actualVoyageHdrBean.getVoyageId());
			actualWindowList = actualVoyageService.getactualWindow(actualVoyageHdrBean, voyageId);
			
			actualWindowExportExcel(ConfigurationProps.exportFilesPath, actualWindowList, actualVoyageHdrBean);
			ResultBean.setSuccess(true);
			} catch (Exception e) {
			e.printStackTrace();
		}
		return ResultBean;
	}

	private void actualWindowExportExcel(String exportFilesPath, List<ActualVoyageHdrBean> actualWindowList, ActualVoyageHdrBean actualVoyageHdrBean) {
		
		
		String Formcode = "F3639";
		String Exporttype=".xlsx";
		String ExportName="Actual_Window_Report";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle my_style = wb.createCellStyle();
			XSSFCellStyle my_style1 = wb.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			font.setColor(HSSFColor.YELLOW.index);
			//font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setBold( true );
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font1 = wb.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.BLACK.index);
			//font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setBold( true );
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFSheet sheet = wb.createSheet("SECTOR BASED ACTUAL WINDOW");
			sheet.setZoom(4, 5);
			sheet.setFitToPage(true);
			sheet.createFreezePane(0, 1);

			PrintSetup pst = sheet.getPrintSetup();

			XSSFCellStyle style8 = wb.createCellStyle();
			style8.setWrapText(true);
			style8.setDataFormat(wb.createDataFormat().getFormat("0.00"));
			style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			XSSFCellStyle style11 = wb.createCellStyle();
			XSSFFont font11 = wb.createFont();
			font11.setColor(IndexedColors.WHITE.getIndex());
			style11.setFont(font11);

			XSSFCellStyle dateCellStyle = wb.createCellStyle();
			XSSFDataFormat dataFormat = wb.createDataFormat();
			short format = dataFormat.getFormat("dd/MM/yyyy HH24:mm");
			 dateCellStyle.setDataFormat(format);
			 SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH24:mm");
			 

				XSSFCreationHelper createHelper = wb.getCreationHelper();
				XSSFCellStyle style9 = wb.createCellStyle();
				style9.setWrapText(true);
				style9.setDataFormat(createHelper.createDataFormat().getFormat("dd/mm/yyyy hh24:mi:ss"));
				
				
				

			Row row1 = sheet.createRow((short) 0);
			Row row2 = sheet.createRow((short) 1);
			
			String string = actualVoyageHdrBean.getVoyageId();
			String[] parts = string.split("-");
			String vsl = parts[0]; 
			String voy = parts[1];
			
			Cell cell = row1.createCell((short) 0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Vessel Name : " + vsl);
			
			cell = row2.createCell((short) 0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Voyage : " + voy);	
			
			
			Row row = sheet.createRow((short) 2);
			
			cell = row.createCell((short) 0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("VOYAGE");
			
			cell = row.createCell((short) 1);
			cell.setCellStyle(my_style1);
			cell.setCellValue("SERVICE");

			cell = row.createCell((short) 2);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PORT");
			
			cell = row.createCell((short) 3);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PORT SEQUENCE");
			
			cell = row.createCell((short) 4);
			cell.setCellStyle(my_style1);
			cell.setCellValue("ACTUAL WINDOW");

			
			setExcelActualWindowRows(wb, sheet,actualVoyageHdrBean, actualWindowList,style8,style9,my_style1,style11);

			for (int colIndex = 0; colIndex < 5; colIndex++) {
				sheet.autoSizeColumn(colIndex);
			}

			writeExcelActualWindow(wb, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

	}
	
	

	public void setExcelActualWindowRows(XSSFWorkbook workbook, XSSFSheet excelSheet,ActualVoyageHdrBean actualVoyageHdrBean, List<ActualVoyageHdrBean> actualWindowList,XSSFCellStyle style8
			,XSSFCellStyle style9,XSSFCellStyle my_style1,XSSFCellStyle style11) {

		int record = 3, sno = 1;
		XSSFCellStyle dateCellStyle = workbook.createCellStyle();
		XSSFDataFormat dataFormat = workbook.createDataFormat();
		short format = dataFormat.getFormat("yyyy-MM-dd HH:mm:ss");
		 dateCellStyle.setDataFormat(format);
		 SimpleDateFormat dt1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		 XSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();
			
		try {
			
			
			for (ActualVoyageHdrBean bean : actualWindowList) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);
				
				//String voyage = actualVoyageHdrBean.getVoyageId();

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue(actualVoyageHdrBean.getVoyageId()); 
				
				cell1 = row1.createCell((short) 1);
				cell1.setCellValue(bean.getService());

				cell1 = row1.createCell((short) 2);
				cell1.setCellValue(bean.getPol());
				
				cell1 = row1.createCell((short) 3);
				cell1.setCellValue(bean.getPolSequence());
				

				cell1 = row1.createCell((short) 4);
				if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getEtbdt()))) {
					cell1.setCellValue(dt1.parse(bean.getEtbdt()));
						//datestyle conversion start //
						XSSFCellStyle dateCellStyle1 = workbook.createCellStyle();
						XSSFDataFormat dataFormat1 = workbook.createDataFormat();
						short format1 = dataFormat1.getFormat("ddd dd mmm yyyy h:mm");
						dateCellStyle1.setDataFormat(format1);
						//datestyle conversion end //
					cell1.setCellStyle(dateCellStyle1);
					}else {
							cell1.setCellValue("");
						}
				
				
				
		}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static String writeExcelActualWindow(XSSFWorkbook myWorkBook, String filePath) {
		//filePath = "F:\\uploads";
		String l_str_file_out = filePath + "/Actual_Window_Report.xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				System.out.println(file.getName() + " is deleted");
			} else {
				System.out.println("delete failed");
			}

			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return l_str_file_out;
	}

	//Actual window new report end //
	
	@RequestMapping("/saveUnlockRemPendingWPR")
	public @ResponseBody ActualVoyageResultBean saveUnlockRemPendingWPR(@RequestBody ActualVoyageHdrBean objBean) {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		try {
			actualVoyageResultBean= actualVoyageService.saveUnlockRemPendingWPR(objBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actualVoyageResultBean;
	}
	
	@RequestMapping("/getWPRApprovedVoyage")
	public ActualVoyageResultBean getWPRApprovedVoyage() throws Exception {
		ActualVoyageResultBean actualVoyageResultBean = new ActualVoyageResultBean();
		try {
			actualVoyageResultBean = actualVoyageService.getWPRApprovedVoyage();
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3833","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}
	
}
	
