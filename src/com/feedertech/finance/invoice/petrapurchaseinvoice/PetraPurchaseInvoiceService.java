package com.feedertech.finance.invoice.petrapurchaseinvoice;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;


public interface PetraPurchaseInvoiceService {

    List<Map<String,Object>> getList();

	PetraPurchaseInvoiceBean getPetraPurchaseInvoiceForView(String purInvoiceNo);

}
