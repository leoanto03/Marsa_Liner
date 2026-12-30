package com.feedertech.master.lead;

import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.customer.CustomerMasterCommDetail;
import com.feedertech.finance.controlscreen.customer.CustomerMasterQueryUtil;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class LeadMasterDaoImpl implements LeadMasterDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(LeadMasterDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<LeadMaster> getLeadList(int limit, int offset) throws CustomException {
		try {
			List<LeadMaster> leadMasterBean = jdbcTemplate.query(LeadMasterQueryUtil.GET_LEAD_LIST, new BeanPropertyRowMapper<LeadMaster>(
					LeadMaster.class));
			return leadMasterBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}

	}

	@Override
	public boolean checkLeadExist(LeadMaster leadMaster) throws Exception {
		boolean isDuplicate = false;

		try {

			if (!leadMaster.isEdit()) {

				int i = jdbcTemplate.queryForObject(LeadMasterQueryUtil.CHECK_LEAD_SHORTNAME, new Object[] { leadMaster.getLeadShortName(),
						leadMaster.getLeadShortName() }, Integer.class);
				if (i > 0) {
					isDuplicate = true;
				} else {
					isDuplicate = false;
				}
			} else {

				int i = jdbcTemplate.queryForObject(LeadMasterQueryUtil.CHECK_LEAD_SHORTNAME_FORUPDATE, new Object[] { leadMaster.getLeadShortName(),
						leadMaster.getLeadId(), leadMaster.getLeadShortName() }, Integer.class);
				if (i > 0) {
					isDuplicate = true;
				} else {
					isDuplicate = false;
				}

			}
		} catch (DataAccessException e) {
			isDuplicate = false;
			//LOGGER.error("Error in checkCustomerExist", e);
			throw new CustomException(CommonMsgUtil.ERROR_CHECK_DUP);

		}

		return isDuplicate;
	}

	@Override
	public boolean saveLead(LeadMaster leadMaster) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issuccess = false;
		String countryName = "";
		if (leadMaster.getLeadId() == 0) {
			try {
				Integer value = 0;
				if (leadMaster.getCountryName() != null && !leadMaster.getCountryName().isEmpty()) {
					Object[] paramsCountry = new Object[] { leadMaster.getCountryName() };
					int[] typesCountry = new int[] { Types.VARCHAR };
					countryName = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GET_COUNTRY_NAME, paramsCountry, typesCountry, String.class);
				}

				String userId = "E111";

				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { leadMaster.getLeadName(), leadMaster.getAddress(), leadMaster.getAddress1() + countryName,
						leadMaster.getCountryName(), leadMaster.getFaxNo(), leadMaster.getTelexNum(), leadMaster.getEmail(),
						leadMaster.getCurrency(), leadMaster.getLeadShortName(), userId, leadMaster.getCity(), leadMaster.getArea() };

				value = jdbcTemplate.queryForInt(LeadMasterQueryUtil.INSERT_LEAD, params, types);
				if (value != 0) {
					
					UserLog userLog = userlogDao.userLogForInsert(leadMaster, value.toString(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(leadMaster, userLog, null);
					issuccess = true;
				}

				int leadId = jdbcTemplate.queryForObject(LeadMasterQueryUtil.GET_LEAD_ID,
						new Object[] { leadMaster.getLeadName(), leadMaster.getTelexNum(), leadMaster.getEmail(), leadMaster.getLeadShortName() },
						Integer.class);
				int[] typesleadDtl = new int[] { Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER };
				if (leadMaster.getLeadVoyageList() != null) {
					for (LeadMasterDtlBean leadDtlBean : leadMaster.getLeadVoyageList()) {
						Object[] leadDtlParams = new Object[] { leadId, leadDtlBean.getPolCode(), leadDtlBean.getPodCode(),
								leadDtlBean.getPayerCode(), leadDtlBean.getEmail().toUpperCase(), leadId };
						if (!(leadDtlBean.getPolCode().equals("01"))) {
							value = jdbcTemplate.queryForInt(LeadMasterQueryUtil.INSERT_LEAD_DTL, leadDtlParams, typesleadDtl);
							UserLog userLog = userlogDao.userLogForInsert(leadDtlBean, value.toString(), userDetails.getUserId());
							auditLogDao.auditLogForInsert(leadDtlBean, userLog, null);
						}
					}
				}
				// leadMaster.setCountryName(leadMaster.getCountryName() +
				// countryName);
			} catch (Exception ae) {
				//LOGGER.error("Error in add", ae);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
		} else {
			issuccess = updateLead(leadMaster);
		}
		return issuccess;
	}

	@Override
	public LeadMaster editLead(int leadId) throws Exception {
		LeadMaster leadMaster = new LeadMaster();

		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { leadId };
			leadMaster = jdbcTemplate.queryForObject(LeadMasterQueryUtil.SELECT_LEAD, new BeanPropertyRowMapper<LeadMaster>(LeadMaster.class), leadId);
			leadMaster.setEdit(true);
			leadMaster = getLeadDtl(leadMaster);
			leadMaster.setLeadMasterCommDetails(getLeadCommDetail(leadMaster.getLeadId()).getLeadMasterCommDetails());
			System.out.println("LeadMasterBean  " + leadMaster.getLeadName());
		} catch (Exception ex) {
			//LOGGER.error("Error in Delete", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}

		return leadMaster;
	}
	
	@Override
	public LeadMaster getLeadCommDetail(int leadId) {
		LeadMaster leadMaster = new LeadMaster();
		int[] types = new int[] { Types.INTEGER, Types.INTEGER };
		Object[] params = new Object[] { leadId, leadId };
		List<LeadMasterCommDetail> leadMasterCommDetails = jdbcTemplate.query(LeadMasterQueryUtil.SELECT_LEAD_COMM_DETAIL, params, types,
				new BeanPropertyRowMapper<LeadMasterCommDetail>(LeadMasterCommDetail.class));

		leadMaster.setLeadMasterCommDetails(leadMasterCommDetails);
		return leadMaster;
	}
	
	public boolean updateLead(LeadMaster leadMaster) throws CustomException,Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		Integer value = 0;
		Integer leadId = 0;
		String userId = userDetails.getUserId();
		leadId = leadMaster.getLeadId();
		LeadMaster oldLeadMaster = editLead(leadId);
		try {
			boolean isDeleted = deleteLeadDtl(leadId);
			System.out.println("isDeleted" + isDeleted);

			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER };

			Object[] params = new Object[] { leadMaster.getLeadName(), leadMaster.getAddress(), leadMaster.getAddress1(),
					leadMaster.getCountryName(), leadMaster.getFaxNo(), leadMaster.getTelexNum(), leadMaster.getEmail(), leadMaster.getCurrency(),
					leadMaster.getLeadShortName(), userId, leadMaster.getCity(), leadMaster.getArea(), leadMaster.getLeadStatus(), leadId };

			value = jdbcTemplate.update(LeadMasterQueryUtil.UPDATE_LEAD_QUERY, params, types);
			System.out.println("Update Value" + value);
			if (value != 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldLeadMaster, leadMaster, leadId.toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldLeadMaster, leadMaster, userLog, null);
				issucces = true;
			}
			if (leadMaster.getLeadVoyageList() != null) {
				int[] typesLeadtDtl = new int[] { Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER };
				for (LeadMasterDtlBean leadDtlBean : leadMaster.getLeadVoyageList()) {
					Object[] leadDtlParams = new Object[] { leadId, leadDtlBean.getPolCode(), leadDtlBean.getPodCode(), leadDtlBean.getPayerCode(),
							leadDtlBean.getEmail(), leadId };
					if (!(leadDtlBean.getPolCode().equals("01"))) {
						value = jdbcTemplate.queryForInt(LeadMasterQueryUtil.INSERT_LEAD_DTL, leadDtlParams, typesLeadtDtl);
						UserLog userLog = userlogDao.userLogForInsert(leadDtlBean, value.toString(), userDetails.getUserId());
						auditLogDao.auditLogForInsert(leadDtlBean, userLog, null);
					}
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error in updateLead", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return issucces;

	}

	public boolean deleteLeadDtl(int leadId) throws CustomException, Exception{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		Integer leadId1 = leadId;
		LeadMaster oldLeadMaster = editLead(leadId);
		int value = 0;
		try {
			value = jdbcTemplate.update(LeadMasterQueryUtil.DELETE_LEAD_DTL, leadId);
			if(value > 0){
				UserLog userLog = userlogDao.userLogForDelete(oldLeadMaster, leadId1.toString(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldLeadMaster, userLog, null);
			}
			System.out.println(value);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}

	

	public LeadMaster getLeadDtl(LeadMaster leadMaster) throws CustomException {
		try {
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { leadMaster.getLeadId() };
			List<LeadMasterDtlBean> leadDtlBeans = jdbcTemplate.query(LeadMasterQueryUtil.SELECT_LEAD_DTL, params, types,
					new BeanPropertyRowMapper<LeadMasterDtlBean>(LeadMasterDtlBean.class));
			leadMaster.setLeadVoyageList(leadDtlBeans);
		} catch (Exception ex) {
			//LOGGER.error("Error in Delete", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}
		return leadMaster;
	}

	@Override
	public boolean deleteLead(int leadCode) throws Exception {
		boolean issucces = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Integer value = 0;
		value = leadCode;
		LeadMaster oldLeadMaster = editLead(leadCode);
		try {
			value = jdbcTemplate.update(LeadMasterQueryUtil.DELETE_LEAD_DTL, leadCode);
			value = jdbcTemplate.update(LeadMasterQueryUtil.DELETE_LEAD_COMM_DTL, leadCode);
			value = jdbcTemplate.update(LeadMasterQueryUtil.DELETE_LEAD, leadCode);
			UserLog userLog = userlogDao.userLogForDelete(oldLeadMaster, value.toString(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldLeadMaster, userLog, null);
			/*UserLog userLog1 = userlogDao.userLogForDelete(oldLeadMaster, value.toString(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldLeadMaster, userLog1, null);*/
			issucces = true;
			//LOGGER.info("Lead Delete", value);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}

	@Override
	public List<SelectivityBean> getLeadShortNames() throws Exception {
		try {
			List<SelectivityBean> selectivityBeanlist = new ArrayList<SelectivityBean>();
			List<SelectivityBean> lselectivityBean = jdbcTemplate.query(LeadMasterQueryUtil.GET_LEAD_SHORTNAME_LIST,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			for (SelectivityBean selectivityBean : lselectivityBean) {
				if (selectivityBean.getId() != null && selectivityBean.getText() != null) {
					selectivityBeanlist.add(selectivityBean);
				}
			}
			return selectivityBeanlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public boolean processLead(int leadId, int statusCode, String mloCode) throws Exception {
		boolean issucces = false;
		int value = 0;
		try {
			value = jdbcTemplate.update(LeadMasterQueryUtil.UPDATE_LEAD_STATUS, statusCode, mloCode, leadId);
			System.out.println(value);
			if (value == 1) {
				issucces = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update Lead Status", e);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
		}
		return issucces;
	}

	@Override
	public CustomMasterBean viewLead(int leadId) throws Exception {
		// TODO Auto-generated method stub
		CustomMasterBean customerMasterBean = new CustomMasterBean();

		try {
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { leadId };
			customerMasterBean = jdbcTemplate.queryForObject(LeadMasterQueryUtil.SELECT_LEAD_CUSTOMER, params, types,
					new BeanPropertyRowMapper<CustomMasterBean>(CustomMasterBean.class));
			// customerMasterBean.setEdit(true);
			customerMasterBean = getLeadCustomerDtl(customerMasterBean);
			System.out.println("LeadMasterBean  " + customerMasterBean.getCustomerName());
		} catch (Exception ex) {
			//LOGGER.error("Error in View", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}

		return customerMasterBean;
	}

	public CustomMasterBean getLeadCustomerDtl(CustomMasterBean customMasterBean) throws CustomException {
		try {
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { customMasterBean.getLeadId() };
			List<LeadMasterDtlBean> LeadMasterDtlBeans = jdbcTemplate.query(LeadMasterQueryUtil.SELECT_LEAD_DTL, params, types,
					new BeanPropertyRowMapper<LeadMasterDtlBean>(LeadMasterDtlBean.class));
			customMasterBean.setCustomerVoyageList1(LeadMasterDtlBeans);
		} catch (Exception ex) {
			//LOGGER.error("Error in Delete", ex);
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}
		return customMasterBean;
	}

	@Override
	public boolean saveLeadCommDetail(LeadMasterCommDetail leadMasterCommDetail) throws Exception {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		Integer value = 0;
		Date nextFollowUpDate = null;
		Date meetCallDate = convertStringToDate(leadMasterCommDetail.getMeetCallDate());
		if (leadMasterCommDetail.getNextFollowUpDate() != null && leadMasterCommDetail.getNextFollowUpDate().length() > 0)
			nextFollowUpDate = convertStringToDate(leadMasterCommDetail.getNextFollowUpDate());
		try {
			Object[] params = new Object[] { leadMasterCommDetail.getLeadId(), leadMasterCommDetail.getLeadCommunicate(),
					leadMasterCommDetail.getLeadBound(), leadMasterCommDetail.getSubject(), leadMasterCommDetail.getMessage(), meetCallDate,
					leadMasterCommDetail.getReferral(), nextFollowUpDate, leadMasterCommDetail.getAssignedTo() };
			value = jdbcTemplate.update(LeadMasterQueryUtil.INSERT_LEAD_COMM_DETAIL, params);
			if(value > 0){
				UserLog userLog = userlogDao.userLogForInsert(leadMasterCommDetail, value.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(leadMasterCommDetail, userLog, null);
			}
			System.out.println(value);
			issucces = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Lead Communication Detail", e);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
		}

		return issucces;
	}

	

	@Override
	public boolean updateLeadCommDetail(LeadMasterCommDetail leadMasterCommDetail) throws Exception {

		boolean issucess = false;
		int value = 0;
		Date meetCallDate = convertStringToDate(leadMasterCommDetail.getMeetCallDate());
		Date nextFollowUpDate = null;
		if (leadMasterCommDetail.getNextFollowUpDate() != null && leadMasterCommDetail.getNextFollowUpDate().length() > 0)
			nextFollowUpDate = convertStringToDate(leadMasterCommDetail.getNextFollowUpDate());
		try {
			Object[] params = new Object[] { leadMasterCommDetail.getLeadCommunicate(), leadMasterCommDetail.getLeadBound(),
					leadMasterCommDetail.getSubject(), leadMasterCommDetail.getMessage(), meetCallDate, leadMasterCommDetail.getReferral(),
					nextFollowUpDate, leadMasterCommDetail.getAssignedTo(), leadMasterCommDetail.getLeadCommId(), leadMasterCommDetail.getLeadId() };
			value = jdbcTemplate.update(LeadMasterQueryUtil.UPDATE_LEAD_COMM_DETAIL, params);
			System.out.println(value);
			issucess = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Lead Communication Detail", e);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
		}

		return issucess;
	}

	public Timestamp convertStringToDate(String strDate) throws ParseException {
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy hh:mm");
		Date date = formatter.parse(strDate);
		java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());
		return timeStampDate;
	}

	public String convertDatetoString(Date sqlDate) throws Exception {

		DateFormat df = new SimpleDateFormat("dd MMMM yyyy");
		String text = df.format(sqlDate);
		return text;
	}

	@Override
	public boolean deleteLeadComm(int leadCommId, int leadId) throws Exception {
		boolean issucces = false;
		int value = 0;
		try {
			value = jdbcTemplate.update(LeadMasterQueryUtil.DELETE_LEAD_COMM_DETAIL, leadCommId, leadId);
			issucces = true;
			//LOGGER.info("Lead Delete", value);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}

	@Override
	public List<SelectivityBean> getEmployeeList() throws Exception {
		List<SelectivityBean> employeeList = jdbcTemplate.query(LeadMasterQueryUtil.GET_EMPLOYEE_DETAIL, new BeanPropertyRowMapper<SelectivityBean>(
				SelectivityBean.class));

		return employeeList;
	}

	@Override
	public int getLeadId(LeadMaster leadMaster) throws Exception {

		int leadId = jdbcTemplate.queryForObject(LeadMasterQueryUtil.GET_LEAD_ID, new Object[] { leadMaster.getLeadName(), leadMaster.getTelexNum(),
				leadMaster.getEmail(), leadMaster.getLeadShortName() }, Integer.class);

		return leadId;
	}

	@Override
	public List<SelectivityBean> getReferralList() throws Exception {
		List<SelectivityBean> referralList = jdbcTemplate.query(LeadMasterQueryUtil.GET_REFERRAL_LIST, new BeanPropertyRowMapper<SelectivityBean>(
				SelectivityBean.class));
		return referralList;
	}

	@Override
	public CustomMasterBean getCustomerCommDetail(String mloCode) {
		CustomMasterBean customMaster = new CustomMasterBean();
		int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
		Object[] params = new Object[] { mloCode, mloCode };
		List<CustomerMasterCommDetail> customMasterCommDetails = jdbcTemplate.query(LeadMasterQueryUtil.SELECT_LEAD_COMM_DETAIL_MLO_CODE, params,
				types, new BeanPropertyRowMapper<CustomerMasterCommDetail>(CustomerMasterCommDetail.class));

		customMaster.setCustomerMasterCommDetails(customMasterCommDetails);
		return customMaster;
	}
}
