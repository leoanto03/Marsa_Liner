package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.feedertech.master.user.UserDetail;

@Repository
public class SurveyorReportEntryDAOImpl implements SurveyorReportEntryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SurveyorReportEntryDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<SurveyorReportEntryBean> saveSurveyEntryData(SurveyorReportEntryBean objSurveyorEntryBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SurveyorReportEntryBean> alList = new ArrayList<SurveyorReportEntryBean>();
		boolean isSuccess = false;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			String sSurveyorREntryNo = generateSurveyEntryNumber();

			objSurveyorEntryBean.setSurveyorEntryNo(sSurveyorREntryNo);

			int iSaveHdr = jdbcTemplate.update(
					SurveyorReportEntryQueryUtil.SAVE_SR_ENTRY_HDR,
					new Object[] { objSurveyorEntryBean.getSurveyorEntryNo(), objSurveyorEntryBean.getSurveyorDate(), userId,
							objSurveyorEntryBean.getBunkerConfNo() });

			if (iSaveHdr > 0){
				UserLog userLog = userlogDao.userLogForInsert(objSurveyorEntryBean, sSurveyorREntryNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objSurveyorEntryBean, userLog, null);
				isSuccess = saveSurveyReportEntryDetailData(objSurveyorEntryBean);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Surveyor Report Entry Records!", e);
		}

		alList.add(objSurveyorEntryBean);

		return alList;
	}

	private String generateSurveyEntryNumber() {

		String srEntryNo = "";
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SurveyorReportEntryQueryUtil.AUTO_GEN_SR_ENTRY_NO, new Object[] { "SE00001",
					"SE" });
			for (Map row : rows) {
				srEntryNo = (String) row.get("SURVEYOR_ENTRY_CODE");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate SURVEYOR ENTRY CODE", e);
		}
		return srEntryNo;
	}

	private boolean saveSurveyReportEntryDetailData(SurveyorReportEntryBean objSurveyorEntryBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		for (SurveyorReportEntryDetailBean objDetailBean : objSurveyorEntryBean.getSrtables()) {

			int iSaveDtl = jdbcTemplate.update(SurveyorReportEntryQueryUtil.SAVE_SR_ENTRY_DTL,
					new Object[] { objSurveyorEntryBean.getSurveyorEntryNo(), objDetailBean.getFueltype(), objDetailBean.getNominated(),
							objDetailBean.getAsPerBDN(), objDetailBean.getAsPerSurveyor(), objDetailBean.getSupplyDate() });

			if (iSaveDtl > 0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(objDetailBean, objSurveyorEntryBean.getSurveyorEntryNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objDetailBean, userLog, null);
			}
		}

		return isSuccess;
	}

	@Override
	public List<SurveyorReportEntryBean> getSurveyorReportEntryHdrList(int limit, int offset) {
		List<SurveyorReportEntryBean> lList = new ArrayList<SurveyorReportEntryBean>();

		try {

			lList = jdbcTemplate.query(SurveyorReportEntryQueryUtil.GET_SURVEYREPORT_ENTRY_HDR_LIST,
					new BeanPropertyRowMapper<SurveyorReportEntryBean>(SurveyorReportEntryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		try {
			SurveyorReportEntryBean beanLog = new SurveyorReportEntryBean();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lList;
	}

	@Override
	public SurveyorReportEntryBean getSurveyReportEntryDetailforEdit(String surveyorEntryNo) {
		SurveyorReportEntryBean objSREntryBean = new SurveyorReportEntryBean();
		List<SurveyorReportEntryDetailBean> lDetailList = new ArrayList<SurveyorReportEntryDetailBean>();
		try {
			objSREntryBean = jdbcTemplate.queryForObject(SurveyorReportEntryQueryUtil.GET_SR_ENTRY_HDR, new Object[] { surveyorEntryNo },
					new BeanPropertyRowMapper<SurveyorReportEntryBean>(SurveyorReportEntryBean.class));

			lDetailList = jdbcTemplate.query(SurveyorReportEntryQueryUtil.GET_SR_ENTRY_DTL, new Object[] { surveyorEntryNo },
					new BeanPropertyRowMapper<SurveyorReportEntryDetailBean>(SurveyorReportEntryDetailBean.class));

			objSREntryBean.setSrtables(lDetailList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Survey Report Entry Detail for Edit List", e);
		}

		return objSREntryBean;
	}

	@Override
	public List<SurveyorReportEntryBean> updateSurveyEntryData(SurveyorReportEntryBean objSurveyorEntryBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SurveyorReportEntryBean> alList = new ArrayList<SurveyorReportEntryBean>();
		boolean isSuccess = false;
		try {
			SurveyorReportEntryBean oldSurveyorReportEntryBean = getSurveyReportEntryDetailforEdit(objSurveyorEntryBean.getSurveyorEntryNo());
			List<SurveyorReportEntryDetailBean> oldDetail = oldSurveyorReportEntryBean.getSrtables();
			int iUpdHdr = jdbcTemplate.update(
					SurveyorReportEntryQueryUtil.UPDATE_SR_ENTRY_HDR,
					new Object[] { objSurveyorEntryBean.getBunkerConfNo(), objSurveyorEntryBean.getSurveyorDate(), userId,
							objSurveyorEntryBean.getSurveyorEntryNo() });

			if (iUpdHdr > 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldSurveyorReportEntryBean, objSurveyorEntryBean, objSurveyorEntryBean.getSurveyorEntryNo(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldSurveyorReportEntryBean, objSurveyorEntryBean, userLog, null);
				jdbcTemplate.update(SurveyorReportEntryQueryUtil.DELETE_SR_ENTRY_DTL, new Object[] { objSurveyorEntryBean.getSurveyorEntryNo() });
				for(SurveyorReportEntryDetailBean bean : oldDetail){
					UserLog userLog1 = userlogDao.userLogForDelete(bean, objSurveyorEntryBean.getSurveyorEntryNo(), userDetails.getUserId());
					auditLogDao.auditLogForDelete(bean, userLog1, null);
				}
				isSuccess = saveSurveyReportEntryDetailData(objSurveyorEntryBean);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Surveyor Report Entry Records!", e);
		}

		alList.add(objSurveyorEntryBean);

		return alList;
	}

	private boolean updateSurveyReportEntryDetailData(SurveyorReportEntryBean objSurveyorEntryBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		SurveyorReportEntryBean oldSurveyorReportEntryBean = getSurveyReportEntryDetailforEdit(objSurveyorEntryBean.getSurveyorEntryNo());
		List<SurveyorReportEntryDetailBean> oldDetail = oldSurveyorReportEntryBean.getSrtables();
		List<SurveyorReportEntryDetailBean> alDtlList = objSurveyorEntryBean.getSrtables();
		for (SurveyorReportEntryDetailBean objDetailBean : alDtlList) {
			if (objDetailBean.getSurveyorEntryNo() != null) {
				System.out.println("UPDATE::::::::::::" + objSurveyorEntryBean.getSurveyorEntryNo());
				int iUpdDtl = jdbcTemplate.update(
						SurveyorReportEntryQueryUtil.UPDATE_SR_ENTRY_DTL,
						new Object[] { objDetailBean.getFueltype(), objDetailBean.getNominated(), objDetailBean.getAsPerSurveyor(),
								objDetailBean.getSupplyDate(), objSurveyorEntryBean.getSurveyorEntryNo() });

				if (iUpdDtl > 0){
					isSuccess = true;
					for(SurveyorReportEntryDetailBean bean : oldDetail){
						if(bean.getSurveyorEntryNo() == objDetailBean.getSurveyorEntryNo()){
							UserLog userLog = userlogDao.userLogForUpdate(bean, objDetailBean, objSurveyorEntryBean.getSurveyorEntryNo(), userDetails.getUserId());
							auditLogDao.auditLogForUpdate(bean, objDetailBean, userLog, null);
						}
					}
				}
			} else {
				System.out.println("SAVE::::::::::::" + objSurveyorEntryBean.getSurveyorEntryNo());
				int iSaveDtl = jdbcTemplate.update(SurveyorReportEntryQueryUtil.SAVE_SR_ENTRY_DTL,
						new Object[] { objSurveyorEntryBean.getSurveyorEntryNo(), objDetailBean.getFueltype(), objDetailBean.getNominated(),
								objDetailBean.getAsPerSurveyor(), objDetailBean.getSupplyDate() });

				if (iSaveDtl > 0){
					isSuccess = true;
					UserLog userLog = userlogDao.userLogForInsert(objDetailBean, objSurveyorEntryBean.getSurveyorEntryNo(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objDetailBean, userLog, null);
				}
			}

		}

		return isSuccess;
	}

	@Override
	public boolean deleteSRDatas(String surveyorEntryNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SurveyorReportEntryBean objSREntryBean = new SurveyorReportEntryBean();
		boolean isSuccess = true;
		try {
			SurveyorReportEntryBean oldSurveyorReportEntryBean = getSurveyReportEntryDetailforEdit(surveyorEntryNo);
			List<SurveyorReportEntryDetailBean> oldDetail = oldSurveyorReportEntryBean.getSrtables();
			int iDelDtl = jdbcTemplate.update(SurveyorReportEntryQueryUtil.DELETE_SR_ENTRY_DTL, new Object[] { surveyorEntryNo });
			int iDelHdr = jdbcTemplate.update(SurveyorReportEntryQueryUtil.DELETE_SR_ENTRY_HDR, new Object[] { surveyorEntryNo });

			if (iDelHdr > 0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForDelete(oldSurveyorReportEntryBean, surveyorEntryNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldSurveyorReportEntryBean, userLog, null);
				for(SurveyorReportEntryDetailBean bean : oldDetail){
					UserLog userLog1 = userlogDao.userLogForDelete(bean, surveyorEntryNo, userDetails.getUserId());
					auditLogDao.auditLogForDelete(bean, userLog1, null);
				}
			}

		} catch (Exception e) {
			isSuccess = false;
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public List<SelectivityBean> getArrangedBunkerConfirmList() {
		List<SelectivityBean> lList = new ArrayList<SelectivityBean>();
		try {
			lList = jdbcTemplate.query(SurveyorReportEntryQueryUtil.GET_ARRANGED_BUNKER_CONF_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GetlAttributeList", e);
		}
		return lList;
	}

	@Override
	public SurveyorReportEntryBean getBunkerConfirmDetails(String bunkerConfNo) {
		List<SurveyorReportEntryDetailBean> lList = new ArrayList<SurveyorReportEntryDetailBean>();
		SurveyorReportEntryBean objSurveyorBean = new SurveyorReportEntryBean();
		try {
			objSurveyorBean = jdbcTemplate.queryForObject(SurveyorReportEntryQueryUtil.GET_BUNK_CONF_DETAILS_HDR,
					new BeanPropertyRowMapper<SurveyorReportEntryBean>(SurveyorReportEntryBean.class), new Object[] { bunkerConfNo });

			lList = jdbcTemplate.query(SurveyorReportEntryQueryUtil.GET_BUNK_CONF_DETAILS_DTL,
					new BeanPropertyRowMapper<SurveyorReportEntryDetailBean>(SurveyorReportEntryDetailBean.class), new Object[] { bunkerConfNo });
			objSurveyorBean.setSrtables(lList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getBunkerConfirmDetails", e);
		}
		return objSurveyorBean;
	}
}
