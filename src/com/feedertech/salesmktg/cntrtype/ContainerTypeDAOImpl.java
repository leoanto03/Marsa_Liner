package com.feedertech.salesmktg.cntrtype;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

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
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class ContainerTypeDAOImpl implements ContainerTypeDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ContainerTypeController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	@Override
	public List<ContainerType> getContainerRequestList(int limit, int offset) {

		List<ContainerType> lContainerRequest = new ArrayList<ContainerType>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		lContainerRequest = jdbcTemplate.query(ControllerTypeQueryUtil.GETCONTAINERREQUEST, new BeanPropertyRowMapper<ContainerType>(ContainerType.class));

		try {
			ContainerType beanLog = new ContainerType();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return lContainerRequest;
	}

	@Override
	public boolean addContainer(ContainerType objcontainerType) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int  contIdi = getcontId();
			String contId = String.valueOf(contIdi);
			int[] types = new int[] {Types.BIGINT, Types.VARCHAR, Types.BIGINT, Types.VARCHAR };
			Object[] params = new Object[] {contId, objcontainerType.getContainer_type(), objcontainerType.getGroup_id(), objcontainerType.getDescription() };

			value = jdbcTemplate.update(ControllerTypeQueryUtil.INSERTCONTAINERTYPE, params, types);
			System.out.println("value +++++++++++++++++++++++++++++" + contId);
					
				UserLog userLog = userlogDao.userLogForInsert(objcontainerType, contId, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objcontainerType, userLog, null);
				issucces = true;
	

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;

	}

	private int getcontId() {
		int prCode = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			prCode = jdbcTemplate.queryForObject(ControllerTypeQueryUtil.getId, Integer.class);
			System.out.println("prCode++++++++++++++++" +prCode);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in FY_CODE Generation", e);
		}
		return prCode;
	}

	@Override
	public boolean updateContainer(ContainerType objcontainerType) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR, Types.BIGINT, Types.VARCHAR, Types.BIGINT };
			Object[] params = new Object[] { objcontainerType.getContainer_type(), objcontainerType.getGroup_id(), objcontainerType.getDescription(), objcontainerType.getContainer_type_id() };
			int contTypeIdi = objcontainerType.getContainer_type_id();
			String contTypeId = String.valueOf(contTypeIdi);
			ContainerType oldData = getoldData(contTypeIdi);
			value = jdbcTemplate.update(ControllerTypeQueryUtil.UPDATECONTAINERTYPE, params, types);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(oldData, objcontainerType, contTypeId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldData, objcontainerType, userLog, null);
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;

	}

	
	public ContainerType getoldData(int contTypeIdi) throws CustomException {
		try {
			System.out.println("contTypeIdi"+contTypeIdi);
			ContainerType obj = jdbcTemplate.queryForObject(ControllerTypeQueryUtil.audit, new Object[] { contTypeIdi },
					new BeanPropertyRowMapper<ContainerType>(ContainerType.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}

	@Override
	public boolean deleteContainer(String containerID) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int container =  Integer.parseInt(containerID);
			ContainerType objOld = getoldData(container);
			value = jdbcTemplate.update(ControllerTypeQueryUtil.DELETECONTAINERTYP, container);
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objOld, containerID, userDetails.getUserId());
				auditLogDao.auditLogForDelete(objOld, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;

	}

	@Override
	public boolean checkContainer(ContainerType containerType) throws CustomException {

		boolean issucces = false;
		int value;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.queryForInt(ControllerTypeQueryUtil.SELECTCONTAINERTYP, containerType.getContainer_type(), containerType.getContainer_type_id());

			if (value != 0) {
				System.out.println("a" + value);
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

}