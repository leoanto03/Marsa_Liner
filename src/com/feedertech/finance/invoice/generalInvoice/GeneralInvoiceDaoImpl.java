package com.feedertech.finance.invoice.generalInvoice;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.coastalCommission.CoastalCommissionBean;
import com.feedertech.finance.controlscreen.coastalCommission.CoastalCommissionQueryUtil;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceIssuerBankDetail;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.operations.documentation.BillOfLaddingQueryUtill;
import com.feedertech.operations.documentation.BillOfLaddingResultBean;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.swapmaster.SwapMasterQueryUtil;


@Repository
public class GeneralInvoiceDaoImpl implements GeneralInvoiceDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(GeneralInvoiceDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	JournalVoucherDAO jvDao;
	
	
	@Autowired
	private EInvoiceSubmission eInvoiceSubmission;
	
	
	@Autowired
	private EInvoiceSubmissionProduction eInvoiceSubmissionProd;
	
	@Autowired
	CommonUtilityService commonUtilityService;

	@Override
	public List<GeneralInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) {
		List<GeneralInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			String formCode1 = "F0191";
			if (userId.equalsIgnoreCase("E685") || userId.equalsIgnoreCase("E751") || userId.equalsIgnoreCase("E1349") || userId.equalsIgnoreCase("E1348") || userId.equalsIgnoreCase("E1347") || userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E754") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E865")  || userId.equalsIgnoreCase("E1441") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1144") || userId.equalsIgnoreCase("E1151") || userId.equalsIgnoreCase("E1229") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1245") || userId.equalsIgnoreCase("E1452") || userId.equalsIgnoreCase("E1253") || userId.equalsIgnoreCase("E1352") || userId.equalsIgnoreCase("E1401") || userId.equalsIgnoreCase("E1414")) {
				lGeneralInvoiceList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETGENERALINVOICELISTNEW_SING_USER, new Object[] { formCode1, userId }, new BeanPropertyRowMapper<>(
						GeneralInvoiceBean.class));//GETGENERALINVOICELIST
			} else {
				lGeneralInvoiceList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETGENERALINVOICELISTNEW, new Object[] { formCode1, userId }, new BeanPropertyRowMapper<>(
						GeneralInvoiceBean.class));//GETGENERALINVOICELIST				
			}
			try {
				GeneralInvoiceBean beanLog = new GeneralInvoiceBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lGeneralInvoiceList;
	}
	
	
	@Override
	public List<GeneralInvoiceBean> getEInvoiceList(int limit, int offset, String formCode, String userId) {
		List<GeneralInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			String formCode1 = "F0191";
			lGeneralInvoiceList = jdbcTemplate.query(GeneralInvoiceQueryUtil.getEInvoiceList,new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			
		}
		return lGeneralInvoiceList;
	}
	

	@Override
	public List<GeneralInvoiceBean> getGeneralInvoiceListAll(int limit, int offset, String formCode, String userId) {
		List<GeneralInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			String formCode1 = "F0191";
			if (userId.equalsIgnoreCase("E685") || userId.equalsIgnoreCase("E751") || userId.equalsIgnoreCase("E1349") || userId.equalsIgnoreCase("E1348") || userId.equalsIgnoreCase("E1347") || userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E754") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E865") || userId.equalsIgnoreCase("E1441") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1144") || userId.equalsIgnoreCase("E1151") || userId.equalsIgnoreCase("E1229") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1245") || userId.equalsIgnoreCase("E1452") || userId.equalsIgnoreCase("E1253") || userId.equalsIgnoreCase("E1352") || userId.equalsIgnoreCase("E1401") || userId.equalsIgnoreCase("E1414")) {
				lGeneralInvoiceList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETGENERALINVOICELISTALL_NEW_SING_USER, new Object[] { formCode1, userId }, new BeanPropertyRowMapper<>(
						GeneralInvoiceBean.class));//GETGENERALINVOICELIST
			} else {
				lGeneralInvoiceList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETGENERALINVOICELISTALL_NEW, new Object[] { formCode1, userId }, new BeanPropertyRowMapper<>(
						GeneralInvoiceBean.class));//GETGENERALINVOICELIST				
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lGeneralInvoiceList;
	}

	@Override
	public List<GeneralInvoiceBean> getMloMaster(String sCustomerCode, String sPol) {
		List<GeneralInvoiceBean> lMLOList = new ArrayList<>();
		try {
			if (!"null".equalsIgnoreCase(sPol) && sPol != null && !sPol.isEmpty()) {
				lMLOList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETMLOLISTBYPOL, new Object[] { sCustomerCode, sPol }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			} else {
				lMLOList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETMLOLIST, new Object[] { sCustomerCode }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in MLO LIST", e);
		}
		return lMLOList;
	}
	
	@Override
	public List<GeneralInvoiceBean> getMloListNew(String sCustomerCode, String sPol) {
		List<GeneralInvoiceBean> lMLOList = new ArrayList<>();
		try {
			
				lMLOList = jdbcTemplate.query(GeneralInvoiceQueryUtil.getMloListNew, new Object[] { sCustomerCode }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in MLO LIST", e);
		}
		return lMLOList;
	}

	@Override
	public List<GeneralInvoiceBean> getCustomerList() {
		List<GeneralInvoiceBean> lCustomerList = new ArrayList<>();
		try {
			lCustomerList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETCUSTOMERLIST, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lCustomerList;
	}

	@Override
	public List<GeneralInvoiceBean> getQuotationList(String customerName, String sPol, String sPod) {
		List<GeneralInvoiceBean> lCustomerList = new ArrayList<>();
		try {

			String cond = "union  select 'NIL' as id,'NIL' as text  order by id";
			String customquery = GeneralInvoiceQueryUtil.GETQUOTATIONLIST;

			lCustomerList = jdbcTemplate.query(customquery, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch ( Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lCustomerList;
	}

	@Override
	public List<GeneralInvoiceBean> getCustomerListByVoyage(String voyageCode) {
		List<GeneralInvoiceBean> lCustomerList = new ArrayList<>();
		try {
			if (voyageCode != null && !voyageCode.isEmpty()) {
				lCustomerList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETCUSTOMERLISTBYVOYAGE, new Object[] { voyageCode }, new BeanPropertyRowMapper<>(
						GeneralInvoiceBean.class));
			} else {
				lCustomerList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETCUSTOMERLIST, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lCustomerList;
	}

	@Override
	public List<GeneralInvoiceBean> getVesselList() {
		List<GeneralInvoiceBean> lVoyageVesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.getCompanyCode().equalsIgnoreCase("C0029") ) {
		 lVoyageVesselList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETVESSELLIST+"  where vessel_code in (select distinct vessel_id from voyage where sector_id in (select sector_code from sector_master where malaysia_sector='Y')) ", new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}else {
			lVoyageVesselList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETVESSELLIST, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lVoyageVesselList;
	}
	
	@Override
	public List<GeneralInvoiceBean> getVesselListFilter(String companyCode) {
		List<GeneralInvoiceBean> lVoyageVesselList = new ArrayList<>();
		try {
			if (companyCode.equalsIgnoreCase("C0029") && !"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(companyCode)) ) {
		 lVoyageVesselList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETVESSELLIST+"  where vessel_code in (select distinct vessel_id from voyage where sector_id  in (select sector_code from sector_master where malaysia_sector='Y')) ", new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}else {
			lVoyageVesselList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETVESSELLIST, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lVoyageVesselList;
	}

	@Override
	public List<GeneralInvoiceBean> getVoyageList(String vesselCode) {
		List<GeneralInvoiceBean> lvesselList = new ArrayList<>();
		try {
			lvesselList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETVOYAGELIST, new Object[] { vesselCode }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lvesselList;
	}

	@Override
	public List<GeneralInvoiceBean> getportList(String sVoyageCode) {
		List<GeneralInvoiceBean> lPortList = new ArrayList<>();
		try {
			lPortList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETPORTLIST, new Object[] { sVoyageCode }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lPortList;
	}

	@Override
	public List<GeneralInvoiceBean> getAccountHeadList() {
		List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {
				lAccountHeadList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETACCOUNTHEADLIST, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}
			// ADDED BY SUG
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				lAccountHeadList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETACCOUNTHEADLISTFORMALAYSIANCOMPANY+ " order by text ASC ", new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}
			else {
				lAccountHeadList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETACCOUNTHEADLIST_OTHERS+ " order by acct_head_name ASC ", new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lAccountHeadList;
	}
	
	@Override
	public List<GeneralInvoiceBean> getAccountHeadListFilter() {
		List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();
		try {
				lAccountHeadList = jdbcTemplate.query(" select * from ( "+GeneralInvoiceQueryUtil.GETACCOUNTHEADLIST_OTHERS+ " union "
						+ " select acct_head_code ||  ' - ' || acct_head_name as text, acct_head_code as id  from account_head_master"
						+ "  where acct_head_status = 'Y' and  acct_head_code in ('50130013','50010002','40000001','40020001') order by id ASC) t", new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lAccountHeadList;
	}

	@Override
	@Transactional
	public GeneralInvoiceResultBean saveGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode) {
		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
	
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// String userId = userDetails.getUserId();
		
		String sLocation = getLocationForGeneralInvoice(objGeneralInvoiceBean.getCompanyCode());
		String sInvoiceNo = generateGeneralInvoiceNo(sLocation,objGeneralInvoiceBean.getInvoiceDate());
		System.out.println("Inv Date "+  objGeneralInvoiceBean.getInvoiceDate() + " Inv No "+ sInvoiceNo);
		objGeneralInvoiceBean.setInvoiceNo(sInvoiceNo);

		String Customer = objGeneralInvoiceBean.getCustomerName();
		String InvoiceDate = objGeneralInvoiceBean.getInvoiceDate();

		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
			objGeneralInvoiceBean.setBlRelated("Y");
		} else {
			objGeneralInvoiceBean.setBlRelated("N");
		}
		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getDfRelated())) {
			objGeneralInvoiceBean.setDfRelated("Y");
		} else {
			objGeneralInvoiceBean.setDfRelated("N");
		}
		try {
			String accounthead = "";
			if(objGeneralInvoiceBean.getMloName().matches("PHMM0002|PHYU0005") ){
				objGeneralInvoiceBean.setCurrencyName("AED");
				objGeneralInvoiceBean.setExchangeRate(3.6725+"");
			}
			if(objGeneralInvoiceBean.getMloName().matches("PCOS0021") ){
				objGeneralInvoiceBean.setCurrencyName("AED");
				objGeneralInvoiceBean.setExchangeRate(3.6725+"");
			}
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloName().equalsIgnoreCase("PGLO0032")) {
				objGeneralInvoiceBean.setMloName("VGLO0005");
			}
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloName().equalsIgnoreCase("PGLO0025")) {
				objGeneralInvoiceBean.setMloName("VGLO0004");
			}
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloName().equalsIgnoreCase("PGFS0002")) {
				objGeneralInvoiceBean.setMloName("VGFS0002");
			}
			
			if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
				for (GeneralInvoiceDetailBean bean : objGeneralInvoiceBean.getGIDtl()) {
					if(objGeneralInvoiceBean.getMloName().matches("PHMM0002|PHYU0005") ){
						bean.setTcAmount( bean.getBcAmount() * 3.6725);	
					}
					if(objGeneralInvoiceBean.getMloName().matches("PCOS0021") ){
						bean.setTcAmount( bean.getBcAmount() * 3.6725);
						bean.setTcAmount(CommonUtil.roundOffValue(bean.getTcAmount(), 2).doubleValue());
					}
					if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {
						TCamt += bean.getBcAmount() * Double.parseDouble(objGeneralInvoiceBean.getExchangeRate());
					} else {
						TCamt += bean.getTcAmount();
					}
					
					System.out.println("Tc amt " + bean.getTcAmount());
					BCamt += bean.getBcAmount();
					System.out.println("Bc amt " + bean.getBcAmount());

					if (objGeneralInvoiceBean.getCompanyCode().equals("C0001") || objGeneralInvoiceBean.getCompanyCode().equals("C0029")) {
						TCamt += checkDoubleData(bean.getVatTcAmount());
						BCamt += checkDoubleData(bean.getVatBcAmount());
					}
				}
				
				double localExRate = commonUtilityService.getLocalCurrencyExRate(objGeneralInvoiceBean.getInvoiceDate());
				
				objGeneralInvoiceBean.setTotalBCamount(BCamt);
				objGeneralInvoiceBean.setTotalTCamount(TCamt);
				objGeneralInvoiceBean.setLocalAmount(BCamt * localExRate);
				System.out.println(BCamt * localExRate);
			if(BCamt>0 && TCamt>0 && Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()) !=0){	
				if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") 
						&& (objGeneralInvoiceBean.getMloName().equalsIgnoreCase("VGLO0004")  || objGeneralInvoiceBean.getMloName().equalsIgnoreCase("VGLO0005")  || objGeneralInvoiceBean.getMloName().equalsIgnoreCase("VGFS0002") )   ) {
				//if(BCamt>0){	
				jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
						new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(),objGeneralInvoiceBean.getDfRelated(),
								objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getQuotationNumber(), objGeneralInvoiceBean.getSubject(),
								objGeneralInvoiceBean.getCurrencyName(), Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), objGeneralInvoiceBean.getVoyage(),
								objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(), BCamt, TCamt,
								objGeneralInvoiceBean.getMloName(), objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(),
								objGeneralInvoiceBean.getCompanyCode(), objGeneralInvoiceBean.getBl(), userId, AccountsConstants.TRADE_CREDITORS_AH,
								AccountsConstants.TRADE_CREDITORS_SG, objGeneralInvoiceBean.getFpod(), mode,objGeneralInvoiceBean.getSubslot(),objGeneralInvoiceBean.getWorkOrder(),objGeneralInvoiceBean.getLocalAmount() });
				// UserLog userLog =
				// userlogDao.userLogForInsert(objGeneralInvoiceBean,
				// objGeneralInvoiceBean.getInvoiceNo(), userId);
				// auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog,
				// null);
				}
				else {
					jdbcTemplate.update(
							GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
							new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(),objGeneralInvoiceBean.getDfRelated(),
									objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getQuotationNumber(), objGeneralInvoiceBean.getSubject(),
									objGeneralInvoiceBean.getCurrencyName(), Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), objGeneralInvoiceBean.getVoyage(),
									objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(), BCamt, TCamt,
									objGeneralInvoiceBean.getMloName(), objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(),
									objGeneralInvoiceBean.getCompanyCode(), objGeneralInvoiceBean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
									AccountsConstants.TRADE_DEBTORS_SG, objGeneralInvoiceBean.getFpod(), mode,objGeneralInvoiceBean.getSubslot(),objGeneralInvoiceBean.getWorkOrder(),objGeneralInvoiceBean.getLocalAmount() });
				}
				if ((objGeneralInvoiceBean.getBlRelated() == "Y") && (objGeneralInvoiceBean.getBl() != null)) {
					if (objGeneralInvoiceBean.getBl().length() > 0) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBL, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getBl() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
				
				if ((objGeneralInvoiceBean.getDfRelated() == "Y") && (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceBean.getDfbl())) || 
						!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceBean.getDflo())))) {
					if (objGeneralInvoiceBean.getDfbl().length() > 0 || objGeneralInvoiceBean.getDflo().length()>0 ) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBLDF, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getDfbl(),objGeneralInvoiceBean.getDflo(),objGeneralInvoiceBean.getQuotationNumber() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
                 
				

				isSuccess = saveGeneralInvoiceCreditHeaderProcedureCall(objGeneralInvoiceBean);

				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean.getGIDtl(), objGeneralInvoiceBean, userId);
				

				generalInvoiceResultBean.setCode(sInvoiceNo);
				generalInvoiceResultBean.setInvAmount(BCamt);
				
			}
				generalInvoiceResultBean.setSuccess(isSuccess);
				 if (BCamt==0 && TCamt==0) {
					generalInvoiceResultBean.setMessage("BC & TC amount should not be zero!");					
				} else if (BCamt==0) {
					generalInvoiceResultBean.setMessage("BC amount should not be zero!");					
				} else if (TCamt==0) {
					generalInvoiceResultBean.setMessage("TC amount should not be zero!");					
				} 
				else if (Double.parseDouble(objGeneralInvoiceBean.getExchangeRate())==0) {
					generalInvoiceResultBean.setMessage("Exchange rate should not be zero!");					
				} 
			} else {
				generalInvoiceResultBean.setMessage(accounthead);
				generalInvoiceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL, new Object[] { sInvoiceNo });
			jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL_DF, new Object[] { sInvoiceNo });
		    jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo });
		    jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_HDR, new Object[] { sInvoiceNo });
		    jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GI_GENERAL_LEDGER_ENTRY, new Object[] { sInvoiceNo });
		    if (e.getCause() != null) {
				String exce = e.getCause().toString();
				generalInvoiceResultBean.setMessage(exce.replace( "org.postgresql.util.PSQLException: ERROR:", " "));
				generalInvoiceResultBean.setSuccess(false);
			}
			if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("gi_invno_ukey")) {
				generalInvoiceResultBean.setMessage("Duplicate values occured.");
			}
		} 
		return generalInvoiceResultBean;
	}
	
	
	

	// print preview save

	@Override
	@Transactional
	public GeneralInvoiceResultBean saveGeneralInvoicePreview(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode) {
		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// String userId = userDetails.getUserId();
		String sLocation = getLocationForGeneralInvoice(objGeneralInvoiceBean.getCompanyCode());
		String sInvoiceNo = generateGeneralInvoiceNo(sLocation,objGeneralInvoiceBean.getInvoiceDate());
		objGeneralInvoiceBean.setInvoiceNo(sInvoiceNo);

		String Customer = objGeneralInvoiceBean.getCustomerName();
		String InvoiceDate = objGeneralInvoiceBean.getInvoiceDate();

		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
			objGeneralInvoiceBean.setBlRelated("Y");
		} else {
			objGeneralInvoiceBean.setBlRelated("N");
		}
		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getDfRelated())) {
			objGeneralInvoiceBean.setDfRelated("Y");
		} else {
			objGeneralInvoiceBean.setDfRelated("N");
		}
		jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_HDR_DRAFT, new Object[] {});
		jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_DTL_DRAFT, new Object[] {});
		jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_BL_DRAFT, new Object[] {});
		jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_BL_DRAFT_DF, new Object[] {});
		try {
			String accounthead = "";
			/*
			 * if(objGeneralInvoiceBean.getCompanyCode().equals("C0001")){ for
			 * (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean :
			 * objGeneralInvoiceBean.getGIDtl()) { int serviceType =
			 * jdbcTemplate
			 * .queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE,new
			 * Object[]{
			 * objGeneralInvoiceDetailBean.getAccountHead()},Integer.class);
			 * if(serviceType==0){ accounthead=
			 * " VAT account not mapped for account "
			 * +objGeneralInvoiceDetailBean.getAccountHead(); } } }
			 */
			if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
				for (GeneralInvoiceDetailBean bean : objGeneralInvoiceBean.getGIDtl()) {
					TCamt += bean.getTcAmount();
					BCamt += bean.getBcAmount();
					if (objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
						TCamt += checkDoubleData(bean.getVatTcAmount());
						BCamt += checkDoubleData(bean.getVatBcAmount());
					}
				}
				objGeneralInvoiceBean.setTotalBCamount(BCamt);
				objGeneralInvoiceBean.setTotalTCamount(TCamt);
				jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR_DRAFT,
						new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(),objGeneralInvoiceBean.getDfRelated(),
								objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getQuotationNumber(), objGeneralInvoiceBean.getSubject(),
								objGeneralInvoiceBean.getCurrencyName(), Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), objGeneralInvoiceBean.getVoyage(),
								objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(), BCamt, TCamt,
								objGeneralInvoiceBean.getMloName(), objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(),
								objGeneralInvoiceBean.getCompanyCode(), objGeneralInvoiceBean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
								AccountsConstants.TRADE_DEBTORS_SG, objGeneralInvoiceBean.getFpod(), mode,objGeneralInvoiceBean.getWorkOrder() });
				// UserLog userLog =
				// userlogDao.userLogForInsert(objGeneralInvoiceBean,
				// objGeneralInvoiceBean.getInvoiceNo(), userId);
				// auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog,
				// null);

				if ((objGeneralInvoiceBean.getBlRelated() == "Y") && (objGeneralInvoiceBean.getBl() != null)) {
					if (objGeneralInvoiceBean.getBl().length() > 0) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADD_BL_DRAFT, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getBl() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
				
				if ((objGeneralInvoiceBean.getDfRelated() == "Y") && (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceBean.getDfbl())) || 
						!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceBean.getDflo())))) {
					if (objGeneralInvoiceBean.getDfbl().length() > 0 || objGeneralInvoiceBean.getDflo().length()>0 ) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADD_BL_DRAFT_DF, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getDfbl(),objGeneralInvoiceBean.getDflo() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
				
				isSuccess = saveGeneralInvoiceDetailsPreview(sInvoiceNo, objGeneralInvoiceBean.getGIDtl(), objGeneralInvoiceBean, userId);
				generalInvoiceResultBean.setSuccess(isSuccess);

			} else {
				generalInvoiceResultBean.setMessage(accounthead);
				generalInvoiceResultBean.setSuccess(false);
			}
		} catch (DuplicateKeyException e) {
			e.printStackTrace();
			if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("gi_invno_ukey")) {
				generalInvoiceResultBean.setMessage("Duplicate values occured.");
			}
		}
		generalInvoiceResultBean.setCode(sInvoiceNo);
		return generalInvoiceResultBean;
	}

	@Override
	public GeneralInvoiceResultBean checkDuplicateInvoice(GeneralInvoiceBean objGeneralInvoiceBean) {
		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sLocation = getLocationForGeneralInvoice(objGeneralInvoiceBean.getCompanyCode());
		String sInvoiceNo = generateGeneralInvoiceNo(sLocation,objGeneralInvoiceBean.getInvoiceDate());
		objGeneralInvoiceBean.setInvoiceNo(sInvoiceNo);

		String Customer = objGeneralInvoiceBean.getCustomerName();
		String InvoiceDate = objGeneralInvoiceBean.getInvoiceDate();

		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
			objGeneralInvoiceBean.setBlRelated("Y");
		} else {
			objGeneralInvoiceBean.setBlRelated("N");
		}
		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getDfRelated())) {
			objGeneralInvoiceBean.setDfRelated("Y");
		} else {
			objGeneralInvoiceBean.setDfRelated("N");
		}
		try {
			String accounthead = "";
			/*
			 * if(objGeneralInvoiceBean.getCompanyCode().equals("C0001")){ for
			 * (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean :
			 * objGeneralInvoiceBean.getGIDtl()) { int serviceType =
			 * jdbcTemplate
			 * .queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE,new
			 * Object[]{
			 * objGeneralInvoiceDetailBean.getAccountHead()},Integer.class);
			 * if(serviceType==0){ accounthead=
			 * " VAT account not mapped for account "
			 * +objGeneralInvoiceDetailBean.getAccountHead(); } } }
			 */
			if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
				for (GeneralInvoiceDetailBean bean : objGeneralInvoiceBean.getGIDtl()) {
					TCamt += bean.getTcAmount();
					BCamt += bean.getBcAmount();
					if (objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
						TCamt += checkDoubleData(bean.getVatTcAmount());
						BCamt += checkDoubleData(bean.getVatBcAmount());
					}
				}

				int Count = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CHECK_VALID_INVOICE,
						new Object[] { objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getCustomerName(), BCamt, userDetails.getUserId() }, Integer.class);

				if (Count > 0) {
					generalInvoiceResultBean.setSuccess(true);

				} else {
					generalInvoiceResultBean.setMessage("Dupliacte Invoice");
					generalInvoiceResultBean.setSuccess(false);
				}
			} else {
				generalInvoiceResultBean.setMessage(accounthead);
				generalInvoiceResultBean.setSuccess(false);
			}
		} catch (DuplicateKeyException e) {
			e.printStackTrace();
			if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("gi_invno_ukey")) {
				generalInvoiceResultBean.setMessage("Duplicate values occured.");
			}
		}
		generalInvoiceResultBean.setCode(sInvoiceNo);
		return generalInvoiceResultBean;
	}

	@Override
	public GeneralInvoiceResultBean getVatAccountGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean) {

		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sLocation = getLocationForGeneralInvoice(objGeneralInvoiceBean.getCompanyCode());
		String sInvoiceNo = generateGeneralInvoiceNo(sLocation,objGeneralInvoiceBean.getInvoiceDate());
		objGeneralInvoiceBean.setInvoiceNo(sInvoiceNo);

		try {
			String accounthead = "";
			if (objGeneralInvoiceBean.getCompanyCode().equals("C0001") || objGeneralInvoiceBean.getCompanyCode().equals("C0029") || objGeneralInvoiceBean.getCompanyCode().equals("C0033")) {
				for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : objGeneralInvoiceBean.getGIDtl()) {
					int serviceType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE, new Object[] { objGeneralInvoiceDetailBean.getAccountHead() },
							Integer.class);
					if (serviceType == 0) {
						accounthead = " VAT account not mapped for account " + objGeneralInvoiceDetailBean.getAccountHead();
					}
				}

				if (accounthead.isEmpty()) {
					for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : objGeneralInvoiceBean.getGIDtl()) {
						GeneralInvoiceBean obj = new GeneralInvoiceBean();
						if ((objGeneralInvoiceBean.getBlRelated() == "Y") && (objGeneralInvoiceBean.getBl() != null)) {
							if (objGeneralInvoiceBean.getBl().length() > 0) {
								obj = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_BL_POL, new Object[] { objGeneralInvoiceBean.getBl() }, new BeanPropertyRowMapper<>(
										GeneralInvoiceBean.class));
							}
						} else {
							obj.setPol(objGeneralInvoiceBean.getPol());
							obj.setPod(objGeneralInvoiceBean.getPod());
						}

						String clientType = "";
						try {

							clientType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CLIENT_TYPE, new Object[] { objGeneralInvoiceBean.getMloName() }, String.class);

						} catch (Exception e) {
							generalInvoiceResultBean.setMessage("Please select payer");
							generalInvoiceResultBean.setSuccess(false);

							return generalInvoiceResultBean;
						}

						String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE, new Object[] { objGeneralInvoiceDetailBean.getAccountHead() },
								String.class);

						String serviceProvided = "";

						if (obj.getPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
								&& obj.getPol().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) { // UAE
																																				// PORTS
																																				// check..
							serviceProvided = "domestic";

						} else if (!obj.getPod().isEmpty() && !obj.getPol().isEmpty()) {

							if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
								serviceProvided = "Both";

							} else {

								if (obj.getPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
																																				// PORTS
																																				// check..
									serviceProvided = "domestic";
								else
									serviceProvided = "international";
							}
						}

						String tax_perc = "0";
						String taxAccount = "";
						String tax_type = "";
						List<Map<String, Object>> rows = null;
						if (!CommonUtil.checkEmptyString(serviceProvided).isEmpty()) {
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX, new Object[] { serviceType, serviceProvided, clientType });
						} else if(objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE, new Object[] { serviceType, clientType });

						} else if(objGeneralInvoiceBean.getCompanyCode().equals("C0029")){
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE_MALSIYA, new Object[] { serviceType, clientType });

						}
						else if(objGeneralInvoiceBean.getCompanyCode().equals("C0033")){
							rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE_MALSIYA, new Object[] { serviceType, clientType });

						}
						GeneralInvoiceBean bean = new GeneralInvoiceBean();
						for (Map row : rows) {
							if (row.get("tax_type") != null) {

								tax_type = String.valueOf(row.get("tax_type"));
								tax_perc = row.get("tax_perc").toString().trim();
								taxAccount = row.get("tax_account_id").toString().trim();

								double tctax = objGeneralInvoiceDetailBean.getTcAmount() * (Double.parseDouble(tax_perc) / 100);

								double bctax = objGeneralInvoiceDetailBean.getBcAmount() * (Double.parseDouble(tax_perc) / 100);
								bean.setVatType(tax_type);
								bean.setVatTcAmount(tctax);
								bean.setVatBcAmount(bctax);
								bean.setVatPerc(tax_perc);
								bean.setVatAccount(taxAccount);
							}
						}

						generalInvoiceResultBean.setbGeneralInvoice(bean);
						generalInvoiceResultBean.setSuccess(true);
					}

				} else {
					generalInvoiceResultBean.setMessage(accounthead);
					generalInvoiceResultBean.setSuccess(false);
				}
			}
		} catch (DuplicateKeyException e) {
			e.printStackTrace();

		}

		return generalInvoiceResultBean;

	}

	private boolean saveGeneralInvoiceCreditHeaderProcedureCall(GeneralInvoiceBean objGeneralInvoiceBean) {
		boolean isSuccess = false;
		try {
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloName().equalsIgnoreCase("PGLO0032")) {
				objGeneralInvoiceBean.setMloName("VGLO0005");
			}
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloName().equalsIgnoreCase("PGLO0025")) {
				objGeneralInvoiceBean.setMloName("VGLO0004");
			}
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloName().equalsIgnoreCase("PGFS0002")) {
				objGeneralInvoiceBean.setMloName("VGFS0002");
			}
			
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerName().equalsIgnoreCase("C01022") && 
					(objGeneralInvoiceBean.getMloName().equalsIgnoreCase("VGLO0005")  
					|| objGeneralInvoiceBean.getMloName().equalsIgnoreCase("VGLO0004") || objGeneralInvoiceBean.getMloName().equalsIgnoreCase("VGFS0002")  )  ) {
			
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG); // TradeCreditors
			}
			else {
				objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
				objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG); // TradeDebtors
			}
			objGeneralLedgerProcedureBean.setTransactionNo(objGeneralInvoiceBean.getInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()));
			objGeneralLedgerProcedureBean.setBcAmount(objGeneralInvoiceBean.getTotalBCamount());
			objGeneralLedgerProcedureBean.setTcAmount(objGeneralInvoiceBean.getTotalTCamount());
			objGeneralLedgerProcedureBean.setLedgerDate(objGeneralInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objGeneralInvoiceBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objGeneralInvoiceBean.getMloName());
			objGeneralLedgerProcedureBean.setNarration(objGeneralInvoiceBean.getSubject());
			objGeneralLedgerProcedureBean.setLocalAmount(objGeneralInvoiceBean.getLocalAmount());
			
			jdbcTemplate.queryForList(
					GeneralInvoiceQueryUtil.INSERT_GL,
					new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
							objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(),
							objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
							CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
							objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null, null, null,
							objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getServiceName(),objGeneralLedgerProcedureBean.getLocalAmount() });

			// isSuccess =
			// GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCall(objGeneralLedgerProcedureBean,
			// conn);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {

		}

		return isSuccess;
	}

	private boolean deleteGeneralInvoiceHeaderProcedureCall(GeneralInvoiceBean objGeneralInvoiceBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);// TradeDebtors
			objGeneralLedgerProcedureBean.setTransactionNo(objGeneralInvoiceBean.getInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()));
			objGeneralLedgerProcedureBean.setBcAmount(objGeneralInvoiceBean.getTotalBCamount());
			objGeneralLedgerProcedureBean.setTcAmount(objGeneralInvoiceBean.getTotalTCamount());
			objGeneralLedgerProcedureBean.setLedgerDate(objGeneralInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objGeneralInvoiceBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objGeneralInvoiceBean.getCustomerName());

			isSuccess = GeneralLedgerProcedureUtil.deleteDebitEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);
		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in Delete the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}

	public boolean saveGeneralInvoiceDetails(String sInvoiceNo, List<GeneralInvoiceDetailBean> alDetailList, GeneralInvoiceBean objGeneralInvoiceBean, String userId) {
		boolean isSuccess = false;
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String userCompany = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_USER_COMPANY, new Object[] { userId }, String.class);
			int slNo = 1;
			for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : alDetailList) {
				if (userCompany.equalsIgnoreCase("C0001")) {
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getVoyageCode()))) {
						if (objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()) {
							objGeneralInvoiceDetailBean.setVoyageCode(objGeneralInvoiceBean.getVoyage());
						}
					}
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getSectorCode()))) {
						if (objGeneralInvoiceBean.getServiceName() != null && !objGeneralInvoiceBean.getServiceName().isEmpty()) {
							objGeneralInvoiceDetailBean.setSectorCode(objGeneralInvoiceBean.getServiceName());
						}
					}
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getVesselCode()))) {
						if (objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()) {
							objGeneralInvoiceDetailBean.setVesselCode(objGeneralInvoiceBean.getVesselName());
						}
					}
				}
				double bctax = 0;
				double tcamount = 1;
			
				if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {
					tcamount = objGeneralInvoiceDetailBean.getBcAmount() * Double.parseDouble(objGeneralInvoiceBean.getExchangeRate());
				} else {
					tcamount = objGeneralInvoiceDetailBean.getTcAmount();
				}

				System.out.println("Tc amt dtl:" + tcamount);

				if ((objGeneralInvoiceBean.getCompanyCode().equals("C0001") || objGeneralInvoiceBean.getCompanyCode().equals("C0029") || objGeneralInvoiceBean.getCompanyCode().equals("C0033"))) {
					bctax = objGeneralInvoiceDetailBean.getBcAmount() * (Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(objGeneralInvoiceDetailBean.getVatPerc())) / 100);
				}
				
				
				if(objGeneralInvoiceDetailBean.getPortCode()!=null){
					if(objGeneralInvoiceDetailBean.getPortCode().contains("-")){
						String[] polseq=objGeneralInvoiceDetailBean.getPortCode().split("-");
						objGeneralInvoiceDetailBean.setPortSequence(polseq[0]);
						objGeneralInvoiceDetailBean.setPortCode(polseq[1]);
						}
					}
				int iGiDtl=0;
				if(objGeneralInvoiceBean.getCompanyCode().equals("C0029") && (objGeneralInvoiceDetailBean.getAccountHead().startsWith("40") || objGeneralInvoiceDetailBean.getAccountHead().startsWith("70") )){
				
				iGiDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getAccountHead(),
						objGeneralInvoiceDetailBean.getNarration(), objGeneralInvoiceDetailBean.getBcAmount(), tcamount, objGeneralInvoiceDetailBean.getSubAccountCode(),
						objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
						objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
						objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
						objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
						objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
						objGeneralInvoiceDetailBean.getQuantityFO(), objGeneralInvoiceDetailBean.getVatType(), checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()), 3.6725,
						checkDoubleData(objGeneralInvoiceDetailBean.getTcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
						checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
						checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount() * 3.6725) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100), objGeneralInvoiceDetailBean.getLocalAmount()
				

				});
				
				} else if(objGeneralInvoiceBean.getCompanyCode().equals("C0029") && (!objGeneralInvoiceDetailBean.getAccountHead().startsWith("40") || !objGeneralInvoiceDetailBean.getAccountHead().startsWith("70") )){

					iGiDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getAccountHead(),
							objGeneralInvoiceDetailBean.getNarration(), objGeneralInvoiceDetailBean.getBcAmount(), tcamount, objGeneralInvoiceDetailBean.getSubAccountCode(),
							objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
							objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
							objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
							objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
							objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
							objGeneralInvoiceDetailBean.getQuantityFO(), objGeneralInvoiceDetailBean.getVatType(),checkDoubleData(0.0), 3.6725,
							checkDoubleData(0.0),
							checkDoubleData(0.0),
							checkDoubleData(0.0), objGeneralInvoiceDetailBean.getLocalAmount()
					

					});
					
				} else {
					
					iGiDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getAccountHead(),
							objGeneralInvoiceDetailBean.getNarration(), objGeneralInvoiceDetailBean.getBcAmount(), tcamount, objGeneralInvoiceDetailBean.getSubAccountCode(),
							objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
							objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
							objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
							objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
							objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
							objGeneralInvoiceDetailBean.getQuantityFO(), objGeneralInvoiceDetailBean.getVatType(), checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()), 3.6725,
							checkDoubleData(objGeneralInvoiceDetailBean.getTcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
							checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
							checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount() * 3.6725) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),objGeneralInvoiceDetailBean.getLocalAmount()
					});
					
				}

				if ((objGeneralInvoiceBean.getCompanyCode().equals("C0001") || objGeneralInvoiceBean.getCompanyCode().equals("C0029") || objGeneralInvoiceBean.getCompanyCode().equals("C0033")) && objGeneralInvoiceDetailBean.getVatAccount()!=null) {
					slNo++;
					jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getVatAccount(),
							objGeneralInvoiceDetailBean.getAccountHead(), bctax, objGeneralInvoiceDetailBean.getVatTcAmount(), objGeneralInvoiceDetailBean.getSubAccountCode(),
							objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
							objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
							objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
							objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
							objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
							objGeneralInvoiceDetailBean.getQuantityFO(), null, checkDoubleData(0.0),Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), checkDoubleData(0.0), 0.0, checkDoubleData(0.0), bctax * 3.6725

					});
				}

				if (iGiDtl > 0) {
					isSuccess = true;
					// UserLog userLog =
					// userlogDao.userLogForInsert(objGeneralInvoiceDetailBean,
					// sInvoiceNo, userDetails.getUserId());
					// auditLogDao.auditLogForInsert(objGeneralInvoiceDetailBean,
					// userLog, null);
				} else
					isSuccess = false;
				slNo++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}
	
	public boolean saveGeneralInvoiceDetailsApprDraft(String sInvoiceNo, List<GeneralInvoiceDetailBean> alDetailList, GeneralInvoiceBean objGeneralInvoiceBean, String userId) {
		boolean isSuccess = false;
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String userCompany = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_USER_COMPANY, new Object[] { userId }, String.class);
			int slNo = 1;
			for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : alDetailList) {
				if (userCompany.equalsIgnoreCase("C0001")) {
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getVoyageCode()))) {
						if (objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()) {
							objGeneralInvoiceDetailBean.setVoyageCode(objGeneralInvoiceBean.getVoyage());
						}
					}
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getSectorCode()))) {
						if (objGeneralInvoiceBean.getServiceName() != null && !objGeneralInvoiceBean.getServiceName().isEmpty()) {
							objGeneralInvoiceDetailBean.setSectorCode(objGeneralInvoiceBean.getServiceName());
						}
					}
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getVesselCode()))) {
						if (objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()) {
							objGeneralInvoiceDetailBean.setVesselCode(objGeneralInvoiceBean.getVesselName());
						}
					}
				}
				double bctax = 0;
				double tcamount = 1;
			
				if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {
					tcamount = objGeneralInvoiceDetailBean.getBcAmount() * Double.parseDouble(objGeneralInvoiceBean.getExchangeRate());
				} else {
					tcamount = objGeneralInvoiceDetailBean.getTcAmount();
				}

				System.out.println("Tc amt dtl:" + tcamount);

				if (userCompany.equalsIgnoreCase("C0001") || userCompany.equalsIgnoreCase("C0029")) {
					bctax = objGeneralInvoiceDetailBean.getBcAmount() * (Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(objGeneralInvoiceDetailBean.getVatPerc())) / 100);
				}
				int iGiDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getAccountHead(),
						objGeneralInvoiceDetailBean.getNarration(), objGeneralInvoiceDetailBean.getBcAmount(), tcamount, objGeneralInvoiceDetailBean.getSubAccountCode(),
						objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
						objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
						objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
						objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
						objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
						objGeneralInvoiceDetailBean.getQuantityFO(), objGeneralInvoiceDetailBean.getVatType(), checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()), 3.6725,
						checkDoubleData(objGeneralInvoiceDetailBean.getTcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
						checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
						checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount() * 3.6725) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100), objGeneralInvoiceDetailBean.getLocalAmount()

				});

//				if (objGeneralInvoiceBean.getCompanyCode().equals("C0001") || objGeneralInvoiceBean.getCompanyCode().equals("C0029")) {
//					slNo++;
//					jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getVatAccount(),
//							objGeneralInvoiceDetailBean.getAccountHead(), bctax, objGeneralInvoiceDetailBean.getVatTcAmount(), objGeneralInvoiceDetailBean.getSubAccountCode(),
//							objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
//							objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
//							objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
//							objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
//							objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
//							objGeneralInvoiceDetailBean.getQuantityFO(), null, checkDoubleData(0.0),Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), checkDoubleData(0.0), 0.0, checkDoubleData(0.0)
//
//					});
//				}

				if (iGiDtl > 0) {
					isSuccess = true;
					// UserLog userLog =
					// userlogDao.userLogForInsert(objGeneralInvoiceDetailBean,
					// sInvoiceNo, userDetails.getUserId());
					// auditLogDao.auditLogForInsert(objGeneralInvoiceDetailBean,
					// userLog, null);
				} else
					isSuccess = false;
				slNo++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}

	
	public boolean saveGeneralInvoiceDetailsDraft(String sInvoiceNo, List<GeneralInvoiceDetailBean> alDetailList, GeneralInvoiceBean objGeneralInvoiceBean, String userId) {
		boolean isSuccess = false;
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String userCompany = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_USER_COMPANY, new Object[] { userId }, String.class);
			int slNo = 1;
			for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : alDetailList) {
				if (userCompany.equalsIgnoreCase("C0001")) {
					if (objGeneralInvoiceDetailBean.getVoyageCode().isEmpty()) {
						if (objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()) {
							objGeneralInvoiceDetailBean.setVoyageCode(objGeneralInvoiceBean.getVoyage());
						}
					}
					if (objGeneralInvoiceDetailBean.getSectorCode().isEmpty()) {
						if (objGeneralInvoiceBean.getServiceName() != null && !objGeneralInvoiceBean.getServiceName().isEmpty()) {
							objGeneralInvoiceDetailBean.setSectorCode(objGeneralInvoiceBean.getServiceName());
						}
					}
					if (objGeneralInvoiceDetailBean.getVesselCode().isEmpty()) {
						if (objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()) {
							objGeneralInvoiceDetailBean.setVesselCode(objGeneralInvoiceBean.getVesselName());
						}
					}
				}
				double bctax = 0;
				double tcamount = 1;
			
				if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {
					tcamount = objGeneralInvoiceDetailBean.getBcAmount() * Double.parseDouble(objGeneralInvoiceBean.getExchangeRate());
				} else {
					tcamount = objGeneralInvoiceDetailBean.getTcAmount();
				}

				System.out.println("Tc amt dtl:" + tcamount);

				if (userCompany.equalsIgnoreCase("C0001")) {
					bctax = objGeneralInvoiceDetailBean.getBcAmount() * (Double.parseDouble(objGeneralInvoiceDetailBean.getVatPerc()) / 100);
				}
				int iGiDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DRAFT_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getAccountHead(),
						objGeneralInvoiceDetailBean.getNarration(), objGeneralInvoiceDetailBean.getBcAmount(), tcamount, objGeneralInvoiceDetailBean.getSubAccountCode(),
						objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
						objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
						objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
						objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
						objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
						objGeneralInvoiceDetailBean.getQuantityFO(), objGeneralInvoiceDetailBean.getVatType(), checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()), 3.6725,
						checkDoubleData(objGeneralInvoiceDetailBean.getTcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
						checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
						checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount() * 3.6725) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100)

				});

				if (objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
					slNo++;
					jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DRAFT_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getVatAccount(),
							objGeneralInvoiceDetailBean.getAccountHead(), bctax, objGeneralInvoiceDetailBean.getVatTcAmount(), objGeneralInvoiceDetailBean.getSubAccountCode(),
							objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
							objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
							objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
							objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
							objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
							objGeneralInvoiceDetailBean.getQuantityFO(), null, checkDoubleData(0.0), 3.6725, checkDoubleData(0.0), 0.0, checkDoubleData(0.0)

					});
				}

				if (iGiDtl > 0) {
					isSuccess = true;
					// UserLog userLog =
					// userlogDao.userLogForInsert(objGeneralInvoiceDetailBean,
					// sInvoiceNo, userDetails.getUserId());
					// auditLogDao.auditLogForInsert(objGeneralInvoiceDetailBean,
					// userLog, null);
				} else
					isSuccess = false;
				slNo++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}
	public boolean saveGeneralInvoiceDetailsPreview(String sInvoiceNo, List<GeneralInvoiceDetailBean> alDetailList, GeneralInvoiceBean objGeneralInvoiceBean, String userId) {
		boolean isSuccess = false;
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String userCompany = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_USER_COMPANY, new Object[] { userId }, String.class);
			int slNo = 1;
			for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : alDetailList) {
				if (userCompany.equalsIgnoreCase("C0001")) {
					if (objGeneralInvoiceDetailBean.getVoyageCode().isEmpty()) {
						if (objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()) {
							objGeneralInvoiceDetailBean.setVoyageCode(objGeneralInvoiceBean.getVoyage());
						}
					}
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getSectorCode()))) {
						if (objGeneralInvoiceBean.getServiceName() != null && !objGeneralInvoiceBean.getServiceName().isEmpty()) {
							objGeneralInvoiceDetailBean.setSectorCode(objGeneralInvoiceBean.getServiceName());
						}
					}
					if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceDetailBean.getVesselCode()))) {
						if (objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()) {
							objGeneralInvoiceDetailBean.setVesselCode(objGeneralInvoiceBean.getVesselName());
						}
					}
				}
				double bctax = 0;
				if (userCompany.equalsIgnoreCase("C0001")) {
					bctax = objGeneralInvoiceDetailBean.getBcAmount() * (Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(objGeneralInvoiceDetailBean.getVatPerc())) / 100);
				}
				int iGiDtl = jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL_DRAFT,
						new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getAccountHead(), objGeneralInvoiceDetailBean.getNarration(),
								objGeneralInvoiceDetailBean.getBcAmount(), objGeneralInvoiceDetailBean.getTcAmount(), objGeneralInvoiceDetailBean.getSubAccountCode(),
								objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
								objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
								objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
								objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
								objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
								objGeneralInvoiceDetailBean.getQuantityFO(), objGeneralInvoiceDetailBean.getVatType(), checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()),
								3.6725, checkDoubleData(objGeneralInvoiceDetailBean.getTcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
								checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
								checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount() * 3.6725) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100)

						});

				if (objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
					slNo++;
					jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL_DRAFT, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getVatAccount(),
							objGeneralInvoiceDetailBean.getAccountHead(), bctax, objGeneralInvoiceDetailBean.getVatTcAmount(), objGeneralInvoiceDetailBean.getSubAccountCode(),
							objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
							objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
							objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
							objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
							objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
							objGeneralInvoiceDetailBean.getQuantityFO(), null, checkDoubleData(0.0), 3.6725, checkDoubleData(0.0), 0.0, checkDoubleData(0.0)

					});
				}

				if (iGiDtl > 0) {
					isSuccess = true;
					// UserLog userLog =
					// userlogDao.userLogForInsert(objGeneralInvoiceDetailBean,
					// sInvoiceNo, userDetails.getUserId());
					// auditLogDao.auditLogForInsert(objGeneralInvoiceDetailBean,
					// userLog, null);
				} else
					isSuccess = false;
				slNo++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}

	public boolean saveMISCInvoiceDetails(String sInvoiceNo, List<GeneralInvoiceDetailBean> alDetailList, GeneralInvoiceBean objGeneralInvoiceBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int slNo = 1;
			for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : alDetailList) {
				if (userDetails.getCompanyCode().equals("C0001")) {
					if (objGeneralInvoiceDetailBean.getVoyageCode().isEmpty()) {
						if (objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()) {
							objGeneralInvoiceDetailBean.setVoyageCode(objGeneralInvoiceBean.getVoyage());
						}
					}
					if (objGeneralInvoiceDetailBean.getSectorCode().isEmpty()) {
						if (objGeneralInvoiceBean.getServiceName() != null && !objGeneralInvoiceBean.getServiceName().isEmpty()) {
							objGeneralInvoiceDetailBean.setSectorCode(objGeneralInvoiceBean.getServiceName());
						}
					}
					if (objGeneralInvoiceDetailBean.getVesselCode().isEmpty()) {
						if (objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()) {
							objGeneralInvoiceDetailBean.setVesselCode(objGeneralInvoiceBean.getVesselName());
						}
					}
				}
				double bctax = 0;
				if (objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
					bctax = objGeneralInvoiceDetailBean.getBcAmount() * (Double.parseDouble(objGeneralInvoiceDetailBean.getVatPerc()) / 100);
				}
				int iGiDtl = jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_MISC_INVOICE_DTL,
						new Object[] {
								sInvoiceNo,
								slNo,
								objGeneralInvoiceDetailBean.getAccountHead(),
								objGeneralInvoiceDetailBean.getNarration(),
								objGeneralInvoiceDetailBean.getNarrationgl(),
								objGeneralInvoiceDetailBean.getBcAmount(),
								objGeneralInvoiceDetailBean.getTcAmount(),
								// objGeneralInvoiceDetailBean.getSubAccountCode(),
								objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
								objGeneralInvoiceDetailBean.getEmployeeCode(),
								objGeneralInvoiceDetailBean.getPortCode(),
								objGeneralInvoiceDetailBean.getPortSequence(),
								objGeneralInvoiceDetailBean.getDepartmentCode(),
								objGeneralInvoiceDetailBean.getAgentCode(),
								objGeneralInvoiceDetailBean.getCountryCode(),
								objGeneralInvoiceDetailBean.getCustomerCode(),
								objGeneralInvoiceDetailBean.getSupplierCode(),
								objGeneralInvoiceDetailBean.getDesignationCode(),
								objGeneralInvoiceDetailBean.getCostCenter(),
								objGeneralInvoiceDetailBean.getCompanyCode(),
								objGeneralInvoiceDetailBean.getQuantityGO(),
								objGeneralInvoiceDetailBean.getQuantityFO(),
								// null,checkDoubleData(0.0),
								// 3.6725,checkDoubleData(0.0),0.0,
								// checkDoubleData(0.0)
								objGeneralInvoiceDetailBean.getVatType(), checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()), 3.6725,
								checkDoubleData(objGeneralInvoiceDetailBean.getTcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
								checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount()) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100),
								checkDoubleData(objGeneralInvoiceDetailBean.getBcAmount() * 3.6725) * (checkDoubleData(objGeneralInvoiceDetailBean.getVatPerc()) / 100)

						});

				if (objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
					slNo++;
					jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, objGeneralInvoiceDetailBean.getVatAccount(),
							objGeneralInvoiceDetailBean.getAccountHead(), bctax, objGeneralInvoiceDetailBean.getVatTcAmount(), objGeneralInvoiceDetailBean.getSubAccountCode(),
							objGeneralInvoiceDetailBean.getVesselCode(), objGeneralInvoiceDetailBean.getSectorCode(), objGeneralInvoiceDetailBean.getVoyageCode(),
							objGeneralInvoiceDetailBean.getEmployeeCode(), objGeneralInvoiceDetailBean.getPortCode(), objGeneralInvoiceDetailBean.getPortSequence(),
							objGeneralInvoiceDetailBean.getDepartmentCode(), objGeneralInvoiceDetailBean.getAgentCode(), objGeneralInvoiceDetailBean.getCountryCode(),
							objGeneralInvoiceDetailBean.getCustomerCode(), objGeneralInvoiceDetailBean.getSupplierCode(), objGeneralInvoiceDetailBean.getDesignationCode(),
							objGeneralInvoiceDetailBean.getCostCenter(), objGeneralInvoiceDetailBean.getCompanyCode(), objGeneralInvoiceDetailBean.getQuantityGO(),
							objGeneralInvoiceDetailBean.getQuantityFO(), null, checkDoubleData(0.0), 3.6725, checkDoubleData(0.0), 0.0, checkDoubleData(0.0), bctax * 3.6725

					});
				}

				if (iGiDtl > 0) {
					isSuccess = true;
					UserLog userLog = userlogDao.userLogForInsert(objGeneralInvoiceDetailBean, sInvoiceNo, userDetails.getUserId());
					auditLogDao.auditLogForInsert(objGeneralInvoiceDetailBean, userLog, null);
				} else
					isSuccess = false;
				slNo++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}

	public String generateGeneralInvoiceNo(String sLocation) {

		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm, sStatingNo;
		int sGITermLength = 0;
		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = "MGI" + sCurrentYear;
			sStatingNo = "MGI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);

		} else {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = sLocation + "GI" + sCurrentYear;
			sStatingNo = sLocation + "GI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_NO, new Object[] { sStatingNo, sGITermLength - 1, sGITerm,
				sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}

		return sInvoiceNo;
	}
	
	
	public String generateGeneralInvoiceNo(String sLocation,String invoicedate) {
		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm,sStatingNo;
		int sGITermLength=0;
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date;
		try {
			date = formatter.parse(invoicedate);
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String Gidate = df.format(date);

		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = Gidate.substring(2);
			sGITerm = "MGI" + sCurrentYear;
			sStatingNo = "MGI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);

		} else {
			sCurrentYear = Gidate.substring(2);
			sGITerm = sLocation + "GI" + sCurrentYear;
			sStatingNo = sLocation + "GI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_NO, new Object[] { sStatingNo, sGITermLength - 1, sGITerm,
				sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}
		}

		catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return sInvoiceNo;
	}
	
	
	
	public String generateGeneralInvoiceNoDraft(String sLocation,String invoicedate) {
		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm,sStatingNo;
		int sGITermLength=0;
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date;
		try {
			date = formatter.parse(invoicedate);
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String Gidate = df.format(date);

		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = Gidate.substring(2);
			sGITerm = "MDI" + sCurrentYear;
			sStatingNo = "MDI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);

		} else {
			sCurrentYear = Gidate.substring(2);
			sGITerm = sLocation + "MI" + sCurrentYear;
			sStatingNo = sLocation + "MI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_NO_DRAFT, new Object[] { sStatingNo, sGITermLength - 1, sGITerm,
				sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}
		}

		catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return sInvoiceNo;
	}
	
	
	public String generateGeneralInvoiceNoFinal(String sLocation,String invoicedate) {
		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm,sStatingNo;
		int sGITermLength=0;
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date;
		try {
			date = formatter.parse(invoicedate);
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String Gidate = df.format(date);

		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = Gidate.substring(2);
			sGITerm = "MGI" + sCurrentYear;
			sStatingNo = "MGI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);

		} else {
			sCurrentYear = Gidate.substring(2);
			sGITerm = sLocation + "GI" + sCurrentYear;
			sStatingNo = sLocation + "GI" + sCurrentYear + "0001";
			sGITermLength = (sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_NO, new Object[] { sStatingNo, sGITermLength - 1, sGITerm,
				sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}
		}

		catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return sInvoiceNo;
	}

	public String getLocationForGeneralInvoice(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INV_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	@Override
	public List<GeneralInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer) {

		List<GeneralInvoiceBean> lBlList = new ArrayList<>();
		try {
			lBlList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETBLLIST, new Object[] { sVoyageCode, sPol, sCustomer }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

			getExchangeRate(lBlList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lBlList;

	}

	private void getExchangeRate(List<GeneralInvoiceBean> lBlList) {

		for (int i = 0; i < lBlList.size(); i++) {
			GeneralInvoiceBean objGeneralInvoiceBean = lBlList.get(i);
			lBlList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETEXCHANGERATE, new Object[] { objGeneralInvoiceBean.getSailingDate(), objGeneralInvoiceBean.getMloCode() },
					new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
		}
	}

	@Override
	public GeneralInvoiceBean edit(String generalInvoiceNo) {

		GeneralInvoiceBean objGeneralInvoiceBean = null;
		try {
			objGeneralInvoiceBean = new GeneralInvoiceBean();

			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.EDITGENERALINVOICE, new Object[] { generalInvoiceNo }, new BeanPropertyRowMapper<>(
					GeneralInvoiceBean.class));

			objGeneralInvoiceBean.setbLlist(getBlList(objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getCustomerName()));
			objGeneralInvoiceBean.setCustomerList(getCustomerList());
			objGeneralInvoiceBean.setVesselList(getVesselList());
			objGeneralInvoiceBean.setVoyageList(getVoyageList(objGeneralInvoiceBean.getVesselCode()));
			objGeneralInvoiceBean.setMloList(getMloMaster(objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getPol()));
			objGeneralInvoiceBean.setPortList(getportList(objGeneralInvoiceBean.getVoyage()));
			getBlDetail(objGeneralInvoiceBean);
			objGeneralInvoiceBean = getGeneralInvoiceDetailList(objGeneralInvoiceBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit data GI", e);
		}

		return objGeneralInvoiceBean;

	}

	@Override
	public GeneralInvoiceBean fetchDetailList(String sBlno) {
		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
		List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = new ArrayList<>();
		lgeneralInvoiceDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.getDetailListFromSingleInv, new Object[] { sBlno }, new BeanPropertyRowMapper<>(
				GeneralInvoiceDetailBean.class));

		objGeneralInvoiceBean.setGIDtl(lgeneralInvoiceDetList);

		return objGeneralInvoiceBean;
	}

	private GeneralInvoiceBean getGeneralInvoiceDetailList(GeneralInvoiceBean objGeneralInvoiceBean) {
		List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = new ArrayList<>();
		lgeneralInvoiceDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.getGeneralInvoiceDetailList, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
				new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));

		objGeneralInvoiceBean.setGIDtl(lgeneralInvoiceDetList);

		return objGeneralInvoiceBean;
	}

	private void getBlDetail(GeneralInvoiceBean objGeneralInvoiceBean) {
		if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.VIEWUPDATEBL, new Object[] { objGeneralInvoiceBean.getInvoiceNo() });

			for (Map row : rows) {
				objGeneralInvoiceBean.setBl(row.get("bl_no").toString());
			}

		}

	}

	@Override
	public boolean updateGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean, String userId) {
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// String userId = userDetails.getUserId();
		// String userCompany =
		// jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_USER_COMPANY,
		// new Object[] { userId }, String.class);
		String companyCode = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_USER_COMPANY, new Object[] { userId }, String.class);
		boolean isSuccess = false;
		GeneralInvoiceBean oldHeadter = edit(objGeneralInvoiceBean.getInvoiceNo());
		List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = oldHeadter.getGIDtl();
		try {
			objGeneralInvoiceBean.setCompanyCode(companyCode);
			if ("true".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
				objGeneralInvoiceBean.setBlRelated("Y");
			} else {
				objGeneralInvoiceBean.setBlRelated("N");
			}
			if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getDfRelated())) {
				objGeneralInvoiceBean.setDfRelated("Y");
			} else {
				objGeneralInvoiceBean.setDfRelated("N");
			}
			int iGIUpt = jdbcTemplate.update(
					GeneralInvoiceQueryUtil.UPDATE_GENERAL_INVOICE_HDR,
					new Object[] { objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(), objGeneralInvoiceBean.getCustomerName(),objGeneralInvoiceBean.getDfRelated(),
							objGeneralInvoiceBean.getSubject(), objGeneralInvoiceBean.getCurrencyName(), Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()),
							objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(),
							objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getMloName(),
							objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(), objGeneralInvoiceBean.getCompanyCode(), null,
							userId, objGeneralInvoiceBean.getInvoiceNo() });

			if (iGIUpt > 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldHeadter, objGeneralInvoiceBean, objGeneralInvoiceBean.getInvoiceNo(), userId);
				auditLogDao.auditLogForUpdate(oldHeadter, objGeneralInvoiceBean, userLog, null);
				if ((objGeneralInvoiceBean.getBlRelated() == "Y") && (objGeneralInvoiceBean.getBl() != null)) {
					jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL, new Object[] { objGeneralInvoiceBean.getInvoiceNo() });
					if (objGeneralInvoiceBean.getBl().length() > 0) {
						jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL, new Object[] { objGeneralInvoiceBean.getInvoiceNo() });
						jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBL, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getBl() });
					}
				}
				
				if ((objGeneralInvoiceBean.getDfRelated() == "Y") && (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceBean.getDfbl())) || 
						!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralInvoiceBean.getDflo())))) {
					if (objGeneralInvoiceBean.getDfbl().length() > 0 || objGeneralInvoiceBean.getDflo().length()>0 ) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBLDF, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getDfbl(),objGeneralInvoiceBean.getDflo() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
				
				int iDelGIDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_DTL, new Object[] { objGeneralInvoiceBean.getInvoiceNo() });
				if (iDelGIDtl > 0) {
					objGeneralInvoiceBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyName());
					isSuccess = deleteGeneralInvoiceHeaderProcedureCall(objGeneralInvoiceBean);
					isSuccess = saveGeneralInvoiceCreditHeaderProcedureCall(objGeneralInvoiceBean);
				}
				List<GeneralInvoiceDetailBean> alDetailList = objGeneralInvoiceBean.getGIDtl();
				String invoiceNo = objGeneralInvoiceBean.getInvoiceNo();
				isSuccess = saveGeneralInvoiceDetails(invoiceNo, alDetailList, objGeneralInvoiceBean, userId);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN UPDATE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	@Transactional
	@Override
	public boolean deleteGiData(String invoiceNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		GeneralInvoiceBean oldHeadter = edit(invoiceNo);
		List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = oldHeadter.getGIDtl();
		try {
			int mailSentCount = 0;
			mailSentCount = jdbcTemplate.queryForObject("select count(*) from mail_sent_invoice where invoice_no = ? and to_email_id is not null and sent_dt is not null ", new Object[] { invoiceNo }, Integer.class);
			
			int chkInvoiceDt = 0;
			chkInvoiceDt = jdbcTemplate.queryForObject("select case when ? =invoice_no then 0 else 1 end from GENERALINVOICE_HDR   order by created_dt desc limit 1", new Object[] { invoiceNo }, Integer.class);
//			chkInvoiceDt = "select case when ? =invoice_no then 0 else 1 end from GENERALINVOICE_HDR   order by created_dt desc limit 1";
			
			if(mailSentCount==0 && chkInvoiceDt==0 ) {			
				jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_DTL, new Object[] { invoiceNo });
				jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL, new Object[] { invoiceNo });
				jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL_DF, new Object[] { invoiceNo });

				
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList("select file_path||'/'||file_name as fileName from quotation_files where quotation_no = ?",new Object[]{invoiceNo});

				for(Map<String, Object> rs1:rows1){
					 File file = new File(String.valueOf(rs1.get("fileName"))); 
				        if(file.delete()) 
				        { 
//				            System.out.println("File deleted successfully"); 
				        }
				}
				int count = jdbcTemplate.queryForObject("select count(*) from gen_invoice_draft_hdr where invoice_no = ?", new Object[] { invoiceNo }, Integer.class);
				if(count > 0) {
					jdbcTemplate.update(GeneralInvoiceQueryUtil.update_gen_inv_draft, new Object[] { invoiceNo });	
				}
				
				jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_FILE, new Object[] { invoiceNo });
				int iGIHdr = jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_HDR, new Object[] { invoiceNo });
				jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GI_GENERAL_LEDGER_ENTRY, new Object[] { invoiceNo });
				if (iGIHdr > 0) {
					isSuccess = true;
					UserLog userLog = userlogDao.userLogForDelete(oldHeadter, invoiceNo, userDetails.getUserId());
					auditLogDao.auditLogForDelete(oldHeadter, userLog, null);
					for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : lgeneralInvoiceDetList) {
						UserLog userLog1 = userlogDao.userLogForDelete(objGeneralInvoiceDetailBean, invoiceNo, userDetails.getUserId());
						auditLogDao.auditLogForDelete(objGeneralInvoiceDetailBean, userLog1, null);
					}
	
				} else
					isSuccess = false;
			}else {
				isSuccess = false;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	@Override
	public List<GeneralInvoiceBean> getCompanyList() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<GeneralInvoiceBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETCOMPANYUSERLIST, new Object[] { userId }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lCompanyList;
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		String sCompanyCurrency = "";
		try {
			sCompanyCurrency = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_COMPANY_CURRENCY, new Object[] { sCompanyCode }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}

		return sCompanyCurrency;
	}

	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForView(String invoiceNo) {
		PrintGeneralInvoiceBean objGeneralInvoiceBean = null;
		List<GeneralInvoiceDetailBean> lGIDetList = new ArrayList<>();
		List<SlotMessageDtlBean> stackUsageList = new ArrayList<>();
		List<SlotMessageDtlBean> slotMsgContainerList = new ArrayList<>();
		try {
			objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
			
			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_HDR_VIEW, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(
					PrintGeneralInvoiceBean.class));
			if(objGeneralInvoiceBean.getSubject().contains("Stack Usage")){ 
			String[] subject=objGeneralInvoiceBean.getSubject().split("-");
			String stackname=subject[0];
			String stackid=subject[1];
			String loadvoyage=jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_LOAD_VOYAGE,new Object[]{stackid},String.class);
			objGeneralInvoiceBean.setLoadvoyage(loadvoyage);
			}

			lGIDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
					new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));

			if ("Y".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
				slotMsgContainerList = slotmessagedtlList(objGeneralInvoiceBean);
				objGeneralInvoiceBean.setSlotMsgContainerList(slotMsgContainerList);
				objGeneralInvoiceBean.setStackUsageContList(slotMsgContainerList);
			} else if ("N".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated()) && objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);

			}

			if ((objGeneralInvoiceBean.getStackUsageContList() == null || objGeneralInvoiceBean.getStackUsageContList().size() == 0)
					&& objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);
				objGeneralInvoiceBean.setSlotMsgContainerList(stackUsageList);
			}
			List<Map<String, Object>> vatInDt = jdbcTemplate
					.queryForList(
							" select count(*) as cont from GENERALINVOICE_HDR where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? and  (gi_company_code='C0001') ",
							new Object[] { invoiceNo });
			objGeneralInvoiceBean.setCheckVATDate("N");
			for (Map<String, Object> vatDt : vatInDt) {
				if (Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0) {
					objGeneralInvoiceBean.setCheckVATDate("Y");
				}
			}

			try {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList("select ex_voyage_name,pot1,distination_port,load_port from stack_usage,trans_discharge_load"
						+ "   where   stack_invoice_id=? and trans_discharge_load.stack_usage_id=stack_usage.stack_usage_id limit 1", new Object[] { invoiceNo });
				for (Map row : rows) {
					objGeneralInvoiceBean.setExvoyage(String.valueOf(row.get("ex_voyage_name")));
					if (objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
						objGeneralInvoiceBean.setPol("");
						objGeneralInvoiceBean.setPod("");
						objGeneralInvoiceBean.setFpod("");
					} else {
						objGeneralInvoiceBean.setPol(String.valueOf(row.get("load_port")));
						objGeneralInvoiceBean.setPod(String.valueOf(row.get("pot1")));
						objGeneralInvoiceBean.setFpod(String.valueOf(row.get("distination_port")));
					}

				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			objGeneralInvoiceBean.setInvoicesub(invoiceNo.substring(0, 3));
			System.out.println(objGeneralInvoiceBean.getExvoyage());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_TOTAL, new Object[] { invoiceNo });

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_TOTAL1, new Object[] { invoiceNo });

			for (Map row : rows) {
				objGeneralInvoiceBean.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());

			}

			for (Map row : rows1) {
				objGeneralInvoiceBean.setTotalBCamount1(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount1(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());

			}

					String vattype= jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.getvattype,new Object[] {invoiceNo},String.class);

			objGeneralInvoiceBean.setGiDtl(lGIDetList);
			if(vattype!=null){
			objGeneralInvoiceBean.setVattypeNew(vattype);
			}else{
			objGeneralInvoiceBean.setVattypeNew("");
			}
			List<Invoice> singleInvoiceDetails = new ArrayList<>();
			
			List<Map<String, Object>> sinInvoiceNo = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.get_GI_GROUP_IN_HAP, new Object[] { invoiceNo });

			for (Map<String, Object> invNo : sinInvoiceNo) {
				singleInvoiceDetails.addAll(printInvoiceList(invNo.get("single_inv_no").toString()));
			}			
			objGeneralInvoiceBean.setSinInvDtl(singleInvoiceDetails);

			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0028")){
			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getCurrencyName()));
			}else{
				objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getCurrencyName()));

			}
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getCompanyCurrency()));
			objGeneralInvoiceBean.setFiles(fetchFileName(invoiceNo));
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}
	
	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForViewHAP(String invoiceNo) {
		PrintGeneralInvoiceBean objGeneralInvoiceBean = null;
		List<GeneralInvoiceDetailBean> lGIDetList = new ArrayList<>();
		List<SlotMessageDtlBean> stackUsageList = new ArrayList<>();
		List<SlotMessageDtlBean> slotMsgContainerList = new ArrayList<>();
		try {
			objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
			
			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_HDR_VIEW, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(
					PrintGeneralInvoiceBean.class));
			if(objGeneralInvoiceBean.getSubject().contains("Stack Usage")){ 
			String[] subject=objGeneralInvoiceBean.getSubject().split("-");
			String stackname=subject[0];
			String stackid=subject[1];
			String loadvoyage=jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_LOAD_VOYAGE,new Object[]{stackid},String.class);
			objGeneralInvoiceBean.setLoadvoyage(loadvoyage);
			}

			lGIDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_VIEW_HAP, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
					new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));

			if ("Y".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
				slotMsgContainerList = slotmessagedtlListHAP(objGeneralInvoiceBean);
				objGeneralInvoiceBean.setSlotMsgContainerList(slotMsgContainerList);
				objGeneralInvoiceBean.setStackUsageContList(slotMsgContainerList);
			} else if ("N".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated()) && objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);

			}

			if ((objGeneralInvoiceBean.getStackUsageContList() == null || objGeneralInvoiceBean.getStackUsageContList().size() == 0)
					&& objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);
				objGeneralInvoiceBean.setSlotMsgContainerList(stackUsageList);
			}
			List<Map<String, Object>> vatInDt = jdbcTemplate
					.queryForList(
							" select count(*) as cont from GENERALINVOICE_HDR where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? and  gi_company_code='C0001' ",
							new Object[] { invoiceNo });
			objGeneralInvoiceBean.setCheckVATDate("N");
			for (Map<String, Object> vatDt : vatInDt) {
				if (Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0) {
					objGeneralInvoiceBean.setCheckVATDate("Y");
				}
			}

			try {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList("select ex_voyage_name,pot1,distination_port,load_port from stack_usage,trans_discharge_load"
						+ "   where   stack_invoice_id=? and trans_discharge_load.stack_usage_id=stack_usage.stack_usage_id limit 1", new Object[] { invoiceNo });
				for (Map row : rows) {
					objGeneralInvoiceBean.setExvoyage(String.valueOf(row.get("ex_voyage_name")));
					if (objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
						objGeneralInvoiceBean.setPol("");
						objGeneralInvoiceBean.setPod("");
						objGeneralInvoiceBean.setFpod("");
					} else {
						objGeneralInvoiceBean.setPol(String.valueOf(row.get("load_port")));
						objGeneralInvoiceBean.setPod(String.valueOf(row.get("pot1")));
						objGeneralInvoiceBean.setFpod(String.valueOf(row.get("distination_port")));
					}

				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			objGeneralInvoiceBean.setInvoicesub(invoiceNo.substring(0, 3));
			System.out.println(objGeneralInvoiceBean.getExvoyage());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_TOTAL, new Object[] { invoiceNo });

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_TOTAL1, new Object[] { invoiceNo });

			for (Map row : rows) {
				objGeneralInvoiceBean.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());

			}

			for (Map row : rows1) {
				objGeneralInvoiceBean.setTotalBCamount1(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount1(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());

			}

			objGeneralInvoiceBean.setGiDtl(lGIDetList);
			List<Invoice> singleInvoiceDetails = new ArrayList<>();
			
			List<Map<String, Object>> sinInvoiceNo = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.get_GI_GROUP_IN_HAP, new Object[] { invoiceNo });

			for (Map<String, Object> invNo : sinInvoiceNo) {
				singleInvoiceDetails.addAll(printInvoiceList(invNo.get("single_inv_no").toString()));
			}			
			objGeneralInvoiceBean.setSinInvDtl(singleInvoiceDetails);
			
			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getCurrencyName()));
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getCompanyCurrency()));
			objGeneralInvoiceBean.setFiles(fetchFileName(invoiceNo));
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}
	

	public List<Invoice> printInvoiceList(String invoiceNo) throws CustomException {
		String prevAccountHead = "";String sql="";double amountAED=0,amountUSD=0;
		int blCount=0;String bboPol="";String hapPol="";String mlo="",invDate="";
		try {
			try{
			blCount=jdbcTemplate.queryForObject(InvoiceQueryUtil.INVOICE_BL_COUNT,new Object[]{invoiceNo},Integer.class);
			mlo=jdbcTemplate.queryForObject(InvoiceQueryUtil.SELECT_MLO_OF_INVOICE,new Object[]{invoiceNo},String.class);
			
			}catch(EmptyResultDataAccessException e){}
			if (blCount >0){
				sql=InvoiceQueryUtil.GetInvoicePrintList;
				try{
					
				bboPol=jdbcTemplate.queryForObject(InvoiceQueryUtil.SELECT_BBO_POL,new Object[]{invoiceNo},String.class);
				hapPol=jdbcTemplate.queryForObject(InvoiceQueryUtil.SELECT_HAP_POL,new Object[]{invoiceNo},String.class);
				
				if(bboPol == null)
				bboPol = ""; 	
				
				if(hapPol == null)
				hapPol = "";				
					
				
				}catch(EmptyResultDataAccessException em){}
			}else{
				sql=GeneralInvoiceQueryUtil.GetInvoicePrintListNew;
			}
			
			if(blCount>0 && mlo.equals("HAP") ) {
				sql=GeneralInvoiceQueryUtil.GetInvoicePrintList_group_hap_NEW;
			}
			
			String newText = invoiceNo.substring(0, 3);
			if(newText.equals("SIN") && (!mlo.equalsIgnoreCase("HMM"))   ){
				sql=GeneralInvoiceQueryUtil.GetInvoicePrintListLumpSum;	
			}
			
			List<Map<String, Object>> rows =null;
			rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo });
			List<Invoice> lInvoiceBean = new ArrayList();
			int count = 1,countThc =1;String happolpod="";
			for (Map row : rows) {
				Invoice bean = new Invoice();
				bean.setVoyageIdwithhdr((String) row.get("voyageIdwithhdr"));

				if (count == 1) {
					if (blCount > 0 && (!bboPol.isEmpty() || !hapPol.isEmpty())) {
						if (!bboPol.isEmpty()) {
							bean.setPol(bboPol);
						} else {
							bean.setPol(hapPol);
						}
					} else {
						bean.setPol((String) row.get("pol"));
					}
					bean.setPod((String) row.get("pod"));
				}
				
				if(blCount >0 && mlo.equals("HAP") && !happolpod.equals(row.get("invpol").toString()+row.get("invpod").toString())) {
//					if HAP and multiple BL pol and pod appended for print description 
					bean.setPol((String) row.get("invpol"));
					bean.setPod((String) row.get("invpod"));
				}
				
				if (prevAccountHead.equals(row.get("accountHead"))) {
					bean.setAccountHead(null);
					bean.setSurid(null);
				} else {
					bean.setAccountHead((String) row.get("accountHead"));
					bean.setSurid((String) row.get("surid"));
				}

				prevAccountHead = (String) row.get("accountHead");

				bean.setAmountaed(Double.parseDouble((String.valueOf(row.get("amountaed")))));
				bean.setAmountusd(Double.parseDouble((String.valueOf(row.get("amountusd")))));

				bean.setVatCode(convertNullString((String.valueOf(row.get("vattype")))));
				if (String.valueOf(row.get("vataed")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vataed"))))
					bean.setVatAed(Double.parseDouble((String.valueOf(row.get("vataed")))));
				if (String.valueOf(row.get("vatusd")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vatusd"))))
					bean.setVatUsd(Double.parseDouble((String.valueOf(row.get("vatusd")))));

			

				lInvoiceBean.add(bean);
				count++;
				happolpod=row.get("invpol").toString()+row.get("invpod").toString();
			}
			
			

			return lInvoiceBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	private String convertNullString(String value) {
		try {
			if (value.trim() == "null" || value.equals("null") && value == null)
				value = "";
		} catch (Exception e) {
			value = "";
			return value;
		}
		return value;
	}

	// print preview
	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForViewPreview(String invoiceNo) {
		PrintGeneralInvoiceBean objGeneralInvoiceBean = null;
		List<GeneralInvoiceDetailBean> lGIDetList = new ArrayList<>();
		List<SlotMessageDtlBean> stackUsageList = new ArrayList<>();
		List<SlotMessageDtlBean> slotMsgContainerList = new ArrayList<>();
		try {
			objGeneralInvoiceBean = new PrintGeneralInvoiceBean();

			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_HDR_VIEW_DRAFT, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(PrintGeneralInvoiceBean.class));

			lGIDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_VIEW_DRAFT, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
					new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));

			if ("Y".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
				slotMsgContainerList = slotmessagedtlList(objGeneralInvoiceBean);
				objGeneralInvoiceBean.setSlotMsgContainerList(slotMsgContainerList);
				objGeneralInvoiceBean.setStackUsageContList(slotMsgContainerList);
			} else if ("N".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated()) && objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);

			}

			if ((objGeneralInvoiceBean.getStackUsageContList() == null || objGeneralInvoiceBean.getStackUsageContList().size() == 0)
					&& objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);
				objGeneralInvoiceBean.setSlotMsgContainerList(stackUsageList);
			}
			List<Map<String, Object>> vatInDt = jdbcTemplate
					.queryForList(
							" select count(*) as cont from GENERALINVOICE_HDR_DRAFT where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? and  (gi_company_code='C0001')  ",
							new Object[] { invoiceNo });
			objGeneralInvoiceBean.setCheckVATDate("N");
			for (Map<String, Object> vatDt : vatInDt) {
				if (Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0) {
					objGeneralInvoiceBean.setCheckVATDate("Y");
				}
			}

			try {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList("select ex_voyage_name,pot1,distination_port,load_port from stack_usage,trans_discharge_load"
						+ "   where   stack_invoice_id=? and trans_discharge_load.stack_usage_id=stack_usage.stack_usage_id limit 1", new Object[] { invoiceNo });
				for (Map row : rows) {
					objGeneralInvoiceBean.setExvoyage(String.valueOf(row.get("ex_voyage_name")));
					if (objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
						objGeneralInvoiceBean.setPol("");
						objGeneralInvoiceBean.setPod("");
						objGeneralInvoiceBean.setFpod("");
					} else {
						objGeneralInvoiceBean.setPol(String.valueOf(row.get("load_port")));
						objGeneralInvoiceBean.setPod(String.valueOf(row.get("pot1")));
						objGeneralInvoiceBean.setFpod(String.valueOf(row.get("distination_port")));
					}

				}

			} catch (Exception e) {

			}
			objGeneralInvoiceBean.setInvoicesub(invoiceNo.substring(0, 3));
			System.out.println(objGeneralInvoiceBean.getExvoyage());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_TOTAL_DRAFT, new Object[] { invoiceNo });
			for (Map row : rows) {
				objGeneralInvoiceBean.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());

			}

			objGeneralInvoiceBean.setGiDtl(lGIDetList);

			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getCurrencyName()));
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getCompanyCurrency()));
			objGeneralInvoiceBean.setFiles(fetchFileName(invoiceNo));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}

	public double checkDoubleData(String value) {
		double val = 0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public double checkDoubleData(Double value) {
		double val = 0.0;
		try {
			val = value == null || value.isNaN() ? 0.0 : value;
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	private List<QuotationFileBean> fetchFileName(String invoiceno) {
		List<QuotationFileBean> quotCharges = new ArrayList<>();

		try {
			String filepath = ConfigurationProps.quotationFilesPath + "/" + invoiceno;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setInvoice(invoiceno);
						;
						quotCharges.add(bean);

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForView2(String invoiceNo) {
		PrintGeneralInvoiceBean objGeneralInvoiceBean = null;
		List<GeneralInvoiceDetailBean> lGIDetList = new ArrayList<>();
		List<SlotMessageDtlBean> stackUsageList = new ArrayList<>();
		List<SlotMessageDtlBean> slotMsgContainerList = new ArrayList<>();
		try {
			objGeneralInvoiceBean = new PrintGeneralInvoiceBean();

			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_HDR_VIEW2, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(
					PrintGeneralInvoiceBean.class));

			lGIDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_VIEW2, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
					new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));

			if ("Y".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
				slotMsgContainerList = slotmessagedtlList(objGeneralInvoiceBean);
				objGeneralInvoiceBean.setSlotMsgContainerList(slotMsgContainerList);
			} else if ("N".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated()) && objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);

			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_TOTAL, new Object[] { invoiceNo });
			for (Map row : rows) {
				objGeneralInvoiceBean.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());
			}

			objGeneralInvoiceBean.setGiDtl(lGIDetList);

			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getCurrencyName()));
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getCompanyCurrency()));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}

	public List<SlotMessageDtlBean> slotmessagedtlList(PrintGeneralInvoiceBean invoice) {
		List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {
			blNo = invoice.getBl();
			LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

			voyage = invoice.getVoyage();
			String slotmsgquery = GeneralInvoiceQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol() + "' and mlo_code='"
					+ loadingSummaryContainerBean.getMlo() + "'";

			objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

			System.out.println("Cont dtl = " + slotmsgquery + " and BILL_NO = '" + blNo + "'");

			if (objSlotdtllist.size() == 0) {
				
				String invoiceNumber = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.invoiceCheck, new Object[] { blNo }, String.class);

				String slotmsgqueryforInvoice = GeneralInvoiceQueryUtil.queryforInvoicedContainers + " and pol='" + loadingSummaryContainerBean.getPol() + "' and sd.mlo_code='"
						+ loadingSummaryContainerBean.getMlo() + "' and sd.status = '" + invoiceNumber+"'";

				objSlotdtllist = jdbcTemplate.query(slotmsgqueryforInvoice, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				
				if (  objSlotdtllist.size() == 0) {	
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

				objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
			}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in GI Slot Msg data :::", e);
		}
		return objSlotdtllist;
	}
	
	public List<SlotMessageDtlBean> slotmessagedtlListHAP(PrintGeneralInvoiceBean invoice) {
		List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {
			blNo = invoice.getBl();
			LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);
			int count = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.check_GI_GROUP_IN_HAP, new Object[] { invoice.getInvoiceNo() }, Integer.class);
			if (count > 0) {
				blNo = jdbcTemplate.queryForObject("select string_agg(sbd.bl_no,''',''')   from singleinvoice_bl_dtl sbd where sbd.invoice_no in (select gimg.single_inv_no from group_invoice_mapping_gi gimg where gimg.general_inv_no='"+invoice.getInvoiceNo()+"')", String.class);
				String invoiceNumber = jdbcTemplate.queryForObject("select string_agg(invoice_no,''',''') from singleinvoice_bl_dtl where bl_no in ('"+blNo+"')", String.class);
				System.out.println(invoiceNumber);
				String slotmsgqueryforInvoice = "";
				slotmsgqueryforInvoice = GeneralInvoiceQueryUtil.queryforInvoicedContainers + " and sd.status in ('" + invoiceNumber+"')";

				objSlotdtllist = jdbcTemplate.query(slotmsgqueryforInvoice, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

			} else {
			

			voyage = invoice.getVoyage();
			String slotmsgquery = GeneralInvoiceQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol() + "' and mlo_code='"
					+ loadingSummaryContainerBean.getMlo() + "'";

			objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and (BILL_NO in ('" + blNo + "'))", new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
			System.out.println("Cont dtl = " + slotmsgquery + " and (BILL_NO in ('" + blNo + "'))");

			if (objSlotdtllist.size() == 0) {
				
				String invoiceNumber = jdbcTemplate.queryForObject("select string_agg(invoice_no,''',''') from singleinvoice_bl_dtl where bl_no in ('"+blNo+"')", String.class);
				String slotmsgqueryforInvoice = "";
				if (voyage != null && !voyage.isEmpty() ) {
					slotmsgqueryforInvoice = GeneralInvoiceQueryUtil.queryforInvoicedContainers + " and voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol() + "' and sd.mlo_code='"
							+ loadingSummaryContainerBean.getMlo() + "' and sd.status in ('" + invoiceNumber+"')";
				} else {
					slotmsgqueryforInvoice = GeneralInvoiceQueryUtil.queryforInvoicedContainers + " and pol='" + loadingSummaryContainerBean.getPol() + "' and sd.mlo_code='"
							+ loadingSummaryContainerBean.getMlo() + "' and sd.status in ('" + invoiceNumber+"')";
				}

				objSlotdtllist = jdbcTemplate.query(slotmsgqueryforInvoice, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

				
				if (  objSlotdtllist.size() == 0) {	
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

				objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
			}
			}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in GI Slot Msg data :::", e);
		}
		return objSlotdtllist;
	}

	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, " + " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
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
			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userId }, new BeanPropertyRowMapper<>(
					BunkerRateEmployeeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return objEmployeeBean;
	}

	@Override
	public String getPayerMail(String payerId) {
		String sPayerMail = "";
		try {
			sPayerMail = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GETPAYERMAILID, new Object[] { payerId }, String.class);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return sPayerMail;
	}

	@Override
	public ArrayList getSlotDetail(String voyage, String mloCode, String pol, String pod, String invoiceNo) {/*
																											 * List
																											 * <
																											 * SlotMessageDtlBean
																											 * >
																											 * slot_msg_cont_list
																											 * =
																											 * new
																											 * ArrayList
																											 * <
																											 * SlotMessageDtlBean
																											 * >
																											 * (
																											 * )
																											 * ;
																											 * try
																											 * {
																											 * voyagewithdir
																											 * =
																											 * getVoyageforslot
																											 * (
																											 * voyage
																											 * ,
																											 * pol
																											 * )
																											 * ;
																											 * 
																											 * try
																											 * {
																											 * slot_msg_cont_list
																											 * =
																											 * jdbcTemplate
																											 * .
																											 * query
																											 * (
																											 * GeneralInvoiceQueryUtil
																											 * .
																											 * GETCOMPANYUSERLIST
																											 * ,
																											 * new
																											 * Object
																											 * [
																											 * ]
																											 * {
																											 * userId
																											 * }
																											 * ,
																											 * new
																											 * BeanPropertyRowMapper
																											 * <
																											 * SlotMessageDtlBean
																											 * >
																											 * (
																											 * SlotMessageDtlBean
																											 * .
																											 * class
																											 * )
																											 * )
																											 * ;
																											 * 
																											 * }
																											 * catch
																											 * (
																											 * DataAccessException
																											 * e
																											 * )
																											 * {
																											 * LOGGER
																											 * .
																											 * error
																											 * (
																											 * "Error in Port LIST"
																											 * ,
																											 * e
																											 * )
																											 * ;
																											 * }
																											 * 
																											 * PreparedStatement
																											 * pst
																											 * =
																											 * connection
																											 * .
																											 * prepareStatement
																											 * (
																											 * slotmsgquery
																											 * )
																											 * ;
																											 * rs
																											 * =
																											 * pst
																											 * .
																											 * executeQuery
																											 * (
																											 * )
																											 * ;
																											 * while
																											 * (
																											 * rs
																											 * .
																											 * next
																											 * (
																											 * )
																											 * )
																											 * {
																											 * SlotMessageDtl
																											 * slotMessageDtl
																											 * =
																											 * new
																											 * SlotMessageDtl
																											 * (
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setSlot_dtl_id
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 1
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setVessel
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 2
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setVoyage_id
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 3
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setMlo
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 4
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setPol
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 5
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setPod
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 6
																											 * )
																											 * )
																											 * ;
																											 * 
																											 * /
																											 * /
																											 * String
																											 * voyagewithdir
																											 * =
																											 * getVoyageforslot
																											 * (
																											 * pst1
																											 * ,
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 3
																											 * )
																											 * ,
																											 * /
																											 * /
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 5
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setVoyageIdwithdir
																											 * (
																											 * voyagewithdir
																											 * )
																											 * ;
																											 * 
																											 * slotMessageDtl
																											 * .
																											 * setSail_date
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 7
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setContainer_NO
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 8
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setSize
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 9
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setStowage
																											 * (
																											 * rs
																											 * .
																											 * getLong
																											 * (
																											 * 10
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setWeight
																											 * (
																											 * rs
																											 * .
																											 * getDouble
																											 * (
																											 * 11
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setContr_type
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 12
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setClas
																											 * (
																											 * trim
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 13
																											 * )
																											 * )
																											 * )
																											 * ;
																											 * /
																											 * /
																											 * Imco
																											 * Class
																											 * slotMessageDtl
																											 * .
																											 * setSetting
																											 * (
																											 * trim
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 14
																											 * )
																											 * )
																											 * )
																											 * ;
																											 * /
																											 * /
																											 * Refer
																											 * Temp
																											 * slotMessageDtl
																											 * .
																											 * setRemarks
																											 * (
																											 * trim
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 15
																											 * )
																											 * )
																											 * )
																											 * ;
																											 * slot_msg_cont_list
																											 * .
																											 * add
																											 * (
																											 * slotMessageDtl
																											 * )
																											 * ;
																											 * }
																											 * 
																											 * }
																											 * catch
																											 * (
																											 * SQLException
																											 * sqle
																											 * )
																											 * {
																											 * throw
																											 * sqle
																											 * ;
																											 * 
																											 * }
																											 */
		return null;

	}

	@Override
	public String getSailingDate(String sVoyageCode, String sPol, String sCustomer) {
		String sSailingDate = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GETSAILINGDATE, new Object[] { sVoyageCode, sPol, sCustomer });
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {

					sSailingDate = String.valueOf(row.get("sailing_date"));
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return sSailingDate;
	}

	@Override
	public String getSailingDateByBl(String bl){
		String sSailingDate = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GETSAILINGDATE_by_bl, new Object[] {bl});
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					sSailingDate = String.valueOf(row.get("sailing_date"));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sSailingDate;
	}
	
	// last details

	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		String paymentCountry = "";
		try {
			paymentCountry = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GETPAYE_COUNTRY, new Object[] { invoice }, String.class);
			System.out.println("paymentCountry" + paymentCountry);
			// paymentCountry =
			// String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	@Override
	public String checkPayerForIndiaBankDetailsPreview(String invoice) {
		String paymentCountry = "";
		try {
			paymentCountry = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GETPAYE_COUNTRY_DRAFT, new Object[] { invoice }, String.class);
			System.out.println("paymentCountry" + paymentCountry);
			// paymentCountry =
			// String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	@Override
	public boolean toVerify(GeneralInvoiceBean objGeneralInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean verified = false;
		try {
			int iTemp = jdbcTemplate.update(GeneralInvoiceQueryUtil.update_verify, new Object[] { userDetails.getUserId(), objGeneralInvoiceBean.getInvoiceNo() });
			if (iTemp > 0) {
				verified = true;
			}
		} catch (Exception e) {
			//LOGGER.error("Error in Add Account Head Master", e);
		}

		return verified;
	}

	@Override
	public GeneralInvoiceBean checkblalreadyexist(String sBlno) {
		GeneralInvoiceBean bean = new GeneralInvoiceBean();
		try {
			int id = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CHECK_INVOICE_GEN_WITH_BL, new Object[] { sBlno }, Integer.class);
			bean.setCount(id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public String getGeneralInvoiceForViewMail(String invoiceNo) {

		String filename = "";
		try {
			filename = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CHECK_FILENAME, new Object[] { invoiceNo }, String.class);
			System.out.println("FileNAME" + filename);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return filename;

	}

	// last details

	@Override
	@Transactional
	public synchronized GeneralInvoiceResultBean saveMiscInvoice(GeneralInvoiceBean objGeneralInvoiceBean) {
		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sLocation = getLocationForGeneralInvoice(objGeneralInvoiceBean.getCompanyCode());
		String sInvoiceNo = generateMiscInvoiceNo(sLocation);
		objGeneralInvoiceBean.setInvoiceNo(sInvoiceNo);

		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
			objGeneralInvoiceBean.setBlRelated("Y");
		} else {
			objGeneralInvoiceBean.setBlRelated("N");
		}
		if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getDfRelated())) {
			objGeneralInvoiceBean.setDfRelated("Y");
		} else {
			objGeneralInvoiceBean.setDfRelated("N");
		}
		try {
			String accounthead = "";
			/*
			 * if(objGeneralInvoiceBean.getCompanyCode().equals("C0001")){ for
			 * (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean :
			 * objGeneralInvoiceBean.getGIDtl()) { int serviceType =
			 * jdbcTemplate
			 * .queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE,new
			 * Object[]{
			 * objGeneralInvoiceDetailBean.getAccountHead()},Integer.class);
			 * if(serviceType==0){ accounthead=
			 * " VAT account not mapped for account "
			 * +objGeneralInvoiceDetailBean.getAccountHead(); } } }
			 */
			if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
				for (GeneralInvoiceDetailBean bean : objGeneralInvoiceBean.getGIDtl()) {
					TCamt += bean.getTcAmount();
					BCamt += bean.getBcAmount();
					if (objGeneralInvoiceBean.getCompanyCode().equals("C0001")) {
						TCamt += checkDoubleData(bean.getVatTcAmount());
						BCamt += checkDoubleData(bean.getVatBcAmount());
					}
				}

				jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_MISC_INVOICE_HDR,
						new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(),
								objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getQuotationNumber(), objGeneralInvoiceBean.getSubject(),
								objGeneralInvoiceBean.getCurrencyName(), Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), objGeneralInvoiceBean.getVoyage(),
								objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(), BCamt, TCamt,
								objGeneralInvoiceBean.getMloName(), objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(),
								objGeneralInvoiceBean.getCompanyCode(), objGeneralInvoiceBean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
								AccountsConstants.TRADE_DEBTORS_SG, objGeneralInvoiceBean.getFpod() });
				UserLog userLog = userlogDao.userLogForInsert(objGeneralInvoiceBean, objGeneralInvoiceBean.getInvoiceNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog, null);

				if ((objGeneralInvoiceBean.getBlRelated() == "Y") && (objGeneralInvoiceBean.getBl() != null)) {
					if (objGeneralInvoiceBean.getBl().length() > 0) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBL, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getBl() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}

				// isSuccess =
				// saveGeneralInvoiceCreditHeaderProcedureCall(objGeneralInvoiceBean);

				isSuccess = saveMISCInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean.getGIDtl(), objGeneralInvoiceBean);
				generalInvoiceResultBean.setSuccess(isSuccess);

			} else {
				generalInvoiceResultBean.setMessage(accounthead);
				generalInvoiceResultBean.setSuccess(false);
			}
		} catch (DuplicateKeyException e) {
			e.printStackTrace();
			if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("gi_invno_ukey")) {
				generalInvoiceResultBean.setMessage("Duplicate values occured.");
			}
		}
		generalInvoiceResultBean.setCode(sInvoiceNo);
		return generalInvoiceResultBean;
	}

	public String generateMiscInvoiceNo(String sLocation) {

		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm, sStatingNo;
		int sGITermLength = 0;
		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = "PRI-" + sCurrentYear;
			sStatingNo = "PRI-" + sCurrentYear + "0200";
			sGITermLength = (sGITerm.length() + 1);

		} else {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = "SIMISC" + sCurrentYear;
			sStatingNo = "SIMISC" + sCurrentYear + "00001";
			sGITermLength = (sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_MISC_INVOICE_NO, new Object[] { sStatingNo, sGITermLength - 1, sGITerm,
				sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}

		return sInvoiceNo;
	}

	@Override
	public List<GeneralInvoiceBean> MiscInvoiceList(int limit, int offset, String formCode, String userId) {
		List<GeneralInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			lGeneralInvoiceList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETMISCINVOICELIST, new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(
					GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lGeneralInvoiceList;
	}

	@Override
	public PrintGeneralInvoiceBean MiscInvoiceForView(String invoiceNo) {
		PrintGeneralInvoiceBean objGeneralInvoiceBean = null;
		List<GeneralInvoiceDetailBean> lGIDetList = new ArrayList<>();
		List<SlotMessageDtlBean> stackUsageList = new ArrayList<>();
		List<SlotMessageDtlBean> slotMsgContainerList = new ArrayList<>();
		try {
			objGeneralInvoiceBean = new PrintGeneralInvoiceBean();

			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_MISC_INVOICE_HDR_VIEW, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(
					PrintGeneralInvoiceBean.class));

			lGIDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_MISC_INVOICE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() }, new BeanPropertyRowMapper<>(
					GeneralInvoiceDetailBean.class));

			// if("Y".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())){
			// slotMsgContainerList = slotmessagedtlList(objGeneralInvoiceBean);
			// objGeneralInvoiceBean.setSlotMsgContainerList(slotMsgContainerList);
			// }else
			// if("N".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())
			// && objGeneralInvoiceBean.getSubject().contains("Stack Usage")){
			// stackUsageList =
			// jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW,
			// new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
			// new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
			//
			// objGeneralInvoiceBean.setStackUsageContList(stackUsageList);
			//
			//
			// }

			List<Map<String, Object>> vatInDt = jdbcTemplate
					.queryForList(
							" select count(*) as cont from miscinvoice_hdr where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? and  gi_company_code='C0001' ",
							new Object[] { invoiceNo });
			objGeneralInvoiceBean.setCheckVATDate("N");
			for (Map<String, Object> vatDt : vatInDt) {
				if (Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0) {
					objGeneralInvoiceBean.setCheckVATDate("Y");
				}
			}

			// try{
			//
			// List<Map<String, Object>> rows =
			// jdbcTemplate.queryForList("select ex_voyage_name,pot1,distination_port,load_port from stack_usage,trans_discharge_load"
			// +
			// "   where   stack_invoice_id=? and trans_discharge_load.stack_usage_id=stack_usage.stack_usage_id limit 1",
			// new Object[] { invoiceNo });
			// for (Map row : rows) {
			// objGeneralInvoiceBean.setExvoyage(String.valueOf(row.get("ex_voyage_name")));
			// objGeneralInvoiceBean.setPol(String.valueOf(row.get("load_port")));
			// objGeneralInvoiceBean.setPod(String.valueOf(row.get("pot1")));
			// objGeneralInvoiceBean.setFpod(String.valueOf(row.get("distination_port")));
			// }
			//
			// }catch(Exception e){
			//
			// }
			objGeneralInvoiceBean.setInvoicesub(invoiceNo.substring(0, 2));
			System.out.println(objGeneralInvoiceBean.getExvoyage());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_MISC_INVOICE_DTL_TOTAL, new Object[] { invoiceNo });
			for (Map row : rows) {
				objGeneralInvoiceBean.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());

			}

			objGeneralInvoiceBean.setGiDtl(lGIDetList);

			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getCurrencyName()));
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getCompanyCurrency()));
			objGeneralInvoiceBean.setFiles(fetchFileName(invoiceNo));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}

	@Override
	public GeneralInvoiceBean editMiscInvoice(String generalInvoiceNo) {

		GeneralInvoiceBean objGeneralInvoiceBean = null;
		try {
			objGeneralInvoiceBean = new GeneralInvoiceBean();

			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.EDITMISCINVOICE, new Object[] { generalInvoiceNo }, new BeanPropertyRowMapper<>(
					GeneralInvoiceBean.class));

			objGeneralInvoiceBean.setbLlist(getBlList(objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getCustomerName()));
			objGeneralInvoiceBean.setCustomerList(getCustomerList());
			objGeneralInvoiceBean.setVesselList(getVesselList());
			objGeneralInvoiceBean.setVoyageList(getVoyageList(objGeneralInvoiceBean.getVesselName()));
			objGeneralInvoiceBean.setMloList(getMLOMisc());
			objGeneralInvoiceBean.setPortList(getportList(objGeneralInvoiceBean.getVoyage()));
			getBlDetail(objGeneralInvoiceBean);
			objGeneralInvoiceBean = MiscInvoiceDetailList(objGeneralInvoiceBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit data GI", e);
		}

		return objGeneralInvoiceBean;

	}

	private GeneralInvoiceBean MiscInvoiceDetailList(GeneralInvoiceBean objGeneralInvoiceBean) {
		List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = new ArrayList<>();
		lgeneralInvoiceDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.getMISC_INVOICE_DTL_EDIT, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
				new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));

		objGeneralInvoiceBean.setGIDtl(lgeneralInvoiceDetList);

		return objGeneralInvoiceBean;
	}

	@Override
	public boolean updateMiscInvoice(GeneralInvoiceBean objGeneralInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		boolean isSuccess = false;
		GeneralInvoiceBean oldHeadter = editMiscInvoice(objGeneralInvoiceBean.getInvoiceNo());
		List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = oldHeadter.getGIDtl();
		try {
			objGeneralInvoiceBean.setCompanyCode(companyCode);
			if ("true".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
				objGeneralInvoiceBean.setBlRelated("Y");
			} else {
				objGeneralInvoiceBean.setBlRelated("N");
			}
			if ("True".equalsIgnoreCase(objGeneralInvoiceBean.getDfRelated())) {
				objGeneralInvoiceBean.setDfRelated("Y");
			} else {
				objGeneralInvoiceBean.setDfRelated("N");
			}
			int iGIUpt = jdbcTemplate.update(
					GeneralInvoiceQueryUtil.UPDATE_MISC_INVOICE_HDR,
					new Object[] { objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(), objGeneralInvoiceBean.getCustomerName(),
							objGeneralInvoiceBean.getSubject(), objGeneralInvoiceBean.getCurrencyName(), Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()),
							objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(),
							objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getMloName(),
							objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(), objGeneralInvoiceBean.getCompanyCode(), null,
							userId, objGeneralInvoiceBean.getInvoiceNo() });

			if (iGIUpt > 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldHeadter, objGeneralInvoiceBean, objGeneralInvoiceBean.getInvoiceNo(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldHeadter, objGeneralInvoiceBean, userLog, null);
				// if ((objGeneralInvoiceBean.getBlRelated() == "Y") &&
				// (objGeneralInvoiceBean.getBl() != null)) {
				// jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL,
				// new Object[] { objGeneralInvoiceBean.getInvoiceNo() });
				// if (objGeneralInvoiceBean.getBl().length() > 0) {
				// jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL,
				// new Object[] { objGeneralInvoiceBean.getInvoiceNo() });
				// jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBL,
				// new Object[] { objGeneralInvoiceBean.getInvoiceNo(),
				// objGeneralInvoiceBean.getBl() });
				// }
				// }
				int iDelGIDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_MISC_INVOICE_DTL, new Object[] { objGeneralInvoiceBean.getInvoiceNo() });
				// if (iDelGIDtl > 0) {
				// objGeneralInvoiceBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyName());
				// isSuccess =
				// deleteGeneralInvoiceHeaderProcedureCall(objGeneralInvoiceBean);
				// isSuccess =
				// saveGeneralInvoiceCreditHeaderProcedureCall(objGeneralInvoiceBean);
				// }
				if (iDelGIDtl > 0) {
					List<GeneralInvoiceDetailBean> alDetailList = objGeneralInvoiceBean.getGIDtl();
					String invoiceNo = objGeneralInvoiceBean.getInvoiceNo();
					isSuccess = saveMISCInvoiceDetails(invoiceNo, alDetailList, objGeneralInvoiceBean);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN UPDATE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	@Override
	public List<GeneralInvoiceBean> getAccountHeadListRevenue() {
		List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();
		try {
			lAccountHeadList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETACCOUNTHEAD_MISC_REVENUE, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lAccountHeadList;
	}

	@Override
	public String checkMISCPayerForIndiaBankDetails(String invoice) {
		String paymentCountry = "";
		try {
			paymentCountry = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GETPAYE_COUNTRY_MISC, new Object[] { invoice }, String.class);
			System.out.println("paymentCountry" + paymentCountry);
			// paymentCountry =
			// String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	@Override
	public List<GeneralInvoiceBean> getMLOMisc() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		List<GeneralInvoiceBean> lMLOList = new ArrayList<>();
		try {

			lMLOList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETMLOLISTMISC, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in MLO LIST", e);
		}
		return lMLOList;

	}

	@Override
	public BillOfLaddingBean printBLGI(String invoice, String billtype) throws CustomException {
		String Billno = null;
		try {
			Billno = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_BL_NO_SIGI, new Object[] { invoice }, String.class);
		} catch (Exception e) {

		}

		BillOfLadingBean objbean = new BillOfLadingBean();
		String viewquery = null;
		String days = null;
		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();
		BillOfLaddingBean objPortMaster = new BillOfLaddingBean();

		try {
			if (Billno != null) {
				Map portMasterVal = jdbcTemplate.queryForMap(BillOfLaddingQueryUtill.sGetbillofladdinglistValuesOnEDit, Billno);
				// days=jdbcTemplate.queryForObject(InvoiceQueryUtil.SELECT_CREDIT_DAYS,new
				// Object[]{invoice},String.class);
				// if(days != null && !days.equalsIgnoreCase("0"))
				// objPortMaster.setCreditDays(days);
				objPortMaster.setBillNo(String.valueOf(portMasterVal.get("billNo")));
				objPortMaster.setSailDate(String.valueOf(portMasterVal.get("sailDate")));
				objPortMaster.setBillDate(String.valueOf(portMasterVal.get("billDate")));
				// objPortMaster.setMloName(String.valueOf(portMasterVal.get("mlo")));
				objPortMaster.setShipper1(checkData(String.valueOf(portMasterVal.get("mlo"))));
				objPortMaster.setMloName(checkData(String.valueOf(portMasterVal.get("mlo"))));
				objPortMaster.setNotify(checkData(String.valueOf(portMasterVal.get("notify"))));
				objPortMaster.setLoading(String.valueOf(portMasterVal.get("loading")));
				objPortMaster.setShipper(checkData(String.valueOf(portMasterVal.get("shipperCode"))));
				objPortMaster.setShipperCode(checkData(String.valueOf(portMasterVal.get("shipperCode"))));
				objPortMaster.setConsignee(checkData(String.valueOf(portMasterVal.get("consignee"))));
				objPortMaster.setVessel(checkData(String.valueOf(portMasterVal.get("vessel"))));
				objPortMaster.setVoyage(checkData(String.valueOf(portMasterVal.get("voyage"))));
				objPortMaster.setPol(checkData(String.valueOf(portMasterVal.get("pol"))));
				objPortMaster.setPod(String.valueOf(portMasterVal.get("pod")));
				objPortMaster.setPlace(checkData(String.valueOf(portMasterVal.get("pol"))));
				objPortMaster.setNobillofladding(checkData(String.valueOf(portMasterVal.get("nobillofladding"))));
				objPortMaster.setMarksandnumbers(checkData(String.valueOf(portMasterVal.get("marksandnumbers"))));
				objPortMaster.setNoofpackers(checkData(String.valueOf(portMasterVal.get("noofpackers"))));
				objPortMaster.setDescofgoods(checkData(String.valueOf(portMasterVal.get("descofgoods"))));
				objPortMaster.setGrossweight(checkData(String.valueOf(portMasterVal.get("grossweight"))));
				objPortMaster.setFright(checkData(String.valueOf(portMasterVal.get("fright"))));
				objPortMaster.setService(checkData(String.valueOf(portMasterVal.get("service"))));
				objPortMaster.setMesurement(checkData(String.valueOf(portMasterVal.get("mesurement"))));
				objPortMaster.setAgent(checkData(String.valueOf(portMasterVal.get("agent"))));
				objPortMaster.setValueReceipt(checkData(String.valueOf(portMasterVal.get("valueReceipt"))));
				objPortMaster.setCarriage(checkData(String.valueOf(portMasterVal.get("carriage"))));
				objPortMaster.setFpod(checkData(String.valueOf(portMasterVal.get("fpod"))));
				objPortMaster.setShipment(checkData(String.valueOf(portMasterVal.get("shipment"))));

				objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("consignee_address"))));
				objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("consignee_address1"))));
				objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("consignee_area"))));
				objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("consignee_country_id"))));
				objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("consignee_tele_num"))));
				objPortMaster.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeAddr"))));

				if (CommonExcelUtils.isEmpty(objPortMaster.getConsigneeMloAddr())) {
					objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
					objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
					objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("mlo_area"))));
					objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("MLO_country_id"))));
					objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
					objPortMaster.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeMloAddrDtl"))));
				}

				objPortMaster.setisEdit(true);
				objPortMasterbean.setSetEditData(objPortMaster);
			} else {
				System.out.println("GI-Not BL Related");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPortMaster;
	}

	@Override
	public BillOfLaddingBean printBLGIPreview(String invoice, String billtype) throws CustomException {
		String Billno = null;
		try {
			Billno = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_BL_NO_SIGI_DRAFT, new Object[] { invoice }, String.class);
		} catch (Exception e) {

		}

		BillOfLadingBean objbean = new BillOfLadingBean();
		String viewquery = null;
		String days = null;
		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();
		BillOfLaddingBean objPortMaster = new BillOfLaddingBean();

		try {
			if (Billno != null) {
				Map portMasterVal = jdbcTemplate.queryForMap(BillOfLaddingQueryUtill.sGetbillofladdinglistValuesOnEDit, Billno);
				// days=jdbcTemplate.queryForObject(InvoiceQueryUtil.SELECT_CREDIT_DAYS,new
				// Object[]{invoice},String.class);
				// if(days != null && !days.equalsIgnoreCase("0"))
				// objPortMaster.setCreditDays(days);
				objPortMaster.setBillNo(String.valueOf(portMasterVal.get("billNo")));
				objPortMaster.setSailDate(String.valueOf(portMasterVal.get("sailDate")));
				objPortMaster.setBillDate(String.valueOf(portMasterVal.get("billDate")));
				// objPortMaster.setMloName(String.valueOf(portMasterVal.get("mlo")));
				objPortMaster.setShipper1(checkData(String.valueOf(portMasterVal.get("mlo"))));
				objPortMaster.setMloName(checkData(String.valueOf(portMasterVal.get("mlo"))));
				objPortMaster.setNotify(checkData(String.valueOf(portMasterVal.get("notify"))));
				objPortMaster.setLoading(String.valueOf(portMasterVal.get("loading")));
				objPortMaster.setShipper(checkData(String.valueOf(portMasterVal.get("shipperCode"))));
				objPortMaster.setShipperCode(checkData(String.valueOf(portMasterVal.get("shipperCode"))));
				objPortMaster.setConsignee(checkData(String.valueOf(portMasterVal.get("consignee"))));
				objPortMaster.setVessel(checkData(String.valueOf(portMasterVal.get("vessel"))));
				objPortMaster.setVoyage(checkData(String.valueOf(portMasterVal.get("voyage"))));
				objPortMaster.setPol(checkData(String.valueOf(portMasterVal.get("pol"))));
				objPortMaster.setPod(String.valueOf(portMasterVal.get("pod")));
				objPortMaster.setPlace(checkData(String.valueOf(portMasterVal.get("pol"))));
				objPortMaster.setNobillofladding(checkData(String.valueOf(portMasterVal.get("nobillofladding"))));
				objPortMaster.setMarksandnumbers(checkData(String.valueOf(portMasterVal.get("marksandnumbers"))));
				objPortMaster.setNoofpackers(checkData(String.valueOf(portMasterVal.get("noofpackers"))));
				objPortMaster.setDescofgoods(checkData(String.valueOf(portMasterVal.get("descofgoods"))));
				objPortMaster.setGrossweight(checkData(String.valueOf(portMasterVal.get("grossweight"))));
				objPortMaster.setFright(checkData(String.valueOf(portMasterVal.get("fright"))));
				objPortMaster.setService(checkData(String.valueOf(portMasterVal.get("service"))));
				objPortMaster.setMesurement(checkData(String.valueOf(portMasterVal.get("mesurement"))));
				objPortMaster.setAgent(checkData(String.valueOf(portMasterVal.get("agent"))));
				objPortMaster.setValueReceipt(checkData(String.valueOf(portMasterVal.get("valueReceipt"))));
				objPortMaster.setCarriage(checkData(String.valueOf(portMasterVal.get("carriage"))));
				objPortMaster.setFpod(checkData(String.valueOf(portMasterVal.get("fpod"))));
				objPortMaster.setShipment(checkData(String.valueOf(portMasterVal.get("shipment"))));

				objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("consignee_address"))));
				objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("consignee_address1"))));
				objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("consignee_area"))));
				objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("consignee_country_id"))));
				objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("consignee_tele_num"))));
				objPortMaster.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeAddr"))));

				if (CommonExcelUtils.isEmpty(objPortMaster.getConsigneeMloAddr())) {
					objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
					objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
					objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("mlo_area"))));
					objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("MLO_country_id"))));
					objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
					objPortMaster.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeMloAddrDtl"))));
				}

				objPortMaster.setisEdit(true);
				objPortMasterbean.setSetEditData(objPortMaster);
			} else {
				System.out.println("GI-Not BL Related");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPortMaster;
	}

	@Override
	public List<GeneralInvoiceBean> searchInvoiceDtl(GeneralInvoiceBean invoiceBean, String userId) {
		List<GeneralInvoiceBean> invoiceDtlList = new ArrayList<>();
		try {
			String formCode = "F0191";
			String sql = "";
			String query  = "";
			// String sql =
			// InvoiceQueryUtil.SEARCH_INVOICE_DTL_PAYMENT_CNTR;//SEARCH_INVOICE_DTL
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
				sql += " and k.voyage_code='" + invoiceBean.getVoyageCode().trim() + "'";
			}
			if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
				sql += " and k.pol='" + invoiceBean.getPol().trim() + "'";
			}
			if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
				sql += " and k.pod='" + invoiceBean.getPod().trim() + "'";
			}
			if (invoiceBean.getPayerCode() != null && !invoiceBean.getPayerCode().isEmpty()) {
				sql += " and PM.PAYER_CODE ='" + invoiceBean.getPayerCode().trim() + "'";
			}

			if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
				sql += " and  k.customer ='" + invoiceBean.getMloCode().trim() + "'";
			}
			if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
				sql += " and k.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
			}
			if (userId.equalsIgnoreCase("E685") || userId.equalsIgnoreCase("E751") || userId.equalsIgnoreCase("E1349") || userId.equalsIgnoreCase("E1348") || userId.equalsIgnoreCase("E1347")  || userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E754") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E865") || userId.equalsIgnoreCase("E1441") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1144") || userId.equalsIgnoreCase("E1151") || userId.equalsIgnoreCase("E1229") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1245") || userId.equalsIgnoreCase("E1452") || userId.equalsIgnoreCase("E1253") || userId.equalsIgnoreCase("E1352") || userId.equalsIgnoreCase("E1401") || userId.equalsIgnoreCase("E1414")) {
				query = GeneralInvoiceQueryUtil.GETGENERALINVOICELIST_SEARCH_NEW_SING_USR + sql + " order by CREATED_DT desc) TEMP";//GETGENERALINVOICELIST_SEARCH
			} else {
				query = GeneralInvoiceQueryUtil.GETGENERALINVOICELIST_SEARCH_NEW + sql + " order by CREATED_DT desc) TEMP";//GETGENERALINVOICELIST_SEARCH				
			}
			System.out.println("Invoice Search = " + query);
			invoiceDtlList = jdbcTemplate.query(query, new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}

	@Override
	public List<GeneralInvoiceBean> getInvoiceReport(GeneralInvoiceBean invoiceBean) {
		List<GeneralInvoiceBean> invoiceDtlList = new ArrayList<>();
		String Formcode = "F0191";
		String Exporttype=".xlsx";
		String ExportName="GeneralInvoice";
		
		try {
			String formCode = "F0191";
			String sql = "";
			// String sql =
			// InvoiceQueryUtil.SEARCH_INVOICE_DTL_PAYMENT_CNTR;//SEARCH_INVOICE_DTL
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
				sql += " and k.voyage_code='" + invoiceBean.getVoyageCode().trim() + "'";
			}
			if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
				sql += " and k.pol='" + invoiceBean.getPol().trim() + "'";
			}
			if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
				sql += " and k.pod='" + invoiceBean.getPod().trim() + "'";
			}
			if (invoiceBean.getPayerCode() != null && !invoiceBean.getPayerCode().isEmpty()) {
				sql += " and PM.PAYER_CODE ='" + invoiceBean.getPayerCode().trim() + "'";
			}

			if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
				sql += " and  k.customer ='" + invoiceBean.getMloCode().trim() + "'";
			}
			if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
				sql += " and k.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
			}

			String query = GeneralInvoiceQueryUtil.GETGENERALINVOICELIST_SEARCH + sql + " order by CREATED_DT desc) TEMP";//GETGENERALINVOICELIST_SEARCH
			System.out.println("Invoice Search = " + query);
			invoiceDtlList = jdbcTemplate.query(query, new Object[] { formCode, userDetails.getUserId() }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}

	@Override
	public List<GeneralInvoiceBean> getpayerList() {

		List<GeneralInvoiceBean> payerList = new ArrayList<>();
		try {
			payerList = jdbcTemplate.query(InvoiceQueryUtil.PAYER_NAME, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in payerlist", e);
		}
		return payerList;
	}
	
	@Override
	public List<GeneralInvoiceBean> getAccountHeadListGL() {
		List<GeneralInvoiceBean> lAccountHeadList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if(userDetails.getUserId().equalsIgnoreCase("E365") || userDetails.getUserId().equalsIgnoreCase("E1226") || userDetails.getUserId().equalsIgnoreCase("E1255")){
			lAccountHeadList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETACCOUNTHEADLISTGL_MYRA,
					new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}
			else {
				lAccountHeadList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETACCOUNTHEADLISTGL,
						new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lAccountHeadList;
	}
	
	@Override
	public GeneralInvoiceResultBean saveAutoGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode) {
		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		GeneralInvoiceBean Hdrbean  = objGeneralInvoiceBean.getBean();
		String sLocation = getLocationForGeneralInvoice(Hdrbean.getCompanyCode());
		String sInvoiceNo = generateGeneralInvoiceNoDraft(sLocation,Hdrbean.getInvoiceDate());
		System.out.println("Inv Date "+  Hdrbean.getInvoiceDate() + " Inv No "+ sInvoiceNo);
		Hdrbean.setInvoiceNo(sInvoiceNo);

		String Customer = Hdrbean.getCustomerName();
		String InvoiceDate = Hdrbean.getInvoiceDate();

		if ("True".equalsIgnoreCase(Hdrbean.getBlRelated())) {
			Hdrbean.setBlRelated("Y");
		} else {
			Hdrbean.setBlRelated("N");
		}
		if ("True".equalsIgnoreCase(Hdrbean.getDfRelated())) {
			Hdrbean.setDfRelated("Y");
		} else {
			Hdrbean.setDfRelated("N");
		}
		try {
			String accounthead = "";
			/*
			 * if(objGeneralInvoiceBean.getCompanyCode().equals("C0001")){ for
			 * (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean :
			 * objGeneralInvoiceBean.getGIDtl()) { int serviceType =
			 * jdbcTemplate
			 * .queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE,new
			 * Object[]{
			 * objGeneralInvoiceDetailBean.getAccountHead()},Integer.class);
			 * if(serviceType==0){ accounthead=
			 * " VAT account not mapped for account "
			 * +objGeneralInvoiceDetailBean.getAccountHead(); } } }
			 */
			if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
				for (GeneralInvoiceDetailBean bean : objGeneralInvoiceBean.getGIDtl()) {

					if (Hdrbean.getBlRelated().equalsIgnoreCase("Y")) {
						TCamt += bean.getBcAmount() * Double.parseDouble(Hdrbean.getExchangeRate());
					} else {
						TCamt += bean.getTcAmount();
					}

					System.out.println("Tc amt " + bean.getTcAmount());
					BCamt += bean.getBcAmount();
					System.out.println("Bc amt " + bean.getBcAmount());

					if (Hdrbean.getCompanyCode().equals("C0001")) {
						TCamt += checkDoubleData(bean.getVatTcAmount());
						BCamt += checkDoubleData(bean.getVatBcAmount());
					}
				}
				Hdrbean.setTotalBCamount(BCamt);
				Hdrbean.setTotalTCamount(TCamt);
			if(BCamt>0){	
				jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DRAFT_HDR,
						new Object[] { sInvoiceNo, Hdrbean.getInvoiceDate(), Hdrbean.getBlRelated(),
								Hdrbean.getCustomerName(), Hdrbean.getQuotationNumber(), Hdrbean.getSubject(),
								Hdrbean.getCurrencyCode(), Double.parseDouble(Hdrbean.getExchangeRate()), Hdrbean.getVoyage(),
								Hdrbean.getServiceName(), Hdrbean.getUnit20(), Hdrbean.getUnit40(), BCamt, TCamt,
								Hdrbean.getMloName(), Hdrbean.getVesselName(), Hdrbean.getPol(), Hdrbean.getPod(),
								Hdrbean.getCompanyCode(), Hdrbean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
								AccountsConstants.TRADE_DEBTORS_SG, Hdrbean.getFpod(), mode });
				// UserLog userLog =
				// userlogDao.userLogForInsert(objGeneralInvoiceBean,
				// objGeneralInvoiceBean.getInvoiceNo(), userId);
				// auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog,
				// null);

				if ((Hdrbean.getBlRelated() == "Y") && (Hdrbean.getBl() != null)) {
					if (Hdrbean.getBl().length() > 0) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADD_BL_DRAFT, new Object[] { sInvoiceNo, Hdrbean.getBl() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
				
				if ((Hdrbean.getDfRelated() == "Y") && ( 
						!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(Hdrbean.getDfbl())) || 
						!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(Hdrbean.getDflo())))
						 ) {
					if (Hdrbean.getDfbl().length() > 0 || Hdrbean.getDflo().length()>0) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADD_BL_DRAFT_DF, new Object[] { sInvoiceNo, Hdrbean.getDfbl(),Hdrbean.getDflo() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
				

				isSuccess = saveGeneralInvoiceCreditHeaderProcedureCall(Hdrbean);

				isSuccess = saveGeneralInvoiceDetailsDraft(sInvoiceNo, objGeneralInvoiceBean.getGIDtl(), Hdrbean, userId);
			}
				generalInvoiceResultBean.setSuccess(isSuccess);

			} else {
				generalInvoiceResultBean.setMessage(accounthead);
				generalInvoiceResultBean.setSuccess(false);
			}
		} catch (DuplicateKeyException e) {
			e.printStackTrace();
			if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("gi_invno_ukey")) {
				generalInvoiceResultBean.setMessage("Duplicate values occured.");
			}
		}
		generalInvoiceResultBean.setCode(sInvoiceNo);
		return generalInvoiceResultBean;
		
	}

	
	
	

	@Override
	public GeneralInvoiceResultBean saveAutoGIFinal(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode) {
		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		GeneralInvoiceBean Hdrbean  = objGeneralInvoiceBean.getBean();
		String sLocation = getLocationForGeneralInvoice(Hdrbean.getCompanyCode());
		String sInvoiceNo = generateGeneralInvoiceNoFinal(sLocation,Hdrbean.getInvoiceDate());
		System.out.println("Inv Date "+  Hdrbean.getInvoiceDate() + " Inv No "+ sInvoiceNo);
		Hdrbean.setInvoiceNo(sInvoiceNo);

		String Customer = Hdrbean.getCustomerName();
		String InvoiceDate = Hdrbean.getInvoiceDate();

		if ("True".equalsIgnoreCase(Hdrbean.getBlRelated())) {
			Hdrbean.setBlRelated("Y");
		} else {
			Hdrbean.setBlRelated("N");
		}
		if ("True".equalsIgnoreCase(Hdrbean.getDfRelated())) {
			Hdrbean.setDfRelated("Y");
		} else {
			Hdrbean.setDfRelated("N");
		}
		try {
			String accounthead = "";
			/*
			 * if(objGeneralInvoiceBean.getCompanyCode().equals("C0001")){ for
			 * (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean :
			 * objGeneralInvoiceBean.getGIDtl()) { int serviceType =
			 * jdbcTemplate
			 * .queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE,new
			 * Object[]{
			 * objGeneralInvoiceDetailBean.getAccountHead()},Integer.class);
			 * if(serviceType==0){ accounthead=
			 * " VAT account not mapped for account "
			 * +objGeneralInvoiceDetailBean.getAccountHead(); } } }
			 */
			if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
				for (GeneralInvoiceDetailBean bean : objGeneralInvoiceBean.getGIDtl()) {

					if (Hdrbean.getBlRelated().equalsIgnoreCase("Y")) {
						TCamt += bean.getBcAmount() * Double.parseDouble(Hdrbean.getExchangeRate());
					} else {
						TCamt += bean.getTcAmount();
					}

					System.out.println("Tc amt " + bean.getTcAmount());
					BCamt += bean.getBcAmount();
					System.out.println("Bc amt " + bean.getBcAmount());

					if (Hdrbean.getCompanyCode().equals("C0001")) {
						TCamt += checkDoubleData(bean.getVatTcAmount());
						BCamt += checkDoubleData(bean.getVatBcAmount());
					}
				}
				Hdrbean.setTotalBCamount(BCamt);
				Hdrbean.setTotalTCamount(TCamt);
			if(BCamt>0){	
				jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
						new Object[] { sInvoiceNo, Hdrbean.getInvoiceDate(), Hdrbean.getBlRelated(),Hdrbean.getDfRelated(),
								Hdrbean.getCustomerName(), Hdrbean.getQuotationNumber(), Hdrbean.getSubject(),
								Hdrbean.getCurrencyCode(), Double.parseDouble(Hdrbean.getExchangeRate()), Hdrbean.getVoyage(),
								Hdrbean.getServiceName(), Hdrbean.getUnit20(), Hdrbean.getUnit40(), BCamt, TCamt,
								Hdrbean.getMloName(), Hdrbean.getVesselName(), Hdrbean.getPol(), Hdrbean.getPod(),
								Hdrbean.getCompanyCode(), Hdrbean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
								AccountsConstants.TRADE_DEBTORS_SG, Hdrbean.getFpod(), mode,objGeneralInvoiceBean.getSubslot(),objGeneralInvoiceBean.getWorkOrder() });
				// UserLog userLog =
				// userlogDao.userLogForInsert(objGeneralInvoiceBean,
				// objGeneralInvoiceBean.getInvoiceNo(), userId);
				// auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog,
				// null);

				if ((Hdrbean.getBlRelated() == "Y") && (Hdrbean.getBl() != null)) {
					if (Hdrbean.getBl().length() > 0) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBL, new Object[] { sInvoiceNo, Hdrbean.getBl() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}

				isSuccess = saveGeneralInvoiceCreditHeaderProcedureCall(Hdrbean);

				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean.getGIDtl(), Hdrbean, userId);
			}
				generalInvoiceResultBean.setSuccess(isSuccess);

			} else {
				generalInvoiceResultBean.setMessage(accounthead);
				generalInvoiceResultBean.setSuccess(false);
			}
		} catch (DuplicateKeyException e) {
			e.printStackTrace();
			if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("gi_invno_ukey")) {
				generalInvoiceResultBean.setMessage("Duplicate values occured.");
			}
		}
		generalInvoiceResultBean.setCode(sInvoiceNo);
		return generalInvoiceResultBean;
		
	}
	

	@Override
	public GeneralInvoiceBean getDFBlList(String voyageCode,String customer ,String subslot) {
		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
		List<SelectivityBean> lDFBlList = new ArrayList<>();
		List<SelectivityBean> lDFLOList = new ArrayList<>();
		try {
			lDFBlList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETDFBlList(voyageCode,customer,subslot),
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			objGeneralInvoiceBean.setlDFBlList(lDFBlList);
			
			lDFLOList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GETDFLoList(voyageCode,customer,subslot),
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			objGeneralInvoiceBean.setlDFLOList(lDFLOList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return objGeneralInvoiceBean;
	}
	
	@Override
	public GeneralInvoiceBean getDFBlListByInvoiceNo(String invoiceNo) {
		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
		List<SelectivityBean> lDFBlList = new ArrayList<>();
		List<SelectivityBean> lDFLOList = new ArrayList<>();
		try {
			lDFBlList = jdbcTemplate.query(GeneralInvoiceQueryUtil.getDFBlListByInvoiceNo(invoiceNo),
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			objGeneralInvoiceBean.setlDFBlList(lDFBlList);
			
			lDFLOList = jdbcTemplate.query(GeneralInvoiceQueryUtil.getDFLOListByInvoiceNo(invoiceNo),
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			objGeneralInvoiceBean.setlDFLOList(lDFLOList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return objGeneralInvoiceBean;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public GeneralInvoiceBean getSelectedDFBlListByInvoiceNo(String invoiceNo) {
		GeneralInvoiceBean  objGeneralInvoiceBean = new GeneralInvoiceBean();
		try {
			int Count = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.sGetBLLOCount,new Object[] { invoiceNo}, Integer.class);
			if(Count>0) {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { invoiceNo };
			Map row = jdbcTemplate.queryForMap(GeneralInvoiceQueryUtil.sGetBLList, params, types);
			 
			String bl_noList = (String) row.get("bl_no");
			if (StringUtils.isNotBlank(bl_noList)) {
				String arrass[] = bl_noList.split(",");
				List alresult = new ArrayList();
				for (int i = 0; i < arrass.length; i++) {
					alresult.add(arrass[i]);
				}
				objGeneralInvoiceBean.setMulBl(alresult);
			}
			 
			Map row1 = jdbcTemplate.queryForMap(GeneralInvoiceQueryUtil.sGetLOList, params, types);
			 
			String lo_noList = (String) row1.get("loadingno");
			if (StringUtils.isNotBlank(lo_noList)) {
				String arrass1[] = lo_noList.split(",");
				List alresult1 = new ArrayList();
				for (int i = 0; i < arrass1.length; i++) {
					alresult1.add(arrass1[i]);
				}
				objGeneralInvoiceBean.setMulLo(alresult1);
			}
			}

		} catch ( Exception e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return objGeneralInvoiceBean;
	}
	
	 
	@Override
	public GeneralInvoiceResultBean allocateDfBL(GeneralInvoiceBean objGeneralInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
	 
		try {
			jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL_DF, new Object[] { objGeneralInvoiceBean.getInvoiceNo() });
 
			 jdbcTemplate.update( GeneralInvoiceQueryUtil.UPDATE_GENERAL_INVOICE_HDR_DF, new Object[] {  userId, objGeneralInvoiceBean.getInvoiceNo() });
			
			if (objGeneralInvoiceBean.getDfbl().length() > 0 || objGeneralInvoiceBean.getDflo().length()>0 ) {
				try {
					jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBLDF, new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getDfbl() ,objGeneralInvoiceBean.getDflo() });
				} catch (DataAccessException sqle) {
					throw sqle;

				}
			}
		
			
		} catch ( Exception e) {
		 e.printStackTrace();
		}
		return generalInvoiceResultBean;
		
	}
	@Override
	public boolean checkMalaysianService(String serviceCode,String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			int serviceType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.MALAYSIAN_SERVICE_TYPE_CHECK, new Object[] { serviceCode },Integer.class);
			if (serviceType > 0) {
				isSuccess = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	@Override
	public boolean checkCCGService(String invoiceCode) {
		boolean isSuccess = false;
		try {
			int ccgType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CCG_SERVICE_TYPE_CHECK, new Object[] { invoiceCode },Integer.class);
			if (ccgType > 0) {
				isSuccess = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}
	
	
	@Override
	public boolean sigiService(String invoiceCode) {
		boolean isSuccess = false;
		
		//PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();

		try {
			int sigiinv = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GETSIGI_INVOICE, new Object[] { invoiceCode },Integer.class);
			
			if (sigiinv>0){ 
				isSuccess = true;
			}else{
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	@Override
	public InvoiceIssuerProfile getGeneralInvoiceIssuerProfile(String invoiceNo, boolean draft) {
		try {
			InvoiceIssuerProfile profile = jdbcTemplate.queryForObject(draft ? GeneralInvoiceQueryUtil.GET_DRAFT_GENERAL_INVOICE_ISSUER_PROFILE
					: GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_ISSUER_PROFILE, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<InvoiceIssuerProfile>(InvoiceIssuerProfile.class));
			profile.setBankDetails(jdbcTemplate.query(InvoiceQueryUtil.GET_INVOICE_ISSUER_BANK_DETAILS,
					new Object[] { profile.getProfileCode() },
					new BeanPropertyRowMapper<InvoiceIssuerBankDetail>(InvoiceIssuerBankDetail.class)));
			return profile;
		} catch (DataAccessException e) {
			// No profile only means the default Marsa Ocean logo is printed.
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public boolean checkCCGServiceDraft(String invoiceCode) {
		boolean isSuccess = false;
		try {
			int ccgType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CCG_SERVICE_TYPE_CHECK_DRAFT, new Object[] { invoiceCode },Integer.class);
			if (ccgType > 0) {
				isSuccess = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	@Override
	public boolean checkHAPGroupInvoice(String invoiceCode) {
		boolean isSuccess = false;
		try {
			int count = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.check_GI_GROUP_IN_HAP, new Object[] { invoiceCode }, Integer.class);
			if (count > 0) {
				isSuccess = true;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@Override
	public String getMaerskGroupInvoiceNo(String debitNoteNo) {

		StringBuilder invoiceNumbers  = new StringBuilder();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.getMaerskGroupInvoiceNo,
					new Object[] { debitNoteNo });
			for (Map row : rows) {
				String invoiceNumber = (String) row.get("single_inv_no");
				if (invoiceNumbers.length() > 0) {
					invoiceNumbers.append(",");
				}
				invoiceNumbers.append("'").append(invoiceNumber).append("'");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return invoiceNumbers.toString();
	}
	
	@Override
	public String getWorkOrderNo(String blNo) {
		String workOrderNo = "";
		int count = 0;
		try {
			
			 count = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CHECK_COUNT_WO, new Object[] { blNo }, Integer.class);

			 if (count > 0) {
			workOrderNo = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_WO, new Object[] { blNo }, String.class);
			 }
			 
			 
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}

		return workOrderNo;
	}

	@Override
	public List<GeneralInvoiceBean> getGeneralInvoiceDraftList() {
		// TODO Auto-generated method stub
		List<GeneralInvoiceBean> listRow = new ArrayList<>();
		try {
			listRow = jdbcTemplate.query(GeneralInvoiceQueryUtil.getDraftList, new BeanPropertyRowMapper<>(
					GeneralInvoiceBean.class));
			for (GeneralInvoiceBean objGeneralInvoiceBean : listRow) {
				if (objGeneralInvoiceBean.getFilecount() > 0) {
					List<GeneralInvoiceBean> fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileListPurchaseInvoiceList,
							new Object[] { objGeneralInvoiceBean.getDraftno() }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
					objGeneralInvoiceBean.setFileList(fileList);
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return listRow;
	}

	@Override
	public List<GeneralInvoiceBean> getdraftfilterlist(String type) {
		// TODO Auto-generated method stub
		List<GeneralInvoiceBean> listRow = new ArrayList<>();
		try {
			listRow = jdbcTemplate.query(GeneralInvoiceQueryUtil.getDraftFilterList,new Object[] {type}, new BeanPropertyRowMapper<>(
					GeneralInvoiceBean.class));
			for (GeneralInvoiceBean objGeneralInvoiceBean : listRow) {
				if (objGeneralInvoiceBean.getFilecount() > 0) {
					List<GeneralInvoiceBean> fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileListPurchaseInvoiceList,
							new Object[] { objGeneralInvoiceBean.getDraftno() }, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
					objGeneralInvoiceBean.setFileList(fileList);
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return listRow;
	}

	@Override
	public GeneralInvoiceBean getdraftView(String draftno) {
		GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
		List<GeneralInvoiceDetailBean> lGIDetList = new ArrayList<>();
		List<GeneralInvoiceBean> fileList = new ArrayList<>();
		try {
			
			objGeneralInvoiceBean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_Draft_HDr_View, new Object[] { draftno }, new BeanPropertyRowMapper<>(
					GeneralInvoiceBean.class));

			lGIDetList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_Draft_DTl_View, new Object[] { draftno },
					new BeanPropertyRowMapper<>(GeneralInvoiceDetailBean.class));

//			if ("Y".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated())) {
//				slotMsgContainerList = slotmessagedtlList(objGeneralInvoiceBean);
//				objGeneralInvoiceBean.setSlotMsgContainerList(slotMsgContainerList);
//			} else if ("N".equalsIgnoreCase(objGeneralInvoiceBean.getBlRelated()) && objGeneralInvoiceBean.getSubject().contains("Stack Usage")) {
//				stackUsageList = jdbcTemplate.query(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW, new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
//						new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
//
//				objGeneralInvoiceBean.setStackUsageContList(stackUsageList);
//
//			}
			
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileListPurchaseInvoiceList, new Object[] { draftno },new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
			objGeneralInvoiceBean.setFileList(fileList);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_Draft_DTL_TOTAL, new Object[] { draftno });
			for (Map row : rows) {
				objGeneralInvoiceBean.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());
			}

			objGeneralInvoiceBean.setGIDtl(lGIDetList);

			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getCurrencyName()));
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getCompanyCurrency()));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objGeneralInvoiceBean;
	}

	@Override
	public GeneralInvoiceResultBean saveDraft(GeneralInvoiceBean objBean) {
		boolean isSuccess = false;
		double TCamt = 0.0, BCamt = 0.0;
	
		GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();
		 UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 String userId = userDetails.getUserId();
		
		String sLocation = getLocationForGeneralInvoice(objBean.getCompanyCode());
		String sInvoiceNo = generateGeneralInvoiceNo(sLocation,objBean.getInvoiceDate());
		System.out.println("Inv Date "+  objBean.getInvoiceDate() + " Inv No "+ sInvoiceNo);
		objBean.setInvoiceNo(sInvoiceNo);

		String Customer = objBean.getCustomerCode();
		String InvoiceDate = objBean.getInvoiceDate();
		
		if ("Y".equalsIgnoreCase(objBean.getBlRelated())) {
			objBean.setBlRelated("Y");
		} else {
			objBean.setBlRelated("N");
		}
		if ("Y".equalsIgnoreCase(objBean.getDfRelated())) {
			objBean.setDfRelated("Y");
		} else {
			objBean.setDfRelated("N");
		}
		try {
			String accounthead = "";
			if(objBean.getMloCode().matches("PHMM0002|PHYU0005") ){
				objBean.setCurrencyName("AED");
				objBean.setExchangeRate(3.6725+"");
			}
			if(objBean.getMloCode().matches("PCOS0021") ){
				objBean.setCurrencyName("AED");
				objBean.setExchangeRate(3.6725+"");
			}
			if(objBean.getCompanyCode().equalsIgnoreCase("C0029") && objBean.getCustomerCode().equalsIgnoreCase("C01022") && 
					objBean.getMloCode().equalsIgnoreCase("PGLO0032")) {
				objBean.setMloName("VGLO0005");
			}
			
			if(objBean.getCompanyCode().equalsIgnoreCase("C0029") && objBean.getCustomerCode().equalsIgnoreCase("C01022") && 
					objBean.getMloCode().equalsIgnoreCase("PGLO0025")) {
				objBean.setMloName("VGLO0004");
			}
			
			if(objBean.getCompanyCode().equalsIgnoreCase("C0029") && objBean.getCustomerCode().equalsIgnoreCase("C01022") && 
					objBean.getMloCode().equalsIgnoreCase("PGFS0002")) {
				objBean.setMloName("VGFS0002");
			}
			
			// ADDED BY SUNDAR FOR COASTAL COMMISSION POSTING
			
			if (objBean.getSubject().contains("COASTAL COMMISSION REBATE RECEIVABLE") && objBean.getDraftType().equalsIgnoreCase("CC")) {
				
				GeneralInvoiceResultBean generalInvoiceResultBeanNew = new GeneralInvoiceResultBean();

				generalInvoiceResultBeanNew = saveGIDraftCC(objBean, sInvoiceNo, TCamt, BCamt,InvoiceDate);

				generalInvoiceResultBean.setSuccess(generalInvoiceResultBeanNew.isSuccess());
				
			} else {
				
			if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
				for (GeneralInvoiceDetailBean bean : objBean.getGIDtl()) {
					if(objBean.getMloCode().matches("PHMM0002|PHYU0005") ){
						bean.setTcAmount( bean.getBcAmount() * 3.6725);	
					}
					if(objBean.getMloCode().matches("PCOS0021") ){
						bean.setTcAmount( bean.getBcAmount() * 3.6725);	
						bean.setTcAmount(CommonUtil.roundOffValue(bean.getTcAmount(), 2).doubleValue());
					}
					if (objBean.getBlRelated().equalsIgnoreCase("Y")) {
						TCamt += bean.getBcAmount() * Double.parseDouble(objBean.getExchangeRate());
					} else {
						TCamt += bean.getTcAmount();
					}
					
					System.out.println("Tc amt " + bean.getTcAmount());
					BCamt += bean.getBcAmount();
					System.out.println("Bc amt " + bean.getBcAmount());

					if (objBean.getCompanyCode().equals("C0001")) {
						TCamt += checkDoubleData(bean.getVatTcAmount());
						BCamt += checkDoubleData(bean.getVatBcAmount());
					}
				}
				objBean.setTotalBCamount(BCamt);
				objBean.setTotalTCamount(TCamt);
			if(BCamt>0 && TCamt>0 && Double.parseDouble(objBean.getExchangeRate()) !=0){	
				if(objBean.getCompanyCode().equalsIgnoreCase("C0029") && objBean.getCustomerCode().equalsIgnoreCase("C01022") 
						&& (objBean.getMloCode().equalsIgnoreCase("VGLO0004")  || objBean.getMloCode().equalsIgnoreCase("VGLO0005")  || objBean.getMloCode().equalsIgnoreCase("VGFS0002") )   ) {
				//if(BCamt>0){	
				jdbcTemplate.update(
						GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
						new Object[] { objBean.getInvoiceNo(), objBean.getInvoiceDate(), objBean.getBlRelated(),objBean.getDfRelated(),
								objBean.getCustomerCode(), objBean.getQuotationNumber(), objBean.getSubject(),
								objBean.getCurrencyName(), Double.parseDouble(objBean.getExchangeRate()), objBean.getVoyage(),
								objBean.getServiceName(), objBean.getUnit20(), objBean.getUnit40(), BCamt, TCamt,
								objBean.getMloCode(), objBean.getVesselName(), objBean.getPol(), objBean.getPod(),
								objBean.getCompanyCode(), objBean.getBl(), userId, AccountsConstants.TRADE_CREDITORS_AH,
								AccountsConstants.TRADE_CREDITORS_SG, objBean.getFpod(), "M",objBean.getSubslot(),objBean.getWorkOrder() });
				
				}
				else {
					jdbcTemplate.update(
							GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
							new Object[] { objBean.getInvoiceNo(), objBean.getInvoiceDate(), objBean.getBlRelated(),objBean.getDfRelated(),
									objBean.getCustomerCode(), objBean.getQuotationNumber(), objBean.getSubject(),
									objBean.getCurrencyName(), Double.parseDouble(objBean.getExchangeRate()), objBean.getVoyage(),
									objBean.getServiceName(), objBean.getUnit20(), objBean.getUnit40(), BCamt, TCamt,
									objBean.getMloCode(), objBean.getVesselName(), objBean.getPol(), objBean.getPod(),
									objBean.getCompanyCode(), objBean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
									AccountsConstants.TRADE_DEBTORS_SG, objBean.getFpod(),"M",objBean.getSubslot(),objBean.getWorkOrder() });
				}
				if ((objBean.getBlRelated() == "Y") && (objBean.getBl() != null)) {
					if (objBean.getBl().length() > 0) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBL, new Object[] { objBean.getInvoiceNo(), objBean.getBl() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
				
				if ((objBean.getDfRelated() == "Y") && (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objBean.getDfbl())) || 
						!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objBean.getDflo())))) {
					if (objBean.getDfbl().length() > 0 || objBean.getDflo().length()>0 ) {
						try {
							jdbcTemplate.update(GeneralInvoiceQueryUtil.ADDBLDF, new Object[] { objBean.getInvoiceNo(), objBean.getDfbl(),objBean.getDflo(),objBean.getQuotationNumber() });
						} catch (DataAccessException sqle) {
							throw sqle;

						}
					}
				}
                 
				

				isSuccess = saveGeneralInvoiceCreditHeaderProcedureCallDraft(objBean);

				isSuccess = saveGeneralInvoiceDetailsApprDraft(sInvoiceNo, objBean.getGIDtl(), objBean, userId);
				
				jdbcTemplate.update(GeneralInvoiceQueryUtil.updateinvoiceNo,sInvoiceNo,InvoiceDate,objBean.getDraftno());
				
				if (objBean.getInvoiceNo() != null && !objBean.getInvoiceNo().isEmpty()) {
					int j = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getDraftFileCount, new Object[] { objBean.getDraftno() }, Integer.class);
					if (j > 0) {
						FileCopyThread(objBean.getDraftno(), sInvoiceNo);
						jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteQuotationFiles, objBean.getDraftno());
					}
				}

				generalInvoiceResultBean.setCode(sInvoiceNo);
				generalInvoiceResultBean.setInvAmount(BCamt);
				
				if(objBean.getDraftType().equalsIgnoreCase("SWAP")){
				saveSwap(sInvoiceNo,objBean,BCamt);
				}
				
				if (objBean.getDraftType().equalsIgnoreCase("DF")) {
					if((jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.count_DFExcess,new Object[] {objBean.getDraftno()},Integer.class))>0) {
					jdbcTemplate.update(GeneralInvoiceQueryUtil.updateinvoiceNoInDFExcess,sInvoiceNo,BCamt,InvoiceDate,objBean.getDraftno());
					} else {
						jdbcTemplate.update(GeneralInvoiceQueryUtil.updateinvoiceNoInDF,sInvoiceNo,BCamt,InvoiceDate,objBean.getDraftno());
					}
				}
							
				
			}
				generalInvoiceResultBean.setSuccess(isSuccess);
				 if (BCamt==0 && TCamt==0) {
					generalInvoiceResultBean.setMessage("BC & TC amount should not be zero!");					
				} else if (BCamt==0) {
					generalInvoiceResultBean.setMessage("BC amount should not be zero!");					
				} else if (TCamt==0) {
					generalInvoiceResultBean.setMessage("TC amount should not be zero!");					
				} 
				else if (Double.parseDouble(objBean.getExchangeRate())==0) {
					generalInvoiceResultBean.setMessage("Exchange rate should not be zero!");					
				} 
			} else {
				generalInvoiceResultBean.setMessage(accounthead);
				generalInvoiceResultBean.setSuccess(false);
			}}
		} catch (Exception e) {
			e.printStackTrace();
			jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL, new Object[] { sInvoiceNo });
			jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_BL_DF, new Object[] { sInvoiceNo });
		    jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo });
		    jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GENERAL_INVOICE_HDR, new Object[] { sInvoiceNo });
		    jdbcTemplate.update(GeneralInvoiceQueryUtil.DELETE_GI_GENERAL_LEDGER_ENTRY, new Object[] { sInvoiceNo });
		    if (e.getCause() != null) {
				String exce = e.getCause().toString();
				generalInvoiceResultBean.setMessage(exce.replace( "org.postgresql.util.PSQLException: ERROR:", " "));
				generalInvoiceResultBean.setSuccess(false);
			}
			if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("gi_invno_ukey")) {
				generalInvoiceResultBean.setMessage("Duplicate values occured.");
			}
		} 
		return generalInvoiceResultBean;
	}

	private void saveSwap(String sInvoiceNo, GeneralInvoiceBean objBean, double bCamt) {
		// TODO Auto-generated method stub
		JournalVoucherDTO jvBean = new JournalVoucherDTO();
		try {
			
			//For Auto Reversal of JV
			List<Map<String,Object>> rows = jdbcTemplate.queryForList(SwapMasterQueryUtil.getJVNO,objBean.getQuotationNumber());
			
			for(Map row:rows) {
			jvBean.setJvNumber(row.get("excess_jv").toString());
			}
			jvBean.setDataOfIssue(objBean.getInvoiceDate());
			jvBean.setNarration(objBean.getSubject());
						
			jvDao.reverseJV(jvBean);
			
			String updateQuery  = "update swap_excess_amt set gen_invoice_no = '"+sInvoiceNo+"',gen_inv_amt = "+bCamt+",status = 'Approved', reverse_jv = (select journal_no from journalvoucher_hdr where journal_narration ilike '%"+jvBean.getJvNumber()+"%') where sea_id = '"+objBean.getQuotationNumber()+"'";
			
			jdbcTemplate.update(updateQuery);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	private boolean saveGeneralInvoiceCreditHeaderProcedureCallDraft(GeneralInvoiceBean objGeneralInvoiceBean) {
		boolean isSuccess = false;
		try {
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerCode().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PGLO0032")) {
				objGeneralInvoiceBean.setMloName("VGLO0005");
			}
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerCode().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PGLO0025")) {
				objGeneralInvoiceBean.setMloName("VGLO0004");
			}
			
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerCode().equalsIgnoreCase("C01022") && 
					objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PGFS0002")) {
				objGeneralInvoiceBean.setMloName("VGFS0002");
			}
			
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			if(objGeneralInvoiceBean.getCompanyCode().equalsIgnoreCase("C0029") && objGeneralInvoiceBean.getCustomerCode().equalsIgnoreCase("C01022") && 
					(objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("VGLO0005")  
					|| objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("VGLO0004") || objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("VGFS0002")  )  ) {
			
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG); // TradeCreditors
			}
			else {
				objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
				objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG); // TradeDebtors
			}
			objGeneralLedgerProcedureBean.setTransactionNo(objGeneralInvoiceBean.getInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyName());
			objGeneralLedgerProcedureBean.setExchangeRate(Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()));
			objGeneralLedgerProcedureBean.setBcAmount(objGeneralInvoiceBean.getTotalBCamount());
			objGeneralLedgerProcedureBean.setTcAmount(objGeneralInvoiceBean.getTotalTCamount());
			objGeneralLedgerProcedureBean.setLedgerDate(objGeneralInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objGeneralInvoiceBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objGeneralInvoiceBean.getMloCode());
			objGeneralLedgerProcedureBean.setNarration(objGeneralInvoiceBean.getSubject());

			jdbcTemplate.queryForList(
					GeneralInvoiceQueryUtil.INSERT_GL,
					new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
							objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(),
							objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
							CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
							objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null, null, null,
							objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getServiceName() });

			// isSuccess =
			// GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCall(objGeneralLedgerProcedureBean,
			// conn);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {

		}

		return isSuccess;
	}
	
	@Transactional
	private synchronized String reverseJVVoucher(CoastalCommissionBean objCoastalCommissionBean, int slNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String journalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { objCoastalCommissionBean.getJournalNo() },
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			List<JournalVoucherBean> lDtlList = new ArrayList<>();
			lDtlList = jdbcTemplate.query(CoastalCommissionQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { objCoastalCommissionBean.getJournalNo(),
					objCoastalCommissionBean.getVoyageCodeDtl(), objCoastalCommissionBean.getPortCodeDtl(), objCoastalCommissionBean.getPortSeqDtl() },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			journalNumber = generateJournalNumber_New(objCoastalCommissionBean.getCompanyCode(), objCoastalCommissionBean.getInvoiceDate());
			String sRefNo = getRefernceNo(objCoastalCommissionBean.getCompanyCode(), journalNumber);
			objJournalVoucher.setRefNo(sRefNo);
			jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
					new Object[] { journalNumber, objCoastalCommissionBean.getInvoiceDate(),
							"COASTAL COMMISSION REBATE RECEIVABLE" + "_REVERSE FOR " + objCoastalCommissionBean.getJournalNo(), userId, objCoastalCommissionBean.getCompanyCode(),
							sRefNo,null});
			int iJvDtlCount = 1;
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
								-objJournalVoucherBean.getTcDebitAmount(), -objJournalVoucherBean.getTcCreditAmount(),
								"COASTAL COMMISSION REBATE RECEIVABLE" + "_REVERSE FOR " + objCoastalCommissionBean.getJournalNo(), objJournalVoucherBean.getDepartmentCode(),
								objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
								objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(), -objJournalVoucherBean.getBcCreditAmount(),
								iJvDtlCount, objJournalVoucherBean.getSubAccountCode(), objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
								objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(),
								objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
								objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(),
								objJournalVoucherBean.getPortSequence(), objJournalVoucher.getRefNo(), objJournalVoucherBean.getAssetCode(), objJournalVoucherBean.getJvType(), -objJournalVoucherBean.getLocalDebitAmount(), -objJournalVoucherBean.getLocalCreditAmount() });

				iJvDtlCount++;
			}
			jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JVNO_JV_HDR, new Object[] { journalNumber, objCoastalCommissionBean.getJournalNo() });
		} catch (Exception e) {
			e.printStackTrace();
		}
		return journalNumber;
	}
	
	public String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {
		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				if (sLocnName.equalsIgnoreCase("SI")) {
					sJVYearWithLike = "GSIJV" + recDate + "%";
					sJVLocn = "GSIJV";
					sJVYear = "GSIJV" + recDate;
					sJVstartingNo = "GSIJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				} else if (sLocnName.equalsIgnoreCase("MA")) {
					sJVYearWithLike = "GMAJV" + recDate + "%";
					sJVLocn = "GMAJV";
					sJVYear = "GMAJV" + recDate;
					sJVstartingNo = "GMAJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA,
							new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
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
		List<String> lOwnersCompany = new ArrayList<>();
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
	
	private void FileCopyThread(String draftno, String sInvoice) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftno;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());

					com.google.common.io.Files.copy(original, destination);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			File directory = new File(originalPath);
			String[] flist = directory.list();
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}
			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	
	@Transactional
	private synchronized GeneralInvoiceResultBean saveGIDraftCC(GeneralInvoiceBean objBean, String sInvoiceNo, double TCamt, double BCamt, String invoiceDate) {
		String sInvoice = "", draftNo = "";String newJournalNo="";
		int j = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		 Map<String,String> JournalNolist = new HashMap<String, String>(); 
		GeneralInvoiceResultBean generalInvoiceResultBeanNew = new GeneralInvoiceResultBean();
		try {
			for (GeneralInvoiceDetailBean bean : objBean.getGIDtl()) {
				if (objBean.getMloCode().matches("PHMM0002|PHYU0005")) {
					bean.setTcAmount(bean.getBcAmount() * 3.6725);
				}
				if (objBean.getMloCode().matches("PCOS0021")) {
					bean.setTcAmount(bean.getBcAmount() * 3.6725);
				}
				if (objBean.getBlRelated().equalsIgnoreCase("Y")) {
					TCamt += bean.getBcAmount() * Double.parseDouble(objBean.getExchangeRate());
				} else {
					TCamt += bean.getTcAmount();
				}

				System.out.println("Tc amt " + bean.getTcAmount());
				BCamt += bean.getBcAmount();
				System.out.println("Bc amt " + bean.getBcAmount());

				if (objBean.getCompanyCode().equals("C0001")) {
					TCamt += checkDoubleData(bean.getVatTcAmount());
					BCamt += checkDoubleData(bean.getVatBcAmount());
				}
			}
			objBean.setTotalBCamount(BCamt);
			objBean.setTotalTCamount(TCamt);

			jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
					new Object[] { objBean.getInvoiceNo(), objBean.getInvoiceDate(), objBean.getBlRelated(), objBean.getDfRelated(), objBean.getCustomerCode(),
							objBean.getQuotationNumber(), objBean.getSubject(), objBean.getCurrencyName(), Double.parseDouble(objBean.getExchangeRate()), objBean.getVoyage(),
							objBean.getServiceName(), objBean.getUnit20(), objBean.getUnit40(), BCamt, TCamt, objBean.getMloCode(), objBean.getVesselName(), objBean.getPol(),
							objBean.getPod(), objBean.getCompanyCode(), objBean.getBl(), userId, AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,
							objBean.getFpod(), "", objBean.getSubslot(), objBean.getWorkOrder() });

			isSuccess = saveGeneralInvoiceCreditHeaderProcedureCallDraft(objBean);

			if (objBean.getInvoiceNo() != null && !objBean.getInvoiceNo().isEmpty()) {
				sInvoice = objBean.getInvoiceNo();
				draftNo = objBean.getDraftno();
				j = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getDraftFileCount, new Object[] { draftNo }, Integer.class);
				if (j > 0) {
					FileCopyThread(draftNo, sInvoice);
					jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteQuotationFiles, draftNo);
				}
			}

			List<GeneralInvoiceDetailBean> alDetailList = objBean.getGIDtl();

			String voyageCode = "", sDynamicQuery = null;

			for (GeneralInvoiceDetailBean objGeneralInvoiceDetailBean : alDetailList) {
				voyageCode = objGeneralInvoiceDetailBean.getVoyageCode();
				break;
			}

			voyageCode = "'" + voyageCode + "%'";

			String ccInvoiceNo = jdbcTemplate.queryForObject("select distinct cc_invoice_no from coastal_commission_dtl where voyage_code like " + voyageCode + "", String.class);

			sDynamicQuery = " select voyage_code as voyageCodeDtl, port_code as portCodeDtl, port_sequence as portSeqDtl, pod_code as podCodeDtl, "
					+ " pod_sequence as podSeqDtl, journal_no as journalNo, coalesce(sum(actual_amount),0) as actualAmount from coastal_commission_dtl "
					+ " where cc_invoice_no in (select distinct cc_invoice_no from coastal_commission_dtl where voyage_code like " + voyageCode + ") "
					+ " group by voyage_code, port_code, port_sequence, pod_code, pod_sequence, journal_no order by voyage_code, port_sequence, pod_sequence, journal_no asc ";

			List<CoastalCommissionBean> alDetailListCC = jdbcTemplate.query(sDynamicQuery + "", new BeanPropertyRowMapper<>(CoastalCommissionBean.class));
			int slNo = 1;
			for (CoastalCommissionBean objCoastalCommissionBeanNew : alDetailListCC) {
				String sectorName = jdbcTemplate.queryForObject(CoastalCommissionQueryUtil.GET_SECTOR_DETAILS, new Object[] { objCoastalCommissionBeanNew.getVoyageCodeDtl() },
						String.class);
				objCoastalCommissionBeanNew.setInvoiceNo(ccInvoiceNo);
				int giDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL,
						new Object[] { sInvoiceNo, slNo, "40040003", "COASTAL COMMISSION REBATE RECEIVABLE", objCoastalCommissionBeanNew.getActualAmount(),
								objCoastalCommissionBeanNew.getActualAmount(), "", objCoastalCommissionBeanNew.getVoyageCodeDtl().split("-")[0], sectorName,
								objCoastalCommissionBeanNew.getVoyageCodeDtl(), "", objCoastalCommissionBeanNew.getPortCodeDtl(), objCoastalCommissionBeanNew.getPortSeqDtl(), "",
								"", "", "", "", "", "", objBean.getCompanyCode(), "", "", "", 0, 1.00, 0, 0, 0, objCoastalCommissionBeanNew.getActualAmount() * 3.6725 });
				objCoastalCommissionBeanNew.setCompanyCode(objBean.getCompanyCode());
				objCoastalCommissionBeanNew.setInvoiceDate(objBean.getInvoiceDate());
				if (giDtl > 0) {
					if (!JournalNolist.containsKey(objCoastalCommissionBeanNew.getJournalNo())) {
						newJournalNo = reverseJVVoucher(objCoastalCommissionBeanNew, slNo);
						JournalNolist.put(objCoastalCommissionBeanNew.getJournalNo(), newJournalNo);
					}
					if (JournalNolist.containsKey(objCoastalCommissionBeanNew.getJournalNo())) {
						jdbcTemplate.update(CoastalCommissionQueryUtil.UPDATE_REVERSED_JV_NO_NEW,
								new Object[] { JournalNolist.get(objCoastalCommissionBeanNew.getJournalNo()), objCoastalCommissionBeanNew.getInvoiceNo().trim(),
										objCoastalCommissionBeanNew.getJournalNo().trim(),
										objCoastalCommissionBeanNew.getActualAmount() });
					}
					
				}
				slNo++;
			}

			jdbcTemplate.update(GeneralInvoiceQueryUtil.updateinvoiceNo, sInvoiceNo, invoiceDate, objBean.getDraftno());
			jdbcTemplate.update(CoastalCommissionQueryUtil.UPDATE_GI_NO, sInvoiceNo, ccInvoiceNo);
			generalInvoiceResultBeanNew.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return generalInvoiceResultBeanNew;
	}


	@Override
	public GeneralInvoiceResultBean submitEInvoice(String invoiceNo) {
		GeneralInvoiceResultBean finalBean = new GeneralInvoiceResultBean();
		try {
			EInvoiceSubmissionBean bean = new EInvoiceSubmissionBean();
			EInvoiceSubmissionBean dtlbean = new EInvoiceSubmissionBean();
			bean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.getInvoiceHeaders,new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			dtlbean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.getInvoiceDetails,new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			finalBean=eInvoiceSubmission.eInvoiceGenerationCheck(bean,dtlbean); 
		} catch (NoSuchAlgorithmException e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}


	@Override
	public GeneralInvoiceResultBean cancelInvoice(String uuid) {
		GeneralInvoiceResultBean finalBean = new GeneralInvoiceResultBean();
		try {
			finalBean=eInvoiceSubmission.cancelInvoice(uuid); 
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}


	@Override
	public GeneralInvoiceResultBean submitinvoiceProd(String invoiceNo) {
		GeneralInvoiceResultBean finalBean = new GeneralInvoiceResultBean();
		try {
			EInvoiceSubmissionBean bean = new EInvoiceSubmissionBean();
			EInvoiceSubmissionBean dtlbean = new EInvoiceSubmissionBean();
			bean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.getInvoiceHeaders,new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			dtlbean = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.getInvoiceDetails,new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			finalBean=eInvoiceSubmissionProd.eInvoiceGenerationCheck(bean,dtlbean); 
		} catch (NoSuchAlgorithmException e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}
	
	
	@Override
	public GeneralInvoiceResultBean cancelInvoiceProd(String uuid) {
		GeneralInvoiceResultBean finalBean = new GeneralInvoiceResultBean();
		try {
			finalBean=eInvoiceSubmissionProd.cancelInvoice(uuid); 
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}
	
}

