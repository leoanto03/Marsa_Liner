package com.feedertech.salesmktg.shiftBooking;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
/*import java.time.LocalDate;
import java.time.format.DateTimeFormatter;*/
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadQueryUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDAO;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;

@Repository
public class ShiftBookingDAOImpl implements ShiftBookingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ShiftBookingController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	@Autowired
	BookingRequestDAO bookingRequestDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public ShiftBookingResultBean doShift(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		ShiftBookingResultBean shiftBookingResultBean = new ShiftBookingResultBean();
		Connection connection = null;
		String message="";
		try {
			List<BookingRequest> bookReqDtlList = new ArrayList<>();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();
			connection.setAutoCommit(false);
			// List objList = (ArrayList) obj;
			// HashMap lhm1 = (HashMap) objList.get(0);
			// String bookReqIdFrm = lhm1.get("bookingReqId").toString();
			// String voyageTo = lhm1.get("voyageIdTo").toString();
			// String vesselTo = lhm1.get("vesselCodeTo").toString();
			// System.out.println("vessel: " + vesselTo);
			// String slotTo = lhm1.get("sectorTo").toString();
			// String polTo =
			// CommonExcelUtils.checkEmptyString(lhm1.get("polTo").toString().trim());
			// String podTo =
			// CommonExcelUtils.checkEmptyString(lhm1.get("podTo").toString().trim());
			// String fpodTo =
			// CommonExcelUtils.checkEmptyString(lhm1.get("fpodTo").toString().trim());

			String bookReqIdFrm = shiftBookingObj.getShiftBookingDetails().get(0).getBookingRequestNo();
			String voyageTo = shiftBookingObj.getVoyageIdTo();
			String vesselTo = shiftBookingObj.getVesselCodeTo();
			String polTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPolTo());
			String podTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPodTo());
			String fpodTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getFpodTo());

			String polFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPol());
			String podFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPod());
			String fpodFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getFpod());
			String exvoyage = CommonExcelUtils.checkEmptyString(shiftBookingObj.getExvoyage());

			System.out.println(fpodTo);
			int polSeqTo = 0;
			int podSeqTo = 0;
			int polSeqFrm = 0;
			int podSeqFrm = 0;
			String voyageSplit[] = getStringSplit1(voyageTo);
			vesselTo = voyageSplit[0];

			if (!("").equals(polTo)) {
				String pollist[] = getStringSplit1(polTo);
				polSeqTo = Integer.parseInt(pollist[1]);
				polTo = pollist[0];
			}

			if (!("").equals(podTo)) {
				String podlist[] = getStringSplit1(podTo);
				podSeqTo = Integer.parseInt(podlist[1]);
				podTo = podlist[0];
			}

			if (!("").equals(polFrm)) {
				String polFrmlist[] = getStringSplit1(polFrm);
				polSeqFrm = Integer.parseInt(polFrmlist[1]);
				polFrm = polFrmlist[0];
			}

			if (!("").equals(podFrm)) {
				String podFrmlist[] = getStringSplit1(podFrm);
				podSeqFrm = Integer.parseInt(podFrmlist[1]);
				podFrm = podFrmlist[0];
			}
			
			Integer vah_count = 0,vdh_count=0;
			List<Map<String, Object>> rowsss = jdbcTemplate.queryForList(BookingRequestQueryUtil.check_vessel_departure_exist(voyageTo, String.valueOf(polSeqTo),polTo ));
			for (Map row : rowsss) {
				vah_count = Integer.parseInt(String.valueOf(row.get("vah_count")));
				vdh_count = Integer.parseInt(String.valueOf(row.get("vdh_count")));
			}
			
			// Removing transhipment assigned bookings
			
			List<String> unshiftedBookings = new ArrayList<>();
			Iterator<ShiftBookingDetail> iterator = shiftBookingObj.getShiftBookingDetails().iterator();

			while (iterator.hasNext()) {
			    ShiftBookingDetail bookingDetail = iterator.next();
			    
			    Integer transDetailCount = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.GET_TRANS_DETAIL_COUNT, new Object[]{bookingDetail.getBookingDetailId()}, Integer.class);
			    
			    Integer transAssignedCount = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.GET_TRANS_ASSIGNED_COUNT, new Object[]{bookingDetail.getBookingDetailId()}, Integer.class);

			    if (transDetailCount > 0 && transAssignedCount > 0 && podTo.equals(fpodTo)) {
			        unshiftedBookings.add(bookingDetail.getBookingDetailId());
			        iterator.remove();
			    }
			}
			
			if(shiftBookingObj.getShiftBookingDetails().size() == 0) {
				shiftBookingResultBean.setSuccess(false);
				message = String.join(", ", unshiftedBookings) + " Not Shifted. Because assigned to other Bookings!";
				throw new CustomException(message);
			}
			
			if(vah_count == 0 && vdh_count == 0 ) {

			String bookReqIdTo = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.getReqId, new Object[] { vesselTo, voyageTo });
			for (Map row : rows) {
				bookReqIdTo = String.valueOf(row.get("BOOK_REQ_ID"));
			}
			Map sectorMap = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_SECTOR_ID, voyageTo);
			String sectorCode = (String) sectorMap.get("sector_id");
			// List<String> duplicateBookReqLsit =
			// checkDuplicateBookReq(bookReqIdTo, objList, polTo, podTo,
			// polSeqTo, podSeqTo);
			// if (duplicateBookReqLsit.size() == 0) {
			if (!StringUtils.isEmpty(bookReqIdTo)) {
				System.out.println("Book request hdr Exists=" + bookReqIdTo);
				BookingRequestHeader bookingReqHdr = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.bookingDetails, new Object[] { bookReqIdFrm },
						new BeanPropertyRowMapper<>(BookingRequestHeader.class));

				List<BookingRequest> bookingReqDtlList = bookingRequestDAO.editBookingRequest(bookReqIdTo, false, null,0).getBookingRequest();
				String remarks = "";

				for (int i = 0; i < shiftBookingObj.getShiftBookingDetails().size(); i++) {
					ShiftBookingDetail shiftBookingDtl = shiftBookingObj.getShiftBookingDetails().get(i);
					remarks = "";
					if (shiftBookingDtl.getRemarks() != null)
						remarks = CommonExcelUtils.checkEmptyString(shiftBookingDtl.getRemarks());
					String bookReqIdFrm1 = shiftBookingDtl.getBookingRequestNo();
					String bookDtlIdFrm1 = shiftBookingDtl.getBookingDetailId();
					/*remarks += " Shift booking: " + shiftBookingObj.getVoyageId() + " POL:" + shiftBookingObj.getPol() + " POD:"
							+ shiftBookingObj.getPod();*/
					shiftBookingDtl.setRemarks(remarks);
					// updateBookings(bookDtlIdFrm1, remarks, bookReqIdTo, polTo,
					// polSeqTo, podTo, podSeqTo);
					System.out.println(voyageTo + "=" + bookDtlIdFrm1);
					String tsBookReqHdrId = "";
					List<Map<String, Object>> tsrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID, new Object[] {
							voyageTo, bookDtlIdFrm1 });
					for (Map row : tsrows) {
						tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
						System.out.println("tsBookReqHdrId=" + tsBookReqHdrId);
					}
					if (tsrows.size() == 0) {
						List<Map<String, Object>> tsrows1 = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID1,
								new Object[] { voyageTo });
						for (Map row : tsrows1) {
							tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
							System.out.println("tsBookReqHdrId 1 =" + tsBookReqHdrId);
						}
					}
					if (tsBookReqHdrId != null && !tsBookReqHdrId.trim().isEmpty()) {
						System.out.println("transhipment iffffff");
					} else {
						System.out.println("transhipment else");
						Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID);
						tsBookReqHdrId = (String) bookingReq.get("transhipmentHeaderId");
						System.out.println("tsBookReqHdrId=" + tsBookReqHdrId);
						List<Map<String, Object>> tshdrrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR,
								new Object[] { bookDtlIdFrm1 });
						for (Map row : tshdrrows) {
							String tsDate = (String) row.get("BOOK_REQ_DT");
							String tsType = (String) row.get("TRANSHIPMENT_TYPE");
							String bookingMode = (String) row.get("BOOKING_MODE");
							String slot = (String) row.get("SLOT_AC");
							String tsSelect = (String) row.get("TRANSHIPMENTSELECT");
							jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, new Object[] { tsBookReqHdrId, tsDate,
									vesselTo, voyageTo, sectorCode, slot, tsType, tsSelect, bookingMode, userId });
						}

					}

					System.out.println("From Vessel: " + shiftBookingObj.getVesselCode());
					System.out.println("From voyage: " + shiftBookingObj.getVoyageId());
					System.out.println("From pol: " + polFrm);
					System.out.println("From pod: " + podFrm);
					System.out.println("From pol seq: " + polSeqFrm);
					System.out.println("From pod seq: " + podSeqFrm);
					System.out.println("From fpod : " + fpodFrm);
					System.out.println("to Vessel: " + shiftBookingObj.getVesselCodeTo());
					System.out.println("to voyage: " + shiftBookingObj.getVoyageIdTo());
					System.out.println("to pol: " + polTo);
					System.out.println("to pod: " + podTo);
					System.out.println("to pol seq: " + polSeqTo);
					System.out.println("to pod seq: " + podSeqTo);
					System.out.println("to fpod : " + fpodTo);
					System.out.println("remarks: " + remarks);
				//	frm_vessel character varying, frm_voyage character varying, frm_pol character varying, frm_pod character varying, 
				//	frm_fpod character varying, frm_pol_seq integer, frm_pod_seq integer, to_vessel character varying,
				//	to_voyage character varying, to_pol character varying, to_pod character varying, to_fpod character varying, 
				//	to_pol_seq integer, to_pod_seq integer, sbook_req_id character varying, sbook_dtl_id character varying,
				//	ts_req_id character varying, ts_dtl_id character varying, sremarks character varying, user_id character varying, 
				//	slno integer)
					
					CallableStatement cs = connection.prepareCall("{ call SP_SHIFT_BOOKING(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )}");
					cs.setString(1, shiftBookingObj.getVesselCode());
					cs.setString(2, shiftBookingObj.getVoyageId());
					cs.setString(3, polFrm);
					cs.setString(4, podFrm);
					cs.setString(5, fpodFrm);
					cs.setInt(6, polSeqFrm);
					cs.setInt(7, podSeqFrm);
					cs.setString(8, shiftBookingObj.getVesselCodeTo());
					cs.setString(9, shiftBookingObj.getVoyageIdTo());
					cs.setString(10, polTo);
					cs.setString(11, podTo);
					cs.setString(12, fpodTo);
					cs.setInt(13, polSeqTo);
					cs.setInt(14, podSeqTo);
					cs.setString(15, bookReqIdTo);
					cs.setString(16, bookDtlIdFrm1);
					cs.setString(17, tsBookReqHdrId);
					cs.setString(18, "");
					cs.setString(19, shiftBookingDtl.getRemarks());
					cs.setString(20, userId);
					cs.setInt(21, i);
					cs.execute();

				}
				shiftBookingResultBean.setSuccess(true);
			} else {
				System.out.println("Book request hdr Not Exists");
				String bookingReqId = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.bookingId, String.class);
				System.out.println("bookingReqId=" + bookingReqId);
				BookingRequestHeader bookingReqHdr = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.bookingDetails, new Object[] { bookReqIdFrm },
						new BeanPropertyRowMapper<>(BookingRequestHeader.class));
				jdbcTemplate.update(ShiftBookingQueryUtil.addBooking, bookingReqId, bookingReqHdr.getBookReqDt(), vesselTo, voyageTo,
						bookingReqHdr.getSectorId(), bookingReqHdr.getTranshipmentType(), "A", userId);

				List<BookingRequest> bookingReqDtlList = bookingRequestDAO.editBookingRequest(bookReqIdFrm, false, null,0).getBookingRequest();
				String remarks = "";

				for (int i = 0; i < shiftBookingObj.getShiftBookingDetails().size(); i++) {
					remarks = "";
					ShiftBookingDetail shiftBookingDtl = shiftBookingObj.getShiftBookingDetails().get(i);
					BookingRequest bookReq = new BookingRequest();
					bookReq.setBookingDetailId(shiftBookingDtl.getBookingDetailId());
					if (shiftBookingDtl.getRemarks() != null)
						remarks = CommonExcelUtils.checkEmptyString(shiftBookingDtl.getRemarks());

					int index = bookingReqDtlList.indexOf(bookReq);
					if (index > -1) {
						bookReq = bookingReqDtlList.get(index);
					}
					/*remarks += " Shift booking: " + shiftBookingObj.getVoyageId() + " POL:" + shiftBookingObj.getPol() + " POD:"
							+ shiftBookingObj.getPod();*/
					shiftBookingDtl.setRemarks(remarks);
					System.out.println(voyageTo + "=" + bookReq.getBookingDetailId());
					String tsBookReqHdrId = "";
					List<Map<String, Object>> tsrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID, new Object[] {
							voyageTo, bookReq.getBookingDetailId() });
					for (Map row : tsrows) {
						tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
						System.out.println("tsBookReqHdrId=" + tsBookReqHdrId);
					}
					if (tsrows.size() == 0) {
						List<Map<String, Object>> tsrows1 = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID1,
								new Object[] { voyageTo });
						for (Map row : tsrows1) {
							tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
							System.out.println("tsBookReqHdrId 1 =" + tsBookReqHdrId);
						}
					}
					if (tsBookReqHdrId != null && !tsBookReqHdrId.trim().isEmpty()) {
						System.out.println("transhipment iffffff");
					} else {
						System.out.println("transhipment else");
						Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID);
						tsBookReqHdrId = (String) bookingReq.get("transhipmentHeaderId");
						System.out.println(bookReq.getBookingDetailId().length());
						List<Map<String, Object>> tshdrrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR,
								new Object[] { bookReq.getBookingDetailId().trim() });
						for (Map row : tshdrrows) {
							String tsDate = (String) row.get("BOOK_REQ_DT");
							String tsType = (String) row.get("TRANSHIPMENT_TYPE");
							String bookingMode = (String) row.get("BOOKING_MODE");
							String slot = (String) row.get("SLOT_AC");
							String tsSelect = (String) row.get("TRANSHIPMENTSELECT");
							jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, new Object[] { tsBookReqHdrId, tsDate,
									vesselTo, voyageTo, sectorCode, slot, tsType, tsSelect, bookingMode, userId });
						}

					}
					System.out.println("From Vessel: " + shiftBookingObj.getVesselCode());
					System.out.println("From voyage: " + shiftBookingObj.getVoyageId());
					System.out.println("From pol: " + polFrm);
					System.out.println("From pod: " + podFrm);
					System.out.println("From pol seq: " + polSeqFrm);
					System.out.println("From pod seq: " + podSeqFrm);
					System.out.println("to Vessel: " + shiftBookingObj.getVesselCodeTo());
					System.out.println("to voyage: " + shiftBookingObj.getVoyageIdTo());
					System.out.println("to pol: " + polTo);
					System.out.println("to pod: " + podTo);
					System.out.println("to pol seq: " + polSeqTo);
					System.out.println("to pod seq: " + podSeqTo);
					System.out.println("remarks: " + remarks);

					// updateBookings(bookReq.getBookingDetailId(), remarks,
					// bookingReqId, polTo, polSeqTo, podTo, podSeqTo);
					CallableStatement cs = connection.prepareCall("{ call SP_SHIFT_BOOKING(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )}");
					cs.setString(1, shiftBookingObj.getVesselCode());
					cs.setString(2, shiftBookingObj.getVoyageId());
					cs.setString(3, polFrm);
					cs.setString(4, podFrm);
					cs.setString(5, fpodFrm);
					cs.setInt(6, polSeqFrm);
					cs.setInt(7, podSeqFrm);
					cs.setString(8, shiftBookingObj.getVesselCodeTo());
					cs.setString(9, shiftBookingObj.getVoyageIdTo());
					cs.setString(10, polTo);
					cs.setString(11, podTo);
					cs.setString(12, fpodTo);
					cs.setInt(13, polSeqTo);
					cs.setInt(14, podSeqTo);
					cs.setString(15, bookingReqId);
					cs.setString(16, bookReq.getBookingDetailId());
					cs.setString(17, tsBookReqHdrId);
					cs.setString(18, "");
					cs.setString(19, remarks);
					cs.setString(20, userId);
					cs.setInt(21, i);
					cs.execute();
				}
				shiftBookingResultBean.setSuccess(true);
			}
			/*
			 * } else { shiftBookingResultBean.setSuccess(false);
			 * shiftBookingResultBean
			 * .setDuplicateBookReqList(duplicateBookReqLsit); }
			 */			
			List<String> bookDetailIdFrm = new ArrayList<>();
			for (int i = 0; i < shiftBookingObj.getShiftBookingDetails().size(); i++) {
				ShiftBookingDetail shiftBookingDtl = shiftBookingObj.getShiftBookingDetails().get(i);
				if (!StringUtils.isEmpty(shiftBookingObj.getShiftBookingDetails())) {
					String bookDtlIdFrm1 = shiftBookingDtl.getBookingDetailId();
					System.out.println("UserLog for :: "+bookDtlIdFrm1);
					bookDetailIdFrm.add(bookDtlIdFrm1);
					}
			}
			ShiftBookingNewBean oldObject = new ShiftBookingNewBean();
			ShiftBookingNewBean newObject = new ShiftBookingNewBean();
			oldObject.setVesselName(shiftBookingObj.getVesselName());
			oldObject.setVoyageId(shiftBookingObj.getVoyageId());
			oldObject.setVesselCode(shiftBookingObj.getVesselCode());
			oldObject.setPod(shiftBookingObj.getPod());
			oldObject.setPol(shiftBookingObj.getPol());
			newObject.setShiftBookingDetails(bookDetailIdFrm);
			newObject.setVesselName(shiftBookingObj.getVesselNameTo());
			newObject.setVoyageId(shiftBookingObj.getVoyageIdTo());
			newObject.setVesselCode(shiftBookingObj.getVesselCodeTo());
			newObject.setPod(shiftBookingObj.getPodTo());
			newObject.setPol(shiftBookingObj.getPolTo());
			UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, newObject.getShiftBookingDetails().toString(), userId);
			/*auditLogDao.auditLogForUpdate(oldObject, newObject,userLog, newObject.getShiftBookingDetails().toString());*/
			connection.commit();
			connection.close();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			 sendMailThread(shiftBookingObj.getVesselCode(),shiftBookingObj.getVoyageId(),polFrm,podFrm,polSeqFrm,podSeqFrm,
					 shiftBookingObj.getVesselCodeTo(),shiftBookingObj.getVoyageIdTo(), polTo,podTo,polSeqTo,podSeqTo,userId,userDetails.getEmail(),shiftBookingObj);
			}
			else {
				shiftBookingResultBean.setSuccess(false);
				if(vah_count > 0 ) { 
					message = "Arrival report exist for this voyage - "+ voyageTo +   " & port - "+ polTo +" & portsequence "+polSeqTo+" .Kindly remove the same and proceed shift booking" ;
					throw new CustomException(message);
				}
				else if(vdh_count > 0 ) {
					message = "Departure report exist for this voyage - "+ voyageTo +   " & port - "+ polTo +" & portsequence "+polSeqTo+" .Kindly remove the same and proceed shift booking" ;
 					throw new CustomException(message);
				}
			}
			
			// setting alert message for unshifted bookings
			
			if(unshiftedBookings.size() > 0) {
				String message1 = String.join(", ", unshiftedBookings) + " Not Shifted. Because assigned to other Bookings!";
				shiftBookingResultBean.setMessage1(message1);
			}
			  
		} catch (DataAccessException e) {
			if (connection != null) {
				connection.rollback();
				connection.close();
			}
			//LOGGER.error("Error in Delete Port", e);
			message=ShiftBookingMsgUtil.ERROR_UPDATE_BOOKING;
			throw new CustomException(message);
		} finally {
			if (connection != null) {
				connection.close();
			}
			
			if(shiftBookingResultBean.isSuccess() == false) {
				shiftBookingResultBean.setMessage(message);
			}
			
		}

		return shiftBookingResultBean;
	}

	private void sendMailThread(final String vesselCode, final String voyageId, final String polFrm, final String podFrm, final int polSeqFrm, final int podSeqFrm, final String vesselCodeTo, final String voyageIdTo,
			final String polTo, final String podTo, final int polSeqTo, final int podSeqTo, final String userId, final String emailId, final ShiftBookingHeader shiftBookingObj) {
		System.out.println("Thread");
		new Thread(new Runnable() {
			 @Override
			public void run() {
           	try {
           		sendShiftBookingMail(  vesselCode,   voyageId,   polFrm,   podFrm,   polSeqFrm,   podSeqFrm,   vesselCodeTo,   voyageIdTo,
           				  polTo,   podTo,   polSeqTo,   podSeqTo,   userId,emailId,  shiftBookingObj);
           		}catch(Exception e){
					e.printStackTrace();
				}
        		
            }

			private void sendShiftBookingMail(String vesselCode, String voyageId, String polFrm, String podFrm, int polSeqFrm, int podSeqFrm, String vesselCodeTo,
					String voyageIdTo, String polTo, String podTo, int polSeqTo, int podSeqTo, String userId,String emailId, ShiftBookingHeader shiftBookingObj) {
				try {

				StringBuffer sb = new StringBuffer();
				sb.append("<html><body>");
				sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><b>From Vessel:</b>"+ checkData(vesselCode)+"</td>"  
						+ "<td align='center' ><b>To Vessel:</b>"+ checkData(vesselCodeTo)+"</td></tr>" 
						+ "<tr><td align='center' ><b>From Voyage:</b>"
						+ checkData(voyageId)
						+ "</td>"
 						+ "<td align='center' ><b>To Voyage:</b>"
						+ checkData(voyageIdTo)
						+ "</td></tr>"
						+ "</tr>"
						+ "<tr><td align='center' ><b>From POL:</b>"
						+ checkData(polFrm+"-"+String.valueOf(polSeqFrm))
						+ "</td>"
						+ "<td align='center' ><b>To POL:</b>"
						+ checkData(polTo+"-"+String.valueOf(polSeqTo))
						+ "</td></tr>"
						+ "<tr><td align='center' ><b> From POD :</b>"
						+ ""
						+ checkData(podFrm+"-"+String.valueOf(podSeqFrm))
						+ "</td>"
						+ "<td align='center' ><b>To POD :</b>"
						+ checkData(podTo+"-"+String.valueOf(podSeqTo))
						+ "</td></tr>"  + "</TABLE><br> ");
	
				sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
						+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>REQ. ID	</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>REQ. DTL ID	</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>POL</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>POD</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>FPOD</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>EX-VOYAGE</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>CUST</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>SLOT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>WEIGHT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>TEUS</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
						+ "<FONT face=Verdana size=2><b>REMARKS</b></font></TD> </tr>");
				StringBuffer sbOriginPol = new StringBuffer(sb);
				StringBuffer sbOriginPolTmp = new StringBuffer(sb);
				for (ShiftBookingDetail  obj : shiftBookingObj.getShiftBookingDetails()) {

					sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + obj.getBookingRequestNo() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getBookingDetailId() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getPol() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getPod() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getFpod() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getExvoyage() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getMloname() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getSlotName() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getWeight() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getTeus() + "</TD>"
							+ "<TD align='center' width='5%' height='22' >" + "" + obj.getRemarks()+ "</TD>"
							+ "</tr>");
				}
				
				sb.append("</table>");
				sb.append("<br>");
				
				Email email = new Email();
			 
				String polemailId = getAgentEmailId(emailId,polTo);
				String toAdd = "";
				if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(polemailId))) {
			 
					toAdd = polemailId;
				}
				
				String ccAdd = "support@paragondynamics.in,marsafeeders@gmail.com";
				//String ccAdd = "support@paragondynamics.in";
				if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
					toAdd = toAdd;
				}
				String[] to = toAdd.split(",");
				String[] cc = ccAdd.split(",");
				//DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				//LocalDate localDate = LocalDate.now();
				
				
				DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
				Date dateobj = new Date();
				System.out.println(df.format(dateobj));
				
				//System.out.println(dtf.format(localDate));

				String from = "appsupport@marsaocean.com";
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setCcEmailAddress(cc);

				email.setBodyHtml(sb.toString());
				email.setSubject("Booking Shifted From  : " + voyageId +" To :"+voyageIdTo+" By :"+userId+" On : "+df.format(dateobj));

				if (!"".equals(from) && !"".equals(toAdd)) {
					MailUtility.sendMail(email, "");
				}
				
				for (ShiftBookingDetail  obj : shiftBookingObj.getShiftBookingDetails()) {
					if(obj.getFlag()!=null && Integer.parseInt(obj.getFlag())>1 ){
						sbOriginPol = new StringBuffer(sbOriginPolTmp);
						sbOriginPol.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + obj.getBookingRequestNo() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getBookingDetailId() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getPol() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getPod() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getFpod() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getExvoyage() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getMloname() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getSlotName() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getWeight() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getTeus() + "</TD>"
								+ "<TD align='center' width='5%' height='22' >" + "" + obj.getRemarks()+ "</TD>"
								+ "</tr>");
						sbOriginPol.append("</table>");
						sbOriginPol.append("<br>");
						polemailId = getAgentEmailId(emailId,jdbcTemplate.queryForObject(ShiftBookingQueryUtil.getExPol,new Object[] {obj.getBookingDetailId()}, String.class));
						
						///to get originpol and fpod///
						List<Map<String, Object>> tshdrrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getExPolFPOD,
								new Object[] {obj.getBookingDetailId()});
						for (Map row : tshdrrows) {
							String tsopol = (String) row.get("pol");
							String tsFpod = (String) row.get("fpod");
							if(polFrm.startsWith("MY") || polTo.startsWith("MY") || podFrm.startsWith("MY") || podTo.startsWith("MY") 
									|| tsopol.startsWith("MY") || tsFpod.startsWith("MY") ) {
								polemailId = polemailId+",appsupport@marsaocean.com";
							}
							else if(polFrm.startsWith("CN") || polTo.startsWith("CN") || podFrm.startsWith("CN") || podTo.startsWith("CN") 
									|| tsopol.startsWith("CN") || tsFpod.startsWith("CN") ) {
								polemailId = polemailId+",appsupport@marsaocean.com";
							}
							else if(polFrm.startsWith("TH") || polTo.startsWith("TH") || podFrm.startsWith("TH") || podTo.startsWith("TH") 
									|| tsopol.startsWith("TH") || tsFpod.startsWith("TH") ) {
								polemailId = polemailId+",appsupport@marsaocean.com";
							}
						}
						
						if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(polemailId))) {
							toAdd = polemailId;
						}
						email.setToEmailAddress(toAdd.split(","));
						email.setBodyHtml(sbOriginPol.toString());
						
						if (!"".equals(from) && !"".equals(toAdd)) {
							MailUtility.sendMail(email, "");
						}
					}
				}
				
				}catch (Exception e) {
					e.printStackTrace();
				}
			}
       }).start();
	}

	public String getAgentEmailId(String emailId,String findemail) {
		String emails = emailId;
		try {
			String custemail = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_CUST_EMAIL + "('" + findemail + "')",
					new Object[] {});

			for (Map row : rows) {
				custemail = checkData(String.valueOf(row.get("MLO_FINANCE_EMAIL")));
			}
			System.out.println("custemail" + custemail);

			if (!checkData(custemail).isEmpty()) {
				emails = emails + "," + custemail;
			}
			System.out.println("emails" + emails);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return emails;
	}
	
	public static String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	public List<String> checkDuplicateBookReq(String bookReqIdTo, List objList, String polTo, String podTo, int polSeqTo, int podSeqTo)
			throws CustomException {
		List<String> duplicateBookList = new ArrayList<>();
		List<BookingRequest> bookingReqDtlList = getBookReqDtlAll(bookReqIdTo, polTo, podTo, polSeqTo, podSeqTo).getBookingRequest();
		System.out.println("Selected Book Size: " + objList.size());
		String remarks = "";
		for (int i = 0; i < objList.size(); i++) {
			HashMap lhm = (HashMap) objList.get(i);
			BookingRequest bookReq = new BookingRequest();
			bookReq.setBookingDetailId(lhm.get("bookingDetailId").toString());
			if (lhm.get("remarks") != null)
				remarks = CommonExcelUtils.checkEmptyString(lhm.get("remarks").toString());
			String bookReqIdFrm1 = lhm.get("bookingReqId").toString();
			String bookDtlIdFrm1 = lhm.get("bookingDetailId").toString();
			String voyageTo1 = lhm.get("voyageIdTo").toString();
			String vesselTo1 = lhm.get("vesselCodeTo").toString();

			BookingRequest bookingRequestOld = getBookReqDtl(bookDtlIdFrm1);
			for (BookingRequest bookingReqDtlNew : bookingReqDtlList) {
				if (bookingReqDtlNew.getMlo().equals(bookingRequestOld.getMlo())
						&& polTo.equals(bookingRequestOld.getPol())
						&& podTo.equals(bookingRequestOld.getPod())
						&& podTo.equals(bookingRequestOld.getFpod())
						&& polSeqTo == bookingRequestOld.getPolSequence()
						&& podSeqTo == bookingRequestOld.getPodSequence()
						&& CommonExcelUtils.checkEmptyString(bookingReqDtlNew.getStackCode()).equals(
								CommonExcelUtils.checkEmptyString(bookingRequestOld.getStackCode()))
						&& bookingReqDtlNew.getSlot().equals(bookingRequestOld.getSlot())
						&& bookingReqDtlNew.getSubslotShortCode().equals(bookingRequestOld.getSubslotShortCode())
						&& CommonExcelUtils.checkEmptyString(bookingReqDtlNew.getInvoiceTo()).equals(
								CommonExcelUtils.checkEmptyString(bookingRequestOld.getInvoiceTo()))
						&& CommonExcelUtils.checkEmptyString(bookingReqDtlNew.getShipment()).equals(
								CommonExcelUtils.checkEmptyString(bookingRequestOld.getShipment()))
						&& CommonExcelUtils.checkEmptyString(bookingReqDtlNew.getSpecial()).equals(
								CommonExcelUtils.checkEmptyString(bookingRequestOld.getSpecial()))
						&& CommonExcelUtils.checkEmptyString(bookingReqDtlNew.getSlotShortName()).equals("MARSALINER")
						&&  !CommonExcelUtils.checkEmptyString(bookingReqDtlNew.getStackCode()).equalsIgnoreCase("veresk")
						&& (!CommonExcelUtils.checkEmptyString(bookingReqDtlNew.getSpecial()).equalsIgnoreCase("Multi Agent") || !CommonExcelUtils
								.checkEmptyString(bookingReqDtlNew.getSpecial()).equalsIgnoreCase("SPECIAL RATE"))) {
					System.out.println("Duplicate book: " + bookDtlIdFrm1);
					duplicateBookList.add(bookDtlIdFrm1);

				}
			}
		}
		return duplicateBookList;
	}

	public BookingRequest getBookReqDtl(String bookingRequestId) throws CustomException {

		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		BookingRequest bookingRequestBean = new BookingRequest();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			String subslotShort = null;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_BOOKING_REQUEST(null) + "'" + bookingRequestId
					+ "' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");
			for (Map row : rows) {

				bookingRequestHeader.setBookingRequestNo(bookingRequestId);
				bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
				bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
				bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
				bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
				bookingRequestHeader.setSectorId((String) row.get("sector_id"));
				bookingRequestHeader.setMoves(((BigDecimal) row.get("totalMoves")).intValue());

				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
				String polname = (String) row.get("POL");
				polwithSeq = ((BigDecimal) row.get("POLSEQ")).intValue();

				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");

				podwithSeq = ((BigDecimal) row.get("PODSEQ")).intValue();
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				String slot = (String) row.get("slot");
				String slotShort = getslotShort(slot);
				bookingRequestBean.setSlotShortName((slotShort));
				bookingRequestBean.setFpod((String) row.get("FPOD"));
				bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
				String subslotCode = (String) row.get("SUBSLOT");

				if (subslotCode != null || subslotCode != "") {
					subslotShort = getSubslotShort(subslotCode);
				}
				bookingRequestBean.setSubslotShortName((subslotShort));
				bookingRequestBean.setM20(((BigDecimal) row.get("m20")).intValue());
				bookingRequestBean.setM40(((BigDecimal) row.get("m40")).intValue());
				bookingRequestBean.setM45(((BigDecimal) row.get("m45")).intValue());
				bookingRequestBean.setD20(((BigDecimal) row.get("d20")).intValue());
				bookingRequestBean.setD40(((BigDecimal) row.get("d40")).intValue());
				bookingRequestBean.setD45(((BigDecimal) row.get("d45")).intValue());
				bookingRequestBean.setR20(((BigDecimal) row.get("r20")).intValue());
				bookingRequestBean.setR40(((BigDecimal) row.get("r40")).intValue());
				bookingRequestBean.setOog20(((BigDecimal) row.get("oog20")).intValue());
				bookingRequestBean.setOog40(((BigDecimal) row.get("oog40")).intValue());
				bookingRequestBean.setRi20(((BigDecimal) row.get("ri20")).intValue());
				bookingRequestBean.setRi40(((BigDecimal) row.get("ri40")).intValue());
				bookingRequestBean.setMh40(((BigDecimal) row.get("mh40")).intValue());
				bookingRequestBean.setDh40(((BigDecimal) row.get("dh40")).intValue());
				bookingRequestBean.setRh40(((BigDecimal) row.get("rh40")).intValue());
				bookingRequestBean.setDi20(((BigDecimal) row.get("di20")).intValue());
				bookingRequestBean.setDi40(((BigDecimal) row.get("di40")).intValue());
				bookingRequestBean.setMi20(((BigDecimal) row.get("mi20")).intValue());
				bookingRequestBean.setMi40(((BigDecimal) row.get("mi40")).intValue());
				bookingRequestBean.setFlag(((String) row.get("flag")));

				if (row.get("flexi_20") != null) {
					bookingRequestBean.setFlexi20(((BigDecimal) row.get("flexi_20")).intValue());
				} else {
					bookingRequestBean.setFlexi20(0);
				}
				if (row.get("flexi_40") != null) {
					bookingRequestBean.setFlexi40(((BigDecimal) row.get("flexi_40")).intValue());
				} else {
					bookingRequestBean.setFlexi40(0);
				}
				if (row.get("wo_no") != null) {
					bookingRequestBean.setWo(row.get("wo_no").toString());
				} else {
					bookingRequestBean.setWo("");
				}
				bookingRequestBean.setTotTues(((BigDecimal) row.get("total_tues")).intValue());
				bookingRequestBean.setWeight(((BigDecimal) row.get("weight")).doubleValue());
				bookingRequestBean.setOogsl(((BigDecimal) row.get("oog_slot_loss")).intValue());
				bookingRequestBean.setRemarks(((String) row.get("remarks")));
				bookingRequestBean.setApprovedBy((String) row.get("approved_by"));

				bookingRequestBean.setSpecial((String) row.get("special"));

				if (row.get("IM51_20") != null) {
					bookingRequestBean.setIm51_20(((BigDecimal) row.get("IM51_20")).intValue());
				} else {
					bookingRequestBean.setIm51_20(0);
				}
				if (row.get("IM51_40") != null) {
					bookingRequestBean.setIm51_40(((BigDecimal) row.get("IM51_40")).intValue());
				} else {
					bookingRequestBean.setIm51_40(0);
				}

				bookingRequestBean.setStackCode(((String) row.get("STACK")));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));

				String invoiceToCode = (String) row.get("INVOICE_TO");
				String invoiceToShort = getShort(invoiceToCode);
				bookingRequestBean.setInvoiceToShort(invoiceToShort);
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
				if (!StringUtils.isEmpty(row.get("EX_VOYAGE"))) {
					bookingRequestBean.setExVoyage((String) row.get("EX_VOYAGE"));
				}
				bookingRequestHeader.setisEdit(true);

				String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
				bookingRequestHeader.setVesselCapacity(vesselcapacity);

				String mlo = (String) row.get("MLO_SHORT_NAME");
				String mloCode = getMloId(mlo);
				boolean quotation = checkifQuotationExists(mloCode, polname, podname);
				bookingRequestBean.setQuotation(quotation);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
			// throw new
			// CustomException(BookingRequestMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}
		return bookingRequestBean;
	}

	public BookingRequestResultBean getBookReqDtlAll(String bookingRequestId, String pol, String pod, int polSeq, int podSeq) throws CustomException {

		BookingRequestResultBean objResultbean = new BookingRequestResultBean();
		// BookingRequestDTO objbookingRequest = new BookingRequestDTO();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		List<BookingRequest> bookingRequest = new ArrayList<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			String subslotShort = null;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_ALL_BOOKING_REQ_DTL, new Object[] {
					bookingRequestId, pol, pod, polSeq, podSeq });
			for (Map row : rows) {
				BookingRequest bookingRequestBean = new BookingRequest();
				bookingRequestHeader.setBookingRequestNo(bookingRequestId);
				bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
				bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
				bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
				bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
				bookingRequestHeader.setSectorId((String) row.get("sector_id"));
				bookingRequestHeader.setMoves(((BigDecimal) row.get("totalMoves")).intValue());

				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
				String polname = (String) row.get("POL");
				polwithSeq = ((BigDecimal) row.get("POLSEQ")).intValue();

				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");

				podwithSeq = ((BigDecimal) row.get("PODSEQ")).intValue();
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				String slot = (String) row.get("slot");
				String slotShort = getslotShort(slot);
				bookingRequestBean.setSlotShortName((slotShort));
				bookingRequestBean.setFpod((String) row.get("FPOD"));
				bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
				String subslotCode = (String) row.get("SUBSLOT");

				if (subslotCode != null || subslotCode != "") {
					subslotShort = getSubslotShort(subslotCode);
				}
				bookingRequestBean.setSubslotShortName((subslotShort));
				bookingRequestBean.setM20(((BigDecimal) row.get("m20")).intValue());
				bookingRequestBean.setM40(((BigDecimal) row.get("m40")).intValue());
				bookingRequestBean.setM45(((BigDecimal) row.get("m45")).intValue());
				bookingRequestBean.setD20(((BigDecimal) row.get("d20")).intValue());
				bookingRequestBean.setD40(((BigDecimal) row.get("d40")).intValue());
				bookingRequestBean.setD45(((BigDecimal) row.get("d45")).intValue());
				bookingRequestBean.setR20(((BigDecimal) row.get("r20")).intValue());
				bookingRequestBean.setR40(((BigDecimal) row.get("r40")).intValue());
				bookingRequestBean.setOog20(((BigDecimal) row.get("oog20")).intValue());
				bookingRequestBean.setOog40(((BigDecimal) row.get("oog40")).intValue());
				bookingRequestBean.setRi20(((BigDecimal) row.get("ri20")).intValue());
				bookingRequestBean.setRi40(((BigDecimal) row.get("ri40")).intValue());
				bookingRequestBean.setMh40(((BigDecimal) row.get("mh40")).intValue());
				bookingRequestBean.setDh40(((BigDecimal) row.get("dh40")).intValue());
				bookingRequestBean.setRh40(((BigDecimal) row.get("rh40")).intValue());
				bookingRequestBean.setDi20(((BigDecimal) row.get("di20")).intValue());
				bookingRequestBean.setDi40(((BigDecimal) row.get("di40")).intValue());
				bookingRequestBean.setMi20(((BigDecimal) row.get("mi20")).intValue());
				bookingRequestBean.setMi40(((BigDecimal) row.get("mi40")).intValue());
				bookingRequestBean.setFlag(((String) row.get("flag")));
				if (row.get("flexi_20") != null) {
					bookingRequestBean.setFlexi20(((BigDecimal) row.get("flexi_20")).intValue());
				} else {
					bookingRequestBean.setFlexi20(0);
				}
				if (row.get("flexi_40") != null) {
					bookingRequestBean.setFlexi40(((BigDecimal) row.get("flexi_40")).intValue());
				} else {
					bookingRequestBean.setFlexi40(0);
				}
				if (row.get("wo_no") != null) {
					bookingRequestBean.setWo(row.get("wo_no").toString());
				} else {
					bookingRequestBean.setWo("");
				}
				bookingRequestBean.setTotTues(((BigDecimal) row.get("total_tues")).intValue());
				bookingRequestBean.setWeight(((BigDecimal) row.get("weight")).doubleValue());
				bookingRequestBean.setOogsl(((BigDecimal) row.get("oog_slot_loss")).intValue());
				bookingRequestBean.setRemarks(((String) row.get("remarks")));
				bookingRequestBean.setApprovedBy((String) row.get("approved_by"));

				bookingRequestBean.setSpecial((String) row.get("special"));
				if (row.get("IM51_20") != null) {
					bookingRequestBean.setIm51_20(((BigDecimal) row.get("IM51_20")).intValue());
				} else {
					bookingRequestBean.setIm51_20(0);
				}
				if (row.get("IM51_40") != null) {
					bookingRequestBean.setIm51_40(((BigDecimal) row.get("IM51_40")).intValue());
				} else {
					bookingRequestBean.setIm51_40(0);
				}

				bookingRequestBean.setStackCode(((String) row.get("STACK")));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));

				String invoiceToCode = (String) row.get("INVOICE_TO");
				String invoiceToShort = getShort(invoiceToCode);
				bookingRequestBean.setInvoiceToShort(invoiceToShort);
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));
				if (!StringUtils.isEmpty(row.get("EX_VOYAGE"))) {
					bookingRequestBean.setExVoyage((String) row.get("EX_VOYAGE"));
				}
				bookingRequestHeader.setisEdit(true);

				String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
				bookingRequestHeader.setVesselCapacity(vesselcapacity);

				String mlo = (String) row.get("MLO_SHORT_NAME");
				String mloCode = getMloId(mlo);
				boolean quotation = checkifQuotationExists(mloCode, polname, podname);
				bookingRequestBean.setQuotation(quotation);
				bookingRequest.add(bookingRequestBean);
			}

			objResultbean.setBookingRequestHeader(bookingRequestHeader);
			objResultbean.setBookingRequest(bookingRequest);
			// objResultbean.setPortsSplitList(getSplitPortDetails(bookingRequestId));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			e.printStackTrace();
			// throw new
			// CustomException(BookingRequestMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}
		return objResultbean;
	}

	public String getSubslotShort(String slotCode) {

		String slotShort = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SUB_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);

		}
		return slotShort;

	}

	private void updateBookings(String bookingdtlid, String remarks, String booking_req_id, String polTo, int polSeqTo, String podTo, int podSeqTo)
			throws SQLException {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// jdbcTemplate.update(ShiftBookingQueryUtil.UPDATE_BOOKING_DTL, remarks,
		// booking_req_id, polTo, podTo, polSeqTo, podSeqTo, bookingdtlid);

	}

	@Override
	public List<ShiftBookingDetail> getBookingRequestList(int limit, int offset) {
		List<ShiftBookingDetail> lBookingRequest = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		lBookingRequest = jdbcTemplate.query(ShiftBookingQueryUtil.GETBOOKINGREQUESTLIST, new BeanPropertyRowMapper<>(
				ShiftBookingDetail.class));
		return lBookingRequest;
	}

	@Override
	public List<ShiftBookingDetail> getBookingRequestSearchList(ShiftBooking objShiftBooking) {
		List<ShiftBookingDetail> lBookingRequest = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String viewQuery = "", whereCond = "";
		int polSequence = 0;

		String voyage = objShiftBooking.getVoyage();
		String pol = CommonExcelUtils.checkEmptyString(objShiftBooking.getPol());
		String pod = CommonExcelUtils.checkEmptyString(objShiftBooking.getPod());
		String fpod = CommonExcelUtils.checkEmptyString(objShiftBooking.getFpod());
		String exvoyage = CommonExcelUtils.checkEmptyString(objShiftBooking.getExvoyage());
		String remarks = CommonExcelUtils.checkEmptyString(objShiftBooking.getRemarks());

		whereCond = " and hdr.voyage_no = '" + voyage + "' ";

		if (!("").equals(pol)) {

			String pollist[] = getStringSplit1(pol);
			polSequence = Integer.parseInt(pollist[1]);
			pol = pollist[0];

			whereCond = whereCond + " and dtl.pol = '" + pol + "' and dtl.polseq=" + polSequence;
		}

		if (!("").equals(pod)) {

			String podlist[] = getStringSplit1(pod);
			int podSequence = Integer.parseInt(podlist[1]);
			pod = podlist[0];

			whereCond = whereCond + " and dtl.pod ='" + pod + "' and dtl.podseq=" + podSequence;
		}
		if (!("").equals(fpod)) {

			whereCond = whereCond + " and dtl.fpod ='" + fpod + "'";
		}
		if (!("").equals(exvoyage)) {
			whereCond = whereCond + " and tdhd.voyage_no ='" + exvoyage + "'";
		}
		viewQuery = ShiftBookingQueryUtil.GETBOOKINGREQUEST_SEARCH_LIST + whereCond + " ORDER BY hdr.CREATED_DATE DESC";
		System.out.println("Shift Booking View query::" + viewQuery);
		lBookingRequest = jdbcTemplate.query(viewQuery, new BeanPropertyRowMapper<>(ShiftBookingDetail.class));
		return lBookingRequest;
	}

	public String[] getStringSplit1(String text) {
		String[] str = text.split("-");
		return str;
	}

	@Override
	public List<ShiftBookingDetail> getVesselVoyage(String vessel) {
		List<ShiftBookingDetail> objBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_VOYAGE_jj, new Object[] { vessel });

			for (Map row : rows) {
				ShiftBookingDetail bean = new ShiftBookingDetail();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVesselId(vessel);
				objBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBean;
	}

	@Override
	public ShiftBookingResultBean getVoyage() {
		ShiftBookingResultBean objBookingSummaries = new ShiftBookingResultBean();
		List voyageDirectList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			voyageDirectList = jdbcTemplate.query(ShiftBookingQueryUtil.VOYAGEDIRECT, new BeanPropertyRowMapper<>(
					ShiftBookingDetail.class));
			objBookingSummaries.setVoyageDirectList(voyageDirectList);
			objBookingSummaries.setMessage("success");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBookingSummaries;
	}

	@Override
	public List getslot() {
		List lBookingRequest = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_SLOT);

			for (Map row : rows) {
				ShiftBooking bean = new ShiftBooking();
				bean.setSlot((String) row.get("mlo_CODE"));
				bean.setSlotName((String) row.get("mlo_NAME"));
				bean.setSlotShortName((String) row.get("MLO_SHORT_NAME"));

				lBookingRequest.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return lBookingRequest;
	}

	@Override
	public ShiftBookingResultBean getvessel() {
		ShiftBookingResultBean objBookingSummaries = new ShiftBookingResultBean();
		List vesselList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vesselList = jdbcTemplate
					.query(ShiftBookingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(ShiftBookingDetail.class));
			objBookingSummaries.setVesselList(vesselList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public ShiftBookingResultBean getvoyage(String vesselId) {
		ShiftBookingResultBean objBookingSummaries = new ShiftBookingResultBean();
		List voyageList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_VOYAGE,
					new BeanPropertyRowMapper<>(ShiftBookingDetail.class), new Object[] { vesselId });
			objBookingSummaries.setVoyageList(voyageList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public ShiftBookingResultBean getservice(String voyageNo) {
		ShiftBookingResultBean objBookingSummaries = new ShiftBookingResultBean();
		List serviceList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			serviceList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_SERVICE, new BeanPropertyRowMapper<>(
					ShiftBookingDetail.class), new Object[] { voyageNo });
			objBookingSummaries.setServiceList(serviceList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;
	}

	@Override
	public String getvesselcapacity(String vessel, String sector) {
		String vesselCapacity = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.VESSELCAPACITY, new Object[] { vessel, sector });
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
		List lBookingRequest = new ArrayList();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_MLO);

		for (Map row : rows) {
			ShiftBooking bean = new ShiftBooking();
			bean.setMlo((String) row.get("MLO_CODE"));
			bean.setMloshort((String) row.get("MLO_SHORT_NAME"));
			lBookingRequest.add(row.get("MLO_SHORT_NAME"));

		}
		return lBookingRequest;
	}

	/*
	 * select distinct port_code,port_sequence from voyage_port,port_master
	 * where from_port_id = port_code
	 */
	@Override
	public List getport(String voyageNo) {
		List lBookingRequest = new ArrayList();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_PORT, new Object[] { voyageNo });

		for (Map row : rows) {
			ShiftBooking bean = new ShiftBooking();
			BigDecimal seq = (BigDecimal) row.get("port_sequence");
			String port = (String) row.get("from_port_id");
			String portList = seq + "-" + port;
			bean.setPortCode(portList);
			lBookingRequest.add(bean);
		}

		return lBookingRequest;
	}

	@Override
	public ShiftBookingResultBean addBookingRequest(ShiftBookingDTO bookingRequestData) throws CustomException {
		boolean isAdded = false;
		boolean quotation = false;
		boolean bookingAvail = false;
		ShiftBookingDetail bookingRequestHeader = bookingRequestData.getShiftBookingHeader();
		List<ShiftBooking> bookingRequest = bookingRequestData.getShiftBooking();
		ShiftBookingResultBean objbookingRequestEdit = new ShiftBookingResultBean();
		try {

			String bookingRequestNo = generateBookingRequestNo();
			String bookingDate = bookingRequestHeader.getBookReqDt();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
			String type = bookingRequestHeader.getTranshipmentType();
			String mode = bookingRequestHeader.getMode();
			String vesselId = bookingRequestHeader.getVesselId();
			String voyageNo = bookingRequestHeader.getVoyageNo();
			String serviceId = bookingRequestHeader.getSectorId();
			String slotShortName, mloName, mlo = null, slot = null, pol = null, pod = null, stack = null;
			int IM51 = 0;
			for (int i = 0; i < bookingRequest.size(); i++) {
				slotShortName = (bookingRequest.get(i)).getSlotShortName();
				mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "") {
					mlo = getMloId(mloName);
					slot = getslotId(slotShortName);
					stack = (bookingRequest.get(i).getStackCode());
					String PolwithSeq = (bookingRequest.get(i)).getPol();
					String PodwithSeq = (bookingRequest.get(i)).getPod();
					IM51 = (bookingRequest.get(i)).getIm51();
					String[] splitPol = PolwithSeq.split("-");
					String[] splitPod = PodwithSeq.split("-");
					pol = splitPol[1];
					pod = splitPod[1];
				}

			}

			bookingAvail = checkifBookingAvail(mlo, pol, pod, slot, stack, voyageNo, IM51);
			if (bookingAvail) {
				// String sectorCode = getservicecode(serviceId);
				int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR };
				Object[] params = new Object[] { bookingRequestNo, timeStampDate, vesselId, voyageNo, serviceId, type, mode, "e004" };
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				int row = jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_BOOKING_REQUEST_HEADER, params, types);
				for (int i = 0; i < bookingRequest.size(); i++) {
					
					mloName = (bookingRequest.get(i)).getMlo();
					if (mloName != null && mloName != "") {
						slotShortName = (bookingRequest.get(i)).getSlotShortName();
						String sublotShortName = (bookingRequest.get(i)).getSubslotShortName();
						mlo = getMloId(mloName);
						// String slotCode = (bookingRequest.get(i)).getSlot();
						slot = getslotId(slotShortName);
						String subSlot = getslotId(sublotShortName);
						String PolwithSeq = (bookingRequest.get(i)).getPol();
						String[] splitPol = PolwithSeq.split("-");
						pol = splitPol[1];
						BigDecimal polSeq = new BigDecimal(splitPol[0]);
						// pod
						String PodwithSeq = (bookingRequest.get(i)).getPod();
						String[] splitPod = PodwithSeq.split("-");
						pod = splitPod[1];
						String bookingDetailId = generateBookingDetailNo(pol, pod);
						BigDecimal podSeq = new BigDecimal(splitPod[0]);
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
						int flexi = (bookingRequest.get(i)).getFlexi();
						int totTues = (bookingRequest.get(i)).getTotTues();
						int weight = (bookingRequest.get(i)).getWeight();
						int oogsl = (bookingRequest.get(i)).getOogsl();
						String remarks = (bookingRequest.get(i)).getRemarks();
						int wo = (bookingRequest.get(i)).getWo();
						String woNum = String.valueOf(wo);
						IM51 = (bookingRequest.get(i)).getIm51();
						stack = (bookingRequest.get(i).getStackCode());
						String inCharge = (bookingRequest.get(i).getImCharge());
						String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
						String invoiceTo = getpayerToCode(invoiceToShort);
						String shipment = (bookingRequest.get(i).getShipment());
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
						Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, slot, subSlot, m20, m40, m45, d20, d40,
								d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi, totTues, weight, oogsl,
								remarks, woNum, IM51, stack, inCharge, invoiceTo, shipment, "P", shipper, "e016", polSeq, podSeq };
						int rowDtl = jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramsDtl, typesDtl);
						quotation = checkifQuotationExists(mlo, pol, pod);
					} else {

					}
				}
				isAdded = true;

				if (isAdded) {

					objbookingRequestEdit = editBookingRequest(bookingRequestNo);

				}
				objbookingRequestEdit.setSuccess(true);
			} else {
				bookingAvail = false;
				objbookingRequestEdit.setMessage("Duplicate booking not allowed");
				objbookingRequestEdit.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception " + e);
		}
		return objbookingRequestEdit;
	}

	private boolean checkifBookingAvail(String mlo, String pol, String pod, String slot, String stack, String voyageNo, int IM51) {
		boolean bookingAvail = false;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		Integer isAvail = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.CheeckIfBookingAvail,
				new Object[] { mlo, pol, pod, slot, stack, voyageNo }, Integer.class);

		if (isAvail >= 1) {
			Integer imcoValue = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.getImco, new Object[] { mlo, pol, pod, slot, stack, voyageNo },
					Integer.class);
			if (imcoValue == 0) {
				bookingAvail = true;
			} else if (imcoValue == 1) {
				Integer im = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.getIm, new Object[] { mlo, pol, pod, slot, stack, voyageNo },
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

	private boolean checkifQuotationExists(String mlo, String pol, String pod) throws CustomException {
		boolean checkquotation = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> quotation_no = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_QUOTATION, new Object[] { mlo, pol, pod });
		if (quotation_no.size() == 0) {
			checkquotation = false;

		}
		return checkquotation;

	}

	public String getpayerToCode(String invoiceToShort) {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_invoiceCode, new Object[] { invoiceToShort });
			for (Map row : rows) {
				invoiceToShort = String.valueOf(row.get("invoiceTo"));
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in invoiceToShort", sqle);
		}

		return invoiceToShort;

	}

	public String getShort(String invoiceToCode) {
		String shortName = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_invoiceShort, new Object[] { invoiceToCode });
			for (Map row : rows) {
				shortName = String.valueOf(row.get("invoiceToShort"));
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in invoiceToCode", sqle);
		}

		return shortName;

	}

	public String getslotId(String slotShortName) {

		String slotId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_SlOT_CODE, new Object[] { slotShortName });
			slotId = (String) bookingReq.get("mlo_CODE");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotId;

	}

	public String getslotShort(String slotCode) {

		String slotShort = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_SLOT_SHORT, new Object[] { slotCode });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotShort;

	}

	public String generateBookingRequestNo() {

		String bookingRequestNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_BOOKING_REQUEST_ROWID);
			bookingRequestNoValue = (String) bookingReq.get("BookingRequestId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);
		}
		return bookingRequestNoValue;
	}

	public String generateBookingDetailNo(String pol,String pod) {

		String bookingDetailNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_BOOKING_DETAIL_ROWID,new Object[]{pol, pod});

			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingDetailId", sqle);
		}
		return bookingDetailNoValue;
	}

	public String getMloId(String mloName) {

		String mloId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_mloid + "'" + mloName + "'");
			mloId = (String) bookingReq.get("mlo_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in mloId", sqle);
		}

		return mloId;

	}

	@Override
	public boolean deleteBookingRequest(String bookingDetailId) throws Exception {
		boolean isDeleted = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int value = jdbcTemplate.update(ShiftBookingQueryUtil.DELETE_BOOKING_REQUEST_DETAIL_INFO, bookingDetailId);
			if (value != 0) {
				isDeleted = true;
			}
			/*
			 * List<Map<String, Object>> bookingDetailId =
			 * jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_BKId,
			 * bookingRequestId); or (Map row : bookingDetailId) { detailId =
			 * (String) row.get("BOOK_DTL_ID");System.out.println("detailId");
			 * System.out.println(detailId); int rowDetail =
			 * jdbcTemplate.update(
			 * ShiftBookingQueryUtil.DELETE_BOOKING_REQUEST_DETAIL_INFO,
			 * detailId); }
			 * 
			 * int rowHeader = jdbcTemplate.update(ShiftBookingQueryUtil.
			 * DELETE_BOOKING_REQUEST_HEADER_INFO, bookingRequestId);
			 */

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
			throw new CustomException(ShiftBookingMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}
		return isDeleted;
	}

	@Override
	public ShiftBookingResultBean editBookingRequest(String bookingRequestId) throws CustomException {
		ShiftBookingResultBean objResultbean = new ShiftBookingResultBean();
		// ShiftBookingDTO objbookingRequest = new ShiftBookingDTO();
		ShiftBookingDetail bookingRequestHeader = new ShiftBookingDetail();
		List<ShiftBooking> bookingRequest = new ArrayList<>();
		try {
			int polwithSeq = 0;
			int podwithSeq = 0;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.EDIT_BOOKING_REQUEST + "'" + bookingRequestId + "'");
			for (Map row : rows) {
				ShiftBooking bookingRequestBean = new ShiftBooking();
				bookingRequestHeader.setBookingRequestNo(bookingRequestId);
				bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
				bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
				bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
				bookingRequestHeader.setSectorId((String) row.get("sector_id"));
				bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
				String polname = (String) row.get("POL");
				polwithSeq = ((BigDecimal) row.get("POLSEQ")).intValue();
				/*
				 * if (row.get("POLSEQ ") != null) { polwithSeq = ((BigDecimal)
				 * row.get("POLSEQ")).intValue();
				 * 
				 * }
				 */
				bookingRequestBean.setPol(polwithSeq + "-" + polname);
				bookingRequestBean.setPolSequence(polwithSeq);
				String podname = (String) row.get("POD");
				/*
				 * if (row.get("podseq ") != null) {
				 * 
				 * podwithSeq = ((BigDecimal) row.get("podseq")).intValue();
				 * 
				 * }
				 */
				podwithSeq = ((BigDecimal) row.get("PODSEQ")).intValue();
				bookingRequestBean.setPodSequence(podwithSeq);
				bookingRequestBean.setPod(podwithSeq + "-" + podname);
				bookingRequestBean.setSlot((String) row.get("slot"));
				String slot = (String) row.get("slot");
				String slotShort = getslotShort(slot);
				bookingRequestBean.setSlotShortName((slotShort));

				bookingRequestBean.setSlot((String) row.get("SUBSLOT"));
				String subslot = (String) row.get("SUBSLOT");
				String subslotShort = getslotShort(subslot);
				bookingRequestBean.setSubslotShortName((subslotShort));
				bookingRequestBean.setM20(((BigDecimal) row.get("m20")).intValue());
				bookingRequestBean.setM40(((BigDecimal) row.get("m40")).intValue());
				bookingRequestBean.setM45(((BigDecimal) row.get("m45")).intValue());
				bookingRequestBean.setD20(((BigDecimal) row.get("d20")).intValue());
				bookingRequestBean.setD40(((BigDecimal) row.get("d40")).intValue());
				bookingRequestBean.setD45(((BigDecimal) row.get("d45")).intValue());
				bookingRequestBean.setR20(((BigDecimal) row.get("r20")).intValue());
				bookingRequestBean.setR40(((BigDecimal) row.get("r40")).intValue());
				bookingRequestBean.setOog20(((BigDecimal) row.get("oog20")).intValue());
				bookingRequestBean.setOog40(((BigDecimal) row.get("oog40")).intValue());
				bookingRequestBean.setRi20(((BigDecimal) row.get("ri20")).intValue());
				bookingRequestBean.setRi40(((BigDecimal) row.get("ri40")).intValue());
				bookingRequestBean.setMh40(((BigDecimal) row.get("mh40")).intValue());
				bookingRequestBean.setDh40(((BigDecimal) row.get("dh40")).intValue());
				bookingRequestBean.setRh40(((BigDecimal) row.get("rh40")).intValue());
				bookingRequestBean.setDi20(((BigDecimal) row.get("di20")).intValue());
				bookingRequestBean.setDi40(((BigDecimal) row.get("di40")).intValue());
				bookingRequestBean.setMi20(((BigDecimal) row.get("mi20")).intValue());
				bookingRequestBean.setMi40(((BigDecimal) row.get("mi40")).intValue());
				bookingRequestBean.setFlexi(((BigDecimal) row.get("flexi")).intValue());
				bookingRequestBean.setTotTues(((BigDecimal) row.get("total_tues")).intValue());
				bookingRequestBean.setWeight(((BigDecimal) row.get("weight")).intValue());
				bookingRequestBean.setOogsl(((BigDecimal) row.get("oog_slot_loss")).intValue());
				bookingRequestBean.setRemarks(((String) row.get("remarks")));
				bookingRequestBean.setWo(((BigDecimal) row.get("wo_no")).intValue());
				// String im51Val = (String) row.get("IM51");
				bookingRequestBean.setIm51(((BigDecimal) row.get("IM51")).intValue());
				/*
				 * if (row.get("oog_slot_loss ") != null) {
				 * bookingRequestBean.setOogsl(((BigDecimal)
				 * row.get("oog_slot_loss")).intValue()); }
				 * bookingRequestBean.setRemarks(((String) row.get("remarks")));
				 * if (row.get("IM51 ") != null) { String im51Val = (String)
				 * row.get("IM51");
				 * bookingRequestBean.setIm51(Integer.parseInt(im51Val)); }
				 */
				bookingRequestBean.setStackCode(((String) row.get("STACK")));
				bookingRequestBean.setImCharge(((String) row.get("IMCHARGE")));
				bookingRequestBean.setInvoiceTo(((String) row.get("INVOICE_TO")));

				String invoiceToCode = (String) row.get("INVOICE_TO");
				String invoiceToShort = getShort(invoiceToCode);
				bookingRequestBean.setInvoiceToShort(invoiceToShort);
				bookingRequestBean.setShipment(((String) row.get("SHIPMENT")));
				bookingRequestBean.setBookingDetailId((String) row.get("bookingDetailId"));

				bookingRequestHeader.setisEdit(true);

				String vesselcapacity = getvesselcapacity(bookingRequestHeader.getVesselId(), bookingRequestHeader.getSectorId());
				bookingRequestHeader.setVesselCapacity(vesselcapacity);

				String mlo = (String) row.get("MLO_SHORT_NAME");
				String mloCode = getMloId(mlo);
				boolean quotation = checkifQuotationExists(mloCode, polname, podname);
				bookingRequestBean.setQuotation(quotation);

				bookingRequest.add(bookingRequestBean);
			}

			/*
			 * objbookingRequest.setShiftBookingHeader(bookingRequestHeader);
			 * objbookingRequest.setBookingRequest(bookingRequest);
			 */
			objResultbean.setShiftBookingHeader(bookingRequestHeader);
			objResultbean.setShiftBooking(bookingRequest);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Booking Request", e);
			throw new CustomException(ShiftBookingMsgUtil.ERROR_DELETE_BOOKINGREQUEST);
		}
		return objResultbean;
	}

	@Override
	public boolean updateBookingRequest(ShiftBookingDTO bookingRequestData) {
		boolean isUpdated = false;
		ShiftBookingDetail bookingRequestHeader = bookingRequestData.getShiftBookingHeader();
		List<ShiftBooking> bookingRequest = bookingRequestData.getShiftBooking();
		try {

			String bookingRequestNo = bookingRequestHeader.getBookingRequestNo();
			String bookingDate = bookingRequestHeader.getBookReqDt();
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
			String vesselId = bookingRequestHeader.getVesselId();
			String voyageNo = bookingRequestHeader.getVoyageNo();
			String serviceId = bookingRequestHeader.getSectorId();
			// String sectorCode = getservicecode(serviceName);
			int[] types = new int[] { Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, };
			Object[] params = new Object[] { timeStampDate, vesselId, voyageNo, serviceId, bookingRequestNo };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(ShiftBookingQueryUtil.UPADTE_BOOKING_REQUEST_HEADER, params, types);
			for (int i = 0; i < bookingRequest.size(); i++) {
				boolean isAvailableDetail = isEditBookingRequestDetailExist(bookingRequestNo);
				if (isAvailableDetail) {

					String bookingDetailId = (bookingRequest.get(i)).getBookingDetailId();
					if (bookingDetailId != null && !bookingDetailId.equalsIgnoreCase("")) {
						String mloName = (bookingRequest.get(i)).getMlo();
						if (mloName != null && mloName != "") {
							String mlo = getMloId(mloName);
							// String slotName =
							// (bookingRequest.get(i)).getSlot();
							String sublotShortName = (bookingRequest.get(i)).getSubslotShortName();
							String slotShortName = (bookingRequest.get(i)).getSlotShortName();
							String slot = getslotId(slotShortName);
							String subSlot = getslotId(sublotShortName);
							// pol
							String PolwithSeq = (bookingRequest.get(i)).getPol();
							String[] splitPol = PolwithSeq.split("-");
							String pol = splitPol[1];
							BigDecimal polSeq = new BigDecimal(splitPol[0]);
							// pod
							String PodwithSeq = (bookingRequest.get(i)).getPod();
							String[] splitPod = PodwithSeq.split("-");
							String pod = splitPod[1];
							BigDecimal podSeq = new BigDecimal(splitPod[0]);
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
							int flexi = (bookingRequest.get(i)).getFlexi();
							int totTues = (bookingRequest.get(i)).getTotTues();
							int weight = (bookingRequest.get(i)).getWeight();
							int oogsl = 0;
							if (bookingRequest.get(i).getOogsl() != null) {

								oogsl = (bookingRequest.get(i)).getOogsl();
							} else {
								oogsl = 0;
							}

							String remarks = (bookingRequest.get(i)).getRemarks();
							int wo = (bookingRequest.get(i)).getWo();
							String woNum = String.valueOf(wo);
							int IM51 = (bookingRequest.get(i)).getIm51();
							String stack = (bookingRequest.get(i).getStackCode());
							String inCharge = (bookingRequest.get(i).getImCharge());
							String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
							String invoiceTo = getpayerToCode(invoiceToShort);
							String shipment = (bookingRequest.get(i).getShipment());
							String shipper;
							if ("BA1000".equals(slot))
								shipper = mlo;
							else
								shipper = slot;

							Object[] paramsDtl = new Object[] { mlo, pol, pod, slot, subSlot, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40,
									ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi, totTues, weight, oogsl, remarks, woNum, IM51, stack,
									inCharge, invoiceTo, shipment, shipper, polSeq, podSeq, bookingDetailId };
							int rowDtl = jdbcTemplate.update(ShiftBookingQueryUtil.UPDATE_BOOKING_REQUEST_DETAIL, paramsDtl);
						}

					} else {
						
						String mloName = (bookingRequest.get(i)).getMlo();
						if (mloName != null && mloName != "") {
							String mlo = getMloId(mloName);
							String slotName = (bookingRequest.get(i)).getSlotShortName();
							String slotshortName = (bookingRequest.get(i)).getSubslotShortName();
							String slot = getslotId(slotName);
							String subSlot = getslotId(slotshortName);
							// String slot = getslotId(slotName);
							// pol
							String PolwithSeq = (bookingRequest.get(i)).getPol();
							String[] splitPol = PolwithSeq.split("-");
							String pol = splitPol[1];
							BigDecimal polSeq = new BigDecimal(splitPol[0]);
							// pod
							String PodwithSeq = (bookingRequest.get(i)).getPod();
							String[] splitPod = PodwithSeq.split("-");
							String pod = splitPod[1];
							bookingDetailId = generateBookingDetailNo(pol, pod);
							BigDecimal podSeq = new BigDecimal(splitPol[0]);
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
							int flexi = (bookingRequest.get(i)).getFlexi();
							int totTues = (bookingRequest.get(i)).getTotTues();
							int weight = (bookingRequest.get(i)).getWeight();
							int oogsl = (bookingRequest.get(i)).getOogsl();
							String remarks = (bookingRequest.get(i)).getRemarks();
							int wo = (bookingRequest.get(i)).getWo();
							String woNum = String.valueOf(wo);
							int IM51 = (bookingRequest.get(i)).getIm51();
							String stack = (bookingRequest.get(i).getStackCode());
							String inCharge = (bookingRequest.get(i).getImCharge());
							String invoiceToShort = (bookingRequest.get(i).getInvoiceToShort());
							String invoiceTo = getpayerToCode(invoiceToShort);
							String shipment = (bookingRequest.get(i).getShipment());
							String shipper;
							if ("BA1000".equals(slotName))
								shipper = mlo;
							else
								shipper = slotName;

							int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
									Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,
									Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
									Types.INTEGER };
							Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, slot, subSlot, m20, m40, m45, d20,
									d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi, totTues, weight,
									oogsl, remarks, woNum, IM51, stack, inCharge, invoiceTo, shipment, "P", shipper, "e016", polSeq, podSeq };
							int rowDtl = jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramsDtl, typesDtl);

						}
						isUpdated = true;

					}
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error in Update Booking Request", e);
			try {
				throw new CustomException(ShiftBookingMsgUtil.ERROR_UPDATE_BOOKING);
			} catch (CustomException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		return isUpdated;
	}

	public boolean isEditBookingRequestDetailExist(String bookingRequestNo) {
		boolean isAvailable = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String upperbookingRequest = bookingRequestNo.toUpperCase();
		try {
			int rows = jdbcTemplate.queryForInt(ShiftBookingQueryUtil.IS_AVILABLE_BOOKING_DETAIL + "'" + upperbookingRequest + "'");

			if (rows >= 1)
				isAvailable = true;
			else
				isAvailable = false;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return isAvailable;

	}

	@Override
	public List getPriorityLoading(String vesselId, String sectorId, String bookingReqDt) throws Exception {

		String serviceId = "";
		List<ShiftBookingDetail> priorityList = null;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GETSERVICEID, new Object[] { sectorId, vesselId });

			for (Map row : rows) {
				serviceId = String.valueOf(row.get("SERVICE_ID"));
			}

			if (serviceId != "") {
				priorityList = jdbcTemplate.query(ShiftBookingQueryUtil.GETPRIORITYLOADING, new BeanPropertyRowMapper<>(
						ShiftBookingDetail.class), new Object[] { serviceId, bookingReqDt, bookingReqDt });
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return priorityList;

	}

	@Override
	public List getAllocationTeus(String vesselId, String sectorId, String bookingReqDt) throws Exception {

		String serviceId = "";
		List<ShiftBookingDetail> allocationList = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GETSERVICEID, new Object[] { sectorId, vesselId });

			for (Map row : rows) {
				serviceId = String.valueOf(row.get("SERVICE_ID"));
			}

			if (serviceId != "") {
				allocationList = jdbcTemplate.query(ShiftBookingQueryUtil.GETALLOCATIONTEUS, new BeanPropertyRowMapper<>(
						ShiftBookingDetail.class), new Object[] { serviceId, bookingReqDt, bookingReqDt });
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return allocationList;
	}

	@Override
	public String fetchvesselcapacity(String pol, String pod, String VoyageId) {
		String vesselCapacity = "", portSequence = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GETVESSELCAPACITY, new Object[] { VoyageId, pol, pod });
			for (Map row : rows1) {
				vesselCapacity = String.valueOf(row.get("avaialable"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel capacity", e);
		}
		return vesselCapacity;

	}

	@Override
	public List getstack() {
		List stackList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_STACK);

			for (Map row : rows) {
				ShiftBooking bean = new ShiftBooking();
				bean.setStackCode((String) row.get("code"));
				bean.setStackDescription((String) row.get("description"));
				stackList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return stackList;
	}

	@Override
	public List fetchpayerCode(String mloShortName) {
		List payerList = new ArrayList();
		String mloCode = getMloId(mloShortName);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.PAYER_CODE, new Object[] { mloCode });

			for (Map row : rows) {
				ShiftBooking bean = new ShiftBooking();
				bean.setInvoiceTo((String) row.get("payer_id"));
				String invoiceToCode = (String) row.get("payer_id");
				String invoiceshort = getShort(invoiceToCode);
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
	public void uploadFile(MultipartFile file) {
		ArrayList<ShiftBooking> lbookingRequest = new ArrayList<>();
		ShiftBookingDetail objheader = new ShiftBookingDetail();
		ShiftBooking objbooking;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
		Sheet sheet = null;
		Row row;
		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				sheet = workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				sheet = workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else {
				System.out.println("Not a valid file format");
			}

			int rowCnt = 0;
			/*
			 * row = sheet.getRow(0); Cell bookingDate = row.getCell((short) 1);
			 * bookingDate.getStringCellValue();
			 * objheader.setBookReqDt(bookingDate.getStringCellValue());
			 */
			row = sheet.getRow(0);
			Cell vesselName = row.getCell((short) 1);
			vesselName.getStringCellValue();
			System.out.println("vesselName" + vesselName);
			objheader.setVesselName(vesselName.getStringCellValue());
			row = sheet.getRow(1);
			Cell voyageName = row.getCell((short) 1);
			voyageName.getStringCellValue();
			objheader.setVoyageNo(voyageName.getStringCellValue());
			row = sheet.getRow(2);
			Cell sector = row.getCell((short) 1);
			sector.getStringCellValue();
			objheader.setSectorName(sector.getStringCellValue());
			while (rowIterator.hasNext()) {
				row = rowIterator.next();
				rowCnt += 1;
				if (rowCnt > 4) {
					Iterator<Cell> cellIterator = row.cellIterator();
					objbooking = new ShiftBooking();
					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();
						switch (cell.getCellType()) {
						case Cell.CELL_TYPE_STRING:
							if (cell.getColumnIndex() == 0) {
								objbooking.setMlo(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 1) {
								objbooking.setPol(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 2) {
								objbooking.setPod(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 3) {
								objbooking.setSlot(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 28) {
								objbooking.setRemarks(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 30) {
								objbooking.setStackCode(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 31) {
								objbooking.setImCharge(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 32) {
								objbooking.setInvoiceTo(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 33) {
								objbooking.setShipment(cell.getStringCellValue().trim());
							}
							break;
						case Cell.CELL_TYPE_NUMERIC:
							if (cell.getColumnIndex() == 4) {
								objbooking.setM20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 5) {
								objbooking.setM40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 6) {
								objbooking.setM45((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 7) {
								objbooking.setD20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 8) {
								objbooking.setD40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 9) {
								objbooking.setD45((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 10) {
								objbooking.setR20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 11) {
								objbooking.setR40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 12) {
								objbooking.setOog20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 13) {
								objbooking.setOog40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 14) {
								objbooking.setRi20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 15) {
								objbooking.setRi40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 16) {
								objbooking.setMh40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 17) {
								objbooking.setDh40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 18) {
								objbooking.setRh40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 19) {
								objbooking.setDi20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 20) {
								objbooking.setDi40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 21) {
								objbooking.setMi20((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 22) {
								objbooking.setMi40((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 23) {
								objbooking.setFlexi((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 24) {
								objbooking.setIm51((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 25) {
								objbooking.setTotTues((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 26) {
								objbooking.setWeight((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 27) {
								objbooking.setOogsl((int) cell.getNumericCellValue());
							} else if (cell.getColumnIndex() == 29) {
								objbooking.setWo((int) cell.getNumericCellValue());
							}

							break;
						}
					}

					lbookingRequest.add(objbooking);

				}
				objheader.setBookingExcel(lbookingRequest);
			}
			exportDataToDB(objheader);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void exportDataToDB(ShiftBookingDetail objheader) {

		List<ShiftBooking> bookingRequest = objheader.getBookingExcel();
		try {
			String bookingDate = "25/08/2015";
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(bookingDate);
			java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
			String bookingRequestNo = generateBookingRequestNo();
			String type = "BOOKING";
			String mode = "A";
			/* String bookingDate = "2015-08-25 00:00:00.0"; */
			String vesselName = objheader.getVesselName();
			String voyageNo = objheader.getVoyageNo();
			String vesselCode = getvesselCode(vesselName);
			String serviceId = objheader.getSectorName();
			// String sectorCode = getservicecode(serviceName);
			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR };
			Object[] params = new Object[] { bookingRequestNo, timeStampDate, vesselCode, voyageNo, serviceId, type, mode, "e004" };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_BOOKING_REQUEST_HEADER, params, types);
			for (int i = 0; i < objheader.getBookingExcel().size(); i++) {
				
				String mloName = (bookingRequest.get(i)).getMlo();
				if (mloName != null && mloName != "") {
					String mlo = getMloId(mloName);
					String slotCode = (bookingRequest.get(i)).getSlot();
					String slot = getslotId(slotCode);
					// pol
					String PolwithSeq = (bookingRequest.get(i)).getPol();
					String[] splitPol = PolwithSeq.split("-");
					String pol = splitPol[1];
					BigDecimal polSeq = new BigDecimal(splitPol[0]);
					// pod
					String PodwithSeq = (bookingRequest.get(i)).getPod();
					String[] splitPod = PodwithSeq.split("-");
					String pod = splitPod[1];
					String bookingDetailId = generateBookingDetailNo(pol, pod);
					BigDecimal podSeq = new BigDecimal(splitPol[0]);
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
					int flexi = (bookingRequest.get(i)).getFlexi();
					int totTues = (bookingRequest.get(i)).getTotTues();
					int weight = (bookingRequest.get(i)).getWeight();
					int oogsl = (bookingRequest.get(i)).getOogsl();
					String remarks = (bookingRequest.get(i)).getRemarks();
					int wo = (bookingRequest.get(i)).getWo();
					String woNum = String.valueOf(wo);
					int IM51 = (bookingRequest.get(i)).getIm51();
					String stack = (bookingRequest.get(i).getStackCode());
					String inCharge = (bookingRequest.get(i).getImCharge());
					String invoiceTo = (bookingRequest.get(i).getInvoiceTo());
					String shipment = (bookingRequest.get(i).getShipment());
					String shipper;
					if ("BA1000".equals(slotCode))
						shipper = mlo;
					else
						shipper = slotCode;
					int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR,
							Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.VARCHAR, Types.INTEGER, Types.INTEGER };
					Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, slotCode, m20, m40, m45, d20, d40, d45,
							r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi, totTues, weight, oogsl, remarks,
							woNum, IM51, stack, inCharge, invoiceTo, shipment, "P", shipper, "e016", polSeq, podSeq };
					int rowDtl = jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramsDtl, typesDtl);
				} else {

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getvesselCode(String vesselName) {

		String vesselId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_VESSEL_CODE, new Object[] { vesselName });
			vesselId = (String) bookingReq.get("VESSEL_CODE");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in vesselId", sqle);
		}

		return vesselId;

	}

	@Override
	public ShiftBookingResultBean getMoves(ShiftBookingMovesBean movesObj) {
		ShiftBookingResultBean obj = new ShiftBookingResultBean();
		List<String> portsList = movesObj.getPolListhands();
		String voyageNo = movesObj.getVoyageNo();
		Map movesMap = new HashMap<String, List<Integer>>();
		movesMap.put("portIds", portsList);
		movesMap.put("voyageNo", voyageNo);
		List<Map<String, Object>> deptIdRows = namedParameterJdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TOTAL_MOVES, movesMap);
		obj.setMovescal(deptIdRows);

		return obj;
	}

	@Override
	public List<SelectivityBean> getInvoicePolList(String voyageId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List polList = new ArrayList();
			String polseqc, polc, concat;
			
			List<Map<String, Object>> rows;
			if(userDetails.isAgent() && userDetails.getUserPortStr()!=null && !userDetails.getUserPortStr().isEmpty()){
				 rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getPollist_Agent+" and d.POL in ("+userDetails.getUserPortStr()+") order by d.POLSEQ ", voyageId);
			}else{
				rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getPollist, voyageId);
			}
//			if (userDetails.getUserId().equalsIgnoreCase("E430")) {
//				 rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getPollist_NIYATI, voyageId);
//			} else {
//				 rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getPollist, voyageId);
//			}
			System.out.println("List Size pol " + rows.size());
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				polseqc = row.get("POL").toString();
				polc = row.get("POLSEQ").toString();
				concat = polseqc + '-' + polc;
				objbean.setId(concat);
				objbean.setText(concat);

				polList.add(objbean);
			}
			return polList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getVoyagePortPol(ShiftBookingHeader shiftBooking) throws CustomException {
		List<SelectivityBean> voyagePortList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (shiftBooking.getVoyageId().equals(shiftBooking.getVoyageIdTo())) {
				if(userDetails.isAgent() && userDetails.getUserPortStr()!=null && !userDetails.getUserPortStr().isEmpty()){
					voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_PORT_SEQ_Agent+" and port_code in ("+userDetails.getUserPortStr()+") order by port_sequence ", new Object[] { shiftBooking.getVoyageIdTo() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				}else{
					voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_PORT_SEQ, new Object[] { shiftBooking.getVoyageIdTo() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				}
//				if (userDetails.getUserId().equalsIgnoreCase("E430")) {
//					voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_PORT_SEQ_NIYATI, new Object[] { shiftBooking.getVoyageIdTo() },
//							new BeanPropertyRowMapper<>(SelectivityBean.class));
//				} else {
//					voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_PORT_SEQ, new Object[] { shiftBooking.getVoyageIdTo() },
//							new BeanPropertyRowMapper<>(SelectivityBean.class));					
//				}
			} else {
				if (shiftBooking.getPol() != null && !shiftBooking.getPol().trim().isEmpty()) {
					String polArr[] = shiftBooking.getPol().split("-");
					if(userDetails.isAgent() && userDetails.getUserPortStr()!=null && !userDetails.getUserPortStr().isEmpty()){
						voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_SINGLE_PORT_Agent+" and port_code in ("+userDetails.getUserPortStr()+"))  ", new Object[] { shiftBooking.getVoyageIdTo(),polArr[0] },
								new BeanPropertyRowMapper<>(SelectivityBean.class));
					}else{
						voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_SINGLE_PORT, new Object[] { polArr[0],shiftBooking.getVoyageIdTo() },
								new BeanPropertyRowMapper<>(SelectivityBean.class));
					}
//					if (userDetails.getUserId().equalsIgnoreCase("E430")) {
//						voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_SINGLE_PORT_NIYATI,
//								new Object[] { polArr[0], shiftBooking.getVoyageIdTo() }, new BeanPropertyRowMapper<>(
//										SelectivityBean.class));
//					} else {
//						voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_SINGLE_PORT,
//								new Object[] { polArr[0], shiftBooking.getVoyageIdTo() }, new BeanPropertyRowMapper<>(
//										SelectivityBean.class));				
//					}
				}
			}

			return voyagePortList;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getVoyagePortPod(ShiftBookingHeader shiftBooking) throws CustomException {
		List<SelectivityBean> voyagePortList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (shiftBooking.getVoyageId().equals(shiftBooking.getVoyageIdTo())) {
				voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_PORT_SEQ, new Object[] { shiftBooking.getVoyageIdTo() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			} else {
				if (shiftBooking.getPod() != null && !shiftBooking.getPod().trim().isEmpty()) {
					String polArr[] = shiftBooking.getPod().split("-");
					voyagePortList = jdbcTemplate.query(ShiftBookingQueryUtil.GET_SINGLE_PORT,
							new Object[] { polArr[0], shiftBooking.getVoyageIdTo() }, new BeanPropertyRowMapper<>(
									SelectivityBean.class));
				}
			}

			return voyagePortList;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoicePodList(String voyageId) throws CustomException {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List podList = new ArrayList();
			String podseqc, podc, concat;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getPodlist, voyageId);
			System.out.println("List Size pod" + rows.size());
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				podseqc = row.get("POD").toString();
				podc = row.get("PODSEQ").toString();
				concat = podseqc + '-' + podc;
				objbean.setId(concat);
				objbean.setText(concat);

				podList.add(objbean);
			}
			return podList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoicefPodList(String voyageId) throws CustomException {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List podList = new ArrayList();
			String fpod, podc, concat;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getfPodlist, voyageId);
			System.out.println("List Size pod" + rows.size());
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				fpod = row.get("FPOD").toString();

				objbean.setId(fpod);
				objbean.setText(fpod);

				podList.add(objbean);
			}
			return podList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List slotList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getslotlist, voyageId);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				objbean.setId(row.get("SLOT").toString());
				objbean.setText(row.get("mlo_short_name").toString());
				slotList.add(objbean);
			}
			return slotList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public List<SelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List customerList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.getcustomerlist, voyageId);
			SelectivityBean objbean = null;
			for (Map<String, Object> row : rows) {
				objbean = new SelectivityBean();
				objbean.setId(row.get("mlo_short_name").toString());
				objbean.setText(row.get("mlo_short_name").toString());
				customerList.add(objbean);
			}
			return customerList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	

	@Override
	public ShiftBookingResultBean doShiftwoArrDpt(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		ShiftBookingResultBean shiftBookingResultBean = new ShiftBookingResultBean();
		Connection connection = null;
		String message="";
		try {
			List<BookingRequest> bookReqDtlList = new ArrayList<>();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();
			connection.setAutoCommit(false);
			// List objList = (ArrayList) obj;
			// HashMap lhm1 = (HashMap) objList.get(0);
			// String bookReqIdFrm = lhm1.get("bookingReqId").toString();
			// String voyageTo = lhm1.get("voyageIdTo").toString();
			// String vesselTo = lhm1.get("vesselCodeTo").toString();
			// System.out.println("vessel: " + vesselTo);
			// String slotTo = lhm1.get("sectorTo").toString();
			// String polTo =
			// CommonExcelUtils.checkEmptyString(lhm1.get("polTo").toString().trim());
			// String podTo =
			// CommonExcelUtils.checkEmptyString(lhm1.get("podTo").toString().trim());
			// String fpodTo =
			// CommonExcelUtils.checkEmptyString(lhm1.get("fpodTo").toString().trim());

			String bookReqIdFrm = shiftBookingObj.getShiftBookingDetails().get(0).getBookingRequestNo();
			String voyageTo = shiftBookingObj.getVoyageIdTo();
			String vesselTo = shiftBookingObj.getVesselCodeTo();
			String polTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPolTo());
			String podTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPodTo());
			String fpodTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getFpodTo());

			String polFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPol());
			String podFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPod());
			String fpodFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getFpod());
			String exvoyage = CommonExcelUtils.checkEmptyString(shiftBookingObj.getExvoyage());

			System.out.println(fpodTo);
			int polSeqTo = 0;
			int podSeqTo = 0;
			int polSeqFrm = 0;
			int podSeqFrm = 0;
			String voyageSplit[] = getStringSplit1(voyageTo);
			vesselTo = voyageSplit[0];

			if (!("").equals(polTo)) {
				String pollist[] = getStringSplit1(polTo);
				polSeqTo = Integer.parseInt(pollist[1]);
				polTo = pollist[0];
			}

			if (!("").equals(podTo)) {
				String podlist[] = getStringSplit1(podTo);
				podSeqTo = Integer.parseInt(podlist[1]);
				podTo = podlist[0];
			}

			if (!("").equals(polFrm)) {
				String polFrmlist[] = getStringSplit1(polFrm);
				polSeqFrm = Integer.parseInt(polFrmlist[1]);
				polFrm = polFrmlist[0];
			}

			if (!("").equals(podFrm)) {
				String podFrmlist[] = getStringSplit1(podFrm);
				podSeqFrm = Integer.parseInt(podFrmlist[1]);
				podFrm = podFrmlist[0];
			}
			
			Integer vah_count = 0,vdh_count=0;
			List<Map<String, Object>> rowsss = jdbcTemplate.queryForList(BookingRequestQueryUtil.check_vessel_departure_exist(voyageTo, String.valueOf(polSeqTo),polTo ));
			for (Map row : rowsss) {
				vah_count = Integer.parseInt(String.valueOf(row.get("vah_count")));
				vdh_count = Integer.parseInt(String.valueOf(row.get("vdh_count")));
			}
			
			// Removing transhipment assigned bookings
			
			List<String> unshiftedBookings = new ArrayList<>();
			Iterator<ShiftBookingDetail> iterator = shiftBookingObj.getShiftBookingDetails().iterator();

			while (iterator.hasNext()) {
			    ShiftBookingDetail bookingDetail = iterator.next();
			    
			    Integer transDetailCount = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.GET_TRANS_DETAIL_COUNT, new Object[]{bookingDetail.getBookingDetailId()}, Integer.class);
			    
			    Integer transAssignedCount = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.GET_TRANS_ASSIGNED_COUNT, new Object[]{bookingDetail.getBookingDetailId()}, Integer.class);

			    if (transDetailCount > 0 && transAssignedCount > 0 && podTo.equals(fpodTo)) {
			        unshiftedBookings.add(bookingDetail.getBookingDetailId());
			        iterator.remove();
			    }
			}
			
			if(shiftBookingObj.getShiftBookingDetails().size() == 0) {
				shiftBookingResultBean.setSuccess(false);
				message = String.join(", ", unshiftedBookings) + " Not Shifted. Because assigned to other Bookings!";
				throw new CustomException(message);
			}

			String bookReqIdTo = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.getReqId, new Object[] { vesselTo, voyageTo });
			for (Map row : rows) {
				bookReqIdTo = String.valueOf(row.get("BOOK_REQ_ID"));
			}
			Map sectorMap = jdbcTemplate.queryForMap(ShiftBookingQueryUtil.GET_SECTOR_ID, voyageTo);
			String sectorCode = (String) sectorMap.get("sector_id");
			// List<String> duplicateBookReqLsit =
			// checkDuplicateBookReq(bookReqIdTo, objList, polTo, podTo,
			// polSeqTo, podSeqTo);
			// if (duplicateBookReqLsit.size() == 0) {
			if (!StringUtils.isEmpty(bookReqIdTo)) {
				System.out.println("Book request hdr Exists=" + bookReqIdTo);
				BookingRequestHeader bookingReqHdr = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.bookingDetails, new Object[] { bookReqIdFrm },
						new BeanPropertyRowMapper<>(BookingRequestHeader.class));

				List<BookingRequest> bookingReqDtlList = bookingRequestDAO.editBookingRequest(bookReqIdTo, false, null,0).getBookingRequest();
				String remarks = "";

				for (int i = 0; i < shiftBookingObj.getShiftBookingDetails().size(); i++) {
					ShiftBookingDetail shiftBookingDtl = shiftBookingObj.getShiftBookingDetails().get(i);
					remarks = "";
					if (shiftBookingDtl.getRemarks() != null)
						remarks = CommonExcelUtils.checkEmptyString(shiftBookingDtl.getRemarks());
					String bookReqIdFrm1 = shiftBookingDtl.getBookingRequestNo();
					String bookDtlIdFrm1 = shiftBookingDtl.getBookingDetailId();
					/*remarks += " Shift booking: " + shiftBookingObj.getVoyageId() + " POL:" + shiftBookingObj.getPol() + " POD:"
							+ shiftBookingObj.getPod();*/
                    shiftBookingDtl.setRemarks(remarks);
					// updateBookings(bookDtlIdFrm1, remarks, bookReqIdTo, polTo,
					// polSeqTo, podTo, podSeqTo);
					System.out.println(voyageTo + "=" + bookDtlIdFrm1);
					String tsBookReqHdrId = "";
					List<Map<String, Object>> tsrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID, new Object[] {
							voyageTo, bookDtlIdFrm1 });
					for (Map row : tsrows) {
						tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
						System.out.println("tsBookReqHdrId=" + tsBookReqHdrId);
					}
					if (tsrows.size() == 0) {
						List<Map<String, Object>> tsrows1 = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID1,
								new Object[] { voyageTo });
						for (Map row : tsrows1) {
							tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
							System.out.println("tsBookReqHdrId 1 =" + tsBookReqHdrId);
						}
					}
					if (tsBookReqHdrId != null && !tsBookReqHdrId.trim().isEmpty()) {
						System.out.println("transhipment iffffff");
					} else {
						System.out.println("transhipment else");
						Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID);
						tsBookReqHdrId = (String) bookingReq.get("transhipmentHeaderId");
						System.out.println("tsBookReqHdrId=" + tsBookReqHdrId);
						List<Map<String, Object>> tshdrrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR,
								new Object[] { bookDtlIdFrm1 });
						for (Map row : tshdrrows) {
							String tsDate = (String) row.get("BOOK_REQ_DT");
							String tsType = (String) row.get("TRANSHIPMENT_TYPE");
							String bookingMode = (String) row.get("BOOKING_MODE");
							String slot = (String) row.get("SLOT_AC");
							String tsSelect = (String) row.get("TRANSHIPMENTSELECT");
							jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, new Object[] { tsBookReqHdrId, tsDate,
									vesselTo, voyageTo, sectorCode, slot, tsType, tsSelect, bookingMode, userId });
						}

					}

					System.out.println("From Vessel: " + shiftBookingObj.getVesselCode());
					System.out.println("From voyage: " + shiftBookingObj.getVoyageId());
					System.out.println("From pol: " + polFrm);
					System.out.println("From pod: " + podFrm);
					System.out.println("From pol seq: " + polSeqFrm);
					System.out.println("From pod seq: " + podSeqFrm);
					System.out.println("to Vessel: " + shiftBookingObj.getVesselCodeTo());
					System.out.println("to voyage: " + shiftBookingObj.getVoyageIdTo());
					System.out.println("to pol: " + polTo);
					System.out.println("to pod: " + podTo);
					System.out.println("to pol seq: " + polSeqTo);
					System.out.println("to pod seq: " + podSeqTo);
					System.out.println("remarks: " + remarks);
				//	frm_vessel character varying, frm_voyage character varying, frm_pol character varying, frm_pod character varying, 
				//	frm_fpod character varying, frm_pol_seq integer, frm_pod_seq integer, to_vessel character varying,
				//	to_voyage character varying, to_pol character varying, to_pod character varying, to_fpod character varying, 
				//	to_pol_seq integer, to_pod_seq integer, sbook_req_id character varying, sbook_dtl_id character varying,
				//	ts_req_id character varying, ts_dtl_id character varying, sremarks character varying, user_id character varying, 
				//	slno integer)
					
					CallableStatement cs = connection.prepareCall("{ call sp_shift_booking_wo_arr_dept(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )}");
					cs.setString(1, shiftBookingObj.getVesselCode());
					cs.setString(2, shiftBookingObj.getVoyageId());
					cs.setString(3, polFrm);
					cs.setString(4, podFrm);
					cs.setString(5, fpodFrm);
					cs.setInt(6, polSeqFrm);
					cs.setInt(7, podSeqFrm);
					cs.setString(8, shiftBookingObj.getVesselCodeTo());
					cs.setString(9, shiftBookingObj.getVoyageIdTo());
					cs.setString(10, polTo);
					cs.setString(11, podTo);
					cs.setString(12, fpodTo);
					cs.setInt(13, polSeqTo);
					cs.setInt(14, podSeqTo);
					cs.setString(15, bookReqIdTo);
					cs.setString(16, bookDtlIdFrm1);
					cs.setString(17, tsBookReqHdrId);
					cs.setString(18, "");
					cs.setString(19, shiftBookingDtl.getRemarks());
					cs.setString(20, userId);
					cs.setInt(21, i);
					cs.execute();

				}
				shiftBookingResultBean.setSuccess(true);
			} else {
				System.out.println("Book request hdr Not Exists");
				String bookingReqId = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.bookingId, String.class);
				System.out.println("bookingReqId=" + bookingReqId);
				BookingRequestHeader bookingReqHdr = jdbcTemplate.queryForObject(ShiftBookingQueryUtil.bookingDetails, new Object[] { bookReqIdFrm },
						new BeanPropertyRowMapper<>(BookingRequestHeader.class));
				jdbcTemplate.update(ShiftBookingQueryUtil.addBooking, bookingReqId, bookingReqHdr.getBookReqDt(), vesselTo, voyageTo,
						bookingReqHdr.getSectorId(), bookingReqHdr.getTranshipmentType(), "A", userId);

				List<BookingRequest> bookingReqDtlList = bookingRequestDAO.editBookingRequest(bookReqIdFrm, false, null,0).getBookingRequest();
				String remarks = "";

				for (int i = 0; i < shiftBookingObj.getShiftBookingDetails().size(); i++) {
					remarks = "";
					ShiftBookingDetail shiftBookingDtl = shiftBookingObj.getShiftBookingDetails().get(i);
					BookingRequest bookReq = new BookingRequest();
					bookReq.setBookingDetailId(shiftBookingDtl.getBookingDetailId());
					if (shiftBookingDtl.getRemarks() != null)
						remarks = CommonExcelUtils.checkEmptyString(shiftBookingDtl.getRemarks());

					int index = bookingReqDtlList.indexOf(bookReq);
					if (index > -1) {
						bookReq = bookingReqDtlList.get(index);
					}
					/*remarks += " Shift booking: " + shiftBookingObj.getVoyageId() + " POL:" + shiftBookingObj.getPol() + " POD:"
							+ shiftBookingObj.getPod();*/
					shiftBookingDtl.setRemarks(remarks);
					System.out.println(voyageTo + "=" + bookReq.getBookingDetailId());
					String tsBookReqHdrId = "";
					List<Map<String, Object>> tsrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID, new Object[] {
							voyageTo, bookReq.getBookingDetailId() });
					for (Map row : tsrows) {
						tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
						System.out.println("tsBookReqHdrId=" + tsBookReqHdrId);
					}
					if (tsrows.size() == 0) {
						List<Map<String, Object>> tsrows1 = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR_ID1,
								new Object[] { voyageTo });
						for (Map row : tsrows1) {
							tsBookReqHdrId = (String) row.get("TS_BOOK_REQ_ID");
							System.out.println("tsBookReqHdrId 1 =" + tsBookReqHdrId);
						}
					}
					if (tsBookReqHdrId != null && !tsBookReqHdrId.trim().isEmpty()) {
						System.out.println("transhipment iffffff");
					} else {
						System.out.println("transhipment else");
						Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID);
						tsBookReqHdrId = (String) bookingReq.get("transhipmentHeaderId");
						System.out.println(bookReq.getBookingDetailId().length());
						List<Map<String, Object>> tshdrrows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_TS_BOOK_REQ_HDR,
								new Object[] { bookReq.getBookingDetailId().trim() });
						for (Map row : tshdrrows) {
							String tsDate = (String) row.get("BOOK_REQ_DT");
							String tsType = (String) row.get("TRANSHIPMENT_TYPE");
							String bookingMode = (String) row.get("BOOKING_MODE");
							String slot = (String) row.get("SLOT_AC");
							String tsSelect = (String) row.get("TRANSHIPMENTSELECT");
							jdbcTemplate.update(ShiftBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, new Object[] { tsBookReqHdrId, tsDate,
									vesselTo, voyageTo, sectorCode, slot, tsType, tsSelect, bookingMode, userId });
						}

					}
					System.out.println("From Vessel: " + shiftBookingObj.getVesselCode());
					System.out.println("From voyage: " + shiftBookingObj.getVoyageId());
					System.out.println("From pol: " + polFrm);
					System.out.println("From pod: " + podFrm);
					System.out.println("From pol seq: " + polSeqFrm);
					System.out.println("From pod seq: " + podSeqFrm);
					System.out.println("to Vessel: " + shiftBookingObj.getVesselCodeTo());
					System.out.println("to voyage: " + shiftBookingObj.getVoyageIdTo());
					System.out.println("to pol: " + polTo);
					System.out.println("to pod: " + podTo);
					System.out.println("to pol seq: " + polSeqTo);
					System.out.println("to pod seq: " + podSeqTo);
					System.out.println("remarks: " + remarks);

					// updateBookings(bookReq.getBookingDetailId(), remarks,
					// bookingReqId, polTo, polSeqTo, podTo, podSeqTo);
					CallableStatement cs = connection.prepareCall("{ call sp_shift_booking_wo_arr_dept(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )}");
					cs.setString(1, shiftBookingObj.getVesselCode());
					cs.setString(2, shiftBookingObj.getVoyageId());
					cs.setString(3, polFrm);
					cs.setString(4, podFrm);
					cs.setString(5, fpodFrm);
					cs.setInt(6, polSeqFrm);
					cs.setInt(7, podSeqFrm);
					cs.setString(8, shiftBookingObj.getVesselCodeTo());
					cs.setString(9, shiftBookingObj.getVoyageIdTo());
					cs.setString(10, polTo);
					cs.setString(11, podTo);
					cs.setString(12, fpodTo);
					cs.setInt(13, polSeqTo);
					cs.setInt(14, podSeqTo);
					cs.setString(15, bookingReqId);
					cs.setString(16, bookReq.getBookingDetailId());
					cs.setString(17, tsBookReqHdrId);
					cs.setString(18, "");
					cs.setString(19, shiftBookingDtl.getRemarks());
					cs.setString(20, userId);
					cs.setInt(21, i);
					cs.execute();
				}
				shiftBookingResultBean.setSuccess(true);
			}
			/*
			 * } else { shiftBookingResultBean.setSuccess(false);
			 * shiftBookingResultBean
			 * .setDuplicateBookReqList(duplicateBookReqLsit); }
			 */			
			List<String> bookDetailIdFrm = new ArrayList<>();
			for (int i = 0; i < shiftBookingObj.getShiftBookingDetails().size(); i++) {
				ShiftBookingDetail shiftBookingDtl = shiftBookingObj.getShiftBookingDetails().get(i);
				if (!StringUtils.isEmpty(shiftBookingObj.getShiftBookingDetails())) {
					String bookDtlIdFrm1 = shiftBookingDtl.getBookingDetailId();
					System.out.println("UserLog for :: "+bookDtlIdFrm1);
					bookDetailIdFrm.add(bookDtlIdFrm1);
					}
			}
			ShiftBookingNewBean oldObject = new ShiftBookingNewBean();
			ShiftBookingNewBean newObject = new ShiftBookingNewBean();
			oldObject.setVesselName(shiftBookingObj.getVesselName());
			oldObject.setVoyageId(shiftBookingObj.getVoyageId());
			oldObject.setVesselCode(shiftBookingObj.getVesselCode());
			oldObject.setPod(shiftBookingObj.getPod());
			oldObject.setPol(shiftBookingObj.getPol());
			newObject.setShiftBookingDetails(bookDetailIdFrm);
			newObject.setVesselName(shiftBookingObj.getVesselNameTo());
			newObject.setVoyageId(shiftBookingObj.getVoyageIdTo());
			newObject.setVesselCode(shiftBookingObj.getVesselCodeTo());
			newObject.setPod(shiftBookingObj.getPodTo());
			newObject.setPol(shiftBookingObj.getPolTo());
			UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, newObject.getShiftBookingDetails().toString(), userId);
			/*auditLogDao.auditLogForUpdate(oldObject, newObject,userLog, newObject.getShiftBookingDetails().toString());*/
			connection.commit();
			connection.close();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			 sendMailThread(shiftBookingObj.getVesselCode(),shiftBookingObj.getVoyageId(),polFrm,podFrm,polSeqFrm,podSeqFrm,
					 shiftBookingObj.getVesselCodeTo(),shiftBookingObj.getVoyageIdTo(), polTo,podTo,polSeqTo,podSeqTo,userId,userDetails.getEmail(),shiftBookingObj);
			 
			// setting alert message for unshifted bookings
			
			if(unshiftedBookings.size() > 0) {
				String message1 = String.join(", ", unshiftedBookings) + " Not Shifted. Because assigned to other Bookings!";
				shiftBookingResultBean.setMessage1(message1);
			}
			
		} catch (DataAccessException e) {
			if (connection != null) {
				connection.rollback();
				connection.close();
			}
			//LOGGER.error("Error in Delete Port", e);
			message=ShiftBookingMsgUtil.ERROR_UPDATE_BOOKING;
			throw new CustomException(message);
		} finally {
			if (connection != null) {
				connection.close();
			}
			
			if(shiftBookingResultBean.isSuccess() == false) {
				shiftBookingResultBean.setMessage(message);
			}
			
		}

		return shiftBookingResultBean;
	}


	@Override
	public ShiftBookingResultBean checkArrDptExist(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		ShiftBookingResultBean shiftBookingResultBean = new ShiftBookingResultBean();
		Connection connection = null;
		String message="";
		try {
			List<BookingRequest> bookReqDtlList = new ArrayList<>();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();

			String bookReqIdFrm = shiftBookingObj.getShiftBookingDetails().get(0).getBookingRequestNo();
			String voyageTo = shiftBookingObj.getVoyageIdTo();
			String vesselTo = shiftBookingObj.getVesselCodeTo();
			String polTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPolTo());
			String podTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPodTo());
			String fpodTo = CommonExcelUtils.checkEmptyString(shiftBookingObj.getFpodTo());

			String polFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPol());
			String podFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getPod());
			String fpodFrm = CommonExcelUtils.checkEmptyString(shiftBookingObj.getFpod());

			System.out.println(fpodTo);
			int polSeqTo = 0;
			int podSeqTo = 0;
			int polSeqFrm = 0;
			int podSeqFrm = 0;
			String voyageSplit[] = getStringSplit1(voyageTo);
			vesselTo = voyageSplit[0];

			if (!("").equals(polTo)) {
				String pollist[] = getStringSplit1(polTo);
				polSeqTo = Integer.parseInt(pollist[1]);
				polTo = pollist[0];
			}

			if (!("").equals(podTo)) {
				String podlist[] = getStringSplit1(podTo);
				podSeqTo = Integer.parseInt(podlist[1]);
				podTo = podlist[0];
			}

			if (!("").equals(polFrm)) {
				String polFrmlist[] = getStringSplit1(polFrm);
				polSeqFrm = Integer.parseInt(polFrmlist[1]);
				polFrm = polFrmlist[0];
			}

			if (!("").equals(podFrm)) {
				String podFrmlist[] = getStringSplit1(podFrm);
				podSeqFrm = Integer.parseInt(podFrmlist[1]);
				podFrm = podFrmlist[0];
			}
			
			Integer vah_count = 0,vdh_count=0;
			List<Map<String, Object>> rowsss = jdbcTemplate.queryForList(BookingRequestQueryUtil.check_vessel_departure_exist(voyageTo, String.valueOf(polSeqTo),polTo ));
			for (Map row : rowsss) {
				vah_count = Integer.parseInt(String.valueOf(row.get("vah_count")));
				vdh_count = Integer.parseInt(String.valueOf(row.get("vdh_count")));
			}
			
			if(vah_count == 0 && vdh_count == 0 ) {
				message = "Arrival/Departure report not exist." ;
			} else {
				shiftBookingResultBean.setSuccess(false);
				if(vah_count > 0 ) { 
					message = "Arrival report exist for this voyage - "+ voyageTo +   " & port - "+ polTo +" & portsequence "+polSeqTo+" . Port sequence will not be updated in Arr/Dept report" ;
					throw new CustomException(message);
				}
				else if(vdh_count > 0 ) {
					message = "Departure report exist for this voyage - "+ voyageTo +   " & port - "+ polTo +" & portsequence "+polSeqTo+" . Port sequence will not be updated in Arr/Dept report" ;
 					throw new CustomException(message);
				}
			}
			  
		} catch (DataAccessException e) {
			if (connection != null) {
				connection.rollback();
				connection.close();
			}
			//LOGGER.error("Error in Delete Port", e);
			message=ShiftBookingMsgUtil.ERROR_UPDATE_BOOKING;
			throw new CustomException(message);
		} finally {
			if (connection != null) {
				connection.close();
			}
			
			if(shiftBookingResultBean.isSuccess() == false) {
				shiftBookingResultBean.setMessage(message);
			}
			
		}

		return shiftBookingResultBean;
	}

	@Override
	public ShiftBookingResultBean checkProformaExist(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		ShiftBookingResultBean shiftBookingResultBean = new ShiftBookingResultBean();
		Connection connection = null;
		String message="";
		ArrayList<ShiftBookingHeader> beanList = new ArrayList();
		try {
			List<BookingRequest> bookReqDtlList = new ArrayList<>();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			connection = jdbcTemplate.getDataSource().getConnection();

			String bookDtlId = shiftBookingObj.getBookingDetailID();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ShiftBookingQueryUtil.GET_PROFORMA_DETAILS, bookDtlId );

			for (Map row : rows) {
				ShiftBookingHeader listinner = new ShiftBookingHeader();
				listinner.setBookingDetailID(row.get("bookingDetailID").toString().trim());
				listinner.setProformaInvoiceNo(row.get("proformaInvoiceNo").toString().trim());
				listinner.setCbReceiptNo(row.get("cbReceiptNo").toString().trim());
			    beanList.add(listinner);
			
			}
			if (beanList != null && beanList.size() > 0) {
				shiftBookingResultBean.setSuccess(false);
				shiftBookingResultBean.setProformaDetailList(beanList);  
			} else {
				shiftBookingResultBean.setSuccess(true);
			}
		} catch (DataAccessException e) {
			if (connection != null) {
				connection.rollback();
				connection.close();
			}
			//LOGGER.error("Error in Delete Port", e);
			message=ShiftBookingMsgUtil.ERROR_UPDATE_BOOKING;
			throw new CustomException(message);
		} finally {
			if (connection != null) {
				connection.close();
			}
			if(shiftBookingResultBean.isSuccess() == false) {
				shiftBookingResultBean.setMessage(message);
			}
		}

		return shiftBookingResultBean;
	}
}