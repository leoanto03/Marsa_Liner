package com.feedertech.salesmktg.transhipmentsummary;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.bksummary.BookingSummary;

@Repository
public class TranshipmentSummaryDAOImpl implements TranshipmentSummaryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TranshipmentSummaryController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
//	String whereCond;

	@Override
	public List<TranshipmentSummary> getTranshipmentSummaryReport(TranshipmentSummary transhipmentSummary) {
		List<TranshipmentSummary> lTranshipmentSummary = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// TranshipmentSummary objtranshipmentSummary = new
		// TranshipmentSummary();

		String whereCond;
		try {
			whereCond = search(transhipmentSummary);
			lTranshipmentSummary = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GETTRANSTRANSHIPMENTSUMMARYREPORT + whereCond
					+ " order by bd.pol,bd.fpod", new BeanPropertyRowMapper<>(TranshipmentSummary.class));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lTranshipmentSummary;
	}
	
	@Override
	public List<TranshipmentSummary> getTranshipmentCycleSummaryReport(TranshipmentSummary transhipmentSummary) {
		List<TranshipmentSummary> lTranshipmentSummary = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// TranshipmentSummary objtranshipmentSummary = new
		// TranshipmentSummary();

		String whereCond;
		try {
			whereCond = searchForReportCycle(transhipmentSummary);
			lTranshipmentSummary = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GETTRANSTRANSHIPMENT_CYCLE_SUMMARYREPORT + whereCond
					+ " order by bd.pol,bd.fpod", new BeanPropertyRowMapper<>(TranshipmentSummary.class));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lTranshipmentSummary;
	}

	@Override
	public List<BookingSummary> getBookingSummaryReport(String transDtlId, String bookDtlId) {
		List<BookingSummary> lBookingSummary = new ArrayList<>();

		// BookingSummary objbookingSummary = new BookingSummary();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String whereCond = "bd.TRANSHIPMENT_DTL_ID =? or bd.BOOK_DTL_ID =?";
			lBookingSummary = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GETREPORT + whereCond + " order by bd.pol,bd.pod", new Object[] {
					transDtlId, bookDtlId }, new BeanPropertyRowMapper<>(BookingSummary.class));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}
	
	@Override
	public List<BookingSummary> getBookingSummaryCycleReport(String transDtlId, String bookDtlId) {
		List<BookingSummary> lBookingSummary = new ArrayList<>();

		// BookingSummary objbookingSummary = new BookingSummary();

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			lBookingSummary = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GETREPORT_CYLE , new Object[] {
					transDtlId, transDtlId }, new BeanPropertyRowMapper<>(BookingSummary.class));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}

	@Override
	public List<BookingSummary> bookingsummaryFLS(String bookDtlId) {
		List<BookingSummary> lBookingSummary = new ArrayList<>();
		try {
			lBookingSummary = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GET_TS_DETAILS_BKDTLID, new Object[] {
					 bookDtlId,bookDtlId,bookDtlId }, new BeanPropertyRowMapper<>(BookingSummary.class));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lBookingSummary;
	}
	
	public String search(TranshipmentSummary transhipmentSummary) throws SQLException {

		String whereCond = "voyage_no='" + transhipmentSummary.getVoyageNo() + "'";

		if (transhipmentSummary.getPolWithSeq() != null && !transhipmentSummary.getPolWithSeq().isEmpty()) {
			String PolwithSeq = (transhipmentSummary.getPolWithSeq());
			String[] splitPol = PolwithSeq.split("-");
			String pol = splitPol[1];
			whereCond = whereCond + "and pol ='" + pol + "'";
		}
		if (!("").equals(transhipmentSummary.getFpod())) {
			whereCond = whereCond + "and fpod ='" + transhipmentSummary.getFpod() + "'";
		}

		if (!("").equals(transhipmentSummary.getSlot())) {
			whereCond = whereCond + "and slot  = '" + transhipmentSummary.getSlot() + "'";
		}
		return whereCond;
	}

	@Override
	public TranshipmentSummaryResultBean getvessel(String formCode, String userId) {
		TranshipmentSummaryResultBean objtransBookingSummaries = new TranshipmentSummaryResultBean();
		List vesselList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vesselList = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(
					TranshipmentSummary.class), formCode, userId);
			objtransBookingSummaries.setVesselList(vesselList);
			objtransBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objtransBookingSummaries;
	}

	@Override
	public TranshipmentSummaryResultBean getport(String voyageNo) {
		TranshipmentSummaryResultBean objtransBookingSummaries = new TranshipmentSummaryResultBean();
		List voyageList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GET_PORT, new BeanPropertyRowMapper<>(
					TranshipmentSummary.class), new Object[] { voyageNo });
			objtransBookingSummaries.setPortList(voyageList);
			objtransBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objtransBookingSummaries;
	}

	@Override
	public TranshipmentSummaryResultBean getvoyage(String vesselId) {
		TranshipmentSummaryResultBean objtransBookingSummaries = new TranshipmentSummaryResultBean();
		List voyageList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<>(
					TranshipmentSummary.class), new Object[] { vesselId });
			objtransBookingSummaries.setVoyageList(voyageList);
			objtransBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objtransBookingSummaries;
	}

	@Override
	public List getservice(String voyageNo) {
		List ltranshipmentSummary = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentSummaryQueryUtil.GET_SERVICE, new Object[] { voyageNo });

			for (Map row : rows) {
				BookingSummary bean = new BookingSummary();
				bean.setSectorId((String) row.get("sector_id"));
				bean.setSectorName((String) row.get("sector_name"));
				ltranshipmentSummary.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return ltranshipmentSummary;
	}

	public String getservicecode(String serviceName) {

		String sectorCode = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentSummaryQueryUtil.GET_SERVICECODE + "'" + serviceName + "'");
			sectorCode = (String) bookingReq.get("sector_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in serviceCode", sqle);
		}
		return sectorCode;
	}

	@Override
	public TranshipmentSummaryResultBean getslot() {
		TranshipmentSummaryResultBean resultBean = new TranshipmentSummaryResultBean();
		List slotList = new ArrayList();
		try {
			slotList = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GET_SLOT, new BeanPropertyRowMapper<>(
					TranshipmentSummary.class));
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
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentSummaryQueryUtil.GET_SlOT_ID, new Object[] { slotName });
			slotId = (String) bookingReq.get("mlo_CODE");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotId;

	}

	@Override
	public TranshipmentSummaryResultBean getPot() {
		TranshipmentSummaryResultBean resultBean = new TranshipmentSummaryResultBean();
		List<TranshipmentSummary> potList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			potList = jdbcTemplate.query(TranshipmentSummaryQueryUtil.sPotDropDown, new BeanPropertyRowMapper<>(
					TranshipmentSummary.class));
			resultBean.setPotList(potList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public TranshipmentSummaryResultBean grandReportList(TranshipmentSummary transhipmentSummary) {
		// Create DTO
		// Initialize Set for holding slots find and insert
		// Initialize Hashmap for holding key as POL and POD
		// Run the Query and get the data
		// loop through the records
		// check whether the Slot available in the Arraylist and push
		// find and insert the POL and POD as key with separator ~
		// MUN~JAL=>{Object1}
		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		// alSlots.add("POL");
		// alSlots.add("POD");
		Map<String, ArrayList<TranshipmentSummaryDto>> bookSumMap = new HashMap<>();
		TranshipmentSummaryDto tbSummary;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String whereCond  = searchForReport(transhipmentSummary);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentSummaryQueryUtil.GET_TRANS_BOOKING_SUMMARY + whereCond
				+ "group by VOYAGE_NO, pol, fpod, MLO_SHORT_NAME ORDER BY  pol, fpod, MLO_SHORT_NAME");
		System.out.println("grand report result");
		System.out.println(rows);
		for (Map row : rows) {
			tbSummary = new TranshipmentSummaryDto();
			tbSummary.setPol(String.valueOf(row.get("pol")));
			tbSummary.setFpod(String.valueOf(row.get("fpod")));
			tbSummary.setSum20(BigDecimal.valueOf ((Long)  row.get("T20")));
			tbSummary.setSum40(BigDecimal.valueOf ((Long)  row.get("T40")));
			tbSummary.setTotaltues(BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
			tbSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
			tbSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + String.valueOf(row.get("fpod"));
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(tbSummary);
			} else {
				bookSumMap.put(key, new ArrayList<TranshipmentSummaryDto>());
				bookSumMap.get(key).add(tbSummary);
			}
		}
		Iterator iterator = slotList.iterator();

		// iterating heading
		while (iterator.hasNext()) {
			alSlots.add((String) iterator.next());
		}

		// iterating the result list
		List<Map<String, Object>> finalTranshipmentSummaryList = new ArrayList<>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("FPOD", polAndpod[1]);
			for (String slot : alSlots) {
				objFinal.put(slot, new TranshipmentSummaryDto(polAndpod[0], polAndpod[1], slot));
			}
			ArrayList<TranshipmentSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<TranshipmentSummaryDto>) pair.getValue();
			TranshipmentSummaryDto totaloFslots = new TranshipmentSummaryDto();
			for (TranshipmentSummaryDto transhipmentSummaryDto : finalbookSumMap) {
				objFinal.put(transhipmentSummaryDto.getSlot(), transhipmentSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(transhipmentSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(transhipmentSummaryDto.getSum40()));
				System.out.println(transhipmentSummaryDto.getTotaltues());
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						transhipmentSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : transhipmentSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						transhipmentSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : transhipmentSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalTranshipmentSummaryList.add(objFinal);
		}
		TranshipmentSummaryResultBean bkrs = new TranshipmentSummaryResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalTranshipmentSummaryList);
		return bkrs;
	}
	
	@Override
	public TranshipmentSummaryResultBean grandCycleReportList(TranshipmentSummary transhipmentSummary) {
		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		Map<String, ArrayList<TranshipmentSummaryDto>> bookSumMap = new HashMap<>();
		TranshipmentSummaryDto tbSummary;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String whereCond  = searchForReportCycle(transhipmentSummary);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentSummaryQueryUtil.GET_TRANS_CYCLE_BOOKING_SUMMARY + whereCond
				+ ")  group by VOYAGE_NO, pol, fpod, MLO_SHORT_NAME ORDER BY  pol, fpod, MLO_SHORT_NAME");
		System.out.println("grand report result");
		System.out.println(rows);
		for (Map row : rows) {
			tbSummary = new TranshipmentSummaryDto();
			tbSummary.setPol(String.valueOf(row.get("pol")));
			tbSummary.setFpod(String.valueOf(row.get("fpod")));
			tbSummary.setSum20(BigDecimal.valueOf ((Long)  row.get("T20")));
			tbSummary.setSum40(BigDecimal.valueOf ((Long)  row.get("T40")));
			tbSummary.setTotaltues(BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
			tbSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
			tbSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + String.valueOf(row.get("fpod"));
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(tbSummary);
			} else {
				bookSumMap.put(key, new ArrayList<TranshipmentSummaryDto>());
				bookSumMap.get(key).add(tbSummary);
			}
		}
		Iterator iterator = slotList.iterator();

		// iterating heading
		while (iterator.hasNext()) {
			alSlots.add((String) iterator.next());
		}

		// iterating the result list
		List<Map<String, Object>> finalTranshipmentSummaryList = new ArrayList<>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("FPOD", polAndpod[1]);
			for (String slot : alSlots) {
				objFinal.put(slot, new TranshipmentSummaryDto(polAndpod[0], polAndpod[1], slot));
			}
			ArrayList<TranshipmentSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<TranshipmentSummaryDto>) pair.getValue();
			TranshipmentSummaryDto totaloFslots = new TranshipmentSummaryDto();
			for (TranshipmentSummaryDto transhipmentSummaryDto : finalbookSumMap) {
				objFinal.put(transhipmentSummaryDto.getSlot(), transhipmentSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(transhipmentSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(transhipmentSummaryDto.getSum40()));
				System.out.println(transhipmentSummaryDto.getTotaltues());
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						transhipmentSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : transhipmentSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						transhipmentSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : transhipmentSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalTranshipmentSummaryList.add(objFinal);
		}
		TranshipmentSummaryResultBean bkrs = new TranshipmentSummaryResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalTranshipmentSummaryList);
		return bkrs;
	}

	private String searchForReport(TranshipmentSummary transhipmentSummary) {
		String whereCond = "voyage_no='" + transhipmentSummary.getVoyageNo() + "'";

		if (transhipmentSummary.getPolWithSeq() != null && !transhipmentSummary.getPolWithSeq().isEmpty()) {
			String PolwithSeq = (transhipmentSummary.getPolWithSeq());
			String[] splitPol = PolwithSeq.split("-");
			String pol = splitPol[1];
			whereCond = whereCond + "and pol ='" + pol + "'";
		}

		if (!("").equals(transhipmentSummary.getSlot())) {
			String Code = transhipmentSummary.getSlot();
			String mloName = getmloName(Code);
			whereCond = whereCond + "and MLO_SHORT_NAME  = '" + mloName + "'";
		}
		System.out.println("Grand Report where cond");
		System.out.println(whereCond);
		return whereCond;
	}
	
	private String searchForReportCycle(TranshipmentSummary transhipmentSummary) {
		String whereCond = "  ";
		String pol="",pod="",fpod="",mlo="";
		if (transhipmentSummary.getPoll()!=null &&  transhipmentSummary.getPoll().size()>0 ) {
			for (int i = 0; i < transhipmentSummary.getPoll().size(); i++) {
				pol += "'" + transhipmentSummary.getPoll().get(i) + "',";
			}
			StringBuilder str = new StringBuilder(pol);
			pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
		}
		
		if (transhipmentSummary.getPodl()!=null &&  transhipmentSummary.getPodl().size()>0 ) {
			for (int i = 0; i < transhipmentSummary.getPodl().size(); i++) {
				pod += "'" + transhipmentSummary.getPodl().get(i) + "',";
			}
			StringBuilder str = new StringBuilder(pod);
			pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();	
		}
		
		if (transhipmentSummary.getFpd()!=null &&  transhipmentSummary.getFpd().size()>0 ) {
			for (int i = 0; i < transhipmentSummary.getFpd().size(); i++) {
				fpod += "'" + transhipmentSummary.getFpd().get(i) + "',";
			}
			StringBuilder str = new StringBuilder(fpod);
			fpod = str.replace(fpod.lastIndexOf(","), fpod.lastIndexOf(",") + 1, "").toString();	
		}
		
		if (transhipmentSummary.getMloshtname()!=null &&  transhipmentSummary.getMloshtname().size()>0 ) {
			for (int i = 0; i < transhipmentSummary.getMloshtname().size(); i++) {
				mlo += "'" + transhipmentSummary.getMloshtname().get(i) + "',";
			}
			StringBuilder str = new StringBuilder(mlo);
			mlo = str.replace(mlo.lastIndexOf(","), mlo.lastIndexOf(",") + 1, "").toString();	
		}
		
		if(pol!=null && !pol.isEmpty()){
			whereCond = whereCond + " and bd.polseq||'-'||bd.pol in(" + pol + ")";
		}
		
		if(pod!=null && !pod.isEmpty()){
			whereCond = whereCond + " and bd.podseq||'-'||bd.pod in(" + pod + ")";
		}
		
		if(fpod!=null && !fpod.isEmpty()){
			whereCond = whereCond + " and bd.fpod in(" + fpod + ")";
		}
		
		if(mlo!=null && !mlo.isEmpty()){
			whereCond = whereCond + " and bd.mlo in(" + mlo + ")";
		}
		 
		if(transhipmentSummary.getVoyageNo()!=null && !transhipmentSummary.getVoyageNo().isEmpty()){
			whereCond = whereCond + " and bh.voyage_no in('" + transhipmentSummary.getVoyageNo() + "')";
		}
		
		if(transhipmentSummary.getSlot()!=null && !transhipmentSummary.getSlot().isEmpty()){
			whereCond = whereCond + " and bd.slot in('" + transhipmentSummary.getSlot() + "')";
		}
		
		if(transhipmentSummary.getSubslot() !=null && !transhipmentSummary.getSubslot().isEmpty()){
			whereCond = whereCond + " and bd.subslot in('" + transhipmentSummary.getSubslot() + "')";
		}
		
		if(transhipmentSummary.getStack()!=null && !transhipmentSummary.getStack().isEmpty()){
			whereCond = whereCond + " and bd.stack like '%" + transhipmentSummary.getStack() + "%' ";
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
	public List<TranshipmentSummary> exportDfReport(TranshipmentSummary objGeneralLedgerBean) {
		List<TranshipmentSummary> lGeneralLedgerList = new ArrayList<>();
		try {
			
			List<String> fpodCodes = objGeneralLedgerBean.getFpd();
			String fpod = "";
			for (int i = 0; i < fpodCodes.size(); i++) {
				if (fpod == "") {
					fpod = "'" + fpodCodes.get(i) + "'";
				} else {
					fpod += "," + "'" + fpodCodes.get(i) + "'";
				}
			}
			
			
			List<String> mloCodes = objGeneralLedgerBean.getMloshtname();
			String mlo = "";
			for (int i = 0; i < mloCodes.size(); i++) {
				if (mlo == "") {
					mlo = "'" + mloCodes.get(i) + "'";
				} else {
					mlo += "," + "'" + mloCodes.get(i) + "'";
				}
			}
			
			List<String> podCodes = objGeneralLedgerBean.getPodl();
			String pod = "";
			for (int i = 0; i < podCodes.size(); i++) {
				if (pod == "") {
					pod = "'" + podCodes.get(i) + "'";
				} else {
					pod += "," + "'" + podCodes.get(i) + "'";
				}
			}
			
			
			List<String> polCodes = objGeneralLedgerBean.getPoll();
			String pol = "";
			for (int i = 0; i < polCodes.size(); i++) {
				if (pol == "") {
					pol = "'" + polCodes.get(i) + "'";
				} else {
					pol += "," + "'" + polCodes.get(i) + "'";
				}
			}
			
			String whereCond = "";
			
			if(objGeneralLedgerBean.getVesselName()!= ""){
				
				whereCond += " AND vessel_name = '" + objGeneralLedgerBean.getVesselName() + "'";
							
			}
			
			if(objGeneralLedgerBean.getVoyageNo()!= ""){
				
				whereCond += " AND l.voyage_id = '" + objGeneralLedgerBean.getVoyageNo()	 + "'";
				
			}
			
			if(pol!= ""){
				
				whereCond += " AND port_sequence||'-'||l.pol in ( " + pol + ")";
				
			}
			
			if(pod!= ""){
				
				whereCond += " AND pod_seq||'-'||l.pod in ( " + pod + ")";
				
			}
			
			if(fpod!= ""){
				
				whereCond += " AND l.fpod in ( " + fpod + ")";
				
			}
			
			if(mlo!= ""){
				
				whereCond += " AND l.mlo in ( " + mlo + ")";
				
			}


			
			lGeneralLedgerList = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GET_DF_REPORT + whereCond,
					new Object[] {},
					new BeanPropertyRowMapper<>(TranshipmentSummary.class));
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}

}