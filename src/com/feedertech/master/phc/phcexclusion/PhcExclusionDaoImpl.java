package com.feedertech.master.phc.phcexclusion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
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
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.ErrorMessage;
import com.feedertech.master.user.UserDetail;

@Repository
public class PhcExclusionDaoImpl implements PhcExclusionDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PhcExclusionDaoImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<PhcExclusionBean> getList(int limit, int offset) throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<PhcExclusionBean> objbean = jdbcTemplate.query(PhcExclusionQueryUtil.GET_LIST, new BeanPropertyRowMapper<PhcExclusionBean>(PhcExclusionBean.class));
			try {
				PhcExclusionBean beanLog = new PhcExclusionBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			return objbean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public PhcExclusionResultBean portSeqList(String mlo) throws Exception {
		PhcExclusionResultBean resultBean = new PhcExclusionResultBean();
		try {
			resultBean.setPortSeqList(jdbcTemplate.query(PhcExclusionQueryUtil.GET_PORT_WITH_SEQ_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class),mlo));
		} catch (Exception e) {
			//LOGGER.error("Error in Port list", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return resultBean;
	}
	
	@Override
	public PhcExclusionResultBean updatephc(PhcExclusionBean objBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PhcExclusionResultBean resultBean = new PhcExclusionResultBean();
		resultBean.setSuccess(false);
		try {
			PhcExclusionBean oldObject = getAccountHeadValues(Integer.parseInt(objBean.getId()));
			String createdBy=userDetails.getUserId(); 
			int count = jdbcTemplate.queryForInt(PhcExclusionQueryUtil.CHECK_DATE_OVERLAP_UPDATE, new Object[] { objBean.getMloshtname(), objBean.getSectorName(),
					objBean.getFromDate(), objBean.getToDate(),Integer.parseInt(objBean.getId()) });
			if(count==0){
			jdbcTemplate.update(PhcExclusionQueryUtil.UPDATE_PHC, objBean.getMloshtname(), objBean.getSectorName(), objBean.getFromDate(), objBean.getToDate(),createdBy,
					Integer.parseInt(objBean.getId()));
			UserLog userLog = userlogDao.userLogForUpdate(oldObject, objBean,objBean.getId(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldObject, objBean, userLog, objBean.getId());
			resultBean.setSuccess(true);
			jdbcTemplate.update(PhcExclusionQueryUtil.DELETE_PHC_PORT_INCLUSION, Integer.parseInt(objBean.getId()));

			jdbcTemplate.update(PhcExclusionQueryUtil.INSERT_PHC_PORT_INCLUSION, new Object[] { Integer.parseInt(objBean.getId()),StringUtils.join(objBean.getInclusionPortList(), ",") });

			jdbcTemplate.update(PhcExclusionQueryUtil.DELETE_PHC_DTL, Integer.parseInt(objBean.getId()));
			 userLog = userlogDao.userLogForDelete(oldObject.getInclusionList(), objBean.getId(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldObject, userLog, objBean.getId());
			for(int i=0;i<objBean.getInclusionList().size();i++){
				jdbcTemplate.update(PhcExclusionQueryUtil.INSERT_PHC_DTL, new Object[] { Integer.parseInt(objBean.getId()),objBean.getInclusionList().get(i).getVesselCode(),StringUtils.join(objBean.getInclusionList().get(i).getVoyageId(), ",") });
				 userLog = userlogDao.userLogForInsert(objBean.getInclusionList().get(i), objBean.getId(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objBean.getInclusionList().get(i), userLog, null);
			}
			}else{
				resultBean.setSuccess(false);
				resultBean.setMessage("Date overlaps with previous exclusion detail");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update", e);
		}

		return resultBean;
	}

	@Override
	public BasicResultBean addphc(PhcExclusionBean objSubGroupAccountBean, String userId) throws Exception {
		BasicResultBean resultBean = new BasicResultBean();
		resultBean.setSuccess(false);
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			int count = jdbcTemplate.queryForInt(PhcExclusionQueryUtil.CHECK_DATE_OVERLAP, new Object[] { objSubGroupAccountBean.getMloshtname(), objSubGroupAccountBean.getSectorName(),
					objSubGroupAccountBean.getFromDate(), objSubGroupAccountBean.getToDate() });
			if(count==0){
			int iTemp = jdbcTemplate.queryForInt(PhcExclusionQueryUtil.INSERT_PHC, new Object[] { objSubGroupAccountBean.getMloshtname(), objSubGroupAccountBean.getSectorName(),
					objSubGroupAccountBean.getFromDate(), objSubGroupAccountBean.getToDate(),userId });
			jdbcTemplate.update(PhcExclusionQueryUtil.INSERT_PHC_PORT_INCLUSION, new Object[] { iTemp,StringUtils.join(objSubGroupAccountBean.getInclusionPortList(), ",") });

			if (iTemp > 0) {
				resultBean.setSuccess(true);
				UserLog userLog = userlogDao.userLogForInsert(objSubGroupAccountBean, objSubGroupAccountBean.getMloshtname(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objSubGroupAccountBean, userLog, null);
			}
			for(int i=0;i<objSubGroupAccountBean.getInclusionList().size();i++){
				jdbcTemplate.update(PhcExclusionQueryUtil.INSERT_PHC_DTL, new Object[] { iTemp,objSubGroupAccountBean.getInclusionList().get(i).getVesselCode(),StringUtils.join(objSubGroupAccountBean.getInclusionList().get(i).getVoyageId(), ",") });
				UserLog userLog = userlogDao.userLogForInsert(objSubGroupAccountBean.getInclusionList().get(i), iTemp+"", userId);
				auditLogDao.auditLogForInsert(objSubGroupAccountBean.getInclusionList().get(i), userLog, null);
			}
			}else{
				resultBean.setSuccess(false);
				resultBean.setMessage("Date overlaps with previous exclusion detail");
			}
		} catch (Exception e) {
			//LOGGER.error("Error in add ", e);
		}
		return resultBean;
	}

	@Override
	public PhcExclusionBean getAccountHeadValues(int id) throws Exception {
		try {
			System.out.println(id);
			PhcExclusionBean accountHeadMasterBean = jdbcTemplate.queryForObject(PhcExclusionQueryUtil.EDIT_PHC, new Object[] { id }, new BeanPropertyRowMapper<PhcExclusionBean>(
					PhcExclusionBean.class));
			accountHeadMasterBean.setInclusionPortList(jdbcTemplate.queryForList(PhcExclusionQueryUtil.EDIT_INCLUSION_PORT_LIST,String.class,id));
//			accountHeadMasterBean.setInclusionPortList(jdbcTemplate.query(PhcExclusionQueryUtil.EDIT_INCLUSION_PORT_LIST, new BeanPropertyRowMapper<String>(String.class),id));
			try{
				accountHeadMasterBean.setInclusionList(jdbcTemplate.query(PhcExclusionQueryUtil.GET_DTL_LIST, new BeanPropertyRowMapper<PhcInclusionBean>(PhcInclusionBean.class),id));
				for(int i=0;i<accountHeadMasterBean.getInclusionList().size();i++){
					String replace = accountHeadMasterBean.getInclusionList().get(i).getVoyageId().toString().replace("[","");
					String replace1 = replace.replace("]","");
					accountHeadMasterBean.getInclusionList().get(i).setVoyageId(new ArrayList<String>(Arrays.asList(replace1.split(","))));
				}
				}catch(Exception e){
					e.printStackTrace();
			}
			return accountHeadMasterBean;
		} catch (DataAccessException e) {
			throw new CustomException("Error in getting phc values");
		}
	}

	@Override
	public boolean deletephc(int id) throws Exception {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			PhcExclusionBean oldObject = getAccountHeadValues(id);
			jdbcTemplate.update(PhcExclusionQueryUtil.DELETE_PHC_DTL, id);
			jdbcTemplate.update(PhcExclusionQueryUtil.DELETE_PHC_PORT_INCLUSION,id);
			jdbcTemplate.update(PhcExclusionQueryUtil.DELETE_PHC, id);
			UserLog userLog = userlogDao.userLogForDelete(oldObject, id+"", userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldObject, userLog, id+"");
			return true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in delete", e);
			throw new CustomException(ErrorMessage.ERROR_DELETE);
		}
	}

}
