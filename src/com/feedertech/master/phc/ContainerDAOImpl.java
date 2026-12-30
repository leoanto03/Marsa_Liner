package com.feedertech.master.phc;

import java.math.BigInteger;
import java.sql.Types;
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
import com.feedertech.master.costcentre.CostcentreDAOImpl;
import com.feedertech.master.user.UserDetail;

@Repository
public class ContainerDAOImpl implements ContainerDAO {

	@Autowired
	DataSource dataSource;
	

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(CostcentreDAOImpl.class);

	@Override
	public List<ContainerBean> getContainerList(int limit, int offset) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<ContainerBean> lContainerBean = jdbcTemplate.query(PhcQueryUtil.ContianerValue, new BeanPropertyRowMapper<ContainerBean>(ContainerBean.class));
		
		try {
			ContainerBean beanLog = new ContainerBean();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		// System.out.println("Outttttttttttttttttttttttt" +
		// lContainerBean.size());
		return lContainerBean;
	}

	@Override
	public boolean addContainer(ContainerBean objContainerBean) throws Exception {
		// TODO Auto-generated method stub
		boolean issucces = false;
		BigInteger con_Id = new BigInteger("123");
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			con_Id = jdbcTemplate.queryForObject(PhcQueryUtil.containerIdValue, BigInteger.class);
			/*BigInteger p = new BigInteger(Integer.parseInt(con_Id));
			int con_id = Integer.parseInt(con_Id);*/
			String container_id = String.valueOf(con_Id);	
			int[] types = new int[] { Types.INTEGER, Types.VARCHAR, Types.BIGINT, Types.VARCHAR };
			Object[] params = new Object[] { con_Id, objContainerBean.getContainerType(), objContainerBean.getContainerGroupId(), objContainerBean.getContainerDescription() };
			value = jdbcTemplate.update(PhcQueryUtil.sInsertContainerDeatils, params, types);
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objContainerBean,container_id , userDetails.getUserId());
				auditLogDao.auditLogForInsert(objContainerBean, userLog, null);
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean deleteContainer(String contId) throws Exception {
		boolean issucces = false;
		int value = 0;
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int container =  Integer.parseInt(contId);
			ContainerBean objContainerBean = getoldData(container);

			value = jdbcTemplate.update(PhcQueryUtil.deleteValue, Integer.parseInt(contId));
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objContainerBean, contId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(objContainerBean, userLog, null);
				
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return issucces;
	}

	@Override
	public boolean updateContainer(ContainerBean objContainerBean) throws Exception {
		// TODO Auto-generated method stub
		boolean issucces = false;
		int value = 0;
		String getConId="";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int contTypeIdi = objContainerBean.getContainerTypeId();
			String contTypeId = String.valueOf(contTypeIdi);
			objContainerBean.setContainerTypeId(contTypeIdi);
			ContainerBean objContainerBeanOld = getoldData(objContainerBean.getContainerTypeId());
			getConId = Integer.toString(objContainerBean.getContainerTypeId());
			int[] types = new int[] { Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.INTEGER };
			Object[] params = new Object[] { objContainerBean.getContainerType(), objContainerBean.getContainerGroupId(), objContainerBean.getContainerDescription(), objContainerBean.getContainerTypeId() };
			//jdbcTemplate.update(PhcQueryUtil.UpdateValue, params, types);
			value = jdbcTemplate.queryForInt(PhcQueryUtil.UpdateValue, new Object[] { objContainerBean.getContainerType(),objContainerBean.getContainerGroupId(),objContainerBean.getContainerDescription(),objContainerBean.getContainerTypeId()});
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objContainerBeanOld, objContainerBean, contTypeId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objContainerBeanOld, objContainerBean, userLog, null);
				
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return issucces;
	}
	public ContainerBean getoldData(int contId) throws CustomException {
		try {
			
			ContainerBean obj = jdbcTemplate.queryForObject(PhcQueryUtil.audit, new Object[] { contId },
					new BeanPropertyRowMapper<ContainerBean>(ContainerBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}
}
