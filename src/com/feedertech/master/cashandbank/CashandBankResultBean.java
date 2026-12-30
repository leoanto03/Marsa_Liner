package com.feedertech.master.cashandbank;

import java.io.Serializable;
import java.util.ArrayList;

import com.feedertech.common.util.BasicResultBean;

/**
 * 
 * @author paragon
 *
 */
public class CashandBankResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String id;
	private String text;

	private String bankCode;
	private String bankName;
	private String branchName;
	private String address;
	private String accountNumber;
	private String chequeNumber;
	private String accountheadCode;
	private String accountHeadName;
	/**
	 * List
	 */
	private ArrayList listcashAndBankBean;

	/**
	 * @return the listcashAndBankBean
	 */
	public ArrayList getListcashAndBankBean() {
		return listcashAndBankBean;
	}

	/**
	 * @param listcashAndBankBean
	 *            the listcashAndBankBean to set
	 */
	public void setListcashAndBankBean(ArrayList listcashAndBankBean) {
		this.listcashAndBankBean = listcashAndBankBean;
	}

	/**
	 * @return the bankCode
	 */
	public String getBankCode() {
		return bankCode;
	}

	/**
	 * @param bankCode
	 *            the bankCode to set
	 */
	public void setBankCode(String bankCode) {
		this.bankCode = bankCode;
	}

	/**
	 * @return the bankName
	 */
	public String getBankName() {
		return bankName;
	}

	/**
	 * @param bankName
	 *            the bankName to set
	 */
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	/**
	 * @return the branchName
	 */
	public String getBranchName() {
		return branchName;
	}

	/**
	 * @param branchName
	 *            the branchName to set
	 */
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	/**
	 * @return the address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @param address
	 *            the address to set
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return the accountNumber
	 */
	public String getAccountNumber() {
		return accountNumber;
	}

	/**
	 * @param accountNumber
	 *            the accountNumber to set
	 */
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	/**
	 * @return the chequeNumber
	 */
	public String getChequeNumber() {
		return chequeNumber;
	}

	/**
	 * @param chequeNumber
	 *            the chequeNumber to set
	 */
	public void setChequeNumber(String chequeNumber) {
		this.chequeNumber = chequeNumber;
	}

	/**
	 * @return the accountheadCode
	 */
	public String getAccountheadCode() {
		return accountheadCode;
	}

	/**
	 * @param accountheadCode
	 *            the accountheadCode to set
	 */
	public void setAccountheadCode(String accountheadCode) {
		this.accountheadCode = accountheadCode;
	}

	/**
	 * @return the accountHeadName
	 */
	public String getAccountHeadName() {
		return accountHeadName;
	}

	/**
	 * @param accountHeadName
	 *            the accountHeadName to set
	 */
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(String text) {
		this.text = text;
	}

}
