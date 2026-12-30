package com.feedertech.master.cashandbank;

import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;

/**
 * 
 * @author paragon
 *
 */
@Repository
public class CashAndBankDAOImpl implements CashAndBankDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CashAndBankDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Override
	public List<CashandBankResultBean> getAccountHeadList() throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<CashandBankResultBean> accountHeadList = jdbcTemplate.query(CashandBankQueryUtil.getAccountHeadList, new BeanPropertyRowMapper<CashandBankResultBean>(CashandBankResultBean.class));
			return accountHeadList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean addCashandBank(CashandBankBean objCashandBankBean) throws CustomException {
		boolean issucces = false;
		int value = 0;
		String getCashAndBankAutoIncrement = "", getChequeNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();

			getCashAndBankAutoIncrement = jdbcTemplate.queryForObject(CashandBankQueryUtil.getCashAndBankAutoIncrement, String.class);
			getChequeNo = objCashandBankBean.getChequeNumber();

			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { getCashAndBankAutoIncrement, objCashandBankBean.getBankName(), objCashandBankBean.getBranchName(), objCashandBankBean.getAddress(), objCashandBankBean.getAccountNumber(), objCashandBankBean.getAccountheadCode() };

			value = jdbcTemplate.update(CashandBankQueryUtil.sInsertcashandBankHeader, params, types);
			value = jdbcTemplate.update(CashandBankQueryUtil.sInsertcashandBankDetail, new Object[] { getCashAndBankAutoIncrement, getChequeNo });
			if (value != 0) {
				issucces = true;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean updateCashandBank(CashandBankBean objCashandBankBean) throws CustomException {

		boolean issucces = false;
		int value = 0;
		String getBankNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			getBankNo = objCashandBankBean.getBankCode();
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objCashandBankBean.getAddress(), objCashandBankBean.getAccountNumber(), objCashandBankBean.getAccountheadCode(), getBankNo };

			value = jdbcTemplate.update(CashandBankQueryUtil.sUpdatecashandBankHeader, params, types);
			value = jdbcTemplate.update(CashandBankQueryUtil.sUpdatecashandBankDetail, new Object[] { objCashandBankBean.getChequeNumber(), getBankNo });
			if (value != 0) {
				issucces = true;
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public ArrayList getCashandBankList() throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<CashandBankResultBean> lcashandbank = jdbcTemplate.query(CashandBankQueryUtil.getCashandBankList, new BeanPropertyRowMapper<CashandBankResultBean>(CashandBankResultBean.class));

			return (ArrayList) lcashandbank;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean deleteCashandBank(String bankCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(CashandBankQueryUtil.sDeletecashandBankDetail, bankCode);
			value = jdbcTemplate.update(CashandBankQueryUtil.sDeletecashandBankHeader, bankCode);

			if (value != 0) {
				issucces = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
}
