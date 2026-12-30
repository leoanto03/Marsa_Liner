package com.feedertech.operation.dpa.portnet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.user.UserDetail;
import com.google.gson.Gson;

@Repository
public class PortNetDAOImpl implements PortNetDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortNetDAOImpl.class);
//	@Autowired
//	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<CommonUtilityBean> getVoyage(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_VOYAGE + " WHERE voyage_id like '%"
					+ voyage.toUpperCase() + "%'  and rownum<=10 ORDER BY voyage_id");

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				bean.setSectorCode((String) row.get("sector_id"));
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public boolean checkVesselVoyage(String vessel, String voyage) {
		int count = 0;
		boolean result = false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.CHECK_VESSEL_VOYAGE, new Object[] { convertNullString(vessel).trim(), convertNullString(voyage).trim()});

			for (Map row : rows) {

				count = Integer.parseInt(String.valueOf(row.get("countdata")));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		if (count > 0) {
			result = true;
		}
		return result;
	}

	@Override
	public List<CommonUtilityBean> getVoyagePort(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_VOYAGE_PORT, new Object[] { voyage });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("portisodata"));
				bean.setText((String) row.get("portdata"));
				bean.setPortseq((String) row.get("portdata"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public HashMap<String, String> getPortMaster() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_PORT);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("port_code")), String.valueOf(row.get("port_code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getSlotAct() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_SLOT_ACT);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("mlo_short_name")), String.valueOf(row.get("mlo_short_name")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getSubSlotAct() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_SUB_SLOT_ACT);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("mlo_short_name")), String.valueOf(row.get("mlo_short_name")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getStack() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_STACK);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("code")), String.valueOf(row.get("code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getPortNetData() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_PORT_NET_DATA);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("portseq")) + "-" + String.valueOf(row.get("load_voyage")) + "-" + String.valueOf(row.get("podseq")),
						String.valueOf(row.get("load_voyage")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public String insertPortNetData(ArrayList<PortNetBean> list, String path) throws Exception {
		String alertMsg = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);	
			int msgid=1;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_MAX_MSG_ID);
			for (Map row : rows) {
				msgid=(int) checkDoubleData(String.valueOf(row.get("msgid")));
			}
			
			String voyage = "";
			for (int i = 0; i < list.size(); i++) {
				PortNetBean bean = list.get(i);
				String og = "N";
				if (!convertNullString(bean.getSlotLoss()).isEmpty() && !convertNullString(bean.getSlotLoss()).equalsIgnoreCase("N")) {
					og = "Y";

				}

				if (!convertNullString(bean.getSlotLoss()).isEmpty() && !convertNullString(bean.getSlotLoss()).equalsIgnoreCase("N")) {

				} else {
					bean.setSlotLoss("0");
				}
				voyage = bean.getVoyage();
			
			jdbcTemplate
						.update(PortNetQueryUtil.INSERT_PORTNET_MSG, new Object[] { i + 1,msgid,  bean.getVessel(), bean.getVoyage(),
								getDoubleValue(bean.getPolseq()), bean.getSailedDate(), bean.getMlo(), getDoubleValue(bean.getContainerNo()),
								getDoubleValue(bean.getIsoCode()), checkDoubleData(bean.getWeight()), bean.getPol(), bean.getPod(), bean.getFpod(),
								getDoubleValue(bean.getStowage()), bean.getTemp(), convertNullString(bean.getSlotact()), bean.getSlotLoss(), convertNullString(bean.getRemarks()).replace("'", "") ,
								checkDoubleData(getDoubleValue(bean.getSize())), convertNullString(bean.getContType()), bean.getClas(), convertNullString(bean.getPot()), convertNullString(bean.getStack()), bean.getPol(),
								path, getDoubleValue(bean.getPodseq()), bean.getSubslot(), og, userId,bean.getVgm(),bean.getSigning_Party(),bean.getWeight_Method(),bean.getRefNumber(),bean.getShipmentterm(),bean.getSpecial(), bean.getUnNo() });

			}
			PortNetResultBean bean = new PortNetResultBean();

			String json = new Gson().toJson(list);
			bean.setPortNetData(json);

			UserLog userLog = userlogDao.userLogForInsert(bean, voyage, userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);

			alertMsg = "Excel file uploaded successfully.";
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return alertMsg;
	}
	public double checkDoubleData(String value) {
		double val=0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 :Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	@Override
	public List<PortNetBean> getGridPortNetData() {
		List<PortNetBean> lbean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_PORT_NET);

			for (Map row : rows) {
				PortNetBean bean = new PortNetBean();
				bean.setId(String.valueOf(row.get("msg_id")));
				bean.setPol(String.valueOf(row.get("LOADING_PORT")));
				bean.setPolseq(String.valueOf(row.get("PORT_SEQUENCE")));
				bean.setVessel(String.valueOf(row.get("load_vessel")));
				bean.setVoyage(String.valueOf(row.get("load_voyage")));
				lbean.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lbean;
	}

	@Override
	public List<PortNetBean> searchGridPortNetData(PortNetBean obj) {
		List<PortNetBean> lbean = new ArrayList<>();
		try {

			String wherecondith = "";
			if (!convertNullString(obj.getVessel()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where load_vessel ='" + obj.getVessel() + "'";
				} else {
					wherecondith = wherecondith + " and load_vessel ='" + obj.getVessel() + "'";
				}
			}

			if (!convertNullString(obj.getVoyage()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where load_voyage ='" + obj.getVoyage() + "'";
				} else {
					wherecondith = wherecondith + " and load_voyage ='" + obj.getVoyage() + "'";
				}
			}

			if (!convertNullString(obj.getPort()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where PORT_SEQUENCE||'-'||LOADING_PORT  ='" + obj.getPort() + "'";
				} else {
					wherecondith = wherecondith + " and PORT_SEQUENCE||'-'||LOADING_PORT ='" + obj.getPort() + "'";
				}
			}

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.SEARCH_PORT_NET + wherecondith);

			for (Map row : rows) {
				PortNetBean bean = new PortNetBean();
				bean.setId(String.valueOf(row.get("msg_id")));
				bean.setPol(String.valueOf(row.get("LOADING_PORT")));
				bean.setPolseq(String.valueOf(row.get("PORT_SEQUENCE")));
				bean.setVessel(String.valueOf(row.get("load_vessel")));
				bean.setVoyage(String.valueOf(row.get("load_voyage")));
				lbean.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lbean;
	}

	private String convertNullString(String value) {
		try {
			if (!value.trim().equals("null") && value.trim() != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			// e.printStackTrace();
			value = "";

		}

		return value;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	@Override
	public boolean deletePortNet(PortNetBean bean) {
		boolean result = false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(PortNetQueryUtil.DELETE_PORT_MSG, new Object[] { bean.getVoyage(), bean.getPol(), Integer.parseInt(bean.getPolseq())
					});
			jdbcTemplate.update(PortNetQueryUtil.DELETE_PORT_NET, new Object[] { bean.getVoyage(), bean.getPol(), bean.getPolseq() });

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			UserLog userLog = userlogDao.userLogForDelete(bean, bean.getVoyage(), userId);
			auditLogDao.auditLogForDelete(bean, userLog, bean.getVoyage());

			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getContainerNoList(String voyage, String pol, int parseInt) {
		List<String> containerNoList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortNetQueryUtil.GET_CONTAINER_NO, new Object[] { voyage, pol, parseInt });
			for (Map row : rows) {

				containerNoList.add(row.get("box_no").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return containerNoList;
	}
}
