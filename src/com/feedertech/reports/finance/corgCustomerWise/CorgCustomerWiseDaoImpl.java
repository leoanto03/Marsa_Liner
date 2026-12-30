package com.feedertech.reports.finance.corgCustomerWise;

import java.io.File;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.finance.creditnote.CreditNoteDAO;
import com.feedertech.finance.creditnote.CreditNoteDetailBean;
import com.feedertech.finance.creditnote.CreditNoteDetailRebillBean;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionQueryUtil;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Repository
public class CorgCustomerWiseDaoImpl implements CorgCustomerWiseDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CreditNoteDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	CreditNoteDAO objCreditNoteDAO;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	CorgCustomerWiseService objCorgCustomerWiseService;

	
	@Override
	public CorgCustomerWiseResultBean getMLOList() {
		CorgCustomerWiseResultBean resultBean = new CorgCustomerWiseResultBean();
		List<CorgCustomerWiseBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.MLO_LIST, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
			resultBean.setMloList(mloList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public CorgCustomerWiseResultBean getPayerForCustomer(String customerCode) {
		CorgCustomerWiseResultBean resultBean = new CorgCustomerWiseResultBean();
		List<CorgCustomerWiseBean> payerList = new ArrayList<>();
		try {
			payerList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.PAYER_LIST, new Object[] { customerCode }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
			resultBean.setPayerList(payerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List<CorgCustomerWiseBean> viewCorgReportAsOnDate(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		try {
			String sDynamicQuery = "";
			String companyCode = null;
			String sCustomerCode = "";
			Integer totalWeek = null;
			Integer year = null;
			if (objCorgCustomerWiseBean.getCustomerCode() != null && objCorgCustomerWiseBean.getCustomerCode() != "")
				sCustomerCode = objCorgCustomerWiseBean.getCustomerCode();
			else if (objCorgCustomerWiseBean.getMloCode() != null && objCorgCustomerWiseBean.getMloCode() != "") {
				sCustomerCode = objCorgCustomerWiseBean.getMloCode();
			} else {
				sCustomerCode = null;
			}

			if (objCorgCustomerWiseBean.getYear() == "")
				year = null;
			else
				year = Integer.parseInt(objCorgCustomerWiseBean.getYear());

			if (objCorgCustomerWiseBean.getTotalWeek() != "") {
				if (Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek()) == 0)
					totalWeek = null;
				else {
					totalWeek = Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek());
					year = null;
				}
			}

			if ("".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = null;
			else if ("C0001".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			else if ("C0003".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();

			// sDynamicQuery = CorgCustomerWiseQueryUtil.GET_CORG_PAYER;
			if (sCustomerCode != null && sCustomerCode != "") {
				if (sCustomerCode.startsWith("C"))
					sDynamicQuery = CorgCustomerWiseQueryUtil.GET_CORG_MLO;
				else
					sDynamicQuery = CorgCustomerWiseQueryUtil.GET_CORG_PAYER;
			} else
				sDynamicQuery = CorgCustomerWiseQueryUtil.GET_CORG_PAYER;
			String whereCond = "";
			/*
			 * if (objCorgCustomerWiseBean.getYear() != null &&
			 * objCorgCustomerWiseBean.getYear() != "") {
			 * if(whereCond.equals("")) whereCond = " where YR ='" +
			 * objCorgCustomerWiseBean.getYear() + "'"; sDynamicQuery =
			 * sDynamicQuery + "where YR ='" + objCorgCustomerWiseBean.getYear()
			 * + "'"; else whereCond = whereCond + " AND YR ='" +
			 * objCorgCustomerWiseBean.getYear() + "'"; } if
			 * (objCorgCustomerWiseBean.getFromWeek() != null &&
			 * objCorgCustomerWiseBean.getFromWeek() != ""){
			 * if(whereCond.equals("")) whereCond = " where WK >= '" +
			 * objCorgCustomerWiseBean.getFromWeek() + "'"; //sDynamicQuery =
			 * sDynamicQuery + " AND WK >= '" +
			 * objCorgCustomerWiseBean.getFromWeek() + "'"; else whereCond =
			 * whereCond + " AND WK >= '" +
			 * objCorgCustomerWiseBean.getFromWeek() + "'"; } if
			 * (objCorgCustomerWiseBean.getToWeek() != null &&
			 * objCorgCustomerWiseBean.getToWeek() != ""){
			 * if(whereCond.equals("")) whereCond = " where WK <= '" +
			 * objCorgCustomerWiseBean.getToWeek() + "'"; //sDynamicQuery =
			 * sDynamicQuery + " AND WK <= '" +
			 * objCorgCustomerWiseBean.getToWeek() + "'"; else whereCond =
			 * whereCond + " AND WK <= '" + objCorgCustomerWiseBean.getToWeek()
			 * + "'"; }
			 */

			System.out.println("Fulln Dynamic query");
			sDynamicQuery = sDynamicQuery + whereCond;
			System.out.println(sDynamicQuery);
			lCorgList = jdbcTemplate.query(sDynamicQuery, new Object[] { companyCode, sCustomerCode, year, totalWeek }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0414","","VIEW CHART");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCorgList;
	}

	// final result
	@Override
	public CorgCustomerWiseResultBean viewCorgReportAsOnDateWeekly(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		CorgCustomerWiseBean wiseBean = new CorgCustomerWiseBean();
		try {
			String sDynamicQuery = "";
			String companyCode = null;
			String sCustomerCode = "";
			Integer totalWeek = null;
			Integer year = null;
			if ("".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = null;
			else if ("C0001".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			else if ("C0003".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			// full
			if (objCorgCustomerWiseBean.getCustomerCode() != null && objCorgCustomerWiseBean.getCustomerCode() != "")
				sCustomerCode = objCorgCustomerWiseBean.getCustomerCode();
			else if (objCorgCustomerWiseBean.getMloCode() != null && objCorgCustomerWiseBean.getMloCode() != "") {
				sCustomerCode = objCorgCustomerWiseBean.getMloCode();
			} else {
				sCustomerCode = null;
			}
			if (objCorgCustomerWiseBean.getYear() == "")
				year = null;
			else
				year = Integer.parseInt(objCorgCustomerWiseBean.getYear());

			if (objCorgCustomerWiseBean.getTotalWeek() != "") {
				if (Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek()) == 0)
					totalWeek = null;
				else {
					totalWeek = Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek());
					year = null;
				}
			}
			if (sCustomerCode != null && sCustomerCode != "") {
				if (sCustomerCode.startsWith("C")) {
					sDynamicQuery = CorgCustomerWiseQueryUtil.GET_CORG_MLO;

				} else {
					sDynamicQuery = CorgCustomerWiseQueryUtil.GET_CORG_PAYER;
				}
			} else {
				sDynamicQuery = CorgCustomerWiseQueryUtil.GET_CORG_PAYER;
			}

			System.out.println("Customer Custo,er Code++++++++++++++++++" + sCustomerCode);
			String whereCond = "";
			/*
			 * if (objCorgCustomerWiseBean.getYear() != null &&
			 * objCorgCustomerWiseBean.getYear() != "") {
			 * if(whereCond.equals("")) whereCond = " where YR ='" +
			 * objCorgCustomerWiseBean.getYear() + "'"; sDynamicQuery =
			 * sDynamicQuery + "where YR ='" + objCorgCustomerWiseBean.getYear()
			 * + "'"; else whereCond = whereCond + " AND YR ='" +
			 * objCorgCustomerWiseBean.getYear() + "'"; } if
			 * (objCorgCustomerWiseBean.getFromWeek() != null &&
			 * objCorgCustomerWiseBean.getFromWeek() != ""){
			 * if(whereCond.equals("")) whereCond = " where WK >= '" +
			 * objCorgCustomerWiseBean.getFromWeek() + "'"; //sDynamicQuery =
			 * sDynamicQuery + " AND WK >= '" +
			 * objCorgCustomerWiseBean.getFromWeek() + "'"; else whereCond =
			 * whereCond + " AND WK >= '" +
			 * objCorgCustomerWiseBean.getFromWeek() + "'"; } if
			 * (objCorgCustomerWiseBean.getToWeek() != null &&
			 * objCorgCustomerWiseBean.getToWeek() != ""){
			 * if(whereCond.equals("")) whereCond = " where WK <= '" +
			 * objCorgCustomerWiseBean.getToWeek() + "'"; //sDynamicQuery =
			 * sDynamicQuery + " AND WK <= '" +
			 * objCorgCustomerWiseBean.getToWeek() + "'"; else whereCond =
			 * whereCond + " AND WK <= '" + objCorgCustomerWiseBean.getToWeek()
			 * + "'"; }
			 */

			System.out.println("Fulln Dynamic query");
			sDynamicQuery = sDynamicQuery + whereCond;
			System.out.println(sDynamicQuery);
			lCorgList = jdbcTemplate.query(sDynamicQuery, new Object[] { companyCode, sCustomerCode, year, totalWeek }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

			ArrayList<String> lWeekList = new ArrayList<>();
			ArrayList lbelow30List = new ArrayList();
			ArrayList l3045List = new ArrayList();
			ArrayList l4560List = new ArrayList();
			ArrayList l60List = new ArrayList();

			for (CorgCustomerWiseBean objTem : lCorgList) {
				lWeekList.add(objTem.getWeek());
				lbelow30List.add(objTem.getCO30());
				l3045List.add(objTem.getCO30to45());
				l4560List.add(objTem.getCO45to60());
				l60List.add(objTem.getCO60Plus());
			}

			wiseBean.setlWeekList(lWeekList);
			wiseBean.setlBelow30List(lbelow30List);
			wiseBean.setL3045List(l3045List);
			wiseBean.setL4560List(l4560List);
			wiseBean.setlAbove60List(l60List);
			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
			objCorgCustomerWiseResultBean.setWiseBean(wiseBean);
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0414","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCorgCustomerWiseResultBean;
	}

	@Override
	public List<CorgCustomerWiseBean> consolidatedView(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		String companyCode = null;
		try {
			Integer totalWeek = null;
			Integer year = null;
			if (objCorgCustomerWiseBean.getYear() == "")
				year = null;
			else
				year = Integer.parseInt(objCorgCustomerWiseBean.getYear());

			if (objCorgCustomerWiseBean.getTotalWeek() != "") {
				if (Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek()) == 0)
					totalWeek = null;
				else {
					totalWeek = Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek());
					year = null;
				}
			}

			if ("".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = null;
			else if ("C0001".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			else if ("C0003".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			lCorgList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.CONSOLIDATED_VIEW, new Object[] { companyCode, year, totalWeek }, new BeanPropertyRowMapper<>(
					CorgCustomerWiseBean.class));

			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0414","","CONSOLIDATED");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCorgList;
	}

	@Override
	public CorgCustomerWiseResultBean viewCorgReportAsOnDateWeeklySupplier(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		CorgCustomerWiseBean wiseBean = new CorgCustomerWiseBean();
		try {
			String sDynamicQuery = "";
			String companyCode = null;
			String supplierCode = null;
			Integer totalWeek = null;
			Integer year = null;
			if ("".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = null;
			else if ("C0001".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			else if ("C0003".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			// full
			if (objCorgCustomerWiseBean.getSupplierCode() != null && objCorgCustomerWiseBean.getSupplierCode() != "")
				supplierCode = objCorgCustomerWiseBean.getSupplierCode();

			if (objCorgCustomerWiseBean.getYear() == "")
				year = null;
			else
				year = Integer.parseInt(objCorgCustomerWiseBean.getYear());

			if (objCorgCustomerWiseBean.getTotalWeek() != "") {
				if (Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek()) == 0)
					totalWeek = null;
				else {
					totalWeek = Integer.parseInt(objCorgCustomerWiseBean.getTotalWeek());
					year = null;
				}
			}

			String qry = CorgCustomerWiseQueryUtil.VIEW_SUPPLIER_CARD;
			if ((objCorgCustomerWiseBean.getFromWeek() != null && objCorgCustomerWiseBean.getFromWeek() != "")
					&& (objCorgCustomerWiseBean.getToWeek() != null && objCorgCustomerWiseBean.getToWeek() != ""))
				qry += "where wk between " + objCorgCustomerWiseBean.getFromWeek() + " and " + objCorgCustomerWiseBean.getToWeek()
						+ " order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";
			else {
				if (objCorgCustomerWiseBean.getFromWeek() != null && objCorgCustomerWiseBean.getFromWeek() != "")
					qry += "where wk >= " + objCorgCustomerWiseBean.getFromWeek() + " order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";
				if (objCorgCustomerWiseBean.getToWeek() != null && objCorgCustomerWiseBean.getToWeek() != "")
					qry += "where wk <= " + objCorgCustomerWiseBean.getToWeek() + " order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";
				else
					qry += " order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";
			}
			lCorgList = jdbcTemplate.query(qry, new Object[] { companyCode, supplierCode, year, totalWeek }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

			ArrayList<String> lWeekList = new ArrayList<>();
			ArrayList lbelow30List = new ArrayList();
			ArrayList l3045List = new ArrayList();
			ArrayList l4560List = new ArrayList();
			ArrayList l60List = new ArrayList();

			for (CorgCustomerWiseBean objTem : lCorgList) {
				lWeekList.add(objTem.getWeek());
				lbelow30List.add(objTem.getCO30());
				l3045List.add(objTem.getCO30to45());
				l4560List.add(objTem.getCO45to60());
				l60List.add(objTem.getCO60Plus());
			}

			wiseBean.setlWeekList(lWeekList);
			wiseBean.setlBelow30List(lbelow30List);
			wiseBean.setL3045List(l3045List);
			wiseBean.setL4560List(l4560List);
			wiseBean.setlAbove60List(l60List);
			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
			objCorgCustomerWiseResultBean.setWiseBean(wiseBean);
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3529","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean viewSummary(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			String cond = "";
			String companyCode = null;
			if ("".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = null;
			else if ("C0001".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			else if ("C0003".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();

			if (objCorgCustomerWiseBean.getFromWeek() != null && objCorgCustomerWiseBean.getFromWeek() != "") {
				cond = "," + Integer.parseInt(objCorgCustomerWiseBean.getFromWeek());
			}
			if (objCorgCustomerWiseBean.getToWeek() != null && objCorgCustomerWiseBean.getToWeek() != "") {
				if (objCorgCustomerWiseBean.getFromWeek().equals(""))
					cond += ", 0," + objCorgCustomerWiseBean.getToWeek();
				else
					cond += "," + objCorgCustomerWiseBean.getToWeek();

			}

			String qry = CorgCustomerWiseQueryUtil.VIEW_REBILL_SUM + cond + ") ";
			lCorgList = jdbcTemplate.query(qry, new Object[] { companyCode, Integer.parseInt(objCorgCustomerWiseBean.getYear()) }, new BeanPropertyRowMapper<>(
					CorgCustomerWiseBean.class));

			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);

		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3530","","VIEW SUMMARY");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean corgView(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			String sCustomerCode = "";

			if (objCorgCustomerWiseBean.getIsConsolidated().equals("C"))
				sCustomerCode = "";
			else {
				if (objCorgCustomerWiseBean.getCustomerCode() != null && objCorgCustomerWiseBean.getCustomerCode() != "")
					sCustomerCode = objCorgCustomerWiseBean.getCustomerCode();
				else if (objCorgCustomerWiseBean.getMloCode() != null && objCorgCustomerWiseBean.getMloCode() != "") {
					sCustomerCode = objCorgCustomerWiseBean.getMloCode();
				} else {
					sCustomerCode = null;
				}

				if (sCustomerCode != null && sCustomerCode != "") {
					if (sCustomerCode.startsWith("C"))
						sCustomerCode = "C";
					else
						sCustomerCode = "P";
				} else {
					sCustomerCode = "P";
				}
			}
			String qry = CorgCustomerWiseQueryUtil.VIEW_CUSCARD;
			lCorgList = jdbcTemplate.query(
					qry,
					new Object[] { sCustomerCode, Integer.parseInt(objCorgCustomerWiseBean.getYear()), Integer.parseInt(objCorgCustomerWiseBean.getWeek()),
							objCorgCustomerWiseBean.getFrom(), objCorgCustomerWiseBean.getTo() }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean viewRebillSum(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			String cond = "";
			String companyCode = null;
			if ("".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = null;
			else if ("C0001".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();
			else if ("C0003".equals(objCorgCustomerWiseBean.getCompanyCode()))
				companyCode = objCorgCustomerWiseBean.getCompanyCode();

			if (objCorgCustomerWiseBean.getFromWeek() != null && objCorgCustomerWiseBean.getFromWeek() != "") {
				cond = "," + Integer.parseInt(objCorgCustomerWiseBean.getFromWeek());
			}
			if (objCorgCustomerWiseBean.getToWeek() != null && objCorgCustomerWiseBean.getToWeek() != "") {
				if (objCorgCustomerWiseBean.getFromWeek().equals(""))
					cond += ", 0," + objCorgCustomerWiseBean.getToWeek();
				else
					cond += "," + objCorgCustomerWiseBean.getToWeek();

			}

			String qry = CorgCustomerWiseQueryUtil.VIEW_REBILL + cond + " ) order by 1";
			lCorgList = jdbcTemplate.query(qry, new Object[] { companyCode, Integer.parseInt(objCorgCustomerWiseBean.getYear()) }, new BeanPropertyRowMapper<>(
					CorgCustomerWiseBean.class));

			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);

		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3530","","VIEW DETAILS");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean viewInvoice(String invoiceNo) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			lCorgList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.INVOICE_VIEW, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
			System.out.println(CorgCustomerWiseQueryUtil.INVOICE_VIEW);
			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean listInvoice(String invoiceNo) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			lCorgList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.INVOICE_LIST, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean save(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		CorgCustomerWiseResultBean bean = new CorgCustomerWiseResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Integer year = Calendar.getInstance().get(Calendar.YEAR);
			String cnNum = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.CN_NUM, new Object[] { year.toString().substring(2) }, String.class);
			int save = 0;
			
				jdbcTemplate.update(
						CorgCustomerWiseQueryUtil.SAVE_CN,
						new Object[] { cnNum, objCorgCustomerWiseBean.getCnType(), objCorgCustomerWiseBean.getCatCN(), objCorgCustomerWiseBean.getExpCN(),
								objCorgCustomerWiseBean.getPriCom(), objCorgCustomerWiseBean.getReqFee(), objCorgCustomerWiseBean.getDepartment(), objCorgCustomerWiseBean.getPerson(),
								objCorgCustomerWiseBean.getApproval(), userDetails.getUserId(), objCorgCustomerWiseBean.getRevQuo(), objCorgCustomerWiseBean.getDateRaised(),
								objCorgCustomerWiseBean.getInvoiceNo(), objCorgCustomerWiseBean.getInvoiceDate(), objCorgCustomerWiseBean.getCurrencyCode(),
								objCorgCustomerWiseBean.getExchangeRate(), objCorgCustomerWiseBean.getPayer(), objCorgCustomerWiseBean.getCompanyCode(),
								objCorgCustomerWiseBean.getCnamount(), objCorgCustomerWiseBean.getRebill(), objCorgCustomerWiseBean.getPenaltypayer(),
								objCorgCustomerWiseBean.getPenalty(), objCorgCustomerWiseBean.getRebInvNo() });	

			int slno = 0;
			if (objCorgCustomerWiseBean.getInvoiceNo().startsWith("MIN")) {

				boolean checked = false;

				for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getCredittables()) {

					if (objCorgCustomerWiseBean.getCnType() == null ) {
						slno++;
						jdbcTemplate.update(
								CorgCustomerWiseQueryUtil.saveCreditNoteDetailData,
								new Object[] { cnNum, objCreditNoteDetailBean.getCrdtlAccountHead(), objCorgCustomerWiseBean.getCurrencyCode(),
										objCorgCustomerWiseBean.getExchangeRate(), objCreditNoteDetailBean.getTcamount(), objCreditNoteDetailBean.getNarration(),
										objCreditNoteDetailBean.getBcamount(), objCreditNoteDetailBean.getSeNo(), objCreditNoteDetailBean.getSubAcctCode(),
										objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(),
										objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
										objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(),
										objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
										objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(), objCorgCustomerWiseBean.getVessel(),
										objCorgCustomerWiseBean.getService() });

						checked = true;
					}

				}

				if (checked == false) {
					for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getDifftables()) {

						if (!objCreditNoteDetailBean.getNarration().equals("Total")) {

							if (objCorgCustomerWiseBean.getCnType().equalsIgnoreCase("P")) {
								slno++;
								jdbcTemplate.update(CorgCustomerWiseQueryUtil.saveCreditNoteDetailData, new Object[] { cnNum, objCreditNoteDetailBean.getSurchargeId(),
										objCorgCustomerWiseBean.getCurrencyCode(), objCorgCustomerWiseBean.getExchangeRate(), objCreditNoteDetailBean.getDifftc(),
										objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getDiff(), slno, objCreditNoteDetailBean.getSubAcctCode(),
										objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(),
										objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
										objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(),
										objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
										objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(), objCorgCustomerWiseBean.getVessel(),
										objCorgCustomerWiseBean.getService() });

							} else if (objCorgCustomerWiseBean.getCnType().equalsIgnoreCase("F")) {
								slno++;
								jdbcTemplate.update(CorgCustomerWiseQueryUtil.saveCreditNoteDetailData, new Object[] { cnNum, objCreditNoteDetailBean.getSurchargeId(),
										objCorgCustomerWiseBean.getCurrencyCode(), objCorgCustomerWiseBean.getExchangeRate(), objCreditNoteDetailBean.getNewTcamount(),
										objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getNewBcamount(), slno, objCreditNoteDetailBean.getSubAcctCode(),
										objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(),
										objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
										objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(),
										objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
										objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(), objCorgCustomerWiseBean.getVessel(),
										objCorgCustomerWiseBean.getService() });

							}

						}

					}
				} else {

				}

			}

			else if (objCorgCustomerWiseBean.getInvoiceNo().startsWith("MGI")) {

				for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getCredittables()) {
					slno++;
					jdbcTemplate.update(
							CorgCustomerWiseQueryUtil.saveCreditNoteDetailData,
							new Object[] { cnNum, objCreditNoteDetailBean.getCrdtlAccountHead(), objCorgCustomerWiseBean.getCurrencyCode(),
									objCorgCustomerWiseBean.getExchangeRate(), objCreditNoteDetailBean.getTcamount(), objCreditNoteDetailBean.getNarration(),
									objCreditNoteDetailBean.getBcamount(), objCreditNoteDetailBean.getSeNo(), objCreditNoteDetailBean.getSubAcctCode(),
									objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(),
									objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
									objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(),
									objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
									objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(), objCorgCustomerWiseBean.getVessel(),
									objCorgCustomerWiseBean.getService() });
				}

			}

			// UserLog userLog =
			// userlogDao.userLogForInsert(objCreditNoteDetailBean, cnNum,
			// userDetails.getUserId());
			// auditLogDao.auditLogForInsert(objCreditNoteDetailBean,
			// userLog, null);

			save = jdbcTemplate.update(CorgCustomerWiseQueryUtil.UPDATE_TC_AMOUNT, new Object[] { cnNum, cnNum, cnNum });

			rateRequestMail(cnNum, objCorgCustomerWiseBean.getDateRaised());
			if (checkData(objCorgCustomerWiseBean.getCnType()).equals("F") && checkData(objCorgCustomerWiseBean.getRebill()).equals("Yes")) {
				StringBuffer sb = new StringBuffer();
				sb.append("<html><body>");

				sb.append("<table>");
				sb.append(objCorgCustomerWiseBean.getInvoiceNo() + " requires rebilling as per " + cnNum);// " for the amount "+1000+"
				sb.append("<br>");

				if (!checkData(objCorgCustomerWiseBean.getRevQuo()).isEmpty()) {
					sb.append(" Please rebill " + objCorgCustomerWiseBean.getInvoiceNo() + " using " + objCorgCustomerWiseBean.getRevQuo());
					sb.append(" <Category of CN : " + objCorgCustomerWiseBean.getCatCN1() + ">");
				} else {
					sb.append(" Please check with SIN Pricing for Rebilling details");
				}
				sb.append("</table>");

				sb.append("</body></html>");
				rateRequestMail(cnNum, objCorgCustomerWiseBean.getDateRaised(), objCorgCustomerWiseBean.getInvoiceNo(), sb.toString());
			}
			bean.setSuccess(true);
			bean.setCode(cnNum);

			UserLog userLog = userlogDao.userLogForInsert(objCorgCustomerWiseBean, cnNum, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objCorgCustomerWiseBean, userLog, null);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	public void rateRequestMail(String Cnrequest, String dateRaised) {

		Email email = new Email();
		boolean result = false;
		int index = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");

			sb.append("<table>");
			sb.append(Cnrequest + " Created By " + userDetails.getUsername() + " on " + dateRaised + " waiting for your approval");// " for the amount "+1000+"

			sb.append("</table>");

			sb.append("</body></html>");

			String emails = "appsupport@marsaocean.com,appsupport@marsaocean.com.sg";
			
			
			if (userDetails.getUserId().equals("M001")) {
				emails = "support@paragondynamics.in";

			}

			String[] toEmailId = emails.split(",");
			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject("CNRequest : " + Cnrequest + " Created by :" + userDetails.getUsername());
			MailUtility.sendMail(email, "");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void rateRequestMail(String Cnrequest, String dateRaised, String rebInvoiceNo, String bodytext) {

		Email email = new Email();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String companycode = userDetails.getCompanyCode();

			String emails = "appsupport@marsaocean.com";
		
			if (companycode.equals("C0001")) {
				emails = "appsupport@marsaocean.com";
				
	
			}
			if (userDetails.getUserId().equals("M001")) {
				emails = "support@paragondynamics.in";
				
			}

			String[] toEmailId = emails.split(",");
			email.setBodyHtml(bodytext);
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject("CNRequest : " + Cnrequest + " Created by :" + userDetails.getUsername() + " Rebilling the Invoice " + rebInvoiceNo);
			MailUtility.sendMail(email, "");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void ratePenalityMail(String Cnrequest, String payer, double penalty) {

		Email email = new Email();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String emails = "appsupport@marsaocean.com";
			
			String companyCode = userDetails.getCompanyCode();
			if (companyCode.equals("C0001")) {
				emails = "appsupport@marsaocean.com";
				
			}
			if (userDetails.getUserId().equals("M001")) {
				emails = "support@paragondynamics.in";
				
			}

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");

			sb.append("<table>");
			sb.append("Please bill Penalty Amount " + penalty + "  to " + "" + payer + " for " + "" + Cnrequest + ".");// " for the amount "+1000+"
			sb.append("<br>");

			sb.append("</table>");

			sb.append("</body></html>");

			String[] toEmailId = emails.split(",");
			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject(" PENALTY TO " + payer + " FOR " + Cnrequest);
			MailUtility.sendMail(email, "");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public boolean update(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int save = jdbcTemplate.update(CorgCustomerWiseQueryUtil.UPDATE_CN, new Object[] { objCorgCustomerWiseBean.getCnType(), objCorgCustomerWiseBean.getCatCN(),
					objCorgCustomerWiseBean.getExpCN(), objCorgCustomerWiseBean.getPriCom(), objCorgCustomerWiseBean.getReqFee(), objCorgCustomerWiseBean.getDepartment(),
					objCorgCustomerWiseBean.getPerson(), objCorgCustomerWiseBean.getApproval(), objCorgCustomerWiseBean.getRevQuo(), objCorgCustomerWiseBean.getDateRaised(),
					userDetails.getUserId(), objCorgCustomerWiseBean.getInvoiceDate(), objCorgCustomerWiseBean.getCurrencyCode(), objCorgCustomerWiseBean.getExchangeRate(),
					objCorgCustomerWiseBean.getPayer(), objCorgCustomerWiseBean.getCnamount(), objCorgCustomerWiseBean.getRebill(), objCorgCustomerWiseBean.getPenaltypayer(),
					objCorgCustomerWiseBean.getPenalty(), objCorgCustomerWiseBean.getCompanyCode(), objCorgCustomerWiseBean.getCnReqNo() });
			jdbcTemplate.update(CorgCustomerWiseQueryUtil.DELETE_CN_DTL, new Object[] { objCorgCustomerWiseBean.getCnReqNo() });
			for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getCredittables()) {

				jdbcTemplate.update(
						CorgCustomerWiseQueryUtil.saveCreditNoteDetailData,
						new Object[] { objCorgCustomerWiseBean.getCnReqNo(), objCreditNoteDetailBean.getCrdtlAccountHead(), objCorgCustomerWiseBean.getCurrencyCode(),
								objCorgCustomerWiseBean.getExchangeRate(), objCreditNoteDetailBean.getTcamount(), objCreditNoteDetailBean.getNarration(),
								objCreditNoteDetailBean.getBcamount(), objCreditNoteDetailBean.getSlNo(), objCreditNoteDetailBean.getSubAcctCode(),
								objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(),
								objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
								objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(),
								objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
								objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(), objCorgCustomerWiseBean.getVessel(),
								objCorgCustomerWiseBean.getService() });
				// UserLog userLog =
				// userlogDao.userLogForInsert(objCreditNoteDetailBean, cnNum,
				// userDetails.getUserId());
				// auditLogDao.auditLogForInsert(objCreditNoteDetailBean,
				// userLog, null);

			}
			save = jdbcTemplate.update(CorgCustomerWiseQueryUtil.UPDATE_TC_AMOUNT, new Object[] { objCorgCustomerWiseBean.getCnReqNo(), objCorgCustomerWiseBean.getCnReqNo(),
					objCorgCustomerWiseBean.getCnReqNo() });
			rateRequestMail(objCorgCustomerWiseBean.getCnReqNo(), objCorgCustomerWiseBean.getDateRaised());

			isSuccess = true;
			UserLog userLog = userlogDao.userLogForInsert(objCorgCustomerWiseBean, objCorgCustomerWiseBean.getCnReqNo() + "-UPDATE", userDetails.getUserId());
			auditLogDao.auditLogForInsert(objCorgCustomerWiseBean, userLog, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public CorgCustomerWiseResultBean listCNInvoice() {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int id = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.CHECK_RIGHTS, new Object[] { userDetails.getUserId() }, Integer.class);
			String whercond = "";
			if (id == 0) {
				whercond = whercond + " where  t.created_by ='" + userDetails.getUserId() + "'";
			} else {

				whercond = whercond + " where  t.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3531' and ur.user_id = '"
						+ userDetails.getUserId() + "' ) ";
			}

			whercond = whercond + " order by t.cn_req_no desc";
			lCorgList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.LIST_CN + whercond, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean editCNInvoice(String cnReq) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			lCorgList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.EDIT_CN, new Object[] { cnReq }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
			lCorgList.get(0).setFiles(fetchFileName(cnReq));

			List<CreditNoteDetailBean> dtlList = new ArrayList<>();
			dtlList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.GET_CN_DTL_EDIT, new Object[] { cnReq }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

			if (dtlList == null || dtlList.size() == 0) {
				System.out.println(lCorgList.get(0).getInvoiceNo());
				dtlList = objCreditNoteDAO.getCreditDtlFromInv(lCorgList.get(0).getInvoiceNo());
			}
			lCorgList.get(0).setCredittables(dtlList);
			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}
	



	@Override
	public CorgCustomerWiseResultBean viewCNInvoice(String cnReq) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			lCorgList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.VIEW_CN, new Object[] { cnReq }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
			lCorgList.get(0).setFiles(fetchFileName(cnReq));

			List<CreditNoteDetailBean> dtlList = new ArrayList<>();
			dtlList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.GET_CN_DTL_EDIT, new Object[] { cnReq }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

			if (dtlList == null || dtlList.size() == 0) {
				System.out.println(lCorgList.get(0).getInvoiceNo());
				dtlList = objCreditNoteDAO.getCreditDtlFromInv(lCorgList.get(0).getInvoiceNo());
			}
			lCorgList.get(0).setCredittables(dtlList);
			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}
	
	private List<QuotationFileBean> fetchFileName(String cnReq) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.quotationFilesPath + "/" + cnReq;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setCnno(cnReq);
						quotCharges.add(bean);

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public boolean approve(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		boolean isSuccess = false;
		int slNo = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int rebillcomplete = 1;
			try {

				rebillcomplete = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.GET_CHECK_REBILL_COMP, new Object[] { objCorgCustomerWiseBean.getInvoiceNo() },
						Integer.class);

			} catch (Exception e) {
			}

			int rebilled = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.GET_REBILL_INVOICE, new Object[] { objCorgCustomerWiseBean.getInvoiceNo() }, Integer.class);
			if (checkData(objCorgCustomerWiseBean.getCnType()).equals("F") && checkData(objCorgCustomerWiseBean.getRebill()).equals("Yes")
					&& (rebilled == 0 || rebillcomplete == 0)) {
				objCorgCustomerWiseBean.setApproval("Pending for Rebill");
				update(objCorgCustomerWiseBean);
				StringBuffer sb = new StringBuffer();
				sb.append("<html><body>");

				sb.append("<table>");
				sb.append(objCorgCustomerWiseBean.getInvoiceNo() + " requires rebilling as per " + objCorgCustomerWiseBean.getCnReqNo());// " for the amount "+1000+"
				sb.append("<br>");

				if (!checkData(objCorgCustomerWiseBean.getRevQuo()).isEmpty()) {
					sb.append(" Please rebill " + objCorgCustomerWiseBean.getInvoiceNo() + " using " + objCorgCustomerWiseBean.getRevQuo());
					sb.append(" <Category of CN : " + objCorgCustomerWiseBean.getCatCN1() + ">");

				} else {
					sb.append(" Please check with SIN Pricing for Rebilling details");
				}
				sb.append("</table>");

				sb.append("</body></html>");

				rateRequestMail(objCorgCustomerWiseBean.getCnReqNo(), objCorgCustomerWiseBean.getDateRaised(), objCorgCustomerWiseBean.getInvoiceNo(), sb.toString());
			} else {

				int save = jdbcTemplate.update(CorgCustomerWiseQueryUtil.APPROVE_CN, new Object[] { objCorgCustomerWiseBean.getCnType(), objCorgCustomerWiseBean.getCatCN(),
						objCorgCustomerWiseBean.getExpCN(), objCorgCustomerWiseBean.getPriCom(), objCorgCustomerWiseBean.getReqFee(), objCorgCustomerWiseBean.getDepartment(),
						objCorgCustomerWiseBean.getPerson(), objCorgCustomerWiseBean.getApproval(), objCorgCustomerWiseBean.getRevQuo(), objCorgCustomerWiseBean.getDateRaised(),
						userDetails.getUserId(), objCorgCustomerWiseBean.getInvoiceDate(), objCorgCustomerWiseBean.getCurrencyCode(), objCorgCustomerWiseBean.getExchangeRate(),
						objCorgCustomerWiseBean.getPayer(), objCorgCustomerWiseBean.getCnamount(), objCorgCustomerWiseBean.getRebill(), objCorgCustomerWiseBean.getPenaltypayer(),
						objCorgCustomerWiseBean.getPenalty(), objCorgCustomerWiseBean.getCompanyCode(),objCorgCustomerWiseBean.getRebInvNo(), objCorgCustomerWiseBean.getCnReqNo() });
				jdbcTemplate.update(CorgCustomerWiseQueryUtil.DELETE_CN_DTL, new Object[] { objCorgCustomerWiseBean.getCnReqNo() });
				/*
				 * for (CreditNoteDetailBean objCreditNoteDetailBean :
				 * objCorgCustomerWiseBean.getCredittables()) { slNo++;
				 * jdbcTemplate
				 * .update(CorgCustomerWiseQueryUtil.saveCreditNoteDetailData,
				 * new Object[] { objCorgCustomerWiseBean.getCnReqNo(),
				 * objCreditNoteDetailBean.getCrdtlAccountHead(),
				 * objCorgCustomerWiseBean.getCurrencyCode(),
				 * objCorgCustomerWiseBean.getExchangeRate(),
				 * objCreditNoteDetailBean.getTcamount(),
				 * objCreditNoteDetailBean.getNarration(),
				 * objCreditNoteDetailBean.getBcamount(), slNo,
				 * objCreditNoteDetailBean.getSubAcctCode(),
				 * objCreditNoteDetailBean.getEmployeeCode(),
				 * objCreditNoteDetailBean.getPortCode(),
				 * objCreditNoteDetailBean.getAgentCode(),
				 * objCreditNoteDetailBean.getCountryCode(),
				 * objCreditNoteDetailBean.getCustomerCode(),
				 * objCreditNoteDetailBean.getSupplierCode(),
				 * objCreditNoteDetailBean.getDesignationCode(),
				 * objCreditNoteDetailBean.getCompanyCode(),
				 * objCreditNoteDetailBean.getCostCenter(),
				 * objCreditNoteDetailBean.getQuantityGO(),
				 * objCreditNoteDetailBean.getQuantityFO(),
				 * objCreditNoteDetailBean.getPortSequence(),
				 * objCreditNoteDetailBean.getDepartmentCode(),
				 * objCorgCustomerWiseBean.getVoyage(),
				 * objCorgCustomerWiseBean.getVessel(),
				 * objCorgCustomerWiseBean.getService() });*/
				// UserLog userLog =
				  // userlogDao.userLogForInsert(objCreditNoteDetailBean, 
				//  cnNum, userDetails.getUserId()); 
				// auditLogDao.auditLogForInsert(objCreditNoteDetailBean, 
				// userLog, null);
				 
				//  }
				 

				int slno = 0;
				if (objCorgCustomerWiseBean.getInvoiceNo().startsWith("MIN")) {

					boolean checked = false;

					for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getCredittables()) {

						if (objCorgCustomerWiseBean.getCnType() == null ) {
							slno++;
							jdbcTemplate.update(CorgCustomerWiseQueryUtil.saveCreditNoteDetailData,
									new Object[] { objCorgCustomerWiseBean.getCnReqNo(),
											objCreditNoteDetailBean.getCrdtlAccountHead(), objCorgCustomerWiseBean.getCurrencyCode(),
											objCorgCustomerWiseBean.getExchangeRate(), objCreditNoteDetailBean.getTcamount(), objCreditNoteDetailBean.getNarration(),
											objCreditNoteDetailBean.getBcamount(), slNo, objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(),
											objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(),
											objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(),
											objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(),
											objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(),
											objCorgCustomerWiseBean.getVoyage(), objCorgCustomerWiseBean.getVessel(), objCorgCustomerWiseBean.getService() });

							checked = true;
						}

						
						
					}

					if (checked == false) {
						List<CreditNoteDetailBean> diffInvList = null;
						if(objCorgCustomerWiseBean.getDifftables()==null){
						diffInvList = objCorgCustomerWiseService.getdiffInvDtl(objCorgCustomerWiseBean);

						objCorgCustomerWiseBean.setDifftables(diffInvList);
						}
						
						for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getDifftables()) {

							if (!objCreditNoteDetailBean.getNarration().equals("Total")) {

								if (objCorgCustomerWiseBean.getCnType().equalsIgnoreCase("P")) {
									slno++;

									jdbcTemplate.update(CorgCustomerWiseQueryUtil.saveCreditNoteDetailData, new Object[] { objCorgCustomerWiseBean.getCnReqNo(),
											objCreditNoteDetailBean.getSurchargeId(), objCorgCustomerWiseBean.getCurrencyCode(), objCorgCustomerWiseBean.getExchangeRate(),
											objCreditNoteDetailBean.getDifftc(), objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getDiff(), slno,
											objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
											objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(),
											objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
											objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(),
											objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(),
											objCorgCustomerWiseBean.getVessel(), objCorgCustomerWiseBean.getService() });

								} else if (objCorgCustomerWiseBean.getCnType().equalsIgnoreCase("F")) {
									slno++;
									jdbcTemplate.update(CorgCustomerWiseQueryUtil.saveCreditNoteDetailData, new Object[] { objCorgCustomerWiseBean.getCnReqNo(),
											objCreditNoteDetailBean.getSurchargeId(), objCorgCustomerWiseBean.getCurrencyCode(), objCorgCustomerWiseBean.getExchangeRate(),
											objCreditNoteDetailBean.getNewTcamount(), objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getNewBcamount(), slno,
											objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
											objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(),
											objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
											objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(),
											objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(),
											objCorgCustomerWiseBean.getVessel(), objCorgCustomerWiseBean.getService() });

								}

							}

						}
					} else {

					}

				}

				else if (objCorgCustomerWiseBean.getInvoiceNo().startsWith("MGI")) {

					for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getCredittables()) {
						slno++;
						jdbcTemplate.update(
								CorgCustomerWiseQueryUtil.saveCreditNoteDetailData,
								new Object[] { objCorgCustomerWiseBean.getCnReqNo(), objCreditNoteDetailBean.getCrdtlAccountHead(), objCorgCustomerWiseBean.getCurrencyCode(),
										objCorgCustomerWiseBean.getExchangeRate(), objCreditNoteDetailBean.getTcamount(), objCreditNoteDetailBean.getNarration(),
										objCreditNoteDetailBean.getBcamount(), objCreditNoteDetailBean.getSeNo(), objCreditNoteDetailBean.getSubAcctCode(),
										objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(),
										objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
										objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(),
										objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
										objCreditNoteDetailBean.getDepartmentCode(), objCorgCustomerWiseBean.getVoyage(), objCorgCustomerWiseBean.getVessel(),
										objCorgCustomerWiseBean.getService() });
					}

				}

				save = jdbcTemplate.update(CorgCustomerWiseQueryUtil.UPDATE_TC_AMOUNT, new Object[] { objCorgCustomerWiseBean.getCnReqNo(), objCorgCustomerWiseBean.getCnReqNo(),
						objCorgCustomerWiseBean.getCnReqNo() });

				CreditNoteBean obj = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.GET_CREDIT_NOTE, new Object[] { objCorgCustomerWiseBean.getCnReqNo() },
						new BeanPropertyRowMapper<>(CreditNoteBean.class));
				List<CreditNoteDetailBean> dtlList = new ArrayList<>();
				dtlList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.GET_CN_DTL_EDIT, new Object[] { objCorgCustomerWiseBean.getCnReqNo() }, new BeanPropertyRowMapper<>(
						CreditNoteDetailBean.class));

				obj.setCredittables((ArrayList<CreditNoteDetailBean>) dtlList);
				if (checkData(obj.getCompanyCode()).isEmpty()) {
					obj.setCompanyCode("C0003");
				}
				List<CreditNoteBean> list = objCreditNoteDAO.saveCreditNoteData(obj, userDetails.getUserId());
				String creditNo = list.get(0).getCreditNoteCode();
				save = jdbcTemplate.update(CorgCustomerWiseQueryUtil.UPDATE_CREDITNOTE, new Object[] { creditNo, objCorgCustomerWiseBean.getCnReqNo() });

				if (!checkData(objCorgCustomerWiseBean.getPenaltypayer()).isEmpty() && !checkData(String.valueOf(objCorgCustomerWiseBean.getPenalty())).isEmpty()) {
					String payername = "";
					try {

						payername = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.GET_PAYER_NAME, new Object[] { objCorgCustomerWiseBean.getPenaltypayer() }, String.class);

					} catch (Exception e) {
					}
					ratePenalityMail(objCorgCustomerWiseBean.getCnReqNo(), payername, objCorgCustomerWiseBean.getPenalty());
				}
				UserLog userLog = userlogDao.userLogForInsert(objCorgCustomerWiseBean, objCorgCustomerWiseBean.getCnReqNo() + "-APPROVE", userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCorgCustomerWiseBean, userLog, null);
			}
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
			int save = jdbcTemplate.update(CorgCustomerWiseQueryUtil.APPROVE_CN, new Object[] { objCorgCustomerWiseBean.getCnType(), objCorgCustomerWiseBean.getCatCN(),
					objCorgCustomerWiseBean.getExpCN(), objCorgCustomerWiseBean.getPriCom(), objCorgCustomerWiseBean.getReqFee(), objCorgCustomerWiseBean.getDepartment(),
					objCorgCustomerWiseBean.getPerson(), "Pending", objCorgCustomerWiseBean.getRevQuo(), objCorgCustomerWiseBean.getDateRaised(), null, null,
					objCorgCustomerWiseBean.getCurrencyCode(), objCorgCustomerWiseBean.getExchangeRate(), objCorgCustomerWiseBean.getPayer(),
					objCorgCustomerWiseBean.getCnamount(), objCorgCustomerWiseBean.getCnReqNo() });
		}
		return isSuccess;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public List<CreditNoteBean> getInvoiceNoData(String invoiceno) {
		List<CreditNoteBean> creditNoteList = new ArrayList<>();
		CreditNoteBean bean = new CreditNoteBean();
		try {
			creditNoteList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.sGetInvoiceNumber,
					new Object[] { invoiceno.toUpperCase(), invoiceno.toUpperCase(), invoiceno.toUpperCase(), invoiceno.toUpperCase(), invoiceno.toUpperCase() },
					new BeanPropertyRowMapper<>(CreditNoteBean.class));

			String getcountCA = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getcountCA, new Object[] { invoiceno }, String.class);

			creditNoteList.get(0).setCaCount(getcountCA);

			if (getcountCA.equalsIgnoreCase("1")) {
				String getCANum = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getCANum, new Object[] { invoiceno }, String.class);
				String getRefLoadingId = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getRefLoadingId, new Object[] { getCANum }, String.class);

				String getBl = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getBl, new Object[] { getRefLoadingId }, String.class);
				String getPol = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getPol, new Object[] { getRefLoadingId }, String.class);
				String getPod = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getPod, new Object[] { getRefLoadingId }, String.class);

				creditNoteList.get(0).setNewBl(getBl);
				creditNoteList.get(0).setNewPol(getPol);
				creditNoteList.get(0).setNewPod(getPod);

			} else {

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return creditNoteList;
	}

	@Override
	public boolean reject(String cnno) {
		boolean isSuccess = false;
		try {
			jdbcTemplate.update(CorgCustomerWiseQueryUtil.UPDATE_REJECT, new Object[] { cnno });
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public boolean delete(String cnno) {
		boolean isSuccess = false;
		try {
			String filepath = ConfigurationProps.quotationFilesPath + "/" + cnno;
			File folder = new File(filepath);
			String[] entries = folder.list();
			if (entries != null && entries.length > 0) {
				for (String s : entries) {
					File currentFile = new File(folder.getPath(), s);
					currentFile.delete();
				}
			}
			jdbcTemplate.update(CorgCustomerWiseQueryUtil.DELETE_FILE, new Object[] { cnno });
			jdbcTemplate.update(CorgCustomerWiseQueryUtil.DELETE_CN_DTL, new Object[] { cnno });
			jdbcTemplate.update(CorgCustomerWiseQueryUtil.DELETE_CN, new Object[] { cnno });

			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public CorgCustomerWiseResultBean excelExport() {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int id = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.CHECK_RIGHTS, new Object[] { userDetails.getUserId() }, Integer.class);
			String whercond = "";
			if (id == 0) {
				whercond = whercond + " where  createdby ='" + userDetails.getUserId() + "'";
			} else {

				whercond = whercond + " where  cnReq.company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3531' and ur.user_id = '"
						+ userDetails.getUserId() + "' ) ";
			}
			lCorgList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.EXCEL_CN + whercond, new Object[] {}, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

			objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}

	@Override
	public boolean cnReqMail(CorgCustomerWiseBean objcorgBean, HttpServletRequest request) {

		CorgCustomerWiseResultBean objCorgCollectionResultBean = new CorgCustomerWiseResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String cnNo = objcorgBean.getCode();
		String vessel = "";
		String voyage = "";
		String rebillInvoice = "";
		String rebillPayer = "";
		String profit = "";
		double rebillAmount = 0.00;
		double total = 0.00;
		try {
			String url = "";
			String url1 = "";
			Email email = new Email();

			url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/corgCustomerWise/approveviamail?id=" + cnNo;

			url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/corgCustomerWise/rejectviamail?id=" + cnNo;

			String toEmailId = ""; 
			
			toEmailId = "appsupport@marsaocean.com";

			String sFromAddress = "support@paragondynamics.in";
		

			email.setFromEmailAddress(sFromAddress);
			String ccMail = null;
			ccMail = "support@paragondynamics.in";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);

			String[] toEmailIds = toEmailId.split(",");
			email.setToEmailAddress(toEmailIds);
 

			email.setSubject("Credit Note Request -" + " " + objcorgBean.getCode());
			StringBuffer sb = new StringBuffer();

			try {
				vessel = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Vessel, new Object[] { cnNo }, String.class);
			} catch (EmptyResultDataAccessException e)

			{

			}
			try {
				voyage = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Voyage, new Object[] { cnNo }, String.class);
			}

			catch (EmptyResultDataAccessException e)

			{

			}
			if (objcorgBean.getRebInvNo() != null && !objcorgBean.getRebInvNo().equals("") && !objcorgBean.getRebInvNo().isEmpty()) {
				rebillInvoice = objcorgBean.getRebInvNo();

				if (objcorgBean.getRebInvNo().contains("MGI")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_GI, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_GI, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);
				}

				if (objcorgBean.getRebInvNo().contains("MIN")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_SI, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_SI, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);

				}

				if (objcorgBean.getRebInvNo().contains("PHC")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_PHC, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_PHC, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);

				}

			}

			total = rebillAmount - objcorgBean.getCnamount();
			if (total > 0) {
				profit = "Profit";
			} else if (total < 0) {
				profit = " Loss";
			} else if (total == 0) {
				profit = "No Profit/Loss";
			}

			sb.append("<html><body>");
			if (objcorgBean.getDepartment().equalsIgnoreCase("DP013")) {
				sb.append("<div>Dear " + "\t" + "Adrian Sir," + "</div><br><br>");
			} else if (objcorgBean.getDepartment().equalsIgnoreCase("DP016")) {
				sb.append("<div>Dear " + "\t" + "Binu," + "</div><br><br>");
			}
			sb.append("<div style=\"width:100%\"> Kindly Approve or Reject the below request.." + "</b></div><br><br>");
			// sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Payer Name</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Invoice No</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Invoice Amount</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Credit Amount</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Rebill Amount</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Rebill Payer Name</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Profit/Loss</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Reason</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Action</td><td style=\"padding: 1px; background-color: #42A5F5;\"></td>" + "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			// sTrHtml +=
			// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
			// + "<a href=\"";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getPayer() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getInvoiceNo() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + vessel + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyage + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(objcorgBean.getInvoiceAmount(), 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(objcorgBean.getCnamount(), 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(rebillAmount, 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + rebillPayer + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + profit + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getExpCN() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
			sTrHtml = sTrHtml.concat(url);
			sTrHtml += "\">"
					+ approve
					+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
			sTrHtml = sTrHtml.concat(url1);
			sTrHtml += "\">" + reject + "</a></button></td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
			sTrHtml += "</tr> ";
			sTrHtml += "</tbody>";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Thanks and Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			try {

			
				MailUtility.sendMail(email, "");
			} catch (Exception e) {

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	@Override
	public CorgCustomerWiseResultBean approveviamail(String crreqid, HttpServletRequest request) {

		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();

		List<CorgCustomerWiseBean> bean = new ArrayList<>();
		CorgCustomerWiseBean objCorgCustomerWiseBean = new CorgCustomerWiseBean();
		boolean isSuccess = false;
		/*
		 * String http = "http"; String host = "213.42.28.70"; String port =
		 * "8081"; String approve = "Approve"; String reject = "Reject"; String
		 * level = " - Second Level";
		 */

		objCorgCustomerWiseBean = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.EDIT_CN, new Object[] { crreqid }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

		List<CreditNoteDetailBean> dtlList = new ArrayList<>();
		dtlList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.GET_CN_DTL_EDIT, new Object[] { crreqid }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

		if (dtlList == null || dtlList.size() == 0) {
			dtlList = objCreditNoteDAO.getCreditDtlFromInv(objCorgCustomerWiseBean.getInvoiceNo());
		}
		objCorgCustomerWiseBean.setCredittables(dtlList);

		try {

			String status = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { crreqid }, String.class);

			if (status.equalsIgnoreCase("Pending for 1st level approval")) {

				objCorgCustomerWiseBean.setApproval("Approved");

				try {

					approve(objCorgCustomerWiseBean);
					approvereplyMail(objCorgCustomerWiseBean, request);
					int count = 0;
					// count =
					// jdbcTemplate.update(VesselArrivalReportQueryUtil.APROVE_STATUS_LEVEL1,
					// new Object[] { crreqid });
					// count =
					// jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS_PENDING,
					// new Object[] { bean.getCntype(),
					// bean.getRemarks_first_approval(), bean.getCosp(), crreqid
					// });

					objCorgCustomerWiseResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {
				if (status.equalsIgnoreCase("Approved")) {

					objCorgCustomerWiseResultBean.setErrorMessage("Already Approved");
				} else if (status.equalsIgnoreCase("Rejected")) {

					objCorgCustomerWiseResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}

	@Override
	public CorgCustomerWiseResultBean rejectviamail(String cnNum, HttpServletRequest request) {

		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();

		CorgCustomerWiseBean bean = new CorgCustomerWiseBean();

		bean = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.EDIT_CN, new Object[] { cnNum }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
		List<CreditNoteDetailBean> dtlList = new ArrayList<>();
		dtlList = jdbcTemplate.query(CorgCustomerWiseQueryUtil.GET_CN_DTL_EDIT, new Object[] { cnNum }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
		bean.setCredittables(dtlList);

		try {

			if (bean.getApproval().equalsIgnoreCase("Pending for 1st level approval")) {

				int count = 0;
				bean = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.EDIT_CN, new Object[] { cnNum }, new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

				count = jdbcTemplate.update(CorgCustomerWiseQueryUtil.UPDATE_REJECT, new Object[] { cnNum });
				rejectreplyMail(bean, request);

				if (count > 0) {
					objCorgCustomerWiseResultBean.setSuccess(true);

				} else {
					objCorgCustomerWiseResultBean.setSuccess(false);
				}
			} else {

				if (bean.getApproval().equalsIgnoreCase("Approved")) {

					objCorgCustomerWiseResultBean.setErrorMessage("Already Approved");
				} else if (bean.getApproval().equalsIgnoreCase("Rejected")) {

					objCorgCustomerWiseResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCorgCustomerWiseResultBean;
	}

	public static double round(double value, int places) {
		if (places < 0)
			throw new IllegalArgumentException();

		long factor = (long) Math.pow(10, places);
		value = value * factor;
		long tmp = Math.round(value);
		return (double) tmp / factor;
	}

	@Override
	public boolean approvereplyMail(CorgCustomerWiseBean objcorgBean, HttpServletRequest request) {

		CorgCustomerWiseResultBean objCorgCollectionResultBean = new CorgCustomerWiseResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String cnNo = objcorgBean.getCnReqNo();
		String vessel = "";
		String voyage = "";
		String rebillInvoice = "";
		String rebillPayer = "";
		String profit = "";
		double rebillAmount = 0.00;
		double total = 0.00;
		try {
			String url = "";
			String url1 = "";
			Email email = new Email();

			String toEmpId = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_emp_id, new Object[] { cnNo }, String.class);
			String toEmailName = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_emp_name, new Object[] { toEmpId }, String.class);
			String toEmailId = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_emp_email, new Object[] { toEmpId }, String.class);

			toEmailId = toEmailName + "," + "appsupport@marsaocean.com";

			String sFromAddress = "support@paragondynamics.in";

			email.setFromEmailAddress(sFromAddress);
			String ccMail = null;
			ccMail = "support@paragondynamics.in";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);

			String[] toEmailIds = toEmailId.split(",");
			email.setToEmailAddress(toEmailIds);
			/*
			 * String bccMail = null; bccMail = "paragondynamicsfeeeders@gmail.com";
			 * String[] bccMail1 = bccMail.split(",");
			 * email.setBccEmailAddress(bccMail1);
			 */

			email.setSubject("Credit Note Approved -" + " " + objcorgBean.getCnReqNo());
			StringBuffer sb = new StringBuffer();

			String invAmt = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Inv_amt, new Object[] { objcorgBean.getInvoiceNo() }, String.class);
			objcorgBean.setInvoiceAmount(Double.parseDouble(invAmt));

			try {
				vessel = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Vessel, new Object[] { cnNo }, String.class);
			} catch (EmptyResultDataAccessException e)

			{

			}
			try {
				voyage = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Voyage, new Object[] { cnNo }, String.class);
			}

			catch (EmptyResultDataAccessException e)

			{

			}
			if (objcorgBean.getRebInvNo() != null && !objcorgBean.getRebInvNo().equals("") && !objcorgBean.getRebInvNo().isEmpty()) {
				rebillInvoice = objcorgBean.getRebInvNo();

				if (objcorgBean.getRebInvNo().contains("MGI")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_GI, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_GI, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);
				}

				if (objcorgBean.getRebInvNo().contains("MIN")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_SI, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_SI, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);

				}

				if (objcorgBean.getRebInvNo().contains("PHC")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_PHC, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_PHC, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);

				}

			}

			total = rebillAmount - objcorgBean.getCnamount();
			if (total > 0) {
				profit = "Profit";
			} else if (total < 0) {
				profit = " Loss";
			} else if (total == 0) {
				profit = "No Profit/Loss";
			}

			sb.append("<html><body>");
			// if (objcorgBean.getDepartment().equalsIgnoreCase("DP013")) {
			sb.append("<div>Dear " + "\t" + "Billing Team," + "</div><br><br>");
			// } else if (objcorgBean.getDepartment().equalsIgnoreCase("DP016"))
			// {
			// sb.append("<div>Dear " + "\t" + "Binu," + "</div><br><br>");
			// }
			sb.append("<div style=\"width:100%\"> The below CN Request is approved." + "</b></div><br><br>");
			// sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Payer Name</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Invoice No</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Invoice Amount</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Credit Amount</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Rebill Amount</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Rebill Payer Name</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Profit/Loss</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Reason</td>" + ""
					+ "<td style=\"padding: 1px; background-color: #42A5F5;\"></td></tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			// sTrHtml +=
			// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
			// + "<a href=\"";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getPayer() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getInvoiceNo() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + vessel + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyage + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(objcorgBean.getInvoiceAmount(), 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(objcorgBean.getCnamount(), 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(rebillAmount, 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + rebillPayer + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + profit + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getExpCN() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
			sTrHtml += "</tr> ";
			sTrHtml += "</tbody>";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Thanks and Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			try {

				MailUtility.sendMail(email, "");
			} catch (Exception e) {

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	@Override
	public boolean rejectreplyMail(CorgCustomerWiseBean objcorgBean, HttpServletRequest request) {

		CorgCustomerWiseResultBean objCorgCollectionResultBean = new CorgCustomerWiseResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String cnNo = objcorgBean.getCnReqNo();
		String vessel = "";
		String voyage = "";
		String rebillInvoice = "";
		String rebillPayer = "";
		String profit = "";
		double rebillAmount = 0.00;
		double total = 0.00;
		try {
			String url = "";
			String url1 = "";
			Email email = new Email();

			url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/corgCustomerWise/approveviamail?id=" + cnNo;

			url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/corgCustomerWise/rejectviamail?id=" + cnNo;
			String toEmpId = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_emp_id, new Object[] { cnNo }, String.class);
			String toEmailName = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_emp_name, new Object[] { toEmpId }, String.class);
			String toEmailId1 = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_emp_email, new Object[] { toEmpId }, String.class);

			String toEmailId = toEmailId1;

			String sFromAddress = "support@paragondynamics.in";

			email.setFromEmailAddress(sFromAddress);
			String ccMail = null;
			ccMail = "support@paragondynamics.in";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);

			String[] toEmailIds = toEmailId.split(",");
			email.setToEmailAddress(toEmailIds);

			/*
			 * String bccMail = null; bccMail = "paragondynamicsfeeeders@gmail.com";
			 * String[] bccMail1 = bccMail.split(",");
			 * email.setBccEmailAddress(bccMail1);
			 */

			email.setSubject("Credit Note Rejected -" + " " + objcorgBean.getCnReqNo());
			StringBuffer sb = new StringBuffer();

			String invAmt = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Inv_amt, new Object[] { objcorgBean.getInvoiceNo() }, String.class);
			objcorgBean.setInvoiceAmount(Double.parseDouble(invAmt));

			try {
				vessel = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Vessel, new Object[] { cnNo }, String.class);
			} catch (EmptyResultDataAccessException e)

			{

			}
			try {
				voyage = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Voyage, new Object[] { cnNo }, String.class);
			}

			catch (EmptyResultDataAccessException e)

			{

			}
			if (objcorgBean.getRebInvNo() != null && !objcorgBean.getRebInvNo().equals("") && !objcorgBean.getRebInvNo().isEmpty()) {
				rebillInvoice = objcorgBean.getRebInvNo();

				if (objcorgBean.getRebInvNo().contains("MGI")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_GI, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_GI, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);
				}

				if (objcorgBean.getRebInvNo().contains("MIN")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_SI, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_SI, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);

				}

				if (objcorgBean.getRebInvNo().contains("PHC")) {
					rebillPayer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_payer_PHC, new Object[] { objcorgBean.getRebInvNo() }, String.class);
					rebillAmount = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.Get_Rebill_amount_PHC, new Object[] { objcorgBean.getRebInvNo() }, Integer.class);

				}

			}

			total = rebillAmount - objcorgBean.getCnamount();
			if (total > 0) {
				profit = "Profit";
			} else if (total < 0) {
				profit = " Loss";
			} else if (total == 0) {
				profit = "No Profit/Loss";
			}

			sb.append("<html><body>");
			sb.append("<div> Dear " + "\t" + toEmailName + "," + "</div><br><br>");

			sb.append("<div style=\"width:100%\"> The below CN Request is rejected." + "</b></div><br><br>");
			// sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Payer Name</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Invoice No</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Invoice Amount</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Credit Amount</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Rebill Amount</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Rebill Payer Name</td>"
					+ "<td  style=\"padding: 10px; background-color: #42A5F5;\">Profit/Loss</td>" + "<td  style=\"padding: 10px; background-color: #42A5F5;\">Reason</td>" + ""
					+ "<td style=\"padding: 1px; background-color: #42A5F5;\"></td></tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			// sTrHtml +=
			// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
			// + "<a href=\"";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getPayer() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getInvoiceNo() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + vessel + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyage + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(objcorgBean.getInvoiceAmount(), 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(objcorgBean.getCnamount(), 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + round(rebillAmount, 2) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + rebillPayer + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + profit + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objcorgBean.getExpCN() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
			sTrHtml += "</tr> ";
			sTrHtml += "</tbody>";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Thanks and Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			try {

				MailUtility.sendMail(email, "");
			} catch (Exception e) {

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	@Override
	public List<CreditNoteDetailBean> getActualInvDtl(CorgCustomerWiseBean objcorgBean) {

		List<CreditNoteDetailBean> credittables = new ArrayList<>();
		try {

			if (objcorgBean.getInvoiceNo().startsWith("MIN")) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_ACTUAL_INV_DTL,
						new Object[] { objcorgBean.getInvoiceNo(), objcorgBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

			} else if (objcorgBean.getInvoiceNo().startsWith("MGI")) {

				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_ACTUAL_INV_DTL_GI, new Object[] { objcorgBean.getInvoiceNo(), objcorgBean.getInvoiceNo() },
						new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return credittables;
	}

	@Override
	public List<CreditNoteDetailBean> getRebillInvDtl(CorgCustomerWiseBean objcorgBean) {

		List<CreditNoteDetailBean> credittables = new ArrayList<>();
		try {

			if (!objcorgBean.getRevQuo().equalsIgnoreCase("")) {

				/*
				 * String getcountCA =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil
				 * .getcountCA, new Object[] { invoiceno }, String.class);
				 * 
				 * 
				 * if (getcountCA.equalsIgnoreCase("1")) { String getCANum =
				 * jdbcTemplate
				 * .queryForObject(CorgCustomerWiseQueryUtil.getCANum, new
				 * Object[] { invoiceno }, String.class); String getRefLoadingId
				 * = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.
				 * getRefLoadingId, new Object[] { getCANum }, String.class);
				 * 
				 * String getBl =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getBl,
				 * new Object[] { getRefLoadingId }, String.class); String
				 * getPol =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getPol,
				 * new Object[] { getRefLoadingId }, String.class); String
				 * getPod =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getPod,
				 * new Object[] { getRefLoadingId }, String.class);
				 * 
				 * objcorgBean.setNewBl(getBl); objcorgBean.setNewPol(getPol);
				 * objcorgBean.setNewPod(getPod);
				 * 
				 * } else {
				 * 
				 * }
				 */

				if (objcorgBean.getNewBl() != null) {


					credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_REBILL_INV_DTL,
							new Object[] { objcorgBean.getRevQuo(), objcorgBean.getNewPol(), objcorgBean.getNewPod(), objcorgBean.getInvoiceNo(), objcorgBean.getRevQuo(),
									objcorgBean.getNewPol(), objcorgBean.getNewPod(), objcorgBean.getInvoiceNo() }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

		
				}

				else if (objcorgBean.getNewBl() == null) {
					credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_REBILL_INV_DTL, 
							new Object[] { objcorgBean.getRevQuo(), objcorgBean.getPol(), objcorgBean.getFpod(),
							objcorgBean.getInvoiceNo(), objcorgBean.getRevQuo(), objcorgBean.getPol(), objcorgBean.getFpod(), objcorgBean.getInvoiceNo() },
							new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

				}

				else {
					credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_REBILL_INV_DTL, new Object[] { objcorgBean.getRevQuo(), objcorgBean.getPol(), objcorgBean.getFpod(),
							objcorgBean.getInvoiceNo(), objcorgBean.getRevQuo(), objcorgBean.getPol(), objcorgBean.getFpod(), objcorgBean.getInvoiceNo() },
							new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

				}
			} else {

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return credittables;
	}

	@Override
	public CreditNoteBean getValidQuote(String revQuote) {
		CreditNoteBean creditNoteDetailBean = new CreditNoteBean();
		try {

			if (revQuote != null) {
				Integer validQuote = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.validQuote, new Object[] { revQuote }, Integer.class);

				if (validQuote == 1) {

					String payer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.changedPayer, new Object[] { revQuote }, String.class);
					creditNoteDetailBean.setMloName(payer);
					creditNoteDetailBean.setValidQuote("True");
				} else {
					creditNoteDetailBean.setValidQuote("False");
				}

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return creditNoteDetailBean;
	}

	@Override
	public CreditNoteBean getRevQuoteDtl(String revQuote,String payerName) {
		CreditNoteBean creditNoteDetailBean = new CreditNoteBean();
		try {
			if (revQuote != null) {
					String payer = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.checkPayer, new Object[] { revQuote }, String.class);
					if (payer.equalsIgnoreCase(payerName)){
						creditNoteDetailBean.setMloName(payer);
						creditNoteDetailBean.setValidQuote("True");
					} else {
						creditNoteDetailBean.setValidQuote("False");
						creditNoteDetailBean.setErrorMessage("Revised Quotation Payer and Invoice Payer is not available!");;
					}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return creditNoteDetailBean;
	}

	@Override
	public List<CreditNoteDetailBean> getdiffInvDtl(CorgCustomerWiseBean objcorgBean) {

		List<CreditNoteDetailBean> credittables = new ArrayList<>();
		try {
			credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_DIFF_INV_DTL,
					new Object[] { objcorgBean.getRevQuo(), objcorgBean.getPol(), objcorgBean.getFpod(), objcorgBean.getInvoiceNo() }, new BeanPropertyRowMapper<>(
							CreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return credittables;
	}

	@Override
	public List<CreditNoteDetailRebillBean> getRebillInvforRebillDtl(CorgCustomerWiseBean objCorgBean) {


		List<CreditNoteDetailRebillBean> credittables1 = new ArrayList<>();
		try {

			if (!objCorgBean.getRevQuo().equalsIgnoreCase("")) {

				/*
				 * String getcountCA =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil
				 * .getcountCA, new Object[] { invoiceno }, String.class);
				 * 
				 * 
				 * if (getcountCA.equalsIgnoreCase("1")) { String getCANum =
				 * jdbcTemplate
				 * .queryForObject(CorgCustomerWiseQueryUtil.getCANum, new
				 * Object[] { invoiceno }, String.class); String getRefLoadingId
				 * = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.
				 * getRefLoadingId, new Object[] { getCANum }, String.class);
				 * 
				 * String getBl =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getBl,
				 * new Object[] { getRefLoadingId }, String.class); String
				 * getPol =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getPol,
				 * new Object[] { getRefLoadingId }, String.class); String
				 * getPod =
				 * jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.getPod,
				 * new Object[] { getRefLoadingId }, String.class);
				 * 
				 * objcorgBean.setNewBl(getBl); objcorgBean.setNewPol(getPol);
				 * objcorgBean.setNewPod(getPod);
				 * 
				 * } else {
				 * 
				 * }
				 */

				if (objCorgBean.getNewBl() != null) {

					credittables1 = jdbcTemplate.query(CreditNoteQueryUtil.GET_REBILL_INV_DTL_for_rebil,
							new Object[] { objCorgBean.getRevQuo(), objCorgBean.getNewPol(), objCorgBean.getNewPod(), objCorgBean.getInvoiceNo(), objCorgBean.getRevQuo(),
									objCorgBean.getNewPol(), objCorgBean.getNewPod(), objCorgBean.getInvoiceNo() }, new BeanPropertyRowMapper<>(CreditNoteDetailRebillBean.class));

				}

				else if (objCorgBean.getNewBl() == null) {
					credittables1 = jdbcTemplate.query(CreditNoteQueryUtil.GET_REBILL_INV_DTL_for_rebil, 
							new Object[] { objCorgBean.getRevQuo(), objCorgBean.getPol(), objCorgBean.getFpod(),
							objCorgBean.getInvoiceNo(), objCorgBean.getRevQuo(), objCorgBean.getPol(), objCorgBean.getFpod(), objCorgBean.getInvoiceNo() },
							new BeanPropertyRowMapper<>(CreditNoteDetailRebillBean.class));

				}

				else {
					credittables1 = jdbcTemplate.query(CreditNoteQueryUtil.GET_REBILL_INV_DTL_for_rebil, new Object[] { objCorgBean.getRevQuo(), objCorgBean.getPol(), objCorgBean.getFpod(),
							objCorgBean.getInvoiceNo(), objCorgBean.getRevQuo(), objCorgBean.getPol(), objCorgBean.getFpod(), objCorgBean.getInvoiceNo() },
							new BeanPropertyRowMapper<>(CreditNoteDetailRebillBean.class));

				}
			} else {

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return credittables1;
	
	}

	@Override
	public CorgCustomerWiseBean getRebillHdr(String invoiceno,String quotno ) {
		
		CorgCustomerWiseBean Bean =new CorgCustomerWiseBean();
		try {
			
			Bean = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.GET_REBILL_HDR(invoiceno,quotno),
					new Object[] {  },
					new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));

			}
		catch (DataAccessException e) {
			e.printStackTrace();

		}
		return Bean;
	}

	
	@Override
	public List<String> getquoteSur(String quotNo){
		List<String> qtnsr = new ArrayList<>();
		try{
			qtnsr=(jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.GET_QUOT_SUR,String.class,quotNo));
//			accountHeadMasterBean.setInclusionPortList(jdbcTemplate.query(PhcExclusionQueryUtil.EDIT_INCLUSION_PORT_LIST, new BeanPropertyRowMapper<String>(String.class),id));
		}catch(Exception e){
			e.printStackTrace();
		}
		return qtnsr;
	}
	
	@Override
	public ArrayList surchargeList(String quotationNo, String invNo) {
		ArrayList surchargeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = null;
				rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.surchargeNew, quotationNo, invNo, invNo,quotationNo, invNo, invNo);				
			for (Map<String, Object> row : rows) {
				surchargeList.add(row.get("surcharge_id").toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return surchargeList;
	}
	
	@Override
	public List<Map<String, Object>> getPayerDetails(String quotNo,String pol,String pod){
		List<Map<String, Object>> checkTHCPayer = new ArrayList<>();
		try{
			checkTHCPayer = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.GET_thc_payer, quotNo,pol,pod);
		}catch(Exception e){
			e.printStackTrace();
		}
		return checkTHCPayer;
	}
	
	@Override
	public float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount ) {
		float rate = 0;
		try {
			
			List<Map<String, Object>> rows = null; 
			if(sectorFlag){
				rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.getLumpSumRateSector, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
			}else{
				rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.getLumpSumRate, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);	
			}

			for (Map<String, Object> row : rows) {
				if(row.get("lumpsum") != null){
				rate = Float.parseFloat(row.get("lumpsum").toString());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rate;
	}
	
	@Override
	public float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid, String blSector ) {
		float rate = 0;
		float rate1 = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}

		try {
			Boolean isSectorQuot = false;
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.getQuotSector, quotnum,pol,pod,blSector);
			for (Map<String, Object> row3 : rows5) {
				if(row3.get("sector") != null){
				isSectorQuot = true;
				}
			}
			List<Map<String, Object>> rows = null; 
			if(isSectorQuot){
				rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.quoteChargesNewSector, quotnum, pol, pod, surid,blSector,quotnum, pol, pod, surid,blSector );
			}else{
				rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.quoteChargesNew, quotnum, pol, pod, surid,quotnum, pol, pod, surid);	
			}

			for (Map<String, Object> row : rows) {
				if(row.get(contType) != null){
				rate = Float.parseFloat(row.get(contType).toString());
				int decimalPlace = 2;        
				BigDecimal bd = new BigDecimal(Float.toString(rate));         
				bd = bd.setScale(decimalPlace, BigDecimal.ROUND_HALF_UP);    
				System.out.println(bd.floatValue());
				rate1 = bd.floatValue();
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rate1;
	}
	
	@Override
	public List<Map<String, Object>> getThcRate(String quotNo,String pol,String pod){
		List<Map<String, Object>> rows1 = new ArrayList<>();
		try{
			rows1 = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.getTHCRate, quotNo,pol,pod);		
		}catch(Exception e){
			e.printStackTrace();
		}
		return rows1;
	}
	
	@Override
	public float gettingRateNewSlotLoss(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag) {
		float rate = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}
		contType = "D20"; 
		try {
			List<Map<String, Object>> rows = null; 
			if(sectorFlag){
				rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.quoteChargesNewSector, quotnum, pol, pod, surid,blSector);
			}else{
				rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.quoteChargesNew, quotnum, pol, pod, surid);	
			}

			for (Map<String, Object> row : rows) {
				if(row.get(contType) != null){
				rate = Float.parseFloat(row.get(contType).toString());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rate;
	}
	
	@Override
	public List<Map<String, Object>> getBrkBulkQty(String bl_no){
		List<Map<String, Object>> rows1 = new ArrayList<>();
		try{
			rows1 = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.containerTEUS, bl_no);		
		}catch(Exception e){
			e.printStackTrace();
		}
		return rows1;
	}
	
	@Override
	public int gettingQuantityNew(String blNo, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CorgCustomerWiseQueryUtil.containerQtyNew, blNo);
			for (Map<String, Object> row : rows) {
				if(row.get(contid) != null)
				quantity = Integer.parseInt(row.get(contid).toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}
	
	
	@Override
	public boolean updateStatusForDN(DebitNoteBean obj){
		boolean upsttaatus = false;
		try{
			jdbcTemplate.update(CorgCustomerWiseQueryUtil.updateStatusData,	new Object[] {obj.getNarration(), obj.getInvoiceNo()});
		}catch(Exception e){
			e.printStackTrace();
		}
		return upsttaatus;
	}
}
