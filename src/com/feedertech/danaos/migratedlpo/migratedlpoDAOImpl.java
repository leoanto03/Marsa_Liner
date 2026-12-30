package com.feedertech.danaos.migratedlpo;

import java.sql.Types;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;

@Repository
public class migratedlpoDAOImpl implements migratedlpoDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(migratedlpoDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<migratedlpoBean> getmigratedlpoList(int limit, int offset) throws CustomException {
		try {
			List<migratedlpoBean> lmigratedlpoBean = jdbcTemplate.query(migratedlpoQueryutill.sGetmigratedlistValues, new BeanPropertyRowMapper<migratedlpoBean>(migratedlpoBean.class));
			return lmigratedlpoBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0193","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

	@Override
	public migratedlpoBean getLpoList(String lpoNO) {
		// TODO Auto-generated method stub
		migratedlpoBean migratedLpoBean = new migratedlpoBean();
		List<MigratesLpoDetailBean> migratesLpoDetailBean;
		Double dTotalAmount = 0.0;
		Double dTotalAmountUSD = 0.0;
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { lpoNO };
			String company = null;
			Map row = jdbcTemplate.queryForMap(migratedlpoQueryutill.viewQuery, params, types);
			migratedLpoBean.setLpoNo((String) row.get("LPO_NO"));
			migratedLpoBean.setLpoDate((String) row.get("LPO_DATE"));
			migratedLpoBean.setSupplier((String) row.get("VENDOR_NAME"));
			migratedLpoBean.setCurrency((String) row.get("CURRENCY"));
			migratedLpoBean.setExchangeRate(row.get("EXCHANGE_RATE").toString());
			migratedLpoBean.setAmount(row.get("AMOUNT_LOCAL").toString());
			migratedLpoBean.setAmountUsd(row.get("AMOUNT_USD").toString());
			migratedLpoBean.setDescription((String) row.get("DESCRIPTION"));
			migratedLpoBean.setCompany((String) row.get("COMPANY_NAME"));
			migratesLpoDetailBean = jdbcTemplate.query(migratedlpoQueryutill.sGetmigratedDetailValues, params, new BeanPropertyRowMapper<MigratesLpoDetailBean>(MigratesLpoDetailBean.class));
			for (MigratesLpoDetailBean objMigratesLpoDetailBean : migratesLpoDetailBean) {
				dTotalAmount += objMigratesLpoDetailBean.getAmt();
				dTotalAmountUSD += objMigratesLpoDetailBean.getAmtUsd();
			}
			migratedLpoBean.setTotAmt(dTotalAmount);
			migratedLpoBean.setTotAmtUsd(dTotalAmountUSD);
			migratedLpoBean.setMigratesLpoDetailBean(migratesLpoDetailBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return migratedLpoBean;
	}

	@Override
	public migratedlpoBean viewData(String lpoNo) throws CustomException {
		// TODO Auto-generated method stub
		return null;
	}

}
