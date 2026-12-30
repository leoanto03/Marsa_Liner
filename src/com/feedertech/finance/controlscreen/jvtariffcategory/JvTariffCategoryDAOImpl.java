package com.feedertech.finance.controlscreen.jvtariffcategory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.controlscreen.jvtariff.JvTariffQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.google.gson.Gson;

@Repository
public class JvTariffCategoryDAOImpl implements JvTariffCategoryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JvTariffCategoryDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List getDropDownValue() {
		List lJvTariffBean = new ArrayList<JvTariffCategoryBean>();
		try {
			HashMap<String, List<JvTariffCategoryBean>> map = new HashMap<String, List<JvTariffCategoryBean>>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());

			lJvTariffBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lJvTariffBean;
	}

	@Override
	public List<JvTariffCategoryBean> getJvTariffList(int limit, int offset) {
		List<JvTariffCategoryBean> lQuotationBean = new ArrayList<JvTariffCategoryBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lQuotationBean = jdbcTemplate.query(JvTariffCategoryQueryUtil.GET_JV_TARIFF_DATA, new BeanPropertyRowMapper<JvTariffCategoryBean>(
					JvTariffCategoryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<JvTariffCategoryBean> getJvPartner() {
		List<JvTariffCategoryBean> lQuotationBean = new ArrayList<JvTariffCategoryBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			lQuotationBean = jdbcTemplate.query(JvTariffCategoryQueryUtil.GET_JV_PARTNER, new BeanPropertyRowMapper<JvTariffCategoryBean>(
					JvTariffCategoryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List getSurcharge() {
		List llist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_SURCHARGE);
			for (Map row : rows) {
				llist.add(row.get("sur_name"));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return llist;
	}

	@Override
	public List getSurchargeDefault() {
		List llist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_SURCHARGE_Defalut);
			HashMap map = new HashMap();
			for (Map row : rows) {
				map = new HashMap();
				map.put("Type", row.get("sur_name"));
				map.put("D20", 0.0);
				map.put("D40", 0.0);
				map.put("D45", 0.0);
				map.put("M20", 0.0);
				map.put("M40", 0.0);
				map.put("M45", 0.0);

				llist.add(map);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return llist;
	}

	@Override
	public List getSurchargeNOTDefault() {
		List lList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_SURCHARGE_NDefalut);
			HashMap map = new HashMap();
			for (Map row : rows) {
				map = new HashMap();
				map.put("text", row.get("sur_name"));
				map.put("id", row.get("sur_code"));
				lList.add(row.get("sur_name"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lList;
	}

	@Override
	public List getServicePort(String service) {
		List lList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_PORT, new Object[] { service });

			for (Map row : rows) {
				JvTariffCategoryBean bean = new JvTariffCategoryBean();
				bean.setId((String) row.get("port_id"));
				bean.setText((String) row.get("port_id"));

				lList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lList;
	}

	@Override
	public List<JvTariffCategoryBean> getCustCategory() {
		List<JvTariffCategoryBean> lList = new ArrayList<JvTariffCategoryBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_CATEGORY, new Object[] {});

			for (Map row : rows) {
				JvTariffCategoryBean bean = new JvTariffCategoryBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));

				lList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lList;
	}

	@Override
	public String generateJVTariffNo() {

		String JVTariffNo = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.JV_TARIFF_NUMBER);
			for (Map row : rows) {
				JVTariffNo = (String) row.get("JVNUMBER");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return JVTariffNo;
	}

	@Override
	public List<JvTariffCategoryBean> saveJVTariffHeader(JvTariffCategoryBean lJvTariffBean)  throws Exception{

		List<JvTariffCategoryBean> list = new ArrayList<JvTariffCategoryBean>();
		try {
			String issueDate = lJvTariffBean.getDataOfIssues();
			String jvpartner = lJvTariffBean.getJvpartner();
			if (issueDate == null || issueDate == "") {
				String pattern = "dd-MM-yyyy";
				issueDate = new SimpleDateFormat(pattern).format(new Date());
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vessel = lJvTariffBean.getVessel();
			String voyage = lJvTariffBean.getVoyage();
			String jvType = "General";

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<CommonUtilityBean> lCustCategoryList = lJvTariffBean.getSelectedCustomerCategory();
			for (CommonUtilityBean objCommonUtilityBean : lCustCategoryList) {
				String jvTariff = generateJVTariffNo();
				System.out.println("--------------" + jvTariff);
				String jvCategory = objCommonUtilityBean.getId();
				jdbcTemplate.update(JvTariffCategoryQueryUtil.INSERT_JV_TARIFF, new Object[] { jvTariff, issueDate, jvpartner, jvType, vessel,
						voyage, "Y", userId, jvCategory });
				saveJvTariffPortPair(lJvTariffBean, jvTariff);
				
				String json = new Gson().toJson(lJvTariffBean.getCharges());

				lJvTariffBean.setDetailList(json);
				
				UserLog userLog = userlogDao.userLogForInsert(lJvTariffBean, jvTariff, userId);
				auditLogDao.auditLogForInsert(lJvTariffBean, userLog, null);


				lJvTariffBean.setJvTariffNo(jvTariff);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lJvTariffBean);
		return list;
	}

	@Override
	public List<JvTariffCategoryBean> updateJvTariffHeader(JvTariffCategoryBean lJvTariffBean) throws Exception{

		String jvtariffNo = lJvTariffBean.getJvTariffNo();
		List<JvTariffCategoryBean> list = new ArrayList<JvTariffCategoryBean>();
		try {
			String issueDate = lJvTariffBean.getDataOfIssues();
			JvTariffCategoryBean oldobject = editLogHeader(jvtariffNo);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String jvType = "General";
			String voyage = lJvTariffBean.getVoyage();
			String vessel = lJvTariffBean.getVessel();
			String jvpartner = lJvTariffBean.getJvpartner();
			String jvCategory = lJvTariffBean.getJvCategory();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.update(JvTariffCategoryQueryUtil.UPDATE_JV_TARIFF, new Object[] { issueDate, jvpartner, jvType, vessel, voyage, "Y", userId,
					jvCategory, jvtariffNo });

			jdbcTemplate.update(JvTariffCategoryQueryUtil.DELETE_CONTAINER, new Object[] { jvtariffNo });

			jdbcTemplate.update(JvTariffCategoryQueryUtil.DELETE_PORT_PAIR, new Object[] { jvtariffNo });

			saveJvTariffPortPair(lJvTariffBean, jvtariffNo);
		 
		 
			String json = new Gson().toJson(lJvTariffBean.getCharges());

			lJvTariffBean.setDetailList(json);

			UserLog userLog = userlogDao.userLogForUpdate(oldobject, lJvTariffBean, jvtariffNo, userId);
			auditLogDao.auditLogForUpdate(oldobject, lJvTariffBean, userLog, jvtariffNo);


			lJvTariffBean.setJvTariffNo(jvtariffNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lJvTariffBean);
		return list;
	}

	public void saveJvTariffPortPair(JvTariffCategoryBean lJvTariffBean, String jvTariffNo)  throws Exception{

		try {
			ArrayList tableData = lJvTariffBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");

				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					boolean flag = insertJVTariffCharges(jvTariffNo, k + 1, handsonData, 1);

					insertJvTariffPortPair(objchargesDetails, jvTariffNo, k + 1);

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void insertJvTariffPortPair(HashMap chargeDetail, String jvTariffNo, int jvId)  throws Exception{

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<String> lsector =new ArrayList<String>();
			try{
				  lsector = (List<String>) chargeDetail.get("sector");
			 }catch(Exception userex){
				 
			 }
			if(lsector!=null && lsector.size()>0){
		
			for (String sSector : lsector) {
				String subValidTo=null,subValidFrom=null;
				if(!checkData((String) chargeDetail.get("subValidTo")).isEmpty()){
					subValidTo=(String) chargeDetail.get("subValidTo");
				}
				if(!checkData((String) chargeDetail.get("subValidFrom")).isEmpty()){
					subValidFrom=(String) chargeDetail.get("subValidFrom");
				}
				System.out.println(subValidFrom +"--"+ subValidTo);
				jdbcTemplate.update(JvTariffCategoryQueryUtil.INSERT_PORT_PAIR, new Object[] { jvId, jvTariffNo, (String) chargeDetail.get("pol"),
						(String) chargeDetail.get("pod"),sSector, subValidFrom,
						subValidTo, (String) chargeDetail.get("remarks"), chargeDetail.get("slot"), (boolean)chargeDetail.get("tbltariff"),
						checkData(String.valueOf(chargeDetail.get("tblspecial"))),checkData(String.valueOf(chargeDetail.get("subslot")))});
			}
			}else{
				String subValidTo=null,subValidFrom=null;
				if(!checkData((String) chargeDetail.get("subValidTo")).isEmpty()){
					subValidTo=(String) chargeDetail.get("subValidTo");
				}
				if(!checkData((String) chargeDetail.get("subValidFrom")).isEmpty()){
					subValidFrom=(String) chargeDetail.get("subValidFrom");
				}
				jdbcTemplate.update(JvTariffCategoryQueryUtil.INSERT_PORT_PAIR, new Object[] { jvId, jvTariffNo, (String) chargeDetail.get("pol"),
						(String) chargeDetail.get("pod"),null, subValidFrom,
						subValidTo, (String) chargeDetail.get("remarks"), chargeDetail.get("slot"), (boolean)chargeDetail.get("tbltariff"),
						checkData(String.valueOf(chargeDetail.get("tblspecial"))),checkData(String.valueOf(chargeDetail.get("subslot")))});
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private boolean insertJVTariffCharges(String jvTariffNo, int jvId, ArrayList handsonData, int transId) throws Exception{
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);

				if (surName != null && !surchargeCode.isEmpty()) {
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					double quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
					double quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
					double quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
					double quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
					double quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
					double quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0)
							|| (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0) || (quantityValue_R40 != 0.0)
							|| (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0)) {

						flag = true;

						jdbcTemplate.update(JvTariffCategoryQueryUtil.INSERT_CONTAINER_CHARGES, new Object[] { jvTariffNo, jvId, surchargeCode,
								quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
								quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
								quantityValue_RI40 });

					}

				}
				// }

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.FIND_SURCHARGE_CODE, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	@Override
	public List<JvTariffCategoryBean> editJVHeader(String jvTariffNo) {
		List<JvTariffCategoryBean> list = new ArrayList<JvTariffCategoryBean>();
		JvTariffCategoryBean lJvTariffBean = new JvTariffCategoryBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

			for (Map row : rows) {
				lJvTariffBean.setJvTariffNo(checkData(jvTariffNo));
				lJvTariffBean.setDataOfIssues(checkData((String) row.get("jvTariffDT")));
				lJvTariffBean.setJvpartner(checkData((String) row.get("JV_TARIFF_PARTNER_ID")));
				lJvTariffBean.setJvPartnerName(checkData((String) row.get("VENDOR_NAME")));
				lJvTariffBean.setVessel(checkData((String) row.get("vessel")));
				lJvTariffBean.setVoyage(checkData((String) row.get("voyage")));
				lJvTariffBean.setJvType(checkData((String) row.get("JV_TYPE")));
				lJvTariffBean.setJvCategory(checkData((String) row.get("customer")));

			}
			editJvDetails(jvTariffNo, lJvTariffBean);
			list.add(lJvTariffBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	public JvTariffCategoryBean editLogHeader(String jvTariffNo) {
		
		JvTariffCategoryBean lJvTariffBean = new JvTariffCategoryBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

			for (Map row : rows) {
				lJvTariffBean.setJvTariffNo(checkData(jvTariffNo));
				lJvTariffBean.setDataOfIssues(checkData((String) row.get("jvTariffDT")));
				lJvTariffBean.setJvpartner(checkData((String) row.get("JV_TARIFF_PARTNER_ID")));
				lJvTariffBean.setJvPartnerName(checkData((String) row.get("VENDOR_NAME")));
				lJvTariffBean.setVessel(checkData((String) row.get("vessel")));
				lJvTariffBean.setVoyage(checkData((String) row.get("voyage")));
				lJvTariffBean.setJvType(checkData((String) row.get("JV_TYPE")));
				lJvTariffBean.setJvCategory(checkData((String) row.get("customer")));

			}
			editJvDetails(jvTariffNo, lJvTariffBean);
			String json = new Gson().toJson(lJvTariffBean.getCharges());

			lJvTariffBean.setDetailList(json);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return lJvTariffBean;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public void editJvDetails(String jvTariffNo, JvTariffCategoryBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<JvTariffCategoryBean> list = new ArrayList<JvTariffCategoryBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_JV_PORT_PAIR, new Object[] { jvTariffNo });
			int i = 0;
			for (Map row : rows) {

				JvTariffCategoryBean lJvTariffBean = new JvTariffCategoryBean();

				lJvTariffBean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("JVT_ID"))));
				lJvTariffBean.setPod(checkData((String) row.get("pod")));
				lJvTariffBean.setPol(checkData((String) row.get("pol")));
				lJvTariffBean.setSubValidFrom(checkData((String) row.get("VALID_FROM")));
				lJvTariffBean.setSubValidTo(checkData((String) row.get("VALID_TILL")));
				lJvTariffBean.setRemarks(checkData((String) row.get("remarks")));
				lJvTariffBean.setSector(checkData((String) row.get("SECTOR")));
				lJvTariffBean.setSlot(checkData((String) row.get("slot")));
				lJvTariffBean.setPortList(getServicePort(checkData((String) row.get("SECTOR"))));

				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(jvTariffNo, lJvTariffBean);

				lJvTariffBean.setHandson(hanson);

				list.add(lJvTariffBean);
				JvTariffCategoryBean be = new JvTariffCategoryBean();
				be.setChargesDetails(list);
				ArrayList<JvTariffCategoryBean> rowd = new ArrayList<JvTariffCategoryBean>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String jvTariffNO, JvTariffCategoryBean lJvTariffBean) {
		ArrayList result = new ArrayList();
		result = editJvHandSon(jvTariffNO, lJvTariffBean);

		return result;

	}

	@Override
	public List<JvTariffCategoryBean> getJvSummary(String jvTariffNo) {
		List<JvTariffCategoryBean> list = new ArrayList<JvTariffCategoryBean>();
		JvTariffCategoryBean lJvTariffBean = new JvTariffCategoryBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

			for (Map row : rows) {
				lJvTariffBean.setJvTariffNo(checkData(jvTariffNo));
				lJvTariffBean.setDataOfIssues(checkData((String) row.get("jvTariffDT")));
				lJvTariffBean.setJvpartner(checkData((String) row.get("JV_TARIFF_PARTNER_ID")));
				lJvTariffBean.setJvPartnerName(checkData((String) row.get("VENDOR_NAME")));
				lJvTariffBean.setVessel(checkData((String) row.get("vessel")));
				lJvTariffBean.setVoyage(checkData((String) row.get("voyage")));
				lJvTariffBean.setJvType(checkData((String) row.get("JV_TYPE")));
				lJvTariffBean.setJvCategory(checkData((String) row.get("customer")));
			}
			getJvDetails(jvTariffNo, lJvTariffBean);
			list.add(lJvTariffBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void getJvDetails(String jvTariffNo, JvTariffCategoryBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<JvTariffCategoryBean> list = new ArrayList<JvTariffCategoryBean>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_JV_PORT_PAIR, new Object[] { jvTariffNo });

			for (Map row : rows) {

				JvTariffCategoryBean lJvTariffBean = new JvTariffCategoryBean();
				lJvTariffBean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("JVT_ID"))));
				lJvTariffBean.setPod(checkData((String) row.get("pod")));
				lJvTariffBean.setPol(checkData((String) row.get("pol")));
				lJvTariffBean.setSubValidFrom(checkData((String) row.get("VALID_FROM")));
				lJvTariffBean.setSubValidTo(checkData((String) row.get("VALID_TILL")));
				lJvTariffBean.setRemarks(checkData((String) row.get("remarks")));
				lJvTariffBean.setSector(checkData((String) row.get("SECTOR")));

				ArrayList hanson = getJVHandSon(jvTariffNo, lJvTariffBean);

				lJvTariffBean.setHandson(hanson);

				list.add(lJvTariffBean);
				JvTariffCategoryBean be = new JvTariffCategoryBean();
				be.setChargesDetails(list);
				ArrayList<JvTariffCategoryBean> rowd = new ArrayList<JvTariffCategoryBean>();
				rowd.add(be);
				bean.setCharges(rowd);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public ArrayList editJvHandSon(String jvTariffNO, JvTariffCategoryBean lJvTariffBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_CHARGES_SUR, new Object[] { jvTariffNO,
					lJvTariffBean.getJvpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList getJVHandSon(String jvtariffNo, JvTariffCategoryBean lJvTariffBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.GET_CHARGES_SUR, new Object[] { jvtariffNo,
					lJvTariffBean.getJvpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	@Override
	public void deleteJvTariff(String jvTariffNo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	//	jdbcTemplate.update(JvTariffCategoryQueryUtil.DELETE_PORT_PAIR, new Object[] { jvTariffNo });
	//	jdbcTemplate.update(JvTariffCategoryQueryUtil.DELETE_PORT_PAIR, new Object[] { jvTariffNo });
		jdbcTemplate.update(JvTariffCategoryQueryUtil.DELETE_JV_TARIFF, new Object[] { jvTariffNo });
	}
	
	@Override
	public String OldTariff(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno, String sector,String rateType,String jvType, String validfrom, String validtill) {
		// TODO Auto-generated method stub
		String result="";
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			String wherecondition="";

			String subValidTo=null,subValidFrom=null;
			if(!checkData(validfrom).isEmpty()){
				subValidFrom=validfrom;
			}
			if(!checkData(validfrom).isEmpty()){
				subValidTo=validtill;
			}
			if(!checkData(quotationno).isEmpty()){
				wherecondition=wherecondition+" AND jv_tariff_port_pair.jv_tariff_no <>'"+quotationno+"'"   ;
			}
			wherecondition =wherecondition + " ";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_TARIFF_VALIDITY +wherecondition, new Object[] {  sector, pol,
					pod, mlo,rateType,jvType,subValidFrom,subValidTo});
			if(rows.size()>0){
				for (Map row : rows) {
		             int flag=jdbcTemplate.update(JvTariffQueryUtil.UPDATE_TARIFF_VALIDITY, new Object[] {subValidFrom ,"validity updated due to new tariff - "+ quotationno , row.get("jv_tariff_no"),row.get("valid_from"),subValidFrom });
                    if(flag==1){
    				result = row.get("jv_tariff_no")+" -  Valid Tariff is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer")+".System Updated old Tariff ("+row.get("jv_tariff_no")+") validity";
					}
					else{
					result = "From Date is less than from date of overlapping old tariff";
					}
					}
			}else{
				result="";
			}
			
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	
	@Override
	public String OldTariffBeforsave(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno,String sector, String rateType, String jvType,String validfrom, String validtill) {
		
		String result="";
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			String wherecondition="";

			String subValidTo=null,subValidFrom=null;
			if(!checkData(validfrom).isEmpty()){
				subValidFrom=validfrom;
			}
			if(!checkData(validfrom).isEmpty()){
				subValidTo=validtill;
			}
			if(!checkData(quotationno).isEmpty()){
				wherecondition=wherecondition+" AND jv_tariff_port_pair.jv_tariff_no <>'"+quotationno+"'"   ;
			}
			wherecondition =wherecondition + " ";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_TARIFF_VALIDITY_BEFORE_SAVE +wherecondition, new Object[] {  sector, pol,
					pod, mlo, rateType,jvType,subValidFrom,subValidTo,subValidFrom});
			if(rows.size()>0){
				for (Map row : rows) {
					result = " From Date is less than from date of overlapping old tariff";

					}
			}else{
				 result="";
            }
			
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

}
