package com.feedertech.finance.transaction.debitnote;

import java.text.ParseException;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.SlotMessageDtlBean;

public interface DebitNoteDAO {

	List<DebitNoteBean> getDebitNoteList(int limit, int offset, String formCode, String userId) throws Exception;

	public List<DebitNoteBean> getAccountHead();

	public List<DebitNoteBean> getInvoiceNoList(String sAcctHeadCode);

	public List getCompanyList();

	public DebitNoteResultBean saveDebitNoteData(DebitNoteBean objDebitNoteBean, String userId) throws ParseException;

	public boolean deleteDebitNote(String debitNoteNo) throws Exception;

	DebitNoteBean getDebitNoteForEdit(String debitCode);

	boolean updateDebitAcct(DebitNoteBean objDebitNoteBean, String userId);

	DebitNoteBean getDebitNoteForView(String debitNoteNo);
	
	DebitNoteBean getDebitNoteForView2(String debitNoteNo);

	DebitNoteBean getVesselVoyageWithInvoice(String invoiceNo);

	public String checkMalaysiaPort(String creditCode);

	String checkPayerForIndiaBankDetails(String debitNoteNo);
	
	public List<SlotMessageDtlBean> slotmessagedtlList(String invoiceNo) throws CustomException;
	
	public List<SlotMessageDtlBean> slotmessagedtlListNew(String invoiceNo) throws CustomException;

	public List<DebitNoteBean> searchDebitNoteDtl(DebitNoteBean invoiceBean, String userId);

	public DebitNoteBean getVesselVoyageWithInvoiceNew(String invoiceNo);

	DebitNoteBean getDebitNoteForViewNew(String debitNoteNo);

}
