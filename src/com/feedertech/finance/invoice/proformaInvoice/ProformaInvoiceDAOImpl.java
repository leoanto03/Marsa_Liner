package com.feedertech.finance.invoice.proformaInvoice;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.InvoiceIssuerBankDetail;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.operations.documentation.BillOfLaddingQueryUtill;
import com.feedertech.operations.documentation.BillOfLaddingResultBean;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;

@Repository
public class ProformaInvoiceDAOImpl implements ProformaInvoiceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ProformaInvoiceDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public List<ProformaInvoiceBean> getInvoiceList(int limit, int offset, String userId) throws CustomException {
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userCmp = userDetails.getCompanyCode();
			
			boolean isAgent = userDetails.isAgent();
			String portList=userDetails.getUserPortStr();
			
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query="select * from proforma_invoice_view() " ;//InvoiceQueryUtil.GETInvoiceALL_Fltr_PC;
			if (isAgent) {
			    query += " where pol in (" + portList + ")";
			}
			
			query = query +  " order by created_dt desc";
			
			List<ProformaInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			
			

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public List<ProformaInvoiceBean> defaultlist() throws CustomException {
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userCmp = userDetails.getCompanyCode();
			
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query="select * from proforma_invoice_view() " ;//InvoiceQueryUtil.GETInvoiceALL_Fltr_PC;
			query = query +  " order by created_dt desc";
			
			List<ProformaInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			
			

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	@Override
	public List<ProformaInvoiceBean> deletedlist() throws CustomException {
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userCmp = userDetails.getCompanyCode();
			
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query="select * from vw_pro_invoice_view_delete()" ;//InvoiceQueryUtil.GETInvoiceALL_Fltr_PC;
			//query = query +  " order by created_dt desc";
			
			List<ProformaInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			
			

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<ProformaInvoiceBean> deactivatedlist() throws CustomException {
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userCmp = userDetails.getCompanyCode();
			
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query="select * from vw_pro_invoice_view_deactivate() " ;//InvoiceQueryUtil.GETInvoiceALL_Fltr_PC;
			//query = query +  " order by created_dt desc";
			
			List<ProformaInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			
			

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}


	@Override
	public List<ProformaInvoiceBean> getInvoiceGenerateList(int limit, int offset, String userId) throws CustomException {
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userCmp = userDetails.getCompanyCode();
			
			boolean isAgent = userDetails.isAgent();
			String portList=userDetails.getUserPortStr();
			
			String query="select * from vw_pro_invoice_onload() where 1=1 " ;//InvoiceQueryUtil.GETInvoiceALL_Fltr_PC;
			if (isAgent) {
			    query += " and  pol in (" + portList + ")";
			}
			
			query = query +  " order by created_dt desc";
			
			//System.out.println(query);
			
			List<ProformaInvoiceBean> lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			
			return lInvoiceBean;
		} catch (DataAccessException e) {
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

	@Override
	public ProformaInvoice getEdiData(String InvoiceNumber) {
		ProformaInvoice bean = new ProformaInvoice();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_INVOICE_HDR, new Object[] { InvoiceNumber });
			for (Map row : rows) {

				bean.setInvoiceNo(convertNullString(String.valueOf(row.get("Invoice_no"))));
				bean.setInvoiceDate(convertNullString(String.valueOf(row.get("InvoiceDate"))));
				bean.setCustomerName(convertNullString(String.valueOf(row.get("customerName"))));
				bean.setPayerName(convertNullString(String.valueOf(row.get("payerName"))));
				bean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
				bean.setExchangeRate(Double.parseDouble((String.valueOf(row.get("Exchange_rate")))));
				bean.setTotalamount(Double.parseDouble((String.valueOf(row.get("Total")))));
				bean.setTotalLocalamount(Double.parseDouble((String.valueOf(row.get("AmtTotal")))));
				List<ProformaInvoice> dtlData = new ArrayList<>();
				String INVOICE_CONTAINER = "select INVOICE_NO,to_char(INVOICE_DT,'YYYYMMDD') InvoiceDate, GET_PAYER_ACCOUNT_CODE(AGENT) AGENT , GET_CUSTOMER_ACCOUNT_CODE(CUSTOMER) CUSTOMER,GET_CUSTOMER_ACCOUNT_NAME(CUSTOMER) as CUSTOMER_short_name, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
						+ " ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,POL pol_iso,POD pod_iso,to_char(SAILING_DT,'yyyy.mm.dd'),"
						+ " container_type,SLOT from INV_CONTNER_EDI_dtl " + "  where invoice_no =?";
				List<Map<String, Object>> dtrows = jdbcTemplate.queryForList(INVOICE_CONTAINER, new Object[] { InvoiceNumber });
				for (Map dtrow : dtrows) {

					ProformaInvoice dtbean = new ProformaInvoice();
					bean.setPolIso(convertNullString(String.valueOf(dtrow.get("pol_iso"))));
					bean.setPodIso(convertNullString(String.valueOf(dtrow.get("pod_iso"))));
					dtbean.setQty(Double.parseDouble((String.valueOf(dtrow.get("QTY")))));
					dtbean.setRate(Double.parseDouble((String.valueOf(dtrow.get("UNIT_PRICE")))));
					List<ProformaInvoice> contData = new ArrayList<>();
					String CONTAINER_DETAILS = "select VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE), TYPE,"
							+ " CON_TYPE,WEIGHT from SLOT_CONT_EDI_DTLS "
							+ " where VOYAGE_NO=? and mlo_code=? and pol=?  and pod=? and con_type=? and SLOT=?";
					List<Map<String, Object>> controws = jdbcTemplate.queryForList(
							CONTAINER_DETAILS,
							new Object[] { dtrow.get("VOYAGE"), dtrow.get("CUSTOMER"), dtrow.get("pol"), dtrow.get("pod"),
									dtrow.get("container_type"), dtrow.get("SLOT") });
					
					System.out.println(dtrow.get("VOYAGE")+"--"+ dtrow.get("CUSTOMER")+"--"+  dtrow.get("pol")+"--"+  dtrow.get("pod")+"--"+ 
									dtrow.get("container_type")+"--"+ dtrow.get("SLOT"));
					for (Map controw : controws) {
						ProformaInvoice contbean = new ProformaInvoice();
						contbean.setContainerId(convertNullString(String.valueOf(controw.get("CONTAINER_NO"))));
						contbean.setWeight(convertNullString(String.valueOf(controw.get("WEIGHT"))));
						contbean.setPolIso(convertNullString(String.valueOf(controw.get("POL_ISO"))));
						contbean.setPodIso(convertNullString(String.valueOf(controw.get("POD_ISO"))));
						contbean.setSlotsize(convertNullString(String.valueOf(controw.get("SLOT_SIZE"))));

						contbean.setSlotsize(convertNullString(String.valueOf(controw.get("SLOT_SIZE"))));
						contbean.setIsocode("");
						String iso_code = "select iso_size_type from ft_ctr_dtl where container_no=? and voyage_id=? and pol_code=? and pod_code=?  and mlo=?";

						List<Map<String, Object>> ftcrdtrows = jdbcTemplate.queryForList(
								iso_code,
								new Object[] { dtrow.get("CONTAINER_NO"), dtrow.get("VOYAGE"), dtrow.get("POL_ISO"), dtrow.get("POD_ISO"),
										dtrow.get("CUSTOMER_short_name") });
						for (Map ftcrdtrow : ftcrdtrows) {
							contbean.setIsocode(convertNullString(String.valueOf(ftcrdtrow.get("iso_size_type"))));
						}
						contData.add(contbean);

					}
					System.out.println(contData.size());
					dtbean.setContainerDetails(contData);

					dtlData.add(dtbean);
				}
				bean.setInvDetailData(dtlData);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;

	}

	@Override
	public ProformaInvoice printInvoice(String invoiceNo, String compLoc, String selectedDropDown) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		String refno="";
		int refcount =0;
		try {

			ProformaInvoice listInvoice = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GetInvoiceAddresList, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			totalUSD = listInvoice.getTotal();
			totalAED = listInvoice.getAmttotal();
			refno = listInvoice.getReferenceNo();
			
			listInvoice.setAedwords(currencyInWords(totalAED, listInvoice.getCurrency()));
			listInvoice.setUsdwords(currencyInWords(totalUSD, "USD"));
			listInvoice.setReferenceNo(listInvoice.getReferenceNo());
			currFractionAED = currencyFraction(listInvoice.getCurrency());
			strTotalAED = convertDecimal(currFractionAED, totalAED);
			strTotalUSD = convertDecimal(currFractionUSD, totalUSD);
		
			agent = listInvoice.getAgent();
			listInvoice.setPayerId(agent);
			listInvoice.setAgentShortName(agentShortName(agent));
			listInvoice.setAgent(agentFullname(agent));
			List<ProformaInvoice> lInvoiceBean = new ArrayList();
			lInvoiceBean = printInvoiceList(invoiceNo,selectedDropDown);
			
			List<Map<String, Object>> rowInDt = jdbcTemplate.queryForList(" select count(*) as cont from proforma_invoice_hdr where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-07-2017','dd-mm-YYYY') and invoice_no = ? ", new Object[] { invoiceNo });
			listInvoice.setCheckGSTDate("");
			for (Map<String, Object> contDt : rowInDt) {
				if(Integer.parseInt(String.valueOf(contDt.get("cont"))) > 0){
					listInvoice.setCheckGSTDate("Y");
				}
			}
			
			//To check VAT date range...
			
			List<Map<String, Object>> vatInDt = jdbcTemplate.queryForList(" select count(*) as cont from proforma_invoice_hdr where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? ", new Object[] { invoiceNo });
			listInvoice.setCheckVATDate("");
			for (Map<String, Object> vatDt : vatInDt) {
				if(Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0){
					listInvoice.setCheckVATDate("Y");
				}
			}
			double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
			double vatTcAmountDtl = 0.0, vatBcAmountDtl = 0.0;
			double dTcAmountDtlWords = 0.0, dBcAmountDtlWords = 0.0;
			
			double dTcServiceTax = 0.0, dBcServiceTax = 0.0;
			double dTcSbcTax = 0.0, dBcSbcTax = 0.0;
			double dTcKkcTax = 0.0, dBcKkcTax = 0.0;
			double dTcGstTax = 0.0, dBcGstTax  = 0.0;
		
			
			List<Map<String, Object>> rowTotAmt = jdbcTemplate.queryForList("select total, amttotal from proforma_invoice_hdr where invoice_no = ? ", new Object[] { invoiceNo });
			
			for(ProformaInvoice invBean : lInvoiceBean){
				dTcAmountDtl = Math.round((dTcAmountDtl + invBean.getAmountaed())*100.0)/100.0;
//				dBcAmountDtl = Math.round(dBcAmountDtl + invBean.getAmountusd());
				dBcAmountDtl = Math.round((dBcAmountDtl + invBean.getAmountusd())*100.0)/100.0;
				
				vatTcAmountDtl = vatTcAmountDtl + invBean.getVatAed();
				vatBcAmountDtl = vatBcAmountDtl + invBean.getVatUsd();
			}
			
			for (Map row1 : rowTotAmt) {
				dTcAmountDtlWords = Double.parseDouble((String.valueOf(row1.get("amttotal"))));
				dBcAmountDtlWords = Double.parseDouble((String.valueOf(row1.get("total"))));
				
				
				listInvoice.setPayTotalAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(row1.get("amttotal")))),2)));
				listInvoice.setPayTotalAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(row1.get("total")))),2)));
				
			}
			
			
			printInvoice1(invoiceNo, listInvoice);
			getCompanyName(invoiceNo, listInvoice);
			
			String gstCheck ="N" , vatCheck ="N";
			List<Map<String, Object>> controws = jdbcTemplate.queryForList(
					ProformaInvoiceQueryUtil.getTax,
					new Object[] {invoiceNo});

			for (Map controw : controws) {
				System.out.println(controw.get("particulars"));
				if (controw.get("particulars").toString().equals("10090011") || controw.get("particulars").toString().equals("10090020")) {
					gstCheck = "Y";
					listInvoice.setGstTax("Y");
					listInvoice.setGstTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setGstTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
					
				} else if (controw.get("particulars").toString().equals("20020011")) {
					listInvoice.setsTax("Y");
					listInvoice.setsTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setsTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
					
				} else if (controw.get("particulars").toString().equals("20020021")) {
					listInvoice.setSbcTax("Y");
					listInvoice.setSbcTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setSbcTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
										
				} else if (controw.get("particulars").toString().equals("20020022")) {
					listInvoice.setKkcTax("Y");
					listInvoice.setKkcTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setKkcTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));					
				
				} else if (controw.get("particulars").toString().equals("10090022") || controw.get("particulars").toString().equals("10090023") || 
						controw.get("particulars").toString().equals("10090024") || controw.get("particulars").toString().equals("10090025") || 
						controw.get("particulars").toString().equals("10090026") || controw.get("particulars").toString().equals("10090027") || 
						controw.get("particulars").toString().equals("10090028") || controw.get("particulars").toString().equals("20020023")  || 
						controw.get("particulars").toString().equals("20020024") || controw.get("particulars").toString().equals("20020025")  || 
						controw.get("particulars").toString().equals("20020026") ) {
					vatCheck = "Y";
					listInvoice.setVatTax("Y");
					refcount = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GET_ref_count,new Object[]{invoiceNo},Integer.class);
					if(refcount > 0 )
					{
						listInvoice.setVatTax("N");
					}
					
					listInvoice.setVatTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setVatTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
					
					if("bothAED".equalsIgnoreCase(CommonUtil.returnEmptyForNull(selectedDropDown))){
						
						listInvoice.setVatTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))) * 3.6725 ,2)));
					}
					
				} 

			}
			
			
			
			
			if("bothAED".equalsIgnoreCase(CommonUtil.returnEmptyForNull(selectedDropDown))){
				
				double aedAmount = dBcAmountDtl *3.6725;
				double aedAmountWrds = dBcAmountDtlWords *3.6725;
				listInvoice.setStrTotalAED(String.valueOf(truncateDecimal(aedAmount,2)));
				listInvoice.setStrTotalUSD(String.valueOf(truncateDecimal(dBcAmountDtl,2)));
				//listInvoice.setAedwords(CommonUtil.currencyInWords(dTcAmountDtl, listInvoice.getCurrency()));
				//listInvoice.setUsdwords(CommonUtil.currencyInWords(dBcAmountDtl, "USD"));
				
				
				double aedvatAmount = vatBcAmountDtl *3.6725;
				listInvoice.setStrVatTotalAED(String.valueOf(truncateDecimal(aedvatAmount,2)));
				listInvoice.setStrVatTotalUSD(String.valueOf(truncateDecimal(vatBcAmountDtl,2)));
				
				
				double totalAedAmount = aedAmount +  aedvatAmount;
				double totalUsdAmount = dBcAmountDtl +  vatBcAmountDtl;
				
				listInvoice.setStrTotalAEDwithVat(String.valueOf(truncateDecimal(totalAedAmount,2)));
				listInvoice.setStrTotalUSDwithVat(String.valueOf(truncateDecimal(totalUsdAmount,2)));
				
				listInvoice.setAedwords(CommonUtil.currencyInWords(totalAedAmount, "AED"));
				listInvoice.setUsdwords(CommonUtil.currencyInWords(totalUsdAmount, "USD"));
				
			}else{
				
				listInvoice.setStrTotalAED(String.valueOf(truncateDecimal(dTcAmountDtl,2)));
				listInvoice.setStrTotalUSD(String.valueOf(truncateDecimal(dBcAmountDtl,2)));
				//listInvoice.setAedwords(CommonUtil.currencyInWords(dTcAmountDtl, listInvoice.getCurrency()));
				//listInvoice.setUsdwords(CommonUtil.currencyInWords(dBcAmountDtl, "USD"));
				/*listInvoice.setAedwords(CommonUtil.currencyInWords(dTcAmountDtlWords, listInvoice.getCurrency()));
				listInvoice.setUsdwords(CommonUtil.currencyInWords(dBcAmountDtlWords, "USD"));*/
				
				listInvoice.setStrVatTotalAED(String.valueOf(truncateDecimal(vatTcAmountDtl,2)));
				listInvoice.setStrVatTotalUSD(String.valueOf(truncateDecimal(vatBcAmountDtl,2)));
				
				double totalAedAmount = dTcAmountDtl +  vatTcAmountDtl;
				double totalUsdAmount = dBcAmountDtl +  vatBcAmountDtl;
				
				listInvoice.setStrTotalAEDwithVat(String.valueOf(truncateDecimal(totalAedAmount,2)));
				listInvoice.setStrTotalUSDwithVat(String.valueOf(truncateDecimal(totalUsdAmount,2)));
				
				listInvoice.setAedwords(CommonUtil.currencyInWords(totalAedAmount, listInvoice.getCurrency()));
				listInvoice.setUsdwords(CommonUtil.currencyInWords(totalUsdAmount, "USD"));
				
			}
			
			String payerCountryId = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.getPayerCountry,new Object[]{invoiceNo},String.class);
			
			String quotationShipment = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.getQuotationPayer,new Object[]{invoiceNo},String.class);

			listInvoice.setPayerCountryId(payerCountryId);
			listInvoice.setSector(gstCheck);
			listInvoice.setShipment(quotationShipment);
			return listInvoice;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public ProformaInvoice printInvoice2(String invoiceNo, String compLoc) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		try {

			ProformaInvoice listInvoice = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GetInvoiceAddresList, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			totalUSD = listInvoice.getTotal();
			totalAED = listInvoice.getAmttotal();
			listInvoice.setAedwords(currencyInWords(totalAED, listInvoice.getCurrency()));
			listInvoice.setUsdwords(currencyInWords(totalUSD, "USD"));

			currFractionAED = currencyFraction(listInvoice.getCurrency());
			strTotalAED = convertDecimal(currFractionAED, totalAED);
			strTotalUSD = convertDecimal(currFractionUSD, totalUSD);
		
			agent = listInvoice.getAgent();
			listInvoice.setPayerId(agent);
			listInvoice.setAgentShortName(agentShortName(agent));
			listInvoice.setAgent(agentFullname(agent));
			List<ProformaInvoice> lInvoiceBean = new ArrayList();
			lInvoiceBean = printInvoiceList(invoiceNo,"");
			double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
			for(ProformaInvoice invBean : lInvoiceBean){
				dTcAmountDtl = dTcAmountDtl + invBean.getAmountaed();
				dBcAmountDtl = dBcAmountDtl + invBean.getAmountusd();
			}
			printInvoice1(invoiceNo, listInvoice);
			getCompanyName2(invoiceNo, listInvoice);
			
			listInvoice.setStrTotalAED(String.valueOf(truncateDecimal(dTcAmountDtl,2)));
			listInvoice.setStrTotalUSD(String.valueOf(truncateDecimal(dBcAmountDtl,2)));
			listInvoice.setAedwords(CommonUtil.currencyInWords(dTcAmountDtl, listInvoice.getCurrency()));
			listInvoice.setUsdwords(CommonUtil.currencyInWords(dBcAmountDtl, "USD"));
			
			String payerCountryId = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.getPayerCountry,new Object[]{invoiceNo},String.class);
			
			listInvoice.setPayerCountryId(payerCountryId);
			
			return listInvoice;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	
	
	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}
	private void getCompanyName(String invoiceNo, ProformaInvoice listInvoice) {
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice1 = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.getCompanyAddres, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			listInvoice.setFooterphno(listInvoice1.getFooterphno());
			listInvoice.setFooteraddr(listInvoice1.getFooteraddr());
			listInvoice.setFootermail(listInvoice1.getFootermail());
			listInvoice.setFooterfaxno(listInvoice1.getFooterfaxno());
			listInvoice.setLocationName(listInvoice1.getLocationName());
			listInvoice.setComapnyName(listInvoice1.getComapnyName());
			listInvoice.setLocationId(listInvoice1.getLocationId());
			listInvoice.setInvoiceId(listInvoice1.getInvoiceId());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	private void getCompanyName2(String invoiceNo, ProformaInvoice listInvoice) {
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice1 = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.getCompanyAddres2, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			listInvoice.setFooterphno(listInvoice1.getFooterphno());
			listInvoice.setFooteraddr(listInvoice1.getFooteraddr());
			listInvoice.setFootermail(listInvoice1.getFootermail());
			listInvoice.setFaxno(listInvoice1.getFooterfaxno());
			listInvoice.setLocationName(listInvoice1.getLocationName());
			listInvoice.setComapnyName(listInvoice1.getComapnyName());
			listInvoice.setLocationId(listInvoice1.getLocationId());
			listInvoice.setInvoiceId(listInvoice1.getInvoiceId());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String agentFullname(String agent) {
		String payerName = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sql = "select company_name from vbusiness_associate where company_code ='" + agent + "'";
			payerName = jdbcTemplate.queryForObject(sql, String.class);
		} catch (Exception sqle) {
			// throw sqle;

		}
		return payerName;
	}

	private String agentShortName(String agent) {
		String payerName = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sql = "select payer_short_name from payer_master where payer_code ='" + agent + "'";
			payerName = jdbcTemplate.queryForObject(sql, String.class);
		} catch (Exception sqle) {
			// throw sqle;

		}
		return payerName;
	}

	private void printInvoice1(String invoiceNo, ProformaInvoice listInvoice) {
		String blNo = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice1 = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.printInvoice, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			listInvoice.setBlno(listInvoice1.getBlno());
			listInvoice.setOtherblno(listInvoice1.getOtherblno());
			listInvoice.setVoyage(listInvoice1.getVoyage());
			listInvoice.setVessel(listInvoice1.getVessel());
			listInvoice.setSectorCode(listInvoice1.getSectorCode());
			listInvoice.setWoNo(listInvoice1.getWoNo());
			listInvoice.setPodChk(listInvoice1.getPodChk());
			listInvoice.setPol(listInvoice1.getPol());
			listInvoice.setPod(listInvoice1.getPod());
			listInvoice.setFpod(listInvoice1.getFpod());
			blNo = listInvoice.getBlno();
			listInvoice.setSailingdate(sailingdate(blNo));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private int currencyFraction(String currency) throws SQLException {
		int currFractionAED = 0;
		try {
			JdbcTemplate objtemplate = new JdbcTemplate(dataSource);
			String sql = "select currency_fraction from currency_master where currency_code ='" + currency + "'";

			currFractionAED = objtemplate.queryForObject(sql, Integer.class);

		} catch (Exception sqle) {
			// throw sqle;

		}
		return currFractionAED;

	}

	private String sailingdate(String blNo) {
		String sailingDate = "";
		try {
			JdbcTemplate objtemplate = new JdbcTemplate(dataSource);
			String sql1 = "select to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port "
					+ " where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ),'DD-MM-YYYY') as SAILING_DT "
					+ " from booking_request_detail d, booking_request_header h where h.book_req_id = d.book_req_id and book_dtl_id = '"+ blNo + "'";
			sailingDate = objtemplate.queryForObject(sql1, String.class);

		} catch (Exception sqle) {
			// throw sqle;

		}
		return sailingDate;
	}

	@Override
	public List<ProformaInvoice> printInvoiceList(String invoiceNo, String selectedDropDown) throws CustomException {
		String prevAccountHead = "";String allInRate="";String sql="";double amountAED=0,amountUSD=0;
		int blCount=0;String bboPol="";String hapPol="";String mlo="",special="",invDate="";
		try {
			try{
			allInRate=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_ALL_IN_RATE,new Object[]{invoiceNo},String.class);
			blCount=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.INVOICE_BL_COUNT,new Object[]{invoiceNo},Integer.class);
			mlo=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_MLO_OF_INVOICE,new Object[]{invoiceNo},String.class);
			special=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GET_SPECIAL_OF_LOADING,new Object[]{invoiceNo},String.class);
			
			}catch(EmptyResultDataAccessException e){}
			if(allInRate!= null && allInRate.equals("Y")){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListForAllRate;
			}else if (blCount >0){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintList;
				try{
					
				bboPol=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_BBO_POL,new Object[]{invoiceNo},String.class);
				hapPol=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_HAP_POL,new Object[]{invoiceNo},String.class);
				
				if(bboPol == null)
				bboPol = ""; 	
				
				if(hapPol == null)
				hapPol = "";				
					
				
				}catch(EmptyResultDataAccessException em){}
			}else{
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintList;
			}
			
			String newText = invoiceNo.substring(0, 3);
			if(newText.equals("SIN") && (allInRate== null || !allInRate.equals("Y")) && (!mlo.equalsIgnoreCase("HMM"))   ){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListLumpSum;	
			}
			if(  special!=null && (special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListLumpSum_BRKBLK;	
			}
			
			List<Map<String, Object>> rows =null;
			if(allInRate!= null && allInRate.equals("Y")){
				
//				  if(special!=null && (special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))){
					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo });
//				  }else{
//					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo,invoiceNo,invoiceNo });
//				  }
			}else{
				if(special!=null && (special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))){
					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo });
				  }else{
					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo });	  
				  }
			}
			List<ProformaInvoice> lInvoiceBean = new ArrayList();
			int count = 1,countThc =1;
			for (Map row : rows) {
				ProformaInvoice bean = new ProformaInvoice();
				bean.setVoyageIdwithhdr((String) row.get("voyageIdwithhdr"));

				if (count == 1) {
					if(blCount >0 && (!bboPol.isEmpty() || !hapPol.isEmpty())){
						if(!bboPol.isEmpty()){
						bean.setPol(bboPol);
						}else{
						bean.setPol(hapPol);	
						}
					}else{
					bean.setPol((String) row.get("pol"));
					}
					bean.setPod((String) row.get("pod"));
				}
					if(allInRate != null && allInRate.equalsIgnoreCase("Y")){
						if (count == 1){ 
							//bean.setAccountHead("OCEAN FREIGHT");
							bean.setAccountHead((String)row.get("accountHead"));
						}
						else{
							if("THC".equalsIgnoreCase(CommonUtil.returnEmptyForNull(String.valueOf(row.get("service_type")).trim()))){
								if(countThc == 1){
									bean.setAccountHead("THC");
									countThc++;
								}
							}else{
								bean.setAccountHead((String)row.get("accountHead"));
							}
								
						}
							
					}else if (prevAccountHead.equals(row.get("accountHead"))) {
						bean.setAccountHead(null);
						bean.setSurid(null);
					} else {
						bean.setAccountHead((String) row.get("accountHead"));
						bean.setSurid((String) row.get("surid"));
					}
	
					prevAccountHead = (String) row.get("accountHead");
	
					
					if("bothAED".equalsIgnoreCase(CommonUtil.returnEmptyForNull(selectedDropDown))){
						
						bean.setAmountaed(Double.parseDouble((String.valueOf(row.get("amountusd")))) * 3.6725);
						bean.setAmountusd(Double.parseDouble((String.valueOf(row.get("amountusd")))));
						
						bean.setVatCode(convertNullString((String.valueOf(row.get("vatcode")))));
						if(String.valueOf(row.get("vatusd")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vatusd")))){
							bean.setVatUsd(Double.parseDouble((String.valueOf(row.get("vatusd")))));
							bean.setVatAed(Double.parseDouble((String.valueOf(row.get("vatusd")))) * 3.6725);
						}
						
					}else{
						
						bean.setAmountaed(Double.parseDouble((String.valueOf(row.get("amountaed")))));
						bean.setAmountusd(Double.parseDouble((String.valueOf(row.get("amountusd")))));
						
						bean.setVatCode(convertNullString((String.valueOf(row.get("vatcode")))));
						if(String.valueOf(row.get("vataed")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vataed"))))
							bean.setVatAed(Double.parseDouble((String.valueOf(row.get("vataed")))));
						if(String.valueOf(row.get("vatusd")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vatusd"))))
							bean.setVatUsd(Double.parseDouble((String.valueOf(row.get("vatusd")))));
						
					}
					
					
			
					// Per-line VAT rate for print (derived from the stored line VAT vs base)
					// so the "VAT (%)" column shows the real percent instead of the raw vat code.
					long vatPct = (bean.getAmountusd() != 0)
							? Math.round((bean.getVatUsd() / bean.getAmountusd()) * 100.0)
							: 0L;
					bean.setVatPercent(String.valueOf(vatPct));


				lInvoiceBean.add(bean);
				count++;
			}
			
			

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	public String currencyInWords(double amount, String curr) {

		String return_str = "";
		// If the amount is zero then return string as 'zero'
		if (amount == 0) {
			return_str = "Zero";
		}
		double dupAmount = amount;
		long intAmount = (long) amount;
		String amt=amount+"";
		String filsmyr ="";
		int fils = 0;
		String str_amount = inWords(intAmount);
		String str_fils = inWords(fils);
		
		if(curr.equals("MYR")){
			String[] amtarr = amt.split("\\.");
			fils = amtarr.length>0 ? Integer.parseInt(amtarr[1]):0;
			 filsmyr = inWords(fils);

		}
		
		if (intAmount == 0) {

			if (fils == 0) {
				return_str = "Zero";
			} else {
				return_str = str_fils + "";
			}

		} else {
			if (fils == 0) {
				if(curr.equals("MYR")){return_str = "(" + curr + str_amount + " Only)";}
				else{return_str = "(" + curr + str_amount + " Only)";}
					
				
			} else {
				if(curr.equals("MYR")){return_str = "(" + curr + str_amount + " and Cents" + filsmyr + " Only)";}
				else{return_str = "(" + curr + str_amount + " and " + fils + " Only)";}
				
			}
		}

		
		return return_str;

	}

	public String inWords(long val) {

		double ibillion = val / 1000000000;

		long billion = (long) (ibillion);

		val = val - billion * 1000000000;

		float imillion = val / 1000000;

		int million = (int) (imillion);

		val = val - million * 1000000;

		float ithousand = val / 1000;

		int thousand = (int) ithousand;

		float ihundred = (val - (thousand * 1000));

		int hundred = Math.abs((int) (ihundred));

		String return_str = convert1(hundred);

		// Check whether currency value is greater than thousand
		if (thousand != 0) {
			String str_thousand = convert1(thousand);

			if (return_str == "")
				return_str = str_thousand + " Thousand";
			else
				return_str = str_thousand + " Thousand  " + return_str;

		}

		// Check whether currency value is greater than million
		if (million != 0) {

			String str_million = convert1(million);
			if (return_str == "")
				return_str = str_million + " million";
			else
				return_str = str_million + " Million  " + return_str;

		}

		// Check whether currency value is greater than billion
		if (billion != 0) {

			String str_billion = convert1(billion);

			if (return_str == "")
				return_str = str_billion + " Billion";
			else
				return_str = str_billion + " Billion  " + return_str;

		}
		return return_str;

	}

	/**
	 * Method to convert amount in words
	 * 
	 * @param value
	 * @return amount in words
	 */
	public String convert1(long value) {
		float ihundred;
		int ten;
		long val;
		val = value;
		String convert = null;

		// Check if the amount is greater than hundred
		// if true append a string equalent to currency
		if (val > 99) {
			ihundred = val / 100;
			int hundred = (int) ihundred;
			val = (val - (hundred * 100));
			String str_hundred = "";

			if (hundred >= 1)
				str_hundred = convert1(hundred);

			if (val == 0)
				convert = str_hundred + " Hundred ";

			else
				convert = str_hundred + " Hundred " + convert1(val);

		} else {

			if (val > 19) {
				float iten = (val / 10);
				ten = (int) iten;
				val = (val - (ten * 10));

				// Append string equalent to currency
				switch (ten) {
				case 2:
					convert = " Twenty " + convert1(val);
					break;
				case 3:
					convert = " Thirty " + convert1(val);
					break;
				case 4:
					convert = " Fourty " + convert1(val);
					break;
				case 5:
					convert = " Fifty " + convert1(val);
					break;
				case 6:
					convert = " Sixty " + convert1(val);
					break;
				case 7:
					convert = " Seventy " + convert1(val);
					break;
				case 8:
					convert = " Eighty " + convert1(val);
					break;
				case 9:
					convert = " Ninety " + convert1(val);
					break;

				}

			} else {

				// Append string equalent to currency
				switch ((int) val) {
				case 1:
					convert = " One ";
					break;
				case 2:
					convert = " Two ";
					break;
				case 3:
					convert = " Three ";
					break;
				case 4:
					convert = " Four ";
					break;
				case 5:
					convert = " Five ";
					break;
				case 6:
					convert = " Six ";
					break;
				case 7:
					convert = " Seven ";
					break;
				case 8:
					convert = " Eight ";
					break;
				case 9:
					convert = " Nine ";
					break;
				case 10:
					convert = " Ten ";
					break;
				case 11:
					convert = " Eleven ";
					break;
				case 12:
					convert = " Twelve ";
					break;
				case 13:
					convert = " Thirteen ";
					break;
				case 14:
					convert = " Fourteen ";
					break;
				case 15:
					convert = " Fifteen ";
					break;
				case 16:
					convert = " Sixteen ";
					break;
				case 17:
					convert = " Seventeen ";
					break;
				case 18:
					convert = " Eighteen ";
					break;
				case 19:
					convert = " Nineteen ";
					break;
				default:
					convert = "";

				}

			}

		}
		return convert;

	}

	public String convertDecimal(int fraction, double myDouble) {

		StringBuffer decimalPart = new StringBuffer("");
		for (int i = 1; i <= fraction; i++) {
			decimalPart.append("0");

		}
		DecimalFormat format = new DecimalFormat("###0." + decimalPart);
		FieldPosition f = new FieldPosition(0);
		StringBuffer s = new StringBuffer();
		format.format(myDouble, s, f);
		String decimalValue = new String(s);
		return decimalValue;

	}
	
	@Override
	public ProformaBillOfLadingBean viewBL(ProformaInvoice invoice, String billtype) throws CustomException {
		String Billno = invoice.getBlno();
		ProformaBillOfLadingBean objbean = new ProformaBillOfLadingBean();
		String viewquery = null;
		String days=null;
		
		try {
			viewquery = ProformaInvoiceQueryUtil.viewBL + " and l.loading_id = b.loading_no " + "and bl_no = '" + Billno + "'";

			objbean = jdbcTemplate.queryForObject(viewquery, new BeanPropertyRowMapper<>(ProformaBillOfLadingBean.class));
			try{
			days=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_CREDIT_DAYS,new Object[]{invoice.getInvoiceno()},String.class);
			}catch(EmptyResultDataAccessException em){}
			if (objbean.getFpod() != null) {
				objbean.setPod(objbean.getFpod());
			}
			if(days != null && !days.equalsIgnoreCase("0"))
				objbean.setCreditDays(days);
			getShipperName(Billno, objbean);
			getNotifyPartyName(objbean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public BillOfLaddingBean printBL(ProformaInvoice invoice, String billtype) throws CustomException {
		String Billno = invoice.getBlno();
		ProformaBillOfLadingBean objbean = new ProformaBillOfLadingBean();
		String viewquery = null;
		String days=null;
		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();
		BillOfLaddingBean objPortMaster = new BillOfLaddingBean();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map portMasterVal = jdbcTemplate.queryForMap(BillOfLaddingQueryUtill.sGetbillofladdinglistValuesOnEDit ,Billno);
			days=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_CREDIT_DAYS,new Object[]{invoice.getInvoiceno()},String.class);
			if(days != null && !days.equalsIgnoreCase("0"))
				objPortMaster.setCreditDays(days);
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
			
			
			if(CommonExcelUtils.isEmpty(objPortMaster.getConsigneeMloAddr())){
				objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
				objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
				objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("mlo_area"))));
				objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("MLO_country_id"))));
				objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
				objPortMaster.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeMloAddrDtl"))));
			}
			
			objPortMaster.setisEdit(true);
			objPortMasterbean.setSetEditData(objPortMaster);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPortMaster;
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	private void getNotifyPartyName(ProformaBillOfLadingBean objbean) {
		String NotifyPartyName = "";
		try {
			JdbcTemplate objtemplate = new JdbcTemplate(dataSource);

			String sql = "select MLO_NAME from mlo_master where MLO_short_name ='" + objbean.getNotifyParty() + "'";
			NotifyPartyName = objtemplate.queryForObject(sql, String.class);
			objbean.setNotifyParty(NotifyPartyName);

			objbean.setConsignee(NotifyPartyName);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void getShipperName(String billno, ProformaBillOfLadingBean ShippernameObj) {
		String shipperCode = "";
		try {
			JdbcTemplate objtemplate = new JdbcTemplate(dataSource);
			String sql = "select ba.MLO_NAME || '  ' || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || coalesce(ba.MLO_FAX_NUM,'')  as Address from bill_of_lading_hdr b,mlo_master ba where b.shipper = ba.MLO_CODE and bl_no ='"
					+ billno + "'";

			if (ShippernameObj.getNotifyParty().equals("PERMA")) {
				sql = "select ba.MLO_NAME as Address from bill_of_lading_hdr b,mlo_master ba where b.shipper = ba.MLO_CODE and bl_no ='" + billno
						+ "'";
			}
			shipperCode = objtemplate.queryForObject(sql, String.class);

			ShippernameObj.setAshipper(shipperCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<SlotMessageDtlBean> slotmessagedtlList(ProformaInvoice invoice, List<ProformaInvoice> searchList) throws CustomException {
		List<SlotMessageDtlBean> totSlotdtllist = new ArrayList<>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {
			List<Map<String, Object>> billNoRow=jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.SELECT_INV_BILL_NO,new Object[]{invoice.getInvoiceno()});
			for (Map<String, Object> row : billNoRow) {
				List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
				if (row.get("bl_no") != null) {
					blNo = row.get("bl_no").toString();
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

					voyage = invoice.getVoyage();
					String slotmsgquery = ProformaInvoiceQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage;
					if (loadingSummaryContainerBean.getPol() != null && !loadingSummaryContainerBean.getPol().isEmpty()) {
						slotmsgquery += "' and pol='" + loadingSummaryContainerBean.getPol() + "'";
					} else if (loadingSummaryContainerBean.getMlo() != null && !loadingSummaryContainerBean.getMlo().isEmpty()) {
						slotmsgquery += "' and mlo_code='" + loadingSummaryContainerBean.getMlo() + "'";
					}
					objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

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
						
						if (!loadingSummaryContainerBean.getSubSlotId().equals("-")) {
							slotmsgquery = slotmsgquery + " and (SUBSLOT = '" + loadingSummaryContainerBean.getSubSlotId() + "' or SUBSLOT is null or SUBSLOT = '')";
						}
						
						if (loadingSummaryContainerBean.getMlo() != null && !loadingSummaryContainerBean.getMlo().equals("-")) {
							slotmsgquery = slotmsgquery + " and mlo_code='" + loadingSummaryContainerBean.getMlo() + "' ";
						}

						String stack = loadingSummaryContainerBean.getStack();
						if (!stack.equals("-")) {
							if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
								stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
							}

							slotmsgquery = slotmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
						}

						slotmsgquery = slotmsgquery + " and BILL_NO is null ";

						objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
					}
				}
				totSlotdtllist.addAll(objSlotdtllist);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return totSlotdtllist;
	}

	@Override
	public ProformaInvoiceBean getCompany() {
		ProformaInvoiceBean lCompanyBean = new ProformaInvoiceBean();

		List<ProformaInvoiceBean> rows = new ArrayList<>();

		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.query(ProformaInvoiceQueryUtil.companyName, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));

			lCompanyBean.setCompany(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lCompanyBean;
	}

	@Override
	public ProformaInvoiceBean getVessel() {
		ProformaInvoiceBean lVesselBean = new ProformaInvoiceBean();

		List<ProformaInvoiceBean> rows = new ArrayList<>();

		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.query(ProformaInvoiceQueryUtil.vessellistquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));

			lVesselBean.setVesselname(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lVesselBean;
	}

	@Override
	public ProformaInvoiceBean getVoyage(String vesselid) {
		ProformaInvoiceBean lVoyageList = new ProformaInvoiceBean();
		List<ProformaInvoiceBean> rows = new ArrayList<>();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(ProformaInvoiceQueryUtil.getVoyage, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class),
					new Object[] { vesselid });

			lVoyageList.setVoyageNo(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyage", e);
		}
		return lVoyageList;
	}

	@Override
	public ProformaInvoiceBean getVoyageService(String voyageNo) {
		ProformaInvoiceBean lVoyageService = new ProformaInvoiceBean();
		List<ProformaInvoiceBean> rows = new ArrayList<>();
		List<ProformaInvoiceBean> activityrows = new ArrayList<>();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(ProformaInvoiceQueryUtil.servicequery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class),
					new Object[] { voyageNo });
			activityrows = jdbcTemplate.query(ProformaInvoiceQueryUtil.activityquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class),
					new Object[] { voyageNo });

			lVoyageService.setSectorName(rows);
			lVoyageService.setActivityName(activityrows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageService", e);
		}
		return lVoyageService;
	}

	@Override
	public ProformaInvoiceBean getPort(String voyageNo) {
		ProformaInvoiceBean lgetPort = new ProformaInvoiceBean();
		List<ProformaInvoiceBean> rows = new ArrayList<>();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(ProformaInvoiceQueryUtil.getPortLt, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class),
					new Object[] { voyageNo });

			lgetPort.setPort(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return lgetPort;
	}

	@Override
	public ProformaInvoiceBean getSlot(String voyageNo, String port) {
		ProformaInvoiceBean lSlotList = new ProformaInvoiceBean();
		String slotquery = "";
		List<ProformaInvoiceBean> rows = new ArrayList<>();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			slotquery = ProformaInvoiceQueryUtil.slotlistquery + " and voyage ='" + voyageNo + "'";
			rows = jdbcTemplate.query(slotquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));

			if (port.length() > 0) {
				slotquery = slotquery + " and pol='" + port + "'";
				rows = jdbcTemplate.query(slotquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			}
			slotquery = slotquery + " order by mlo_name";
			rows = jdbcTemplate.query(slotquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));

			lSlotList.setSlotAc(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in mloList", e);
		}
		return lSlotList;
	}

	@Override
	public ProformaInvoiceBean getMlo(String voyageNo, String port, String slot) {
		ProformaInvoiceBean lMloList = new ProformaInvoiceBean();
		String mloquery = "";
		List<ProformaInvoiceBean> rows = new ArrayList<>();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			mloquery = ProformaInvoiceQueryUtil.mlolistquery + " and voyage ='" + voyageNo + "'";
			rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			if (port.length() > 0) {
				mloquery = mloquery + " and pol='" + port + "'";
				rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			}
			if (slot.length() > 0) {
				mloquery = mloquery + " and Slot_ac='" + slot + "'";
				rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			}
			mloquery = mloquery + " and bl_no not in (select bl_no from proforma_invoice_bl_dtl ) order by mlo_name";
			rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
			lMloList.setMloName(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in mloList", e);
		}
		return lMloList;
	}

	@Override
	public ProformaInvoiceBean getBlno(String voyageNo, String port, String slot, String mlo) {
		ProformaInvoiceBean lblList = new ProformaInvoiceBean();
		String blnoquery = "";
		List<ProformaInvoiceBean> rows = new ArrayList<>();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			blnoquery = ProformaInvoiceQueryUtil.getBlno + " voyage ='" + voyageNo + "'";

			if (port.length() > 0) {
				blnoquery = blnoquery + " and pol='" + port + "'";

			}
			if (slot.length() > 0) {
				blnoquery = blnoquery + " and Slot_ac='" + slot + "'";

			}
			if (mlo.length() > 0) {
				blnoquery = blnoquery + " and MLO='" + mlo + "'";

			}
			blnoquery = blnoquery + " and bl_no not in(select bl_no from proforma_invoice_bl_dtl) order by BL_NO";
			rows = jdbcTemplate.query(blnoquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));

			lblList.setBlNo(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in mloList", e);
		}
		return lblList;
	}

	@Override
	public List changeBlgetPort(String blNo) {
		List lchgBl = new ArrayList();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.changeBlgetPort, new Object[] { blNo });

			for (Map row : rows) {
				ProformaInvoiceBean bean = new ProformaInvoiceBean();
				bean.setPol((String) row.get("pol"));
				bean.setPod((String) row.get("pod"));
				bean.setPot((String) row.get("pot"));
				lchgBl.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in mloList", e);
		}
		return lchgBl;
	}

	private String trim(String str) {
		String returnString = "";
		if (str != null)
			returnString = str.trim();
		else
			returnString = "-";
		return returnString;
	}

	@Override
	public ProformaInvoiceBean changeBlNogetPort(String blNo) {
		// List lchgBlNo = new ArrayList();
		ProformaInvoiceBean lchgBlNo = new ProformaInvoiceBean();
		String slot = "";
		String payer = "";
		String mlo = "";
		List<ProformaInvoiceBean> quotationNo = new ArrayList<>();

		try {
			ProformaInvoiceBean bean = new ProformaInvoiceBean();
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getPayerId, new Object[] { blNo });
			for (Map row : rows) {

				payer = (String) row.get("actual_payer");
				slot = (String) row.get("slot_ac");
				mlo = (String) row.get("mlo");

				bean.setActualPayer(payer);
				bean.setSlot(slot);
				bean.setMlo(mlo);
			}

			if ("BA1000".equals(trim(slot))) {
				String quotationquery = "select distinct QUOTATION_NO as id, QUOTATION_NO as text from VW_BL_QT_DTLS "
						+ "where BL_DATE  BETWEEN VALID_FROM AND " + "VALID_TILL AND bl_no='" + blNo + "' " + "and MLO_id = '" + payer + "'";
				quotationNo = jdbcTemplate.query(quotationquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
				// for (Map row : quotationNo) {
				// bean.setQuotation(quotationNo);
				// }
				// bean.setActive(true);

			} else {
				// String quotationquery1 =
				// "select distinct QUOTATION_NO from VBL_QT_DTLSNONSIMATECH
				// where BL_DATE BETWEEN VALID_FROM AND VALID_TILL AND bl_no='"
				// + blNo + "' " + "and MLO_id = '" + payer + "'";
				// System.out.println("quotquery:" + quotationquery1);
				// quotationNo = jdbcTemplate.queryForObject(quotationquery1,
				// String.class);
				quotationNo = jdbcTemplate.query(ProformaInvoiceQueryUtil.quotationquery, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class),
						new Object[] { blNo, payer });
				// for (Map row : quotquery) {
				// bean.setQuotation(quotquery);
				// bean.setActive(true);
				// }
			}

			lchgBlNo.setQuotation(quotationNo);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in changeBlNo", e);
		}
		return lchgBlNo;
	}

	@Override
	public List changeQuoNo(String quotationNo, String blNo, String slot) {
		List lchgQuoNo = new ArrayList();
		String vessel = null;
		String invoiceDt = null;
		String sailing_dt = null;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ProformaInvoiceBean bean = new ProformaInvoiceBean();
			List<Map<String, Object>> rows;
			if ("BA1000".equals(trim(slot))) {
				rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.validTill, new Object[] { quotationNo, blNo });

			} else {
				rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.validTillNonSlot, new Object[] { quotationNo, blNo });
			}
			for (Map row : rows) {
				bean.setValidTill((String) row.get("valid_till"));
				lchgQuoNo.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in validTill", e);
		}

		try {
			ProformaInvoiceBean bean = new ProformaInvoiceBean();
			List<Map<String, Object>> rows;
			rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getsailing_dt, new Object[] { blNo });
			for (Map row : rows) {
				sailing_dt = (String) row.get("SAILING_DT");
				bean.setSailingDate(sailing_dt);
				lchgQuoNo.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in sailingDate", e);
		}

		try {
			ProformaInvoiceBean bean = new ProformaInvoiceBean();
			String mloId = null;
			String payerId = null;
			String remarks = "";
			List<Map<String, Object>> getExchgCur;
			List<Map<String, Object>> rows;
			rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.onChangeQuotation, new Object[] { quotationNo });
			for (Map row : rows) {
				payerId = (String) row.get("Shipper_id");
				remarks = (String) row.get("rmks");
				mloId = (String) row.get("MLO_ID");
				// bean.setMloCode(mloId);
				// bean.setPayerCode(payerId);
				// bean.setRemarks(remarks);
				// lchgQuoNo.add(bean);
			}
			if (payerId == "" || payerId == null) {
				payerId = mloId;
			}
			bean.setMloCode(mloId);
			bean.setPayerCode(payerId);
			bean.setRemarks(remarks);
			bean.setMloNameQuo(getpayerId(mloId));
			bean.setPayerName(getpayerId(payerId));

			getExchgCur = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getExchangeCurrency, new Object[] { payerId, sailing_dt });
			for (Map row : getExchgCur) {
				bean.setCurrency((String) row.get("amount"));
				bean.setExchangeRate(Double.parseDouble(row.get("exchgRate").toString()));
				bean.setCurrencyFrom(row.get("currency_conver_from").toString());
				bean.setCurrencyTo(row.get("currency_conver_to").toString());
			}
			lchgQuoNo.add(bean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in sailingDate", e);
		}

		return lchgQuoNo;
	}

	// @SuppressWarnings("unused")
	// private Object exchgCur(String payerId, String sailing_dt) {
	// Object rateCurr = null;
	// try {
	// InvoiceBean bean = new InvoiceBean();
	// //JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	// List<Map<String, Object>> getExchgCur;
	// getExchgCur =
	// jdbcTemplate.queryForList(InvoiceQueryUtil.getExchangeCurrency, new
	// Object[] { payerId, sailing_dt });
	// for (Map row : getExchgCur) {
	// bean.setCurrency((String) row.get("amount"));
	// bean.setExchangeRate((String) row.get("exchgRate"));
	// bean.setCurrencyFrom((String) row.get("currency_conver_from"));
	// bean.setCurrencyTo((String) row.get("currency_conver_to"));
	// }
	// ((List<InvoiceBean>) rateCurr).add(bean);
	// } catch (DataAccessException e) {
	// //LOGGER.error("Error in getexchgCur", e);
	// }
	// return rateCurr;
	// }

	@SuppressWarnings("unused")
	private String getpayerId(String payerValue) {
		String payerBean = null;
		try {
			ProformaInvoiceBean bean = new ProformaInvoiceBean();
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getPayer, new Object[] { payerValue });
			for (Map row : rows) {
				payerBean = (String) row.get("company_name");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getpayerId", e);
		}
		return payerBean;
	}

	@Override
	public ProformaInvoiceResultBean getTableHeading() {
		ProformaInvoiceResultBean containerHead = new ProformaInvoiceResultBean();
		List<ProformaInvoiceResultBean> rows = new ArrayList<>();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(ProformaInvoiceQueryUtil.getContainerType, new BeanPropertyRowMapper<>(ProformaInvoiceResultBean.class));

			// for (Map row : rows) {
			containerHead.setContainerType(rows);

			// }

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ContainerHeadings", e);
		}

		return containerHead;
	}

	@Override
	public List getTableValue(String quotationNo, String blno, String pol, String pod) {
		ArrayList newList = null;
		String msg = "";
		String slotmsg = "";
		String imcoThcMsg = "";
		String slotVariancemsg = "";

		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean slotflag = false;
		ArrayList surchargeList = new ArrayList();
		List<Map<String, Object>> surchargeLstrows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.surcharge, new Object[] { pol, pod, quotationNo });
		for (Map row : surchargeLstrows) {
			surchargeList.add(row.get("surcharge_id").toString());
		}

		int di20 = 0;
		int di40 = 0;
		BigDecimal oog = new BigDecimal(0);
		int mi20 = 0;
		int mi40 = 0;
		int flexi = 0;

		boolean flag = false, fflag = false;

		boolean flagImcoThc = false;
		boolean flagPort = false;
		BigDecimal d20rate = new BigDecimal(0);
		BigDecimal slotloss = new BigDecimal(0);

		BigDecimal offrate;
		ProformaInvoiceBean bean = new ProformaInvoiceBean();

		String slotCheck = checkSlotAvail(blno);

		if (!"GREEN".equals(slotCheck)) {
			slotVariancemsg = "Invoice can not be generated with Fls Slot Variance for this Bill. ";
		}

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getDi20, new Object[] { blno });
		for (Map row : rows) {
			di20 = Integer.parseInt(row.get("DI20").toString());
			di40 = Integer.parseInt(row.get("DI40").toString());
			oog = new BigDecimal(Integer.parseInt(row.get("OOG_SLOT_LOSS").toString()));
			mi20 = Integer.parseInt(row.get("mi20").toString());
			mi40 = Integer.parseInt(row.get("mi40").toString());
			flexi = Integer.parseInt(row.get("flexi_20").toString());
		}
		if (oog.compareTo(d20rate) >= 0) {

			List<Map<String, Object>> oogrow = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.fetchD20Rate, new Object[] { pol, pod, quotationNo });
			for (Map row : oogrow) {
				d20rate = (BigDecimal) row.get("d20");
				slotloss = (BigDecimal) row.get("slotloss");
				slotflag = true;
			}

		}

		if (di20 > 0 || di40 > 0 || mi20 > 0 || mi40 > 0) {
			List<Map<String, Object>> imcorow = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getImco,
					new Object[] { quotationNo, quotationNo, pol, pod });
			for (Map row : imcorow) {
				flag = true;
			}

			if (pol.matches("DOH|UMQ|ICT|IQS") || pod.matches("DOH|UMQ|ICT|IQS")) {
				flagPort = true;
			}

			if (flagPort) {
				List<Map<String, Object>> flagportrow = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getImcoThc, new Object[] { quotationNo,
						quotationNo, pol, pod });
				for (Map row : flagportrow) {
					flagImcoThc = true;
				}

				if (!flagImcoThc) {
					imcoThcMsg = "IMCO THC Surcharge is not defined in quotation. ";
				}
			}

		}

		if (flexi == 0) {
			List<Map<String, Object>> fleximcorow = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getflexiImco, new Object[] { quotationNo, quotationNo,
					pol, pod });
			for (Map row : fleximcorow) {
				fflag = true;
			}

		}

		if (di20 > 0 && !flag) {
			msg = msg + "DI20";
		}
		if (mi20 > 0 && !flag) {
			if (msg == "")
				msg = msg + "MI20";
			else
				msg = msg + ",MI20";
		}
		if (mi40 > 0 && !flag) {
			if (msg == "")
				msg = msg + "MI40";
			else
				msg = msg + ",MI40";
		}
		if (di40 > 0 && !flag) {
			if (msg == "")
				msg = msg + "DI40";
			else
				msg = msg + ",DI40";

		}
		if (flexi > 0 && !fflag) {
			if (msg == "")
				msg = msg + "Flexi";
			else
				msg = msg + ",Flexi";
		}

		if (slotflag == true && slotloss.equals(0)) {
			slotmsg = "SlotLoss Rate is not defined in quotation. ";
		}

		if (msg.length() != 0) {
			msg = "IMCO surcharge is not defined in quotation for " + msg + ". ";
		}

		/* Code added for IMCO THC Surcharge available Status on 8.5.15 */

		if (msg.length() != 0 || !"".equals(slotmsg) || !"".equals(imcoThcMsg) || !"".equals(slotVariancemsg)) {
			msg = msg + slotmsg + imcoThcMsg + slotVariancemsg;
		}

		bean.setMsg(msg);

		ArrayList containerList = new ArrayList();

		try {
			ProformaInvoiceBean bean1 = null;
			float total = 0;

			BigDecimal quantity1 = null;
			BigDecimal quantity2 = null;
			BigDecimal quantity4 = null;
			BigDecimal quantity5 = null;
			BigDecimal quantity6 = null;

			BigDecimal valDouble = null;
			for (int i = 0; i < surchargeList.size(); i++) {
				BigDecimal quantitys;
				BigDecimal rates;
				float tot = 0;
				valDouble = new BigDecimal(0);
				newList = new ArrayList();
				bean1 = new ProformaInvoiceBean();

				bean1.setSurChrgId(surchargeList.get(i).toString());
				List<Map<String, Object>> surChargeName = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.surchargeName,
						new Object[] { surchargeList.get(i).toString() });
				Map<String, Object> containerQnty = jdbcTemplate.queryForMap(ProformaInvoiceQueryUtil.containerQtyChange, new Object[] { blno });

				Map<String, Object> lRate = jdbcTemplate.queryForMap(ProformaInvoiceQueryUtil.containerRateChange, new Object[] { quotationNo, pol, pod,
						surchargeList.get(i).toString() });

				List<Map<String, Object>> imcoContainerQnty = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.containerQtyChangeImco,
						new Object[] { blno });
				for (Map imcoQty : imcoContainerQnty) {
					quantity1 = new BigDecimal(Integer.parseInt(imcoQty.get("di20").toString()));
					quantity2 =  new BigDecimal(Integer.parseInt(imcoQty.get("di40").toString()));
					quantity4 = new BigDecimal(Integer.parseInt(imcoQty.get("mi20").toString()));
					quantity5 =  new BigDecimal(Integer.parseInt(imcoQty.get("mi40").toString()));
					quantity6 =  new BigDecimal(Integer.parseInt(imcoQty.get("flexi").toString()));

				}

				for (Map row : surChargeName) {
					bean1.setSurChrgNam((String) row.get("sur_name"));
				}
				Set mapQnty = containerQnty.entrySet();
				Set map = lRate.entrySet();

				Iterator mapIterator = mapQnty.iterator();
				Iterator mapItr = map.iterator();
				while (mapIterator.hasNext() && mapItr.hasNext()) {
					Map.Entry mapQty = (Map.Entry) mapIterator.next();
					Map.Entry mapRate = (Map.Entry) mapItr.next();
					String quantitysKey = (String) mapQty.getKey();
					quantitys = new BigDecimal(mapQty.getValue().toString());
					// String rateKey = (String) mapRate.getKey();
					rates = new BigDecimal(mapRate.getValue().toString());

					if (surchargeList.get(i).toString().equals("SC0002") && quantitysKey.equals("D20")) {
						quantitys = quantity1;
					}
					if (surchargeList.get(i).toString().equals("SC0002") && quantitysKey.equals("M20")) {
						quantitys = quantity4;
					}
					if (surchargeList.get(i).toString().equals("SC0002") && quantitysKey.equals("M40")) {
						quantitys = quantity5;
					}

					if (surchargeList.get(i).toString().equals("SC0090") && quantitysKey.equals("D20")) {
						if (flagPort) {
							quantitys = quantity1;
						} else {

							quantitys = valDouble;
						}
					}
					if (surchargeList.get(i).toString().equals("SC0090") && quantitysKey.equals("M20")) {

						if (flagPort) {
							quantitys = quantity4;
						} else {

							quantitys = valDouble;
						}

					}
					if (surchargeList.get(i).toString().equals("SC0090") && quantitysKey.equals("M40")) {
						if (flagPort) {
							quantitys = quantity5;
						} else {
							quantitys = valDouble;
						}

					}

					if (surchargeList.get(i).toString().equals("SC0083") && quantitysKey.equals("D20")) {
						quantitys = quantity6;
					}

					if (surchargeList.get(i).toString().equals("SC0002") && quantitysKey.equals("D40")) {
						quantitys = quantity2;

					}

					if (surchargeList.get(i).toString().equals("SC0002") && !quantitysKey.equals("D20") && !quantitysKey.equals("D40")
							&& !quantitysKey.equals("M20") && !quantitysKey.equals("M40")) {
						quantitys = valDouble;
						rates = valDouble;
					}

					if (surchargeList.get(i).toString().equals("SC0090") && quantitysKey.equals("D40")) {
						if (flagPort) {
							quantitys = quantity2;
						} else {
							quantitys = valDouble;
						}

					}

					if (surchargeList.get(i).toString().equals("SC0090") && !quantitysKey.equals("D20") && !quantitysKey.equals("D40")
							&& !quantitysKey.equals("M20") && !quantitysKey.equals("M40")) {
						quantitys = valDouble;
						rates = valDouble;
					}

					if (surchargeList.get(i).toString().equals("SC0083") && !quantitysKey.equals("D20")) {
						quantitys = valDouble;
						rates = valDouble;
					}

					if ((surchargeList.get(i).toString().equals("SC0001")) && (quantitysKey.equals("D20"))) {
						offrate = rates;
					}

					if ((surchargeList.get(i).toString().equals("SC0003")) && (quantitysKey.equals("OOG20"))) {
						if (slotloss.equals(0))
							slotloss = new BigDecimal(100);

						if (oog.compareTo(d20rate) >= 0) {

							quantitys = oog;
							rates = d20rate;
							BigDecimal bg3 = d20rate.multiply(slotloss);
							BigDecimal temp = new BigDecimal(100);
							rates = (bg3.divide(temp));
						} else {
							quantitys = valDouble;
							rates = valDouble;
						}
					}

					if ((surchargeList.get(i).toString().equals("SC0003")) && !(quantitysKey.equals("OOG20"))) {
						quantitys = valDouble;
						rates = valDouble;
					}
					newList.add(quantitys);
					newList.add(rates);

					BigDecimal bg3 = quantitys.multiply(rates);

					total = bg3.floatValue();
					tot = tot + total;

				}

				bean1.setRateList(newList);
				bean1.setTotal(tot);

				if (tot > 0) {
					bean1.setActive(true);
					bean1.setSelect("true");

				} else {
					bean1.setActive(false);
					bean1.setSelect("false");
				}

				containerList.add(bean1);
			} // Loop j END

			// Loop i END

		} catch (DataAccessException e) {
			//LOGGER.error("Error in surChargeID", e);
		}

		return containerList;
	}

	private String checkSlotAvail(String blno) {
		String flag = "";
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ProformaInvoiceBean bean = new ProformaInvoiceBean();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.checkSlotAvail, new Object[] { blno });
			for (Map row : rows) {
				flag = (String) row.get("FLAG");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in checkSlotAvailable", e);
		}
		return flag;
	}

	// @SuppressWarnings("rawtypes")
	// private List containerList() {
	// // List searchConList = new ArrayList();
	// List idList = new ArrayList();
	// List nameList = new ArrayList();
	// List<Map<String, Object>> searchList = new ArrayList();
	//
	// try {
	// //JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	// searchList =
	// jdbcTemplate.queryForList(InvoiceQueryUtil.getContainerDetails);
	// for (Map row : searchList) {
	// idList.add(row.get("container_type_id").toString());
	// nameList.add(row.get("container_type").toString());
	// }
	// System.out.println("****************");
	// System.out.println("idList:" + idList);
	// System.out.println("nameList:" + nameList);
	// System.out.println("****************");
	// searchList.add((Map<String, Object>) idList);
	// searchList.add((Map<String, Object>) nameList);
	// } catch (DataAccessException e) {
	// //LOGGER.error("Error in searchList", e);
	// }
	// return searchList;
	// }

	// @SuppressWarnings("rawtypes")
	// private ArrayList surchargeList(String quotationNo, String pol, String
	// pod) {
	// ArrayList surChrgLt = new ArrayList();
	// //JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	// try {
	// InvoiceBean bean = new InvoiceBean();
	// List<Map<String, Object>> rows;
	//
	// rows = jdbcTemplate.queryForList(InvoiceQueryUtil.surcharge, new Object[]
	// { pol, pod, quotationNo });
	//
	// for (Map row : rows) {
	// bean.setSurchargeId((String) row.get("surcharge_id"));
	// }
	// surChrgLt.add(bean);
	// } catch (DataAccessException e) {
	// //LOGGER.error("Error in surCharge_Id_List", e);
	// }
	// return surChrgLt;
	// }

	@Override
	public void saveInvoice(ProformaInvoiceBean objInvoiceBean, double grandTotal, String userId) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String status = null;
		String mloId = null;
		String mloId1 = null;
		String payerId = null;
		List savInvcList = new ArrayList();
		try {
			// String invoice = invoiceNo(objInvoiceBean.getCompanyName(),
			// objInvoiceBean.getYear());
			// objInvoiceBean.setInvoiceNo(invoice);
			// System.out.println("UserId" + userId);
			// System.out.println("Quotation" +
			// objInvoiceBean.getQuotationNo());
			// System.out.println("InvoiceNo" + objInvoiceBean.getInvoiceNo());
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.onChangeQuotation,
					new Object[] { objInvoiceBean.getQuotationNo() });
			// mloId = objInvoiceBean.getCustomerMlo();
			for (Map row : rows) {
				payerId = (String) row.get("Shipper_id");
				mloId = (String) row.get("MLO_ID");
			}
			if (payerId == "" || payerId == null) {
				payerId = mloId;
			}
			// System.out.println("payerId ------------->" + payerId);

			String accountHead = getAccountHead(payerId);
			insertInvoice(objInvoiceBean, mloId, payerId, grandTotal, userId);
			//callGLHeader(objInvoiceBean, grandTotal, accountHead, mloId);
			insertInvoice1(objInvoiceBean, payerId);
			
			 //insertSlotMsg(objInvoiceBean);

		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice", e);
		}

	}

	private String getAccountHead(String mloCode) {
		String accountHead = "";
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getAccount, new Object[] { mloCode });
			for (Map row : rows) {
				accountHead = (String) row.get("ACCT_HEAD_CODE");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in AccountHead", e);
		}
		return accountHead;
	}

	private void callGLHeader(ProformaInvoiceBean invoice, double grandTotal, String accountHead, String payer) throws SQLException {
		CallableStatement callableStmt = null;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		double total = invoice.getExchangeRate() * grandTotal;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(trim(invoice.getInvoiceNo()));
			objGeneralLedgerProcedureBean.setCurrencyCode(trim(invoice.getCurrency()));
			objGeneralLedgerProcedureBean.setExchangeRate(invoice.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(grandTotal);
			objGeneralLedgerProcedureBean.setTcAmount(total);
			objGeneralLedgerProcedureBean.setNarration("");
			objGeneralLedgerProcedureBean.setLedgerDate(invoice.getValidInvcDate());
			objGeneralLedgerProcedureBean.setCompanyCode(invoice.getCompanyName());
			objGeneralLedgerProcedureBean.setRefNo("");
			objGeneralLedgerProcedureBean.setSubAccountCode(payer);
			
			jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(), 0,"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo()});
			System.out.println("invoice"+invoice.getInvoiceNo());
		/*	jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					AccountsConstants.TRADE_DEBTORS_AH, AccountsConstants.TRADE_DEBTORS_SG,
					trim(invoice.getInvoiceNo()),trim(invoice.getCurrency()),
					invoice.getExchangeRate(),total,0,grandTotal,0,"INSERT", 
					CommonUtil.stringToSqlDate(invoice.getValidInvcDate(),CommonUtil.DISPLAY_DATE_FORMAT2),0,
					invoice.getCompanyName(),payer,
					null,null,null,null});*/
					
		/*	connection = jdbcTemplate.getDataSource().getConnection();
			callableStmt = connection.prepareCall("{call HEADER_GENERAL_LEDGER(?,?,?," + "?,?,?,?,?,?,?,to_date(?,'MM-DD-YYYY'),?,?,? )}");
			callableStmt.setString(1, AccountsConstants.TRADE_DEBTORS_AH);
			callableStmt.setString(2, AccountsConstants.TRADE_DEBTORS_SG);
			callableStmt.setString(3, trim(invoice.getInvoiceNo()));
			callableStmt.setString(4, trim(invoice.getCurrency()));
			callableStmt.setDouble(5, invoice.getExchangeRate());
			callableStmt.setDouble(6, total);
			callableStmt.setDouble(7, 0);
			callableStmt.setDouble(8, grandTotal);
			callableStmt.setDouble(9, 0);
			callableStmt.setString(10, "INSERT");
			callableStmt.setString(11, invoice.getValidInvcDate());
			callableStmt.setInt(12, 0);
			callableStmt.setString(13, invoice.getCompanyName());
			callableStmt.setString(14, payer);
			callableStmt.executeUpdate();*/

			
			
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in callGeneralHeader", e);
		}

	}

	private void insertInvoice(ProformaInvoiceBean invoice, String mloId, String payerId, double grandTotal, String userId) {
		double total = invoice.getExchangeRate() * grandTotal;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(ProformaInvoiceQueryUtil.addInvoice, new Object[] { trim(invoice.getInvoiceNo()), invoice.getValidInvcDate(), mloId, payerId,
					invoice.getCurrency(), invoice.getExchangeRate(), grandTotal, total, userId, invoice.getQuotationNo(), invoice.getCompanyCode(),
					invoice.getReason() });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}
	}

	private void insertInvoice1(ProformaInvoiceBean invoice, String payerId) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String paymentCenter = null;
			try {
				paymentCenter = jdbcTemplate.queryForObject(
						"select payment_center_country from payer_master where payer_code = ? ",
						new Object[] { payerId }, String.class);
			} catch (Exception e) {
				// no payer match - leave blank; print falls back to live payer_master lookup
			}
			if (paymentCenter != null && "C0015".equalsIgnoreCase(paymentCenter.trim())) {
				paymentCenter = "C0001";
			}
			jdbcTemplate.update(ProformaInvoiceQueryUtil.addInvoice1,
					new Object[] { trim(invoice.getInvoiceNo()), invoice.getValidInvcDate(), trim(invoice.getBlno()), invoice.getVoyageCode(),
							trim(invoice.getVesselid()), paymentCenter });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice1", e);
		}
	}



	@Override
	public String invoiceNo(String location, String year) {
		ProformaInvoiceBean bean = new ProformaInvoiceBean();
		String invNo = null;
		String query = null;
		String appendstring = null,sINstartingNo="";
		try {
		if (!"DU".equals(location.substring(0, 2).toUpperCase())) {

			if ("SINGAPORE".equals(location.toUpperCase())) {
				appendstring = "SIN";
			} else {
				appendstring = "SI" + location.substring(0, 2).toUpperCase();
			}
			// appendstring = location.substring(0, 2).toUpperCase();

			/*int len = (appendstring + Math.abs(Integer.parseInt(year.substring(2)))).length() + 1;

			String generateInvoiceNoExceptDubai = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(invoice_no," + len + ")))+1)),1,5,2,5,3,5,5,5, length(to_char"
					+ "(max(to_number(substr(invoice_no," + len + ")))+1))),'0'),'00001') as invc " + "from proforma_invoice_hdr	where invoice_no like ";

			query = "select '" + appendstring + Math.abs(Integer.parseInt(year.substring(2))) + "' ";
			query = query + generateInvoiceNoExceptDubai + "'" + appendstring + Math.abs(Integer.parseInt(year.substring(2))) + "%'";
			*/
			
			String sIndexWithPer = appendstring + year + "%";
			String sIndex = appendstring + year;
			System.out.println(sIndexWithPer);
			System.out.println(sIndex);
			invNo = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GENERATE_SIN_INVOICE_NO, 
					new Object[] {sIndex,sIndexWithPer }, String.class);
			
			
			
		} else {
			int len = ("MIN" + Math.abs(Integer.parseInt(year.substring(2)))).length() + 1;

			/*String generateInvoiceNo = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(invoice_no," + len + ")))+1)),1,5,2,5,3,5,5,5, length(to_char"
					+ "(max(to_number(substr(invoice_no," + len + ")))+1))),'0'),'00001') as invc " + "from proforma_invoice_hdr	where invoice_no like ";

			query = "select 'DIN" + Math.abs(Integer.parseInt(year.substring(2))) + "' ";
			query = query + generateInvoiceNo + "'DIN" + Math.abs(Integer.parseInt(year.substring(2))) + "%'";
			//System.out.println(query);*/
			String sIndexWithPer = "MIN" + year + "%";
			String sIndex =  "MIN" + year;
			System.out.println(sIndexWithPer);
			System.out.println(sIndex);
			invNo = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GENERATE_INVOICE_NO, 
					new Object[] {sIndex, sIndexWithPer }, String.class);
		}

	System.out.println(invNo);
			/*List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {
				invNo = (String) row.get("invc");
			}
			bean.setInvoiceNo(invNo);*/

		} catch (DataAccessException e) {
			//LOGGER.error("Error in InvoiceNo", e);
		}
		return invNo;
	}

	@Override
	public boolean checkBL(String blno) {
		ProformaInvoiceBean bean = new ProformaInvoiceBean();
		boolean checkBl = false;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.blCheck, new Object[] { blno });
			for (Map row : rows) {
				checkBl = true;
			}
			// System.out.println(checkBl);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in checkBl", e);
		}

		return checkBl;
	}

	@Override
	public void saveInvoice1(ProformaInvoiceBean invoiceList, ProformaInvoiceBean objInvoiceBean) {
		String surCode = invoiceList.getSurChrgId();
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String surchargeNo = null;
		double total = objInvoiceBean.getExchangeRate() * invoiceList.getTotal();
		String quotationNo = objInvoiceBean.getQuotationNo();
		try {

			LinkedHashMap containerValues = new LinkedHashMap();
			Map container_List = jdbcTemplate.queryForMap(ProformaInvoiceQueryUtil.getContainerDetails, new Object[] { quotationNo, surCode });

			containerValues.put(1, container_List.get("M20"));
			containerValues.put(2, container_List.get("M40"));
			containerValues.put(3, container_List.get("M45"));
			containerValues.put(11, container_List.get("D20"));
			containerValues.put(14, container_List.get("D40"));
			containerValues.put(20, container_List.get("D45"));
			containerValues.put(24, container_List.get("R20"));
			containerValues.put(26, container_List.get("R40"));
			containerValues.put(43, container_List.get("OOG20"));
			containerValues.put(52, container_List.get("OOG40"));
			containerValues.put(53, container_List.get("RI20"));
			containerValues.put(54, container_List.get("RI40"));

			int i = 0;
			int j = 1;
			List<Map<String, Object>> surNum = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.surNo, new Object[] { surCode });
			for (Map row : surNum) {
				surchargeNo = row.get("sur_no").toString();
			}
			System.out.println("surchargeNo---------->" + surchargeNo);

			Set keys = containerValues.keySet();
			for (Object key : keys) {

				jdbcTemplate.update(
						ProformaInvoiceQueryUtil.addInvoice2,
						new Object[] { trim(objInvoiceBean.getInvoiceNo()), key, surCode,
								Integer.parseInt(invoiceList.getRateList().get(i).toString()),
								Float.parseFloat(invoiceList.getRateList().get(j).toString()) });

				i = i + 2;
				j = j + 2;

			}

			jdbcTemplate.update(ProformaInvoiceQueryUtil.addInvoice3, new Object[] { trim(objInvoiceBean.getInvoiceNo()), objInvoiceBean.getValidInvcDate(),
					invoiceList.getSlNo(), surchargeNo, objInvoiceBean.getExchangeRate(), invoiceList.getTotal(), total });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
	}

	@Override
	public List<ProformaInvoiceBean> getVesselList() throws Exception {
		List<ProformaInvoiceBean> vesselList = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			if(userDetail.getCompanyCode().equalsIgnoreCase("C0028")){
			vesselList = jdbcTemplate.query(ProformaInvoiceQueryUtil.GET_VESSEL_LIST_SIN_USER, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));	
			}else if(userDetail.getCompanyCode().equalsIgnoreCase("C0029")){
			vesselList = jdbcTemplate.query(ProformaInvoiceQueryUtil.GET_VESSEL_LIST_MY_USER, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));	
			}else if(userDetail.getCompanyCode().equalsIgnoreCase("C0001")){
				vesselList = jdbcTemplate.query(ProformaInvoiceQueryUtil.GET_VESSEL_LIST, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));	
				}
			
			
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return vesselList;
	}

	@Override
	public List<ProformaInvoiceBean> getCustomerList() throws Exception {
		List<ProformaInvoiceBean> customerList = new ArrayList<>();
		try {
			customerList = jdbcTemplate.query(ProformaInvoiceQueryUtil.GET_CUSTOMER_LIST, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return customerList;
	}

	@Override
	public List<ProformaInvoiceBean> searchInvoiceDtl(ProformaInvoiceBean invoiceBean) throws Exception {
		List<ProformaInvoiceBean> invoiceDtlList = new ArrayList<>();
		try {
			//String sql = ProformaInvoiceQueryUtil.SEARCH_INVOICE_DTL_PAYMENT_CNTR;//SEARCH_INVOICE_DTL
			if(invoiceBean.getDeactivated()== null && invoiceBean.getDeleted()== null && invoiceBean.getNormal()== null )
			{	String sql = "select * from proforma_invoice_view() i "
					+ " inner join payer_master p on p.payer_short_name = i.payername "
					+ " inner join mlo_master m on m.mlo_short_name = i.customer where 1=1 ";
		
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String userCmp = userDetails.getCompanyCode();
			if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
				sql += " and i.voyage='" + invoiceBean.getVoyageCode().trim() + "'";
			}
			if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
				sql += " and i.pol='" + invoiceBean.getPol().trim() + "'";
			}
			if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
				sql += " and i.pod='" + invoiceBean.getPod().trim() + "'";
			}
			if (invoiceBean.getPayerCode() != null && !invoiceBean.getPayerCode().isEmpty()) {
				sql += " and p.PAYER_CODE ='" + invoiceBean.getPayerCode().trim() + "'";
			}
			if (invoiceBean.getQuationNo() != null && !invoiceBean.getQuationNo().isEmpty()) {
				sql += " and i.quotationno='" + invoiceBean.getQuationNo().trim() + "'";
			}
			if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
				sql += " and  m.MLO_CODE ='" + invoiceBean.getMloCode().trim() + "'";
			}
			
			if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
				//sql += " and a.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
				sql += " and i.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%' ";
			}
			
			
			if (invoiceBean.getInvoiceDate() != null && !invoiceBean.getInvoiceDate().isEmpty()) {
				sql += " and i.invoicedate = to_date('" + invoiceBean.getInvoiceDate() + "','dd/mm/yyyy')";
			}
			
			
			/*if(!userId.equals("E108") && !userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				sql = sql + " and a.quotation_no not in(select quotation_no from quotation where is_private='Y')";
			}*/
			
			
				
			//SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID WHERE form_code = 'F3588' and property_code = 'IA' and USER_ID='M001'
			sql += " order by created_dt desc ";
			invoiceDtlList = jdbcTemplate.query(sql, new Object[] {  }, new BeanPropertyRowMapper<>(
					ProformaInvoiceBean.class));
			}
			
			else	if(invoiceBean.getDeleted().equalsIgnoreCase("deleted")){
				String sql1 = "select * from vw_pro_invoice_view_delete() i ";
				if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
					sql1 += " where i.voyage='" + invoiceBean.getVoyageCode().trim() + "'";
				}
				if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
					sql1 += " and i.pol='" + invoiceBean.getPol().trim() + "'";
				}
				if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
					sql1 += " and i.pod='" + invoiceBean.getPod().trim() + "'";
				}
				if (invoiceBean.getPayerCode() != null && !invoiceBean.getPayerCode().isEmpty()) {
					sql1 += " and p.PAYER_CODE ='" + invoiceBean.getPayerCode().trim() + "'";
				}
				if (invoiceBean.getQuationNo() != null && !invoiceBean.getQuationNo().isEmpty()) {
					sql1 += " and i.quotationno='" + invoiceBean.getQuationNo().trim() + "'";
				}
				if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
					sql1 += " and  m.MLO_CODE ='" + invoiceBean.getMloCode().trim() + "'";
				}
				
				if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
					//sql += " and a.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
					sql1 += " and i.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%' ";
				}
				
				
				if (invoiceBean.getInvoiceDate() != null && !invoiceBean.getInvoiceDate().isEmpty()) {
					sql1 += " and i.invoicedate = to_date('" + invoiceBean.getInvoiceDate() + "','dd/mm/yyyy')";
				}
				
				
				/*if(!userId.equals("E108") && !userId.equalsIgnoreCase("E002") && 
						!userId.equalsIgnoreCase("E427") && 
						!userId.equalsIgnoreCase("E046")){
					sql = sql + " and a.quotation_no not in(select quotation_no from quotation where is_private='Y')";
				}*/
				
				
					
				//SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID WHERE form_code = 'F3588' and property_code = 'IA' and USER_ID='M001'
				//sql += " order by created_dt desc ";
				invoiceDtlList = jdbcTemplate.query(sql1, new Object[] {  }, new BeanPropertyRowMapper<>(
						ProformaInvoiceBean.class));	
			}
			else if(invoiceBean.getDeactivated().equalsIgnoreCase("deactivated")){
				String sql1 = "select * from vw_pro_invoice_view_deactivate() i ";
				if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
					sql1 += " where i.voyage='" + invoiceBean.getVoyageCode().trim() + "'";
				}
				if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
					sql1 += " and i.pol='" + invoiceBean.getPol().trim() + "'";
				}
				if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
					sql1 += " and i.pod='" + invoiceBean.getPod().trim() + "'";
				}
				if (invoiceBean.getPayerCode() != null && !invoiceBean.getPayerCode().isEmpty()) {
					sql1 += " and p.PAYER_CODE ='" + invoiceBean.getPayerCode().trim() + "'";
				}
				if (invoiceBean.getQuationNo() != null && !invoiceBean.getQuationNo().isEmpty()) {
					sql1 += " and i.quotationno='" + invoiceBean.getQuationNo().trim() + "'";
				}
				if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
					sql1 += " and  m.MLO_CODE ='" + invoiceBean.getMloCode().trim() + "'";
				}
				
				if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
					//sql += " and a.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
					sql1 += " and i.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%' ";
				}
				
				
				if (invoiceBean.getInvoiceDate() != null && !invoiceBean.getInvoiceDate().isEmpty()) {
					sql1 += " and i.invoicedate = to_date('" + invoiceBean.getInvoiceDate() + "','dd/mm/yyyy')";
				}
				
				
				/*if(!userId.equals("E108") && !userId.equalsIgnoreCase("E002") && 
						!userId.equalsIgnoreCase("E427") && 
						!userId.equalsIgnoreCase("E046")){
					sql = sql + " and a.quotation_no not in(select quotation_no from quotation where is_private='Y')";
				}*/
				
				
					
				//SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID WHERE form_code = 'F3588' and property_code = 'IA' and USER_ID='M001'
				//sql += " order by created_dt desc ";
				invoiceDtlList = jdbcTemplate.query(sql1, new Object[] {  }, new BeanPropertyRowMapper<>(
						ProformaInvoiceBean.class));	
				
				
			}
	else if(invoiceBean.getDeactivated().equalsIgnoreCase("normal")){
		String sql1 = "select * from proforma_invoice_view() i ";
		if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
			sql1 += " where  i.voyage='" + invoiceBean.getVoyageCode().trim() + "'";
		}
		if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
			sql1 += " and i.pol='" + invoiceBean.getPol().trim() + "'";
		}
		if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
			sql1 += " and i.pod='" + invoiceBean.getPod().trim() + "'";
		}
		if (invoiceBean.getPayerCode() != null && !invoiceBean.getPayerCode().isEmpty()) {
			sql1 += " and p.PAYER_CODE ='" + invoiceBean.getPayerCode().trim() + "'";
		}
		if (invoiceBean.getQuationNo() != null && !invoiceBean.getQuationNo().isEmpty()) {
			sql1 += " and i.quotationno='" + invoiceBean.getQuationNo().trim() + "'";
		}
		if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
			sql1 += " and  m.MLO_CODE ='" + invoiceBean.getMloCode().trim() + "'";
		}
		
		if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
			//sql += " and a.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
			sql1 += " and i.invoice_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%' ";
		}
		
		
		if (invoiceBean.getInvoiceDate() != null && !invoiceBean.getInvoiceDate().isEmpty()) {
			sql1 += " and i.invoicedate = to_date('" + invoiceBean.getInvoiceDate() + "','dd/mm/yyyy')";
		}
		
		
		/*if(!userId.equals("E108") && !userId.equalsIgnoreCase("E002") && 
				!userId.equalsIgnoreCase("E427") && 
				!userId.equalsIgnoreCase("E046")){
			sql = sql + " and a.quotation_no not in(select quotation_no from quotation where is_private='Y')";
		}*/
		
		
			
		//SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID WHERE form_code = 'F3588' and property_code = 'IA' and USER_ID='M001'
		
		invoiceDtlList = jdbcTemplate.query(sql1, new Object[] {  }, new BeanPropertyRowMapper<>(
				ProformaInvoiceBean.class));
		
				
			}
			
			
			
			
			
	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}

	@Override
	public String getattachedformat(String invoice) throws CustomException {
		String format = "";

		try {

			format = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.FILEFORMAT, new Object[] { invoice }, String.class);

		} catch (DataAccessException sqle) {
			throw sqle;

		}

		return format;
	}

	@Override
	public String getUserMailId(String invoiceNo, String selection) throws CustomException {
		String userId="";
		try {
			
			if (selection.equalsIgnoreCase("user"))
				userId = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GETUSERMAILID, new Object[] { invoiceNo }, String.class);
//			if (selection.equalsIgnoreCase("payer"))
//				userId = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GETPAYERMAILID, new Object[] { invoiceNo }, String.class);
			if (selection.equalsIgnoreCase("requestedUser"))
				userId = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GET_REQUESTED_USER, new Object[] { invoiceNo }, String.class);

		} catch (DataAccessException e) {
			throw e;
		}

		return userId;
	}

	@Override
	public String getUserPayerId(String userId, String selection) throws CustomException {
		try {

			if (selection.equalsIgnoreCase("payer"))
				userId = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GETPAYERNAME, new Object[] { userId }, String.class);

		} catch (DataAccessException e) {
			throw e;
		}

		return userId;
	}

	@Override
	public List<InvoiceServiceTAX> printInvoicetaxList(String invoiceNo) {

		List<InvoiceServiceTAX> invoiceList = new ArrayList<>();

		try {
			invoiceList = jdbcTemplate.query(ProformaInvoiceQueryUtil.PRINTINVOICETAXLIST, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(InvoiceServiceTAX.class));

		} catch (DataAccessException sqle) {
			throw sqle;

		}
		return invoiceList;
	}

	@Override
	public ArrayList getslotmsghdr(String voyage, String agent, String mloid, ArrayList searchList) {
		return searchList;
	}

	@Override
	public boolean checkbLRelated_payer(String payerid) {

		boolean chk_bl_related = false;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.BLLISTCHECK, new Object[] { payerid });
			if (!rows.isEmpty())
				chk_bl_related = true;
		} catch (DataAccessException sqle) {
			throw sqle;

		}
		return chk_bl_related;
	}

	@Override
	public List<SlotMessageDtlBean> getslotmsghdr(String voyage, String customer, List<ProformaInvoice> searchList) {

		List<SlotMessageDtlBean> invoiceList = new ArrayList<>();

		Iterator it = searchList.iterator();
		String query = null;

		while (it.hasNext()) {
			ProformaInvoice invoice = (ProformaInvoice) it.next();
			query = ProformaInvoiceQueryUtil.SLOTMSG_HDR + "  voyage_no='" + voyage + "' and pol='" + invoice.getPol() + "'" + " and pod='"
					+ invoice.getPod() + "' and mlo_code='" + customer + "'" + " and (port_sequence ='" + invoice.getPortSeq()
					+ "' or port_sequence ='-')";

			try {
				invoiceList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

			} catch (DataAccessException sqle) {
				throw sqle;

			}

		}

		return invoiceList;
	}

	@Override
	public ProformaInvoice delete(ProformaInvoiceBean objBean) {
		
		String invoiceNo = objBean.getInvoiceNo();
		String voucherNo = null;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String mode = "";
		
		if(objBean.getDeleteMode()!=null)
			mode = objBean.getDeleteMode();
		
		try {
			
			
			if (mode.equals("DA")) {
				
				jdbcTemplate.update(ProformaInvoiceQueryUtil.INSERT_Invoice_DA, new Object[] { invoiceNo });
				jdbcTemplate.update(ProformaInvoiceQueryUtil.INSERT_Invoice1_DA, new Object[] { invoiceNo });
				jdbcTemplate.update(ProformaInvoiceQueryUtil.INSERT_Invoice2_DA, new Object[] { invoiceNo });
				jdbcTemplate.update(ProformaInvoiceQueryUtil.INSERT_Invoice3_DA, new Object[] { invoiceNo });
				
			}
			

			jdbcTemplate.update(ProformaInvoiceQueryUtil.updateProInvoiceReqStatus, new Object[] { userDetails.getUserId(),invoiceNo, invoiceNo });
			jdbcTemplate.update(ProformaInvoiceQueryUtil.deleteInvoice2, new Object[] { invoiceNo });
			jdbcTemplate.update(ProformaInvoiceQueryUtil.deleteInvoice3, new Object[] { invoiceNo });
			jdbcTemplate.update(ProformaInvoiceQueryUtil.deleteInvoice1, new Object[] { invoiceNo });
			jdbcTemplate.update(ProformaInvoiceQueryUtil.deleteInvoice, new Object[] { invoiceNo });
			jdbcTemplate.update(ProformaInvoiceQueryUtil.deleteRegenInvoicedtl, new Object[] { invoiceNo });
			jdbcTemplate.update(ProformaInvoiceQueryUtil.INSERT_DELETED_PROFORMA_DTL, new Object[] { invoiceNo, userDetails.getUserId(), objBean.getBlno(), objBean.getRemarks(),objBean.getReason() });
			
		

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}

		return null;

	}

	@Override
	public ProformaInvoice getBippleEDI(String InvoiceNumber) {
		ProformaInvoice bean = new ProformaInvoice();
		try {

			String INVOICE_CONTAINER = "select INVOICE_NO,to_char(INVOICE_DT,'yymmddhhMM') InvoiceDate, AGENT, CUSTOMER,mlo_short_name as CUSTOMER_short_name, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
					+ " ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,to_char(SAILING_DT,'yyyy.mm.dd'),"
					+ " container_type from INV_CONTNER_EDI_dtl " + "left join mlo_master on mlo_code=customer where invoice_no =?";

			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(INVOICE_CONTAINER, new Object[] { InvoiceNumber });
			for (Map row : rows) {

				bean.setInvoiceNo(String.valueOf(row.get("Invoice_no")));
				bean.setInvoiceDate(String.valueOf(row.get("InvoiceDate")));
				bean.setCustomerName(String.valueOf(row.get("CUSTOMER_short_name")));
				// bean.setPayerName(String.valueOf(row.get("payerName")));
				bean.setCurrency(String.valueOf(row.get("currency")));
				// bean.setExchangeRate(Double.parseDouble((String.valueOf(row.get("Exchange_rate")))));
				bean.setTotalamount(Double.parseDouble((String.valueOf(row.get("USD_AMT")))));
				bean.setTotalLocalamount(Double.parseDouble((String.valueOf(row.get("LOCAL_AMT")))));
				List<ProformaInvoice> dtlData = new ArrayList<>();
				String CONTAINER_DETAILS = "select VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE), TYPE,"
						+ " CON_TYPE,WEIGHT from SLOT_CONT_EDI_DTLS " + " where VOYAGE_NO=? and mlo_code=? and pol=?  and pod=? and CON_TYPE=?";
				List<Map<String, Object>> dtrows = jdbcTemplate.queryForList(CONTAINER_DETAILS, new Object[] { row.get("VOYAGE"),
						row.get("CUSTOMER"), row.get("pol"), row.get("pod"), row.get("container_type") });
				for (Map dtrow : dtrows) {
					ProformaInvoice dtbean = new ProformaInvoice();
					dtbean.setContainerId(String.valueOf(dtrow.get("CONTAINER_NO")));
					dtbean.setWeight(String.valueOf(dtrow.get("WEIGHT")));
					dtbean.setPolIso(String.valueOf(dtrow.get("POL_ISO")));
					dtbean.setPodIso(String.valueOf(dtrow.get("POD_ISO")));
					dtbean.setSlotsize(String.valueOf(dtrow.get("SLOT_SIZE")));

					String iso_code = "select iso_size_type from ft_ctr_dtl where container_no=? and voyage_id=? and pol_code=? and pod_code=?  and mlo=?";

					List<Map<String, Object>> ftcrdtrows = jdbcTemplate.queryForList(
							iso_code,
							new Object[] { row.get("CONTAINER_NO"), row.get("VOYAGE"), row.get("POL_ISO"), row.get("POD_ISO"),
									row.get("CUSTOMER_short_name") });
					for (Map ftcrdtrow : ftcrdtrows) {
						dtbean.setIsocode(String.valueOf(ftcrdtrow.get("iso_size_type")));
					}
					dtlData.add(dtbean);

				}
				bean.setInvDetailData(dtlData);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	/* Invoice View New Code added at 27.12.15 */

	@Override
	public List<ProformaInvoice> printInvoiceListNew(String invoiceNo) throws CustomException {
		String prevAccountHead = "";
		String quotNo = "";
		String billNo = "";
		String pol = "";
		String pod = "";
		int quantity = 0;
		float rate = 0;
		float exrate = 0;
float lumpsum_rate=0;

		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<ProformaInvoice> lInvoiceBean = new ArrayList();

			List<Map<String, Object>> rowsObj = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_INVOICE_VIEW_DTL, new Object[] { invoiceNo });
			for (Map row1 : rowsObj) {

				quotNo = (String) row1.get("QUOTATION_NO");
				billNo = (String) row1.get("BL_NO");
				pol = (String) row1.get("pol");
				pod = (String) row1.get("pod");

				if (row1.get("fpod") != null)
					pod = (String) row1.get("fpod");

				exrate = Float.parseFloat(row1.get("EXCHANGE_RATE").toString());
			}

			ArrayList surchargeList = surchargeList(invoiceNo);
			ArrayList container_List = containerList();
			ArrayList containerIdList = (ArrayList) container_List.get(0);
			ArrayList containerNameList = (ArrayList) container_List.get(1);

			for (int i = 0; i < surchargeList.size(); i++) {

				float total = 0;
				float tot = 0;
				int mtQty = 0;
				int ldnQty = 0;
				float mtAmt = 0;
				float ldnAmt = 0;

				ProformaInvoice bean = new ProformaInvoice();
				bean.setSurName(surchargeName(surchargeList.get(i).toString()));

				for (int j = 0; j < containerIdList.size(); j++) {

					quantity = 0;
					rate = 0;

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_INVOICE_RATE_QTY, invoiceNo,
							Integer.parseInt(containerIdList.get(j).toString()), surchargeList.get(i).toString());
					DecimalFormat df = new DecimalFormat("#.##");
					
					for (Map<String, Object> row : rows) {
						if (row.get("RATE") != null)
							rate = Float.parseFloat(row.get("RATE").toString());
						if (row.get("QTY") != null)
							quantity = Integer.parseInt(row.get("QTY").toString());
						if (row.get("lumpsum_rate") != null)
							lumpsum_rate = Float.parseFloat(row.get("lumpsum_rate").toString());

						
						 BigDecimal bd = new BigDecimal(Float.toString(rate));
					        bd = bd.setScale(2, BigDecimal.ROUND_HALF_UP);
					        rate =  bd.floatValue();
					        
					                
						System.out.println("NEW RATE = " + rate + " - " + quantity);
					}
					
					bean.setLumpsum_rate(String.valueOf(lumpsum_rate));
					
					if (containerNameList.get(j).toString().equals("M20")) {
						bean.setM20(quantity);
						//bean.setD20rate(BigDecimal.valueOf(rate));
						bean.setM20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M40")) {
						bean.setM40(quantity);
						//bean.setM40rate(rate);
						bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M45")) {
						bean.setM45(quantity);
						//bean.setM45rate(rate);
						bean.setM45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("D20")) {
						bean.setD20(quantity);
						//bean.setD20rate(rate);
						
						/*bean.setD20rate(BigDecimal.valueOf(rate));
						bean.setD20rate(bean.getD20rate().setScale(2, BigDecimal.ROUND_HALF_UP));*/
						
						bean.setD20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
						
					}
					if (containerNameList.get(j).toString().equals("D40")) {
						bean.setD40(quantity);
						//bean.setD40rate(rate);
						bean.setD40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("D45")) {
						bean.setD45(quantity);
						//bean.setD45rate(rate);
						bean.setD45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("R20")) {
						bean.setR20(quantity);
						//bean.setR20rate(rate);
						bean.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("R40")) {
						bean.setR40(quantity);
						//bean.setR40rate(rate);
						bean.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG20")) {
						bean.setOog20(quantity);
						//bean.setOog20rate(rate);
						bean.setOog20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG40")) {
						bean.setOog40(quantity);
						//bean.setOog40rate(rate);
						bean.setOog40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI20")) {
						bean.setrI20(quantity);
						//bean.setrI20rate(rate);
						bean.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI40")) {
						bean.setrI40(quantity);
						//bean.setrI40rate(rate);
						bean.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_20")) {
						bean.setFlexi20(quantity);
						//bean.setFlexi20rate(rate);
						bean.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_40")) {
						bean.setFlexi40(quantity);
						//bean.setFlexi40rate(rate);
						bean.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_20")) {
						bean.setIm5120(quantity);
						//bean.setIm5120rate(rate);
						bean.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_40")) {
						bean.setIm5140(quantity);
						//bean.setIm5140rate(rate);
						bean.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					
				if(containerNameList.get(j).toString().equals("OOG_SLOT_LOSS")){ 
					bean.setOogSl(quantity); 
					bean.setOogSlrate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP)); 
				}
					 if(lumpsum_rate==0)
					 {
					total = quantity * rate;
					tot = tot + total;
					 }
					 else
					 {
						 tot=lumpsum_rate;
					 }
					System.out.println("total=" + total);

					if (containerNameList.get(j).toString().matches("M20|M40|M45")) {
						mtQty = mtQty + quantity;
						mtAmt = mtAmt + total;
					} else if (containerNameList.get(j).toString().matches("D20|D40|D45")) {
						ldnQty = ldnQty + quantity;
						ldnAmt = ldnAmt + total;
					}

					

				}

				bean.setMtQty(mtQty);
				bean.setMtAmt(fractionTruncating(mtAmt));

				bean.setLdnQty(ldnQty);
				bean.setLdnAmt(fractionTruncating(ldnAmt));

				bean.setTotQty(mtQty + ldnQty);
				bean.setTotalAmt(fractionTruncating(tot));
				bean.setTotalLocalAmt(fractionTruncating(tot * exrate));

				lInvoiceBean.add(bean);

			}

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public ProformaInvoice printInvoiceNew(String invoiceNo, String compLoc) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		try {

			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GetInvoiceAddresListNew, new Object[] { invoiceNo,invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			totalUSD = listInvoice.getTotal();
			totalAED = listInvoice.getAmttotal();
			listInvoice.setAedwords(currencyInWords(totalAED, listInvoice.getCurrency()));
			listInvoice.setUsdwords(currencyInWords(totalUSD, "USD"));

			currFractionAED = currencyFraction(listInvoice.getCurrency());
			strTotalAED = convertDecimal(currFractionAED, totalAED);
			strTotalUSD = convertDecimal(currFractionUSD, totalUSD);
			listInvoice.setStrTotalAED(strTotalAED);
			listInvoice.setStrTotalUSD(strTotalUSD);
			agent = listInvoice.getAgent();
			listInvoice.setAgent(agentFullname(agent));

			printInvoice1(invoiceNo, listInvoice);
			getCompanyName(invoiceNo, listInvoice);
			System.out.println("Location " + listInvoice.getLocationName());
			return listInvoice;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	private ArrayList surchargeList(String invoiceNo) {
		ArrayList surchargeList = new ArrayList();
		try {

			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_INVOICE_SURCHARGE, invoiceNo);

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("SUR_ID").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	@Override
	public List<ProformaInvoiceBean> getpayerList() throws CustomException {

		List<ProformaInvoiceBean> payerList = new ArrayList<>();
		try {
			payerList = jdbcTemplate.query(ProformaInvoiceQueryUtil.PAYER_NAME, new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in payerlist", e);
		}
		return payerList;
	}

	private String surchargeName(String surId) {
		String surName = "";
		try {

			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_SURCHARGE_NAME, surId);

			for (Map<String, Object> row : rows) {

				surName = row.get("SUR_SHORT_NAME").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surName;
	}

	private ArrayList containerList() {

		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();

		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getContainerDetailsNew);
			// Checks whether the result set contains more than a value
			// and matches the result to country Id and country Name
			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id").toString());
				nameList.add(row.get("container_type").toString());
			}
			list.add(idList);
			list.add(nameList);
		} catch (Exception e) {
		}
		return list;
	}

	private int gettingQuantityNew(String blno, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {
				quantity = Integer.parseInt(row.get(contid).toString());
				System.out.println("ABBAS = " + blno + " - " + contid + "-" + quantity);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}

	private float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid) {
		float rate = 0;

		if (contType.matches("R20|OOG20|RI20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40")) {
			contType = "D40";
		}

		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotnum, pol, pod, surid);

			for (Map<String, Object> row : rows) {
				rate = Float.parseFloat(row.get(contType).toString());
				System.out.println("NEW RATE = " + quotnum + " - " + contType + "-" + rate);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}

	private String fractionTruncating(float tot) {
		String retAmount = null;
		String temp = String.valueOf(tot);
		String full = null;
		String fraction = null;

		for (int i = 1; i < temp.length(); i++) {
			char tempchar = temp.charAt(i);
			if (".".equals(String.valueOf(tempchar))) {
				full = temp.substring(0, i);
				fraction = temp.substring(i + 1, temp.length());
				if (fraction.length() > 2) {
					fraction = fraction.substring(0, 2);
				}
				System.out.println();
				if (fraction.length() == 1) {
					fraction = fraction + "0";
				}
			}
		}
		retAmount = full + "." + fraction;
		return retAmount;
	}

	@Override
	public InvoiceIssuerProfile getProformaIssuerProfile(String invoiceNo) throws CustomException {
		try {
			InvoiceIssuerProfile profile = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GET_PROFORMA_ISSUER_PROFILE,
					new Object[] { invoiceNo }, new BeanPropertyRowMapper<InvoiceIssuerProfile>(InvoiceIssuerProfile.class));
			profile.setBankDetails(jdbcTemplate.query(InvoiceQueryUtil.GET_INVOICE_ISSUER_BANK_DETAILS,
					new Object[] { profile.getProfileCode() },
					new BeanPropertyRowMapper<InvoiceIssuerBankDetail>(InvoiceIssuerBankDetail.class)));
			return profile;
		} catch (EmptyResultDataAccessException e) {
			return null;
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public String getInvoiceCreatorEmail(String invoiceNo) throws CustomException {
		try {
			List<String> emails = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_INVOICE_CREATOR_EMAIL,
					new Object[] { invoiceNo }, String.class);
			return emails.isEmpty() || emails.get(0) == null ? "" : emails.get(0).trim();
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		String paymentCountry = "";
		try {
			////JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.IndiadubaiRelatedpayer, new Object[] { invoice });
			if (rows.size() > 0) {
				for (Map<String, Object> rowValues : rows) {
					paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
				}
			}

			
			if (paymentCountry == null || paymentCountry.isEmpty() || "null".equalsIgnoreCase(paymentCountry)) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getPayerPaymentCenter, new Object[] { invoice });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));						
					}
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}
	
	@Override
	public String checkPayerForIndiaBankDetailsPreview(String invoice) {
		String paymentCountry = "";
		try {
			////JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.IndiadubaiRelatedpayerPreview, new Object[] { invoice });
			if (rows.size() > 0) {
				for (Map<String, Object> rowValues : rows) {
					paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
				}
			}

			
			if (paymentCountry == null || paymentCountry.isEmpty() || "null".equalsIgnoreCase(paymentCountry)) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getPayerPaymentCenterPreview, new Object[] { invoice });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));						
					}
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	/* End */

	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select lo.book_dtl_id as BL_NO,lo.book_dtl_id as LOADING_ID,lo.MLO, "
				+ " lo.POL,trim(lo.POlseq::text) as PORT_SEQUENCE,lo.POD,lo.podseq as POD_SEQ,lo.FPOD,lo.stack as STACK_type	,lo.slot as SLOT_CODE, "
				+ " lo.SUBSLOT from booking_request_detail lo  where book_dtl_id = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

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
	public String  getBillNoForInvoice(String invoiceno) { 
		String blno="";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String query="select count(*) count,bill_no from slot_msg_dtl where bill_no in ( "
					+ "select bl_no from proforma_invoice_bl_dtl where invoice_no =? ) group by bill_no "
					 ;
			 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {invoiceno});
			for (Map row : rows) {
				blno=CommonUtil.returnEmptyForNull((String.valueOf(row.get("bill_no"))));
				int count=Integer.parseInt(String.valueOf(row.get("count")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return blno;
	}
	
	public Boolean  getBillRemarksbyInvoiceNo(String invoiceno) { 
		Boolean isBundle=false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String query="select case when lower(remarks)like '%bundle%' then true else false end remarks from loading_summary "
					+ " where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  in(select bl_no from "
					+ "proforma_invoice_bl_dtl  where invoice_no  =?))" ;
			isBundle = jdbcTemplate.queryForObject(query,new Object[]{invoiceno},Boolean.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isBundle;
	}
	@Override
	public ArrayList fetchInvoicedetails(String invoiceNo) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList invList = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_EDI_INVOICE, new Object[] { invoiceNo });
			for (Map<String, Object> row : rows) {
				String accountheadcode = "";
				String voyage = String.valueOf(row.get("VOYAGE"));
				String customer = String.valueOf(row.get("CUSTOMER"));
				String pol = String.valueOf(row.get("POL"));
				String pod = String.valueOf(row.get("POD"));
				String voyagewithdir = String.valueOf(row.get("VOYAGE"));
				List<Map<String, Object>> slotrows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getVoyagewithdirslot, new Object[] { voyage, pol });
				for (Map<String, Object> slotrow : slotrows) {
					voyagewithdir = String.valueOf(slotrow.get("type"));
				}
				String imco = String.valueOf(row.get("container_type"));
				if ("IMCO SURCHARGE".equals(String.valueOf(row.get("ACCT_HEAD_NAME")))) {
					imco = "IMCO";
				}
				String sslot = String.valueOf(row.get("slot"));

				String custshortname = String.valueOf(row.get("custshortname"));
				String payershortname = String.valueOf(row.get("payershortname"));
				String stack=String.valueOf(row.get("stack_type"));
				Boolean isBundle =getBillRemarksbyInvoiceNo(invoiceNo);
				String query= ProformaInvoiceQueryUtil.slotEDIdtl  ;
				if(!isBundle){
					query=query+" and CON_TYPE like '%"+imco+"%' ";
				}
						
				if(!convertNullString(stack).isEmpty()){
					if (!stack.equals("-")) {
						if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
							stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");

						}

						query = query+  " and stack_type in ('" + stack + "') ";
					}
					
				}
				
String bl_no=getBillNoForInvoice(invoiceNo);
				
				if(!CommonUtil.returnEmptyForNull(bl_no).isEmpty()){
					query = query+  " and container_no in (select container_no from slot_msg_dtl where bill_no in ('"+bl_no+"')) ";
				}
				String portseq=convertNullString(String.valueOf(row.get("port_sequence"))).trim();
				if(!isBundle){
					query=query +" LIMIT "+Integer.parseInt(convertNullString(String.valueOf(row.get("QTY"))));
				}
				
				List<Map<String, Object>> slot = jdbcTemplate.queryForList(query, new Object[] { voyage, customer, pol, pod,
						sslot,portseq });
				
			
				System.out.println(query + voyage + "," + customer + "," + pol + "," + pod + "," + imco + "," + sslot+","+portseq);
				for (Map<String, Object> rsslot : slot) {

					
					ProformaInvoiceDtlEDI invoice = new ProformaInvoiceDtlEDI();

					invoice.setInvoice_no(convertNullString(String.valueOf(row.get("INVOICE_NO"))));
					invoice.setInvoice_dt(convertNullString(String.valueOf(row.get("INVOICEDT"))));
					invoice.setAgent_code(convertNullString(String.valueOf(row.get("AGENT"))));
					invoice.setAgent(convertNullString(String.valueOf(row.get("payershortname"))));

					invoice.setCustomer(convertNullString(String.valueOf(row.get("custshortname"))));
					invoice.setCurrency(convertNullString(String.valueOf(row.get("CURRENCY"))));
					invoice.setQuotation_no(convertNullString(String.valueOf(row.get("QUOTATION_NO"))));
					// invoice.setAcct_head_code(String.valueOf(row.get("ACCOUNT_CODE")));

					accountheadcode = String.valueOf(row.get("ACCOUNT_CODE"));
					invoice.setAcct_head_name(convertNullString(String.valueOf(row.get("ACCT_HEAD_NAME"))));

					invoice.setQty(Integer.parseInt(convertNullString(String.valueOf(row.get("QTY")))));
					invoice.setUnitprice(Double.parseDouble(convertNullString(String.valueOf(row.get("UNIT_PRICE")))));
					invoice.setLocal_amt(Double.parseDouble(String.valueOf(row.get("LOCAL_AMT"))));
					invoice.setUsd_amt(Double.parseDouble(String.valueOf(row.get("USD_AMT"))));
					invoice.setBl_no(convertNullString(String.valueOf(row.get("BL_NO"))));
					invoice.setVoyage(convertNullString(String.valueOf(row.get("VOYAGE"))));
					invoice.setPol(convertNullString(String.valueOf(row.get("POL"))));

					invoice.setVoyageIdwithdir(convertNullString(voyagewithdir));

					invoice.setPod(convertNullString(String.valueOf(row.get("POD"))));
					invoice.setSailing_dt(convertNullString(String.valueOf(row.get("SAILINGDT"))));

					invoice.setPol_iso(convertNullString(String.valueOf(rsslot.get("POL_ISO"))));
					invoice.setPod_iso(convertNullString(String.valueOf(rsslot.get("POD_ISO"))));

					invoice.setContainer_no(convertNullString(String.valueOf(rsslot.get("CONTAINER_NO"))));
					invoice.setSlot_size(Integer.parseInt(String.valueOf(rsslot.get("SLOT_SIZE"))));

					invoice.setEmtyfull(convertNullString(String.valueOf(rsslot.get("uppCONTR_TYPE"))));
					invoice.setType_dcorhc(convertNullString(String.valueOf(rsslot.get("TYPE"))));
					invoice.setSlot_con_type(convertNullString(String.valueOf(rsslot.get("CON_TYPE"))));
					invoice.setDg(convertNullString(String.valueOf(rsslot.get("dg"))));	

					if ("YML".equals(String.valueOf(row.get("custshortname")))) {

						List<Map<String, Object>> accMpa = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.acctEDImapping,
								new Object[] { invoice.getAgent_code(), accountheadcode, invoice.getEmtyfull().toUpperCase() });
						for (Map<String, Object> rsmap : accMpa) {
							invoice.setSimatechcode(convertNullString(String.valueOf(rsmap.get("SIMATECH_CODE"))));
							invoice.setSimatechname(convertNullString(String.valueOf(rsmap.get("SIMATECH_NAME"))));
							invoice.setAcct_head_code(convertNullString(String.valueOf(rsmap.get("COST_CODE"))));
							invoice.setAcct_head_name(convertNullString(String.valueOf(rsmap.get("COST_DESCRIPTION"))));
							if (!"FULL".equals(invoice.getEmtyfull())) {
								invoice.setEmtyfull("EMPTY");
							} else {
								invoice.setEmtyfull("FULL");
							}

						}

					}

					invList.add(invoice);

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invList;
	}

	@Override
	public int insertMailSentDetails(String invoiceNo, String userId, String attachment, String fromEmail, String toEmail) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int value = 0;
		int seq = 0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_MAIL_SENT_INVOICE_SEQ);
			for (Map<String, Object> row : rows) {
				seq = Integer.parseInt(row.get("SEQ_NO").toString());
			}

			value = jdbcTemplate.update(ProformaInvoiceQueryUtil.INSERT_MAIL_SENT_INVOICE, new Object[] { seq, invoiceNo, userId, fromEmail, toEmail,
					attachment });
			if (value != 0)
				value = seq;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}

		return value;
	}

	@Override
	public void updateMailSentDetails(int seq) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(ProformaInvoiceQueryUtil.UPDATE_MAIL_SENT_INVOICE, new Object[] { seq });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}

	}
	
	@Override
	public void updateMailSentErrorDetails(int seq, String msg) {
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(ProformaInvoiceQueryUtil.UPDATE_MAIL_ERROR_INVOICE, new Object[] { msg,seq });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}

	}

	@Override
	public List<ProformaInvoiceBean> getInvoiceSendList(ProformaInvoiceBean bean) {
		List<ProformaInvoiceBean> lInvoiceBean = new ArrayList();
		try {
			String wherecondition="";
			if(bean.getCustomer()!=null && !bean.getCustomer().isEmpty())
			{
				wherecondition= "and  get_cust_gen_code(h.Customer) ='"+bean.getCustomer()+"'";
				
				//if(bean.getCustomer().equals("C00207")){
					//wherecondition=wherecondition+" and h.agent in ('PHYU0007','PHYU0001')";
				//}
			}
			
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lInvoiceBean = jdbcTemplate.query(ProformaInvoiceQueryUtil.getinvoiceListUserWise+wherecondition +" order by h.invoice_no ", new Object[] { bean.getInvoiceDate()},
					new BeanPropertyRowMapper<>(ProformaInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			try {
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			} catch (CustomException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		return lInvoiceBean;
	}

	@Override
	public boolean reverse(String invoiceNo) {
		boolean flag = false;
		String voucherNo = null;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.getVoucherNoOnDelete, new Object[] { invoiceNo });
			for (Map row : rows) {
				voucherNo = (String) row.get("voucher_no");
			}

			if (voucherNo == null) {
				//jdbcTemplate.update(ProformaInvoiceQueryUtil.deleteTempInvoice);
				//jdbcTemplate.update(ProformaInvoiceQueryUtil.insertTempInvoice, new Object[] { invoiceNo });

				reverseInvoice(invoiceNo);
				flag = true;
				String otherBl=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_OTHER_BLS,new Object[]{invoiceNo},String.class);
				if(otherBl != null){
					String blnos[]=otherBl.split(",");
					for(String blno:blnos){
						if(!blno.isEmpty())
							jdbcTemplate.update("",blno);
					}
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return flag;

	}

	public void reverseInvoice(String invoiceNo) {
		Connection connection = null;
		try {
			connection = jdbcTemplate.getDataSource().getConnection();
			CallableStatement cs1 = connection.prepareCall("{call SP_REVERSE_SINGLE_INV()}");
			cs1.execute();
			cs1.close();

		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

	}

	@Override
	public ProformaInvoice viewReverseInvoice(String invoiceNo, String compLoc) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		try {

			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GetInvoiceDtl, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			totalUSD = listInvoice.getTotal();
			totalAED = listInvoice.getAmttotal();
			listInvoice.setAedwords(currencyInWords(totalAED, listInvoice.getCurrency()));
			listInvoice.setUsdwords(currencyInWords(totalUSD, "USD"));

			currFractionAED = currencyFraction(listInvoice.getCurrency());
			strTotalAED = convertDecimal(currFractionAED, totalAED);
			strTotalUSD = convertDecimal(currFractionUSD, totalUSD);
			listInvoice.setStrTotalAED(strTotalAED);
			listInvoice.setStrTotalUSD(strTotalUSD);
			agent = listInvoice.getAgent();
			listInvoice.setAgent(agentFullname(agent));

			printInvoice2(invoiceNo, listInvoice);
			getCompanyName(invoiceNo, listInvoice);
			System.out.println("Location " + listInvoice.getLocationName());
			return listInvoice;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	private void printInvoice2(String invoiceNo, ProformaInvoice listInvoice) {
		String blNo = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice1 = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.printInvoice2, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			listInvoice.setBlno(listInvoice1.getBlno());
			listInvoice.setVoyage(listInvoice1.getVoyage());
			listInvoice.setVessel(listInvoice1.getVessel());

			blNo = listInvoice.getBlno();
			listInvoice.setSailingdate(sailingdate(blNo));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<ProformaInvoice> printInvoiceReverse(String invoiceNo) throws CustomException {
		String prevAccountHead = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GetInvoicePrintReverse, new Object[] { invoiceNo });
			List<ProformaInvoice> lInvoiceBean = new ArrayList();
			int count = 1;
			for (Map row : rows) {
				ProformaInvoice bean = new ProformaInvoice();
				bean.setVoyageIdwithhdr((String) row.get("voyageIdwithhdr"));

				if (count == 1) {
					bean.setPol((String) row.get("pol"));
					bean.setPod((String) row.get("pod"));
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

				lInvoiceBean.add(bean);
				count++;
			}

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public List<ProformaInvoice> getCustomerInvoiceList(String cusAccCode, String invoiceNo) throws CustomException {
		List<ProformaInvoice> customerInvoiceList = null;
		try{
			customerInvoiceList = jdbcTemplate.query(ProformaInvoiceQueryUtil.SELECT_CUSTOMER_INVOICE_DTL, new BeanPropertyRowMapper<>(ProformaInvoice.class), invoiceNo);
			for(ProformaInvoice invoice : customerInvoiceList){
				List<ProformaInvoice> containerList = jdbcTemplate.query(ProformaInvoiceQueryUtil.SELECT_CONTAINER_DETAILS, new BeanPropertyRowMapper<>(ProformaInvoice.class), invoice.getInvoiceNo());
				int oogCount = 0;
				for(ProformaInvoice container : containerList){
					boolean isDcimco = false;
					if((container.getDcimco() != null && !container.getDcimco().isEmpty()) || (container.getImco() != null && !container.getImco().isEmpty())){
						isDcimco = true;
					}
					boolean isOOG = false;
					if(container.getOog() != null && !container.getOog().isEmpty()){
						isOOG = true;
//						oogCount++;
					}
					Map<String, Object> invoiceMap = new HashMap<>();
					invoiceMap.put("invoiceNo", container.getInvoiceNo());
					invoiceMap.put("containerTypeId", container.getContainerTypeId());
					invoiceMap.put("slot_msg_dtl_id", container.getSlot_msg_dtl_id());
					invoiceMap.put("containerNo", container.getContainerNo());
					List<ProformaInvoice> chargesList = namedParameterJdbcTemplate.query(ProformaInvoiceQueryUtil.getContainerCharges(isDcimco, isOOG), invoiceMap, new BeanPropertyRowMapper<>(ProformaInvoice.class));
					container.setConChargesList(chargesList);
				}
				invoice.setContainerDetails(containerList);
			}
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return customerInvoiceList;
	}

	@Override
	public boolean checkBLRelatedWithPayerCode(String payerId) {

		boolean chk_bl_related = false;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.CHECK_BL_RELATED_WITH_PAYER_CODE, new Object[] { payerId });
			if (!rows.isEmpty())
				chk_bl_related = true;
		} catch (DataAccessException sqle) {
			throw sqle;

		}
		return chk_bl_related;
	}
	
	
	
	@Override
	public List<TrialBalanceBean> getInvoiceReportList(ProformaInvoiceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceList = new ArrayList<>();
		try {
			List<TrialBalanceBean> lTrialBalanceSGList = new ArrayList<>();
			
			lTrialBalanceSGList = getInvoiceReportList(objTrialBalanceBean);

			for (TrialBalanceBean objTrialBalanceSGBean : lTrialBalanceSGList) {
				List<TrialBalanceBean> lTrialBalanceAHList = new ArrayList<>();
				List<TrialBalanceBean> lTrialBalanceAHtempList = new ArrayList<>();

				objTrialBalanceSGBean.setCompanyCode(objTrialBalanceBean.getCompanyCode());
				objTrialBalanceSGBean.setFromDate(objTrialBalanceBean.getFromDate());
				objTrialBalanceSGBean.setToDate(objTrialBalanceBean.getToDate());
				objTrialBalanceSGBean.setFilterCode(objTrialBalanceSGBean.getSubGroupCode());
				
			
				objTrialBalanceSGBean.setlTBAccountHeadLevelList(lTrialBalanceAHList);
				lTrialBalanceList.add(objTrialBalanceSGBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lTrialBalanceList;
	}
	
	//print preview
	
	@Override
	public ProformaInvoice printInvoicePreview(String invoiceNo, String compLoc, String selectedDropDown) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		try {

			ProformaInvoice listInvoice = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GetInvoiceAddresListPreview, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			totalUSD = listInvoice.getTotal();
			totalAED = listInvoice.getAmttotal();
			listInvoice.setAedwords(currencyInWords(totalAED, listInvoice.getCurrency()));
			listInvoice.setUsdwords(currencyInWords(totalUSD, "USD"));
			listInvoice.setReferenceNo(listInvoice.getReferenceNo());
			currFractionAED = currencyFraction(listInvoice.getCurrency());
			strTotalAED = convertDecimal(currFractionAED, totalAED);
			strTotalUSD = convertDecimal(currFractionUSD, totalUSD);
		
			agent = listInvoice.getAgent();
			listInvoice.setPayerId(agent);
			listInvoice.setAgentShortName(agentShortName(agent));
			listInvoice.setAgent(agentFullname(agent));
			List<ProformaInvoice> lInvoiceBean = new ArrayList();
			lInvoiceBean = printInvoiceListPreview(invoiceNo,selectedDropDown);
			
			List<Map<String, Object>> rowInDt = jdbcTemplate.queryForList(" select count(*) as cont from proforma_invoice_hdr_draft where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-07-2017','dd-mm-YYYY') and invoice_no = ? ", new Object[] { invoiceNo });
			listInvoice.setCheckGSTDate("");
			for (Map<String, Object> contDt : rowInDt) {
				if(Integer.parseInt(String.valueOf(contDt.get("cont"))) > 0){
					listInvoice.setCheckGSTDate("Y");
				}
			}
			
			//To check VAT date range...
			
			List<Map<String, Object>> vatInDt = jdbcTemplate.queryForList(" select count(*) as cont from proforma_invoice_hdr_draft where to_date(to_char(invoice_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('01-01-2018','dd-mm-YYYY') and invoice_no = ? ", new Object[] { invoiceNo });
			listInvoice.setCheckVATDate("");
			for (Map<String, Object> vatDt : vatInDt) {
				if(Integer.parseInt(String.valueOf(vatDt.get("cont"))) > 0){
					listInvoice.setCheckVATDate("Y");
				}
			}
			
			double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
			double vatTcAmountDtl = 0.0, vatBcAmountDtl = 0.0;
			double dTcAmountDtlWords = 0.0, dBcAmountDtlWords = 0.0;
			
			double dTcServiceTax = 0.0, dBcServiceTax = 0.0;
			double dTcSbcTax = 0.0, dBcSbcTax = 0.0;
			double dTcKkcTax = 0.0, dBcKkcTax = 0.0;
			double dTcGstTax = 0.0, dBcGstTax  = 0.0;
			
			List<Map<String, Object>> rowTotAmt = jdbcTemplate.queryForList("select total, amttotal from proforma_invoice_hdr_draft where invoice_no = ? ", new Object[] { invoiceNo });
			
			for(ProformaInvoice invBean : lInvoiceBean){
				dTcAmountDtl = dTcAmountDtl + invBean.getAmountaed();
				dBcAmountDtl = dBcAmountDtl + invBean.getAmountusd();
				
				vatTcAmountDtl = vatTcAmountDtl + invBean.getVatAed();
				vatBcAmountDtl = vatBcAmountDtl + invBean.getVatUsd();
			}
			
			for (Map row1 : rowTotAmt) {
				dTcAmountDtlWords = Double.parseDouble((String.valueOf(row1.get("amttotal"))));
				dBcAmountDtlWords = Double.parseDouble((String.valueOf(row1.get("total"))));
				
				
				listInvoice.setPayTotalAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(row1.get("amttotal")))),2)));
				listInvoice.setPayTotalAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(row1.get("total")))),2)));
				
			}
			
			
			printInvoice1Preview(invoiceNo, listInvoice);
			getCompanyNamePreview(invoiceNo, listInvoice);
			
			String gstCheck ="N" , vatCheck ="N";
			List<Map<String, Object>> controws = jdbcTemplate.queryForList(
					ProformaInvoiceQueryUtil.getTax,
					new Object[] {invoiceNo});

			for (Map controw : controws) {
				System.out.println(controw.get("particulars"));
				if (controw.get("particulars").toString().equals("10090011") || controw.get("particulars").toString().equals("10090020")) {
					gstCheck = "Y";
					listInvoice.setGstTax("Y");
					listInvoice.setGstTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setGstTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
					
				} else if (controw.get("particulars").toString().equals("20020011")) {
					listInvoice.setsTax("Y");
					listInvoice.setsTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setsTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
					
				} else if (controw.get("particulars").toString().equals("20020021")) {
					listInvoice.setSbcTax("Y");
					listInvoice.setSbcTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setSbcTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
										
				} else if (controw.get("particulars").toString().equals("20020022")) {
					listInvoice.setKkcTax("Y");
					listInvoice.setKkcTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setKkcTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));					
				
				} else if (controw.get("particulars").toString().equals("10090022") || controw.get("particulars").toString().equals("10090023") || 
						controw.get("particulars").toString().equals("10090024") || controw.get("particulars").toString().equals("10090025") || 
						controw.get("particulars").toString().equals("10090026") || controw.get("particulars").toString().equals("10090027") || 
						controw.get("particulars").toString().equals("10090028") || controw.get("particulars").toString().equals("20020023")  || 
						controw.get("particulars").toString().equals("20020024") || controw.get("particulars").toString().equals("20020025")  || 
						controw.get("particulars").toString().equals("20020026") ) {
					vatCheck = "Y";
					listInvoice.setVatTax("Y");
					listInvoice.setVatTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount")))),2)));
					listInvoice.setVatTaxAmountUsd(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))),2)));
					
					if("bothAED".equalsIgnoreCase(CommonUtil.returnEmptyForNull(selectedDropDown))){
						
						listInvoice.setVatTaxAmount(String.valueOf(truncateDecimal(Double.parseDouble((String.valueOf(controw.get("amount_usd")))) * 3.6725 ,2)));
					}
					
				} 

			}
			
			
			
			
			if("bothAED".equalsIgnoreCase(CommonUtil.returnEmptyForNull(selectedDropDown))){
				
				double aedAmount = dBcAmountDtl *3.6725;
				double aedAmountWrds = dBcAmountDtlWords *3.6725;
				listInvoice.setStrTotalAED(String.valueOf(truncateDecimal(aedAmount,2)));
				listInvoice.setStrTotalUSD(String.valueOf(truncateDecimal(dBcAmountDtl,2)));
				//listInvoice.setAedwords(CommonUtil.currencyInWords(dTcAmountDtl, listInvoice.getCurrency()));
				//listInvoice.setUsdwords(CommonUtil.currencyInWords(dBcAmountDtl, "USD"));
				
				
				double aedvatAmount = vatBcAmountDtl *3.6725;
				listInvoice.setStrVatTotalAED(String.valueOf(truncateDecimal(aedvatAmount,2)));
				listInvoice.setStrVatTotalUSD(String.valueOf(truncateDecimal(vatBcAmountDtl,2)));
				
				
				double totalAedAmount = aedAmount +  aedvatAmount;
				double totalUsdAmount = dBcAmountDtl +  vatBcAmountDtl;
				
				listInvoice.setStrTotalAEDwithVat(String.valueOf(truncateDecimal(totalAedAmount,2)));
				listInvoice.setStrTotalUSDwithVat(String.valueOf(truncateDecimal(totalUsdAmount,2)));
				
				listInvoice.setAedwords(CommonUtil.currencyInWords(totalAedAmount, "AED"));
				listInvoice.setUsdwords(CommonUtil.currencyInWords(totalUsdAmount, "USD"));
				
			}else{
				
				listInvoice.setStrTotalAED(String.valueOf(truncateDecimal(dTcAmountDtl,2)));
				listInvoice.setStrTotalUSD(String.valueOf(truncateDecimal(dBcAmountDtl,2)));
				//listInvoice.setAedwords(CommonUtil.currencyInWords(dTcAmountDtl, listInvoice.getCurrency()));
				//listInvoice.setUsdwords(CommonUtil.currencyInWords(dBcAmountDtl, "USD"));
				/*listInvoice.setAedwords(CommonUtil.currencyInWords(dTcAmountDtlWords, listInvoice.getCurrency()));
				listInvoice.setUsdwords(CommonUtil.currencyInWords(dBcAmountDtlWords, "USD"));*/
				
				listInvoice.setStrVatTotalAED(String.valueOf(truncateDecimal(vatTcAmountDtl,2)));
				listInvoice.setStrVatTotalUSD(String.valueOf(truncateDecimal(vatBcAmountDtl,2)));
				
				double totalAedAmount = dTcAmountDtl +  vatTcAmountDtl;
				double totalUsdAmount = dBcAmountDtl +  vatBcAmountDtl;
				
				listInvoice.setStrTotalAEDwithVat(String.valueOf(truncateDecimal(totalAedAmount,2)));
				listInvoice.setStrTotalUSDwithVat(String.valueOf(truncateDecimal(totalUsdAmount,2)));
				
				listInvoice.setAedwords(CommonUtil.currencyInWords(totalAedAmount, listInvoice.getCurrency()));
				listInvoice.setUsdwords(CommonUtil.currencyInWords(totalUsdAmount, "USD"));
				
			}
			
			String payerCountryId = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.getPayerCountryPreview,new Object[]{invoiceNo},String.class);
			
			listInvoice.setPayerCountryId(payerCountryId);
			listInvoice.setSector(gstCheck);
			
			return listInvoice;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		
		
		
	}
	
	private void printInvoice1Preview(String invoiceNo, ProformaInvoice listInvoice) {
		String blNo = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice1 = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.printInvoicePreview, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			listInvoice.setBlno(listInvoice1.getBlno());
			listInvoice.setVoyage(listInvoice1.getVoyage());
			listInvoice.setVessel(listInvoice1.getVessel());
			listInvoice.setSectorCode(listInvoice1.getSectorCode());
			listInvoice.setWoNo(listInvoice1.getWoNo());
			listInvoice.setPodChk(listInvoice1.getPodChk());
			blNo = listInvoice.getBlno();
			listInvoice.setSailingdate(sailingdate(blNo));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void getCompanyNamePreview(String invoiceNo, ProformaInvoice listInvoice) {
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProformaInvoice listInvoice1 = jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.getCompanyAddresPreview, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(ProformaInvoice.class));
			listInvoice.setFooterphno(listInvoice1.getFooterphno());
			listInvoice.setFooteraddr(listInvoice1.getFooteraddr());
			listInvoice.setFootermail(listInvoice1.getFootermail());
			listInvoice.setFooterfaxno(listInvoice1.getFooterfaxno());
			listInvoice.setLocationName(listInvoice1.getLocationName());
			listInvoice.setComapnyName(listInvoice1.getComapnyName());
			listInvoice.setLocationId(listInvoice1.getLocationId());
			listInvoice.setInvoiceId(listInvoice1.getInvoiceId());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public List<ProformaInvoice> printInvoiceListPreview(String invoiceNo, String selectedDropDown) throws CustomException {
		String prevAccountHead = "";String allInRate="";String sql="";double amountAED=0,amountUSD=0;
		int blCount=0;String bboPol="";String hapPol="";String mlo="",special="",invDate="";
		try {
			try{
			allInRate=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_ALL_IN_RATE_PREVIEW,new Object[]{invoiceNo},String.class);
			blCount=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.INVOICE_BL_COUNT_PREVIEW,new Object[]{invoiceNo},Integer.class);
			mlo=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_MLO_OF_INVOICE_PREVIEW,new Object[]{invoiceNo},String.class);
			special=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.GET_SPECIAL_OF_LOADING_PREVIEW,new Object[]{invoiceNo},String.class);
			
			}catch(EmptyResultDataAccessException e){}
			if(allInRate!= null && allInRate.equals("Y")){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListForAllRatePreview;
			}else if (blCount >0){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListPreview;
				try{
					
				bboPol=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_BBO_POL_PREVIEW,new Object[]{invoiceNo},String.class);
				hapPol=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_HAP_POL_PREVIEW,new Object[]{invoiceNo},String.class);
				
				if(bboPol == null)
				bboPol = ""; 	
				
				if(hapPol == null)
				hapPol = "";				
					
				
				}catch(EmptyResultDataAccessException em){}
			}else{
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListPreview;
			}
			
			String newText = invoiceNo.substring(0, 3);
			if(newText.equals("SIN") && (allInRate== null || !allInRate.equals("Y")) && (!mlo.equalsIgnoreCase("HMM"))   ){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListLumpSumPreview;	
			}
			if(  special!=null && (special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))){
				sql=ProformaInvoiceQueryUtil.GetInvoicePrintListLumpSum_BRKBLKPreview;	
			}
			
			List<Map<String, Object>> rows =null;
			if(allInRate!= null && allInRate.equals("Y")){
				
				  if(special!=null && (special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))){
					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo });
				  }else{
					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo,invoiceNo,invoiceNo,invoiceNo });
				  }
			}else{
				if(special!=null && (special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))){
					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo });
				  }else{
					  rows = jdbcTemplate.queryForList(sql, new Object[] { invoiceNo });	  
				  }
			}
			List<ProformaInvoice> lInvoiceBean = new ArrayList();
			int count = 1,countThc =1;
			for (Map row : rows) {
				ProformaInvoice bean = new ProformaInvoice();
				bean.setVoyageIdwithhdr((String) row.get("voyageIdwithhdr"));

				if (count == 1) {
					if(blCount >0 && (!bboPol.isEmpty() || !hapPol.isEmpty())){
						if(!bboPol.isEmpty()){
						bean.setPol(bboPol);
						}else{
						bean.setPol(hapPol);	
						}
					}else{
					bean.setPol((String) row.get("pol"));
					}
					bean.setPod((String) row.get("pod"));
				}
					if(allInRate != null && allInRate.equalsIgnoreCase("Y")){
						if (count == 1){ 
							//bean.setAccountHead("OCEAN FREIGHT");
							bean.setAccountHead((String)row.get("accountHead"));
						}
						else{
							if("THC".equalsIgnoreCase(CommonUtil.returnEmptyForNull(String.valueOf(row.get("service_type")).trim()))){
								if(countThc == 1){
									bean.setAccountHead("THC");
									countThc++;
								}
							}else{
								bean.setAccountHead((String)row.get("accountHead"));
							}
								
						}
							
					}else if (prevAccountHead.equals(row.get("accountHead"))) {
						bean.setAccountHead(null);
						bean.setSurid(null);
					} else {
						bean.setAccountHead((String) row.get("accountHead"));
						bean.setSurid((String) row.get("surid"));
					}
	
					prevAccountHead = (String) row.get("accountHead");
	
					
					if("bothAED".equalsIgnoreCase(CommonUtil.returnEmptyForNull(selectedDropDown))){
						
						bean.setAmountaed(Double.parseDouble((String.valueOf(row.get("amountusd")))) * 3.6725);
						bean.setAmountusd(Double.parseDouble((String.valueOf(row.get("amountusd")))));
						
						bean.setVatCode(convertNullString((String.valueOf(row.get("vatcode")))));
						if(String.valueOf(row.get("vatusd")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vatusd")))){
							bean.setVatUsd(Double.parseDouble((String.valueOf(row.get("vatusd")))));
							bean.setVatAed(Double.parseDouble((String.valueOf(row.get("vatusd")))) * 3.6725);
						}
						
					}else{
						
						bean.setAmountaed(Double.parseDouble((String.valueOf(row.get("amountaed")))));
						bean.setAmountusd(Double.parseDouble((String.valueOf(row.get("amountusd")))));
						
						bean.setVatCode(convertNullString((String.valueOf(row.get("vatcode")))));
						if(String.valueOf(row.get("vataed")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vataed"))))
							bean.setVatAed(Double.parseDouble((String.valueOf(row.get("vataed")))));
						if(String.valueOf(row.get("vatusd")) != null && !"null".equalsIgnoreCase(String.valueOf(row.get("vatusd"))))
							bean.setVatUsd(Double.parseDouble((String.valueOf(row.get("vatusd")))));
						
					}
					
					
			
				lInvoiceBean.add(bean);
				count++;
			}
			
			

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public ProformaBillOfLadingBean viewBLPreview(ProformaInvoice invoice, String billtype) throws CustomException {
		String Billno = invoice.getBlno();
		ProformaBillOfLadingBean objbean = new ProformaBillOfLadingBean();
		String viewquery = null;
		String days=null;
		
		try {
			viewquery = ProformaInvoiceQueryUtil.viewBL + " and l.loading_id = b.loading_no " + "and bl_no = '" + Billno + "'";

			objbean = jdbcTemplate.queryForObject(viewquery, new BeanPropertyRowMapper<>(ProformaBillOfLadingBean.class));
			try{
			days=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_CREDIT_DAYS_PREVIEW,new Object[]{invoice.getInvoiceno()},String.class);
			}catch(EmptyResultDataAccessException em){}
			if (objbean.getFpod() != null) {
				objbean.setPod(objbean.getFpod());
			}
			if(days != null && !days.equalsIgnoreCase("0"))
				objbean.setCreditDays(days);
			getShipperName(Billno, objbean);
			getNotifyPartyName(objbean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public BillOfLaddingBean printBLPreview(ProformaInvoice invoice, String billtype) throws CustomException {
		String Billno = invoice.getBlno();
		ProformaBillOfLadingBean objbean = new ProformaBillOfLadingBean();
		String viewquery = null;
		String days=null;
		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();
		BillOfLaddingBean objPortMaster = new BillOfLaddingBean();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map portMasterVal = jdbcTemplate.queryForMap(BillOfLaddingQueryUtill.sGetbillofladdinglistValuesOnEDit ,Billno);
			days=jdbcTemplate.queryForObject(ProformaInvoiceQueryUtil.SELECT_CREDIT_DAYS_PREVIEW,new Object[]{invoice.getInvoiceno()},String.class);
			if(days != null && !days.equalsIgnoreCase("0"))
				objPortMaster.setCreditDays(days);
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
			
			
			if(CommonExcelUtils.isEmpty(objPortMaster.getConsigneeMloAddr())){
				objPortMaster.setConsigneeMloAddr(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
				objPortMaster.setConsigneeMloAddr1(checkData(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
				objPortMaster.setConsigneeMloArea(checkData(String.valueOf(portMasterVal.get("mlo_area"))));
				objPortMaster.setConsigneeMloCountry(checkData(String.valueOf(portMasterVal.get("MLO_country_id"))));
				objPortMaster.setConsigneeMloTelex(checkData(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
				objPortMaster.setConsigneeMloAddrsDtl(checkData(String.valueOf(portMasterVal.get("consigneeMloAddrDtl"))));
			}
			
			objPortMaster.setisEdit(true);
			objPortMasterbean.setSetEditData(objPortMaster);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPortMaster;
	}
	
	@Override
	public List<SlotMessageDtlBean> slotmessagedtlListPreview(ProformaInvoice invoice, List<ProformaInvoice> searchList) throws CustomException {
		List<SlotMessageDtlBean> totSlotdtllist = new ArrayList<>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {
			List<Map<String, Object>> billNoRow=jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.SELECT_INV_BILL_NO_PREVIEW,new Object[]{invoice.getInvoiceno()});
			for (Map<String, Object> row : billNoRow) {
				List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
				if (row.get("bl_no") != null) {
					blNo = row.get("bl_no").toString();
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

					voyage = invoice.getVoyage();
					String slotmsgquery = ProformaInvoiceQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol() + "' and mlo_code='"
							+ loadingSummaryContainerBean.getMlo() + "'";

					objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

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
						
						if (!loadingSummaryContainerBean.getSubSlotId().equals("-")) {
							slotmsgquery = slotmsgquery + " and (SUBSLOT = '" + loadingSummaryContainerBean.getSubSlotId() + "' or SUBSLOT is null or SUBSLOT = '')";
						}
						

						String stack = loadingSummaryContainerBean.getStack();
						if (!stack.equals("-")) {
							if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
								stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
							}

							slotmsgquery = slotmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
						}

						slotmsgquery = slotmsgquery + " and BILL_NO is null ";

						objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
					}
				}
				totSlotdtllist.addAll(objSlotdtllist);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return totSlotdtllist;
	}
	
	
	
	@Override
	public String getBookingId(String invoice) {
		String bookId = "";
		try {
			////JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceQueryUtil.GET_BOOKING_ID, new Object[] { invoice });
			if (rows.size() > 0) {
				for (Map<String, Object> rowValues : rows) {
					bookId = String.valueOf(rowValues.get("bl_no"));
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bookId;
	}
	
	

}