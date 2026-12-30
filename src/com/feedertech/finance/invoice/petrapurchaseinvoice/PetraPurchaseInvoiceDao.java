package com.feedertech.finance.invoice.petrapurchaseinvoice;

import java.util.List;
import java.util.Map;

public interface PetraPurchaseInvoiceDao {

    List<Map<String,Object>> getList();

	PetraPurchaseInvoiceBean getPetraPurchaseInvoiceForView(String purInvoiceNo);

}
