package com.feedertech.salesmktg.btlreports;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.master.prePlanCalen.PrePlanBean;
import com.feedertech.master.prePlanCalen.PrePlanResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryService;
import com.feedertech.operations.voyage.scheduleVoyage.EmployeeBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageResultBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageService;
import com.feedertech.operations.voyage.scheduleVoyage.VesselScheduleBean;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestService;
import com.feedertech.finance.controlscreen.customer.CustomerMasterService;
import com.feedertech.common.model.CustomerMasterResultBean;

@RestController
@RequestMapping(value = "btl/Reports")
public class BtlReportsController {

	@Autowired
	private BtlReportsService btlreportsservice;

	@Autowired
	private CustomerMasterService customerMasterService;

	@Autowired
	private ScheduleVoyageService scheduleVoyageService;
	
	@Autowired
	private BookingRequestService bookingRequestService;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	ServletContext context;
	
	@Autowired
	private LoadingSummaryService objLoadingSummaryService;

	@Value("${file.upload.serverPath}")
	private String uploadFileSrvPath;

	@Value("${file.upload.absolutePath}")
	private String uploadFileAbsPath;

	@RequestMapping(value = "/getVesselDetails", method = RequestMethod.POST)
	public BtlReportsResultBean getPort(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "speed") String speed,
			@RequestParam(value = "flag") String flag) throws Exception {
		BtlReportsResultBean btlreportsresultbean = new BtlReportsResultBean();
		try {
			List<BtLReportsBean> portList = null;

			portList = btlreportsservice.getVoyagePortList(vesselCode, serviceCode);
			btlreportsresultbean.setlBtlReports(portList);
			btlreportsresultbean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return btlreportsresultbean;
	}

	@RequestMapping(value = "/getVoyageList")
	@ResponseBody
	public BtlReportsResultBean getVoyageList(@RequestParam("vesselCode") String vesselCode,
			@RequestParam("serviceCode") String serviceCode) {

		BtlReportsResultBean result = new BtlReportsResultBean();
		try {

			List<VesselDetailsBean> voyageList = btlreportsservice.getVoyageListByVesselService(vesselCode,
					serviceCode);

			result.setVoyageList(voyageList);
			result.setSuccess(true);
		} catch (Exception e) {
			result.setSuccess(false);
		}
		return result;
	}

	@RequestMapping(value = "/getPerfomancetraker", method = RequestMethod.POST)
	public BtlReportsResultBean getPort1ew(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "voyage") String voyageIds,
			@RequestParam(value = "speed") String speed, @RequestParam(value = "flag") String flag) throws Exception {

		BtlReportsResultBean btlReportsResultBean = new BtlReportsResultBean();

		List<BtLReportsBean> btlExistingList = new ArrayList<>();
		String existingIds = "";
		String remainingIds = "";

		String[] requestedVoyages = voyageIds.split(",");
		for (String v : requestedVoyages) {
			String trimmedV = v.trim();
			existingIds += trimmedV + ",";

		}
		btlExistingList = btlreportsservice.getPerfomancetraker(vesselCode, serviceCode, existingIds);

		btlReportsResultBean.setVoyageScheduleDtlList(btlExistingList);

		return btlReportsResultBean;

	}

	@RequestMapping(value = "/getPort", method = RequestMethod.POST)
	public BtlReportsResultBean getPort1(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "voyage") String voyageIds,
			@RequestParam(value = "speed") String speed, @RequestParam(value = "flag") String flag) throws Exception {
		BtlReportsResultBean btlReportsResultBean = new BtlReportsResultBean();
		List<BtLReportsBean> portList = new ArrayList<>();
		List<BtLReportsBean> voyageScheduleDtlList = new ArrayList<>();
		List<BtLReportsBean> actualVoyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> planPortList = null;
		List<BtLReportsBean> btlExistingList = new ArrayList<>();

		int voyageScheduleDtlLength = 0;
		String lastActualVoyageId = "";
		String lastActualEts = "";
		String actulaVoyageIds = "";
		List<EmployeeBean> agentList = new ArrayList<>();
		try {
			portList = btlreportsservice.getPortList(serviceCode);
			planPortList = scheduleVoyageService.getVoyagePortList(vesselCode, serviceCode);
			btlReportsResultBean.setPortList(portList);
			btlReportsResultBean.setPlanPortList(planPortList);

			List<String> foundInBtl = btlreportsservice.getExistingVoyageIds(vesselCode, serviceCode, voyageIds);

			String existingIds = "";
			String remainingIds = "";

			String[] requestedVoyages = voyageIds.split(",");
			for (String v : requestedVoyages) {
				String trimmedV = v.trim();
				if (foundInBtl.contains(trimmedV)) {
					existingIds += trimmedV + ",";
				} else {
					remainingIds += trimmedV + ",";
				}
			}

			// Clean trailing commas
			if (!existingIds.isEmpty())
				existingIds = existingIds.substring(0, existingIds.lastIndexOf(","));
			if (!remainingIds.isEmpty())
				remainingIds = remainingIds.substring(0, remainingIds.lastIndexOf(","));

			// 2. Fetch the SAVED data for existing IDs
			if (!existingIds.isEmpty()) {
				btlExistingList = btlreportsservice.getBtlReportData(vesselCode, serviceCode, existingIds);
			}

			// 3. Perform original logic for REMAINING IDs
			if (!remainingIds.isEmpty()) {
				// Use the last record of btlExistingList to chain the dates correctly
				if (!btlExistingList.isEmpty()) {
					lastActualVoyageId = btlExistingList.get(btlExistingList.size() - 1).getVoyageId();
					lastActualEts = btlExistingList.get(btlExistingList.size() - 1).getEts();
				}

				// Keep old variable names for the original logic flow
				actualVoyageScheduleDtlList = btlreportsservice.getActualVoyageDtlList(vesselCode, serviceCode, flag,
						remainingIds);

				// Update chaining again if actualVoyageScheduleDtlList found something
				if (actualVoyageScheduleDtlList.size() > 0) {
					lastActualVoyageId = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1)
							.getVoyageId();
					lastActualEts = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getEts();
				}

				for (BtLReportsBean objOfActualVoyage : actualVoyageScheduleDtlList) {
					actulaVoyageIds += "'"
							+ objOfActualVoyage.getVesselCode().trim().concat(objOfActualVoyage.getVoyageId().trim())
							+ "',";
				}
				if (!actulaVoyageIds.isEmpty())
					actulaVoyageIds = actulaVoyageIds.substring(0, actulaVoyageIds.lastIndexOf(","));

				voyageScheduleDtlList = btlreportsservice.getVoyageScheduleDtlList(vesselCode, serviceCode, portList,
						speed, (btlExistingList.size() + actualVoyageScheduleDtlList.size()), lastActualVoyageId,
						lastActualEts, flag, actulaVoyageIds, remainingIds);
			}

			btlExistingList.addAll(actualVoyageScheduleDtlList);
			btlReportsResultBean.setActualVoyageScheduleDtlList(btlExistingList);
			btlReportsResultBean.setVoyageScheduleDtlList(voyageScheduleDtlList);

			voyageScheduleDtlLength = scheduleVoyageService.getVoyageDtlLength(vesselCode, serviceCode);
			agentList = btlreportsservice.getAgentList(portList, vesselCode, serviceCode);
			btlReportsResultBean.setAgentList(agentList);

			btlReportsResultBean.setVoyageDtlLength(voyageScheduleDtlLength);
			btlReportsResultBean.setActualVoyageLength(actualVoyageScheduleDtlList.size());
			btlReportsResultBean.setTerminalList(scheduleVoyageService.getTerminalList());
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return btlReportsResultBean;
	}

	@RequestMapping(value = "/getPort1", method = RequestMethod.POST)
	public BtlReportsResultBean getPort2(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "speed") String speed,
			@RequestParam(value = "flag") String flag) throws Exception {
		BtlReportsResultBean btlReportsResultBean = new BtlReportsResultBean();
		List<BtLReportsBean> portList = new ArrayList<>();
		List<BtLReportsBean> voyageScheduleDtlList = new ArrayList<>();
		List<BtLReportsBean> actualVoyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> planPortList = null;
		List<BtLReportsBean> btlExistingList = new ArrayList<>();

		int voyageScheduleDtlLength = 0;
		String lastActualVoyageId = "";
		String lastActualEts = "";
		String actulaVoyageIds = "";
		List<EmployeeBean> agentList = new ArrayList<>();
		try {
			portList = btlreportsservice.getPortList(serviceCode);
			planPortList = scheduleVoyageService.getVoyagePortList(vesselCode, serviceCode);
			btlReportsResultBean.setPortList(portList);
			btlReportsResultBean.setPlanPortList(planPortList);

			voyageScheduleDtlLength = scheduleVoyageService.getVoyageDtlLength(vesselCode, serviceCode);
			agentList = btlreportsservice.getAgentList(portList, vesselCode, serviceCode);
			btlReportsResultBean.setAgentList(agentList);
			btlReportsResultBean.setVoyageDtlLength(voyageScheduleDtlLength);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return btlReportsResultBean;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public BtlReportsResultBean save(@RequestBody BtlReportsResultBean btlreportsresultbean, HttpServletRequest request)
			throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		try {

			result = btlreportsservice.save(btlreportsresultbean);

			if (result.isSuccess()) {
				result.setMessage("Record saved successfully.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
		}
		return result;
	}

	@RequestMapping(value = "/saveperfomancetraker", method = RequestMethod.POST)
	public BtlReportsResultBean saveperfomancetraker(@RequestBody BtlReportsResultBean btlreportsresultbean,
			HttpServletRequest request) throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		try {

			result = btlreportsservice.saveperfomancetraker(btlreportsresultbean);

			if (result.isSuccess()) {
				result.setMessage("Record saved successfully.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
		}
		return result;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public BtlReportsResultBean update(@RequestBody BtlReportsResultBean btlreportsresultbean,
			HttpServletRequest request) throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		try {

			result = btlreportsservice.update(btlreportsresultbean);

			if (result.isSuccess()) {
				result.setMessage("Record updated successfully.");
			} else {
				result.setMessage("Update failed: " + result.getMessage());
			}

		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
		}
		return result;
	}

	@RequestMapping(value = "/updatePTR", method = RequestMethod.POST)
	public BtlReportsResultBean updatePTR(@RequestBody BtlReportsResultBean btlreportsresultbean,
			HttpServletRequest request) throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		try {

			result = btlreportsservice.updatePTR(btlreportsresultbean);

			if (result.isSuccess()) {
				result.setMessage("Record updated successfully.");
			} else {
				result.setMessage("Update failed: " + result.getMessage());
			}

		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
		}
		return result;
	}

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public @ResponseBody BtlReportsResultBean getList() throws CustomException {

		BtlReportsResultBean resultBean = new BtlReportsResultBean();

		try {
			resultBean = btlreportsservice.getList(new BtlReportsResultBean());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@RequestMapping(value = "/trackerlist", method = RequestMethod.GET)
	public @ResponseBody BtlReportsResultBean trackerlist() throws CustomException {

		BtlReportsResultBean resultBean = new BtlReportsResultBean();

		try {
			resultBean = btlreportsservice.trackerlist(new BtlReportsResultBean());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}
	
	@RequestMapping(value = "/Noonlist", method = RequestMethod.GET)
	public @ResponseBody NoonReportEntryResultBean  getNoonList(
			@RequestParam(value = "fromDate", required = false) String fromDate,
			@RequestParam(value = "toDate", required = false) String toDate,
			@RequestParam(value = "vesselCode", required = false) String vesselCode) throws CustomException {

		NoonReportEntryResultBean  resultBean = new NoonReportEntryResultBean ();

		try {
			resultBean = btlreportsservice.getNoonList(new NoonReportEntryResultBean (), fromDate, toDate, vesselCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	/** Vessels that have filed at least one noon report - drives the list filter. */
	@RequestMapping(value = "/NoonVesselList", method = RequestMethod.GET)
	public @ResponseBody NoonReportEntryResultBean getNoonVesselList() throws CustomException {

		NoonReportEntryResultBean resultBean = new NoonReportEntryResultBean();

		try {
			resultBean = btlreportsservice.getNoonVesselList();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	/** One day off the list screen, in the ships' own noon report form. */
	@RequestMapping(value = "/exportNoonReportDayExcel", method = RequestMethod.POST)
	public @ResponseBody NoonReportEntryResultBean exportNoonReportDayExcel(
			@RequestParam(value = "entryId", required = false) String entryId, HttpServletRequest request) {

		NoonReportEntryResultBean resultBean = new NoonReportEntryResultBean();
		try {
			if (entryId == null || entryId.trim().isEmpty()) {
				resultBean.setSuccess(false);
				resultBean.setMessage("No noon report selected.");
				return resultBean;
			}

			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			String fileName = btlreportsservice.exportNoonReportDayExcel(entryId.trim(), filePath);

			if (fileName == null) {
				resultBean.setSuccess(false);
				resultBean.setMessage("Noon report not found.");
				return resultBean;
			}

			resultBean.setFilePath(fileName);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("Error generating Excel report: " + e.getMessage());
		}
		return resultBean;
	}

	/**
	 * Noon report export for the selected period, in the ships' own workbook
	 * format: one sheet per day, oldest first.
	 */
	@RequestMapping(value = "/exportNoonReportExcel", method = RequestMethod.POST)
	public @ResponseBody NoonReportEntryResultBean exportNoonReportExcel(
			@RequestParam(value = "fromDate", required = false) String fromDate,
			@RequestParam(value = "toDate", required = false) String toDate,
			@RequestParam(value = "vesselCode", required = false) String vesselCode, HttpServletRequest request) {

		NoonReportEntryResultBean resultBean = new NoonReportEntryResultBean();
		try {
			if (fromDate == null || fromDate.trim().isEmpty() || toDate == null || toDate.trim().isEmpty()) {
				resultBean.setSuccess(false);
				resultBean.setMessage("Please select both From Date and To Date.");
				return resultBean;
			}

			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			String fileName = btlreportsservice.exportNoonReportExcel(fromDate, toDate, vesselCode, filePath);

			if (fileName == null) {
				resultBean.setSuccess(false);
				resultBean.setMessage("No noon reports found for the selected period.");
				return resultBean;
			}

			resultBean.setFilePath(fileName);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("Error generating Excel report: " + e.getMessage());
		}
		return resultBean;
	}

	/**
	 * The same period as the ships'-format export, laid out for comparison: one
	 * tab per vessel, parameters down and each reported day across, oldest first.
	 */
	@RequestMapping(value = "/exportNoonReportComparisonExcel", method = RequestMethod.POST)
	public @ResponseBody NoonReportEntryResultBean exportNoonReportComparisonExcel(
			@RequestParam(value = "fromDate", required = false) String fromDate,
			@RequestParam(value = "toDate", required = false) String toDate,
			@RequestParam(value = "vesselCode", required = false) String vesselCode, HttpServletRequest request) {

		NoonReportEntryResultBean resultBean = new NoonReportEntryResultBean();
		try {
			if (fromDate == null || fromDate.trim().isEmpty() || toDate == null || toDate.trim().isEmpty()) {
				resultBean.setSuccess(false);
				resultBean.setMessage("Please select both From Date and To Date.");
				return resultBean;
			}

			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			String fileName = btlreportsservice.exportNoonReportComparisonExcel(fromDate, toDate, vesselCode, filePath);

			if (fileName == null) {
				resultBean.setSuccess(false);
				resultBean.setMessage("No noon reports found for the selected period.");
				return resultBean;
			}

			resultBean.setFilePath(fileName);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("Error generating Excel report: " + e.getMessage());
		}
		return resultBean;
	}

	@RequestMapping(value = "/editBTL", method = RequestMethod.POST)
	public BtlReportsResultBean editBTL(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "flag") String flag)
			throws Exception {
		BtlReportsResultBean btlreportsresultbean = new BtlReportsResultBean();
		try {
			List<BtLReportsBean> portList = null;

			portList = btlreportsservice.editBTL(vesselCode, serviceCode);

			if (portList != null && !portList.isEmpty()) {
				// Get the instruction from the first bean in the list
				String instruction = portList.get(0).getInstruction();
				String headerBsa = portList.get(0).getHeaderBsa();
				btlreportsresultbean.setInstruction(instruction);
				btlreportsresultbean.setHeaderBsa(headerBsa);
			}

			btlreportsresultbean.setlBtlReports(portList);
			btlreportsresultbean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return btlreportsresultbean;
	}

	@RequestMapping(value = "/editPTR", method = RequestMethod.POST)
	public BtlReportsResultBean editPTR(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "flag") String flag,@RequestParam(value = "voyageId") String voyageId)
			throws Exception {
		BtlReportsResultBean btlreportsresultbean = new BtlReportsResultBean();
		try {
			List<BtLReportsBean> portList = null;

			portList = btlreportsservice.editPTR(vesselCode, serviceCode,voyageId);
			btlreportsresultbean.setlBtlReports(portList);
			btlreportsresultbean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return btlreportsresultbean;
	}

	@RequestMapping(value = "/searchBTL", method = RequestMethod.POST)
	public BtlReportsResultBean searchBTL(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "port") String port)
			throws Exception {
		BtlReportsResultBean btlreportsresultbean = new BtlReportsResultBean();
		try {
			List<BtLReportsBean> portList = null;

			portList = btlreportsservice.searchBTL(vesselCode, serviceCode, port);

			if (portList != null && !portList.isEmpty()) {
				// Get the instruction from the first bean in the list
				String instruction = portList.get(0).getInstruction();
				String headerBsa = portList.get(0).getHeaderBsa();
				btlreportsresultbean.setInstruction(instruction);
				btlreportsresultbean.setHeaderBsa(headerBsa);
			}

			btlreportsresultbean.setlBtlReports(portList);
			btlreportsresultbean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return btlreportsresultbean;
	}

	@RequestMapping(value = "/viewBTL", method = RequestMethod.POST)
	public BtlReportsResultBean viewBTL(@RequestParam(value = "vessel_code") String vesselCode,
			@RequestParam(value = "service_code") String serviceCode, @RequestParam(value = "flag") String flag)
			throws Exception {
		BtlReportsResultBean btlreportsresultbean = new BtlReportsResultBean();
		try {
			List<BtLReportsBean> portList = null;

			portList = btlreportsservice.viewBTL(vesselCode, serviceCode);
			if (portList != null && !portList.isEmpty()) {
				// Get the instruction from the first bean in the list
				String instruction = portList.get(0).getInstruction();
				btlreportsresultbean.setInstruction(instruction);
			}

			btlreportsresultbean.setlBtlReports(portList);
			btlreportsresultbean.setSuccess(true);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return btlreportsresultbean;
	}

	@RequestMapping(value = "/searchBTLDetails", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean searchInvoiceDtl(@RequestBody BtLReportsBean objQuotationsummaryBean)
			throws Exception {
		BtlReportsResultBean objQuotationsummaryResultBean = new BtlReportsResultBean();
		try {
			objQuotationsummaryResultBean = btlreportsservice.searchInvoiceDtl(objQuotationsummaryBean);
			objQuotationsummaryResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationsummaryResultBean;
	}

	@RequestMapping(value = "/uploadExcel", method = RequestMethod.POST)

	public @ResponseBody BtlReportsResultBean uploadExcel(@RequestParam("file") MultipartFile file) {

		BtlReportsResultBean btlreportsresultbean = new BtlReportsResultBean();

		try {

			btlreportsservice.processExcel(file);

			btlreportsresultbean.setSuccess(true);
			btlreportsresultbean.setMessage("Upload completed");

		} catch (Exception e) {

			e.printStackTrace();
			btlreportsresultbean.setSuccess(false);
			btlreportsresultbean.setMessage("Upload failed: " + e.getMessage());

		}

		return btlreportsresultbean;
	}
	
	@RequestMapping("/getVessel")
	public ScheduleVoyageResultBean getVessel( @RequestParam("sectorId") String sectorId) throws Exception {
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VesselScheduleBean> vesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			vesselList = btlreportsservice.getVessel(sectorId);
			scheduleVoyageResultBean.setVesselList(vesselList);
			scheduleVoyageResultBean.setUserCompany(userDetails.getCompanyCode());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return scheduleVoyageResultBean;
	}
	
	

	@RequestMapping(value = "/getAgentSpecificForecast", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean getForecast(@RequestBody BtLReportsBean objQuotationsummaryBean)
			throws Exception {
		BtlReportsResultBean objQuotationsummaryResultBean = new BtlReportsResultBean();
		try {
			objQuotationsummaryResultBean = btlreportsservice.getForecast(objQuotationsummaryBean);
			objQuotationsummaryResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationsummaryResultBean;
	}
	
	@RequestMapping(value = "/getsearchdata", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean getsearchdata(@RequestBody BtLReportsBean objQuotationsummaryBean)
			throws Exception {
		BtlReportsResultBean objQuotationsummaryResultBean = new BtlReportsResultBean();
		try {
			objQuotationsummaryResultBean = btlreportsservice.getsearchdata(objQuotationsummaryBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationsummaryResultBean;
	}
	

	@RequestMapping("/getListOfDropdowns")
	public @ResponseBody CustomerMasterResultBean getListOfDropdowns() throws Exception {
		CustomerMasterResultBean objCustomerMasterResultBean = new CustomerMasterResultBean();
		objCustomerMasterResultBean.setCountryList(customerMasterService.getCountryList());
		// objCustomerMasterResultBean.setPortList(customerMasterService.getPortList());
		objCustomerMasterResultBean.setCustomerTypeList(btlreportsservice.getCustomerTypeList());
		objCustomerMasterResultBean.setSuccess(true);
		return objCustomerMasterResultBean;
	}

	@RequestMapping("/getcountrybasedport")
	public @ResponseBody CustomerMasterResultBean getcountrybasedport(@RequestParam String country) throws Exception {
		CustomerMasterResultBean objCustomerMasterResultBean = new CustomerMasterResultBean();
		objCustomerMasterResultBean.setPortList(btlreportsservice.getcountrybasedport(country));
		return objCustomerMasterResultBean;
	}

	@RequestMapping(value = "/saveAgentPerformance", method = RequestMethod.POST)
	public BtlReportsResultBean saveAgentPerformance(@RequestBody BtlReportsResultBean btlreportsresultbean,
			HttpServletRequest request) throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		try {
			// Pass the entire bean containing the List<ForeCastDtlBean> to the service
			result = btlreportsservice.saveAgentPerformance(btlreportsresultbean);

			if (result.isSuccess()) {
				result.setMessage("Forecast records saved successfully.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage(e.getMessage());
		}
		return result;
	}

	@RequestMapping(value = "/getAgentForecastList", method = RequestMethod.GET)
	public @ResponseBody BtlReportsResultBean getAgentForecastList() throws CustomException {

		BtlReportsResultBean resultBean = new BtlReportsResultBean();

		try {
			resultBean = btlreportsservice.getAgentForecastList(new BtlReportsResultBean());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@RequestMapping(value = "/getAgentPerformanceEdit", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean getAgentPerformanceForEdit(@RequestBody BtLReportsBean searchBean) {
		BtlReportsResultBean resultBean = new BtlReportsResultBean();
		try {
			resultBean = btlreportsservice.getAgentPerformanceForEdit(searchBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/getAgentPerformanceByHyperlink", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean getAgentPerformanceByHyperlink(@RequestBody BtLReportsBean searchBean) {
		BtlReportsResultBean resultBean = new BtlReportsResultBean();
		try {
			resultBean = btlreportsservice.getAgentPerformanceByHyperlink(searchBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping(value = "/updateAgentPerformance", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean updateAgentPerformance(@RequestBody BtlReportsResultBean bean) {
		BtlReportsResultBean resultBean = new BtlReportsResultBean();
		try {
			resultBean = btlreportsservice.updateAgentPerformance(bean);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("Error during update: " + e.getMessage());
		}
		return resultBean;
	}

	@RequestMapping(value = "/getForecastByVoyageList", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean getForecastByVoyageList(@RequestBody BtLReportsBean searchBean) {
		BtlReportsResultBean resultBean = new BtlReportsResultBean();
		try {
			resultBean = btlreportsservice.getForecastByVoyageList(searchBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/Noonreportedit")
	public NoonReportEntryResultBean edit(@RequestParam("id") String id) {
			NoonReportEntryResultBean rbean = new NoonReportEntryResultBean();
	try {
			rbean = btlreportsservice.Noonreportedit(id);
			} catch (Exception e) {
			e.printStackTrace();
		}
	
		return rbean;
			}
	
//	@RequestMapping("/getBookingIdByRoute")
//	public @ResponseBody BookingRequestHeader getBookingIdByRoute(
//	    @RequestParam("vessel") String vessel,
//	    @RequestParam("voyage") String voyage,
//	    @RequestParam("pol") String pol,
//	    @RequestParam("pod") String pod) {
//		BookingRequestHeader rb = new BookingRequestHeader();
//	    String rb = btlreportsservice.getBookingId(vessel, voyage, pol, pod);
//	    
//	    rb.setBookingRequestNo(bookingId);
//	    return rb;
//	}
	
	
	@RequestMapping("/getBookingIdByRoute")
	public @ResponseBody BookingRequestHeader getBookingIdByRoute(
	        @RequestParam("vessel") String vessel,
	        @RequestParam("voyage") String voyage,
	        @RequestParam("pol") String pol,
	        @RequestParam("pod") String pod) 
	{

	    return btlreportsservice.getBookingId( vessel,voyage,pol, pod);
	}
	
	
	@RequestMapping(value = "/getSpecificBookingDetails")
	public @ResponseBody BookingRequestResultBean getSpecificBookingDetails(
	        @RequestParam("bookReqId") String bookReqId,
	        @RequestParam("pol") String pol,
	        @RequestParam("pod") String pod) throws Exception {
	    
	    BookingRequestResultBean resultBean = new BookingRequestResultBean();
	    try {
	        resultBean = btlreportsservice.getSpecificBookingDetails(bookReqId, pol, pod);
	        
	        if (resultBean.getBookingRequestHeader() != null) {
	            String vesselId = resultBean.getBookingRequestHeader().getVesselId();
	            String sectorId = resultBean.getBookingRequestHeader().getSectorId();
	            resultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
	        }
	        
	        resultBean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        throw new CustomException();
	    }
	    return resultBean;
	}
	
	@RequestMapping("/getSpecificLoadingDetails")
	public @ResponseBody LoadingSummaryResultBean getviewLoadingSummary(@RequestBody LoadingSummaryDTOBean viewloadingSummaryData)
			throws CustomException {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		try {
			 objLoadingSummaryResultBean = objLoadingSummaryService.getViewLoadingSummaryDetails(viewloadingSummaryData);
			objLoadingSummaryResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "LoadingSummary.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLoadingSummaryResultBean;
	}
	
	@RequestMapping(value = "/getPortSequences")
	public @ResponseBody Map<Integer, String> getPortSequences(@RequestParam("voyageId") String voyageId) {
	    return btlreportsservice.getPortSequences(voyageId);
	}
	
	@RequestMapping("/getPortCodeByIso")
	public @ResponseBody Map<String, List<String>> getPortCodeByIso(
	        @RequestParam("pol") String pol,
	        @RequestParam("pod") String pod) {

	    return btlreportsservice.getPortCodeByIso(pol, pod);
	}
	
	
	@RequestMapping(value = "/exportPerformanceTrackerExcel", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean exportPerformanceTrackerExcel(
	        @RequestBody BtlReportsResultBean btlReportsResultBean, 
	        HttpServletRequest request) throws Exception {
	    
	    BtlReportsResultBean resultBean = new BtlReportsResultBean();
	    try {
	        String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
	        String imagePath = request.getServletContext().getRealPath("/MARSALINER/img");	        
	        
	        String fileName = btlreportsservice.exportPerformanceTrackerExcel(btlReportsResultBean, filePath,imagePath);
	        
	        resultBean.setFilePath(fileName);
	        resultBean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage("Error generating Excel report: " + e.getMessage());
	    }
	    return resultBean;
	}
	
	@RequestMapping(value = "/exportAgentPerformanceExcel", method = RequestMethod.POST)
	public @ResponseBody BtlReportsResultBean exportAgentPerformanceExcel(@RequestBody BtlReportsResultBean btlBean, HttpServletRequest request) {
	    BtlReportsResultBean result = new BtlReportsResultBean();
	    try {
	        String rootPath = request.getServletContext().getRealPath("/");
	        String exportPath = rootPath + "tempFiles";
	        String imagePath = rootPath + "img"; 
	        
	        File dir = new File(exportPath);
	        if (!dir.exists()) dir.mkdirs();

	        String fileName = "Agent_Forecast.xls";
	        String fullPath = exportPath + File.separator + fileName;

	        btlreportsservice.exportAgentPerformance(btlBean, fullPath, imagePath);

	        result.setSuccess(true);
	        result.setMessage(fileName); 
	    } catch (Exception e) {
	        result.setSuccess(false);
	        result.setMessage(e.getMessage());
	    }
	    return result;
	}

	@RequestMapping(value = "/downloadExportFile", method = RequestMethod.GET)
	public void downloadExportFile(@RequestParam("fileName") String fileName, HttpServletRequest request, HttpServletResponse response) {
	    try {
	        String rootPath = request.getServletContext().getRealPath("/");
	        File file = new File(rootPath + "tempFiles" + File.separator + fileName);
	        if (file.exists()) {
	            response.setContentType("application/vnd.ms-excel");
	            response.setHeader("Content-Disposition", "attachment; filename=" + fileName);
	            IOUtils.copy(new FileInputStream(file), response.getOutputStream());
	            response.flushBuffer();
	        }
	    } catch (Exception e) { e.printStackTrace(); }
	}
	
}
