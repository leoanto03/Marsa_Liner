package com.feedertech.finance.controlscreen.reconciliation;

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
import com.feedertech.common.util.CustomException;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class ReconciliationDAOImpl implements ReconciliationDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ReconciliationDAOImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	
	
	@Override
	public List<Reconciliation> getList(Reconciliation reconciliation) throws CustomException {
		List<Reconciliation> reconciliationList = new ArrayList<Reconciliation>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			reconciliationList = jdbcTemplate.query(ReconciliationQueryUtil.GET_LIST,new Object[]{reconciliation.getAgentCode(),Integer.parseInt(reconciliation.getMonth()),Integer.parseInt(reconciliation.getYear()),userDetails.getCompanyCode()},new BeanPropertyRowMapper<Reconciliation>(Reconciliation.class));
			auditLogDao.auditLogForInsertList(new Object(), "F3517", "", "LIST");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
		return reconciliationList;
	}
	
	@Override
	public boolean save(Reconciliation reconciliation) throws CustomException {
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			int rowCount = jdbcTemplate.queryForInt(ReconciliationQueryUtil.countCheck,reconciliation.getDisbursementCode(),reconciliation.getIaNo(),reconciliation.getAccountCode(),reconciliation.getMonth(),reconciliation.getYear() );

			if(rowCount>0){
				jdbcTemplate.update(ReconciliationQueryUtil.UPDATE_MDA_RECONSILE, new Object[] { reconciliation.getRemarks(),userDetails.getUserId(),reconciliation.getDisbursementCode(),reconciliation.getIaNo(),reconciliation.getAccountCode(),reconciliation.getMonth(),reconciliation.getYear()});
			}
			else {
				jdbcTemplate.update(ReconciliationQueryUtil.INSERT_MDA_RECONSILE, new Object[] { reconciliation.getDisbursementCode(),reconciliation.getIaNo(),reconciliation.getAccountCode(),reconciliation.getVessel(),reconciliation.getVoyage(),reconciliation.getPort(),reconciliation.getPortSequence(),reconciliation.getMonth(),reconciliation.getYear(),reconciliation.getDaExchangeRate(),reconciliation.getDaTCAmt(),reconciliation.getDaBCAmt(),reconciliation.getVpaExchangeRate(),reconciliation.getVpaTCAmt(),reconciliation.getVpaBCAmt(),reconciliation.getRemarks(),userDetails.getUserId() });
			}
			//reconciliationList = jdbcTemplate.query(ReconciliationQueryUtil.GET_LIST,new BeanPropertyRowMapper<Reconciliation>(Reconciliation.class));
			isSuccess = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}
		return isSuccess;
	}
	
	
}