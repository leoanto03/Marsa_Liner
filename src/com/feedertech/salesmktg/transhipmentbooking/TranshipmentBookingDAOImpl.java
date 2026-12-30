package com.feedertech.salesmktg.transhipmentbooking;

import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.beanutils.BeanMap;
import org.apache.commons.beanutils.PropertyUtilsBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.BeanCompareUtility;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingQueryUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequestMsgUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.bksummary.BookingSummary;
import com.feedertech.salesmktg.transhipmentsummary.TranshipmentSummaryQueryUtil;

@Repository
public class TranshipmentBookingDAOImpl implements TranshipmentBookingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TranshipmentBookingController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<TranshipmentBookingHeader> getTranshipmentBookingList(int limit, int offset) {
		List<TranshipmentBookingHeader> lTranshipmentBooking = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 if(!isagent){
			
			 if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
			
				 lTranshipmentBooking = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_LIST_SIN_USER(null),
							new BeanPropertyRowMapper<>(TranshipmentBookingHeader.class));
				 
			 }else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				 
				 lTranshipmentBooking = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_LIST_MY_USER(null),
							new BeanPropertyRowMapper<>(TranshipmentBookingHeader.class)); 
			 }else if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
				 
				 lTranshipmentBooking = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_LIST(null),
							new BeanPropertyRowMapper<>(TranshipmentBookingHeader.class)); 
			 }
			 

		 }else{
			 lTranshipmentBooking = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_LIST(portstr),
						new BeanPropertyRowMapper<>(TranshipmentBookingHeader.class));
		 }
		
		return lTranshipmentBooking;
	}

	@Override
	public TranshipmentBookingResultBean getslot() {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> slotList = new ArrayList<>();

		try {
			slotList = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_SLOT, new BeanPropertyRowMapper<>(
					TranshipmentBookingHeader.class));
			resultBean.setSlotList(slotList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public TranshipmentBookingResultBean getvessel() {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> vesselList = new ArrayList<>();

		try {
			vesselList = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(
					TranshipmentBookingHeader.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public String getvesselcapacity(String vessel, String sector) {
		String vesselCapacity = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.VESSELCAPACITY,
					new Object[] { vessel, sector.trim() });
			for (Map row : rows) {
				vesselCapacity = String.valueOf(row.get("TOTAL_CAPACITY"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}

		return vesselCapacity;

	}

	@Override
	public List getmlo() {
		List lTranshipmentBooking = new ArrayList();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.GET_MLO);

		for (Map row : rows) {
			TranshipmentBooking bean = new TranshipmentBooking();
			bean.setMlo((String) row.get("MLO_CODE"));
			bean.setMloshort((String) row.get("MLO_SHORT_NAME"));
			lTranshipmentBooking.add(row.get("MLO_SHORT_NAME"));

		}

		return lTranshipmentBooking;
	}

	@Override
	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portLists,String company) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> portList = new ArrayList<>();
		ArrayList fpodList = new ArrayList();
		List<Map<String, Object>> rows = null;
		try {

			if (!isAgent) {
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_FPOD(null,company));
			} else if (!portLists.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_FPOD(portLists,company));
			}

			for (Map row : rows) {
				TranshipmentBookingHeader bean = new TranshipmentBookingHeader();
				String portCode = (String) row.get("port_code");
				String portName = (String) row.get("port_name");
				bean.setText(portName);
				bean.setId(portCode);
				fpodList.add(bean);
			}

			resultBean.setFpodList(fpodList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}
	
	
	@Override
	public TranshipmentBookingResultBean forcastfpod(boolean isAgent, String portLists,String company) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> portList = new ArrayList<>();
		ArrayList fpodList = new ArrayList();
		List<Map<String, Object>> rows = null;
		try {

			if (!isAgent) {
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.forcastfpod(null,company));
			} else if (!portLists.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.forcastfpod(portLists,company));
			}

			for (Map row : rows) {
				TranshipmentBookingHeader bean = new TranshipmentBookingHeader();
				String portCode = (String) row.get("port_code");
				String portName = (String) row.get("port_name");
				bean.setText(portName);
				bean.setId(portCode);
				fpodList.add(bean);
			}

			resultBean.setFpodList(fpodList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public TranshipmentBookingResultBean getport(String voyageNo) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> portList = new ArrayList<>();
		ArrayList polList = new ArrayList();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.GET_PORT, new Object[] { voyageNo });

			for (Map row : rows) {
				TranshipmentBookingHeader bean = new TranshipmentBookingHeader();
				int seq = Integer.valueOf(String.valueOf(row.get("port_sequence")));
				String port = (String) row.get("from_port_id");
				String portList1 = seq + "-" + port;
				bean.setText(portList1);
				bean.setId(portList1);
				polList.add(bean);
			}

			resultBean.setPolList(polList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public TranshipmentBookingResultBean getvoyage(String vesselId) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<>(
					TranshipmentBookingHeader.class), new Object[] { vesselId });
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TranshipmentBookingResultBean getallvoyage() {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List voyageList = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.GET_ALL_VOYAGE);
			for (Map row : rows) {
				voyageList.add(checkNullValue(String.valueOf(row.get("voyageNo"))));

			}
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");

		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TranshipmentBookingResultBean getservice(String voyageNo) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> serviceList = new ArrayList<>();
		try {
			serviceList = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_SERVICE, new BeanPropertyRowMapper<>(
					TranshipmentBookingHeader.class), new Object[] { voyageNo });
			resultBean.setServiceList(serviceList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TranshipmentBookingDTO addTranshipmentBooking(TranshipmentBookingDTO transhipmentRequestData) throws CustomException {
		boolean isAdded = false;
		DateFormat formatter;
		int row = 0, rowDtl = 0;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		TranshipmentBookingHeader transhipmentRequestHeader = transhipmentRequestData.getTranshipmentRequestHeader();
		List<TranshipmentBooking> transhipmentRequest = transhipmentRequestData.getTranshipmentBooking();
		TranshipmentBookingDTO objTranshipmentBookingDTO = new TranshipmentBookingDTO();

		try {
			String transhipmentDetailId = "";
			String transhipmentSelect = "";
			String totalTransactions;
			String comboFlags;
			int FLAG01 = 0;
			int FLAG1F = 0;
			int FLAG12 = 0;
			int FLAG23 = 0;
			int FLAG34 = 0;
			int FLAG4F = 0;
			String transhipmentRequestNo = generateTranshipmentBookingNo();
			String bookingDate = transhipmentRequestHeader.getBookReqDt();
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp bookingRequestDate = new Timestamp(date.getTime());
			String vesselId = transhipmentRequestHeader.getVesselId();
			String voyageNo = transhipmentRequestHeader.getVoyageNo();
			String serviceId = transhipmentRequestHeader.getSectorId();
			// String sectorCode = getservicecode(serviceName);
			String slot = transhipmentRequestHeader.getSlot();
			String transhipmentType = transhipmentRequestHeader.getTranshipmentType();
			transhipmentSelect = transhipmentRequestHeader.getTranshipmentSelect();
			String mode = transhipmentRequestHeader.getMode();
			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.INTEGER, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { transhipmentRequestNo, bookingRequestDate, vesselId, voyageNo, serviceId, slot, transhipmentType,
					transhipmentSelect, mode, "e030" };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			row = jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, params, types);
			if (row != 0) {
				for (int i = 0; i < transhipmentRequest.size(); i++) {
					String bookingDetailId = generateTransookingDetailNo();

					String completedStatus = "I";
					String completedTransactions;
					if (transhipmentSelect.equals("1")) {
						totalTransactions = "2";
						completedTransactions = "1";
						comboFlags = "F01,F1F";
						// 1 ALLOTED,2 NOT ALLOTED ,0 READY TO ASSIGN
						FLAG01 = 1;
						FLAG12 = 0;
						FLAG23 = 2;
						FLAG34 = 2;
						FLAG4F = 2;

					} else if (transhipmentSelect.equals("2")) {
						totalTransactions = "3";
						completedTransactions = "1";
						comboFlags = "F01,F12,F2F";
						// 1 ALLOTED,2 NOT ALLOTED ,0 READY TO ASSIGN
						FLAG01 = 1;
						FLAG12 = 0;
						FLAG23 = 0;
						FLAG34 = 2;
						FLAG4F = 2;
					} else if (transhipmentSelect.equals("3")) {
						totalTransactions = "4";
						completedTransactions = "1";
						comboFlags = "F01,F12,F23,F3F";
						FLAG01 = 1;
						FLAG12 = 0;
						FLAG23 = 0;
						FLAG34 = 0;
						FLAG4F = 2;
					} else {
						totalTransactions = "5";
						completedTransactions = "1";
						comboFlags = "F01,F12,F23,F34,F4F";
						FLAG01 = 1;
						FLAG12 = 0;
						FLAG23 = 0;
						FLAG34 = 0;
						FLAG4F = 0;
					}
					transhipmentDetailId = generateTranshipmentDetailId();
					String mloName = (transhipmentRequest.get(i)).getMlo();
					if (mloName != null && mloName != "") {
						String mlo = getMloId(mloName);
						String PolwithSeq = (transhipmentRequest.get(i)).getPol();
						String[] splitPol = PolwithSeq.split("-");
						String pol = splitPol[1];
						BigDecimal polSeq = new BigDecimal(splitPol[0]);
						String pot1withSeq = (transhipmentRequest.get(i)).getPot1();
						String[] splitPot1 = pot1withSeq.split("-");
						String pot1 = splitPot1[1];
						BigDecimal pot1Seq = new BigDecimal(splitPot1[0]);
						String pot2 = (transhipmentRequest.get(i)).getPot2();
						String pot3 = (transhipmentRequest.get(i)).getPot3();
						String pot4 = (transhipmentRequest.get(i)).getPot4();
						String fpod = (transhipmentRequest.get(i)).getFpod();
						double m20 = (transhipmentRequest.get(i)).getM20();
						double m40 = (transhipmentRequest.get(i)).getM40();
						double m45 = (transhipmentRequest.get(i)).getM45();
						double d20 = (transhipmentRequest.get(i)).getD20();
						double d40 = (transhipmentRequest.get(i)).getD40();
						double d45 = (transhipmentRequest.get(i)).getD45();
						double r20 = (transhipmentRequest.get(i)).getR20();
						double r40 = (transhipmentRequest.get(i)).getR40();
						double oog20 = (transhipmentRequest.get(i)).getOog20();
						double oog40 = (transhipmentRequest.get(i)).getOog40();
						double ri20 = (transhipmentRequest.get(i)).getRi20();
						double ri40 = (transhipmentRequest.get(i)).getRi40();
						double mh40 = (transhipmentRequest.get(i)).getMh40();
						double dh40 = (transhipmentRequest.get(i)).getDh40();
						double rh40 = (transhipmentRequest.get(i)).getRh40();
						double di20 = (transhipmentRequest.get(i)).getDi20();
						double di40 = (transhipmentRequest.get(i)).getDi40();
						double mi20 = (transhipmentRequest.get(i)).getMi20();
						double mi40 = (transhipmentRequest.get(i)).getMi40();

						double totTues = (transhipmentRequest.get(i)).getTotTues();
						double weight = (transhipmentRequest.get(i)).getWeight();
						double oogsl = (transhipmentRequest.get(i)).getOogsl();
						String remarks = (transhipmentRequest.get(i)).getRemarks();
						String wo = (transhipmentRequest.get(i)).getWo();
						String woNum = String.valueOf(wo);

						String stack = (transhipmentRequest.get(i).getStackCode());
						String inCharge = (transhipmentRequest.get(i).getImCharge());
						String invoiceToShort = (transhipmentRequest.get(i).getInvoiceToShort());
						String quotNo = (transhipmentRequest.get(i).getQuotationNo());
						String invoiceTo = getpayerToCode(invoiceToShort);
						String shipment = (transhipmentRequest.get(i).getShipment());
						String shipper;
						if ("BA1000".equals(slot))
							shipper = mlo;
						else
							shipper = slot;

				/*		Object[] paramsDtl1 = new Object[] { transbsbookingDetailId, transhipmentDetailId, transhipmentRequestNo, mlo, pol, polSeq,
								pot1, "", "", "", fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20,
								di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, IM51_20, IM51_40, stack, inCharge,
								invoiceTo, shipment, "P", shipper, "1", "1", "I", pot1Seq, "nosplit", createdBy, 1, 0, 6, 6, 6, slot,
								bookingRefDetailId, special,billingTerms, 1, null, subSlot };*/
						String subslot = checkNullValue((transhipmentRequest.get(i)).getSubSlot()).isEmpty() ? "BA1000"
								: getslotId((transhipmentRequest.get(i)).getSubSlot());
						Object[] paramsDtl = new Object[] { bookingDetailId, transhipmentDetailId, transhipmentRequestNo, mlo, pol, polSeq, pot1,
								pot2, pot3, pot4, fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20,
								di40, checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getDi45())), mi20, mi40,
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOdo20())),
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOdo40())),
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOogi20())),
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOogi40())),
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getFlexi20())),
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getFlexi40())),
								totTues, weight, oogsl, remarks, woNum,
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getIm5120())),
								checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getIm5140())),
								stack, inCharge, invoiceTo, shipment, "P", shipper,
								totalTransactions, completedTransactions, completedStatus, pot1Seq, comboFlags, "e016", FLAG01, FLAG12, FLAG23,
								FLAG34, FLAG4F, slot, null, (transhipmentRequest.get(i)).getSpecial(),
								(transhipmentRequest.get(i)).getBillingTerms(), transhipmentSelect,
								(transhipmentRequest.get(i)).getExvoyage(), subslot, quotNo };
						rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, paramsDtl);

					}
				}

				if (rowDtl != 0) {
					createDirectBooking(transhipmentRequestData, transhipmentDetailId);
				}
			}
			isAdded = true;

			if (isAdded) {
				objTranshipmentBookingDTO = editTranshipmentBooking(transhipmentRequestNo);

			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception " + e);
		}

		return objTranshipmentBookingDTO;
	}

	private TranshipmentBookingDTO createDirectBooking(TranshipmentBookingDTO transhipmentRequestData, String transhipmentDetailId)
			throws ParseException {
		TranshipmentBookingDTO objtransResult = new TranshipmentBookingDTO();
		boolean isDirect = false;
		boolean bookingAvail = false;
		try {
			TranshipmentBookingHeader headerData = transhipmentRequestData.getTranshipmentRequestHeader();
			DateFormat formatter;

			formatter = new SimpleDateFormat("dd/MM/yyyy");
			List<TranshipmentBooking> detailData = transhipmentRequestData.getTranshipmentBooking();
			String bookingRequestNo = generateBookingRequestNo();
			String slot = headerData.getSlot();
			String bookingDate = headerData.getBookReqDt();
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp bookingRequestDate = new Timestamp(date.getTime());
			String type = headerData.getTranshipmentType();
			String mode = headerData.getMode();
			String vesselId = headerData.getVesselId();
			String voyageNo = headerData.getVoyageNo();
			String serviceId = headerData.getSectorId();
			String mloName, mlo = null, pol = null, pot1 = null, stack = null;

			for (int i = 0; i < detailData.size(); i++) {
				mloName = (detailData.get(i)).getMlo();
				if (mloName != null && mloName != "") {
					mlo = getMloId(mloName);
					stack = (detailData.get(i).getStackCode());
					String PolwithSeq = (detailData.get(i)).getPol();
					pot1 = (detailData.get(i)).getPot1();

					String[] splitPol = PolwithSeq.split("-");
				}

			}
			/*
			 * bookingAvail = checkifBookingAvail(mlo, pol, pot1, slot, stack,
			 * voyageNo, IM51); if (bookingAvail) {
			 */
			// String sectorCode = getservicecode(serviceName);
			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR };
			Object[] params = new Object[] { bookingRequestNo, bookingRequestDate, vesselId, voyageNo, serviceId, type, mode, "e004" };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int rowDir = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_HEADER_TRANS, params, types);
			if (rowDir != 0) {

				String transDetailId = transhipmentDetailId;
				for (int i = 0; i < detailData.size(); i++) {
					mloName = (detailData.get(i)).getMlo();
					if (mloName != null && mloName != "") {
						String bookingDetailId = generateBookingDetailNo();
						mlo = getMloId(mloName);
						String PolwithSeq = (detailData.get(i)).getPol();
						String[] splitPol = PolwithSeq.split("-");
						pol = splitPol[1];
						BigDecimal polSeq = new BigDecimal(splitPol[0]);
						String PodwithSeq = (detailData.get(i)).getPot1();
						String[] splitPod = PodwithSeq.split("-");
						String pod = splitPod[1];
						BigDecimal podSeq = new BigDecimal(splitPod[0]);
						double m20 = (detailData.get(i)).getM20();
						double m40 = (detailData.get(i)).getM40();
						double m45 = (detailData.get(i)).getM45();
						double d20 = (detailData.get(i)).getD20();
						double d40 = (detailData.get(i)).getD40();
						double d45 = (detailData.get(i)).getD45();
						double r20 = (detailData.get(i)).getR20();
						double r40 = (detailData.get(i)).getR40();
						double oog20 = (detailData.get(i)).getOog20();
						double oog40 = (detailData.get(i)).getOog40();
						double ri20 = (detailData.get(i)).getRi20();
						double ri40 = (detailData.get(i)).getRi40();
						double mh40 = (detailData.get(i)).getMh40();
						double dh40 = (detailData.get(i)).getDh40();
						double rh40 = (detailData.get(i)).getRh40();
						double di20 = (detailData.get(i)).getDi20();
						double di40 = (detailData.get(i)).getDi40();
						double mi20 = (detailData.get(i)).getMi20();
						double mi40 = (detailData.get(i)).getMi40();

						double totTues = (detailData.get(i)).getTotTues();
						double weight = (detailData.get(i)).getWeight();
						double oogsl = (detailData.get(i)).getOogsl();
						String remarks = (detailData.get(i)).getRemarks();
						String wo = (detailData.get(i)).getWo();
						String woNum = String.valueOf(wo);

						stack = (detailData.get(i).getStackCode());
						String inCharge = (detailData.get(i).getImCharge());
						String invoiceTo = (detailData.get(i).getInvoiceTo());
						String shipment = (detailData.get(i).getShipment());
						String shipper;
						if ("BA1000".equals(slot))
							shipper = mlo;
						else
							shipper = slot;
						int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
								Types.INTEGER };
						Object[] paramsDtl = new Object[] { bookingDetailId, transDetailId, bookingRequestNo, mlo, pol, pod, slot, m20, m40, m45,
								d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, totTues, weight, oogsl,
								remarks, woNum, stack, inCharge, invoiceTo, shipment, "P", shipper, "e016", polSeq, podSeq };
						int rowDtlDir = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_FIRSTDIRECT_BOOKING_REQUEST_DETAIL_FIRSTSPLIT, paramsDtl,
								typesDtl);
						if (rowDtlDir != 0) {
							isDirect = true;
						}
					}
				}
				objtransResult.setMessage("Booking created successfully");
				objtransResult.setSuccess(false);
			}
			/*
			 * }else { bookingAvail = false; objtransResult.setMessage(
			 * "Booking Already Avaiable"); objtransResult.setSuccess(false); }
			 */
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception " + e);
		}

		return objtransResult;
	}

	private boolean checkifBookingAvail(String mlo, String pol, String pot1, String slot, String stack, String voyageNo, int IM51) {
		boolean bookingAvail = false;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		Integer isAvail = jdbcTemplate.queryForObject(BookingRequestQueryUtil.CheeckIfBookingAvail, new Object[] { mlo, pol, pot1, slot, stack,
				voyageNo }, Integer.class);

		if (isAvail >= 1) {
			Integer imcoValue = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getImco, new Object[] { mlo, pol, pot1, slot, stack, voyageNo },
					Integer.class);
			if (imcoValue == 0) {
				bookingAvail = true;
			} else if (imcoValue == 1) {
				Integer im = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getIm, new Object[] { mlo, pol, pot1, slot, stack, voyageNo },
						Integer.class);
				if (im == 0) {
					if (IM51 == 0 && im == 0) {
						bookingAvail = false;
					} else if (IM51 > 0 && im == 0) {
						bookingAvail = true;
					}
				}

			} else {
				bookingAvail = false;
			}
		} else {
			bookingAvail = true;
		}
		return bookingAvail;
	}

	public String getpayerToCode(String invoiceToShort) {

		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_invoiceCode, new Object[] { invoiceToShort });
			invoiceToShort = (String) bookingReq.get("invoiceTo");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in retreiving payerCode", sqle);
		}

		return invoiceToShort;

	}

	public String getservicecode(String serviceName) {

		String sectorCode = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_SERVICECODE, new Object[] { serviceName });
			sectorCode = (String) bookingReq.get("sector_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in serviceCode", sqle);
		}

		return sectorCode;

	}

	public List fetchpayerCode(String mloShortName) {
		List payerList = new ArrayList();
		String invoiceshort = null;
		String mloCode = getMloId(mloShortName);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.PAYER_CODE, new Object[] { mloCode });

			for (Map row : rows) {

				String invoiceToCode = (String) row.get("payer_id");
				if (invoiceToCode != null || invoiceToCode != "") {
					invoiceshort = getShort(invoiceToCode);
					payerList.add(invoiceshort);
				}

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in payerList", e);
		}
		return payerList;

	}

	public String getShort(String invoiceToCode) {

		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_invoiceShort, new Object[] { invoiceToCode });

			invoiceToCode = (String) bookingReq.get("invoiceToShort");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in retreiving invoice short name", sqle);

		}

		return invoiceToCode;

	}

	private String generateTranshipmentDetailId() {
		String transhipmentDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GETTRANSHIPMENTDETAILID);

			transhipmentDetailNoValue = (String) bookingReq.get("transhipmentDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentDetailId", sqle);
		}
		return transhipmentDetailNoValue;
	}

	public String generateTransookingDetailNo() {

		String bookingDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_DETAIL_ID);

			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingDetailId", sqle);
		}
		return bookingDetailNoValue;
	}

	public String generateBookingDetailNo() {

		String bookingDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_DETAIL_ID);

			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingDetailId", sqle);
		}
		return bookingDetailNoValue;
	}

	public String generateTranshipmentBookingNo() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_BOOKING_REQUEST_ROWID);
			bookingRequestNoValue = (String) bookingReq.get("BookingRequestId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentRequestId", sqle);
		}
		return bookingRequestNoValue;
	}

	public String generateTranshipmentBookingDetailNo() {

		String bookingDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_DETAIL_ID);

			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingDetailId", sqle);
		}
		return bookingDetailNoValue;
	}

	public String getMloId(String mloName) {

		String mloId = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_mloid, new Object[] { mloName });
			mloId = (String) bookingReq.get("mlo_code");

		} catch (EmptyResultDataAccessException sqle) {

		} catch (Exception e) {
			//LOGGER.error("Error in retreiving mloCode");
		}

		return mloId;

	}

	@Transactional
	@Override
	public String deleteTranshipmentBooking(String bookingDetailId) throws CustomException, Exception {
		boolean isDeleted = false;
		String msg = "";
		try {
			if(bookingDetailId!=null && !bookingDetailId.isEmpty()){
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.CHECK_LOADING_EXISTS,
					new Object[] { bookingDetailId });
			int count = 0;
			for (Map row : rows) {
				count = Integer.parseInt(String.valueOf(row.get("countdata")));
			}
			if (count == 0) {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				TranshipmentBooking bean = edituserlog(bookingDetailId);

				UserLog userLog = userlogDao.userLogForDelete(bean, bookingDetailId, userId);
				auditLogDao.auditLogForDelete(bean, userLog, bookingDetailId);

				String id = generateBookingRequestNo(bookingDetailId);
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.SELETE_TRASHIPMENT_BOOKING,
						new Object[] { bookingDetailId });
				Connection connection = null;
				connection = jdbcTemplate.getDataSource().getConnection();
				for (Map row1 : rows1) {
					
					CallableStatement cs1 = connection.prepareCall("{call update_transbook('"+row1.get("BOOK_DTL_ID")+"')}");
					cs1.execute();
					cs1.close();
				}
				connection.close();
				jdbcTemplate.update(TranshipmentBookingQueryUtil.RE_UPDATE_DATA, new Object[] { bookingDetailId });
				int value = jdbcTemplate.update(TranshipmentBookingQueryUtil.DELETE_TRANSHIPMENT_BOOKING_DETAIL_INFO, bookingDetailId);
				
				int deleteboo = jdbcTemplate.update(TranshipmentBookingQueryUtil.DELETE_TRASHIPMENT_BOOKING_TRANS, id);
				msg = "T/S BOOKING deleted successfully";

			} else {
				msg = "LOADING CREATED FOR T/S BOOKING";
			}
			
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			throw new CustomException(BookingRequestMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}

		return msg;
	}

	public String generateBookingRequestNo(String id) {

		String bookingRequestNoValue = "";

		try {
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.GET_BOOK_DTL, new Object[] { id });
			
			for (Map row : rows) {
				bookingRequestNoValue = String.valueOf(row.get("bookingdata"));
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);
		}
		return bookingRequestNoValue;
	}

	@Override
	public TranshipmentBookingDTO editTranshipmentBooking(String bookingRequestNo) throws CustomException {
		TranshipmentBookingDTO objtranshipmentRequest = new TranshipmentBookingDTO();
		TranshipmentBookingHeader transhipmentRequestHeader = new TranshipmentBookingHeader();
		List<TranshipmentBooking> transhipmentRequest = new ArrayList<>();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 List<Map<String, Object>> rows = new ArrayList<>();
			 if(!isagent){
				  rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.EDIT_TRANSHIPMENT_BOOKING + "'"
							+ bookingRequestNo + "'"  );
			 }else{
				   rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.EDIT_TRANSHIPMENT_BOOKING + "'"
							+ bookingRequestNo + "' and (bd.pol " + "IN(" + portstr + ")  or bd.pot1 " + "IN(" + portstr + ") or bd.pot2 " + "IN(" + portstr + ") or bd.pot3 " + "IN(" + portstr + ") or bd.pot4 " + "IN(" + portstr + "))" );
			 }
			
			for (Map row : rows) {
				TranshipmentBooking transhipmentRequestBean = new TranshipmentBooking();
				transhipmentRequestHeader.setBookingDetailId(checkNullValue(String.valueOf(row.get("BOOK_DTL_ID"))));
				transhipmentRequestHeader.setBookingRequestNo(bookingRequestNo);
				transhipmentRequestHeader.setBookReqDt(checkNullValue(String.valueOf(row.get("bkdate"))));
				transhipmentRequestHeader.setVesselId(checkNullValue(String.valueOf(row.get("vessel_id"))));
				transhipmentRequestHeader.setVoyageNo(checkNullValue(String.valueOf(row.get("voyage_no"))));
				transhipmentRequestHeader.setSectorId(checkNullValue(String.valueOf(row.get("sector_id"))));
				transhipmentRequestHeader.setSlot(checkNullValue(String.valueOf(row.get("slot_ac"))));
				transhipmentRequestHeader.setTranshipmentSelect(((String) row.get("transhipmentSelect")));
				String portCondition = checkNullValue(String.valueOf(row.get("transhipmentSelect")));
				transhipmentRequestBean.setMlo(checkNullValue(String.valueOf(row.get("MLO_SHORT_NAME"))));
				transhipmentRequestBean.setMlocode(checkNullValue(String.valueOf(row.get("MLO"))));
				transhipmentRequestBean.setTranshipmentDetailId(checkNullValue(String.valueOf(row.get("transhipment_dtl_id"))));

				transhipmentRequestHeader.setSlotActName(checkNullValue(String.valueOf(row.get("slot_sht_name"))));

				transhipmentRequestBean.setInvoiceListPayer(fetchpayerCode(transhipmentRequestBean.getMlo()));

				transhipmentRequestBean.setSlotActName(checkNullValue(String.valueOf(row.get("subslotname"))));
				// 1
				if (portCondition.equals("1")) {
					String polname = (String) row.get("POL");
					if (row.get("polseq") != null) {
						int polwithSeq = Integer.parseInt((String.valueOf(row.get("polseq"))));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt((String.valueOf(row.get("pot1_seq"))));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
				}
				if (portCondition.equals("2")) {
					String polname = (String) row.get("POL");
					if (row.get("polseq") != null) {
						int polwithSeq = Integer.parseInt((String.valueOf(row.get("polseq"))));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					// 1
					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt((String.valueOf(row.get("pot1_seq"))));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
					// 2

					transhipmentRequestBean.setPot2(checkNullValue(String.valueOf(row.get("POT2"))));
				}

				if (portCondition.equals("3")) {
					String polname = (String) row.get("POL");
					if (row.get("polseq") != null) {
						int polwithSeq = Integer.parseInt((String.valueOf(row.get("polseq"))));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					// 1
					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt((String.valueOf(row.get("pot1_seq"))));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
					// 2

					transhipmentRequestBean.setPot2(checkNullValue(String.valueOf(row.get("POT2"))));

					transhipmentRequestBean.setPot3(checkNullValue(String.valueOf(row.get("POT3"))));
				}

				if (portCondition.equals("4")) {
					String polname = (String) row.get("POL");
					if (row.get("polseq") != null) {
						int polwithSeq = Integer.parseInt((String.valueOf(row.get("polseq"))));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt((String.valueOf(row.get("pot1_seq"))));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
					transhipmentRequestBean.setPot2(checkNullValue(String.valueOf(row.get("POT2"))));
					transhipmentRequestBean.setPot3(checkNullValue(String.valueOf(row.get("POT3"))));
					transhipmentRequestBean.setPot4(checkNullValue(String.valueOf(row.get("POT4"))));

				}

				transhipmentRequestBean.setFpod(checkNullValue(String.valueOf(row.get("FPOD"))));
				transhipmentRequestBean.setM20(checkNulldoubleValue(String.valueOf(row.get("m20"))));
				transhipmentRequestBean.setM40(checkNulldoubleValue(String.valueOf(row.get("m40"))));
				transhipmentRequestBean.setM45(checkNulldoubleValue(String.valueOf(row.get("m45"))));
				transhipmentRequestBean.setD20(checkNulldoubleValue(String.valueOf(row.get("d20"))));
				transhipmentRequestBean.setD40(checkNulldoubleValue(String.valueOf(row.get("d40"))));
				transhipmentRequestBean.setD45(checkNulldoubleValue(String.valueOf(row.get("d45"))));
				transhipmentRequestBean.setR20(checkNulldoubleValue(String.valueOf(row.get("r20"))));
				transhipmentRequestBean.setR40(checkNulldoubleValue(String.valueOf(row.get("r40"))));
				transhipmentRequestBean.setOog20(checkNulldoubleValue(String.valueOf(row.get("oog20"))));
				transhipmentRequestBean.setOog40(checkNulldoubleValue(String.valueOf(row.get("oog40"))));
				transhipmentRequestBean.setRi20(checkNulldoubleValue(String.valueOf(row.get("ri20"))));
				transhipmentRequestBean.setRi40(checkNulldoubleValue(String.valueOf(row.get("ri40"))));
				transhipmentRequestBean.setMh40(checkNulldoubleValue(String.valueOf(row.get("mh40"))));
				transhipmentRequestBean.setDh40(checkNulldoubleValue(String.valueOf(row.get("dh40"))));
				transhipmentRequestBean.setRh40(checkNulldoubleValue(String.valueOf(row.get("rh40"))));
				transhipmentRequestBean.setDi20(checkNulldoubleValue(String.valueOf(row.get("di20"))));
				transhipmentRequestBean.setDi40(checkNulldoubleValue(String.valueOf(row.get("di40"))));
				transhipmentRequestBean.setMi20(checkNulldoubleValue(String.valueOf(row.get("mi20"))));
				transhipmentRequestBean.setMi40(checkNulldoubleValue(String.valueOf(row.get("mi40"))));
				transhipmentRequestBean.setFlexi20(checkNulldoubleValue(String.valueOf(row.get("flexi"))));
				transhipmentRequestBean.setTotTues(checkNulldoubleValue(String.valueOf(row.get("total_tues"))));
				transhipmentRequestBean.setWeight(checkNulldoubleValue(String.valueOf(row.get("weight"))));
				transhipmentRequestBean.setOogsl(checkNulldoubleValue(String.valueOf(row.get("oog_slot_loss"))));
				transhipmentRequestBean.setRemarks(checkNullValue(String.valueOf(row.get("remarks"))));
				transhipmentRequestBean.setFlexi20(checkNulldoubleValue(String.valueOf(row.get("FLEXI_20"))));
				transhipmentRequestBean.setFlexi40(checkNulldoubleValue(String.valueOf(row.get("FLEXI_40"))));
				transhipmentRequestBean.setIm5120(checkNulldoubleValue(String.valueOf(row.get("IM51_20"))));
				transhipmentRequestBean.setIm5140(checkNulldoubleValue(String.valueOf(row.get("IM51_40"))));
				transhipmentRequestBean.setSpecial(checkNullValue(String.valueOf(row.get("SPECIAL"))));
				transhipmentRequestBean.setBillingTerms(checkNullValue(String.valueOf(row.get("billingTerms"))));
				/*transhipmentRequestBean.setDi45(checkNulldoubleValue(String.valueOf(row.get("di45"))));
				transhipmentRequestBean.setOdo20(checkNulldoubleValue(String.valueOf(row.get("odo20"))));
				transhipmentRequestBean.setOdo40(checkNulldoubleValue(String.valueOf(row.get("odo40"))));
				transhipmentRequestBean.setOogi20(checkNulldoubleValue(String.valueOf(row.get("oogi20"))));
				transhipmentRequestBean.setOogi40(checkNulldoubleValue(String.valueOf(row.get("oogi40"))));*/
				transhipmentRequestBean.setDi45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("di45"))));
				transhipmentRequestBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo20"))));
				transhipmentRequestBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("odo40"))));
				transhipmentRequestBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi20"))));
				transhipmentRequestBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oogi40"))));
				/*
				 * String im51Val = (String) row.get("IM51");
				 * transhipmentRequestBean.setIm51(Integer.parseInt(im51Val));
				 */

				transhipmentRequestBean.setStackCode(checkNullValue(String.valueOf(row.get("STACK"))));
				transhipmentRequestBean.setImCharge(checkNullValue(String.valueOf(row.get("IMCHARGE"))));
				transhipmentRequestBean.setInvoiceTo(checkNullValue(String.valueOf(row.get("INVOICE_TO"))));
				transhipmentRequestBean.setWo(checkNullValue(String.valueOf(row.get("wo_no"))));
				String invoiceToCode = checkNullValue(String.valueOf(row.get("INVOICE_TO")));
				String invoiceToShort = getShort(invoiceToCode);
				transhipmentRequestBean.setInvoiceToShort(invoiceToShort);
				transhipmentRequestBean.setBookingDetailId(checkNullValue(String.valueOf(row.get("bookingDetailId"))));
				transhipmentRequestBean.setShipment(checkNullValue(String.valueOf(row.get("SHIPMENT"))));
				transhipmentRequestHeader.setisEdit(true);

				String vesselcapacity = getvesselcapacity(transhipmentRequestHeader.getVesselId(), transhipmentRequestHeader.getSectorId());
				transhipmentRequestHeader.setVesselCapacity(vesselcapacity);

				transhipmentRequest.add(transhipmentRequestBean);
			}

			objtranshipmentRequest.setTranshipmentRequestHeader(transhipmentRequestHeader);
			objtranshipmentRequest.setTranshipmentBooking(transhipmentRequest);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtranshipmentRequest;

	}

	public TranshipmentBooking edituserlog(String bookingdetailId) {
		TranshipmentBooking transhipmentRequestBean = new TranshipmentBooking();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.EDIT_USER_LOG + "'" + bookingdetailId + "'");
			for (Map row : rows) {

				String portCondition = (String) row.get("transhipmentSelect");
				transhipmentRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				transhipmentRequestBean.setMlocode((String) row.get("MLO"));

				transhipmentRequestBean.setInvoiceListPayer(fetchpayerCode(transhipmentRequestBean.getMlo()));

				transhipmentRequestBean.setSlotActName((String) row.get("subslotname"));
				// 1
				if (portCondition.equals("1")) {
					String polname = (String) row.get("POL");
					if (row.get("polseq") != null) {
						int polwithSeq = Integer.parseInt(String.valueOf(row.get("polseq")));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt(String.valueOf(row.get("pot1_seq")));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
				}
				if (portCondition.equals("2")) {
					String polname = (String) row.get("POL");
					if (row.get("polseq") != null) {
						int polwithSeq =Integer.parseInt(String.valueOf(row.get("polseq")));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					// 1
					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt(String.valueOf(row.get("pot1_seq")));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
					// 2

					transhipmentRequestBean.setPot2(checkNullValue(String.valueOf(row.get("POT2"))));
				}

				if (portCondition.equals("3")) {
					String polname = checkNullValue(String.valueOf(row.get("POL")));
					if (row.get("polseq") != null) {
						int polwithSeq = Integer.parseInt(String.valueOf(row.get("polseq")));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					// 1
					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt(String.valueOf(row.get("pot1_seq")));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
					// 2

					transhipmentRequestBean.setPot2(checkNullValue(String.valueOf(row.get("POT2"))));

					transhipmentRequestBean.setPot3(checkNullValue(String.valueOf(row.get("POT3"))));
				}

				if (portCondition.equals("4")) {
					String polname = checkNullValue(String.valueOf(row.get("POL")));
					if (row.get("polseq") != null) {
						int polwithSeq = Integer.parseInt(String.valueOf(row.get("polseq")));
						transhipmentRequestBean.setPol(polwithSeq + "-" + polname);
					} else {

						transhipmentRequestBean.setPol(0 + "-" + polname);
					}

					String pot1name = (String) row.get("POT1");
					if (row.get("pot1_seq") != null) {
						int pot1withSeq = Integer.parseInt(String.valueOf(row.get("pot1_seq")));
						transhipmentRequestBean.setPot1(pot1withSeq + "-" + pot1name);
					} else {
						transhipmentRequestBean.setPot1(0 + "-" + pot1name);
					}
					transhipmentRequestBean.setPot2(checkNullValue(String.valueOf(row.get("POT2"))));
					transhipmentRequestBean.setPot3(checkNullValue(String.valueOf(row.get("POT3"))));
					transhipmentRequestBean.setPot4(checkNullValue(String.valueOf(row.get("POT4"))));

				}
				transhipmentRequestBean.setTranshipmentDetailId(checkNullValue(String.valueOf(row.get("transhipment_dtl_id"))));
				transhipmentRequestBean.setFpod(checkNullValue(String.valueOf(row.get("FPOD"))));
				transhipmentRequestBean.setM20(checkNulldoubleValue(String.valueOf(row.get("m20"))));
				transhipmentRequestBean.setM40(checkNulldoubleValue(String.valueOf(row.get("m40"))));
				transhipmentRequestBean.setM45(checkNulldoubleValue(String.valueOf(row.get("m45"))));
				transhipmentRequestBean.setD20(checkNulldoubleValue(String.valueOf(row.get("d20"))));
				transhipmentRequestBean.setD40(checkNulldoubleValue(String.valueOf(row.get("d40"))));
				transhipmentRequestBean.setD45(checkNulldoubleValue(String.valueOf(row.get("d45"))));
				transhipmentRequestBean.setR20(checkNulldoubleValue(String.valueOf(row.get("r20"))));
				transhipmentRequestBean.setR40(checkNulldoubleValue(String.valueOf(row.get("r40"))));
				transhipmentRequestBean.setOog20(checkNulldoubleValue(String.valueOf(row.get("oog20"))));
				transhipmentRequestBean.setOog40(checkNulldoubleValue(String.valueOf(row.get("oog40"))));
				transhipmentRequestBean.setRi20(checkNulldoubleValue(String.valueOf(row.get("ri20"))));
				transhipmentRequestBean.setRi40(checkNulldoubleValue(String.valueOf(row.get("ri40"))));
				transhipmentRequestBean.setMh40(checkNulldoubleValue(String.valueOf(row.get("mh40"))));
				transhipmentRequestBean.setDh40(checkNulldoubleValue(String.valueOf(row.get("dh40"))));
				transhipmentRequestBean.setRh40(checkNulldoubleValue(String.valueOf(row.get("rh40"))));
				transhipmentRequestBean.setDi20(checkNulldoubleValue(String.valueOf(row.get("di20"))));
				transhipmentRequestBean.setDi40(checkNulldoubleValue(String.valueOf(row.get("di40"))));
				transhipmentRequestBean.setMi20(checkNulldoubleValue(String.valueOf(row.get("mi20"))));
				transhipmentRequestBean.setMi40(checkNulldoubleValue(String.valueOf(row.get("mi40"))));
				transhipmentRequestBean.setFlexi20(checkNulldoubleValue(String.valueOf(row.get("flexi"))));
				transhipmentRequestBean.setTotTues(checkNulldoubleValue(String.valueOf(row.get("total_tues"))));
				transhipmentRequestBean.setWeight(checkNulldoubleValue(String.valueOf(row.get("weight"))));
				transhipmentRequestBean.setOogsl(checkNulldoubleValue(String.valueOf(row.get("oog_slot_loss"))));
				transhipmentRequestBean.setRemarks(checkNullValue(String.valueOf(row.get("remarks"))));
				transhipmentRequestBean.setFlexi20(checkNulldoubleValue(String.valueOf(row.get("FLEXI_20"))));
				transhipmentRequestBean.setFlexi40(checkNulldoubleValue(String.valueOf(row.get("FLEXI_40"))));
				transhipmentRequestBean.setIm5120(checkNulldoubleValue(String.valueOf(row.get("IM51_20"))));
				transhipmentRequestBean.setIm5140(checkNulldoubleValue(String.valueOf(row.get("IM51_40"))));
				transhipmentRequestBean.setSpecial(checkNullValue(String.valueOf(row.get("SPECIAL"))));
				transhipmentRequestBean.setBillingTerms(checkNullValue(String.valueOf(row.get("billingTerms"))));

				/*
				 * String im51Val = (String) row.get("IM51");
				 * transhipmentRequestBean.setIm51(Integer.parseInt(im51Val));
				 */

				transhipmentRequestBean.setStackCode(checkNullValue(String.valueOf(row.get("STACK"))));
				transhipmentRequestBean.setImCharge(checkNullValue(String.valueOf(row.get("IMCHARGE"))));
				transhipmentRequestBean.setInvoiceTo(checkNullValue(String.valueOf(row.get("INVOICE_TO"))));
				transhipmentRequestBean.setWo((String.valueOf(row.get("wo_no"))));
				String invoiceToCode = checkNullValue(String.valueOf(row.get("INVOICE_TO")));
				String invoiceToShort = getShort(invoiceToCode);
				transhipmentRequestBean.setInvoiceToShort(invoiceToShort);
				transhipmentRequestBean.setBookingDetailId(checkNullValue(String.valueOf(row.get("bookingDetailId"))));
				transhipmentRequestBean.setShipment(checkNullValue(String.valueOf(row.get("SHIPMENT"))));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return transhipmentRequestBean;
	}

	@Override
	public List<TranshipmentBooking> editTranshipmentBookingvessel(String voyage) {

		List<TranshipmentBooking> transhipmentRequest = new ArrayList<>();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.EDIT_TRASHIPMENT, new Object[] { voyage });
			for (Map row : rows) {
				TranshipmentBooking transhipmentRequestBean = new TranshipmentBooking();

				transhipmentRequestBean.setSubSlot(checkNullValue(String.valueOf(row.get("sub_slot"))));
				transhipmentRequestBean.setBookingDetailId(checkNullValue(String.valueOf(row.get("BOOK_DTL_ID"))));

				transhipmentRequestBean.setMlo(checkNullValue(String.valueOf(row.get("mlo_short_name"))));
				transhipmentRequestBean.setPol(checkNullValue(String.valueOf(row.get("POL"))));
				transhipmentRequestBean.setExvoyage(checkNullValue(String.valueOf(row.get("EX_VOYAGE"))));
				transhipmentRequestBean.setPot1(checkNullValue(String.valueOf(row.get("pot1"))));
				transhipmentRequestBean.setPot2(checkNullValue(String.valueOf(row.get("pot2"))));
				transhipmentRequestBean.setPot3(checkNullValue(String.valueOf(row.get("pot3"))));
				transhipmentRequestBean.setPot4(checkNullValue(String.valueOf(row.get("pot4"))));

				transhipmentRequestBean.setFpod(checkNullValue(String.valueOf(row.get("FPOD"))));
				transhipmentRequestBean.setM20(checkNulldoubleValue(String.valueOf(row.get("m20"))));
				transhipmentRequestBean.setM40(checkNulldoubleValue(String.valueOf(row.get("m40"))));
				transhipmentRequestBean.setM45(checkNulldoubleValue(String.valueOf(row.get("m45"))));
				transhipmentRequestBean.setD20(checkNulldoubleValue(String.valueOf(row.get("d20"))));
				transhipmentRequestBean.setD40(checkNulldoubleValue(String.valueOf(row.get("d40"))));
				transhipmentRequestBean.setD45(checkNulldoubleValue(String.valueOf(row.get("d45"))));
				transhipmentRequestBean.setR20(checkNulldoubleValue(String.valueOf(row.get("r20"))));
				transhipmentRequestBean.setR40(checkNulldoubleValue(String.valueOf(row.get("r40"))));
				transhipmentRequestBean.setOog20(checkNulldoubleValue(String.valueOf(row.get("oog20"))));
				transhipmentRequestBean.setOog40(checkNulldoubleValue(String.valueOf(row.get("oog40"))));
				transhipmentRequestBean.setRi20(checkNulldoubleValue(String.valueOf(row.get("ri20"))));
				transhipmentRequestBean.setRi40(checkNulldoubleValue(String.valueOf(row.get("ri40"))));
				transhipmentRequestBean.setMh40(checkNulldoubleValue(String.valueOf(row.get("mh40"))));
				transhipmentRequestBean.setDh40(checkNulldoubleValue(String.valueOf(row.get("dh40"))));
				transhipmentRequestBean.setRh40(checkNulldoubleValue(String.valueOf(row.get("rh40"))));
				transhipmentRequestBean.setDi20(checkNulldoubleValue(String.valueOf(row.get("di20"))));
				transhipmentRequestBean.setDi40(checkNulldoubleValue(String.valueOf(row.get("di40"))));
				transhipmentRequestBean.setMi20(checkNulldoubleValue(String.valueOf(row.get("mi20"))));
				transhipmentRequestBean.setMi40(checkNulldoubleValue(String.valueOf(row.get("mi40"))));
				transhipmentRequestBean.setFlexi20(checkNulldoubleValue(String.valueOf(row.get("flexi"))));
				transhipmentRequestBean.setTotTues(checkNulldoubleValue(String.valueOf(row.get("total_tues"))));
				transhipmentRequestBean.setWeight(checkNulldoubleValue(String.valueOf(row.get("weight"))));
				transhipmentRequestBean.setOogsl(checkNulldoubleValue(String.valueOf(row.get("oog_slot_loss"))));
				transhipmentRequestBean.setRemarks(((String) row.get("remarks")));
				transhipmentRequestBean.setFlexi20(checkNulldoubleValue(String.valueOf(row.get("FLEXI_20"))));
				transhipmentRequestBean.setFlexi40(checkNulldoubleValue(String.valueOf(row.get("FLEXI_40"))));
				transhipmentRequestBean.setIm5120(checkNulldoubleValue(String.valueOf(row.get("IM51_20"))));
				transhipmentRequestBean.setIm5140(checkNulldoubleValue(String.valueOf(row.get("IM51_40"))));
				transhipmentRequestBean.setSpecial(checkNullValue(String.valueOf(row.get("SPECIAL"))));
				transhipmentRequestBean.setBillingTerms(checkNullValue(String.valueOf(row.get("billingTerms"))));
				transhipmentRequestBean.setStackCode(((String) row.get("STACK")));
				transhipmentRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				transhipmentRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));
				transhipmentRequestBean.setWo((String) row.get("wo_no"));
				String invoiceToCode = (String) row.get("INVOICE_TO");
				String invoiceToShort = getShort(invoiceToCode);
				transhipmentRequestBean.setInvoiceToShort(invoiceToShort);

				transhipmentRequestBean.setShipment(((String) row.get("SHIPMENT")));

				transhipmentRequest.add(transhipmentRequestBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);

		}
		return transhipmentRequest;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	private double checkNulldoubleValue(String value) {

		double t = 0;
		try {
			t = Double.parseDouble(value);
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				t = 0;
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	public boolean compareObjects(Object oldObject, Object newObject) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
		boolean result = true;
		BeanMap map = new BeanMap(oldObject);

		PropertyUtilsBean propUtils = new PropertyUtilsBean();

		for (Object propNameObject : map.keySet()) {
			String propertyName = (String) propNameObject;
			System.out.println("propertyName" + propertyName);
			Object property1 = propUtils.getProperty(oldObject, propertyName);
			Object property2 = propUtils.getProperty(newObject, propertyName);
			if (!checkNullObject(property1).equals(checkNullObject(property2))) {
				result = false;
			}
		}

		return result;

	}

	private Object checkNullObject(Object value) {

		Object t = "";
		try {
			if (value == null) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
/*usedddddddddddddddddddddddddddddddddddddddddddddddddddddddd*/
	@Override
	public TranshipmentBookingResultBean updateTranshipmentBooking(TranshipmentBookingDTO transhipmentRequestData) {

		TranshipmentBookingResultBean result = new TranshipmentBookingResultBean();
		String alertMsg = "";
		result.setMessage(alertMsg);
		result.setSuccess(true);
		DateFormat formatter;
		String transhipmentDetailId = "";
		String transhipmentSelect = "";
		String totalTransactions = null;
		String comboFlags;
		int FLAG01 = 0;
		int FLAG12 = 0;
		int FLAG23 = 0;
		int FLAG34 = 0;
		int FLAG4F = 0;

		formatter = new SimpleDateFormat("dd/MM/yyyy");
		TranshipmentBookingHeader transhipmentRequestHeader = transhipmentRequestData.getTranshipmentRequestHeader();
		List<TranshipmentBooking> transhipmentRequest = transhipmentRequestData.getTranshipmentBooking();
		try {
			StringBuffer sb = new StringBuffer();
			String transhipmentRequestNo = transhipmentRequestHeader.getBookingRequestNo();
			String bookingDate = transhipmentRequestHeader.getBookReqDt();
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp bookingRequestDate = new Timestamp(date.getTime());
			String vesselId = transhipmentRequestHeader.getVesselId();
			String voyageNo = transhipmentRequestHeader.getVoyageNo();
			String serviceId = transhipmentRequestHeader.getSectorId();
			// String sectorCode = getservicecode(serviceId);
			String slot = checkNullValue(transhipmentRequestHeader.getSlot()).isEmpty() ? "BA1000" : transhipmentRequestHeader.getSlot();
			String slotname = transhipmentRequestHeader.getSlotActName();
			transhipmentSelect = transhipmentRequestHeader.getTranshipmentSelect();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("transhipmentSelect" + transhipmentSelect);
			int[] types = new int[] { Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR ,Types.INTEGER};
			Object[] params = new Object[] { bookingRequestDate, vesselId, voyageNo, serviceId, slot, transhipmentSelect, transhipmentRequestNo,transhipmentSelect };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPADTE_TRANSHIPMENT_REQUEST_HEADER, params, types);
			for (int i = 0; i < transhipmentRequest.size(); i++) {
				boolean isAvailableDetail = isEditTranshipmentBookingDetailExist(transhipmentRequestNo);
				if (isAvailableDetail) {
					String pol, pot1, pot2, pot3 = null, pot4 = null, fpod = null;
					BigDecimal polSeq;
					BigDecimal pot1Seq;
					String bookingDetailId = (transhipmentRequest.get(i)).getBookingDetailId();
					TranshipmentBooking oldobject = new TranshipmentBooking();
					if (bookingDetailId != null && !bookingDetailId.equalsIgnoreCase("")) {

						int count = 0;
						System.out.println(TranshipmentBookingQueryUtil.CHECK_ASSIGN_VOYAGE + "--bookingDetailId--" + bookingDetailId);
						List<Map<String, Object>> loadrows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.CHECK_ASSIGN_VOYAGE,
								new Object[] { bookingDetailId });
						for (Map ldrow : loadrows) {
							count = Integer.parseInt(String.valueOf(ldrow.get("countdata")));
						}

						transhipmentDetailId = (transhipmentRequest.get(i)).getBookingDetailId();
						String mloName = (transhipmentRequest.get(i)).getMlo();
						oldobject = edituserlog(bookingDetailId);
						oldobject.setInvoiceListPayer(new ArrayList());
						TranshipmentBooking newobject = (transhipmentRequest.get(i));
						newobject.setInvoiceListPayer(new ArrayList());
						boolean compare = BeanCompareUtility.isChanged(oldobject, newobject);
						System.out.println("compare" + compare);
						if (mloName != null && mloName != "" && compare) {

							String mlo = getMloId(mloName);
							String PolwithSeq = (transhipmentRequest.get(i)).getPol();
							String[] splitPol = PolwithSeq.split("-");
							pol = splitPol[1];
							polSeq = new BigDecimal(splitPol[0]);
							String pot1withSeq = (transhipmentRequest.get(i)).getPot1();
							String[] splitPot1 = pot1withSeq.split("-");
							pot1 = splitPot1[1];
							pot1Seq = new BigDecimal(splitPot1[0]);
							pot2 = (transhipmentRequest.get(i)).getPot2();
							pot3 = (transhipmentRequest.get(i)).getPot3();
							pot4 = (transhipmentRequest.get(i)).getPot4();
							fpod = (transhipmentRequest.get(i)).getFpod();
							transhipmentSelect = "1";
							if(!checkNullValue(oldobject.getPot2()).isEmpty() && checkNullValue(pot2).isEmpty()){
								pot2=oldobject.getPot2();								
							}
							if(!checkNullValue(oldobject.getPot3()).isEmpty() && checkNullValue(pot3).isEmpty()){
								pot3=oldobject.getPot3();								
							}
							if(!checkNullValue(oldobject.getPot4()).isEmpty() && checkNullValue(pot4).isEmpty()){
								pot3=oldobject.getPot4();								
							}
							if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty() && !checkNullValue(pot3).isEmpty()
									&& !checkNullValue(pot4).isEmpty()) {
								transhipmentSelect = "4";
							}

							else if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty() && !checkNullValue(pot3).isEmpty()) {
								transhipmentSelect = "3";
							} else if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty()) {
								transhipmentSelect = "2";
							}
							
							

							double m20 = (transhipmentRequest.get(i)).getM20();
							double m40 = (transhipmentRequest.get(i)).getM40();
							double m45 = (transhipmentRequest.get(i)).getM45();
							double d20 = (transhipmentRequest.get(i)).getD20();
							double d40 = (transhipmentRequest.get(i)).getD40();
							double d45 = (transhipmentRequest.get(i)).getD45();
							double r20 = (transhipmentRequest.get(i)).getR20();
							double r40 = (transhipmentRequest.get(i)).getR40();
							double oog20 = (transhipmentRequest.get(i)).getOog20();
							double oog40 = (transhipmentRequest.get(i)).getOog40();
							double ri20 = (transhipmentRequest.get(i)).getRi20();
							double ri40 = (transhipmentRequest.get(i)).getRi40();
							double mh40 = (transhipmentRequest.get(i)).getMh40();
							double dh40 = (transhipmentRequest.get(i)).getDh40();
							double rh40 = (transhipmentRequest.get(i)).getRh40();
							double di20 = (transhipmentRequest.get(i)).getDi20();
							double di40 = (transhipmentRequest.get(i)).getDi40();
							int di45 = (transhipmentRequest.get(i)).getDi45();
							double mi20 = (transhipmentRequest.get(i)).getMi20();
							double mi40 = (transhipmentRequest.get(i)).getMi40();
							
							int odo20 = (transhipmentRequest.get(i)).getOdo20();
							int odo40 = (transhipmentRequest.get(i)).getOdo40();
							int oogi20 = (transhipmentRequest.get(i)).getOogi20();
							int oogi40 = (transhipmentRequest.get(i)).getOogi40();
							double totTues = (transhipmentRequest.get(i)).getTotTues();
							double weight = (transhipmentRequest.get(i)).getWeight();
							System.out.println("weight" + weight);
							double oogsl = (transhipmentRequest.get(i)).getOogsl();
							String remarks = (transhipmentRequest.get(i)).getRemarks();
							String wo = (transhipmentRequest.get(i)).getWo();
							String woNum = String.valueOf(wo);

							String stack = (transhipmentRequest.get(i).getStackCode());
							String inCharge = (transhipmentRequest.get(i).getImCharge());
							String invoiceToShort = (transhipmentRequest.get(i).getInvoiceToShort());
							String invoiceTo = getpayerToCode(invoiceToShort);

							String shipment = (transhipmentRequest.get(i).getShipment());
							String shipper;
							if ("MARSALINER".equals(slotname))
								shipper = mlo;
							else
								shipper = slot;

							int Flag01 = 1;
							int Flag12 = 0;
							int Flag23 = 0;
							int Flag34 = 0;
							int Flag4F = 0;

							if (transhipmentSelect.equals("1")) {
								Flag23 = 6;
								Flag34 = 6;
								Flag4F = 6;
							} else if (transhipmentSelect.equals("2")) {
								Flag34 = 6;
								Flag4F = 6;
							} else if (transhipmentSelect.equals("3")) {
								Flag4F = 6;
							}
							double flexi20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getFlexi20()));
							double flexi40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getFlexi40()));
							double im5120 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getIm5120()));
							double im5140 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getIm5140()));
							String special = checkNullValue((transhipmentRequest.get(i)).getSpecial());
							String billingTerms = checkNullValue((transhipmentRequest.get(i)).getBillingTerms());
							String slotactname = checkNullValue((transhipmentRequest.get(i)).getSlotActName());
System.out.println(checkNullValue(transhipmentRequest.get(i).getTranshipmentDetailId()));
							totTues = 1 * (m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + im5120) + 2
									* (m40 + m45 + d40 + d45 + oog40 + r40 + ri40 + flexi40 + im5140);
/*							 "UPDATE BOOKING_REQUEST_DETAIL set fpod=?,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,"
								+ "R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?, OOGI20=?,OOGI40=?,TOTAL_TUES = ? "
								+ ",WEIGHT = ?,OOG_SLOT_LOSS=?,WO_NO=?,IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,FLEXI_20=?,FLEXI_40=?,IM51_20=?,"
								+ "IM51_40=?,SPECIAL=?,BILLING_TERMS = ? ,MODIFIED_BY=?,MODIFIED_DATE=now(),status='P',stack=?,subslot=SIMCOMPANYCODE(?)  where  BOOKING_REQUEST_DETAIL.BOOK_DTL_ID "
								+ "in(select BOOKING_REQUEST_DETAIL.BOOK_DTL_ID " + " from  BOOKING_REQUEST_DETAIL " + " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on  "
								+ " BOOKING_REQUEST_DETAIL.BOOK_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID  where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?)";*/
							if (count == 0) {
								List<Map<String, Object>> checkPOl = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.CHECKING_POL,
										new Object[] { bookingDetailId });
								Object[] paramsDtl = new Object[] { mlo, pol, pot1, pot2, pot3, pot4, fpod, slot, m20, m40, m45, d20, d40, d45, r20,
										r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, totTues, weight, oogsl, remarks,
										(woNum), stack, inCharge, invoiceTo, shipment, shipper, polSeq, pot1Seq, Flag01, Flag12, Flag23, Flag34,
										Flag4F, flexi20, flexi40, im5120, im5140, special,billingTerms, userId, transhipmentSelect, null, slotactname,
										bookingDetailId };
								int rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_TRANSHIPMENT_BOOKING_DETAIL, paramsDtl);

								Object[] paramsBookDtl = new Object[] { fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40,
										dh40, rh40, di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40,totTues, weight, oogsl, (woNum), inCharge, invoiceTo, shipment, shipper,
										flexi20, flexi40, im5120, im5140, special,billingTerms, userId, stack, slotactname, bookingDetailId };
								int bookrowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_BOOKING_DETAIL, paramsBookDtl);
								
								int flag23 = 0, flag34 = 0, flag4f = 0;
								String TranShipmentselect="";
								String port_iso_code = "",currport_iso_code="";
								String refpod = "";
								for (Map ldrow : checkPOl) {
									refpod = String.valueOf(ldrow.get("fpod"));
									port_iso_code = String.valueOf(ldrow.get("port_iso_code"));
									flag23 = Integer.parseInt(String.valueOf(ldrow.get("Flag23")));
									flag34 = Integer.parseInt(String.valueOf(ldrow.get("Flag34")));
									flag4f = Integer.parseInt(String.valueOf(ldrow.get("Flag4F")));
									TranShipmentselect=checkNullValue(String.valueOf(ldrow.get("Flag4F"))).trim();
								}
								
								if (!refpod.equals(fpod)) {
									
									List<Map<String, Object>> checkPOlIso = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.PORT_ISO_CODE,
											new Object[] { fpod });
									for (Map ldrow : checkPOlIso) {
										currport_iso_code = String.valueOf(ldrow.get("port_iso_code"));

									}
									
									if (port_iso_code.equals(currport_iso_code) || ((refpod.equals("MYPKG") && fpod.equals("MYPKL")) || (fpod.equals("MYPKG") && refpod.equals("MYPKL")))) {
										int loadRowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_LOADING_SUMMARY, new Object[] {
												pot2, pot3, pot4, fpod, userId,
												checkNullValue(remarks),
												bookingDetailId });
										
										int slotrow = jdbcTemplate.update(TransLoadingQueryUtil.SLOT_CHANGE, new Object[] { checkNullValue(fpod),
												checkNullValue(transhipmentRequestHeader.getVoyageNo()), checkNullValue(pol), checkNullValue(pol),
												checkNullValue(pot1), refpod, mlo });
										
										 slotrow = jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET DISTINATION_PORT='"
													+ fpod
													+ "',MODIFIED_BY='"
													+ userId
													+ "',"
													+ "MODIFIED_DATE=now(),pot2=?,pot3=? WHERE AGENT_VOYAGE_NUMBER=null_or_empty(fetch_trans_exvoyage(?),?) and ORIGIN_PORT=?  and  MLO=? and   (POT1=?  or POT1=? or POT1=?)"
													+ " and DISTINATION_PORT=?  and book_dtl_id is null", new Object[]{pot2,pot3,checkNullValue(transhipmentRequest.get(i).getTranshipmentDetailId()),transhipmentRequestHeader.getVoyageNo(),pol,mlo,
															pot1,pot2,pot3,refpod});

										
										 
									}

								}else{
									 jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET DISTINATION_PORT='"
												+ fpod
												+ "',MODIFIED_BY='"
												+ userId
												+ "',"
												+ "MODIFIED_DATE=now(),pot2=?,pot3=? WHERE AGENT_VOYAGE_NUMBER=null_or_empty(fetch_trans_exvoyage(?),?) and ORIGIN_PORT=?  and  MLO=? and   (POT1=?  or POT1=? or POT1=?)"
												+ " and DISTINATION_PORT=?  and book_dtl_id is null", new Object[]{pot2,pot3,checkNullValue(transhipmentRequest.get(i).getTranshipmentDetailId()),transhipmentRequestHeader.getVoyageNo(),pol,mlo,
														pot1,pot2,pot3,refpod});
								}
								
								

							} else {
								String refpod = "";
								String port_iso_code = "";
								String currport_iso_code = "";

								int flag23 = 0, flag34 = 0, flag4f = 0;
								String TranShipmentselect="";
								List<Map<String, Object>> checkPOl = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.CHECKING_POL,
										new Object[] { bookingDetailId });
								for (Map ldrow : checkPOl) {
									refpod = String.valueOf(ldrow.get("fpod"));
									port_iso_code = String.valueOf(ldrow.get("port_iso_code"));
									flag23 = Integer.parseInt(String.valueOf(ldrow.get("Flag23")));
									flag34 = Integer.parseInt(String.valueOf(ldrow.get("Flag34")));
									flag4f = Integer.parseInt(String.valueOf(ldrow.get("Flag4F")));
									TranShipmentselect=checkNullValue(String.valueOf(ldrow.get("Flag4F"))).trim();
								}
								if (flag23 != 6) {
									Flag23 = flag23;
								}
								if (flag34 != 6) {
									Flag34 = flag34;
								}
								if (flag4f != 6) {
									Flag4F = flag4f;
								}
								if(!TranShipmentselect.equals(transhipmentSelect)){
									
									if(transhipmentSelect.equals("3")  &&  flag34== 6){
										Flag34=0;
									}
									if(transhipmentSelect.equals("2") &&  Flag23== 6){
										Flag23=0;
									}
									if(transhipmentSelect.equals("4") &&  Flag4F== 6){
										Flag4F=0;
									}
									
								}
								if (!refpod.equals(fpod)) {
									
									
									
									List<Map<String, Object>> checkPOlIso = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.PORT_ISO_CODE,
											new Object[] { fpod });
									for (Map ldrow : checkPOlIso) {
										currport_iso_code = String.valueOf(ldrow.get("port_iso_code"));

									}

									if (port_iso_code.equals(currport_iso_code)  || ((refpod.equals("MYPKG") && fpod.equals("MYPKL")) || (fpod.equals("MYPKG") && refpod.equals("MYPKL")))) {
										
										int  invoicedtl = jdbcTemplate.queryForObject(TranshipmentBookingQueryUtil.CHECK_INVOICE_EXISTS,
													new Object[]{ bookingDetailId }, Integer.class);
										int rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_TRANSHIPMENT_BOOKING_EXISTING,
												new Object[] { pot2, pot3, pot4, fpod, userId, transhipmentSelect,
														remarks + "Transhipment changed Port rotation  from " + refpod + " to" + fpod, Flag23,
														Flag34, Flag4F, bookingDetailId });
										if(invoicedtl==0){
											
										
										 
									
										int loadRowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_LOADING_SUMMARY, new Object[] {
												pot2, pot3, pot4, fpod, userId,
												checkNullValue(remarks) + "Transhipment changed Port rotation  from " + refpod + " to" + fpod,
												bookingDetailId });

										int loadRowDtls = jdbcTemplate
												.update(TranshipmentBookingQueryUtil.UPDATE_LOADING_SUMMARY_APPROVE,
														new Object[] {
																pot2,
																pot3,
																pot4,
																fpod,
																userId,
																checkNullValue(remarks) + "Transhipment changed Port rotation  from " + refpod
																		+ " to" + fpod, bookingDetailId });

										jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_BILL_OF_LOADING,
												new Object[] { fpod, bookingDetailId });

										int bookRowDtls = jdbcTemplate.update(TranshipmentBookingQueryUtil.FIRST_LEG_BOOKING, new Object[] { fpod,
												checkNullValue(remarks) + "Transhipment changed Port rotation  from " + refpod + " to" + fpod,
												bookingDetailId });

										int slotrow = jdbcTemplate.update(TransLoadingQueryUtil.SLOT_CHANGE, new Object[] { checkNullValue(fpod),
												checkNullValue(transhipmentRequestHeader.getVoyageNo()), checkNullValue(pol), checkNullValue(pol),
												checkNullValue(pot1), refpod, mlo });
										
										}
										
										int slotrow = jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET DISTINATION_PORT='"
													+ fpod
													+ "',MODIFIED_BY='"
													+ userId
													+ "',"
													+ "MODIFIED_DATE=now(),pot2=?,pot3=? WHERE AGENT_VOYAGE_NUMBER=null_or_empty(fetch_trans_exvoyage(?),?) and ORIGIN_PORT=?  and  MLO=? and   (POT1=?  or POT1=? or POT1=?)"
													+ " and DISTINATION_PORT=?  and book_dtl_id is null", new Object[]{pot2,pot3,checkNullValue(transhipmentRequest.get(i).getTranshipmentDetailId()),transhipmentRequestHeader.getVoyageNo(),pol,mlo,
															pot1,pot2,pot3,refpod});

									} else {
										alertMsg = alertMsg + "<li>" + refpod + " and " + fpod
												+ " Port iso code  different system not allow to update</li>";
										result.setMessage(alertMsg);
										result.setSuccess(false);
									}

								} else {
									int rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_TRANSHIPMENT_BOOKING_EXISTING, new Object[] {
											pot2, pot3, pot4, fpod, userId, transhipmentSelect, remarks, Flag23, Flag34, Flag4F, bookingDetailId });

									int loadRowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_LOADING_SUMMARY, new Object[] { pot2,
											pot3, pot4, fpod, userId, remarks, bookingDetailId });
									
										   jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET   POT2=? , POT3=?, DISTINATION_PORT='"
													+ fpod
													+ "',MODIFIED_BY='"
													+ userId
													+ "',"
													+ "MODIFIED_DATE=now()  WHERE AGENT_VOYAGE_NUMBER=null_or_empty(fetch_trans_exvoyage(?),?) and ORIGIN_PORT=?  and  MLO=? and   (POT1=?  or POT1=? or POT1=?)"
													+ " and DISTINATION_PORT=?  and book_dtl_id is null", new Object[]{pot2,pot3,checkNullValue(transhipmentRequest.get(i).getTranshipmentDetailId()),transhipmentRequestHeader.getVoyageNo(),pol,mlo,
															pot1,pot2,pot3,fpod});
									

									sb.append(mloName);
									sb.append(",");

								}

							}

							UserLog userLog = userlogDao.userLogForUpdate(oldobject, (transhipmentRequest.get(i)), bookingDetailId, userId);
							auditLogDao.auditLogForUpdate(oldobject, (transhipmentRequest.get(i)), userLog, bookingDetailId);
						}

					}
				}

			}
			if (!sb.toString().isEmpty()) {
				alertMsg = alertMsg + "<li> Loading already approved for customer's " + sb.toString()
						+ " . Updated only FPOD,POT2,POT3 and POT4</li>";

				result.setMessage(alertMsg);
				result.setSuccess(false);
			}
			if (alertMsg.isEmpty()) {
				alertMsg = "Updated Successfully";
				result.setMessage(alertMsg);
				result.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception " + e);
			alertMsg = "Unable Save Booking.Please Try again";
			result.setMessage(alertMsg);
			result.setSuccess(false);
		}
		return result;
	}

	@Override
	public TranshipmentBookingResultBean insertTranshipmentBooking(TranshipmentBookingDTO transhipmentRequestData) {

		TranshipmentBookingResultBean result = new TranshipmentBookingResultBean();
		String alertMsg = "Data Saved Successfully";
		result.setMessage(alertMsg);
		result.setSuccess(true);
		DateFormat formatter;
		String transhipmentDetailId = "";
		String transhipmentSelect = "";
		String totalTransactions = null;
		String comboFlags;
		int FLAG01 = 0;
		int FLAG12 = 0;
		int FLAG23 = 0;
		int FLAG34 = 0;
		int FLAG4F = 0;

		formatter = new SimpleDateFormat("dd/MM/yyyy");
		TranshipmentBookingHeader transhipmentRequestHeader = transhipmentRequestData.getTranshipmentRequestHeader();
		List<TranshipmentBooking> transhipmentRequest = transhipmentRequestData.getTranshipmentBooking();
		try {
			String transhipmentRequestNo = transhipmentRequestHeader.getBookingRequestNo();
			String bookingDate = transhipmentRequestHeader.getBookReqDt();
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp bookingRequestDate = new Timestamp(date.getTime());
			String vesselId = transhipmentRequestHeader.getVesselId();
			String voyageNo = transhipmentRequestHeader.getVoyageNo();
			String serviceId = transhipmentRequestHeader.getSectorId();
			// String sectorCode = getservicecode(serviceId);
			String slot = checkNullValue(transhipmentRequestHeader.getSlot()).isEmpty() ? "BA1000" : transhipmentRequestHeader.getSlot();
			String slotname = transhipmentRequestHeader.getSlotActName();
			transhipmentSelect = transhipmentRequestHeader.getTranshipmentSelect();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("transhipmentSelect" + transhipmentSelect);

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Timestamp timeStampDate = new Timestamp(new Date().getTime());
			int rowCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.checkAvailVoyageforTrans, new Object[] { vesselId, voyageNo, slot },
					Integer.class);
			if (rowCount > 0) {
				transhipmentRequestNo = jdbcTemplate.queryForObject(TranshipmentBookingQueryUtil.getTRansReqId, new Object[] { vesselId, voyageNo,
						slot }, String.class);

			} else {
				transhipmentRequestNo = generateTranshipmentBookingNo();
				jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, new Object[] { transhipmentRequestNo,
						timeStampDate, vesselId, voyageNo, serviceId, slot, "TRANSBOOKING", transhipmentSelect, "A", userId });
			}

			for (int i = 0; i < transhipmentRequest.size(); i++) {

				String pol, pot1 = "", pot2 = "", pot3 = null, pot4 = null, fpod = null, bpod = "";
				int polSeq = 0;
				int pot1Seq = 0;
				String bookingDetailId = (transhipmentRequest.get(i)).getBookingDetailId();

				if (checkNullValue(bookingDetailId).isEmpty()) {
					transhipmentDetailId = (transhipmentRequest.get(i)).getBookingDetailId();
					String mloName = (transhipmentRequest.get(i)).getMlo();
					if (!checkNullValue(mloName).isEmpty()) {
						fpod = (transhipmentRequest.get(i)).getFpod();
						String mlo = getMloId(mloName);
						pol = (transhipmentRequest.get(i)).getPol();
						String PolwithSeq = (transhipmentRequest.get(i)).getPot1();
						String[] splitPol = PolwithSeq.split("-");
						System.out.println("PolwithSeq" + checkNullValue(PolwithSeq).trim().indexOf("-"));
						pot2 = (transhipmentRequest.get(i)).getPot2();
						pot3 = (transhipmentRequest.get(i)).getPot3();
						pot4 = (transhipmentRequest.get(i)).getPot4();
						if (checkNullValue(PolwithSeq).trim().indexOf("-") != -1) {
							pot1 = splitPol[1];

						}

						String sepot2 = (transhipmentRequest.get(i)).getPot2();
						if (!checkNullValue(sepot2).isEmpty()) {
							String Pot2withSeq = (transhipmentRequest.get(i)).getPot2();
							System.out.println("Pot2withSeq" + checkNullValue(Pot2withSeq).trim().indexOf("-"));
							String[] splitPot2 = Pot2withSeq.split("-");
							if (checkNullValue(Pot2withSeq).trim().indexOf("-") != -1) {
								pot2 = splitPot2[1];
								bpod = splitPot2[1];
							}
							pot1Seq = Integer.parseInt(String.valueOf(splitPot2[0])); // new
																						// BigDecimal(splitPot2[0]);
						}
						if (!checkNullValue(pot2).isEmpty()) {
							fpod = (transhipmentRequest.get(i)).getFpod();
						}
						polSeq = Integer.parseInt(String.valueOf(splitPol[0]));
						String pot1withSeq = (transhipmentRequest.get(i)).getFpod();
						String[] splitPot1 = pot1withSeq.split("-");
						System.out.println("pot1withSeq" + checkNullValue(pot1withSeq).trim().indexOf("-"));

						if (checkNullValue(pot1withSeq).trim().indexOf("-") != -1) {
							fpod = splitPot1[1];
							bpod = splitPot1[1];

							pot1Seq = Integer.parseInt(String.valueOf(splitPot1[0])); // new
																						// BigDecimal(splitPot1[0]);
						}
						if (checkNullValue(pot2).isEmpty()) {
							bpod = fpod;
						}
						transhipmentSelect = "1";
						if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty() && !checkNullValue(pot3).isEmpty()
								&& !checkNullValue(pot4).isEmpty()) {
							transhipmentSelect = "4";
						}

						else if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty() && !checkNullValue(pot3).isEmpty()) {
							transhipmentSelect = "3";
						} else if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty()) {
							transhipmentSelect = "2";
						}

						double m20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getM20()));
						double m40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getM40()));
						double m45 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getM45()));
						double d20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getD20()));
						double d40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getD40()));
						double d45 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getD45()));
						double r20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getR20()));
						double r40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getR40()));
						double oog20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOog20()));
						double oog40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOog40()));
						double ri20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getRi20()));
						double ri40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getRi40()));
						double mh40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getMh40()));
						double dh40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getDh40()));
						double rh40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getRh40()));
						double di20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getDi20()));
						double di40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getDi40()));
						double mi20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getMi20()));
						double mi40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getMi40()));

						double totTues = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getTotTues()));
						double weight = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getWeight()));
						System.out.println("weight" + weight);
						double oogsl = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOogsl()));
						String remarks = (transhipmentRequest.get(i)).getRemarks();
						double wo = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getWo()));
						String woNum = String.valueOf(wo);

						String stack = (transhipmentRequest.get(i).getStackCode());
						String inCharge = (transhipmentRequest.get(i).getImCharge());
						String invoiceToShort = (transhipmentRequest.get(i).getInvoiceToShort());
						String invoiceTo = getpayerToCode(invoiceToShort);

						String shipment = (transhipmentRequest.get(i).getShipment());
						String shipper;
						if ("MARSALINER".equals(slotname))
							shipper = mlo;
						else
							shipper = slot;

						int Flag01 = 1;
						int Flag12 = 1;
						int Flag23 = 0;
						int Flag34 = 0;
						int Flag4F = 0;

						if (transhipmentSelect.equals("1")) {
							Flag23 = 2;
							Flag34 = 2;
							Flag4F = 2;
						} else if (transhipmentSelect.equals("2")) {
							Flag34 = 2;
							Flag4F = 2;
						} else if (transhipmentSelect.equals("3")) {
							Flag4F = 2;
						}
						double flexi20 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getFlexi20()));
						double flexi40 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getFlexi40()));
						double im5120 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getIm5120()));
						double im5140 = checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getIm5140()));
						String special = (transhipmentRequest.get(i)).getSpecial();
						String billingTerms = (transhipmentRequest.get(i)).getBillingTerms();
						String exvoyage = (transhipmentRequest.get(i)).getExvoyage();
						String quotNo = (transhipmentRequest.get(i).getQuotationNo());

						transhipmentDetailId = generateTranshipmentDetailId();
						String transDetailId = generateTransBookingDetailNo();

						int countexvoyage = 0;

						List<Map<String, Object>> exrows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.INSERT_EXVOYAGE,
								new Object[] { checkNullValue(exvoyage).trim() });

						for (Map exvrow : exrows) {
							countexvoyage = Integer.parseInt(checkNullValue(String.valueOf(exvrow.get("countexvoyage"))));
						}
						if (checkNullValue(exvoyage).isEmpty()) {
							countexvoyage = 1;
						}
						if (polSeq == 0 || pot1Seq == 0) {
							alertMsg = "Seq should not be zero";
							result.setMessage(alertMsg);
							result.setSuccess(false);
							return result;
						}
						String subslot = checkNullValue((transhipmentRequest.get(i)).getSubSlot()).isEmpty() ? "BA1000"
								: getslotId((transhipmentRequest.get(i)).getSubSlot());

						if (countexvoyage > 0) {
							Object[] paramsDtl = new Object[] { transDetailId, transhipmentDetailId, transhipmentRequestNo, mlo, pol, polSeq, pot1,
									pot2, pot3, pot4, fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20,
									di40, checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getDi45())), mi20, mi40,
									checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOdo20())),
									checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOdo40())),
									checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOogi20())),
									checkNulldoubleValue(String.valueOf((transhipmentRequest.get(i)).getOogi40())),
									flexi20, flexi40, totTues, weight, oogsl, remarks, woNum, im5120, im5140, stack, inCharge,
									invoiceTo, shipment, "P", shipper, Integer.parseInt(transhipmentSelect) + 1, 1, "I", pot1Seq, "nosplit", userId,
									1, Flag12, Flag23, Flag34, Flag4F, slot, null, special,billingTerms, transhipmentSelect, exvoyage, subslot,quotNo };
							int rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, paramsDtl);
							String norbookingDetailId = generatenorBookingDetailNo(pol, pot2);
							String bookingRequestNo = "";
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { vesselId,
									voyageNo });

							for (Map vrow : rows) {
								bookingRequestNo = checkNullValue(String.valueOf(vrow.get("BOOK_REQ_ID")));
							}

							if (bookingRequestNo.isEmpty()) {
								bookingRequestNo = generateBookingRequestNo();

								jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_HEADER, new Object[] { bookingRequestNo, vesselId, voyageNo,
										serviceId, null, "A", userId });

							}

							Object[] paramssDtl = new Object[] { norbookingDetailId, transhipmentDetailId, bookingRequestNo, mlo, pot1, bpod, slot,
									m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40,
									totTues, weight, oogsl, checkNullValue(remarks) + " Ex-voyage : " + checkNullValue(exvoyage), woNum, stack,
									inCharge, invoiceTo, shipment, "P", shipper, userId, polSeq, pot1Seq, exvoyage, flexi20, flexi40, im5120, im5140,
									special,billingTerms, fpod, subslot };
							int rowDtlDir = jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_DETAIL, paramssDtl);

							jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BOOKING_DEATILS, new Object[] { 2, norbookingDetailId });

							result.setMessage(alertMsg);
							result.setSuccess(true);
						} else {
							result.setMessage(exvoyage + " EX Voyage not present in system!");
							result.setSuccess(false);
							return result;
						}
						(transhipmentRequest.get(i)).setBookingDetailId(transDetailId);
					}
				} else {
					updateSecondTranshipmentBooking(transhipmentRequest.get(i));
				}

			}
			result.setListTranshipmentBookingBean(transhipmentRequest);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception " + e);
			alertMsg = "Unable Save Booking.Please Try again";
			result.setMessage(alertMsg);
			result.setSuccess(false);
			result.setListTranshipmentBookingBean(transhipmentRequest);
		}
		return result;
	}

	public String getslotId(String slotShortName) {

		String slotId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SlOT_CODE, new Object[] { slotShortName });
			slotId = (String) bookingReq.get("mlo_CODE");

		} catch (EmptyResultDataAccessException sqle) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in slotId", sqle);

		}

		return slotId;

	}

	public TranshipmentBookingResultBean updateSecondTranshipmentBooking(TranshipmentBooking transhipmentRequest) {

		TranshipmentBookingResultBean result = new TranshipmentBookingResultBean();
		String alertMsg = "Data Updated Successfully";
		result.setMessage(alertMsg);
		result.setSuccess(true);
		DateFormat formatter;
		String transhipmentDetailId = "";
		String transhipmentSelect = "";
		String totalTransactions = null;
		String comboFlags;
		int FLAG01 = 0;
		int FLAG12 = 0;
		int FLAG23 = 0;
		int FLAG34 = 0;
		int FLAG4F = 0;

		formatter = new SimpleDateFormat("dd/MM/yyyy");

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String pol, pot1 = "", pot2 = "", pot3 = null, pot4 = null, fpod = null, bpod = "";
			int polSeq = 0;
			int pot1Seq = 0;
			String bookingDetailId = transhipmentRequest.getBookingDetailId();

			transhipmentDetailId = transhipmentRequest.getBookingDetailId();
			String mloName = transhipmentRequest.getMlo();
			if (!checkNullValue(mloName).isEmpty()) {
				fpod = transhipmentRequest.getFpod();
				String mlo = getMloId(mloName);
				pol = transhipmentRequest.getPol();
				String PolwithSeq = transhipmentRequest.getPot1();
				String[] splitPol = PolwithSeq.split("-");
				System.out.println("PolwithSeq" + checkNullValue(PolwithSeq).trim().indexOf("-"));
				pot2 = transhipmentRequest.getPot2();
				pot3 = transhipmentRequest.getPot3();
				pot4 = transhipmentRequest.getPot4();
				if (checkNullValue(PolwithSeq).trim().indexOf("-") != -1) {
					pot1 = splitPol[1];

				}

				String sepot2 = transhipmentRequest.getPot2();
				if (!checkNullValue(sepot2).isEmpty()) {
					String Pot2withSeq = (transhipmentRequest).getPot2();
					System.out.println("Pot2withSeq" + checkNullValue(Pot2withSeq).trim().indexOf("-"));
					String[] splitPot2 = Pot2withSeq.split("-");
					if (checkNullValue(Pot2withSeq).trim().indexOf("-") != -1) {
						pot2 = splitPot2[1];
						bpod = splitPot2[1];
					}
					pot1Seq = Integer.parseInt(String.valueOf(splitPot2[0])); // new
																				// BigDecimal(splitPot2[0]);
				}
				if (!checkNullValue(pot2).isEmpty()) {
					fpod = transhipmentRequest.getFpod();
				}
				polSeq = Integer.parseInt(String.valueOf(splitPol[0]));
				String pot1withSeq = transhipmentRequest.getFpod();
				String[] splitPot1 = pot1withSeq.split("-");
				System.out.println("pot1withSeq" + checkNullValue(pot1withSeq).trim().indexOf("-"));

				if (checkNullValue(pot1withSeq).trim().indexOf("-") != -1) {
					fpod = splitPot1[1];
					bpod = splitPot1[1];

					pot1Seq = Integer.parseInt(String.valueOf(splitPot1[0])); // new
																				// BigDecimal(splitPot1[0]);
				}
				if (checkNullValue(pot2).isEmpty()) {
					bpod = fpod;
				}
				transhipmentSelect = "1";
				if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty() && !checkNullValue(pot3).isEmpty()
						&& !checkNullValue(pot4).isEmpty()) {
					transhipmentSelect = "4";
				}

				else if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty() && !checkNullValue(pot3).isEmpty()) {
					transhipmentSelect = "3";
				} else if (!checkNullValue(pot1).isEmpty() && !checkNullValue(pot2).isEmpty()) {
					transhipmentSelect = "2";
				}

				double m20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getM20()));
				double m40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getM40()));
				double m45 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getM45()));
				double d20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getD20()));
				double d40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getD40()));
				double d45 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getD45()));
				double r20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getR20()));
				double r40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getR40()));
				double oog20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getOog20()));
				double oog40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getOog40()));
				double ri20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getRi20()));
				double ri40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getRi40()));
				double mh40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getMh40()));
				double dh40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getDh40()));
				double rh40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getRh40()));
				double di20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getDi20()));
				double di40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getDi40()));
				double mi20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getMi20()));
				double mi40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getMi40()));

				double totTues = checkNulldoubleValue(String.valueOf(transhipmentRequest.getTotTues()));
				double weight = checkNulldoubleValue(String.valueOf(transhipmentRequest.getWeight()));
				System.out.println("weight" + weight);
				double oogsl = checkNulldoubleValue(String.valueOf(transhipmentRequest.getOogsl()));
				String remarks = transhipmentRequest.getRemarks();
				double wo = checkNulldoubleValue(String.valueOf(transhipmentRequest.getWo()));
				String woNum = String.valueOf(wo);

				String stack = (transhipmentRequest.getStackCode());
				String inCharge = (transhipmentRequest.getImCharge());
				String invoiceToShort = (transhipmentRequest.getInvoiceToShort());
				String invoiceTo = getpayerToCode(invoiceToShort);

				String shipment = (transhipmentRequest.getShipment());
				String shipper;

				int Flag01 = 1;
				int Flag12 = 1;
				int Flag23 = 0;
				int Flag34 = 0;
				int Flag4F = 0;

				if (transhipmentSelect.equals("1")) {
					Flag23 = 2;
					Flag34 = 2;
					Flag4F = 2;
				} else if (transhipmentSelect.equals("2")) {
					Flag34 = 2;
					Flag4F = 2;
				} else if (transhipmentSelect.equals("3")) {
					Flag4F = 2;
				}
				double flexi20 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getFlexi20()));
				double flexi40 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getFlexi40()));
				double im5120 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getIm5120()));
				double im5140 = checkNulldoubleValue(String.valueOf(transhipmentRequest.getIm5140()));
				String special = transhipmentRequest.getSpecial();
				String billingTerms = transhipmentRequest.getBillingTerms();
				
				String exvoyage = transhipmentRequest.getExvoyage();

				transhipmentDetailId = generateTranshipmentDetailId();
				String transDetailId = generateTransBookingDetailNo();

				int countexvoyage = 0;

				List<Map<String, Object>> exrows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.INSERT_EXVOYAGE,
						new Object[] { checkNullValue(exvoyage).trim() });

				for (Map exvrow : exrows) {
					countexvoyage = Integer.parseInt(checkNullValue(String.valueOf(exvrow.get("countexvoyage"))));
				}
				if (checkNullValue(exvoyage).isEmpty()) {
					countexvoyage = 1;
				}
				if (polSeq == 0 || pot1Seq == 0) {
					alertMsg = "Seq should not be zero";
					result.setMessage(alertMsg);
					result.setSuccess(false);
					return result;
				}

				shipper = mlo;

				if (countexvoyage > 0) {

					Object[] paramsDtl = new Object[] { mlo, pol, pot1, pot2, pot3, pot4, fpod, "BA0001", m20, m40, m45, d20, d40, d45, r20, r40,
							oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, totTues, weight, oogsl, remarks, woNum, stack,
							inCharge, invoiceTo, shipment, shipper, polSeq, pot1Seq, Flag01, Flag12, Flag23, Flag34, Flag4F, flexi20, flexi40,
							im5120, im5140, special,billingTerms, userId, transhipmentSelect, exvoyage, bookingDetailId };
					int rowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_TRANSHIPMENT_BOOKING_DETAIL, paramsDtl);

					Object[] paramsBookDtl = new Object[] { mlo, pot1, bpod, fpod, polSeq, pot1Seq, exvoyage, m20, m40, m45, d20, d40, d45, r20, r40,
							oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, totTues, weight, oogsl, woNum, inCharge, invoiceTo,
							shipment, shipper, flexi20, flexi40, im5120, im5140,
							checkNullValue(remarks) + " Ex-voyage : " + checkNullValue(exvoyage), special, userId, bookingDetailId };
					int bookrowDtl = jdbcTemplate.update(TranshipmentBookingQueryUtil.UPDATE_SECOND_BOOKING_DETAIL, paramsBookDtl);

					System.out.println(bookrowDtl + "--" + TranshipmentBookingQueryUtil.UPDATE_SECOND_BOOKING_DETAIL);

					result.setMessage(alertMsg);
					result.setSuccess(true);
				} else {
					result.setMessage(exvoyage + " EX Voyage not present in system!");
					result.setSuccess(false);
					return result;
				}
				transhipmentRequest.setBookingDetailId(transDetailId);
			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception " + e);
			alertMsg = "Unable Save Booking.Please Try again";
			result.setMessage(alertMsg);
			result.setSuccess(false);

		}
		return result;
	}

	public String generatenorBookingDetailNo(String pol,String pod) {

		String bookingDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_BOOKING_DETAIL_ROWID,new Object[]{pol, pod});

			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingDetailId", sqle);
		}
		return bookingDetailNoValue;
	}

	public String generateTransBookingDetailNo() {

		String TransbookingDetailNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_DTL_ID);

			TransbookingDetailNoValue = (String) bookingReq.get("transhipmentDtlId");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in vesselCode", sqle);

		}
		return TransbookingDetailNoValue;
	}

	public boolean isEditTranshipmentBookingDetailExist(String transhipmentRequestNo) {
		boolean isAvailable = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String uppertranshipmentRequest = transhipmentRequestNo.toUpperCase();
		try {
			int rows = jdbcTemplate.queryForInt(TranshipmentBookingQueryUtil.IS_AVILABLE_BOOKING_DETAIL + "'" + uppertranshipmentRequest + "'");

			if (rows >= 1)
				isAvailable = true;
			else
				isAvailable = false;
		} catch (Exception e) {
			//LOGGER.error("Error in Checking availability of detailId in transhipmentBooking", e);
		}
		return isAvailable;

	}

	@Override
	public TranshipmentBookingResultBean getdirectport() {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		List<TranshipmentBookingHeader> directPortList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.GET_DIRECT_PORT);

			for (Map row : rows) {
				TranshipmentBookingHeader bean = new TranshipmentBookingHeader();
				// BigDecimal seq = (BigDecimal) row.get("port_sequence");
				String port = (String) row.get("from_port_id");
				// String portList1 = row.get("port_sequence") + "-" +
				// row.get("from_port_id");
				bean.setText(port);
				bean.setId(port);
				directPortList.add(bean);
			}

			resultBean.setDirectport(directPortList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public TranshipmentBookingResultBean getAllocationTeus(String slotId, String bookReqDt) throws Exception {

		TranshipmentBookingResultBean objBean = new TranshipmentBookingResultBean();
		TranshipmentBookingHeader objHeader = new TranshipmentBookingHeader();
		ArrayList slotList = new ArrayList();
		try {

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.GETALLOCATIONTEUS, new Object[] { slotId,
					bookReqDt, bookReqDt });
			for (Map row : rows1) {
				objHeader.setSlotallocteus((BigDecimal) row.get("slotallocteus"));
				objHeader.setSlotallocweight((BigDecimal) row.get("slotallocweight"));
				objHeader.setSlotallocpercentage((BigDecimal) row.get("slotallocpercentage"));
				objHeader.setSlotName((String) row.get("slotName"));
				slotList.add(objHeader);
			}

			objBean.setSlotList(slotList);

		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
		}
		return objBean;
	}

	@Override
	public List getPriorityLoading(String vesselId, String sectorId, String bookingReqDt) throws Exception {

		String serviceId = "";
		List<TranshipmentBookingHeader> priorityList = null;

		try {

			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(TranshipmentBookingQueryUtil.GETSERVICEID, new Object[] { sectorId, vesselId });

			for (Map row : rows) {
				serviceId = String.valueOf(row.get("SERVICE_ID"));
			}

			if (serviceId != "") {
				priorityList = jdbcTemplate.query(TranshipmentBookingQueryUtil.GETPRIORITYLOADING,
						new BeanPropertyRowMapper<>(TranshipmentBookingHeader.class), new Object[] { serviceId,
								bookingReqDt, bookingReqDt });
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return priorityList;
	}

	public String generateBookingRequestNo() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_BOOKING_REQUEST_ROWID);
			bookingRequestNoValue = (String) bookingReq.get("BookingRequestId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);
		}
		return bookingRequestNoValue;
	}

	@Override
	public List<BookingSummary> getBookingSummaryReport(String vessel, String voyage) {
		List<BookingSummary> lBookingSummary = new ArrayList<>();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String whereCond = "bh.voyage_no ='" + voyage + "' and bd.TRANSHIPMENT_DTL_ID is not null and bd.ex_voyage is not null ";
			System.out.println(TranshipmentSummaryQueryUtil.GETREPORT + whereCond + " order by bd.pol,bd.pod");
			lBookingSummary = jdbcTemplate.query(TranshipmentSummaryQueryUtil.GETREPORT + whereCond + " order by bd.pol,bd.pod", new Object[] {},
					new BeanPropertyRowMapper<>(BookingSummary.class));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}

	@Override
	public List<TranshipmentBookingHeader> searchList(String vessel, String voyage) {
		List<TranshipmentBookingHeader> lTranshipmentBooking = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String wherecondition = " where voyage_no='" + voyage + "' and vesselId='" + vessel + "'";
	 
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 if(!isagent){
			 lTranshipmentBooking = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_LIST(null)+ wherecondition,
						new BeanPropertyRowMapper<>(TranshipmentBookingHeader.class));
		 }else{
			 lTranshipmentBooking = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_BOOKING_LIST(portstr)+ wherecondition,
						new BeanPropertyRowMapper<>(TranshipmentBookingHeader.class));
		 }
		return lTranshipmentBooking;
	}

}