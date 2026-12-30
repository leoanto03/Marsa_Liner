package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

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
public class manageSurveyorDAOImpl implements manageSurveyorDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(manageSurveyorDAOImpl.class);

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
		List<SelectivityBean> lPortNameList = new ArrayList<>();
		try {

			lPortNameList = jdbcTemplate.query(manageSurveyorQueryUtil.GET_PORTNAME_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lPortNameList;
	}

	@Override
	public List<SelectivityBean> getSurveyorName() {
		List<SelectivityBean> lSurveyNameList = new ArrayList<>();
		try {

			lSurveyNameList = jdbcTemplate.query(manageSurveyorQueryUtil.GET_SURVEYNAME_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lSurveyNameList;
	}

	@Override
	public List<manageSurveyorBean> getManageSurveyorList(int limit, int offset) throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<manageSurveyorBean> lmanageSurveyorBean = jdbcTemplate.query(manageSurveyorQueryUtil.sGetManageSurveyorList,
					new BeanPropertyRowMapper<>(manageSurveyorBean.class));
			try {
				manageSurveyorBean beanLog = new manageSurveyorBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return lmanageSurveyorBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean deleteSurveyorDetail(int manageId) throws CustomException {
		int val = 0;
		boolean isDeleted = false;
		manageSurveyorBean objmanageSurveyorBean ;
		objmanageSurveyorBean = editSurveyorDetails(manageId);
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String imanageId = String.valueOf(manageId);

			val = jdbcTemplate.update(manageSurveyorQueryUtil.sDeleteSurveyorPOLMapping, manageId);
			val = jdbcTemplate.update(manageSurveyorQueryUtil.sDeleteSurveyorDetail, manageId);
			if (val > 0)
				isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objmanageSurveyorBean, imanageId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(objmanageSurveyorBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in delete Surveyor Detail", e);
		}
		return isDeleted;
	}

	// Edit
	@Override
	public manageSurveyorBean editSurveyorDetails(int manageId) throws CustomException {
		manageSurveyorBean objmanageSurveyorBean = new manageSurveyorBean();
		ArrayList lPortList = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objmanageSurveyorBean = jdbcTemplate.queryForObject(manageSurveyorQueryUtil.sEditSurveyorDetails, new Object[] { manageId },
					new BeanPropertyRowMapper<>(manageSurveyorBean.class));

			lPortList = (ArrayList) jdbcTemplate.query(manageSurveyorQueryUtil.GET_SURVEYOR_POL_MAPPING, new Object[] { manageId },
					new BeanPropertyRowMapper<>(manageSurveyorBean.class));
			objmanageSurveyorBean.setPorts(lPortList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit Company Details", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_FETCH);
		}
		return objmanageSurveyorBean;
	}

	// Update
	@Override
	public boolean updateSurveyorDetail(manageSurveyorBean objmanageSurveyorBean) throws CustomException {
		boolean isAdded = false;
		int i = 1;
		ArrayList<String> ports = new ArrayList<>();
		try {
			int value;
			int id = objmanageSurveyorBean.getManageId();
			int manageId = Integer.parseInt(String.valueOf(id));

			String imanageId = String.valueOf(manageId);
			manageSurveyorBean objmanageSurveyorBeanOld = editSurveyorDetails(manageId);

			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER };
			Object[] params = new Object[] { objmanageSurveyorBean.getName(), objmanageSurveyorBean.getEmailId(), objmanageSurveyorBean.getAddress(),
					objmanageSurveyorBean.getPortCode(), objmanageSurveyorBean.getContactperson(), objmanageSurveyorBean.getManageId() };

			value = jdbcTemplate.update(manageSurveyorQueryUtil.sUpdateSurveyorDetail, params, types);
			if (objmanageSurveyorBean.getPortCode() != null && !objmanageSurveyorBean.getPortCode().isEmpty()) {
				if (objmanageSurveyorBean.getPortCode().indexOf(",") != -1) {
					String portStr[] = objmanageSurveyorBean.getPortCode().split(",");
					for (String port : portStr) {
						ports.add(port);
					}
				} else {
					ports.add(objmanageSurveyorBean.getPortCode());
				}
				jdbcTemplate.update(manageSurveyorQueryUtil.sDeleteSurveyorPOLMapping, objmanageSurveyorBean.getManageId());
				saveManageSurveyorPolMapping(objmanageSurveyorBean, ports);
			}

			if (value != 0) {
				isAdded = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objmanageSurveyorBeanOld, objmanageSurveyorBean,imanageId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objmanageSurveyorBeanOld, objmanageSurveyorBean, userLog, null);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in updateSurveyorDetail", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	@Override
	public boolean insertManageSurveyor(manageSurveyorBean objmanageSurveyorBean) throws CustomException {
		boolean isSuccess = false;
		int iManageId =0;
		try {
			// save manage_surveyor header table
			//iManageId = saveManageSurveyorAndReturnManageId(manageSurveyorQueryUtil.SAVE_MANAGE_SURVEYOR, objmanageSurveyorBean);
			List<Map<String, Object>> rows= jdbcTemplate.queryForList(manageSurveyorQueryUtil.SAVE_MANAGE_SURVEYOR,
					new Object[] { objmanageSurveyorBean.getName(), objmanageSurveyorBean.getEmailId(),objmanageSurveyorBean.getAddress(),
							objmanageSurveyorBean.getPortCode(),objmanageSurveyorBean.getContactperson()});
			for (Map<String, Object> values : rows) {
				iManageId = Integer.parseInt(values.get("manage_id").toString());
			}
			System.out.println("iManageId:::::::::::::::::returning:::::::" + iManageId);
			if (iManageId > 0) {
				String imanageId = String.valueOf(iManageId);
				objmanageSurveyorBean.setManageId(iManageId);
				ArrayList portList = objmanageSurveyorBean.getPorts();
				saveManageSurveyorPolMapping(objmanageSurveyorBean, portList);
				isSuccess = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objmanageSurveyorBean, imanageId, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objmanageSurveyorBean, userLog, null);

			}

		} catch (Exception ae) {
			//LOGGER.error("Error in Insert Manage Surveyor", ae);
		}
		return isSuccess;
	}

	public int saveManageSurveyorAndReturnManageId(final String query, final manageSurveyorBean objmanageSurveyorBean) {

		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {
			@Override
			public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
				PreparedStatement ps = connection.prepareStatement(query, new String[] { "MANAGE_ID" });
				ps.setString(1, objmanageSurveyorBean.getName());
				ps.setString(2, objmanageSurveyorBean.getEmailId());
				ps.setString(3, objmanageSurveyorBean.getAddress());
				ps.setString(4, objmanageSurveyorBean.getPortCode());
				ps.setString(5, objmanageSurveyorBean.getContactperson());

				return ps;
			}
		}, keyHolder);

		return keyHolder.getKey().intValue();
	}

	private boolean saveManageSurveyorPolMapping(manageSurveyorBean objmanageSurveyorBean, ArrayList portList) {
		boolean isSuccess = false;
		try {
			for (int i = 0; i < portList.size(); i++) {
				String portCode = (String) portList.get(i);

				int iPolSave = jdbcTemplate.update(manageSurveyorQueryUtil.SAVE_MANAGE_SURVEYOR_POL_MAPPING,
						new Object[] { objmanageSurveyorBean.getManageId(), portCode });

				if (iPolSave > 0)
					isSuccess = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the  JV Agreement Share Records!", e);
		}
		return isSuccess;
	}

	@Override
	public List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		try {
			List<PurchaseInvoiceListBean> supplierList = jdbcTemplate.query(manageSurveyorQueryUtil.sGetSupplierList,
					new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			return supplierList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier List", e);
			throw new CustomException("Error in Get Supplie List");
		}

	}

	@Override
	public manageSurveyorBean getSurveyorDetails(String surveyorCode) throws CustomException {
		manageSurveyorBean objmanageSurveyorBean = new manageSurveyorBean();
		try {
			objmanageSurveyorBean = jdbcTemplate.queryForObject(manageSurveyorQueryUtil.GET_SURVEYOR_DETAILS, new Object[] { surveyorCode },
					new BeanPropertyRowMapper<>(manageSurveyorBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier List", e);
			throw new CustomException("Error in Get Supplie List");
		}
		return objmanageSurveyorBean;
	}
}
