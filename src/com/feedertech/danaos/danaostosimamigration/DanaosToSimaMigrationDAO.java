package com.feedertech.danaos.danaostosimamigration;

import java.sql.SQLException;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

public interface DanaosToSimaMigrationDAO {

	public List<DanaosToSimaMigrationBean> getDanaosToSimaMigrationLPOList(int limit, int offset) throws Exception;

	public List<DanaosToSimaMigrationBean> getDanaosToSimaMigrationInvoiceList(int limit, int offset) throws Exception;

	public DanaosToSimaMigrationResultBean checkSupplierName(DanaosToSimaMigrationBean danaosToSimaMigrationBean) throws Exception;

	public List<DanaosToSimaMigrationBean> checkAllSupplierName(List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean) throws Exception;

	public String saveLpo(String userId, DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, SQLException;

	public PurchaseInvoiceListBean getPurchaseInvoiceDetail(String sPurchaseInvoiceNo, String companyCode, String userId);

	public String saveLpoList(String userId, List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO) throws SQLException;

	public DanaosToSimaMigrationResultBean savePin(String userId, DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, SQLException;

	public String savePinList(String userId, List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO) throws CustomException, SQLException;
}
