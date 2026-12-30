package com.feedertech.salesmktg.pricing.customerRateRequest;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

public interface CustomerRateReqDAO {

	public List<QuotationBean> getCustomerRateReqList(int limit, int offset);

	public List<QuotationBean> saveCustomerRateReqHeader(QuotationBean lTransQuotBean) throws Exception;

	public List<QuotationBean> getQuotationSummary(String quotation);

	public List<QuotationBean> saveQuotationHeader(QuotationBean lQuotationBean) throws Exception;

	public String saveQuotationHeaderBulk(QuotationResultBean lQuotationBean);

	public void deleteCustomerRateReq(String quotation);

	public List<QuotationBean> modifyRateSummary(String quotation);

	public List<QuotationBean> updateCustomerRateReqHeader(QuotationBean lTransQuotBean) throws Exception;
	
	public List<QuotationBean> updateCustomerRateReqHeaderAccept(QuotationBean lTransQuotBean) throws Exception ;

	public List<QuotationBean> updateCustomerResponse(QuotationBean lTransQuotBean);

	public List getDropDownValue();
	
	List<CommonUtilityBean> getPodPorts(String service, String pol);

	public List<QuotationBean> searchQuoation(QuotationBean quotationBean);

	public boolean updateCustomerQy(QuotationBean bean);
	
	public CustomerRateReqBean checkRateControl(QuotationBean ibean);

	public List<QuotationBean> updateCustomereachportpairResponse(QuotationBean quotationBean);

	public List getPerviousCustomerRateReq(QuotationBean bean);
	
	public void insertMailLog(String mailsubject,String emailfrom,String emailto) ;
	
	public List<Map<String, Object>> excelexport(QuotationBean quotationBean);
	
	public List<CommonUtilityBean> getPort();
	
	public List getServicePort(String service);
	
	public List<String> getTradeTeamData();

	public List<QuotationBean> getQuotation(String quotation);
	
	public List<String> getDubaiTeamData();
	
	public String getServiceCompanyCode(String service);
	
	public List getSector();
	
	public String getCustomerRateCompCode(String rateId);
	
	public List<CommonUtilityBean>  getQuotType();
	public List<QuotationBean> selectQuoation(QuotationBean quotationBean);
	
	public String extendRate(QuotationBean bean) throws Exception;

	public String updateExtendCRR(QuotationResultBean lQuotationBean);

	public List<QuotationBean> getPhcPort(String customer);

	public String checkpayerinrateReq(String quotation, int qppid);
	
	public int comparisionRatecustomerCharges(List handsonData,String validFrom,String validTill,String pol,String pod,String mloid,String sector);
	public String SINOldQuotation(String quotation ,int qppid);
	public String SINQuotationPayer(String quotation ,int qppid);

	public void updateRemarks(List<QuotationBean> list);
	
	public boolean getCustCategory(String customer);

	public int getcentralizedmlo(String mloCode);

	public int getcentralizedUser(String userId);

	public String getOneoffCheckUser(String quotationNo, String quotationType);

	public CustomerRateReqBean getValidDateRange(String voyageCode,String pol);

	public CustomerRateReqBean getSector(String voyage);
	
}
