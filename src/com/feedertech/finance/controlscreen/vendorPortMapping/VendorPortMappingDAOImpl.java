package com.feedertech.finance.controlscreen.vendorPortMapping;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.google.common.base.Joiner;

@Repository
public class VendorPortMappingDAOImpl implements VendorPortMappingDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public VendorPortMappingResultBean getVendorList() {
		VendorPortMappingResultBean resultBean = new VendorPortMappingResultBean();
		List<VendorPortMappingBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(VendorPortMappingQueryUtil.sVendorDropDown, new BeanPropertyRowMapper<>(VendorPortMappingBean.class));
			resultBean.setVendorList(companyList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			// LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public VendorPortMappingResultBean addVendorPortMap(VendorPortMappingBean objVendorPortMappingBean) throws CustomException {
		VendorPortMappingResultBean objVendorPortMapping = new VendorPortMappingResultBean();
		int val = 1;
		List<String> mulPortVal = objVendorPortMappingBean.getMulPort();
		try {
			String vendorCode = objVendorPortMappingBean.getVendorCode();
			String portStr = Joiner.on(",").join(mulPortVal);
			int count = jdbcTemplate.queryForObject(VendorPortMappingQueryUtil.getVendorAcctCodeCount, new Object[] { vendorCode.trim() }, Integer.class);
			int count1 = jdbcTemplate.queryForObject(VendorPortMappingQueryUtil.getVendorCodeExists, new Object[] { vendorCode.trim() }, Integer.class);
			if (count > 0) {
				if (count1 == 0) {
					String query1 = jdbcTemplate.queryForObject(VendorPortMappingQueryUtil.getVendorAcctCode, new Object[] { vendorCode.trim() }, String.class);
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { vendorCode.trim(), query1.trim(), portStr.trim() };
					val = jdbcTemplate.update(VendorPortMappingQueryUtil.sAddVendorPortMap, params, types);
					objVendorPortMapping.setSuccess(true);
				} else {
					objVendorPortMapping.setMessage("This Vendor already exists. Kindly try to update.");
				}
			} else {
				objVendorPortMapping.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVendorPortMapping;
	}

	@SuppressWarnings("deprecation")
	@Override
	public List<VendorPortMappingBean> getVendorPortMappingList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<VendorPortMappingBean> lVendorPortMappingBean = jdbcTemplate.query(VendorPortMappingQueryUtil.getVendorPortMapList,
					new BeanPropertyRowMapper<>(VendorPortMappingBean.class));
			auditLogDao.auditLogForInsertList(new Object(), "F3722", "", "LIST");
			return lVendorPortMappingBean;
		} catch (DataAccessException e) {
			// LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				VendorPortMappingBean beanLog = new VendorPortMappingBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	@Override
	public boolean deleteVendorPortMapping(String vendorCode) throws CustomException {
		boolean issucces = false;
		int val = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(VendorPortMappingQueryUtil.deleteVendorPortMapping, vendorCode);
			if (val != 0) {
				issucces = true;
			} else {
				issucces = false;
			}
		} catch (DataAccessException e) {
			// LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public VendorPortMappingBean getEditVendorPortMappingValues(String vendorCode) throws CustomException {
		VendorPortMappingBean objBean = new VendorPortMappingBean();
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { vendorCode };
			Map row = jdbcTemplate.queryForMap(VendorPortMappingQueryUtil.sEditVendorPortMap, params, types);

			objBean.setVendorCode((String) row.get("vendorCode"));
			objBean.setVendorName((String) row.get("vendorName"));
			String portsList = (String) row.get("port");
			if (StringUtils.isNotBlank(portsList)) {
				String arrass[] = portsList.split(",");
				List alresult = new ArrayList();
				for (int i = 0; i < arrass.length; i++) {
					alresult.add(arrass[i]);
				}
				objBean.setMulPort(alresult);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public boolean updateVendorPortMapping(VendorPortMappingBean objVendorPortMappingBean) throws CustomException {
		boolean issucces = false;
		int val = 0;
		List<String> mulPortVal = objVendorPortMappingBean.getMulPort();
		try {
			String vendorCode = objVendorPortMappingBean.getVendorCode();
			String portStr = Joiner.on(",").join(mulPortVal);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { portStr, vendorCode };
			val = jdbcTemplate.update(VendorPortMappingQueryUtil.sUpdateVendorPortMapping, params, types);
			issucces = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public void insertFiles(String journalNumber, String fileName, String originalDestinationPath) {
		try {
			jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { journalNumber, fileName, originalDestinationPath });
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
