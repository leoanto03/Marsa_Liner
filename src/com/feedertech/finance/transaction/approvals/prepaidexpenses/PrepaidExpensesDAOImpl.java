package com.feedertech.finance.transaction.approvals.prepaidexpenses;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentResultBean;
import com.feedertech.finance.transaction.cashbankpayment.PrepaidExpenseBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class PrepaidExpensesDAOImpl implements PrepaidExpensesDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Override
	public PrepaidExpensesResultBean getListValue() {
		// TODO Auto-generated method stub
		PrepaidExpensesResultBean objPrepaidExpensesResultBean=new PrepaidExpensesResultBean();
		List<PrepaidExpensesBean> lPrepaidExpensesBean=new ArrayList<PrepaidExpensesBean>();
		try{
			lPrepaidExpensesBean=jdbcTemplate.query(PrepaidExpensesQueryUtil.GETLIST_PREPAID_EXP,new BeanPropertyRowMapper<PrepaidExpensesBean>(PrepaidExpensesBean.class));
			objPrepaidExpensesResultBean.setlPrepaidExpensesBean(lPrepaidExpensesBean);		
			objPrepaidExpensesResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objPrepaidExpensesResultBean;
	}

	@Override
	public PrepaidExpensesResultBean createJvForPrepaidExpenses(PrepaidExpensesResultBean prepaidExpensesBean) {
		PrepaidExpensesResultBean objPrepaidExpensesResultBean = new PrepaidExpensesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try{
			for(PrepaidExpensesBean objPrepaidExpensesBean : prepaidExpensesBean.getlPrepaidExpensesBean()){
				String journalNumber = generateJournalVoucherNumber(objPrepaidExpensesBean.getCompanyCode());
				String journalRefNo = getJournalRefernceNo(objPrepaidExpensesBean.getCompanyCode(), journalNumber);
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				String sCurrentdate = sdf.format(new Date());
				
				jdbcTemplate.update(PrepaidExpensesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, prepaidExpensesBean.getApprovalDate(), AccountsConstants.PREPAID_EXPENSE_TRANSACTION+"-" +objPrepaidExpensesBean.getVoucherNo(), userId, objPrepaidExpensesBean.getCompanyCode(),journalRefNo });
				
				
				// debit entry
				jdbcTemplate.update(PrepaidExpensesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objPrepaidExpensesBean.getPrepaidCode(),
						objPrepaidExpensesBean.getCurrecyCode(), objPrepaidExpensesBean.getExchangeRate(),
								0.0, objPrepaidExpensesBean.getTcAmt(), AccountsConstants.PREPAID_EXPENSE_TRANSACTION, null, null, null, null,
								objPrepaidExpensesBean.getPrepaidCode().substring(0, 4), 0.0, objPrepaidExpensesBean.getBcAmt(), 1, null,
								null, null, null, null, null, null, null, objPrepaidExpensesBean.getCompanyCode(), null, null, null,
								null,null,null,objPrepaidExpensesBean.getVoucherNo() });

				// Credit entry
				jdbcTemplate.update(PrepaidExpensesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objPrepaidExpensesBean.getPostingCode(), objPrepaidExpensesBean.getCurrecyCode(),
						objPrepaidExpensesBean.getExchangeRate(), objPrepaidExpensesBean.getTcAmt(), 0.0,
								AccountsConstants.PREPAID_EXPENSE_TRANSACTION, null, null, null, null, objPrepaidExpensesBean.getPostingCode().substring(0, 4),
								objPrepaidExpensesBean.getBcAmt(), 0.0, 1, null, null, null, null, null, null, null, null,
								objPrepaidExpensesBean.getCompanyCode(), null, null, null, null,null,null,objPrepaidExpensesBean.getVoucherNo() });
				
				jdbcTemplate.update(PrepaidExpensesQueryUtil.UPDATE_STATUS_PREPAID_EXPENSE,
						new Object[] {objPrepaidExpensesBean.getPrepaidExpenseId()});
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		objPrepaidExpensesResultBean.setSuccess(true);
		
		return objPrepaidExpensesResultBean;
	}

	@Override
	public void prepaidExpenseAutoJV() {
		
		CashBankPaymentResultBean objCashBankPaymentResultBean = new CashBankPaymentResultBean();
		// get list of prepaid expense transaction
		List<PrepaidExpenseBean> alPrepaidTransaction = new ArrayList<PrepaidExpenseBean>();
		try {

			alPrepaidTransaction = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_PREPAID_TRANSACTION,
					new Object[] { AccountsConstants.PREPAID_EXPENSE_SG,AccountsConstants.PREPAID_EXPENSE_SG,AccountsConstants.PREPAID_EXPENSE_SG },
					new BeanPropertyRowMapper<PrepaidExpenseBean>(PrepaidExpenseBean.class));
			
			
			if (alPrepaidTransaction.size() > 0) {
				
				for (PrepaidExpenseBean objPrepaidExpenseBean : alPrepaidTransaction) {

					// get Expense code
					String sExpenseCode = "";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_PREPAID_EXPENSE_MAPPING,
							new Object[] { objPrepaidExpenseBean.getPrepaidCode() });
					for (Map row : rows) {
						sExpenseCode = (String) row.get("expenseCode");
					}
                    
					// adding to prepaid expense table
					
					if (sExpenseCode != "" && objPrepaidExpenseBean.getFromDate() !=null && 
							objPrepaidExpenseBean.getToDate() != null) {
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						String sCurrentdate = sdf.format(new Date());
						Date currentDt = sdf.parse(sCurrentdate);
						Date startDt = sdf.parse(objPrepaidExpenseBean.getFromDate());
						Date completionDt = sdf.parse(objPrepaidExpenseBean.getToDate());
						
						/*	// calculate number of month between start and end  date
							
							Calendar startCalendar = new GregorianCalendar();
							startCalendar.setTime(startDt);
							Calendar endCalendar = new GregorianCalendar();
							endCalendar.setTime(completionDt);

							int diffYear = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
							int diffMonth = diffYear * 12 + endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH) + 1;

							if (diffMonth == 0)
								diffMonth = 1;
							// calculate amount for each month
							double dTcAmountCurrentPeriod = Math.round(objPrepaidExpenseBean.getTcAmount() / diffMonth);
							double dBcAmountCurrentPeriod = Math.round(objPrepaidExpenseBean.getBcAmount() / diffMonth);*/
						
						if(objPrepaidExpenseBean.getBcAmount()>10 && currentDt.after(startDt)){
							// count no. of days for 
							
							
							int daysCount=objPrepaidExpenseBean.getDaysCount();
							if(daysCount>0){
								double dTcAmountCurrentPeriod = Math.round(objPrepaidExpenseBean.getDayAmount() * daysCount);
								double dBcAmountCurrentPeriod = Math.round(objPrepaidExpenseBean.getDayAmount()* objPrepaidExpenseBean.getExchangeRate() * daysCount);
							
								try{
									jdbcTemplate.update(CashBankPaymentQueryUtil.ADD_PREPAID_EXPENSE_CODE,new Object[]{
											objPrepaidExpenseBean.getVoucherNo(),
											objPrepaidExpenseBean.getPrepaidCode(),
											dTcAmountCurrentPeriod,
											dBcAmountCurrentPeriod,
											objPrepaidExpenseBean.getFromDate(),
											objPrepaidExpenseBean.getToDate(),
											sExpenseCode,
											objPrepaidExpenseBean.getNarration(),
											objPrepaidExpenseBean.getCurrencyCode(),
											objPrepaidExpenseBean.getExchangeRate(),
											'N',
											objPrepaidExpenseBean.getCompanyCode()
									});
								}catch(Exception e){
									e.printStackTrace();
								}
								
							}
							
							
						}
					}

				}

			} else {
				objCashBankPaymentResultBean.setMessage("No Prepaid transactions");
				objCashBankPaymentResultBean.setSuccess(false);
			}

		} catch (DataAccessException | ParseException e) {
		}
	}
	
	public String getJournalRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<String>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}
	
	public String generateJournalVoucherNumber(String sCompanyCode) throws CustomException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn="",sJVYear = "",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				/*sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;*/
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + sCurrentYear;				
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	@Override
	public List<Map<String, Object>> generateExcelExport() {
		List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	    rows = jdbcTemplate.queryForList(PrepaidExpensesQueryUtil.Excel);
	    return rows;
	}
}
