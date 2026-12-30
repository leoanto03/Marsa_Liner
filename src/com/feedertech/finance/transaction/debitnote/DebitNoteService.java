package com.feedertech.finance.transaction.debitnote;

import java.text.ParseException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.master.user.UserDetail;

public interface DebitNoteService {

	List<DebitNoteBean> getDebitNoteList(int limit, int offset, String formCode, String userId) throws Exception;

	public List<DebitNoteBean> getAccountHead();

	public List<DebitNoteBean> getInvoiceNoList(String sVoyageCode);

	public List getCompanyList();

	public DebitNoteResultBean  saveDebitNoteData(DebitNoteBean objDebitNoteBean, String userId) throws ParseException;

	public boolean deleteDebitNote(String debitNoteNo) throws Exception;

	DebitNoteBean getDebitNoteForEdit(String debitCode);

	boolean updateDebitAcct(DebitNoteBean objDebitNoteBean, String userId);

	DebitNoteBean getDebitNoteForView(String debitNoteNo);

	DebitNoteBean getVesselVoyageWithInvoice(String invoiceNo);

	DebitNoteResultBean sendMailForDebitNote(String debitNoteNo,String sInvoiceNo ,UserDetail userDetails, HttpServletRequest request, HttpServletResponse response);

	public List<SlotMessageDtlBean> slotmessageList(String invoiceNo) throws Exception;
	
	public List<SlotMessageDtlBean> slotmessageListNew(String invoiceNo) throws Exception;

	public List<DebitNoteBean> searchDebitNoteDtl(DebitNoteBean invoiceBean, String userId);

	public DebitNoteBean getVesselVoyageWithInvoiceNew(String invoiceNo);

	DebitNoteResultBean sendMailForDebitNoteGroupInvoice(String debitNoteNo, String invoiceNo, UserDetail userDetails,HttpServletRequest request, HttpServletResponse response);

}
