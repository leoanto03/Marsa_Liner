package com.feedertech.danaos.danaospurchaseinvoice;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DanaosPurchaseInvoiceDAO {

	List<DanaosPurchaseInvoiceBean> getDanaosPurchaseInvoiceList(int limit, int offset) throws CustomException;

	DanaosPurchaseInvoiceBean getDanaosPurchaseInvoiceList(String invoiceNO);

}
