package com.feedertech.master.employee.staffmaster;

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
import com.feedertech.master.user.UserDetail;

@Repository
public class StaffmasterDaoImpl implements StaffmasterDao{

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<StaffmasterBean> getList(int limit, int offset) throws Exception {
		List<StaffmasterBean> lDepartmentBean =null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lDepartmentBean = jdbcTemplate.query(StaffmasterQueryUtil.GetList,
					new BeanPropertyRowMapper<>(StaffmasterBean.class));
		
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lDepartmentBean;
	}

	@Override
	public boolean save(StaffmasterBean Bean) throws Exception {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		String empty = "";
		String companyName = "";
		String staffCode = "";
		
		int value = 0;	
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			companyName = jdbcTemplate.queryForObject(StaffmasterQueryUtil.companyName,String.class,Bean.getCompanyCode());
			
			staffCode = jdbcTemplate.queryForObject(StaffmasterQueryUtil.staffCode,String.class);
			
			value = jdbcTemplate.update(StaffmasterQueryUtil.save,companyName,Bean.getEmployeeCode(),Bean.getStaffName(),Bean.getDept(),Bean.getDept(),Bean.getDsgn(),Bean.getDoj(),staffCode,Bean.getCompanyCode(),Bean.getIsActive());
			issucces = true;
			UserLog userLog = userlogDao.userLogForInsert(Bean, staffCode, userDetails.getUserId());
			auditLogDao.auditLogForInsert(Bean, userLog, null);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;
			
			
			
	}
	
	

	@Override
	public boolean update(StaffmasterBean Bean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		String empty = "";
		String companyName = "";
		String departmentName = "";
		String designationName = "";
		int value = 0;	
		
		try {
			StaffmasterBean oldBean = edit(Bean.getStaffCode());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);			
			
			
			companyName = jdbcTemplate.queryForObject(StaffmasterQueryUtil.companyName,String.class,Bean.getCompanyCode());
			
			value = jdbcTemplate.update(StaffmasterQueryUtil.update,companyName,Bean.getEmployeeCode(),Bean.getStaffName(),Bean.getDept(),Bean.getDept(),Bean.getDsgn(),Bean.getDoj(),Bean.getCompanyCode(),Bean.getIsActive(),Bean.getStaffCode());
			issucces = true;
			
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, Bean, Bean.getStaffCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, Bean, userLog, null);
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public boolean delete(String rowId) throws Exception {
		
		boolean issucces = false;
		int value = 0;
		try{
			StaffmasterBean Bean = edit(rowId);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);			
			value = jdbcTemplate.update(StaffmasterQueryUtil.delete, rowId);
			issucces = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(Bean,rowId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(Bean, userLog, null);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public StaffmasterBean edit(String rowId) throws Exception {
		
		StaffmasterBean Bean = new StaffmasterBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Bean = jdbcTemplate.queryForObject(StaffmasterQueryUtil.Edit,new BeanPropertyRowMapper<>(StaffmasterBean.class),rowId);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return Bean;
	}

	@Override
	public List<StaffmasterBean> getcompanyCode() throws Exception {
		
		List<StaffmasterBean> lDepartmentBean =null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lDepartmentBean = jdbcTemplate.query(StaffmasterQueryUtil.companyList,
					new BeanPropertyRowMapper<>(StaffmasterBean.class));
		
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lDepartmentBean;
	}

	@Override
	public StaffmasterResultBean getDepartment() {
		
		StaffmasterResultBean resultBean = new StaffmasterResultBean();
		List<StaffmasterBean> departmentList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			departmentList = jdbcTemplate
					.query(StaffmasterQueryUtil.sDepartmentDropDown, new BeanPropertyRowMapper<>(StaffmasterBean.class));
			resultBean.setDepartmentList(departmentList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public StaffmasterResultBean getDesignation() {
		

		StaffmasterResultBean resultBean = new StaffmasterResultBean();
		List<StaffmasterBean> designationList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			designationList = jdbcTemplate.query(StaffmasterQueryUtil.sDesignationDropDown, new BeanPropertyRowMapper<>(
					StaffmasterBean.class));
			resultBean.setDesignationList(designationList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	
	}
	
	
	
	
}
