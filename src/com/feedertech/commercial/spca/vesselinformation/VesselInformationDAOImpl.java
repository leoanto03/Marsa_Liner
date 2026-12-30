package com.feedertech.commercial.spca.vesselinformation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class VesselInformationDAOImpl implements VesselInformationDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselInformationDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	@Override
	public List<VesselInformationDtlBean> getVesselInformationList() {
		List<VesselInformationDtlBean> vesselInfoList = new ArrayList<>();
		try {

			vesselInfoList = jdbcTemplate.query(VesselInformationQueryUtil.GET_VESSEL_INFO_LIST, new BeanPropertyRowMapper<>(VesselInformationDtlBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		try {
			VesselInformationBean beanLog = new VesselInformationBean();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return vesselInfoList;
	}
	

	@Override
	public List<VesselInformationDtlBean> saveVesselInformaiton(VesselInformationBean vesselInformationBean, String userId) {
		savevesselInformationDtl(vesselInformationBean.getCredittables(), vesselInformationBean.getVesselCode(), "Sea Consumption", userId);
		savevesselInformationDtl(vesselInformationBean.getCredittables1(), vesselInformationBean.getVesselCode(), "Port Consumption", userId);
		return null;
	}

	public void savevesselInformationDtl(ArrayList vesselInfoList, String vesselCode, String consumptionType, String userId) {
		System.out.println("vessel info details=" + vesselInfoList);
		int vessselInfoId = jdbcTemplate.queryForInt(VesselInformationQueryUtil.GET_VESSEL_INFO_ID);
		if(vessselInfoId == 0)
		vessselInfoId = 1;	
		String vesselInfoIds = String.valueOf(vessselInfoId);

		Iterator itr = vesselInfoList.iterator();
		while (itr.hasNext()) {
			VesselInformationDtlBean vesselObj = (VesselInformationDtlBean) itr.next();
			vesselObj.setVesselCode(vesselCode);
			vesselObj.setVesselInfoId(vessselInfoId);
			vesselObj.setConsumptionType(consumptionType);
			System.out.println("vesselObj.getMeCons()+++++++++++++++++++++++" +vesselObj.getMeCons());
			if (vessselInfoId > 0 && vesselCode != null && !vesselCode.isEmpty() && (vesselObj.getTcpSpeed() > 0 || vesselObj.getNoOfReefer() > 0 || vesselObj.getNoOfReeferPercentage() > 0)) {
				jdbcTemplate.update(VesselInformationQueryUtil.SAVE_VESSEL_INFO_LIST, new Object[] { vessselInfoId, vesselCode, vesselObj.getTcpSpeed(), vesselObj.getMeCons(), vesselObj.getAux1Cons(),vesselObj.getAux2Cons(),vesselObj.getAux3Cons(), vesselObj.getNoOfReefer(),  vesselObj.getBoiler(), vesselObj.getFo(), vesselObj.getMgo(), consumptionType, userId });
				vessselInfoId++;

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(vesselObj, vesselInfoIds, userDetails.getUserId());
				auditLogDao.auditLogForInsert(vesselObj, userLog, null);
			}

		}
	}

	@Override
	public List<VesselInformationDtlBean> updateVesselInformaiton(VesselInformationBean vesselInformationBean, String userId) {
		if (vesselInformationBean.getCredittables().size() > 0 && vesselInformationBean.getCredittables().get(0).getVesselInfoId() > 0) {
			updatevesselInformationDtl(vesselInformationBean.getCredittables(), vesselInformationBean.getVesselCode(), "Sea Consumption", userId);
		}
		if (vesselInformationBean.getCredittables1().size() > 0 && vesselInformationBean.getCredittables1().get(0).getVesselInfoId() > 0) {
			updatevesselInformationDtl(vesselInformationBean.getCredittables1(), vesselInformationBean.getVesselCode(), "Port Consumption", userId);
		}

		return null;
	}

	public void updatevesselInformationDtl(ArrayList vesselInfoList, String vesselCode, String consumptionType, String userId) {
		System.out.println("vessel info details=" + vesselInfoList);
		
		Iterator itr = vesselInfoList.iterator();
		while (itr.hasNext()) {
			VesselInformationDtlBean vesselObj = (VesselInformationDtlBean) itr.next();
			int vesselInfoId = vesselObj.getVesselInfoId();
			String VesselInfoId =  String.valueOf(vesselInfoId);
          	VesselInformationDtlBean objOld = getOldInfo(vesselInfoId);
			if (vesselObj.getVesselInfoId() > 0 && vesselCode != null && !vesselCode.isEmpty() && (vesselObj.getTcpSpeed() > 0 || vesselObj.getNoOfReefer() > 0 || vesselObj.getNoOfReeferPercentage() > 0)) {
				jdbcTemplate.update(VesselInformationQueryUtil.UPDATE_VESSEL_INFO, new Object[] { vesselCode, vesselObj.getTcpSpeed(), vesselObj.getMeCons(), vesselObj.getAux1Cons(),vesselObj.getAux2Cons(),vesselObj.getAux3Cons(), vesselObj.getNoOfReefer(), vesselObj.getBoiler(), vesselObj.getFo(), vesselObj.getMgo(), consumptionType, userId, vesselObj.getVesselInfoId() });
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objOld, vesselObj, VesselInfoId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objOld, vesselObj, userLog, null);

			}

		}
	}


	public VesselInformationDtlBean getOldInfo(int vesselInfoId)  {
		VesselInformationDtlBean oldBean = null ;
		try {
		
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(vesselInfoId);
			 oldBean = jdbcTemplate.queryForObject(VesselInformationQueryUtil.GET_VESSEL_INFOS, new Object[] { vesselInfoId },
					new BeanPropertyRowMapper<>(VesselInformationDtlBean.class));
			System.out.println("inside method" +oldBean.getVesselCode());
			System.out.println("inside method" +oldBean.getAux1Cons());
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			
		}
		 return oldBean;
		
	}

	@Override
	public VesselInformationBean editVesselInformaiton(int vesselInfoId, String userId) {
		ArrayList<VesselInformationDtlBean> vesselInforDtBeanList = new ArrayList<>();
		ArrayList<VesselInformationDtlBean> vesselInforDtBeanList1 = new ArrayList<>();
		VesselInformationBean vesselInformationBean = new VesselInformationBean();

		try {
			String vesselCode = "", consumptionType = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselInformationQueryUtil.GET_VESSEL_INFO, new Object[] { vesselInfoId });
			for (Map row : rows) {
				VesselInformationDtlBean vesselInformationDtlBean = new VesselInformationDtlBean();
				vesselInformationDtlBean.setVesselInfoId(Integer.parseInt(row.get("vessel_info_id").toString()));
				vesselCode = ((String) row.get("vessel_id"));
				vesselInformationDtlBean.setVesselCode(vesselCode);
				vesselInformationDtlBean.setTcpSpeed(Double.parseDouble(row.get("tcp_speed").toString()));
				
				vesselInformationDtlBean.setMeCons(Double.parseDouble(row.get("ME_CONSUMPTION").toString()));
				vesselInformationDtlBean.setAux1Cons(Double.parseDouble(row.get("AUX1_CONSUMPTION").toString()));
				vesselInformationDtlBean.setAux2Cons(Double.parseDouble(row.get("AUX2_CONSUMPTION").toString()));
				vesselInformationDtlBean.setAux3Cons(Double.parseDouble(row.get("AUX3_CONSUMPTION").toString()));
				
				
				vesselInformationDtlBean.setNoOfReefer(Double.parseDouble(row.get("no_of_reefer").toString()));
				vesselInformationDtlBean.setBoiler(Double.parseDouble(row.get("BOILER").toString()));
				vesselInformationDtlBean.setFo(Double.parseDouble(row.get("FO_PER_DAY").toString()));
				vesselInformationDtlBean.setMgo(Double.parseDouble(row.get("MGO").toString()));
				
				//vesselInformationDtlBean.setNoOfReeferPercentage(Double.parseDouble(row.get("no_of_reefer").toString()));
				consumptionType = (String) row.get("consumption_type");
				vesselInformationDtlBean.setConsumptionType(consumptionType);
				vesselInforDtBeanList.add(vesselInformationDtlBean);
			}
			vesselInformationBean.setVesselCode(vesselCode);
			if (consumptionType.equals("Sea Consumption")) {
				vesselInformationBean.setCredittables(vesselInforDtBeanList);
				vesselInformationBean.setCredittables1(vesselInforDtBeanList1);
			} else {
				vesselInformationBean.setCredittables1(vesselInforDtBeanList);
				vesselInformationBean.setCredittables(vesselInforDtBeanList1);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
		}
		return vesselInformationBean;
	}

}
