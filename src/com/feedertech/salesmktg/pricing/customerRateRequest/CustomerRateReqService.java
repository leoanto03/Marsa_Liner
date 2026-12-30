package com.feedertech.salesmktg.pricing.customerRateRequest;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

public interface CustomerRateReqService {

	public List<QuotationBean> getCustomerRateReqList(int limit, int offset) throws Exception;

	public List<QuotationBean> saveCustomerRateReqHeader(QuotationBean lTransQuotBean) throws Exception;

	public List<QuotationBean> getQuotationSummary(String quotation);

	public List<QuotationBean> saveQuotationHeader(QuotationBean lTransQuotBean) throws Exception;

	public String saveQuotationHeaderBulk(QuotationResultBean lQuotationBean);

	public void deleteCustomerRateReq(String quotation);

	public List<QuotationBean> modifyRateSummary(String quotation);

	public List<QuotationBean> updateCustomerRateReqHeader(QuotationBean lTransQuotBean) throws Exception ;
	
	public List<QuotationBean> updateCustomerRateReqHeaderAccept(QuotationBean lTransQuotBean) throws Exception ;

	public List<QuotationBean> updateCustomerResponse(QuotationBean lTransQuotBean);

	public boolean sendMail(QuotationBean lTransQuotBean, String status, HttpServletRequest request) throws Exception;

	public List getDropDownValue();

	public List<QuotationBean> searchQuoation(QuotationBean quotationBean);

	public boolean updateCustomerQy(QuotationBean quotationBean);
	
	
	public CustomerRateReqBean checkRateControl(QuotationBean ibean);

	public List<QuotationBean> updateCustomereachportpairResponse(QuotationBean quotationBean);

	public List getPerviousCustomerRateReq(QuotationBean bean);
	
	public void rateRequestMail(String Html);
	
	public void excellexport(QuotationBean objWholeData, String filepath, String fileNme);
	
	public List<CommonUtilityBean> getPort();
	
	public List getServicePort(String service);
	
	public List<String> getTradeTeamData();

	public List<QuotationBean> getQuotation(String quotation);
	
	public List<String> getDubaiTeamData();
	
	public String getServiceCompanyCode(String quotation);
	
	public List getSector();
	
	public String getCustomerRateCompCode(String rateId);
	
	public List<CommonUtilityBean>  getQuotType();
	
	public List<QuotationBean> selectQuoation(QuotationBean quotationBean);
	public String extendRate(QuotationBean bean) throws Exception;

	public String updateExtendCRR(QuotationResultBean lQuotationBean);

	public List<QuotationBean> getPhcPort(String customer);
	
	public String bulkUploadFile(MultipartFile file, HttpServletRequest reques);
	
	public String bulkUploadFileNew(MultipartFile file, HttpServletRequest reques);
	
	public String checkpayerinrateReq(String quotation,int qppid);
	public boolean sendBulkMail(String rateReq,String emailids, Email email, HttpServletRequest request);
	
	public String SINOldQuotation(String quotation ,int qppid);
	
	public QuotationResultBean checkDuplicatQuot(QuotationBean lQuotationBean);
	
	public QuotationResultBean checkPayerQuot(QuotationBean lQuotationBean);
	public String SINQuotationPayer(String quotation ,int qppid);

	public void updateRemarks(List<QuotationBean> list);
	
	public boolean getCustCategory(String customer);

	public int getcentralizedmlo(String mloCode);

	public int getcentralizedUser(String userId);

	public String getOneoffCheckUser(String quotationNo, String quotationType);

	public CustomerRateReqBean getValidDateRange(String voyageCode,String pol);

	public CustomerRateReqBean getSector(String voyage);
	
	List<CommonUtilityBean> getPodPorts(String service, String pol);

	public QuotationResultBean checkDuplicateCRR(QuotationBean quotationBean);

}
