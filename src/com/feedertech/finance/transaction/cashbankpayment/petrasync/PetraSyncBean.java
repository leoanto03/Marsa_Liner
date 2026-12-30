package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * One row of the Petra Sync list: a posted, non-reversed Neptune Cash/Bank Payment voucher and
 * where it stands with Petra. Backed by vw_cbp_petra_sync_list (dbscripts/2026_11_19_cbp_petra_sync.sql);
 * BeanPropertyRowMapper maps the snake_case view columns onto these properties.
 */
@SuppressWarnings("serial")
public class PetraSyncBean implements Serializable {

	private String voucherNo;
	private String voucherDt;
	private String paymentTypeCode;
	private String paymentType;
	private String bankAcct;
	private String accountName;
	private String narration;
	private BigDecimal tcAmount;
	private BigDecimal bcAmount;
	private String createdBy;
	private int fileCount;
	/** Files already sent to the Petra voucher this voucher is currently synced as. */
	private int fileSentCount;
	/** Latest failure reason for a file of that Petra voucher; blank when none. */
	private String fileMessage;
	private String petraVoucherNo;
	/** Not Synced | Synced | Changed | Failed */
	private String syncStatus;
	private String message;
	private String lastSyncDt;
	private String lastSyncBy;

	public String getVoucherNo() { return voucherNo; }
	public void setVoucherNo(String voucherNo) { this.voucherNo = voucherNo; }
	public String getVoucherDt() { return voucherDt; }
	public void setVoucherDt(String voucherDt) { this.voucherDt = voucherDt; }
	public String getPaymentTypeCode() { return paymentTypeCode; }
	public void setPaymentTypeCode(String paymentTypeCode) { this.paymentTypeCode = paymentTypeCode; }
	public String getPaymentType() { return paymentType; }
	public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
	public String getBankAcct() { return bankAcct; }
	public void setBankAcct(String bankAcct) { this.bankAcct = bankAcct; }
	public String getAccountName() { return accountName; }
	public void setAccountName(String accountName) { this.accountName = accountName; }
	public String getNarration() { return narration; }
	public void setNarration(String narration) { this.narration = narration; }
	public BigDecimal getTcAmount() { return tcAmount; }
	public void setTcAmount(BigDecimal tcAmount) { this.tcAmount = tcAmount; }
	public BigDecimal getBcAmount() { return bcAmount; }
	public void setBcAmount(BigDecimal bcAmount) { this.bcAmount = bcAmount; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
	public int getFileCount() { return fileCount; }
	public void setFileCount(int fileCount) { this.fileCount = fileCount; }
	public int getFileSentCount() { return fileSentCount; }
	public void setFileSentCount(int fileSentCount) { this.fileSentCount = fileSentCount; }
	public String getFileMessage() { return fileMessage; }
	public void setFileMessage(String fileMessage) { this.fileMessage = fileMessage; }
	public String getPetraVoucherNo() { return petraVoucherNo; }
	public void setPetraVoucherNo(String petraVoucherNo) { this.petraVoucherNo = petraVoucherNo; }
	public String getSyncStatus() { return syncStatus; }
	public void setSyncStatus(String syncStatus) { this.syncStatus = syncStatus; }
	public String getMessage() { return message; }
	public void setMessage(String message) { this.message = message; }
	public String getLastSyncDt() { return lastSyncDt; }
	public void setLastSyncDt(String lastSyncDt) { this.lastSyncDt = lastSyncDt; }
	public String getLastSyncBy() { return lastSyncBy; }
	public void setLastSyncBy(String lastSyncBy) { this.lastSyncBy = lastSyncBy; }
}
