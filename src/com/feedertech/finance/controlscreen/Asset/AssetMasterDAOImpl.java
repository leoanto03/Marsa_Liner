package com.feedertech.finance.controlscreen.Asset;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
import com.feedertech.finance.invoice.InvoiceDAOImplementation;
import com.feedertech.master.user.UserDetail;

@Repository
public class AssetMasterDAOImpl implements AssetMasterDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceDAOImplementation.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<AssetMasterBean> getAssetCategory() {
		List<AssetMasterBean> lAssetCategoryList = new ArrayList<AssetMasterBean>();
		try {
			lAssetCategoryList = jdbcTemplate.query(AssetMasterQueryUtil.GET_ASSET_CATEGORY_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));

		} catch (DataAccessException e) {
		}
		return lAssetCategoryList;
	}

	@Override
	public String getAssetNo() {
		String sAssetNo = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetMasterQueryUtil.GENERATE_ASSET_NO);
			for (Map row : rows) {
				sAssetNo = (String) row.get("ASSET_NO");
			}

		} catch (DataAccessException e) {
		}
		return sAssetNo;
	}

	@Override
	public boolean saveAsset(AssetMasterBean objAssetMasterBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			int iTemp = jdbcTemplate.update(
					AssetMasterQueryUtil.SAVE_ASSET,
					new Object[] { objAssetMasterBean.getAssetNo(), objAssetMasterBean.getAssetName(), objAssetMasterBean.getCategoryNo(),
							objAssetMasterBean.getNoOfSimilarAsset(), objAssetMasterBean.getCompanyId(), objAssetMasterBean.getAccountHeadCode(),
							objAssetMasterBean.getDescription(), objAssetMasterBean.getQuantity(), objAssetMasterBean.getCapitalisationDate(),
							objAssetMasterBean.getSupplierCode(), objAssetMasterBean.getPurchaseType(), objAssetMasterBean.getPartyInvoiceNo(),
							objAssetMasterBean.getPartyInvoiceDate(), objAssetMasterBean.getCurrencyCode(), objAssetMasterBean.getExchangeRate(),
							objAssetMasterBean.getTotalBCAmount(), objAssetMasterBean.getTotalTCAmount(), objAssetMasterBean.getAssetUsefulPeriod(),
							objAssetMasterBean.getDepStartDate(), objAssetMasterBean.getDepEndDate() });
			if (iTemp > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(objAssetMasterBean, objAssetMasterBean.getAssetNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objAssetMasterBean, userLog, null);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;

	}

	@Override
	public boolean UpdateAsset(AssetMasterBean objAssetMasterBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			int iTemp = jdbcTemplate.update(AssetMasterQueryUtil.UPDATE_ASSET, new Object[] { objAssetMasterBean.getCategoryNo(), objAssetMasterBean.getNoOfSimilarAsset(),
					objAssetMasterBean.getCompanyId(), objAssetMasterBean.getAccountHeadCode(), objAssetMasterBean.getDescription(), objAssetMasterBean.getQuantity(),
					objAssetMasterBean.getCapitalisationDate(), objAssetMasterBean.getSupplierCode(), objAssetMasterBean.getPurchaseType(), objAssetMasterBean.getPartyInvoiceNo(),
					objAssetMasterBean.getPartyInvoiceDate(), objAssetMasterBean.getCurrencyCode(), objAssetMasterBean.getExchangeRate(), objAssetMasterBean.getTotalBCAmount(),
					objAssetMasterBean.getTotalTCAmount(), objAssetMasterBean.getAssetUsefulPeriod(), objAssetMasterBean.getDepStartDate(), objAssetMasterBean.getDepEndDate(),
					objAssetMasterBean.getAssetNo() });
			if (iTemp > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(objAssetMasterBean, objAssetMasterBean.getAssetNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objAssetMasterBean, userLog, null);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;

	}

	@Override
	public AssetMasterBean editAsset(String assetno) {
		AssetMasterBean assetMasterBean = new AssetMasterBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			assetMasterBean = jdbcTemplate.queryForObject(AssetMasterQueryUtil.edit_ASSET, new Object[] { assetno }, new BeanPropertyRowMapper<AssetMasterBean>(
					AssetMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return assetMasterBean;

	}

	@Override
	public List<AssetMasterBean> getAssetMasterList() {
		List<AssetMasterBean> lAssetCategoryList = new ArrayList<AssetMasterBean>();
		try {
			lAssetCategoryList = jdbcTemplate.query(AssetMasterQueryUtil.GET_ASSET_MASTER_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));

		} catch (DataAccessException e) {
		}finally {
			try {
				AssetMasterBean beanLog = new AssetMasterBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return lAssetCategoryList;
	}

	@Override
	public List<AssetMasterBean> getAssetNoList() {
		List<AssetMasterBean> assetNoList = new ArrayList<AssetMasterBean>();
		try {
			assetNoList = jdbcTemplate.query(AssetMasterQueryUtil.GET_ASSETNO_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return assetNoList;
	}

	@Override
	public List<AssetMasterBean> getAssetNameList() {
		List<AssetMasterBean> assetNameList = new ArrayList<AssetMasterBean>();
		try {
			assetNameList = jdbcTemplate.query(AssetMasterQueryUtil.GET_ASSETNAME_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return assetNameList;
	}

	@Override
	public List<AssetMasterBean> getSupplierList() {
		List<AssetMasterBean> supplierList = new ArrayList<AssetMasterBean>();
		try {
			supplierList = jdbcTemplate.query(AssetMasterQueryUtil.GET_SUPPLIER_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return supplierList;
	}

	@Override
	public List<AssetMasterBean> getPurchaseFromList() {
		List<AssetMasterBean> purchaseFromList = new ArrayList<AssetMasterBean>();
		try {
			purchaseFromList = jdbcTemplate.query(AssetMasterQueryUtil.GET_PURCHASE_FROM_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return purchaseFromList;
	}

	@Override
	public List<AssetMasterBean> getPurchaseToList() {
		List<AssetMasterBean> purchaseToList = new ArrayList<AssetMasterBean>();
		try {
			purchaseToList = jdbcTemplate.query(AssetMasterQueryUtil.GET_PURCHASE_TO_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return purchaseToList;
	}

	@Override
	public List<AssetMasterBean> getCompanyList() {
		List<AssetMasterBean> companyList = new ArrayList<AssetMasterBean>();
		try {
			companyList = jdbcTemplate.query(AssetMasterQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return companyList;
	}

	@Override
	public List<AssetMasterBean> searchAssetDtl(AssetMasterBean assetMasterBean) throws Exception {
		List<AssetMasterBean> invoiceDtlList = new ArrayList<AssetMasterBean>();
		try {
			String sql = AssetMasterQueryUtil.SEARCH_ASSET_DTL_OPTION;// SEARCH_INVOICE_DTL
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String userCmp = userDetails.getCompanyCode();
			if (assetMasterBean.getAssetNo() != null && !assetMasterBean.getAssetNo().isEmpty()) {
				sql += "  '%" + assetMasterBean.getAssetNo().toUpperCase().trim() + "%'";
			}
			else{
				sql += "''";

			}
			if (assetMasterBean.getAssetName() != null && !assetMasterBean.getAssetName().isEmpty()) {
				sql += ",'%" + assetMasterBean.getAssetName().toUpperCase().trim() + "%'";
			}
			else{
				sql += ",''";

			}
			if (assetMasterBean.getSupplierCode() != null && !assetMasterBean.getSupplierCode().isEmpty()) {
				sql += ",'" + assetMasterBean.getSupplierCode().trim() + "'";
			}
			else{
				sql += ",''";

			}
			
			
			if (assetMasterBean.getPurchaseFrom() != null && !assetMasterBean.getPurchaseFrom().isEmpty()) {

			
				sql += ",'" + assetMasterBean.getPurchaseFrom().trim() + "'";
			}
			else{
				sql += ",''";
			}
			if (assetMasterBean.getPurchaseTo() != null && !assetMasterBean.getPurchaseTo().isEmpty()) {
				sql += ",'" + assetMasterBean.getPurchaseTo().trim() + "'";
			
			}
			else{
				sql += ",''";
			}
			
			if (assetMasterBean.getCompanyCode() != null && !assetMasterBean.getCompanyCode().isEmpty()) {
				sql += ",'" + assetMasterBean.getCompanyCode().trim() + "'";
			}
			else{
				sql += ",''";
			}
			sql += ")";
			
			if ((assetMasterBean.getAssetNo() == null && assetMasterBean.getAssetNo().isEmpty())
					&& (assetMasterBean.getAssetName() != null && assetMasterBean.getAssetName().isEmpty())
					&& (assetMasterBean.getSupplierCode() == null && assetMasterBean.getSupplierCode().isEmpty())
					&& (assetMasterBean.getCompanyCode() == null && assetMasterBean.getCompanyCode().isEmpty())
					&& (assetMasterBean.getPurchaseFrom() == null && assetMasterBean.getPurchaseFrom().isEmpty() && (assetMasterBean.getPurchaseTo() == null && assetMasterBean
							.getPurchaseTo().isEmpty()))){
				
				 sql = AssetMasterQueryUtil.SEARCH_ASSET_DTL;// SEARCH_INVOICE_DTL

			}
				
			System.out.println("Invoice Search = " + sql);
			invoiceDtlList = jdbcTemplate.query(sql, new Object[] {}, new BeanPropertyRowMapper<AssetMasterBean>(AssetMasterBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}

}
