package com.feedertech.salesmktg.portiso;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class PortIsoDAOImpl implements PortIsoDAO {
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public PortIsoResultBean saveportiso(PortIsoBean portBean) throws Exception {
		PortIsoResultBean PortIsoResultBean = new PortIsoResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (portBean.getTypeOfCustGrp().equals("P")) {
				int Check = jdbcTemplate.queryForObject(PortIsoQueryUtil.GET_DUPLICATE_PORT_CHECK, new Object[] { portBean.getSector(), portBean.getPortid() }, Integer.class);
				if (Check == 0) {
					jdbcTemplate.update(PortIsoQueryUtil.portCodesaved, portBean.getSector(), portBean.getPortid(), userDetails.getUserId());
					PortIsoResultBean.setSuccess(true);
					UserLog userLog = userlogDao.userLogForInsert(portBean, portBean.getSector() +"-"+ portBean.getPortid(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(portBean, userLog, null);
				} else {
					PortIsoResultBean.setMessage("Port Code Already Saved for This Sector...!");
					PortIsoResultBean.setSuccess(false);
				}

			}
			if (portBean.getTypeOfCustGrp().equals("C")) {
				int Check1 = jdbcTemplate.queryForObject(PortIsoQueryUtil.GET_DUPLICATE_CHECK, new Object[] { portBean.getSector(), portBean.getFromport(), portBean.getToport() },
						Integer.class);
				if (Check1 == 0) {
					jdbcTemplate.update(PortIsoQueryUtil.portsaved, portBean.getSector(), portBean.getFromport(), portBean.getToport(), userDetails.getUserId());
					PortIsoResultBean.setSuccess(true);
					UserLog userLog = userlogDao.userLogForInsert(portBean, portBean.getSector() +"-"+ portBean.getFromport() +"-"+ portBean.getToport(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(portBean, userLog, null);
				} else {
					PortIsoResultBean.setMessage("Port Code Already Saved for This Sector....!");
					PortIsoResultBean.setSuccess(false);
				}

			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}

		return PortIsoResultBean;
	}

	@Override
	public List<PortIsoBean> gettwoportlist(int limit, int offset) throws Exception {
		List<PortIsoBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(PortIsoQueryUtil.GET_TWO_PORT_LIST, new BeanPropertyRowMapper<>(PortIsoBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3727","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean delete(String qppid) throws Exception {
		boolean isdeleted = false;
		try {
			jdbcTemplate.update(PortIsoQueryUtil.delete_port, qppid);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@Override
	public List<PortIsoBean> getportisolist(int limit, int offset) throws Exception {
		List<PortIsoBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(PortIsoQueryUtil.GET_PORT_ISO_LIST, new BeanPropertyRowMapper<>(PortIsoBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean deleteportiso(String qppisoid) throws Exception {
		// TODO Auto-generated method stub
		boolean isdeleted = false;
		try {
			jdbcTemplate.update(PortIsoQueryUtil.delete_port_iso, qppisoid);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

}
