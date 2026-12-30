package com.feedertech.operations.loading.mloslotmapping;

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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.Mlo;

@Repository
@Transactional
public class MloSlotMappingDAOImpl implements MloSlotMappingDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(MloSlotMappingDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<Mlo> getMloShortNameList() {
		List<Mlo> mloShortNameList = new ArrayList<Mlo>();
		try {
			mloShortNameList = jdbcTemplate.query(MloSlotMappingQueryUtil.SELECT_MLO_SHORT_NAME, new BeanPropertyRowMapper<Mlo>(Mlo.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMloShortNameList", e.getMessage());
		}
		return mloShortNameList;
	}

	@Override
	public List<MloSlotMapping> getMloSlotMappingList(String mloCode, String slotCode) {
		List<MloSlotMapping> mloSlotMappingList = new ArrayList<MloSlotMapping>();
		try {
			mloSlotMappingList = jdbcTemplate.query(MloSlotMappingQueryUtil.SELECT_MLO_SLOT_MAPPING_BY_MLO_CODE,
					new BeanPropertyRowMapper<MloSlotMapping>(MloSlotMapping.class), mloCode, slotCode);
			
			try {
				auditLogDao.auditLogForInsertList("", "F0085", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMloSlotMappingList", e.getMessage());
		}
		return mloSlotMappingList;
	}

	@Override
	public LoadingResultBean insertMloSlotMapping(LoadingResultBean loadingResultBean) {
		LoadingResultBean resultBean = new LoadingResultBean();
		try {
			for (MloSlotMapping mloSlotMapping : loadingResultBean.getDeletedList()) {
				jdbcTemplate.update(MloSlotMappingQueryUtil.DELETE_MLO_SLOT_MAPPING, mloSlotMapping.getTempportIsoCode(),
						mloSlotMapping.getTempMloIsoCode(), loadingResultBean.getMloCode(), loadingResultBean.getSlotCode());
			}
			for (MloSlotMapping mloSlotMapping : loadingResultBean.getMloSlotMappingList()) {
				if (mloSlotMapping.getPortIsoCode() != null && !mloSlotMapping.getPortIsoCode().isEmpty() && mloSlotMapping.getMloIsoCode() != null
						&& !mloSlotMapping.getMloIsoCode().isEmpty()) {
					if (mloSlotMapping.getFlag().equals("S")) {
						jdbcTemplate.update(MloSlotMappingQueryUtil.INSERT_MLO_SLOT_MAPPING, loadingResultBean.getMloCode(),
								mloSlotMapping.getPortIsoCode(), mloSlotMapping.getMloIsoCode(), mloSlotMapping.getCreatedBy(),
								loadingResultBean.getSlotCode());
					} else if (mloSlotMapping.getFlag().equals("U")) {
						jdbcTemplate.update(MloSlotMappingQueryUtil.UPDATE_MLO_SLOT_MAPPING, mloSlotMapping.getPortIsoCode(),
								mloSlotMapping.getMloIsoCode(), loadingResultBean.getMloCode(), mloSlotMapping.getTempportIsoCode(),
								mloSlotMapping.getTempMloIsoCode(), loadingResultBean.getSlotCode());
					}
				}
			}
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			e.printStackTrace();
			if (e.getMessage() != null) {
				resultBean.setMessage("exists");
			}
			//LOGGER.error("Error in insertMloSlotMapping", e.getMessage());
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public List<String> getPortIsoCodeList(boolean isAgent, String userPort) {
		List<String> portIsoCodeList = new ArrayList<String>();
		try {
			List<Map<String, Object>> list = null;
			if (isAgent == false) {
				list = jdbcTemplate.queryForList(MloSlotMappingQueryUtil.getPortIsoCode(null));
			} else if (userPort != null && !userPort.isEmpty()) {
				list = jdbcTemplate.queryForList(MloSlotMappingQueryUtil.getPortIsoCode(userPort));
			}
			for (Map<String, Object> obj : list) {
				if (obj.get("port_code") != null) {
					portIsoCodeList.add(obj.get("port_code").toString());
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortIsoCodeList", e.getMessage());
		}
		return portIsoCodeList;
	}

	@Override
	public List<MloSlotMapping> getMloSlotMapByPortIsoCode(String portIsoCode) {
		List<MloSlotMapping> mloSlotMappingList = new ArrayList<MloSlotMapping>();
		try {
			mloSlotMappingList = jdbcTemplate.query(MloSlotMappingQueryUtil.SELECT_MLO_SLOT_MAPPING_BY_PORT_ISO_CODE,
					new BeanPropertyRowMapper<MloSlotMapping>(MloSlotMapping.class), portIsoCode);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMloSlotMappingList", e.getMessage());
		}
		return mloSlotMappingList;
	}

	@Override
	public LoadingResultBean deleteMloSlotMapping(String portIsoCode) {
		LoadingResultBean resultBean = new LoadingResultBean();
		try {
			jdbcTemplate.update(MloSlotMappingQueryUtil.DELETE_MLO_SLOT_MAPPING_BY_PORT_ISO_CODE, portIsoCode);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in updateMloSlotMapping", e.getMessage());
		}
		return resultBean;
	}

	@Override
	public List<Mlo> getSlotList() {
		List<Mlo> slotList = new ArrayList<Mlo>();
		try {
			slotList = jdbcTemplate.query(MloSlotMappingQueryUtil.SELECT_SLOT_LIST, new BeanPropertyRowMapper<Mlo>(Mlo.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMloShortNameList", e.getMessage());
		}
		return slotList;
	}
}
