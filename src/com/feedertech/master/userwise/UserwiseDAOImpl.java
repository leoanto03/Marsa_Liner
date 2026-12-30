package com.feedertech.master.userwise;

import java.sql.Types;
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
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class UserwiseDAOImpl implements UserwiseDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(UserwiseDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public List<UserwiseBean> getList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<UserwiseBean> lUserwiseBean = jdbcTemplate.query(UserwiseQueryUtil.sGetListValues, new BeanPropertyRowMapper<UserwiseBean>(
					UserwiseBean.class));
			try {
				UserwiseBean beanLog = new UserwiseBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			
			return lUserwiseBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public UserwiseResultBean getEmployee() {
		UserwiseResultBean resultBean = new UserwiseResultBean();
		List<UserwiseBean> employeeList = new ArrayList<UserwiseBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			employeeList = jdbcTemplate.query(UserwiseQueryUtil.sEmployeeDropDown, new BeanPropertyRowMapper<UserwiseBean>(UserwiseBean.class));
			resultBean.setEmployeeList(employeeList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public UserwiseResultBean getSector() {
		UserwiseResultBean resultBean = new UserwiseResultBean();
		List<UserwiseBean> sectorList = new ArrayList<UserwiseBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			sectorList = jdbcTemplate.query(UserwiseQueryUtil.sSectorDropDown, new BeanPropertyRowMapper<UserwiseBean>(UserwiseBean.class));
			resultBean.setSectorList(sectorList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List getPort() {
		List luserwiseBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserwiseQueryUtil.sPortDropDown);

			for (Map row : rows) {
				UserwiseBean bean = new UserwiseBean();
				bean.setPortId((String) row.get("port_code"));
				bean.setPortName((String) row.get("port_name"));
				luserwiseBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getEmployee", e);
		}
		return luserwiseBean;
	}

	@Override
	public boolean adduserwiseSector(UserwiseRowBean objuserwiseData) throws Exception {
		boolean isAdded = false;
		String port = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String employeeCode = objuserwiseData.getEmpId();

		List<UserwiseBean> objTableData = objuserwiseData.getUserwisesector();
		UserwiseBean port1 = new UserwiseBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<UserwiseBean> temp = objuserwiseData.getUserwisesector();
			for (int i = 0; i < objTableData.size(); i++) {
			
				int icnt = 1;
				String sectorId = (objTableData.get(i)).getSector();
				List<String> mulPort = (objTableData.get(i)).getMulPort();
				for (String str : mulPort) {
					if (mulPort.size() > icnt)
						port += str + ",";
					else
						port += str;
				
					icnt++;
				}
				port1.setEmployee(employeeCode);
				port1.setSector(sectorId);
				port1.setPort(port);
				objTableData.set(i,port1);
				String createdby = userDetails.getUserId();

				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { employeeCode, sectorId, port, createdby };
				int row = jdbcTemplate.update(UserwiseQueryUtil.Add_Userwise_Detail, params, types);
				UserLog userLog = userlogDao.userLogForInsert(objTableData.get(i), employeeCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objTableData.get(i), userLog, null);
				port="";
			}
			isAdded = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Userwise", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	@Override
	public boolean edituserwiseSector(UserwiseRowBean objuserwiseData) throws Exception {
		boolean isUpdated = false;
		int deleterow = 1;
		String employeeCode = objuserwiseData.getEmpId();
		List<UserwiseBean> objTableData = objuserwiseData.getUserwisesector();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserwiseRowBean objuserwiseRowBean = getEmployeeValues(employeeCode);
		try {
			UserwiseBean port1 = new UserwiseBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			deleterow = jdbcTemplate.update(UserwiseQueryUtil.DELETE_EMPLOYEE_INFO_UPDATE, employeeCode);
			UserLog userLog = userlogDao.userLogForDelete(objuserwiseRowBean.getUserwisesector(), employeeCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objuserwiseRowBean.getUserwisesector(), userLog, null);
			for (int i = 0; i < objTableData.size(); i++) {
				String port = "";
				int icnt = 1;
				String sectorId = (objTableData.get(i)).getSector();
				List<String> mulPort = (objTableData.get(i)).getMulPort();
				for (String str : mulPort) {

					if (mulPort.size() > icnt)
						port += str + ",";
					else
						port += str;
					icnt++;
				}
				port1.setEmployee(employeeCode);
				port1.setSector(sectorId);
				port1.setPort(port);
				objTableData.set(i,port1);
				String modifiedby = userDetails.getUserId();
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { employeeCode, sectorId, port, modifiedby };
				int row = jdbcTemplate.update(UserwiseQueryUtil.UPDATE_Userwise_Detail, params, types);
				UserLog userLog1 = userlogDao.userLogForInsert(objTableData.get(i), employeeCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objTableData.get(i), userLog1, null);
			}
			isUpdated = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_EDIT);
		}
		return isUpdated;
	}

	@Override
	public boolean deleteEmployeeInfo(UserwiseBean objEmployeeId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int row = 1;
		boolean isDeleted = false;
		String empId = objEmployeeId.getEmpId();
		String sectorId = objEmployeeId.getSectorCode();
		UserwiseRowBean objuserwiseRowBean = getEmployeeValues(empId);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			row = jdbcTemplate.update(UserwiseQueryUtil.DELETE_EMPLOYEE_INFO, empId, sectorId);
			UserLog userLog = userlogDao.userLogForDelete(objuserwiseRowBean.getUserwisesector(), empId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objuserwiseRowBean.getUserwisesector(), userLog, null);
			isDeleted = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Journal Voucher", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_DELETE);
		}

		return isDeleted;
	}

	@Override
	public UserwiseRowBean getEmployeeValues(String objEmpId) throws Exception {
		int val = 1;
		UserwiseRowBean objuserwiseRowBean = new UserwiseRowBean();
		List<UserwiseBean> objuserwiseDtl = new ArrayList<UserwiseBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(UserwiseQueryUtil.GET_Employee_Info + "'" + objEmpId + "'");
			for (Map row : rows) {
				UserwiseBean objBean = new UserwiseBean();
				objuserwiseRowBean.setEmployee(objEmpId);
				objBean.setSector((String) row.get("sector_id"));

				String empty = (String) row.get("port_id");

				String arrass[] = empty.split(",");
				List alresult = new ArrayList();
				for (int i = 0; i < arrass.length; i++) {
					alresult.add(arrass[i]);
				}
				objBean.setMulPort(alresult);

				objuserwiseDtl.add(objBean);
			}
			objuserwiseRowBean.setSuccess(true);
			objuserwiseRowBean.setUserwisesector(objuserwiseDtl);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_LIST);
		}
		return objuserwiseRowBean;
	}

	@Override
	public List<UserwiseBean> getEmployeeViewList(int limit, int offset, String employee) throws CustomException {

		UserwiseRowBean objuserwiseData = new UserwiseRowBean();
		List<UserwiseBean> temp = objuserwiseData.getUserwisesector();
		if (employee != null && !employee.isEmpty()) {

			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				int[] types = new int[] { Types.VARCHAR };
				Object[] params = new Object[] { employee };

				List<UserwiseBean> luserwiseViewBean = jdbcTemplate.query(UserwiseQueryUtil.sGetEmployeeViewDetail, params, types,
						new BeanPropertyRowMapper<UserwiseBean>(UserwiseBean.class));
				return luserwiseViewBean;
			} catch (DataAccessException e) {
				//LOGGER.error("Error in List", e);
				throw new CustomException(UserwiseMsgUtil.ERROR_LIST);
			}
		} else {
			return null;
		}
	}

	@Override
	public List<UserwiseBean> getEmployeeDeleteList(int limit, int offset, String employee) throws CustomException {

		UserwiseRowBean objuserwiseData = new UserwiseRowBean();
		List<UserwiseBean> temp = objuserwiseData.getUserwisesector();
		if (employee != null && !employee.isEmpty()) {

			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				int[] types = new int[] { Types.VARCHAR };
				Object[] params = new Object[] { employee };
				List<UserwiseBean> luserwiseDeleteBean = jdbcTemplate.query(UserwiseQueryUtil.sGetEmployeeDeleteDetail, params, types,
						new BeanPropertyRowMapper<UserwiseBean>(UserwiseBean.class));
				return luserwiseDeleteBean;
			} catch (DataAccessException e) {
				//LOGGER.error("Error in List", e);
				throw new CustomException(UserwiseMsgUtil.ERROR_LIST);
			}
		} else {
			return null;
		}
	}

	@Override
	public boolean deleteEmployee(String empId) throws CustomException,Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		UserwiseBean port1 = new UserwiseBean();
		try {
			UserwiseRowBean objuserwiseRowBean = getEmployeeValues(empId);
			List<UserwiseBean> objTableData = objuserwiseRowBean.getUserwisesector();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(UserwiseQueryUtil.sDeleteEmployee, empId);
			if (value != 0) {
				issucces = true;
				
			}
			for (int i = 0; i < objTableData.size(); i++) {
				String port = "";
				int icnt = 1;
				String sectorId = (objTableData.get(i)).getSector();
				List<String> mulPort = (objTableData.get(i)).getMulPort();
				for (String str : mulPort) {

					if (mulPort.size() > icnt)
						port += str + ",";
					else
						port += str;
					icnt++;
				}
				port1.setEmployee(empId);
				port1.setSector(sectorId);
				port1.setPort(port);
				objTableData.set(i,port1);
				UserLog userLog = userlogDao.userLogForDelete(objTableData.get(i), empId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(objTableData.get(i), userLog, null);
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

}
