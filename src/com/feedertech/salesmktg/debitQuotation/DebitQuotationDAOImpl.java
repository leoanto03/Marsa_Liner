package com.feedertech.salesmktg.debitQuotation;

import java.io.File;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqQueryUtil;
import com.google.gson.Gson;

@Repository
public class DebitQuotationDAOImpl implements DebitQuotationDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DebitQuotationDAOImpl.class);
	
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<DebitQuotationBean>();
		try {
			HashMap<String, List<DebitQuotationBean>> map = new HashMap<>();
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
	public List<DebitQuotationBean> getQuotationList(int limit, int offset) {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query =DebitQuotationQueryUtil.GETCODESTANDARDALL;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();			
			boolean agentId = userDetails.isAgent();
			String location="";
		 
			location=userDetails.getCompanyCode();
			if(agentId){
				if (userId.equalsIgnoreCase("E681")) {
					query = query + " AND a.created_by in (select emp_id from employee_master where company_code ='"+location+"' or QPP.pol  in ('MYPKL','MYPKG'))";
				} else {
					query = query + " AND a.created_by in (select emp_id from employee_master where company_code ='"+location+"')";					
				}
			}
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") ){
				if((!userId.equalsIgnoreCase("E151") && !userId.equalsIgnoreCase("E322"))){
					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ) ";
				}else{
				//	query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code  in ('C0003','C0001') or sector_code in ('ADHOC1','CCG SERVICE')) ) ";
					
					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0003')) "
							+ "    or (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
							+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))"						 
							+ ") ";
				}
			}
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
					
					
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			query=query+" order by a.created_dt desc) a  limit 100 ";
			//System.out.println(query);
			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(DebitQuotationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3643","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> getQuotation(String quotation) {

		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String query =DebitQuotationQueryUtil.GET_QUOTATION ;
			String location="";			 
			location=userDetails.getCompanyCode();
			if(agentId){
				query = query + " AND created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			} 
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001")){				 
					query = query + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003'  or sector_code='ADHOC1') ";
				 
			}/*else 	if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") && (userId.equalsIgnoreCase("E151") || userId.equalsIgnoreCase("E322"))) {
				query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0003')) "
						+ "    or (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
						+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))"						 
						+ ") ";
			}*/
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			 
			
			query =query + " order by a.created_dt desc) a where quotationNo like '%"
					+ checkData(quotation).toUpperCase().trim() + "%'  limit 50";
			//System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> getMloMaster() {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getMLOName);

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("MLO_CODE"));
				bean.setText((String) row.get("MLO_SHORT_NAME") + "-" + (String) row.get("MLO_Name"));
				bean.setMloName((String) row.get("MLO_Name"));
				bean.setMloCode((String) row.get("MLO_CODE"));
				bean.setMlo((String) row.get("MLO_SHORT_NAME"));
				bean.setPaymentTerms(checkData(String.valueOf(row.get("MLO_CREDIT_LIMIT"))));
				bean.setMloCategory(checkData(String.valueOf(row.get("mlo_category"))));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}
	
	@Override
	public List<DebitQuotationBean> portListOri() {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.portsOri +" order by port_code asc");

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				bean.setPortCode((String) row.get("port_code"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> getMloMasterAll() {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getMLOName_ALL);

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("MLO_CODE"));
				bean.setText((String) row.get("MLO_SHORT_NAME") + "-" + (String) row.get("MLO_Name"));
				bean.setMloName((String) row.get("MLO_Name"));
				bean.setMloCode((String) row.get("MLO_CODE"));
				bean.setMlo((String) row.get("MLO_SHORT_NAME"));
				bean.setPaymentTerms(checkData(String.valueOf(row.get("MLO_CREDIT_LIMIT"))));
				bean.setMloCategory(checkData(String.valueOf(row.get("mlo_category"))));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}
	
	@Override
	public List<DebitQuotationBean> getPayementCenter() {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.PAYMENT_CENTER);

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("COMPANY_CODE"));
				bean.setText((String) row.get("LOCATION"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> getPayer(String mlocode) {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getPayer, new Object[] { mlocode });

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("payer_code"));
				bean.setText((String) row.get("payer_short_name") + "-" + (String) row.get("payer_name")); // +
			 

				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}
	
	@Override
	public List<DebitQuotationBean> getPayer(DebitQuotationBean bean) {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getPayerQuot, new Object[] { bean.getId(),bean.getQuotationNo() });

			for (Map row : rows) {
				DebitQuotationBean sbean = new DebitQuotationBean();
				sbean.setId((String) row.get("payer_code"));
				sbean.setText((String) row.get("payer_short_name") + "-" + (String) row.get("payer_name")); // +
			 

				lQuotationBean.add(sbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> getPayer() {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getPayerList, new Object[] {});

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("payer_code"));
				bean.setText((String) row.get("payer_short_name") + "-" + (String) row.get("payer_name")); // +

				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> getPort() {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query=DebitQuotationQueryUtil.ports;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 String companycode=userDetails.getCompanyCode();
			if(!isagent  && !companycode.equalsIgnoreCase("C0001")){
				 query=query+ " and port_code not in ('IRBND','IRBIK')";
			 } 
			 query=query+" order by port_code";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				bean.setPortCode((String) row.get("port_code"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List getSurcharge() {

		List lQuotationBean1 = new ArrayList();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getSurcharge);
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
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getSurcharge_Defalut);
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
				map.put("nilvalues", "");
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
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getSurcharge_NDefalut);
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
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.containerQuery);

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
	public List getPayerFromPort(DebitQuotationBean bean) {
		List list = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_PAYER_POL_POD_CUST, new Object[] { bean.getMloCode() });
			// bean.getPol(), bean.getPod(),
			for (Map row : rows) {
				DebitQuotationBean lQuotationBean = new DebitQuotationBean();
				lQuotationBean.setId(String.valueOf(row.get("payer_code")));
				lQuotationBean.setText(String.valueOf(row.get("payer_short_name")) + "-" + String.valueOf(row.get("payer_name")));
				lQuotationBean.setPayername(String.valueOf(row.get("payer_name")));
				lQuotationBean.setAddress(String.valueOf(row.get("payeraddress")));
				lQuotationBean.setPayment(checkData(String.valueOf(row.get("payment_center"))));
				list.add(lQuotationBean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return list;
	}

	@Override
	public List getServicePort(String service) {
		List lQuotationBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (service.equals("ALL")  || service.contains("ADHOC")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.ports +" order by port_code asc");

				for (Map row : rows) {
					DebitQuotationBean bean = new DebitQuotationBean();
					bean.setId((String) row.get("port_code"));
					bean.setText((String) row.get("port_code"));
					bean.setPortCode((String) row.get("port_code"));
					lQuotationBean.add(bean);

				}
			} else {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.portPairQuery +" order by port_id asc", new Object[] { service });

				for (Map row : rows) {
					DebitQuotationBean bean = new DebitQuotationBean();
					bean.setId((String) row.get("port_id"));
					bean.setText((String) row.get("port_id"));
					bean.setPortCode((String) row.get("port_id"));
					lQuotationBean.add(bean);

				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> rateCheck(DebitQuotationBean quotationBean) {

		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String quotationType = quotationBean.getQuotationType();

			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			String service=quotationBean.getSector(); 
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String location="";
			location=userDetails.getCompanyCode();
			String query = " SELECT DISTINCT qpp.pricing_remarks pricingremarks,qpp.terms_of_shipment termsofshipment, qpp.qpp_id, QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end  as approveby,BA.mlo_short_name||'-'||BA.MLO_NAME mloName,qpp.VALID_TILL,QPP.pol,QPP.pod,QPP.SECTOR sector,  "
					+" Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,Q.QUOTATION_TYPE quotationType  ,q.CREATED_DT, "
					+" coalesce(substr(coalesce(QPP.remarks,q.remarks),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(COALESCE(QPP.remarks,q.REMARKS)) ELSE strpos(substr(coalesce(QPP.remarks,Q.REMARKS), 1),'<>')-1 END)),'') remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill"
					+" ,COUNTRY_NAME country,payer_short_name payerCode,BA.mlo_type  mloType ,case when pqo.type_of_cust='P' then pqo.type_of_cust else '-'  end as typeOfCustomer, (select location_name from location_master where pqo.payer_location = location_master.location_code) as location FROM QUOTATION Q"
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"
					+" inner join QUOTATION_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"	
					+" left join payer_master pqo on pqo.payer_code=QPP.shipper_id" 
					+" left join country_master on country_master.COUNTRY_ID=pqo.payer_country_id"
					+" left join employee_master e on e.emp_id=? where  Q.QUOTATION_NO is not null";// and Q.QUOTATION_NO
					System.out.println(isactive);
			// like 'QO%'
			 
				query = query + " AND QPP.ACTIVE='Y'";
			 
		
			
			
			if(!"".equals(service) && service != null){
				 
					query = query + " AND QPP.SECTOR ='"+service+"' ";
				 
			}
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") ){
				 
				query = query + 
						" AND ( (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') "
						+ " and qpp.quotation_no like '%QO%') or (QPP.SECTOR is null and qpp.quotation_no like '%QT%')) ";
			 
		}if(location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
			 
			query = query + 
					" AND ( ((QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001'  or sec_company_code ='C0028' or sec_company_code ='C0029') or QPP.SECTOR is null) "
					+ " and qpp.quotation_no like '%QO%') or (QPP.SECTOR is null and qpp.quotation_no like '%QT%')) ";
		 
	}
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			
			
			String portstr=userDetails.getUserPortStr(); 
			 if(agentId){
				 query= query+ " AND qpp.pol in ("+portstr+")";
			 }
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}

			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND (upper(BA.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}/*else{
				query = query + " and qpp.VALID_TILL >=now()";
			}*/
			if (!"".equals(payer) && payer != null) {
				query = query + " and (upper(qPP.shipper_id)  LIKE  '" + payer + "' OR upper(q.shipper_id)  LIKE  '" + payer + "')";
			}

			query = query + " order by qpp.VALID_TILL  desc limit 100";
			//System.out.println(query);
			
			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(DebitQuotationBean.class));
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	
	}	
		
	@Override
	public List<DebitQuotationBean> searchQuoation(DebitQuotationBean quotationBean) {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String validCreated = quotationBean.getValidCreated();
			String payer = quotationBean.getPayerCode();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String servicecompany=quotationBean.getSectorcompany();
			String verify=quotationBean.getVerifyflag();
			String termsofshipment=quotationBean.getTermsofshipment();
			String sector = quotationBean.getSector();
			String custCategory = quotationBean.getCustCategory();
			String location="";
			location=userDetails.getCompanyCode();
			String query = " SELECT DISTINCT  case when (select count(*) from quotation_files where quotation_files.quotation_no=q.quotation_no)>0 then 'Y' else 'N' end attachedfile,q.quotation_type quotationType,e.emp_id loginempid,null_or_empty(verify_flag,'N')  verifyflag,get_payer_shortname(null_or_empty(qpp.shipper_id ,q.shipper_id)) payerName,get_company_master_location(sec_company_code) sectorcompany,qpp.terms_of_shipment termsofshipment, qpp.qpp_id, QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end  as approveby,BA.mlo_short_name||'-'||BA.MLO_NAME mloName,BA.mlo_category mloCategory,qpp.VALID_TILL,QPP.pol,QPP.pod,QPP.SECTOR sector,  "
					+" Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT, "
					+" coalesce(substr(coalesce(QPP.remarks,q.remarks),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(COALESCE(QPP.remarks,q.REMARKS)) ELSE strpos(substr(coalesce(QPP.remarks,Q.REMARKS), 1),'<>')-1 END)+1),'') remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill, "
					+ " case when ph.quotation_no is null or coalesce(ph.quotation_no,'')='' then 'N' else 'Y' end  as invoiceFlag"
					+" FROM debit_QUOTATION Q"
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"
					+" inner join debit_QUOTATION_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"
					+" left join sector_master on sector_master.sector_code= QPP.SECTOR  "
					+" left join employee_master e on e.emp_id=? "
					+" left join (select distinct quotation_no from proforma_invoice_hdr) ph on ph.quotation_no = Q.quotation_no where  Q.QUOTATION_NO is not null";// and Q.QUOTATION_NO
					System.out.println(isactive);
			// like 'QO%'
			if(!isactive){
				query = query + " AND QPP.ACTIVE='N'";
			}else{
				query = query + " AND QPP.ACTIVE='Y'";
			}
			//System.out.println(query);
			if(agentId){
				if (userId.equalsIgnoreCase("E681")) {
					query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"' or QPP.pol  in ('MYPKL','MYPKG'))";
				} else {
					query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				}
			}
			
			if(!"".equals(servicecompany) && servicecompany != null){
				query = query + " AND sec_company_code='" + servicecompany + "' ";
			}
			
			if (!"".equals(custCategory) && custCategory != null) {
				query = query + " AND BA.mlo_category = '" + custCategory +"'";
			}
			
		 
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") && (!userId.equalsIgnoreCase("E151") && !userId.equalsIgnoreCase("E322"))) {
				 
					query = query + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
				 
			}else 	if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") && (userId.equalsIgnoreCase("E151") || userId.equalsIgnoreCase("E322"))) {
			//	query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code  in ('C0003','C0001') or sector_code in ('ADHOC1','CCG SERVICE')) ) ";
				
				query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0003')) "
						+ "    or (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
						+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))"						 
						+ ") ";
			}
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			System.out.println("---"+verify);
			if(!checkData(verify).isEmpty()){
				query = query + " AND null_or_empty(verify_flag,'N')='" + verify + "' ";
			}
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				query = query + " AND upper(Qpp.terms_of_shipment) like '%" + termsofshipment.toUpperCase() + "%'";
			}
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}

			if (!"".equals(sector) && sector != null) {
				query = query + " AND QPP.SECTOR in ('" + sector + "')";
			}
			 
			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL in ('" + pol + "')";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD in ('" + pod + "')";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND (upper(BA.MLO_code) in ('"+mloshtname+"'))";//  LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			
			if (!"".equals(validCreated) && validCreated != null) {
				query = query + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			
			if (!"".equals(payer) && payer != null) {
				query = query + " and (upper(qPP.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}

			query = query + " order by qpp.VALID_TILL  desc";
			//System.out.println(query);

			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(DebitQuotationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
	@Override
	public List<Map<String, Object>> generateExcel(DebitQuotationBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String servicecompany=quotationBean.getSectorcompany();
			String type=quotationBean.getType();
			String location="";
			location=userDetails.getCompanyCode();
			String verify=quotationBean.getVerifyflag();
			String prmocst=quotationBean.isPrmoc()?"Y":"N";
			String validCreated = quotationBean.getValidCreated();
			String sector = quotationBean.getSector();
			String custCategory = quotationBean.getCustCategory();
			String termsofshipment=quotationBean.getTermsofshipment();
			String query = " SELECT DISTINCT terms_of_shipment as termsofshipment,quotation_type,get_payer_shortname(qPP.shipper_id) payername,get_company_master_location(sec_company_code) sectorcompany,qpp.terms_of_shipment termsofshipment, qpp.qpp_id, QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end  as approveby,BA.mlo_short_name  mloName,qpp.VALID_TILL,QPP.pol,QPP.pod,QPP.SECTOR sector,  "
					+" Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT, "
					+" coalesce(substr(coalesce(QPP.remarks,q.remarks),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(COALESCE(QPP.remarks,q.REMARKS)) ELSE strpos(substr(coalesce(QPP.remarks,Q.REMARKS), 1),'<>')-1 END)+1),'') remarks,TO_date(TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY'),'DD/MM/YYYY') validFrom,TO_date(TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY'),'DD/MM/YYYY') validTill"
					+ " ,m20,m40,m45,d20,d40,d45,r20,r40,r45,imcom20,imcom40,imcom45,imcod20,imcod40,imcod45,imco51d20,imco51d40,"
					+ "imco51d45,cbrd20,cbrd40,cbrd45,ewrim20,ewrim40,ewrim45,ewrid20,ewrid40,ewrid45,phcm20,phcm40,phcm45,phcd20,phcd40,phcd45,thcd20,thcd40,"
					+ "thcd45,crsd20,crsd40,crsd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,thcm20,thcm40,thcm45,ri20,ri40,ri45,"
					+ "overweightd20,overweightd40,overweightd45,rated20,rated40,rated45,crsrd20,crsrd40,crsrd45,odod20,odod40,odod45,"
					+ "tsthcm20,tsthcm40,tsthcm45,tsthcd20,tsthcd40,tsthcd45,crsrm20,crsrm40,crsrm45,mtmonid20,mtmonid40,mtmonid45,ecrsd20,ecrsd40,ecrsd45,"
					+ "TO_CHAR(q.quotation_dt,'DD/MM/YYYY') quotation_dt,Q.sub_slot as subslot, THCUMQd20, THCUMQRd20,  THCUMQRd45,  THCDOHd40,  THCDOHd45,     THCDOHd20, THCHMDd20,       THCHMDd40, THCHMDd45,vessel,voyage, ecrsm20 ,ecrsm40 ,ecrsm45 ,BA.mlo_category mlocategory,bafd20,bafd40,bafd45,bafm20, bafm40, bafm45 ,thcumqrm20,thcumqrm40,thcumqrm45, thchmdm20, thchmdm40,thchmdm45, "	
					+" bbothcm20, bbothcm40, bbothcm45, bbothcd20, bbothcd40,"
					+ " bbothcd45, agfeem20, agfeem40, agfeem45, agfeed20, agfeed40, "
			
					+ "agfeed45, tchrgm20, tchrgm40, tchrgm45, tchrgd20, tchrgd40, "
					+ "tchrgd45, caim20, caim40, caim45, caid20, caid40, caid45,"
					+ " lssd20,lssd40,lssd45,lssm20,lssm40,"
					+ "lssm45,thcningbod20,thcningbod40,thcningbod45,thcningbom20,"
					+ "thcningbom40,thcningbom45,thctaod20,thctaod40,"
					+ "thctaod45,thctaom20,thctaom40,thctaom45   FROM QUOTATION Q"
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"
					+" inner join QUOTATION_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"
					+" inner join quotationmlos_tues qcc on qcc.QUOTATION_NO= q.QUOTATION_NO and qpp.qpp_id=qcc.qpp_id"
					+" left join sector_master on sector_master.sector_code= QPP.SECTOR  "
					+" left join employee_master e on e.emp_id=? ";
			
			
					System.out.println(isactive);
			// like 'QO%'
					
					
					String wherecondition=" where  Q.QUOTATION_NO is not null";
					
					if(checkData(type).equals("QT")){
						wherecondition = wherecondition + " AND Q.QUOTATION_NO like '%QT%'";
					}
					
			if(!isactive){
				wherecondition = wherecondition + " AND QPP.ACTIVE='N'";
			}else{
				wherecondition = wherecondition + " AND QPP.ACTIVE='Y'";
			}
			if(agentId){
				wherecondition = wherecondition + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			
			if(!"".equals(servicecompany) && servicecompany != null){
				wherecondition = wherecondition + " AND sec_company_code='" + servicecompany + "' ";
			}
			if(!"".equals(custCategory) && custCategory != null){
				wherecondition = wherecondition + " AND BA.mlo_category='" + custCategory + "' ";
			}
			if(!checkData(prmocst).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(Q.is_prmoc,'N')='"+prmocst+"'";
			}
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") ) {
				 
				wherecondition = wherecondition + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
				 
			}
			
			
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
				 wherecondition =wherecondition + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				wherecondition = wherecondition + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			if(!checkData(sector).isEmpty()){
				wherecondition = wherecondition + " AND QPP.SECTOR in ('"+sector+"')";
			}
			if (!"".equals(quotationNo) && quotationNo != null) {
				wherecondition = wherecondition + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				wherecondition = wherecondition + " AND upper(Qpp.terms_of_shipment) like '" + termsofshipment.toUpperCase() + "'";
			}
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}
			if(!checkData(verify).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(verify_flag,'N')='" + verify + "' ";
			}
			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL in ('" + pol + "')";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD in ('" + pod + "')";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND mlo_code in ('"+mloshtname+"')";// (upper(BA.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(qPP.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}
			if (!"".equals(validCreated) && validCreated != null) {
				wherecondition = wherecondition + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			System.out.println(query+wherecondition);

			
			  rows = jdbcTemplate.queryForList(query +wherecondition ,new Object[]{userId});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

	}
	
	
	//excelexportThc
	
	@Override
	public List<Map<String, Object>> generateExcelThc(DebitQuotationBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String servicecompany=quotationBean.getSectorcompany();
			String type=quotationBean.getType();
			String location="";
			location=userDetails.getCompanyCode();
			String verify=quotationBean.getVerifyflag();
			String prmocst=quotationBean.isPrmoc()?"Y":"N";
			String validCreated = quotationBean.getValidCreated();
			String sector = quotationBean.getSector();
			String custCategory = quotationBean.getCustCategory();
			String termsofshipment=quotationBean.getTermsofshipment();
			String query = "SELECT DISTINCT terms_of_shipment as termsofshipment,quotation_type,get_payer_shortname(qPP.shipper_id) payername,get_company_master_location(sec_company_code) sectorcompany,e.company_code loginuserlocation,case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end as approveby,BA.mlo_short_name mloName,QPP.pol,QPP.pod,QPP.SECTOR sector,"
+ " Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT, "
					+" coalesce(substr(coalesce(QPP.remarks,q.remarks),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(COALESCE(QPP.remarks,q.REMARKS)) ELSE strpos(substr(coalesce(QPP.remarks,Q.REMARKS), 1),'<>')-1 END)+1),'') remarks,TO_date(TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY'),'DD/MM/YYYY') validFrom,TO_date(TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY'),'DD/MM/YYYY') validTill ,"
+ "TO_CHAR(q.quotation_dt,'DD/MM/YYYY') quotation_dt, "
+ "vessel,voyage,Q.sub_slot as subslot, THCUMQd20, THCUMQRd20, THCUMQRd45, "
 + " THCDOHd40, THCDOHd45, THCDOHd20, THCHMDd20, THCHMDd40, THCHMDd45 ,BA.mlo_category mlocategory ,thcumqrm20,thcumqrm40,thcumqrm45, thchmdm20, thchmdm40,thchmdm45,"
+ " thcningbod20,thcningbod40,thcningbod45, thcningbom20,thcningbom40,thcningbom45,thctaod20,thctaod40,thctaod45,"
+ "thctaom20,thctaom40,thctaom45 FROM QUOTATION Q inner join MLO_MASTER BA on Q.MLO_ID =BA.MLO_CODE "
+ "inner join QUOTATION_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO "
+ "inner join quotationmlos_tues qcc on qcc.QUOTATION_NO= q.QUOTATION_NO and qpp.qpp_id=qcc.qpp_id "
+ " left join sector_master on sector_master.sector_code= QPP.SECTOR "
+ " left join employee_master e on e.emp_id=? ";
			
			
					System.out.println(isactive);
			// like 'QO%'
					
					
					String wherecondition=" where  Q.QUOTATION_NO is not null";
					
					if(checkData(type).equals("QT")){
						wherecondition = wherecondition + " AND Q.QUOTATION_NO like '%QT%'";
					}
					
			if(!isactive){
				wherecondition = wherecondition + " AND QPP.ACTIVE='N'";
			}else{
				wherecondition = wherecondition + " AND QPP.ACTIVE='Y'";
			}
			if(agentId){
				wherecondition = wherecondition + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			
			if(!"".equals(servicecompany) && servicecompany != null){
				wherecondition = wherecondition + " AND sec_company_code='" + servicecompany + "' ";
			}
			if(!"".equals(custCategory) && custCategory != null){
				wherecondition = wherecondition + " AND BA.mlo_category='" + custCategory + "' ";
			}
			if(!checkData(prmocst).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(Q.is_prmoc,'N')='"+prmocst+"'";
			}
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") ) {
				 
				wherecondition = wherecondition + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
				 
			}
			
			
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
				 wherecondition =wherecondition + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				wherecondition = wherecondition + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			if(!checkData(sector).isEmpty()){
				wherecondition = wherecondition + " AND QPP.SECTOR in ('"+sector+"')";
			}
			if (!"".equals(quotationNo) && quotationNo != null) {
				wherecondition = wherecondition + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				wherecondition = wherecondition + " AND upper(Qpp.terms_of_shipment) like '" + termsofshipment.toUpperCase() + "'";
			}
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}
			if(!checkData(verify).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(verify_flag,'N')='" + verify + "' ";
			}
			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL in ('" + pol + "')";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD in ('" + pod + "')";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND mlo_code in ('"+mloshtname+"')";// (upper(BA.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(qPP.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}
			if (!"".equals(validCreated) && validCreated != null) {
				wherecondition = wherecondition + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			System.out.println(query+wherecondition);

			
			  rows = jdbcTemplate.queryForList(query +wherecondition ,new Object[]{userId});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

	}
	
	
	@Override
	public List<Map<String, Object>> generateExcelCRR(DebitQuotationBean quotationBean) {
		
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String servicecompany=quotationBean.getSectorcompany();
			String type=quotationBean.getType();
			String location="";
			location=userDetails.getCompanyCode();
			String verify=quotationBean.getVerifyflag();
			String prmocst=quotationBean.isPrmoc()?"Y":"N";
			String validCreated = quotationBean.getValidCreated();
			String sector = quotationBean.getSector();
			String custCategory = quotationBean.getCustCategory();
			String termsofshipment=quotationBean.getTermsofshipment();
			String subslot=quotationBean.getSubslot();
			String query = " SELECT DISTINCT terms_of_shipment as termsofshipment,q.sub_slot as subSlot,m.mlo_short_name as subshortName,quotation_type,get_payer_shortname(qPP.shipper_id) payername,get_company_master_location(sec_company_code) sectorcompany,qpp.terms_of_shipment termsofshipment, qpp.qpp_id, QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end  as approveby,BA.mlo_short_name  mloName,qpp.VALID_TILL,QPP.pol,QPP.pod,QPP.SECTOR sector,  "
					+" Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT, "
					+" coalesce(substr(coalesce(QPP.remarks,q.remarks),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(COALESCE(QPP.remarks,q.REMARKS)) ELSE strpos(substr(coalesce(QPP.remarks,Q.REMARKS), 1),'<>')-1 END)+1),'') remarks,TO_date(TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY'),'DD/MM/YYYY') validFrom,TO_date(TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY'),'DD/MM/YYYY') validTill"
					+ " ,m20,m40,m45,d20,d40,d45,r20,r40,r45,imcom20,imcom40,imcom45,imcod20,imcod40,imcod45,imco51d20,imco51d40,"
					+ "imco51d45,cbrd20,cbrd40,cbrd45,ewrim20,ewrim40,ewrim45,ewrid20,ewrid40,ewrid45,phcm20,phcm40,phcm45,phcd20,phcd40,phcd45,thcd20,thcd40,"
					+ "thcd45,crsd20,crsd40,crsd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,thcm20,thcm40,thcm45,ri20,ri40,ri45,"
					+ "overweightd20,overweightd40,overweightd45,rated20,rated40,rated45,crsrd20,crsrd40,crsrd45,odod20,odod40,odod45,"
					+ "tsthcm20,tsthcm40,tsthcm45,tsthcd20,tsthcd40,tsthcd45,crsrm20,crsrm40,crsrm45,mtmonid20,mtmonid40,mtmonid45,ecrsd20,ecrsd40,ecrsd45,"
					+ "TO_CHAR(q.quotation_dt,'DD/MM/YYYY') quotation_dt,Q.sub_slot as subslot, THCUMQd20, THCUMQRd20,  THCUMQRd45,  THCDOHd40,  THCDOHd45,     THCDOHd20, THCHMDd20,       THCHMDd40, THCHMDd45,vessel,voyage, ecrsm20 ,ecrsm40 ,ecrsm45 ,BA.mlo_category mlocategory,bafd20,bafd40,bafd45,bafm20, bafm40, bafm45,overweightm20,overweightm40,overweightm45, ratem20,ratem40,ratem45,flexim20,flexim40, flexim45,odom20,odom40,odom45, e.email_id email,get_payer_shortname(qPP.shipper_id) phcpayername, lumpsum_qty1 oogqty1,get_payer_shortname(qpp.thc_jea_payer) as thcjeapayer,get_payer_shortname(qpp.thc_uqr_payer) as thcuqrpayer,get_payer_shortname(qpp.thc_qahmd_payer) as thcqahmdpayer, lumpsum_qty2 oogqty2, lumpsum_qty3 oogqty3, lumpsum_rate1 oograte1, lumpsum_rate2 oograte2, lumpsum_rate3 oograte3, imco51m20, imco51m40, imco51m45,  "	
					+" bbothcm20, bbothcm40, bbothcm45, bbothcd20, bbothcd40, bbothcd45, agfeem20,"
					+ " agfeem40, agfeem45, agfeed20, agfeed40, agfeed45, tchrgm20, tchrgm40, "
					+ "tchrgm45, tchrgd20, tchrgd40, tchrgd45, caim20, caim40, caim45, caid20, "
					+ "caid40, caid45,lssd20,lssd40,lssd45,lssm20,lssm40,lssm45,"
					+ "thcningbod20,thcningbod40,thcningbod45,thcningbom20,thcningbom40,thcningbom45,thctaod20,thctaod40,"
					+ "thctaod45,thctaom20,thctaom40,thctaom45  FROM QUOTATION Q"
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"
					+" inner join QUOTATION_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"
					+" inner join quotationmlos_tues qcc on qcc.QUOTATION_NO= q.QUOTATION_NO and qpp.qpp_id=qcc.qpp_id"
					+" left join sector_master on sector_master.sector_code= QPP.SECTOR "
					+ "LEFT JOIN mlo_master m on m.mlo_code::text = q.sub_slot::text "
					+" left join employee_master e on e.emp_id=? ";
			
			
					System.out.println(isactive);
			// like 'QO%'
					
					
					String wherecondition=" where  Q.QUOTATION_NO is not null";
					
					if(checkData(type).equals("QT")){
						wherecondition = wherecondition + " AND Q.QUOTATION_NO like 'QT%'";
					}
					
			if(!isactive){
				wherecondition = wherecondition + " AND QPP.ACTIVE='N'";
			}else{
				wherecondition = wherecondition + " AND QPP.ACTIVE='Y'";
			}
			if(agentId){
				wherecondition = wherecondition + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			
			if(!"".equals(servicecompany) && servicecompany != null){
				wherecondition = wherecondition + " AND sec_company_code='" + servicecompany + "' ";
			}
			if(!"".equals(custCategory) && custCategory != null){
				wherecondition = wherecondition + " AND BA.mlo_category='" + custCategory + "' ";
			}
			if(!checkData(prmocst).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(Q.is_prmoc,'N')='"+prmocst+"'";
			}
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") ) {
				 
				wherecondition = wherecondition + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
				 
			}
			
			
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
				 wherecondition =wherecondition + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				wherecondition = wherecondition + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			if(!checkData(sector).isEmpty()){
				wherecondition = wherecondition + " AND QPP.SECTOR in ('"+sector+"')";
			}
			if (!"".equals(quotationNo) && quotationNo != null) {
				wherecondition = wherecondition + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				wherecondition = wherecondition + " AND upper(Qpp.terms_of_shipment) like '" + termsofshipment.toUpperCase() + "'";
			}
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}
			if(!checkData(verify).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(verify_flag,'N')='" + verify + "' ";
			}
			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL in ('" + pol + "')";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD in ('" + pod + "')";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND BA.mlo_code in ('"+mloshtname+"')";// (upper(BA.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(qPP.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}
			if (!"".equals(validCreated) && validCreated != null) {
				wherecondition = wherecondition + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			System.out.println(query+wherecondition);

			
			  rows = jdbcTemplate.queryForList(query +wherecondition +" limit 5000",new Object[]{userId});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

		
		
	}

	@Override
	public List<DebitQuotationBean> selectQuoation(DebitQuotationBean quotationBean) {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {

			String mloshtname = checkData(quotationBean.getMloshtname());
			String pod = checkData(quotationBean.getPod());
			String pol = checkData(quotationBean.getPol());
			String validTo = checkData(quotationBean.getValidTo());
			String payer = checkData(quotationBean.getPayerCode());
			String service = checkData(quotationBean.getSector());
			String typeupdate = checkData(quotationBean.getTypeupdate());
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			String sCurrentdate = sdf.format(new Date());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String sectorcompany=quotationBean.getSectorcompany();
			String quotType = quotationBean.getQuotationType();
			String location="";
			location=userDetails.getCompanyCode();
			String query = "select * from (SELECT DISTINCT (select to_char(max(invoice_dt),'dd/mm/yyyy') invoicedt  from QuotwithInvoiceMatch where quotation_no=QPP.quotation_no AND POL=qpp.pol AND POD=qpp.pod group by quotation_no) approveby,"
					+ " (select to_char(max(sailing_dt),'dd/mm/yyyy') sailingdt  from QuotwithInvoiceMatch where quotation_no=QPP.quotation_no AND POL=qpp.pol AND POD=qpp.pod group by quotation_no) sailingdt, BA.MLO_SHORT_NAME mloName,QPP.SECTOR sectorname,QPP.POL,QPP.POD,Q.MLO_ID,"
					+ " Q.QUOTATION_NO quotationNo,Q.QUOTATION_DT,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,QPP.QPP_ID,QPP.shipper_id,pa.payer_short_name,"
					+ " q.CREATED_DT,coalesce(substr(QPP.remarks,0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(QPP.remarks) ELSE strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)+1),'') remarks,"
					+ "TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,"
					+ "TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill " + ",QPP.VALID_TILL   ,  (case WHEN strpos(substr(QPP.remarks, 1),'<>')=0 or QPP.remarks "
					+ "   is null THEN '' ELSE substr(QPP.remarks,strpos(substr(QPP.remarks, 1),'<>')) END) updation_history"
					+"  FROM QUOTATION Q"
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"					
					+ " inner join QUOTATION_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO "
					+" inner join payer_master pa on    pa.payer_code= QPP.shipper_id "
					+" left join sector_master on sector_master.sector_code= QPP.SECTOR  "
					+" WHERE " + "QPP.ACTIVE='Y'   and Q.QUOTATION_NO like '%QO%'  ";
			
			
			if(!"".equals(quotType) && quotType != null){
				query = query + " AND Q.QUOTATION_TYPE='" + quotType + "' ";
			}
			
			
			if(agentId){
				query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				query = query + " AND Q.QUOTATION_TYPE not in ('TENDER','ONEOFF') ";
			}
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001")){
			 
					query = query + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
					query = query + " AND Q.QUOTATION_TYPE not in ('TENDER','ONEOFF') ";
					
				 
			}
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			if(!userId.equalsIgnoreCase("E276") && 
					!userId.equalsIgnoreCase("E046") && location.equalsIgnoreCase("C0001")){
				query = query + " and Q.QUOTATION_TYPE not in  ('TENDER') ";
			}
			 
			
			if(!"".equals(sectorcompany) && sectorcompany != null){
				query = query + " AND sec_company_code='" + sectorcompany + "' ";
			}
			if (!checkData(pol).isEmpty()) {
				query = query + " AND QPP.POL in ('" + pol + "')";
			}

			if (!checkData(pod).isEmpty()) {
				query = query + " AND QPP.POD in ('" + pod + "' )";
			}
			if (!checkData(poliso).isEmpty()) {
				query = query + " AND get_port_iso(QPP.POL) in ('" + poliso + "')";
			}

			if (!checkData(podiso).isEmpty()) {
				query = query + " AND get_port_iso(QPP.POD) in ('" + podiso + "' )";
			}

			if (!mloshtname.isEmpty()) {
				query = query + " AND (upper(Q.MLO_ID) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}
			if (!validTo.isEmpty()) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			} else {
				query = query + " and  qpp.VALID_TILL>=now()";
			}
			if (!payer.isEmpty()) {
				query = query + " and upper(QPP.shipper_id)  LIKE  '%" + payer + "%'";
			}
			if (!service.isEmpty()) {
				query = query + " and upper(QPP.SECTOR)  LIKE  '%" + service + "%'";
			}
			query = query + " ) a order by   QUOTATION_DT desc";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});
			for (Map row : rows) {
				DebitQuotationBean bean = new DebitQuotationBean();
				bean.setQuotationNo(checkData(String.valueOf(row.get("quotationNo"))));
				bean.setMloName(checkData(String.valueOf(row.get("mloName"))));
				bean.setMloCode(checkData(String.valueOf(row.get("MLO_ID"))));
				bean.setPayername(checkData(String.valueOf(row.get("payer_short_name"))));
				bean.setSectorName(checkData(String.valueOf(row.get("sectorname"))));
				bean.setSectorCode(checkData(String.valueOf(row.get("sectorname"))));
				bean.setPol(checkData(String.valueOf(row.get("pol"))));
				bean.setPod(checkData(String.valueOf(row.get("pod"))));
				bean.setValidFrom(checkData(String.valueOf(row.get("validFrom"))));
				bean.setValidTill(checkData(String.valueOf(row.get("validTill"))));
				bean.setQpp_id(Integer.parseInt(String.valueOf(row.get("QPP_ID"))));
				bean.setStartDate(checkData(String.valueOf(row.get("currentdate"))));
				bean.setEndDate(checkData(sCurrentdate));
				bean.setRemarks(checkData(String.valueOf(row.get("remarks"))));
				bean.setUpdatedhistory(checkData(String.valueOf(row.get("updation_history"))));
				bean.setPayerList(new ArrayList());
				if (typeupdate.equals("updateQuote")) {
					bean.setPayerList(getPayerFromPort(bean));
					bean.setPayerCode(checkData(String.valueOf(row.get("shipper_id"))));
				}
bean.setInvoiceDt(checkData(String.valueOf(row.get("approveby"))));



if(!location.equalsIgnoreCase("C0001")){
	bean.setInvoiceDt(checkData(String.valueOf(row.get("sailingdt"))));

}

			List jv = getJVQuotation(bean);
			if(jv.size()>0) {
				bean.setJv(true);
			}else {
				bean.setJv(false);
			}
			
			
				lQuotationBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}
			
			int id = checkQuoExists(quotationNoValue) ;
			
			if(id>0){
				generateQuotationNo();
			}
			

		} catch (Exception e) {
		 e.printStackTrace();
		}
		return quotationNoValue;
	}

	public int checkQuoExists(String quotationNoValue) {
		int id = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		    id = jdbcTemplate.queryForObject(DebitQuotationQueryUtil.CHECK_QUOTATION_EXISTS,new Object[]{quotationNoValue}, Integer.class);
		   
	}  catch (Exception e) {
		 e.printStackTrace();
		}
		return id;
	}
	@Override
	public String saveQuotationHeader(DebitQuotationResultBean lQuotationBean) {
		String alertmsg = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (DebitQuotationBean bean : lQuotationBean.getlQuotationBean()) {
				String quotationNo = generateQuotationNo();
				oldquotation = bean.getQuotationNo();
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				String remarks = "<>C.D:" + strDate + "C.B:" + userId;
				jdbcTemplate.update(DebitQuotationQueryUtil.BULK_NEW_CREAT_QUOT, new Object[] { quotationNo,remarks, userId, bean.getQuotationNo() });
				jdbcTemplate.update(DebitQuotationQueryUtil.BULK_NEW_CREAT_QUOT_PORT_PAIR,
						new Object[] { quotationNo, bean.getStartDate(), bean.getEndDate(), bean.getQuotationNo(), bean.getQpp_id() });
				jdbcTemplate.update(DebitQuotationQueryUtil.BULK_NEW_CREAT_QUOT_CHARGE,
						new Object[] { quotationNo, bean.getQuotationNo(), bean.getQpp_id() });

				alertmsg = alertmsg + "<li> Created new quotation " + quotationNo + " for " + bean.getQuotationNo() + "</li>";
			}

		} catch (Exception e) {
			e.printStackTrace();
			alertmsg = alertmsg + "<li> Unable create quotation " + oldquotation + "</li>";

		}
		return alertmsg;
	}

	@Override
	public String updateExtendQuot(DebitQuotationResultBean lQuotationBean) {
		String alertmsg = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 
			for (DebitQuotationBean bean : lQuotationBean.getlQuotationBean()) {
				String quotationNo = generateQuotationNo();
				oldquotation = bean.getQuotationNo();
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				String modified = " <> M.D:" + strDate + " M.B: " + userId;
				String updatehistorty=checkData(bean.getUpdatedhistory());
				String remarks=checkData(bean.getRemarks()) +"  " +lQuotationBean.getComments() + ""+updatehistorty+"" +modified;
				String existingresult="";
			
				if(userDetails.getCompanyCode().equals("C0003")){
					existingresult=SINOldQuotation(bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate());
				}
				if(checkData(existingresult).isEmpty()){
					if(!userDetails.getCompanyCode().equals("C0003")){
						jdbcTemplate
						.update(DebitQuotationQueryUtil.BULK_MODIFICATION, new Object[] { bean.getEndDate(),remarks , bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});
		 			
						System.out.println(remarks +"  " +lQuotationBean.getComments());
						/*jdbcTemplate
						.update(QuotationQueryUtil.Update_BULK_Comment, new Object[] {  lQuotationBean.getComments(), bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});
					*/	
				    jdbcTemplate.update(DebitQuotationQueryUtil.UPDATE_REMARKS_BULK, new Object[] { remarks,userId , bean.getQuotationNo() });
			     
					}else{
						remarks=checkData(bean.getRemarks())+" ";
					jdbcTemplate
					.update(DebitQuotationQueryUtil.BULK_MODIFICATION_SIN, new Object[] { bean.getEndDate(),remarks, bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});
	 			
			    jdbcTemplate.update(DebitQuotationQueryUtil.UPDATE_REMARKS_BULK_SIN, new Object[] { remarks,userId , bean.getQuotationNo() });
					}
		       	alertmsg = alertmsg + "<li>   Quotation " + bean.getQuotationNo() + ",POL:"+bean.getPol()+",POD:"+bean.getPod()+" valid till date changed from "+bean.getValidTill()+" to "+bean.getEndDate()+"</li>";
				}
				else{
					
					alertmsg = alertmsg + "<li> "+bean.getQuotationNo()+" :   Another Valid Quotation " + existingresult + "</li>";
				}
				

			}

		} catch (Exception e) {
			e.printStackTrace();
			alertmsg = alertmsg + "<li>Unable Extend quotation " + oldquotation + "</li>";
		}
		return alertmsg;
	}
	
	 
	public String SINOldQuotation(String quotation ,int qppid,String validtill)
	{
		String result="";
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 

	String query ="select quotation_port_pair.terms_of_shipment,quotation_port_pair.sector,pol,pod,quotation_port_pair.shipper_id,mlo_id,"
			+ " quotation_type,voyage,vessel,"+
	" to_char(valid_from,'dd-mm-yyyy') valid_from,to_char(valid_till,'dd-mm-yyyy') valid_till,is_trans from quotation,quotation_port_pair"+ 
	" where quotation.quotation_no=quotation_port_pair.quotation_no and quotation_port_pair.quotation_no=?";
	if(qppid>0){
		query=query+" and quotation_port_pair.qpp_id="+qppid;
	}
	List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query , new Object[] {quotation});
	for (Map row1 : rows1) { 
		String quotationType=checkData(String.valueOf(row1.get("quotation_type")));
		String validfrom=checkData(String.valueOf(row1.get("valid_from")));	 
		String voyage=checkData(String.valueOf(row1.get("voyage")));
		String shipment=checkData(String.valueOf(row1.get("terms_of_shipment")));
		String shipperId=checkData(String.valueOf(row1.get("shipper_id")));
		String pod=checkData(String.valueOf(row1.get("pod")));
		String pol=checkData(String.valueOf(row1.get("pol")));
		String mlo=checkData(String.valueOf(row1.get("mlo_id")));
		String trans=checkData(String.valueOf(row1.get("is_trans")));
		String sallinrate="N";
		String sector=checkData(String.valueOf(row1.get("sector")));
		String wherecondition="";
		wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
		if(quotationType.equals("ONEOFF")){
			wherecondition=" AND quotation.voyage='"+voyage+"'";
		}else if(!quotationType.equals("ONGOING")){
			wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validtill).isEmpty()){
			subValidTo=validtill;
		}
		
		wherecondition=wherecondition+" and quotation.quotation_no<>'"+quotation+"'";
		
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.QUOTATION_VALIDITY_SIN +wherecondition , new Object[] {  sector, pol,
					pod, shipperId, mlo, quotationType, subValidFrom,subValidTo,trans, sallinrate  });
			if(rows.size()>0){
				for (Map row : rows) { 
					result = row.get("quotation_no")+" is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer")+" .Kindly amend validity date for or deactivate this quotation";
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
	public synchronized List<DebitQuotationBean> saveQuotationHeader(DebitQuotationBean lQuotationBean) throws Exception {

		String quotationNo = generateQuotationNo();
		List<DebitQuotationBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String mloId = lQuotationBean.getMloCode();
			String remarks = lQuotationBean.getRemarks();
			String currencyCode = lQuotationBean.getCurrencyCode();
			String exchangeRate = lQuotationBean.getExchangeRate();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vessel = lQuotationBean.getVessel();
			String voyage = lQuotationBean.getVoyage();
			String quotationType = lQuotationBean.getQuotationType();
			String oldQuotationNo = lQuotationBean.getOldQuotationNo();
			String containerType=lQuotationBean.getContainerType();
			String allinrate = lQuotationBean.isAllinrate() ? "Y" : "N";
			String isprivate = lQuotationBean.isIsprivate() ? "Y" : "N";
			String isVerify = lQuotationBean.isVerify() ? "Y" : "N";
			String subslot = lQuotationBean.getSubslot();
			double tendorshare=checkDoubleData(lQuotationBean.getTendershare());
			double teus=checkDoubleData(lQuotationBean.getTeus());
			//String prmoc = lQuotationBean.isPrmoc() ? "Y" : "N";	
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			if(!checkData(quotationType).equals("ONEOFF")){
				vessel="";
				voyage="";
			}
			if(!checkData(quotationType).equals("TENDER")){
				tendorshare=0;
			}
		
			System.out.println("--------------" + tendorshare);
			int id=checkQuoExists(quotationNo);
			if(id>0){
				  saveQuotationHeader(lQuotationBean);
			}
			lQuotationBean.setQuotationNo(quotationNo);
			
			jdbcTemplate.update(DebitQuotationQueryUtil.insertQuotationQuery, new Object[] { quotationNo, issueDate, mloId, remarks, "USD", 1, userId,
					"Y", vessel, voyage, quotationType, oldQuotationNo, allinrate,isprivate,tendorshare,containerType,subslot,teus});
			
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			remarks = " <> C.D:" + strDate + " C.B:" + userId;
			lQuotationBean.setQuotationNo(quotationNo);
			List<DebitQuotationPortPairBean> listport = saveQuotationPortPair(lQuotationBean, quotationNo, remarks);
		 
			//String json = new Gson().toJson(listport);

			//lQuotationBean.setPortPair(json);

			UserLog userLog = userlogDao.userLogForInsert(lQuotationBean, quotationNo, userId);
			auditLogDao.auditLogForInsert(lQuotationBean, userLog, null);

			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0001")){
				checkrateCom= rateQuotCom(quotationNo); 
			}else if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			lQuotationBean.setCompareRQ(checkrateCom);
			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			
			 
				throw e;
			 
		
		}
		list.add(lQuotationBean);
		return list;
	}

	@Override
	public List<DebitQuotationBean> updateQuotationHeader(DebitQuotationBean lQuotationBean) throws Exception {

		String quotationNo = lQuotationBean.getQuotationNo();
		List<DebitQuotationBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String remarks = lQuotationBean.getRemarks();
			String currencyCode = lQuotationBean.getCurrencyCode();
			String exchangeRate = lQuotationBean.getExchangeRate();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String quotationType = lQuotationBean.getQuotationType();
			String voyage = lQuotationBean.getVoyage();
			String vessel = lQuotationBean.getVessel();
			String mlo = lQuotationBean.getMloCode();
			String allinrate = lQuotationBean.isAllinrate() ? "Y" : "N";
			String isprivate = lQuotationBean.isIsprivate()? "Y" : "N";
			String isVerify = lQuotationBean.isVerify() ? "Y" : "N";
			//String prmoc = lQuotationBean.isPrmoc() ? "Y" : "N";	
			String subslot = lQuotationBean.getSubslot();
			String teus = lQuotationBean.getTeus();
			double tendorshare=checkDoubleData(lQuotationBean.getTendershare());
			if(!checkData(quotationType).equals("ONEOFF")){
				vessel="";
				voyage="";
			}
			if(!checkData(quotationType).equals("TENDER")){
				tendorshare=0;
			}
			String containerType=lQuotationBean.getContainerType();
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			remarks = " <> M.D:" + strDate + " M.B:" + userId;
			DebitQuotationBean oldobject = editAditLog(quotationNo);
			jdbcTemplate.update(DebitQuotationQueryUtil.updateQuotationQuery, new Object[] { issueDate, mlo, remarks, currencyCode, exchangeRate, userId,
					"Y", quotationType, vessel, voyage, allinrate, isprivate,tendorshare,containerType,subslot,teus,quotationNo });
	
			jdbcTemplate.update(DebitQuotationQueryUtil.deleteCharges, new Object[] { quotationNo });

			jdbcTemplate.update(DebitQuotationQueryUtil.deletePortPair, new Object[] { quotationNo });
			
			 
			 
			lQuotationBean.setQuotationNo(quotationNo);
			List<DebitQuotationPortPairBean> listport = saveQuotationPortPair(lQuotationBean, quotationNo, remarks);
		 
		//	String json = new Gson().toJson(listport);

			//lQuotationBean.setPortPair(json);

			UserLog userLog = userlogDao.userLogForUpdate(oldobject, lQuotationBean, quotationNo, userId);
			auditLogDao.auditLogForUpdate(oldobject, lQuotationBean, userLog, quotationNo);

			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0001")){
				checkrateCom= rateQuotCom(quotationNo); 
			}else if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			lQuotationBean.setCompareRQ(checkrateCom);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lQuotationBean);
		return list;
	}

	public List<DebitQuotationPortPairBean> saveQuotationPortPair(DebitQuotationBean lQuotationBean, String quotationNo, String remarks) throws Exception  {
		List<DebitQuotationPortPairBean> list = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ArrayList tableData = lQuotationBean.getCharges();
			 
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				DebitQuotationPortPairBean portpair = new DebitQuotationPortPairBean();
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
				    k = jdbcTemplate.queryForObject(DebitQuotationQueryUtil.GET_PORT_PAIR_EXIST,new Object[]{lQuotationBean.getQuotationNo()}, Integer.class);
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");

					List<DebitQuotationChargesBean> chargelist = new ArrayList<>();
					insertQuotationCharges(quotationNo, k + 1, handsonData, 1, chargelist,objchargesDetails);		
					
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String location = userDetails.getCompanyCode();
					System.out.println(location);
					insertQuotationPortPair(objchargesDetails, quotationNo, k + 1, remarks, portpair);
					if(!location.equals("C0001") && lQuotationBean.getQuotationType().equals("ONGOING")){
						String isTrans =(Boolean) objchargesDetails.get("trans")? "Y" : "N";
					/*	blockOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
					 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
					 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
					 					checkData((String) objchargesDetails.get("pod")),checkData((String) objchargesDetails.get("payer"))
					 			,lQuotationBean.getMloCode(),lQuotationBean.getQuotationType(),lQuotationBean.getQuotationNo(),
					 			lQuotationBean.getVessel(),lQuotationBean.getVoyage(),(String) objchargesDetails.get("service"),checkData((String) objchargesDetails.get("subValidfrom")),
					 			checkData((String) objchargesDetails.get("subValidTo")),isTrans,lQuotationBean.isAllinrate());*/
						
						OFSINPayerQuotation(checkData((String) objchargesDetails.get("subValidTo")),
					 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
					 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
					 					checkData((String) objchargesDetails.get("pod")),checkData((String) objchargesDetails.get("payer"))
					 			,lQuotationBean.getMloCode(),lQuotationBean.getQuotationType(),lQuotationBean.getQuotationNo(),
					 			lQuotationBean.getVessel(),lQuotationBean.getVoyage(),(String) objchargesDetails.get("service"),checkData((String) objchargesDetails.get("subValidfrom")),
					 			checkData((String) objchargesDetails.get("subValidTo")),isTrans,lQuotationBean.isAllinrate(),quotationNo,k + 1);

					}
					
					  
				
					 

					portpair.setCharges(chargelist);
					list.add(portpair);
					}
				}
			 

		} catch (Exception e) {
			e.printStackTrace();
			throw e; 
		}
		return list;
	}

	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId, String remarks, DebitQuotationPortPairBean portpair) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			portpair = new DebitQuotationPortPairBean();
			String updatedhistory = checkData(String.valueOf(quotationDetail.get("updatedhistory")));
			if (!checkData(remarks).isEmpty()) {
				remarks = remarks + "  V.F: " + checkData(String.valueOf(quotationDetail.get("subValidfrom"))) + " V.T: " + checkData(String.valueOf(quotationDetail.get("subValidTo")))
						+ "  ";
			}
		 
			String subValidTo=null,subValidFrom=null;
			if(!checkData((String) quotationDetail.get("subValidfrom")).isEmpty()){
				subValidFrom=(String) quotationDetail.get("subValidfrom");
			}
			if(!checkData((String) quotationDetail.get("subValidTo")).isEmpty()){
				subValidTo=(String) quotationDetail.get("subValidTo");
			}
			System.out.println(quotationDetail.get("trans"));
			String isTrans =(Boolean) quotationDetail.get("trans")? "Y" : "N";
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DebitQuotationQueryUtil.insertQuotationPortPair, new Object[] { qppId, quotationNo, 0,
					(String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"), null, (String) quotationDetail.get("service"), "SOC",
					subValidFrom,subValidTo, (String) quotationDetail.get("payer"),
					(String) quotationDetail.get("termsofshipment"), null,
					checkData(String.valueOf(quotationDetail.get("remarks"))) + " " + checkData(updatedhistory) + " " + checkData(remarks),
					checkDoubleData(String.valueOf(quotationDetail.get("slotloss"))),checkData(String.valueOf(quotationDetail.get("phcpayer")))
					,checkData(String.valueOf(quotationDetail.get("thcjeapayer"))),					
					checkData(String.valueOf(quotationDetail.get("thcuqrpayer"))),
					checkData(String.valueOf(quotationDetail.get("thcqahmdpayer"))),

					checkDoubleData(String.valueOf(quotationDetail.get("qty1"))),
					checkDoubleData(String.valueOf(quotationDetail.get("qty2"))),
					checkDoubleData(String.valueOf(quotationDetail.get("qty3"))),
					checkDoubleData(String.valueOf(quotationDetail.get("rate1"))),
					checkDoubleData(String.valueOf(quotationDetail.get("rate2"))),
					checkDoubleData(String.valueOf(quotationDetail.get("rate3"))),isTrans,checkData(String.valueOf(quotationDetail.get("pricingremarks"))),
					checkData(String.valueOf(quotationDetail.get("mtmonitoring")))});

			 
			portpair.setQppId(qppId);
			portpair.setPol((String) quotationDetail.get("pol"));
			portpair.setPod((String) quotationDetail.get("pod"));
			portpair.setService((String) quotationDetail.get("service"));
			portpair.setSubValidfrom((String) quotationDetail.get("subValidfrom"));
			portpair.setSubValidTo((String) quotationDetail.get("subValidTo"));
			portpair.setPayer((String) quotationDetail.get("payer"));
			portpair.setShipment((String) quotationDetail.get("termsofshipment"));
			portpair.setPhcpayer((String) quotationDetail.get("phcpayer"));
			portpair.setThcjeapayer((String) quotationDetail.get("thcjeapayer"));
			portpair.setThcuqrpayer((String) quotationDetail.get("thcuqrpayer"));
			portpair.setThcqahmdpayer((String) quotationDetail.get("thcqahmdpayer"));

			portpair.setQty1(checkDoubleData(String.valueOf(quotationDetail.get("qty1"))));
			portpair.setQty2(checkDoubleData(String.valueOf(quotationDetail.get("qty2"))));
			portpair.setQty3(checkDoubleData(String.valueOf(quotationDetail.get("qty3"))));
			portpair.setRate1(checkDoubleData(String.valueOf(quotationDetail.get("rate1"))));
			portpair.setRate2(checkDoubleData(String.valueOf(quotationDetail.get("rate2"))));
			portpair.setRate3(checkDoubleData(String.valueOf(quotationDetail.get("rate3"))));
			portpair.setRate3(checkDoubleData(String.valueOf(quotationDetail.get("rate3"))));
			portpair.setTrans(Boolean.getBoolean(String.valueOf(quotationDetail.get("trans"))));
			portpair.setPricingremarks(String.valueOf(quotationDetail.get("pricingremarks")));
			portpair.setMtmonitoring(String.valueOf(quotationDetail.get("mtmonitoring")));
			UserLog userLog = userlogDao.userLogForInsert(portpair, quotationNo, userId);
			auditLogDao.auditLogForInsert(portpair, userLog, null);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw e ;
		}
	}
	

private void blockOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
		String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate)
{
	try{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String strDate = sm.format(new Date());
		remarks = " <> M.D:" + strDate + " M.B:" + userId  +" Auto Deactivated";
//valid_from,remarks, 
		
		String wherecondition="";
		wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
		String sallinrate=allinrate ? "Y" : "N";
		if(quotationType.equals("ONEOFF")){
			wherecondition=" AND quotation.voyage='"+voyage+"'";
		}else if(!quotationType.equals("ONGOING")){
			wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		
		wherecondition =wherecondition + ") ";
		
		
		jdbcTemplate.update(DebitQuotationQueryUtil.UPDATE_PREVIOUS_QUOTATION +wherecondition, new Object[] {quotationno,remarks, sector, pol,
				pod, shipperId, mlo, quotationType, quotationno,subValidFrom,subValidTo,trans,sallinrate  });
		
	}catch(Exception e){
		e.printStackTrace();
	}
 
}

@Override
public String SINOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
		String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate)
{
	String result="";
	try{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String strDate = sm.format(new Date());
		String sallinrate=allinrate ? "Y" : "N";
		String wherecondition="";
		wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
		if(quotationType.equals("ONEOFF")){
			wherecondition=" AND quotation.voyage='"+voyage+"'";
		}else if(!quotationType.equals("ONGOING")){
			wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		if(!checkData(quotationno).isEmpty()){
			wherecondition=wherecondition+" AND quotation_port_pair.quotation_no <>'"+quotationno+"'"   ;
		}
		wherecondition =wherecondition + " ";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.QUOTATION_VALIDITY_SIN +wherecondition, new Object[] {  sector, pol,
				pod, shipperId, mlo, quotationType, subValidFrom,subValidTo,trans, sallinrate  });
		if(rows.size()>0){
			for (Map row : rows) { 
				result = row.get("quotation_no")+" Valid Quotation is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer")+" .Kindly amend validity date for or deactivate this quotation";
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
public String SINPayerQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
		String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate)
{
	String result="";
	try{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String strDate = sm.format(new Date());
		String sallinrate=allinrate ? "Y" : "N";
		String wherecondition="";
		wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
		if(quotationType.equals("ONEOFF")){
			wherecondition=" AND quotation.voyage='"+voyage+"'";
		}else if(!quotationType.equals("ONGOING")){
			wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		if(!checkData(quotationno).isEmpty()){
			wherecondition=wherecondition+" AND quotation_port_pair.quotation_no <>'"+quotationno+"'"   ;
		}
		wherecondition =wherecondition + " ";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.QUOTATION_PAYER_SIN +wherecondition, new Object[] {  sector, pol,
				pod, shipperId, mlo, quotationType, trans, sallinrate  });
		if(rows.size()>0){
			for (Map row : rows) { 
				result = row.get("qpp_id")+"-"+ row.get("quotation_no")+"  Quotation is available with customer "+row.get("customer")+" and payer "+row.get("payer")+".";
			}
		}else{
			result="";
		}
		
		 
	}catch(Exception e){
		e.printStackTrace();
	}
	
	return result;
 
}

public String OFSINPayerQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
		String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,
		String trans,boolean allinrate,String newquot,int newqpp)
{
	String result="";
	try{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String strDate = sm.format(new Date());
		String sallinrate=allinrate ? "Y" : "N";
		String wherecondition="";
		wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
		if(quotationType.equals("ONEOFF")){
			wherecondition=" AND quotation.voyage='"+voyage+"'";
		}else if(!quotationType.equals("ONGOING")){
			wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		if(!checkData(quotationno).isEmpty()){
			wherecondition=wherecondition+" AND quotation_port_pair.quotation_no <>'"+quotationno+"'"   ;
		}
		String quot="";
		int qpp=0;
		wherecondition =wherecondition + " ";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.QUOTATION_PAYER_SIN +wherecondition, new Object[] {  sector, pol,
				pod, shipperId, mlo, quotationType, trans, sallinrate  });
		if(rows.size()>0){
			for (Map row : rows) { 
				 
				quot=String.valueOf(row.get("quotation_no"));
				qpp=Integer.parseInt(String.valueOf(row.get("qpp_id")));
			
			}
			
			String ofrate=	ofRateComparision(quot,qpp,newquot,newqpp);
			System.out.println(ofrate);
//			if(!checkData(ofrate).isEmpty()){
//				OFRateRequestMail(ofrate);
//			}
		}else{
			result="";
		}
		
		 
	}catch(Exception e){
		e.printStackTrace();
	}
	
	return result;
 
}
public void OFRateRequestMail(String Html) {

	Email email = new Email();
	boolean result = false;
	int index = 0;
	try {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		StringBuffer sb = new StringBuffer();
		sb.append("<html><body>");

		sb.append(Html);

		sb.append("</table>");

		sb.append("</body></html>");
		String emails = "appsupport@marsaocean.com";
		if(userDetails.getCompanyCode().equals("C0003")){
			  emails = "appsupport@marsaocean.com";
			  String useremail=userDetails.getEmail();
				if(!checkData(useremail).isEmpty()){
					emails=emails+","+useremail;
				}
		}
		
		String[] toEmailId = emails.split(",");
		email.setBodyHtml(sb.toString());
		String from = "support@paragondynamics.in";
		email.setFromEmailAddress(from);
		email.setToEmailAddress(toEmailId);
		email.setSubject("OF Rate Comparison");
		MailUtility.sendMail(email, "");	
		insertMailLog(email.getSubject(), email.getFromEmailAddress(), emails);
	} catch (Exception e) {
		e.printStackTrace();
	}

}
public void insertMailLog(String mailsubject,String emailfrom,String emailto) {
	 
	try {
		 
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(
				CustomerRateReqQueryUtil.INSERT_MAIL_LOG,
				new Object[] {mailsubject,emailfrom,emailto,'N'});

	} catch (Exception e) {
		e.printStackTrace();
	}
}
@Override
public String checkOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
		String mlo,String quotationType,String valid_till,String vessel,String voyage,String service,boolean allinrate)
{
 
	String result="";
	try{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy"); 
		String wherecondition="";
		String sallinrate=allinrate ? "Y" : "N";
		if(checkData(quotationType).equals("ONEOFF")){
			wherecondition=wherecondition+" and vessel= '"+vessel+"'";
		}
		if(checkData(quotationType).equals("ONEOFF")){
			wherecondition=wherecondition+" and voyage= '"+voyage+"'";
		}
		 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.QUOTATION_VALIDITY +"'"+checkData(remarks).replace("'", "''")+"%'" +wherecondition,
					new Object[]{quotationType,mlo,
				 shipperId,shipment,pol,pod,valid_from,valid_till
				 ,service,sallinrate});
			if(rows.size()>0){
				for (Map row : rows) { 
					result = row.get("quotation_no")+" Valid Quotation is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer");
				}
			}else{
				result="";
			}
			
		 
		
		
	}catch(Exception e){
		e.printStackTrace();
	}
	return result;
 
}
	
	
	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId,
			List<DebitQuotationChargesBean> chargelist,HashMap quotationDetail) throws Exception  {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			for (int i = 0; i < handsonData.size(); i++) {
				DebitQuotationChargesBean bean = new DebitQuotationChargesBean();
				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(checkData(surName));

				if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")).equals("NIL")?"-1":String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")).equals("NIL")?"-1":String.valueOf(handMap.get("M40")));
					double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")).equals("NIL")?"-1":String.valueOf(handMap.get("M45")));
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")).equals("NIL")?"-1":String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")).equals("NIL")?"-1":String.valueOf(handMap.get("D40")));
					double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")).equals("NIL")?"-1":String.valueOf(handMap.get("D45")));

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

						if (checkData(nilvalue).equals("NIL")) {
							
							String bafPolChk=(String) quotationDetail.get("pol");
							String bafPodChk=(String) quotationDetail.get("pod");
							
							if( surchargeCode.equalsIgnoreCase("SC0011") && 
									( ( (bafPolChk.matches("AEJE1|AEJE2|AEJE3") && bafPodChk.matches("AESHJ|AEKHL|AEAJM|AEQIW") ) || (bafPolChk.matches("AESHJ|AEKHL|AEAJM|AEQIW") && bafPodChk.matches("AEJE1|AEJE2|AEJE3") ) ) ||
									( (bafPolChk.matches("AEKHL") && bafPodChk.matches("AEAJM") ) || (bafPolChk.matches("AEAJM") && bafPodChk.matches("AEKHL") ) )  || 
									(  (bafPolChk.matches("AEKHL") && bafPodChk.matches("AESHJ") ) || (bafPolChk.matches("AESHJ") && bafPodChk.matches("AEKHL") ) )
									 ) ){
								quantityValue_M20 = -999;
								quantityValue_M40 = -999;
								quantityValue_M45 = -999;
								quantityValue_D20 = -999;
								quantityValue_D40 = -999;
								quantityValue_D45 = -999;
							}else{
								quantityValue_M20 = -1;
								quantityValue_M40 = -1;
								quantityValue_M45 = -1;
								quantityValue_D20 = -1;
								quantityValue_D40 = -1;
								quantityValue_D45 = -1;
							}
						}

						flag = true;

						jdbcTemplate.update(DebitQuotationQueryUtil.insertQuotationChargesQuery_New, new Object[] { quotationNumber, qppId, surchargeCode,
								quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
								quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
								quantityValue_RI40, qppId, checkData(nilvalue) });

						bean.setType(surchargeCode);
						bean.setD20(quantityValue_D20);
						bean.setD40(quantityValue_D40);
						bean.setD45(quantityValue_D45);
						bean.setM20(quantityValue_M20);
						bean.setM40(quantityValue_M40);
						bean.setM45(quantityValue_M45);
						bean.setNilValue(nilvalue);
						chargelist.add(bean);
						
						UserLog userLog = userlogDao.userLogForInsert(bean, quotationNumber, userId);
						auditLogDao.auditLogForInsert(bean, userLog, null);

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

	private boolean insertQuotationChargesTrans(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
		String surchargeCode = "";
		boolean flag = false;
		String surName = "";

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);
				double quantityValue = 0.0;
				if (surName != null && surchargeCode.isEmpty()) {
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.containerQuery);
					for (Map row : rows) {
						quantityValue = (Integer) handMap.get(row.get("container_type"));

						if ((quantityValue != 0.0)) {
							String containerId = String.valueOf(row.get("container_type_id"));
							flag = true;
							chargesInsertTrans(quotationNumber, surName, containerId, quantityValue, qppId, transId);
						}

					}
				}

			}

		} catch (Exception se) {
			throw se;
		}
		return flag;
	}

	private void chargesInsertTrans(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DebitQuotationQueryUtil.insertQuotationChargesQueryTrans, new Object[] { quotationNumber, qppId, containerId,
					surchargeCode, quantityValue, transId });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void chargesInsert(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DebitQuotationQueryUtil.insertQuotationChargesQuery, new Object[] { quotationNumber, qppId, containerId, surchargeCode,
					quantityValue });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	public DebitQuotationBean editAditLog(String quotation) {

		DebitQuotationBean lQuotationBean = new DebitQuotationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {

				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setMloCode(checkData((String) row.get("mlo_code")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setTendershare(checkData(String.valueOf(row.get("tendor_share"))));
				lQuotationBean.setTeus(checkData((String) row.get("teus")));
				List<DebitQuotationPortPairBean> list = new ArrayList<>();
				List<Map<String, Object>> rowports = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchPortPairView, new Object[] { quotation });

				for (Map portrow : rowports) {
					List<DebitQuotationChargesBean> charges = new ArrayList<>();
					DebitQuotationPortPairBean lQuotationPortPairBean = new DebitQuotationPortPairBean();

					lQuotationPortPairBean.setQppId(Integer.parseInt(String.valueOf(portrow.get("qpp_id"))));
					lQuotationPortPairBean.setPod(checkData((String) portrow.get("pod")));
					lQuotationPortPairBean.setPol(checkData((String) portrow.get("pol")));
					lQuotationPortPairBean.setSubValidfrom(checkData((String) portrow.get("validfrom")));
					lQuotationPortPairBean.setSubValidTo(checkData((String) portrow.get("validtill")));
					lQuotationPortPairBean.setService(checkData((String) portrow.get("sector")));
					// lQuotationPortPairBean.setRemarks(checkData((String)
					// portrow.get("remarks")));
					lQuotationPortPairBean.setShipment(checkData((String) portrow.get("TERMS_OF_SHIPMENT")));
					lQuotationPortPairBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
					List<Map<String, Object>> rowschar = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_CHARGES_SUR, new Object[] { quotation,
							lQuotationPortPairBean.getQppId() });
					for (Map rowchar : rowschar) {
						DebitQuotationChargesBean lQuotationChargesBean = new DebitQuotationChargesBean();

						lQuotationChargesBean.setType(checkData(String.valueOf(rowchar.get("SURCHARGE_ID"))));
						lQuotationChargesBean.setM20(checkDoubleData(String.valueOf(rowchar.get("M20"))));
						lQuotationChargesBean.setM40(checkDoubleData(String.valueOf(rowchar.get("M40"))));
						lQuotationChargesBean.setM45(checkDoubleData(String.valueOf(rowchar.get("M20"))));
						lQuotationChargesBean.setD20(checkDoubleData(String.valueOf(rowchar.get("D20"))));
						lQuotationChargesBean.setD40(checkDoubleData(String.valueOf(rowchar.get("D40"))));
						lQuotationChargesBean.setD45(checkDoubleData(String.valueOf(rowchar.get("D45"))));
						lQuotationChargesBean.setNilValue(checkData(String.valueOf(rowchar.get("NIL_VAL"))));
						charges.add(lQuotationChargesBean);

					}
					lQuotationPortPairBean.setCharges(charges);
					list.add(lQuotationPortPairBean);
				}

				String json = new Gson().toJson(list);

				lQuotationBean.setPortPair(json);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return lQuotationBean;
	}

	@Override
	public List<DebitQuotationBean> editQuotationSummary(String quotation) {
		List<DebitQuotationBean> list = new ArrayList<>();
		DebitQuotationBean lQuotationBean = new DebitQuotationBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setMloName(checkData((String) row.get("mlo_short_name")));
				lQuotationBean.setMloCode(checkData((String) row.get("mlo_code")));
				lQuotationBean.setPaymentTerms(checkData(String.valueOf(row.get("MLO_CREDIT_LIMIT")).trim()));
				lQuotationBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lQuotationBean.setExchangeRate(checkData((String) row.get("RATE")));
				lQuotationBean.setPayerCode(checkData((String) row.get("payer")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setApproveby(checkData((String) row.get("APPROVED_BY")));
				lQuotationBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("all_in_rate"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setIsprivate(Boolean.valueOf(checkData(String.valueOf(row.get("is_private"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setVerify(Boolean.valueOf(checkData(String.valueOf(row.get("verify_flag"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));

				lQuotationBean.setTendershare(checkData(String.valueOf(row.get("tendor_share"))));
				lQuotationBean.setPayerList(getPayerFromPort(lQuotationBean));
				lQuotationBean.setFiles(fetchFileName(quotation));
				lQuotationBean.setContainerType(checkData(String.valueOf(row.get("container_type"))));
				lQuotationBean.setSubslot(checkData((String) row.get("sub_slot")));
				lQuotationBean.setTeus(checkData((String) row.get("teus")));
				
				if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N"))  && !lQuotationBean.getQuotationType().equals("TENDER") && lQuotationBean.isVerify() && !userId.equals("E276") && !userId.equals("E046")){
					lQuotationBean.setApproveby("Y");
				}else if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N"))  && lQuotationBean.getQuotationType().equals("TENDER") && lQuotationBean.isVerify() ){
					lQuotationBean.setApproveby("Y");
				}
				
			}
			editQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<DebitQuotationBean> saveAsQuotationSummary(String quotation) {
		List<DebitQuotationBean> list = new ArrayList<>();
		DebitQuotationBean lQuotationBean = new DebitQuotationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setMloName(checkData((String) row.get("mlo_short_name")));
				lQuotationBean.setMloCode(checkData((String) row.get("mlo_code")));
				lQuotationBean.setPaymentTerms(checkData(String.valueOf(row.get("MLO_CREDIT_LIMIT")).trim()));
				lQuotationBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lQuotationBean.setExchangeRate(checkData((String) row.get("RATE")));
				lQuotationBean.setPayerCode(checkData((String) row.get("payer")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setApproveby(checkData((String) row.get("APPROVED_BY")));
				lQuotationBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("all_in_rate"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setIsprivate(Boolean.valueOf(checkData(String.valueOf(row.get("is_private"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setTendershare(checkData(String.valueOf(row.get("tendor_share"))));
				lQuotationBean.setPayerList(getPayerFromPort(lQuotationBean));
				lQuotationBean.setContainerType(checkData(String.valueOf(row.get("container_type"))));
				lQuotationBean.setTeus(checkData((String) row.get("teus")));
				lQuotationBean.setSubslot(checkData((String) row.get("sub_slot")));

			}
			saveAsQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	public void saveAsQuotationDetails(String quotation, DebitQuotationBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<DebitQuotationBean> list = new ArrayList<>();
		try {
		 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchPortPairView + "  order by a.qpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				DebitQuotationBean lQuotationBean = new DebitQuotationBean();
				lQuotationBean.setMloCode(bean.getMloCode());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector")));
				lQuotationBean.setSectorName(checkData((String) row.get("sector_name")));
				lQuotationBean.setPayerCode(checkData((String) row.get("shipper_id")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setPayment(checkData((String) row.get("location")));
				lQuotationBean.setTermsofshipment(checkData((String) row.get("TERMS_OF_SHIPMENT")));
				lQuotationBean.setSlotloss(String.valueOf(row.get("SLOTLOSS")));
				lQuotationBean.setUpdatedhistory(checkData(String.valueOf(row.get("updation_history"))));
				lQuotationBean.setThcjeapayer(checkData(String.valueOf(row.get("thc_jea_payer"))));
				lQuotationBean.setThcuqrpayer(checkData(String.valueOf(row.get("thc_uqr_payer"))));
				lQuotationBean.setPhcpayer(checkData(String.valueOf(row.get("phc_payer"))));
				lQuotationBean.setQty1(checkDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lQuotationBean.setRate1(checkDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lQuotationBean.setQty2(checkDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lQuotationBean.setRate2(checkDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lQuotationBean.setQty3(checkDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lQuotationBean.setRate3(checkDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lQuotationBean.setTrans(Boolean.valueOf(checkData(String.valueOf(row.get("is_trans"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setApproveby(checkInvoiceGenerated(quotation,lQuotationBean));
				lQuotationBean.setThcqahmdpayer(checkData(String.valueOf(row.get("thc_qahmd_payer"))));
				lQuotationBean.setMtmonitoring(checkData(String.valueOf(row.get("mt_monitor_payer"))));
				if (checkData(getcheckServiceiscodeexists(checkData((String) row.get("sector")))).isEmpty()) {				 
					lQuotationBean.setSectorCode("");
					lQuotationBean.setSectorName("");
				} else {
					lQuotationBean.setPortList(getServicePort(checkData((String) row.get("sector"))));
				}

				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(quotation, lQuotationBean, i);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				DebitQuotationBean be = new DebitQuotationBean();
				be.setChargesDetails(list);
				ArrayList<DebitQuotationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	public int checkIntegerData(String value) {
		int val=0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 :Integer.parseInt(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public double checkDoubleData(String value) {
		double val=0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 :Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value =="null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public void editQuotationDetails(String quotation, DebitQuotationBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<DebitQuotationBean> list = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchPortPairView + " and a.active='Y' order by a.qpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				DebitQuotationBean lQuotationBean = new DebitQuotationBean();
				lQuotationBean.setMloCode(bean.getMloCode());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector")));
				lQuotationBean.setSectorName(checkData((String) row.get("sector_name")));
				lQuotationBean.setPayerCode(checkData((String) row.get("shipper_id")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setPayment(checkData((String) row.get("location")));
				lQuotationBean.setTermsofshipment(checkData((String) row.get("TERMS_OF_SHIPMENT")));
				lQuotationBean.setSlotloss(String.valueOf(row.get("SLOTLOSS")));
				lQuotationBean.setUpdatedhistory(checkData(String.valueOf(row.get("updation_history"))));
				lQuotationBean.setThcjeapayer(checkData(String.valueOf(row.get("thc_jea_payer"))));
				lQuotationBean.setThcuqrpayer(checkData(String.valueOf(row.get("thc_uqr_payer"))));
				lQuotationBean.setPhcpayer(checkData(String.valueOf(row.get("phc_payer"))));
				lQuotationBean.setQty1(checkDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lQuotationBean.setRate1(checkDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lQuotationBean.setQty2(checkDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lQuotationBean.setRate2(checkDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lQuotationBean.setQty3(checkDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lQuotationBean.setRate3(checkDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lQuotationBean.setTrans(Boolean.valueOf(checkData(String.valueOf(row.get("is_trans"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setThcqahmdpayer(checkData(String.valueOf(row.get("thc_qahmd_payer"))));
				lQuotationBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
				lQuotationBean.setMtmonitoring(checkData(String.valueOf(row.get("mt_monitor_payer"))));
				lQuotationBean.setApproveby(checkInvoiceGenerated(quotation,lQuotationBean));
				
				if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N"))  && !bean.getQuotationType().equals("TENDER") && bean.isVerify() && !userId.equals("E276") && !userId.equals("E046")){
					lQuotationBean.setApproveby("Y");
				}else if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N")) && bean.isVerify() && bean.getQuotationType().equals("TENDER")){
					lQuotationBean.setApproveby("Y");
				}
					
				 

				if (checkData(getcheckServiceiscodeexists(checkData((String) row.get("sector")))).isEmpty()) {				 
					lQuotationBean.setSectorCode("");
					lQuotationBean.setSectorName("");
				} else {
					lQuotationBean.setPortList(getServicePort(checkData((String) row.get("sector"))));
				}

				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));

				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(quotation, lQuotationBean, i);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				DebitQuotationBean be = new DebitQuotationBean();
				be.setChargesDetails(list);
				ArrayList<DebitQuotationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String quotation, DebitQuotationBean lQuotationBean, int chargedet) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSon(quotation, lQuotationBean, 1);

		return result;

	}

	@Override
	public List<DebitQuotationBean> getQuotationSummary(String quotation) {
		List<DebitQuotationBean> list = new ArrayList<>();
		DebitQuotationBean lQuotationBean = new DebitQuotationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(quotation);
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setMloCode(checkData((String) row.get("mlo_short_name")) + "-" + checkData((String) row.get("mlo_name")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lQuotationBean.setExchangeRate(checkData((String) row.get("RATE")));
				lQuotationBean.setPayerCode(checkData((String) row.get("payer")));
				lQuotationBean.setAddress(checkData((String) row.get("mloaddress")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel_name")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setMlo(checkData((String) row.get("mlo_code")));
				lQuotationBean.setMloType(checkData((String) row.get("mlo_Type")));
				lQuotationBean.setOldQuotationNo(checkData((String) row.get("old_quotation_no")));
				lQuotationBean.setPayerList(getPayerFromPort(lQuotationBean));
				lQuotationBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lQuotationBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
				lQuotationBean.setTendershare(checkData(String.valueOf(row.get("tendor_share"))));
				lQuotationBean.setTeus(checkData((String) row.get("teus")));
				if(!lQuotationBean.getOldQuotationNo().isEmpty()){
					lQuotationBean.setCreatedby(checkData((String) row.get("ratereq_create_by")).isEmpty()?
							checkData((String) row.get("CREATED_BY")):checkData((String) row.get("ratereq_create_by")));
					lQuotationBean.setCreateddt(checkData((String) row.get("ratereq_create_dt")).isEmpty()?
							checkData((String) row.get("CREATED_DT")):checkData((String) row.get("ratereq_create_dt")) );
					lQuotationBean.setApprovedby(checkData((String) row.get("CREATED_BY")));
					lQuotationBean.setApproveDate(checkData((String) row.get("CREATED_DT")));
				}				
				lQuotationBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lQuotationBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));
				lQuotationBean.setIsprivate(Boolean.valueOf(checkData(String.valueOf(row.get("is_private"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("all_in_rate"))).equals("Y") ? "true" : "false"));	
				lQuotationBean.setVerify(Boolean.valueOf(checkData(String.valueOf(row.get("verify_flag"))).equals("Y") ? "true" : "false"));	
				lQuotationBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				
				lQuotationBean.setSubslot(checkData((String) row.get("sub_slot")));
				lQuotationBean.setSlotname(checkData((String) row.get("slotname")));
			   int k = jdbcTemplate.queryForObject(DebitQuotationQueryUtil.GET_IWS_EXISTS,new Object[]{quotation}, Integer.class);
			   lQuotationBean.setFiles(fetchFileName(quotation));
			   lQuotationBean.setContainerType(checkData(String.valueOf(row.get("container_type"))));
			   lQuotationBean.setIwspayer(k);
			}
			getQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void getQuotationDetails(String quotation, DebitQuotationBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<DebitQuotationBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.fetchPortPairView + "   order by a.qpp_id", new Object[] { quotation });

			for (Map row : rows) {

				DebitQuotationBean lQuotationBean = new DebitQuotationBean();
				lQuotationBean.setVessel(bean.getVessel());
				lQuotationBean.setVoyage(bean.getVoyage());
				lQuotationBean.setQuotationType(bean.getQuotationType());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector")));
				lQuotationBean.setSectorName(checkData((String) row.get("sector_name")));
				lQuotationBean.setPayerCode(checkData((String) row.get("payer")) + "-" + checkData((String) row.get("payername")));
				lQuotationBean.setPayment(checkData((String) row.get("location")));
				lQuotationBean.setMloType(checkData((String) row.get("mlo_Type")));
				lQuotationBean.setLocation(checkData((String) row.get("payerLocation")));
				lQuotationBean.setAddress(checkData((String) row.get("payeraddress")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")) + " " + checkData(String.valueOf(row.get("updation_history"))));
				lQuotationBean.setPhcpayer(checkData(String.valueOf(row.get("phcpayername"))));
				lQuotationBean.setMloCode(bean.getMlo());
				lQuotationBean.setTermsofshipment(checkData((String) row.get("TERMS_OF_SHIPMENT")));
				lQuotationBean.setQty1(checkDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lQuotationBean.setRate1(checkDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lQuotationBean.setQty2(checkDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lQuotationBean.setRate2(checkDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lQuotationBean.setQty3(checkDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lQuotationBean.setRate3(checkDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lQuotationBean.setTrans(Boolean.valueOf(checkData(String.valueOf(row.get("is_trans"))).equals("Y") ? "true" : "false"));
				lQuotationBean.setThcjeapayer(checkData(String.valueOf(row.get("thcjea_payer_name"))));
				lQuotationBean.setThcuqrpayer(checkData(String.valueOf(row.get("thcuqr_payer_name"))));
				lQuotationBean.setThcqahmdpayer(checkData(String.valueOf(row.get("thcqahmdpayername"))));
				lQuotationBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
				lQuotationBean.setMtmonitoring(checkData(String.valueOf(row.get("mtpayername"))));
				ArrayList hanson = getQuotationHandSon(quotation, lQuotationBean);

				List jvhanson = getJVQuotation(lQuotationBean);

				lQuotationBean.setHandson(hanson);

				lQuotationBean.setJvQuot(jvhanson);

				list.add(lQuotationBean);
				DebitQuotationBean be = new DebitQuotationBean();
				be.setChargesDetails(list);
				ArrayList<DebitQuotationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public ArrayList editQuotationHandSon(String quotation, DebitQuotationBean lQuotationBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_CHARGES_SUR,
					new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();

				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
//				map.put("M20", checkDoubleData(String.valueOf(row.get("M20")))<0?"NIL":row.get("M20"));
//				map.put("M40", checkDoubleData(String.valueOf(row.get("M40")))<0? "NIL":row.get("M40"));
//				map.put("M45", checkDoubleData(String.valueOf(row.get("M45")))<0?"NIL":row.get("M45"));
//				map.put("D45", checkDoubleData(String.valueOf(row.get("D45")))<0?"NIL": row.get("D45"));
//				map.put("D20", checkDoubleData(String.valueOf(row.get("D20")))<0?"NIL": row.get("D20"));
//				map.put("D40", checkDoubleData(String.valueOf(row.get("D40")))<0?"NIL": row.get("D40"));
				
				map.put("M20", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":row.get("M20"));
				map.put("M40", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":row.get("M40"));
				map.put("M45", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":row.get("M45"));
				map.put("D45", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": row.get("D45"));
				map.put("D20", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": row.get("D20"));
				map.put("D40", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": row.get("D40"));
				
				map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList getQuotationHandSon(String quotation, DebitQuotationBean lQuotationBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_CHARGES_SUR,
					new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {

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
//					map.put("M20", checkDoubleData(String.valueOf(row.get("M20")))<0?"NIL":row.get("M20"));
//					map.put("M40", checkDoubleData(String.valueOf(row.get("M40")))<0? "NIL":row.get("M40"));
//					map.put("M45", checkDoubleData(String.valueOf(row.get("M45")))<0?"NIL":row.get("M45"));
//					map.put("D45", checkDoubleData(String.valueOf(row.get("D45")))<0?"NIL": row.get("D45"));
//					map.put("D20", checkDoubleData(String.valueOf(row.get("D20")))<0?"NIL": row.get("D20"));
//					map.put("D40", checkDoubleData(String.valueOf(row.get("D40")))<0?"NIL": row.get("D40"));
					
					map.put("M20", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":row.get("M20"));
					map.put("M40", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":row.get("M40"));
					map.put("M45", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":row.get("M45"));
					map.put("D45", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": row.get("D45"));
					map.put("D20", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": row.get("D20"));
					map.put("D40", checkData((String) row.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": row.get("D40"));
					
					map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
				}

				hanson.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	private HashMap fetchCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.quotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	
	private List<DebitQuotationFileBean> fetchFileName(String quotationNo) {

		List<DebitQuotationFileBean> quotCharges = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotationNo;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	DebitQuotationFileBean bean=new DebitQuotationFileBean();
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

	private HashMap fetchEditCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.editquotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public void deleteQuotation(String quotation,String qppid) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		// jdbcTemplate.update(QuotationQueryUtil.deleteCharges, new Object[] {
		// quotation });
		// jdbcTemplate.update(QuotationQueryUtil.deletePortPair, new Object[] {
		// quotation });

		DebitQuotationBean bean = editAditLog(quotation);
		//jdbcTemplate.update(QuotationQueryUtil.deleteQuotation, new Object[] { userId, quotation });
		jdbcTemplate.update(DebitQuotationQueryUtil.invalidportpair, new Object[] {  userId,quotation,Integer.parseInt(qppid) });
		
		String forCrr = jdbcTemplate.queryForObject(DebitQuotationQueryUtil.old_Quot, String.class,quotation);
		Integer count = jdbcTemplate.queryForObject(DebitQuotationQueryUtil.checkPrsnc_crr, Integer.class,forCrr);
		if(count!=0){
			jdbcTemplate.update(DebitQuotationQueryUtil.CRR_inactive, new Object[] { forCrr });			
		}

		UserLog userLog = userlogDao.userLogForDelete(bean, quotation, userId);
		auditLogDao.auditLogForDelete(bean, userLog, quotation);
	}

	@Override
	public String getcheckmloisexists(String mlo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlocode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.Check_mlo_code, new Object[] { mlo });
		for (Map row : rows) {
			mlocode = String.valueOf(row.get("mlo_code"));
		}
		return mlocode;
	}

	@Override
	public String getcheckmlopayerexists(String mlo, String payer, String pol, String pod) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String payercode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.Check_mlo_Payer_code, new Object[] { checkData(mlo).trim(),
				checkData(payer).trim(), checkData(payer).trim() });
		// checkData(pol).trim(), checkData(pod).trim(),
		for (Map row : rows) {
			payercode = checkData(String.valueOf(row.get("payer_code")));
		}

		return payercode;
	}

	@Override
	public boolean getcheckQuotationTypeexists(String quotationType) {

		boolean flag = false;
		try {
			if (checkData(quotationType).toUpperCase().equals("Tender".toUpperCase()) || checkData(quotationType).toUpperCase().equals("Contract".toUpperCase())
					|| checkData(quotationType).toUpperCase().equals("OnGoing".toUpperCase())
					|| checkData(quotationType).equals("OneOff".toUpperCase())
					|| checkData(quotationType).toUpperCase().equals("DeadFreight".toUpperCase())
					|| checkData(quotationType).toUpperCase().equals("SlotSwap".toUpperCase())) {
				flag = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	@Override
	public String getcheckCURRENCYisexists(String currency) {
		String exrate = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.checkcurrency, new Object[] { currency });
		for (Map row : rows) {
			exrate = String.valueOf(row.get("CURRENCY_DEFAULT"));
		}

		return exrate;
	}

	public String getcheckServiceiscodeexists(String servicename) {
		String servicecode = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.checksectorcode, new Object[] { servicename });
		for (Map row : rows) {
			servicecode = String.valueOf(row.get("sector_code"));
		}

		return servicecode;
	}

	@Override
	public String getcheckServiceisexists(String servicename) {
		String servicecode = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.checksector, new Object[] { servicename,servicename });
		for (Map row : rows) {
			servicecode = String.valueOf(row.get("sector_code"));
		}

		return servicecode;
	}

	@Override
	public String getcheckportisexists(String sector, String portname) {
		String portcode = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if (sector.equals("ALL")  || sector.contains("ADHOC")) {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.checkport, new Object[] { portname });
			for (Map row : rows) {
				portcode = String.valueOf(row.get("port_code"));
			} 
		} else {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.CHECK_SECTOR_PORT_EXISTS, new Object[] {
				checkData(sector).trim(), checkData(portname).trim() });
		for (Map row : rows) {
			portcode = String.valueOf(row.get("port_id"));
		}
		}

		return portcode;
	}

	@Override
	public String getcheckpolpodisexists(String portname) {
		String portcode = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.checkport, new Object[] { portname });
		for (Map row : rows) {
			portcode = String.valueOf(row.get("port_code"));
		}

		return portcode;
	}

	@Override
	public String getchecksurchargeisexists(String surname) {
		String surcode = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.checksurcharge, new Object[] { surname });
		for (Map row : rows) {
			surcode = String.valueOf(row.get("sur_code"));
		}

		return surcode;
	}

	public String checkInvoiceGenerated(String quotation,DebitQuotationBean  lQuotationBean) {
		String approvedby = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.checkingquots, new Object[] { quotation, lQuotationBean.getPol(), lQuotationBean.getPod() });
		for (Map row : rows) {
			approvedby = checkData(String.valueOf(row.get("quotation_no")));
			lQuotationBean.setInvoiceDt(String.valueOf(row.get("invoicedt")));
			
		}

		return approvedby;
	}

	@Override
	public String getCustomerEmail(String mlocode) {
		String approvedby = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.CUSTOMER_EMAIL, new Object[] { mlocode });
		for (Map row : rows) {
			approvedby = checkData(String.valueOf(row.get("MLO_FINANCE_EMAIL")));
		}

		return approvedby;
	}

	@Override
	public List getPerviousQuotation(DebitQuotationBean bean) {
		List list = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = new ArrayList<>();
			if(!checkData(bean.getQuotationNo()).isEmpty()){
				  rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_LAST_QUOTATION_EDIT ,
						new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(),bean.getQuotationNo(), bean.getPol(),
						  bean.getPod(), bean.getMloCode(),bean.getQuotationNo() });
			}else{
				 rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_LAST_QUOTATION ,
							new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(),  bean.getPol(),
							  bean.getPod(), bean.getMloCode()  });
			}

			
			for (Map row : rows) {

				HashMap map = new HashMap();
				String surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("QUOT", row.get("QUOTATION_NO"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));

				list.add(map);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return list;
	}

	public List getJVQuotation(DebitQuotationBean bean) {
		List list = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_JV,
					new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(),bean.getValidFrom(),bean.getValidTill(),bean.getSectorCode()  });
			if(bean.getQuotationType()!=null) {
				if(bean.getQuotationType().equals("ONEOFF")){
					  rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_JV_VOYAGE,
								new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(),bean.getValidFrom(),bean.getValidTill(),bean.getVessel(),bean.getVoyage(),bean.getSectorCode() });
					}
			}

			 
			for (Map row : rows) {

				HashMap map = new HashMap();
				String surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("TARIFF", row.get("JV_TARIFF_NO"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));

				list.add(map);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return list;
	}
	@Override
	public String getPayerCode(String payername) {
		String error = "";
		String payercode = "";
		String payeractive = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.CHECK_PAYER, new Object[] { payername,payername});
		for (Map row : rows) {
			payercode = checkData(String.valueOf(row.get("payer_code")));
			payeractive = checkData(String.valueOf(row.get("payer_active")));
		}
		if(checkData(payercode).isEmpty()){
			error=payername +" Payer Not available in system.";
		}if(checkData(payeractive).equals("N")){
			error=payername +" Payer Not active in system.";
		}
		return error;
	}
	
	@Override
	public String getPhcPayerCode(String payername) {
		String error = "";
		String payercode = "";
		String payeractive = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.CHECK_PAYER, new Object[] { payername,payername});
		for (Map row : rows) {
			payercode = checkData(String.valueOf(row.get("payer_code")));
		}
		 
		return payercode;
	}
	
	

	@Override
	public String getSubslotcode(String subslotCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String slotCode ="";
		try{
			int count = jdbcTemplate.queryForObject(DebitQuotationQueryUtil.subslotcount, new Object[] { subslotCode},Integer.class);
			if(count > 0){
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.subslotCode, new Object[] { subslotCode});
				for (Map row : rows) {
					slotCode = checkData(String.valueOf(row.get("mlo_code")));
				}
			}else {
				slotCode ="";
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return slotCode;
	}

	@Override
	
	public void insertFiles(String quotationNumber, String  filename,String  path)  {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
			 	jdbcTemplate.update(DebitQuotationQueryUtil.INSERT_FILES, new Object[] { quotationNumber, filename,path });
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
@Override
	
	public void verifyFlag(String quotationNumber, String  flag)  {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
			 	jdbcTemplate.update(DebitQuotationQueryUtil.UPDATE_VERIFY_QUOT, new Object[] { flag,userId,quotationNumber});
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
	public String rateQuotCom(String quotation) {
		String html="";
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.RATE_QUOT_COMP, new Object[] {quotation});
				for (Map row : rows) {
				
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty() || 
							!checkData(String.valueOf(row.get("D40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("D45_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M20_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M45_com"))).isEmpty()
							){
						html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tbody  style=\"border: 1px solid black;\"><tr>";
					html=html+"<td  colspan=2><b>Quotation No:</b></td><td  colspan=2>"+row.get("quotation_no")+"</td></tr> ";
					html=html+"<tr><td  colspan=2> <b>POL : </b></td><td  colspan=2>"+row.get("pol")+"</td></tr>";
					html=html+"<tr><td  colspan=2><b> POD : </b></td><td  colspan=2>"+row.get("pod")+"</td></tr>";
					html=html+"<tr><td  colspan=2> <b>Customer :</b> </td><td  colspan=2>"+row.get("Customer")+"</td></tr>";
					html=html+"<tr><td colspan=4> <b>Quotation Rate and Rate Control Comparison</b> </td></tr>";
					
					html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tr style='background: rgb(211, 190, 214)'>";
					html=html+"<th style=\"border: 1px solid black;\">Type/Size</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >Quot</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >RATE CONTROL FLOOR</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >RATE CONTROL CEIL</th>";
					html=html+"</tr>";
					
					
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty()){
						html=html+"<tr>";
						html=html+"<td style=\"border: 1px solid black;\">D20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("D40_com"))).isEmpty()){
						html=html+"<tr>";
						html=html+"<td style=\"border: 1px solid black;\">D40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("D45_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M20_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M40_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M45_com"))).isEmpty()){
						html=html+"<tr>";
						html=html+"<td style=\"border: 1px solid black;\">M45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45_ceil")+"</td>";
						html=html+"</tr>";
					}
					 
			 
					html=html+" </tbody></table>";
				
					html=html+" </table>";
					html=html+" <br><br>";
					}
					
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return html;
	}
	
	public String rateQuotComSin(String quotation) {
		String html="";
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.RATE_QUOT_COMP_SIN, new Object[] {quotation});
				for (Map row : rows) {
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty() || 
							!checkData(String.valueOf(row.get("D40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("D45_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M20_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M45_com"))).isEmpty()
							){
						html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tbody  style=\"border: 1px solid black;\"><tr>";
					html=html+"<td><b>Quotation No:</b></td><td>"+row.get("quotation_no")+"</td></tr> ";
					html=html+"<tr><td> <b>POL : </b></td><td>"+row.get("pol")+"</td></tr>";
					html=html+"<tr><td><b> POD : </b></td><td>"+row.get("pod")+"</td></tr>";
					html=html+"<tr><td> <b>Customer :</b> </td><td>"+row.get("Customer")+"</td></tr>";
					html=html+"<tr><td> <b>Quotation Type :</b> </td><td>"+row.get("quotation_type")+"</td></tr>";
					if(checkData(String.valueOf(row.get("quotation_type"))).equals("ONEOFF")){
						html=html+"<tr><td> <b>Vessel :</b> </td><td>"+row.get("Vessel")+"</td></tr>";
						html=html+"<tr><td> <b>Voyage :</b> </td><td>"+row.get("voyage")+"</td></tr>";
					}
				
					html=html+"<tr><td colspan=2> <b>Quotation Rate and Rate Control Comparison</b> </td></tr><tr><td colspan=2>";
					
					html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tr style='background: rgb(211, 190, 214)'>";
					html=html+"<th style=\"border: 1px solid black;\"  >Type/Size</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >Quot</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >RATE CONTROL FLOOR</th>";
					html=html+"</tr>";
				
					
							
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty()){
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20_floor_rate")+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("D40_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("D45_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M20_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M40_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M45_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					html=html+"</table><td></tr>";
				 
					html=html+"<br></tbody>";
					html=html+" </table>";
					}
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return html;
	}

	@Override
	public String ofRateComparision(String oldQuotationNo, int oldqppid, String newQuotationNo, int newqppid) {

		String html="";
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.OF_RATE_QUOT_COMP_SIN, new Object[] {oldQuotationNo,oldqppid,newQuotationNo,newqppid});
				for (Map row : rows) {
					if(!checkData(String.valueOf(row.get("D20"))).isEmpty() || 
							!checkData(String.valueOf(row.get("D40"))).isEmpty() ||
							!checkData(String.valueOf(row.get("D45"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M20"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M40"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M45"))).isEmpty()
							){
				    html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tbody  style=\"border: 1px solid black;\"><tr>";				 
					html=html+"<tr><td><b>POL : </b></td><td>"+row.get("pol")+"</td></tr>";
					html=html+"<tr><td><b> POD : </b></td><td>"+row.get("pod")+"</td></tr>";
					html=html+"<tr><td> <b>Customer :</b> </td><td>"+row.get("Customer")+"</td></tr>";
					html=html+"<tr><td> <b>Quotation Type :</b> </td><td>"+row.get("quotation_type")+"</td></tr>";
					
					html=html+"<tr><td colspan=2> <b>OF Rate comparision between Old Quot and New Quot</b> </td></tr><tr><td colspan=2>";
					
					html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tr style='background: rgb(211, 190, 214)'>";
					html=html+"<th style=\"border: 1px solid black;\"  >Type/Size</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >Old Quot("+row.get("quotation_no")+")</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >New Quot("+row.get("nquotation_no")+")</th>";
					html=html+"</tr>";
				
					
							
					if(!checkData(String.valueOf(row.get("D20"))).isEmpty()){
						String sd20[]=String.valueOf(row.get("D20")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd20[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd20[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("D40"))).isEmpty()){
						String sd40[]=String.valueOf(row.get("D40")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd40[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd40[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("D45"))).isEmpty()){
						String sd45[]=String.valueOf(row.get("D45")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd45[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sd45[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("M20"))).isEmpty()){
						String sM20[]=String.valueOf(row.get("M20")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM20[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM20[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("M40"))).isEmpty()){
						String sM40[]=String.valueOf(row.get("M40")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM40[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM40[1]+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("M45"))).isEmpty()){
						String sM45[]=String.valueOf(row.get("M45")).split("-");
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM45[0]+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+sM45[1]+"</td>";
						html=html+"</tr>";
						
					}
					html=html+"</table></tb></tr>";
				 
					html=html+"<br></tbody>";
					html=html+" </table>";
					}
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return html;
	
	}

	@Override
	public List<DebitQuotationBean> getSlot() {
		List<DebitQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getSubSlot);

			for (Map row : rows) {
				DebitQuotationBean sbean = new DebitQuotationBean();
				sbean.setId((String) row.get("mlo_code"));
				sbean.setText((String) row.get("mlo_short_name") ); // +
			 

				lQuotationBean.add(sbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSlot", e);
		}
		return lQuotationBean;
	}
	
	@Override
	public List<String> getquoteSur(String quotNo){
		List<String> qtnsr = new ArrayList<>();
		try{
			qtnsr=(jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_QUOT_SUR,String.class,quotNo));
//			accountHeadMasterBean.setInclusionPortList(jdbcTemplate.query(PhcExclusionQueryUtil.EDIT_INCLUSION_PORT_LIST, new BeanPropertyRowMapper<String>(String.class),id));
		}catch(Exception e){
			e.printStackTrace();
		}
		return qtnsr;
	}
	
	@Override
	public	DebitNoteBean getDnHDr(String InvNo){
		DebitNoteBean dn = new DebitNoteBean();
		try{
			dn = jdbcTemplate.queryForObject(DebitQuotationQueryUtil.GET_INV_HDR, new Object[] { InvNo }, new BeanPropertyRowMapper<>(
					DebitNoteBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return dn;
	}
	
	@Override
	public List<Map<String, Object>> getinvConDtl(String invNo) {
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList("select container_id,container_type ,sur_id, qty from invoice_con_dtl icd join container_type_master ctm on ctm.container_type_id=icd.container_id where invoice_no  = ? order by sur_id", invNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	@Override
	public Boolean getSectorFlag(String quotnum,String pol, String pod,String blSector) {
		Boolean isSectorQuot = false;
		try{
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getQuotSector, quotnum,pol,pod,blSector);
			for (Map<String, Object> row3 : rows5) {
				if(row3.get("sector") != null){
				isSectorQuot = true;
				}
			}	
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSectorQuot;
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
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getQuotSector, quotnum,pol,pod,blSector);
			for (Map<String, Object> row3 : rows5) {
				if(row3.get("sector") != null){
				isSectorQuot = true;
				}
			}
			List<Map<String, Object>> rows = null; 
			if(isSectorQuot){
				rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.quoteChargesNewSector, quotnum, pol, pod, surid,blSector );
			}else{
				rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.quoteChargesNew, quotnum, pol, pod, surid);	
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
	public String getSurchargeNumber(String surchageid) {
		String surNum = null;
		try {
			List sectorList = new ArrayList();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surNo, surchageid);

			for (Map<String, Object> row : rows) {
				surNum = row.get("sur_no").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return surNum;
	}
	
	@Override
	public List<CommonUtilityBean> getdqlist() {
		List<CommonUtilityBean> lCustomerList = new ArrayList<>();
		try {
			lCustomerList = jdbcTemplate.query(DebitQuotationQueryUtil.GET_D_QUOTE_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getDesignationList", e);
		}
		return lCustomerList;
	}
	
	@Override
	public ArrayList surchargeList(String quotationNo, String invNo) {
		ArrayList surchargeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = null;
				rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.surchargeNew, quotationNo, invNo, invNo);				
			for (Map<String, Object> row : rows) {
				surchargeList.add(row.get("surcharge_id").toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return surchargeList;
	}
	
	@Override
	public ArrayList containerList() {
		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
		HashMap<String, String> map=new HashMap<>();

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getContainerDetailsNew);
			// Checks whether the result set contains more than a value
			// and matches the result to country Id and country Name
			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id").toString());
				nameList.add(row.get("container_type").toString());
				map.put(row.get("container_type_id").toString(), row.get("container_type").toString());
			}
			list.add(idList);
			list.add(nameList);
			list.add(map);
		} catch (Exception e) {
		}
		return list;
	}
	
	@Override
	public int gettingQuantityNew(String invNO, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.containerQtyNew, invNO,invNO,invNO);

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
	public ArrayList getDI20DI40(String invN0) {
		ArrayList vallist = new ArrayList();
		try {
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.DI20DI40ValueQuery, invN0);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";
				
				if (row.get("REMARKS") != null)
					remarks = row.get("REMARKS").toString();
				
				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
				
				vallist.add(row.get("DI20").toString());//0
				vallist.add(row.get("DI40").toString());//1
				vallist.add(row.get("mi20").toString());//2
				vallist.add(row.get("mi40").toString());//3
				vallist.add(row.get("FLEXI_20").toString());//4

				vallist.add(remarks);//5
				vallist.add(row.get("RI20").toString());//6
				vallist.add(row.get("RI40").toString());//7

				vallist.add(row.get("IMCO_20").toString());//8
				vallist.add(row.get("IMCO_40").toString());//9

				vallist.add(row.get("FLEXI_40").toString());//10
				
				vallist.add(row.get("OOG20").toString());//11
				vallist.add(row.get("OOG40").toString());//12
				
				vallist.add(special);//13
				
				vallist.add(row.get("OOGI20").toString());//14
				vallist.add(row.get("OOGI40").toString());//15
				
				vallist.add(row.get("ODO20").toString());//16
				vallist.add(row.get("ODO40").toString());//17
				
				vallist.add(row.get("DI45").toString());//18
				vallist.add(jdbcTemplate.queryForObject(DebitQuotationQueryUtil.getBlSectorCompany,new Object[]{invN0},String.class));//19
				vallist.add(row.get("pol").toString());//20
				vallist.add(row.get("fpod").toString());//21
				vallist.add(row.get("sector").toString());//22
				vallist.add(row.get("bl_no").toString());//23
				vallist.add(row.get("sailing_dt").toString());//24
				vallist.add(row.get("mlo").toString());//25
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}
	
	@Override
	public float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount ) {
		float rate = 0;
		try {
			
			List<Map<String, Object>> rows = null; 
			if(sectorFlag){
				rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getLumpSumRateSector, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
			}else{
				rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getLumpSumRate, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);	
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
	public List<Map<String, Object>> getThcRate(String quotNo,String pol,String pod){
		List<Map<String, Object>> rows1 = new ArrayList<>();
		try{
			rows1 = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getTHCRate, quotNo,pol,pod);		
		}catch(Exception e){
			e.printStackTrace();
		}
		return rows1;
	}
	
	@Override
	public String getOOGSlotValue(String invNo) {
		String OOGSlotVal = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.oogslotclassquery, invNo);
			for (Map<String, Object> row : rows) {
				OOGSlotVal = row.get("OOG_SLOT_LOSS").toString();
			}
		} catch (Exception e) {
		}
		return OOGSlotVal;
	}
	
	@Override
	public ArrayList getIMCOFLEXI(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("FLEXI_20").toString());
				vallist.add(row.get("FLEXI_40").toString());
				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}
	
	@Override
	public ArrayList getOOGQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_OOG_QTY, blno);
			for (Map<String, Object> row : rows) {
				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}
	
	@Override
	public ArrayList getReeferQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_REFER_QTY, blno);
			for (Map<String, Object> row : rows) {
				vallist.add(row.get("R20").toString());
				vallist.add(row.get("R40").toString());
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}
	
	@Override
	public ArrayList getd20d40id() {
		ArrayList d20d40idlist = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getIdforD20);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getIdforD40);

			for (Map<String, Object> row : rows) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}
			for (Map<String, Object> row : rows1) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}

			d20d40idlist.add("1"); // M20 FOR MI20
			d20d40idlist.add("2"); // M40 FOR MI40

			d20d40idlist.add("24"); // R20
			d20d40idlist.add("26"); // R40

			d20d40idlist.add("43"); // OOG20
			d20d40idlist.add("52"); // OOG40

			d20d40idlist.add("53"); // RI20
			d20d40idlist.add("54"); // RI40

		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20d40idlist;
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
				rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.quoteChargesNewSector, quotnum, pol, pod, surid,blSector);
			}else{
				rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.quoteChargesNew, quotnum, pol, pod, surid);	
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
	public HashMap getValueRI20RI40(String blno) {
		HashMap mapp = new HashMap();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.DI20DI40ValueQuery, blno);

			for (Map<String, Object> row : rows) {
				mapp.put("RI20", row.get("RI20").toString());
				mapp.put("RI40", row.get("RI40").toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapp;
	}
	
	@Override
	public ArrayList  gettingQuantity (String blno) {
		int quantity = 0;
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {
				vallist.add(row.get("m20").toString());
				vallist.add(row.get("m40").toString());
				vallist.add(row.get("m45").toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}
	
	@Override
	public List<Map<String, Object>> getPayerDetails(String quotNo,String pol,String pod){
		List<Map<String, Object>> checkTHCPayer = new ArrayList<>();
		try{
			checkTHCPayer = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_thc_payer, quotNo,pol,pod);
		}catch(Exception e){
			e.printStackTrace();
		}
		return checkTHCPayer;
	}
	 
	@Override
	public Float gettingSlotMessageINMAA(String blno) {
		Float weight = 0.0f;
		try {
			  weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT_INMAA, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT1_INMAA, new Object[]{blno}, Float.class);
			 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}
	
	@Override
	public List<Map<String, Object>>  getBlDetails(String blNo){
		List<Map<String, Object>> rowsda = new ArrayList<>();
		try{
			rowsda = jdbcTemplate.queryForList("select voyage_id as voyage,(select company_wise  from voyage vv where vv.voyage_id = loading_summary.voyage_id) company_wise,simvesselname(split_part(voyage_id,'-',1)) vesselName ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId,mlo,m20 unit20,m40+45 unit40,pol,pod,fpod from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)", blNo);		
		}catch(Exception e){
			e.printStackTrace();
		}
		return rowsda;
	}
	
	@Override
	public List<Map<String, Object>>  getVoyCount(String blNo){
		List<Map<String, Object>> rowsda = new ArrayList<>();
		try{
			rowsda = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_VOYAGE_DATA, blNo);		
		}catch(Exception e){
			e.printStackTrace();
		}
		return rowsda;
	}
	
	@Override
	public List<Map<String, Object>>  getLoadCkCnt(String loading_id){
		List<Map<String, Object>> rowsda = new ArrayList<>();
		try{
			rowsda = jdbcTemplate.queryForList("select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?", loading_id);		
		}catch(Exception e){
			e.printStackTrace();
		}
		return rowsda;
	}

	@Override
	public Float gettingSlotMessage(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			  weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT1, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	@Override
	public List<Map<String, Object>>  getInvDetails(String InvNo){
		List<Map<String, Object>> rowsda = new ArrayList<>();
		try{
			rowsda = jdbcTemplate.queryForList(DebitQuotationQueryUtil.GET_INV_HDR,   InvNo );		
		}catch(Exception e){
			e.printStackTrace();
		}
		return rowsda;
	}
	
	@Override
	public HashMap getSurchargeList() {
		List<Map<String, Object>> rows = null;
		HashMap hm = new HashMap<>();
		try {
			rows = jdbcTemplate.queryForList(DebitQuotationQueryUtil.getSurcharge);
			for(Map a :rows){
				hm.put(a.get("sur_code"),a.get("sur_name") );
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return hm;
	}
	
}
