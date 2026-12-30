package com.feedertech.master.payer.payergroup;

import java.sql.Types;
import java.util.ArrayList;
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
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Asset.AssetMasterDAOImpl;
import com.feedertech.finance.controlscreen.Asset.AssetMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@SuppressWarnings("deprecation")
@Repository
public class PayergroupDAOImpl implements PayergroupDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AssetMasterDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	SimpleJdbcInsert jtemplate1;

	@SuppressWarnings("deprecation")
	// Asset Add
	@Override
	public boolean addCustomerGroup(PayergroupResultBean objcustomergroupResultBean, String userId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		String customerCode = null;
		Integer customergroupid1;
		try {

			String customergroupid = objcustomergroupResultBean.getCustomerBean().getCustomergroupid();
			String customergroupname = objcustomergroupResultBean.getCustomerBean().getCustomergroupname().toUpperCase();
			String countryName = objcustomergroupResultBean.getCustomerBean().getCountryName();
			PayergroupBean bean = new PayergroupBean();
			bean.setCustomergroupname(customergroupname);
			bean.setCustomergroupid(customergroupid);
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			SimpleJdbcInsert jtemplate1 = new SimpleJdbcInsert(dataSource);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			parameters.put("CUSTOMER_GROUP_ID", customergroupid);
			parameters.put("CUSTOMER_GROUP_NAME", customergroupname);
			parameters.put("COUNTRY_NAME", countryName);
			
			int i1 = jdbcTemplate.queryForInt(PayergroupQueryUtil.sCheccustomergroupname, new Object[] { customergroupname });
			System.out.println("i***************************************************" + i1);
			if (i1 == 0) {
				customergroupid1 = jdbcTemplate.queryForInt(PayergroupQueryUtil.sAddCustomerGroup,customergroupname,countryName);
				
				if (customergroupid1 != null) {
					/*String[] customercode = objcustomergroupResultBean.getSelected();
					for (int i = 0; i < customercode.length; i++) {
						parameters.put("customergroupid", customergroupid1);
						parameters.put("customercode", customercode[i]);
						String Id = String.valueOf(customergroupid1);
						String companyCode = customercode[i];
						*/
						
						for (int i = 0; i < objcustomergroupResultBean.getLcustomergroupBean().size(); i++) {
							parameters.put("customergroupid", customergroupid1);
							parameters.put("customercode",  objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
							String Id = String.valueOf(customergroupid1);
							String companyCode = objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode();
						
						
						bean.setCustomercode(companyCode);
						namedjdbcTemplate.update(PayergroupQueryUtil.sAddCustomerGroupDetail, parameters);
						UserLog userLog = userlogDao.userLogForInsert(bean, Id, userDetails.getUserId());
						auditLogDao.auditLogForInsert(bean, userLog, null);
						// }
					}
				}
				isAdded = true;

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCompanyDetails", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	// Populate checkbox list
	@Override
	public List<PayergroupBean> getCustomerDetailsList() {
		List<PayergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PayergroupQueryUtil.sViewCustomerDetails);
			for (Map row : rows) {
				PayergroupBean objcustomergroupBean = new PayergroupBean();
				objcustomergroupBean.setCustomercode((String) row.get("customercode"));
				objcustomergroupBean.setCustomername((String) row.get("customername"));
				lcustomergroupBean.add(objcustomergroupBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			// throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return lcustomergroupBean;
	}

	// Populate main table list
	@Override
	public List<PayergroupBean> getCustomerList() {
		List<PayergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PayergroupQueryUtil.sViewCustomerList);
			for (Map row : rows) {
				PayergroupBean objcustomergroupBean = new PayergroupBean();
				Integer Customergroupcode = (Integer) row.get("PAYER_GROUP_ID");
				objcustomergroupBean.setCustomergroupcode(Customergroupcode.toString());
				objcustomergroupBean.setCustomergroupname((String) row.get("PAYER_GROUP_NAME"));
				objcustomergroupBean.setCustomername((String) row.get("customername"));
				objcustomergroupBean.setCountryName((String) row.get("countryName"));
				lcustomergroupBean.add(objcustomergroupBean);
			}
			
			try {
				PayergroupBean beanLog = new PayergroupBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			// throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return lcustomergroupBean;
	}

	// Asset Delete
	@Override
	public boolean deleteCustomerGroup(String customergroupcode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isDeleted = false;
		try {
			PayergroupResultBean bean = editCustomerGroup(customergroupcode);
			List<PayergroupBean> oldBean = bean.getLcustomergroupBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String groupname = jdbcTemplate.queryForObject(PayergroupQueryUtil.SELECT_GROUP_NAME, new Object[] { Integer.parseInt(customergroupcode) },String.class);
			jdbcTemplate.update(PayergroupQueryUtil.DELETE_CUSTOMER_GROUP_DETAIL, Integer.parseInt(customergroupcode));
			val = jdbcTemplate.update(PayergroupQueryUtil.DELETE_CUSTOMER_GROUP, Integer.parseInt(customergroupcode));
			if (val > 0){
				isDeleted = true;
				for(PayergroupBean list : oldBean){
					list.setCustomergroupname(groupname);
					UserLog userLog = userlogDao.userLogForDelete(list, customergroupcode.toString(), userDetails.getUserId());
					auditLogDao.auditLogForDelete(list, userLog, null);
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteCompanyDetail", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_DELETE);
		}
		return isDeleted;
	}

	// Asset Edit
	@Override
	public PayergroupResultBean editCustomerGroup(String customergroupcode) throws CustomException {
		PayergroupBean objcustomergroupBean = new PayergroupBean();
		PayergroupResultBean resultBean = new PayergroupResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { customergroupcode };
			Map row = jdbcTemplate.queryForMap(PayergroupQueryUtil.sEditCustomerGroup, params, types);
			Integer bdcustomergroupid = (Integer) row.get("customergroupid");
			String customergroupid = bdcustomergroupid.toString();
			objcustomergroupBean.setCustomergroupid(bdcustomergroupid.toString());
			objcustomergroupBean.setCustomergroupname((String) row.get("customergroupname"));
			objcustomergroupBean.setCountryName((String) row.get("countryName"));
			List<PayergroupBean> customerList = new ArrayList<>();
			customerList = jdbcTemplate.query(PayergroupQueryUtil.sEditCustomerGroupDetail, new BeanPropertyRowMapper<>(
					PayergroupBean.class), Integer.parseInt(customergroupid));
			objcustomergroupBean.setIsEdit(true);
			resultBean.setCustomerBean(objcustomergroupBean);
			resultBean.setLcustomergroupBean(customerList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in editCompanyDetails", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_EDIT);
		}
		return resultBean;
	}

	// Asset Update


	@Override
	public boolean updateCustomerGroup(PayergroupResultBean objcustomergroupResultBean, String userId) throws CustomException {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int val = 1;
		try {
			PayergroupBean objcustomergroupBean = objcustomergroupResultBean.getCustomerBean();
			String customergroupid = objcustomergroupBean.getCustomergroupid();
			String Customergroupname = objcustomergroupBean.getCustomergroupname().toUpperCase();
			String countryName = objcustomergroupResultBean.getCustomerBean().getCountryName();
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			
	
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			parameters.put("customergroupid", Integer.parseInt(customergroupid));
			parameters.put("customergroupname", Customergroupname);
			parameters.put("countryname", countryName);
			parameters.put("userid", userId);
			int k = jdbcTemplate
					.queryForInt(PayergroupQueryUtil.sCheccustomergroupnameUpdate, new Object[] { Customergroupname, Integer.parseInt(customergroupid) });
			System.out.println("k***************************************************" + k);
			String  customergroupname = "";
			if (k == 0) {
				PayergroupBean oldHeader = new PayergroupBean();
				
				customergroupname = jdbcTemplate.queryForObject(PayergroupQueryUtil.SELECT_GROUP_NAME, new Object[] { Integer.parseInt(customergroupid) },String.class);
				oldHeader.setCustomergroupname(customergroupname);
				oldHeader.setCustomercode("");
				namedjdbcTemplate.update(PayergroupQueryUtil.sUpdateCustomerGroup, parameters);
				UserLog userLog = userlogDao.userLogForUpdate(oldHeader, objcustomergroupBean, customergroupid, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldHeader, objcustomergroupBean, userLog, null);
				
				int i1 = jdbcTemplate.queryForInt(PayergroupQueryUtil.sCheckCustomerGroupID1, new Object[] { Integer.parseInt(customergroupid) });
				if (i1 > 0) {
					jdbcTemplate.update(PayergroupQueryUtil.sDeleteCustomerGroupDetail1, Integer.parseInt(customergroupid) );
				}
				
				for (int i = 0; i < objcustomergroupResultBean.getLcustomergroupBean().size(); i++) {
					PayergroupBean bean = new PayergroupBean();
					parameters.put("customergroupid", Integer.parseInt(customergroupid));
					parameters.put("customercode",  objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
					bean.setCustomercode( objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode() );
					bean.setCustomergroupname(objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomername().toUpperCase());
				
				namedjdbcTemplate.update(PayergroupQueryUtil.sAddCustomerGroupDetail, parameters);
				UserLog userLog1 = userlogDao.userLogForInsert(bean, customergroupid, userDetails.getUserId());
				auditLogDao.auditLogForInsert(bean, userLog, null);
			}
				
				/*
				if (objcustomergroupResultBean.getSelected() != null) {
					PayergroupBean bean = new PayergroupBean();
					for (int j = 0; j < objcustomergroupResultBean.getSelected().length; j++) {
						String[] customercode = objcustomergroupResultBean.getSelected();
						for (int i = 0; i < customercode.length; i++) {
							parameters = new HashMap();
							parameters.put("customergroupid", Integer.parseInt(customergroupid));
							parameters.put("customercode", customercode[i]);
							bean.setCustomercode(customercode[i]);
							bean.setCustomergroupname(objcustomergroupBean.getCustomergroupname().toUpperCase());
							int i1 = jdbcTemplate.queryForInt(PayergroupQueryUtil.sCheckCustomerGroupID, new Object[] { Integer.parseInt(customergroupid),
									customercode[i] });
							if (i1 == 0) {
								namedjdbcTemplate.update(PayergroupQueryUtil.sAddCustomerGroupDetail, parameters);
								UserLog userLog1 = userlogDao.userLogForInsert(bean, customergroupid, userDetails.getUserId());
								auditLogDao.auditLogForInsert(bean, userLog1, null);
						 
							}

						}
					}
				}

				if (objcustomergroupResultBean.getUnselected() != null) {
					for (int j = 0; j < objcustomergroupResultBean.getUnselected().length; j++) {
						String[] customercode = objcustomergroupResultBean.getUnselected();
						for (int i = 0; i < customercode.length; i++) {
							parameters = new HashMap();
							parameters.put("customergroupid", customergroupid);
							parameters.put("customercode", customercode[i]);
							int i1 = jdbcTemplate.queryForInt(PayergroupQueryUtil.sCheckCustomerGroupID, new Object[] { Integer.parseInt(customergroupid),
									customercode[i] });
							if (i1 == 1) {
								jdbcTemplate.update(PayergroupQueryUtil.sDeleteCustomerGroupDetail, Integer.parseInt(customergroupid),
										customercode[i]);
							}
						}
					}
				}
*/
				isAdded = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in updateCompanyDetail", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_UPDATE);
		}
		return isAdded;
	}
}
