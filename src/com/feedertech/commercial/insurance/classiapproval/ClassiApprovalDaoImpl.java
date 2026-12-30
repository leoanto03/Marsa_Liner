package com.feedertech.commercial.insurance.classiapproval;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.HMApproval.HMApprovalQueryUtil;
import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportDaoImpl;

@Repository
public class ClassiApprovalDaoImpl implements ClassiApprovalDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	@Autowired	
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public ClassiApprovalResultBean getClassiApprovalList(String year, String ownerType) {
		ClassiApprovalResultBean resultBean = new ClassiApprovalResultBean();
		List<ClassiApproval> insuraneClassiList = new ArrayList<ClassiApproval>();
		List<ClassiApproval> classOTList = new ArrayList<ClassiApproval>();
		List<ClassiApproval> classTList = new ArrayList<ClassiApproval>();
		try {
			/*year = jdbcTemplate.queryForObject(ClassiApprovalQueryUtil.SELECT_CURRENT_YEAR, String.class);
			year = "2016";*/
			insuraneClassiList = jdbcTemplate.query(ClassiApprovalQueryUtil.SELECT_CLASS_INSURANCE_TYPE_LIST, new BeanPropertyRowMapper<ClassiApproval>(ClassiApproval.class),
					year, year);
			classOTList = jdbcTemplate.query("select insur_class_ot_approv_dtl_id as classApprovalDtlId, insur_class_ot_approv_id as classApprovalId, insurance_type_id as insuranceTypeId, purchase_invoice_no as purchaseInvNo, to_char(class_date,'DD/MM/YYYY') as classDate, invoice_No as invoiceNo, class1_amount as class1Amount, class2_amount as class2Amount, status as status, instalment as instalment, premium as premium, period as period, vessel_name as vesselName, year as year from insur_class_OT_approv_dtl where year = ?", new BeanPropertyRowMapper<ClassiApproval>(ClassiApproval.class),year);
			classTList = jdbcTemplate.query("select insur_class_t_approv_dtl_id as classApprovalDtlId, insur_class_t_approv_id as classApprovalId, insurance_type_id as insuranceTypeId, purchase_invoice_no as purchaseInvNo, to_char(class_date,'DD/MM/YYYY') as classDate, invoice_No as invoiceNo, class3_amount as class3Amount, status as status, instalment as instalment, premium as premium, period as period, vessel_name as vesselName, year as year from insur_class_T_approv_dtl where year = ?", new BeanPropertyRowMapper<ClassiApproval>(ClassiApproval.class), year);
			resultBean.setInsuraneClassiList(insuraneClassiList);
			resultBean.setClassITDtlPeriodList(classOTList);
			resultBean.setClassTDtlPeriodList(classTList);
			resultBean.setYear(year);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ClassiApprovalResultBean getClassiPeriodList(String year, int period) {
		ClassiApprovalResultBean resultBean = new ClassiApprovalResultBean();
		List<ClassiApproval> classPeriodList = new ArrayList<ClassiApproval>();
		try {
			classPeriodList = jdbcTemplate.query(ClassiApprovalQueryUtil.SELECT_CLASS_PERIOD_LIST, new BeanPropertyRowMapper<ClassiApproval>(ClassiApproval.class), year, year,
					period, year, period, year);
			
			resultBean.setClassPeriodList(classPeriodList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public ClassiApprovalResultBean getClassBasedOnVslPeriod(String year, int period, String vessel) {
		ClassiApprovalResultBean resultBean = new ClassiApprovalResultBean();
		List<ClassiApproval> classPeriodList = new ArrayList<ClassiApproval>();
		try {
			classPeriodList = jdbcTemplate.query(ClassiApprovalQueryUtil.SELECT_CLASS_VSL_PERIOD_LIST, new BeanPropertyRowMapper<ClassiApproval>(ClassiApproval.class), year, vessel, year, vessel,
					period, year, period, year);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ClassiApprovalQueryUtil.GET_TOTAL_DTL_AMT, year,vessel);
			String otTotal = "0";
			String tTotal = "0";
			for (Map<String, Object> row : rows) {
				otTotal = ((String) row.get("otTotalDtlAmt"));
				tTotal = ((String) row.get("tTotalDtlAmt"));
			}
			classPeriodList.get(0).setOtTotalDtlAmt(otTotal);
			classPeriodList.get(0).settTotalDtlAmt(tTotal);
			
			
			resultBean.setClassPeriodList(classPeriodList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Transactional
	@SuppressWarnings("deprecation")
	@Override
	public ClassiApprovalResultBean saveClassPeriodList(classApprovalDtlBean resultBean) {
		ClassiApprovalResultBean objResultBean = new ClassiApprovalResultBean();
		Integer class1Id = null;
		Integer class2Id = null;
		try {
			try {
				class1Id = jdbcTemplate.queryForInt(ClassiApprovalQueryUtil.SELECT_CLASS_OT_APPROVAL_COUNT, resultBean.getPeriod(), resultBean.getYear());
			} catch (EmptyResultDataAccessException ex) {
			}
			;
			try {
				class2Id = jdbcTemplate.queryForInt(ClassiApprovalQueryUtil.SELECT_CLASS_T_APPROVAL_COUNT, resultBean.getPeriod(), resultBean.getYear());
			} catch (EmptyResultDataAccessException ex) {
			}
			;
			if (class1Id == null || class1Id == 0) {
				class1Id = jdbcTemplate.queryForInt(ClassiApprovalQueryUtil.INSERT_CLASS_OT_APPROVAL, resultBean.getPeriod(), resultBean.getYear());
			}
			if (class2Id == null || class2Id == 0) {
				class2Id = jdbcTemplate.queryForInt(ClassiApprovalQueryUtil.INSERT_CLASS_T_APPROVAL, resultBean.getPeriod(), resultBean.getYear());
			}
			if (class1Id != null && class1Id > 0 && class2Id != null && class2Id > 0) {
				for (ClassiApproval classApproval : resultBean.getClassPeriodList()) {
					Double class1Amount = null;
					Double class2Amount = null;
					Double class3Amount = null;
					if (classApproval.getClass1Amount() != null && !classApproval.getClass1Amount().trim().isEmpty()) {
						class1Amount = Double.parseDouble(classApproval.getClass1Amount().trim());
					}
					if (classApproval.getClass2Amount() != null && !classApproval.getClass2Amount().trim().isEmpty()) {
						class2Amount = Double.parseDouble(classApproval.getClass2Amount().trim());
					}
					if (classApproval.getClass3Amount() != null && !classApproval.getClass3Amount().trim().isEmpty()) {
						class3Amount = Double.parseDouble(classApproval.getClass3Amount().trim());
					}
					if (classApproval.getClassApprovalDtlId() != null && !classApproval.getClassApprovalDtlId().isEmpty() && classApproval.getStatus() != 1) {
						String[] insuranceApprovalId = classApproval.getClassApprovalDtlId().split(",");
						String[] flag = classApproval.getFlag().split(",");
						Integer oTApprId = null;
						Integer tApprId = null;
						if (flag[0].equals("OT")) {
							oTApprId = Integer.parseInt(insuranceApprovalId[0]);
							tApprId = Integer.parseInt(insuranceApprovalId[0]);//insuranceApprovalId[1]
						} else {
							oTApprId = Integer.parseInt(insuranceApprovalId[0]);//insuranceApprovalId[1]
							tApprId = Integer.parseInt(insuranceApprovalId[0]);
						}
						jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_OT_APPROVAL, classApproval.getClassDate(), classApproval.getInvoiceNo(), class1Amount,
								class2Amount, classApproval.getInstalment(), oTApprId);
						jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_T_APPROVAL, classApproval.getClassDate(), classApproval.getInvoiceNo(), class3Amount, classApproval.getInstalment(), tApprId);
					} else if(classApproval.getStatus() != 1){
						if (classApproval.getClassDate() != null || classApproval.getClass1Amount() != null || classApproval.getClass2Amount() != null
								|| classApproval.getInvoiceNo() != null || classApproval.getClass3Amount() != null) {
							String[] insuranceTypeId = classApproval.getInsuranceTypeId().split(",");
							String[] flag = classApproval.getIflag().split(",");
							Integer oTInsuId = null;
							Integer tInsuId = null;
							if (flag[0].equals("OT")) {
								oTInsuId = Integer.parseInt(insuranceTypeId[0]);
								tInsuId = Integer.parseInt(insuranceTypeId[0]);//Integer.parseInt(insuranceTypeId[1])
							} else {
								oTInsuId = Integer.parseInt(insuranceTypeId[0]);//Integer.parseInt(insuranceTypeId[1])
								tInsuId = Integer.parseInt(insuranceTypeId[0]);
							}
							Map<String, Object> classOTMap = new HashMap<String, Object>();
							classOTMap.put("classOtAppId", class1Id);
							classOTMap.put("insuTypeId", oTInsuId);
							classOTMap.put("classDate", classApproval.getClassDate());
							classOTMap.put("invoiceNo", classApproval.getInvoiceNo());
							classOTMap.put("class1Amount", class1Amount);
							classOTMap.put("class2Amount", class2Amount);
							classOTMap.put("instalment", classApproval.getInstalment());
							classOTMap.put("status", 0);
							classOTMap.put("vesselName", classApproval.getVesselName());
							classOTMap.put("period", classApproval.getPeriod());
							classOTMap.put("premium", classApproval.getClass1());
							classOTMap.put("year", resultBean.getYear());
							namedParameterJdbcTemplate.update(ClassiApprovalQueryUtil.INSERT_CLASS_OT_APPROVAL_DTL, classOTMap);

							Map<String, Object> classTMap = new HashMap<String, Object>();
							classTMap.put("classtAppId", class2Id);
							classTMap.put("insuTypeId", tInsuId);
							classTMap.put("classDate", classApproval.getClassDate());
							classTMap.put("invoiceNo", classApproval.getInvoiceNo());
							classTMap.put("class3Amount", class3Amount);
							classTMap.put("instalment", classApproval.getInstalment());
							classTMap.put("status", 0);
							classTMap.put("vesselName", classApproval.getVesselName());
							classTMap.put("period", classApproval.getPeriod());
							classTMap.put("premium", classApproval.getClass3());
							classTMap.put("year", resultBean.getYear());
							namedParameterJdbcTemplate.update(ClassiApprovalQueryUtil.INSERT_CLASS_T_APPROVAL_DTL, classTMap);
						}
					}
				}
			}
			objResultBean.setMessage("success");
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			objResultBean.setMessage("failure");
		}
		return objResultBean;
	}
	
	
	@Transactional
	@SuppressWarnings("deprecation")
	@Override
	public ClassiApprovalResultBean saveClass12Approval(classApprovalDtlBean resultBean) {
		ClassiApprovalResultBean objResultBean = new ClassiApprovalResultBean();
		Integer class1Id = null;
		Integer class2Id = null;
		try {
				for (ClassiApproval classApproval : resultBean.getClassPeriodList()) {
					Double class1Amount = null;
					Double class2Amount = null;
					if (classApproval.getClass1Amount() != null && !classApproval.getClass1Amount().trim().isEmpty()) {
						class1Amount = Double.parseDouble(classApproval.getClass1Amount().trim());
					}
					if (classApproval.getClass2Amount() != null && !classApproval.getClass2Amount().trim().isEmpty()) {
						class2Amount = Double.parseDouble(classApproval.getClass2Amount().trim());
					}
					if (classApproval.getClassApprovalDtlId() != null && !classApproval.getClassApprovalDtlId().isEmpty() && classApproval.getStatus() != 1) {
						String[] insuranceApprovalId = classApproval.getClassApprovalDtlId().split(",");
						String[] flag = classApproval.getFlag().split(",");
						Integer oTApprId = null;
						Integer tApprId = null;
						if (flag[0].equals("OT")) {
							oTApprId = Integer.parseInt(insuranceApprovalId[0]);
							tApprId = Integer.parseInt(insuranceApprovalId[0]);//insuranceApprovalId[1]
						} else {
							oTApprId = Integer.parseInt(insuranceApprovalId[0]);//insuranceApprovalId[1]
							tApprId = Integer.parseInt(insuranceApprovalId[0]);
						}
						jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_OT_APPROVAL, classApproval.getClassDate(), classApproval.getInvoiceNo(), class1Amount,
								class2Amount, classApproval.getInstalment(), oTApprId);
					}
				}
			
			objResultBean.setMessage("success");
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			objResultBean.setMessage("failure");
		}
		return objResultBean;
	}
	
	@Transactional
	@SuppressWarnings("deprecation")
	@Override
	public ClassiApprovalResultBean saveClass3Approval(classApprovalDtlBean resultBean) {
		ClassiApprovalResultBean objResultBean = new ClassiApprovalResultBean();
		Integer class1Id = null;
		Integer class2Id = null;
		try {
			
				for (ClassiApproval classApproval : resultBean.getClassPeriodList()) {
					Double class3Amount = null;
					if (classApproval.getClass3Amount() != null && !classApproval.getClass3Amount().trim().isEmpty()) {
						class3Amount = Double.parseDouble(classApproval.getClass3Amount().trim());
					}
					if (classApproval.getClassApprovalDtlId() != null && !classApproval.getClassApprovalDtlId().isEmpty() && classApproval.getStatus() != 1) {
						String[] insuranceApprovalId = classApproval.getClassApprovalDtlId().split(",");
						String[] flag = classApproval.getFlag().split(",");
						Integer oTApprId = null;
						Integer tApprId = null;
						if (flag[0].equals("OT")) {
							oTApprId = Integer.parseInt(insuranceApprovalId[0]);
							tApprId = Integer.parseInt(insuranceApprovalId[0]);//insuranceApprovalId[1]
						} else {
							oTApprId = Integer.parseInt(insuranceApprovalId[0]);//insuranceApprovalId[1]
							tApprId = Integer.parseInt(insuranceApprovalId[0]);
						}
						jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_T_APPROVAL, classApproval.getClassDate(), classApproval.getInvoiceNo(), class3Amount, classApproval.getInstalment(), tApprId);
					}
				}
			objResultBean.setMessage("success");
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			objResultBean.setMessage("failure");
		}
		return objResultBean;
	}
	

	@Transactional
	@Override
	public ClassiApprovalResultBean approveClassPeriodList(ClassiApprovalResultBean resultBean) {
		System.out.println("Approve");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		try {
			for(ClassiApproval classApproval : resultBean.getClassPeriodList()){
				Double class1Amount = null;
				Double class2Amount = null;
				Double class3Amount = null;
				if (classApproval.getClass1Amount() != null && !classApproval.getClass1Amount().trim().isEmpty()) {
					class1Amount = Double.parseDouble(classApproval.getClass1Amount().trim());
				}
				if (classApproval.getClass2Amount() != null && !classApproval.getClass2Amount().trim().isEmpty()) {
					class2Amount = Double.parseDouble(classApproval.getClass2Amount().trim());
				}
				if (classApproval.getClass3Amount() != null && !classApproval.getClass3Amount().trim().isEmpty()) {
					class3Amount = Double.parseDouble(classApproval.getClass3Amount().trim());
				}
				String[] insuranceApprovalId = classApproval.getClassApprovalDtlId().split(",");
				String[] flag = classApproval.getFlag().split(",");
				Integer oTApprId = null;
				Integer tApprId = null;
				String type = "";
				Double amount = 0.0;
				if (flag[0].equals("OT")) {
					oTApprId = Integer.parseInt(insuranceApprovalId[0]);
					tApprId = Integer.parseInt(insuranceApprovalId[0]);
					type = " Class I&II ";
					amount = class1Amount+class2Amount;
					
					jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_OT_APPROVE_STATUS, classApproval.getClassDate(), classApproval.getInvoiceNo(), class1Amount,
							class2Amount, resultBean.getApprovedBy(), oTApprId);
				} else {
					oTApprId = Integer.parseInt(insuranceApprovalId[0]);
					tApprId = Integer.parseInt(insuranceApprovalId[0]);
					type = " Class III ";
					amount = class3Amount;
					
					jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_T_APPROVE_STATUS, classApproval.getClassDate(), classApproval.getInvoiceNo(), class3Amount, resultBean.getApprovedBy(), tApprId);
				}
				
				
				
				
				//String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmWarRiskBroker}, String.class);
				String agentName = "";
				System.out.println(agentName);
				//String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
				String agentAcctCode = "";
				String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
				System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
				
				String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
				String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);
				
				classApproval.setInsuranceType(type);
				/*jdbcTemplate.update(HMApprovalQueryUtil.update_HM_APPROVAL_IV_DETAIL,new Object[]{sInvoice,classApproval.getId()  });*/
								
			 
				int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft_1,
						new Object[] {sInvoice,agentAcctCode,classApproval.getClassDate(),"USD",1,classApproval.getVesselName() + " - "+type+" invoices - " + classApproval.getClassDate(),
						amount,amount,"","C0002",
										AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId,"D"});
				
				
				int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
						new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,classApproval.getVesselName() + " - "+type+" invoices - " + classApproval.getClassDate(),"USD",1,
						amount,amount,
						AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,"C0002",sRefNo});
				
				if (flag[0].equals("OT")) {
					jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_OT_APPROVE_PIN, sInvoice , oTApprId);
				}else{
					jdbcTemplate.update(ClassiApprovalQueryUtil.UPDATE_CLASS_T_APPROVE_PIN, sInvoice , tApprId);
				}
				
				System.out.println(sInvoice); 
			}
			resultBean.setMessage("success");
			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	
	@Override
	public ClassiApproval sendMail(ClassiApproval classiApproval) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ClassiApproval objClassiApproval =new ClassiApproval();
		try {
			
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
			String[] insuranceApprovalId = classiApproval.getClassApprovalDtlId().split(",");
			String[] flag = classiApproval.getFlag().split(",");
			String insuranceType = "";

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
			if(flag[0].equals("OT")){
				insuranceType = "Class I&II ";
			}else{
				insuranceType = "Class III ";
			}

			sb.append("<html><body>");
			sb.append("<div>Dear " + " All " + ",</div>Good day<br><br>");

			sb.append("<div style=\"width:100%\">" + CommonUtil.returnEmptyForNull(classiApproval.getVesselName())  +" - "+insuranceType
					 + "</b> </div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Invoice No</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Due Date</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Quarter</th>");
			if(flag[0].equals("OT")){
				sb.append("<th style=\"padding: 10px; background-color: #19a9d5;\">Class I Amount</th>");
				sb.append("<th style=\"padding: 10px; background-color: #19a9d5;\">Class II Amount</th>");
			}else{
				sb.append("<th style=\"padding: 10px; background-color: #19a9d5;\">Class III Amount</th>");
			}
			
			
			sb.append("<th style=\"padding: 10px; background-color: #19a9d5;\">Supp inv no</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";

			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + classiApproval.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(classiApproval.getPurchaseInvNO()) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + classiApproval.getClassDate()	+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + classiApproval.getPeriod() + "</td>";
			if(flag[0].equals("OT")){
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + classiApproval.getClass1Amount()  + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + classiApproval.getClass2Amount()  + "</td>";
			}else{
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + classiApproval.getClass3Amount()  + "</td>";
			}
			
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + classiApproval.getInvoiceNo()   + "</td>";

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
			email.setSubject(CommonUtil.returnEmptyForNull(classiApproval.getVesselName()) + " - "+ insuranceType + " - "+classiApproval.getPeriod());

			try {
				MailUtility.sendMail(email, path);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			objClassiApproval.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objClassiApproval;
	}
	
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	@Override
	public void insertUploadData(List<classApprovalDtlBean> hmlist) {
		// TODO Auto-generated method stub
		
	}
}
