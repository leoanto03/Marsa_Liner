package com.feedertech.commercial.insurance.lohapproval;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.HMApproval.HMApprovalQueryUtil;
import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportDaoImpl;

@Repository
public class LohApprovalDaoImpl implements LohApprovalDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired	
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public LohApprovalResultBean getLohList(String year, String ownerType) {
		LohApprovalResultBean resultBean = new LohApprovalResultBean();
		List<LohApproval> insuraneLohList = new ArrayList<LohApproval>();
		List<LohApprovalDtl> lohApprovedDtlList = new ArrayList<LohApprovalDtl>();
		try {
			//year = jdbcTemplate.queryForObject(ClassiApprovalQueryUtil.SELECT_CURRENT_YEAR, String.class);
			//year = "2016";
			System.out.println("year :"+year);
			
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			
			insuraneLohList = jdbcTemplate.query(LohApprovalQueryUtil.SELECT_LOH_INSURANCE_TYPE_LIST, new BeanPropertyRowMapper<LohApproval>(LohApproval.class), year);
			lohApprovedDtlList = jdbcTemplate.query(LohApprovalQueryUtil.SELECT_LOH_INSURANCE_TYPE_DTL_LIST, new BeanPropertyRowMapper<LohApprovalDtl>(LohApprovalDtl.class), year);
			resultBean.setInsuraneLohList(insuraneLohList);
			resultBean.setLohAprdDetailList(lohApprovedDtlList);
			resultBean.setYear(year);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public LohApprovalResultBean getLohPeriodList(String year, int period) {
		LohApprovalResultBean resultBean = new LohApprovalResultBean();
		List<LohApprovalDtl> lohPeriodList = new ArrayList<LohApprovalDtl>();
		List<LohApprovalDtl> lohApprovedDtlList = new ArrayList<LohApprovalDtl>();
		try {
			//
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			
			lohApprovedDtlList = jdbcTemplate.query(LohApprovalQueryUtil.SELECT_LOH_INSURANCE_TYPE_DTL_LIST, new BeanPropertyRowMapper<LohApprovalDtl>(LohApprovalDtl.class), year);
			lohPeriodList = jdbcTemplate.query(LohApprovalQueryUtil.SELECT_LOH_PERIOD_LIST, new BeanPropertyRowMapper<LohApprovalDtl>(LohApprovalDtl.class), year, period, year);
			resultBean.setLohPeriodList(lohPeriodList);
			resultBean.setLohAprdDetailList(lohApprovedDtlList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public LohApprovalResultBean getLohVslPeriodList(String year, int period,String vessel) {
		LohApprovalResultBean resultBean = new LohApprovalResultBean();
		List<LohApprovalDtl> lohPeriodList = new ArrayList<LohApprovalDtl>();
		try {
			lohPeriodList = jdbcTemplate.query(LohApprovalQueryUtil.SELECT_LOH_VSL_PERIOD_LIST, new BeanPropertyRowMapper<LohApprovalDtl>(LohApprovalDtl.class), year, vessel, period, year);
			String totalDtlAmt = jdbcTemplate.queryForObject(LohApprovalQueryUtil.GET_TOTAL_AMT_DTL,new Object[]{period,year,vessel},String.class);
			lohPeriodList.get(0).setTotalDtlAmt(totalDtlAmt);
			resultBean.setLohPeriodList(lohPeriodList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public LohApprovalResultBean saveLohDetailList(LohApproval lohApproval) {
		LohApprovalResultBean resultBean = new LohApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Integer lohAppId = null;
			try{
				lohAppId = jdbcTemplate.queryForInt(LohApprovalQueryUtil.COUNT_LOH, lohApproval.getPeriod(), lohApproval.getYear());
			}catch(EmptyResultDataAccessException ex){}
			System.out.println(lohApproval.getPeriod());
			if (lohAppId == null || lohAppId==0) {
				lohAppId = jdbcTemplate.queryForInt(LohApprovalQueryUtil.INSERT_LOH_APPROVE, lohApproval.getPeriod(), lohApproval.getYear());
			} 
				for (LohApprovalDtl lohApprovalDtl : lohApproval.getLohDetailList()) {
					if(lohApprovalDtl.isSelect()){
						/*if (lohApprovalDtl.getLohApprovalDtlId() != null) {
							jdbcTemplate.update(LohApprovalQueryUtil.UPDATE_LOH_APPROVE_DTL, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getLohDate(),
									lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(), lohApprovalDtl.getLohApprovalDtlId());
							System.out.println("UPDATE_LOH_APPROVE_DTL");
						} else {*/
							if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
								jdbcTemplate.update(LohApprovalQueryUtil.INSERT_LOH_APPROVE_DTL, lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getLohDate(),
										lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(),lohApprovalDtl.getQuarter(),lohApprovalDtl.getInstalment());
								System.out.println("INSERT_LOH_APPROVE_DTL");
							//}
						}
						
						System.out.println("SAVE");
					}						
				}
			

			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	
	@Override
	public LohApprovalResultBean editLohDetailList(LohApproval lohApproval) {
		LohApprovalResultBean resultBean = new LohApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Integer lohAppId = null;

				for (LohApprovalDtl lohApprovalDtl : lohApproval.getLohDetailList()) {
							if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
								jdbcTemplate.update(LohApprovalQueryUtil.UPDATE_LOH_APPROVE_DTL, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getLohDate(),
										lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(), lohApprovalDtl.getLohApprovalDtlId());
								System.out.println("UPDATE_LOH_APPROVE_DTL");
						}
				}
			

			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public LohApprovalResultBean approveLohDetailList(LohApprovalResultBean resultBean) {
		try{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		
		for (LohApprovalDtl lohApprovalDtl : resultBean.getLohDetailList()) {
			//String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmIVBroker}, String.class);
			//System.out.println(agentName);
			//String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
			String agentAcctCode = "";
			String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
			System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
			//String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
		//	String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);		
			String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
			String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);
			
			int iTempUD = jdbcTemplate.update(LohApprovalQueryUtil.UPDATE_LOH_APPROVE_STATUS, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getLohDate(),
					lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(), userDetails.getUserId(), lohApprovalDtl.getVesselName(),sInvoice, lohApprovalDtl.getLohApprovalDtlId());
			if(iTempUD > 0){
				int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft_1,
						new Object[] {sInvoice,agentAcctCode,lohApprovalDtl.getLohDate(),"USD",1,lohApprovalDtl.getVesselName() + " - LOH invoices",
										lohApprovalDtl.getAmount(),lohApprovalDtl.getAmount(),"",userDetails.getCompanyCode(),
										AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId,"D"});
				
				
				int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
						new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,lohApprovalDtl.getVesselName() + " - LOH invoices" ,"USD",1,
						lohApprovalDtl.getAmount(),lohApprovalDtl.getAmount(),
						AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,"C0002",sRefNo});
			}
				
			 
			System.out.println(sInvoice);
		}
	} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		resultBean.setMessage("failure");
	}
		return resultBean;
	}
	
	@Override
	public LohApprovalDtl sendMail(LohApprovalDtl lohApprovalDtl) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		LohApprovalDtl objLohApprovalDtl =new LohApprovalDtl();
		try {
			 
			
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<BunkerRateEmployeeBean>(BunkerRateEmployeeBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = "appsupport@marsaocean.com";
			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			System.out.println("fromEmailId :" + fromEmailId);
			email.setToEmailAddress(toMailAddress);
			String toCCMailIds = "appsupport@marsaocean.com";
			String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			 email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + " All " + ",</div>Good day<br><br>");

			sb.append("<div style=\"width:100%\">" + CommonUtil.returnEmptyForNull(lohApprovalDtl.getVesselName())  +" - "+"LOH Insurance"
					 + "</b> </div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Invoice No</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Due Date</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Quarter</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">instalment</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Supp inv no</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
System.out.println(lohApprovalDtl.getVesselName() + " "+lohApprovalDtl.getLohDate()+ " "+lohApprovalDtl.getQuarter()+ " "+lohApprovalDtl.getAmount()+ " "+lohApprovalDtl.getInstalment()+ " "+lohApprovalDtl.getInvoiceNo()+ " "+"LOH Insurance");
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + lohApprovalDtl.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(lohApprovalDtl.getPurchaseInvNO()) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getLohDate()	+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getQuarter() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getAmount()  + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getInstalment() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getInvoiceNo()   + "</td>";

			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "<br>F: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");

			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(lohApprovalDtl.getVesselName()) + " - "+ "LOH Insurance" + " - "+lohApprovalDtl.getQuarter());

			try {
				//MailUtility.sendMail(email, path);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			objLohApprovalDtl.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objLohApprovalDtl;
	}
	
	
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}
	
	
	
}
