package com.feedertech.commercial.purchaseOrder;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor.BunkerSurveyorQueryUtil;
import com.feedertech.commercial.general.commercialInvoice.CommercialInvoiceQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.dao.CommonUtilityDAOImpl;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.estimates.postingservice.PostingBean;
import com.feedertech.finance.controlscreen.estimates.postingservice.PostingService;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.CipherCryptoAdmin;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAOImpl;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class PurchaseOrderDAOImpl implements PurchaseOrderDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseOrderDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	PurchaseInvoiceDAOImpl purchaseInvoiceDAOImpl;

	@Autowired
	CommonUtilityDAO commonUtilityDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	PostingService postingService;

	@Override
	public List<PurchaseOrderBean> getPurchaseOrderList() throws CustomException {

		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		List<PurchaseOrderBunkerDtlBean> getPOBunkDtl = new ArrayList<>();
		try {
			// getPurchaseOrderList =
			// jdbcTemplate.query(PurchaseOrderQueryUtil.getPurchaseOrderList,
			// new BeanPropertyRowMapper<PurchaseOrderBean>(
			// PurchaseOrderBean.class));
			List<Map<String, Object>> rows = null;
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			/*
			 * if (!userDetail.getUserId().equalsIgnoreCase("E006") &&
			 * !userDetail.getUserId().equalsIgnoreCase("E411") &&
			 * !userDetail.getUserId().equalsIgnoreCase("E412") &&
			 * !userDetail.getUserId().equalsIgnoreCase("E671") &&
			 * !userDetail.getUserId().equalsIgnoreCase("E981") &&
			 * !userDetail.getUserId().equalsIgnoreCase("E1007")) {
			 */

				rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderList);

			/*}

			else {
				rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderList_WITHOUT_TB_VOY);
			}*/
			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setVerifyRemarks((String) row.get("verifyRemarks"));
				purchaseOrder.setVerifyFlag((String) row.get("verifyFlag"));
				purchaseOrder.seteStatus((String) row.get("eStatus"));
				purchaseOrder.setBunkerName((String) row.get("bunkerType"));
				purchaseOrder.setVerifiedBy((String) row.get("verified_by"));
				purchaseOrder.setQuantityNomin((Double.parseDouble(row.get("quantity").toString())));
				purchaseOrder.setQuantityNew((Double.parseDouble(row.get("quantityDelivered").toString())));
				purchaseOrder.setAmount((Double.parseDouble(row.get("amount").toString())));
				purchaseOrder.setPrice((Double.parseDouble(row.get("price").toString())));
				purchaseOrder.setInitial((Double.parseDouble(row.get("initial").toString())));
				purchaseOrder.setPhySupplier((String) row.get("phySupplier"));
				purchaseOrder.setBndNo((String) row.get("bnd_no"));
				purchaseOrder.setCreditNo(String.valueOf(row.get("credite_note_no")));
				purchaseOrder.setVesselEmailID(String.valueOf(row.get("vesselemailID")));
				purchaseOrder.setFeedbackMailCount(Integer.parseInt(row.get("feedbackMailCount").toString()));
				purchaseOrder.setFeedbackSubmitCount(Integer.parseInt(row.get("feedbackSubmitCount").toString()));
				purchaseOrder.setUploadfiles(fetchFileName(purchaseOrder.getPurchaseOrderNo()));
				purchaseOrder.setFileList(jdbcTemplate.query(PurchaseOrderQueryUtil.getFileList, new Object[] { purchaseOrder.getPurchaseOrderNo() }, new BeanPropertyRowMapper<>(PurchaseOrderBean.class)));
				getPOBunkDtl = jdbcTemplate.query(PurchaseOrderQueryUtil.bunkerDtlBean, new Object[] { purchaseOrder.getPurchaseOrderNo(),purchaseOrder.getPurchaseOrderNo() }, new BeanPropertyRowMapper<>(PurchaseOrderBunkerDtlBean.class));
				
				purchaseOrder.setPurchaseOrderBunkDtlBean(getPOBunkDtl);
				
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.searchQtyQuery, new Object[] { purchaseOrder.getPurchaseOrderNo() });
				for (Map row1 : rows1) {
					// PurchaseOrderBean purchaseOrder1 = new
					// PurchaseOrderBean();
					purchaseOrder.setBunkerId((String) row1.get("bunkerId"));

					if (purchaseOrder.getBunkerId().matches("BT001")) {

						purchaseOrder.setFoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setFoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}
					if (purchaseOrder.getBunkerId().matches("BT011")) {

						purchaseOrder.setHsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setHsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}
					if (purchaseOrder.getBunkerId().matches("BT012")) {

						purchaseOrder.setVlsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setVlsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}
					if (purchaseOrder.getBunkerId().matches("BT019")) {

						purchaseOrder.setVlsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setVlsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}
					/*if (purchaseOrder.getBunkerId().matches("BT009")) {

						purchaseOrder.setLsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setLsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}*/
					if (purchaseOrder.getBunkerId().matches("BT002")) {

						purchaseOrder.setGoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setGoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckGas" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						// System.out.println("fuelPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalGasPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalGasPrice " + totalGasPrice);

						purchaseOrder.setGoPrice(Double.parseDouble(totalGasPrice.toString()));

					}
					if (purchaseOrder.getBunkerId().matches("BT010")) {

						purchaseOrder.setLsgoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setLsgoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckGas" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						// System.out.println("fuelPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalGasPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalGasPrice " + totalGasPrice);

						purchaseOrder.setGoPrice(Double.parseDouble(totalGasPrice.toString()));

					}
					if (purchaseOrder.getBunkerId().equals("BT005") || purchaseOrder.getBunkerId().equals("BT006") || purchaseOrder.getBunkerId().equals("BT015")) {
						purchaseOrder.setTotalBargingFee(Double.parseDouble(row1.get("totalAmount").toString()));
					} else if (purchaseOrder.getBunkerId().equals("BT013")) {
						//negative values for Credit Note
						purchaseOrder.setTotalCreditAmount(-Math.abs(Double.parseDouble(row1.get("totalAmount").toString())));
					}else if (purchaseOrder.getBunkerId().equals("BT004")) {
						//negative values for Misc
						purchaseOrder.setTotalMiscelAmount(Double.parseDouble(row1.get("totalAmount").toString()));
					}

					NumberFormat number = NumberFormat.getInstance();
					number.setMaximumFractionDigits(2);
					double amount = purchaseOrder.getFoValue() + purchaseOrder.getHsfoValue() + purchaseOrder.getVlsfoValue() + purchaseOrder.getGoValue()
							+ purchaseOrder.getLsgoValue() + purchaseOrder.getTotalBargingFee() + purchaseOrder.getTotalCreditAmount() + purchaseOrder.getTotalMiscelAmount();
					// double totalAmount =
					// Double.parseDouble(number.format(String.valueOf(amount)).toString());
					purchaseOrder.setTotalBunkerValue(Double.parseDouble(new DecimalFormat("##.##").format(amount)));
				}
				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Purchase Order List", e);
			e.printStackTrace();
		}
		try {
			PurchaseOrderBean beanLog = new PurchaseOrderBean();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		return getPurchaseOrderList;
	}
	private List<PurchaseOrderBean> fetchSurveyorFileName(String poNumber) {
	    List<PurchaseOrderBean> bean = new ArrayList<>();
	    try {
	    	String filepath = ConfigurationProps.quotationFilesPath + "/" + poNumber;
	        File folder = new File(filepath);
	        
	        if(folder.exists() && folder.listFiles() != null) { 
	            for (File fileEntry : folder.listFiles()) {
	                if (!fileEntry.isDirectory()) {
	                    PurchaseOrderBean bean1 = new PurchaseOrderBean();
	                    bean1.setFilename(fileEntry.getName());
	                    
	                    bean1.setFilepath("/MARSALINER" + filepath);
	                    
	                    bean.add(bean1);
	                }
	            }
	        } 
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return bean;
	}

	@Override
	public List<PurchaseOrderBean> getPurchaseOrderList1() throws CustomException {

		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		try {
			// getPurchaseOrderList =
			// jdbcTemplate.query(PurchaseOrderQueryUtil.getPurchaseOrderList,
			// new BeanPropertyRowMapper<PurchaseOrderBean>(
			// PurchaseOrderBean.class));
			List<Map<String, Object>> rows = null;
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			/*
			 * if(!userDetail.getUserId().equalsIgnoreCase("E006") &&
			 * !userDetail.getUserId().equalsIgnoreCase("E411") &&
			 * !userDetail.getUserId().equalsIgnoreCase("E412")){
			 */
			/*if (!userDetail.getUserId().equalsIgnoreCase("E006") && !userDetail.getUserId().equalsIgnoreCase("E411") && !userDetail.getUserId().equalsIgnoreCase("E412")
					 && !userDetail.getUserId().equalsIgnoreCase("E671") && !userDetail.getUserId().equalsIgnoreCase("E981") && !userDetail.getUserId().equalsIgnoreCase("E1007")) {
				rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderList1);
			} else {*/

				rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderList1New);
			//}
			// }
			/*
			 * else{ rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.
			 * getPurchaseOrderList_WITHOUT_TB_VOY); }
			 */
			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setInvoiceNo((String) row.get("invoiceNo"));
				purchaseOrder.setSurveyorFee((String) (row.get("surveyorFee")));

				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setVerifyRemarks((String) row.get("verifyRemarks"));
				purchaseOrder.setVerifyFlag((String) row.get("verifyFlag"));
				purchaseOrder.seteStatus((String) row.get("eStatus"));
				purchaseOrder.setType((String) row.get("type"));
				purchaseOrder.setNominationDate((String) row.get("nominationDate"));

				purchaseOrder.setBunkerNo((String) row.get("bunkerNo"));

				purchaseOrder.setVerifyview((String) row.get("verifyview"));
				purchaseOrder.setSurveyorFee((String) row.get("surveyorFee"));
				purchaseOrder.setCurrencyCode((String) row.get("currencyCode"));
				purchaseOrder.setFiles(fetchSurveyorFileName((String) row.get("bunker_surveyor_code")));
				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Purchase Order List", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3611","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return getPurchaseOrderList;
	}

	@Override
	public List<PurchaseOrderBean> getPurchaseSurveyorOrderconfirmList() throws CustomException {

		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderSurveyorConfirmList);
			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setInvoiceNo((String) row.get("invoiceNo"));
				purchaseOrder.setBunkerNo((String) row.get("bunkerNo"));
				purchaseOrder.setSurveyorFee((String) (row.get("surveyorFee")));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setVerifyRemarks((String) row.get("verifyRemarks"));
				purchaseOrder.setVerifyFlag((String) row.get("verifyFlag"));
				purchaseOrder.setFiles(fetchSurveyorFileName((String) row.get("bunker_surveyor_code")));

				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Purchase Order List", e);
		}

		return getPurchaseOrderList;
	}

	@Override
	public List<PurchaseOrderBean> getPurchaseOrderconfirmList() throws CustomException {

		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderConfirmList);
			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselEmailID((String) row.get("vesselEmailID"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setVerifyRemarks((String) row.get("verifyRemarks"));
				purchaseOrder.setVerifyFlag((String) row.get("verifyFlag"));
				purchaseOrder.setBunkerName((String) row.get("bunkerType"));
				purchaseOrder.setVerifiedBy((String) row.get("verified_by"));
				purchaseOrder.setQuantityNew((Double.parseDouble(row.get("quantity").toString())));
				purchaseOrder.setAmount((Double.parseDouble(row.get("amount").toString())));
				purchaseOrder.setPrice((Double.parseDouble(row.get("price").toString())));
				purchaseOrder.setBndNo((String) row.get("bnd_no"));
				purchaseOrder.setFeedbackMailCount(Integer.parseInt(row.get("feedbackMailCount").toString()));
				purchaseOrder.setFeedbackSubmitCount(Integer.parseInt(row.get("feedbackSubmitCount").toString()));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.searchQtyQuery, new Object[] { purchaseOrder.getPurchaseOrderNo() });
				for (Map row1 : rows1) {
					purchaseOrder.setBunkerId((String) row1.get("bunkerId"));

					if (purchaseOrder.getBunkerId().equals("BT001")) {

						purchaseOrder.setFoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setFoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));

					} else if (purchaseOrder.getBunkerId().equals("BT002")) {

						purchaseOrder.setGoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setGoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalGasPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());

						purchaseOrder.setGoPrice(Double.parseDouble(totalGasPrice.toString()));

					} else if (purchaseOrder.getBunkerId().equals("BT005") || purchaseOrder.getBunkerId().equals("BT006") || purchaseOrder.getBunkerId().equals("BT015")) {
						purchaseOrder.setTotalBargingFee(Double.parseDouble(row1.get("totalAmount").toString()));
					} else if (purchaseOrder.getBunkerId().equals("BT004")) {
						purchaseOrder.setTotalMiscelAmount(Double.parseDouble(row1.get("totalAmount").toString()));
					}
					if (purchaseOrder.getBunkerId().matches("BT011")) {

						purchaseOrder.setHsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setHsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}
					if (purchaseOrder.getBunkerId().matches("BT012")) {

						purchaseOrder.setVlsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setVlsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}
					if (purchaseOrder.getBunkerId().matches("BT019")) {

						purchaseOrder.setVlsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setVlsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}
					/*if (purchaseOrder.getBunkerId().matches("BT009")) {

						purchaseOrder.setLsfoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setLsfoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckFuel" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						//
						// System.out.println("gasPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalFuelPrice " +
						// totalFuelPrice);
						// if (!totalFuelPrice.equals("0")) {
						purchaseOrder.setFoPrice(Double.parseDouble(totalFuelPrice.toString()));
						// } else {
						// purchaseOrder.setFoPrice(0);
						// }

					}*/
					if (purchaseOrder.getBunkerId().matches("BT010")) {

						purchaseOrder.setLsgoQty(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder.setLsgoValue(Double.parseDouble(row1.get("totalAmount").toString()));

						// System.out.println("CheckGas" +
						// purchaseOrder.getBunkerId() +
						// purchaseOrder.getBunkerQuotId());
						// System.out.println("fuelPurchaseOrderNo " +
						// purchaseOrder.getPurchaseOrderNo());

						String totalGasPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						// System.out.println("totalGasPrice " + totalGasPrice);

						purchaseOrder.setGoPrice(Double.parseDouble(totalGasPrice.toString()));

					}
					 if (purchaseOrder.getBunkerId().equals("BT013")) {
							//negative values for Misc
							purchaseOrder.setTotalCreditAmount(-Math.abs(Double.parseDouble(row1.get("totalAmount").toString())));
						}

						NumberFormat number = NumberFormat.getInstance();
						number.setMaximumFractionDigits(2);
						double amount = purchaseOrder.getFoValue() + purchaseOrder.getHsfoValue() + purchaseOrder.getVlsfoValue() + purchaseOrder.getGoValue()
								+ purchaseOrder.getLsgoValue() + purchaseOrder.getTotalBargingFee() + purchaseOrder.getTotalCreditAmount() + purchaseOrder.getTotalMiscelAmount();
				purchaseOrder.setTotalBunkerValue(Double.parseDouble(new DecimalFormat("##.##").format(amount)));
				}
				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Purchase Order List", e);
		}

		return getPurchaseOrderList;
	}

	@Override
	public List<PurchaseOrderBean> getVoyageList() throws CustomException {
		List<PurchaseOrderBean> voyageList = new ArrayList<>();
		try {

			voyageList = jdbcTemplate.query(PurchaseOrderQueryUtil.getVoyageList, new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Voyage List", e);
		}

		return voyageList;
	}

	@Override
	public PurchaseOrderBean getPurchaseOrder(String purchaseOrderId) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		List<PurchaseOrderBean> fuelList = new ArrayList<>();
		double amountFuel = 0;
		double supQtyFuel = 0;
		double amountGas = 0;
		double supQtyGas = 0;
		double supQtyBarging = 0;
		double amountBarging = 0;

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditPurchaseOrder, new Object[] { purchaseOrderId });
			for (Map row : rows) {
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setContactPerson((String) row.get("contactPerson"));
				purchaseOrder.setTelephoneNo((String) row.get("telephoneNo"));
				purchaseOrder.setFaxNo((String) row.get("faxNo"));
				purchaseOrder.setAddress((String) row.get("address"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setPhysicalSupplier((String) row.get("Physical_Supplier"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setSupplyDate((String) row.get("supplyDate"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setCrtBy((String) row.get("createdBy"));
				purchaseOrder.setCrtDate((String) row.get("createdDate"));
				purchaseOrder.setModifiedBy((String) row.get("modifyBy"));
				purchaseOrder.setModifiedDate((String) row.get("modifyDate"));
				purchaseOrder.setNominationDate((String) row.get("nominated_date"));
				purchaseOrder.setMarketRate(String.valueOf(row.get("market_rate")));
				purchaseOrder.setBndNo(String.valueOf(row.get("bnd_no")));
				purchaseOrder.setCreditNo(String.valueOf(row.get("credite_note_no")));
				purchaseOrder.setDueDays(String.valueOf(row.get("due_days")));
				purchaseOrder.seteStatus((String) row.get("eStatus"));
				purchaseOrder.setPortSubField((String) row.get("port_sub_field"));
				purchaseOrder.setUploadfiles(fetchFileName(purchaseOrderId));
				purchaseOrder.setFileList(jdbcTemplate.query(PurchaseOrderQueryUtil.getFileList, new Object[] { purchaseOrderId }, new BeanPropertyRowMapper<>(PurchaseOrderBean.class)));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.searchQtyQuery, new Object[] { purchaseOrder.getPurchaseOrderNo() });
				for (Map row1 : rows1) {

					PurchaseOrderBean purchaseOrder1 = new PurchaseOrderBean();
					purchaseOrder1.setBunkerId((String) row1.get("bunkerId"));
					purchaseOrder1.setMarketRateDtl(Double.parseDouble(row1.get("marketRateDtl").toString()));
					purchaseOrder1.setBwPlattsPort((String) row1.get("bwPlattsPort"));

					if (purchaseOrder1.getBunkerId().matches("BT001|BT011|BT012|BT019")) {

						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));
						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));
						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalFuelPrice = "0";
						try {
							totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(), purchaseOrder.getBunkerQuotId());
						} catch (Exception e) {
							totalFuelPrice = "0";
						}
						purchaseOrder1.setAmountUnit(Double.parseDouble(totalFuelPrice));

						List<Map<String, Object>> rowTypeFuel = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
								new Object[] { purchaseOrder.getRequestNo(), purchaseOrder1.getBunkerId() });
						for (Map fuel : rowTypeFuel) {
							purchaseOrder1.setTypeOfFuel((String) fuel.get("typeOfFuel"));
							purchaseOrder1.setQtyReq(Double.parseDouble(fuel.get("qtyReq").toString()));

							if ((String) fuel.get("grade") != null) {
								purchaseOrder1.setGrade((String) fuel.get("grade"));
							} else {
								purchaseOrder1.setGrade("-");
							}
						}
						fuelList.add(purchaseOrder1);

						supQtyFuel = purchaseOrder1.getQtySupplied();
						amountFuel = purchaseOrder1.getAmount();

					} else if (purchaseOrder1.getBunkerId().matches("BT002|BT010")) {

						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));
						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));
						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalGasPrice = "0";
						try {
							totalGasPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(), purchaseOrder.getBunkerQuotId());
						} catch(Exception e) {
							totalGasPrice = "0";
						}
						purchaseOrder1.setAmountUnit(Double.parseDouble(totalGasPrice));

						List<Map<String, Object>> rowTypeGas = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
								new Object[] { purchaseOrder.getRequestNo(), purchaseOrder1.getBunkerId() });
						for (Map row2 : rowTypeGas) {
							purchaseOrder1.setTypeOfFuel((String) row2.get("typeOfFuel"));
							purchaseOrder1.setQtyReq(Double.parseDouble(row2.get("qtyReq").toString()));
							if ((String) row2.get("grade") != null) {
								purchaseOrder1.setGrade((String) row2.get("grade"));
							} else {
								purchaseOrder1.setGrade("-");
							}
						}
						fuelList.add(purchaseOrder1);

						supQtyGas = purchaseOrder1.getQtySupplied();
						amountGas = purchaseOrder1.getAmount();

					} else if (purchaseOrder1.getBunkerId().equals("BT005") || purchaseOrder1.getBunkerId().equals("BT006") || purchaseOrder1.getBunkerId().equals("BT015")) {
						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));
						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));
						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalBargingPrice = "0";
						try {
							totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(), purchaseOrder.getBunkerQuotId());
						} catch (Exception e) {
							totalBargingPrice = "0";
						}

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice));
						if (purchaseOrder1.getBunkerId().equals("BT005")) {
							purchaseOrder1.setTypeOfFuel("FO BARGING FEE");
						} else if (purchaseOrder1.getBunkerId().equals("BT006")) {
							purchaseOrder1.setTypeOfFuel("GO BARGING FEE");
						} else if (purchaseOrder1.getBunkerId().equals("BT015")) {
							purchaseOrder1.setTypeOfFuel("Barging Fee");
						}
						purchaseOrder1.setQtyReq(0);
						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						supQtyBarging = purchaseOrder1.getQtySupplied();
						amountBarging = purchaseOrder1.getAmount();
					} else if (purchaseOrder1.getBunkerId().equals("BT004")) {
						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));
						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));
						purchaseOrder1.setAmount(Double.parseDouble("1"));

						String totalBargingPrice = "0";
						try {
							totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(), purchaseOrder.getBunkerQuotId());
						} catch (Exception e) {
							totalBargingPrice = "0";
						}

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice));
						purchaseOrder1.setTypeOfFuel("MISCELLANEOUS");
						purchaseOrder1.setQtyReq(0);
						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						supQtyBarging = purchaseOrder1.getQtySupplied();
						amountBarging = purchaseOrder1.getAmount();
					} else if (purchaseOrder1.getBunkerId().equals("BT013")) {
						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));
						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));
						purchaseOrder1.setAmount(Double.parseDouble("1"));

						String totalBargingPrice = "0";
						try {
							totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(), purchaseOrder.getBunkerQuotId());
						} catch (Exception e) {
							totalBargingPrice = "0";
						}

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice));
						purchaseOrder1.setTypeOfFuel("Credit Note");
						purchaseOrder1.setQtyReq(0);
						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						supQtyBarging = purchaseOrder1.getQtySupplied();
						amountBarging = purchaseOrder1.getAmount();
					}

				}
				double qty = supQtyFuel + supQtyGas + supQtyBarging;
				double amount = amountFuel + amountGas + amountBarging;
				purchaseOrder.setTotalBunkerQty(Double.parseDouble(new DecimalFormat("##.####").format(qty)));
				purchaseOrder.setTotalBunkerValue(Double.parseDouble(new DecimalFormat("##.####").format(amount)));
				purchaseOrder.setPurchaseTable(fuelList);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseOrder;
	}

	@Override
	public PurchaseOrderBean getPurchaseOrderPrint(String purchaseOrderId) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		List<PurchaseOrderBean> fuelList = new ArrayList<>();
		double amountFuel = 0;
		double supQtyFuel = 0;
		double amountGas = 0;
		double supQtyGas = 0;
		double supQtyBarging = 0;
		double amountBarging = 0;
		double creditAmount = 0;

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditPurchaseOrder, new Object[] { purchaseOrderId });
			for (Map row : rows) {
				// PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setContactPerson((String) row.get("contactPerson"));
				purchaseOrder.setTelephoneNo((String) row.get("telephoneNo"));
				purchaseOrder.setFaxNo((String) row.get("faxNo"));
				purchaseOrder.setAddress((String) row.get("address"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setPhysicalSupplier((String) row.get("Physical_Supplier"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setSupplyDate((String) row.get("supplyDate"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setCrtBy((String) row.get("createdBy"));
				purchaseOrder.setCrtDate((String) row.get("createdDate"));
				purchaseOrder.setModifiedBy((String) row.get("modifyBy"));
				purchaseOrder.setModifiedDate((String) row.get("modifyDate"));
				purchaseOrder.setNominationDate((String) row.get("nominated_date"));
				purchaseOrder.setMarketRate(String.valueOf(row.get("market_rate")));
				purchaseOrder.setBndNo(String.valueOf(row.get("bnd_no")));
				purchaseOrder.setCreditNo(String.valueOf(row.get("credite_note_no")));
				purchaseOrder.setDueDays(String.valueOf(row.get("due_days")));
				purchaseOrder.seteStatus((String) row.get("eStatus"));
				purchaseOrder.setPortSubField((String) row.get("port_sub_field"));
				purchaseOrder.setUploadfiles(fetchFileName(purchaseOrderId));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.searchQtyPrintQuery, new Object[] { purchaseOrder.getPurchaseOrderNo() });
				for (Map row1 : rows1) {

					PurchaseOrderBean purchaseOrder1 = new PurchaseOrderBean();
					purchaseOrder1.setBunkerId((String) row1.get("bunkerId"));
					purchaseOrder1.setMarketRateDtl(Double.parseDouble(row1.get("marketRateDtl").toString()));
					purchaseOrder1.setBwPlattsPort((String) row1.get("bwPlattsPort"));

					if (purchaseOrder1.getBunkerId().matches("BT001|BT011|BT012|BT019")) {

						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						System.out.println("CheckFuel" + purchaseOrder1.getBunkerId() + purchaseOrder.getBunkerQuotId());

						System.out.println("gasPurchaseOrderNo " + purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						purchaseOrder1.setAmountUnit(Double.parseDouble(totalFuelPrice.toString()));

						List<Map<String, Object>> rowTypeFuel = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
								new Object[] { purchaseOrder.getRequestNo(), purchaseOrder1.getBunkerId() });
						for (Map fuel : rowTypeFuel) {
							purchaseOrder1.setTypeOfFuel((String) fuel.get("typeOfFuel"));
							purchaseOrder1.setQtyReq(Double.parseDouble(fuel.get("qtyReq").toString()));

							if ((String) fuel.get("grade") != null) {
								purchaseOrder1.setGrade((String) fuel.get("grade"));
							} else {
								purchaseOrder1.setGrade("-");
							}
						}
						fuelList.add(purchaseOrder1);

						supQtyFuel = purchaseOrder1.getQtySupplied();
						amountFuel = purchaseOrder1.getAmount();

					} /*else if (purchaseOrder1.getBunkerId().matches("BT009")) {

						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						System.out.println("CheckFuel" + purchaseOrder1.getBunkerId() + purchaseOrder.getBunkerQuotId());

						System.out.println("gasPurchaseOrderNo " + purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getBunkerQuotId());
						purchaseOrder1.setAmountUnit(Double.parseDouble(totalFuelPrice.toString()));

						List<Map<String, Object>> rowTypeFuel = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
								new Object[] { purchaseOrder.getRequestNo(), purchaseOrder1.getBunkerId() });
						for (Map fuel : rowTypeFuel) {
							purchaseOrder1.setTypeOfFuel((String) fuel.get("typeOfFuel"));
							purchaseOrder1.setQtyReq(Double.parseDouble(fuel.get("qtyReq").toString()));

							if ((String) fuel.get("grade") != null) {
								purchaseOrder1.setGrade((String) fuel.get("grade"));
							} else {
								purchaseOrder1.setGrade("-");
							}
						}
						fuelList.add(purchaseOrder1);

						supQtyFuel = purchaseOrder1.getQtySupplied();
						amountFuel = purchaseOrder1.getAmount();

					}*/ else if (purchaseOrder1.getBunkerId().matches("BT002|BT010")) {

						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalGasPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getBunkerQuotId());

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalGasPrice.toString()));

						List<Map<String, Object>> rowTypeGas = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
								new Object[] { purchaseOrder.getRequestNo(), purchaseOrder1.getBunkerId() });
						for (Map row2 : rowTypeGas) {
							purchaseOrder1.setTypeOfFuel((String) row2.get("typeOfFuel"));
							purchaseOrder1.setQtyReq(Double.parseDouble(row2.get("qtyReq").toString()));
							if ((String) row2.get("grade") != null) {
								purchaseOrder1.setGrade((String) row2.get("grade"));
							} else {
								purchaseOrder1.setGrade("-");
							}
						}
						fuelList.add(purchaseOrder1);

						supQtyGas = purchaseOrder1.getQtySupplied();
						amountGas = purchaseOrder1.getAmount();

					}

					else if (purchaseOrder1.getBunkerId().equals("BT005") || purchaseOrder1.getBunkerId().equals("BT006") || purchaseOrder1.getBunkerId().equals("BT015")) {
						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getBunkerQuotId());

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice.toString()));
						if (purchaseOrder1.getBunkerId().equals("BT005")) {
							purchaseOrder1.setTypeOfFuel("FO BARGING FEE");
						} else if (purchaseOrder1.getBunkerId().equals("BT006")) {
							purchaseOrder1.setTypeOfFuel("GO BARGING FEE");
						} else if (purchaseOrder1.getBunkerId().equals("BT015")) {
							purchaseOrder1.setTypeOfFuel("Barging Fee");
						}
						purchaseOrder1.setQtyReq(0);

						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						supQtyBarging = purchaseOrder1.getQtySupplied();
						amountBarging += purchaseOrder1.getAmount();
					} else if (purchaseOrder1.getBunkerId().equals("BT004")) {
						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));

						 purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));
//						purchaseOrder1.setAmount(Double.parseDouble("1"));
						String totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getBunkerQuotId());

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice.toString()));
						purchaseOrder1.setTypeOfFuel("MISCELLANEOUS");

						purchaseOrder1.setQtyReq(0);

						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						supQtyBarging = purchaseOrder1.getQtySupplied();
						amountBarging += purchaseOrder1.getAmount();
					} else if (purchaseOrder1.getBunkerId().equals("BT013")) {
						purchaseOrder1.setQtyNominated(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantityDelivered").toString()));

						 purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));
//						purchaseOrder1.setAmount(Double.parseDouble("1"));
						String totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPrice, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getBunkerQuotId());

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice.toString()));
						purchaseOrder1.setTypeOfFuel("Credit Note");

						purchaseOrder1.setQtyReq(0);

						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						creditAmount = purchaseOrder1.getAmount();
						
						
					}

				}
				double qty = supQtyFuel + supQtyGas + supQtyBarging;
				double amount = amountFuel + amountGas + amountBarging + creditAmount;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				purchaseOrder.setMailId(userDetails.getEmail());
				purchaseOrder.setTotalBunkerQty(Double.parseDouble(new DecimalFormat("##.####").format(qty)));
				purchaseOrder.setTotalBunkerValue(Double.parseDouble(new DecimalFormat("##.####").format(amount)));
				purchaseOrder.setPurchaseTable(fuelList);
				purchaseOrder.setUploadfiles(fetchFileName(purchaseOrderId)); 


			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseOrder;
	}

	@Override
	public PurchaseOrderBean getPurchaseOrder1(String purchaseOrderId) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		List<PurchaseOrderBean> fuelList = new ArrayList<>();
		double amountFuel = 0;
		double supQtyFuel = 0;
		double amountGas = 0;
		double supQtyGas = 0;
		double supQtyBarging = 0;
		double amountBarging = 0;

		try {

			// List<Map<String, Object>> rows =
			// jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditPurchaseOrder,
			// new Object[] { purchaseOrderId });
			// for (Map row : rows) {
			// purchaseOrder.setPurchaseOrderNo((String)
			// row.get("purchaseOrderNo"));
			// purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
			// purchaseOrder.setVessel((String) row.get("vessel"));
			// purchaseOrder.setVesselId((String) row.get("vesselId"));
			// purchaseOrder.setVoyage((String) row.get("voyage"));
			// purchaseOrder.setSupplierName((String) row.get("supplierName"));
			// purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
			// purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
			// purchaseOrder.setPort((String) row.get("port"));
			// purchaseOrder.setContactPerson((String)
			// row.get("contactPerson"));
			// purchaseOrder.setTelephoneNo((String) row.get("telephoneNo"));
			// purchaseOrder.setFaxNo((String) row.get("faxNo"));
			// purchaseOrder.setAddress((String) row.get("address"));
			// purchaseOrder.setRequestNo((String) row.get("requestNo"));
			// purchaseOrder.setTotalBunkerQty(Double.parseDouble(row.get("totalBunkerQty").toString()));
			// purchaseOrder.setTotalBunkerValue(Double.parseDouble(row.get("totalBunkerValue").toString()));
			// purchaseOrder.setSupplyDate((String) row.get("supplyDate"));
			// purchaseOrder.setRemarks((String) row.get("remarks"));
			//
			// if (Double.parseDouble(row.get("foQty").toString()) != 0 &&
			// Double.parseDouble(row.get("foPrice").toString()) != 0) {
			// PurchaseOrderBean purchaseOrder1 = new PurchaseOrderBean();
			// String typeFuel = "BT001";
			// List<Map<String, Object>> rowTypeFuel =
			// jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
			// new Object[] { purchaseOrder.getRequestNo(), typeFuel });
			// for (Map row1 : rowTypeFuel) {
			// purchaseOrder1.setBunkerId((String) row1.get("bunkerId"));
			// purchaseOrder1.setTypeOfFuel((String) row1.get("typeOfFuel"));
			// purchaseOrder1.setQtyReq(Double.parseDouble(row1.get("qtyReq").toString()));
			// purchaseOrder1.setGrade((String) row1.get("grade"));
			// }
			// purchaseOrder1.setQtySupplied(Double.parseDouble(row.get("foQty").toString()));
			// purchaseOrder1.setAmountUnit(Double.parseDouble(row.get("foPrice").toString()));
			// purchaseOrder1.setAmount(Double.parseDouble(row.get("foValue").toString()));
			// fuelList.add(purchaseOrder1);
			// }
			//
			// if (Double.parseDouble(row.get("goQty").toString()) != 0 &&
			// Double.parseDouble(row.get("goPrice").toString()) != 0) {
			// PurchaseOrderBean purchaseOrder2 = new PurchaseOrderBean();
			// String typeGas = "BT002";
			// List<Map<String, Object>> rowTypeGas =
			// jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
			// new Object[] { purchaseOrder.getRequestNo(), typeGas });
			// for (Map row2 : rowTypeGas) {
			// purchaseOrder2.setBunkerId((String) row2.get("bunkerId"));
			// purchaseOrder2.setTypeOfFuel((String) row2.get("typeOfFuel"));
			// purchaseOrder2.setQtyReq(Double.parseDouble(row2.get("qtyReq").toString()));
			// purchaseOrder2.setGrade((String) row2.get("grade"));
			// }
			// purchaseOrder2.setQtySupplied(Double.parseDouble(row.get("goQty").toString()));
			// purchaseOrder2.setAmountUnit(Double.parseDouble(row.get("goPrice").toString()));
			// purchaseOrder2.setAmount(Double.parseDouble(row.get("goValue").toString()));
			// fuelList.add(purchaseOrder2);
			// }
			//
			// purchaseOrder.setPurchaseTable(fuelList);
			// }

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditPurchaseOrderSurveyor, new Object[] { purchaseOrderId });
			for (Map row : rows) {
				// PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));

				purchaseOrder.setSurveyorFee((String) row.get("surveyorFee"));

				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setContactPerson((String) row.get("contactPerson"));
				purchaseOrder.setTelephoneNo((String) row.get("telephoneNo"));
				purchaseOrder.setFaxNo((String) row.get("faxNo"));
				purchaseOrder.setAddress((String) row.get("address"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setNominationDate((String) row.get("nominationDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setPhysicalSupplier((String) row.get("Physical_Supplier"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setSupplyDate((String) row.get("supplyDate"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setInvoiceNo((String) row.get("invoiceNo"));
				purchaseOrder.setCrtBy((String) row.get("createdBy"));
				purchaseOrder.setCrtDate((String) row.get("createdDate"));
				purchaseOrder.setModifiedBy((String) row.get("modifyBy"));
				purchaseOrder.setModifiedDate((String) row.get("modifyDate"));
				// purchaseOrder.setNominationDate((String)
				// row.get("nominated_date"));
				purchaseOrder.setMarketRate(String.valueOf(row.get("market_rate")));
				purchaseOrder.setDueDays(String.valueOf(row.get("due_days")));
				purchaseOrder.seteStatus((String) row.get("eStatus"));

				purchaseOrder.setBunkerNo((String) row.get("bunkerNo"));
				purchaseOrder.setQuantity((String) row.get("quantity"));
				purchaseOrder.setFoquantity( ((BigDecimal)row.get("sfoquantity")).doubleValue());
				purchaseOrder.setGoquantity( ((BigDecimal)row.get("sgoquantity")).doubleValue());
				purchaseOrder.setVlsfoquantity( ((BigDecimal)row.get("vlsfoquantity")).doubleValue());
				purchaseOrder.setLsmgoquantity( ((BigDecimal)row.get("lsmgoquantity")).doubleValue());
			
				
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.searchQtyQuery, new Object[] { purchaseOrder.getPurchaseOrderNo() });
				for (Map row1 : rows1) {

					PurchaseOrderBean purchaseOrder1 = new PurchaseOrderBean();
					purchaseOrder1.setBunkerId((String) row1.get("bunkerId"));

					if (purchaseOrder1.getBunkerId().equals("BT001")) {

						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						System.out.println("CheckFuel" + purchaseOrder1.getBunkerId() + purchaseOrder.getBunkerQuotId());

						System.out.println("gasPurchaseOrderNo " + purchaseOrder.getPurchaseOrderNo());

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPricefromPO, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getPurchaseOrderNo());
						purchaseOrder1.setAmountUnit(Double.parseDouble(totalFuelPrice.toString()));

						List<Map<String, Object>> rowTypeFuel = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
								new Object[] { purchaseOrder.getRequestNo(), purchaseOrder1.getBunkerId() });
						for (Map fuel : rowTypeFuel) {
							purchaseOrder1.setTypeOfFuel((String) fuel.get("typeOfFuel"));
							purchaseOrder1.setQtyReq(Double.parseDouble(fuel.get("qtyReq").toString()));

							if ((String) fuel.get("grade") != null) {
								purchaseOrder1.setGrade((String) fuel.get("grade"));
							} else {
								purchaseOrder1.setGrade("-");
							}
						}
						fuelList.add(purchaseOrder1);

						supQtyFuel = purchaseOrder1.getQtySupplied();
						amountFuel = purchaseOrder1.getAmount();

					} else if (purchaseOrder1.getBunkerId().equals("BT002")) {

						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalFuelPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPricefromPO, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getPurchaseOrderNo());
						purchaseOrder1.setAmountUnit(Double.parseDouble(totalFuelPrice.toString()));

						List<Map<String, Object>> rowTypeGas = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getEditFuelList,
								new Object[] { purchaseOrder.getRequestNo(), purchaseOrder1.getBunkerId() });
						for (Map row2 : rowTypeGas) {
							purchaseOrder1.setTypeOfFuel((String) row2.get("typeOfFuel"));
							purchaseOrder1.setQtyReq(Double.parseDouble(row2.get("qtyReq").toString()));
							if ((String) row2.get("grade") != null) {
								purchaseOrder1.setGrade((String) row2.get("grade"));
							} else {
								purchaseOrder1.setGrade("-");
							}
						}
						fuelList.add(purchaseOrder1);

						supQtyGas = purchaseOrder1.getQtySupplied();
						amountGas = purchaseOrder1.getAmount();

					}

					else if (purchaseOrder1.getBunkerId().equals("BT005") || purchaseOrder1.getBunkerId().equals("BT006") || purchaseOrder1.getBunkerId().equals("BT015")) {
						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));

						String totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPricefromPO, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getPurchaseOrderNo());

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice.toString()));
						if (purchaseOrder1.getBunkerId().equals("BT005")) {
							purchaseOrder1.setTypeOfFuel("FO BARGING FEE");
						} else if (purchaseOrder1.getBunkerId().equals("BT006")) {
							purchaseOrder1.setTypeOfFuel("GO BARGING FEE");
						} else if (purchaseOrder1.getBunkerId().equals("BT015")) {
							purchaseOrder1.setTypeOfFuel("Barging Fee");
						}

						purchaseOrder1.setQtyReq(0);

						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						supQtyBarging = purchaseOrder1.getQtySupplied();
						amountBarging = purchaseOrder1.getAmount();
					} else if (purchaseOrder1.getBunkerId().equals("BT004")) {
						purchaseOrder1.setQtySupplied(Double.parseDouble(row1.get("quantity").toString()));

						purchaseOrder1.setAmount(Double.parseDouble(row1.get("totalAmount").toString()));
						purchaseOrder1.setAmount(Double.parseDouble("1"));
						String totalBargingPrice = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.selectPricefromPO, String.class, purchaseOrder1.getBunkerId(),
								purchaseOrder.getPurchaseOrderNo());

						purchaseOrder1.setAmountUnit(Double.parseDouble(totalBargingPrice.toString()));
						purchaseOrder1.setTypeOfFuel("MISCELLANEOUS");

						purchaseOrder1.setQtyReq(0);

						purchaseOrder1.setGrade("-");

						fuelList.add(purchaseOrder1);

						supQtyBarging = purchaseOrder1.getQtySupplied();
						amountBarging = purchaseOrder1.getAmount();
					}

				}
				double qty = supQtyFuel + supQtyGas + supQtyBarging;
				double amount = amountFuel + amountGas + amountBarging;
				purchaseOrder.setTotalBunkerQty(Double.parseDouble(new DecimalFormat("##.####").format(qty)));
				purchaseOrder.setTotalBunkerValue(Double.parseDouble(new DecimalFormat("##.##").format(amount)));
				purchaseOrder.setPurchaseTable(fuelList);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseOrder;
	}

//	@Override
//	public void updatePurchaseOrder(PurchaseOrderBean purchaseOrderBean) throws CustomException {
//
//		String invoiceNo = "";
//		String secCompanyCode = "";
//		try {
//
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//
//			purchaseOrderBean.setModifyBy(userDetails.getUserId());
//
//			// if(!"TP_VOYAGE".equalsIgnoreCase(purchaseOrderBean.getVoyage())){
//			if (!purchaseOrderBean.getVoyage().matches("TP_VOYAGE|ADHOC|REPOSITION")) {
//				String sectorQuery = "select SEC_COMPANY_CODE from sector_master where SECTOR_CODE=(select SECTOR_ID from voyage where VOYAGE_ID='" + purchaseOrderBean.getVoyage()
//						+ "')";
//				secCompanyCode = jdbcTemplate.queryForObject(sectorQuery, String.class);
//			} else {
//				secCompanyCode = "C0001";
//			}
//
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getCurCode, new Object[] { purchaseOrderBean.getBunkerQuotId() });
//			for (Map row : rows) {
//				purchaseOrderBean.setCurrencyCode((String) row.get("currencyCode"));
//				purchaseOrderBean.setExgRate(Double.parseDouble(row.get("exgRate").toString()));
//			}
//			System.out.println("Purchase Order No::::::::::" + purchaseOrderBean.getPurchaseOrderNo());
//			invoiceNo = checkUpdate(purchaseOrderBean.getPurchaseOrderNo());
//			System.out.println("invoiceNo::::::::::" + invoiceNo);
//			if (invoiceNo.equals("") || invoiceNo.equals(null)) {
//
//				String purchaseInvId = getPurchaseId(secCompanyCode);
//
//				calculateDueDate(purchaseOrderBean);
//
//				updateAddDtlTable(purchaseOrderBean, purchaseOrderBean.getSupplierDate(), purchaseInvId, secCompanyCode);
//
//				updateAddHdrTable(purchaseOrderBean, purchaseInvId);
//
//			} else {
//
//				jdbcTemplate.update(PurchaseOrderQueryUtil.delete_purchase_invoice_dtl, invoiceNo);
//				jdbcTemplate.update(PurchaseOrderQueryUtil.delete_purchase_invoice_hdr, invoiceNo);
//				jdbcTemplate.update(PurchaseOrderQueryUtil.delete_voyage_vessel_qty, invoiceNo);
//				jdbcTemplate.update(CommercialInvoiceQueryUtil.DELETE_COMMERCIAL_INVOICE, invoiceNo);
//
//				calculateDueDate(purchaseOrderBean);
//
//				updateAddDtlTable(purchaseOrderBean, purchaseOrderBean.getSupplierDate(), invoiceNo, secCompanyCode);
//
//				updateAddHdrTable(purchaseOrderBean, invoiceNo);
//
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	@Override
	public void updatePurchaseOrder(PurchaseOrderBean purchaseOrderBean) throws CustomException {

		String invoiceNo = "";
		String secCompanyCode = "";
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			purchaseOrderBean.setModifyBy(userDetails.getUserId());

			// if(!"TP_VOYAGE".equalsIgnoreCase(purchaseOrderBean.getVoyage())){
			if (!purchaseOrderBean.getVoyage().matches("TP_VOYAGE|ADHOC|REPOSITION")) {
				String sectorQuery = "select SEC_COMPANY_CODE from sector_master where SECTOR_CODE=(select SECTOR_ID from voyage where VOYAGE_ID='" + purchaseOrderBean.getVoyage()
						+ "')";
				secCompanyCode = jdbcTemplate.queryForObject(sectorQuery, String.class);
			} else {
				secCompanyCode = "C0001";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getCurCode, new Object[] { purchaseOrderBean.getBunkerQuotId() });
			for (Map row : rows) {
				purchaseOrderBean.setCurrencyCode((String) row.get("currencyCode"));
				purchaseOrderBean.setExgRate(Double.parseDouble(row.get("exgRate").toString()));
			}
			System.out.println("Purchase Order No::::::::::" + purchaseOrderBean.getPurchaseOrderNo());
			
			calculateDueDate(purchaseOrderBean);
			
			updateAddDtlTable(purchaseOrderBean);
			
			updateAddHdrTable(purchaseOrderBean);
			
//			invoiceNo = checkUpdate(purchaseOrderBean.getPurchaseOrderNo());
//			System.out.println("invoiceNo::::::::::" + invoiceNo);
//			if (invoiceNo.equals("") || invoiceNo.equals(null)) {
//
//				String purchaseInvId = getPurchaseId(secCompanyCode);
//
//				calculateDueDate(purchaseOrderBean);
//
//				updateAddDtlTable(purchaseOrderBean, purchaseOrderBean.getSupplierDate(), purchaseInvId, secCompanyCode);
//
//				updateAddHdrTable(purchaseOrderBean, purchaseInvId);
//
//			} else {
//
//				jdbcTemplate.update(PurchaseOrderQueryUtil.delete_purchase_invoice_dtl, invoiceNo);
//				jdbcTemplate.update(PurchaseOrderQueryUtil.delete_purchase_invoice_hdr, invoiceNo);
//				jdbcTemplate.update(PurchaseOrderQueryUtil.delete_voyage_vessel_qty, invoiceNo);
//				jdbcTemplate.update(CommercialInvoiceQueryUtil.DELETE_COMMERCIAL_INVOICE, invoiceNo);
//
//				calculateDueDate(purchaseOrderBean);
//
//				updateAddDtlTable(purchaseOrderBean, purchaseOrderBean.getSupplierDate(), invoiceNo, secCompanyCode);
//
//				updateAddHdrTable(purchaseOrderBean, invoiceNo);
//
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updatePurchaseOrder1(PurchaseOrderBean purchaseOrderBean) throws CustomException {

		String invoiceNo = "";
		String secCompanyCode = "";
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			// purchaseOrderBean.setModifyBy(userDetails.getUserId());
			jdbcTemplate.update(PurchaseOrderQueryUtil.UPDATE_PO, purchaseOrderBean.getNominationDate(), purchaseOrderBean.getInvoiceNo(), purchaseOrderBean.getPurchaseOrderNo());
			jdbcTemplate.update(PurchaseOrderQueryUtil.UPDATE_surveyor, Double.valueOf(purchaseOrderBean.getSurveyorFee()), Double.valueOf(purchaseOrderBean.getQuantity()),
					purchaseOrderBean.getFoquantity(), purchaseOrderBean.getGoquantity(), purchaseOrderBean.getVlsfoquantity(), purchaseOrderBean.getLsmgoquantity(), 
					purchaseOrderBean.getNominationDate(),purchaseOrderBean.getRemarks(), purchaseOrderBean.getInvoiceNo(), purchaseOrderBean.getBunkerConf());
			// int row3 =
			// jdbcTemplate.update(PurchaseOrderQueryUtil.UPDATE_PIN,purchaseOrderBean.getNominationDate(),purchaseOrderBean.getRemarks(),purchaseOrderBean.getPurchaseOrderNo());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String checkUpdate(String purchaseOrderNo) throws Exception {
		String purchaseInvoiceNo = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getInvoiceNo, new Object[] { purchaseOrderNo });
			for (Map row : rows) {
				purchaseInvoiceNo = (String) row.get("invoice_no");
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return purchaseInvoiceNo;
	}

	public String checkDraftInvoiceNo(String purchaseOrderNo) throws Exception {
		String purchaseInvoiceNo = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getDraftInvoiceNo, new Object[] { purchaseOrderNo });
			for (Map row : rows) {
				purchaseInvoiceNo = (String) row.get("invoice_no");
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return purchaseInvoiceNo;
	}

	public String getPurchaseId(String Location) throws CustomException {
		String invoiceNo = "";
		String fullYear = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getYear, String.class);
		String LocationName = "select location from company_master where company_code  ='" + Location + "'";
		Location = jdbcTemplate.queryForObject(LocationName, String.class);
		String sLocnName = Location.substring(0, 2);
		String sPINstartingNo = "", sPINLocn = "", sPINLocnLike = "";
		if (!sLocnName.equalsIgnoreCase("DU")) {
			// SIPIN16, SIPIN16%
			String sIndex = sLocnName + "MPIN" + fullYear.substring(2);
			String sIndexWithPer = sLocnName + "MPIN" + fullYear.substring(2) + "%";
			int sindexLength = sIndex.length() + 1;
			sPINstartingNo = sLocnName + "MPIN" + fullYear.substring(2);
			sPINLocn = sLocnName + "MPIN";
			sPINLocnLike = sLocnName + "MPIN" + fullYear.substring(2) + "%";
			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO, new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike }, String.class);
		} else {
			String sIndex = "MPIN" + fullYear.substring(2);
			String sIndexWithPer = "MPIN" + fullYear.substring(2) + "%";
			int sindexLength = sIndex.length() + 1;
			sPINstartingNo = "MPIN" + fullYear.substring(2);
			sPINLocn = "MPIN";
			sPINLocnLike = "MPIN" + fullYear.substring(2) + "%";

			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO_DUBAI, new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike },
					String.class);
		}

		return invoiceNo;
	}

	/*
	 * public String getPurchaseId(String secCompanyCode) throws Exception {
	 * 
	 * String pin = ""; String maxPinId = ""; try {
	 * 
	 * String companyLocation =
	 * "select country from company_master where company_code = '" +
	 * secCompanyCode + "'"; String locationName =
	 * jdbcTemplate.queryForObject(companyLocation, String.class); String
	 * companyLocName = locationName.substring(0, 2);
	 * 
	 * if (!"DU".equals(companyLocName)) {
	 * 
	 * maxPinId = "Select  '" + companyLocName +
	 * "PIN' || ABS(to_char(current_date,'YY')) || " +
	 * "nvl(lpad(to_char(max(to_number(substr(INVOICE_NO,LENGTH('" +
	 * companyLocName + "PIN'" + " || ABS(to_char(current_date,'YY')))+1)))+1),"
	 * + "decode(length(to_char(max(to_number(substr(INVOICE_NO," + "LENGTH('" +
	 * companyLocName + "PIN' || " +
	 * "ABS(to_char(current_date,'YY')))+1)))+1)),1,5,2,5,3,5,4,5,5,5," +
	 * "length(to_char(max(to_number(substr(INVOICE_NO," + "LENGTH('" +
	 * companyLocName + "PIN'" +
	 * " || ABS(to_char(current_date,'YY')))+1)))+1))),'0'),'00001') " +
	 * "from purchase_invoice_hdr	" + "where INVOICE_NO like '" +
	 * companyLocName + "PIN' || ABS(to_char(current_date,'YY')) || '%'";
	 * 
	 * } else {
	 * 
	 * maxPinId = "Select  'PIN' || ABS(to_char(current_date,'YY')) || " +
	 * "nvl(lpad(to_char(max(to_number(substr(INVOICE_NO,LENGTH('PIN' || ABS(to_char(current_date,'YY')))+1)))+1),"
	 * +
	 * "decode(length(to_char(max(to_number(substr(INVOICE_NO,LENGTH('PIN' || "
	 * + "ABS(to_char(current_date,'YY')))+1)))+1)),1,5,2,5,3,5,4,5,5,5," +
	 * "length(to_char(max(to_number(substr(INVOICE_NO," +
	 * "LENGTH('PIN' || ABS(to_char(current_date,'YY')))+1)))+1))),'0'),'00001') "
	 * +
	 * "from purchase_invoice_hdr	where INVOICE_NO like 'PIN' || ABS(to_char(current_date,'YY')) || '%'"
	 * ;
	 * 
	 * }
	 * 
	 * 
	 * pin = jdbcTemplate.queryForObject(maxPinId, String.class);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * return pin;
	 * 
	 * }
	 */

	private void calculateDueDate(PurchaseOrderBean purchaseOrderBean) throws Exception {

		ResultSet rs = null;
		PreparedStatement pst1 = null;
		ResultSet rs1 = null;
		int creditPeriod = 0;
		try {

			creditPeriod = jdbcTemplate.queryForInt(PurchaseOrderQueryUtil.getCreditTerms, purchaseOrderBean.getSupplierCode());

			String query = "select to_char(to_date('" + purchaseOrderBean.getSupplierDate() + "'," + "'dd/mm/yyyy')+" + creditPeriod + ",'dd/mm/yyyy') as dates ";

			String rows = jdbcTemplate.queryForObject(query, String.class);
			purchaseOrderBean.setDueDate(rows);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void updateAddHdrTable(PurchaseOrderBean purchaseOrderBean, String purchaseInvId, String draftpurchaseInvId, String sectorCompanyCode) throws Exception {
		String remarks = null;
		PurchaseOrderBean bean = new PurchaseOrderBean();
		try {

			if (purchaseOrderBean.getRemarks() != null) {
				remarks = purchaseOrderBean.getRemarks().toUpperCase();
			}
			// jdbcTemplate.update(PurchaseOrderQueryUtil.update_po_bunker_supplied,
			// purchaseOrderBean.getBndNo(),purchaseOrderBean.getSupplierDate(),
			// purchaseOrderBean.getDueDate(),
			// purchaseOrderBean.getModifyBy(), remarks, purchaseInvId,
			// purchaseOrderBean.getPhysicalSupplier(),
			// purchaseOrderBean.getNominationDate(),
			// Double.parseDouble(purchaseOrderBean.getMarketRate()),
			// Integer.parseInt(purchaseOrderBean.getDueDays()),
			// purchaseOrderBean.getPurchaseOrderNo());

			jdbcTemplate.update(PurchaseOrderQueryUtil.update_po_bunker_supplied_pin, remarks, purchaseInvId, purchaseOrderBean.getPurchaseOrderNo());

			/*
			 * UserDetail userDetails = (UserDetail)
			 * SecurityContextHolder.getContext().getAuthentication(). getPrincipal();
			 * UserLog userLog = userlogDao.userLogForUpdate(bean, purchaseOrderBean,
			 * purchaseOrderBean.getPurchaseOrderNo(), userDetails.getUserId());
			 */ } catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void updateAddHdrSingaporeVoyTable(PurchaseOrderBean purchaseOrderBean, String purchaseInvId, String draftpurchaseInvId, String sectorCompanyCode) throws Exception {
		String remarks = null;
		PurchaseOrderBean bean = new PurchaseOrderBean();
		try {

			if (purchaseOrderBean.getRemarks() != null) {
				remarks = purchaseOrderBean.getRemarks().toUpperCase();
			}
			// jdbcTemplate.update(PurchaseOrderQueryUtil.update_po_bunker_supplied,
			// purchaseOrderBean.getBndNo(),purchaseOrderBean.getSupplierDate(),
			// purchaseOrderBean.getDueDate(),
			// purchaseOrderBean.getModifyBy(), remarks, purchaseInvId,
			// purchaseOrderBean.getPhysicalSupplier(),
			// purchaseOrderBean.getNominationDate(),
			// Double.parseDouble(purchaseOrderBean.getMarketRate()),
			// Integer.parseInt(purchaseOrderBean.getDueDays()),
			// purchaseOrderBean.getPurchaseOrderNo());

			jdbcTemplate.update(PurchaseOrderQueryUtil.update_po_bunker_supplied_pin, remarks, draftpurchaseInvId, purchaseOrderBean.getPurchaseOrderNo());

			/*
			 * UserDetail userDetails = (UserDetail)
			 * SecurityContextHolder.getContext().getAuthentication(). getPrincipal();
			 * UserLog userLog = userlogDao.userLogForUpdate(bean, purchaseOrderBean,
			 * purchaseOrderBean.getPurchaseOrderNo(), userDetails.getUserId());
			 */ } catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	
	private void updateAddHdrTable(PurchaseOrderBean purchaseOrderBean) throws Exception {
		String remarks = null;
		PurchaseOrderBean bean = new PurchaseOrderBean();
		try {

			if (purchaseOrderBean.getRemarks() != null) {
				remarks = purchaseOrderBean.getRemarks().toUpperCase();
			}
			
			if (purchaseOrderBean.getSupplierDate() == null 
			        || purchaseOrderBean.getSupplierDate().trim().isEmpty()) {
			    purchaseOrderBean.setSupplierDate(null);
			}

			jdbcTemplate.update(PurchaseOrderQueryUtil.update_po_bunker_supplied, purchaseOrderBean.getBndNo(), purchaseOrderBean.getCreditNo(), purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getDueDate(),
					purchaseOrderBean.getModifyBy(), remarks, null, purchaseOrderBean.getPhysicalSupplier(), purchaseOrderBean.getNominationDate(),
					Double.parseDouble(purchaseOrderBean.getMarketRate()), Integer.parseInt(purchaseOrderBean.getDueDays()), purchaseOrderBean.getPortSubField(), purchaseOrderBean.getPurchaseOrderNo());

			/*
			 * UserDetail userDetails = (UserDetail)
			 * SecurityContextHolder.getContext().getAuthentication(). getPrincipal();
			 * UserLog userLog = userlogDao.userLogForUpdate(bean, purchaseOrderBean,
			 * purchaseOrderBean.getPurchaseOrderNo(), userDetails.getUserId());
			 */ 
        } catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	public String getPCNRefernceNo(String sCompanyCode, String sInvoiceNo) {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = sInvoiceNo;
		}

		return refno;
	}

	public String getRefernceNo(String sCompanyCode, String sInvoiceNo) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = sInvoiceNo;
		}

		return refno;
	}

	private void updateAddDtlTable(PurchaseOrderBean purchaseOrderBean, String supplierDate, String purchaseInvId, String draftPurchaseInvId, String secCompanyCode)

			throws Exception {
		double supplyQtyAmt = 0;
		double FoBarFee = 0.0;
		double GoBarFee = 0.0;
		double bargingFee = 0.0;
		double miscelleneous = 0.0;
		double creditNote = 0.0;
		String shortDetailsHdr = "";
		String shortDetailsDtl = "";
		double tempExRate = 3.6725;
		int slNo = 1;
		String sector = "";

		try {
			PurchaseOrderBean bean = new PurchaseOrderBean();
			NumberFormat number = NumberFormat.getInstance();
			number.setMaximumFractionDigits(2);

			String vendorAcctHeadCode = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.vendorAcctHeadCode, String.class, purchaseOrderBean.getSupplierCode());
			String vendorName = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.vendorName, String.class, purchaseOrderBean.getSupplierCode());

			String gfsvendorAcctHeadCode = "VGLO0005";
			
			String createdBy  = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getPurchaseOrderCreatedBy,new Object[]{purchaseOrderBean.getPurchaseOrderNo()},String.class);;

			// String vesselacctCode =
			// jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.vesselAcctHeadCode,
			// String.class, purchaseOrderBean.getVesselId());

			// if(!"TP_VOYAGE".equalsIgnoreCase(purchaseOrderBean.getVoyage())){
			if (!purchaseOrderBean.getVoyage().matches("TP_VOYAGE|ADHOC|REPOSITION")) {

				sector = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getSectorCode, String.class, purchaseOrderBean.getVoyage());

			} else {
				sector = "C0001";
			}

			for (PurchaseOrderBean objBean : purchaseOrderBean.getPurchaseTable()) {

			}

			// code added for refernece number
			String sRefNo = getRefernceNo(secCompanyCode, purchaseInvId);
			
			//Included logic to post supplier as MARSALINER for Singapore voyage related PO's 

			jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceHdr, purchaseInvId, purchaseOrderBean.getPurchaseOrderNo(), vendorAcctHeadCode,
			        purchaseOrderBean.getDueDate(), purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(),
			        purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf(), purchaseOrderBean.getRemarks(), purchaseOrderBean.getSupplyDate(),
			        purchaseOrderBean.getTotalBunkerValue() * purchaseOrderBean.getExgRate(), purchaseOrderBean.getTotalBunkerValue(), secCompanyCode,
			        createdBy,purchaseOrderBean.getModifyBy(), purchaseOrderBean.getVessel(), purchaseOrderBean.getVoyage(), sector, sRefNo, AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, (purchaseOrderBean.getTotalBunkerValue() * 3.6725));

			String company = "";

			if ("C0001".equalsIgnoreCase(secCompanyCode)) {
				company = "Marsa Liner Shipping LLC";
			} else {
				company = "Marsa Liner Shipping LLC";
			}

			String[] out = purchaseOrderBean.getSupplierDate().split("/");

			String commercialInvNo = jdbcTemplate.queryForObject(CommercialInvoiceQueryUtil.GENERATE_AUTO_NUMBER, String.class);
			jdbcTemplate.update(CommercialInvoiceQueryUtil.ADD_COMMERCIAL_INV,
					new Object[] { commercialInvNo, out[2], purchaseOrderBean.getRemarks(),
							CommonUtil.stringToSqlDate(purchaseOrderBean.getSupplierDate(), CommonUtil.DISPLAY_DATE_FORMAT1), company, purchaseOrderBean.getVessel(), purchaseInvId,
							purchaseOrderBean.getTotalBunkerValue(), purchaseOrderBean.getVoyage(),
							purchaseOrderBean.getRequestNo() + " - " + purchaseOrderBean.getBunkerConf() + " - " + purchaseOrderBean.getPurchaseOrderNo(),
							purchaseOrderBean.getModifyBy() });

			List<PurchaseOrderBean> purchaseList = new ArrayList();
			purchaseList = purchaseOrderBean.getPurchaseTable();
			Iterator ite = purchaseList.iterator();

			double qtyReq = 0.0;
			jdbcTemplate.update("delete from po_bunker_supplied_dtl where purchase_order_no=? and bunker_type_id in ('BT004','BT005','BT006','BT013','BT015')", purchaseOrderBean.getPurchaseOrderNo());
			jdbcTemplate.update("delete from bunker_quotation_dtl where request_no=? and supplier_quot_id = ? and bunker_type_id in ('BT004','BT005','BT006','BT013','BT015')",
					purchaseOrderBean.getRequestNo(), purchaseOrderBean.getBunkerQuotId());

			while (ite.hasNext()) {
				PurchaseOrderBean purchaseOrderBean1 = (PurchaseOrderBean) ite.next();
				if (!purchaseOrderBean1.getBunkerId().equals("BT004") && !purchaseOrderBean1.getBunkerId().equals("BT005") && !purchaseOrderBean1.getBunkerId().equals("BT006") && !purchaseOrderBean1.getBunkerId().equals("BT013") && !purchaseOrderBean1.getBunkerId().equals("BT015")) {

					int upCnt = jdbcTemplate.update(PurchaseOrderQueryUtil.update_po_bunker_supplied_Dtl, purchaseOrderBean1.getQtyReq(), purchaseOrderBean1.getQtySupplied(),
							purchaseOrderBean1.getQtySupplied() * purchaseOrderBean1.getAmountUnit() * purchaseOrderBean.getExgRate(),
							purchaseOrderBean1.getQtySupplied() * purchaseOrderBean1.getAmountUnit(), purchaseOrderBean1.getMarketRateDtl(), purchaseOrderBean1.getBwPlattsPort(), purchaseOrderBean.getPurchaseOrderNo(), purchaseOrderBean1.getBunkerId());
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					UserLog userLog = userlogDao.userLogForUpdate(bean, purchaseOrderBean1, purchaseOrderBean.getPurchaseOrderNo(), userDetails.getUserId());

					System.out.println(purchaseOrderBean1.getAmount());
				} else if (purchaseOrderBean1.getBunkerId().equals("BT004") || purchaseOrderBean1.getBunkerId().equals("BT005") || purchaseOrderBean1.getBunkerId().equals("BT006") || purchaseOrderBean1.getBunkerId().equals("BT013") || purchaseOrderBean1.getBunkerId().equals("BT015")) {
					String genPOSupplierCode = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genPOSupplierId, String.class);
					// jdbcTemplate.update("delete from po_bunker_supplied_dtl
					// where purchase_order_no=? and bunker_type_id=?",
					// purchaseOrderBean.getPurchaseOrderNo(),purchaseOrderBean1.getBunkerId());
					// public static final String insertpoBunkerDtl = "insert
					// into
					// po_bunker_supplied_dtl(PURCHASE_ORDER_NO,BUNKER_TYPE_ID,
					// QUANTITY,AMOUNT_LOCAL,AMOUNT_USD,GRADE,PO_SUPPLIER_CODE)
					// "
					// + "values (?,?,?,?,?,?,?) ";
					// Double.parseDouble(df.format(purchaseOrder2.getTotalBunkerValue()
					// * purchaseOrder.getExgRate())
					jdbcTemplate.update(BunkerRateQueryUtil.insertpoBunkerDtl, purchaseOrderBean.getPurchaseOrderNo(), purchaseOrderBean1.getBunkerId(),
							purchaseOrderBean1.getQtyReq(), purchaseOrderBean1.getQtySupplied(), purchaseOrderBean1.getAmountUnit() * purchaseOrderBean.getExgRate(), purchaseOrderBean1.getAmountUnit(),
							purchaseOrderBean1.getGrade(), genPOSupplierCode);
					/*
					 * UserDetail userDetails = (UserDetail)
					 * SecurityContextHolder.getContext().getAuthentication(). getPrincipal();
					 * UserLog userLog = userlogDao.userLogForUpdate(bean, purchaseOrderBean1,
					 * purchaseOrderBean.getPurchaseOrderNo(), userDetails.getUserId());
					 */

					// jdbcTemplate.update("delete from bunker_quotation_dtl
					// where request_no=?and bunker_type_id=?",
					// purchaseOrderBean.getBunkerQuotId(),purchaseOrderBean1.getBunkerId());
					// public static final String ADDBUNKERQUOTATION_DTL =
					// "insert into Bunker_Quotation_Dtl
					// (SUPPLIER_QUOT_ID,BUNKER_TYPE_ID,RATE_LOCAL_CUR,RATE_USD,ACTIVE,REQUEST_NO,BARGING_TYPE)
					// values (?,?,?,?,?,?,?)";
					int psCount = jdbcTemplate.queryForObject(BunkerRateQueryUtil.CHECKBUNKERQUOTATION_DTL_EXIST, new Object[] { purchaseOrderBean.getBunkerQuotId(),purchaseOrderBean1.getBunkerId(),purchaseOrderBean.getRequestNo() }, Integer.class);
					if (psCount == 0) {
						jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL1, purchaseOrderBean.getBunkerQuotId(), purchaseOrderBean1.getBunkerId(),
								purchaseOrderBean1.getAmountUnit() * purchaseOrderBean.getExgRate(), purchaseOrderBean1.getAmountUnit(), "Y", purchaseOrderBean.getRequestNo(), "L");
					}
				}
				/* if (purchaseOrderBean1.getBunkerId().equals("BT005") || purchaseOrderBean1.getBunkerId().equals("BT006")) {
					qtyReq += purchaseOrderBean1.getAmountUnit();
				} else {
					qtyReq += purchaseOrderBean1.getQtyReq() * purchaseOrderBean1.getAmountUnit();
				} */
				
				qtyReq += purchaseOrderBean1.getQtyReq() * purchaseOrderBean1.getAmountUnit();
				
				if (purchaseOrderBean1.getBunkerId().matches("BT001|BT011")) {
					if (purchaseOrderBean1.getQtyReq() > purchaseOrderBean1.getQtySupplied()) {

						double shortQty = purchaseOrderBean1.getQtyReq() - purchaseOrderBean1.getQtySupplied();

						supplyQtyAmt = shortQty * purchaseOrderBean1.getAmountUnit();

						String shortUsdAmt = "-" + String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));
						String shortLocalAmt = "-" + String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(shortQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT001::::IF:::" + secCompanyCode);
							jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, shortDetailsDtl,
									purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt),
									purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode,
									// acctHeadCode
									purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(shortUsdAmt)* tempExRate );							
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), shortQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() < purchaseOrderBean1.getQtySupplied()) {

						double excessQty = purchaseOrderBean1.getQtySupplied() - purchaseOrderBean1.getQtyReq();

						supplyQtyAmt = excessQty * purchaseOrderBean1.getAmountUnit();

						String excessUsdAmt = String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));

						String excessLocalAmt = String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(excessQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT001:::::ELSE:IF:" + secCompanyCode);
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, shortDetailsDtl,
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode,
								// acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(excessUsdAmt)* tempExRate );
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), excessQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() == purchaseOrderBean1.getQtySupplied()) {
						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
					}
				} else if (purchaseOrderBean1.getBunkerId().matches("BT012")) {
					if (purchaseOrderBean1.getQtyReq() > purchaseOrderBean1.getQtySupplied()) {

						double shortQty = purchaseOrderBean1.getQtyReq() - purchaseOrderBean1.getQtySupplied();

						supplyQtyAmt = shortQty * purchaseOrderBean1.getAmountUnit();

						String shortUsdAmt = "-" + String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));
						String shortLocalAmt = "-" + String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(shortQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT001::::IF:::" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								shortDetailsDtl, purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(shortLocalAmt),
								Double.parseDouble(shortUsdAmt), purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector,
								AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode, // acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(shortUsdAmt)* tempExRate);
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), shortQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() < purchaseOrderBean1.getQtySupplied()) {

						double excessQty = purchaseOrderBean1.getQtySupplied() - purchaseOrderBean1.getQtyReq();

						supplyQtyAmt = excessQty * purchaseOrderBean1.getAmountUnit();

						String excessUsdAmt = String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));

						String excessLocalAmt = String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(excessQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT001:::::ELSE:IF:" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								shortDetailsDtl, purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(excessLocalAmt),
								Double.parseDouble(excessUsdAmt), purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector,
								AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode, // acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(excessUsdAmt)* tempExRate);
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), excessQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() == purchaseOrderBean1.getQtySupplied()) {
						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
					}
				}  else if (purchaseOrderBean1.getBunkerId().matches("BT019")) {
					if (purchaseOrderBean1.getQtyReq() > purchaseOrderBean1.getQtySupplied()) {

						double shortQty = purchaseOrderBean1.getQtyReq() - purchaseOrderBean1.getQtySupplied();

						supplyQtyAmt = shortQty * purchaseOrderBean1.getAmountUnit();

						String shortUsdAmt = "-" + String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));
						String shortLocalAmt = "-" + String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(shortQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT001::::IF:::" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								shortDetailsDtl, purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(shortLocalAmt),
								Double.parseDouble(shortUsdAmt), purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector,
								AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode, // acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(shortUsdAmt)* tempExRate);
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), shortQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() < purchaseOrderBean1.getQtySupplied()) {

						double excessQty = purchaseOrderBean1.getQtySupplied() - purchaseOrderBean1.getQtyReq();

						supplyQtyAmt = excessQty * purchaseOrderBean1.getAmountUnit();

						String excessUsdAmt = String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));

						String excessLocalAmt = String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(excessQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT001:::::ELSE:IF:" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								shortDetailsDtl, purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(excessLocalAmt),
								Double.parseDouble(excessUsdAmt), purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector,
								AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode, // acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(excessUsdAmt)* tempExRate);
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), excessQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH,
								slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() == purchaseOrderBean1.getQtySupplied()) {
						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "FUEL QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
					}
				} else if (purchaseOrderBean1.getBunkerId().matches("BT002")) {
					if (purchaseOrderBean1.getQtyReq() > purchaseOrderBean1.getQtySupplied()) {

						double shortQty = purchaseOrderBean1.getQtyReq() - purchaseOrderBean1.getQtySupplied();

						supplyQtyAmt = shortQty * purchaseOrderBean1.getAmountUnit();

						String shortUsdAmt = "-" + String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));

						String shortLocalAmt = "-" + String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(shortQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT002::ELSEIF:::::" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, shortDetailsDtl,
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode,
								// acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(shortUsdAmt)* tempExRate);
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), shortQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() < purchaseOrderBean1.getQtySupplied()) {

						double excessQty = purchaseOrderBean1.getQtySupplied() - purchaseOrderBean1.getQtyReq();

						supplyQtyAmt = excessQty * purchaseOrderBean1.getAmountUnit();

						String excessUsdAmt = String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));

						String excessLocalAmt = String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(excessQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT002::ELSE:::::" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, shortDetailsDtl,
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode,
								// acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(excessUsdAmt)* tempExRate);
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), excessQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() == purchaseOrderBean1.getQtySupplied()) {
						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
					}
				}else if (purchaseOrderBean1.getBunkerId().matches("BT010")) { //LS MGO
					if (purchaseOrderBean1.getQtyReq() > purchaseOrderBean1.getQtySupplied()) {

						double shortQty = purchaseOrderBean1.getQtyReq() - purchaseOrderBean1.getQtySupplied();

						supplyQtyAmt = shortQty * purchaseOrderBean1.getAmountUnit();

						String shortUsdAmt = "-" + String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));

						String shortLocalAmt = "-" + String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(shortQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT002::ELSEIF:::::" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.LOW_SULPHUR_GAS_OIL_PURCHASE_ORDER_AH, shortDetailsDtl,
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode,
								// acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(shortUsdAmt)* tempExRate);
						

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(shortLocalAmt), Double.parseDouble(shortUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), shortQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_GAS_OIL_PURCHASE_ORDER_AH, slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() < purchaseOrderBean1.getQtySupplied()) {

						double excessQty = purchaseOrderBean1.getQtySupplied() - purchaseOrderBean1.getQtyReq();

						supplyQtyAmt = excessQty * purchaseOrderBean1.getAmountUnit();

						String excessUsdAmt = String.valueOf(number.format(supplyQtyAmt).replaceAll(",", ""));

						String excessLocalAmt = String.valueOf(number.format(supplyQtyAmt * purchaseOrderBean.getExgRate()).replaceAll(",", ""));

						shortDetailsDtl = "QTY " + String.valueOf(number.format(excessQty)) + " * " + purchaseOrderBean1.getAmountUnit() + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf();

						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
						System.out.println(":secCompanyCode:BT002::ELSE:::::" + secCompanyCode);
						
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.LOW_SULPHUR_GAS_OIL_PURCHASE_ORDER_AH, shortDetailsDtl,
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, slNo, secCompanyCode,
								// acctHeadCode
								purchaseOrderBean.getVesselId(), sRefNo,Double.parseDouble(excessUsdAmt)* tempExRate);
					

						jdbcTemplate.update(PurchaseOrderQueryUtil.insert_voyage_vessel_qty, purchaseInvId, purchaseOrderBean.getSupplierDate(), purchaseOrderBean.getVoyage(),
								purchaseOrderBean.getVesselId(), Double.parseDouble(excessLocalAmt), Double.parseDouble(excessUsdAmt), purchaseOrderBean.getCurrencyCode(),
								purchaseOrderBean.getExgRate(), excessQty, AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, AccountsConstants.LOW_SULPHUR_GAS_OIL_PURCHASE_ORDER_AH, slNo);

						slNo = slNo + 1;

					} else if (purchaseOrderBean1.getQtyReq() == purchaseOrderBean1.getQtySupplied()) {
						if (shortDetailsHdr.equals("")) {
							shortDetailsHdr = "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						} else {
							shortDetailsHdr = shortDetailsHdr + " - " + "GAS QTY " + purchaseOrderBean1.getQtyReq() + " * " + purchaseOrderBean1.getAmountUnit();
						}
					}
				}
			}

//			String oldjournalNo = "";
//
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getJVNo, new Object[] { purchaseOrderBean.getPurchaseOrderNo() });
//			for (Map row : rows) {
//				oldjournalNo = (String) row.get("jvNo");
//			}
//
//			//jdbcTemplate.update("delete from journalvoucher_dtl where journal_no = ?", new Object[] { journalNo });
//			
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			
//			String journalNo = generateJournalNumber(secCompanyCode);
//			String refernceNo = getRefernceNoJV(secCompanyCode, journalNo);
//			System.out.println(":journalVoucherNo:::::::" + journalNo);
//			
//			String createdBy  = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getPurchaseOrderCreatedBy,new Object[]{purchaseOrderBean.getPurchaseOrderNo()},String.class);;
//
//			System.out.println(journalNo);
//			int slno = 0;
//			String bunkerTypeid = "";
//
//			List<Map<String, Object>> rowJV = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.GET_BUNKER_DTL,
//					new Object[] { purchaseOrderBean.getPurchaseOrderNo(), purchaseOrderBean.getPurchaseOrderNo() });
//
//			for (Map<String, Object> row1 : rowJV) {
//				String bunkerTypeId1 = (String) row1.get("bunker_type_id");
//				if (bunkerTypeId1.matches("BT004|BT013|BT015")) {
//					bunkerTypeid = bunkerTypeId1;
//				}
//
//			}
//			if (bunkerTypeid.matches("BT004|BT013|BT015")) {
//				jdbcTemplate.update(BunkerRateQueryUtil.insertJVHdr_New, journalNo,purchaseOrderBean.getPurchaseOrderNo(), secCompanyCode, createdBy, userDetails.getUserId(),refernceNo);
//			}
//			
//			for (Map<String, Object> row : rowJV) {
//				DecimalFormat df = new DecimalFormat("#.00");
//
//				String voyage = (String) row.get("voyage_id");
//				String vessel = (String) row.get("vessel_id");
//				String port = (String) row.get("supplied_port");
//				String bunkerReqId = (String) row.get("bun_req_no");
//				String bunkerRefNo = (String) row.get("bun_ref_no");
//				String bunkerQuoNo = (String) row.get("bun_quo_no");
//				String supplierId = (String) row.get("supplier_id");
//				String bunkerTypeId = (String) row.get("bunker_type_id");
//				String quantity = (String) row.get("quantity_delivered");
//				double rateLocal = Double.parseDouble((String) row.get("rate_local_cur"));
//				double rateUsd = Double.parseDouble((String) row.get("rate_usd"));
//				String currency = (String) row.get("vendor_curr_code");
//				String companyCode = (String) row.get("company_code");
//				
//				if (bunkerTypeId.matches("BT004|BT013|BT015")) {
//					
//				if (bunkerTypeId.matches("BT001|BT005|BT011")) { // Fuel
//					// Oil
//					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, currency,
//							Double.parseDouble(df.format(rateUsd / rateLocal)),
//							Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))), 0,
//							purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//							Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), 0, ++slno, companyCode);
//					//Included logic to post supplier as MARSALINER for Singapore voyage related PO's 
//					if (secCompanyCode.equalsIgnoreCase("C0028")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//								purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//								0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//					} else {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//								0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//					}
//				} else if (bunkerTypeId.matches("BT012")) { // low sulphur Fuel
//					// Oil
//					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, currency,
//							Double.parseDouble(df.format(rateUsd / rateLocal)),
//							Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))), 0,
//							purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//							Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), 0, ++slno, companyCode);
//					if (secCompanyCode.equalsIgnoreCase("C0028")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//								purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//								0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//					} else {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//								0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//					}
//				} else if (bunkerTypeId.matches("BT002|BT006|BT010")) {
//					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, currency,
//							Double.parseDouble(df.format(rateUsd / rateLocal)),
//							Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))), 0,
//							purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//							Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), 0, ++slno, companyCode);
//					if (secCompanyCode.equalsIgnoreCase("C0028")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//								purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//								0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//					} else {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//								0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//					}
//				} else if (bunkerTypeId.matches("BT004|BT015")) {
//					String bunkerTypeID = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_other_bunker_types, String.class, purchaseOrderBean.getPurchaseOrderNo());
//					if (bunkerTypeID.contains("BT012")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)),
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))), 0,
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), 0, ++slno, companyCode);
//						if (secCompanyCode.equalsIgnoreCase("C0028")) {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//									purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//									0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//						} else {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//									purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//									0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//						}
//					} else if (bunkerTypeID.contains("BT002") || bunkerTypeID.contains("BT010")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)),
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))), 0,
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), 0, ++slno, companyCode);
//						if (secCompanyCode.equalsIgnoreCase("C0028")) {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//									purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//									0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//						} else {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//									purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//									0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//						}
//					} else if (bunkerTypeID.contains("BT001") || bunkerTypeID.contains("BT011")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)),
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))), 0,
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//								Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), 0, ++slno, companyCode);
//						if (secCompanyCode.equalsIgnoreCase("C0028")) {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//									purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//									0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//						} else {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal)))),
//									purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//									0, Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal)), ++slno, companyCode);
//						}
//					}
//				} else if (bunkerTypeId.matches("BT013")) {
//					String bunkerTypeID = jdbcTemplate.queryForObject(BunkerRateQueryUtil.get_other_bunker_types, String.class, purchaseOrderBean.getPurchaseOrderNo());
//					if (bunkerTypeID.contains("BT012")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.LOW_SULPHUR_FUEL_OIL_PURCHASE_ORDER_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)),
//								-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))), 0,
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//								-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), 0, ++slno, companyCode);
//						if (secCompanyCode.equalsIgnoreCase("C0028")) {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))),
//									purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//									0, -Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), ++slno, companyCode);
//						} else {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))),
//									purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//									0, -Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), ++slno, companyCode);
//						}
//					} else if (bunkerTypeID.contains("BT002") || bunkerTypeID.contains("BT010")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.GAS_OIL_PURCHASE_ORDER_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)),
//								-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))), 0,
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//								-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), 0, ++slno, companyCode);
//						if (secCompanyCode.equalsIgnoreCase("C0028")) {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))),
//									purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//									0, -Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), ++slno, companyCode);
//						} else {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))),
//									purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//									0, -Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), ++slno, companyCode);
//						}
//					} else if (bunkerTypeID.contains("BT001") || bunkerTypeID.contains("BT011")) {
//						jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.FUEL_OIL_PURCHASE_ORDER_AH, currency,
//								Double.parseDouble(df.format(rateUsd / rateLocal)),
//								-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))), 0,
//								purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.FUEL_TYPE_PURCHASE_ORDER_SG, vessel, // acctHeadCode,
//								-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), 0, ++slno, companyCode);
//						if (secCompanyCode.equalsIgnoreCase("C0028")) {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))),
//									purchaseOrderBean.getPurchaseOrderNo()+ " - "+ vendorAcctHeadCode+"-"+vendorName, "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, gfsvendorAcctHeadCode, // acctHeadCode,
//									0, -Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), ++slno, companyCode);
//						} else {
//							jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, journalNo, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, currency,
//									Double.parseDouble(df.format(rateUsd / rateLocal)), 0,
//									-Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal * Double.parseDouble(df.format(rateUsd / rateLocal))))),
//									purchaseOrderBean.getPurchaseOrderNo(), "", voyage, vessel, "", AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, vendorAcctHeadCode, // acctHeadCode,
//									0, -Math.abs(Double.parseDouble(df.format(Double.parseDouble(quantity) * rateLocal))), ++slno, companyCode);
//						}
//					}
//				}
//				
//				}
//			}

			jdbcTemplate.update("delete from general_ledger where particulars = ? and sl_no = 0", new Object[] { purchaseInvId });
			
				savecreditHeaderProcedureCall(purchaseOrderBean, purchaseInvId, secCompanyCode, sRefNo, vendorAcctHeadCode);
			
			boolean check = true;

			if (check) {
				
					jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
							shortDetailsHdr + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf(),
							purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), qtyReq * purchaseOrderBean.getExgRate(), qtyReq, purchaseOrderBean.getVesselId(),
							purchaseOrderBean.getVoyage(), sector, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, slNo, secCompanyCode, // acctHeadCode,
							vendorAcctHeadCode, sRefNo,(qtyReq)* tempExRate );	
				
				slNo = slNo + 1;
			}
			
			List<PurchaseOrderBean> purchaseListFOGO = new ArrayList();
			purchaseListFOGO = purchaseOrderBean.getPurchaseTable();
			Iterator iteFOGO = purchaseListFOGO.iterator();
			while (iteFOGO.hasNext()) {
				PurchaseOrderBean purchaseOrderBean1 = (PurchaseOrderBean) iteFOGO.next();
				if (purchaseOrderBean1.getBunkerId().equals("BT005")) {
					FoBarFee = purchaseOrderBean1.getAmountUnit();

					
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								"FO Barging Fee " + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - "
										+ purchaseOrderBean.getBunkerConf(),
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), (FoBarFee) * purchaseOrderBean.getExgRate(), (FoBarFee),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, slNo, secCompanyCode,
								// acctHeadCode,
								vendorAcctHeadCode, sRefNo,(FoBarFee)* tempExRate );
					
					slNo = slNo + 1;
					check = false;
				} else if (purchaseOrderBean1.getBunkerId().equals("BT006")) {
					GoBarFee = purchaseOrderBean1.getAmountUnit();

					
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								"GO Barging Fee " + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - "
										+ purchaseOrderBean.getBunkerConf(),
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), (GoBarFee) * purchaseOrderBean.getExgRate(), (GoBarFee),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, slNo, secCompanyCode,
								// acctHeadCode,
								vendorAcctHeadCode, sRefNo,(GoBarFee)* tempExRate );
					
					slNo = slNo + 1;
					check = false;
				} else if (purchaseOrderBean1.getBunkerId().equals("BT015")) {
					bargingFee = purchaseOrderBean1.getAmountUnit();

					
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								"Barging Fee " + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf(),
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), (bargingFee) * purchaseOrderBean.getExgRate(), (bargingFee),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, slNo, secCompanyCode,
								// acctHeadCode,
								vendorAcctHeadCode, sRefNo,(bargingFee)* tempExRate );	
					
					slNo = slNo + 1;
					check = false;
				} else if (purchaseOrderBean1.getBunkerId().equals("BT004")) {
					miscelleneous = purchaseOrderBean1.getAmountUnit();
					
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								"Miscelleneous Cost " + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - "
										+ purchaseOrderBean.getBunkerConf(),
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), (miscelleneous) * purchaseOrderBean.getExgRate(), (miscelleneous),
								purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, slNo, secCompanyCode,
								// acctHeadCode,
								vendorAcctHeadCode, sRefNo,(miscelleneous)* tempExRate );	
					
					slNo = slNo + 1;
					check = false;
				} else if (purchaseOrderBean1.getBunkerId().equals("BT013")) {
					creditNote = purchaseOrderBean1.getAmountUnit();
					
						jdbcTemplate.update(PurchaseOrderQueryUtil.insertPurchaseInvoiceDTL, purchaseInvId, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
								"Credit Note " + " / " + purchaseOrderBean.getVessel() + " / " + purchaseOrderBean.getPurchaseOrderNo() + " - " + purchaseOrderBean.getBunkerConf(),
								purchaseOrderBean.getCurrencyCode(), purchaseOrderBean.getExgRate(), (-Math.abs(creditNote)) * purchaseOrderBean.getExgRate(),
								(-Math.abs(creditNote)), purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(), sector, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
								slNo, secCompanyCode,
								// acctHeadCode,
								vendorAcctHeadCode, sRefNo,(-Math.abs(creditNote))* tempExRate );	
					
					slNo = slNo + 1;
					check = false;
				}
			}

			// System.out.println("FoBarFee==> "+ FoBarFee +" GoBarFee==>
			// "+GoBarFee);

			/*
			 * jdbcTemplate.update(PurchaseOrderQueryUtil. insertPurchaseInvoiceDTL,
			 * purchaseInvId, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH,
			 * shortDetailsHdr, purchaseOrderBean.getCurrencyCode(),
			 * purchaseOrderBean.getExgRate(), qtyReq * purchaseOrderBean.getExgRate(),
			 * qtyReq, purchaseOrderBean.getVesselId(), purchaseOrderBean.getVoyage(),
			 * sector, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, slNo,
			 * secCompanyCode, acctHeadCode, sRefNo);
			 */

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	

	
	private void updateAddDtlTable(PurchaseOrderBean purchaseOrderBean) throws Exception {

		double supplyQtyAmt = 0;
		double FoBarFee = 0.0;
		double GoBarFee = 0.0;
		String shortDetailsHdr = "";
		String shortDetailsDtl = "";
		int slNo = 1;
		String sector = "";

		try {
			PurchaseOrderBean bean = new PurchaseOrderBean();
			NumberFormat number = NumberFormat.getInstance();
			number.setMaximumFractionDigits(2);

			List<PurchaseOrderBean> purchaseList = new ArrayList();
			purchaseList = purchaseOrderBean.getPurchaseTable();
			Iterator ite = purchaseList.iterator();

			double qtyReq = 0.0;
			jdbcTemplate.update("delete from po_bunker_supplied_dtl where purchase_order_no=? and bunker_type_id in ('BT005','BT006','BT004','BT013','BT015')", purchaseOrderBean.getPurchaseOrderNo());
			jdbcTemplate.update("delete from bunker_quotation_dtl where request_no=? and supplier_quot_id = ? and bunker_type_id in ('BT005','BT006','BT004','BT013','BT015')",
					purchaseOrderBean.getRequestNo(), purchaseOrderBean.getBunkerQuotId());

			while (ite.hasNext()) {
				PurchaseOrderBean purchaseOrderBean1 = (PurchaseOrderBean) ite.next();
				if (!purchaseOrderBean1.getBunkerId().equals("BT005") && !purchaseOrderBean1.getBunkerId().equals("BT006") 
						&& !purchaseOrderBean1.getBunkerId().equals("BT004") && !purchaseOrderBean1.getBunkerId().equals("BT013") && !purchaseOrderBean1.getBunkerId().equals("BT015")) {

					int upCnt = jdbcTemplate.update(PurchaseOrderQueryUtil.update_po_bunker_supplied_Dtl, purchaseOrderBean1.getQtyNominated(), purchaseOrderBean1.getQtySupplied(),
							purchaseOrderBean1.getQtySupplied() * purchaseOrderBean1.getAmountUnit() * purchaseOrderBean.getExgRate(),
							purchaseOrderBean1.getQtySupplied() * purchaseOrderBean1.getAmountUnit(), purchaseOrderBean1.getMarketRateDtl(), purchaseOrderBean1.getBwPlattsPort(), purchaseOrderBean.getPurchaseOrderNo(), purchaseOrderBean1.getBunkerId());
					System.out.println(purchaseOrderBean1.getAmount());
				} else if (purchaseOrderBean1.getBunkerId().equals("BT005") || purchaseOrderBean1.getBunkerId().equals("BT006") 
						|| purchaseOrderBean1.getBunkerId().equals("BT004") || purchaseOrderBean1.getBunkerId().equals("BT013") || purchaseOrderBean1.getBunkerId().equals("BT015")) {
					String genPOSupplierCode = jdbcTemplate.queryForObject(BunkerRateQueryUtil.genPOSupplierId, String.class);
					jdbcTemplate.update(BunkerRateQueryUtil.insertpoBunkerDtl, purchaseOrderBean.getPurchaseOrderNo(), purchaseOrderBean1.getBunkerId(),
							purchaseOrderBean1.getQtyNominated(), purchaseOrderBean1.getQtySupplied(), purchaseOrderBean1.getAmountUnit() * purchaseOrderBean.getExgRate(), purchaseOrderBean1.getAmountUnit(),
							purchaseOrderBean1.getGrade(), genPOSupplierCode);

					jdbcTemplate.update(BunkerRateQueryUtil.ADDBUNKERQUOTATION_DTL1, purchaseOrderBean.getBunkerQuotId(), purchaseOrderBean1.getBunkerId(),
							purchaseOrderBean1.getAmountUnit() * purchaseOrderBean.getExgRate(), purchaseOrderBean1.getAmountUnit(), "Y", purchaseOrderBean.getRequestNo(), "L");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	private boolean savecreditHeaderProcedureCall(PurchaseOrderBean purchaseOrderBean, String purchaseInvId, String companyCode, String sRefNo, String acctHeadCode) {
		boolean isSuccess = false;
		Connection conn = null;
		try {

			conn = jdbcTemplate.getDataSource().getConnection();
			String current_date = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getDate, String.class);
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(purchaseInvId);

			objGeneralLedgerProcedureBean.setCurrencyCode(purchaseOrderBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(purchaseOrderBean.getExgRate());
			objGeneralLedgerProcedureBean.setBcAmount(purchaseOrderBean.getTotalBunkerValue());
			objGeneralLedgerProcedureBean.setTcAmount(purchaseOrderBean.getTotalBunkerValue() * purchaseOrderBean.getExgRate());

			objGeneralLedgerProcedureBean.setLedgerDate(current_date);
			objGeneralLedgerProcedureBean.setCompanyCode(companyCode);
			objGeneralLedgerProcedureBean.setSubAccountCode(acctHeadCode);
			objGeneralLedgerProcedureBean.setNarration(purchaseOrderBean.getRequestNo() + " - " + purchaseOrderBean.getBunkerConf());
			objGeneralLedgerProcedureBean.setRefNo(sRefNo);
			System.out.println("Ref::::::::" + objGeneralLedgerProcedureBean.getRefNo());

			
			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW, new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(),
					objGeneralLedgerProcedureBean.getSubGroupCode(), objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(), 0, objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), "INSERT",
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, objGeneralLedgerProcedureBean.getCompanyCode(),
					objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getPartyInvoiceDate(), CommonUtil.DISPLAY_DATE_FORMAT1), objGeneralLedgerProcedureBean.getRefNo(),true, 0, (objGeneralLedgerProcedureBean.getBcAmount() * 3.6725) });
			

			// isSuccess =
			// GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean,
			// conn);

		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
			isSuccess = false;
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

	/*
	 * private void savecreditHeaderProcedureCall(PurchaseOrderBean
	 * purchaseOrderBean, String purchaseInvId, String companyCode, String
	 * sRefNo,String acctHeadCode) { boolean isSuccess = false; Connection conn
	 * = null; try { conn = jdbcTemplate.getDataSource().getConnection();
	 * GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new
	 * GeneralLedgerProcedureBean();
	 * objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.
	 * TRADE_CREDITORS_AH);
	 * objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.
	 * TRADE_CREDITORS_SG);
	 * objGeneralLedgerProcedureBean.setTransactionNo(purchaseInvId);
	 * objGeneralLedgerProcedureBean.setCurrencyCode(purchaseOrderBean.
	 * getCurrencyCode());
	 * objGeneralLedgerProcedureBean.setExchangeRate(purchaseOrderBean.
	 * getExgRate());
	 * objGeneralLedgerProcedureBean.setBcAmount(purchaseOrderBean.
	 * getTotalBunkerValue());
	 * objGeneralLedgerProcedureBean.setTcAmount(purchaseOrderBean.
	 * getTotalBunkerValue() * purchaseOrderBean.getExgRate());
	 * objGeneralLedgerProcedureBean.setLedgerDate("");
	 * objGeneralLedgerProcedureBean.setCompanyCode(companyCode);
	 * objGeneralLedgerProcedureBean.setSubAccountCode(acctHeadCode);
	 * objGeneralLedgerProcedureBean.setRefNo(sRefNo);
	 * 
	 * saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean,
	 * conn);
	 * 
	 * } catch (DataAccessException | SQLException e) {
	 * //LOGGER.error("Error in save the Header Records in General Ledger!", e); }
	 * finally { if (conn != null) try { conn.close(); } catch (SQLException e)
	 * { e.printStackTrace(); } }
	 * 
	 * }
	 */

	public static boolean saveCreditEntryForHeaderProcedureCallNEW(GeneralLedgerProcedureBean objGeneralLedgerProcedureBean, Connection conn) {
		// Get Connection instance from dataSource
		final String cbpHeaderProcedureCall = "{ call HEADER_GENERAL_LEDGER_NEW(?,?,?," + "?,?,?,?,?,?,?,to_date(current_date,'dd-mm-yy'),?,?,?,?,?,to_date(?,'dd-mm-yy'),? )}";
		boolean isSuccess = false;
		try {

			CallableStatement cs = conn.prepareCall(cbpHeaderProcedureCall);
			cs.setString(1, objGeneralLedgerProcedureBean.getAccountHeadCode());
			cs.setString(2, objGeneralLedgerProcedureBean.getSubGroupCode());
			cs.setString(3, objGeneralLedgerProcedureBean.getTransactionNo());
			cs.setString(4, objGeneralLedgerProcedureBean.getCurrencyCode());
			cs.setDouble(5, objGeneralLedgerProcedureBean.getExchangeRate());
			cs.setDouble(6, 0);
			cs.setDouble(7, objGeneralLedgerProcedureBean.getTcAmount());
			cs.setDouble(8, 0);
			cs.setDouble(9, objGeneralLedgerProcedureBean.getBcAmount());
			cs.setString(10, "INSERT");
			// cs.setString(11, objGeneralLedgerProcedureBean.getLedgerDate());
			cs.setInt(11, 0);
			cs.setString(12, objGeneralLedgerProcedureBean.getCompanyCode());
			cs.setString(13, objGeneralLedgerProcedureBean.getSubAccountCode());
			cs.setString(14, objGeneralLedgerProcedureBean.getNarration());
			cs.setString(15, objGeneralLedgerProcedureBean.getPartyInvoiceNo());
			cs.setString(16, objGeneralLedgerProcedureBean.getPartyInvoiceDate());
			cs.setString(17, objGeneralLedgerProcedureBean.getRefNo());

			// Call Stored Procedure
			isSuccess = cs.execute();

		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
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

	@Override
	public PurchaseOrderBean cancelPOSurveyor(String purchaseOrderId) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		String verifyRemarks = "SURVEYOR CANCELLED";
		String append = "";
		String query = "";
		String oldJVNo = "";
		String jvNarration = "";
		int len;
		String pinNo = "";
		CallableStatement callableStmt = null;
		Connection connection = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			Calendar calendar = Calendar.getInstance();
			String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
			String year = String.valueOf(calendar.get(Calendar.YEAR));
			String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
			String ledgerDate = month + "/" + day + "/" + year;

			String checkPOCancel = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.checkPOCancelSurveyor, String.class, purchaseOrderId);

			jdbcTemplate.update(PurchaseOrderQueryUtil.updateVerifyRemarksSurveyor, verifyRemarks, "Y", userDetails.getUserId(), purchaseOrderId);

			if (checkPOCancel.equals("0")) {
				purchaseOrder.setMsg("PO Cancelled");
				purchaseOrder.setCancelStatus(true);
				String poCancel = "CANCELLED";
				jdbcTemplate.update(PurchaseOrderQueryUtil.updatePOCancelSurveyor, poCancel, purchaseOrderId);
				// send purchase order cancel mail
				// sendPOMail(purchaseOrderId, userDetails.getUserId());
			} else {
				purchaseOrder.setMsg("PO Already Cancelled");
				purchaseOrder.setCancelStatus(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return purchaseOrder;
	}

	@Override
	public PurchaseOrderBean cancelPO(String purchaseOrderId) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		String verifyRemarks = "BUNKER CANCELLED";
		String append = "";
		String query = "";
		String oldJVNo = "";
		String jvNarration = "";
		int len;
		String pinNo = "";
		CallableStatement callableStmt = null;
		Connection connection = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			Calendar calendar = Calendar.getInstance();
			String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
			String year = String.valueOf(calendar.get(Calendar.YEAR));
			String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
			String ledgerDate = month + "/" + day + "/" + year;

			String checkPOCancel = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.checkPOCancel, String.class, purchaseOrderId);

			jdbcTemplate.update(PurchaseOrderQueryUtil.updateVerifyRemarks, verifyRemarks, "Y", userDetails.getUserId(), purchaseOrderId);

			if (checkPOCancel.equals("0")) {
				purchaseOrder.setMsg("PO Cancelled");
				purchaseOrder.setCancelStatus(true);

				Integer countofRevJV = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.countofRevJV, Integer.class, purchaseOrderId);

				String companyCode = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getCompanyCode, String.class, purchaseOrderId);

				String companyLocation = "select location from company_master where company_code = '" + companyCode + "'";
				String locationName = jdbcTemplate.queryForObject(companyLocation, String.class);
				String companyLocName = locationName.substring(0, 2);
				String sLocnName = companyLocName;
				
				if (countofRevJV == 0) {
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getJVNo, new Object[] { purchaseOrderId });
				for (Map row : rows5) {
					oldJVNo = (String) row.get("jvNo");
					jvNarration = "Reversal of " + oldJVNo + "/" + (String) row.get("jvNarration");
				}



				String newJVNo = "";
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
							newJVNo = (String) row.get("JOURNAL_NO");
						}
					} else {
						sJVYearWithLike = "MJV" + sCurrentYear + "%";
						sJVYear = "MJV" + sCurrentYear;
						sJVLocn = "MJV";
						sJVstartingNo = "MJV" + sCurrentYear + "00001";
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
								new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
						for (Map row : rows) {
							newJVNo = (String) row.get("JOURNAL_NO");
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
					purchaseOrder.setMsg("Error in PO Cancelled");
					purchaseOrder.setCancelStatus(false);
				}

				System.out.println(newJVNo);

				jdbcTemplate.update(PurchaseOrderQueryUtil.insertJVHdr, newJVNo, ledgerDate, jvNarration, companyCode, userDetails.getUserId());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getJVHdrdetails, new Object[] { "%" +  purchaseOrderId + "%"});
				double JDebit, JCredit, JDbtUSD, JCrdtUSD = 0.0;
				for (Map row1 : rows1) {
					String JAcctHead = (String) row1.get("JAcctHead");
					String JCur = (String) row1.get("JCur");
					double JExgRate = Double.parseDouble(row1.get("JExgRate").toString());
					if (row1.get("JDebit").toString().startsWith("-")) {
						JDebit = Double.parseDouble(row1.get("JDebit").toString());
						JDbtUSD = Double.parseDouble(row1.get("JDbtUSD").toString());
					} else {
						JDebit = -Double.parseDouble(row1.get("JDebit").toString());
						JDbtUSD = -Double.parseDouble(row1.get("JDbtUSD").toString());
					}
					if (row1.get("JCredit").toString().startsWith("-")) {
						JCredit = Double.parseDouble(row1.get("JCredit").toString());
						JCrdtUSD = Double.parseDouble(row1.get("JCrdtUSD").toString());
					} else {

						JCredit = -Double.parseDouble(row1.get("JCredit").toString());
						JCrdtUSD = -Double.parseDouble(row1.get("JCrdtUSD").toString());
					}

					String JNarration = "Reversal of " + oldJVNo + "/" + (String) row1.get("JNarration");
					String JDepartment = (String) row1.get("JDepartment");
					String JVoyage = (String) row1.get("JVoyage");
					String Jvessel = (String) row1.get("Jvessel");
					String JSector = (String) row1.get("JSector");
					String subGrpCode = (String) row1.get("subGrpCode");
					String SUB_ACCOUNT_CODE = (String) row1.get("SUB_ACCOUNT_CODE");

					int slNo = Integer.parseInt(row1.get("slNo").toString());

					jdbcTemplate.update(BunkerRateQueryUtil.insertJVDtl, newJVNo, JAcctHead, JCur, JExgRate, JDebit, JCredit, JNarration, JDepartment, JVoyage, Jvessel, JSector,
							subGrpCode, SUB_ACCOUNT_CODE, JDbtUSD, JCrdtUSD, slNo, companyCode);

				}
			}
				/*
				 * List<Map<String, Object>> rows2 =
				 * jdbcTemplate.queryForList(PurchaseOrderQueryUtil.
				 * getVoyageVesselQty, new Object[] { oldJVNo }); for (Map row2
				 * : rows2) {
				 * 
				 * String voyageId = (String) row2.get("VOYAGE_ID"); String
				 * vesselId = (String) row2.get("VESSEL_ID"); double estLocal =
				 * Double.parseDouble(row2.get("ESTIMATED_LOCAL").toString());
				 * double estUSD =
				 * Double.parseDouble(row2.get("ESTIMATED_USD").toString());
				 * String currency = (String) row2.get("CURRENCY"); double
				 * exgRate1 =
				 * Double.parseDouble(row2.get("EXCH_RATE").toString()); double
				 * qty1 = Double.parseDouble(row2.get("QTY").toString()); String
				 * subGroup = (String) row2.get("SUB_GROUP"); String acctHead =
				 * (String) row2.get("ACCT_HEAD"); int slNo1 =
				 * Integer.parseInt(row2.get("SL_NO").toString());
				 * 
				 * jdbcTemplate.update(PurchaseOrderQueryUtil.
				 * insertVoyageVesselQty, newJVNo, ledgerDate, voyageId,
				 * vesselId, estLocal, estUSD, currency, exgRate1, qty1,
				 * subGroup, acctHead, slNo1); }
				 */

				String getPurchaseInvNo = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getPurchaseInvNo, String.class, purchaseOrderId);

				pinNo = getPurchaseInvNo;
				String mainAcctCode = "", mainSubGroupCode = "";
				if (!"0".equals(getPurchaseInvNo)) {

					List<PurchaseOrderResultBean> creditList = new ArrayList<>();
					List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderHdr, new Object[] { pinNo });
					PurchaseOrderResultBean purchaseOrderResult = null;
					for (Map row3 : rows3) {
						purchaseOrderResult = new PurchaseOrderResultBean();
						purchaseOrderResult.setAccountHead((String) row3.get("acctHead"));
						purchaseOrderResult.setCurrency((String) row3.get("cur"));
						purchaseOrderResult.setExchangeRate(Float.parseFloat(row3.get("exgRt").toString()));
						purchaseOrderResult.setInvoiceNumber((String) row3.get("invNo"));
						purchaseOrderResult.setCompanyName((String) row3.get("comCode"));
						purchaseOrderResult.setTlAmount(Double.parseDouble(row3.get("localAmt").toString()));
						purchaseOrderResult.setTlUsd(Double.parseDouble(row3.get("usdAmt").toString()));
						mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
						mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;
					}
					// String PCNNumber =
					// getPCNNumber(purchaseOrderResult.getCompanyName(), year);

					String voyage = "";
					String vessel = "", currency = "", exchange_rate = "", sub_account_code = "", sht_details = "";
					List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseInvDtl, new Object[] { pinNo });
					for (Map row4 : rows4) {
						PurchaseOrderResultBean purchaseOrderResult1 = new PurchaseOrderResultBean();
						purchaseOrderResult1.setAccountHead((String) row4.get("actName"));
						purchaseOrderResult1.setAmt(Double.parseDouble(row4.get("amtLC").toString()));
						purchaseOrderResult1.setUsd(Double.parseDouble(row4.get("amtUsd").toString()));
						purchaseOrderResult1.setVoyage((String) row4.get("voyage"));
						purchaseOrderResult1.setVessel((String) row4.get("vessel"));
						purchaseOrderResult1.setSubGrpCode((String) row4.get("subGrp"));
						purchaseOrderResult1.setSubGrpType((String) row4.get("type"));
						purchaseOrderResult1.setSlNo(Integer.parseInt(row4.get("slNo").toString()));
						voyage = (String) row4.get("voyage");
						vessel = (String) row4.get("vessel");
						currency = (String) row4.get("currency");
						exchange_rate = (String) row4.get("exchange_rate");
						sub_account_code = (String) row4.get("sub_account_code");
						sht_details = (String) row4.get("sht_details");

						creditList.add(purchaseOrderResult1);
					}

					List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetLocationWithInvoiceNo, new Object[] { companyCode });
					for (Map row : locnNameRows) {
						sLocnName = (String) row.get("LOCATION");
					}
					String PCNNumber = generateCreditNoteNumber_Direct(sLocnName, ledgerDate);

					purchaseOrderResult.setNarration("Reversal of " + purchaseOrderResult.getInvoiceNumber() + " / " + purchaseOrderId);
					purchaseOrderResult.setCompanyName(companyCode);
					String sRefNo = getPCNRefernceNo(companyCode, PCNNumber);

					int iCNHdr = jdbcTemplate.update(PurchaseOrderQueryUtil.saveCreditNoteData,
							new Object[] { PCNNumber, ledgerDate, purchaseOrderResult.getAccountHead(), purchaseOrderResult.getCurrency(), purchaseOrderResult.getExchangeRate(),
									purchaseOrderResult.getInvoiceNumber(), purchaseOrderResult.getNarration(), purchaseOrderResult.getCompanyName(), userDetails.getUserId(), "N",
									voyage, purchaseOrderResult.getTlUsd(), purchaseOrderResult.getTlAmount(), mainAcctCode, mainSubGroupCode, sRefNo, sRefNo });

					if (iCNHdr > 0) {

						savePCNcreditHeaderProcedureCall(purchaseOrderResult, PCNNumber, ledgerDate, voyage, sRefNo, "save");

						for (Map row4 : rows4) {
							PurchaseOrderResultBean purchaseOrderResult1 = new PurchaseOrderResultBean();
							purchaseOrderResult1.setAccountHead((String) row4.get("actName"));
							purchaseOrderResult1.setAmt(Double.parseDouble(row4.get("amtLC").toString()));
							purchaseOrderResult1.setUsd(Double.parseDouble(row4.get("amtUsd").toString()));
							purchaseOrderResult1.setVoyage((String) row4.get("voyage"));
							purchaseOrderResult1.setVessel((String) row4.get("vessel"));
							purchaseOrderResult1.setSubGrpCode((String) row4.get("subGrp"));
							purchaseOrderResult1.setSubGrpType((String) row4.get("type"));
							purchaseOrderResult1.setSlNo(Integer.parseInt(row4.get("slNo").toString()));
							voyage = (String) row4.get("voyage");
							vessel = (String) row4.get("vessel");
							currency = (String) row4.get("currency");
							exchange_rate = (String) row4.get("exchange_rate");
							sub_account_code = (String) row4.get("sub_account_code");
							sht_details = (String) row4.get("sht_details");

							jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData,
									new Object[] { PCNNumber, (String) row4.get("actName"), currency, Double.parseDouble(exchange_rate),
											Double.parseDouble(row4.get("amtLC").toString()), sht_details, Double.parseDouble(row4.get("amtUsd").toString()),
											Integer.parseInt(row4.get("slNo").toString()), ((String) row4.get("actName")).substring(0, 4), vessel,null, null, null, null,
											//sub_account_code, null, null, null, null,
											null, null, null, companyCode, null, null, null, null, null, voyage, vessel, null, companyCode, sRefNo });
						}
					}

				} else {
					pinNo = "-";
				}

				if (oldJVNo == "") {
					oldJVNo = "-";
				}

				String poCancel = "CANCELLED" + "/" + oldJVNo + " / " + pinNo;
				jdbcTemplate.update(PurchaseOrderQueryUtil.updatePOCancel, poCancel, purchaseOrderId);
				// send purchase order cancel mail
				sendPOMail(purchaseOrderId, userDetails.getUserId());
			} else {
				purchaseOrder.setMsg("PO Already Cancelled");
				purchaseOrder.setCancelStatus(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			purchaseOrder.setMsg("Error in PO Cancelled");
			purchaseOrder.setCancelStatus(false);
		}

		return purchaseOrder;
	}

	private boolean savePCNcreditHeaderProcedureCall(PurchaseOrderResultBean objCreditNoteBean, String PCNNumber, String ledgerDate, String voyage, String sRefNo, String method) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(PCNNumber);
			objGeneralLedgerProcedureBean.setCurrencyCode(objCreditNoteBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objCreditNoteBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCreditNoteBean.getTlUsd());
			objGeneralLedgerProcedureBean.setTcAmount(objCreditNoteBean.getTlAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(ledgerDate);
			objGeneralLedgerProcedureBean.setCompanyCode(objCreditNoteBean.getCompanyName());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCreditNoteBean.getAccountHead());
			objGeneralLedgerProcedureBean.setNarration(objCreditNoteBean.getNarration());
			objGeneralLedgerProcedureBean.setRefNo(sRefNo);

			if (method.equalsIgnoreCase("save")) {
				jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
						new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
								objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(),
								objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
								CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT3), 0,
								objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(),
								null, null, objGeneralLedgerProcedureBean.getRefNo() });

			}

			else {
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
			e.printStackTrace();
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

	public String generateCreditNoteNumber_Direct(String sLocnName, String recDate) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "", sCNStartingNo = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			DateFormat formatter;
			formatter = new SimpleDateFormat("MM/dd/yyyy");
			Date date = formatter.parse(recDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String sCurrentYear = receiptDateyear.substring(2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				// sCurrentYear = sCurrentYear.substring(2);
				// sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				// sCNLocn = "PCN" + sLocnName + sCurrentYear;

				sCNYear = sLocnName + "PCN" + sCurrentYear + "%";
				sCNLocn = sLocnName + "PCN";
				sCNStartingNo = sLocnName + "PCN" + sCurrentYear + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else {
				// sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "PCN" + sCurrentYear + "%";
				sCNLocn = "PCN";
				sCNStartingNo = "PCN" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}

	public String generateCreditNoteNumber(String sLocnName) {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "", sCNStartingNo = "";
		try {

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sCurrentYear = sCurrentYear.substring(2);
				// sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				// sCNLocn = "PCN" + sLocnName + sCurrentYear;

				sCNYear = sLocnName + "PCN" + sCurrentYear + "%";
				sCNLocn = sLocnName + "PCN";
				sCNStartingNo = sLocnName + "PCN" + sCurrentYear + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else {
				sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "PCN" + sCurrentYear + "%";
				sCNLocn = "PCN";
				sCNStartingNo = "PCN" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}

	private void sendPOMail(String purchaseOrderId, String userId) {
		String mailid = "";
		String bodytext = "";

		try {
			mailid = "appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in" };
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setSubject("Bunker Confirmation Cancelled");
			bodytext = "Bunker Confirmation cancelled for : " + purchaseOrderId;

			email.setBodyText(bodytext);
			MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String getPCNNumber(String company, String fullYear) throws CustomException {
		String creditNo = null;
		String append = null;
		String query = null;

		try {

			final String generateInvoiceNo = "|| nvl(lpad(to_char(max(to_number(substr(PUR_CREDITNOTE_NO,?)))+1), decode(length(to_char(max(to_number("
					+ " substr(PUR_CREDITNOTE_NO,?)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(substr(PUR_CREDITNOTE_NO,?)))+1))),'0'),'00001') "
					+ " from purchase_creditnote_hdr	where PUR_CREDITNOTE_NO like ";

			String companyLocation = "select location from company_master where company_code = '" + company + "'";
			String locationName = jdbcTemplate.queryForObject(companyLocation, String.class);
			String companyLocName = locationName.substring(0, 2);

			if (!"DU".equals(locationName)) {
				append = "PCN" + locationName + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
				query = "select '" + append + "' ";
				query = query + generateInvoiceNo + "'" + append + "%'";

			} else {
				append = "PCN" + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
				query = "select '" + append + "' ";
				query = query + generateInvoiceNo + "'" + append + "%'";

			}
			creditNo = jdbcTemplate.queryForObject(query, String.class, String.valueOf(append.length() + 1), String.valueOf(append.length() + 1),
					String.valueOf(append.length() + 1));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return creditNo;

	}

	@Override
	public PurchaseOrderBean verifyRemarks(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		PurchaseOrderBean purchaseOrderBean1 = new PurchaseOrderBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			purchaseOrderBean.setModifyBy(userDetails.getUserId());

			purchaseOrderBean1.setMsg("PO verify failed. Invoice may be incomplete, do not retry. Please contact support.");
			String invoiceNo = "";
			String secCompanyCode = "";
			String bunkerQuoteId = "";
			String bunkerRequestNo = "";
			String vesselCode = "";

			if (!purchaseOrderBean.getVoyage().matches("TP_VOYAGE|ADHOC|REPOSITION")) {
				String sectorQuery = "select SEC_COMPANY_CODE from sector_master where SECTOR_CODE=(select SECTOR_ID from voyage where VOYAGE_ID='" + purchaseOrderBean.getVoyage()
						+ "')";
				secCompanyCode = jdbcTemplate.queryForObject(sectorQuery, String.class);
			} else {
				secCompanyCode = "C0001";
			}

			String bunkerQuotQuery = "select bun_quo_no from bunkerconfirm_approve where bun_req_no = (select request_no from po_bunker_supplied where purchase_order_no = '"
					+ purchaseOrderBean.getPurchaseOrderNo() + "')";
			bunkerQuoteId = jdbcTemplate.queryForObject(bunkerQuotQuery, String.class);

			String bunkerRequestQuery = "select request_no from po_bunker_supplied where purchase_order_no = '" + purchaseOrderBean.getPurchaseOrderNo() + "'";
			bunkerRequestNo = jdbcTemplate.queryForObject(bunkerRequestQuery, String.class);

			String vesselCodeQuery = "select vessel_code from vessel_master where vessel_name = '" + purchaseOrderBean.getVessel() + "'";
			vesselCode = jdbcTemplate.queryForObject(vesselCodeQuery, String.class);

			purchaseOrderBean.setBunkerQuotId(bunkerQuoteId);
			purchaseOrderBean.setRequestNo(bunkerRequestNo);
			purchaseOrderBean.setVesselId(vesselCode);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getCurCode, new Object[] { purchaseOrderBean.getBunkerQuotId() });
			for (Map row : rows) {
				purchaseOrderBean.setCurrencyCode((String) row.get("currencyCode"));
				//purchaseOrderBean.setExgRate(Double.parseDouble(row.get("exgRate").toString()));
				purchaseOrderBean.setSupplierCode(row.get("supplierId").toString());
				purchaseOrderBean.setSupplierDate(row.get("suppliedDate").toString());
			}
			//Inlcuded logic to pick Exchange rate based on the date - Akhil advise 
	        LocalDate currentDate = LocalDate.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        String formattedDate = currentDate.format(formatter);
	        Double exchangeRate = commonUtilityDAO.getDatebasedExchangeRate(purchaseOrderBean.getCurrencyCode(), formattedDate);
			purchaseOrderBean.setExgRate(exchangeRate);
			//Inlcuded logic to pick Exchange rate based on the date - Akhil advise

			List<PurchaseOrderBean> lPurchaseOrderBeanList = new ArrayList<>();

			lPurchaseOrderBeanList = jdbcTemplate.query(PurchaseOrderQueryUtil.detailTableList, new Object[] { purchaseOrderBean.getPurchaseOrderNo().trim() },
					new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			purchaseOrderBean.setPurchaseTable(lPurchaseOrderBeanList);

			String purchaseInvId = getPurchaseId(secCompanyCode);

			String purchaseDraftNo = "";
			try {
				String location = purchaseInvoiceDAOImpl.getLocationForCompany(secCompanyCode);
				purchaseDraftNo = purchaseInvoiceDAOImpl.getDraftInvoiceNo(location);
			} catch (CustomException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			

				/*invoiceNo = checkUpdate(purchaseOrderBean.getPurchaseOrderNo());

				if (invoiceNo.equals("") || invoiceNo.equals(null)) {*/

					calculateDueDate(purchaseOrderBean);

					updateAddDtlTable(purchaseOrderBean, purchaseOrderBean.getSupplierDate(), purchaseInvId,
							purchaseDraftNo, secCompanyCode);

					updateAddHdrTable(purchaseOrderBean, purchaseInvId, purchaseDraftNo, secCompanyCode);

					/*
					 * } else {
					 * 
					 * jdbcTemplate.update(PurchaseOrderQueryUtil.delete_purchase_invoice_dtl,
					 * invoiceNo);
					 * jdbcTemplate.update(PurchaseOrderQueryUtil.delete_purchase_invoice_hdr,
					 * invoiceNo);
					 * jdbcTemplate.update(PurchaseOrderQueryUtil.delete_voyage_vessel_qty,
					 * invoiceNo);
					 * jdbcTemplate.update(CommercialInvoiceQueryUtil.DELETE_COMMERCIAL_INVOICE,
					 * invoiceNo);
					 * 
					 * calculateDueDate(purchaseOrderBean);
					 * 
					 * updateAddDtlTable(purchaseOrderBean, purchaseOrderBean.getSupplierDate(),
					 * invoiceNo, purchaseDraftNo, secCompanyCode);
					 * 
					 * updateAddHdrTable(purchaseOrderBean, invoiceNo, purchaseDraftNo,
					 * secCompanyCode);
					 * 
					 * }
					 */
			

			jdbcTemplate.update(PurchaseOrderQueryUtil.updateVerifyRemarks, purchaseOrderBean.getVerifyRemarks().toUpperCase(), "Y", userDetails.getUserId(),
					purchaseOrderBean.getPurchaseOrderNo());

			// copy the PO's uploaded files to the new purchase invoice, as the draft-to-invoice FileCopyThread does; never fails the verify
			poFileCopyToPurchaseInvoice(purchaseOrderBean.getPurchaseOrderNo(), purchaseInvId);

			purchaseOrderBean1.setMsg("PO Verified");
			new Thread(() -> {
				try {
					sendPOVerifiedEmail(purchaseOrderBean);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}).start();
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException(e.getMessage());
		}
		return purchaseOrderBean1;
	}

	@Override
	public boolean sentFeedbacktoMaster(HttpServletRequest request, HttpServletResponse response, String poNumber) throws Exception {
		boolean values = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String Link = "https://80.227.247.14:8041/MARSALINER/bunkerFeedback/";
//			String Link = "http://localhost:8087/MARSALINER/bunkerFeedback/";
			Link = Link + CipherCryptoAdmin.Encrypt(poNumber).replaceAll("/", "@") + "/"
					+ (CipherCryptoAdmin.Encrypt(Calendar.getInstance().getTimeInMillis() + "").replaceAll("/", "@")) + "/a";

			String suppliedDate = "";
			String suppliedFuel = "";
			String suppliedQty = "";
			String vesselCode = "";
			String vesselName = "";
			String toMailID = "";
			String vendor = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.GET_PO_DETAIL_FEEDBACK,new Object[] { poNumber });
			for (Map<String, Object> row : rows) {
				suppliedDate = row.get("supplied_dt").toString();
				suppliedFuel = row.get("fuel_type").toString();
				suppliedQty = row.get("supplied_qty").toString();
				vesselCode = row.get("vessel_code").toString();
				vesselName = row.get("vessel_name").toString();
				toMailID = row.get("vessel_email_id").toString();
				vendor = row.get("vendor_name").toString();
			}
			
			final Email email = new Email();
			StringBuffer sbf = new StringBuffer();
			sbf.append("<b>Dear Master</b>,");
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("Please click the <a href='" + Link + "' style='color:red'>" + "Feedback" + "</a> link to submit your feedback for the supplier.");
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("Supplied Date : " + suppliedDate);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			// Password"+"</a>");
			sbf.append("<br>");
			sbf.append("Supplied Qty : " + suppliedQty);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			// Password"+"</a>");
			sbf.append("<br>");
			sbf.append("Fuel Type : " + suppliedFuel);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			sbf.append("<br>");
			sbf.append("Vendor : " + vendor);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			// Password"+"</a>");
			sbf.append("<br>");
			sbf.append("<br>");
			/* sbf.append("** Link will be expired after 24 Hours."); */
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("<b>Regards,</b>");
			sbf.append("<br>");
			sbf.append("<b>Commericial Team</b>");
			email.setSubject("Supplier Feedback - " +vesselName);
			email.setBodyHtml(sbf.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			String[] toMailIDs = toMailID.split(",");
			email.setToEmailAddress(toMailIDs);
			String[] toCCMailIds = {"appsupport@marsaocean.com"};
			email.setCcEmailAddress(toCCMailIds);

			int seq = insertMailSentDetails(poNumber, userDetails.getUserId(), null, "appsupport@marsaocean.com", toMailID);

			final Email emailData = email;
			final String emailAttachment = null;
			final int emailSeq = seq;
			values = true;
			new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						Thread.sleep(1000);
						MailUtility.sendMail(email, "");
						if (emailSeq != 0) {
							updateMailSentDetails(emailSeq);
						}
					} catch (Exception e) {
						String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
						try {
							updateMailSentErrorDetails(emailSeq, error[0] + "-" + error[1]);
						} catch (Exception e1) {
							e1.printStackTrace();
						}
						e.printStackTrace();
					}
				}
			}).start();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return values;
	}

	public int insertMailSentDetails(String invoiceNo, String userId, String attachment, String fromEmail, String toEmail) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int value = 0;
		int seq = 0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.GET_MAIL_SENT_INVOICE_SEQ);
			for (Map<String, Object> row : rows) {
				seq = Integer.parseInt(row.get("SEQ_NO").toString());
			}

			value = jdbcTemplate.update(PurchaseOrderQueryUtil.INSERT_MAIL_SENT_INVOICE, new Object[] { seq, invoiceNo, userId, fromEmail, toEmail,
					attachment });
			if (value != 0)
				value = seq;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}

		return value;
	}

	public void updateMailSentDetails(int seq) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(PurchaseOrderQueryUtil.UPDATE_MAIL_SENT_INVOICE, new Object[] { seq });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}

	}
	
	public void updateMailSentErrorDetails(int seq, String msg) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(PurchaseOrderQueryUtil.UPDATE_MAIL_ERROR_INVOICE, new Object[] { msg,seq });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}

	}

	@Override
	public PurchaseOrderBean verifyRemarksSurveyor(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		PurchaseOrderBean purchaseOrderBean1 = new PurchaseOrderBean();
		PurchaseOrderBean purchaseOrderBean2 = new PurchaseOrderBean();
		try {
			System.out.println("SupplierCode received: " + purchaseOrderBean.getSupplierCode());
			int voyagePort	= jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.CHECK_VOYAGE_PORT,new Object [] 
        			{ purchaseOrderBean.getVoyage(), purchaseOrderBean.getPort() }, Integer.class);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			jdbcTemplate.update(PurchaseOrderQueryUtil.updateVerifySurveyorRemarks, purchaseOrderBean.getVerifyRemarks().toUpperCase(), "Y", userDetails.getUserId(),
					purchaseOrderBean.getPurchaseOrderNo());

			jdbcTemplate.update(PurchaseOrderQueryUtil.ApprovePurchaseInvoice, "N", userDetails.getUserId(), purchaseOrderBean.getBunkerSurveyNo());
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(BunkerSurveyorQueryUtil.getSupplierDtl,
					new Object[] { purchaseOrderBean.getSupplierCode() });
			PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
			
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
				//purchaseOrder.setExgRate(Double.parseDouble(row1.get("VENDOR_EXG_RATE").toString()));
				purchaseOrder.setTelephoneNo((String) row1.get("VENDOR_CONTACT_TEL_NUM"));
				purchaseOrder.setFaxNo((String) row1.get("VENDOR_CONTACT_FAX_NUM"));
				purchaseOrder.setContactPerson((String) row1.get("VENDOR_CONTACT_PERSON"));
			}
			
//			purchaseOrderBean2 = sendEmailConfirmation(purchaseOrderBean);
			purchaseOrderBean1.setSuccess(purchaseOrderBean2.isSuccess());
			purchaseOrderBean1.setMsg("PO Verified");
			runAsync(() -> {
				try {
					processSurveyVerification(purchaseOrderBean, purchaseOrder, userDetails);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseOrderBean1;
	}

	private void runAsync(Runnable task) {
	    new Thread(() -> {
	        try {
	            task.run();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }).start();
	}
	
	private PurchaseOrderBean processSurveyVerification(PurchaseOrderBean purchaseOrderBean, PurchaseOrderBean purchaseOrder, UserDetail userDetails) throws Exception {
		PurchaseOrderBean purchaseOrder1 = new PurchaseOrderBean();
		PurchaseOrderBean purchaseOrder2 = new PurchaseOrderBean();

	       int voyagePort	= jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.CHECK_VOYAGE_PORT,new Object [] 
	        			{ purchaseOrderBean.getVoyage(), purchaseOrderBean.getPort() }, Integer.class);
	       
	        LocalDate currentDate = LocalDate.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        String formattedDate = currentDate.format(formatter);
	        Double exchangeRate = commonUtilityDAO.getDatebasedExchangeRate(purchaseOrder.getCurrencyCode(), formattedDate);
	        purchaseOrder.setExgRate(exchangeRate);

	        String surveyoraccthead 	= jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GET_ACCT_HEAD,new Object [] { purchaseOrderBean.getSupplierCode()} ,String.class);
	           
			Double bcamount=0.0,tcamount=0.0;
			double miscellaneous = purchaseOrderBean.getMiscellaneous();
			if(!purchaseOrder.getCurrencyCode().equalsIgnoreCase("USD") && (purchaseOrder.getExgRate() < 1 || purchaseOrder.getExgRate() > 1)) {
				bcamount = ((Double.parseDouble(purchaseOrderBean.getSurveyorFee()) + miscellaneous) / purchaseOrder.getExgRate());
				tcamount = (Double.parseDouble(purchaseOrderBean.getSurveyorFee()) + miscellaneous);
			} else if (purchaseOrder.getCurrencyCode().equalsIgnoreCase("USD")) {
				bcamount = (Double.parseDouble(purchaseOrderBean.getSurveyorFee()) + miscellaneous);
				tcamount = purchaseOrder.getExgRate() * (Double.parseDouble(purchaseOrderBean.getSurveyorFee()) + miscellaneous);
			} else {
				bcamount = ((Double.parseDouble(purchaseOrderBean.getSurveyorFee()) + miscellaneous) / purchaseOrder.getExgRate());
				tcamount = (Double.parseDouble(purchaseOrderBean.getSurveyorFee()) + miscellaneous);
			}
			
			Integer voyagePortSeq = 1;
			String voyageFirstPort = "";
			if (voyagePort > 0) {
				voyagePortSeq = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GET_VOYAGE_PORT,new Object [] 
       			{ purchaseOrderBean.getVoyage(), purchaseOrderBean.getPort() }, Integer.class);
				voyageFirstPort = purchaseOrderBean.getPort();
			} else {
				voyageFirstPort = jdbcTemplate.queryForObject(BunkerSurveyorQueryUtil.GET_VOYAGE_FIRST_PORT,new Object [] 
	        			{ purchaseOrderBean.getVoyage() }, String.class);
			}
	    	PostingBean postingBean = new PostingBean();
	    	postingBean.setVoyageId(purchaseOrderBean.getVoyage());
	    	postingBean.setPortCode(voyageFirstPort);
	    	postingBean.setPortSeq(voyagePortSeq);
		    postingBean.setAmount(bcamount);
	    	postingBean.setCrAccountHead("20050037");
	    	postingBean.setDrAccountHead("50110001");
	    	postingBean.setJournalHdrNarration("Bunker Survey Fee of voyage " + purchaseOrderBean.getVoyage() +" in port "+purchaseOrderBean.getPort() +" - "+purchaseOrderBean.getBunkerSurveyNo());
	    	postingBean.setJournalNarration("Bunker Survey Fee of voyage " + purchaseOrderBean.getVoyage() +" in port "+purchaseOrderBean.getPort() +" - "+purchaseOrderBean.getBunkerSurveyNo());
	    	postingBean.setApprovedBy(userDetails.getUserId());
	    	postingBean.setJournalDate(formattedDate);
	    	postingBean.setUseExistingJournalNo(false);
	    	
	    	postingBean = postingService.addJournalVoucherHeader(postingBean);
	    	postingService.addJournalVoucherDetail(postingBean);
	    	// purchaseDraft
			String purchaseDraftNo = "";
			try {
				String location = purchaseInvoiceDAOImpl.getLocationForCompany("C0001");
				purchaseDraftNo = purchaseInvoiceDAOImpl.getDraftInvoiceNo(location);
			} catch (CustomException e) {
				e.printStackTrace();
			} catch (ParseException e) {
				e.printStackTrace();
			}

			String userId = userDetails.getUserId();
			String genBunkerConId = purchaseOrderBean.getBunkerSurveyNo();

			// Header
			int ph = jdbcTemplate.update(BunkerSurveyorQueryUtil.insertPurchaseInvoiceHdr_DRAFT_BUNKER, purchaseDraftNo,
					"D", genBunkerConId, surveyoraccthead, 
					formattedDate,
					purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(),
					"Draft Purchase Invoice Generated For Surveyor Confirmation", purchaseOrderBean.getVerifyRemarks(), 
					formattedDate, 
					bcamount,
					tcamount, 
					"C0001", userId, purchaseOrderBean.getVesselId(), 
					purchaseOrderBean.getVoyage(), null, purchaseDraftNo, "N",AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG);

			// Detail
			int ph1 = jdbcTemplate.update(BunkerSurveyorQueryUtil.insertPurchaseInvoiceDTL_inTempINS, purchaseDraftNo,
					AccountsConstants.ACCRUALS_SURVEY_FEE, "Purchase Invoice Generated For Surveyor Confirmation",
					purchaseOrder.getCurrencyCode(), purchaseOrder.getExgRate(), tcamount, bcamount,
					purchaseOrderBean.getVesselId(),
					purchaseOrderBean.getVoyage(), AccountsConstants.ACCRUALS_SURVEY_FEE_SG, surveyoraccthead,
					purchaseOrderBean.getPort(), purchaseOrderBean.getSupplierCode(), 
					"C0001", purchaseDraftNo, 1);
	    	purchaseOrderBean.setInvoiceNo(postingBean.getJournalNo());
	    	purchaseOrder2 = sendEmailConfirmation(purchaseOrderBean,postingBean);
		return purchaseOrderBean;
	}
	
	@Override
	public List<PurchaseOrderBean> getPhysicalSupplierList() {
		List<PurchaseOrderBean> physicalSupplierList = new ArrayList<>();
		try {

			physicalSupplierList = jdbcTemplate.query(PurchaseOrderQueryUtil.GET_PHYSICAL_SUPPLIER_LIST, new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Physical Supplier List", e);
		}

		return physicalSupplierList;
	}

	@Override
	public boolean addPhysicalSupplier(String physicalSupplier) {

		boolean isSuccess = false;
		try {
			int psCount = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.GET_PHYSICAL_SUPPLIER_COUNT, new Object[] { physicalSupplier }, Integer.class);
			if (psCount == 0) {
				System.out.println("physicalSupplier::::::::::::::" + physicalSupplier);
				int ps = jdbcTemplate.update(PurchaseOrderQueryUtil.INSERT_PHYSICAL_SUPPLIER, new Object[] { physicalSupplier });
				if (ps > 0)
					isSuccess = true;
				else
					isSuccess = false;
			} else {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Physical Supplier List", e);
		}
		return isSuccess;
	}

	@Override
	public PurchaseOrderBean sendEmailConfirmation(PurchaseOrderBean purchaseOrderBean,PostingBean postingBean) throws Exception {
		PurchaseOrderBean bean = new PurchaseOrderBean();
		final Email email = new Email();
		StringBuffer sb = new StringBuffer();
		try{

			bean=jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getbunkerValues, new Object[] { purchaseOrderBean.getPurchaseOrderNo() },new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			bean.setSuccess(false);
			sb.append("<br><br><html><body>");
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>"
							+ "THE FOLLOWING BUNKER SURVEYOR INVOICE WAS APPROVED</b></FONT></td></tr></TABLE><br> ");

			sb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: #acd457;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL VOUCHER NO</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DRAFT PURCHASE INVOICE NO</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE ORDER NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>PORT OF SUPPLY</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIER NAME</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIED DATE</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BUNKER CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SURVEY CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
							+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>SURVEYOR FEE</b></font></TD>"
							+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>QUANTITY</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED BY</b></font></TD>"
							+ "</TR>");

				  sb.append("<TR><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ postingBean.getJournalNo()
							+ "</font></TD>"
							+ "<TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+  bean.getPurchaseDraftNo()
							+ "</font></TD>"
							+ "<TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+  bean.getPurchaseOrderNo()
							+ "</font></TD>"
							+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getVessel()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getVoyage()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getPort()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierName()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierDate()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerConf()
							+ "</font></TD><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getInvoiceNo()
							+ "</font></TD><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSurveyorFees()
							+ "</font></TD><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getQuantity()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getApprovedBy()
							+ "</font></TD></TR>");
		sb.append("</table></body></html>");

		email.setFromEmailAddress("appsupport@marsaocean.com");
		String[] toMail = { "appsupport@marsaocean.com"  };
		
        if(bean.getSupplierName()==null){
        	
        	bean.setSupplierName("");
        }
        
        String ccmailtemp="";
        
		if(bean.getSupplierName().trim().equalsIgnoreCase("SOUTHERN SEA SHIPPING AGENCY DMCC")){
			
			ccmailtemp = "appsupport@marsaocean.com";
	       
		}else{
			
			ccmailtemp = "appsupport@marsaocean.com" ;	
		}
	
		String[] ccMail = ccmailtemp.split(",");
		String[] bccMail = { "support@paragondynamics.in"  };

		email.setToEmailAddress(toMail);
		email.setCcEmailAddress(ccMail);
		email.setBccEmailAddress(bccMail);;
		email.setBodyText(sb.toString());
		System.out.println("Mail content : "+sb.toString());
		//email.setBodyHtml(sb.toString());
		if (bean.getBunkerNo() != null && !bean.getBunkerNo().isEmpty()) {
			email.setSubject("Purchase Order Surveyor Approved (MARSALINER) for - "+ bean.getBunkerNo());
		} else {
			email.setSubject("Purchase Order Surveyor Approved (MARSALINER) for - "+ bean.getPurchaseOrderNo());
		}
		String filepath = ConfigurationProps.quotationFilesPath+"/"+bean.getBunkerSurveyNo();
		List <String> files = new ArrayList<>();
		File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	files.add(filepath+"/"+fileEntry.getName());
				        System.out.println("File Path : "+filepath+"/"+fileEntry.getName());
			        }
			    }
		}
		
		  
		  
				try {
					MailUtility.sendMailMultipleAttachments(email, files);
					bean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					bean.setSuccess(false);
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}


	private List<PurchaseOrderBean> fetchFileName(String poNumber) {
	    List<PurchaseOrderBean> bean = new ArrayList<>();
	    try {
	    	String filepath = ConfigurationProps.purchaseOrderFilesPath + "/" + poNumber;
	        File folder = new File(filepath);
	        
	        if(folder.exists() && folder.listFiles() != null) { 
	            for (File fileEntry : folder.listFiles()) {
	                if (!fileEntry.isDirectory()) {
	                    PurchaseOrderBean bean1 = new PurchaseOrderBean();
	                    bean1.setFilename(fileEntry.getName());
	                    
	                    bean1.setFilepath("/MARSALINER" + filepath);
	                    
	                    bean.add(bean1);
	                }
	            }
	        } 
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return bean;
	}
	
	@Override
	public PurchaseOrderBean sendMail(String purchaseOrderNo) throws CustomException {
		PurchaseOrderBean bean = new PurchaseOrderBean();
		final Email email = new Email();
		StringBuffer sb = new StringBuffer();
		try{

			bean=jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getbunkerValues, new Object[] { purchaseOrderNo },new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			bean.setSuccess(false);
			sb.append("<br><br><html><body>");
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>"
							+ "THE FOLLOWING BUNKER SURVEYOR INVOICE WAS APPROVED</b></FONT></td></tr></TABLE><br> ");

			sb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: #acd457;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE ORDER NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>PORT OF SUPPLY</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIER NAME</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIED DATE</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BUNKER CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SURVEY CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
							+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>SURVEYOR FEE</b></font></TD>"
							+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>QUANTITY</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED BY</b></font></TD>"
							+ "</TR>");

				  sb.append("<TR><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getPurchaseOrderNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getVessel()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getVoyage()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getPort()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierName()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierDate()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerConf()
							+ "</font></TD><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getInvoiceNo()
							+ "</font></TD><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSurveyorFees()
							+ "</font></TD><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getQuantity()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getApprovedBy()
							+ "</font></TD></TR>");
		sb.append("</table></body></html>");

		email.setFromEmailAddress("appsupport@marsaocean.com");
		String[] toMail = { "appsupport@marsaocean.com"  };
		
        if(bean.getSupplierName()==null){
        	
        	bean.setSupplierName("");
        }
        
        String ccmailtemp="";
        
		if(bean.getSupplierName().trim().equalsIgnoreCase("SOUTHERN SEA SHIPPING AGENCY DMCC")){
			
			ccmailtemp = "appsupport@marsaocean.com";
	       
		}else{
			
			ccmailtemp = "appsupport@marsaocean.com" ;	
		}
	
		String[] ccMail = ccmailtemp.split(",");
		String[] bccMail = { "support@paragondynamics.in"  };

		email.setToEmailAddress(toMail);
		email.setCcEmailAddress(ccMail);
		email.setBccEmailAddress(bccMail);;
		email.setBodyText(sb.toString());
		//email.setBodyHtml(sb.toString());
		if (bean.getBunkerNo() != null && !bean.getBunkerNo().isEmpty()) {
			email.setSubject("Purchase Order Surveyor Approved (MARSALINER) for - "+ bean.getBunkerNo());
		} else {
			email.setSubject("Purchase Order Surveyor Approved (MARSALINER) for - "+ bean.getPurchaseOrderNo());
		}
		String filepath = ConfigurationProps.quotationFilesPath+"/"+bean.getBunkerSurveyNo();
		List <String> files = new ArrayList<>();
		File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	files.add(filepath+"/"+fileEntry.getName());
				        System.out.println("File Path : "+filepath+"/"+fileEntry.getName());
			        }
			    }
		}
		
		  
		  
				try {
					MailUtility.sendMailMultipleAttachments(email, files);
					bean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					bean.setSuccess(false);
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<PurchaseOrderBean> getPurchaseOrderLabInvConf() throws CustomException {
		// TODO Auto-generated method stub
		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		try {
			// getPurchaseOrderList =
			// jdbcTemplate.query(PurchaseOrderQueryUtil.getPurchaseOrderList,
			// new BeanPropertyRowMapper<PurchaseOrderBean>(
			// PurchaseOrderBean.class));
			List<Map<String, Object>> rows = null;

			rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getPurchaseOrderLabInvConf);
			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setInvoiceNo((String) row.get("invoiceNo"));
				purchaseOrder.setSurveyorFee((String) (row.get("surveyorFee")));

				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setVerifyRemarks((String) row.get("verifyRemarks"));
				purchaseOrder.setVerifyFlag((String) row.get("verifyFlag"));
				purchaseOrder.seteStatus((String) row.get("eStatus"));
				purchaseOrder.setType((String) row.get("type"));
				purchaseOrder.setNominationDate((String) row.get("nominationDate"));

				purchaseOrder.setBunkerNo((String) row.get("bunkerNo"));

				purchaseOrder.setVerifyview((String) row.get("verifyview"));
				purchaseOrder.setSurveyorFee((String) row.get("surveyorFee"));
				purchaseOrder.setCurrencyCode((String) row.get("currencyCode"));
				purchaseOrder.setBunkerLabInvConfNo((String) row.get("liv_code"));
				purchaseOrder.setFiles(fetchFileName((String) row.get("liv_code")));
				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			LOGGER.error("Error in Purchase Order List", e);
		}

		return getPurchaseOrderList;
	}

	@Override
	public PurchaseOrderBean verifyRemarksLabInvConfPO(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		// TODO Auto-generated method stub
		PurchaseOrderBean purchaseOrderBean1 = new PurchaseOrderBean();
		PurchaseOrderBean purchaseOrderBean2 = new PurchaseOrderBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			jdbcTemplate.update(PurchaseOrderQueryUtil.updateVerifyRemarksLabInvConfPO, purchaseOrderBean.getVerifyRemarks().toUpperCase(), "Y", userDetails.getUserId(),
					purchaseOrderBean.getPurchaseOrderNo());

			jdbcTemplate.update(PurchaseOrderQueryUtil.ApproveLabInvConfPurchaseInvoice, "N", userDetails.getUserId(), purchaseOrderBean.getBunkerSurveyNo());
			purchaseOrderBean2 = sendEmailForLabInvConfirmation(purchaseOrderBean);
			purchaseOrderBean1.setSuccess(purchaseOrderBean2.isSuccess());
			purchaseOrderBean1.setMsg("PO Verified");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseOrderBean1;
	}

	private PurchaseOrderBean sendEmailForLabInvConfirmation(PurchaseOrderBean purchaseOrderBean) {
		// TODO Auto-generated method stub
		PurchaseOrderBean bean = new PurchaseOrderBean();
		final Email email = new Email();
		StringBuffer sb = new StringBuffer();
		try{

			bean=jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getbunkerValuesLabInvConfPO, new Object[] { purchaseOrderBean.getPurchaseOrderNo() },new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			bean.setSuccess(false);
			sb.append("<br><br><html><body>");
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>"
							+ "THE FOLLOWING BUNKER LAB INVOICE CONFIRMATION WAS APPROVED</b></FONT></td></tr></TABLE><br> ");

			sb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: #acd457;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE ORDER NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>PORT OF SUPPLY</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIER NAME</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIED DATE</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BUNKER CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LAB INVOICE CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SURVEYOR FEE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>QUANTITY</b></font></TD>"
							+ "</TR>");

				  sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getPurchaseOrderNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getVessel()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getPort()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierName()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierDate()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerConf()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getInvoiceNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSurveyorFees()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getQuantity()
							+ "</font></TD></TR>");
		sb.append("</table></body></html>");

		email.setFromEmailAddress("appsupport@marsaocean.com");
		String[] toMail = { "appsupport@marsaocean.com" }; 
		
        if(bean.getSupplierName()==null){
        	
        	bean.setSupplierName("");
        }
        
        String ccmailtemp="";
        
		if(bean.getSupplierName().trim().equalsIgnoreCase("SOUTHERN SEA SHIPPING AGENCY DMCC")){
			
			ccmailtemp = "appsupport@marsaocean.com";
	       
		}else{
			
			ccmailtemp = "appsupport@marsaocean.com" ;	
		}
	
		String[] ccMail = ccmailtemp.split(",");
		String[] bccMail = { "support@paragondynamics.in"  };

		email.setToEmailAddress(toMail);
		email.setCcEmailAddress(ccMail);
		email.setBccEmailAddress(bccMail);;
		email.setBodyText(sb.toString());
		
		if (bean.getBunkerNo() != null && !bean.getBunkerNo().isEmpty()) {
			email.setSubject("Purchase Order - Lab Invoice Approved for (MARSALINER) - "+ bean.getBunkerNo());
		} else {
			email.setSubject("Purchase Order - Lab Invoice Approved for (MARSALINER) - "+ bean.getPurchaseOrderNo());
		}
		String filepath = ConfigurationProps.exportFilesPath+"/"+bean.getBunkerSurveyNo();
		List <String> files = new ArrayList<>();
		File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	files.add(filepath+"/"+fileEntry.getName());
				        System.out.println("File Path : "+filepath+"/"+fileEntry.getName());
			        }
			    }
		}
		
		  
		  
				try {
					MailUtility.sendMailMultipleAttachments(email, files);
					bean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					bean.setSuccess(false);
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public PurchaseOrderBean cancelLabInvConfPO(String purchaseOrderId) throws CustomException {
		// TODO Auto-generated method stub
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		String verifyRemarks = "LAB INV CONF CANCELLED";
		String append = "";
		String query = "";
		String oldJVNo = "";
		String jvNarration = "";
		int len;
		String pinNo = "";
		CallableStatement callableStmt = null;
		Connection connection = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			Calendar calendar = Calendar.getInstance();
			String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
			String year = String.valueOf(calendar.get(Calendar.YEAR));
			String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
			String ledgerDate = month + "/" + day + "/" + year;

			String checkPOCancel = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.checkLabInvConPOCancel, String.class, purchaseOrderId);

			jdbcTemplate.update(PurchaseOrderQueryUtil.updateVerifyRemarksLabInvConPO, verifyRemarks, "Y", userDetails.getUserId(), purchaseOrderId);

			if (checkPOCancel.equals("0")) {
				purchaseOrder.setMsg("PO Cancelled");
				purchaseOrder.setCancelStatus(true);
				String poCancel = "CANCELLED";
				jdbcTemplate.update(PurchaseOrderQueryUtil.updateLabInvConfPOCancel, poCancel, purchaseOrderId);
				// send purchase order cancel mail
				// sendPOMail(purchaseOrderId, userDetails.getUserId());
			} else {
				purchaseOrder.setMsg("PO Already Cancelled");
				purchaseOrder.setCancelStatus(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return purchaseOrder;
	}

	@Override
	public List<PurchaseOrderBean> getlabInvoiceConfirmListPO() throws CustomException {
		// TODO Auto-generated method stub
		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getLabInvConfConfirmList);
			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setInvoiceNo((String) row.get("invoiceNo"));
				purchaseOrder.setBunkerNo((String) row.get("bunkerNo"));
				purchaseOrder.setSurveyorFee((String) (row.get("surveyorFee")));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setVerifyRemarks((String) row.get("verifyRemarks"));
				purchaseOrder.setVerifyFlag((String) row.get("verifyFlag"));
				purchaseOrder.setBunkerLabInvConfNo((String) row.get("liv_code"));
				purchaseOrder.setFiles(fetchFileName((String) row.get("liv_code")));

				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			LOGGER.error("Error in Purchase Order List", e);
		}

		return getPurchaseOrderList;
	}

	@Override
	public PurchaseOrderBean sendMailLabInvConfPO(String purchaseOrderNo) throws CustomException {
		// TODO Auto-generated method stub
		PurchaseOrderBean bean = new PurchaseOrderBean();
		final Email email = new Email();
		StringBuffer sb = new StringBuffer();
		try{

			bean=jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.getbunkerValuesLabInvConfPO, new Object[] { purchaseOrderNo },new BeanPropertyRowMapper<>(PurchaseOrderBean.class));

			bean.setSuccess(false);
			sb.append("<br><br><html><body>");
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>"
							+ "THE FOLLOWING BUNKER LAB INVOICE CONFIRMATION WAS APPROVED</b></FONT></td></tr></TABLE><br> ");

			sb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: #acd457;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE ORDER NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>PORT OF SUPPLY</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIER NAME</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIED DATE</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BUNKER CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LAB INVOICE CONFIRMATION NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SURVEYOR FEE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>QUANTITY</b></font></TD>"
							+ "</TR>");

				  sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getPurchaseOrderNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getVessel()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getPort()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierName()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSupplierDate()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getBunkerConf()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getInvoiceNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getSurveyorFees()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ bean.getQuantity()
							+ "</font></TD></TR>");
		sb.append("</table></body></html>");

		email.setFromEmailAddress("appsupport@marsaocean.com");
		String[] toMail = { "appsupport@marsaocean.com"}; 
		
        if(bean.getSupplierName()==null){
        	
        	bean.setSupplierName("");
        }
        
        String ccmailtemp="";
        
		if(bean.getSupplierName().trim().equalsIgnoreCase("SOUTHERN SEA SHIPPING AGENCY DMCC")){
			
			ccmailtemp = "appsupport@marsaocean.com";
	       
		}else{
			
			ccmailtemp = "appsupport@marsaocean.com" ;	
		}
	
		String[] ccMail = ccmailtemp.split(",");
		String[] bccMail = { "support@paragondynamics.in"  };

		email.setToEmailAddress(toMail);
		email.setCcEmailAddress(ccMail);
		email.setBccEmailAddress(bccMail);;
		email.setBodyText(sb.toString());
		
		if (bean.getBunkerNo() != null && !bean.getBunkerNo().isEmpty()) {
			email.setSubject("Purchase Order - Lab Invoice Approved for (MARSALINER) - "+ bean.getBunkerNo());
		} else {
			email.setSubject("Purchase Order - Lab Invoice Approved for (MARSALINER) - "+ bean.getPurchaseOrderNo());
		}
		String filepath = ConfigurationProps.exportFilesPath+"/"+bean.getBunkerSurveyNo();
		List <String> files = new ArrayList<>();
		File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	files.add(filepath+"/"+fileEntry.getName());
				        System.out.println("File Path : "+filepath+"/"+fileEntry.getName());
			        }
			    }
		}
		
		  
		  
				try {
					MailUtility.sendMailMultipleAttachments(email, files);
					bean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
					bean.setSuccess(false);
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public String generateExcelReport(String path, String number) throws IOException {
		String fileName = "";
		
		String Formcode = "F2610";
		String Exporttype=".xlsx";
		String ExportName="PurchaseOrderReport";
		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("PO REPORT");
			sheet1.setZoom(5, 5);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.DARK_BLUE.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.WHITE.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);
			
			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.DARK_BLUE.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.WHITE.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 1;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			org.apache.poi.ss.usermodel.Cell cell;
			//setHeading(wb, my_style2);

			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 18));
			cell = row0.createCell((short) 0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("PURCHASE ORDER REPORT");

			cell = row1.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Confirmation NO.");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Order Date");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Traders");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Suppliers");
			
			cell = row1.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Vessel");

			cell = row1.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Type");

			cell = row1.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Port");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Voy No.");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Supply Date");

			cell = row1.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Nom. Qty");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Act. Qty");

			cell = row1.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Fixture Rate");

			cell = row1.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO (Value)");

			cell = row1.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Other Costs");

			cell = row1.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Total Bunker Value");

			cell = row1.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Invoice No.");

			cell = row1.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Fixture Month");

			cell = row1.createCell((short) 17);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Platts BW");

			cell = row1.createCell((short) 18);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Platts Port");
	
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getExcelExportData);

			for (Map<String, Object> values : lbunkerVal) {
				rowNumber += 1;
				Row row = sheet1.createRow((short) rowNumber);

				cell = row.createCell((short) 0);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("purchase_ref_no").toString()));

				cell = row.createCell((short) 1);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("orderDate").toString()));

				cell = row.createCell((short) 2);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("trader").toString()));

				cell = row.createCell((short) 3);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("supplier").toString()));

				cell = row.createCell((short) 4);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("vesselName").toString()));

				cell = row.createCell((short) 5);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("bunkerType").toString()));

				cell = row.createCell((short) 6);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("port").toString()));

				cell = row.createCell((short) 7);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("voyageId").toString()));

				cell = row.createCell((short) 8);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("supplyDate").toString()));

				cell = row.createCell((short) 9);
				cell.setCellValue(Double.parseDouble(values.get("nomQuantity").toString()));

				cell = row.createCell((short) 10);
				cell.setCellValue(Double.parseDouble(values.get("delQuantity").toString()));

				cell = row.createCell((short) 11);
				cell.setCellValue(Double.parseDouble(values.get("rateUSD").toString()));

				cell = row.createCell((short) 12);
				cell.setCellValue(Double.parseDouble(values.get("vlsfoValue").toString()));

				cell = row.createCell((short) 13);
				cell.setCellValue(Double.parseDouble(values.get("otherCost").toString()));

				cell = row.createCell((short) 14);
				cell.setCellValue(Double.parseDouble(values.get("totalBunCost").toString()));

				cell = row.createCell((short) 15);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("invoiceNo").toString()));
				
				cell = row.createCell((short) 16);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("fixtureMont").toString()));

				cell = row.createCell((short) 17);
				cell.setCellValue(Double.parseDouble(values.get("plattBW").toString()));

				cell = row.createCell((short) 18);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("port_sub_field").toString()));

			}
			for (int i = 0; i < 18; i++) {
					sheet1.autoSizeColumn(i);
			}
			sheet1.setColumnWidth(0, 20*400);
			sheet1.setZoom(9, 8);

			writeExcel(wb, path, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private void setHeading(Workbook wb, CellStyle cellStyle) {
		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Bell MT");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
		String l_str_file_out = filePath  +File.separator + "/PurchaseOrderReport" + number + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}
	
	@Override
	public PurchaseOrderBean submitFeedback(PurchaseOrderBean purchaseOrderBean) {
		PurchaseOrderBean bean = new PurchaseOrderBean();
		boolean isSuccess = false;
		Connection conn = null;
		int value = 0;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();

			value = jdbcTemplate.update(PurchaseOrderQueryUtil.INSERT_FEEDBACK, new Object[] { purchaseOrderBean.getPurchaseOrderNo(),
					purchaseOrderBean.getPointOne(), purchaseOrderBean.getPointTwo(), purchaseOrderBean.getPointThree(),purchaseOrderBean.getPointFour(),
					purchaseOrderBean.getPointFive(), purchaseOrderBean.getPointSix(), purchaseOrderBean.getPointSeven(), purchaseOrderBean.getPointEight(),
					purchaseOrderBean.getPointNine(), purchaseOrderBean.getPointTen(), purchaseOrderBean.getBarge(), purchaseOrderBean.getCaptName(), 
					purchaseOrderBean.getCaptRank(), purchaseOrderBean.getRemarks(), purchaseOrderBean.getCreatedBy()});
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}
	
	@Override
	public boolean checkPOFeedbackSumitted(String poNumber) {
		boolean isSuccess = false;
		int value = 0;
		try {	
			value = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.CHECK_PO_FEEDBACK_EXIST, new Object[] { poNumber }, Integer.class);
			if (value > 0) {
				isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}	
	
	@Override
	public PurchaseOrderBean viewPOFeedback(String purchaseOrderId) {
		PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
		List<PurchaseOrderBean> fuelList = new ArrayList<>();
		double amountFuel = 0;
		double supQtyFuel = 0;
		double amountGas = 0;
		double supQtyGas = 0;
		double supQtyBarging = 0;
		double amountBarging = 0;
		double creditAmount = 0;

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.get_feedback_detail, new Object[] { purchaseOrderId });
			for (Map row : rows) {
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchase_order_no"));
				purchaseOrder.setPointOne((String) row.get("point_one"));
				purchaseOrder.setPointTwo((String) row.get("point_two"));
				purchaseOrder.setPointThree((String) row.get("point_three"));
				purchaseOrder.setPointFour((String) row.get("point_four"));
				purchaseOrder.setPointFive((String) row.get("point_five"));
				purchaseOrder.setPointSix((String) row.get("point_six"));
				purchaseOrder.setPointSeven((String) row.get("point_seven"));
				purchaseOrder.setPointEight((String) row.get("point_eight"));
				purchaseOrder.setPointNine((String) row.get("point_nine"));
				purchaseOrder.setPointTen((String) row.get("point_ten"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setCaptName((String) row.get("captain_name"));
				purchaseOrder.setCaptRank((String) row.get("captain_rank"));
				purchaseOrder.setBarge((String) row.get("barge"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return purchaseOrder;
	}
	

	@Override
	public List<PurchaseOrderBean> getsupplierFeedbackList() throws CustomException {

		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		List<PurchaseOrderBunkerDtlBean> getPOBunkDtl = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = null;
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getSupplierFeedbackList);

			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setBunkerName((String) row.get("bunkerType"));
				purchaseOrder.setQuantityNomin((Double.parseDouble(row.get("quantity").toString())));
				purchaseOrder.setQuantityNew((Double.parseDouble(row.get("quantityDelivered").toString())));
				purchaseOrder.setAmount((Double.parseDouble(row.get("amount").toString())));
				purchaseOrder.setPrice((Double.parseDouble(row.get("price").toString())));
				purchaseOrder.setInitial((Double.parseDouble(row.get("initial").toString())));
				purchaseOrder.setPhySupplier((String) row.get("phySupplier"));
				purchaseOrder.setBndNo((String) row.get("bnd_no"));
				purchaseOrder.setVesselEmailID(String.valueOf(row.get("vesselemailID")));
				purchaseOrder.setFeedbackMailCount(Integer.parseInt(row.get("feedbackMailCount").toString()));
				purchaseOrder.setFeedbackSubmitCount(Integer.parseInt(row.get("feedbackSubmitCount").toString()));
				purchaseOrder.setUploadfiles(fetchFileName(purchaseOrder.getPurchaseOrderNo()));

				purchaseOrder.setFeedbackMailDate(String.valueOf(row.get("feedback_date")));
				purchaseOrder.setFeedbackMailSentBy(String.valueOf(row.get("feedback_sentBy")));
				purchaseOrder.setPhySupplier((String) row.get("phySupplier"));
								
				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Purchase Order List", e);
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3800","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return getPurchaseOrderList;
	}
	

	@Override
	public List<PurchaseOrderBean> getsupplierFeedbackConfirmList() throws CustomException {

		List<PurchaseOrderBean> getPurchaseOrderList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getSupplierFeedbackConfirmList);
			for (Map row : rows) {
				PurchaseOrderBean purchaseOrder = new PurchaseOrderBean();
				purchaseOrder.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				purchaseOrder.setBunkerConf((String) row.get("bunkerConf"));
				purchaseOrder.setVessel((String) row.get("vessel"));
				purchaseOrder.setVesselEmailID((String) row.get("vesselEmailID"));
				purchaseOrder.setVesselId((String) row.get("vesselId"));
				purchaseOrder.setVoyage((String) row.get("voyage"));
				purchaseOrder.setBunkerQuotId((String) row.get("bunkerQuotId"));
				purchaseOrder.setSupplierName((String) row.get("supplierName"));
				purchaseOrder.setSupplierCode((String) row.get("supplierCode"));
				purchaseOrder.setSupplierDate((String) row.get("supplierDate"));
				purchaseOrder.setPort((String) row.get("port"));
				purchaseOrder.setRequestNo((String) row.get("requestNo"));
				purchaseOrder.setRemarks((String) row.get("remarks"));
				purchaseOrder.setVerifyRemarks((String) row.get("verifyRemarks"));
				purchaseOrder.setVerifyFlag((String) row.get("verifyFlag"));
				purchaseOrder.setBunkerName((String) row.get("bunkerType"));
				purchaseOrder.setVerifiedBy((String) row.get("verified_by"));
				purchaseOrder.setQuantityNew((Double.parseDouble(row.get("quantity").toString())));
				purchaseOrder.setAmount((Double.parseDouble(row.get("amount").toString())));
				purchaseOrder.setPrice((Double.parseDouble(row.get("price").toString())));
				purchaseOrder.setBndNo((String) row.get("bnd_no"));
				purchaseOrder.setFeedbackMailCount(Integer.parseInt(row.get("feedbackMailCount").toString()));
				purchaseOrder.setFeedbackSubmitCount(Integer.parseInt(row.get("feedbackSubmitCount").toString()));
				purchaseOrder.setBarge(String.valueOf(row.get("barge")));
				purchaseOrder.setFeedbackMailDate(String.valueOf(row.get("feedback_submitted_date")));
				purchaseOrder.setCaptName(String.valueOf(row.get("feedback_submitted_by")));
				purchaseOrder.setTotalRating(Integer.parseInt(row.get("total_rating").toString()));
				purchaseOrder.setAverageRating(Integer.parseInt(row.get("average_rating").toString()));
				purchaseOrder.setPhySupplier((String) row.get("phySupplier"));

				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Purchase Order List", e);
		}

		return getPurchaseOrderList;
	}
	
	@Override
	public boolean deleteandreSendMailFeedback(HttpServletRequest request, HttpServletResponse response, String poNumber) throws Exception {
		boolean values = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			jdbcTemplate.update(PurchaseOrderQueryUtil.delete_supplier_feedback, poNumber);
			
			String Link = "https://80.227.247.14:8041/MARSALINER/bunkerFeedback/";
//			String Link = "http://localhost:8087/MARSALINER/bunkerFeedback/";
			Link = Link + CipherCryptoAdmin.Encrypt(poNumber).replaceAll("/", "@") + "/"
					+ (CipherCryptoAdmin.Encrypt(Calendar.getInstance().getTimeInMillis() + "").replaceAll("/", "@")) + "/a";

			String suppliedDate = "";
			String suppliedFuel = "";
			String suppliedQty = "";
			String vesselCode = "";
			String vesselName = "";
			String toMailID = "";
			String vendor = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.GET_PO_DETAIL_FEEDBACK,new Object[] { poNumber });
			for (Map<String, Object> row : rows) {
				suppliedDate = row.get("supplied_dt").toString();
				suppliedFuel = row.get("fuel_type").toString();
				suppliedQty = row.get("supplied_qty").toString();
				vesselCode = row.get("vessel_code").toString();
				vesselName = row.get("vessel_name").toString();
				toMailID = row.get("vessel_email_id").toString();
				vendor = row.get("vendor_name").toString();
			}
			
			final Email email = new Email();
			StringBuffer sbf = new StringBuffer();
			sbf.append("<b>Dear Master</b>,");
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("Please click the <a href='" + Link + "' style='color:red'>" + "Feedback" + "</a> link to submit your feedback for the supplier.");
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("Supplied Date : " + suppliedDate);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			// Password"+"</a>");
			sbf.append("<br>");
			sbf.append("Supplied Qty : " + suppliedQty);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			// Password"+"</a>");
			sbf.append("<br>");
			sbf.append("Fuel Type : " + suppliedFuel);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			sbf.append("<br>");
			sbf.append("Vendor : " + vendor);
			// sbf.append("Link :-<a href='"+Link+"'>"+"Reset Feedertech
			// Password"+"</a>");
			sbf.append("<br>");
			sbf.append("<br>");
			/* sbf.append("** Link will be expired after 24 Hours."); */
			sbf.append("<br>");
			sbf.append("<br>");
			sbf.append("<b>Regards,</b>");
			sbf.append("<br>");
			sbf.append("<b>Commericial Team</b>");
			email.setSubject("Supplier Feedback - " +vesselName);
			email.setBodyHtml(sbf.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			String[] toMailIDs = toMailID.split(",");
			email.setToEmailAddress(toMailIDs);
			String[] toCCMailIds = {"appsupport@marsaocean.com"};
			email.setCcEmailAddress(toCCMailIds);

			int seq = insertMailSentDetails(poNumber, userDetails.getUserId(), null, "appsupport@marsaocean.com", toMailID);

			final Email emailData = email;
			final String emailAttachment = null;
			final int emailSeq = seq;
			values = true;
			new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						Thread.sleep(1000);
						MailUtility.sendMail(email, "");
						if (emailSeq != 0) {
							updateMailSentDetails(emailSeq);
						}
					} catch (Exception e) {
						String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
						try {
							updateMailSentErrorDetails(emailSeq, error[0] + "-" + error[1]);
						} catch (Exception e1) {
							e1.printStackTrace();
						}
						e.printStackTrace();
					}
				}
			}).start();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return values;
	}

	public String getRefernceNoJV(String sCompanyCode, String journalNumber) throws CustomException {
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

	@Override
	public List<SupplierMonthlyFeedbackBean> getsupplierMonthlyFeedbackList(String yearID, String portCode) throws CustomException {

		List<SupplierMonthlyFeedbackBean> getPurchaseOrderList = new ArrayList<>();
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.getSupplierMonthlyFeedbackList, new Object[] { yearID, portCode });

			for (Map row : rows) {
				SupplierMonthlyFeedbackBean purchaseOrder = new SupplierMonthlyFeedbackBean();
				purchaseOrder.setSupplierName((String) row.get("suppliername"));
				
				BigDecimal janDecimal = (BigDecimal) row.get("jan_percent");
				purchaseOrder.setJan_percent(janDecimal.intValue());

				BigDecimal febDecimal = (BigDecimal) row.get("feb_percent");
				purchaseOrder.setFeb_percent(febDecimal.intValue());

				BigDecimal marDecimal = (BigDecimal) row.get("mar_percent");
				purchaseOrder.setMar_percent(marDecimal.intValue());

				BigDecimal aprlDecimal = (BigDecimal) row.get("apr_percent");
				purchaseOrder.setApr_percent(aprlDecimal.intValue());

				BigDecimal mayDecimal = (BigDecimal) row.get("may_percent");
				purchaseOrder.setMay_percent(mayDecimal.intValue());

				BigDecimal junDecimal = (BigDecimal) row.get("jun_percent");
				purchaseOrder.setJun_percent(junDecimal.intValue());

				BigDecimal julDecimal = (BigDecimal) row.get("jul_percent");
				purchaseOrder.setJul_percent(julDecimal.intValue());

				BigDecimal augDecimal = (BigDecimal) row.get("aug_percent");
				purchaseOrder.setAug_percent(augDecimal.intValue());

				BigDecimal sepDecimal = (BigDecimal) row.get("sep_percent");
				purchaseOrder.setSep_percent(sepDecimal.intValue());

				BigDecimal octDecimal = (BigDecimal) row.get("oct_percent");
				purchaseOrder.setOct_percent(octDecimal.intValue());

				BigDecimal novDecimal = (BigDecimal) row.get("nov_percent");
				purchaseOrder.setNov_percent(novDecimal.intValue());

				BigDecimal decDecimal = (BigDecimal) row.get("dec_percent");
				purchaseOrder.setDec_percent(decDecimal.intValue());
				
				getPurchaseOrderList.add(purchaseOrder);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return getPurchaseOrderList;
	}
	
	private void sendPOVerifiedEmail(PurchaseOrderBean purchaseOrderBean) {
	    try {
	        System.out.println("Initiating PO Verified email process for PO: " + purchaseOrderBean.getPurchaseOrderNo());
	        PurchaseOrderBean fullPoBean = getPurchaseOrder(purchaseOrderBean.getPurchaseOrderNo());

	        Email email = new Email();
	        StringBuffer sb = new StringBuffer();

	        sb.append("<html><body>");
	        sb.append("<p>Dear Team,</p>");
	        sb.append("<p>The following Purchase Order has been <b>Verified</b> in the system.</p>");
	        sb.append("<table border='1' cellpadding='5' cellspacing='0' style='border-collapse: collapse; font-family: Arial, sans-serif; font-size: 13px;'>");
	        sb.append("<tr><td style='background-color: #f2f2f2; width: 150px;'><b>PO Number</b></td><td>").append(fullPoBean.getPurchaseOrderNo() != null ? fullPoBean.getPurchaseOrderNo() : "").append("</td></tr>");
	        sb.append("<tr><td style='background-color: #f2f2f2;'><b>Bunker Conf No</b></td><td>").append(fullPoBean.getBunkerConf() != null ? fullPoBean.getBunkerConf() : "").append("</td></tr>");
	        sb.append("<tr><td style='background-color: #f2f2f2;'><b>Vessel / Voyage</b></td><td>").append(fullPoBean.getVessel() != null ? fullPoBean.getVessel() : "").append(" / ").append(fullPoBean.getVoyage() != null ? fullPoBean.getVoyage() : "").append("</td></tr>");
	        sb.append("<tr><td style='background-color: #f2f2f2;'><b>Supplier</b></td><td>").append(fullPoBean.getSupplierName() != null ? fullPoBean.getSupplierName() : "").append("</td></tr>");
	        sb.append("</table>");
	        sb.append("<br><p>Please find the Bunker Confirmation and supporting documents attached.</p>");
	        sb.append("<br><p>Regards,<br/><b>Commercial Team</b><br/>Marsa Ocean Shipping</p>");
	        sb.append("</body></html>");

	        email.setFromEmailAddress("appsupport@marsaocean.com"); 
	        
	        String[] toMail = { "Kausalya@marsagrp.com" };
	        email.setToEmailAddress(toMail);

	        String[] bccMail = { "Kausalya@marsagrp.com" };
	        email.setBccEmailAddress(bccMail);
	        
	        email.setSubject("Bunker Purchase Order Confirmation (MARSALINER) - " + fullPoBean.getPurchaseOrderNo());
	        email.setBodyHtml(sb.toString());

	        List<String> filesToAttach = new ArrayList<>();
	        String filepath = ConfigurationProps.purchaseOrderFilesPath + File.separator + purchaseOrderBean.getPurchaseOrderNo();
	        File folder = new File(filepath);

	        if (folder.exists() && folder.listFiles() != null) {
	            for (File fileEntry : folder.listFiles()) {
	                if (!fileEntry.isDirectory()) {
	                    filesToAttach.add(filepath + File.separator + fileEntry.getName());
	                }
	            }
	        }

	        if (filesToAttach.isEmpty()) {
	            MailUtility.sendMail(email, ""); 
	            System.out.println("PO Verified email sent successfully (No attachments) for PO: " + purchaseOrderBean.getPurchaseOrderNo());
	        } else {
	            MailUtility.sendMailMultipleAttachments(email, filesToAttach); 
	            System.out.println("PO Verified email sent successfully with " + filesToAttach.size() + " attachment(s) for PO: " + purchaseOrderBean.getPurchaseOrderNo());
	        }

	    } catch (Exception e) {
	        System.out.println("Failed to send PO Verified email for PO: " + purchaseOrderBean.getPurchaseOrderNo());
	        e.printStackTrace();
	    }
	}
	
	@Override	
	public void insertFiles(String poNo, String filename, String path) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try { 	
			jdbcTemplate.update(PurchaseOrderQueryUtil.INSERT_FILES, new Object[] { poNo, filename, path, userDetails.getUserId() });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}
	
	@Override
	public boolean deleteuploadedFiles(PurchaseOrderBean purchaseOrderBean) {
		boolean isdeleted = false;
		try {
			deleteSavedFiles(purchaseOrderBean.getPurchaseOrderNo(), purchaseOrderBean.getFilename());
			jdbcTemplate.update(PurchaseOrderQueryUtil.DELETE_FILE, purchaseOrderBean.getPurchaseOrderNo(), purchaseOrderBean.getFilename());
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
	
	/**
	 * Copies the files uploaded on the purchase order (po_bunker_supplied_files, purchaseOrderFilesPath/PO no) to the purchase invoice created by
	 * the PO verify, in the place the purchase invoice screens read them from: quotationFilesPath/invoice no and a quotation_files row, as
	 * PurchaseInvoiceDAOImpl.FileCopyThread does for a draft. The PO files are copied, never moved or deleted. A file already attached to the
	 * invoice, or already in its folder, is left as it is; a missing or failing file is skipped and logged without failing the verify.
	 */
	private void poFileCopyToPurchaseInvoice(String purchaseOrderNo, String purchaseInvoiceNo) {
		copyPOFilesToPurchaseInvoice(purchaseOrderNo, purchaseInvoiceNo, false, null);
	}

	/**
	 * The copy behind poFileCopyToPurchaseInvoice, also used by the one-time sync of old POs. With dryRun nothing is copied or inserted: each file
	 * is only reported as it would be handled. report may be null (the PO verify does not need one).
	 */
	private void copyPOFilesToPurchaseInvoice(String purchaseOrderNo, String purchaseInvoiceNo, boolean dryRun, List<Map<String, Object>> report) {
		if (purchaseOrderNo == null || purchaseOrderNo.trim().isEmpty() || purchaseInvoiceNo == null || purchaseInvoiceNo.trim().isEmpty()) {
			return;
		}
		List<PurchaseOrderBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(PurchaseOrderQueryUtil.getFileList, new Object[] { purchaseOrderNo.trim() }, new BeanPropertyRowMapper<>(PurchaseOrderBean.class));
		} catch (Exception e) {
			e.printStackTrace();
			addPOFileSyncRow(report, purchaseOrderNo, purchaseInvoiceNo, "", "FAILED", "PO file list not read: " + e.getMessage());
			return;
		}
		if (fileList.isEmpty()) {
			return;
		}

		String destinationPath = ConfigurationProps.quotationFilesPath + "/" + purchaseInvoiceNo.trim();

		for (PurchaseOrderBean objFile : fileList) {
			String fileName = objFile.getFilename();
			if (fileName == null || fileName.trim().isEmpty()) {
				continue;
			}
			try {
				String originalPath = (objFile.getFilepath() != null && !objFile.getFilepath().trim().isEmpty()) ? objFile.getFilepath().trim()
						: ConfigurationProps.purchaseOrderFilesPath + "/" + purchaseOrderNo.trim();
				File original = new File(originalPath, fileName);
				if (!original.isFile()) {
					original = new File(ConfigurationProps.purchaseOrderFilesPath + "/" + purchaseOrderNo.trim(), fileName);
				}
				if (!original.isFile()) {
					System.out.println("PO file not found, not copied to purchase invoice " + purchaseInvoiceNo + ": " + original.getPath());
					addPOFileSyncRow(report, purchaseOrderNo, purchaseInvoiceNo, fileName, "SOURCE_MISSING", original.getPath());
					continue;
				}

				int rowCount = jdbcTemplate.queryForObject(PurchaseOrderQueryUtil.CHECK_PIN_FILE_EXISTS, new Object[] { purchaseInvoiceNo.trim(), fileName }, Integer.class);
				if (rowCount > 0 || fileExistsIgnoreCase(destinationPath, fileName)) {
					System.out.println("File " + fileName + " already attached to purchase invoice " + purchaseInvoiceNo + ", not copied again");
					addPOFileSyncRow(report, purchaseOrderNo, purchaseInvoiceNo, fileName, "ALREADY_ATTACHED",
							rowCount > 0 ? "row in quotation_files" : "file already in " + destinationPath);
					continue;
				}

				if (dryRun) {
					addPOFileSyncRow(report, purchaseOrderNo, purchaseInvoiceNo, fileName, "WOULD_COPY", original.getPath() + " -> " + destinationPath);
					continue;
				}

				File checkfile = new File(destinationPath);
				if (!checkfile.exists()) {
					checkfile.mkdirs();
				}

				com.google.common.io.Files.copy(original, new File(destinationPath, fileName));
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.INSERT_FILES, new Object[] { purchaseInvoiceNo.trim(), fileName, destinationPath });
				addPOFileSyncRow(report, purchaseOrderNo, purchaseInvoiceNo, fileName, "COPIED", destinationPath);
			} catch (Exception e) {
				System.out.println("PO file " + fileName + " not copied to purchase invoice " + purchaseInvoiceNo);
				e.printStackTrace();
				addPOFileSyncRow(report, purchaseOrderNo, purchaseInvoiceNo, fileName, "FAILED", e.getMessage());
			}
		}
	}

	private void addPOFileSyncRow(List<Map<String, Object>> report, String purchaseOrderNo, String purchaseInvoiceNo, String fileName, String status, String detail) {
		if (report == null) {
			return;
		}
		Map<String, Object> row = new LinkedHashMap<>();
		row.put("purchaseOrderNo", purchaseOrderNo);
		row.put("purchaseInvoiceNo", purchaseInvoiceNo);
		row.put("fileName", fileName);
		row.put("status", status);
		row.put("detail", detail);
		report.add(row);
	}

	/**
	 * One-time sync of the files of POs verified before the verify started copying them: every purchase invoice whose purchase_no is a PO with
	 * uploaded files gets that PO's files, with the same rules as the verify. purchaseOrderNo limits it to one PO (null or empty = all). With
	 * dryRun nothing is changed. Run without a surrounding transaction, so each file is saved on its own.
	 */
	@Override
	public Map<String, Object> syncOldPOFilesToPurchaseInvoice(String purchaseOrderNo, boolean dryRun) {
		Map<String, Object> result = new LinkedHashMap<>();
		List<Map<String, Object>> report = new ArrayList<>();
		List<Map<String, Object>> invoices = new ArrayList<>();
		try {
			if (purchaseOrderNo != null && !purchaseOrderNo.trim().isEmpty()) {
				invoices = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.GET_PIN_FOR_PO_FILES_BY_PO, new Object[] { purchaseOrderNo.trim() });
			} else {
				invoices = jdbcTemplate.queryForList(PurchaseOrderQueryUtil.GET_PIN_FOR_PO_FILES);
			}
			for (Map<String, Object> invoice : invoices) {
				copyPOFilesToPurchaseInvoice(String.valueOf(invoice.get("purchaseorderno")), String.valueOf(invoice.get("invoiceno")), dryRun, report);
			}
		} catch (Exception e) {
			e.printStackTrace();
			result.put("error", e.getMessage());
		}

		Map<String, Integer> counts = new LinkedHashMap<>();
		for (Map<String, Object> row : report) {
			String status = String.valueOf(row.get("status"));
			counts.put(status, counts.containsKey(status) ? counts.get(status) + 1 : 1);
		}
		result.put("dryRun", dryRun);
		result.put("invoicesChecked", invoices.size());
		result.put("counts", counts);
		result.put("files", report);
		System.out.println("PO file sync to purchase invoices (dryRun=" + dryRun + "): " + invoices.size() + " invoices, " + counts);
		return result;
	}

	private boolean fileExistsIgnoreCase(String directoryPath, String fileName) {
		String[] flist = new File(directoryPath).list();
		if (flist != null) {
			for (String name : flist) {
				if (name.equalsIgnoreCase(fileName)) {
					return true;
				}
			}
		}
		return false;
	}

	public void deleteSavedFiles(String purchaseOrderNO, String filename) {
		try {
			String filepath = ConfigurationProps.purchaseOrderFilesPath + "/" + purchaseOrderNO;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.getName().equalsIgnoreCase(filename)) {
						fileEntry.delete();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}

