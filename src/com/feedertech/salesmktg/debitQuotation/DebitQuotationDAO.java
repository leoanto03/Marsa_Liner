package com.feedertech.salesmktg.debitQuotation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;

public interface DebitQuotationDAO {

	public List<DebitQuotationBean> getQuotationList(int limit, int offset);

	public List<DebitQuotationBean> getQuotation(String quotation);

	public List getDropDownValue();

	public List<DebitQuotationBean> getPort();

	public List<DebitQuotationBean> getPayer();

	public List<DebitQuotationBean> getPayer(String mlocode);

	public List getServicePort(String service);

	public List getPayerFromPort(DebitQuotationBean bean);

	public List<DebitQuotationBean> searchQuoation(DebitQuotationBean quotationBean);

	public List getSurcharge();

	public List getContainer();
	
	public List<DebitQuotationBean> rateCheck(DebitQuotationBean quotationBean) ;

	public List<DebitQuotationBean> getMloMaster();

	public List<DebitQuotationBean> getMloMasterAll();
	
	public List<DebitQuotationBean> saveQuotationHeader(DebitQuotationBean lTransQuotBean) throws Exception;

	public List<DebitQuotationBean> updateQuotationHeader(DebitQuotationBean lTransQuotBean) throws Exception;

	public List<DebitQuotationBean> getQuotationSummary(String quotation);

	public List<DebitQuotationBean> editQuotationSummary(String quotation);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();
 

	public String getcheckmloisexists(String mlo);

	public String getcheckmlopayerexists(String mlo, String payer, String pol, String pod);

	public String getcheckCURRENCYisexists(String currency);

	public String getcheckServiceisexists(String servicename);

	public String getcheckpolpodisexists(String portname);

	public String getchecksurchargeisexists(String surname);

	public boolean getcheckQuotationTypeexists(String quotationType);

	public List<DebitQuotationBean> getPayementCenter();

	public List getPerviousQuotation(DebitQuotationBean bean);

	public String getcheckportisexists(String sector, String portname);

	public List<DebitQuotationBean> selectQuoation(DebitQuotationBean quotationBean);

	public String saveQuotationHeader(DebitQuotationResultBean lQuotationBean);

	public String updateExtendQuot(DebitQuotationResultBean lQuotationBean);

	public String getCustomerEmail(String mlocode);
	
	public String checkOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String valid_till,String vessel,String voyage,String service,boolean allinrate);
	
	public List<DebitQuotationBean> saveAsQuotationSummary(String quotation);
	public String getPayerCode(String payername);
	public List<DebitQuotationBean> getPayer(DebitQuotationBean bean);
	
	public void deleteQuotation(String quotation,String qppid);
	
	public void insertFiles(String quotationNumber, String  filename,String  path) ;
	
	public String SINOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate);
	
	public String SINPayerQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate);

	public String ofRateComparision(String oldQuotationNo, int oldqppid, String newQuotationNo, int newqppid);
	
	public List<Map<String, Object>> generateExcel(DebitQuotationBean quotationBean);
	public List<Map<String, Object>> generateExcelThc(DebitQuotationBean quotationBean);
	public List<Map<String, Object>> generateExcelCRR(DebitQuotationBean quotationBean);
	

	public void verifyFlag(String quotationNumber, String  flag);

	public List<DebitQuotationBean> getSlot();
	public String getPhcPayerCode(String payername);
	
	public String getSubslotcode(String subslotCode);

	public List portListOri();

	public List<String> getquoteSur(String quotNo);
	
	DebitNoteBean getDnHDr(String InvNo);
	
	public List<Map<String, Object>> getinvConDtl(String invNo);

	float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid, String blSector);

	String getSurchargeNumber(String surchageid);
	
	List<CommonUtilityBean> getdqlist();
	
	public ArrayList surchargeList(String quotationNo, String invNo);

	ArrayList containerList();

	int gettingQuantityNew(String invNO, String contid);

	ArrayList getDI20DI40(String invN0);

	Boolean getSectorFlag(String quotnum, String pol, String pod, String blSector);

	float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount);

	List<Map<String, Object>> getThcRate(String quotNo, String pol, String pod);

	String getOOGSlotValue(String invNo);

	ArrayList getIMCOFLEXI(String blno);

	ArrayList getOOGQty(String blno);

	ArrayList getReeferQty(String blno);

	ArrayList getd20d40id();

	float gettingRateNewSlotLoss(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag);

	HashMap getValueRI20RI40(String blno);

	ArrayList gettingQuantity(String blno);

	List<Map<String, Object>> getPayerDetails(String quotNo, String pol, String pod);

	Float gettingSlotMessageINMAA(String blno);

	List<Map<String, Object>> getBlDetails(String blNo);

	List<Map<String, Object>> getVoyCount(String blNo);

	List<Map<String, Object>> getLoadCkCnt(String loading_id);

	Float gettingSlotMessage(String blno);

	List<Map<String, Object>> getInvDetails(String InvNo);

	HashMap getSurchargeList();
}
