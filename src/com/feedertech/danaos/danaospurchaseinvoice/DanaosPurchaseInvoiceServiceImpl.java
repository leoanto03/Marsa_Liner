package com.feedertech.danaos.danaospurchaseinvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class DanaosPurchaseInvoiceServiceImpl implements DanaosPurchaseInvoiceService {

	@Autowired
	private DanaosPurchaseInvoiceDAO danaosPurchaseInvoiceDAO;

	@Override
	public List<DanaosPurchaseInvoiceBean> getDanaosPurchaseInvoiceList(int limit, int offset) throws CustomException {
		return danaosPurchaseInvoiceDAO.getDanaosPurchaseInvoiceList(limit, offset);
	}

	@Override
	public DanaosPurchaseInvoiceBean getDanaosPurchaseInvoiceList(String invoiceNO) {
		return danaosPurchaseInvoiceDAO.getDanaosPurchaseInvoiceList(invoiceNO);
	}
}
