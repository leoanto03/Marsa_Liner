package com.feedertech.finance.controlscreen.claimapprovermapping;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterBean;

@Repository
public class claimApproverMappingDAOImpl implements claimApproverMappingDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(claimApproverMappingDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public claimApproverMappingBean getclaimApproverMappingList() {
		// TODO Auto-generated method stub
		claimApproverMappingBean clApproverMappingBean = new claimApproverMappingBean();
		List<claimApproverMappingBean> claimApproverMappingList = new ArrayList<>();
		try {
			claimApproverMappingList = jdbcTemplate.query(claimApproverMappingQueryUtil.CLAIM_APPROVER_MAIL_LIST, new BeanPropertyRowMapper<>(claimApproverMappingBean.class));
			clApproverMappingBean.setLclaimApproverMappingList(claimApproverMappingList);
			auditLogDao.auditLogForInsertList(new Object(), "F3616", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		return clApproverMappingBean;
	}

	@Override
	public List<SelectivityBean> approverMailList() {
		List<SelectivityBean> lapproverMailList = new ArrayList<>();
		try {
			lapproverMailList = jdbcTemplate.query(claimApproverMappingQueryUtil.APPROVER_MAIL_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lapproverMailList;
	}

	@Override
	public List<SelectivityBean> departmentList() {
		List<SelectivityBean> ldepartmentList = new ArrayList<>();

		try {

			ldepartmentList = jdbcTemplate.query(claimApproverMappingQueryUtil.DEPARTMENT_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ldepartmentList;
	}
	
	@Override
	public List<UserMasterBean> getUserList() throws Exception {
		List<UserMasterBean> lUserMasterBean = this.jdbcTemplate.query(claimApproverMappingQueryUtil.GET_USER_LIST, new BeanPropertyRowMapper<>(
				UserMasterBean.class));		
		return lUserMasterBean;
	}

	/*
	 * @Override public List<SelectivityBean> getEmpDtl(String empId) {
	 * List<SelectivityBean> lempList = new ArrayList<>();
	 * 
	 * try { System.out.println(empId); lempList =
	 * jdbcTemplate.query(claimApproverMappingQueryUtil.EMPLOYEE_LIST, new
	 * Object[] { empId }, new BeanPropertyRowMapper<>(SelectivityBean.class));
	 * System.out.println(lempList); } catch (Exception e) {
	 * e.printStackTrace(); } return lempList; }
	 */

	
	 @Override 
	 public claimApproverMappingBean getEmpDtl(String empId) {
	  
	 claimApproverMappingBean clApproverMappingBean = new claimApproverMappingBean(); 
	 List<claimApproverMappingBean> claimApproverMappingList = new ArrayList<>();
	 try {
	  
		 	//clApproverMappingBean =  jdbcTemplate.queryForObject(claimApproverMappingQueryUtil.EMPLOYEE_LIST, new Object[] { empId }, new BeanPropertyRowMapper<>(claimApproverMappingBean.class));
	  System.out.println(empId);
			claimApproverMappingList = jdbcTemplate.query(claimApproverMappingQueryUtil.EMPLOYEE_LIST, new Object[] { empId }, new BeanPropertyRowMapper<>(claimApproverMappingBean.class));
			clApproverMappingBean.setLclaimApproverMappingList(claimApproverMappingList);
	  
	  } catch (Exception e) { e.printStackTrace(); }
	  
	  return clApproverMappingBean;
	  
	  }
	 

	@Override
	public claimApproverMappingBean save(claimApproverMappingBean claimApproverMappingBean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		claimApproverMappingBean clApproverMappingBean = new claimApproverMappingBean();
		List<claimApproverMappingBean> claimApproverMappingList = new ArrayList<>();
		try {
			String apprMilid = "";
			
			
					
			/*
			 * apprMilid =
			 * "select count(*) from claim_approver_mapping where department = '"
			 * +claimApproverMappingBean.getDepartment()
			 * +"' and approver_emailid like " +
			 * " '"+claimApproverMappingBean.getApproverEmailId().trim()
			 * +"' and status = 'Y' and isActive = 'Y'";
			 */
			apprMilid = " select count(*) from claim_approver_mapping where department = '"+claimApproverMappingBean.getDepartment()+"' and approver_emailid like '"+claimApproverMappingBean.getApproverEmailId().trim()+"' and employeeId = '"+claimApproverMappingBean.getEmployee()+"' and approver_level = '"+claimApproverMappingBean.getApproverLevel()+"' and status = 'Y'";

			int chkDeprt = 0;
			   chkDeprt = jdbcTemplate.queryForInt(apprMilid);
			// chkDeprt = 0;
			if (chkDeprt == 0) {
				jdbcTemplate.update(claimApproverMappingQueryUtil.SAVE_APPROVER_MAIL_LIST,
						new Object[] { claimApproverMappingBean.getDepartment(), claimApproverMappingBean.getEmployee(), claimApproverMappingBean.getApproverLevel(),
								claimApproverMappingBean.getApproverEmailId(), userDetails.getUserId() });
				clApproverMappingBean.setSuccess(true);
			} else {
				clApproverMappingBean.setSuccess(false);
			}

			claimApproverMappingList = jdbcTemplate.query(claimApproverMappingQueryUtil.CLAIM_APPROVER_MAIL_LIST, new BeanPropertyRowMapper<>(claimApproverMappingBean.class));
			clApproverMappingBean.setLclaimApproverMappingList(claimApproverMappingList);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return clApproverMappingBean;

	}

	@Override
	public claimApproverMappingBean edit(claimApproverMappingBean claimApproverMappingBean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		claimApproverMappingBean clApproverMappingBean = new claimApproverMappingBean();
		List<claimApproverMappingBean> claimApproverMappingList = new ArrayList<>();
		try {

			int chkDeprt = 0;
			// chkDeprt =
			// jdbcTemplate.queryForInt(claimApproverMappingQueryUtil.CHECK_DEPARTMENT,
			// claimApproverMappingBean.getDepartment());

			if (chkDeprt == 0) {
				jdbcTemplate.update(claimApproverMappingQueryUtil.UPDATE_APPROVER_MAIL_LIST,
						new Object[] { claimApproverMappingBean.getDepartment(), claimApproverMappingBean.getEmployee(), claimApproverMappingBean.getApproverLevel(),
								claimApproverMappingBean.getApproverEmailId(), claimApproverMappingBean.getIsActive(), userDetails.getUserId(),
								claimApproverMappingBean.getClaimAppMapId() });
				clApproverMappingBean.setSuccess(true);
			} else {
				clApproverMappingBean.setSuccess(false);
			}

			claimApproverMappingList = jdbcTemplate.query(claimApproverMappingQueryUtil.CLAIM_APPROVER_MAIL_LIST, new BeanPropertyRowMapper<>(claimApproverMappingBean.class));
			clApproverMappingBean.setLclaimApproverMappingList(claimApproverMappingList);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return clApproverMappingBean;

	}

	@Override
	public claimApproverMappingBean delete(String claimApproverMappingId) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		claimApproverMappingBean clApproverMappingBean = new claimApproverMappingBean();
		List<claimApproverMappingBean> claimApproverMappingList = new ArrayList<>();
		try {

			jdbcTemplate.update(claimApproverMappingQueryUtil.DELETE_CLAIM_APPROVER_MAIL, new Object[] { userDetails.getUserId(), claimApproverMappingId });
			clApproverMappingBean.setSuccess(true);

			claimApproverMappingList = jdbcTemplate.query(claimApproverMappingQueryUtil.CLAIM_APPROVER_MAIL_LIST, new BeanPropertyRowMapper<>(claimApproverMappingBean.class));
			clApproverMappingBean.setLclaimApproverMappingList(claimApproverMappingList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return clApproverMappingBean;

	}

}
