package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

import java.io.File;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.creditnote.CreditNoteService;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.reports.receivable.SOACustomerBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class ChequeDepositCollectionDAOImpl implements ChequeDepositCollectionDAO{

	//private final static Logger LOGGER = LoggerFactory.getLogger(ChequeDepositCollectionDAOImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<ChequeDepositCollectionBean> getChqDepoCollReport(ChequeDepositCollectionBean objChqDepCollecBean) {
		List<ChequeDepositCollectionBean> lChqDepoHdrList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
				String sQuery = "with t as( "
						+ "	select * from  vw_cheque_deposit_summary1(?,?,?,?,?,?) "
						+ ") "
						+ "select *,case when payercreditlimit =0 then "
						+ "(select coalesce(sum(amount),0) from presentation_realisation where customer = t.payercode) "
						+ " else payercreditlimit end as creditLimitPayer from t "
						+ "order by (case when pr_id is null then payername else "
						+ "(select payername from t as t1 where t1.pr_id = t.pr_id order by payername limit 1) end) ,pr_id";
				if (userDetails.getUserId().equalsIgnoreCase("E294") || userDetails.getUserId().equalsIgnoreCase("E1419")) {
					lChqDepoHdrList = jdbcTemplate.query(sQuery,new Object[] { objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),objChqDepCollecBean.getServices(),
							objChqDepCollecBean.getCustomerTypes(),"C0017",objChqDepCollecBean.getPaymentCenters()},
							new BeanPropertyRowMapper<>(ChequeDepositCollectionBean.class));
				} else {
					lChqDepoHdrList = jdbcTemplate.query(sQuery,new Object[] { objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),objChqDepCollecBean.getServices(),
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters()},
							new BeanPropertyRowMapper<>(ChequeDepositCollectionBean.class));					
				}
		        System.out.println("Final Cheque Query ");
				System.out.println(sQuery);
 
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				ChequeDepositCollectionBean beanLog = new ChequeDepositCollectionBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0412","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return lChqDepoHdrList;
	}


	@Override
	public List<ChequeDepositCollectionBean> getChqDepoCollReportUMQ_OTHER_REPORT(ChequeDepositCollectionBean objChqDepCollecBean) {
		List<ChequeDepositCollectionBean> lChqDepoHdrList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
				String sQuery = "with t as( "
						+ "	select *,'UMQ & REA SEA' as service from  vw_cheque_deposit_summary1(?,?,?,?,?,?) "
						+ "	union all "
						+ "	select *,'GULF' as service from  vw_cheque_deposit_summary1_nonumq(?,?,?,?,?,?) "
						+ "  union all 	select *,'OTHERS' as service from  vw_cheque_deposit_summary1_nonumq_non_gulf(?,?,?,?,?,?) ), tNew as ( select sum(balance) as balance,payercode from  vw_cheque_deposit_summary1(?,?,?,?,?,?) group by payercode ) "
						+ " select *,case when payercreditlimit =0 then (select coalesce(sum(amount),0) from presentation_realisation where customer = t.payercode) "
						+ " else payercreditlimit end as creditLimitPayer, ABS((select coalesce(sum(balance),0) from tNew where t.payercode=tNew.payercode)) as excessAmount, "
						+ " ABS( (((case when payercreditlimit =0 then (select coalesce(sum(amount),0) from presentation_realisation where customer = t.payercode) "
						+ " else coalesce(payercreditlimit,0) end) ) - (select coalesce(sum(balance),0) from tNew where t.payercode=tNew.payercode) )) as excessAmountBalance from t "
						+ " order by (case when pr_id is null then payername else (select payername from t as t1 where t1.pr_id = t.pr_id group by payername "
						+ " order by payername limit 1) end) ,payercode,service desc  ";
			
					if (userDetails.getUserId().equalsIgnoreCase("E294") || userDetails.getUserId().equalsIgnoreCase("E1419")) {
						lChqDepoHdrList = jdbcTemplate.query(sQuery,new Object[] { objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"BMS,JJS,SYS,UAE-UMQ,JYS,JAS,SJS,ADHOC",
							objChqDepCollecBean.getCustomerTypes(),"C0017",objChqDepCollecBean.getPaymentCenters(), objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"AGI2,MPG,KJK,GALEX,JKS,WIS,KWF,CCG SERVICE,SGS,KCS,UAE COASTAL",
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters(),objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"BMS,JJS,SYS,UAE-UMQ,JYS,JAS,SJS,ADHOC,AGI2,MPG,KJK,GALEX,JKS,WIS,KWF,CCG SERVICE,SGS,KCS,UAE COASTAL" ,
							objChqDepCollecBean.getCustomerTypes(),"C0017",objChqDepCollecBean.getPaymentCenters(),objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"",
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters(), objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"",
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters()},
							new BeanPropertyRowMapper<>(ChequeDepositCollectionBean.class));
					} else { 
						lChqDepoHdrList = jdbcTemplate.query(sQuery,new Object[] { objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"BMS,JJS,SYS,UAE-UMQ,JYS,JAS,SJS,ADHOC", 
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters(), objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"AGI2,MPG,KJK,GALEX,JKS,WIS,KWF,CCG SERVICE,SGS,KCS,UAE COASTAL",
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters(),objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"BMS,JJS,SYS,UAE-UMQ,JYS,JAS,SJS,ADHOC,AGI2,MPG,KJK,GALEX,JKS,WIS,KWF,CCG SERVICE,SGS,KCS,UAE COASTAL" ,
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters(), objChqDepCollecBean.getCompanyCodes(),objChqDepCollecBean.getPayerCodes(),"",
							objChqDepCollecBean.getCustomerTypes(),objChqDepCollecBean.getCountryCode(),objChqDepCollecBean.getPaymentCenters() },
							new BeanPropertyRowMapper<>(ChequeDepositCollectionBean.class));					
					}
		        System.out.println("Final Cheque Query Summary ");
				System.out.println(sQuery);
 
		}catch (Exception e) {
			e.printStackTrace();
		}
		return lChqDepoHdrList;
	}
	
	
	@Override
	public List<ChequeDepositCollectionBean> getChqDepCollExcelReport(ChequeDepositCollectionBean objChqDepCollecBean) {
		//System.out.println("fromDate:::::::;;"+objChqDepCollecBean.getFromDate()+"::::::;toDate::::::"+objChqDepCollecBean.getToDate());
		List<ChequeDepositCollectionBean> lCDCMainList = new ArrayList<>();
		try {
			lCDCMainList = getChqDepoCollReport(objChqDepCollecBean);

		} catch (DataAccessException e) {
		}
		return lCDCMainList;
	}
	
	@Override
	public List<ChequeDepositCollectionBean> getChqDepCollExcelReportUMQ_OTHER(ChequeDepositCollectionBean objChqDepCollecBean) {
		//System.out.println("fromDate:::::::;;"+objChqDepCollecBean.getFromDate()+"::::::;toDate::::::"+objChqDepCollecBean.getToDate());
		List<ChequeDepositCollectionBean> lCDCMainList = new ArrayList<>();
		try {
			lCDCMainList = getChqDepoCollReportUMQ_OTHER_REPORT(objChqDepCollecBean);

		} catch (DataAccessException e) {
		}
		return lCDCMainList;
	}

	@Autowired CreditNoteService objCreditNoteService;
	
 
	@Override
	public boolean saveremarks(ChequeDepositCollectionBean bean,HttpServletRequest request,HttpServletResponse response)
	{
 		boolean  result = false;
		String payerCd = bean.getPayerCode();
String payercode = "";
try
{  
		 List<Map<String, Object>> rows = jdbcTemplate.queryForList(ChequeDepositCollectionQueryUtil.check_payer_code_exist,
					new Object[] { payerCd});

			if (rows.size() > 0) {
				for (Map row : rows) {
					payercode = (String) row.get("PAYER_CODE");
				}
			} else {
				payercode = "";
			}
 						if(!payercode.equalsIgnoreCase(""))
						{
							int i = jdbcTemplate.update(ChequeDepositCollectionQueryUtil.update_cheque_depremarks, new Object[]{bean.getRemarks(),bean.getPayerCode()});
							result = true;
						}
						else
						{
						int i = jdbcTemplate.update(ChequeDepositCollectionQueryUtil.cheque_depremarks, new Object[]{bean.getPayerCode(),bean.getPayerName(),bean.getRemarks()});
						if(i>0)
						{
							result = true;

						}
		}
}
		catch(Exception e)
		{
			e.printStackTrace();
		}
			return result;
	}
	
		@Override
		public String  preview(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateEmployeeBean objEmployeeBean = getUserMail(userDetails.getUserId());
		String som = null;
		try{
			//System.out.println("new method");
			Email email = new Email();
			// get payer email
			String CustomerCode = objSOACustomerBean.getPayerName();
			String sPayerMailId = getPayerMail(objSOACustomerBean.getPayerCode());
			//System.out.println("print mail details");
			//System.out.println(CustomerCode + objSOACustomerBean.getPayerCode());
			String path = ConfigurationProps.exportFilesPath;
			String sFromAddress = "appsupport@marsaocean.com";
			
			
			if(objEmployeeBean.getEmployeeEmailId().contains("marsashipping"))
				sFromAddress = objEmployeeBean.getEmployeeEmailId();
			
			email.setFromEmailAddress(sFromAddress);

			sPayerMailId = sPayerMailId + "," + objEmployeeBean.getEmployeeEmailId(); 
			sPayerMailId = sPayerMailId + ","+ "appsupport@marsaocean.com";	
			sPayerMailId = sPayerMailId.replaceAll(",,", ",");
			
			String[] toEmailIds = sPayerMailId.split(",");
			email.setToEmailAddress(toEmailIds);
			email.setSubject(CustomerCode + "– SOA");
			//path +="/"+objSOACustomerBean.getPayerCode();
			
			path +="/"+ objSOACustomerBean.getPayerCode();
			File fc = new File(path);
			if (fc.exists()) {

			} else {
				fc.mkdirs();
			}
			String excelPath=path+"/SOACustomer.xls";
			StringBuffer sb = new StringBuffer();

			sb.append("<div style=\"width:100%\">Dear Customer, " + "<b>" 
					+ "</b>" + " </div><br>");
			
			sb.append("<div style=\"width:100%\">Please Find the attachment for updated SOA  " + "<b>" 
					+ "</b>" + " </div>");
			sb.append("<html><body>");
			sb.append("<table align='center' border='1' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Customer Name</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Credit Amt</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Credit days</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Total</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">0-15</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">16-30</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">31-45</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">46-60</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Abv 60</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Country</th>"
					 +"</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
				String sTrHtml = "<tr>";
				
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getPayerName()+ "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getPayerCreditLimit()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">"+ objSOACustomerBean.getCreditDays() + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getBalance()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getBelow15days()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays30()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays30to45()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays45to60()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays60andabove()) + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getPayerName()+ "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getPayerCreditLimit() + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">"+ objSOACustomerBean.getCreditDays() + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getBalance() + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getBelow15days() + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getDays30() + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getDays30to45() + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getDays45to60() + "</td>";
//				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getDays60andabove() + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getCountry() + "</td>";

				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;
		
			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");
			sb.append("</table><br>");
			
			sb.append("</body></html>");
			/*sb.append("<p style=\"width:100%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");
			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");*/

			email.setBodyHtml(sb.toString());
			 som = sb.toString();
			 
			 SOACustomerBean objSOA =  new SOACustomerBean();
				//System.out.println("payer" + objSOACustomerBean.getPayerCode() );
				//System.out.println("company" + objSOACustomerBean.getCompanyCodes());
				objSOA.setPayerCode(objSOACustomerBean.getPayerCode());
				objSOA.setCompanyCode(objSOACustomerBean.getCompanyCodes());
				//objChqDepoCollectionService.exportSOAconsolidatedReport(path,objSOA);
				List<SOACustomerBean> lSOAList = getSOAConsolidatedReport(objSOA);
			 
			 sb.append("<div style=\"width:100%\"><b>SOACustomer</b>" + "<b>" 
						+ "</b>" + " </div><br>");
				
				/*sb.append("<div style=\"width:100%\">Please Find the attachment for updated SOA  " + "<b>" 
						+ "</b>" + " </div><br><br>");*/
				sb.append("<html><body>");
				sb.append("<table align='center' border='1' style=\"width:100%;border: 1px solid #000;\">");
				sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Payer Code</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Payer Name</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Transaction No</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Transaction Date</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Total(USD)</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">TC Total</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Voyage</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">POL</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">POD</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Sailing Date</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Ageing Days</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Sector</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Country</th>"
						+ "<th style=\"padding: 15px; background-color: #19a9d5;\">WO No</th>"
						 +"</thead>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag1 = "";
				for(SOACustomerBean obj : lSOAList){
				
					String sTrHtml1 = "<tr>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getPayerCode()+ "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getPayerName() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">"+ obj.getTransactionNo() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getTransactionDate() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getBalanceAmount() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getTcAmount() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getVoyage() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getPol() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getPod() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getSailingDate() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getAgeInDays() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getService() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getLocation() + "</td>";
					sTrHtml1 += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + obj.getWo_no() + "</td>";

					sTrHtml1 += "</tr> ";
					trTag1 = trTag1 + sTrHtml1;
					
				}
				sb.append(trTag1);
				sb.append("</tbody>");
				sb.append("</table>");
				sb.append("</body>");
				sb.append("</table><br>");
				
				sb.append("</body></html>");
				sb.append("<p style=\"width:100%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
						+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");

				email.setBodyHtml(sb.toString());
				 som = sb.toString();
			 
			List<String> lFilePathList = new ArrayList<>();
			lFilePathList.add(excelPath);
			//MailUtility.sendMailMultipleAttachments(email,lFilePathList);
			
			
			//MailUtility.sendMail(email,excelPath);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return som;
		
		
	}
	
	

	@Autowired
	DebitNoteDAO objDebitNoteDAO;
	
	@Override
	public BunkerRateEmployeeBean getUserMail(String userId) {
		BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
		try {
			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userId },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

		} catch (DataAccessException e) {
		}
		return objEmployeeBean;
	}
	
	@Override
	public String getPayerMail(String payerId) {
		String sPayerMail = "";
		try {
			sPayerMail = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GETPAYERMAILID, new Object[] { payerId }, String.class);

		} catch (DataAccessException e) {
		}
		return sPayerMail;
	}



	@Override
	public List<SOACustomerBean> getSOAConsolidatedReport(SOACustomerBean objSOACustomerBean) {
		List<SOACustomerBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		try {
			   String dynamicQuery = "select * from vw_cheque_deposit_preview(?,?)";

               lSoaCustomerHdrDtlList = jdbcTemplate.query(dynamicQuery,
							new Object[] { objSOACustomerBean.getCompanyCode(),objSOACustomerBean.getPayerCode()},
							new BeanPropertyRowMapper<>(SOACustomerBean.class));
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
		}
	

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(String companyCodes) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if(userDetails.isAgent()){
				lCommonUtilityBean = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_PAYER_BASED_ON_AGENT,new Object[]{userId,companyCodes},
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}else{
				if (!"E285".equals(userId)) {
					lCommonUtilityBean = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY,new Object[]{companyCodes,companyCodes},
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				} else {
					lCommonUtilityBean = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_CUSTOMER_ONLY,new Object[]{companyCodes},
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				}
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}



	@Override
	public ChequeDepositCollectionResultBean getPayerBasedonCompany(String companycodes) {
		ChequeDepositCollectionResultBean resultBean = new ChequeDepositCollectionResultBean();
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (String sVesselCode : companycodes.split(",")) {
				if(userDetails.isAgent()){
					lCommonUtilityBean = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_PAYER_BASED_ON_AGENT,new Object[]{userId,sVesselCode},
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				}else{
					if (!"E285".equals(userId)) {
						lCommonUtilityBean = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY,new Object[]{sVesselCode,sVesselCode},
								new BeanPropertyRowMapper<>(CommonUtilityBean.class));
					} else {
						lCommonUtilityBean = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_CUSTOMER_ONLY,new Object[]{sVesselCode},
								new BeanPropertyRowMapper<>(CommonUtilityBean.class));
					}
				}


			}
			resultBean.setPayerList(lCommonUtilityBean);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}
	
	@Override	
	public List<ChequeDepositCollectionBean> getViewData(String invoiceNo) {		
		List<ChequeDepositCollectionBean> lChqDepoHdrList = new ArrayList<>();		
		try {				
			lChqDepoHdrList = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_VIEW_DATA,						
					new Object[] { invoiceNo},						
					new BeanPropertyRowMapper(ChequeDepositCollectionBean.class)); 		
			}catch (Exception e) {			
				e.printStackTrace();		
				}		
		return lChqDepoHdrList;	
		}
	
	@Override
	public List<CommonUtilityBean> getCountryList() {
		List<CommonUtilityBean> lCountryList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.getUserId().equalsIgnoreCase("E294") || userDetails.getUserId().equalsIgnoreCase("E1419")) {
				lCountryList = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_COUNTRY_LIST_for_E294,
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));				
			} else {
				lCountryList = jdbcTemplate.query(ChequeDepositCollectionQueryUtil.GET_COUNTRY_LIST,
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCountryList", e);
		}
		return lCountryList;
	}
	
	}




	
