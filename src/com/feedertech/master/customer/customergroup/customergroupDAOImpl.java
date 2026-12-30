package com.feedertech.master.customer.customergroup;

import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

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
import com.feedertech.finance.controlscreen.Asset.AssetMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@SuppressWarnings("deprecation")
@Repository
public class customergroupDAOImpl implements customergroupDAO {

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
	public boolean addCustomerGroup(customergroupResultBean objcustomergroupResultBean, String userId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		String customerCode = null;
		Integer customergroupid1;
		try {

			String customergroupid = objcustomergroupResultBean.getCustomerBean().getCustomergroupid();
			String customergroupname = objcustomergroupResultBean.getCustomerBean().getCustomergroupname().toUpperCase();
			customergroupBean bean = new customergroupBean();
			bean.setCustomergroupname(customergroupname);
			bean.setCustomergroupid(customergroupid);
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			SimpleJdbcInsert jtemplate1 = new SimpleJdbcInsert(dataSource);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			parameters.put("CUSTOMER_GROUP_ID", customergroupid);
			parameters.put("CUSTOMER_GROUP_NAME", customergroupname);

			int i1 = jdbcTemplate.queryForInt(customergroupQueryUtil.sCheccustomergroupname, new Object[] { customergroupname });
			System.out.println("i***************************************************" + i1);
			if (i1 == 0) {
				customergroupid1 = jdbcTemplate.queryForInt(customergroupQueryUtil.sAddCustomerGroup, customergroupname);

				if (customergroupid1 != null) {
					/*
					 * String[] customercode =
					 * objcustomergroupResultBean.getSelected(); for (int i = 0;
					 * i < customercode.length; i++) {
					 * parameters.put("customergroupid", customergroupid1);
					 * parameters.put("customercode", customercode[i]); String
					 * Id = String.valueOf(customergroupid1); String companyCode
					 * = customercode[i];
					 * 
					 * 
					 * bean.setCustomercode(companyCode);
					 * namedjdbcTemplate.update(customergroupQueryUtil.
					 * sAddCustomerGroupDetail, parameters); UserLog userLog =
					 * userlogDao.userLogForInsert(bean, Id,
					 * userDetails.getUserId());
					 * auditLogDao.auditLogForInsert(bean, userLog, null); // }
					 * }
					 */
					for (int i = 0; i < objcustomergroupResultBean.getLcustomergroupBean().size(); i++) {
						parameters.put("customergroupid", customergroupid1);
						parameters.put("customercode", objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
						String Id = String.valueOf(customergroupid1);
						String companyCode = objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode();

						bean.setCustomercode(companyCode);
						namedjdbcTemplate.update(customergroupQueryUtil.sAddCustomerGroupDetail, parameters);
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
	
	
	
	@Override
	public boolean addSector(customergroupResultBean objcustomergroupResultBean, String userId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		String customerCode = null;
		Integer customergroupid1;
		try {

			String customergroupid = objcustomergroupResultBean.getCustomerBean().getCustomergroupid();
			String customergroupname = objcustomergroupResultBean.getCustomerBean().getCustomergroupname().toUpperCase();
			customergroupBean bean = new customergroupBean();
			bean.setCustomergroupname(customergroupname);
			bean.setCustomergroupid(customergroupid);
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			SimpleJdbcInsert jtemplate1 = new SimpleJdbcInsert(dataSource);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			parameters.put("sector_group_id", customergroupid);
			parameters.put("sector_group_name", customergroupname);

			int i1 = jdbcTemplate.queryForInt(customergroupQueryUtil.sChecsectorgroupname, new Object[] { customergroupname});
			System.out.println("i***************************************************" + i1);
			if (i1 == 0) {
				customergroupid1 = jdbcTemplate.queryForInt(customergroupQueryUtil.sAddSectorGroup, customergroupname,userId);

				if (customergroupid1 != null) {
					/*
					 * String[] customercode =
					 * objcustomergroupResultBean.getSelected(); for (int i = 0;
					 * i < customercode.length; i++) {
					 * parameters.put("customergroupid", customergroupid1);
					 * parameters.put("customercode", customercode[i]); String
					 * Id = String.valueOf(customergroupid1); String companyCode
					 * = customercode[i];
					 * 
					 * 
					 * bean.setCustomercode(companyCode);
					 * namedjdbcTemplate.update(customergroupQueryUtil.
					 * sAddCustomerGroupDetail, parameters); UserLog userLog =
					 * userlogDao.userLogForInsert(bean, Id,
					 * userDetails.getUserId());
					 * auditLogDao.auditLogForInsert(bean, userLog, null); // }
					 * }
					 */
					for (int i = 0; i < objcustomergroupResultBean.getLcustomergroupBean().size(); i++) {
						parameters.put("sector_group_id", customergroupid1);
						parameters.put("sector_group_name", objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
						String Id = String.valueOf(customergroupid1);
						String companyCode = objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode();

						bean.setCustomercode(companyCode);
						namedjdbcTemplate.update(customergroupQueryUtil.sAddSectorGroupDetail, parameters);
						UserLog userLog = userlogDao.userLogForInsert(bean, Id, userDetails.getUserId());
						auditLogDao.auditLogForInsert(bean, userLog, null);
						 }
					}
				isAdded = true;
				}else{
					isAdded = false;
				}
				

			//}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCompanyDetails", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	// Populate checkbox list
	@Override
	public List<customergroupBean> getCustomerDetailsList() {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewCustomerDetails);
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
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
	
	@Override
	public List<customergroupBean> getSectorDetailsList() {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewSectorDetails);
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
				objcustomergroupBean.setCustomercode((String) row.get("sector_code"));
				objcustomergroupBean.setCustomername((String) row.get("sector_code"));
				lcustomergroupBean.add(objcustomergroupBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			// throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return lcustomergroupBean;
	}
	
	@Override
	public List<customergroupBean> getSectorListedit() {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewSectorListedit);
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
				objcustomergroupBean.setCustomercode((String) row.get("sector_code"));
				objcustomergroupBean.setCustomername((String) row.get("sector_code"));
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
	public List<customergroupBean> getCustomerList() {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewCustomerList);
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
				Integer Customergroupcode = (Integer) row.get("CUSTOMER_GROUP_ID");
				objcustomergroupBean.setCustomergroupcode(Customergroupcode.toString());
				objcustomergroupBean.setCustomergroupname((String) row.get("CUSTOMER_GROUP_NAME"));
				lcustomergroupBean.add(objcustomergroupBean);
			}

			
			try {
				customergroupBean beanLog = new customergroupBean();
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
	
	@Override
	public List<customergroupBean> grouplist() {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewGroupList);
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
				Integer Customergroupcode = (Integer) row.get("CUSTOMER_GROUP_ID");
				objcustomergroupBean.setId((String) row.get("id"));
				objcustomergroupBean.setText((String) row.get("text"));
				lcustomergroupBean.add(objcustomergroupBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			// throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return lcustomergroupBean;
	}
	
	
	@Override
	public List<customergroupBean> getSectorList() {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewSectorList);
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
				Integer Customergroupcode = (Integer) row.get("CUSTOMER_GROUP_ID");
				objcustomergroupBean.setCustomergroupcode(Customergroupcode.toString());
				objcustomergroupBean.setCustomergroupname((String) row.get("CUSTOMER_GROUP_NAME"));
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
	public List<customergroupBean> getCustomerListView(String customergroupcode) {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewCustomerDetailsView, new Object[] { Integer.parseInt(customergroupcode) });
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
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
	
	@Override
	public List<customergroupBean> getsectorListView(String customergroupcode) {
		List<customergroupBean> lcustomergroupBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(customergroupQueryUtil.sViewSectorDetailsView, new Object[] { Integer.parseInt(customergroupcode) });
			for (Map row : rows) {
				customergroupBean objcustomergroupBean = new customergroupBean();
				objcustomergroupBean.setCustomercode((String) row.get("customercode"));
				objcustomergroupBean.setCustomername((String) row.get("customercode"));
				lcustomergroupBean.add(objcustomergroupBean);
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
			customergroupResultBean bean = editCustomerGroup(customergroupcode);
			List<customergroupBean> oldBean = bean.getLcustomergroupBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String groupname = jdbcTemplate.queryForObject(customergroupQueryUtil.SELECT_GROUP_NAME, new Object[] { Integer.parseInt(customergroupcode) },String.class);
			jdbcTemplate.update(customergroupQueryUtil.DELETE_CUSTOMER_GROUP_DETAIL, Integer.parseInt(customergroupcode));
			val = jdbcTemplate.update(customergroupQueryUtil.DELETE_CUSTOMER_GROUP, Integer.parseInt(customergroupcode));
			if (val > 0){
				isDeleted = true;
				for(customergroupBean list : oldBean){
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
	
	
	@Override
	public boolean deleteSectorGroup(String customergroupcode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isDeleted = false;
		try {
			customergroupResultBean bean = editsectorGroup(customergroupcode);
			List<customergroupBean> oldBean = bean.getLcustomergroupBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String groupname = jdbcTemplate.queryForObject(customergroupQueryUtil.SELECT_SECTOR_NAME, new Object[] { Integer.parseInt(customergroupcode) },String.class);
			jdbcTemplate.update(customergroupQueryUtil.sector_group_detail_master, Integer.parseInt(customergroupcode));
			val = jdbcTemplate.update(customergroupQueryUtil.sector_group_master, Integer.parseInt(customergroupcode));
			if (val > 0){
				isDeleted = true;
				for(customergroupBean list : oldBean){
					list.setCustomergroupname(groupname);
					UserLog userLog = userlogDao.userLogForDelete(list, customergroupcode.toString(), userDetails.getUserId());
					auditLogDao.auditLogForDelete(list, userLog, null);
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return isDeleted;
	}

	// Asset Edit
	@Override
	public customergroupResultBean editCustomerGroup(String customergroupcode) throws CustomException {
		customergroupBean objcustomergroupBean = new customergroupBean();
		customergroupResultBean resultBean = new customergroupResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { customergroupcode };
			Map row = jdbcTemplate.queryForMap(customergroupQueryUtil.sEditCustomerGroup, params, types);
			Integer bdcustomergroupid = (Integer) row.get("customergroupid");
			String customergroupid = bdcustomergroupid.toString();
			objcustomergroupBean.setCustomergroupid(bdcustomergroupid.toString());
			objcustomergroupBean.setCustomergroupname((String) row.get("customergroupname"));
			objcustomergroupBean.setCountryName((String) row.get("countryName"));
			List<customergroupBean> customerList = new ArrayList<>();
			customerList = jdbcTemplate.query(customergroupQueryUtil.sEditCustomerGroupDetail, new BeanPropertyRowMapper<>(customergroupBean.class),
					Integer.parseInt(customergroupid));
			objcustomergroupBean.setIsEdit(true);
			resultBean.setCustomerBean(objcustomergroupBean);
			resultBean.setLcustomergroupBean(customerList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in editCompanyDetails", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_EDIT);
		}
		return resultBean;
	}
	
	
	@Override
	public customergroupResultBean editsectorGroup(String customergroupcode) throws CustomException {
		customergroupBean objcustomergroupBean = new customergroupBean();
		customergroupResultBean resultBean = new customergroupResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { customergroupcode };
			Map row = jdbcTemplate.queryForMap(customergroupQueryUtil.sEditSectorGroup, params, types);
			Integer bdcustomergroupid = (Integer) row.get("customergroupid");
			String customergroupid = bdcustomergroupid.toString();
			objcustomergroupBean.setCustomergroupid(customergroupid.toString());
			objcustomergroupBean.setCustomergroupname((String) row.get("customergroupname"));
			objcustomergroupBean.setCountryName((String) row.get("countryName"));
			List<customergroupBean> customerList = new ArrayList<>();
			List<customergroupBean> customerList1 = new ArrayList<>();
			customerList = jdbcTemplate.query(customergroupQueryUtil.sEditsectorGroupDetail, new BeanPropertyRowMapper<>(customergroupBean.class),
					Integer.parseInt(customergroupid));
			
			customerList1 = jdbcTemplate.query(customergroupQueryUtil.sEditsectorGroupDetail1, new BeanPropertyRowMapper<>(customergroupBean.class));
			
			objcustomergroupBean.setIsEdit(true);
			resultBean.setCustomerBean(objcustomergroupBean);
			resultBean.setLcustomergroupBean(customerList);
			resultBean.setLcustomergroupBean1(customerList1);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in editCompanyDetails", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_EDIT);
		}
		return resultBean;
	}

	// Asset Update


	@Override
	public boolean updateCustomerGroup(customergroupResultBean objcustomergroupResultBean, String userId) throws CustomException {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int val = 1;
		try {
			customergroupBean objcustomergroupBean = objcustomergroupResultBean.getCustomerBean();
			String customergroupid = objcustomergroupBean.getCustomergroupid();
			String Customergroupname = objcustomergroupBean.getCustomergroupname().toUpperCase();
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			
	
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			parameters.put("customergroupid", Integer.parseInt(customergroupid));
			parameters.put("customergroupname", Customergroupname);
			parameters.put("userid", userId);
			int k = jdbcTemplate.queryForInt(customergroupQueryUtil.sCheccustomergroupnameUpdate, new Object[] { Customergroupname, Integer.parseInt(customergroupid) });
			System.out.println("k***************************************************" + k);
			String customergroupname = "";
			if (k == 0) {
				customergroupBean oldHeader = new customergroupBean();

				customergroupname = jdbcTemplate.queryForObject(customergroupQueryUtil.SELECT_GROUP_NAME, new Object[] { Integer.parseInt(customergroupid) }, String.class);
				oldHeader.setCustomergroupname(customergroupname);
				oldHeader.setCustomercode("");
				namedjdbcTemplate.update(customergroupQueryUtil.sUpdateCustomerGroup, parameters);
				UserLog userLog = userlogDao.userLogForUpdate(oldHeader, objcustomergroupBean, customergroupid, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldHeader, objcustomergroupBean, userLog, null);

				int i1 = jdbcTemplate.queryForInt(customergroupQueryUtil.sCheckCustomerGroupID1, new Object[] { Integer.parseInt(customergroupid) });
				if (i1 > 0) {
					jdbcTemplate.update(customergroupQueryUtil.sDeleteCustomerGroupDetail1, Integer.parseInt(customergroupid));
				}

				for (int i = 0; i < objcustomergroupResultBean.getLcustomergroupBean().size(); i++) {
					customergroupBean bean = new customergroupBean();
					parameters.put("customergroupid", Integer.parseInt(customergroupid));
					parameters.put("customercode", objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
					bean.setCustomercode(objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
					bean.setCustomergroupname(objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomername().toUpperCase());

					namedjdbcTemplate.update(customergroupQueryUtil.sAddCustomerGroupDetail, parameters);
					UserLog userLog1 = userlogDao.userLogForInsert(bean, customergroupid, userDetails.getUserId());
					auditLogDao.auditLogForInsert(bean, userLog, null);
				}

				/*
				 * if (objcustomergroupResultBean.getSelected() != null) {
				 * customergroupBean bean = new customergroupBean(); for (int j
				 * = 0; j < objcustomergroupResultBean.getSelected().length;
				 * j++) { String[] customercode =
				 * objcustomergroupResultBean.getSelected(); for (int i = 0; i <
				 * customercode.length; i++) { parameters = new HashMap();
				 * parameters.put("customergroupid",
				 * Integer.parseInt(customergroupid));
				 * parameters.put("customercode", customercode[i]);
				 * bean.setCustomercode(customercode[i]);
				 * bean.setCustomergroupname(objcustomergroupBean.
				 * getCustomergroupname().toUpperCase()); int i1 =
				 * jdbcTemplate.queryForInt(customergroupQueryUtil.
				 * sCheckCustomerGroupID, new Object[] {
				 * Integer.parseInt(customergroupid), customercode[i] }); if (i1
				 * == 0) { namedjdbcTemplate.update(customergroupQueryUtil.
				 * sAddCustomerGroupDetail, parameters); UserLog userLog1 =
				 * userlogDao.userLogForInsert(bean, customergroupid,
				 * userDetails.getUserId()); auditLogDao.auditLogForInsert(bean,
				 * userLog1, null); UserLog userLog =
				 * userlogDao.userLogForUpdate(oldbean, objRequestBean,
				 * requestno, userDetails.getUserId());
				 * auditLogDao.auditLogForUpdate(oldbean, objRequestBean,
				 * userLog, null); }
				 * 
				 * } } }
				 * 
				 * if (objcustomergroupResultBean.getUnselected() != null) { for
				 * (int j = 0; j <
				 * objcustomergroupResultBean.getUnselected().length; j++) {
				 * String[] customercode =
				 * objcustomergroupResultBean.getUnselected(); for (int i = 0; i
				 * < customercode.length; i++) { parameters = new HashMap();
				 * parameters.put("customergroupid", customergroupid);
				 * parameters.put("customercode", customercode[i]); int i1 =
				 * jdbcTemplate.queryForInt(customergroupQueryUtil.
				 * sCheckCustomerGroupID, new Object[] {
				 * Integer.parseInt(customergroupid), customercode[i] }); if (i1
				 * == 1) { jdbcTemplate.update(customergroupQueryUtil.
				 * sDeleteCustomerGroupDetail,
				 * Integer.parseInt(customergroupid), customercode[i]); } } } }
				 */

				isAdded = true;
			}

		} catch (DataAccessException e) {
			// LOGGER.error("Error in updateCompanyDetail", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_UPDATE);
		}
		return isAdded;
	}
	
	
	@Override
	public boolean updatesectorGroup(customergroupResultBean objcustomergroupResultBean, String userId) throws CustomException {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int val = 1;
		try {
			customergroupBean objcustomergroupBean = objcustomergroupResultBean.getCustomerBean();
			String customergroupid = objcustomergroupBean.getCustomergroupid();
			String Customergroupname = objcustomergroupBean.getCustomergroupname().toUpperCase();
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			
	
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			parameters.put("customergroupid", Integer.parseInt(customergroupid));
			parameters.put("customergroupname", Customergroupname);
			parameters.put("userid", userId);
			int k = jdbcTemplate.queryForInt(customergroupQueryUtil.sChecsectorgroupnameUpdate, new Object[] { Customergroupname, Integer.parseInt(customergroupid) });
			System.out.println("k***************************************************" + k);
			String customergroupname = "";
			//if (k == 0) {
				customergroupBean oldHeader = new customergroupBean();

				customergroupname = jdbcTemplate.queryForObject(customergroupQueryUtil.SELECT_sector_NAME, new Object[] { Integer.parseInt(customergroupid) }, String.class);
				oldHeader.setCustomergroupname(customergroupname);
				oldHeader.setCustomercode("");
				namedjdbcTemplate.update(customergroupQueryUtil.sUpdatesectorGroup, parameters);
				UserLog userLog = userlogDao.userLogForUpdate(oldHeader, objcustomergroupBean, customergroupid, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldHeader, objcustomergroupBean, userLog, null);

				int i1 = jdbcTemplate.queryForInt(customergroupQueryUtil.sChecksectorGroupID1, new Object[] { Integer.parseInt(customergroupid) });
				if (i1 > 0) {
					jdbcTemplate.update(customergroupQueryUtil.sector_group_detail_master, Integer.parseInt(customergroupid));
				}

				for (int i = 0; i < objcustomergroupResultBean.getLcustomergroupBean().size(); i++) {
					customergroupBean bean = new customergroupBean();
					parameters.put("customergroupid", Integer.parseInt(customergroupid));
					parameters.put("customercode", objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
					bean.setCustomercode(objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomercode());
					bean.setCustomergroupname(objcustomergroupResultBean.getLcustomergroupBean().get(i).getCustomername().toUpperCase());

					namedjdbcTemplate.update(customergroupQueryUtil.sAddSectorGroupDetail, parameters);
					UserLog userLog1 = userlogDao.userLogForInsert(bean, customergroupid, userDetails.getUserId());
					auditLogDao.auditLogForInsert(bean, userLog, null);
				//}

				/*
				 * if (objcustomergroupResultBean.getSelected() != null) {
				 * customergroupBean bean = new customergroupBean(); for (int j
				 * = 0; j < objcustomergroupResultBean.getSelected().length;
				 * j++) { String[] customercode =
				 * objcustomergroupResultBean.getSelected(); for (int i = 0; i <
				 * customercode.length; i++) { parameters = new HashMap();
				 * parameters.put("customergroupid",
				 * Integer.parseInt(customergroupid));
				 * parameters.put("customercode", customercode[i]);
				 * bean.setCustomercode(customercode[i]);
				 * bean.setCustomergroupname(objcustomergroupBean.
				 * getCustomergroupname().toUpperCase()); int i1 =
				 * jdbcTemplate.queryForInt(customergroupQueryUtil.
				 * sCheckCustomerGroupID, new Object[] {
				 * Integer.parseInt(customergroupid), customercode[i] }); if (i1
				 * == 0) { namedjdbcTemplate.update(customergroupQueryUtil.
				 * sAddCustomerGroupDetail, parameters); UserLog userLog1 =
				 * userlogDao.userLogForInsert(bean, customergroupid,
				 * userDetails.getUserId()); auditLogDao.auditLogForInsert(bean,
				 * userLog1, null); UserLog userLog =
				 * userlogDao.userLogForUpdate(oldbean, objRequestBean,
				 * requestno, userDetails.getUserId());
				 * auditLogDao.auditLogForUpdate(oldbean, objRequestBean,
				 * userLog, null); }
				 * 
				 * } } }
				 * 
				 * if (objcustomergroupResultBean.getUnselected() != null) { for
				 * (int j = 0; j <
				 * objcustomergroupResultBean.getUnselected().length; j++) {
				 * String[] customercode =
				 * objcustomergroupResultBean.getUnselected(); for (int i = 0; i
				 * < customercode.length; i++) { parameters = new HashMap();
				 * parameters.put("customergroupid", customergroupid);
				 * parameters.put("customercode", customercode[i]); int i1 =
				 * jdbcTemplate.queryForInt(customergroupQueryUtil.
				 * sCheckCustomerGroupID, new Object[] {
				 * Integer.parseInt(customergroupid), customercode[i] }); if (i1
				 * == 1) { jdbcTemplate.update(customergroupQueryUtil.
				 * sDeleteCustomerGroupDetail,
				 * Integer.parseInt(customergroupid), customercode[i]); } } } }
				 */

				isAdded = true;
			}

		} catch (DataAccessException e) {
			// LOGGER.error("Error in updateCompanyDetail", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_UPDATE);
		}
		return isAdded;
	}
}
