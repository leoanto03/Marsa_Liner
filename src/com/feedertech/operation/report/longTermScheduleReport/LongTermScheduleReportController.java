package com.feedertech.operation.report.longTermScheduleReport;


import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
@Controller

@RequestMapping(value = "app/longTermScheduleReport")
public class LongTermScheduleReportController {
	
	@Autowired
	private LongTermScheduleReportService ObjLongTermScheduleReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
@RequestMapping(value = "/list", method = RequestMethod.POST)
	
	public @ResponseBody List<LongTermScheduleReportBean> getList(@RequestBody LongTermScheduleReportBean list) throws CustomException {
		List<LongTermScheduleReportBean> bean = new ArrayList<>();

		try {
			bean = ObjLongTermScheduleReportService.getList(list);

		} catch (Exception e) {
			
			throw new CustomException();
		}

		return bean;
	}
	

@RequestMapping(value = "/searchonhireDtl", method = RequestMethod.POST)
public @ResponseBody LongTermScheduleReportResultBean searchportDtl(@RequestBody LongTermScheduleReportBean objVesselReportBean) throws Exception {
	LongTermScheduleReportResultBean objVesselReportResultBean = new LongTermScheduleReportResultBean();
	objVesselReportResultBean.setSearchList(ObjLongTermScheduleReportService.searchportDtl(objVesselReportBean));
	objVesselReportResultBean.setSuccess(true);
	return objVesselReportResultBean;
}



@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
public @ResponseBody LongTermScheduleReportResultBean getExcelReportExportList(
		@RequestBody LongTermScheduleReportBean objVesselReportBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	LongTermScheduleReportResultBean objVesselReportResultBean = new LongTermScheduleReportResultBean();

	try {
	
		System.out.println("List Of  fee excel");
		objVesselReportResultBean.setSearchList(ObjLongTermScheduleReportService.searchportDtl(objVesselReportBean));


		ObjLongTermScheduleReportService.excellExport(objVesselReportResultBean, objVesselReportBean,
				ConfigurationProps.exportFilesPath);

		objVesselReportResultBean.setSuccess(true);
	} catch (Exception e) {
		System.out.println(e);

	}
	return objVesselReportResultBean;
}


@RequestMapping("/ExportExcelLongTermSchedule")
public @ResponseBody LongTermScheduleReportResultBean exportExcel(@RequestBody LongTermScheduleReportBean objVesselReportBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	LongTermScheduleReportResultBean ResultBean = new LongTermScheduleReportResultBean();
	try {
		ResultBean= ObjLongTermScheduleReportService.exportExcel(ConfigurationProps.exportFilesPath, objVesselReportBean);
		
		
	} catch (Exception e) {
		////LOGGER.error("Error", e);
	} finally {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3662", "", "Export");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	return ResultBean;
}

@RequestMapping("/ExportExcelLongTermScheduleCons")
public @ResponseBody LongTermScheduleReportResultBean exportExcelConsolidated(@RequestBody LongTermScheduleReportBean objVesselReportBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	LongTermScheduleReportResultBean ResultBean = new LongTermScheduleReportResultBean();
	try {
		ResultBean= ObjLongTermScheduleReportService.exportExcelConsolidated(ConfigurationProps.exportFilesPath, objVesselReportBean);
		
		
	} catch (Exception e) {
		////LOGGER.error("Error", e);
	}
	return ResultBean;
}

@RequestMapping("/ExportExcelHorizontalLongTermSchedule")
public @ResponseBody LongTermScheduleReportResultBean exportExcelHorizontal(@RequestBody LongTermScheduleReportBean objVesselReportBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	LongTermScheduleReportResultBean ResultBean = new LongTermScheduleReportResultBean();
	try {
		ResultBean= ObjLongTermScheduleReportService.exportExcelHorizontal(ConfigurationProps.exportFilesPath, objVesselReportBean);
		
		
	} catch (Exception e) {
		////LOGGER.error("Error", e);
	}
	return ResultBean;
}

@RequestMapping(value = "/ExportExcelVesselPosition", method = RequestMethod.POST)
public @ResponseBody LongTermScheduleReportResultBean exportVesselPosition(@RequestBody LongTermScheduleReportBean objVesselReportBean) {
	LongTermScheduleReportResultBean resultBean = new LongTermScheduleReportResultBean();
	try {
		resultBean = ObjLongTermScheduleReportService.exportVesselPosition(ConfigurationProps.exportFilesPath, objVesselReportBean);
	} catch (Exception e) {
		e.printStackTrace();
		resultBean.setSuccess(false);
		resultBean.setMessage("Error Please Try Again");
	} finally {
		try {
			auditLogDao.auditLogForInsertList(new Object(), "F3662", "", "Export");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	return resultBean;
}

@RequestMapping(value = "/viewReport", method = RequestMethod.POST)
public @ResponseBody java.util.Map<String, Object> viewReport(@RequestBody LongTermScheduleReportBean objVesselReportBean) {
	return ObjLongTermScheduleReportService.viewReport(objVesselReportBean);
}

@RequestMapping(value = "/sendMail", method = RequestMethod.POST)
public @ResponseBody LongTermScheduleReportResultBean sendReportMail(@RequestBody LongTermScheduleReportBean objVesselReportBean) {
	LongTermScheduleReportResultBean resultBean = new LongTermScheduleReportResultBean();
	try {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		resultBean = ObjLongTermScheduleReportService.sendReportMail(ConfigurationProps.exportFilesPath, objVesselReportBean, userDetails.getUserId());
	} catch (Exception e) {
		e.printStackTrace();
		resultBean.setSuccess(false);
		resultBean.setMessage("Mail not sent. Please try again.");
	}
	return resultBean;
}

@RequestMapping("/ExportExcelHorizontalLongTermScheduleCons")
public @ResponseBody LongTermScheduleReportResultBean exportExcelHorizontalConsolidated(@RequestBody LongTermScheduleReportBean objVesselReportBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	LongTermScheduleReportResultBean ResultBean = new LongTermScheduleReportResultBean();
	try {
		ResultBean= ObjLongTermScheduleReportService.exportExcelHorizontalConsolidated(ConfigurationProps.exportFilesPath, objVesselReportBean);
		
		
	} catch (Exception e) {
		////LOGGER.error("Error", e);
	}
	return ResultBean;
}

/*
@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
public @ResponseBody  LongTermScheduleReportBean ExportExcel(@RequestBody LongTermScheduleReportBean reffbean) throws Exception {
// TODO Auto-generated method stub
try {

        List<LongTermScheduleReportBean> list=ObjLongTermScheduleReportService.getList(reffbean);
            if (list.size() == 0) {
	        LongTermScheduleReportBean bean=new LongTermScheduleReportBean();
          list.add(bean);
}
if (list.size() > 0) {
String fileName = ConfigurationProps.exportFilesPath + "/VesselReport.xls";
System.out.println(fileName);
WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
//workbook.createSheet("Report", 0);
WritableSheet excelSheet = workbook.createSheet("Report", 0);
workbook.write();
workbook.close();
try (OutputStream os = new FileOutputStream(fileName)) {
List<String> headers = Arrays.asList("VOYAGE","VESSEL","ARRIVED PORT","PORT SEQUENCE","VESSEL ARRIVED HARBOUR","VESSEL  PILOT SITUATION","ANCHORED","PILOT ON BOARD","BERTHED","BERTH NO","NO OF TUGS",
		"DRAFF FWD",
	    "DRAFF AFT","ETD","SAILING DELAY HOURS","SALING DELAY MIN","SAILING DELAY SEC","VESSEL RELATED DELAY HOURS","VESSEL RELATED DELAY MIN","VESSEL RELATED DELAY SEC",
		"TDR REMARKS","PORTCALL REMARKS","COMMENTS","TUG BERTHING HOURS","ANCHORED AWAY","TUG 1 HOUR","TUG 1 MIN","TUG 2 HOUR","TUG 2 MIN",
		"TUG 3 HOUR","TUG 3 MIN","TUG 4 HOUR","TUG 4 MIN","PILOT AWAY");
Context context = new Context();
context.putVar("subLedger", list);
SimpleExporter exporter = new SimpleExporter();

exporter.gridExport(headers,list,"voyage_id,vessel,to_port,port_sequence,vessel_arrived_harbour,vessel_pilot_station,anchored,pilot_on_board,berthed,berth_no,no_of_tugs,draff_fwd,"
		+ "draff_aft,etd,sailing_delay_hrs,sailing_delay_min,sailing_delay_sec,vessel_related_delay_hrs,vessel_related_delay_min,vessel_related_delay_sec,"
		+ "tdr_remarks,portcall_remarks,comments,tug_berthing_hrs,anchored_away,tug_1_hour,tug_1_min,tug_2_hour,tug_2_min,tug_3_hour,tug_3_min,tug_4_hour,"
		+ "tug_4_min,pilot_away", os);
reffbean.setSuccess(true);

} catch (Exception e) {
	reffbean.setSuccess(false);
}
}
} catch (DataAccessException e) {
e.printStackTrace();
reffbean.setSuccess(false);
} catch (IOException e1) {
e1.printStackTrace();
reffbean.setSuccess(false);
} catch (WriteException e1) {
e1.printStackTrace();
reffbean.setSuccess(false);
}


return reffbean;

}
*/




}
