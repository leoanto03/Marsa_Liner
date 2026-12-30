package com.feedertech.salesmktg.swapdeclaration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class SwapDeclarationDAOImpl implements SwapDeclarationDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SwapDeclarationDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<SwapDeclarationBean> viewData() {
		List<SwapDeclarationBean> list = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.VIEW_DATA);
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();
				bean.setId(checkData(String.valueOf(row.get("swap_code"))));
				bean.setText(checkData(String.valueOf(row.get("swap_code"))));
				bean.setSwapNo(checkData(String.valueOf(row.get("swap_code"))));
				bean.setValidFrom(checkData(String.valueOf(row.get("fromdata"))));
				bean.setValidTo(checkData(String.valueOf(row.get("todate"))));
				bean.setVessel(checkData(String.valueOf(row.get("vessel"))));
				bean.setCreateDate(checkData(String.valueOf(row.get("createdate"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SwapDeclarationBean> search(SwapDeclarationBean swapDeclarationBean) {
		List<SwapDeclarationBean> lSwapDeclarationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String swapNo = swapDeclarationBean.getSwapNo();
			String validFrom = swapDeclarationBean.getValidFrom();
			String validTo = swapDeclarationBean.getValidTo();

			String query = SwapDeclarationQueryUtil.SEARCH_DATA;

			if (!"".equals(swapNo) && swapNo != null) {
				query = query + "AND upper(swap_code) like '%" + swapNo.toUpperCase() + "%'";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and from_date >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and to_date <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}

			query = query + " order by created_date desc";
			//System.out.println(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();
				bean.setId(checkData(String.valueOf(row.get("swap_code"))));
				bean.setText(checkData(String.valueOf(row.get("swap_code"))));
				bean.setSwapNo(checkData(String.valueOf(row.get("swap_code"))));
				bean.setValidFrom(checkData(String.valueOf(row.get("fromdata"))));
				bean.setValidTo(checkData(String.valueOf(row.get("todate"))));
				bean.setVessel(checkData(String.valueOf(row.get("vessel"))));
				bean.setCreateDate(checkData(String.valueOf(row.get("createdate"))));
				lSwapDeclarationBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lSwapDeclarationBean;

	}

	@Override
	public List<SwapDeclarationBean> getMloSlot() {
		List<SwapDeclarationBean> lSwapDeclarationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.GET_SLOT);
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();
				bean.setId(checkData(String.valueOf(row.get("mlo_code"))));
				bean.setText(checkData(String.valueOf(row.get("mlo_short_name"))));
				lSwapDeclarationBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lSwapDeclarationBean;
	}

	@Override
	public List<SwapDeclarationBean> getSwapVoyage(String vessel) {
		List<SwapDeclarationBean> lSwapDeclarationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vessel = vessel.contains(",") ? vessel.replaceAll(",", "','") : vessel;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.SWAP_VOYAGE + " where vessel_optr in ('" + vessel + "') order by voyage_id");
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();
				bean.setId(checkData(String.valueOf(row.get("voyage_id"))));
				bean.setText(checkData(String.valueOf(row.get("voyage_id"))));
				lSwapDeclarationBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lSwapDeclarationBean;
	}

	@Override
	public List<SwapDeclarationBean> getVoyagePort(String voyage) {
		List<SwapDeclarationBean> lSwapDeclarationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.GET_VOYAGE_PORT, new Object[] { voyage });
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();

				bean.setId(checkData(String.valueOf(row.get("FROM_PORT_ID"))));
				bean.setText(checkData(String.valueOf(row.get("FROM_PORT_ID"))));
				lSwapDeclarationBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lSwapDeclarationBean;
	}

	@Override
	public List getSurcharge() {

		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.getSurcharge);

			for (Map row : rows) {
				HashMap map = new HashMap();
				map.put("Type", row.get("sur_name"));
				map.put("D20", 0.0);
				map.put("D40", 0.0);
				map.put("M20", 0.0);
				map.put("M40", 0.0);
				lTransQuotBean.add(map);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	public String checkData(String value) {
		value = value == null || value.equalsIgnoreCase("null") || value.isEmpty() ? "" : value;
		return value;
	}

	@Override
	public List<SwapDeclarationBean> save(SwapDeclarationBean bean) {

		String swapNo = generateSwapNo();

		List<SwapDeclarationBean> list = new ArrayList<>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vessel = bean.getVessel();
			String swapoption = bean.getSwapOption();
			String validfrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String week = bean.getWeek();
//			String sector = bean.getSector();
			bean.setSwapNo(swapNo);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(SwapDeclarationQueryUtil.insertheaderquery, new Object[] { swapNo, userId, vessel, swapoption, validfrom, validTo,week });
		     UserLog userLog = userlogDao.userLogForInsert(bean, bean.getSwapNo(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(bean, userLog, null);
			saveSwapPortPair(bean, swapNo);

		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(bean);
		return list;
	}

	@Override
	public List<SwapDeclarationBean> update(SwapDeclarationBean bean) {

		generateSwapNo();

		List<SwapDeclarationBean> list = new ArrayList<>();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vessel = bean.getVessel();
			String swapoption = bean.getSwapOption();
			String validfrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String swapNo = bean.getSwapNo();
			String week = bean.getWeek();
			SwapDeclarationBean oldBean=getData(swapNo);
			bean.setSwapNo(swapNo);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			jdbcTemplate.update(SwapDeclarationQueryUtil.updateswapHeader, new Object[] { validfrom, validTo, vessel, swapoption, userId,week, swapNo });

			jdbcTemplate.update(SwapDeclarationQueryUtil.swap_declarecharegs, new Object[] { swapNo });
			jdbcTemplate.update(SwapDeclarationQueryUtil.swap_declarecharegs_new, new Object[] { swapNo });
			jdbcTemplate.update(SwapDeclarationQueryUtil.swap_declareportpair, new Object[] { swapNo });
			jdbcTemplate.update(SwapDeclarationQueryUtil.swap_declareportpairnew, new Object[] { swapNo });
			
			saveSwapPortPair(bean, swapNo);
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, bean, bean.getSwapNo(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, bean, userLog, null);
		
			
		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(bean);
		return list;
	}

	@Override
	public List<SwapDeclarationBean> edit(String swapNo) {
		List<SwapDeclarationBean> list = new ArrayList<>();
		SwapDeclarationBean lSwapDeclarationBean = new SwapDeclarationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.fetchHeader, new Object[] { swapNo });

			for (Map row : rows) {
				lSwapDeclarationBean.setSwapNo(checkData(String.valueOf(row.get("swap_code"))));
				lSwapDeclarationBean.setValidFrom(checkData(String.valueOf(row.get("from_date"))));
				lSwapDeclarationBean.setValidTo(checkData(String.valueOf(row.get("to_date"))));
				lSwapDeclarationBean.setVessel(checkData(String.valueOf(row.get("vessel_optr"))));
				lSwapDeclarationBean.setSwapOption(checkData(String.valueOf(row.get("swap_option"))));
				lSwapDeclarationBean.setWeek(checkData(String.valueOf(row.get("week"))));
				//lSwapDeclarationBean.setSector(checkData(String.valueOf(row.get("sector"))));
			}
			editDetails(swapNo, lSwapDeclarationBean);
			list.add(lSwapDeclarationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void editDetails(String swapNo, SwapDeclarationBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<SwapDeclarationBean> list = new ArrayList<>();
		ArrayList<SwapDeclarationBean> listNew = new ArrayList<>();
		SwapDeclarationBean be = new SwapDeclarationBean();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.fetchportpair, new Object[] { swapNo });
			List<Map<String, Object>> rowsNew = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.fetchportpairnew, new Object[] { swapNo });
			int i = 1;
			int j = 1;
			for (Map row : rows) {

				SwapDeclarationBean lSwapDeclarationBean = new SwapDeclarationBean();

				lSwapDeclarationBean.setSwapdtlId(checkData(String.valueOf(row.get("SWAP_DTL_ID"))));
				lSwapDeclarationBean.setSsfVoyage(checkData(String.valueOf(row.get("SSF_VOYAGE"))));
				lSwapDeclarationBean.setPol(checkData(String.valueOf(row.get("pol"))));
				lSwapDeclarationBean.setPod(checkData(String.valueOf(row.get("pod"))));
				lSwapDeclarationBean.setLegselect(checkData(String.valueOf(row.get("LEG"))));
				lSwapDeclarationBean.setSlot(checkData(String.valueOf(row.get("SLOT_CODE"))));
				lSwapDeclarationBean.setSlotshortname(checkData(String.valueOf(row.get("mlo_short_name"))));
				lSwapDeclarationBean.setExcessRate(checkData(String.valueOf(row.get("excess_rate"))));
				lSwapDeclarationBean.setDg(checkData(String.valueOf(row.get("dg"))));
				lSwapDeclarationBean.setRf(checkData(String.valueOf(row.get("rf"))));
				lSwapDeclarationBean.setShipment(checkData(String.valueOf(row.get("shipment"))));
				lSwapDeclarationBean.setSector(checkData(String.valueOf(row.get("sector"))));
				lSwapDeclarationBean.setGfsVol(checkData(String.valueOf(row.get("GFS_VOL"))));

				ArrayList hanson = editHandSon(swapNo, lSwapDeclarationBean, i);

				lSwapDeclarationBean.setHandson(hanson);

				list.add(lSwapDeclarationBean);
			
				be.setChargesDetails(list);
				ArrayList<SwapDeclarationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

			for (Map row : rowsNew) {

				SwapDeclarationBean lSwapDeclarationBean = new SwapDeclarationBean();

				lSwapDeclarationBean.setSwapdtlId(checkData(String.valueOf(row.get("SWAP_DTL_ID"))));
				lSwapDeclarationBean.setSwapVoyage(checkData(String.valueOf(row.get("SWAP_VOYAGE"))));
				lSwapDeclarationBean.setSwapvol(checkData(String.valueOf(row.get("SWAP_VOL"))));
				lSwapDeclarationBean.setSwapWT(checkData(String.valueOf(row.get("SWAP_WT"))));
				lSwapDeclarationBean.setSwapSector(checkData(String.valueOf(row.get("swap_sector"))));

				ArrayList hansonNew = editHandSonNew(swapNo, lSwapDeclarationBean, j);

				lSwapDeclarationBean.setHandsonnew(hansonNew);

				listNew.add(lSwapDeclarationBean);
				
				be.setChargesDetailsNew(listNew);
				ArrayList<SwapDeclarationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				j++;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public ArrayList editHandSon(String swapNo, SwapDeclarationBean lSwapDeclarationBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
		
			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.quotationChargesQuery,
					new Object[] { swapNo, lSwapDeclarationBean.getSwapdtlId(),transId});
			for (Map row : rows1) {
				map = new HashMap();

				surname = String.valueOf(row.get("sur_name"));
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));				
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));
				

				hanson.add(map);

			}
			

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	
	public ArrayList editHandSonNew(String swapNo, SwapDeclarationBean lSwapDeclarationBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hansonNew = new ArrayList();
		try {

			String surname = "";
		
			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.quotationChargesQueryNew,
					new Object[] { swapNo, lSwapDeclarationBean.getSwapdtlId(),transId});
			for (Map row : rows1) {
				map = new HashMap();

				surname = String.valueOf(row.get("sur_name"));
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));				
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));
				

				hansonNew.add(map);

			}
			

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hansonNew;
	}

	private HashMap fetchEditCharges(String swapNo, String detialId) {

		HashMap quotCharges = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.quotationChargesQuery, new Object[] { swapNo, detialId });
			for (Map row : rows) {

				quotCharges.put((String.valueOf(row.get("chargekey"))).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	public void saveSwapPortPair(SwapDeclarationBean bean, String swapNo) {
		
		String swapDtlcode = "";

		try {
			ArrayList tableData = bean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				ArrayList chargesDetailsNew = (ArrayList) map.get("chargesDetailsNew");

				for (int j = 0; j < chargesDetails.size(); j++) {
					swapDtlcode = generateSwapDtlNo();
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					boolean flag = insertSwapCharges(swapNo, swapDtlcode, k + 1, handsonData, 1);
					insertSwapPortPair(objchargesDetails, swapNo, swapDtlcode, k + 1);

				}
				
				for (int m = 0; m < chargesDetailsNew.size(); m++) {
					if(!swapDtlcode.equalsIgnoreCase("")) {
					}else {
					   swapDtlcode = generateSwapDtlNo();
					}
					int k = m;
					HashMap objchargesDetailsNew = (HashMap) chargesDetailsNew.get(m);
					ArrayList handsonData1 = (ArrayList) objchargesDetailsNew.get("handsonswap");
					boolean flag1 = insertSwapCharges1(swapNo, swapDtlcode, k + 1, handsonData1, 1);
					insertSwapPortPairNew(objchargesDetailsNew, swapNo, swapDtlcode, k + 1);

				}
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void insertSwapPortPairNew(HashMap quotationDetail, String swapNo, String swapDtlcode, int qppId) {
		
		String validFromDate = null;
		SwapDeclarationBean obj  = new SwapDeclarationBean();
		obj.setSwapSector(String.valueOf(quotationDetail.get("swapSector")));
		obj.setSwapNo(swapNo);
		obj.setSwapVoyage(String.valueOf(quotationDetail.get("swapVoyage")));
		obj.setSwapWT(String.valueOf(quotationDetail.get("swapWT") ));
		obj.setSwapvol(String.valueOf(quotationDetail.get("swapvol")));
		String vessel = obj.getVessel();
		String swapoption = obj.getSwapOption();
		String validfrom = obj.getValidFrom();
		String validTo = obj.getValidTo();
		obj.setVessel(vessel);
		obj.setSwapOption(swapoption);
		obj.setValidFrom(validfrom);
		obj.setValidTo(validTo);
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			jdbcTemplate.update(SwapDeclarationQueryUtil.insertportpairquerynew, 
					new Object[] { swapDtlcode, swapNo, String.valueOf(quotationDetail.get("swapVoyage")), String.valueOf(quotationDetail.get("swapvoy")),
					String.valueOf(quotationDetail.get("swapWT")),String.valueOf(quotationDetail.get("swapSector"))});
			
			UserLog userLog = userlogDao.userLogForInsert(obj, swapNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(obj, userLog, null);
			
		}
		
	catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private void insertSwapPortPair(HashMap quotationDetail, String swapNo, String swapDtlcode, int qppId) {

		String validFromDate = null;
		SwapDeclarationBean obj  = new SwapDeclarationBean();
		obj.setPol(String.valueOf(quotationDetail.get("pol")));
		obj.setPod(String.valueOf(quotationDetail.get("pod")));
		obj.setGfsVol(String.valueOf(quotationDetail.get("gfsVol")));
		obj.setSector(String.valueOf(quotationDetail.get("sector")));
		obj.setSwapNo(swapNo);
		obj.setSsfVoyage(String.valueOf(quotationDetail.get("ssfVoyage")));
		obj.setLegselect(String.valueOf(quotationDetail.get("legselect")));
		obj.setSlot(String.valueOf(quotationDetail.get("slot")));
		obj.setExcessRate(String.valueOf(quotationDetail.get("excessRate")));
		obj.setDg(String.valueOf(quotationDetail.get("dg")));
		obj.setRf(String.valueOf(quotationDetail.get("rf")));
		obj.setShipment(String.valueOf(quotationDetail.get("shipment")));
		String vessel = obj.getVessel();
		String swapoption = obj.getSwapOption();
		String validfrom = obj.getValidFrom();
		String validTo = obj.getValidTo();
		obj.setVessel(vessel);
		obj.setSwapOption(swapoption);
		obj.setValidFrom(validfrom);
		obj.setValidTo(validTo);
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			jdbcTemplate.update(SwapDeclarationQueryUtil.insertportpairquery, 
					new Object[] { swapDtlcode, swapNo, String.valueOf(quotationDetail.get("ssfVoyage")),  String.valueOf(quotationDetail.get("pol")),
					String.valueOf(quotationDetail.get("pod")), String.valueOf(quotationDetail.get("legselect")),
					String.valueOf(quotationDetail.get("slot")), String.valueOf(quotationDetail.get("excessRate")),String.valueOf(quotationDetail.get("dg")),String.valueOf(quotationDetail.get("rf")),
					String.valueOf(quotationDetail.get("shipment")),String.valueOf(quotationDetail.get("sector")),String.valueOf(quotationDetail.get("gfsVol"))});
			
			UserLog userLog = userlogDao.userLogForInsert(obj, swapNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(obj, userLog, null);
			
		}
		
	catch (Exception e) {
			e.printStackTrace();
		}
	}

	private boolean insertSwapCharges(String swapNo, String swapDtlcode, int qppId, ArrayList handsonData, int transId) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = String.valueOf(handMap.get("Type"));
				surchargeCode = findSurchargeCode(surName);
				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {

					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
					
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
				

					
					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0)   || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) ) {

					
						flag = true;

						jdbcTemplate.update(SwapDeclarationQueryUtil.insertSwapChargesQuery, new Object[] { swapNo,swapDtlcode, qppId, surchargeCode,
								quantityValue_M20, quantityValue_M40,  quantityValue_D20, quantityValue_D40 });

						
					}

				
				}

			}

		} catch (Exception se) {
			se.printStackTrace();
		}
		return flag;
	}
	
	private boolean insertSwapCharges1(String swapNo, String swapDtlcode, int qppId, ArrayList handsonData1, int transId) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData1.size(); i++) {

				HashMap handMap = (HashMap) handsonData1.get(i);

				surName = String.valueOf(handMap.get("Type"));
				surchargeCode = findSurchargeCode(surName);
				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {

					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
					
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
				

					
					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0)   || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) ) {

					
						flag = true;

						jdbcTemplate.update(SwapDeclarationQueryUtil.insertSwapChargesNewQuery, new Object[] { swapNo,swapDtlcode, qppId, surchargeCode,
								quantityValue_M20, quantityValue_M40,  quantityValue_D20, quantityValue_D40 });

						
					}

				
				}

			}

		} catch (Exception se) {
			se.printStackTrace();
		}
		return flag;
	}
	
	public double checkDoubleData(String value) {
		double val=0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 :Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}		private void chargesInsert(String swapNo, String swapDtlcode, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(SwapDeclarationQueryUtil.insertSwapChargesQuery, new Object[] { swapNo, swapDtlcode, containerId, surchargeCode, quantityValue });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = String.valueOf(row.get("sur_code"));
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	public String generateSwapNo() {

		String quotationNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.swapcodequery);
			for (Map row : rows) {
				quotationNoValue = String.valueOf(row.get("swapNo"));
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	public String generateSwapDtlNo() {

		String quotationNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.swapDtlCodeQuery);
			for (Map row : rows) {
				quotationNoValue = String.valueOf(row.get("swapdtlNo"));
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	@Override
	public void delete(String swapNo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		SwapDeclarationBean bean;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			bean = getData(swapNo);
			jdbcTemplate.update(SwapDeclarationQueryUtil.swap_declaration, new Object[] {userDetails.getUserId(),swapNo });
			
			UserLog userLog = userlogDao.userLogForDelete(bean, swapNo, userDetails.getUserId());
			auditLogDao.auditLogForDelete(bean, userLog, null);
		} 
		
		catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		//jdbcTemplate.update(SwapDeclarationQueryUtil.swap_declarecharegs, new Object[] { swapNo });
	//	jdbcTemplate.update(SwapDeclarationQueryUtil.swap_declareportpair, new Object[] { swapNo });
		
		
	}
	public SwapDeclarationBean getData(String swapNo) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(swapNo);
			SwapDeclarationBean bean = jdbcTemplate.queryForObject(SwapDeclarationQueryUtil.fetchHeader, new Object[] { swapNo },
					new BeanPropertyRowMapper<>(SwapDeclarationBean.class));
			return bean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting currency");
		}
	}
	
	@Override
	public List<SwapDeclarationBean> getVoyageList() {
		List<SwapDeclarationBean> lSwapDeclarationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.GET_VOYAGE_LIST);
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();
				bean.setId(checkData(String.valueOf(row.get("id"))));
				bean.setText(checkData(String.valueOf(row.get("text"))));
				lSwapDeclarationBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lSwapDeclarationBean;
	}
	
	@Override
	public List<SwapDeclarationBean> getSectorList() {
		List<SwapDeclarationBean> lSwapDeclarationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.GET_SECTOR_LIST);
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();
				bean.setId(checkData(String.valueOf(row.get("id"))));
				bean.setText(checkData(String.valueOf(row.get("text"))));
				lSwapDeclarationBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lSwapDeclarationBean;
	}
	
	@Override
	public List<SwapDeclarationBean> getPortList() {
		List<SwapDeclarationBean> lSwapDeclarationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.GET_PORT_PORT, new Object[] {});
			for (Map row : rows) {
				SwapDeclarationBean bean = new SwapDeclarationBean();

				bean.setId(checkData(String.valueOf(row.get("port_code"))));
				bean.setText(checkData(String.valueOf(row.get("port_code"))));
				lSwapDeclarationBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lSwapDeclarationBean;
	}
	
	@Override
	public List<SwapDeclarationBean> view(String swapNo) {
		List<SwapDeclarationBean> list = new ArrayList<>();
		SwapDeclarationBean lSwapDeclarationBean = new SwapDeclarationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.fetchHeader, new Object[] { swapNo });

			for (Map row : rows) {
				lSwapDeclarationBean.setSwapNo(checkData(String.valueOf(row.get("swap_code"))));
				lSwapDeclarationBean.setValidFrom(checkData(String.valueOf(row.get("from_date"))));
				lSwapDeclarationBean.setValidTo(checkData(String.valueOf(row.get("to_date"))));
				lSwapDeclarationBean.setVessel(checkData(String.valueOf(row.get("vessel_optr"))));
				lSwapDeclarationBean.setSwapOption(checkData(String.valueOf(row.get("swap_option"))));
				lSwapDeclarationBean.setWeek(checkData(String.valueOf(row.get("week"))));
			}
			viewDetails(swapNo, lSwapDeclarationBean);
			list.add(lSwapDeclarationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	public void viewDetails(String swapNo, SwapDeclarationBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<SwapDeclarationBean> list = new ArrayList<>();
		ArrayList<SwapDeclarationBean> listNew = new ArrayList<>();
		SwapDeclarationBean be = new SwapDeclarationBean();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.fetchportpair, new Object[] { swapNo });
			List<Map<String, Object>> rowsNew = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.fetchportpairnew, new Object[] { swapNo });
			int i = 1;
			int j = 1;
			for (Map row : rows) {

				SwapDeclarationBean lSwapDeclarationBean = new SwapDeclarationBean();

				lSwapDeclarationBean.setSwapdtlId(checkData(String.valueOf(row.get("SWAP_DTL_ID"))));
				lSwapDeclarationBean.setSsfVoyage(checkData(String.valueOf(row.get("SSF_VOYAGE"))));
				lSwapDeclarationBean.setPol(checkData(String.valueOf(row.get("pol"))));
				lSwapDeclarationBean.setPod(checkData(String.valueOf(row.get("pod"))));
				lSwapDeclarationBean.setLegselect(checkData(String.valueOf(row.get("LEG"))));
				lSwapDeclarationBean.setSlot(checkData(String.valueOf(row.get("SLOT_CODE"))));
				lSwapDeclarationBean.setSlotshortname(checkData(String.valueOf(row.get("mlo_short_name"))));
				lSwapDeclarationBean.setExcessRate(checkData(String.valueOf(row.get("excess_rate"))));
				lSwapDeclarationBean.setDg(checkData(String.valueOf(row.get("dg"))));
				lSwapDeclarationBean.setRf(checkData(String.valueOf(row.get("rf"))));
				lSwapDeclarationBean.setShipment(checkData(String.valueOf(row.get("shipment"))));
				lSwapDeclarationBean.setSector(checkData(String.valueOf(row.get("sector"))));
				lSwapDeclarationBean.setGfsVol(checkData(String.valueOf(row.get("GFS_VOL"))));
				ArrayList hadson = new ArrayList();

				ArrayList hanson = viewHandSon(swapNo, lSwapDeclarationBean, i);
				
				lSwapDeclarationBean.setHandson(hanson);

				list.add(lSwapDeclarationBean);
				
				be.setChargesDetails(list);
				ArrayList<SwapDeclarationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}
			
			for (Map row : rowsNew) {

				SwapDeclarationBean lSwapDeclarationBean = new SwapDeclarationBean();

				lSwapDeclarationBean.setSwapdtlId(checkData(String.valueOf(row.get("SWAP_DTL_ID"))));
				lSwapDeclarationBean.setSwapVoyage(checkData(String.valueOf(row.get("SWAP_VOYAGE"))));
				lSwapDeclarationBean.setSwapvol(checkData(String.valueOf(row.get("SWAP_VOL"))));
				lSwapDeclarationBean.setSwapWT(checkData(String.valueOf(row.get("SWAP_WT"))));
				lSwapDeclarationBean.setSwapSector(checkData(String.valueOf(row.get("swap_sector"))));
				ArrayList hadson = new ArrayList();

				ArrayList hanson = viewHandSonNew(swapNo, lSwapDeclarationBean, j);
				
				lSwapDeclarationBean.setHandsonnew(hanson);

				listNew.add(lSwapDeclarationBean);
				
				be.setChargesDetailsNew(listNew);
				ArrayList<SwapDeclarationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				j++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	public ArrayList viewHandSon(String swapNo, SwapDeclarationBean lSwapDeclarationBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
		
			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.quotationChargesQueryNewForView,
					new Object[] { swapNo, lSwapDeclarationBean.getSwapdtlId(),transId});
			for (Map row : rows1) {
				map = new HashMap();

				surname = String.valueOf(row.get("surNameSwap"));
				map.put("Type", row.get("surNameSwap"));
				map.put("M20", row.get("m20Swap"));
				map.put("M40", row.get("m40Swap"));				
				map.put("D20", row.get("d20Swap"));
				map.put("D40", row.get("d40Swap"));

				hanson.add(map);

			}
			

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	
	public ArrayList viewHandSonNew(String swapNo, SwapDeclarationBean lSwapDeclarationBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname1 = "";
		
			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SwapDeclarationQueryUtil.quotationChargesQueryNewgfsForView,
					new Object[] { swapNo, lSwapDeclarationBean.getSwapdtlId(),transId});
			for (Map row : rows1) {
				map = new HashMap();

				surname1 = String.valueOf(row.get("surNameGfs"));
				map.put("TypeGFS", row.get("surNameGfs"));
				map.put("M20GFS", row.get("m20Gfs"));
				map.put("M40GFS", row.get("m40Gfs"));				
				map.put("D20GFS", row.get("d20Gfs"));
				map.put("D40GFS", row.get("d40Gfs"));

				hanson.add(map);

			}
			

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	
}
