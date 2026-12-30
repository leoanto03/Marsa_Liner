package com.feedertech.reports.finance.cashBook;

import java.util.List;

public interface CashBookDao {

	public List<CashBook> getCashBookList(CashBook objCashBook) throws Exception;

	public List<CashBook> getCashBookAccountList(CashBook objCashBook);

	public List<CashBook> getAccountList() throws Exception;

	public List<CashBook> getConsolidatedCashLedgerList(CashBook objCashBook);

}