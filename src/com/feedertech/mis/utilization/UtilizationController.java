package com.feedertech.mis.utilization;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping("app/utilization")
@Component("utilization")
public class UtilizationController {

	@Autowired
	UtilizationService utilizationService;

	@Value("${files.tempfiles.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${files.tempfiles.serverPath}")
	private String getFileServerPath;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getVesselList")
	public UtilizationResultBean getVesselList(){
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		utilizationResultBean.setVesselList(utilizationService.getLoadingVesselList());
		return utilizationResultBean;
	}
	
	
	@RequestMapping("/getVoyageList")
	public UtilizationResultBean getVoyageList(@RequestParam(value="vesselId") String vesselId, @RequestParam(value="sector") String serviceId){
		
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		try {
		
		utilizationResultBean.setChartBean(utilizationService.getVoyageList(vesselId,serviceId));
		utilizationResultBean.setSuccess(true);
		
		
		}catch(Exception e) {
			
			
		}
		
		return utilizationResultBean;
	}
	
	@RequestMapping("/getServiceVoyageList")
	public UtilizationResultBean getServiceVoyageList(@RequestParam(value="serviceId") String serviceId){
		
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		try {
		
		utilizationResultBean.setVesselList(utilizationService.getServiceVoyageList(serviceId));
		utilizationResultBean.setSuccess(true);
		
		
		}catch(Exception e) {
			
			
		}
		
		return utilizationResultBean;
	}

	@RequestMapping("/vesselPerfChartData")
	public UtilizationResultBean vesselPerfChartData(@RequestParam(value="vesselId") String vesselId,@RequestParam(value="slotId") String slotId){
		
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		try {
		
		utilizationResultBean.setChartBean(utilizationService.getVesselPerformance(vesselId,slotId));
		utilizationResultBean.setSuccess(true);
		
		
		}catch(Exception e) {
			
			
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3507","","SUBMIT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return utilizationResultBean;
	}
	
	@RequestMapping("/getPortWiseLoadDetails")
	public UtilizationResultBean vesselPerfChartData(@RequestParam(value="voyageId") String voyageId,@RequestParam(value="port") String port,@RequestParam(value="portSeq")int portSeq){
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		utilizationResultBean.setChartBean(utilizationService.getPortWiseReportDetails(voyageId,port,portSeq));
		return utilizationResultBean;
	}
	
	@RequestMapping("/exportExcel")
	public UtilizationResultBean exportExcel(@RequestParam(value="vesselId") String vesselId,@RequestParam(value="slotId") String slotId, HttpServletRequest request) {
		UtilizationResultBean result = new UtilizationResultBean();
		try {
			UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
			utilizationResultBean.setChartBean(utilizationService.getVesselPerformance(vesselId,slotId));
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			result.setSuccess(utilizationService.exportExcel(getFilePropertyUrl, utilizationResultBean.getChartBean().getVoyageList(),vesselId));
			
			if(vesselId.contains(",")) {
				vesselId = "MultiVessel";
			}else {
				vesselId = vesselId.replace("'", "");
			}
			
			result.setMessage(getFileServerPath+"/"+vesselId+"_utillizationReport.xls");
		} catch (Exception e) {
			
		}
		return result;
	}
	
	@RequestMapping("/slotList")
	public @ResponseBody UtilizationResultBean getDropDownList() throws CustomException {
		UtilizationResultBean objResultBean = new UtilizationResultBean();
		objResultBean.setSlotList(utilizationService.getslotList());
		return objResultBean;
	}
	
	@RequestMapping(value = "/utilizationExportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean utilizationExportExcel(@RequestParam(value="vesselId") String vesselId,@RequestParam(value="voyageId") String voyageId, @RequestParam(value="slotId") String slotId, @RequestParam(value="filename") String filename, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = utilizationService.utilizationExportExcel(ConfigurationProps.exportFilesPath, vesselId,voyageId,slotId,filename);
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3507","","UTILIZATION W/ROB");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	@RequestMapping(value = "/performaExportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean performaExportExcel(@RequestParam(value="sectorId") String serviceId,@RequestParam(value="vesselId") String vesselId,@RequestParam(value="voyageId") String voyageId, @RequestParam(value="slotId") String slotId, @RequestParam(value="filename") String filename, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = utilizationService.performaExportExcel(ConfigurationProps.exportFilesPath, serviceId, vesselId,voyageId,slotId,filename);
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3507","","PROFORMA RVC");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
}
