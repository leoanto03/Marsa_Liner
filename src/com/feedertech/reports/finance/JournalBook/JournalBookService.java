package com.feedertech.reports.finance.JournalBook;

import java.util.List;




public interface JournalBookService {


	public  List<JournalBook> getJournalBookList(JournalBook objJournalBook) throws Exception;

	void excellexport(JournalBook objWholeData, String filepath, String fileNme);


}