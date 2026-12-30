package com.feedertech.operations.opsreports.onhire;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;
import com.google.common.base.Optional;
import com.google.common.collect.Lists;

@Repository
public class OnHireDaoImpl implements OnHireDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {
		// TODO Auto-generated method stub
		List<SelectivityBean> vessList = jdbcTemplate.query(OnHireQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(SelectivityBean.class));
		return vessList;
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesslCode) throws Exception {
		// TODO Auto-generated method stub
		List<SelectivityBean> voyageList = jdbcTemplate.query(OnHireQueryUtil.GET_VOYAGE_LIST, new Object[] { vesslCode }, new BeanPropertyRowMapper<>(SelectivityBean.class));

		return voyageList;
	}

	@Override
	public List<SelectivityBean> getVoyageSectorList(String vesslCode) throws Exception {
		// TODO Auto-generated method stub
		List<SelectivityBean> voyageSectorList = jdbcTemplate.query(OnHireQueryUtil.GET_VOYAGE_BASED_SECTOR, new Object[] { vesslCode }, new BeanPropertyRowMapper<>(SelectivityBean.class));

		return voyageSectorList;
	}

	@Override
	public List<OnHireBean> onHireList(String locationId, String userId) throws Exception {
		// TODO Auto-generated method stub
		
		String formId = "F0099";
		String VIEW_ONHIRE_BY_COMPANY_CODE="";
		List<OnHireBean> onHireList = Lists.newArrayList();
		 Optional<String> companyCodes = Optional.fromNullable(jdbcTemplate.queryForObject(OnHireQueryUtil.COMPANY_CODE, new Object[] { userId, formId }, String.class));
		if (companyCodes.isPresent()) {
			VIEW_ONHIRE_BY_COMPANY_CODE = "select * from (select ON_HIRE_NO as onHireId,VESSEL_NAME as vesselName," 
	+ "	voyage_id as voyageId,sector_name as sectorName,to_char(on_hire_from,'dd/mm/yyyy   hh24:mi ') as onHireFrom, "
	+ "to_char(on_hire_to,'dd/mm/yyyy   hh24:mi ') as onHireTo, FROM_FO as bunkerHireFromFo, "
			+ "FROM_DO as bunkerHireFromDo, "
			+ "TO_FO as bunkerOnHireFromFo,TO_DO as bunkerOnHireFromDo,ONHIRE_FO_QTY as bunkerOnHireFromQty,ONHIRE_DO_QTY as bunkerOnHireDoQty ,"
			+ "REDELIVER_FO_QTY as redeilveryFoQty ,REDELIVER_DO_QTY as redeilveryDoQty from view_on_hire  where company_wise in ("+ companyCodes.get()+") " 
	+ "	order by on_hire_no desc) t ";
			//Optional<List<OnHireBean>> onhireList = Optional.fromNullable(jdbcTemplate.query(OnHireQueryUtil.VIEW_ONHIRE_BY_COMPANY_CODE, new Object[] { companyCodes.get() }, new BeanPropertyRowMapper<OnHireBean>(OnHireBean.class)));
			Optional<List<OnHireBean>> onhireList = Optional.fromNullable(jdbcTemplate.query(VIEW_ONHIRE_BY_COMPANY_CODE, new BeanPropertyRowMapper<>(OnHireBean.class)));
			if (onhireList.isPresent()) {
				onHireList.addAll(onhireList.get());
			}

		} else {
			Optional<List<OnHireBean>> onhireList = Optional.fromNullable(jdbcTemplate.query(OnHireQueryUtil.VIEW_ONHIRE_BY_LOCATION, new Object[] { locationId }, new BeanPropertyRowMapper<>(OnHireBean.class)));
			if (onhireList.isPresent()) {
				onHireList.addAll(onhireList.get());
			}
		}

		try {
			OnHireBean beanLog = new OnHireBean();
			auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return onHireList;
	}

	@Override
	public OnHireBean viewDetailOnHireBean(String offHireId) throws Exception {
		OnHireBean onHireBean = jdbcTemplate.queryForObject(OnHireQueryUtil.VIEW_ON_HIRE, new Object[] { offHireId }, new BeanPropertyRowMapper<>(OnHireBean.class));
		// TODO Auto-generated method stub
		return onHireBean;
	}

	@Override
	public boolean deleteOnHire(String hireId) throws Exception {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		OnHireBean objBean = viewDetailOnHireBean(hireId);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		int value = jdbcTemplate.update(OnHireQueryUtil.DELETE_ON_HIRE, hireId);
		if (value == 1) {
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForDelete(objBean, hireId, userId);
			auditLogDao.auditLogForDelete(objBean, userLog, null);
		}
		return isSuccess;
	}

	@Override
	public boolean saveOnHire(String locationId, String userId, OnHireBean onHireBean) throws Exception {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		Date offHireFrom = convertStringToDate(onHireBean.getOnHireFrom());
		Date offHireTo = convertStringToDate(onHireBean.getOnHireTo());
		System.out.println("save onhire port: "+onHireBean.getPortId());
		String port = null;
		int portSeq = 0;
		if (onHireBean.getPortId() != null && !onHireBean.getPortId().trim().isEmpty()) {
			String portArr[] = onHireBean.getPortId().trim().split("-");
			portSeq = Integer.parseInt(portArr[0].trim());
			port = portArr[1];
		}
		
		Optional<String> onHireMaxId = Optional.of(jdbcTemplate.queryForObject(OnHireQueryUtil.GET_ON_HIRE_ID, String.class));
		if (onHireMaxId.isPresent()) {
			Object[] params = new Object[] { onHireMaxId.get(), onHireBean.getVoyageId(), port, portSeq, offHireFrom, offHireTo, onHireBean.getReasonOnHire(), onHireBean.getBunkerHireFromFo(), onHireBean.getBunkerHireFromDo(), onHireBean.getBunkerOnHireFromFo(), onHireBean.getBunkerOnHireFromDo(), onHireBean.getBunkerOnHireFromQty(), onHireBean.getBunkerOnHireDoQty(), onHireBean.getRedeilveryFoQty(), onHireBean.getRedeilveryDoQty(),
					userId, locationId,onHireBean.getLsfoQty(),onHireBean.getLsfoRate(),onHireBean.getLsmgoQty(),onHireBean.getLsmgoRate(),
					onHireBean.getHsfoQty(),onHireBean.getHsfoRate(),onHireBean.getVlsfoQty(),onHireBean.getVlsfoRate(),onHireBean.isOtherPort()};
		
			int value = jdbcTemplate.update(OnHireQueryUtil.SAVE_ON_HIRE, params);
			if (value == 1) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(onHireBean, onHireMaxId.get(), userId);
				auditLogDao.auditLogForInsert(onHireBean, userLog, null);
				
			}
		}

		return isSuccess;
	}

	@Override
	public boolean updateOnHire(String locationId, String userId, OnHireBean onHireBean) throws Exception {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		System.out.println(onHireBean.getOnHireFrom());
		Date offHireFrom = convertStringToDate(onHireBean.getOnHireFrom());
		Date offHireTo = convertStringToDate(onHireBean.getOnHireTo());
		System.out.println(offHireFrom);
		String OnHireId = onHireBean.getOnHireId();
		OnHireBean oldData = viewDetailOnHireBean(OnHireId);
		
		String port = null;
		int portSeq = 0;
		if (onHireBean.getPortId() != null && !onHireBean.getPortId().trim().isEmpty()) {
			String portArr[] = onHireBean.getPortId().trim().split("-");
			portSeq = Integer.parseInt(portArr[0].trim());
			port = portArr[1];
		}
		Object[] params = new Object[] { onHireBean.getVoyageId(), port, portSeq, offHireFrom, offHireTo, onHireBean.getReasonOnHire(), userId, onHireBean.getBunkerHireFromFo(), onHireBean.getBunkerHireFromDo(), onHireBean.getBunkerOnHireFromFo(), onHireBean.getBunkerOnHireFromDo(), onHireBean.getBunkerOnHireFromQty(), onHireBean.getBunkerOnHireDoQty(), onHireBean.getRedeilveryFoQty(), onHireBean.getRedeilveryDoQty(),onHireBean.getLsfoQty(),onHireBean.getLsfoRate(),onHireBean.getLsmgoQty(),onHireBean.getLsmgoRate(),
				onHireBean.getHsfoQty(),onHireBean.getHsfoRate(),onHireBean.getVlsfoQty(),onHireBean.getVlsfoRate(), onHireBean.getOnHireId() };
		int value = jdbcTemplate.update(OnHireQueryUtil.UPDATE_ON_HIRE, params);
		if (value == 1) {
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForUpdate(oldData, onHireBean, OnHireId, userId);
			auditLogDao.auditLogForUpdate(oldData, onHireBean, userLog, null);
		}

		return isSuccess;
	}

	public Timestamp convertStringToDate(String strDate) throws ParseException {
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Date date = formatter.parse(strDate);
		java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
		return timeStampDate;
	}

	@Override
	public List<SelectivityBean> getportOfCallList(String voyageId) throws Exception {
		// TODO Auto-generated method stub
		List<SelectivityBean> voyageList = jdbcTemplate.query(OnHireQueryUtil.GET_PORT_OF_CALL_LIST, new Object[] { voyageId }, new BeanPropertyRowMapper<>(SelectivityBean.class));

		return voyageList;
	}
	
	
	
	@Override
	public OnHireResultBean checkVoyage(OnHireBean onHireBean) throws Exception {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		OnHireResultBean onHireResultBean = new OnHireResultBean();
		OnHireBean onHireBean1 = new OnHireBean();
		
		Integer count = jdbcTemplate.queryForObject(OnHireQueryUtil.VOYAGE_CHECK, new Object[] { onHireBean.getVoyageId() }, Integer.class);
		onHireResultBean.setSuccess(false);
		
		if(count>0){
			
		String onHireId = jdbcTemplate.queryForObject(OnHireQueryUtil.GET_ONHIREID, new Object[] { onHireBean.getVoyageId() }, String.class);
		onHireBean1.setOnHireId(onHireId);
		onHireResultBean.setOnHireBean(onHireBean1);
		onHireResultBean.setSuccess(true);
		
		}

		return onHireResultBean;
	}

	@Override
	public List<SelectivityBean> getOtherPlanVoyagePort() {
		// TODO Auto-generated method stub
		List<SelectivityBean> voyageList = jdbcTemplate.query(OnHireQueryUtil.GET_OTHER_PLAN_VOYAGE_PORT, new Object[] { }, new BeanPropertyRowMapper<>(SelectivityBean.class));

		return voyageList;
	}

}
