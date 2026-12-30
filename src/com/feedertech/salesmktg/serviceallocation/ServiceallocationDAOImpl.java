package com.feedertech.salesmktg.serviceallocation;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.userwise.UserwiseMsgUtil;

@Repository
public class ServiceallocationDAOImpl implements ServiceallocationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ServiceallocationDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public List<ServiceallocationBean> getServiceallocationList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<ServiceallocationBean> lFinyearBean = jdbcTemplate.query(ServiceallocationQueryUtil.sGetServiceAllocationValues,
					new BeanPropertyRowMapper<ServiceallocationBean>(ServiceallocationBean.class));
			return lFinyearBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List getService(String formCode, String userId) {
		List lServiceBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(ServiceallocationQueryUtil.sServiceDropDown, new Object[] { formCode, userId });

			for (Map row : rows) {
				ServiceallocationBean bean = new ServiceallocationBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lServiceBean.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getService", e);
		}
		return lServiceBean;
	}

	@Override
	public List getVessel() {
		List lVesselBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ServiceallocationQueryUtil.sVesselDropDown);
			for (Map row : rows) {
				ServiceallocationBean bean = new ServiceallocationBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lVesselBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lVesselBean;
	}

	@Override
	public List getVao() {
		List lVaoBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ServiceallocationQueryUtil.sVaoDropDown);

			for (Map row : rows) {
				ServiceallocationBean bean = new ServiceallocationBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lVaoBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVao", e);
		}
		return lVaoBean;
	}

	@Override
	public boolean addServiceAllocation(ServiceallocationRowBean objServiceallocationRowBean) throws Exception {
		boolean isAdded = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sIdAutoIncrement = "";
		String sDtlIdAutoIncrement = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String serviceCode = objServiceallocationRowBean.getService();

		try {
			List<ServiceallocationBean> temp = objServiceallocationRowBean.getServiceallocation();
			Iterator<ServiceallocationBean> iterator = temp.iterator();
			while (iterator.hasNext()) {
				ServiceallocationBean father = iterator.next();

				sIdAutoIncrement = jdbcTemplate.queryForObject(ServiceallocationQueryUtil.sIdAutoIncrement, String.class);
				String vesselCode = father.getVessel();
				String vaoCode = father.getVao();
				int capacity = father.getCpty();
				int tonnage = father.getTon();
				
				String createdby = userDetails.getUserId();

				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.VARCHAR };
				Object[] params = new Object[] { sIdAutoIncrement, serviceCode, vesselCode, vaoCode, capacity, tonnage, createdby };
				int row = jdbcTemplate.update(ServiceallocationQueryUtil.Add_ServiceAllocation_Head, params, types);

				Iterator<ServiceallocationDtlBean> childiter = father.getSlottable().iterator();
				if (temp != null && temp.size() > 0) {
					while (childiter.hasNext()) {
						ServiceallocationDtlBean child = childiter.next();
						Iterator<ServiceallocationBean> child1 = child.getSlotdetails().iterator();

						while (child1.hasNext()) {
							ServiceallocationBean mychild = child1.next();
							sDtlIdAutoIncrement = jdbcTemplate.queryForObject(ServiceallocationQueryUtil.sDtlIdAutoIncrement, String.class);
							String slotName = mychild.getSlot();
							int subtons = mychild.getTons();
							int subtues = mychild.getTues();

							int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER };
							Object[] params1 = new Object[] { sDtlIdAutoIncrement, sIdAutoIncrement, slotName, subtons, subtues };
							int row1 = jdbcTemplate.update(ServiceallocationQueryUtil.Add_ServiceAllocation_Detail, params1, types1);
						}
					}
				}
			}
			isAdded = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ServiceAllocation", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	@Override
	public ServiceallocationRowBean getValues(String objallocId) throws Exception {
		ServiceallocationRowBean objServiceallocationRowBean = new ServiceallocationRowBean();

		List<ServiceallocationBean> objMainData = new ArrayList<ServiceallocationBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ServiceallocationQueryUtil.GET_Service_Info, objallocId);
			for (Map row : rows) {
				List<ServiceallocationDtlBean> objServiceDtls = new ArrayList<ServiceallocationDtlBean>();
				ServiceallocationBean objHeaderData = new ServiceallocationBean();
				objServiceallocationRowBean.setService((String) row.get("service"));
				objHeaderData.setVessel((String) row.get("vessel"));
				objHeaderData.setVao((String) row.get("vao"));
				objHeaderData.setCpty(((BigDecimal) row.get("cpty")).intValue());
				objHeaderData.setTon(((BigDecimal) row.get("ton")).intValue());

				List<Map<String, Object>> rowdetail = jdbcTemplate.queryForList(ServiceallocationQueryUtil.GET_ServiceDtl_Info,
						new Object[] { row.get("allocation_id") });
				for (Map row1 : rowdetail) {
					ServiceallocationDtlBean objServiceDtl = new ServiceallocationDtlBean();
					objServiceDtl.setSlot((String) row1.get("slot"));
					objServiceDtl.setTues(((BigDecimal) row1.get("tues")).intValue());
					objServiceDtl.setTons(((BigDecimal) row1.get("tons")).intValue());
					objServiceDtls.add(objServiceDtl);

				}
				objHeaderData.setSlottable(objServiceDtls);
				objMainData.add(objHeaderData);
			}
			// }
			objServiceallocationRowBean.setServiceallocation(objMainData);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_LIST);
		}
		return objServiceallocationRowBean;
	}

	@Override
	public boolean deleteServiceAllocation(String allocId) throws CustomException {

		boolean issucces = false;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.update(ServiceallocationQueryUtil.sDeleteServiceDtl, allocId);

			jdbcTemplate.update(ServiceallocationQueryUtil.sDeleteServiceHeader, allocId);

			issucces = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean updateServiceAllocation(ServiceallocationRowBean objServiceallocationRowBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		String sIdAutoIncrement = "";
		String sDtlIdAutoIncrement = "";
		int deleteDtl = 0, deleteMaster = 0;
		String allocId = " ";

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String serviceCode = objServiceallocationRowBean.getService();

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ServiceallocationQueryUtil.sGetAllocationId, serviceCode);
			for (Map row : rows) {
				allocId = ((String) row.get("allocation_id"));

				String deleteDtlQuery = "delete from SERVICE_ALLOCATION_DTL where ALLOCATION_ID =  '" + allocId + "'";
				deleteDtl = jdbcTemplate.update(deleteDtlQuery);
				String deleteMstrQuery = "delete from SERVICE_ALLOCATION_MASTER where ALLOCATION_ID =  '" + allocId + "'";
				deleteMaster = jdbcTemplate.update(deleteMstrQuery);
			}

			if (deleteDtl != 0 || deleteMaster != 0) {

				List<ServiceallocationBean> temp = objServiceallocationRowBean.getServiceallocation();
				Iterator<ServiceallocationBean> iterator = temp.iterator();
				while (iterator.hasNext()) {
					ServiceallocationBean father = iterator.next();

					sIdAutoIncrement = jdbcTemplate.queryForObject(ServiceallocationQueryUtil.sIdAutoIncrement, String.class);
					String vesselCode = father.getVessel();
					String vaoCode = father.getVao();
					int capacity = father.getCpty();
					int tonnage = father.getTon();
					String createdby = userDetails.getUserId();

					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.VARCHAR };
					Object[] params = new Object[] { sIdAutoIncrement, serviceCode, vesselCode, vaoCode, capacity, tonnage, createdby };
					int row = jdbcTemplate.update(ServiceallocationQueryUtil.Add_ServiceAllocation_Head, params, types);

					Iterator<ServiceallocationDtlBean> childiter = father.getSlottable().iterator();
					if (temp != null && temp.size() > 0) {
						while (childiter.hasNext()) {
							ServiceallocationDtlBean child = childiter.next();
							Iterator<ServiceallocationBean> child1 = child.getSlotdetails().iterator();

							while (child1.hasNext()) {
								ServiceallocationBean mychild = child1.next();
								sDtlIdAutoIncrement = jdbcTemplate.queryForObject(ServiceallocationQueryUtil.sDtlIdAutoIncrement, String.class);
								String slotName = mychild.getSlot();
								int subtons = mychild.getTons();
								int subtues = mychild.getTues();

								int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER };
								Object[] params1 = new Object[] { sDtlIdAutoIncrement, sIdAutoIncrement, slotName, subtons, subtues };
								int row1 = jdbcTemplate.update(ServiceallocationQueryUtil.Add_ServiceAllocation_Detail, params1, types1);
							}
						}
					}
				}
			}
			isAdded = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ServiceAllocation", e);
			throw new CustomException(UserwiseMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}
}