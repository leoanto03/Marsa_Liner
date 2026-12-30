package com.feedertech.finance.tax.vesselreturn.freighttax;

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
public class FreightTaxDAOImpl implements FreightTaxDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FreightTaxDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<FreightTaxBean> getFreightTaxList() throws CustomException {
		List<FreightTaxBean> freightTaxBeanList = new ArrayList<FreightTaxBean>();

		try {

			freightTaxBeanList = jdbcTemplate.query(FreightTaxQueryUtil.GET_FREIGHT_TAX_LIST, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl in list");
		}
		return freightTaxBeanList;
	}

	@Override
	public List<FreightTaxBean> getVesselList() {
		List<FreightTaxBean> vesselLsit = new ArrayList<FreightTaxBean>();
		try {

			vesselLsit = jdbcTemplate.query(FreightTaxQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<FreightTaxBean> getVoyageList(String vesselCode) {
		List<FreightTaxBean> vesselLsit = new ArrayList<FreightTaxBean>();
		try {

			vesselLsit = jdbcTemplate.query(FreightTaxQueryUtil.GET_VOYAGE, new Object[] { vesselCode }, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<FreightTaxBean> getPortList(String voyage) {
		List<FreightTaxBean> portList = new ArrayList<FreightTaxBean>();
		try {
			portList = jdbcTemplate.query(FreightTaxQueryUtil.GET_PORT_LIST, new Object[] { voyage }, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return portList;
	}

	@Override
	public FreightTaxBean getDates(FreightTaxBean freightTaxBean) {
		FreightTaxBean freightTaxBeanObj = new FreightTaxBean();
		try {
			System.out.println(freightTaxBean.getVoyageNo() + "=" + freightTaxBean.getPortCode() + "=" + freightTaxBean.getPortSequence());
			freightTaxBeanObj = jdbcTemplate.queryForObject(FreightTaxQueryUtil.GET_VESSEL_ARR_DEP_DATE, new Object[] { freightTaxBean.getVoyageNo(), freightTaxBean.getPortCode(), freightTaxBean.getPortSequence() }, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return freightTaxBeanObj;
	}

	@Override
	public boolean save(FreightTaxBean freightTaxBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			/*
			 * INSERT INTO FREIGHT_TAX
			 * (FREIGHT_TAX_NO,TAX_DATE,VESSEL_ID,VOYAGE_ID,"" +
			 * "PORT,PORT_SEQUENCE,CURRENCY,EX_RATE,FREIGHT_PREPAID,FREIGHT_COLLECT_EXPORT,"
			 * "
			 * "+ "FREIGHT_COLLECT_IMPORT,THC_AMT,HAULAGE_AMT,BUNKER_COLLECTION
			 * ,INCOME_PERCENT,TAX_PAYABLE," " +
			 * "+ "SURCHARGE,EDU_CESS,GROSS_AMT_LOCAL
			 * ,GROSS_AMT_USD,ADVANCE_TAX_PAID_AMT,NET_TAX_AMT_LOCAL," " +
			 * "NET_TAX_AMT_USD,CREATED_BY,CREATED_DT)
			 * VALUES(?,to_date(to_char(sysdate
			 * ,'DD/MM/YYYY'),'DD/MM/YYYY'),?,?,?,?,?,?,?,?," +
			 * "?,?,?,?,?,?,?,?,?,?,?,?,?,?,sysdate)
			 */
			String freightTaxCode = jdbcTemplate.queryForObject(FreightTaxQueryUtil.GENERATE_FREIGHT_TAX_ID, String.class);
			System.out.println("Freigth Code-" + freightTaxCode);
			freightTaxBeanObj.setFreightTaxCode(freightTaxCode);
			jdbcTemplate.update(FreightTaxQueryUtil.SAVE_FREIGHT_TAX, freightTaxCode, freightTaxBeanObj.getVesselCode(), freightTaxBeanObj.getVoyageNo(), freightTaxBeanObj.getPortCode(), freightTaxBeanObj.getPortSequence(), freightTaxBeanObj.getCurrencyCode(), freightTaxBeanObj.getExchangeRate(), freightTaxBeanObj.getPrepaidAmtLocal(), freightTaxBeanObj.getPayableAtDestAmtLocal(), freightTaxBeanObj.getCollectedOnImportAmtLocal(), freightTaxBeanObj.getThcAmtLocal(), freightTaxBeanObj.getHaulageAmtLocal(), freightTaxBeanObj.getBunkerAdjustAmtLocal(), freightTaxBeanObj.getIncomePercOfGrosRate(), freightTaxBeanObj.getTaxPayablePercRate(),
					freightTaxBeanObj.getSurchargePercRate(), freightTaxBeanObj.getEducationalCessPercRate(), freightTaxBeanObj.getGrossTaxAmtLocal(), freightTaxBeanObj.getGrossTaxAmtUsd(), freightTaxBeanObj.getAdvanceTaxPaidAmtLocal(), freightTaxBeanObj.getNetTaxPayableAmtLocal(), freightTaxBeanObj.getNetTaxPayableAmtUsd(), freightTaxBeanObj.getUserId());
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForInsert(freightTaxBeanObj, freightTaxCode, userDetails.getUserId());
			auditLogDao.auditLogForInsert(freightTaxBeanObj, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl save");
		}
		return isSuccess;
	}

	@Override
	public FreightTaxBean edit(String freightTaxCode) throws CustomException {
		boolean isSuccess = false;
		FreightTaxBean freightTaxBean = new FreightTaxBean();
		try {
			freightTaxBean = jdbcTemplate.queryForObject(FreightTaxQueryUtil.EDIT_FREIGHT_TAX, new Object[] { freightTaxCode }, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl edit");
		}
		return freightTaxBean;
	}

	@Override
	public boolean updateTds(FreightTaxBean freightTaxBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			FreightTaxBean oldBean = edit(freightTaxBeanObj.getFreightTaxCode());
			jdbcTemplate.update(FreightTaxQueryUtil.UPDATE_FREIGHT_TAX, freightTaxBeanObj.getVesselCode(), freightTaxBeanObj.getVoyageNo(), freightTaxBeanObj.getPortCode(), freightTaxBeanObj.getPortSequence(), freightTaxBeanObj.getCurrencyCode(), freightTaxBeanObj.getExchangeRate(), freightTaxBeanObj.getPrepaidAmtLocal(), freightTaxBeanObj.getPayableAtDestAmtLocal(), freightTaxBeanObj.getCollectedOnImportAmtLocal(), freightTaxBeanObj.getThcAmtLocal(), freightTaxBeanObj.getHaulageAmtLocal(), freightTaxBeanObj.getBunkerAdjustAmtLocal(), freightTaxBeanObj.getIncomePercOfGrosRate(), freightTaxBeanObj.getTaxPayablePercRate(),
					freightTaxBeanObj.getSurchargePercRate(), freightTaxBeanObj.getEducationalCessPercRate(), freightTaxBeanObj.getGrossTaxAmtLocal(), freightTaxBeanObj.getGrossTaxAmtUsd(), freightTaxBeanObj.getAdvanceTaxPaidAmtLocal(), freightTaxBeanObj.getNetTaxPayableAmtLocal(), freightTaxBeanObj.getNetTaxPayableAmtUsd(), freightTaxBeanObj.getUserId(), freightTaxBeanObj.getFreightTaxCode());
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, freightTaxBeanObj, freightTaxBeanObj.getFreightTaxCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, freightTaxBeanObj, userLog, null);
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl update");
		}
		return isSuccess;
	}

	@Override
	public boolean deleteFreightTax(String freightTaxCode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			FreightTaxBean oldBean = edit(freightTaxCode);
			jdbcTemplate.update(FreightTaxQueryUtil.DELETE_FREIGHT_TAX, freightTaxCode);
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForDelete(oldBean, freightTaxCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl delete");
		}
		return isSuccess;
	}

	@Override
	public FreightTaxResultBean getDropDownList() throws CustomException {
		FreightTaxResultBean freightTaxResultBean = new FreightTaxResultBean();
		List<FreightTaxBean> vesselList = new ArrayList<FreightTaxBean>();
		List<FreightTaxBean> currencyList = new ArrayList<FreightTaxBean>();
		try {
			vesselList = jdbcTemplate.query(FreightTaxQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));
			currencyList = jdbcTemplate.query(FreightTaxQueryUtil.GET_CURRENCY, new BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));
			// acctHeadList =
			// jdbcTemplate.query(FreightTaxQueryUtil.GET_ACCT_HEAD, new
			// BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));
			freightTaxResultBean.setVesselList(vesselList);
			freightTaxResultBean.setCurrencyList(currencyList);
		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl in list");
		}
		return freightTaxResultBean;
	}

	@Override
	public FreightTaxResultBean getTdsNatureList(String vendorCode) throws CustomException {
		FreightTaxResultBean freightTaxResultBean = new FreightTaxResultBean();
		List<FreightTaxBean> freightTaxList = new ArrayList<FreightTaxBean>();
		try {
			// freightTaxList =
			// jdbcTemplate.query(FreightTaxQueryUtil.GET_TDS_NATURE, new
			// Object[] { vendorCode }, new
			// BeanPropertyRowMapper<FreightTaxBean>(FreightTaxBean.class));
			freightTaxResultBean.setFreightTaxBeanLsit(freightTaxList);
		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl in list");
		}
		return freightTaxResultBean;
	}

	@Override
	public FreightTaxBean getTdsNatureData(String vendorCode, String tdsNatureCode) throws CustomException {
		FreightTaxBean tdsTaxBean = new FreightTaxBean();
		try {

		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in FreightTaxDAOImpl in list");
		}
		return tdsTaxBean;
	}
}
