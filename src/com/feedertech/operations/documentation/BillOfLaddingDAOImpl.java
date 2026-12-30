package com.feedertech.operations.documentation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;

@Repository
public class BillOfLaddingDAOImpl implements BillOfLaddingDAO {
	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(BillOfLaddingDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public List<BillOfLaddingBean> getbillOfLaddingList(BillOfLaddingBean objBill) {
		List<BillOfLaddingBean> lBillOfLaddingBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String userType = userDetails.getDepartmentName();
			String[] userPort = userDetails.getUserPortList();
			String portList = "";
			for (int i = 0; i < userPort.length; i++) {
				portList += "'" + userPort[i] + "',";
			}
			if (portList != "") {
				portList += "''";
			}

			String whereCond = "";
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = BillOfLaddingQueryUtill.sGetbillofladdinglistValues;
			if (objBill.getVesselId() != null && !objBill.getVesselId().equals("")) {
				if (whereCond.equals(""))
					whereCond = " where pbd.vesselCode='" + objBill.getVesselId() + "'";
				else
					whereCond += " and pbd.vesselCode='" + objBill.getVesselId() + "'";
			}
			if (objBill.getVoyageNo() != null && !objBill.getVoyageNo().equals("")) {
				if (whereCond.equals(""))
					whereCond = " where pbd.voyage='" + objBill.getVoyageNo() + "'";
				else
					whereCond += " and pbd.voyage='" + objBill.getVoyageNo() + "'";
			}
			if (objBill.getBlNo() != null && !objBill.getBlNo().equals("")) {
				if (whereCond.equals(""))
					whereCond = " where pbd.BL_NO like '" + objBill.getBlNo() + "%'";
				else
					whereCond += " and pbd.BL_NO like '" + objBill.getBlNo() + "%'";
			}
			if (objBill.getCustomerCode() != null && !objBill.getCustomerCode().equals("")) {
	            if (whereCond.equals("")) {
	                whereCond = " where pbd.mlo = '"+objBill.getCustomerCode()+"'";
	            } else {
	                whereCond += " and pbd.mlo = '"+objBill.getCustomerCode()+"'";
	            }
	        }

			if (whereCond.equals(""))
				whereCond = " where company in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0072' and user_id = '"
						+ userId + "')";
			else
				whereCond += " and company in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = 'F0072' and user_id = '"
						+ userId + "')";

			String loginFlag = jdbcTemplate.queryForObject("select login_flag from employee_master where emp_id like ?",
					new Object[] { userId }, String.class);
			if (loginFlag.equalsIgnoreCase("A")) {
				if (whereCond.equals(""))
					whereCond = " where (pbd.pol in (" + portList + ") or pbd.pod in (" + portList + "))";
				else
					whereCond += " and (pbd.pol in (" + portList + ") or pbd.pod in (" + portList + "))";
			}

			query += whereCond + " order by billDate desc";
			lBillOfLaddingBean = jdbcTemplate.query(query,

					new BeanPropertyRowMapper<>(BillOfLaddingBean.class));
			;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lBillOfLaddingBean;

	}

	@Override
	public BillOfLaddingResultBean getShipperList() {
		List<BillOfLaddingBean> shipperList = new ArrayList<>();
		BillOfLaddingResultBean BillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			shipperList = jdbcTemplate.query(BillOfLaddingQueryUtill.SELECT_SHIPPPER,
					new BeanPropertyRowMapper<>(BillOfLaddingBean.class));
			;
			BillOfLaddingResultBean.setShipperList(shipperList);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return BillOfLaddingResultBean;

	}

	@Override
	public BillOfLaddingResultBean editbillofladding(String objBlNo) {

		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();
		BillOfLaddingBean objPortMaster = new BillOfLaddingBean();
		// boolean isAvailablePort = isEditPortCodeExist(objPortMasterId);

		// if (isAvailablePort) {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map portMasterVal = jdbcTemplate.queryForMap(BillOfLaddingQueryUtill.sGetbillofladdinglistValuesOnEDit,
					objBlNo);

			objPortMaster.setBillNo(String.valueOf(portMasterVal.get("billNo")));
			objPortMaster.setSailDate(String.valueOf(portMasterVal.get("sailDate")));
			objPortMaster.setBillDate(String.valueOf(portMasterVal.get("billDate")));
			// objPortMaster.setMloName(String.valueOf(portMasterVal.get("mlo")));
			objPortMaster.setShipper1(checkData(String.valueOf(portMasterVal.get("mlo"))));
			objPortMaster.setMloName(checkData(String.valueOf(portMasterVal.get("mlo"))));
			objPortMaster.setNotify(checkData(String.valueOf(portMasterVal.get("notify"))));
			objPortMaster.setLoading(String.valueOf(portMasterVal.get("loading")));
			objPortMaster.setShipper(checkData(String.valueOf(portMasterVal.get("shipperCode"))));
			objPortMaster.setShipperCode(checkData(String.valueOf(portMasterVal.get("shipperCode"))));
			objPortMaster.setConsignee(checkData(String.valueOf(portMasterVal.get("consignee"))));
			objPortMaster.setVessel(checkData(String.valueOf(portMasterVal.get("vessel"))));
			objPortMaster.setVoyage(checkData(String.valueOf(portMasterVal.get("voyage"))));
			objPortMaster.setPol(checkData(String.valueOf(portMasterVal.get("pol"))));
			objPortMaster.setPod(String.valueOf(portMasterVal.get("pod")));
			objPortMaster.setPlace(checkData(String.valueOf(portMasterVal.get("pol"))));
			objPortMaster.setNobillofladding(checkData(String.valueOf(portMasterVal.get("nobillofladding"))));
			objPortMaster.setMarksandnumbers(checkData(String.valueOf(portMasterVal.get("marksandnumbers"))));
			objPortMaster.setNoofpackers(checkData(String.valueOf(portMasterVal.get("noofpackers"))));
			objPortMaster.setDescofgoods(checkData(String.valueOf(portMasterVal.get("descofgoods"))));
			objPortMaster.setGrossweight(checkData(String.valueOf(portMasterVal.get("grossweight"))));
			objPortMaster.setFright(checkData(String.valueOf(portMasterVal.get("fright"))));
			objPortMaster.setService(checkData(String.valueOf(portMasterVal.get("service"))));
			objPortMaster.setMesurement(checkData(String.valueOf(portMasterVal.get("mesurement"))));
			objPortMaster.setAgent(checkData(String.valueOf(portMasterVal.get("agent"))));
			objPortMaster.setValueReceipt(checkData(String.valueOf(portMasterVal.get("valueReceipt"))));
			objPortMaster.setCarriage(checkData(String.valueOf(portMasterVal.get("carriage"))));
			objPortMaster.setFpod(checkData(String.valueOf(portMasterVal.get("fpod"))));

			objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("consignee_address"))));
			objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("consignee_address1"))));
			objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("consignee_area"))));
			objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("consignee_country_id"))));
			objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("consignee_tele_num"))));
			objPortMaster.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeAddr"))));

			objPortMaster.setShipperAdd1(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
			objPortMaster.setShipperAdd2(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
			objPortMaster.setShipperTeleNo(checkData(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
			objPortMaster.setPlaceOfdelivery(checkData(String.valueOf(portMasterVal.get("place"))));

			if (CommonExcelUtils.isEmpty(objPortMaster.getConsigneeMloAddr())) {
				objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
				objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
				objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("mlo_area"))));
				objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("MLO_country_id"))));
				objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
				objPortMaster
						.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeMloAddrDtl"))));
			}

			objPortMaster.setisEdit(true);
			objPortMasterbean.setSetEditData(objPortMaster);

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		// }
		return objPortMasterbean;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public boolean updatebillooladding(BillOfLaddingBean ObjBean) {

		boolean isSuccess = false;
		// BillOfLaddingBean ObjBean = new BillOfLaddingBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String shipperCode =
			// jdbcTemplate.queryForObject(BillOfLaddingQueryUtill.SELECT_SHIPPER_CODE,new
			// Object[] {ObjBean.getShipper()}, String.class);
			Map<String, Object> stackCostMap = new HashMap<>();
			stackCostMap.put("billDate", ObjBean.getBillDate());
			stackCostMap.put("loading", ObjBean.getLoading());
			stackCostMap.put("shipper", ObjBean.getShipper());
			stackCostMap.put("shipperCode", ObjBean.getShipper());
			stackCostMap.put("shipper1", ObjBean.getShipper1());
			stackCostMap.put("consignee", ObjBean.getConsignee());
			stackCostMap.put("notify", ObjBean.getNotify());
			stackCostMap.put("vessel", ObjBean.getVessel());
			stackCostMap.put("voyage", ObjBean.getVoyage());
			stackCostMap.put("pol", ObjBean.getPol());
			stackCostMap.put("pod", ObjBean.getPod());
			stackCostMap.put("placeofdelivery", ObjBean.getPlaceOfdelivery());
			stackCostMap.put("nobillofladding", ObjBean.getNobillofladding());
			stackCostMap.put("marksandnumbers", ObjBean.getMarksandnumbers());
			stackCostMap.put("packer", ObjBean.getNoofpackers());
			stackCostMap.put("descofgoods", ObjBean.getDescofgoods());
			stackCostMap.put("grossweight", ObjBean.getGrossweight());
			stackCostMap.put("fright", ObjBean.getFright());
			stackCostMap.put("mesurement", ObjBean.getMesurement());
			stackCostMap.put("service", ObjBean.getService());
			stackCostMap.put("agent", ObjBean.getAgent());
			stackCostMap.put("valueReceipt", ObjBean.getValueReceipt());
			stackCostMap.put("mloName", ObjBean.getMloName());
			stackCostMap.put("consigneeAdr", ObjBean.getConsigneeMloAddr());
			stackCostMap.put("consigneeAdr1", ObjBean.getConsigneeMloAddr1());
			stackCostMap.put("consigneeArea", ObjBean.getConsigneeMloArea());
			stackCostMap.put("consigneeCtry", ObjBean.getConsigneeMloCountry());
			stackCostMap.put("consigneeTel", ObjBean.getConsigneeMloTelex());
			stackCostMap.put("blNo", ObjBean.getBillNo());

			/*
			 * stackCostMap.put("carriage", ObjBean.getCarriage());
			 * stackCostMap.put("mloName", ObjBean.getMloName()); stackCostMap.put("agent",
			 * ObjBean.getAgent()); stackCostMap.put("fright", ObjBean.getFright());
			 * stackCostMap.put("sailDate", ObjBean.getSailDate());
			 * stackCostMap.put("service", ObjBean.getService());
			 * stackCostMap.put("receipt", ObjBean.getRecept());
			 */

			namedParameterJdbcTemplate.update(BillOfLaddingQueryUtill.updateBillOfLaddin, stackCostMap);
			isSuccess = true;
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public BillOfLaddingResultBean getBlno(String formCode) {
		List<BillOfLaddingBean> blnoList = new ArrayList<>();
		BillOfLaddingResultBean BillOfLaddingResultBean = new BillOfLaddingResultBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			blnoList = jdbcTemplate.query(BillOfLaddingQueryUtill.GET_BL_NO,
					new BeanPropertyRowMapper<>(BillOfLaddingBean.class));
			;
			BillOfLaddingResultBean.setBlnoList(blnoList);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return BillOfLaddingResultBean;

	}

}
