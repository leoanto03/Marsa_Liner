package com.feedertech.salesmktg.btlreports;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.prePlanCalen.PrePlanBean;
import com.feedertech.master.prePlanCalen.PrePlanResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDAO;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResult;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.voyage.scheduleVoyage.EmployeeBean;
import com.feedertech.operations.voyage.scheduleVoyage.VesselScheduleBean;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.*;


@Service
public class BtlReportsServiceImpl implements BtlReportsService {
	
	@Autowired
	private BtlReportsDAO btlReportsDAO;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	private LoadingSummaryDAO objLoadingSummaryDAO;

	@Override
	public List<BtLReportsBean> getVoyagePortList(String vesselId, String sectorId) throws Exception {
		return btlReportsDAO.getVoyagePortList(vesselId, sectorId);
	}
	
	@Override
	public List<BtLReportsBean> editBTL(String vesselId, String sectorId) throws Exception {
		return btlReportsDAO.editBTL(vesselId, sectorId);
	}
	
	@Override
	public List<BtLReportsBean> editPTR(String vesselId, String sectorId,String voyageId) throws Exception {
		return btlReportsDAO.editPTR(vesselId, sectorId,voyageId);
	}
	
	@Override
	public List<BtLReportsBean> searchBTL(String vesselId, String sectorId,String port) throws Exception {
		return btlReportsDAO.searchBTL(vesselId, sectorId,port);
	}
	
	@Override
	public List<BtLReportsBean> viewBTL(String vesselId, String sectorId) throws Exception {
		return btlReportsDAO.viewBTL(vesselId, sectorId);
	}
	
	@Override
	public List<BtLReportsBean> getActualVoyageDtlList(String vessel_code, String service_code, String flag, String voyageIds) throws Exception {
		return btlReportsDAO.getActualVoyageDtlList(vessel_code, service_code,flag,voyageIds);
	}
	
	@Override
	public List<BtLReportsBean> getVoyageScheduleDtlList(String vessel_code, String service_code, List<BtLReportsBean> portList, String speed,
			int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds, String voyageIds) throws Exception {
		return btlReportsDAO.getVoyageScheduleDtlList(vessel_code, service_code, portList, speed,
				actualVoyageLength, lastActualVoyageId, lastActualEts,flag,actulaVoyageIds, voyageIds);
	}
	
	@Override
	public List<BtLReportsBean> getPortList(String sectorId) throws Exception {
		return btlReportsDAO.getPortList(sectorId);
	}
	
	@Override
	public List<EmployeeBean> getAgentList(List<BtLReportsBean> portList, String vesselCode, String serviceCode) {
		return btlReportsDAO.getAgentList(portList, vesselCode, serviceCode);
	}

	
	
	@Override
	public BtlReportsResultBean save(BtlReportsResultBean btlreportsresultbean) throws Exception {
		return btlReportsDAO.save(btlreportsresultbean);
	}
	
	@Override
	public BtlReportsResultBean saveperfomancetraker(BtlReportsResultBean btlreportsresultbean) throws Exception {
		return btlReportsDAO.saveperfomancetraker(btlreportsresultbean);
	}
	
	@Override
	public BtlReportsResultBean update(BtlReportsResultBean btlreportsresultbean) throws Exception {
		return btlReportsDAO.update(btlreportsresultbean);
	}
	
	@Override
	public BtlReportsResultBean updatePTR(BtlReportsResultBean btlreportsresultbean) throws Exception {
		return btlReportsDAO.updatePTR(btlreportsresultbean);
	}
	
	@Override
	public boolean  checkRecordExist(BtlReportsResultBean btlreportsresultbean) throws Exception {
		return btlReportsDAO.checkRecordExist(btlreportsresultbean);
	}
	
	@Override
	public BtlReportsResultBean getList(BtlReportsResultBean bean) {
		
		return btlReportsDAO.getList(bean);
	}
	
	@Override
	public BtlReportsResultBean trackerlist(BtlReportsResultBean bean) {
		
		return btlReportsDAO.trackerlist(bean);
	}
	
	
	@Override
	public NoonReportEntryResultBean  getNoonList(NoonReportEntryResultBean  bean, String fromDate, String toDate,
			String vesselCode) {

		return btlReportsDAO.getNoonList(bean, fromDate, toDate, vesselCode);
	}

	@Override
	public NoonReportEntryResultBean getNoonVesselList() {

		NoonReportEntryResultBean resultBean = new NoonReportEntryResultBean();
		resultBean.setList(btlReportsDAO.getNoonVesselList());
		resultBean.setSuccess(true);
		return resultBean;
	}

	/**
	 * Vessel-wise noon report export for a date range. Returns the generated file
	 * name, or null when the range holds no reports at all.
	 */
	@Override
	public String exportNoonReportExcel(String fromDate, String toDate, String vesselCode, String filePath)
			throws Exception {

		NoonExportDataBean data = btlReportsDAO.getNoonExportData(fromDate, toDate, vesselCode);

		if (data.getHeaders() == null || data.getHeaders().isEmpty()) {
			return null;
		}

		return new NoonReportExcelBuilder().build(data, fromDate, toDate, filePath);
	}

	/**
	 * The day-over-day view of the same period: one tab per vessel, parameters
	 * down and each reported day across.
	 */
	@Override
	public String exportNoonReportComparisonExcel(String fromDate, String toDate, String vesselCode, String filePath)
			throws Exception {

		NoonExportDataBean data = btlReportsDAO.getNoonExportData(fromDate, toDate, vesselCode);

		if (data.getHeaders() == null || data.getHeaders().isEmpty()) {
			return null;
		}

		return new NoonReportComparisonExcelBuilder().build(data, fromDate, toDate, filePath);
	}

	/**
	 * A single day off the list screen - the same sheet the range export writes,
	 * on its own.
	 */
	@Override
	public String exportNoonReportDayExcel(String entryId, String filePath) throws Exception {

		NoonReportEntryBean key = btlReportsDAO.getNoonReportKey(entryId);
		if (key == null) {
			return null;
		}

		String date = key.getDate();
		NoonExportDataBean data = btlReportsDAO.getNoonExportData(date, date, key.getVesselCode());

		if (data.getHeaders() == null || data.getHeaders().isEmpty()) {
			return null;
		}

		return new NoonReportExcelBuilder().build(data, date, date, filePath);
	}
	
	@Override
	public BtlReportsResultBean searchInvoiceDtl(BtLReportsBean objQuotationsummaryBean) throws Exception {
		
		return btlReportsDAO.searchInvoiceDtl(objQuotationsummaryBean);
	}
	
	@Override
	public List<VesselDetailsBean> getVoyageListByVesselService(String vesselCode, String serviceCode) throws Exception {
		
		return btlReportsDAO.getVoyageListByVesselService(vesselCode, serviceCode);
	}
	
	@Override
	public List<String> getExistingVoyageIds(String vesselCode, String serviceCode, String voyageIds) throws Exception {
	    return btlReportsDAO.getExistingVoyageIds(vesselCode, serviceCode, voyageIds);
	}

	@Override
	public List<BtLReportsBean> getBtlReportData(String vesselCode, String serviceCode, String voyageIds) throws Exception {
	    return btlReportsDAO.getBtlReportData(vesselCode, serviceCode, voyageIds);
	}
	
	@Override
	public List<BtLReportsBean> getPerfomancetraker(String vesselCode, String serviceCode, String voyageIds) throws Exception {
	    return btlReportsDAO.getPerfomancetraker(vesselCode, serviceCode, voyageIds);
	}
	
	@Override
	public void processExcel(MultipartFile file) throws Exception {

		 try {

		        InputStream is = file.getInputStream();
		        Workbook workbook = new XSSFWorkbook(is);

		        Sheet sheet = workbook.getSheetAt(0);

		        DataFormatter formatter = new DataFormatter();

		        List<BtLReportsBean> list = new ArrayList<>();
		        
		        Row vRow = sheet.getRow(0); 
		        Row sRow = sheet.getRow(1);
		        String vesselValue = (vRow != null) ? formatter.formatCellValue(vRow.getCell(1)) : "";
		        String serviceValue = (sRow != null) ? formatter.formatCellValue(sRow.getCell(1)) : "";


		        for (Row row : sheet) {

		        	if (row.getRowNum() <= 4) {
		                continue; 
		            }

		            String vesselCode = formatter.formatCellValue(row.getCell(0));
		            String voyageId = formatter.formatCellValue(row.getCell(1));

		            if (vesselCode.trim().isEmpty() && voyageId.trim().isEmpty()) {
		                continue;
		            }

		            String voyage = vesselCode + voyageId;
		            if (!btlReportsDAO.voyageExists(voyage)) {
		                throw new Exception("Row " + (row.getRowNum() + 1) + " Voyage not found: " + voyage);
		            }
		            
		            if (btlReportsDAO.isVoyageAlreadyReported(vesselCode,voyageId)) {
		                throw new Exception("Row " + (row.getRowNum() + 1) + " Voyage " + voyage + " already has an entry and cannot be saved again.");
		            }

		            BtLReportsBean bean = new BtLReportsBean();

		            bean.setVesselCode(formatter.formatCellValue(row.getCell(0)));
		            bean.setVoyageId(formatter.formatCellValue(row.getCell(1)));
		            bean.setEta(formatter.formatCellValue(row.getCell(2)));
		            bean.setPol(formatter.formatCellValue(row.getCell(3)));

		            bean.setBsa(formatter.formatCellValue(row.getCell(4)));
		            bean.setTonnage(formatter.formatCellValue(row.getCell(5)));

		            bean.setBtl_proj_teu(parseInteger(row.getCell(6)));
		            bean.setBtl_proj_ton(parseInteger(row.getCell(7)));

		            bean.setBtlTeu(parseInteger(row.getCell(8)));
		            bean.setBtlTonnage(formatter.formatCellValue(row.getCell(9)));

		            bean.setDestination(formatter.formatCellValue(row.getCell(10)));

		            bean.setTeus(formatter.formatCellValue(row.getCell(11)));
		            bean.setTons(formatter.formatCellValue(row.getCell(12)));

		            bean.setBtf_teus(parseDouble(row.getCell(13)));
		            bean.setBtf_tons(parseDouble(row.getCell(14)));

		            bean.setProjection_20ft(parseInteger(row.getCell(17)));
		            bean.setProjection_40ft(parseInteger(row.getCell(18)));
		            bean.setProjection_20rf(parseInteger(row.getCell(19)));
		            bean.setProjection_40rf(parseInteger(row.getCell(20)));
		            bean.setProjection_teus(parseInteger(row.getCell(21)));
		            bean.setProjectionTonnage(formatter.formatCellValue(row.getCell(22)));
		            
		            bean.setBooking_20ft(parseInteger(row.getCell(23)));
		            bean.setBooking_40ft(parseInteger(row.getCell(24)));
		            bean.setBooking_20rf(parseInteger(row.getCell(25)));
		            bean.setBooking_40rf(parseInteger(row.getCell(26)));
		            bean.setBooking_teus(parseInteger(row.getCell(27)));
		            bean.setBookingTonnage(formatter.formatCellValue(row.getCell(28)));
		            
		            bean.setLoading_20ft(parseInteger(row.getCell(29)));
		            bean.setLoading_40ft(parseInteger(row.getCell(30)));
		            bean.setLoading_20rf(parseInteger(row.getCell(31)));
		            bean.setLoading_40rf(parseInteger(row.getCell(32)));
		            bean.setLoading_teus(parseInteger(row.getCell(33)));
		            bean.setLoadingTonnage(formatter.formatCellValue(row.getCell(34)));
		            
		            
		            bean.setBsaProjectionVariance(parseInteger(row.getCell(35)));
		            bean.setBsaBookingVariance(parseInteger(row.getCell(36)));
		            bean.setBsaLoadingVariance(parseInteger(row.getCell(37)));
		            
		            bean.setPrincipleRemarks(formatter.formatCellValue(row.getCell(38)));
		            bean.setFrontLineRemarks(formatter.formatCellValue(row.getCell(39)));
		            

		            list.add(bean);
		        }

		        is.close();

		        BtlReportsResultBean resultBean = new BtlReportsResultBean();
		        VesselDetailsBean vesselDtls = new VesselDetailsBean();

		        vesselDtls.setVesselCode(vesselValue);
		        vesselDtls.setServiceCode(serviceValue);

		        vesselDtls.setInstruction(""); 
		        vesselDtls.setHeaderBsa("");
		        
		        resultBean.setlBtlReports(list);
		        resultBean.setVesselDtls(vesselDtls);

		        BtlReportsResultBean rBean =  btlReportsDAO.save(resultBean);

		    } catch (Exception e) {
		        e.printStackTrace();
		        throw new Exception(e.getMessage());
		    }
		}
	
	private Integer parseInteger(Cell cell){

	    try{
	        if(cell == null) return 0;
	        return (int) cell.getNumericCellValue();
	    }
	    catch(Exception e){
	        return 0;
	    }

	}
	
	private Double parseDouble(Cell cell){

	    try{
	        if(cell == null) return 0.0;
	        return cell.getNumericCellValue();
	    }
	    catch(Exception e){
	        return 0.0;
	    }

	}
	
	

	 @Override
	 public List<SelectivityBean> getCustomerTypeList() throws Exception {
	  return btlReportsDAO.getCustomerTypeList();
	 }
	 
	 @Override
	 public List<SelectivityBean> getcountrybasedport(String port) throws Exception {
	  return btlReportsDAO.getcountrybasedport(port);
	 }
	 
	 @Override
	 public BtlReportsResultBean updateAgentPerformance(BtlReportsResultBean btlreportsresultbean) throws Exception {
	  return btlReportsDAO.updateAgentPerformance(btlreportsresultbean);
	 }
	 
	 @Override
	 public BtlReportsResultBean getAgentForecastList(BtlReportsResultBean bean) {
	  
	  return btlReportsDAO.getAgentForecastList(bean);
	 }
	 
	 @Override
	 public BtlReportsResultBean getAgentPerformanceForEdit(BtLReportsBean searchBean) {
	     return btlReportsDAO.getAgentPerformanceForEdit(searchBean);
	 }
	 
	 @Override
	 public BtlReportsResultBean getAgentPerformanceByHyperlink(BtLReportsBean searchBean) {
	     return btlReportsDAO.getAgentPerformanceByHyperlink(searchBean);
	 }
	 
	 @Override
	 public BtlReportsResultBean getForecast(BtLReportsBean objQuotationsummaryBean) throws Exception {
	  
	  return btlReportsDAO.getForecast(objQuotationsummaryBean);
	 }
	 
	 @Override
	 public BtlReportsResultBean getsearchdata(BtLReportsBean objQuotationsummaryBean) throws Exception {
	  
	  return btlReportsDAO.getsearchdata(objQuotationsummaryBean);
	 }
	 
	 @Override
	 public BtlReportsResultBean saveAgentPerformance(BtlReportsResultBean btlreportsresultbean) throws Exception {
	  return btlReportsDAO.saveAgentPerformance(btlreportsresultbean);
	 } 
	 
	 @Override
		public List<VesselScheduleBean> getVessel(String sectorId) throws Exception {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			return btlReportsDAO.getVessel( userDetails.getUserId(),sectorId);
		}
	 
	 @Override
	 public BtlReportsResultBean getForecastByVoyageList(BtLReportsBean searchBean) {
	     return btlReportsDAO.getForecastByVoyageList(searchBean);
	 }
	 
	 @Override
	 public NoonReportEntryResultBean Noonreportedit(String id) {
	     return btlReportsDAO.Noonreportedit(id);
	 }
	 
	 @Override
	 public BookingRequestHeader  getBookingId(String vessel,String voyage,String pol,String pod) {
	     return btlReportsDAO.getBookingId(vessel, voyage, pol, pod);
	 }
	 
	 @Override
	 public BookingRequestResultBean getSpecificBookingDetails(String bookReqId,String pol,String pod) {
	     return btlReportsDAO.getSpecificBookingDetails(bookReqId, pol, pod);
	 }
	
	 @Override
		public LoadingSummaryResultBean getViewLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData) {
			LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
			List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
			List<LoadingSummarySlotBean> slotLoadingSummaryBean = new ArrayList<>();
			List<LoadingSummarySlotBean> slotportLoadingSummaryBean = new ArrayList<>();
			List<LoadingSummaryBean> slotList = new ArrayList<>();
			LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
			String sailingDate = "", loadingId = "";
			int countDays = 0;
			try {
				objPassedParmeters = getPassedParametersDtls(viewobjloadingSummaryData);
				loadingId = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getLoadingId());

					alLoadingSummaryBean = objLoadingSummaryDAO.getViewLoadingSummary(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), loadingId,
							objPassedParmeters.getStack(),objPassedParmeters.getMloName());
					slotList = objLoadingSummaryDAO.getSlotList(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), loadingId,
							objPassedParmeters.getStack());
					slotportLoadingSummaryBean = objLoadingSummaryDAO.getViewSlotPortListLoadingSummary(objPassedParmeters.getVoyage(),
							objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
							loadingId, objPassedParmeters.getStack());
					slotLoadingSummaryBean = objLoadingSummaryDAO.getViewSlotListLoadingSummary(objPassedParmeters.getVoyage(),
							objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
							loadingId, objPassedParmeters.getStack());
					sailingDate = objLoadingSummaryDAO.getShowSailingDate1(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), loadingId);
					
					objLoadingSummaryResultBean.setSlotList(slotList);
					objLoadingSummaryResultBean.setSlotPortLoadingSummary(slotportLoadingSummaryBean);
					objLoadingSummaryResultBean.setSlotLoadingSummary(slotLoadingSummaryBean);
					objLoadingSummaryResultBean.setAddLoadingSummary(alLoadingSummaryBean);
					objLoadingSummaryResultBean.setSailingDate(sailingDate);
					objLoadingSummaryResultBean.setVoyage(alLoadingSummaryBean.get(0).getVoyage());
					objLoadingSummaryResultBean.setVessel(objPassedParmeters.getVessel().equals("") ? objLoadingSummaryDAO.getVessel(alLoadingSummaryBean
							.get(0).getVoyage()) : objPassedParmeters.getVessel());
					objLoadingSummaryResultBean.setVesselName(objLoadingSummaryDAO.getVesselName(alLoadingSummaryBean.get(0).getVoyage()));
					objLoadingSummaryResultBean.setPol(alLoadingSummaryBean.get(0).getPol());

				
				if (objLoadingSummaryResultBean.getAddLoadingSummary().size() > 0) {
					objLoadingSummaryResultBean.setSuccess(true);
				} else {
					objLoadingSummaryResultBean.setSuccess(false);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			return objLoadingSummaryResultBean;
		}
	 
	 private LoadingSummaryResult getPassedParametersDtls(LoadingSummaryDTOBean viewloadingSummaryData) {
			LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
			try {
				objPassedParmeters.setVessel(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getVessel()));
				objPassedParmeters.setVoyage(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getVoyage()));

				objPassedParmeters.setSlot(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getSlot()));
				objPassedParmeters.setStack(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getStack()));
				String pol = CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getPol());
				objPassedParmeters.setMloName(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getMloName()));


				if (!pol.equals("")) {
					String pollist[] = getStringSplit1(pol);
					objPassedParmeters.setPolSeq(pollist[0]);
					objPassedParmeters.setPol(pollist[1]);
				} else {
					objPassedParmeters.setPolSeq("0");
					objPassedParmeters.setPol("");
				}
				String pod = CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getPod());
				if (!pod.equals("")) {
					String podlist[] = getStringSplit1(pod);
					objPassedParmeters.setPodSeq(podlist[0]);
					objPassedParmeters.setPod(podlist[1]);
				} else {
					objPassedParmeters.setPodSeq("0");
					objPassedParmeters.setPod("");
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			return objPassedParmeters;
		}
	 
	 public String[] getStringSplit(String text) {
			String[] str = text.split(",");
			return str;
		}

		public String[] getStringSplit1(String text) {
			String[] str = text.split("-");
			return str;
		}
		
		 @Override
		 public Map<Integer, String> getPortSequences(String voyageId) {
		     return btlReportsDAO.getPortSequences(voyageId);
		 }
		 
		 @Override
		 public Map<String, List<String>> getPortCodeByIso(String polIso, String podIso) {

		     Map<String, List<String>> result = new HashMap<String, List<String>>();

		     try {

		         List<String> polCodes = jdbcTemplate.queryForList(
		                 BtlReportsQueryUtil.GET_PORT_CODE_BY_ISO,
		                 new Object[] { polIso.trim() },
		                 String.class);

		         List<String> podCodes = jdbcTemplate.queryForList(
		                 BtlReportsQueryUtil.GET_PORT_CODE_BY_ISO,
		                 new Object[] { podIso.trim() },
		                 String.class);

		         result.put("polCodes", polCodes);
		         result.put("podCodes", podCodes);

		     } catch (Exception e) {
		         e.printStackTrace();
		     }

		     return result;
		 }
		 
		 	
		 
		 
//		 @Override
//		 public String exportPerformanceTrackerExcel(BtlReportsResultBean resultBean, String filePath) throws Exception {
//		     
//		     XSSFWorkbook workbook = new XSSFWorkbook();
//		     XSSFSheet sheet = workbook.createSheet("Performance Tracker");
//		     sheet.setDisplayGridlines(true);
//
//		     // --- COLOR PALETTE (Matching JSP CSS) ---
//		     XSSFColor navyHeader = new XSSFColor(new java.awt.Color(38, 53, 72));        // #263548
//		     XSSFColor subHeaderOrange = new XSSFColor(new java.awt.Color(242, 201, 171)); // #f2c9ab
//		     XSSFColor polSubtotalBg = new XSSFColor(new java.awt.Color(255, 224, 178));   // #ffe0b2
//		     XSSFColor calcCellBg = new XSSFColor(new java.awt.Color(252, 244, 237));      // #fcf4ed
//
//		     // --- FONTS ---
//		     XSSFFont metaFont = workbook.createFont();
//		     metaFont.setBold(true);
//		     metaFont.setFontHeightInPoints((short) 11); // Medium size
//
//		     XSSFFont headerFont = workbook.createFont();
//		     headerFont.setBold(true);
//		     headerFont.setColor(IndexedColors.WHITE.getIndex());
//		     headerFont.setFontHeightInPoints((short) 9);
//
//		     XSSFFont boldFont = workbook.createFont();
//		     boldFont.setBold(true);
//		     boldFont.setFontHeightInPoints((short) 9);
//
//		     XSSFFont redFont = workbook.createFont();
//		     redFont.setBold(true);
//		     redFont.setColor(IndexedColors.RED.getIndex());
//		     redFont.setFontHeightInPoints((short) 9);
//
//		     // --- STYLES ---
//		     XSSFCellStyle metaStyle = workbook.createCellStyle();
//		     metaStyle.setFont(metaFont);
//		     metaStyle.setVerticalAlignment(VerticalAlignment.CENTER);
//
//		     XSSFCellStyle thStyle = workbook.createCellStyle();
//		     thStyle.setFillForegroundColor(navyHeader);
//		     thStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		     thStyle.setFont(headerFont);
//		     thStyle.setAlignment(HorizontalAlignment.CENTER);
//		     thStyle.setVerticalAlignment(VerticalAlignment.CENTER);
//		     thStyle.setWrapText(true);
//		     setBorders(thStyle);
//
//		     XSSFCellStyle subHeaderOrangeStyle = workbook.createCellStyle();
//		     subHeaderOrangeStyle.cloneStyleFrom(thStyle);
//		     subHeaderOrangeStyle.setFillForegroundColor(subHeaderOrange);
//		     subHeaderOrangeStyle.setFont(boldFont);
//
//		     XSSFCellStyle dataStyle = workbook.createCellStyle();
//		     dataStyle.setAlignment(HorizontalAlignment.CENTER);
//		     dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);
//		     setBorders(dataStyle);
//
//		     XSSFCellStyle calcStyle = workbook.createCellStyle();
//		     calcStyle.cloneStyleFrom(dataStyle);
//		     calcStyle.setFillForegroundColor(calcCellBg);
//		     calcStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		     calcStyle.setFont(boldFont);
//
//		     XSSFCellStyle negativeStyle = workbook.createCellStyle();
//		     negativeStyle.cloneStyleFrom(calcStyle);
//		     negativeStyle.setFont(redFont);
//
//		     XSSFCellStyle polSubtotalStyle = workbook.createCellStyle();
//		     polSubtotalStyle.cloneStyleFrom(calcStyle);
//		     polSubtotalStyle.setFillForegroundColor(polSubtotalBg);
//		     polSubtotalStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		     polSubtotalStyle.setBorderTop(CellStyle.BORDER_MEDIUM);
//		     polSubtotalStyle.setBorderBottom(CellStyle.BORDER_MEDIUM);
//
//		     XSSFCellStyle grandTotalStyle = workbook.createCellStyle();
//		     grandTotalStyle.cloneStyleFrom(thStyle);
//		     grandTotalStyle.setFont(headerFont);
//		     grandTotalStyle.setAlignment(HorizontalAlignment.RIGHT);
//
//		     // --- 1. TOP HEADER SECTION (ROW 0) ---
//		     Row metaRow = sheet.createRow(0);
//		     metaRow.setHeightInPoints(24);
//
//		     String serviceCode = "";
//		     String vesselCode = "";
//		     String voyageNo = "";
//
//		     if (resultBean.getlBtlReports() != null && !resultBean.getlBtlReports().isEmpty()) {
//		         BtLReportsBean firstRow = resultBean.getlBtlReports().get(0);
//		         serviceCode = firstRow.getServiceId() != null ? firstRow.getServiceId() : "";
//		         vesselCode = firstRow.getVesselCode() != null ? firstRow.getVesselCode() : firstRow.getVesselName();
//		         voyageNo = firstRow.getVoyageId() != null ? firstRow.getVoyageId() : firstRow.getVoyageNo();
//		     }
//
//		     createCell(metaRow, 0, "Service: " + serviceCode, metaStyle);
//		     createCell(metaRow, 4, "Vessel: " + vesselCode, metaStyle);
//		     createCell(metaRow, 8, "Voyage: " + voyageNo, metaStyle);
//
//		     // --- 2. MULTI-LEVEL GRID HEADERS (ROWS 2, 3, 4) ---
//		     int headerStartRow = 2;
//		     Row r0 = sheet.createRow(headerStartRow);
//		     Row r1 = sheet.createRow(headerStartRow + 1);
//		     Row r2 = sheet.createRow(headerStartRow + 2);
//
//		     for (int i = 0; i < 33; i++) {
//		         r0.createCell(i).setCellStyle(thStyle);
//		         r1.createCell(i).setCellStyle(thStyle);
//		         r2.createCell(i).setCellStyle(thStyle);
//		     }
//
//		     r0.getCell(0).setCellValue("VESSEL NAME - VOYAGE");
//		     r0.getCell(1).setCellValue("TRADE SERVICE BSA");
//		     r0.getCell(3).setCellValue("ETA");
//		     r0.getCell(4).setCellValue("POL");
//		     r0.getCell(5).setCellValue("ACTUAL BTL");
//		     r0.getCell(7).setCellValue("POD");
//		     r0.getCell(8).setCellValue("FPOD");
//		     r0.getCell(9).setCellValue("FORECAST (TEU) @ 130% @ 14MT");
//		     r0.getCell(15).setCellValue("BOOKING (TEU) @ 110% @ 14MT");
//		     r0.getCell(21).setCellValue("LOAD (ACTUALS)");
//		     r0.getCell(27).setCellValue("VARIANCE");
//		     r0.getCell(30).setCellValue("Filling Factor %");
//		     r0.getCell(32).setCellValue("SALES REMARKS");
//
//		     r1.getCell(1).setCellValue("TEUs"); r1.getCell(2).setCellValue("TONs");
//		     r1.getCell(5).setCellValue("TEUs"); r1.getCell(6).setCellValue("TONs");
//		     
//		     r1.getCell(9).setCellValue("20FT"); r1.getCell(10).setCellValue("40FT"); 
//		     r1.getCell(11).setCellValue("20RF"); r1.getCell(12).setCellValue("40RF");
//		     r1.getCell(13).setCellValue("TTL\n(TEUs)"); r1.getCell(14).setCellValue("TTL\n(TONs)");
//		     r1.getCell(13).setCellStyle(subHeaderOrangeStyle); r1.getCell(14).setCellStyle(subHeaderOrangeStyle);
//
//		     r1.getCell(15).setCellValue("20FT"); r1.getCell(16).setCellValue("40FT"); 
//		     r1.getCell(17).setCellValue("20RF"); r1.getCell(18).setCellValue("40RF");
//		     r1.getCell(19).setCellValue("TTL\n(TEUs)"); r1.getCell(20).setCellValue("TTL\n(TONs)");
//		     r1.getCell(19).setCellStyle(subHeaderOrangeStyle); r1.getCell(20).setCellStyle(subHeaderOrangeStyle);
//
//		     r1.getCell(21).setCellValue("20FT"); r1.getCell(22).setCellValue("40FT"); 
//		     r1.getCell(23).setCellValue("20RF"); r1.getCell(24).setCellValue("40RF");
//		     r1.getCell(25).setCellValue("TTL\n(TEUs)"); r1.getCell(26).setCellValue("LDG\n(TONS)");
//		     r1.getCell(25).setCellStyle(subHeaderOrangeStyle); r1.getCell(26).setCellStyle(subHeaderOrangeStyle);
//
//		     r1.getCell(27).setCellValue("BTL\nvs FORE"); r1.getCell(28).setCellValue("S.FCT\nvs BKG"); r1.getCell(29).setCellValue("BKG\nvs ACT LD");
//		     r1.getCell(30).setCellValue("TEU"); r1.getCell(31).setCellValue("TONS");
//
//		     // Header Merging
//		     sheet.addMergedRegion(new CellRangeAddress(2, 4, 0, 0));   // Vessel
//		     sheet.addMergedRegion(new CellRangeAddress(2, 2, 1, 2));   // BSA
//		     sheet.addMergedRegion(new CellRangeAddress(2, 3, 3, 3));   // ETA
//		     sheet.addMergedRegion(new CellRangeAddress(2, 3, 4, 4));   // POL
//		     sheet.addMergedRegion(new CellRangeAddress(2, 2, 5, 6));   // BTL
//		     sheet.addMergedRegion(new CellRangeAddress(2, 4, 7, 7));   // POD
//		     sheet.addMergedRegion(new CellRangeAddress(2, 4, 8, 8));   // FPOD
//		     sheet.addMergedRegion(new CellRangeAddress(2, 2, 9, 14));  // Forecast
//		     sheet.addMergedRegion(new CellRangeAddress(2, 2, 15, 20)); // Booking
//		     sheet.addMergedRegion(new CellRangeAddress(2, 2, 21, 26)); // Load
//		     sheet.addMergedRegion(new CellRangeAddress(2, 2, 27, 29)); // Variance
//		     sheet.addMergedRegion(new CellRangeAddress(2, 2, 30, 31)); // Filling Factor
//		     sheet.addMergedRegion(new CellRangeAddress(2, 4, 32, 32)); // Remarks
//
//		     // --- 3. DATA ROWS & DYNAMIC ROWSPANS ---
//		     int rowIdx = 5;
//		     List<BtLReportsBean> list = resultBean.getlBtlReports();
//
//		     if (list != null && !list.isEmpty()) {
//		         int groupStartRow = rowIdx;
//		         int startListIdx = 0;
//
//		         for (int i = 0; i < list.size(); i++) {
//		             BtLReportsBean rowData = list.get(i);
//		             Row r = sheet.createRow(rowIdx++);
//
//		             String vId = rowData.getVoyageId() != null ? rowData.getVoyageId() : rowData.getVoyageNo();
//		             createCell(r, 0, vId, dataStyle);
//		             createCell(r, 1, rowData.getBsa(), dataStyle);
//		             createCell(r, 2, rowData.getTonnage(), dataStyle);
//		             createCell(r, 3, rowData.getEta(), dataStyle);
//		             createCell(r, 4, rowData.getPol(), dataStyle);
//		             createCell(r, 5, rowData.getBtlTeu(), dataStyle);
//		             createCell(r, 6, rowData.getBtlTonnage(), dataStyle);
//		             createCell(r, 7, rowData.getDestination(), dataStyle);
//		             createCell(r, 8, rowData.getFpod(), dataStyle);
//
//		             // Forecast
//		             createCell(r, 9, rowData.getProjection_20ft(), dataStyle);
//		             createCell(r, 10, rowData.getProjection_40ft(), dataStyle);
//		             createCell(r, 11, rowData.getProjection_20rf(), dataStyle);
//		             createCell(r, 12, rowData.getProjection_40rf(), dataStyle);
//		             createCell(r, 13, rowData.getProjection_teus(), calcStyle);
//		             createCell(r, 14, rowData.getProjectionTonnage(), calcStyle);
//
//		             // Booking
//		             createCell(r, 15, rowData.getBooking_20ft(), dataStyle);
//		             createCell(r, 16, rowData.getBooking_40ft(), dataStyle);
//		             createCell(r, 17, rowData.getBooking_20rf(), dataStyle);
//		             createCell(r, 18, rowData.getBooking_40rf(), dataStyle);
//		             createCell(r, 19, rowData.getBooking_teus(), calcStyle);
//		             createCell(r, 20, rowData.getBookingTonnage(), calcStyle);
//
//		             // Loading
//		             createCell(r, 21, rowData.getLoading_20ft(), dataStyle);
//		             createCell(r, 22, rowData.getLoading_40ft(), dataStyle);
//		             createCell(r, 23, rowData.getLoading_20rf(), dataStyle);
//		             createCell(r, 24, rowData.getLoading_40rf(), dataStyle);
//		             createCell(r, 25, rowData.getLoading_teus(), calcStyle);
//		             createCell(r, 26, rowData.getLoadingTonnage(), calcStyle);
//
//		             // Variances & FF
//		             createCell(r, 27, rowData.getBtlVsFore() != null ? rowData.getBtlVsFore() + "%" : "", calcStyle);
//
//		             Integer v1 = rowData.getBsaBookingVariance();
//		             createCell(r, 28, v1, (v1 != null && v1 < 0) ? negativeStyle : calcStyle);
//
//		             Integer v2 = rowData.getBsaLoadingVariance();
//		             createCell(r, 29, v2, (v2 != null && v2 < 0) ? negativeStyle : calcStyle);
//
//		             createCell(r, 30, rowData.getFf_teus_pct() != null ? rowData.getFf_teus_pct() + "%" : "", calcStyle);
//		             createCell(r, 31, rowData.getFf_tons_pct() != null ? rowData.getFf_tons_pct() + "%" : "", calcStyle);
//		             createCell(r, 32, rowData.getSales_remarks(), dataStyle);
//
//		             // Check for POL boundary
//		             boolean isLastInPol = (i == list.size() - 1) || !isSamePolGroup(rowData, list.get(i + 1));
//
//		             if (isLastInPol) {
//		                 int groupEndRow = rowIdx - 1;
//
//		                 if (groupEndRow > groupStartRow) {
//		                     sheet.addMergedRegion(new CellRangeAddress(groupStartRow, groupEndRow, 0, 0)); // Vessel
//		                     for (int c = 1; c <= 6; c++) {
//		                         sheet.addMergedRegion(new CellRangeAddress(groupStartRow, groupEndRow, c, c)); // BSA/ETA/POL/BTL
//		                     }
//		                     for (int c = 27; c <= 31; c++) {
//		                         sheet.addMergedRegion(new CellRangeAddress(groupStartRow, groupEndRow, c, c)); // Variances & FF
//		                     }
//		                 }
//
//		                 rowIdx = renderPolSubtotal(sheet, rowIdx, rowData, list, startListIdx, i, polSubtotalStyle, negativeStyle);
//		                 groupStartRow = rowIdx;
//		                 startListIdx = i + 1;
//		             }
//		         }
//		     }
//
//		     // --- 4. GRAND TOTAL ROW (DYNAMICALLY RECALCULATED FROM LIST) ---
//		     if (list != null && !list.isEmpty()) {
//		         Row gRow = sheet.createRow(rowIdx);
//		         sheet.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 0, 8));
//
//		         Cell lblCell = gRow.createCell(0);
//		         lblCell.setCellValue("GRAND TOTAL");
//		         lblCell.setCellStyle(grandTotalStyle);
//
//		         for (int k = 1; k <= 8; k++) {
//		             gRow.createCell(k).setCellStyle(grandTotalStyle);
//		         }
//
//		         // Dynamic Grand Total Aggregation (Sums all row details)
//		         int gtF20=0, gtF40=0, gtF20rf=0, gtF40rf=0, gtFTeu=0;
//		         int gtB20=0, gtB40=0, gtB20rf=0, gtB40rf=0, gtBTeu=0;
//		         int gtL20=0, gtL40=0, gtL20rf=0, gtL40rf=0, gtLTeu=0;
//		         double gtFTon=0.0, gtBTon=0.0, gtLTon=0.0;
//		         int gtBtlTeu = 0;
//
//		         for (int i = 0; i < list.size(); i++) {
//		             BtLReportsBean r = list.get(i);
//		             
//		             // Accumulate grouped headers ONCE per POL group to prevent double counting
//		             boolean isFirstInPol = (i == 0) || !isSamePolGroup(list.get(i - 1), r);
//		             if (isFirstInPol) {
//		                 gtBtlTeu += n(r.getBtlTeu());
//		             }
//
//		             gtF20 += n(r.getProjection_20ft()); gtF40 += n(r.getProjection_40ft());
//		             gtF20rf += n(r.getProjection_20rf()); gtF40rf += n(r.getProjection_40rf());
//		             gtFTeu += n(r.getProjection_teus()); gtFTon += d(r.getProjectionTonnage());
//
//		             gtB20 += n(r.getBooking_20ft()); gtB40 += n(r.getBooking_40ft());
//		             gtB20rf += n(r.getBooking_20rf()); gtB40rf += n(r.getBooking_40rf());
//		             gtBTeu += n(r.getBooking_teus()); gtBTon += d(r.getBookingTonnage());
//
//		             gtL20 += n(r.getLoading_20ft()); gtL40 += n(r.getLoading_40ft());
//		             gtL20rf += n(r.getLoading_20rf()); gtL40rf += n(r.getLoading_40rf());
//		             gtLTeu += n(r.getLoading_teus()); gtLTon += d(r.getLoadingTonnage());
//		         }
//
//		         // Formulas matching Angular JS
//		         int gtBtlVsFore = gtBtlTeu != 0 ? (int) Math.round((gtFTeu / (gtBtlTeu * 1.3)) * 100) : 0;
//		         int gtV1 = gtBTeu - gtFTeu;
//		         int gtV2 = gtLTeu - gtBTeu;
//
//		         createCell(gRow, 9, gtF20, grandTotalStyle);
//		         createCell(gRow, 10, gtF40, grandTotalStyle);
//		         createCell(gRow, 11, gtF20rf, grandTotalStyle);
//		         createCell(gRow, 12, gtF40rf, grandTotalStyle);
//		         createCell(gRow, 13, gtFTeu, grandTotalStyle);
//		         createCell(gRow, 14, Math.round(gtFTon * 100.0) / 100.0, grandTotalStyle);
//
//		         createCell(gRow, 15, gtB20, grandTotalStyle);
//		         createCell(gRow, 16, gtB40, grandTotalStyle);
//		         createCell(gRow, 17, gtB20rf, grandTotalStyle);
//		         createCell(gRow, 18, gtB40rf, grandTotalStyle);
//		         createCell(gRow, 19, gtBTeu, grandTotalStyle);
//		         createCell(gRow, 20, Math.round(gtBTon * 100.0) / 100.0, grandTotalStyle);
//
//		         createCell(gRow, 21, gtL20, grandTotalStyle);
//		         createCell(gRow, 22, gtL40, grandTotalStyle);
//		         createCell(gRow, 23, gtL20rf, grandTotalStyle);
//		         createCell(gRow, 24, gtL40rf, grandTotalStyle);
//		         createCell(gRow, 25, gtLTeu, grandTotalStyle);
//		         createCell(gRow, 26, Math.round(gtLTon * 100.0) / 100.0, grandTotalStyle);
//
//		         createCell(gRow, 27, gtBtlVsFore + "%", grandTotalStyle);
//		         createCell(gRow, 28, gtV1, grandTotalStyle);
//		         createCell(gRow, 29, gtV2, grandTotalStyle);
//		         createCell(gRow, 30, "", grandTotalStyle);
//		         createCell(gRow, 31, "", grandTotalStyle);
//		         createCell(gRow, 32, "", grandTotalStyle);
//		     }
//
//		     for (int i = 0; i < 33; i++) {
//		         sheet.setColumnWidth(i, 3800);
//		     }
//
//		     File dir = new File(filePath);
//		     if (!dir.exists()) dir.mkdirs();
//
//		     String fileName = "Performance_Tracker.xlsx";
//		     FileOutputStream fileOut = new FileOutputStream(filePath + "/" + fileName);
//		     workbook.write(fileOut);
//		     fileOut.close();
//
//		     return fileName;
//		 }
//
//		 // --- HELPER METHODS ---
//
//		 private boolean isSamePolGroup(BtLReportsBean r1, BtLReportsBean r2) {
//		     if (r1 == null || r2 == null) return false;
//		     String v1 = r1.getVesselCode() != null ? r1.getVesselCode() : r1.getVesselName();
//		     String v2 = r2.getVesselCode() != null ? r2.getVesselCode() : r2.getVesselName();
//		     String voy1 = r1.getVoyageId() != null ? r1.getVoyageId() : r1.getVoyageNo();
//		     String voy2 = r2.getVoyageId() != null ? r2.getVoyageId() : r2.getVoyageNo();
//		     String pol1 = r1.getPol() != null ? r1.getPol() : "";
//		     String pol2 = r2.getPol() != null ? r2.getPol() : "";
//
//		     return (v1 != null && v1.equals(v2)) && (voy1 != null && voy1.equals(voy2)) && (pol1.equals(pol2));
//		 }
//
//		 private int renderPolSubtotal(XSSFSheet sheet, int excelRowIdx, BtLReportsBean lastRow, 
//		                               List<BtLReportsBean> list, int startListIdx, int endListIdx, 
//		                               XSSFCellStyle style, XSSFCellStyle negStyle) {
//		     
//		     int f20=0, f40=0, f20rf=0, f40rf=0, fTeu=0;
//		     int b20=0, b40=0, b20rf=0, b40rf=0, bTeu=0;
//		     int l20=0, l40=0, l20rf=0, l40rf=0, lTeu=0;
//		     double fTon=0.0, bTon=0.0, lTon=0.0;
//
//		     for (int i = startListIdx; i <= endListIdx; i++) {
//		         BtLReportsBean r = list.get(i);
//		         f20 += n(r.getProjection_20ft()); f40 += n(r.getProjection_40ft());
//		         f20rf += n(r.getProjection_20rf()); f40rf += n(r.getProjection_40rf());
//		         fTeu += n(r.getProjection_teus()); fTon += d(r.getProjectionTonnage());
//
//		         b20 += n(r.getBooking_20ft()); b40 += n(r.getBooking_40ft());
//		         b20rf += n(r.getBooking_20rf()); b40rf += n(r.getBooking_40rf());
//		         bTeu += n(r.getBooking_teus()); bTon += d(r.getBookingTonnage());
//
//		         l20 += n(r.getLoading_20ft()); l40 += n(r.getLoading_40ft());
//		         l20rf += n(r.getLoading_20rf()); l40rf += n(r.getLoading_40rf());
//		         lTeu += n(r.getLoading_teus()); lTon += d(r.getLoadingTonnage());
//		     }
//
//		     Row subRow = sheet.createRow(excelRowIdx++);
//		     sheet.addMergedRegion(new CellRangeAddress(excelRowIdx - 1, excelRowIdx - 1, 0, 8));
//
//		     Cell lbl = subRow.createCell(0);
//		     lbl.setCellValue("Sub Total (" + (lastRow.getPol() != null ? lastRow.getPol() : "") + ")");
//		     lbl.setCellStyle(style);
//
//		     for (int k = 1; k <= 8; k++) {
//		         subRow.createCell(k).setCellStyle(style);
//		     }
//
//		     createCell(subRow, 9, f20, style); createCell(subRow, 10, f40, style);
//		     createCell(subRow, 11, f20rf, style); createCell(subRow, 12, f40rf, style);
//		     createCell(subRow, 13, fTeu, style); createCell(subRow, 14, Math.round(fTon * 100.0) / 100.0, style);
//
//		     createCell(subRow, 15, b20, style); createCell(subRow, 16, b40, style);
//		     createCell(subRow, 17, b20rf, style); createCell(subRow, 18, b40rf, style);
//		     createCell(subRow, 19, bTeu, style); createCell(subRow, 20, Math.round(bTon * 100.0) / 100.0, style);
//
//		     createCell(subRow, 21, l20, style); createCell(subRow, 22, l40, style);
//		     createCell(subRow, 23, l20rf, style); createCell(subRow, 24, l40rf, style);
//		     createCell(subRow, 25, lTeu, style); createCell(subRow, 26, Math.round(lTon * 100.0) / 100.0, style);
//
//		     int actBtlTeu = n(lastRow.getBtlTeu());
//		     int btlVsFore = actBtlTeu != 0 ? (int) Math.round((fTeu / (actBtlTeu * 1.3)) * 100) : 0;
//		     int v1 = bTeu - fTeu;
//		     int v2 = lTeu - bTeu;
//
//		     createCell(subRow, 27, btlVsFore + "%", style);
//		     createCell(subRow, 28, v1, v1 < 0 ? negStyle : style);
//		     createCell(subRow, 29, v2, v2 < 0 ? negStyle : style);
//
//		     createCell(subRow, 30, "", style); createCell(subRow, 31, "", style); createCell(subRow, 32, "", style);
//
//		     return excelRowIdx;
//		 }
//
//		 private void createCell(Row row, int col, Object val, CellStyle style) {
//		     Cell cell = row.createCell(col);
//		     cell.setCellStyle(style);
//		     if (val == null) {
//		         cell.setCellValue("");
//		     } else if (val instanceof Number) {
//		         cell.setCellValue(((Number) val).doubleValue());
//		     } else {
//		         cell.setCellValue(val.toString());
//		     }
//		 }
//
//		 private void setBorders(CellStyle style) {
//		     style.setBorderTop(CellStyle.BORDER_THIN);
//		     style.setBorderBottom(CellStyle.BORDER_THIN);
//		     style.setBorderLeft(CellStyle.BORDER_THIN);
//		     style.setBorderRight(CellStyle.BORDER_THIN);
//		 }
//
//		 private int n(Integer val) { return val != null ? val : 0; }
//		 private double d(String val) { try { return val != null ? Double.parseDouble(val) : 0.0; } catch (Exception e) { return 0.0; } }
//		 
		 
		 
		 @Override
		 public String exportPerformanceTrackerExcel(BtlReportsResultBean resultBean, String filePath, String imagePath) throws Exception {
		     
		     XSSFWorkbook workbook = new XSSFWorkbook();
		     XSSFSheet sheet = workbook.createSheet("Performance Tracker");
		     sheet.setDisplayGridlines(true);

		     // --- COLOR PALETTE (Matching JSP CSS) ---
		     XSSFColor navyHeader = new XSSFColor(new java.awt.Color(38, 53, 72));        // #263548
		     XSSFColor subHeaderOrange = new XSSFColor(new java.awt.Color(242, 201, 171)); // #f2c9ab
		     XSSFColor polSubtotalBg = new XSSFColor(new java.awt.Color(255, 224, 178));   // #ffe0b2
		     XSSFColor calcCellBg = new XSSFColor(new java.awt.Color(252, 244, 237));      // #fcf4ed

		     // --- FONTS ---
		     XSSFFont titleFont = workbook.createFont();
		     titleFont.setBold(true);
		     titleFont.setFontHeightInPoints((short) 16);

		     XSSFFont headerFont = workbook.createFont();
		     headerFont.setBold(true);
		     headerFont.setColor(IndexedColors.WHITE.getIndex());
		     headerFont.setFontHeightInPoints((short) 9);

		     XSSFFont boldFont = workbook.createFont();
		     boldFont.setBold(true);
		     boldFont.setFontHeightInPoints((short) 9);

		     XSSFFont redFont = workbook.createFont();
		     redFont.setBold(true);
		     redFont.setColor(IndexedColors.RED.getIndex());
		     redFont.setFontHeightInPoints((short) 9);

		     // --- STYLES ---
		     XSSFCellStyle titleStyle = workbook.createCellStyle();
		     titleStyle.setFont(titleFont);
		     titleStyle.setAlignment(HorizontalAlignment.CENTER);
		     titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		     XSSFCellStyle thStyle = workbook.createCellStyle();
		     thStyle.setFillForegroundColor(navyHeader);
		     thStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		     thStyle.setFont(headerFont);
		     thStyle.setAlignment(HorizontalAlignment.CENTER);
		     thStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		     thStyle.setWrapText(true);
		     setBorders(thStyle);

		     XSSFCellStyle subHeaderOrangeStyle = workbook.createCellStyle();
		     subHeaderOrangeStyle.cloneStyleFrom(thStyle);
		     subHeaderOrangeStyle.setFillForegroundColor(subHeaderOrange);
		     subHeaderOrangeStyle.setFont(boldFont);

		     XSSFCellStyle dataStyle = workbook.createCellStyle();
		     dataStyle.setAlignment(HorizontalAlignment.CENTER);
		     dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		     setBorders(dataStyle);

		     XSSFCellStyle calcStyle = workbook.createCellStyle();
		     calcStyle.cloneStyleFrom(dataStyle);
		     calcStyle.setFillForegroundColor(calcCellBg);
		     calcStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		     calcStyle.setFont(boldFont);

		     XSSFCellStyle negativeStyle = workbook.createCellStyle();
		     negativeStyle.cloneStyleFrom(calcStyle);
		     negativeStyle.setFont(redFont);

		     XSSFCellStyle polSubtotalStyle = workbook.createCellStyle();
		     polSubtotalStyle.cloneStyleFrom(calcStyle);
		     polSubtotalStyle.setFillForegroundColor(polSubtotalBg);
		     polSubtotalStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		     polSubtotalStyle.setBorderTop(CellStyle.BORDER_MEDIUM);
		     polSubtotalStyle.setBorderBottom(CellStyle.BORDER_MEDIUM);

		     XSSFCellStyle grandTotalStyle = workbook.createCellStyle();
		     grandTotalStyle.cloneStyleFrom(thStyle);
		     grandTotalStyle.setFont(headerFont);
		     grandTotalStyle.setAlignment(HorizontalAlignment.RIGHT);

		     // --- 1. SETUP TOP 3 HEADER ROWS ---
		     for (int i = 0; i < 3; i++) {
		         Row row = sheet.createRow(i);
		         row.setHeightInPoints(20);
		     }

		     // Merge Main Title Area (Columns B1:AC3 / Index 1 to 28)
		     sheet.addMergedRegion(new CellRangeAddress(0, 2, 1, 28));
		     Cell titleCell = sheet.getRow(0).createCell(1);
		     titleCell.setCellValue("PERFORMANCE TRACKER REPORT");
		     titleCell.setCellStyle(titleStyle);

		     // --- 2. RENDER LEFT & RIGHT LOGOS (USING YOUR REFERENCE LOGIC) ---
		     try {
		         File logoFile = new File(imagePath + File.separator + "marsalogo.png");
		         if (!logoFile.exists()) {
		             logoFile = new File(imagePath + File.separator + "logo.png"); // Fallback name check
		         }

		         if (logoFile.exists()) {
		             try (InputStream logoStream = new FileInputStream(logoFile)) {
		                 byte[] imageBytes = IOUtils.toByteArray(logoStream);
		                 int pictureIdx = workbook.addPicture(imageBytes, XSSFWorkbook.PICTURE_TYPE_PNG);
		                 
		                 Drawing drawing = sheet.createDrawingPatriarch();
		                 CreationHelper helper = workbook.getCreationHelper();

		                 // LEFT LOGO ANCHOR (Column A, Rows 0 to 2)
		                 ClientAnchor anchorLeft = helper.createClientAnchor();
		                 anchorLeft.setCol1(0);  anchorLeft.setRow1(0);
		                 anchorLeft.setCol2(2);  anchorLeft.setRow2(3);

		                 // RIGHT LOGO ANCHOR (Column AD to AE / Index 29 to 30, Rows 0 to 2)
		                 ClientAnchor anchorRight = helper.createClientAnchor();
		                 anchorRight.setCol1(31); anchorRight.setRow1(0);
		                 anchorRight.setCol2(33); anchorRight.setRow2(3);

		                 // Create the pictures
		                 drawing.createPicture(anchorLeft, pictureIdx);
		                 drawing.createPicture(anchorRight, pictureIdx);
		             }
		         } else {
		             System.err.println("MARSALINER Logo File not found at path: " + logoFile.getAbsolutePath());
		         }
		     } catch (Exception e) {
		         System.err.println("Error adding logo to Performance Tracker report: " + e.getMessage());
		     }

		     // --- 3. MULTI-LEVEL GRID HEADERS (ROWS 3, 4, 5) ---
		     int headerStartRow = 3;
		     Row r0 = sheet.createRow(headerStartRow);
		     Row r1 = sheet.createRow(headerStartRow + 1);
		     Row r2 = sheet.createRow(headerStartRow + 2);

		     for (int i = 0; i < 33; i++) {
		         r0.createCell(i).setCellStyle(thStyle);
		         r1.createCell(i).setCellStyle(thStyle);
		         r2.createCell(i).setCellStyle(thStyle);
		     }

		     r0.getCell(0).setCellValue("VESSEL NAME - VOYAGE");
		     r0.getCell(1).setCellValue("TRADE SERVICE BSA");
		     r0.getCell(3).setCellValue("ETA");
		     r0.getCell(4).setCellValue("POL");
		     r0.getCell(5).setCellValue("ACTUAL BTL");
		     r0.getCell(7).setCellValue("POD");
		     r0.getCell(8).setCellValue("FPOD");
		     r0.getCell(9).setCellValue("FORECAST (TEU) @ 130% @ 14MT");
		     r0.getCell(15).setCellValue("BOOKING (TEU) @ 110% @ 14MT");
		     r0.getCell(21).setCellValue("LOAD (ACTUALS)");
		     r0.getCell(27).setCellValue("VARIANCE");
		     r0.getCell(30).setCellValue("Filling Factor %");
		     r0.getCell(32).setCellValue("SALES REMARKS");

		     r1.getCell(1).setCellValue("TEUs"); r1.getCell(2).setCellValue("TONs");
		     r1.getCell(5).setCellValue("TEUs"); r1.getCell(6).setCellValue("TONs");
		     
		     r1.getCell(9).setCellValue("20FT"); r1.getCell(10).setCellValue("40FT"); 
		     r1.getCell(11).setCellValue("20RF"); r1.getCell(12).setCellValue("40RF");
		     r1.getCell(13).setCellValue("TTL\n(TEUs)"); r1.getCell(14).setCellValue("TTL\n(TONs)");
		     r1.getCell(13).setCellStyle(subHeaderOrangeStyle); r1.getCell(14).setCellStyle(subHeaderOrangeStyle);

		     r1.getCell(15).setCellValue("20FT"); r1.getCell(16).setCellValue("40FT"); 
		     r1.getCell(17).setCellValue("20RF"); r1.getCell(18).setCellValue("40RF");
		     r1.getCell(19).setCellValue("TTL\n(TEUs)"); r1.getCell(20).setCellValue("TTL\n(TONs)");
		     r1.getCell(19).setCellStyle(subHeaderOrangeStyle); r1.getCell(20).setCellStyle(subHeaderOrangeStyle);

		     r1.getCell(21).setCellValue("20FT"); r1.getCell(22).setCellValue("40FT"); 
		     r1.getCell(23).setCellValue("20RF"); r1.getCell(24).setCellValue("40RF");
		     r1.getCell(25).setCellValue("TTL\n(TEUs)"); r1.getCell(26).setCellValue("LDG\n(TONS)");
		     r1.getCell(25).setCellStyle(subHeaderOrangeStyle); r1.getCell(26).setCellStyle(subHeaderOrangeStyle);

		     r1.getCell(27).setCellValue("BTL\nvs FORE"); r1.getCell(28).setCellValue("S.FCT\nvs BKG"); r1.getCell(29).setCellValue("BKG\nvs ACT LD");
		     r1.getCell(30).setCellValue("TEU"); r1.getCell(31).setCellValue("TONS");

		     // Header Merging
		     sheet.addMergedRegion(new CellRangeAddress(3, 5, 0, 0));   // Vessel
		     sheet.addMergedRegion(new CellRangeAddress(3, 3, 1, 2));   // BSA
		     sheet.addMergedRegion(new CellRangeAddress(3, 4, 3, 3));   // ETA
		     sheet.addMergedRegion(new CellRangeAddress(3, 4, 4, 4));   // POL
		     sheet.addMergedRegion(new CellRangeAddress(3, 3, 5, 6));   // BTL
		     sheet.addMergedRegion(new CellRangeAddress(3, 5, 7, 7));   // POD
		     sheet.addMergedRegion(new CellRangeAddress(3, 5, 8, 8));   // FPOD
		     sheet.addMergedRegion(new CellRangeAddress(3, 3, 9, 14));  // Forecast
		     sheet.addMergedRegion(new CellRangeAddress(3, 3, 15, 20)); // Booking
		     sheet.addMergedRegion(new CellRangeAddress(3, 3, 21, 26)); // Load
		     sheet.addMergedRegion(new CellRangeAddress(3, 3, 27, 29)); // Variance
		     sheet.addMergedRegion(new CellRangeAddress(3, 3, 30, 31)); // Filling Factor
		     sheet.addMergedRegion(new CellRangeAddress(3, 5, 32, 32)); // Remarks

		     // --- 4. DATA ROWS & DYNAMIC ROWSPANS ---
		     int rowIdx = 6;
		     List<BtLReportsBean> list = resultBean.getlBtlReports();

		     if (list != null && !list.isEmpty()) {
		         int groupStartRow = rowIdx;
		         int startListIdx = 0;

		         for (int i = 0; i < list.size(); i++) {
		             BtLReportsBean rowData = list.get(i);
		             Row r = sheet.createRow(rowIdx++);

		             String vId = rowData.getVoyageId() != null ? rowData.getVoyageId() : rowData.getVoyageNo();
		             createCell(r, 0, vId, dataStyle);
		             createCell(r, 1, rowData.getBsa(), dataStyle);
		             createCell(r, 2, rowData.getTonnage(), dataStyle);
		             createCell(r, 3, rowData.getEta(), dataStyle);
		             createCell(r, 4, rowData.getPol(), dataStyle);
		             createCell(r, 5, rowData.getBtlTeu(), dataStyle);
		             createCell(r, 6, rowData.getBtlTonnage(), dataStyle);
		             createCell(r, 7, rowData.getDestination(), dataStyle);
		             createCell(r, 8, rowData.getFpod(), dataStyle);

		             // Forecast
		             createCell(r, 9, rowData.getProjection_20ft(), dataStyle);
		             createCell(r, 10, rowData.getProjection_40ft(), dataStyle);
		             createCell(r, 11, rowData.getProjection_20rf(), dataStyle);
		             createCell(r, 12, rowData.getProjection_40rf(), dataStyle);
		             createCell(r, 13, rowData.getProjection_teus(), calcStyle);
		             createCell(r, 14, rowData.getProjectionTonnage(), calcStyle);

		             // Booking
		             createCell(r, 15, rowData.getBooking_20ft(), dataStyle);
		             createCell(r, 16, rowData.getBooking_40ft(), dataStyle);
		             createCell(r, 17, rowData.getBooking_20rf(), dataStyle);
		             createCell(r, 18, rowData.getBooking_40rf(), dataStyle);
		             createCell(r, 19, rowData.getBooking_teus(), calcStyle);
		             createCell(r, 20, rowData.getBookingTonnage(), calcStyle);

		             // Loading
		             createCell(r, 21, rowData.getLoading_20ft(), dataStyle);
		             createCell(r, 22, rowData.getLoading_40ft(), dataStyle);
		             createCell(r, 23, rowData.getLoading_20rf(), dataStyle);
		             createCell(r, 24, rowData.getLoading_40rf(), dataStyle);
		             createCell(r, 25, rowData.getLoading_teus(), calcStyle);
		             createCell(r, 26, rowData.getLoadingTonnage(), calcStyle);

		             // Variances & FF
		             createCell(r, 27, rowData.getBtlVsFore() != null ? rowData.getBtlVsFore() + "%" : "", calcStyle);

		             Integer v1 = rowData.getBsaBookingVariance();
		             createCell(r, 28, v1, (v1 != null && v1 < 0) ? negativeStyle : calcStyle);

		             Integer v2 = rowData.getBsaLoadingVariance();
		             createCell(r, 29, v2, (v2 != null && v2 < 0) ? negativeStyle : calcStyle);

		             createCell(r, 30, rowData.getFf_teus_pct() != null ? rowData.getFf_teus_pct() + "%" : "", calcStyle);
		             createCell(r, 31, rowData.getFf_tons_pct() != null ? rowData.getFf_tons_pct() + "%" : "", calcStyle);
		             createCell(r, 32, rowData.getSales_remarks(), dataStyle);

		             // Check for POL boundary
		             boolean isLastInPol = (i == list.size() - 1) || !isSamePolGroup(rowData, list.get(i + 1));

		             if (isLastInPol) {
		                 int groupEndRow = rowIdx - 1;

		                 if (groupEndRow > groupStartRow) {
		                     sheet.addMergedRegion(new CellRangeAddress(groupStartRow, groupEndRow, 0, 0)); // Vessel
		                     for (int c = 1; c <= 6; c++) {
		                         sheet.addMergedRegion(new CellRangeAddress(groupStartRow, groupEndRow, c, c)); // BSA/ETA/POL/BTL
		                     }
		                     for (int c = 27; c <= 31; c++) {
		                         sheet.addMergedRegion(new CellRangeAddress(groupStartRow, groupEndRow, c, c)); // Variances & FF
		                     }
		                 }

		                 rowIdx = renderPolSubtotal(sheet, rowIdx, rowData, list, startListIdx, i, polSubtotalStyle, negativeStyle);
		                 groupStartRow = rowIdx;
		                 startListIdx = i + 1;
		             }
		         }
		     }

		     // --- 5. GRAND TOTAL ROW ---
		     if (list != null && !list.isEmpty()) {
		         Row gRow = sheet.createRow(rowIdx);
		         sheet.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 0, 8));

		         Cell lblCell = gRow.createCell(0);
		         lblCell.setCellValue("GRAND TOTAL");
		         lblCell.setCellStyle(grandTotalStyle);

		         for (int k = 1; k <= 8; k++) {
		             gRow.createCell(k).setCellStyle(grandTotalStyle);
		         }

		         int gtF20=0, gtF40=0, gtF20rf=0, gtF40rf=0, gtFTeu=0;
		         int gtB20=0, gtB40=0, gtB20rf=0, gtB40rf=0, gtBTeu=0;
		         int gtL20=0, gtL40=0, gtL20rf=0, gtL40rf=0, gtLTeu=0;
		         double gtFTon=0.0, gtBTon=0.0, gtLTon=0.0;
		         int gtBtlTeu = 0;

		         for (int i = 0; i < list.size(); i++) {
		             BtLReportsBean r = list.get(i);
		             
		             boolean isFirstInPol = (i == 0) || !isSamePolGroup(list.get(i - 1), r);
		             if (isFirstInPol) {
		                 gtBtlTeu += n(r.getBtlTeu());
		             }

		             gtF20 += n(r.getProjection_20ft()); gtF40 += n(r.getProjection_40ft());
		             gtF20rf += n(r.getProjection_20rf()); gtF40rf += n(r.getProjection_40rf());
		             gtFTeu += n(r.getProjection_teus()); gtFTon += d(r.getProjectionTonnage());

		             gtB20 += n(r.getBooking_20ft()); gtB40 += n(r.getBooking_40ft());
		             gtB20rf += n(r.getBooking_20rf()); gtB40rf += n(r.getBooking_40rf());
		             gtBTeu += n(r.getBooking_teus()); gtBTon += d(r.getBookingTonnage());

		             gtL20 += n(r.getLoading_20ft()); gtL40 += n(r.getLoading_40ft());
		             gtL20rf += n(r.getLoading_20rf()); gtL40rf += n(r.getLoading_40rf());
		             gtLTeu += n(r.getLoading_teus()); gtLTon += d(r.getLoadingTonnage());
		         }

		         int gtBtlVsFore = gtBtlTeu != 0 ? (int) Math.round((gtFTeu / (gtBtlTeu * 1.3)) * 100) : 0;
		         int gtV1 = gtBTeu - gtFTeu;
		         int gtV2 = gtLTeu - gtBTeu;

		         createCell(gRow, 9, gtF20, grandTotalStyle);
		         createCell(gRow, 10, gtF40, grandTotalStyle);
		         createCell(gRow, 11, gtF20rf, grandTotalStyle);
		         createCell(gRow, 12, gtF40rf, grandTotalStyle);
		         createCell(gRow, 13, gtFTeu, grandTotalStyle);
		         createCell(gRow, 14, gtFTon, grandTotalStyle);

		         createCell(gRow, 15, gtB20, grandTotalStyle);
		         createCell(gRow, 16, gtB40, grandTotalStyle);
		         createCell(gRow, 17, gtB20rf, grandTotalStyle);
		         createCell(gRow, 18, gtB40rf, grandTotalStyle);
		         createCell(gRow, 19, gtBTeu, grandTotalStyle);
		         createCell(gRow, 20, gtBTon, grandTotalStyle);

		         createCell(gRow, 21, gtL20, grandTotalStyle);
		         createCell(gRow, 22, gtL40, grandTotalStyle);
		         createCell(gRow, 23, gtL20rf, grandTotalStyle);
		         createCell(gRow, 24, gtL40rf, grandTotalStyle);
		         createCell(gRow, 25, gtLTeu, grandTotalStyle);
		         createCell(gRow, 26, gtLTon, grandTotalStyle);

		         createCell(gRow, 27, gtBtlVsFore + "%", grandTotalStyle);
		         createCell(gRow, 28, gtV1, grandTotalStyle);
		         createCell(gRow, 29, gtV2, grandTotalStyle);
		         createCell(gRow, 30, "", grandTotalStyle);
		         createCell(gRow, 31, "", grandTotalStyle);
		         createCell(gRow, 32, "", grandTotalStyle);
		     }

		     for (int i = 0; i < 33; i++) {
		         sheet.setColumnWidth(i, 3800);
		     }

		     File dir = new File(filePath);
		     if (!dir.exists()) dir.mkdirs();

		     String fileName = "Performance_Tracker.xlsx";
		     FileOutputStream fileOut = new FileOutputStream(filePath + "/" + fileName);
		     workbook.write(fileOut);
		     fileOut.close();

		     return fileName;
		 }

		 // --- HELPER METHODS ---

		 private boolean isSamePolGroup(BtLReportsBean r1, BtLReportsBean r2) {
		     if (r1 == null || r2 == null) return false;
		     String v1 = r1.getVesselCode() != null ? r1.getVesselCode() : r1.getVesselName();
		     String v2 = r2.getVesselCode() != null ? r2.getVesselCode() : r2.getVesselName();
		     String voy1 = r1.getVoyageId() != null ? r1.getVoyageId() : r1.getVoyageNo();
		     String voy2 = r2.getVoyageId() != null ? r2.getVoyageId() : r2.getVoyageNo();
		     String pol1 = r1.getPol() != null ? r1.getPol() : "";
		     String pol2 = r2.getPol() != null ? r2.getPol() : "";

		     return (v1 != null && v1.equals(v2)) && (voy1 != null && voy1.equals(voy2)) && (pol1.equals(pol2));
		 }

		 private int renderPolSubtotal(XSSFSheet sheet, int excelRowIdx, BtLReportsBean lastRow, 
		                               List<BtLReportsBean> list, int startListIdx, int endListIdx, 
		                               XSSFCellStyle style, XSSFCellStyle negStyle) {
		     
		     int f20=0, f40=0, f20rf=0, f40rf=0, fTeu=0;
		     int b20=0, b40=0, b20rf=0, b40rf=0, bTeu=0;
		     int l20=0, l40=0, l20rf=0, l40rf=0, lTeu=0;
		     double fTon=0.0, bTon=0.0, lTon=0.0;

		     for (int i = startListIdx; i <= endListIdx; i++) {
		         BtLReportsBean r = list.get(i);
		         f20 += n(r.getProjection_20ft()); f40 += n(r.getProjection_40ft());
		         f20rf += n(r.getProjection_20rf()); f40rf += n(r.getProjection_40rf());
		         fTeu += n(r.getProjection_teus()); fTon += d(r.getProjectionTonnage());

		         b20 += n(r.getBooking_20ft()); b40 += n(r.getBooking_40ft());
		         b20rf += n(r.getBooking_20rf()); b40rf += n(r.getBooking_40rf());
		         bTeu += n(r.getBooking_teus()); bTon += d(r.getBookingTonnage());

		         l20 += n(r.getLoading_20ft()); l40 += n(r.getLoading_40ft());
		         l20rf += n(r.getLoading_20rf()); l40rf += n(r.getLoading_40rf());
		         lTeu += n(r.getLoading_teus()); lTon += d(r.getLoadingTonnage());
		     }

		     Row subRow = sheet.createRow(excelRowIdx++);
		     sheet.addMergedRegion(new CellRangeAddress(excelRowIdx - 1, excelRowIdx - 1, 0, 8));

		     Cell lbl = subRow.createCell(0);
		     lbl.setCellValue("Sub Total (" + (lastRow.getPol() != null ? lastRow.getPol() : "") + ")");
		     lbl.setCellStyle(style);

		     for (int k = 1; k <= 8; k++) {
		         subRow.createCell(k).setCellStyle(style);
		     }

		     createCell(subRow, 9, f20, style); createCell(subRow, 10, f40, style);
		     createCell(subRow, 11, f20rf, style); createCell(subRow, 12, f40rf, style);
		     createCell(subRow, 13, fTeu, style); createCell(subRow, 14, fTon, style);

		     createCell(subRow, 15, b20, style); createCell(subRow, 16, b40, style);
		     createCell(subRow, 17, b20rf, style); createCell(subRow, 18, b40rf, style);
		     createCell(subRow, 19, bTeu, style); createCell(subRow, 20, bTon, style);

		     createCell(subRow, 21, l20, style); createCell(subRow, 22, l40, style);
		     createCell(subRow, 23, l20rf, style); createCell(subRow, 24, l40rf, style);
		     createCell(subRow, 25, lTeu, style); createCell(subRow, 26, lTon, style);

		     int actBtlTeu = n(lastRow.getBtlTeu());
		     int btlVsFore = actBtlTeu != 0 ? (int) Math.round((fTeu / (actBtlTeu * 1.3)) * 100) : 0;
		     int v1 = bTeu - fTeu;
		     int v2 = lTeu - bTeu;

		     createCell(subRow, 27, btlVsFore + "%", style);
		     createCell(subRow, 28, v1, v1 < 0 ? negStyle : style);
		     createCell(subRow, 29, v2, v2 < 0 ? negStyle : style);

		     createCell(subRow, 30, "", style); createCell(subRow, 31, "", style); createCell(subRow, 32, "", style);

		     return excelRowIdx;
		 }

		 // NUMBER-SAFE CELL CREATOR (Converts numeric strings into real POI numbers)
		 private void createCell(Row row, int col, Object val, CellStyle style) {
		     Cell cell = row.createCell(col);
		     cell.setCellStyle(style);

		     if (val == null || val.toString().trim().isEmpty() || "-".equals(val.toString().trim())) {
		         cell.setCellValue("");
		         return;
		     }

		     if (val instanceof Number) {
		         cell.setCellValue(((Number) val).doubleValue());
		         return;
		     }

		     String strVal = val.toString().trim().replace("%", "");
		     try {
		         double num = Double.parseDouble(strVal);
		         cell.setCellValue(num);
		     } catch (NumberFormatException e) {
		         cell.setCellValue(val.toString());
		     }
		 }

		 private void setBorders(CellStyle style) {
		     style.setBorderTop(CellStyle.BORDER_THIN);
		     style.setBorderBottom(CellStyle.BORDER_THIN);
		     style.setBorderLeft(CellStyle.BORDER_THIN);
		     style.setBorderRight(CellStyle.BORDER_THIN);
		 }

		 private int n(Integer val) { return val != null ? val : 0; }
		 private double d(String val) { try { return val != null ? Double.parseDouble(val) : 0.0; } catch (Exception e) { return 0.0; } }
		 
		 @Override
			public void exportAgentPerformance(BtlReportsResultBean resultBean, String path, String imagePath) throws Exception {
				HSSFWorkbook workbook = new HSSFWorkbook();

				// 1. Define Styles
				HSSFCellStyle headerPeach = createStyle(workbook, HSSFColor.LIGHT_ORANGE.index, true, true);
				HSSFCellStyle headerGreen = createStyle(workbook, HSSFColor.LIGHT_GREEN.index, true, true);
				
				// Data Style: Forced Center Alignment (Horizontal & Vertical)
				HSSFCellStyle dataStyle = createStyle(workbook, HSSFColor.WHITE.index, false, true);
				dataStyle.setAlignment(CellStyle.ALIGN_CENTER);
				dataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
				dataStyle.setWrapText(true);

				HSSFCellStyle grandTotalStyle = createStyle(workbook, HSSFColor.DARK_BLUE.index, true, true);
				HSSFFont whiteFont = workbook.createFont();
				whiteFont.setColor(HSSFColor.WHITE.index);
				whiteFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
				grandTotalStyle.setFont(whiteFont);

				HSSFSheet sheet = workbook.createSheet("Agent Forecast");

				// 2. Set Column Widths (Wider for Logos)
				sheet.setColumnWidth(0, 5500);  // VSL / Left Logo
				sheet.setColumnWidth(1, 5000);  // ETA
				sheet.setColumnWidth(9, 9000);  // Customer Name
				sheet.setColumnWidth(18, 5500); // Remarks / Right Logo

				// 3. Headers
				setPerformanceMainHeader(sheet, resultBean, imagePath);
				setPerformanceColumnHeaders(sheet, headerPeach, headerGreen);

				// 4. Data Rows
				setPerformanceDataRows(sheet, resultBean, dataStyle, grandTotalStyle);

				// Auto-size remaining columns
				for (int i = 2; i < 18; i++) {
					if(i != 9) sheet.autoSizeColumn(i);
				}

				try (FileOutputStream fileOut = new FileOutputStream(path)) {
					workbook.write(fileOut);
				}
			}

			private void setPerformanceDataRows(HSSFSheet sheet, BtlReportsResultBean bean, HSSFCellStyle style, HSSFCellStyle grandStyle) {
				int currentRow = 5;
				int groupStartRow = 5;
				String lastGroupKey = "";
				
				// CRITICAL FIX: Filter out any row that doesn't have a customer name.
				// This is the most reliable way to remove subtotal rows and "extra POD" rows.
				List<ForeCastDtlBean> cleanList = new ArrayList<>();
				if (bean.getForecastDtlList() != null) {
					for (ForeCastDtlBean f : bean.getForecastDtlList()) {
						if (f.getCustomer() != null && !f.getCustomer().trim().isEmpty()) { 
							cleanList.add(f);
						}
					}
				}

				for (int i = 0; i < cleanList.size(); i++) {
					ForeCastDtlBean d = cleanList.get(i);
					Row row = sheet.createRow(currentRow);
					row.setHeightInPoints(25); // Taller rows for better centering
					
					String currentGroupKey = (d.getVslVoy() != null ? d.getVslVoy() : "") + "|" + (d.getPol() != null ? d.getPol() : "");

					if (i > 0 && !currentGroupKey.equals(lastGroupKey)) {
						mergeGroupColumns(sheet, groupStartRow, currentRow - 1);
						groupStartRow = currentRow;
					}
					
					lastGroupKey = currentGroupKey;
					renderDataRow(row, d, style);
					currentRow++;
					
					if (i == cleanList.size() - 1 && currentRow > groupStartRow) {
						mergeGroupColumns(sheet, groupStartRow, currentRow - 1);
					}
				}

				// 5. GRAND TOTAL
				Row gRow = sheet.createRow(currentRow);
				gRow.setHeightInPoints(30);
				Cell gCell = gRow.createCell(0);
				gCell.setCellValue("GRAND TOTAL");
				gCell.setCellStyle(grandStyle);
				sheet.addMergedRegion(new CellRangeAddress(currentRow, currentRow, 0, 11));
				
				double[] totals = {
					bean.getGrandTotalF20() != null ? bean.getGrandTotalF20() : 0,
					bean.getGrandTotalF40() != null ? bean.getGrandTotalF40() : 0,
					bean.getGrandTotalF20rf() != null ? bean.getGrandTotalF20rf() : 0,
					bean.getGrandTotalF40rf() != null ? bean.getGrandTotalF40rf() : 0,
					bean.getGrandTotalTeus() != null ? bean.getGrandTotalTeus() : 0,
					bean.getGrandTotalTons() != null ? bean.getGrandTotalTons() : 0
				};

				for (int j = 0; j < 6; j++) {
					Cell c = gRow.createCell(12 + j);
					c.setCellValue(totals[j]);
					c.setCellStyle(grandStyle);
				}
				
				for (int j = 1; j <= 11; j++) {
					gRow.createCell(j).setCellStyle(grandStyle);
				}
				gRow.createCell(18).setCellStyle(grandStyle);
			}

			private void mergeGroupColumns(HSSFSheet sheet, int startRow, int endRow) {
				if (startRow >= endRow) return; 
				for (int col = 0; col <= 6; col++) {
					CellRangeAddress region = new CellRangeAddress(startRow, endRow, col, col);
					sheet.addMergedRegion(region);
					RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, region, sheet, sheet.getWorkbook());
					RegionUtil.setBorderTop(CellStyle.BORDER_THIN, region, sheet, sheet.getWorkbook());
					RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, region, sheet, sheet.getWorkbook());
					RegionUtil.setBorderRight(CellStyle.BORDER_THIN, region, sheet, sheet.getWorkbook());
				}
			}

			private void setPerformanceMainHeader(HSSFSheet sheet, BtlReportsResultBean bean, String imagePath) throws Exception {
				HSSFWorkbook workbook = sheet.getWorkbook();
				HSSFCellStyle titleStyle = workbook.createCellStyle();
				titleStyle.setAlignment(CellStyle.ALIGN_CENTER);
				titleStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
				HSSFFont font = workbook.createFont();
				font.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font.setFontHeightInPoints((short) 18);
				titleStyle.setFont(font);

				for (int i = 0; i < 3; i++) sheet.createRow(i);

				sheet.addMergedRegion(new CellRangeAddress(0, 2, 1, 17));
				Cell titleCell = sheet.getRow(0).createCell(1);
				titleCell.setCellValue("AGENT FORECAST");
				titleCell.setCellStyle(titleStyle);

				try (InputStream is = new FileInputStream(imagePath + File.separator + "marsalogo.png")) {
					byte[] bytes = IOUtils.toByteArray(is);
					int picIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
					Drawing drawing = sheet.createDrawingPatriarch();
					CreationHelper helper = workbook.getCreationHelper();

					// Left Logo
					ClientAnchor anchorLeft = helper.createClientAnchor();
					anchorLeft.setCol1(0); anchorLeft.setRow1(0);
					anchorLeft.setCol2(1); anchorLeft.setRow2(3);
					drawing.createPicture(anchorLeft, picIdx);

					// Right Logo
					ClientAnchor anchorRight = helper.createClientAnchor();
					anchorRight.setCol1(18); anchorRight.setRow1(0);
					anchorRight.setCol2(19); anchorRight.setRow2(3);
					drawing.createPicture(anchorRight, picIdx);
				}
			}

			private void setPerformanceColumnHeaders(HSSFSheet sheet, HSSFCellStyle peach, HSSFCellStyle green) {
				Row row3 = sheet.createRow(3);
				Row row4 = sheet.createRow(4);
				row3.setHeightInPoints(25);
				row4.setHeightInPoints(25);

				String[] rsHeaders = {"VOYAGE", "ETA", "POL"};
				for(int i=0; i<3; i++) {
					Cell c = row3.createCell(i);
					c.setCellValue(rsHeaders[i]);
					c.setCellStyle(peach);
					sheet.addMergedRegion(new CellRangeAddress(3, 4, i, i));
				}

				createColspanHeader(sheet, row3, row4, 3, 4, "TRADE SERVICE BSA", peach, new String[]{"TEUs", "TONs"});
				createColspanHeader(sheet, row3, row4, 5, 6, "ACTUAL BTL", peach, new String[]{"TEUs", "TONs"});

				String[] rsHeaders2 = {"POD", "FPOD", "CUSTOMER NAME", "CUSTOMER CODE", "CARGO TYPE"};
				for(int i=0; i<5; i++) {
					Cell c = row3.createCell(i+7);
					c.setCellValue(rsHeaders2[i]);
					c.setCellStyle(green);
					sheet.addMergedRegion(new CellRangeAddress(3, 4, i+7, i+7));
				}

				createColspanHeader(sheet, row3, row4, 12, 17, "FORECAST", green, new String[]{"20FT", "40FT", "20RF", "40RF", "TTL TEUs", "TTL TONs"});
				
				Cell rem = row3.createCell(18);
				rem.setCellValue("REMARKS");
				rem.setCellStyle(green);
				sheet.addMergedRegion(new CellRangeAddress(3, 4, 18, 18));
			}

			private void renderDataRow(Row row, ForeCastDtlBean d, HSSFCellStyle s) {
				row.createCell(0).setCellValue(d.getVslVoy());
				row.createCell(1).setCellValue(d.getEta());
				row.createCell(2).setCellValue(d.getPol());
				row.createCell(3).setCellValue(d.getBsa() != null ? d.getBsa() : "0");
				row.createCell(4).setCellValue(d.getTonnage() != null ? d.getTonnage() : "0");
				row.createCell(5).setCellValue(d.getBtlTeu() != null ? d.getBtlTeu() : 0);
				row.createCell(6).setCellValue(d.getBtlTonnage() != null ? d.getBtlTonnage() : "0");
				row.createCell(7).setCellValue(d.getPod());
				row.createCell(8).setCellValue(d.getFpod());
				row.createCell(9).setCellValue(d.getCustomer());
				row.createCell(10).setCellValue(d.getCustCode());
				row.createCell(11).setCellValue(d.getCargoType());
				row.createCell(12).setCellValue(d.getF20() != null ? d.getF20() : 0);
				row.createCell(13).setCellValue(d.getF40() != null ? d.getF40() : 0);
				row.createCell(14).setCellValue(d.getF20rf() != null ? d.getF20rf() : 0);
				row.createCell(15).setCellValue(d.getF40rf() != null ? d.getF40rf() : 0);
				row.createCell(16).setCellValue(d.getTeus() != null ? d.getTeus() : 0);
				row.createCell(17).setCellValue(d.getTons() != null ? Double.parseDouble(d.getTons()) : 0);
				row.createCell(18).setCellValue(d.getRemarks());
				for(int j=0; j<=18; j++) row.getCell(j).setCellStyle(s);
			}

			private void createColspanHeader(HSSFSheet s, Row r3, Row r4, int c1, int c2, String txt, HSSFCellStyle st, String[] subs) {
				Cell c = r3.createCell(c1);
				c.setCellValue(txt);
				c.setCellStyle(st);
				s.addMergedRegion(new CellRangeAddress(3, 3, c1, c2));
				for(int i=0; i<subs.length; i++) {
					Cell sc = r4.createCell(c1+i);
					sc.setCellValue(subs[i]);
					sc.setCellStyle(st);
				}
			}

			private HSSFCellStyle createStyle(HSSFWorkbook wb, short color, boolean bold, boolean center) {
				HSSFCellStyle s = wb.createCellStyle();
				s.setFillForegroundColor(color);
				s.setFillPattern(CellStyle.SOLID_FOREGROUND);
				s.setBorderBottom(CellStyle.BORDER_THIN);
				s.setBorderTop(CellStyle.BORDER_THIN);
				s.setBorderRight(CellStyle.BORDER_THIN);
				s.setBorderLeft(CellStyle.BORDER_THIN);
				s.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
				s.setAlignment(center ? CellStyle.ALIGN_CENTER : CellStyle.ALIGN_LEFT);
				if(bold) {
					HSSFFont f = wb.createFont();
					f.setBoldweight(Font.BOLDWEIGHT_BOLD);
					s.setFont(f);
				}
				return s;
			}
		 
}
