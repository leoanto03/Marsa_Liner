package com.feedertech.reports.finance.BankBook;

import java.util.List;

public interface BankBookDao {

	public List<BankBook> getBankBookList(BankBook objBankBook) throws Exception;

	public List<BankBook> getBankBookAccountList(BankBook objBankBook);

	public List<BankBook> getAccountList() throws Exception;

	public List<BankBook> getConsolidatedBankLedgerList(BankBook objBankBook);

}
