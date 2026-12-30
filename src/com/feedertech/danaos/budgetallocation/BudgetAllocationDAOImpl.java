package com.feedertech.danaos.budgetallocation;

import java.util.ArrayList;
import java.util.Iterator;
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
public class BudgetAllocationDAOImpl implements BudgetAllocationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BudgetAllocationDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<BudgetAllocationBean> getBudgetAllocationList() throws CustomException {
		List<BudgetAllocationBean> budgetAllocationBeanList = null;
		try {
			budgetAllocationBeanList = jdbcTemplate.query(BudgetAllocationQueryUtil.GET_BUDGET_ALLOCATION_LSIT, new BeanPropertyRowMapper<BudgetAllocationBean>(BudgetAllocationBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0239","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return budgetAllocationBeanList;
	}

	@Override
	public BudgetAllocationBean getBudgetAllocationDetails(BudgetAllocationBean budgetAllocationBean) throws CustomException {
		BudgetAllocationBean objBudgetAllocationBean = null;
		try {
			objBudgetAllocationBean = jdbcTemplate.queryForObject(BudgetAllocationQueryUtil.GET_BUDGET_ALLOCATION_HDR, new Object[] { budgetAllocationBean.getVesselName(), budgetAllocationBean.getFromDate(), budgetAllocationBean.getToDate() }, new BeanPropertyRowMapper<BudgetAllocationBean>(BudgetAllocationBean.class));
			List<BudgetAllocationDtlBean> budgetAllocationDtlBeanList = jdbcTemplate.query(BudgetAllocationQueryUtil.GET_BUDGET_ALLOCATION_DTL, new Object[] { budgetAllocationBean.getVesselName(), budgetAllocationBean.getFromDate(), budgetAllocationBean.getToDate() }, new BeanPropertyRowMapper<BudgetAllocationDtlBean>(BudgetAllocationDtlBean.class));
			objBudgetAllocationBean.setBudgetAllocationDtlBeanList(budgetAllocationDtlBeanList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objBudgetAllocationBean;
	}

	@Override
	public List<BudgetAllocationBean> getVesselList() {
		List<BudgetAllocationBean> vesselLsit = new ArrayList<BudgetAllocationBean>();
		try {

			vesselLsit = jdbcTemplate.query(BudgetAllocationQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<BudgetAllocationBean>(BudgetAllocationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public ArrayList getDanaosVesselIds(ArrayList vesselNameList) {
		ArrayList vesselIdList = new ArrayList();
		try {
			for (int i = 0; i < vesselNameList.size(); i++) {
				List<Map<String, Object>> vesselIdsRows = jdbcTemplate.queryForList(BudgetAllocationQueryUtil.GET_DANAOS_VESSEL_ID, new Object[] { vesselNameList.get(i).toString() });
				for (Map row : vesselIdsRows) {
					vesselIdList.add(row.get("VESSEL_CODE"));
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselIdList;
	}

	@Override
	public void uploadFile(ArrayList<BudgetAllocationDtlBean> excelDataList) {
		ArrayList vesselIdList = new ArrayList();
		try {
			String fromDate = "";
			String toDate = "";
			double quarterAmt = 0;
			Iterator ite = excelDataList.iterator();
			while (ite.hasNext()) {
				BudgetAllocationDtlBean budgetAllocBean = (BudgetAllocationDtlBean) ite.next();
				fromDate = "01/01/" + budgetAllocBean.getYear();
				toDate = "31/12/" + budgetAllocBean.getYear();
				quarterAmt = budgetAllocBean.getAllocatedAmount() / 4;
				jdbcTemplate.update(BudgetAllocationQueryUtil.SAVE_VESSEL_BUDGET, new Object[] { budgetAllocBean.getVesselId(), budgetAllocBean.getBudgetCode(), fromDate, toDate, budgetAllocBean.getAllocatedAmount(), quarterAmt, quarterAmt, quarterAmt, quarterAmt });
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}

	}

}
