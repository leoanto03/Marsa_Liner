package com.feedertech.finance.tax.tds.tdstax;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;

@Repository
public class TdsTaxDAOImpl implements TdsTaxDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdsTaxDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<TdsTaxBean> getTdsNatureList() throws CustomException {
		List<TdsTaxBean> vendorNatureBeanList = new ArrayList<TdsTaxBean>();

		try {

			vendorNatureBeanList = jdbcTemplate.query(TdsTaxQueryUtil.GET_TDSTAX_LIST, new BeanPropertyRowMapper<TdsTaxBean>(TdsTaxBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl in list");
		}
		return vendorNatureBeanList;
	}

	@Override
	public boolean save(TdsTaxBean vendorNatureObj) throws CustomException {
		boolean isSuccess = false;
		try {
			/*
			 * insert into tds_tax
			 * (TDS_NO,TDS_VENDOR,TDS_NATURE,TDS_VENDOR_TYPE,TDS_DATE," " +
			 * "TDS_CURRENCY,TDS_EX_RATE,TDS_TAX_RATE,TDS_SURCHARGE,TDS_EDU_CESS,TDS_NETAMT_LOCAL,"
			 * +
			 * "TDS_NETAMT_USD,TDS_PURCHASE_AMT_LOCAL,TDS_CREDIT_AMT_LOCAL,TDS_CREATED_BY,TDS_CREATED_DT,"
			 * + "TDS_DEBIT_HEAD,TDS_CREDIT_HEAD,TDS_COMPANY) " + "values
			 * (?,?,?,
			 * ?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,sysdate,?,?,?)
			 */String vendorNatureCode = jdbcTemplate.queryForObject(TdsTaxQueryUtil.GENERATE_TDSTAX_ID, String.class);
			System.out.println("tds Code-" + vendorNatureCode);
			vendorNatureObj.setVendorNatureCode(vendorNatureCode);
			jdbcTemplate.update(TdsTaxQueryUtil.SAVE_TDSTAX, vendorNatureCode, vendorNatureObj.getVendorCode(), vendorNatureObj.getTdsNatureCode(), vendorNatureObj.getTdsNatureType(), vendorNatureObj.getDate(), vendorNatureObj.getCurrencyCode(), vendorNatureObj.getExchangeRate(), vendorNatureObj.getTdsTaxRate(), vendorNatureObj.getSurchargeExRate(), vendorNatureObj.getEduCessExRate(), vendorNatureObj.getTdsNetAmtLocal(), vendorNatureObj.getTdsNetAmtUsd(), vendorNatureObj.getPurchaseAmountLocal(), vendorNatureObj.getCreditAmountLocal(), vendorNatureObj.getUserId(), vendorNatureObj.getAccountHeadCode(), vendorNatureObj.getAccountHeadCode(),
					"C0001");
			isSuccess = true;

		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl save");
		}
		return isSuccess;
	}

	@Override
	public TdsTaxBean edit(String vendorNatureCode) throws CustomException {
		boolean isSuccess = false;
		TdsTaxBean tdsNatureBean = null;
		try {
			// tdsNatureBean =
			// jdbcTemplate.queryForObject(TdsTaxQueryUtil.EDIT_VENDORNATURE,
			// new Object[] { vendorNatureCode }, new
			// BeanPropertyRowMapper<TdsTaxBean>(TdsTaxBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl edit");
		}
		return tdsNatureBean;
	}

	@Override
	public boolean updateTds(TdsTaxBean vendorNatureObj) throws CustomException {
		boolean isSuccess = false;
		try {
			jdbcTemplate.update(TdsTaxQueryUtil.UPDATE_TDSTAX, vendorNatureObj.getVendorCode(), vendorNatureObj.getTdsNatureCode(), vendorNatureObj.getTdsNatureType(), vendorNatureObj.getDescription(), vendorNatureObj.getUserId(), vendorNatureObj.getVendorNatureCode());
			isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl update");
		}
		return isSuccess;
	}

	@Override
	public boolean deleteTdsNature(String vendorNatureCode) throws CustomException {
		boolean isSuccess = false;
		try {
			// jdbcTemplate.update(TdsTaxQueryUtil.DELETE_VENDORNATURE,
			// vendorNatureCode);
			isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl delete");
		}
		return isSuccess;
	}

	@Override
	public TdsTaxResultBean getVendorList() throws CustomException {
		TdsTaxResultBean tdsTaxResultBean = new TdsTaxResultBean();
		List<TdsTaxBean> vendorList = new ArrayList<TdsTaxBean>();
		List<TdsTaxBean> natureList = new ArrayList<TdsTaxBean>();
		List<TdsTaxBean> currencyList = new ArrayList<TdsTaxBean>();
		List<TdsTaxBean> acctHeadList = new ArrayList<TdsTaxBean>();
		try {
			vendorList = jdbcTemplate.query(TdsTaxQueryUtil.GET_VENDOR, new BeanPropertyRowMapper<TdsTaxBean>(TdsTaxBean.class));
			currencyList = jdbcTemplate.query(TdsTaxQueryUtil.GET_CURRENCY, new BeanPropertyRowMapper<TdsTaxBean>(TdsTaxBean.class));
			acctHeadList = jdbcTemplate.query(TdsTaxQueryUtil.GET_ACCT_HEAD, new BeanPropertyRowMapper<TdsTaxBean>(TdsTaxBean.class));
			tdsTaxResultBean.setVendorList(vendorList);
			tdsTaxResultBean.setTdsNatureList(natureList);
			tdsTaxResultBean.setCurrencyList(currencyList);
			tdsTaxResultBean.setAccountHeadList(acctHeadList);
		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl in list");
		}
		return tdsTaxResultBean;
	}

	@Override
	public TdsTaxResultBean getTdsNatureList(String vendorCode) throws CustomException {
		TdsTaxResultBean tdsTaxResultBean = new TdsTaxResultBean();
		List<TdsTaxBean> natureList = new ArrayList<TdsTaxBean>();
		try {
			natureList = jdbcTemplate.query(TdsTaxQueryUtil.GET_TDS_NATURE, new Object[] { vendorCode }, new BeanPropertyRowMapper<TdsTaxBean>(TdsTaxBean.class));
			tdsTaxResultBean.setTdsNatureList(natureList);
		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl in list");
		}
		return tdsTaxResultBean;
	}

	@Override
	public TdsTaxBean getTdsNatureData(String vendorCode, String tdsNatureCode) throws CustomException {
		TdsTaxBean tdsTaxBean = new TdsTaxBean();
		try {
			Map<String, Object> row = jdbcTemplate.queryForMap(TdsTaxQueryUtil.GET_TDS_NATURE_VAL, new Object[] { vendorCode, tdsNatureCode });
			if ("C".equals(String.valueOf(row.get("TDS_VENDOR_TYPE")))) {
				tdsTaxBean.setTdsNatureType("COMPANY");
				tdsTaxBean.setTdsTaxRate(Double.parseDouble(String.valueOf(row.get("TDS_TAX_CMPY"))));
				tdsTaxBean.setSurchargeExRate(Double.parseDouble(String.valueOf(row.get("TDS_SUR_CMPY"))));
				tdsTaxBean.setEduCessExRate(Double.parseDouble(String.valueOf(row.get("TDS_EC_CMPY"))));

			} else {
				tdsTaxBean.setTdsNatureType("INDIVIDUAL");
				tdsTaxBean.setTdsTaxRate(Double.parseDouble(String.valueOf(row.get("TDS_TAX_INDIV"))));
				tdsTaxBean.setSurchargeExRate(Double.parseDouble(String.valueOf(row.get("TDS_SUR_INDIV"))));
				tdsTaxBean.setEduCessExRate(Double.parseDouble(String.valueOf(row.get("TDS_EC_INDIV"))));
			}

		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl in list");
		}
		return tdsTaxBean;
	}
}
