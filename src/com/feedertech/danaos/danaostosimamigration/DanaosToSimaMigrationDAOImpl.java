package com.feedertech.danaos.danaostosimamigration;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDetailBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class DanaosToSimaMigrationDAOImpl implements DanaosToSimaMigrationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DanaosToSimaMigrationDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<DanaosToSimaMigrationBean> getDanaosToSimaMigrationLPOList(int limit, int offset) throws CustomException {
		try {

			List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean = jdbcTemplate.query(
					DanaosToSimaMigrationQueryUtil.sGetDanaosToSimaMigrationLPOList, new BeanPropertyRowMapper<>(
							DanaosToSimaMigrationBean.class));
			return lDanaosToSimaMigrationLPOBean;
		} catch (DataAccessException e) {
			////LOGGER.error("Error in LPO List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0195","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

	@Override
	public List<DanaosToSimaMigrationBean> getDanaosToSimaMigrationInvoiceList(int limit, int offset) throws Exception {
		try {

			List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationInvoiceBean = jdbcTemplate.query(
					DanaosToSimaMigrationQueryUtil.sGetDanaosToSimaMigrationInvoiceList, new BeanPropertyRowMapper<>(
							DanaosToSimaMigrationBean.class));
			return lDanaosToSimaMigrationInvoiceBean;
		} catch (DataAccessException e) {
			////LOGGER.error("Error in Invoice List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0195","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

	@SuppressWarnings({ "deprecation", "deprecation", "deprecation" })
	@Override
	public DanaosToSimaMigrationResultBean checkSupplierName(DanaosToSimaMigrationBean danaosToSimaMigrationBean) throws Exception {
		String msg = "";
		DanaosToSimaMigrationResultBean objDanaosToSimaMigrationResultBean = new DanaosToSimaMigrationResultBean();
		try {
			System.out.println("supplierCode=" + danaosToSimaMigrationBean.getSupplier());

			/*
			 * int lpoVendor =
			 * jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.
			 * checkLpoVendor, new Object[] {
			 * danaosToSimaMigrationBean.getOrderCode(),
			 * danaosToSimaMigrationBean.getSupplier() }); int lpoDanaosVendor =
			 * jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.
			 * checkLpoMappedDanaosVendor, new Object[] {
			 * danaosToSimaMigrationBean.getOrderCode(),
			 * danaosToSimaMigrationBean.getSupplier() }); int lpoDepartment =
			 * jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.
			 * checkLpoDepartment, new Object[] {
			 * danaosToSimaMigrationBean.getOrderCode() }); int lpoDanaosDept =
			 * jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.
			 * checkLpoMappedDanosDept, new Object[] {
			 * danaosToSimaMigrationBean.getOrderCode() });
			 * 
			 * System.out.println(lpoVendor + "=" + lpoDanaosVendor + "=" +
			 * lpoDepartment + "=" + lpoDanaosDept);
			 */
			int lpoVendor = jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.isSupplierExists,
					new Object[] { danaosToSimaMigrationBean.getSupplier() });

			int lpoDepartment = jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.isDepartmentExists,
					new Object[] { danaosToSimaMigrationBean.getDepartment() });

			int iVesselCompanyAvailable = jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.checkVesselCompany,
					new Object[] { danaosToSimaMigrationBean.getVesselName() });

			if (lpoVendor == 0) {
				msg += "Supplier";
			}

			if (lpoDepartment == 0) {
				if (msg.trim().isEmpty()) {
					msg += " Department";
				} else {
					msg += " and Department";
				}
			}

			String error = "";
			if (iVesselCompanyAvailable == 0) {
				error = " Company is not mapped for this particular vessel";
			}

			objDanaosToSimaMigrationResultBean.setMessage(msg);
			objDanaosToSimaMigrationResultBean.setErrorMessage(error);

		} catch (DataAccessException e) {
		//	//LOGGER.error("Error in Check", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objDanaosToSimaMigrationResultBean;
	}

	@Override
	public List<DanaosToSimaMigrationBean> checkAllSupplierName(List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean) throws Exception {
		List<DanaosToSimaMigrationBean> danaosToSimaMigrationBeanList = new ArrayList<>();

		try {
			boolean chkSupplier = false;
			boolean chkAcctHead = false;
			for (int i = 0; i < lDanaosToSimaMigrationLPOBean.size(); i++) {
				DanaosToSimaMigrationBean danaosToSimaMigrationBean = lDanaosToSimaMigrationLPOBean.get(i);
				if (danaosToSimaMigrationBean.isLpoCheck()) {
					System.out.println(danaosToSimaMigrationBean.getLpoCode());
					int lpoVendor = jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.checkLpoVendor,
							new Object[] { danaosToSimaMigrationBean.getOrderCode(), danaosToSimaMigrationBean.getSupplier() });
					int lpoDanaosVendor = jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.checkLpoMappedDanaosVendor, new Object[] {
							danaosToSimaMigrationBean.getOrderCode(), danaosToSimaMigrationBean.getSupplier() });
					int lpoDepartment = jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.checkLpoDepartment,
							new Object[] { danaosToSimaMigrationBean.getOrderCode() });
					int lpoDanaosDept = jdbcTemplate.queryForInt(DanaosToSimaMigrationQueryUtil.checkLpoMappedDanosDept,
							new Object[] { danaosToSimaMigrationBean.getOrderCode() });
					if (lpoVendor == 0 && lpoDanaosVendor == 0) {
						chkSupplier = false;
					} else {
						chkSupplier = true;
					}

					if (lpoDepartment == 0 && lpoDanaosDept == 0) {
						chkAcctHead = false;
					} else {
						chkAcctHead = true;
					}

					if (chkSupplier && chkAcctHead) {
						danaosToSimaMigrationBean.setLpoCheck(true);
					} else {
						danaosToSimaMigrationBean.setLpoCheck(false);
					}

				} else {
					danaosToSimaMigrationBean.setLpoCheck(false);
				}
				danaosToSimaMigrationBeanList.add(danaosToSimaMigrationBean);

			}

		} catch (DataAccessException e) {
			System.out.println(e);
	//		//LOGGER.error("Error in Check", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return danaosToSimaMigrationBeanList;
	}

	@Override
	public synchronized String saveLpo(String userId, DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, SQLException {
		String succ = "", errorMsg = "";
		try {

			DanaosToSimaMigrationBean danaosObj = danaosToSimaMigrationBeanLPO;
			List<Map<String, Object>> lpoHdrRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLpoHdr, new Object[] { danaosObj
					.getLpoCode().trim() });

			DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
			Date date = new Date();
			String strDate = dateFormat.format(date);
			System.out.println(dateFormat.format(date));
			String year = strDate.substring(0, 4);
			String danaosLpoNo = null;
			String lpoNo = null;
			String lpoDate = null;
			for (Map row : lpoHdrRows) {

				LpoBean lpo = new LpoBean();
				lpo.setMigratedLpoDate(danaosToSimaMigrationBeanLPO.getMigratedLpoDate());
				
				String iwsSupplierName = (String) row.get("supplier_name");

				List<Map<String, Object>> vendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getSimatechSupplierCode,
						new Object[] { iwsSupplierName.trim() });
				String supplierCode = null;
				if (vendorRows.size() > 0) {
					for (Map vendorRow : vendorRows) {
						supplierCode = (String) vendorRow.get("IWS_SUPPLIER_CODE");
					}
				} else {
					List<Map<String, Object>> mapedVendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getMappedDanaosVendorCode,
							new Object[] { iwsSupplierName.trim() });

					for (Map mapedVendorRow : mapedVendorRows) {
						supplierCode = (String) mapedVendorRow.get("IWS_SUPPLIER_CODE");
					}
				}
				String department1 = (String) row.get("DEPARTMENT_NAME");
				
				List<Map<String, Object>> mappedAcctHeadRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getMappedDanaosAccHead,
						new Object[] { department1 });
				String accountHead1 = "";
				
				if (mappedAcctHeadRows.size() > 0) {
					for (Map mappedAcctHeadRow : mappedAcctHeadRows) {
						accountHead1 = (String) mappedAcctHeadRow.get("IWS_ACC_HEAD_CODE");
						System.out.println("danaos acct head: " + accountHead1);
					}
					
				} else {
					List<Map<String, Object>> acctHeadRows1 = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getSimatechAccountCode,
							new Object[] { department1 });
					for (Map acctHeadRow1 : acctHeadRows1) {
						accountHead1 = (String) acctHeadRow1.get("ACCT_HEAD_CODE");
						System.out.println("simatech acct head: " + accountHead1);
					}
				}
				if (!accountHead1.trim().isEmpty()) {
					if (supplierCode != null && !supplierCode.trim().isEmpty()) {
						danaosLpoNo = (String) row.get("ORDER_CODE");
						lpo.setSupplierCode(supplierCode);
						lpo.setCurrency((String) row.get("CURRENCY"));
						if (lpo.getCurrency().equals("INR"))
							lpo.setCurrency("INR");
						// float exchangeRate=rs.getFloat("ORDER_RATE");
						String strExchRate = String.valueOf(row.get("exchange_rate"));

						if (strExchRate != null && !strExchRate.isEmpty() && !strExchRate.equalsIgnoreCase("null")
								&& Float.parseFloat(strExchRate) > 0) {
							lpo.setExchangeRate(Double.parseDouble(strExchRate));
							System.out.println("---------------"+lpo.getExchangeRate());

							lpo.setDescription(danaosLpoNo);
							lpo.setLpoDate((String) row.get("DOCUMENT_DATE"));

							double itemAmounthdr = Double.parseDouble(String.valueOf(row.get("total_amount")));
							double discountAmthdr = Double.parseDouble(String.valueOf(row.get("discountAmount")));
							double totalAmt = itemAmounthdr - discountAmthdr;
							double totalAmtUsd = (totalAmt / lpo.getExchangeRate());
							lpo.setAmountLocal(totalAmt);
							lpo.setAmountUsd(totalAmtUsd);
							String sVesselName = (String) row.get("VESSEL_NAME");
							System.out.println("Company Code sVesselName: "+sVesselName);
							String sCompanyCode = getCompanyBasedOnVessel(sVesselName);
System.out.println("Company Code LPO: "+sCompanyCode);
							if (sCompanyCode != null && sCompanyCode != "")
								lpoNo = generateLpoCode(userId, sCompanyCode,danaosToSimaMigrationBeanLPO.getMigratedLpoDate());

							if (lpoNo != null && !lpoNo.trim().isEmpty()) {
								lpo.setLpoNo(lpoNo);
							}

							lpo.setCompanyCode(sCompanyCode);
							String sRefNo = getLpoRefernceNo(lpo.getCompanyCode(), lpo.getLpoNo());
							System.out.println("Ref No::" + sRefNo);
							lpo.setRefNo(sRefNo);
							
							System.out.println("Company Code LPO: "+lpoNo);

							if (lpoNo != null && !lpoNo.trim().isEmpty() && sCompanyCode != null && !sCompanyCode.trim().isEmpty()) {
								
							 
								int count = jdbcTemplate.queryForObject(DanaosToSimaMigrationQueryUtil.GET_LPO_COUNT,new Object[]{
										
										lpo.getMigratedLpoDate(),lpo.getSupplierCode(),lpo.getCurrency(),lpo.getDescription()+ " " + lpo.getLpoDate(),lpo.getCompanyCode(), lpo.getAmountUsd()}, Integer.class);
								
								if(count==0){
								
								lpoNo = saveLpoHdr(lpo, userId);

								if (lpoNo != null && !lpoNo.trim().isEmpty()) {
									List<Map<String, Object>> getLpoDtlRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLpoDtl,
											new Object[] { danaosLpoNo });
									String accountHead = "", subGroupAccHead = "";
									int nextVal = 1;
									for (Map getLpoDtlRow : getLpoDtlRows) {

										// DanaosLPOBean lpo = new
										// DanaosLPOBean();
										LpoBean lpoDt = new LpoBean();
										/*
										 * SELECT LPO_NO, ACCT_NAME,
										 * ACCT_DETAILS, CURRENCY,
										 * EXCHANGE_RATE, AMOUNT_LOCAL,
										 * AMOUNT_USD, SUBGROUP_CODE, SL_NO,
										 * DEPARTMENT, VESSEL, VOYAGE, SECTOR
										 * FROM DANAOS_LPO_DTL
										 */
										String department = (String) getLpoDtlRow.get("DEPARTMENT_NAME");
										List<Map<String, Object>> mappedAcctHeadRows1 = jdbcTemplate.queryForList(
												DanaosToSimaMigrationQueryUtil.getMappedDanaosAccHead, new Object[] { department });

										if (mappedAcctHeadRows1.size() > 0) {
											
											for (Map mappedAcctHeadRow : mappedAcctHeadRows1) {
												accountHead = (String) mappedAcctHeadRow.get("IWS_ACC_HEAD_CODE");
												subGroupAccHead = (String) mappedAcctHeadRow.get("SUBGROUP_ACCT_CODE");
												System.out.println("danaos acct head: " + accountHead);
											}
										} else {
											List<Map<String, Object>> acctHeadRows = jdbcTemplate.queryForList(
													DanaosToSimaMigrationQueryUtil.getSimatechAccountCode, new Object[] { department });

											for (Map acctHeadRow : acctHeadRows) {
												accountHead = (String) acctHeadRow.get("ACCT_HEAD_CODE");
												subGroupAccHead = accountHead.substring(0, 4);
												System.out.println("simatech acct head: " + accountHead);
											}

										}
										if (!accountHead.trim().isEmpty()) {

											lpoDt.setAcctHeadCode(accountHead);
											lpoDt.setShortDetails((String) getLpoDtlRow.get("ITEM_SHORT_DESC"));
											lpoDt.setCurrency((String) getLpoDtlRow.get("ORDER_CURRENCY"));
											lpoDt.setCompanyCode(lpo.getCompanyCode());

											/*
											 * String strExchRate =
											 * String.valueOf
											 * (getLpoDtlRow.get("exchange_rate"
											 * )); double exchangeRate = 0; if
											 * (strExchRate != null &&
											 * !strExchRate.isEmpty() &&
											 * !strExchRate
											 * .equalsIgnoreCase("null")) {
											 * exchangeRate =
											 * Double.parseDouble(strExchRate);
											 * }
											 */
											lpoDt.setExchangeRate(lpo.getExchangeRate());
											double orderQty = Double.parseDouble(String.valueOf(getLpoDtlRow.get("ORDER_QTY")));
											double orderPrice = Double.parseDouble(String.valueOf(getLpoDtlRow.get("ORDER_PRICE")));
											double discountPercent = Double.parseDouble(String.valueOf(getLpoDtlRow.get("ORDER_DISCOUNT")));

											double orderAmt = orderQty * orderPrice;
											double discountAmt = (discountPercent / 100) * orderAmt;
											double amount = orderAmt - discountAmt;
											double usdAmt = (amount / lpo.getExchangeRate());
											lpoDt.setAmountLocal(amount);
											lpoDt.setAmountUsd(usdAmt);
											lpoDt.setSubGroupAcctCode(subGroupAccHead);
											lpoDt.setIndexVal(Integer.parseInt(String.valueOf(getLpoDtlRow.get("ITEM_SERIAL_NO"))));
											lpoDt.setDepartment(String.valueOf(getLpoDtlRow.get("DEPARTMENT")));
											lpoDt.setVesselCode(String.valueOf(getLpoDtlRow.get("VESSEL_SHORT_NAME")));
											lpoDt.setRefNo(sRefNo);
											lpoDt.setVoyageNo("");
											lpoDt.setService("");
											lpoDt.setIndexVal(nextVal);

											if (strExchRate != null && !strExchRate.isEmpty() && Float.parseFloat(strExchRate) > 0) {
												
											
												
												saveLpoDtl(lpoDt, lpoNo);
												succ = "success";
											}
											nextVal = nextVal + 1;
										} else {
											succ += department + ": Danaos Account head not mapped with Sima!";
											break;
										}

									}

								}
							} else {
								succ += " LPO already generated with same details";
							}
							} else {
								succ += sVesselName + ": Vessel not mapped with company!";
							}
						} else {
							succ += danaosObj.getLpoCode() + ": Exchange Rate not available for LPO date:" + danaosObj.getLpoDate() + ", ";
						}
					} else {
						succ += "Danos Supplier is not mapped with Sima!";
					}
				} else {
					succ += department1 + ": Danaos Account head not mapped with Sima!";
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		
			//LOGGER.error("Error in LPO List", e);

		}
		return succ;
	}

	@Override
	public String saveLpoList(String userId, List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean) throws SQLException {
		String succ = "", errorMsg = "";
		try {

			for (int i = 0; i < lDanaosToSimaMigrationLPOBean.size(); i++) {
				DanaosToSimaMigrationBean danaosObj = lDanaosToSimaMigrationLPOBean.get(i);
				if (danaosObj.isLpoCheck()) {
					List<Map<String, Object>> lpoHdrRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLpoHdr,
							new Object[] { danaosObj.getLpoCode().trim() });

					DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
					Date date = new Date();
					String strDate = dateFormat.format(date);
					System.out.println(dateFormat.format(date));
					String year = strDate.substring(0, 4);
					String danaosLpoNo = null;
					String lpoNo = null;
					String lpoDate = null;
					for (Map row : lpoHdrRows) {

						LpoBean lpo = new LpoBean();
						String iwsSupplierName = (String) row.get("supplier_name");

						List<Map<String, Object>> vendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getSimatechSupplierCode,
								new Object[] { iwsSupplierName.trim() });
						String supplierCode = null;
						if (vendorRows.size() > 0) {
							for (Map vendorRow : vendorRows) {
								supplierCode = (String) vendorRow.get("IWS_SUPPLIER_CODE");
							}
						} else {
							List<Map<String, Object>> mapedVendorRows = jdbcTemplate.queryForList(
									DanaosToSimaMigrationQueryUtil.getMappedDanaosVendorCode, new Object[] { iwsSupplierName.trim() });

							for (Map mapedVendorRow : mapedVendorRows) {
								supplierCode = (String) mapedVendorRow.get("IWS_SUPPLIER_CODE");
							}
						}
						if (lpoNo != null && !lpoNo.trim().isEmpty() && supplierCode != null && !supplierCode.trim().isEmpty()) {
							lpo.setLpoNo(lpoNo);
							danaosLpoNo = (String) row.get("ORDER_CODE");
							lpo.setSupplierCode(supplierCode);
							lpo.setCurrency((String) row.get("CURRENCY"));
							// float exchangeRate=rs.getFloat("ORDER_RATE");
							String strExchRate = String.valueOf(row.get("exchange_rate"));

							if (strExchRate != null && !strExchRate.isEmpty() && !strExchRate.equalsIgnoreCase("null")
									&& Float.parseFloat(strExchRate) > 0) {
								lpo.setExchangeRate(Double.parseDouble(strExchRate));

								lpo.setDescription(danaosLpoNo);
								lpo.setLpoDate((String) row.get("DOCUMENT_DATE"));

								double totalAmt = Double.parseDouble(String.valueOf(row.get("total_amount")));
								double totalAmtUsd = (totalAmt / lpo.getExchangeRate());
								lpo.setAmountLocal(totalAmt);
								lpo.setAmountUsd(totalAmtUsd);
								String sVesselName = (String) row.get("VESSEL_NAME");
								String sCompanyCode = getCompanyBasedOnVessel(sVesselName);
								lpo.setCompanyCode(sCompanyCode);
								lpoNo = generateLpoCode(userId, sCompanyCode,danaosObj.getMigratedLpoDate());
								lpoNo = saveLpoHdr(lpo, userId);

								if (lpoNo != null && !lpoNo.trim().isEmpty()) {
									List<Map<String, Object>> getLpoDtlRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLpoDtl,
											new Object[] { danaosLpoNo });
									String accountHead = "", subGroupAccHead = "";
									int nextVal = 1;
									for (Map getLpoDtlRow : getLpoDtlRows) {

										// DanaosLPOBean lpo = new
										// DanaosLPOBean();
										LpoBean lpoDt = new LpoBean();
										/*
										 * SELECT LPO_NO, ACCT_NAME,
										 * ACCT_DETAILS, CURRENCY,
										 * EXCHANGE_RATE, AMOUNT_LOCAL,
										 * AMOUNT_USD, SUBGROUP_CODE, SL_NO,
										 * DEPARTMENT, VESSEL, VOYAGE, SECTOR
										 * FROM DANAOS_LPO_DTL
										 */
										String department = (String) getLpoDtlRow.get("DEPARTMENT_NAME");
										List<Map<String, Object>> acctHeadRows = jdbcTemplate.queryForList(
												DanaosToSimaMigrationQueryUtil.getSimatechAccountCode, new Object[] { department });

										if (acctHeadRows.size() > 0) {
											for (Map acctHeadRow : acctHeadRows) {
												accountHead = (String) acctHeadRow.get("ACCT_HEAD_CODE");
												subGroupAccHead = accountHead.substring(0, 4);
											}
										} else {
											List<Map<String, Object>> mappedAcctHeadRows = jdbcTemplate.queryForList(
													DanaosToSimaMigrationQueryUtil.getMappedDanaosAccHead, new Object[] { department });

											for (Map mappedAcctHeadRow : mappedAcctHeadRows) {
												accountHead = (String) mappedAcctHeadRow.get("IWS_ACC_HEAD_CODE");
												subGroupAccHead = (String) mappedAcctHeadRow.get("SUBGROUP_ACCT_CODE");
											}

										}
										if (!accountHead.trim().isEmpty()) {

											lpoDt.setAcctHeadCode(accountHead);
											lpoDt.setShortDetails((String) getLpoDtlRow.get("ITEM_SHORT_DESC"));
											lpoDt.setCurrency((String) getLpoDtlRow.get("ORDER_CURRENCY"));
											lpoDt.setCompanyCode(lpo.getCompanyCode());

											/*
											 * String strExchRate =
											 * String.valueOf
											 * (getLpoDtlRow.get("exchange_rate"
											 * )); double exchangeRate = 0; if
											 * (strExchRate != null &&
											 * !strExchRate.isEmpty() &&
											 * !strExchRate
											 * .equalsIgnoreCase("null")) {
											 * exchangeRate =
											 * Double.parseDouble(strExchRate);
											 * }
											 */
											lpoDt.setExchangeRate(lpo.getExchangeRate());
											int orderQty = Integer.parseInt(String.valueOf(getLpoDtlRow.get("ORDER_QTY")));
											double orderPrice = Double.parseDouble(String.valueOf(getLpoDtlRow.get("ORDER_PRICE")));
											double amount = orderQty * orderPrice;
											double usdAmt = (amount / lpo.getExchangeRate());
											lpoDt.setAmountLocal(amount);
											lpoDt.setAmountUsd(usdAmt);
											lpoDt.setSubGroupAcctCode(subGroupAccHead);
											lpoDt.setIndexVal(Integer.parseInt(String.valueOf(getLpoDtlRow.get("ITEM_SERIAL_NO"))));
											lpoDt.setDepartment(String.valueOf(getLpoDtlRow.get("DEPARTMENT")));
											lpoDt.setVesselCode(String.valueOf(getLpoDtlRow.get("VESSEL_SHORT_NAME")));

											lpoDt.setVoyageNo("");
											lpoDt.setService("");
											lpoDt.setIndexVal(nextVal);

											if (strExchRate != null && !strExchRate.isEmpty() && Float.parseFloat(strExchRate) > 0) {
												saveLpoDtl(lpoDt, lpoNo);
												succ = "success";
											}
											nextVal = nextVal + 1;
										}

									}

								}
							} else {
								succ += danaosObj.getLpoCode() + ": Exchange Rate not available for LPO date:" + danaosObj.getLpoDate() + ", ";
							}
						}
					}

				}
			}

		} catch (DataAccessException e) {
			System.out.println(e);
		//	//LOGGER.error("Error in LPO List", e);

		}
		return succ;
	}

	private String getCompanyBasedOnVessel(String sVesselCode) {
		String sCompanyCode = "";
		List<Map<String, Object>> objRow = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getVesselCompany, new Object[] { sVesselCode.trim() });

		for (Map row : objRow) {
			sCompanyCode = (String) row.get("COMPANY_CODE");
		}
		return sCompanyCode;
	}

	public String saveLpoHdr(LpoBean lpoBean, String userId) throws SQLException {
		SimpleDateFormat sdfmt1 = new SimpleDateFormat("dd/MM/yyyy");
		Date date = new Date();
		String iwslpoDate = sdfmt1.format(date);
		int count = jdbcTemplate.queryForObject(DanaosToSimaMigrationQueryUtil.GET_LPO_COUNT,new Object[]{
				
				lpoBean.getMigratedLpoDate(),lpoBean.getSupplierCode(),lpoBean.getCurrency(),lpoBean.getDescription() + " " + lpoBean.getLpoDate(),lpoBean.getCompanyCode(), lpoBean.getAmountUsd()}, Integer.class);
		if(count ==0){
		
		jdbcTemplate.update(DanaosToSimaMigrationQueryUtil.insertLpoHDR, new Object[] { lpoBean.getLpoNo(), lpoBean.getMigratedLpoDate(), lpoBean.getSupplierCode(),
				lpoBean.getCurrency(), lpoBean.getExchangeRate(), lpoBean.getDescription() + " " + lpoBean.getLpoDate(), lpoBean.getAmountLocal(),
				lpoBean.getAmountUsd(), lpoBean.getCompanyCode(), userId, lpoBean.getRefNo() });
		
		jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
				AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG,
				lpoBean.getLpoNo(),lpoBean.getCurrency(),
				lpoBean.getExchangeRate(),0,lpoBean.getAmountLocal(),
				0, lpoBean.getAmountUsd(),"INSERT", 
				CommonUtil.stringToSqlDate(lpoBean.getMigratedLpoDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
				lpoBean.getCompanyCode(),null,
				lpoBean.getDescription() + " " + lpoBean.getLpoDate(),null,
				null,
				lpoBean.getRefNo()});
	
		
		}else{
			
		}
		/*final String cbpHeaderProcedureCall = "{ call HEADER_GENERAL_LEDGER_NEW(?,?,?,"
				+ "?,?,?,?,?,?,?,to_date(?,'dd-mm-yy'),?,?,?,?,?,to_date(?,'dd-mm-yy'),? )}";
		Connection conn = jdbcTemplate.getDataSource().getConnection();
		CallableStatement cs = conn.prepareCall(cbpHeaderProcedureCall);
		cs.setString(1, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH);
		cs.setString(2, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG);
		cs.setString(3, lpoBean.getLpoNo());
		cs.setString(4, lpoBean.getCurrency());
		cs.setDouble(5, lpoBean.getExchangeRate());
		cs.setDouble(6, 0);
		cs.setDouble(7, lpoBean.getAmountLocal());
		cs.setDouble(8, 0);
		cs.setDouble(9, lpoBean.getAmountUsd());
		cs.setString(10, "INSERT");
		cs.setString(11, iwslpoDate);
		cs.setInt(12, 0);
		cs.setString(13, lpoBean.getCompanyCode());
		cs.setString(14, null);
		cs.setString(15, lpoBean.getDescription() + " " + lpoBean.getLpoDate());
		cs.setString(16, null);
		cs.setString(17, null);
		cs.setString(18, lpoBean.getRefNo());
		cs.execute();*/

		return lpoBean.getLpoNo();
	}

	public String saveLpoDtl(LpoBean lpoBean, String lpoNo) throws SQLException {
		String succ = "";
		// lpo_no,ACCT_NAME,ACCT_DETAILS,CURRENCY,EXCHANGE_RATE,AMOUNT_LOCAL,AMOUNT_USD,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,company,DEPARTMENT,vessel,voyage,SECTOR
		System.out.println("lpoBean.getExchangeRate()-----------"+lpoBean.getExchangeRate());
		jdbcTemplate.update(
				DanaosToSimaMigrationQueryUtil.insertLpoDTL,
				new Object[] { lpoNo, lpoBean.getAcctHeadCode(), lpoBean.getShortDetails(), lpoBean.getCurrency(), lpoBean.getExchangeRate(),
						lpoBean.getAmountLocal(), lpoBean.getAmountUsd(), lpoBean.getSubGroupAcctCode(), lpoBean.getIndexVal(),
						lpoBean.getSupplierCode(), lpoBean.getCompanyCode(), lpoBean.getDepartment(), lpoBean.getVesselCode(), lpoBean.getVoyageNo(),
						lpoBean.getService(), lpoBean.getRefNo() });
		return succ;

	}

	@Override
	public DanaosToSimaMigrationResultBean savePin(String userId, DanaosToSimaMigrationBean danaosToSimaMigrationLPOBean) throws CustomException, SQLException {
		String succ = "";
		DanaosToSimaMigrationResultBean resultBean =new DanaosToSimaMigrationResultBean();
	try {

			String pinNo = null;

			DanaosToSimaMigrationBean danaosToSimaMigrationBean = danaosToSimaMigrationLPOBean;
			List<Map<String, Object>> lpoHdrRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getInvoiceHdr,
					new Object[] { danaosToSimaMigrationBean.getInvoiceCode().trim() });
//			System.out.println("jdbcTemplate.getFetchSize()=" + jdbcTemplate.getFetchSize());
			for (Map row : lpoHdrRows) {
				pinNo = generatePinCode(userId, AccountsConstants.OWNERS_COMPANY_CODE,danaosToSimaMigrationLPOBean.getMigratedPINDate());
				String danaosInvNo = String.valueOf(row.get("INVOICE_NO"));
				String iwsSupplierName = (String) row.get("SUPPLIER_NAME");
				List<Map<String, Object>> vendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getSimatechSupplierCode,
						new Object[] { iwsSupplierName.trim() });
				String supplierCode = null;
				if (vendorRows.size() > 0) {
					for (Map vendorRow : vendorRows) {
						supplierCode = String.valueOf(vendorRow.get("IWS_SUPPLIER_CODE"));
					}
				} else {
					List<Map<String, Object>> mapedVendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getMappedDanaosVendorCode,
							new Object[] { iwsSupplierName.trim() });

					for (Map mapedVendorRow : mapedVendorRows) {
						supplierCode = String.valueOf(mapedVendorRow.get("IWS_SUPPLIER_CODE"));
					}
				}
				String purchaseNo = null;
				String companyCode = null;
				List<Map<String, Object>> lpoRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLPONo,
						new Object[] { String.valueOf(row.get("ORDER_CODE")) });
				if (lpoRows.size() > 0) {
					for (Map mapedVendorRow : lpoRows) {
						purchaseNo = String.valueOf(mapedVendorRow.get("LPO_NO"));
						companyCode = String.valueOf(mapedVendorRow.get("COMPANY_CODE"));
					}
				} else {
					purchaseNo = String.valueOf(row.get("ORDER_CODE"));
					String sVesselName = (String) row.get("VESSEL_NAME");
					companyCode = getCompanyBasedOnVessel(sVesselName);
				}
				if (supplierCode != null && !supplierCode.trim().isEmpty()) {
					String pinDate = String.valueOf(row.get("INVOICE_FINAL_DATE"));

					String strExchRate = String.valueOf(row.get("exchange_rate"));
					double exchangeRate = 0;
					if (strExchRate != null && !strExchRate.isEmpty() && !strExchRate.equalsIgnoreCase("null") && Float.parseFloat(strExchRate) > 0) {
						exchangeRate = Double.parseDouble(strExchRate);

					//	String partyInvoiceNo = String.valueOf(row.get("REFERENCE"));
						double invAmount = Double.parseDouble((row.get("total_amount")).toString());
						double discountAmount = Double.parseDouble((row.get("discountAmount")).toString());

						double totalAmt = invAmount - discountAmount;

						double totalAmtUsd = (totalAmt / exchangeRate);
						// code modified for inter company transaction

						PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
						SimpleDateFormat sf = new SimpleDateFormat("dd/MM/yyyy");
						Date date = new Date();
						String sCurrentDate = danaosToSimaMigrationLPOBean.getMigratedPINDate();
						
						objPurchaseInvoiceListBean.setPuchaseInvoiceDate(sCurrentDate);
						objPurchaseInvoiceListBean.setPurchaseOrderNo(purchaseNo);
						objPurchaseInvoiceListBean.setSupplier(supplierCode);
						objPurchaseInvoiceListBean.setDueDate(sCurrentDate);
						objPurchaseInvoiceListBean.setCurrency(String.valueOf(row.get("INVOICE_CURRENCY")));
						objPurchaseInvoiceListBean.setExchangeRate(exchangeRate);
						objPurchaseInvoiceListBean.setPartyInvoiceNo(danaosToSimaMigrationBean.getReferenceCode());
						objPurchaseInvoiceListBean.setPartyInvoiceDate(pinDate);
						objPurchaseInvoiceListBean.setBcAmount(totalAmtUsd);
						objPurchaseInvoiceListBean.setTcAmount(totalAmt);
						objPurchaseInvoiceListBean.setCompany(AccountsConstants.OWNERS_COMPANY_CODE);
						objPurchaseInvoiceListBean.setDescription(String.valueOf(row.get("SHORT_SHORT_NAME")) + "-" + danaosToSimaMigrationBean.getReferenceCode());
						objPurchaseInvoiceListBean.setDanaosInvoiceNo(danaosInvNo);
						if (pinNo != null && !pinNo.trim().isEmpty()) {

							String shortDesc = "LPO No.: " + purchaseNo + ", Danaos Order code: " + String.valueOf(row.get("ORDER_CODE"))
									+ ", Danaos Invoice No.: " + danaosInvNo;
							String subGroupAccHead = "", accountHead = "";
							accountHead = AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH;
							subGroupAccHead = AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG;

							List<PurchaseInvoiceDetailBean> lDetail = new ArrayList<>();
							PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
							objPurchaseInvoiceDetailBean.setAccountHeadCode(accountHead);
							objPurchaseInvoiceDetailBean.setSubGrpCode(subGroupAccHead);
							objPurchaseInvoiceDetailBean.setShortDetail(shortDesc);
							objPurchaseInvoiceDetailBean.setCurrency(String.valueOf(row.get("INVOICE_CURRENCY")));
							objPurchaseInvoiceDetailBean.setExchangeRate(exchangeRate);
							objPurchaseInvoiceDetailBean.setBcAmount(totalAmtUsd);
							objPurchaseInvoiceDetailBean.setTcAmount(totalAmt);
							objPurchaseInvoiceDetailBean.setCompanyCode(companyCode);
							objPurchaseInvoiceDetailBean.setVesselCode(String.valueOf(row.get("VESSEL_SHORT_NAME")));
							objPurchaseInvoiceDetailBean.setSiNo(1);
							objPurchaseInvoiceDetailBean.setDepartmentCode(String.valueOf(row.get("DEPARTMENT")));
							lDetail.add(objPurchaseInvoiceDetailBean);

							/*
							 * List<Map<String, Object>> pinDtlRows =
							 * jdbcTemplate
							 * .queryForList(DanaosToSimaMigrationQueryUtil
							 * .getInvoiceDtl, new Object[] {
							 * danaosToSimaMigrationBean.getInvoiceCode().trim()
							 * });
							 * 
							 * int serialNo = 1; for (Map pinDtlRow :
							 * pinDtlRows) { String shortDesc = (String)
							 * pinDtlRow.get("ITEM_SHORT_DESC"); String
							 * subGroupAccHead = "", accountHead = ""; String
							 * department = (String)
							 * pinDtlRow.get("DEPARTMENT_NAME"); accountHead =
							 * AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH;
							 * subGroupAccHead =
							 * AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG;
							 * 
							 * double invoicePrice =
							 * convertToDouble(String.valueOf
							 * (pinDtlRow.get("INVOICE_PRICE"))); double
							 * invoiceQty =
							 * convertToInteger(String.valueOf(pinDtlRow
							 * .get("INVOICE_QTY"))); double invDisPercent =
							 * convertToDouble
							 * (String.valueOf(pinDtlRow.get("INVOICE_DISCOUNT"
							 * ))); double invoiceTotAmt = invoicePrice *
							 * invoiceQty; double invDisAmt = (invDisPercent /
							 * 100) * invoiceTotAmt;
							 * 
							 * double invoiceAmt = invoiceTotAmt - invDisAmt;
							 * double usdAmt = 0; // if (invoiceAmt > 0) {
							 * usdAmt = (invoiceAmt / exchangeRate); // }
							 * 
							 * PurchaseInvoiceDetailBean
							 * objPurchaseInvoiceDetailBean = new
							 * PurchaseInvoiceDetailBean();
							 * objPurchaseInvoiceDetailBean
							 * .setAccountHeadCode(accountHead);
							 * objPurchaseInvoiceDetailBean
							 * .setSubGrpCode(subGroupAccHead);
							 * objPurchaseInvoiceDetailBean
							 * .setShortDetail(shortDesc);
							 * objPurchaseInvoiceDetailBean.setCurrency((String)
							 * pinDtlRow.get("INVOICE_CURRENCY"));
							 * objPurchaseInvoiceDetailBean
							 * .setExchangeRate(exchangeRate);
							 * objPurchaseInvoiceDetailBean.setBcAmount(usdAmt);
							 * objPurchaseInvoiceDetailBean
							 * .setTcAmount(invoiceAmt);
							 * objPurchaseInvoiceDetailBean
							 * .setCompanyCode(companyCode);
							 * objPurchaseInvoiceDetailBean
							 * .setVesselCode((String)
							 * pinDtlRow.get("VESSEL_SHORT_NAME"));
							 * objPurchaseInvoiceDetailBean.setSiNo(serialNo);
							 * lDetail.add(objPurchaseInvoiceDetailBean);
							 * serialNo = serialNo + 1; }
							 */
							objPurchaseInvoiceListBean.setPuchaseInvoiceNo(pinNo);
							objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetail);
							boolean isSuccess = objPurchaseInvoiceDAO.addDanosPurchaseInvoice(objPurchaseInvoiceListBean);

							if (isSuccess)
								succ = "Success";
							// code ended for inter company transaction
							// code implemented for reconcile the
							// advance payment from danos-Kannan

							// Checking and Fetching the advance amount
							// paid for the supplier and get company

							// code commented on 30/01/2018
//							List<Map<String, Object>> advanceAmountRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getAdvanceAmount,
//									new Object[] { purchaseNo, supplierCode });
//							if (advanceAmountRows.size() > 0) {
//								double dAdvanceAmount = 0.0;
//								String sCompanyCode = "";
//								String sVoucherNo = "";
//								String sCurrency = "";
//								double dExchangeRate = 1.0;
//								for (Map mapAdvanceAmount : advanceAmountRows) {
//									try {
//										if (mapAdvanceAmount.get("BC_AMOUNT") != null) {
//											BigDecimal bd = (BigDecimal) mapAdvanceAmount.get("BC_AMOUNT");
//											dAdvanceAmount = bd.doubleValue();
//										} else {
//											dAdvanceAmount = 0.0;
//										}
//										if (mapAdvanceAmount.get("COMPANY") == null) {
//											sCompanyCode = AccountsConstants.OWNERS_COMPANY_CODE;
//										} else {
//											sCompanyCode = (String) mapAdvanceAmount.get("COMPANY");
//										}
//										sVoucherNo = (String) mapAdvanceAmount.get("VOUCHER_NO");
//										sCurrency = (String) mapAdvanceAmount.get("CURRENCY");
//										if (mapAdvanceAmount.get("CONVERSION_RATE") != null) {
//											BigDecimal bd = (BigDecimal) mapAdvanceAmount.get("CONVERSION_RATE");
//											dExchangeRate = bd.doubleValue();
//										} else {
//											dExchangeRate = 1.0;
//										}
//
//									} catch (Exception e) {
//										e.printStackTrace();
//									}
//
//								}
//
//								String journalNumber = generateJournalVoucherNumber(sCompanyCode,sCurrentDate);
//
//								String refernceNo = getRefernceNo(sCompanyCode, journalNumber);
//								DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
//								Date dateobj = new Date();
//								String journalDate = df.format(dateobj);
//
//								int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber,
//										sCurrentDate, AccountsConstants.ADVANCE_TO_SUPPLIER_NARRATION, userId, sCompanyCode, refernceNo });
//
//								if (iJvHdr > 0)
//									saveJournalVoucherDetail(journalNumber, supplierCode, dAdvanceAmount, journalDate, sCompanyCode, sCurrency,
//											dExchangeRate, refernceNo);
//
//								// creating the payment order with
//								// approved
//								// status
//
//								UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//								String sLocation = getLocationForCompany(sCompanyCode);
//								String sLocationCode = sLocation.substring(0, 2);
//								String sIndexCode = "";
//
//								if (!"DU".equals(sLocationCode)) {
//									sIndexCode = sLocationCode + "POR";
//								} else {
//									sIndexCode = "POR";
//								}
//								String sPaymentNo = "";
////								try {
//									sPaymentNo = generatePaymentOrderNo(sIndexCode, sIndexCode.length() + 1);
//									JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//									jdbcTemplate.update(PaymentInformationQueryUtil.SAVE_ADVANCE_PAYMENT_ORDER, new Object[] { sPaymentNo, pinNo,
//											sCurrentDate, dAdvanceAmount, userDetails.getUserId(), userDetails.getUserId(), dAdvanceAmount,
//											sCompanyCode });
//							/*	} catch (DataAccessException e) {
//									//LOGGER.error("Error in get Order List", e);
//								}*/
//
//								// updating payment reference from LPO
//								// to
//								// Payment order
//
//								jdbcTemplate.update(PaymentInformationQueryUtil.UPDATE_CBP_DTL, new Object[] { sPaymentNo, purchaseNo, supplierCode,
//										sVoucherNo });
//
//							} else {
//								// No allocation will be done here
//							}
						}
					} else {
						succ += danaosInvNo + ": Exchange Rate not available for PIN date:" + pinDate + ", ";
					}
				} else {
					succ += iwsSupplierName + ":Danos Supplier is not mapped with Sima!";
				}

			}
			resultBean.setCode(pinNo);
			resultBean.setMessage(succ);
			
		} catch (DataAccessException e) {
			System.out.println(e);
		//	//LOGGER.error("Error in LPO List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return resultBean;
	}

	@Override
	public String savePinList(String userId, List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean) throws CustomException, SQLException {
		String succ = "";
		try {

			String pinNo = null;
			for (int i = 0; i < lDanaosToSimaMigrationLPOBean.size(); i++) {
				DanaosToSimaMigrationBean danaosToSimaMigrationBean = lDanaosToSimaMigrationLPOBean.get(i);
				if (danaosToSimaMigrationBean.isInvoiceCheck()) {
					SimpleDateFormat sf = new SimpleDateFormat("dd/MM/yyyy");
					Date date = new Date();
					String sCurrentDate = sf.format(date);
					List<Map<String, Object>> lpoHdrRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getInvoiceHdr,
							new Object[] { danaosToSimaMigrationBean.getInvoiceCode().trim() });
					System.out.println("jdbcTemplate.getFetchSize()=" + jdbcTemplate.getFetchSize());
					for (Map row : lpoHdrRows) {
						pinNo = generatePinCode(userId, AccountsConstants.OWNERS_COMPANY_CODE,sCurrentDate);
						String danaosInvNo = String.valueOf(row.get("INVOICE_NO"));
						String iwsSupplierName = (String) row.get("SUPPLIER_NAME");
						List<Map<String, Object>> vendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getSimatechSupplierCode,
								new Object[] { iwsSupplierName.trim() });
						String supplierCode = null;
						if (vendorRows.size() > 0) {
							for (Map vendorRow : vendorRows) {
								supplierCode = String.valueOf(vendorRow.get("IWS_SUPPLIER_CODE"));
							}
						} else {
							List<Map<String, Object>> mapedVendorRows = jdbcTemplate.queryForList(
									DanaosToSimaMigrationQueryUtil.getMappedDanaosVendorCode, new Object[] { iwsSupplierName.trim() });

							for (Map mapedVendorRow : mapedVendorRows) {
								supplierCode = String.valueOf(mapedVendorRow.get("IWS_SUPPLIER_CODE"));
							}
						}
						String purchaseNo = null;
						String companyCode = null;
						List<Map<String, Object>> lpoRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLPONo,
								new Object[] { String.valueOf(row.get("ORDER_CODE")) });
						for (Map mapedVendorRow : lpoRows) {
							purchaseNo = String.valueOf(mapedVendorRow.get("LPO_NO"));
							companyCode = String.valueOf(mapedVendorRow.get("COMPANY_CODE"));
						}
						if (supplierCode != null && !supplierCode.trim().isEmpty()) {
							String pinDate = String.valueOf(row.get("INVOICE_FINAL_DATE"));

							String strExchRate = String.valueOf(row.get("exchange_rate"));
							double exchangeRate = 0;
							if (strExchRate != null && !strExchRate.isEmpty() && !strExchRate.equalsIgnoreCase("null")
									&& Float.parseFloat(strExchRate) > 0) {
								exchangeRate = Double.parseDouble(strExchRate);

								String partyInvoiceNo = String.valueOf(row.get("REFERENCE"));
								String totAmts = String.valueOf(row.get("total_amount"));
								double totalAmt = 0;
								if (totAmts != null && !totAmts.equalsIgnoreCase("null")) {
									totalAmt = Double.parseDouble(totAmts);
								}
								double totalAmtUsd = (totalAmt / exchangeRate);
								// code modified for inter company transaction

								PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
								
								objPurchaseInvoiceListBean.setPuchaseInvoiceDate(sCurrentDate);
								objPurchaseInvoiceListBean.setPurchaseOrderNo(purchaseNo);
								objPurchaseInvoiceListBean.setSupplier(supplierCode);
								objPurchaseInvoiceListBean.setDueDate(sCurrentDate);
								objPurchaseInvoiceListBean.setCurrency(String.valueOf(row.get("INVOICE_CURRENCY")));
								objPurchaseInvoiceListBean.setExchangeRate(exchangeRate);
								objPurchaseInvoiceListBean.setPartyInvoiceNo(partyInvoiceNo);
								objPurchaseInvoiceListBean.setPartyInvoiceDate(pinDate);
								objPurchaseInvoiceListBean.setBcAmount(totalAmtUsd);
								objPurchaseInvoiceListBean.setTcAmount(totalAmt);
								objPurchaseInvoiceListBean.setCompany(companyCode);
								objPurchaseInvoiceListBean.setDescription(String.valueOf(row.get("SHORT_SHORT_NAME")) + "-" + partyInvoiceNo);
								objPurchaseInvoiceListBean.setDanaosInvoiceNo(danaosInvNo);
								if (pinNo != null && !pinNo.trim().isEmpty()) {

									List<Map<String, Object>> pinDtlRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getInvoiceDtl,
											new Object[] { danaosToSimaMigrationBean.getInvoiceCode().trim() });
									List<PurchaseInvoiceDetailBean> lDetail = new ArrayList<>();
									for (Map pinDtlRow : pinDtlRows) {
										String shortDesc = (String) pinDtlRow.get("ITEM_SHORT_DESC");
										String subGroupAccHead = "", accountHead = "";
										String department = (String) pinDtlRow.get("DEPARTMENT_NAME");
										accountHead = AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH;
										subGroupAccHead = AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG;

										double invoicePrice = convertToDouble(String.valueOf(pinDtlRow.get("INVOICE_PRICE")));
										int invoiceQty = convertToInteger(String.valueOf(pinDtlRow.get("INVOICE_QTY")));
										double invoiceAmt = invoicePrice * invoiceQty;
										double usdAmt = 0;
										if (invoiceAmt > 0) {
											usdAmt = (invoiceAmt / exchangeRate);
										}

										PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
										objPurchaseInvoiceDetailBean.setAccountHeadCode(accountHead);
										objPurchaseInvoiceDetailBean.setSubGrpCode(subGroupAccHead);
										objPurchaseInvoiceDetailBean.setShortDetail(shortDesc);
										objPurchaseInvoiceDetailBean.setCurrency((String) pinDtlRow.get("INVOICE_CURRENCY"));
										objPurchaseInvoiceDetailBean.setExchangeRate(exchangeRate);
										objPurchaseInvoiceDetailBean.setBcAmount(usdAmt);
										objPurchaseInvoiceDetailBean.setTcAmount(invoiceAmt);
										objPurchaseInvoiceDetailBean.setCompanyCode(AccountsConstants.OWNERS_COMPANY_CODE);
										objPurchaseInvoiceDetailBean.setVesselCode((String) pinDtlRow.get("VESSEL_SHORT_NAME"));
										objPurchaseInvoiceDetailBean.setSiNo(1);

										lDetail.add(objPurchaseInvoiceDetailBean);

									}
									objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetail);
									objPurchaseInvoiceListBean.setPuchaseInvoiceNo(pinNo);
									boolean isSuccess = objPurchaseInvoiceDAO.addDanosPurchaseInvoice(objPurchaseInvoiceListBean);

									if (isSuccess)
										succ = "Purchase invoice saved successfully.";
									// code ended for inter company transaction
									// code implemented for reconcile the
									// advance payment from danos-Kannan

									// Checking and Fetching the advance amount
									// paid for the supplier and get company

									List<Map<String, Object>> advanceAmountRows = jdbcTemplate.queryForList(
											DanaosToSimaMigrationQueryUtil.getAdvanceAmount, new Object[] { purchaseNo, supplierCode });
									if (advanceAmountRows.size() > 0) {
										double dAdvanceAmount = 0.0;
										String sCompanyCode = "";
										String sVoucherNo = "";
										String sCurrency = "";
										double dExchangeRate = 1.0;
										for (Map mapAdvanceAmount : advanceAmountRows) {
											try {
												if (mapAdvanceAmount.get("BC_AMOUNT") != null) {
													BigDecimal bd = (BigDecimal) mapAdvanceAmount.get("BC_AMOUNT");
													dAdvanceAmount = bd.doubleValue();
												} else {
													dAdvanceAmount = 0.0;
												}
												if (mapAdvanceAmount.get("COMPANY") == null) {
													sCompanyCode = AccountsConstants.OWNERS_COMPANY_CODE;
												} else {
													sCompanyCode = (String) mapAdvanceAmount.get("COMPANY");
												}
												sVoucherNo = (String) mapAdvanceAmount.get("VOUCHER_NO");
												sCurrency = (String) mapAdvanceAmount.get("CURRENCY");
												if (mapAdvanceAmount.get("CONVERSION_RATE") != null) {
													BigDecimal bd = (BigDecimal) mapAdvanceAmount.get("CONVERSION_RATE");
													dExchangeRate = bd.doubleValue();
												} else {
													dExchangeRate = 1.0;
												}

											} catch (Exception e) {
												e.printStackTrace();
											}

										}

										String journalNumber = generateJournalVoucherNumber(sCompanyCode,sCurrentDate);
										String refernceNo = getRefernceNo(sCompanyCode, journalNumber);
										DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
										Date dateobj = new Date();
										String journalDate = df.format(dateobj);

										int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] {
												journalNumber, journalDate, AccountsConstants.ADVANCE_TO_SUPPLIER_NARRATION, userId, sCompanyCode,
												refernceNo });

										if (iJvHdr > 0)
											saveJournalVoucherDetail(journalNumber, supplierCode, dAdvanceAmount, journalDate, sCompanyCode,
													sCurrency, dExchangeRate, refernceNo);

										// creating the payment order with
										// approved
										// status

										UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
										String sLocation = getLocationForCompany(sCompanyCode);
										String sLocationCode = sLocation.substring(0, 2);
										String sIndexCode = "";

										if (!"DU".equals(sLocationCode)) {
											sIndexCode = sLocationCode + "POR";
										} else {
											sIndexCode = "POR";
										}
										String sPaymentNo = "";
										try {
											sPaymentNo = generatePaymentOrderNo(sIndexCode, sIndexCode.length() + 1);
//											JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
											jdbcTemplate.update(PaymentInformationQueryUtil.SAVE_ADVANCE_PAYMENT_ORDER, new Object[] { sPaymentNo,
													pinNo, sCurrentDate, dAdvanceAmount, userDetails.getUserId(), userDetails.getUserId(),
													dAdvanceAmount, sCompanyCode });
										} catch (DataAccessException e) {
											System.out.println(e);
										//	//LOGGER.error("Error in get Order List", e);
										}

										// updating payment reference from LPO
										// to
										// Payment order

										jdbcTemplate.update(PaymentInformationQueryUtil.UPDATE_CBP_DTL, new Object[] { sPaymentNo, purchaseNo,
												supplierCode, sVoucherNo });

									} else {
										// No allocation will be done here
									}
								}
							} else {
								succ += danaosInvNo + ": Exchange Rate not available for PIN date:" + pinDate + ", ";
							}
						}

					}

				}
			}

			return succ;
		} catch (DataAccessException e) {
			System.out.println(e);
		//	//LOGGER.error("Error in LPO List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	public String generatePaymentOrderNo(String sIndexCode, int ilengthOfCode) {
		String sPaymentNo = "";
		String sStartNo=sIndexCode+"0001";
		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GENERATE_PAYMENT_NO, new Object[] {
				sStartNo,ilengthOfCode-1,sIndexCode,ilengthOfCode,sIndexCode+"%"});
		for (Map row : rows) {
			sPaymentNo = (String) row.get("PONUMBER");
		}
		return sPaymentNo;
	}

	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	public String generateJournalVoucherNumber(String sCompanyCode,String date) throws CustomException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
//			String[] dates= date.split("/");
			
		 
//			if(dates!=null && dates.length==3){
//				sCurrentYear=dates[2];
//			}
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_JOURNAL_NO_SIN,
						new Object[] { sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_JOURNAL_NO,
						new Object[] { sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
			System.out.println(e);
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

	private boolean saveJournalVoucherDetail(String sJournalNo, String sSubAccountCode, double dAdvanceAmount, String sJournalDate,
			String sCompanyCode, String sCurrency, double dExchangeRate, String refernceNo) {
		boolean flag = false;
		try {
			double TCAdvanceAmount = dAdvanceAmount * dExchangeRate;
			// Credit Entry for ADVANCE TO SUPPLIER
			int iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { sJournalNo,
					AccountsConstants.ADVANCE_TO_SUPPLIER_AH, sCurrency, dExchangeRate, 0.0, TCAdvanceAmount,
					AccountsConstants.ADVANCE_TO_SUPPLIER_NARRATION, AccountsConstants.LOAN_AND_ADVANCES_SG, 0, dAdvanceAmount, 1, sSubAccountCode,
					sCompanyCode, refernceNo });

			// Debit Entry for TRADE CREDITORS
			iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { sJournalNo,
					AccountsConstants.TRADE_CREDITORS_AH, sCurrency, dExchangeRate, TCAdvanceAmount, 0.0,
					AccountsConstants.ADVANCE_TO_SUPPLIER_NARRATION, AccountsConstants.TRADE_CREDITORS_SG, dAdvanceAmount, 0.0, 2, sSubAccountCode,
					sCompanyCode, refernceNo });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Journal Voucher Detail Records!", e);
		}
		return flag;
	}

	public String savePinHdr(PinBean pinBean, String userId, String danaosInvNo) throws SQLException {
		SimpleDateFormat sdfmt1 = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String currentDt = sdfmt1.format(date);
		String purchaseNo = checkNull(pinBean.getPurchaseNo());

		jdbcTemplate.update(DanaosToSimaMigrationQueryUtil.insertHDR, new Object[] { pinBean.getPinNo(), purchaseNo, pinBean.getSupplierCode(),
				pinBean.getPinDate(), pinBean.getCurrency(), pinBean.getExchangeRate(), pinBean.getDescription(), pinBean.getPartyInvoiceNo(),
				pinBean.getPinDate(), pinBean.getAmountLocal(), pinBean.getAmountUsd(), pinBean.getCompanyCode(), userId, danaosInvNo });

		
		jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
				AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,
				pinBean.getPinNo(),pinBean.getCurrency(),
				pinBean.getExchangeRate(),0,pinBean.getAmountLocal(),
				0, pinBean.getAmountUsd(),"INSERT", 
				CommonUtil.stringToSqlDate(currentDt,CommonUtil.DISPLAY_DATE_FORMAT1),0,
				pinBean.getCompanyCode(),null,
				pinBean.getDescription(),null,
				null,
				null});
		
		/*Connection connection = jdbcTemplate.getDataSource().getConnection();
		CallableStatement cs = connection.prepareCall("{ call HEADER_GENERAL_LEDGER(?,?,?," + "?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?,?,? )}");
		cs.setString(1, AccountsConstants.TRADE_CREDITORS_AH);
		cs.setString(2, AccountsConstants.TRADE_CREDITORS_SG);
		cs.setString(3, pinBean.getPinNo());
		cs.setString(4, pinBean.getCurrency());
		cs.setInt(5, 1);
		cs.setDouble(6, 0);
		cs.setDouble(7, pinBean.getAmountLocal());
		cs.setDouble(8, 0);
		cs.setDouble(9, pinBean.getAmountUsd());
		cs.setString(10, "INSERT");
		cs.setString(11, currentDt);
		cs.setInt(12, 0);
		cs.setString(13, pinBean.getCompanyCode());
		cs.setString(14, pinBean.getSupplierCode());
		cs.execute();*/

		return pinBean.getPinNo();
	}

	public String savePinDtl(PinBean pinBean, String vesselAccount) throws SQLException {
		String succ = "";
		String deptId = pinBean.getDepartment();
		if (deptId == null) {
			deptId = "NULL";
		}
		jdbcTemplate.update(
				DanaosToSimaMigrationQueryUtil.insertDTL,
				new Object[] { pinBean.getPinNo(), pinBean.getAcctHeadCode(), pinBean.getShortDetails(), pinBean.getCurrency(),
						pinBean.getAmountLocal(), pinBean.getAmountUsd(), deptId, checkNull(pinBean.getVesselCode()),
						checkNull(pinBean.getVoyageNo()), checkNull(pinBean.getService()), pinBean.getSubGroupAcctCode(), pinBean.getIndexVal(),
						pinBean.getExchangeRate(), pinBean.getCompanyCode() });

		return succ;

	}

	@Override
	public PurchaseInvoiceListBean getPurchaseInvoiceDetail(String sPurchaseInvoiceNo, String companyCode, String userId) {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {
			objPurchaseInvoiceListBean = getPurchaseInvoiceHeaderDetail(sPurchaseInvoiceNo);
			objPurchaseInvoiceListBean.setCompany(companyCode);
			List<PurchaseInvoiceDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getPurchaseInvoiceDetailList(sPurchaseInvoiceNo);
			objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetailList);

		} catch (CustomException e) {
			//LOGGER.error("Error in Get lSubAccountList List", e);
		}

		return objPurchaseInvoiceListBean;
	}

	private PurchaseInvoiceListBean getPurchaseInvoiceHeaderDetail(String sPurchaseInvoiceNo) throws CustomException {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {

			objPurchaseInvoiceListBean.setPuchaseInvoiceNo(sPurchaseInvoiceNo);

			// DanaosToSimaMigrationBean danaosToSimaMigrationBean = new
			// DanaosToSimaMigrationBean();
			List<Map<String, Object>> lpoHdrRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getInvoiceHdr,
					new Object[] { sPurchaseInvoiceNo.trim() });
			System.out.println("jdbcTemplate.getFetchSize()=" + jdbcTemplate.getFetchSize());
			for (Map row : lpoHdrRows) {
				// PinBean pin = new PinBean();
				String iwsSupplierName = (String) row.get("SUPPLIER_NAME");
				// pinNo = generatePinCode(userId);
				// pin.setPinNo(pinNo);
				List<Map<String, Object>> vendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getVendorCode,
						new Object[] { iwsSupplierName.trim() });
				String supplierCode = null;
				if (vendorRows.size() > 0) {
					for (Map vendorRow : vendorRows) {
						supplierCode = (String) vendorRow.get("VENDOR_CODE");
					}
				} else {
					List<Map<String, Object>> mapedVendorRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getMappedDanaosVendorCode,
							new Object[] { iwsSupplierName.trim() });

					for (Map mapedVendorRow : mapedVendorRows) {
						supplierCode = (String) mapedVendorRow.get("IWS_SUPPLIER_CODE");
					}
				}

				List<Map<String, Object>> lpoRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLPONo,
						new Object[] { String.valueOf(row.get("ORDER_CODE")) });
				String purchaseNo = null;

				for (Map lpoRow : lpoRows) {
					purchaseNo = (String) lpoRow.get("LPO_NO");
				}
				String pinDate = (String) row.get("current_dt");
				objPurchaseInvoiceListBean.setPuchaseInvoiceDate(pinDate);
				if (supplierCode != null && !supplierCode.trim().isEmpty()) {
					objPurchaseInvoiceListBean.setPurchaseOrderNo(purchaseNo);
					String partyInvDate = (String) row.get("INVOICE_FINAL_DATE");
					objPurchaseInvoiceListBean.setPartyInvoiceDate(partyInvDate);

					objPurchaseInvoiceListBean.setSupplier(supplierCode);
					objPurchaseInvoiceListBean.setCurrency((String) row.get("INVOICE_CURRENCY"));
					String strExchRate = (String) row.get("exchange_rate");
					double exchangeRate = 1;
					if (strExchRate != null && !strExchRate.isEmpty() && Float.parseFloat(strExchRate) > 0) {
						exchangeRate = Double.parseDouble(strExchRate);
					}
					objPurchaseInvoiceListBean.setExchangeRate(exchangeRate);
					// String danaosInvNo = (String)
					// row.get("INVOICE_NO");
					String partyInvoiceNo = (String) row.get("REFERENCE");
					objPurchaseInvoiceListBean.setDescription((String) row.get("SHORT_SHORT_NAME") + "-" + partyInvoiceNo);
					objPurchaseInvoiceListBean.setPartyInvoiceNo(partyInvoiceNo);
					double totalAmt = Double.parseDouble(String.valueOf(row.get("total_amount")));
					double totalAmtUsd = (totalAmt / exchangeRate);
					objPurchaseInvoiceListBean.setTcAmount(totalAmt);
					objPurchaseInvoiceListBean.setBcAmount(totalAmtUsd);
					// pin.setVesselCode((String) row.get("VESSEL_CODE"));
					// purchaseInvoiceHDR.setCompanyName1(locationid);

				}

			}

			/*
			 * objPurchaseInvoiceListBean =
			 * jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil
			 * .GET_PURCHASE_INVOICE_HDR, new Object[] { sPurchaseInvoiceNo },
			 * new BeanPropertyRowMapper<PurchaseInvoiceListBean>(
			 * PurchaseInvoiceListBean.class));
			 * objPurchaseInvoiceListBean.setSubAccountCodeList
			 * (getSubAccountList());
			 * objPurchaseInvoiceListBean.setpOList(getPurchaseNoEdit());
			 */
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objPurchaseInvoiceListBean;
	}

	public List<PurchaseInvoiceDetailBean> getPurchaseInvoiceDetailList(String purchaseInvoiceNo) throws CustomException {
		List<PurchaseInvoiceDetailBean> dtlDataList = new ArrayList<>();
		try {

			List<Map<String, Object>> pinDtlRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getInvoiceDtl,
					new Object[] { purchaseInvoiceNo });

			for (Map pinDtlRow : pinDtlRows) {
				PurchaseInvoiceDetailBean pinDetail = new PurchaseInvoiceDetailBean();
				String shortDesc = (String) pinDtlRow.get("ITEM_SHORT_DESC");
				String subGroupAccHead = "", accountHead = "";
				String department = (String) pinDtlRow.get("DEPARTMENT_NAME");

				accountHead = "50110008";
				subGroupAccHead = "5011";
				if (!accountHead.trim().isEmpty()) {

					pinDetail.setAccountHeadCode(accountHead);
					pinDetail.setShortDetail(shortDesc);
					pinDetail.setCurrency((String) pinDtlRow.get("INVOICE_CURRENCY"));
					// double
					// exchangeRate=rs4.getDouble("INVOICE_RATE");

					String strExchRate = (String) pinDtlRow.get("exchange_rate");
					double exchangeRate = 0;
					if (strExchRate != null && !strExchRate.isEmpty()) {
						exchangeRate = Double.parseDouble(strExchRate);
					}

					pinDetail.setExchangeRate(exchangeRate);
					double invoicePrice = convertToDouble(String.valueOf(pinDtlRow.get("INVOICE_PRICE")));
					int invoiceQty = convertToInteger(String.valueOf(pinDtlRow.get("INVOICE_QTY")));
					double invoiceAmt = invoicePrice * invoiceQty;
					double usdAmt = 0;
					if (invoiceAmt > 0) {
						usdAmt = (invoiceAmt / exchangeRate);
					}
					pinDetail.setTcAmount(invoiceAmt);
					pinDetail.setBcAmount(usdAmt);
					String vesselAccount = "";
					pinDetail.setVesselCode((String) pinDtlRow.get("VESSEL_SHORT_NAME"));
					pinDetail.setCompanyCode("C0001");
					/*
					 * List<Map<String, Object>> vesselAcctRows =
					 * jdbcTemplate.queryForList( DanaosToSimaMigrationQueryUtil
					 * .getVesselAccount, new Object[] {
					 * pin.getVesselCode().trim() }); for (Map vesselAcctRow :
					 * vesselAcctRows) { vesselAccount = (String)
					 * pinDtlRow.get("ACCT_HEAD_CODE"); }
					 */

					pinDetail.setSubAccountCode(subGroupAccHead);
					pinDetail.setSiNo(Integer.parseInt(String.valueOf(pinDtlRow.get("ITEM_SERIAL_NO"))));

					dtlDataList.add(pinDetail);
				}

			}

			/*
			 * dtlDataList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.
			 * GET_PURCHASE_INVOICE_DTL , new Object[] { purchaseInvoiceNo },
			 * new BeanPropertyRowMapper<PurchaseInvoiceDetailBean
			 * >(PurchaseInvoiceDetailBean.class));
			 */
		} catch (DataAccessException e) {
			System.out.println(e);
		//	//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	public String generateLpoCode(String userId, String companyCode,String migrateddate) {
		String PINId = null;
		String ID = "";
		String append = "";
		String query = "";
		String location = "";
		String lpoCode = "";
		int len;
		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
		Date date = new Date();
		System.out.println(date.getYear());
		String strDate = dateFormat.format(date);
		System.out.println(dateFormat.format(date));
		String fullYear = strDate.substring(0, 4);
		String datem[]=migrateddate.split("/");
		
		
		if(datem!=null && datem.length==3){
			fullYear=datem[2];
		}
		System.out.println(migrateddate +"--------------"+fullYear);
		

		List<Map<String, Object>> companyLocRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getCompanyLoc,
				new Object[] { companyCode });
		for (Map row : companyLocRows) {
			location = (String) row.get("location");
		}
		System.out.println("location"+location+"companyCode"+companyCode);
		String locationName = location.substring(0, 2);
		if (!"DU".equals(locationName)) {
			append = "LPOSH" + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
			len = append.length() + 1;
			/*query = "select '" + append + "' ";
			String generateInvoiceNo1_latest = "|| nvl(lpad(to_char(max(to_number(" + "substr(LPO_NO," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(LPO_NO," + len + ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max("
					+ "to_number(substr(LPO_NO," + len + ")))+1))),'0'),'00001') as lpo_no from " + "lpo_hdr where LPO_NO like ";
			query = query + generateInvoiceNo1_latest + "'" + append + "%'";*/
			
			query="SELECT CASE WHEN MAX(LPO_NO) IS NULL  THEN '"+append+"00001' ELSE '"+append+"'|| lpad(cast(max(cast(SUBSTRING(LPO_NO,8,12) as int)+1) as text),5,'0') END as lpo_no from " 
			+" LPO_HDR where LPO_NO like " +"'" + append + "%'";

		} else {
			append = "LPOSH" + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
			len = append.length() + 1;
			/*query = "select '" + append + "' ";
			String generateInvoiceNo_latest = "|| nvl(lpad(to_char(max(to_number(substr(" + "LPO_NO," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(LPO_NO," + len + ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char"
					+ "(max(to_number(substr(LPO_NO," + len + ")))+1))),'0'),'00001') as lpo_no " + " from LPO_hdr	where LPO_NO like ";
			query = query + generateInvoiceNo_latest + "'" + append + "%'";*/
			query="SELECT CASE WHEN MAX(LPO_NO) IS NULL  THEN '"+append+"00001' ELSE '"+append+"'|| lpad(cast(max(cast(SUBSTRING(LPO_NO,8,12) as int)+1) as text),5,'0') END as lpo_no from " 
					+" LPO_HDR where LPO_NO like " +"'" + append + "%'";
		}
		System.out.println("query=" + query);
		List<Map<String, Object>> lpoRows = jdbcTemplate.queryForList(query);
		for (Map row1 : lpoRows) {
			lpoCode = (String) row1.get("lpo_no");
		}
		System.out.println("lpoCode=" + lpoCode);
		return lpoCode;

	}

	public String generatePinCode(String userId, String companyCode,String migratedPINDate) {
		String PINId = "";
		String ID = "";
		String append = "";
		String query = "";
		String location = "";
		int len;
		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
		Date date = new Date();
		System.out.println(date.getYear());
		String strDate = dateFormat.format(date);
		System.out.println(dateFormat.format(date));
		
		String[] dates= migratedPINDate.split("/");
		
		String fullYear = strDate.substring(0, 4);
		if(dates!=null && dates.length==3){
			fullYear=dates[2];
		}
		List<Map<String, Object>> companyLocRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getCompanyLoc,
				new Object[] { companyCode });
		for (Map row : companyLocRows) {
			location = (String) row.get("location");
		}
		System.out.println("migratedPINDate"+migratedPINDate +"fullYear"+fullYear);
		String locationName = location.substring(0, 2);

		if (!"DU".equals(locationName)) {
			append = "MPINSH" + locationName + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
			len = append.length() + 1;
		/*	query = "select '" + append + "' ";
			String generateInvoiceNo1_latest = "|| nvl(lpad(to_char(max(to_number(" + "substr(INVOICE_NO," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(INVOICE_NO," + len
					+ ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(" + "to_number(substr(INVOICE_NO," + len
					+ ")))+1))),'0'),'00001') as pin_code from " + "purchase_invoice_hdr where INVOICE_NO like ";
			query = query + generateInvoiceNo1_latest + "'" + append + "%'";*/
			query =" SELECT CASE WHEN MAX(INVOICE_NO) IS NULL  THEN '"+append+"00001' ELSE '"+append+"'|| lpad(cast(max(cast(SUBSTRING(INVOICE_NO,8,12) as int)+1) as text),5,'0') END as pin_code from " 
			 +" purchase_invoice_hdr where INVOICE_NO like '"+append+"%'";

		} else {
			append = "MPINSH" + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
			len = append.length() + 1;
			/*query = "select '" + append + "' ";
			String generateInvoiceNo_latest = "|| nvl(lpad(to_char(max(to_number(substr(" + "INVOICE_NO," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(INVOICE_NO," + len + ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char"
					+ "(max(to_number(substr(INVOICE_NO," + len + ")))+1))),'0'),'00001') as pin_code "
					+ " from purchase_invoice_hdr	where INVOICE_NO like ";
			query = query + generateInvoiceNo_latest + "'" + append + "%'";*/
			
			query =" SELECT CASE WHEN MAX(INVOICE_NO) IS NULL  THEN '"+append+"00001' ELSE '"+append+"'|| lpad(cast(max(cast(SUBSTRING(INVOICE_NO,8,12) as int)+1) as text),5,'0') END as pin_code from " 
					 +" purchase_invoice_hdr where INVOICE_NO like '"+append+"%'";
		}

		System.out.println("pin query=" + query);
		List<Map<String, Object>> lpoRows = jdbcTemplate.queryForList(query);
		for (Map row1 : lpoRows) {
			PINId = (String) row1.get("pin_code");
		}
		System.out.println("pin_code=" + PINId);
		return PINId;

	}

	private String checkNull(String name) {
		String returnType = null;

		if ((name == "") || (name == null)) {
			returnType = "-";
		} else if (name == "NULL") {
			returnType = "-";
		} else if ((name.equals(""))) {
			returnType = "-";
		} else if ((name.equals("select"))) {
			returnType = "-";
		} else {
			returnType = name;
		}
		return returnType;
	}

	private double convertToDouble(String strVal) {
		if (strVal != null && !strVal.trim().isEmpty()) {
			DecimalFormat df = new DecimalFormat("##.##");
			System.out.println("decimal=" + df.format(Double.parseDouble(strVal)));
			return Double.parseDouble(df.format(Double.parseDouble(strVal)));
		} else {
			return 0;
		}

	}

	private int convertToInteger(String strVal) {
		if (strVal != null && !strVal.trim().isEmpty()) {
			// DecimalFormat df = new DecimalFormat("##.##");
			// System.out.println("integer=" +
			// df.format(Double.parseDouble(strVal)));
			return Integer.parseInt(strVal);
		} else {
			return 0;
		}

	}

	public String getLpoRefernceNo(String sCompanyCode, String sInvoiceNo) {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(DanaosToSimaMigrationQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(DanaosToSimaMigrationQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = sInvoiceNo;
		}

		return refno;
	}

}
