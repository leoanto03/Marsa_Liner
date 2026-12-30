package com.feedertech.commercial.bunkerRate;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor.BunkerSurveyorBean;
import com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor.BunkerSurveyorQueryUtil;
import com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor.BunkerSurveyorResultBean;
import com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor.manageSurveyorBean;
import com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry.SurveyorReportEntryDetailBean;
import com.feedertech.commercial.bunkerRequest.BunkerRequestQueryUtil;
import com.feedertech.commercial.purchaseOrder.PurchaseOrderBean;
import com.feedertech.commercial.purchaseOrder.PurchaseOrderQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.JasperConstants;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@Repository
public class BunkerRateDAOImpl implements BunkerRateDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerRateDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	CommonUtilityDAO commonUtilityDAO;

	@Override
	public List<BunkerRateBean> getBunkerRateList() throws CustomException {

		List<BunkerRateBean> bunkerRateList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			bunkerRateList = jdbcTemplate.query(BunkerRateQueryUtil.GETBUNKERRATELIST,
					new BeanPropertyRowMapper<>(BunkerRateBean.class));
			for (BunkerRateBean row : bunkerRateList) {
				List<BunkerRateBean> subBunkerRateList = new ArrayList<>();
				subBunkerRateList = jdbcTemplate.query(BunkerRateQueryUtil.GETBUNKERRATELIST_SUB, new Object[] { row.getBunkerRequestNo() },
						new BeanPropertyRowMapper<>(BunkerRateBean.class));
				row.setSubListStatus(false);
				row.setSubList(subBunkerRateList);			
			}
			try {
				BunkerRateBean beanLog = new BunkerRateBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return bunkerRateList;
	}

	@Override
	public List<BunkerRateBean> getSupplierName() throws CustomException {
		BunkerRateResultBean objBunkerRateResultBean = null;
		List alresult = new ArrayList();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> row = jdbcTemplate.queryForList(BunkerRateQueryUtil.GETSUPPLIERLIST);
			for (Map<String, Object> rows : row) {
				objBunkerRateResultBean = new BunkerRateResultBean();
				objBunkerRateResultBean.setId(rows.get("id").toString());
				objBunkerRateResultBean.setText(rows.get("text").toString());
				alresult.add(objBunkerRateResultBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSupplierName", e);
		}
		return alresult;
	}
	
	@Override
	public void insertFiles(String dbCode, String filename, String path) {

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// jdbcTemplate.update(CashBankPaymentQueryUtil.deleteuploadfiles,
			// new Object[] { journal_no });

			jdbcTemplate.update(BunkerRateQueryUtil.INSERT_FILES, new Object[] { dbCode, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	} 

	@Override
	public List<BunkerRateBean> getBunkerRequest() throws CustomException {
		List<BunkerRateBean> alresult = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			alresult = jdbcTemplate.query(BunkerRateQueryUtil.GETBUNKERREQUESTLIST, new BeanPropertyRowMapper<>(BunkerRateBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getBunkerRequest", e);
		}

		return alresult;
	}

	private String getquotationNo(BunkerRateBean objBunkerRateBean) {

		String quotation_id = "";

		String bunkerreqnum = objBunkerRateBean.getBunkerRequestNo().toUpperCase();
		String brm = bunkerreqnum.substring(0, 4);

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/*
			 * if ("BRQT".equalsIgnoreCase(brm)) {
			 * 
			 * quotation_id = jdbcTemplate.queryForObject(BunkerRateQueryUtil.
			 * THIRDPARTYBUNKQUOTATION_ID, String.class);
			 * 
			 * } else {
			 */
			quotation_id = jdbcTemplate.queryForObject(BunkerRateQueryUtil.BUNKQUOTATION_ID, String.class);
			// }

		} catch (DataAccessException e) {

		}

		return quotation_id;

	}

	@Override
	public boolean addBunkerRate(BunkerRateBean objBunkerRateBean) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
	
				 String companyCode = userDetails.getCompanyCode();
				    String userId = userDetails.getUserId();

				    String sec_cmp = getSectorCompany(objBunkerRateBean.getBunkerRequestNo());
				    if ("C0028".equalsIgnoreCase(sec_cmp)) {
				        companyCode = sec_cmp;
				    }

				    List<BunkerRateBean> quotes = objBunkerRateBean.getQuotes();

				    if (quotes == null || quotes.isEmpty()) {
				        throw new CustomException("No quotation details provided");
				    }

				    for (BunkerRateBean quote : quotes) {

				        if (quote.getSupplierName() == null || quote.getSupplierName().trim().isEmpty()) {
				            continue; // skip empty rows safely
				        }

				        String quotationNo = getquotationNo(objBunkerRateBean);
				        objBunkerRateBean.setQuotationId(quotationNo);

				        objBunkerRateBean.setApproveStatus("Not Approved");

				        double convertedNumber =
				                quote.getVendorExgRate() != null && !quote.getVendorExgRate().isEmpty()
				                        ? Double.valueOf(quote.getVendorExgRate())
				                        : 0.0;

				        int[] types = new int[] {
				                Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
				                Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
				                Types.VARCHAR, Types.VARCHAR, Types.BOOLEAN
				        };

				        Object[] params = new Object[] {
				                quote.getSupplierName(),
				                quotationNo,
				                objBunkerRateBean.getQdate(),
				                objBunkerRateBean.getBunkerRequestNo(),
				                convertedNumber,
				                quote.getRemarks(),
				                userId,
				                companyCode,
				                objBunkerRateBean.getAttachment(),
				                objBunkerRateBean.getApproveStatus(),
				                objBunkerRateBean.isMultiQuote()
				        };

				        int value = jdbcTemplate.update(
				                BunkerRateQueryUtil.ADDBUNKERQUOTATION,
				                params,
				                types
				        );
				        quote.setBunkerRequestNo(objBunkerRateBean.getBunkerRequestNo());
				        quote.setQuotationId(quotationNo);
				        quote.setQuotesfiles(objBunkerRateBean.getQuotesfiles());
				        if (value > 0) {
				            isSuccess = true;

				            UserLog userLog = userlogDao.userLogForInsert(
				                    objBunkerRateBean,
				                    quotationNo,
				                    userId
				            );

				            auditLogDao.auditLogForInsert(objBunkerRateBean, userLog, null);
				            addBunkerRateDtl(quote);
				           // uploadquouteBunkerFile(quote.getQuotesfiles(),quotationNo);
				            
				        }
				    }
			

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}
	

	public void uploadquouteBunkerFile(MultipartFile file, String bunkerCode) throws Exception {

	    String filepath = ConfigurationProps.exportFilesPath + "/" + bunkerCode;
	    String path = filepath + "/" + file.getOriginalFilename();

	    File checkfile = new File(filepath);
	    if (!checkfile.exists()) {
	        checkfile.mkdir();
	    }

	    File convFile = new File(path);

	    FileOutputStream fos = new FileOutputStream(convFile);
	    fos.write(file.getBytes());
	    fos.close();

	    insertFiles(bunkerCode, file.getOriginalFilename(), filepath);
	}

	

	private boolean addBunkerRateDtl(BunkerRateBean objBunkerRateBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {

			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			if (objBunkerRateBean.getFueloil() != null && !objBunkerRateBean.getFueloil().isEmpty()) {
				objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloil());
			}
			if (objBunkerRateBean.getGasoil() != null && !objBunkerRateBean.getGasoil().isEmpty()) {
				objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoil());
			}
			if (objBunkerRateBean.getMiscellaneous() != null && !objBunkerRateBean.getMiscellaneous().isEmpty()) {
				objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneous());
			}
			if (objBunkerRateBean.getLsMgo() != null && !objBunkerRateBean.getLsMgo().isEmpty()) {
				objaddBunkerRateDtl.put("BT010", objBunkerRateBean.getLsMgo());
			}
			if (objBunkerRateBean.getFuelOilHs() != null && !objBunkerRateBean.getFuelOilHs().isEmpty()) {
				objaddBunkerRateDtl.put("BT011", objBunkerRateBean.getFuelOilHs());
			}
			if (objBunkerRateBean.getFuelOilVls() != null && !objBunkerRateBean.getFuelOilVls().isEmpty()) {
				objaddBunkerRateDtl.put("BT012", objBunkerRateBean.getFuelOilVls());
			}
			/*if (objBunkerRateBean.getFuelOilLs() != null && !objBunkerRateBean.getFuelOilLs().isEmpty()) {
				objaddBunkerRateDtl.put("BT009", objBunkerRateBean.getFuelOilLs());
			}*/
			if (objBunkerRateBean.getBargingFee() != null && !objBunkerRateBean.getBargingFee().isEmpty()) {
				objaddBunkerRateDtl.put("BT015", objBunkerRateBean.getBargingFee());
			}
			if (objBunkerRateBean.getFuelOilUls() != null && !objBunkerRateBean.getFuelOilUls().isEmpty()) {
				objaddBunkerRateDtl.put("BT019", objBunkerRateBean.getFuelOilUls());
			}

			if ("PMT".equals(objBunkerRateBean.getFo_radio())) {
				if (objBunkerRateBean.getFobarging() != "" && objBunkerRateBean.getFobarging() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobarging());
					bargingRadio = "P";

				}
			} else if ("LUMSUM".equals(objBunkerRateBean.getFo_radio())) {
				if (objBunkerRateBean.getFobarging() != "" && objBunkerRateBean.getFobarging() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobarging());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setFo_radio("-");
			}

			if ("PMT".equals(objBunkerRateBean.getGo_radio())) {
				if (objBunkerRateBean.getGobarging() != "" && objBunkerRateBean.getGobarging() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobarging());
					bargingRadio = "P";
				}
			} else if ("LUMSUM".equals(objBunkerRateBean.getGo_radio())) {
				if (objBunkerRateBean.getGobarging() != "" && objBunkerRateBean.getGobarging() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobarging());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setGo_radio("-");
			}

			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;

			for (String bunkerId : keys) {
				double localCurrInt = 0;
				double usdCurr = 0;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRate();
				double exchangeRateInt = Float.parseFloat(exchangeRate);
				if (localCurr != "") {
					localCurrInt = Double.parseDouble(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					df = new DecimalFormat("#.####");
				}

				if ("BT005".equals(bunkerId)) {
					if ("PMT".equals(objBunkerRateBean.getFo_radio())) {
						bargingRadio = "P";
					} else if ("LUMSUM".equals(objBunkerRateBean.getFo_radio())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getFo_radio();
					}
				}

				if ("BT006".equals(bunkerId)) {
					if ("PMT".equals(objBunkerRateBean.getGo_radio())) {
						bargingRadio = "P";
					} else if ("LUMSUM".equals(objBunkerRateBean.getGo_radio())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getGo_radio();
					}
				}
				
				//added for Miscellaneous
				if ("BT004".equals(bunkerId)) {
					bargingRadio = "-";
				}
				//added for Barging Fee
				if ("BT015".equals(bunkerId)) {
					bargingRadio = "L";
				}

				if (objBunkerRateBean.getDiscount() != null && !objBunkerRateBean.getDiscount().isEmpty()) {
					
				} else {
					objBunkerRateBean.setDiscount("0.0");
				}
				if (objBunkerRateBean.getDiscountamount() != null && !objBunkerRateBean.getDiscountamount().isEmpty()) {
					
				} else {
					objBunkerRateBean.setDiscountamount("0.0");
				}
				String active = (localCurr != "") ? "Y" : "N";
				if (localCurrInt > 0) {
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.NUMERIC,  // DISCOUNT_PCT
						    Types.NUMERIC,  // DISCOUNT_AMT
					
						    Types.NUMERIC,  // TOTAL_AMT
						    Types.NUMERIC,  // grand TOTAL_AMT
						    Types.VARCHAR};
					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, df.format(localCurrInt), df.format(usdCurr), active,
							objBunkerRateBean.bunkerRequestNo, bargingRadio,
							objBunkerRateBean.getDiscount(),
						    objBunkerRateBean.getDiscountamount(),
						    
						    objBunkerRateBean.getTotalamount(),
						    objBunkerRateBean.getGrandtotalamount(),
						    objBunkerRateBean.getAttachment1() };

					int count = jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
					UserLog userLog = userlogDao.userLogForInsert(objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objBunkerRateBean, userLog, null);
				}

			}

			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}
	
	


	private boolean addBunkerRateDtlMultiQ1(BunkerRateBean objBunkerRateBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {

			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			if (objBunkerRateBean.getFueloilQ1() != null && !objBunkerRateBean.getFueloilQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloilQ1());
			}
			if (objBunkerRateBean.getGasoilQ1() != null && !objBunkerRateBean.getGasoilQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoilQ1());
			}
			if (objBunkerRateBean.getMiscellaneousQ1() != null && !objBunkerRateBean.getMiscellaneousQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneousQ1());
			}
			if (objBunkerRateBean.getLsMgoQ1() != null && !objBunkerRateBean.getLsMgoQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT010", objBunkerRateBean.getLsMgoQ1());
			}
			if (objBunkerRateBean.getFuelOilHsQ1() != null && !objBunkerRateBean.getFuelOilHsQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT011", objBunkerRateBean.getFuelOilHsQ1());
			}
			if (objBunkerRateBean.getFuelOilVlsQ1() != null && !objBunkerRateBean.getFuelOilVlsQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT012", objBunkerRateBean.getFuelOilVlsQ1());
			}
			/*if (objBunkerRateBean.getFuelOilLs() != null && !objBunkerRateBean.getFuelOilLs().isEmpty()) {
				objaddBunkerRateDtl.put("BT009", objBunkerRateBean.getFuelOilLs());
			}*/
			if (objBunkerRateBean.getBargingFeeQ1() != null && !objBunkerRateBean.getBargingFeeQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT015", objBunkerRateBean.getBargingFeeQ1());
			}
			if (objBunkerRateBean.getFuelOilUlsQ1() != null && !objBunkerRateBean.getFuelOilUlsQ1().isEmpty()) {
				objaddBunkerRateDtl.put("BT019", objBunkerRateBean.getFuelOilUlsQ1());
			}

			if ("PMTQ1".equals(objBunkerRateBean.getFo_radioQ1())) {
				if (objBunkerRateBean.getFobargingQ1() != "" && objBunkerRateBean.getFobargingQ1() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ1());
					bargingRadio = "P";

				}
			} else if ("LUMSUMQ1".equals(objBunkerRateBean.getFo_radioQ1())) {
				if (objBunkerRateBean.getFobargingQ1() != "" && objBunkerRateBean.getFobargingQ1() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ1());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setFo_radioQ1("-");
			}

			if ("PMTQ1".equals(objBunkerRateBean.getGo_radioQ1())) {
				if (objBunkerRateBean.getGobargingQ1() != "" && objBunkerRateBean.getGobargingQ1() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ1());
					bargingRadio = "P";
				}
			} else if ("LUMSUMQ1".equals(objBunkerRateBean.getGo_radioQ1())) {
				if (objBunkerRateBean.getGobargingQ1() != "" && objBunkerRateBean.getGobargingQ1() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ1());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setGo_radioQ1("-");
			}

			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;

			for (String bunkerId : keys) {
				double localCurrInt = 0;
				double usdCurr = 0;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRateQ1();
				double exchangeRateInt = Float.parseFloat(exchangeRate);
				if (localCurr != "") {
					localCurrInt = Double.parseDouble(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					df = new DecimalFormat("#.####");
				}

				if ("BT005".equals(bunkerId)) {
					if ("PMTQ1".equals(objBunkerRateBean.getFo_radioQ1())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ1".equals(objBunkerRateBean.getFo_radioQ1())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getFo_radioQ1();
					}
				}

				if ("BT006".equals(bunkerId)) {
					if ("PMTQ1".equals(objBunkerRateBean.getGo_radioQ1())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ1".equals(objBunkerRateBean.getGo_radioQ1())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getGo_radioQ1();
					}
				}
				
				//added for Miscellaneous
				if ("BT004".equals(bunkerId)) {
					bargingRadio = "-";
				}
				//added for Barging Fee
				if ("BT015".equals(bunkerId)) {
					bargingRadio = "L";
				}
				

				String active = (localCurr != "") ? "Y" : "N";
				if (localCurrInt > 0) {
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, df.format(localCurrInt), df.format(usdCurr), active,
							objBunkerRateBean.bunkerRequestNo, bargingRadio };

					int count = jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
					UserLog userLog = userlogDao.userLogForInsert(objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objBunkerRateBean, userLog, null);
				}

			}

			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}

	private boolean addBunkerRateDtlMultiQ2(BunkerRateBean objBunkerRateBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {

			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			if (objBunkerRateBean.getFueloilQ2() != null && !objBunkerRateBean.getFueloilQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloilQ2());
			}
			if (objBunkerRateBean.getGasoilQ2() != null && !objBunkerRateBean.getGasoilQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoilQ2());
			}
			if (objBunkerRateBean.getMiscellaneousQ2() != null && !objBunkerRateBean.getMiscellaneousQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneousQ2());
			}
			if (objBunkerRateBean.getLsMgoQ2() != null && !objBunkerRateBean.getLsMgoQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT010", objBunkerRateBean.getLsMgoQ2());
			}
			if (objBunkerRateBean.getFuelOilHsQ2() != null && !objBunkerRateBean.getFuelOilHsQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT011", objBunkerRateBean.getFuelOilHsQ2());
			}
			if (objBunkerRateBean.getFuelOilVlsQ2() != null && !objBunkerRateBean.getFuelOilVlsQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT012", objBunkerRateBean.getFuelOilVlsQ2());
			}
			/*if (objBunkerRateBean.getFuelOilLs() != null && !objBunkerRateBean.getFuelOilLs().isEmpty()) {
				objaddBunkerRateDtl.put("BT009", objBunkerRateBean.getFuelOilLs());
			}*/
			if (objBunkerRateBean.getBargingFeeQ2() != null && !objBunkerRateBean.getBargingFeeQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT015", objBunkerRateBean.getBargingFeeQ2());
			}
			if (objBunkerRateBean.getFuelOilUlsQ2() != null && !objBunkerRateBean.getFuelOilUlsQ2().isEmpty()) {
				objaddBunkerRateDtl.put("BT019", objBunkerRateBean.getFuelOilUlsQ2());
			}

			if ("PMTQ2".equals(objBunkerRateBean.getFo_radioQ2())) {
				if (objBunkerRateBean.getFobargingQ2() != "" && objBunkerRateBean.getFobargingQ2() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ2());
					bargingRadio = "P";

				}
			} else if ("LUMSUMQ2".equals(objBunkerRateBean.getFo_radioQ2())) {
				if (objBunkerRateBean.getFobargingQ2() != "" && objBunkerRateBean.getFobargingQ2() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ2());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setFo_radioQ2("-");
			}

			if ("PMTQ2".equals(objBunkerRateBean.getGo_radioQ2())) {
				if (objBunkerRateBean.getGobargingQ2() != "" && objBunkerRateBean.getGobargingQ2() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ2());
					bargingRadio = "P";
				}
			} else if ("LUMSUMQ2".equals(objBunkerRateBean.getGo_radioQ2())) {
				if (objBunkerRateBean.getGobargingQ2() != "" && objBunkerRateBean.getGobargingQ2() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ2());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setGo_radioQ2("-");
			}

			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;

			for (String bunkerId : keys) {
				double localCurrInt = 0;
				double usdCurr = 0;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRateQ2();
				double exchangeRateInt = Float.parseFloat(exchangeRate);
				if (localCurr != "") {
					localCurrInt = Double.parseDouble(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					df = new DecimalFormat("#.####");
				}

				if ("BT005".equals(bunkerId)) {
					if ("PMTQ2".equals(objBunkerRateBean.getFo_radioQ2())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ2".equals(objBunkerRateBean.getFo_radioQ2())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getFo_radioQ2();
					}
				}

				if ("BT006".equals(bunkerId)) {
					if ("PMTQ2".equals(objBunkerRateBean.getGo_radioQ2())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ2".equals(objBunkerRateBean.getGo_radioQ2())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getGo_radioQ2();
					}
				}
				
				//added for Miscellaneous
				if ("BT004".equals(bunkerId)) {
					bargingRadio = "-";
				}
				//added for Barging Fee
				if ("BT015".equals(bunkerId)) {
					bargingRadio = "L";
				}
				

				String active = (localCurr != "") ? "Y" : "N";
				if (localCurrInt > 0) {
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, df.format(localCurrInt), df.format(usdCurr), active,
							objBunkerRateBean.bunkerRequestNo, bargingRadio };

					int count = jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
					UserLog userLog = userlogDao.userLogForInsert(objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objBunkerRateBean, userLog, null);
				}

			}

			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}

	private boolean addBunkerRateDtlMultiQ3(BunkerRateBean objBunkerRateBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {

			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			if (objBunkerRateBean.getFueloilQ3() != null && !objBunkerRateBean.getFueloilQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloilQ3());
			}
			if (objBunkerRateBean.getGasoilQ3() != null && !objBunkerRateBean.getGasoilQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoilQ3());
			}
			if (objBunkerRateBean.getMiscellaneousQ3() != null && !objBunkerRateBean.getMiscellaneousQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneousQ3());
			}
			if (objBunkerRateBean.getLsMgoQ3() != null && !objBunkerRateBean.getLsMgoQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT010", objBunkerRateBean.getLsMgoQ3());
			}
			if (objBunkerRateBean.getFuelOilHsQ3() != null && !objBunkerRateBean.getFuelOilHsQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT011", objBunkerRateBean.getFuelOilHsQ3());
			}
			if (objBunkerRateBean.getFuelOilVlsQ3() != null && !objBunkerRateBean.getFuelOilVlsQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT012", objBunkerRateBean.getFuelOilVlsQ3());
			}
			/*if (objBunkerRateBean.getFuelOilLs() != null && !objBunkerRateBean.getFuelOilLs().isEmpty()) {
				objaddBunkerRateDtl.put("BT009", objBunkerRateBean.getFuelOilLs());
			}*/
			if (objBunkerRateBean.getBargingFeeQ3() != null && !objBunkerRateBean.getBargingFeeQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT015", objBunkerRateBean.getBargingFeeQ3());
			}
			if (objBunkerRateBean.getFuelOilUlsQ3() != null && !objBunkerRateBean.getFuelOilUlsQ3().isEmpty()) {
				objaddBunkerRateDtl.put("BT019", objBunkerRateBean.getFuelOilUlsQ3());
			}

			if ("PMTQ3".equals(objBunkerRateBean.getFo_radioQ3())) {
				if (objBunkerRateBean.getFobargingQ3() != "" && objBunkerRateBean.getFobargingQ3() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ3());
					bargingRadio = "P";

				}
			} else if ("LUMSUMQ3".equals(objBunkerRateBean.getFo_radioQ3())) {
				if (objBunkerRateBean.getFobargingQ3() != "" && objBunkerRateBean.getFobargingQ3() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ3());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setFo_radio("-");
			}

			if ("PMTQ3".equals(objBunkerRateBean.getGo_radioQ3())) {
				if (objBunkerRateBean.getGobargingQ3() != "" && objBunkerRateBean.getGobargingQ3() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ3());
					bargingRadio = "P";
				}
			} else if ("LUMSUMQ3".equals(objBunkerRateBean.getGo_radioQ3())) {
				if (objBunkerRateBean.getGobargingQ3() != "" && objBunkerRateBean.getGobargingQ3() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ3());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setGo_radioQ3("-");
			}

			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;

			for (String bunkerId : keys) {
				double localCurrInt = 0;
				double usdCurr = 0;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRateQ3();
				double exchangeRateInt = Float.parseFloat(exchangeRate);
				if (localCurr != "") {
					localCurrInt = Double.parseDouble(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					df = new DecimalFormat("#.####");
				}

				if ("BT005".equals(bunkerId)) {
					if ("PMTQ3".equals(objBunkerRateBean.getFo_radioQ3())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ3".equals(objBunkerRateBean.getFo_radioQ3())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getFo_radioQ3();
					}
				}

				if ("BT006".equals(bunkerId)) {
					if ("PMTQ3".equals(objBunkerRateBean.getGo_radioQ3())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ3".equals(objBunkerRateBean.getGo_radioQ3())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getGo_radioQ3();
					}
				}
				
				//added for Miscellaneous
				if ("BT004".equals(bunkerId)) {
					bargingRadio = "-";
				}
				//added for Barging Fee
				if ("BT015".equals(bunkerId)) {
					bargingRadio = "L";
				}
				

				String active = (localCurr != "") ? "Y" : "N";
				if (localCurrInt > 0) {
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, df.format(localCurrInt), df.format(usdCurr), active,
							objBunkerRateBean.bunkerRequestNo, bargingRadio };

					int count = jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
					UserLog userLog = userlogDao.userLogForInsert(objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objBunkerRateBean, userLog, null);
				}

			}

			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}

	private boolean addBunkerRateDtlMultiQ4(BunkerRateBean objBunkerRateBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {

			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			if (objBunkerRateBean.getFueloilQ4() != null && !objBunkerRateBean.getFueloilQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloilQ4());
			}
			if (objBunkerRateBean.getGasoilQ4() != null && !objBunkerRateBean.getGasoilQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoilQ4());
			}
			if (objBunkerRateBean.getMiscellaneousQ4() != null && !objBunkerRateBean.getMiscellaneousQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneousQ4());
			}
			if (objBunkerRateBean.getLsMgoQ4() != null && !objBunkerRateBean.getLsMgoQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT010", objBunkerRateBean.getLsMgoQ4());
			}
			if (objBunkerRateBean.getFuelOilHsQ4() != null && !objBunkerRateBean.getFuelOilHsQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT011", objBunkerRateBean.getFuelOilHsQ4());
			}
			if (objBunkerRateBean.getFuelOilVlsQ4() != null && !objBunkerRateBean.getFuelOilVlsQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT012", objBunkerRateBean.getFuelOilVlsQ4());
			}
			/*if (objBunkerRateBean.getFuelOilLs() != null && !objBunkerRateBean.getFuelOilLs().isEmpty()) {
				objaddBunkerRateDtl.put("BT009", objBunkerRateBean.getFuelOilLs());
			}*/
			if (objBunkerRateBean.getBargingFeeQ4() != null && !objBunkerRateBean.getBargingFeeQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT015", objBunkerRateBean.getBargingFeeQ4());
			}
			if (objBunkerRateBean.getFuelOilUlsQ4() != null && !objBunkerRateBean.getFuelOilUlsQ4().isEmpty()) {
				objaddBunkerRateDtl.put("BT019", objBunkerRateBean.getFuelOilUlsQ4());
			}

			if ("PMTQ4".equals(objBunkerRateBean.getFo_radioQ4())) {
				if (objBunkerRateBean.getFobargingQ4() != "" && objBunkerRateBean.getFobargingQ4() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ4());
					bargingRadio = "P";

				}
			} else if ("LUMSUMQ4".equals(objBunkerRateBean.getFo_radioQ4())) {
				if (objBunkerRateBean.getFobargingQ4() != "" && objBunkerRateBean.getFobargingQ4() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobargingQ4());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setFo_radio("-");
			}

			if ("PMTQ4".equals(objBunkerRateBean.getGo_radioQ4())) {
				if (objBunkerRateBean.getGobargingQ4() != "" && objBunkerRateBean.getGobargingQ4() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ4());
					bargingRadio = "P";
				}
			} else if ("LUMSUMQ4".equals(objBunkerRateBean.getGo_radioQ4())) {
				if (objBunkerRateBean.getGobargingQ4() != "" && objBunkerRateBean.getGobargingQ4() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobargingQ4());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setGo_radioQ4("-");
			}

			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;

			for (String bunkerId : keys) {
				double localCurrInt = 0;
				double usdCurr = 0;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRateQ4();
				double exchangeRateInt = Float.parseFloat(exchangeRate);
				if (localCurr != "") {
					localCurrInt = Double.parseDouble(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					df = new DecimalFormat("#.####");
				}

				if ("BT005".equals(bunkerId)) {
					if ("PMTQ4".equals(objBunkerRateBean.getFo_radioQ4())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ4".equals(objBunkerRateBean.getFo_radioQ4())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getFo_radioQ4();
					}
				}

				if ("BT006".equals(bunkerId)) {
					if ("PMTQ4".equals(objBunkerRateBean.getGo_radioQ4())) {
						bargingRadio = "P";
					} else if ("LUMSUMQ4".equals(objBunkerRateBean.getGo_radioQ4())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getGo_radioQ4();
					}
				}
				
				//added for Miscellaneous
				if ("BT004".equals(bunkerId)) {
					bargingRadio = "-";
				}
				//added for Barging Fee
				if ("BT015".equals(bunkerId)) {
					bargingRadio = "L";
				}
				

				String active = (localCurr != "") ? "Y" : "N";
				if (localCurrInt > 0) {
					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, df.format(localCurrInt), df.format(usdCurr), active,
							objBunkerRateBean.bunkerRequestNo, bargingRadio };

					int count = jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
					UserLog userLog = userlogDao.userLogForInsert(objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objBunkerRateBean, userLog, null);
				}

			}

			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}

	@Override
	public BunkerRateBean onChangeSupplier(String supplierName) throws CustomException {

		BunkerRateBean objBunkerRateBean = null;

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { supplierName };

			List<Map<String, Object>> row = jdbcTemplate.queryForList(BunkerRateQueryUtil.SUPPLIERNAMELIST, params, types);
			for (Map<String, Object> rows : row) {
				objBunkerRateBean = new BunkerRateBean();
				objBunkerRateBean.setVendorCode(rows.get("VENDOR_CODE").toString());
				objBunkerRateBean.setVendorCurrCode(rows.get("VENDOR_CURR_CODE").toString());
				objBunkerRateBean.setVendorExgRate(rows.get("VENDOR_EXG_RATE").toString());
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objBunkerRateBean;
	}

	@Override
	public BunkerRateBean delete(String quotationId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateBean objBunkerRateBean = null;
		int value, value2;

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			BunkerRateBean bean = edit(quotationId);
			BunkerRateBean oldBunkerRateBean = new BunkerRateBean();
			oldBunkerRateBean.setSupplierName(bean.getSupplierName());
			oldBunkerRateBean.setQdate(bean.getQdate());
			oldBunkerRateBean.setBunkerRequestNo(bean.getBunkerRequestNo());
			oldBunkerRateBean.setRemarks(bean.getRemarks());
			oldBunkerRateBean.setAttachment(bean.getAttachment());
			oldBunkerRateBean.setApproveStatus(bean.getApproveStatus());
			value = jdbcTemplate.update(BunkerRateQueryUtil.DELTEBUNKERQUOTATIONDTL, quotationId);
			value2 = jdbcTemplate.update(BunkerRateQueryUtil.DELTEBUNKERQUOTATIONHDR, quotationId);
			UserLog userLog = userlogDao.userLogForDelete(oldBunkerRateBean, quotationId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldBunkerRateBean, userLog, null);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objBunkerRateBean;
	}

	@Override
	public BunkerRateBean edit(String quotationId) throws CustomException {
		BunkerRateBean objBunkerRateBean = null;
		int value, value2;

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> lbunkerquotation = jdbcTemplate.queryForList(BunkerRateQueryUtil.GETSELECTEDQUOTATIONID, new Object[] { quotationId });

			for (Map<String, Object> row : lbunkerquotation) {
				objBunkerRateBean = new BunkerRateBean();
				objBunkerRateBean.setFuelQty((String) row.get("fuelQty"));
				objBunkerRateBean.setGasQty((String) row.get("gasQty"));
				objBunkerRateBean.setMiscellaneousQty((String) row.get("miscellaneousQty"));
				objBunkerRateBean.setLsMgoRate((String) row.get("lsMgoRate"));
				objBunkerRateBean.setFuelOilHsRate((String) row.get("fuelOilHsRate"));
				objBunkerRateBean.setFuelOilVlsRate((String) row.get("fuelOilVlsRate"));
				objBunkerRateBean.setFuelOilLsRate((String) row.get("fuelOilLsRate"));
				objBunkerRateBean.setFuelOilUlsRate((String) row.get("fuelOilUlsRate"));
				
				objBunkerRateBean.setFueloil((String) row.get("fuelOil"));
				objBunkerRateBean.setGasoil((String) row.get("gasOil"));
				objBunkerRateBean.setMiscellaneous((String) row.get("miscellaneous"));
				objBunkerRateBean.setLsMgo((String) row.get("lsMgo"));
				objBunkerRateBean.setFuelOilHs((String) row.get("fuelOilHs"));
				objBunkerRateBean.setFuelOilLs((String) row.get("fuelOilLs"));
				objBunkerRateBean.setFuelOilVls((String) row.get("fuelOilVls"));
				objBunkerRateBean.setFuelOilUls((String) row.get("fuelOilUls"));
				
				objBunkerRateBean.setSupplierName(row.get("supplierName").toString());
				objBunkerRateBean.setQdate((String) row.get("qdate"));
				objBunkerRateBean.setBunkerRequestNo(CommonExcelUtils.checkEmptyString(row.get("bunkerRequestNo").toString()));
				objBunkerRateBean.setAttachment((String) row.get("attachment"));
				objBunkerRateBean.setFiles(fetchFileName(objBunkerRateBean.getBunkerRequestNo()));
				objBunkerRateBean.setQuotesfiles(fetchFileName(quotationId));
				objBunkerRateBean.setVoyage((String) row.get("voyage_id"));
				objBunkerRateBean.setQuotationId((String) row.get("quotationId"));

				
				objBunkerRateBean.setBargingFee((String) row.get("bargin_fee"));
				objBunkerRateBean.setFobarging((String) row.get("fo_barging"));
				objBunkerRateBean.setFo_radio((String) row.get("fo_radio"));
				objBunkerRateBean.setGobarging((String) row.get("go_barging"));
				objBunkerRateBean.setGo_radio((String) row.get("go_radio"));
				objBunkerRateBean.setVendorExgRate((String) row.get("currencyRate"));
				objBunkerRateBean.setRemarks((String) row.get("remarks"));
				objBunkerRateBean.setConfirmApproveStatus(String.valueOf(row.get("status")));
				objBunkerRateBean.setApproveStatus(String.valueOf(row.get("DRAFT_STATUS")));
				objBunkerRateBean.setPol(String.valueOf(row.get("place_of_supply")));
				objBunkerRateBean.setSupplyDate(String.valueOf(row.get("supplyDate")));
				objBunkerRateBean.setSupplyToDate(String.valueOf(row.get("supplyToDate")));
				objBunkerRateBean.setCompanyLocation(String.valueOf(row.get("companyCode")));
				objBunkerRateBean.setVesselCode(String.valueOf(row.get("vessel_id")));
				objBunkerRateBean.setVesselName(String.valueOf(row.get("vesselName")));
				objBunkerRateBean.setDiscount(String.valueOf(row.get("discount_pct")));
				objBunkerRateBean.setDiscountamount(String.valueOf(row.get("discount_amt")));
				//objBunkerRateBean.setTaxamount(String.valueOf(row.get("tax_amt")));
				objBunkerRateBean.setTotalamount(String.valueOf(row.get("total_amt")));
				objBunkerRateBean.setGrandtotalamount(String.valueOf(row.get("GNDTOT_AMT")));
				objBunkerRateBean.setAttachment1(String.valueOf(row.get("attachment1")));
			

				
			}

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(BunkerRateQueryUtil.GET_BUNKER_REQUEST_DETAIL_QUANTITY, new Object[] { objBunkerRateBean.getBunkerRequestNo() });
			for (Map row1 : rows1) {
				objBunkerRateBean.setFueloilReq(Double.parseDouble(row1.get("fueloilReq").toString()));
				objBunkerRateBean.setGasoilReq(Double.parseDouble(row1.get("gasoilReq").toString()));
				objBunkerRateBean.setLsMgoReq(Double.parseDouble(row1.get("lsMgoReq").toString()));
				objBunkerRateBean.setFuelOilVlsReq(Double.parseDouble(row1.get("fuelOilVlsReq").toString()));
				objBunkerRateBean.setFuelOilUlsReq(Double.parseDouble(row1.get("fuelOilUlsReq").toString()));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objBunkerRateBean;

	}
	
	private List<BunkerRateBean> fetchFileName(String quotationNo) {

		List<BunkerRateBean> bunkCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotationNo;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	BunkerRateBean bean=new BunkerRateBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath("/MARSALINER/"+filepath);
						bean.setQuotation(quotationNo);
						bunkCharges.add(bean);
			           
			        }
			    }
		}
			 
			


		} catch (Exception e) {
			e.printStackTrace();
		}
		return bunkCharges;
	}

	@Override
	public boolean updateBunkerRate(BunkerRateBean objBunkerRateBean) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BunkerRateBean bean = edit(objBunkerRateBean.getQuotationId());
			BunkerRateBean oldBunkerRateBean = new BunkerRateBean();
			oldBunkerRateBean.setSupplierName(bean.getSupplierName());
			oldBunkerRateBean.setQdate(bean.getQdate());
			oldBunkerRateBean.setBunkerRequestNo(bean.getBunkerRequestNo());
			oldBunkerRateBean.setRemarks(bean.getRemarks());
			oldBunkerRateBean.setAttachment(bean.getAttachment());
			oldBunkerRateBean.setApproveStatus(bean.getApproveStatus());
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// objBunkerRateBean.setQuotationId(getquotationNo(objBunkerRateBean));
			String companyCode = userDetails.getCompanyCode();
			String userId = userDetails.getUserId();
			float exchangeRate = Float.parseFloat(objBunkerRateBean.getVendorExgRate().toString());
			objBunkerRateBean.setApproveStatus("Not Approved");
			
			
			String sec_cmp=getSectorCompany(objBunkerRateBean.getBunkerRequestNo());

			if(sec_cmp.equalsIgnoreCase("C0028")){
						
				companyCode=sec_cmp;
							
			}
			
			
			
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objBunkerRateBean.getSupplierName(), objBunkerRateBean.getQdate(), objBunkerRateBean.getBunkerRequestNo(), exchangeRate,
					objBunkerRateBean.getRemarks(), userId, objBunkerRateBean.getAttachment(), objBunkerRateBean.getApproveStatus(),companyCode, objBunkerRateBean.getQuotationId() };

			int value = jdbcTemplate.update(BunkerRateQueryUtil.UPDATEBUNKERQUOTATION1, params, types);

			if (value > 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldBunkerRateBean, objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBunkerRateBean, objBunkerRateBean, userLog, null);
				isSuccess = updateBunkerRateDtl(objBunkerRateBean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}
	
	private BigDecimal toBigDecimal(String value) {
	    if (value == null) return BigDecimal.ZERO;

	    value = value.trim();

	    if (value.isEmpty()) return BigDecimal.ZERO;

	    return new BigDecimal(value);
	}
	

	private boolean updateBunkerRateDtl(BunkerRateBean objBunkerRateBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {
			BunkerRateBean bean = edit(objBunkerRateBean.getQuotationId());
			BunkerRateBean oldBunkerRateBean = new BunkerRateBean();
			oldBunkerRateBean.setSupplierName(bean.getSupplierName());
			oldBunkerRateBean.setQdate(bean.getQdate());
			oldBunkerRateBean.setBunkerRequestNo(bean.getBunkerRequestNo());
			oldBunkerRateBean.setRemarks(bean.getRemarks());
			oldBunkerRateBean.setAttachment(bean.getAttachment());
			oldBunkerRateBean.setApproveStatus(bean.getApproveStatus());
			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			if (objBunkerRateBean.getFueloil() != null && !objBunkerRateBean.getFueloil().isEmpty()) {
				objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloil());
			}
			if (objBunkerRateBean.getGasoil() != null && !objBunkerRateBean.getGasoil().isEmpty()) {
				objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoil());
			}
			if (objBunkerRateBean.getMiscellaneous() != null && !objBunkerRateBean.getMiscellaneous().isEmpty()) {
				objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneous());
			}
			if (objBunkerRateBean.getLsMgo() != null && !objBunkerRateBean.getLsMgo().isEmpty()) {
				objaddBunkerRateDtl.put("BT010", objBunkerRateBean.getLsMgo());
			}
			if (objBunkerRateBean.getFuelOilHs() != null && !objBunkerRateBean.getFuelOilHs().isEmpty()) {
				objaddBunkerRateDtl.put("BT011", objBunkerRateBean.getFuelOilHs());
			}
			if (objBunkerRateBean.getFuelOilVls() != null && !objBunkerRateBean.getFuelOilVls().isEmpty()) {
				objaddBunkerRateDtl.put("BT012", objBunkerRateBean.getFuelOilVls());
			}
			if (objBunkerRateBean.getBargingFee() != null && !objBunkerRateBean.getBargingFee().isEmpty()) {
				objaddBunkerRateDtl.put("BT015", objBunkerRateBean.getBargingFee());
			}
			if (objBunkerRateBean.getFuelOilUls() != null && !objBunkerRateBean.getFuelOilUls().isEmpty()) {
				objaddBunkerRateDtl.put("BT019", objBunkerRateBean.getFuelOilUls());
			}
			/*if (objBunkerRateBean.getFuelOilLs() != null && !objBunkerRateBean.getFuelOilLs().isEmpty()) {
				objaddBunkerRateDtl.put("BT009", objBunkerRateBean.getFuelOilLs());
			}*/

			if ("PMT".equals(objBunkerRateBean.getFo_radio())) {
				if (objBunkerRateBean.getFobarging() != "" && objBunkerRateBean.getFobarging() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobarging());
					bargingRadio = "P";

				}
			} else if ("LUMSUM".equals(objBunkerRateBean.getFo_radio())) {
				if (objBunkerRateBean.getFobarging() != "" && objBunkerRateBean.getFobarging() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobarging());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setFo_radio("-");
			}

			if ("PMT".equals(objBunkerRateBean.getGo_radio())) {
				if (objBunkerRateBean.getGobarging() != "" && objBunkerRateBean.getGobarging() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobarging());
					bargingRadio = "P";
				}
			} else if ("LUMSUM".equals(objBunkerRateBean.getGo_radio())) {
				if (objBunkerRateBean.getGobarging() != "" && objBunkerRateBean.getGobarging() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobarging());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setGo_radio("-");
			}

			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;

			for (String bunkerId : keys) {
				Double localCurrInt = null;
				double usdCurr = 0.00;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRate();

				Double exchangeRateInt = Double.parseDouble(exchangeRate);
				if (localCurr != "" && localCurr != null) {
					localCurrInt = Double.parseDouble(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					// df = new DecimalFormat("#.##");
				}

				if ("BT005".equals(bunkerId)) {
					if ("PMT".equals(objBunkerRateBean.getFo_radio())) {
						bargingRadio = "P";
					} else if ("LUMSUM".equals(objBunkerRateBean.getFo_radio())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getFo_radio();
					}
				}

				if ("BT006".equals(bunkerId)) {
					if ("PMT".equals(objBunkerRateBean.getGo_radio())) {
						bargingRadio = "P";
					} else if ("LUMSUM".equals(objBunkerRateBean.getGo_radio())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getGo_radio();
					}
				}
				//added for Barging Fee
				if ("BT015".equals(bunkerId)) {
					bargingRadio = "L";
				}
				
				if (objBunkerRateBean.getDiscount() != null && !objBunkerRateBean.getDiscount().isEmpty()) {
					
				} else {
					objBunkerRateBean.setDiscount("0.0");
				}
				if (objBunkerRateBean.getDiscountamount() != null && !objBunkerRateBean.getDiscountamount().isEmpty()) {
					
				} else {
					objBunkerRateBean.setDiscountamount("0.0");
				}

				String active = (localCurr != "") ? "Y" : "N";

				int rowCount = jdbcTemplate.queryForInt(BunkerRateQueryUtil.countCheck, bunkerId, objBunkerRateBean.getQuotationId());

//				if (rowCount > 0) {

					int[] types = new int[] { Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.NUMERIC, Types.NUMERIC, Types.NUMERIC, Types.NUMERIC,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR};
//					Object[] params = new Object[] { localCurrInt, usdCurr, active, objBunkerRateBean.bunkerRequestNo,  objBunkerRateBean.getQuotationId(),	
//							objBunkerRateBean.getDiscount(),
//						    objBunkerRateBean.getDiscountamount(),
//						    objBunkerRateBean.getTaxamount(),
//						    objBunkerRateBean.getTotalamount(),
//						    objBunkerRateBean.getAttachment(),bargingRadio, bunkerId };
					
					Object[] params = new Object[] {
						    new BigDecimal(localCurrInt),
						    new BigDecimal(usdCurr),
						    active,
						    objBunkerRateBean.getBunkerRequestNo(),
						    bargingRadio,
						    toBigDecimal(objBunkerRateBean.getDiscount()),
						    toBigDecimal(objBunkerRateBean.getDiscountamount()),
						    
						    toBigDecimal(objBunkerRateBean.getTotalamount()),
						    toBigDecimal(objBunkerRateBean.getGrandtotalamount()),
						    objBunkerRateBean.getAttachment1(),
						    bunkerId,
						    objBunkerRateBean.getQuotationId()
						};

					int count = jdbcTemplate.update(BunkerRateQueryUtil.UPDATEBUNKERQUOTATION_DTL, params, types);
					if (count > 0) {
						isSuccess = true;
						UserLog userLog = userlogDao.userLogForUpdate(oldBunkerRateBean, objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
						auditLogDao.auditLogForUpdate(oldBunkerRateBean, objBunkerRateBean, userLog, null);
					}

//				} else {
//
//					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
//					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, localCurrInt, usdCurr, active, objBunkerRateBean.bunkerRequestNo, bargingRadio };
//
//					int count = jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
//					if (count > 0) {
//						isSuccess = true;
//						UserLog userLog = userlogDao.userLogForInsert(objBunkerRateBean, objBunkerRateBean.getQuotationId(), userDetails.getUserId());
//						auditLogDao.auditLogForInsert(objBunkerRateBean, userLog, null);
//					}
//
//				}

				isSuccess = true;

			}

		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}
	
	
	@Override
	public boolean draftupdate(BunkerRateBean objBunkerRateBean) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// objBunkerRateBean.setQuotationId(getquotationNo(objBunkerRateBean));
			String companyCode = userDetails.getCompanyCode();
			String userId = userDetails.getUserId();
			float exchangeRate = Float.parseFloat(objBunkerRateBean.getVendorExgRate().toString());
			objBunkerRateBean.setApproveStatus("Draft Approved");

			int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params1 = new Object[] { objBunkerRateBean.getVoyage(), objBunkerRateBean.getSupplyDate(), objBunkerRateBean.getSupplyToDate(),
					objBunkerRateBean.getBunkerRequestNo() };

			int value1 = jdbcTemplate.update(BunkerRateQueryUtil.DraftUpdateBunkerReq, params1, types1);

			int[] types2 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params2 = new Object[] { objBunkerRateBean.getSupplyDate(), objBunkerRateBean.getSupplyToDate(), objBunkerRateBean.getBunkerRequestNo() };

			int rowCount = jdbcTemplate.queryForInt(BunkerRateQueryUtil.countCheckPo, objBunkerRateBean.getBunkerRequestNo());

			if (rowCount > 0) {

				int value2 = jdbcTemplate.update(BunkerRateQueryUtil.DraftUpdatePO, params2, types2);
			}

			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
					Types.VARCHAR };
			Object[] params = new Object[] { objBunkerRateBean.getSupplierName(),objBunkerRateBean.getQdate(), exchangeRate, objBunkerRateBean.getRemarks(), objBunkerRateBean.getPol(),
					objBunkerRateBean.getSupplyDate(), objBunkerRateBean.getCompanyLocation(), objBunkerRateBean.getSupplyToDate(), objBunkerRateBean.getApproveStatus(), userId,
					objBunkerRateBean.getQuotationId() };

			int value = jdbcTemplate.update(BunkerRateQueryUtil.DraftUpdateBunkerQuote, params, types);

			if (value > 0) {
				isSuccess = updateBunkerRateDtl(objBunkerRateBean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	private boolean draftupdateBunkerRateDtl(BunkerRateBean objBunkerRateBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		String bargingRadio = "";
		try {

			Map<String, String> objaddBunkerRateDtl = new HashMap<>();

			if (objBunkerRateBean.getFueloil() != null && !objBunkerRateBean.getFueloil().isEmpty()) {
				objaddBunkerRateDtl.put("BT001", objBunkerRateBean.getFueloil());
			}
			if (objBunkerRateBean.getGasoil() != null && !objBunkerRateBean.getGasoil().isEmpty()) {
				objaddBunkerRateDtl.put("BT002", objBunkerRateBean.getGasoil());
			}
			if (objBunkerRateBean.getMiscellaneous() != null && !objBunkerRateBean.getMiscellaneous().isEmpty()) {
				objaddBunkerRateDtl.put("BT004", objBunkerRateBean.getMiscellaneous());
			}
			if (objBunkerRateBean.getLsMgo() != null && !objBunkerRateBean.getLsMgo().isEmpty()) {
				objaddBunkerRateDtl.put("BT010", objBunkerRateBean.getLsMgo());
			}
			if (objBunkerRateBean.getFuelOilHs() != null && !objBunkerRateBean.getFuelOilHs().isEmpty()) {
				objaddBunkerRateDtl.put("BT011", objBunkerRateBean.getFuelOilHs());
			}
			if (objBunkerRateBean.getFuelOilVls() != null && !objBunkerRateBean.getFuelOilVls().isEmpty()) {
				objaddBunkerRateDtl.put("BT012", objBunkerRateBean.getFuelOilVls());
			}
			if (objBunkerRateBean.getFuelOilUls() != null && !objBunkerRateBean.getFuelOilUls().isEmpty()) {
				objaddBunkerRateDtl.put("BT019", objBunkerRateBean.getFuelOilUls());
			}
			/*if (objBunkerRateBean.getFuelOilLs() != null && !objBunkerRateBean.getFuelOilLs().isEmpty()) {
				objaddBunkerRateDtl.put("BT009", objBunkerRateBean.getFuelOilLs());
			}*/

			if ("PMT".equals(objBunkerRateBean.getFo_radio())) {
				if (objBunkerRateBean.getFobarging() != "" && objBunkerRateBean.getFobarging() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobarging());
					bargingRadio = "P";

				}
			} else if ("LUMSUM".equals(objBunkerRateBean.getFo_radio())) {
				if (objBunkerRateBean.getFobarging() != "" && objBunkerRateBean.getFobarging() != null) {
					objaddBunkerRateDtl.put("BT005", objBunkerRateBean.getFobarging());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setFo_radio("-");
			}

			if ("PMT".equals(objBunkerRateBean.getGo_radio())) {
				if (objBunkerRateBean.getGobarging() != "" && objBunkerRateBean.getGobarging() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobarging());
					bargingRadio = "P";
				}
			} else if ("LUMSUM".equals(objBunkerRateBean.getGo_radio())) {
				if (objBunkerRateBean.getGobarging() != "" && objBunkerRateBean.getGobarging() != null) {
					objaddBunkerRateDtl.put("BT006", objBunkerRateBean.getGobarging());
					bargingRadio = "L";
				}
			} else {
				objBunkerRateBean.setGo_radio("-");
			}

			Set<String> keys = objaddBunkerRateDtl.keySet();
			DecimalFormat df = null;

			for (String bunkerId : keys) {
				Double localCurrInt = null;
				double usdCurr = 0.00;

				String localCurr = objaddBunkerRateDtl.get(bunkerId);
				String exchangeRate = objBunkerRateBean.getVendorExgRate();

				Double exchangeRateInt = Double.parseDouble(exchangeRate);
				if (localCurr != "" && localCurr != null) {
					localCurrInt = Double.parseDouble(localCurr);

					usdCurr = localCurrInt / exchangeRateInt;
					// df = new DecimalFormat("#.##");
				}

				if ("BT005".equals(bunkerId)) {
					if ("PMT".equals(objBunkerRateBean.getFo_radio())) {
						bargingRadio = "P";
					} else if ("LUMSUM".equals(objBunkerRateBean.getFo_radio())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getFo_radio();
					}
				}

				if ("BT006".equals(bunkerId)) {
					if ("PMT".equals(objBunkerRateBean.getGo_radio())) {
						bargingRadio = "P";
					} else if ("LUMSUM".equals(objBunkerRateBean.getGo_radio())) {
						bargingRadio = "L";
					} else {
						bargingRadio = objBunkerRateBean.getGo_radio();
					}
				}

				String active = (localCurr != "") ? "Y" : "N";

				int rowCount = jdbcTemplate.queryForInt(BunkerRateQueryUtil.countCheck, bunkerId, objBunkerRateBean.getQuotationId());

				if (rowCount > 0) {

					int[] types = new int[] { Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { localCurrInt, usdCurr, active, bargingRadio, bunkerId, objBunkerRateBean.getQuotationId() };

					int count = jdbcTemplate.update(BunkerRateQueryUtil.DraftUPDATEBUNKERQUOTATION_DTL, params, types);
					if (count > 0)
						isSuccess = true;

				} else {

					int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.NUMERIC, Types.NUMERIC, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { objBunkerRateBean.getQuotationId(), bunkerId, localCurrInt, usdCurr, active, objBunkerRateBean.bunkerRequestNo, bargingRadio };

					int count = jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL, params, types);
					if (count > 0)
						isSuccess = true;

				}

				isSuccess = true;

			}

		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return isSuccess;
	}

	@Override
	public BunkerRateResultBean uploadBunkerFile(MultipartFile file, String filePath) throws CustomException {
		BunkerRateResultBean bunkerRateResultBean = new BunkerRateResultBean();
		try {
			byte[] bytes = file.getBytes();
			File dir = new File(filePath);
			if (!dir.exists())
				dir.mkdirs();
			// Create the file on server
			File serverFile = new File(dir.getAbsolutePath() + File.separator + file.getOriginalFilename());
			String fileAbsolutePath = serverFile.getAbsolutePath();
			bunkerRateResultBean.setText(file.getOriginalFilename());
			BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
			stream.write(bytes);
			stream.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bunkerRateResultBean;
	}

	@Override
	public BunkerRateBean getBargingFuelType(String bunkerNo) throws CustomException {
		BunkerRateBean BunkerRateBean = new BunkerRateBean();
		float fuelQuantity = 0.1f;
		float gasQuantity = 0.1f;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int fuelTypeCount = jdbcTemplate.queryForInt(BunkerRateQueryUtil.countFuelCheck, bunkerNo);
			int gasTypeCount = jdbcTemplate.queryForInt(BunkerRateQueryUtil.countGasCheck, bunkerNo);
			if (fuelTypeCount > 0) {
				fuelQuantity = jdbcTemplate.queryForInt(BunkerRateQueryUtil.fuelQuantity, bunkerNo);
			}
			if (gasTypeCount > 0) {
				gasQuantity = jdbcTemplate.queryForInt(BunkerRateQueryUtil.gasQuantity, bunkerNo);
			}

			if (fuelTypeCount > 0) {
				if (fuelQuantity > 0) {
					BunkerRateBean.setFuelType(true);
				} else {
					BunkerRateBean.setFuelType(false);
				}
			} else {
				BunkerRateBean.setFuelType(false);
			}

			if (gasTypeCount > 0) {
				if (gasQuantity > 0) {
					BunkerRateBean.setGasType(true);
				} else {
					BunkerRateBean.setGasType(false);
				}
			} else {
				BunkerRateBean.setGasType(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return BunkerRateBean;
	}

	@Override
	public BunkerRateResultBean getPolList() throws CustomException {
		BunkerRateResultBean bunkerRateResultBean = new BunkerRateResultBean();
		List<BunkerRateResultBean> polList = new ArrayList<>();
		List<BunkerRateResultBean> surveyorList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			polList = jdbcTemplate.query(BunkerRateQueryUtil.getPolList, new BeanPropertyRowMapper<>(BunkerRateResultBean.class));

			surveyorList = jdbcTemplate.query(BunkerRateQueryUtil.getSurveyorList, new BeanPropertyRowMapper<>(BunkerRateResultBean.class));

			bunkerRateResultBean.setPolList(polList);
			bunkerRateResultBean.setSurveyorList(surveyorList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Pol List and Surveyor List", e);
		}

		return bunkerRateResultBean;
	}

	@Override
	public boolean draftApproveBunker(BunkerRateBean bunkerRateBean) {
		boolean isDraftApproved = false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			bunkerRateBean.setApproveStatus("Draft Approved");
			int iBRData = jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRate, bunkerRateBean.getPol(), bunkerRateBean.getSupplyDate(), bunkerRateBean.getSupplyToDate(),
					bunkerRateBean.getCompanyLocation(), bunkerRateBean.getApproveStatus(), bunkerRateBean.getQuotationId());

			if (iBRData > 0) {
				isDraftApproved = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isDraftApproved;

	}

	/**
	 * approve Bunker Rate to PO Bunker Supplied...
	 */
	@Override
	public BunkerRateBean approveBunker(BunkerRateBean bunkerRateBean) throws CustomException {
		BunkerRateBean bunkerRate = new BunkerRateBean();
		manageSurveyorBean objManageSurveyorBean = new manageSurveyorBean();
		boolean isSuccess = false;
		String bunkerConfNo = "";
		String combineNo = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			bunkerRateBean.setConfirmApproveStatus("Approved");
			Integer countBunQutTypeCheck=jdbcTemplate.queryForObject(BunkerRateQueryUtil.checkBunkerReqAndQuoteType, new Object[] { bunkerRateBean.getBunkerRequestNo(),bunkerRateBean.getBunkerRequestNo() }, Integer.class);
			if (countBunQutTypeCheck > 0) {
			Integer count=jdbcTemplate.queryForObject(BunkerRateQueryUtil.checkVoyageFlagCount, new Object[] { bunkerRateBean.getBunkerRequestNo() }, Integer.class);
			if (count > 0) {
			int iBRData = jdbcTemplate.update(BunkerRateQueryUtil.finalapproveBunkerRate, userDetails.getUserId(), bunkerRateBean.getConfirmApproveStatus(),
					bunkerRateBean.getQuotationId());

			if (iBRData > 0) {
				// Bunker Rate (Bunker Quotation) Detail table
				if (bunkerRateBean.getFueloil() != null) {
					if (!bunkerRateBean.getFueloil().equals("0")) {
						jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT001");
					}
				}

				if (bunkerRateBean.getGasoil() != null) {
					if (!bunkerRateBean.getGasoil().equals("0")) {
						jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT002");
					}
				}

				if (bunkerRateBean.getMiscellaneous() != null) {
					if (!bunkerRateBean.getMiscellaneous().equals("0")) {
						jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT004");
					}
				}

				if (bunkerRateBean.getFobarging() != null) {
					if (!bunkerRateBean.getFobarging().equals("0")) {
						jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT005");
					}
				}

				if (bunkerRateBean.getGobarging() != null) {
					if (!bunkerRateBean.getGobarging().equals("0")) {
						jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT006");
					}
				}

				if (bunkerRateBean.getBargingFee() != null) {
					if (!bunkerRateBean.getBargingFee().equals("0")) {
						jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT015");
					}
				}

				if (bunkerRateBean.getLsMgoRate() != null && !bunkerRateBean.getLsMgoRate().equals("0")) {
					jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT010");
				}
				if (bunkerRateBean.getFuelOilHsRate() != null && !bunkerRateBean.getFuelOilHsRate().equals("0")) {
					jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT011");
				}
				if (bunkerRateBean.getFuelOilVlsRate() != null && !bunkerRateBean.getFuelOilVlsRate().equals("0")) {
					jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT012");
				}
				if (bunkerRateBean.getFuelOilUlsRate() != null && !bunkerRateBean.getFuelOilUlsRate().equals("0")) {
					jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT019");
				}
				/*if (bunkerRateBean.getFuelOilLsRate() != null && !bunkerRateBean.getFuelOilLsRate().equals("0")) {
					jdbcTemplate.update(BunkerRateQueryUtil.approveBunkerRateDtl, "Y", bunkerRateBean.getQuotationId(), "BT009");
				}*/

			}

			String quotId = bunkerRateBean.getQuotationId().substring(0, 3);
			PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();

			// Bunker Confirm Approve
			// 'C0001','C0003','C0021'
			System.out.println("voyage : " + bunkerRateBean.getBunkerRequestNo());
			String voyageFlag = "";
			voyageFlag = jdbcTemplate.queryForObject(BunkerRateQueryUtil.getVoyageFlag, String.class, bunkerRateBean.getBunkerRequestNo());

			if ("T".equalsIgnoreCase(voyageFlag)) {
				bunkerConfNo = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genThirdBunkerConfirmId, String.class);

			} else if ("OWN_VOYAGE".equalsIgnoreCase(voyageFlag)) {
				bunkerConfNo = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genSingBunkerConfirmId, String.class);

			} else if ("C0001".equalsIgnoreCase(bunkerRateBean.getCompanyLocation())) {
				// bunkerConfNo =
				// jdbcTemplate.queryForObject(BunkerRateQueryUtil.genBunkerConfirmId,
				// String.class);
				bunkerConfNo = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genDubaiBunkerConfirmId, String.class);
			} else if ("C0003".equalsIgnoreCase(bunkerRateBean.getCompanyLocation()) || "C0028".equalsIgnoreCase(bunkerRateBean.getCompanyLocation())) {
				bunkerConfNo = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genSingBunkerConfirmId, String.class);
			} else if ("C0021".equalsIgnoreCase(bunkerRateBean.getCompanyLocation())) {
				bunkerConfNo = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genMalaysiaBunkerConfirmId, String.class);
			}

			jdbcTemplate.update(BunkerRateQueryUtil.insertBunkerConfirmApprove, bunkerConfNo, bunkerRateBean.getQuotationId(), bunkerRateBean.getBunkerRequestNo());

			// generate new purchase order No
			String purchaseOrderNo = jdbcTemplate.queryForObject(BunkerRateQueryUtil.generatePurchaseOrderId, String.class);

			String vesselName = jdbcTemplate.queryForObject(BunkerRateQueryUtil.getVesselName, String.class, bunkerRateBean.getBunkerRequestNo());

			String portName = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_PORT_NAME_WITH_APPROVED_BUNKER, String.class, new Object[] { bunkerRateBean.getPol() });

			String supplierName = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_SUPPLIER_NAME, String.class, new Object[] { bunkerRateBean.getSupplierName() });

			if (bunkerRateBean.getSurveyor() != "") {
				objManageSurveyorBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_SURVEYOR_NAME, new Object[] { bunkerRateBean.getSurveyor() },
						new BeanPropertyRowMapper<>(manageSurveyorBean.class));
			}

			bunkerRateBean.setPortName(portName);
			bunkerRateBean.setVesselName(vesselName);
			bunkerRateBean.setVendorName(supplierName);
			bunkerRateBean.setSurveyorName(objManageSurveyorBean.getName());

			// generate Combine No
			combineNo = purchaseOrderNo + "/" + bunkerConfNo + "/" + vesselName;
			bunkerRate.setCombineNo(combineNo);

			purchaseOrder = insertPOBunkerSuppliedHeaderForApproval(bunkerRateBean, bunkerConfNo, purchaseOrderNo, userDetails.getUserId());
			if (purchaseOrder.isSuccess()) {
			String acctHeadCode = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.vendorAcctHeadCode, String.class, purchaseOrder.getSupplierCode());

			String vesselAcctCode = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.vesselAcctHeadCode, String.class, purchaseOrder.getVesselId());

			List<PurchaseOrderBean> purchaseDtlList = new ArrayList<>();
			purchaseDtlList = getPurchaseOrderDetailListForApproval(bunkerRateBean);

			purchaseOrder.setPurchaseTable(purchaseDtlList);

			isSuccess = insertPOBunkerSuppliedDetailForApproval(bunkerRateBean, purchaseOrder, purchaseOrderNo, purchaseDtlList, vesselAcctCode, acctHeadCode);
			bunkerRate.setSuccess(isSuccess);
			// Send Mail
			// isSuccess = email(bunkerRateBean, objManageSurveyorBean, combineNo, purchaseOrder);
			}
			} else {
				bunkerRate.setSuccess(false);
			}
			} else {
				bunkerRate.setSuccess(false);
			}
			


		} catch (Exception e) {
			e.printStackTrace();
			bunkerRate.setSuccess(false);
		}

		return bunkerRate;
	}

	/**
	 * insert PO Bunker Supplied Header
	 * 
	 * @param bunkerRateBean
	 * @param genBunkerConId
	 * @param genPurchaseOrderId
	 * @param userId
	 * @return
	 */
	private PurchaseOrderBean insertPOBunkerSuppliedHeaderForApproval(BunkerRateBean bunkerRateBean, String genBunkerConId, String genPurchaseOrderId, String approvedBy) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		Calendar calendar = Calendar.getInstance();
		String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
		String year = String.valueOf(calendar.get(Calendar.YEAR));
		String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
		String ledgerDate = month + "/" + day + "/" + year;
		boolean truth = false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			purchaseOrder = jdbcTemplate.queryForObject(BunkerRateQueryUtil.getBunkerReqDtl, new Object[] { bunkerRateBean.getBunkerRequestNo(), genBunkerConId },
					new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			purchaseOrder.setBunkerConf(genBunkerConId);
			purchaseOrder.setRequestNo(bunkerRateBean.getBunkerRequestNo());

			purchaseOrder = jdbcTemplate.queryForObject(BunkerRateQueryUtil.getBunkerReqDtl, new Object[] { bunkerRateBean.getBunkerRequestNo(), genBunkerConId },
					new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			purchaseOrder.setBunkerConf(genBunkerConId);
			purchaseOrder.setRequestNo(bunkerRateBean.getBunkerRequestNo());

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(BunkerRateQueryUtil.getSupplierDtl, new Object[] { bunkerRateBean.getQuotationId() });

			for (Map row1 : rows2) {
				purchaseOrder.setSupplierName((String) row1.get("VENDOR_NAME"));
				purchaseOrder.setSupplierCode((String) row1.get("VENDOR_CODE"));
				String address = (String) row1.get("VENDOR_ADDRESS");
				String address1 = (String) row1.get("VENDOR_ADDRESS1");

				if (address != null & address1 != null) {
					purchaseOrder.setAddress(address + " , " + address1);
				} else if (address != null) {
					purchaseOrder.setAddress(address);
				} else if (address1 != null) {
					purchaseOrder.setAddress(address1);
				} else {
					purchaseOrder.setAddress("-");
				}

				purchaseOrder.setCurrencyCode((String) row1.get("VENDOR_CURR_CODE"));
				purchaseOrder.setExgRate(Double.parseDouble(row1.get("VENDOR_EXG_RATE").toString()));
				purchaseOrder.setTelephoneNo((String) row1.get("VENDOR_CONTACT_TEL_NUM"));
				purchaseOrder.setFaxNo((String) row1.get("VENDOR_CONTACT_FAX_NUM"));
				purchaseOrder.setContactPerson((String) row1.get("VENDOR_CONTACT_PERSON"));
			}
			
			//Inlcuded logic to pick Exchange rate based on the date - Akhil advise 
	        LocalDate currentDate = LocalDate.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        String formattedDate = currentDate.format(formatter);
	        Double exchangeRate = commonUtilityDAO.getDatebasedExchangeRate(purchaseOrder.getCurrencyCode(), formattedDate);
	        purchaseOrder.setExgRate(exchangeRate);
			//Inlcuded logic to pick Exchange rate based on the date - Akhil advise
			String createdBy  = jdbcTemplate.queryForObject(BunkerRateQueryUtil.getBunkerRateCreatedBy,new Object[]{bunkerRateBean.getQuotationId()},String.class);;

			int iPOHdr = jdbcTemplate.update(BunkerRateQueryUtil.insertPOBunkerSupplied, genPurchaseOrderId, null, purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
					purchaseOrder.getPort(), purchaseOrder.getRequestNo(), createdBy, purchaseOrder.getSupplierCode(), bunkerRateBean.getSupplyDate(),
					bunkerRateBean.getSupplyToDate(), purchaseOrder.getExgRate(), purchaseOrder.getContactPerson(), purchaseOrder.getTelephoneNo(), purchaseOrder.getFaxNo(),
					purchaseOrder.getBunkerConf(), purchaseOrder.getCompanyCode(), bunkerRateBean.getQdate());

			if (iPOHdr > 0) {
				String journalVoucherNo = generateJournalNumber(purchaseOrder.getCompanyCode());
				String refernceNo = getRefernceNo(purchaseOrder.getCompanyCode(), journalVoucherNo);
				System.out.println(":journalVoucherNo:::::::" + journalVoucherNo);
				purchaseOrder.setJournalVoucherNo(journalVoucherNo);
			//	String createdBy  = jdbcTemplate.queryForObject(BunkerRateQueryUtil.getBunkerRateCreatedBy,new Object[]{bunkerRateBean.getQuotationId()},String.class);;
				
				//jdbcTemplate.update(BunkerRateQueryUtil.insertJVHdr, purchaseOrder.getJournalVoucherNo(), genPurchaseOrderId, purchaseOrder.getCompanyCode(), userId, refernceNo);
				jdbcTemplate.update(BunkerRateQueryUtil.insertJVHdr_New, purchaseOrder.getJournalVoucherNo(), genPurchaseOrderId, purchaseOrder.getCompanyCode(),createdBy, approvedBy, refernceNo);
				purchaseOrder.setSuccess(true);
			}
			purchaseOrder.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Purchase Order Header Detail ", e);
			purchaseOrder.setSuccess(false);
		} catch (CustomException e) {
			e.printStackTrace();
			purchaseOrder.setSuccess(false);
		}
		return purchaseOrder;
	}

	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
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
		} catch (Exception e) {
			e.printStackTrace();
		}
		return refno;
	}

	/**
	 * generate Journal Voucher No
	 * 
	 * @param purchaseOrder
	 * @return
	 */
	public String generateJournalNumber(String sCompanyCode) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName + "MJV";
				sJVYear = sLocnName + "MJV" + sCurrentYear;
				sJVstartingNo = sLocnName + "MJV" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + sCurrentYear + "00001";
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

	/**
	 * get Purchase Order Detail List
	 * 
	 * @param bunkerRateBean
	 * @return
	 */
	private List<PurchaseOrderBean> getPurchaseOrderDetailListForApproval(BunkerRateBean bunkerRateBean) {
		List<PurchaseOrderBean> dtlDataList = new ArrayList<>();
		PurchaseOrderBean purchaseOrder1 = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRateQueryUtil.getpurchaseDtl, new Object[] { bunkerRateBean.getQuotationId() });

			String bunkerTypeid = null;
			double setFOquanty = 0, setGOquanty = 0, qty = 0, price = 0, total = 0, supplyQty = 0;

			for (Map row3 : rows) {
				purchaseOrder1 = new PurchaseOrderBean();
				bunkerTypeid = (String) row3.get("BUNKER_TYPE_ID");
				purchaseOrder1.setBunkerId(bunkerTypeid);
				purchaseOrder1.setTypeOfFuel((String) row3.get("bunker_desc"));
				purchaseOrder1.setGrade((String) row3.get("Grade_req"));

				if ("L".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setGrade("LUMP SUM");
				} else if ("P".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setGrade("PMT");
				} else {
					purchaseOrder1.setGrade(purchaseOrder1.getGrade());
				}
				purchaseOrder1.setGradeType(purchaseOrder1.getGrade());

				qty = Double.parseDouble(checkNullBoolean(String.valueOf(row3.get("quantity"))));
				price = Double.parseDouble(checkNullBoolean(String.valueOf(row3.get("rate_local_cur"))));
				total = qty * price;

				if ("BT001".equals(bunkerTypeid)) {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					total = qty * price;
					purchaseOrder1.setTotalBunkerValue(total);
					setFOquanty = qty;
				} else if ("BT002".equals(bunkerTypeid)) {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					total = qty * price;
					purchaseOrder1.setTotalBunkerValue(total);
					setGOquanty = qty;
				} else if ("BT004".equals(bunkerTypeid)) {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					total = qty * price;
					purchaseOrder1.setTotalBunkerValue(total);
					setGOquanty = qty;
				} else if ("BT005".equals(bunkerTypeid) && "PMT".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setQtyReq(setFOquanty);
					purchaseOrder1.setPrice(price);
					total = setFOquanty * price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else if ("BT006".equals(bunkerTypeid) && "PMT".equals(purchaseOrder1.getGrade())) {
					purchaseOrder1.setQtyReq(setGOquanty);
					purchaseOrder1.setPrice(price);
					total = setGOquanty * price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else if ("BT005".equals(bunkerTypeid) && ("LUMSUM".equals(purchaseOrder1.getGrade()) || "LUMP SUM".equals(purchaseOrder1.getGrade()))) {
					purchaseOrder1.setQtyReq(0);
					purchaseOrder1.setPrice(price);
					total = price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else if ("BT006".equals(bunkerTypeid) && ("LUMSUM".equals(purchaseOrder1.getGrade()) || "LUMP SUM".equals(purchaseOrder1.getGrade()))) {
					purchaseOrder1.setQtyReq(0);
					purchaseOrder1.setPrice(price);
					total = price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else if ("BT015".equals(bunkerTypeid) && ("LUMSUM".equals(purchaseOrder1.getGrade()) || "LUMP SUM".equals(purchaseOrder1.getGrade()))) {
					purchaseOrder1.setQtyReq(0);
					purchaseOrder1.setPrice(price);
					total = price;
					purchaseOrder1.setTotalBunkerValue(total);
				} else {
					purchaseOrder1.setQtyReq(qty);
					purchaseOrder1.setPrice(price);
					purchaseOrder1.setTotalBunkerValue(total);
				}

				purchaseOrder1.setSupplyQty(supplyQty + qty);
				dtlDataList.add(purchaseOrder1);
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Purchase Order Detail list", e);
		}
		return dtlDataList;
	}

	public String checkNullBoolean(String value) {
		try {
			value = value == null || value.equalsIgnoreCase("null") || value.isEmpty() ? "0" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	/**
	 * 
	 * insert PO Bunker Supplied Detail
	 * 
	 * @param bunkerRateBean
	 * @param purchaseOrder
	 * @param genPurchaseOrderId
	 * @param purchaseDtlList
	 * @param vesselAcctCode
	 * @param acctHeadCode
	 * @return
	 */
	private boolean insertPOBunkerSuppliedDetailForApproval(BunkerRateBean bunkerRateBean, PurchaseOrderBean purchaseOrder, String genPurchaseOrderId,
			List<PurchaseOrderBean> purchaseDtlList, String vesselAcctCode, String acctHeadCode) {
		boolean isSuccess = false;
		double totalSupplyQtyAmt = 0;
		double setTotalDtl = 0.0;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			DecimalFormat df = new DecimalFormat("#.0000");
			DecimalFormat dfl = new DecimalFormat("#.00");
			double tempExRate = 3.6725;
			Iterator ite = purchaseDtlList.iterator();
			int slno = 0;
			String vendorName = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.vendorName, String.class, purchaseOrder.getSupplierCode());

			String gfsvendorAcctHeadCode = "VGLO0005";
			while (ite.hasNext()) {

				PurchaseOrderBean purchaseOrder2 = (PurchaseOrderBean) ite.next();
				String genPOSupplierCode = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genPOSupplierId, String.class);

				jdbcTemplate.update(BunkerRateQueryUtil.insertpoBunkerDtl, genPurchaseOrderId.trim(), purchaseOrder2.getBunkerId(), purchaseOrder2.getQtyReq(),0,
						Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
						Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder2.getGrade(), genPOSupplierCode);

				if (purchaseOrder2.getBunkerId().matches("BT001|BT005|BT011")) { // Fuel
																						// Oil

					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH,
							purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
							purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG,purchaseOrder.getVesselId(),// acctHeadCode,
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(dfl.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

					totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, acctHeadCode, // acctHeadCode,
								0, Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
								++slno, purchaseOrder.getCompanyCode(),0,
								Double.parseDouble(
										dfl.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));

					jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, 1);

				} else if (purchaseOrder2.getBunkerId().matches("BT012")) { // low sulphur Fuel
					// Oil

					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
							purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
							purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

					totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

					
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, acctHeadCode, // acctHeadCode,
								0, Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
								++slno, purchaseOrder.getCompanyCode(),0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
					
						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, 1);

				} else if (purchaseOrder2.getBunkerId().matches("BT019")) { // low sulphur Fuel
					// Oil

					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
							purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
							purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

					totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, acctHeadCode, // acctHeadCode,
								0, Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
								++slno, purchaseOrder.getCompanyCode(),0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
					jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, 1);

				} else if (purchaseOrder2.getBunkerId().matches("BT002|BT006")) {
					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH,
							purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
							purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(), Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

					totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();
					
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, acctHeadCode, // acctHeadCode,
								0, Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
								++slno, purchaseOrder.getCompanyCode(),0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
					
					jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, 2);
				} else if (purchaseOrder2.getBunkerId().matches("BT010")) {
					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.LOW_SULPHUR_GAS_OIL_PURCHASE_ORDER_AH,
							purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
							purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(), Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

					totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();
					
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, acctHeadCode, // acctHeadCode,
								0, Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
								++slno, purchaseOrder.getCompanyCode(),0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
					
					jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_GAS_OIL_PURCHASE_ORDER_AH, 2);
				}else if (purchaseOrder2.getBunkerId().matches("BT004")) {
					String bunkerTypeID = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_other_bunker_types_RATE, String.class, bunkerRateBean.getQuotationId());
					if (bunkerTypeID.contains("BT012")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
						
						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, 2);
					} else if (bunkerTypeID.contains("BT019")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
						
						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, 2);
					} else if (bunkerTypeID.contains("BT002") || bunkerTypeID.contains("BT010")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
						
						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, 2);
					} else if (bunkerTypeID.contains("BT001") || bunkerTypeID.contains("BT011")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
						
						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, 2);
						
					}
				} else if (purchaseOrder2.getBunkerId().matches("BT015")) { //Barging Fee
					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.BARGING_TYPE_PURCHASE_ORDER_AH,
							purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
							purchaseOrder.getVesselId(), "", AccountsConstants.BARGING_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

					totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

					
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
								Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
								acctHeadCode, // acctHeadCode,
								0, Double.parseDouble(
										df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
								++slno, purchaseOrder.getCompanyCode());
					
					jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
							Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
							purchaseOrder2.getQtyReq(), AccountsConstants.BARGING_TYPE_PURCHASE_ORDER_SG, AccountsConstants.BARGING_TYPE_PURCHASE_ORDER_AH, 2);
			} else if (purchaseOrder2.getBunkerId().matches("BT013")) {
					String bunkerTypeID = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_other_bunker_types_RATE, String.class, bunkerRateBean.getQuotationId());
					if (bunkerTypeID.contains("BT012")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));

						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, 2);
					} else if (bunkerTypeID.contains("BT019")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));

						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, 2);
					} else if (bunkerTypeID.contains("BT002") || bunkerTypeID.contains("BT010")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();
						
							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
						
						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, 2);
					} else if (bunkerTypeID.contains("BT001") || bunkerTypeID.contains("BT011")) {
						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH,
								purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())), 0, genPurchaseOrderId, "", purchaseOrder.getVoyage(),
								purchaseOrder.getVesselId(), "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, purchaseOrder.getVesselId(),//acctHeadCode,
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), 0, ++slno, purchaseOrder.getCompanyCode(),Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * tempExRate)), 0);

						totalSupplyQtyAmt = totalSupplyQtyAmt + purchaseOrder2.getTotalBunkerValue();

							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, purchaseOrder.getJournalVoucherNo(), AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
									purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), 0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
									genPurchaseOrderId, "", purchaseOrder.getVoyage(), purchaseOrder.getVesselId(), "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
									acctHeadCode, // acctHeadCode,
									0, Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */purchaseOrder2.getTotalBunkerValue())),
									++slno, purchaseOrder.getCompanyCode(),0,
									Double.parseDouble(
											df.format(/* totalSupplyQtyAmt */ purchaseOrder2.getTotalBunkerValue() * tempExRate)));
						
						jdbcTemplate.update(BunkerRateQueryUtil.insertVoyageVesselQuantity, purchaseOrder.getJournalVoucherNo(), purchaseOrder.getVoyage(), purchaseOrder.getVesselId(),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue() * purchaseOrder.getExgRate())),
								Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue())), purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
								purchaseOrder2.getQtyReq(), AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, 2);
						
					}
				}
				isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
			//LOGGER.error("Error in Insert Purchase Order Detail list", e);
		}
		return isSuccess;
	}

	/**
	 * send email once approved the bunker rate..
	 * 
	 * @param bunkerRateBean
	 * @param objManageSurveyorBean
	 * @param combineNo
	 * @param objPurchaseOrder
	 * @return
	 * @throws Exception
	 */
	public boolean email(BunkerRateBean bunkerRateBean, manageSurveyorBean objManageSurveyorBean, String combineNo, PurchaseOrderBean objPurchaseOrder) throws Exception {
		boolean isSuccess = false;
		double suppliedQty = 0;
		int iCount = 1;
		String gradeType = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

			Email email = new Email();
//			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = objManageSurveyorBean.getEmailId();
			String[] toMailAddress = getMailIdSeparate(toMailIds);
//			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);
			String toCCMailIds = "appsupport@marsaocean.com";
			String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + CommonUtil.returnEmptyForNull(objManageSurveyorBean.getContactperson()) + ",</div>Good day<br><br>");
			sb.append("<div style=\"width:100%\">Please be informed, we appoint " + "<b>" + CommonUtil.returnEmptyForNull(bunkerRateBean.getSurveyorName()) + "</b>"
					+ " as the bunker quantity surveyor as per below details</div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">S/NO</th>" + "<th style=\"padding: 10px; background-color: #19a9d5;\">VESSEL NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">ETA</th>" + "<th style=\"padding: 10px; background-color: #19a9d5;\">TYPE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">QUANTITY</th>" + "<th style=\"padding: 10px; background-color: #19a9d5;\">SUPPLIER</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">MODE OF SUPPLY</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">REMARKS</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			for (PurchaseOrderBean objBean : objPurchaseOrder.getPurchaseTable()) {
				suppliedQty = objBean.getQtyReq();

				gradeType = objBean.getGrade();

				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + iCount + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + bunkerRateBean.getVesselName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + CommonUtil.returnEmptyForNull(bunkerRateBean.getSupplyDate()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + CommonUtil.returnEmptyForNull(gradeType) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + suppliedQty + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + bunkerRateBean.getVendorName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + "By Barge" + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + CommonUtil.returnEmptyForNull(bunkerRateBean.getRemarks()) + "</td>";

				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;
				iCount++;
			}
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:15px 0 0 0;font-size: 10.0pt;color:#000;\">Please confirm your surveyor’s attendance...</p>");
			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "<br>"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName())
					+ "</p>");
			sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress())
					+ "</p>");
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "<br>F: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");

			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(bunkerRateBean.getVesselName()) + " - Bunker Quantity Survey");

			 MailUtility.sendMail(email, path);
			isSuccess = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Email Sent", e);
		}

		return isSuccess;
	}

	/**
	 * Get Comma Separated Mail Id's
	 * 
	 * @param emailids1
	 * @return
	 */
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	@Override
	public BunkerRateResultBean getBunkerConfirmList() {
		BunkerRateResultBean objBunkerRateResultBean = new BunkerRateResultBean();
		BunkerRateBean bunkerRate = new BunkerRateBean();
		List<BunkerRateBean> bunkerRateList = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String companyCode = userDetail.getCompanyCode();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!userDetail.getUserId().equalsIgnoreCase("E006") && !userDetail.getUserId().equalsIgnoreCase("E411") && !userDetail.getUserId().equalsIgnoreCase("E412")) {

				bunkerRateList = jdbcTemplate.query(BunkerRateQueryUtil.GET_BUNKER_CONFIRM_LIST, new BeanPropertyRowMapper<>(BunkerRateBean.class));
			} else {
				bunkerRateList = jdbcTemplate.query(BunkerRateQueryUtil.GET_BUNKER_CONFIRM_LIST_WITHOUT_TB_VOY, new BeanPropertyRowMapper<>(BunkerRateBean.class));
			}

			bunkerRate.setBunkerConfirmList(bunkerRateList);

			/*
			 * for (BunkerRateBean brBean : bunkerRate.getBunkerConfirmList()) {
			 * getBunkerTypeRate(brBean); }
			 */
			objBunkerRateResultBean.setObjBunkerRate(bunkerRate);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Bunker Confirm List", e);
		}

		return objBunkerRateResultBean;
	}

	private void getBunkerTypeRate(BunkerRateBean bunkerRate) {
		ArrayList<String> bTypeList = new ArrayList<>();
		ArrayList bTypeRateList = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			bTypeList.add("BT001");
			bTypeList.add("BT002");
			bTypeList.add("BT010");
			bTypeList.add("BT012");
			bTypeList.add("BT019");

			for (int k = 0; k < bTypeList.size(); k++) {

				BigDecimal btRate = null;
				List<Map<String, Object>> row = jdbcTemplate.queryForList(BunkerRateQueryUtil.GET_BUNKER_TYPE_RATE_LIST,
						new Object[] { bunkerRate.getQuotationId(), bTypeList.get(k).toString() });
				for (Map<String, Object> rows : row) {
					String btName = rows.get("bunkerTypeName").toString();

					if (btName.equalsIgnoreCase("Fuel Oil (HS)")) {
						btRate = (BigDecimal) rows.get("bunkerTypeRate");
						bTypeRateList.add(btRate.doubleValue());
					} else{
						bTypeRateList.add(0.0);
					} 
					if (rows.get("bunkerTypeName").toString().equalsIgnoreCase("Gas Oil")) {
						btRate = (BigDecimal) rows.get("bunkerTypeRate");
						bTypeRateList.add(btRate.doubleValue());
					} else{
						bTypeRateList.add(0.0);
					} 
					if (bTypeList.get(k).toString().equals("BT010")) {
						btRate = (BigDecimal) rows.get("bunkerTypeRate");
						bTypeRateList.add(btRate.doubleValue());
					} else{
						bTypeRateList.add(0.0);
					} 
					if (bTypeList.get(k).toString().equals("BT012")) {
						btRate = (BigDecimal) rows.get("bunkerTypeRate");
						bTypeRateList.add(btRate.doubleValue());
					} else{
						bTypeRateList.add(0.0);
					}
					if (bTypeList.get(k).toString().equals("BT019")) {
						btRate = (BigDecimal) rows.get("bunkerTypeRate");
						bTypeRateList.add(btRate.doubleValue());
					} else{
						bTypeRateList.add(0.0);
					}
					
				}
			}
			bunkerRate.setBunkerRateList(bTypeRateList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Bunker Confirm List", e);
		}
	}

	@Override
	public BunkerRateBean printBunkerConfirmation(String bunkerRequestNo, String quotationId) {
		BunkerRateBean objBunkerRateBean = new BunkerRateBean();
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String bunkerConfirmId = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_BUNKER_CONFIRM_REF_NO, new Object[] { quotationId, bunkerRequestNo }, String.class);
			objBunkerRateBean = getBunkerConfirmationListForPrint(bunkerConfirmId, quotationId);
			objBunkerRateBean.setBunkerRequestNo(bunkerRequestNo);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in print Bunker Confirmation", e);
		}
		return objBunkerRateBean;
	}

	private BunkerRateBean getBunkerConfirmationListForPrint(String bunkerConfirmId, String quotationId) {
		BunkerRateBean objBunkerRateBean = new BunkerRateBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objBunkerRateBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_BUNKER_CONFIRM_APPROVED_LIST_FOR_PRINT, new Object[] { bunkerConfirmId, quotationId },
					new BeanPropertyRowMapper<>(BunkerRateBean.class));

			Map<String, Object> locationList = jdbcTemplate.queryForMap(BunkerRateQueryUtil.GET_LOCATION_NAME, new Object[] { objBunkerRateBean.getCompanyLocation() });

			objBunkerRateBean.setCompanyLocation(String.valueOf(locationList.get("location")));
			objBunkerRateBean.setCompanyaddr(String.valueOf(locationList.get("Address")));
			objBunkerRateBean.setCompanyphno(String.valueOf(locationList.get("ph_no")));
			objBunkerRateBean.setCompanymail(String.valueOf(locationList.get("email")));
			objBunkerRateBean.setCompanyfaxno(String.valueOf(locationList.get("Fax_no")));
			getBunkerConfirmationDtlForPrint(objBunkerRateBean, quotationId);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in printBunkerConfirmation", e);
		}
		return objBunkerRateBean;
	}

	private void getBunkerConfirmationDtlForPrint(BunkerRateBean objBunkerRateBean, String quotationId) {
		try {
			BunkerRateBean objRateBean = null;
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			double grandTotal = 0.0;
			double Total = 0.0;
			List<BunkerRateBean> bunkerconfirmdtllsit = new ArrayList<>();
			DecimalFormat dc = (DecimalFormat) NumberFormat.getCurrencyInstance();
			dc.setMaximumFractionDigits(2);
			dc.setPositivePrefix("$ ");
			dc.setNegativePrefix("$ -");
			String bunkertypeid = null, bargingtypeandgrade = null;
			double setFOquanty = 0, setGOquanty = 0;
			double price = 0, qty = 0;
			List<Map<String, Object>> listValues = jdbcTemplate.queryForList(BunkerRateQueryUtil.GET_BUNKER_CONFIRM_DTL_LIST_FOR_PRINT, new Object[] { quotationId });
			if (listValues.size() > 0) {
				for (Map<String, Object> rowValues : listValues) {
					objRateBean = new BunkerRateBean();
					Total = 0.0;
					bunkertypeid = String.valueOf(rowValues.get("bunkerTypeId"));
					objRateBean.setBunkerTypeName(String.valueOf(rowValues.get("bunkerTypeName")));
					bargingtypeandgrade = CommonUtil.returnEmptyForNull(String.valueOf(rowValues.get("grade")));
					if ("L".equals(bargingtypeandgrade)) {
						objRateBean.setGrade("LUMP SUM");
					} else if ("P".equals(bargingtypeandgrade)) {
						objRateBean.setGrade("PMT");
					} else {
						objRateBean.setGrade(bargingtypeandgrade);
					}
					qty = Double.parseDouble(String.valueOf(rowValues.get("quantity")));
					price = Double.parseDouble(String.valueOf(rowValues.get("bunkerTypeRate")));
					if ("BT001".equals(bunkertypeid)) {
						objRateBean.setQuantity(qty);
						objRateBean.setBunkerTypeRate(price);
						Total = Double.parseDouble(String.valueOf(rowValues.get("total")));
						objRateBean.setTotalRate(dc.format(Total));

						setFOquanty = qty;
					} else if ("BT002".equals(bunkertypeid)) {
						objRateBean.setQuantity(qty);
						objRateBean.setBunkerTypeRate(price);
						Total = Double.parseDouble(String.valueOf(rowValues.get("total")));
						objRateBean.setTotalRate(dc.format(Total));
						setGOquanty = qty;
					} else if ("BT005".equals(bunkertypeid) && "P".equals(bargingtypeandgrade)) {
						objRateBean.setQuantity(setFOquanty);
						objRateBean.setBunkerTypeRate(price);
						Total = setFOquanty * price;
						objRateBean.setTotalRate(dc.format(Total));

					} else if ("BT006".equals(bunkertypeid) && "P".equals(bargingtypeandgrade)) {
						objRateBean.setQuantity(setGOquanty);
						objRateBean.setBunkerTypeRate(price);
						Total = setGOquanty * price;
						objRateBean.setTotalRate(dc.format(Total));
					} else if ("BT005".equals(bunkertypeid) && "L".equals(bargingtypeandgrade)) {
						objRateBean.setQuantity(0);
						objRateBean.setBunkerTypeRate(0.0);
						Total = price;
						objRateBean.setTotalRate(dc.format(Total));
					} else if ("BT006".equals(bunkertypeid) && "L".equals(bargingtypeandgrade)) {
						objRateBean.setQuantity(0);
						objRateBean.setBunkerTypeRate(0.0);
						Total = price;

						objRateBean.setTotalRate(dc.format(Total));
					} else if ("BT015".equals(bunkertypeid) && "L".equals(bargingtypeandgrade)) {
						objRateBean.setQuantity(0);
						objRateBean.setBunkerTypeRate(0.0);
						Total = price;

						objRateBean.setTotalRate(dc.format(Total));
					} else if (bunkertypeid.matches("BT010|BT011|BT012|BT019")) {
						objRateBean.setQuantity(qty);
						objRateBean.setBunkerTypeRate(price);
						Total = Double.parseDouble(String.valueOf(rowValues.get("total")));
						objRateBean.setTotalRate(dc.format(Total));
					} else if ("BT004".equals(bunkertypeid)) {
						objRateBean.setQuantity(qty);
						objRateBean.setBunkerTypeRate(price);
						Total = price;
						objRateBean.setTotalRate(dc.format(Total));
					} 
					grandTotal += Total;
					bunkerconfirmdtllsit.add(objRateBean);
				}
				objBunkerRateBean.setBunkerConfirmList(bunkerconfirmdtllsit);
				objBunkerRateBean.setGrandTotal(dc.format(grandTotal));

				System.out.println(":GRAND:tOTAL:::::::::" + objBunkerRateBean.getGrandTotal());
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getBunkerConfirmationDtlForPrint", e);
		}

	}

	@Override
	public BunkerRateBean getBunkerRequestDetails(String bunkerRequestNo) {
		BunkerRateBean objBean = new BunkerRateBean();
		BunkerRateBean objBeanQuantity = new BunkerRateBean();
		List<SurveyorReportEntryDetailBean> bunkerConfDtls = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			objBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_BUNKER_REQUEST_DETAIL_LIST, new BeanPropertyRowMapper<>(BunkerRateBean.class),
					new Object[] { bunkerRequestNo });

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(BunkerRateQueryUtil.GET_BUNKER_REQUEST_DETAIL_QUANTITY, new Object[] { bunkerRequestNo });
			for (Map row1 : rows1) {
				objBean.setFueloilReq(Double.parseDouble(row1.get("fueloilReq").toString()));
				objBean.setGasoilReq(Double.parseDouble(row1.get("gasoilReq").toString()));
				objBean.setLsMgoReq(Double.parseDouble(row1.get("lsMgoReq").toString()));
				objBean.setFuelOilVlsReq(Double.parseDouble(row1.get("fuelOilVlsReq").toString()));
				objBean.setFuelOilUlsReq(Double.parseDouble(row1.get("fuelOilUlsReq").toString()));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Arranged Bunker Conf List", e);
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public BunkerRateResultBean sendMailToBunkerSupplier(String bunkerConfRefNo, ServletContext context) throws Exception {
		BunkerRateResultBean objResultBean = new BunkerRateResultBean();
		Connection conn = null;
		BunkerRateBean objBunkerRateBean = null;
		PurchaseOrderBean objPOBean = null;
		boolean isSuccess = false;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// jrxml - start
			String contextPath = getAbsoluteFilePath(JasperConstants.BUNKER_CONF_JASPER_REPORT);
			String logoImage = context.getRealPath(JasperConstants.LOGO_IMAGE_PATH);
			String logoImageDubai = context.getRealPath(JasperConstants.LOGO_IMAGE_DUBAI_PATH);
			String logoImageAmerica = context.getRealPath(JasperConstants.LOGO_IMAGE_AMERICA_PATH);
			String logoImageSingapore = context.getRealPath(JasperConstants.LOGO_IMAGE_SINGAPORE_PATH);
			String logoImageMumbai = context.getRealPath(JasperConstants.LOGO_IMAGE_MUMBAI_PATH);

			String signImage = context.getRealPath(JasperConstants.RAMESH_SIGN_IMAGE_PATH);
			String pdfFile = context.getRealPath(JasperConstants.TEMPDOC_PATH);
			System.out.println("Images" + logoImage);

			conn = dataSource.getConnection();

			// print jrxml - end

			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
			objBunkerRateBean = new BunkerRateBean();
			objPOBean = new PurchaseOrderBean();
			objBunkerRateBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_BUNKERCONF_SUPPLY_DETAILS_FOR_MAIL, new Object[] { bunkerConfRefNo },
					new BeanPropertyRowMapper<>(BunkerRateBean.class));

			List<PurchaseOrderBean> purchaseDtlList = new ArrayList<>();

			purchaseDtlList = jdbcTemplate.query(BunkerRateQueryUtil.GET_BUNKERCONF_PO_SUPPLY_DETAILS_FOR_MAIL, new Object[] { bunkerConfRefNo },
					new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

			if (pdfFile != null) {
				File file = new File(pdfFile + JasperConstants.BUNKER_CONF_PDF + bunkerConfRefNo + "_" + objBunkerRateBean.getVesselName() + ".pdf");
				if (file.createNewFile()) {

				} else {
					file.delete();
				}
			}
			System.out.println("PdfFile::::::::::" + pdfFile);
			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = objBunkerRateBean.getVendorEmail();
 			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);
			if ("C0003".equalsIgnoreCase(objBunkerRateBean.getCompanyCode())) {
				String[] ccEmailAddress = getMailIdSeparate("appsupport@marsaocean.com");
				email.setCcEmailAddress(ccEmailAddress);
			} else {
				String[] ccEmailAddress = getMailIdSeparate("appsupport@marsaocean.com");
				email.setCcEmailAddress(ccEmailAddress);
			}

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("Dear " + CommonUtil.returnEmptyForNull(objBunkerRateBean.getVendorContPerson()) + ",\n\nGood day\n\n");
			sb.append("Pls find attached our formal nomination:\n\n");
			sb.append("Date of Nomination : " + objBunkerRateBean.getQdate() + "\n");
			sb.append("Vessel: " + objBunkerRateBean.getVesselName() + "\n");
			sb.append("Supply date : " + objBunkerRateBean.getSupplyDate() + " - " + objBunkerRateBean.getSupplyToDate()  + "\n");
			sb.append("Port : " + objBunkerRateBean.getPol()  + "\n\n");

			String divTag = "";
			for (PurchaseOrderBean objBean : purchaseDtlList) {
				String sDivHtml = "";

				sDivHtml += objBean.getTypeOfFuel() + "\n";
				sDivHtml += "Quantity (in mt) : " + objBean.getSupplyQty() + "\n";
				sDivHtml += "Price: $ " + objBean.getPrice() + "\n\n";
							
				/*
				 * if (objBean.getTypeOfFuel().contains("Fuel Oil")) { //
				 * sDivHtml += objBean.getTypeOfFuel() + " :\n\n"; //sDivHtml +=
				 * "Grade : " + objBean.getGrade() + "\n"; sDivHtml +=
				 * "Fuel Quantity (MT) : " + objBean.getSupplyQty() + "\n";
				 * sDivHtml += "Price: $ " + objBean.getPrice() + "\n"; sDivHtml
				 * += "Supply date : " + objBunkerRateBean.getSupplyDate() +
				 * " - " + objBunkerRateBean.getSupplyToDate() + "\n"; sDivHtml
				 * += "Port : " + objBunkerRateBean.getPol() + "\n\n"; } else if
				 * (objBean.getTypeOfFuel().contains("Gas Oil")) { // sDivHtml
				 * += objBean.getTypeOfFuel() + " :\n\n"; //sDivHtml +=
				 * "Grade : " +
				 * CommonUtil.returnEmptyForNull(objBean.getGrade()) + "\n";
				 * sDivHtml += "Gas Quantity (MT) : " + objBean.getSupplyQty() +
				 * "\n"; sDivHtml += "Price: $ " + objBean.getPrice() + "\n";
				 * sDivHtml += "Supply date : " +
				 * objBunkerRateBean.getSupplyDate() + " - " +
				 * objBunkerRateBean.getSupplyToDate() + "\n"; sDivHtml +=
				 * "Port : " + objBunkerRateBean.getPol() + "\n\n"; } else { //
				 * sDivHtml += //
				 * CommonUtil.returnEmptyForNull(objBean.getTypeOfFuel()) + //
				 * " :\n\n"; //sDivHtml += "Grade : " +
				 * CommonUtil.returnEmptyForNull(objBean.getGrade()) + "\n";
				 * sDivHtml += "Quantity (MT) : " + objBean.getSupplyQty() +
				 * "\n"; sDivHtml += "Price: $ " + objBean.getPrice() + "\n";
				 * sDivHtml += "Supply date : " +
				 * objBunkerRateBean.getSupplyDate() + " - " +
				 * objBunkerRateBean.getSupplyToDate() + "\n"; sDivHtml +=
				 * "Port : " + objBunkerRateBean.getPol() + "\n\n"; }
				 */

				// sDivHtml += "";

				divTag = divTag + sDivHtml;
			}
			sb.append(divTag);

			sb.append("Best Regards" + "\n");

			if ("E411".equalsIgnoreCase(userDetail.getUserId())) { // JYRELL
				// if ("M001".equalsIgnoreCase(userDetail.getUserId())) {
				sb.append(CommonUtil.returnEmptyForNull("Administrator") + "\n" + CommonUtil.returnEmptyForNull("Deputy Manager - Commercial") + "\n\n");
				sb.append(CommonUtil.returnEmptyForNull("Marsa Liner Shipping LLC") + "\n");
				sb.append(CommonUtil.returnEmptyForNull("Building No.4, Third Floor, Bay square, Business Bay ") + "\nDubai - UAE\n");
				sb.append("Landline: " + CommonUtil.returnEmptyForNull("+971 4 2105 105 (Ext: 221)") + "\nDirect : " + CommonUtil.returnEmptyForNull("+971 4 2105 221") + "\nFax: "
						+ CommonUtil.returnEmptyForNull("+971 4 2105 106") + "\nMobile: " + CommonUtil.returnEmptyForNull("+97150 6580645") + "\nEmail: "
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

			} else if ("E412".equalsIgnoreCase(userDetail.getUserId())) { // Karthick
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n");
				sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\nF: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
						+ "\nEmail: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));
			} else if ("E006".equalsIgnoreCase(userDetail.getUserId())) { // RAMESH
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n");
				sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\nF: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
						+ "\nEmail: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));
			} else if ("E422".equalsIgnoreCase(userDetail.getUserId())) { // SURYA
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n");
				sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\nF: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
						+ "\nEmail: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId())); // JAWAHAR

			} else {
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n");
				sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n");
				sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\nF: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
						+ "\nEmail: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));
			}

			email.setBodyText(sb.toString());
			email.setSubject("Bunker Confirmation - " + objBunkerRateBean.getVesselName());

			Map<String, Object> parameters = new HashMap<>();
			parameters.put("pBunkRequestNo", objBunkerRateBean.getBunkerRequestNo());
			parameters.put("pBunkQuotNo", objBunkerRateBean.getQuotationId());
			if ("C0001".equalsIgnoreCase(objBunkerRateBean.getCompanyCode())) {
				parameters.put("logoRealPath", logoImageDubai);
				parameters.put("compAddress", objBunkerRateBean.getCompanyaddr());
				parameters.put("compPhoneNo", objBunkerRateBean.getCompanyphno());
				parameters.put("compFaxNo", objBunkerRateBean.getCompanyfaxno());
				parameters.put("compEmail", objBunkerRateBean.getCompanymail());
			} else if ("C0003".equalsIgnoreCase(objBunkerRateBean.getCompanyCode())) {
				parameters.put("logoRealPath", logoImageSingapore);
				parameters.put("compAddress", objBunkerRateBean.getCompanyaddr());
				parameters.put("compPhoneNo", objBunkerRateBean.getCompanyphno());
				parameters.put("compFaxNo", objBunkerRateBean.getCompanyfaxno());
				parameters.put("compEmail", objBunkerRateBean.getCompanymail());
			} else if ("C0021".equalsIgnoreCase(objBunkerRateBean.getCompanyCode())) {
				parameters.put("compAddress", objBunkerRateBean.getCompanyaddr());
				parameters.put("compPhoneNo", objBunkerRateBean.getCompanyphno());
				parameters.put("compFaxNo", objBunkerRateBean.getCompanyfaxno());
				parameters.put("compEmail", objBunkerRateBean.getCompanymail());
			}

			parameters.put("signatureRealPath", signImage);
			pdfFile = pdfFile + JasperConstants.BUNKER_CONF_PDF + bunkerConfRefNo + "_" + objBunkerRateBean.getVesselName() + ".pdf";

			JasperReport jasperReport = JasperCompileManager.compileReport(contextPath);
			JasperPrint jasperprint = JasperFillManager.fillReport(jasperReport, parameters, conn);
			JasperExportManager.exportReportToPdfFile(jasperprint, pdfFile);

			MailUtility.sendMail(email, pdfFile);

			isSuccess = true;
			objResultBean.setSuccess(isSuccess);

		} catch (DataAccessException e) {
			isSuccess = false;
			objResultBean.setSuccess(isSuccess);
			//LOGGER.error("Error in Email Sent", e);
		}

		return objResultBean;
	}

	public String getAbsoluteFilePath(String classpathRelativePath) throws Exception {
		Resource rsrc = new ClassPathResource(classpathRelativePath);
		return rsrc.getFile().getAbsolutePath();
	}

	@Override
	public BunkerRateResultBean searchlist(BunkerRateBean refbean) {
		BunkerRateResultBean objBunkerRateResultBean = new BunkerRateResultBean();
		BunkerRateBean bunkerRate = new BunkerRateBean();
		List<BunkerRateBean> bunkerRateList = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String companyCode = userDetail.getCompanyCode();
		try {
			String QryCond = BunkerRateQueryUtil.GET_SEARCH;
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (refbean.getVesselName() != null && !refbean.getVesselName().isEmpty()) {
				QryCond = QryCond + " where vessel_code  like '" + refbean.getVesselName() + "%' ";
			}
			if (refbean.getPortName() != null && !refbean.getPortName().isEmpty()) {
				QryCond = QryCond + " AND p.PORT_CODE='" + refbean.getPortName() + "'  order by right(BUN_REF_NO,5)::int desc ";
			}
			if ((refbean.getVesselName() == null || refbean.getVesselName() == "") && (refbean.getPortName() == null || refbean.getPortName() == "")) {
				QryCond = QryCond + " order by right(BUN_REF_NO,5)::int desc ";
			}
			System.out.println("Query: " + QryCond);
			bunkerRateList = jdbcTemplate.query(QryCond, new BeanPropertyRowMapper<>(BunkerRateBean.class));
			bunkerRate.setBunkerConfirmList(bunkerRateList);

			for (BunkerRateBean brBean : bunkerRate.getBunkerConfirmList()) {
				getBunkerTypeRate(brBean);
			}
			objBunkerRateResultBean.setObjBunkerRate(bunkerRate);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Bunker Confirm List", e);
		}

		return objBunkerRateResultBean;

	}

	@Override
	public BunkerRateResultBean getallbunkerQuoteList() {
	    BunkerRateResultBean objBunkerRateResultBean = new BunkerRateResultBean();
	    BunkerRateBean bunkerRate = new BunkerRateBean();
	    List<BunkerRateBean> bunkerRateList = new ArrayList<>();
	    try {
	        bunkerRateList = jdbcTemplate.query(
	            BunkerRateQueryUtil.GET_bunker_all_quotes,
	            new BeanPropertyRowMapper<>(BunkerRateBean.class)
	        );

	        for (BunkerRateBean row : bunkerRateList) {
	            List<BunkerRateBean> subBunkerRateList = jdbcTemplate.query(
	                BunkerRateQueryUtil.GETBUNKERRATELIST_SUB_ALL,
	                new Object[]{ row.getBunkerRequestNo() },
	                new BeanPropertyRowMapper<>(BunkerRateBean.class)
	            );

	            for (BunkerRateBean subRow : subBunkerRateList) {
	                List<BunkerRateBean> fileList = new ArrayList<>();
	                List<Map<String, Object>> fileRows = jdbcTemplate.queryForList(
	                    BunkerRateQueryUtil.GET_FILES_BY_QUOTATION_ID,
	                    new Object[]{ subRow.getQuotationId() }
	                );
	                for (Map<String, Object> fileRow : fileRows) {
	                    BunkerRateBean fileBean = new BunkerRateBean();
	                    fileBean.setFilename(String.valueOf(fileRow.get("file_name")));
	                    fileBean.setFilepath(String.valueOf(fileRow.get("file_path")));
	                    fileBean.setQuotation(String.valueOf(fileRow.get("bunker_code")));
	                    fileList.add(fileBean);
	                }
	                subRow.setFiles(fileList); 
	            }

	            row.setSubListStatus(false);
	            row.setSubList(subBunkerRateList);
	        }

	        bunkerRate.setBunkerConfirmList(bunkerRateList);
	        objBunkerRateResultBean.setObjBunkerRate(bunkerRate);

	    } catch (DataAccessException e) {
	        //LOGGER.error("Error in get all bunker Quote List", e);
	    }
	    return objBunkerRateResultBean;
	}
	
	public String getSectorCompany(String reqId) {
		String company_id = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.REQUSET_SECTOT_COMPANY, new Object[] { reqId });
		for (Map row : rows) {
			
			company_id = (String) row.get("sec_company_code");

		}
		return company_id;
	}


	@Override
	public BunkerRateResultBean requestSurvey(BunkerRateBean objBunkerRateBean) throws CustomException {
		String bunkerConfNo = "";
		BunkerRateResultBean beanRes = new BunkerRateResultBean();	
		BunkerSurveyorBean bean = new BunkerSurveyorBean();	
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Integer poNomQty = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_PO_QTY_UPATE_STATUS, Integer.class, objBunkerRateBean.getBunkerConfirmRefNo());
			Integer poExistCheck = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_PO_STATUS, Integer.class, objBunkerRateBean.getBunkerConfirmRefNo());
			if (poExistCheck == 0) {
				if (poNomQty > 0) {
					String port = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_PO_Port, String.class, objBunkerRateBean.getBunkerConfirmRefNo());
					String BCNumber = objBunkerRateBean.getBunkerConfirmRefNo();
					String vessel = jdbcTemplate.queryForObject(BunkerRateQueryUtil.Get_VESSEL_CODE, String.class, objBunkerRateBean.getVesselName());
					String poSupplyDate = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_PO_SUPPLY_DATE, String.class, objBunkerRateBean.getBunkerConfirmRefNo());
					String voyage = objBunkerRateBean.getVoyage();
					String Bunkercode = "";
					Bunkercode = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GENERATE_CODE, String.class);
					Object[] params = new Object[] { Bunkercode, port, BCNumber, vessel, voyage, poSupplyDate, userDetails.getUserId() };
					int row = jdbcTemplate.update(BunkerRateQueryUtil.insert_bunker_survey, params);
					if (!objBunkerRateBean.getBunkerConfirmRefNo().isEmpty()) {
						String voyageFlag = "";
						String RequestNo = "";
						RequestNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GetRequestNo, String.class, objBunkerRateBean.getBunkerConfirmRefNo());
						voyageFlag = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.getVoyageFlag, String.class, RequestNo);

						if ("T".equalsIgnoreCase(voyageFlag)) {
							bunkerConfNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.SURVEY_GENERATIONT_SEQ, String.class);
						} else {
							bunkerConfNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.gen_Survey_ConfirmationNo, String.class);
						}
					} else {
						bunkerConfNo = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.gen_Survey_ConfirmationNo, String.class);
					}
					int row1 = jdbcTemplate.update(BunkerSurveyorQueryUtil.UPDATE_Code, bunkerConfNo, Bunkercode);
					int row2 = jdbcTemplate.update(BunkerRateQueryUtil.UPDATE_bunker_survey_quote, bunkerConfNo, objBunkerRateBean.getQuotationId());					
					//sendMailToBunkerSurveyor(bunkerConfNo);
					bean.setBunkerCode(Bunkercode);
					beanRes.setSuccess(true);
				} else {
					beanRes.setSuccess(false);
					beanRes.setMessage("Purchase Order Qty is not updated, please update and try again.");
				}
			} else {
				beanRes.setSuccess(false);
				beanRes.setMessage("Surveyor Already requested for this Bunker Confirmation.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			beanRes.setSuccess(false);
			beanRes.setMessage("Error while requesting survey!");
		}

		return beanRes;
	}
	

	public BunkerSurveyorResultBean sendMailToBunkerSurveyor(String bunkerConfRefNo) throws Exception {
		BunkerSurveyorResultBean objResultBean = new BunkerSurveyorResultBean();
		Connection conn = null;
		BunkerSurveyorBean objBunkerRateBean = null;
		boolean isSuccess = false;
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			conn = dataSource.getConnection();


			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
			objBunkerRateBean = new BunkerSurveyorBean();
			objBunkerRateBean = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GET_BUNKERCONF_SUPPLY_DETAILS_FOR_MAIL, new Object[] { bunkerConfRefNo },
					new BeanPropertyRowMapper<>(BunkerSurveyorBean.class));

			Email email = new Email();
			String fromEmailId = "appsupport@marsaocean.com";
 			String toMailIds = CommonUtil.returnEmptyForNull(objBunkerRateBean.getVendorEmail());
			if (toMailIds.isEmpty()) {
				toMailIds = "appsupport@marsaocean.com";
			}
			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);
			String[] ccEmailAddress = getMailIdSeparate("appsupport@marsaocean.com");
			email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("Dear " + CommonUtil.returnEmptyForNull(objBunkerRateBean.getVendorContPerson()) + ",<br> Good day<br><br>");
			sb.append("We would like to appoint your good office as Surveyor for the subject vessel.");
			sb.append("<div style=\"width:100%\"> " + "</b></div><br><br>");
			 			
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Quantity</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Port</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Supply Date</th>"
					/*
					 * +
					 * "<th style=\"padding: 10px; background-color: #19a9d5;\">Bunker Supplier</th>"
					 */
					+ "</thead>");
			sb.append("<tbody style=\"background: #efeded;\">");
			String sTrHtml = "<tr>";

			sTrHtml += "<td style=\\\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getQty() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getPort() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objBunkerRateBean.getSupplyDate() + " - "+ objBunkerRateBean.getSupplyToDate() + "</td>";
			/*
			 * sTrHtml +=
			 * "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
			 * + objBunkerRateBean.getSupplierName() + "</td>";
			 */
			sTrHtml += "</tr> ";

			sb.append(sTrHtml);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");
			
			sb.append("Best Regards <br>");

			sb.append(CommonUtil.returnEmptyForNull("Shareen") + "<br><br>");

			email.setBodyHtml(sb.toString());
			email.setSubject(objBunkerRateBean.getVesselName() + " - Bunker Surveyor Appointment @ " + objBunkerRateBean.getPort());

			MailUtility.sendMail(email, "");

			isSuccess = true;
			objResultBean.setSuccess(isSuccess);

		} catch (DataAccessException e) {
			isSuccess = false;
			objResultBean.setSuccess(isSuccess);
			//LOGGER.error("Error in Email Sent", e);
		}

		return objResultBean;
	}
	
}
