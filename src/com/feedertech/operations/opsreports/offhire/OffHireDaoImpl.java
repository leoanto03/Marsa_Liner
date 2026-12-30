package com.feedertech.operations.opsreports.offhire;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.opsreports.onhire.OnHireBean;
import com.google.common.base.Optional;

@Repository
public class OffHireDaoImpl implements OffHireDao {

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	@Autowired
	JdbcTemplate jdbcTemplate;
	//private final static Logger LOGGER = LoggerFactory.getLogger(OffHireDaoImpl.class);

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {

		List<SelectivityBean> vessList = jdbcTemplate.query(LoadingSummaryQueryUtil.sGetVesselList, new BeanPropertyRowMapper<>(SelectivityBean.class));
		return vessList;
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception {
		Object[] params = new Object[] { vesselCode };
		List<SelectivityBean> voyageList = jdbcTemplate.query(OffHireQueryUtil.GET_VOYAGE_LIST, params, new BeanPropertyRowMapper<>(SelectivityBean.class));
		return voyageList;
	}

	@Override
	public List<SelectivityBean> getStreamFromPort(String voyageCode) throws Exception {
		Object[] params = new Object[] { voyageCode };

		List<SelectivityBean> streamFromPortList = jdbcTemplate.query(OffHireQueryUtil.GET_STREAM_FROM_PORT, params, new BeanPropertyRowMapper<>(SelectivityBean.class));

		return streamFromPortList;
	}

	@Override
	public List<SelectivityBean> getStreamToPort(String voyageCode) throws Exception {
		Object[] params = new Object[] { voyageCode };
		List<SelectivityBean> streamToPortList = jdbcTemplate.query(OffHireQueryUtil.GET_STREAM_TO_PORT, params, new BeanPropertyRowMapper<>(SelectivityBean.class));

		return streamToPortList;
	}

	@Override
	public OffHireBean editOffHire(String offHireId) throws Exception {
		Object[] params = new Object[] { offHireId };
		OffHireBean offHireBean = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_OFF_HIRE_DETAIL, params, new BeanPropertyRowMapper<>(OffHireBean.class));
		offHireBean.setFiles(fetchFileName(offHireId));
		return offHireBean;
	}

	@Override
	public boolean deleteOffHire(String hireId) throws Exception {
		boolean isSuccess = false;
		OffHireBean objBean = editOffHire(hireId);
		int value = 0;
		value = jdbcTemplate.update(OffHireQueryUtil.DELETE_OFF_HIRE_DETAIL, hireId);
		if (value == 1) {
			isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objBean, hireId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objBean, userLog, null);
		
		}
		return isSuccess;

	}
	@Override
	public OffHireResultBean saveOffHire(OffHireBean offHireBean) throws Exception {
		OffHireResultBean bean = new OffHireResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("userId" +userId);
		boolean isSuccess = false;
		int value = 0;
		try {
/*			"insert into OFF_HIRE (OFF_HIRE_SL,VOYAGE_ID,PORT_ID,PORT_SEQ,FROM_PORT,"
					+ "FROM_PORT_SEQ,TO_PORT,OFF_HIRE_FROM,OFF_HIRE_TO,REASONS_FOR_OFF_HIRE,TOTAL_OFF_HIRE,FROM_FO,FROM_DO,"
					+ "TO_FO,TO_DO,COMPANY_WISE,"
					+ "RECD_FO,RECD_DO,from_fo_rate, from_do_rate,TO_FO_rate,TO_DO_rate ,RECD_FO_rate ,RECD_DO_rate ,"
					+ "ROB_DLLSOB_FO,ROB_DLLSOB_G0,DLOSB_TIME,UPLOAD_SURVEY,created_by,created_dt) 
*//*			String offHireId = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_OFF_HIRE_ID, String.class);*/
			
			
			String port = null,fport=null,tport=null;
			int portSeq = 0,fportSeq=0,tportSeq=0;
			if (offHireBean.getPortId() != null && !offHireBean.getPortId().trim().isEmpty()) {
				String portArr[] = offHireBean.getPortId().trim().split("-");
				portSeq = Integer.parseInt(portArr[0].trim());
				port = portArr[1];
			}
			if (offHireBean.getFromPort() != null && !offHireBean.getFromPort().trim().isEmpty()) {
				String portArr[] = offHireBean.getFromPort().trim().split("-");
				fportSeq = Integer.parseInt(portArr[0].trim());
				fport = portArr[1];
			}
			if (offHireBean.getToPort() != null && !offHireBean.getToPort().trim().isEmpty()) {
				String portArr[] = offHireBean.getToPort().trim().split("-");
				tportSeq = Integer.parseInt(portArr[0].trim());
				tport = portArr[1];
			}
			
			String offHireId = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_OFF_HIRE_ID, String.class);
			offHireBean.setOffHireId(offHireId);
			 System.out.println("offHireId" + offHireId);
				Date dlSop = convertStringToDate(offHireBean.getDlsopTime());
			Date offHireFrom = convertStringToDate(offHireBean.getOffHireFrom());
			Date offHireTo = convertStringToDate(offHireBean.getOffHireTo());
			Object[] params = new Object[] { offHireId, offHireBean.getVoyageId(), port, portSeq,
					fport, fportSeq, tport,tportSeq, offHireFrom, offHireTo,
					offHireBean.getReasonOffHire(), offHireBean.getTotalOffHire(), offHireBean.getBunkerOffHireFromFo(),
					offHireBean.getBunkerOffHireFromDo(),offHireBean.getBunkerOffHireFromLsfo(),offHireBean.getBunkerOffHireFromHsfo(),offHireBean.getBunkerOffHireFromLsmgo(),offHireBean.getBunkerOffHireFromVlsfo(), offHireBean.getBunkerOnHireFromFo(), offHireBean.getBunkerOnHireFromDo(),offHireBean.getBunkerOnHireFromLsfo(),offHireBean.getBunkerOnHireFromHsfo(),offHireBean.getBunkerOnHireFromLsmgo(),offHireBean.getBunkerOnHireFromVlsfo(),
					offHireBean.getCompanyWise(), offHireBean.getBunkerRecordFromFo(), offHireBean.getBunkerRecordFromDo(),offHireBean.getBunkerRecordFromLsfo(),offHireBean.getBunkerRecordFromHsfo(),offHireBean.getBunkerRecordFromLsmgo(),offHireBean.getBunkerRecordFromVlsfo(),
					offHireBean.getBunkerOffHireFromFoRate(), offHireBean.getBunkerOffHireFromDoRate(),offHireBean.getBunkerOffHireFromLsfoRate(),offHireBean.getBunkerOffHireFromHsfoRate(),offHireBean.getBunkerOffHireFromLsmgoRate(),offHireBean.getBunkerOffHireFromVlsfoRate(),offHireBean.getBunkerOnHireFromFoRate(),
					offHireBean.getBunkerOnHireFromDoRate(),offHireBean.getBunkerOnHireFromLsfoRate(),offHireBean.getBunkerOnHireFromHsfoRate(), offHireBean.getBunkerOnHireFromLsmgoRate(),offHireBean.getBunkerOnHireFromVlsfoRate(),offHireBean.getBunkerRecordFromFoRate(), offHireBean.getBunkerRecordFromDoRate(),offHireBean.getBunkerRecordFromLsfoRate(),offHireBean.getBunkerRecordFromHsfoRate()  
					,offHireBean.getBunkerRecordFromLsmgoRate(),offHireBean.getBunkerRecordFromVlsfoRate(),offHireBean.getDlsopFo(),offHireBean.getDlsopGo(),offHireBean.getDlsopLsfo(),offHireBean.getDlsopHsfo(),offHireBean.getDlsopLsmgo(),offHireBean.getDlsopVlsfo(),dlSop, offHireBean.getUploadPhoto(),offHireBean.getVesselreturned(),offHireBean.getVoyagereturned(),offHireBean.getMiscCost(),offHireBean.getBunkerClaim(),offHireBean.getBunkerMgoVlsfoClaim(),userId};
			value = jdbcTemplate.update(OffHireQueryUtil.SAVE_OFF_HIRE_DETAIL, params);
			
			/*(OFF_HIRE_SL,VOYAGE_ID,PORT_ID,PORT_SEQ,
					FROM_PORT,FROM_PORT_SEQ,TO_PORT,to_port_seq,OFF_HIRE_FROM,OFF_HIRE_TO,
					REASONS_FOR_OFF_HIRE,TOTAL_OFF_HIRE,FROM_FO,
					FROM_DO,TO_FO,TO_DO,
					COMPANY_WISE,RECD_FO,RECD_DO,
					from_fo_rate, from_do_rate,TO_FO_rate,
					TO_DO_rate ,RECD_FO_rate ,RECD_DO_rate ,
					ROB_DLLSOB_FO,ROB_DLLSOB_G0,DLOSB_TIME,UPLOAD_SURVEY,vesselreturned,created_by,created_dt)*/
			if (value == 1)
				isSuccess = true;

			UserLog userLog = userlogDao.userLogForInsert(offHireBean, offHireId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(offHireBean, userLog, null);
			bean.setSuccess(isSuccess);
			bean.setOffHireId(offHireId);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public boolean updateOffHire(OffHireBean offHireBean) throws Exception {
		boolean isSuccess = false;
		int value = 0;
		Date offHireFrom = convertStringToDate(offHireBean.getOffHireFrom());
		Date offHireTo = convertStringToDate(offHireBean.getOffHireTo());
		Date dlsopDate = convertStringToDate(offHireBean.getDlsopTime());
		String offHirId = offHireBean.getOffHireId();
		OffHireBean objBeanOld = editOffHire(offHirId);
		try {
			
			String port = null,fport=null,tport=null;
			int portSeq = 0,fportSeq=0,tportSeq=0;
			if (offHireBean.getPortId() != null && !offHireBean.getPortId().trim().isEmpty()) {
				String portArr[] = offHireBean.getPortId().trim().split("-");
				portSeq = Integer.parseInt(portArr[0].trim());
				port = portArr[1];
			}
			if (offHireBean.getFromPort() != null && !offHireBean.getFromPort().trim().isEmpty()) {
				String portArr[] = offHireBean.getFromPort().trim().split("-");
				fportSeq = Integer.parseInt(portArr[0].trim());
				fport = portArr[1];
			}
			if (offHireBean.getToPort() != null && !offHireBean.getToPort().trim().isEmpty()) {
				String portArr[] = offHireBean.getToPort().trim().split("-");
				tportSeq = Integer.parseInt(portArr[0].trim());
				tport = portArr[1];
			}
			
			Object[] params = new Object[] { offHireBean.getVoyageId(), port, portSeq, fport,
					fportSeq, tport,tportSeq, offHireFrom, offHireTo, offHireBean.getReasonOffHire(),
					offHireBean.getTotalOffHire(), offHireBean.getBunkerOffHireFromFo(), offHireBean.getBunkerOffHireFromDo(),offHireBean.getBunkerOffHireFromLsfo(),offHireBean.getBunkerOffHireFromHsfo(),offHireBean.getBunkerOffHireFromLsmgo(),offHireBean.getBunkerOffHireFromVlsfo(),
					offHireBean.getBunkerOnHireFromFo(), offHireBean.getBunkerOnHireFromDo(),offHireBean.getBunkerOnHireFromLsfo(),offHireBean.getBunkerOnHireFromHsfo(),offHireBean.getBunkerOnHireFromLsmgo(),offHireBean.getBunkerOnHireFromVlsfo() ,offHireBean.getCompanyWise(),
					offHireBean.getBunkerRecordFromFo(), offHireBean.getBunkerRecordFromDo(),offHireBean.getBunkerRecordFromLsfo(),offHireBean.getBunkerRecordFromHsfo(),offHireBean.getBunkerRecordFromLsmgo(),offHireBean.getBunkerRecordFromVlsfo(),
					offHireBean.getDlsopFo(),offHireBean.getDlsopGo(),offHireBean.getDlsopLsfo(),offHireBean.getDlsopHsfo(),offHireBean.getDlsopLsmgo(),offHireBean.getDlsopVlsfo(),dlsopDate ,offHireBean.getUploadPhoto() ,offHireBean.getVesselreturned(),offHireBean.getVoyagereturned(),offHireBean.getMiscCost(),
					offHireBean.getBunkerOffHireFromFoRate(),offHireBean.getBunkerOffHireFromLsfoRate(),offHireBean.getBunkerOffHireFromLsmgoRate(),offHireBean.getBunkerOnHireFromFoRate(),offHireBean.getBunkerOnHireFromLsfoRate(),offHireBean.getBunkerOnHireFromLsmgoRate(),offHireBean.getBunkerRecordFromFoRate(),offHireBean.getBunkerRecordFromLsfoRate(),offHireBean.getBunkerRecordFromLsmgoRate(),offHireBean.getOffHireId()};
	 
	
		/*	public static final String UPDATE_OFF_HIRE_DETAIL = "UPDATE OFF_HIRE set VOYAGE_ID = ? , PORT_ID = ? , PORT_SEQ = ? , FROM_PORT = ?  ,"
					+ " FROM_PORT_SEQ = ? , TO_PORT = ? ,to_port_seq=?, OFF_HIRE_FROM = ? , OFF_HIRE_TO = ?  ,  REASONS_FOR_OFF_HIRE = ? , TOTAL_OFF_HIRE = ? ,"
					+ " FROM_FO = ? ,FROM_DO = ? ,TO_FO = ?, TO_DO = ?,COMPANY_WISE = ? , RECD_FO = ? , RECD_DO = ? ,"
					+ " ROB_DLLSOB_FO = ? ,ROB_DLLSOB_G0 = ? ,DLOSB_TIME = ?  ,UPLOAD_SURVEY = ?,vesselreturned = ?,from_fo_rate = ?,TO_FO_rate = ?,RECD_FO_rate = ?,"
					+ " from_do_rate = ?,TO_dO_rate = ?,RECD_dO_rate = ?"
					+ " where OFF_HIRE_SL = ? ";*/
			
 
			
			value = jdbcTemplate.update(OffHireQueryUtil.UPDATE_OFF_HIRE_DETAIL, new Object[] { offHireBean.getVoyageId(), port, portSeq, fport,
					fportSeq, tport,tportSeq, offHireFrom, offHireTo, offHireBean.getReasonOffHire(),
					offHireBean.getTotalOffHire(), offHireBean.getBunkerOffHireFromFo(), offHireBean.getBunkerOffHireFromDo(), offHireBean.getBunkerOffHireFromLsfo(), offHireBean.getBunkerOffHireFromHsfo(), offHireBean.getBunkerOffHireFromLsmgo(), offHireBean.getBunkerOffHireFromVlsfo(),
					offHireBean.getBunkerOnHireFromFo(), offHireBean.getBunkerOnHireFromDo(), offHireBean.getBunkerOnHireFromLsfo(),offHireBean.getBunkerOnHireFromHsfo(),offHireBean.getBunkerOnHireFromLsmgo(),offHireBean.getBunkerOnHireFromVlsfo(),offHireBean.getCompanyWise(),
					offHireBean.getBunkerRecordFromFo(), offHireBean.getBunkerRecordFromDo(),offHireBean.getBunkerRecordFromLsfo(),offHireBean.getBunkerRecordFromHsfo(),offHireBean.getBunkerRecordFromLsmgo(),offHireBean.getBunkerRecordFromVlsfo(),
					offHireBean.getDlsopFo(),offHireBean.getDlsopGo(),offHireBean.getDlsopLsfo(),offHireBean.getDlsopHsfo(),offHireBean.getDlsopLsmgo(),offHireBean.getDlsopVlsfo(),dlsopDate ,offHireBean.getUploadPhoto() ,offHireBean.getVesselreturned(),offHireBean.getVoyagereturned(),offHireBean.getMiscCost(),offHireBean.getBunkerClaim(),offHireBean.getBunkerMgoVlsfoClaim(),
					offHireBean.getBunkerOffHireFromFoRate(),offHireBean.getBunkerOffHireFromLsfoRate(),offHireBean.getBunkerOffHireFromLsmgoRate(),offHireBean.getBunkerOnHireFromFoRate(),offHireBean.getBunkerOnHireFromLsfoRate(),offHireBean.getBunkerOnHireFromLsmgoRate(),offHireBean.getBunkerRecordFromFoRate(),offHireBean.getBunkerRecordFromLsfoRate(),offHireBean.getBunkerRecordFromLsmgoRate(),
					offHireBean.getBunkerOffHireFromDoRate(),offHireBean.getBunkerOffHireFromHsfoRate(),offHireBean.getBunkerOffHireFromVlsfoRate(),offHireBean.getBunkerOnHireFromDoRate(),offHireBean.getBunkerOnHireFromHsfoRate(),offHireBean.getBunkerOnHireFromVlsfoRate(),offHireBean.getBunkerRecordFromDoRate(),offHireBean.getBunkerRecordFromHsfoRate(),offHireBean.getBunkerRecordFromVlsfoRate(),offHireBean.getOffHireId()
					});
			

			if (value == 1)
				isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(objBeanOld, offHireBean, offHirId, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(objBeanOld, offHireBean, userLog, null);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return isSuccess;
	}



	@Override
	public List<OffHireBean> offHireList() throws Exception {
		List<OffHireBean> offHireList = jdbcTemplate.query(OffHireQueryUtil.GET_OFF_HIRE_LIST, new BeanPropertyRowMapper<>(OffHireBean.class));
		
		try {
			OffHireBean beanLog = new OffHireBean();
			auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return offHireList;
	}
	@Override
	public List<SelectivityBean> getPortOfCall() throws Exception {
		List<SelectivityBean> portOfCallList = jdbcTemplate.query(OffHireQueryUtil.GET_PORT_OF_CALL, new BeanPropertyRowMapper<>(SelectivityBean.class));
		return portOfCallList;
	}

	public Timestamp convertStringToDate(String strDate) throws ParseException {
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date date = formatter.parse(strDate);
		java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
		return timeStampDate;
	}

	@Override
	public OffHireBean viewOffHire(String offHireId) throws Exception {
		DecimalFormat decimalFormatter = new DecimalFormat("#.0");
		double bunkerfromTotal, bunkerToTotal = 0.0;
		Object[] params = new Object[] { offHireId };
		OffHireBean offHireBean = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_OFF_HIRE_DETAIL, params, new BeanPropertyRowMapper<>(OffHireBean.class));
				
		bunkerfromTotal = getBunkerTotal(offHireBean.getBunkerOffHireFromFo(), offHireBean.getBunkerRecordFromFo(), offHireBean.getBunkerOnHireFromFo());
		
	     bunkerToTotal = getBunkerTotal(offHireBean.getBunkerOffHireFromDo(), offHireBean.getBunkerRecordFromDo(), offHireBean.getBunkerOnHireFromDo());
	     
		offHireBean.setTotalConsumptionFo(decimalFormatter.format((bunkerfromTotal)));
		offHireBean.setTotalConsumptionDo(decimalFormatter.format((bunkerToTotal)));

		if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(offHireBean.getBunkerOnHireFromDoRate())))){
			offHireBean.setBunkerOnHireFromDoRate(0.0);
		}
		/* To Get Charter Hire Rate */
		offHireBean = getCharterHireRate(offHireBean);

		/* To Get Bunker Hire Rate */
		offHireBean = getBunkerHireRate(offHireBean);
		
		/* To Get previous Voyage */
		String prevvoyageId = voyageConsumption(offHireBean.getVoyageId());
		
		double fuelRate = 0.0;

		/* To Get Bunker fuel Rate */
		fuelRate = getBunkerRate(prevvoyageId, true);
		if (fuelRate == 0.0) {
			/* To Get Bunker fuel Rate */
			fuelRate = getBunkerRate(offHireBean.getVoyageId(), true);
		}
		offHireBean.setBunkerFoRate(decimalFormatter.format(fuelRate));

		double gasRate = 0.0;

		/* To Get Bunker gas Rate */
		gasRate = getBunkerRate(offHireBean.getVoyageId(), false);

		offHireBean.setBunkerGoRate(decimalFormatter.format(gasRate));

		double fuelOilAmt = bunkerfromTotal * fuelRate;

		offHireBean.setBunkerAmntFo(decimalFormatter.format(fuelOilAmt));

		double gasOilAmt = bunkerToTotal * gasRate;

		offHireBean.setBunkerAmntDo(decimalFormatter.format(gasOilAmt));

		double fuelGasAmt = fuelOilAmt + gasOilAmt;

		double finalValue = Double.valueOf(offHireBean.getTotalOffHireAmnt()) + fuelGasAmt;

		offHireBean.setOffHireAmnt(decimalFormatter.format(finalValue));
		
		return offHireBean;
	}

	public double getBunkerTotal(Double double1, Double double2, Double double3) {

		double1 = (Double) (double1 != null ? double1 : "0");
		double2 = (Double) (double2 != null ? double2 : "0");
		double3 = (Double) (double3 != null ? double3 : "0");
		double result = (Double.valueOf(double1) + Double.valueOf(double2)) - Double.valueOf(double3);

		return result;
	}

	public OffHireBean getCharterHireRate(OffHireBean offHireBean) throws Exception {
		DecimalFormat decimalFormatter = new DecimalFormat("#.0");
		double hireCharge = 0.0;
		double otherCharges = 0.0;
		double rate = 0.0;
		/*try {
			String date = getDateString(offHireBean.getOffHireTo());
			String charterHireCode = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_CHARTER_HIRE_CODE, new Object[] { offHireBean.getVoyageId(), offHireBean.getVesselCode() }, String.class);
			
			Map<String, Object> rows = jdbcTemplate.queryForMap(OffHireQueryUtil.GET_CHARTER_RATE_FROM_CODE, new Object[] { charterHireCode, date });
			
			
			if (!rows.isEmpty()) {
				hireCharge = ((BigDecimal) rows.get("HIRE_CHARGES")).doubleValue();
				otherCharges = ((BigDecimal) rows.get("OTHER_CHARGES")).doubleValue();
			}
			if (offHireBean.getVesselFlag().equals("S")) {
				rate = (hireCharge / 24) / 60;
				offHireBean.setCharterHireRate(decimalFormatter.format((hireCharge / 24) / 60));
			} else {
				rate = (otherCharges / 24) / 60;
				offHireBean.setCharterHireRate(decimalFormatter.format((otherCharges / 24) / 60));
			}
		} catch (DataAccessException e) {
			//LOGGER.info("Charter Rate Code Not Present", e);
			offHireBean.setCharterHireRate("0.0");
		}*/
		//double totalminutesDiff = jdbcTemplate.queryForObject(OffHireQueryUtil.DAYS_DIFFERENCE, new Object[] { offHireBean.getOffHireTo(), offHireBean.getOffHireFrom() }, Double.class);
		double totalminutesDiff = jdbcTemplate.queryForObject(OffHireQueryUtil.DAYS_DIFFERENCE, new Object[] { offHireBean.getOffHireId()}, Double.class);

		double offHireAmnt = totalminutesDiff * rate;
		offHireBean.setTotalOffHireAmnt(decimalFormatter.format(offHireAmnt));
		
		try{
		
			double charterHireRate = jdbcTemplate.queryForObject(OffHireQueryUtil.charterHireRate, new Object[] { offHireBean.getOffHireId()}, Double.class);
			double fullCharterHireRate = jdbcTemplate.queryForObject(OffHireQueryUtil.fullCharterHireRate, new Object[] { offHireBean.getOffHireId()}, Double.class);
			offHireBean.setCharterHireRate(String.valueOf(charterHireRate));
			offHireBean.setTotalOffHireAmnt(String.valueOf(fullCharterHireRate));

		}catch(Exception e){
			//LOGGER.info("Charter Rate Code Not Present", e);
			offHireBean.setCharterHireRate("0.0");
		}
		return offHireBean;
	}

	public OffHireBean getBunkerHireRate(OffHireBean offHireBean) throws Exception {
		DecimalFormat decimalFormatter = new DecimalFormat("#.0");
		String bunkerTypeId = "";
		double fuelRate = 0.0;

		try {
			Optional<Map<String, Object>> rows = Optional.fromNullable(jdbcTemplate.queryForMap(OffHireQueryUtil.GET_BUNKER_RATE, new Object[] { offHireBean.getVesselCode(), offHireBean.getVoyageId() }));
			if (rows.isPresent()) {
				fuelRate = ((BigDecimal) rows.get().get("RATE_LOCAL_CUR")).doubleValue();
				bunkerTypeId = String.valueOf(rows.get().get("BUNKER_TYPE_ID"));

			}
			if (bunkerTypeId.equals("BT001")) {
				offHireBean.setBunkerFoRate(decimalFormatter.format(fuelRate));
			} else if (bunkerTypeId.equals("BT002")) {
				offHireBean.setBunkerGoRate(decimalFormatter.format(fuelRate));
			}
		} catch (DataAccessException e) {
			//LOGGER.info("Bunker Rate", e);
		}

		return offHireBean;
	}

	public String voyageConsumption(String voyageId) throws Exception {

		Double open = 0.00;
		Double cons = 0.00;

		String prevVoyage = voyageId;
		try {
			Optional<Map<String, Object>> rows = Optional.fromNullable(jdbcTemplate.queryForMap(OffHireQueryUtil.CONSUMPTION, new Object[] { voyageId }));
			if (rows.isPresent()) {
				open = Double.valueOf(String.valueOf(rows.get().get("OPEN")));
				cons = Double.valueOf(String.valueOf(rows.get().get("CONS")));
			}
		} catch (DataAccessException e) {
			//LOGGER.info("Voyage Consumption", e);
		}
		if (open >= cons) {
			prevVoyage = getPreviousVoyageModify(voyageId);
		}
		return prevVoyage;
	}

	public String getPreviousVoyageModify(String voyageId) throws Exception {
		String previousVoyage = voyageId;
		try {
			Optional<String> rows = Optional.fromNullable(jdbcTemplate.queryForObject(OffHireQueryUtil.PRE_VOYAGE_QUERY, new Object[] { voyageId }, String.class));
			if (rows.isPresent()) {
				previousVoyage = rows.get();
			}
		} catch (DataAccessException e) {
			//LOGGER.info("Previous Voyage Modify", e);
		}
		return previousVoyage;
	}

	public double getBunkerRate(String voyageId, boolean isFuel) {

		double rate = 0.0;
		try {
			if (isFuel) {
				Optional<String> fuelRate = Optional.fromNullable(jdbcTemplate.queryForObject(OffHireQueryUtil.FUEL_RATE_QUERY, new Object[] { voyageId }, String.class));
				if (fuelRate.isPresent()) {
					rate = Double.valueOf(fuelRate.get());
				}
			} else {
				Optional<String> gasRate = Optional.fromNullable(jdbcTemplate.queryForObject(OffHireQueryUtil.GAS_RATE_QUERY, new Object[] { voyageId }, String.class));
				if (gasRate.isPresent()) {
					rate = Double.valueOf(gasRate.get());
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.info("Fuel Or Gas Rate", e);
		}
		return rate;
	}

	public String getDateString(String dateTime) throws ParseException {
		Date date = new SimpleDateFormat("dd/mm/yyyy hh:mm").parse(dateTime);
		String dateString = new SimpleDateFormat("dd/mm/yyyy").format(date); // 9:00
		return dateString;
	}
	
	
	// get offhire  voyage and  port seq
	
		@Override
		public OffHireBean viewOffHire(String voyage,Integer portSeq) throws Exception {
			DecimalFormat decimalFormatter = new DecimalFormat("#.0");
			double bunkerfromTotal, bunkerToTotal = 0.0;
			
			double bunkerfromTotalOPS=0.0, consumptionOps=0.0;
			
		   OffHireBean offHireBean=new OffHireBean();
		   
		   consumptionOps = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_CONSUMPTION_PORT_WISE, new Object[] { voyage,portSeq,voyage,portSeq },Integer.class);
					
			Integer offNocheck = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_OFF_HIRE_NO_COUNT, new Object[] { voyage,portSeq },Integer.class);
			
			if(offNocheck>0){
			
			String offHireId = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_OFF_HIRE_NO, new Object[] { voyage,portSeq }, String.class);
			
			Object[] params = new Object[] { offHireId };
			 offHireBean = jdbcTemplate.queryForObject(OffHireQueryUtil.GET_OFF_HIRE_DETAIL, params, new BeanPropertyRowMapper<>(OffHireBean.class));
					
			bunkerfromTotal = getBunkerTotal(offHireBean.getBunkerOffHireFromFo(), offHireBean.getBunkerRecordFromFo(), offHireBean.getBunkerOnHireFromFo());
			
		     bunkerToTotal = getBunkerTotal(offHireBean.getBunkerOffHireFromDo(), offHireBean.getBunkerRecordFromDo(), offHireBean.getBunkerOnHireFromDo());
		     
			offHireBean.setTotalConsumptionFo(decimalFormatter.format((bunkerfromTotal)));
			offHireBean.setTotalConsumptionDo(decimalFormatter.format((bunkerToTotal)));

			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(offHireBean.getBunkerOnHireFromDoRate())))){
				offHireBean.setBunkerOnHireFromDoRate(0.0);
			}
			/* To Get Charter Hire Rate */
			offHireBean = getCharterHireRate(offHireBean);

			/* To Get Bunker Hire Rate */
			offHireBean = getBunkerHireRate(offHireBean);
			
			/* To Get previous Voyage */
			String prevvoyageId = voyageConsumption(offHireBean.getVoyageId());
			
			double fuelRate = 0.0;

			/* To Get Bunker fuel Rate */
			fuelRate = getBunkerRate(prevvoyageId, true);
			if (fuelRate == 0.0) {
				/* To Get Bunker fuel Rate */
				fuelRate = getBunkerRate(offHireBean.getVoyageId(), true);
			}
			offHireBean.setBunkerFoRate(decimalFormatter.format(fuelRate));

			double gasRate = 0.0;

			/* To Get Bunker gas Rate */
			gasRate = getBunkerRate(offHireBean.getVoyageId(), false);

			offHireBean.setBunkerGoRate(decimalFormatter.format(gasRate));

			double fuelOilAmt = bunkerfromTotal * fuelRate;

			offHireBean.setBunkerAmntFo(decimalFormatter.format(fuelOilAmt));

			double gasOilAmt = bunkerToTotal * gasRate;

			offHireBean.setBunkerAmntDo(decimalFormatter.format(gasOilAmt));

			double fuelGasAmt = fuelOilAmt + gasOilAmt;

			double finalValue = Double.valueOf(offHireBean.getTotalOffHireAmnt()) + fuelGasAmt;

			offHireBean.setOffHireAmnt(decimalFormatter.format(finalValue));
			
			
			bunkerfromTotalOPS=(Double.parseDouble(offHireBean.getTotalOffHireAmnt()) ) + ( (((offHireBean.getBunkerRecordFromFo() + offHireBean.getBunkerOffHireFromFo())-(offHireBean.getBunkerOnHireFromFo())) * 
							(offHireBean.getBunkerOnHireFromFoRate())) +
							(((offHireBean.getBunkerRecordFromDo() + offHireBean.getBunkerOffHireFromDo())-(offHireBean.getBunkerOnHireFromDo())) * (offHireBean.getBunkerOnHireFromDoRate())) + 
							(((offHireBean.getBunkerRecordFromVlsfo() + offHireBean.getBunkerOffHireFromVlsfo())-(offHireBean.getBunkerOnHireFromVlsfo())) * (offHireBean.getBunkerOnHireFromVlsfoRate())) 
							+(((offHireBean.getBunkerRecordFromLsmgo() + offHireBean.getBunkerOffHireFromLsmgo())-(offHireBean.getBunkerOnHireFromLsmgo())) * (offHireBean.getBunkerOnHireFromLsmgoRate()))) 
							+ (offHireBean.getBunkerClaim()) + (offHireBean.getBunkerMgoVlsfoClaim()); 
			
		
			}
			
			offHireBean.setTotalOffHireOPS(bunkerfromTotalOPS);  
			offHireBean.setConsumptionOps(consumptionOps);  
			
			return offHireBean;
		}
		
		// end offhire voyage and port seq
		

		@Override		
		public void insertFiles(String offHireNumber, String  filename,String  path)  {
			try {
				jdbcTemplate.update(OffHireQueryUtil.INSERT_FILES, new Object[] { offHireNumber, filename,path });
			}catch (Exception se) {
				se.printStackTrace();
				throw se;
			}
			
		}
		

		private List<OffHireBean> fetchFileName(String offHireId) {
			List<OffHireBean> bean = new ArrayList<>();
			try {
				String filepath = ConfigurationProps.quotationFilesPath+"/OffHire/"+offHireId;
				  File folder = new File(filepath);
				  if(folder.listFiles()!=null){ 
				  for (File fileEntry : folder.listFiles()) {
				        if (fileEntry.isDirectory()) {
				           
				        } else {
				        	OffHireBean beanNew=new OffHireBean();
				        	beanNew.setFilename(fileEntry.getName());
				        	beanNew.setFilepath("/MARSALINER/"+filepath);
				        	beanNew.setOffHireID(offHireId);
				        	bean.add(beanNew);
				           
				        }
				    }
			}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return bean;
		}

		@Override
		public OffHireResultBean getOffhireList() throws CustomException {
			OffHireResultBean resultBean=new OffHireResultBean();
			List<OffHireBean> OffhireList = new ArrayList<>();
			
			try {
				
				OffhireList = jdbcTemplate.query(OffHireQueryUtil.GET_OFFHIRE_STATUS_LIST, new BeanPropertyRowMapper<>(OffHireBean.class));
				
				resultBean.setDataList(OffhireList);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return resultBean;
		}
		
	@Override
	public List<OffHireBean> getOffHireExcelReportList(OffHireBean offHireBean) {
		List<OffHireBean> offHireBeanList = new ArrayList<>();
		String whereCondition = "";
		String query = "";
		try {

			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(offHireBean.getVesselId()))) {
				whereCondition = whereCondition + " where vesselcode = '" + offHireBean.getVesselId() + "' ";
			}
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(offHireBean.getVoyageCode()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and voyageid = '" + offHireBean.getVoyageCode() + "' ";
				} else {
					whereCondition = " where voyageid = '" + offHireBean.getVoyageCode() + "' ";
				}
			}
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(offHireBean.getSectorCode()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and sectorcode = '" + offHireBean.getSectorCode() + "' ";
				} else {
					whereCondition = " where sectorcode = '" + offHireBean.getSectorCode() + "' ";
				}
			}
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(offHireBean.getStopVoyageFlag()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and voyagereturned = '" + offHireBean.getStopVoyageFlag() + "' ";
				} else {
					whereCondition = " where voyagereturned = '" + offHireBean.getStopVoyageFlag() + "' ";
				}
			}
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(offHireBean.getFromDate()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and offhirefrom::date >= to_date('" + offHireBean.getFromDate() + "','dd/mm/yyyy') ";
				} else {
					whereCondition = " where offhirefrom::date >= to_date('" + offHireBean.getFromDate() + "','dd/mm/yyyy') ";
				}
			}
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(offHireBean.getToDate()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and offhireto::date <= to_date('" + offHireBean.getToDate() + "','dd/mm/yyyy') ";
				} else {
					whereCondition = " where offhireto::date <= to_date('" + offHireBean.getToDate() + "','dd/mm/yyyy') ";
				}
			}
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(offHireBean.getMonthYear()))) {
				String monthYear = offHireBean.getMonthYear();
				String[] parts = monthYear.split("-");
				String month = parts[0].toUpperCase();
				String year = parts[1];
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and replace(upper(to_char(offhirefrom::date,'month')),' ','') = '" + month + "' "
							+ " and to_char(offhirefrom::date,'YYYY')= '" + year + "' ";
				} else {
					whereCondition = " where replace(upper(to_char(offhirefrom::date,'month')),' ','') = '" + month + "' " + " and to_char(offhirefrom::date,'YYYY')= '" + year
							+ "' ";
				}
			}

			if (!"".equalsIgnoreCase(whereCondition)) {
				query = " select * from vw_offhire_list_status " + whereCondition + " order by voyageid asc ";
			} else {
				query = " select * from vw_offhire_list_status order by voyageid asc ";
			}
			jdbcTemplate.execute("set Datestyle to DMY");
			offHireBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(OffHireBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return offHireBeanList;
	}

}