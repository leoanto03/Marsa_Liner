package com.feedertech.salesmktg.reportBuilder;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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

import com.feedertech.commercial.chartering.charterReport.CharterHireReportBean;
import com.feedertech.commercial.chartering.charterReport.CharterHireReportService;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.reports.sailings.SailingsReportBean;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Controller
@RequestMapping(value = "app/reportBuilder")
public class ReportBuilderController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ReportBuilderController.class);

	@Autowired
	private ReportBuilderService objReportBuilderService;
	
	@Autowired
	private CharterHireReportService objCharterHireReportService;
	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getVesselData")
	public @ResponseBody ReportBuilderResultBean getVesselData(@RequestParam("formCode") String formCode) throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setHeaderList(XmlDomParser.getReportHeader(context, "reportBuilder.xml"));
			objBean.setlReportBuilderBean(objReportBuilderService.getVesselData(formCode));
			objBean.setGroupHeaderList(XmlDomParser.getReportHeader(context, "reportBuilderGroupHeader.xml"));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	
	
	@RequestMapping("/getVoyageData")
	public @ResponseBody ReportBuilderResultBean getVoyageData(@RequestBody String vessel) throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getVoyageData(vessel));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getLocationData")
	public @ResponseBody ReportBuilderResultBean getLocationData() throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getLocationData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getActivityData")
	public @ResponseBody ReportBuilderResultBean getActivityData() throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getActivityData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getPortData")
	public @ResponseBody ReportBuilderResultBean getPortData() throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getPortData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getCostCenterData")
	public @ResponseBody ReportBuilderResultBean getCostCenterData() throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getCostCenterData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getServiceData")
	public @ResponseBody ReportBuilderResultBean getServiceData() throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getServiceData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getSlotData")
	public @ResponseBody ReportBuilderResultBean getSlotData() throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getSlotData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getCustomerData")
	public @ResponseBody ReportBuilderResultBean getCustomerData() throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.getCustomerData());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/viewReport")
	public @ResponseBody ReportBuilderResultBean viewReport(@RequestBody ReportBuilderBean reportBuilderBean) throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();
		try {
			objBean.setlReportBuilderBean(objReportBuilderService.viewReport(reportBuilderBean));
			System.out.println("Report List Size::" + objBean.getlReportBuilderBean().size());
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/excelExport")
	public @ResponseBody ReportBuilderResultBean getExcelExportList(@RequestBody CharterHireReportBean reportBuilderBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();

		try {
			System.out.println("Sailing report excel");
			List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();

			// objWeeklyPerformances =
			// weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj.getSelectedDate());
			// objWeeklyPerformances.setSelectedDate(weeklyPerformanceBeanObj.getSelectedDate());
			objReportBuilderService.excellExport(objCharterHireReportService.viewReport(reportBuilderBean), reportBuilderBean,
					ConfigurationProps.exportFilesPath);
			objBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping(value = "/excelExportNew")
	public @ResponseBody ReportBuilderResultBean getExcelExportListNew(@RequestBody ReportBuilderBean reportBuilderBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ReportBuilderResultBean objBean = new ReportBuilderResultBean();

		try {
			System.out.println("Sailing report excel");
			List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();

			// objWeeklyPerformances =
			// weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj.getSelectedDate());
			// objWeeklyPerformances.setSelectedDate(weeklyPerformanceBeanObj.getSelectedDate());
			objReportBuilderService.excellExportNew(objReportBuilderService.viewReport(reportBuilderBean), reportBuilderBean,
					ConfigurationProps.exportFilesPath);
			objBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0294", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}
@RequestMapping(value = "/list", method = RequestMethod.POST)
	
	public @ResponseBody List<ReportBuilderBean> getList(@RequestBody ReportBuilderBean list) throws CustomException {
		List<ReportBuilderBean> bean = new ArrayList<>();

		try {
			bean = objReportBuilderService.getList(list);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return bean;
	}
	@RequestMapping(value = "/excel", method = RequestMethod.POST)
	public @ResponseBody ReportBuilderBean ExportExcel(@RequestBody ReportBuilderBean reffbean) throws Exception {
	// TODO Auto-generated method stub
	try {

	List<ReportBuilderBean> list=objReportBuilderService.getList(reffbean);
	if (list.size() == 0) {
		ReportBuilderBean bean=new ReportBuilderBean();
	list.add(bean);
	}
	if (list.size() > 0) {
	String fileName = ConfigurationProps.exportFilesPath + "/CharterHireRateReport.xls";
	System.out.println(fileName);
	WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
	//workbook.createSheet("Report", 0);
	WritableSheet excelSheet = workbook.createSheet("Report", 0);
	workbook.write();
	workbook.close();
	try (OutputStream os = new FileOutputStream(fileName)) {
	List<String> headers = Arrays.asList("VESSEL","CHARTER CODE","FROM DATE","TO DATE","ON HIRE DATE","CHARTER HIRE AMOUNT","JV CHARTER HIRE AMOUNT" , "TOTAL CHARGES" ,"COMMISSION", "COMMUNICATION","LASHING" );
	Context context = new Context();
	context.putVar("subLedger", list);
	SimpleExporter exporter = new SimpleExporter();

	exporter.gridExport(headers,list,"vesselCode,charterCode,fromDate,toDate,onhireDate,charterAmount,jvAmount,totalcharges,commission,communication,lashing", os);
	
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
