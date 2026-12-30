package com.feedertech.finance.controlscreen.coastalCommission;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.dfInvoice.copy.DfInvoiceQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;

@Repository
public class CoastalCommissionDAOImpl implements CoastalCommissionDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<CoastalCommissionBean> getCoastalCommissionList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<CoastalCommissionBean> lCoastalCommissionBean = jdbcTemplate.query(CoastalCommissionQueryUtil.GET_COASTAL_COMMISSION_LIST,
					new BeanPropertyRowMapper<>(CoastalCommissionBean.class));
			for (CoastalCommissionBean objCoastalCommissionBean : lCoastalCommissionBean) {
				if (objCoastalCommissionBean.getFilecount() >= 0) {
					List<CoastalCommissionBean> fileList = jdbcTemplate.query(CoastalCommissionQueryUtil.getFileListCoastalCommission,
							new Object[] { objCoastalCommissionBean.getCcInvoiceNo() }, new BeanPropertyRowMapper<>(CoastalCommissionBean.class));
					objCoastalCommissionBean.setFileList(fileList);
				}
			}
			auditLogDao.auditLogForInsertList(new Object(), "F3783", "", "LIST");
			return lCoastalCommissionBean;
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public CoastalCommissionResultBean getVesselList() {
		CoastalCommissionResultBean resultBean = new CoastalCommissionResultBean();
		List<CoastalCommissionBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(CoastalCommissionQueryUtil.GET_VESSEL_LIST, new BeanPropertyRowMapper<>(CoastalCommissionBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List<CoastalCommissionBean> getVoyageList(String vessel) {
		List<CoastalCommissionBean> coastalCommissionBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CoastalCommissionQueryUtil.GET_VOYAGE_LIST, new Object[] { vessel.trim() });
			for (Map row : rows) {
				CoastalCommissionBean bean = new CoastalCommissionBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				bean.setVoyageCode((String) row.get("voyage_id"));
				bean.setVesselCode(vessel);
				coastalCommissionBean.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return coastalCommissionBean;
	}

	@Override
	public List<CoastalCommissionBean> getPortList(String voyage) {
		List<CoastalCommissionBean> coastalCommissionBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CoastalCommissionQueryUtil.GET_PORT_LIST, new Object[] { voyage.trim() });
			for (Map row : rows) {
				CoastalCommissionBean bean = new CoastalCommissionBean();
				bean.setId(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setText(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortSeq(String.valueOf(row.get("portseq")));
				coastalCommissionBean.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return coastalCommissionBean;
	}

	@Override
	@Transactional
	public CoastalCommissionResultBean getProvisionAmount(CoastalCommissionBean objCoastalCommissionBean) {
		CoastalCommissionResultBean CoastalCommissionResultBean = new CoastalCommissionResultBean();
		try {
			double provisionAmt = 0.0;
			int provisionCount = 0;
			String voyageCodes[] = objCoastalCommissionBean.getVoyageCode().split(",");
			String voyageCode = "";
			if (voyageCodes.length >= 1) {
				for (int i = 0; i < voyageCodes.length; i++) {
					if (voyageCode == "") {
						voyageCode = "'" + voyageCodes[i] + "'";
					} else {
						voyageCode += "," + "'" + voyageCodes[i] + "'";
					}
				}
			}
			provisionCount = jdbcTemplate.queryForObject("select count(*) from estimates_dtl where voyage_code in (" + voyageCode + ") and costtype = 'Coastal Commission Cost'",
					Integer.class);
			if (provisionCount > 0) {
				provisionAmt = jdbcTemplate.queryForObject(
						"select coalesce(sum(charges),0) from estimates_dtl where voyage_code in (" + voyageCode + ") and costtype = 'Coastal Commission Cost'", Double.class);
				CoastalCommissionResultBean.setTotalProvisionAmount(provisionAmt);
			} else {
				CoastalCommissionResultBean.setTotalProvisionAmount(provisionAmt);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return CoastalCommissionResultBean;
	}

	@Override
	@Transactional
	public List<CoastalCommissionBean> getProvisionAmountList(CoastalCommissionBean objCoastalCommissionBean) {
		List<CoastalCommissionBean> alGetProvisionAmountList = new ArrayList<>();
		String sDynamicQuery = null;
		try {
			String voyageCodes[] = objCoastalCommissionBean.getVoyageCode().split(",");
			String voyageCode = "";
			if (voyageCodes.length >= 1) {
				for (int i = 0; i < voyageCodes.length; i++) {
					if (voyageCode == "") {
						voyageCode = "'" + voyageCodes[i] + "'";
					} else {
						voyageCode += "," + "'" + voyageCodes[i] + "'";
					}
				}
			}
			sDynamicQuery = " with dtl as (select distinct journal_no from journalvoucher_dtl where trim(journal_account_head) = '10090018' and journal_debit = 0 "
					+ " and journal_narration ilike '%COASTAL COMMISSION REBATE RECEIVABLE FOR THIRD PARTY VOYAGE%' and journal_no like 'MJVPR%'), "
					+ " hdr as (select distinct journalvoucher_hdr.journal_no from journalvoucher_hdr, journalvoucher_dtl where journalvoucher_dtl.journal_no = journalvoucher_hdr.journal_no "
					+ " and null_or_empty(is_reversed) = false and journalvoucher_dtl.journal_narration ilike '%COASTAL COMMISSION REBATE RECEIVABLE FOR THIRD PARTY VOYAGE%' and journalvoucher_dtl.journal_no like 'MJVPR%') "
					+ " select voyage_code as voyageCodeDtl, port as portCodeDtl, port_sequence as portSeqDtl, pod as podCodeDtl, pod_sequence as podSeqDtl, "
					+ " journal_no as journalNo, coalesce(sum(charges),0) as provisionAmount, coalesce(sum(charges),0) as actualAmount from estimates_dtl "
					+ " where voyage_code in (" + voyageCode + ") and costtype = 'Coastal Commission Cost' and null_or_empty(journal_no) = false "
					+ " and journal_no not in (select journal_no from dtl) and journal_no not in (select journal_no from hdr) "
					+ " group by voyage_code, port, port_sequence, pod, pod_sequence, journal_no order by voyage_code, port_sequence, pod_sequence, journal_no asc ";
			alGetProvisionAmountList = jdbcTemplate.query(sDynamicQuery + "", new BeanPropertyRowMapper<>(CoastalCommissionBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return alGetProvisionAmountList;
	}

	@Override
	@Transactional
	public CoastalCommissionResultBean approveProvisionAmountForDirectGI(CoastalCommissionBean objCoastalCommissionBean) {
		CoastalCommissionResultBean CoastalCommissionResultBean = new CoastalCommissionResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;String newJournalNo="";
		Map<String,String> JournalNolist = new HashMap<String, String>(); 
		try {
			String voyageCodes[] = objCoastalCommissionBean.getVoyageCode().split(",");
			String voyageCode = "";
			if (voyageCodes.length >= 1) {
				for (int i = 0; i < voyageCodes.length; i++) {
					if (voyageCode == "") {
						voyageCode = "'" + voyageCodes[i] + "'";
					} else {
						voyageCode += "," + "'" + voyageCodes[i] + "'";
					}
				}
			}
			String voyageCodeNew = "";
			if (voyageCodes.length >= 1) {
				for (int i = 0; i < voyageCodes.length; i++) {
					if (voyageCodeNew == "") {
						voyageCodeNew = voyageCodes[i];
					} else {
						voyageCodeNew += "," + voyageCodes[i];
					}
				}
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select distinct company_wise from voyage where voyage_id in (" + voyageCode + ") limit 1", new Object[] {});
			for (Map row : rows) {
				objCoastalCommissionBean.setCompanyCode((String) row.get("company_wise"));
			}
			String sLocation = getLocationForGeneralInvoice(objCoastalCommissionBean.getCompanyCode());
			Date date = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = formatter.format(date);
			String sInvoiceNo = generateGeneralInvoiceNo(sLocation, strDate);
			String ccInvoiceNo = generateCCInvoiceNo(sLocation, strDate);
			objCoastalCommissionBean.setInvoiceNo(sInvoiceNo);
			objCoastalCommissionBean.setCcInvoiceNo(ccInvoiceNo);
			objCoastalCommissionBean.setInvoiceDate(strDate);
			jdbcTemplate.update(CoastalCommissionQueryUtil.SAVE_COASTAL_COMMISSION,
					new Object[] { objCoastalCommissionBean.getCcInvoiceNo(), objCoastalCommissionBean.getInvoiceDate(), objCoastalCommissionBean.getVesselCode(), voyageCodeNew,
							objCoastalCommissionBean.getCompanyCode(), objCoastalCommissionBean.getTotalProvisionAmount(), objCoastalCommissionBean.getTotalActualAmount(), false,
							userDetails.getUserId() });
			jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
					new Object[] { objCoastalCommissionBean.getInvoiceNo(), objCoastalCommissionBean.getInvoiceDate(), "N", "N", "C00043", "",
							"COASTAL COMMISSION REBATE RECEIVABLE", "USD", Double.parseDouble("1.00"), null, null, 0, 0, objCoastalCommissionBean.getTotalActualAmount(),
							objCoastalCommissionBean.getTotalActualAmount(), "PSTA0002", objCoastalCommissionBean.getVesselCode(), "", "",
							objCoastalCommissionBean.getCompanyCode(), "", userDetails.getUserId(), AccountsConstants.TRADE_DEBTORS_AH, AccountsConstants.TRADE_DEBTORS_SG, "", "",
							"", "" });
			isSuccess = saveGeneralInvoiceCreditHeaderProcedureCall(objCoastalCommissionBean);
			List<CoastalCommissionBean> alDetailList = objCoastalCommissionBean.getAllocationBeanList();
			int slNo = 1;
			for (CoastalCommissionBean objCoastalCommissionBeanNew : alDetailList) {
				if (isSuccess) {
					String sectorName = jdbcTemplate.queryForObject(CoastalCommissionQueryUtil.GET_SECTOR_DETAILS, new Object[] { objCoastalCommissionBeanNew.getVoyageCodeDtl() },
							String.class);
					jdbcTemplate.update(CoastalCommissionQueryUtil.SAVE_COASTAL_COMMISSION_DTL,
							new Object[] { objCoastalCommissionBean.getCcInvoiceNo(), slNo, objCoastalCommissionBeanNew.getVoyageCodeDtl(),
									objCoastalCommissionBeanNew.getPortCodeDtl(), objCoastalCommissionBeanNew.getPortSeqDtl(), objCoastalCommissionBeanNew.getPodCodeDtl(),
									objCoastalCommissionBeanNew.getPodSeqDtl(), objCoastalCommissionBeanNew.getProvisionAmount(), objCoastalCommissionBeanNew.getActualAmount(),
									objCoastalCommissionBeanNew.getJournalNo() });
					jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { objCoastalCommissionBean.getInvoiceNo(), slNo, "40040003",
							"COASTAL COMMISSION REBATE RECEIVABLE", objCoastalCommissionBeanNew.getActualAmount(), objCoastalCommissionBeanNew.getActualAmount(), "",
							objCoastalCommissionBean.getVesselCode(), sectorName, objCoastalCommissionBeanNew.getVoyageCodeDtl(), "", objCoastalCommissionBeanNew.getPortCodeDtl(),
							objCoastalCommissionBeanNew.getPortSeqDtl(), "", "", "", "", "", "", "", objCoastalCommissionBean.getCompanyCode(), "", "", "", 0, 1.00, 0, 0, 0 });
					objCoastalCommissionBeanNew.setCompanyCode(objCoastalCommissionBean.getCompanyCode());
					objCoastalCommissionBeanNew.setInvoiceDate(objCoastalCommissionBean.getInvoiceDate());
					if (isSuccess) {
						if (!JournalNolist.containsKey(objCoastalCommissionBeanNew.getJournalNo())) {
							newJournalNo = reverseJVVoucher(objCoastalCommissionBeanNew, slNo);
							JournalNolist.put(objCoastalCommissionBeanNew.getJournalNo(), newJournalNo);
						}
						if (JournalNolist.containsKey(objCoastalCommissionBeanNew.getJournalNo())) {
							jdbcTemplate.update(CoastalCommissionQueryUtil.UPDATE_REVERSED_JV_NO,
									new Object[] { JournalNolist.get(objCoastalCommissionBeanNew.getJournalNo().trim()),
											objCoastalCommissionBean.getCcInvoiceNo().trim(), slNo,
											objCoastalCommissionBeanNew.getJournalNo().trim() });
							CoastalCommissionResultBean.setSuccess(true);
							CoastalCommissionResultBean.setCcInvoiceNo(ccInvoiceNo);
							CoastalCommissionResultBean.setGiInvoiceNo(sInvoiceNo);
						} else {
							CoastalCommissionResultBean.setSuccess(false);
						}
					}
					slNo++;
				}
			}
			jdbcTemplate.update(CoastalCommissionQueryUtil.UPDATE_GI_NO, new Object[] { sInvoiceNo, objCoastalCommissionBean.getCcInvoiceNo() });
		} catch (Exception e) {
			e.printStackTrace();
		}
		return CoastalCommissionResultBean;
	}

	@Override
	@Transactional
	public CoastalCommissionResultBean approveProvisionAmountForDraftGI(CoastalCommissionBean objCoastalCommissionBean) {
		CoastalCommissionResultBean CoastalCommissionResultBean = new CoastalCommissionResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String voyageCodes[] = objCoastalCommissionBean.getVoyageCode().split(",");
			String voyageCode = "";
			if (voyageCodes.length >= 1) {
				for (int i = 0; i < voyageCodes.length; i++) {
					if (voyageCode == "") {
						voyageCode = "'" + voyageCodes[i] + "'";
					} else {
						voyageCode += "," + "'" + voyageCodes[i] + "'";
					}
				}
			}
			String voyageCodeNew = "";
			if (voyageCodes.length >= 1) {
				for (int i = 0; i < voyageCodes.length; i++) {
					if (voyageCodeNew == "") {
						voyageCodeNew = voyageCodes[i];
					} else {
						voyageCodeNew += "," + voyageCodes[i];
					}
				}
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select distinct company_wise from voyage where voyage_id in (" + voyageCode + ") limit 1", new Object[] {});
			for (Map row : rows) {
				objCoastalCommissionBean.setCompanyCode((String) row.get("company_wise"));
			}
			String sLocation = getLocationForGeneralInvoice(objCoastalCommissionBean.getCompanyCode());
			Date date = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = formatter.format(date);
			String draftNo = jdbcTemplate.queryForObject(DfInvoiceQueryUtil.getIDAutoIncrement, String.class);
			String ccInvoiceNo = generateCCInvoiceNo(sLocation, strDate);
			objCoastalCommissionBean.setInvoiceNo(draftNo);
			objCoastalCommissionBean.setCcInvoiceNo(ccInvoiceNo);
			objCoastalCommissionBean.setInvoiceDate(strDate);
			jdbcTemplate.update(CoastalCommissionQueryUtil.SAVE_COASTAL_COMMISSION,
					new Object[] { objCoastalCommissionBean.getCcInvoiceNo(), objCoastalCommissionBean.getInvoiceDate(), objCoastalCommissionBean.getVesselCode(), voyageCodeNew,
							objCoastalCommissionBean.getCompanyCode(), objCoastalCommissionBean.getTotalProvisionAmount(), objCoastalCommissionBean.getTotalActualAmount(), true,
							userDetails.getUserId() });
			jdbcTemplate.update(DfInvoiceQueryUtil.addGIDraftHDRCC,
					new Object[] { objCoastalCommissionBean.getInvoiceNo(), "N", "C00043", "COASTAL COMMISSION REBATE RECEIVABLE", "USD", Double.parseDouble("1.00"), "", "", 0, 0,
							objCoastalCommissionBean.getTotalActualAmount(), objCoastalCommissionBean.getTotalActualAmount(), userDetails.getUserId(), "PSTA0002",
							objCoastalCommissionBean.getVesselCode(), "", "", objCoastalCommissionBean.getCompanyCode(), null, null, null, null, null, "N", "CC",
							objCoastalCommissionBean.getTotalProvisionAmount() });
			jdbcTemplate.update(CoastalCommissionQueryUtil.UPDATE_DRAFT_GI_NO, new Object[] { draftNo, objCoastalCommissionBean.getCcInvoiceNo() });
			List<CoastalCommissionBean> alDetailList = objCoastalCommissionBean.getAllocationBeanList();
			int slNo = 1;
			for (CoastalCommissionBean objCoastalCommissionBeanNew : alDetailList) {
				String sectorName = jdbcTemplate.queryForObject(CoastalCommissionQueryUtil.GET_SECTOR_DETAILS, new Object[] { objCoastalCommissionBeanNew.getVoyageCodeDtl() },
						String.class);
				jdbcTemplate.update(CoastalCommissionQueryUtil.SAVE_COASTAL_COMMISSION_DTL,
						new Object[] { objCoastalCommissionBean.getCcInvoiceNo(), slNo, objCoastalCommissionBeanNew.getVoyageCodeDtl(),
								objCoastalCommissionBeanNew.getPortCodeDtl(), objCoastalCommissionBeanNew.getPortSeqDtl(), objCoastalCommissionBeanNew.getPodCodeDtl(),
								objCoastalCommissionBeanNew.getPodSeqDtl(), objCoastalCommissionBeanNew.getProvisionAmount(), objCoastalCommissionBeanNew.getActualAmount(),
								objCoastalCommissionBeanNew.getJournalNo() });
				jdbcTemplate.update(DfInvoiceQueryUtil.addGIDraftDTL,
						new Object[] { objCoastalCommissionBean.getInvoiceNo(), slNo, "40040003", "COASTAL COMMISSION REBATE RECEIVABLE",
								objCoastalCommissionBeanNew.getActualAmount(), objCoastalCommissionBeanNew.getActualAmount(), "", objCoastalCommissionBeanNew.getVoyageCodeDtl(),
								sectorName, objCoastalCommissionBean.getVesselCode(), objCoastalCommissionBeanNew.getPortCodeDtl(), objCoastalCommissionBeanNew.getPortSeqDtl() });
				slNo++;
			}
			CoastalCommissionResultBean.setSuccess(true);
			CoastalCommissionResultBean.setCcInvoiceNo(ccInvoiceNo);
			CoastalCommissionResultBean.setGiInvoiceNo(draftNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return CoastalCommissionResultBean;
	}

	public String getLocationForGeneralInvoice(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INV_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	public String generateGeneralInvoiceNo(String sLocation, String invoicedate) {
		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm, sStatingNo;
		int sGITermLength = 0;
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_NO,
					new Object[] { sStatingNo, sGITermLength - 1, sGITerm, sGITermLength, sGITerm + '%' });
			for (Map row : rows) {
				sInvoiceNo = (String) row.get("INVOICE_NO");
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return sInvoiceNo;
	}

	private boolean saveGeneralInvoiceCreditHeaderProcedureCall(CoastalCommissionBean objCoastalCommissionBean) {
		boolean isSuccess = false;
		try {

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG); // TradeDebtors
			objGeneralLedgerProcedureBean.setTransactionNo(objCoastalCommissionBean.getInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode("USD");
			objGeneralLedgerProcedureBean.setExchangeRate(Double.parseDouble("1.00"));
			objGeneralLedgerProcedureBean.setBcAmount(objCoastalCommissionBean.getTotalActualAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objCoastalCommissionBean.getTotalActualAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objCoastalCommissionBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCoastalCommissionBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode("PSTA0002");
			objGeneralLedgerProcedureBean.setNarration("COASTAL COMMISSION REBATE RECEIVABLE");

			jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.INSERT_GL,
					new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
							objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(),
							objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
							CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
							objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null,
							null, null, objCoastalCommissionBean.getVesselCode(), null, "" });
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return isSuccess;
	}

	public boolean saveGeneralInvoiceDetails(String sInvoiceNo, CoastalCommissionBean objCoastalCommissionBean, String userId) {
		boolean isSuccess = false;
		int slNo = 1;
		try {
			String sectorName = jdbcTemplate.queryForObject(CoastalCommissionQueryUtil.GET_SECTOR_DETAILS, new Object[] { objCoastalCommissionBean.getVoyageCodeDtl() },
					String.class);
			int iGiDtl = jdbcTemplate.update(GeneralInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL,
					new Object[] { sInvoiceNo, slNo, "40040003", "COASTAL COMMISSION REBATE RECEIVABLE", objCoastalCommissionBean.getActualAmount(),
							objCoastalCommissionBean.getActualAmount(), "", objCoastalCommissionBean.getVesselCode(), sectorName, objCoastalCommissionBean.getVoyageCodeDtl(), "",
							objCoastalCommissionBean.getPortCodeDtl(), objCoastalCommissionBean.getPortSeqDtl(), "", "", "", "", "", "", "",
							objCoastalCommissionBean.getCompanyCode(), "", "", "", 0, 1.00, 0, 0, 0 });
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private String reverseJVVoucher(CoastalCommissionBean objCoastalCommissionBean, int slNo) {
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
							sRefNo,null });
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
								objJournalVoucherBean.getPortSequence(), objJournalVoucher.getRefNo(), objJournalVoucherBean.getAssetCode(), objJournalVoucherBean.getJvType() });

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

	public String generateCCInvoiceNo(String sLocation, String invoicedate) {
		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm, sStatingNo;
		int sGITermLength = 0;
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date;
		try {
			date = formatter.parse(invoicedate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String Gidate = df.format(date);
			if (sLocation.equalsIgnoreCase("DU")) {
				sCurrentYear = Gidate.substring(2);
				sGITerm = "CCI" + sCurrentYear;
				sStatingNo = "CCI" + sCurrentYear + "0001";
				sGITermLength = (sGITerm.length() + 1);
			} else {
				sCurrentYear = Gidate.substring(2);
				sGITerm = sLocation + "CI" + sCurrentYear;
				sStatingNo = sLocation + "CI" + sCurrentYear + "0001";
				sGITermLength = (sGITerm.length() + 1);
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CoastalCommissionQueryUtil.GET_COASTAL_COMMISSION_INVOICE_NO,
					new Object[] { sStatingNo, sGITermLength - 1, sGITerm, sGITermLength, sGITerm + '%' });
			for (Map row : rows) {
				sInvoiceNo = (String) row.get("cc_invoice_no");
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return sInvoiceNo;
	}

	@Override
	public void insertFiles(String quotationNumber, String filename, String path) {
		try {
			jdbcTemplate.update(CoastalCommissionQueryUtil.INSERT_FILES, new Object[] { quotationNumber, filename, path });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}

	@Override
	public List<CoastalCommissionBean> getCoastalCommissionView(String invoiceNo) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<CoastalCommissionBean> lCoastalCommissionBean = jdbcTemplate.query(CoastalCommissionQueryUtil.GET_CC_VIEW, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(CoastalCommissionBean.class));
			return lCoastalCommissionBean;
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public void insertFilesGI(String giInvNo, String filename, String path) {
		try {
			jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { giInvNo, filename, path });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}
}
