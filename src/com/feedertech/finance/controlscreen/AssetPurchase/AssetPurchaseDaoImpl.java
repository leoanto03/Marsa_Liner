package com.feedertech.finance.controlscreen.AssetPurchase;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvDueDateBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDetailBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class AssetPurchaseDaoImpl implements AssetPurchaseDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public List<AssetPurchaseBean> getAssetList() {
		List<AssetPurchaseBean> lAssetList = new ArrayList<AssetPurchaseBean>();
		try {
			lAssetList = jdbcTemplate.query(AssetPurchaseQueryUtil.GET_ASSET_LIST,
					new BeanPropertyRowMapper<AssetPurchaseBean>(AssetPurchaseBean.class));

		} catch (DataAccessException e) {
		}
		return lAssetList;
	}

	@Override
	public List<AssetPurchaseBean> getAssetPurchaseList() {
		List<AssetPurchaseBean> lAssetpurchaseList = new ArrayList<AssetPurchaseBean>();
		try {
			lAssetpurchaseList = jdbcTemplate.query(AssetPurchaseQueryUtil.GET_ASSET_PURCHASE_LIST,
					new BeanPropertyRowMapper<AssetPurchaseBean>(AssetPurchaseBean.class));

		} catch (DataAccessException e) {
		}
		return lAssetpurchaseList;
	}

	@Override
	public AssetPurchaseBean getAssetInfo(String sAssetNo) {
		AssetPurchaseBean objAssetPurchaseBean = new AssetPurchaseBean();
		try {
			objAssetPurchaseBean = jdbcTemplate.queryForObject(AssetPurchaseQueryUtil.GET_ASSET_INFO, new Object[] { sAssetNo },
					new BeanPropertyRowMapper<AssetPurchaseBean>(AssetPurchaseBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objAssetPurchaseBean;
	}

	@Override
	public PurchaseInvoiceResultBean saveAssetPurchase(AssetPurchaseBean objAssetPurchaseBean) {
		boolean isSuccess = false;
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		try {
			String sAssetPurchaseNo = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetPurchaseQueryUtil.GENERATE_ASSET_PURCHASE_NO);
			for (Map row : rows) {
				sAssetPurchaseNo = (String) row.get("ASSET_PUR_NO");
			}

			// inserting into
			int iTemp = jdbcTemplate.update(AssetPurchaseQueryUtil.SAVE_ASSET_PURCHASE,
					new Object[] { sAssetPurchaseNo, objAssetPurchaseBean.getAssetNo(), objAssetPurchaseBean.getPuchaseInvoiceDate(),
							objAssetPurchaseBean.getSupplier(), objAssetPurchaseBean.getDueDate(), objAssetPurchaseBean.getCurrency(),
							objAssetPurchaseBean.getExchangeRate(), objAssetPurchaseBean.getDescription(), objAssetPurchaseBean.getTcAmount(),
							objAssetPurchaseBean.getBcAmount(), objAssetPurchaseBean.getPartyInvoiceNo(), objAssetPurchaseBean.getPartyInvoiceDate(),
							objAssetPurchaseBean.getCompany(), objAssetPurchaseBean.getAccountHeadCode() });

			// Update asset master as invoiced
			if (iTemp > 0)
				iTemp = jdbcTemplate.update(AssetPurchaseQueryUtil.UPDATE_ASSET_INVOICE_STATUS, new Object[] { objAssetPurchaseBean.getAssetNo() });

			// create PurchaseInvoice for asset
			if (iTemp > 0) {
				// PurchaseInvoiceDAO objPurchaseInvoiceDAOImpl = new
				// PurchaseInvoiceDAOImpl();
				PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
				objAssetPurchaseBean.setAssetPurchaseNo(sAssetPurchaseNo);
				objPurchaseInvoiceListBean.setPuchaseInvoiceDate(objAssetPurchaseBean.getPuchaseInvoiceDate());
				objPurchaseInvoiceListBean.setPurchaseOrderNo("");
				objPurchaseInvoiceListBean.setSupplier(objAssetPurchaseBean.getSupplier());
				objPurchaseInvoiceListBean.setDueDate(objAssetPurchaseBean.getDueDate());
				objPurchaseInvoiceListBean.setCurrency(objAssetPurchaseBean.getCurrency());
				objPurchaseInvoiceListBean.setExchangeRate(objAssetPurchaseBean.getExchangeRate());
				objPurchaseInvoiceListBean.setPartyInvoiceNo(objAssetPurchaseBean.getPartyInvoiceNo());
				objPurchaseInvoiceListBean.setPartyInvoiceDate(objAssetPurchaseBean.getPartyInvoiceDate());
				objPurchaseInvoiceListBean.setBcAmount(objAssetPurchaseBean.getBcAmount());
				objPurchaseInvoiceListBean.setTcAmount(objAssetPurchaseBean.getTcAmount());
				objPurchaseInvoiceListBean.setCompany(objAssetPurchaseBean.getCompany());
				objPurchaseInvoiceListBean.setDescription(objAssetPurchaseBean.getDescription());

				List<PurchaseInvoiceDetailBean> lDetail = new ArrayList<PurchaseInvoiceDetailBean>();
				PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
				objPurchaseInvoiceDetailBean.setAccountHeadCode(objAssetPurchaseBean.getAccountHeadCode());
				objPurchaseInvoiceDetailBean.setShortDetail(objAssetPurchaseBean.getDescription());
				objPurchaseInvoiceDetailBean.setCurrency(objAssetPurchaseBean.getCurrency());
				objPurchaseInvoiceDetailBean.setExchangeRate(objAssetPurchaseBean.getExchangeRate());
				objPurchaseInvoiceDetailBean.setBcAmount(objAssetPurchaseBean.getBcAmount());
				objPurchaseInvoiceDetailBean.setTcAmount(objAssetPurchaseBean.getTcAmount());
				objPurchaseInvoiceDetailBean.setCompanyCode(objAssetPurchaseBean.getCompany());
				objPurchaseInvoiceDetailBean.setAssetCode(objAssetPurchaseBean.getAssetNo());
				/*
				 * objPurchaseInvoiceDetailBean.setDepartmentCode();
				 * objPurchaseInvoiceDetailBean.setVesselCode(),
				 * objPurchaseInvoiceDetailBean.setVoyageCode(),
				 * objPurchaseInvoiceDetailBean.setSectorCode(),
				 */
				objPurchaseInvoiceDetailBean.setSiNo(1);
				/*
				 * objPurchaseInvoiceDetailBean.setSubAccountCode(),
				 * objPurchaseInvoiceDetailBean.setEmployeeCode(),
				 * objPurchaseInvoiceDetailBean.setPortCode(),
				 * objPurchaseInvoiceDetailBean.setAgentCode(),
				 * objPurchaseInvoiceDetailBean.setCountryCode(),
				 * objPurchaseInvoiceDetailBean.setCustomerCode(),
				 * objPurchaseInvoiceDetailBean.setSupplierCode(),
				 * objPurchaseInvoiceDetailBean.setDesignationCode(),
				 * objPurchaseInvoiceDetailBean.setCompanyCode(),
				 * objPurchaseInvoiceDetailBean.setCostCenter(),
				 * objPurchaseInvoiceDetailBean.setQuantityGO(),
				 * objPurchaseInvoiceDetailBean.setQuantityFO(),
				 * objPurchaseInvoiceDetailBean.setPortSequence()
				 */

				lDetail.add(objPurchaseInvoiceDetailBean);
				List<PurchaseInvDueDateBean> lDueDateList = new ArrayList<PurchaseInvDueDateBean>();
				objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetail);
				objPurchaseInvoiceListBean.setPurInvDueDateDtls(lDueDateList);

				objResultBean = objPurchaseInvoiceDAO.addPurchaseInvoice(objPurchaseInvoiceListBean);
				objResultBean.setSuccess(true);
				objResultBean.setPurchaseInvoiceNo(objResultBean.getPurchaseInvoiceNo());
			}

			if (iTemp > 0) {
				isSuccess = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objAssetPurchaseBean, objAssetPurchaseBean.getAssetPurchaseNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objAssetPurchaseBean, userLog, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objResultBean;

	}

}
