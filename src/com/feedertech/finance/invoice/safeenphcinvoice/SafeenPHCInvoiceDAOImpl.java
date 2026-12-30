package com.feedertech.finance.invoice.safeenphcinvoice;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceOutandInBound;
import com.feedertech.finance.phcinvoice.PHCInvoiceQueryUtilNew;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryQueryUtil;

/**
 * This class Dispatches the user's action according to the DAO, it perform only
 * get,add,update,delete and so on.
 * 
 * @author raghavan
 * @version 1.0
 * @revision 12-June-2015; Created
 */
@Repository
public class SafeenPHCInvoiceDAOImpl implements SafeenPHCInvoiceDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PHCInvoiceNewDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	DecimalFormat df = new DecimalFormat("#.##");

	@Override
	public List<SafeenPHCInvoiceBean> getAcctHeadComboList() {
		List<SafeenPHCInvoiceBean> alPayerList = new ArrayList<>();
		try {
			alPayerList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.sGetAcctHeadDropDown, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return alPayerList;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getInvoiceNoList(String sAcctHeadCode) {
		List<SafeenPHCInvoiceBean> PHCInvoiceList = new ArrayList<>();
		SafeenPHCInvoiceBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.sGetInvoiceNumber, new Object[] { sAcctHeadCode, sAcctHeadCode, sAcctHeadCode });

			for (Map<String, Object> row : rows) {
				bean = new SafeenPHCInvoiceBean();

				bean.setId((String) row.get("invoiceNo"));
				bean.setText((String) row.get("invoiceNo"));
				bean.setInvoiceNo((String) row.get("invoiceNo"));
				bean.setInvoiceDate((String) row.get("invoiceDate"));
				bean.setCurrencyCode((String) row.get("currencyCode"));
				double exgRate = (((BigDecimal) row.get("exgRate")).doubleValue());
				bean.setExgRate(exgRate);

				PHCInvoiceList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;
	}

	@Override
	public List<CommonUtilityBean> getVoyageList() {
		List<CommonUtilityBean> PHCInvoiceList = new ArrayList<>();
		try {
			PHCInvoiceList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_VOYAGE_LIST, new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getPHCInvoiceList(int limit, int offset, String formCode, String userId) {
		List<SafeenPHCInvoiceBean> alPHCInvoiceList = new ArrayList<>();
		SafeenPHCInvoiceBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.sGetPHCInvoiceListNew);//sGetPHCInvoiceList

			for (Map<String, Object> row : rows) {
				bean = new SafeenPHCInvoiceBean();
				bean.setPHCInvoiceCode((String) row.get("invoice_no"));
				bean.setPHCInvoiceDate((String) row.get("invoice_dt"));

				bean.setVesselName((String) row.get("vessel_name"));
				bean.setVoyage((String) row.get("voyage"));

				bean.setAccountName((String) row.get("payer"));
				bean.setMloName((String) row.get("mlo_name"));

				bean.setBlNo((String) row.get("blNo"));
				
				bean.setPol((String) row.get("pol"));
				bean.setPod((String) row.get("pod"));
				
				bean.setIsLast((String) row.get("isLast"));



				alPHCInvoiceList.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alPHCInvoiceList;
	}

	/**
	 * save credit note data with detail table
	 * *****************************************************
	 */
	@SuppressWarnings("unused")
	@Override
	public List<SafeenPHCInvoiceBean> savePHCInvoiceData(SafeenPHCInvoiceBean objPHCInvoiceBean, String userId) {
		List<SafeenPHCInvoiceBean> alPHCInvoiceList = new ArrayList<>();
		String pyrCode = "", custCode = "";
		try {
//		     String linkcompany=jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.voyage_company,new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);

			String PHCInvoiceNo = getPHCInvoiceNo("C0032",objPHCInvoiceBean);
			objPHCInvoiceBean.setInvoiceNo(PHCInvoiceNo);

			String PHCInvoiceDate = objPHCInvoiceBean.getInvoiceDate();
			String customerCode = objPHCInvoiceBean.getCustomerCode();
			String acctHeadCode = objPHCInvoiceBean.getAccountName();
			String invoiceNo = objPHCInvoiceBean.getInvoiceNo();
			String invoiceDt = objPHCInvoiceBean.getInvoiceDate();
			String currencyCode = objPHCInvoiceBean.getCurrencyCode();
			String blNo = objPHCInvoiceBean.getBlNo();
			String leg = objPHCInvoiceBean.getFlag();
			String pol = objPHCInvoiceBean.getPol();
			String pod = objPHCInvoiceBean.getPod();
			String vessel = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.sGetVesselId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String sector = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.sGetSectorId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String voyage = objPHCInvoiceBean.getVoyage();
			double exchangeRate = objPHCInvoiceBean.getExchangeRate();
			String narration = objPHCInvoiceBean.getNarration();
			String tableName = pol.equals("PSA") ? "outbound_tans_local_dtl" : "inbound_tans_local_dtl";

			String flag = "N";
			String TSFlag = "";

			List<Map<String, Object>> pyrRows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getCustAcct, new Object[] { customerCode });
			for (Map<String, Object> row1 : pyrRows) {
				custCode = (String) row1.get("ACCT_HEAD_CODE");
			}

			List<Map<String, Object>> custRows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getPyrAcct, new Object[] { acctHeadCode });
			for (Map<String, Object> row2 : custRows) {
				pyrCode = (String) row2.get("ACCT_HEAD_CODE");
			}

			System.out.println("blNo = " + blNo + " Cust = " + custCode + "pyrCode = " + pyrCode);

			if (!"".equals(objPHCInvoiceBean.getPot()) && objPHCInvoiceBean.getPot() != null) {
				flag = "Y";
				TSFlag = "Y";
			}

			if (pyrCode != null && custCode != null && !("").equals(pyrCode) && !("").equals(custCode)) {

				String loadingId = null;
				if (leg.trim().equals("2")) {
					List<Map<String, Object>> loadingIdRows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.get2ndLegLoadingIdForBl, new Object[] { blNo });
					for (Map<String, Object> row : loadingIdRows) {
						loadingId = (String) row.get("LOADING_ID");
					}
					if (loadingIdRows.size() == 0) {
						List<Map<String, Object>> loadingIdRows1 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.get3rdLegLoadingIdForBl, new Object[] { blNo });
						for (Map<String, Object> row : loadingIdRows1) {
							loadingId = (String) row.get("LOADING_ID");
						}
					}
				}

				int iblDtl = jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.addphcblInvoice, new Object[] { PHCInvoiceNo, PHCInvoiceDate, blNo, voyage, vessel, blNo, flag, TSFlag,
						custCode, pyrCode, leg, pol, pod, loadingId });

				int iHdr = jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.savePHCInvoiceData, new Object[] { PHCInvoiceNo, PHCInvoiceDate, custCode, pyrCode, currencyCode,
						exchangeRate, objPHCInvoiceBean.getTotalBCAmount(), objPHCInvoiceBean.getTotalTCAmount(), userId, "C0032",objPHCInvoiceBean.getQuotationNo(),"M"});

				if (iHdr > 0) {
					callGLHeader(objPHCInvoiceBean, (float) objPHCInvoiceBean.getTotalBCAmount(), "C0032", pyrCode);
					savePHCInvoiceDetail(objPHCInvoiceBean, PHCInvoiceNo, jdbcTemplate, currencyCode, exchangeRate);
				}
				System.out.println("IN savePHCInvoiceData PHC_INVOICE_NO::::::::::::::::::::::" + PHCInvoiceNo);
				//jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { objPHCInvoiceBean.getVoyage(), vessel, PHCInvoiceNo });
				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { objPHCInvoiceBean.getVoyage(), vessel, pol, pod, sector, PHCInvoiceNo });

				objPHCInvoiceBean.setPHCInvoiceCode(PHCInvoiceNo);
				alPHCInvoiceList.add(objPHCInvoiceBean);

				List<Map<String, Object>> checkExistRecords = null;
				if (CommonExcelUtils.convertStringToInt(leg) > 1) {
					checkExistRecords = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.GET_OUT_IN_DETAILS_loading(tableName), new Object[] { loadingId });
				} else {
					checkExistRecords = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.GET_OUT_IN_DETAILS(tableName), new Object[] { blNo });
				}
				System.out.println("IN savePHCInvoiceData PHC_INVOICE_NO::::::::::::::::::::::" + PHCInvoiceNo+"existRecords"+checkExistRecords);
				if (checkExistRecords.size() > 0) {
					for (Map<String, Object> rowval : checkExistRecords) {
						int id = CommonExcelUtils.convertStringToInt(String.valueOf(rowval.get("id")));
						jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo + "-M", id });
						System.out.println("IN savePHCInvoiceData PHC_INVOICE_NO,inb/out" + PHCInvoiceNo+"existRecords"+checkExistRecords+"ID"+id);
					}

				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save invoice!", e);
		}

		return alPHCInvoiceList;
	}

	public static String returnEmptyForNull(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null")) {
			return "";
		} else {
			return s1;
		}
	}

	private void savePHCInvoiceDetail(SafeenPHCInvoiceBean objPHCInvoiceBean, String PHCInvoiceNo, JdbcTemplate jdbcTemplate, String currencyCode, double exchangeRate) {
		try {
			String fee_acct_head = "";
			String fee_type = "";
			String surcharge_id = "";
			String surchargeCode = "";
			String acchead = "";
			double sum_local = 0.0;
			double sum_usd = 0.0;
			System.out.println("Inside savePHCInvoiceDetail.....");
			List<SafeenPHCInvoiceDetailBean> crTableData = objPHCInvoiceBean.getCredittables();
			int index = 1;
			for (SafeenPHCInvoiceDetailBean objPHCInvoiceDetailBean : crTableData) {
				String service = objPHCInvoiceDetailBean.getService();

				sum_local += objPHCInvoiceDetailBean.getTcamount();
				sum_usd += objPHCInvoiceDetailBean.getBcamount();
				acchead = objPHCInvoiceDetailBean.getCrdtlAccountHead();

				if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT SINGAPORE")) {
					surchargeCode = "SC0010";
				} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT UMQ")) {
					surchargeCode = "SC0014";
				} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT ASSALUYEH")) {
					surchargeCode = "";
				} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("RECOVERABLE CHARGES")) {
					surchargeCode = "SC0088";
				}

				if (service.equals("LOCAL")) {
					service = "L";
				} else {
					service = "T";
				}

				if (objPHCInvoiceDetailBean.getTcamount() > 0) {

					jdbcTemplate.update(
							SafeenPHCInvoiceQueryUtil.addphcInvoicecontdtl,
							new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getConType(), Integer.parseInt(objPHCInvoiceDetailBean.getNoOfCon()),
									objPHCInvoiceDetailBean.getConRate(), service, index, surchargeCode, objPHCInvoiceDetailBean.getBcamount() });

				}

				index++;

			}

			jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.savePHCInvoiceDetailData,
					new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), 1, acchead, objPHCInvoiceBean.getExchangeRate(), sum_usd, sum_local });

			if (!"".equals(objPHCInvoiceBean.getFeeType()) && objPHCInvoiceBean.getFeeType() != null) {
				/*
				 * if ("BL RELATED FEE".equals(objPHCInvoiceBean.getFeeType()))
				 * { fee_acct_head = "40050002"; fee_type = "B"; surcharge_id =
				 * "SC0035"; } else if
				 * ("DOCUMENTATION FEE".equals(objPHCInvoiceBean.getFeeType()))
				 * { fee_acct_head = "40050004"; fee_type = "D"; surcharge_id =
				 * "SC0036"; }
				 */
				fee_acct_head = "40050004";
				fee_type = "D";
				surcharge_id = "SC0036";

				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.savePHCInvoiceDetailData1, new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), 2, fee_acct_head,
						objPHCInvoiceBean.getExchangeRate(), objPHCInvoiceBean.getTotalBCFee(), objPHCInvoiceBean.getTotalTCFee() });

				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.addphcInvoice_fee_dtl, new Object[] { PHCInvoiceNo, fee_type, Integer.parseInt(objPHCInvoiceBean.getNoOfBill()),
						objPHCInvoiceBean.getFeeRate(), surcharge_id, objPHCInvoiceBean.getTotalBCFee(), objPHCInvoiceBean.getTotalTCFee() });

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
	}

	@SuppressWarnings("unused")
	@Override
	public SafeenPHCInvoiceBean getPHCInvoiceForView(String phcInvoiceNo) {
		String leg = "";
		SafeenPHCInvoiceBean bean = new SafeenPHCInvoiceBean();
		SafeenPHCInvoiceBean legBean = new SafeenPHCInvoiceBean();

		List<SafeenPHCInvoiceDetailBean> phcinvQtyList = new ArrayList<>();
		List<SafeenPHCInvoiceDetailBean> detailList = new ArrayList<>();
		List<SafeenPHCInvoiceDetailBean> odDetailList = new ArrayList<>();
		List<SafeenPHCInvoiceDetailBean> slotMsgList = new ArrayList<>();

		double totalbc = 0, totaltc = 0;
		try {

			bean = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_PHC_Invoice_VIEW_DATA, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
					SafeenPHCInvoiceBean.class));

			if (CommonUtil.returnEmptyForNull(bean.getFeeType()).equalsIgnoreCase("B")) {
				bean.setFeeType("BL RELATED FEE");
			} else if (CommonUtil.returnEmptyForNull(bean.getFeeType()).equalsIgnoreCase("D")) {
				bean.setFeeType("DOCUMENTATION FEE / BL FEE");
			} else {
				bean.setFeeType("");
			}

			List<SafeenPHCInvoiceBean> blList = new ArrayList<>();
			blList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.getBLList, new Object[] { bean.getVoyage(), bean.getPol(), bean.getCustomerCode(), bean.getVoyage(), bean.getPol(),
					bean.getCustomerCode() }, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));

			phcinvQtyList = getPHCInvQtyDtlForView(phcInvoiceNo, bean);
			detailList = getPHCInvoiceDtlForView(phcInvoiceNo, bean);
			odDetailList = getPHCInvoiceOpenDoorDtlForView(phcInvoiceNo, bean);

			bean.setPhcInvQtyDescList(phcinvQtyList);
			bean.setCredittables((ArrayList<SafeenPHCInvoiceDetailBean>) detailList);
			bean.setDoorOpenTable((ArrayList<SafeenPHCInvoiceDetailBean>) odDetailList);
			
			slotMsgList = getPHCInvoiceSlotMessageDtl(phcInvoiceNo,bean.getPol());
			if (slotMsgList.isEmpty()) {
				try {
					leg = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_LEG_FOR_INVOICE, new Object[] { phcInvoiceNo }, String.class);
				} catch (EmptyResultDataAccessException em) {
				}
				if (CommonExcelUtils.convertStringToInt(leg) > 1) {
					legBean = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_2ND_LEG_VOYAGE_DTLS_WITH_BL_NO, new Object[] { bean.getBlNo() },
							new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));

					slotMsgList = getPHCInvoiceSlotMessageDtlForView(phcInvoiceNo, legBean, CommonExcelUtils.convertStringToInt(leg));
				} else {
					slotMsgList = getPHCInvoiceSlotMessageDtlForView(phcInvoiceNo, bean, CommonExcelUtils.convertStringToInt(leg));
				}
			}
			
			bean.setSlotMsgList(slotMsgList);
			for (SafeenPHCInvoiceDetailBean noteBean : phcinvQtyList) {
				totaltc = totaltc + noteBean.getTcamount();
				totalbc = totalbc + noteBean.getBcamount();
			}

			double totalTcRoundOff = (double) Math.round(totaltc * 100) / 100;
			double totalBcRoundOff = (double) Math.round(totalbc * 100) / 100;
			bean.setTcamountWords(currencyInWords(totaltc, "Amount(" + bean.getCurrencyCode() + ")"));
			bean.setBcamountWords(currencyInWords(totalbc, "Amount(" + bean.getCompanyCurrency() + ")"));
			bean.setTotalbc(totalBcRoundOff);
			bean.setTotaltc(totalTcRoundOff);

			// Get Shipment
			List<Map<String, Object>> rowsShipment = jdbcTemplate.queryForList(PHCInvoiceQueryUtilNew.GET_SHIPMENT_TERMS, new Object[] { bean.getBlNo() });
			if (!rowsShipment.isEmpty()) {
				for (Map<String, Object> rowsVal : rowsShipment) {
					bean.setShipment(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rowsVal.get("shipment"))));
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get the PHC Invoice Records!", e);
		}

		return bean;
	}

	private List<SafeenPHCInvoiceDetailBean> getPHCInvoiceDtlForView(String phcInvoiceNo, SafeenPHCInvoiceBean bean) {
		List<SafeenPHCInvoiceDetailBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_PHC_INVOICE_DETAIL_VIEW_NEW, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
					SafeenPHCInvoiceDetailBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get the PHC Invoice Dtl Records!", e);
		}

		return dtlList;
	}
	
	private List<SafeenPHCInvoiceDetailBean> getPHCInvoiceOpenDoorDtlForView(String phcInvoiceNo, SafeenPHCInvoiceBean bean) {
		List<SafeenPHCInvoiceDetailBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_PHC_INVOICE_OD_DETAIL_VIEW_NEW, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
					SafeenPHCInvoiceDetailBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get the PHC Invoice DO Records!", e);
		}

		return dtlList;
	}

	private List<SafeenPHCInvoiceDetailBean> getPHCInvQtyDtlForView(String phcInvoiceNo, SafeenPHCInvoiceBean bean) {
		List<SafeenPHCInvoiceDetailBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_PHC_INVOICE_QTY_DESC, new Object[] {bean.getPayerCurrency(), phcInvoiceNo }, new BeanPropertyRowMapper<>(
					SafeenPHCInvoiceDetailBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get the PHC Invoice Dtl Records!", e);
		}

		return dtlList;
	}

	private List<SafeenPHCInvoiceDetailBean> getPHCInvoiceSlotMessageDtlForView(String phcInvoiceNo, SafeenPHCInvoiceBean bean, int leg) {
		List<SafeenPHCInvoiceDetailBean> dtlList = new ArrayList<>();
		try {

			if (leg > 1) {
				dtlList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_PHC_INVOICE_SLOT_MESSAGE_LIST,
						new Object[] { bean.getVoyage(), bean.getPol(), bean.getPod(), bean.getMlo() }, new BeanPropertyRowMapper<>(
								SafeenPHCInvoiceDetailBean.class));
			} else {
				dtlList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_PHC_INVOICE_SLOT_MESSAGE_LIST1,
						new Object[] { bean.getVoyage(), bean.getPol(), bean.getPod(), bean.getMlo() }, new BeanPropertyRowMapper<>(
								SafeenPHCInvoiceDetailBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in  Get the PHC Invoice Slot Message Records!", e);
		}

		return dtlList;
	}
	
	private List<SafeenPHCInvoiceDetailBean> getPHCInvoiceSlotMessageDtl(String phcInvoiceNo,String pol) {
		List<SafeenPHCInvoiceDetailBean> dtlList = new ArrayList<>();
		try {
			System.out.println(SafeenPHCInvoiceQueryUtil.GET_IN_OUT_BOUND_CONTAINER_DETAILS(pol, phcInvoiceNo));
			dtlList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_IN_OUT_BOUND_CONTAINER_DETAILS(pol, phcInvoiceNo),
					 new BeanPropertyRowMapper<>(
							SafeenPHCInvoiceDetailBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in  Get the PHC Invoice Slot Message Records!", e);
		}

		return dtlList;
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

	@SuppressWarnings("unused")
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

	@Override
	public SafeenPHCInvoiceBean getVesselVoyageDetail(String invoiceNumber) {
		SafeenPHCInvoiceBean bean = new SafeenPHCInvoiceBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.selectVoyageVesselByInvoice, new Object[] { invoiceNumber, invoiceNumber, invoiceNumber }, new

			BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getBlList(SafeenPHCFilterBean objPHCInvoiceBean) {
		List<SafeenPHCInvoiceBean> blList = new ArrayList<>();
		try {

			blList = jdbcTemplate.query(
					SafeenPHCInvoiceQueryUtil.getBLList,
					new Object[] { objPHCInvoiceBean.getVoyage(), objPHCInvoiceBean.getPol(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getVoyage(),
							objPHCInvoiceBean.getPol(), objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return blList;
	}

	@Override
	public ArrayList getActivityList(String voyageId) throws CustomException {

		ArrayList activityList = new ArrayList();
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.sectorActivity, voyageId);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.companyCode);
			if (rows.size() > 0 || rows1.size() > 0) {
				for (Map<String, Object> row : rows) {
					activityList.add(row.get("sectorname").toString());
					activityList.add(row.get("vessel_optr").toString());

				}

				for (Map<String, Object> row : rows1) {
					activityList.add(row.get("location").toString());
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return activityList;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getPayerList(SafeenPHCFilterBean objPHCInvoiceBean) {
		List<SafeenPHCInvoiceBean> blList = new ArrayList<>();
		try {

			blList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.getPayerList, new Object[] { objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(
					SafeenPHCInvoiceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return blList;
	}

	@Override
	public String getPHCRate(SafeenPHCInvoiceDetailBean objPHCInvoiceDetailBean) {

		String rate = "0";
		String service = objPHCInvoiceDetailBean.getService();

		try {

			if (service.equals("LOCAL")) {
				service = "L";
			} else {
				service = "T";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getPHCRate, new Object[] { objPHCInvoiceDetailBean.getConType(), service,
					objPHCInvoiceDetailBean.getPortCode() });
			for (Map<String, Object> row : rows) {
				rate = row.get("rate").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return rate;
	}

	@Override
	public SafeenPHCInvoiceBean getFeeRate(SafeenPHCInvoiceBean objPHCInvoiceBean) {

		String rate = "";
		try {
			String fee_type = "", fee_amount = "", fee_account_head = "", location = "C0003";

			if ("PSA".equals(objPHCInvoiceBean.getPol())) {
				fee_type = "BILL_FEE";
				fee_amount = "BILL_AMOUNT";
				fee_account_head = "BL RELATED FEE";
			} else if ("PSA".equals(objPHCInvoiceBean.getPod())) {
				fee_type = "DC_FEE";
				fee_amount = "DC_AMOUNT";
				fee_account_head = "DOCUMENTATION FEE";
			} else {
				fee_type = "";
				fee_amount = "";
			}
			String query_FEE = "";
			if (!"".equals(fee_type) && !"".equals(fee_amount)) {

				query_FEE = "select " + fee_type + " as type," + fee_amount + " as rate from PAYER_BL_DOC_FEE where payer_code='" + objPHCInvoiceBean.getAccountName()
						+ "' and location_id='" + location + "' and " + fee_type + "='Y'";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query_FEE);
				for (Map<String, Object> row : rows) {
					rate = row.get("rate").toString();
					objPHCInvoiceBean.setFeeRate(Double.parseDouble(rate));
					objPHCInvoiceBean.setFeeType(fee_account_head);
				}
			}

			/*
			 * blCompanyCode =
			 * jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil
			 * .GET_BL_COMPANY_CODE, new Object[] { objPHCInvoiceBean.getBlNo()
			 * }, String.class);
			 * System.out.println("BL_COMPANY_CODE:::::::"+blCompanyCode);
			 * if(blCompanyCode.equalsIgnoreCase("C0032")){ //Dubai
			 * List<Map<String, Object>> rows3 =
			 * jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil
			 * .GET_SLOT_STATUS_DXB, new Object[] { objPHCInvoiceBean.getBlNo()
			 * }); for (Map row3 : rows3) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); }
			 * 
			 * if(objPHCInvoiceBean.getSlotStatus().equalsIgnoreCase("N")){
			 * List<Map<String, Object>> rowSG =
			 * jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil
			 * .GET_SLOT_STATUS_DXB_WITHOUT_CONDITON, new Object[] {
			 * objPHCInvoiceBean.getBlNo() }); for (Map row3 : rowSG) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); } }
			 * 
			 * }else if(blCompanyCode.equalsIgnoreCase("C0003")){
			 * List<Map<String, Object>> rows3 =
			 * jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil
			 * .GET_SLOT_STATUS_SG, new Object[] { objPHCInvoiceBean.getBlNo()
			 * }); for (Map row3 : rows3) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); }
			 * 
			 * if(objPHCInvoiceBean.getSlotStatus().equalsIgnoreCase("N")){
			 * List<Map<String, Object>> rowSG =
			 * jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil
			 * .GET_SLOT_STATUS_SG_WITHOUT_CONDITON, new Object[] {
			 * objPHCInvoiceBean.getBlNo() }); for (Map row3 : rowSG) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); } }
			 * 
			 * }else{ List<Map<String, Object>> rows3 =
			 * jdbcTemplate.queryForList
			 * (SafeenPHCInvoiceQueryUtil.GET_SLOT_STATUS_SG, new Object[] {
			 * objPHCInvoiceBean.getBlNo() }); for (Map row3 : rows3) {
			 * 
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); }
			 * 
			 * }
			 */

			Map<String, Object> mapObject = jdbcTemplate.queryForMap(SafeenPHCInvoiceQueryUtil.getLoadingIdStack, new Object[] { objPHCInvoiceBean.getBlNo() });
			String stack = CommonExcelUtils.checkEmptyString(String.valueOf(mapObject.get("stack_type")));
			String loadingId = CommonExcelUtils.checkEmptyString(String.valueOf(mapObject.get("loading_id")));

			
			String remarks=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingId},String.class);
			if(remarks != null && remarks.toLowerCase().contains("bundle")){
				 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,objPHCInvoiceBean.getBlNo());
					if(count >0){
						objPHCInvoiceBean.setSlotStatus("Y");
					}else{
						objPHCInvoiceBean.setSlotStatus("N");
					}
				
			}else{
				objPHCInvoiceBean.setSlotStatus(getSlotStatusFlag(stack.trim(), loadingId));
			}
			
			
			

//			System.out.println("FINAL::::STATUS_FLAG::::" + objPHCInvoiceBean.getSlotStatus());
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Fee Rate", e);
		}
		return objPHCInvoiceBean;
	}

	public String getInvoiceNo(SafeenPHCInvoiceBean objPHCInvoiceBean) {
		String invNo = null;
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		year = year.substring(2);

		String sIndexWithPer = "SIPHC" + year + "%";
		String sIndex = "SIPHC" + year;
		String firstInvNumber = "SIPHC" + year+"00001";
		invNo = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);

		return invNo;
	}
	
	
	public String getPHCInvoiceNo(String companycode,SafeenPHCInvoiceBean objPHCInvoiceBean) {
		String invNo = null;
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		year = year.substring(2);
		if(companycode.equalsIgnoreCase("C0003")){
			String sIndexWithPer = "SISFPHC" + year + "%";
			String sIndex = "SISFPHC" + year;
			String firstInvNumber = "SISFPHC" + year+"00001";
			invNo = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);
		}
		else{
			String sIndexWithPer = "SFPHC" + year + "%";
			String sIndex = "SFPHC" + year;
			String firstInvNumber = "SFPHC" + year+"00001";
			invNo = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);
		}
		return invNo;
	}

	public String getInvoiceNoTemp(SafeenPHCInvoiceBean objPHCInvoiceBean) {
		String invNo = null;
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		year = year.substring(2);

		String sIndexWithPer = "SIPHC" + year + "%";
		String sIndex = "SIPHC" + year;
		System.out.println(sIndexWithPer);
		System.out.println(sIndex);
		invNo = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GENERATE_PHC_INVOICE_NO_temp, String.class);
		System.out.println("phcinvNo::::::::::::::" + invNo);

		return invNo;
	}

	private void callGLHeader(SafeenPHCInvoiceBean objPHCInvoiceBean, float grdtotal, String company, String pyrCode) {
		try {
			double totLocal = 0;
			double totUSD = 0;

			totLocal = Double.parseDouble(df.format(objPHCInvoiceBean.getExchangeRate() * grdtotal));
			totUSD = Double.parseDouble(df.format(grdtotal));
			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[] { AccountsConstants.TRADE_DEBTORS_AH,
					AccountsConstants.TRADE_DEBTORS_SG, objPHCInvoiceBean.getInvoiceNo(), objPHCInvoiceBean.getCurrencyCode(), objPHCInvoiceBean.getExchangeRate(), totLocal, 0,
					totUSD, 0, "INSERT", CommonUtil.stringToSqlDate(objPHCInvoiceBean.getInvoiceDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, company, pyrCode, null, null, null,
					null });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public String checkPayerForIndiaBankDetails(String phcInvoiceNo) {
		String paymentCountry = "";
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.GET_PAYER_PAYMENT_CENTER, new Object[] { phcInvoiceNo });
			if (rows1.size() > 0) {
				for (Map<String, Object> rowValues : rows1) {
					paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	@Override
	public String getUserPayerId(String payerAcctCode, String selection) {
		String payerShortName = "";
		try {

			if (selection.equalsIgnoreCase("payer"))
				payerShortName = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_PAYER_SHORT_NAME, new Object[] { payerAcctCode }, String.class);

		} catch (DataAccessException e) {
			throw e;
		}

		return payerShortName;
	}

	@Override
	public String getUserMailId(String userOrPayAcctId, String selection) {
		String userId = "";
		try {

			if (selection.equalsIgnoreCase("user"))
				userId = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_USER_MAILID, new Object[] { userOrPayAcctId }, String.class);
			if (selection.equalsIgnoreCase("payer"))
				userId = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_PAYER_MAILID, new Object[] { userOrPayAcctId }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN GET FILE ATTACHED FORMAT", e);
		}

		return userId;
	}

	@Override
	public String getFileAttachedformat(String phcInvoiceNo) {
		String payerFileFormat = "";
		try {
			payerFileFormat = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.FILEFORMAT, new Object[] { phcInvoiceNo }, String.class);
		} catch (DataAccessException sqle) {
			//LOGGER.error("ERROR IN GET FILE ATTACHED FORMAT", sqle);
		}
		return payerFileFormat;
	}

	@Override
	public int insertMailSentDetails(String phcInvoiceNo, String userId, String attachment, String fromEmail, String toEmail) {
		int value = 0, seq = 0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.GET_MAIL_SENT_INVOICE_SEQ);
			for (Map<String, Object> row : rows) {
				seq = Integer.parseInt(row.get("SEQ_NO").toString());
			}

			value = jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.INSERT_MAIL_SENT_INVOICE, new Object[] { seq, phcInvoiceNo, userId, fromEmail, toEmail, attachment });
			if (value > 0)
				value = seq;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in insert PHC Invoice", e);
		}

		return value;
	}

	@Override
	public boolean checkbLRelated_payer(String payerName) {
		boolean chk_bl_related = false;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.BLLISTCHECK, new Object[] { payerName });
			if (!rows.isEmpty())
				chk_bl_related = true;

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in Check BL Related", sqle);
		}
		return chk_bl_related;
	}

	@Override
	public BillOfLadingBean viewBL(SafeenPHCInvoiceBean phcInvoiceBean, String billType) {
		String Billno = phcInvoiceBean.getBlNo();
		BillOfLadingBean objbean = new BillOfLadingBean();
		String viewquery = null;
		try {
			viewquery = InvoiceQueryUtil.viewBL + " and l.loading_id = b.loading_no " + "and bl_no = '" + Billno + "'";

			objbean = jdbcTemplate.queryForObject(viewquery, new BeanPropertyRowMapper<>(BillOfLadingBean.class));

			if (objbean.getFpod() != null) {
				objbean.setPod(objbean.getFpod());
			}

			// getShipperName(Billno, objbean);
			// getNotifyPartyName(objbean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public void updateMailSentDetails(int emailSeq) {
		try {
			jdbcTemplate.update(InvoiceQueryUtil.UPDATE_MAIL_SENT_INVOICE, new Object[] { emailSeq });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in update Invoice", e);
		}

	}
	
	@Override
	public void updateMailSentErrorDetails(int seq, String msg) {
		try {
			jdbcTemplate.update(InvoiceQueryUtil.UPDATE_MAIL_ERROR_INVOICE, new Object[] { msg,seq });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertInvoice", e);
		}

	}

	@Override
	public List<InvoiceServiceTAX> printInvoicetaxList(String phcInvoiceNo) {

		List<InvoiceServiceTAX> invoiceList = new ArrayList<>();

		try {
			invoiceList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_INVOICE_TAX_LIST, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
					InvoiceServiceTAX.class));

		} catch (DataAccessException sqle) {
			throw sqle;

		}
		return invoiceList;
	}

	@Override
	public boolean deleteInvoice(String phcInvoiceNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean flag = false;
		String voucherNo = null;
		SafeenPHCInvoiceBean SafeenPHCInvoiceBean = new SafeenPHCInvoiceBean();
		try {
			
			int mailSentCount = 0;
			mailSentCount = jdbcTemplate.queryForObject("select count(*) from mail_sent_invoice where invoice_no = ? and to_email_id is not null and sent_dt is not null ", new Object[] { phcInvoiceNo }, Integer.class);
			
			int chkInvoiceDt = 0;
//			chkInvoiceDt = jdbcTemplate.queryForObject(" select count(*) from phc_invoice_hdr where to_char((select created_dt from phc_invoice_hdr where invoice_no = ?),'DD/MM/YYYY') = to_char(now(),'DD/MM/YYYY') ", new Object[] { phcInvoiceNo }, Integer.class);
			chkInvoiceDt = jdbcTemplate.queryForObject("select case when ? =invoice_no then 0 else 1 end from safeen_phc_invoice_hdr   order by created_dt desc limit 1 ", new Object[] { phcInvoiceNo }, Integer.class);
			if(mailSentCount==0 && chkInvoiceDt==0 ) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getVoucherNoOnDelete, new Object[] { phcInvoiceNo });
				for (Map<String, Object> row : rows) {
					voucherNo = (String) row.get("voucher_no");
				}
				SafeenPHCInvoiceBean oldHeader = getPHCInvoiceForView(phcInvoiceNo);
				List<SafeenPHCInvoiceDetailBean> oldDetail = getPHCInvoiceDtlForView(phcInvoiceNo, SafeenPHCInvoiceBean);
				if (voucherNo == null) {
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.deleteInvoice_BL, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.deleteInvoice_cont, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.deleteInvoice_dtl, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.deleteInvoiceFee, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.deleteInvoice_dor_open, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.deleteInvoice_hdr, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.deleteGLEntry, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.update_outbound, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.update_inbound, new Object[] { phcInvoiceNo });
				}
	
				UserLog userLog = userlogDao.userLogForDelete(oldHeader, phcInvoiceNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldHeader, userLog, null);
				for (SafeenPHCInvoiceDetailBean bean : oldDetail) {
					UserLog userLog1 = userlogDao.userLogForDelete(bean, phcInvoiceNo, userDetails.getUserId());
					auditLogDao.auditLogForDelete(bean, userLog1, null);
				}
				flag = true;
			}else {
				flag = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return flag;
	}

	@Override
	public SafeenPHCInvoiceBean getPHCExchangeRate(SafeenPHCInvoiceBean objPHCInvoiceBean) {
		String sailingDate = "";
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getSailingDt, new Object[] { objPHCInvoiceBean.getBlNo() });
			for (Map<String, Object> row1 : rows1) {
				sailingDate = row1.get("sailing_dt").toString();
			}

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getExrate, sailingDate);
			for (Map<String, Object> row2 : rows2) {
				objPHCInvoiceBean.setExchangeRate(Double.parseDouble(row2.get("round").toString()));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Exchange Rate", e);
		}
		return objPHCInvoiceBean;
	}

	/* PHC New Changes May 2016 */
	@Override
	public List<SafeenPHCInvoiceBean> getVoyageList(String sVesselCode) {
		List<SafeenPHCInvoiceBean> PHCInvoiceList = new ArrayList<>();
		SafeenPHCInvoiceBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getVoyageList, new Object[] { sVesselCode });

			for (Map<String, Object> row : rows) {
				bean = new SafeenPHCInvoiceBean();

				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				PHCInvoiceList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getPortList(String svoyageCode) {
		List<SafeenPHCInvoiceBean> PHCInvoiceList = new ArrayList<>();
		SafeenPHCInvoiceBean beanobj= new SafeenPHCInvoiceBean();
		SafeenPHCInvoiceBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getPortList, new Object[] { svoyageCode, svoyageCode });

			for (Map<String, Object> row : rows) {
				bean = new SafeenPHCInvoiceBean();
				bean.setId((String) row.get("FROM_PORT_ID"));
				bean.setText((String) row.get("FROM_PORT_ID"));
				PHCInvoiceList.add(bean);

			}
//			
//		    String linkcompany=jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.voyage_company,new Object[] { svoyageCode }, String.class);
//		    
//		    beanobj.setCompanyCode(linkcompany);
//		    PHCInvoiceList.add(beanobj);
		    
		    
		    
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getMloList(SafeenPHCFilterBean objPHCInvoiceBean) {
		List<SafeenPHCInvoiceBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.getCustomerListByVoyage, new Object[] { objPHCInvoiceBean.getVoyage() },
					new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get MLO List", e);
		}
		return mloList;
	}

	@Override
	public List<PendingPhcBean> viewPhcPendingList(SafeenPHCFilterBean objPHCInvoiceBean) {
		// TODO Auto-generated method stub
		List<PendingPhcBean> pendingInvoiceList = new ArrayList<>();
		String blNo = "";
		try {
			String sql = SafeenPHCInvoiceQueryUtil.SELECT_PENDING_PHC_INVOICE(objPHCInvoiceBean, blNo);
			pendingInvoiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PendingPhcBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingInvoiceList;
	}

	@Override
	public SafeenPHCInvoiceResultBean viewPhcPendingList(String blNo, Integer flag, String bookdtlid) {
		// TODO Auto-generated method stub
		SafeenPHCInvoiceResultBean objPhcInvoiceNewResultBean = new SafeenPHCInvoiceResultBean();
		SafeenPHCInvoiceBean objPHCInvoiceBean = new SafeenPHCInvoiceBean();
		List<SafeenPHCInvoiceDetailBean> lphcInvoiceNewdtls = new ArrayList<>();
		List<PHCInvoiceOutandInBound> lobjPhcInAndOutboundDtl = null;
		String port = "", service = "", conType = "", sql = null, shipment = "", error = "";
		String cyShipment = "";
		SafeenPHCFilterBean objPHCInvoiceBeanDummy = new SafeenPHCFilterBean();
		try {
			if (flag > 1) {
				sql = SafeenPHCInvoiceQueryUtil.GET_2LEG_PHC_DTL(bookdtlid);
			} else {
				sql = SafeenPHCInvoiceQueryUtil.SELECT_PENDING_PHC_INVOICE(objPHCInvoiceBeanDummy, blNo);
			}
			objPHCInvoiceBean = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			shipment = CommonExcelUtils.checkEmptyString(objPHCInvoiceBean.getShipment());
			if (flag > 1) {
				objPHCInvoiceBean.setFlag(String.valueOf(flag));
				objPHCInvoiceBean.setBlNo(blNo);
			}

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getExrate, objPHCInvoiceBean.getSailingdt());
			for (Map<String, Object> row2 : rows2) {
				objPHCInvoiceBean.setExchangeRate(Double.parseDouble(row2.get("round").toString()));
			}

			List<SafeenPHCInvoiceDetailBean> phcContainerRatedtls = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_CONTAINER_RATE_DETAILS,
					new BeanPropertyRowMapper<>(SafeenPHCInvoiceDetailBean.class));
			if (("PSA".equals(objPHCInvoiceBean.getPol().trim())) || ("PSA".equals(objPHCInvoiceBean.getPod().trim()))) {
				port = "PSA";
			}

			if ("PSA".equals(objPHCInvoiceBean.getPol().trim())) {
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.S_GET_OUT_BOUND_PHC_DTLS,
						new Object[] { objPHCInvoiceBean.getVoyage(), objPHCInvoiceBean.getPol(), Integer.parseInt(objPHCInvoiceBean.getPolSeq()), objPHCInvoiceBean.getPod(),
								Integer.parseInt(objPHCInvoiceBean.getPodSeq()), objPHCInvoiceBean.getFpod(), objPHCInvoiceBean.getMlo() },
						new BeanPropertyRowMapper<>(PHCInvoiceOutandInBound.class));
				if (!shipment.equals("-")) {
					String cyShipmentarr[] = shipment.split("/");
					cyShipment = cyShipmentarr[0].substring(0, 2);
				}

			} else if ("PSA".equals(objPHCInvoiceBean.getPod().trim())) {
				if (!shipment.equals("-")) {
					String cyShipmentarr[] = shipment.split("/");
					if (cyShipmentarr.length > 1) {
						cyShipment = cyShipmentarr[1];
					} else {
						cyShipment = cyShipmentarr[0];
					}
				}
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.S_GET_IN_BOUND_PHC_DTLS,
						new Object[] { objPHCInvoiceBean.getVoyage(), objPHCInvoiceBean.getPol(), Integer.parseInt(objPHCInvoiceBean.getPolSeq()), objPHCInvoiceBean.getPod(),
								Integer.parseInt(objPHCInvoiceBean.getPodSeq()), objPHCInvoiceBean.getFpod(), objPHCInvoiceBean.getMlo() },
						new BeanPropertyRowMapper<>(PHCInvoiceOutandInBound.class));

			}

			/**
			 * BL FEE/ Doc Fee
			 */
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date currDate = new Date();
			Date parDate = df.parse("15/03/2018");
			int i = 1, blCounts = 0;
			for (PHCInvoiceOutandInBound objPhcInvoiceOutandInBound : lobjPhcInAndOutboundDtl) {
				blCounts += CommonExcelUtils.convertStringToInt(objPhcInvoiceOutandInBound.getBlCount());
				if ("PSA".equals(objPHCInvoiceBean.getPod().trim()) && i == 1) {
					List<Map<String, Object>> payerDetails = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.sGet_payer, new Object[] { objPhcInvoiceOutandInBound.getPayer() });
					if (payerDetails.size() > 0) {
						for (Map<String, Object> iteratePayerDetails : payerDetails) {
							objPHCInvoiceBean.setAccountName(CommonExcelUtils.checkEmptyString(String.valueOf(iteratePayerDetails.get("payerId"))));
							objPHCInvoiceBean.setAcctName(CommonExcelUtils.checkEmptyString(String.valueOf(iteratePayerDetails.get("payerName"))));
						}
						i++;
					}
				}
				currDate = df.parse(objPhcInvoiceOutandInBound.getCreatedDate());
				
			}
			i = 1;
			if (blCounts >= 1) {
				objPHCInvoiceBean.setFeeType("DOCUMENTATION FEE / BL FEE");
				objPHCInvoiceBean.setNoOfBill(String.valueOf(blCounts));
				if(currDate.compareTo(parDate)>=0){
					objPHCInvoiceBean.setFeeRate(140);
				}else{
					objPHCInvoiceBean.setFeeRate(130);
				}
			} else {
				objPHCInvoiceBean.setFeeType("DOCUMENTATION FEE / BL FEE");
				objPHCInvoiceBean.setNoOfBill("0");
				objPHCInvoiceBean.setFeeRate(0);
			}

			if (lobjPhcInAndOutboundDtl.size() > 0) {
				for (PHCInvoiceOutandInBound objPhcInvoiceOutandInBound : lobjPhcInAndOutboundDtl) {
					service = objPhcInvoiceOutandInBound.getService();
					if (service.equals("R")) {
						service = "L";
					}

					if (objPhcInvoiceOutandInBound.getM20() > 0) {
						if ((cyShipment.equals("CY") && (service.equals("T") || service.equals("L"))) || (shipment.equals("CY/CY"))) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, "MT20", objPhcInvoiceOutandInBound.getM20(), 1, objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, "MT20", objPhcInvoiceOutandInBound.getM20(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, "MT20", objPhcInvoiceOutandInBound.getM20(), 0, objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}
					if (objPhcInvoiceOutandInBound.getM40() > 0) {
						if ((cyShipment.equals("CY") && (service.equals("T") || service.equals("L"))) || (shipment.equals("CY/CY"))) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, "MT40", objPhcInvoiceOutandInBound.getM40(), 1, objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, "MT40", objPhcInvoiceOutandInBound.getM40(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, "MT40", objPhcInvoiceOutandInBound.getM40(), 0, objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}
					if (objPhcInvoiceOutandInBound.getM45() > 0) {
						if ((cyShipment.equals("CY") && (service.equals("T") || service.equals("L"))) || (shipment.equals("CY/CY"))) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, "MT45", objPhcInvoiceOutandInBound.getM45(), 1, objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, "MT45", objPhcInvoiceOutandInBound.getM45(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, "MT45", objPhcInvoiceOutandInBound.getM45(), 0, objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getD20() > 0) {

						int tempd20 = objPhcInvoiceOutandInBound.getD20() - objPhcInvoiceOutandInBound.getDi20();
						if (tempd20 > 0) {
							conType = cyShipment.contains("CY") ? "CYD20" : "D20";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempd20, 1, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd20, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempd20, 0, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
									error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
								}
							}
						}
						if (objPhcInvoiceOutandInBound.getDi20() > 0) {
							conType = cyShipment.contains("CY") ? "CYDG20" : "DG20";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls
										.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getDi20(), 1, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getDi20(),
										phcContainerRatedtls, objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getDi20(), 0, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
									error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
								}
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getD40() > 0) {
						int tempd40 = objPhcInvoiceOutandInBound.getD40() - objPhcInvoiceOutandInBound.getDi40();
						if (tempd40 > 0) {
							conType = cyShipment.contains("CY") ? "CYD40" : "D40";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempd40, 1, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd40, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempd40, 0, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
									error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
								}
							}
						}
						if (objPhcInvoiceOutandInBound.getDi40() > 0) {
							conType = cyShipment.contains("CY") ? "CYDG40" : "DG40";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls
										.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getDi40(), 1, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getDi40(),
										phcContainerRatedtls, objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getDi40(), 0, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
									error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
								}
							}
						}
					}
					if (objPhcInvoiceOutandInBound.getD45() > 0) {
						int tempd45 = objPhcInvoiceOutandInBound.getD45() - objPhcInvoiceOutandInBound.getDi40();
						if (tempd45 > 0) {
							conType = cyShipment.contains("CY") ? "CYD45" : "D45";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempd45, 1, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd45, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempd45, 0, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
									error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
								}
							}
						}
						if (objPhcInvoiceOutandInBound.getDi40() > 0) {
							conType = cyShipment.contains("CY") ? "CYDG45" : "DG45";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls
										.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getDi40(), 1, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getDi40(),
										phcContainerRatedtls, objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getDi40(), 0, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
									error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
								}
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getR20() > 0) {
						conType = cyShipment.contains("CY") ? "CYR20" : "R20";
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR20(), 1, objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR20(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR20(), 0, objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getR40() > 0) {
						conType = cyShipment.contains("CY") ? "CYR40" : "R40";

						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR40(), 1, objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR40(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR40(), 0, objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getOog20() > 0) {
						conType = cyShipment.contains("CY") ? "CYOOG20" : "OOG20";
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog20(), 1, objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog20(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog20(), 0, objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getOog40() > 0) {
						conType = cyShipment.contains("CY") ? "CYOOG40" : "OOG40";

						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog40(), 1, objPhcInvoiceOutandInBound.getSlNo()));
						} else {

							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog40(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog40(), 0, objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}
				}
			}
			objPHCInvoiceBean.setCredittables((ArrayList<SafeenPHCInvoiceDetailBean>) lphcInvoiceNewdtls);

		} catch (EmptyResultDataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		objPhcInvoiceNewResultBean.setPhcInvoice(objPHCInvoiceBean);
		objPhcInvoiceNewResultBean.setErrors(error);

		return objPhcInvoiceNewResultBean;
	}

	private SafeenPHCInvoiceDetailBean getListPhcInvoiceNewDtl(String port, String service, String conType, int noOfContainers, List<SafeenPHCInvoiceDetailBean> phcContainerRatedtls,
			double exRate, int slNo) {
		SafeenPHCInvoiceDetailBean objSafeenPHCInvoiceDetailBean = null;
		for (SafeenPHCInvoiceDetailBean listdtls : phcContainerRatedtls) {
			if (port.equals(listdtls.getPortCode()) && service.equals(listdtls.getService()) && listdtls.getConType().equals(conType)) {
				objSafeenPHCInvoiceDetailBean = new SafeenPHCInvoiceDetailBean();
				objSafeenPHCInvoiceDetailBean.setCrdtlAccountHead("RECOVERABLE CHARGES");
				objSafeenPHCInvoiceDetailBean.setService(service.equals("L") ? "LOCAL" : "TRANSHIPMENT");
				objSafeenPHCInvoiceDetailBean.setConType(conType);
				objSafeenPHCInvoiceDetailBean.setConRate(listdtls.getConRate());
				objSafeenPHCInvoiceDetailBean.setNoOfCon(String.valueOf(noOfContainers));
				double tcamount = noOfContainers * listdtls.getConRate();
				double bcamount = tcamount / exRate;
				objSafeenPHCInvoiceDetailBean.setTcamount(tcamount);
				objSafeenPHCInvoiceDetailBean.setBcamount(Double.valueOf(df.format(bcamount)));
				objSafeenPHCInvoiceDetailBean.setSlNo(slNo);
				objSafeenPHCInvoiceDetailBean.setSelect(true);
			}
		}
		return objSafeenPHCInvoiceDetailBean;
	}

	private SafeenPHCInvoiceDetailBean getListPhcInvoiceNewDtlZero(String service, String conType, int noOfContainers, int id, int slNo) {
		SafeenPHCInvoiceDetailBean objPhcInvoiceNewDtlWthZero = new SafeenPHCInvoiceDetailBean();
		objPhcInvoiceNewDtlWthZero.setCrdtlAccountHead("RECOVERABLE CHARGES");
		objPhcInvoiceNewDtlWthZero.setService(service.equals("L") ? "LOCAL" : "TRANSHIPMENT");
		objPhcInvoiceNewDtlWthZero.setConType(conType);
		objPhcInvoiceNewDtlWthZero.setConRate(0);
		objPhcInvoiceNewDtlWthZero.setNoOfCon(String.valueOf(noOfContainers));
		objPhcInvoiceNewDtlWthZero.setTcamount(0);
		objPhcInvoiceNewDtlWthZero.setBcamount(0);
		objPhcInvoiceNewDtlWthZero.setSelect(true);
		objPhcInvoiceNewDtlWthZero.setSlNo(slNo);

		return objPhcInvoiceNewDtlWthZero;
	}

	@SuppressWarnings("deprecation")
	@Override
	public String getSlotstatus(String blNo) {
		Map<String, Object> mapObject = jdbcTemplate.queryForMap(SafeenPHCInvoiceQueryUtil.getLoadingIdStack, new Object[] { blNo });
		String stack = CommonExcelUtils.checkEmptyString(String.valueOf(mapObject.get("stack_type")));
		String loadingId = CommonExcelUtils.checkEmptyString(String.valueOf(mapObject.get("loading_id")));
		String remarks="";
		String slotStatus="";
		try{
			remarks=jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.SELECT_REMARKS_LOADING,new Object[]{loadingId},String.class);
		}catch(EmptyResultDataAccessException e){
			remarks="";
		}
		if(CommonExcelUtils.checkEmptyString(remarks).toLowerCase().contains("bundle")){
			 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,blNo);
				if(count >0){
					slotStatus="Y";
				}else{
					slotStatus="N";
				}
			
		}else{
			slotStatus = getSlotStatusFlag(stack.trim(), loadingId);
		}
//		System.out.println("FINAL::::STATUS_FLAG::::" + slotStatus);
		return slotStatus;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getPayerDetails(SafeenPHCFilterBean objPHCInvoiceBean) {
		List<SafeenPHCInvoiceBean> payerList = new ArrayList<>();
		try {
			if (objPHCInvoiceBean.getPol().equals("PSA")) {
				String index=objPHCInvoiceBean.getSlNo()!=null ? objPHCInvoiceBean.getSlNo().replace("-", ","):null;
					if (payerList.size() == 0 ) {
						payerList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.sGet_payer_list_outbound_tbl,
								new Object[] { objPHCInvoiceBean.getVoyage(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPol() }, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
					}
			} else if (objPHCInvoiceBean.getPod().equals("PSA")) {
					if (payerList.size() == 0 ) {
						payerList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.sGet_payer_list_inbound_tbl,
								new Object[] { objPHCInvoiceBean.getVoyage(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPod() }, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
					}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return payerList;
	}

	@Override
	@Transactional
	public synchronized List<SafeenPHCInvoiceBean> saveTempData(SafeenPHCInvoiceBean objPHCInvoiceBean, String userId,String mode) {

		List<SafeenPHCInvoiceBean> alPHCInvoiceList = new ArrayList<>();
		String pyrCode = "", custCode = "";
		try {
			//String query="select company_wise from voyage where voyage_id='"+objPHCInvoiceBean.getVoyage();
//		    String linkcompany=jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.voyage_company,new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
		//	String PHCInvoiceNo = getInvoiceNo(objPHCInvoiceBean);
		    String PHCInvoiceNo = getPHCInvoiceNo("C0032",objPHCInvoiceBean);
			objPHCInvoiceBean.setInvoiceNo(PHCInvoiceNo);
		

			String PHCInvoiceDate = objPHCInvoiceBean.getInvoiceDate();
			String customerCode = objPHCInvoiceBean.getCustomerCode();
			String acctHeadCode = objPHCInvoiceBean.getAccountName();
			String currencyCode = objPHCInvoiceBean.getCurrencyCode();
			String blNo = objPHCInvoiceBean.getBlNo();
			String leg = objPHCInvoiceBean.getFlag();
			String pol = objPHCInvoiceBean.getPol();
			String pod = objPHCInvoiceBean.getPod();
			String vessel = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.sGetVesselId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String sector = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.sGetSectorId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String voyage = objPHCInvoiceBean.getVoyage();
			double exchangeRate = objPHCInvoiceBean.getExchangeRate();

			String flag = "N";
			String TSFlag = "";

			List<Map<String, Object>> pyrRows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getCustAcct, new Object[] { customerCode });
			for (Map<String, Object> row1 : pyrRows) {
				custCode = (String) row1.get("ACCT_HEAD_CODE");
			}

			List<Map<String, Object>> custRows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getPyrAcct, new Object[] { acctHeadCode });
			for (Map<String, Object> row2 : custRows) {
				pyrCode = (String) row2.get("ACCT_HEAD_CODE");
			}

			if (!"".equals(objPHCInvoiceBean.getPot()) && objPHCInvoiceBean.getPot() != null) {
				flag = "Y";
				TSFlag = "Y";
			}

			if (pyrCode != null && custCode != null && !("").equals(pyrCode) && !("").equals(custCode)) {

				String loadingId = null;
				if (leg.trim().equals("2")) {
					List<Map<String, Object>> loadingIdRows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.get2ndLegLoadingIdForBl, new Object[] { blNo });
					for (Map<String, Object> row : loadingIdRows) {
						loadingId = (String) row.get("LOADING_ID");
					}
					if (loadingIdRows.size() == 0) {
						List<Map<String, Object>> loadingIdRows1 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.get3rdLegLoadingIdForBl, new Object[] { blNo });
						for (Map<String, Object> row : loadingIdRows1) {
							loadingId = (String) row.get("LOADING_ID");
						}
					}
				}

				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.addphcblInvoice, new Object[] { PHCInvoiceNo, PHCInvoiceDate, blNo, voyage, vessel, blNo, flag, TSFlag, custCode,
						pyrCode, leg, pol, pod, loadingId });

				int iHdr = jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.savePHCInvoiceData, new Object[] { PHCInvoiceNo, PHCInvoiceDate, custCode, pyrCode, currencyCode,
						exchangeRate, objPHCInvoiceBean.getTotalBCAmount(), objPHCInvoiceBean.getTotalTCAmount(), userId, "C0032",objPHCInvoiceBean.getQuotationNo(),mode });

				if (iHdr > 0) {
					System.out.println(" PHC_invoice_hdr,bl_dtl inserted::::::::::::::::::::::" + PHCInvoiceNo+"-Quote-"+objPHCInvoiceBean.getQuotationNo());
					callGLHeader(objPHCInvoiceBean, (float) objPHCInvoiceBean.getTotalBCAmount(), "C0032", pyrCode);
					System.out.println(" general_ledger for phc inserted::::::::::::::::::::::" + PHCInvoiceNo);
					objPHCInvoiceBean.setText(savePHCInvoiceDetailTemp(objPHCInvoiceBean, PHCInvoiceNo, jdbcTemplate, currencyCode, exchangeRate, pol, pod));
				}
				System.out.println(" saveTempData PHC_INVOICE_NO::::::::::::::::::::::" + PHCInvoiceNo);

				//jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { objPHCInvoiceBean.getVoyage(), vessel, pol, pod, sector, PHCInvoiceNo });
				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { objPHCInvoiceBean.getVoyage(), vessel, pol, pod, sector, PHCInvoiceNo });
				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.updateGeneralLedger_NARRATION, new Object[] { PHCInvoiceNo, PHCInvoiceNo });
				objPHCInvoiceBean.setPHCInvoiceCode(PHCInvoiceNo);
				alPHCInvoiceList.add(objPHCInvoiceBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save invoice generate!", e);
		}
		return alPHCInvoiceList;
	}

	private String savePHCInvoiceDetailTemp(SafeenPHCInvoiceBean objPHCInvoiceBean, String PHCInvoiceNo, JdbcTemplate jdbcTemplate, String currencyCode, double exchangeRate,
			String pol, String pod) {
		List<String> exclusionBlList = new ArrayList<>();
		String excludedBl = "";
		try {
			String fee_acct_head = "";
			String fee_type = "";
			String surcharge_id = "";
			String surchargeCode = "";
			String acchead = "";
			String acchead1 = "";

			double sum_local = 0.0;
			double sum_usd = 0.0;
			double sum_local1 = 0.0;
			double sum_usd1 = 0.0;
			boolean isInsert = false;
			boolean isInsert1 = false;
			String tableName = pol.equals("PSA") ? "safeen_outbound_tans_local_dtl" : "safeen_inbound_tans_local_dtl";
			List<SafeenPHCInvoiceDetailBean> crTableData = objPHCInvoiceBean.getCredittables();
			int index = 1;
			int index1 = 1;
			for (SafeenPHCInvoiceDetailBean objPHCInvoiceDetailBean : crTableData) {
				if (objPHCInvoiceDetailBean.isSelect() && CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) > 0) {
					String service = objPHCInvoiceDetailBean.getService();

					sum_local += objPHCInvoiceDetailBean.getTcamount();
					sum_usd += objPHCInvoiceDetailBean.getBcamount();
					acchead = objPHCInvoiceDetailBean.getCrdtlAccountHead();

					if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT SINGAPORE")) {
						surchargeCode = "SC0010";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT UMQ")) {
						surchargeCode = "SC0014";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT ASSALUYEH")) {
						surchargeCode = "";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("RECOVERABLE CHARGES")) {
						surchargeCode = "SC0088";
					}

					if (service.equals("LOCAL")) {
						service = "L";
					} else {
						service = "T";
					}

					if (objPHCInvoiceDetailBean.getTcamount() > 0) {
						isInsert = true;
						jdbcTemplate.update(
								SafeenPHCInvoiceQueryUtil.addphcInvoicecontdtl,
								new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getConType(), Integer.parseInt(objPHCInvoiceDetailBean.getNoOfCon()),
										objPHCInvoiceDetailBean.getConRate(), service, index, surchargeCode, objPHCInvoiceDetailBean.getBcamount() });
						jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getSlNo() });
						System.out.println(" SAFEEN_PHC_invoice_con_dtl inserted,inbound/outbound updated::::::::::::::::::::::" + PHCInvoiceNo+"slNo"+ objPHCInvoiceDetailBean.getSlNo());
					}
					index++;
				
				} else {
					if (CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) == 0) {
						jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getSlNo() });
					}

				}
			}
			
			// /////adding other BL to exclusion//////
			if (pod.equals("PSA")) {
				System.out.println("PHC BL EXCLUSION INSERT-"+pod);
				exclusionBlList = combinedInboundInvoicing(objPHCInvoiceBean.getBlNo(), crTableData, "in", PHCInvoiceNo);
				if (exclusionBlList != null && exclusionBlList.size() > 0) {
					excludedBl = exclusionInsert(exclusionBlList, objPHCInvoiceBean.getBlNo(), PHCInvoiceNo);
					System.out.println("Exclusion inserted"+excludedBl);
				}
			}

			if (isInsert) {
				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.savePHCInvoiceDetailData,
						new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), 1, acchead, objPHCInvoiceBean.getExchangeRate(), sum_usd, sum_local });
				System.out.println("PHC_INVOICE_dtl inserted for container details");
			}
			for (SafeenPHCInvoiceDetailBean objPHCInvoiceDetailBean : objPHCInvoiceBean.getDoorOpenTable()) {
				if (objPHCInvoiceDetailBean.isSelect() && CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) > 0) {
					String service = objPHCInvoiceDetailBean.getService();

					sum_local1 += objPHCInvoiceDetailBean.getTcamount();
					sum_usd1 += objPHCInvoiceDetailBean.getBcamount();
					acchead1 = objPHCInvoiceDetailBean.getCrdtlAccountHead();

					if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT SINGAPORE")) {
						surchargeCode = "SC0010";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT UMQ")) {
						surchargeCode = "SC0014";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT ASSALUYEH")) {
						surchargeCode = "";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("RECOVERABLE CHARGES")) {
						surchargeCode = "SC0088";
					}

					if (service.equals("LOCAL")) {
						service = "L";
					} else {
						service = "T";
					}

					if (objPHCInvoiceDetailBean.getTcamount() > 0) {
						isInsert1 = true;
						jdbcTemplate.update(
								SafeenPHCInvoiceQueryUtil.addphcInvoiceDOFeeDtl,
								new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getConType(), Integer.parseInt(objPHCInvoiceDetailBean.getNoOfCon()),
										objPHCInvoiceDetailBean.getConRate(), service, index1, surchargeCode, objPHCInvoiceDetailBean.getBcamount() });
//						jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getSlNo() });
					}
					index1++;

				} 
			}
			if (isInsert1) {
				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.savePHCInvoiceDetailData,
						new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), 3, acchead1, objPHCInvoiceBean.getExchangeRate(), sum_usd1, sum_local1 });
				System.out.println("PHC_INVOICE_dtl inserted for opendoor details");
			}

			if (!"".equals(objPHCInvoiceBean.getFeeType()) && objPHCInvoiceBean.getFeeType() != null
					&& CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceBean.getFeeRate())) > 0) {
				fee_acct_head = "40050004";
				fee_type = "D";
				surcharge_id = "SC0036";

				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.savePHCInvoiceDetailData1, new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), 2, fee_acct_head,
						objPHCInvoiceBean.getExchangeRate(), objPHCInvoiceBean.getTotalBCFee(), objPHCInvoiceBean.getTotalTCFee() });

				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.addphcInvoice_fee_dtl, new Object[] { PHCInvoiceNo, fee_type, Integer.parseInt(objPHCInvoiceBean.getNoOfBill()),
						objPHCInvoiceBean.getFeeRate(), surcharge_id, objPHCInvoiceBean.getTotalBCFee(), objPHCInvoiceBean.getTotalTCFee() });
				System.out.println("FeeDetail inserted in PHC_INVOICE_dtl,phc_invoice_fee_dtl for PHC Invoice ");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
		return excludedBl;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getPHCInvoiceListtemp(SafeenPHCFilterBean objPHCInvoiceBean) {

		List<SafeenPHCInvoiceBean> alPHCInvoiceList = new ArrayList<>();
		SafeenPHCInvoiceBean bean = null;
		try {
			String sql = SafeenPHCInvoiceQueryUtil.sGetPHCInvoiceFilterList(objPHCInvoiceBean);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);

			for (Map<String, Object> row : rows) {
				bean = new SafeenPHCInvoiceBean();
				bean.setPHCInvoiceCode((String) row.get("invoice_no"));
				bean.setPHCInvoiceDate((String) row.get("invoice_dt"));

				bean.setVesselName((String) row.get("vessel_name"));
				bean.setVoyage((String) row.get("voyage"));

				bean.setAccountName((String) row.get("payer"));
				bean.setMloName((String) row.get("mlo_name"));

				bean.setBlNo((String) row.get("blNo"));

				alPHCInvoiceList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alPHCInvoiceList;

	}

	@SuppressWarnings("deprecation")
	private String getSlotStatusFlag(String stack, String loadingId) {
		String defaultFlag = "Y";
		if(stack!=null && !stack.isEmpty()){
			stack = stack.replaceAll(",+\\s", ",");
		}
		int lri20 = 0;
		int lri40 = 0;
		int ld20 = 0;
		int ld40 = 0;
		int ldi20 = 0;
		int ldi40 = 0;
		int lr20 = 0;
		int lr40 = 0;
		int loog20 = 0;
		int loog40 = 0;
		int lm20 = 0;
		int lm40 = 0;

		int sri20 = 0;
		int sri40 = 0;
		int sd20 = 0;
		int sd40 = 0;
		int sdi20 = 0;
		int sdi40 = 0;
		int sr20 = 0;
		int sr40 = 0;
		int soog20 = 0;
		int soog40 = 0;
		int sm20 = 0;
		int sm40 = 0;

		int vri20 = 0;
		int vri40 = 0;
		int vd20 = 0;
		int vd40 = 0;
		int vdi20 = 0;
		int vdi40 = 0;
		int vr20 = 0;
		int vr40 = 0;
		int voog20 = 0;
		int voog40 = 0;
		int vm20 = 0;
		int vm40 = 0;
		String special = "";
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			try {
				special = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_SPECIAL, new Object[] { loadingId }, String.class);
			} catch (EmptyResultDataAccessException e) {

			}
			//int blCount = jdbcTemplate.queryForInt(SafeenPHCInvoiceQueryUtil.check_BL_Exist_in_slot, new Object[] { loadingId });
			if (!stack.equals("")) {
				/*if (blCount > 0) {
					rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.VW_LOADING_SLOT_WITH_SLOT_BL, new Object[] { loadingId });
				} else {*/
					rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.VW_LOADING_SLOT_WITH_SLOT, new Object[] { loadingId, stack });
				//}
			} else {
				/*if (blCount > 0) {
					rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.VW_LOADING_SLOT_WITH_SLOT_BL, new Object[] { loadingId });
				} else {*/
					rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.VW_LOADING_SLOT_WITH_OUT_SLOT, new Object[] { loadingId });
				//}
			}

			if (rows.size() == 1) {
				boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from safeen_slot_msg_dtl "
						+ " where null_or_empty(status)=true and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
				if(isInvoicedSlotMsg==false){
				for (Map<String, Object> rowsToItearte : rows) {

					lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
					lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

					lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
					lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

					loog20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
					loog40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));

					ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
					ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));

					if (CommonUtil.returnEmptyForNull(special).equalsIgnoreCase("Nil Slot Loss")) {
						ld20 += loog20;
						ld40 += loog40;
						loog20 = 0;
						loog40 = 0;
					}

					lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
					lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

					ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
					ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));

					sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
					sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

					sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
					sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

					sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
					sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

					soog20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
					soog40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

					sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
					sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

					sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
					sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));

					vd20 = ld20 - sd20;
					vd40 = ld40 - sd40;
					vdi20 = ldi20 - sdi20;
					vdi40 = ldi40 - sdi40;
					vr20 = lr20 - sr20;
					vr40 = lr40 - sr40;
					voog20 = loog20 - soog20;
					voog40 = loog40 - soog40;
					vm20 = lm20 - sm20;
					vm40 = lm40 - sm40;
					vri20 = lri20 - sri20;
					vri40 = lri40 - sri40;

					if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vr20 != 0 || vr40 != 0 || voog20 != 0 || voog40 != 0 || vm20 != 0 || vm40 != 0 || vri20 != 0
							|| vri40 != 0) {

						defaultFlag = "N";

					} else {

						defaultFlag = "Y";
					}
				}
			}
			}
			if (rows.size() > 1) {
				defaultFlag = "N";
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);
		}
		return defaultFlag;
	}

	@Override
	public List<SelectivityBean> getPayerListDtls() {
		List<SelectivityBean> payerFullList = new ArrayList<>();
		try {
			payerFullList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_FULL_PAYER, new Object[] {}, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return payerFullList;
	}

	@Override
	public List<SafeenPHCInvoiceBean> getVoyageFilerList(String vesselCode) {
		List<SafeenPHCInvoiceBean> PHCInvoiceList = new ArrayList<>();
		SafeenPHCInvoiceBean bean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getVoyageListNew, new Object[] { vesselCode, vesselCode });

			for (Map<String, Object> row : rows) {
				bean = new SafeenPHCInvoiceBean();

				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				PHCInvoiceList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;

	}

	public List <String> combinedInboundInvoicing(String blNo,List<SafeenPHCInvoiceDetailBean> crTableData,String inOut,String PHCINVNO) {
		BasicResultBean resultBean = new BasicResultBean();
		resultBean.setSuccess(false);
		SafeenPHCInvoiceBean objPHCInvoiceBean = new SafeenPHCInvoiceBean();
		SafeenPHCInvoiceBean inOutBoundDetails = new SafeenPHCInvoiceBean();
		Boolean loadBoundDetailsMatch=false;
		List <String> exclusionBLList = new ArrayList<>();
		SafeenPHCFilterBean objPHCInvoiceBeanDummy = new SafeenPHCFilterBean();
		try{
			objPHCInvoiceBean = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.SELECT_PENDING_PHC_INVOICE_NEW(objPHCInvoiceBeanDummy, blNo), new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			String slNo="";
			for (SafeenPHCInvoiceDetailBean objPHCInvoiceDetailBean : crTableData) {
			if (objPHCInvoiceDetailBean.isSelect() && CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) > 0) {
				if(slNo==""){
					slNo=objPHCInvoiceDetailBean.getSlNo()+"";
					}else{
						if(!slNo.contains(objPHCInvoiceDetailBean.getSlNo()+"")){
							slNo=slNo+","+objPHCInvoiceDetailBean.getSlNo()+"";
						}
					}
				}
			}
			String[] slList = slNo.split(",");
			Integer D20=0,D40=0,D45=0,Dh40=0,Di20=0,Di40=0,Flexi20=0,Flexi40=0,Im20=0,Im40=0,M20=0,M40=0,M45=0,Mi20=0,Mi40=0,Mh40=0,Oog20=0,Oog40=0,R20=0,R40=0,Ri20=0,Ri40=0,Rh40=0;
			for(String sNo:slList){
				inOutBoundDetails = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_INBOUND_DETAILS, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class),Integer.parseInt(sNo));
				D20=D20+inOutBoundDetails.getD20();
				D40=D40+inOutBoundDetails.getD40();
				D45=D45+inOutBoundDetails.getD45();
				Dh40=Dh40+inOutBoundDetails.getDh40();
				Di20=Di20+inOutBoundDetails.getDi20();
				Di40=Di40+inOutBoundDetails.getDi40();
				Flexi20=Flexi20+inOutBoundDetails.getFlexi20();
				Flexi40=Flexi40+inOutBoundDetails.getFlexi40();
				Im20=Im20+inOutBoundDetails.getIm20();
				Im40=Im40+inOutBoundDetails.getIm40();
				M20=M20+inOutBoundDetails.getM20();
				M40=M40+inOutBoundDetails.getM40();
				M45=M45+inOutBoundDetails.getM45();
				Mi20=Mi20+inOutBoundDetails.getMi20();
				Mi40=Mi40+inOutBoundDetails.getMi40();
				Mh40=Mh40+inOutBoundDetails.getMh40();
				Oog20=Oog20+inOutBoundDetails.getOog20();
				Oog40=Oog40+inOutBoundDetails.getOog40();
				R20=R20+inOutBoundDetails.getR20();
				R40=R40+inOutBoundDetails.getR40();
				Ri20=Ri20+inOutBoundDetails.getRi20();
				Ri40=Ri40+inOutBoundDetails.getRi40();
				Rh40=Rh40+inOutBoundDetails.getRh40();
			}
				if(objPHCInvoiceBean.getD20()>=D20 && objPHCInvoiceBean.getD40()>=D40 && 
					objPHCInvoiceBean.getD45()>=D45 && objPHCInvoiceBean.getDh40()>=Dh40 &&
					 objPHCInvoiceBean.getDi20()>=Di20 && objPHCInvoiceBean.getDi40()>=Di40 && 
					  objPHCInvoiceBean.getFlexi20()>=Flexi20 && objPHCInvoiceBean.getFlexi40()>=Flexi40 &&
					  objPHCInvoiceBean.getIm20()>=Im20 && objPHCInvoiceBean.getIm40()>=Im40 && 
					  objPHCInvoiceBean.getM20()>=M20 && objPHCInvoiceBean.getM40()>=M40 && objPHCInvoiceBean.getM45()>=M45 &&
					  objPHCInvoiceBean.getMi20()>=Mi20 && objPHCInvoiceBean.getMi40()>=Mi40 && objPHCInvoiceBean.getMh40()>=Mh40 &&
					  objPHCInvoiceBean.getOog20()>=Oog20 && objPHCInvoiceBean.getOog40()>=Oog40 &&
					  objPHCInvoiceBean.getR20()>=R20 && objPHCInvoiceBean.getR40()>=R40 &&
					  objPHCInvoiceBean.getRi20()>=Ri20 && objPHCInvoiceBean.getRi40()>=Ri40 && objPHCInvoiceBean.getRh40()>=Rh40 ){
				/////BL count matches with inbound details
				loadBoundDetailsMatch=true;
			}
			if(!loadBoundDetailsMatch){
				///////if BL details doesnt match exactly with bound details//////// 
				List<Map<String, Object>> excBlList = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.EXCLUSION_BL_LIST, blNo,blNo );
				for (Map<String, Object> row2 : excBlList) {
					System.out.println("Excluded BL-" +row2.get("blNo"));
					exclusionBLList.add(CommonExcelUtils.checkEmptyString(String.valueOf(row2.get("blNo"))));
				}
			}
			resultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			resultBean.setSuccess(false);
		}
		return exclusionBLList;
	}
	
	public String exclusionInsert(List <String> exclusionBLList,String blNo,String PHCINVNO) {
		Boolean exclusionInsert=false;
		String exclusionBl="";
		try{
			System.out.println("Exclusion Insert");
			if(exclusionBLList!=null && exclusionBLList.size()>0){
				exclusionBl="Following BL is moved to exclusion list"+"<br>";
			}
			for(String bl:exclusionBLList){
				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.INSERT_EXCLUSION_BL, new Object[] { bl,PHCINVNO+" includes in/outbound details in BL-"+blNo });
				exclusionBl=exclusionBl+bl+"<br>";
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return exclusionBl;
	}
	
	@Override
	public Boolean checkPayment (String invoiceNo) {
		Boolean checkPayment=false;
		try{
			checkPayment = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.CHECK_PAYMENT, new Object[] { invoiceNo,invoiceNo }, Boolean.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return checkPayment;
	}




	@Override
	public List<SafeenPHCInvoiceBean> searchportDtl(SafeenPHCInvoiceBean bean) throws Exception {
		List<SafeenPHCInvoiceBean> searchList = new ArrayList<>();
		//List<VesselReportBean> objbean = new ArrayList<VesselReportBean>();


		String whereCond = "";
		
		try {
			
			if (bean.getVessel()!= null && !bean.getVessel().isEmpty()) {
				whereCond = whereCond + " and spibd.vessel='" + bean.getVessel() + "'";
			}
			
			if (bean.getVoyage()!= null && !bean.getVoyage().isEmpty()) {
				whereCond = whereCond + " and spibd.voyage='" + bean.getVoyage() + "'";
			}
			
			if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
				whereCond = whereCond + " and spibd.pol ='" + bean.getPol() + "'";
			}
			if (bean.getPod()!= null && !bean.getPod().isEmpty()) {
				whereCond = whereCond + " and spibd.pod='" + bean.getPod() + "'";
			}
			if (bean.getCustomerCode()!= null && !bean.getCustomerCode().isEmpty()) {
				whereCond = whereCond + " and mm.mlo_code='" + bean.getCustomerCode() + "'";
			}
					
			if (bean.getInvoiceNo() != null && !bean.getInvoiceNo().isEmpty()) {
				whereCond = whereCond + " and phcinvoiceCode='" + bean.getInvoiceNo() + "'";
			}
			
			if (bean.getInvoiceDate()!= null && !bean.getInvoiceDate().isEmpty()) {
				whereCond = whereCond + " and phcinvoiceDate::date >=to_date('" + bean.getInvoiceDate() + "','dd-mm-yyyy')";
			}

			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			//String dynamicquery =SafeenPHCInvoiceQueryUtil.SEARCHLIST + whereCond ;
			
			String dynamicquery =SafeenPHCInvoiceQueryUtil.SEARCHLISTNEW + whereCond ;
			
			String query1 = " order by spih.created_dt desc " ;
			
			String excuteQyery =dynamicquery + query1;
	
			System.out.println(excuteQyery);
			searchList = jdbcTemplate.query(excuteQyery,new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			
			


		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}

	@Override
	public List<CommonUtilityBean> getVesselList() {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_VESSEL_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return vesselList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselList;
	}
	

	@Override
	public List<SafeenPHCInvoiceBean> getVesselphcList() {
		List<SafeenPHCInvoiceBean> vesselphcList = new ArrayList<>();
		try {
			vesselphcList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VESSELPHC_LIST,
					new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			
			return vesselphcList;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselphcList;
	}
	
	
	
	@Override
	public List<SafeenPHCInvoiceBean> getPortphcList() {
		List<SafeenPHCInvoiceBean> portphcList = new ArrayList<>();
		try {
			portphcList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_polPHC_LIST,
					new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			
			return portphcList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return portphcList;
	}
	

	@Override
	public List<SafeenPHCInvoiceBean> viewPendingPhcToInvoiceList(SafeenPHCFilterBean objPHCInvoiceBean,String mode) {
		List<SafeenPHCInvoiceBean> pendingToPhcInvoiceList = new ArrayList<>();
		List<SafeenPHCInvoiceBean> pendingInvoiceList = null;
		
		String sql = "";
		try{

			sql = SafeenPHCInvoiceQueryUtil.SELECT_PENDING_PHC_INVOICE(objPHCInvoiceBean,mode);
			pendingInvoiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingInvoiceList;
	}
	
}