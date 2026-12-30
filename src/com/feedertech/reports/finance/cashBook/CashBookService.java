package com.feedertech.reports.finance.cashBook;

import java.util.List;

public interface CashBookService {

	public List<CashBook> getCashBookAccountList(CashBook objCashBook);

	public List<CashBook> getCashBookList(CashBook objCashBook) throws Exception;

	public List<CashBook> getAccountList() throws Exception;

	public boolean exportCashBookExcel(String exportFilesPath, CashBook objCashBook);

}