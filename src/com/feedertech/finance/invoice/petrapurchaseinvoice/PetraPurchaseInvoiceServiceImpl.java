package com.feedertech.finance.invoice.petrapurchaseinvoice;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PetraPurchaseInvoiceServiceImpl implements PetraPurchaseInvoiceService{

	
    @Autowired
    private PetraPurchaseInvoiceDao petraPurchaseInvoiceDao;

    @Override
    public List<Map<String, Object>> getList() {

        return petraPurchaseInvoiceDao.getList();
    }

	@Override
	public PetraPurchaseInvoiceBean getPetraPurchaseInvoiceForView(String purInvoiceNo) {
		// TODO Auto-generated method stub
		return petraPurchaseInvoiceDao.getPetraPurchaseInvoiceForView(purInvoiceNo);
	}
}
