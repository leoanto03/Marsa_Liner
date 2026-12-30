package com.feedertech.operations.loading.transcyfoassign;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadQueryUtil;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.operations.loading.transSummary.TransSummaryBean;
import com.feedertech.operations.loading.transSummary.TransSummaryQueryUtil;
import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingQueryUtil;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingResultBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDAO;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.stackusage.StackUsageQueryUtil;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingQueryUtil;

@Repository
public class TransCyfoAssignDAOImpl implements TransCyfoAssignDAO {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransCyfoAssignDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ServletContext servletContext;

	@Autowired
	BookingRequestDAO objBookingRequestDAO;

	
	

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	public String checkNullValue(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	private int checkNullInteger(String value) {

		int t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				t = 0;
			} else {
				t = Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	private double checkNullDouble(String value) {

		double t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				t = 0;
			} else {
				t = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}


	

	@Override
	public List<TransCyfoAssignBean> getTransSummary(TransCyfoAssignBean bean) throws Exception {
		List<TransCyfoAssignBean> list = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();			
			String port = bean.getPort();			 
			String shipementterms = bean.getShipmentterms();		
			String pod = bean.getPod();
		 
			
			String wherecond = "";
			
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
		
			if (!checkNullValue(pod).equals("")) {
				wherecond = wherecond + " AND (DISTINATION_PORT in ('" + pod + "') or pot2 in ('" + pod + "') ) ";
			}
			if (!checkNullValue(port).equals("")) {
				wherecond = wherecond + " AND POT1 ='" + port + "'";
			}
			
			if (!checkNullValue(shipementterms).isEmpty()) {
				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')  ";
			}

			List<Map<String, Object>> rowslo = new ArrayList<>();
			if(bean.getShipType().equals("cyfo")){
				rowslo = jdbcTemplate
						.queryForList(
								TransCyfoAssignQueryUtil.GET_TRANS_SUMMARY
										+ wherecond
										, new Object[] {});
			}else if(bean.getShipType().equals("cytk")){
				rowslo = jdbcTemplate
						.queryForList(
								TransCyfoAssignQueryUtil.GET_TRANS_SUMMARY_cytk
										+ wherecond
										, new Object[] {});
			}else if(bean.getShipType().equals("cycy")){
				rowslo = jdbcTemplate
						.queryForList(
								TransCyfoAssignQueryUtil.GET_TRANS_SUMMARY_cycy
										+ wherecond
										, new Object[] {});
			}

			System.out.println(TransCyfoAssignQueryUtil.GET_TRANS_SUMMARY + wherecond
					);

			for (Map row : rowslo) {
				TransCyfoAssignBean lbean = new TransCyfoAssignBean();
				lbean.setCountcontainer(checkNullValue(String.valueOf(row.get("countcontainer"))));
				lbean.setStackusage(checkNullValue(String.valueOf(row.get("STACK_USAGE"))));
				lbean.setLoadId(checkNullValue(String.valueOf(row.get("DIS_LOAD_ID"))));
				lbean.setSpecialrate(checkNullValue(String.valueOf(row.get("special"))));
				lbean.setShipmentterms(checkNullValue(String.valueOf(row.get("SHIPMENT_TERM"))));
				lbean.setCustomershortname(checkNullValue(String.valueOf(row.get("MLOSHORTNAME"))));
				lbean.setCustomer(checkNullValue(String.valueOf(row.get("MLO"))));
				lbean.setOriginport(checkNullValue(String.valueOf(row.get("ORIGIN_PORT"))));
				lbean.setPol(checkNullValue(String.valueOf(row.get("LOAD_PORT"))));
				lbean.setPot1(checkNullValue(String.valueOf(row.get("pot1"))));
				lbean.setPot2(checkNullValue(String.valueOf(row.get("pot2"))));
				lbean.setPot3(checkNullValue(String.valueOf(row.get("pot3"))));
				lbean.setPod(checkNullValue(String.valueOf(row.get("DISTINATION_PORT"))));
				lbean.setLinecode(checkNullValue(String.valueOf(row.get("LINE_CODE"))));
				lbean.setVessel(checkNullValue(String.valueOf(row.get("VESSEL_NAME"))));
				lbean.setVoyage(checkNullValue(String.valueOf(row.get("AGENT_VOYAGE_NUMBER"))));
				lbean.setLoadvessel(checkNullValue(String.valueOf(row.get("load_vessel"))));
				lbean.setLoadrotation(checkNullValue(String.valueOf(row.get("load_rotation"))));
				lbean.setRemarks("  EX.VOY  " + checkNullValue(String.valueOf(row.get("AGENT_VOYAGE_NUMBER"))) + " EX.POL " + checkNullValue(String.valueOf(row.get("ORIGIN_PORT")))+"  "+checkNullValue(String.valueOf(row.get("remarks"))) +" " +checkNullValue(String.valueOf(row.get("ITT_changes"))));
				lbean.setD20(checkNullInteger(String.valueOf(row.get("CD20"))));
				lbean.setD40(checkNullInteger(String.valueOf(row.get("CD40"))));
				lbean.setD45(checkNullInteger(String.valueOf(row.get("CD45"))));
				lbean.setM20(checkNullInteger(String.valueOf(row.get("CM20"))));
				lbean.setM40(checkNullInteger(String.valueOf(row.get("CM40"))));
				lbean.setM45(checkNullInteger(String.valueOf(row.get("CM45"))));
				lbean.setR20(checkNullInteger(String.valueOf(row.get("CR20"))));
				lbean.setR40(checkNullInteger(String.valueOf(row.get("CR40"))));
				lbean.setRi20(checkNullInteger(String.valueOf(row.get("CRI20"))));
				lbean.setRi40(checkNullInteger(String.valueOf(row.get("CRI40"))));
				lbean.setFlexi20(checkNullInteger(String.valueOf(row.get("CFLEXI_20"))));
				lbean.setFlexi40(checkNullInteger(String.valueOf(row.get("CFLEXI_40"))));
				lbean.setOog20(checkNullInteger(String.valueOf(row.get("COOG20"))));
				lbean.setOog40(checkNullInteger(String.valueOf(row.get("COOG40"))));

				lbean.setDi20(checkNullInteger(String.valueOf(row.get("CDI20"))));
				lbean.setDi40(checkNullInteger(String.valueOf(row.get("CDI40"))));

				lbean.setMi20(checkNullInteger(String.valueOf(row.get("CMI20"))));
				lbean.setMi40(checkNullInteger(String.valueOf(row.get("CMI40"))));

				lbean.setDh40(checkNullInteger(String.valueOf(row.get("CDH40"))));
				lbean.setRh40(checkNullInteger(String.valueOf(row.get("CRH40"))));
				lbean.setMh40(checkNullInteger(String.valueOf(row.get("CMH40"))));

				lbean.setImc5120(checkNullInteger(String.valueOf(row.get("CIMCO_20"))));
				lbean.setImc5140(checkNullInteger(String.valueOf(row.get("CIMCO_40"))));
				
				int totaltues=(lbean.getD20()+lbean.getM20()+lbean.getR20()+lbean.getRi20()+lbean.getOog20()+lbean.getImc5120()+lbean.getFlexi20())+
						2*(lbean.getD40()+lbean.getD45()+lbean.getM40()+lbean.getM45()+lbean.getR40()+lbean.getRi40()+lbean.getOog40()+lbean.getImc5140()+lbean.getFlexi20());

				lbean.setTotalteus(totaltues);

				lbean.setWeight((checkNullDouble(String.valueOf(row.get("WEIGHT")))/10)-(checkNullDouble(String.valueOf(row.get("total_weight")))/10));
				lbean.setBookingDtl("");
				lbean.setBookingexits(0);
				lbean.setTransDtlId("");
				lbean.setLoadApprove("N");

				lbean.setPayerid(checkNullValue(String.valueOf(row.get("payer_id"))));
				try{
					
					
					String payerId = jdbcTemplate.queryForObject(TransCyfoAssignQueryUtil.GET_PAYER_NAME, new Object[] {checkNullValue(String.valueOf(row.get("payer_id")))}, String.class);
					if(!checkData(payerId).isEmpty()){
						lbean.setPayerid(payerId);
					}
					}catch(Exception e){
						e.printStackTrace();
					}
				lbean.setSubslot(checkNullValue(String.valueOf(row.get("sub_slot"))).isEmpty()?"BA1000":checkNullValue(String.valueOf(row.get("sub_slot"))));
				lbean.setSubslotname(checkNullValue(String.valueOf(row.get("subslotname"))));
				lbean.setStack(checkNullValue(String.valueOf(row.get("line_code"))));
				lbean.setExp_arrive_date(checkNullValue(String.valueOf(row.get("exp_arrive_date"))));
				lbean.setRotation(checkNullValue(String.valueOf(row.get("rotation_number"))));
				lbean.setPayerList(objBookingRequestDAO.fetchpayer(checkNullValue(String.valueOf(row.get("MLOSHORTNAME")))));
					list.add(lbean);	
					
					
				
				
			}

			
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return list;
	}

	

	
	

	

	

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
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

	public String generateTranshipmentBookingNo() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID);
			bookingRequestNoValue = (String) bookingReq.get("transhipmentHeaderId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentHeaderId", sqle);
		}
		return bookingRequestNoValue;
	}

	private String generateTranshipmentDetailId() {
		String transhipmentDetailNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GETTRANSHIPMENTDETAILID);

			transhipmentDetailNoValue = (String) bookingReq.get("transhipmentDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentDetailId", sqle);
		}

		return transhipmentDetailNoValue;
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

	public String generateBookingDetailNo(String pol,String pod) {

		String bookingDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_BOOKING_DETAIL_ROWID,new Object[]{pol, pod});

			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingDetailId", sqle);
		}
		return bookingDetailNoValue;
	}
@Override
@Transactional 
	public synchronized TransSummaryResultBean assignCYfo(TransSummaryResultBean bean) {


		TransSummaryResultBean result = new TransSummaryResultBean();
		TransSummaryBean assignbean = bean.getTransbean();
		List<TransSummaryBean> lassignbean = bean.getTransSummaryBean();
		
		List<TransSummaryBean> resultbean = new ArrayList<>();
		
		StringBuffer sb = new StringBuffer();
		try {
			
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int i = 0;
			String vessel = assignbean.getVessel();
			String voyage = assignbean.getVoyage();
			String ipol = assignbean.getPol();
			String ipod = assignbean.getPod();
			String polseq = "0", podseq = "0";
			String pol = "", pod = "", rotationNo = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if(vessel.equals("ITT")){
				for (TransSummaryBean list : lassignbean) {
					String columnval="";
					String booking="";
					if(ipol.equals(list.getPot1())){
						columnval="POT1";
						booking="POT1";
					}else if(ipol.equals(list.getPod())){
						columnval="DISTINATION_PORT";
						booking="FPOD";
					}else if(ipol.equals(list.getPot2())){
						columnval="POT2";
						booking="POT1";
					}
				String 	remarks=booking+ ":"+ ipol+" changed to "+ipod;
					jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET ITT_changes ='"+remarks+"',"+columnval+"='"+ipod+"',MODIFIED_BY='" + userId
							+ "',MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + list.getLoadId() + "')");

				}
				
				result.setSuccess(true);
				result.setMessage("Assign voyage successfully");
			}
			else{
				
			if (checkData(assignbean.getPol()).indexOf("-") != -1) {
				String[] polarr = assignbean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}
			if (checkData(assignbean.getPod()).indexOf("-") != -1) {
				String[] podarr = assignbean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}
			List<Map<String, Object>> rotrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_VOYAGE_ROTATION, new Object[] { voyage, Integer.parseInt(polseq) });
			for (Map vrow : rotrows) {
				rotationNo = checkData(String.valueOf(vrow.get("ROTATION_NO")));
			}
		
		

			for (TransSummaryBean list : lassignbean) {
				TransSummaryBean listbean = list;
				
				
			    int containercount = jdbcTemplate.queryForObject("select count(*) from trans_discharge_load WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "') and (book_dtl_id is null or book_dtl_id ='')",  Integer.class);
			    if(containercount>0){ 
				String mlo = listbean.getCustomer();
				String mloshort = listbean.getCustomershortname();
				String bookingRequestNo = "";
				String sectorCode = "";
				String transType = "BOOKING";
				String mode = "A";
				if (!checkData(mlo).isEmpty() && !checkData(mloshort).isEmpty()) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { vessel, voyage });
					for (Map vrow : rows) {
						bookingRequestNo = checkData(String.valueOf(vrow.get("BOOK_REQ_ID")));
					}
					if (bookingRequestNo.isEmpty()) {
						bookingRequestNo = generateBookingRequestNo();
						jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_HEADER, new Object[] { bookingRequestNo, vessel, voyage, sectorCode,
								transType, mode, userId });

					}
					String special = listbean.getSpecialrate();
					if (listbean.getStackusage().equals("Y")) {
						special = "Stack Usage";
					}
					String shipment = "CY/FO";
					if(assignbean.getShipType().equals("cytk")){
						shipment = "CY/TK";
					}
					if(assignbean.getShipType().equalsIgnoreCase("CYCY")){
						shipment = "CY/CY";
					}
					int flag = 1;

					try{
						
						 
					String payerId = jdbcTemplate.queryForObject(TransCyfoAssignQueryUtil.GET_PAYER, new Object[] {listbean.getPayerid()}, String.class);
					if(!checkData(payerId).isEmpty()){
						listbean.setPayerid(payerId);
					}
					}catch(Exception e){
						e.printStackTrace();
					}

					String remarks = listbean.getRemarks();
					Timestamp timeStampDate = new Timestamp(new Date().getTime());
					String bookingDetailId = generateBookingDetailNo(pol,pod);
					listbean.setTotalteus((listbean.getM20()+listbean.getD20()+listbean.getR20()+listbean.getOog20()+listbean.getRi20()+listbean.getImc5120()+listbean.getOogsl())+
							2*(listbean.getM40()+listbean.getM45()+listbean.getD40()+listbean.getD45()+listbean.getR40()+listbean.getOog40()+listbean.getRi40()+listbean.getImc5140()));
					Object[] paramDtl = new Object[] { bookingDetailId, bookingRequestNo, listbean.getCustomer(), pol, pod, listbean.getPod(),
							"BA1000", listbean.getSubslot(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(),
							listbean.getD40(), listbean.getD45(), listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(),
							listbean.getRi20(), listbean.getRi40(), listbean.getMh40(), listbean.getDh40(), listbean.getRh40(), listbean.getDi20(),
							listbean.getDi40(),0, listbean.getMi20(), listbean.getMi40(),0,0,0,0, 0, 0, listbean.getTotalteus(), listbean.getWeight(), listbean.getOogsl(),
							remarks, 0, listbean.getImc5120(), listbean.getImc5140(), listbean.getStack(), null, listbean.getPayerid(), shipment, "P", flag,
							listbean.getCustomer(), userId, Integer.parseInt(polseq), Integer.parseInt(podseq), timeStampDate, special,null, listbean.getBillingTerms() };
					jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramDtl);
					
					if (listbean.getStackusage().equals("Y")) {
						String stackUsageId = jdbcTemplate.queryForObject(StackUsageQueryUtil.getBillIdAutoIncrement, new Object[] {}, String.class);

						jdbcTemplate.update(
								TransSummaryQueryUtil.GET_STACK_USAGE,
								new Object[] { stackUsageId, listbean.getCustomer(), listbean.getVoyage(), voyage, listbean.getD20(),
										listbean.getD40(), listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(),
										listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(),
										listbean.getRi40(), userId, (listbean.getDi20()+listbean.getMi20()),(listbean.getDi40()+listbean.getMi40()), listbean.getImc5120(), listbean.getImc5140(), 
										pol, pod, listbean.getPod(),listbean.getExp_arrive_date() });

						jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET stack_usage_id ='" + stackUsageId + "',MODIFIED_BY='" + userId
								+ "',MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')  and (book_dtl_id is null or book_dtl_id ='')");

					}

					String transbookreqid = generateTranshipmentBookingNo();
					String transDtlId = generateTranshipmentDetailId();
					String trasnbookdtlId = generateTransBookingDetailNo();
					int rowCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.checkAvailVoyageforT, new Object[] { vessel, voyage },
							Integer.class);
					String transhipmentSelect = "1";
					int flag23=6;
					if(!checkData(listbean.getPot3()).isEmpty()){
						transhipmentSelect = "2";
						flag23=0;
					}
					if (rowCount > 0) {
						transbookreqid = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getTRansReqId, new Object[] { vessel, voyage },
								String.class);
					} else {
						jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, new Object[] { transbookreqid,
								timeStampDate, vessel, voyage, sectorCode, "BA1000", "TRANSBOOKING", transhipmentSelect, "A", userId });
					}
					
					jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, new Object[] { trasnbookdtlId, transDtlId,
							transbookreqid, listbean.getCustomer(), pol, Integer.parseInt(polseq), pod, listbean.getPot3(), null, null, listbean.getPod(), listbean.getM20(),
							listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(), listbean.getD45(), listbean.getR20(),
							listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), listbean.getMh40(),
							listbean.getDh40(), listbean.getRh40(), listbean.getDi20(), listbean.getDi40(), 0,listbean.getMi20(), listbean.getMi40(),
							0,0,0,0,0, 0, listbean.getTotalteus(), listbean.getWeight(), listbean.getOogsl(), remarks, 0, listbean.getImc5120(), listbean.getImc5140(),
							listbean.getStack(), null, listbean.getPayerid(), shipment, "P", listbean.getCustomer(), "1", "1", "I", Integer.parseInt(podseq), "nosplit", userId,
							1, 0, flag23, 6, 6, "BA1000", bookingDetailId, special,listbean.getBillingTerms(), transhipmentSelect, null, listbean.getSubslot(),
							null });

					if (i != 0) {
						sb.append("',");
					}
					sb.append(list.getLoadId());

					i++;
					int	countdata =0;
					
				String str=	TransSummaryQueryUtil.GET_TRANS_SUMMARY
					+ " and dis_load_id in ('" + listbean.getLoadId() + "') and shipment_term='"+shipment.replace("/", "")+"' GROUP BY STACK_USAGE,SHIPMENT_TERM, MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,"
					+ " LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,TRANS_DISCHARGE_LOAD.load_vessel,TRANS_DISCHARGE_LOAD.load_rotation,payer_id,sub_slot,exp_arrive_date,stackusg_type "//
					+ "       " + "      ) a";
				
				String data=TransCyfoAssignQueryUtil.CHECK_BOOKING_COUNT +str+") CY"+TransCyfoAssignQueryUtil.CHECK_BOOKING_COUNT2;
				System.out.println(data +bookingDetailId);
					countdata = jdbcTemplate.queryForObject(data , new Object[] {bookingDetailId},
							Integer.class);
				
					
				if(countdata>0){
					String agencycode="19447";
					if(checkData(listbean.getStack()).equals("TASS")){
						agencycode="T0093";
					}
					if(checkData(listbean.getStack()).equals("MARSALINER")){
						agencycode="46202";
					}
					if(checkData(listbean.getStack()).equals("KCA")){
						agencycode="V0002";
					}
					if(checkData(listbean.getStack()).equals("TGX") && ("KWSWK".equals(listbean.getPol()) || "SADMM".equals(listbean.getPol()) 
						|| "BHBAH".equals(listbean.getPol()) || "ADANI".equals(listbean.getPol()) || "IMICT".equals(listbean.getPol()) || "IJNPT".equals(listbean.getPol()) 
						|| "GTI".equals(listbean.getPol()) || "NSIGT".equals(listbean.getPol()) || "NSICT".equals(listbean.getPol()) || "BMCT".equals(listbean.getPol()) 
						|| "ICT".equals(listbean.getPol()) || "UQR".equals(listbean.getPol()) || "BMT".equals(listbean.getPol()) || "IQBGT".equals(listbean.getPol()) 
						|| "IQSJ".equals(listbean.getPol()) || "INHZA".equals(listbean.getPol()))){
						agencycode="V0002";
					}
					jdbcTemplate.update(TransDischargeLoadQueryUtil.UPDATE_SUMMARY + ",line_code=?,voyage_agent_code=? WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')  and (book_dtl_id is null or book_dtl_id ='')",
							new Object[] { voyage, vessel, rotationNo, userId, bookingDetailId, polseq,listbean.getStack(),agencycode });
					
					List<Map<String, Object>> rowdb = getMailTransSummary("T.DIS_LOAD_ID", "'" + list.getLoadId() + "'");
					String loaddat = TransModuleMailFormat.generateTransSummaryForMail(assignbean, rowdb);
					
					String cust = list.getCustomer() + "','" + list.getPod();
					String emailId = getAgentEmailId(cust);
					
					  String bookingAgentEmail = getBookingAgentEmailId("T.DIS_LOAD_ID",list.getLoadId());
					  
					  if(!bookingAgentEmail.equals("")){
						  emailId = emailId +","+ bookingAgentEmail; 
					  }
					  if("CICT".equals(listbean.getPol()) || "JCT".equals(listbean.getPol()) || "SAGT".equals(listbean.getPol()) 
							  || "CICT".equals(listbean.getPod()) || "JCT".equals(listbean.getPod()) || "SAGT".equals(listbean.getPod())){
						  emailId = emailId +",oshadie@gfslanka.com"; 
					  }
					  
					TransModuleMailFormat.sendMail(emailId, loaddat);
					
				}else{					
					listbean.setBookingDtl(bookingDetailId);					
					resultbean.add(listbean);
					
				}
					
					
					
					
					
				}
			}else{
				result.setTransSummaryBean(resultbean);
				result.setCode(sb.toString());
				result.setSuccess(false);
				result.setMessage("Booking already assigned");
				return result;
			}
			}
			result.setTransSummaryBean(resultbean);
			result.setCode(sb.toString());
			result.setSuccess(true);
			result.setMessage("Assign voyage successfully");
			}
		} catch (Exception e) {
			result.setSuccess(false);
			result.setMessage("Unable to assign voyage" + e.getMessage());
			e.printStackTrace();
		}
		return result;



	
	}


public String getBookingAgentEmailId(String columnname,String transId) {
	
	String emails = "";
	
	try {
		
    List<Map<String, Object>> erows = jdbcTemplate.queryForList(TransSummaryQueryUtil.get_booking_agent_mail+ " and "+columnname+" IN ('" + transId + "') ", new Object[] {});
	  for (Map row : erows) {
		  emails = checkData(String.valueOf(row.get("email")));
	  }
	
	  
	} catch (Exception e) {
		e.printStackTrace();
	}
	return emails;
}

	
	@Override
	public TransLoadingResultBean getvessel(@RequestParam("pol") String pol, @RequestParam("pod") String pod) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> vesselList = new ArrayList<>();

		try {
			vesselList = jdbcTemplate.query(TransLoadingQueryUtil.GET_VESSEL + " and pol in ('" + pol + "') order by vessel_id",
					new BeanPropertyRowMapper<>(TransLoadingBean.class), new Object[] { pod });

		 
				TransLoadingBean bean = new TransLoadingBean();
				bean.setId("ITT");
				bean.setText("ITT");
				vesselList.add(bean);
			

			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	
	public String getAgentEmailId(String findemail) {
		String emails = "appsupport@marsaocean.com";
		try {
			String custemail = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_CUST_EMAIL + "('" + findemail + "') ",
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
	public List<Map<String, Object>> getMailTransSummary(String columnname, String bookingdetail) {
		List<TransSummaryBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String wherecond = " AND " + columnname + " in (" + bookingdetail + ")";

			System.out.println(TransSummaryQueryUtil.GET_MAIL_DATA);
			rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_MAIL_DATA + wherecond +" order by tb.book_dtl_id desc ", new Object[] {});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	@Override
	public TransLoadingResultBean getPolSeq(String voyageId, String pol) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> polSeqList = new ArrayList<>();
		try {
			if (checkData(voyageId).equals("ITT")) {

				String a[]=pol.split(",");
				
				for(int i=0;i<a.length;i++){
					TransLoadingBean bean = new TransLoadingBean();
					bean.setId(a[i]);
					bean.setText(a[i]);
					polSeqList.add(bean);
				}
						
				

			} else {
				polSeqList = jdbcTemplate.query(TransCyfoAssignQueryUtil.GET_POLSEQ + " and from_port_id in ('" + pol + "')",
						new BeanPropertyRowMapper<>(TransLoadingBean.class), new Object[] { voyageId });
			}

			resultBean.setPolSeqList(polSeqList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public TransLoadingResultBean getPodSeq(String voyageId, String pod) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> podSeqList = new ArrayList<>();
		try {

			if (checkData(voyageId).equals("ITT")) {
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_PORT_SAME_ISO ,
						new Object[] {pod,pod});

				for (Map row : rows) {
					TransLoadingBean podbean = new TransLoadingBean();
					podbean.setId(checkData(String.valueOf(row.get("port_code"))));
					podbean.setText(checkData(String.valueOf(row.get("port_code"))));
					podSeqList.add(podbean);			
					
				}
				
				
			} else {			
				
				
				podSeqList = jdbcTemplate.query(TransCyfoAssignQueryUtil.GET_PODSEQ + " and from_port_id in ('" + pod + "')",
						new BeanPropertyRowMapper<>(TransLoadingBean.class), new Object[] { voyageId });
			}

			resultBean.setPodSeqList(podSeqList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public List<TransLoadingBean> getSlotMsgData(TransSummaryResultBean data) {
		List<TransLoadingBean> list = new ArrayList<>();
		try {
			
			
			List<TransSummaryBean> lassignbean = data.getTransSummaryBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
			for (TransSummaryBean lbean:lassignbean) {

				System.out.println(TransCyfoAssignQueryUtil.GET_BOOKING_DETAIL + "'"+lbean.getLoadId()+"'");
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCyfoAssignQueryUtil.GET_BOOKING_DETAIL, new Object[] { lbean.getBookingDtl() });
					for (Map<String, Object> drow : rows) {
						TransLoadingBean bean = new TransLoadingBean();
						bean.setVesselId(checkData(String.valueOf(drow.get("vesselId")).trim()));
						bean.setVoyageNo(checkData(String.valueOf(drow.get("voyageid")).trim()));
						bean.setMlo(checkData(String.valueOf(drow.get("MLO")).trim()));
						bean.setMloshort(checkData(String.valueOf(drow.get("mloshort")).trim()));
						bean.setPol(checkData(String.valueOf(drow.get("LPOL")).trim()));
						bean.setPod(checkData(String.valueOf(drow.get("LPOD")).trim()));
						bean.setFpod(checkData(String.valueOf(drow.get("LFPOD")).trim()));
						bean.setPo1seq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("POLSEQ")).trim())));
						bean.setM20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M20")))));
						bean.setM40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M40")))));
						bean.setM45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M45")))));
						bean.setD20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D20")))));
						bean.setD40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D40")))));
						bean.setD45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D45")))));
						bean.setR20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R20")))));
						bean.setR40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R40")))));
						bean.setOog20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog20")))));
						bean.setOog40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog40")))));
						bean.setRi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri20")))));
						bean.setRi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri40")))));
						bean.setMh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mh40")))));
						bean.setDh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Dh40")))));
						bean.setRh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Rh40")))));
						bean.setDi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di20")))));
						bean.setDi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di40")))));
						bean.setMi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi20")))));
						bean.setMi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi40")))));
						bean.setTotalTues(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("total_teus")))));
						bean.setStack(checkData(String.valueOf(drow.get("STACK")).trim()));
						bean.setSlot(checkData(String.valueOf(drow.get("SLOT")).trim()));						
						bean.setTeus20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("tues20")).trim())));
						bean.setTeus40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("teus40")).trim())));
						bean.setSubslot(checkData(String.valueOf(drow.get("subslot")).trim()));
						bean.setBookingDetailId(lbean.getBookingDtl());
						bean.setTotalcontainers(bean.getTeus20() + bean.getTeus40());
						List<TransLoadingBean> slot = new ArrayList<>();
						List<Map<String, Object>> srows = jdbcTemplate.queryForList(
								TransCyfoAssignQueryUtil.GET_CONTAINER_DETAILS +"('"+lbean.getLoadId()+"')",
								new Object[] {});
						System.out.println(TransCyfoAssignQueryUtil.GET_CONTAINER_DETAILS + "'"+lbean.getLoadId()+"'");

						for (Map<String, Object> sdrow : srows) {
							TransLoadingBean sbean = new TransLoadingBean();
							sbean.setId(checkData(String.valueOf(sdrow.get("dis_load_id"))));
							sbean.setContainerNo(checkData(String.valueOf(sdrow.get("CONTAINER_NO")))+""+checkData(String.valueOf(sdrow.get("check_digit"))));
							sbean.setSize(checkData(String.valueOf(sdrow.get("size_type"))));
							sbean.setPol(checkData(String.valueOf(bean.getPol())));
							sbean.setPod(checkData(String.valueOf(bean.getPod())));
							sbean.setStack("VERESK");
							sbean.setMloshort(checkData(String.valueOf(bean.getMloshort())));

							slot.add(sbean);
						}
						if (slot.size() > 0) {
							bean.setSlotList(slot);

							list.add(bean);
						}

					}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public String checkIntegerData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "0" : value;
		} catch (Exception e) {

			return "0";
		}

		return value;
	}
	
	@Override
	public boolean insertSlotMsg(List<TransLoadingBean> list) {
		boolean result = false;
		String slotmesshdr = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String rotationNo="";
			for (TransLoadingBean bean : list) {
				
				List<Map<String, Object>> rotrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_VOYAGE_ROTATION, new Object[] { bean.getVoyageNo(), bean.getPo1seq()  });
				for (Map vrow : rotrows) {
					rotationNo = checkData(String.valueOf(vrow.get("ROTATION_NO")));
				}			
				int i=0;
			String data="";
				for (TransLoadingBean sbean : bean.getSlotList()) {
					if (sbean.isSelect()) {
						if(i>0){
							data=data+",";
						}
						data=data+"'"+sbean.getId()+"'";
						jdbcTemplate.update(TransDischargeLoadQueryUtil.UPDATE_SUMMARY + " WHERE DIS_LOAD_ID IN ('" + sbean.getId() + "') ",
								new Object[] { bean.getVoyageNo(), bean.getVesselId(), rotationNo, userId, bean.getBookingDetailId(), bean.getPo1seq() });
						i++;
						
					}
				}
				
				List<Map<String, Object>> rowdb = getMailTransSummary("T.DIS_LOAD_ID",  data );
				String loaddat = TransModuleMailFormat.generateTransSummaryForMail(rowdb);
				
				String cust = bean.getMlo() + "','" + bean.getPol();
				String emailId = getAgentEmailId(cust);
				
				  String bookingAgentEmail = getBookingAgentEmailId("T.DIS_LOAD_ID",data);
				  
				  if(!bookingAgentEmail.equals("")){
					  emailId = emailId +","+ bookingAgentEmail; 
				  }

				  if("CICT".equals(bean.getPol()) || "JCT".equals(bean.getPol()) || "SAGT".equals(bean.getPol()) 
						  || "CICT".equals(bean.getPod()) || "JCT".equals(bean.getPod()) || "SAGT".equals(bean.getPod())){
					  emailId = emailId +",oshadie@gfslanka.com"; 
				  }
				  
				TransModuleMailFormat.sendMail(emailId, loaddat);
			}
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

}
