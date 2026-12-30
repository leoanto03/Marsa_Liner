package com.feedertech.finance.controlscreen.creditgroup;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.sector.VesselSectorBean;
import com.feedertech.master.sector.VesselSectorResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class CreditGroupDAOImpl implements CreditGroupDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CreditGroupDAOImpl.class);
	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public VesselSectorResultBean getCustomer() throws CustomException {
		VesselSectorResultBean resultBean = new VesselSectorResultBean();
		List<VesselSectorBean> customerList = new ArrayList<VesselSectorBean>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			customerList = jdbcTemplate.query(CreditGroupQueryUtil.sCustomerDropDown, new BeanPropertyRowMapper<VesselSectorBean>(VesselSectorBean.class));
			resultBean.setCustomerList(customerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public boolean saveCredit(CreditGroupBean saveBean) throws CustomException {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		String crtId = jdbcTemplate.queryForObject(CreditGroupQueryUtil.maxid, String.class);
		System.out.println("crtId" + crtId);
		int i = 0;
		i = jdbcTemplate.update(CreditGroupQueryUtil.insertHDR, crtId, saveBean.getGroupName(), saveBean.creditLmtAmt, saveBean.creditLmtDays);
		UserLog userLog = userlogDao.userLogForInsert(saveBean, crtId, userDetails.getUserId());
		auditLogDao.auditLogForInsert(saveBean, userLog, null);
		ArrayList<CreditGroupDetailBean> dtlList = (ArrayList<CreditGroupDetailBean>) saveBean.getCredittables();
		Iterator itr = dtlList.iterator();
		while (itr.hasNext()) {
			CreditGroupDetailBean dtlBean = (CreditGroupDetailBean) itr.next();

			jdbcTemplate.update(CreditGroupQueryUtil.insertDtl, crtId, dtlBean.getMloId());
			UserLog userLog1 = userlogDao.userLogForInsert(dtlBean, crtId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(dtlBean, userLog1, null);
		}

		if (i >= 0)
			success = true;
		return success;
	}

	@Override
	public CreditGroupResultBean getList() {
		CreditGroupResultBean resultBean = new CreditGroupResultBean();

		ArrayList<CreditGroupBean> viewList = new ArrayList<CreditGroupBean>();
		viewList = (ArrayList<CreditGroupBean>) jdbcTemplate.query(CreditGroupQueryUtil.selectQuery, new BeanPropertyRowMapper<CreditGroupBean>(CreditGroupBean.class));
		System.out.println(viewList);
		resultBean.setListBean(viewList);
		return resultBean;
	}

	@Override
	public CreditGroupBean getEditList(String id) throws Exception {
		// TODO Auto-generated method stub
		ArrayList<CreditGroupDetailBean> DtlBeanList = new ArrayList<CreditGroupDetailBean>();
		CreditGroupBean resultBean = new CreditGroupBean();
		resultBean = jdbcTemplate.queryForObject(CreditGroupQueryUtil.editQuery, new Object[] { id }, new BeanPropertyRowMapper<CreditGroupBean>(CreditGroupBean.class));
		System.out.println(resultBean);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditGroupQueryUtil.DtleditQuery, new Object[] { id });
		for (Map row : rows) {
			CreditGroupDetailBean saveBean = new CreditGroupDetailBean();
			saveBean.setMloId((String) row.get("mloName"));
			saveBean.setMloName((String) row.get("mloName"));
			DtlBeanList.add(saveBean);
		}
		resultBean.setCredittables(DtlBeanList);
		List<VesselSectorBean> customerList = new ArrayList<VesselSectorBean>();
		customerList = customerEditList();
		resultBean.setCustomerList(customerList);
		return resultBean;
	}

	public List<VesselSectorBean> customerEditList() {
		List<VesselSectorBean> customerList = new ArrayList<VesselSectorBean>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			customerList = jdbcTemplate.query(CreditGroupQueryUtil.sCustomerDropDown, new BeanPropertyRowMapper<VesselSectorBean>(VesselSectorBean.class));

		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);

		}
		return customerList;

	}

	@Override
	public boolean updateData(CreditGroupBean updateBean) throws Exception {
		int i = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		CreditGroupBean creditGroupBean = getEditList(updateBean.getGroupId());
		List<CreditGroupDetailBean> oldDetail = creditGroupBean.getCredittables();
		ArrayList<CreditGroupDetailBean> updateList = new ArrayList<CreditGroupDetailBean>();
		boolean sucess = false;
		System.out.println(updateBean.getGroupName());
		i = jdbcTemplate.update(CreditGroupQueryUtil.updateHDR, updateBean.getGroupName(), updateBean.creditLmtAmt, updateBean.creditLmtDays, updateBean.getGroupId());
		UserLog userLog = userlogDao.userLogForUpdate(creditGroupBean, updateBean, updateBean.getGroupId(), userDetails.getUserId());
		auditLogDao.auditLogForUpdate(creditGroupBean, updateBean, userLog, null);
		int j = jdbcTemplate.update(CreditGroupQueryUtil.deleteDTL, updateBean.getGroupId());
		for(CreditGroupDetailBean bean : oldDetail){
			UserLog userLog1 = userlogDao.userLogForDelete(bean, updateBean.getGroupId(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(bean, userLog1, null);
		}
		updateList = (ArrayList<CreditGroupDetailBean>) updateBean.getCredittables();
		Iterator iterator = updateList.iterator();
		while (iterator.hasNext()) {
			CreditGroupDetailBean bean1 = (CreditGroupDetailBean) iterator.next();
			System.out.println("mlocode::" + bean1.getMloName());

			jdbcTemplate.update(CreditGroupQueryUtil.insertDtl, updateBean.getGroupId(), bean1.getMloId());
			UserLog userLog1 = userlogDao.userLogForInsert(bean1, updateBean.getGroupId(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(bean1, userLog1, null);
			// System.out.println(jdbcTemplate.update(CreditGroupQueryUtil.updateDTL));
		}
		if (i > 0) {
			sucess = true;
		}

		return sucess;
	}

	@Override
	public boolean deleteData(String groupId) throws Exception {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean sucess = false;
		int i = 0;
		int j = 0;
		CreditGroupBean creditGroupBean = getEditList(groupId);
		List<CreditGroupDetailBean> oldDetail = creditGroupBean.getCredittables();
		i = jdbcTemplate.update(CreditGroupQueryUtil.deleteHDR, groupId);
		j = jdbcTemplate.update(CreditGroupQueryUtil.deleteDTL, groupId);
		if (i > 0){
			sucess = true;
			UserLog userLog = userlogDao.userLogForDelete(creditGroupBean, groupId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(creditGroupBean, userLog, null);
			for(CreditGroupDetailBean bean : oldDetail){
				UserLog userLog1 = userlogDao.userLogForDelete(bean, groupId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(bean, userLog1, null);
			}
		}
		return sucess;
	}

	@Override
	public boolean nameCheck(String name) {
		// TODO Auto-generated method stub
		System.out.println(name);
		int i = 0;
		boolean result = false;
		// String a =
		// jdbcTemplate.queryForObject(CreditGroupQueryUtil.namecheckQuery, new
		// Object[] { name }, String.class);
		System.out.println(CreditGroupQueryUtil.namecheckQuery);
		i = jdbcTemplate.queryForInt(CreditGroupQueryUtil.namecheckQuery, name);
		System.out.println(i);
		// System.out.println(i);
		if (i > 0) {
			result = true;
		}
		System.out.println(result);

		return result;
	}

}
