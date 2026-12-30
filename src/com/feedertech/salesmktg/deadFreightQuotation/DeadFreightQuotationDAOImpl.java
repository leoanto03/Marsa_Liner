package com.feedertech.salesmktg.deadFreightQuotation;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.df.DFQueryutil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;

@Repository
public class DeadFreightQuotationDAOImpl implements DeadFreightQuotationDAO {
	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(DeadFreightQuotationDAOImpl.class);
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;

	@Value("${export.files.absolutePath}")
	private String local;

	@Value("${export.files.serverPath}")
	private String server;

	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<DeadFreightQuotationBean>();
		try {
			HashMap<String, List<DeadFreightQuotationBean>> map = new HashMap<>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());
			map.put("container", getContainer());
			lQuotationBean.add(map);
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in ", e);

		}

		return lQuotationBean;
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(DeadFreightQuotationQueryUtil.GET_VOYAGE + " WHERE voyage_id like '%" + voyage.toUpperCase() + "%'    ORDER BY voyage_id limit 10");

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				lCommonUtilityBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getMLO(String mlo) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.MLO_MASTER + " AND (MLO_NAME LIKE '%" + mlo.toUpperCase()
					+ "%' or MLO_SHORT_NAME LIKE '%" + mlo.toUpperCase() + "%')   ORDER BY MLO_SHORT_NAME  limit 50");

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId(checkData((String) row.get("MLO_CODE")));
				bean.setText(checkData((String) row.get("MLO_SHORT_NAME")) + "-" + checkData((String) row.get("MLO_NAME")));
				bean.setMloName(checkData((String) row.get("MLO_NAME")));
				bean.setMloShortName(checkData((String) row.get("MLO_SHORT_NAME")));
				bean.setPaymentTerm(checkData(String.valueOf(row.get("MLO_CREDIT_LIMIT"))));
				lCommonUtilityBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<DeadFreightQuotationBean> getQuotationList(int limit, int offset) {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			String query = "select * from quotation_list() ";
			
			if (userId.equals("E753") || userId.equals("E830") || userId.equals("E1416") || userId.equals("E1401")) {
				lQuotationBean = jdbcTemplate.query(query+ " where sectorname in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX') ",new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));
			} else {
				lQuotationBean = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getTransQuotList", e);
		}
		return lQuotationBean;
	}
	// @Override
	// public List<DeadFreightQuotationBean> getQuotationList1(int limit, int
	// offset) {
	// List<DeadFreightQuotationBean> lQuotationBean1 = new ArrayList<>();
	// try {
	// lQuotationBean1 =
	// jdbcTemplate.query(DeadFreightQuotationQueryUtil.GETCODESTANDARDALL1, new
	// BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));
	//
	//
	// } catch (Exception e) {
	//
	// }
	// return lQuotationBean1;
	// }

	@Override
	public List<DeadFreightQuotationBean> getQuotation(String quotation) {

		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(DeadFreightQuotationQueryUtil.GET_QUOTATION + " where quotationNo like '" + quotation.toUpperCase().trim() + "%'  limit 50");

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> getMloMaster() {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getMLOName);
			int i = 0;
			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setText((String) row.get("MLO_Name"));
				bean.setId("s" + i);
				bean.setMloName((String) row.get("MLO_Name"));
				bean.setMloCode((String) row.get("MLO_CODE"));
				bean.setMlo((String) row.get("MLO_SHORT_NAME"));
				bean.setPayerCode((String) row.get("PAYER_ID"));
				bean.setPayername((String) row.get("payer"));
				lQuotationBean.add(bean);
				i++;
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> slotOPerator() {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getSlotOpertor);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setText((String) row.get("mlo_short_name"));
				bean.setId((String) row.get("acct_head_code"));
				/*
				 * bean.setMloName((String) row.get("MLO_Name"));
				 * bean.setMloCode((String) row.get("MLO_CODE"));
				 * bean.setMlo((String) row.get("MLO_SHORT_NAME"));
				 * bean.setPayerCode((String) row.get("PAYER_ID"));
				 * bean.setPayername((String) row.get("payer"));
				 */
				lQuotationBean.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in SlotOperator", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> customerList() {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getCustomer);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setText((String) row.get("mlo_short_name"));
				bean.setId((String) row.get("acct_head_code"));
				lQuotationBean.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in SlotOperator", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> customersupplierList(String type) {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (type.equalsIgnoreCase("1")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getSupplier);

				for (Map row : rows) {
					DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
					bean.setText((String) row.get("mlo_short_name"));
					bean.setId((String) row.get("acct_head_code"));
					lQuotationBean.add(bean);
				}

			} else if (type.equalsIgnoreCase("2")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getCustomer);

				for (Map row : rows) {
					DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
					bean.setText((String) row.get("mlo_short_name"));
					bean.setId((String) row.get("acct_head_code"));
					lQuotationBean.add(bean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in SlotOperator", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> getCurrency() {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.GET_CURRENCY);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId(String.valueOf(row.get("CURRENCY_CODE")));
				bean.setText(String.valueOf(row.get("CURRENCY_CODE")));
				bean.setDfRate(String.valueOf(row.get("Value")));
				lQuotationBean.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> getPayer() {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.GET_PAYER);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("shipper_id"));
				bean.setText((String) row.get("mlo_name"));
				bean.setPayerCode((String) row.get("shipper_id"));
				bean.setPayername((String) row.get("mlo_name"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> getPort() {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.ports);

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				bean.setPortCode((String) row.get("port_code"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List getSurcharge() {

		List lQuotationBean1 = new ArrayList();

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getSurcharge);
			HashMap map = new HashMap();

			for (Map row : rows) {
				lQuotationBean1.add(row.get("sur_name"));
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean1;
	}

	@Override
	public List getSurchargeDefault() {

		List lQuotationBean1 = new ArrayList();
		List lQuotationBean5 = new ArrayList();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.containerQuery);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getSurcharge_Defalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("Type", row.get("sur_name"));

				for (Map row1 : rows1) {
					map.put(row1.get("container_type"), 0.0);
				}
				lQuotationBean5.add(map);
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return lQuotationBean5;
	}

	@Override
	public List getSurchargeNOTDefault() {

		List lQuotationBean1 = new ArrayList();
		List lQuotationBean5 = new ArrayList();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.getSurcharge_NDefalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("text", row.get("sur_name"));
				map.put("id", row.get("sur_code"));
				lQuotationBean5.add(row.get("sur_name"));
			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean5;
	}

	@Override
	public List getContainer() {
		List lQuotationBean = new ArrayList();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.containerQuery);

			lQuotationBean.add("TYPE OF CHARGES");
			for (Map row : rows) {

				lQuotationBean.add(row.get("container_type"));

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List getServicePort(String service) {
		List lQuotationBean = new ArrayList();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.portPairQuery + "('" + service + "')", new Object[] {});

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("port_id"));
				bean.setText((String) row.get("port_id"));
				bean.setPortCode((String) row.get("port_id"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DeadFreightQuotationBean> searchQuoation(DeadFreightQuotationBean quotationBean) {
		List<DeadFreightQuotationBean> lQuotationBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String customerCode = quotationBean.getCustomerCode();
			String sector = quotationBean.getSector();
			String fromMonth = quotationBean.getValidFromMonth();
	        String toMonth = quotationBean.getValidToMonth();
			String fromYear = quotationBean.getFromYear();
			String toYear = quotationBean.getToYear();
			
			String query = "select distinct gh.invoice_no dfInvoiceNo,null_or_empty(ch1.creditnote_no,'-') cnNo,null_or_empty(dh1.debitnote_no,'-') dbNo,null_or_empty(ch2.creditnote_no,'-') cnNoExc,null_or_empty(dh2.debitnote_no,'-') dbNoExc,case when gh.bc_amount is null then 0 else gh.bc_amount end as dfInvoiceAmt,null_or_empty(gh2.invoice_no,gh3.invoice_no) as excessInvoiceNo,case when null_or_empty(gh2.bc_amount::varchar) = false then gh2.bc_amount when null_or_empty(gh3.bc_amount::varchar) =false then gh3.bc_amount else 0 end as excessInvoiceAmt,qpp.hold_release as holdrelease,QPP.qpp_id,a.df_vessel vesselId,a.df_voyage voyage,to_char(a.df_sailing_date,'dd/mm/yyyy') sailingDate,null_or_empty((case when a.option='1' then 'Multiple Port Pair' when a.option='2' then 'Round Trip' when a.option='3' then 'Legwise' end),0) as option, df_service sectorName,to_char(a.created_dt,'dd/mm/yyyy') createdDate,a.CREATED_DT,a.quotation_no quotationNo,df_amount dfAmount,df_teus dfTeus,rate dfRate,a.remarks, case when qpp.pol like '%-%' then substring(qpp.pol,3) else qpp.pol end pol,a.customer, case when qpp.pod like '%-%' then substring(qpp.pod,3) else qpp.pod end  pod,case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end  validFrom, case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill, mlo_name as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft, old_df_quote refQuote, case when null_or_empty(a.created_by) = false then em.emp_id||'-'||em.emp_name else em3.emp_id||'-'||em3.emp_name end as createdby, case when null_or_empty(a.approved_by) = false then em1.emp_id||'-'||em1.emp_name else case when a.modified_by = 'E276' then em2.emp_id||'-'||em2.emp_name end end as approvedby, case when null_or_empty(a.approved_dt::varchar) = false then to_char(a.approved_dt,'dd/mm/yyyy') else case when a.modified_by = 'E276' then to_char(a.modified_dt,'dd/mm/yyyy') end end as approveddate, to_char(gh.invoice_dt,'dd/mm/yyyy') dfinvdate, case when null_or_empty(gh2.invoice_no) = false then to_char(gh2.invoice_dt,'dd/mm/yyyy') else to_char(gh3.invoice_dt,'dd/mm/yyyy') end as excessinvdate,coalesce(a.df_start_pol,'-') startport,coalesce(a.df_end_pod,'-') endport, case when EXISTS (SELECT 1 FROM quotation_files qf WHERE qf.quotation_no = a.quotation_no) then 'Y' else 'N' end isFileAtta  "
					+ " ,coalesce(avt.completion_date, 'Not Yet Completed') AS completionDate,coalesce(bill_excess::int,0) dfExcTeus "
					+ " from df_quotation a "
					+ " join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=a.quotation_no "
					+ " left join quoteandinv qi on qi.quote_no= a.quotation_no "
					+ " left join mlo_master mlo on mlo.acct_head_code=a.customer "
					+ " left join (select * from generalinvoice_hdr gh1 where null_or_empty(gh1.inv_quotation)=false and gh1.invoice_no  not in (select qiv.gen_inv_no from quoteandinv qiv) and gh1.subject not like '%Excess%' ) gh on gh.inv_quotation =a.quotation_no "
					+ " left join (select * from generalinvoice_hdr gh3 where null_or_empty(gh3.inv_quotation)=false and gh3.invoice_no  not in (select qiv.gen_inv_no from quoteandinv qiv) and gh3.subject like '%Excess%' ) gh3 on gh3.inv_quotation =a.quotation_no "
					+ " left join generalinvoice_hdr gh2 on gh2.invoice_no = qi.gen_inv_no "
					+ " left join creditnote_hdr ch1 on (ch1.creditnote_invoice_no = gh.invoice_no or ch1.creditnote_invoice_no = gh3.invoice_no) "
					+ " left join debitnote_hdr dh1 on (dh1.debitnote_invoice_no = gh.invoice_no or dh1.debitnote_invoice_no = gh3.invoice_no) "
					+ " left join creditnote_hdr ch2 on ch2.creditnote_invoice_no = qi.gen_inv_no "
					+ " left join debitnote_hdr dh2 on  dh2.debitnote_invoice_no = qi.gen_inv_no "
					+ " left join employee_master em on em.emp_id = a.created_by "
					+ " left join employee_master em1 on em1.emp_id = a.approved_by "
					+ " left join employee_master em2 on em2.emp_id = a.modified_by "
					+ " left join employee_master em3 on em3.emp_id = a.modified_by  "
					+ " LEFT JOIN actual_voyage_time avt ON avt.voyage_no = a.df_voyage "
					+ " left join df_excess_jv_posted dejp on dejp.df_quot = a.quotation_no and null_or_empty(df_inv_number) = false "
					+ " where a.active='Y'   AND a.QUOTATION_NO=QPP.QUOTATION_NO  ";

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(a.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			
			if (!"".equals(quotationBean.getStatus()) && quotationBean.getStatus() != null) {
				if(quotationBean.getStatus().equalsIgnoreCase("Y")) {
				query = query + " AND (null_or_empty(is_df_draft) or is_df_draft in ('Y')) ";
				}else {
					query = query + " AND is_df_draft='N' ";
				}
			}
			
			if (!"".equals(sector) && sector != null) {
				query = query + " AND QPP.SECTOR in (" + sector + ")";
			}
			
			if (!"".equals(quotationBean.getVoyage()) && quotationBean.getVoyage() != null) {
//				query = query + " AND a.df_voyage = '" + quotationBean.getVoyage() + "' ";
				query = query + " AND a.df_voyage in (" + quotationBean.getVoyage() + ") ";
			}

//			if (!"".equals(pol) && pol != null) {
//				query = query + " AND QPP.POL='" + pol + "' ";
//			}
			
			if (!"".equals(pol) && pol != null) {
				query = query + " AND a.df_start_pol like '%" + pol + "%' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(customerCode) && customerCode != null) {
				query = query + " AND a.customer='" + customerCode + "' ";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			
			if (fromMonth != null && toMonth != null && !fromMonth.isEmpty() && !toMonth.isEmpty()) {

				int fMonth = Integer.parseInt(fromMonth);

				int tMonth = Integer.parseInt(toMonth);

				query += " AND (" +

						"TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						" )AND (TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						") ";

			} else {
				if (fromMonth != null && !fromMonth.isEmpty()) {

					int fMonth = Integer.parseInt(fromMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND "
							+ fMonth + " ) ";
				} else if (toMonth != null && !toMonth.isEmpty()) {

					int tMonth = Integer.parseInt(toMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + tMonth + " AND "
							+ tMonth + " )";
				}

			}

			if (fromYear != null && toYear != null && !fromYear.isEmpty() && !toYear.isEmpty()) {
				query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
						+ toYear + " )And (TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + fromYear + " AND " + toYear
						+ ") ";

			} else {
				if (fromYear != null && !fromYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
							+ fromYear + " ) ";
				} else if (toYear != null && !toYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + toYear + " AND "
							+ toYear + " )";
				}

			}
			
			if (userId.equals("E753") || userId.equals("E830") || userId.equals("E1416") || userId.equals("E1401")) {
				query = query + " and  a.df_service in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX') ";
			}

			query = query + " order by a.CREATED_DT desc";
			 System.out.println(query);
			lQuotationBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}

	@Override
	public List<DeadFreightQuotationBean> pendingExcess(DeadFreightQuotationBean quotationBean) {
		List<DeadFreightQuotationBean> lQuotationPendingExcessBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String customerCode = quotationBean.getCustomerCode();
			String sector = quotationBean.getSector();
			String fromMonth = quotationBean.getValidFromMonth();
	        String toMonth = quotationBean.getValidToMonth();
			String fromYear = quotationBean.getFromYear();
			String toYear = quotationBean.getToYear();
			
			String query = "select distinct gh.invoice_no dfInvoiceNo,ch1.creditnote_no cnNo,dh1.debitnote_no dbNo,null_or_empty(ch2.creditnote_no,'-') cnNoExc,null_or_empty(dh2.debitnote_no,'-') dbNoExc,qi.gen_inv_no as excessInvoiceNo,a.currency as currency,a.df_vessel vesselId,a.df_voyage voyage,to_char(a.df_sailing_date,'dd/mm/yyyy') sailingDate,"
					+ " case when a.option='1' then 'Multiple Port Pair' when a.option='2' then 'Round Trip' when a.option='3' then 'Legwise' end as option,"
					+ "df_service sectorName,a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,df_teus dfTeus,rate dfRate,a.remarks,qpp.pol,a.customer, "
					+ "  qpp.pod,case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end  validFrom,  "
					+ " case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill, "
					+ " mlo_name as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,old_df_quote refQuote  "
					+ " ,case when EXISTS (SELECT 1 FROM quotation_files qf WHERE qf.quotation_no = a.quotation_no) then 'Y' else 'N' end isFileAtta "
					+ " ,coalesce(avt.completion_date, 'Not Yet Completed') AS completionDate,coalesce(bill_excess::int,0) dfExcTeus "
					+ " from df_quotation a     join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=a.quotation_no " + " left join quoteandinv qi on qi.quote_no= a.quotation_no  "
					+ " left join mlo_master mlo on mlo.acct_head_code=a.customer " + " left join generalinvoice_hdr gh on gh.inv_quotation =a.quotation_no  "
					+ " left join creditnote_hdr ch1 on ch1.creditnote_invoice_no = gh.invoice_no left join debitnote_hdr dh1 on dh1.debitnote_invoice_no = gh.invoice_no left join creditnote_hdr ch2 on ch2.creditnote_invoice_no = qi.gen_inv_no left join debitnote_hdr dh2 on  dh2.debitnote_invoice_no = qi.gen_inv_no "
					+ " LEFT JOIN actual_voyage_time avt ON avt.voyage_no = a.df_voyage "
					+ " left join df_excess_jv_posted dejp on dejp.df_quot = a.quotation_no and null_or_empty(df_inv_number) = false "
					+ " where a.active='Y'   AND a.QUOTATION_NO=QPP.QUOTATION_NO ";

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(a.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			
			if (!"".equals(sector) && sector != null) {
				query = query + " AND QPP.SECTOR in (" + sector + ")";
			}
			
			if (!"".equals(quotationBean.getVoyage()) && quotationBean.getVoyage() != null) {
//				query = query + " AND a.df_voyage = '" + quotationBean.getVoyage() + "' ";
				query = query + " AND a.df_voyage in (" + quotationBean.getVoyage() + ") ";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(customerCode) && customerCode != null) {
				query = query + " AND a.customer='" + customerCode + "' ";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			
			if (fromMonth != null && toMonth != null && !fromMonth.isEmpty() && !toMonth.isEmpty()) {

				int fMonth = Integer.parseInt(fromMonth);

				int tMonth = Integer.parseInt(toMonth);

				query += " AND (" +

						"TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						" )AND (TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						") ";

			}  else {
				if (fromMonth != null && !fromMonth.isEmpty()) {

					int fMonth = Integer.parseInt(fromMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND "
							+ fMonth + " ) ";
				} else if (toMonth != null && !toMonth.isEmpty()) {

					int tMonth = Integer.parseInt(toMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + tMonth + " AND "
							+ tMonth + " )";
				}

			}

			if (fromYear != null && toYear != null && !fromYear.isEmpty() && !toYear.isEmpty()) {
				query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
						+ toYear + " )And (TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + fromYear + " AND " + toYear
						+ ") ";

			} else {
				if (fromYear != null && !fromYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
							+ fromYear + " ) ";
				} else if (toYear != null && !toYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + toYear + " AND "
							+ toYear + " )";
				}

			}
			
			if (userId.equals("E753") || userId.equals("E830") || userId.equals("E1416") || userId.equals("E1401")) {
				query = query + " and  a.df_service in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX') ";
			}

			query = query + "and qi.gen_inv_no IS NULL";

			query = query + " order by a.CREATED_DT desc";

			System.out.println(query);

			lQuotationPendingExcessBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationPendingExcessBean;

	}

	@Override
	public List<DeadFreightQuotationBean> excessBuild(DeadFreightQuotationBean quotationBean) {
		List<DeadFreightQuotationBean> lQuotationExcessBuildBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String customerCode = quotationBean.getCustomerCode();
			String sector = quotationBean.getSector();
			String fromMonth = quotationBean.getValidFromMonth();
	        String toMonth = quotationBean.getValidToMonth();
			String fromYear = quotationBean.getFromYear();
			String toYear = quotationBean.getToYear();
			
			String query = "select distinct gh.invoice_no dfInvoiceNo,null_or_empty(ch1.creditnote_no,'-') cnNo,null_or_empty(dh1.debitnote_no,'-') dbNo,null_or_empty(ch2.creditnote_no,'-') cnNoExc,null_or_empty(dh2.debitnote_no,'-') dbNoExc,qi.gen_inv_no as excessInvoiceNo,a.df_vessel vesselId,a.df_voyage voyage,to_char(a.df_sailing_date,'dd/mm/yyyy') sailingDate,"
					+ " case when a.option='1' then 'Multiple Port Pair' when a.option='2' then 'Round Trip' when a.option='3' then 'Legwise' end as option,"
					+ "df_service sectorName,a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,df_teus dfTeus,rate dfRate,a.remarks,qpp.pol,a.customer, "
					+ "  qpp.pod,case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end  validFrom,  "
					+ " case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill, "
					+ " mlo_name as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,old_df_quote refQuote  "
					+ " ,case when EXISTS (SELECT 1 FROM quotation_files qf WHERE qf.quotation_no = a.quotation_no) then 'Y' else 'N' end isFileAtta "
					+ " ,coalesce(avt.completion_date, 'Not Yet Completed') AS completionDate ,coalesce(bill_excess::int,0) dfExcTeus "
					+ " from df_quotation a     join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=a.quotation_no " + " left join quoteandinv qi on qi.quote_no= a.quotation_no  "
					+ " left join mlo_master mlo on mlo.acct_head_code=a.customer " + " left join generalinvoice_hdr gh on gh.inv_quotation =a.quotation_no  "
					+ " left join creditnote_hdr ch1 on ch1.creditnote_invoice_no = gh.invoice_no left join debitnote_hdr dh1 on dh1.debitnote_invoice_no = gh.invoice_no left join creditnote_hdr ch2 on ch2.creditnote_invoice_no = qi.gen_inv_no left join debitnote_hdr dh2 on  dh2.debitnote_invoice_no = qi.gen_inv_no "
					+ " LEFT JOIN actual_voyage_time avt ON avt.voyage_no = a.df_voyage "
					+ " left join df_excess_jv_posted dejp on dejp.df_quot = a.quotation_no and null_or_empty(df_inv_number) = false "
					+ " where a.active='Y'   AND a.QUOTATION_NO=QPP.QUOTATION_NO ";

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(a.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			
			if (!"".equals(sector) && sector != null) {
				query = query + " AND QPP.SECTOR in (" + sector + ")";
			}
			
			if (!"".equals(quotationBean.getVoyage()) && quotationBean.getVoyage() != null) {
//				query = query + " AND a.df_voyage = '" + quotationBean.getVoyage() + "' ";
				query = query + " AND a.df_voyage in (" + quotationBean.getVoyage() + ") ";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(customerCode) && customerCode != null) {
				query = query + " AND a.customer='" + customerCode + "' ";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			
			if (fromMonth != null && toMonth != null && !fromMonth.isEmpty() && !toMonth.isEmpty()) {

				int fMonth = Integer.parseInt(fromMonth);

				int tMonth = Integer.parseInt(toMonth);

				query += " AND (" +

						"TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						" )AND (TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						") ";

			}  else {
				if (fromMonth != null && !fromMonth.isEmpty()) {

					int fMonth = Integer.parseInt(fromMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND "
							+ fMonth + " ) ";
				} else if (toMonth != null && !toMonth.isEmpty()) {

					int tMonth = Integer.parseInt(toMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + tMonth + " AND "
							+ tMonth + " )";
				}

			}

			if (fromYear != null && toYear != null && !fromYear.isEmpty() && !toYear.isEmpty()) {
				query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
						+ toYear + " )And (TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + fromYear + " AND " + toYear
						+ ") ";

			} else {
				if (fromYear != null && !fromYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
							+ fromYear + " ) ";
				} else if (toYear != null && !toYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + toYear + " AND "
							+ toYear + " )";
				}

			}
			
			if (userId.equals("E753") || userId.equals("E830") || userId.equals("E1416") || userId.equals("E1401")) {
				query = query + " and  a.df_service in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX') ";
			}

			query = query + "and qi.gen_inv_no IS NOT NULL";

			query = query + " order by a.CREATED_DT desc";

			System.out.println(query);

			lQuotationExcessBuildBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationExcessBuildBean;

	}

	@Override
	public List<DeadFreightQuotationBean> inActive(DeadFreightQuotationBean quotationBean) {
		List<DeadFreightQuotationBean> lQuotationInactiveQuotesBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String customerCode = quotationBean.getCustomerCode();
			String sector = quotationBean.getSector();
			String fromMonth = quotationBean.getValidFromMonth();
	        String toMonth = quotationBean.getValidToMonth();
			String fromYear = quotationBean.getFromYear();
			String toYear = quotationBean.getToYear();
			
			String query = "select distinct gh.invoice_no dfInvoiceNo,null_or_empty(ch1.creditnote_no,'-') cnNo,null_or_empty(dh1.debitnote_no,'-') dbNo,null_or_empty(ch2.creditnote_no,'-') cnNoExc,null_or_empty(dh2.debitnote_no,'-') dbNoExc,qi.gen_inv_no as excessInvoiceNo,a.df_vessel vesselId,a.df_voyage voyage,to_char(a.df_sailing_date,'dd/mm/yyyy') sailingDate,"
					+ " case when a.option='1' then 'Multiple Port Pair' when a.option='2' then 'Round Trip' when a.option='3' then 'Legwise' end as option,"
					+ "df_service sectorName,a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,df_teus dfTeus,rate dfRate,a.remarks,qpp.pol,a.customer, "
					+ "  qpp.pod,case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end  validFrom,  "
					+ " case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill, "
					+ " mlo_name as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='N' then 'Draft' else 'Draft' end isDraft,old_df_quote refQuote  "
					+ " ,case when EXISTS (SELECT 1 FROM quotation_files qf WHERE qf.quotation_no = a.quotation_no) then 'Y' else 'N' end isFileAtta "
					+ " ,coalesce(avt.completion_date, 'Not Yet Completed') AS completionDate,coalesce(bill_excess::int,0) dfExcTeus "
					+ " from df_quotation a     join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=a.quotation_no " + " left join quoteandinv qi on qi.quote_no= a.quotation_no  "
					+ " left join mlo_master mlo on mlo.acct_head_code=a.customer " + " left join generalinvoice_hdr gh on gh.inv_quotation =a.quotation_no  "
					+ " left join creditnote_hdr ch1 on ch1.creditnote_invoice_no = gh.invoice_no left join debitnote_hdr dh1 on dh1.debitnote_invoice_no = gh.invoice_no left join creditnote_hdr ch2 on ch2.creditnote_invoice_no = qi.gen_inv_no left join debitnote_hdr dh2 on  dh2.debitnote_invoice_no = qi.gen_inv_no "
					+ " LEFT JOIN actual_voyage_time avt ON avt.voyage_no = a.df_voyage "
					+ " left join df_excess_jv_posted dejp on dejp.df_quot = a.quotation_no and null_or_empty(df_inv_number) = false "
					+ " where a.active='N'   AND a.QUOTATION_NO=QPP.QUOTATION_NO ";

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(a.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			
			if (!"".equals(sector) && sector != null) {
				query = query + " AND QPP.SECTOR in (" + sector + ")";
			}
			
			if (!"".equals(quotationBean.getVoyage()) && quotationBean.getVoyage() != null) {
//				query = query + " AND a.df_voyage = '" + quotationBean.getVoyage() + "' ";
				query = query + " AND a.df_voyage in (" + quotationBean.getVoyage() + ") ";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(customerCode) && customerCode != null) {
				query = query + " AND a.customer='" + customerCode + "' ";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			
			if (fromMonth != null && toMonth != null && !fromMonth.isEmpty() && !toMonth.isEmpty()) {

				int fMonth = Integer.parseInt(fromMonth);

				int tMonth = Integer.parseInt(toMonth);

				query += " AND (" +

						"TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						" )AND (TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + fMonth + " AND " + tMonth +

						") ";

			}  else {
				if (fromMonth != null && !fromMonth.isEmpty()) {

					int fMonth = Integer.parseInt(fromMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'MM')::int BETWEEN " + fMonth + " AND "
							+ fMonth + " ) ";
				} else if (toMonth != null && !toMonth.isEmpty()) {

					int tMonth = Integer.parseInt(toMonth);

					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'MM')::int BETWEEN " + tMonth + " AND "
							+ tMonth + " )";
				}

			}

			if (fromYear != null && toYear != null && !fromYear.isEmpty() && !toYear.isEmpty()) {
				query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
						+ toYear + " )And (TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + fromYear + " AND " + toYear
						+ ") ";

			} else {
				if (fromYear != null && !fromYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_FROM, 'YYYY')::int BETWEEN " + fromYear + " AND "
							+ fromYear + " ) ";
				} else if (toYear != null && !toYear.isEmpty()) {
					query = query + " AND (" + " TO_CHAR(QPP.VALID_TILL, 'YYYY')::int BETWEEN " + toYear + " AND "
							+ toYear + " )";
				}

			}

			if (userId.equals("E753") || userId.equals("E830") || userId.equals("E1416") || userId.equals("E1401")) {
				query = query + " and  a.df_service in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX') ";
			}

			query = query + " order by a.CREATED_DT desc";
			System.out.println(query);
			lQuotationInactiveQuotesBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in searchTransQuot", e);
		}

		return lQuotationInactiveQuotesBean;
	}

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (DataAccessException sqle) {
			sqle.printStackTrace();
			// LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	@Override
	public DeadFreightQuotationResultBean saveQuotationHeader(DeadFreightQuotationBean lQuotationBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = generateQuotationNo();
		DeadFreightQuotationResultBean rsBean = new DeadFreightQuotationResultBean();
		List<DeadFreightQuotationBean> list = new ArrayList<>();
		int rowno = 0;
		try {
			String userId = userDetails.getUserId();

			String remarks = lQuotationBean.getRemarks();
			String dfrate = lQuotationBean.getDfRate();
			String dfteus = lQuotationBean.getDfTeus();
			String mtrate = lQuotationBean.getMtRate();
			String mtteus = lQuotationBean.getMtTeus();
			String ptrteus = lQuotationBean.getPtrTeus();
			String dfweight = lQuotationBean.getDfWeight();
			String dfamount = lQuotationBean.getDfAmount();
			String operator = lQuotationBean.getOperatorCode();
			String customer = lQuotationBean.getCustomer();
			String DFType = lQuotationBean.getDftype();
			String BAF = lQuotationBean.getBaf();
			String BAFdetail = lQuotationBean.getBafDetails();
			String option = lQuotationBean.getOption();

			/*
			 * List polName = lQuotationBean.getPolhdr(); List podName =
			 * lQuotationBean.getPodhdr();
			 */
			String type = lQuotationBean.getType();
			String pol = "";
			String pod = "";

			Boolean flag = true;
			Boolean voyageCheck = true;

			/*
			 * flag = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.
			 * CHECK_DETAILS, Boolean.class, lQuotationBean.getRemarks(),
			 * lQuotationBean.getDfRate(), lQuotationBean.getDfTeus(),
			 * lQuotationBean.getMtRate(), lQuotationBean.getMtTeus(),
			 * lQuotationBean.getDfWeight(), lQuotationBean.getDfAmount(),
			 * lQuotationBean.getCustomer(), lQuotationBean.getOption(),
			 * lQuotationBean.getType(), lQuotationBean.getVoyage());
			 */
			String[] quotpol = lQuotationBean.getPol().split("-");
			
			int count = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.checkDate,new Object[] {lQuotationBean.getVoyage(),lQuotationBean.getSailingDate(),lQuotationBean.getVoyage(),quotpol[1],quotpol[0],lQuotationBean.getSailingDate()} , Integer.class);
			
			if (count != 0) {

				flag = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.CHECK_DETAILS, Boolean.class,
						lQuotationBean.getCustomer(), lQuotationBean.getVoyage());

				if (flag == true) {

					boolean splcount = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.CHECK_DETAILS_SPL, Boolean.class,
							lQuotationBean.getCustomer(), lQuotationBean.getVoyage());
					
					if(!splcount && lQuotationBean.isSplQuote() == true) {
						flag = false;
					} else if(splcount && !lQuotationBean.isSplQuote()) {
						flag = false;
					} else {
						ArrayList chargesDetails = lQuotationBean.getChargesDetails();

						HashMap objchargesDetails = (HashMap) chargesDetails.get(0);

						for (int j = 0; j < objchargesDetails.size(); j++) {

							flag = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.CHECK_DETAILS1,
									Boolean.class, lQuotationBean.getCustomer(), lQuotationBean.getVoyage(),
									objchargesDetails.get("pol"), objchargesDetails.get("pod"),
									objchargesDetails.get("sector"));
							if (flag == true) {
								break;
							} else {
								flag = false;
							}
						}
					}
				}
			
			
//			ArrayList chargesDetails = lQuotationBean.getChargesDetails();
//
//			for(int x=0;x<chargesDetails.size();x++) {
//			HashMap objchargesDetails = (HashMap) chargesDetails.get(x);
//			rowno = rowno + 1;
//			for (int j = 0; j < objchargesDetails.size(); j++) {
//
//				int voyCount = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.Check_Voyage,new Object[] {lQuotationBean.getVoyage(),objchargesDetails.get("sector")} ,Integer.class );
//				
//				if(voyCount == 0) {
//					voyageCheck = false;
//					break;
//				}
//			}
//			}
			
//			if (flag == false && voyageCheck){
			if (flag == false){
				
				ArrayList chargesDetails = lQuotationBean.getChargesDetails();
				
				if(lQuotationBean.getOldQuotationNo() != null && !lQuotationBean.getOldQuotationNo().isEmpty()) {
					lQuotationBean.setIsDraft("Y");
					

					System.out.println("Thread");
					List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
					try {
						fileList = jdbcTemplate.query(DeadFreightQuotationQueryUtil.getFileList, new Object[] { lQuotationBean.getOldQuotationNo() }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

						for (PurchaseInvoiceListBean objFileList : fileList) {

							String originalPath = server + "/" + lQuotationBean.getOldQuotationNo();
							String DestinationPath = local + "/" + quotationNo;

							File checkfile1 = new File(DestinationPath);
							if (!checkfile1.exists())
								checkfile1.mkdir();

							int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
							System.out.println("fileCheck :" + fileCheck);

							if (fileCheck == 1) {
								File original = new File(originalPath + "/" + objFileList.getFilename());
								File destination = new File(DestinationPath + "/" + objFileList.getFilename());

								com.google.common.io.Files.copy(original, destination);
								jdbcTemplate.update(DeadFreightQuotationQueryUtil.INSERT_FILES, new Object[] { quotationNo, objFileList.getFilename(), DestinationPath });
							}
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					
				}
				
				if(!chargesDetails.isEmpty()) {
					
					if (lQuotationBean.getIsDraft().equalsIgnoreCase("Y")) {
						jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationQueryDraft,
								new Object[] { quotationNo, checkDoubleData(lQuotationBean.getDfAmount()), dfteus,
										dfrate, remarks, userId, "Y", operator, customer, DFType, BAF, BAFdetail, type,
										option, dfweight, mtrate, mtteus, lQuotationBean.getPayerCode(),
										lQuotationBean.getCurrency(), lQuotationBean.isAutoInvoice(),
										lQuotationBean.getService(), lQuotationBean.getVesselId(),
										lQuotationBean.getVoyage(), lQuotationBean.getSailingDate(),
										lQuotationBean.getPol(), lQuotationBean.getOldQuotationNo(),
										lQuotationBean.getIsDraft(), ptrteus,userId,lQuotationBean.getPod(),lQuotationBean.isSplQuote() == true ? 'Y':'N' });
					} else {
						jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationQuery,
								new Object[] { quotationNo, checkDoubleData(lQuotationBean.getDfAmount()), dfteus,
										dfrate, remarks, userId, "Y", operator, customer, DFType, BAF, BAFdetail, type,
										option, dfweight, mtrate, mtteus, lQuotationBean.getPayerCode(),
										lQuotationBean.getCurrency(), lQuotationBean.isAutoInvoice(),
										lQuotationBean.getService(), lQuotationBean.getVesselId(),
										lQuotationBean.getVoyage(), lQuotationBean.getSailingDate(),
										lQuotationBean.getPol(), lQuotationBean.getOldQuotationNo(),
										lQuotationBean.getIsDraft(), ptrteus,userId,lQuotationBean.getPod(),lQuotationBean.isSplQuote() == true ? 'Y':'N' });
					}

				/*
				 * for (int i = 0; i < polName.size(); i++) { polName.get(i);
				 * pol = polName.get(i).toString();
				 * jdbcTemplate.update(DeadFreightQuotationQueryUtil.save_pol,
				 * new Object[] { polName.get(i),quotationNo }); }
				 * 
				 * 
				 * 
				 * for (int i = 0; i < podName.size(); i++) { podName.get(i);
				 * pod = podName.get(i).toString();
				 * jdbcTemplate.update(DeadFreightQuotationQueryUtil.save_pod,
				 * new Object[] { podName.get(i),quotationNo }); }
				 */

				saveQuotationPortPair(lQuotationBean, quotationNo);
				if(lQuotationBean.getOldQuotationNo() != null && lQuotationBean.getOldQuotationNo().startsWith("DFP")) {
					jdbcTemplate.update(DeadFreightQuotationQueryUtil.updateProvision,userDetails.getUserId(),lQuotationBean.getOldQuotationNo());
				}
				UserLog userLog = userlogDao.userLogForInsert(lQuotationBean, quotationNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(lQuotationBean, userLog, null);
				lQuotationBean.setQuotationNo(quotationNo);
				rsBean.setSuccess(true);
				}else {
					rsBean.setMessage("Please provide Valid From and Valid Till in detail part!");
					rsBean.setSuccess(false);
				}

			} else {
				if(flag) {
				rsBean.setMessage("Data Already Exists!");
				rsBean.setSuccess(false);
				}
//				else if (!voyageCheck) {
//					rsBean.setMessage("Provided Voyage doesn't matches with the sector provided in the row "+ rowno +" under the Detail part..!");
//					rsBean.setSuccess(false);					
//				}
				
			}
			} else {
				rsBean.setMessage("Sailing date should be between Start and End date of the Voyage!");
				rsBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rsBean.setSuccess(false);
			rsBean.setMessage("Please contact support!");
			throw e;
		}
		list.add(lQuotationBean);
		rsBean.setlQuotationBean(list);
		return rsBean;
	}
	
	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			File directory = new File(originalPath);
			String[] flist = directory.list();
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}
			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public DeadFreightQuotationResultBean updateQuotationHeader(boolean isUpdate, DeadFreightQuotationBean lQuotationBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = lQuotationBean.getQuotationNo();
		List<DeadFreightQuotationBean> list = new ArrayList<>();
		DeadFreightQuotationResultBean bean = new DeadFreightQuotationResultBean();
		Boolean voyageCheck = true;
		int rowno = 0;
		try {
			List<DeadFreightQuotationBean> old = editQuotationSummary(quotationNo);
			String userId = userDetails.getUserId();
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String[] quotpol = lQuotationBean.getPol().split("-");
            int count = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.checkDate,new Object[] {lQuotationBean.getVoyage(),lQuotationBean.getSailingDate(),lQuotationBean.getVoyage(),quotpol[1],quotpol[0],lQuotationBean.getSailingDate()} , Integer.class);
			
			if(count != 0) {
				
			
			String remarks = lQuotationBean.getRemarks();
			String dfrate = lQuotationBean.getDfRate();
			String dfteus = lQuotationBean.getDfTeus();
			String mtrate = lQuotationBean.getMtRate();
			String mtteus = lQuotationBean.getMtTeus();
			String ptrteus = lQuotationBean.getPtrTeus();
			String dfweight = lQuotationBean.getDfWeight();
			String dfamount = lQuotationBean.getDfAmount();
			String operator = lQuotationBean.getOperatorCode();
			String customer = lQuotationBean.getCustomer();
			String DFType = lQuotationBean.getDftype();
			String BAF = lQuotationBean.getBaf();
			String BAFdetail = lQuotationBean.getBafDetails();
			/*
			 * List polName = lQuotationBean.getPolhdr(); List podName =
			 * lQuotationBean.getPodhdr();
			 */
			String type = lQuotationBean.getType();
			String option = lQuotationBean.getOption();
			
			// If Approve button clicked, then only check the quotation is on hold or not
			if(isUpdate == false) {
				
				// 1. Check if the quotation with particular QuoationNo is on hold or not
				// 2. If it is on hold, then don't approve
				// 3. If it is not on hold, then approve 
				
				boolean isQuotationHolded = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.get_is_quotation_holded, new Object[] {lQuotationBean.getQuotationNo()}, Boolean.class);
				if(isQuotationHolded) {
					lQuotationBean.setIsDraft("Y");
				}
			}
			
			ArrayList chargesDetails = lQuotationBean.getChargesDetails();
			
//			for (int x = 0; x < chargesDetails.size(); x++) {
//				HashMap objchargesDetails = (HashMap) chargesDetails.get(x);
//				rowno = rowno + 1;
//				for (int j = 0; j < objchargesDetails.size(); j++) {
//
//					int voyCount = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.Check_Voyage,new Object[] { lQuotationBean.getVoyage(), objchargesDetails.get("sector") },Integer.class);
//					
//					if (voyCount == 0) {
//						voyageCheck = false;
//						break;
//					}
//
//				}
//			}
//			if(!chargesDetails.isEmpty() && voyageCheck) {
			if(!chargesDetails.isEmpty()) {

				if (lQuotationBean.getIsDraft().equalsIgnoreCase("Y")) {
					jdbcTemplate.update(DeadFreightQuotationQueryUtil.updateQuotationQuery,
							new Object[] { checkDoubleData(lQuotationBean.getDfAmount()), dfteus, dfrate, remarks,
									userId, operator, customer, DFType, BAF, BAFdetail, type, option, dfweight, mtrate,
									mtteus, lQuotationBean.getPayerCode(), lQuotationBean.getCurrency(),
									lQuotationBean.isAutoInvoice(), lQuotationBean.getService(),
									lQuotationBean.getVesselId(), lQuotationBean.getVoyage(),
									lQuotationBean.getSailingDate(), lQuotationBean.getPol(),
									lQuotationBean.getIsDraft(), ptrteus,lQuotationBean.getPod(),lQuotationBean.isSplQuote() == true ? 'Y':'N', quotationNo });
				} else {
					jdbcTemplate.update(DeadFreightQuotationQueryUtil.approveQuotationQuery,
							new Object[] { checkDoubleData(lQuotationBean.getDfAmount()), dfteus, dfrate, remarks,
									userId, operator, customer, DFType, BAF, BAFdetail, type, option, dfweight, mtrate,
									mtteus, lQuotationBean.getPayerCode(), lQuotationBean.getCurrency(),
									lQuotationBean.isAutoInvoice(), lQuotationBean.getService(),
									lQuotationBean.getVesselId(), lQuotationBean.getVoyage(),
									lQuotationBean.getSailingDate(), lQuotationBean.getPol(),
									lQuotationBean.getIsDraft(), ptrteus,userId,lQuotationBean.getPod(),lQuotationBean.isSplQuote() == true ? 'Y':'N', quotationNo });
				}

			/*
			 * jdbcTemplate.update(DeadFreightQuotationQueryUtil.delete_pol,
			 * quotationNo); for (int i = 0; i < polName.size(); i++) {
			 * polName.get(i);
			 * jdbcTemplate.update(DeadFreightQuotationQueryUtil.save_pol, new
			 * Object[] { polName.get(i),quotationNo }); }
			 * 
			 * 
			 * jdbcTemplate.update(DeadFreightQuotationQueryUtil.delete_pod,
			 * quotationNo); for (int i = 0; i < podName.size(); i++) {
			 * podName.get(i);
			 * jdbcTemplate.update(DeadFreightQuotationQueryUtil.save_pod, new
			 * Object[] { podName.get(i),quotationNo }); }
			 */

			jdbcTemplate.update(DeadFreightQuotationQueryUtil.deleteCharges, new Object[] { quotationNo });

			jdbcTemplate.update(DeadFreightQuotationQueryUtil.deleteWeights, new Object[] { quotationNo });
			
			// Before deleting the existing port pair details, we have to get hold release information
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.hold_release_information, new Object[] { quotationNo });
			
			lQuotationBean.setHoldBy(String.valueOf(rows.get(0).get("hold_by")));
			lQuotationBean.setHoldDate(String.valueOf(rows.get(0).get("hold_date")));
			lQuotationBean.setReleaseBy(String.valueOf(rows.get(0).get("released_by")));
			lQuotationBean.setReleaseDate(String.valueOf(rows.get(0).get("released_date")));
			
			jdbcTemplate.update(DeadFreightQuotationQueryUtil.deletePortPair, new Object[] { quotationNo });
			saveQuotationPortPair(lQuotationBean, quotationNo);
			
			
			try {
				
				String filepath = local + "/" + quotationNo;
				List filelist = lQuotationBean.getDelfiles();
				File checkfile = new File(filepath);
				// Step 2: If directory exists, remove all files inside it
				File[] files = checkfile.listFiles();
				if (files != null) {
					for (int i = 0; i < filelist.size(); i++) {

						HashMap filelistdett = (HashMap) filelist.get(i);
						for (File filedel : files) {
							if (filedel.isFile() && ((String) filelistdett.get("filename")).equalsIgnoreCase(filedel.getName())) {
								filedel.delete(); // Deletes each file
								jdbcTemplate.update(DeadFreightQuotationQueryUtil.deletefiles, new Object[] { quotationNo,filedel.getName() });
							}
						}
						System.out.println("Old files deleted.");

					}
				}
			} catch (Exception ae) {
				
			}

			UserLog userLog = userlogDao.userLogForUpdate(old.get(0), lQuotationBean, quotationNo, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(old.get(0), lQuotationBean, userLog, null);

			lQuotationBean.setQuotationNo(quotationNo);
			//lQuotationBean.setSuccess(true);
			bean.setSuccess(true);
			}else {
				if(chargesDetails.isEmpty()) {
				bean.setMessage("Please provide Valid From and Valid Till in detail part!");
				bean.setSuccess(false);
				}
//				else if(!voyageCheck) {
//					bean.setMessage("Provided Voyage doesn't matches with the sector provided in the row "+ rowno +" under the Detail part..!");
//					bean.setSuccess(false);	
//				}
			}
			
			} else {				
				//bean.setSuccess(false);
				bean.setMessage("Sailing date should be between Start and End date of the Voyage!");
			}

		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
			throw e;
		}
		list.add(lQuotationBean);
		bean.setlQuotationBean(list);
		
		return bean;
	}

	@SuppressWarnings("unchecked")
	public void saveQuotationPortPair(DeadFreightQuotationBean lQuotationBean, String quotationNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			ArrayList chargesDetails = lQuotationBean.getChargesDetails();

			for (int j = 0; j < chargesDetails.size(); j++) {
				int k = j;
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
				ArrayList handsonDataweight = (ArrayList) objchargesDetails.get("handsonweight");
				boolean flag = insertQuotationCharges(quotationNo, k + 1, handsonData, 1);
				if(lQuotationBean.getOldQuotationNo() != null && !lQuotationBean.getOldQuotationNo().startsWith("DFP")) {
				boolean flagweight = insertQuotationWeights(quotationNo, k + 1, handsonDataweight, 1);
				
				objchargesDetails.put("holdrelease", false);
				objchargesDetails.put("holdBy", "");
				objchargesDetails.put("holdDate", "");
				lQuotationBean.setHoldBy("");
				lQuotationBean.setHoldDate("");
				lQuotationBean.setReleaseBy("");
				lQuotationBean.setReleaseDate("");
				
				}
				
				// if (flag) {

				insertQuotationPortPair(lQuotationBean, objchargesDetails, quotationNo, k + 1);
				// }

			}
			UserLog userLog = userlogDao.userLogForInsert(lQuotationBean, quotationNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(lQuotationBean, userLog, null);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void insertQuotationPortPair(DeadFreightQuotationBean lQuotationBean, HashMap quotationDetail, String quotationNo, int qppId) throws Exception {
		try {
			int n = 0;
			
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if(lQuotationBean.getHoldBy() != null && !(lQuotationBean.getHoldBy().equals("null")) && !lQuotationBean.getHoldBy().isEmpty()) {
				n = jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationPortPairHold,
					new Object[] { qppId, quotationNo, String.valueOf(quotationDetail.get("pol")), String.valueOf(quotationDetail.get("pod")),
							String.valueOf(quotationDetail.get("sector")), String.valueOf(quotationDetail.get("subValidfroms")), String.valueOf(quotationDetail.get("subValidTos")),
							String.valueOf(quotationDetail.get("premarks")), quotationDetail.get("holdrelease")==null?false: quotationDetail.get("holdrelease"), lQuotationBean.getHoldBy(), lQuotationBean.getHoldDate() , String.valueOf(quotationDetail.get("dftues"))  });
			} else if(lQuotationBean.getReleaseBy() != null && !(lQuotationBean.getReleaseBy().equals("null")) && !lQuotationBean.getReleaseBy().isEmpty()){
				n = jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationPortPairRelease,
						new Object[] { qppId, quotationNo, String.valueOf(quotationDetail.get("pol")), String.valueOf(quotationDetail.get("pod")),
								String.valueOf(quotationDetail.get("sector")), String.valueOf(quotationDetail.get("subValidfroms")), String.valueOf(quotationDetail.get("subValidTos")),
								String.valueOf(quotationDetail.get("premarks")), quotationDetail.get("holdrelease")==null?false: quotationDetail.get("holdrelease"), lQuotationBean.getReleaseBy(), lQuotationBean.getReleaseDate(),String.valueOf(quotationDetail.get("dftues"))  });
			} else {
				n = jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationPortPair(qppId, quotationNo, String.valueOf(quotationDetail.get("pol")), String.valueOf(quotationDetail.get("pod")),
								String.valueOf(quotationDetail.get("sector")), String.valueOf(quotationDetail.get("subValidfroms")), String.valueOf(quotationDetail.get("subValidTos")),
								String.valueOf(quotationDetail.get("premarks")), quotationDetail.get("holdrelease")==null?false: quotationDetail.get("holdrelease"),String.valueOf(quotationDetail.get("holdBy")), String.valueOf(quotationDetail.get("holdDate")), String.valueOf(quotationDetail.get("dftues"))));
			}
			System.out.println("Row s affected : " + n);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);

				if (surName != null && !surchargeCode.isEmpty()) {

					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")));
					double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")));
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")));
					double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0) || (quantityValue_D40 != 0.0)
							|| (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0) || (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0)
							|| (quantityValue_R40 != 0.0) || (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0)) {

						flag = true;

						jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationChargesQuery,
								new Object[] { quotationNumber, qppId, surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40,
										quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
										quantityValue_RI40 });

					}

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	private boolean insertQuotationWeights(String quotationNumber, int qppId, ArrayList handsonDataweight, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (int i = 0; i < handsonDataweight.size(); i++) {

				HashMap handMap = (HashMap) handsonDataweight.get(i);

				surName = (String) handMap.get("Type");
				// surchargeCode = findSurchargeCode(surName);

				if (surName != null) {

					double weight = checkDoubleData(String.valueOf(handMap.get("weight")));

					/* if (weight!=0.0) { */

					flag = true;

					jdbcTemplate.update(DeadFreightQuotationQueryUtil.insertQuotationWeightsQuery, new Object[] { quotationNumber, qppId, surName, weight });

					/* } */

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	public double checkDoubleData(String value) {
		double val = 0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	@Override
	public List<DeadFreightQuotationBean> editQuotationSummary(String quotation) {
		List<DeadFreightQuotationBean> list = new ArrayList<>();
		List<DeadFreightQuotationBeanFile> lBean = new ArrayList<>();
		DeadFreightQuotationBean lQuotationBean = new DeadFreightQuotationBean();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.fetchQuotHeader, new Object[] { quotation });

			List<String> pol = null;
			List<String> pod = null;

			for (Map row : rows) {

				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setRemarks(checkData((String) row.get("REMARKS")));
				lQuotationBean.setDfTeus(checkData((String) row.get("df_teus")));
				lQuotationBean.setDfWeight(checkData((String) row.get("dfweight")));
				lQuotationBean.setDfRate(checkData((String) row.get("RATE")));
				lQuotationBean.setCurrency(checkData((String) row.get("currency")));
				lQuotationBean.setDfAmount(checkData(String.valueOf(row.get("df_amount"))));
				lQuotationBean.setOperatorCode(checkData((String) row.get("slot_operator")));
				lQuotationBean.setMloName(checkData((String) row.get("mlo_short_name")));
				lQuotationBean.setCustomer(checkData((String) row.get("customer")));
				lQuotationBean.setCustomerName(checkData((String) row.get("customerName")));
				lQuotationBean.setDftype(checkData((String) row.get("dftype")));
				lQuotationBean.setBaf(checkData((String) row.get("baf")));
				lQuotationBean.setBafDetails(checkData((String) row.get("bafDetails")));
				lQuotationBean.setType(checkData((String) row.get("type")));
				lQuotationBean.setOption(checkData((String) row.get("option")));
				lQuotationBean.setMtRate(checkData((String) row.get("mt_rate")));
				lQuotationBean.setMtTeus(checkData((String) row.get("mt_teus")));
				lQuotationBean.setPtrTeus(checkData((String) row.get("ptr_teus")));
				lQuotationBean.setService(checkData((String) row.get("service")));
				lQuotationBean.setPayerCode(checkData((String) row.get("df_payer_code")));
				lQuotationBean.setPayername(checkData((String) row.get("payer_name")));
				lQuotationBean.setAutoInvoice((boolean) row.get("auto_invoice"));
				lQuotationBean.setVesselId(checkData((String) row.get("df_vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("df_voyage")));
				lQuotationBean.setSailingDate(checkData((String) row.get("df_sailing_date")));
				lQuotationBean.setPol(checkData((String) row.get("df_start_pol")));
				lQuotationBean.setIsDraft(checkData((String) row.get("isDraft")));
				lQuotationBean.setPod(checkData((String) row.get("df_end_pod")));
				lQuotationBean.setSplQuote((boolean) row.get("splquote"));
			}

			/*
			 * pol =
			 * jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.get_pol,
			 * new Object[] { quotation }, String.class);
			 * 
			 * pod =
			 * jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.get_pod,
			 * new Object[] { quotation }, String.class);
			 * lQuotationBean.setPolhdr(pol); lQuotationBean.setPodhdr(pod);
			 */

			lBean = jdbcTemplate.query(DeadFreightQuotationQueryUtil.list1, new BeanPropertyRowMapper<>(DeadFreightQuotationBeanFile.class), quotation);
			lQuotationBean.setlBean(lBean);
//			lQuotationBean.setFiles(fetchFileName(quotation));
			lQuotationBean.setFilePath(server + "/" + quotation);

			editQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	private List<QuotationFileBean> fetchFileName(String quotationNo) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/" + quotationNo;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath("/MARSALINER/" + filepath);
						bean.setQuotation(quotationNo);
						quotCharges.add(bean);

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	public String checkData(String value) {
		value = value == null || value.equals("null") || value.isEmpty() ? "" : value;
		return value;
	}

	public void editQuotationDetails(String quotation, DeadFreightQuotationBean bean) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<DeadFreightQuotationBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.fetchPortPairView, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				DeadFreightQuotationBean lQuotationBean = new DeadFreightQuotationBean();
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData(String.valueOf(row.get("pod"))));
				lQuotationBean.setPol(checkData(String.valueOf(row.get("pol"))));
				lQuotationBean.setValidFrom(checkData(String.valueOf(row.get("validfrom"))));
				lQuotationBean.setValidTill(checkData(String.valueOf(row.get("validtill"))));
				lQuotationBean.setSectorCode(checkData(String.valueOf(row.get("sector"))));
				lQuotationBean.setPremarks(checkData(String.valueOf(row.get("remarks"))));
				lQuotationBean.setExvol(checkData(String.valueOf(row.get("ex_vol"))));
				lQuotationBean.setDftues(checkData(String.valueOf(row.get("dftues"))));
				lQuotationBean.setHoldrelease( (boolean) row.get("holdrelease"));
				lQuotationBean.setHoldBy(row.get("hold_by").toString());
				lQuotationBean.setHoldDate(row.get("hold_date").toString());
				List portList = getServicePort(lQuotationBean.getSectorCode());
				lQuotationBean.setPortList(portList);
				ArrayList hanson = editCharges(quotation, lQuotationBean);
				ArrayList hansonweight = editWeights(quotation, lQuotationBean);

				lQuotationBean.setHandson(hanson);
				lQuotationBean.setHandsonweight(hansonweight);

				list.add(lQuotationBean);

				i++;
			}
			bean.setChargesDetails(list);

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String quotation, DeadFreightQuotationBean lQuotationBean) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSon(quotation, lQuotationBean);

		return result;

	}

	private ArrayList editWeights(String quotation, DeadFreightQuotationBean lQuotationBean) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSonWeight(quotation, lQuotationBean);

		return result;

	}

	public ArrayList editQuotationHandSon(String quotation, DeadFreightQuotationBean lQuotationBean) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.GET_CHARGES_SUR, new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = String.valueOf(row.get("sur_name"));
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList editQuotationHandSonWeight(String quotation, DeadFreightQuotationBean lQuotationBean) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.GET_Weights_SUR, new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = String.valueOf(row.get("sur_name"));
				map.put("Type", row.get("sur_name"));
				map.put("weight", row.get("weight"));

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	@Override
	public void deleteQuotation(String quotation) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<DeadFreightQuotationBean> old = editQuotationSummary(quotation);
		jdbcTemplate.update(DeadFreightQuotationQueryUtil.deleteQuotation, new Object[] { quotation });
		UserLog userLog = userlogDao.userLogForDelete(old.get(0), quotation, userDetails.getUserId());
		auditLogDao.auditLogForDelete(old.get(0), userLog, null);

	}

	@Override
	public void insertFiles(String truckId, String filename, String path) {
		int count = 0;
		try {
//			count = jdbcTemplate.queryForInt(DeadFreightQuotationQueryUtil.get_files_count, truckId);
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//			if(count == 0) {
			jdbcTemplate.update(DeadFreightQuotationQueryUtil.INSERT_FILES, new Object[] { truckId, filename, path });
//			}else {
//				jdbcTemplate.update(DeadFreightQuotationQueryUtil.DELETE_FILES,truckId);
//				jdbcTemplate.update(DeadFreightQuotationQueryUtil.INSERT_FILES, new Object[] { truckId, filename, path });
//			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}

	@Override
	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths) {
		try {

			String quote = null;
			if (truckId.contains(",")) {
				String[] quotearray = truckId.split(",");
				quote = quotearray[0];
			} else {
				quote = truckId;
			}
			String fName = "";

			for (int i = 0; i < filepaths.size(); i++) {

				if (fName == "") {
					fName = "'" + filepaths.get(i) + "'";

				} else {
					fName = fName + "," + "'" + filepaths.get(i) + "'";
				}
			}

			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String delete_query = "delete from quotation_files where quotation_no='" + quote + "' and file_name not in (" + fName + ")";
			int test = jdbcTemplate.update(delete_query);
			System.out.println(test);
			for (String listName : filename) {
				jdbcTemplate.update(DeadFreightQuotationQueryUtil.INSERT_FILES, new Object[] { quote, listName, path });

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}

	@Override
	public boolean uploaddelete(String vehicle) throws Exception {
		boolean uploaddelete = false;

		try {

			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DeadFreightQuotationQueryUtil.delete_FILES, new Object[] { vehicle });
			uploaddelete = true;

		} catch (Exception e) {

		}
		return uploaddelete;
	}

	@Override
	public List<SelectivityBean> getpolhdr() throws Exception {
		List<SelectivityBean> ownerList = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ownerList = jdbcTemplate.query(DeadFreightQuotationQueryUtil.polandpodq, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {

		}
		return ownerList;
	}

	@Override
	public List<SelectivityBean> getpodhdr() throws Exception {
		List<SelectivityBean> ownerList = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ownerList = jdbcTemplate.query(DeadFreightQuotationQueryUtil.polandpodq, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {

		}
		return ownerList;
	}

	@Override
	public DeadFreightQuotationResultBean getCustomerList() {
		DeadFreightQuotationResultBean resultBean = new DeadFreightQuotationResultBean();
		List<DeadFreightQuotationBean> customerList = new ArrayList<>();
		try {
			customerList = jdbcTemplate.query(DeadFreightQuotationQueryUtil.CUSTOMER_LIST_ACCT, new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));
			resultBean.setCustomerList(customerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			e1.printStackTrace();
			// LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public DeadFreightQuotationResultBean getPayerList(String accthead) {
		DeadFreightQuotationResultBean resultBean = new DeadFreightQuotationResultBean();
		List<SelectivityBean> payerList = new ArrayList<>();
		try {
			resultBean.setSuccess(false);
			resultBean.setPayerList(jdbcTemplate.query(
					"select distinct payer_id as id,payer_short_name||' - '||payer_name as text from mlo_master_dtl md join mlo_master m using(mlo_code)  join   payer_master pm on pm.payer_code=md.payer_id where (m.acct_head_code in('"
							+ accthead + "') or mlo_code in ('"+accthead+"')) and pm.payer_active = 'Y' order by payer_short_name||' - '||payer_name",
					new BeanPropertyRowMapper<>(SelectivityBean.class)));
			resultBean.setSuccess(true);
		} catch (Exception e1) {
			e1.printStackTrace();
			// LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public DeadFreightQuotationBean getSailDateWithPol(String pol , String voyage) {
		// TODO Auto-generated method stub
		DeadFreightQuotationBean objbean = new DeadFreightQuotationBean();
		
		try {
			
			objbean = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.getSailDate, new Object[] { voyage, pol.split("-")[1],pol.split("-")[0] , voyage, pol.split("-")[1] },
					new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));
		    
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public DeadFreightQuotationResultBean popupcontrolctrl(DeadFreightQuotationBean quotationBean) throws Exception {
		DeadFreightQuotationResultBean bean = new DeadFreightQuotationResultBean();
		
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			if (quotationBean.getHoldRls().equals("H")) {
				quotationBean.setHoldrelease(true);
				jdbcTemplate.update(DeadFreightQuotationQueryUtil.updatePop_Up_hold, userDetails.getUserId(), quotationBean.getQuotationNo(),quotationBean.getQpp_id());
				bean.setMessage("DF Quotation Hold Successfully");
				bean.setSuccess(true);
			} else if (quotationBean.getHoldRls().equals("R")) {
				// Here, check if the holded userId and currentRequest userId are same. If same, release it.
				String holdedUserId = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.get_holded_user, new Object[] {quotationBean.getQuotationNo(), quotationBean.getQpp_id()}, String.class);
				
				if(holdedUserId.equals(userDetails.getUserId()) || userDetails.getUserId().equalsIgnoreCase("E276")) {
					quotationBean.setHoldrelease(false);
					jdbcTemplate.update(DeadFreightQuotationQueryUtil.updatePop_Up_release, userDetails.getUserId(), quotationBean.getQuotationNo(),quotationBean.getQpp_id());
					bean.setMessage("DF Quotation Release Successfully");
					bean.setSuccess(true);
				} else {
					bean.setMessage("Hold and Release user must be same");
					bean.setSuccess(false);
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List getServicePortwithSeq(String voyage) {
		List lQuotationBean = new ArrayList();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DeadFreightQuotationQueryUtil.portPairQuerySeq, new Object[] {voyage});

			for (Map row : rows) {
				DeadFreightQuotationBean bean = new DeadFreightQuotationBean();
				bean.setId((String) row.get("pol"));
				bean.setText((String) row.get("pol"));
				bean.setPortCode((String) row.get("pol"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<SelectivityBean> getVesselBasedOnSector(String sector) {
		// TODO Auto-generated method stub
		List<SelectivityBean> listBean = new ArrayList<>();
		try {
			
			if(sector.contains(",")) {
				String [] secSplit = sector.split(",");				
				for(int i=0;i<secSplit.length;i++) {
					if(i==0) {
						sector = "'"+secSplit[i]+"'";
					}else {
						sector = sector + ",'"+secSplit[i]+"'";
					}
				}
			}else {
				sector = "'"+sector+"'";
			}
			
			String query = "select distinct vm.Vessel_code as id,(vm.Vessel_code || '-' || vessel_name) as text from voyage v INNER JOIN vessel_master vm on v.vessel_id=vm.vessel_Code Where v.sector_id in ("+ sector +") order by  (vm.Vessel_code || '-' || vessel_name) asc";
			listBean =  jdbcTemplate.query(query, new BeanPropertyRowMapper<>(SelectivityBean.class));
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return listBean;
	}

	@Override
	public String getSectorBasedOnVoyage(String voyage) {
		// TODO Auto-generated method stub
		String sector = "";
		try {
			sector = jdbcTemplate.queryForObject(DeadFreightQuotationQueryUtil.get_sector_based_on_voyage, new Object[] {voyage}, String.class);		
		}catch(Exception e) {
			e.printStackTrace();
		}
		return sector;
	}

	@Override
	public DeadFreightQuotationResultBean getDFVoyageList() {
		// TODO Auto-generated method stub
		DeadFreightQuotationResultBean resultBean = new DeadFreightQuotationResultBean();
		List<DeadFreightQuotationBean> voyList = new ArrayList<>();
		try {
			voyList = jdbcTemplate.query(DeadFreightQuotationQueryUtil.getDfVoyageList, new BeanPropertyRowMapper<>(DeadFreightQuotationBean.class));
			resultBean.setVoyageList(voyList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			e1.printStackTrace();
			// LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

}
