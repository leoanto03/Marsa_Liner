package com.feedertech.salesmktg.provBkgRequest;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bkgrequest.BookingFilterBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.feedertech.salesmktg.bksummary.BookingSummaryDto;

@Repository
public class ProvBookingRequestDAOImpl implements ProvBookingRequestDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ProvBookingRequestController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public List<ProvBookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId, boolean isAgent, String portList) {
		List<ProvBookingRequestHeader> lBookingRequest = new ArrayList<ProvBookingRequestHeader>();

		if (!isAgent) {
			lBookingRequest = jdbcTemplate.query(ProvBookingRequestQueryUtil.GETBOOKINGREQUESTLIST(null), new BeanPropertyRowMapper<ProvBookingRequestHeader>(
					ProvBookingRequestHeader.class), formCode, userId);
		} else if (!portList.equalsIgnoreCase(null)) {
			lBookingRequest = jdbcTemplate.query(ProvBookingRequestQueryUtil.GETBOOKINGREQUESTLIST(portList), new BeanPropertyRowMapper<ProvBookingRequestHeader>(
					ProvBookingRequestHeader.class), formCode, userId);
		}

		return lBookingRequest;
	}

	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List getslot() {
		List lBookingRequest = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_SLOT);
			for (Map<String, Object> row : rows) {
				ProvBookingRequest bean = new ProvBookingRequest();
				bean.setSlot((String) row.get("mlo_CODE"));
				bean.setSlotName((String) row.get("mlo_NAME"));
				bean.setSlotShortName((String) row.get("MLO_SHORT_NAME"));
				lBookingRequest.add(bean);
			}
		} catch (EmptyResultDataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return lBookingRequest;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public ProvBookingRequestResultBean getvessel(String formCode, String userId) {
		ProvBookingRequestResultBean objBookingSummaries = new ProvBookingRequestResultBean();
		try {
			List vesselList = jdbcTemplate.query(ProvBookingRequestQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<ProvBookingRequestHeader>(ProvBookingRequestHeader.class), formCode,
					userId);
			objBookingSummaries.setVesselList(vesselList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public ProvBookingRequestResultBean getvoyage(String vesselId) {
		ProvBookingRequestResultBean objBookingSummaries = new ProvBookingRequestResultBean();
		try {
			List voyageList = jdbcTemplate.query(ProvBookingRequestQueryUtil.GET_VOYAGE_SERVICE, new BeanPropertyRowMapper<ProvBookingRequestHeader>(ProvBookingRequestHeader.class),
					new Object[] { vesselId });
			objBookingSummaries.setVoyageList(voyageList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

		
	public String getvesselcapacity(String vessel, String sector) {
		String vesselCapacity = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.VESSELCAPACITY, new Object[] { vessel, sector });
			for (Map<String, Object> row : rows) {
				vesselCapacity = String.valueOf(row.get("TOTAL_CAPACITY"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}

		return vesselCapacity;

	}

	@Override
	public String getweight(String vessel, String sector) {
		String weight = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.WEIGHT, new Object[] { vessel, sector });
			for (Map<String, Object> row : rows) {
				weight = String.valueOf(row.get("TOTAL_WEIGHT"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}

		return weight;

	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List getmlo() {
		List lBookingRequest = new ArrayList();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_MLO);
		for (Map<String, Object> row : rows) {
			ProvBookingRequest bean = new ProvBookingRequest();
			bean.setMlo((String) row.get("MLO_CODE"));
			bean.setMloshort((String) row.get("MLO_SHORT_NAME"));
			lBookingRequest.add(row.get("MLO_SHORT_NAME"));
		}
		return lBookingRequest;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List getpol(String voyageNo, boolean isAgent, String portLists) {
		List lBookingRequest = new ArrayList();
		List<Map<String, Object>> rows = null;
		if (!isAgent) {
			rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_POL(null), new Object[] { voyageNo });
		} else if (!portLists.equalsIgnoreCase(null)) {
			rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_POL(portLists), new Object[] { voyageNo });
		}

		for (Map<String, Object> row : rows) {
			ProvBookingRequest bean = new ProvBookingRequest();
			int seq = Integer.valueOf(String.valueOf(row.get("port_sequence")));
			String port = (String) row.get("from_port_id");
			String booking = (String) row.get("isBooking");
			boolean isBooked = Boolean.parseBoolean(booking);
			String portList = seq + "-" + port;
			bean.setPortCode(portList);
			bean.setIsBooked(isBooked);
			lBookingRequest.add(bean);
		}
		return lBookingRequest;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List getpod(String voyageNo, boolean isAgent, String portLists) {
		List lBookingRequest = new ArrayList();

		List<Map<String, Object>> rows = null;

		if (!isAgent) {
			rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_POD, new Object[] { voyageNo });
		} else if (!portLists.equalsIgnoreCase(null)) {
			rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_POD, new Object[] { voyageNo });
		}

		for (Map<String, Object> row : rows) {
			ProvBookingRequest bean = new ProvBookingRequest();
			int seq = Integer.valueOf(String.valueOf(row.get("port_sequence")));
			String port = (String) row.get("from_port_id");
			String portList = seq + "-" + port;
			bean.setPortCode(portList);
			lBookingRequest.add(bean);
		}

		return lBookingRequest;
	}

	String bookingRequestNo;

	@Override
	public ProvBookingRequestResultBean addBookingRequest(ProvBookingRequestDTO bookingRequestData, boolean isAgent, String portList) throws CustomException {
		boolean isAdded = false;
		
		String createdBy = bookingRequestData.getUserId();
		ProvBookingRequestHeader bookingRequestHeader = bookingRequestData.getBookingRequestHeader();
		List<ProvBookingRequest> bookingRequest = bookingRequestData.getBookingRequest();
		ProvBookingRequestResultBean objbookingRequestEdit = new ProvBookingRequestResultBean();
		String polEdit = "";
		String bookingDate;
		java.sql.Timestamp timeStampDate;
		try {
			String type = bookingRequestHeader.getTranshipmentType();
			String mode = bookingRequestHeader.getMode();
			String vesselId = bookingRequestHeader.getVesselId();
			String voyageNo = bookingRequestHeader.getVoyageNo();
			bookingDate = bookingRequestHeader.getBookReqDt();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			timeStampDate = new Timestamp(date.getTime());
			int totalMoves = bookingRequestHeader.getMoves();
			String serviceId = bookingRequestHeader.getSectorId();
			String slotShortName, mloName, mlo = null, slot = null, pol = null, pod = null, stack = null, fpod = null;
			for (int i = 0; i < bookingRequest.size(); i++) {
				slotShortName = (bookingRequest.get(i)).getSlotShortName();
				mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "") {
					mlo = getMloId(mloName);
					slot = getslotId(slotShortName);

					stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest.get(i).getStackCode();
					String PolwithSeq = (bookingRequest.get(i)).getPol();
					String PodwithSeq = (bookingRequest.get(i)).getPod();

					// IM51 = (bookingRequest.get(i)).get
					String[] splitPol = PolwithSeq.split("-");
					String[] splitPod = PodwithSeq.split("-");
					pol = splitPol[1];
					pod = splitPod[1];
					polEdit += polEdit.equals("") ? ("'" + (bookingRequest.get(i)).getPol() + "'") : (",'" + (bookingRequest.get(i)).getPol() + "'");
					fpod = (bookingRequest.get(i)).getFpod();
					if (!fpod.equals(pod)) {
						break;
					}
				}

			}

			bookingRequestNo = generateBookingRequestNo();
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER };
			Object[] params = new Object[] { bookingRequestNo, vesselId, voyageNo, serviceId, type, mode, createdBy, totalMoves };

			jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_PROV_BOOKING_REQUEST_HEADER, params, types);

			for (int i = 0; i < bookingRequest.size(); i++) {
				mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "") {
					String bookingDetailId = generateBookingDetailNo();
					slotShortName = (bookingRequest.get(i)).getSlotShortName();
					String sublotShortName = (bookingRequest.get(i)).getSubslotShortName();
					mlo = getMloId(mloName);
					slot = getslotId(slotShortName);
					String subSlot = getslotId(sublotShortName);
					String[] splitPol = (bookingRequest.get(i)).getPol().split("-");
					pol = splitPol[1];
					int polSeq = Integer.valueOf(splitPol[0]);
					String[] splitPod = (bookingRequest.get(i)).getPod().split("-");
					pod = splitPod[1];
					int podSeq = Integer.parseInt(splitPod[0]);
					fpod = (bookingRequest.get(i)).getFpod();
					int m20 = (bookingRequest.get(i)).getM20();
					int m40 = (bookingRequest.get(i)).getM40();
					int m45 = (bookingRequest.get(i)).getM45();
					int d20 = (bookingRequest.get(i)).getD20();
					int d40 = (bookingRequest.get(i)).getD40();
					int d45 = (bookingRequest.get(i)).getD45();
					int r20 = (bookingRequest.get(i)).getR20();
					int r40 = (bookingRequest.get(i)).getR40();
					int oog20 = (bookingRequest.get(i)).getOog20();
					int oog40 = (bookingRequest.get(i)).getOog40();
					int ri20 = (bookingRequest.get(i)).getRi20();
					int ri40 = (bookingRequest.get(i)).getRi40();
					int mh40 = (bookingRequest.get(i)).getMh40();
					int dh40 = (bookingRequest.get(i)).getDh40();
					int rh40 = (bookingRequest.get(i)).getRh40();
					int di20 = (bookingRequest.get(i)).getDi20();
					int di40 = (bookingRequest.get(i)).getDi40();
					int mi20 = (bookingRequest.get(i)).getMi20();
					int mi40 = (bookingRequest.get(i)).getMi40();
					int flexi20 = (bookingRequest.get(i)).getFlexi20();
					int flexi40 = (bookingRequest.get(i)).getFlexi40();
					int IM51_20 = (bookingRequest.get(i)).getIm51_20();
					int IM51_40 = (bookingRequest.get(i)).getIm51_40();
					int oogsl = (bookingRequest.get(i)).getOogsl();
				//	new column
					
					int di45 = (bookingRequest.get(i)).getDi45();
					int odo20 = (bookingRequest.get(i)).getOdo20();
					int odo40 = (bookingRequest.get(i)).getOdo40();
					int oogi20 = (bookingRequest.get(i)).getOogi20();
					int oogi40 = (bookingRequest.get(i)).getOogi40();
					String billingTerms = bookingRequest.get(i).getBillingTerms();
					int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM51_20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM51_40) * 2));
					double weight = (bookingRequest.get(i)).getWeight();
					String remarks = (bookingRequest.get(i)).getRemarks();
					String wo = (bookingRequest.get(i)).getWo();
					stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest.get(i).getStackCode();
					String inCharge = (bookingRequest.get(i).getImCharge());
					String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
					String invoiceTo = getpayerToCode(invoiceToShort);
					String shipment = (bookingRequest.get(i).getShipment());
					String shipper;
					String flag = "0";
					if (!fpod.equals(pod)) {
						flag = "1";
					}
					String special = bookingRequest.get(i).getSpecial();
					if ("BA1000".equals(slot))
						shipper = mlo;
					else
						shipper = slot;

					Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slot, subSlot, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
							oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack,
							inCharge, invoiceTo, shipment, "P", flag, shipper, createdBy, polSeq, podSeq, timeStampDate, special, di45,odo20,odo40,oogi20,oogi40,billingTerms};
					
					jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_PROV_BOOKING_REQUEST_DETAIL, paramsDtl);
				}
			}
			isAdded = true;
			if (isAdded) {
				objbookingRequestEdit.setPortsSplitList(getSplitPortDetails(bookingRequestData));
			}
			objbookingRequestEdit.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return objbookingRequestEdit;
	}

	private boolean checkifQuotationExists(String mlo, String pol, String pod) throws CustomException {
		boolean checkquotation = true;

		List<Map<String, Object>> quotation_no = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_QUOTATION, new Object[] { mlo, pol, pod });
		if (quotation_no.size() == 0) {
			checkquotation = false;

		}
		return checkquotation;

	}

	public String getpayerToCode(String invoiceToShort) {

		try {

			Map bookingReq = jdbcTemplate.queryForMap(ProvBookingRequestQueryUtil.GET_invoiceCode, new Object[] { invoiceToShort });
			invoiceToShort = (String) bookingReq.get("invoiceTo");

		} catch (EmptyResultDataAccessException sqle) {

		}

		return invoiceToShort;

	}

	public String getShort(String invoiceToCode) {
		String shortName = "";
		try {

			Map<String, Object> bookingReq = jdbcTemplate.queryForMap(ProvBookingRequestQueryUtil.GET_invoiceShort, new Object[] { invoiceToCode });
			System.out.println("the value of get Short ");
			System.out.println(bookingReq);
			shortName = (String) bookingReq.get("invoiceToShort");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in invoiceToShort", sqle);

		}

		return shortName;

	}

	public String getslotId(String slotShortName) {

		String slotId = "";
		try {

			Map bookingReq = jdbcTemplate.queryForMap(ProvBookingRequestQueryUtil.GET_SlOT_CODE, new Object[] { slotShortName });
			slotId = (String) bookingReq.get("mlo_CODE");

		} catch (EmptyResultDataAccessException sqle) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in slotId", sqle);

		}

		return slotId;

	}

	public String getslotShort(String slotCode) {

		String slotShort = "";
		try {

			Map bookingReq = jdbcTemplate.queryForMap(ProvBookingRequestQueryUtil.GET_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);

		}
		return slotShort;

	}

	public String getsubSlotId(String slotShortName) {

		String slotId = "";
		try {

			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SUB_SlOT_CODE, new Object[] { slotShortName });
			slotId = (String) bookingReq.get("mlo_CODE");

		} catch (EmptyResultDataAccessException sqle) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in slotId", sqle);

		}

		return slotId;

	}

	public String generateBookingRequestNo() {
		String bookingRequestNoValue = "";
		bookingRequestNoValue = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_PROV_BOOKING_REQUEST_ROWHDRID,String.class);
		return bookingRequestNoValue;
	}

	public String generateBookingDetailNo() {
		String bookingDetailNoValue = "";
		bookingDetailNoValue = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_PROV_BOOKING_DETAIL_ROWID,String.class);
		return bookingDetailNoValue;
	}

	public String getMloId(String mloName) {

		String mloId = "";
		try {
			mloId= jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_mloid + "'" + mloName + "'",String.class);
		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in vesselCode", sqle);

		}

		return mloId;

	}

	@Override
	public List<ProvBookingRequest> getSubSlotList() {
		List<ProvBookingRequest> subSlotList = new ArrayList<ProvBookingRequest>();
		try {
			subSlotList = jdbcTemplate.query(BookingRequestQueryUtil.GET_SUB_SLOT, new BeanPropertyRowMapper<ProvBookingRequest>(ProvBookingRequest.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return subSlotList;
	}

	@Override
	@Transactional
	public boolean deleteBookingRequest(String bookingDetailId, String bookingRequestId) throws Exception {
		boolean isDeleted = false;
		try {
				int value = 0;
				bookingRequestId = getBookingHdrId(bookingDetailId);

				value = jdbcTemplate.update(ProvBookingRequestQueryUtil.DELETE_PROV_BOOKING_REQUEST_DETAIL_INFO, bookingDetailId);
				if (value != 0) {
					isDeleted = true;
					if (bookingRequestId != null) {
						if (!checkBookingDtlExsists(bookingRequestId)) {
							value = jdbcTemplate.update(ProvBookingRequestQueryUtil.DELETE_PROV_BOOKING_REQUEST_HEADER_INFO, bookingRequestId);
							isDeleted = value != 0 ? true : false;
						}

					}
				}
		} catch (DataAccessException e) {
			isDeleted = false;
			//LOGGER.error("Error in Delete Port", e);
			throw new CustomException(ProvBookingRequestMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}
		return isDeleted;
	}

	@Override
	public void deleteBookingForVoyage(String voyageNo) {
		try {

			jdbcTemplate.update(ProvBookingRequestQueryUtil.DELETE_PROV_BOOKING_REQUEST_DETAIL_FOR_VOYAGE, new Object[] { voyageNo });
			jdbcTemplate.update(ProvBookingRequestQueryUtil.DELETE_PROV_BOOKING_REQUEST_HEADER_FOR_VOYAGE, new Object[] { voyageNo });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			e.printStackTrace();

		}
	}

	
	
	private ProvBookingRequestResultBean getSplitPortDetails(String bookingRequestId) {
		System.out.println("for after save");
		Set<String> slotList = new HashSet<String>();
		ArrayList<String> alSlots = new ArrayList<String>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<String, ArrayList<BookingSummaryDto>>();
		BookingSummaryDto bkSummary;

		whereCond = " D.PROV_BOOK_DTL_ID ='" + bookingRequestId + "'";

		// String whereCond = searchForReport(bookingRequest);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.getPortsUtilized + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME  ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}

			bkSummary.setSum20((BigDecimal) row.get("T20"));
			bkSummary.setSum40((BigDecimal) row.get("T40"));
			bkSummary.setTotaltues((BigDecimal) row.get("TOTAL_TUES"));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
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
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<Map<String, Object>>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<String, Object>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<BookingSummaryDto>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				System.out.println(bookingSummaryDto.getTotaltues());
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
		}

		ProvBookingRequestResultBean bkrs = new ProvBookingRequestResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}

	@Override
	public boolean updateBookingRequest(ProvBookingRequestDTO bookingRequestData) {
		boolean isUpdated = false;
		String createdBy = bookingRequestData.getUserId();
		ProvBookingRequestHeader bookingRequestHeader = bookingRequestData.getBookingRequestHeader();
		List<ProvBookingRequest> bookingRequest = bookingRequestData.getBookingRequest();
		java.sql.Timestamp timeStampDate;
		try {
			String bookingDate = bookingRequestHeader.getBookReqDt();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			timeStampDate = new Timestamp(date.getTime());
			String bookingRequestNo = bookingRequestHeader.getBookingRequestNo();
			String vesselId = bookingRequestHeader.getVesselId();
			String voyageNo = bookingRequestHeader.getVoyageNo();
			String serviceId = bookingRequestHeader.getSectorId();
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, };
			Object[] params = new Object[] { vesselId, voyageNo, serviceId, bookingRequestNo };
			int row = jdbcTemplate.update(ProvBookingRequestQueryUtil.UPADTE_PROV_BOOKING_REQUEST_HEADER, params, types);
			int rowDtl =0;
			if(row > 0) {
			for (int i = 0; i < bookingRequest.size(); i++) {
				String bookingDetailId = (bookingRequest.get(i)).getBookingDetailId();
				String mloName = (bookingRequest.get(i)).getMlo();
				if (bookingDetailId != null && !bookingDetailId.equalsIgnoreCase("")) {
					if (mloName != null && mloName != "") {
						String mlo = getMloId(mloName);
						String sublotShortName = (bookingRequest.get(i)).getSubslotShortName();
						String slotShortName = (bookingRequest.get(i)).getSlotShortName();
						String slot = getslotId(slotShortName);
						String subSlot = getsubSlotId(sublotShortName);
						String[] splitPol = bookingRequest.get(i).getPol().split("-");
						String pol = splitPol[1];
						int polSeq = Integer.parseInt(splitPol[0]);
						String[] splitPod = bookingRequest.get(i).getPod().split("-");
						String pod = splitPod[1];
						String fpod = (bookingRequest.get(i)).getFpod();
						int podSeq = Integer.parseInt(splitPod[0]);
						int m20 = (bookingRequest.get(i)).getM20();
						int m40 = (bookingRequest.get(i)).getM40();
						int m45 = (bookingRequest.get(i)).getM45();
						int d20 = (bookingRequest.get(i)).getD20();
						int d40 = (bookingRequest.get(i)).getD40();
						int d45 = (bookingRequest.get(i)).getD45();
						int r20 = (bookingRequest.get(i)).getR20();
						int r40 = (bookingRequest.get(i)).getR40();
						int oog20 = (bookingRequest.get(i)).getOog20();
						int oog40 = (bookingRequest.get(i)).getOog40();
						int ri20 = (bookingRequest.get(i)).getRi20();
						int ri40 = (bookingRequest.get(i)).getRi40();
						int mh40 = (bookingRequest.get(i)).getMh40();
						int dh40 = (bookingRequest.get(i)).getDh40();
						int rh40 = (bookingRequest.get(i)).getRh40();
						int di20 = (bookingRequest.get(i)).getDi20();
						int di40 = (bookingRequest.get(i)).getDi40();
						int mi20 = (bookingRequest.get(i)).getMi20();
						int mi40 = (bookingRequest.get(i)).getMi40();
						double weight = (bookingRequest.get(i)).getWeight();
						int oogsl = CommonExcelUtils.convertStringToInt(String.valueOf(bookingRequest.get(i).getOogsl()));
						String remarks = (bookingRequest.get(i)).getRemarks();
						String wo = bookingRequest.get(i).getWo();
						int flexi20 = (bookingRequest.get(i)).getFlexi20();
						int flexi40 = (bookingRequest.get(i)).getFlexi40();
						int IM51_20 = (bookingRequest.get(i)).getIm51_20();
						int IM51_40 = (bookingRequest.get(i)).getIm51_40();
						int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM51_20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM51_40) * 2));
						
						String special = bookingRequest.get(i).getSpecial();
						String stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest.get(i)
								.getStackCode();
						String inCharge = (bookingRequest.get(i).getImCharge());
						String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
						String invoiceTo = getpayerToCode(invoiceToShort);
						String shipment = (bookingRequest.get(i).getShipment());
						String shipper;
						
						//new columns
						int di45 = (bookingRequest.get(i)).getDi45();
						int odo20 = (bookingRequest.get(i)).getOdo20();
						int odo40 = (bookingRequest.get(i)).getOdo40();
						int oogi20 = (bookingRequest.get(i)).getOogi20();
						int oogi40 = (bookingRequest.get(i)).getOogi40();
						String billingTerms = bookingRequest.get(i).getBillingTerms();
						

						if ("BA1000".equals(slot))
							shipper = mlo;
						else
							shipper = slot;

						Object[] paramsDtl = new Object[] { mlo, pol, pod, slot, subSlot, fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
								di20, di40, mi20, mi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge, invoiceTo, shipment, shipper,
								polSeq, podSeq, timeStampDate, special, createdBy,di45, odo20,odo40,oogi20,oogi40,billingTerms,bookingDetailId };
						rowDtl = jdbcTemplate.update(ProvBookingRequestQueryUtil.UPDATE_PROV_BOOKING_REQUEST_DETAIL, paramsDtl);
						isUpdated = rowDtl > 0 ? true : false;

					}
				} else {
					if (mloName != null && mloName != "") {
						bookingDetailId = generateBookingDetailNo();
						mloName = (bookingRequest.get(i)).getMlo();
						String mlo = getMloId(mloName);
						String slotName = (bookingRequest.get(i)).getSlotShortName();
						String fpod = (bookingRequest.get(i)).getFpod();
						String slotshortName = (bookingRequest.get(i)).getSubslotShortName();
						String slot = getslotId(slotName);
						String subSlot = getsubSlotId(slotshortName);
						String[] splitPol = bookingRequest.get(i).getPol().split("-");
						String pol = splitPol[1];
						int polSeq = Integer.valueOf(splitPol[0]);
						String[] splitPod = bookingRequest.get(i).getPod().split("-");
						String pod = splitPod[1];
						int podSeq =Integer.valueOf(splitPod[0]);
						int m20 = (bookingRequest.get(i)).getM20();
						int m40 = (bookingRequest.get(i)).getM40();
						int m45 = (bookingRequest.get(i)).getM45();
						int d20 = (bookingRequest.get(i)).getD20();
						int d40 = (bookingRequest.get(i)).getD40();
						int d45 = (bookingRequest.get(i)).getD45();
						int r20 = (bookingRequest.get(i)).getR20();
						int r40 = (bookingRequest.get(i)).getR40();
						int oog20 = (bookingRequest.get(i)).getOog20();
						int oog40 = (bookingRequest.get(i)).getOog40();
						int ri20 = (bookingRequest.get(i)).getRi20();
						int ri40 = (bookingRequest.get(i)).getRi40();
						int mh40 = (bookingRequest.get(i)).getMh40();
						int dh40 = (bookingRequest.get(i)).getDh40();
						int rh40 = (bookingRequest.get(i)).getRh40();
						int di20 = (bookingRequest.get(i)).getDi20();
						int di40 = (bookingRequest.get(i)).getDi40();
						int mi20 = (bookingRequest.get(i)).getMi20();
						int mi40 = (bookingRequest.get(i)).getMi40();
						double weight = (bookingRequest.get(i)).getWeight();
						int oogsl = CommonExcelUtils.convertStringToInt(String.valueOf(bookingRequest.get(i).getOogsl()));
						String remarks = (bookingRequest.get(i)).getRemarks();
						String wo = (bookingRequest.get(i)).getWo();
						int flexi20 = (bookingRequest.get(i)).getFlexi20();
						int flexi40 = (bookingRequest.get(i)).getFlexi40();
						int IM51_20 = (bookingRequest.get(i)).getIm51_20();
						int IM51_40 = (bookingRequest.get(i)).getIm51_40();
						//new columns
						int di45 = (bookingRequest.get(i)).getDi45();
						int odo20 = (bookingRequest.get(i)).getOdo20();
						int odo40 = (bookingRequest.get(i)).getOdo40();
						int oogi20 = (bookingRequest.get(i)).getOogi20();
						int oogi40 = (bookingRequest.get(i)).getOogi40();
						String billingTerms = bookingRequest.get(i).getBillingTerms();
						int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM51_20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM51_40) * 2));
						
						String special = bookingRequest.get(i).getSpecial();
						String stack = bookingRequest.get(i).getStackCode() != null ? bookingRequest.get(i).getStackCode().trim().toUpperCase() : bookingRequest.get(i)
								.getStackCode();
						String inCharge = (bookingRequest.get(i).getImCharge());
						String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
						String invoiceTo = getpayerToCode(invoiceToShort);
						String shipment = (bookingRequest.get(i).getShipment());
						String shipper;
						String flag = "0";
						if (!fpod.equals(pod)) {
							flag = "1";
						}

						if ("BA1000".equals(slotName))
							shipper = mlo;
						else
							shipper = slotName;

						Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slot, subSlot, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
								oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack,
								inCharge, invoiceTo, shipment, "P", flag, shipper, createdBy, polSeq, podSeq, timeStampDate, special, di45,odo20,odo40,oogi20,oogi40,billingTerms};
						
						jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_PROV_BOOKING_REQUEST_DETAIL, paramsDtl);
/*
						Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slot, subSlot, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
								oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack,
								inCharge, invoiceTo, shipment, "P", flag, shipper, createdBy, polSeq, podSeq, timeStampDate, special };
						rowDtl = jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_PROV_BOOKING_REQUEST_DETAIL, paramsDtl);*/
						isUpdated = rowDtl > 0 ? true : false;
					}

				}
				}
			}
			isUpdated = true;
		} catch (Exception e) {
			isUpdated = false;
			//LOGGER.error("Error in Update Booking Request", e);
			e.printStackTrace();
		}
		return isUpdated;
	}

	@Override
	public String fetchvesselcapacity(String pol, String pod, String VoyageId) {
		String vesselCapacity = "";
		try {

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GETVESSELCAPACITY, new Object[] { VoyageId, pol, pod });
			for (Map<String, Object> row : rows1) {
				vesselCapacity = String.valueOf(row.get("avaialable"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}
		return vesselCapacity;

	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List getstack() {
		List stackList = new ArrayList();
		try {
			List<Map<String, Object>> rows = new ArrayList<Map<String,Object>>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(!userDetails.isAgent()){
				////not agent
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK);
			}else{
				////for agents
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK_AGENT+" order by code asc");
			}
			
			for (Map<String,Object> row : rows) {
				ProvBookingRequest bean = new ProvBookingRequest();
				bean.setStackCode((String) row.get("code"));
				bean.setStackDescription((String) row.get("description"));
				stackList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return stackList;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List fetchpayerCode(String mloShortName) {
		List payerList = new ArrayList();
		String invoiceshort = null;
		String mloCode = getMloId(mloShortName);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.PAYER_CODE, new Object[] { mloCode });
			for (Map row : rows) {
				ProvBookingRequest bean = new ProvBookingRequest();
				bean.setInvoiceTo((String) row.get("payer_id"));
				String invoiceToCode = (String) row.get("payer_id");
				if (invoiceToCode != null || invoiceToCode != "") {
					invoiceshort = getShort(invoiceToCode);
				}
				bean.setInvoiceToShort(invoiceshort);
				bean.setMlo((String) row.get("MLO_CODE"));
				bean.setMloshort((String) row.get("MLO_SHORT_NAME"));
				payerList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in payerList", e);
		}
		return payerList;

	}

	@Override
	public ProvBookingRequestResultBean getMoves(ProvMovesBean movesObj) {
		ProvBookingRequestResultBean obj = new ProvBookingRequestResultBean();
		List<String> portsList = movesObj.getPolListhands();
		String voyageNo = movesObj.getVoyageNo();
		Map movesMap = new HashMap<String, List<Integer>>();
		movesMap.put("portIds", portsList);
		movesMap.put("voyageNo", voyageNo);
		List<Map<String, Object>> deptIdRows = namedParameterJdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_TOTAL_MOVES, movesMap);
		obj.setMovescal(deptIdRows);

		return obj;
	}

	// get port split utilized tables
	String whereCond;

	@Override
	public ProvBookingRequestResultBean getSplitPortDetails(ProvBookingRequestDTO objWholeData) {

		Set<String> slotList = new HashSet<String>();
		ArrayList<String> alSlots = new ArrayList<String>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<String, ArrayList<BookingSummaryDto>>();
		BookingSummaryDto bkSummary;
		whereCond = searchForReport(objWholeData);

		// String whereCond = searchForReport(bookingRequest);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.getPortsUtilized + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME , D.prov_book_req_id  ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}

			bkSummary.setSum20(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("T20")))));
			bkSummary.setSum40(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("T40")))));
			bkSummary.setTotaltues(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("TOTAL_TUES")))));
			bkSummary.setTotlWeight(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("WEIGHT")))));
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
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<Map<String, Object>>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<String, Object>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<BookingSummaryDto>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				System.out.println(bookingSummaryDto.getTotaltues());
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
			System.out.println("finalBookingSummaryList" + finalBookingSummaryList);
		}

		ProvBookingRequestResultBean bkrs = new ProvBookingRequestResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}
/*	@Override
	public ProvBookingRequestResultBean getSplitPortDetails(ProvBookingRequestDTO objWholeData) {

		Set<String> slotList = new HashSet<String>();
		ArrayList<String> alSlots = new ArrayList<String>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<String, ArrayList<BookingSummaryDto>>();
		BookingSummaryDto bkSummary;
		whereCond = searchForReport(objWholeData);
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// String whereCond = searchForReport(bookingRequest);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.getPortsUtilized + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME , D.book_req_id  ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}
			
			bkSummary.setSum20 (BigDecimal.valueOf ((Long)  row.get("T20")));
			bkSummary.setSum40 (BigDecimal.valueOf ((Long)  row.get("T40")));
			bkSummary.setTotaltues (BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
			bkSummary.setSum40((BigDecimal) row.get("T40"));
			bkSummary.setTotaltues((BigDecimal) row.get("TOTAL_TUES"));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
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
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<Map<String, Object>>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<String, Object>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<BookingSummaryDto>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
		}

		ProvBookingRequestResultBean bkrs = new ProvBookingRequestResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}*/


/*	@Override
	public ProvBookingRequestResultBean getSplitPortDetails(ProvBookingRequestDTO objWholeData) {

		Set<String> slotList = new HashSet<String>();
		ArrayList<String> alSlots = new ArrayList<String>();
		Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<String, ArrayList<BookingSummaryDto>>();
		BookingSummaryDto bkSummary;
		whereCond = searchForReport(objWholeData);

		// String whereCond = searchForReport(bookingRequest);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.getPortsUtilized + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME , D.prov_book_req_id  ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new BookingSummaryDto();
			bkSummary.setPol(String.valueOf(row.get("pol")));
			if (row.get("pod") != null) {
				bkSummary.setPod(String.valueOf(row.get("pod")));
			} else {
				bkSummary.setPod(" ");
			}
			bkSummary.setSum20 (BigDecimal.valueOf ((Long)  row.get("T20")));
			bkSummary.setSum40 (BigDecimal.valueOf ((Long)  row.get("T40")));
			bkSummary.setTotaltues (BigDecimal.valueOf ((Long)  row.get("TOTAL_TUES")));
			bkSummary.setSum40((BigDecimal) row.get("T40"));
			bkSummary.setTotaltues((BigDecimal) row.get("TOTAL_TUES"));
			bkSummary.setTotlWeight((BigDecimal) row.get("WEIGHT"));
			bkSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + bkSummary.getPod();
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(bkSummary);
			} else {
				bookSumMap.put(key, new ArrayList<BookingSummaryDto>());
				bookSumMap.get(key).add(bkSummary);
			}
			bkSummary.setSum20(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("T20")))));
			bkSummary.setSum40(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("T40")))));
			bkSummary.setTotaltues(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("TOTAL_TUES")))));
			bkSummary.setTotlWeight(BigDecimal.valueOf(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("WEIGHT")))));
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
		List<Map<String, Object>> finalBookingSummaryList = new ArrayList<Map<String, Object>>();
		Iterator it = bookSumMap.entrySet().iterator();
		while (it.hasNext()) {
			Map<String, Object> objFinal = new HashMap<String, Object>();
			Map.Entry pair = (Map.Entry) it.next();
			String key = (String) pair.getKey();
			String[] polAndpod = key.split("~");
			objFinal.put("POL", polAndpod[0]);
			objFinal.put("POD", polAndpod[1].trim());
			for (String slot : alSlots) {
				objFinal.put(slot, new BookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<BookingSummaryDto> finalbookSumMap = new ArrayList<BookingSummaryDto>();
			finalbookSumMap = (ArrayList<BookingSummaryDto>) pair.getValue();
			BookingSummaryDto totaloFslots = new BookingSummaryDto();
			for (BookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				System.out.println(bookingSummaryDto.getTotaltues());
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
			System.out.println("finalBookingSummaryList" + finalBookingSummaryList);
		}

		ProvBookingRequestResultBean bkrs = new ProvBookingRequestResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}
*/
	private String searchForReport(ProvBookingRequestDTO bookingRequest) {
		String whereCond = "voyage_no='" + bookingRequest.getBookingRequestHeader().getVoyageNo() + "'";
		whereCond = whereCond + "and D.prov_book_req_id  = '" + bookingRequestNo + "'";

		System.out.println("Grand Report");
		System.out.println(whereCond);
		return whereCond;
	}

	@Override
	public HashMap<String, String> getCustomer() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_MLO);
			for (Map<String, Object> row : rows) {
				map.put(String.valueOf(row.get("mlo_short_name")), String.valueOf(row.get("mlo_CODE")));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public List<HashMap<String, String>> getPort(String vessel, String voyage) {
		List<HashMap<String, String>> list = new ArrayList<HashMap<String, String>>();
		HashMap<String, String> map = new HashMap<String, String>();
		HashMap<String, String> portseq = new HashMap<String, String>();
		HashMap<String, String> portmaseq = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_POL, new Object[] { voyage });

			for (Map<String, Object> row : rows) {
				map.put(String.valueOf(row.get("from_port_id")).trim(), String.valueOf(row.get("from_port_id")).trim());
				portseq.put(String.valueOf(row.get("Port_sequence")).trim(), String.valueOf(row.get("Port_sequence")).trim());
				portmaseq.put(String.valueOf(row.get("Port_sequence")).trim(), String.valueOf(row.get("from_port_id")).trim());
			}
			list.add(map);
			list.add(portseq);
			list.add(portmaseq);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return list;
	}

	@Override
	public List<HashMap<String, String>> getPodPort(String vessel, String voyage) {
		List<HashMap<String, String>> list = new ArrayList<HashMap<String, String>>();
		HashMap<String, String> map = new HashMap<String, String>();
		HashMap<String, String> portseq = new HashMap<String, String>();
		HashMap<String, String> portmaseq = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_POD, new Object[] { voyage });
			for (Map<String, Object> row : rows) {
				map.put(String.valueOf(row.get("from_port_id")), String.valueOf(row.get("from_port_id")));
				portseq.put(String.valueOf(row.get("Port_sequence")), String.valueOf(row.get("Port_sequence")));
				portmaseq.put(String.valueOf(row.get("Port_sequence")), String.valueOf(row.get("from_port_id")));

			}

			list.add(map);
			list.add(portseq);
			list.add(portmaseq);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return list;
	}

	@Override
	public HashMap<String, String> getStack() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_STACK);
			for (Map row : rows) {
				map.put(String.valueOf(row.get("code")), String.valueOf(row.get("code")));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getSlot() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.GET_SLOT);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("mlo_short_name")), String.valueOf(row.get("mlo_CODE")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public boolean isOverwriteable(ProvBookingRequestHeader bean) {
		boolean isOverWriteable = true;
		int loadingCount = 0;
		int subLegCount = 0;
		try {
			loadingCount = jdbcTemplate.queryForInt(ProvBookingRequestQueryUtil.LOADING_COUNT, bean.getVoyageNo());
			if (loadingCount == 0) {
				subLegCount = jdbcTemplate.queryForInt(ProvBookingRequestQueryUtil.SUB_LEG_COUNT, bean.getVoyageNo());
				if (subLegCount > 0)
					isOverWriteable = false;
			} else {
				isOverWriteable = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isOverWriteable;
	}

	@Override
	@Transactional
	public String InsertUploadData(ProvBookingRequestHeader bean, boolean isOverWriteable) {
		String alertmsg = "";
		String flag = "0";
		Timestamp timeStampDate = new Timestamp(new Date().getTime());
		try {
			String bookingRequestNo = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (isOverWriteable) {
				deleteBookingForVoyage(bean.getVoyageNo());
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.BOOKING_HEADER, new Object[] { bean.getVesselId(), bean.getVoyageNo() });
			for (Map<String,Object> row : rows) {
				bookingRequestNo = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PROV_BOOK_REQ_ID")));
			}

			if (bookingRequestNo.equals("")) {
				bookingRequestNo = generateBookingRequestNo();
				jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_PROV_BOOKING_REQUEST_HEADER,
						new Object[] { bookingRequestNo, bean.getVesselId(), bean.getVoyageNo(), bean.getSectorId(), "BOOKING", "A", userId, null });
			}

			for (ProvBookingRequest list : bean.getDetailData()) {
				String mloCode = "";
				String bookingDetailId = generateBookingDetailNo();
				String shipper = "";
				String slotCode = "";
				String subSlot = "";

				if (list.getMlo() != null && !list.getMlo().isEmpty()) {
					mloCode = getMloId(list.getMlo());
					slotCode = getslotId(list.getSlot());
					subSlot = getsubSlotId(list.getSubslotShortCode());
					if ("BA1000".equals(list.getSlot()))
						shipper = mloCode;
					else
						shipper = slotCode;

					int total_tues = (list.getM40() + list.getM45() + list.getD40() + list.getD45() + list.getR40() + list.getOog40() + list.getRi40() + list.getFlexi40() + list
							.getIm51_40())
							* 2
							+ (list.getM20() + list.getD20() + list.getR20() + list.getOog20() + list.getOogsl() + list.getRi20() + list.getFlexi20() + list.getIm51_20());

					Object[] paramDtl = new Object[] { bookingDetailId, bookingRequestNo, mloCode, list.getPol(), list.getPod(), list.getFpod(), slotCode, subSlot, list.getM20(),
							list.getM40(), list.getM45(), list.getD20(), list.getD40(), list.getD45(), list.getR20(), list.getR40(), list.getOog20(), list.getOog40(),
							list.getRi20(), list.getRi40(), list.getMh40(), list.getDh40(), list.getRh40(), list.getDi20(), list.getDi40(), list.getMi20(), list.getMi40(),
							list.getFlexi20(), list.getFlexi40(), total_tues, list.getWeight(), list.getOogsl(), list.getRemarks(), list.getWo(), list.getIm51_20(),
							list.getIm51_40(), list.getStack(), list.getImCharge(), list.getInvoiceTo(), list.getShipment(), "P", flag, shipper, userId, list.getPolSequence(),
							list.getPodSequence(), timeStampDate, list.getSpecial() };
					jdbcTemplate.update(ProvBookingRequestQueryUtil.INSERT_PROV_BOOKING_REQUEST_DETAIL, paramDtl);

				}
			}
			alertmsg = "Data Saved Successfully";

		} catch (Exception e) {
			e.printStackTrace();

			alertmsg = "Unable to save data";
		}
		return alertmsg;
	}

	@Override
	public boolean checkVslVoySer(String vessel, String voyage, String service) {
		boolean isValid = false;
		try {
			int count = jdbcTemplate.queryForInt(ProvBookingRequestQueryUtil.CHK_VSL_VOY_SER, new Object[] { voyage, vessel, service });
			if (count > 0)
				isValid = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValid;
	}

	@Override
	public String getBookingId(String vesselId, String voyageNo) {
		String bookingRequestId = null;
		int rowCount = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.checkAvailVoyage, new Object[] { vesselId, voyageNo }, Integer.class);

		if (rowCount > 0) {

			bookingRequestId = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.getReqId, new Object[] { vesselId, voyageNo }, String.class);
		}
		return bookingRequestId;
	}
	
	@Override
	public String getDraftBookingId(String vesselId, String voyageNo) {
		String bookingRequestId = null;
		int rowCount = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.checkAvailDraftVoyage, new Object[] { vesselId, voyageNo }, Integer.class);

		if (rowCount > 0) {

			bookingRequestId = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.getReqDraftId, new Object[] { vesselId, voyageNo }, String.class);
		}
		return bookingRequestId;
	}

	public boolean checkBookingDtlExsists(String bookingReqId) {
		int total = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_BOOKING_COUNT, new Object[] { bookingReqId }, Integer.class);
		return total > 0 ? true : false;
	}

	
	public String getBookingHdrId(String bookingReqId) {
		String bookingId = jdbcTemplate.queryForObject(ProvBookingRequestQueryUtil.GET_BOOKING_HDR_ID, new Object[] { bookingReqId }, String.class);
		return bookingId;
	}

	@Override
	public BookingRequestResultBean updateBookingReqId(BookingRequestResultBean bookingRequestResultBean) {
		BookingRequestResultBean resultBean = new BookingRequestResultBean();
		try {
			BookingRequestHeader bookingRequestHeader = bookingRequestResultBean.getBookingRequestHeader();
			if (!bookingRequestHeader.getBookingRequestNo().isEmpty() && !bookingRequestHeader.getProvBookingReqId().isEmpty()) {
				jdbcTemplate.update(ProvBookingRequestQueryUtil.updateBookingReqId, bookingRequestHeader.getBookingRequestNo(), bookingRequestHeader.getProvBookingReqId());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public ProvBookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter) {
		ProvBookingRequestResultBean bookingRequestResult = new ProvBookingRequestResultBean();
		try {
			List<Map<String, Object>> albookResult = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.CHECK_PROV_BOOK_REQ_EXSISTS, new Object[] { bookingFilter.getVesselId(),
					bookingFilter.getVoyageId() });

			for (Map<String, Object> bookResult : albookResult) {
				ProvBookingRequestHeader bookingRequestHeader = new ProvBookingRequestHeader();
				int count=Integer.parseInt(String.valueOf(bookResult.get("count")));
				if (count > 0) {
					String bookReqId = (String) bookResult.get("PROV_BOOK_REQ_ID");
					List<ProvBookingRequest> bookingRequest = new ArrayList<ProvBookingRequest>();
					int polwithSeq = 0;
					int podwithSeq = 0;
					String pol = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(bookingFilter.getPol()));
					String pod = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(bookingFilter.getPod()));

					if (!pol.equals("")) {
						String[] pollist = pol.split(",");
						pol = "";
						for (int i = 0; i < pollist.length; i++) {
							pol += "'" + pollist[i] + "',";
						}
						StringBuilder str = new StringBuilder(pol);
						pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();
					}

					if (!pod.equals("")) {
						String[] podlist = pod.split(",");
						pod = "";
						for (int i = 0; i < podlist.length; i++) {
							pod += "'" + podlist[i] + "',";
						}
						StringBuilder str = new StringBuilder(pod);
						pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();
					}

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.EDIT_PROV_BOOKING_REQUEST_POL(pol, pod, bookReqId));
					for (Map<String, Object> row : rows) {
						ProvBookingRequest bookingRequestBean = new ProvBookingRequest();
						bookingRequestHeader.setBookingRequestNo(bookReqId);
						bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
						bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
						bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
						bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
						bookingRequestHeader.setSectorId((String) row.get("sector_id"));
						bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
						bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
						String polname = (String) row.get("POL");
						polwithSeq = Integer.parseInt(String.valueOf(row.get("POLSEQ")));
						bookingRequestBean.setPol(polwithSeq + "-" + polname);
						bookingRequestBean.setPolSequence(polwithSeq);
						String podname = (String) row.get("POD");
						podwithSeq = Integer.parseInt(String.valueOf(row.get("PODSEQ")));
						bookingRequestBean.setPodSequence(podwithSeq);
						bookingRequestBean.setPod(podwithSeq + "-" + podname);
						bookingRequestBean.setSlot((String) row.get("slot"));
						bookingRequestBean.setSlotShortName((String) row.get("slotName"));
						bookingRequestBean.setFpod((String) row.get("FPOD"));
						bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
						bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
						bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
						bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
						bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
						bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
						bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
						bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
						bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
						bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
						bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
						bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
						bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
						bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
						bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
						bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
						bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
						bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
						bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
						bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
						bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
						bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
						bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
						bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
						bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
						bookingRequestBean.setWo((String.valueOf(row.get("wo_no"))));
						bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
						bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
						bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
						bookingRequestBean.setRemarks(((String) row.get("remarks")));
						bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
						bookingRequestBean.setSpecial((String) row.get("special"));
						bookingRequestBean.setStackCode(((String) row.get("STACK")));
						bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
						bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
						bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
						bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
						bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
						bookingRequestHeader.setisEdit(true);
						boolean quotation = checkifQuotationExists((String) row.get("MLO"), polname, podname);
						bookingRequestBean.setQuotation(quotation);
						bookingRequest.add(bookingRequestBean);
					}
					bookingRequestResult.setBookingRequestHeader(bookingRequestHeader);
					bookingRequestResult.setBookingRequest(bookingRequest);
					bookingRequestResult.setPortsSplitList(getSplitPortDetails(bookReqId));
					bookingRequestResult.setSuccess(true);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequestResult;
	}

	public String getSubslotShort(String slotCode) {

		String slotShort = "";
		try {

			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SUB_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);

		}
		return slotShort;

	}

	@Override
	public ProvBookingRequestResultBean editBookingRequestPol(String bookingRequestId, boolean isAgent) throws CustomException {
		ProvBookingRequestResultBean objResultbean = new ProvBookingRequestResultBean();
		ProvBookingRequestHeader bookingRequestHeader = new ProvBookingRequestHeader();
		List<ProvBookingRequest> bookingRequest = new ArrayList<ProvBookingRequest>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvBookingRequestQueryUtil.EDIT_PROV_BOOKING_REQUEST_POL(bookingRequestId));
			for (Map<String,Object> row : rows) {
				ProvBookingRequest bookingRequestBean = new ProvBookingRequest();
				bookingRequestHeader.setBookingRequestNo(bookingRequestId);
				bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
				bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
				bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
				bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
				bookingRequestHeader.setSectorId((String) row.get("sector_id"));
				bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				String polname = (String) row.get("POL");
				int polwithSeq = Integer.parseInt(String.valueOf(row.get("POLSEQ")));
				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");
				int podwithSeq = Integer.parseInt(String.valueOf(row.get("PODSEQ")));
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				bookingRequestBean.setSlotShortName((String) row.get("slotName"));
				bookingRequestBean.setFpod((String) row.get("FPOD"));
				bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
				bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
				
				bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
				bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
				bookingRequestBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m45"))));
				bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
				bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
				bookingRequestBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d45"))));
				bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
				bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
				bookingRequestBean.setOog20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog20"))));
				bookingRequestBean.setOog40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog40"))));
				bookingRequestBean.setRi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri20"))));
				bookingRequestBean.setRi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ri40"))));
				bookingRequestBean.setMh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mh40"))));
				bookingRequestBean.setDh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("dh40"))));
				bookingRequestBean.setRh40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("rh40"))));
				bookingRequestBean.setDi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di20"))));
				bookingRequestBean.setDi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di40"))));
				bookingRequestBean.setMi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi20"))));
				bookingRequestBean.setMi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("mi40"))));
				bookingRequestBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_20"))));
				bookingRequestBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flexi_40"))));
				bookingRequestBean.setIm51_20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
				bookingRequestBean.setIm51_40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
				bookingRequestBean.setWo((String.valueOf(row.get("wo_no"))));
				bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
				bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
				bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
				bookingRequestBean.setRemarks(((String) row.get("remarks")));
				bookingRequestBean.setApprovedBy((String) row.get("approved_by"));
				bookingRequestBean.setSpecial((String) row.get("special"));
				bookingRequestBean.setStackCode(((String) row.get("STACK")));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
				bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
				bookingRequestHeader.setisEdit(true);
				bookingRequestBean.setQuotation(checkifQuotationExists((String) row.get("MLO"), polname, podname));
				bookingRequest.add(bookingRequestBean);
			}

			objResultbean.setBookingRequestHeader(bookingRequestHeader);
			objResultbean.setBookingRequest(bookingRequest);
			objResultbean.setPortsSplitList(getSplitPortDetails(bookingRequestId));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
		}
		return objResultbean;
	}

}