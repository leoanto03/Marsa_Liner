package com.feedertech.salesmktg.bksummary;

import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryBean;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryResultBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;

@Repository
public class BookingSummaryDAOImpl implements BookingSummaryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BookingSummaryController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	ExportLogDAO exportdao;

	String whereCond;

	@Override
	public List<BookingSummary> getBookingSummaryReport(BookingSummary bookingSummary, boolean isAgent, String portList) {
		List<BookingSummary> lBookingSummary = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			whereCond = search(bookingSummary);
			if (!isAgent) {
				lBookingSummary = jdbcTemplate.query(BookingSummaryQueryUtil.GETREPORT(null) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(BookingSummary.class));
			} else if (!portList.equalsIgnoreCase(null)) {
				lBookingSummary = jdbcTemplate.query(BookingSummaryQueryUtil.GETREPORT(portList) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(BookingSummary.class));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}
	
	@Override
	public List<BookingSummary> getBookingSummaryReportNew(BookingSummary bookingSummary, boolean isAgent, String portList) {
		List<BookingSummary> lBookingSummary = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			whereCond = search(bookingSummary);
			if (!isAgent) {
				lBookingSummary = jdbcTemplate.query(BookingSummaryQueryUtil.GETREPORTNEW(null) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(BookingSummary.class));
			} else if (!portList.equalsIgnoreCase(null)) {
				lBookingSummary = jdbcTemplate.query(BookingSummaryQueryUtil.GETREPORTNEW(portList) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(BookingSummary.class));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}
	
	@Override
	public boolean getvoyagecheck(BookingSummary bookingSummary) {
		Boolean Success;
		boolean isSuccess=false;

		try {
			Success = jdbcTemplate.queryForObject(BookingSummaryQueryUtil.VOYAGE_CHECK, new Object[] { bookingSummary.getVoyageNo(),bookingSummary.getVoyageNo(),bookingSummary.getVoyageNo(),bookingSummary.getVoyageNo(),bookingSummary.getVoyageNo() },Boolean.class);
			if(Success==true){
				isSuccess=true;
			}else{
				isSuccess=false;
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	public String search(BookingSummary bookingSummary) throws SQLException {
		String whereCond = "voyage_no='" + bookingSummary.getVoyageNo() + "'";
		if (bookingSummary.getPolMultiSelectList().size() > 0) {
			String polcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getPolMultiSelectList());
			String pol = "";
			String[] polseqComma = polcommaValues.split(",");
			for (int i = 0; i < polseqComma.length; i++) {
				pol += "'" + polseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(pol);
			pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and POLSEQ ||'-'|| POL IN  (" + pol + ")";
			
		}
		if (bookingSummary.getPodMultiSelectList().size() > 0) {
			String podcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getPodMultiSelectList());
			String pod = "";
			String[] polseqComma = podcommaValues.split(",");
			for (int i = 0; i < polseqComma.length; i++) {
				pod += "'" + polseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(pod);
			pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and PODSEQ ||'-'|| POD IN  (" + pod + ")";
		}
		if (bookingSummary.getFpodMultiSelectList().size() > 0) {
			String fpodcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getFpodMultiSelectList());
			String fpod = "";
			String[] fpolseqComma = fpodcommaValues.split(",");
			for (int i = 0; i < fpolseqComma.length; i++) {
				fpod += "'" + fpolseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(fpod);
			fpod = str.replace(fpod.lastIndexOf(","), fpod.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and FPOD IN  (" + fpod + ")";
		}
		
		
		if (bookingSummary.getSlot() != null && !bookingSummary.getSlot().isEmpty()) {
			whereCond = whereCond + "and slot  = '" + bookingSummary.getSlot() + "'";
		}
		if (bookingSummary.getStack() != null && !bookingSummary.getStack().isEmpty()) {
			whereCond += " and bd.STACK='" + bookingSummary.getStack() + "'";
		}
		
		if (bookingSummary.getSubSlot() != null && !bookingSummary.getSubSlot().isEmpty()) {
			whereCond += " and bd.subslot='" + bookingSummary.getSubSlot() + "'";
		}
		System.out.println("condition" + whereCond);
		return whereCond;
	}

	@Override
	public BookingSummaryResultBean getvessel(String formCode, String userId) {
		BookingSummaryResultBean objBookingSummaries = new BookingSummaryResultBean();
		List vesselList = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (userId.equalsIgnoreCase("E888")) {
				  vesselList = jdbcTemplate.query(BookingRequestQueryUtil.GET_VESSEL_SUPREETHA, new BeanPropertyRowMapper<>(
							BookingRequestHeader.class), formCode, userId);
					objBookingSummaries.setVesselList(vesselList);
					objBookingSummaries.setMessage("success");				
			} else {
            if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
            	vesselList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(BookingSummary.class),
    					formCode, userId);
    			objBookingSummaries.setVesselList(vesselList);
    			objBookingSummaries.setMessage("success");	
            }
            else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
            	if(userId.matches("E685") || userId.matches("E751") || userId.matches("E1349") || userId.matches("E1348") || userId.matches("E1347") || userId.matches("E829") || userId.matches("E830") || userId.matches("E1416") || userId.matches("E980") || userId.matches("E1141") || userId.matches("E1151") || userId.matches("E1229") || userId.matches("E1244") || userId.matches("E1245") || userId.matches("E1452") || userId.equalsIgnoreCase("E1253") || userId.equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1401")){
            		vesselList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_VESSEL_SIN_JEASON, new BeanPropertyRowMapper<>(BookingSummary.class),
    					formCode, userId);
				} else {
            		vesselList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_VESSEL_SIN, new BeanPropertyRowMapper<>(BookingSummary.class),
    					formCode, userId);
				}
    			objBookingSummaries.setVesselList(vesselList);
    			objBookingSummaries.setMessage("success");
            	
            }
            else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//          	  Other than Dubai
          	  
            	vesselList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_VESSEL_MY, new BeanPropertyRowMapper<>(BookingSummary.class),
    					formCode, userId);
    			objBookingSummaries.setVesselList(vesselList);
    			objBookingSummaries.setMessage("success");
            }
			}	
          	
			
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public BookingSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList) {
		BookingSummaryResultBean objBookingSummaries = new BookingSummaryResultBean();
		List podList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!isAgent) {
				podList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_POL(null), new BeanPropertyRowMapper<>(BookingSummary.class),
						new Object[] { voyageNo });
			} else if (!portList.equalsIgnoreCase(null)) {
				podList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_POL(portList), new BeanPropertyRowMapper<>(
						BookingSummary.class), new Object[] { voyageNo });
			}

			objBookingSummaries.setPolList(podList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public BookingSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList) {
		BookingSummaryResultBean objBookingSummaries = new BookingSummaryResultBean();
		List podList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!isAgent) {
				podList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_POD, new BeanPropertyRowMapper<>(BookingSummary.class),
						new Object[] { voyageNo });
			} else if (!portList.equalsIgnoreCase(null)) {
				podList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_POD, new BeanPropertyRowMapper<>(BookingSummary.class),
						new Object[] { voyageNo });
			}
			objBookingSummaries.setPodList(podList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public BookingSummaryResultBean getvoyage(String vesselId) {
		BookingSummaryResultBean objBookingSummaries = new BookingSummaryResultBean();
		List voyageList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<>(BookingSummary.class),
					new Object[] { vesselId });
			objBookingSummaries.setVoyageList(voyageList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public List getservice(String voyageNo) {
		List lBookingSummary = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_SERVICE, new Object[] { voyageNo });

			for (Map row : rows) {
				BookingSummary bean = new BookingSummary();
				bean.setSectorId((String) row.get("sector_id"));
				bean.setSectorName((String) row.get("sector_name"));
				lBookingSummary.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return lBookingSummary;
	}

	public String getservicecode(String serviceName) {

		String sectorCode = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingSummaryQueryUtil.GET_SERVICECODE + "'" + serviceName + "'");
			sectorCode = (String) bookingReq.get("sector_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in serviceCode", sqle);
		}
		return sectorCode;
	}

	@Override
	public BookingSummaryResultBean getslot() {
		BookingSummaryResultBean resultBean = new BookingSummaryResultBean();
		List slotList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			slotList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_SLOT, new BeanPropertyRowMapper<>(BookingSummary.class));
			resultBean.setSlotList(slotList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	public String getslotId(String slotName) {

		String slotId = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingSummaryQueryUtil.GET_SlOT_ID, new Object[] { slotName });
			slotId = (String) bookingReq.get("mlo_CODE");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotId;

	}

	@Override
	public BookingSummaryResultBean grandReportList(BookingSummary bookingSummary,boolean isAgent,String portList) {
		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<>();
		BookingSummaryDto bkSummary;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(!portList.isEmpty() && !portList.equals("''")){
			whereCond =" and d.pol in("+portList+") ";
		}else{
			whereCond="";
		}
		whereCond+= searchForReport(bookingSummary);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_BOOKING_SUMMARY + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}

			bkSummary.setSum20(BigDecimal.valueOf ((Long)  row.get("T20")));
			bkSummary.setSum40(BigDecimal.valueOf ((Long)  row.get("T40")));
			bkSummary.setTotaltues(BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
			bkSummary.setFlexii20(BigDecimal.valueOf ((Long)  row.get("flexi_20"))) ;
			bkSummary.setFlexii40(BigDecimal.valueOf ((Long)  row.get("flexi_40"))) ;
			bkSummary.setSlotLoss( ((BigDecimal)  row.get("oog_slot_loss"))) ;
			bkSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + bkSummary.getPod();
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(bkSummary);
			} else {
				bookSumMap.put(key, new ArrayList<BookingSummaryDto>());
				bookSumMap.get(key).add(bkSummary);
			}
		}
		Iterator iterator = slotList.iterator();

		// iterating heading
		while (iterator.hasNext()) {
			alSlots.add((String) iterator.next());
		}

		// iterating the result list
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				System.out.println(bookingSummaryDto.getTotaltues());
				totaloFslots.setFlexii20(totaloFslots.getFlexii20().add(bookingSummaryDto.getFlexii20()));
				totaloFslots.setFlexii40(totaloFslots.getFlexii40().add(bookingSummaryDto.getFlexii40()));
				totaloFslots.setSlotLoss(totaloFslots.getSlotLoss().add(bookingSummaryDto.getSlotLoss()));
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
		}

		BookingSummaryResultBean bkrs = new BookingSummaryResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}
	
	@Override
	public BookingSummaryResultBean grandReportListNew(BookingSummary bookingSummary,boolean isAgent,String portList) {
		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<>();
		BookingSummaryDto bkSummary;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(!portList.isEmpty() && !portList.equals("''")){
			whereCond =" and d.pol in("+portList+") ";
		}else{
			whereCond="";
		}
		whereCond+= searchForReport(bookingSummary);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_BOOKING_SUMMARY + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}

			bkSummary.setSum20(BigDecimal.valueOf ((Long)  row.get("T20")));
			bkSummary.setSum40(BigDecimal.valueOf ((Long)  row.get("T40")));
			bkSummary.setTotaltues(BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
			bkSummary.setFlexii20(BigDecimal.valueOf ((Long)  row.get("flexi_20"))) ;
			bkSummary.setFlexii40(BigDecimal.valueOf ((Long)  row.get("flexi_40"))) ;
			bkSummary.setSlotLoss( ((BigDecimal)  row.get("oog_slot_loss"))) ;
			bkSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + bkSummary.getPod();
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(bkSummary);
			} else {
				bookSumMap.put(key, new ArrayList<BookingSummaryDto>());
				bookSumMap.get(key).add(bkSummary);
			}
		}
		Iterator iterator = slotList.iterator();

		// iterating heading
		while (iterator.hasNext()) {
			alSlots.add((String) iterator.next());
		}

		// iterating the result list
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
			    List<String> slotDetails = Arrays.asList(polAndpod[0], polAndpod[1].trim(), slot);
			    objFinal.put(slot, slotDetails);
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			String tempSlot = "";
			Map<String, Object> totaloFslotsnew = new HashMap<>();
			Map<String, Object> totaloFslotsnewslot = new HashMap<>();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {
				
				//totaloFslotsnewslot.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				//totaloFslotsnewslot.put("pol", bookingSummaryDto.getPol());
				//totaloFslotsnewslot.put("pod", bookingSummaryDto.getPod());
				//totaloFslotsnewslot.put("slotshortName", bookingSummaryDto.getSlotshortName());
				totaloFslotsnewslot.put("slot", bookingSummaryDto.getSlot());
				totaloFslotsnewslot.put("sum20", bookingSummaryDto.getSum20());
				totaloFslotsnewslot.put("sum40", bookingSummaryDto.getSum40());
				totaloFslotsnewslot.put("flexii20", bookingSummaryDto.getFlexii20());
				totaloFslotsnewslot.put("flexii40", bookingSummaryDto.getFlexii40());
				totaloFslotsnewslot.put("slotLoss", bookingSummaryDto.getSlotLoss());
				totaloFslotsnewslot.put("totaltues", bookingSummaryDto.getTotaltues());
				totaloFslotsnewslot.put("totlWeight", bookingSummaryDto.getTotlWeight());
				objFinal.put(bookingSummaryDto.getSlot(), totaloFslotsnewslot);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				System.out.println(bookingSummaryDto.getTotaltues());
				totaloFslots.setFlexii20(totaloFslots.getFlexii20().add(bookingSummaryDto.getFlexii20()));
				totaloFslots.setFlexii40(totaloFslots.getFlexii40().add(bookingSummaryDto.getFlexii40()));
				totaloFslots.setSlotLoss(totaloFslots.getSlotLoss().add(bookingSummaryDto.getSlotLoss()));
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			
			totaloFslotsnew.put("sum20", totaloFslots.getSum20());
			totaloFslotsnew.put("sum40", totaloFslots.getSum40());
			totaloFslotsnew.put("flexii20", totaloFslots.getFlexii20());
			totaloFslotsnew.put("flexii40", totaloFslots.getFlexii40());
			totaloFslotsnew.put("slotLoss", totaloFslots.getSlotLoss());
			totaloFslotsnew.put("totaltues", totaloFslots.getTotaltues());
			totaloFslotsnew.put("totlWeight", totaloFslots.getTotlWeight());
			
			
			objFinal.put("TOTAL", totaloFslotsnew);
			finalBookingSummaryList.add(objFinal);
		}

		BookingSummaryResultBean bkrs = new BookingSummaryResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}	
	@Override
	public BookingSummaryResultBean grandReportListSchedule(BookingSummary bookingSummary,boolean isAgent,String portList) {
		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<>();
		BookingSummaryDto bkSummary;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(!portList.isEmpty() && !portList.equals("''")){
			whereCond =" and d.pol in("+portList+") ";
		}else{
			whereCond="";
		}
		whereCond+= searchForReport(bookingSummary);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_BOOKING_SUMMARY + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}

			bkSummary.setSum20(BigDecimal.valueOf ((Long)  row.get("T20")));
			bkSummary.setSum40(BigDecimal.valueOf ((Long)  row.get("T40")));
			bkSummary.setTotaltues(BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
//			bkSummary.setFlexii20(BigDecimal.valueOf ((Long)  row.get("flexi_20"))) ;
//			bkSummary.setFlexii40(BigDecimal.valueOf ((Long)  row.get("flexi_40"))) ;
			bkSummary.setSlotLoss( ((BigDecimal)  row.get("oog_slot_loss"))) ;
			bkSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + bkSummary.getPod();
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(bkSummary);
			} else {
				bookSumMap.put(key, new ArrayList<BookingSummaryDto>());
				bookSumMap.get(key).add(bkSummary);
			}
		}
		Iterator iterator = slotList.iterator();

		// iterating heading
		while (iterator.hasNext()) {
			alSlots.add((String) iterator.next());
		}

		// iterating the result list
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				BookingSummaryDto bean = new BookingSummaryDto();
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				System.out.println(bookingSummaryDto.getTotaltues());
//				totaloFslots.setFlexii20(totaloFslots.getFlexii20().add(bookingSummaryDto.getFlexii20()));
//				totaloFslots.setFlexii40(totaloFslots.getFlexii40().add(bookingSummaryDto.getFlexii40()));
				totaloFslots.setSlotLoss(totaloFslots.getSlotLoss().add(bookingSummaryDto.getSlotLoss()));
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
		}

		BookingSummaryResultBean bkrs = new BookingSummaryResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}

	private String searchForReport(BookingSummary bookingSummary) {
		String whereCond = " and voyage_no='" + bookingSummary.getVoyageNo() + "'";

		if (bookingSummary.getPolMultiSelectList().size() > 0) {
			String polcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getPolMultiSelectList());
			String pol = "";
			String[] polseqComma = polcommaValues.split(",");
			for (int i = 0; i < polseqComma.length; i++) {
				pol += "'" + polseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(pol);
			pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and POLSEQ ||'-'|| POL IN  (" + pol + ")";
			
		}
		if (bookingSummary.getPodMultiSelectList().size() > 0) {
			String podcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getPodMultiSelectList());
			String pod = "";
			String[] polseqComma = podcommaValues.split(",");
			for (int i = 0; i < polseqComma.length; i++) {
				pod += "'" + polseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(pod);
			pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and PODSEQ ||'-'|| POD IN  (" + pod + ")";
		}
		if (bookingSummary.getFpodMultiSelectList().size() > 0) {
			String fpodcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getFpodMultiSelectList());
			String fpod = "";
			String[] fpolseqComma = fpodcommaValues.split(",");
			for (int i = 0; i < fpolseqComma.length; i++) {
				fpod += "'" + fpolseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(fpod);
			fpod = str.replace(fpod.lastIndexOf(","), fpod.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and FPOD IN  (" + fpod + ")";
		}
		if (bookingSummary.getSlot() != null && !bookingSummary.getSlot().isEmpty()) { 
			String Code = bookingSummary.getSlot();
			String mloName = getmloName(Code);
			whereCond = whereCond + " and MLO_SHORT_NAME  = '" + mloName + "'";
		}
		if (bookingSummary.getStack() != null && !bookingSummary.getStack().isEmpty()) {
			whereCond += " and d.STACK='" + bookingSummary.getStack() + "'";
		}
		
		if (bookingSummary.getSubSlot() != null && !bookingSummary.getSubSlot().isEmpty()) {
			whereCond += " and d.subslot ='" + bookingSummary.getSubSlot() + "'";
		}
		return whereCond;
	}

	public String getmloName(String slotCode) {

		String slotShort = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotShort;

	}

	@Override
	public List getAllocationTeus(String vesselId, String sectorId) {

		long serviceId = 0;
		List<BookingSummary> allocationList = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GETSERVICEID, new Object[] { sectorId, vesselId });

			for (Map row : rows) {
				serviceId = (Long) row.get("SERVICE_ID");
			}

			//if (serviceId != "") {
				allocationList = jdbcTemplate.query(BookingSummaryQueryUtil.GETALLOCATIONTEUS_SUMMARY, new BeanPropertyRowMapper<>(
						BookingSummary.class), new Object[] { serviceId });
		//	}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in allocation Tues Summary", e);
		}

		return allocationList;
	}

	@Override
	public List<BookingSummary> getUtilizedTeus(BookingSummary bookingSummary) {
		List<BookingSummary> utilizedList = null;
		try {
			whereCond = search(bookingSummary);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			whereCond = searchForUtilization(bookingSummary);
			utilizedList = jdbcTemplate.query(BookingSummaryQueryUtil.GET_UTILIZATION_SUMMARY + whereCond + " group by pol, pod, MLO_SHORT_NAME ORDER BY  pol, pod, MLO_SHORT_NAME",
					new BeanPropertyRowMapper<>(BookingSummary.class));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return utilizedList;
	}

	public String searchForUtilization(BookingSummary bookingSummary) throws SQLException {
		String whereCond = "H.VOYAGE_NO='" + bookingSummary.getVoyageNo() + "'";
		/*
		 * if (bookingSummary.getPolwithSeq() != null &&
		 * !bookingSummary.getPolwithSeq().isEmpty()) { String PolwithSeq =
		 * (bookingSummary.getPolwithSeq()); String[] splitPol =
		 * PolwithSeq.split("-"); String pol = splitPol[1]; whereCond =
		 * whereCond + "and D.POL ='" + pol + "'"; } if
		 * (bookingSummary.getPodwithSeq() != null &&
		 * !bookingSummary.getPodwithSeq().isEmpty()) { String PodwithSeq =
		 * (bookingSummary.getPodwithSeq()); String[] splitPod =
		 * PodwithSeq.split("-"); String pod = splitPod[1]; whereCond =
		 * whereCond + "and D.POD ='" + pod + "'"; } if
		 * (!("").equals(bookingSummary.getSlot())) { whereCond = whereCond +
		 * "and D.SLOT  = '" + bookingSummary.getSlot() + "'"; }
		 */

		if (bookingSummary.getPolMultiSelectList().size() > 0) {
			String polcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getPolMultiSelectList());
			String pol = "";
			String[] polseqComma = polcommaValues.split(",");
			for (int i = 0; i < polseqComma.length; i++) {
				pol += "'" + polseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(pol);
			pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and POLSEQ ||'-'|| POL IN  (" + pol + ")";
			
		}
		if (bookingSummary.getPodMultiSelectList().size() > 0) {
			String podcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getPodMultiSelectList());
			String pod = "";
			String[] polseqComma = podcommaValues.split(",");
			for (int i = 0; i < polseqComma.length; i++) {
				pod += "'" + polseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(pod);
			pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and PODSEQ ||'-'|| POD IN  (" + pod + ")";
		}
		if (bookingSummary.getFpodMultiSelectList().size() > 0) {
			String fpodcommaValues = StringUtils.collectionToCommaDelimitedString(bookingSummary.getFpodMultiSelectList());
			String fpod = "";
			String[] fpolseqComma = fpodcommaValues.split(",");
			for (int i = 0; i < fpolseqComma.length; i++) {
				fpod += "'" + fpolseqComma[i] + "',";
			}
			StringBuilder str = new StringBuilder(fpod);
			fpod = str.replace(fpod.lastIndexOf(","), fpod.lastIndexOf(",") + 1, "").toString();
			
			whereCond = whereCond + "and FPOD IN  (" + fpod + ")";
		}
		
		if (bookingSummary.getSlot() != null && !bookingSummary.getSlot().isEmpty()) {
			whereCond = whereCond + "and D.slot  = '" + bookingSummary.getSlot() + "'";
		}
		if (bookingSummary.getStack() != null && !bookingSummary.getStack().isEmpty()) {
			whereCond += " and D.STACK='" + bookingSummary.getStack() + "'";
		}
		
		if (bookingSummary.getSubSlot() != null && !bookingSummary.getSubSlot().isEmpty()) {
			whereCond += " and D.subslot='" + bookingSummary.getSubSlot() + "'";
		}
		
		System.out.println("condition" + whereCond);
		return whereCond;
	}

	@Override
	public String getVesselNameById(String vesselCode) {
		String vesselName = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (userDetails.getUserId().equalsIgnoreCase("E888")) {
				vesselName = jdbcTemplate.queryForObject(BookingSummaryQueryUtil.SELECT_VESSEL_NAME_BY_VESSEL_CODE_SUPREETHA, new Object[] { vesselCode },
						String.class);
			} else {
				vesselName = jdbcTemplate.queryForObject(BookingSummaryQueryUtil.SELECT_VESSEL_NAME_BY_VESSEL_CODE, new Object[] { vesselCode },
						String.class);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselName;
	}

	@Override
	public BookingSummaryResultBean getStack() {
		BookingSummaryResultBean objBookingSummaries = new BookingSummaryResultBean();
		List<SelectivityBean> stackList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			stackList = jdbcTemplate.query(BookingSummaryQueryUtil.SELECT_STACK_TBL,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			objBookingSummaries.setStackList(stackList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;

	}

	@Override
	public List<BookingSummary> getProvBookingSummaryReport(BookingSummary bookingSummary, boolean isAgent, String userPort) throws Exception {
		List<BookingSummary> lBookingSummary = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			whereCond = search(bookingSummary);
			if (userDetails.getUserId().equalsIgnoreCase("E888")) {
				lBookingSummary = jdbcTemplate.query(BookingSummaryQueryUtil.GETDRAFTREPORTSUPREETHA + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(BookingSummary.class));
			} else {
			if (!isAgent) {
				lBookingSummary = jdbcTemplate.query(BookingSummaryQueryUtil.GETDRAFTREPORT(null) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(BookingSummary.class));
			} else if (!userPort.equalsIgnoreCase(null)) {
				lBookingSummary = jdbcTemplate.query(BookingSummaryQueryUtil.GETDRAFTREPORT(userPort) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(BookingSummary.class));
			}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lBookingSummary;
	}

	@Override
	public Boolean uploadfile(BookingSummary bean, String bookDtlId) {
		Boolean response =false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update (BookingSummaryQueryUtil.UPDATE_FILE_BOOKING, bean.getDocFile(), bookDtlId);
			response = true;
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return response;
	}

	@Override
	public Double getCntrWght(String type, String cntr, String voyage, String pol, String pod) {
		Double value = 0.0;
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_SUMMARY_DET  ,voyage,pol,pod);
			for (Map row : rows) {
				if((type+cntr).equals("MTY20")){
					value = ((BigDecimal) row.get(type+cntr)).doubleValue() ;
				}
				if((type+cntr).equals("MTY40")){
					value = ((BigDecimal) row.get(type+cntr)).doubleValue() ;
				}
				if((type+cntr).equals("MTY40HC")){
					value = ((BigDecimal) row.get(type+cntr)).doubleValue() ;
				}
				if((type+cntr).equals("LDN20")){
					value = ((BigDecimal) row.get(type+cntr)).doubleValue() ;
				}
				if((type+cntr).equals("LDN40")){
					value = ((BigDecimal) row.get(type+cntr)).doubleValue() ;
				}
				if((type+cntr).equals("LDN40HC")){
					value = ((BigDecimal) row.get(type+cntr)).doubleValue() ;
				}
				if(type=="WEIGHT"){
					value = ((BigDecimal) row.get(type)).doubleValue() ;
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return value;
	}
	
	@Override
	public List<SelectivityBean> getPolByVoyage(String voyageId) {
		List<SelectivityBean> portList = new ArrayList<>();

		try {
			for (String svoyageId : voyageId.split(",")) {
				List<Map<String, Object>> rows;
					rows	 = jdbcTemplate.queryForList(BookingSummaryQueryUtil.sGet_POL, svoyageId);

				for (Map row : rows) {
					SelectivityBean objSelectivityBean = new SelectivityBean();
					objSelectivityBean.setId((String) row.get("id"));
					objSelectivityBean.setText((String) row.get("text"));
					portList.add(objSelectivityBean);
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return portList;
	}
	
	@Override
	public List<SelectivityBean> getPodByVoyage(String voyageId) {
		List<SelectivityBean> portList = new ArrayList<>();

		try {
			for (String svoyageId : voyageId.split(",")) {
				List<Map<String, Object>> rows;
					rows	 = jdbcTemplate.queryForList(BookingSummaryQueryUtil.sGet_POD, svoyageId);

				for (Map row : rows) {
					SelectivityBean objSelectivityBean = new SelectivityBean();
					objSelectivityBean.setId((String) row.get("id"));
					objSelectivityBean.setText((String) row.get("text"));
					portList.add(objSelectivityBean);
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return portList;
	}
	

	@Override
	public FinalLoadingSummaryResultBean excellexportEVG(BookingSummaryResultBean obJLoadingSummaryDTOBean, String filepath, String fileName) {
		String fileNameNew = "";
		FinalLoadingSummaryResultBean beanvalue = new FinalLoadingSummaryResultBean();
		String vessel = "", voyage = "";
		List<String> polList = obJLoadingSummaryDTOBean.getHeaderDetails().getPolMultiSelectList();
		
		
		String Formcode = "F0144";
		String Exporttype=".xlsx";
		String ExportName="BookingSummaryEVG";
		
		vessel = obJLoadingSummaryDTOBean.getHeaderDetails().getVesselId();
		voyage = obJLoadingSummaryDTOBean.getHeaderDetails().getVoyageNo();

		if (obJLoadingSummaryDTOBean.getHeaderDetails().getPolMultiSelectList().size() != 0) {
			polList = obJLoadingSummaryDTOBean.getHeaderDetails().getPolMultiSelectList();
		} else {

			List<Map<String, Object>> portRows = null;
			portRows = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_POL, new Object[] { voyage });
			for (Map<String, Object> row : portRows) {
				polList.add(String.valueOf(row.get("POL")));
			}
		}

		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			for (String port : polList) {
				List<String> podList = new ArrayList<>();
				XSSFSheet sheet1 = wb.createSheet(port);
				
				sheet1.setZoom(10, 11);
				CellStyle style = wb.createCellStyle();
				org.apache.poi.ss.usermodel.Font font = wb.createFont();
				font.setFontHeight((short) 200);
				font.setFontName("Bell MT");
				font.setBoldweight(Font.BOLDWEIGHT_BOLD);
				style.setFont(font);
				style.setAlignment(CellStyle.ALIGN_CENTER);

				XSSFCellStyle my_style2 = wb.createCellStyle();
				my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
				my_style2.setLocked(true);
				my_style2.setFillForegroundColor(IndexedColors.GOLD.index);
				my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
				Font innerFont = wb.createFont();
				innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
				innerFont.setFontName("Gill Sans MT");
				innerFont.setColor(IndexedColors.BLACK.index);
				innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
				innerFont.setFontHeightInPoints((short) 10);
				my_style2.setFont(innerFont);

				XSSFCellStyle styleHead = wb.createCellStyle();
				styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
				styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
				styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				styleHead.setAlignment(styleHead.ALIGN_CENTER);
				styleHead.setLocked(true);
				styleHead.setFillForegroundColor(IndexedColors.GOLD.index);
				styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
				Font fontHead = wb.createFont();
				fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
				fontHead.setFontName("Gill Sans MT");
				fontHead.setColor(IndexedColors.BLACK.index);
				fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
				fontHead.setFontHeightInPoints((short) 10);
				styleHead.setFont(fontHead);

				XSSFCellStyle styleHead2 = wb.createCellStyle();
				styleHead2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				styleHead2.setBorderRight(XSSFCellStyle.BORDER_THIN);
				styleHead2.setBorderTop(XSSFCellStyle.BORDER_THIN);
				styleHead2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				styleHead2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				styleHead2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				styleHead2.setAlignment(styleHead2.ALIGN_CENTER);
				styleHead2.setLocked(true);
				styleHead2.setFillForegroundColor(IndexedColors.LIME.index);
				styleHead2.setFillPattern(styleHead2.SOLID_FOREGROUND);
				Font fontHead2 = wb.createFont();
				fontHead2.setFontHeight(Font.BOLDWEIGHT_BOLD);
				fontHead2.setFontName("Gill Sans MT");
				fontHead2.setColor(IndexedColors.BLACK.index);
				fontHead2.setBoldweight(Font.BOLDWEIGHT_BOLD);
				fontHead2.setFontHeightInPoints((short) 10);
				styleHead2.setFont(fontHead2);

				XSSFCellStyle styleHead3 = wb.createCellStyle();
				styleHead3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				styleHead3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				styleHead3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				styleHead3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				styleHead3.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				styleHead3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				styleHead3.setAlignment(styleHead3.ALIGN_CENTER);
				styleHead3.setLocked(true);
				styleHead3.setFillForegroundColor(IndexedColors.ROYAL_BLUE.index);
				styleHead3.setFillPattern(styleHead3.SOLID_FOREGROUND);
				Font fontHead3 = wb.createFont();
				fontHead3.setFontHeight(Font.BOLDWEIGHT_BOLD);
				fontHead3.setFontName("Gill Sans MT");
				fontHead3.setColor(IndexedColors.BLACK.index);
				fontHead3.setBoldweight(Font.BOLDWEIGHT_BOLD);
				fontHead3.setFontHeightInPoints((short) 10);
				styleHead3.setFont(fontHead3);
				
				XSSFCellStyle styleHeadwithoutBackcolor = wb.createCellStyle();
				styleHeadwithoutBackcolor.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				styleHeadwithoutBackcolor.setBorderRight(XSSFCellStyle.BORDER_THIN);
				styleHeadwithoutBackcolor.setBorderTop(XSSFCellStyle.BORDER_THIN);
				styleHeadwithoutBackcolor.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				styleHeadwithoutBackcolor.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				styleHeadwithoutBackcolor.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
				styleHeadwithoutBackcolor.setAlignment(styleHeadwithoutBackcolor.ALIGN_CENTER);
				styleHeadwithoutBackcolor.setLocked(true);
				styleHeadwithoutBackcolor.setFillForegroundColor(IndexedColors.WHITE.index);
				styleHeadwithoutBackcolor.setFillPattern(styleHeadwithoutBackcolor.SOLID_FOREGROUND);
				Font fontHeadwithoutBackcolor = wb.createFont();
				fontHeadwithoutBackcolor.setFontHeight(Font.BOLDWEIGHT_BOLD);
				fontHeadwithoutBackcolor.setFontName("Gill Sans MT");
				fontHeadwithoutBackcolor.setColor(IndexedColors.BLACK.index);
				fontHeadwithoutBackcolor.setBoldweight(Font.BOLDWEIGHT_BOLD);
				fontHeadwithoutBackcolor.setFontHeightInPoints((short) 10);
				styleHeadwithoutBackcolor.setFont(fontHeadwithoutBackcolor);

				XSSFCellStyle styleHeadDateBold = wb.createCellStyle();
				styleHeadDateBold.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				styleHeadDateBold.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				styleHeadDateBold.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				styleHeadDateBold.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				styleHeadDateBold.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				styleHeadDateBold.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
				styleHeadDateBold.setAlignment(styleHeadDateBold.ALIGN_RIGHT);
				styleHeadDateBold.setLocked(true);
				styleHeadDateBold.setFillForegroundColor(IndexedColors.WHITE.index);
				styleHeadDateBold.setFillPattern(styleHeadDateBold.SOLID_FOREGROUND);
				Font fontHeadDateBold = wb.createFont();
				fontHeadDateBold.setFontHeight(Font.BOLDWEIGHT_BOLD);
				fontHeadDateBold.setFontName("Gill Sans MT");
				fontHeadDateBold.setColor(IndexedColors.BLACK.index);
				fontHeadDateBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
				fontHeadDateBold.setFontHeightInPoints((short) 10);
				styleHeadDateBold.setFont(fontHeadDateBold);

				XSSFCellStyle styleHeadDate = wb.createCellStyle();
				styleHeadDate.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				styleHeadDate.setBorderRight(XSSFCellStyle.BORDER_THIN);
				styleHeadDate.setBorderTop(XSSFCellStyle.BORDER_THIN);
				styleHeadDate.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				styleHeadDate.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				styleHeadDate.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
				styleHeadDate.setAlignment(styleHeadDate.ALIGN_RIGHT);
				styleHeadDate.setLocked(true);
				styleHeadDate.setFillForegroundColor(IndexedColors.WHITE.index);
				styleHeadDate.setFillPattern(styleHeadDate.SOLID_FOREGROUND);
				Font fontHeadDate = wb.createFont();
				fontHeadDate.setFontHeight(Font.BOLDWEIGHT_NORMAL);
				fontHeadDate.setFontName("Gill Sans MT");
				fontHeadDate.setColor(IndexedColors.BLACK.index);
				fontHeadDate.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				fontHeadDate.setFontHeightInPoints((short) 9);
				styleHeadDate.setFont(fontHeadDate);

				XSSFCellStyle styleHeadDateTTL = wb.createCellStyle();
				styleHeadDateTTL.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				styleHeadDateTTL.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				styleHeadDateTTL.setBorderTop(XSSFCellStyle.BORDER_THIN);
				styleHeadDateTTL.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				styleHeadDateTTL.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				styleHeadDateTTL.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
				styleHeadDateTTL.setAlignment(styleHeadDateTTL.ALIGN_RIGHT);
				styleHeadDateTTL.setLocked(true);
				styleHeadDateTTL.setFillForegroundColor(IndexedColors.WHITE.index);
				styleHeadDateTTL.setFillPattern(styleHeadDateTTL.SOLID_FOREGROUND);
				Font fontHeadDateTTL = wb.createFont();
				fontHeadDateTTL.setFontHeight(Font.BOLDWEIGHT_NORMAL);
				fontHeadDateTTL.setFontName("Gill Sans MT");
				fontHeadDateTTL.setColor(IndexedColors.BLACK.index);
				fontHeadDateTTL.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				fontHeadDateTTL.setFontHeightInPoints((short) 9);
				styleHeadDateTTL.setFont(fontHeadDateTTL);

				Font font1 = wb.createFont();
				CellStyle style1 = wb.createCellStyle();
				font1.setFontHeight((short) 200);
				font1.setFontName("Arial Black");
				style1.setFont(font1);
				style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
				style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
				style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
				style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				style1.setAlignment(styleHead.ALIGN_CENTER);

				sheet1.setFitToPage(true);
				sheet1.setMargin((short) 0, 0.20);
				sheet1.setMargin((short) 1, 0.20);
				sheet1.setMargin((short) 2, 0.20);
				sheet1.setMargin((short) 3, 0.20);
				PrintSetup ps = sheet1.getPrintSetup();
				ps.setFitHeight((short) 1);
				ps.setFitWidth((short) 1);
				ps.setFooterMargin(0);
				ps.setLandscape(true);
				ps.setLeftToRight(true);
				ps.setScale((short) 100);
				ps.setPaperSize((short) 9);
				ps.setHeaderMargin(0);

				if (obJLoadingSummaryDTOBean.getHeaderDetails().getPodMultiSelectList().size() != 0) {
					podList = obJLoadingSummaryDTOBean.getHeaderDetails().getPodMultiSelectList();
				} else {

					List<Map<String, Object>> portRows = null;
					portRows = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_POD_NEW, new Object[] { voyage,port });
					for (Map<String, Object> row : portRows) {
						podList.add(String.valueOf(row.get("POD")));
					}
				}
				
				List<FinalLoadingSummaryBean> slotBean = new ArrayList<>();
				List<Map<String, Object>> polSlot = null;
				polSlot = jdbcTemplate.queryForList(BookingSummaryQueryUtil.GET_SLOT_NEW, new Object[] { voyage,port });
				for (Map<String, Object> row : polSlot) {
					FinalLoadingSummaryBean innerBean =  new FinalLoadingSummaryBean();
					innerBean.setSlotCode(String.valueOf(row.get("id")));
					innerBean.setSlotName(String.valueOf(row.get("text")));
					slotBean.add(innerBean);
				}
				
				// heading row

				Row row0 = sheet1.createRow((short) 0);
				Row row1 = sheet1.createRow(1);
				org.apache.poi.ss.usermodel.Cell cell;
				// setHeading(wb, my_style2);

				String service = jdbcTemplate.queryForObject(BookingSummaryQueryUtil.GET_VOYAGE_SERVICE, String.class,voyage);
				String sailingDate = jdbcTemplate.queryForObject(BookingSummaryQueryUtil.GET_SAILING_DATE, String.class,voyage,port);

				cell = row0.createCell((short) 0);
				cell.setCellStyle(styleHead);
				cell.setCellValue(service+" - "+obJLoadingSummaryDTOBean.getHeaderDetails().getVesselName()+" - "+obJLoadingSummaryDTOBean.getHeaderDetails().getVoyageNo() );
				sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 1));

				cell = row0.createCell((short) 1);
				cell.setCellStyle(styleHead);
				cell.setCellValue("");

				cell = row0.createCell((short) 2);
				cell.setCellStyle(styleHead);
				cell.setCellValue("Date : ");

				cell = row0.createCell((short) 3);
				cell.setCellStyle(styleHead);
				cell.setCellValue(sailingDate);

				cell = row0.createCell((short) 4);
				cell.setCellStyle(styleHead);
				cell.setCellValue("");
				for (int i=5; i < ((podList.size() * 6) + 8); i++) {
					cell = row0.createCell((short) i);
					cell.setCellStyle(styleHead);
					cell.setCellValue("");
				}

				for (int j=0; j < ((podList.size() * 6) + 8); j++) {
					cell = row1.createCell((short) j);
					cell.setCellStyle(styleHead);
					cell.setCellValue("");
				}
				cell = row1.createCell((short) 0);
				cell.setCellStyle(my_style2);
				cell.setCellValue("Booking Summary - EVG");

				int pod2Header = 1;
				int headerrow3 = 1;
				int row2Value = 2;
				int row3Value = 3;
				
				Row row2 = sheet1.createRow(row2Value);
				for (int k=0; k < ((podList.size() * 6) + 8); k++) {
					cell = row2.createCell((short) k);
					cell.setCellStyle(styleHead);
					cell.setCellValue("");
				}
				cell = row2.createCell((short) 0);
				cell.setCellStyle(styleHead);
				cell.setCellValue("POD");

				Row row3 = sheet1.createRow(row3Value);
				cell = row3.createCell((short) 0);
				cell.setCellStyle(styleHead);
				cell.setCellValue("CONT");

				Row row4 = sheet1.createRow((short) 4);
				int slotPlusrows = (slotBean.size() * 5) + 4;
				for (int i=4; i<slotPlusrows; i++) {
					row4 =sheet1.createRow(i);
				}

				int innerdata = 0;

				List<FinalLoadingSummaryBean> ttlBean = new ArrayList<>();
				for (String podVal : podList) {
					int dataRow = 4;
					cell = row2.createCell((short) pod2Header);
					cell.setCellStyle(styleHead);
					cell.setCellValue(podVal);
					sheet1.addMergedRegion(new CellRangeAddress(row2Value, (short) row2Value, pod2Header, (short) pod2Header+5));

					cell = row3.createCell((short) headerrow3);
					cell.setCellStyle(styleHead);
					cell.setCellValue("20'");
					headerrow3++;
					cell = row3.createCell((short) headerrow3);
					cell.setCellStyle(styleHead);
					cell.setCellValue("20' WT");
					headerrow3++;
					cell = row3.createCell((short) headerrow3);
					cell.setCellStyle(styleHead);
					cell.setCellValue("40'");
					headerrow3++;
					cell = row3.createCell((short) headerrow3);
					cell.setCellStyle(styleHead);
					cell.setCellValue("40H");
					headerrow3++;
					cell = row3.createCell((short) headerrow3);
					cell.setCellStyle(styleHead);
					cell.setCellValue("45'");
					headerrow3++;
					cell = row3.createCell((short) headerrow3);
					cell.setCellStyle(styleHead);
					cell.setCellValue("40'/45' WT");
					headerrow3++;
					pod2Header = pod2Header+6;

					int ttlIterator = 0;
					for (FinalLoadingSummaryBean slot : slotBean) {
						List<FinalLoadingSummaryBean> innerData = new ArrayList<>();
						innerData = jdbcTemplate.query(BookingSummaryQueryUtil.get_EVG_Date, new Object[] { voyage, port, podVal, slot.getSlotCode() }, new BeanPropertyRowMapper<>(FinalLoadingSummaryBean.class));
						int valuein = 0;
						for (FinalLoadingSummaryBean row : innerData) {
							FinalLoadingSummaryBean totalBean = new FinalLoadingSummaryBean();
							int totalD20 = 0;
							int totalD20W = 0;
							int totalD40 = 0;
							int totalD40h = 0;
							int totalD45 = 0;
							int totalD4045W = 0;
							int innerslotcolumn = innerdata;
							row4 = sheet1.getRow(dataRow);
							
							if (valuein == 0 && innerdata == 0) {
								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHead2);
								cell.setCellValue(slot.getSlotName().toString());
								innerslotcolumn++;
							} else if (valuein == 1 && innerdata == 0) {
								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadwithoutBackcolor);
								cell.setCellValue("RF");
								innerslotcolumn++;
							} else if (valuein == 2 && innerdata == 0) {
								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadwithoutBackcolor);
								cell.setCellValue("DG");
								innerslotcolumn++;
							} else if (valuein == 3 && innerdata == 0) {
								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadwithoutBackcolor);
								cell.setCellValue("MT");
								innerslotcolumn++;
							} else if (valuein == 4 && innerdata == 0) {
								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHead3);
								cell.setCellValue("TTL");
								innerslotcolumn++;
							}
							
							if (valuein == 4) {
								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDateBold);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD20())));
								totalD20 = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD20()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDateBold);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD20w())));
								totalD20W = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD20w()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDateBold);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD40())));
								totalD40 = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD40()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDateBold);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD40h())));
								totalD40h = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD40h()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDateBold);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD45())));
								totalD45 = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD45()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDateBold);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD4045())));
								totalD4045W = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD4045()));
								innerslotcolumn++;
							} else {
								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDate);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD20())));
								totalD20 = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD20()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDate);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD20w())));
								totalD20W = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD20w()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDate);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD40())));
								totalD40 = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD40()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDate);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD40h())));
								totalD40h = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD40h()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDate);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD45())));
								totalD45 = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD45()));
								innerslotcolumn++;

								cell = row4.createCell((short) innerslotcolumn);
								cell.setCellStyle(styleHeadDate);
								cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(row.getD4045())));
								totalD4045W = Integer.valueOf(CommonUtil.returnZeroForNull(row.getD4045()));
								innerslotcolumn++;
								
							}
							dataRow++;
							valuein++;

							totalBean.setTtld20(totalD20);
							totalBean.setTtld40(totalD40);
							totalBean.setTtld40h(totalD40h);
							totalBean.setTtld45(totalD45);
							totalBean.setTtld45(totalD45);
							totalBean.setTtld45(totalD45);
							totalBean.setTues(totalD20 + (totalD40 * 2) + (totalD40h * 2) + (totalD45 * 3));
							totalBean.setTues(totalD20 + (totalD40 * 2) + (totalD40h * 2) + (totalD45 * 3));
							totalBean.setUnits(totalD20 + totalD40 + totalD40h + totalD45 );
							totalBean.setWeight(Double.valueOf(totalD20W) + Double.valueOf(totalD4045W));
							if (innerdata == 0) {
								ttlBean.add(totalBean);	
							} else {
								ttlBean.get(ttlIterator).setTtld20(ttlBean.get(ttlIterator).getTtld20() + totalBean.getTtld20());
								ttlBean.get(ttlIterator).setTtld40(ttlBean.get(ttlIterator).getTtld40() + totalBean.getTtld40());
								ttlBean.get(ttlIterator).setTtld40h(ttlBean.get(ttlIterator).getTtld40h() + totalBean.getTtld40h());
								ttlBean.get(ttlIterator).setTtld45(ttlBean.get(ttlIterator).getTtld45() + totalBean.getTtld45());
								ttlBean.get(ttlIterator).setTues(ttlBean.get(ttlIterator).getTues() + totalBean.getTues());
								ttlBean.get(ttlIterator).setUnits(ttlBean.get(ttlIterator).getUnits() + totalBean.getUnits());
								ttlBean.get(ttlIterator).setWeight(ttlBean.get(ttlIterator).getWeight() + totalBean.getWeight());
							}
							ttlIterator++;
						}						
					}
					if (innerdata == 0) {
						innerdata = innerdata + 7;	
					} else {
						innerdata = innerdata + 6;
					}
					
				}
				cell = row2.createCell((short) pod2Header);
				cell.setCellStyle(styleHead);
				cell.setCellValue("TTL");
				sheet1.addMergedRegion(new CellRangeAddress(row2Value, (short) row2Value, pod2Header, (short) pod2Header+3));
				pod2Header = pod2Header+4;
				
				cell = row3.createCell((short) headerrow3);
				cell.setCellStyle(styleHead);
				cell.setCellValue("20'");
				headerrow3++;
				cell = row3.createCell((short) headerrow3);
				cell.setCellStyle(styleHead);
				cell.setCellValue("40'");
				headerrow3++;
				cell = row3.createCell((short) headerrow3);
				cell.setCellStyle(styleHead);
				cell.setCellValue("40H");
				headerrow3++;
				cell = row3.createCell((short) headerrow3);
				cell.setCellStyle(styleHead);
				cell.setCellValue("45'");
				headerrow3++;
				cell = row2.createCell((short) pod2Header);
				cell.setCellStyle(styleHead);
				cell.setCellValue("TEU");
				sheet1.addMergedRegion(new CellRangeAddress(row2Value, (short) row2Value+1, pod2Header, (short) pod2Header));
				pod2Header++;
				cell = row2.createCell((short) pod2Header);
				cell.setCellStyle(styleHead);
				cell.setCellValue("UNITS");
				sheet1.addMergedRegion(new CellRangeAddress(row2Value, (short) row2Value+1, pod2Header, (short) pod2Header));
				pod2Header++;
				cell = row2.createCell((short) pod2Header);
				cell.setCellStyle(styleHead);
				cell.setCellValue("WEIGHT");
				sheet1.addMergedRegion(new CellRangeAddress(row2Value, (short) row2Value+1, pod2Header, (short) pod2Header));
				pod2Header++;
				
				int ttlRowData = 4;
				int innerIter = 1;
				for (FinalLoadingSummaryBean rowTTL : ttlBean) {
					int ttlColumnData = pod2Header - 7;
					//row4 = sheet1.createRow((short) ttlRowData);
					row4 = sheet1.getRow(ttlRowData);
					      if (innerIter % 5 == 0)
					         System.out.println(innerIter+ "\tis the number is divisible by 5");
					      else
					         System.out.println(innerIter+ "\tThe number is not divisible by 5");
					   
					      
					if (innerIter % 5 == 0) {
						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateBold);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld20().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateBold);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld40().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateBold);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld40h().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateBold);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld45().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateBold);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTues().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateBold);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getUnits().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateBold);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getWeight().toString())));
						ttlColumnData++;
					} else {
						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateTTL);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld20().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateTTL);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld40().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateTTL);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld40h().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateTTL);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTtld45().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateTTL);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getTues().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateTTL);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getUnits().toString())));
						ttlColumnData++;

						cell = row4.createCell((short) ttlColumnData);
						cell.setCellStyle(styleHeadDateTTL);
						cell.setCellValue(Double.valueOf(CommonUtil.returnZeroForNull(rowTTL.getWeight().toString())));
						ttlColumnData++;
					}


					ttlRowData++;
					innerIter++;

				}

				sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 4, (short) pod2Header-1));
				sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 0, (short) pod2Header-1));

				for (int i = 0; i < pod2Header; i++) {
					sheet1.autoSizeColumn(i);
				}
				 
				sheet1.setColumnWidth(0, 20 * 400);
				sheet1.setZoom(10, 11);
				

			}
			writeExcel(wb, filepath, fileName);
			beanvalue.setCode(fileName);
			beanvalue.setSuccess(true);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanvalue;
	}
	
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = filePath + "/" + filePathName + ".xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			workbook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}


	@Override
	public String getsectorCode(String voyageNo) {
		// TODO Auto-generated method stub
		String Sector = "";
		try {
			Sector = jdbcTemplate.queryForObject(BookingSummaryQueryUtil.getsectorCode,new Object[] {voyageNo},String.class);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return Sector;
	}

	
}