package com.feedertech.danaos;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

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
public class DanaosMappingDAOImpl implements DanaosMappingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DanaosMappingDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public DanaosMappingResultBean getIwsAcHead() {
		// TODO Auto-generated method stub
		DanaosMappingResultBean iwsAcHeadList = new DanaosMappingResultBean();
		List iwsAcHeadRequest = new ArrayList();
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			iwsAcHeadRequest = jdbcTemplate.query(DanaosMappingQueryUtil.getIwsAcHead, new BeanPropertyRowMapper<DanaosMappingBean>(DanaosMappingBean.class));
			iwsAcHeadList.setIwsAcHeadList(iwsAcHeadRequest);
			iwsAcHeadList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in POL", e);
		}
		return iwsAcHeadList;
	}

	@Override
	public DanaosMappingResultBean getDanoasAcHead() {
		// TODO Auto-generated method stub
		DanaosMappingResultBean danoasAcHeadList = new DanaosMappingResultBean();
		List danoasAcHeadRequest = new ArrayList();
		try {
			danoasAcHeadRequest = jdbcTemplate.query(DanaosMappingQueryUtil.getIwsAcHead1, new BeanPropertyRowMapper<DanaosMappingBean>(DanaosMappingBean.class));
			danoasAcHeadList.setDanoasAcHeadList(danoasAcHeadRequest);
			danoasAcHeadList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in POL", e);
		}
		return danoasAcHeadList;
	}

	@Override
	public DanaosMappingResultBean getDanaosSupplier() {
		// TODO Auto-generated method stub
		DanaosMappingResultBean danaosSupplierList = new DanaosMappingResultBean();
		List<DanaosMappingBean> danoasSupplierRequest = new ArrayList<DanaosMappingBean>();
		try {
			danoasSupplierRequest = jdbcTemplate.query(DanaosMappingQueryUtil.getIwsAcHead3, new BeanPropertyRowMapper<DanaosMappingBean>(DanaosMappingBean.class));
			danaosSupplierList.setDanaosSupplierList(danoasSupplierRequest);
			danaosSupplierList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in POL", e);
		}
		return danaosSupplierList;
	}

	@Override
	public DanaosMappingResultBean getIWSSupplier() {
		// TODO Auto-generated method stub
		DanaosMappingResultBean iwsSupplierList = new DanaosMappingResultBean();
		List iwsSupplierRequest = new ArrayList();
		try {
			iwsSupplierRequest = jdbcTemplate.query(DanaosMappingQueryUtil.getIwsAcHead2, new BeanPropertyRowMapper<DanaosMappingBean>(DanaosMappingBean.class));
			iwsSupplierList.setIwsSupplierList(iwsSupplierRequest);
			iwsSupplierList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in POL", e);
		}
		return iwsSupplierList;
	}

	@Override
	public boolean addSimaAccMapping(DanaosMappingBean objDanaosMappingBean) {
		// TODO Auto-generated method stub
		boolean issucces = false;
		int value = 0;
		try {
			String IWS_ACC_HEAD_CODE = objDanaosMappingBean.getIwsAccountHead();
			String IWS_ACC_HEAD_NAME = objDanaosMappingBean.getIwsAccountHeadName();
			String DANAOS_ACC_HEAD_NAME = objDanaosMappingBean.getDanaosAccountHeadName();
			value = jdbcTemplate.update(DanaosMappingQueryUtil.insertIWSDanaosAccountHead, new Object[] { IWS_ACC_HEAD_CODE, IWS_ACC_HEAD_NAME, DANAOS_ACC_HEAD_NAME });
			if (value != 0) {
				issucces = true;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);

		}
		return issucces;
	}

	@Override
	public boolean addSimaSupplierMapping(DanaosMappingBean objDanaosMappingBean) {
		// TODO Auto-generated method stub
		boolean issucces = false;
		int value = 0;
		try {
			String IWS_SUPPLIER_CODE = objDanaosMappingBean.getIwsSupplier();
			String IWS_SUPPLIER_NAME = objDanaosMappingBean.getIwsSupplierName();
			String DANAOS_SUPPLIER_NAME = objDanaosMappingBean.getDanaosSupplierName();
			value = jdbcTemplate.update(DanaosMappingQueryUtil.insertIWSDanaosSupplier, new Object[] { IWS_SUPPLIER_CODE, IWS_SUPPLIER_NAME, DANAOS_SUPPLIER_NAME });
			if (value != 0) {
				issucces = true;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);

		}
		return issucces;
	}

	@Override
	public List<DanaosMappingBean> getAccMappingList(int limit, int offset) throws CustomException {
		// TODO Auto-generated method stub
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<DanaosMappingBean> lIwsAcHeadList = jdbcTemplate.query(DanaosMappingQueryUtil.getIwsDanaosAccHeadList, new BeanPropertyRowMapper<DanaosMappingBean>(DanaosMappingBean.class));
			return lIwsAcHeadList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0218","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

	@Override
	public List<DanaosMappingBean> getSupplierMappingList(int limit, int offset) throws CustomException {
		// TODO Auto-generated method stub
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<DanaosMappingBean> lIwsAcHeadList = jdbcTemplate.query(DanaosMappingQueryUtil.getIwsDanaosSupplier, new BeanPropertyRowMapper<DanaosMappingBean>(DanaosMappingBean.class));
			return lIwsAcHeadList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0218","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

}
