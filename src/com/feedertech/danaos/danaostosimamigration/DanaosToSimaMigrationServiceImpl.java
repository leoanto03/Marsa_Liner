package com.feedertech.danaos.danaostosimamigration;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

@Service
public class DanaosToSimaMigrationServiceImpl implements DanaosToSimaMigrationService {

	@Autowired
	DanaosToSimaMigrationDAO objDanaosToSimaMigrationDAO;

	@Override
	public List<DanaosToSimaMigrationBean> getDanaosToSimaMigrationLPOList(int limit, int offset) throws Exception {
		return objDanaosToSimaMigrationDAO.getDanaosToSimaMigrationLPOList(limit, offset);
	}

	@Override
	public List<DanaosToSimaMigrationBean> getDanaosToSimaMigrationInvoiceList(int limit, int offset) throws Exception {
		return objDanaosToSimaMigrationDAO.getDanaosToSimaMigrationInvoiceList(limit, offset);
	}

	@Override
	public DanaosToSimaMigrationResultBean checkSupplierName(DanaosToSimaMigrationBean danaosToSimaMigrationBean) throws Exception {
		return objDanaosToSimaMigrationDAO.checkSupplierName(danaosToSimaMigrationBean);
	}

	@Override
	public List<DanaosToSimaMigrationBean> checkAllSupplierName(List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean) throws Exception {
		return objDanaosToSimaMigrationDAO.checkAllSupplierName(lDanaosToSimaMigrationLPOBean);
	}

	@Override
	public PurchaseInvoiceListBean getPurchaseInvoiceDetail(String sPurchaseInvoiceNo, String companyCode, String userId) {
		return objDanaosToSimaMigrationDAO.getPurchaseInvoiceDetail(sPurchaseInvoiceNo, companyCode, userId);
	}

	@Override
	public String saveLpo(String userId, DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, SQLException {
		return objDanaosToSimaMigrationDAO.saveLpo(userId, danaosToSimaMigrationBeanLPO);
	}

	@Override
	public String saveLpoList(String userId, List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO) throws SQLException {
		return objDanaosToSimaMigrationDAO.saveLpoList(userId, lDanaosToSimaMigrationBeanLPO);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public DanaosToSimaMigrationResultBean savePin(String userId, DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, SQLException {
		return objDanaosToSimaMigrationDAO.savePin(userId, danaosToSimaMigrationBeanLPO);
	}

	@Override
	public String savePinList(String userId, List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO) throws SQLException {
		return objDanaosToSimaMigrationDAO.saveLpoList(userId, lDanaosToSimaMigrationBeanLPO);
	}
}
