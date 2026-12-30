package com.feedertech.salesmktg.proformainvoicerequest;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateBean;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateQuery;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateResultBean;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationValue;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.bksummary.BookingSummary;

@Repository
public class ProformaBookingSummaryDAOImpl implements ProformaBookingSummaryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ProformaBookingSummaryController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	String whereCond;

	@Override
	public List<ProformaBookingSummary> getBookingSummaryReport(ProformaBookingSummary bookingSummary, boolean isAgent, String portList) {
		List<ProformaBookingSummary> lBookingSummary = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			whereCond = search(bookingSummary);
			if (!isAgent) {
				lBookingSummary = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GETREPORT(null) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
			} else if (!portList.equalsIgnoreCase(null)) {
				lBookingSummary = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GETREPORT(portList) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}
	
	@Override
	public List<ProformaBookingSummary> getBookingSummaryReportNew(ProformaBookingSummary bookingSummary, boolean isAgent, String portList) {
		List<ProformaBookingSummary> lBookingSummary = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			whereCond = search(bookingSummary);
			if (!isAgent) {
				lBookingSummary = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GETREPORT_NEW(whereCond, null) 
						+ " order by booking.pol,booking.pod,mlo.mloShortName", new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
			} else if (!portList.equalsIgnoreCase(null)) {
				lBookingSummary = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GETREPORT_NEW(whereCond, portList)
						+ " order by booking.pol,booking.pod,mlo.mloShortName", new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}

	public String search(ProformaBookingSummary bookingSummary) throws SQLException {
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
		
		
		if (!("").equals(bookingSummary.getSlot())) {
			whereCond = whereCond + "and slot  = '" + bookingSummary.getSlot() + "'";
		}
		if (bookingSummary.getStack() != null && !bookingSummary.getStack().isEmpty()) {
			whereCond += " and bd.STACK='" + bookingSummary.getStack() + "'";
		}
		if (bookingSummary.getMlo() != null && !bookingSummary.getMlo().isEmpty()) {
			whereCond += " and bd.MLO='" + bookingSummary.getMlo() + "'";
		}
		System.out.println("condition" + whereCond);
		return whereCond;
	}

	@Override
	public ProformaBookingSummaryResultBean getvessel(String formCode, String userId) {
		ProformaBookingSummaryResultBean objBookingSummaries = new ProformaBookingSummaryResultBean();
		List vesselList = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (userId.equalsIgnoreCase("E708") || userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401")){
            	vesselList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_VESSEL_GALEX_CSC, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
    					formCode, userId);
    			objBookingSummaries.setVesselList(vesselList);
    			objBookingSummaries.setMessage("success");	
			} else {
            if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
            	vesselList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
    					formCode, userId);
    			objBookingSummaries.setVesselList(vesselList);
    			objBookingSummaries.setMessage("success");	
            }
            else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
            	
            	vesselList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_VESSEL_SIN, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
    					formCode, userId);
    			objBookingSummaries.setVesselList(vesselList);
    			objBookingSummaries.setMessage("success");
            	
            }
            else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//          	  Other than Dubai
          	  
            	vesselList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_VESSEL_MY, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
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
	public ProformaBookingSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList) {
		ProformaBookingSummaryResultBean objBookingSummaries = new ProformaBookingSummaryResultBean();
		List podList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!isAgent) {
				podList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_POL(null), new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
						new Object[] { voyageNo });
			} else if (!portList.equalsIgnoreCase(null)) {
				podList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_POL(portList), new BeanPropertyRowMapper<>(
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
	public ProformaBookingSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList) {
		ProformaBookingSummaryResultBean objBookingSummaries = new ProformaBookingSummaryResultBean();
		List podList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!isAgent) {
				podList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_POD, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
						new Object[] { voyageNo });
			} else if (!portList.equalsIgnoreCase(null)) {
				podList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_POD, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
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
	public ProformaBookingSummaryResultBean getvoyage(String vesselId) {
		ProformaBookingSummaryResultBean objBookingSummaries = new ProformaBookingSummaryResultBean();
		List voyageList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaBookingSummaryQueryUtil.GET_SERVICE, new Object[] { voyageNo });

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
			Map bookingReq = jdbcTemplate.queryForMap(ProformaBookingSummaryQueryUtil.GET_SERVICECODE + "'" + serviceName + "'");
			sectorCode = (String) bookingReq.get("sector_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in serviceCode", sqle);
		}
		return sectorCode;
	}

	@Override
	public ProformaBookingSummaryResultBean getslot() {
		ProformaBookingSummaryResultBean resultBean = new ProformaBookingSummaryResultBean();
		List slotList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			slotList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_SLOT, new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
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
			Map bookingReq = jdbcTemplate.queryForMap(ProformaBookingSummaryQueryUtil.GET_SlOT_ID, new Object[] { slotName });
			slotId = (String) bookingReq.get("mlo_CODE");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotId;

	}

	@Override
	public ProformaBookingSummaryResultBean grandReportList(ProformaBookingSummary bookingSummary,boolean isAgent,String portList) {
		Set<String> slotList = new HashSet<>();
		ArrayList<String> alSlots = new ArrayList<>();
		Map<String, ArrayList<ProformaBookingSummaryDto>> bookSumMap = new HashMap<>();
		ProformaBookingSummaryDto bkSummary;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(!portList.isEmpty() && !portList.equals("''")){
			whereCond =" and d.pol in("+portList+") ";
		}else{
			whereCond="";
		}
		whereCond+= searchForReport(bookingSummary);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaBookingSummaryQueryUtil.GET_BOOKING_SUMMARY + whereCond
				+ " group by VOYAGE_NO, pol, pod, MLO_SHORT_NAME ORDER BY  pol, pod, MLO_SHORT_NAME");
		for (Map row : rows) {
			bkSummary = new ProformaBookingSummaryDto();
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
			bkSummary.setSlot(String.valueOf(row.get("MLO_SHORT_NAME")));
			slotList.add(String.valueOf(row.get("MLO_SHORT_NAME")));
			String key = String.valueOf(row.get("pol")) + "~" + bkSummary.getPod();
			if (bookSumMap.containsKey(key)) {
				bookSumMap.get(key).add(bkSummary);
			} else {
				bookSumMap.put(key, new ArrayList<>());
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
				objFinal.put(slot, new ProformaBookingSummaryDto(polAndpod[0], polAndpod[1].trim(), slot));
			}
			ArrayList<ProformaBookingSummaryDto> finalbookSumMap = new ArrayList<>();
			finalbookSumMap = (ArrayList<ProformaBookingSummaryDto>) pair.getValue();
			ProformaBookingSummaryDto totaloFslots = new ProformaBookingSummaryDto();
			for (ProformaBookingSummaryDto bookingSummaryDto : finalbookSumMap) {

				objFinal.put(bookingSummaryDto.getSlot(), bookingSummaryDto);
				totaloFslots.setSum20(totaloFslots.getSum20().add(bookingSummaryDto.getSum20()));
				totaloFslots.setSum40(totaloFslots.getSum40().add(bookingSummaryDto.getSum40()));
				System.out.println(bookingSummaryDto.getTotaltues());
				totaloFslots.setTotaltues(totaloFslots.getTotaltues().add(
						bookingSummaryDto.getTotaltues() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotaltues()));
				totaloFslots.setTotlWeight(totaloFslots.getTotlWeight().add(
						bookingSummaryDto.getTotlWeight() == null ? BigDecimal.ZERO : bookingSummaryDto.getTotlWeight()));

			}
			objFinal.put("TOTAL", totaloFslots);
			finalBookingSummaryList.add(objFinal);
		}

		ProformaBookingSummaryResultBean bkrs = new ProformaBookingSummaryResultBean();
		bkrs.setSlotSet(alSlots);
		bkrs.setResultList(finalBookingSummaryList);
		return bkrs;
	}

	private String searchForReport(ProformaBookingSummary bookingSummary) {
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
		if (!("").equals(bookingSummary.getSlot())) {
			String Code = bookingSummary.getSlot();
			String mloName = getmloName(Code);
			whereCond = whereCond + " and MLO_SHORT_NAME  = '" + mloName + "'";
		}
		if (bookingSummary.getStack() != null && !bookingSummary.getStack().isEmpty()) {
			whereCond += " and d.STACK='" + bookingSummary.getStack() + "'";
		}
		if (bookingSummary.getMlo() != null && !bookingSummary.getMlo().isEmpty()) {
			whereCond += " and d.mlo='" + bookingSummary.getMlo() + "'";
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
		List<ProformaBookingSummary> allocationList = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GETSERVICEID, new Object[] { sectorId, vesselId });

			for (Map row : rows) {
				serviceId = (Long) row.get("SERVICE_ID");
			}

			//if (serviceId != "") {
				allocationList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GETALLOCATIONTEUS_SUMMARY, new BeanPropertyRowMapper<>(
						ProformaBookingSummary.class), new Object[] { serviceId });
		//	}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in allocation Tues Summary", e);
		}

		return allocationList;
	}

	@Override
	public List<ProformaBookingSummary> getUtilizedTeus(ProformaBookingSummary bookingSummary) {
		List<ProformaBookingSummary> utilizedList = null;
		try {
			whereCond = search(bookingSummary);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			whereCond = searchForUtilization(bookingSummary);
			utilizedList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_UTILIZATION_SUMMARY + whereCond + " ORDER BY  pol, pod, MLO_SHORT_NAME",
					new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return utilizedList;
	}

	public String searchForUtilization(ProformaBookingSummary bookingSummary) throws SQLException {
		String whereCond = "H.VOYAGE_NO='" + bookingSummary.getVoyageNo() + "'";
		if (bookingSummary.getPolwithSeq() != null && !bookingSummary.getPolwithSeq().isEmpty()) {
			String PolwithSeq = (bookingSummary.getPolwithSeq());
			String[] splitPol = PolwithSeq.split("-");
			String pol = splitPol[1];
			whereCond = whereCond + "and D.POL ='" + pol + "'";
		}
		if (bookingSummary.getPodwithSeq() != null && !bookingSummary.getPodwithSeq().isEmpty()) {
			String PodwithSeq = (bookingSummary.getPodwithSeq());
			String[] splitPod = PodwithSeq.split("-");
			String pod = splitPod[1];
			whereCond = whereCond + "and D.POD ='" + pod + "'";
		}
		if (!("").equals(bookingSummary.getSlot())) {
			whereCond = whereCond + "and D.SLOT  = '" + bookingSummary.getSlot() + "'";
		}
		System.out.println("condition" + whereCond);
		return whereCond;
	}

	@Override
	public String getVesselNameById(String vesselCode) {
		String vesselName = "";
		try {
			vesselName = jdbcTemplate.queryForObject(ProformaBookingSummaryQueryUtil.SELECT_VESSEL_NAME_BY_VESSEL_CODE, new Object[] { vesselCode },
					String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselName;
	}

	@Override
	public ProformaBookingSummaryResultBean getStack() {
		ProformaBookingSummaryResultBean objBookingSummaries = new ProformaBookingSummaryResultBean();
		List<SelectivityBean> stackList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			stackList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.SELECT_STACK_TBL,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			objBookingSummaries.setStackList(stackList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objBookingSummaries;

	}

	@Override
	public List<ProformaBookingSummary> getProvBookingSummaryReport(ProformaBookingSummary bookingSummary, boolean isAgent, String userPort) throws Exception {
		List<ProformaBookingSummary> lBookingSummary = new ArrayList<>();
		try {
			whereCond = search(bookingSummary);
			if (!isAgent) {
				lBookingSummary = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GETDRAFTREPORT(null) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
			} else if (!userPort.equalsIgnoreCase(null)) {
				lBookingSummary = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GETDRAFTREPORT(userPort) + whereCond
						+ " order by bd.pol,bd.pod,mm.MLO_SHORT_NAME", new BeanPropertyRowMapper<>(ProformaBookingSummary.class));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lBookingSummary;
	}

	@Override
	public Boolean uploadfile(ProformaBookingSummary bean, String bookDtlId) {
		Boolean response =false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.update (ProformaBookingSummaryQueryUtil.UPDATE_FILE_BOOKING, bean.getDocFile(), bookDtlId);
			response = true;
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return response;
	}
	
	
	@Override
	public boolean cancelProformaInvoiceRequest(String bookDtlId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isDelete = false;
		int i = 0;
		
		try {

			i = jdbcTemplate.update(ProformaBookingSummaryQueryUtil.sDeleteRequest, new Object[] { bookDtlId });

			if (i >= 1) {
				isDelete = true;
				
				int polwithSeq = 0;
				int podwithSeq = 0;
				ProformaBookingSummary bookingRequestBean = new ProformaBookingSummary();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaBookingSummaryQueryUtil.sBookingDtl + "'"
						+ bookDtlId+ "' ,','),'''','')) order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");
				for (Map<String, Object> row : rows) {
					
					bookingRequestBean.setBookDtlId(bookDtlId);
					bookingRequestBean.setVesselId((String) row.get("vessel_id"));
					bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
					bookingRequestBean.setVoyageNo((String) row.get("voyage_no"));
					bookingRequestBean.setSectorId((String) row.get("sector_id"));
					
					bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
					String polname = (String) row.get("POL");
					polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
					bookingRequestBean.setPol(polwithSeq + "-" + polname);
					bookingRequestBean.setPolSequence(polwithSeq);
					String podname = (String) row.get("POD");
					podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
					String polSequence = String.valueOf(polwithSeq);
					bookingRequestBean.setPodSequence(podwithSeq);
					bookingRequestBean.setPod(podwithSeq + "-" + podname);
					bookingRequestBean.setSlot((String) row.get("slot"));
					bookingRequestBean.setSlotShortName((String) row.get("slotName"));
					bookingRequestBean.setFpod((String) row.get("FPOD"));
					bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
					bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
					
					}
				
				CancelledMail(bookingRequestBean, userDetails.getUserId(),userDetails.getEmail());
				
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in update Vessel Master", e);
		}
		return isDelete;
	}	
	
	
	@Override
	public ProformaBookingSummaryResultBean updateProformaInvoiceRequest(String bookDtlId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int i = 0;
		ProformaBookingSummary bean = new ProformaBookingSummary();
		ProformaBookingSummaryResultBean beanRet = new ProformaBookingSummaryResultBean();
		try {

				int j = jdbcTemplate.queryForInt(ProformaBookingSummaryQueryUtil.sCheckFLAG, new Object[] { bookDtlId });
				
				if (j == 1) {
					
					i = jdbcTemplate.update(ProformaBookingSummaryQueryUtil.sUpdateStatus,
							new Object[] {userDetails.getUserId(), bookDtlId });
				} else {
					
					i = jdbcTemplate.update(ProformaBookingSummaryQueryUtil.sAddRequest,
							new Object[] { bookDtlId, userDetails.getUserId() });
				}
				
				if(i>=1){
					isAdded = true;	
					int polwithSeq = 0;
					int podwithSeq = 0;
					ProformaBookingSummary bookingRequestBean = new ProformaBookingSummary();
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaBookingSummaryQueryUtil.sBookingDtl + "'"
							+ bookDtlId+ "' ,','),'''','')) order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ");
					for (Map<String, Object> row : rows) {
						
						bookingRequestBean.setBookDtlId(bookDtlId);
						bookingRequestBean.setVesselId((String) row.get("vessel_id"));
						bookingRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
						bookingRequestBean.setVoyageNo((String) row.get("voyage_no"));
						bookingRequestBean.setSectorId((String) row.get("sector_id"));
						
						bookingRequestBean.setMlo((String) row.get("MLO_SHORT_NAME"));
						String polname = (String) row.get("POL");
						polwithSeq = Integer.valueOf(String.valueOf(row.get("POLSEQ")));
						bookingRequestBean.setPol(polwithSeq + "-" + polname);
						bookingRequestBean.setPolSequence(polwithSeq);
						String podname = (String) row.get("POD");
						podwithSeq =  Integer.valueOf(String.valueOf(row.get("PODSEQ")));
						String polSequence = String.valueOf(polwithSeq);
						bookingRequestBean.setPodSequence(podwithSeq);
						bookingRequestBean.setPod(podwithSeq + "-" + podname);
						bookingRequestBean.setSlot((String) row.get("slot"));
						bookingRequestBean.setSlotShortName((String) row.get("slotName"));
						bookingRequestBean.setFpod((String) row.get("FPOD"));
						bookingRequestBean.setSubslotShortCode((String) row.get("SUBSLOT"));
						bookingRequestBean.setSubslotShortName((String) row.get("subslotName"));
						
						}	
					
					bean = UpdateMail(bookingRequestBean, userDetails.getUserId(),userDetails.getEmail());
					beanRet.setSuccess(isAdded);
					beanRet.setMessage(bean.getMessage());
					
					
				}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in update Vessel Master", e);
		}
		return beanRet;
	}	
	
	private ProformaBookingSummary UpdateMail(ProformaBookingSummary bookingRequestBean, String userId, String userEmailId) {
		String mailid = "";
		String toEmailid = "";
		final ProformaBookingSummary bean = new ProformaBookingSummary();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String date="";
            query="select to_char(created_date,'dd/mm/yyyy') from proforma_invoice_request where book_dtl_id='"+bookingRequestBean.getBookDtlId()+"' limit 1";
			
            JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			date = jdbcTemplate.queryForObject(query, String.class);
			mailid = "appsupport@marsaocean.com";
			toEmailid = userEmailId + "," + "appsupport@marsaocean.com";
			String[] to = toEmailid.split(",");
			String[] toCCMailIds = {"support@paragondynamics.in"};
			
			
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setBccEmailAddress(toCCMailIds);
			email.setSubject("PROFORMA INVOICE REQUEST - " + bookingRequestBean.getVoyageNo()+ " - "+bookingRequestBean.getBookDtlId());

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Proforma Invoice requested for below booking:" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BOOK. DTL ID</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">VESSEL</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">VOYAGE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POL</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POD</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">FPOD</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">REQUESTED DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">REQUESTED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
//			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > " + "<a href=\"";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getBookDtlId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getVoyageNo() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getPol() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getPod() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getFpod() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getMlo() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(userDetails.getUsername()+"-" +userId) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");
			
			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			//String emp = jdbcTemplate.queryForObject(ProformaBookingSummaryQueryUtil.getEmpName, new Object[] { userDetails.getUserId() }, String.class);

			sb.append("Team - MARSALINER<br><br>");

			email.setBodyHtml(sb.toString());
			
			final Email emailData = email;


			new Thread(new Runnable() {
				@Override
				public void run() {

					try {
						MailUtility.sendMail(emailData, "");
						bean.setMessage("Mail has been sent!");
					} catch (Exception e) {
						e.printStackTrace();
						bean.setMessage("Erro in mail sending.");
					}

				}
			}).start();
			
	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	private void CancelledMail(ProformaBookingSummary bookingRequestBean, String userId, String userEmailId) {
		String mailid = "";
		String toEmailid = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String date="";
            query="select to_char(now(),'dd/mm/yyyy')";
			
            JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			date = jdbcTemplate.queryForObject(query, String.class);
			mailid = "appsupport@marsaocean.com";
			toEmailid = userEmailId + "," + "appsupport@marsaocean.com";
			
			String[] to = toEmailid.split(",");
			String[] toCCMailIds = {"support@paragondynamics.in"};
			
			
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setBccEmailAddress(toCCMailIds);
			email.setSubject("PROFORMA INVOICE REQUEST CANCELLED - " + bookingRequestBean.getVoyageNo()+ " - "+bookingRequestBean.getBookDtlId());

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Proforma Invoice request cancelled for below booking:" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BOOK. DTL ID</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">VESSEL</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">VOYAGE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POL</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POD</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">FPOD</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CUSTOMER</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CANCELLED DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CANCELLED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
//			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > " + "<a href=\"";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getBookDtlId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getVoyageNo() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getPol() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getPod() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getFpod() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bookingRequestBean.getMlo() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(userDetails.getUsername()+"-" +userId) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");
			
			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			//String emp = jdbcTemplate.queryForObject(ProformaBookingSummaryQueryUtil.getEmpName, new Object[] { userDetails.getUserId() }, String.class);

			sb.append("Team - MARSALINER<br><br>");

			email.setBodyHtml(sb.toString());
			
			final Email emailData = email;


			new Thread(new Runnable() {
				@Override
				public void run() {

					try {
						MailUtility.sendMail(emailData, "");
						
					} catch (Exception e) {
						e.printStackTrace();
					}

				}
			}).start();
			
			
			
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public String getVesselName(String vesselCode) throws CustomException {
		String vesselName = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getVesselName, vesselCode);
			for (Map<String, Object> row : rows) {
				vesselName = row.get("vessel_name").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return vesselName;
	}

	@Override
	public String getTaxStatuse(String voyageId) throws CustomException {
		String taxStatus = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getTaxStatus, voyageId);
			if (rows != null) {
				taxStatus = "Y";
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return taxStatus;
	}

	@Override
	public String getcompcodebysector(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getcompanycode, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("sec_company_code").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}
	
	@Override
	public List<ProformaInvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException {
		List<ProformaInvoiceGenerateBean> countryForInvoicePaymentList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			countryForInvoicePaymentList = jdbcTemplate.query(ProformaInvoiceGenerateQuery.selectCountryforpaymentterms,new BeanPropertyRowMapper<>(ProformaInvoiceGenerateBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return countryForInvoicePaymentList;
	}
	
	@Override
	public ArrayList showInvoiceList(ProformaInvoiceGenerationValue viewlist,String mode) throws CustomException {
		int whereappend = 0;
		String bookingQuery = null;
		if (viewlist.getVoyageId() != null && !viewlist.getVoyageId().isEmpty()) {
			bookingQuery = ProformaInvoiceGenerateQuery.bookingListQuery + " and h.voyage_no='" + viewlist.getVoyageId().trim() + "'";
			whereappend = 1;
		}

		if (viewlist.getCustomer() != null && !viewlist.getCustomer().isEmpty()) {
			if (whereappend == 1) {
				bookingQuery = bookingQuery + " and d.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 2;
			} else {

				bookingQuery = ProformaInvoiceGenerateQuery.bookingListQuery + " and d.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 3;
			}
		}


		ArrayList bookingList = getBillNoList(bookingQuery, viewlist,mode);

		ArrayList viewlistpage = getQuotationList(bookingList, viewlist);

		return viewlistpage;
	}

	private ArrayList getBillNoList(String blnoquery, ProformaInvoiceGenerationValue invoiceGenerateVal,String mode) {

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		ArrayList<String> billNoList = new ArrayList();
		try {
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			String userId = userDetails.getUserId();
			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
					blnoquery = blnoquery + " and d.pol='" + invoiceGenerateVal.getPol().trim() + "' "
							+ " and d.pod='" + invoiceGenerateVal.getPod().trim() + "'";
				} else {
					blnoquery = blnoquery + "  and d.pol='" + invoiceGenerateVal.getPol().trim() + "' ";
				}
			} else if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				blnoquery = blnoquery + " and d.pod='" + invoiceGenerateVal.getPod().substring(0, invoiceGenerateVal.getPol().length() - 2) + "'";
			}
			
			if (invoiceGenerateVal.getBookDtlId() != null && !invoiceGenerateVal.getBookDtlId().isEmpty()) {
				blnoquery = blnoquery + " and d.book_dtl_id='" + invoiceGenerateVal.getBookDtlId() + "'";
			}
			
			blnoquery = blnoquery + " order by d.polseq,d.POD,d.MLO ";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(blnoquery);
			
			System.out.println("New Booking List Query ==> "+blnoquery);

			for (Map<String, Object> row : rows) {
				billNoList.add(row.get("billno").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return billNoList;
	}
	
	private String gettingSubSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.selectSubSlotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SUBSLOT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private List<Map<String, Object>> gettingPortOFLoading(String blno) {
		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList("select pol,pod,fpod from booking_request_detail where book_dtl_id = ?", blno);
//			for (Map<String, Object> row : rows) {
//				slotname = row.get("subslot").toString();
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	// //////////////getting slot name in quotation
	// list///////////////////////////////////

	private String gettingSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.selectslotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("slot").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private String getSpecialTerm(String blno) {

		List<Map<String, Object>> rows = null;
		String special = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SPECIAL") != null)
					special = row.get("special").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return special;
	}
	
	
	private String getTs(String blno) {

		List<Map<String, Object>> rows = null;
		String flag = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getTs, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("FLAG") != null)
					flag = row.get("FLAG").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	private ArrayList getQuotationList(ArrayList billnoList, ProformaInvoiceGenerationValue invoiceGenerateVal) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList showlist = new ArrayList();
		String imcomsg = "";
		String slotlossmsg = "";
		String passmsg = "";
		String imcoThc = "";
		String passmsg1 = "";
		String passmsg2 = "";
		String passmsg3 = "";
		String subslotCodeCheck = "C00312";
		String subslotNameCheck = "BTL";
		ArrayList retlist = new ArrayList();
		List<Map<String, Object>> resultOneoff;
		List<Map<String, Object>> result;
		
		try {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = new Date();
			Date boxDate = df.parse("23/12/2017");
			
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;

			String oneOffTeusCond="";
			if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028") ){
				oneOffTeusCond = " and b.total_tues=COALESCE(NULLIF(quot_teus,''),null)::integer ";
			}
			
			for (int i = 0; i < billnoList.size(); i++) {
				System.out.println(billnoList.get(i).toString());
				Boolean groupInvoice = false;
				
				String polrestrict = "";
				String podrestrict = "";
				String mloRestrict = "";
				String fpodrestrict = "";
				String billingTerms = "",slShipment="";
				String specialTerm = getSpecialTerm(billnoList.get(i).toString());
				
				List<Map<String, Object>> polpod;
				polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD,mlo FROM booking_request_detail WHERE book_dtl_id = ?",billnoList.get(i).toString().toUpperCase());
				
				for (Map<String, Object> row1 : polpod) {
					polrestrict = (String) row1.get("POL");
					podrestrict = (String) row1.get("POD");
					fpodrestrict = (String) row1.get("FPOD");
					mloRestrict = (String) row1.get("mlo");
				}
				
				String sailingDate = new String();
				List<Map<String, Object>> loadDetails;
				loadDetails = jdbcTemplate.queryForList("select to_char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) "
						+ " from voyage_port where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ) :: date,'dd/mm/yyyy') as sailing_dt,null_or_empty(d.billing_terms,'') as billingTerms  "
						+ " from booking_request_detail d,	booking_request_header h,proforma_invoice_request p where "
						+ " h.book_req_id = d.book_req_id  and d.book_dtl_id = p.book_dtl_id and p.status = 'P' and d.book_dtl_id = ? ",billnoList.get(i).toString().toUpperCase());
				
				for (Map<String, Object> row1 : loadDetails) {
					sailingDate = (String) row1.get("sailing_dt");
					billingTerms = (String) row1.get("billingTerms");
				}
				
//				String sailingDate = jdbcTemplate.queryForObject(
//						"select to_char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) "
//						+ " from voyage_port where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ) :: date,'dd/mm/yyyy') as sailing_dt "
//						+ " from booking_request_detail d,	booking_request_header h,proforma_invoice_request p where "
//						+ " h.book_req_id = d.book_req_id  and d.book_dtl_id = p.book_dtl_id and p.status = 'P' and d.book_dtl_id = ? ",new Object[] {billnoList.get(i).toString().toUpperCase()}, String.class);
				 
				sailDate = df.parse(sailingDate);
				String subSlotOFLoading = gettingSubSlotName(billnoList.get(i).toString());
				List<Map<String, Object>> polPod = gettingPortOFLoading(billnoList.get(i).toString());
				String blPol = polPod.get(0).get("pol").toString();
				String blPolISO = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.get_port_iso,new Object[]{polPod.get(0).get("pol").toString()},String.class);
				String blPod = polPod.get(0).get("pod").toString();
				String blFpod = polPod.get(0).get("fpod").toString();
				String sector = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSector,new Object[]{billnoList.get(i).toString().toUpperCase()},String.class);

				boolean isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,blPol,blFpod},Boolean.class);
				/////to check either POL or POd based ISO
				if(isIsoBased==false){
					isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,blPol,blFpod},Boolean.class);
				}
				boolean checkOneOffGrouping = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_loading_oneoff_group,new Object[]{ billnoList.get(i).toString().toUpperCase(),billnoList.get(i).toString().toUpperCase() },Boolean.class);

				if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					if(mloRestrict.equals("C00207") ){
						////hmm customer check/////
						int hmmteus = 0;
						List<Map<String, Object>> hmmteusBl = jdbcTemplate.queryForList("select null_or_empty(sum(total_tues )::integer,0) tteus,string_agg(book_dtl_id,',') blnoss  from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id=brd.book_req_id where brd.book_dtl_id not in (select pibd.bl_no from proforma_invoice_bl_dtl pibd) and brd.wo_no!='TBA' and (brd.special='One-Off Rate' or brd.billing_terms='One-Off Rate' ) and brh.voyage_no =get_booking_voyage(?) and   (brd.pol in ('AEJE1','AEJE2','AEJE3','AEJE4') or brd.pod in('AEJE1','AEJE2','AEJE3','AEJE4') ) AND  brd.wo_no like '%'||split_part(get_booking_wo_no(?),'/',1)||'%'  and brd.mlo='C00207'",billnoList.get(i).toString().toUpperCase(),billnoList.get(i).toString().toUpperCase());
//						"select sum(no_of_teus ) tteus,string_agg(bl_no,',') blnoss from loading_summary l inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%')  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where l.voyage_id =get_bl_voyage( ? ) and   (l.pol in ('AEJE1','AEJE2','AEJE3') or l.pod in('AEJE1','AEJE2','AEJE3') )AND  L.WO_NO  like '%'||split_part(get_loading_wo_no(?),'/',1)||'%'  and l.mlo='C00207'";
						for (Map<String, Object> rw : hmmteusBl) {
							if(rw.get("tteus")!=null){
								hmmteus = (int) rw.get("tteus");								
							}
						}
						oneOffTeusCond = " and ( "+hmmteus+" =COALESCE(NULLIF(quot_teus,''),null)::integer or b.total_tues=COALESCE(NULLIF(quot_teus,''),null)::integer) ";
					} else if (checkOneOffGrouping && ( (specialTerm != null && !specialTerm.isEmpty() && specialTerm.equalsIgnoreCase("One-Off Rate") ) || 
							(billingTerms != null && !billingTerms.isEmpty() && billingTerms.equalsIgnoreCase("One-Off Rate") ) )  && blPolISO.matches("AEJEA|INNSA|INMUN|SAJED")){
						int totteus = 0;
						List<Map<String, Object>> combineTeusBl = jdbcTemplate.queryForList(" with a1 as ( "
								+ "select brh.voyage_no  ,brd.mlo ,brd.pol,brd.pod,brd.fpod,brd.wo_no ,brd.special ,brd.billing_terms ,brd.slot,brd.subslot,brd.invoice_to,brd.shipment "
								+ "from booking_request_detail brd inner join booking_request_header brh on brh.book_req_id=brd.book_req_id where brd.book_dtl_id=? "
								+ ") "
								+ "select null_or_empty(sum(total_tues  )::integer,0) tteus,string_agg(brd1.book_dtl_id,',') blnoss from booking_request_detail brd1 "
								+ "join booking_request_header brh1 on brh1.book_req_id=brd1.book_req_id join a1 on  (brh1.voyage_no,brd1.mlo, "
								+ " get_port_iso(brd1.pol),(brd1.pod),(brd1.fpod),null_or_empty(brd1.wo_no,'') ,null_or_empty(brd1.special,''), "
								+ " null_or_empty(brd1.billing_terms,'') ,brd1.slot ,brd1.subslot,null_or_empty(brd1.invoice_to,''),null_or_empty(brd1.shipment,'')) in "
								+ " (select a1.voyage_no ,a1.mlo ,get_port_iso(a1.pol),(a1.pod),(a1.fpod),null_or_empty(a1.wo_no,'') ,null_or_empty(a1.special,''), "
								+ "null_or_empty(a1.billing_terms,'') ,a1.slot ,a1.subslot,null_or_empty(a1.invoice_to,''),null_or_empty(a1.shipment,'') from a1) where "
								+ "(brd1.special='One-Off Rate' or brd1.billing_terms='One-Off Rate' ) and brh1.voyage_no=get_booking_voyage(?) ",billnoList.get(i).toString().toUpperCase(),billnoList.get(i).toString().toUpperCase());
						for (Map<String, Object> rw : combineTeusBl) {
							if(rw.get("tteus")!=null){
								totteus = (int) rw.get("tteus");								
							}
						}
						oneOffTeusCond = " and ( "+totteus+" =COALESCE(NULLIF(quot_teus,''),null)::integer ) ";
					}else{
						oneOffTeusCond = " and b.total_tues=COALESCE(NULLIF(quot_teus,''),null)::integer ";						
					}
				}
				
				if( ( ((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT")&&(blFpod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS")) || 
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS")) ||
						(subSlotOFLoading.equalsIgnoreCase("C00286") && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("WIS")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("WIS")) ||
						(subSlotOFLoading.equalsIgnoreCase("C00286") && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312") || subSlotOFLoading.equalsIgnoreCase("C01224") || subSlotOFLoading.equalsIgnoreCase("C01225")) && ((blPol.matches("INKRI")&&(blFpod.matches("SAGT|JCT|CICT"))) || (blFpod.matches("INKRI")&&(blPol.matches("SAGT|JCT|CICT")))) && sector.equalsIgnoreCase("CCG SERVICE")) || 
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && ((blPol.matches("INIXE")&&(blFpod.matches("SAGT|JCT|CICT"))) || (blFpod.matches("INIXE")&&(blPol.matches("SAGT|JCT|CICT")))) && sector.matches("IWCS|CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST")&& blFpod.matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4")&& blFpod.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST"))) && ( sector.equalsIgnoreCase("BMS") || sector.equalsIgnoreCase("JJS"))) ||
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("INVTZ")&& blFpod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT")&& blFpod.matches("INVTZ"))) ) || 
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("INKRI")&&(blFpod.matches("AEJE1|AEJE2|AEJE3|AEJE4"))) || (blFpod.matches("INKRI")&&(blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4")))) && sector.matches("CCG SERVICE|PIX2")) ) || (subSlotOFLoading.equalsIgnoreCase("C01289")) ){
					
					groupInvoice = true;
				}
				if(sailDate.compareTo(boxDate)>0 && subSlotOFLoading.equalsIgnoreCase("C00286")){
					subslotNameCheck = "BOX";
					subslotCodeCheck = "C00286";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01225")){
					subslotNameCheck = "XPF";
					subslotCodeCheck = "C01225";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01289")){
					subslotNameCheck = "FPL";
					subslotCodeCheck = "C01289";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01224")){
					subslotNameCheck = "TWF";
					subslotCodeCheck = "C01224";
				}
				System.out.println("Subslot-"+subslotNameCheck+"--Code-"+subslotCodeCheck);
				
				int oogcount = jdbcTemplate.queryForObject(
						"select count(*) from booking_request_detail where (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + "
						+ " COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(im51_20,0) ) + "
						+ " (COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + "
						+ " COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(im51_40,0) ) =COALESCE(OOG20, 0)+COALESCE(OOG40, 0) "
						+ " and special in ('OOG') and book_dtl_id = ?",new Object[] {billnoList.get(i).toString().toUpperCase()}, Integer.class);
				 
				
				String countEmtContQry = "select count(*) from booking_request_detail ls where "
						+ " ls.pol in (select port_code from port_master where country_id = 'C0017') and "
						+ " ls.pod in (select port_code from port_master where country_id = 'C0017') and "
						+ " ls.fpod in (select port_code from port_master where country_id = 'C0017') and ls.book_dtl_id = ?";
				
				int countCont = 0;
				countCont = jdbcTemplate .queryForObject(countEmtContQry, new Object[]{ billnoList.get(i).toString().toUpperCase() },Integer.class);
				
				String ports = ""; 
				List<Map<String, Object>> portsInd;
				portsInd = jdbcTemplate.queryForList("select port_code as port from port_master where country_id = ?", "C0017");			
				for(Map<String, Object> port : portsInd){
					ports += (String) port.get("port")+"|";
				}
				
				System.out.println("ports:=> "+ports.substring(0, ports.length()-1));
						
				System.out.println(polrestrict+" "+podrestrict);
				
				if((CommonUtil.returnEmptyForNull(polrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
						CommonUtil.returnEmptyForNull(podrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
						CommonUtil.returnEmptyForNull(fpodrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY")) && !(countCont>0) && !(sector.equalsIgnoreCase("IWCS"))){
					System.out.println("indian ports with non-empty cntr");
				}else{
							
						System.out.println("all ports also with indian ports with empty cntr generate invoice");
						
						
						String slot = gettingSlotName(billnoList.get(i).toString());
//						String subSlot = gettingSubSlotName(billnoList.get(i).toString());
						
//						String specialTerm = getSpecialTerm(billnoList.get(i).toString());
//						String ship = getShipment(billnoList.get(i).toString());
						String tsFlag = getTs(billnoList.get(i).toString());	
						
						

						resultOneoff = new ArrayList<>();
						if (((specialTerm != null && !specialTerm.isEmpty()) || (billingTerms != null && !billingTerms.isEmpty()))
								&& (specialTerm.equalsIgnoreCase("One-Off Rate") || billingTerms.equalsIgnoreCase("One-Off Rate")) ) {
							
							if(tsFlag.endsWith("1")){
							if(oogcount>0){
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.Oneoffquotlistquery2+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());

							}else{
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.Oneoffquotlistquery2+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
 
							}
							
							}else{
							resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.Oneoffquotlistquery3+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							
							////checking for BTL & BOX subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
							resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							//}
							
						////checking for XPF subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")  && groupInvoice){
							resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							//}
	
							///////checking for FPL subslot/////
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") &&  groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
							/////
						
						
						if(company.equals("C0003") && tsFlag.endsWith("1") && resultOneoff.size() == 0){
						
							if ("BA1000".equals(slot)) {
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.OneoffquotlistquerySin+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
						}
						
		 				
						if (resultOneoff.size() == 0) {
							
							
								if(tsFlag.endsWith("1")){
									resultOneoff = jdbcTemplate.queryForList("select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from vw_booking_qt_dtls_iso a,VW_BOOKING_INV_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
											+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QT%'"+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								}else{
									resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.Oneoffquotlistquery1+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								}
							////checking for BTL & BOX subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								/////end ////
								
							////checking for XPF subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")  && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								/////end ////
								
							////checking for FPL subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck)  && subslotCodeCheck.equals("C01289") && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								/////end ////
							
							
							if("BA1000".equals(slot) && (polrestrict.toUpperCase().matches("QAHMD|CNSHA|CNNGB|CNTSN|MYPKG|MYPKL|CNTAO|CNDCB|CNXMN|CNTAG|VNSGN|VNCMT|VNITC") || podrestrict.toUpperCase().matches("QAHMD|CNSHA|CNNGB|CNTSN|MYPKG|MYPKL|CNTAO|CNDCB|CNXMN|CNTAG|VNSGN|VNCMT|VNITC")) )
							{
								resultOneoff = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.Oneoffquotlistquery4+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
						}
				}
						if (resultOneoff.size() == 0  && ( !specialTerm.equalsIgnoreCase("One-Off Rate") && !billingTerms.equalsIgnoreCase("One-Off Rate") ) ) {
		
							result = new ArrayList<>();
							
							//if ("BA1000".equals(subSlot)) {
							if(tsFlag.endsWith("1")){	
							result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquery2, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquery3, billnoList.get(i).toString().toUpperCase());	
							}
							//}
						////checking for BTL & BOX subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
								result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						////checking for XPF subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")   && groupInvoice){
								result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						////checking for FPL subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289")  && groupInvoice){
								result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						
						
						if(company.equals("C0003") && tsFlag.endsWith("1") && result.size() == 0){
						
							if ("BA1000".equals(slot)) {
								
								result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquerySinTs, billnoList.get(i).toString().toUpperCase());
								
								if (result.size() == 0) {
								
								result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquerySin, billnoList.get(i).toString().toUpperCase());
								
								}
							}	
							
						}
						
						if (result.size() == 0) {
							
							if ("BA1000".equals(slot)) {
								result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquery1, billnoList.get(i).toString().toUpperCase());
							} else {
								result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
							}
							
						}
						
						}else{
						
							result = resultOneoff;
							
						}
						
						if (result.size() > 0) {
							
//							if(sector.matches("BMS|JJS|UAE-UMQ") && (blPol.contains("JEA") || blFpod.contains("JEA") ) ){
//								isIsoBased = true;
//							}
//							if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (blPol.matches("JCT|CICT|SAGT") || blFpod.matches("JCT|CICT|SAGT") ) ){
//								isIsoBased = true;
//							}
//							if(sector.matches("GALEX|CISC|CSC") && (blPol.matches("MYPKL|MYPKG") || blFpod.matches("MYPKL|MYPKG") ) ){
//								isIsoBased = true;
//							}
							String tempBl1 = "";
							String tempBl2 = "";
										
						//////picking non imco quote for non imco loadings with POL or POD as HAMAD////
							if( (polrestrict.matches("QAHMD") || podrestrict.matches("QAHMD") || fpodrestrict.matches("QAHMD")) && !groupInvoice){
								Boolean checkImco = false;
								checkImco = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_imco,new Object[]{billnoList.get(i).toString()},Boolean.class);
								if(result.size()>1 && !checkImco){
									String quotNoList = "";
									String quotNoIMCOList = "";
									for (Map<String, Object> row : result) {
										quotNoList = quotNoList.isEmpty() ? (String) row.get("QUOTATION_NO") : quotNoList+","+(String) row.get("QUOTATION_NO");
									}
									/////////getting imco containing quotes/////////
									List<Map<String, Object>> rowss = null;
									rowss = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.get_imco_quote_list, billnoList.get(i).toString(),quotNoList);
									if( (rowss==null || rowss.size()==0) && isIsoBased){
										rowss = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.get_imco_quote_list_iso, billnoList.get(i).toString(),quotNoList);										
									}

									for (Map<String, Object> ro : rowss) {
										quotNoIMCOList = ro.get("quot").toString();
									}
									if(quotNoIMCOList!=null && !quotNoIMCOList.isEmpty()){
										String[] quotNoIMCOListArr = quotNoIMCOList.split(",");
//										Collections.reverse(result);
										//////removal of imco quote from quote list to get non imco quote list///
										List<Map<String, Object>> nonImco = new ArrayList<>();
										if(quotNoIMCOListArr!=null && quotNoIMCOListArr.length<result.size()){
											///checked count for - imco quotes are removed if only non imco quotes are present//////
											for(Map<String, Object> row : result){
												Boolean isAvailable = false;
													for(int z=0;z<quotNoIMCOListArr.length;z++){
														if(((String) row.get("QUOTATION_NO")).equals(quotNoIMCOListArr[z])){
															isAvailable =true;
															break;
														}
													}
													if(!isAvailable){
														nonImco.add(row);
													}
											}
											result = nonImco;
										}
									}
								}
							}
						//////end of picking non imco quote for non imco loadings with POL or POD as HAMAD////	
							
							for (Map<String, Object> row : result) {
								String quotno = (String) row.get("QUOTATION_NO");
								String quotPayer = (String) row.get("shipper_id");
								int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG' and quotation_type='ONEOFF' and voyage=?"
										,new Object[] {quotno,invoiceGenerateVal.getVoyageId()}, Integer.class);
								ProformaInvoiceGenerateResultBean invoiceGenVal = getShowList(invoiceGenerateVal, quotno, billnoList.get(i).toString(),quotPayer);
								if(company.equals("C0003")){
								if(oogcount>0){
									
									
									if(oogquotation==0){
										invoiceGenVal=null;
									}
									
									}else{
										if(oogquotation>0){
											invoiceGenVal=null;
										}
									}
								}
								//anandh
								if (invoiceGenVal != null) {
									
									tempBl2 = invoiceGenVal.getSubmitBlno();
									
									if(tempBl1.equals("")){
									tempBl1 = tempBl2;	
									invoiceGenVal.setMultiQuot("N");
									}else if(tempBl1.equals(tempBl2)){
										invoiceGenVal.setMultiQuot("Y");	
									}else{
										tempBl1 = tempBl2;
										invoiceGenVal.setMultiQuot("N");
									}
		
									if (invoiceGenVal.getSubmitDisableMode().equals("No") && !invoiceGenVal.getCheckalt()) {
										showlist.add(invoiceGenVal);
									}
									// /////////////////////////////Added code to be
									// checked///////////////////////////////////////////
									if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
										String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
										if (!"NoNeed".equals(imcoThcmsg)) {
											if ("".equals(imcoThc)) {
												imcoThc = imcoThcmsg;
											} else {
												imcoThc += "," + imcoThcmsg;
											}
										}
									}
		
									String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcomssg)) {
										if ("".equals(imcomsg)) {
											imcomsg = imcomssg;
										} else {
											imcomsg += "," + imcomssg;
										}
									}
		
									String slotlossalert = checkslotlossrate(invoiceGenVal);
									if (!"NoNeed".equals(slotlossalert)) {
										if ("".equals(slotlossmsg)) {
											slotlossmsg = slotlossalert;
										} else {
											slotlossmsg += "," + slotlossalert;
										}
									}
		
									if (!"".equals(imcomsg)) {
										passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
									}
									if (!"".equals(slotlossmsg)) {
										passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
									}
									if (!"".equals(imcoThc)) {
										passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
									}
		
									if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
										passmsg = passmsg1 + passmsg2 + passmsg3;
									}
		
								}
							}
						}
						
						//11.1.16
						
						else{
							
						String pol = "";
						String pod = "";
						
						List<Map<String, Object>> maps;
						maps = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getBillDetail, billnoList.get(i).toString().toUpperCase());
						
						for (Map<String, Object> row1 : maps) {
						pol = (String) row1.get("POL");
						pod = (String) row1.get("POD");
						}
						
						if(pol.matches("JA3|JEB") || pod.matches("JA3|JEB")){
						boolean isPolChange = false;
						
						if ("BA1000".equals(slot)) {
							if(pol.matches("JA3|JEB")){	
							isPolChange = true;
							result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotlistPolChange, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotlistPodChange, billnoList.get(i).toString().toUpperCase());	
							}
							
						} else {
							if(pol.matches("JA3|JEB")){	
							isPolChange = true;
							result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquerynonsimatechPol, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quotlistquerynonsimatechPod, billnoList.get(i).toString().toUpperCase());	
							}
		
						}
					
						for (Map<String, Object> row : result) {
							 
							String quotno = (String) row.get("QUOTATION_NO");
//							boolean isIsoBased =false;
							ProformaInvoiceGenerateResultBean invoiceGenVal = getShowListWithPortChange(invoiceGenerateVal, quotno, billnoList.get(i).toString(), isPolChange,isIsoBased);
							int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG'"
									,new Object[] {quotno}, Integer.class);
							if(company.equals("C0003")){
							if(oogcount>0){								
								if(oogquotation==0){
									invoiceGenVal=null;
								}								
								}else{
									if(oogquotation>0){
										invoiceGenVal=null;
									}
								}
							}
							if (invoiceGenVal != null) {
		
								//showlist.add(invoiceGenVal);
								// /////////////////////////////Added code to be
								// checked///////////////////////////////////////////
								if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
									String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcoThcmsg)) {
										if ("".equals(imcoThc)) {
											imcoThc = imcoThcmsg;
										} else {
											imcoThc += "," + imcoThcmsg;
										}
									}
								}
		
								String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
								if (!"NoNeed".equals(imcomssg)) {
									if ("".equals(imcomsg)) {
										imcomsg = imcomssg;
									} else {
										imcomsg += "," + imcomssg;
									}
								}
		
								String slotlossalert = checkslotlossrate(invoiceGenVal);
								if (!"NoNeed".equals(slotlossalert)) {
									if ("".equals(slotlossmsg)) {
										slotlossmsg = slotlossalert;
									} else {
										slotlossmsg += "," + slotlossalert;
									}
								}
		
								if (!"".equals(imcomsg)) {
									passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
								}
								if (!"".equals(slotlossmsg)) {
									passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
								}
								if (!"".equals(imcoThc)) {
									passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
								}
		
								if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
									passmsg = passmsg1 + passmsg2 + passmsg3;
								}
								
								invoiceGenVal.setQuotPol(invoiceGenVal.getSubmitPol());
								invoiceGenVal.setQuotPod(invoiceGenVal.getSubmitPod());
														
								invoiceGenVal.setSubmitPol(pol);
								invoiceGenVal.setSubmitPod(pod);

								if (invoiceGenVal.getSubmitDisableMode().equals("No") && !invoiceGenVal.getCheckalt()) {
									showlist.add(invoiceGenVal);
								}
		
							}
						}
						
						}
					
						}	
						//
				}	// indian port
			}
			retlist.add(showlist);
			retlist.add(passmsg);			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retlist;
	}

	
	private String getInvoiceToPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String payer = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_INVOICE_TO_PAYER, blno);

			for (Map<String, Object> row : rows) {
				
				if (row.get("invoice_to") != null) {
				payer = row.get("invoice_to").toString();
				}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return payer;
	}

	
	private String gettingSubSlotPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.selectPayerCode, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("PAYER_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	// //////////////////////////filtering
	// query////////////////////////////////////
	

	private String filteringQuery(ProformaInvoiceGenerationValue invoiceGenerateVal, String query, String subSlot, String invoiceToPayer,String quotPayer) {
		int whereappand = 0;
		try {

			if (invoiceGenerateVal.getSlot() != null && !invoiceGenerateVal.getSlot().isEmpty()) {
				query = query + " and c.slot_ac='" + invoiceGenerateVal.getSlot() + "'";
			}

			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				query = query + " and c.pol='" + invoiceGenerateVal.getPol().trim() + "'";
			}

			if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				//query = query + " and c.pod='" + invoiceGenerateVal.getPod().trim() + "'";
			}
			
			if ("C01027".equals(subSlot) 
					|| "C00913".equals(subSlot) 
					|| "C00925".equals(subSlot) 
					|| "C00186".equals(subSlot) 
					|| "C00306".equals(subSlot) 
					|| "C00286".equals(subSlot) 
					|| "C00312".equals(subSlot) 
					|| "C00952".equals(subSlot)
					|| "C01225".equals(subSlot)
					|| "C01349".equals(subSlot)
					|| "C02182".equals(subSlot)
					|| "C01565".equals(subSlot)
					|| "C02376".equals(subSlot)) {
				
				String payer = gettingSubSlotPayer(subSlot);
				
				int count=0;
				String tempPayer ="";
				 List<Map<String, Object>> drows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_Payer_COUNT, new Object[] {subSlot});
					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("count")));
					}
					
					if( count > 0){
						 List<Map<String, Object>> drow = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_subslot_payer, new Object[] {subSlot});
						 for (Map row : drow) {
							 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("payer"))))){
								 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(tempPayer))){
									 tempPayer =String.valueOf(row.get("payer"));
								 }else{
									 tempPayer +="','"+String.valueOf(row.get("payer"));
								 }
								// tempPayer =  String.valueOf(row.get("payer")).replaceAll(",", "','") ;
							 }
							
							} 
						 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(payer))){
							 payer= payer+tempPayer;
						 }else{
							 payer= tempPayer;
						 }
					}
				
				
				if ("C00286".equals(subSlot)){
					payer ="P02849";
				}else if ("C00186".equals(subSlot)){
					payer ="P02849";
				}else if ("C01027".equals(subSlot)){
					payer ="P02549";
				}
				else if ("C01349".equals(subSlot)){
				     payer ="P03514";
			    }
				
				if(payer == null){
					payer = "-";	
				}
				query = query + " and b.invoice_to in ('" +payer+ "')";
				
			}else if(!"".equals(invoiceToPayer) && invoiceToPayer != null){
			
				query = query + " and b.invoice_to='" +invoiceToPayer+ "'";
				
			}else{
				if(!quotPayer.equals("P00165")){
					query = query + " and b.invoice_to='" +quotPayer+ "'";
				}else{
					query = query + " and b.invoice_to !='P00165'";	
				}
				
			}

			query = query + " and a.BL_NO=c.BL_NO and f.quotation_no=a.quotation_no ";
			System.out.println("New Booking Query ==> "+ query);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return query;
	}
	
	private String getBillingTerms(String blNo) {
		String billingTerms = new String();
		try{
			
			List<Map<String, Object>> loadDetails;
			loadDetails = jdbcTemplate.queryForList("select  null_or_empty(d.billing_terms,'') as billingTerms  "
					+ " from booking_request_detail d,	booking_request_header h,proforma_invoice_request p where "
					+ " h.book_req_id = d.book_req_id  and d.book_dtl_id = p.book_dtl_id and p.status = 'P' and d.book_dtl_id = ? ",blNo.toUpperCase());
			
			for (Map<String, Object> row1 : loadDetails) {
				billingTerms = (String) row1.get("billingTerms");
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return billingTerms;
	}
	
	public String getPayerPaymentCenter(String payer) {
		String paymentCountry = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getPayerPaymentCenter, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}
	
	public String getPayerCurrency(String payer) {
		String currency = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getPayerCurrency, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						currency = String.valueOf(rowValues.get("payer_curr_code"));
					}
				}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return currency;
	}

	// ///////////////////getshowlist//////////////////////////////
	public ProformaInvoiceGenerateResultBean getShowList(ProformaInvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;
		String billingTerms = "";
        
		ProformaInvoiceGenerateResultBean invoiceGenerateRes = null;
		Boolean isTsJalAct = false;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
			
			String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
					//invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = ProformaInvoiceGenerateQuery.sampleBookingQuery;
			//String bboQuery=ProformaInvoiceGenerateQuery.samplequeryForBBO;
			String subSlot = gettingSubSlotName(blno);
			String invoiceToPayer = getInvoiceToPayer(blno);
			
			//invoiceToPayer,quotPayer
			
			String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
			
			System.out.println("queryforexecute => "+queryforexecute);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute, quotno, invoiceGenerateVal.getVoyageId(), blno);
			
			
			for (Map<String, Object> row : rows) {
				 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
				//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
				
				boolean chkShipment = true;
				
				/*if(((String) row.get("SHIPMENT"))!=null){
					if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
						chkShipment = true;
					}else{
						chkShipment = false;
					}
				}else{
					chkShipment = true;
				}*/
				int chkPyrAct = 0;				
				//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
				
				List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID").toString() });
				
				for (Map<String, Object> chkPyrActR : chkPyrActQ) {
					if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
						chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
					}					
				}

				billingTerms = getBillingTerms(row.get("bl_no").toString());
				
				if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
				else System.out.println("PAYER INACTIVE--===========");
				if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
					String blSector = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);

					boolean isIsoBased = false;
					isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class); 
					/////to check either POL or POd based ISO
					if(isIsoBased==false){
						isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
					}
					
//					if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//						isIsoBased = true;
//					}
					System.out.println("conditionvalidation");
					 Integer quotSubslotCheck=1;
					 //////////Subslot checking with quotation for dubai and singapore//////
					 if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028") ){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}else if (company.equalsIgnoreCase("C0003")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}
					 ///////
					 if(quotSubslotCheck==1){
				invoiceGenerateRes = new ProformaInvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}
				
				if (row.get("SHIPPER_ID") != null) {
				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}
				}else{
					invoiceGenerateRes.setSubmitPayer("-");
					invoiceGenerateRes.setSubmitShortPayer("-");
				}
				

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
				
				if (row.get("wo_no") != null) {
				invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
				}else{
				invoiceGenerateRes.setSubmitWoNo("");	
				}
				
				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());
				try{
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_QUOT_CONT_TYPE_billing, row.get("quotation_no").toString());

					for (Map<String, Object> row1 : rows1) {
						invoiceGenerateRes.setSubmitQuotContainerType(row1.get("container_type").toString());
						invoiceGenerateRes.setSubmitQuotContainerTypeBilling(row1.get("container_type_billing").toString());
						invoiceGenerateRes.setQuoteCurrency(row1.get("currency").toString());
						invoiceGenerateRes.setQuoteCurrencyExRate(row1.get("value").toString());
					}
				}catch(Exception e){
					e.printStackTrace();
				}

				String Pyr = invoiceGenerateRes.getSubmitPayer();
				String payCenter = getPayerPaymentCenter(Pyr);
				String payCurrency = getPayerCurrency(Pyr);
				
				if("C0007".equals(payCenter) && !payCurrency.equalsIgnoreCase("USD")){
					
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getExrateLanka);
					for (Map<String, Object> row2 : rows2) {
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}					
					
				}else{

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getExrate, invoiceGenerateRes.getSubmitPayer());
				for (Map<String, Object> row2 : rows2) {
                    String exRate = "";
					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
					
					if(row2.get("round")!= null){
						exRate = row2.get("round").toString();
					}
//anandh
					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
						//'CMA' - C00167
						//'CMACGMPKL' - P01695
						invoiceGenerateRes.setSubmitex_rate("4.00");
					}
					else {

						invoiceGenerateRes.setSubmitex_rate(exRate);

					}

				}
				}
				
				if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
					invoiceGenerateRes.setSubmitex_rate("1");	
				}
				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);

				int vesselskpcount = ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;

//				int	vesselskpcount=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}
				org.apache.commons.lang3.StringUtils stringUtils = new org.apache.commons.lang3.StringUtils();

				invoiceGenerateRes.setSubmitQuotRemarks(stringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(stringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(stringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(stringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
				
				invoiceGenerateRes.setCheckImco(jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_imco,new Object[]{blno},Boolean.class));
				
				List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc,t_s_jal_act from quotation where quotation_no = ? ", quotno);
				
				invoiceGenerateRes.setQuotPrmoc("");
				for (Map<String, Object> Prmoc : isPrmoc) {
					if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
						invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
					}else{
						invoiceGenerateRes.setQuotPrmoc("");
					}
					if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
						isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
						invoiceGenerateRes.setTsJalAct(isTsJalAct);
					}
					
				}
				
				if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
					invoiceGenerateRes.setStackType((String) row.get("stackType"));
				} else {
					invoiceGenerateRes.setStackType("");
				}
				

				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}
				
				System.out.println("Special------"+invoiceGenerateRes.getSpecial());

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}
				
				if (row.get("QUOT_VOYAGE") != null) {
					invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
				} else {
					invoiceGenerateRes.setQuotVoyage("");
				}
				
				if (row.get("TERMS_OF_SHIPMENT") != null) {
					invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
				} else {
					invoiceGenerateRes.setQuotShip("");
				}
				
				if (row.get("SHIPMENT") != null) {
					invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
				} else {
					invoiceGenerateRes.setBookShip("");
				}
				
				
				
				String payerEmail = getPayerEmail(Pyr);
				String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
				
				if(payerEmail != null && !payerEmail.trim().isEmpty()){
					invoiceGenerateRes.setPayerEmail("Y");	
				}else{
					invoiceGenerateRes.setPayerEmail("N");
				}
				
				if(!slotCount.trim().equals("N") && slotCount != null){
					invoiceGenerateRes.setSlotAvail("Y");	
				}else{
					invoiceGenerateRes.setSlotAvail("N");
				}
				

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
				
				//BBO Invoice Loading Check
//				if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//						){
//					int count=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//					if(count==0){
//						count= jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//						invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//					}
//
//				}
				invoiceGenerateRes.setBboLoading( "Y");
				//POT Change
				
				if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
					invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
				} else {
					invoiceGenerateRes.setFlsPod("");
				}
				
				if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
					invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
				} else {
					invoiceGenerateRes.setFlsPot("");
				}
				
				if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
					invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
				} else {
					invoiceGenerateRes.setQuotPot("");
				}

				
				invoiceGenerateRes.setBlSector(blSector);
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				if( (rows5==null || rows5.size()==0) && isIsoBased){
					rows5 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				}
					for (Map<String, Object> row3 : rows5) {

						if (row3.get("sector") != null) {
							invoiceGenerateRes.setSectorFlag(true);
						}
						if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
							invoiceGenerateRes.setService(row3.get("sector").toString());
							break;
						} else {
							invoiceGenerateRes.setService(null);
						}
					}
				if(rows5==null || rows5.size()==0){
					invoiceGenerateRes.setService(null);
				}

				billingTerms = getBillingTerms(invoiceGenerateRes.getSubmitBlno());
				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);

				//End


				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);

				/* Code added at 10.11.15 */
				
				String referCheck = "pass";
				
				if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
					
				referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}

				/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
				
				String blSectorCompany = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

				String oogCheck = "pass";
				String oogSurchargeCheck = "pass";
				String oogCheckLumpsum = "pass";
				String ricecargoCheck = "pass";
				String oogHalfHeight = "pass";
				String breakBulk = "pass";
				String lumpsum = "pass";
				String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
				Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
				
				if(blSectorCompany.equals("C0003")){
					
					 oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
							
					
				}else{
					if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

					 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
					
				}
				
				if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
					oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
				ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag());
				}
				
				if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
					oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
				}
					
				
				String oogThcCheck = "pass";
				String umqThcCheck = "pass";
				String umqIPACheck = "pass";
				String hmdThcCheck = "pass";
				String umqPhcCheck = "pass";
				String imcoThcCheck = "NoNeed";
				String mtContChargeCheck = "pass";
				String shangaiTHCCheck = "pass";
				String ningBoTHCCheck = "pass";
				String cntaoTHCCheck = "pass";
				String vietnamSPITCThcCheck = "pass";
				String mesaieedTHCCheck = "pass";
				String portsudanTHCCheck = "pass";
				String imco_OOGThcCheck = "pass";
				String imco_IGThcCheck = "pass";
				String flexiGeneral = "pass";
				String flexiAlkylBenzene = "pass";
				String flexiFurnaceOil = "pass";
				String flexiBitumen = "pass";
				String flexiBaseOil = "pass";
				String flexiWhiteSpirit = "pass";
				String tankSurchargeCheck = "pass";
				String entryexitSurchargeCheck = "pass";
				String emptyThcCheck = "pass";
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
					
				oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
				
				if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//					&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//					(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//					(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
					hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
					
					}
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
					
					imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
					
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT")){
					
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
					//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
					}
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
					umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
				}
				
//				if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//					
//					umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//					
//				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
					///////PHC check only for UMQ south ports//////////////
					if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
						umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
						
					}
				}

				////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
				if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3")) ){
					
					mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
			//// checked - SDPZU
							if( invoiceGenerateRes.getSubmitPol().matches("SDPZU")  || invoiceGenerateRes.getSubmitPod().matches("SDPZU")  ){
								//Command based on Sujatha mail "PLS CLEAR -- SAFEEN PEARL 22301 (BALT)"
								/* emptyThcCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_EMPTY_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased); */
							} 

			/////shangaiTHC Check///////////
							if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
									(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
									(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
								
								shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
								
								}
							
							//////////Ningbo(CNNGB) THC check/////////
							if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
									(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
									(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
								
								ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
								
								}
							
							//////////QINGDAO(CNTAO) THC check/////////
							if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
									(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
									(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
									
										cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
										
							}
							
							//////////MESAIEED THC check/////////
							if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
									(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
									(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
									
								mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
										
							}
							
							////////// Vietnam(VNITC) THC check/////////
							if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
									&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
											|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
											|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

								vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),
										AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

							}
							
							//////////PORT SUDAN THC check/////////
							if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
									(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
									(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
									
								portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
										
							}
							
					//////////IMCO+OOG special in FLS & rate check///////////
							if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
								imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
							}
							
							if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
								imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
							}
							
							if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL") ){
								flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
							}
							
							if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
								flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
							}
							
							if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
								flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
							}
							
							if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
								flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
							}
							
							if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
								flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
							}
							
							if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
								flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
							}

							//////////TANK SURCHARGE special in FLS & rate check///////////
							if(invoiceGenerateRes.getSpecial().equals("TANK SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("TANK SURCHARGE")){
								tankSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0077",isIsoBased);
							}

							//////////ENTRY EXIT SURCHARGE special in FLS & rate check///////////
							if(invoiceGenerateRes.getSpecial().equals("ENTRY AND EXIT SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("ENTRY AND EXIT SURCHARGE")){
								entryexitSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
										invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0085",isIsoBased);
							}
				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="GREEN";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
//					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
//					String remarks=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
//					if(remarks != null && remarks.toLowerCase().contains("bundle")){
//						 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,invoiceGenerateRes.getSubmitBlno());
//							if(count >0){
//							slotCheck="GREEN";
//							}else{
//								slotCheck="RED";
//							}
//						
//					}else{
					 //slotCheck = getSlotStatusView(loadingSummaryContainerBean);
//					slotCheck="GREEN";
//					}
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
					String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
//					String odoCheck = checkOdoRate(invoiceGenerateRes);
					String otfrCheck = "pass";
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
						//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					Boolean invgen = true;
					//anandh - 26-06-2017
					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(referCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}/* else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					}*/  if (!"pass".equals(oogCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(ricecargoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(oogHalfHeight) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}					
					 if (!"pass".equals(oogCheckLumpsum) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(oogThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqIPACheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(hmdThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqPhcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"GREEN".equals(slotCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"NoNeed".equals(imcoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
//					if (!"NoNeed".equals(odoCheck) && invgen) {
//						invoiceGenerateRes.setSubmitDisableMode("ODO");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//					}
					if( (!"pass".equals(oogSurchargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OTFR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ((!"NoNeed".equals(imco51Check)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO51");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
					/*
					 * if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen) {
					 * invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 */  if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(breakBulk)) {
						invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(lumpsum)) {
						invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(mtContChargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(emptyThcCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTTHCCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
						invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
						invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
						invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") || (invoiceGenerateRes.getStackType().equals("PRMOC") && !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA") ) ) && (!invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==true ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) && (!invoiceGenerateRes.getStackType().equals("PRMOC"))) )){
			        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate")  || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().equals(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } /*if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }*/ if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
					/*
					 * if(invgen && (
					 * ((invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (!invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") &&
					 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 * if(invgen && ( (
					 * (!invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") ||
					 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 */
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S")  && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE")  && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE")  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO")  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") && !invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") || invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
			            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			  //      }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
  
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
			        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3")) || 
			        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
			        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
			        	
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            } 
			        }  if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
				        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
				        	
				            if(invoiceGenerateRes.getSubmitWoNo()==null){
								/*
								 * invoiceGenerateRes.setSubmitDisableMode(
								 * "WONOALERT");
								 * invoiceGenerateRes.setCheckalt(true); invgen
								 * = false;
								 */
				            }
				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
								/*
								 * invoiceGenerateRes.setSubmitDisableMode(
								 * "WONOALERT");
								 * invoiceGenerateRes.setCheckalt(true); invgen
								 * = false;
								 */
				            } 
				        }
//			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   ) && 
//			        		( ( invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && invoiceGenerateRes.getSubmitPod().matches("KWSWK|KWSAA")) 
//			        			|| (  invoiceGenerateRes.getSubmitPol().matches("KWSWK|KWSAA") &&  invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))	 ) &&   
//			        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//			        	
//			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            }
//			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            } 
//			        } 
			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			            
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
			        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
			        		invoiceGenerateRes.setCheckalt(true);
			        		invgen = false;
			        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
			        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
			        	} else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
		                	////////to allow galex sectors/////////////////////////////////
		                } else {
			        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
			        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
			        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
			        				/////to allow direct quotation only for VNSGN|VNITC ports with certain shipment terms
			                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
			        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
			                    	invoiceGenerateRes.setCheckalt(true);
			                    	invgen = false;
			                    }
			        		}
			        	}
			        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
			            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
			                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
			                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
			                	////////to allow galex sectors/////////////////////////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
			                	   /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNSGN|VNITC ports with certain shipment terms
			                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
		        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
			                	/////to pick direct quotation for FPL subslot/////////////
			                } else {
			                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
			                    } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
					        		invoiceGenerateRes.setCheckalt(true);
					        		invgen = false;
			                    }
			                }
			            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
			                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") )) {
			                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
			                        invgen = false;
			                    }
			                } else {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
		                        invgen = false;
			                }

			            }
			        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
			        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
			                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
		                        invgen = false;
			                } else {
			                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
			                    } else {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
			                        invgen = false;
			                    }
			                }

			            }
			        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
			        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
		                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
		                    } else {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
		                        invgen = false;
		                    }
		                } else {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
	                        invgen = false;
		                }
			        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
		        		invoiceGenerateRes.setCheckalt(true);
		        		invgen = false;
			        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(ningBoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(cntaoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(portsudanTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(tankSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("TANKSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(entryexitSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("ENTRYEXITSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_IGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
						Boolean checkHmmWOGrpInv = false;
						if(isIsoBased){
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}else{
							List<Map<String, Object>> altrRows = jdbcTemplate
									.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HMM(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									ProformaInvoiceGenerationValue invGenVal= invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									ProformaInvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
									if(rsBean != null && rsBean.getCheckalt()==true){
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;	
										break;										
									}
								}
							}
						}
					}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HAP") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
						Boolean checkHapWOGrpInv = false;
						if(isIsoBased){
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("HAPGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}else{
							List<Map<String, Object>> altrRows = new ArrayList<>();
							if(invoiceGenerateRes.getBlSector().matches("SPM|STS")) {
								altrRows = jdbcTemplate
										.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
							}else {
								altrRows = jdbcTemplate
										.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));								
							}
							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									ProformaInvoiceGenerationValue invGenVal= invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									ProformaInvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
									if(rsBean != null && rsBean.getCheckalt()==true){
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;	
										break;										
									}
								}
							}
						}
					}
					if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
						Boolean checkHapWOGrpInv = false;
						if(isIsoBased){
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("GSLINECHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						} else {
							List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO(invoiceGenerateVal.getVoyageId(),
									invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitMlo(), invoiceGenerateRes.getSubmitWoNo()));

							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									ProformaInvoiceGenerationValue invGenVal = invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									ProformaInvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"), quotPayer);
									if (rsBean.getCheckalt() == true) {
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;
										break;
									}
								}
							}
						}
					}
					String blPolISO = jdbcTemplate.queryForObject(InvoiceGenerateQuery.get_port_iso,new Object[]{ invoiceGenerateRes.getSubmitPol() },String.class);
					if (invgen && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && (blPolISO.matches("AEJEA|INNSA|INMUN|SAJED")  ) ) {
						Boolean checkOneOffGrpInv = false;
						if(isIsoBased){
							checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
						}else{
							checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
						}
						if(checkOneOffGrpInv!=null && checkOneOffGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("ONEOFFGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}else {
							List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.ALTR_BL_NUMBER_ONEOFF(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno() ));
							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									ProformaInvoiceGenerationValue invGenVal= invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									ProformaInvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
									if(rsBean != null && rsBean.getCheckalt()==true){
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;	
										break;										
									}
								}
							}
						}
					} if (!"pass".equals(flexiWhiteSpirit) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBaseOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBitumen) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiFurnaceOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiGeneral) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if(invgen) {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}
			}
			}
			} 
				 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}

	private String checkIMCORateNew(ProformaInvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;

		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG20")){
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				//}
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG40")){
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				//}
				
				
				
			}
			
		   String sQuot="";
		   sQuot = invoiceGenVal.getSubmitQuotationNo().substring(0, 2);
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
						
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateSectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}	
						
						
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}
						
					}
					
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
						
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateSectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				}else{
					
					
					if (!sQuot.equalsIgnoreCase("QT")) {
						
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}
						
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	private ArrayList getDI20DI40(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";
				
				if (row.get("REMARKS") != null)
					remarks = row.get("REMARKS").toString();
				
				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
				
				vallist.add(row.get("DI20").toString());
				vallist.add(row.get("DI40").toString());
				vallist.add(row.get("mi20").toString());
				vallist.add(row.get("mi40").toString());
				vallist.add(row.get("FLEXI_20").toString());

				vallist.add(remarks);
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());

				vallist.add(row.get("FLEXI_40").toString());
				
				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());
				
				vallist.add(special);
				
				vallist.add(row.get("OOGI20").toString());
				vallist.add(row.get("OOGI40").toString());
				
				vallist.add(row.get("ODO20").toString());
				vallist.add(row.get("ODO40").toString());
				
				vallist.add(row.get("DI45").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	private int getoogslotlossqty(String blno) throws SQLException {
		ResultSet rs = null;
		int slotlossqty = 0;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.oogslotclassquery, blno);

			for (Map<String, Object> row : rows) {
				slotlossqty = Integer.parseInt(row.get("OOG_SLOT_LOSS").toString());

			}

		} catch (Exception e) {
		}

		return slotlossqty;
	}
	
	private String checkslotlossrate(ProformaInvoiceGenerateResultBean invoiceGenVal) throws SQLException {
		String flag = null;
		String msg = null;
		int oogslotlossqty = 0;
		try {
			oogslotlossqty = getoogslotlossqty(invoiceGenVal.getSubmitBlno());

			if (oogslotlossqty > 0) {

				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.slotlossqry, invoiceGenVal.getSubmitPol(),
						invoiceGenVal.getSubmitPod(), invoiceGenVal.getSubmitQuotationNo());
				if (rows.size() > 0) {
					for (Map<String, Object> row : rows) {
						if (Double.parseDouble(String.valueOf(row.get("slotloss"))) >= 0) {
							flag = "yes";
						} else {
							flag = "no";
						}
					}
				} else {
					flag = "no";
				}

			} else {
				msg = "NoNeed";
			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return msg;
	}
	private ProformaInvoiceGenerateResultBean getShowListWithPortChange(ProformaInvoiceGenerationValue invoiceGenerateVal, String quotno, String blno, boolean polFlag,boolean isIsoBased) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;

		ProformaInvoiceGenerateResultBean invoiceGenerateRes = null;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; // old
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; // old
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG; // old
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT; // old

			String company = invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = "";
			    
			if(polFlag){
				query = query + ProformaInvoiceGenerateQuery.getQuotDetailsPortChange;	
			}else{
				query = query + ProformaInvoiceGenerateQuery.getQuotDetailsPodChange;	
			}
			
			query = query 
					+ " where a.quotation_no= ? and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no= ? ";
			
			
			if (!"select".equals(invoiceGenerateVal.getMlo())) {
				query =
					query + " and c.mlo='" + invoiceGenerateVal.getMlo() + "'";

			}

			if (!"select".equals(invoiceGenerateVal.getSlot())) {
				query =
					query
						+ " and c.slot_ac='"
						+ invoiceGenerateVal.getSlot()
						+ "'";
			}

		 
			query =
				query
					+ " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no "
					+ "and c.bl_no not in(SELECT BL_NO FROM proforma_invoice_bl_dtl)";
			
			String queryforexecute = query;
			System.out.println("SHOWLIST ==> "+queryforexecute);
			//String queryforexecute = filteringQuery(invoiceGenerateVal, query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute, quotno, invoiceGenerateVal.getVoyageId(), blno);
			for (Map<String, Object> row : rows) {
				invoiceGenerateRes = new ProformaInvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("to_char(b.SAILING_DT,'dd/mm/yyyy')").toString());

				String Pyr = invoiceGenerateRes.getSubmitPayer();

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getex_ratenew, invoiceGenerateRes.getSubmitPayer(),
						invoiceGenerateRes.getSubmitSailingDate());
				for (Map<String, Object> row2 : rows2) {

					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());

					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					} else {

						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}

				}

				int	vesselskpcount=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1") && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}
				org.apache.commons.lang3.StringUtils stringUtils = new org.apache.commons.lang3.StringUtils();

				invoiceGenerateRes.setSubmitQuotRemarks(stringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(stringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(stringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(stringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));

				if (row.get("SPECIAL") != null) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));

				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(),"",false,isIsoBased);

				/* Code added at 10.11.15 */
				String referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF,"",false,isIsoBased);

				String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO,"",false,isIsoBased);

				String oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG,"",false,isIsoBased);

				
				String ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT,"",false );

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="GREEN";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					/*
					 * LoadingSummaryContainerBean loadingSummaryContainerBean =
					 * valuesToLoad(invoiceGenerateRes.getSubmitBlno()); String
					 * remarks=jdbcTemplate.queryForObject(
					 * ProformaInvoiceGenerateQuery.SELECT_REMARKS_LOADING,new
					 * Object[]{loadingSummaryContainerBean.getLoadingId()},
					 * String.class); if(remarks != null &&
					 * remarks.toLowerCase().contains("bundle")){ int
					 * count=jdbcTemplate.queryForInt(
					 * FinalLoadingSummaryQueryUtil.checkBillNoExist,
					 * invoiceGenerateRes.getSubmitBlno()); if(count >0){
					 * slotCheck="GREEN"; }else{ slotCheck="RED"; }
					 * 
					 * }else{ //slotCheck =
					 * getSlotStatusView(loadingSummaryContainerBean);
					 * slotCheck="GREEN"; }
					 */
					
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);

					String imcoThcCheck = "NoNeed";
					if (invoiceGenerateRes.getSubmitPol().matches("DOH|UMQ|ICT|IQS")
							|| invoiceGenerateRes.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
						imcoThcCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					}

					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg)) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(oogCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
					}else if (!"pass".equals(ricecargoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
					}
					 else if (!"GREEN".equals(slotCheck)) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoThcCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
					} else {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}
	

	private String CheckQtyRateRefer(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
			//String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

			int r20 = 0;
			int r40 = 0;
			
			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;
			
			int ri20 = 0;
			int ri40 = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_RF)) {
					r20 = Integer.parseInt(row.get("R20").toString());
					r40 = Integer.parseInt(row.get("R40").toString());
				
					ri20 = Integer.parseInt(row.get("RI20").toString());
					ri40 = Integer.parseInt(row.get("RI40").toString());
				}

				if (surcode.equals(SURCHARGE_CODE_OOG) || surcode.equals(SURCHARGE_CODE_OOG_THC)) {
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
					
					if(oogSL > 0){
					
					lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
						
					}
					
					
				}


				if (r20 > 0 || r40 > 0 || ri20 > 0 || ri40 > 0 || oog20 > 0 || oog40 > 0) {
					
					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;
							
							if(sectorFlag){
							
								rows1 =	jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
							quotno, pol, pod, surcode,blSector, quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
											quotno, pol, pod, surcode,blSector, quotno,surcode);
								}								
							}else{
								rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
										quotno, pol, pod, surcode,quotno,surcode);	
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
											quotno, pol, pod, surcode,quotno,surcode);
								}
							}

					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					if (mapObj.isEmpty()) {
						flag = blno;
					} else {

						if ((r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
								|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
								
								|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
							    || (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							   
							    || ((oog20 > 0 ||  oog40 > 0) && Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0)) {

							flag = blno;
						} else {
							flag = "pass";
						}
						
						
						if(surcode.equals(SURCHARGE_CODE_OOG_THC)) {
							
							if ((oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
						     || (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)) {

								flag = blno;
							} else {
								flag = "pass";
							}	
							
						}

					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	

	
	private float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount,boolean isIsoBased ) {
		float rate = 0;

		try {
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRateSector, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRateSector_Iso, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);				
				}
			}else{
				
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRate, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);	
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRate_Iso, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);				
				}
			}

			for (Map<String, Object> row : rows) {
				if(row.get("lumpsum") != null){
				rate = Float.parseFloat(row.get("lumpsum").toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}


	private String checkSlotssfAvail(String blno) {
		ResultSet rs = null;
		String flag = "GREEN";
		try {

			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.checkSlotssfAvail, blno);

			for (Map<String, Object> row : rows) {
				flag = row.get("SLOT_CODE").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private ArrayList getMloSlotcodeValue(String blno) {
		ArrayList mlocodeslotlist = new ArrayList();
		List<Map<String, Object>> rows;
		List<Map<String, Object>> rows1;
		String mloname = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ProformaInvoiceGenerateResultBean invoiceRes = new ProformaInvoiceGenerateResultBean();

		try {
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getmloname, blno);
			org.apache.commons.lang3.StringUtils stringUtils = new org.apache.commons.lang3.StringUtils();

			for (Map<String, Object> row : rows) {
				mlocodeslotlist.add(stringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));
			}
			rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows1) {

				mlocodeslotlist.add(stringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mlocodeslotlist;
	}

	private ProformaInvoiceGenerateResultBean getMloCodeShortName(String blno) {
		List<Map<String, Object>> rows;
		String mloname = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ProformaInvoiceGenerateResultBean invoiceRes = new ProformaInvoiceGenerateResultBean();
		try {

			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getmloname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setMlo(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortMlo(row.get("COMPANY_SHORT_NAME").toString());

			}
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setSetSlot(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortSlot(row.get("COMPANY_SHORT_NAME").toString());
			}

		} catch (Exception e) {
		}
		return invoiceRes;
	}

	private String CheckUMQTHCRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);	
					}
				}else{
					
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_Iso, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);	
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
																				

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

			/*if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0 ){//////checking for PHC SURCHARGE only for laden containers///////////
				 flag = "pass";
			}
			*/
			if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0 && (pol.matches("AEJE1|AEJE2|AEJE3") || pod.matches("AEJE1|AEJE2|AEJE3") )){//////checking for PHC SURCHARGE only for laden containers for JAL to UMQ and vv///////////
				 flag = "pass";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	/////////////// For IPA Surcharge even if the laden rate is zero, system
	/////////////// will allow to generate invoice -- based on the mail GQT43880
	/////////////// - NIL IPA FOR LADEN UNITS NOT RELFECTING (mail Sub) as per
	/////////////// Sujatha's request discussed with Gopi on 29-06-2024
	/////////////// ///////////////
	private String CheckMT_IPARateNew(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag, String surcode, boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";

		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());

				HashMap mapObj = new HashMap();

				List<Map<String, Object>> rows1 = null;

				if (sectorFlag) {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector, quotno,
							surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector,
								quotno, surcode);
					}
				} else {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {

					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0) || (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

				// if((surcode.equalsIgnoreCase("SC0074") && ((m20 > 0 &&
				// Double.valueOf((mapObj.get("M20").toString())).intValue() ==
				// 0)
				// || (m40 > 0 &&
				// Double.valueOf((mapObj.get("M40").toString())).intValue() ==
				// 0)
				// || (m45 > 0 &&
				// Double.valueOf((mapObj.get("M45").toString())).intValue()==
				// 0)))){
				// flag = blno;
				// }else {
				// flag = "pass";
				// }

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select lo.book_dtl_id BL_NO,lo.book_dtl_id as LOADING_ID,lo.MLO, lo.POL,trim(lo.POlseq::text) as PORT_SEQUENCE,lo.POD,lo.PODSEQ as POD_SEQ,"
				+ " lo.FPOD,lo.stack as STACK_type	,lo.slot as SLOT_CODE, lo.SUBSLOT from booking_request_detail lo where book_dtl_id = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));

				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
			}

		}
		return objLoadingSummaryBean;

	}

	private Float gettingSlotMessageINMAA(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT_INMAA, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT1_INMAA, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	private String CheckRaceCargo(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		
			 
			//code added - 09- 
			
			String sailing_date = "", voyage = "", chkloading = "";
			
			List<Map<String, Object>> rowsda = jdbcTemplate.queryForList("select h.voyage_no as voyage ,to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port "
					+ " where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ),'DD-MM-YYYY') as sailingDt, "
					+ " book_dtl_id as loadingId from booking_request_detail d, booking_request_header h where h.book_req_id = d.book_req_id and book_dtl_id = ?", blno);
			for (Map<String, Object> row : rowsda) {
				sailing_date = String.valueOf(row.get("sailingDt"));
				voyage = String.valueOf(row.get("voyage"));
				chkloading = String.valueOf(row.get("loadingId"));
			}
			String company = getcompcodebysector(voyage) ;
			
			SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");
			Date sdate = sdf.parse(sailing_date);
			Date date = sdf.parse("15-06-2017");
			
			Integer chkSailDate = 0;
			
			/*List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList("select count(*) as rowCnt from (select d.book_dtl_id, to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) "
					+ " from voyage_port where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ),'DD-MM-YYYY')::date as sailing_dt "
					+ " from booking_request_detail d, booking_request_header h where h.book_req_id = d.book_req_id and book_dtl_id = ? ) tt "
					+ " where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') ", chkloading);
			for (Map<String, Object> row : rowsCount) {
				chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
			}*/
			
			
			
			
			String special="";
		/*	List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					special = String.valueOf(row.get("SPECIAL"));
			 
				}

			 
					
				}*/
			int count=0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_VOYAGE_DATA, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					count = Integer.parseInt(String.valueOf(row.get("countdata")));
			 
				} 
					
				}
			float weight=gettingSlotMessage(blno);

//			if (!quotno.contains("QT") && (pol.equals("INMAA") || pol.equals("INKAT") || pol.equals("INVTZ") || pol.equals("INKRI")) &&
//					(pod.equals("OMSOH") || pod.equals("SAGT") || pod.equals("JCT") || pod.equals("CICT")
//							 || pod.equals("AEJE1") || pod.equals("AEJE2") || pod.equals("AEJE3")) && count>0 && weight>0)
//					
//				 {				
//					
//					
//					
//					HashMap mapObj = new HashMap();
//					List<Map<String, Object>> rows1 = null;
//							
//							if(sectorFlag){
//							
//								rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
//							quotno, pol, pod, surcode,blSector, quotno,surcode);
//								
//							}else{
//								rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
//										quotno, pol, pod, surcode,quotno,surcode);	
//							}
//
//					for (Map<String, Object> row2 : rows1) {
//
//						mapObj.put("D20", row2.get("D20").toString());
//						mapObj.put("D40", row2.get("D40").toString());
//
//					}
//
//					
//						if (mapObj.isEmpty()) {
//							flag = blno;
//						} else {
//							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
//	
//								flag = blno;
//							} else {
//								flag = "pass";
//							}		
//						}
//					
//				}
			 if(!quotno.contains("QT") && (( pod.equals("INMAA")) && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0) && chkSailDate>0){
					 //|| pol.equals("INMAA") 
				HashMap mapObj = new HashMap();
				List<Map<String, Object>> rows1 = null;
						if(sectorFlag){
							rows1 =	jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
						}else{
							rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
									quotno, pol, pod, surcode,quotno,surcode);	
						}
				for (Map<String, Object> row2 : rows1) {
					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
				}
				
				if (mapObj.isEmpty()) {
					flag = blno+ ".";
				} else {
					if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
						flag = blno+ ".";
					} else {
						//
						/*if(pod.equals("INMAA") && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0 && sdate.after(date)){
							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
								flag = blno + ".";
							}else{
								flag = "pass";
							}
						}else{
							flag = "pass";
						}*/
						
						flag = "pass";
					}		
				}
			}

		 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	

	private Float gettingSlotMessage(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT1, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}


	private String CheckOFQtyandRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF; // "SC0001";

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());
				

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
						if( (rows1==null || rows1.size()==0) && isIsoBased){
							rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
									quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
						}
				}else{
					
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OF,
					quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_Iso, quotno, pol, pod, SURCHARGE_CODE_OF,
								quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() <= 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() <= 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()<= 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() <= 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() <= 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() <= 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)							

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}


	
	private String checkOTFRRate(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR; 
		

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;


			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());


				HashMap mapObj = new HashMap();
				
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
					
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased ){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
								quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,quotno,SURCHARGE_CODE_OT_FR);
					}
				}else{
					
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OT_FR,
					quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased ){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_Iso, quotno, pol, pod, SURCHARGE_CODE_OT_FR,
								quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	

	
	private String checkIMCOTHCRateNew(ProformaInvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				
				
				
			}
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
					
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	
	private String CheckBreakBulk(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			int totCont = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerTEUS, blno);

			for (Map<String, Object> row : rows) {

				totCont = Integer.parseInt(row.get("no_of_teus").toString());

				if (totCont > 0) {

					lumpsumRate = gettingLumpsumRate(quotno, pol, pod, blSector, sectorFlag, totCont,isIsoBased);

				}

				if (totCont > 0 && lumpsumRate>0) {

					flag = "pass";
				} else {
					flag = blno;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	

	private String CheckFlexiRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int flexi_20 = 0;
			int flexi_40 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				flexi_20 = Integer.parseInt(row.get("FLEXI_20").toString());
				flexi_40 = Integer.parseInt(row.get("FLEXI_40").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);	
					}
				}else{
					
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_Iso, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);	
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ( (flexi_20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (flexi_40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	

	
	private String checkIMCOFlexiRateNew(ProformaInvoiceGenerateResultBean invoiceGenVal) {


		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}
			


			if (flexi20 > 0 && !"no".equals(flag)) {
				
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
				
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getflexiImco20Sector,
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
						invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI,invoiceGenVal.getBlSector());
				
				}else{
					
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getflexiImco20New,
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
							invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);		
					
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if (flexi40 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getflexiImco40Sector,
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
						invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI,invoiceGenVal.getBlSector());
				}else{
					
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getflexiImco40New,
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
							invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);	
					
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}


	private String CheckOOGSurchargeAvail(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_OOG_SRCH_LIST, quotno,pol,pod);
			if( (rows==null || rows.size()==0 )&& isIsoBased){
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_OOG_SRCH_LIST_Iso, quotno,pol,pod);
			}
			if(rows==null || rows.size()==0){
				flag = "fail";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	

	private String checkIMCO51RateNew(ProformaInvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;


		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}
			
			if (im20 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){

				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}
				}

			
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if (im40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 


			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	

	
	private String CheckMTRate(String quotno, String blno, String pol, String pod,String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				if ((m20 + m40 +m45) > 0 ) {
				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}
				}else{
					
					rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_Iso, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}
			}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	public String getPayerEmail(String payer) {
		String payerEmail = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GETPAYERMAILID, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						payerEmail = String.valueOf(rowValues.get("PAYER_FINANCE_EMAIL"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return payerEmail;
	}
	
	public String getSlotCount(String blno) {
		String slotCount = "N";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GETSLOTCOUNT, new Object[] { blno });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						slotCount = String.valueOf(rowValues.get("FLAG"));
						
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return slotCount;
	}

	private String checkHalfHeight(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;
			
					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;
							
							if(sectorFlag){
							
								rows1 =	jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
							quotno, pol, pod, surcode,blSector, quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 =	jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
											quotno, pol, pod, surcode,blSector, quotno,surcode);
								}
								
							}else{
								rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
										quotno, pol, pod, surcode,quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 =	jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_Iso, quotno, pol, pod, surcode,
											quotno, pol, pod, surcode,quotno,surcode);
								}
							}

					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					
						if (mapObj.isEmpty()) {
							flag = blno;
						} else {
							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
	
								flag = blno;
							} else {
								flag = "pass";
							}		
						}
					
			 

		 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}


	private String getOOGSlotValue(String blno) {
		String OOGSlotVal = null;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.oogslotclassquery, blno);
			for (Map<String, Object> row : rows) {
				OOGSlotVal = row.get("OOG_SLOT_LOSS").toString();
			}
		} catch (Exception e) {
		}

		return OOGSlotVal;
	}

	private String getsurcode() {

		String surcode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getsurcode);
			for (Map<String, Object> row : rows) {
				surcode = row.get("SUR_CODE").toString();
			}
		} catch (Exception e) {
		}
		return surcode;
	}
	

	private String CheckLumpsum(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			int r20 = 0;
			int r40 = 0;
			
			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;
			
			int ri20 = 0;
			int ri40 = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				
				
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
					
					if(oogSL > 0){
					
					lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
						
					}
					
					
				


				if (oog20 > 0 || oog40 > 0) {

					if (((oog20 > 0 || oog40 > 0) && lumpsumRate == 0) || (oog20 > 0 && oog40 > 0)) {

						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	@Override
	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getcompanycode_by_voyage, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("company_wise").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}	


	private ProformaInvoiceGenerateResultBean getBLQuoteCheck(ProformaInvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;
		String billingTerms = "";
        
		ProformaInvoiceGenerateResultBean invoiceGenerateRes = null;
		Boolean isTsJalAct = false;
		String flsSpecial = "";
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
			
			String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
					//invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = ProformaInvoiceGenerateQuery.sampleBookingQuery;
			//String bboQuery=ProformaInvoiceGenerateQuery.samplequeryForBBO;
			String subSlot = gettingSubSlotName(blno);
			String invoiceToPayer = getInvoiceToPayer(blno);
			
			//invoiceToPayer,quotPayer
			
			String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
			
			System.out.println("queryforexecute => "+queryforexecute);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute, quotno, invoiceGenerateVal.getVoyageId(), blno);
			
			for (Map<String, Object> row : rows) {
				 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
				//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
				
				boolean chkShipment = true;
				
				/*if(((String) row.get("SHIPMENT"))!=null){
					if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
						chkShipment = true;
					}else{
						chkShipment = false;
					}
				}else{
					chkShipment = true;
				}*/
				int chkPyrAct = 0;				
				//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
				
				List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID").toString() });
				
				for (Map<String, Object> chkPyrActR : chkPyrActQ) {
					if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
						chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
					}					
				}
				
				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					flsSpecial = (String) row.get("SPECIAL");
				} else {
					flsSpecial="";
				}
				
				billingTerms = getBillingTerms(row.get("bl_no").toString());
				
//				if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
//				else System.out.println("PAYER INACTIVE--===========");
//				if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
				if(  ( ( ( (quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) 
						|| ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != "")))
						|| !(quotno.contains("QT")) ) 
						|| ( quotno.contains("QT") && (flsSpecial.equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) && (((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) || !((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) )   ) )
							&& chkShipment && chkPyrAct>0    ){
					String blSector = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);

					boolean isIsoBased = false;
					isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
				/////to check either POL or POd based ISO
					if(isIsoBased==false){
						isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
					}
					
					///added code to allow vessel skipping with QT quote even pot doesnot match////// 
//					if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//						isIsoBased = true;
//					}
//					 System.out.println("conditionvalidation");
					 Integer quotSubslotCheck=1;
					 //////////Subslot checking with quotation for dubai and singapore//////
					 if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}else if (company.equalsIgnoreCase("C0003")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}
					 ///////
					 if(quotSubslotCheck==1){
				invoiceGenerateRes = new ProformaInvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}
				
				if (row.get("SHIPPER_ID") != null) {
				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}
				}else{
					invoiceGenerateRes.setSubmitPayer("-");
					invoiceGenerateRes.setSubmitShortPayer("-");
				}
				

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
				
				if (row.get("wo_no") != null) {
				invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
				}else{
				invoiceGenerateRes.setSubmitWoNo("");	
				}
				
				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());
				try{
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_QUOT_CONT_TYPE_billing, row.get("quotation_no").toString());

					for (Map<String, Object> row1 : rows1) {
						invoiceGenerateRes.setSubmitQuotContainerType(row1.get("container_type").toString());
						invoiceGenerateRes.setSubmitQuotContainerTypeBilling(row1.get("container_type_billing").toString());
						invoiceGenerateRes.setQuoteCurrency(row1.get("currency").toString());
						invoiceGenerateRes.setQuoteCurrencyExRate(row1.get("value").toString());
					}
//					invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_QUOT_CONT_TYPE,new Object[]{row.get("quotation_no").toString()},String.class));
//					invoiceGenerateRes.setSubmitQuotContainerTypeBilling(jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_QUOT_CONT_TYPE_BILLING,new Object[]{row.get("quotation_no").toString()},String.class));

//					isTsJalAct = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_TSJALACT,new Object[]{row.get("quotation_no").toString()},Boolean.class);
				}catch(Exception e){
					e.printStackTrace();
				}
				

				String Pyr = invoiceGenerateRes.getSubmitPayer();
				String payCenter = getPayerPaymentCenter(Pyr);
				String payCurrency = getPayerCurrency(Pyr);

				if("C0007".equals(payCenter) && !payCurrency.equalsIgnoreCase("USD")){
					
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
					for (Map<String, Object> row2 : rows2) {
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}					
					
				}else{

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getExrate,invoiceGenerateRes.getSubmitSailingDate(), invoiceGenerateRes.getSubmitPayer());
				for (Map<String, Object> row2 : rows2) {
                    String exRate = "";
					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
					
					if(row2.get("round")!= null){
						exRate = row2.get("round").toString();
					}
//anandh
					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
						//'CMA' - C00167
						//'CMACGMPKL' - P01695
						invoiceGenerateRes.setSubmitex_rate("4.00");
					}else if(Pyr.matches("P04085|P00694")){
						invoiceGenerateRes.setSubmitex_rate("3.674");
					}
					else {

						invoiceGenerateRes.setSubmitex_rate(exRate);

					}

				}
				}
				
				if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
					invoiceGenerateRes.setSubmitex_rate("1");	
				}
				
				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				
				int vesselskpcount = ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;
//				int	vesselskpcount=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(org.apache.commons.lang3.StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(org.apache.commons.lang3.StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(org.apache.commons.lang3.StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(org.apache.commons.lang3.StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
				
				invoiceGenerateRes.setCheckImco(jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_imco,new Object[]{blno},Boolean.class));
				
				List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc,t_s_jal_act from quotation where quotation_no = ? ", quotno);
				
				invoiceGenerateRes.setQuotPrmoc("");
				for (Map<String, Object> Prmoc : isPrmoc) {
					if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
						invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
//						isTsJalAct = (Prmoc.get("t_s_jal_act")!=null && ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					}else{
						invoiceGenerateRes.setQuotPrmoc("");
					}
					if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
						isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
						invoiceGenerateRes.setTsJalAct(isTsJalAct);
					}
				}
				
				if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
					invoiceGenerateRes.setStackType((String) row.get("stackType"));
				} else {
					invoiceGenerateRes.setStackType("");
				}
				
//				System.out.println("Special------"+invoiceGenerateRes.getSpecial());

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}
				
				if (row.get("QUOT_VOYAGE") != null) {
					invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
				} else {
					invoiceGenerateRes.setQuotVoyage("");
				}
				
				if (row.get("TERMS_OF_SHIPMENT") != null) {
					invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
				} else {
					invoiceGenerateRes.setQuotShip("");
				}
				
				if (row.get("SHIPMENT") != null) {
					invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
				} else {
					invoiceGenerateRes.setBookShip("");
				}
				
				
				
				String payerEmail = getPayerEmail(Pyr);
				String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
				
				if(payerEmail != null && !payerEmail.trim().isEmpty()){
					invoiceGenerateRes.setPayerEmail("Y");	
				}else{
					invoiceGenerateRes.setPayerEmail("N");
				}
				
				if(!slotCount.trim().equals("N") && slotCount != null){
					invoiceGenerateRes.setSlotAvail("Y");	
				}else{
					invoiceGenerateRes.setSlotAvail("N");
				}
				

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
				
				//BBO Invoice Loading Check
//				if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//						){
//					int count=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//					if(count==0){
//						count= jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//						invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//					}
//
//				}
				invoiceGenerateRes.setBboLoading( "Y");
				//POT Change
				
				if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
					invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
				} else {
					invoiceGenerateRes.setFlsPod("");
				}
				
				if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
					invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
				} else {
					invoiceGenerateRes.setFlsPot("");
				}
				
				if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
					invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
				} else {
					invoiceGenerateRes.setQuotPot("");
				}

				
				invoiceGenerateRes.setBlSector(blSector);
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				if( (rows5==null || rows5.size()==0) && isIsoBased){
					rows5 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				}
					for (Map<String, Object> row3 : rows5) {

						if (row3.get("sector") != null) {
							invoiceGenerateRes.setSectorFlag(true);
						}
						if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
							invoiceGenerateRes.setService(row3.get("sector").toString());
							break;
						} else {
							invoiceGenerateRes.setService(null);
						}
					}
				if(rows5==null || rows5.size()==0){
					invoiceGenerateRes.setService(null);
				}

//				billingTerms = getBillingTerms(invoiceGenerateRes.getSubmitBlno());
//				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				//End


				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////
				String blSectorCompany = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				if(!msg.equals("pass") && invoiceGenerateRes.getSpecial()!=null && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") || invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) 
						&& (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
					msg = "pass";
				}
				/* Code added at 10.11.15 */
				
				String referCheck = "pass";
				
				if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
					
				referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}

				/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
				

				String oogCheck = "pass";
				String oogSurchargeCheck = "pass";
				String oogCheckLumpsum = "pass";
				String ricecargoCheck = "pass";
				String oogHalfHeight = "pass";
				String breakBulk = "pass";
				String lumpsum = "pass";
				String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
				Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
				
				if(blSectorCompany.equals("C0003")){
					
					 oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
							
					
				}else{
					if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

					 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
					
				}
				
				if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
					oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
				ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag() );
				}
				
				if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
					oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
				}
					
				
				String oogThcCheck = "pass";
				String umqThcCheck = "pass";
				String umqIPACheck = "pass";
				String hmdThcCheck = "pass";
				String shangaiTHCCheck = "pass";
				String ningBoTHCCheck = "pass";
				String umqPhcCheck = "pass";
				String imcoThcCheck = "NoNeed";
				String mtContChargeCheck = "pass";
				String cntaoTHCCheck = "pass";
				String mesaieedTHCCheck = "pass";
				String vietnamSPITCThcCheck = "pass";
				String portsudanTHCCheck = "pass";
				String imco_OOGThcCheck = "pass";
				String imco_IGThcCheck = "pass";
				String flexiGeneral = "pass";
				String flexiAlkylBenzene = "pass";
				String flexiFurnaceOil = "pass";
				String flexiBitumen = "pass";
				String flexiBaseOil = "pass";
				String flexiWhiteSpirit = "pass";
				String tankSurchargeCheck = "pass";
				String entryexitSurchargeCheck = "pass";
				String emptyThcCheck = "pass";
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
					
				oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
				
				if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//					&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//					(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//					(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
					hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
					
					}
				
				/////shangai THC Check///////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
					
					}
				
				//////////Ningbo(CNNGB) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
					
					}
				
				//////////QINGDAO(CNTAO) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
							cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
							
				}
				
				//////////MESAIEED THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
							
				}
				
				////////// Vietnam(VNITC) THC check/////////
				if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
						&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
								|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
								|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

					vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
							invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

				}
				
				//////////PORT SUDAN THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
							
				}
						
				if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
					
					imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
					
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
					//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
					}
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
					umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
				}
				
//				if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//					
//					umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//					
//				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
					///////PHC check only for UMQ south ports//////////////
					if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
						umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
						
					}
				}

				////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
				if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) ){
					
					mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
				
			//// checked - SDPZU
				if( invoiceGenerateRes.getSubmitPol().matches("SDPZU")  || invoiceGenerateRes.getSubmitPod().matches("SDPZU")  ){
					//Command based on Sujatha mail "PLS CLEAR -- SAFEEN PEARL 22301 (BALT)"
					/* emptyThcCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_EMPTY_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased); */
				}
				//////////IMCO+OOG special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
					imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
					imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
				}
				//FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL")  || invoiceGenerateRes.getSubmitBillingTerms().equals("FLEXI GENERAL")){
					flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
					flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
					flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
					flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
					flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
					flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
				}

				//////////TANK SURCHARGE special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("TANK SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("TANK SURCHARGE")){
					tankSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0077",isIsoBased);
				}

				//////////ENTRY EXIT SURCHARGE special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("ENTRY AND EXIT SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("ENTRY AND EXIT SURCHARGE")){
					entryexitSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0085",isIsoBased);
				}

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="GREEN";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					/*
					 * LoadingSummaryContainerBean loadingSummaryContainerBean =
					 * valuesToLoad(invoiceGenerateRes.getSubmitBlno()); String
					 * remarks=jdbcTemplate.queryForObject(
					 * ProformaInvoiceGenerateQuery.SELECT_REMARKS_LOADING,new
					 * Object[]{loadingSummaryContainerBean.getLoadingId()},
					 * String.class); if(remarks != null &&
					 * remarks.toLowerCase().contains("bundle")){ int
					 * count=jdbcTemplate.queryForInt(
					 * FinalLoadingSummaryQueryUtil.checkBillNoExist,
					 * invoiceGenerateRes.getSubmitBlno()); if(count >0){
					 * slotCheck="GREEN"; }else{ slotCheck="RED"; }
					 * 
					 * }else{ slotCheck =
					 * getSlotStatusView(loadingSummaryContainerBean); }
					 */
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//					String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
//					String odoCheck = checkOdoRate(invoiceGenerateRes);
					String otfrCheck = "pass";
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
						//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					Boolean invgen = true;
					//anandh - 26-06-2017
					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(referCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}/* else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					}*/  if (!"pass".equals(oogCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(ricecargoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(oogHalfHeight) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}					
					 if (!"pass".equals(oogCheckLumpsum) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(oogThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqIPACheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(hmdThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqPhcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"GREEN".equals(slotCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"NoNeed".equals(imcoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
//					if (!"NoNeed".equals(odoCheck) && invgen) {
//						invoiceGenerateRes.setSubmitDisableMode("ODO");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//					}
					if( (!"pass".equals(oogSurchargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OTFR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ((!"NoNeed".equals(imco51Check)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO51");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} /*if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} */ if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(breakBulk)) {
						invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(lumpsum)) {
						invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(mtContChargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(emptyThcCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTTHCCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (!invoiceGenerateRes.getQuoteCurrency().equals("USD") && (invoiceGenerateRes.getQuoteCurrencyExRate()==null || invoiceGenerateRes.getQuoteCurrencyExRate().isEmpty()) ) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
						invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
						invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
						invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") ) ) && ((  !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA")&& !invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==false ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) ) )){
			        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().contains(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } /* if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }*/  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
					/*
					 * if(invgen && (
					 * ((invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (!invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") &&
					 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 * if(invgen && ( (
					 * (!invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") ||
					 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 */
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (!invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") && !invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") || invoiceGenerateRes.getTsJalAct()) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        
			        if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
			            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			  //      }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") ||  invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
   
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
			        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
			        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
			        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
			        	
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            } 
			        }  if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
				        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
				        	
				            if(invoiceGenerateRes.getSubmitWoNo()==null){
								/*
								 * invoiceGenerateRes.setSubmitDisableMode(
								 * "WONOALERT");
								 * invoiceGenerateRes.setCheckalt(true); invgen
								 * = false;
								 */
				            }
				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
								/*
								 * invoiceGenerateRes.setSubmitDisableMode(
								 * "WONOALERT");
								 * invoiceGenerateRes.setCheckalt(true); invgen
								 * = false;
								 */
				            } 
				        }
//			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   ) && 
//			        		( ( invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && invoiceGenerateRes.getSubmitPod().matches("KWSWK|KWSAA")) 
//			        			|| (  invoiceGenerateRes.getSubmitPol().matches("KWSWK|KWSAA") &&  invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))	 ) &&   
//			        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//			        	
//			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            }
//			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            } 
//			        } 
			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			            
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
							/*
							 * invoiceGenerateRes.setSubmitDisableMode(
							 * "WONOALERT");
							 * invoiceGenerateRes.setCheckalt(true); invgen =
							 * false;
							 */
			            }
			        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
			        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
			        		invoiceGenerateRes.setCheckalt(true);
			        		invgen = false;
			        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
			        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
			        	} else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
		                	////////to allow galex sectors/////////////////////////////////
		                } else {
			        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
			        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
			        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
			        				/////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
			        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
			        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
			                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
			        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for China to Germany and vice versa/////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
				                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
				                } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
			                    	invoiceGenerateRes.setCheckalt(true);
			                    	invgen = false;
			                    }
			        		}
			        	}
			        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
			            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
			                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
			                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
			                	////////to allow galex sectors/////////////////////////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
			                	   /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
		        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
		        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNSGN|VNITC ports with certain shipment terms
			                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
		        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
			                	/////to pick direct quotation for FPL subslot/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for China to Germany and vice versa/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
			                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
			                } else if((invoiceGenerateRes.getSpecial().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"))  
			                		&& invoiceGenerateRes.getSubmitQuotContainerType().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
			                	/////to pick direct quotation for T/S ON CUSTOMER ACCOUNT AND T/S CARGO special and quotation container type /////////////
			                } else {
			                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
			                    } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
					        		invoiceGenerateRes.setCheckalt(true);
					        		invgen = false;
			                    }
			                }
			            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
			                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") || invoiceGenerateRes.getQuotShip().equals("CY/TK") || invoiceGenerateRes.getQuotShip().equals("CY/CY") )) {
			                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
			                        invgen = false;
			                    }
			                } else {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
		                        invgen = false;
			                }

			            }
			        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
			        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
			                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
		                        invgen = false;
			                } else {
			                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
			                    } else {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
			                        invgen = false;
			                    }
			                }

			            }
			        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
			        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
		                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
		                    } else {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
		                        invgen = false;
		                    }
		                } else {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
	                        invgen = false;
		                }
			        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
		        		invoiceGenerateRes.setCheckalt(true);
		        		invgen = false;
			        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(ningBoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(cntaoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(portsudanTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(tankSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("TANKSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(entryexitSurchargeCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("ENTRYEXITSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_IGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
						Boolean checkHmmWOGrpInv = false;
						if(isIsoBased){
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}
					} if (!"pass".equals(flexiWhiteSpirit) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBaseOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBitumen) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiFurnaceOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiGeneral) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (invgen && OOGSlotLossVal<=0 && invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG") ) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTYPE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if(invgen) {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}
			}
			}
			} 
				 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}
	


	private String getSlotStatusView(LoadingSummaryContainerBean objLoadingSummaryBean) {
		boolean flag = false, isMultiStack = false;
		String woStackCount = "", recordCount = "";
		int count = 0, woCount = 0, countStack = 0;
		String stack = "", defaultFlag = "Red";
		List<Map<String, Object>> countValues = null;
		List<Map<String, Object>> stackcountValues = null;
		String query1 = "", query5 = "";
		try {

			recordCount = "select count(*) as count,l.pol,l.pod,l.fpod,l.mlo,l.port_sequence, "
					+ " l.slot_code from loading_summary l inner join loading_summary b on l.voyage_id = b.voyage_id "
					+ " and l.pol = b.pol and l.port_sequence = b.port_sequence and l.pod = b.pod ";

			if (!objLoadingSummaryBean.getFpod().equals("-")) {
				recordCount = recordCount + " and l.fpod = b.fpod ";
			} else {
				recordCount = recordCount + " and l.fpod is null ";
			}

			woStackCount = recordCount;

			if (!objLoadingSummaryBean.getStack().equals("-")) {
				recordCount = recordCount + " and l.STACK_TYPE = b.STACK_TYPE ";
			}else{
				recordCount = recordCount + " and (l.STACK_TYPE is null or l.STACK_TYPE ='') ";
			}

			recordCount = recordCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			woStackCount = woStackCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			countValues = jdbcTemplate.queryForList(recordCount);
			for (Map<String, Object> rowValue : countValues) {
				count = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}
			stackcountValues = jdbcTemplate.queryForList(woStackCount);
			for (Map<String, Object> rowValue : stackcountValues) {
				woCount = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}

			if (objLoadingSummaryBean.getStack() != null && 
					!objLoadingSummaryBean.getStack().equals("-")) {
				/*if (objLoadingSummaryBean.getStack().contains(",")) {
					isMultiStack = true;
					//stack = objLoadingSummaryBean.getStack().trim().replaceAll(",", "','").replaceAll("\\s", "");
				}*/
				stack = objLoadingSummaryBean.getStack().trim();

				/*String queryStack = "SELECT SUM(coalesce(B.D20,0)+ coalesce(B.D40,0)+ " + " coalesce(B.M20,0) + coalesce(B.M40,0)+ " + " coalesce(B.R20,0)+ coalesce(B.R40,0)+ "
						+ " coalesce(B.OOG20,0)+ coalesce(B.OOG40,0)+ " + " coalesce(B.RI20,0)+  coalesce(B.RI40,0)+ " + " coalesce(B.DI20,0)+ coalesce(B.DI40,0)) as TOT "
						+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN VW_SLOT_INV_FLS_COMPARE B "
						+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
						+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
						+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
						+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " + " and B.STACK_TYPE in ('" + stack
						+ "') where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
						+ "' )";

				countStack = jdbcTemplate.queryForInt(queryStack);*/
			}

			// if (isMultiStack) {
			/**
			 * If Multi Stack is True and Count Stack greater Than Zero!
			 */
			/*query1 = " SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40, " + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, "
					+ " B.S_RI20,B.S_RI40, " + " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, "
					+ " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, " + " sum(B.M20) as S_M20, sum(B.M40) as S_M40, "
					+ " sum(B.R20) as S_R20, sum(B.R40) as S_R40, " + " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, "
					+ " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, " + " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			*//**
			 * If Multi Stack is True and defaultFlag is Red
			 *//*

			query5 = " SELECT A.D20, A.D40, A.M20, A.M40, A.R20, A.R40,  A.OOG20, A.OOG40,  A.RI20, A.RI40, " + " A.DI20, A.DI40, "
					+ " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, " + " B.S_RI20,B.S_RI40, "
					+ " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, " + " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, "
					+ " sum(B.M20) as S_M20, sum(B.M40) as S_M40, " + " sum(B.R20) as S_R20, sum(B.R40) as S_R40, "
					+ " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, " + " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, "
					+ " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') and A.BL_NO = B.BL_NO "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			// }
			String query = "SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40," + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " coalesce(B.D20,0) as S_D20, coalesce(B.D40,0) as S_D40, " + " coalesce(B.M20,0) as S_M20, coalesce(B.M40,0) as S_M40, "
					+ " coalesce(B.R20,0) as S_R20, coalesce(B.R40,0) as S_R40, " + " coalesce(B.OOG20,0) as S_OOG20, coalesce(B.OOG40,0) as S_OOG40, "
					+ " coalesce(B.RI20,0) as S_RI20,  coalesce(B.RI40,0) as S_RI40, " + " coalesce(B.DI20,0) as S_DI20, coalesce(B.DI40,0) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) ";

			String query2 = query;
			query2 = query2 + " and A.BL_NO = B.BL_NO  where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
					+ objLoadingSummaryBean.getLoadingId() + "' )";

			if (stack != null && !stack.equals("") && !isMultiStack) {
				query = query + " and B.STACK_TYPE = '" + stack + "' ";
			}else{
				query = query + " and (B.STACK_TYPE is null or B.STACK_TYPE ='') ";	
			}

			if ((count > 1 && countStack == 0) || (stack != null && !stack.equals("") && countStack == 0 && woCount > 1)) {
				query = query + " and A.BL_NO = B.BL_NO ";
			}

			query = query + " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
					+ "' )";*/

			/*if (defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query2,objLoadingSummaryBean.getLoadingId());
			}

			if (isMultiStack && defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query5,objLoadingSummaryBean.getLoadingId());
			}*/

			if (!stack.isEmpty()) {
				defaultFlag = getSlotStatusFlag(stack,objLoadingSummaryBean.getLoadingId());
			} else {
				defaultFlag = getSlotStatusFlag("",objLoadingSummaryBean.getLoadingId());
			}

			if (defaultFlag.equalsIgnoreCase("Red")) {
				defaultFlag = "RED";
			} else {
				defaultFlag = "GREEN";
			}
			
			
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}

		return defaultFlag;
	}
	

	private String getSlotStatusFlag(String slot,String loadingId) {
		String defaultFlag = "Red";
		if(slot!=null && !slot.isEmpty()){
			slot = slot.replaceAll(",+\\s", ",");
		}
		int lri20 = 0;
		int lri40 = 0;
		int ld20 = 0;
		int ld40 = 0;
		int ldi20 = 0;
		int ldi40 = 0;
		int lmi20 = 0;
		int lmi40 = 0;
		int lr20 = 0;
		int lr40 = 0;
		int loog20 = 0;
		int loog40 = 0;
		int lm20 = 0;
		int lm40 = 0;
		
		int lim5120 = 0;
		int lim5140 = 0;
		int lflexi20 = 0;
		int lflexi40 = 0;

		int sri20 = 0;
		int sri40 = 0;
		int sd20 = 0;
		int sd40 = 0;
		int sdi20 = 0;
		int sdi40 = 0;
		int smi20 = 0;
		int smi40 = 0;
		int sr20 = 0;
		int sr40 = 0;
		int soog20 = 0;
		int soog40 = 0;
		int sm20 = 0;
		int sm40 = 0;
		
		int sim5120 = 0;
		int sim5140 = 0;
		int sflexi20 = 0;
		int sflexi40 = 0;

		int vri20 = 0;
		int vri40 = 0;
		int vd20 = 0;
		int vd40 = 0;
		int vdi20 = 0;
		int vdi40 = 0;
		int vmi20 = 0;
		int vmi40 = 0;
		int vr20 = 0;
		int vr40 = 0;
		int voog20 = 0;
		int voog40 = 0;
		int vm20 = 0;
		int vm40 = 0;
		
		int vim5120 = 0;
		int vim5140 = 0;
		int vflexi20 = 0;
		int vflexi40 = 0;
		
		
		String special="";
		String query="";
		List<Map<String, Object>> rows=new ArrayList<>();
		try {
			try{
				special=jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_SPECIAL,new Object[]{loadingId},String.class);
			}catch(EmptyResultDataAccessException e){
				
			}
			int blCount = jdbcTemplate.queryForInt(ProformaInvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
			if(!slot.isEmpty()){
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT,new Object[]{loadingId,slot});	
				}
			}else{
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_OUT_SLOT,new Object[]{loadingId});	
				}
			}
			
			if (rows.size() == 1) {
				boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from slot_msg_dtl "
						+ " where null_or_empty(status)=false and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
				if(isInvoicedSlotMsg==false){
				for (Map<String, Object> rowsToItearte : rows) {


					lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
					lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

					lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
					lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

					loog20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
					loog40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));
					
					ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
					ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));
					
					/*if(CommonUtil.returnEmptyForNull(special).equalsIgnoreCase("Nil Slot Loss")){
						ld20+=loog20;
						ld40+=loog40;
						loog20=0;
						loog40=0;
					}*/

					lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
					lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

					ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
					ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));
					
					lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
					lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));
					
					lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
					lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
					lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
					lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));
					

					sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
					sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

					sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
					sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

					sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
					sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

					soog20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
					soog40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

					sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
					sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

					sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
					sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));
					
					smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
					smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));					
					
					sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
					sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
					sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
					sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));
					

					vd20 = ld20 - sd20;
					vd40 = ld40 - sd40;
					vdi20 = ldi20 - sdi20;
					vdi40 = ldi40 - sdi40;
					
					vmi20 = lmi20 - smi20;
					vmi40 = lmi40 - smi40;
					
					vr20 = lr20 - sr20;
					vr40 = lr40 - sr40;
					voog20 = loog20 - soog20;
					voog40 = loog40 - soog40;
					vm20 = lm20 - sm20;
					vm40 = lm40 - sm40;
					vri20 = lri20 - sri20;
					vri40 = lri40 - sri40;
					
					vim5120 = lim5120 - sim5120;
					vim5140 = lim5140 - sim5140;
					vflexi20 = lflexi20 - sflexi20;
					vflexi40 = lflexi40 - sflexi40;
					

					if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || voog20 != 0 || voog40 != 0 || vm20 != 0
							|| vm40 != 0 || vri20 != 0 || vri40 != 0
							|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 ) {

						defaultFlag = "Red";

					} else {

						defaultFlag = "GREEN";
					}
				}
			}
			}
			if (rows.size() > 1) {
				defaultFlag = "Red";
			}

		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return defaultFlag;
	}

	
	@Override
	public List<ProformaBookingSummary> getPendingProformaReq(ProformaBookingSummary bookingSummary) {
		List<ProformaBookingSummary> lBookingSummary = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lBookingSummary = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.getPendingReport, new BeanPropertyRowMapper<>(ProformaBookingSummary.class), new Object[] { bookingSummary.getMlo() });
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lBookingSummary;
	}

}