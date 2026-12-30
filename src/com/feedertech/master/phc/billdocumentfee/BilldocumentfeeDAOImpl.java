package com.feedertech.master.phc.billdocumentfee;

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
public class BilldocumentfeeDAOImpl implements BilldocumentfeeDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BilldocumentfeeDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public List<BilldocumentfeeBean> getBillList(int limit, int offset) throws CustomException {
		List<BilldocumentfeeBean> lBilldocumentfeeBean = new ArrayList<BilldocumentfeeBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lBilldocumentfeeBean = jdbcTemplate.query(BilldocumentfeeQueryUtil.sGetBillValues, new BeanPropertyRowMapper<BilldocumentfeeBean>(
					BilldocumentfeeBean.class));

			try {
				BilldocumentfeeBean beanLog = new BilldocumentfeeBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lBilldocumentfeeBean;
	}

	@Override
	public boolean addBilldoc(BilldocumentfeeBean objBilldocumentfeeBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isSuccess = false;
		String BillFeeNoAutoGen = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			BillFeeNoAutoGen = jdbcTemplate.queryForObject(BilldocumentfeeQueryUtil.getFeeIdAutoIncrement, String.class);

			val = jdbcTemplate.update(BilldocumentfeeQueryUtil.sAddbill, new Object[] { BillFeeNoAutoGen, objBilldocumentfeeBean.getMloName(),
					objBilldocumentfeeBean.getLocation(), objBilldocumentfeeBean.getBillfees(), objBilldocumentfeeBean.getBillamount(),
					objBilldocumentfeeBean.getDocumentfees(), objBilldocumentfeeBean.getDocumentamount() });

			if (val > 0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(objBilldocumentfeeBean,BillFeeNoAutoGen, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objBilldocumentfeeBean, userLog, null);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addBilldoc", e);

		}
		return isSuccess;
	}

	@Override
	public BilldocumentfeeResultBean getLocationName() throws CustomException {
		BilldocumentfeeResultBean resultBean = new BilldocumentfeeResultBean();
		List<BilldocumentfeeBean> locationList = new ArrayList<BilldocumentfeeBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			locationList = jdbcTemplate.query(BilldocumentfeeQueryUtil.slocationDropDown, new BeanPropertyRowMapper<BilldocumentfeeBean>(
					BilldocumentfeeBean.class));
			resultBean.setLocationList(locationList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public BilldocumentfeeResultBean getMLO() {
		BilldocumentfeeResultBean resultBean = new BilldocumentfeeResultBean();
		List<BilldocumentfeeBean> mloList = new ArrayList<BilldocumentfeeBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			mloList = jdbcTemplate.query(BilldocumentfeeQueryUtil.smloDropDown, new BeanPropertyRowMapper<BilldocumentfeeBean>(
					BilldocumentfeeBean.class));
			resultBean.setMloList(mloList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public boolean deletebill(String feeId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		try {
			BilldocumentfeeBean oldBilldocumentfeeBean = getbillValues(feeId);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(BilldocumentfeeQueryUtil.sDeletebillDetail, feeId);

			if (value != 0) {
				issucces = true;
				UserLog userLog = userlogDao.userLogForDelete(oldBilldocumentfeeBean, feeId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldBilldocumentfeeBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	// edit
	@Override
	public BilldocumentfeeBean getbillValues(String feeId) throws CustomException {
		BilldocumentfeeBean objBean = new BilldocumentfeeBean();
		List<BilldocumentfeeBean> billList = new ArrayList<BilldocumentfeeBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objBean = jdbcTemplate.queryForObject(BilldocumentfeeQueryUtil.sEditBill, new Object[] { feeId },
					new BeanPropertyRowMapper<BilldocumentfeeBean>(BilldocumentfeeBean.class));

			billList.add(objBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Bill List", e);
		}
		return objBean;
	}

	// update

	@Override
	public boolean updatebill(BilldocumentfeeBean objBilldocumentfeeBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		String getFeeId = "";
		try {
			getFeeId = objBilldocumentfeeBean.getFeeId();
			BilldocumentfeeBean oldBilldocumentfeeBean = getbillValues(getFeeId);
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			

			value = jdbcTemplate.update(BilldocumentfeeQueryUtil.sUpdatebill, new Object[] { objBilldocumentfeeBean.getMloName(),
					objBilldocumentfeeBean.getLocation(), objBilldocumentfeeBean.getBillfees(), objBilldocumentfeeBean.getBillamount(),
					objBilldocumentfeeBean.getDocumentfees(), objBilldocumentfeeBean.getDocumentamount(), getFeeId });

			if (value > 0){
				issucces = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldBilldocumentfeeBean, objBilldocumentfeeBean,getFeeId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBilldocumentfeeBean, objBilldocumentfeeBean, userLog, null);
			}

		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

}
