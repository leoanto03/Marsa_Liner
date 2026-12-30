package com.feedertech.salesmktg.quotation;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface QuotationService {

	public List<QuotationBean> getPayer();

	public List<QuotationBean> getPort();

	public List<QuotationBean> getQuotationList(int limit, int offset) throws Exception;

	public List getServicePort(String service);

	public List<QuotationBean> getPayer(String mlocode);
	public List<QuotationBean> getPayer(QuotationBean bean);

	public List getPayerFromPort(QuotationBean bean);
	
	public List<QuotationBean> validSearchQuoation(QuotationBean quotationBean);

	public List<QuotationBean> searchQuoation(QuotationBean quotationBean);

	public List<QuotationBean> getQuotation(String quotation);

	public List getSurcharge();

	public List getContainer();

	public List<QuotationBean> saveQuotationHeader(QuotationBean lTransQuotBean) throws Exception;

	public List<QuotationBean> updateQuotationHeader(QuotationBean lTransQuotBean) throws Exception;

	public List<QuotationBean> getQuotationSummary(String quotation);

	public List<QuotationBean> editQuotationSummary(String quotation);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation,String qppid);

	public List<QuotationBean> getMloMaster();

	public List<QuotationBean> getMloMasterAll();
	
	public List getDropDownValue();

	public String uploadFile(MultipartFile file);

	public List<QuotationBean> getPayementCenter();

	public List getPerviousQuotation(QuotationBean bean);

	public boolean sendMail(String quotationNo,String emails, String Path);

	public String bulkUploadFile(MultipartFile file);

	public String bulkUploadFileNewCRR(MultipartFile file);

	public List<QuotationBean> selectQuoation(QuotationBean quotationBean);

	public String saveQuotationHeader(QuotationResultBean lQuotationBean);

	public String updateExtendQuot(QuotationResultBean lQuotationBean);
	public List<QuotationBean> saveAsQuotationSummary(String quotation);
	public List<QuotationBean> rateCheck(QuotationBean quotationBean) ;
	public void insertFiles(String quotationNumber, String  filename,String  path);
	
	public QuotationResultBean checkDuplicatQuot(QuotationBean lQuotationBean);
	public void generateExcel(QuotationBean bean, String filepath, String fileNme);
	public void generateExcelThc(QuotationBean bean, String filepath, String fileNme);
	public void generateExcelCRR(QuotationBean bean, String filepath, String fileNme);
	public void verifyFlag(String quotationNumber, String  flag);

	public List<QuotationBean> getSlot();

	public QuotationResultBean tradeNotice(TradeNotice tradeNotice, HttpServletRequest request);
	
	public List<TradeNotice> getTradeNotice();
	
	public List<TradeNotice> getTradeNoticeDraft();

	public List portListOri();

	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod);

	public QuotationResultBean tradeNotice1(TradeNotice tradeNotice, HttpServletRequest request);

	public QuotationResultBean tradeNoticeDraft(TradeNotice tradeNotice, HttpServletRequest request);
	
	public void excelExportAll(QuotationBean bean, String filepath, String fileNme);

	public void saveExcel(QuotationBean bean, String filepath, String fileNme);
	
	public String claimIdCheck(String quotation);

	public QuotationResultBean popupcontrolctrl(QuotationBean quotationBean)throws CustomException;

	public List<QuotationBean> getCustomerMaster()throws CustomException;

	public List<Map<String, Object>> getRateRequestsDropdownList();
	
	public List<Map<String, Object>> getQuotationHistory(String quotationNo);
	

	
}
