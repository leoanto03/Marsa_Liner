
package com.feedertech.finance.tax.tds.vendornature;


import java.util.ArrayList;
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
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;


@Repository
public class VendorNatureDAOImpl implements VendorNatureDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VendorNatureDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	

@Autowired
AuditLogDAO auditLogDao;

@Autowired
UserLogDAO userlogDao;

	@Override
	public List<VendorNatureBean> getTdsNatureList() throws CustomException {
		List<VendorNatureBean> vendorNatureBeanList = new ArrayList<VendorNatureBean>();

		try {

			vendorNatureBeanList = jdbcTemplate.query(VendorNatureQueryUtil.GET_VENDORNATURE_LIST, new BeanPropertyRowMapper<VendorNatureBean>(VendorNatureBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in VendorNatureDAOImpl in list");
		}
		return vendorNatureBeanList;
	}

	@Override
	public boolean save(VendorNatureBean vendorNatureObj) throws CustomException {
		boolean isSuccess = false;
		try {
			// INSERT INTO TDS_VENDOR_NATURE
			// (TDS_REL_ID,TDS_VENDOR,TDS_NATURE,TDS_VENDOR_TYPE," +
			// "TDS_DESC,CREATED_BY,CREATED_DT)
			String vendorNatureCode = jdbcTemplate.queryForObject(VendorNatureQueryUtil.GENERATE_VENDORNATURE_ID, String.class);
			vendorNatureObj.setVendorNatureCode(vendorNatureCode);
			System.out.println("tds Code-" + vendorNatureCode);
			vendorNatureObj.setVendorNatureCode(vendorNatureCode);
			jdbcTemplate.update(VendorNatureQueryUtil.SAVE_VENDORNATURE, vendorNatureCode, vendorNatureObj.getVendorCode(), vendorNatureObj.getTdsNatureCode(), vendorNatureObj.getTdsNatureType(), vendorNatureObj.getDescription(), vendorNatureObj.getUserId());
			isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    UserLog userLog = userlogDao.userLogForInsert(vendorNatureObj, vendorNatureCode, userDetails.getUserId());
	    	auditLogDao.auditLogForInsert(vendorNatureObj, userLog, null);	

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in VendorNatureDAOImpl save");
		}
		return isSuccess;
	}

	@Override
	public VendorNatureBean edit(String vendorNatureCode) throws CustomException {
		boolean isSuccess = false;
		VendorNatureBean tdsNatureBean = null;
		try {
			tdsNatureBean = jdbcTemplate.queryForObject(VendorNatureQueryUtil.EDIT_VENDORNATURE, new Object[] { vendorNatureCode }, new BeanPropertyRowMapper<VendorNatureBean>(VendorNatureBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in VendorNatureDAOImpl edit");
		}
		return tdsNatureBean;
	}

	@Override
	public boolean updateTds(VendorNatureBean vendorNatureObj) throws CustomException {
		boolean isSuccess = false;
		try {
			VendorNatureBean oldBean = edit(vendorNatureObj.getVendorNatureCode());
			jdbcTemplate.update(VendorNatureQueryUtil.UPDATE_VENDORNATURE, vendorNatureObj.getVendorCode(), vendorNatureObj.getTdsNatureCode(), vendorNatureObj.getTdsNatureType(), vendorNatureObj.getDescription(), vendorNatureObj.getUserId(), vendorNatureObj.getVendorNatureCode());
			isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, vendorNatureObj, vendorNatureObj.getVendorNatureCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, vendorNatureObj, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in VendorNatureDAOImpl update");
		}
		return isSuccess;
	}

	@Override
	public boolean deleteTdsNature(String vendorNatureCode) throws CustomException {
		boolean isSuccess = false;
		try {
			VendorNatureBean oldBean = edit(vendorNatureCode);
			jdbcTemplate.update(VendorNatureQueryUtil.DELETE_VENDORNATURE, vendorNatureCode);
			isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
			UserLog userLog = userlogDao.userLogForDelete(oldBean, vendorNatureCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in VendorNatureDAOImpl delete");
		}
		return isSuccess;
	}

	@Override
	public VendorNatureResultBean getVendorList() throws CustomException {
		VendorNatureResultBean vendorNatureResultBean = new VendorNatureResultBean();
		List<VendorNatureBean> vendorNatureBeanList = new ArrayList<VendorNatureBean>();
		List<VendorNatureBean> vendorNatureBeanList1 = new ArrayList<VendorNatureBean>();

		try {
			vendorNatureBeanList = jdbcTemplate.query(VendorNatureQueryUtil.GET_VENDOR, new BeanPropertyRowMapper<VendorNatureBean>(VendorNatureBean.class));
			vendorNatureBeanList1 = jdbcTemplate.query(VendorNatureQueryUtil.GET_TDSNATURE, new BeanPropertyRowMapper<VendorNatureBean>(VendorNatureBean.class));
			vendorNatureResultBean.setVendorNatureBean(vendorNatureBeanList);
			vendorNatureResultBean.setVendorNatureBean1(vendorNatureBeanList1);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in VendorNatureDAOImpl in list");
		}
		return vendorNatureResultBean;
	}
}
