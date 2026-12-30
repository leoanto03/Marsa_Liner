package com.feedertech.finance.controlscreen.tsjvtariff;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.transquotnew.TransQuotSelQueryUtil;
import com.google.gson.Gson;

@Repository
public class TSJvTariffDAOImpl implements TSJvTariffDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TSJvTariffDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
 

	@Override
	public List<TSJvTariffBean> search(TSJvTariffBean bean) {
		List<TSJvTariffBean> llist = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String customer = bean.getCustomer();
			String category = bean.getCategory();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String jvtariffNo = bean.getId();
			String poliso = bean.getPoliso();
			String podiso = bean.getPodiso();
			String jvType = bean.getJvType();
			String type = bean.getType();
            String sector=bean.getSector();
			String JV_TARIFF = "SELECT   null_or_empty(verify_flag,'N')  verifyflag,JV_terms_of_shipment termsofshipment,case when is_tbl=true then 'Y' else 'N' end tbl,simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,JV_TARIFF_DT,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTo,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
					+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer)  customer "
					+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
					+ "			INNER JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER  where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%TSJ%' ";

			String JV_TARIFF_CATE = "	SELECT  null_or_empty(verify_flag,'N')  verifyflag,JV_terms_of_shipment termsofshipment,case when is_tbl=true then 'Y' else 'N' end tbl,simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,JV_TARIFF_DT,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTo, JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
					+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName ,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer) jvCategory "
					+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID LEFT JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER "
					+ "			where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%TSJG%'";

			String wherecondi = "";

			if (!checkData(pol).isEmpty()) {
				wherecondi = wherecondi + " AND POL='" + pol + "' ";
			}
			
			if (!checkData(type).isEmpty()) {
				wherecondi = wherecondi + " AND JV_TARIFF.JV_TARIFF_NO like '%" + type + "%' ";
			}else{
				wherecondi = wherecondi + " AND JV_TARIFF.JV_TARIFF_NO not like 'GT%' ";
			}

			

			if (!checkData(pod).isEmpty()) {
				wherecondi = wherecondi + " AND POD='" + pod + "' ";
			}
			if (!checkData(poliso).isEmpty()) {
				wherecondi = wherecondi + " AND get_port_iso(POL)='" + poliso + "' ";
			}

			if (!checkData(podiso).isEmpty()) {
				wherecondi = wherecondi + " AND get_port_iso(POD)='" + podiso + "' ";
			}
			 
			if (!checkData(customer).isEmpty()) {
				wherecondi = wherecondi + " AND upper(CUSTOMER) LIKE  '" + customer.toUpperCase() + "'";

			}

			if (!checkData(category).isEmpty()) {
				wherecondi = wherecondi + " AND upper(CUSTOMER) LIKE  '" + category.toUpperCase() + "'";

			}

			if (!checkData(validFrom).isEmpty()) {
				wherecondi = wherecondi + " and VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}
			  if (!checkData(validTo).isEmpty()) {
				wherecondi = wherecondi + " and (VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy') "
						+ " or VALID_TILL >= " + "to_date('" + validTo + "','dd-mm-yyyy'))";
			} 		 //Added for All Valid JV tariff as on Today excel export
			  else if (checkData(bean.getDownloadOption()).equals("ValidToday")){

				wherecondi = wherecondi + " and COALESCE(VALID_TILL,now()) >= " + "now()";

			} 
			if (!checkData(jvtariffNo).isEmpty()) {
				wherecondi = wherecondi + " and JV_TARIFF.JV_TARIFF_NO like '" + checkData(jvtariffNo).toUpperCase() + "%'";
			}
			if (!checkData(sector).isEmpty()) {
				wherecondi = wherecondi + " AND sector='" + sector + "' ";
			}
			if (!checkData(jvType).isEmpty()) {
				wherecondi = wherecondi + " AND JV_TARIFF.jv_tariff_partner_id='" + jvType + "' ";
			}
			
			String query = "select * from ("+JV_TARIFF + wherecondi + " UNION " + JV_TARIFF_CATE + wherecondi  +") r order by  JV_TARIFF_DT  desc";

			//System.out.println(query);

			llist = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(TSJvTariffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return llist;
	}
	@Override
	public List<TSJvTariffBean> selectTariff(TSJvTariffBean bean) {
		List<TSJvTariffBean> lJvTariffBean = new ArrayList<>();
		try {

			String customer = bean.getCustomer();
			String category = bean.getCategory();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String jvtariffNo = bean.getId();
		 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			String sCurrentdate = sdf.format(new Date());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location="";
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
		
			for (Map row : rows1) {
				location=checkData(String.valueOf(row.get("company_code"))).trim();			
			}

			
			String JV_TARIFF = "SELECT get_company(slot) sSlots,JV_TARIFF.JV_TARIFF_NO,remarks,valid_till,JV_TARIFF_PORT_PAIR.Jvt_ID,to_char(VALID_FROM,'dd/mm/yyyy')  validFrom,to_char(VALID_TIll,'dd/mm/yyyy') validTo,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
					+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer)  customer "
					+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
					+ "			LEFT JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER  where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%TS%' ";

		 

			String wherecondi = "";

			if (!checkData(pol).isEmpty()) {
				wherecondi = wherecondi + " AND POL in ('" + pol + "') ";
			}

			if (!checkData(pod).isEmpty()) {
				wherecondi = wherecondi + " AND POD in ('" + pod + "') ";
			}

			if (!checkData(customer).isEmpty()) {
				wherecondi = wherecondi + " AND upper(CUSTOMER) LIKE  '" + customer.toUpperCase() + "'";

			}

			if (!checkData(category).isEmpty()) {
				wherecondi = wherecondi + " AND upper(CUSTOMER) LIKE  '" + category.toUpperCase() + "'";

			}

			if (!checkData(validFrom).isEmpty()) {
				wherecondi = wherecondi + " and VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!checkData(validTo).isEmpty()) {
				wherecondi = wherecondi + " and VALID_TILL = " + "to_date('" + validTo + "','dd-mm-yyyy')";
			} else {
				wherecondi = wherecondi + " and  coalesce(VALID_TILL::date,current_date)=(select current_date)";
			}
			wherecondi = wherecondi ;
			String query = "select * from ( "+JV_TARIFF + wherecondi + " ) a order by  VALID_TILL desc";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query , new Object[] {});
			for (Map row : rows) {
				TSJvTariffBean rbean = new TSJvTariffBean();
				rbean.setJvTariffNo(checkData(String.valueOf(row.get("JV_TARIFF_NO"))));
				rbean.setCustomer(checkData(String.valueOf(row.get("customer"))));
				rbean.setCustomerName(checkData(String.valueOf(row.get("MLO_SHORT_NAME"))));			 
				rbean.setPol(checkData(String.valueOf(row.get("pol"))));
				rbean.setPod(checkData(String.valueOf(row.get("pod"))));
				rbean.setValidFrom(checkData(String.valueOf(row.get("validFrom"))));
				rbean.setValidTo(checkData(String.valueOf(row.get("validTo"))));
				rbean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("Jvt_ID"))));
				
				rbean.setEndDate(checkData(sCurrentdate));
				rbean.setRemarks(checkData(String.valueOf(row.get("remarks"))));
				
				 

				lJvTariffBean.add(rbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJvTariffBean;

	}
	
	@Override
	public String updateExtendTariff(TSJvTariffResultBean lJvTariffResultBean) {
		String alertmsg = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (TSJvTariffBean bean : lJvTariffResultBean.getlJvTariffBean()) {
				 
				oldquotation = bean.getJvTariffNo();
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
			//	String remarks = " <> M.D:" + strDate + " M.B: " + userId;
				jdbcTemplate
						.update(TSJvTariffQueryUtil.BULK_MODIFICATION, new Object[] { bean.getEndDate(), bean.getJvTariffNo(), bean.getJvpp_id(),bean.getEndDate()});

				
				jdbcTemplate.update(TSJvTariffQueryUtil.UPDATE_REMARKS_BULK, new Object[] { userId , bean.getJvTariffNo() });
				alertmsg = alertmsg + "<li> Extend  Tariff " + bean.getJvTariffNo() + "</li>";

			}

		} catch (Exception e) {
			e.printStackTrace();
			alertmsg = alertmsg + "<li>Unable Extend Tariff " + oldquotation + "</li>";
		}
		return alertmsg;
	}
	
	@Override
	public List<Map<String, Object>> generateExcelData(TSJvTariffBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String customer = bean.getCustomer();
			String category = bean.getCategory();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
String sector=bean.getSector();
String jvType=bean.getJvType();
String poliso = bean.getPoliso();
String podiso = bean.getPodiso();
			String wherecondi = "";

			if (!checkData(pol).isEmpty()) {
				wherecondi = wherecondi + " AND POL='" + pol + "' ";
			}

			if (!checkData(pod).isEmpty()) {
				wherecondi = wherecondi + " AND POD='" + pod + "' ";
			}

			if (!checkData(customer).isEmpty()) {
				wherecondi = wherecondi + " AND upper(CUSTOMER) LIKE  '" + customer.toUpperCase() + "'";

			}

			if (!checkData(category).isEmpty()) {
				wherecondi = wherecondi + " AND upper(CUSTOMER) LIKE  '" + category.toUpperCase() + "'";

			}
			if (!checkData(poliso).isEmpty()) {
				wherecondi = wherecondi + " AND get_port_iso(POL)='" + poliso + "' ";
			}

			if (!checkData(podiso).isEmpty()) {
				wherecondi = wherecondi + " AND get_port_iso(POD)='" + podiso + "' ";
			}
			if (!checkData(validFrom).isEmpty()) {
				wherecondi = wherecondi + " and VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}
			 if (!checkData(validTo).isEmpty()) {
				wherecondi = wherecondi + " and VALID_TILL >= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			 if (!checkData(sector).isEmpty()) {
					wherecondi = wherecondi + " AND sector='" + sector + "' ";
				}
			 if (!checkData(jvType).isEmpty()) {
					wherecondi = wherecondi + " AND jv.jv_tariff_partner_id='" + jvType + "' ";
				}
			String query = TSJvTariffQueryUtil.GET_GENERATE_EXCEL + wherecondi;

			rows = jdbcTemplate.queryForList(query);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return rows;
	}

	@Override
	public List<TSJvTariffBean> getJvTariffList(int limit, int offset) {
		List<TSJvTariffBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lQuotationBean = jdbcTemplate.query(TSJvTariffQueryUtil.GET_JV_TARIFF_DATA, new BeanPropertyRowMapper<>(TSJvTariffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return lQuotationBean;
	}

	  

	@Override
	public List<TSJvTariffBean> getJvTariff(String jvno) {
		List<TSJvTariffBean> lList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_JV_NO + "'" + jvno.toUpperCase() + "%'  LIMIT 50",
					new Object[] {});

			for (Map row : rows) {
				TSJvTariffBean bean = new TSJvTariffBean();
				bean.setId((String) row.get("jv_tariff_no"));
				bean.setText((String) row.get("jv_tariff_no"));

				lList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lList;
	}

	public String generateJV(String Type) {

		String JVTariffNo = "";

		try {
			String type=Type.substring(0,1).toUpperCase();
			
	 		String JV_TARIFF_NUMBER ="SELECT CASE WHEN MAX(JV_TARIFF_NO) IS NULL THEN 'GTSJ"+type+"0001'  ELSE 'GTSJ"+type+"' || lpad(CAST((max(to_number(substr(JV_TARIFF_NO,6),'999999999999'))+1) AS TEXT),(case when length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text)) else 4  end),'0')"
	 				+ " END As "
	 				+ "JVNUMBER FROM JV_TARIFF  where JV_TARIFF_NO like 'GTSJ"+type+"%' ";
	 				
	 			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JV_TARIFF_NUMBER);
			for (Map row : rows) {
				JVTariffNo = (String) row.get("JVNUMBER");
			}

		} catch (Exception sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
			JVTariffNo=generateJVTariffNo();
		}
		return JVTariffNo;
	}
	@Override
	public String generateJVTariffNo() {

		String JVTariffNo = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.JV_TARIFF_NUMBER);
			for (Map row : rows) {
				JVTariffNo = (String) row.get("JVNUMBER");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return JVTariffNo;
	}
	public String generateGenralJVTariffNo() {

		String JVTariffNo = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.JV_TARIFF_NUMBER_GENRAL);
			for (Map row : rows) {
				JVTariffNo = (String) row.get("JVNUMBER");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return JVTariffNo;
	}
	@Override
	public List<TSJvTariffBean> saveJVTariffHeader(TSJvTariffBean lJvTariffBean)  throws Exception {

		List<TSJvTariffBean> list = new ArrayList<>();
		try {
			String issueDate = lJvTariffBean.getDataOfIssues();
			if (issueDate == null || issueDate == "") {
				String pattern = "dd-MM-yyyy";
				issueDate = new SimpleDateFormat(pattern).format(new Date());
			}
			String jvpartner = lJvTariffBean.getJvpartner();

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vessel = lJvTariffBean.getVessel();
			String voyage = lJvTariffBean.getVoyage();
			String jvType = lJvTariffBean.getJvType();
			List<CommonUtilityBean> lSelectedCustomer = lJvTariffBean.getSelectedCustomer();
			if(jvType.equals("General")){
				lSelectedCustomer = lJvTariffBean.getSelectedCustomerCategory();
			}
			
			if(!jvType.equals("oneOff")){
				vessel="";
				voyage="";
			}
 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			for (CommonUtilityBean objCommonUtilityBean : lSelectedCustomer) {
				String customer = objCommonUtilityBean.getId();
				String jvTariff =generateJV(jvType);// generateJVTariffNo();
				
				if(jvType.equals("General")){
					jvTariff = generateGenralJVTariffNo();
				}
				
				System.out.println("--------------" + jvTariff);
				jdbcTemplate.update(TSJvTariffQueryUtil.INSERT_JV_TARIFF, new Object[] { jvTariff, issueDate, jvpartner, jvType, vessel, voyage, "Y",
						userId, customer });
				
				lJvTariffBean.setCustomerName(customer);
				saveJvTariffPortPair(lJvTariffBean, jvTariff);
				
				String json = new Gson().toJson(lJvTariffBean.getCharges());

				lJvTariffBean.setDetailList(json);
				
				UserLog userLog = userlogDao.userLogForInsert(lJvTariffBean, jvTariff, userId);
				auditLogDao.auditLogForInsert(lJvTariffBean, userLog, null);

				lJvTariffBean.setJvTariffNo(jvTariff);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lJvTariffBean);
		return list;
	}

	@Override
	public List<TSJvTariffBean> updateJvTariffHeader(TSJvTariffBean lJvTariffBean) throws Exception {

		String jvtariffNo = lJvTariffBean.getJvTariffNo();
		List<TSJvTariffBean> list = new ArrayList<>();
		try {
			String issueDate = lJvTariffBean.getDataOfIssues();
			
			TSJvTariffBean oldobject = editLogHeader(jvtariffNo);

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String jvType = lJvTariffBean.getJvType();
			String voyage = lJvTariffBean.getVoyage();
			String vessel = lJvTariffBean.getVessel();
			String jvpartner = lJvTariffBean.getJvpartner();
			String customer = lJvTariffBean.getCustomer();
			if(!jvType.equals("oneOff")){
				vessel="";
				voyage="";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.update(TSJvTariffQueryUtil.UPDATE_JV_TARIFF, new Object[] { issueDate, jvpartner, jvType, vessel, voyage, "Y", userId,
					customer, jvtariffNo });
			jdbcTemplate.update(TSJvTariffQueryUtil.DELETE_TRANS_CONTAINER, new Object[] { jvtariffNo });
			jdbcTemplate.update(TSJvTariffQueryUtil.DELETE_CONTAINER, new Object[] { jvtariffNo });			

			jdbcTemplate.update(TSJvTariffQueryUtil.DELETE_PORT_PAIR, new Object[] { jvtariffNo });
			jdbcTemplate.update(TSJvTariffQueryUtil.DELETE_PARTNER_DATA, new Object[] { jvtariffNo });

			saveJvTariffPortPair(lJvTariffBean, jvtariffNo);
			
			
			
			String json = new Gson().toJson(lJvTariffBean.getCharges());

			lJvTariffBean.setDetailList(json);
			
		 

			UserLog userLog = userlogDao.userLogForUpdate(oldobject, lJvTariffBean, jvtariffNo, userId);
			auditLogDao.auditLogForUpdate(oldobject, lJvTariffBean, userLog, jvtariffNo);


			lJvTariffBean.setJvTariffNo(jvtariffNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lJvTariffBean);
		return list;
	}

	public void saveJvTariffPortPair(TSJvTariffBean lJvTariffBean, String jvTariffNo) throws Exception {

		try {
			ArrayList chargesDetails = lJvTariffBean.getChargesDetails();			 
			for (int j = 0; j < chargesDetails.size(); j++) {	 
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				 
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson0" + j);
					ArrayList handsonresult = (ArrayList) objchargesDetails.get("handsonresult" + j);
					boolean flag = insertJVTariffCharges(jvTariffNo, k + 1, handsonData, 1);
					ArrayList pot = (ArrayList) objchargesDetails.get("potList");
					
					for (int p = 0; p < pot.size(); p++) {
						int s = p + 1;
						ArrayList handsonDatas = (ArrayList) objchargesDetails.get("handson" + s + j);
 						flag = insertJVTariffCharges(jvTariffNo, k + 1, handsonDatas, p + 2);
					}
					
					flag = insertQuotationTotalCharges(jvTariffNo, k + 1, handsonresult, 1);
					insertJvTariffPortPair(objchargesDetails, jvTariffNo, k + 1);

				}
			 

		} catch (Exception e) {
			e.printStackTrace();
throw e;
		}
	}
	private boolean insertQuotationTotalCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			 

			jdbcTemplate.update(TSJvTariffQueryUtil.INSERT_TOTAL_CHARGES_OF, new Object[] { quotationNumber, qppId });
			jdbcTemplate.update(TSJvTariffQueryUtil.INSERT_TOTAL_CHARGES_OTHER, new Object[] { quotationNumber, qppId });

 
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}
	@SuppressWarnings("unchecked")
	private void insertJvTariffPortPair(HashMap chargeDetail, String jvTariffNo, int jvId) throws Exception {

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<String> lSlot =new ArrayList<>();
			try{
				  lSlot = (List<String>) chargeDetail.get("slot");
			 }catch(Exception userex){
				 
			 }
			
		//	for (String sSlot : lSlot) {
				String subValidTo=null,subValidFrom=null;
				if(!checkData((String) chargeDetail.get("subValidTo")).isEmpty()){
					subValidTo=(String) chargeDetail.get("subValidTo");
				}
				if(!checkData((String) chargeDetail.get("subValidFrom")).isEmpty()){
					subValidFrom=(String) chargeDetail.get("subValidFrom");
				}
				System.out.println(subValidFrom +"--"+ subValidTo);
				jdbcTemplate.update(TSJvTariffQueryUtil.INSERT_PORT_PAIR, new Object[] { jvId, jvTariffNo, (String) chargeDetail.get("pol"),
						(String) chargeDetail.get("fpod"), (String) chargeDetail.get("sector"), subValidFrom,
						subValidTo, (String) chargeDetail.get("remarks"), (String)chargeDetail.get("slot"),String.valueOf(chargeDetail.get("pot1")),String.valueOf(chargeDetail.get("pot2"))
						,String.valueOf(chargeDetail.get("pot3")),String.valueOf(chargeDetail.get("pot4")),String.valueOf(chargeDetail.get("termsofshipment")),String.valueOf(chargeDetail.get("subslot"))});
				
		//	}
			jdbcTemplate.update(TSJvTariffQueryUtil.INSERTJVPARTNER, new Object[] { jvTariffNo, jvId, String.valueOf(chargeDetail.get("jvpartner1")),1 });
			if(!checkData(String.valueOf(chargeDetail.get("jvpartner2"))).isEmpty()){
				jdbcTemplate.update(TSJvTariffQueryUtil.INSERTJVPARTNER, new Object[] { jvTariffNo, jvId, String.valueOf(chargeDetail.get("jvpartner2")),2 });
			}if(!checkData(String.valueOf(chargeDetail.get("jvpartner3"))).isEmpty()){
				jdbcTemplate.update(TSJvTariffQueryUtil.INSERTJVPARTNER, new Object[] { jvTariffNo, jvId, String.valueOf(chargeDetail.get("jvpartner3")),3 });
			}if(!checkData(String.valueOf(chargeDetail.get("jvpartner4"))).isEmpty()){
				jdbcTemplate.update(TSJvTariffQueryUtil.INSERTJVPARTNER, new Object[] { jvTariffNo, jvId, String.valueOf(chargeDetail.get("jvpartner4")),4 });
			}if(!checkData(String.valueOf(chargeDetail.get("jvpartner5"))).isEmpty()){
				jdbcTemplate.update(TSJvTariffQueryUtil.INSERTJVPARTNER, new Object[] { jvTariffNo, jvId, String.valueOf(chargeDetail.get("jvpartner5")),5 });
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	private String findAccountHead(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.findAccountHead, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("ACCT_HEAD_CODE");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}
	private boolean insertJVTariffCharges(String jvTariffNo, int jvId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				String type = "";
				surName = (String) handMap.get("Type");
				if (checkData(surName).contains("T/S THC") && (checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
					if (surName.indexOf("-") != -1) {
						int count = StringUtils.countMatches(surName, "-");
						String arr[] = surName.split("-");
						if (count>1 && (checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
							String lastToken = surName.substring( 0,surName.lastIndexOf("-"));
							surchargeCode = findAccountHead(lastToken);
							type = "-" + arr[2];
						} else {
							surchargeCode = findAccountHead(arr[0]);
							type = "-" + arr[1];
						}
					}

				} else if (!checkData(surName).isEmpty()) {
					surchargeCode = findSurchargeCode(surName);
				}

				if (surName != null && !surchargeCode.isEmpty()) {
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					double quantityValue_M20 = 0.0;
					double quantityValue_M40 = 0.0;
					double quantityValue_M45 = 0.0;
					double quantityValue_D20 = 0.0;
					double quantityValue_D40 = 0.0;
					double quantityValue_D45 = 0.0;

					if (!String.valueOf(handMap.get("M20")).equals("null"))
						quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
					if (!String.valueOf(handMap.get("M40")).equals("null"))
						quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
					if (!String.valueOf(handMap.get("M45")).equals("null"))
						quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
					if (!String.valueOf(handMap.get("D20")).equals("null"))
						quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
					if (!String.valueOf(handMap.get("D40")).equals("null"))
						quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
					if (!String.valueOf(handMap.get("D45")).equals("null"))
						quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));

					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0)
							|| (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0) || (quantityValue_R40 != 0.0)
							|| (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0)) {

						flag = true;

						jdbcTemplate.update(TSJvTariffQueryUtil.INSERT_CONTAINER_CHARGES, new Object[] { jvTariffNo, jvId, surchargeCode,
								quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
								quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
								quantityValue_RI40, transId, type });

					}

				}
				// }

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.FIND_SURCHARGE_CODE, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	@Override
	public List<TSJvTariffBean> editJVHeader(String jvTariffNo) {
		List<TSJvTariffBean> list = new ArrayList<>();
		TSJvTariffBean lJvTariffBean = new TSJvTariffBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

			for (Map row : rows) {
				lJvTariffBean.setJvTariffNo(checkData(jvTariffNo));
				lJvTariffBean.setDataOfIssues(checkData((String) row.get("jvTariffDT")));
				lJvTariffBean.setJvpartner(checkData((String) row.get("JV_TARIFF_PARTNER_ID")));
				lJvTariffBean.setJvPartnerName(checkData((String) row.get("VENDOR_NAME")));
				lJvTariffBean.setVessel(checkData((String) row.get("vessel")));
				lJvTariffBean.setVoyage(checkData((String) row.get("voyage")));
				lJvTariffBean.setJvType(checkData((String) row.get("JV_TYPE")));
				lJvTariffBean.setCustomer(checkData((String) row.get("customer")));
			}
			lJvTariffBean.setFiles(fetchFileName(jvTariffNo));
			editJvDetails(jvTariffNo, lJvTariffBean);
			list.add(lJvTariffBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	private List<QuotationFileBean> fetchFileName(String quotationNo) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotationNo;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	QuotationFileBean bean=new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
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
	public TSJvTariffBean editLogHeader(String jvTariffNo) {
		TSJvTariffBean list = new TSJvTariffBean();
		TSJvTariffBean lJvTariffBean = new TSJvTariffBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

			for (Map row : rows) {
				lJvTariffBean.setJvTariffNo(checkData(jvTariffNo));
				lJvTariffBean.setDataOfIssues(checkData((String) row.get("jvTariffDT")));
				lJvTariffBean.setJvpartner(checkData((String) row.get("JV_TARIFF_PARTNER_ID")));
				lJvTariffBean.setJvPartnerName(checkData((String) row.get("VENDOR_NAME")));
				lJvTariffBean.setVessel(checkData((String) row.get("vessel")));
				lJvTariffBean.setVoyage(checkData((String) row.get("voyage")));
				lJvTariffBean.setJvType(checkData((String) row.get("JV_TYPE")));
				lJvTariffBean.setCustomer(checkData((String) row.get("customer")));
			}
			lJvTariffBean.setFiles(fetchFileName(jvTariffNo));
			editJvDetails(jvTariffNo, lJvTariffBean);
			String json = new Gson().toJson(lJvTariffBean.getCharges());

			lJvTariffBean.setDetailList(json);
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		return lJvTariffBean;
	}


	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public void editJvDetails(String jvTariffNo, TSJvTariffBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TSJvTariffBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_JV_PORT_PAIR, new Object[] { jvTariffNo });
			int i = 0;

			for (Map row : rows) {

				TSJvTariffBean lJvTariffBean = new TSJvTariffBean();

				lJvTariffBean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("JVT_ID"))));
				lJvTariffBean.setPod(checkData((String) row.get("pod")));
				lJvTariffBean.setPol(checkData((String) row.get("pol")));
				lJvTariffBean.setSubValidFrom(checkData((String) row.get("VALID_FROM")));
				lJvTariffBean.setSubValidTo(checkData((String) row.get("VALID_TILL")));
				lJvTariffBean.setRemarks(checkData((String) row.get("remarks")));
				lJvTariffBean.setSector(checkData((String) row.get("SECTOR")));
				String sSlot = checkData((String) row.get("slot"));
				lJvTariffBean.setSubslot(checkData(String.valueOf(row.get("jv_sub_slot"))));	
				ArrayList partnerId=	getPartner(jvTariffNo,lJvTariffBean.getJvpp_id());
				Map map=new HashMap();
				ArrayList pot = new ArrayList();
				ArrayList pot1 = new ArrayList();
				 if(!checkData(String.valueOf(row.get("pot1"))).isEmpty()){
					 
					 map.put("pot", checkData(String.valueOf(row.get("pot1"))));	
					 map.put("jvpartner", checkData(String.valueOf(partnerId.get(1))));	
					 pot.add(checkData(String.valueOf(row.get("pot1"))));
					 
				 }if(!checkData(String.valueOf(row.get("pot2"))).isEmpty()){
					 map.put("pot", checkData(String.valueOf(row.get("pot2"))));	
					 map.put("jvpartner", checkData(String.valueOf(partnerId.get(2))));	
					 pot.add(checkData(String.valueOf(row.get("pot2"))));
				 }if(!checkData(String.valueOf(row.get("pot3"))).isEmpty()){
					 map.put("pot", checkData(String.valueOf(row.get("pot3"))));	
					 map.put("jvpartner", checkData(String.valueOf(partnerId.get(3))));
					 pot.add(checkData(String.valueOf(row.get("pot3"))));
				 }if(!checkData(String.valueOf(row.get("pot4"))).isEmpty()){
					 map.put("pot", checkData(String.valueOf(row.get("pot4"))));	
					 map.put("jvpartner", checkData(String.valueOf(partnerId.get(4))));
					 pot.add(checkData(String.valueOf(row.get("pot4"))));
				 }
				 pot1.add(map);
				 System.out.println(checkData(String.valueOf(row.get("pot1"))));
			    lJvTariffBean.setTermsofshipment(checkData((String) row.get("JV_terms_of_shipment"))); 
			    lJvTariffBean.setJvpartner(checkData(String.valueOf(partnerId.get(0)))); 
				lJvTariffBean.setPotList(pot1);
				lJvTariffBean.setSlot(sSlot);
				String[] slSlot = sSlot.split(",");
				List<String> lSlot = new ArrayList<>();
				if(slSlot!=null && slSlot.length>0){
				
				for (String tempslot : slSlot) {
					lSlot.add(tempslot);
					lJvTariffBean.setSlot(tempslot);
				}
				
				}
				 

				ArrayList hadson = new ArrayList();

				 
				ArrayList hanson = editCharges(jvTariffNo, lJvTariffBean, i, pot);

				lJvTariffBean.setHandson(hanson);

				list.add(lJvTariffBean);
				TSJvTariffBean be = new TSJvTariffBean();
				be.setChargesDetails(list);
				ArrayList<TSJvTariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	private ArrayList editCharges(String jvTariffNo, TSJvTariffBean lJvTariffBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = editQuotationHandSon(jvTariffNo, lJvTariffBean, 1);
		map.put("handson0" + chargedet, list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = editQuotationHandSon(jvTariffNo, lJvTariffBean, i + 2);
			map.put("handson" + j + chargedet, list);
		}

		list = getTotalHandSon(jvTariffNo, lJvTariffBean);
		map.put("handsonresult" + chargedet, list);
		result.add(map);
		return result;

	}
	
	public ArrayList getTotalHandSon(String jvTariffNo, TSJvTariffBean lJvTariffBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			List<Map<String, Object>> crows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.TOTAL_CHARGES, new Object[] { jvTariffNo, lJvTariffBean.getJvpp_id()});
			for (Map row : crows) {
				HashMap map = new HashMap();

				map = new HashMap();
				surname = (String) row.get("sur_name");
				if (checkData(String.valueOf(row.get("sur_name"))).equals("OF")) {
					surname = "TOTAL T/S THC AND OF";

					 
						map.put("Type", surname);
						map.put("M20", convertNullDouble(String.valueOf(row.get("M20"))));
						map.put("M40", convertNullDouble(String.valueOf(row.get("M40"))));
						map.put("M45", convertNullDouble(String.valueOf(row.get("M45"))));
						map.put("D45", convertNullDouble(String.valueOf(row.get("D45"))));
						map.put("D20", convertNullDouble(String.valueOf(row.get("D20"))));
						map.put("D40", convertNullDouble(String.valueOf(row.get("D40"))));
 					 
					hanson.add(map);

				} else {
 

						map.put("Type", surname);
						map.put("M20", convertNullDouble(String.valueOf(row.get("M20"))));
						map.put("M40", convertNullDouble(String.valueOf(row.get("M40"))));
						map.put("M45", convertNullDouble(String.valueOf(row.get("M45"))));
						map.put("D45", convertNullDouble(String.valueOf(row.get("D45"))));
						map.put("D20", convertNullDouble(String.valueOf(row.get("D20"))));
						map.put("D40", convertNullDouble(String.valueOf(row.get("D40"))));
						 
					 
					hanson.add(map);

				}

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	private Double convertNullDouble(String value) {
		Double result = 0.0;
		try {
			if (!value.trim().equals("null") && value != null) {
				result = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return result;
		}
		return result;
	}
	private ArrayList headingCharges(String quotation, TSJvTariffBean lJvTariffBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		String head = lJvTariffBean.getPol();
		result.add("TOTAL");
		if (pot.size() == 0) {
			head = lJvTariffBean.getPol() + "-" + lJvTariffBean.getPod();
		} else {
			String spot = (String) pot.get(0);
			head = lJvTariffBean.getPol() + "-" +spot;
		}

		result.add(head);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			if (i == pot.size() - 1) {
				 
				String spot = (String) pot.get(i);
				head = spot + "-" + lJvTariffBean.getPod();
			} else { 
				String spot1 = (String) pot.get(j - 1);			 
				String spot2 = (String) pot.get(j);
				head = spot1 + "-" + spot2;
			}

			result.add(head);
		}

		return result;

	}

	public ArrayList editQuotationHandSon(String jvTariffNo, TSJvTariffBean lJvTariffBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
			HashMap map = new HashMap();
			 
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_CHARGES,
						new Object[] { jvTariffNo, lJvTariffBean.getJvpp_id(), String.valueOf(transId), jvTariffNo, lJvTariffBean.getJvpp_id(), String.valueOf(transId), jvTariffNo,
						lJvTariffBean.getJvpp_id(), String.valueOf(transId) });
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
	
	public ArrayList getPartner(String jvTariffNo, int jvtid) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";			
			 
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_PARTNER_DATA,
						new Object[] {jvTariffNo,jvtid});
				int i=1;
				for (Map row : rows1) {
				 
					hanson.add(String.valueOf(row.get("jv_tariff_partner_id")));
					 i++;
				}
			 

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	public ArrayList viewPartner(String jvTariffNo, int jvtid) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";			
			 
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TSJvTariffQueryUtil.VIEW_PARTNER_DATA,
						new Object[] {jvTariffNo,jvtid});
				int i=1;
				for (Map row : rows1) {
				 
					hanson.add(String.valueOf(row.get("JV_TYPE_NAME")));
					 i++;
				}
			 

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	 

	@Override
	public List<TSJvTariffBean> getJvSummary(String jvTariffNo) {
		List<TSJvTariffBean> list = new ArrayList<>();
		TSJvTariffBean lJvTariffBean = new TSJvTariffBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

			for (Map row : rows) {
				lJvTariffBean.setJvTariffNo(checkData(jvTariffNo));
				lJvTariffBean.setDataOfIssues(checkData((String) row.get("jvTariffDT")));
				lJvTariffBean.setJvpartner(checkData((String) row.get("JV_TARIFF_PARTNER_ID")));
				lJvTariffBean.setJvPartnerName(checkData((String) row.get("VENDOR_NAME")));
				lJvTariffBean.setVessel(checkData((String) row.get("vessel")));
				lJvTariffBean.setVoyage(checkData((String) row.get("voyage")));
				lJvTariffBean.setJvType(checkData((String) row.get("JV_TYPE")));
				lJvTariffBean.setCustomer(checkData((String) row.get("customer")));
				lJvTariffBean.setCustomerName(checkData((String) row.get("customerName")));

				lJvTariffBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lJvTariffBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
				lJvTariffBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lJvTariffBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));

			}
			lJvTariffBean.setFiles(fetchFileName(jvTariffNo));
			getJvDetails(jvTariffNo, lJvTariffBean);
			list.add(lJvTariffBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void getJvDetails(String jvTariffNo, TSJvTariffBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TSJvTariffBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_JV_PORT_PAIR_VIEW, new Object[] { jvTariffNo });
			int i = 0;
			for (Map row : rows) {

				TSJvTariffBean lJvTariffBean = new TSJvTariffBean();
				lJvTariffBean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("JVT_ID"))));
				lJvTariffBean.setPod(checkData((String) row.get("pod")));
				lJvTariffBean.setPol(checkData((String) row.get("pol")));
				lJvTariffBean.setsSlots(checkData((String) row.get("slot")));
				lJvTariffBean.setSubValidFrom(checkData((String) row.get("VALID_FROM")));
				lJvTariffBean.setSubValidTo(checkData((String) row.get("VALID_TILL")));
				lJvTariffBean.setRemarks(checkData((String) row.get("remarks")));
				lJvTariffBean.setSector(checkData((String) row.get("SECTOR")));
				lJvTariffBean.setTblspecial(checkData(String.valueOf(row.get("tbl_special"))));	

				lJvTariffBean.setTbltariff((boolean)(row.get("is_tbl")));	
				lJvTariffBean.setTermsofshipment(checkData(String.valueOf(row.get("JV_terms_of_shipment"))));	
 
				   
				lJvTariffBean.setSubslot(checkData(String.valueOf(row.get("jv_sub_slot"))));	
				
				ArrayList pot = new ArrayList();
				 if(!checkData(String.valueOf(row.get("pot1"))).isEmpty()){
					 pot.add(checkData(String.valueOf(row.get("pot1"))));
				 }if(!checkData(String.valueOf(row.get("pot2"))).isEmpty()){
					 pot.add(checkData(String.valueOf(row.get("pot2"))));
				 }if(!checkData(String.valueOf(row.get("pot3"))).isEmpty()){
					 pot.add(checkData(String.valueOf(row.get("pot3"))));
				 }if(!checkData(String.valueOf(row.get("pot4"))).isEmpty()){
					 pot.add(checkData(String.valueOf(row.get("pot4"))));
				 }
				 
				lJvTariffBean.setPotList(pot);
			 
				ArrayList partnerId=	viewPartner(jvTariffNo,lJvTariffBean.getJvpp_id());
				lJvTariffBean.setPartnerList(partnerId);

				ArrayList hanson = jvtariffsumCharges(jvTariffNo, lJvTariffBean, i, pot);

				ArrayList head = headingCharges(jvTariffNo, lJvTariffBean, i, pot);
				 
				lJvTariffBean.setHandson(hanson);

				lJvTariffBean.setHeading(head);

				
				TSJvTariffBean be = new TSJvTariffBean();
				be.setChargesDetails(list);
				ArrayList<TSJvTariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				list.add(lJvTariffBean);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	
	private ArrayList jvtariffsumCharges(String jvTariffNo, TSJvTariffBean lJvTariffBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = getTotalHandSon(jvTariffNo, lJvTariffBean);
		map.put("handsonresult" + chargedet, list);
		result.add(list);

		list = editQuotationHandSon(jvTariffNo, lJvTariffBean, 1);
		// map.put("handson0" + chargedet, list);

		result.add(list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = editQuotationHandSon(jvTariffNo, lJvTariffBean, i + 2);
			map.put("handson" + j + chargedet, list);
			result.add(list);
		}

		return result;

	}
	public ArrayList getJVHandSon(String jvtariffNo, TSJvTariffBean lJvTariffBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TSJvTariffQueryUtil.GET_CHARGES_SUR,
					new Object[] { jvtariffNo, lJvTariffBean.getJvpp_id() });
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

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	@Override
	public void deleteJvTariff(String jvTariffNo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
		jdbcTemplate.update(TSJvTariffQueryUtil.DELETE_JV_TARIFF, new Object[] { jvTariffNo });
	}

	 
 
 
	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}

	 

}
