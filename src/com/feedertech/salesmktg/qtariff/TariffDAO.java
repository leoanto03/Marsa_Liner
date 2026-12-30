package com.feedertech.salesmktg.qtariff;

import java.util.List;
import java.util.Map;

public interface TariffDAO {

	public List<TariffBean> getQuotationList(int limit, int offset);
	
	public List<TariffBean> getMRGList(int limit, int offset);

	public List<TariffBean> getQuotation(String quotation);
	
	public List<TariffBean> getMRG(String quotation);

	public boolean isDateRangeOverlapping(String pol, String pod, String validFrom, String validTill);
	
	public List getDropDownValue();

	public List<TariffBean> getPort();

	public List<TariffBean> getPayer();

	public List<TariffBean> getPayer(String mlocode);

	public List getServicePort(String service);

	public List getPayerFromPort(TariffBean bean);

	public List<TariffBean> searchQuoation(TariffBean quotationBean);
	
	public List<TariffBean> searchMRG(TariffBean quotationBean);

	public List getSurcharge();

	public List getContainer();
	
	public List<TariffBean> rateCheck(TariffBean quotationBean) ;

	public List<TariffBean> getMloMaster();

	public List<TariffBean> getMloMasterAll();
	
	public List<TariffBean> saveQuotationHeader(TariffBean lTransQuotBean) throws Exception;
	
	public List<TariffBean> saveMrgHeader(TariffBean lTransQuotBean) throws Exception;
	public TariffBean CheckMrg(TariffBean lTransQuotBean) throws Exception;


	public List<TariffBean> updateQuotationHeader(TariffBean lTransQuotBean) throws Exception;
	public List<TariffBean> updateMRGHeader(TariffBean lTransQuotBean) throws Exception;


	public List<TariffBean> getQuotationSummary(String quotation);

	public List<TariffBean> editQuotationSummary(String quotation);
	
	public List<TariffBean> editMRGSummary(String quotation);
	
	public List<TariffBean> editCRRMRGSummary(String newPol,String newPod,String newValidFrom,String newValidTo);



	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();
 

	public String getcheckmloisexists(String mlo);

	public String getcheckmlopayerexists(String mlo, String payer, String pol, String pod);

	public String getcheckCURRENCYisexists(String currency);

	public String getcheckServiceisexists(String servicename);

	public String getcheckpolpodisexists(String portname);

	public String getchecksurchargeisexists(String surname);

	public boolean getcheckQuotationTypeexists(String quotationType);

	public List<TariffBean> getPayementCenter();

	public List getPerviousQuotation(TariffBean bean);

	public String getcheckportisexists(String sector, String portname);

	public List<TariffBean> selectQuoation(TariffBean quotationBean);

	public String saveQuotationHeader(TariffResultBean lQuotationBean);

	public String updateExtendQuot(TariffResultBean lQuotationBean);

	public String getCustomerEmail(String mlocode);
	
	public String checkOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String valid_till,String vessel,String voyage,String service,boolean allinrate);
	
	public List<TariffBean> saveAsQuotationSummary(String quotation);
	public String getPayerCode(String payername);
	public List<TariffBean> getPayer(TariffBean bean);
	
	public void deleteQuotation(String quotation,String qppid);
	
	public void deleteMRG(String quotation,String qppid);
	
	public void insertFiles(String quotationNumber, String  filename,String  path) ;
	
	public String SINOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate);
	
	
	public String SINOldMRG(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate);
	
	
	public String SINPayerQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate);

	public String ofRateComparision(String oldQuotationNo, int oldqppid, String newQuotationNo, int newqppid);
	
	public List<Map<String, Object>> generateExcel(TariffBean quotationBean);
	public List<Map<String, Object>> generateExcelThc(TariffBean quotationBean);
	public List<Map<String, Object>> exportTariff(TariffBean quotationBean);
	

	public void verifyFlag(String quotationNumber, String  flag);

	public List<TariffBean> getSlot();
	public String getPhcPayerCode(String payername);
	public void insertTradeNotice(TradeNotice tradeNotes);
	public List<TradeNotice> getTradeNotice();
	public TradeNotice getEmailList(String customer);
	
	public String getSubslotcode(String subslotCode);

	public List portListOri();
	
	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod);

	public void insertTradeNotice1(TradeNotice newtradeNotice);

	public TradeNotice getMailContent(TradeNotice newtradeNotice);

	public void insertTradeNoticedraft(TradeNotice newtradeNotice);

	List<String> generateExcelAllChargesZerovaluedCols(TariffBean quotationBean);

	List<Map<String, Object>> generateExcelwoZerovaluedCols(TariffBean quotationBean);
}
