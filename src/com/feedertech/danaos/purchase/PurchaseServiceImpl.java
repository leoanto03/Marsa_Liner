package com.feedertech.danaos.purchase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class PurchaseServiceImpl implements PurchaseService {

	@Autowired
	PurchaseDAO objPurchaseInvoiceDAO;

	@Override
	public List<PurchaseBean> getpurchaseList(int limit, int offset) throws Exception {
		return objPurchaseInvoiceDAO.getpurchaseList(limit, offset);

	}

	@Override
	public PurchaseBean viewData(String inCode) throws CustomException {
		return objPurchaseInvoiceDAO.viewData(inCode);
	}

}
