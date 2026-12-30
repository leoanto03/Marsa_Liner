package com.feedertech.operation.dpa.portmsg;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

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
public class PortMsgDAOImpl implements PortMsgDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortMsgDAOImpl.class);
	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<CommonUtilityBean> getVessel() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_VESSEL);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("vessel_code"));
				bean.setText((String) row.get("vessel_code") + "-" + (String) row.get("vessel_name"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String vessel) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_VOYAGE, new Object[] { vessel });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getSlot() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_SLOT);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("mlo_short_name"));
				bean.setText((String) row.get("mlo_short_name"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getVoyagePort(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_PORT, new Object[] { voyage });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("portdetails"));
				bean.setText((String) row.get("portdetails"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<PortMsgBean> getPortNetData(PortMsgBean bean) {
		List<PortMsgBean> lPortMsgBean = new ArrayList<PortMsgBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String whereCondition = "";
			if (!checkNullValue(bean.getContainerNo()).isEmpty()) {
				whereCondition = whereCondition + " and box_no='" + bean.getContainerNo() + "'";
			}

			if (!checkNullValue(bean.getPod()).isEmpty()) {

				int integerPlaces = bean.getPod().indexOf('-');

				String decimalPlaces = bean.getPod().substring(integerPlaces + 1, bean.getPod().length());

				whereCondition = whereCondition + " and DISC_PORT='" + decimalPlaces + "'";
			}
			System.out.println(PortMsgQueryUtil.GET_PORTNET_DATA + whereCondition);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_PORTNET_DATA + whereCondition,
					new Object[] { bean.getVoyage(), bean.getPol(), bean.getVessel() });

			
			/*
			 * lPortMsgBean =
			 * jdbcTemplate.query(PortMsgQueryUtil.GET_PORTNET_DATA +
			 * whereCondition, new Object[] { bean.getVoyage(), bean.getPol(),
			 * bean.getVessel() }, new
			 * BeanPropertyRowMapper<PortMsgBean>(PortMsgBean.class)); /
			 */
			for (Map row : rows) {

				PortMsgBean lbean = new PortMsgBean();
				lbean.setMsgId(checkNullValue(String.valueOf(row.get("msg_id"))));
				lbean.setVessel(checkNullValue(String.valueOf(row.get("Load_vessel"))));
				lbean.setVoyage(checkNullValue(String.valueOf(row.get("load_voyage"))));
				lbean.setPolseq(checkNullValue(String.valueOf(row.get("port_sequence"))));
				lbean.setSailedDate(checkNullValue(String.valueOf(row.get("sailing_date"))));
				lbean.setMlo(checkNullValue(String.valueOf(row.get("line"))));

				lbean.setIsoCode(checkNullValue(String.valueOf(row.get("iso"))));
				lbean.setWeight(checkNullValue(String.valueOf(row.get("weight"))));
				lbean.setPol(checkNullValue(String.valueOf(row.get("loading_port"))));
				lbean.setPod(checkNullValue(String.valueOf(row.get("disc_port"))));
				lbean.setPod(checkNullValue(String.valueOf(row.get("disc_port"))));
				lbean.setFpod(checkNullValue(String.valueOf(row.get("desc_port"))));
				lbean.setStowage(checkNullValue(String.valueOf(row.get("stowage"))));
				lbean.setTemp(checkNullValue(String.valueOf(row.get("temp"))));
				lbean.setSlotLoss(checkNullValue(String.valueOf(row.get("slot_loss"))));
				lbean.setSlotact(checkNullValue(String.valueOf(row.get("slot"))));
				lbean.setRemarks(checkNullValue(String.valueOf(row.get("remarks"))));
				lbean.setSize(checkNullValue(String.valueOf(row.get("slot_size"))));

				lbean.setContType(checkNullValue(String.valueOf(row.get("CONTR_TYPE"))));
				lbean.setClas(checkNullValue(String.valueOf(row.get("CLAS"))));
				lbean.setPot(checkNullValue(String.valueOf(row.get("pot"))));
				lbean.setStack(checkNullValue(String.valueOf(row.get("stack_type"))));
				lbean.setId(checkNullValue(String.valueOf(row.get("id"))));
				lbean.setContainerNo(checkNullValue(String.valueOf(row.get("BOX_NO"))));
				
				lbean.setVgm(checkNullValue(String.valueOf(row.get("VGM"))));
				lbean.setSigning_Party(checkNullValue(String.valueOf(row.get("Signing_Party"))));
				lbean.setWeight_Method(checkNullValue(String.valueOf(row.get("Weighing_Method"))));
				lbean.setRefNumber(checkNullValue(String.valueOf(row.get("Ref_number"))));
				/*
				 * if (!checkNullValue(String.valueOf(row.get("slot"))).trim().
				 * equalsIgnoreCase("SSF")) {
				 * lbean.setFtMlo(checkNullValue(String
				 * .valueOf(row.get("line"))).trim()); } else {
				 * lbean.setFtMlo(getMLOISOCODE
				 * (checkNullValue(String.valueOf(row.get("line"))).trim(),
				 * checkNullValue
				 * (String.valueOf(row.get("loading_port")).trim()),
				 * getSlotCode(
				 * checkNullValue(String.valueOf(row.get("slot")))))); }
				 */

				lbean.setPodseq(checkNullValue(String.valueOf(row.get("pod_seq"))));
				lbean.setSubslot(checkNullValue(String.valueOf(row.get("subslot"))));
				lbean.setOg(checkNullValue(String.valueOf(row.get("OG"))));
				lbean.setFtMlo(checkNullValue(String.valueOf(row.get("FT_MLO"))).trim());
				lbean.setSpecialType(checkNullValue(String.valueOf(row.get("special_type"))).trim());
				lbean.setShipmentTermDpa(checkNullValue(String.valueOf(row.get("shipment_term"))).trim());
				lbean.setUnNo(checkNullValue(String.valueOf(row.get("un_no"))).trim());
				lPortMsgBean.add(lbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lPortMsgBean;
	}

	@Override
	public List<PortMsgBean> getPortNetMloData() {
		List<PortMsgBean> lPortMsgBean = new ArrayList<PortMsgBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_MLO_PORT_NET, new Object[] {});

			for (Map row : rows) {

				PortMsgBean lbean = new PortMsgBean();
				lbean.setId(checkNullValue(String.valueOf(row.get("mlo"))));
				lbean.setText(checkNullValue(String.valueOf(row.get("mlo"))));

				lPortMsgBean.add(lbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lPortMsgBean;
	}

	@Override
	public List<PortMsgBean> getPortNetMloData(PortMsgBean bean) {
		List<PortMsgBean> lPortMsgBean = new ArrayList<PortMsgBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String whereCondition = "";
			if (!checkNullValue(bean.getContainerNo()).isEmpty()) {
				whereCondition = whereCondition + " and box_no='" + bean.getContainerNo() + "'";
			}

			if (!checkNullValue(bean.getPod()).isEmpty()) {

				int integerPlaces = bean.getPod().indexOf('-');

				String decimalPlaces = bean.getPod().substring(0, integerPlaces);

				whereCondition = whereCondition + " and DISC_PORT='" + decimalPlaces + "'";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_MLO_PORT_NET + whereCondition,
					new Object[] { bean.getVoyage(), bean.getPol() });

			for (Map row : rows) {

				PortMsgBean lbean = new PortMsgBean();
				lbean.setId(checkNullValue(String.valueOf(row.get("mlo"))));
				lbean.setText(checkNullValue(String.valueOf(row.get("mlo"))));

				lPortMsgBean.add(lbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lPortMsgBean;
	}

	public String getSlotCode(String slotac) {
		String sloAC = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList("select mlo_code from mlo_master where mlo_short_name in ('" + slotac.trim()
				+ "')");
		for (Map row : rows) {
			sloAC = String.valueOf(row.get("mlo_code"));
		}

		return sloAC;
	}

	public String getMLOISOCODE(String slotac, String pol, String Slot) {

		String sloAC = "";
		String sloAC1 = "";

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList("select mlo_short_name,mlo_code from mlo_master where mlo_short_name in ('"
				+ slotac + "') and MLO_ACTIVE ='Y'");

		if (rows.size() > 0) {
			for (Map row : rows) {
				sloAC = String.valueOf(row.get("mlo_code"));
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList("select mlo_code,MLO_ISO_CODE from mlo_slot_mapping where mlo_code in ('"
						+ sloAC + "') and PORT_ISO_CODE in ('" + pol + "') and slot_code in ('" + Slot + "')");

				System.out.println("mlocode " + "select mlo_code,MLO_ISO_CODE from mlo_slot_mapping where mlo_code in ('" + sloAC
						+ "') and PORT_ISO_CODE in ('" + pol + "') and slot_code in ('" + Slot + "')");
				for (Map row1 : rows2) {
					sloAC1 = checkNullValue(String.valueOf(row1.get("MLO_ISO_CODE")));

				}
			}
		} else {
			List<Map<String, Object>> rows2 = jdbcTemplate
					.queryForList("select mlo_short_name,mlo_code from mlo_master where mlo_code in (select   mlo_code from mlo_slot_mapping where MLO_ISO_CODE in ('"
							+ slotac + "') and PORT_ISO_CODE in ('" + pol + "') and slot_code in ('" + Slot + "')) and MLO_ACTIVE ='Y'");
			System.out
					.println("mloisccode  "
							+ "select mlo_short_name,mlo_code from mlo_master where mlo_code in (select   mlo_code from mlo_slot_mapping where MLO_ISO_CODE in ('"
							+ slotac + "') and PORT_ISO_CODE in ('" + pol + "') and slot_code in ('" + Slot + "')");
			for (Map row1 : rows2) {
				sloAC1 = checkNullValue(String.valueOf(row1.get("mlo_short_name")));

			}
		}

		return sloAC1;
	}

	@Override
	public List<PortMsgBean> getportMsgData(PortMsgBean bean) {
		List<PortMsgBean> lPortMsgBean = new ArrayList<PortMsgBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String whereCondition = "";
			if (!checkNullValue(bean.getContainerNo()).isEmpty()) {
				whereCondition = whereCondition + " and CONTAINER_NO='" + bean.getContainerNo() + "'";
			}

			if (!checkNullValue(bean.getPod()).isEmpty()) {

				int integerPlaces = bean.getPod().indexOf('-');

				String decimalPlaces = bean.getPod().substring(integerPlaces + 1, bean.getPod().length());

				whereCondition = whereCondition + " and pod_code='" + decimalPlaces + "'";
			}
			System.out.println(PortMsgQueryUtil.GET_FTCTRL_DATA + whereCondition);

			// lPortMsgBean =
			// jdbcTemplate.query(PortMsgQueryUtil.GET_FTCTRL_DATA +
			// whereCondition +" order by FT_MLO ",
			// new Object[] { bean.getVoyage(), bean.getPol(), bean.getVessel()
			// }, new BeanPropertyRowMapper<PortMsgBean>(PortMsgBean.class));
			//
			//
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_FTCTRL_DATA + whereCondition + " order by FT_MLO ",
					new Object[] { bean.getVoyage(), bean.getPol(), bean.getVessel() });

			for (Map row : rows) {

				PortMsgBean lbean = new PortMsgBean();
				lbean.setMsgId(checkNullValue(String.valueOf(row.get("msg_id"))));
				lbean.setVessel(checkNullValue(String.valueOf(row.get("vessel_id"))));
				lbean.setVoyage(checkNullValue(String.valueOf(row.get("voyage_id"))));
				lbean.setPolseq(checkNullValue(String.valueOf(row.get("pol_seq"))));
				lbean.setSailedDate(checkNullValue(String.valueOf(row.get("SAILING_DATE"))));
				lbean.setMlo(checkNullValue(String.valueOf(row.get("mlo"))));

				lbean.setIsoCode(checkNullValue(String.valueOf(row.get("ISO_SIZE_TYPE"))));
				lbean.setWeight(checkNullValue(String.valueOf(row.get("WEIGHT"))));
				lbean.setPol(checkNullValue(String.valueOf(row.get("pol_code"))));
				lbean.setPod(checkNullValue(String.valueOf(row.get("pod_code"))));
				lbean.setFpod(checkNullValue(String.valueOf(row.get("fpod_code"))));
				lbean.setStowage(checkNullValue(String.valueOf(row.get("STOWAGE"))));
				lbean.setTemp(checkNullValue(String.valueOf(row.get("SET_TEMP"))));
				lbean.setSlotLoss(checkNullValue(String.valueOf(row.get("SLOT_LOSS"))));
				lbean.setSlotact(checkNullValue(String.valueOf(row.get("FT_SLOT_AC"))));
				lbean.setRemarks(checkNullValue(String.valueOf(row.get("REMARKS_TDR"))));
				lbean.setSize(checkNullValue(String.valueOf(row.get("CTR_SIZE"))));

				lbean.setContType(checkNullValue(String.valueOf(row.get("CAPACITY_TYPE"))));
				lbean.setClas(checkNullValue(String.valueOf(row.get("CLASS"))));
				lbean.setPot(checkNullValue(String.valueOf(row.get("POT_code"))));
				lbean.setStack(checkNullValue(String.valueOf(row.get("stack_type"))));
				lbean.setId(checkNullValue(String.valueOf(row.get("portnet_msg_id"))));
				lbean.setContainerNo(checkNullValue(String.valueOf(row.get("CONTAINER_NO"))));
				lbean.setFtMlo(checkNullValue(String.valueOf(row.get("FT_MLO"))));
				lbean.setPodseq(checkNullValue(String.valueOf(row.get("pod_seq"))));
				lbean.setSubslot(checkNullValue(String.valueOf(row.get("subslot"))));
				lbean.setOg(checkNullValue(String.valueOf(row.get("OOG_FLAG"))));
				lbean.setVgm(checkNullValue(String.valueOf(row.get("VGM"))));
				lbean.setSigning_Party(checkNullValue(String.valueOf(row.get("Signing_Party"))));
				lbean.setWeight_Method(checkNullValue(String.valueOf(row.get("Weighing_Method"))));
				lbean.setRefNumber(checkNullValue(String.valueOf(row.get("Ref_number"))));
				lbean.setSpecialType(checkNullValue(String.valueOf(row.get("special_type"))));
				lbean.setShipmentTermDpa(checkNullValue(String.valueOf(row.get("shipmentTermDpa"))));
				lPortMsgBean.add(lbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
//		System.out.println(lPortMsgBean);
		return lPortMsgBean;
	}

	@Override
	public boolean insertPortMsg(List<PortMsgBean> list, PortMsgBean obj) {
		boolean result = true;

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int msgid = jdbcTemplate.queryForObject(PortMsgQueryUtil.GET_MAX_MSG_ID, Integer.class);

			result = deleteData(obj);
			String voyage = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("list.size()" + list.size());
			if (result) {
				for (int i = 0; i < list.size(); i++) {
//					System.out.println("i--" + i);
					PortMsgBean bean = list.get(i);
					if (bean.getMlo().equals("FLS")) {
						System.out.println(bean.getFtMlo());
					}
					voyage = checkNullValue(bean.getVoyage());
					jdbcTemplate.update(
							PortMsgQueryUtil.INSERT_PORT_MSG,
							new Object[] { msgid, checkNullValue(bean.getVessel()).trim(), checkNullValue(bean.getVoyage()),
									checkNullValue(bean.getMlo()), checkNullValue(bean.getPol()), checkNullValue(bean.getPod()),
									checkNullValue(bean.getPot()), checkNullValue(bean.getFpod()), checkIntegerValue(getDoubleValue(bean.getPolseq())),
									bean.getContainerNo(), getDoubleValue(bean.getStowage()), checkIntegerValue(bean.getSize()), checkdoubleValue(bean.getWeight()),
									checkNullValue(bean.getContType()), bean.getClas(), bean.getTemp(), bean.getSlotLoss(), checkNullValue(bean.getRemarks()),
									checkNullValue(bean.getFtMlo()), checkNullValue(bean.getSlotact()), checkNullValue(bean.getStack()),
									checkIntegerValue(bean.getId()), checkNullValue(bean.getSailedDate()), checkNullValue(bean.getIsoCode()),
									checkIntegerValue(bean.getPodseq()), checkNullValue(bean.getSubslot()), checkNullValue(bean.getOg()), checkNullValue(bean.getVgm())
									, checkNullValue(bean.getSigning_Party()), checkNullValue(bean.getWeight_Method()), checkNullValue(bean.getRefNumber()), checkNullValue(bean.getSpecialType()),checkNullValue(bean.getShipmentTermDpa()),checkNullValue(bean.getUnNo()) });
					


				}
				result = true;

				PortMsgResultBean bean = new PortMsgResultBean();

				String json = new Gson().toJson(list);
				bean.setPortMsg(json);

				UserLog userLog = userlogDao.userLogForInsert(bean, voyage, userId);
				auditLogDao.auditLogForInsert(bean, userLog, null);

			}

		} catch (Exception e) {
			result = false;
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public boolean deleteData(PortMsgBean bean) {
		boolean result = true;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String whereCondition = "";
			if (!checkNullValue(bean.getContainerNo()).isEmpty()) {
				whereCondition = whereCondition + " and CONTAINER_NO='" + bean.getContainerNo() + "'";
			}

			if (!checkNullValue(bean.getPod()).isEmpty()) {

				int integerPlaces = bean.getPod().indexOf('-');

				String decimalPlaces = bean.getPod().substring(integerPlaces + 1, bean.getPod().length());

				whereCondition = whereCondition + " and pod_code='" + decimalPlaces + "'";
			}

			String pol[] = bean.getPol().split("-");
			System.out.println(PortMsgQueryUtil.DELETE_PORT_MSG + whereCondition + "---VOYAGE---" + bean.getVoyage() + "---POL---" + bean.getPol());
			int i = jdbcTemplate.update(PortMsgQueryUtil.DELETE_PORT_MSG + whereCondition, new Object[] { bean.getVoyage(), Integer.parseInt(pol[0]) });
			result = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			UserLog userLog = userlogDao.userLogForDelete(bean, bean.getVoyage(), userId);
			auditLogDao.auditLogForDelete(bean, userLog, bean.getVoyage());
		} catch (Exception e) {

			e.printStackTrace();
			result = false;
		}
		return result;
	}

	@Override
	public int portMsgExist(PortMsgBean bean) {
		int count = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String whereCondition = "";
			if (!checkNullValue(bean.getContainerNo()).isEmpty()) {
				whereCondition = whereCondition + " and CONTAINER_NO='" + bean.getContainerNo() + "'";
			}

			if (!checkNullValue(bean.getPod()).isEmpty()) {

				int integerPlaces = bean.getPod().indexOf('-');

				String decimalPlaces = bean.getPod().substring(integerPlaces + 1, bean.getPod().length());

				whereCondition = whereCondition + " and pod_code='" + decimalPlaces + "'";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMsgQueryUtil.GET_PORTMSG_EXISTS + whereCondition,
					new Object[] { bean.getVoyage(), bean.getPol() });

			for (Map row : rows) {
				count = Integer.parseInt(checkNullInteger(String.valueOf(row.get("count"))));
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return count;
	}

	private String checkIntegerValue(String value, String og) {

		String t = "0";
		try {
			
			if (og.equals("Y")) {
				if (value.trim() == null || value.trim().equalsIgnoreCase("null") || value.trim().equals("0")) {
					value = "1";
				}
			}

		} catch (Exception e) {
			if (og.equals("Y")) {
				t = "1";

			}
			return t;
		}

		return value;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}else{
				value=value.trim();
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	private int checkIntegerValue(String value) {

		int t = 0;
		try {
			if (value.trim() != null && !value.trim().equalsIgnoreCase("null")) {
				t=Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}
	
	private double checkdoubleValue(String value) {

		double t = 0.0;
		try {
			if (value.trim() != null && !value.trim().equalsIgnoreCase("null")) {
				t=Double.parseDouble(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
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

	private String checkNullInteger(String value) {

		String t = "0";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
}
