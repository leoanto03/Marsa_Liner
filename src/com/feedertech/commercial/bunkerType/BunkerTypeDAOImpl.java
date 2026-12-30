package com.feedertech.commercial.bunkerType;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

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
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class BunkerTypeDAOImpl implements BunkerTypeDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerTypeDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<BunkerTypeBean> getBunkerList() throws CustomException {

		List<BunkerTypeBean> bunkerList = new ArrayList<>();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			bunkerList = jdbcTemplate.query(BunkerTypeQueryUtil.GETBUNKERLIST, new BeanPropertyRowMapper<>(BunkerTypeBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		try {
			auditLogDao.auditLogForInsertList("","F0129","bunker_type","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return bunkerList;
	}

	@Override
	public boolean addBunkerType(BunkerTypeBean objBunkerbean) throws CustomException {

		boolean success = false;
		int value;
		String getBunkerTypeAutoIncrement;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			getBunkerTypeAutoIncrement = jdbcTemplate.queryForObject(BunkerTypeQueryUtil.GET_ID,
					String.class);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] {getBunkerTypeAutoIncrement,objBunkerbean.getBunkerDescription(), objBunkerbean.getActiveFlag() };

			value = jdbcTemplate.update(BunkerTypeQueryUtil.ADDBUNKERTYPE, params, types);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			System.out.println("getBunkerTypeAutoIncrement"+getBunkerTypeAutoIncrement);
			objBunkerbean.setBunkerId(getBunkerTypeAutoIncrement);
		

			if (value != 0) {
				success = true;
				UserLog userLog = userlogDao.userLogForInsert(objBunkerbean, objBunkerbean.getBunkerId(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objBunkerbean, userLog, null);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}

		return success;
	}

	@Override
	public boolean updateBunkerType(BunkerTypeBean objBunkerbean) throws CustomException {

		boolean success = false;
		int value;
		String getBunkerTypeAutoIncrement;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String bunkerId = objBunkerbean.getBunkerId();
			BunkerTypeBean objBunkerOld = getBunkerDetail(bunkerId);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objBunkerbean.getBunkerDescription(), objBunkerbean.getActiveFlag(), objBunkerbean.getBunkerId() };
			value = jdbcTemplate.update(BunkerTypeQueryUtil.UPDATEBUNKERTYPE, params, types);
			

			if (value != 0) {
				success = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objBunkerOld, objBunkerbean, objBunkerbean.getBunkerId(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objBunkerOld, objBunkerbean, userLog, null);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}

		return success;
	}

	/*bunkerId = jdbcTemplate.query(BunkerTypeQueryUtil.GETBUNKERLIST, new BeanPropertyRowMapper<BunkerTypeBean>(BunkerTypeBean.class));*/


	public BunkerTypeBean getBunkerDetail(String bunkerId) throws CustomException {
		BunkerTypeBean	objBean ;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			 objBean = jdbcTemplate.queryForObject(BunkerTypeQueryUtil.GETBUNKERLIST_OLD, new Object[] { bunkerId },
					new BeanPropertyRowMapper<>(BunkerTypeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting currency");
		}
		return objBean;
	}

	@Override
	public boolean deleteBunker(String bunker_id) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			BunkerTypeBean objBean = getBunkerDetail(bunker_id);
			value = jdbcTemplate.update(BunkerTypeQueryUtil.DELETEBUNKERTYPE, bunker_id);
	
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objBean, objBean.getBunkerId(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(objBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean checkBunker(BunkerTypeBean bunker_type) throws CustomException {

		boolean issucces = false;
		int value;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.queryForInt(BunkerTypeQueryUtil.SELECTBUNKERTYP, bunker_type.getBunkerDescription());

			if (value != 0) {
				issucces = true;
			} else {
				issucces = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean checkBunkerup(BunkerTypeBean bunker_type) throws CustomException {

		boolean issucces = false;
		int value;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.queryForInt(BunkerTypeQueryUtil.SELECTBUNKERTYPUP, bunker_type.getBunkerDescription(), bunker_type.getBunkerId());

			if (value != 0) {
				issucces = true;
			} else {
				issucces = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean deleteBunkerall(String[] bunkerId) throws CustomException {

		boolean issucces = false;
		int value = 0;
		for (String bunker_id : bunkerId) {
			try {

//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				value = jdbcTemplate.update(BunkerTypeQueryUtil.UPDATEBUNKERTYPES, bunker_id);

				if (value != 0) {

					issucces = true;
				}
			} catch (DataAccessException e) {
				//LOGGER.error("Error in addCodeStandard", e);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}

		}
		return issucces;
	}
}
