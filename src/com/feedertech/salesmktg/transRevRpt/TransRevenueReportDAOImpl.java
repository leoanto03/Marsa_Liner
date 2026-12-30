package com.feedertech.salesmktg.transRevRpt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDao;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDtlBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceQueryUtil;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceResultBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class TransRevenueReportDAOImpl implements TransRevenueReportDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransRevenueReportDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	JournalVoucherDAO objJournalVoucherDAO;

	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;
	@Autowired
	DisbursementInvoiceDao objDisbursementInvoiceDao;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	CommonUtilityDAO commonUtilityDao;

	@Override
	public List<CommonUtilityBean> getRotationNumber(String voyageNo) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCommonUtilityBean = jdbcTemplate.query(TransRevenueReportQueryUtil.GET_ROTATION_NUMBER, new Object[] {}, new BeanPropertyRowMapper<>(
					CommonUtilityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getLineCode() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCommonUtilityBean = jdbcTemplate.query(TransRevenueReportQueryUtil.GET_LINE_CODE, new Object[] {}, new BeanPropertyRowMapper<>(
					CommonUtilityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<TransRevenueReportBean> search(TransRevenueReportBean bean) {
		List<TransRevenueReportBean> lTransRevenueReportBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String exvessel = bean.getExvessel();
			String exvoyage = bean.getExvoyage();

			String query = TransRevenueReportQueryUtil.GET_REPORT_DATA;

			if (!"".equals(vessel) && vessel != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + vessel + "%'   ) ";
			}

			if (!"".equals(voyage) && voyage != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + voyage + "') ";
			}

			if (!"".equals(exvessel) && exvessel != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvessel + "%'  ";
			}

			if (!"".equals(exvoyage) && exvoyage != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvoyage + "'  ";
			}

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(quotation_NO) like '%" + quotationNo + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND POD='" + pod + "' ";
			}

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and sailing_date >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and sailing_date <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}

			query = query + " ORDER BY QUOTATION_NO,INVOICE_NO,FLAG ";
			//System.out.println(query);
			lTransRevenueReportBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(TransRevenueReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lTransRevenueReportBean;

	}

	@Override
	public List<Map<String, Object>> generateExcel(TransRevenueReportBean bean) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_REPORT_DATA_EXCEL;

			String exvessel = bean.getExvessel();
			String exvoyage = bean.getExvoyage();

			if (!"".equals(vessel) && vessel != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + vessel + "%'   ) ";
			}

			if (!"".equals(voyage) && voyage != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + voyage + "') ";
			}

			if (!"".equals(exvessel) && exvessel != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvessel + "%'  ";
			}

			if (!"".equals(exvoyage) && exvoyage != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvoyage + "'  ";
			}

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(quotation_NO) like '%" + quotationNo + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND POD='" + pod + "' ";
			}

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and sailing_date >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and sailing_date <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}

			query = query + " ORDER BY QUOTATION_NO,INVOICE_NO,FLAG ";

			data = jdbcTemplate.queryForList(query);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}

	@Override
	public List<Map<String, Object>> generateTransPostingExcel(TransRevenueReportBean bean) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_TRANS_COST_REPORT;

			String exvessel = bean.getExvessel();
			String exvoyage = bean.getExvoyage();

			if (!"".equals(vessel) && vessel != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + vessel + "%'   ) ";
			}

			if (!"".equals(voyage) && voyage != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + voyage + "') ";
			}

			if (!"".equals(exvessel) && exvessel != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvessel + "%'  ";
			}

			if (!"".equals(exvoyage) && exvoyage != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvoyage + "'  ";
			}

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(quotation_NO) like '%" + quotationNo + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND POD='" + pod + "' ";
			}

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and sailing_date >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and sailing_date <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}

			query = query + " ORDER BY QUOTATION_NO,INVOICE_NO,FLAG ";

			data = jdbcTemplate.queryForList(query);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}

	@Override
	public List<Map<String, Object>> generateTransPostingAllDataExcel(TransRevenueReportBean bean) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_TRANS_COST_REPORT;

			String exvessel = bean.getExvessel();
			String exvoyage = bean.getExvoyage();

			/*
			 * if (!"".equals(vessel) && vessel != null) { query = query +
			 * " AND  invoice_no in (select invoice_no from singleinvoice_bl_dtl where voyage ='"
			 * + vessel + "%' )"; }
			 */

			if (!"".equals(voyage) && voyage != null) {
				query = query + " AND  invoice_no in (select invoice_no from trans_revenue_cost where voyage_id ='" + voyage + "' ) ";
			}

			if (!"".equals(exvessel) && exvessel != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvessel + "%'  ";
			}

			if (!"".equals(exvoyage) && exvoyage != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvoyage + "'  ";
			}

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(quotation_NO) like '%" + quotationNo + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND POD='" + pod + "' ";
			}

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and sailing_date >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and sailing_date <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}

			query = query + " ORDER BY  INVOICE_NO ";

			//System.out.println(query);

			data = jdbcTemplate.queryForList(query);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}

	// unallocatewithoutVoyage

	@Override
	public TransRevenueReportResultBean unallocatewithoutVoyage(TransRevenueReportBean lbean) {
		TransRevenueReportResultBean netBean = new TransRevenueReportResultBean();
		List<TransAccountPostingBean> lTransAccountPostingBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String fromdate = lbean.getFromdate();
			String todate = lbean.getTodate();
			double EsumOfCredit = 0;
			double EsumOfDebit = 0;
			double EsumOfTotal = 0;
			String wherCond = "";
			String query = TransRevenueReportQueryUtil.UNALLOCATED_WITHOUT_GROUPVOYAGE;
			if (!"".equals(fromdate) && fromdate != null) {
				wherCond += wherCond + " and JOURNAL_CREATED_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				wherCond += wherCond + " and JOURNAL_CREATED_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			String Netquery = query + wherCond + " group by journalvoucher_dtl.JOURNAL_VOYAGE  having  sum(journal_debit)-sum(journal_credit) <>0 ";
			System.out.println("Net Query *******************" + Netquery);
			lTransAccountPostingBean = jdbcTemplate.query(Netquery, new BeanPropertyRowMapper<>(TransAccountPostingBean.class));
			for (TransAccountPostingBean bean : lTransAccountPostingBean) {
				if (bean.getJournal_credit() != null)
					EsumOfCredit += Double.valueOf(bean.getJournal_credit());

				if (bean.getJournal_debit() != null)
					EsumOfDebit += Double.valueOf(bean.getJournal_debit());

				if (bean.getBalance() != null)
					EsumOfTotal += Double.valueOf(bean.getBalance());
			}

			netBean.setLallocateVoyage(lTransAccountPostingBean);
			netBean.setEsumOfCredit(EsumOfCredit);
			netBean.setEsumOfDebit(EsumOfDebit);
			netBean.setEsumOfTotal(EsumOfTotal);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return netBean;

	}

	// when voyage selected

	@Override
	public TransRevenueReportResultBean unallocatevoyagespecific(TransRevenueReportBean bean) {
		TransRevenueReportResultBean netBean = new TransRevenueReportResultBean();
		List<TransAccountPostingBean> lTransAccountPostingBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String voyage = bean.getVoyage();
			double EsumOfCredit = 0;
			double EsumOfDebit = 0;
			double EsumOfTotal = 0;
			String wherCond = "";
			if (!"".equals(fromdate) && fromdate != null) {
				wherCond = wherCond + " and JOURNAL_CREATED_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				wherCond += wherCond + " and JOURNAL_CREATED_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			String query = TransRevenueReportQueryUtil.VOYAGE_SPECIFIC;
			query = query + " and journal_voyage = '" + voyage + "'" + wherCond + " group by journalvoucher_hdr.JOURNAL_CREATED_DT," + " journalvoucher_hdr.journal_narration , "
					+ " journalvoucher_dtl.journal_no,journalvoucher_dtl.JOURNAL_VOYAGE  having" + " sum(journal_debit)-sum(journal_credit) <>0 ";
			System.out.println(" final  query++" + query);

			lTransAccountPostingBean = jdbcTemplate.query(query + wherCond, new BeanPropertyRowMapper<>(TransAccountPostingBean.class));
			for (TransAccountPostingBean beans : lTransAccountPostingBean) {
				if (beans.getJournal_credit() != null)
					EsumOfCredit += Double.valueOf(beans.getJournal_credit());

				if (beans.getJournal_debit() != null)
					EsumOfDebit += Double.valueOf(beans.getJournal_debit());

				if (beans.getBalance() != null)
					EsumOfTotal += Double.valueOf(beans.getBalance());

			}
			netBean.setLvoyagespecific(lTransAccountPostingBean);
			netBean.setEsumOfCredit(EsumOfCredit);
			netBean.setEsumOfDebit(EsumOfDebit);
			netBean.setEsumOfTotal(EsumOfTotal);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return netBean;

	}

	@Override
	public List<TransAccountPostingBean> accountPosting(TransRevenueReportBean tbean) {
		List<TransAccountPostingBean> lTransAccountPostingBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String fromdate = tbean.getFromdate();
			String todate = tbean.getTodate();
			String vessel = tbean.getVessel();
			String voyage = tbean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_TRANS_REV_POST;

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and JOURNAL_CREATED_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and JOURNAL_CREATED_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			if (!"".equals(vessel) && vessel != null) {
				query = query + " and JOURNAL_VESSEL = '" + vessel + "'";
			}
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and JOURNAL_VOYAGE = '" + voyage + "'";
			}

			query = query + "  ";

			lTransAccountPostingBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(TransAccountPostingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lTransAccountPostingBean;

	}
	
	
	@Override
	public List<Map<String, Object>> accountPostingExcel(TransRevenueReportBean bean) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_TRANS_REV_POST;

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and JOURNAL_CREATED_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and JOURNAL_CREATED_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			if (!"".equals(vessel) && vessel != null) {
				query = query + " and JOURNAL_VESSEL = '" + vessel + "'";
			}
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and JOURNAL_VOYAGE = '" + voyage + "'";
			}

			data = jdbcTemplate.queryForList(query + " order by JOURNAL_NO ");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}

	@Override
	public List<Map<String, Object>> accountThcPostingExcel(TransRevenueReportBean bean) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_TRANS_REV_THC_POST;

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and JOURNAL_CREATED_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and JOURNAL_CREATED_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			if (!"".equals(vessel) && vessel != null) {
				query = query + " and JOURNAL_VESSEL = '" + vessel + "'";
			}
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and JOURNAL_VOYAGE = '" + voyage + "'";
			}

			data = jdbcTemplate.queryForList(query + " order by JOURNAL_NO ");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}

	@Override
	public List<Map<String, Object>> accountThcVoyagePostingExcel(String voyage) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String query = TransRevenueReportQueryUtil.GET_TRANS_REV_THC_ROW_POST;

			data = jdbcTemplate.queryForList(query, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}

	@Override
	public List<Map<String, Object>> getVoyages(TransRevenueReportBean bean) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_THC_VOYAGES;

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and JOURNAL_CREATED_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and JOURNAL_CREATED_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			if (!"".equals(vessel) && vessel != null) {
				query = query + " and JOURNAL_VESSEL = '" + vessel + "'";
			}
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and JOURNAL_VOYAGE = '" + voyage + "'";
			}

			data = jdbcTemplate.queryForList(query);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}

	@Override
	public List<TransAccountPostingBean> accountTHCPosting(TransRevenueReportBean bean) {
		List<TransAccountPostingBean> lTransAccountPostingBean = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = TransRevenueReportQueryUtil.GET_THC_VOYAGES;

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and JOURNAL_CREATED_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and JOURNAL_CREATED_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			if (!"".equals(vessel) && vessel != null) {
				query = query + " and JOURNAL_VESSEL = '" + vessel + "'";
			}
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and JOURNAL_VOYAGE = '" + voyage + "'";
			}
			query = query + "  ";
			//System.out.println(query);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query, new Object[] {});
			for (Map row : rows1) {

				lTransAccountPostingBean = jdbcTemplate.query(TransRevenueReportQueryUtil.GET_TRANS_REV_THC_POST + " and JOURNAL_VOYAGE=? ", new Object[] { row.get("voyage_id") },
						new BeanPropertyRowMapper<>(TransAccountPostingBean.class));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lTransAccountPostingBean;

	}

	@Override
	public List<TransAccountPostingBean> accountSplitJv(TransAccountPostingBean transAccountPostingBean) {
		List<TransAccountPostingBean> lTransAccountPostingBean = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String query = TransRevenueReportQueryUtil.GET_TRANS_REV_THC_ROW_POST;

			query = query + " AND account_head ='" + transAccountPostingBean.getJournal_account_head() + "'";

			lTransAccountPostingBean = jdbcTemplate.query(query, new Object[] { transAccountPostingBean.getJournal_voyage() }, new BeanPropertyRowMapper<>(
					TransAccountPostingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lTransAccountPostingBean;

	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public List<InvoiceApprovalBean> invoiceApproval(TransRevenueReportBean bean) {
		List<InvoiceApprovalBean> lInvoiceApprovalBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String exvessel = bean.getExvessel();
			String pot = bean.getPot();
			String rotation = bean.getRotation();
			String linecode = bean.getLinecode();
			String checkrotation = "";

			String query = TransRevenueReportQueryUtil.GET_INVOICE_APPROVAL_NEW;
			String wherecondition = "";
			if (!"".equals(vessel) && vessel != null) {

			}

			if (!"".equals(voyage) && voyage != null) {
				checkrotation = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_ROTATION_VOYAGE, new Object[] { voyage }, String.class);
			}
			
			if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){ 
				wherecondition = wherecondition + " AND upper(line_code) = upper('MARSALINER')";

			}

			else if (!checkData(linecode).isEmpty() || !"".equalsIgnoreCase(linecode)) {
				wherecondition = wherecondition + " AND upper(line_code) = upper('" + linecode + "')";

			}
			else {
				linecode = "VERESK";
				wherecondition = wherecondition + " AND upper(line_code) = upper('VERESK')";

			}
			if (!"".equals(pot) && pot != null) {
				query = query + " AND (upper(POT) in ('" + pot + "')) ";

			} else {
				query = query + " AND (upper(POT) in ('AEJEA')) ";

			}

			if (!"".equals(rotation) && rotation != null) {

				checkrotation = rotation;
			}
			rotation = checkrotation;

			query = query + wherecondition + " group by  POT";

			HashMap<String, Double> map = new HashMap<>();

			 
			HashMap<String, String> invoice=new HashMap<>();
			HashMap<String, Double> cost=new HashMap<>();
			invoice.put("TOTAL DISCHARGE LADEN","");
			invoice.put("TOTAL DISCHARGE EMPTY","");
			invoice.put("TOTAL LOAD LADEN","");
			invoice.put("TOTAL LOAD EMPTY","");
			
			cost.put("TOTAL DISCHARGE LADEN",0.0);
			cost.put("TOTAL DISCHARGE EMPTY",0.0);
			cost.put("TOTAL LOAD LADEN",0.0);
			cost.put("TOTAL LOAD EMPTY",0.0);
			DecimalFormat df = new DecimalFormat("#.###");
			List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
			if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){ 
				linecode="MARSALINER";
			}
			else
			{
				linecode = bean.getLinecode();
			}
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query, new Object[] { rotation, checkData(linecode) });
			for (Map row : rows1) {
				List<Map<String, Object>> loadingwisedata=new ArrayList<>();
				HashMap<String, HashMap<String, Object>> loadmap = new HashMap<>();
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){ 
				loadingwisedata = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_INVOICE_APPROVAL_LOADING_WISE + wherecondition
						+ "group by  l.loading_id,a.loading_id", new Object[] {  rotation, "MARSALINER","MARSALINER",rotation });
				}
				else
				{
					loadingwisedata = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_INVOICE_APPROVAL_LOADING_WISE + wherecondition
							+ "group by  l.loading_id,a.loading_id", new Object[] {  rotation, checkData(linecode),checkData(linecode),rotation });
				}
				for (Map invoiceapprovalrow : loadingwisedata) {
					
					HashMap<String, Object> voymap = new HashMap<>();
					voymap.put("VOYAGE", "");
					voymap.put("THCCOSTAED", String.valueOf(invoiceapprovalrow.get("thccost")));
					voymap.put("ACCURALTHC", "0.0");
					voymap.put("allocType", false);
					voymap.put("LOADING", String.valueOf(invoiceapprovalrow.get("loading_id")));
					/*voymap.put("flag", String.valueOf(df.format(Double.parseDouble(String.valueOf(invoiceapprovalrow.get("flag"))))));*/
					/*Object flagObj = invoiceapprovalrow.get("flag");
					if (flagObj != null) {
					    voymap.put("flag", String.valueOf(df.format(Double.parseDouble(String.valueOf(flagObj)))));
					} else {
					    voymap.put("flag", ""); // Or any placeholder value like "N/A"
					}*/
					voymap.put("THCCOST", String.valueOf(df.format(Double.parseDouble(String.valueOf(invoiceapprovalrow.get("thccost"))) / 3.674)));
					loadmap.put(String.valueOf(invoiceapprovalrow.get("loading_id")), voymap);

				}
				List<Map<String, Object>> invoiceapproval=new ArrayList<>();
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)) {
				invoiceapproval = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_TRAS_INVOICE_APPROVAL_DATA,
						new Object[] {rotation,"MARSALINER"});
				}
				else
				{
				invoiceapproval = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_TRAS_INVOICE_APPROVAL_DATA,
							new Object[] {rotation,checkData(linecode)});
				}
				for (Map invoiceapprovalrow : invoiceapproval) { 
 					cost.put(String.valueOf(invoiceapprovalrow.get("type_cont")),cost.get(String.valueOf(invoiceapprovalrow.get("type_cont")))+Double.parseDouble(String.valueOf(invoiceapprovalrow.get("port_cost"))));
					invoice.put(String.valueOf(invoiceapprovalrow.get("type_cont")),String.valueOf(invoiceapprovalrow.get("status"))+"/"+String.valueOf(invoiceapprovalrow.get("remarks"))+"/"+String.valueOf(invoiceapprovalrow.get("invoice_no"))+"/"+cost.get(String.valueOf(invoiceapprovalrow.get("type_cont"))));
				 
				}	
				try{
				
				lCommonUtilityBean = jdbcTemplate.query(TransRevenueReportQueryUtil.GET_EXISTING_PIA, new Object[] {}, new BeanPropertyRowMapper<>(
						CommonUtilityBean.class));
				}catch(Exception e){
					
				}
				
				
				String voyageId = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_ROT_VOYAGE, new Object[] { rotation, rotation, rotation }, String.class);
				InvoiceApprovalBean sbean = new InvoiceApprovalBean();

				sbean.setTypedata(String.valueOf("TOTAL DISCHARGE LADEN"));
				sbean.setThccostaed(Double.parseDouble(String.valueOf(row.get("dischargeladenaed"))) + Double.parseDouble(String.valueOf(row.get("dischargeimcoaed"))));
				sbean.setThccostusd(Double.parseDouble(String.valueOf(row.get("dischargeladenusd"))) + Double.parseDouble(String.valueOf(row.get("dischargeimcousd"))));
				sbean.setPort_invoice_cost(Double.parseDouble(String.valueOf(row.get("dischargeladenaed"))) + Double.parseDouble(String.valueOf(row.get("dischargeimcoaed"))));
				sbean.setLoading_id(checkData(String.valueOf(row.get("loading_id"))));
				sbean.setAmt20aed(Double.parseDouble(String.valueOf(row.get("dischargeladen20"))));
				sbean.setAmt40aed(Double.parseDouble(String.valueOf(row.get("dischargeladen40"))));
				sbean.setCont20(Double.parseDouble(String.valueOf(row.get("dis_laden_20cont"))));
				sbean.setCont40(Double.parseDouble(String.valueOf(row.get("dis_laden_40cont"))));
				
				sbean.setOog20Aed(Double.parseDouble(String.valueOf(row.get("dischargeoog20"))));
				sbean.setOog40Aed(Double.parseDouble(String.valueOf(row.get("dischargeoog40"))));
				sbean.setImco20Aed(Double.parseDouble(String.valueOf(row.get("dischargeimco20"))));
				sbean.setImco40Aed(Double.parseDouble(String.valueOf(row.get("dischargeimco40"))));
				
				sbean.setContOOG20(Double.parseDouble(String.valueOf(row.get("dis_oog_20cont"))));
				sbean.setContOOG40(Double.parseDouble(String.valueOf(row.get("dis_oog_40cont"))));
				sbean.setContIMCO20(Double.parseDouble(String.valueOf(row.get("dis_imco_20cont"))));
				sbean.setContIMCO40(Double.parseDouble(String.valueOf(row.get("dis_imco_40cont"))));
				
				sbean.setTblcyfocost(Double.parseDouble(String.valueOf(row.get("tbldischargeladenusd"))));
 
                 String invoiceapproveddata=invoice.get(String.valueOf("TOTAL DISCHARGE LADEN"));
				
				if(!checkData(invoiceapproveddata).isEmpty()){
					String a[]=invoiceapproveddata.split("/");
					sbean.setInvoice_no(checkData(a[2]));
					sbean.setRemarks(checkData(a[1]));
					sbean.setStatus(checkData(a[0]));
					sbean.setPort_invoice_cost(Double.parseDouble(a[3]));	
				 
				}
				
				sbean.setLoadwisethc(loadmap);
				sbean.setOldPIAList(lCommonUtilityBean);
				sbean.setLineCode(linecode);
				sbean.setVoyageId(rotation);
				sbean.setVoyage_id(voyageId);

				sbean.setLoadingremarks(String.valueOf(row.get("loading_remarks")));
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
				getAccuralsTHC(sbean, "MARSALINER");
				}
				else
				{
					getAccuralsTHC(sbean, linecode);
				}
				HashMap<String, HashMap<String, Object>> loadwisethc = sbean.getLoadwisethc();
				sbean.setLoadwisethc(loadwisethc);
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
				sbean.setContainerList(getContDetails(sbean, "MARSALINER"));
				}
				else
				{
					sbean.setContainerList(getContDetails(sbean, linecode));
				}
 				sbean.setAccrualsthc(sbean.getAccrualsthc());
				StringBuilder sb = new StringBuilder();
				Iterator it = loadwisethc.entrySet().iterator();
				while (it.hasNext()) {
					Map.Entry pair = (Map.Entry) it.next();
					HashMap<String, Object> newmap = (HashMap<String, Object>) pair.getValue();
 					if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("BD")) {
 						String bookingLoading = String.valueOf(newmap.get("LOADING"));
 						List<Map<String, Object>> bookingDetails = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_DETAILS_FOR_REASON,
 								new Object[] {bookingLoading});
 						sb.append("<li>" + String.valueOf(pair.getKey()) + " - The below details related Loading is not created </li>");
 						for (Map bookingDetailsRow : bookingDetails) { 
 							sb.append(bookingDetailsRow.get("voyage_no")+" - VOYAGE, "+ bookingDetailsRow.get("mlo")+" - CUSTOMER, "+ bookingDetailsRow.get("pol")+" - POL, "+ bookingDetailsRow.get("pod")+" - POD, "+ bookingDetailsRow.get("fpod")+" - FPOD, "+ bookingDetailsRow.get("stack")+" - STACK ");
 						}
 						sb.append(" </li> ");
					} else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0&& String.valueOf(pair.getKey()).contains("SU")) {
						sb.append("<li>" + String.valueOf(pair.getKey()) + " - Accruals not posted. </li>");
						/*} else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("FC")) {*/
					}else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("FC")) {
							int ficywithstackusage = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_FICY_WITH_STACKUSAGE, new Object[] { pair.getKey() }, Integer.class);
							if(ficywithstackusage > 0){
						sb.append("<li>" + String.valueOf(pair.getKey()) + " - Unable to find the FI/CY entry/Stack invoice not generated. </li>");}
					} else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("LO")) {
						try {
							
							int count=jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.without_accurals_fifo, new Object[] { pair.getKey() },Integer.class);

							if(count==0 && (!String.valueOf(pair.getKey()).contains("FC") && !newmap.get("flag").equals("1"))){
							String loadigreason = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_REASON, new Object[] { String.valueOf(pair.getKey()) }, String.class);
							sb.append("<li>" + loadigreason + " </li>");
							
							System.out.println("Accrual original loading ::::"+String.valueOf(pair.getKey()));
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}
				
				HashMap<String, HashMap<String, Object>> voyagemap = new HashMap<>();

				Iterator it1 = loadwisethc.entrySet().iterator();
				while (it1.hasNext()) {
					Map.Entry pair = (Map.Entry) it1.next();
					HashMap<String, Object> newmap = (HashMap<String, Object>) pair.getValue();
					
					
					HashMap<String, Object> subvoyagemap=voyagemap.get(String.valueOf(newmap.get("VOYAGE")));
					
					if(subvoyagemap!=null){
 						subvoyagemap.put("VOYAGE", String.valueOf(newmap.get("VOYAGE")));
						subvoyagemap.put("THCCOST", df.format(Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("THCCOST"))))+
								Double.parseDouble(checkDoubleValue(String.valueOf(subvoyagemap.get("THCCOST"))))));
						subvoyagemap.put("ACCURALTHC", df.format(Double.parseDouble(checkDoubleValue(String.valueOf(subvoyagemap.get("ACCURALTHC"))))));						
						subvoyagemap.put("THCCOSTAED", df.format(Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("THCCOSTAED"))))+
								Double.parseDouble(checkDoubleValue(String.valueOf(subvoyagemap.get("THCCOSTAED"))))));
						subvoyagemap.put("allocType", true);
						voyagemap.put(String.valueOf(newmap.get("VOYAGE")),subvoyagemap);
 					}else{
 						 double accuralsTHC =0;
 						try{
 					     accuralsTHC = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_TOTAL_ACCURALS, new Object[] {  String.valueOf(newmap.get("VOYAGE")) }, Double.class);
 						}catch(Exception e){
 							
 						}
 						subvoyagemap=new HashMap<>();
 						subvoyagemap.put("VOYAGE", String.valueOf(newmap.get("VOYAGE")));
						subvoyagemap.put("THCCOST", Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("THCCOST"))))+
								Double.parseDouble(checkDoubleValue(String.valueOf(subvoyagemap.get("THCCOST")))));
						subvoyagemap.put("ACCURALTHC", accuralsTHC);						
						subvoyagemap.put("THCCOSTAED", Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("THCCOSTAED"))))+
								Double.parseDouble(checkDoubleValue(String.valueOf(subvoyagemap.get("THCCOSTAED")))));
						subvoyagemap.put("allocType", true);
						voyagemap.put(String.valueOf(newmap.get("VOYAGE")),subvoyagemap);
						
 					}					 
				 
				}
				sbean.setVoywisethc(voyagemap);
				sbean.setReason(sb.toString());
				lInvoiceApprovalBean.add(sbean);

				sbean = new InvoiceApprovalBean();
				sbean.setTypedata(String.valueOf("TOTAL DISCHARGE EMPTY"));
				sbean.setThccostaed(Double.parseDouble(String.valueOf(row.get("dischargeemptyaed"))));
				sbean.setThccostusd(Double.parseDouble(String.valueOf(row.get("dischargeemptyusd"))));
				sbean.setPort_invoice_cost(Double.parseDouble(String.valueOf(row.get("dischargeemptyaed"))));
				sbean.setLoading_id(checkData(String.valueOf(row.get("loading_id"))));
				sbean.setAmt20aed(Double.parseDouble(String.valueOf(row.get("dischargeempty20"))));
				sbean.setAmt40aed(Double.parseDouble(String.valueOf(row.get("dischargeempty40"))));
				sbean.setCont20(Double.parseDouble(String.valueOf(row.get("dis_empty_20cont"))));
				sbean.setCont40(Double.parseDouble(String.valueOf(row.get("dis_empty_40cont"))));
				
				
				sbean.setOog20Aed(0);
				sbean.setOog40Aed(0);
				sbean.setImco20Aed(0);
				sbean.setImco40Aed(0);
				
				sbean.setContOOG20(0);
				sbean.setContOOG40(0);
				sbean.setContIMCO20(0);
				sbean.setContIMCO40(0);
				
				sbean.setLineCode(linecode);
				sbean.setVoyageId(rotation);
				sbean.setVoyage_id(voyageId);
				sbean.setTblcyfocost(Double.parseDouble(String.valueOf(row.get("tbldischargeemptyusd"))));
				sbean.setLoadwisethc(loadmap);
				sbean.setLoadingremarks(String.valueOf(row.get("loading_remarks")));
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
				sbean.setContainerList(getContDetails(sbean, "MARSALINER"));
				}
				else
				{
					sbean.setContainerList(getContDetails(sbean, linecode));
				}
				sbean.setLoadwisethc(loadwisethc);
				sbean.setAccrualsthc(sbean.getAccrualsthc());
				sbean.setLoadwisethc(loadwisethc);
				sbean.setOldPIAList(lCommonUtilityBean);
				 invoiceapproveddata=invoice.get(String.valueOf("TOTAL DISCHARGE EMPTY"));
					
					if(!checkData(invoiceapproveddata).isEmpty()){
						String a[]=invoiceapproveddata.split("/");
						sbean.setInvoice_no(checkData(a[2]));
						sbean.setRemarks(checkData(a[1]));
						sbean.setStatus(checkData(a[0]));
						sbean.setPort_invoice_cost(Double.parseDouble(a[3]));	
						 
					}
					
					
 				sbean.setReason(sb.toString());
				sbean.setVoywisethc(voyagemap);
				lInvoiceApprovalBean.add(sbean);

				sbean = new InvoiceApprovalBean();
				sbean.setTypedata(String.valueOf("TOTAL LOAD LADEN"));
				sbean.setThccostaed(Double.parseDouble(String.valueOf(row.get("loadladenaed"))) + Double.parseDouble(String.valueOf(row.get("loadimcoaed"))));
				sbean.setThccostusd(Double.parseDouble(String.valueOf(row.get("loadladenusd"))) + Double.parseDouble(String.valueOf(row.get("loadimcousd"))));
				sbean.setPort_invoice_cost(Double.parseDouble(String.valueOf(row.get("loadladenaed")))  + Double.parseDouble(String.valueOf(row.get("loadimcoaed"))));

				sbean.setLoading_id(checkData(String.valueOf(row.get("loading_id"))));
				sbean.setAmt20aed(Double.parseDouble(String.valueOf(row.get("loadladen20"))));
				sbean.setAmt40aed(Double.parseDouble(String.valueOf(row.get("loadladen40"))));
				sbean.setCont20(Double.parseDouble(String.valueOf(row.get("load_laden_20cont"))));
				sbean.setCont40(Double.parseDouble(String.valueOf(row.get("load_laden_40cont"))));
				
				sbean.setOog20Aed(Double.parseDouble(String.valueOf(row.get("loadoog20"))));
				sbean.setOog40Aed(Double.parseDouble(String.valueOf(row.get("loadoog40"))));
				sbean.setImco20Aed(Double.parseDouble(String.valueOf(row.get("loadimco20"))));
				sbean.setImco40Aed(Double.parseDouble(String.valueOf(row.get("loadimco40"))));
				
				sbean.setContOOG20(Double.parseDouble(String.valueOf(row.get("load_oog_20cont"))));
				sbean.setContOOG40(Double.parseDouble(String.valueOf(row.get("load_oog_40cont"))));
				sbean.setContIMCO20(Double.parseDouble(String.valueOf(row.get("load_imco_20cont"))));
				sbean.setContIMCO40(Double.parseDouble(String.valueOf(row.get("load_imco_40cont"))));
				
				sbean.setLineCode(linecode);
				sbean.setVoyageId(rotation);
				sbean.setVoyage_id(voyageId);
				sbean.setLoadwisethc(loadmap);
				sbean.setTblcyfocost(Double.parseDouble(String.valueOf(row.get("tblloadladenusd"))));
				sbean.setLoadingremarks(String.valueOf(row.get("loading_remarks")));
				sbean.setPot(String.valueOf(row.get("potisocode")));
				sbean.setLoadwisethc(loadwisethc);
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
				sbean.setContainerList(getContDetails(sbean, "MARSALINER"));
				}
				else
				{
					sbean.setContainerList(getContDetails(sbean, linecode));
				}
				sbean.setAccrualsthc(sbean.getAccrualsthc());
				sbean.setLoadwisethc(loadwisethc);
				sbean.setOldPIAList(lCommonUtilityBean);
				invoiceapproveddata=invoice.get(String.valueOf("TOTAL LOAD LADEN"));				
				if(!checkData(invoiceapproveddata).isEmpty()){
					String a[]=invoiceapproveddata.split("/");
					sbean.setInvoice_no(checkData(a[2]));
					sbean.setRemarks(checkData(a[1]));
					sbean.setStatus(checkData(a[0]));
					sbean.setPort_invoice_cost(Double.parseDouble(a[3]));	
				 
				}
				sbean.setVoywisethc(voyagemap);
				sbean.setReason(sb.toString());
				lInvoiceApprovalBean.add(sbean);

				sbean = new InvoiceApprovalBean();
				sbean.setTypedata(String.valueOf("TOTAL LOAD EMPTY"));
				sbean.setThccostaed(Double.parseDouble(String.valueOf(row.get("loademptyaed"))));
				sbean.setThccostusd(Double.parseDouble(String.valueOf(row.get("loademptyusd"))));
				sbean.setPort_invoice_cost(Double.parseDouble(String.valueOf(row.get("loademptyaed"))));
				sbean.setLoadwisethc(loadmap);
				sbean.setLoading_id(checkData(String.valueOf(row.get("loading_id"))));
				sbean.setAmt20aed(Double.parseDouble(String.valueOf(row.get("loadempty20"))));
				sbean.setAmt40aed(Double.parseDouble(String.valueOf(row.get("loadempty40"))));
				sbean.setCont20(Double.parseDouble(String.valueOf(row.get("load_empty_20cont"))));
				sbean.setCont40(Double.parseDouble(String.valueOf(row.get("load_empty_40cont"))));
				
				sbean.setOog20Aed(0);
				sbean.setOog40Aed(0);
				sbean.setImco20Aed(0);
				sbean.setImco40Aed(0);
				
				sbean.setContOOG20(0);
				sbean.setContOOG40(0);
				sbean.setContIMCO20(0);
				sbean.setContIMCO40(0);
				
				sbean.setLineCode(linecode);
				sbean.setVoyageId(rotation);
				sbean.setVoyage_id(voyageId);
				sbean.setTblcyfocost(Double.parseDouble(String.valueOf(row.get("tblloademptyusd"))));
				sbean.setLoadingremarks(String.valueOf(row.get("loading_remarks")));
				sbean.setPot(String.valueOf(row.get("potisocode")));
				sbean.setLoadwisethc(loadwisethc);
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
				sbean.setContainerList(getContDetails(sbean, "MARSALINER"));
				}
				else
				{
					sbean.setContainerList(getContDetails(sbean, linecode));
				}
				sbean.setAccrualsthc(sbean.getAccrualsthc());
				sbean.setLoadwisethc(loadwisethc);
				sbean.setOldPIAList(lCommonUtilityBean);
				invoiceapproveddata=invoice.get(String.valueOf("TOTAL LOAD EMPTY"));				
				if(!checkData(invoiceapproveddata).isEmpty()){
					String a[]=invoiceapproveddata.split("/");
					sbean.setInvoice_no(checkData(a[2]));
					sbean.setRemarks(checkData(a[1]));
					sbean.setStatus(checkData(a[0]));
					sbean.setPort_invoice_cost(Double.parseDouble(a[3]));	
				 
				}
				sbean.setVoywisethc(voyagemap);
				sbean.setReason(sb.toString());
				lInvoiceApprovalBean.add(sbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
			e.printStackTrace();
		}
		return lInvoiceApprovalBean;

	}

 
	@Override
	public List<InvoiceApprovalBean> getContainerDetails(InvoiceApprovalBean bean) {
		List<InvoiceApprovalBean> lInvoiceApprovalBean = new ArrayList<>();
		try {

			String loadingId = bean.getLoading_id();
			String type = bean.getTypedata();
			String condition = "";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (type.toUpperCase().contains("LADEN")) {
				condition = " AND upper(slot_msg_dtl.contr_type) ='FULL'";
			}
			if (type.toUpperCase().contains("EMPTY")) {
				condition = " AND upper(slot_msg_dtl.contr_type) ='MT'";
			}

			String query = TransRevenueReportQueryUtil.GET_CONTAINER_DATA + " in ('" + loadingId + "')" + condition;

			lInvoiceApprovalBean = jdbcTemplate.query(
					query,
					new Object[] { bean.getCont20(), bean.getAmt20aed(), bean.getAmt20aed(), bean.getCont20(), bean.getCont40(), bean.getAmt40aed(), bean.getAmt40aed(),
							bean.getCont40(), bean.getVoyageId() }, new BeanPropertyRowMapper<>(InvoiceApprovalBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lInvoiceApprovalBean;

	}

	public List<InvoiceApprovalBean> getContDetails(InvoiceApprovalBean bean, String linecode) {
		List<InvoiceApprovalBean> lInvoiceApprovalBean = new ArrayList<>();
		List<InvoiceApprovalBean> lInvoiceApprovalBean1 = new ArrayList<>();
		InvoiceApprovalBean val =new InvoiceApprovalBean();
		try {

			String type = bean.getTypedata();
			String condition = "", condition1 = "",condition2="";
			int limit = (int) (bean.getCont20() + bean.getCont40());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)) {
				linecode = "MARSALINER";
			}
			
			String Query1 = "select trans_discharge_load.stack_usage,loading_summary.flag, case when (loading_summary.loading_id is null or loading_summary.loading_id ='') or   (loading_summary.approved_by is null or loading_summary.approved_by ='') then 'Not Approved' else 'Approved' end "
					+ " as checkappornot ,shipment_term as shipmentterms,size_type slot_size,voyage_port.voyage_id conn_voyage,agent_voyage_number dischargevoyage,voyage_port.rotation_no,rotation_number,"
					+ " case when (trans_discharge_load.stack_usage_id is not null and trans_discharge_load.stack_usage_id <>'') then trans_discharge_load.stack_usage_id else null_or_empty(loading_id,booking_request_detail.book_dtl_id) end loading_id,designation,container_no"
					+ " ,case when trans_discharge_load.designation='T/S' and imco <> ''  then  'FULL - IMCO'  when trans_discharge_load.designation='T/S' and out_of_guage_ind <> ''  then  'FULL - OOG' when trans_discharge_load.designation='T/S' and out_of_guage_ind = ''  and imco = '' then  'FULL' else 'MT' end contr_type from booking_request_detail "
					+ "inner join booking_request_header on booking_request_detail.book_req_id =booking_request_header.book_req_id "
					+ "left join loading_summary on booking_request_detail.book_dtl_id=loading_summary.book_dtl_id "
					+ "inner join trans_discharge_load on trans_discharge_load.book_dtl_id=booking_request_detail.book_dtl_id "
					+ "inner join voyage_port on voyage_port.port_sequence=booking_request_detail.polseq::int and from_port_id=booking_request_detail.pol and voyage_port.voyage_id=booking_request_header.voyage_no "
					+ " where 1=1 ";
						//(loading_summary.flag !='1' and shipment_term!='FICY') and 1=1 ";

			String Query2 = "select trans_discharge_load.stack_usage,null as flag, 'Approved' as checkappornot, shipment_term as shipmentterms,size_type,curr_voyage,agent_voyage_number, load_rotation,rotation_number,stack_usage.stack_usage_id,designation,container_no,case when trans_discharge_load.designation='T/S' and imco <> ''  then  'FULL - IMCO'  when trans_discharge_load.designation='T/S' and out_of_guage_ind <> ''  then  'FULL - OOG' when trans_discharge_load.designation='T/S' and out_of_guage_ind = ''  and imco = '' then  'FULL' else 'MT' end contr_type from stack_usage "
					+ "inner join trans_discharge_load on trans_discharge_load.stack_usage_id=stack_usage.stack_usage_id where 1=1";
			
			String Query3 = "select trans_discharge_load.stack_usage,null as flag, 'Approved' as checkappornot,shipment_term as shipmentterms,size_type,curr_voyage,agent_voyage_number,"
					+ "  load_rotation,rotation_number,'-' as stack_usage_id,designation,container_no, case when trans_discharge_load.designation='T/S' and imco <> ''  then  'FULL - IMCO'  when trans_discharge_load.designation='T/S' and out_of_guage_ind <> ''  then  'FULL - OOG' when trans_discharge_load.designation='T/S' and out_of_guage_ind = ''  and imco = '' then  'FULL' else 'MT' end contr_type "
					+ " from trans_discharge_load where 1=1 and stackusg_type='ONE SIDE ACTIVITY'  AND line_code in ('VERESK','TASS','MARSALINER','TGX')";
			
			if (type.toUpperCase().contains("LADEN") && type.toUpperCase().contains("DISCHARGE")) {
				condition = " AND designation  ='T/S' and rotation_number = '" + bean.getVoyageId() + "'::text";
				condition1 = " AND designation  ='T/S' and rotation_number = '" + bean.getVoyageId() + "'::text";
				condition2 = " AND designation  ='T/S' and rotation_number = '" + bean.getVoyageId() + "'::text";
			}
			if (type.toUpperCase().contains("EMPTY") && type.toUpperCase().contains("DISCHARGE")) {
				condition = " AND designation ='MT'  and rotation_number  = '" + bean.getVoyageId() + "'::text";
				condition1 = " AND designation ='MT'  and rotation_number  = '" + bean.getVoyageId() + "'::text";
				condition2 = " AND designation ='MT'  and rotation_number  = '" + bean.getVoyageId() + "'::text";
			}
			if (type.toUpperCase().contains("LADEN") && type.toUpperCase().contains("LOAD")) {
				condition = " AND designation  ='T/S' and trim(voyage_port.rotation_no) = '" + bean.getVoyageId() + "'::text";
				condition1 = " AND designation ='T/S' and load_rotation = '" + bean.getVoyageId() + "'::text";
				condition2 = " AND designation ='T/S' and load_rotation = '" + bean.getVoyageId() + "'::text";
			}
			if (type.toUpperCase().contains("EMPTY") && type.toUpperCase().contains("LOAD")) {
				condition = " AND designation ='MT' and trim(voyage_port.rotation_no) = '" + bean.getVoyageId() + "'::text";
				condition1 = " AND designation ='MT' and load_rotation = '" + bean.getVoyageId() + "'::text";
				condition2 = " AND designation ='MT' and load_rotation = '" + bean.getVoyageId() + "'::text";
			}
			condition = condition + " AND null_or_empty(trans_discharge_load.stack_usage_id,trans_discharge_load.book_dtl_id) in ('" + bean.getLoading_id() + "')";
			condition1 = condition1 + " AND trans_discharge_load.stack_usage_id in ('" + bean.getLoading_id() + "')";

			condition = condition + " AND trans_discharge_load.line_code in ('" + linecode + "')";
			condition1 = condition1 + " AND trans_discharge_load.line_code in ('" + linecode + "')";

			String CONTAINER_DATA = "	select distinct stack_usage,flag, dischargevoyage,checkappornot,a.shipmentterms,a.container_no,contr_type,slot_size,conn_voyage,loading_id,"
					+ " round(cast(null_or_empty(case when contr_type in ('FULL' , 'MT') then ( case when  a.slot_size::int=20 then (case when ?=0 then ? else (?/?) end) when a.slot_size::int in (40,45) then  (case when ?=0 then ? else (?/?) end) END) when contr_type in ('FULL - IMCO') then ( case when  a.slot_size::int=20 then (case when ?=0 then ? else (?/?) end) when a.slot_size::int in (40,45) then  (case when ?=0 then ? else (?/?) end) END) when contr_type in ('FULL - OOG') then ( case when  a.slot_size::int=20 then (case when ?=0 then ? else (?/?) end) when a.slot_size::int in (40,45) then  (case when ?=0 then ? else (?/?) end) END)  end ,0.0) as numeric ),2)  rate, "
					+ " case when is_invoiced='t' then 'true' else 'false' end as is_invoiced   from ( "
					+ Query1
					+ condition
					+ " union "
					+ Query2
					+ condition1
					+ " union "
					+ Query3
					+ condition2
					+ " 		) a left join (select ap.voyage_id as voyage ,cont.* from trans_voy_invoice_approval ap inner join trans_voy_invoice_approval_cont cont on ap.id = cont.trans_voy_invoice_appr_id ) tv on tv.voyage =? and tv.container_no=a.container_no  ";

			String query = CONTAINER_DATA;
			System.out.println("getContDetails" +query);
			lInvoiceApprovalBean = jdbcTemplate.query(
					query,
					new Object[] { bean.getCont20(), bean.getAmt20aed(), bean.getAmt20aed(), bean.getCont20(), bean.getCont40(), bean.getAmt40aed(), bean.getAmt40aed(),
							bean.getCont40(),
							
							bean.getContIMCO20(), bean.getImco20Aed(), bean.getImco20Aed(), bean.getContIMCO20(), bean.getContIMCO40(), bean.getImco40Aed(), bean.getImco40Aed(),
							bean.getContIMCO40(),
							
							bean.getContOOG20(), bean.getOog20Aed(), bean.getOog20Aed(), bean.getContOOG20(), bean.getContOOG40(), bean.getOog40Aed(), bean.getOog40Aed(),
							bean.getContOOG40(), 
							
							bean.getVoyageId() }, new BeanPropertyRowMapper<>(InvoiceApprovalBean.class));
			
			
			//FICY without stackusage new logic start //
			if (type.toUpperCase().contains("LOAD")) {
			String CONTAINER_DATA_FICY = " select distinct dischargevoyage,checkappornot,a.shipmentterms,a.container_no,contr_type,slot_size,conn_voyage,loading_id, round(cast(null_or_empty(case when contr_type in ('FULL' , 'MT') then ( case when  a.slot_size::int=20 then (case when ?=0 then ? else (?/?) end) when a.slot_size::int in (40,45) then  (case when ?=0 then ? else (?/?) end) END) when contr_type in ('FULL - IMCO') then ( case when  a.slot_size::int=20 "
					+ " then (case when ?=0 then ? else (?/?) end) when a.slot_size::int in (40,45) then  (case when ?=0 then ? else (?/?) end) END) when contr_type in ('FULL - OOG') then ( case when  a.slot_size::int=20 then (case when ?=0 then ? else (?/?) end) when a.slot_size::int in (40,45) then  (case when ?=0 then ? else (?/?) end) END)  end ,0.0) as numeric ),2)  rate,  case when is_invoiced='t' then 'true' else 'false' end as is_invoiced   from ("
					+ " select case when (loading_summary.loading_id is null or loading_summary.loading_id ='') or   (loading_summary.approved_by is null or loading_summary.approved_by ='') then 'Not Approved' else 'Approved' end  as checkappornot ,"
					+ " shipment_term as shipmentterms,size_type slot_size,curr_voyage conn_voyage,agent_voyage_number dischargevoyage,curr_rotation,rotation_number, case when (trans_discharge_load.stack_usage_id is not null and trans_discharge_load.stack_usage_id <>'') then trans_discharge_load.stack_usage_id "
					+ " else null_or_empty(loading_id,booking_request_detail.book_dtl_id) end loading_id,designation,container_no ,case when trans_discharge_load.designation='T/S' and imco <> ''  then  'FULL - IMCO'  when trans_discharge_load.designation='T/S' and out_of_guage_ind <> ''  then  'FULL - OOG' when trans_discharge_load.designation='T/S' and out_of_guage_ind = ''  and imco = '' then  'FULL' else 'MT' end contr_type from booking_request_detail "  
					+ " inner join booking_request_header on booking_request_detail.book_req_id =booking_request_header.book_req_id " 
					+ " left join loading_summary on booking_request_detail.book_dtl_id=loading_summary.book_dtl_id "  
					+ " inner join trans_discharge_load on trans_discharge_load.book_dtl_id=booking_request_detail.book_dtl_id "  
					+ " where  1=1 and (trans_discharge_load.shipment_term='FICY' and null_or_empty(trans_discharge_load.stack_usage)=true ) "  
					+ " and trim(trans_discharge_load.curr_rotation) = '" + bean.getVoyageId() + "' AND trans_discharge_load.book_dtl_id in ('" + bean.getLoading_id() + "') AND trans_discharge_load.line_code in ('" + linecode + "') "
					+ " ) a left join (select ap.voyage_id as voyage ,cont.* from trans_voy_invoice_approval ap inner join trans_voy_invoice_approval_cont cont on ap.id = cont.trans_voy_invoice_appr_id ) tv on tv.voyage =? and tv.container_no=a.container_no ";
			
			String query_ficy = CONTAINER_DATA_FICY;
			System.out.println("CONTAINER_DATA_FICY :" + query_ficy);
			lInvoiceApprovalBean1 = jdbcTemplate.query(
					query_ficy,
					new Object[] { bean.getCont20(), bean.getAmt20aed(), bean.getAmt20aed(), bean.getCont20(), bean.getCont40(), bean.getAmt40aed(), bean.getAmt40aed(),
							bean.getCont40(),
							
							bean.getContIMCO20(), bean.getImco20Aed(), bean.getImco20Aed(), bean.getContIMCO20(), bean.getContIMCO40(), bean.getImco40Aed(), bean.getImco40Aed(),
							bean.getContIMCO40(),
							
							bean.getContOOG20(), bean.getOog20Aed(), bean.getOog20Aed(), bean.getContOOG20(), bean.getContOOG40(), bean.getOog40Aed(), bean.getOog40Aed(),
							bean.getContOOG40(), 
							
							bean.getVoyageId() }, new BeanPropertyRowMapper<>(InvoiceApprovalBean.class));
			
			lInvoiceApprovalBean.addAll(lInvoiceApprovalBean1);
			}
			//FICY without stackusage new logic end //
			
			HashMap<String, HashMap<String, Object>> lmap = bean.getLoadwisethc();
			HashMap<String, Double> data = new HashMap<>();
			Double accrualsthc = 0.0;
			for (int i = 0; i < lInvoiceApprovalBean.size(); i++) {
				InvoiceApprovalBean ibean = lInvoiceApprovalBean.get(i);
				if (data.get(ibean.getLoading_id()) == null) {
					Map<String, Object> map = lmap.get(String.valueOf(ibean.getLoading_id()));
					if (map != null) {
						accrualsthc = accrualsthc + Double.parseDouble(checkDoubleValue(String.valueOf(map.get("ACCURALTHC"))));
						data.put(ibean.getLoading_id(), Double.parseDouble(checkDoubleValue(String.valueOf(map.get("ACCURALTHC")))));
					}
				}

			}
			
			//TGX STACK WITH NON DRY CNTR CHECK - Start//
			String tgxwith_nondrycntr = "select count(*) from trans_discharge_load  where line_code='TGX' and(rotation_number ='"+bean.getVoyageId() + "' or curr_rotation ='"+bean.getVoyageId() + "') and reversed is null and (designation='MT' or null_or_empty(out_of_guage_ind)=false or null_or_empty(imco)=false or null_or_empty(imco_code_2)=false or null_or_empty(imco_code_3)=false)";
			  System.out.println("TGX STACK WITH NON DRY CNTR :" + tgxwith_nondrycntr);
			   int count = jdbcTemplate.queryForObject(
					   tgxwith_nondrycntr,
						new Object[] {  },Integer.class);
			   if(count > 0) {
	                  val.setMessage("Containers are uploaded in TGX Stack with Non-DRY(IMCO, OOG, or MTY). Please check with T/S team before PIA generation");	 
			  }
			   lInvoiceApprovalBean.add(val);
			 //TGX STACK WITH NON DRY CNTR CHECK - End//
			   
			DecimalFormat df = new DecimalFormat("#.##");
			bean.setAccrualsthc(Double.parseDouble((df.format(accrualsthc))));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceApprovalBean;

	}

	public List<InvoiceApprovalBean> getAccuralsTHC(InvoiceApprovalBean bean, String linecode) {
		List<InvoiceApprovalBean> lInvoiceApprovalBean = new ArrayList<>();
		try {

			String type = bean.getTypedata();
			String condition = "", condition1 = "";
			if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
				linecode="MARSALINER";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			/*String Query1 = "select case when (loading_summary.loading_id is null or loading_summary.loading_id ='') or   (loading_summary.approved_by is null or loading_summary.approved_by ='') then 'Not Approved' else 'Approved' end "
					+ " as checkappornot ,shipment_term as shipmentterms,size_type slot_size,voyage_port.voyage_id conn_voyage,agent_voyage_number dischargevoyage,voyage_port.rotation_no,rotation_number"
					+ ",case when (trans_discharge_load.stack_usage_id is not null and trans_discharge_load.stack_usage_id <>'') then trans_discharge_load.stack_usage_id else null_or_empty(loading_id,booking_request_detail.book_dtl_id) end loading_id,designation,container_no"
					+ " ,case when trans_discharge_load.designation='T/S' then 'FULL' else 'MT' end  contr_type from booking_request_detail "
					+ "inner join booking_request_header on booking_request_detail.book_req_id =booking_request_header.book_req_id "
					+ "left join loading_summary on booking_request_detail.book_dtl_id=loading_summary.book_dtl_id "
					+ "inner join trans_discharge_load on trans_discharge_load.book_dtl_id=booking_request_detail.book_dtl_id "
					+ "inner join voyage_port on voyage_port.port_sequence=loading_summary.port_sequence::int and from_port_id=booking_request_detail.pol and voyage_port.voyage_id=booking_request_header.voyage_no "
					+ " where 1=1 ";*/
			
			String Query1 = "with loading_dtl as (select case when (loading_summary.loading_id is null or loading_summary.loading_id ='') or   (loading_summary.approved_by is null or loading_summary.approved_by ='') then 'Not Approved' else 'Approved' end "
					+ " as checkappornot ,shipment_term as shipmentterms,size_type slot_size,voyage_port.voyage_id conn_voyage,agent_voyage_number dischargevoyage,voyage_port.rotation_no,rotation_number"
					+ ",case when (trans_discharge_load.stack_usage_id is not null and trans_discharge_load.stack_usage_id <>'') then trans_discharge_load.stack_usage_id else null_or_empty(loading_id,booking_request_detail.book_dtl_id) end loading_id,designation,container_no"
					+ " ,case when trans_discharge_load.designation='T/S' then 'FULL' else 'MT' end  contr_type from booking_request_detail "
					+ "inner join booking_request_header on booking_request_detail.book_req_id =booking_request_header.book_req_id "
					+ "left join loading_summary on booking_request_detail.book_dtl_id=loading_summary.book_dtl_id "
					+ "inner join trans_discharge_load on trans_discharge_load.book_dtl_id=booking_request_detail.book_dtl_id "
					+ "inner join voyage_port on voyage_port.port_sequence=booking_request_detail.polseq::int and from_port_id=booking_request_detail.pol and voyage_port.voyage_id=booking_request_header.voyage_no "
					+ " where (loading_summary.flag !='1' and shipment_term!='FICY') and 1=1 ";

			String Query2 = "select 'Approved' as checkappornot, shipment_term as shipmentterms,size_type,curr_voyage,agent_voyage_number, load_rotation,rotation_number,stack_usage.stack_usage_id,designation,container_no,case when trans_discharge_load.designation='T/S' then 'FULL' else 'MT' end  contr_type from stack_usage "
					+ "inner join trans_discharge_load on trans_discharge_load.stack_usage_id=stack_usage.stack_usage_id where 1=1";

			condition = condition + " AND   null_or_empty(trans_discharge_load.stack_usage_id,trans_discharge_load.book_dtl_id) in ('" + bean.getLoading_id() + "')";
			condition1 = condition1 + " AND trans_discharge_load.stack_usage_id in ('" + bean.getLoading_id() + "')";

			condition = condition + " AND trans_discharge_load.line_code in ('" + linecode + "')";
			condition1 = condition1 + " AND trans_discharge_load.line_code in ('" + linecode + "')";

			/*String AccuralThcAmt = "select sum(rev) from (select null_or_empty(sum(journal_creditusd),0) as rev from journalvoucher_dtl,jv_ts_port_cost_bk where  journal_account_head ='20050017' and journalvoucher_dtl.port like 'JEA%'  and port_sequence is not null and port_sequence<>'' and port_sequence::int<>0  and  journal_no like '%JVTS%' and journal_account_head=account_head and  journal_narration=systemnarration "
					+ "and journal_voyage =voyage_id  and loading_no in (select loading_id from ("
					+ Query1
					+ condition
					+ ") a) "
					+ "union "
					+ " select null_or_empty(sum(journal_creditusd),0) as rev from journalvoucher_dtl,jv_ts_port_cost_bk where  journal_account_head ='20050017' and journalvoucher_dtl.port like 'JEA%'  and port_sequence is not null and port_sequence<>'' and port_sequence::int<>0  and  journal_no like '%JVTS%' and journal_account_head=account_head and  journal_narration=systemnarration "
					+ "and journal_voyage =voyage_id  and loading_no in (select loading_id from (select * from loading_summary where (voyage_id,pol,pod,fpod,mlo,subslot) in (select agent_voyage_number,load_port,pot1,pot1,mlo,null_or_empty(sub_slot,'BA1000')  from trans_discharge_load  where stack_usage_id  in (select stack_usage_id from ("
					+ Query2
					+ condition1
					+ ") a) ) and shipment='FI/CY') a) "
					+ "union "
					+ "select null_or_empty(sum(journal_creditusd),0) as rev from journalvoucher_dtl,stack_inv_cost where journal_account_head ='20050017' "
					+ " and journal_account_head=account_head and  journal_no like '%JVT%' and journal_narration=systemnarration and loading_no in (select stack_usage_id from ("
					+ Query2 + condition1 + ") a) ) rev";*/

				String AccuralThcAmt = "select  rev,invoice_no,loading_no, journal_voyage from (select null_or_empty(sum(journal_creditusd),0) as rev,invoice_no,case when shipmentterms='TBL' and  rotation_number='"+bean.getVoyageId()+"' then loading_id else loading_no end as loading_no,"
					+ " case when shipmentterms='TBL' and rotation_number='"
					+ bean.getVoyageId()
					+ "' then dischargevoyage else journal_voyage end journal_voyage from journalvoucher_dtl"
					//to bring accurate cost port//
					+ " inner join jv_ts_port_cost_bk on journal_account_head=account_head and (substring(journal_narration,35,8)=loading_no or substring(journal_narration,35,9)=loading_no) and (journalvoucher_dtl.port = jv_ts_port_cost_bk.port1 or journalvoucher_dtl.port = jv_ts_port_cost_bk.port) "
					+ " inner join (select distinct shipmentterms,rotation_number,dischargevoyage,loading_id,dis_loading,  case when shipmentterms='TBL' and  rotation_number='"+bean.getVoyageId()+"' then dis_loading else loading_id end as load_id from ("
					+ Query1
					+ condition
					+ ")select *, case when substr(loading_id, 1, 2)='BD' then (select loading_id from loading_summary where book_dtl_id in(select booking_req_dtl_id from transhipment_request_detail where transhipment_dtl_id in"
					+ "(select transhipment_dtl_id from booking_request_detail where book_dtl_id =loading_dtl.loading_id ))) else (select loading_id from loading_summary where book_dtl_id in"
					+ "(select booking_req_dtl_id from transhipment_request_detail where transhipment_dtl_id in(select transhipment_dtl_id from booking_request_detail where book_dtl_id in"
					+ "(select book_dtl_id from loading_summary where loading_id =loading_dtl.loading_id) ))) end as dis_loading  from loading_dtl)"
					
					+ " a) ls on ls.load_id=loading_no"
					+ " where  journal_account_head ='20050017' "
					//+ " and journalvoucher_dtl.port like 'JEA%'  "
					+ " and null_or_empty(journalvoucher_dtl.port)=false "
					+ " and port_sequence is not null and port_sequence<>'' and port_sequence::int<>0"
					+ "  and  journal_no like '%JVTS%'    "
					// + "  and loading_no in (select loading_id from ("+Query1
					// +condition+") a)"
					+ " group by invoice_no,loading_no,journal_voyage,dischargevoyage,rotation_number,shipmentterms,shipmentterms,loading_id having  null_or_empty(sum(journal_creditusd),0)>0"
					+ " union "
					+ " select null_or_empty(sum(journal_creditusd),0) as rev,invoice_no,loading_no,journal_voyage from journalvoucher_dtl,jv_ts_port_cost_bk where  journal_account_head ='20050017' "
					//+ " and journalvoucher_dtl.port like 'JEA%'
					+ " and null_or_empty(journalvoucher_dtl.port)=false "
					//to bring accurate cost port//
					+ " and (journalvoucher_dtl.port = jv_ts_port_cost_bk.port1 or journalvoucher_dtl.port = jv_ts_port_cost_bk.port) "
					+ " and port_sequence is not null and port_sequence<>'' and port_sequence::int<>0  and  journal_no like '%JVTS%' and journal_account_head=account_head and (substring(journal_narration,35,8)=loading_no or substring(journal_narration,35,9)=loading_no) and (journalvoucher_dtl.port = jv_ts_port_cost_bk.port1 or journalvoucher_dtl.port = jv_ts_port_cost_bk.port)  "
					+ " and loading_no in (select loading_id from (select * from loading_summary where (voyage_id,pol,pod,fpod,mlo,subslot) in (select agent_voyage_number,load_port,pot1,pot1,mlo,null_or_empty(sub_slot,'BA1000')  from trans_discharge_load  where stack_usage_id  in (select stack_usage_id from( "
					+ Query2
					+ condition1
					+ ") a) ) and shipment='FI/CY') a) group by invoice_no,loading_no,journal_voyage "
					+ " union "
					+ "select null_or_empty(sum(journal_creditusd),0) as rev , stack_usage_id as invoice_no,stack_usage_id as loading_no,journal_voyage  from "
					+ "(select journal_voyage, journal_no,substr(journal_narration,38,8) as narration,journal_account_head,journal_creditusd  from journalvoucher_dtl "
					+ "where journal_narration like 'System Stack Usage cost posting%' and journal_account_head ='20050017' and journal_no like '%JVT%') jv "
					+ "inner join stack_usage st on jv.narration =stack_usage_id and stack_usage_id in ("
					+ "select stack_usage_id from("
					+ Query2 
					+ " and (stack_usage.stack_usage_id like 'SU%' or stack_usage.stack_usage_id like 'FC%' ) and null_or_empty(approved_by)=false "
					+ condition1 
					+ ") a) group by invoice_no,loading_no,journal_voyage"
					+ " union "
					+ "select null_or_empty(sum(journal_creditusd),0) as rev , stack_invoice_id as invoice_no,stack_usage_id as loading_no,journal_voyage  from "
					+ "(select journal_voyage, journal_no,substr(journal_narration,38,12) as narration,journal_account_head,journal_creditusd  from journalvoucher_dtl "
					+ "where journal_narration like 'System Stack Usage cost posting%' and journal_account_head ='20050017' and journal_no like '%JVT%') jv "
					+ "inner join stack_usage st on jv.narration =stack_invoice_id and stack_usage_id in ("
					+ "select stack_usage_id from ("
					+ Query2 + condition1 + ") a) group by invoice_no,loading_no,journal_voyage) rev ";

			System.out.println("AccuralThcAmt--" + AccuralThcAmt);
			HashMap<String, HashMap<String, Object>> lmap = bean.getLoadwisethc();
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AccuralThcAmt, new Object[] {});
			Double accrualsthc = 0.0;
			String voyage = "";
			for (Map row : rows1) {

				Map<String, Object> map = lmap.get(String.valueOf(row.get("loading_no")));
				if (map != null) {

					map.put("VOYAGE", String.valueOf(row.get("journal_voyage")));
					map.put("ACCURALTHC", String.valueOf(row.get("rev")));

				} else {
					String stackquery = "select distinct stack_usage_id  from trans_discharge_load "
							+ " where (agent_voyage_number,load_port,pot1,pot1,mlo,null_or_empty(sub_slot,'BA1000')) in "
							+ " (select voyage_id,pol,pod,fpod,mlo,subslot from loading_summary where loading_id='" + String.valueOf(row.get("loading_no")) + "') limit 1";

					String stackusageid ="";
try{
	stackusageid = jdbcTemplate.queryForObject(stackquery, new Object[] {}, String.class);
}catch(Exception e){
	
}
					map = lmap.get(stackusageid);
					if (map != null) {
						voyage = String.valueOf(row.get("journal_voyage"));
						map.put("VOYAGE", String.valueOf(row.get("journal_voyage")));
						map.put("ACCURALTHC", String.valueOf(row.get("rev")));
					}
				}

				accrualsthc = accrualsthc + Double.parseDouble(checkNullValue(String.valueOf(row.get("rev"))));

			}
			/*CODE ADDED FOR ONE SIDE ACTIVITY*/
			Map<String, Object> map = lmap.get(String.valueOf("-"));
			if (map != null) {
			map.put("VOYAGE", voyage);
			map.put("ACCURALTHC", String.valueOf(map.get("THCCOST")));
			}
			DecimalFormat df = new DecimalFormat("#.##");

			bean.setLoadwisethc(lmap);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceApprovalBean;

	}

	public List<InvoiceApprovalBean> getDischargeContDetails(InvoiceApprovalBean bean, String linecode) {
		List<InvoiceApprovalBean> lInvoiceApprovalBean = new ArrayList<>();
		try {

			String type = bean.getTypedata();
			String condition = "";
			int limit = (int) (bean.getCont20() + bean.getCont40());
			if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
				linecode="MARSALINER";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (type.toUpperCase().contains("LADEN") && type.toUpperCase().contains("DISCHARGE")) {
				condition = " AND designation  ='T/S' and upper(discharge::text) = 'DISCHARGE'::text";
			}
			if (type.toUpperCase().contains("EMPTY") && type.toUpperCase().contains("DISCHARGE")) {
				condition = " AND designation ='MT'  and upper(discharge::text) = 'DISCHARGE'::text";
			}
			if (type.toUpperCase().contains("LADEN") && type.toUpperCase().contains("LOAD")) {
				condition = " AND designation  ='T/S' and upper(loaded::text) = 'LOAD'::text ";
			}
			if (type.toUpperCase().contains("EMPTY") && type.toUpperCase().contains("LOAD")) {
				condition = " AND designation ='MT' and upper(loaded::text) = 'LOAD'::text";
			}

			if (!linecode.isEmpty()) {
				condition = condition + " AND Line_code='" + linecode + "'";
			}
			// if(!checkData(bean.getLoadingremarks()).contains("BUNDLE")){
			condition = condition + " limit " + limit;
			// }

			String query = TransRevenueReportQueryUtil.DISCHARGE_DATA + condition;
			//System.out.println(query);
			lInvoiceApprovalBean = jdbcTemplate.query(
					query,
					new Object[] { bean.getCont20(), bean.getAmt20aed(), bean.getAmt20aed(), bean.getCont20(), bean.getCont40(), bean.getAmt40aed(), bean.getAmt40aed(),
							bean.getCont40(), bean.getVoyageId(), bean.getVoyageId() }, new BeanPropertyRowMapper<>(InvoiceApprovalBean.class));

			String AccuralThcAmt = "select sum(rev) from (select null_or_empty(sum(journal_creditusd),0) rev from journalvoucher_dtl where journal_account_head ='20050017' "
					+ "and port like 'JEA%'  and port_sequence is not null and port_sequence<>'' and port_sequence::int<>0  and  journal_no like '%JVTS%' and journal_narration in(select systemnarration from (select systemnarration,loading_no from accurals_ts_cost) a"
					+ " where loading_no in (select loading_id from (select loading_id  from loading_summary) a where  loading_id in (select loading_id from ("
					+ TransRevenueReportQueryUtil.DISCHARGE_DATA_loading + condition + ")a)))" + " union "
					+ " select null_or_empty(sum(journal_creditusd),0) from journalvoucher_dtl where journal_account_head ='20050017' "
					+ "  and  journal_no like '%JVT%' and journal_narration in(select systemnarration from (select systemnarration,loading_no from stack_inv_cost ) a"
					+ " where loading_no in ( select stack_usage_id from stack_usage where  stack_usage_id in (select loading_id from ("
					+ TransRevenueReportQueryUtil.DISCHARGE_DATA_loading + condition + ")a)))) a";

			Double accrualsthc = jdbcTemplate.queryForObject(AccuralThcAmt, new Object[] { bean.getVoyageId(), bean.getVoyageId(), bean.getVoyageId(), bean.getVoyageId() },
					Double.class);
			bean.setAccrualsthc(accrualsthc);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceApprovalBean;

	}

	 

	@Override
	public TransRevenueReportResultBean insertinvoiceApproval(List<InvoiceApprovalBean> lInvoiceApprovalBean) {
		TransRevenueReportResultBean rbean = new TransRevenueReportResultBean();
		try {
			String status = "";
			String voyage = "";
			String rotationNo = "";
			double cost = 0.0;
			double tblcost = 0.0;
			double accualscost = 0.0;
			String pot = "";
			String date = "";
			String invoiceno = "";
			String linecode = "";
			boolean shortProvision = false;
			boolean excessProvision = false;
			boolean ispartial = false;
			String acctheadcode ="";
			String dtlaccount="";
			String currency="";
			Double exrate;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (lInvoiceApprovalBean.size() > 0) {

				int i = 0;
				double loadLaden=0.0,loadEmpty=0.0,dischargeLaden=0.0,dischargeEmpty=0.0,totaldlAed=0.0;
				HashMap<String, HashMap<String, Object>> loadmap = new HashMap<>();
				HashMap<String, HashMap<String, Object>> voyagemap = new HashMap<>();
				for (InvoiceApprovalBean bean : lInvoiceApprovalBean) {
					
					if(bean.getTypedata().equalsIgnoreCase("TOTAL DISCHARGE LADEN")) {
						dischargeLaden = bean.getThccostaed();
					}
					if(bean.getTypedata().equalsIgnoreCase("TOTAL DISCHARGE EMPTY")) {
						dischargeEmpty = bean.getThccostaed();
					}
					if(bean.getTypedata().equalsIgnoreCase("TOTAL LOAD LADEN")) {
						loadLaden = bean.getThccostaed();
					}
					if(bean.getTypedata().equalsIgnoreCase("TOTAL LOAD EMPTY")) {
						loadEmpty = bean.getThccostaed();
					}
					
					
					final InvoiceApprovalBean rrbean = bean;
					rotationNo = rrbean.getVoyageId(); 
					status = status + "," + bean.getStatus();
					voyage = bean.getVoyage_id(); 
					pot = bean.getPot();
					date = bean.getDataOfIssue();
					linecode = bean.getLineCode();
					if (!checkData(bean.getInvoice_no()).isEmpty()) {
						invoiceno = bean.getInvoice_no();
					}
					if (i == 0) {
						
						//ispartial = bean.isAllocType();
						 loadmap = bean.getLoadwisethc();
						 voyagemap = bean.getVoywisethc();
						 
					}
					i++;
				}

				if (!status.contains("Reject")) {			 
					acctheadcode = "VMER0001";
					dtlaccount = "20050017";
				
					if (!linecode.isEmpty() && linecode.trim().equalsIgnoreCase("TASS")) {
						acctheadcode = "VTRA0013";
						dtlaccount = "20050004";
						currency = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_CURRENCY_CHECK,new Object[] {acctheadcode},String.class);
						exrate = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_EXRATE_CHECK,new Object[] {acctheadcode},Double.class);
					
					}else if (!linecode.isEmpty() && linecode.trim().equalsIgnoreCase("MARSALINER")) {
						acctheadcode = "VDUB0003";
						dtlaccount = "20050017";	
						currency = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_CURRENCY_CHECK,new Object[] {acctheadcode},String.class);
						exrate = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_EXRATE_CHECK,new Object[] {acctheadcode},Double.class);

					}else if (!linecode.isEmpty() && linecode.trim().equalsIgnoreCase("TGX")) {
						acctheadcode = "VTRA0012";
						dtlaccount = "20050017";
						currency = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_CURRENCY_CHECK,new Object[] {acctheadcode},String.class);
						exrate = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_EXRATE_CHECK,new Object[] {acctheadcode},Double.class);
						
					}else{
						acctheadcode = "VMER0001";
						dtlaccount = "20050017";
						currency = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_CURRENCY_CHECK,new Object[] {acctheadcode},String.class);
						exrate = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_DETAIL_SUPPLIER_EXRATE_CHECK,new Object[] {acctheadcode},Double.class);
						
					}
					
					
					
					totaldlAed = dischargeLaden + dischargeEmpty + loadLaden + loadEmpty;
					DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();

					objDisbursementInvoiceBean.setPuchaseInvoiceDate(date);
					objDisbursementInvoiceBean.setPurchaseOrderNo("");
					objDisbursementInvoiceBean.setSupplier(acctheadcode);
					objDisbursementInvoiceBean.setDueDate(date);
					//objDisbursementInvoiceBean.setCurrency("AED");
					objDisbursementInvoiceBean.setCurrency(currency);
					objDisbursementInvoiceBean.setExchangeRate(exrate);
					objDisbursementInvoiceBean.setPartyInvoiceNo(invoiceno);
					objDisbursementInvoiceBean.setPartyInvoiceDate(date);					
					objDisbursementInvoiceBean.setCompany("C0001");
					objDisbursementInvoiceBean.setDescription("System Invoice Approval " + rotationNo);
				

					List<DisbursementInvoiceDtlBean> alDetailList = new ArrayList<>();
					List<DisbursementInvoiceDtlBean> alDetailList1 = new ArrayList<>();
					
					boolean partialFlag=false;
					for (Map.Entry<String, HashMap<String, Object>> entry : voyagemap.entrySet()) {
						String key = entry.getKey();
						HashMap<String, Object> value = entry.getValue();
						if(Double.parseDouble(String.valueOf(value.get("THCCOST")))!=0){
					
						DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean = new DisbursementInvoiceDtlBean();

						objDisbursementInvoiceDtlBean.setAccountHeadCode(dtlaccount);
						objDisbursementInvoiceDtlBean.setCurrency(currency);
						objDisbursementInvoiceDtlBean.setExchangeRate(exrate);
						
						for(InvoiceApprovalBean bean : lInvoiceApprovalBean){
							
							if(!bean.getStatus().equalsIgnoreCase("Approved")) {
								partialFlag =true;
							}
						}
						
						double thcRate = 0;
						double totalthcRate =0;
					//	if(partialFlag) {
						for(InvoiceApprovalBean bean : lInvoiceApprovalBean){
							
							for(InvoiceApprovalBean containerBean : bean.getContainerList()){
								 
								 if(containerBean.isIs_invoiced()){
									 
									 String contVoyage = "";
									 if(("STACKUSAGE".equalsIgnoreCase(containerBean.getShipmentterms()) || "FICY".equalsIgnoreCase(containerBean.getShipmentterms())) && "Y".equalsIgnoreCase(containerBean.getStack_usage())){
										 contVoyage = containerBean.getDischargevoyage();
									 }
									 else if ("FICY".equalsIgnoreCase(containerBean.getShipmentterms()) && 
									         ("N".equalsIgnoreCase(containerBean.getStack_usage()) || 
									          containerBean.getStack_usage() == null || 
									          containerBean.getStack_usage().isEmpty()) && 
									         (containerBean.getFlag() != null && 
									          !containerBean.getFlag().isEmpty() && 
									          !"1".equals(containerBean.getFlag()))) {    //FICY loading as the first leg, does not post accruals
										 contVoyage = containerBean.getDischargevoyage();
									 }
									 else if("CYFO".equalsIgnoreCase(containerBean.getShipmentterms())){
										 contVoyage = containerBean.getConn_voyage();
									 }else if("TBL".equalsIgnoreCase(containerBean.getShipmentterms())){
											 if(bean.getTypedata().contains("LOAD"))
												 contVoyage = containerBean.getConn_voyage();
											 else
												 contVoyage = containerBean.getDischargevoyage();
									 }
									 
									if(contVoyage.equalsIgnoreCase(String.valueOf(value.get("VOYAGE"))) ){
										 
										 thcRate +=  containerBean.getRate();
										 System.out.println("contVoyage thcRate : " + thcRate);
									 }
									 
								 }
							 }
							
						}
						objDisbursementInvoiceDtlBean.setTcAmount(thcRate);
					    objDisbursementInvoiceDtlBean.setBcAmount(thcRate/3.674);
					    cost=cost+thcRate;
					    System.out.println("cost thcRate: " + thcRate);
					    System.out.println("cost: " + cost);
						/*}
						 
						
						 
						 else {
							 
							 for(InvoiceApprovalBean bean : lInvoiceApprovalBean){
								 objDisbursementInvoiceDtlBean.setTcAmount(bean.getThccostaed());
								// objDisbursementInvoiceDtlBean.setBcAmount(Double.parseDouble(String.valueOf(value.get("THCCOSTAED")))/3.674);
								 objDisbursementInvoiceDtlBean.setBcAmount(bean.getThccostusd());
								 cost=cost+bean.getThccostaed();
								 System.out.println("costpartelse: " + bean.getThccostaed());
								 System.out.println("costpartelse1: " + cost);
							 }
							
						 }*/
							
							
						/*objDisbursementInvoiceDtlBean.setTcAmount(Double.parseDouble(String.valueOf(value.get("THCCOSTAED"))));
						objDisbursementInvoiceDtlBean.setBcAmount(Double.parseDouble(String.valueOf(value.get("THCCOSTAED")))/3.6725);*/
						objDisbursementInvoiceDtlBean.setVoyageCode(String.valueOf(value.get("VOYAGE")));
						objDisbursementInvoiceDtlBean.setEstAmount(Double.parseDouble(String.valueOf(value.get("ACCURALTHC"))));
						objDisbursementInvoiceDtlBean.setCompanyCode("C0001");
						objDisbursementInvoiceDtlBean.setStatus("A");
						objDisbursementInvoiceDtlBean.setRemarks("System Invoice Approval " + voyage);
						objDisbursementInvoiceDtlBean.setPortCode("1-AEJE1");
						objDisbursementInvoiceDtlBean.setStatus(Boolean.parseBoolean(String.valueOf(value.get("allocType"))) == true ? "P" : "A");
						objDisbursementInvoiceDtlBean.setSubAccountCode("");
						objDisbursementInvoiceDtlBean.setLoadingid(key);
						if(Boolean.parseBoolean(String.valueOf(value.get("allocType")))== true){
							ispartial=Boolean.parseBoolean(String.valueOf(value.get("allocType")));
						}
						
						alDetailList.add(objDisbursementInvoiceDtlBean);
						//cost=cost+Double.parseDouble(String.valueOf(value.get("THCCOSTAED")));
						/*cost=cost+thcRate;
						System.out.println("alDetailList :" + thcRate);
						System.out.println("alDetailList Cost :" + cost);*/
						accualscost=accualscost+Double.parseDouble(String.valueOf(value.get("ACCURALTHC")));
						
						}
					}
					
					if(partialFlag) {
						
						for(int ii =0; ii<=alDetailList.size(); ii++) {
							
							if(ii == alDetailList.size() ) {
								
								if(cost != totaldlAed) {
									System.out.println("COST - " + cost);
									System.out.println("TOTAL AED - " + totaldlAed);
									double missedAmt =  totaldlAed - cost;
									cost +=missedAmt;
									
									alDetailList.get(ii -1).setTcAmount(alDetailList.get(ii -1).getTcAmount() + missedAmt);
									alDetailList.get(ii -1).setBcAmount(alDetailList.get(ii -1).getBcAmount() + missedAmt/3.674);
								}
							}
							
						}
					}
					
					alDetailList1.addAll(alDetailList);
					
					for(DisbursementInvoiceDtlBean dtl : alDetailList1) {
						
						if(dtl.getTcAmount() == 0) {
							alDetailList.remove(dtl);
						}
					}
					objDisbursementInvoiceBean.setBcAmount(cost/3.674);
					objDisbursementInvoiceBean.setTcAmount(cost);
					
					  if(!ispartial && accualscost<cost){
						  shortProvision = true;
						 excessProvision = true;
	                    }
					  
					  System.out.println(shortProvision+" shortProvision "+ excessProvision+" excessProvision ");
	                    
						objDisbursementInvoiceBean.setShortProvision(shortProvision);
						objDisbursementInvoiceBean.setExcessProvision(excessProvision);
						objDisbursementInvoiceBean.setIsPartial(ispartial == true ? "Y" : "N");
               
					objDisbursementInvoiceBean.setPurchaseInvoiceDetail(alDetailList);
					   if(alDetailList.size()>0){	
						   if(round(cost,2) != round(totaldlAed,2) ) {
								System.out.println("COST - " + cost);
								System.out.println("TOTAL AED - " + totaldlAed);
								System.out.println("COST - " + round(cost,2));
								System.out.println("TOTAL AED - " + round(totaldlAed,2));
								rbean.setMessage(", PIA amount is differed, due to voyage is not matching");
								rbean.setSuccess(false);
							}
							else {
					DisbursementInvoiceResultBean disbursementInvoiceResultBean = allocateInvoice(objDisbursementInvoiceBean);

					rbean.setCode(disbursementInvoiceResultBean.getCode());
					rbean.setMessage("PIA generated Successfully " + disbursementInvoiceResultBean.getCode());
					rbean.setSuccess(true);	
					/*UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();
					
					if(dischargeLaden == 0.0 || dischargeEmpty == 0.0) {
					jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET pia_number ='" + disbursementInvoiceResultBean.getCode() + "',MODIFIED_BY='" + userId
							+ "',MODIFIED_DATE=now() WHERE curr_rotation IN ('" + rotationNo + "')");
					}
					else {
						jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET pia_number ='" + disbursementInvoiceResultBean.getCode() + "',MODIFIED_BY='" + userId
								+ "',MODIFIED_DATE=now() WHERE rotation_number IN ('" + rotationNo + "')");
					}*/
					
					   }
				}
				}else {
					rbean.setMessage("PIA not generated  ");
					rbean.setSuccess(false);
				}

			} else {
				rbean.setMessage("Data Saved Successfully");
				rbean.setSuccess(true);
			}
			if(rbean.isSuccess()) {
			 if(!checkData(rbean.getCode()).isEmpty() || status.contains("Reject")){
			for (int i=0;i<lInvoiceApprovalBean.size();i++) {
				InvoiceApprovalBean bean = lInvoiceApprovalBean.get(i);
				final InvoiceApprovalBean rrbean = lInvoiceApprovalBean.get(i);
				rrbean.setDischarge_laden_remarks(rbean.getCode());  // PIA number
				rotationNo = rrbean.getVoyageId();
				int existcount = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.SELECT_INVOICE_APPROVAL, new Object[] { rrbean.getTypedata(),rrbean.getLineCode(),rrbean.getVoyageId() ,rrbean.getDischarge_laden_remarks()  }, Integer.class);
				if(existcount==0){
				KeyHolder keyHolder = new GeneratedKeyHolder();
				int row = jdbcTemplate.update(new PreparedStatementCreator() {
					@Override
					public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
						PreparedStatement ps = connection.prepareStatement(TransRevenueReportQueryUtil.INSERT_INVOICE_APPROVAL, new String[] { "id" });
						ps.setString(1, rrbean.getTypedata());
						ps.setDouble(2, rrbean.getThccostusd());
						ps.setDouble(3, rrbean.getThccostaed());
						ps.setDouble(4, rrbean.getPort_invoice_cost());
						ps.setString(5, rrbean.getInvoice_no());
						ps.setString(6, rrbean.getStatus());
						ps.setString(7, rrbean.getRemarks());
						ps.setString(8, rrbean.getVoyageId());
						ps.setString(9, rrbean.getPot());
						ps.setString(10, rrbean.getLineCode());
						ps.setBoolean(11, rrbean.isAllocType());
						ps.setString(12, rrbean.getDischarge_laden_remarks());
						return ps;
					}
				}, keyHolder);
				long id = 0;
				if (row > 0)
					id = keyHolder.getKey().longValue();

				if (bean.getContainerList().size() > 0) {
					for (InvoiceApprovalBean bean1 : bean.getContainerList()) {
						
						if(bean1.isIs_invoiced()){
							jdbcTemplate.update(TransRevenueReportQueryUtil.INSERT_CONTAINERS, new Object[] { id, bean1.getContainer_no(), bean1.getRate(), bean1.isIs_invoiced(),
									bean1.getVoyageId() });
						}

					}
				}
				
				int cntCount = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.SELECT_INVOICE_CNT_COUNT, new Object[] { rrbean.getVoyageId() }, Integer.class);
				
				if(cntCount == bean.getContainerList().size()){
					
					jdbcTemplate.update(TransRevenueReportQueryUtil.UPDATE_STATUS, new Object[] { id,  rrbean.getVoyageId() });
				}
				
				}
		 	if(i==0){
				
				HashMap<String, HashMap<String, Object>> loadmap = new HashMap<>();
				loadmap = bean.getVoywisethc();
				for (Map.Entry<String, HashMap<String, Object>> entry : loadmap.entrySet()) {
					String key = entry.getKey();
					HashMap<String, Object> value = entry.getValue();	
					if(Double.parseDouble(String.valueOf(value.get("THCCOST")))!=0){					
					jdbcTemplate.update(TransRevenueReportQueryUtil.INSERT_VOYAGE_WISE_DATA, new Object[] { key, 
							Double.parseDouble(String.valueOf(value.get("ACCURALTHC"))),Double.parseDouble(String.valueOf(value.get("THCCOST"))),
							Double.parseDouble(String.valueOf(value.get("THCCOSTAED"))),Boolean.parseBoolean(String.valueOf(value.get("allocType"))),rrbean.getVoyageId(),
							rbean.getCode() ,rrbean.getLineCode() });
					
					}
				}				
				
				} 

			}
		}
			}
			//rbean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
			rbean.setMessage(e.getMessage());
		}
		return rbean;
	}

	public String getLocationForCompany(String sCompanyCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	public String getInvoiceNoEx(String fullYear, String Location) {
		String invoiceNo = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sLocnName = Location.substring(0, 2);
		if (!sLocnName.equalsIgnoreCase("DU")) {
			String sIndex = sLocnName + "MPIA" + fullYear.substring(2);
			String sIndexWithPer = sLocnName + "MPIA" + fullYear.substring(2) + "%";
			// int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_SI_NO, new Object[] { sIndex, sIndex, sIndexWithPer }, String.class);
		} else {
			String sIndex = "MPIA" + fullYear.substring(2);
			String sIndexWithPer = "MPIA" + fullYear.substring(2) + "%";
			// int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO, new Object[] { sIndex, sIndex, sIndexWithPer }, String.class);
		}

		return invoiceNo;
	}

	public DisbursementInvoiceResultBean allocateInvoice(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		DisbursementInvoiceResultBean disbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		/* try { */

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isShortProv = objDisbursementInvoiceBean.isShortProvision();
		boolean isExcessProv = objDisbursementInvoiceBean.isExcessProvision();
		String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		objDisbursementInvoiceBean.setLocalCurrencyExchangeRate(commonUtilityDao.getLocalCurrencyExRate(dateStr));
		objDisbursementInvoiceBean.setLocalAmount(objDisbursementInvoiceBean.getBcAmount() * objDisbursementInvoiceBean.getLocalCurrencyExchangeRate());

		System.out.println("getIsPartial" + objDisbursementInvoiceBean.getIsPartial());

		if (!isShortProv && !isExcessProv) {
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
			// String sInvoice =
			// getInvoiceNoEx(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)),
			// location);
			String sInvoice = getInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6), location);
			//
			System.out.println(sInvoice);
			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objDisbursementInvoiceBean.getCreatedBy()))) {
				objDisbursementInvoiceBean.setCreatedBy(userId);
			}
			Double TCamtfinal = round((objDisbursementInvoiceBean.getBcAmount() * objDisbursementInvoiceBean.getExchangeRate()),2);
			objDisbursementInvoiceBean.setTcAmount(TCamtfinal);
			objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
						
			int iTemp = jdbcTemplate.update(
					DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_PAR,
					new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
							objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
							objDisbursementInvoiceBean.getExchangeRate(), objDisbursementInvoiceBean.getCreatedBy(), objDisbursementInvoiceBean.getPartyInvoiceNo(),
							objDisbursementInvoiceBean.getPartyInvoiceDate(), round(objDisbursementInvoiceBean.getBcAmount(),2), round(objDisbursementInvoiceBean.getTcAmount(),2),
							objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
							AccountsConstants.TRADE_CREDITORS_SG, null, objDisbursementInvoiceBean.getIsPartial(), userId, sInvoice,"-", objDisbursementInvoiceBean.getLocalCurrencyExchangeRate(), objDisbursementInvoiceBean.getLocalAmount() });

			objDisbursementInvoiceBean.setAction("Approved - Voyage Provi Alloc");

			if (iTemp > 0) {
				UserLog userLog = userlogDao.userLogForInsert(objDisbursementInvoiceBean, sInvoice, objDisbursementInvoiceBean.getCreatedBy());
				auditLogDao.auditLogForInsert(objDisbursementInvoiceBean, userLog, null);
				savePurchaseInvoiceCreditHeaderProcedureCall(objDisbursementInvoiceBean);
				isSuccess = AllocateInvoiceDetailGL(objDisbursementInvoiceBean);
				disbursementInvoiceResultBean.setCode(sInvoice);
			}

			disbursementInvoiceResultBean.setSuccess(isSuccess);
		} else {

			// save invoice in draft mode
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
			// String sInvoice =
			// getDraftInvoiceNoEx(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)),
			// location);
			String sInvoice = getDraftInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6), location);

			objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
			int iTemp = jdbcTemplate.update(
					DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_DRAFT_PAR,
					new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
							objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
							objDisbursementInvoiceBean.getExchangeRate(), userId, objDisbursementInvoiceBean.getPartyInvoiceNo(), objDisbursementInvoiceBean.getPartyInvoiceDate(),
							objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(), objDisbursementInvoiceBean.getCompany(),
							objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, null, "D",
							objDisbursementInvoiceBean.getIsPartial(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate(), objDisbursementInvoiceBean.getLocalAmount() });

			if (iTemp > 0) {
				isSuccess = AllocateInvoiceDetailGLDRAFT(objDisbursementInvoiceBean);
				disbursementInvoiceResultBean.setCode(sInvoice);
			}

			disbursementInvoiceResultBean.setSuccess(isSuccess);
		}

		/*
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		return disbursementInvoiceResultBean;
	}

	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    long factor = (long) Math.pow(10, places);
	    value = value * factor;
	    long tmp = Math.round(value);
	    return (double) tmp / factor;
	}

	public String getDraftInvoiceNoEx(String fullYear, String Location) {
		String invoiceNo = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sLocnName = Location.substring(0, 2);
		if (!sLocnName.equalsIgnoreCase("DU")) {
			String sIndex = sLocnName + "PDA" + fullYear.substring(2);
			String sIndexWithPer = sLocnName + "PDA" + fullYear.substring(2) + "%";
			// int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_SI_NO_DRAFT, new Object[] { sIndex, sIndex, sIndexWithPer }, String.class);
		} else {
			String sIndex = "PDA" + fullYear.substring(2);
			String sIndexWithPer = "PDA" + fullYear.substring(2) + "%";
			// int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO_DRAFT, new Object[] { sIndex, sIndex, sIndexWithPer }, String.class);
		}

		return invoiceNo;
	}

	private boolean savePurchaseInvoiceCreditHeaderProcedureCall(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		boolean isSuccess = false;
		/* try { */
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
		objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
		objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
		objGeneralLedgerProcedureBean.setTransactionNo(objDisbursementInvoiceBean.getPuchaseInvoiceNo());

		objGeneralLedgerProcedureBean.setCurrencyCode(objDisbursementInvoiceBean.getCurrency());
		objGeneralLedgerProcedureBean.setExchangeRate(objDisbursementInvoiceBean.getExchangeRate());
		objGeneralLedgerProcedureBean.setBcAmount(objDisbursementInvoiceBean.getBcAmount());
		objGeneralLedgerProcedureBean.setTcAmount(objDisbursementInvoiceBean.getTcAmount());

		objGeneralLedgerProcedureBean.setLedgerDate(objDisbursementInvoiceBean.getPuchaseInvoiceDate());
		objGeneralLedgerProcedureBean.setCompanyCode(objDisbursementInvoiceBean.getCompany());
		objGeneralLedgerProcedureBean.setSubAccountCode(objDisbursementInvoiceBean.getSupplier());
		objGeneralLedgerProcedureBean.setNarration(objDisbursementInvoiceBean.getDescription());
		objGeneralLedgerProcedureBean.setPartyInvoiceDate(objDisbursementInvoiceBean.getPartyInvoiceDate());
		objGeneralLedgerProcedureBean.setPartyInvoiceNo(objDisbursementInvoiceBean.getPartyInvoiceNo());
		System.out.println("LEDGERdATE::::::::::::::::" + objGeneralLedgerProcedureBean.getLedgerDate());
		System.out.println("LEDGERdATE:::::STRINGTODATE:::::::::::" + CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1));
		int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());
		jdbcTemplate
				.queryForList(
						PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
						new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
								objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(),
								0, objGeneralLedgerProcedureBean.getTcAmount(), 0, round(objGeneralLedgerProcedureBean.getBcAmount(),2), "INSERT",
								CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
								objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(),
								objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
								CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getPartyInvoiceDate(), CommonUtil.DISPLAY_DATE_FORMAT1),
								objGeneralLedgerProcedureBean.getRefNo() });

		return isSuccess;
	}

	public boolean AllocateInvoiceDetailGL(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		/* try { */
		int iCounter = 1;
		// harsha1
		boolean check = false, tradeFlag = false;
		String journalNumber = "";
		String sRefNo = "";

		String DrAcctHead = "";
		String CrAcctHead = "";
		String DrSubHead = "";
		String CrSubHead = "";
		List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();

		int iJvDtlCount = 1;

		for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {

			String sPortCode = null;
			int iPortSeq = 0;
			if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}

			// save inv detail
			Double TCamtfinal = round((objDisbursementInvoiceDtlBean.getBcAmount() * objDisbursementInvoiceDtlBean.getExchangeRate()),2);
			objDisbursementInvoiceDtlBean.setTcAmount(TCamtfinal);
			jdbcTemplate.update(TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
					objDisbursementInvoiceDtlBean.getAccountHeadCode(), objDisbursementInvoiceDtlBean.getCurrency(), objDisbursementInvoiceDtlBean.getExchangeRate(),
					round(objDisbursementInvoiceDtlBean.getTcAmount(),2), round(objDisbursementInvoiceDtlBean.getBcAmount(),2), objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq,
					objDisbursementInvoiceDtlBean.getEstAmount(), iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(), objDisbursementInvoiceDtlBean.getStatus(),
					objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4), "DISBURSEMET ALLOCATION", objDisbursementInvoiceDtlBean.getRemarks(),
					objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid() });
			iCounter++;

			if (objDisbursementInvoiceDtlBean.getAccountHeadCode().matches(
					"20050005|50000002|20050001|20050003|20050004|20050019|50020001|10050001|50020002|10050002|50060004|50080001|50010002|20050001|20050004|50130008")) {
				if (objDisbursementInvoiceDtlBean.getEstAmount() == 0) {
					if ("50080001".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())
							|| "20050005".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())) { // port
																													// dues
						DrAcctHead = "50080001";
						DrSubHead = "5008";
						CrAcctHead = "20050005";
						CrSubHead = "2005";
					} else if ("50010002".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())
							|| "20050001".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())) { // agf
						DrAcctHead = "50010002";
						DrSubHead = "5001";
						CrAcctHead = "20050001";
						CrSubHead = "2005";
					} else if ("50130008".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())
							|| "20050004".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())) { // thc
						DrAcctHead = "50130008";
						DrSubHead = "5013";
						CrAcctHead = "20050004";
						CrSubHead = "2005";
					} else if ("20050019".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())
							|| "20050004".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())) { // insurance
						DrAcctHead = "20050019";
						DrSubHead = "2005";
						CrAcctHead = "20050004";
						CrSubHead = "2005";
					} else {
						DrAcctHead = "50080001";
						DrSubHead = "5008";
						CrAcctHead = "20050005";
						CrSubHead = "2005";
					}

					jdbcTemplate.update(
							TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
							new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), DrAcctHead, objDisbursementInvoiceDtlBean.getCurrency(),
									objDisbursementInvoiceDtlBean.getExchangeRate(), objDisbursementInvoiceDtlBean.getTcAmount(), objDisbursementInvoiceDtlBean.getBcAmount(),
									objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq, objDisbursementInvoiceDtlBean.getEstAmount(), iCounter,
									objDisbursementInvoiceDtlBean.getCompanyCode(), objDisbursementInvoiceDtlBean.getStatus(), DrSubHead, "SHORT PROVISION",
									objDisbursementInvoiceDtlBean.getRemarks(), objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid()  });
					iCounter++;

					jdbcTemplate.update(
							TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
							new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), CrAcctHead, objDisbursementInvoiceDtlBean.getCurrency(),
									objDisbursementInvoiceDtlBean.getExchangeRate(), -objDisbursementInvoiceDtlBean.getTcAmount(), -objDisbursementInvoiceDtlBean.getBcAmount(),
									objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq, objDisbursementInvoiceDtlBean.getEstAmount(), iCounter,
									objDisbursementInvoiceDtlBean.getCompanyCode(), objDisbursementInvoiceDtlBean.getStatus(), CrSubHead, "SHORT PROVISION",
									objDisbursementInvoiceDtlBean.getRemarks(), objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid() });
					iCounter++;
				}
			}

			objDisbursementInvoiceDtlBean.setAction("Approved - Voyage Provi Alloc");

			UserLog userLog = userlogDao.userLogForInsert(objDisbursementInvoiceDtlBean, objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
					objDisbursementInvoiceBean.getCreatedBy());
			auditLogDao.auditLogForInsert(objDisbursementInvoiceDtlBean, userLog, null);

			if (objDisbursementInvoiceDtlBean.getEstAmount() > 0) {
				String drAcct = "50130007", creditAcct = "";
				creditAcct = objDisbursementInvoiceDtlBean.getAccountHeadCode();

				if (creditAcct.equalsIgnoreCase("20050017")) {
					drAcct = "50130007";
				} else {
					List<Map<String, Object>> RowData = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq, creditAcct });
					for (Map<String, Object> row : RowData) {
						drAcct = (String) row.get("acct_head_code");
					}

					if (drAcct == null || drAcct.equalsIgnoreCase("")) {
						List<Map<String, Object>> RowData2 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT2, new Object[] { creditAcct });
						for (Map<String, Object> row : RowData2) {
							drAcct = (String) row.get("acct_head_code");
						}
					}
					if (drAcct == null || drAcct.equalsIgnoreCase("")) {
						drAcct = objDisbursementInvoiceDtlBean.getAccountHeadCode();
					}
				}

				if ("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && objDisbursementInvoiceDtlBean.getBalanceAmount() > 0) {
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount() - objDisbursementInvoiceDtlBean.getBcAmount();
					if (dAmount > objDisbursementInvoiceDtlBean.getBalanceAmount()) {
						dAmount = dAmount - objDisbursementInvoiceDtlBean.getBalanceAmount();
						if (dAmount > 0) {

						}
					}
					dAmount = objDisbursementInvoiceDtlBean.getEstAmount() - objDisbursementInvoiceDtlBean.getBcAmount();
					if (dAmount < objDisbursementInvoiceDtlBean.getBalanceAmount()) {

					}
					System.out.println("P: " + dAmount);

				}

				if ("A".equals(objDisbursementInvoiceDtlBean.getStatus())) {

					if ((int) objDisbursementInvoiceDtlBean.getEstAmount() < (int) objDisbursementInvoiceDtlBean.getBcAmount()) {
						double dAmount = objDisbursementInvoiceDtlBean.getBcAmount() - objDisbursementInvoiceDtlBean.getEstAmount();

						jdbcTemplate.update(
								TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), drAcct, "USD", 1.0, dAmount, dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), drAcct.substring(0, 4), "SHORT PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid() });
						iCounter++;

						jdbcTemplate.update(
								TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), creditAcct, "USD", 1.0, -dAmount, -dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), creditAcct.substring(0, 4), "SHORT PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid() });
						iCounter++;

					} else if ((int) objDisbursementInvoiceDtlBean.getEstAmount() > (int) objDisbursementInvoiceDtlBean.getBcAmount()) {
						double dAmount = objDisbursementInvoiceDtlBean.getEstAmount() - objDisbursementInvoiceDtlBean.getBcAmount();

						jdbcTemplate.update(
								TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), creditAcct, "USD", 1.0, dAmount, dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), creditAcct.substring(0, 4), "EXCESS PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid() });
						iCounter++;

						jdbcTemplate.update(
								TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), drAcct, "USD", 1.0, -dAmount, -dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), drAcct.substring(0, 4), "EXCESS PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid() });
						iCounter++;

					}
				}
			}
			
			if(objDisbursementInvoiceDtlBean.getCompanyCode().trim().equalsIgnoreCase("C0028") && !tradeFlag) {
				tradeFlag = true;
			}

		}
		
		// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
		
		if(!tradeFlag && objDisbursementInvoiceBean.getCompany().trim().equalsIgnoreCase("C0028")) {
			tradeFlag = true;
		}

		if(tradeFlag) {
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
		}
					
		// END

		/*
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		return true;
	}

	public boolean AllocateInvoiceDetailGLDRAFT(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		/* try { */

		int iCounter = 1;
		List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
		for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {

			String sPortCode = null;
			int iPortSeq = 0;
			if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}

			// save inv detail

			jdbcTemplate.update(TransRevenueReportQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL_DRAFT, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
					objDisbursementInvoiceDtlBean.getAccountHeadCode(), objDisbursementInvoiceDtlBean.getCurrency(), objDisbursementInvoiceDtlBean.getExchangeRate(),
					objDisbursementInvoiceDtlBean.getTcAmount(), objDisbursementInvoiceDtlBean.getBcAmount(), objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq,
					objDisbursementInvoiceDtlBean.getEstAmount(), iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(), objDisbursementInvoiceDtlBean.getStatus(),
					objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4), "DISBURSEMET ALLOCATION", objDisbursementInvoiceDtlBean.getRemarks(),
					objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getLoadingid() });
			iCounter++;
		}

		/*
		 * }catch(Exception e){ e.printStackTrace(); }
		 */
		return true;
	}

	

	private String checkDoubleValue(String value) {
		String data = "0";
		try {
			if (value != null && !value.trim().equals("null") && !value.isEmpty()) {
				data = value;
			}
		} catch (Exception e) {
			return "0";
		}
		return data;
	}

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	@Override
	public List<InvoiceApprovalBean> invoiceApprovalList(TransRevenueReportBean bean) {
		List<InvoiceApprovalBean> lInvoiceApprovalBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String exvessel = bean.getExvessel();
			String pot = bean.getPot();
			String rotation = bean.getRotation();

			String query = TransRevenueReportQueryUtil.GET_INVOICE_APPROVE_LIST;

			lInvoiceApprovalBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(InvoiceApprovalBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lInvoiceApprovalBean;

	}
	
	
	@Override
	public TransRevenueReportResultBean portInvoice(TransRevenueReportBean bean) {
		TransRevenueReportResultBean lInvoiceApprovalBean = new TransRevenueReportResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			int count =  jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.Port_Invoice, new Object[] {bean.getRotation()},Integer.class);
			
			if(count==0){
				
				lInvoiceApprovalBean.setSuccess(false);
				
			}else{
				
				lInvoiceApprovalBean.setSuccess(true);
			}


		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
			e.printStackTrace();
		}
		return lInvoiceApprovalBean;

	}
	
	@Override
	public List<InvoiceApprovalBean> piaSchedulerInvoiceApproval(TransRevenueReportBean bean) {
		List<InvoiceApprovalBean> lInvoiceApprovalBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String exvessel = bean.getExvessel();
			String pot = bean.getPot();
			String rotation = bean.getRotation();
			String linecode = bean.getLinecode();
			String checkrotation = "";

			String query = TransRevenueReportQueryUtil.GET_INVOICE_APPROVAL_NEW;
			String wherecondition = "";
			if (!"".equals(vessel) && vessel != null) {

			}

			if (!"".equals(voyage) && voyage != null) {
				checkrotation = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_ROTATION_VOYAGE, new Object[] { voyage }, String.class);
			}
			
			
			if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)) {
				wherecondition = wherecondition + " AND upper(line_code) = upper('MARSALINER')";

			}
			else if (!checkData(linecode).isEmpty() || !"".equalsIgnoreCase(linecode)) {
				wherecondition = wherecondition + " AND upper(line_code) = upper('" + linecode + "')";

			} else {
				linecode = "VERESK";
				wherecondition = wherecondition + " AND upper(line_code) = upper('VERESK')";

			}
			if (!"".equals(pot) && pot != null) {
				query = query + " AND (upper(POT) in ('" + pot + "')) ";

			} else {
				query = query + " AND (upper(POT) in ('AEJEA')) ";

			}

			if (!"".equals(rotation) && rotation != null) {

				checkrotation = rotation;
			}
			rotation = checkrotation;

			query = query + wherecondition + " group by  POT";
			System.out.println("GET_INVOICE_APPROVAL_NEW_GFS  : " + query);
			HashMap<String, Double> map = new HashMap<>();

			 
			DecimalFormat df = new DecimalFormat("#.###");
			List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query, new Object[] { rotation, checkData(linecode) });
			for (Map row : rows1) {
				List<Map<String, Object>> loadingwisedata=new ArrayList<>();
				HashMap<String, HashMap<String, Object>> loadmap = new HashMap<>();
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)) {
					
				loadingwisedata = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_INVOICE_APPROVAL_LOADING_WISE + wherecondition
						+ "group by  l.loading_id,a.loading_id", new Object[] {  rotation, "MARSALINER","MARSALINER",rotation });
				}
				else{
					loadingwisedata = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_INVOICE_APPROVAL_LOADING_WISE + wherecondition
							+ "group by  l.loading_id,a.loading_id", new Object[] {  rotation, checkData(linecode),checkData(linecode),rotation });
				}
				for (Map invoiceapprovalrow : loadingwisedata) {
					
					HashMap<String, Object> voymap = new HashMap<>();
					voymap.put("VOYAGE", "");
					voymap.put("THCCOSTAED", String.valueOf(invoiceapprovalrow.get("thccost")));
					voymap.put("ACCURALTHC", "0.0");
					voymap.put("allocType", false);
					voymap.put("LOADING", String.valueOf(invoiceapprovalrow.get("loading_id")));
					voymap.put("THCCOST", String.valueOf(df.format(Double.parseDouble(String.valueOf(invoiceapprovalrow.get("thccost"))) / 3.674)));
					loadmap.put(String.valueOf(invoiceapprovalrow.get("loading_id")), voymap);

				}
				InvoiceApprovalBean sbean = new InvoiceApprovalBean();

				
				sbean.setLoadwisethc(loadmap);
				sbean.setOldPIAList(lCommonUtilityBean);
				sbean.setLineCode(linecode);
				sbean.setVoyageId(rotation);
				//sbean.setVoyage_id(voyageId);

				sbean.setLoadingremarks(String.valueOf(row.get("loading_remarks")));
				if (checkData(linecode).isEmpty() || "".equalsIgnoreCase(linecode)){
					getAccuralsTHC(sbean, "MARSALINER");
				}
				else{
					getAccuralsTHC(sbean, linecode);
				}
				HashMap<String, HashMap<String, Object>> loadwisethc = sbean.getLoadwisethc();
				sbean.setLoadwisethc(loadwisethc);
 				sbean.setAccrualsthc(sbean.getAccrualsthc());
				StringBuilder sb = new StringBuilder();
				Iterator it = loadwisethc.entrySet().iterator();
				while (it.hasNext()) {
					Map.Entry pair = (Map.Entry) it.next();
					HashMap<String, Object> newmap = (HashMap<String, Object>) pair.getValue();
 					if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("BD")) {
 						String bookingLoading = String.valueOf(newmap.get("LOADING"));
 						List<Map<String, Object>> bookingDetails = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_DETAILS_FOR_REASON,
 								new Object[] {bookingLoading});
 						sb.append("<li>" + String.valueOf(pair.getKey()) + " - The below details related Loading is not created </li>");
 						for (Map bookingDetailsRow : bookingDetails) { 
 							sb.append(bookingDetailsRow.get("voyage_no")+" - VOYAGE, "+ bookingDetailsRow.get("mlo")+" - CUSTOMER, "+ bookingDetailsRow.get("pol")+" - POL, "+ bookingDetailsRow.get("pod")+" - POD, "+ bookingDetailsRow.get("fpod")+" - FPOD, "+ bookingDetailsRow.get("stack")+" - STACK ");
 						}
 						sb.append(" </li> ");
					} else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0&& String.valueOf(pair.getKey()).contains("SU")) {
						sb.append("<li>" + String.valueOf(pair.getKey()) + " - Accruals not posted. </li>");
						/*} else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("FC")) {*/
					}else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("FC")) {
							int ficywithstackusage = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_FICY_WITH_STACKUSAGE, new Object[] { pair.getKey() }, Integer.class);
							if(ficywithstackusage > 0){
						sb.append("<li>" + String.valueOf(pair.getKey()) + " - Unable to find the FI/CY entry/Stack invoice not generated. </li>");}
					} else if (Double.parseDouble(checkDoubleValue(String.valueOf(newmap.get("ACCURALTHC"))))==0 && String.valueOf(pair.getKey()).contains("LO")) {
						try {

							String loadigreason = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_REASON, new Object[] { String.valueOf(pair.getKey()) }, String.class);
							sb.append("<li>" + loadigreason + " </li>");

						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}
				
				sbean.setReason(sb.toString());
				lInvoiceApprovalBean.add(sbean);


			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
			e.printStackTrace();
		}
		return lInvoiceApprovalBean;

	}
	
	
	@Override
	public int getLoading(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		//int lCompanyList = new ArrayList<>();
		int count=0;
		try {
			 count = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.without_accurals_fifo, new Object[] { formCode },Integer.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return count;
	}

//	@Override
//	public String claimIdCheck(String quotation) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@Override
//	public void insertFiles(String quotation, String filename, String path) {
//		// TODO Auto-generated method stub
//		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
//			 	jdbcTemplate.update(TransRevenueReportQueryUtil.INSERT_FILES, new Object[] { quotation, filename,path });
//			 
//		}catch (Exception se) {
//			se.printStackTrace();
//			throw se;
//		}
//	}

}