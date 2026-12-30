package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

/**
 * Response for both Petra Sync endpoints. {@code list} is the screen's rows; after a sync it
 * holds one row per voucher that was attempted, with its new status and message.
 */
@SuppressWarnings("serial")
public class PetraSyncResultBean extends BasicResultBean {

	private List<PetraSyncBean> list;
	private int syncedCount;
	private int failedCount;
	/** Attachments uploaded to Petra / that failed, across the vouchers in this call. */
	private int filesSentCount;
	private int filesFailedCount;

	public int getFilesSentCount() { return filesSentCount; }
	public void setFilesSentCount(int filesSentCount) { this.filesSentCount = filesSentCount; }
	public int getFilesFailedCount() { return filesFailedCount; }
	public void setFilesFailedCount(int filesFailedCount) { this.filesFailedCount = filesFailedCount; }
	public List<PetraSyncBean> getList() { return list; }
	public void setList(List<PetraSyncBean> list) { this.list = list; }
	public int getSyncedCount() { return syncedCount; }
	public void setSyncedCount(int syncedCount) { this.syncedCount = syncedCount; }
	public int getFailedCount() { return failedCount; }
	public void setFailedCount(int failedCount) { this.failedCount = failedCount; }
}
