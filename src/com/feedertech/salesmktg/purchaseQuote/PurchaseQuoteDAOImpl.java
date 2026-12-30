package com.feedertech.salesmktg.purchaseQuote;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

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
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Repository
public class PurchaseQuoteDAOImpl implements PurchaseQuoteDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseQuoteDAOImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<PurchaseQuoteBean>();
		try {
			HashMap<String, List<PurchaseQuoteBean>> map = new HashMap<>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());
			map.put("container", getContainer());
			lQuotationBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lQuotationBean;
	}

	@Override
	public List<PurchaseQuoteBean> getQuotationList(int limit, int offset) {
		List<PurchaseQuoteBean> lQuotationBean = new ArrayList<>();
		String query = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			if (userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1253") || userId.equalsIgnoreCase("E1352") || userId.equalsIgnoreCase("E1401")) {
				query = "select * from (select distinct qpp.active,qpp.pol,qpp.pod,case when qpp.customer_id is null or qpp.customer_id ='' then '' "
						+ " else get_company(customer_id) end customer,qpp.terms_of_shipment termsofshipment,qpp.sector sector,a.quotation_no quotationNo, "
						+ " to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,b.vendor_name mloName,case when  null_or_empty(bh.bl_pqno)=false then false else "
						+ " true end isEditable , a.created_dt createDate, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 "
						+ " THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1),'') remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') "
						+ " validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill, edit_quotation_approval as editQuotationApproval from purchase_quotation a join "
						+ " vendor_master b on vendor_id = vendor_code  join purchase_QUOTATION_PORT_PAIR QPP on a.QUOTATION_NO=QPP.QUOTATION_NO "
						+ "left join bill_of_lading_hdr bh on bh.bl_pqno=a.quotation_no  where a.active='Y' and qpp.active='Y' and (get_port_iso(QPP.pol)='THLCH' and (get_port_iso(QPP.pod)='MYPKG' or get_port_iso(QPP.pot)='MYPKG'))  order by a.created_dt desc) a  limit  100";
			} else {
				query = "select * from (select distinct qpp.active,qpp.pol,qpp.pod,case when qpp.customer_id is null or qpp.customer_id ='' then '' "
						+ " else get_company(customer_id) end customer,qpp.terms_of_shipment termsofshipment,qpp.sector sector,a.quotation_no quotationNo, "
						+ " to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,b.vendor_name mloName,case when  null_or_empty(bh.bl_pqno)=false then false else "
						+ " true end isEditable , a.created_dt createDate, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 "
						+ " THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1),'') remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') "
						+ " validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill, edit_quotation_approval as editQuotationApproval from purchase_quotation a join "
						+ " vendor_master b on vendor_id = vendor_code  join purchase_QUOTATION_PORT_PAIR QPP on a.QUOTATION_NO=QPP.QUOTATION_NO "
						+ "left join bill_of_lading_hdr bh on bh.bl_pqno=a.quotation_no  where a.active='Y' and qpp.active='Y'  order by a.created_dt desc) a  limit  100";
			}
			
			lQuotationBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(
					PurchaseQuoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0221","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lQuotationBean;
	}

	@Override
	public List<PurchaseQuoteBean> getQuotation(String quotation) {

		List<PurchaseQuoteBean> lQuotationBean = new ArrayList<>();
		try {
			System.out.println(PurchaseQuoteQueryUtil.GET_QUOTATION + " AND Q.QUOTATION_NO like '" + quotation.toUpperCase() + "%' limit 50");

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.GET_QUOTATION + " AND Q.QUOTATION_NO like '"
					+ quotation.toUpperCase() + "%' limit 50");

			for (Map row : rows) {
				PurchaseQuoteBean bean = new PurchaseQuoteBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				bean.setMloName((String) row.get("mloName"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<PurchaseQuoteBean> getMloMaster() {
		List<PurchaseQuoteBean> lQuotationBean = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.GET_VENDER);

			for (Map row : rows) {

				PurchaseQuoteBean bean = new PurchaseQuoteBean();
				bean.setText((String) row.get("VENDOR_Name"));
				bean.setId((String) row.get("VENDOR_CODE"));
				bean.setCurrencyCode((String) row.get("VENDOR_CURR_CODE"));
				bean.setExchangeRate((String) row.get("exchagerate"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List getSurcharge() {

		List lQuotationBean1 = new ArrayList();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.getSurcharge);
			HashMap map = new HashMap();

			for (Map row : rows) {
				lQuotationBean1.add(row.get("sur_name"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean1;
	}

	@Override
	public List getSurchargeDefault() {

		List lQuotationBean1 = new ArrayList();
		List lQuotationBean5 = new ArrayList();
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.containerQuery);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.getSurcharge_Defalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("Type", row.get("sur_name"));

				for (Map row1 : rows1) {
					map.put(row1.get("container_type"), 0.00);
				}
				lQuotationBean5.add(map);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return lQuotationBean5;
	}

	@Override
	public List getSurchargeNOTDefault() {

		List lQuotationBean1 = new ArrayList();
		List lQuotationBean5 = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.getSurcharge_NDefalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("text", row.get("sur_name"));
				map.put("id", row.get("sur_code"));
				lQuotationBean5.add(row.get("sur_name"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean5;
	}

	@Override
	public List getContainer() {
		List lQuotationBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.containerQuery);

			lQuotationBean.add("TYPE OF CHARGES");
			for (Map row : rows) {

				lQuotationBean.add(row.get("container_type"));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<PurchaseQuoteBean> searchQuoation(PurchaseQuoteBean quotationBean) {
		List<PurchaseQuoteBean> lQuotationBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String query = "";
		try {
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String vendor = quotationBean.getVendor();
			String termsofshipment=quotationBean.getTermsofshipment();
			String sector = quotationBean.getSector();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String customer = quotationBean.getCustomer();
			boolean isactive=quotationBean.isIsactive();

			if (userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1244") || userId.equalsIgnoreCase("E1253") || userId.equalsIgnoreCase("E1352") || userId.equalsIgnoreCase("E1401")) {
				query = "select "
						+ "distinct QPP.ACTIVE,qpp.pol,qpp.pod, case when qpp.customer_id is null or qpp.customer_id ='' then '' else get_company(customer_id) end customer ,a.quotation_no quotationNo,qpp.VALID_TILL, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,"
						+ "b.vendor_name mloName,qpp.terms_of_shipment termsofshipment,qpp.sector sector,a.created_dt createDate, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1),'')  remarks,"
						+ "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom," + "TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill,edit_quotation_approval as editQuotationApproval "
						+ "from purchase_quotation a,vendor_master b,"
						+ " purchase_QUOTATION_PORT_PAIR QPP where  vendor_id = vendor_code " + "AND a.QUOTATION_NO=QPP.QUOTATION_NO and (get_port_iso(QPP.pol)='THLCH' and (get_port_iso(QPP.pod)='MYPKG' or get_port_iso(QPP.pot)='MYPKG')) ";
			} else {
				query = "select "
						+ "distinct QPP.ACTIVE,qpp.pol,qpp.pod, case when qpp.customer_id is null or qpp.customer_id ='' then '' else get_company(customer_id) end customer ,a.quotation_no quotationNo,qpp.VALID_TILL, to_char(a.quotation_dt,'dd/mm/yyyy') quotatondt,"
						+ "b.vendor_name mloName,qpp.terms_of_shipment termsofshipment,qpp.sector sector,a.created_dt createDate, coalesce(substr(coalesce(a.remarks,''),0,(case WHEN strpos(substr(coalesce(a.remarks,''), 1),'<>')=0 THEN length(coalesce(a.remarks,'')) ELSE strpos(substr(coalesce(a.remarks,''), 1),'<>')-1 END)+1),'')  remarks,"
						+ "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom," + "TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill,edit_quotation_approval as editQuotationApproval "
						+ "from purchase_quotation a,vendor_master b,"
						+ " purchase_QUOTATION_PORT_PAIR QPP where  vendor_id = vendor_code " + "AND a.QUOTATION_NO=QPP.QUOTATION_NO ";
			}
			//a.active='Y'  and
			if(!isactive){
				//query = query + " AND QPP.ACTIVE='N'";
				query = query + " AND (a.active='N' or QPP.ACTIVE='N')";
			}else{
				query = query + " AND a.active='Y' AND QPP.ACTIVE='Y'";
			}
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(a.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}

			if (!"".equals(vendor) && vendor != null) {
				query = query + " and a.vendor_id ='" + vendor + "'";
			}
			if (!"".equals(customer) && customer != null) {
				query = query + " and qpp.customer_id ='" + customer + "'";
			}
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				query = query + " AND upper(Qpp.terms_of_shipment) like '%" + termsofshipment.toUpperCase() + "%'";
			}
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}
			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(sector) && sector != null) {
				query = query + " AND QPP.SECTOR in ('" + sector + "')";
			}
			query = query + " order by qpp.VALID_TILL  desc";
			//System.out.println(query);
			lQuotationBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(PurchaseQuoteBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}

	@Override
	public List<Map<String, Object>> exportData(PurchaseQuoteBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String vendor = quotationBean.getVendor();
			String customer = quotationBean.getCustomer();
			String termsofshipment=quotationBean.getTermsofshipment();
			String sector = quotationBean.getSector();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();

			String query = PurchaseQuoteQueryUtil.GET_EXCEL_EXPORT;

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(jv.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND JPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND JPP.POD='" + pod + "' ";
			}
			
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				query = query + " AND upper(JPP.terms_of_shipment) like '%" + termsofshipment.toUpperCase() + "%'";
			}
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(POL)='" + poliso + "' ";
			}
			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND get_port_iso(POD)='" + podiso + "' ";
			}
			if (!"".equals(sector) && sector != null) {
				query = query + " AND SECTOR in ('" + sector + "')";
			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and JPP.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and JPP.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}

			if (!"".equals(vendor) && vendor != null) {
				query = query + " and jv.vendor_id ='" + vendor + "'";
			}
			if (!"".equals(customer) && customer != null) {
				query = query + " and JPP.customer_id ='" + customer + "'";
			}
			query = query + " order by JPP.VALID_TILL  desc";

			rows = jdbcTemplate.queryForList(query);
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

	}

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	@Transactional
	@Override
	public List<PurchaseQuoteBean> saveQuotationHeader(PurchaseQuoteBean lQuotationBean) throws Exception {

		String quotationNo = generateQuotationNo();
		System.out.println("--------------" + quotationNo);
		List<PurchaseQuoteBean> list = new ArrayList<>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			String issueDate = lQuotationBean.getDataOfIssue();
			String vendor = lQuotationBean.getVendor();
			String paymentTerms = lQuotationBean.getPaymentTerms();
			String paymentMode = lQuotationBean.getPaymentMode();
			String remarks = lQuotationBean.getRemarks();
			String currencyCode = lQuotationBean.getCurrency();
			String exchangeRate = lQuotationBean.getExchangeRate();
			boolean isVeresk = lQuotationBean.isVeresk();
			String voyage=checkData(lQuotationBean.getVoyage());
			String vessel=checkData(lQuotationBean.getVessel());
			String quotationType=checkData(lQuotationBean.getQuotationType());
			String portCode = lQuotationBean.getPortCode();
			boolean marsa = lQuotationBean.isGfs();
			String indiaPortId = lQuotationBean.getIndiaPort();
			String containerType = lQuotationBean.getContainerType();
			//boolean isPrmoc = lQuotationBean.isPrmoc();

			if(!quotationType.equals("ONEOFF")){
				voyage="";
				vessel="";
			}
		 

			jdbcTemplate.update(PurchaseQuoteQueryUtil.insertQuotationQuery, new Object[] { quotationNo, issueDate, vendor, Integer.parseInt(checkIntegrData(paymentTerms)),
					paymentMode, remarks, currencyCode, exchangeRate, userId, "Y" ,isVeresk,quotationType,vessel,voyage,marsa,indiaPortId,containerType});
			
		    UserLog userLog = userlogDao.userLogForInsert(lQuotationBean, quotationNo, userDetails.getUserId());
		    auditLogDao.auditLogForInsert(lQuotationBean, userLog, null);	
			saveQuotationPortPair(lQuotationBean, quotationNo);

			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lQuotationBean);
		return list;
	}

	@Override
	public List<PurchaseQuoteBean> updateQuotationHeader(PurchaseQuoteBean lQuotationBean) throws Exception{

		String quotationNo = lQuotationBean.getQuotationNo();
		String Type = "edit";
		PurchaseQuoteBean oldBean =  editQuotationSummarynew(quotationNo,Type );
		List<PurchaseQuoteBean> list = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			String issueDate = lQuotationBean.getDataOfIssue();
			String vendor = lQuotationBean.getVendor();
			System.out.println("Vendor" + vendor);
			String paymentTerms = lQuotationBean.getPaymentTerms();
			String paymentMode = lQuotationBean.getPaymentMode();
			String remarks = lQuotationBean.getRemarks();
			String currencyCode = lQuotationBean.getCurrency();
			String exchangeRate = lQuotationBean.getExchangeRate();
			String updationhistory = lQuotationBean.getUpdationhistory();
			boolean isVeresk=lQuotationBean.isVeresk();
			boolean marsa = lQuotationBean.isGfs();
			String indiaPort=lQuotationBean.getIndiaPort();
			//boolean isPrmoc=lQuotationBean.isPrmoc();

			String voyage=checkData(lQuotationBean.getVoyage());
			String vessel=checkData(lQuotationBean.getVessel());
			String quotationType=checkData(lQuotationBean.getQuotationType());
			String containerType = checkData(lQuotationBean.getContainerType());

			if(!quotationType.equals("ONEOFF")){
				voyage="";
				vessel="";
			}
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());

			remarks = checkData(remarks) + " " + checkData(updationhistory) + " <> M.D: " + strDate + " M.B: " + userId
					+ checkData(lQuotationBean.getValidRemarks());


			jdbcTemplate.update(PurchaseQuoteQueryUtil.updateQuotationQuery, new Object[] { issueDate,exchangeRate, Integer.parseInt(paymentTerms), paymentMode, remarks,vendor,
					currencyCode, userId,isVeresk,quotationType,vessel,voyage,indiaPort,marsa,containerType,quotationNo });
			
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, lQuotationBean, quotationNo, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, lQuotationBean, userLog, null);
			
			jdbcTemplate.update(PurchaseQuoteQueryUtil.deleteCharges , new Object[] { quotationNo });

			jdbcTemplate.update(PurchaseQuoteQueryUtil.deletePortPair, new Object[] { quotationNo });

			saveQuotationPortPair(lQuotationBean, quotationNo);
			

			lQuotationBean.setQuotationNo(quotationNo);
			
			 jdbcTemplate.update(PurchaseQuoteQueryUtil.STATUS_ON_UPDATE, new Object[] {quotationNo});
			 
				
			 try{
				 
				/* String  estimateCode =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.EST_CODE ,new Object[] {quotationNo},String.class);

				 if(estimateCode != null && estimateCode !=""){
					 
					 PurchaseQuoteBean quotationBean= new PurchaseQuoteBean();
					 
					 String query = " and purchase_quot like '%" + quotationNo + "%' order by created_on desc limit 1";
					 
					 quotationBean = jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.GET_EST_DTL + query,new Object[] {estimateCode}, new BeanPropertyRowMapper<>(PurchaseQuoteBean.class));
					 
					 if(quotationBean.getCompanyCode().equals("C0001")){
						 
						 String voyageId = quotationBean.getVoyage();
						 String pol = quotationBean.getPortCode();
						 String polSequence = String.valueOf(quotationBean.getPortSequence());
						 
						 SlotCostEstimatePass(voyageId,pol,polSequence);
					 }
					 
				 }
				    */
			 }catch(Exception e){
				 e.printStackTrace();
			 }

			 
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lQuotationBean);
		return list;
	}


	public void saveQuotationPortPair(PurchaseQuoteBean lQuotationBean, String quotationNo) throws Exception{
		try {
			ArrayList tableData = lQuotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");

				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					   k = jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.GET_PORT_PAIR_EXIST,new Object[]{quotationNo}, Integer.class);
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					boolean flag = insertQuotationCharges(quotationNo, k + 1, handsonData, 1);

					if (flag) {
						insertQuotationPortPair(objchargesDetails,lQuotationBean, quotationNo, k + 1);
					}

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void  insertQuotationPortPair(HashMap quotationDetail,PurchaseQuoteBean obj, String quotationNo, int qppId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String validFromDate = null;
	//	PurchaseQuoteBean objPurchaseQuoteResultBean = new PurchaseQuoteBean();
		try {

			String subValidTo=null,subValidFrom=null;
			if(!checkData((String) quotationDetail.get("subValidfroms")).isEmpty()){
				subValidFrom=(String) quotationDetail.get("subValidfroms");
			}
			if(!checkData((String) quotationDetail.get("subValidTos")).isEmpty()){
				subValidTo=(String) quotationDetail.get("subValidTos");
			}
			String issueDate = obj.getDataOfIssue();
			String vendor = obj.getVendor();
			String paymentTerms = obj.getPaymentTerms();
			String paymentMode = obj.getPaymentMode();
			String remarks = obj.getRemarks();
			String currencyCode = obj.getCurrency();
			String exchangeRate = obj.getExchangeRate();
			
			obj.setDataOfIssue(issueDate);
			obj.setVendor(vendor);
			obj.setPaymentTerms(paymentTerms);
			obj.setPaymentMode(paymentMode);
			obj.setRemarks(remarks);
			obj.setCurrency(currencyCode);
			obj.setExchangeRate(exchangeRate);
			obj.setExchangeRate(exchangeRate);
			obj.setQpp_id(qppId);
			obj.setQuotationNo(quotationNo);
			obj.setPol((String)quotationDetail.get("pol"));
			obj.setPod((String)quotationDetail.get("pod"));
			obj.setTermsofshipment((String)quotationDetail.get("termsofshipment"));
			obj.setSectorName((String)quotationDetail.get("service"));
			obj.setValidTo(subValidTo);
			obj.setValidFrom(subValidFrom);
			obj.setCustomer((String) quotationDetail.get("customer"));
			obj.setPortCode((String) quotationDetail.get("portCode"));
			
			//boolean flag = true;
			//List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.checkDuplicateId);
			/*int count =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.checkDuplicateId,  new Object[] {obj.getSectorName(),obj.getCustomer(),obj.getPol(),obj.getPod(),obj.getValidFrom(),obj.getValidTo()},Integer.class);
		
			if (count== 0) {*/
			
			jdbcTemplate.update(
					PurchaseQuoteQueryUtil.insertQuotationPortPair,
					new Object[] { qppId, quotationNo, 0, checkData((String) quotationDetail.get("pol")), checkData((String) quotationDetail.get("pod")), null,
							checkData((String) quotationDetail.get("service")), "SOC",subValidFrom,
							subValidTo, checkData((String) quotationDetail.get("termsofshipment")),checkData((String) quotationDetail.get("customer")),checkData((String) quotationDetail.get("portCode")) });
			String wherecon="";
			if(obj.getQuotationType().equals("ONEOFF")){
				wherecon=wherecon+" and vessel='"+obj.getVessel()+"'";
				wherecon=wherecon+" and voyage='"+obj.getVoyage()+"'";
			}
			wherecon=wherecon+")";

			/*jdbcTemplate.update(
					PurchaseQuoteQueryUtil.FIND_PERIOUS_QUOT+wherecon,
					new Object[] { quotationNo,checkData((String) quotationDetail.get("pol")),
							checkData((String) quotationDetail.get("pod")),quotationNo,userDetails.getUserId(),quotationNo,qppId,obj.getVendor(), checkData((String) quotationDetail.get("service")), checkData((String) quotationDetail.get("pol")),
							checkData((String) quotationDetail.get("pod")),checkData((String) quotationDetail.get("customer")),
							subValidFrom, subValidTo,obj.isVeresk(),obj.isGfs(),obj.getQuotationType()});*/
		
			
			 
			System.out.println("log 2+++++++");
			     UserLog userLog1 = userlogDao.userLogForInsert(obj, quotationNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(obj, userLog1, null);

			
			/*}
			else  {
				objPurchaseQuoteResultBean.setMessage("Already in list");
				//objPurchaseQuoteResultBean.set(false);
			}*/
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		
	}
	
	@Override
	public String getcheckvendorexists(String vendor) {
		String vendorcode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.CHECK_VENDOR_CODE, new Object[] {vendor,vendor});	 
		for (Map row : rows) {
			vendorcode = checkData(String.valueOf(row.get("VENDOR_CODE")));
		}

		return vendorcode;
	}

	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;
             PurchaseQuoteChargesBean objBean = new PurchaseQuoteChargesBean();
		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);

				if (surName != null && !surchargeCode.isEmpty()) {

					double quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
					double quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
					double quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
					double quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
					double quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
					double quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;
					String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));
					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0)
							|| (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0) || (quantityValue_R40 != 0.0)
							|| (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0) || nilvalue.equals("NIL")) {

						flag = true;
						if (nilvalue.equals("NIL")) {
							quantityValue_M20 = -1;
							quantityValue_M40 = -1;
							quantityValue_M45 = -1;
							quantityValue_D20 = -1;
							quantityValue_D40 = -1;
							quantityValue_D45 = -1;
						}
						objBean.setM20(quantityValue_M20);
						objBean.setM40(quantityValue_M40);
						objBean.setM45(quantityValue_M45);
						objBean.setD20(quantityValue_D20);
						objBean.setD40(quantityValue_D40);
						objBean.setD45(quantityValue_D45);
						objBean.setOog20(quantityValue_OOG20);
						objBean.setOog40(quantityValue_OOG40);
						objBean.setR20(quantityValue_R20);
						objBean.setR40(quantityValue_R40);
						objBean.setRi20(quantityValue_RI20);
						objBean.setRi40(quantityValue_RI40);
						objBean.setSurName(surName);
						
						
						jdbcTemplate.update(PurchaseQuoteQueryUtil.insertQuotationChargesQuery, new Object[] { quotationNumber, qppId, surchargeCode,
								quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
								quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
								quantityValue_RI40, nilvalue });
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					    UserLog userLog = userlogDao.userLogForInsert(objBean, quotationNumber, userDetails.getUserId());
				     	auditLogDao.auditLogForInsert(objBean, userLog, null);
			
					}

				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value.trim();
			double val=Double.parseDouble(value);
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}
	
	public String checkIntegrData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0" : value.trim();
			int val=Integer.parseInt(value);
		} catch (Exception e) {

			return "0";
		}

		return value;
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}


	public PurchaseQuoteBean editQuotationSummarynew(String quotation, String Type) {
		PurchaseQuoteBean lQuotationBean = new PurchaseQuoteBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.fetchQuotHeader_edit, new Object[] { quotation, quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotationdt")));
				lQuotationBean.setPaymentTerms(checkData(String.valueOf(row.get("payment_terms")).trim()));
				lQuotationBean.setPaymentMode(checkData((String) row.get("payment_mode")).trim());
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setCurrency(checkData((String) row.get("currency_code")));
				lQuotationBean.setExchangeRate(checkData((String) row.get("RATE")));
				lQuotationBean.setVendor(checkData((String) row.get("vendor_id")));
				lQuotationBean.setUpdationhistory(checkData((String) row.get("updation_history")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));   
				lQuotationBean.setFiles(fetchFileName(quotation));
			}
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		return lQuotationBean;
	}
	@Override
	public List<PurchaseQuoteBean> editQuotationSummary(String quotation, String Type) {
		List<PurchaseQuoteBean> list = new ArrayList<>();
		PurchaseQuoteBean lQuotationBean = new PurchaseQuoteBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.fetchQuotHeader, new Object[] { quotation, quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotationdt")));
				lQuotationBean.setMloCode(checkData((String) row.get("vendor_name")));
				lQuotationBean.setPaymentTerms(checkData(String.valueOf(row.get("payment_terms")).trim()));
				lQuotationBean.setPaymentMode(checkData((String) row.get("payment_mode")).trim());
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setCurrency(checkData((String) row.get("currency_code")));
				lQuotationBean.setExchangeRate(checkData((String) row.get("RATE")));
				lQuotationBean.setMlo(checkData((String) row.get("vendor_code")));
				lQuotationBean.setUpdationhistory(checkData((String) row.get("updation_history")));
				lQuotationBean.setVeresk(Boolean.parseBoolean(checkData(String.valueOf(row.get("is_veresk")))));
				lQuotationBean.setPrmoc(Boolean.parseBoolean(checkData(String.valueOf(row.get("is_prmoc")))));
				lQuotationBean.setGfs(Boolean.parseBoolean(checkData(String.valueOf(row.get("is_gfs")))));
				lQuotationBean.setIndiaPort(checkData((String) row.get("india_port")));
				lQuotationBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lQuotationBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
				lQuotationBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lQuotationBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setContainerType(checkData((String) row.get("containerType")));
				lQuotationBean.setFiles(fetchFileName(quotation));
				PurchaseQuoteResultBean purchaseQuoteResultBean	=ckeckEstimateDone(quotation);
				if(purchaseQuoteResultBean.getQuoteCount()>0){
					lQuotationBean.setApproveby("Y");
				}
				
			 
			}
			editQuotationDetails(quotation, lQuotationBean, Type);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public List<PurchaseQuoteBean> quotfrompurSummary(String quotation) {
		List<PurchaseQuoteBean> list = new ArrayList<>();
		PurchaseQuoteBean lQuotationBean = new PurchaseQuoteBean();
		try {
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(strDate);
				lQuotationBean.setMloCode("V00621");  
				lQuotationBean.setPaymentTerms("1");
				lQuotationBean.setPaymentMode("Days");
				lQuotationBean.setRemarks("");
				lQuotationBean.setCurrency("USD");
				lQuotationBean.setExchangeRate("1");
				lQuotationBean.setMlo("V00621");
		 
				quotfrompurSummaryDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	public void quotfrompurSummaryDetails(String quotation, PurchaseQuoteBean bean) {
		ArrayList<PurchaseQuoteBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.GET_QUOT_PORT_PAIR, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				PurchaseQuoteBean lQuotationBean = new PurchaseQuoteBean();
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector"))); 
				lQuotationBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lQuotationBean.setCustomer(checkData((String) row.get("mlo_id"))); 			 
				ArrayList hadson = new ArrayList();

				ArrayList hanson = quotpurHandSon(quotation, lQuotationBean);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				PurchaseQuoteBean be = new PurchaseQuoteBean();
				be.setChargesDetails(list);
				ArrayList<PurchaseQuoteBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}


	public String checkData(String value) {
		try{
			value = value == null || value.isEmpty() || value.equals("null") || value.isEmpty()? "" : value.trim();	
		}catch(Exception  e){
			value="";
		}
		
		return value;
	}
	public String checkInvoiceGenerated(String quotation,PurchaseQuoteBean  lQuotationBean) {
		String sailingdt = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.GET_SAILING_DT, new Object[] { quotation, lQuotationBean.getPol(), lQuotationBean.getPod() });
		for (Map row : rows) {
			sailingdt = String.valueOf(row.get("sailing_dt"));
			lQuotationBean.setSailingDt(String.valueOf(row.get("sailing_dt")));
			
		}

		return sailingdt;
	}

	public void editQuotationDetails(String quotation, PurchaseQuoteBean bean, String Type) {
		ArrayList<PurchaseQuoteBean> list = new ArrayList<>();
		try {
			String query =PurchaseQuoteQueryUtil.fetchPortPairView;
			if(Type.equals("edit")){
				query=query+ " and a.active='Y'";
			}
			query=query+ " order by a.qpp_id";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				PurchaseQuoteBean lQuotationBean = new PurchaseQuoteBean();
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector")));
				lQuotationBean.setSectorName(checkData((String) row.get("sector_name")));
				lQuotationBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lQuotationBean.setCustomer(checkData((String) row.get("customer_id")));
				lQuotationBean.setCustomerName(checkData((String) row.get("mlo_short_name")));
				lQuotationBean.setPortCode(checkData((String) row.get("origin")));
				 
				lQuotationBean.setApproved("N");
			    String countLad = jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.CHECK_LadenCount,new Object[] { quotation },String.class);

			    if(Integer.parseInt(countLad) > 0 || Integer.parseInt(String.valueOf(row.get("countofestimation")))>0){
					lQuotationBean.setApproved("Y");
					lQuotationBean.setApprovedCharges(checkData((String) row.get("approvedCharges")));
				}
				lQuotationBean.setSailingDt(checkData((String) row.get("sailing_dt")));
				
				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(quotation, lQuotationBean, i, Type);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				PurchaseQuoteBean be = new PurchaseQuoteBean();
				be.setChargesDetails(list);
				ArrayList<PurchaseQuoteBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String quotation, PurchaseQuoteBean lQuotationBean, int chargedet, String Type) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSon(quotation, lQuotationBean, 1, Type);

		return result;

	}

	public ArrayList editQuotationHandSon(String quotation, PurchaseQuoteBean lQuotationBean, int transId, String Type) {
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.editquotationChargesQuery, new Object[] { quotation,
					lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = (String) row.get("sur_name");
				if (Type.equals("view")) {

					System.out.println(String.valueOf(row.get("NIL_VAL")));
					map = new HashMap();
					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}

				} else {
					map.put("Type", row.get("sur_name"));
					map.put("M20", row.get("M20"));
					map.put("M40", row.get("M40"));
					map.put("M45", row.get("M45"));
					map.put("D45", row.get("D45"));
					map.put("D20", row.get("D20"));
					map.put("D40", row.get("D40"));
					map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

				}
				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	
	public ArrayList quotpurHandSon(String quotation, PurchaseQuoteBean lQuotationBean) {
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PurchaseQuoteQueryUtil.GET_CHARGES_SUR, new Object[] { quotation,
					lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = (String) row.get("sur_name");
				 
					map.put("Type", row.get("sur_name"));
					map.put("M20", row.get("M20"));
					map.put("M40", row.get("M40"));
					map.put("M45", row.get("M45"));
					map.put("D45", row.get("D45"));
					map.put("D20", row.get("D20"));
					map.put("D40", row.get("D40"));
					map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
 
				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	@Override
	public void deleteQuotation(String quotation) {
		PurchaseQuoteBean objbean = editQuotationSummarynew(quotation , "edit");
		// jdbcTemplate.update(PurchaseQuoteQueryUtil.deleteCharges, new
		// Object[] { quotation });
		// jdbcTemplate.update(PurchaseQuoteQueryUtil.deletePortPair, new
		// Object[] { quotation });
		jdbcTemplate.update(PurchaseQuoteQueryUtil.deleteQuotation, new Object[] { quotation });
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		UserLog userLog = userlogDao.userLogForDelete(objbean,objbean.getQuotationNo(), userDetails.getUserId());
	}
	 
	private List<QuotationFileBean> fetchFileName(String quotationNo) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotationNo;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	QuotationFileBean bean=new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath("/MARSALINER/"+filepath);
						bean.setQuotation(quotationNo);
						quotCharges.add(bean);
			           
			        }
			    }
		}
			 
			
/*
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.GET_Files, new Object[] { quotationNo });
			for (Map row : rows) {
				QuotationFileBean bean=new QuotationFileBean();
				bean.setFilename(String.valueOf(row.get("file_name")).trim());
				bean.setQuotation(quotationNo);
				quotCharges.add(bean);
			}*/

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	@Override
	public Double getExchangerate(String currency) {
		Double exchangerate=1.0;
		try {
			exchangerate = jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.GET_EXCHANGE_RATE,new Object[]{currency}, Double.class);
			} catch (DataAccessException e) {
			
		}
		return exchangerate;
	}
	
	
	@Override
	public PurchaseQuoteResultBean ckeckEstimateDone(String quotationNo) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean	= new PurchaseQuoteResultBean();
		
		PurchaseQuoteBean purchaseQuoteBean =new PurchaseQuoteBean();
		String estimateCode =null;
		
		try{
			
					
			String query =" where purchase_quot like '%" + quotationNo + "%'"; 
			
			String query1 =" inner join estimates eh on eh.estimate_code=ed.estimatecode where purchase_quot like '%" + quotationNo + "%' order by created_on desc limit 1"; 

			
		     String count =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.CHECK_QUOTATION + query,String.class);
		     
		     if(Integer.parseInt(count) > 0){
		    	 
			      estimateCode =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.ESTIMATE_CODE + query1,String.class);
		     }
		     
		     String  approvalStatus =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.CHECK_APPROVAL ,new Object[] {quotationNo},String.class);
		     
		     String  approvalStatusDate =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.CHECK_APPROVAL_DATE ,new Object[] {quotationNo},String.class);
		     
		     String  estimateCodeInPurQuote =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.SELECT_EST_CODE ,new Object[] {quotationNo},String.class);
		     
		     purchaseQuoteResultBean.setQuoteCount(Integer.parseInt(count));
		     purchaseQuoteResultBean.setApprovalStatus(approvalStatus);
		     purchaseQuoteResultBean.setEstimateCode(estimateCode);
		     purchaseQuoteResultBean.setEstimateCodeInPurQuote(estimateCodeInPurQuote);
		     purchaseQuoteResultBean.setApprovalStatusDate(approvalStatusDate);
			
		}catch (Exception e){
			e.printStackTrace();
		}

		return purchaseQuoteResultBean;
		
		
	}
	
	
	@Override
	public PurchaseQuoteResultBean sendMailForRequest(String quotationNo,HttpServletRequest request) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean	= new PurchaseQuoteResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String approve = "Approve";
		String reject = "Reject";
		
		try{
			
			
				try {
					
					String toMail = null;
					String empName = "";
					String deptName = "";
					String url = "";
					String url1 = "";
					Email email = new Email();
						
					 //url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()+"/app/PurchaseQuote/editRequestapprove?id=" + quotationNo;
					    
			   		// url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()+"/app/PurchaseQuote/editRequestreject?id=" + quotationNo;
					
					 empName =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.EMP_NAME,  new Object[] {userDetails.getUserId()},String.class);
						
 					
					toMail = "appsupport@marsaocean.com";
					
					String senderName = empName;
				  //  Integer count1 =   jdbcTemplate.queryForInt(PurchaseQuoteQueryUtil.CHECK_MAIL, new Object[] {userDetails.getUserId()},Integer.class);

					String sFromAddress =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.email,  new Object[] {userDetails.getUserId()},String.class);

					if(sFromAddress == null){
						
						sFromAddress = "appsupport@marsaocean.com";
						senderName ="Marsa";

					}
					
							
					email.setFromEmailAddress(sFromAddress);

					String[] toEmailIds = {toMail};
					email.setToEmailAddress(toEmailIds);

					email.setSubject("Purchase Quotation Edit Approval ("+quotationNo+ ") - " + empName );
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");
					
					sb.append("<div>Dear Puri,</div><br>");
					
					sb.append(
							"<div style=\"width:100%\">Kindly approve to edit purchase quotation ("+quotationNo+") . It was already estimated in Estimates Third Party. " + "</b></div><br><br>");
					

					sb.append("</body></html>");
			
					sb.append("<br>");
					sb.append("<div>Best Regards,</div>");
					String emp = senderName;
					sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

					email.setBodyHtml(sb.toString());
					
					MailUtility.sendMail(email, "");
					
					
					String  estimateCode = null;
					try{
						String query1 =" inner join estimates eh on eh.estimate_code=ed.estimatecode where purchase_quot like '%" + quotationNo + "%' order by created_on desc limit 1"; 

						 estimateCode =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.ESTIMATE_CODE + query1,String.class);
					}
					catch (Exception e){
						e.printStackTrace();
					}
					
				  jdbcTemplate.update(PurchaseQuoteQueryUtil.PENDING_STATUS, new Object[] {estimateCode,quotationNo});
				  
				  
			
				} catch (Exception e) {
						e.printStackTrace();
				}
			
			
		}catch (Exception e){
			e.printStackTrace();
		}

		return purchaseQuoteResultBean;
		
		
	}
	
	

	@Override
	public PurchaseQuoteResultBean editRequestapprove(String quotationNo,HttpServletRequest request) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean	= new PurchaseQuoteResultBean();
		
		try{
			
			
		     String  approvalStatus =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.CHECK_APPROVAL ,new Object[] {quotationNo},String.class);
			
		     String  empId =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.GET_USER ,new Object[] {quotationNo},String.class);

		     
		    String toMail =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.email,  new Object[] {empId},String.class);

		    if(toMail==null){
		    	
		    	toMail = "marsafeeders@gmail.com";
		    }
		     
			if(approvalStatus.equalsIgnoreCase("Pending") || approvalStatus.equalsIgnoreCase("Rejected")){
		
			  
		      jdbcTemplate.update(PurchaseQuoteQueryUtil.APROVE_STATUS, new Object[] {quotationNo});
		      
		      
			  purchaseQuoteResultBean = sendMailForUserApproveInfo(quotationNo,toMail);


			}
			else{
			    	
				 purchaseQuoteResultBean.setErrorMessage("Already Approved");
			}
			
		}catch (Exception e){
			e.printStackTrace();
		}

		return purchaseQuoteResultBean;
		
	}
	
	
	@Override
	public PurchaseQuoteResultBean editRequestreject(String quotationNo,HttpServletRequest request) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean	= new PurchaseQuoteResultBean();
		
		try{
			
			
			  String  approvalStatus =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.CHECK_APPROVAL ,new Object[] {quotationNo},String.class);
			  

			    String  empId =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.GET_USER ,new Object[] {quotationNo},String.class);
			     
			    String toMail =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.email,  new Object[] {empId},String.class);

			    if(toMail==null){
			    	
			    	toMail = "marsafeeders@gmail.com";
			    }
			    
			  
		      jdbcTemplate.update(PurchaseQuoteQueryUtil.REJECT_STATUS, new Object[] {quotationNo});
		      
			  purchaseQuoteResultBean = sendMailForUserRejectInfo(quotationNo,toMail);

			
		}catch (Exception e){
			e.printStackTrace();
		}

		return purchaseQuoteResultBean;
		
		
	}
	

	public PurchaseQuoteResultBean sendMailForUserApproveInfo(String quotationNo,String toMail) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean	= new PurchaseQuoteResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		try{
			
			
				try {
					
						//String agentName =   jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME,  new Object[] {agentCorrectionBean.getAgent()},String.class);

							Email email = new Email();
							
						    String  empId =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.GET_USER ,new Object[] {quotationNo},String.class);
							
							String  empName =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.EMP_NAME,  new Object[] {empId},String.class);

							//String emailEmp =   jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email,  new Object[] {agentCorrectionBean.getAgent()},String.class);
							
							//String sFromAddress = "support@paragondynamics.in";
							
						    String sFromAddress = "appsupport@marsaocean.com";
							
							email.setFromEmailAddress(sFromAddress);
							
							String[] toEmailIds = {toMail};
							email.setToEmailAddress(toEmailIds);

							email.setSubject("Purchase Quotation Edit Approval ("+quotationNo+")- Approved");
							StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");
				
					
					sb.append("<div>Dear "+  empName+",</div><br>");	
					
					sb.append("<div style=\"width:100%\">Purchase quotation edit approval request has been approved. Please try to edit purchase quotation" + "</b></div><br><br>");

					sb.append("</body></html>");


					sb.append("<br>");
					sb.append("<div>Best Regards,</div>");
					String emp = "Marsa";
					sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

					email.setBodyHtml(sb.toString());
				
					
						MailUtility.sendMail(email, "");

					

					} catch (Exception e) {
						e.printStackTrace();
				}
			
			
		}catch (Exception e){
			e.printStackTrace();
		}

		return purchaseQuoteResultBean;
		
		
	}
	

	public PurchaseQuoteResultBean sendMailForUserRejectInfo(String quotationNo,String toMail) {
		
		PurchaseQuoteResultBean purchaseQuoteResultBean	= new PurchaseQuoteResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try{
			
			
				try {
					
						//String agentName =   jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME,  new Object[] {agentCorrectionBean.getAgent()},String.class);

							Email email = new Email();
					
						    String  empId =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.GET_USER ,new Object[] {quotationNo},String.class);

							String  empName =   jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.EMP_NAME,  new Object[] {empId},String.class);

							//String emailEmp =   jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email,  new Object[] {agentCorrectionBean.getAgent()},String.class);
							
							//String sFromAddress = "support@paragondynamics.in";
							
						    String sFromAddress = "appsupport@marsaocean.com";
							
							email.setFromEmailAddress(sFromAddress);
							
							String[] toEmailIds = {toMail};
							email.setToEmailAddress(toEmailIds);

							email.setSubject("Purchase Quotation Edit Approval ("+quotationNo+") - Rejected");
							StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");
				
					sb.append("<div>Dear "+empName+",</div><br>");	
					
					sb.append("<div style=\"width:100%\">Purchase quotation edit approval request has been rejected." + "</b></div><br><br>");

					sb.append("</body></html>");


					sb.append("<br>");
					sb.append("<div>Best Regards,</div>");
					String emp = "Marsa";
					sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

					email.setBodyHtml(sb.toString());
					
						MailUtility.sendMail(email, "");
					

					} catch (Exception e) {
						e.printStackTrace();
				}
			
			
		}catch (Exception e){
			e.printStackTrace();
		}

		return purchaseQuoteResultBean;
		
		
	}
	private void SlotCostEstimatePass(String sVoyage, String sPort, String sPortSeq) {/*
		 DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			
		try{
			List<List<Map<String, Object>>> list=new ArrayList<>();
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.GET_FLS_PORT_PAIR, new Object[] { sVoyage,sPort,sPortSeq });
			
			for (Map<String, Object> row1 : rows1) {
				String pol =CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pol")));
				String   pod=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod")));	
				String   pol_seq=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("port_sequence")));
				String   pod_seq=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod_seq")));	
				  
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.getEstSlotCostCA,
						new Object[] { sVoyage,pol,pod });
				
			//	list.add(rows);
				
			
				if (rows != null && rows.size() > 0) {
			//for (int i = 0; i < list.size(); i++) {
				

					for (Map<String, Object> data : rows) {
						
						int CheckEstAmt= 0;
						 Double getEstAmt= 0.0;
						 Double currentSlotAmt= 0.0;
						 String vessel="",sector="";
						 
						 currentSlotAmt=returnEmptyForDouble(String.valueOf(data.get("bcamount")));
					 	
							  
					  List<Map<String, Object>>  estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountSlot, new Object[] {  sVoyage,pol,pol_seq.trim(),pod,pod_seq.trim()  }); 
							for (Map row : estRows) {
								CheckEstAmt =  Integer.parseInt(String.valueOf(row.get("cnt"))) ;
							}
						
							if( CheckEstAmt > 0){
								 List<Map<String, Object>>  estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtSlot, new Object[] {   sVoyage,pol,pol_seq.trim(),pod,pod_seq.trim() }); 
									for (Map row : estAmtRows) {
										   getEstAmt=   Double.parseDouble(String.valueOf(row.get("debit"))) ;
									}
										 
									String drAccountHead ="",crAccountHead="";
									if( currentSlotAmt - getEstAmt > 0 || currentSlotAmt - getEstAmt < 0) {
										
										drAccountHead = "50000003";
										crAccountHead = "20050003";
										
										 List<Map<String, Object>>  getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] {   sVoyage }); 
											for (Map row : getvslSectorDet) {
												vessel=   String.valueOf(row.get("vessel_id"))  ;
												sector=    String.valueOf(row.get("sector_id"))  ;
											}
										
										
									 int iJvDtlCount =0;
									 String journalNo= generateJournalNumber("C0001");
										String refernceNo = getRefernceNo("C0001", journalNo);
										
										   Date date = new Date();
									        System.out.println(sdf.format(date));
									        
										jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNo, sdf.format(date),
												"Estimate accounting- "+sVoyage, "M001", "C0001", refernceNo });
									
									iJvDtlCount++;
									jdbcTemplate.update(
											EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
											new Object[] { journalNo, drAccountHead, "USD", 1,
													currentSlotAmt - getEstAmt, 0, "NET SLOT COST FOR -  "+sVoyage, null,
													sVoyage,
													vessel, sector, "5000",
													currentSlotAmt - getEstAmt, 0, iJvDtlCount, 
													null, null, pol, null, null, null, null, null,
													"C0001", null, null, null, pol_seq.trim(), refernceNo,pod,pod_seq.trim(),null });
									iJvDtlCount++;
									jdbcTemplate.update(
											EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
											new Object[] { journalNo, crAccountHead, "USD", 1, 0,
													currentSlotAmt - getEstAmt, "NET SLOT COST FOR -  "+sVoyage, null,
													sVoyage,
													vessel, sector, "2005", 0,
													currentSlotAmt - getEstAmt, iJvDtlCount, null, null, pol,
													null, null, null, null, null,
													"C0001", null, null, null,pol_seq.trim(), refernceNo,pod,pod_seq.trim(),null });

									jdbcTemplate.update(
											EstimatesQueryUtil.updateEstimatesSlot,
											new Object[] { journalNo,sVoyage,pol,pol_seq.trim(),pod,pod_seq.trim() });
									}
							}

					}
				//}
			}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	*/}
	
	public static double returnEmptyForDouble(String inputString) {
		double s = 0.0;
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = 0.0;
		} else {
			s=Double.parseDouble(inputString);
		}
		return s;
	}
	
	 public String generateJournalNumber(String sCompanyCode) {
		 

		  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
		  String AUTO_GEN_PG_JOURNAL_NO_SIN ="SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),8,?)|| "
					+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),4,'0') END AS JOURNAL_NO "
					+ "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";

		  String  AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),6,?)|| "
					+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),6)) as int)+1 as text),4,'0') END AS JOURNAL_NO "
					+ "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";
		  
		  AUTO_GEN_PG_JOURNAL_NO ="select 'JVT16' || nextval('JOURNALVOUCHER_HDR_seq') JOURNAL_NO";
		  String sLocnName="";
		  String journalNo = "";
		  try{
			  System.out.println(sCompanyCode);
			 
			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID,new Object[]{sCompanyCode});

			for(Map<String, Object> rs1:rows1){
				sLocnName = String.valueOf(rs1.get("LOCATION"));
			}
			
			
			  sLocnName = sLocnName.substring(0, 2);



		  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";

		   String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		   sCurrentYear = sCurrentYear.substring(2);

		   if (!sLocnName.equalsIgnoreCase("DU")) {
		    sJVYearWithLike = sLocnName+"JVT" + sCurrentYear + "%";
		    sJVLocn = sLocnName+"JVT";
		    sJVYear = sLocnName+"JVT" + sCurrentYear;
		    sJVstartingNo = sLocnName+"JVT" + sCurrentYear+"00001";

		   
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
			

		   } else {
		    sJVYearWithLike = "JVT" + sCurrentYear + "%";
		    sJVYear = "JVT" + sCurrentYear;
		    sJVLocn = "JVT";
		    sJVstartingNo = "JVT" + sCurrentYear+"00001";


		 
		    
		    List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO);

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
	 
		 

		   }

		  } catch (Exception e) {
			  e.printStackTrace();
		  }
		  return journalNo;
		 }
		 public String getRefernceNo(String sCompanyCode, String journalNumber)   {
			 
			 
		  String refno = "";
		  String GET_OWNERS_COMPANY = "select company_code from owners_company";

			String GET_REF_NO_FEEDER = "select replace( 'MJVT18' || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT18%'";


			String GET_REF_NO_OWNERS ="select replace( 'OJVT18' || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT18%'";

		  try{
			  List<String> lOwnersCompany = new ArrayList<>();
		
		  
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

			for(Map<String, Object> rowVale:rows1){
				  lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
			}



		  if ("C0001".equalsIgnoreCase(sCompanyCode)) {			   

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				

		  } else if (lOwnersCompany.contains(sCompanyCode)) {
			 
				
				rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				
		  } else {
		   refno = journalNumber;
		  }
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return refno;
		 }
	
		 @Override
		 public boolean checkRateForPortPair(String qtNo,String  pol,String  pod,String chrg){
		 	boolean isExists = false;
			try{
				isExists = jdbcTemplate.queryForObject(PurchaseQuoteQueryUtil.checkRateForPortPair,new Object[]{qtNo,pol,pod,chrg},Boolean.class);
		 	}catch(Exception e){
		 		e.printStackTrace();
		 	}
			 return isExists;
		 }
	
}
