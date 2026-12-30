package com.feedertech.controlscreen.payersuppliermapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;

@Transactional
@Service
public class PayerSupplierMappingServiceImpl implements PayerSupplierMappingService {

	@Autowired
	PayerSupplierMappingDAO payerSupplierMappingDAO;
	
	@Override
	public List<SelectivityBean> getSupplierList() {
		return payerSupplierMappingDAO.getSupplierList();
	}

	@Override
	public List<SelectivityBean> getPayerList() {
		return payerSupplierMappingDAO.getPayerList();
	}

	@Override
	public boolean savePayerSupplierMapping(PayerSupplierMappingBean objPayerSupplierMappingBean, String userId,
			String companyCode) {
		return payerSupplierMappingDAO.savePayerSupplierMapping(objPayerSupplierMappingBean,userId,companyCode);
	}

	@Override
	public List<PayerSupplierMappingBean> getPayerSuppMapList(String formCode, String userId) {
		return payerSupplierMappingDAO.getPayerSuppMapList(formCode,userId);
	}

	@Override
	public boolean deletePayerSupplierMapping(String voucherNo) {
		// TODO Auto-generated method stub
		return payerSupplierMappingDAO.deletePayerSupplierMapping(voucherNo);
	}

	@Override
	public PayerSupplierMappingResultBean editPayerSupplierMapping(String sNo) {
		// TODO Auto-generated method stub
		return payerSupplierMappingDAO.editPayerSupplierMapping(sNo);
	}

	@Override
	public boolean updatePayerSupplierMapping(PayerSupplierMappingBean objPayerSupplierMappingBean, String userId, String companyCode) {
		// TODO Auto-generated method stub
		return payerSupplierMappingDAO.updatePayerSupplierMapping(objPayerSupplierMappingBean,userId,companyCode);
	}

	
}
