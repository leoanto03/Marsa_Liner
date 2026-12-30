package com.feedertech.salesmktg.porttariff;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;

@Repository
public class PortTariffDAOImpl implements PortTariffDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortTariffDAOImpl.class);
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;



	@Override
	public List getDropDownValue() {
		List lPortTariffBean = new ArrayList<PortTariffBean>();
		try {
			HashMap<String, List<PortTariffBean>> map = new HashMap<String, List<PortTariffBean>>();
			map.put("chargeType", getChargesType());
			map.put("currency", getCurrency());
			map.put("slabOn", getSlabOnSelect2());
			lPortTariffBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffBean;
	}

	@Override
	public List<PortTariffBean> getChargesType() {
		List<PortTariffBean> lPortTariffBean = new ArrayList<PortTariffBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortTariffBean = jdbcTemplate.query(PortTariffQueryUtil.CHARGES_TYPE, new BeanPropertyRowMapper<PortTariffBean>(PortTariffBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffBean;
	}

	@Override
	public List<PortTariffBean> getCurrency() {
		List<PortTariffBean> lPortTariffBean = new ArrayList<PortTariffBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortTariffBean = jdbcTemplate.query(PortTariffQueryUtil.CURRENCY, new BeanPropertyRowMapper<PortTariffBean>(PortTariffBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffBean;
	}

	public List getSlabOnSelect2() {
		List lPortTariffBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(PortTariffQueryUtil.SLAB_ON);
			for (Map row : rowsdata) {
				HashMap map = new HashMap();

				map.put("id", row.get("slabCode"));
				map.put("text", row.get("slabDesc"));
				lPortTariffBean.add(row.get("slabCode"));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffBean;
	}

	@Override
	public List<PortTariffBean> getSlabOn() {
		List<PortTariffBean> lPortTariffBean = new ArrayList<PortTariffBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortTariffBean = jdbcTemplate.query(PortTariffQueryUtil.SLAB_ON, new BeanPropertyRowMapper<PortTariffBean>(PortTariffBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffBean;
	}

	@Override
	public void copyPorttariff(PortTariffBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String port = bean.getPort();
			String copyPort = bean.getCopyPort();
			jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS, new Object[] { copyPort });
			jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF, new Object[] { copyPort });
			String query = PortTariffQueryUtil.SEARCH_PORT_TARIFF + "where  PORT='" + port + "' and valid_to IS NULL";
			List<PortTariffBean> lPortTariffBean = new ArrayList<PortTariffBean>();
			lPortTariffBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<PortTariffBean>(PortTariffBean.class));

			for (PortTariffBean obj : lPortTariffBean) {
				String displa = obj.getDisplayOrder() == null ? "0" : obj.getDisplayOrder();
				String serv = obj.getServiceTax()== null ? "N" : obj.getServiceTax();
				String reb = obj.getRebate()== null ? "N" : obj.getRebate();
				int id = jdbcTemplate.queryForObject(PortTariffQueryUtil.GENERATE_ID, Integer.class);
				System.out.println(id);
				jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF, new Object[] { id, copyPort, obj.getChargeType(), obj.getValidFrom(), obj.getCurrency(), obj.getChargeOn(), Integer.parseInt(displa), Double.parseDouble(obj.getDirectCalc()), serv,reb });
				jdbcTemplate.update(PortTariffQueryUtil.COPY_PORTTARIFF, new Object[] { id, Integer.parseInt(obj.getId()) });

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
	}

	@Override
	public CommonUtilityBean insertPorttariff(PortTariffBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		CommonUtilityBean resultBean = new CommonUtilityBean();
		try {
			int id = 1;
			int oldid = 0;
			id = jdbcTemplate.queryForObject(PortTariffQueryUtil.GENERATE_ID, Integer.class);
			
			boolean hasEffectiveDateConflict = jdbcTemplate.queryForObject(PortTariffQueryUtil.HAS_EFFECTIVE_DATE_CONFLICT, new Object[] { bean.getValidFrom(), bean.getPort(), bean.getChargeType() }, Boolean.class);
			if(hasEffectiveDateConflict) {
				resultBean.setMessage("Tariff has Effective Date Conflict");
				return resultBean;
			}
			
			jdbcTemplate.update(PortTariffQueryUtil.UPDATE_PERVIOUS_RECORD, new Object[] { bean.getValidFrom(), bean.getChargeType(), bean.getPort() });
			oldid = jdbcTemplate.queryForObject(PortTariffQueryUtil.GENERATE_OLD_ID, new Object[] { bean.getChargeType(), bean.getPort() }, Integer.class);
			System.out.println(bean.getServiceTax());
			
			if(Integer.parseInt(bean.getDisplayOrder()) == -1) {
				int displayOrder = jdbcTemplate.queryForObject(PortTariffQueryUtil.GET_NEXT_DISPLAY_ORDER, new Object[] { bean.getPort() }, Integer.class);
				bean.setDisplayOrder(String.valueOf(displayOrder));
			}
			
			jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF, new Object[] { id, bean.getPort(), bean.getChargeType(), bean.getValidFrom(), bean.getCurrency(), bean.getChargeOn(), Integer.parseInt(bean.getDisplayOrder()), Double.parseDouble(bean.getDirectCalc()), bean.getServiceTax(),bean.getRebate() });
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    UserLog userLog = userlogDao.userLogForInsert(bean, String.valueOf(id) , userDetails.getUserId());
		 auditLogDao.auditLogForInsert(bean, userLog, null);	


			String calcutetype = bean.getCalcutetype();
			ArrayList detailData = bean.getDetailData();
			if (calcutetype.equalsIgnoreCase("slab")) {
				for (int i = 0; i < detailData.size() - 1; i++) {
					HashMap map = (HashMap) detailData.get(i);
				//	if (oldid != 0) {
				//		jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS_NEW, new Object[] { oldid });
				//		jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] { oldid, null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation"), null, calcutetype, null, map.get("slabon3"), map.get("operation2"),map.get("minimumvalue") });
				//	}
					jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] { id, null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation"), null, calcutetype, null, map.get("slabon3"), map.get("operation2"),map.get("minimumvalue") });

				}

			} else if (calcutetype.equalsIgnoreCase("increamental")) {
				for (int i = 0; i < detailData.size() - 1; i++) {
					HashMap map = (HashMap) detailData.get(i);
					//if (oldid != 0) {
				//		jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS_NEW, new Object[] { oldid });
				//		jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] { oldid, null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), null, calcutetype, null, null, null,null });
				//	}
					jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] { id, null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), null, calcutetype, null, null, null,null });

				}

			} else if (calcutetype.equalsIgnoreCase("flat")) {
				for (int i = 0; i < detailData.size(); i++) {
					HashMap map = (HashMap) detailData.get(i);
				//	if (oldid != 0) {
				//		jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS_NEW, new Object[] { oldid });
				//		jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] { oldid, null, null, null, map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), map.get("operation2"), calcutetype, null, null, null,null });
				//	}
					jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] { id, null, null, null, map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), map.get("operation2"), calcutetype, null, null, null,null });

				}
			}
			
			if(oldid!=0){
				int voyageclose  = jdbcTemplate.queryForObject(PortTariffQueryUtil.ESTIMATE_VOYAGE_CLOSE, new Object[] { bean.getValidFrom(), bean.getPort() }, Integer.class);
				if(voyageclose>0){
			
				TransModuleMailFormat.sendTariff("PORT TARIFF UPDATED -"+bean.getPort(),"The Date (Valid From- "+bean.getValidFrom()+") of the port tariff (for Port - "+bean.getPort()+") has been updated. Hence,the port charges for the corresponding voyages will be updated in the voyage costing accordingly.");
			}
				
			}
			
			resultBean.setSuccess(true);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);

		}
		
		return resultBean;
		
	}
	
	@Override
	public void updatePorttariff(PortTariffBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			
			String id = bean.getPorttariffId();
			
			System.out.println(id);
			jdbcTemplate.update(PortTariffQueryUtil.UPDATE_PORTTARIFF, new Object[] {bean.getPort(), 
		            bean.getChargeType(), 
		            bean.getValidFrom(),
		            bean.getValidTo(),
		            bean.getCurrency(), 
		            bean.getChargeOn(), 
		            Integer.parseInt(bean.getDisplayOrder()), 
		            Double.parseDouble(bean.getDirectCalc()), 
		            bean.getServiceTax(), 
		            bean.getRebate(), 
		            id  });
			System.out.println(id);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    UserLog userLog = userlogDao.userLogForInsert(bean, String.valueOf(id) , userDetails.getUserId());
		 auditLogDao.auditLogForInsert(bean, userLog, null);	


			String calcutetype = bean.getCalcutetype();
			ArrayList detailData = bean.getDetailData();
			if (calcutetype.equalsIgnoreCase("slab")) {
				for (int i = 0; i < detailData.size() - 1; i++) {
					HashMap map = (HashMap) detailData.get(i);
					System.out.println(id);
					
//						jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS_NEW, new Object[] {id });
						jdbcTemplate.update(PortTariffQueryUtil.UPDATE_PORTTARIFF_CALC, new Object[] { null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation"), null, calcutetype, null, map.get("slabon3"), map.get("operation2"),map.get("minimumvalue"),id });
//						jdbcTemplate.update(PortTariffQueryUtil.update_potrtariff_details, new Object[] {id, null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation"), null, calcutetype, null, map.get("slabon3"), map.get("operation2"),map.get("minimumvalue") });
					}
					

				}

			 else if (calcutetype.equalsIgnoreCase("increamental")) {
				for (int i = 0; i < detailData.size() - 1; i++) {
					HashMap map = (HashMap) detailData.get(i);
					System.out.println(id);
					
//						jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS_NEW, new Object[] { bean.getId() });
					jdbcTemplate.update(PortTariffQueryUtil.UPDATE_PORTTARIFF_CALC, new Object[] {null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), null, calcutetype, null, null, null,null, id  });
						//jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] {id, null, map.get("from"), map.get("to"), map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), null, calcutetype, null, null, null,null });
					}
					

				}

			 else if (calcutetype.equalsIgnoreCase("flat")) {
				for (int i = 0; i < detailData.size(); i++) {
					HashMap map = (HashMap) detailData.get(i);
					System.out.println(id);
					
//						jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS_NEW, new Object[] { bean.getId() });
					jdbcTemplate.update(PortTariffQueryUtil.UPDATE_PORTTARIFF_CALC, new Object[] { null, null, null, map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), map.get("operation2"), calcutetype, null, null, null,null,id });
						//jdbcTemplate.update(PortTariffQueryUtil.INSERT_PORTTARIFF_CALC, new Object[] { id, null, null, null, map.get("chargeunit"), map.get("slabon1"), map.get("slabon2"), map.get("operation1"), map.get("operation2"), calcutetype, null, null, null,null });
				}
				
					

				}
			
			
			
				int voyageclose  = jdbcTemplate.queryForObject(PortTariffQueryUtil.ESTIMATE_VOYAGE_CLOSE, new Object[] { bean.getValidFrom(), bean.getPort() }, Integer.class);
				if(voyageclose>0){
			
				TransModuleMailFormat.sendTariff("PORT TARIFF UPDATED -"+bean.getPort(),"The Date (Valid From- "+bean.getValidFrom()+") of the port tariff (for Port - "+bean.getPort()+") has been updated. Hence,the port charges for the corresponding voyages will be updated in the voyage costing accordingly.");
			}
				
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}
		
		
	}

	@Override
	public List<PortTariffBean> searchPortTariff(PortTariffBean bean) {
		List<PortTariffBean> lPortTariffBean = new ArrayList<PortTariffBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String port = bean.getPort();
			String chargeType = bean.getChargeType();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();

			String wherecondi = "";

			if (!"".equals(chargeType) && chargeType != null) {
				if (wherecondi.isEmpty()) {
					wherecondi = "where PORT_CHARGE_TYPE ='" + chargeType + "'";
					;
				} else {
					wherecondi = wherecondi + " and PORT_CHARGE_TYPE ='" + chargeType + "'";
				}
			}
			if (!"".equals(port) && port != null) {
				if (wherecondi.isEmpty()) {
					wherecondi = "where PORT ='" + port + "'";
					;
				} else {
					wherecondi = wherecondi + " and PORT ='" + port + "'";
				}

			}

			if (!"".equals(validFrom) && validFrom != null) {

				if (wherecondi.isEmpty()) {
					wherecondi = "where VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
				} else {
					wherecondi = wherecondi + "  and VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
				}

			}

			if (!"".equals(validTo) && validTo != null) {

				if (wherecondi.isEmpty()) {
					wherecondi = "where  VALID_TO <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
				} else {

					wherecondi = wherecondi + "  and  VALID_TO <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
				}

			}
			
			String userRestrictionQuery = " ( NOT EXISTS (  SELECT 1 FROM tariff_user_sector_mapping WHERE user_id = '" + userId + "' ) or ptc.port IN ( SELECT DISTINCT sps.port FROM sector_proforma_schedule sps WHERE sps.sector_code IN ( SELECT sector_id FROM tariff_user_sector_mapping WHERE user_id = '" + userId + "' ) UNION SELECT unnest(string_to_array(port, ',')) FROM employee_master WHERE emp_id = '" + userId + "' ))";
			
			if(wherecondi.length() > 0) {
				wherecondi += " and ";
			} else {
				wherecondi += " where ";
			}
			wherecondi += userRestrictionQuery;
			
			System.out.println(PortTariffQueryUtil.SEARCH_PORT_TARIFF + " " + wherecondi);

			lPortTariffBean = jdbcTemplate.query(PortTariffQueryUtil.SEARCH_PORT_TARIFF + " " + wherecondi, new BeanPropertyRowMapper<PortTariffBean>(PortTariffBean.class));
			auditLogDao.auditLogForInsertList(new Object(), "F0149", "", "LIST");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();
		}
		return lPortTariffBean;
	}

	@Override
	public List<PortTariffBean> viewPortTariff(PortTariffBean bean) {
		List<PortTariffBean> lPortTariffBean = new ArrayList<PortTariffBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String port = bean.getPort();
			String chargeType = bean.getChargeType();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();

			lPortTariffBean = jdbcTemplate.query(PortTariffQueryUtil.VIEW_PORT_TARIFF, new Object[] { port }, new BeanPropertyRowMapper<PortTariffBean>(PortTariffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffBean;
	}

	@Override
	public List editPortTariff(String id) {
		List lPortTariffBean = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String wherecondi = "where PORT_TARIFF_SK=" + id;
			ArrayList data = new ArrayList();

			PortTariffBean bean = new PortTariffBean();
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(PortTariffQueryUtil.SEARCH_PORT_TARIFF + wherecondi);
			for (Map row : rowsdata) {
				bean.setId(id);
				bean.setPort(String.valueOf(row.get("port")));
				bean.setChargeType(String.valueOf(row.get("chargeType")));
				bean.setCurrency(String.valueOf(row.get("currency")));
				bean.setValidFrom(String.valueOf(row.get("validFrom")));
				bean.setValidTo(String.valueOf(row.get("validTo")));
				bean.setDisplayOrder(String.valueOf(row.get("DISPLAY_ORDER")));
				bean.setDirectCalc(String.valueOf(row.get("direct_calculation")));
				bean.setServiceTax(checkData(String.valueOf(row.get("serviceTax"))).isEmpty()?"N":checkData(String.valueOf(row.get("serviceTax"))));				
				bean.setRebate(checkData(String.valueOf(row.get("rebate"))).isEmpty()?"N":checkData(String.valueOf(row.get("rebate"))));

			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffQueryUtil.GET_PORTCHARGE_NEW, new Object[] { Integer.parseInt(id) });
			String type = "";
			for (Map row : rows) {
				HashMap map = new HashMap();
				type = String.valueOf(row.get("type"));
				if (type.equalsIgnoreCase("slab")) {

					map.put("chargeunit", Double.parseDouble(String.valueOf(row.get("CHARGE_PER_UNIT"))));
					map.put("slabon1", row.get("SLAB_ON1"));
					map.put("from", Double.parseDouble(String.valueOf(row.get("RANGE_FROM"))));
					map.put("to", Double.parseDouble(String.valueOf(row.get("RANGE_TO"))));
					map.put("slabon2", row.get("SLAB_ON2"));
					map.put("operation", row.get("Operation1"));
					map.put("slabon3", row.get("SLAB_ON3"));
					map.put("operation2", row.get("Operation3"));
					map.put("minimumvalue", row.get("minimum_value"));
				} else if (type.equalsIgnoreCase("flat")) {

					map.put("chargeunit", Double.parseDouble(String.valueOf(row.get("CHARGE_PER_UNIT"))));
					map.put("slabon1", row.get("SLAB_ON1"));
					map.put("slabon2", row.get("SLAB_ON2"));
					map.put("operation1", row.get("Operation1"));
					map.put("operation2", row.get("Operation2"));

				} else if (type.equalsIgnoreCase("increamental")) {

					map.put("chargeunit", Double.parseDouble(String.valueOf(row.get("CHARGE_PER_UNIT"))));
					map.put("slabon1", row.get("SLAB_ON1"));
					map.put("from", Double.parseDouble(String.valueOf(row.get("RANGE_FROM"))));
					map.put("to", Double.parseDouble(String.valueOf(row.get("RANGE_TO"))));
					map.put("slabon2", row.get("SLAB_ON2"));
					map.put("operation1", row.get("operation1"));
				}
				data.add(map);

			}
			bean.setCalcutetype(type);
			bean.setSlabhandson(data);
			lPortTariffBean.add(bean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffBean;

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
	public void deletePortTariff(int id) {
		System.out.println(id);
		List lPortTariffBean = editPortTariff(String.valueOf(id));
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_DETAILS_NEW, new Object[] { id });
		jdbcTemplate.update(PortTariffQueryUtil.DELETE_TARIFF_NEW, new Object[] { id });
		for (int i = 0; i < lPortTariffBean.size(); i++) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
		UserLog userLog = userlogDao.userLogForDelete(lPortTariffBean.get(i), String.valueOf(id), userDetails.getUserId());
		auditLogDao.auditLogForDelete(lPortTariffBean.get(i), userLog, null);
		}
	}

	@Override
	public boolean checkChargeType(String chargeType) {
		boolean result = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int id = 0;
		if(chargeType.contains("'")){
			chargeType=chargeType.replace("'", "''");
		}
		try{
		id = jdbcTemplate.queryForObject(PortTariffQueryUtil.selectChargeName + "upper(REPLACE('" + chargeType + "',' ',''))", Integer.class);
		System.out.println(id);
		if (id > 0) {
			result = true;
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;

	}

	@Override
	public PortTariffResultBean insertChargeType(PortTariffBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean result = false;
		PortTariffResultBean rebean = new PortTariffResultBean();
		String chargeCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			chargeCode = jdbcTemplate.queryForObject(PortTariffQueryUtil.geChargeTypeCode, String.class);
			String active = bean.isActive() ? "Y" : "N";
			jdbcTemplate.update(PortTariffQueryUtil.insertChargeType, new Object[] { chargeCode, bean.getChargetypenew(), bean.getRemarks(), active, userDetails.getUserId() });
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		rebean.setSuccess(result);
		rebean.setCode(chargeCode);
		return rebean;

	}
}
