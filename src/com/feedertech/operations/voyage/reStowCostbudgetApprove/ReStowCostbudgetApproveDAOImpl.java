package com.feedertech.operations.voyage.reStowCostbudgetApprove;

import java.math.BigDecimal;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCostingOptimized.BunkerConsumptionBean;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingQueryUtilOptmzd;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingResultBeanOptmzd;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;
import com.feedertech.operations.dangerousGoods.DangerousGoodsQueryUtill;
import com.feedertech.operations.dangerousGoods.DangerousGoodsResultBean;
import com.feedertech.operations.voyage.miscellaneousApprove.MiscellaneousApproveBean;
import com.feedertech.operations.voyage.miscellaneousApprove.MiscellaneousApproveQueryUtil;
import com.feedertech.operations.voyage.miscellaneousApprove.MiscellaneousApproveResultBean;

@Repository
public class ReStowCostbudgetApproveDAOImpl implements ReStowCostbudgetApproveDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<ReStowCostbudgetApproveBean> getreStowCosttariffrate(ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean) {
		List<ReStowCostbudgetApproveBean> ReStowCostbudgetApproveBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String[] parts = objReStowCostbudgetApproveBean.getPortCode().split("-");

			// Extract the individual components
			String PortSeq1 = parts[0];
			String Port = parts[1];
			String sailingdateStr = "";
			String getValidPortList = "";

			int PortSeq = Integer.parseInt(PortSeq1); // Convert String to int

//			List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE_PRIDE2215, new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });
//			for (Map row : sailingDtRow) {
//				sailingdateStr = String.valueOf(row.get("SAILING_DT"));
//			}
//			
//			List<Map<String, Object>> sailingDtRow1 = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
//					new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });
//			for (Map row1 : sailingDtRow1) {
//				sailingdateStr = String.valueOf(row1.get("SAILING_DT"));
//			}

//			List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(
//					DisbursementAccountingQueryUtil.GET_SAILING_DATE_PRIDE2215,
//					new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });
//
//			if (!sailingDtRow.isEmpty()) { // Check if the first list has data
//				for (Map<String, Object> row : sailingDtRow) {
//					sailingdateStr = String.valueOf(row.get("SAILING_DT"));
//				}
//			} else if () { // If first list is empty, check the second list
//				List<Map<String, Object>> sailingDtRow1 = jdbcTemplate.queryForList(
//						DisbursementAccountingQueryUtil.GET_SAILING_DATE,
//						new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });
//
//				for (Map<String, Object> row1 : sailingDtRow1) {
//					sailingdateStr = String.valueOf(row1.get("SAILING_DT"));
//				}
//			}else {
//				List<Map<String, Object>> sailingDtRow1 = jdbcTemplate.queryForList(
//						ReStowCostbudgetApproveQueryUtil.GET_SAILING_DATE_POD,
//						new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });
//
//				for (Map<String, Object> row1 : sailingDtRow1) {
//					sailingdateStr = String.valueOf(row1.get("SAILING_DT"));
//				}
//			}

			getValidPortList = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_VALID_PORT_LIST,
					String.class);

			List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(
					DisbursementAccountingQueryUtil.GET_SAILING_DATE_PRIDE2215,
					new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });

			if (!sailingDtRow.isEmpty()) {
				// If first list has data, retrieve the sailing date
				sailingdateStr = String.valueOf(sailingDtRow.get(0).get("SAILING_DT"));
			} else {
				List<Map<String, Object>> sailingDtRow1 = jdbcTemplate.queryForList(
						DisbursementAccountingQueryUtil.GET_SAILING_DATE,
						new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });

				if (!sailingDtRow1.isEmpty()) {
					// If second list has data, retrieve the sailing date
					sailingdateStr = String.valueOf(sailingDtRow1.get(0).get("SAILING_DT"));
				} else {
					// If both previous lists are empty, check the third one
					List<Map<String, Object>> sailingDtRow2 = jdbcTemplate.queryForList(
							ReStowCostbudgetApproveQueryUtil.GET_SAILING_DATE_POD,
							new Object[] { objReStowCostbudgetApproveBean.getVoyageCode().trim(), Port, PortSeq });

					if (!sailingDtRow2.isEmpty()) {
						sailingdateStr = String.valueOf(sailingDtRow2.get(0).get("SAILING_DT"));
					}
				}
			}

			// Convert to yyyy-MM-dd format
			SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
			java.util.Date parsedDate = null;
//			try {
//				parsedDate = inputFormat.parse(sailingdateStr);
//			} catch (ParseException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			Date sailingDate = new Date(parsedDate.getTime()); // Convert to SQL Date

			if (sailingdateStr != null && !sailingdateStr.trim().isEmpty()) {
				try {
					parsedDate = inputFormat.parse(sailingdateStr);
				} catch (ParseException e) {
					e.printStackTrace(); // Log the error properly
				}
			}

			// If parsedDate is null, sailingDate remains null, avoiding errors
			Date sailingDate = (parsedDate != null) ? new Date(parsedDate.getTime()) : null;

			// Checking if the extracted port exists in the validPortList
			boolean statusCheck = getValidPortList.contains(Port);

			if (statusCheck) {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(
						ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_COST_TARIFF_LADEN_EMPTY,
						new Object[] { Port.trim(), sailingDate });
				for (Map row : rows) {
					ReStowCostbudgetApproveBean bean = new ReStowCostbudgetApproveBean();
					
					bean.setViaQuay20rateLaden(getDoubleValue(row.get("m20")));
					bean.setViaQuay20rateEmpty(getDoubleValue(row.get("m40")));
					
					bean.setViaQuay40rateLaden(getDoubleValue(row.get("m45")));
					bean.setViaQuay40rateEmpty(getDoubleValue(row.get("d20")));
					
					bean.setViaQuay45rateLaden(getDoubleValue(row.get("d40")));
					bean.setViaQuay45rateEmpty(getDoubleValue(row.get("d45")));

					bean.setOog20rateLaden(getDoubleValue(row.get("r20")));
					bean.setOog20rateEmpty(getDoubleValue(row.get("r40")));
					
					bean.setOog40rateLaden(getDoubleValue(row.get("oog20")));
					bean.setOog40rateEmpty(getDoubleValue(row.get("oog40")));
					
					bean.setOog45rateLaden(getDoubleValue(row.get("imco_20")));
					bean.setOog45rateEmpty(getDoubleValue(row.get("imco_40")));
					
					bean.setOnBoard20rateLaden(getDoubleValue(row.get("flexi_20")));
					bean.setOnBoard20rateEmpty(getDoubleValue(row.get("flexi_40")));
					
					bean.setOnBoard40rateLaden(getDoubleValue(row.get("di20")));
					bean.setOnBoard40rateEmpty(getDoubleValue(row.get("di40")));

					bean.setOnBoard45rateLaden(getDoubleValue(row.get("mi20")));
					bean.setOnBoard45rateEmpty(getDoubleValue(row.get("mi40")));

					boolean isDataAvailable = !row.isEmpty();

					if (isDataAvailable) {
						bean.setIstarifflistflag(true);
					} else {
						bean.setIstarifflistflag(false);
					}

					ReStowCostbudgetApproveBean.add(bean);
				}

			} else {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(
						ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_COST_TARIFF,
						new Object[] { Port.trim(), sailingDate });
				for (Map row : rows) {
					ReStowCostbudgetApproveBean bean = new ReStowCostbudgetApproveBean();
					bean.setViaQuay20rate(getDoubleValue(row.get("m20")));
					bean.setViaQuay40rate(getDoubleValue(row.get("m40")));
					bean.setViaQuay45rate(getDoubleValue(row.get("m45")));

					bean.setOog20rate(getDoubleValue(row.get("d20")));
					bean.setOog40rate(getDoubleValue(row.get("d40")));
					bean.setOog45rate(getDoubleValue(row.get("d45")));

					bean.setOnBoard20rate(getDoubleValue(row.get("r20")));
					bean.setOnBoard40rate(getDoubleValue(row.get("r40")));
					bean.setOnBoard45rate(getDoubleValue(row.get("oog20")));

					boolean isDataAvailable = !row.isEmpty();

					if (isDataAvailable) {
						bean.setIstarifflistflag(true);
					} else {
						bean.setIstarifflistflag(false);
					}

					ReStowCostbudgetApproveBean.add(bean);
				}

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return ReStowCostbudgetApproveBean;
	}
	
	// Utility method to handle BigDecimal conversion
	private static Double getDoubleValue(Object value) {
	    if (value instanceof BigDecimal) {
	        return ((BigDecimal) value).doubleValue(); // Convert BigDecimal to Double
	    } else if (value instanceof Number) {
	        return ((Number) value).doubleValue(); // Handle other number types
	    } else {
	        return null; // Return null if it's not a valid number
	    }
	}

	@Override
	public ReStowCostbudgetApproveResultBean savereStowCostbudgetApprove( ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request) throws Exception {
		ReStowCostbudgetApproveResultBean objReStowCostbudgetApproveResultBean = new ReStowCostbudgetApproveResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String ReStowCostNo = "";
		Integer approvedCount = 0;
		try {
			int firstLevelApprovedCount = 0, firstLevelNonApprovedCount = 0, firstLevelRejectCount = 0;
			
			// Join list elements into a comma-separated string
			String chargeTypeString = String.join(",", objReStowCostbudgetApproveBean.getChargeType());
			
			String chargeTypeStringQuery = "%" + chargeTypeString + "%";
			
			firstLevelApprovedCount = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_EXPENSE_FIRST_LEVEL_APPROVED_COUNT,
					new Object[] { objReStowCostbudgetApproveBean.getVesselCode(), objReStowCostbudgetApproveBean.getVoyageCode(),
							objReStowCostbudgetApproveBean.getPortCode().split("-")[1], objReStowCostbudgetApproveBean.getPortCode().split("-")[0],
							objReStowCostbudgetApproveBean.getExpenseCode(),chargeTypeStringQuery },
					Integer.class);
			firstLevelNonApprovedCount = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_EXPENSE_FIRST_LEVEL_NON_APPROVED_COUNT,
					new Object[] { objReStowCostbudgetApproveBean.getVesselCode(), objReStowCostbudgetApproveBean.getVoyageCode(),
							objReStowCostbudgetApproveBean.getPortCode().split("-")[1], objReStowCostbudgetApproveBean.getPortCode().split("-")[0],
							objReStowCostbudgetApproveBean.getExpenseCode(),chargeTypeStringQuery },
					Integer.class);
			
			firstLevelRejectCount = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_FIRST_LEVEL_REJECTED_COUNT,
					new Object[] { objReStowCostbudgetApproveBean.getVoyageCode(), objReStowCostbudgetApproveBean.getPortCode().split("-")[1],
							objReStowCostbudgetApproveBean.getPortCode().split("-")[0], objReStowCostbudgetApproveBean.getExpenseCode(),chargeTypeStringQuery },
					Integer.class);
			 if (firstLevelApprovedCount > 0) {
				approvedCount = 1;
			} else if (firstLevelNonApprovedCount > 0 && firstLevelRejectCount == 0) {
				approvedCount = 1;
			}
			if (approvedCount == 0) {
				ReStowCostNo = generateReStowCostNumber();

				String getValidPortList = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_VALID_PORT_LIST,
						String.class);
				// Checking if the extracted port exists in the validPortList
				boolean statusCheck = getValidPortList.contains(objReStowCostbudgetApproveBean.getPortCode().split("-")[1]);
				
				String comOptRemarks = objReStowCostbudgetApproveBean.isComOptcheckflag()
						? objReStowCostbudgetApproveBean.getComOptremarks()
						: "";

				String stabReqRemarks = objReStowCostbudgetApproveBean.isStabReqcheckflag()
						? objReStowCostbudgetApproveBean.getStabReqremarks()
						: "";

				String planMisRemarks = objReStowCostbudgetApproveBean.isPlanMischeckflag()
						? objReStowCostbudgetApproveBean.getPlanMisremarks()
						: "";

				objReStowCostbudgetApproveBean.setComOptremarks(comOptRemarks);
				objReStowCostbudgetApproveBean.setStabReqremarks(stabReqRemarks);
				objReStowCostbudgetApproveBean.setPlanMisremarks(planMisRemarks);
				
				if (statusCheck) {
					
				jdbcTemplate.update(ReStowCostbudgetApproveQueryUtil.SAVE_RESTOWCOST_APPROVE_LADEN_IMPORT, new Object[] {
						ReStowCostNo, 
						objReStowCostbudgetApproveBean.getVesselCode(),
						objReStowCostbudgetApproveBean.getVoyageCode(),
						objReStowCostbudgetApproveBean.getPortCode().split("-")[1],
						objReStowCostbudgetApproveBean.getPortCode().split("-")[0],
						objReStowCostbudgetApproveBean.getExpenseCode(), 
						chargeTypeString,
						objReStowCostbudgetApproveBean.getBcAmount(),
						objReStowCostbudgetApproveBean.getBcAmountEx(),
						
						objReStowCostbudgetApproveBean.getViaQuay20ExamountLaden(),
						objReStowCostbudgetApproveBean.getViaQuay20rateLaden(),
						objReStowCostbudgetApproveBean.getViaQuay20ExamountEmpty(),
						objReStowCostbudgetApproveBean.getViaQuay20rateEmpty(),
						objReStowCostbudgetApproveBean.getViaQuay40ExamountLaden(),
						objReStowCostbudgetApproveBean.getViaQuay40rateLaden(),
						objReStowCostbudgetApproveBean.getViaQuay40ExamountEmpty(),
						objReStowCostbudgetApproveBean.getViaQuay40rateEmpty(),
						objReStowCostbudgetApproveBean.getViaQuay45ExamountLaden(),
						objReStowCostbudgetApproveBean.getViaQuay45rateLaden(),
						objReStowCostbudgetApproveBean.getViaQuay45ExamountEmpty(),
						objReStowCostbudgetApproveBean.getViaQuay45rateEmpty(), 
						
						objReStowCostbudgetApproveBean.getOog20ExamountLaden(),
						objReStowCostbudgetApproveBean.getOog20rateLaden(),
						objReStowCostbudgetApproveBean.getOog20ExamountEmpty(),
						objReStowCostbudgetApproveBean.getOog20rateEmpty(),
						objReStowCostbudgetApproveBean.getOog40ExamountLaden(),
						objReStowCostbudgetApproveBean.getOog40rateLaden(),
						objReStowCostbudgetApproveBean.getOog40ExamountEmpty(),
						objReStowCostbudgetApproveBean.getOog40rateEmpty(),
						objReStowCostbudgetApproveBean.getOog45ExamountLaden(),
						objReStowCostbudgetApproveBean.getOog45rateLaden(),
						objReStowCostbudgetApproveBean.getOog45ExamountEmpty(),
						objReStowCostbudgetApproveBean.getOog45rateEmpty(),
						
						objReStowCostbudgetApproveBean.getOnBoard20ExamountLaden(),
						objReStowCostbudgetApproveBean.getOnBoard20rateLaden(),
						objReStowCostbudgetApproveBean.getOnBoard20ExamountEmpty(),
						objReStowCostbudgetApproveBean.getOnBoard20rateEmpty(),
						objReStowCostbudgetApproveBean.getOnBoard40ExamountLaden(),
						objReStowCostbudgetApproveBean.getOnBoard40rateLaden(),
						objReStowCostbudgetApproveBean.getOnBoard40ExamountEmpty(),
						objReStowCostbudgetApproveBean.getOnBoard40rateEmpty(),
						objReStowCostbudgetApproveBean.getOnBoard45ExamountLaden(),
						objReStowCostbudgetApproveBean.getOnBoard45rateLaden(),
						objReStowCostbudgetApproveBean.getOnBoard45ExamountEmpty(),
						objReStowCostbudgetApproveBean.getOnBoard45rateEmpty(),
						
						objReStowCostbudgetApproveBean.getReeferPluginExamount(),
						objReStowCostbudgetApproveBean.getReeferPluginrate(),
						objReStowCostbudgetApproveBean.isGstcheckflag(),
						objReStowCostbudgetApproveBean.getGstPercentage(),
						objReStowCostbudgetApproveBean.getGstPercentageExamount(),
						objReStowCostbudgetApproveBean.isIstarifflistflag(), 
						objReStowCostbudgetApproveBean.isPortvalidLnEn(),
						
						objReStowCostbudgetApproveBean.isComOptcheckflag(),
						objReStowCostbudgetApproveBean.isStabReqcheckflag(),
						objReStowCostbudgetApproveBean.isPlanMischeckflag(),
						objReStowCostbudgetApproveBean.getComOptremarks(),
						objReStowCostbudgetApproveBean.getStabReqremarks(),
						objReStowCostbudgetApproveBean.getPlanMisremarks(),
						
						userDetails.getUserId() });

				objReStowCostbudgetApproveResultBean.setSuccess(true);
				objReStowCostbudgetApproveResultBean.setReStowCostNo(ReStowCostNo);
				
				}else {
				
				jdbcTemplate.update(ReStowCostbudgetApproveQueryUtil.SAVE_RESTOWCOST_APPROVE, new Object[] {
						ReStowCostNo, 
						objReStowCostbudgetApproveBean.getVesselCode(),
						objReStowCostbudgetApproveBean.getVoyageCode(),
						objReStowCostbudgetApproveBean.getPortCode().split("-")[1],
						objReStowCostbudgetApproveBean.getPortCode().split("-")[0],
						objReStowCostbudgetApproveBean.getExpenseCode(), 
						chargeTypeString,
						objReStowCostbudgetApproveBean.getBcAmount(),
						objReStowCostbudgetApproveBean.getBcAmountEx(),
						objReStowCostbudgetApproveBean.getViaQuay20Examount(),
						objReStowCostbudgetApproveBean.getViaQuay20rate(),
						objReStowCostbudgetApproveBean.getViaQuay40Examount(),
						objReStowCostbudgetApproveBean.getViaQuay40rate(),
						objReStowCostbudgetApproveBean.getViaQuay45Examount(),
						objReStowCostbudgetApproveBean.getViaQuay45rate(), 
						
						objReStowCostbudgetApproveBean.getOog20Examount(),
						objReStowCostbudgetApproveBean.getOog20rate(),
						objReStowCostbudgetApproveBean.getOog40Examount(),
						objReStowCostbudgetApproveBean.getOog40rate(),
						objReStowCostbudgetApproveBean.getOog45Examount(),
						objReStowCostbudgetApproveBean.getOog45rate(),
						
						objReStowCostbudgetApproveBean.getOnBoard20Examount(),
						objReStowCostbudgetApproveBean.getOnBoard20rate(),
						objReStowCostbudgetApproveBean.getOnBoard40Examount(),
						objReStowCostbudgetApproveBean.getOnBoard40rate(),
						objReStowCostbudgetApproveBean.getOnBoard45Examount(),
						objReStowCostbudgetApproveBean.getOnBoard45rate(),
						
						objReStowCostbudgetApproveBean.getReeferPluginExamount(),
						objReStowCostbudgetApproveBean.getReeferPluginrate(),
						
						objReStowCostbudgetApproveBean.isGstcheckflag(),
						objReStowCostbudgetApproveBean.getGstPercentage(),
						objReStowCostbudgetApproveBean.getGstPercentageExamount(),
						objReStowCostbudgetApproveBean.isIstarifflistflag(), 
						objReStowCostbudgetApproveBean.isPortvalidLnEn(),
						
						objReStowCostbudgetApproveBean.isComOptcheckflag(),
						objReStowCostbudgetApproveBean.isStabReqcheckflag(),
						objReStowCostbudgetApproveBean.isPlanMischeckflag(),
						objReStowCostbudgetApproveBean.getComOptremarks(),
						objReStowCostbudgetApproveBean.getStabReqremarks(),
						objReStowCostbudgetApproveBean.getPlanMisremarks(),
						
						userDetails.getUserId() });

				objReStowCostbudgetApproveResultBean.setSuccess(true);
				objReStowCostbudgetApproveResultBean.setReStowCostNo(ReStowCostNo);
				
				}
				
				String url = "", approve = "Approve";
				Email email = new Email();
				String sFromAddress = userDetails.getEmail();
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = { "appsupport@marsaocean.com" };
				email.setToEmailAddress(toEmailIds);
				String[] ccMails = { "support@paragondynamics.in", "appsupport@marsaocean.com" };
				email.setCcEmailAddress(ccMails);
				email.setSubject("Re-Stow Cost Approve - Waiting for HOD Approval - " + ReStowCostNo);
				StringBuffer sb1 = new StringBuffer();
				sb1.append("<html><body>");
				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/operations/voyage/reStowCostbudgetapprove/view?reStowCostNo=" + ReStowCostNo;
				Date date = new Date();
				sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Re-Stow Cost Approve Details (Waiting for HOD Approval) </b></FONT></td></tr></TABLE><br> ");
				sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getVesselCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getVoyageCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getPortCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Re-Stow Charges	Type</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + chargeTypeString + "</font></TD></TR>");
//				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>TC Amount</font></TD>"
//						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getTcAmount() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getBcAmount() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted By</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted Date & Time</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
				
				if (objReStowCostbudgetApproveBean.isComOptcheckflag()) {
					sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Commercial Optimization Remarks</font></TD>"
							+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + comOptRemarks + "</font></TD></TR>");
				}

				if (objReStowCostbudgetApproveBean.isStabReqcheckflag()) {
					sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Stability requirement Remarks</font></TD>"
							+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + stabReqRemarks + "</font></TD></TR>");
				}

				if (objReStowCostbudgetApproveBean.isPlanMischeckflag()) {
					sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Planner mistake / Others Remarks</font></TD>"
							+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + planMisRemarks + "</font></TD></TR>");
				}
				
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>HOD Approve</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <a href=\"" + url
						+ "\" style=\"background-color: #4CAF50; border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\">"
						+ approve + "</a></TD></TR>");
				sb1.append("</table>");
				sb1.append("</body></html>");
				email.setBodyHtml(sb1.toString());
				try {
					MailUtility.sendMail(email, "");
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {
				objReStowCostbudgetApproveResultBean.setMessage("The Same Expense Details Already Saved!!!");
				objReStowCostbudgetApproveResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objReStowCostbudgetApproveResultBean;
	}
	
	private String generateReStowCostNumber() {
		String reStowCostNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {
			String query1 = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_CURRENT_YEAR, new Object[] {}, String.class);
			sCurrentYear = query1.substring(2);
			sJVYearWithLike = "RSTC" + sCurrentYear + "%";
			sJVYear = "RSTC" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReStowCostbudgetApproveQueryUtil.AUTO_GEN_RSTC_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
			for (Map row : rows) {
				reStowCostNo = (String) row.get("reStowCost_no");
				System.out.println("ReStowCost Number:" + reStowCostNo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reStowCostNo;
	}

	@Override
	public void insertFiles(String quotation, String originalFilename, String filepath) {
		try {
			jdbcTemplate.update(ReStowCostbudgetApproveQueryUtil.INSERT_FILES, new Object[] { quotation, originalFilename, filepath });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}

	@Override
	public ReStowCostbudgetApproveBean getReStowCostView(String reStowCostNo) {
		ReStowCostbudgetApproveBean bean = new ReStowCostbudgetApproveBean();
		List<ReStowCostbudgetApproveBean> ObjReStowCostbudgetApproveBean = new ArrayList<>();
		List<ReStowCostbudgetApproveBean> fileList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_COST_VIEW, new Object[] { reStowCostNo });
			
			for (Map row : rows) {
				ReStowCostbudgetApproveBean bean1 = new ReStowCostbudgetApproveBean();
				
				bean1.setVesselCode((String) row.get("vesselCode"));
				bean1.setVoyageCode((String) row.get("voyageCode"));
				bean1.setPortCode((String) row.get("portCode"));
				bean1.setExpenseCode((String) row.get("expenseCode"));
				bean1.setBcAmount(getDoubleValue(row.get("bcAmount")));
				bean1.setBcAmountEx(getDoubleValue(row.get("bcamountex")));
				
				String changesLevelStr = (String) row.get("chargeType");
				if (changesLevelStr != null && !changesLevelStr.isEmpty()) {
					bean1.setChargeType(Arrays.asList(changesLevelStr.split(",")));
				} else {
					bean1.setChargeType(Collections.emptyList());
				}

				bean1.setViaQuay20Examount(getDoubleValue(row.get("viaQuay20Examount")));
				bean1.setViaQuay20rate(getDoubleValue(row.get("viaQuay20rate")));
				bean1.setViaQuay40Examount(getDoubleValue(row.get("viaQuay40Examount")));
				bean1.setViaQuay40rate(getDoubleValue(row.get("viaQuay40rate")));
				bean1.setViaQuay45Examount(getDoubleValue(row.get("viaQuay45Examount")));
				bean1.setViaQuay45rate(getDoubleValue(row.get("viaQuay45rate")));
				
				bean1.setOog20Examount(getDoubleValue(row.get("oog20Examount")));
				bean1.setOog20rate(getDoubleValue(row.get("oog20rate")));
				bean1.setOog40Examount(getDoubleValue(row.get("oog40Examount")));
				bean1.setOog40rate(getDoubleValue(row.get("oog40rate")));
				bean1.setOog45Examount(getDoubleValue(row.get("oog45Examount")));
				bean1.setOog45rate(getDoubleValue(row.get("oog45rate")));
				
				bean1.setOnBoard20Examount(getDoubleValue(row.get("onBoard20Examount")));
				bean1.setOnBoard20rate(getDoubleValue(row.get("onBoard20rate")));
				bean1.setOnBoard40Examount(getDoubleValue(row.get("onBoard40Examount")));
				bean1.setOnBoard40rate(getDoubleValue(row.get("onBoard40rate")));
				bean1.setOnBoard45Examount(getDoubleValue(row.get("onBoard45Examount")));
				bean1.setOnBoard45rate(getDoubleValue(row.get("onBoard45rate")));
				
				bean1.setViaQuay20ExamountLaden(getDoubleValue(row.get("viaquay20examountladen")));
				bean1.setViaQuay20rateLaden(getDoubleValue(row.get("viaquay20rateladen")));
				bean1.setViaQuay20ExamountEmpty(getDoubleValue(row.get("viaquay20examountempty")));
				bean1.setViaQuay20rateEmpty(getDoubleValue(row.get("viaquay20rateempty")));
				bean1.setViaQuay40ExamountLaden(getDoubleValue(row.get("viaquay40examountladen")));
				bean1.setViaQuay40rateLaden(getDoubleValue(row.get("viaquay40rateladen")));
				bean1.setViaQuay40ExamountEmpty(getDoubleValue(row.get("viaquay40examountempty")));
				bean1.setViaQuay40rateEmpty(getDoubleValue(row.get("viaquay40rateempty")));
				bean1.setViaQuay45ExamountLaden(getDoubleValue(row.get("viaquay45examountladen")));
				bean1.setViaQuay45rateLaden(getDoubleValue(row.get("viaquay45rateladen")));
				bean1.setViaQuay45ExamountEmpty(getDoubleValue(row.get("viaquay45examountempty")));
				bean1.setViaQuay45rateEmpty(getDoubleValue(row.get("viaquay45rateempty")));
				
				bean1.setOog20ExamountLaden(getDoubleValue(row.get("oog20examountladen")));
				bean1.setOog20rateLaden(getDoubleValue(row.get("oog20rateladen")));
				bean1.setOog20ExamountEmpty(getDoubleValue(row.get("oog20examountempty")));
				bean1.setOog20rateEmpty(getDoubleValue(row.get("oog20rateempty")));
				bean1.setOog40ExamountLaden(getDoubleValue(row.get("oog40examountladen")));
				bean1.setOog40rateLaden(getDoubleValue(row.get("oog40rateladen")));
				bean1.setOog40ExamountEmpty(getDoubleValue(row.get("oog40examountempty")));
				bean1.setOog40rateEmpty(getDoubleValue(row.get("oog40rateempty")));
				bean1.setOog45ExamountLaden(getDoubleValue(row.get("oog45examountladen")));
				bean1.setOog45rateLaden(getDoubleValue(row.get("oog45rateladen")));
				bean1.setOog45ExamountEmpty(getDoubleValue(row.get("oog45examountempty")));
				bean1.setOog45rateEmpty(getDoubleValue(row.get("oog45rateempty")));
				
				bean1.setOnBoard20ExamountLaden(getDoubleValue(row.get("onboard20examountladen")));
				bean1.setOnBoard20rateLaden(getDoubleValue(row.get("onboard20rateladen")));
				bean1.setOnBoard20ExamountEmpty(getDoubleValue(row.get("onboard20examountempty")));
				bean1.setOnBoard20rateEmpty(getDoubleValue(row.get("onboard20rateempty")));
				bean1.setOnBoard40ExamountLaden(getDoubleValue(row.get("onboard40examountladen")));
				bean1.setOnBoard40rateLaden(getDoubleValue(row.get("onboard40rateladen")));
				bean1.setOnBoard40ExamountEmpty(getDoubleValue(row.get("onboard40examountempty")));
				bean1.setOnBoard40rateEmpty(getDoubleValue(row.get("onboard40rateempty")));
				bean1.setOnBoard45ExamountLaden(getDoubleValue(row.get("onboard45examountladen")));
				bean1.setOnBoard45rateLaden(getDoubleValue(row.get("onboard45rateladen")));
				bean1.setOnBoard45ExamountEmpty(getDoubleValue(row.get("onboard45examountempty")));
				bean1.setOnBoard45rateEmpty(getDoubleValue(row.get("onboard45rateempty")));
				
				bean1.setReeferPluginExamount(getDoubleValue(row.get("reeferpluginrate")));
				bean1.setReeferPluginrate(getDoubleValue(row.get("reeferpluginexamount")));
				bean1.setGstcheckflag(Boolean.valueOf(String.valueOf(row.get("gstcheckflag"))));
				bean1.setGstPercentage(getDoubleValue(row.get("gstpercentage")));
				bean1.setGstPercentageExamount(getDoubleValue(row.get("gstpercentageexamount")));
				bean1.setIstarifflistflag(Boolean.valueOf(String.valueOf(row.get("istarifflistflag"))));
				bean1.setPortvalidLnEn(Boolean.valueOf(String.valueOf(row.get("portvalidlnen"))));
				
				bean1.setFirstLevelStatus((String) row.get("firstLevelStatus"));
				bean1.setFirstLevelRejectStatus((String) row.get("firstLevelRejectStatus"));
				bean1.setFirstLevelReview((String) row.get("firstLevelReview"));
				bean1.setFirstLevelCommand((String) row.get("firstLevelCommand"));
				
				bean1.setComOptcheckflag(Boolean.valueOf(String.valueOf(row.get("comOptcheckflag"))));
				bean1.setStabReqcheckflag(Boolean.valueOf(String.valueOf(row.get("stabReqcheckflag"))));
				bean1.setPlanMischeckflag(Boolean.valueOf(String.valueOf(row.get("planMischeckflag"))));
				bean1.setComOptremarks((String) row.get("comOptremarks"));
				bean1.setStabReqremarks((String) row.get("stabReqremarks"));
				bean1.setPlanMisremarks((String) row.get("planMisremarks"));
				
				bean1.setReStowCostNo((String) row.get("reStowCostNo"));
				
				ObjReStowCostbudgetApproveBean.add(bean1);
				
			}
			
			bean.setlReStowCostbudgetApproveBean(ObjReStowCostbudgetApproveBean);
			
			fileList = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.getFileListReStowCostbudgetApprove, new Object[] { reStowCostNo },
					new BeanPropertyRowMapper<>(ReStowCostbudgetApproveBean.class));
			bean.setFileList(fileList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public ReStowCostbudgetApproveResultBean approveFirstLevel(ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request) throws CustomException {
		ReStowCostbudgetApproveResultBean resultBean = new ReStowCostbudgetApproveResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			jdbcTemplate.update(ReStowCostbudgetApproveQueryUtil.UPDATE_FIRST_LEVEL, objReStowCostbudgetApproveBean.getReview(), objReStowCostbudgetApproveBean.getCommand(), 'Y', userDetails.getUserId(), objReStowCostbudgetApproveBean.getVoyageCode(),
					objReStowCostbudgetApproveBean.getPortCode().split("-")[1], objReStowCostbudgetApproveBean.getPortCode().split("-")[0], objReStowCostbudgetApproveBean.getExpenseCode(), objReStowCostbudgetApproveBean.getReStowCostNo());
			resultBean.setMessage("success");
			resultBean.setSuccess(true);

			String chargeTypeString = String.join(",", objReStowCostbudgetApproveBean.getChargeType());
			
			String url = "", approve = "Approve";
			Email email = new Email();
			String sFromAddress = userDetails.getEmail();
			email.setFromEmailAddress(sFromAddress);
			String[] toEmailIds = { "appsupport@marsaocean.com" };
			email.setToEmailAddress(toEmailIds);
			String[] ccMails = { "support@paragondynamics.in", "appsupport@marsaocean.com" };
			email.setCcEmailAddress(ccMails);
			email.setSubject("Re-Stow Cost Approve - HOD Approved Details - " + objReStowCostbudgetApproveBean.getReStowCostNo());
			StringBuffer sb1 = new StringBuffer();
			sb1.append("<html><body>");
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date();
			sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Re-Stow Cost Approve Details </b></FONT></td></tr></TABLE><br> ");
			sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getVesselCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getVoyageCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getPortCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Re-Stow Charges	Type</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + chargeTypeString + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objReStowCostbudgetApproveBean.getBcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2> HOD Approved By</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2> HOD Approved Date & Time</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
			sb1.append("</table>");
			sb1.append("</body></html>");
			email.setBodyHtml(sb1.toString());
			try {
				MailUtility.sendMail(email, "");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	public ReStowCostbudgetApproveResultBean rejectFirstLevel(ReStowCostbudgetApproveBean bean, HttpServletRequest request) throws CustomException {
		ReStowCostbudgetApproveResultBean resultBean = new ReStowCostbudgetApproveResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			jdbcTemplate.update(ReStowCostbudgetApproveQueryUtil.REJECT_FIRST_LEVEL, bean.getReview(), bean.getCommand(), 'Y', userDetails.getUserId(), bean.getVoyageCode(),
					bean.getPortCode().split("-")[1], bean.getPortCode().split("-")[0], bean.getExpenseCode(), bean.getReStowCostNo());
			resultBean.setMessage("success");
			resultBean.setSuccess(true);
			String chargeTypeString = String.join(",", bean.getChargeType());
			
			String emp_id = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_COST_CREATED_EMP_ID, new Object[] { bean.getReStowCostNo() }, String.class);
			Email email = new Email();
			String sFromAddress = userDetails.getEmail();
			email.setFromEmailAddress(sFromAddress);
			String[] toEmailIds = { emp_id };
			email.setToEmailAddress(toEmailIds);
			String[] ccMails = { "support@paragondynamics.in" };
			email.setCcEmailAddress(ccMails);
			email.setSubject("Re-Stow Cost Approve - HOD Rejection Details - " + bean.getReStowCostNo());
			StringBuffer sb1 = new StringBuffer();
			sb1.append("<html><body>");
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date();
			sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Re-Stow Cost Approve (HOD Rejection Details)</b></FONT></td></tr></TABLE><br> ");
			sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>HOD REJECTED DETAILS</b></font></TD>" + "</TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVesselCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyageCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPortCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Re-Stow Charges	Type</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + chargeTypeString + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getBcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>HOD Rejected Review</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getReview() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>HOD Rejected By</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>HOD Rejected Date & Time</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
			sb1.append("</table>");
			sb1.append("</body></html>");
			email.setBodyHtml(sb1.toString());
			try {
				MailUtility.sendMail(email, "");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	public List<ReStowCostbudgetApproveBean> getReStowCostbudgetApproveList(int limit, int offset) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ReStowCostbudgetApproveBean> lReStowCostbudgetApproveBean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lReStowCostbudgetApproveBean = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_COST_APPROVE_LIST,
					new BeanPropertyRowMapper<>(ReStowCostbudgetApproveBean.class));
			String maxMiscNo = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_MAX_RE_STOW_NO, new Object[] {}, String.class);
			for (ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean : lReStowCostbudgetApproveBean) {
				if (objReStowCostbudgetApproveBean.getFilecount() >= 0) {
					List<ReStowCostbudgetApproveBean> fileList = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.getFileListReStowCostbudgetApprove,
							new Object[] { objReStowCostbudgetApproveBean.getReStowCostNo() }, new BeanPropertyRowMapper<>(ReStowCostbudgetApproveBean.class));
					objReStowCostbudgetApproveBean.setFileList(fileList);
				}
				if (objReStowCostbudgetApproveBean.getReStowCostNo().equals(maxMiscNo) && objReStowCostbudgetApproveBean.getCreatedBy().equalsIgnoreCase(userDetails.getUserId())) {
					objReStowCostbudgetApproveBean.setDelete(true);
				} else {
					objReStowCostbudgetApproveBean.setDelete(false);
				}
			}
			auditLogDao.auditLogForInsertList(new Object(), "F3830", "", "LIST");
		} catch (DataAccessException e) {			
			e.printStackTrace();
		}
		return lReStowCostbudgetApproveBean;
	}

	@Override
	public List<ReStowCostbudgetApproveBean> getAllocatedInfo(ReStowCostbudgetApproveBean reStowCostbudgetApproveBean) {
		List<ReStowCostbudgetApproveBean> chargesList = new ArrayList<>();
		try {
			chargesList = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_COST_LIST, new BeanPropertyRowMapper<>(ReStowCostbudgetApproveBean.class),
					reStowCostbudgetApproveBean.getReStowCostNo().trim());
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return chargesList;
	}

	@Override
	public ReStowCostbudgetApproveResultBean reStowCostbudgetApprovelist(ReStowCostbudgetApproveBean reStowCostbudgetApproveBean) {
		ReStowCostbudgetApproveResultBean Resultbean = new ReStowCostbudgetApproveResultBean();
		List<ReStowCostbudgetApproveBean> ObjReStowCostbudgetApproveBean = new ArrayList<>();
		String whereCondition = "";
		String query = "";
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
//			// Split the string by comma
//			String[] portArray = portCode.split(",");
//
//			// Convert to SQL-friendly format ('KEMBA', 'MYPKG')
//			String formattedPortCode = String.join(",", portArray);
//			formattedPortCode = "" + formattedPortCode + "";
//			
//			List<Map<String, Object>> rows = jdbcTemplate
//					.queryForList(ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_COST_EXPORT, new Object[] { formattedPortCode });

			// Split the port codes by comma
			String[] portArray = reStowCostbudgetApproveBean.getPortCode().split(",");

			// Convert array to SQL-compatible string format ('SARGT','SASCT')
			String portCodes = Arrays.stream(portArray) .map(code -> "'" + code.trim() + "'") .collect(Collectors.joining(","));
			
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(reStowCostbudgetApproveBean.getVoyageCode()))) {
				whereCondition = " where voyage_code = '" + reStowCostbudgetApproveBean.getVoyageCode() + "' ";
			}
			
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(reStowCostbudgetApproveBean.getSectorCode()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and voyage.sector_id = '" + reStowCostbudgetApproveBean.getSectorCode() + "' ";
				} else {
					whereCondition = " where voyage.sector_id = '" + reStowCostbudgetApproveBean.getSectorCode() + "' ";
				}
			}
			
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(reStowCostbudgetApproveBean.getFromDate()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and reStowCost_approve_command.created_date::date >= to_date('" + reStowCostbudgetApproveBean.getFromDate() + "','dd/mm/yyyy') ";
				} else {
					whereCondition = " where reStowCost_approve_command.created_date::date >= to_date('" + reStowCostbudgetApproveBean.getFromDate() + "','dd/mm/yyyy') ";
				}
			}
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(reStowCostbudgetApproveBean.getToDate()))) {
				if (!"".equalsIgnoreCase(whereCondition)) {
					whereCondition = whereCondition + " and reStowCost_approve_command.created_date::date <= to_date('" + reStowCostbudgetApproveBean.getToDate() + "','dd/mm/yyyy') ";
				} else {
					whereCondition = " where reStowCost_approve_command.created_date::date <= to_date('" + reStowCostbudgetApproveBean.getToDate() + "','dd/mm/yyyy') ";
				}
			}
			
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(reStowCostbudgetApproveBean.getPortCode()))) {
			    if (!"".equalsIgnoreCase(whereCondition)) {
			        whereCondition += " AND CASE WHEN '" + reStowCostbudgetApproveBean.getVoyageCode() + 
			                         "' IS NULL OR '" + reStowCostbudgetApproveBean.getVoyageCode() + 
			                         "' = '' THEN (COALESCE(port_code, '') = '' OR SPLIT_PART(port_code, '-', 1) IN (" + portCodes + ")) " +
			                         "ELSE (COALESCE(port_code, '') = '' OR port_code IN (" + portCodes + ")) END ";
			    } else {
			        whereCondition = " WHERE CASE WHEN '" + reStowCostbudgetApproveBean.getVoyageCode() + 
			                         "' IS NULL OR '" + reStowCostbudgetApproveBean.getVoyageCode() + 
			                         "' = '' THEN (COALESCE(port_code, '') = '' OR SPLIT_PART(port_code, '-', 1) IN (" + portCodes + ")) " +
			                         "ELSE (COALESCE(port_code, '') = '' OR port_code IN (" + portCodes + ")) END ";
			    }
			}
			
//			// Final SQL query with dynamic placeholders
//			String sql =""
//					+ "SELECT vessel_master.vessel_code||'-'||vessel_master.vessel_name AS vesselCode, voyage_code AS voyageCode, voyage.sector_id, "
//					+ "    port_sequence||'-'||port_code AS portCode, expense_type AS expenseCode, bc_amount AS bcAmount, chargeType, "
//					+ "    viaQuay20Examount, viaQuay20rate, viaQuay40Examount, viaQuay40rate, viaQuay45Examount, viaQuay45rate, "
//					+ "    oog20Examount, oog20rate, oog40Examount, oog40rate, oog45Examount, oog45rate, onBoard20Examount, "
//					+ "    onBoard20rate, onBoard40Examount, onBoard40rate, onBoard45Examount, onBoard45rate, reeferpluginrate,reeferpluginexamount,gstcheckflag,gstpercentage,gstpercentageexamount,istarifflistflag, "
//					+ "    CASE WHEN COALESCE(first_level_rejected_status, '') <> '' THEN 'Rejected' "
//					+ "    WHEN COALESCE(first_level_status, 'N') <> 'Y' THEN 'Not Approved' ELSE 'Approved' END AS firstLevelStatus, "
//					+ "    CASE WHEN COALESCE(first_level_rejected_status, 'N') <> 'Y' THEN 'Not Rejected' ELSE 'Rejected' END AS firstLevelRejectStatus, "
//					+ "    COALESCE(first_level_review, '') AS firstLevelReview, COALESCE(first_level_command, '') AS firstLevelCommand, to_char(reStowCost_approve_command.created_date,'DD/MM/YYYY') as created_date, "
//					+ "    reStowCost_no AS reStowCostNo FROM reStowCost_approve_command "
//					+ "    INNER JOIN vessel_master ON vessel_master.vessel_code = reStowCost_approve_command.vessel_code "
//					+ "    INNER JOIN voyage on voyage.voyage_id = reStowCost_approve_command.voyage_code "
//					+ "    WHERE  (COALESCE("+"'"+reStowCostbudgetApproveBean.getVoyageCode()+"'"+", '') = '' OR voyage_code = "+"'"+reStowCostbudgetApproveBean.getVoyageCode()+"'"+") "
//					+ "    AND ( "
//					+ "        CASE "
//					+ "            WHEN "+"'"+reStowCostbudgetApproveBean.getVoyageCode()+"'"+" IS NULL OR "+"'"+reStowCostbudgetApproveBean.getVoyageCode()+"'"+" = '' THEN "
//					+ "                (COALESCE("+inSql+", '') = '' OR SPLIT_PART(port_code, '-', 1) IN ("+inSql+")) "
//					+ "            ELSE "
//					+ "                (COALESCE("+inSql+", '') = '' OR port_code IN ("+inSql+")) "
//					+ "        END "
//					+ "    ) "
//					+ "    AND (COALESCE("+reStowCostbudgetApproveBean.getSectorCode()+", '') = '' OR voyage.sector_id = "+reStowCostbudgetApproveBean.getSectorCode()+") "
//					+ "    AND ( "
//					+ "        COALESCE("+reStowCostbudgetApproveBean.getFromDate()+", '') = '' OR COALESCE("+reStowCostbudgetApproveBean.getToDate()+", '') = '' "
//					+ "        OR to_char(reStowCost_approve_command.created_date, 'DD/MM/YYYY') "
//					+ "        BETWEEN "+reStowCostbudgetApproveBean.getFromDate()+" AND "+reStowCostbudgetApproveBean.getToDate()+" "
//					+ "    );";
			

			// Final SQL query with dynamic placeholders
//			String sql = "SELECT vessel_master.vessel_code||'-'||vessel_master.vessel_name AS vesselCode, voyage_code AS voyageCode, "
//			        + "port_sequence||'-'||port_code AS portCode, expense_type AS expenseCode, bc_amount AS bcAmount, chargeType, "
//			        + "viaQuay20Examount, viaQuay20rate, viaQuay40Examount, viaQuay40rate, viaQuay45Examount, viaQuay45rate, "
//			        + "oog20Examount, oog20rate, oog40Examount, oog40rate, oog45Examount, oog45rate, onBoard20Examount, "
//			        + "onBoard20rate, onBoard40Examount, onBoard40rate, onBoard45Examount, onBoard45rate, "
//			        + "CASE WHEN COALESCE(first_level_rejected_status, '') <> '' THEN 'Rejected' "
//			        + "WHEN COALESCE(first_level_status, 'N') <> 'Y' THEN 'Not Approved' ELSE 'Approved' END AS firstLevelStatus, "
//			        + "CASE WHEN COALESCE(first_level_rejected_status, 'N') <> 'Y' THEN 'Not Rejected' ELSE 'Rejected' END AS firstLevelRejectStatus, "
//			        + "COALESCE(first_level_review, '') AS firstLevelReview, COALESCE(first_level_command, '') AS firstLevelCommand, "
//			        + "reStowCost_no AS reStowCostNo FROM reStowCost_approve_command "
//			        + "INNER JOIN vessel_master ON vessel_master.vessel_code = reStowCost_approve_command.vessel_code "
//			        + "WHERE SPLIT_PART(port_code, '-', 1) IN (" + inSql + ")";  // Dynamic IN clause
			
			
			if (!"".equalsIgnoreCase(whereCondition)) {
//				query = ""
//						+ "SELECT vessel_master.vessel_code||'-'||vessel_master.vessel_name AS vesselCode, voyage_code AS voyageCode, voyage.sector_id, "
//						+ "    port_sequence||'-'||port_code AS portCode, expense_type AS expenseCode, bc_amount AS bcAmount, chargeType, "
//						+ "    viaQuay20Examount, viaQuay20rate, viaQuay40Examount, viaQuay40rate, viaQuay45Examount, viaQuay45rate, "
//						+ "    oog20Examount, oog20rate, oog40Examount, oog40rate, oog45Examount, oog45rate, onBoard20Examount, "
//						+ "    onBoard20rate, onBoard40Examount, onBoard40rate, onBoard45Examount, onBoard45rate, reeferpluginrate,reeferpluginexamount,gstcheckflag,gstpercentage,gstpercentageexamount,istarifflistflag, "
//						+ "    CASE WHEN COALESCE(first_level_rejected_status, '') <> '' THEN 'Rejected' "
//						+ "    WHEN COALESCE(first_level_status, 'N') <> 'Y' THEN 'Not Approved' ELSE 'Approved' END AS firstLevelStatus, "
//						+ "    CASE WHEN COALESCE(first_level_rejected_status, 'N') <> 'Y' THEN 'Not Rejected' ELSE 'Rejected' END AS firstLevelRejectStatus, "
//						+ "    COALESCE(first_level_review, '') AS firstLevelReview, COALESCE(first_level_command, '') AS firstLevelCommand, to_char(reStowCost_approve_command.created_date,'DD/MM/YYYY') as created_date, "
//						+ "    reStowCost_no AS reStowCostNo FROM reStowCost_approve_command "
//						+ "    INNER JOIN vessel_master ON vessel_master.vessel_code = reStowCost_approve_command.vessel_code "
//						+ "    INNER JOIN voyage on voyage.voyage_id = reStowCost_approve_command.voyage_code " + whereCondition +";";
				query = ""
//						+ "select vessel_master.vessel_code||'-'||vessel_master.vessel_name as vesselCode, voyage_code as voyageCode, "
//						+ "port_sequence||'-'||port_code portCode, expense_type as expenseCode, bc_amount as bcAmount,bc_amountex as bcamountex, chargeType, "
//						+ "COALESCE(viaQuay20Examount, 0) AS viaQuay20Examount, COALESCE(viaQuay20rate, 0) AS viaQuay20rate, COALESCE(viaQuay40Examount, 0) AS viaQuay40Examount, COALESCE(viaQuay40rate, 0) AS viaQuay40rate, COALESCE(viaQuay45Examount, 0) AS viaQuay45Examount, COALESCE(viaQuay45rate, 0) AS viaQuay45rate, COALESCE(oog20Examount, 0) AS oog20Examount, COALESCE(oog20rate, 0) AS oog20rate, COALESCE(oog40Examount, 0) AS oog40Examount, COALESCE(oog40rate, 0) AS oog40rate, COALESCE(oog45Examount, 0) AS oog45Examount, COALESCE(oog45rate, 0) AS oog45rate, COALESCE(onBoard20Examount, 0) AS onBoard20Examount, COALESCE(onBoard20rate, 0) AS onBoard20rate, COALESCE(onBoard40Examount, 0) AS onBoard40Examount, COALESCE(onBoard40rate, 0) AS onBoard40rate, COALESCE(onBoard45Examount, 0) AS onBoard45Examount, COALESCE(onBoard45rate, 0) AS onBoard45rate, COALESCE(viaquay20examountladen, 0) AS viaquay20examountladen, COALESCE(viaquay20rateladen, 0) AS viaquay20rateladen, COALESCE(viaquay20examountempty, 0) AS viaquay20examountempty, COALESCE(viaquay20rateempty, 0) AS viaquay20rateempty, COALESCE(viaquay40examountladen, 0) AS viaquay40examountladen, COALESCE(viaquay40rateladen, 0) AS viaquay40rateladen, COALESCE(viaquay40examountempty, 0) AS viaquay40examountempty, "
//						+ "COALESCE(viaquay40rateempty, 0) AS viaquay40rateempty, COALESCE(viaquay45examountladen, 0) AS viaquay45examountladen, COALESCE(viaquay45rateladen, 0) AS viaquay45rateladen,    COALESCE(viaquay45examountempty, 0) AS viaquay45examountempty, COALESCE(viaquay45rateempty, 0) AS viaquay45rateempty, COALESCE(oog20examountladen, 0) AS oog20examountladen, "
//						+ "COALESCE(oog20rateladen, 0) AS oog20rateladen, COALESCE(oog20examountempty, 0) AS oog20examountempty, COALESCE(oog20rateempty, 0) AS oog20rateempty, "
//						+ "COALESCE(oog40examountladen, 0) AS oog40examountladen, COALESCE(oog40rateladen, 0) AS oog40rateladen, COALESCE(oog40examountempty, 0) AS oog40examountempty, COALESCE(oog40rateempty, 0) AS oog40rateempty, COALESCE(oog45examountladen, 0) AS oog45examountladen, COALESCE(oog45rateladen, 0) AS oog45rateladen, COALESCE(oog45examountempty, 0) AS oog45examountempty, "
//						+ "COALESCE(oog45rateempty, 0) AS oog45rateempty, COALESCE(onboard20examountladen, 0) AS onboard20examountladen, COALESCE(onboard20rateladen, 0) AS onboard20rateladen, COALESCE(onboard20examountempty, 0) AS onboard20examountempty, COALESCE(onboard20rateempty, 0) AS onboard20rateempty, COALESCE(onboard40examountladen, 0) AS onboard40examountladen, "
//						+ "COALESCE(onboard40rateladen, 0) AS onboard40rateladen, COALESCE(onboard40examountempty, 0) AS onboard40examountempty, COALESCE(onboard40rateempty, 0) AS onboard40rateempty, "
//						+ "COALESCE(onboard45examountladen, 0) AS onboard45examountladen, COALESCE(onboard45rateladen, 0) AS onboard45rateladen, COALESCE(onboard45examountempty, 0) AS onboard45examountempty, "
//						+ "COALESCE(onboard45rateempty, 0) AS onboard45rateempty, COALESCE(reeferpluginrate, 0) AS reeferpluginrate, COALESCE(reeferpluginexamount, 0) AS reeferpluginexamount, "
//						+ "COALESCE(gstpercentage, 0) AS gstpercentage, COALESCE(gstpercentageexamount, 0) AS gstpercentageexamount, gstcheckflag,istarifflistflag, portvalidlnen, "
//						+ "case when null_or_empty(first_level_rejected_status) = false then 'Rejected' "
//						+ "when coalesce(first_level_status,'N') <> 'Y' then 'Not Approved' else 'Approved' end as firstLevelStatus, "
//						+ "case when coalesce(first_level_rejected_status,'N') <> 'Y' then 'Not Rejected' else 'Rejected' end as firstLevelRejectStatus, "
//						+ "null_or_empty(first_level_review,'') as firstLevelReview, null_or_empty(first_level_command,'') as firstLevelCommand, to_char(reStowCost_approve_command.created_date,'DD/MM/YYYY') as created_date, comOptcheckflag, stabReqcheckflag, planMischeckflag, null_or_empty(comOptremarks,'') as comOptremarks, null_or_empty(stabReqremarks,'') as stabReqremarks, null_or_empty(planMisremarks,'') as  planMisremarks, reStowCost_no as reStowCostNo from reStowCost_approve_command "
//						+ "inner join vessel_master on vessel_master.vessel_code = reStowCost_approve_command.vessel_code" + whereCondition +";";
						
						+ "select vessel_master.vessel_code||'-'||vessel_master.vessel_name as vesselCode, voyage_code as voyageCode, "
						+ "						port_sequence||'-'||port_code portCode, expense_type as expenseCode, bc_amount as bcAmount,bc_amountex as bcamountex, chargeType, "
						+ "						COALESCE(viaQuay20Examount, 0) AS viaQuay20Examount, COALESCE(viaQuay20rate, 0) AS viaQuay20rate, COALESCE(viaQuay40Examount, 0) AS viaQuay40Examount, COALESCE(viaQuay40rate, 0) AS viaQuay40rate, COALESCE(viaQuay45Examount, 0) AS viaQuay45Examount, COALESCE(viaQuay45rate, 0) AS viaQuay45rate, COALESCE(oog20Examount, 0) AS oog20Examount, COALESCE(oog20rate, 0) AS oog20rate, COALESCE(oog40Examount, 0) AS oog40Examount, COALESCE(oog40rate, 0) AS oog40rate, COALESCE(oog45Examount, 0) AS oog45Examount, COALESCE(oog45rate, 0) AS oog45rate, COALESCE(onBoard20Examount, 0) AS onBoard20Examount, COALESCE(onBoard20rate, 0) AS onBoard20rate, COALESCE(onBoard40Examount, 0) AS onBoard40Examount, COALESCE(onBoard40rate, 0) AS onBoard40rate, COALESCE(onBoard45Examount, 0) AS onBoard45Examount, COALESCE(onBoard45rate, 0) AS onBoard45rate, COALESCE(viaquay20examountladen, 0) AS viaquay20examountladen, COALESCE(viaquay20rateladen, 0) AS viaquay20rateladen, COALESCE(viaquay20examountempty, 0) AS viaquay20examountempty, COALESCE(viaquay20rateempty, 0) AS viaquay20rateempty, COALESCE(viaquay40examountladen, 0) AS viaquay40examountladen, COALESCE(viaquay40rateladen, 0) AS viaquay40rateladen, COALESCE(viaquay40examountempty, 0) AS viaquay40examountempty, "
						+ "						COALESCE(viaquay40rateempty, 0) AS viaquay40rateempty, COALESCE(viaquay45examountladen, 0) AS viaquay45examountladen, COALESCE(viaquay45rateladen, 0) AS viaquay45rateladen,    COALESCE(viaquay45examountempty, 0) AS viaquay45examountempty, COALESCE(viaquay45rateempty, 0) AS viaquay45rateempty, COALESCE(oog20examountladen, 0) AS oog20examountladen, "
						+ "						COALESCE(oog20rateladen, 0) AS oog20rateladen, COALESCE(oog20examountempty, 0) AS oog20examountempty, COALESCE(oog20rateempty, 0) AS oog20rateempty, "
						+ "						COALESCE(oog40examountladen, 0) AS oog40examountladen, COALESCE(oog40rateladen, 0) AS oog40rateladen, COALESCE(oog40examountempty, 0) AS oog40examountempty, COALESCE(oog40rateempty, 0) AS oog40rateempty, COALESCE(oog45examountladen, 0) AS oog45examountladen, COALESCE(oog45rateladen, 0) AS oog45rateladen, COALESCE(oog45examountempty, 0) AS oog45examountempty, "
						+ "						COALESCE(oog45rateempty, 0) AS oog45rateempty, COALESCE(onboard20examountladen, 0) AS onboard20examountladen, COALESCE(onboard20rateladen, 0) AS onboard20rateladen, COALESCE(onboard20examountempty, 0) AS onboard20examountempty, COALESCE(onboard20rateempty, 0) AS onboard20rateempty, COALESCE(onboard40examountladen, 0) AS onboard40examountladen, "
						+ "						COALESCE(onboard40rateladen, 0) AS onboard40rateladen, COALESCE(onboard40examountempty, 0) AS onboard40examountempty, COALESCE(onboard40rateempty, 0) AS onboard40rateempty, "
						+ "						COALESCE(onboard45examountladen, 0) AS onboard45examountladen, COALESCE(onboard45rateladen, 0) AS onboard45rateladen, COALESCE(onboard45examountempty, 0) AS onboard45examountempty, "
						+ "						COALESCE(onboard45rateempty, 0) AS onboard45rateempty, COALESCE(reeferpluginrate, 0) AS reeferpluginrate, COALESCE(reeferpluginexamount, 0) AS reeferpluginexamount, "
						+ "						COALESCE(gstpercentage, 0) AS gstpercentage, COALESCE(gstpercentageexamount, 0) AS gstpercentageexamount, gstcheckflag,istarifflistflag, portvalidlnen, "
						+ "						case when null_or_empty(first_level_rejected_status) = false then 'Rejected' "
						+ "						when coalesce(first_level_status,'N') <> 'Y' then 'Not Approved' else 'Approved' end as firstLevelStatus, "
						+ "						case when coalesce(first_level_rejected_status,'N') <> 'Y' then 'Not Rejected' else 'Rejected' end as firstLevelRejectStatus, "
						+ "						null_or_empty(first_level_review,'') as firstLevelReview, null_or_empty(first_level_command,'') as firstLevelCommand, to_char(reStowCost_approve_command.created_date,'DD/MM/YYYY') as created_date, comOptcheckflag, stabReqcheckflag, planMischeckflag, null_or_empty(comOptremarks,'') as comOptremarks, null_or_empty(stabReqremarks,'') as stabReqremarks, null_or_empty(planMisremarks,'') as  planMisremarks, reStowCost_no as reStowCostNo,em1.emp_name AS created_By, "
						+ "    COALESCE(em2.emp_name, em3.emp_name) AS approve_by_reject_by, CASE WHEN reStowCost_approve_command.first_level_status = 'Y' THEN 'Green' WHEN reStowCost_approve_command.first_level_rejected_status = 'Y' THEN 'Red' ELSE 'Black' END AS color_flag from reStowCost_approve_command inner join vessel_master on vessel_master.vessel_code = reStowCost_approve_command.vessel_code LEFT JOIN employee_master em1 ON em1.emp_id = reStowCost_approve_command.created_by "
						+ "LEFT JOIN employee_master em2 ON em2.emp_id = reStowCost_approve_command.first_level_approved_by "
						+ "LEFT JOIN employee_master em3 ON em3.emp_id = reStowCost_approve_command.first_level_rejected_by" + whereCondition +"order by reStowCost_no desc;";
			} else {
				query = ""
						+ "select vessel_master.vessel_code||'-'||vessel_master.vessel_name as vesselCode, voyage_code as voyageCode, "
						+ "						port_sequence||'-'||port_code portCode, expense_type as expenseCode, bc_amount as bcAmount,bc_amountex as bcamountex, chargeType, "
						+ "						COALESCE(viaQuay20Examount, 0) AS viaQuay20Examount, COALESCE(viaQuay20rate, 0) AS viaQuay20rate, COALESCE(viaQuay40Examount, 0) AS viaQuay40Examount, COALESCE(viaQuay40rate, 0) AS viaQuay40rate, COALESCE(viaQuay45Examount, 0) AS viaQuay45Examount, COALESCE(viaQuay45rate, 0) AS viaQuay45rate, COALESCE(oog20Examount, 0) AS oog20Examount, COALESCE(oog20rate, 0) AS oog20rate, COALESCE(oog40Examount, 0) AS oog40Examount, COALESCE(oog40rate, 0) AS oog40rate, COALESCE(oog45Examount, 0) AS oog45Examount, COALESCE(oog45rate, 0) AS oog45rate, COALESCE(onBoard20Examount, 0) AS onBoard20Examount, COALESCE(onBoard20rate, 0) AS onBoard20rate, COALESCE(onBoard40Examount, 0) AS onBoard40Examount, COALESCE(onBoard40rate, 0) AS onBoard40rate, COALESCE(onBoard45Examount, 0) AS onBoard45Examount, COALESCE(onBoard45rate, 0) AS onBoard45rate, COALESCE(viaquay20examountladen, 0) AS viaquay20examountladen, COALESCE(viaquay20rateladen, 0) AS viaquay20rateladen, COALESCE(viaquay20examountempty, 0) AS viaquay20examountempty, COALESCE(viaquay20rateempty, 0) AS viaquay20rateempty, COALESCE(viaquay40examountladen, 0) AS viaquay40examountladen, COALESCE(viaquay40rateladen, 0) AS viaquay40rateladen, COALESCE(viaquay40examountempty, 0) AS viaquay40examountempty, "
						+ "						COALESCE(viaquay40rateempty, 0) AS viaquay40rateempty, COALESCE(viaquay45examountladen, 0) AS viaquay45examountladen, COALESCE(viaquay45rateladen, 0) AS viaquay45rateladen,    COALESCE(viaquay45examountempty, 0) AS viaquay45examountempty, COALESCE(viaquay45rateempty, 0) AS viaquay45rateempty, COALESCE(oog20examountladen, 0) AS oog20examountladen, "
						+ "						COALESCE(oog20rateladen, 0) AS oog20rateladen, COALESCE(oog20examountempty, 0) AS oog20examountempty, COALESCE(oog20rateempty, 0) AS oog20rateempty, "
						+ "						COALESCE(oog40examountladen, 0) AS oog40examountladen, COALESCE(oog40rateladen, 0) AS oog40rateladen, COALESCE(oog40examountempty, 0) AS oog40examountempty, COALESCE(oog40rateempty, 0) AS oog40rateempty, COALESCE(oog45examountladen, 0) AS oog45examountladen, COALESCE(oog45rateladen, 0) AS oog45rateladen, COALESCE(oog45examountempty, 0) AS oog45examountempty, "
						+ "						COALESCE(oog45rateempty, 0) AS oog45rateempty, COALESCE(onboard20examountladen, 0) AS onboard20examountladen, COALESCE(onboard20rateladen, 0) AS onboard20rateladen, COALESCE(onboard20examountempty, 0) AS onboard20examountempty, COALESCE(onboard20rateempty, 0) AS onboard20rateempty, COALESCE(onboard40examountladen, 0) AS onboard40examountladen, "
						+ "						COALESCE(onboard40rateladen, 0) AS onboard40rateladen, COALESCE(onboard40examountempty, 0) AS onboard40examountempty, COALESCE(onboard40rateempty, 0) AS onboard40rateempty, "
						+ "						COALESCE(onboard45examountladen, 0) AS onboard45examountladen, COALESCE(onboard45rateladen, 0) AS onboard45rateladen, COALESCE(onboard45examountempty, 0) AS onboard45examountempty, "
						+ "						COALESCE(onboard45rateempty, 0) AS onboard45rateempty, COALESCE(reeferpluginrate, 0) AS reeferpluginrate, COALESCE(reeferpluginexamount, 0) AS reeferpluginexamount, "
						+ "						COALESCE(gstpercentage, 0) AS gstpercentage, COALESCE(gstpercentageexamount, 0) AS gstpercentageexamount, gstcheckflag,istarifflistflag, portvalidlnen, "
						+ "						case when null_or_empty(first_level_rejected_status) = false then 'Rejected' "
						+ "						when coalesce(first_level_status,'N') <> 'Y' then 'Not Approved' else 'Approved' end as firstLevelStatus, "
						+ "						case when coalesce(first_level_rejected_status,'N') <> 'Y' then 'Not Rejected' else 'Rejected' end as firstLevelRejectStatus, "
						+ "						null_or_empty(first_level_review,'') as firstLevelReview, null_or_empty(first_level_command,'') as firstLevelCommand, to_char(reStowCost_approve_command.created_date,'DD/MM/YYYY') as created_date, comOptcheckflag, stabReqcheckflag, planMischeckflag, null_or_empty(comOptremarks,'') as comOptremarks, null_or_empty(stabReqremarks,'') as stabReqremarks, null_or_empty(planMisremarks,'') as  planMisremarks, reStowCost_no as reStowCostNo,em1.emp_name AS created_By, "
						+ "    COALESCE(em2.emp_name, em3.emp_name) AS approve_by_reject_by, CASE WHEN reStowCost_approve_command.first_level_status = 'Y' THEN 'Green' WHEN reStowCost_approve_command.first_level_rejected_status = 'Y' THEN 'Red' ELSE 'Black' END AS color_flag from reStowCost_approve_command inner join vessel_master on vessel_master.vessel_code = reStowCost_approve_command.vessel_code LEFT JOIN employee_master em1 ON em1.emp_id = reStowCost_approve_command.created_by "
						+ "LEFT JOIN employee_master em2 ON em2.emp_id = reStowCost_approve_command.first_level_approved_by "
						+ "LEFT JOIN employee_master em3 ON em3.emp_id = reStowCost_approve_command.first_level_rejected_by order by reStowCost_no desc;";
			}
				
			
			// Execute the query with the correct parameters
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			
			for (Map row : rows) {
				ReStowCostbudgetApproveBean bean1 = new ReStowCostbudgetApproveBean();

				bean1.setVesselCode((String) row.get("vesselCode"));
				bean1.setVoyageCode((String) row.get("voyageCode"));
				bean1.setPortCode((String) row.get("portCode"));
				bean1.setExpenseCode((String) row.get("expenseCode"));
				bean1.setBcAmount(getDoubleValue(row.get("bcAmount")));

				String changesLevelStr = (String) row.get("chargeType");
				if (changesLevelStr != null && !changesLevelStr.isEmpty()) {
					bean1.setChargeType(Arrays.asList(changesLevelStr.split(",")));
				} else {
					bean1.setChargeType(Collections.emptyList());
				}

				bean1.setViaQuay20Examount(getDoubleValue(row.get("viaQuay20Examount")));
				bean1.setViaQuay20rate(getDoubleValue(row.get("viaQuay20rate")));
				bean1.setViaQuay40Examount(getDoubleValue(row.get("viaQuay40Examount")));
				bean1.setViaQuay40rate(getDoubleValue(row.get("viaQuay40rate")));
				bean1.setViaQuay45Examount(getDoubleValue(row.get("viaQuay45Examount")));
				bean1.setViaQuay45rate(getDoubleValue(row.get("viaQuay45rate")));

				bean1.setOog20Examount(getDoubleValue(row.get("oog20Examount")));
				bean1.setOog20rate(getDoubleValue(row.get("oog20rate")));
				bean1.setOog40Examount(getDoubleValue(row.get("oog40Examount")));
				bean1.setOog40rate(getDoubleValue(row.get("oog40rate")));
				bean1.setOog45Examount(getDoubleValue(row.get("oog45Examount")));
				bean1.setOog45rate(getDoubleValue(row.get("oog45rate")));

				bean1.setOnBoard20Examount(getDoubleValue(row.get("onBoard20Examount")));
				bean1.setOnBoard20rate(getDoubleValue(row.get("onBoard20rate")));
				bean1.setOnBoard40Examount(getDoubleValue(row.get("onBoard40Examount")));
				bean1.setOnBoard40rate(getDoubleValue(row.get("onBoard40rate")));
				bean1.setOnBoard45Examount(getDoubleValue(row.get("onBoard45Examount")));
				bean1.setOnBoard45rate(getDoubleValue(row.get("onBoard45rate")));
				
				bean1.setViaQuay20ExamountLaden(getDoubleValue(row.get("viaquay20examountladen")));
				bean1.setViaQuay20rateLaden(getDoubleValue(row.get("viaquay20rateladen")));
				bean1.setViaQuay20ExamountEmpty(getDoubleValue(row.get("viaquay20examountempty")));
				bean1.setViaQuay20rateEmpty(getDoubleValue(row.get("viaquay20rateempty")));
				bean1.setViaQuay40ExamountLaden(getDoubleValue(row.get("viaquay40examountladen")));
				bean1.setViaQuay40rateLaden(getDoubleValue(row.get("viaquay40rateladen")));
				bean1.setViaQuay40ExamountEmpty(getDoubleValue(row.get("viaquay40examountempty")));
				bean1.setViaQuay40rateEmpty(getDoubleValue(row.get("viaquay40rateempty")));
				bean1.setViaQuay45ExamountLaden(getDoubleValue(row.get("viaquay45examountladen")));
				bean1.setViaQuay45rateLaden(getDoubleValue(row.get("viaquay45rateladen")));
				bean1.setViaQuay45ExamountEmpty(getDoubleValue(row.get("viaquay45examountempty")));
				bean1.setViaQuay45rateEmpty(getDoubleValue(row.get("viaquay45rateempty")));
				
				bean1.setOog20ExamountLaden(getDoubleValue(row.get("oog20examountladen")));
				bean1.setOog20rateLaden(getDoubleValue(row.get("oog20rateladen")));
				bean1.setOog20ExamountEmpty(getDoubleValue(row.get("oog20examountempty")));
				bean1.setOog20rateEmpty(getDoubleValue(row.get("oog20rateempty")));
				bean1.setOog40ExamountLaden(getDoubleValue(row.get("oog40examountladen")));
				bean1.setOog40rateLaden(getDoubleValue(row.get("oog40rateladen")));
				bean1.setOog40ExamountEmpty(getDoubleValue(row.get("oog40examountempty")));
				bean1.setOog40rateEmpty(getDoubleValue(row.get("oog40rateempty")));
				bean1.setOog45ExamountLaden(getDoubleValue(row.get("oog45examountladen")));
				bean1.setOog45rateLaden(getDoubleValue(row.get("oog45rateladen")));
				bean1.setOog45ExamountEmpty(getDoubleValue(row.get("oog45examountempty")));
				bean1.setOog45rateEmpty(getDoubleValue(row.get("oog45rateempty")));
				
				bean1.setOnBoard20ExamountLaden(getDoubleValue(row.get("onboard20examountladen")));
				bean1.setOnBoard20rateLaden(getDoubleValue(row.get("onboard20rateladen")));
				bean1.setOnBoard20ExamountEmpty(getDoubleValue(row.get("onboard20examountempty")));
				bean1.setOnBoard20rateEmpty(getDoubleValue(row.get("onboard20rateempty")));
				bean1.setOnBoard40ExamountLaden(getDoubleValue(row.get("onboard40examountladen")));
				bean1.setOnBoard40rateLaden(getDoubleValue(row.get("onboard40rateladen")));
				bean1.setOnBoard40ExamountEmpty(getDoubleValue(row.get("onboard40examountempty")));
				bean1.setOnBoard40rateEmpty(getDoubleValue(row.get("onboard40rateempty")));
				bean1.setOnBoard45ExamountLaden(getDoubleValue(row.get("onboard45examountladen")));
				bean1.setOnBoard45rateLaden(getDoubleValue(row.get("onboard45rateladen")));
				bean1.setOnBoard45ExamountEmpty(getDoubleValue(row.get("onboard45examountempty")));
				bean1.setOnBoard45rateEmpty(getDoubleValue(row.get("onboard45rateempty")));
				
				bean1.setReeferPluginExamount(getDoubleValue(row.get("reeferpluginrate")));
				bean1.setReeferPluginrate(getDoubleValue(row.get("reeferpluginexamount")));
				bean1.setGstcheckflag(Boolean.valueOf(String.valueOf(row.get("gstcheckflag"))));
				bean1.setGstPercentage(getDoubleValue(row.get("gstpercentage")));
				bean1.setGstPercentageExamount(getDoubleValue(row.get("gstpercentageexamount")));
				bean1.setIstarifflistflag(Boolean.valueOf(String.valueOf(row.get("istarifflistflag"))));
				bean1.setPortvalidLnEn(Boolean.valueOf(String.valueOf(row.get("portvalidlnen"))));

				bean1.setFirstLevelStatus((String) row.get("firstLevelStatus"));
				bean1.setFirstLevelRejectStatus((String) row.get("firstLevelRejectStatus"));
				bean1.setFirstLevelReview((String) row.get("firstLevelReview"));
				bean1.setFirstLevelCommand((String) row.get("firstLevelCommand"));
				
				bean1.setComOptcheckflag(Boolean.valueOf(String.valueOf(row.get("comOptcheckflag"))));
				bean1.setStabReqcheckflag(Boolean.valueOf(String.valueOf(row.get("stabReqcheckflag"))));
				bean1.setPlanMischeckflag(Boolean.valueOf(String.valueOf(row.get("planMischeckflag"))));
				bean1.setComOptremarks((String) row.get("comOptremarks"));
				bean1.setStabReqremarks((String) row.get("stabReqremarks"));
				bean1.setPlanMisremarks((String) row.get("planMisremarks"));

				bean1.setReStowCostNo((String) row.get("reStowCostNo"));
				
				bean1.setCreatedBy((String) row.get("created_By"));
				bean1.setApprove_by_reject_by((String) row.get("approve_by_reject_by"));
				bean1.setColor_flag((String) row.get("color_flag"));

				ObjReStowCostbudgetApproveBean.add(bean1);

			}

			Resultbean.setlReStowCostbudgetApproveBean(ObjReStowCostbudgetApproveBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Resultbean;
	}

	@Override
	public ReStowCostbudgetApproveResultBean getValidPortList() {
		ReStowCostbudgetApproveResultBean resultBean = new ReStowCostbudgetApproveResultBean();
		//List<ReStowCostbudgetApproveBean> ValidPortList = new ArrayList<>();
		String getValidPortList = "";
		try {
			getValidPortList = jdbcTemplate.queryForObject(ReStowCostbudgetApproveQueryUtil.GET_VALID_PORT_LIST, String.class);
			resultBean.setGetValidPortList(getValidPortList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}

		return resultBean;
	}
	
	@Override
	public reStowStatisticsBean reStowStatscnt(reStowStatisticsBean objRequestBean) {

		reStowStatisticsBean bean = new reStowStatisticsBean();

		try {
			
			String portCodes = "";

			String year = objRequestBean.getYear();

			if (objRequestBean.getYear().equals("ALL")) {

				objRequestBean.setYear("");
			}
			
			if (objRequestBean.getMonth() == null || "null".equals(objRequestBean.getMonth())) {
			    objRequestBean.setMonth("");
			}
			
			if (objRequestBean.getSectorCode() == null || "null".equals(objRequestBean.getSectorCode())) {
			    objRequestBean.setSectorCode("");
			}
			
			if (objRequestBean.getPortCode() != null && !objRequestBean.getPortCode().equals("")) {
				String[] portArray = objRequestBean.getPortCode().split(",");
				portCodes = Arrays.stream(portArray).map(code ->code.trim())
						.collect(Collectors.joining(","));
			}
			
			

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			Map row = jdbcTemplate.queryForMap(ReStowCostbudgetApproveQueryUtil.GET_RE_STOW_CNTS,
					new Object[] { objRequestBean.getYear(), objRequestBean.getMonth(),objRequestBean.getSectorCode(),portCodes });
//			bean.setAprcnt((Integer) row.get("aprcnt"));
//			bean.setOpencnt((Integer) row.get("opencnt"));
//			bean.setRejcnt(((Integer) row.get("rejcnt")));
//			bean.setTot((Integer) row.get("tot"));
////			bean.setOpenamt((Double) row.get("openamt"));
////			bean.setRejamt((Double) row.get("rejamt"));
////			bean.setApramt((Double) row.get("apramt"));
////			bean.setTolamt((Double) row.get("tolamt"));
//			bean.setOpenamt(((BigDecimal) row.get("openamt")).doubleValue());
//			bean.setRejamt(((BigDecimal) row.get("rejamt")).doubleValue());
//			bean.setApramt(((BigDecimal) row.get("apramt")).doubleValue());
//			bean.setTolamt(((BigDecimal) row.get("tolamt")).doubleValue());

			bean.setAprcnt(row.get("aprcnt") != null ? (Integer) row.get("aprcnt") : 0);
			bean.setOpencnt(row.get("opencnt") != null ? (Integer) row.get("opencnt") : 0);
			bean.setRejcnt(row.get("rejcnt") != null ? (Integer) row.get("rejcnt") : 0);
			bean.setTot(row.get("tot") != null ? (Integer) row.get("tot") : 0);
			bean.setOpenamt(row.get("openamt") != null ? ((BigDecimal) row.get("openamt")).doubleValue() : 0.0);
			bean.setRejamt(row.get("rejamt") != null ? ((BigDecimal) row.get("rejamt")).doubleValue() : 0.0);
			bean.setApramt(row.get("apramt") != null ? ((BigDecimal) row.get("apramt")).doubleValue() : 0.0);
			bean.setTolamt(row.get("tolamt") != null ? ((BigDecimal) row.get("tolamt")).doubleValue() : 0.0);
			bean.setCmOptolamt(row.get("cmOptolamt") != null ? ((BigDecimal) row.get("cmOptolamt")).doubleValue() : 0.0);
			bean.setSttolamt(row.get("sttolamt") != null ? ((BigDecimal) row.get("sttolamt")).doubleValue() : 0.0);
			bean.setPlanOttolamt(row.get("planOttolamt") != null ? ((BigDecimal) row.get("planOttolamt")).doubleValue() : 0.0);
			
			bean.setYear(year);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;
	}

	@Override
	public ReStowCostbudgetApproveResultBean getreStowforAprRejStats(reStowStatisticsBean objRequestBean) {

		ReStowCostbudgetApproveResultBean bean = new ReStowCostbudgetApproveResultBean();
		List<reStowStatisticsBean> obj = new ArrayList<>();
		List<reStowStatisticsBean> objnotaprrejcnt = new ArrayList<>();
		List<reStowStatisticsBean> objaprcnt = new ArrayList<>();
		List<reStowStatisticsBean> objrejcnt = new ArrayList<>();
		List<reStowStatisticsBean> objrestow_port_performance = new ArrayList<>();
		List<reStowStatisticsBean> objrestow_apr_month_year_cost = new ArrayList<>();

		try {

			String portCodes = "";
			String year = objRequestBean.getYear();

			if ("ALL".equals(objRequestBean.getYear())) { // Avoids null pointer
			    objRequestBean.setYear("");
			}

			if (objRequestBean.getMonth() == null || "null".equals(objRequestBean.getMonth())) {
			    objRequestBean.setMonth("");
			}

			if (objRequestBean.getUserName() == null || "null".equals(objRequestBean.getUserName())) {
			    objRequestBean.setUserName("");
			}
			
			if (objRequestBean.getSectorCode() == null || "null".equals(objRequestBean.getSectorCode())) {
			    objRequestBean.setSectorCode("");
			}
			
			if (objRequestBean.getPortCode() != null && !objRequestBean.getPortCode().equals("")) {
				// Split the port codes by comma
				String[] portArray = objRequestBean.getPortCode().split(",");

				// Convert array to SQL-compatible string format ('SARGT','SASCT')
				portCodes = Arrays.stream(portArray).map(code ->code.trim())
						.collect(Collectors.joining(","));
//				portCodes = Arrays.stream(portArray).map(code -> "'" + code.trim() + "'")
//						.collect(Collectors.joining(","));
			}
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			obj = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.GET_APR_REJ,
					new BeanPropertyRowMapper<>(reStowStatisticsBean.class), objRequestBean.getYear(),
					objRequestBean.getMonth(),objRequestBean.getSectorCode(),portCodes);

			objnotaprrejcnt = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.get_notaprrejcnt,
					new BeanPropertyRowMapper<>(reStowStatisticsBean.class), objRequestBean.getYear(),
					objRequestBean.getMonth(),objRequestBean.getUserName(),portCodes,objRequestBean.getSectorCode());
			
			objaprcnt = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.get_aprcnt,
					new BeanPropertyRowMapper<>(reStowStatisticsBean.class), objRequestBean.getYear(),
					objRequestBean.getMonth(),objRequestBean.getUserName(),portCodes,objRequestBean.getSectorCode());
			
			objrejcnt = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.get_rejcnt,
					new BeanPropertyRowMapper<>(reStowStatisticsBean.class), objRequestBean.getYear(),
					objRequestBean.getMonth(),objRequestBean.getUserName(),portCodes,objRequestBean.getSectorCode());
			
			objrestow_port_performance = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.get_restow_port_performance,
					new BeanPropertyRowMapper<>(reStowStatisticsBean.class), objRequestBean.getYear(),
					objRequestBean.getMonth(),objRequestBean.getUserName(),portCodes,objRequestBean.getSectorCode());
			
			objrestow_apr_month_year_cost = jdbcTemplate.query(ReStowCostbudgetApproveQueryUtil.restow_apr_month_year_cost,
					new BeanPropertyRowMapper<>(reStowStatisticsBean.class), objRequestBean.getYear(),objRequestBean.getMonth(),objRequestBean.getUserName());

			bean.setApr_reject_list(obj);
			bean.setObjnotaprrejcnt(objnotaprrejcnt);
			bean.setObjaprcnt(objaprcnt);
			bean.setObjrejcnt(objrejcnt);
			bean.setObjrestowportperformance(objrestow_port_performance);
			bean.setObjrestowaprmonthyearcost(objrestow_apr_month_year_cost);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

}
