package com.feedertech.controlscreen.payersuppliermapping;

import java.sql.Types;
import java.util.ArrayList;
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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class PayerSupplierMappingDAOImpl implements PayerSupplierMappingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PayerSupplierMappingDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<SelectivityBean> getSupplierList() {
		List<SelectivityBean> lSupplierList = new ArrayList<>();

		try {
			lSupplierList = jdbcTemplate.query(PayerSupplierMappingQueryUtil.GET_SUPPLIER_LIST, 
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Supplier List", e);
		}
		return lSupplierList;
	}

	@Override
	public List<SelectivityBean> getPayerList() {
		List<SelectivityBean> lPayerList = new ArrayList<>();

		try {
			lPayerList = jdbcTemplate.query(PayerSupplierMappingQueryUtil.GET_PAYER_LIST, 
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Payer List", e);
		}
		return lPayerList;
	}

	@Override
	public boolean savePayerSupplierMapping(PayerSupplierMappingBean objPayerSupplierMappingBean, String userId,
			String companyCode) {
		boolean isSuccess = false;
		try {
			Integer iSave =jdbcTemplate.update(PayerSupplierMappingQueryUtil.SAVE_PAYER_SUPPLIER_MAP, new Object[] { objPayerSupplierMappingBean.getPayerAcctCode(),objPayerSupplierMappingBean.getSupplierAcctCode() });

			if(iSave>0)
				isSuccess=true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(objPayerSupplierMappingBean,iSave.toString(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objPayerSupplierMappingBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Payer Supplier Mapping Records!", e);
		} 
		return isSuccess;
	}

	@Override
	public List<PayerSupplierMappingBean> getPayerSuppMapList(String formCode, String userId) {
		List<PayerSupplierMappingBean> lPayerSuppMapList = new ArrayList<>();

		try {
			lPayerSuppMapList = jdbcTemplate.query(PayerSupplierMappingQueryUtil.GET_PAYER_SUPP_MAP_LIST, 
						new BeanPropertyRowMapper<>(PayerSupplierMappingBean.class));
			auditLogDao.auditLogForInsertList(new Object(), "F0397", "", "LIST");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Payer Supp Map List", e);
		}
		return lPayerSuppMapList;
	}

	@Override
	public boolean deletePayerSupplierMapping(String voucherNo) {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		try {
			int val = jdbcTemplate.update(PayerSupplierMappingQueryUtil.delete_payer_supplier,new Object[] {Integer.parseInt(voucherNo)});
			if(val == 1) {
				isDeleted = true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isDeleted;
	}

	@Override
	public PayerSupplierMappingResultBean editPayerSupplierMapping(String sNo) {
		// TODO Auto-generated method stub
		PayerSupplierMappingResultBean rBean = new PayerSupplierMappingResultBean();
		try {
			PayerSupplierMappingBean bean = new PayerSupplierMappingBean();
			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] { sNo };
			Map row = jdbcTemplate.queryForMap(PayerSupplierMappingQueryUtil.edit_payer_supplier, params, types);
			
			bean.setPayerAcctCode((String) row.get("payerAcctCode"));
			bean.setSupplierAcctCode((String) row.get("supplierAcctCode"));
			
			rBean.setPayerSupplierMappingBean(bean);
			rBean.setSuccess(true);
			
		}catch(Exception e) {
			rBean.setSuccess(false);
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public boolean updatePayerSupplierMapping(PayerSupplierMappingBean objPayerSupplierMappingBean, String userId, String companyCode) {
		// TODO Auto-generated method stub
		boolean isUpdated = false;
		try {
			Integer update =jdbcTemplate.update(PayerSupplierMappingQueryUtil.UPDATE_PAYER_SUPPLIER_MAP, new Object[] { objPayerSupplierMappingBean.getPayerAcctCode(),objPayerSupplierMappingBean.getSupplierAcctCode(),objPayerSupplierMappingBean.getsNo()});

			if(update>0)
				isUpdated=true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(objPayerSupplierMappingBean,update.toString(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objPayerSupplierMappingBean, userLog, null);

		} catch (Exception e) {
			e.printStackTrace();
		} 
		return isUpdated;
	}

	
	
	
}
