package com.feedertech.salesmktg.qtariff;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

public interface TariffService {

	public List<TariffBean> getPayer();

	public List<TariffBean> getPort();

	public List<TariffBean> getQuotationList(int limit, int offset) throws Exception;
	
	public List<TariffBean> getMRGList(int limit, int offset) throws Exception;

	public List getServicePort(String service);

	public List<TariffBean> getPayer(String mlocode);
	public List<TariffBean> getPayer(TariffBean bean);

	public List getPayerFromPort(TariffBean bean);

	public List<TariffBean> searchQuoation(TariffBean transQuotBean);
	
	public List<TariffBean> searchMRG(TariffBean transQuotBean);

	public List<TariffBean> getQuotation(String quotation);
	
	public List<TariffBean> getMRG(String quotation);

	public List getSurcharge();

	public List getContainer();
	
	
	public List<TariffBean> saveMrgHeader(TariffBean lTransQuotBean) throws Exception;
	
	public TariffBean CheckMrg(TariffBean lTransQuotBean) throws Exception;


	public List<TariffBean> saveQuotationHeader(TariffBean lTransQuotBean) throws Exception;

	public List<TariffBean> updateQuotationHeader(TariffBean lTransQuotBean) throws Exception;
	
	public List<TariffBean> updateMRGHeader(TariffBean lTransQuotBean) throws Exception;


	public List<TariffBean> getQuotationSummary(String quotation);

	public List<TariffBean> editQuotationSummary(String quotation);
	
	public List<TariffBean> editMRGSummary(String quotation);

	public List<TariffBean> editCRRMRGSummary(String newPol,String newPod,String newValidFrom,String newValidTo);


	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation,String qppid);
	
	public void deleteMRG(String quotation,String qppid);


	public List<TariffBean> getMloMaster();

	public List<TariffBean> getMloMasterAll();
	
	public List getDropDownValue();

	public String uploadFile(MultipartFile file, String actionFlag);


	public List<TariffBean> getPayementCenter();

	public List getPerviousQuotation(TariffBean bean);

	public boolean sendTariffMail(TariffBean quotation, String Path);

	public String bulkUploadFile(MultipartFile file);

	public String bulkUploadFileNewCRR(MultipartFile file);

	public List<TariffBean> selectQuoation(TariffBean quotationBean);

	public String saveQuotationHeader(TariffResultBean lQuotationBean);

	public String updateExtendQuot(TariffResultBean lQuotationBean);
	public List<TariffBean> saveAsQuotationSummary(String quotation);
	public List<TariffBean> rateCheck(TariffBean quotationBean) ;
	public void insertFiles(String quotationNumber, String  filename,String  path);
	
	public TariffResultBean checkDuplicatQuot(TariffBean lQuotationBean);
	
	public TariffResultBean checkDuplicatMRG(TariffBean lQuotationBean); 
	public void generateExcel(TariffBean bean, String filepath, String fileNme);
	public void generateExcelThc(TariffBean bean, String filepath, String fileNme);
	public void exportTariff(TariffBean bean, String filepath, String fileNme);
	public void verifyFlag(String quotationNumber, String  flag);

	public List<TariffBean> getSlot();

	public TariffResultBean tradeNotice(TradeNotice tradeNotice, HttpServletRequest request);
	public List<TradeNotice> getTradeNotice();

	public List portListOri();

	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod);

	public TariffResultBean tradeNotice1(TradeNotice tradeNotice, HttpServletRequest request);

	public TariffResultBean tradeNoticeDraft(TradeNotice tradeNotice, HttpServletRequest request);
	
	public void excelExportAll(TariffBean bean, String filepath, String fileNme);
}
