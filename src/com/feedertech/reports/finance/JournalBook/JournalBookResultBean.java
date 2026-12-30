package com.feedertech.reports.finance.JournalBook;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class JournalBookResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<JournalBook> journalList;

	public List<JournalBook> getJournalList() {
		return journalList;
	}

	public void setJournalList(List<JournalBook> journalList) {
		this.journalList = journalList;
	}





}