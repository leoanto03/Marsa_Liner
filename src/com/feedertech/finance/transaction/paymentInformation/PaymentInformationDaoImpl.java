package com.feedertech.finance.transaction.paymentInformation;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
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
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.opsreports.onhire.OnHireQueryUtil;
import com.google.common.base.Optional;

@Repository
public class PaymentInformationDaoImpl implements PaymentInformationDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PaymentOrderDAOImp.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<PaymentInformationBean> getCompanyList() {
	  List<PaymentInformationBean> companyList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	  try {
		  
		  companyList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_COMPANY_LIST_NEW, new Object[] { userDetails.getUserId() },
				  new BeanPropertyRowMapper<>(PaymentInformationBean.class));
	  }catch (DataAccessException e) {
			//LOGGER.error("Error in get Order List", e);
		}
		return companyList;
	}
	
//hellooo
	@Override
	public List<PaymentInformationBean> getPaymentInformationList() {
		
	  List<PaymentInformationBean> finalList = new ArrayList<>();
		
		System.out.println("show full list");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sCompanyId = getCompanyId(userDetails.getUserId());
		String sLocation = getLocation(sCompanyId);
		String sLocationCode = sLocation.substring(0, 2);
		String sIndexCode = "";
		String userId = userDetails.getUserId();
		String formId = "F0257";
		String GET_PAYMENT_INFO_LIST_COMPANY = "";
		 Optional<String> companyCodes = Optional.fromNullable(jdbcTemplate.queryForObject(OnHireQueryUtil.COMPANY_CODE, new Object[] { userId, formId }, String.class));
		 System.out.println("companyCodes " + companyCodes);
		//new add

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			 GET_PAYMENT_INFO_LIST_COMPANY =	" with poamount as(" + 
			 		"	select payment_order_no, sum(pay_amountusd) totalTC, sum(pay_amount) totalBC from payment_order group by payment_order_no" + 
			 		")" + 
			 		"select * from(" + 
			 		"		select distinct PAY_ORDER_NO as PaymentInformationNo ,vps.CREATED_DT as PaymentInformationDate, " + 
			 		"		VENDOR_NAME SupplierName,vps.CREATED_DT as CreatedDate," + 
			 		"		vps.APPROVED_BY as approvedBy,vps.rejected_by as rejectedBy," + 
			 		"		case when null_or_empty(vps.rejected_by)=false then 'Rejected' when vps.APPROVED_BY is null then 'Pending'else 'Approved' end as statusName, " + 
			 		"		vps.COMPANY_CODE companyCode,COMPANY_NAME companyName, pa.totalTC, pa.totalBC" + 
			 		"		from view_payment_info_search vps" + 
			 		"		left outer join payment_order po on po.payment_order_no = vps.pay_order_no " + 
			 		"		left join poamount pa using(payment_order_no)" + 
			 		"		where vps.company_code IN ("+ companyCodes.get()+") and  PAY_ORDER_NO NOT IN (SELECT SETOFF_NO FROM SETOFF) and (null_or_empty(vps.APPROVED_BY)=true and null_or_empty(vps.rejected_by)=true)" + 
			 		"	    ) as temp1 ORDER BY PaymentInformationNo desc";
			 System.out.println("company list" + GET_PAYMENT_INFO_LIST_COMPANY);
			if (companyCodes != null && !"".equals(companyCodes)) {
				Optional<List<PaymentInformationBean>>	alPaymentInformationList = Optional.fromNullable(jdbcTemplate.query(GET_PAYMENT_INFO_LIST_COMPANY, new BeanPropertyRowMapper<>(PaymentInformationBean.class)));
				/*alPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_INFO_LIST_COMPANY, new Object[] { companyCodes },
						new BeanPropertyRowMapper<PaymentInformationBean>(PaymentInformationBean.class));*/
				if (alPaymentInformationList.isPresent()) {
					finalList.addAll(alPaymentInformationList.get());
				}
			} else {
				if ("DU".equals(sLocationCode)) {
					sIndexCode = "POR%";
				} else if (!"DU".equals(sLocationCode)) {
					sIndexCode = sLocationCode + "POR%";
				}
				Optional<List<PaymentInformationBean>> alPaymentInformationList = Optional.fromNullable(jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_INFO_LIST_LOCATION,
						new Object[] { sIndexCode }, new BeanPropertyRowMapper<>(PaymentInformationBean.class)));
				if (alPaymentInformationList.isPresent()) {
					finalList.addAll(alPaymentInformationList.get());
				}
			}
			;
			
			try {
				PaymentInformationBean beanLog = new PaymentInformationBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0257","payment_order","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Order List", e);
		}
		return finalList;
	}

	@Override
	public List<PaymentInformationBean> searchByFilter(PaymentInformationBean objPaymentInformationBean) {
	  List<PaymentInformationBean> finalList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sCompanyId = getCompanyId(userDetails.getUserId());
		String sLocation = getLocation(sCompanyId);
		String sLocationCode = sLocation.substring(0, 2);
		String sIndexCode = "";
		String userId = userDetails.getUserId();
		String formId = "F0257";
		String GET_PAYMENT_INFO_LIST_COMPANY = "";
		try {
			Optional<String> companyCodes = Optional.fromNullable(jdbcTemplate.queryForObject(OnHireQueryUtil.COMPANY_CODE, new Object[] { userId, formId }, String.class));
			jdbcTemplate = new JdbcTemplate(dataSource);
			 GET_PAYMENT_INFO_LIST_COMPANY =	"with payment_info as( " 
			 		+ "	select distinct PAY_ORDER_NO as PaymentInformationNo ,vps.CREATED_DT as PaymentInformationDate,  VENDOR_NAME SupplierName,vps.CREATED_DT as CreatedDate, " 
			 		+ " vps.APPROVED_BY as approvedBy,case when null_or_empty(vps.rejected_by)=false then 'Rejected' when vps.APPROVED_BY is null then 'Pending' else 'Approved' end as statusName,vps.COMPANY_CODE companyCode,COMPANY_NAME companyName " 
			 		+ " from view_payment_info_search vps ";
			/*+ " where company_code="+ objPaymentInformationBean.getCompanyCode() + " and PAY_ORDER_NO NOT IN (SELECT SETOFF_NO FROM SETOFF)) as temp1 ORDER BY PaymentInformationNo desc";*/
			if((objPaymentInformationBean.getCompanyCode() != null && !"".equals(objPaymentInformationBean.getCompanyCode())) && (objPaymentInformationBean.getStatus() != null && !"".equals(objPaymentInformationBean.getStatus()))){
				GET_PAYMENT_INFO_LIST_COMPANY += " where vps.company_code='"+ objPaymentInformationBean.getCompanyCode() +"'";
				
				if(objPaymentInformationBean.getStatus().equals("R"))
					GET_PAYMENT_INFO_LIST_COMPANY += " and null_or_empty(vps.rejected_by)=false ), ";
				else if(objPaymentInformationBean.getStatus().equals("P"))
					GET_PAYMENT_INFO_LIST_COMPANY += " and (null_or_empty(vps.approved_by)=true and null_or_empty(vps.rejected_by)=true) ), ";
				else if(objPaymentInformationBean.getStatus().equals("A"))
					GET_PAYMENT_INFO_LIST_COMPANY += " and vps.approved_by is not null ), ";
				else
					GET_PAYMENT_INFO_LIST_COMPANY += " ), ";
				
				GET_PAYMENT_INFO_LIST_COMPANY += " totalamt as( " 
						+ "	 select po.payment_order_no,PaymentInformationNo,PaymentInformationDate,SupplierName,CreatedDate,approvedBy, " 
						+ "	 statusName,companyCode,companyName,sum(pay_amountusd) as totalTC, sum(pay_amount) as totalBC, max(po.draft_no) as draftNo from payment_order po " 
						+ "	 inner join payment_info pi on pi.PaymentInformationNo=po.payment_order_no " 
						+ "	 group by po.payment_order_no,PaymentInformationNo,PaymentInformationDate,SupplierName,CreatedDate,approvedBy,statusName,companyCode,companyName " 
						+ "	 ) " 
						+ "	 select * from totalamt where payment_order_no NOT IN (SELECT distinct SETOFF_NO FROM SETOFF) ORDER BY PaymentInformationNo desc";
				Optional<List<PaymentInformationBean>>	alPaymentInformationList = Optional.fromNullable(jdbcTemplate.query(GET_PAYMENT_INFO_LIST_COMPANY, new BeanPropertyRowMapper<>(PaymentInformationBean.class)));
				if (alPaymentInformationList.isPresent()) {
					finalList.addAll(alPaymentInformationList.get());
				}
			}else{
				if(objPaymentInformationBean.getCompanyCode() != null && !"".equals(objPaymentInformationBean.getCompanyCode())) {
					GET_PAYMENT_INFO_LIST_COMPANY += " where vps.company_code='"+ objPaymentInformationBean.getCompanyCode() +"'  ), totalamt as( " 
							+ "	 select po.payment_order_no,PaymentInformationNo,PaymentInformationDate,SupplierName,CreatedDate,approvedBy, " 
							+ "	 statusName,companyCode,companyName,sum(pay_amountusd) as totalTC, sum(pay_amount) as totalBC, max(po.draft_no) as draftNo from payment_order po " 
							+ "	 inner join payment_info pi on pi.PaymentInformationNo=po.payment_order_no " 
							+ "	 group by po.payment_order_no,PaymentInformationNo,PaymentInformationDate,SupplierName,CreatedDate,approvedBy,statusName,companyCode,companyName " 
							+ "	 ) " 
							+ "	 select * from totalamt where payment_order_no NOT IN (SELECT distinct SETOFF_NO FROM SETOFF) ORDER BY PaymentInformationNo desc ";
					Optional<List<PaymentInformationBean>>	alPaymentInformationList = Optional.fromNullable(jdbcTemplate.query(GET_PAYMENT_INFO_LIST_COMPANY, new BeanPropertyRowMapper<>(PaymentInformationBean.class)));
					if (alPaymentInformationList.isPresent()) {
						finalList.addAll(alPaymentInformationList.get());
					}
				}
				if(objPaymentInformationBean.getStatus() != null && !"".equals(objPaymentInformationBean.getStatus())){
					if(objPaymentInformationBean.getStatus().equals("R"))
						GET_PAYMENT_INFO_LIST_COMPANY += " where null_or_empty(vps.rejected_by)=false ), ";
					else if(objPaymentInformationBean.getStatus().equals("P"))
						GET_PAYMENT_INFO_LIST_COMPANY += " where (null_or_empty(vps.approved_by)=true and null_or_empty(vps.rejected_by)=true) , ";
					else if(objPaymentInformationBean.getStatus().equals("A"))
						GET_PAYMENT_INFO_LIST_COMPANY += " where vps.approved_by is not null ), ";
					else
						GET_PAYMENT_INFO_LIST_COMPANY += " ), ";
					
					GET_PAYMENT_INFO_LIST_COMPANY += " totalamt as( " 
							+ "	 select po.payment_order_no,PaymentInformationNo,PaymentInformationDate,SupplierName,CreatedDate,approvedBy, " 
							+ "	 statusName,companyCode,companyName,sum(pay_amountusd) as totalTC, sum(pay_amount) as totalBC, max(po.draft_no) as draftNo from payment_order po " 
							+ "	 inner join payment_info pi on pi.PaymentInformationNo=po.payment_order_no " 
							+ "	 group by po.payment_order_no,PaymentInformationNo,PaymentInformationDate,SupplierName,CreatedDate,approvedBy,statusName,companyCode,companyName " 
							+ "	 ) " 
							+ "	 select * from totalamt where payment_order_no NOT IN (SELECT distinct SETOFF_NO FROM SETOFF) ORDER BY PaymentInformationNo desc";
					
					Optional<List<PaymentInformationBean>>	alPaymentInformationList = Optional.fromNullable(jdbcTemplate.query(GET_PAYMENT_INFO_LIST_COMPANY, new BeanPropertyRowMapper<>(PaymentInformationBean.class)));
					if (alPaymentInformationList.isPresent()) {
						finalList.addAll(alPaymentInformationList.get());
					}
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Order List", e);
		}
		return finalList;
	}
	
	private String getLocation(String sCompanyId) {
		String sLocation = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GET_LOCATION, new Object[] { sCompanyId });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	private String getCompanyId(String userId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sCompanyId = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GET_COMPANY_ID, new Object[] { userId });
		for (Map row : rows) {
			sCompanyId = (String) row.get("COMPANY_CODE");
		}
		return sCompanyId;
	}

	@Override
	public List<PaymentInformationBean> getSupplierList() {
		List<PaymentInformationBean> lSupplierList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lSupplierList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_SUPPLIER_LIST, new BeanPropertyRowMapper<>(
					PaymentInformationBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in fetching the Supplier LIST", e);
		}
		return lSupplierList;
	}
	/**
	 * Pending invoices of one supplier.
	 * <ul>
	 * <li>JV Trade Creditors popup (jvPopup): uses the 5-argument view_payment_info_submit_test_new with '*', which
	 * ignores live JV drafts, so an invoice held only by a draft is still listed. Invoices held by ANOTHER
	 * draft (not the one named in excludeJvNo) get heldByDraft = that draft number; the screen shows them
	 * as "Allocated to DJV..." and does not let them be ticked.</li>
	 * <li>Otherwise, when a draft number is given: the 5-argument function leaves that draft's own rows out.</li>
	 * <li>Bank Payment and everything else: the original 4-argument query, which also hides draft-held invoices.</li>
	 * </ul>
	 * The 5-argument function comes from dbscripts/2026_11_04_jv_creditor_pending_and_ageing.sql; until that has
	 * been run the original query is used, so the screen keeps working.
	 */
	private List<PaymentInformationBean> pendingBySupplierOnly(PaymentInformationBean bean, Object[] args,
			org.springframework.jdbc.core.RowMapper<PaymentInformationBean> mapper) {
		String exclude = bean.getExcludeJvNo() == null ? "" : bean.getExcludeJvNo().trim();
		boolean jvPopup = bean.isJvPopup();
		if (jvPopup || !exclude.isEmpty()) {
			Boolean fnExists = jdbcTemplate.queryForObject(
					"select to_regprocedure('public.view_payment_info_submit_test_new(character varying,character varying,character varying,character varying,character varying)') is not null",
					Boolean.class);
			if (Boolean.TRUE.equals(fnExists)) {
				// the 5th function argument goes right after the 4 the original query binds first
				Object[] withExclude = new Object[args.length + 1];
				System.arraycopy(args, 0, withExclude, 0, 4);
				withExclude[4] = jvPopup ? "*" : exclude;
				System.arraycopy(args, 4, withExclude, 5, args.length - 4);
				List<PaymentInformationBean> list = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY_EXJV, withExclude, mapper);
				if (jvPopup) {
					markHeldByDraft(list, bean, exclude);
				}
				return list;
			}
		}
		return jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY, args, mapper);
	}

	/** Sets heldByDraft on every listed invoice that another live JV draft already allocates. */
	private void markHeldByDraft(List<PaymentInformationBean> list, PaymentInformationBean bean, String ownDraft) {
		if (list.isEmpty()) {
			return;
		}
		Boolean tableExists = jdbcTemplate.queryForObject(
				"select to_regclass('public.jv_creditor_inv_dtl_temp') is not null", Boolean.class);
		if (!Boolean.TRUE.equals(tableExists)) {
			return;
		}
		final java.util.Map<String, String> held = new java.util.HashMap<>();
		jdbcTemplate.query(PaymentInformationQueryUtil.JV_CREDITOR_DRAFT_HOLDS,
				new Object[] { bean.getSupplierCode(), bean.getCompanyCode(), ownDraft },
				new org.springframework.jdbc.core.RowCallbackHandler() {
					@Override
					public void processRow(java.sql.ResultSet rs) throws java.sql.SQLException {
						held.put(rs.getString("invoice"), rs.getString("drafts"));
					}
				});
		for (PaymentInformationBean item : list) {
			item.setHeldByDraft(held.get(item.getInvoiceNo()));
		}
	}

//show pending
	@Override
	public List<PaymentInformationBean> showPendingPaymentInformationList(PaymentInformationBean objPaymentInformationBean) {
		
		System.out.println("show pending");
		List<PaymentInformationBean> alPendingPaymentInformationList = new ArrayList<>();
		String sSupplierCode = objPaymentInformationBean.getSupplierCode();
		String sFromDate = objPaymentInformationBean.getPiFromDate();
		String sTodate = objPaymentInformationBean.getPiToDate();
		String sCompanyId = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		//if(objPaymentInformationBean.getCompanyCode() !=null && objPaymentInformationBean.getCompanyCode() !="" && !objPaymentInformationBean.getCompanyCode().isEmpty())
			sCompanyId =objPaymentInformationBean.getCompanyCode();
		//else
		//	sCompanyId =getCompanyId(userDetails.getUserId());
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if ((sSupplierCode == "" || sSupplierCode == "select" || sSupplierCode == null) && sFromDate.isEmpty() && sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_ALL,
						new Object[] { sCompanyId, null, null, null, sCompanyId }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			} else if ((sSupplierCode == "" || sSupplierCode == "select" || sSupplierCode == null) && !sFromDate.isEmpty() && !sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_DATE_RANGE,
						new Object[] { sCompanyId, null, sFromDate, sTodate, sFromDate, sTodate, sCompanyId }, new BeanPropertyRowMapper<>(
								PaymentInformationBean.class));
			} else if ((sSupplierCode != "" && sSupplierCode != "select" && sSupplierCode != null) && !sFromDate.isEmpty() && !sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER,
						new Object[] { sCompanyId, sSupplierCode, sFromDate, sTodate, sFromDate, sTodate, sSupplierCode, sCompanyId }, new BeanPropertyRowMapper<>(
								PaymentInformationBean.class));
			} else if ((sSupplierCode != "" && sSupplierCode != "select" && sSupplierCode != null)) { // && sFromDate.isEmpty() && sTodate.isEmpty()
				alPendingPaymentInformationList = pendingBySupplierOnly(objPaymentInformationBean,
						new Object[] { sCompanyId, sSupplierCode, sFromDate, sTodate, sSupplierCode, sCompanyId,sFromDate,sFromDate,sTodate,sTodate }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			}
			else{
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST + "  and COMPANY_CODE in ('"+sCompanyId+"') ORDER BY DUE_DT ",
						new Object[] { sCompanyId, null, null, null}, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Order List", e);
		}
		return alPendingPaymentInformationList;
	}
	
	@Override
	public List<PaymentInformationBean> showPendingPaymentSetOff(PaymentInformationBean objPaymentInformationBean) {
		
		System.out.println("show pending");
		List<PaymentInformationBean> alPendingPaymentInformationList = new ArrayList<>();
		String sSupplierCode = objPaymentInformationBean.getSupplierCode();
		String sFromDate = objPaymentInformationBean.getPiFromDate();
		String sTodate = objPaymentInformationBean.getPiToDate();
		String sCompanyId = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if(objPaymentInformationBean.getCompanyCode() !=null && objPaymentInformationBean.getCompanyCode() !="" && !objPaymentInformationBean.getCompanyCode().isEmpty())
			sCompanyId =objPaymentInformationBean.getCompanyCode();
		else
			sCompanyId =getCompanyId(userDetails.getUserId());
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			/*if ((sSupplierCode == "" || sSupplierCode == "select" || sSupplierCode == null) && sFromDate.isEmpty() && sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_ALL_SET,
						new Object[] { sCompanyId }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			} else if ((sSupplierCode == "" || sSupplierCode == "select" || sSupplierCode == null) && !sFromDate.isEmpty() && !sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_DATE_RANGE_SET,
						new Object[] { sFromDate, sTodate, sCompanyId }, new BeanPropertyRowMapper<>(
								PaymentInformationBean.class));
			} else if ((sSupplierCode != "" && sSupplierCode != "select" && sSupplierCode != null) && !sFromDate.isEmpty() && !sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_SET,
						new Object[] { sFromDate, sTodate, sSupplierCode, sCompanyId }, new BeanPropertyRowMapper<>(
								PaymentInformationBean.class));
			} else if ((sSupplierCode != "" && sSupplierCode != "select" && sSupplierCode != null) && sFromDate.isEmpty() && sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY_SET,
						new Object[] { sSupplierCode, sCompanyId }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			}*/
			
			if ((sSupplierCode == "" || sSupplierCode == "select" || sSupplierCode == null) && sFromDate.isEmpty() && sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_ALL_SETOFF,
						new Object[] { sCompanyId, null, null, null, sCompanyId }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			} else if ((sSupplierCode == "" || sSupplierCode == "select" || sSupplierCode == null) && !sFromDate.isEmpty() && !sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_DATE_RANGE_SETOFF,
						new Object[] { sCompanyId, null, sFromDate, sTodate, sFromDate, sTodate, sCompanyId }, new BeanPropertyRowMapper<>(
								PaymentInformationBean.class));
			} else if ((sSupplierCode != "" && sSupplierCode != "select" && sSupplierCode != null) && !sFromDate.isEmpty() && !sTodate.isEmpty()) {
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_SEETOFF,
						new Object[] { sCompanyId, sSupplierCode, sFromDate, sTodate, sFromDate, sTodate, sSupplierCode, sCompanyId }, new BeanPropertyRowMapper<>(
								PaymentInformationBean.class));
			} else if ((sSupplierCode != "" && sSupplierCode != "select" && sSupplierCode != null)) { // && sFromDate.isEmpty() && sTodate.isEmpty()
				alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY_SETOFF,
						new Object[] { sCompanyId, sSupplierCode, sFromDate, sTodate, sSupplierCode, sCompanyId,sFromDate,sFromDate,sTodate,sTodate }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Order List", e);
		}
		return alPendingPaymentInformationList;
	}

	@Transactional
	@Override
	public synchronized boolean savePaymentInformation(List<PaymentInformationBean> alPaymentInformationList) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 //String sCompanyId = getCompanyId(userDetails.getUserId());
		 String sCompanyId = alPaymentInformationList.get(0).getCompanyCode().trim();
		 String sLocation = getLocation(sCompanyId);
		 String sLocationCode = sLocation.substring(0, 2);
		 String sIndexCode = "POR";

		
		  /*if (!"DU".equals(sLocationCode)) 
		  { 
			  sIndexCode = sLocationCode +"POR"; 
		  }
		  else 
		  {
			  sIndexCode = "POR"; 
		  }*/
		 
		try {
			synchronized(this) {
			String sPaymentNo = generatePaymentOrderNo(sIndexCode, sIndexCode.length() + 1);
			
			for (PaymentInformationBean objPaymentInformationBean : alPaymentInformationList) {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				objPaymentInformationBean.setPaymentInformationNo(sPaymentNo);
				jdbcTemplate.update(
						PaymentInformationQueryUtil.SAVE_PAYMENT_ORDER,
						new Object[] { sPaymentNo, objPaymentInformationBean.getInvoiceNo(), objPaymentInformationBean.getPartyInvoiceDate(),
								objPaymentInformationBean.getPayAmount(), userDetails.getUserId(), objPaymentInformationBean.getPayTCAmount(),
								objPaymentInformationBean.getCompanyCode(), objPaymentInformationBean.getCurrency(),
								objPaymentInformationBean.getExchangeRate(),objPaymentInformationBean.getLocalAmountAed() });
				
			    UserLog userLog = userlogDao.userLogForInsert(objPaymentInformationBean, sPaymentNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objPaymentInformationBean, userLog, null);	

				
			}
		}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Order List", e);
		}
		return true;
	}


	public String generatePaymentOrderNo(String sIndexCode, int ilengthOfCode) {
		String sPaymentNo = "";
		String sStartNo=sIndexCode+"0001";
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GENERATE_PAYMENT_NO, new Object[] {
				sStartNo,ilengthOfCode-1,sIndexCode,ilengthOfCode,sIndexCode+"%"});
		for (Map row : rows) {
			sPaymentNo = (String) row.get("PONUMBER");
		}
		return sPaymentNo;
	}
	
	@Override
	public PaymentInformationBean getPaymentOrderDetail(String sPaymentNo) {
		PaymentInformationBean objPaymentInformationBean = new PaymentInformationBean();
		List<PaymentInformationBean> alPaymentDetailList = new ArrayList<>();
		List<PaymentInformationBean> outStanding = new ArrayList<>();
		double totalPayAmt = 0.0;
		double totalPayTCAmount = 0.0;
		double totalLocalAmount = 0.0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objPaymentInformationBean = jdbcTemplate.queryForObject(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_HDR, new Object[] { sPaymentNo },
					new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			outStanding = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_HDR_OUT, new Object[] { objPaymentInformationBean.getVendorCode(),objPaymentInformationBean.getCompanyCode() },
					new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			alPaymentDetailList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_DTL, new Object[] { sPaymentNo },
					new BeanPropertyRowMapper<>(PaymentInformationBean.class));

			objPaymentInformationBean.setOutStanding(outStanding);
			objPaymentInformationBean.setlDetaillist(alPaymentDetailList);

			for (PaymentInformationBean objBean : alPaymentDetailList) {
				String invNo = objBean.getInvoiceNo();  // extract invoice no

			    List<PurchaseInvoiceListBean> fileList = jdbcTemplate.query(
			        PurchaseInvoiceQueryUtil.getFileList, 
			        new Object[] { invNo },
			        new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class)
			    );
			    
			    objBean.setFileList(fileList); 
				
				totalPayAmt = totalPayAmt + objBean.getPayAmount();
				totalPayTCAmount = totalPayTCAmount + objBean.getPayTCAmount();
				totalLocalAmount = totalLocalAmount + objBean.getLocalAmountAed();

			}

			objPaymentInformationBean.setTotalPayAmount(truncateDecimal(totalPayAmt, 2).doubleValue());
			objPaymentInformationBean.setTotalPayTCAmount(truncateDecimal(totalPayTCAmount, 2).doubleValue());
			objPaymentInformationBean.setTotalLocalAmount(truncateDecimal(totalLocalAmount, 2).doubleValue());

			DecimalFormat f = new DecimalFormat("##.00");
		    String sPayAmount =(f.format((double) Math.round(totalPayAmt * 100) / 100));
		    String sPayTCAmount =(f.format((double) Math.round(totalPayTCAmount * 100) / 100));
		     
			objPaymentInformationBean.setsPayAmount(sPayAmount);
			objPaymentInformationBean.setsPayTCAmount(sPayTCAmount);
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objPaymentInformationBean;
	}

	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}

	@Override
	public boolean deletePaymentInformation(String sPaymentNo) {
		boolean isSuccess = false;
		try {
			PaymentInformationBean oldBean = new PaymentInformationBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int i = jdbcTemplate.update(PaymentInformationQueryUtil.DELETE_PAYMENT_ORDER, new Object[] { sPaymentNo });
			if (i > 0)
				isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
		/*	UserLog userLog = userlogDao.userLogForDelete(oldempmasterbean, requestid, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldempmasterbean, userLog, null);*/
		} catch (DataAccessException e) {
			//LOGGER.error("Error in delete PO", e);
		}
		return isSuccess;
	}

	@Override
	public boolean updatePaymentInformation(PaymentInformationBean objPaymentInformationBean) {
		boolean isSuccess = false;
		double dPayAmount = 0.0;
		double dPayTCAmount = 0.0;
		String sInvoiceNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			PaymentInformationBean oldBean = getPaymentOrderDetail(objPaymentInformationBean.getPaymentInformationNo());
			for (PaymentInformationBean objPaymentInformationBean1 : objPaymentInformationBean.getlDetaillist()) {
				dPayAmount = objPaymentInformationBean1.getPayAmount();
				dPayTCAmount = objPaymentInformationBean1.getPayTCAmount();
				sInvoiceNo = objPaymentInformationBean1.getInvoiceNo();
				
				int i = jdbcTemplate.update(PaymentInformationQueryUtil.UPDATE_PAYMENT_ORDER, new Object[] { dPayAmount, dPayTCAmount,
						objPaymentInformationBean.getPaymentInformationNo(), sInvoiceNo });
				if (i > 0)
					isSuccess = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(oldBean, objPaymentInformationBean1, objPaymentInformationBean.getPaymentInformationNo(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, objPaymentInformationBean1, userLog, null);
				
			}
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in delete PO", e);
		}
		return isSuccess;
	}

	@Override
	public boolean approvePaymentOrder(List<String> alApprovedList) {
		boolean isSuccess = false;
		int i = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			for (String sPaymentOrderNo : alApprovedList) {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				i = jdbcTemplate.update(PaymentInformationQueryUtil.APPROVE_PAYMENT_ORDER, new Object[] { userDetails.getUserId(), userDetails.getUserId(), sPaymentOrderNo });
			}

			if (i > 0)
				isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in delete PO", e);
		}

		return isSuccess;
	}
	
	@Override
	public boolean rejectPaymentInformation(List<String> alApprovedList) {
		boolean isSuccess = false;
		int i = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			for (String sPaymentOrderNo : alApprovedList) {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				i = jdbcTemplate.update(PaymentInformationQueryUtil.REJECT_PAYMENT_ORDER, new Object[] { userDetails.getUserId(), userDetails.getUserId(), sPaymentOrderNo });
			}

			if (i > 0)
				isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in rejectPaymentInformation", e);
		}

		return isSuccess;
	}
	
	@Override
	public PaymentInformationBean getOutStanding(String supplierCode,String company) {
		PaymentInformationBean objPaymentInformationBean = new PaymentInformationBean();
		List<PaymentInformationBean> outStanding = new ArrayList<>();
		List<PaymentInformationBean> outStandingTC = new ArrayList<>();
		List<PaymentInformationBean> outStandingAgent = new ArrayList<>();
		 

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

//			outStandingTC = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_HDR_OUT_TC, new Object[] {supplierCode,userDetails.getCompanyCode()},
//					new BeanPropertyRowMapper<>(PaymentInformationBean.class));
//			
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(company))) {
				company=userDetails.getCompanyCode();
			}else {
				company=company;
			}
			outStanding = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_HDR_OUT, new Object[] {supplierCode,company},
					new BeanPropertyRowMapper<>(PaymentInformationBean.class));

//			outStandingAgent = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_ORDER_HDR_OUT_AC, new Object[] {supplierCode,userDetails.getCompanyCode()},
//					new BeanPropertyRowMapper<>(PaymentInformationBean.class));
			objPaymentInformationBean.setOutStanding(outStanding);
			objPaymentInformationBean.setOutStandingTC(outStandingTC);
			objPaymentInformationBean.setOutStandingAgent(outStandingAgent);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objPaymentInformationBean;
	}



@Override
	public PaymentInformationBean bean(PaymentInformationBean objPaymentInformationBean) {
		PaymentInformationBean bean= new PaymentInformationBean();
		try {
			
			String companyName=jdbcTemplate.queryForObject(PaymentInformationQueryUtil.GET_COMPANY_NAME,new Object[]{objPaymentInformationBean.getCompanyCode()},String.class);
			bean.setCompanyName(companyName);
			
			String supplierName=jdbcTemplate.queryForObject(PaymentInformationQueryUtil.GET_SUPPLIER_NAME,new Object[]{objPaymentInformationBean.getSupplierCode()},String.class);
			bean.setSupplierName(supplierName);;
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return bean;
	}


@Override
public List<PaymentInformationBean> showPendingPORs(PaymentInformationBean objPaymentInformationBean) {
	List<PaymentInformationBean> alPendingPaymentInformationList = new ArrayList<>();
	String sSupplierCode = objPaymentInformationBean.getSupplierCode();
	String sFromDate = objPaymentInformationBean.getPiFromDate();
	String sTodate = objPaymentInformationBean.getPiToDate();

	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	String userId = userDetails.getUserId();

	// UserDetail userDetails = (UserDetail)
	// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	// String userDetails="U0001";
	String sCompanyId = getCompanyId(userId);
	try {
		jdbcTemplate = new JdbcTemplate(dataSource);
		String query = "set datestyle to DMY";
		jdbcTemplate.execute(query);
		if (sSupplierCode != "" && sSupplierCode != "select" && sSupplierCode != null) {
			alPendingPaymentInformationList = jdbcTemplate.query(
					PaymentInformationQueryUtil.GET_PENDING_PAYMENT_ORDER_BY_SUPPLIER,
					new Object[] { sSupplierCode }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
		}
		String invoice = "";
		if (alPendingPaymentInformationList.size() > 0) {

			alPendingPaymentInformationList.get(0).setNo(true);
			invoice = alPendingPaymentInformationList.get(0).getInvoiceNo();
			for (PaymentInformationBean obj : alPendingPaymentInformationList) {
				if (!obj.isNo()) {
					if (obj.getInvoiceNo().equalsIgnoreCase(invoice)) {
						obj.setNo(false);
					} else {
						obj.setNo(true);
						invoice = obj.getInvoiceNo();
					}
				}
			}

		}
	} catch (DataAccessException e) {
		e.printStackTrace();
	}
	return alPendingPaymentInformationList;
}
}
