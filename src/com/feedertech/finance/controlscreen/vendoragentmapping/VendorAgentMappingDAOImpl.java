package com.feedertech.finance.controlscreen.vendoragentmapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;

@Repository
public class VendorAgentMappingDAOImpl implements VendorAgentMappingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VendorAgentMappingDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<VendorAgentMappingBean> getEmpList() throws CustomException {
		List<VendorAgentMappingBean> emplList = new ArrayList<>();
		try {

			emplList = jdbcTemplate.query(VendorAgentMappingQueryUtil.GETEMPLIST, new BeanPropertyRowMapper<>(VendorAgentMappingBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in EMP LIST", e);
		}
		return emplList;
	}

	@Override
	public List<VendorAgentMappingBean> getVendorList() throws CustomException {
		List<VendorAgentMappingBean> vendorList = new ArrayList<>();
		try {

			vendorList = jdbcTemplate.query(VendorAgentMappingQueryUtil.GETVENDORLIST, new BeanPropertyRowMapper<>(VendorAgentMappingBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in EMP LIST", e);
		}
		return vendorList;
	}

	@Override
	public VendorAgentMappingResultBean sInsertVendoragentMappingDetails(VendorAgentMappingResultBean objBean) {
		VendorAgentMappingResultBean Bean= new VendorAgentMappingResultBean();
		
		boolean success = false;
		String vendorid=" ";
		String smessage="";
	
			
			
	
			try {
				jdbcTemplate = new JdbcTemplate(dataSource);
				
				Integer count= jdbcTemplate.queryForObject(VendorAgentMappingQueryUtil.GET_COUNT,new Object[] {objBean.getEmpId(),objBean.getVendorCode()},Integer.class);				
				
				List<Map<String, Object>> rowData = jdbcTemplate.queryForList(VendorAgentMappingQueryUtil.CHECK_VENDORID, new Object[] {objBean.getVendorCode() });
				for (Map<String, Object> row : rowData) {
					vendorid = (String) row.get("vendor_code");
				}

				if(count==0) {
				
				
			       int saved = jdbcTemplate.update(VendorAgentMappingQueryUtil.SAVE_VENDORAGENTMAPPING,
					    new Object[] {objBean.getEmpId(),vendorid,objBean.getVendorCode() });

			       Bean.setSuccess(true);
			
				}else {
					Bean.setMessage("Employee already mapped with vendor");
					Bean.setSuccess(false);
					//smessage="Employee detail already exist";
				}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in SaveCollection", e);
		}
		return Bean;

		
		
	}

	@Override
	public List getVendorAgentMappingList() {
		List<VendorAgentMappingBean> ObjVendorMappingList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ObjVendorMappingList= jdbcTemplate.query(VendorAgentMappingQueryUtil.sGetVendorAgentMappingList,  new BeanPropertyRowMapper<>(
					VendorAgentMappingBean.class));
			auditLogDao.auditLogForInsertList(new Object(), "F3806", "", "LIST");
			return ObjVendorMappingList;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
	}
		return ObjVendorMappingList;
	}
	
	@Override
	public void deleteVendorAgentMapping(String empId, String vendorCode) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String vendorId = jdbcTemplate.queryForObject(VendorAgentMappingQueryUtil.GET_VENDOR_ID, new Object[] {vendorCode}, String.class);
			jdbcTemplate.update(VendorAgentMappingQueryUtil.DELETE_VENDOR_AGENT_MAPPING, empId, vendorId, vendorCode);
		} catch(Exception e) {
			System.out.println("Error while deleting vendor mapping");
			e.printStackTrace();
			throw e;
		}
	}
	
}
