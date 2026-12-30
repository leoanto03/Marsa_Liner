package com.feedertech.finance.transaction.freightmanifest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.mis.utilization.UtilizationResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

@Controller
@RequestMapping(value = "app/freightmanifest")
public class FreightManifestController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FreightManifestController.class);

	@Autowired
	private FreightManifestService freightManifestService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	
	@RequestMapping("/slot")
	public @ResponseBody List getslot() throws Exception {
		return freightManifestService.getslot();
	}
	
	@RequestMapping("/subSlot")
	public @ResponseBody List getSubSlot() throws Exception {
		return freightManifestService.getSubSlot();
	}

	@RequestMapping("/vessel")
	public @ResponseBody List getVessel() throws CustomException {
		List vesselList = new ArrayList();

		try {
			vesselList = freightManifestService.getvessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/vesselNew")
	public @ResponseBody List getVesselNew() throws CustomException {
		List vesselList = new ArrayList();

		try {
			vesselList = freightManifestService.getvesselNew();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/sectorBasedVessel")
	public @ResponseBody List sectorBasedVessel(@RequestParam("sectorId") String sectorId) throws CustomException {
		List vesselList = new ArrayList();

		try {
			vesselList = freightManifestService.sectorBasedVessel(sectorId);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselList;
	}
	
	@RequestMapping("/voyagePort")
	public @ResponseBody LoadingSummaryResultBean getVoyagePort(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		LoadingSummaryResultBean objBean = new LoadingSummaryResultBean();
		List vessellIst = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			objBean = freightManifestService.getVoyagePortList(voyageCode, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody List getvoyage(@RequestBody String vesselId) throws CustomException {
		List voyageList = new ArrayList();

		try {
			voyageList = freightManifestService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}

	@RequestMapping("/getServiceForVoyage")
	public @ResponseBody FreightManifestBean getServiceForVoyage(@RequestParam("voyage") String voyageCode) throws CustomException {
		FreightManifestBean freightManifestBean = new FreightManifestBean();

		try {
			freightManifestBean.setSectorId(freightManifestService.getServiceForVoyage(voyageCode));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return freightManifestBean;
	}

	@RequestMapping("/portList")
	public @ResponseBody List getpol(@RequestParam("voyageCode") String voyage, @RequestParam("sector") String sector,
			@RequestParam("slot") String slot) throws CustomException {
		List portList = new ArrayList();

		try {
			portList = freightManifestService.getport(voyage, sector, slot);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/allPort")
	public @ResponseBody List<FreightManifestBean> getAllPort() throws CustomException {
		List<FreightManifestBean> portList = new ArrayList<>();

		try {
			portList = freightManifestService.getAllPort();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/service")
	public @ResponseBody List getservice() throws CustomException {
		List portList = new ArrayList();

		try {
			portList = freightManifestService.getservice();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/mlo")
	public @ResponseBody List getmlo(@RequestParam("voyage") String voyage, @RequestParam("polList") List<String> polList,
			@RequestParam("podList") List<String> podList) throws CustomException {
		List mloList = new ArrayList();

		try {
			mloList = freightManifestService.getmlo(voyage, polList, podList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	@RequestMapping(value = "/viewReportPendingwpr", method = RequestMethod.POST)
	public @ResponseBody FreightManifestResultBean generateFreightManifestReportPendingwpr(@RequestBody FreightManifestBean freightManifestBean)
			throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			// System.out.println("freightManifestBean=" +
			// freightManifestBean.getVesselId());

			System.out.println("POL::::" + freightManifestBean.getPolList());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);
			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);
			System.out.println("Container list=" + conList);

			//freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListNew(freightManifestBean));
			 loadingList = (ArrayList) freightManifestService.getContainerListPendingwpr(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);
 
			int i = loadingList.size(); // Method to get slot list slotList =
//			slotList = (ArrayList) freightManifestService.getSlotList(freightManifestBean);

//			freightManifestReportBean.setSlotList(slotList);
//			freightManifestReportBean.setLoadingList(slotList);
//			System.out.println("loading List=" + slotList);
			portList = (ArrayList) freightManifestService.getPortList(freightManifestBean, freightManifestReportBean);
			freightManifestReportBean.setPortList(portList);
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightManifestReportBean;

	}
	
	
	
	@RequestMapping(value = "/viewReport", method = RequestMethod.POST)
	public @ResponseBody FreightManifestResultBean generateFreightManifestReport(@RequestBody FreightManifestBean freightManifestBean)
			throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			// System.out.println("freightManifestBean=" +
			// freightManifestBean.getVesselId());

			System.out.println("POL::::" + freightManifestBean.getPolList());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);
			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);
			System.out.println("Container list=" + conList);

			//freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListNew(freightManifestBean));
			 loadingList = (ArrayList) freightManifestService.getContainerList(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);
 
			int i = loadingList.size(); // Method to get slot list slotList =
//			slotList = (ArrayList) freightManifestService.getSlotList(freightManifestBean);

//			freightManifestReportBean.setSlotList(slotList);
//			freightManifestReportBean.setLoadingList(slotList);
//			System.out.println("loading List=" + slotList);
			portList = (ArrayList) freightManifestService.getPortList(freightManifestBean, freightManifestReportBean);
			freightManifestReportBean.setPortList(portList);
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0016", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return freightManifestReportBean;

	}
	
	@RequestMapping(value = "/viewReportConsolidated", method = RequestMethod.POST)
	public @ResponseBody FreightManifestResultBean generateFreightManifestReportConsolidated(@RequestBody FreightManifestBean freightManifestBean)
			throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {

			System.out.println("POL::::" + freightManifestBean.getPolList());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",","','");
				pol = "'" + pol + "'";

			}

			if (freightManifestBean.getPodList().size() > 0) {
				
					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

			}
			
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);
			
			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);

			freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListConsolidated(freightManifestBean));
//			loadingList = (ArrayList) freightManifestService.getContainerListConsolidated(freightManifestBean);
//			freightManifestReportBean.setDynamicConList(loadingList);
 
			int i = loadingList.size(); 
			
			portList = (ArrayList) freightManifestService.getPortListConsolidated(freightManifestBean, freightManifestReportBean);
			freightManifestReportBean.setPortList(portList);
			
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetailsConsolidated(freightManifestBean));
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmtConsolidated(freightManifestBean));
			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return freightManifestReportBean;

	}

	@RequestMapping("/excelexport")
	public @ResponseBody FreightManifestResultBean excelExport(@RequestBody FreightManifestBean freightManifestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		
		boolean isSuccess = false;
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			System.out.println("export POL::::" + freightManifestBean.getPolList());
			System.out.println("FM start==============>"+CommonExcelUtils.getCurrentTimeStamp());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);

			System.out.println("freightManifestBean=" + freightManifestBean.getVesselId());
			System.out.println("FM before container type==============>"+CommonExcelUtils.getCurrentTimeStamp());
			conList = (ArrayList) freightManifestService.getContainersType();
			System.out.println("FM after container type==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setContainerList(conList);
			System.out.println("Container list=" + conList);
			List<RevenueBean> revenueList =
			        freightManifestService.getRevenueDetails(freightManifestBean);
			
		//	List<Map<String, Object>> formattedRevenueList = revenueFormatter(revenueList);
			Map<String, Object> revenueFormatterResult = revenueFormatter(revenueList);
			
			List<Map<String, Object>> formattedRevenueList = (List<Map<String, Object>>) revenueFormatterResult.get("rows");
			freightManifestReportBean.setRevenueList(formattedRevenueList);

			Set<String> activeChargeColumns = (Set<String>) revenueFormatterResult.get("activeCharges");
			freightManifestReportBean.setActiveChargeColumns(activeChargeColumns);
			
			freightManifestReportBean.setRevenueList(formattedRevenueList);

			freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListOld(freightManifestBean));
			System.out.println("FM after container list old ==============>"+CommonExcelUtils.getCurrentTimeStamp());
			/*loadingList = (ArrayList) freightManifestService.getContainerList(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);
*/

			int i = loadingList.size(); // Method to get slot list slotList =
//			System.out.println("FM before slot list==============>"+CommonExcelUtils.getCurrentTimeStamp());
//			slotList = (ArrayList) freightManifestService.getSlotList(freightManifestBean);
//			System.out.println("FM after slot list==============>"+CommonExcelUtils.getCurrentTimeStamp());

//			freightManifestReportBean.setSlotList(slotList);
//			freightManifestReportBean.setLoadingList(slotList);
			portList = (ArrayList) freightManifestService.getPortList(freightManifestBean, freightManifestReportBean);
			System.out.println("FM aafter port list==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setPortList(portList);
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
			System.out.println("FM after GI amt==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));
			System.out.println("FM after GI details==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setReverseList(freightManifestService.getReverseList(freightManifestBean));
			System.out.println("FM after reverse list==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setReverseList1(freightManifestService.getReverseList1(freightManifestBean));
			System.out.println("FM after reverse list 1==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setGroupInvCAList(freightManifestService.getGroupInvCAList(freightManifestBean));
			System.out.println("FM after Group Inv CA List==============>"+CommonExcelUtils.getCurrentTimeStamp());
			
			freightManifestReportBean.setDebitnoteDetails(freightManifestService.getDebitNoteDetails(freightManifestBean));
			
			isSuccess = freightManifestService.excelExport(freightManifestReportBean, freightManifestBean, ConfigurationProps.exportFilesPath,
					freightManifestBean.getFilename(),"");
			System.out.println("FM after export==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setSuccess(isSuccess);

			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0016", "", "EXCEL EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return freightManifestReportBean;

	}
	
	
//	public List<Map<String, Object>> revenueFormatter(List<RevenueBean> revenueList) {
//
//	    List<Map<String, Object>> formattedRows = new ArrayList<>();
//
//	    if (revenueList == null || revenueList.isEmpty()) {
//	        return formattedRows;
//	    }
//
//	    for (RevenueBean data : revenueList) {
//	        Map<String, Object> row = new LinkedHashMap<>();
//	        row.put("invoice_no", data.getInvoiceNo());
//	        row.put("quotation_no", data.getQuotationNo());
//	        row.put("bl_no", data.getBlNo());
//	        row.put("POL", data.getPol());
//	        row.put("POD", data.getPod());
//	        row.put("fpod", data.getFpod());
//	        row.put("container_type", data.getContainerType());
//	        row.put("container_no", data.getContainerNo());
//	        row.put("OF_AMOUNT", data.getOfAmount());
//	        row.put("WAR_RISK_SURCHARGE_AMOUNT", data.getWrAmount());
//	        row.put("IMCO_SURCHARGE_AMOUNT", data.getImcoAmount());
//	        row.put("REEFER_SURCHARGE_AMOUNT", data.getReeferAmount());
//	        row.put("OOG_AMOUNT", data.getOog_amount());
//	        double totalAmount = 
//	        	      (data.getOfAmount() != null ? ((Number) data.getOfAmount()).doubleValue() : 0.0)
//	        	    + (data.getWrAmount() != null ? ((Number) data.getWrAmount()).doubleValue() : 0.0)
//	        	    + (data.getImcoAmount() != null ? ((Number) data.getImcoAmount()).doubleValue() : 0.0)
//	        	    + (data.getReeferAmount() != null ? ((Number) data.getReeferAmount()).doubleValue() : 0.0)
//	        	    + (data.getOog_amount() != null ? ((Number) data.getOog_amount()).doubleValue() : 0.0);
//	              
//	          row.put("TOTAL_AMOUNT", totalAmount);
//	        formattedRows.add(row);
//	    }
//
//	    return formattedRows;
//	}
	
	public Map<String, Object> revenueFormatter(List<RevenueBean> revenueList) {
	    List<Map<String, Object>> formattedRows = new ArrayList<>();
	    Set<String> activeChargeColumns = new LinkedHashSet<>();

	    if (revenueList == null || revenueList.isEmpty()) {
	        Map<String, Object> result = new HashMap<>();
	        // FIX: Changed .add() to .put()
	        result.put("rows", formattedRows);
	        result.put("activeCharges", activeChargeColumns);
	        return result;
	    }

	    // Step 1: Scan the list to see which charges actually contain data
	    boolean hasOf = false, hasWr = false, hasImco = false, hasReefer = false, hasOog = false;
	    for (RevenueBean data : revenueList) {
	        if (data.getOfAmount() != null && ((Number) data.getOfAmount()).doubleValue() != 0.0) hasOf = true;
	        if (data.getWrAmount() != null && ((Number) data.getWrAmount()).doubleValue() != 0.0) hasWr = true;
	        if (data.getImcoAmount() != null && ((Number) data.getImcoAmount()).doubleValue() != 0.0) hasImco = true;
	        if (data.getReeferAmount() != null && ((Number) data.getReeferAmount()).doubleValue() != 0.0) hasReefer = true;
	        if (data.getOog_amount() != null && ((Number) data.getOog_amount()).doubleValue() != 0.0) hasOog = true;
	    }

	    // Step 2: Build the ordered active columns set
	    if (hasOf) activeChargeColumns.add("OF_AMOUNT");
	    if (hasWr) activeChargeColumns.add("WAR_RISK_SURCHARGE_AMOUNT");
	    if (hasImco) activeChargeColumns.add("IMCO_SURCHARGE_AMOUNT");
	    if (hasReefer) activeChargeColumns.add("REEFER_SURCHARGE_AMOUNT");
	    if (hasOog) activeChargeColumns.add("OOG_AMOUNT");

	    // Step 3: Map data rows dynamically based on what's active
	    for (RevenueBean data : revenueList) {
	        Map<String, Object> row = new LinkedHashMap<>();
	        row.put("invoice_no", data.getInvoiceNo());
	        row.put("quotation_no", data.getQuotationNo());
	        row.put("bl_no", data.getBlNo());
	        row.put("POL", data.getPol());
	        row.put("POD", data.getPod());
	        row.put("fpod", data.getFpod());
	        row.put("container_type", data.getContainerType());
	        row.put("container_no", data.getContainerNo());

	        double totalAmount = 0.0;

	        if (hasOf) {
	            row.put("OF_AMOUNT", data.getOfAmount());
	            totalAmount += (data.getOfAmount() != null ? ((Number) data.getOfAmount()).doubleValue() : 0.0);
	        }
	        if (hasWr) {
	            row.put("WAR_RISK_SURCHARGE_AMOUNT", data.getWrAmount());
	            totalAmount += (data.getWrAmount() != null ? ((Number) data.getWrAmount()).doubleValue() : 0.0);
	        }
	        if (hasImco) {
	            row.put("IMCO_SURCHARGE_AMOUNT", data.getImcoAmount());
	            totalAmount += (data.getImcoAmount() != null ? ((Number) data.getImcoAmount()).doubleValue() : 0.0);
	        }
	        if (hasReefer) {
	            row.put("REEFER_SURCHARGE_AMOUNT", data.getReeferAmount());
	            totalAmount += (data.getReeferAmount() != null ? ((Number) data.getReeferAmount()).doubleValue() : 0.0);
	        }
	        if (hasOog) {
	            row.put("OOG_AMOUNT", data.getOog_amount());
	            totalAmount += (data.getOog_amount() != null ? ((Number) data.getOog_amount()).doubleValue() : 0.0);
	        }

	        row.put("TOTAL_AMOUNT", totalAmount);
	        formattedRows.add(row);
	    }

	    Map<String, Object> result = new HashMap<>();
	    // FIX: Changed .add() to .put()
	    result.put("rows", formattedRows);
	    result.put("activeCharges", activeChargeColumns);
	    return result;
	}

	//Consolidate Methods
	@RequestMapping("/excelexportConsolidate")
	public @ResponseBody FreightManifestResultBean excelexportConsolidate(@RequestBody FreightManifestBean freightManifestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		boolean isSuccess = false;
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			System.out.println("export POL::::" + freightManifestBean.getPolList());
			System.out.println("FM start==============>"+CommonExcelUtils.getCurrentTimeStamp());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);

			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);

			freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListConsolidated(freightManifestBean));

			portList = (ArrayList) freightManifestService.getPortListConsolidated(freightManifestBean, freightManifestReportBean);
			freightManifestReportBean.setPortList(portList);
			
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetailsConsolidated(freightManifestBean));
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmtConsolidated(freightManifestBean));
			
//			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
//
//			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));

			freightManifestReportBean.setReverseList(freightManifestService.getReverseListConsolidated(freightManifestBean));
			freightManifestReportBean.setReverseList1(freightManifestService.getReverseList1Consolidated(freightManifestBean));
			freightManifestReportBean.setGroupInvCAList(freightManifestService.getGroupInvCAListConsolidated(freightManifestBean));			
			freightManifestReportBean.setDebitnoteDetails(freightManifestService.getDebitNoteDetailsConsolidated(freightManifestBean));
			
			isSuccess = freightManifestService.excelExportConsolidated(freightManifestReportBean, freightManifestBean, ConfigurationProps.exportFilesPath,
					freightManifestBean.getFilename(),"");
			
			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return freightManifestReportBean;

	}
	
	@RequestMapping("/excelExportCustomerWiseConsolidate")
	public @ResponseBody FreightManifestResultBean excelExportCustomerWiseConsolidate(@RequestBody FreightManifestBean freightManifestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		boolean isSuccess = false;
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			System.out.println("export POL::::" + freightManifestBean.getPolList());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);

			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);

			loadingList = freightManifestService.getFMCustomerWiseListConsolidated(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);

			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmtConsolidated(freightManifestBean));
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetailsConsolidated(freightManifestBean));
			freightManifestReportBean.setDebitnoteDetails(freightManifestService.getDebitNoteDetailsConsolidated(freightManifestBean));
			
			isSuccess = freightManifestService.excelExportConsolidated(freightManifestReportBean, freightManifestBean, ConfigurationProps.exportFilesPath,
					freightManifestBean.getFilename(),"CustomerWise");

			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return freightManifestReportBean;

	}
	
	// Consolidate Methods Ends
	
	
	//temp
	@RequestMapping("/excelexportRights")
	public @ResponseBody FreightManifestResultBean excelExportRights(@RequestBody FreightManifestBean freightManifestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		boolean isSuccess = false;
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			System.out.println("export POL::::" + freightManifestBean.getPolList());
			System.out.println("FM start==============>"+CommonExcelUtils.getCurrentTimeStamp());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);

			System.out.println("freightManifestBean=" + freightManifestBean.getVesselId());
			System.out.println("FM before container type==============>"+CommonExcelUtils.getCurrentTimeStamp());
			conList = (ArrayList) freightManifestService.getContainersType();
			System.out.println("FM after container type==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setContainerList(conList);
			System.out.println("Container list=" + conList);

			
			
			
			//temp
			freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListRights(freightManifestBean));
			System.out.println("FM after container list new ==============>"+CommonExcelUtils.getCurrentTimeStamp());
			/*loadingList = (ArrayList) freightManifestService.getContainerList(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);
*/

			int i = loadingList.size(); // Method to get slot list slotList =
//			System.out.println("FM before slot list==============>"+CommonExcelUtils.getCurrentTimeStamp());
//			slotList = (ArrayList) freightManifestService.getSlotList(freightManifestBean);
//			System.out.println("FM after slot list==============>"+CommonExcelUtils.getCurrentTimeStamp());

//			freightManifestReportBean.setSlotList(slotList);
//			freightManifestReportBean.setLoadingList(slotList);
			portList = (ArrayList) freightManifestService.getPortList(freightManifestBean, freightManifestReportBean);
			System.out.println("FM aafter port list==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setPortList(portList);
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
			System.out.println("FM after GI amt==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));
			System.out.println("FM after GI details==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setReverseList(freightManifestService.getReverseList(freightManifestBean));
			System.out.println("FM after reverse list==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setReverseList1(freightManifestService.getReverseList1(freightManifestBean));
			System.out.println("FM after reverse list 1==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setGroupInvCAList(freightManifestService.getGroupInvCAList(freightManifestBean));
			System.out.println("FM after Group Inv CA List==============>"+CommonExcelUtils.getCurrentTimeStamp());
			
			isSuccess = freightManifestService.excelExport(freightManifestReportBean, freightManifestBean, ConfigurationProps.exportFilesPath,
					freightManifestBean.getFilename(),"Rights");
			System.out.println("FM after export==============>"+CommonExcelUtils.getCurrentTimeStamp());
			freightManifestReportBean.setSuccess(isSuccess);

			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return freightManifestReportBean;

	}
	
	@RequestMapping("/excelexportPendingWpr")
	public @ResponseBody FreightManifestResultBean excelexportPendingWpr(@RequestBody FreightManifestBean freightManifestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		boolean isSuccess = false;
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			System.out.println("export POL::::" + freightManifestBean.getPolList());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);

			System.out.println("freightManifestBean=" + freightManifestBean.getVesselId());
			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);
			System.out.println("Container list=" + conList);

			freightManifestReportBean.setDynamicConList1(freightManifestService.getContainerListPendingwpr(freightManifestBean));
			/*loadingList = (ArrayList) freightManifestService.getContainerList(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);
*/

			int i = loadingList.size(); // Method to get slot list slotList =
			slotList = (ArrayList) freightManifestService.getSlotList(freightManifestBean);

			freightManifestReportBean.setSlotList(slotList);
			freightManifestReportBean.setLoadingList(slotList);
			System.out.println("loading List=" + slotList);
			//portList = (ArrayList) freightManifestService.getPortList(freightManifestBean, slotList);

			freightManifestReportBean.setPortList(portList);
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
			 
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));
			isSuccess = freightManifestService.excelExportPendingWpr(freightManifestReportBean, freightManifestBean, ConfigurationProps.exportFilesPath,
					freightManifestBean.getFilename(),"");
			freightManifestReportBean.setSuccess(isSuccess);

			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightManifestReportBean;

	}
	
	
	@RequestMapping("/excelExportCustomerWise")
	public @ResponseBody FreightManifestResultBean excelExportCustomerWise(@RequestBody FreightManifestBean freightManifestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ArrayList conList = new ArrayList();
		ArrayList loadingList = new ArrayList();
		ArrayList slotList = new ArrayList();
		ArrayList portList = new ArrayList();
		boolean isSuccess = false;
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		try {
			System.out.println("export POL::::" + freightManifestBean.getPolList());
			String pol = "";
			String pod = "", whrCon = "";
			if (freightManifestBean.getPolList().size() > 0) {

				if (freightManifestBean.getPolList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPolList().size(); i++) {
						String polArr[] = freightManifestBean.getPolList().get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPolList()).replace(",", "','");
					pol = "'" + pol + "'";

				}

			}

			if (freightManifestBean.getPodList().size() > 0) {
				if (freightManifestBean.getPodList().get(0).indexOf("-") != -1) {
					for (int i = 0; i < freightManifestBean.getPodList().size(); i++) {
						String podArr[] = freightManifestBean.getPodList().get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(freightManifestBean.getPodList()).replace(",", "','");
					pod = "'" + pod + "'";

				}

			}
			freightManifestBean.setPol(pol);
			freightManifestBean.setPod(pod);

			System.out.println("freightManifestBean=" + freightManifestBean.getVesselId());
			conList = (ArrayList) freightManifestService.getContainersType();
			freightManifestReportBean.setContainerList(conList);
			System.out.println("Container list=" + conList);

			loadingList = freightManifestService.getFMCustomerWiseList(freightManifestBean);
			freightManifestReportBean.setDynamicConList(loadingList);

			//int i = loadingList.size(); // Method to get slot list slotList =
			//slotList = (ArrayList) freightManifestService.getSlotList(freightManifestBean);

			//freightManifestReportBean.setSlotList(slotList);
			//freightManifestReportBean.setLoadingList(slotList);
			//System.out.println("loading List=" + slotList);
			//portList = (ArrayList) freightManifestService.getPortList(freightManifestBean, slotList);

			//freightManifestReportBean.setPortList(portList);
			freightManifestReportBean.setGeneralInvAmount(freightManifestService.getGeneralInvoiceAmt(freightManifestBean));
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestService.getGeneralInvoiceDetails(freightManifestBean));
			freightManifestReportBean.setDebitnoteDetails(freightManifestService.getDebitNoteDetails(freightManifestBean));
			isSuccess = freightManifestService.excelExport(freightManifestReportBean, freightManifestBean, ConfigurationProps.exportFilesPath,
					freightManifestBean.getFilename(),"CustomerWise");
			freightManifestReportBean.setSuccess(isSuccess);

			freightManifestReportBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightManifestReportBean;

	}
	
	
	@RequestMapping("/excelexportRevenueReport")
	public @ResponseBody FreightManifestResultBean excelexportRevenueReport(@RequestBody FreightManifestBean freightManifestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
//		boolean isSuccess = false;
		FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
		
		try {
			System.out.println("export POL::::" + freightManifestBean.getPolList());						    
			freightManifestReportBean= freightManifestService.excelexportRevenueReport(freightManifestBean, ConfigurationProps.exportFilesPath,
					freightManifestBean.getFilename(),"");

		} catch (Exception e) {
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3834", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return freightManifestReportBean;

	}

	
}
