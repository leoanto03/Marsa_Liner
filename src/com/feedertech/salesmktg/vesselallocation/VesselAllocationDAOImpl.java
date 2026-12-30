package com.feedertech.salesmktg.vesselallocation;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class VesselAllocationDAOImpl implements VesselAllocationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselAllocationDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<VesselAllocationBean> getVesselAllocationList(int limit, int offset) throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<VesselAllocationBean> lVesselAllocationBean = jdbcTemplate.query(VesselAllocationQueryUtil.GetVesselAllocationList,
					new BeanPropertyRowMapper<VesselAllocationBean>(VesselAllocationBean.class));
			System.out.println("" + lVesselAllocationBean);
			return lVesselAllocationBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public VesselAllocationResultBean getSlot() throws Exception {

		VesselAllocationResultBean resultBean = new VesselAllocationResultBean();
		List<VesselAllocationBean> slotList = new ArrayList<VesselAllocationBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			slotList = jdbcTemplate.query(VesselAllocationQueryUtil.GET_SLOT, new BeanPropertyRowMapper<VesselAllocationBean>(
					VesselAllocationBean.class));
			resultBean.setSlotList(slotList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public VesselAllocationResultBean getPort(String charterTermsVoyage) throws Exception {

		VesselAllocationResultBean resultBean = new VesselAllocationResultBean();
		List<VesselAllocationBean> portList = new ArrayList<VesselAllocationBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			portList = jdbcTemplate.query(VesselAllocationQueryUtil.GET_PORT, new BeanPropertyRowMapper<VesselAllocationBean>(
					VesselAllocationBean.class), new Object[] { charterTermsVoyage });
			resultBean.setPortList(portList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public boolean insertVesselAllocation(VesselAllocationDetailBean objVesselAllocationDTO) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		String getVesselAllocAutoIncrement = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String createdBy = userDetails.getUserId();

			if (objVesselAllocationDTO.lvesselallocation.size() > 0) {
				List<VesselAllocationBean> lvesselBean = objVesselAllocationDTO.getLvesselallocation();

				for (int index = 0; index < lvesselBean.size(); index++) {

					getVesselAllocAutoIncrement = jdbcTemplate.queryForObject(VesselAllocationQueryUtil.sGetAutoGenerateNumber, String.class);

					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { getVesselAllocAutoIncrement, objVesselAllocationDTO.getCharterTermsVoyage(),
							lvesselBean.get(index).getSlotName(), lvesselBean.get(index).getTeus(),
							Double.parseDouble(lvesselBean.get(index).getWeight()), Double.parseDouble(lvesselBean.get(index).getRateteus()),
							Double.parseDouble(lvesselBean.get(index).getRateweight()), createdBy, lvesselBean.get(index).getPol(),
							lvesselBean.get(index).getPod() };
					value = jdbcTemplate.update(VesselAllocationQueryUtil.sInsertVesselAllocation, params, types);
					if (value != 0) {
						issucces = true;
						UserLog userLog = userlogDao.userLogForInsert(lvesselBean.get(index), getVesselAllocAutoIncrement, userDetails.getUserId());
						auditLogDao.auditLogForInsert(lvesselBean.get(index), userLog, null);
					}

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;

	}

	@Override
	public VesselAllocationDetailBean getVesselAllocationEditList(String charterTermsVoyage) {

		VesselAllocationDetailBean objVesselAllocationDetailBean = new VesselAllocationDetailBean();
		List<VesselAllocationBean> lVesselAllocation = new ArrayList<VesselAllocationBean>();
		VesselAllocationBean objVesselAllocationBean = new VesselAllocationBean();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String vesselCode = jdbcTemplate.queryForObject(VesselAllocationQueryUtil.sGetEditVesselAllocation, new Object[] { charterTermsVoyage },
					String.class);
			objVesselAllocationDetailBean.setVesselCode(vesselCode);

			String sectorName = jdbcTemplate.queryForObject(VesselAllocationQueryUtil.GET_SERVICE, new Object[] { charterTermsVoyage }, String.class);
			objVesselAllocationDetailBean.setSectorName(sectorName);
			objVesselAllocationDetailBean.setCharterTermsVoyage(charterTermsVoyage);

			List<Map<String, Object>> lVesselAllocDetails = jdbcTemplate.queryForList(VesselAllocationQueryUtil.sGetVesselAllocationDetailsList,
					new Object[] { charterTermsVoyage });

			for (Map<String, Object> row : lVesselAllocDetails) {
				objVesselAllocationBean = new VesselAllocationBean();
				objVesselAllocationBean.setSlotName(row.get("slotCode").toString());
				objVesselAllocationBean.setSlotCode(row.get("slotName").toString());
				objVesselAllocationBean.setTeus(row.get("teus").toString());
				objVesselAllocationBean.setWeight(row.get("weight").toString());
				objVesselAllocationBean.setRateteus(row.get("rateteus").toString());
				objVesselAllocationBean.setRateweight(row.get("rateweight").toString());
				objVesselAllocationBean.setPol(row.get("pol").toString());
				objVesselAllocationBean.setPod((String) row.get("pod"));
				objVesselAllocationBean.setVesselUtilCode((String) row.get("vesselUtilCode"));
				objVesselAllocationBean.setCharterTermsVoyage(charterTermsVoyage);
				lVesselAllocation.add(objVesselAllocationBean);
			}
			objVesselAllocationDetailBean.setLvesselallocation(lVesselAllocation);
		} catch (Exception ae) {
			ae.printStackTrace();

		}
		return objVesselAllocationDetailBean;

	}

	@Override
	public boolean updateVesselAllocation(VesselAllocationDetailBean objVesselAllocationDTO) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0, deleteValue = 0;
		String getVesselAllocAutoIncrement = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = userDetails.getUserId();
			String createdBy = userDetails.getUserId();
			VesselAllocationDetailBean oldBean = getVesselAllocationEditList(objVesselAllocationDTO.getCharterTermsVoyage());
			List<VesselAllocationBean> oldVessel = oldBean.getLvesselallocation();
			if (objVesselAllocationDTO.lvesselallocation.size() > 0) {
				List<VesselAllocationBean> lvesselBean = objVesselAllocationDTO.getLvesselallocation();

				for (int index = 0; index < lvesselBean.size(); index++) {

					if (lvesselBean.get(index).getVesselUtilCode() != null && lvesselBean.get(index).getVesselUtilCode() != "") {

						int[] types = new int[] { Types.VARCHAR, Types.INTEGER, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
						Object[] params = new Object[] { lvesselBean.get(index).getSlotName(), lvesselBean.get(index).getTeus(),
								Double.parseDouble(lvesselBean.get(index).getWeight()), Double.parseDouble(lvesselBean.get(index).getRateteus()),
								Double.parseDouble(lvesselBean.get(index).getRateweight()), modifiedBy, lvesselBean.get(index).getPol(),
								lvesselBean.get(index).getPod(), lvesselBean.get(index).getVesselUtilCode(),
								objVesselAllocationDTO.getCharterTermsVoyage() };

						value = jdbcTemplate.update(VesselAllocationQueryUtil.sUpdateVesselAllocation, params, types);

						if (value != 0) {
							issucces = true;
							for(VesselAllocationBean bean : oldVessel){
								if(bean.getVesselUtilCode().equals(lvesselBean.get(index).getVesselUtilCode())){
									UserLog userLog = userlogDao.userLogForUpdate(bean, lvesselBean.get(index), objVesselAllocationDTO.getCharterTermsVoyage(), userDetails.getUserId());
									auditLogDao.auditLogForUpdate(bean, lvesselBean.get(index), userLog, null);
								}
							}
						}

					} else {

						getVesselAllocAutoIncrement = jdbcTemplate.queryForObject(VesselAllocationQueryUtil.sGetAutoGenerateNumber, String.class);

						int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.DOUBLE, Types.DOUBLE,
								Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
						Object[] params = new Object[] { getVesselAllocAutoIncrement, objVesselAllocationDTO.getCharterTermsVoyage(),
								lvesselBean.get(index).getSlotName(), lvesselBean.get(index).getTeus(),
								Double.parseDouble(lvesselBean.get(index).getWeight()), Double.parseDouble(lvesselBean.get(index).getRateteus()),
								Double.parseDouble(lvesselBean.get(index).getRateweight()), createdBy, lvesselBean.get(index).getPol(),
								lvesselBean.get(index).getPod() };
						value = jdbcTemplate.update(VesselAllocationQueryUtil.sInsertVesselAllocation, params, types);

						if (value != 0) {
							issucces = true;
							UserLog userLog = userlogDao.userLogForInsert(lvesselBean.get(index), getVesselAllocAutoIncrement, userDetails.getUserId());
							auditLogDao.auditLogForInsert(lvesselBean.get(index), userLog, null);
						}
					}

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return issucces;

	}

	@Override
	public boolean deleteVesselAllocation(String charterTermsVoyage) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		try {
			VesselAllocationDetailBean oldBean = getVesselAllocationEditList(charterTermsVoyage);
			List<VesselAllocationBean> oldVessel = oldBean.getLvesselallocation();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(VesselAllocationQueryUtil.sDeleteVesselAllocation, charterTermsVoyage);

			if (value != 0) {
				issucces = true;
				for(VesselAllocationBean bean : oldVessel){
					UserLog userLog = userlogDao.userLogForDelete(bean, charterTermsVoyage, userDetails.getUserId());
					auditLogDao.auditLogForDelete(bean, userLog, null);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public VesselAllocationResultBean getvessel(String formCode, String userId) throws Exception {
		VesselAllocationResultBean resultBean = new VesselAllocationResultBean();
		List<VesselAllocationBean> vesselList = new ArrayList<VesselAllocationBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vesselList = jdbcTemplate.query(VesselAllocationQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<VesselAllocationBean>(
					VesselAllocationBean.class), formCode, userId);
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public VesselAllocationResultBean getvoyage(String vesselCode) throws Exception {
		VesselAllocationResultBean resultBean = new VesselAllocationResultBean();
		List<VesselAllocationBean> voyageList = new ArrayList<VesselAllocationBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(VesselAllocationQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<VesselAllocationBean>(
					VesselAllocationBean.class), new Object[] { vesselCode });
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
}