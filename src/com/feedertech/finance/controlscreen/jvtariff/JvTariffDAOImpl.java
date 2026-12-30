package com.feedertech.finance.controlscreen.jvtariff;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.feedertech.finance.controlscreen.jvtariffcategory.JvTariffCategoryQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.google.gson.Gson;

@Repository
public class JvTariffDAOImpl implements JvTariffDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JvTariffDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	@Override
	public List getDropDownValue() {
		List lJvTariffBean = new ArrayList<JvTariffBean>();
		try {
			HashMap<String, List<JvTariffBean>> map = new HashMap<>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());

			lJvTariffBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lJvTariffBean;
	}

	@Override
	public List<JvTariffBean> search(JvTariffBean bean) {
		List<JvTariffBean> llist = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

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
			String rateType = bean.getRateType();
			String sector=bean.getsSector();
			String active=bean.getActive();
			String JV_TARIFF = "SELECT   null_or_empty(verify_flag,'N')  verifyflag,case when is_tbl=true then 'Y' else 'N' end tbl,simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,"
					+ "JV_TARIFF_DT,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,"
				
					+ "to_char(VALID_TILL,'dd/mm/yyyy') validTo,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
					+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer)  customer, case when (JV_TARIFF.created_dt + '24:00:00'::interval) < now() then 'N' else 'Y' end as editflag ,"
					
					+"	case when   null_or_empty(file_name) then 'N' else 'Y' end as attachedfile,VALID_FROM as FORM,VALID_TILL as TILL"
					
					+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO "
					+ "LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
				   +" left join quotation_files qf on qf.quotation_no=JV_TARIFF.JV_TARIFF_NO  "
					+ "			LEFT JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER  where JV_TARIFF.JV_TARIFF_NO like '%JVT%' ";

			String JV_TARIFF_CATE = "	SELECT  null_or_empty(verify_flag,'N')  verifyflag,case when is_tbl=true then 'Y' else 'N' end tbl,simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,JV_TARIFF_DT,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTo,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
					+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName ,coalesce(get_company_name(JV_TARIFF.customer),JV_TARIFF.customer) jvCategory, case when (JV_TARIFF.created_dt + '24:00:00'::interval) < now() then 'N' else 'Y' end as editflag ,"
				
					+"						case when   null_or_empty(file_name) then 'N' else 'Y' end as attachedfile,VALID_FROM as FORM,VALID_TILL as TILL"
					+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO"
					+ " LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
					   +" left join quotation_files qf on qf.quotation_no=JV_TARIFF.JV_TARIFF_NO  "
					+ "			where  JV_TARIFF.JV_TARIFF_NO like '%JVTG%'";

			String wherecondi = "";

			if (!checkData(pol).isEmpty()) {
				wherecondi = wherecondi + " AND POL='" + pol + "' ";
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
			if (!checkData(rateType).isEmpty()) {
				wherecondi = wherecondi + " AND JV_TARIFF.JV_TYPE='" + rateType + "' ";
			}
			if (!checkData(active).isEmpty()) {
				wherecondi = wherecondi + " AND JV_TARIFF.active='" + active + "' ";
			}
			
			String query = "select * from ("+JV_TARIFF + wherecondi + " UNION " + JV_TARIFF_CATE + wherecondi  +") r order by TILL desc NULLS FIRST,FORM desc,pol asc,pod asc";

			//System.out.println(query);

			llist = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(JvTariffBean.class));

		} catch (Exception e) {
			//LOGGER.error("Error in getTransQuotList", e);
			e.printStackTrace();
		}
		return llist;
	}
	@Override
	public List<JvTariffBean> selectTariff(JvTariffBean bean) {
		List<JvTariffBean> lJvTariffBean = new ArrayList<>();
		try {

			String customer = bean.getCustomer();
			String category = bean.getCategory();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String jvtariffNo = bean.getId();
		 
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
					+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer)  customer, case when (JV_TARIFF.created_dt + '24:00:00'::interval) < now() then 'N' else 'Y' end as editflag,JV_TARIFF_PORT_PAIR.sector as jvsector "
					+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
					+ "			INNER JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER  where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%JVT%' ";

			String JV_TARIFF_CATE = "	SELECT get_company(slot) sSlots,JV_TARIFF.JV_TARIFF_NO,remarks,valid_till,JV_TARIFF_PORT_PAIR.Jvt_ID,to_char(VALID_FROM,'dd/mm/yyyy')  validFrom,to_char(VALID_TIll,'dd/mm/yyyy') validTo,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
					+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName ,JV_TARIFF.customer jvCategory, case when (JV_TARIFF.created_dt + '24:00:00'::interval) < now() then 'N' else 'Y' end as editflag,JV_TARIFF_PORT_PAIR.sector as jvsector  "
					+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
					+ "			where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%JVTG%'";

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
			}
//			else {
//				wherecondi = wherecondi + " and  coalesce(VALID_TILL::date,current_date)=(select current_date)";
//			}
			wherecondi = wherecondi ;
			String query = "select * from ( "+JV_TARIFF + wherecondi + " UNION " + JV_TARIFF_CATE + wherecondi + ") a order by  VALID_TILL desc";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query , new Object[] {});
			for (Map row : rows) {
				JvTariffBean rbean = new JvTariffBean();
				rbean.setJvTariffNo(checkData(String.valueOf(row.get("JV_TARIFF_NO"))));
				rbean.setCustomer(checkData(String.valueOf(row.get("customer"))));
				rbean.setCustomerName(checkData(String.valueOf(row.get("MLO_SHORT_NAME"))));			 
				rbean.setPol(checkData(String.valueOf(row.get("pol"))));
				rbean.setPod(checkData(String.valueOf(row.get("pod"))));
				rbean.setValidFrom(checkData(String.valueOf(row.get("validFrom"))));
				rbean.setValidTo(checkData(String.valueOf(row.get("validTo"))));
				rbean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("Jvt_ID"))));
				rbean.setsSlots(checkData(String.valueOf(row.get("sSlots"))));
				rbean.setEndDate(checkData(sCurrentdate));
				rbean.setRemarks(checkData(String.valueOf(row.get("remarks"))));
				rbean.setEditflag(checkData(String.valueOf(row.get("editflag"))));
				 
				rbean.setsSector(checkData(String.valueOf(row.get("jvsector"))));
				lJvTariffBean.add(rbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJvTariffBean;

	}
	
	@Override
	public String updateExtendTariff(JvTariffResultBean lJvTariffResultBean) {
		String alertmsg = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (JvTariffBean bean : lJvTariffResultBean.getlJvTariffBean()) {
				String existingresult ="";
//            existingresult=OldTariffCheck( bean.getJvTariffNo(), bean.getJvpp_id(),bean.getEndDate());
//if(checkData(existingresult).isEmpty()){
				oldquotation = bean.getJvTariffNo();
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				jdbcTemplate.update(JvTariffQueryUtil.BULK_MODIFICATION, new Object[] { bean.getEndDate(), bean.getJvTariffNo(), bean.getJvpp_id(),bean.getEndDate()});
                jdbcTemplate.update(JvTariffQueryUtil.UPDATE_REMARKS_BULK, new Object[] { userId , bean.getJvTariffNo() });
				alertmsg = alertmsg + "<li> Extend  Tariff " + bean.getJvTariffNo() + "</li>";
//						}
//else{
//	alertmsg = alertmsg + "<li> "+bean.getJvTariffNo()+" :   Another Valid Tariff " + existingresult + " System amended valid Till for this tariff </li>";}

}

		} catch (Exception e) {
			e.printStackTrace();
			alertmsg = alertmsg + "<li>Unable Extend Tariff " + oldquotation + "</li>";
		}
		return alertmsg;
	}
	
	
	
//	Shakthi added 
	
	public String OldTariffCheck(String tariffNo ,int jvtid,String validtill)
	{
		String result="";
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 

	String query ="select pp.sector,pp.pol,pp.pod,jvt.customer,to_char(valid_from,'dd-mm-yyyy') valid_from,"
			+ "to_char(valid_till,'dd-mm-yyyy') valid_till "
+ "  from jv_tariff jvt,jv_tariff_port_pair pp "
+ "  where jvt.jv_tariff_no = pp.jv_tariff_no and pp.jv_tariff_no =?";
	if(jvtid>0){
		query=query+" and pp.jvt_id="+jvtid;
	}
	List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query , new Object[] {tariffNo});
	for (Map row1 : rows1) { 
		String validfrom=checkData(String.valueOf(row1.get("valid_from")));	
		
		String pod=checkData(String.valueOf(row1.get("pod")));
		String pol=checkData(String.valueOf(row1.get("pol")));
		String mlo=checkData(String.valueOf(row1.get("customer")));
		String sector=checkData(String.valueOf(row1.get("sector")));
		String wherecondition="";
	  String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validtill).isEmpty()){
			subValidTo=validtill;
		}
		
		wherecondition=wherecondition+" and jv_tariff_port_pair.jv_tariff_no<>'"+tariffNo+"'";
		
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_TARIFF_VALIDITY +wherecondition , new Object[] {  sector, pol,
					pod, mlo, subValidFrom,subValidTo});
			if(rows.size()>0){
				for (Map row : rows) { 
				    jdbcTemplate.update(JvTariffQueryUtil.UPDATE_TARIFF_VALIDITY, new Object[] {validfrom , row.get("jv_tariff_no") });

					result = row.get("jv_tariff_no")+" is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer")+" ";
//							+ " System amended valid Till for this tariff "; 
//							+ "Kindly amend validity date for or deactivate this tariff";
				}
			}else{
				result="";
			}

	}
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return result;
	 
	}
	
	
	
	
	
	@Override
	public List<Map<String, Object>> generateExcelData(JvTariffBean bean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String customer = bean.getCustomer();
			String category = bean.getCategory();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String sector=bean.getsSector();
			String jvType=bean.getJvType();
			String poliso = bean.getPoliso();
			String podiso = bean.getPodiso();
			String rateType = bean.getRateType();
			String active = bean.getActive();
			String wherecondi = "";
           if(active.equalsIgnoreCase("Y")){
			if (!checkData(pol).isEmpty()) {
				wherecondi = wherecondi + " AND POL='" + pol + "' ";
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
				wherecondi = wherecondi + " and VALID_TILL >= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			} 
			 //Added for All Valid JV tariff as on Today excel export
			 
			 else if (checkData(bean.getDownloadOption()).equals("ValidToday")){

				wherecondi = wherecondi + " and COALESCE(VALID_TILL,now()) >= " + "now()";

			} 
			
			 if (!checkData(sector).isEmpty()) {
					wherecondi = wherecondi + " AND sector='" + sector + "' ";
				}
			 if (!checkData(jvType).isEmpty()) {
					wherecondi = wherecondi + " AND jv.jv_tariff_partner_id='" + jvType + "' ";
				}
			 if (!checkData(rateType).isEmpty()) {
					wherecondi = wherecondi + " AND jv.JV_TYPE='" + rateType + "' ";
				}
			 
			 if (!checkData(active).isEmpty()) {
					wherecondi = wherecondi + " AND JV.ACTIVE='" + active + "' ";
				}
			String query = JvTariffQueryUtil.GET_GENERATE_EXCEL + wherecondi+" order by TILL desc NULLS FIRST,FORM desc,pol asc,pod asc";
			//System.out.println(query);
			rows = jdbcTemplate.queryForList(query);
           }else if (active.equalsIgnoreCase("N")){
        	   if (!checkData(pol).isEmpty()) {
   				wherecondi = wherecondi + " AND POL='" + pol + "' ";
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

   		
   			 if (!checkData(validTo).isEmpty()) {
   				wherecondi = wherecondi + " and VALID_TILL >= " + "to_date('" + validTo + "','dd-mm-yyyy')";
   			} 
   			 //Added for All Valid JV tariff as on Today excel export
   			 
   			 else if (checkData(bean.getDownloadOption()).equals("ValidToday")){

   				wherecondi = wherecondi + " and COALESCE(VALID_TILL,now()) >= " + "now()";

   			} 
   			
   			 if (!checkData(sector).isEmpty()) {
   					wherecondi = wherecondi + " AND sector='" + sector + "' ";
   				}
   			 if (!checkData(jvType).isEmpty()) {
   					wherecondi = wherecondi + " AND jv.jv_tariff_partner_id='" + jvType + "' ";
   				}
   			 if (!checkData(rateType).isEmpty()) {
   					wherecondi = wherecondi + " AND jv.JV_TYPE='" + rateType + "' ";
   				}
   			 
   			 if (!checkData(active).isEmpty()) {
   					wherecondi = wherecondi + " AND JV.ACTIVE='" + active + "' ";
   				}
   			String query = JvTariffQueryUtil.GET_GENERATE_EXCEL_INVALID + wherecondi+" order by TILL desc NULLS FIRST,FORM desc,pol asc,pod asc";
   			//System.out.println(query);
   			rows = jdbcTemplate.queryForList(query);   
           }
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return rows;
	}

	@Override
	public List<JvTariffBean> getJvTariffList(int limit, int offset) {
		List<JvTariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lQuotationBean = jdbcTemplate.query(JvTariffQueryUtil.GET_JV_TARIFF_DATA, new BeanPropertyRowMapper<>(JvTariffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<JvTariffBean> getJvPartner() {
		List<JvTariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			lQuotationBean = jdbcTemplate
					.query(JvTariffCategoryQueryUtil.GET_JV_PARTNER, new BeanPropertyRowMapper<>(JvTariffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List getSurcharge() {
		List llist = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_SURCHARGE);
			for (Map row : rows) {
				llist.add(row.get("sur_name"));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return llist;
	}

	@Override
	public List getSurchargeDefault() {
		List llist = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_SURCHARGE_Defalut);
			HashMap map = new HashMap();
			for (Map row : rows) {
				map = new HashMap();
				map.put("Type", row.get("sur_name"));
				map.put("D20", 0.0);
				map.put("D40", 0.0);
				map.put("D45", 0.0);
				map.put("M20", 0.0);
				map.put("M40", 0.0);
				map.put("M45", 0.0);

				llist.add(map);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return llist;
	}

	@Override
	public List getSurchargeNOTDefault() {
		List lList = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_SURCHARGE_NDefalut);
			HashMap map = new HashMap();
			for (Map row : rows) {
				map = new HashMap();
				map.put("text", row.get("sur_name"));
				map.put("id", row.get("sur_code"));
				lList.add(row.get("sur_name"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lList;
	}

	@Override
	public List getServicePort(String service) {
		List lList = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_PORT, new Object[] { service });

			for (Map row : rows) {
				JvTariffBean bean = new JvTariffBean();
				bean.setId((String) row.get("port_id"));
				bean.setText((String) row.get("port_id"));

				lList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lList;
	}

	@Override
	public List<JvTariffBean> getJvTariff(String jvno) {
		List<JvTariffBean> lList = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_JV_NO + "'" + jvno.toUpperCase() + "%'  LIMIT 50",
					new Object[] {});

			for (Map row : rows) {
				JvTariffBean bean = new JvTariffBean();
				bean.setId((String) row.get("jv_tariff_no"));
				bean.setText((String) row.get("jv_tariff_no"));

				lList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lList;
	}

	@Override
	public String generateJVTariffNo() {

		String JVTariffNo = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.JV_TARIFF_NUMBER);
			for (Map row : rows) {
				JVTariffNo = (String) row.get("JVNUMBER");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return JVTariffNo;
	}
	 
	public String generateJV(String Type) {

		String JVTariffNo = "";

		try {
			String type=Type.substring(0,1).toUpperCase();
			
			String JV_TARIFF_NUMBER = "SELECT CASE WHEN MAX(JV_TARIFF_NO) IS NULL THEN 'MJVT"+type+"0001'  ELSE 'MJVT"+type+"' "
					+ "|| lpad(CAST((max(to_number(substr(JV_TARIFF_NO,6),'999999999999'))+1) AS TEXT),(case when length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text)) else 4  end),'0') END As JVNUMBER FROM JV_TARIFF  where JV_TARIFF_NO like 'MJVT"+type+"%' ";
			
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JV_TARIFF_NUMBER);
			for (Map row : rows) {
				JVTariffNo = (String) row.get("JVNUMBER");
			}

		} catch (Exception sqle) {
			JVTariffNo=generateJVTariffNo();
		}
		return JVTariffNo;
	}
	@Override
	public List<JvTariffBean> saveJVTariffHeader(JvTariffBean lJvTariffBean)  throws Exception {

		List<JvTariffBean> list = new ArrayList<>();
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
			if(!jvType.equals("oneOff")){
				vessel="";
				voyage="";
			}
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			for (CommonUtilityBean objCommonUtilityBean : lSelectedCustomer) {
				String customer = objCommonUtilityBean.getId();
				String jvTariff = generateJV(jvType);// generateJVTariffNo();
				System.out.println("--------------" + jvTariff);
				jdbcTemplate.update(JvTariffQueryUtil.INSERT_JV_TARIFF, new Object[] { jvTariff, issueDate, jvpartner, jvType, vessel, voyage, "Y",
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
	public String checkRateExist(JvTariffBean bean) {
		String tariffNo = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_RATE_EXISTS_OLD,
					new Object[] { bean.getCustomer(), bean.getPol(), bean.getPod()});

			if (rows.size() > 0) {
				for (Map row : rows) {
					tariffNo = (String) row.get("jv_tariff_no");
				}
			} else {
				tariffNo = "";
			}
			return tariffNo;
  
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
		}
		return tariffNo;
	}
	
	@Override
	public String checkRateExistExtendTariff(JvTariffBean bean) {
		String tariffNo = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_RATE_EXISTS_EXTEND_TARIFF,
					new Object[] { bean.getCustomer(), bean.getPol(), bean.getPod(),bean.getEndDate()});

			if (rows.size() > 0) {
				for (Map row : rows) {
					tariffNo = (String) row.get("jv_tariff_no");
				}
			} else {
				tariffNo = "";
			}
			return tariffNo;
//			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
		}
		return tariffNo;
	}

	@Override
	public List<JvTariffBean> updateJvTariffHeader(JvTariffBean lJvTariffBean) throws Exception {

		String jvtariffNo = lJvTariffBean.getJvTariffNo();
		List<JvTariffBean> list = new ArrayList<>();
		try {
			String issueDate = lJvTariffBean.getDataOfIssues();
			
			JvTariffBean oldobject = editLogHeader(jvtariffNo);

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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.update(JvTariffQueryUtil.UPDATE_JV_TARIFF, new Object[] { issueDate, jvpartner, jvType, vessel, voyage, "Y", userId,
					customer, jvtariffNo });

			jdbcTemplate.update(JvTariffQueryUtil.DELETE_CONTAINER, new Object[] { jvtariffNo });

			jdbcTemplate.update(JvTariffQueryUtil.DELETE_PORT_PAIR, new Object[] { jvtariffNo });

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

	public void saveJvTariffPortPair(JvTariffBean lJvTariffBean, String jvTariffNo) throws Exception {

		try {
			ArrayList tableData = lJvTariffBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");

				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					boolean flag = insertJVTariffCharges(jvTariffNo, k + 1, handsonData, 1);

					insertJvTariffPortPair(objchargesDetails, jvTariffNo, k + 1);

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
throw e;
		}
	}

	@SuppressWarnings("unchecked")
	private void insertJvTariffPortPair(HashMap chargeDetail, String jvTariffNo, int jvId) throws Exception {

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<String> lsector =new ArrayList<>();
			try{
				  lsector = (List<String>) chargeDetail.get("sector");
			 }catch(Exception userex){
				 
			 }
			if(lsector!=null && lsector.size()>0){
		
			for (String sSector : lsector) {
				String subValidTo=null,subValidFrom=null;
				if(!checkData((String) chargeDetail.get("subValidTo")).isEmpty()){
					subValidTo=(String) chargeDetail.get("subValidTo");
				}
				if(!checkData((String) chargeDetail.get("subValidFrom")).isEmpty()){
					subValidFrom=(String) chargeDetail.get("subValidFrom");
				}
				System.out.println(subValidFrom +"--"+ subValidTo);
				jdbcTemplate.update(JvTariffQueryUtil.INSERT_PORT_PAIR, new Object[] { jvId, jvTariffNo, (String) chargeDetail.get("pol"),
						(String) chargeDetail.get("pod"),sSector, subValidFrom,
						subValidTo, (String) chargeDetail.get("remarks"), chargeDetail.get("slot"),
						Boolean.parseBoolean((checkData(String.valueOf(chargeDetail.get("tbltariff")))).isEmpty()?"FALSE":String.valueOf(chargeDetail.get("tbltariff")))
						,checkData(String.valueOf(chargeDetail.get("tblspecial"))),checkData(String.valueOf(chargeDetail.get("subslot")))});
			}
			
			}else{ 
					String subValidTo=null,subValidFrom=null;
					if(!checkData((String) chargeDetail.get("subValidTo")).isEmpty()){
						subValidTo=(String) chargeDetail.get("subValidTo");
					}
					if(!checkData((String) chargeDetail.get("subValidFrom")).isEmpty()){
						subValidFrom=(String) chargeDetail.get("subValidFrom");
					}
					System.out.println(subValidFrom +"--"+ subValidTo);
					jdbcTemplate.update(JvTariffQueryUtil.INSERT_PORT_PAIR, new Object[] { jvId, jvTariffNo, (String) chargeDetail.get("pol"),
							(String) chargeDetail.get("pod"),null, subValidFrom,
							subValidTo, (String) chargeDetail.get("remarks"), chargeDetail.get("slot"),
							Boolean.parseBoolean((checkData(String.valueOf(chargeDetail.get("tbltariff")))).isEmpty()?"FALSE":String.valueOf(chargeDetail.get("tbltariff")))
							,checkData(String.valueOf(chargeDetail.get("tblspecial"))),checkData(String.valueOf(chargeDetail.get("subslot")))});
			 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private boolean insertJVTariffCharges(String jvTariffNo, int jvId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);

				if (surName != null && !surchargeCode.isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					double quantityValue_M20 = 0.0;
					double quantityValue_M40 = 0.0;
					double quantityValue_M45 = 0.0;
					double quantityValue_D20 = 0.0;
					double quantityValue_D40 = 0.0;
					double quantityValue_D45 = 0.0;

					  quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20")).equals("NIL")?"-1":String.valueOf(handMap.get("M20"))));
					  quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40")).equals("NIL")?"-1":String.valueOf(handMap.get("M40"))));
					  quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45")).equals("NIL")?"-1":String.valueOf(handMap.get("M45"))));
					  quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20")).equals("NIL")?"-1":String.valueOf(handMap.get("D20"))));
					  quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40")).equals("NIL")?"-1":String.valueOf(handMap.get("D40"))));
					  quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45")).equals("NIL")?"-1":String.valueOf(handMap.get("D45"))));
					String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));

					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0)
							|| (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0) || (quantityValue_R40 != 0.0)
							|| (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0) || nilvalue.equals("NIL")) {

						flag = true;
						if (checkData(nilvalue).equals("NIL")) {
							quantityValue_M20 = -1;
							quantityValue_M40 = -1;
							quantityValue_M45 = -1;
							quantityValue_D20 = -1;
							quantityValue_D40 = -1;
							quantityValue_D45 = -1;
						}
						jdbcTemplate.update(JvTariffQueryUtil.INSERT_CONTAINER_CHARGES, new Object[] { jvTariffNo, jvId, surchargeCode,
								quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
								quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
								quantityValue_RI40,nilvalue });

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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.FIND_SURCHARGE_CODE, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	@Override
	public List<JvTariffBean> editJVHeader(String jvTariffNo) {
		List<JvTariffBean> list = new ArrayList<>();
		JvTariffBean lJvTariffBean = new JvTariffBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
	public JvTariffBean editLogHeader(String jvTariffNo) {
		JvTariffBean list = new JvTariffBean();
		JvTariffBean lJvTariffBean = new JvTariffBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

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

	public void editJvDetails(String jvTariffNo, JvTariffBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<JvTariffBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_JV_PORT_PAIR, new Object[] { jvTariffNo });
			int i = 0;

			for (Map row : rows) {

				JvTariffBean lJvTariffBean = new JvTariffBean();

				lJvTariffBean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("JVT_ID"))));
				lJvTariffBean.setPod(checkData((String) row.get("pod")));
				lJvTariffBean.setPol(checkData((String) row.get("pol")));
				lJvTariffBean.setSubValidFrom(checkData((String) row.get("VALID_FROM")));
				lJvTariffBean.setSubValidTo(checkData((String) row.get("VALID_TILL")));
				lJvTariffBean.setRemarks(checkData((String) row.get("remarks")));
				lJvTariffBean.setSubslot(checkData((String) row.get("jv_sub_slot")));
				
				String sSlot = checkData((String) row.get("slot"));				
				lJvTariffBean.setTbltariff((boolean)(row.get("is_tbl")));	
				lJvTariffBean.setTblspecial(checkData(String.valueOf(row.get("tbl_special"))));	
				String[] slSlot = sSlot.split(",");
				List<String> lSlot = new ArrayList<>();
				for (String tempslot : slSlot) {
					lSlot.add(tempslot);
				}
				String sSector = checkData((String) row.get("SECTOR"));
				String[] slSector = sSector.split(",");
				List<String> lSector = new ArrayList<>();
				for (String tempslot : slSector) {
					lSector.add(tempslot);
				}
				lJvTariffBean.setSector(lSector);
				lJvTariffBean.setSlot(lSlot);
				lJvTariffBean.setPortList(getServicePort(checkData((String) row.get("SECTOR"))));

				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(jvTariffNo, lJvTariffBean);

				lJvTariffBean.setHandson(hanson);

				list.add(lJvTariffBean);
				JvTariffBean be = new JvTariffBean();
				be.setChargesDetails(list);
				ArrayList<JvTariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String jvTariffNO, JvTariffBean lJvTariffBean) {
		ArrayList result = new ArrayList();
		result = editJvHandSon(jvTariffNO, lJvTariffBean);

		return result;

	}

	@Override
	public List<JvTariffBean> getJvSummary(String jvTariffNo) {
		List<JvTariffBean> list = new ArrayList<>();
		JvTariffBean lJvTariffBean = new JvTariffBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_JV_HEADER, new Object[] { jvTariffNo });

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

	public void getJvDetails(String jvTariffNo, JvTariffBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<JvTariffBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_JV_PORT_PAIR_VIEW, new Object[] { jvTariffNo });

			for (Map row : rows) {

				JvTariffBean lJvTariffBean = new JvTariffBean();
				lJvTariffBean.setJvpp_id(Integer.parseInt(String.valueOf(row.get("JVT_ID"))));
				lJvTariffBean.setPod(checkData((String) row.get("pod")));
				lJvTariffBean.setPol(checkData((String) row.get("pol")));
				lJvTariffBean.setsSlots(checkData((String) row.get("slot")));
				lJvTariffBean.setSubValidFrom(checkData((String) row.get("VALID_FROM")));
				lJvTariffBean.setSubValidTo(checkData((String) row.get("VALID_TILL")));
				lJvTariffBean.setRemarks(checkData((String) row.get("remarks")));
				lJvTariffBean.setsSector(checkData((String) row.get("SECTOR")));
				lJvTariffBean.setTblspecial(checkData(String.valueOf(row.get("tbl_special"))));	
				lJvTariffBean.setSubslot(checkData((String) row.get("jv_sub_slot")));				
				lJvTariffBean.setTbltariff((boolean)(row.get("is_tbl")));	
				ArrayList hanson = getJVHandSon(jvTariffNo, lJvTariffBean);

				lJvTariffBean.setHandson(hanson);

				list.add(lJvTariffBean);
				JvTariffBean be = new JvTariffBean();
				be.setChargesDetails(list);
				ArrayList<JvTariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public ArrayList editJvHandSon(String jvTariffNO, JvTariffBean lJvTariffBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_CHARGES_SUR,
					new Object[] { jvTariffNO, lJvTariffBean.getJvpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("M20", Double.parseDouble(checkDoubleData(String.valueOf(row.get("M20"))))<0?"0":row.get("M20"));
				map.put("M40", Double.parseDouble(checkDoubleData(String.valueOf(row.get("M40"))))<0?"0":row.get("M40"));
				map.put("M45",  Double.parseDouble(checkDoubleData(String.valueOf(row.get("M45"))))<0?"0":row.get("M45"));
				map.put("D45",Double.parseDouble(checkDoubleData(String.valueOf(row.get("D45"))))<0?"0":row.get("D45"));
				map.put("D20",Double.parseDouble(checkDoubleData(String.valueOf(row.get("D20"))))<0?"0":row.get("D20"));
				map.put("D40", Double.parseDouble(checkDoubleData(String.valueOf(row.get("D40"))))<0?"0":row.get("D40"));
				map.put("nilvalues", row.get("NIL_VAL"));
				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList getJVHandSon(String jvtariffNo, JvTariffBean lJvTariffBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(JvTariffQueryUtil.GET_CHARGES_SUR,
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		//jdbcTemplate.update(JvTariffQueryUtil.DELETE_PORT_PAIR, new Object[] { jvTariffNo });
	//	jdbcTemplate.update(JvTariffQueryUtil.DELETE_PORT_PAIR, new Object[] { jvTariffNo });
		jdbcTemplate.update(JvTariffQueryUtil.DELETE_JV_TARIFF, new Object[] { jvTariffNo });
	}

	@Override
	public String getcheckServiceisexists(String servicename) {
		String servicecode = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.checksector, new Object[] { servicename,servicename});
		for (Map row : rows) {
			servicecode = String.valueOf(row.get("sector_code"));
		}

		return servicecode;
	}

	@Override
	public String getcheckpolpodisexists(String portname) {
		String portcode = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.checkport, new Object[] { portname });
		for (Map row : rows) {
			portcode = String.valueOf(row.get("port_code"));
		}

		return portcode;
	}

	@Override
	public String getcheckmloisexists(String mlo) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlocode = "";

		System.out.println("----> " + mlo);
		List<Map<String, Object>> cusrows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.CHECK_CATEGORY,
				new Object[] { checkData(mlo).trim() });
		for (Map row : cusrows) {
			mlocode = checkData(String.valueOf(row.get("id")));
		}
		if (mlocode.isEmpty()) {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.Check_mlo_code, new Object[] { mlo });
			for (Map row : rows) {
				mlocode = String.valueOf(row.get("mlo_code"));
			}
		}
		return mlocode;
	}
	@Override
	public String checkSubslot(String mlo) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlocode = ""; 
		List<Map<String, Object>> cusrows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.getSubSlot,
				new Object[] { checkData(mlo).trim() });
		for (Map row : cusrows) {
			mlocode = checkData(String.valueOf(row.get("mlo_code")));
		}
	 
		return mlocode;
	}
	


	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}

	@Override
	public String checkJvType(String jvtype) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlocode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffCategoryQueryUtil.CHECK_JV_PARTNER, new Object[] { jvtype });
		for (Map row : rows) {
			mlocode = String.valueOf(row.get("id"));
		}
		return mlocode;
	}

	@Override
	public void verifyFlag(String jvtariffNo, String flag) {

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
			 	jdbcTemplate.update(JvTariffQueryUtil.UPDATE_VERIFY_JV, new Object[] { flag,userId,jvtariffNo});
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}

	@Override
	public String OldTariff(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno, String sector,String rateType,String jvType, String slot,String subslot,String validfrom, String validtill) {
		// TODO Auto-generated method stub
		String result="";
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			String wherecondition="";

			String subValidTo=null,subValidFrom=null;
			if(!checkData(validfrom).isEmpty()){
				subValidFrom=validfrom;
			}
			if(!checkData(validfrom).isEmpty()){
				subValidTo=validtill;
			}
			if(!checkData(quotationno).isEmpty()){
				wherecondition=wherecondition+" AND jv_tariff_port_pair.jv_tariff_no <>'"+quotationno+"'"   ;
			}
			wherecondition =wherecondition + " ";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_TARIFF_VALIDITY +wherecondition, new Object[] {  sector, pol,
					pod, mlo,rateType,jvType,slot,subslot,subValidFrom,subValidTo,subValidFrom});
			if(rows.size()>0){
				for (Map row : rows) {
		             int flag=jdbcTemplate.update(JvTariffQueryUtil.UPDATE_TARIFF_VALIDITY, new Object[] {subValidFrom ,"validity updated due to new tariff - "+ quotationno , row.get("jv_tariff_no"),row.get("valid_from"),subValidFrom });
                    if(flag==1){
    				result = row.get("jv_tariff_no")+" -  Valid Tariff is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer")+".System Updated old Tariff ("+row.get("jv_tariff_no")+") validity";
					}
					else{
					result = "From Date is less than from date of overlapping old tariff";
					}
					}
			}else{
				result="";
			}
			
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	
	@Override
	public String OldTariffBeforsave(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno,String sector, String rateType, String jvType,String slot, String subslot,String validfrom, String validtill) {
		
		String result="";
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			String wherecondition="";

			String subValidTo=null,subValidFrom=null;
			if(!checkData(validfrom).isEmpty()){
				subValidFrom=validfrom;
			}
			if(!checkData(validfrom).isEmpty()){
				subValidTo=validtill;
			}
			if(!checkData(quotationno).isEmpty()){
				wherecondition=wherecondition+" AND jv_tariff_port_pair.jv_tariff_no <>'"+quotationno+"'"   ;
			}
			wherecondition =wherecondition + " ";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_VALIDITY_BEFORE_SAVE_16_11 +wherecondition, new Object[] {  sector, pol,
					pod, mlo, rateType,jvType,slot,subslot,subValidFrom,subValidTo,subValidFrom});
			if(rows.size()>0){
				for (Map row : rows) {
					result = " From Date is less than from date of overlapping old tariff";

					}
			}else{
				 result="";
            }
			
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public String OldTariffBeforsaveOneOff(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno, String sector, String rateType,
			String jvType,String slot,String subslot, String validfrom, String validtill, String vessel, String voyage) {
		String result="";
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			String wherecondition="";

			String subValidTo=null,subValidFrom=null;
			if(!checkData(validfrom).isEmpty()){
				subValidFrom=validfrom;
			}
			if(!checkData(validfrom).isEmpty()){
				subValidTo=validtill;
			}
			if(!checkData(quotationno).isEmpty()){
				wherecondition=wherecondition+" AND jv_tariff_port_pair.jv_tariff_no <>'"+quotationno+"'"   ;
			}
			wherecondition =wherecondition + " ";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JvTariffQueryUtil.CHECK_TARIFF_VALIDITY_BEFORE_SAVE_ONEOFF_16_11 +wherecondition, new Object[] {  sector, pol,
					pod, mlo, rateType,jvType,slot,subslot,voyage,subValidFrom,subValidTo,subValidFrom});
			if(rows.size()>0){
				for (Map row : rows) {
					result = " From Date is less than from date of overlapping old tariff";

					}
			}else{
				 result="";
            }
			
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

}
