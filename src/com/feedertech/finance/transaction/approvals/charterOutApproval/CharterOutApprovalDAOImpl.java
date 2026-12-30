package com.feedertech.finance.transaction.approvals.charterOutApproval;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

@Repository
public class CharterOutApprovalDAOImpl implements CharterOutApprovalDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CharterOutApprovalDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<CharterOutApproval> getInvoiceList(int limit, int offset, String formCode, String userId) {
		System.out.println(formCode);
		System.out.println(userId);
		List<CharterOutApproval> lGeneralInvoiceList = new ArrayList<CharterOutApproval>();
		try {
			lGeneralInvoiceList = jdbcTemplate.query(CharterOutApprovalQueryUtil.GETINVOICELIST, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<CharterOutApproval>(CharterOutApproval.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
		}
		return lGeneralInvoiceList;
	}
	
	@Override
	public boolean saveInvoiceForOwner(CharterOutApproval objInvoiceForOwnerBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sLocation = getLocationForGInvoice(objInvoiceForOwnerBean.getCompanyCode());
		//String sInvoiceNo = generateInvoiceNo(sLocation);
		String sInvoiceNo = jdbcTemplate.queryForObject(CharterOutApprovalQueryUtil.GET_INVOICE_NO, String.class);
		objInvoiceForOwnerBean.setInvoiceNo(sInvoiceNo);
		if ("True".equalsIgnoreCase(objInvoiceForOwnerBean.getBlRelated())) {
			objInvoiceForOwnerBean.setBlRelated("Y");
		}
		else {
			objInvoiceForOwnerBean.setBlRelated("N");
		}
		try{
		jdbcTemplate.update(CharterOutApprovalQueryUtil.SAVE_INVOICE_HDR,
				new Object[] { objInvoiceForOwnerBean.getInvoiceNo(), objInvoiceForOwnerBean.getInvoiceDate(), objInvoiceForOwnerBean.getBlRelated(),
						objInvoiceForOwnerBean.getCustomerName(), objInvoiceForOwnerBean.getSubject(), objInvoiceForOwnerBean.getCurrencyCode(),
						Double.parseDouble(objInvoiceForOwnerBean.getExchangeRate()), objInvoiceForOwnerBean.getVoyage(),
						objInvoiceForOwnerBean.getServiceName(), objInvoiceForOwnerBean.getUnit20(), objInvoiceForOwnerBean.getUnit40(),
						objInvoiceForOwnerBean.getTotalBCamount(), objInvoiceForOwnerBean.getTotalTCamount(), objInvoiceForOwnerBean.getMloName(),
						objInvoiceForOwnerBean.getVesselName(), objInvoiceForOwnerBean.getPol(), objInvoiceForOwnerBean.getPod(),
						objInvoiceForOwnerBean.getCompanyCode(), objInvoiceForOwnerBean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
						AccountsConstants.TRADE_DEBTORS_SG });
		UserLog userLog = userlogDao.userLogForInsert(objInvoiceForOwnerBean, objInvoiceForOwnerBean.getInvoiceNo(), userDetails.getUserId());
		auditLogDao.auditLogForInsert(objInvoiceForOwnerBean, userLog, null);

	 
		isSuccess = saveInvoiceForOwnDetails(sInvoiceNo, objInvoiceForOwnerBean.getDetailList());
		}catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}
	
	public String getLocationForGInvoice(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterOutApprovalQueryUtil.GET_INV_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
	public String generateInvoiceNo(String sLocation) {

		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm,sStatingNo;
		int sGITermLength=0;
		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = "DGI" + sCurrentYear;
			sStatingNo ="DGI"+ sCurrentYear+"00001";
			sGITermLength = (sGITerm.length() + 1);

		} else {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = sLocation + "GI" + sCurrentYear;
			sStatingNo =sLocation+ "GI" +sCurrentYear+"00001";
			sGITermLength = (sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterOutApprovalQueryUtil.GET_INVOICE_NO,
				new Object[] { sStatingNo,sGITermLength,sGITerm, sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}

		return sInvoiceNo;
	}
	
	public boolean saveInvoiceForOwnDetails(String sInvoiceNo, List<CharterOutApprovalDetail> alDetailList) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int slNo = 1;
			for (CharterOutApprovalDetail objInvoiceForOwnerDetail : alDetailList) {
				int iGiDtl = jdbcTemplate.update(CharterOutApprovalQueryUtil.SAVE_INVOICE_DTL,
						new Object[] { sInvoiceNo, slNo, objInvoiceForOwnerDetail.getAccountHead(), objInvoiceForOwnerDetail.getNarration(),
								objInvoiceForOwnerDetail.getBcAmount(), objInvoiceForOwnerDetail.getTcAmount(),
								objInvoiceForOwnerDetail.getSubAccountCode(), objInvoiceForOwnerDetail.getVesselCode(),
								objInvoiceForOwnerDetail.getSectorCode(), objInvoiceForOwnerDetail.getVoyageCode(),
								objInvoiceForOwnerDetail.getEmployeeCode(), objInvoiceForOwnerDetail.getPortCode(),
								objInvoiceForOwnerDetail.getPortSequence(), objInvoiceForOwnerDetail.getDepartmentCode(),
								objInvoiceForOwnerDetail.getAgentCode(), objInvoiceForOwnerDetail.getCountryCode(),
								objInvoiceForOwnerDetail.getCustomerCode(), objInvoiceForOwnerDetail.getSupplierCode(),
								objInvoiceForOwnerDetail.getDesignationCode(), objInvoiceForOwnerDetail.getCostCenter(),
								objInvoiceForOwnerDetail.getCompanyCode(), objInvoiceForOwnerDetail.getQuantityGO(),
								objInvoiceForOwnerDetail.getQuantityFO()

				});
				if (iGiDtl > 0){
					isSuccess = true;
					UserLog userLog = userlogDao.userLogForInsert(objInvoiceForOwnerDetail, sInvoiceNo, userDetails.getUserId());
					auditLogDao.auditLogForInsert(objInvoiceForOwnerDetail, userLog, null);
				}
				else
					isSuccess = false;
				slNo++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}
	
	@Override
	public PrintCharterOutApprovalBean getInvoiceForView(String invoiceNo) {
		PrintCharterOutApprovalBean objInvoiceForOwner = null;
		List<CharterOutApprovalDetail> detailList = new ArrayList<CharterOutApprovalDetail>();
		List<SlotMessageDtlBean> stackUsageList = new ArrayList<SlotMessageDtlBean>();
		List<SlotMessageDtlBean> slotMsgContainerList = new ArrayList<SlotMessageDtlBean>();
		try {
			objInvoiceForOwner = new PrintCharterOutApprovalBean();

			objInvoiceForOwner = jdbcTemplate.queryForObject(CharterOutApprovalQueryUtil.GET_INVOICE_HDR_VIEW, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<PrintCharterOutApprovalBean>(PrintCharterOutApprovalBean.class));

			detailList = jdbcTemplate.query(CharterOutApprovalQueryUtil.GET_INVOICE_DTL_VIEW,
					new Object[] { objInvoiceForOwner.getInvoiceNo() },
					new BeanPropertyRowMapper<CharterOutApprovalDetail>(CharterOutApprovalDetail.class));
		
			if("Y".equalsIgnoreCase(objInvoiceForOwner.getBlRelated())){				
				slotMsgContainerList = slotmessagedtlList(objInvoiceForOwner);
				objInvoiceForOwner.setSlotMsgContainerList(slotMsgContainerList);
			}else if("N".equalsIgnoreCase(objInvoiceForOwner.getBlRelated())
					&& "Stack Usage".equalsIgnoreCase(objInvoiceForOwner.getSubject())){				
				stackUsageList = jdbcTemplate.query(CharterOutApprovalQueryUtil.GET_INVOICE_STACK_USAGE_DTL_VIEW,
						new Object[] { objInvoiceForOwner.getInvoiceNo() },
						new BeanPropertyRowMapper<SlotMessageDtlBean>(SlotMessageDtlBean.class));
				
				objInvoiceForOwner.setStackUsageContList(stackUsageList);
				
				
			}
			 

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterOutApprovalQueryUtil.GET_INVOICE_DTL_TOTAL,
					new Object[] { invoiceNo });
			for (Map row : rows) {
				objInvoiceForOwner.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objInvoiceForOwner.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());
			}
			
			objInvoiceForOwner.setDetailList(detailList);
			
			objInvoiceForOwner.setTotalTCAmountInWords(CommonUtil.currencyInWords(objInvoiceForOwner.getTotalTCamount(), objInvoiceForOwner.getCurrencyName()));
			objInvoiceForOwner.setTotalBCAmountInWords(CommonUtil.currencyInWords(objInvoiceForOwner.getTotalBCamount(), objInvoiceForOwner.getCompanyCurrency()));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data:::", e);
		}
		return objInvoiceForOwner;
	}
	
	public List<SlotMessageDtlBean> slotmessagedtlList(PrintCharterOutApprovalBean invoice)  {
		List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<SlotMessageDtlBean>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {
			blNo = invoice.getBl();
			LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

			voyage = invoice.getVoyage();
			String slotmsgquery = CharterOutApprovalQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol()
					+ "' and mlo_code='" + loadingSummaryContainerBean.getMlo() + "'";

			objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<SlotMessageDtlBean>(
					SlotMessageDtlBean.class));

			System.out.println("Cont dtl = " + slotmsgquery + " and BILL_NO = '" + blNo + "'");

			if (objSlotdtllist.size() == 0) {

				if (!loadingSummaryContainerBean.getFpod().equals("-")) {
					slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getFpod() + "'";
				} else {
					slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getPod() + "'";
				}

				if (!loadingSummaryContainerBean.getPortSequence().equals("-")) {
					slotmsgquery = slotmsgquery + " and PORT_SEQUENCE = '" + loadingSummaryContainerBean.getPortSequence() + "'";
				}

				if (!loadingSummaryContainerBean.getSlotId().equals("-")) {
					slotmsgquery = slotmsgquery + " and SLOT = '" + loadingSummaryContainerBean.getSlotId() + "'";
				}

				String stack = loadingSummaryContainerBean.getStack();
				if (!stack.equals("-")) {
					if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
						stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
					}

					slotmsgquery = slotmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
				}

				slotmsgquery = slotmsgquery + " and BILL_NO is null ";

				System.out.println("Cont dtl 1 = " + slotmsgquery);

				objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<SlotMessageDtlBean>(SlotMessageDtlBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Slot Msg data :::", e);
		}
		return objSlotdtllist;
	}
	
	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, "
				+ " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));

				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);

			}

		}
		return objLoadingSummaryBean;

	}
	
	// code added for mail
		@Override
		public BunkerRateEmployeeBean getUserMail(String userId) {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
			try {
				objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userId },
						new BeanPropertyRowMapper<BunkerRateEmployeeBean>(BunkerRateEmployeeBean.class));

			} catch (DataAccessException e) {
				//LOGGER.error("Error in Fetching user mail::", e);
			}
			return objEmployeeBean;
		}

		@Override
		public String getPayerMail(String payerId) {
			String sPayerMail = "";
			try {
				sPayerMail = jdbcTemplate.queryForObject(CharterOutApprovalQueryUtil.GETPAYERMAILID, new Object[] { payerId }, String.class);

			} catch (DataAccessException e) {
				//LOGGER.error("Error in Fetching user mail::", e);
			}
			return sPayerMail;
		}
		
		
		@Override
		public boolean ApproveVoucher(String invoiceNo) {
			boolean success = false;
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				String giInvoiceNo = generateGeneralInvoiceNo(AccountsConstants.OWNERS_COMPANY_CODE);
				
			int giHdr=	jdbcTemplate.update(CharterOutApprovalQueryUtil.InsertGeneralInvoiceHdr,
						new Object[] { giInvoiceNo, userId, invoiceNo });
			
			int gidtl=	jdbcTemplate.update(CharterOutApprovalQueryUtil.InsertGeneralInvoiceDtl,
					new Object[] { giInvoiceNo, invoiceNo });
			
			String journalNumber = generateJournalNumber(AccountsConstants.OWNERS_COMPANY_CODE);
			 
			String sRefNo = getRefernceNo(AccountsConstants.OWNERS_COMPANY_CODE, journalNumber);
			
			
			int JvHdr=	jdbcTemplate.update(CharterOutApprovalQueryUtil.InsertJournalVoucherHdr,
					new Object[] { journalNumber, userId,sRefNo, invoiceNo });
			
			int Jvdtlr=	jdbcTemplate.update(CharterOutApprovalQueryUtil.InsertJournalVoucherDtl,
					new Object[] { journalNumber,  sRefNo, invoiceNo ,journalNumber,  sRefNo, invoiceNo });
			
			int updateStaus=	jdbcTemplate.update(CharterOutApprovalQueryUtil.updateStatus,
					new Object[] { "APPROVED",  journalNumber, giInvoiceNo ,invoiceNo });
			
			success=true;
			} catch (DataAccessException e) {
				//LOGGER.error("Error in Fetching user mail::", e);
			} catch (CustomException e) {
				e.printStackTrace();
			}
			return success;
		}
		
		public String generateGeneralInvoiceNo(String sLocation) {

			String sInvoiceNo = "";
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocation = sLocation.substring(0, 2);
			String sGITerm,sStatingNo;
			int sGITermLength=0;
		 
				sCurrentYear = sCurrentYear.substring(2);
				sGITerm =  "OGI" + sCurrentYear;
				sStatingNo = "OGI" +sCurrentYear+"00001";
				sGITermLength = (sGITerm.length() + 1);
		 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_NO_FOR_OWNERS,
					new Object[] { sStatingNo,sGITermLength,sGITerm, sGITermLength, sGITerm + '%' });
			for (Map row : rows) {
				sInvoiceNo = (String) row.get("INVOICE_NO");
			}

			return sInvoiceNo;
		}
		
		
		public String generateJournalNumber(String sCompanyCode) {

			String sLocnName="";
			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
					new Object[] {sCompanyCode});
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}
			sLocnName = sLocnName.substring(0, 2);
			
			String journalNo = "";
			String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";
			try {
				String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
				sCurrentYear = sCurrentYear.substring(2);

				if (!sLocnName.equalsIgnoreCase("DU")) {
					sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
					sJVLocn = sLocnName+"JV";
					sJVYear = sLocnName+"JV" + sCurrentYear;				
					sJVstartingNo = sLocnName+"JV" + sCurrentYear+"00001";
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
							new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				} else {
					sJVYearWithLike = "MJV" + sCurrentYear + "%";
					sJVYear = "MJV" + sCurrentYear;
					sJVLocn = "MJV";
					sJVstartingNo = "MJV" + sCurrentYear+"00001";
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO,
							new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}

			} catch (DataAccessException e) {
			}
			return journalNo;
		}
		
		
		public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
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
		
		
		 

		@Override
		public boolean RejectVoucSher(String invoiceNo) {
			boolean isSuccess = false;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Email email = new Email();
			// get user mail
			BunkerRateEmployeeBean objEmployeeBean =getUserMail(userDetails.getUserId());

			// get payer email
			String userMailId = objEmployeeBean.getEmployeeEmailId();
			String sPayerMailId = "appsupport@marsaocean.com";
			String[] toEmailIds =  null;
			email.setSubject("Charter Invoice Rejected ");

			 

				toEmailIds = sPayerMailId.split(",");
				email.setFromEmailAddress(userMailId);
				email.setToEmailAddress(toEmailIds);
			 
				String text = "";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterOutApprovalQueryUtil.getSubject, new Object[] { invoiceNo });
				for (Map row : rows) {
					text = (String) row.get("subject");
				}
				 
			
			StringBuffer sb = new StringBuffer();


			sb.append("Dear Sir / Madam ," + "\n\n\n");
			sb.append( "Charter invoice rejected : " +text + " \n\n");

			sb.append("Best Regards" + "\n\n");

			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n\n"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n\n");
			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n\n");
			sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\n\nF: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "\n\nEmail: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

			email.setBodyText(sb.toString());
			int updateStaus=	jdbcTemplate.update(CharterOutApprovalQueryUtil.updateStatus,
					new Object[] { "REJECTED",  null, null ,invoiceNo });
			
			try {
				MailUtility.sendMail(email,"" );
				isSuccess = true;
			} catch (Exception e) {
				e.printStackTrace();
				isSuccess = false;
			}

			return isSuccess;
		}
 


	
}