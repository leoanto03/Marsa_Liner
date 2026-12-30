package com.feedertech.salesmktg.debitQuotation;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.invoice.InvoiceResultBean;

public interface DebitQuotationService {

	public List<DebitQuotationBean> getPayer();

	public List<DebitQuotationBean> getPort();

	public List<DebitQuotationBean> getQuotationList(int limit, int offset) throws Exception;

	public List getServicePort(String service);

	public List<DebitQuotationBean> getPayer(String mlocode);
	public List<DebitQuotationBean> getPayer(DebitQuotationBean bean);

	public List getPayerFromPort(DebitQuotationBean bean);

	public List<DebitQuotationBean> searchQuoation(DebitQuotationBean transQuotBean);

	public List<DebitQuotationBean> getQuotation(String quotation);

	public List getSurcharge();

	public List getContainer();

	public List<DebitQuotationBean> saveQuotationHeader(DebitQuotationBean lTransQuotBean) throws Exception;

	public List<DebitQuotationBean> updateQuotationHeader(DebitQuotationBean lTransQuotBean) throws Exception;

	public List<DebitQuotationBean> getQuotationSummary(String quotation);

	public List<DebitQuotationBean> editQuotationSummary(String quotation);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation,String qppid);

	public List<DebitQuotationBean> getMloMaster();

	public List<DebitQuotationBean> getMloMasterAll();
	
	public List getDropDownValue();

	public String uploadFile(MultipartFile file);

	public List<DebitQuotationBean> getPayementCenter();

	public List getPerviousQuotation(DebitQuotationBean bean);

	public boolean sendMail(String quotationNo, String Path);

	public String bulkUploadFile(MultipartFile file);

	public List<DebitQuotationBean> selectQuoation(DebitQuotationBean quotationBean);

	public String saveQuotationHeader(DebitQuotationResultBean lQuotationBean);

	public String updateExtendQuot(DebitQuotationResultBean lQuotationBean);
	public List<DebitQuotationBean> saveAsQuotationSummary(String quotation);
	public List<DebitQuotationBean> rateCheck(DebitQuotationBean quotationBean) ;
	public void insertFiles(String quotationNumber, String  filename,String  path);
	
	public DebitQuotationResultBean checkDuplicatQuot(DebitQuotationBean lQuotationBean);
	public void generateExcel(DebitQuotationBean bean, String filepath, String fileNme);
	public void generateExcelThc(DebitQuotationBean bean, String filepath, String fileNme);
	public void generateExcelCRR(DebitQuotationBean bean, String filepath, String fileNme);
	public void verifyFlag(String quotationNumber, String  flag);

	public List<DebitQuotationBean> getSlot();

	public List portListOri();
	
	InvoiceResultBean getInvoiceList(DebitQuotationBean obj);
	
	DebitQuotationResultBean getDebitNoteInvoiceList(DebitQuotationBean obj);
	
	DebitQuotationResultBean saveDebit(DebitQuotationResultBean obj);
	
	List<CommonUtilityBean> getdqlist();
}
