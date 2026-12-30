package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class bunkerManageVendorDAOImpl implements bunkerManageVendorDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<SelectivityBean> getPortNameList() {
		// TODO Auto-generated method stub
		List<SelectivityBean> lPortNameList = new ArrayList<>();
		try {

			lPortNameList = jdbcTemplate.query(bunkerManageVendorQueryUtil.GET_PORTNAME_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lPortNameList;
	}
	

	@Override
	public List<SelectivityBean> getSurveyorName() {
		// TODO Auto-generated method stub
		List<SelectivityBean> lSurveyNameList = new ArrayList<>();
		try {

			lSurveyNameList = jdbcTemplate.query(bunkerManageVendorQueryUtil.GET_SURVEYNAME_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lSurveyNameList;
	}
	

	@Override
	public List<bunkerManageVendorBean> getManageVendorList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		List<bunkerManageVendorBean> lbunkerManageVendorBean = new ArrayList<bunkerManageVendorBean>(); 
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lbunkerManageVendorBean = jdbcTemplate.query(bunkerManageVendorQueryUtil.sGetManageVendorList,
					new BeanPropertyRowMapper<>(bunkerManageVendorBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3700","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lbunkerManageVendorBean;
	}

	@Override
	public boolean deleteVendorDetail(int bmId) throws CustomException {
		// TODO Auto-generated method stub
		int val = 0;
		boolean isDeleted = false;
		bunkerManageVendorBean objmanageVendorBean ;
		objmanageVendorBean = editVendorDetails(bmId);
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String ibmId = String.valueOf(bmId);

			val = jdbcTemplate.update(bunkerManageVendorQueryUtil.sDeleteVendorPOLMapping, bmId);
			val = jdbcTemplate.update(bunkerManageVendorQueryUtil.sDeleteSurveyorDetail, bmId);
			if (val > 0)
				isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objmanageVendorBean, ibmId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objmanageVendorBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in delete Surveyor Detail", e);
		}
		return isDeleted;
	}

	@Override
	public bunkerManageVendorBean editVendorDetails(int bmId) throws CustomException {
		// TODO Auto-generated method stub
		bunkerManageVendorBean objmanageVendorBean = new bunkerManageVendorBean();
		ArrayList lPortList = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objmanageVendorBean = jdbcTemplate.queryForObject(bunkerManageVendorQueryUtil.sEditSurveyorDetails, new Object[] { bmId },
					new BeanPropertyRowMapper<>(bunkerManageVendorBean.class));

			lPortList = (ArrayList) jdbcTemplate.query(bunkerManageVendorQueryUtil.GET_SURVEYOR_POL_MAPPING, new Object[] { bmId },
					new BeanPropertyRowMapper<>(bunkerManageVendorBean.class));
			objmanageVendorBean.setPorts(lPortList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Company Details", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_FETCH);
		}
		return objmanageVendorBean;
	}

	@Override
	public boolean updateVendorDetail(bunkerManageVendorBean objmanageVendorBean) throws CustomException {
		// TODO Auto-generated method stub
		boolean isAdded = false;
		int i = 1;
		ArrayList<String> ports = new ArrayList<>();
		try {
			int value;
			int id = objmanageVendorBean.getBmId();
			int bmId = Integer.parseInt(String.valueOf(id));

			String ibmId = String.valueOf(bmId);
			bunkerManageVendorBean objmanageVendorBeanOld = editVendorDetails(bmId);

			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER };
			Object[] params = new Object[] { objmanageVendorBean.getName(), objmanageVendorBean.getEmailId(), objmanageVendorBean.getAddress(),
					objmanageVendorBean.getPortCode(), objmanageVendorBean.getContactperson(), objmanageVendorBean.getBmId() };

			value = jdbcTemplate.update(bunkerManageVendorQueryUtil.sUpdateSurveyorDetail, params, types);
			if (objmanageVendorBean.getPortCode() != null && !objmanageVendorBean.getPortCode().isEmpty() && objmanageVendorBean.getPortCode() == "") {
				if (objmanageVendorBean.getPortCode().indexOf(",") != -1) {
					String portStr[] = objmanageVendorBean.getPortCode().split(",");
					for (String port : portStr) {
						ports.add(port);
					}
				} else {
					ports.add(objmanageVendorBean.getPortCode());
				}
				jdbcTemplate.update(bunkerManageVendorQueryUtil.sDeleteVendorPOLMapping, objmanageVendorBean.getBmId());
				saveManageVendorPolMapping(objmanageVendorBean, ports);
			}

			if (value != 0) {
				isAdded = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objmanageVendorBeanOld, objmanageVendorBean,ibmId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objmanageVendorBeanOld, objmanageVendorBean, userLog, null);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in updateSurveyorDetail", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}
	
	public int saveManageVendorAndReturnBmId(final String query, final bunkerManageVendorBean objmanageVendorBean) {

		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {
			@Override
			public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
				PreparedStatement ps = connection.prepareStatement(query, new String[] { "BM_ID" });
				ps.setString(1, objmanageVendorBean.getName());
				ps.setString(2, objmanageVendorBean.getEmailId());
				ps.setString(3, objmanageVendorBean.getAddress());
				ps.setString(4, objmanageVendorBean.getPortCode());
				ps.setString(5, objmanageVendorBean.getContactperson());

				return ps;
			}
		}, keyHolder);

		return keyHolder.getKey().intValue();
	}

	private boolean saveManageVendorPolMapping(bunkerManageVendorBean objmanageVendorBean, ArrayList portList) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		try {
			for (int i = 0; i < portList.size(); i++) {
				String portCode = (String) portList.get(i);

				int iPolSave = jdbcTemplate.update(bunkerManageVendorQueryUtil.SAVE_MANAGE_SURVEYOR_POL_MAPPING,
						new Object[] { objmanageVendorBean.getBmId(), portCode });

				if (iPolSave > 0)
					isSuccess = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the  JV Agreement Share Records!", e);
		}
		return isSuccess;
	}


	@Override
	public boolean insertManageVendor(bunkerManageVendorBean objmanageVendorBean) throws CustomException {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		int ibmId =0;
		try {
			// save manage_surveyor header table
			//iManageId = saveManageSurveyorAndReturnManageId(manageSurveyorQueryUtil.SAVE_MANAGE_SURVEYOR, objmanageSurveyorBean);
			List<Map<String, Object>> rows= jdbcTemplate.queryForList(bunkerManageVendorQueryUtil.SAVE_MANAGE_SURVEYOR,
					new Object[] { objmanageVendorBean.getName(), objmanageVendorBean.getEmailId(),objmanageVendorBean.getAddress(),
							objmanageVendorBean.getPortCode(),objmanageVendorBean.getContactperson()});
			for (Map<String, Object> values : rows) {
				ibmId = Integer.parseInt(values.get("bm_id").toString());
			}
			System.out.println("ibmId:::::::::::::::::returning:::::::" + ibmId);
			if (ibmId > 0) {
				String iBmId = String.valueOf(ibmId);
				objmanageVendorBean.setBmId(ibmId);
				ArrayList portList = objmanageVendorBean.getPorts();
				saveManageVendorPolMapping(objmanageVendorBean, portList);
				isSuccess = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objmanageVendorBean, iBmId, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objmanageVendorBean, userLog, null);

			}

		} catch (Exception ae) {
			//LOGGER.error("Error in Insert Manage Surveyor", ae);
		}
		return isSuccess;
	}

	@Override
	public List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		// TODO Auto-generated method stub
		try {
			List<PurchaseInvoiceListBean> supplierList = jdbcTemplate.query(bunkerManageVendorQueryUtil.sGetSupplierList,
					new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			return supplierList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier List", e);
			throw new CustomException("Error in Get Supplie List");
		}
	}

	@Override
	public bunkerManageVendorBean getSurveyorDetails(String surveyorCode) throws CustomException {
		// TODO Auto-generated method stub
		bunkerManageVendorBean objmanageVendorBean = new bunkerManageVendorBean();
		try {
			objmanageVendorBean = jdbcTemplate.queryForObject(bunkerManageVendorQueryUtil.GET_SURVEYOR_DETAILS, new Object[] { surveyorCode },
					new BeanPropertyRowMapper<>(bunkerManageVendorBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier List", e);
			throw new CustomException("Error in Get Supplie List");
		}
		return objmanageVendorBean;
	}

}
