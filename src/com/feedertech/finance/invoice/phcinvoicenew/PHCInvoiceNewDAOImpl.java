package com.feedertech.finance.invoice.phcinvoicenew;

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
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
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
public class PHCInvoiceNewDAOImpl implements PHCInvoiceNewDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PHCInvoiceNewDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	DecimalFormat df = new DecimalFormat("#.##");

	@Override
	public List<PHCInvoiceNewBean> getAcctHeadComboList() {
		List<PHCInvoiceNewBean> alPayerList = new ArrayList<>();
		try {
			alPayerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGetAcctHeadDropDown, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return alPayerList;
	}

	@Override
	public List<PHCInvoiceNewBean> getInvoiceNoList(String sAcctHeadCode) {
		List<PHCInvoiceNewBean> PHCInvoiceList = new ArrayList<>();
		PHCInvoiceNewBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.sGetInvoiceNumber, new Object[] { sAcctHeadCode, sAcctHeadCode, sAcctHeadCode });

			for (Map<String, Object> row : rows) {
				bean = new PHCInvoiceNewBean();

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
			PHCInvoiceList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_VOYAGE_LIST, new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;
	}

	@Override
	public List<PHCInvoiceNewBean> getPHCInvoiceList(int limit, int offset, String formCode, String userId,String basedon) {
		List<PHCInvoiceNewBean> alPHCInvoiceList = new ArrayList<>();
		PHCInvoiceNewBean bean = null;
		List<Map<String, Object>> rows = null;
		try {
			
			if(basedon.equalsIgnoreCase("PHC")) {
			rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.sGetPHCInvoiceListNew);//sGetPHCInvoiceList
			} else {
				rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.sGetPHCInvoiceListNewTHC);
			}

			for (Map<String, Object> row : rows) {
				bean = new PHCInvoiceNewBean();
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
	public List<PHCInvoiceNewBean> savePHCInvoiceData(PHCInvoiceNewBean objPHCInvoiceBean, String userId) {
		List<PHCInvoiceNewBean> alPHCInvoiceList = new ArrayList<>();
		String pyrCode = "", custCode = "";
		try {
		     String linkcompany=jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.voyage_company,new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);

			String PHCInvoiceNo = getPHCInvoiceNo(linkcompany,objPHCInvoiceBean);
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
			String vessel = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetVesselId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String sector = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetSectorId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String voyage = objPHCInvoiceBean.getVoyage();
			double exchangeRate = objPHCInvoiceBean.getExchangeRate();
			String narration = objPHCInvoiceBean.getNarration();
			String tableName = pol.equals("PSA") ? "outbound_tans_local_dtl" : "inbound_tans_local_dtl";

			String flag = "N";
			String TSFlag = "";

			List<Map<String, Object>> pyrRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getCustAcct, new Object[] { customerCode });
			for (Map<String, Object> row1 : pyrRows) {
				custCode = (String) row1.get("ACCT_HEAD_CODE");
			}

			List<Map<String, Object>> custRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPyrAcct, new Object[] { acctHeadCode });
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
					List<Map<String, Object>> loadingIdRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.get2ndLegLoadingIdForBl, new Object[] { blNo });
					for (Map<String, Object> row : loadingIdRows) {
						loadingId = (String) row.get("LOADING_ID");
					}
					if (loadingIdRows.size() == 0) {
						List<Map<String, Object>> loadingIdRows1 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.get3rdLegLoadingIdForBl, new Object[] { blNo });
						for (Map<String, Object> row : loadingIdRows1) {
							loadingId = (String) row.get("LOADING_ID");
						}
					}
				}

				int iblDtl = jdbcTemplate.update(PHCInvoiceNewQueryUtil.addphcblInvoice, new Object[] { PHCInvoiceNo, PHCInvoiceDate, blNo, voyage, vessel, blNo, flag, TSFlag,
						custCode, pyrCode, leg, pol, pod, loadingId });

				int iHdr = jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceData, new Object[] { PHCInvoiceNo, PHCInvoiceDate, custCode, pyrCode, currencyCode,
						exchangeRate, objPHCInvoiceBean.getTotalBCAmount(), objPHCInvoiceBean.getTotalTCAmount(), userId, linkcompany,objPHCInvoiceBean.getQuotationNo(),"M"});

				if (iHdr > 0) {
					callGLHeader(objPHCInvoiceBean, (float) objPHCInvoiceBean.getTotalBCAmount(), linkcompany , pyrCode);
					savePHCInvoiceDetail(objPHCInvoiceBean, PHCInvoiceNo, jdbcTemplate, currencyCode, exchangeRate);
				}
				System.out.println("IN savePHCInvoiceData PHC_INVOICE_NO::::::::::::::::::::::" + PHCInvoiceNo);
				//jdbcTemplate.update(PHCInvoiceNewQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { objPHCInvoiceBean.getVoyage(), vessel, PHCInvoiceNo });
				jdbcTemplate.update(PHCInvoiceNewQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { "PHC Invoice",objPHCInvoiceBean.getVoyage(), vessel, pol, pod, sector, PHCInvoiceNo });

				objPHCInvoiceBean.setPHCInvoiceCode(PHCInvoiceNo);
				alPHCInvoiceList.add(objPHCInvoiceBean);

				List<Map<String, Object>> checkExistRecords = null;
				if (CommonExcelUtils.convertStringToInt(leg) > 1) {
					checkExistRecords = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.GET_OUT_IN_DETAILS_loading(tableName), new Object[] { loadingId });
				} else {
					checkExistRecords = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.GET_OUT_IN_DETAILS(tableName), new Object[] { blNo });
				}
				System.out.println("IN savePHCInvoiceData PHC_INVOICE_NO::::::::::::::::::::::" + PHCInvoiceNo+"existRecords"+checkExistRecords);
				if (checkExistRecords.size() > 0) {
					for (Map<String, Object> rowval : checkExistRecords) {
						int id = CommonExcelUtils.convertStringToInt(String.valueOf(rowval.get("id")));
						jdbcTemplate.update(PHCInvoiceNewQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo + "-M", id });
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

	private void savePHCInvoiceDetail(PHCInvoiceNewBean objPHCInvoiceBean, String PHCInvoiceNo, JdbcTemplate jdbcTemplate, String currencyCode, double exchangeRate) {
		try {
			String fee_acct_head = "";
			String fee_type = "";
			String surcharge_id = "";
			String surchargeCode = "";
			String acchead = "";
			double sum_local = 0.0;
			double sum_usd = 0.0;
			System.out.println("Inside savePHCInvoiceDetail.....");
			List<PHCInvoiceNewDetailBean> crTableData = objPHCInvoiceBean.getCredittables();
			int index = 1;
			for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : crTableData) {
				String service = objPHCInvoiceDetailBean.getService();

				sum_local += objPHCInvoiceDetailBean.getTcamount();
				sum_usd += objPHCInvoiceDetailBean.getBcamount();
				acchead = objPHCInvoiceDetailBean.getCrdtlAccountHead();

				if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT SINGAPORE")) {
					surchargeCode = "SC0010";
				} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT UMQ")) {
					surchargeCode = "SC0014";
				} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("LASHING AND UNLASHING")) {
					surchargeCode = "SC0091";
				} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT ASSALUYEH")) {
					surchargeCode = "";
				}

				if (service.equals("LOCAL")) {
					service = "L";
				} else {
					service = "T";
				}

				if (objPHCInvoiceDetailBean.getTcamount() > 0) {

					jdbcTemplate.update(
							PHCInvoiceNewQueryUtil.addphcInvoicecontdtl,
							new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getConType(), Integer.parseInt(objPHCInvoiceDetailBean.getNoOfCon()),
									objPHCInvoiceDetailBean.getConRate(), service, index, surchargeCode, objPHCInvoiceDetailBean.getBcamount() });

				}

				index++;

			}

			jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceDetailData,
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

				jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceDetailData1, new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), 2, fee_acct_head,
						objPHCInvoiceBean.getExchangeRate(), objPHCInvoiceBean.getTotalBCFee(), objPHCInvoiceBean.getTotalTCFee() });

				jdbcTemplate.update(PHCInvoiceNewQueryUtil.addphcInvoice_fee_dtl, new Object[] { PHCInvoiceNo, fee_type, Integer.parseInt(objPHCInvoiceBean.getNoOfBill()),
						objPHCInvoiceBean.getFeeRate(), surcharge_id, objPHCInvoiceBean.getTotalBCFee(), objPHCInvoiceBean.getTotalTCFee() });

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
	}

	@SuppressWarnings("unused")
	@Override
	public PHCInvoiceNewBean getPHCInvoiceForView(String phcInvoiceNo) {
		String leg = "";
		PHCInvoiceNewBean bean = new PHCInvoiceNewBean();
		PHCInvoiceNewBean legBean = new PHCInvoiceNewBean();

		List<PHCInvoiceNewDetailBean> phcinvQtyList = new ArrayList<>();
		List<PHCInvoiceNewDetailBean> detailList = new ArrayList<>();
		List<PHCInvoiceNewDetailBean> odDetailList = new ArrayList<>();
		List<PHCInvoiceNewDetailBean> slotMsgList = new ArrayList<>();

		double totalbc = 0, totaltc = 0;
		try {
			
			if(phcInvoiceNo.contains("PHC")) {

			bean = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_PHC_Invoice_VIEW_DATA, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
					PHCInvoiceNewBean.class));

			if (CommonUtil.returnEmptyForNull(bean.getFeeType()).equalsIgnoreCase("B")) {
				bean.setFeeType("BL RELATED FEE");
			} else if (CommonUtil.returnEmptyForNull(bean.getFeeType()).equalsIgnoreCase("D")) {
				bean.setFeeType("DOCUMENTATION FEE / BL FEE");
			} else {
				bean.setFeeType("");
			}

			List<PHCInvoiceNewBean> blList = new ArrayList<>();
			blList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.getBLList, new Object[] { bean.getVoyage(), bean.getPol(), bean.getCustomerCode(), bean.getVoyage(), bean.getPol(),
					bean.getCustomerCode() }, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));

			phcinvQtyList = getPHCInvQtyDtlForView(phcInvoiceNo, bean);
			detailList = getPHCInvoiceDtlForView(phcInvoiceNo, bean);
			odDetailList = getPHCInvoiceOpenDoorDtlForView(phcInvoiceNo, bean);

			bean.setPhcInvQtyDescList(phcinvQtyList);
			bean.setCredittables((ArrayList<PHCInvoiceNewDetailBean>) detailList);
			bean.setDoorOpenTable((ArrayList<PHCInvoiceNewDetailBean>) odDetailList);
			
			slotMsgList = getPHCInvoiceSlotMessageDtl(phcInvoiceNo,bean.getPol());
			if (slotMsgList.isEmpty()) {
				try {
					leg = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_LEG_FOR_INVOICE, new Object[] { phcInvoiceNo }, String.class);
				} catch (EmptyResultDataAccessException em) {
				}
				if (CommonExcelUtils.convertStringToInt(leg) > 1) {
					legBean = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_2ND_LEG_VOYAGE_DTLS_WITH_BL_NO, new Object[] { bean.getBlNo() },
							new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));

					slotMsgList = getPHCInvoiceSlotMessageDtlForView(phcInvoiceNo, legBean, CommonExcelUtils.convertStringToInt(leg));
				} else {
					slotMsgList = getPHCInvoiceSlotMessageDtlForView(phcInvoiceNo, bean, CommonExcelUtils.convertStringToInt(leg));
				}
			}
			
			bean.setSlotMsgList(slotMsgList);
			for (PHCInvoiceNewDetailBean noteBean : phcinvQtyList) {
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
			} else {
				
				bean = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_PHC_Invoice_VIEW_DATA, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
						PHCInvoiceNewBean.class));

				phcinvQtyList = getPHCInvQtyDtlForView(phcInvoiceNo, bean);
				detailList = getPHCInvoiceDtlForView(phcInvoiceNo, bean);

				bean.setPhcInvQtyDescList(phcinvQtyList);
				bean.setCredittables((ArrayList<PHCInvoiceNewDetailBean>) detailList);
				slotMsgList = getPHCInvoiceSlotMessageDtlForView(phcInvoiceNo, bean, CommonExcelUtils.convertStringToInt(leg));
				
				if (slotMsgList.isEmpty()) {
						legBean = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_2ND_LEG_VOYAGE_DTLS_WITH_BL_NO_THC, new Object[] { bean.getBlNo() },
								new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));

						slotMsgList = getPHCInvoiceSlotMessageDtlForView(phcInvoiceNo, legBean, CommonExcelUtils.convertStringToInt(leg));
				}
							
				bean.setSlotMsgList(slotMsgList);
				
				for (PHCInvoiceNewDetailBean noteBean : phcinvQtyList) {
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
				
				
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return bean;
	}

	private List<PHCInvoiceNewDetailBean> getPHCInvoiceDtlForView(String phcInvoiceNo, PHCInvoiceNewBean bean) {
		List<PHCInvoiceNewDetailBean> dtlList = new ArrayList<>();
		try {

			if(phcInvoiceNo.contains("PHC")) {
			dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_INVOICE_DETAIL_VIEW_NEW, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
					PHCInvoiceNewDetailBean.class));
			} else {
				dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_INVOICE_DETAIL_VIEW_NEW_THC, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
						PHCInvoiceNewDetailBean.class));			
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get the PHC Invoice Dtl Records!", e);
		}

		return dtlList;
	}
	
	private List<PHCInvoiceNewDetailBean> getPHCInvoiceOpenDoorDtlForView(String phcInvoiceNo, PHCInvoiceNewBean bean) {
		List<PHCInvoiceNewDetailBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_INVOICE_OD_DETAIL_VIEW_NEW, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
					PHCInvoiceNewDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get the PHC Invoice DO Records!", e);
		}

		return dtlList;
	}

	private List<PHCInvoiceNewDetailBean> getPHCInvQtyDtlForView(String phcInvoiceNo, PHCInvoiceNewBean bean) {
		List<PHCInvoiceNewDetailBean> dtlList = new ArrayList<>();
		try {

			if(phcInvoiceNo.contains("THC")) {
				dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_THC_INVOICE_QTY_DESC, new Object[] {bean.getPayerCurrency(), phcInvoiceNo }, new BeanPropertyRowMapper<>(
						PHCInvoiceNewDetailBean.class));
			}else {
			dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_INVOICE_QTY_DESC, new Object[] {bean.getPayerCurrency(), phcInvoiceNo }, new BeanPropertyRowMapper<>(
					PHCInvoiceNewDetailBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get the PHC Invoice Dtl Records!", e);
		}

		return dtlList;
	}

	private List<PHCInvoiceNewDetailBean> getPHCInvoiceSlotMessageDtlForView(String phcInvoiceNo, PHCInvoiceNewBean bean, int leg) {
		List<PHCInvoiceNewDetailBean> dtlList = new ArrayList<>();
		try {

			if(phcInvoiceNo.contains("PHC")) {
			if (leg > 1) {
				dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_INVOICE_SLOT_MESSAGE_LIST,
						new Object[] { bean.getVoyage(), bean.getPol(), bean.getPod(), bean.getMlo() }, new BeanPropertyRowMapper<>(
								PHCInvoiceNewDetailBean.class));
			} else {
				dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_INVOICE_SLOT_MESSAGE_LIST1,
						new Object[] { bean.getVoyage(), bean.getPol(), bean.getPod(), bean.getMlo() }, new BeanPropertyRowMapper<>(
								PHCInvoiceNewDetailBean.class));
			}
			} else {
				dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_THC_INVOICE_SLOT_MESSAGE_LIST1,
						new Object[] { bean.getVoyage(), bean.getPol(), bean.getPod() , bean.getFpod(), bean.getMlo() }, new BeanPropertyRowMapper<>(
								PHCInvoiceNewDetailBean.class));				
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return dtlList;
	}
	
	private List<PHCInvoiceNewDetailBean> getPHCInvoiceSlotMessageDtl(String phcInvoiceNo,String pol) {
		List<PHCInvoiceNewDetailBean> dtlList = new ArrayList<>();
		try {
//			System.out.println(PHCInvoiceNewQueryUtil.GET_IN_OUT_BOUND_CONTAINER_DETAILS(pol, phcInvoiceNo));
			dtlList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_IN_OUT_BOUND_CONTAINER_DETAILS(pol, phcInvoiceNo),
					 new BeanPropertyRowMapper<>(
							PHCInvoiceNewDetailBean.class));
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
	public PHCInvoiceNewBean getVesselVoyageDetail(String invoiceNumber) {
		PHCInvoiceNewBean bean = new PHCInvoiceNewBean();
		try {

			bean = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.selectVoyageVesselByInvoice, new Object[] { invoiceNumber, invoiceNumber, invoiceNumber }, new

			BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	@Override
	public List<PHCInvoiceNewBean> getBlList(PHCFilterBean objPHCInvoiceBean) {
		List<PHCInvoiceNewBean> blList = new ArrayList<>();
		try {

			blList = jdbcTemplate.query(
					PHCInvoiceNewQueryUtil.getBLList,
					new Object[] { objPHCInvoiceBean.getVoyage(), objPHCInvoiceBean.getPol(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getVoyage(),
							objPHCInvoiceBean.getPol(), objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return blList;
	}

	@Override
	public List<PHCInvoiceNewBean> getPayerList(PHCFilterBean objPHCInvoiceBean) {
		List<PHCInvoiceNewBean> blList = new ArrayList<>();
		try {

			blList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.getPayerList, new Object[] { objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(
					PHCInvoiceNewBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return blList;
	}

	@Override
	public String getPHCRate(PHCInvoiceNewDetailBean objPHCInvoiceDetailBean) {

		String rate = "0";
		String service = objPHCInvoiceDetailBean.getService();

		try {

			if (service.equals("LOCAL")) {
				service = "L";
			} else {
				service = "T";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPHCRate, new Object[] { objPHCInvoiceDetailBean.getConType(), service,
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
	public PHCInvoiceNewBean getFeeRate(PHCInvoiceNewBean objPHCInvoiceBean) {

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
			 * jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil
			 * .GET_BL_COMPANY_CODE, new Object[] { objPHCInvoiceBean.getBlNo()
			 * }, String.class);
			 * System.out.println("BL_COMPANY_CODE:::::::"+blCompanyCode);
			 * if(blCompanyCode.equalsIgnoreCase("C0001")){ //Dubai
			 * List<Map<String, Object>> rows3 =
			 * jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil
			 * .GET_SLOT_STATUS_DXB, new Object[] { objPHCInvoiceBean.getBlNo()
			 * }); for (Map row3 : rows3) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); }
			 * 
			 * if(objPHCInvoiceBean.getSlotStatus().equalsIgnoreCase("N")){
			 * List<Map<String, Object>> rowSG =
			 * jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil
			 * .GET_SLOT_STATUS_DXB_WITHOUT_CONDITON, new Object[] {
			 * objPHCInvoiceBean.getBlNo() }); for (Map row3 : rowSG) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); } }
			 * 
			 * }else if(blCompanyCode.equalsIgnoreCase("C0003")){
			 * List<Map<String, Object>> rows3 =
			 * jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil
			 * .GET_SLOT_STATUS_SG, new Object[] { objPHCInvoiceBean.getBlNo()
			 * }); for (Map row3 : rows3) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); }
			 * 
			 * if(objPHCInvoiceBean.getSlotStatus().equalsIgnoreCase("N")){
			 * List<Map<String, Object>> rowSG =
			 * jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil
			 * .GET_SLOT_STATUS_SG_WITHOUT_CONDITON, new Object[] {
			 * objPHCInvoiceBean.getBlNo() }); for (Map row3 : rowSG) {
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); } }
			 * 
			 * }else{ List<Map<String, Object>> rows3 =
			 * jdbcTemplate.queryForList
			 * (PHCInvoiceNewQueryUtil.GET_SLOT_STATUS_SG, new Object[] {
			 * objPHCInvoiceBean.getBlNo() }); for (Map row3 : rows3) {
			 * 
			 * objPHCInvoiceBean.setSlotStatus(row3.get("FLAG").toString()); }
			 * 
			 * }
			 */

			Map<String, Object> mapObject = jdbcTemplate.queryForMap(PHCInvoiceNewQueryUtil.getLoadingIdStack, new Object[] { objPHCInvoiceBean.getBlNo() });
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

	public String getInvoiceNo(PHCInvoiceNewBean objPHCInvoiceBean) {
		String invNo = null;
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		year = year.substring(2);

		String sIndexWithPer = "SIPHC" + year + "%";
		String sIndex = "SIPHC" + year;
		String firstInvNumber = "SIPHC" + year+"00001";
		invNo = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);

		return invNo;
	}
	
	
	public String getPHCInvoiceNo(String companycode,PHCInvoiceNewBean objPHCInvoiceBean) {
		String invNo = null;
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		year = year.substring(2);
		if(companycode.matches("C0003|C0028")){
			String sIndexWithPer = "SIPHC" + year + "%";
			String sIndex = "SIPHC" + year;
			String firstInvNumber = "SIPHC" + year+"00001";
			invNo = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);
		}
		else{
			String sIndexWithPer = "GIPHC" + year + "%";
			String sIndex = "GIPHC" + year;
			String firstInvNumber = "GIPHC" + year+"00001";
			invNo = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);
		}
		return invNo;
	}

	public String getInvoiceNoTemp(PHCInvoiceNewBean objPHCInvoiceBean) {
		String invNo = null;
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		year = year.substring(2);

		String sIndexWithPer = "SIPHC" + year + "%";
		String sIndex = "SIPHC" + year;
		System.out.println(sIndexWithPer);
		System.out.println(sIndex);
		invNo = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GENERATE_PHC_INVOICE_NO_temp, String.class);
		System.out.println("phcinvNo::::::::::::::" + invNo);

		return invNo;
	}

	private void callGLHeader(PHCInvoiceNewBean objPHCInvoiceBean, float grdtotal, String company, String pyrCode) {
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
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.GET_PAYER_PAYMENT_CENTER, new Object[] { phcInvoiceNo });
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
				payerShortName = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_PAYER_SHORT_NAME, new Object[] { payerAcctCode }, String.class);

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
				userId = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_USER_MAILID, new Object[] { userOrPayAcctId }, String.class);
			if (selection.equalsIgnoreCase("payer"))
				userId = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_PAYER_MAILID, new Object[] { userOrPayAcctId }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN GET FILE ATTACHED FORMAT", e);
		}

		return userId;
	}

	@Override
	public String getFileAttachedformat(String phcInvoiceNo) {
		String payerFileFormat = "";
		try {
			payerFileFormat = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.FILEFORMAT, new Object[] { phcInvoiceNo }, String.class);
		} catch (DataAccessException sqle) {
			//LOGGER.error("ERROR IN GET FILE ATTACHED FORMAT", sqle);
		}
		return payerFileFormat;
	}

	@Override
	public int insertMailSentDetails(String phcInvoiceNo, String userId, String attachment, String fromEmail, String toEmail) {
		int value = 0, seq = 0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.GET_MAIL_SENT_INVOICE_SEQ);
			for (Map<String, Object> row : rows) {
				seq = Integer.parseInt(row.get("SEQ_NO").toString());
			}

			value = jdbcTemplate.update(PHCInvoiceNewQueryUtil.INSERT_MAIL_SENT_INVOICE, new Object[] { seq, phcInvoiceNo, userId, fromEmail, toEmail, attachment });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.BLLISTCHECK, new Object[] { payerName });
			if (!rows.isEmpty())
				chk_bl_related = true;

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in Check BL Related", sqle);
		}
		return chk_bl_related;
	}

	@Override
	public BillOfLadingBean viewBL(PHCInvoiceNewBean phcInvoiceBean, String billType) {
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
			invoiceList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_INVOICE_TAX_LIST, new Object[] { phcInvoiceNo }, new BeanPropertyRowMapper<>(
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
		PHCInvoiceNewBean pHCInvoiceNewBean = new PHCInvoiceNewBean();
		try {
			
			int mailSentCount = 0;
			mailSentCount = jdbcTemplate.queryForObject("select count(*) from mail_sent_invoice where invoice_no = ? and to_email_id is not null and sent_dt is not null ", new Object[] { phcInvoiceNo }, Integer.class);
			
			int chkInvoiceDt = 0;
//			chkInvoiceDt = jdbcTemplate.queryForObject(" select count(*) from phc_invoice_hdr where to_char((select created_dt from phc_invoice_hdr where invoice_no = ?),'DD/MM/YYYY') = to_char(now(),'DD/MM/YYYY') ", new Object[] { phcInvoiceNo }, Integer.class);
			chkInvoiceDt = jdbcTemplate.queryForObject("select case when ? =invoice_no then 0 else 1 end from phc_invoice_hdr   order by created_dt desc limit 1 ", new Object[] { phcInvoiceNo }, Integer.class);
			if(mailSentCount==0 && chkInvoiceDt==0 ) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getVoucherNoOnDelete, new Object[] { phcInvoiceNo });
				for (Map<String, Object> row : rows) {
					voucherNo = (String) row.get("voucher_no");
				}
				PHCInvoiceNewBean oldHeader = getPHCInvoiceForView(phcInvoiceNo);
				List<PHCInvoiceNewDetailBean> oldDetail = getPHCInvoiceDtlForView(phcInvoiceNo, pHCInvoiceNewBean);
				if (voucherNo == null) {
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.deleteInvoice_BL, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.deleteInvoice_cont, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.deleteInvoice_dtl, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.deleteInvoiceFee, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.deleteInvoice_dor_open, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.deleteInvoice_hdr, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.deleteGLEntry, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.update_outbound, new Object[] { phcInvoiceNo });
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.update_inbound, new Object[] { phcInvoiceNo });
				}
	
				UserLog userLog = userlogDao.userLogForDelete(oldHeader, phcInvoiceNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldHeader, userLog, null);
				for (PHCInvoiceNewDetailBean bean : oldDetail) {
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
	public PHCInvoiceNewBean getPHCExchangeRate(PHCInvoiceNewBean objPHCInvoiceBean) {
		String sailingDate = "";
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getSailingDt, new Object[] { objPHCInvoiceBean.getBlNo() });
			for (Map<String, Object> row1 : rows1) {
				sailingDate = row1.get("sailing_dt").toString();
			}

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getExrate, sailingDate);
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
	public List<PHCInvoiceNewBean> getVoyageList(String sVesselCode,String basedon) {
		List<PHCInvoiceNewBean> PHCInvoiceList = new ArrayList<>();
		PHCInvoiceNewBean bean = null;
		List<Map<String, Object>> rows = null;
		try {
			if(basedon.equalsIgnoreCase("PHC")) {
			rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getVoyageList, new Object[] { sVesselCode });
			}else {
				rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getVoyageListTHC, new Object[] { sVesselCode });
			}

			for (Map<String, Object> row : rows) {
				bean = new PHCInvoiceNewBean();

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
	public List<PHCInvoiceNewBean> getPortList(String svoyageCode) {
		List<PHCInvoiceNewBean> PHCInvoiceList = new ArrayList<>();
		PHCInvoiceNewBean beanobj= new PHCInvoiceNewBean();
		PHCInvoiceNewBean bean = null;
		try {
			List<Map<String, Object>> rows = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			boolean isAgent = userDetails.isAgent();
			String portList=userDetails.getUserPortStr();
			
			if (!isAgent) {
					rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPortList, new Object[] { svoyageCode, svoyageCode });
			}
			else {
					rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPortListForAgent(portList), new Object[] { svoyageCode });
			}
			
			for (Map<String, Object> row : rows) {
				bean = new PHCInvoiceNewBean();
				bean.setId((String) row.get("FROM_PORT_ID"));
				bean.setText((String) row.get("FROM_PORT_ID"));
				PHCInvoiceList.add(bean);

			}
//			
//		    String linkcompany=jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.voyage_company,new Object[] { svoyageCode }, String.class);
//		    
//		    beanobj.setCompanyCode(linkcompany);
//		    PHCInvoiceList.add(beanobj);
		    
		    
		    
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;
	}

	@Override
	public List<PHCInvoiceNewBean> getMloList(PHCFilterBean objPHCInvoiceBean) {
		List<PHCInvoiceNewBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.getCustomerListByVoyage, new Object[] { objPHCInvoiceBean.getVoyage() },
					new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get MLO List", e);
		}
		return mloList;
	}

	@Override
	public List<PendingPhcBean> viewPhcPendingList(PHCFilterBean objPHCInvoiceBean) {
		// TODO Auto-generated method stub
		List<PendingPhcBean> pendingInvoiceList = new ArrayList<>();
		try {
			String sql = PHCInvoiceNewQueryUtil.SELECT_PENDING_PHC_INVOICE(objPHCInvoiceBean, null);
			pendingInvoiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PendingPhcBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingInvoiceList;
	}

	@Override
	public PHCInvoiceNewResultBean viewPhcPendingList(String blNo, Integer flag, String bookdtlid) {
		// TODO Auto-generated method stub
		PHCInvoiceNewResultBean objPhcInvoiceNewResultBean = new PHCInvoiceNewResultBean();
		PHCInvoiceNewBean objPHCInvoiceBean = new PHCInvoiceNewBean();
		List<PHCInvoiceNewDetailBean> lphcInvoiceNewdtls = new ArrayList<>();
		List<PHCInvoiceOutandInBound> lobjPhcInAndOutboundDtl = null;
		String port = "", service = "", conType = "", sql = null, shipment = "", error = "";
		String cyShipment = "";
		try {
			if (flag > 1) {
				sql = PHCInvoiceNewQueryUtil.GET_2LEG_PHC_DTL(bookdtlid);
			} else {
				sql = PHCInvoiceNewQueryUtil.SELECT_PENDING_PHC_INVOICE(null, blNo);
			}
			objPHCInvoiceBean = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			shipment = CommonExcelUtils.checkEmptyString(objPHCInvoiceBean.getShipment());
			if (flag > 1) {
				objPHCInvoiceBean.setFlag(String.valueOf(flag));
				objPHCInvoiceBean.setBlNo(blNo);
			}

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getExrate, objPHCInvoiceBean.getSailingdt());
			for (Map<String, Object> row2 : rows2) {
				objPHCInvoiceBean.setExchangeRate(Double.parseDouble(row2.get("round").toString()));
			}

			List<PHCInvoiceNewDetailBean> phcContainerRatedtls = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_CONTAINER_RATE_DETAILS,
					new BeanPropertyRowMapper<>(PHCInvoiceNewDetailBean.class));
			if (("PSA".equals(objPHCInvoiceBean.getPol().trim())) || ("PSA".equals(objPHCInvoiceBean.getPod().trim()))) {
				port = "PSA";
			}

			if ("PSA".equals(objPHCInvoiceBean.getPol().trim())) {
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(PHCInvoiceNewQueryUtil.S_GET_OUT_BOUND_PHC_DTLS,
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
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(PHCInvoiceNewQueryUtil.S_GET_IN_BOUND_PHC_DTLS,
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
					List<Map<String, Object>> payerDetails = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.sGet_payer, new Object[] { objPhcInvoiceOutandInBound.getPayer() });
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
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, "MT20", objPhcInvoiceOutandInBound.getM20(), phcContainerRatedtls,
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
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, "MT40", objPhcInvoiceOutandInBound.getM40(), phcContainerRatedtls,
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
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, "MT45", objPhcInvoiceOutandInBound.getM45(), phcContainerRatedtls,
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
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd20, phcContainerRatedtls,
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
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getDi20(),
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
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd40, phcContainerRatedtls,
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
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getDi40(),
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
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd45, phcContainerRatedtls,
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
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getDi40(),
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
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR20(), phcContainerRatedtls,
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
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR40(), phcContainerRatedtls,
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
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog20(), phcContainerRatedtls,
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

							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog40(), phcContainerRatedtls,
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
			objPHCInvoiceBean.setCredittables((ArrayList<PHCInvoiceNewDetailBean>) lphcInvoiceNewdtls);

		} catch (EmptyResultDataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		objPhcInvoiceNewResultBean.setPhcInvoice(objPHCInvoiceBean);
		objPhcInvoiceNewResultBean.setErrors(error);

		return objPhcInvoiceNewResultBean;
	}

	private PHCInvoiceNewDetailBean getListPhcInvoiceNewDtl(String port, String service, String conType, int noOfContainers, List<PHCInvoiceNewDetailBean> phcContainerRatedtls,
			double exRate, int slNo) {
		PHCInvoiceNewDetailBean objPhcInvoiceNewDetailBean = null;
		for (PHCInvoiceNewDetailBean listdtls : phcContainerRatedtls) {
			if (port.equals(listdtls.getPortCode()) && service.equals(listdtls.getService()) && listdtls.getConType().equals(conType)) {
				objPhcInvoiceNewDetailBean = new PHCInvoiceNewDetailBean();
				objPhcInvoiceNewDetailBean.setCrdtlAccountHead("THC AT SINGAPORE");
				objPhcInvoiceNewDetailBean.setService(service.equals("L") ? "LOCAL" : "TRANSHIPMENT");
				objPhcInvoiceNewDetailBean.setConType(conType);
				objPhcInvoiceNewDetailBean.setConRate(listdtls.getConRate());
				objPhcInvoiceNewDetailBean.setNoOfCon(String.valueOf(noOfContainers));
				double tcamount = noOfContainers * listdtls.getConRate();
				double bcamount = tcamount / exRate;
				objPhcInvoiceNewDetailBean.setTcamount(tcamount);
				objPhcInvoiceNewDetailBean.setBcamount(Double.valueOf(df.format(bcamount)));
				objPhcInvoiceNewDetailBean.setSlNo(slNo);
				objPhcInvoiceNewDetailBean.setSelect(true);
			}
		}
		return objPhcInvoiceNewDetailBean;
	}

	private PHCInvoiceNewDetailBean getListPhcInvoiceNewDtlZero(String service, String conType, int noOfContainers, int id, int slNo) {
		PHCInvoiceNewDetailBean objPhcInvoiceNewDtlWthZero = new PHCInvoiceNewDetailBean();
		objPhcInvoiceNewDtlWthZero.setCrdtlAccountHead("THC AT SINGAPORE");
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
		Map<String, Object> mapObject = jdbcTemplate.queryForMap(PHCInvoiceNewQueryUtil.getLoadingIdStack, new Object[] { blNo });
		String stack = CommonExcelUtils.checkEmptyString(String.valueOf(mapObject.get("stack_type")));
		String loadingId = CommonExcelUtils.checkEmptyString(String.valueOf(mapObject.get("loading_id")));
		String remarks="";
		String slotStatus="";
		try{
			remarks=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingId},String.class);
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
	public List<PHCInvoiceNewBean> getPayerDetails(PHCFilterBean objPHCInvoiceBean) {
		List<PHCInvoiceNewBean> payerList = new ArrayList<>();
		try {
			if (objPHCInvoiceBean.getPol().equals("PSA")) {
				String index=objPHCInvoiceBean.getSlNo()!=null ? objPHCInvoiceBean.getSlNo().replace("-", ","):null;
//					payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_PAYER_FOR_OUTBOUND(index),
//							new BeanPropertyRowMapper<PHCInvoiceNewBean>(PHCInvoiceNewBean.class));
				payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_PAYER_FOR_OUTBOUND(objPHCInvoiceBean.getVoyage(),objPHCInvoiceBean.getPol(),objPHCInvoiceBean.getPod(),objPHCInvoiceBean.getCustomerCode()),
						new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
				if (payerList.size() == 0) {
				payerList = jdbcTemplate
						.query(PHCInvoiceNewQueryUtil.sGet_PHC_payer_FOR_outbound_invoice_OF, new Object[] { objPHCInvoiceBean.getBlNo(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPod() },
								new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class)); 
				}
//				System.out.println("PHC-PAYER_param-"+ objPHCInvoiceBean.getCustomerCode()+"-"+ objPHCInvoiceBean.getPod()+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.sGet_PHC_payer_FOR_outbound_invoice_OF);
//				System.out.println("Size"+payerList.size());
				if (payerList.size() == 0) {
					payerList = jdbcTemplate
							.query(PHCInvoiceNewQueryUtil.sGet_OF_payer_FOR_outbound_invoice_OF, new Object[] { objPHCInvoiceBean.getBlNo(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPod() },
									new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//					System.out.println("PHC-PAYER_param-"+ objPHCInvoiceBean.getCustomerCode()+"-"+ objPHCInvoiceBean.getPod()+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.sGet_OF_payer_FOR_outbound_invoice_OF);
//					System.out.println("Size"+payerList.size());
				}
				if (objPHCInvoiceBean.getBillTerms() != null && objPHCInvoiceBean.getBillTerms().equalsIgnoreCase("DF")  ) {
					
					if(objPHCInvoiceBean.getCustomerCode().matches("C00352")){
						PHCInvoiceNewBean tempQuote = new PHCInvoiceNewBean();
						tempQuote.setShipment("FIFO");
						tempQuote.setQuotationNo("DF Type");
						tempQuote.setId("P02860");
						tempQuote.setText("VASCO MARITIME PTE LTD");
						payerList.add(tempQuote);
					}
					
					if (payerList.size() == 0 && objPHCInvoiceBean.getCustomerCode().matches("C00420|C00878|C00352|C00592|C00039")) {
							payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_DF_OUTBOUND_PAYER_LIST,
								new Object[] { objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
					}
					else if (payerList.size() == 0 && !(objPHCInvoiceBean.getCustomerCode().matches("C00420|C00878|C00352|C00592|C00039"))) {
						payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot,
								new Object[] { objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPod() }, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//						System.out.println("PHC-PAYER_param-" + objPHCInvoiceBean.getCustomerCode() + "-" + objPHCInvoiceBean.getPod() + objPHCInvoiceBean.getBlNo() + "-"
//								+ PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot);
//						System.out.println("Size" + payerList.size());
					}
					else if (payerList.size() == 0 && !(objPHCInvoiceBean.getCustomerCode().matches("C00420|C00878|C00352|C00592|C00039"))) {
						payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot_payer, new Object[] { objPHCInvoiceBean.getCustomerCode(),
								objPHCInvoiceBean.getPod() }, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//						System.out.println("PHC-PAYER_param-" + objPHCInvoiceBean.getCustomerCode() + "-" + objPHCInvoiceBean.getPod() + objPHCInvoiceBean.getBlNo() + "-"
//								+ PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot_payer);
//						System.out.println("Size" + payerList.size());
					}
					 if (payerList.size() == 0){
						payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_PHC_PAYER_FOR_OUTBOUND(objPHCInvoiceBean.getVoyage(),objPHCInvoiceBean.getPol(),objPHCInvoiceBean.getPod(),objPHCInvoiceBean.getCustomerCode()),
								new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
					}
					
				}
				if (objPHCInvoiceBean.getBillTerms() != null && (objPHCInvoiceBean.getBillTerms().equalsIgnoreCase("Only PHC Billable")) ) {
					if (payerList.size() == 0 ) {
						payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot,
								new Object[] { objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPod() }, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//						System.out.println("PHC-PAYER_param-" + objPHCInvoiceBean.getCustomerCode() + "-" + objPHCInvoiceBean.getPod() + objPHCInvoiceBean.getBlNo() + "-"
//								+ PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot);
//						System.out.println("Size" + payerList.size());
					}
					else if (payerList.size() == 0 ) {
						payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot_payer, new Object[] { objPHCInvoiceBean.getCustomerCode(),
								objPHCInvoiceBean.getPod() }, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//						System.out.println("PHC-PAYER_param-" + objPHCInvoiceBean.getCustomerCode() + "-" + objPHCInvoiceBean.getPod() + objPHCInvoiceBean.getBlNo() + "-"
//								+ PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot_payer);
//						System.out.println("Size" + payerList.size());
					}
				}
//				if (payerList.size() == 0) {
//					payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot1, new Object[] { objPHCInvoiceBean.getCustomerCode() },
//							new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//					System.out.println("PHC-PAYER_param-"+objPHCInvoiceBean.getBlNo()+ objPHCInvoiceBean.getCustomerCode()+"-"+PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_quot1);
//					System.out.println("Size"+payerList.size());
//				}
//				if(payerList.size() == 0){
//				
//				payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_invoice, new Object[] { objPHCInvoiceBean.getBlNo() },
//						new BeanPropertyRowMapper<PHCInvoiceNewBean>(PHCInvoiceNewBean.class));
//				System.out.println("PHC-PAYER_param-"+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.sGet_payer_list_outbound_invoice);
//				System.out.println("Size"+payerList.size());
//				}

//				if (payerList.size() == 0) {
//					payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_outbound,
//							new Object[] { objPHCInvoiceBean.getCompany(), objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(
//									PHCInvoiceNewBean.class));
//					System.out.println("PHC-PAYER_param-"+objPHCInvoiceBean.getBlNo()+objPHCInvoiceBean.getCustomerCode()+"-"+PHCInvoiceNewQueryUtil.sGet_payer_list_outbound);
//					System.out.println("Size"+payerList.size());
//				}
//				if (payerList.size() == 0) {
//					payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.getPayerListWTHDTLS, new Object[] { objPHCInvoiceBean.getCustomerCode() },
//							new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//					System.out.println("PHC-PAYER_param-"+objPHCInvoiceBean.getBlNo()+objPHCInvoiceBean.getCustomerCode() +"-"+PHCInvoiceNewQueryUtil.getPayerListWTHDTLS);
//					System.out.println("Size"+payerList.size());
//				}
//				if(objPHCInvoiceBean.getCustomerCode().equalsIgnoreCase("C00039") ){
//					List<PHCInvoiceNewBean> payerList1 = new ArrayList<>();
//					payerList = payerList1;
//					PHCInvoiceNewBean tmp = new PHCInvoiceNewBean();
//					tmp.setId("P02860");
//					tmp.setText("VASCO MARITIME PTE LTD");
//					payerList.add(tmp);
//				}
//				if(objPHCInvoiceBean.getCustomerCode().equalsIgnoreCase("C00123") || objPHCInvoiceBean.getCustomerCode().equalsIgnoreCase("C00116") ){
//					int countANL=0,countBALA=0,countHEENAL=0;
//					System.out.println("PHC-PAYER_param_Inside specific cust-"+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.getPayerListWTHDTLS);
//					for (PHCInvoiceNewBean bean : payerList) {
//						if(objPHCInvoiceBean.getCustomerCode().equalsIgnoreCase("C00123") && bean.getId().equalsIgnoreCase("P02136")){
//							countANL++;
//						}
//						if(objPHCInvoiceBean.getCustomerCode().equalsIgnoreCase("C00116") && bean.getId().equalsIgnoreCase("P02828")){
//							countBALA++;
//						}
//						if(objPHCInvoiceBean.getCustomerCode().equalsIgnoreCase("C01028") && bean.getId().equalsIgnoreCase("P02926")){
//							countHEENAL++;
//						}
//					}
//					if(countANL==0){
//						////adding default payer P02136(PANL0006-ANL SINGAPORE PTE LTD) for ANL customer
//						payerList.addAll(jdbcTemplate.query(PHCInvoiceNewQueryUtil.getPayerListWTHDTLS+" and payer_id='P02136'",
//								new Object[] {   objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(
//										PHCInvoiceNewBean.class)));
//					}
//					if(countBALA==0){
//						////adding default payer P02828(POEC0001-OECL (SINGAPORE) PTE LTD) for BALA customer
//						payerList.addAll(jdbcTemplate.query(PHCInvoiceNewQueryUtil.getPayerListWTHDTLS+" and payer_id='P02828'",
//								new Object[] {   objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(
//										PHCInvoiceNewBean.class)));
//					}
//					if(countHEENAL==0){
//						////adding default payer P02926(PMCL0006-MCLL PTE LTD for HEENAL customer
//						payerList.addAll(jdbcTemplate.query(PHCInvoiceNewQueryUtil.getPayerListWTHDTLS+" and payer_id='P02926'",
//								new Object[] {   objPHCInvoiceBean.getCustomerCode() }, new BeanPropertyRowMapper<>(
//										PHCInvoiceNewBean.class)));
//					}
//				}

			} else if (objPHCInvoiceBean.getPod().equals("PSA")) {
//				payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_inBound, new Object[] { objPHCInvoiceBean.getCustomerCode() },
//						new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
				payerList = jdbcTemplate
						.query(PHCInvoiceNewQueryUtil.sGet_PHC_payer_FOR_inbound_invoice_OF, new Object[] { objPHCInvoiceBean.getBlNo(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPol() },
								new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class)); 
//				System.out.println("inbound-PHC-PAYER_param-"+ objPHCInvoiceBean.getCustomerCode()+"-"+ objPHCInvoiceBean.getPol()+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.sGet_PHC_payer_FOR_inbound_invoice_OF);
//				System.out.println("inbound-Size"+payerList.size());
				if (payerList.size() == 0) {
					payerList = jdbcTemplate
							.query(PHCInvoiceNewQueryUtil.sGet_OF_payer_FOR_inbound_invoice_OF, new Object[] { objPHCInvoiceBean.getBlNo(), objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPol() },
									new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//					System.out.println("inbound-PHC-PAYER_param-"+ objPHCInvoiceBean.getCustomerCode()+"-"+ objPHCInvoiceBean.getPol()+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.sGet_OF_payer_FOR_inbound_invoice_OF);
//					System.out.println("inbound-Size"+payerList.size());
				}
				if(objPHCInvoiceBean.getBillTerms()!=null && objPHCInvoiceBean.getBillTerms().equalsIgnoreCase("DF")){
					PHCInvoiceNewBean tempQuote = new PHCInvoiceNewBean();
					tempQuote.setShipment("FIFO");
					tempQuote.setQuotationNo("DF Type");
					payerList.add(tempQuote);
				}
				if (objPHCInvoiceBean.getBillTerms() != null && (objPHCInvoiceBean.getBillTerms().equalsIgnoreCase("Only PHC Billable")) ) {
					if (payerList.size() == 0) {
						payerList = jdbcTemplate
								.query(PHCInvoiceNewQueryUtil.sGet_payer_list_inbound_quot, new Object[] { objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPol() },
										new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//						System.out.println("inbound-PHC-PAYER_param-"+ objPHCInvoiceBean.getCustomerCode()+"-"+ objPHCInvoiceBean.getPol()+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.sGet_payer_list_inbound_quot);
//						System.out.println("inbound-Size"+payerList.size());
					}
					if (payerList.size() == 0) {
						payerList = jdbcTemplate
								.query(PHCInvoiceNewQueryUtil.sGet_payer_list_inbound_quot_payer, new Object[] { objPHCInvoiceBean.getCustomerCode(), objPHCInvoiceBean.getPol() },
										new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
//						System.out.println("inbound-PHC-PAYER_param-"+ objPHCInvoiceBean.getCustomerCode()+"-"+ objPHCInvoiceBean.getPol()+objPHCInvoiceBean.getBlNo()+"-"+PHCInvoiceNewQueryUtil.sGet_payer_list_inbound_quot_payer);
//						System.out.println("inbound-Size"+payerList.size());
					}
					if(objPHCInvoiceBean.getVoyage().matches("XQHD-0043|PLG-0062|FSB-0061")){
						PHCInvoiceNewBean tempQuote = new PHCInvoiceNewBean();
						tempQuote.setShipment("FI/FO");
						tempQuote.setQuotationNo("PHCBILLABLETEMPVOYAGE");
						payerList.add(tempQuote);
					}
				}
				if(objPHCInvoiceBean.getService()!=null && objPHCInvoiceBean.getService().equalsIgnoreCase("ADHOCDXB")){
					PHCInvoiceNewBean tempQuote = new PHCInvoiceNewBean();
					tempQuote.setShipment("FIFO");
					tempQuote.setQuotationNo("ADHOC Type");
					payerList.add(tempQuote);
				}
				
				if(objPHCInvoiceBean.getBillTerms()==null || (payerList.size() == 0 && !objPHCInvoiceBean.getBillTerms().equalsIgnoreCase("DF") && !objPHCInvoiceBean.getBillTerms().equalsIgnoreCase("Only PHC Billable")) ) {
					payerList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.sGet_payer_list_inBound, new Object[] { objPHCInvoiceBean.getCustomerCode() },
							new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));	
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return payerList;
	}

	@Override
	@Transactional
	public synchronized List<PHCInvoiceNewBean> saveTempData(PHCInvoiceNewBean objPHCInvoiceBean, String userId,String mode) {

		List<PHCInvoiceNewBean> alPHCInvoiceList = new ArrayList<>();
		String pyrCode = "", custCode = "";
		try {
			//String query="select company_wise from voyage where voyage_id='"+objPHCInvoiceBean.getVoyage();
		    String linkcompany=jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.voyage_company,new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
		//	String PHCInvoiceNo = getInvoiceNo(objPHCInvoiceBean);
		    String PHCInvoiceNo = getPHCInvoiceNo(linkcompany,objPHCInvoiceBean);
			objPHCInvoiceBean.setInvoiceNo(PHCInvoiceNo);
		

			String PHCInvoiceDate = objPHCInvoiceBean.getInvoiceDate();
			String customerCode = objPHCInvoiceBean.getCustomerCode();
			String acctHeadCode = objPHCInvoiceBean.getAccountName();
			String currencyCode = objPHCInvoiceBean.getCurrencyCode();
			String blNo = objPHCInvoiceBean.getBlNo();
			String leg = objPHCInvoiceBean.getFlag();
			String pol = objPHCInvoiceBean.getPol();
			String pod = objPHCInvoiceBean.getPod();
			String vessel = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetVesselId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String sector = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetSectorId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String voyage = objPHCInvoiceBean.getVoyage();
			double exchangeRate = objPHCInvoiceBean.getExchangeRate();

			String flag = "N";
			String TSFlag = "";

			List<Map<String, Object>> pyrRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getCustAcct, new Object[] { customerCode });
			for (Map<String, Object> row1 : pyrRows) {
				custCode = (String) row1.get("ACCT_HEAD_CODE");
			}

			List<Map<String, Object>> custRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPyrAcct, new Object[] { acctHeadCode });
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
					List<Map<String, Object>> loadingIdRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.get2ndLegLoadingIdForBl, new Object[] { blNo });
					for (Map<String, Object> row : loadingIdRows) {
						loadingId = (String) row.get("LOADING_ID");
					}
					if (loadingIdRows.size() == 0) {
						List<Map<String, Object>> loadingIdRows1 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.get3rdLegLoadingIdForBl, new Object[] { blNo });
						for (Map<String, Object> row : loadingIdRows1) {
							loadingId = (String) row.get("LOADING_ID");
						}
					}
				}

				jdbcTemplate.update(PHCInvoiceNewQueryUtil.addphcblInvoice, new Object[] { PHCInvoiceNo, PHCInvoiceDate, blNo, voyage, vessel, blNo, flag, TSFlag, custCode,
						pyrCode, leg, pol, pod, loadingId });

				int iHdr = jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceData, new Object[] { PHCInvoiceNo, PHCInvoiceDate, custCode, pyrCode, currencyCode,
						exchangeRate, objPHCInvoiceBean.getTotalBCAmount(), objPHCInvoiceBean.getTotalTCAmount(), userId, linkcompany,objPHCInvoiceBean.getQuotationNo(),mode });

				if (iHdr > 0) {
					System.out.println(" PHC_invoice_hdr,bl_dtl inserted::::::::::::::::::::::" + PHCInvoiceNo+"-Quote-"+objPHCInvoiceBean.getQuotationNo());
					callGLHeader(objPHCInvoiceBean, (float) objPHCInvoiceBean.getTotalBCAmount(), linkcompany, pyrCode);
					System.out.println(" general_ledger for phc inserted::::::::::::::::::::::" + PHCInvoiceNo);
					objPHCInvoiceBean.setText(savePHCInvoiceDetailTemp(objPHCInvoiceBean, PHCInvoiceNo, jdbcTemplate, currencyCode, exchangeRate, pol, pod));
				}
				System.out.println(" saveTempData PHC_INVOICE_NO::::::::::::::::::::::" + PHCInvoiceNo);

				//jdbcTemplate.update(PHCInvoiceNewQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { objPHCInvoiceBean.getVoyage(), vessel, pol, pod, sector, PHCInvoiceNo });
				jdbcTemplate.update(PHCInvoiceNewQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { "PHC Invoice",objPHCInvoiceBean.getVoyage(), vessel, pol, pod, sector, PHCInvoiceNo });
				objPHCInvoiceBean.setPHCInvoiceCode(PHCInvoiceNo);
				alPHCInvoiceList.add(objPHCInvoiceBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save invoice generate!", e);
		}
		return alPHCInvoiceList;
	}

	private String savePHCInvoiceDetailTemp(PHCInvoiceNewBean objPHCInvoiceBean, String PHCInvoiceNo, JdbcTemplate jdbcTemplate, String currencyCode, double exchangeRate,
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
			boolean lashingCharges =false;
			double sum_local = 0.0;
			double sum_usd = 0.0;
			double lash_sum_local = 0.0;
			double lash_sum_usd = 0.0;
			double sum_local1 = 0.0;
			double sum_usd1 = 0.0;
			boolean isInsert = false;
			boolean isInsert1 = false;
			String tableName = pol.equals("PSA") ? "outbound_tans_local_dtl" : "inbound_tans_local_dtl";
			List<PHCInvoiceNewDetailBean> crTableData = objPHCInvoiceBean.getCredittables();
			int slNo=1;
			int index = 1;
			int index1 = 1;
			for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : crTableData) {
				if (objPHCInvoiceDetailBean.isSelect() && CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) > 0) {
					String service = objPHCInvoiceDetailBean.getService();
					if(objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("LASHING AND UNLASHING")) {
						lash_sum_local += objPHCInvoiceDetailBean.getTcamount();
						lash_sum_usd += objPHCInvoiceDetailBean.getBcamount();
					}else {
						sum_local += objPHCInvoiceDetailBean.getTcamount();
						sum_usd += objPHCInvoiceDetailBean.getBcamount();
						acchead = objPHCInvoiceDetailBean.getCrdtlAccountHead();
					}
					
					

					if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT SINGAPORE")) {
						surchargeCode = "SC0010";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT UMQ")) {
						surchargeCode = "SC0014";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("LASHING AND UNLASHING")) {
						surchargeCode = "SC0091";
						lashingCharges=true;
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT ASSALUYEH")) {
						surchargeCode = "";
					} 

					if (service.equals("LOCAL")) {
						service = "L";
					} else {
						service = "T";
					}

					if (objPHCInvoiceDetailBean.getTcamount() > 0) {
						isInsert = true;
						jdbcTemplate.update(
								PHCInvoiceNewQueryUtil.addphcInvoicecontdtl,
								new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getConType(), Integer.parseInt(objPHCInvoiceDetailBean.getNoOfCon()),
										objPHCInvoiceDetailBean.getConRate(), service, index, surchargeCode, objPHCInvoiceDetailBean.getBcamount() });
						jdbcTemplate.update(PHCInvoiceNewQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getSlNo() });
						System.out.println(" PHC_invoice_con_dtl inserted,inbound/outbound updated::::::::::::::::::::::" + PHCInvoiceNo+"slNo"+ objPHCInvoiceDetailBean.getSlNo());
					}
					index++;
				
				} else {
					if (CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) == 0) {
						jdbcTemplate.update(PHCInvoiceNewQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getSlNo() });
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
				jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceDetailData,
						new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), slNo, acchead, objPHCInvoiceBean.getExchangeRate(), sum_usd, sum_local });
				System.out.println("PHC_INVOICE_dtl inserted for container details");
				slNo++;
				if(lashingCharges) {
					jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceDetailData,
							new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), slNo, "LASHING AND UNLASHING - INCOME", objPHCInvoiceBean.getExchangeRate(), lash_sum_usd, lash_sum_local });
					slNo++;
				}
			}
			for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : objPHCInvoiceBean.getDoorOpenTable()) {
				if (objPHCInvoiceDetailBean.isSelect() && CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) > 0) {
					String service = objPHCInvoiceDetailBean.getService();

					sum_local1 += objPHCInvoiceDetailBean.getTcamount();
					sum_usd1 += objPHCInvoiceDetailBean.getBcamount();
					acchead1 = objPHCInvoiceDetailBean.getCrdtlAccountHead();

					if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT SINGAPORE")) {
						surchargeCode = "SC0010";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT UMQ")) {
						surchargeCode = "SC0014";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("LASHING AND UNLASHING")) {
						surchargeCode = "SC0091";
					} else if (objPHCInvoiceDetailBean.getCrdtlAccountHead().equals("THC AT ASSALUYEH")) {
						surchargeCode = "";
					}

					if (service.equals("LOCAL")) {
						service = "L";
					} else {
						service = "T";
					}

					if (objPHCInvoiceDetailBean.getTcamount() > 0) {
						isInsert1 = true;
						jdbcTemplate.update(
								PHCInvoiceNewQueryUtil.addphcInvoiceDOFeeDtl,
								new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getConType(), Integer.parseInt(objPHCInvoiceDetailBean.getNoOfCon()),
										objPHCInvoiceDetailBean.getConRate(), service, index1, surchargeCode, objPHCInvoiceDetailBean.getBcamount() });
//						jdbcTemplate.update(PHCInvoiceNewQueryUtil.Update_Out_in_Invoice(tableName), new Object[] { PHCInvoiceNo, objPHCInvoiceDetailBean.getSlNo() });
					}
					index1++;

				} 
			}
			if (isInsert1) {
				jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceDetailData,
						new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), slNo, acchead1, objPHCInvoiceBean.getExchangeRate(), sum_usd1, sum_local1 });
				slNo++;
				System.out.println("PHC_INVOICE_dtl inserted for opendoor details");
			}

			if (!"".equals(objPHCInvoiceBean.getFeeType()) && objPHCInvoiceBean.getFeeType() != null
					&& CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceBean.getFeeRate())) > 0) {
				fee_acct_head = "40050004";
				fee_type = "D";
				surcharge_id = "SC0036";

				jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceDetailData1, new Object[] { PHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), slNo, fee_acct_head,
						objPHCInvoiceBean.getExchangeRate(), objPHCInvoiceBean.getTotalBCFee(), objPHCInvoiceBean.getTotalTCFee() });
				slNo++;
				jdbcTemplate.update(PHCInvoiceNewQueryUtil.addphcInvoice_fee_dtl, new Object[] { PHCInvoiceNo, fee_type, Integer.parseInt(objPHCInvoiceBean.getNoOfBill()),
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
	public List<PHCInvoiceNewBean> getPHCInvoiceListtemp(PHCFilterBean objPHCInvoiceBean) {

		List<PHCInvoiceNewBean> alPHCInvoiceList = new ArrayList<>();
		PHCInvoiceNewBean bean = null;
		try {
			String sql = PHCInvoiceNewQueryUtil.sGetPHCInvoiceFilterList(objPHCInvoiceBean);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);

			for (Map<String, Object> row : rows) {
				bean = new PHCInvoiceNewBean();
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
		String defaultFlag = "N";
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
				special = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_SPECIAL, new Object[] { loadingId }, String.class);
			} catch (EmptyResultDataAccessException e) {

			}
			int blCount = jdbcTemplate.queryForInt(InvoiceGenerateQuery.check_BL_Exist_in_slot, new Object[] { loadingId });
			if (!stack.equals("")) {
				if (blCount > 0) {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL, new Object[] { loadingId });
				} else {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT, new Object[] { loadingId, stack });
				}
			} else {
				if (blCount > 0) {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL, new Object[] { loadingId });
				} else {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_OUT_SLOT, new Object[] { loadingId });
				}
			}

			if (rows.size() == 1) {
//				boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from slot_msg_dtl "
//						+ " where null_or_empty(status)=true and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
//				if(isInvoicedSlotMsg==false){
					if(true){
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
			//LOGGER.error("Error in ", e);
		}
		return defaultFlag;
	}

	@Override
	public List<SelectivityBean> getPayerListDtls() {
		List<SelectivityBean> payerFullList = new ArrayList<>();
		try {
			payerFullList = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_FULL_PAYER, new Object[] {}, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return payerFullList;
	}

	@Override
	public List<PHCInvoiceNewBean> getVoyageFilerList(String vesselCode) {
		List<PHCInvoiceNewBean> PHCInvoiceList = new ArrayList<>();
		PHCInvoiceNewBean bean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getVoyageListNew, new Object[] { vesselCode,userDetails.getCompanyCode(), vesselCode,userDetails.getCompanyCode() });

			for (Map<String, Object> row : rows) {
				bean = new PHCInvoiceNewBean();

				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				PHCInvoiceList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return PHCInvoiceList;

	}

	public List <String> combinedInboundInvoicing(String blNo,List<PHCInvoiceNewDetailBean> crTableData,String inOut,String PHCINVNO) {
		BasicResultBean resultBean = new BasicResultBean();
		resultBean.setSuccess(false);
		PHCInvoiceNewBean objPHCInvoiceBean = new PHCInvoiceNewBean();
		PHCInvoiceNewBean inOutBoundDetails = new PHCInvoiceNewBean();
		Boolean loadBoundDetailsMatch=false;
		List <String> exclusionBLList = new ArrayList<>();
		try{
			objPHCInvoiceBean = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.SELECT_PENDING_PHC_INVOICE(null, blNo), new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			String slNo="";
			for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : crTableData) {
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
				inOutBoundDetails = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_INBOUND_DETAILS, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class),Integer.parseInt(sNo));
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
				List<Map<String, Object>> excBlList = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.EXCLUSION_BL_LIST, blNo,blNo );
				for (Map<String, Object> row2 : excBlList) {
					System.out.println("Excluded BL-" +row2.get("blNo"));
					exclusionBLList.add(CommonExcelUtils.checkEmptyString(String.valueOf(row2.get("blNo"))));
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		resultBean.setSuccess(true);
		return exclusionBLList;
	}
	
	public String exclusionInsert(List <String> exclusionBLList,String blNo,String PHCINVNO) {
		Boolean exclusionInsert=false;
		String exclusionBl="";
		try{
//			System.out.println("Exclusion Insert");
			if(exclusionBLList!=null && exclusionBLList.size()>0){
				exclusionBl="Following BL is moved to exclusion list"+"<br>";
			}
			for(String bl:exclusionBLList){
				jdbcTemplate.update(PHCInvoiceNewQueryUtil.INSERT_EXCLUSION_BL, new Object[] { bl,PHCINVNO+" includes in/outbound details in BL-"+blNo });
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
			if(invoiceNo.contains("PHC")) {
			checkPayment = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.CHECK_PAYMENT, new Object[] { invoiceNo,invoiceNo }, Boolean.class);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return checkPayment;
	}




	@Override
	public List<PHCInvoiceNewBean> searchportDtl(PHCInvoiceNewBean bean) throws Exception {
		List<PHCInvoiceNewBean> searchList = new ArrayList<>();
		//List<VesselReportBean> objbean = new ArrayList<VesselReportBean>();


		String whereCond = "";
		
		try {
			
			if (bean.getVessel()!= null && !bean.getVessel().isEmpty()) {
				whereCond = whereCond + " and vessel_code='" + bean.getVessel() + "'";
			}
			
			if (bean.getVoyage()!= null && !bean.getVoyage().isEmpty()) {
				whereCond = whereCond + " and voyage='" + bean.getVoyage() + "'";
			}
			
			if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
				whereCond = whereCond + " and pol ='" + bean.getPol() + "'";
			}
			if (bean.getPod()!= null && !bean.getPod().isEmpty()) {
				whereCond = whereCond + " and pod='" + bean.getPod() + "'";
			}
			if (bean.getCustomerCode()!= null && !bean.getCustomerCode().isEmpty()) {
				whereCond = whereCond + " and mlo_code='" + bean.getCustomerCode() + "'";
			}
					
			if (bean.getInvoiceNo() != null && !bean.getInvoiceNo().isEmpty()) {
				whereCond = whereCond + " and phcinvoiceCode='" + bean.getInvoiceNo() + "'";
			}
			
			if (bean.getInvoiceDate()!= null && !bean.getInvoiceDate().isEmpty()) {
				whereCond = whereCond + " and phcinvoiceDate::date >=to_date('" + bean.getInvoiceDate() + "','dd-mm-yyyy')";
			}

			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			String dynamicquery = "";
			
			if(bean.getBasedOn().equalsIgnoreCase("PHC")) {
				
			      dynamicquery =PHCInvoiceNewQueryUtil.SEARCHLIST + whereCond ;
			      
			}else {

			      dynamicquery =PHCInvoiceNewQueryUtil.SEARCHLIST_THC + whereCond ;
			      
			}
	
//			System.out.println(dynamicquery);
			searchList = jdbcTemplate.query(dynamicquery,
					new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			
			


		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}
	

	@Override
	public List<PHCInvoiceNewBean> getVesselphcList() {
		List<PHCInvoiceNewBean> vesselphcList = new ArrayList<>();
		try {
			vesselphcList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VESSELPHC_LIST,
					new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			
			return vesselphcList;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselphcList;
	}
	
	
	
	@Override
	public List<PHCInvoiceNewBean> getPortphcList() {
		List<PHCInvoiceNewBean> portphcList = new ArrayList<>();
		try {
			portphcList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_polPHC_LIST,
					new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			
			return portphcList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return portphcList;
	}
	
}