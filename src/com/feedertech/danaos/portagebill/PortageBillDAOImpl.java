package com.feedertech.danaos.portagebill;

import java.math.BigDecimal;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationQueryUtil;
import com.feedertech.danaos.danaostosimamigration.LpoBean;
import com.feedertech.danaos.lpo.DanaosLpoBean;
import com.feedertech.danaos.lpo.DanaosLpoDetailBean;
import com.feedertech.danaos.lpo.DanaosLpoQueryUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class PortageBillDAOImpl implements PortageBillDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortageBillDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	public List<PortageBillBean> getLpoListOld() throws CustomException {

		// List lpoList = new ArrayList<>();
		
		List<PortageBillBean> lpolist = jdbcTemplate.query(PortageBillQueryUtil.portageBillLPOList, new BeanPropertyRowMapper(PortageBillBean.class));
		System.out.println("listt" + lpolist);
		return lpolist;

	}
	@Override
	public List<DanaosToSimaMigrationBean> getLpoList() throws CustomException {
	try {

		List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean = jdbcTemplate.query(
				PortageBillQueryUtil.portageBillLPOList, new BeanPropertyRowMapper<DanaosToSimaMigrationBean>(
						DanaosToSimaMigrationBean.class));
		return lDanaosToSimaMigrationLPOBean;
	} catch (DataAccessException e) {
		//LOGGER.error("Error in LPO List", e);
		throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
	}finally {
		try {
			DanaosToSimaMigrationBean beanLog = new DanaosToSimaMigrationBean();
			auditLogDao.auditLogForInsertList(beanLog,"F0300","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	}
	
	
	@Override
	public DanaosLpoBean viewData(String lpoNo) throws CustomException {
		DanaosLpoBean lpobean = new DanaosLpoBean();
		List arr = new ArrayList();

		arr = viewDetail(lpoNo, lpobean);
		lpobean.setlDetaillpo(arr);

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { lpoNo };
		Map row = jdbcTemplate.queryForMap(PortageBillQueryUtil.viewQuery, params, types);

		lpobean.setLpoNo((String) row.get("lpoNo"));
		lpobean.setVessel((String) row.get("vessel"));
		lpobean.setDelivery((String) row.get("delivery"));
		lpobean.setEstdate((String) row.get("estdate"));
		lpobean.setEname((String) row.get("ename"));
		lpobean.setTnumber((String) row.get("tnumber"));
		lpobean.setVendor((String) row.get("vendor"));
		lpobean.setVendorAddress((String) row.get("a1") + (String) row.get("a2"));
		lpobean.setDesignation((String) row.get("designation"));
		lpobean.setAgent((String) row.get("agent"));
		lpobean.setAgentAddress("");
		lpobean.setReference((String) row.get("reference"));
		lpobean.setLpoDate((String) row.get("lpoDate"));
		lpobean.setDuedate((String) row.get("duedate"));
		lpobean.setMigratedLpoDate((String) row.get("migratedLpoDate"));
		
		lpobean.setDepartment((String) row.get("DEPARTMENT_NAME"));
		lpobean.setEmail("");

		return lpobean;
	}

	public List viewDetail(String lpoNo, DanaosLpoBean lpobean) {

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { lpoNo };
		ArrayList aa = new ArrayList();
		double totalcast = 0;
		double netdiscount = 0;
		List<Map<String, Object>> row = jdbcTemplate.queryForList(DanaosLpoQueryUtil.detailTableQuery, params, types);
		for (Map m : row) {
			DanaosLpoDetailBean lbean = new DanaosLpoDetailBean();
			System.out.println("iteeeeee" + (String) m.get("item"));

			lbean.setItem((String) m.get("item"));
			lbean.setPacking((String) m.get("packing"));
			lbean.setProduct((String) m.get("full"));
			lbean.setOrderQty(((BigDecimal) m.get("orderQty")).intValue());
			lbean.setUnitPrice((((BigDecimal) m.get("unitPrice")).doubleValue()));
			lbean.setDiscountPercent(((BigDecimal) m.get("discount")).doubleValue());
			lbean.setDiscountAmount(((BigDecimal) m.get("discountAmount")).doubleValue());
			double total = ((BigDecimal) m.get("orderQty")).intValue() * (((BigDecimal) m.get("unitPrice")).doubleValue());
			double net = (((BigDecimal) m.get("discountAmount")).doubleValue());
			netdiscount += net;

			totalcast += total;
			lbean.setCost(total);
			System.out.println("netDiscount" + net);
			lbean.setTotalcost(totalcast);
			aa.add(lbean);
		}
		System.out.println("tootalcost:" + totalcast);
		double netdiscountToal = totalcast - netdiscount;
		System.out.println("netdiscountttttt" + netdiscount);

		lpobean.setTotalcost(totalcast);
		lpobean.setNetdiscount(netdiscount);
		lpobean.setNetdiscountToal(netdiscountToal);

		return aa;

	}
	
	
	@Override
	public PortageBillResultBean savePortageBill(DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO) throws CustomException, Exception {
		String succ = "", errorMsg = "";
		PortageBillResultBean portageBillResultBean=new PortageBillResultBean();
	
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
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
				List<Map<String, Object>> acctHeadRows1 = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getSimatechAccountCode,
						new Object[] { department1 });
				String accountHead1 = "";
				if (acctHeadRows1.size() > 0) {
					for (Map acctHeadRow1 : acctHeadRows1) {
						accountHead1 = (String) acctHeadRow1.get("ACCT_HEAD_CODE");
						System.out.println("simatech acct head: " + accountHead1);
					}
				} else {
					List<Map<String, Object>> mappedAcctHeadRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getMappedDanaosAccHead,
							new Object[] { department1 });

					for (Map mappedAcctHeadRow : mappedAcctHeadRows) {
						accountHead1 = (String) mappedAcctHeadRow.get("IWS_ACC_HEAD_CODE");
						System.out.println("danaos acct head: " + accountHead1);
					}

				}
				if (!accountHead1.trim().isEmpty()) {
				//	if (supplierCode != null && !supplierCode.trim().isEmpty()) {
						danaosLpoNo = (String) row.get("ORDER_CODE");
						lpo.setSupplierCode(supplierCode);
						lpo.setCurrency((String) row.get("CURRENCY"));
						if (lpo.getCurrency().equals("INR"))
							lpo.setCurrency("IRS");
						// float exchangeRate=rs.getFloat("ORDER_RATE");
						String strExchRate = String.valueOf(row.get("exchange_rate"));

						if (strExchRate != null && !strExchRate.isEmpty() && !strExchRate.equalsIgnoreCase("null")
								&& Float.parseFloat(strExchRate) > 0) {
							lpo.setExchangeRate(Double.parseDouble(strExchRate));

							lpo.setDescription(danaosLpoNo);
							lpo.setLpoDate((String) row.get("DOCUMENT_DATE"));

							double itemAmounthdr = Double.parseDouble(String.valueOf(row.get("total_amount")));
							double discountAmthdr = Double.parseDouble(String.valueOf(row.get("discountAmount")));
							double totalAmt = itemAmounthdr - discountAmthdr;
							double totalAmtUsd = (totalAmt / lpo.getExchangeRate());
							lpo.setAmountLocal(totalAmt);
							lpo.setAmountUsd(totalAmtUsd);
							String sVesselName = (String) row.get("VESSEL_NAME");

							String sCompanyCode = getCompanyBasedOnVessel(sVesselName);

							if (sCompanyCode != null && sCompanyCode != "")
							//	lpoNo = generateLpoCode(userId, sCompanyCode);

							if (lpoNo != null && !lpoNo.trim().isEmpty()) {
								lpo.setLpoNo(lpoNo);
							}

							lpo.setCompanyCode(sCompanyCode);
							String journalNumber = generateJournalNumber(lpo.getCompanyCode(),danaosObj.getMigratedLpoDate());
							String sRefNo = getRefernceNo(lpo.getCompanyCode(), journalNumber);
							System.out.println("Ref No::" + sRefNo);
							lpo.setRefNo(sRefNo);
							if (journalNumber != null && !journalNumber.trim().isEmpty() && sCompanyCode != null && !sCompanyCode.trim().isEmpty()) {
								//lpoNo = saveLpoHdr(lpo, userId);
								
							//	SimpleDateFormat sdfmt1 = new SimpleDateFormat("dd/MM/yyyy");
								Date date1 = new Date();
								//String iwslpoDate = sdfmt1.format(date1);
								int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, danaosObj.getMigratedLpoDate(),
										lpo.getLpoNo()+" "+lpo.getLpoDate(), userId, lpo.getCompanyCode(), sRefNo });
								
								jdbcTemplate.update(PortageBillQueryUtil.INSERT_PORAGE_BILL_HDR, new Object[] { danaosLpoNo, danaosObj.getMigratedLpoDate(), lpo.getSupplierCode(),
										lpo.getCurrency(), lpo.getExchangeRate(), lpo.getDescription() + " " + lpo.getLpoDate(), lpo.getAmountLocal(),
										lpo.getAmountUsd(), lpo.getCompanyCode(), userId, sRefNo,journalNumber });
									
									System.out.println("crew allotment jv no."+journalNumber);
																	

								if (danaosLpoNo != null && !danaosLpoNo.trim().isEmpty()) {
									List<Map<String, Object>> getLpoDtlRows = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getLpoDtl,
											new Object[] { danaosLpoNo });
									String accountHead = "", subGroupAccHead = "";
									int nextVal = 1;
									int iJvDtlCount = 1;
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
												System.out.println("simatech acct head: " + accountHead);
											}
										} else {
											List<Map<String, Object>> mappedAcctHeadRows = jdbcTemplate.queryForList(
													DanaosToSimaMigrationQueryUtil.getMappedDanaosAccHead, new Object[] { department });

											for (Map mappedAcctHeadRow : mappedAcctHeadRows) {
												accountHead = (String) mappedAcctHeadRow.get("IWS_ACC_HEAD_CODE");
												subGroupAccHead = (String) mappedAcctHeadRow.get("SUBGROUP_ACCT_CODE");
												System.out.println("danaos acct head: " + accountHead);
											}

										}
										if (!accountHead.trim().isEmpty()) {

											lpoDt.setAcctHeadCode(accountHead);
											lpoDt.setShortDetails((String) getLpoDtlRow.get("ITEM_SHORT_DESC"));
											lpoDt.setCurrency((String) getLpoDtlRow.get("ORDER_CURRENCY"));
											lpoDt.setCompanyCode(lpo.getCompanyCode());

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
										/*	INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
													+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
													+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
													+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO"
													+ "
*/
											if (strExchRate != null && !strExchRate.isEmpty() && Float.parseFloat(strExchRate) > 0) {
												
														jdbcTemplate.update(
																PortageBillQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
																new Object[] { journalNumber, lpoDt.getAcctHeadCode(), lpoDt.getCurrency(),lpoDt.getExchangeRate(),
																		lpoDt.getAmountLocal(), 0, lpoDt.getShortDetails(), lpoDt.getDepartment(), lpoDt.getVoyageNo(),
																		lpoDt.getVesselCode(), lpoDt.getService(), lpoDt.getSubGroupAcctCode(),
																		lpoDt.getAmountUsd(), 0, iJvDtlCount,  null, null, null, null, null, null, null, null,
																		lpoDt.getCompanyCode(), null, null, null, 0, sRefNo });
														iJvDtlCount++;
														jdbcTemplate.update(
																PortageBillQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
																new Object[] { journalNumber, AccountsConstants.CASH_IN_SHIP_MASTER_CASH_ON_HAND, lpoDt.getCurrency(), lpoDt.getExchangeRate(), 0,
																		lpoDt.getAmountLocal(), lpoDt.getShortDetails(), lpoDt.getDepartment(), lpoDt.getVoyageNo(),
																		lpoDt.getVesselCode(), lpoDt.getService(), AccountsConstants.CASH_IN_SHIP_MASTER_CASH_ON_HAND.substring(0, 4), 0,
																		lpoDt.getAmountUsd(), iJvDtlCount, null, null, null, null, null, null, null, null,
																		lpoDt.getCompanyCode(), null, null, null, 0, sRefNo });
														iJvDtlCount++;
										
														jdbcTemplate.update(PortageBillQueryUtil.INSERT_PORAGE_BILL_DTL,
																new Object[] { danaosLpoNo, lpoDt.getAcctHeadCode(), lpoDt.getShortDetails(), lpoDt.getCurrency(), lpoDt.getExchangeRate(),
																		lpoDt.getAmountLocal(), lpoDt.getAmountUsd(), lpoDt.getSubGroupAcctCode(), lpoDt.getIndexVal(),
																		lpoDt.getSupplierCode(), lpoDt.getCompanyCode(), lpoDt.getDepartment(), lpoDt.getVesselCode(), lpoDt.getVoyageNo(),
																		lpoDt.getService(), lpoDt.getRefNo() });
														
														
														iJvDtlCount++;
														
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
								succ += sVesselName + ": Vessel not mapped with company!";
							}
						} else {
							succ += danaosObj.getLpoCode() + ": Exchange Rate not available for LPO date:" + danaosObj.getLpoDate() + ", ";
						}
				/*	} else {
						succ += "Danos Supplier is not mapped with Sima!";
					}*/
				} else {
					succ += department1 + ": Danaos Account head not mapped with Sima!";
					
				}
			}
			succ = "success";
			portageBillResultBean.setSuccess(false);
			portageBillResultBean.setMessage(succ);
			
	
		return portageBillResultBean;
	}

	private String getCompanyBasedOnVessel(String sVesselCode) {
		String sCompanyCode = "";
		List<Map<String, Object>> objRow = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getVesselCompany, new Object[] { sVesselCode.trim() });

		for (Map row : objRow) {
			sCompanyCode = (String) row.get("COMPANY_CODE");
		}
		return sCompanyCode;
	}
	

	public String generateJournalNumber(String sCompanyCode,String lpodate) {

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
			
			

			String [] a=lpodate.split("/");
			if(a!=null && a.length==3){
				
				sCurrentYear =a[2].substring(2,4);
			}
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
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
				 
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] {sJVstartingNo, "JV", sJVYearWithLike });
				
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
	
	/*@Override
	public PortageBillBean viewData(String lpoNo) throws CustomException {
		PortageBillBean lpobean = new PortageBillBean();
		List arr = new ArrayList();

		arr = viewDetail(lpoNo, lpobean);
		lpobean.setlDetaillpo(arr);

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { lpoNo };
		jdbcTemplate jdbcTemplate = new jdbcTemplate(dataSource);
		Map row = jdbcTemplate.queryForMap(PortageBillQueryUtil.viewQuery, params, types);

		lpobean.setLpoNo((String) row.get("lpoNo"));
		lpobean.setVessel((String) row.get("vessel"));
		lpobean.setDelivery((String) row.get("delivery"));
		lpobean.setEstdate((String) row.get("estdate"));
		lpobean.setEname((String) row.get("ename"));
		lpobean.setTnumber((String) row.get("tnumber"));
		lpobean.setVendor((String) row.get("vendor"));
		lpobean.setVendorAddress((String) row.get("a1") + (String) row.get("a2"));
		lpobean.setDesignation((String) row.get("designation"));
		lpobean.setAgent((String) row.get("agent"));
		lpobean.setAgentAddress("");
		lpobean.setReference((String) row.get("reference"));
		lpobean.setLpoDate((String) row.get("lpoDate"));
		lpobean.setDepartment((String) row.get("department"));
		lpobean.setEmail("");

		return lpobean;
	}

	public List viewDetail(String lpoNo, PortageBillBean lpobean) {

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { lpoNo };
		ArrayList aa = new ArrayList();
		jdbcTemplate jdbcTemplate = new jdbcTemplate(dataSource);
		double totalcast = 0;
		double netdiscount = 0;
		List<Map<String, Object>> row = jdbcTemplate.queryForList(PortageBillQueryUtil.detailTableQuery, params, types);
		for (Map m : row) {
			DanaosLpoDetailBean lbean = new DanaosLpoDetailBean();
			System.out.println("iteeeeee" + (String) m.get("item"));

			lbean.setItem((String) m.get("item"));
			lbean.setPacking((String) m.get("packing"));
			lbean.setProduct((String) m.get("full"));
			lbean.setOrderQty(((BigDecimal) m.get("orderQty")).intValue());
			lbean.setUnitPrice((((BigDecimal) m.get("unitPrice")).doubleValue()));
			double total = ((BigDecimal) m.get("orderQty")).intValue() * (((BigDecimal) m.get("unitPrice")).doubleValue());
			double net = (((BigDecimal) m.get("discount")).doubleValue());
			netdiscount += net;

			totalcast += total;
			lbean.setCost(total);
			System.out.println("netDiscount" + net);
			lbean.setTotalcost(totalcast);
			aa.add(lbean);
		}
		System.out.println("tootalcost:" + totalcast);
		double netdiscountToal = totalcast - netdiscount;
		System.out.println("netdiscountttttt" + netdiscount);

		lpobean.setTotalcost(totalcast);
		lpobean.setNetdiscount(netdiscount);
		lpobean.setNetdiscountToal(netdiscountToal);

		return aa;

	}*/
}
