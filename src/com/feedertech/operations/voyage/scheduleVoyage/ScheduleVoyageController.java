package com.feedertech.operations.voyage.scheduleVoyage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.mis.balanceToLoadReport.BalanceToLoadReportResultBean;
import com.feedertech.salesmktg.quotation.QuotationBean;

@RestController
@RequestMapping(value = "/voyage/scheduleVoyage")
public class ScheduleVoyageController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ScheduleVoyageController.class);

	@Autowired
	private ScheduleVoyageService scheduleVoyageService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ymlEdiPath;

	@RequestMapping(value = "/getScheduleVoyageList", method = RequestMethod.POST)
	public ScheduleVoyageResultBean getScheduleVoyageList(@RequestBody String formCode) throws Exception {
		String voyageId = "";
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		System.out.println(formCode);
		try {
			scheduleVoyageResultBean.setScheduleVoyageMainList(scheduleVoyageService.getScheduleVoyageList(voyageId, formCode));
			scheduleVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0108", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return scheduleVoyageResultBean;
	}
	
	@RequestMapping(value = "/getScheduleVoyageSearch", method = RequestMethod.POST)
	public ScheduleVoyageResultBean getScheduleVoyageSearch(@RequestBody ScheduleVoyageResultBean scheduleVoyageResultBean) throws Exception {
		String voyageId = "";
				try {
			scheduleVoyageResultBean.setScheduleVoyageMainList(scheduleVoyageService.getScheduleVoyageSearch(scheduleVoyageResultBean));
			scheduleVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0108", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return scheduleVoyageResultBean;
	}
	

	@RequestMapping("/getVesselList")
	public ScheduleVoyageResultBean getVesselList(@RequestParam("formCode") String formCode) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VesselScheduleBean> vesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			vesselList = scheduleVoyageService.getVesselList(formCode);
			scheduleVoyageResultBean.setVesselList(vesselList);
			scheduleVoyageResultBean.setUserCompany(userDetails.getCompanyCode());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}
	
	@RequestMapping("/getVesselListforIMR")
	public ScheduleVoyageResultBean getVesselListforIMR(@RequestParam("cycleCode") String cycleCode) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VesselScheduleBean> vesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			vesselList = scheduleVoyageService.getVesselListforIMR(cycleCode);
			scheduleVoyageResultBean.setVesselList(vesselList);
			scheduleVoyageResultBean.setUserCompany(userDetails.getCompanyCode());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}
	

	@RequestMapping("/getVessel")
	public ScheduleVoyageResultBean getVessel(@RequestParam("formCode") String formCode, @RequestParam("sectorId") String sectorId) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VesselScheduleBean> vesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			vesselList = scheduleVoyageService.getVessel(formCode,sectorId);
			scheduleVoyageResultBean.setVesselList(vesselList);
			scheduleVoyageResultBean.setUserCompany(userDetails.getCompanyCode());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}
	
	@RequestMapping(value = "/getSector", method = RequestMethod.POST)
	public List<Object> getSector(@RequestParam(value = "vessel_code") String vesselCode) throws Exception {
		List<Object> list = new ArrayList<>();
		List<SelectivityBean> portList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int voyageLength = 0;
		try {
			portList = scheduleVoyageService.getSectorList(vesselCode, userDetails.getCompanyCode());
			voyageLength = scheduleVoyageService.getVoyageLength(vesselCode);
			list.add(portList);
			list.add(voyageLength);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return list;
	}
	
	@RequestMapping(value = "/getEmployeeEmail", method = RequestMethod.GET)
	public ScheduleVoyageResultBean getEmail( @RequestParam(value = "service_code") String serviceCode) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<EmployeeBean> agentList = new ArrayList<>();
		try {			
			agentList = scheduleVoyageService.getEmail(serviceCode);

			scheduleVoyageResultBean.setAgentList(agentList);

		
		} catch (Exception e) {
			e.printStackTrace();
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}

	@RequestMapping(value = "/getPort", method = RequestMethod.POST)
	public ScheduleVoyageResultBean getPort(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "speed") String speed,
			@RequestParam(value="flag") String flag) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> planPortList = null;
		int voyageScheduleDtlLength = 0;
		String lastActualVoyageId = "";
		String lastActualEts = "";
		String actulaVoyageIds="";
		List<EmployeeBean> agentList = new ArrayList<>();
		try {
			portList = scheduleVoyageService.getPortList(serviceCode);
			planPortList = scheduleVoyageService.getVoyagePortList(vesselCode, serviceCode);
			scheduleVoyageResultBean.setPortList(portList);
			scheduleVoyageResultBean.setPlanPortList(planPortList);
			actualVoyageScheduleDtlList = scheduleVoyageService.getActualVoyageDtlList(vesselCode, serviceCode,flag);
			if (actualVoyageScheduleDtlList.size() > 0) {
				lastActualVoyageId = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getVoyageId();
				lastActualEts = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getEts();
			}
			for(VoyageScheduleDtlBean objOfActualVoyage : actualVoyageScheduleDtlList){
					actulaVoyageIds+="'"+objOfActualVoyage.getVesselCode().trim().concat(objOfActualVoyage.getVoyageId().trim())+"',";
			}
			if(!actulaVoyageIds.isEmpty())
				actulaVoyageIds=actulaVoyageIds.substring(0,actulaVoyageIds.lastIndexOf(","));
			
			voyageScheduleDtlList = scheduleVoyageService.getVoyageScheduleDtlList(vesselCode, serviceCode, portList, speed,
					actualVoyageScheduleDtlList.size(), lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
			voyageScheduleDtlLength = scheduleVoyageService.getVoyageDtlLength(vesselCode, serviceCode);
			agentList = scheduleVoyageService.getAgentList(portList, vesselCode, serviceCode);
			scheduleVoyageResultBean.setVoyageScheduleDtlList(voyageScheduleDtlList);
			scheduleVoyageResultBean.setActualVoyageScheduleDtlList(actualVoyageScheduleDtlList);
			scheduleVoyageResultBean.setAgentList(agentList);

			scheduleVoyageResultBean.setVoyageDtlLength(voyageScheduleDtlLength);
			scheduleVoyageResultBean.setActualVoyageLength(actualVoyageScheduleDtlList.size());
			scheduleVoyageResultBean.setTerminalList(scheduleVoyageService.getTerminalList());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public ScheduleVoyageResultBean saveScheduleVoyage(@RequestBody ScheduleVoyageResultBean scheduleVoyageResultBean, HttpServletRequest request)
			throws Exception {
		ScheduleVoyageResultBean result = new ScheduleVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean isServiceExist=scheduleVoyageService.checkServiceExist(scheduleVoyageResultBean.getVesselScheduleList(),userDetails.getCompanyCode());
			scheduleVoyageResultBean.getVesselScheduleList().setUserId(userDetails.getUserId());
//			if(isServiceExist){
			result = scheduleVoyageService.saveScheduleVoyage(scheduleVoyageResultBean);
//			}else{
//				String serviceLocation=scheduleVoyageService.getLocationOfService(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode());
//				result.setSuccess(false);
//				result.setMessage(serviceLocation+" Service Can't Be Added.");
//			}
		} catch (Exception e) {
			if(e.getMessage() != null && (result.getMessage() == null || result.getMessage().isEmpty())){
				result.setMessage(e.getMessage());
			}
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public boolean exportExcel(@RequestBody ScheduleVoyageResultBean scheduleVoyageResultBean, HttpServletRequest request) throws Exception {
		boolean result = false;
		try {
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			String imagePath = request.getServletContext().getRealPath("/MARSALINER/img");
			scheduleVoyageService.excelExport(scheduleVoyageResultBean, filePath,imagePath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}
	
	
	@RequestMapping(value = "/exportExcelIMR", method = RequestMethod.POST)
	public boolean exportExcelIMR(@RequestBody ScheduleVoyageResultBean scheduleVoyageResultBean, HttpServletRequest request) throws Exception {
		boolean result = false;
		try {
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			String imagePath = request.getServletContext().getRealPath("/MARSALINER/img");
			scheduleVoyageService.excelExportIMR(scheduleVoyageResultBean, filePath,imagePath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/schedulemail", method = RequestMethod.POST)
	public boolean schedulemail(@RequestBody ScheduleVoyageResultBean scheduleVoyageResultBean, HttpServletRequest request) throws Exception {
		boolean result = false;
		try {
		
			scheduleVoyageService.schedulemail(scheduleVoyageResultBean,request);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}
	
	
	@RequestMapping(value = "/exportExcelNew", method = RequestMethod.POST)
	public boolean exportExcelNew(@RequestParam(value = "serviceId") String serviceCode,
			@RequestParam(value = "vesselId") String vesselCode, HttpServletRequest request) throws Exception {
		boolean result = false;
		try {
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			String imagePath = request.getServletContext().getRealPath("/MARSALINER/img");
			if ("IMR".equalsIgnoreCase(serviceCode)) {
				scheduleVoyageService.exportExcelNew(vesselCode,serviceCode, filePath,imagePath);
				}
				else {
					scheduleVoyageService.exportExcelNew1(vesselCode,serviceCode, filePath,imagePath);
		}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}
	
	
	@RequestMapping(value = "/exportExcelBulk", method = RequestMethod.POST)
	public boolean exportExcelBulk(HttpServletRequest request) throws Exception {

	    boolean result = false;

	    try {

	        String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
	        String imagePath = request.getServletContext().getRealPath("/MARSALINER/img");

	        scheduleVoyageService.exportExcelBulkServiceWise(filePath, imagePath);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}
	
	@RequestMapping(value = "/getIMRbasedSchedule", method = RequestMethod.POST)
	public ScheduleVoyageResultBean getIMRbasedSchedule( @RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "cycle_code") String Cycle, @RequestParam(value = "speed") String speed,
			@RequestParam(value="flag") String flag ) throws Exception {

		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> planPortList = null;
		int voyageScheduleDtlLength = 0;
		String lastActualVoyageId = "";
		String lastActualEts = "";
		String actulaVoyageIds="";
		List<EmployeeBean> agentList = new ArrayList<>();
		try {
			List<String> vesselCodes = scheduleVoyageService.toList(vesselCode);
			List<String> serviceCodes = scheduleVoyageService.toList(serviceCode);
			List<String> CycleCodes = scheduleVoyageService.toList(Cycle);
			
			portList = scheduleVoyageService.getPortList(serviceCode);
			planPortList = scheduleVoyageService.getVoyagePortList(vesselCode, serviceCode);
			scheduleVoyageResultBean.setPortList(portList);
			scheduleVoyageResultBean.setPlanPortList(planPortList);
			actualVoyageScheduleDtlList = scheduleVoyageService.getActualVoyageDtlList1(vesselCodes, serviceCodes,flag);
			if (actualVoyageScheduleDtlList.size() > 0) {
				lastActualVoyageId = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getVoyageId();
				lastActualEts = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getEts();
			}
			for(VoyageScheduleDtlBean objOfActualVoyage : actualVoyageScheduleDtlList){
					actulaVoyageIds+="'"+objOfActualVoyage.getVesselCode().trim().concat(objOfActualVoyage.getVoyageId().trim())+"',";
			}
			if(!actulaVoyageIds.isEmpty())
				actulaVoyageIds=actulaVoyageIds.substring(0,actulaVoyageIds.lastIndexOf(","));
			
			voyageScheduleDtlList = scheduleVoyageService.getIMRbasedSchedule(vesselCodes , serviceCodes ,CycleCodes, portList, speed,
					actualVoyageScheduleDtlList.size(), lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
			voyageScheduleDtlLength = scheduleVoyageService.getVoyageDtlLength(vesselCode, serviceCode);
			agentList = scheduleVoyageService.getAgentList2(portList, serviceCode);
			scheduleVoyageResultBean.setVoyageScheduleDtlList(voyageScheduleDtlList);
			scheduleVoyageResultBean.setActualVoyageScheduleDtlList(actualVoyageScheduleDtlList);
			scheduleVoyageResultBean.setAgentList(agentList);

			scheduleVoyageResultBean.setVoyageDtlLength(voyageScheduleDtlLength);
			scheduleVoyageResultBean.setActualVoyageLength(actualVoyageScheduleDtlList.size());
			scheduleVoyageResultBean.setTerminalList(scheduleVoyageService.getTerminalList());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	
		
	}

	@RequestMapping(value = "/getDistance", method = RequestMethod.POST)
	public VoyageScheduleDtlBean getDistance(@RequestParam(value = "fromPort") String fromPort, @RequestParam(value = "toPort") String toPort,@RequestParam(value = "serviceCode") String serviceCode) throws Exception {
		VoyageScheduleDtlBean dtlBean=new VoyageScheduleDtlBean();
		try {
			dtlBean = scheduleVoyageService.getDistance(fromPort, toPort,serviceCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return dtlBean;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public boolean deleteVoyage(@RequestBody VoyageScheduleDtlBean voyageScheduleDtlBean) throws Exception {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			result = scheduleVoyageService.deleteVoyage(voyageScheduleDtlBean, userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/deleteVoyage", method = RequestMethod.POST)
	public ScheduleVoyageResultBean deleteVoyage(@RequestParam("voyageId") String voyageId,@RequestParam("service") String service) throws Exception {
		ScheduleVoyageResultBean rb = new ScheduleVoyageResultBean();
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			voyageId = voyageId.replaceAll(" ", "");
			result = scheduleVoyageService.deleteVoyageByVoyageId(voyageId,service,userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		rb.setSuccess(result);
		return rb;
	}

	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public ScheduleVoyageResultBean approve(@RequestParam(value = "vessel_code") String vesselCode, @RequestParam(value = "service_code") String serviceCode)
			throws Exception {
		boolean status = false;
		ScheduleVoyageResultBean resultBean=new ScheduleVoyageResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			status = scheduleVoyageService.approve(vesselCode, serviceCode, userDetails.getUserId());
			resultBean.setSuccess(status);
		} catch (Exception e) {
			if(e.getMessage() != null && (resultBean.getMessage() == null || resultBean.getMessage().isEmpty())){
				resultBean.setMessage(e.getMessage());
			}
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping(value = "/sendMail", method = RequestMethod.POST)
	public boolean sendMail( @RequestBody Map<String, Object> req, HttpServletRequest request) throws Exception {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		  ObjectMapper mapper = new ObjectMapper();
		 List<EmployeeBean> employeeList =mapper.convertValue( req.get("employeeList"), new TypeReference<List<EmployeeBean>>() {} );

		VoyageScheduleDtlBean scheduleVoyageResultBean = mapper.convertValue(  req.get("vesselHeader"),  VoyageScheduleDtlBean.class);
		
		try {
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			result = scheduleVoyageService.sendMail(employeeList,scheduleVoyageResultBean, filePath, userDetails.getEmail());
			if (result) {
				scheduleVoyageService.insertAgentDtl(employeeList, userDetails.getUserId());
			}
		} catch (Exception e) {

		}
		return result;
	}
	
	@RequestMapping(value = "/sendMailIMR", method = RequestMethod.POST)
	public boolean sendMailIMR(@RequestBody Map<String, Object> req, HttpServletRequest request) throws Exception {
	    boolean result = false;
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    ObjectMapper mapper = new ObjectMapper();
	    
	    List<EmployeeBean> employeeList = mapper.convertValue(req.get("employeeList"), new TypeReference<List<EmployeeBean>>() {});
	    
	    String serviceCode = (String) req.get("serviceCode");
	    
//	    List<VoyageScheduleDtlBean> combinedData = mapper.convertValue(req.get("combinedData"), new TypeReference<List<VoyageScheduleDtlBean>>() {});

	    try {
	        String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
	        // Call the new IMR-specific service method
	        result = scheduleVoyageService.sendMailIMR(employeeList, serviceCode, filePath, userDetails.getEmail());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return result;
	}
	
	@RequestMapping(value = "/sendMailHorizontal", method = RequestMethod.POST)
	public boolean sendMailHorizontal( @RequestBody Map<String, Object> req, HttpServletRequest request) throws Exception {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		  ObjectMapper mapper = new ObjectMapper();
		 List<EmployeeBean> employeeList =mapper.convertValue( req.get("employeeList"), new TypeReference<List<EmployeeBean>>() {} );

		VoyageScheduleDtlBean scheduleVoyageResultBean = mapper.convertValue(  req.get("vesselHeader"),  VoyageScheduleDtlBean.class);
		
		try {
			String path=ConfigurationProps.exportFilesPath;
			result = scheduleVoyageService.sendMailHorizontal(employeeList,scheduleVoyageResultBean, path, userDetails.getEmail());
		
		} catch (Exception e) {

		}
		return result;
	}

	@RequestMapping(value = "/getVesselName", method = RequestMethod.POST)
	public VesselScheduleBean getVesselName(@RequestBody String vesselCode) throws Exception {
		VesselScheduleBean vesselScheduleBean = new VesselScheduleBean();
		try {
			vesselScheduleBean.setVesselName(scheduleVoyageService.getVesselName(vesselCode));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return vesselScheduleBean;
	}

	@RequestMapping(value = "/deleteWholeVoyage", method = RequestMethod.POST)
	public boolean deleteWholeVoyage(@RequestBody VoyageScheduleDtlBean voyageScheduleDtlBean) throws Exception {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			result = scheduleVoyageService.deleteWholeVoyage(voyageScheduleDtlBean, userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/checkglvoyage", method = RequestMethod.POST)
	public boolean checkglvoyage(@RequestBody VoyageScheduleDtlBean voyageScheduleDtlBean) throws Exception {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			result = scheduleVoyageService.checkglvoyage(voyageScheduleDtlBean, userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/vesselScheduleEDI", method = RequestMethod.GET)
	public ScheduleVoyageResultBean getScheduleVoyageList(@RequestParam(value = "vessel_code") String vesselCode, 
			@RequestParam(value = "service_code") String serviceCode, HttpServletRequest request) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		String filePath = request.getServletContext().getRealPath("/assets/edi");
		try {
			scheduleVoyageResultBean.setVesselList(scheduleVoyageService.getVesselVoyageList(vesselCode, serviceCode));
			scheduleVoyageService.generateVesselScheduleEdiDocument(scheduleVoyageResultBean, filePath);
			scheduleVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}
	
	@RequestMapping(value="/uploadFile")
	public ScheduleVoyageResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String actionFlag){
		ScheduleVoyageResultBean resultBean =new ScheduleVoyageResultBean();
		System.out.println("************************************");
		try{
			if(!file.isEmpty()){
				String fileName=file.getOriginalFilename();
				if(fileName.endsWith("xls") || fileName.endsWith("xlsx")){
					resultBean=scheduleVoyageService.uploadFile(file);
				}else{
					resultBean.setMessage("Wrong File Format.");
				}
			}else{
				resultBean.setMessage("File Empty.");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/vesselScheduleYMLEDI", method = RequestMethod.GET)
	public ScheduleVoyageResultBean generateEDIforYML(@RequestParam(value = "vessel_code") String vesselCode, 
			@RequestParam(value = "service_code") String serviceCode, HttpServletRequest request) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		try {
			scheduleVoyageResultBean.setVesselList(scheduleVoyageService.getYMLVesselVoyageList(vesselCode, serviceCode));
			scheduleVoyageResultBean.setVesselCode(vesselCode);
			scheduleVoyageResultBean.setServiceCode(serviceCode);
			String fileName = scheduleVoyageService.generateInvoicYMLEdiTextDocument(scheduleVoyageResultBean, ymlEdiPath);
			scheduleVoyageResultBean.setFileName(fileName);
			scheduleVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}
	
	@RequestMapping(value = "/vesselScheduleTRNSMREDI", method = RequestMethod.GET)
	public ScheduleVoyageResultBean vesselScheduleTRNSMREDI(@RequestParam(value = "voyageNo") String voyageNo , HttpServletRequest request) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		try {
			scheduleVoyageResultBean.setVesselScheduleList(scheduleVoyageService.getTRANSMAREDIList(voyageNo));
			String fileName = scheduleVoyageService.generateTransmarEdiTextDocument(scheduleVoyageResultBean, ymlEdiPath);
			scheduleVoyageResultBean.setFileName(fileName);
			scheduleVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}
	
	
	@RequestMapping("/viewReport")
	public @ResponseBody ScheduleVoyageResultBean viewReport(@RequestParam ("vesselId") String vessel,@RequestParam("serviceId") String service) throws Exception {
		ScheduleVoyageResultBean rBean = new ScheduleVoyageResultBean();
		try {
			rBean.setScheduleVoyageMainList(scheduleVoyageService.viewReport(vessel,service));
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return rBean;
	}
	
	
	@RequestMapping("/getServiceList")
	public @ResponseBody List<Object> getServiceList(@RequestParam ("vesselId") String vessel) throws Exception {
		List<Object> list = new ArrayList<>();
		List<SelectivityBean> portList = new ArrayList<>();
		try {
			portList = scheduleVoyageService.getServiceList(vessel);
			list.add(portList);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	
	@RequestMapping("/getCycleList")
	public @ResponseBody List<SelectivityBean> getCycleList(@RequestParam("serviceId") String service) throws Exception {
	    
	    List<SelectivityBean> cycleList = new ArrayList<>();
	    try {
	        cycleList = scheduleVoyageService.getCycleList(service);
	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	    
	    return cycleList;
	}
	
	@RequestMapping("/getService")
	public @ResponseBody List<Object> getService() throws Exception {
		List<Object> list = new ArrayList<>();
		List<SelectivityBean> portList = new ArrayList<>();
		try {
			portList = scheduleVoyageService.getService();
			list.add(portList);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	@RequestMapping(value = "/updateIMRSchedule", method = RequestMethod.POST)
	public @ResponseBody ScheduleVoyageResultBean updateIMRSchedule(@RequestBody List<VoyageScheduleDtlBean> beanList) {
	    ScheduleVoyageResultBean result = new ScheduleVoyageResultBean();
	    boolean allSuccessful = true;
	    StringBuilder errorMessages = new StringBuilder();

	    try {
	        if (beanList != null && !beanList.isEmpty()) {
	            for (VoyageScheduleDtlBean bean : beanList) {
	                ScheduleVoyageResultBean serviceResult = scheduleVoyageService.updateIMRSchedule(bean);
	                
	                if (!serviceResult.isSuccess()) {
	                    allSuccessful = false;
	                    if (serviceResult.getMessage() != null) {
	                        errorMessages.append(serviceResult.getMessage()).append("; ");
	                    }
	                }
	            }
	            
	            result.setSuccess(allSuccessful);
	            if (!allSuccessful) {
	                result.setMessage("Some records failed to update: " + errorMessages.toString());
	            } else {
	                result.setMessage("All schedules updated successfully.");
	            }
	        } else {
	            result.setSuccess(false);
	            result.setMessage("No data received to update.");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        result.setSuccess(false);
	        result.setMessage("System error: " + e.getMessage());
	    }

	    return result;
	}
	
	
	@RequestMapping(value = "/getEmailByService")
	public ScheduleVoyageResultBean getIMRbasedSchedule( @RequestParam(value = "service_code") String serviceCode ) throws Exception {

		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		List<EmployeeBean> agentList = new ArrayList<>();
		try {
			List<String> serviceCodes = scheduleVoyageService.toList(serviceCode);
			
			portList = scheduleVoyageService.getPortList(serviceCode);
			scheduleVoyageResultBean.setPortList(portList);
			agentList = scheduleVoyageService.getAgentList2(portList, serviceCode);

			scheduleVoyageResultBean.setAgentList(agentList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	
		
	}
	
}