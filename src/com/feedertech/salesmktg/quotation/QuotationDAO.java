package com.feedertech.salesmktg.quotation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface QuotationDAO {

	public List<QuotationBean> getQuotationList(int limit, int offset);

	public List<QuotationBean> getQuotation(String quotation);

	public List getDropDownValue();

	public List<QuotationBean> getPort();

	public List<QuotationBean> getPayer();

	public List<QuotationBean> getPayer(String mlocode);

	public List getServicePort(String service);

	public List getPayerFromPort(QuotationBean bean);

	public List<QuotationBean> searchQuoation(QuotationBean quotationBean);
	
	public List<QuotationBean> validSearchQuoation(QuotationBean quotationBean);

	public List getSurcharge();

	public List getContainer();
	
	public List<QuotationBean> rateCheck(QuotationBean quotationBean) ;

	public List<QuotationBean> getMloMaster();

	public List<QuotationBean> getMloMasterAll();
	
	public List<QuotationBean> saveQuotationHeader(QuotationBean lTransQuotBean) throws Exception;

	public List<QuotationBean> updateQuotationHeader(QuotationBean lTransQuotBean) throws Exception;

	public List<QuotationBean> getQuotationSummary(String quotation);

	public List<QuotationBean> editQuotationSummary(String quotation);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();
 

	public String getcheckmloisexists(String mlo);
	
	public String getchecknewmloisexists(String mlo);

	public String getcheckmlopayerexists(String mlo, String payer, String pol, String pod);

	public String getcheckCURRENCYisexists(String currency);

	public String getcheckServiceisexists(String servicename);

	public String getcheckpolpodisexists(String portname);

	public boolean checkportaccessexistsforagent(String userID, String portname);

	public String getchecksurchargeisexists(String surname);

	public boolean getcheckQuotationTypeexists(String quotationType);

	public List<QuotationBean> getPayementCenter();

	public List getPerviousQuotation(QuotationBean bean);

	public String getcheckportisexists(String sector, String portname);

	public List<QuotationBean> selectQuoation(QuotationBean quotationBean);

	public String saveQuotationHeader(QuotationResultBean lQuotationBean);

	public String updateExtendQuot(QuotationResultBean lQuotationBean);

	public String getCustomerEmail(String mlocode);
	
	public String checkOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String valid_till,String vessel,String voyage,String service,boolean allinrate);
	
	public List<QuotationBean> saveAsQuotationSummary(String quotation);
	public String getPayerCode(String payername);
	public List<QuotationBean> getPayer(QuotationBean bean);
	
	public void deleteQuotation(String quotation,String qppid);
	
	public void insertFiles(String quotationNumber, String  filename,String  path) ;
	
	public String SINOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate);
	
	public String SINPayerQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate);

	public String ofRateComparision(String oldQuotationNo, int oldqppid, String newQuotationNo, int newqppid);
	
	public List<Map<String, Object>> generateExcel(QuotationBean quotationBean);
	public List<Map<String, Object>> generateExcelThc(QuotationBean quotationBean);
	public List<Map<String, Object>> generateExcelCRR(QuotationBean quotationBean);
	

	public void verifyFlag(String quotationNumber, String  flag);

	public List<QuotationBean> getSlot();
	public String getPhcPayerCode(String payername);
	public void insertTradeNotice(TradeNotice tradeNotes);
	
	public List<TradeNotice> getTradeNotice();
	
	public List<TradeNotice> getTradeNoticeDraft();
	
	public TradeNotice getEmailList(String customer);
	
	public String getSubslotcode(String subslotCode);

	public List portListOri();
	
	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod);

	public void insertTradeNotice1(TradeNotice newtradeNotice);

	public TradeNotice getMailContent(TradeNotice newtradeNotice);

	public void insertTradeNoticedraft(TradeNotice newtradeNotice);

	List<String> generateExcelAllChargesZerovaluedCols(QuotationBean quotationBean);

	List<Map<String, Object>> generateExcelwoZerovaluedCols(QuotationBean quotationBean);

	 List<Map<String, Object>> generateExcel1(QuotationBean quotationBean);

	 List<String> generateExcel2(QuotationBean quotationBean);
	 
	 public String claimIdCheck(String quotation);

	public QuotationResultBean popupcontrolctrl(QuotationBean quotationBean) throws CustomException;

	public List<QuotationBean> getCustomerMaster();
	
	public List<QuotationBean> fetchRateRequestsForDropdown();

	public String checkDuplicateCRR(QuotationBean lQuotationBean, HashMap objDetails);
	
	public List<Map<String, Object>> getQuotationHistory(String quotationNo);
}
