package com.feedertech.salesmktg.btlreports;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.scheduleVoyage.EmployeeBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageQueryUtil;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageServiceImpl;
import com.feedertech.operations.voyage.scheduleVoyage.VesselScheduleBean;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.google.common.base.Strings;

@Repository
public class BtlReportsDAOImpl implements BtlReportsDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	private ScheduleVoyageServiceImpl scheduleVoyageService;

	@Override
	public List<BtLReportsBean> getVoyagePortList(String vesselId, String sectorId) throws Exception {
		List<BtLReportsBean> portList = new ArrayList<>();
		try {

			List<String> vesselCodes = scheduleVoyageService.toList(vesselId);

			Map<String, Object> params = new HashMap<>();
			params.put("vesselList", vesselCodes);
			params.put("sectorId", sectorId);

			portList = namedParameterJdbcTemplate.query(BtlReportsQueryUtil.GET_PLAN_PORT_LIST, params,
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public List<BtLReportsBean> editBTL(String vesselId, String sectorId) throws Exception {
		List<BtLReportsBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(BtlReportsQueryUtil.editBTL, new Object[] { vesselId, sectorId },
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
			ObjectMapper mapper = new ObjectMapper();
			for (BtLReportsBean bean : portList) {
				if (bean.getCell_notes() != null && !bean.getCell_notes().isEmpty()) {
					// Convert JSON string back to Map
					Map<String, Object> map = mapper.readValue(bean.getCell_notes(),
							new TypeReference<Map<String, Object>>() {
							});

					// Use your addNote method to fill the 'notes' map
					map.forEach(bean::addNote);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public List<BtLReportsBean> editPTR(String vesselId, String sectorId,String voyageId) throws Exception {
		List<BtLReportsBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(BtlReportsQueryUtil.editPTR, new Object[] { vesselId, sectorId ,voyageId},
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
			ObjectMapper mapper = new ObjectMapper();
			for (BtLReportsBean bean : portList) {
				if (bean.getCell_notes() != null && !bean.getCell_notes().isEmpty()) {
					// Convert JSON string back to Map
					Map<String, Object> map = mapper.readValue(bean.getCell_notes(),
							new TypeReference<Map<String, Object>>() {
							});

					// Use your addNote method to fill the 'notes' map
					map.forEach(bean::addNote);
				}
			}

			appendNewCombinations(portList, vesselId, sectorId, voyageId);

			applyBsaDefault(portList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	// The saved tracker is a snapshot: editPTR reads performance_tracker only, so a POL/POD/FPOD
	// first booked (or forecast, or loaded) after the record was saved never shows up again -- and
	// because the grand total is summed in the browser from the rows on screen, that cargo goes
	// missing from the totals and the Excel export too. Re-apply the Add-mode rule on open so the
	// row set stays current. Saved rows are never touched; only genuinely new combinations are
	// appended, and they arrive with real booking/loading figures already filled in.
	private void appendNewCombinations(List<BtLReportsBean> savedList, String vesselId, String sectorId,
			String voyageId) throws Exception {

		if (voyageId == null || voyageId.trim().isEmpty()) {
			return;
		}

		List<BtLReportsBean> liveList = getPerfomancetraker(vesselId, sectorId, voyageId);

		if (liveList == null || liveList.isEmpty()) {
			return;
		}

		Set<String> combinationKeys = new HashSet<>();

		// A POL keeps whatever eta it was saved with. The schedule often moves after a save, and the
		// grid sorts on eta before pol, so letting a new row carry the live eta would split that
		// POL's rowspan group in two.
		Map<String, String> savedEtaByPol = new HashMap<>();

		String vesselName = null;

		for (BtLReportsBean row : savedList) {

			combinationKeys.add(combinationKey(row.getVoyageNo(), row.getPol(), row.getDestination(), row.getFpod()));

			String polKey = trimUpper(row.getPol());

			if (!polKey.isEmpty() && !savedEtaByPol.containsKey(polKey)) {
				savedEtaByPol.put(polKey, row.getEta());
			}

			if (vesselName == null && row.getVesselName() != null) {
				vesselName = row.getVesselName();
			}
		}

		for (BtLReportsBean row : liveList) {

			if (!combinationKeys.add(
					combinationKey(row.getVoyageNo(), row.getPol(), row.getDestination(), row.getFpod()))) {
				continue;
			}

			// performance_tracker carries these on every saved row, but the Add-mode query selects
			// neither -- without them the row sorts to the wrong vessel group and cannot be saved.
			row.setVesselCode(vesselId);
			row.setServiceId(sectorId);
			row.setVesselName(vesselName);
			row.setVoyageId(row.getVoyageNo());

			String savedEta = savedEtaByPol.get(trimUpper(row.getPol()));

			if (savedEta != null) {
				row.setEta(savedEta);
			}

			savedList.add(row);
		}
	}

	private String combinationKey(String voyageNo, String pol, String pod, String fpod) {
		return trimUpper(voyageNo) + "|" + trimUpper(pol) + "|" + trimUpper(pod) + "|" + trimUpper(fpod);
	}

	private String trimUpper(String value) {
		return value == null ? "" : value.trim().toUpperCase();
	}

	@Override
	public List<BtLReportsBean> searchBTL(String vesselId, String sectorId, String port) throws Exception {
		List<BtLReportsBean> portList = new ArrayList<>();
		try {

			if (port != null && !port.isEmpty()) {
				portList = jdbcTemplate.query(BtlReportsQueryUtil.searchBTL, new Object[] { vesselId, sectorId, port },
						new BeanPropertyRowMapper<>(BtLReportsBean.class));
			} else {
				portList = jdbcTemplate.query(BtlReportsQueryUtil.searchBTLWithoutPort,
						new Object[] { vesselId, sectorId }, new BeanPropertyRowMapper<>(BtLReportsBean.class));
			}

			ObjectMapper mapper = new ObjectMapper();
			for (BtLReportsBean bean : portList) {
				if (bean.getCell_notes() != null && !bean.getCell_notes().isEmpty()) {
					// Convert JSON string back to Map
					Map<String, Object> map = mapper.readValue(bean.getCell_notes(),
							new TypeReference<Map<String, Object>>() {
							});

					// Use your addNote method to fill the 'notes' map
					map.forEach(bean::addNote);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

//	
//	private void unpackNotes(List<BtLReportsBean> list) {
//	    ObjectMapper mapper = new ObjectMapper();
//	    for (BtLReportsBean bean : list) {
//	        if (bean.getCell_notes() != null && !bean.getCell_notes().isEmpty()) {
//	            try {
//	                // Convert the stored JSON string back into the dynamic Map
//	                Map<String, Object> map = mapper.readValue(bean.getCell_notes(), 
//	                    new TypeReference<Map<String, Object>>(){});
//	                
//	                // Put them into the dynamic properties for the frontend
//	                map.forEach(bean::addNote);
//	            } catch (Exception e) {
//	            	e.printStackTrace();
//	            }
//	        }
//	    }
//	}

	@Override
	public BtlReportsResultBean save(BtlReportsResultBean btlreportsresultbean) throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		final String serviceId = btlreportsresultbean.getVesselDtls().getServiceCode();
		final String vesselId = btlreportsresultbean.getVesselDtls().getVesselCode();
		final String instruction = btlreportsresultbean.getVesselDtls().getInstruction();
		final String headerBsa = btlreportsresultbean.getVesselDtls().getHeaderBsa();

		StringBuilder masterLog = new StringBuilder();
		ObjectMapper mapper = new ObjectMapper();

		try {
			jdbcTemplate.update(BtlReportsQueryUtil.UPDATE_INSTRUCTION_ONLY,
					new Object[] { instruction, headerBsa, vesselId, serviceId });

			int sequence = 1;

			for (BtLReportsBean bean : btlreportsresultbean.getlBtlReports()) {

				String notesJson = (bean.getNotes() != null) ? mapper.writeValueAsString(bean.getNotes()) : "{}";
				final String VoyageId = bean.getVesselCode() + bean.getVoyageId();
				// --- CASE A: NEW VOYAGE (No Log needed) ---
				if (bean.getBtl_id() == null || bean.getBtl_id() == 0) {
					Timestamp eta = convertToTimestampUnified(bean.getEta());
					jdbcTemplate.update(BtlReportsQueryUtil.INSERT_BTL_REPORT, new Object[] { serviceId, vesselId,
							VoyageId, bean.getVesselCode(), bean.getVoyageId(), eta, bean.getPol(), bean.getBsa(),
							nz(bean.getTonnage()), bean.getDestination(), nz(bean.getTeus()), nz(bean.getTons()),
							userDetails.getUserId(),

							nz(bean.getBtf_teus()), nz(bean.getBtf_tons()),

							nz(bean.getProjection_20ft()), nz(bean.getProjection_40ft()), nz(bean.getProjection_40rf()),
							nz(bean.getProjection_teus()), nz(bean.getProjectionTonnage()),

							nz(bean.getBooking_20ft()), nz(bean.getBooking_40ft()), nz(bean.getBooking_40rf()),
							nz(bean.getBooking_teus()), nz(bean.getBookingTonnage()),

							nz(bean.getLoading_20ft()), nz(bean.getLoading_40ft()), nz(bean.getLoading_40rf()),
							nz(bean.getLoading_teus()), nz(bean.getLoadingTonnage()),

							nz(bean.getBsaProjectionVariance()), nz(bean.getBsaBookingVariance()),
							nz(bean.getBsaLoadingVariance()),

							nz(bean.getBtlTeu()), nz(bean.getBtlTonnage()), nz(bean.getBtl_proj_teu()),
							nz(bean.getBtl_proj_ton()),

							bean.getPrincipleRemarks(), bean.getFrontLineRemarks(), nz(bean.getProjection_20rf()),
							nz(bean.getBooking_20rf()), nz(bean.getLoading_20rf()), notesJson, instruction, headerBsa,
							sequence++, nz(bean.getPortSequence()) });

				}

				// --- CASE B: EXISTING VOYAGE (Perform Log & Update) ---
				else {
					Timestamp eta = convertToTimestampEDit(bean.getEta());
					BtLReportsBean oldBean = getById(bean.getBtl_id());
					if (oldBean != null) {
						StringBuilder rowDelta = new StringBuilder();

						// Core Info
						compare(rowDelta, "POL", oldBean.getPol(), bean.getPol());
						compare(rowDelta, "BSA", oldBean.getBsa(), bean.getBsa());
						compare(rowDelta, "Tonnage", oldBean.getTonnage(), bean.getTonnage());
						compare(rowDelta, "Destination", oldBean.getDestination(), bean.getDestination());
						compare(rowDelta, "TEU", oldBean.getTeus(), bean.getTeus());
						compare(rowDelta, "TONNS", oldBean.getTons(), bean.getTons());

						// PROJECTION Group
						compare(rowDelta, "Projection 20ft", oldBean.getProjection_20ft(), bean.getProjection_20ft());
						compare(rowDelta, "Projection 40ft", oldBean.getProjection_40ft(), bean.getProjection_40ft());
						compare(rowDelta, "Projection R20", oldBean.getProjection_20rf(), bean.getProjection_20rf());
						compare(rowDelta, "Projection 40RF", oldBean.getProjection_40rf(), bean.getProjection_40rf());
						compare(rowDelta, "Projection Total TEU", oldBean.getProjection_teus(),
								bean.getProjection_teus());
						compare(rowDelta, "Projection Tonnage", oldBean.getProjectionTonnage(),
								bean.getProjectionTonnage());

						// BOOKING Group
						compare(rowDelta, "Booking 20ft", oldBean.getBooking_20ft(), bean.getBooking_20ft());
						compare(rowDelta, "Booking 40ft", oldBean.getBooking_40ft(), bean.getBooking_40ft());
						compare(rowDelta, "Booking R20", oldBean.getBooking_20rf(), bean.getBooking_20rf());
						compare(rowDelta, "Booking 40RF", oldBean.getBooking_40rf(), bean.getBooking_40rf());
						compare(rowDelta, "Booking Total TEU", oldBean.getBooking_teus(), bean.getBooking_teus());
						compare(rowDelta, "Booking Tonnage", oldBean.getBookingTonnage(), bean.getBookingTonnage());

						// LOADING Group
						compare(rowDelta, "Loading 20ft", oldBean.getLoading_20ft(), bean.getLoading_20ft());
						compare(rowDelta, "Loading 40ft", oldBean.getLoading_40ft(), bean.getLoading_40ft());
						compare(rowDelta, "Loading R20", oldBean.getLoading_20rf(), bean.getLoading_20rf());
						compare(rowDelta, "Loading 40RF", oldBean.getLoading_40rf(), bean.getLoading_40rf());
						compare(rowDelta, "Loading Total TEU", oldBean.getLoading_teus(), bean.getLoading_teus());
						compare(rowDelta, "Loading Tonnage", oldBean.getLoadingTonnage(), bean.getLoadingTonnage());

						// VARIANCE & BTL
						compare(rowDelta, "BSA-Projection Variance", oldBean.getBsaProjectionVariance(),
								bean.getBsaProjectionVariance());
						compare(rowDelta, "BSA-Booking Variance", oldBean.getBsaBookingVariance(),
								bean.getBsaBookingVariance());
						compare(rowDelta, "BSA-Loading Variance", oldBean.getBsaLoadingVariance(),
								bean.getBsaLoadingVariance());
						compare(rowDelta, "BTL ACTUAL TEU", oldBean.getBtlTeu(), bean.getBtlTeu());
						compare(rowDelta, "BTL ACTUAL Tonnage", oldBean.getBtlTonnage(), bean.getBtlTonnage());
						compare(rowDelta, "BTL PROJECTION TEU", oldBean.getBtl_proj_teu(), bean.getBtl_proj_teu());
						compare(rowDelta, "BTL PROJECTION Tonnage", oldBean.getBtl_proj_ton(), bean.getBtl_proj_ton());

						// BTF
						compare(rowDelta, "BTF TEU", oldBean.getBtf_teus(), bean.getBtf_teus());
						compare(rowDelta, "BTF Tons", oldBean.getBtf_tons(), bean.getBtf_tons());

						// REMARKS
						compare(rowDelta, "Principle Remarks", oldBean.getPrincipleRemarks(),
								bean.getPrincipleRemarks());
						compare(rowDelta, "FrontLine Remarks", oldBean.getFrontLineRemarks(),
								bean.getFrontLineRemarks());

						if (rowDelta.length() > 0) {
							masterLog.append("Row[ID:").append(bean.getBtl_id()).append("] ").append("Voyage[")
									.append(bean.getVesselCode() + bean.getVoyageId()).append("]: ").append(rowDelta)
									.append("\n");
						}
					}

					// Update existing record
					jdbcTemplate.update(BtlReportsQueryUtil.UPDATE_BTL_REPORT, new Object[] { serviceId, vesselId,
							VoyageId, bean.getVesselCode(), bean.getVoyageId(), eta, bean.getPol(), bean.getBsa(),
							nz(bean.getTonnage()), bean.getDestination(), nz(bean.getTeus()), nz(bean.getTons()),
							userDetails.getUserId(),

							nz(bean.getProjection_20ft()), nz(bean.getProjection_40ft()), nz(bean.getProjection_40rf()),
							nz(bean.getProjection_teus()), nz(bean.getProjectionTonnage()),

							nz(bean.getBooking_20ft()), nz(bean.getBooking_40ft()), nz(bean.getBooking_40rf()),
							nz(bean.getBooking_teus()), nz(bean.getBookingTonnage()),

							nz(bean.getLoading_20ft()), nz(bean.getLoading_40ft()), nz(bean.getLoading_40rf()),
							nz(bean.getLoading_teus()), nz(bean.getLoadingTonnage()),

							nz(bean.getBsaProjectionVariance()), nz(bean.getBsaBookingVariance()),
							nz(bean.getBsaLoadingVariance()),

							nz(bean.getBtlTeu()), nz(bean.getBtlTonnage()), nz(bean.getBtl_proj_teu()),
							nz(bean.getBtl_proj_ton()),

							bean.getPrincipleRemarks(), bean.getFrontLineRemarks(), nz(bean.getProjection_20rf()),
							nz(bean.getBooking_20rf()), nz(bean.getLoading_20rf()), nz(bean.getBtf_teus()),
							nz(bean.getBtf_tons()), notesJson, sequence++, bean.getBtl_id() });
				}
			}

			// 2. Save Log ONLY for the updates detected
			if (masterLog.length() > 0) {
				jdbcTemplate.update(BtlReportsQueryUtil.sqlInsertLog, new Object[] { userDetails.getUserId(), vesselId,
						serviceId, "UPDATE", masterLog.toString(), userDetails.getUserIpAddress() });
			}

			result.setSuccess(true);
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	
	
	@Override
	public BtlReportsResultBean saveperfomancetraker(BtlReportsResultBean btlreportsresultbean) throws Exception {

	    BtlReportsResultBean result = new BtlReportsResultBean();

	    UserDetail userDetails =
	            (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    final String serviceId = btlreportsresultbean.getVesselDtls().getServiceCode();
	    final String vesselId = btlreportsresultbean.getVesselDtls().getVesselCode();
	    final String instruction = btlreportsresultbean.getVesselDtls().getInstruction();
	    final String headerBsa = btlreportsresultbean.getVesselDtls().getHeaderBsa();

	    List<String> duplicateList = new ArrayList<>();
	    Set<String> requestUniqueSet = new HashSet<>();

	    try {

	        // =========================================
	        // 🔴 PHASE 1 → VALIDATION ONLY (NO INSERT)
	        // =========================================
	        for (BtLReportsBean bean : btlreportsresultbean.getlBtlReports()) {

	            if (bean.getTracker_id() != null && bean.getTracker_id() != 0) {
	                continue; // skip update rows
	            }

	            String voyageNo = (bean.getVoyageNo() != null && !bean.getVoyageNo().isEmpty())
	                    ? bean.getVoyageNo()
	                    : bean.getVoyageId();

	            String pol = bean.getPol();
	            String dest = bean.getDestination();
	            String fpod = bean.getFpod();

	            String uniqueKey = serviceId + "|" + vesselId + "|" + voyageNo + "|" +
	                    (pol == null ? "" : pol) + "|" +
	                    (dest == null ? "" : dest) + "|" +
	                    (fpod == null ? "" : fpod);

	            // 🔴 CHECK IN REQUEST
	            if (!requestUniqueSet.add(uniqueKey)) {
	                duplicateList.add("Duplicate in request -> Voyage: " + voyageNo +
	                        ", POL: " + pol + ", DEST: " + dest +", Fpod: " + fpod);
	                continue;
	            }

	            // 🔴 CHECK IN DB
	            Integer count = jdbcTemplate.queryForObject(
	                    BtlReportsQueryUtil.CHECK_PTR_DUPLICATE,
	                    Integer.class,
	                    serviceId,
	                    vesselId,
	                    voyageNo,
	                    pol,
	                    dest,
	                    fpod
	            );

	            if (count != null && count > 0) {
	                duplicateList.add("Already exists -> Voyage: " + voyageNo +
	                        ", POL: " + pol + ", DEST: " + dest + ", FPOD: " + fpod);
	            }
	        }

	        // 🔴 IF ANY DUPLICATE → STOP EVERYTHING
	        if (!duplicateList.isEmpty()) {
	            result.setSuccess(false);
	            result.setMessage("Duplicate records found. Nothing saved. " +
	                    String.join(" | ", duplicateList));
	            return result;
	        }

	        // =========================================
	        // 🔴 PHASE 2 → ACTUAL INSERT + UPDATE
	        // =========================================
	        for (BtLReportsBean bean : btlreportsresultbean.getlBtlReports()) {

	            String voyageNo = (bean.getVoyageNo() != null && !bean.getVoyageNo().isEmpty())
	                    ? bean.getVoyageNo()
	                    : bean.getVoyageId();

	            // INSERT
	            if (bean.getTracker_id() == null || bean.getTracker_id() == 0) {

	                Timestamp eta = convertToTimestampUnified(bean.getEta());

	                jdbcTemplate.update(BtlReportsQueryUtil.INSERT_PTR_REPORT, new Object[] {

	                        serviceId, vesselId, voyageNo, eta, bean.getPol(), bean.getDestination(),bean.getFpod(),

	                        
	                        nz(bean.getTonnage()),
	                        nz(bean.getBtlTeu()),
	                        nz(bean.getBtlTonnage()),

	                        nz(bean.getProjection_20ft()),
	                        nz(bean.getProjection_40ft()),
	                        nz(bean.getProjection_20rf()),
	                        nz(bean.getProjection_40rf()),
	                        nz(bean.getProjection_teus()),
	                        nz(bean.getProjectionTonnage()),

	                        nz(bean.getBooking_20ft()),
	                        nz(bean.getBooking_40ft()),
	                        nz(bean.getBooking_20rf()),
	                        nz(bean.getBooking_40rf()),
	                        nz(bean.getBooking_teus()),
	                        nz(bean.getBookingTonnage()),

	                        nz(bean.getLoading_20ft()),
	                        nz(bean.getLoading_40ft()),
	                        nz(bean.getLoading_20rf()),
	                        nz(bean.getLoading_40rf()),
	                        nz(bean.getLoading_teus()),
	                        nz(bean.getLoadingTonnage()),

	                        nz(bean.getBsaBookingVariance()),
	                        nz(bean.getBsaLoadingVariance()),
	                        bean.getFf_teus_pct(),
	                        bean.getFf_tons_pct(),

	                        bean.getSales_remarks(),
	                        bean.getBtlVsFore(),
	                        instruction,
	                        userDetails.getUserId()
	                });
	                
	                
	                Integer trackerId = jdbcTemplate.queryForObject(
	                        "select currval('performance_tracker_tracker_id_seq')",
	                        Integer.class
	                );

	                userlogDao.userLogForInsert(
	                        bean,
	                        trackerId.toString(),
	                        userDetails.getUserId()
	                );
	            }

	            // UPDATE
	            else {
	            	
	                BtLReportsBean oldBean =
	                        getPerformanceTrackerById(bean.getTracker_id());

	                jdbcTemplate.update(BtlReportsQueryUtil.UPDATE_PTR_REPORT, new Object[] {

	                        bean.getBsa(),
	                        nz(bean.getTonnage()),
	                        nz(bean.getBtlTeu()),
	                        nz(bean.getBtlTonnage()),
	                        bean.getDestination(),

	                        nz(bean.getProjection_20ft()),
	                        nz(bean.getProjection_40ft()),
	                        nz(bean.getProjection_20rf()),
	                        nz(bean.getProjection_40rf()),
	                        nz(bean.getProjection_teus()),
	                        nz(bean.getProjectionTonnage()),

	                        nz(bean.getBooking_20ft()),
	                        nz(bean.getBooking_40ft()),
	                        nz(bean.getBooking_20rf()),
	                        nz(bean.getBooking_40rf()),
	                        nz(bean.getBooking_teus()),
	                        nz(bean.getBookingTonnage()),

	                        nz(bean.getLoading_20ft()),
	                        nz(bean.getLoading_40ft()),
	                        nz(bean.getLoading_20rf()),
	                        nz(bean.getLoading_40rf()),
	                        nz(bean.getLoading_teus()),
	                        nz(bean.getLoadingTonnage()),

	                        nz(bean.getBsaBookingVariance()),
	                        nz(bean.getBsaLoadingVariance()),
	                        bean.getFf_teus_pct(),
	                        bean.getFf_tons_pct(),

	                        bean.getSales_remarks(),
	                        bean.getBtlVsFore(),
	                        instruction,
	                        headerBsa,

	                        bean.getTracker_id()
	                });
	                
	                BtLReportsBean newBean = getPerformanceTrackerById(bean.getTracker_id());     
	                
	                userlogDao.userLogForUpdate(
	                        oldBean,
	                        newBean,
	                        bean.getTracker_id().toString(),
	                        userDetails.getUserId()
	                );
	            }
	        }

	        syncEta(savedVoyages(btlreportsresultbean.getlBtlReports()));

	        result.setSuccess(true);
	        result.setMessage("Data saved successfully.");

	    } catch (Exception e) {
	        e.printStackTrace();
	        result.setSuccess(false);
	        result.setMessage("Failed to save data. Check logs.");
	    }

	    return result;
	}
	

	@Override
	public BtlReportsResultBean update(BtlReportsResultBean btlreportsresultbean) throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		final String serviceId = btlreportsresultbean.getVesselDtls().getServiceCode();
		final String vesselId = btlreportsresultbean.getVesselDtls().getVesselCode();
		final String instruction = btlreportsresultbean.getVesselDtls().getInstruction();
		final String headerBsa = btlreportsresultbean.getVesselDtls().getHeaderBsa();
		StringBuilder masterLog = new StringBuilder();
		ObjectMapper mapper = new ObjectMapper();

		try {

			jdbcTemplate.update(BtlReportsQueryUtil.UPDATE_INSTRUCTION_ONLY,
					new Object[] { instruction, headerBsa, vesselId, serviceId });
			int sequence = 1;
			for (BtLReportsBean bean : btlreportsresultbean.getlBtlReports()) {
				final String VoyageId = bean.getVesselCode() + bean.getVoyageId();

				if (bean.getBtl_id() == null || bean.getBtl_id() == 0) {

					Timestamp eta = convertToTimestampEDit(bean.getEta());
					String notesJson = (bean.getNotes() != null) ? mapper.writeValueAsString(bean.getNotes()) : "{}";

					// Log the addition of the new record
					masterLog.append("[NEW ROW ADDED] ").append("Voyage: ").append(bean.getVesselCode())
							.append(bean.getVoyageId()).append(", Destination: ").append(bean.getDestination())
							.append(", POL: ").append(bean.getPol()).append("\n");

					jdbcTemplate.update(BtlReportsQueryUtil.INSERT_BTL_REPORT, new Object[] { serviceId, vesselId,
							VoyageId, bean.getVesselCode(), bean.getVoyageId(), eta, bean.getPol(), bean.getBsa(),
							nz(bean.getTonnage()), bean.getDestination(), nz(bean.getTeus()), nz(bean.getTons()),
							userDetails.getUserId(),

							nz(bean.getBtf_teus()), nz(bean.getBtf_tons()),

							nz(bean.getProjection_20ft()), nz(bean.getProjection_40ft()), nz(bean.getProjection_40rf()),
							nz(bean.getProjection_teus()), nz(bean.getProjectionTonnage()),

							nz(bean.getBooking_20ft()), nz(bean.getBooking_40ft()), nz(bean.getBooking_40rf()),
							nz(bean.getBooking_teus()), nz(bean.getBookingTonnage()),

							nz(bean.getLoading_20ft()), nz(bean.getLoading_40ft()), nz(bean.getLoading_40rf()),
							nz(bean.getLoading_teus()), nz(bean.getLoadingTonnage()),

							nz(bean.getBsaProjectionVariance()), nz(bean.getBsaBookingVariance()),
							nz(bean.getBsaLoadingVariance()),

							nz(bean.getBtlTeu()), nz(bean.getBtlTonnage()), nz(bean.getBtl_proj_teu()),
							nz(bean.getBtl_proj_ton()),

							bean.getPrincipleRemarks(), bean.getFrontLineRemarks(), nz(bean.getProjection_20rf()),
							nz(bean.getBooking_20rf()), nz(bean.getLoading_20rf()), notesJson, instruction, headerBsa,
							sequence++, nz(bean.getPortSequence()) });

				} else {
					BtLReportsBean oldBean = getById(bean.getBtl_id());

					if (oldBean != null) {
						StringBuilder rowDelta = new StringBuilder();

						// Core Info
						compare(rowDelta, "POL", oldBean.getPol(), bean.getPol());
						compare(rowDelta, "BSA", oldBean.getBsa(), bean.getBsa());
						compare(rowDelta, "Tonnage", oldBean.getTonnage(), bean.getTonnage());
						compare(rowDelta, "Destination", oldBean.getDestination(), bean.getDestination());
						compare(rowDelta, "TEU", oldBean.getTeus(), bean.getTeus());
						compare(rowDelta, "TONNS", oldBean.getTons(), bean.getTons());

						// PROJECTION Group
						compare(rowDelta, "Projection 20ft", oldBean.getProjection_20ft(), bean.getProjection_20ft());
						compare(rowDelta, "Projection 40ft", oldBean.getProjection_40ft(), bean.getProjection_40ft());
						compare(rowDelta, "Projection R20", oldBean.getProjection_20rf(), bean.getProjection_20rf());
						compare(rowDelta, "Projection 40RF", oldBean.getProjection_40rf(), bean.getProjection_40rf());
						compare(rowDelta, "Projection Total TEU", oldBean.getProjection_teus(),
								bean.getProjection_teus());
						compare(rowDelta, "Projection Tonnage", oldBean.getProjectionTonnage(),
								bean.getProjectionTonnage());

						// BOOKING Group
						compare(rowDelta, "Booking 20ft", oldBean.getBooking_20ft(), bean.getBooking_20ft());
						compare(rowDelta, "Booking 40ft", oldBean.getBooking_40ft(), bean.getBooking_40ft());
						compare(rowDelta, "Booking R20", oldBean.getBooking_20rf(), bean.getBooking_20rf());
						compare(rowDelta, "Booking 40RF", oldBean.getBooking_40rf(), bean.getBooking_40rf());
						compare(rowDelta, "Booking Total TEU", oldBean.getBooking_teus(), bean.getBooking_teus());
						compare(rowDelta, "Booking Tonnage", oldBean.getBookingTonnage(), bean.getBookingTonnage());

						// LOADING Group
						compare(rowDelta, "Loading 20ft", oldBean.getLoading_20ft(), bean.getLoading_20ft());
						compare(rowDelta, "Loading 40ft", oldBean.getLoading_40ft(), bean.getLoading_40ft());
						compare(rowDelta, "Loading R20", oldBean.getLoading_20rf(), bean.getLoading_20rf());
						compare(rowDelta, "Loading 40RF", oldBean.getLoading_40rf(), bean.getLoading_40rf());
						compare(rowDelta, "Loading Total TEU", oldBean.getLoading_teus(), bean.getLoading_teus());
						compare(rowDelta, "Loading Tonnage", oldBean.getLoadingTonnage(), bean.getLoadingTonnage());

						// VARIANCE & BTL
						compare(rowDelta, "BSA-Projection Variance", oldBean.getBsaProjectionVariance(),
								bean.getBsaProjectionVariance());
						compare(rowDelta, "BSA-Booking Variance", oldBean.getBsaBookingVariance(),
								bean.getBsaBookingVariance());
						compare(rowDelta, "BSA-Loading Variance", oldBean.getBsaLoadingVariance(),
								bean.getBsaLoadingVariance());
						compare(rowDelta, "BTL ACTUAL TEU", oldBean.getBtlTeu(), bean.getBtlTeu());
						compare(rowDelta, "BTL ACTUAL Tonnage", oldBean.getBtlTonnage(), bean.getBtlTonnage());
						compare(rowDelta, "BTL PROJECTION TEU", oldBean.getBtl_proj_teu(), bean.getBtl_proj_teu());
						compare(rowDelta, "BTL PROJECTION Tonnage", oldBean.getBtl_proj_ton(), bean.getBtl_proj_ton());

						// BTF
						compare(rowDelta, "BTF TEU", oldBean.getBtf_teus(), bean.getBtf_teus());
						compare(rowDelta, "BTF Tons", oldBean.getBtf_tons(), bean.getBtf_tons());

						// REMARKS
						compare(rowDelta, "Principle Remarks", oldBean.getPrincipleRemarks(),
								bean.getPrincipleRemarks());
						compare(rowDelta, "FrontLine Remarks", oldBean.getFrontLineRemarks(),
								bean.getFrontLineRemarks());

						if (rowDelta.length() > 0) {
							masterLog.append("Row[ID:").append(bean.getBtl_id()).append("] ");
							masterLog.append("Voyage[").append(bean.getVesselCode() + bean.getVoyageId()).append("]: ");
							masterLog.append(rowDelta).append("\n");
						}
					}

					String notesJson = (bean.getNotes() != null) ? mapper.writeValueAsString(bean.getNotes()) : "{}";

					Timestamp eta = convertToTimestampEDit(bean.getEta());

					jdbcTemplate.update(BtlReportsQueryUtil.UPDATE_BTL_REPORT, new Object[] { serviceId, vesselId,
							VoyageId, bean.getVesselCode(), bean.getVoyageId(), eta, bean.getPol(), bean.getBsa(),
							nz(bean.getTonnage()), bean.getDestination(), nz(bean.getTeus()), nz(bean.getTons()),
							userDetails.getUserId(),

							nz(bean.getProjection_20ft()), nz(bean.getProjection_40ft()), nz(bean.getProjection_40rf()),
							nz(bean.getProjection_teus()), nz(bean.getProjectionTonnage()),

							nz(bean.getBooking_20ft()), nz(bean.getBooking_40ft()), nz(bean.getBooking_40rf()),
							nz(bean.getBooking_teus()), nz(bean.getBookingTonnage()),

							nz(bean.getLoading_20ft()), nz(bean.getLoading_40ft()), nz(bean.getLoading_40rf()),
							nz(bean.getLoading_teus()), nz(bean.getLoadingTonnage()),

							nz(bean.getBsaProjectionVariance()), nz(bean.getBsaBookingVariance()),
							nz(bean.getBsaLoadingVariance()),

							nz(bean.getBtlTeu()), nz(bean.getBtlTonnage()), nz(bean.getBtl_proj_teu()),
							nz(bean.getBtl_proj_ton()),

							bean.getPrincipleRemarks(), bean.getFrontLineRemarks(), nz(bean.getProjection_20rf()),
							nz(bean.getBooking_20rf()), nz(bean.getLoading_20rf()), nz(bean.getBtf_teus()),
							nz(bean.getBtf_tons()), notesJson, sequence++, bean.getBtl_id() });

				}

			}

			if (masterLog.length() > 0) {
				String finalAuditLog = masterLog.toString();
				System.out.println("Final Changes Log:\n" + finalAuditLog);

				// Example SQL to save this single summary string to a history table:
				jdbcTemplate.update(BtlReportsQueryUtil.sqlInsertLog, new Object[] { userDetails.getUserId(), vesselId,
						serviceId, "UPDATE", finalAuditLog, userDetails.getUserIpAddress() });
			}

			result.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public BtlReportsResultBean updatePTR(BtlReportsResultBean btlreportsresultbean) throws Exception {
		BtlReportsResultBean result = new BtlReportsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		final String serviceId = btlreportsresultbean.getVesselDtls().getServiceCode();
		final String vesselId = btlreportsresultbean.getVesselDtls().getVesselCode();
		final String instruction = btlreportsresultbean.getVesselDtls().getInstruction();
		final String headerBsa = btlreportsresultbean.getVesselDtls().getHeaderBsa();
		StringBuilder masterLog = new StringBuilder();
		ObjectMapper mapper = new ObjectMapper();

		try {

			int sequence = 1;
			for (BtLReportsBean bean : btlreportsresultbean.getlBtlReports()) {
				final String VoyageId = bean.getVesselCode() + bean.getVoyageId();

				// a row shown as new may already be saved (other tab, other user, other service): update it, never add it twice
				if (bean.getTracker_id() == null || bean.getTracker_id() == 0) {
					String keyVoyage = (bean.getVoyageNo() != null && !bean.getVoyageNo().isEmpty()) ? bean.getVoyageNo()
							: bean.getVoyageId();
					List<Integer> existing = jdbcTemplate.queryForList(BtlReportsQueryUtil.FIND_PTR_IDS_BY_KEYS,
							Integer.class, keyVoyage, bean.getPol(), bean.getDestination(), bean.getFpod());
					if (!existing.isEmpty()) {
						bean.setTracker_id(existing.get(0));
						bean.setVoyageId(keyVoyage);
						keepSavedValues(bean, getPerformanceTrackerById(existing.get(0)));
					}
				}

				if (bean.getTracker_id() == null || bean.getTracker_id() == 0) {

					Timestamp eta = convertToTimestampEDit(bean.getEta());
					String notesJson = (bean.getNotes() != null) ? mapper.writeValueAsString(bean.getNotes()) : "{}";

					String voyageNo = (bean.getVoyageNo() != null && !bean.getVoyageNo().isEmpty()) ? bean.getVoyageNo()
							: bean.getVoyageId();

					jdbcTemplate.update(BtlReportsQueryUtil.INSERT_PTR_REPORT, new Object[] { serviceId, vesselId,
							voyageNo, eta, bean.getPol(), bean.getDestination(),bean.getFpod(),
							nz(bean.getTonnage()), nz(bean.getBtlTeu()), nz(bean.getBtlTonnage()),

							nz(bean.getProjection_20ft()), nz(bean.getProjection_40ft()), nz(bean.getProjection_20rf()),
							nz(bean.getProjection_40rf()), nz(bean.getProjection_teus()),
							nz(bean.getProjectionTonnage()),

							nz(bean.getBooking_20ft()), nz(bean.getBooking_40ft()), nz(bean.getBooking_20rf()),
							nz(bean.getBooking_40rf()), nz(bean.getBooking_teus()), nz(bean.getBookingTonnage()),

							nz(bean.getLoading_20ft()), nz(bean.getLoading_40ft()), nz(bean.getLoading_20rf()),
							nz(bean.getLoading_40rf()), nz(bean.getLoading_teus()), nz(bean.getLoadingTonnage()),

							nz(bean.getBsaBookingVariance()), nz(bean.getBsaLoadingVariance()), bean.getFf_teus_pct(),
							bean.getFf_tons_pct(),

							bean.getSales_remarks(), bean.getBtlVsFore(), instruction, userDetails.getUserId() });
					
	                
	                Integer trackerId = jdbcTemplate.queryForObject(
	                        "select currval('performance_tracker_tracker_id_seq')",
	                        Integer.class
	                );

	                userlogDao.userLogForInsert(
	                        bean,
	                        trackerId.toString(),
	                        userDetails.getUserId()
	                );

				} else {

					Timestamp eta = convertToTimestampEDit(bean.getEta());
					
	                BtLReportsBean oldBean =
	                        getPerformanceTrackerById(bean.getTracker_id());

					jdbcTemplate.update(BtlReportsQueryUtil.UPDATE_PTR_REPORT,
							new Object[] { serviceId, vesselId, VoyageId, bean.getVesselCode(), bean.getVoyageId(), eta,
									bean.getPol(), bean.getBsa(), nz(bean.getTonnage()), bean.getDestination(),
									nz(bean.getTeus()), nz(bean.getTons()), userDetails.getUserId(),

									nz(bean.getProjection_20ft()), nz(bean.getProjection_40ft()),
									nz(bean.getProjection_40rf()), nz(bean.getProjection_teus()),
									nz(bean.getProjectionTonnage()),

									nz(bean.getBooking_20ft()), nz(bean.getBooking_40ft()), nz(bean.getBooking_40rf()),
									nz(bean.getBooking_teus()), nz(bean.getBookingTonnage()),

									nz(bean.getLoading_20ft()), nz(bean.getLoading_40ft()), nz(bean.getLoading_40rf()),
									nz(bean.getLoading_teus()), nz(bean.getLoadingTonnage()),

									nz(bean.getBsaProjectionVariance()), nz(bean.getBsaBookingVariance()),
									nz(bean.getBsaLoadingVariance()),

									nz(bean.getBtlTeu()), nz(bean.getBtlTonnage()), nz(bean.getBtl_proj_teu()),
									nz(bean.getBtl_proj_ton()),

									bean.getPrincipleRemarks(), bean.getSales_remarks(), bean.getBtlVsFore(),
									nz(bean.getProjection_20rf()), nz(bean.getBooking_20rf()),
									nz(bean.getLoading_20rf()), nz(bean.getBtf_teus()), nz(bean.getBtf_tons()),

									bean.getTracker_id() });
					
					BtLReportsBean newBean = getPerformanceTrackerById(bean.getTracker_id());
					
					   userlogDao.userLogForUpdate(
		                        oldBean,
		                        newBean,
		                        bean.getTracker_id().toString(),
		                        userDetails.getUserId()
		                );

				}

			}

			syncEta(savedVoyages(btlreportsresultbean.getlBtlReports()));

			result.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	private void compare(StringBuilder sb, String fieldLabel, Object oldVal, Object newVal) {
		String sOld = (oldVal == null) ? "" : String.valueOf(oldVal).trim();
		String sNew = (newVal == null) ? "" : String.valueOf(newVal).trim();

		if (!sOld.equals(sNew)) {
			if (sb.length() > 0)
				sb.append(", ");
			sb.append(fieldLabel).append(": ").append(sOld.isEmpty() ? "Empty" : sOld).append(" -> ")
					.append(sNew.isEmpty() ? "Empty" : sNew);
		}
	}

	public BtLReportsBean getById(Integer btlId) {
		try {
			String sql = "SELECT * FROM btl_report WHERE btl_id = ?";

			return jdbcTemplate.queryForObject(sql, new Object[] { btlId },
					new BeanPropertyRowMapper<>(BtLReportsBean.class));

		} catch (EmptyResultDataAccessException e) {
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public boolean checkRecordExist(BtlReportsResultBean btlreportsresultbean) throws Exception {
		try {
			String vessel = btlreportsresultbean.getVesselDtls().getVesselCode();
			String service = btlreportsresultbean.getVesselDtls().getServiceCode();

			if (vessel == null || vessel.isEmpty() && service == null || service.isEmpty()) {
				return false;
			}

			int count = jdbcTemplate.queryForObject(BtlReportsQueryUtil.check_btl_exist,
					new Object[] { service, vessel }, Integer.class);

			if (vessel == null || vessel.trim().isEmpty() && service == null || service.isEmpty()) {

				return true;
			}

			if (count > 0) {
				System.out.println("Duplicate Entry found: " + vessel + "and " + service);
				return true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public BtlReportsResultBean getList(BtlReportsResultBean bean) {
		BtlReportsResultBean resultBean = new BtlReportsResultBean();
		List<BtLReportsBean> list = new ArrayList<>();

		try {
			String sql = " \r\n" + "SELECT \r\n" + "    vesselname, \r\n" + "    serviceid,\r\n"
					+ "    STRING_AGG(DISTINCT x.vesselcode || x.voyageno, ', ' ORDER BY x.vesselcode || x.voyageno) AS voyageId,\r\n"
					+ " to_char(MIN(x.createddate), 'YYYY-MM-DD\"T\"HH24:MI:SS') AS createddate,  \r\n"
					+ "    to_char(MIN(x.modifieddate), 'YYYY-MM-DD\"T\"HH24:MI:SS') AS modifieddate, "
					+ "    min(x.createdby || ' - ' || em.emp_name) AS createdby \r\n" + "FROM btl_report x\r\n"
					+ "LEFT JOIN employee_master em ON x.createdby = em.emp_id\r\n" + "GROUP BY \r\n"
					+ "    x.vesselname,  \r\n" + "    x.serviceid\r\n" + "    \r\n"
					+ "ORDER BY min(createddate) DESC; ";

			list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BtLReportsBean.class));
			resultBean.setlBtlReports(list);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public BtlReportsResultBean trackerlist(BtlReportsResultBean bean) {
		BtlReportsResultBean resultBean = new BtlReportsResultBean();
		List<BtLReportsBean> list = new ArrayList<>();

		try {
//			String sql = "SELECT   \r\n" + "	                vesselcode as vesselname,   \r\n"
//					+ "	                serviceid,  \r\n"
//					+ "	                STRING_AGG(DISTINCT  x.voyageno, ', ' ORDER BY  x.voyageno) AS voyageId,  \r\n"
//					+ "				 to_char(MIN(x.createddate), 'YYYY-MM-DD') AS createddate,    \r\n"
//					+ "				    to_char(MIN(x.modifieddate), 'YYYY-MM-DD') AS modifieddate,  \r\n"
//					+ "	                min(x.createdby || ' - ' || em.emp_name) AS createdby   \r\n"
//					+ "	            FROM performance_tracker x  \r\n"
//					+ "	            LEFT JOIN employee_master em ON x.createdby = em.emp_id  \r\n"
//					+ "	            GROUP BY   \r\n" + "	                x.vesselcode,    \r\n"
//					+ "	                x.serviceid  \r\n" + "	                  \r\n"
//					+ "	            ORDER BY min(createddate) DESC";
			
			// Completeness signal for the list screen. Rolled up in TWO passes on purpose:
			// BSA/BTL belong to a (voyage, POL) group but are stored repeated on every POD row
			// of it, and historically only the group leader got a value — so a POL can hold
			// '316' on one POD row and '0' on another. A flat aggregate counts such a POL as
			// BOTH filled and missing. pol_state collapses each POL to a single has/hasn't
			// first, so the counts and the missing-port lists stay complementary.
			String sql = "WITH pol_state AS (\r\n" +
					"    SELECT vesselcode, serviceid, voyageno, Trim(pol) AS pol,\r\n" +
					"           MAX(CASE WHEN COALESCE(Trim(bsa), '') NOT IN ( '', '0' ) THEN 1 ELSE 0 END) AS has_bsa,\r\n" +
					"           MAX(CASE WHEN COALESCE(btlteu, 0) <> 0\r\n" +
					"                     OR COALESCE(btltonnage, 0) <> 0 THEN 1 ELSE 0 END)                AS has_btl\r\n" +
					"    FROM   performance_tracker\r\n" +
					"    GROUP  BY vesselcode, serviceid, voyageno, Trim(pol)\r\n" +
					"), pol_rollup AS (\r\n" +
					"    SELECT vesselcode, serviceid, voyageno,\r\n" +
					"           COUNT(*)::int      AS polcount,\r\n" +
					"           SUM(has_bsa)::int  AS bsapolcount,\r\n" +
					"           SUM(has_btl)::int  AS btlpolcount,\r\n" +
					"           string_agg(pol, ', ' ORDER BY pol) FILTER (WHERE has_bsa = 0) AS bsamissingpols,\r\n" +
					"           string_agg(pol, ', ' ORDER BY pol) FILTER (WHERE has_btl = 0) AS btlmissingpols\r\n" +
					"    FROM   pol_state\r\n" +
					"    GROUP  BY vesselcode, serviceid, voyageno\r\n" +
					")\r\n" +
					"SELECT x.vesselcode                               AS vesselId,\r\n" +
					"       x.serviceid,\r\n" + 
					"       x.voyageno                                 AS voyageId,\r\n" + 
					"       To_char(Min(x.createddate), 'YYYY-MM-DD')  AS createddate,\r\n" + 
					"       To_char(Min(x.modifieddate), 'YYYY-MM-DD') AS modifieddate,\r\n" + 
					"       Min(x.createdby\r\n" + 
					"           || ' - '\r\n" + 
					"           || em.emp_name)                        AS createdby,\r\n" +
					"       vm.vessel_name                             AS vesselname,\r\n" +
					"       Min(pr.polcount)                           AS polcount,\r\n" +
					"       Min(pr.bsapolcount)                        AS bsapolcount,\r\n" +
					"       Min(pr.btlpolcount)                        AS btlpolcount,\r\n" +
					"       Min(pr.bsamissingpols)                     AS bsamissingpols,\r\n" +
					"       Min(pr.btlmissingpols)                     AS btlmissingpols\r\n" +
					"FROM   performance_tracker x\r\n" +
					"       left join employee_master em\r\n" +
					"              ON x.createdby = em.emp_id\r\n" +
					"       left join vessel_master vm\r\n" +
					"              ON vm.vessel_code = x.vesselcode\r\n" +
					"       left join pol_rollup pr\r\n" +
					"              ON pr.vesselcode = x.vesselcode\r\n" +
					"             AND pr.serviceid  = x.serviceid\r\n" +
					"             AND pr.voyageno   = x.voyageno\r\n" +
					"GROUP  BY x.vesselcode,\r\n" +
					"          x.serviceid,\r\n" +
					"          x.voyageno,\r\n" +
					"          vm.vessel_name\r\n" +
					"ORDER  BY Min(x.createddate) DESC ";

			list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BtLReportsBean.class));
			resultBean.setlBtlReports(list);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public NoonReportEntryResultBean getNoonList(NoonReportEntryResultBean bean, String fromDate, String toDate,
			String vesselCode) {

		NoonReportEntryResultBean resultBean = new NoonReportEntryResultBean();
		List<NoonReportEntryBean> list = new ArrayList<>();
		try {

			list = namedParameterJdbcTemplate.query(BtlReportsQueryUtil.NOON_LIST_FILTERED,
					noonFilterParams(fromDate, toDate, vesselCode),
					new BeanPropertyRowMapper<>(NoonReportEntryBean.class));

			resultBean.setList(list);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			throw e;
		}

		return resultBean;
	}

	@Override
	public List<NoonReportEntryBean> getNoonVesselList() {

		List<NoonReportEntryBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(BtlReportsQueryUtil.NOON_VESSEL_LIST, new Object[] {},
					new BeanPropertyRowMapper<>(NoonReportEntryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	/**
	 * The whole period in four queries - header plus the three grids - rather than
	 * one round trip per noon report.
	 */
	@Override
	public NoonExportDataBean getNoonExportData(String fromDate, String toDate, String vesselCode) {

		NoonExportDataBean data = new NoonExportDataBean();
		try {
			Map<String, Object> params = noonFilterParams(fromDate, toDate, vesselCode);

			data.setHeaders(namedParameterJdbcTemplate.query(BtlReportsQueryUtil.NOON_EXPORT_HDR, params,
					new BeanPropertyRowMapper<>(NoonReportEntryBean.class)));

			data.setRunningHrs(namedParameterJdbcTemplate.query(BtlReportsQueryUtil.NOON_EXPORT_RUNNING_HRS, params,
					new BeanPropertyRowMapper<>(NoonExportCellBean.class)));

			data.setPurifier(namedParameterJdbcTemplate.query(BtlReportsQueryUtil.NOON_EXPORT_PURIFIER, params,
					new BeanPropertyRowMapper<>(NoonExportCellBean.class)));

			data.setConsumption(namedParameterJdbcTemplate.query(BtlReportsQueryUtil.NOON_EXPORT_CONSUMPTION, params,
					new BeanPropertyRowMapper<>(NoonExportCellBean.class)));

		} catch (DataAccessException e) {
			e.printStackTrace();
			throw e;
		}
		return data;
	}

	@Override
	public NoonReportEntryBean getNoonReportKey(String entryId) {

		Map<String, Object> params = new HashMap<>();
		params.put("entryId", entryId);
		try {
			return namedParameterJdbcTemplate.queryForObject(BtlReportsQueryUtil.NOON_EXPORT_DAY_KEY, params,
					new BeanPropertyRowMapper<>(NoonReportEntryBean.class));
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
	}

	private Map<String, Object> noonFilterParams(String fromDate, String toDate, String vesselCode) {
		Map<String, Object> params = new HashMap<>();
		params.put("fromDate", fromDate == null ? "" : fromDate.trim());
		params.put("toDate", toDate == null ? "" : toDate.trim());
		params.put("vesselCode", vesselCode == null ? "" : vesselCode.trim());
		return params;
	}

	@Override
	public List<BtLReportsBean> viewBTL(String vesselId, String sectorId) throws Exception {
		List<BtLReportsBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(BtlReportsQueryUtil.viewBTL, new Object[] { vesselId, sectorId },
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public List<BtLReportsBean> getActualVoyageDtlList(String vessel_code, String service_code, String flag,
			String voyageIds) throws Exception {
		List<BtLReportsBean> actualVoyageDtlList = new ArrayList<>();
		List<BtLReportsBean> actualvoyagePortList = new ArrayList<>();
		List<BtLReportsBean> resActualVoyageDtlList = new ArrayList<>();
		List<BtLReportsBean> tempActualVoyageDtlList = new ArrayList<>();
		int rowIndex = 1;
		String vesselCode = vessel_code.trim();
		String serviceCode = service_code.trim();
		String voyageCode = "";
		int voyageCount = 0;
		try {
			String voyageFilter;
			if (voyageIds != null && !voyageIds.trim().isEmpty()) {
				voyageFilter = "'" + voyageIds.replace(",", "','") + "'";
			} else {
				// Fallback to your original logic if no voyages are selected
				voyageFilter = jdbcTemplate.queryForObject(BtlReportsQueryUtil.GET_PRE_CURRENT_VOYAGES,
						new Object[] { vesselCode, serviceCode, vesselCode, serviceCode, vesselCode, serviceCode },
						String.class);
			}
			// String
			// prevAndCrntVoyages=jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.VOYAGES,
			// String.class);
			String actualQry = BtlReportsQueryUtil.GET_VOYAGE_DTL_PORT(voyageFilter);
			// actualQry+=(flag.equals("V"))?" limit 5) ":" limit 2) ";
			actualvoyagePortList = jdbcTemplate.query(actualQry, new BeanPropertyRowMapper<>(BtLReportsBean.class));

			for (BtLReportsBean portBean : actualvoyagePortList) {
				if (!portBean.getVoyageId().equals(voyageCode)) {
					voyageCode = portBean.getVoyageId();
					voyageCount++;
				}
				/* if (voyageCount < 3) { */
				Object[] params = new Object[] { portBean.getVoyageId(), portBean.getVoyageId(), serviceCode.trim(),
						portBean.getPortSequence() + "" };
				actualVoyageDtlList = jdbcTemplate.query(BtlReportsQueryUtil.GET_ACTUAL_VOYAGE_DTL, params,
						new BeanPropertyRowMapper<>(BtLReportsBean.class));

				for (BtLReportsBean voyageDtlBean : actualVoyageDtlList) {
					if (voyageDtlBean.getStartPort().equals(portBean.getStartPort())) {
						voyageDtlBean.setEts(portBean.getEts());
						String dateEta = voyageDtlBean.getEta();
						String dateEtb = voyageDtlBean.getEtb();
						String dateEts = voyageDtlBean.getEts();

						SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
						Date dEta = null;
						Date dEtb = null;
						Date dEts = null;
						try {
							dEta = format.parse(dateEta);
							dEtb = format.parse(dateEtb);
							dEts = format.parse(dateEts);
							long portDiff = dEts.getTime() - dEtb.getTime();
							long portMins = portDiff / (60 * 1000) % 60;
							long portHours = portDiff / (60 * 60 * 1000) % 24;
							long portDays = portDiff / (24 * 60 * 60 * 1000);
							long totportHours = portDays * 24 + portHours;
							voyageDtlBean.setPortHour(totportHours + "");
							voyageDtlBean.setPortMin(portMins + "");

							long berthDiff = dEtb.getTime() - dEta.getTime();
							long berthMins = berthDiff / (60 * 1000) % 60;
							long berthHours = berthDiff / (60 * 60 * 1000) % 24;
							long berthDays = berthDiff / (24 * 60 * 60 * 1000);
							long totBerthHours = berthDays * 24 + berthHours;
							voyageDtlBean.setBerthingHour(totBerthHours + "");
							voyageDtlBean.setBerthingMin(berthMins + "");
						} catch (Exception e) {
							e.printStackTrace();
						}
						// voyageDtlBean.setRemark(portBean.getRemark());
						voyageDtlBean.setVoyageId(portBean.getVoyageId());
						voyageDtlBean.setVesselCode(portBean.getVesselCode());
//						VoyageScheduleDtlBean distanceBean = getDistance(voyageDtlBean.getStartPort(), voyageDtlBean.getEndPort(), service_code);
//						if (distanceBean.getDistance() != null && !distanceBean.getDistance().isEmpty())
//							voyageDtlBean.setDistance(distanceBean.getDistance());
//						else
//							voyageDtlBean.setDistance("0");
						resActualVoyageDtlList.add(voyageDtlBean);
					}

				}

			}

			for (int index = resActualVoyageDtlList.size() - 1; index >= 0; index--) {
				BtLReportsBean dtlBean = new BtLReportsBean();
				dtlBean = resActualVoyageDtlList.get(index);

				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("actualVoyage");
				dtlBean.setVoyageFlag("actualVoyage");
				dtlBean.setVesselCode(dtlBean.getVesselCode() + "-");
				if (dtlBean.getSpeed().equals("0") || dtlBean.getSpeed().equals("0.00")
						|| dtlBean.getSpeed().equals("0.0")) {
					dtlBean.setSteamingHour("=QUOTIENT(0,1)");
					dtlBean.setSteamingMin("=MOD(0,1)");
				} else {
					dtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
					dtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
				}
				// dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D"
				// + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E" +
				// rowIndex
				// + "))");

				rowIndex++;
				resActualVoyageDtlList.set(index, dtlBean);
				tempActualVoyageDtlList.add(resActualVoyageDtlList.get(index));
			}

			String lastVoyage = null;
			if (tempActualVoyageDtlList.size() > 0) {
				lastVoyage = tempActualVoyageDtlList.get(tempActualVoyageDtlList.size() - 1).getVesselCode().trim()
						+ tempActualVoyageDtlList.get(tempActualVoyageDtlList.size() - 1).getVoyageId();
			}
			List<BtLReportsBean> planVoyageList = new ArrayList<>();
			List<BtLReportsBean> lastVoyagePlanList = jdbcTemplate.query(
					BtlReportsQueryUtil.getPlanLastVoyageDtl(voyageFilter, lastVoyage),
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
			if (lastVoyagePlanList != null && lastVoyagePlanList.size() > 0) {
				planVoyageList.addAll(lastVoyagePlanList);
			}
			List<BtLReportsBean> otherPlanList = jdbcTemplate.query(
					BtlReportsQueryUtil.getPlanVoyageDtl(voyageFilter, lastVoyage, service_code),
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
			if (otherPlanList != null && otherPlanList.size() > 0) {
				planVoyageList.addAll(otherPlanList);
			}

			for (BtLReportsBean dtlBean : planVoyageList) {
				dtlBean.setVoyageId(dtlBean.getVoyageId().replace(dtlBean.getVesselCode().trim(), ""));
				if (dtlBean.getSpeed().equals("0") || dtlBean.getSpeed().equals("0.00")
						|| dtlBean.getSpeed().equals("0.0")) {
					dtlBean.setSteamingHour("=QUOTIENT(0,1)");
					dtlBean.setSteamingMin("=MOD(0,1)");
				} else {
					dtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
					dtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
				}
				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex
						+ "),'HOURS',E" + rowIndex + "))");
				// dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G"
				// + rowIndex + ",'MINUTES',I" + rowIndex + "),'HOURS',H" +
				// rowIndex
				// + "))");
				dtlBean.setFlag("planVoyage");
				dtlBean.setVoyageFlag("planVoyage");
				rowIndex++;
			}

			tempActualVoyageDtlList.addAll(planVoyageList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempActualVoyageDtlList;
	}

	@Override
	public List<BtLReportsBean> getVoyageScheduleDtlList(String vesselCode, String serviceCode,
			List<BtLReportsBean> portList, String speed, int actualVoyageLength, String lastActualVoyageId,
			String lastActualEts, String flag, String actulaVoyageIds, String voyageIds) throws Exception {
		// lastActualEts = "";
		List<BtLReportsBean> voyageScheduleDtlList = new ArrayList<>();
		List<BtLReportsBean> tempVoyageScheduleDtlList = new ArrayList<>();
		Map<Integer, BtLReportsBean> portCodeMap = new TreeMap<>();
		Map<Integer, BtLReportsBean> tempPortCodeMap = new TreeMap<>();
		List<BtLReportsBean> actualvoyagePortList = new ArrayList<>();
		DecimalFormat voyageFormat = new DecimalFormat("0000");
		String voyageCode = "";
		int index = 0;
		int voyageIndex = 1;
		speed = "14";
		try {
			int rowIndex = 1;
			String actualVoyagePrefix = "";
			String actualVoyageStr = "";

			String voyageFilter;
			if (voyageIds != null && !voyageIds.trim().isEmpty()) {
				voyageFilter = "'" + voyageIds.replace(",", "','") + "'";
			} else {
				voyageFilter = "";
			}

			String sql = "";

			if (!voyageFilter.isEmpty()) {

				sql = "SELECT * FROM ("
						+ "SELECT vs.vessel_schedule_id as vesselScheduleId, vvs.VOYAGE_ID as voyageId, "
						+ "vvsd.PORT_CODE as startPort, vvsd.ETA as eta, vvsd.END_PORT as endPort, "
						+ "vvsd.port_sequence as portSequence, vvsd.DISTANCE as distance, "
						+ "round(vvsd.SPEED::numeric,2) as speed, vvsd.STEAMING_HOUR as steamingHour, "
						+ "vvsd.STEAMING_MIN as steamingMin, vvsd.VSL_VOY_SCH_DTL_RMKS as remark, "
						+ "is_hide as hidePortFlag, out_value outValue, zone_value zoneValue, "
						+ "vsm.total_capacity AS bsa, vsm.total_weight AS tonnage, "
						+ "CASE WHEN leg_dec = '0' THEN '' ELSE leg_dec END AS leg "
						+ "FROM vessel_schedule vs, VSL_VOYAGE_SCHEDULE vvs, VSL_VOYAGE_SCHEDULE_DTL vvsd, vessel_service_master vsm "
						+ "WHERE vs.vessel_schedule_id = vvs.vessel_schedule_id "
						+ "AND vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID "
						+ "AND vs.service_code = vsm.sector_code AND vsm.vessel_code = vs.vessel_code "
						+ "AND vvs.VOYAGE_ID IN (" + voyageFilter + ") ";
			} else {
				sql = BtlReportsQueryUtil.GET_SCHEDULE_DTL;
			}

			if (!actulaVoyageIds.isEmpty()) {
				sql += " and voyage_id not in (" + actulaVoyageIds + ") ";
			}
			sql += " AND SERVICE_CODE='" + serviceCode.trim()
					+ "' and voyage_id not in (select voyage_id from voyage v where v.VESSEL_id ='" + vesselCode.trim()
					+ "' and v.sector_id ='" + serviceCode.trim() + "')";
			sql += " order by eta::timestamp,cast(regexp_replace(substring(voyage_id,position('-' in voyage_id)+1), '[^\\d]', '', 'g') as int), vvsd.port_sequence "
					+ ") t1 ";

			if (!voyageFilter.isEmpty()) {
				voyageScheduleDtlList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BtLReportsBean.class));
			} else {

				voyageScheduleDtlList = jdbcTemplate.query(sql,
						new Object[] { vesselCode.trim(), serviceCode.trim(), vesselCode.trim(), serviceCode.trim(),
								vesselCode.trim(), serviceCode.trim() },
						new BeanPropertyRowMapper<>(BtLReportsBean.class));
			}

			System.out.print(sql);
			for (BtLReportsBean obj : portList) {
				portCodeMap.put(obj.getPortSequence(), obj);
			}

			if (voyageScheduleDtlList.size() > 0) {
				tempVoyageScheduleDtlList.addAll(voyageScheduleDtlList);
			}


			String lastEta = "";
			String lastDistance = "";
			String lastSpeed = "";
			if (actualVoyageLength > 0)
				rowIndex = actualVoyageLength + 1;
			for (BtLReportsBean dtlBean : voyageScheduleDtlList) {
				dtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex
						+ "),'HOURS',E" + rowIndex + "))");
				dtlBean.setEts("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G" + rowIndex + ",'MINUTES',I" + rowIndex
						+ "),'HOURS',H" + rowIndex + "))");
				rowIndex++;
				// String distance = getDistance(dtlBean.getStartPort(),
				// dtlBean.getEndPort());
				if (dtlBean.getDistance() != null && !dtlBean.getDistance().isEmpty())
					dtlBean.setDistance(dtlBean.getDistance());
				else
					dtlBean.setDistance("0");
				SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				SimpleDateFormat etaFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				Date eta = sformat.parse(dtlBean.getEta());
				dtlBean.setEta(etaFormat.format(eta));
				lastEta = dtlBean.getEta();
				lastDistance = dtlBean.getDistance();
				lastSpeed = dtlBean.getSpeed();
				String voyageId = dtlBean.getVoyageId();
				dtlBean.setVoyageId(voyageId.substring(voyageId.indexOf("-") + 1, voyageId.length()).trim());
				dtlBean.setFlag("E");
				dtlBean.setVesselCode(dtlBean.getVesselCode().trim().concat("-"));
				if (dtlBean.getApprovedBy() != null) {
					dtlBean.setVoyageStatus("Approved");
				} else {
					dtlBean.setVoyageStatus("Pending");
				}
				if (dtlBean.getPublishedBy() != null) {
					dtlBean.setVoyageStatus("Published");
				}
				if (dtlBean.getHidePortFlag().equalsIgnoreCase("Y")) {
					dtlBean.setHidePort(true);
				} else {
					dtlBean.setHidePort(false);
				}

				index++;
			}

			if (index == 1) {
				for (BtLReportsBean obj : portList) {
					portCodeMap.put(obj.getPortSequence(), obj);
				}
				int voyageNum = Integer.parseInt(voyageCode.replaceAll("[^0-9]", ""));
				voyageNum++;
				String voyageStr = voyageFormat.format(voyageNum);
				String voyagePrefix = voyageCode.substring(0, voyageCode.indexOf(voyageCode.replaceAll("[^0-9]", "")));
				for (Integer portId : portCodeMap.keySet()) {
					BtLReportsBean remainingDtlBean = new BtLReportsBean();
					BtLReportsBean portListBean = new BtLReportsBean();
					portListBean = portCodeMap.get(portId);
					remainingDtlBean.setStartPort(portListBean.getStartPort());
					remainingDtlBean.setEndPort(portListBean.getEndPort());
					// String distance =
					// getDistance(remainingDtlBean.getStartPort(),
					// remainingDtlBean.getEndPort());
					if (portListBean.getDistance() != null)
						remainingDtlBean.setDistance(portListBean.getDistance());
					else
						remainingDtlBean.setDistance("0");
					remainingDtlBean.setVesselCode(vesselCode.trim().concat("-"));
					remainingDtlBean.setVoyageId(voyagePrefix.concat(voyageStr));
					remainingDtlBean.setSpeed(portListBean.getSpeed().trim());
					remainingDtlBean.setBerthingHour(portListBean.getBerthingHour());
					remainingDtlBean.setBerthingMin(portListBean.getBerthingMin());
					remainingDtlBean.setPortHour(portListBean.getPortHour());
					remainingDtlBean.setPortMin(portListBean.getPortMin());
					remainingDtlBean.setOutValue(portListBean.getOutValue());
					remainingDtlBean.setZoneValue(portListBean.getZoneValue());
					remainingDtlBean.setLeg(portListBean.getLeg());
					remainingDtlBean.setFlag("S");
					remainingDtlBean.setVoyageStatus("Pending");

					if (portListBean.getSteamingHour() != null && portListBean.getSteamingMin() != null) {
						remainingDtlBean.setSteamingHour(portListBean.getSteamingHour());
						remainingDtlBean.setSteamingMin(portListBean.getSteamingMin());

					} else if (!remainingDtlBean.getSpeed().equals("0")) {
						remainingDtlBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
						remainingDtlBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
					} else {
						remainingDtlBean.setSteamingHour("=QUOTIENT(0,1)");
						remainingDtlBean.setSteamingMin("=MOD(0,1)");
					}
					tempVoyageScheduleDtlList.add(remainingDtlBean);
					rowIndex++;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempVoyageScheduleDtlList;
	}

	@Override
	public List<BtLReportsBean> getPortList(String sectorId) throws Exception {
		List<BtLReportsBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_PORT_LIST, new Object[] { sectorId },
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@SuppressWarnings("deprecation")
	@Override
	public List<EmployeeBean> getAgentList(List<BtLReportsBean> portList, String vesselCode, String serviceCode) {
		List<EmployeeBean> agentList = new ArrayList<>();
		List<EmployeeBean> employeeTableList = new ArrayList<>();
		List<EmployeeBean> resEmailList = new ArrayList<>();
		int vesselScheduleId = 0;
		try {

			employeeTableList = jdbcTemplate.query(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_DTL,
					new Object[] { serviceCode.trim() }, new BeanPropertyRowMapper<>(EmployeeBean.class));

			try {
				vesselScheduleId = jdbcTemplate.queryForInt(ScheduleVoyageQueryUtil.GET_VESSEL_SCHEDULE_ID_FOR_MAIL,
						vesselCode.trim(), serviceCode.trim());
				for (EmployeeBean employeeBean : employeeTableList) {
					if (employeeBean.getEmailId() != null) {
						if (employeeBean.getEmailId().indexOf(",") != -1) {
							String emailIds[] = employeeBean.getEmailId().split(",");
							for (String email : emailIds) {
								EmployeeBean emailBean = new EmployeeBean();
								emailBean.setEmailId(email);
								emailBean.setVesselScheduleId(vesselScheduleId);
								emailBean.setServiceCode(serviceCode);
								agentList.add(emailBean);
							}
						} else {
							employeeBean.setVesselScheduleId(vesselScheduleId);
							agentList.add(employeeBean);
						}

					}
				}
				Map receivedEmail = jdbcTemplate.queryForMap(ScheduleVoyageQueryUtil.GET_EMAIL_BANK_SERV_LOG_DTL,
						new Object[] { serviceCode.trim() });
				for (EmployeeBean agentBean : agentList) {
					if (receivedEmail.get("email") != null) {
						if (receivedEmail.get("email").toString().indexOf(",") != -1) {
							String receivedEmailIds[] = receivedEmail.get("email").toString().split(",");
							for (String emailId : receivedEmailIds) {
								if (agentBean.getEmailId().equalsIgnoreCase(emailId))
									agentBean.setChecked(true);
							}
						} else {
							if (agentBean.getEmailId().equalsIgnoreCase(receivedEmail.get("email").toString()))
								agentBean.setChecked(true);

						}
					}
					resEmailList.add(agentBean);
				}
			} catch (EmptyResultDataAccessException ex) {

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

	public Timestamp convertToTimestamp(String etaStr) throws Exception {
		if (etaStr == null || etaStr.isEmpty()) {
			return null;
		}

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date date = sdf.parse(etaStr);

		return new Timestamp(date.getTime());
	}

	public Timestamp convertToTimestampEDit(String etaStr) throws Exception {
		if (etaStr == null || etaStr.isEmpty()) {
			return null;
		}

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date date = sdf.parse(etaStr);

		return new Timestamp(date.getTime());
	}

	public Timestamp convertToTimestampUnified(String etaStr) {
		if (etaStr == null || etaStr.trim().isEmpty()) {
			return null;
		}

		// Define all 3 possible incoming formats
		String[] formats = { "MM/dd/yy HH:mm", // Excel Upload (12/27/25 3:30)
				"dd-MM-yyyy HH:mm", // Normal Save (06-12-2025 3:30)
				"yyyy-MM-dd HH:mm", // Edit/New Row (2026-02-26 3:30)
				"dd/MM/yyyy HH:mm" // Fallback format
		};

		for (String format : formats) {
			try {
				SimpleDateFormat sdf = new SimpleDateFormat(format);
				sdf.setLenient(false); // Ensures strict matching
				return new Timestamp(sdf.parse(etaStr).getTime());
			} catch (Exception e) {
				// Log or ignore, move to next format
			}
		}

		System.err.println("Failed to parse date: " + etaStr);
		return null;
	}

	private Object nz(Object val) {
		if (val == null)
			return null;
		if (val instanceof String && ((String) val).trim().isEmpty())
			return null;
		return val;
	}

	@Override
	public BtlReportsResultBean searchInvoiceDtl(BtLReportsBean objQuotationsummaryBean) throws Exception {

		BtlReportsResultBean objResultBean = new BtlReportsResultBean();
		try {
			List<BtlReportLogBean> eventlog = jdbcTemplate.query(BtlReportsQueryUtil.Btl_log_Report,
					new Object[] { objQuotationsummaryBean.getVesselName(), objQuotationsummaryBean.getServiceId() },
					new BeanPropertyRowMapper<>(BtlReportLogBean.class));
			objResultBean.setlBtlLogReports(eventlog);
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setSuccess(false);

		}
		return objResultBean;
	}

	@Override
	public List<VesselDetailsBean> getVoyageListByVesselService(String vesselCode, String serviceCode)
			throws Exception {

		List<VesselDetailsBean> voyageList = new ArrayList<>();
		try {
			// String cleanedVessel = vesselCode.contains(" ") ? vesselCode.split(" ")[0] :
			// vesselCode;

			voyageList = jdbcTemplate.query(BtlReportsQueryUtil.GET_VOYAGE_LIST,
					new Object[] { vesselCode, vesselCode, serviceCode }, new BeanPropertyRowMapper<>(VesselDetailsBean.class));

		} catch (Exception e) {
			e.printStackTrace();

		}
		return voyageList;
	}
	


	@Override
	public List<String> getExistingVoyageIds(String vesselCode, String serviceCode, String voyageIds) throws Exception {
		List<String> existingIds = new ArrayList<>();
		try {
			// vesselCode here would be 'FYMD-'
			existingIds = jdbcTemplate.queryForList(BtlReportsQueryUtil.GET_EXISTING_BTL_VOYAGES,
					new Object[] { vesselCode, serviceCode }, String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return existingIds;
	}

	@Override
	public List<BtLReportsBean> getBtlReportData(String vesselCode, String serviceCode, String voyageIds)
			throws Exception {
		List<BtLReportsBean> btlDataList = new ArrayList<>();
		try {

			String formattedIds = "'" + voyageIds.replace(",", "','") + "'";

			String finalSql = String.format(BtlReportsQueryUtil.GET_SAVED_BTL_REPORT_DATA, formattedIds);

			btlDataList = jdbcTemplate.query(finalSql, new Object[] { vesselCode, serviceCode },
					new BeanPropertyRowMapper<>(BtLReportsBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return btlDataList;
	}

	@Override
	public List<BtLReportsBean> getPerfomancetraker(String vesselCode, String serviceCode, String voyageIds)
			throws Exception {
		List<BtLReportsBean> btlDataList = new ArrayList<>();
		try {

			String formattedIds = Arrays.stream(voyageIds.split(",")).map(String::trim)
					.filter(s -> s != null && !s.isEmpty()).map(s -> "'" + s + "'").collect(Collectors.joining(","));

			 String finalSql = String.format(BtlReportsQueryUtil.getPerfomancetraker, formattedIds);

			btlDataList = jdbcTemplate.query(finalSql, new BeanPropertyRowMapper<>(BtLReportsBean.class));

			applyBsaDefault(btlDataList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return btlDataList;
	}

	@Override
	public boolean voyageExists(String voyage) {

		String sql = "SELECT COUNT(*) FROM voyage WHERE voyage_id = ?";

		Integer count = jdbcTemplate.queryForObject(sql, new Object[] { voyage }, Integer.class);

		return count != null && count > 0;
	}

	@Override
	public boolean isVoyageAlreadyReported(String vesselCode, String voyage) {
		String sql = "SELECT COUNT(*) FROM btl_report WHERE vesselcode=? and voyageno = ?";

		Integer count = jdbcTemplate.queryForObject(sql, new Object[] { vesselCode, voyage }, Integer.class);
		return count != null && count > 0;
	}

	@Override
	public BtlReportsResultBean getForecast(BtLReportsBean objQuotationsummaryBean) throws Exception {

		BtlReportsResultBean objResultBean = new BtlReportsResultBean();

		Map<String, Object> params = new HashMap<>();

		// Step 1: Get POL ISO list
		List<String> polIsoList = objQuotationsummaryBean.getPolList();

		// Step 2: Query to fetch PORT_CODE
		String sql = "SELECT PORT_CODE FROM port_master WHERE port_iso_code IN (:polIsoList)";

		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("polIsoList", polIsoList);

		List<String> portCodeList = namedParameterJdbcTemplate.queryForList(sql, queryParams, String.class);

		// Step 3: Put fetched PORT_CODE into params
		params.put("polList", portCodeList);
		params.put("voyageList", objQuotationsummaryBean.getVoyageList());
		if (objQuotationsummaryBean.getVoyageList() == null || objQuotationsummaryBean.getVoyageList().isEmpty()) {
			params.remove("voyageList");
		}
		try {
			List<ForeCastDtlBean> list = namedParameterJdbcTemplate.query(BtlReportsQueryUtil.getForecastDtlList,
					params, new BeanPropertyRowMapper<>(ForeCastDtlBean.class));

			if (list == null || list.isEmpty()) {
				objResultBean.setForecastDtlList(new ArrayList<>());
				objResultBean.setSuccess(true);
				objResultBean.setMessage("No forecast data found for the selected ports.");
				return objResultBean;
			}

			// 2. Extract voyages
			Set<String> voyageSet = new HashSet<>();
			for (ForeCastDtlBean row : list) {
				if (row.getVslVoy() != null && !row.getVslVoy().isEmpty()) {
					voyageSet.add(row.getVslVoy());
				}
			}

			List<String> voyageList = new ArrayList<>(voyageSet);

			if (voyageList.isEmpty()) {
				objResultBean.setForecastDtlList(list);
				objResultBean.setVoyList(new ArrayList<>());
				objResultBean.setPodMap(new HashMap<>());
				objResultBean.setSuccess(true);
				return objResultBean;
			}

			// 3. Build POD map
			Map<String, List<String>> podMap = new HashMap<>();

			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(
					BtlReportsQueryUtil.getPodsByVoyage, Collections.singletonMap("voyageList", voyageList));

			for (Map<String, Object> row : rows) {
				String voyageId = (String) row.get("voyage_id");
				String pod = (String) row.get("pod");

				podMap.computeIfAbsent(voyageId, k -> new ArrayList<>()).add(pod);
			}

			enrichForecastWithBsaBtl(list);

			objResultBean.setForecastDtlList(list);
			objResultBean.setVoyList(voyageList);
			objResultBean.setPodMap(podMap);
			objResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setSuccess(false);

		}
		return objResultBean;
	}
	
	
	
	@Override
	public BtlReportsResultBean getsearchdata(BtLReportsBean objQuotationsummaryBean) throws Exception {

		BtlReportsResultBean objResultBean = new BtlReportsResultBean();

		String country = objQuotationsummaryBean.getCountry();

		Map<String, Object> params = new HashMap<>();

		List<String> polIsoList = objQuotationsummaryBean.getPolList();

		String sql = "SELECT PORT_CODE FROM port_master WHERE port_iso_code IN (:polIsoList)";

		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("polIsoList", polIsoList);
		List<String> portCodeList = namedParameterJdbcTemplate.queryForList(sql, queryParams, String.class);
		params.put("polList", portCodeList);
		params.put("voyageList", objQuotationsummaryBean.getVoyageList());

		String checkSql = "SELECT COUNT(*) FROM salesforecast_report "
		        + "WHERE country_code = :countryCode "
		        + "AND vsl_voy = :vslVoy "
		        + "AND TRIM(pol) IN (:polList)";

		try {
			Set<String> voyageSet = new HashSet<>();
			List<ForeCastDtlBean> list = namedParameterJdbcTemplate.query(BtlReportsQueryUtil.getsearchdata, params,
					new BeanPropertyRowMapper<>(ForeCastDtlBean.class));

			if (list == null || list.isEmpty()) {
				objResultBean.setForecastDtlList(new ArrayList<>());
				objResultBean.setSuccess(true);
				objResultBean.setMessage("No forecast data found for the selected ports.");
				return objResultBean;
			}

			// 2. Extract voyages
			for (ForeCastDtlBean row : list) {

				String polCode = "";

				if (row.getPol() != null && row.getPol().contains("-")) {
					polCode = row.getPol().split("-")[1].trim();
				} else {
					polCode = row.getPol();
				}
				
				Map<String, Object> checkparams = new HashMap<>();

				checkparams.put("countryCode", country);
				checkparams.put("vslVoy", row.getVslVoy());
				checkparams.put("polList", portCodeList);

				Integer count = namedParameterJdbcTemplate.queryForObject(checkSql,checkparams,Integer.class);

			

				if (count != null && count > 1) {

					objResultBean.setSuccess(false);

					objResultBean.setMessage("Duplicate forecast already exists for Voyage : " + row.getVslVoy()
							+ " and POL : " + polCode);
					objResultBean.setSuccess(false);

					objResultBean.setForecastDtlList(new ArrayList<>());

					return objResultBean;
				}
			}
			for (ForeCastDtlBean row : list) {
				if (row.getVslVoy() != null && !row.getVslVoy().isEmpty()) {
					voyageSet.add(row.getVslVoy());
				}
			}

			List<String> voyageList = new ArrayList<>(voyageSet);

			if (voyageList.isEmpty()) {
				objResultBean.setForecastDtlList(list);
				objResultBean.setVoyList(new ArrayList<>());
				objResultBean.setPodMap(new HashMap<>());
				objResultBean.setSuccess(true);
				return objResultBean;
			}

			// 3. Build POD map
			Map<String, List<String>> podMap = new HashMap<>();

			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(
					BtlReportsQueryUtil.getPodsByVoyage, Collections.singletonMap("voyageList", voyageList));

			for (Map<String, Object> row : rows) {
				String voyageId = (String) row.get("voyage_id");
				String pod = (String) row.get("pod");

				podMap.computeIfAbsent(voyageId, k -> new ArrayList<>()).add(pod);
			}

			enrichForecastWithBsaBtl(list);

			objResultBean.setForecastDtlList(list);
			objResultBean.setVoyList(voyageList);
			objResultBean.setPodMap(podMap);
			objResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			objResultBean.setSuccess(false);

		}
		return objResultBean;
	}
	
	
	@Override
	public List<SelectivityBean> getCustomerTypeList() throws Exception {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(BtlReportsQueryUtil.GET_CUSTOMER_SHORTNAME_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCustomerTypeList", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}
	
	@Override
	public List<SelectivityBean> getcountrybasedport(String countryCode) throws Exception {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			boolean isAgent = userDetails.isAgent();

	        List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
	        
	        StringBuilder sql = new StringBuilder(BtlReportsQueryUtil.getcountrybasedport);
	        
	        if (isAgent) {
	            String userPorts = userDetails.getUserPortStr();
	            if (userPorts != null && !userPorts.isEmpty()) {
	                sql.append(" AND port_code IN (").append(userPorts).append(") ");
	            }
	        }
	        
	        sql.append(" ORDER BY port_iso_code ASC ");

	        // 3. Execute the query
	        List<SelectivityBean> lselectivityBean = jdbcTemplate.query(
	            sql.toString(), 
	            new Object[]{countryCode}, 
	            new BeanPropertyRowMapper<>(SelectivityBean.class)
	        ); 
	        
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBean.getText().trim();
					selectivityBean.getId().trim();
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortList", e);
			e.printStackTrace();
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}
		
	
	@Override
	public BtlReportsResultBean getAgentForecastList(BtlReportsResultBean bean) {

	    BtlReportsResultBean resultBean = new BtlReportsResultBean();
	    List<ForeCastDtlBean> list = new ArrayList<>();

	    UserDetail userDetails = (UserDetail) SecurityContextHolder
	            .getContext().getAuthentication().getPrincipal();

	    boolean isAgent = userDetails.isAgent();
	    String userId = userDetails.getUserId();
	    String userPorts = userDetails.getUserPortStr();
	    
	    List<String> isoPortList = jdbcTemplate.queryForList(
	            "SELECT DISTINCT port_iso_code FROM port_master WHERE port_code IN (" + userPorts + ")",
	            String.class);

	    String isoPorts = isoPortList.stream()
	            .map(port -> "'" + port.trim() + "'")
	            .collect(Collectors.joining(","));

	    try {
	        String sql;
	        Object[] params;
        
	        if (isAgent) {
	        	
	        	  if (userPorts == null || userPorts.trim().isEmpty()) {

	        	        resultBean.setSuccess(true);
	        	        resultBean.setForecastDtlList(new ArrayList<>());

	        	        return resultBean;
	        	    }

	            sql = "SELECT " +
	                  " x.country_code AS countryCode, " +
	                  " cm.country_name AS countryName, " +
	                  " x.pol AS pol, " +
	                  " x.vsl_voy AS vslVoy, " +
	                  " x.vessel ||'-' || vs.vessel_name AS vessel, " +
	                  " COALESCE(vs.vessel_name, x.vessel) AS vesselName, " +
	                  " (x.created_by || ' - ' || em.emp_name) AS createdBy, " +
	                  " TO_CHAR(MAX(COALESCE(x.modified_date, x.created_date)), 'DD-MM-YYYY HH24:MI') AS modifiedDate, " +
	                  // Size of the forecast, so the list shows something other than labels.
	                  // TEU formula mirrors the grid's own: (20ft + 20rf) + 2 x (40ft + 40rf).
	                  // tons is varchar on salesforecast_report but every row is numeric today;
	                  // NULLIF guards a blank rather than letting the cast abort the list.
	                  " COUNT(*)::int AS custCount, " +
	                  " SUM(COALESCE(x.f20,0) + COALESCE(x.f20rf,0) " +
	                  "     + 2*(COALESCE(x.f40,0) + COALESCE(x.f40rf,0)))::int AS totalTeus, " +
	                  " ROUND(SUM(COALESCE(NULLIF(TRIM(x.tons),'')::numeric, 0)), 2) AS totalTons " +
	                  "FROM salesforecast_report x " +
	                  "LEFT JOIN employee_master em " +
	                  "       ON x.created_by = em.emp_id " +
	                  "LEFT JOIN country_master cm " +
	                  "       ON cm.country_id = x.country_code " +
	                  "LEFT JOIN vessel_master vs " +
	                  "       ON vs.vessel_code = x.vessel " +
	                //  "WHERE x.pol = ? " +
	                "WHERE  trim(x.pol) IN (" + isoPorts  + ") " +
	                  "GROUP BY " +
	                  " x.country_code, " +
	                  " cm.country_name, " +
	                  " x.pol, " +
	                  " x.vsl_voy, " +
	                  " x.vessel, " +
	                  " vs.vessel_name, " +
	                  " x.created_by, " +
	                  " em.emp_name " +
	                  "ORDER BY MAX(COALESCE(x.modified_date, x.created_date)) DESC";

//	            params = new Object[]{userId};
	        } else {

	            sql = "SELECT " +
	                  " x.country_code AS countryCode, " +
	                  " cm.country_name AS countryName, " +
	                  " x.pol AS pol, " +
	                  " x.vsl_voy AS vslVoy, " +
	                  " x.vessel ||'-' || vs.vessel_name  AS vessel, " +
	                  " COALESCE(vs.vessel_name, x.vessel) AS vesselName, " +
	                  " (x.created_by || ' - ' || em.emp_name) AS createdBy, " +
	                  " TO_CHAR(MAX(COALESCE(x.modified_date, x.created_date)), 'DD-MM-YYYY HH24:MI') AS modifiedDate, " +
	                  // Size of the forecast, so the list shows something other than labels.
	                  // TEU formula mirrors the grid's own: (20ft + 20rf) + 2 x (40ft + 40rf).
	                  // tons is varchar on salesforecast_report but every row is numeric today;
	                  // NULLIF guards a blank rather than letting the cast abort the list.
	                  " COUNT(*)::int AS custCount, " +
	                  " SUM(COALESCE(x.f20,0) + COALESCE(x.f20rf,0) " +
	                  "     + 2*(COALESCE(x.f40,0) + COALESCE(x.f40rf,0)))::int AS totalTeus, " +
	                  " ROUND(SUM(COALESCE(NULLIF(TRIM(x.tons),'')::numeric, 0)), 2) AS totalTons " +
	                  "FROM salesforecast_report x " +
	                  "LEFT JOIN employee_master em " +
	                  "       ON x.created_by = em.emp_id " +
	                  "LEFT JOIN country_master cm " +
	                  "       ON cm.country_id = x.country_code " +
	                  "LEFT JOIN vessel_master vs " +
	                  "       ON vs.vessel_code = x.vessel " +
	                  "GROUP BY " +
	                  " x.country_code, " +
	                  " cm.country_name, " +
	                  " x.pol, " +
	                  " x.vsl_voy, " +
	                  " x.vessel, " +
	                  " vs.vessel_name, " +
	                  " x.created_by, " +
	                  " em.emp_name " +
	                  "ORDER BY MAX(COALESCE(x.modified_date, x.created_date)) DESC";

	         //   params = new Object[]{};
	        }

	        list = jdbcTemplate.query(
	                sql,
//	                params,
	                new BeanPropertyRowMapper<>(ForeCastDtlBean.class)
	        );
	        
	        resultBean.setSuccess(true);
	        resultBean.setForecastDtlList(list);

	    } catch (Exception e) {
	        resultBean.setSuccess(false);
	        e.printStackTrace();
	    }

	    return resultBean;
	}
	

	
	
	@Override
	@Transactional
	public BtlReportsResultBean saveAgentPerformance(BtlReportsResultBean btlreportsresultbean) throws Exception {

		BtlReportsResultBean result = new BtlReportsResultBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String country = btlreportsresultbean.getCountry();
		String vesselCode = "";

		try {

			if (btlreportsresultbean.getForecastDtlList() != null
					&& !btlreportsresultbean.getForecastDtlList().isEmpty()) {

				// ✅ SQL for duplicate check (CORRECT)
				String checkSql = "SELECT COUNT(*) FROM salesforecast_report " + "WHERE country_code = ? "
						+ "AND vsl_voy = ? " + "AND pol = ?";

				// ✅ Avoid duplicate DB hits for same combination
				Set<String> checkedKeys = new HashSet<>();

				for (ForeCastDtlBean bean : btlreportsresultbean.getForecastDtlList()) {

					if (bean.getPol() == null || bean.getVslVoy() == null) {
						continue; // skip invalid rows
					}

					// ✅ Clean POL
					String cleanPol = bean.getPol().trim();

					String voyage = bean.getVslVoy().trim();

					// ✅ Unique key: country + voyage + pol
					String uniqueKey = country + "|" + voyage + "|" + cleanPol;

					if (!checkedKeys.contains(uniqueKey)) {

						int count = jdbcTemplate.queryForObject(checkSql, Integer.class, country, voyage, cleanPol);

						if (count > 0) {
							result.setSuccess(false);
							result.setMessage("Record already exists for Voyage: " + voyage + " and POL: " + cleanPol
									+ ". Use Edit screen.");
							return result;
						}

						checkedKeys.add(uniqueKey);
					}
				}
				Set<String> voyageSet = new HashSet<>();
				String voyage ="";
				// ✅ Insert records
				for (ForeCastDtlBean bean : btlreportsresultbean.getForecastDtlList()) {

					Timestamp eta = convertToTimestampUnified(bean.getEta());

					String vslVoy = bean.getVslVoy();
					voyage = bean.getVslVoy();
					vesselCode = null;

					if (vslVoy != null) {
						vslVoy = vslVoy.trim(); // remove spaces
						voyageSet.add(vslVoy);
						int dashIndex = vslVoy.indexOf('-');

						if (dashIndex > 0) { // ensures something exists before '-'
							vesselCode = vslVoy.substring(0, dashIndex);
						}
					}

					Object[] params = new Object[] { bean.getVslVoy(), bean.getPol(), bean.getPod(),
							nz(bean.getCustomer()), bean.getCustCode(), nz(bean.getF20()), nz(bean.getF40()),
							nz(bean.getF20rf()), nz(bean.getF40rf()), eta, country, nz(bean.getTons()), vesselCode,
							userId,nz(bean.getCargoType()),nz(bean.getRemarks()),bean.getFpod() };

					jdbcTemplate.update(BtlReportsQueryUtil.INSERT_FORECAST_REPORT, params);
					
	                Integer forecastId = jdbcTemplate.queryForObject(
                            "select currval('salesforecast_report_forecast_id_seq')", Integer.class );
            
            userlogDao.userLogForInsert( bean,
                    forecastId.toString(), userId );
					
					
				}

				// ========================================
				// GET SERVICE CODE
				// ========================================

				String serviceCode = null;

				String serviceSql = "SELECT sector_id FROM voyage WHERE voyage_id = ?";
				try {		
						if (voyage != null && !voyage.isEmpty()) {
						    serviceCode = jdbcTemplate.queryForObject(
						            serviceSql, new Object[] { voyage },
						            String.class );
						}
						
				} catch (EmptyResultDataAccessException e) {
					    result.setSuccess(false);
		
					    if (voyage.toUpperCase().startsWith("M")) {
					        throw new RuntimeException("No Plan Voyage available for voyage: " + voyage);
					    } else {
					        throw new RuntimeException("No Third Party Voyage available for voyage: " + voyage);
					    }
					}

				// ========================================
				// AUTO SAVE PERFORMANCE TRACKER
				// ========================================

				if (!voyageSet.isEmpty() && serviceCode != null && vesselCode != null) {

					List<BtLReportsBean> trackerList = getPerfomancetraker(vesselCode, serviceCode,
							String.join(",", voyageSet));

					if (trackerList != null && !trackerList.isEmpty()) {

						for (BtLReportsBean trackerBean : trackerList) {

							upsertPerformanceTracker(trackerBean, serviceCode, vesselCode,
									btlreportsresultbean.getInstruction(), userId);
						}
					}
				}

				// ACTUAL BTL entered on Agent Forecast. Runs AFTER the upsert above so the
				// tracker rows it writes to are guaranteed to exist -- upsertPerformanceTracker
				// creates them with btlteu/btltonnage at 0 and this stamps the entered value on.
				saveBtlFromForecast(btlreportsresultbean.getForecastDtlList());
				syncEta(voyageSet);

			}

			result.setSuccess(true);
			result.setMessage("Forecast records inserted successfully.");

		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage("Error during save: " + e.getMessage());
			throw e;
		}

		return result;
	}
	
	
	@Override
	public BtlReportsResultBean getAgentPerformanceForEdit(BtLReportsBean searchBean) {

	    BtlReportsResultBean resultBean = new BtlReportsResultBean();
	    List<ForeCastDtlBean> list = new ArrayList<>();

	    UserDetail userDetails = (UserDetail) SecurityContextHolder
	            .getContext().getAuthentication().getPrincipal();

	    boolean isAgent = userDetails.isAgent();
	    String userId = userDetails.getUserId();

	    try {

	        List<String> pols = searchBean.getPolList();

	        // ✅ Safety check
	        if (pols == null || pols.isEmpty()) {
	            resultBean.setForecastDtlList(new ArrayList<>());
	            resultBean.setSuccess(true);
	            return resultBean;
	        }

	        // ✅ Clean POL values safely (no fragile split)
	        List<String> cleanPols = new ArrayList<>();
	        for (String p : pols) {
	            if (p != null) {
	                String value = p;
	                if (p.contains("-")) {
	                    String[] parts = p.split("-");
	                    if (parts.length > 1) {
	                        value = parts[1];
	                    }
	                }
	                cleanPols.add(value.trim());
	            }
	        }

	        // ✅ SQL (clean + readable)
	        StringBuilder sql = new StringBuilder();
	        sql.append("SELECT ");
	        sql.append(" forecast_id, ");
	        sql.append(" vsl_voy AS vslVoy, ");
	        sql.append(" pol, pod, ");
	        sql.append(" customer_name AS customer, ");
	        sql.append(" customer_code AS custCode, ");
	        sql.append(" f20, f40, f20rf, f40rf, ");
	        sql.append(" eta, tons,vs.vessel_name as id ,vs.vessel_name as text ,cargoType,remarks , fpod ");
	        sql.append("FROM salesforecast_report sp left join vessel_master vs on vs.vessel_code = sp.vessel ");
	        sql.append("WHERE country_code = :country ");

	        // ✅ Agent condition
//	        if (isAgent) {
//	            sql.append("AND sp.created_by = :userId ");
//	        } else if (searchBean.getCreatedBy() != null && !searchBean.getCreatedBy().isEmpty()) {
//	            sql.append("AND sp.created_by = :createdBy ");
//	        }
	        
	        if (searchBean.getVoyageNo() != null 
	                && !searchBean.getVoyageNo().trim().isEmpty()) {

	            sql.append("AND sp.vsl_voy = :voyageNo ");
	        }

	        sql.append("AND trim(pol) IN (:polList) ");
	        sql.append("ORDER BY sp.created_date DESC, vsl_voy ASC, eta");

	        // ✅ Parameters (Named)
	        Map<String, Object> paramMap = new HashMap<>();
	        paramMap.put("country", searchBean.getCountry());
	        paramMap.put("polList", cleanPols);
	        
	        
	        String createdBy = searchBean.getCreatedBy();

	        if (createdBy != null && createdBy.contains("-")) {
	            createdBy = createdBy.split("-")[0].trim(); // take M044
	        }

	        if (isAgent) {
	            paramMap.put("userId", userId);
	        } else if (searchBean.getCreatedBy() != null && !searchBean.getCreatedBy().isEmpty()) {
	            paramMap.put("createdBy", createdBy);
	        }
	        
	        if (searchBean.getVoyageNo() != null 
	                && !searchBean.getVoyageNo().trim().isEmpty()) {

	            paramMap.put("voyageNo", searchBean.getVoyageNo().trim());
	        }

	        // ✅ Execute query
	        list = namedParameterJdbcTemplate.query(
	                sql.toString(),
	                paramMap,
	                new BeanPropertyRowMapper<>(ForeCastDtlBean.class)
	        );

	        // ✅ Existing POD logic (unchanged)
	        if (!list.isEmpty()) {

	            Set<String> voyageSet = new HashSet<>();
	            for (ForeCastDtlBean row : list) {
	                if (row.getVslVoy() != null && !row.getVslVoy().isEmpty()) {
	                    voyageSet.add(row.getVslVoy());
	                }
	            }

	            if (!voyageSet.isEmpty()) {

	                Map<String, List<String>> podMap = new HashMap<>();

	                List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(
	                        BtlReportsQueryUtil.getPodsByVoyage,
	                        Collections.singletonMap("voyageList", new ArrayList<>(voyageSet))
	                );

	                for (Map<String, Object> row : rows) {
	                    String voyageId = (String) row.get("voyage_id");
	                    String pod = (String) row.get("pod");
	                    podMap.computeIfAbsent(voyageId, k -> new ArrayList<>()).add(pod);
	                }

	                resultBean.setPodMap(podMap);
	            }
	        }

	        enrichForecastWithBsaBtl(list);

	        resultBean.setForecastDtlList(list);
	        resultBean.setSuccess(true);

	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage("Error fetching data for edit: " + e.getMessage());
	    }

	    return resultBean;
	}
	
	
	@Override
	public BtlReportsResultBean getAgentPerformanceByHyperlink(BtLReportsBean searchBean) {
	    BtlReportsResultBean resultBean = new BtlReportsResultBean();
	    List<ForeCastDtlBean> list = new ArrayList<>();

	    try {
	        // 1. Safety check for mandatory hyperlink parameters
	        if (searchBean.getVoyage() == null || searchBean.getPol() == null || searchBean.getPod() == null) {
	            resultBean.setForecastDtlList(new ArrayList<>());
	            resultBean.setSuccess(false);
	            resultBean.setMessage("Missing required hyperlink parameters.");
	            return resultBean;
	        }

	        // 2. Clean the POL string (e.g., if "1-INMUN", take "INMUN")
	        String rawPol = searchBean.getPol();
	        String cleanPol = rawPol.contains("-") ? rawPol.split("-")[1].trim() : rawPol.trim();

	        // 3. Query filtered specifically by Voyage, POL, and POD
	        String sql = "SELECT forecast_id, vsl_voy AS vslVoy, pol, pod, " +
	                     "customer_name AS customer, customer_code AS custCode, " +
	                     "f20, f40, f20rf, f40rf, eta, tons,cargoType,remarks,fpod  " +
	                     "FROM salesforecast_report " +
	                     "WHERE vsl_voy = ? AND trim(pol) = ? AND trim(pod)  = ? and coalesce(trim(fpod), '') = ? " +
	                     "ORDER BY created_date DESC, vsl_voy ASC, eta";

	        // a tracker row with no FPOD links to forecast rows whose FPOD is empty or NULL
	        String fpod = searchBean.getFpod() == null ? "" : searchBean.getFpod().trim();

	        list = jdbcTemplate.query(sql,
	            new Object[]{ searchBean.getVoyage(), cleanPol, searchBean.getPod(), fpod },
	            new BeanPropertyRowMapper<>(ForeCastDtlBean.class)
	        );

	        // 4. Fetch the POD Map exactly like the old method so the grid renders correctly
	        if (!list.isEmpty()) {
	            Map<String, List<String>> podMap = new HashMap<>();
	            List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(
	                BtlReportsQueryUtil.getPodsByVoyage, 
	                Collections.singletonMap("voyageList", Arrays.asList(searchBean.getVoyage()))
	            );

	            for (Map<String, Object> row : rows) {
	                String voyageId = (String) row.get("voyage_id");
	                String dbPod = (String) row.get("pod");
	                podMap.computeIfAbsent(voyageId, k -> new ArrayList<>()).add(dbPod);
	            }
	            resultBean.setPodMap(podMap);
	        }

	        enrichForecastWithBsaBtl(list);

	        resultBean.setForecastDtlList(list);
	        resultBean.setSuccess(true);

	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage("Error fetching data for hyperlink edit: " + e.getMessage());
	    }

	    return resultBean;
	}
	
	
	@Override
	@Transactional
	public BtlReportsResultBean updateAgentPerformance(BtlReportsResultBean bean) throws Exception {

	    BtlReportsResultBean result = new BtlReportsResultBean();

	    UserDetail userDetails =
	            (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    String userId = userDetails.getUserId();

	    // Tracker keys (voyage | POL | POD | FPOD) that may have lost their last forecast row in this
	    // save: a deleted forecast row, or an edited row whose voyage / POL / POD / FPOD changed. They
	    // are settled in STEP 5, after the tracker has been refreshed, so a key still carried by another
	    // forecast row keeps its tracker row (BSA, remarks, notes) instead of being dropped.
	    Map<String, String[]> staleTrackerKeys = new LinkedHashMap<>();
	    boolean staleSettleAttempted = false;
	    // rows of those keys kept (cleared) for their BSA / BTL; dropped after the BTL write if the group covers them
	    Map<Integer, BtLReportsBean> clearedTrackerRows = new LinkedHashMap<>();
	    boolean zeroRowDropAttempted = false;

	    try {

	        // =====================================================
	        // STEP 1 : HANDLE DELETE
	        // =====================================================

	        if (bean.getDeletedIds() != null && !bean.getDeletedIds().isEmpty()) {

	            for (Integer id : bean.getDeletedIds()) {

	                // =========================================
	                // GET EXISTING DATA BEFORE DELETE
	                // =========================================

	                String selectSql =
	                        "SELECT vsl_voy, pol, pod,fpod " +
	                        "FROM salesforecast_report " +
	                        "WHERE forecast_id = ?";

	                List<Map<String, Object>> rows =
	                        jdbcTemplate.queryForList(selectSql, id);

	                // =========================================
	                // EXISTING DELETE (UNCHANGED)
	                // =========================================

	                ForeCastDtlBean oldBean = getForecastById(id);
	                
	                jdbcTemplate.update(
	                        BtlReportsQueryUtil.DELETE_FORECAST_REPORT,
	                        new Object[]{id}
	                );
	                
	                userlogDao.userLogForDelete(
	                        oldBean,
	                        id.toString(),
	                        userId
	                );

	                // =========================================
	                // PERFORMANCE TRACKER: settled in STEP 5
	                // =========================================

	                if (rows != null && !rows.isEmpty()) {

	                    Map<String, Object> row = rows.get(0);

	                    addStaleTrackerKey(
	                            staleTrackerKeys,
	                            row.get("vsl_voy") == null ? "" : row.get("vsl_voy").toString(),
	                            row.get("pol") == null ? "" : row.get("pol").toString(),
	                            row.get("pod") == null ? "" : row.get("pod").toString(),
	                            row.get("fpod") == null ? "" : row.get("fpod").toString()
	                    );
	                }
	            }
	        }

	        // =====================================================
	        // STEP 2 : HANDLE UPDATE + INSERT
	        // =====================================================

	        Set<String> voyageSet = new HashSet<>();

	        String vesselCode = null;
	        String voyage = "";

	        for (ForeCastDtlBean dtl : bean.getForecastDtlList()) {

	            Timestamp eta = convertToTimestampUnified(dtl.getEta());

	            String vslVoy = dtl.getVslVoy();
	            
	             voyage = dtl.getVslVoy();
	             
	            if (vslVoy != null) {

	                vslVoy = vslVoy.trim();

	                voyageSet.add(vslVoy);

	                int dashIndex = vslVoy.indexOf('-');

	                if (dashIndex > 0) {

	                    vesselCode = vslVoy.substring(0, dashIndex);
	                }
	            }

	            // =============================================
	            // UPDATE EXISTING
	            // =============================================

	            if (dtl.getForecast_id() != null && dtl.getForecast_id() > 0) {
	            	
	            	ForeCastDtlBean oldBean = getForecastById(dtl.getForecast_id());

	                jdbcTemplate.update(
	                        BtlReportsQueryUtil.UPDATE_FORECAST_REPORT,
	                        new Object[] {

	                                dtl.getVslVoy(),
	                                dtl.getPol(),
	                                dtl.getPod(),
	                                dtl.getCustomer(),
	                                dtl.getCustCode(),
	                                dtl.getF20(),
	                                dtl.getF40(),
	                                dtl.getF20rf(),
	                                dtl.getF40rf(),
	                                eta,
	                                bean.getCountry(),
	                                dtl.getTons(),
	                                userId,
	                                dtl.getCargoType(),
	                                dtl.getRemarks(),
	                                dtl.getFpod(),
	                                dtl.getForecast_id()
	                        }
	                );
	                
	                userlogDao.userLogForUpdate(
	                        oldBean,
	                        dtl,
	                        dtl.getForecast_id().toString(),
	                        userId
	                );

	                // voyage / POL / POD / FPOD changed: the tracker row of the old combination
	                // may now have no forecast behind it (STEP 5)
	                if (oldBean != null
	                        && !trackerKey(oldBean.getVslVoy(), oldBean.getPol(), oldBean.getPod(), oldBean.getFpod())
	                                .equals(trackerKey(dtl.getVslVoy(), dtl.getPol(), dtl.getPod(), dtl.getFpod()))) {

	                    addStaleTrackerKey(staleTrackerKeys, oldBean.getVslVoy(), oldBean.getPol(), oldBean.getPod(), oldBean.getFpod());
	                }
	            }

	            // =============================================
	            // INSERT NEW
	            // =============================================

	            else {

	                jdbcTemplate.update(
	                        BtlReportsQueryUtil.INSERT_FORECAST_REPORT,
	                        new Object[] {

	                                dtl.getVslVoy(),
	                                dtl.getPol(),
	                                dtl.getPod(),
	                                dtl.getCustomer(),
	                                dtl.getCustCode(),
	                                dtl.getF20(),
	                                dtl.getF40(),
	                                dtl.getF20rf(),
	                                dtl.getF40rf(),
	                                eta,
	                                bean.getCountry(),
	                                dtl.getTons(),
	                                vesselCode,
	                                userId,
	                                dtl.getCargoType(),
	                                dtl.getRemarks(),
	                                dtl.getFpod()
	                        }
	                );
	                
	                Integer forecastId = jdbcTemplate.queryForObject(
	                                "select currval('salesforecast_report_forecast_id_seq')", Integer.class );
	                
	                userlogDao.userLogForInsert( dtl,
	                        forecastId.toString(), userId );
	            }
	        }

	        // =====================================================
	        // STEP 3 : GET SERVICE CODE
	        // =====================================================

	    	String serviceCode = null;

			String serviceSql = "SELECT sector_id FROM voyage WHERE voyage_id = ?";

			if (voyage != null && !voyage.isEmpty()) {
			    serviceCode = jdbcTemplate.queryForObject(
			            serviceSql,
			            new Object[] { voyage },
			            String.class
			    );
			}

	        // =====================================================
	        // STEP 4 : AUTO UPDATE PERFORMANCE TRACKER
	        // =====================================================

	        if (!voyageSet.isEmpty()
	                && serviceCode != null
	                && vesselCode != null) {

	            List<BtLReportsBean> trackerList =
	                    getPerfomancetraker(
	                            vesselCode,
	                            serviceCode,
	                            String.join(",", voyageSet)
	                    );

	            if (trackerList != null && !trackerList.isEmpty()) {

	                for (BtLReportsBean trackerBean : trackerList) {

	                    upsertPerformanceTracker(
	                            trackerBean,
	                            serviceCode,
	                            vesselCode,
	                            bean.getInstruction(),
	                            userId
	                    );
	                }
	            }
	        }

	        // =====================================================
	        // STEP 5 : TRACKER ROWS LEFT WITHOUT A FORECAST
	        // =====================================================

	        staleSettleAttempted = true;
	        settleStaleTrackerKeys(
	                staleTrackerKeys,
	                (!voyageSet.isEmpty() && serviceCode != null && vesselCode != null) ? voyageSet : Collections.<String>emptySet(),
	                bean.getInstruction(),
	                userId,
	                clearedTrackerRows
	        );

	        // ACTUAL BTL entered on Agent Forecast, written after the upsert so the
	        // tracker rows exist. TRADE SERVICE BSA is not written -- it is read-only here.
	        saveBtlFromForecast(bean.getForecastDtlList());

	        // =====================================================
	        // STEP 6 : DROP ZERO ROWS THE GROUP STILL COVERS
	        // =====================================================

	        zeroRowDropAttempted = true;
	        dropZeroRowsCoveredByGroup(clearedTrackerRows, userId);

	        syncEta(voyageSet);

	        result.setSuccess(true);
	        result.setMessage("Forecast updated successfully.");

	    } catch (Exception e) {

	        e.printStackTrace();

	        result.setSuccess(false);
	        result.setMessage("Error during update: " + e.getMessage());

	        // Nothing here runs in one transaction: forecast rows deleted or re-keyed before the
	        // failure are already saved, and a retry can no longer see their old keys. Settle
	        // their tracker rows now against what the tables hold, so none is left behind.
	        if (!staleSettleAttempted) {
	            try {
	                settleStaleTrackerKeys(staleTrackerKeys, Collections.<String>emptySet(), bean.getInstruction(), userId,
	                        clearedTrackerRows);
	            } catch (Exception settleError) {
	                settleError.printStackTrace();
	            }
	        }
	        if (!zeroRowDropAttempted) {
	            try {
	                dropZeroRowsCoveredByGroup(clearedTrackerRows, userId);
	            } catch (Exception dropError) {
	                dropError.printStackTrace();
	            }
	        }

	        throw e;
	    }

	    return result;
	}
	
	
	@Override
	public List<VesselScheduleBean> getVessel(String userId,String sectorId) throws Exception {
		List<VesselScheduleBean> vesselList = new ArrayList<>();
		UserDetail obj = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(obj.getCompanyCode().equalsIgnoreCase("C0001")){
				List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(BtlReportsQueryUtil.GET_VESSEL, new Object[] {  userId ,sectorId});
				for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
			} else if(obj.getCompanyCode().equalsIgnoreCase("C0028")){
				
				if(obj.getUserId().equals("E685") || obj.getUserId().equals("E751") || obj.getUserId().equals("E829")) {

					 List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(BtlReportsQueryUtil.GET_VESSEL_LIST_SINGAPORE_USERS, new Object[] {  userId });
					for (Map<String, Object> row : vesselRow) {
						VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
						if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
							objScheduleVoyageBean.setText(row.get("vessel_name").toString());
							objScheduleVoyageBean.setId(row.get("vessel_code").toString());
						}
						if (row.get("vessel_speed") != null) {
							objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
						}
						vesselList.add(objScheduleVoyageBean);
					}
					
					
				} else {
				  List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(BtlReportsQueryUtil.GET_VESSEL_LIST_SINGAPORE, new Object[] {  userId });
				  for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
				}
			}else if(obj.getCompanyCode().equalsIgnoreCase("C0029")){
				
				List<Map<String, Object>> vesselRow = jdbcTemplate.queryForList(BtlReportsQueryUtil.GET_VESSEL_LIST_SINGAPORE, new Object[] {  userId });
				for (Map<String, Object> row : vesselRow) {
					VesselScheduleBean objScheduleVoyageBean = new VesselScheduleBean();
					if (row.get("vessel_name") != null && row.get("vessel_code") != null) {
						objScheduleVoyageBean.setText(row.get("vessel_name").toString());
						objScheduleVoyageBean.setId(row.get("vessel_code").toString());
					}
					if (row.get("vessel_speed") != null) {
						objScheduleVoyageBean.setSpeed(row.get("vessel_speed").toString());
					}
					vesselList.add(objScheduleVoyageBean);
				}
			}
			
		} catch (Exception e) {

		}
		return vesselList;
	}
	
	@Override
	public BtlReportsResultBean getForecastByVoyageList(BtLReportsBean searchBean) {
	    BtlReportsResultBean resultBean = new BtlReportsResultBean();
	    List<ForeCastDtlBean> list = new ArrayList<>();

	    try {
	        List<String> voyages = searchBean.getVoyageList(); 
	        
	        if (voyages == null || voyages.isEmpty()) {
	            resultBean.setForecastDtlList(new ArrayList<>());
	            resultBean.setSuccess(true);
	            return resultBean;
	        }

	        StringBuilder sql = new StringBuilder(
	            "SELECT " +
	            "   forecast_id, vsl_voy AS vslVoy, " +
	            "    pol, " + 
	            "    pod, country_code as countryCode, " +
	            "    customer_name AS customer, " +
	            "    customer_code AS custCode, " +
	            "    f20, f40, f20rf, f40rf, " +
	            "     eta,tons " +
	           // "    (SELECT country_name FROM country_master cm JOIN salesforecast_report sr2 ON sr2.country_code = cm.country_id WHERE sr2.forecast_id = sr.forecast_id LIMIT 1) as countryName " +
	            "FROM salesforecast_report sr " +
	            "WHERE vsl_voy IN ("
	        );

	        for (int i = 0; i < voyages.size(); i++) {
	            sql.append("?");
	            if (i < voyages.size() - 1) sql.append(",");
	        }
	        sql.append(") ORDER BY vsl_voy ASC, eta ASC");

	        list = jdbcTemplate.query(sql.toString(), voyages.toArray(), new BeanPropertyRowMapper<>(ForeCastDtlBean.class));

	        if (!list.isEmpty()) {
	            Map<String, List<String>> podMap = new HashMap<>();
	            
	            List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(
	                BtlReportsQueryUtil.getPodsByVoyage, 
	                Collections.singletonMap("voyageList", voyages)
	            );

	            for (Map<String, Object> row : rows) {
	                String voyageId = (String) row.get("voyage_id");
	                String pod = (String) row.get("pod");
	                // This builds a list of PODs for each Voyage ID
	                podMap.computeIfAbsent(voyageId, k -> new ArrayList<>()).add(pod);
	            }
	            resultBean.setPodMap(podMap);
	        }
	        
	        enrichForecastWithBsaBtl(list);

	        resultBean.setForecastDtlList(list);
	        resultBean.setSuccess(true);

	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage("Error: " + e.getMessage());
	    }
	    return resultBean;
	}

	@Override
	public NoonReportEntryResultBean Noonreportedit(String id) {
		NoonReportEntryResultBean resultBean = new NoonReportEntryResultBean();

		List<loadingTblBean> runningHrsTbl = new ArrayList<loadingTblBean>();
		List<PurifierTblBean> purifierTbl = new ArrayList<PurifierTblBean>();
		List<ConsumptionTblBean> consumptionTbl = new ArrayList<ConsumptionTblBean>();

		resultBean.setSuccess(true);
		try {
			resultBean.setNoonReportEntryBean(jdbcTemplate.queryForObject(BtlReportsQueryUtil.EDIT_NOON,
					new Object[] { id }, new BeanPropertyRowMapper<NoonReportEntryBean>(NoonReportEntryBean.class)));

			runningHrsTbl = jdbcTemplate.query(BtlReportsQueryUtil.edit_running_hrs, new Object[] { id },
					new BeanPropertyRowMapper<loadingTblBean>(loadingTblBean.class));
			resultBean.setLoadingTblData(runningHrsTbl);

			purifierTbl = jdbcTemplate.query(BtlReportsQueryUtil.edit_purifier, new Object[] { id },
					new BeanPropertyRowMapper<PurifierTblBean>(PurifierTblBean.class));
			resultBean.setPurifierTblData(purifierTbl);

			consumptionTbl = jdbcTemplate.query(BtlReportsQueryUtil.edit_consumption, new Object[] { id },
					new BeanPropertyRowMapper<ConsumptionTblBean>(ConsumptionTblBean.class));
			resultBean.setConsumptionTblData(consumptionTbl);

		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	
	// =========================================================
	// TRADE SERVICE BSA / ACTUAL BTL
	// shared between Performance Tracker and Agent Forecast
	// =========================================================

	/**
	 * Normalises a POL/POD as the screens hand it over ("1-INMUN") to the bare ISO
	 * code ("INMUN") that both salesforecast_report and performance_tracker store.
	 */
	private String cleanPortCode(String code) {

		if (code == null) {
			return "";
		}

		String value = code.trim();
		int dash = value.indexOf('-');

		if (dash > 0 && dash < value.length() - 1) {
			value = value.substring(dash + 1).trim();
		}

		return value;
	}

	private String bsaGroupKey(String vslVoy, String pol) {
		return (vslVoy == null ? "" : vslVoy.trim()) + "|" + cleanPortCode(pol);
	}

	/** '', '0' and null all mean "nobody has entered a value yet". */
	private boolean isBlankBsaValue(String value) {
		return value == null || value.trim().isEmpty() || "0".equals(value.trim());
	}

	private String asBsaText(Object value) {

		if (value == null) {
			return null;
		}

		if (value instanceof java.math.BigDecimal) {
			return ((java.math.BigDecimal) value).stripTrailingZeros().toPlainString();
		}

		return value.toString().trim();
	}

	private Integer asBsaInteger(Object value) {

		if (value == null) {
			return null;
		}

		if (value instanceof Number) {
			return Integer.valueOf(((Number) value).intValue());
		}

		try {
			return Integer.valueOf(value.toString().trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	/**
	 * Fills TRADE SERVICE BSA and ACTUAL BTL onto every forecast row from the
	 * (voyage, POL) group it belongs to.
	 *
	 * BSA is read from performance_tracker and, only where nobody has entered one,
	 * falls back to the Pre-Voyage Estimation TOTAL LOADING for that POL. The
	 * fallback stays live here because Agent Forecast never writes BSA -- it is
	 * frozen only when an employee saves the Performance Tracker.
	 *
	 * BTL comes from performance_tracker alone; Pre-Voyage Estimation holds no BTL
	 * figure to fall back to.
	 */
	private void enrichForecastWithBsaBtl(List<ForeCastDtlBean> list) {

		if (list == null || list.isEmpty()) {
			return;
		}

		Set<String> voyages = new HashSet<>();

		for (ForeCastDtlBean row : list) {
			if (row.getVslVoy() != null && !row.getVslVoy().trim().isEmpty()) {
				voyages.add(row.getVslVoy().trim());
			}
		}

		if (voyages.isEmpty()) {
			return;
		}

		Map<String, Object> params = Collections.singletonMap("voyageList", new ArrayList<>(voyages));

		// Performance Tracker is the master for both figures
		Map<String, Map<String, Object>> trackerMap = new HashMap<>();

		for (Map<String, Object> row : namedParameterJdbcTemplate
				.queryForList(BtlReportsQueryUtil.GET_PTR_BSA_BTL_BY_VOYAGE, params)) {

			trackerMap.put(bsaGroupKey((String) row.get("voyageno"), (String) row.get("pol")), row);
		}

		// Pre-Voyage Estimation supplies BSA only where the tracker has none
		Map<String, Map<String, Object>> preVoyageMap = new HashMap<>();

		for (Map<String, Object> row : namedParameterJdbcTemplate
				.queryForList(BtlReportsQueryUtil.GET_PREVOYAGE_BSA_BY_POL, params)) {

			preVoyageMap.put(bsaGroupKey((String) row.get("voyage_no"), (String) row.get("pol")), row);
		}

		for (ForeCastDtlBean row : list) {

			String key = bsaGroupKey(row.getVslVoy(), row.getPol());

			Map<String, Object> tracker = trackerMap.get(key);

			if (tracker != null) {
				row.setBsa(asBsaText(tracker.get("bsa")));
				row.setTonnage(asBsaText(tracker.get("tonnage")));
				row.setBtlTeu(asBsaInteger(tracker.get("btlteu")));
				row.setBtlTonnage(asBsaText(tracker.get("btltonnage")));
			}

			if (isBlankBsaValue(row.getBsa())) {

				Map<String, Object> estimation = preVoyageMap.get(key);

				if (estimation != null) {
					row.setBsa(asBsaText(estimation.get("bsa_teu")));
					row.setTonnage(asBsaText(estimation.get("bsa_ton")));
				}
			}
		}
	}

	/**
	 * Fills TRADE SERVICE BSA and ACTUAL BTL on the Performance Tracker, using the same
	 * precedence as Agent Forecast: the saved performance_tracker group value first,
	 * then the Pre-Voyage Estimation TOTAL LOADING for that POL.
	 *
	 * BSA is only a default here: the employee can overwrite the cell, and saving the
	 * screen freezes whatever it holds into performance_tracker. Beans that flow from
	 * here into upsertPerformanceTracker are unaffected -- that path never writes bsa.
	 */
	private void applyBsaDefault(List<BtLReportsBean> trackerList) {

		if (trackerList == null || trackerList.isEmpty()) {
			return;
		}

		Set<String> voyages = new HashSet<>();

		for (BtLReportsBean row : trackerList) {

			if (row.getVoyageNo() != null && !row.getVoyageNo().trim().isEmpty()) {
				voyages.add(row.getVoyageNo().trim());
			}
		}

		if (voyages.isEmpty()) {
			return;
		}

		Map<String, Object> params = Collections.singletonMap("voyageList", new ArrayList<>(voyages));

		// The Add-mode grid query builds its rows from forecast/booking/loading and never
		// reads performance_tracker, so an already-saved BSA arrives here as null. Pull the
		// saved group value back in first -- same precedence Agent Forecast uses -- so the
		// two screens can never show different numbers for the same (voyage, POL). In Edit
		// mode the row already carries its own bsa and this only fills the '0' siblings.
		
		
//		Map<String, Map<String, Object>> trackerMap = new HashMap<>();
//
//		for (Map<String, Object> row : namedParameterJdbcTemplate
//				.queryForList(BtlReportsQueryUtil.GET_PTR_BSA_BTL_BY_VOYAGE, params)) {
//
//			trackerMap.put(bsaGroupKey((String) row.get("voyageno"), (String) row.get("pol")), row);
//		}

		Map<String, Map<String, Object>> preVoyageMap = new HashMap<>();

		for (Map<String, Object> row : namedParameterJdbcTemplate
				.queryForList(BtlReportsQueryUtil.GET_PREVOYAGE_BSA_BY_POL, params)) {

			preVoyageMap.put(bsaGroupKey((String) row.get("voyage_no"), (String) row.get("pol")), row);
		}

		for (BtLReportsBean row : trackerList) {

			String key = bsaGroupKey(row.getVoyageNo(), row.getPol());

//			Map<String, Object> tracker = trackerMap.get(key);
//
//			if (tracker != null) {
//
//				if (isBlankBsaValue(row.getBsa()) && !isBlankBsaValue(asBsaText(tracker.get("bsa")))) {
//					row.setBsa(asBsaText(tracker.get("bsa")));
//					row.setTonnage(asBsaText(tracker.get("tonnage")));
//				}
//
//				// ACTUAL BTL may have been entered by the agent before this screen is opened.
//				if (row.getBtlTeu() == null && tracker.get("btlteu") != null) {
//					row.setBtlTeu(asBsaInteger(tracker.get("btlteu")));
//				}
//
//				if (isBlankBsaValue(row.getBtlTonnage()) && tracker.get("btltonnage") != null) {
//					row.setBtlTonnage(asBsaText(tracker.get("btltonnage")));
//				}
//			}

//			if (isBlankBsaValue(row.getBsa())) {

//				Map<String, Object> estimation = preVoyageMap.get(key);
//
//				if (estimation != null) {
//					row.setBsa(asBsaText(estimation.get("bsa_teu")));
//					row.setTonnage(asBsaText(estimation.get("bsa_ton")));
//				}
//			}
			
			Map<String, Object> estimation = preVoyageMap.get(key);

			if (estimation != null) {
				row.setBsa(asBsaText(estimation.get("bsa_teu")));
				row.setTonnage(asBsaText(estimation.get("bsa_ton")));
			}
			
			
		}
	}

	/**
	 * Writes the ACTUAL BTL entered on Agent Forecast back to performance_tracker.
	 *
	 * BTL is a (voyage, POL) group value that is physically repeated on every POD
	 * row of the group, so it is written to all of them -- writing only the leader
	 * is what produced the existing '0 | 316' splits in the table.
	 *
	 * BSA is deliberately NOT written here. It is read-only on Agent Forecast, so an
	 * agent save must never freeze a Pre-Voyage fallback value into the tracker.
	 */
	private void saveBtlFromForecast(List<ForeCastDtlBean> forecastList) {

		if (forecastList == null || forecastList.isEmpty()) {
			return;
		}

		Set<String> handled = new HashSet<>();

		for (ForeCastDtlBean row : forecastList) {

			if (row.getVslVoy() == null || row.getVslVoy().trim().isEmpty()) {
				continue;
			}

			String voyage = row.getVslVoy().trim();
			String pol = cleanPortCode(row.getPol());

			// one write per (voyage, POL) group, not per customer row
			if (pol.isEmpty() || !handled.add(voyage + "|" + pol)) {
				continue;
			}

			if (row.getBtlTeu() == null && isBlankBsaValue(row.getBtlTonnage())) {
				continue;
			}

			jdbcTemplate.update(BtlReportsQueryUtil.UPDATE_PTR_BTL_BY_VOYAGE_POL,
					row.getBtlTeu() == null ? Integer.valueOf(0) : row.getBtlTeu(),
					isBlankBsaValue(row.getBtlTonnage()) ? "0" : row.getBtlTonnage().trim(), voyage, pol);
		}
	}

	/** POL / POD as the tracker stores them: the part after '-' when the code carries a prefix ("12 - INCOK" -> "INCOK"). */
	private String trackerPort(String code) {
		if (code == null) {
			return "";
		}
		String value = code;
		if (value.contains("-")) {
			String[] parts = value.split("-");
			value = parts.length > 1 ? parts[1] : "";
		}
		return value.trim();
	}

	/** voyage | POL | POD | FPOD, normalised the way a forecast row maps to its performance_tracker row. */
	private String trackerKey(String vslVoy, String pol, String pod, String fpod) {
		return (vslVoy == null ? "" : vslVoy.trim()) + "|" + trackerPort(pol) + "|" + trackerPort(pod) + "|"
				+ (fpod == null ? "" : fpod.trim());
	}

	private void addStaleTrackerKey(Map<String, String[]> staleKeys, String vslVoy, String pol, String pod, String fpod) {
		String voyage = vslVoy == null ? "" : vslVoy.trim();
		if (voyage.isEmpty()) {
			return;
		}
		staleKeys.put(trackerKey(vslVoy, pol, pod, fpod),
				new String[] { voyage, trackerPort(pol), trackerPort(pod), fpod == null ? "" : fpod.trim() });
	}

	/**
	 * Settles the tracker rows of combinations that lost a forecast row in this save (deleted, or edited to another
	 * voyage / POL / POD / FPOD). A combination still carried by another forecast row, a booking or a loading keeps its
	 * row: the STEP 4 upsert has refreshed it, or it is refreshed here when its voyage was not part of STEP 4. A
	 * combination with nothing left behind it is removed as a deleted forecast row always was: cleared when the row
	 * holds BSA / BTL, deleted (and logged) otherwise.
	 */
	private void settleStaleTrackerKeys(Map<String, String[]> staleKeys, Set<String> refreshedVoyages, String instruction,
			String userId, Map<Integer, BtLReportsBean> clearedRows) throws Exception {

		if (staleKeys == null || staleKeys.isEmpty()) {
			return;
		}

		Set<String> voyages = new HashSet<>();
		for (String[] key : staleKeys.values()) {
			voyages.add(key[0]);
		}

		// what forecast / booking / loading still give for these voyages -- the same source the STEP 4 upsert uses
		Map<String, BtLReportsBean> liveByKey = new HashMap<>();
		List<BtLReportsBean> liveList = getPerfomancetraker(null, null, String.join(",", voyages));
		if (liveList != null) {
			for (BtLReportsBean live : liveList) {
				liveByKey.put(trackerKey(live.getVoyageNo(), live.getPol(), live.getDestination(), live.getFpod()), live);
			}
		}

		for (Map.Entry<String, String[]> entry : staleKeys.entrySet()) {

			String[] key = entry.getValue();
			String voyageNo = key[0], pol = key[1], destination = key[2], fpod = key[3];

			BtLReportsBean live = liveByKey.get(entry.getKey());

			// checked straight on the table as well, so a failed lookup above can never remove a row still in use
			Integer forecastRows = jdbcTemplate.queryForObject(BtlReportsQueryUtil.COUNT_FORECAST_BY_TRACKER_KEYS,
					Integer.class, voyageNo, pol, destination, fpod);

			if (live != null || (forecastRows != null && forecastRows > 0)) {

				if (live != null && !refreshedVoyages.contains(voyageNo)) {
					refreshExistingTrackerRow(live, instruction, userId);
				}
				continue;
			}

			removeTrackerRowWithoutForecast(voyageNo, pol, destination, fpod, userId, clearedRows);
		}
	}

	/** Refreshes the figures of an existing tracker row through the normal upsert; never creates a row here. */
	private void refreshExistingTrackerRow(BtLReportsBean live, String instruction, String userId) throws Exception {

		BtLReportsBean existing = getPerformanceTrackerByKeys(live.getVoyageNo(), live.getPol(), live.getDestination(),
				live.getFpod());
		if (existing == null) {
			return;
		}

		String voyageNo = live.getVoyageNo() == null ? "" : live.getVoyageNo().trim();
		int dashIndex = voyageNo.indexOf('-');
		String vesselCode = dashIndex > 0 ? voyageNo.substring(0, dashIndex) : null;

		List<String> services = jdbcTemplate.queryForList("SELECT sector_id FROM voyage WHERE voyage_id = ?",
				new Object[] { voyageNo }, String.class);
		String serviceCode = services.isEmpty() ? null : services.get(0);

		// the upsert finds the row by service and vessel too: only use it when they match, or it would add a second row
		if (serviceCode != null && vesselCode != null && serviceCode.equals(existing.getServiceId())
				&& vesselCode.equals(existing.getVesselCode())) {
			upsertPerformanceTracker(live, serviceCode, vesselCode, instruction, userId);
		}
	}

	/**
	 * Drops tracker rows that were cleared because their forecast is gone and now show only zeros. BSA, tonnage and
	 * BTL are (voyage, POL) group values repeated on every POD row of the group, so such a row is dropped only when
	 * another row of the same group carries the same BSA / tonnage / BTL and the row has no remarks or cell notes of
	 * its own. Otherwise it stays, cleared, as before -- the group's BSA / BTL and any remarks are never lost.
	 * Runs after ACTUAL BTL has been written to the group, so a row just added to the group is compared with it.
	 */
	private void dropZeroRowsCoveredByGroup(Map<Integer, BtLReportsBean> clearedRows, String userId) {

		if (clearedRows == null || clearedRows.isEmpty()) {
			return;
		}

		for (Map.Entry<Integer, BtLReportsBean> row : clearedRows.entrySet()) {

			Integer removable = jdbcTemplate.queryForObject(BtlReportsQueryUtil.COUNT_PTR_REMOVABLE_ZERO_ROW,
					Integer.class, row.getKey());

			if (removable != null && removable > 0) {

				jdbcTemplate.update(BtlReportsQueryUtil.DELETE_PTR_BY_ID, row.getKey());

				if (row.getValue() != null) {
					userlogDao.userLogForDelete(row.getValue(), row.getKey().toString(), userId);
				}
			}
		}
	}

	/** A tracker row whose forecast is gone: deleted, or cleared when it holds BSA / BTL (see dropZeroRowsCoveredByGroup). */
	private void removeTrackerRowWithoutForecast(String voyageNo, String pol, String destination, String fpod,
			String userId, Map<Integer, BtLReportsBean> clearedRows) {

		BtLReportsBean oldPtr = getPerformanceTrackerByKeys(voyageNo, pol, destination, fpod);

		// A tracker row carrying TRADE SERVICE BSA or ACTUAL BTL holds data the
		// Agent Forecast screen does not own -- BSA is entered on Performance
		// Tracker and is read-only here. Removing a forecast row must therefore
		// clear the projection figures rather than drop the whole row, or the
		// employee's BSA disappears with it.
		Integer protectedRows = jdbcTemplate.queryForObject(BtlReportsQueryUtil.COUNT_PTR_WITH_BSA_OR_BTL, Integer.class,
				voyageNo, pol, destination, fpod);

		if (protectedRows != null && protectedRows > 0) {

			// rows of this combination, read before the clear so a delete is logged as the row was
			List<Integer> trackerIds = jdbcTemplate.queryForList(BtlReportsQueryUtil.FIND_PTR_IDS_BY_KEYS, Integer.class,
					voyageNo, pol, destination, fpod);
			Map<Integer, BtLReportsBean> beforeClear = new LinkedHashMap<>();
			for (Integer trackerId : trackerIds) {
				beforeClear.put(trackerId, getPerformanceTrackerById(trackerId));
			}

			jdbcTemplate.update(BtlReportsQueryUtil.CLEAR_PTR_PROJECTION_BY_KEYS, voyageNo, pol, destination, fpod);

			// kept for now; dropZeroRowsCoveredByGroup decides, once ACTUAL BTL has been written to the group
			if (clearedRows != null) {
				clearedRows.putAll(beforeClear);
			}

			oldPtr = null; // kept, not deleted -- a later drop is logged there
		} else {

			jdbcTemplate.update(BtlReportsQueryUtil.DELETE_PTR_BY_KEYS, voyageNo, pol, destination, fpod);
		}

		if (oldPtr != null) {
			userlogDao.userLogForDelete(oldPtr, oldPtr.getTracker_id().toString(), userId);
		}
	}

	/** Voyage numbers of the rows being saved from the Performance Tracker screen. */
	private Set<String> savedVoyages(List<BtLReportsBean> rows) {
		Set<String> voyages = new HashSet<>();
		for (BtLReportsBean row : rows) {
			voyages.add(row.getVoyageNo());
			voyages.add(row.getVoyageId());
		}
		return voyages;
	}

	/**
	 * Keeps one ETA per voyage + POL on the Performance Tracker and Agent Forecast after a save. A failure here is
	 * only printed: the data the user saved is already in place.
	 */
	private void syncEta(Set<String> voyages) {
		for (String voyage : voyages) {
			if (voyage == null || voyage.trim().isEmpty()) {
				continue;
			}
			String voyageNo = voyage.trim();
			jdbcTemplate.execute((Connection con) -> {
				// inside a transaction a failed statement would void the whole save, so undo only the sync
				Savepoint beforeSync = con.getAutoCommit() ? null : con.setSavepoint();
				try {
					runEtaSync(con, BtlReportsQueryUtil.SYNC_PTR_ETA_BY_VOYAGE, voyageNo, 4);
					runEtaSync(con, BtlReportsQueryUtil.SYNC_FORECAST_ETA_BY_VOYAGE, voyageNo, 2);
				} catch (SQLException e) {
					e.printStackTrace();
					if (beforeSync != null) {
						con.rollback(beforeSync);
					}
				}
				return null;
			});
		}
	}

	private void runEtaSync(Connection con, String sql, String voyageNo, int params) throws SQLException {
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			for (int i = 1; i <= params; i++) {
				ps.setString(i, voyageNo);
			}
			ps.executeUpdate();
		}
	}

	/** Fields the screen left blank keep what the existing row holds. */
	private void keepSavedValues(BtLReportsBean bean, BtLReportsBean saved) {
		if (isBlank(bean.getBsa())) bean.setBsa(saved.getBsa());
		if (isBlank(bean.getTonnage())) bean.setTonnage(saved.getTonnage());
		if (bean.getBtlTeu() == null) bean.setBtlTeu(saved.getBtlTeu());
		if (isBlank(bean.getBtlTonnage())) bean.setBtlTonnage(saved.getBtlTonnage());
		if (bean.getBtl_proj_teu() == null) bean.setBtl_proj_teu(saved.getBtl_proj_teu());
		if (bean.getBtl_proj_ton() == null) bean.setBtl_proj_ton(saved.getBtl_proj_ton());
		if (bean.getBtf_teus() == null) bean.setBtf_teus(saved.getBtf_teus());
		if (bean.getBtf_tons() == null) bean.setBtf_tons(saved.getBtf_tons());
		if (bean.getBtlVsFore() == null) bean.setBtlVsFore(saved.getBtlVsFore());
		if (isBlank(bean.getPrincipleRemarks())) bean.setPrincipleRemarks(saved.getPrincipleRemarks());
		if (isBlank(bean.getSales_remarks())) bean.setSales_remarks(saved.getSales_remarks());
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}

	private void upsertPerformanceTracker(
	        BtLReportsBean bean,
	        String serviceId,
	        String vesselCode,
	        String instruction,
	        String userId) throws Exception {

	    Integer trackerId = null;

	    // ====================================
	    // ETA CONVERSION
	    // ====================================

	    Timestamp eta = null;

	    if (bean.getEta() != null) {
	        eta = convertToTimestampUnified(bean.getEta());
	    }

	    // ====================================
	    // FIND EXISTING TRACKER
	    // ====================================

	    List<Integer> ids = jdbcTemplate.queryForList(
	            BtlReportsQueryUtil.FIND_PTR_IDS_BY_KEYS,
	            Integer.class,
	            bean.getVoyageNo(), bean.getPol(), bean.getDestination(), bean.getFpod()
	    );

	    if (ids != null && !ids.isEmpty()) {
	        trackerId = ids.get(0);
	    }

	    // ====================================
	    // UPDATE EXISTING
	    // ====================================

	    if (trackerId != null) {
	    	
	    	// Fetch old record
	        BtLReportsBean oldBean = getPerformanceTrackerById(trackerId);

	        jdbcTemplate.update(
	                BtlReportsQueryUtil.AUTO_UPDATE_PTR,
	                new Object[]  {

	                        bean.getProjection_20ft() == null ? 0 : bean.getProjection_20ft(),
	                        bean.getProjection_40ft() == null ? 0 : bean.getProjection_40ft(),
	                        bean.getProjection_20rf() == null ? 0 : bean.getProjection_20rf(),
	                        bean.getProjection_40rf() == null ? 0 : bean.getProjection_40rf(),
	                        bean.getProjectionTonnage() == null ? 0 : bean.getProjectionTonnage(),

	                        bean.getBooking_20ft() == null ? 0 : bean.getBooking_20ft(),
	                        bean.getBooking_40ft() == null ? 0 : bean.getBooking_40ft(),
	                        bean.getBooking_20rf() == null ? 0 : bean.getBooking_20rf(),
	                        bean.getBooking_40rf() == null ? 0 : bean.getBooking_40rf(),
	                        bean.getBookingTonnage() == null ? 0 : bean.getBookingTonnage(),

	                        bean.getLoading_20ft() == null ? 0 : bean.getLoading_20ft(),
	                        bean.getLoading_40ft() == null ? 0 : bean.getLoading_40ft(),
	                        bean.getLoading_20rf() == null ? 0 : bean.getLoading_20rf(),
	                        bean.getLoading_40rf() == null ? 0 : bean.getLoading_40rf(),
	                        bean.getLoadingTonnage() == null ? 0 : bean.getLoadingTonnage(),
	                        		bean.getFpod(),eta,

	                        trackerId
	                }
	        );
	        
	        BtLReportsBean newBean = getPerformanceTrackerById(trackerId);
	        
	        // Log
	        userlogDao.userLogForUpdate(
	                oldBean,
	                newBean,
	                trackerId.toString(),
	                userId
	        );
	    }

	    // ====================================
	    // INSERT NEW
	    // ====================================

	    else {

	        System.out.println(
	                "INSERT PTR -> Voyage : " + bean.getVoyageNo()
	                + " | POL : " + bean.getPol()
	                + " | DEST : " + bean.getDestination()
	        );

	        jdbcTemplate.update(
	                BtlReportsQueryUtil.INSERT_PTR_REPORT,
	                new Object[] {

	                        // ====================================
	                        // BASIC
	                        // ====================================

	                        serviceId,
	                        vesselCode,
	                        bean.getVoyageNo(),
	                        eta,
	                        bean.getPol(),
	                        bean.getDestination(),
	                        bean.getFpod(),

	                        // ====================================
	                        // BSA / BTL
	                        // ====================================

	                        "0",
	                        0,
	                        0,

	                        // ====================================
	                        // PROJECTION
	                        // ====================================

	                        nz(bean.getProjection_20ft()),
	                        nz(bean.getProjection_40ft()),
	                        nz(bean.getProjection_20rf()),
	                        nz(bean.getProjection_40rf()),
	                        0,
	                        nz(bean.getProjectionTonnage()),

	                        // ====================================
	                        // BOOKING
	                        // ====================================

	                        nz(bean.getBooking_20ft()),
	                        nz(bean.getBooking_40ft()),
	                        nz(bean.getBooking_20rf()),
	                        nz(bean.getBooking_40rf()),
	                        0,
	                        nz(bean.getBookingTonnage()),

	                        // ====================================
	                        // LOADING
	                        // ====================================

	                        nz(bean.getLoading_20ft()),
	                        nz(bean.getLoading_40ft()),
	                        nz(bean.getLoading_20rf()),
	                        nz(bean.getLoading_40rf()),
	                        0,
	                        nz(bean.getLoadingTonnage()),

	                        // ====================================
	                        // VARIANCE / FF
	                        // ====================================

	                        0,
	                        0,
	                        0,
	                        0,

	                        // ====================================
	                        // REMARKS
	                        // ====================================

	                        "",
	                        0,
	                        instruction,
	                        userId
	                }
	        );
	        
	        Integer PTRId = jdbcTemplate.queryForObject(
                    "select currval('performance_tracker_tracker_id_seq')",
                    Integer.class
            );

            userlogDao.userLogForInsert(
                    bean,
                    PTRId.toString(),
                    userId
            );
	    }
	}
	

	
//	@Override
//    public String getBookingId(String vessel, String voyage, String pol, String pod) {
//        String bookingId = "";
//        try {
//            // Standardizing the input parameters (handling potential nulls or extra spaces)
//            Object[] params = new Object[] { 
//                vessel.trim(), 
//                voyage.trim(), 
//                pol.trim(), 
//                pod.trim() 
//            };
//
//            bookingId = jdbcTemplate.queryForObject(
//                BtlReportsQueryUtil.GET_BOOKING_ID_BY_ROUTE, 
//                params, 
//                String.class
//            );
//            
//        } catch (EmptyResultDataAccessException e) {
//            // This is expected if no booking exists for that specific route leg
//            return ""; 
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return bookingId;
//    }
	
	
	@Override
	public BookingRequestHeader getBookingId(String vessel,String voyage, String pol, String pod) {

	    BookingRequestHeader response = new BookingRequestHeader();

	    try {

	        Object[] params = { vessel.trim(),voyage.trim(), pol.trim(),pod.trim() };

	        List<Map<String, Object>> result =jdbcTemplate.queryForList(BtlReportsQueryUtil.GET_BOOKING_ID_BY_ROUTE,params);

	        if (result != null && !result.isEmpty()) {

	            Map<String, Object> row = result.get(0);

	            response.setBookingRequestNo(
	                row.get("book_req_id") != null ?
	                row.get("book_req_id").toString() : "");

	            response.setPol(
	                row.get("pol") != null ?
	                row.get("pol").toString() : "");

	            response.setPod(
	                row.get("pod") != null ?
	                row.get("pod").toString() : "");
	        }

	    } catch (Exception e) {
	    	e.printStackTrace();
	    }

	    return response;
	}
	
	

	@Override
	public BookingRequestResultBean getSpecificBookingDetails(String bookReqId, String pol, String pod) {
	    BookingRequestResultBean objResultbean = new BookingRequestResultBean();
	    BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
	    List<BookingRequest> bookingRequestList = new ArrayList<>();
	    
	    try {
	        // Cleaning Port strings (remove sequence prefix if exists, e.g., "03-SARGT" -> "SARGT")
	        String cleanPol = (pol != null && pol.contains("-")) ? pol.split("-")[1].trim() : pol;
	        String cleanPod = (pod != null && pod.contains("-")) ? pod.split("-")[1].trim() : pod;

	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
	        		BtlReportsQueryUtil.GET_SPECIFIC_BOOKING_DETAILS_BY_LEG(), 
	            new Object[] { bookReqId, cleanPol, cleanPod }
	        );

	        for (Map<String, Object> row : rows) {
	            BookingRequest bookingRequestBean = new BookingRequest();
	            
	            // Map Header (same as your original edit logic)
	            bookingRequestHeader.setBookingRequestNo(bookReqId);
	            bookingRequestHeader.setBookReqDt((String) row.get("bkdate"));
	            bookingRequestHeader.setVesselId((String) row.get("vessel_id"));
	            bookingRequestHeader.setVesselName((String) row.get("VESSEL_NAME"));
	            bookingRequestHeader.setVoyageNo((String) row.get("voyage_no"));
	            bookingRequestHeader.setSectorId((String) row.get("sector_id"));
	            bookingRequestHeader.setMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("totalMoves"))));
	            bookingRequestHeader.setisEdit(true);

	            // Map Container Details (copying your existing column mapping)
	            bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
	            bookingRequestBean.setPol(row.get("POLSEQ") + "-" + row.get("POL"));
	            bookingRequestBean.setPod(row.get("PODSEQ") + "-" + row.get("POD"));
	            bookingRequestBean.setFpod((String) row.get("FPOD"));
	            bookingRequestBean.setSlotShortName((String) row.get("slotName"));
	            bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
	            
	            // Numbers
	            bookingRequestBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m20"))));
	            bookingRequestBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("m40"))));
	            bookingRequestBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d20"))));
	            bookingRequestBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("d40"))));
	            bookingRequestBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r20"))));
	            bookingRequestBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("r40"))));
	            bookingRequestBean.setTotTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total_tues"))));
	            bookingRequestBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("weight"))));
	            bookingRequestBean.setOogsl(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("oog_slot_loss"))));
	            
	            // Strings
	            bookingRequestBean.setSpecial((String) row.get("special"));
	            bookingRequestBean.setBillingTerms((String) row.get("billingTerms"));
	            bookingRequestBean.setRemarks((String) row.get("remarks"));
	            bookingRequestBean.setInvoiceToShort((String) row.get("invoiceToShort"));
	            bookingRequestBean.setShipment((String) row.get("shipment"));
	            
	            bookingRequestList.add(bookingRequestBean);
	        }
	        
	        objResultbean.setBookingRequestHeader(bookingRequestHeader);
	        objResultbean.setBookingRequest(bookingRequestList);
	        objResultbean.setSuccess(true);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return objResultbean;
	}
	
//	@Override
//	public Map<String, Integer> getPortSequences(String voyageId) {
//	    Map<String, Integer> portMap = new HashMap<>();
//	    try {
//
////	        String query = "SELECT port_sequence, from_port_id as port FROM voyage_port WHERE voyage_id = ? " +
////	                       "UNION ALL " +
////	                       "SELECT dtl.port_sequence, dtl.port_code AS port " +
////	                       "FROM vsl_voyage_schedule vvs JOIN vsl_voyage_schedule_dtl dtl ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id " +
////	                       "WHERE vvs.voyage_id = ? AND vvs.voyage_id NOT IN (SELECT voyage_id FROM voyage_port)";
//	    	
//	    	String query =
//	    		    "SELECT x.port_sequence AS port_sequence, port \r\n" + 
//	    		    "	    		    FROM ( \r\n" + 
//	    		    "\r\n" + 
//	    		    "	    		       SELECT port_sequence, from_port_id AS port \r\n" + 
//	    		    "	    		       FROM voyage_port \r\n" + 
//	    		    "	    		       WHERE voyage_id = ? \r\n" + 
//	    		    "	    		       UNION ALL \r\n" + 
//	    		    "	    		       SELECT dtl.port_sequence, dtl.port_code AS port \r\n" + 
//	    		    "	    		       FROM vsl_voyage_schedule vvs \r\n" + 
//	    		    "	    		       JOIN vsl_voyage_schedule_dtl dtl \r\n" + 
//	    		    "	    		           ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id \r\n" + 
//	    		    "	    		       WHERE vvs.voyage_id = ? \r\n" + 
//	    		    "	    		       AND vvs.voyage_id NOT IN ( \r\n" + 
//	    		    "	    		           SELECT voyage_id FROM voyage_port )\r\n" + 
//	    		    "	    		    ) x \r\n" + 
//	    		    "	    		    GROUP BY port,x.port_sequence \r\n" + 
//	    		    "	    		    ORDER BY MIN(x.port_sequence)";
//
//	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[]{voyageId, voyageId});
//	        
//	        for (Map<String, Object> row : rows) {
//	            portMap.put(String.valueOf(row.get("port")), Integer.parseInt(String.valueOf(row.get("port_sequence"))));
//	        }
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	    return portMap;
//	}
	
	
	@Override
	public Map<Integer, String> getPortSequences(String voyageId) {

	    Map<Integer, String> portMap = new LinkedHashMap<>();

	    try {

	    	
	    	String query =
	    		    "SELECT x.port_sequence AS port_sequence, port \r\n" + 
	    		    "	    		    FROM ( \r\n" + 
	    		    "\r\n" + 
	    		    "	    		       SELECT port_sequence, from_port_id AS port \r\n" + 
	    		    "	    		       FROM voyage_port \r\n" + 
	    		    "	    		       WHERE voyage_id = ? \r\n" + 
	    		    "	    		       UNION ALL \r\n" + 
	    		    "	    		       SELECT dtl.port_sequence, dtl.port_code AS port \r\n" + 
	    		    "	    		       FROM vsl_voyage_schedule vvs \r\n" + 
	    		    "	    		       JOIN vsl_voyage_schedule_dtl dtl \r\n" + 
	    		    "	    		           ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id \r\n" + 
	    		    "	    		       WHERE vvs.voyage_id = ? \r\n" + 
	    		    "	    		       AND vvs.voyage_id NOT IN ( \r\n" + 
	    		    "	    		           SELECT voyage_id FROM voyage_port )\r\n" + 
	    		    "	    		    ) x \r\n" + 
	    		    "	    		    GROUP BY port,x.port_sequence \r\n" + 
	    		    "	    		    ORDER BY MIN(x.port_sequence)";
	    	
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
	                query,
	                voyageId,
	                voyageId
	        );

	        for (Map<String, Object> row : rows) {

	            Integer sequence = Integer.valueOf(
	                    String.valueOf(row.get("port_sequence")));

	            String port = String.valueOf(row.get("port"));

	            portMap.put(sequence, port);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return portMap;
	}
	
	private BtLReportsBean getPerformanceTrackerById(Integer trackerId) {

	    return jdbcTemplate.queryForObject(
	            BtlReportsQueryUtil.GET_PTR_BY_ID,
	            new BeanPropertyRowMapper<>(BtLReportsBean.class),
	            trackerId
	    );
	}
	
	private ForeCastDtlBean getForecastById(Integer forecastId) {

	    String sql =
	        "SELECT " +
	        "forecast_id, " +
	        "vsl_voy AS vslVoy, " +
	        "pol, " +
	        "pod, " +
	        "customer_name AS customer, " +
	        "customer_code AS custCode, " +
	        "f20, " +
	        "f40, " +
	        "f20rf, " +
	        "f40rf, " +
	        "eta, " +
	        "tons, " +
	        "cargoType, " +
	        "remarks, " +
	        "fpod " +
	        "FROM salesforecast_report " +
	        "WHERE forecast_id = ?";

	    return jdbcTemplate.queryForObject(
	            sql,
	            new Object[]{forecastId},
	            new BeanPropertyRowMapper<>(ForeCastDtlBean.class)
	    );
	}
	
	private BtLReportsBean getPerformanceTrackerByKeys(
	        String voyageNo,
	        String pol,
	        String destination, String fpod) {
	           

	    List<BtLReportsBean> list = jdbcTemplate.query(
	    		BtlReportsQueryUtil.getPerformanceTrackerByKeys,
	            new Object[]{voyageNo, pol, destination, fpod},
	            new BeanPropertyRowMapper<>(BtLReportsBean.class)
	    );

	    return list.isEmpty() ? null : list.get(0);
	}
	
}
