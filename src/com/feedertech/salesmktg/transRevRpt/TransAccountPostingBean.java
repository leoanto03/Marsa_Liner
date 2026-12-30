package com.feedertech.salesmktg.transRevRpt;

import java.util.List;

public class TransAccountPostingBean {

	private String journal_no;
	private String journal_account_head;
	private String journal_currency;
	private String journal_account_head_name;
	private String journal_exchange_rate;
	private String journal_debit;
	private String journal_credit;
	private String journal_voyage;
	private String journal_vessel;
	private String journal_sector;
	private String sub_group_code;
	private String journal_debitusd;
	private String journal_creditusd;
	private String sl_no;
	private String sub_group_acct_name;
	private  String journal_narration;
	private List subdata;
	private  String  balance;
	public Double getTcredit() {
		return tcredit;
	}

	public void setTcredit(Double tcredit) {
		this.tcredit = tcredit;
	}

	public Double getTdebit() {
		return tdebit;
	}

	public void setTdebit(Double tdebit) {
		this.tdebit = tdebit;
	}

	public Double getTbalance() {
		return tbalance;
	}

	public void setTbalance(Double tbalance) {
		this.tbalance = tbalance;
	}

	private  Double  tcredit;
	private  Double  tdebit;
	private  Double  tbalance;

	public String getJournal_no() {
		return journal_no;
	}

	public void setJournal_no(String journal_no) {
		this.journal_no = journal_no;
	}

	public String getJournal_account_head() {
		return journal_account_head;
	}

	public void setJournal_account_head(String journal_account_head) {
		this.journal_account_head = journal_account_head;
	}

	public String getJournal_currency() {
		return journal_currency;
	}

	public void setJournal_currency(String journal_currency) {
		this.journal_currency = journal_currency;
	}

	public String getJournal_exchange_rate() {
		return journal_exchange_rate;
	}

	public void setJournal_exchange_rate(String journal_exchange_rate) {
		this.journal_exchange_rate = journal_exchange_rate;
	}

	public String getJournal_debit() {
		return journal_debit;
	}

	public void setJournal_debit(String journal_debit) {
		this.journal_debit = journal_debit;
	}

	public String getJournal_credit() {
		return journal_credit;
	}

	public void setJournal_credit(String journal_credit) {
		this.journal_credit = journal_credit;
	}

	public String getJournal_voyage() {
		return journal_voyage;
	}

	public void setJournal_voyage(String journal_voyage) {
		this.journal_voyage = journal_voyage;
	}

	public String getJournal_vessel() {
		return journal_vessel;
	}

	public void setJournal_vessel(String journal_vessel) {
		this.journal_vessel = journal_vessel;
	}

	public String getJournal_sector() {
		return journal_sector;
	}

	public void setJournal_sector(String journal_sector) {
		this.journal_sector = journal_sector;
	}

	public String getSub_group_code() {
		return sub_group_code;
	}

	public void setSub_group_code(String sub_group_code) {
		this.sub_group_code = sub_group_code;
	}

	public String getJournal_debitusd() {
		return journal_debitusd;
	}

	public void setJournal_debitusd(String journal_debitusd) {
		this.journal_debitusd = journal_debitusd;
	}

	public String getJournal_creditusd() {
		return journal_creditusd;
	}

	public void setJournal_creditusd(String journal_creditusd) {
		this.journal_creditusd = journal_creditusd;
	}

	public String getSl_no() {
		return sl_no;
	}

	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}

	/**
	 * @return the journal_account_head_name
	 */
	public String getJournal_account_head_name() {
		return journal_account_head_name;
	}

	/**
	 * @return the sub_group_acct_name
	 */
	public String getSub_group_acct_name() {
		return sub_group_acct_name;
	}

	/**
	 * @param journal_account_head_name the journal_account_head_name to set
	 */
	public void setJournal_account_head_name(String journal_account_head_name) {
		this.journal_account_head_name = journal_account_head_name;
	}

	/**
	 * @param sub_group_acct_name the sub_group_acct_name to set
	 */
	public void setSub_group_acct_name(String sub_group_acct_name) {
		this.sub_group_acct_name = sub_group_acct_name;
	}

	/**
	 * @return the journal_narration
	 */
	public String getJournal_narration() {
		return journal_narration;
	}

	/**
	 * @param journal_narration the journal_narration to set
	 */
	public void setJournal_narration(String journal_narration) {
		this.journal_narration = journal_narration;
	}

	public List getSubdata() {
		return subdata;
	}

	public void setSubdata(List subdata) {
		this.subdata = subdata;
	}

	public String getBalance() {
		return balance;
	}

	public void setBalance(String balance) {
		this.balance = balance;
	}

}
