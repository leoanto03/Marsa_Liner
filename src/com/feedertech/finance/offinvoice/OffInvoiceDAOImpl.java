package com.feedertech.finance.offinvoice;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
import java.util.StringTokenizer;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

@Repository
public class OffInvoiceDAOImpl implements OffInvoiceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(OffInvoiceDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<InvoiceBean> getInvoiceList(int limit, int offset) throws CustomException {
		try {
			InvoiceBean invoiceBean = new InvoiceBean();
			List<InvoiceBean> lInvoiceBean = searchInvoiceDtl(invoiceBean);
			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		} catch (Exception e) {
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
	public Invoice getEdiData(String InvoiceNumber) {
		Invoice bean = new Invoice();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_INVOICE_HDR, new Object[] { InvoiceNumber });
			for (Map row : rows) {

				bean.setInvoiceNo(convertNullString(String.valueOf(row.get("Invoice_no"))));
				bean.setInvoiceDate(convertNullString(String.valueOf(row.get("InvoiceDate"))));
				bean.setCustomerName(convertNullString(String.valueOf(row.get("customerName"))));
				bean.setPayerName(convertNullString(String.valueOf(row.get("payerName"))));
				bean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
				bean.setExchangeRate(Double.parseDouble((String.valueOf(row.get("Exchange_rate")))));
				bean.setTotalamount(Double.parseDouble((String.valueOf(row.get("Total")))));
				bean.setTotalLocalamount(Double.parseDouble((String.valueOf(row.get("AmtTotal")))));
				List<Invoice> dtlData = new ArrayList<Invoice>();
				String INVOICE_CONTAINER = "select INVOICE_NO,to_char(INVOICE_DT,'YYYYMMDD') InvoiceDate, AGENT, CUSTOMER,mlo_short_name as CUSTOMER_short_name, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
						+ " ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,pl.port_iso_code pol_iso,pd.port_iso_code pod_iso,to_char(SAILING_DT,'yyyy.mm.dd'),"
						+ " container_type from INV_CONTNER_EDI_dtl "
						+ "left join mlo_master on mlo_code=customer left join port_master pl on POL=pl.port_code left join port_master pd on POD=pd.port_code where invoice_no =?";
				List<Map<String, Object>> dtrows = jdbcTemplate.queryForList(INVOICE_CONTAINER, new Object[] { InvoiceNumber });
				for (Map dtrow : dtrows) {

					Invoice dtbean = new Invoice();
					bean.setPolIso(convertNullString(String.valueOf(dtrow.get("pol_iso"))));
					bean.setPodIso(convertNullString(String.valueOf(dtrow.get("pod_iso"))));
					dtbean.setQty(Double.parseDouble((String.valueOf(dtrow.get("QTY")))));
					dtbean.setRate(Double.parseDouble((String.valueOf(dtrow.get("UNIT_PRICE")))));
					List<Invoice> contData = new ArrayList<Invoice>();
					String CONTAINER_DETAILS = "select VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE), TYPE,"
							+ " CON_TYPE,WEIGHT from SLOT_CONT_EDI_DTLS " + " where VOYAGE_NO=? and mlo_code=? and pol=?  and pod=? and con_type=?";
					List<Map<String, Object>> controws = jdbcTemplate.queryForList(
							CONTAINER_DETAILS,
							new Object[] { dtrow.get("VOYAGE"), dtrow.get("CUSTOMER"), dtrow.get("pol"), dtrow.get("pod"),
									dtrow.get("container_type") });
					for (Map controw : controws) {
						Invoice contbean = new Invoice();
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
	public Invoice printInvoice(String invoiceNo, String compLoc) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Invoice listInvoice = jdbcTemplate.queryForObject(InvoiceQueryUtil.GetInvoiceAddresList, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<Invoice>(Invoice.class));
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
			listInvoice.setPayerId(agent);
			listInvoice.setAgentShortName(agentShortName(agent));
			listInvoice.setAgent(agentFullname(agent));

			printInvoice1(invoiceNo, listInvoice);
			getCompanyName(invoiceNo, listInvoice);
			System.out.println("Location " + listInvoice.getLocationName());
			System.out.println("Location " + listInvoice.getSlInvLocation());
			return listInvoice;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	private String agentShortName(String agent) {
		String payerName = "";
		try {
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);
			String sql = "select payer_short_name from payer_master where payer_code ='" + agent + "'";
			payerName = jdbctemplate.queryForObject(sql, String.class);
		} catch (Exception sqle) {
			// throw sqle;

		}
		return payerName;
	}

	@Override
	public BillOfLadingBean viewBL(Invoice invoice, String billtype) throws CustomException {
		String Billno = invoice.getBlno();
		BillOfLadingBean objbean = new BillOfLadingBean();
		String viewquery = null;
		try {
			JdbcTemplate objjdbctemplate = new JdbcTemplate(dataSource);
			viewquery = InvoiceQueryUtil.viewBL + " and l.loading_id = b.loading_no " + "and bl_no = '" + Billno + "'";

			objbean = objjdbctemplate.queryForObject(viewquery, new BeanPropertyRowMapper<BillOfLadingBean>(BillOfLadingBean.class));
			getShipperName(Billno, objbean);
			getNotifyPartyName(objbean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public List<Invoice> printInvoiceList(String invoiceNo) throws CustomException {
		String prevAccountHead = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceQueryUtil.GetInvoicePrintList, new Object[] { invoiceNo });
			List<Invoice> lInvoiceBean = new ArrayList();
			int count = 1;
			for (Map row : rows) {
				Invoice bean = new Invoice();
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

	private void getCompanyName(String invoiceNo, Invoice listInvoice) {
		try {
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);
			Invoice listInvoice1 = jdbctemplate.queryForObject(OffInvoiceQueryUtil.getCompanyAddres, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<Invoice>(Invoice.class));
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
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);
			String sql = "select company_name from vbusiness_associate where company_code ='" + agent + "'";
			payerName = jdbctemplate.queryForObject(sql, String.class);
		} catch (Exception sqle) {
			// throw sqle;

		}
		return payerName;
	}

	private void printInvoice1(String invoiceNo, Invoice listInvoice) {
		String blNo = "";
		try {
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);
			Invoice listInvoice1 = jdbctemplate.queryForObject(OffInvoiceQueryUtil.printInvoice, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<Invoice>(Invoice.class));
			listInvoice.setBlno(listInvoice1.getBlno());
			listInvoice.setVoyage(listInvoice1.getVoyage());
			listInvoice.setVessel(listInvoice1.getVessel());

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
			String sql1 = "SELECT TO_CHAR(l.SAILING_DT,'DD-MM-YYYY') FROM LOADING_SUMMARY l INNER JOIN BILL_OF_LADING_HDR bl ON l.LOADING_ID = bl.LOADING_NO WHERE (bl.BL_NO = '"
					+ blNo + "')";
			sailingDate = objtemplate.queryForObject(sql1, String.class);

		} catch (Exception sqle) {
			// throw sqle;

		}
		return sailingDate;
	}

	public String currencyInWords(double amount, String curr) {

		String return_str = "";
		// If the amount is zero then return string as 'zero'
		if (amount == 0) {
			return_str = "Zero";
		}
		double dupAmount = amount;
		long intAmount = (long) amount;
		int fils = 0;
		String str_amount = inWords(intAmount);
		String str_fils = inWords(fils);

		if (intAmount == 0) {

			if (fils == 0) {
				return_str = "Zero";
			} else {
				return_str = str_fils + "";
			}

		} else {
			if (fils == 0) {
				return_str = "(" + curr + str_amount + ")";
			} else {
				return_str = "(" + curr + str_amount + " and " + fils + "/100 only)";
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

	private void getNotifyPartyName(BillOfLadingBean objbean) {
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

	private void getShipperName(String billno, BillOfLadingBean ShippernameObj) {
		String shipperCode = "";
		try {
			JdbcTemplate objtemplate = new JdbcTemplate(dataSource);
			String sql = "select ba.MLO_NAME || ba.MLO_ADDRESS || ' TEL: ' || ba.MLO_OFF_TEL_NUM || ' FAX: ' || ba.MLO_FAX_NUM as Address from bill_of_lading_hdr b,mlo_master ba where b.shipper = ba.MLO_CODE and bl_no ='"
					+ billno + "'";
			shipperCode = objtemplate.queryForObject(sql, String.class);

			ShippernameObj.setAshipper(shipperCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<SlotMessageDtlBean> slotmessagedtlList(Invoice invoice, List<Invoice> searchList) throws CustomException {
		List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<SlotMessageDtlBean>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {
			JdbcTemplate objtemplate = new JdbcTemplate(dataSource);
			blNo = invoice.getBlno();
			LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

			voyage = invoice.getVoyage();
			String slotmsgquery = InvoiceQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol()
					+ "' and mlo_code='" + loadingSummaryContainerBean.getMlo() + "'";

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

				slotmsgquery = slotmsgquery + " and STACK_TYPE in ('" + stack + "') ";
			}

			objSlotdtllist = objtemplate.query(slotmsgquery + " and BILL_NO is null", new BeanPropertyRowMapper<SlotMessageDtlBean>(
					SlotMessageDtlBean.class));

			System.out.println("Cont dtl = " + slotmsgquery);

			if (objSlotdtllist.size() == 0) {
				slotmsgquery = slotmsgquery + " and BILL_NO = '" + blNo + "'";
				System.out.println("Cont dtl 1 = " + slotmsgquery);
				objSlotdtllist = objtemplate.query(slotmsgquery, new BeanPropertyRowMapper<SlotMessageDtlBean>(SlotMessageDtlBean.class));
			}

		} catch (Exception e) {
			e.printStackTrace();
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

	@Override
	public InvoiceBean getCompany() {
		InvoiceBean lCompanyBean = new InvoiceBean();

		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.query(OffInvoiceQueryUtil.companyName, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));

			lCompanyBean.setCompany(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lCompanyBean;
	}

	@Override
	public InvoiceBean getVessel() {
		InvoiceBean lVesselBean = new InvoiceBean();

		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.query(OffInvoiceQueryUtil.vessellistquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));

			lVesselBean.setVesselname(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lVesselBean;
	}

	@Override
	public InvoiceBean getVoyage(String vesselid) {
		InvoiceBean lVoyageList = new InvoiceBean();
		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(OffInvoiceQueryUtil.getVoyage, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class),
					new Object[] { vesselid });

			lVoyageList.setVoyageNo(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyage", e);
		}
		return lVoyageList;
	}

	@Override
	public InvoiceBean getVoyageService(String voyageNo) {
		InvoiceBean lVoyageService = new InvoiceBean();
		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();
		List<InvoiceBean> activityrows = new ArrayList<InvoiceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(OffInvoiceQueryUtil.servicequery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class),
					new Object[] { voyageNo });
			activityrows = jdbcTemplate.query(OffInvoiceQueryUtil.activityquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class),
					new Object[] { voyageNo });

			lVoyageService.setSectorName(rows);
			lVoyageService.setActivityName(activityrows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageService", e);
		}
		return lVoyageService;
	}

	@Override
	public InvoiceBean getPort(String voyageNo) {
		InvoiceBean lgetPort = new InvoiceBean();
		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(OffInvoiceQueryUtil.getPortLt, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class),
					new Object[] { voyageNo });

			lgetPort.setPort(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return lgetPort;
	}

	@Override
	public InvoiceBean getSlot(String voyageNo, String port) {
		InvoiceBean lSlotList = new InvoiceBean();
		String slotquery = "";
		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			slotquery = OffInvoiceQueryUtil.slotlistquery + " and voyage ='" + voyageNo + "'";
			rows = jdbcTemplate.query(slotquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));

			if (port.length() > 0) {
				slotquery = slotquery + " and pol='" + port + "'";
				rows = jdbcTemplate.query(slotquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
			}
			slotquery = slotquery + " order by mlo_name";
			rows = jdbcTemplate.query(slotquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));

			lSlotList.setSlotAc(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in mloList", e);
		}
		return lSlotList;
	}

	@Override
	public InvoiceBean getMlo(String voyageNo, String port, String slot) {
		InvoiceBean lMloList = new InvoiceBean();
		String mloquery = "";
		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			mloquery = OffInvoiceQueryUtil.mlolistquery + " and voyage ='" + voyageNo + "'";
			rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
			if (port.length() > 0) {
				mloquery = mloquery + " and pol='" + port + "'";
				rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
			}
			if (slot.length() > 0) {
				mloquery = mloquery + " and Slot_ac='" + slot + "'";
				rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
			}
			mloquery = mloquery + " and bl_no not in (select bl_no from singleinvoice_bl_dtl ) order by mlo_name";
			rows = jdbcTemplate.query(mloquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
			lMloList.setMloName(rows);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in mloList", e);
		}
		return lMloList;
	}

	@Override
	public InvoiceBean getBlno(String voyageNo, String port, String slot, String mlo) {
		InvoiceBean lblList = new InvoiceBean();
		String blnoquery = "";
		List<InvoiceBean> rows = new ArrayList<InvoiceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			blnoquery = OffInvoiceQueryUtil.getBlno + " voyage ='" + voyageNo + "'";

			if (port.length() > 0) {
				blnoquery = blnoquery + " and pol='" + port + "'";

			}
			if (slot.length() > 0) {
				blnoquery = blnoquery + " and Slot_ac='" + slot + "'";

			}
			if (mlo.length() > 0) {
				blnoquery = blnoquery + " and MLO='" + mlo + "'";

			}
			blnoquery = blnoquery + " and bl_no not in(select bl_no from singleinvoice_bl_dtl) order by BL_NO";
			rows = jdbcTemplate.query(blnoquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));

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
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.changeBlgetPort, new Object[] { blNo });

			for (Map row : rows) {
				InvoiceBean bean = new InvoiceBean();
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
	public InvoiceBean changeBlNogetPort(String blNo) {
		// List lchgBlNo = new ArrayList();
		InvoiceBean lchgBlNo = new InvoiceBean();
		String slot = "";
		String payer = "";
		String mlo = "";
		List<InvoiceBean> quotationNo = new ArrayList<InvoiceBean>();

		try {
			InvoiceBean bean = new InvoiceBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getPayerId, new Object[] { blNo });
			for (Map row : rows) {

				payer = (String) row.get("actual_payer");
				slot = (String) row.get("slot_ac");
				mlo = (String) row.get("mlo");

				bean.setActualPayer(payer);
				bean.setSlot(slot);
				bean.setMlo(mlo);
			}

			if ("BA1000".equals(trim(slot))) {
				String quotationquery = "select distinct QUOTATION_NO as id, QUOTATION_NO as text from VBL_QT_DTLS "
						+ "where BL_DATE  BETWEEN VALID_FROM AND " + "VALID_TILL AND bl_no='" + blNo + "' " + "and MLO_id = '" + payer + "'";
				quotationNo = jdbcTemplate.query(quotationquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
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
				quotationNo = jdbcTemplate.query(OffInvoiceQueryUtil.quotationquery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class),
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
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			InvoiceBean bean = new InvoiceBean();
			List<Map<String, Object>> rows;
			if ("BA1000".equals(trim(slot))) {
				rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.validTill, new Object[] { quotationNo, blNo });

			} else {
				rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.validTillNonSlot, new Object[] { quotationNo, blNo });
			}
			for (Map row : rows) {
				bean.setValidTill((String) row.get("TO_CHAR(valid_till,'DD-MM-YYYY')"));
				lchgQuoNo.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in validTill", e);
		}

		try {
			InvoiceBean bean = new InvoiceBean();
			List<Map<String, Object>> rows;
			rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getsailing_dt, new Object[] { blNo });
			for (Map row : rows) {
				sailing_dt = (String) row.get("TO_CHAR(SAILING_DT,'DD/MM/YYYY')");
				bean.setSailingDate(sailing_dt);
				lchgQuoNo.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in sailingDate", e);
		}

		try {
			InvoiceBean bean = new InvoiceBean();
			String mloId = null;
			String payerId = null;
			String remarks = "";
			List<Map<String, Object>> getExchgCur;
			List<Map<String, Object>> rows;
			rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.onChangeQuotation, new Object[] { quotationNo });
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

			getExchgCur = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getExchangeCurrency, new Object[] { payerId, sailing_dt });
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
	// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	// List<Map<String, Object>> getExchgCur;
	// getExchgCur =
	// jdbcTemplate.queryForList(OffInvoiceQueryUtil.getExchangeCurrency, new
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
			InvoiceBean bean = new InvoiceBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getPayer, new Object[] { payerValue });
			for (Map row : rows) {
				payerBean = (String) row.get("company_name");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getpayerId", e);
		}
		return payerBean;
	}

	@Override
	public InvoiceResultBean getTableHeading() {
		InvoiceResultBean containerHead = new InvoiceResultBean();
		List<InvoiceResultBean> rows = new ArrayList<InvoiceResultBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.query(OffInvoiceQueryUtil.getContainerType, new BeanPropertyRowMapper<InvoiceResultBean>(InvoiceResultBean.class));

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

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean slotflag = false;
		ArrayList surchargeList = new ArrayList();
		List<Map<String, Object>> surchargeLstrows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.surcharge, new Object[] { pol, pod, quotationNo });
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
		InvoiceBean bean = new InvoiceBean();

		String slotCheck = checkSlotAvail(blno);

		if (!"GREEN".equals(slotCheck)) {
			slotVariancemsg = "Invoice can not be generated with Fls Slot Variance for this Bill. ";
		}

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getDi20, new Object[] { blno });
		for (Map row : rows) {
			di20 = Integer.parseInt(row.get("DI20").toString());
			di40 = Integer.parseInt(row.get("DI40").toString());
			oog = (BigDecimal) row.get("OOG_SLOT_LOSS");
			mi20 = Integer.parseInt(row.get("mi20").toString());
			mi40 = Integer.parseInt(row.get("mi40").toString());
			flexi = Integer.parseInt(row.get("flexi").toString());
		}
		if (oog.compareTo(d20rate) >= 0) {

			List<Map<String, Object>> oogrow = jdbcTemplate.queryForList(OffInvoiceQueryUtil.fetchD20Rate, new Object[] { pol, pod, quotationNo });
			for (Map row : oogrow) {
				d20rate = (BigDecimal) row.get("rate");
				slotloss = (BigDecimal) row.get("nvl(slotloss,0)");
				slotflag = true;
			}

		}

		if (di20 > 0 || di40 > 0 || mi20 > 0 || mi40 > 0) {
			List<Map<String, Object>> imcorow = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getImco, new Object[] { quotationNo, quotationNo, pol,
					pod });
			for (Map row : imcorow) {
				flag = true;
			}

			if (pol.matches("DOH|UMQ|ICT|IQS") || pod.matches("DOH|UMQ|ICT|IQS")) {
				flagPort = true;
			}

			if (flagPort) {
				List<Map<String, Object>> flagportrow = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getImcoThc, new Object[] { quotationNo,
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
			List<Map<String, Object>> fleximcorow = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getflexiImco, new Object[] { quotationNo,
					quotationNo, pol, pod });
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
			InvoiceBean bean1 = null;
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
				bean1 = new InvoiceBean();

				bean1.setSurChrgId(surchargeList.get(i).toString());
				List<Map<String, Object>> surChargeName = jdbcTemplate.queryForList(OffInvoiceQueryUtil.surchargeName, new Object[] { surchargeList
						.get(i).toString() });
				Map<String, Object> containerQnty = jdbcTemplate.queryForMap(OffInvoiceQueryUtil.containerQtyChange, new Object[] { blno });

				Map<String, Object> lRate = jdbcTemplate.queryForMap(OffInvoiceQueryUtil.containerRateChange, new Object[] { quotationNo, pol, pod,
						surchargeList.get(i).toString() });

				List<Map<String, Object>> imcoContainerQnty = jdbcTemplate.queryForList(OffInvoiceQueryUtil.containerQtyChangeImco,
						new Object[] { blno });
				for (Map imcoQty : imcoContainerQnty) {
					quantity1 = (BigDecimal) imcoQty.get("di20");
					quantity2 = (BigDecimal) imcoQty.get("di40");
					quantity4 = (BigDecimal) imcoQty.get("mi20");
					quantity5 = (BigDecimal) imcoQty.get("mi40");
					quantity6 = (BigDecimal) imcoQty.get("flexi");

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
					quantitys = (BigDecimal) mapQty.getValue();
					// String rateKey = (String) mapRate.getKey();
					rates = (BigDecimal) mapRate.getValue();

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
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			InvoiceBean bean = new InvoiceBean();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.checkSlotAvail, new Object[] { blno });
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
	// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	// searchList =
	// jdbcTemplate.queryForList(OffInvoiceQueryUtil.getContainerDetails);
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
	// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	// try {
	// InvoiceBean bean = new InvoiceBean();
	// List<Map<String, Object>> rows;
	//
	// rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.surcharge, new
	// Object[]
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
	public void saveInvoice(InvoiceBean objInvoiceBean, double grandTotal, String userId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.onChangeQuotation,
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
			callGLHeader(objInvoiceBean, grandTotal, accountHead, mloId);
			insertInvoice1(objInvoiceBean);
			insertInvoice2(objInvoiceBean);
			insertInvoice3(objInvoiceBean);
			// insertSlotMsg(objInvoiceBean);

		} catch (SQLException e) {
			//LOGGER.error("Error in saveInvoice", e);
		}

	}

	private String getAccountHead(String mloCode) {
		String accountHead = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getAccount, new Object[] { mloCode });
			for (Map row : rows) {
				accountHead = (String) row.get("ACCT_HEAD_CODE");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in AccountHead", e);
		}
		return accountHead;
	}

	private void callGLHeader(InvoiceBean invoice, double grandTotal, String accountHead, String payer) throws SQLException {
		CallableStatement callableStmt = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		double total = invoice.getExchangeRate() * grandTotal;
		Connection connection = null;
		try {
			connection = jdbcTemplate.getDataSource().getConnection();
			callableStmt = connection.prepareCall("{call HEADER_GENERAL_LEDGER(?,?,?," + "?,?,?,?,?,?,?,to_date(?,'MM-DD-YYYY'),?,?,? )}");
			callableStmt.setString(1, "10080001");
			callableStmt.setString(2, "1008");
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
			callableStmt.executeUpdate();

		} catch (DataAccessException e) {
			//LOGGER.error("Error in callGeneralHeader", e);
		}finally {
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

	}

	private void insertInvoice(InvoiceBean invoice, String mloId, String payerId, double grandTotal, String userId) {
		double total = invoice.getExchangeRate() * grandTotal;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(
					OffInvoiceQueryUtil.addInvoice,
					new Object[] { trim(invoice.getInvoiceNo()), invoice.getValidInvcDate(), mloId, payerId, invoice.getCurrency(),
							invoice.getExchangeRate(), grandTotal, total, userId, invoice.getQuotationNo(), invoice.getCompanyCode(),
							invoice.getReason() });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}
	}

	private void insertInvoice1(InvoiceBean invoice) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(OffInvoiceQueryUtil.addInvoice1, new Object[] { trim(invoice.getInvoiceNo()), invoice.getValidInvcDate(),
					trim(invoice.getBlno()), invoice.getVoyageCode(), trim(invoice.getVesselid()) });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice1", e);
		}
	}

	private void insertInvoice2(InvoiceBean invoice) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(OffInvoiceQueryUtil.addInvoice4, new Object[] { trim(invoice.getInvoiceNo()) });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice2", e);
		}
	}

	private void insertInvoice3(InvoiceBean invoice) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(OffInvoiceQueryUtil.addInvoice5, new Object[] { trim(invoice.getQuotationNo()) });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice3", e);
		}
	}

	@Override
	public void insertSlotMsg(InvoiceBean objInvoiceBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			jdbcTemplate.update(OffInvoiceQueryUtil.addInvoice5, new Object[] { trim(objInvoiceBean.getQuotationNo()) });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice3", e);
		}
	}

	@Override
	public String invoiceNo(String location, String year) {
		InvoiceBean bean = new InvoiceBean();
		String invNo = null;
		String query = null;
		String appendstring = null;

		if (!"DU".equals(location.substring(0, 2).toUpperCase())) {
			appendstring = location.substring(0, 2).toUpperCase();

			int len = ("SI" + appendstring + Math.abs(Integer.parseInt(year.substring(2)))).length() + 1;

			query = "select 'SI" + appendstring + Math.abs(Integer.parseInt(year.substring(2))) + "' ";

			String generateInvoiceNoExceptDubai = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(invoice_no," + len + ")))+1)),1,4,2,4,3,4,4,4, length(to_char"
					+ "(max(to_number(substr(invoice_no," + len + ")))+1))),'0'),'0001') as invc " + "from singleinvoice_hdr	where invoice_no like ";

			query = query + generateInvoiceNoExceptDubai + "'SI" + appendstring + Math.abs(Integer.parseInt(year.substring(2))) + "%'";
		} else {
			int len = ("SI" + Math.abs(Integer.parseInt(year.substring(2)))).length() + 1;

			String generateInvoiceNo = "|| nvl(lpad(to_char(max(to_number(substr(" + "invoice_no," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(invoice_no," + len + ")))+1)),1,4,2,4,3,4,4,4, length(to_char"
					+ "(max(to_number(substr(invoice_no," + len + ")))+1))),'0'),'0001') as invc " + "from singleinvoice_hdr	where invoice_no like ";

			query = "select 'SI" + Math.abs(Integer.parseInt(year.substring(2))) + "' ";
			query = query + generateInvoiceNo + "'SI" + Math.abs(Integer.parseInt(year.substring(2))) + "%'";
		}

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {
				invNo = (String) row.get("invc");
			}
			bean.setInvoiceNo(invNo);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in InvoiceNo", e);
		}
		return invNo;
	}

	@Override
	public boolean checkBL(String blno) {
		InvoiceBean bean = new InvoiceBean();
		boolean checkBl = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.blCheck, new Object[] { blno });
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
	public void saveInvoice1(InvoiceBean invoiceList, InvoiceBean objInvoiceBean) {
		String surCode = invoiceList.getSurChrgId();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String surchargeNo = null;
		double total = objInvoiceBean.getExchangeRate() * invoiceList.getTotal();
		String quotationNo = objInvoiceBean.getQuotationNo();
		try {

			LinkedHashMap containerValues = new LinkedHashMap();
			Map container_List = jdbcTemplate.queryForMap(OffInvoiceQueryUtil.getContainerDetails, new Object[] { quotationNo, surCode });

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
			List<Map<String, Object>> surNum = jdbcTemplate.queryForList(OffInvoiceQueryUtil.surNo, new Object[] { surCode });
			for (Map row : surNum) {
				surchargeNo = row.get("sur_no").toString();
			}
			System.out.println("surchargeNo---------->" + surchargeNo);

			Set keys = containerValues.keySet();
			for (Object key : keys) {

				jdbcTemplate.update(
						OffInvoiceQueryUtil.addInvoice2,
						new Object[] { trim(objInvoiceBean.getInvoiceNo()), key, surCode,
								Integer.parseInt(invoiceList.getRateList().get(i).toString()),
								Float.parseFloat(invoiceList.getRateList().get(j).toString()) });

				i = i + 2;
				j = j + 2;

			}

			jdbcTemplate.update(OffInvoiceQueryUtil.addInvoice3,
					new Object[] { trim(objInvoiceBean.getInvoiceNo()), objInvoiceBean.getValidInvcDate(), invoiceList.getSlNo(), surchargeNo,
							objInvoiceBean.getExchangeRate(), invoiceList.getTotal(), total });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
	}

	@Override
	public List<InvoiceBean> getVesselList() throws Exception {
		List<InvoiceBean> vesselList = new ArrayList<InvoiceBean>();
		try {
			vesselList = jdbcTemplate.query(OffInvoiceQueryUtil.GET_VESSEL_LIST, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return vesselList;
	}

	@Override
	public List<InvoiceBean> getCustomerList() throws Exception {
		List<InvoiceBean> customerList = new ArrayList<InvoiceBean>();
		try {
			customerList = jdbcTemplate.query(OffInvoiceQueryUtil.GET_CUSTOMER_LIST, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in saveInvoice1", e);
		}
		return customerList;
	}

	public String getOffInvoiceQuery(String surchargeCode, String whrCondition) {
		String query = " select bl_no as blno,invoice_no as invoiceNo, to_char(invoice_dt,'dd/mm/yyyy')  as invoiceDate,customer,quotation_no as quotationNo,VOYAGE_ID as voyage,vessel,payer_name as payerName,mlo_name as mlo  from ( with BL as "
				+ "("
				+ " select BL_NO,VOYAGE_ID, D20,D40,D45,M20,M40,M45,OOG20, OOG40, R20, R40, RI20, RI40, FLEXI_20, FLEXI_40, IMCO_20,IMCO_40,DI20,DI40,MI20,MI40,oog_slot_loss "
				+ " from BILL_OF_LADING_HDR BIL, Loading_summary LS "
				+ " where BIL.LOADING_NO = LS.LOADING_ID "
				+ " ), "
				+ " I as "
				+ " ( "
				+ " select invoice_no, "
				+ " SUM( case  when CONTAINER_ID= 11 then QTY  else 0 end) I_D20 ,"
				+ "SUM( case  when CONTAINER_ID= 14 then QTY  else 0 end) I_D40 ,"
				+ "SUM( case  when CONTAINER_ID= 20 then QTY  else 0 end) I_D45 ,"
				+ "SUM( case  when CONTAINER_ID= 1 then QTY  else 0 end) I_M20 ,"
				+ "SUM( case  when CONTAINER_ID= 2 then QTY  else 0 end) I_M40 ,"
				+ "SUM( case  when CONTAINER_ID= 3 then QTY  else 0 end) I_M45 ,"
				+ "SUM( case  when CONTAINER_ID= 43 then QTY  else 0 end) I_OOG20 ,"
				+ "SUM( case  when CONTAINER_ID= 52 then QTY  else 0 end) I_OOG40 ,"
				+ "SUM( case  when CONTAINER_ID= 24 then QTY  else 0 end) I_R20 ,"
				+ "SUM( case  when CONTAINER_ID= 26 then QTY  else 0 end) I_R40 ,"
				+ "SUM( case  when CONTAINER_ID= 53 then QTY  else 0 end) I_RI20 ,"
				+ "SUM( case  when CONTAINER_ID= 54 then QTY  else 0 end) I_RI40,"
				+ "SUM( case  when CONTAINER_ID= 55 then QTY  else 0 end) I_FLEXI_20 ,"
				+ "SUM( case  when CONTAINER_ID= 56 then QTY  else 0 end) I_FLEXI_40 ,"
				+ "SUM( case  when CONTAINER_ID= 57 then QTY  else 0 end) I_IMCO_20 ,"
				+ "SUM( case  when CONTAINER_ID= 58 then QTY  else 0 end) I_IMCO_40 "
				+ " from invoice_con_dtl where SUR_ID ='"
				+ surchargeCode
				+ "'"
				+ " group by invoice_no "
				+ "),"
				+ " L as ( select BL_NO BIL_NO, INVOICE_NO INV_NO,voyage,VESSEL   from SINGLEINVOICE_BL_DTL )"
				+ " select BL.*, I.*, H.INVOICE_DT, H.CUSTOMER, c.mlo_name, H.AGENT,p.payer_name,  H.QUOTATION_NO,  H.SI_COMPANY_CODE,l.voyage,l.VESSEL "
				+ " from  BL join L on L.BIL_NO = BL.BL_NO  join I on L.INV_NO = I.INVOICE_NO "
				+ " join SINGLEINVOICE_HDR H on I.INVOICE_NO = H.INVOICE_NO   join mlo_master c on c.acct_head_code=H.customer "
				+ " join payer_master p on p.acct_head_code=H.AGENT " + whrCondition;

		return query;
	}

	@Override
	public List<InvoiceBean> searchInvoiceDtl(InvoiceBean invoiceBean) throws Exception {
		List<InvoiceBean> invoiceDtlList = new ArrayList<InvoiceBean>();
		try {
			String append = "";
			boolean isRankNeeded = false;
			int start = 0, end = 0;

			System.out.println("vesselid=" + invoiceBean.getVesselid());
			System.out.println("voyge=" + invoiceBean.getVoyageCode());
			System.out.println("cust=" + invoiceBean.getMloCode());
			System.out.println("invoice=" + invoiceBean.getInvoiceNo());
			System.out.println("quotation=" + invoiceBean.getQuationNo());
			System.out.println("from date=" + invoiceBean.getFromDate());
			System.out.println("to date=" + invoiceBean.getToDate());
			boolean ifCondtion = false;

			if (invoiceBean.getVesselid() != null && !invoiceBean.getVesselid().isEmpty()) {
				append += " and vessel='" + invoiceBean.getVesselid().trim() + "'";
				ifCondtion = true;
			}

			if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
				append += " and VOYAGE ='" + invoiceBean.getVoyageCode().trim() + "'";
				ifCondtion = true;
			}
			if (invoiceBean.getQuationNo() != null && !invoiceBean.getQuationNo().isEmpty()) {
				append += " and quotationno='" + invoiceBean.getQuationNo().trim() + "'";
				ifCondtion = true;
			}
			if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
				append += " and customer='" + invoiceBean.getMloCode().trim() + "'";
				ifCondtion = true;
			}
			if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
				append += " and invoiceno='" + invoiceBean.getInvoiceNo().trim() + "'";
				ifCondtion = true;
			}

			if (invoiceBean.getFromDate() != null && !invoiceBean.getFromDate().isEmpty()) {
				append += " and invoicedate>=to_date('" + invoiceBean.getFromDate().trim() + "','dd/mm/yyyy') ";
				ifCondtion = true;
			}

			if (invoiceBean.getToDate() != null && !invoiceBean.getToDate().isEmpty()) {
				append += " and invoicedate<=to_date('" + invoiceBean.getToDate().trim() + "','dd/mm/yyyy') ";
				ifCondtion = true;
			}

			System.out.println("where condition=" + append.trim());
			String whrCond = " ";// where invoiceno not
									// in('DIN161131','DIN161640')
			if (ifCondtion) {
				whrCond = " where " + append.trim().substring(3, append.trim().length());
			}
			String whrConditon = " where (D20!=I_D20) or (D40!=I_D40) or (D45!=I_D45) or (M20!=I_M20) or (M40!=I_M40) or (M45 !=I_M45) or (OOG20!=I_OOG20) or (OOG40!=I_OOG40) "
					+ " or (R20!=I_R20) or (R40!=I_R40) or (RI20!=I_RI20) or (RI40!=I_RI40) or (FLEXI_20!=I_FLEXI_20) or (FLEXI_40!=I_FLEXI_40) "
					+ " or (IMCO_20!=I_IMCO_20) or (IMCO_40!=I_IMCO_40) )";
			String whrConditionImcoDry = " where (DI20!=I_D20) or (DI40!=I_D40) )";
			String whrConditionImcoMty = " where (MI20!=I_M20) or (MI40!=I_M40) )";
			String whrConditionReefer = " where (R20!=I_R20) or (R40!=I_R40) )";
			String whrConditionReeferImco = " where (RI20!=I_RI20) or (RI40!=I_RI40) )";
			String whrConditionImco51 = " where (IMCO_20!=I_IMCO_20) or (IMCO_40!=I_IMCO_40) )";
			String whrConditionOOG = " where (oog_slot_loss!=I_D20) ) ";

			String finalQuery = "select * from (" + getOffInvoiceQuery("SC0001", whrConditon) + " union "
					+ getOffInvoiceQuery("SC0002", whrConditionImcoDry) + " union " + getOffInvoiceQuery("SC0021", whrConditionImcoMty) + " union "
					+ getOffInvoiceQuery("SC0003", whrConditionReefer) + " union " + getOffInvoiceQuery("SC0004", whrConditionReeferImco) + " union "
					+ getOffInvoiceQuery("SC0005", whrConditionImco51) + " union " + getOffInvoiceQuery("SC0006", whrConditionOOG) + " ) " + whrCond;
			System.out.println("queryFinal=" + finalQuery);

			invoiceDtlList = jdbcTemplate.query(finalQuery, new BeanPropertyRowMapper<InvoiceBean>(InvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}

	private String viewSplitcompanys(String companys) {

		String appendTokens = "";
		StringBuffer bufferTokens = new StringBuffer();
		// Split the string
		StringTokenizer tokens = new StringTokenizer(companys, ",");
		// compare strings
		String flag = null;

		while (tokens.hasMoreTokens()) {

			flag = tokens.nextToken();

			if (flag.equalsIgnoreCase("C0001")) {

				bufferTokens.append("'C0001',");

			}
			if (flag.equalsIgnoreCase("C0002")) {

				bufferTokens.append("'C0002',");

			}
			if (flag.equalsIgnoreCase("C0003")) {

				bufferTokens.append("'C0003',");

			}
			if (flag.equalsIgnoreCase("C0004")) {

				bufferTokens.append("'C0004',");

			}
			if (flag.equalsIgnoreCase("C0005")) {

				bufferTokens.append("'C0005',");

			}
			if (flag.equalsIgnoreCase("C0006")) {

				bufferTokens.append("'C0006',");

			}
		}

		appendTokens = bufferTokens.toString();
		int length = appendTokens.length();

		if (length > 0) {
			appendTokens = appendTokens.substring(0, length - 1);
		} else {
			appendTokens = "";
		}

		return appendTokens;

	}

	/*
	 * private String getcompanys(String userId, String formid) throws
	 * SQLException { String company = null; String splitcompanys = null; try {
	 * // "select company_wise from user_rights where user_id=? and form_id=?";
	 * PreparedStatement ps = connection.prepareStatement(companys);
	 * ps.setString(1, userId); ps.setString(2, formid); ResultSet rs =
	 * ps.executeQuery(); if (rs.next()) { company = rs.getString(1); } if
	 * (company != null) {
	 * 
	 * splitcompanys = viewSplitcompanys(company); } // connection closed //
	 * ps.close();//connection closed ps.close(); } catch (SQLException sqle) {
	 * throw sqle; } return splitcompanys; }
	 */

	private String fetchingActiveStatus(String userid) {
		String flag = null;
		try {
			flag = jdbcTemplate.queryForObject(OffInvoiceQueryUtil.userAccessStatus, new Object[] { userid }, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	private HashMap<String, String> fetchingInvoicedContainerMap() {
		HashMap<String, String> invcontmap = new HashMap<String, String>();

		try {
			String query = "select INVOICE_NO,MLO,VOYAGE,POL,POD,TOTCONT from INVOICED_CONTAINERS_TAB";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map<String, Object> row : rows) {
				String partydetails = (String) row.get("MLO") + "-" + (String) row.get("VOYAGE") + "-" + (String) row.get("POL") + "-"
						+ (String) row.get("POD");
				String containertotal = (String) row.get("TOTCONT");
				String valuepair = partydetails + "@" + containertotal;
				invcontmap.put((String) row.get("INVOICE_NO"), valuepair);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invcontmap;
	}

	private HashMap<String, String> fetchingSlotMsgContainerMap() {
		HashMap<String, String> slotcontmap = new HashMap<String, String>();
		try {
			String query = "SELECT MLO_CODE,VOYAGE,POL,POD,TOTSLOTCONT AS TOTSLOTCONT " + "FROM SLOT_TOTAL_FOR_INVSLOT_TAB ";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map<String, Object> row : rows) {
				String keydetails = (String) row.get("MLO_CODE") + "-" + (String) row.get("VOYAGE") + "-" + (String) row.get("POL") + "-"
						+ (String) row.get("POD");
				String value = (String) row.get("TOTSLOTCONT");
				slotcontmap.put(keydetails, value);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotcontmap;
	}

	public List<InvoiceBean> searchOffInvoiceDtl(InvoiceBean invoiceBean) throws Exception {
		List<InvoiceBean> invoiceDtlList = new ArrayList<InvoiceBean>();
		try {

			ArrayList invoiceList = new ArrayList();
			String vessel = null;
			String invoiceDt = null;
			int count = 0;
			String query = null;
			String dateContition = null;
			ArrayList invoiceList1 = new ArrayList();
			ArrayList invoiceListId = new ArrayList();
			ArrayList invoiceIdList = new ArrayList();
			ArrayList loadingIdList = new ArrayList();
			int start = 0, end = 0;
			boolean isRankNeeded = false;

			try {
				// HashMap invoicedContMap = fetchingInvoicedContainerMap();
				// HashMap slotContMap = fetchingSlotMsgContainerMap();
				// String activestatus = fetchingActiveStatus(userid);
				// String companycodes = getcompanys(userid, "F015");

				String append = "";
				String loadingid = "";
				System.out.println("before");
				/*
				 * invoiceListId=offInvoiceIDList();
				 * System.out.println("after"); loadingIdList=(ArrayList)
				 * invoiceListId.get(0); invoiceIdList=(ArrayList)
				 * invoiceListId.get(1);
				 */

				String fromDate =
				/*
				 * invoice.getFmDay() + "/" + (invoice.getFmMonth() + 1) + "/" +
				 * invoice.getFmYear(); String toDate = invoice.getToDay() + "/"
				 * + (invoice.getToMonth() + 1) + "/" + invoice.getToYear();
				 * System.out.println("Start=" + start);
				 * System.out.println("End=" + end);
				 * 
				 * append = ""; invoiceNo=invoiceIdList.get(i).toString();
				 * loadingid=loadingIdList.get(i).toString();
				 * 
				 * if (!"select".equals(invoice.getSearchVessel())) { append =
				 * append + " and ibd.vessel ='" + invoice.getSearchVessel() +
				 * "'"; }
				 * 
				 * if (!"select".equals(invoice.getSearchVoyage())) { append =
				 * append + " and ibd.voyage ='" + invoice.getSearchVoyage() +
				 * "'"; }
				 * 
				 * if ((!"".equals(invoice.getSearchMloCode())) &&
				 * (!"null".equals(invoice.getSearchMloCode())) &&
				 * (invoice.getSearchMloCode() != null) &&
				 * (!"".equals(invoice.getSearchMloName())) &&
				 * (!"null".equals(invoice.getSearchMloName())) &&
				 * (invoice.getSearchMloName() != null)) { append = append +
				 * " and sih.CUSTOMER='" + invoice.getSearchMloCode() + "'"; }
				 * 
				 * //abbas-code-for- search with Quotation
				 * 
				 * if ((!"".equals(invoice.getSearchQuoteNo())) &&
				 * (!"null".equals(invoice.getSearchQuoteNo())) &&
				 * (invoice.getSearchQuoteNo() != null)) { append = append +
				 * " and sih.QUOTATION_NO='" + invoice.getSearchQuoteNo() + "'";
				 * } //abbas-code-end
				 * 
				 * if ((!"".equals(invoiceNo)) && (!"null".equals(invoiceNo)) &&
				 * (invoiceNo != null)) { append = append +
				 * " and sih.invoice_no like '" + trim(invoiceNo).toUpperCase()
				 * + "%'"; }
				 * 
				 * 
				 * if (invoice.getFmDay() != 0 && invoice.getToDay() != 0) {
				 * dateContition =
				 * " and to_date(sih.INVOICE_DT,'dd-mm-yy') between to_date('" +
				 * fromDate + "','dd-mm-yy') and to_date('" + toDate +
				 * "','dd-mm-yy')"; } else if (invoice.getFmDay() != 0) {
				 * dateContition =
				 * " and to_date(sih.INVOICE_DT,'dd-mm-yy')=to_date('" +
				 * fromDate + "','dd-mm-yy')"; } else if (invoice.getToDay() !=
				 * 0) { dateContition =
				 * " and to_date(sih.INVOICE_DT,'dd-mm-yy')=to_date('" + toDate
				 * + "','dd-mm-yy')"; } else { dateContition = ""; }
				 */
				// dateContition=dateContition+" order by sih.created_dt desc";
				append = append + dateContition;
				System.out.println("where condition=" + append);
				System.out.println("date conditon=" + dateContition);

				String Q = "select * from (select LOADING_ID,INVOICE_NO,to_char(invoice_dt,'DD-MM-YYYY') AS invoice_dt,vessel_name,voyage from ("
						+ "select t1.LOADING_ID,t1.INVOICE_NO,TO_date(t1.invoice_dt,'DD-MM-YY') as invoice_dt, t1.vessel_name, t1.voyage,rownum as r  from "
						+ "(";

				String Q1 = "select * from ("
						+ " select distinct(lct.LOADING_ID),icd.INVOICE_NO,TO_date(ibd.invoice_dt,'DD-MM-YY') as invoice_dt, v.vessel_name, ibd.voyage  from singleinvoice_hdr sih,invoice_con_dtl icd,singleinvoice_bl_dtl ibd,bill_of_lading_hdr blh,view_loading_container_type lct,vessel_master v  "
						+ " where icd.INVOICE_NO=ibd.INVOICE_NO and ibd.vessel = v.vessel_code and sih.invoice_no = ibd.invoice_no "
						+ append
						+ " and ibd.BL_NO =blh.BL_NO and BLH.LOADING_NO =lct.LOADING_ID and lct.QUANTITY>0 and lct.CONTAINER_TYPE_ID  not in(select icd1.CONTAINER_ID from invoice_con_dtl icd1 where icd1.invoice_no=icd.INVOICE_NO )"
						+ " order by invoice_dt desc ) union ";
				System.out.println("Query1=" + Q);

				String Q2 = " select * from ("
						+ "select distinct(lct.LOADING_ID),icd.INVOICE_NO,TO_date(ibd.invoice_dt,'DD-MM-YY') as invoice_dt, v.vessel_name, ibd.voyage from singleinvoice_hdr sih,invoice_con_dtl icd,singleinvoice_bl_dtl ibd,bill_of_lading_hdr blh,("
						+ " SELECT con as QTY,LOADING_ID,case when container_type='DI20' then '11' when container_type='DI40' then '14' when container_type='MI20' then '1' when container_type='MI40'  then '2' when container_type='FLEXI_20' then '11' when container_type='FLEXI_40' then '11' end as CONTAINER_TYPE_ID"
						+ " FROM ( SELECT * FROM loading_summary"
						+ " UNPIVOT (con FOR container_type IN (DI20,DI40,MI20, MI40, FLEXI_20,FLEXI_40)) "
						+ ") where con>0) lct,vessel_master v "
						+ " where icd.INVOICE_NO=ibd.INVOICE_NO and ibd.vessel = v.vessel_code and sih.invoice_no = ibd.invoice_no "
						+ append
						+ " and ibd.BL_NO =blh.BL_NO and BLH.LOADING_NO =lct.LOADING_ID and lct.CONTAINER_TYPE_ID  in(select icd1.CONTAINER_ID from invoice_con_dtl icd1 where icd1.invoice_no=icd.INVOICE_NO and icd1.CONTAINER_ID=icd.CONTAINER_ID )"
						+ " and ((select count(icd2.CONTAINER_ID) from invoice_con_dtl icd2 where icd2.invoice_no=icd.INVOICE_NO and icd2.CONTAINER_ID=icd.CONTAINER_ID)<2)"
						+ " order by invoice_dt desc ) union ";

				System.out.println("Query2=" + Q1);

				String Q3 = " select * from ("
						+ "select distinct(lct.LOADING_ID),icd.INVOICE_NO,TO_date(ibd.invoice_dt,'DD-MM-YY') as invoice_dt, v.vessel_name, ibd.voyage from singleinvoice_hdr sih,invoice_con_dtl icd,singleinvoice_bl_dtl ibd,bill_of_lading_hdr blh,("
						+ "SELECT con as QTY,LOADING_ID,'11' as CONTAINER_TYPE_ID" + " FROM (" + "SELECT * FROM loading_summary "
						+ " UNPIVOT (con FOR container_type IN (FLEXI_20,FLEXI_40))" + ") where con>0" + ") lct,vessel_master v "
						+ " where icd.INVOICE_NO=ibd.INVOICE_NO and ibd.vessel = v.vessel_code and sih.invoice_no = ibd.invoice_no "
						+ append
						+ " and ibd.BL_NO =blh.BL_NO and BLH.LOADING_NO =lct.LOADING_ID and lct.CONTAINER_TYPE_ID  in(select icd1.CONTAINER_ID from invoice_con_dtl icd1 where icd1.invoice_no=icd.INVOICE_NO and icd1.CONTAINER_ID=icd.CONTAINER_ID )"
						+ " and (("
						+ " (select count(icd2.CONTAINER_ID) from invoice_con_dtl icd2 where icd2.invoice_no=icd.INVOICE_NO and icd2.CONTAINER_ID=icd.CONTAINER_ID)<2"
						+ " and (select count(*) from loading_summary lo where lo.loading_id=lct.LOADING_ID and DI20>0)>0) or ("
						+ "("
						+ "(select count(icd2.CONTAINER_ID) from invoice_con_dtl icd2 where icd2.invoice_no=icd.INVOICE_NO and icd2.CONTAINER_ID=icd.CONTAINER_ID)<2"
						+ "and (select count(*) from view_loading_container_type lc where lc.loading_id=lct.LOADING_ID and lc.CONTAINER_TYPE_ID='11')>0"
						+ ")"
						+ ")"
						+ " or "
						+ "("
						+ "("
						+ "(select count(icd2.CONTAINER_ID) from invoice_con_dtl icd2 where icd2.invoice_no=icd.INVOICE_NO and icd2.CONTAINER_ID=icd.CONTAINER_ID)<3"
						+ " and (select count(*) from view_loading_container_type lc where lc.loading_id=lct.LOADING_ID and lc.CONTAINER_TYPE_ID='11')>0"
						+ " and (select count(*) from loading_summary lo where lo.loading_id=lct.LOADING_ID and DI20>0)>0"
						+ ")"
						+ ")"
						+ ") order by invoice_dt asc )"

						+ "union  select * from (select distinct(lct.LOADING_ID),icd.INVOICE_NO,"
						+ "TO_date(ibd.invoice_dt,'DD-MM-YY') as invoice_dt, v.vessel_name, ibd.voyage "
						+ "from singleinvoice_hdr sih,invoice_con_dtl icd,singleinvoice_bl_dtl ibd, "
						+ "bill_of_lading_hdr blh, view_loading_container_type lct,vessel_master v  "
						+ "where icd.INVOICE_NO=ibd.INVOICE_NO and ibd.vessel = v.vessel_code "
						+ "and sih.invoice_no = ibd.invoice_no  and ibd.BL_NO =blh.BL_NO and "
						+ "BLH.LOADING_NO =lct.LOADING_ID "
						+ "and lct.CONTAINER_TYPE_ID in ('53','54') and lct.QUANTITY > 0 "
						+ "and lct.CONTAINER_TYPE_ID  in (select icd1.CONTAINER_ID from invoice_con_dtl icd1 "
						+ "where icd1.invoice_no=icd.INVOICE_NO and icd1.CONTAINER_ID=icd.CONTAINER_ID ) and "
						+ "((select count(icd2.CONTAINER_ID) from invoice_con_dtl icd2 where "
						+ " icd2.invoice_no=icd.INVOICE_NO and  "
						+ "icd2.CONTAINER_ID=icd.CONTAINER_ID and icd2.SUR_ID = 'SC0002' ) = 0)  "
						+ "order by invoice_dt desc ) "

						+ "union  select * from (select distinct(lct.LOADING_ID),icd.INVOICE_NO,"
						+ "TO_date(ibd.invoice_dt,'DD-MM-YY') as invoice_dt, v.vessel_name, ibd.voyage "
						+ "from singleinvoice_hdr sih,invoice_con_dtl icd,singleinvoice_bl_dtl ibd, "
						+ "bill_of_lading_hdr blh, "
						+ "( SELECT con as QTY,LOADING_ID,case when container_type='OOG_SLOT_LOSS' then '43' "
						+ " end as CONTAINER_TYPE_ID FROM  ( SELECT * FROM loading_summary UNPIVOT "
						+ "(con FOR container_type IN (OOG_SLOT_LOSS)) ) where con>0)  lct, "
						+ "vessel_master v  where icd.INVOICE_NO=ibd.INVOICE_NO and ibd.vessel = v.vessel_code  "
						+ "and sih.invoice_no = ibd.invoice_no  and ibd.BL_NO =blh.BL_NO and "
						+ "BLH.LOADING_NO =lct.LOADING_ID  and lct.CONTAINER_TYPE_ID  in "
						+ "(select icd1.CONTAINER_ID from invoice_con_dtl icd1  where "
						+ "icd1.invoice_no=icd.INVOICE_NO and icd1.CONTAINER_ID=icd.CONTAINER_ID ) and  "
						+ "((select count(icd2.CONTAINER_ID) from invoice_con_dtl icd2 where "
						+ " icd2.invoice_no=icd.INVOICE_NO and  icd2.CONTAINER_ID=icd.CONTAINER_ID and icd2.SUR_ID = 'SC0003' ) = 0)  order by invoice_dt desc ) ";

				String qLast = "   ) t1 )  order by rownum desc)  ";
				if (isRankNeeded == true) {
					qLast += "where  TO_CHAR(to_date(invoice_dt,'dd-mm-yyyy'),'yyyy') > 2013 "
							+ " and invoice_no not in (select distinct INVOICE_NO from  invoice_con_dtl where  SUR_ID in ('SC0002','SC0003')) "
							+ " and rownum >" + start + " and rownum<" + end + " ";
				} else {
					// code added by paragon team for off invoice 25-03-2014
					// qLast+="where rownum >"+0+" and rownum<"+30+" ";
					// code ended
				}

				String countQ = "select count(*) from ("
						+ "select t1.LOADING_ID,t1.INVOICE_NO,TO_date(t1.invoice_dt,'DD-MM-YY') as invoice_dt, t1.vessel_name, t1.voyage,rownum as r  from "
						+ "(";

				String countqLast = "   ) t1 )";

				String queryFinal = Q + Q1 + Q2 + Q3 + qLast;
				String countQueryFinal = countQ + Q1 + Q2 + Q3 + countqLast;

				System.out.println("queryFinal=" + queryFinal);
				Connection connection = null;
				PreparedStatement pst1 = connection.prepareStatement(countQueryFinal);
				ResultSet rs1 = pst1.executeQuery();
				while (rs1.next()) {
					count = rs1.getInt(1);
				}

				PreparedStatement pst = connection.prepareStatement(queryFinal);
				/*
				 * pst.setInt(1, start); pst.setInt(2, end);
				 */
				ResultSet rs = pst.executeQuery();

				while (rs.next()) {

					Invoice invoice1 = new Invoice();
					String loadingno = rs.getString(1);
					String invoiceno = rs.getString(2);
					invoice1.setInvoiceNo(rs.getString(2));

					/*
					 * invoice1.setInvoiceDate(rs.getString(3));
					 * invoice1.setVesselId(rs.getString(4));
					 * invoice1.setVoyageId(rs.getString(5));
					 * 
					 * String voyagewithdir = getVoyage(invoiceno);
					 * 
					 * invoice1.setVoyageIdwithdir(voyagewithdir);
					 * 
					 * invoice1.setLoadingId(loadingno);
					 * 
					 * if (invoicedContMap.get(invoiceno) != null) {
					 * 
					 * String val = (String) invoicedContMap.get(invoiceno);
					 * String values[] = val.split("@");
					 * 
					 * invoice1.setInvContainerCount(values[1]); if
					 * (slotContMap.get(values[0]) != null) {
					 * invoice1.setSlotContainerCount((String)
					 * slotContMap.get(values[0])); } else {
					 * invoice1.setSlotContainerCount("0"); }
					 * 
					 * } else { invoice1.setInvContainerCount("0");
					 * invoice1.setSlotContainerCount("0"); }
					 */

					/*
					 * if (invoice1 .getInvContainerCount()
					 * .equals(invoice1.getSlotContainerCount())) {
					 * invoice1.setDifferenceFlag("Green"); } else {
					 * invoice1.setDifferenceFlag("Red"); }
					 * 
					 * String email = null;
					 * 
					 * email = getMloemailid(invoice1.getInvoiceNo());
					 * 
					 * // System.out.println("====" + email); if
					 * ("".equals(email)) {
					 * 
					 * invoice1.setDifferenceFlag1("Blue");
					 * //System.out.println("Blue");
					 * 
					 * } else { invoice1.setDifferenceFlag1("Green");
					 * //System.out.println("Green"); }
					 */
					// invoice1.setInvContainerCount("0");
					// invoice1.setSlotContainerCount("0");
					invoiceList.add(invoice1);

				}

				rs.close();
				pst.close();
				rs1.close();
				pst1.close();

				invoiceList1.add(invoiceList);
				invoiceList1.add(new Integer(count));

			} catch (SQLException sqle) {
				throw sqle;

			}
			return invoiceList1;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}

	@Override
	public String getattachedformat(String invoice) throws CustomException {
		String format = "";

		try {

			format = jdbcTemplate.queryForObject(OffInvoiceQueryUtil.FILEFORMAT, new Object[] { invoice }, String.class);

		} catch (DataAccessException sqle) {
			throw sqle;

		}

		return format;
	}

	@Override
	public String getUserMailId(String userId, String selection) throws CustomException {
		try {

			if (selection.equalsIgnoreCase("user"))
				userId = jdbcTemplate.queryForObject(OffInvoiceQueryUtil.GETUSERMAILID, new Object[] { userId }, String.class);
			if (selection.equalsIgnoreCase("payer"))
				userId = jdbcTemplate.queryForObject(OffInvoiceQueryUtil.GETPAYERMAILID, new Object[] { userId }, String.class);

		} catch (DataAccessException e) {
			throw e;
		}

		return userId;
	}

	@Override
	public List<InvoiceServiceTAX> printInvoicetaxList(String invoiceNo) {

		List<InvoiceServiceTAX> invoiceList = new ArrayList<InvoiceServiceTAX>();

		try {
			invoiceList = jdbcTemplate.query(OffInvoiceQueryUtil.PRINTINVOICETAXLIST, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<InvoiceServiceTAX>(InvoiceServiceTAX.class));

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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.BLLISTCHECK, new Object[] { payerid });
			if (!rows.isEmpty())
				chk_bl_related = true;
		} catch (DataAccessException sqle) {
			throw sqle;

		}
		return chk_bl_related;
	}

	@Override
	public List<SlotMessageDtlBean> getslotmsghdr(String voyage, String customer, List<Invoice> searchList) {

		List<SlotMessageDtlBean> invoiceList = new ArrayList<SlotMessageDtlBean>();

		Iterator it = searchList.iterator();
		String query = null;

		while (it.hasNext()) {
			Invoice invoice = (Invoice) it.next();
			query = OffInvoiceQueryUtil.SLOTMSG_HDR + "  voyage_no='" + voyage + "' and pol='" + invoice.getPol() + "'" + " and pod='"
					+ invoice.getPod() + "' and mlo_code='" + customer + "'" + " and (port_sequence ='" + invoice.getPortSeq()
					+ "' or port_sequence ='-')";

			try {
				invoiceList = jdbcTemplate.query(query, new BeanPropertyRowMapper<SlotMessageDtlBean>(SlotMessageDtlBean.class));

			} catch (DataAccessException sqle) {
				throw sqle;

			}

		}

		return invoiceList;
	}

	@Override
	public Invoice delete(String invoiceNo) {
		String voucherNo = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.getVoucherNoOnDelete, new Object[] { invoiceNo });
			for (Map row : rows) {
				voucherNo = (String) row.get("voucher_no");
			}

			if (voucherNo == null) {
				jdbcTemplate.update(OffInvoiceQueryUtil.deleteInvoice2, new Object[] { invoiceNo });
				jdbcTemplate.update(OffInvoiceQueryUtil.deleteInvoice3, new Object[] { invoiceNo });
				jdbcTemplate.update(OffInvoiceQueryUtil.deleteInvoice1, new Object[] { invoiceNo });
				jdbcTemplate.update(OffInvoiceQueryUtil.deleteInvoice, new Object[] { invoiceNo });
				jdbcTemplate.update(OffInvoiceQueryUtil.deleteGLEntry, new Object[] { invoiceNo });
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return null;

	}

	@Override
	public Invoice getBippleEDI(String InvoiceNumber) {
		Invoice bean = new Invoice();
		try {

			String INVOICE_CONTAINER = "select INVOICE_NO,to_char(INVOICE_DT,'yymmddhhMM') InvoiceDate, AGENT, CUSTOMER,mlo_short_name as CUSTOMER_short_name, CURRENCY,QUOTATION_NO, ACCOUNT_CODE, "
					+ " ACCT_HEAD_NAME, QTY, UNIT_PRICE, LOCAL_AMT, USD_AMT,BL_NO, VOYAGE, POL, POD,to_char(SAILING_DT,'yyyy.mm.dd'),"
					+ " container_type from INV_CONTNER_EDI_dtl " + "left join mlo_master on mlo_code=customer where invoice_no =?";

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
				List<Invoice> dtlData = new ArrayList<Invoice>();
				String CONTAINER_DETAILS = "select VOYAGE_NO,MLO_CODE, POL, POD, POL_ISO,POD_ISO, CONTAINER_NO, SLOT_SIZE, upper(CONTR_TYPE), TYPE,"
						+ " CON_TYPE,WEIGHT from SLOT_CONT_EDI_DTLS " + " where VOYAGE_NO=? and mlo_code=? and pol=?  and pod=? and CON_TYPE=?";
				List<Map<String, Object>> dtrows = jdbcTemplate.queryForList(CONTAINER_DETAILS, new Object[] { row.get("VOYAGE"),
						row.get("CUSTOMER"), row.get("pol"), row.get("pod"), row.get("container_type") });
				for (Map dtrow : dtrows) {
					Invoice dtbean = new Invoice();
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
	public List<Invoice> printInvoiceListNew(String invoiceNo) throws CustomException {
		String prevAccountHead = "";
		String quotNo = "";
		String billNo = "";
		String pol = "";
		String pod = "";
		int quantity = 0;
		float rate = 0;
		float exrate = 0;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Invoice> lInvoiceBean = new ArrayList();

			List<Map<String, Object>> rowsObj = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_INVOICE_VIEW_DTL, new Object[] { invoiceNo });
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

				Invoice bean = new Invoice();
				bean.setSurName(surchargeName(surchargeList.get(i).toString()));

				for (int j = 0; j < containerIdList.size(); j++) {

					quantity = 0;
					rate = 0;

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_INVOICE_RATE_QTY, invoiceNo, containerIdList
							.get(j).toString(), surchargeList.get(i).toString());

					for (Map<String, Object> row : rows) {
						if (row.get("RATE") != null)
							rate = Float.parseFloat(row.get("RATE").toString());
						if (row.get("QTY") != null)
							quantity = Integer.parseInt(row.get("QTY").toString());

						System.out.println("NEW RATE = " + rate + " - " + quantity);
					}

					if (containerNameList.get(j).toString().equals("M20")) {
						bean.setM20(quantity);
						//bean.setM20rate(rate);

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

					total = quantity * rate;
					System.out.println("total=" + total);

					if (containerNameList.get(j).toString().matches("M20|M40|M45")) {
						mtQty = mtQty + quantity;
						mtAmt = mtAmt + total;
					} else if (containerNameList.get(j).toString().matches("D20|D40|D45")) {
						ldnQty = ldnQty + quantity;
						ldnAmt = ldnAmt + total;
					}

					tot = tot + total;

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

	public int setMissedQty(String invoiceNo, String containerTypeId, String charegeCode) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_INVOICE_RATE_QTY, invoiceNo, containerTypeId, charegeCode);
		int quantity = 0;
		float rate = 0;
		float exrate = 0;
		if (rows.size() > 0) {
			for (Map<String, Object> row : rows) {
				if (row.get("RATE") != null)
					rate = Float.parseFloat(row.get("RATE").toString());
				if (row.get("QTY") != null)
					quantity = Integer.parseInt(row.get("QTY").toString());

			}
		}
		return quantity;

	}

	@Override
	public List<Invoice> getMissingContainerList(String invoiceNo) throws CustomException {

		String prevAccountHead = "";
		String quotNo = "";
		String billNo = "";
		String pol = "";
		String pod = "";
		int quantity = 0;
		float rate = 0;
		float exrate = 0;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Invoice> lInvoiceBean = new ArrayList();

			List<Map<String, Object>> rowsObj = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_INVOICE_VIEW_DTL, new Object[] { invoiceNo });
			for (Map row1 : rowsObj) {

				quotNo = (String) row1.get("QUOTATION_NO");
				billNo = (String) row1.get("BL_NO");
				pol = (String) row1.get("pol");
				pod = (String) row1.get("pod");

				if (row1.get("fpod") != null)
					pod = (String) row1.get("fpod");

				exrate = Float.parseFloat(row1.get("EXCHANGE_RATE").toString());
			}

			String surchargeList[] = { "SC0001", "SC0002", "SC0021", "SC0003", "SC0004", "SC0032", "SC0006", "SC0005" };
			// ArrayList container_List = containerList();
			// ArrayList containerIdList = (ArrayList) container_List.get(0);
			// ArrayList containerNameList = (ArrayList) container_List.get(1);

			boolean moreThanOneCharges = false;
			String charegeCode = "SC0001";
			System.out.println("Off invoice ********************");
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_MISSED_LOADING_CONT_LIST, billNo);
			float total = 0;
			float tot = 0;
			int mtQty = 0;
			int ldnQty = 0;
			float mtAmt = 0;
			float ldnAmt = 0;
			boolean ifMissedCont = false;
			String surchargeName = "";

			for (Map<String, Object> row1 : rows1) {
				ifMissedCont = false;
				surchargeName = "";
				quantity = 0;
				rate = 0;
				moreThanOneCharges = false;
				Invoice bean = new Invoice();
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_SURCHARGE_NAME, charegeCode);
				for (Map<String, Object> row2 : rows2) {
					surchargeName = String.valueOf(row2.get("SUR_SHORT_NAME"));
				}

				int m20Qty = Integer.parseInt(row1.get("M20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "1", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setM20(lm20Qty);
					//bean.setM20rate(rate);
					bean.setM20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setM20(0);
					//bean.setM20rate(rate);
					bean.setM20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				m20Qty = Integer.parseInt(row1.get("M40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "2", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setM40(lm20Qty);
					//bean.setM40rate(rate);
					bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setM40(0);
					bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("M45").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "3", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setM40(lm20Qty);
					bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setM40(0);
					bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("D20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "11", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setD20(lm20Qty);
					//bean.setD20rate(rate);
					bean.setD20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setD20(0);
					//bean.setD20rate(rate);
					bean.setD20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				m20Qty = Integer.parseInt(row1.get("D40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "14", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setD40(lm20Qty);
					bean.setD40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setD40(0);
					//bean.setD40rate(rate);
					bean.setD40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("D45").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "20", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setD45(lm20Qty);
					//bean.setD45rate(rate);
					bean.setD45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setD45(0);
					//bean.setD45rate(rate);
					bean.setD45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("R20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "24", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setR20(lm20Qty);
					//bean.setR20rate(rate);
					bean.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					
				} else {
					bean.setR20(0);
					//bean.setR20rate(rate);
					bean.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				m20Qty = Integer.parseInt(row1.get("R40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "26", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setR40(lm20Qty);
					//bean.setR40rate(rate);
					bean.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					
				} else {
					bean.setR40(0);
					//bean.setR40rate(rate);
					bean.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				m20Qty = Integer.parseInt(row1.get("OOG20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "43", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setOog20(lm20Qty);
					//bean.setOog20rate(rate);
					bean.setOog20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setOog20(0);
					bean.setOog20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("OOG40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "52", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setOog40(lm20Qty);
					bean.setOog40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setOog40(0);
					bean.setOog40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("RI20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "53", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setrI20(lm20Qty);
					//bean.setrI20rate(rate);
					bean.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setrI20(0);
					bean.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("RI40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "54", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setrI40(lm20Qty);
					bean.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setrI40(0);
					bean.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				m20Qty = Integer.parseInt(row1.get("FLEXI_20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "55", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setFlexi20(lm20Qty);
					//bean.setFlexi20rate(rate);
					bean.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setFlexi20(0);
					//bean.setFlexi20rate(rate);
					bean.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("FLEXI_40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "56", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setFlexi40(lm20Qty);
					//bean.setFlexi40rate(rate);
					bean.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setFlexi40(0);
					//bean.setFlexi40rate(rate);
					bean.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("IMCO_20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "57", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setIm5120(lm20Qty);
					//bean.setIm5120rate(rate);
					bean.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setIm5120(0);
					//bean.setIm5120rate(rate);
					bean.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("IMCO_40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "58", "SC0001");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean.setIm5140(lm20Qty);
					//bean.setIm5140rate(rate);
					bean.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean.setIm5140(0);
					//bean.setIm5140rate(rate);
					bean.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					
				}
				bean.setSurName("OF");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean);
				}
				Invoice bean2 = new Invoice();
				moreThanOneCharges = false;
				m20Qty = Integer.parseInt(row1.get("OOG_SLOT_LOSS").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "11", "SC0006");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean2.setOogSl(lm20Qty);
					bean2.setOogSlrate(BigDecimal.valueOf(rate));
				} else {
					bean2.setOogSl(0);
					bean2.setOogSlrate(BigDecimal.valueOf(rate));
				}
				bean2.setSurName("OUT OF GUAGE CHARGES");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean2);
				}

				Invoice bean1 = new Invoice();
				moreThanOneCharges = false;
				m20Qty = Integer.parseInt(row1.get("DI20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "11", "SC0002");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean1.setD20(lm20Qty);
					//bean1.setD20rate(rate);
				} else {
					bean1.setD20(0);
					//bean1.setD20rate(rate);
				}

				m20Qty = Integer.parseInt(row1.get("DI40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "14", "SC0002");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean1.setD20(lm20Qty);
					//bean1.setD20rate(rate);
				} else {
					bean1.setD20(0);
					//bean1.setD20rate(rate);
				}
				bean1.setSurName("IMCO");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean1);
				}

				Invoice bean3 = new Invoice();
				moreThanOneCharges = false;
				m20Qty = Integer.parseInt(row1.get("MI20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "1", "SC0021");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean3.setM20(lm20Qty);
					//bean3.setM20rate(rate);
				} else {
					bean3.setM20(0);
					//bean3.setM20rate(rate);
				}

				m20Qty = Integer.parseInt(row1.get("MI40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "2", "SC0021");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean3.setM40(lm20Qty);
					//bean3.setM40rate(rate);
					bean3.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean3.setM40(0);
					//bean3.setM40rate(rate);
					bean3.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				bean3.setSurName("MTY MONITORING FEE");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean3);
				}

				Invoice bean4 = new Invoice();
				moreThanOneCharges = false;
				m20Qty = Integer.parseInt(row1.get("FLEXI_20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "55", "SC0032");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean4.setFlexi20(lm20Qty);
				//	bean4.setFlexi20rate(rate);
					bean4.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean4.setFlexi20(0);
					//bean4.setFlexi20rate(rate);
					bean4.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("FLEXI_40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "56", "SC0032");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean4.setFlexi40(lm20Qty);
					//bean4.setFlexi40rate(rate);
					bean4.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean4.setFlexi40(0);
					//bean4.setFlexi40rate(rate);
					bean4.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				bean4.setSurName("FLEXI SURCHARGE");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean4);
				}

				Invoice bean5 = new Invoice();
				moreThanOneCharges = false;
				m20Qty = Integer.parseInt(row1.get("IMCO_20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "57", "SC0005");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean5.setIm5120(lm20Qty);
					//bean5.setIm5120rate(rate);
					bean5.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean5.setIm5120(0);
					//bean5.setIm5120rate(rate);
					bean5.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("IMCO_40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "58", "SC0005");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean5.setIm5140(lm20Qty);
					//bean5.setIm5140rate(rate);
					bean5.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean5.setIm5140(0);
					//bean5.setIm5140rate(rate);
					bean5.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				bean5.setSurName("IMCO 5.1 SURCHARGE");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean5);
				}

				Invoice bean6 = new Invoice();
				moreThanOneCharges = false;
				m20Qty = Integer.parseInt(row1.get("R20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "24", "SC0003");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean6.setR20(lm20Qty);
					//bean6.setR20rate(rate);
					bean6.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean3.setR20(0);
					//bean6.setR20rate(rate);
					bean6.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("R40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "26", "SC0003");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean6.setR40(lm20Qty);
					//bean6.setR40rate(rate);
					bean6.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean6.setR40(0);
					//bean6.setR40rate(rate);
					bean6.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				bean6.setSurName("REEFER SURCHARGE");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean6);
				}

				Invoice bean7 = new Invoice();
				moreThanOneCharges = false;
				m20Qty = Integer.parseInt(row1.get("RI20").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "53", "SC0004");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean7.setrI20(lm20Qty);
					//bean7.setrI20rate(rate);
					bean7.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean3.setrI20(0);
					//bean7.setrI20rate(rate);
					bean7.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}

				m20Qty = Integer.parseInt(row1.get("RI40").toString());
				if (m20Qty > 0) {
					int lm20Qty = m20Qty - setMissedQty(invoiceNo, "54", "SC0004");
					if (lm20Qty > 0) {
						moreThanOneCharges = true;
					}
					bean7.setrI40(lm20Qty);
					//bean7.setrI40rate(rate);
					bean7.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				} else {
					bean7.setrI40(0);
					//bean7.setrI40rate(rate);
					bean7.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
				}
				bean7.setSurName("REEFER IMCO SURCHARGE");
				if (moreThanOneCharges) {
					lInvoiceBean.add(bean7);
				}

			}
			/*
			 * bean.setMtQty(mtQty); bean.setMtAmt(fractionTruncating(mtAmt));
			 * 
			 * bean.setLdnQty(ldnQty);
			 * bean.setLdnAmt(fractionTruncating(ldnAmt));
			 * 
			 * bean.setTotQty(mtQty + ldnQty);
			 * bean.setTotalAmt(fractionTruncating(tot));
			 * bean.setTotalLocalAmt(fractionTruncating(tot * exrate));
			 */

			return lInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public Invoice printInvoiceNew(String invoiceNo, String compLoc) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Invoice listInvoice = jdbcTemplate.queryForObject(OffInvoiceQueryUtil.GetInvoiceAddresListNew, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<Invoice>(Invoice.class));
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

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_INVOICE_SURCHARGE, invoiceNo);

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("SUR_ID").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	private String surchargeName(String surId) {
		String surName = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OffInvoiceQueryUtil.GET_SURCHARGE_NAME, surId);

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
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
	public String checkPayerForIndiaBankDetails(String invoice) {
		String paymentCountry = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceQueryUtil.IndiadubaiRelatedpayer, new Object[] { invoice });
			if (rows.size() > 0) {
				for (Map<String, Object> rowValues : rows) {
					paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
				}
			}

			System.out.println("******** :" + paymentCountry);
			if (paymentCountry == null || paymentCountry.isEmpty() || "null".equalsIgnoreCase(paymentCountry)) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceQueryUtil.getPayerPaymentCenter, new Object[] { invoice });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
						System.out.println("===" + paymentCountry);
					}
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	/* End */

	@Override
	public String check_payer_For_India_Bank_Details(String invoiceNo) {
		return null;
	}
}