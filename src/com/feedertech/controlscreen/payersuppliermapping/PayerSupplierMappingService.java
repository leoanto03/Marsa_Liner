package com.feedertech.controlscreen.payersuppliermapping;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface PayerSupplierMappingService {

	List<SelectivityBean> getSupplierList();

	List<SelectivityBean> getPayerList();

	boolean savePayerSupplierMapping(PayerSupplierMappingBean objPayerSupplierMappingBean, String userId, String companyCode);

	List<PayerSupplierMappingBean> getPayerSuppMapList(String formCode, String userId);

	public boolean deletePayerSupplierMapping(String voucherNo);

	PayerSupplierMappingResultBean editPayerSupplierMapping(String sNo);

	boolean updatePayerSupplierMapping(PayerSupplierMappingBean objPayerSupplierMappingBean, String userId, String companyCode);


}
