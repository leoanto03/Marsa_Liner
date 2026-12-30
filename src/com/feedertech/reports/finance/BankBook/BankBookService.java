package com.feedertech.reports.finance.BankBook;

import java.util.List;

public interface BankBookService {

	public List<BankBook> getBankBookAccountList(BankBook getBankBookList);

	public List<BankBook> getBankBookList(BankBook getBankBookList) throws Exception;

	public List<BankBook> getAccountList() throws Exception;

	public boolean exportBankBookExcel(String sFilePath, BankBook objBankBook);

}