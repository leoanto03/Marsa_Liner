package com.feedertech.finance.controlscreen.estimatesAfterCorrection;

import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDao;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDtlBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceQueryUtil;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceService;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDAO;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.estimates.breakupservice.BreakupBean;
import com.feedertech.finance.controlscreen.estimates.breakupservice.BreakupService;
import com.feedertech.finance.controlscreen.estimates.postingservice.PostingBean;
import com.feedertech.finance.controlscreen.estimates.postingservice.PostingService;
import com.feedertech.finance.costingschedulerlog.CostingSchedulerLog;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.transhipment.portCost.TSPortCostQueryUtil;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceDAO;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;

@Repository
public class EstimatesAfterCorrectionDaoImpl implements EstimatesAfterCorrectionDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	PortTariffDetailExcelService portTariffDetailExcelService;
	
	@Autowired
	private DisbursementInvoiceDao disbursementInvoiceDao;
	
	@Autowired
	private DisbursementInvoiceService disbursementInvoiceService;

	@Autowired
	CostingSchedulerLog costingLog;
	
	@Autowired
	WeeklyPerformanceDAO weeklyPerformanceDao;
	
	@Autowired
	EstimatesDAO estimatesDao;
	
	@Autowired
	PostingService postingService;
	
	@Autowired
	BreakupService breakupService;
	
	@SuppressWarnings("serial")
	public static final Map<String, Entry<String, String>> ACCOUNT_HEAD_MAP = new HashMap<String, Entry<String, String>>() {{
		put("20050005", new AbstractMap.SimpleEntry<>("50080001", "PORT DUES"));
        put("20050001", new AbstractMap.SimpleEntry<>("50010002", "AGENCY FEES"));
    }};
	
	@Override
	public List<EstimatesAfterCorrectionBean> getList(String voyage, String port, String accountHead, int limit, int offset) {
		
		List<EstimatesAfterCorrectionBean> requestList = jdbcTemplate.query(EstimatesAfterCorrectionQueryUtil.GET_LIST, new Object[] { voyage, port, accountHead, limit, offset }, new BeanPropertyRowMapper<EstimatesAfterCorrectionBean>(EstimatesAfterCorrectionBean.class));
		auditLogDao.auditLogForInsertList(new Object(), "F3832", "", "LIST");
		return requestList;
	}

	@Override
	public void deleteEntry(int id) {		
		String userId = "";
		
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();
		
		} catch(Exception e) { 
			// DELETING ENTRY THROUGH SCHEDULER CAUSE ERROR
			userId = "SCHE";
		}
		
		jdbcTemplate.update(EstimatesAfterCorrectionQueryUtil.DELETE_ENTRY, new Object[] { userId, id });
	}
	
	@Override
	public List<DisbursementInvoiceDtlBean> getChargeDifference(List<DisbursementInvoiceDtlBean> correctedList, Integer costingSchedulerId) {
		
		// 1. Charges which are picking the estimates amount from the breakup
		List<String> breakupCharges = Arrays.asList("20050005", "20050001");
		
		List<DisbursementInvoiceDtlBean> correctionChangesList = new ArrayList<>();
		List<PurchaseInvoiceListBean> chargeList;
		
		for(DisbursementInvoiceDtlBean bean : correctedList) {
			
			if(costingSchedulerId != null) {
				// 2. For Scheduler, only pick agency and port cost
				chargeList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.CR_REPORT_CHARGE_LIST_SCHEDULER, new Object[] { bean.getAccountHeadCode(), bean.getAccountHeadCode() }, new BeanPropertyRowMapper<PurchaseInvoiceListBean>(PurchaseInvoiceListBean.class));
			} else {
				// 2. For Only charges, the Estimates After Correction is implemented
				chargeList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.CR_REPORT_CHARGE_LIST, new Object[] { bean.getAccountHeadCode(), bean.getAccountHeadCode() }, new BeanPropertyRowMapper<PurchaseInvoiceListBean>(PurchaseInvoiceListBean.class));
			}
			
			
			for(PurchaseInvoiceListBean chargeBean : chargeList) {
				
				try {
				
					bean.setAccountHeadCode(chargeBean.getAccountHeadCode());
					bean.setAccountHeadName(chargeBean.getAccountHeadName());
					
					if(Arrays.asList("10050001", "20050013", "20050021", "20050029", "10060007").contains(chargeBean.getAccountHeadCode())) {
						bean.setPortCode(null);
					}
					
					double estAmount = 0, correctedEstAmount = 0;
					
					DisbursementInvoiceDtlBean dtlBean = disbursementInvoiceDao.getEstAmount(bean);
					bean.setSysBcAmount(dtlBean.getSysBcAmount());
					double[] amounts = disbursementInvoiceService.getCorrectedEstimateAmount(bean);
					correctedEstAmount = amounts[1];

					if(breakupCharges.contains(bean.getAccountHeadCode())) {
						estAmount = amounts[0];
					} else {
						estAmount = dtlBean.getEstAmount();
					}
					
					System.out.printf("ADDED LOG :: %-12s %-12s :    Est Amount = %8.2f | Cor Est Amount = %8.2f%n", bean.getVoyageCode(), bean.getPortCode(), estAmount, correctedEstAmount);
					
					if(Math.abs(estAmount - correctedEstAmount) >= 1) {
						DisbursementInvoiceDtlBean correctionBean = new DisbursementInvoiceDtlBean();
						correctionBean.setAccountHeadCode(bean.getAccountHeadCode());
						correctionBean.setAccountHeadName(bean.getAccountHeadName());
						correctionBean.setVoyageCode(bean.getVoyageCode());
						correctionBean.setPortCode(bean.getPortCode());
						correctionBean.setEstAmount(estAmount);
						correctionBean.setCorrEstAmount(correctedEstAmount);
						correctionBean.setAmountDifference(correctedEstAmount - estAmount);
						correctionBean.setRemarks(CommonUtil.checkEmptyString(bean.getRemarks()));
						correctionBean.setRefreshBy(bean.getRefreshBy());
						
						String[] drAccountHead = getAccountHeadDr(bean.getVoyageCode(), bean.getPortCode().split("-")[1], bean.getAccountHeadCode());
						correctionBean.setAccountHeadCodeDr(drAccountHead[0]);
						correctionBean.setAccountHeadNameDr(drAccountHead[1]);
						
						insertCorrectionBean(correctionBean);
						correctionChangesList.add(correctionBean);
					}
				
				} catch(Exception e) {
					System.out.println("ADDED LOG : ERROR WHILE GETTING AMOUNTS");
					e.printStackTrace();
					
					if(costingSchedulerId != null)
						costingLog.insertErrorLog(costingSchedulerId, bean.getVoyageCode(), bean.getPortCode(), String.valueOf(bean.getPortSequence()), bean.getAccountHeadName(), e);
				}
			}
			
		}
		
		return correctionChangesList;
		
	}

	@Override
	public CommonUtilityBean approve(Estimates estimatesObj) {
		
		CommonUtilityBean resultBean = new CommonUtilityBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String resultMessage = "";
		
		try {
			
			// -- SEPARATING VOYAGES FOR GENRATING JVPR BASED ON COMPANY
						
			for(EstimatesDtlBean dtlBean : estimatesObj.getApproveList()) {
				
				CommonUtilityBean result = new CommonUtilityBean();
				
				result = approveCost(dtlBean, estimatesObj);
				
				if(result.isSuccess()) {
					jdbcTemplate.update(EstimatesAfterCorrectionQueryUtil.UPDATE_ESTIMATES_AFTER_CORRECTION, new Object[] { result.getJournalNo(), userDetails.getUserId(), dtlBean.getVoyageCode(), dtlBean.getPort(), dtlBean.getPortSequence(), dtlBean.getAccountHeadCode() });
				} else {
					String msg = result.getMessage();
					resultMessage += "\n" + msg;
				}
				
			}
			resultBean.setMessage(resultMessage);
			
		} catch(Exception e) {			
			System.out.println("ERROR WHILE APPROVING CORRECTION LIST");
			e.printStackTrace();
		}
		
		return resultBean;
		
	}
	
	private CommonUtilityBean approveCost(EstimatesDtlBean bean, Estimates estimatesObj) {
		
		CommonUtilityBean resultBean = new CommonUtilityBean();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		String currentYear = dateFormat.format(new Date());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		// CHARGES FOR WHICH SHOULDN'T BE INCLUDED IN THE OTHER COST BREAKUP
		List<String> otherCostBreakupExcludedCharges = Arrays.asList("20050017");
		
		try {
						
			boolean checkEntryAlreadyApproved = jdbcTemplate.queryForObject(EstimatesAfterCorrectionQueryUtil.CHECK_IF_CORRECTION_APPROVED, new Object[] { bean.getVoyageCode(), bean.getPort(), bean.getPortSequence(), bean.getAccountHeadCode() }, Boolean.class);
			if(checkEntryAlreadyApproved) {
				resultBean.setMessage(String.format("Correction Entry already approved for %s %s-%d", bean.getVoyageCode(), bean.getPort(), bean.getPortSequence()));
				return resultBean;
			}
			
			String crAccountHeadCode = bean.getAccountHeadCode();
			String drAccountHeadCode = this.getAccountHeadDr(bean.getVoyageCode(), bean.getPort(), crAccountHeadCode)[0];
			
			// 1. INSERT THE DIFFERENCE AMOUNT IN ESTIMATES
			EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();
	    	estimatesDtlBean.setVoyageCode(bean.getVoyageCode());
	    	estimatesDtlBean.setPort(bean.getPort());
	    	estimatesDtlBean.setPolSeq(bean.getPortSequence());
	    	estimatesDtlBean.setCostType("Other Cost");
	    	estimatesDtlBean.setBcAmount(bean.getBcAmount());
	    	estimatesDtlBean.setCrAccountHeadCode(crAccountHeadCode);
	    	estimatesDtlBean.setDrAccountHeadCode(drAccountHeadCode);
	    	estimatesDtlBean.setOtherRemarks("CORRECTION REQUEST APPROVAL");
	    	
	    	boolean isEstimateSaved = estimatesDao.insertEstimatesDtl(estimatesDtlBean);
	    	if(!isEstimateSaved) {
	    		return resultBean;
	    	}
	    	
	    	// 2. Post the amount
	    	PostingBean postingBean = new PostingBean();
	    	postingBean.setVoyageId(bean.getVoyageCode());
	    	postingBean.setPortCode(bean.getPort());
	    	postingBean.setPortSeq(bean.getPortSequence());
	    	postingBean.setAmount(bean.getBcAmount());
	    	postingBean.setCrAccountHead(crAccountHeadCode);
	    	postingBean.setDrAccountHead(drAccountHeadCode);
	    	postingBean.setJournalHdrNarration("Corrected Estimate accounting-" + bean.getVoyageCode());
	    	postingBean.setJournalNarration("ADDITIONAL CORRECTION REQUEST APPROVAL - NET " + this.getCostType(crAccountHeadCode) + " FOR " + bean.getVoyageCode());
	    	postingBean.setApprovedBy(userDetails.getUserId());
	    	postingBean.setJournalDate(estimatesObj.getJvDate());
	    	postingBean.setUseExistingJournalNo(false);
	    	
	    	postingBean = postingService.addJournalVoucherHeader(postingBean);
	    	postingService.addJournalVoucherDetail(postingBean);
	    	
	    	estimatesDtlBean.setJournalNo(postingBean.getJournalNo());
	    	estimatesDao.updateApproveStatus(estimatesDtlBean);
	    	
	    	// 3. INSERT THE BREAKUP
	    	BreakupBean breakupBean = new BreakupBean(bean.getVoyageCode(), bean.getPort(), bean.getPortSequence(), "CORRECTION REQUEST APPROVAL", bean.getBcAmount(), bean.getBcAmount(), 1.0, crAccountHeadCode, userDetails.getUserId());
	    	breakupService.addBreakup(breakupBean);
			
			weeklyPerformanceDao.closeWprIfUnlocked(bean.getVoyageCode());

			resultBean.setJournalNo(postingBean.getJournalNo());
			resultBean.setSuccess(true);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return resultBean;
		
	}

	private void insertCorrectionBean(DisbursementInvoiceDtlBean correctionBean) {
		
		String[] port = correctionBean.getPortCode().split("-");
		String remarks = "";
		
		// Check if the entry already available
		int id = jdbcTemplate.queryForObject(EstimatesAfterCorrectionQueryUtil.GET_ENTRY_ID, new Object[] { correctionBean.getVoyageCode(), port[1], Integer.parseInt(port[0]), correctionBean.getAccountHeadCode() }, Integer.class);
		if(id != 0) {
			remarks = jdbcTemplate.queryForObject(EstimatesAfterCorrectionQueryUtil.GET_REMARKS_BY_ID, new Object[] { id }, String.class);
			deleteEntry(id);
		}

		jdbcTemplate.update(EstimatesAfterCorrectionQueryUtil.INSERT_CORRECTION, new Object[] { correctionBean.getVoyageCode(), port[1], Integer.parseInt(port[0]), correctionBean.getAccountHeadCode(), correctionBean.getAccountHeadCodeDr(), correctionBean.getAccountHeadName(), correctionBean.getAccountHeadNameDr(), correctionBean.getEstAmount(), correctionBean.getCorrEstAmount(), correctionBean.getAmountDifference(), remarks + "  " + correctionBean.getRemarks(), correctionBean.getRefreshBy() });
		
	}
	
	private String[] getAccountHeadDr(String voyageCode, String portCode, String acctHeadCode) {
		
		if(ACCOUNT_HEAD_MAP.containsKey(acctHeadCode)) {
			Entry<String, String> entry = ACCOUNT_HEAD_MAP.get(acctHeadCode);
			return new String[] { entry.getKey(), entry.getValue() };
		}
		
		String drAccountHeadCode = null, drAccountHeadName = null;
		
		if(acctHeadCode.equals("20050017")) {
			drAccountHeadCode = jdbcTemplate.queryForObject(TSPortCostQueryUtil.GET_TS_THC_DEBIT_ACCOUNT_HEAD, new Object[] { portCode }, String.class);
		}
		
		drAccountHeadName = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ACCT_HEAD_NAME, new Object[] { drAccountHeadCode }, String.class);
		
		return new String[] { drAccountHeadCode, drAccountHeadName };
		
	}
	
	private String getCostType(String accountHeadCode) {
	    String costType;

	    switch (accountHeadCode) {
	        case "20050001":
	            costType = "AGENCY COST";
	            break;
	        case "20050005":
	            costType = "PORT COST";
	            break;
	        case "20050017":
	            costType = "T/S THC cost";
	            break;
	        default:
	            costType = "OTHER COST";
	            break;
	    }

	    return costType;
	}

}
