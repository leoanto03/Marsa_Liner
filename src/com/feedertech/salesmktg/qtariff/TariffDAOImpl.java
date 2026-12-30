package com.feedertech.salesmktg.qtariff;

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
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqQueryUtil;
import com.google.gson.Gson;

@Repository
public class TariffDAOImpl implements TariffDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuotationDAOImpl.class);
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<TariffBean>();
		try {
			HashMap<String, List<TariffBean>> map = new HashMap<>();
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
	public List<TariffBean> getQuotationList(int limit, int offset) {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
			String query =TariffQueryUtil.GETCODESTANDARDALL;
			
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
				if (userId.equalsIgnoreCase("E708") || userId.equalsIgnoreCase("E833") || userId.equalsIgnoreCase("E834") || userId.equalsIgnoreCase("E835")) {
					query = query + " and pol  in ("+userDetails.getUserPortStr()+")";
				}
			}
			
			query=query+" order by a.created_dt desc) a  limit 100 ";
			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(TariffBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getTransQuotList", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3686","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lQuotationBean;
	}
	
	
	@Override
	public List<TariffBean> getMRGList(int limit, int offset) {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
			String query =TariffQueryUtil.GETCODESTANDARDALLForMRG;
			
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
				if (userId.equalsIgnoreCase("E708") || userId.equalsIgnoreCase("E833") || userId.equalsIgnoreCase("E834") || userId.equalsIgnoreCase("E835")) {
					query = query + " and pol  in ("+userDetails.getUserPortStr()+")";
				}
			}
			
			query=query+" order by quotationNo desc, a.created_dt desc) a  limit 100 ";
			System.out.println(query);
			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(TariffBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getTransQuotList", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3686","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lQuotationBean;
	}

	@Override
	public List<TariffBean> getQuotation(String quotation) {

		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String query =TariffQueryUtil.GET_QUOTATION ;
			String location="";			 
			location=userDetails.getCompanyCode();
			if(agentId){
				query = query + " AND created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			} 
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001")){				 
//					query = query + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003'  or sector_code='ADHOC1') ";
				 
			}/*else 	if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") && (userId.equalsIgnoreCase("E151") || userId.equalsIgnoreCase("E322"))) {
				query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0003')) "
						+ "    or (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
						+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))"						 
						+ ") ";
			}*/
//			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E807"))){
//					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001'  or sec_company_code ='C0028' )"
//							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
//			 }
//			if(!userId.equalsIgnoreCase("M001") && 
//					!userId.equalsIgnoreCase("E002") && 
//					!userId.equalsIgnoreCase("E427") && 
//					!userId.equalsIgnoreCase("E046")){
//				
//				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
//				
//			}
			 
			
			query =query + " order by a.created_dt desc) a where quotationNo like '%"
					+ checkData(quotation).toUpperCase().trim() + "%'  limit 50";
			//System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> getMRG(String quotation) {

		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String query =TariffQueryUtil.GET_MRG ;
			String location="";			 
			location=userDetails.getCompanyCode();
			if(agentId){
				query = query + " AND created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			} 
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001")){				 
//					query = query + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003'  or sector_code='ADHOC1') ";
				 
			}/*else 	if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") && (userId.equalsIgnoreCase("E151") || userId.equalsIgnoreCase("E322"))) {
				query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0003')) "
						+ "    or (QPP.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
						+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))"						 
						+ ") ";
			}*/
//			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E807"))){
//					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001'  or sec_company_code ='C0028' )"
//							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
//			 }
//			if(!userId.equalsIgnoreCase("M001") && 
//					!userId.equalsIgnoreCase("E002") && 
//					!userId.equalsIgnoreCase("E427") && 
//					!userId.equalsIgnoreCase("E046")){
//				
//				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
//				
//			}
			 
			
			query =query + " order by a.created_dt desc) a where quotationNo like '%"
					+ checkData(quotation).toUpperCase().trim() + "%'  limit 50";
			//System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> getMloMaster() {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getMLOName);

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> portListOri() {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.portsOri +" order by port_code asc");

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> getMloMasterAll() {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getMLOName_ALL);

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> getPayementCenter() {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.PAYMENT_CENTER);

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> getPayer(String mlocode) {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getPayer, new Object[] { mlocode });

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> getPayer(TariffBean bean) {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getPayerQuot, new Object[] { bean.getId(),bean.getQuotationNo() });

			for (Map row : rows) {
				TariffBean sbean = new TariffBean();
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
	public List<TariffBean> getPayer() {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getPayerList, new Object[] {});

			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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
	public List<TariffBean> getPort() {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query=TariffQueryUtil.ports;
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
				TariffBean bean = new TariffBean();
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getSurcharge);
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getSurcharge_Defalut);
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getSurcharge_NDefalut);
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.containerQuery);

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
	public List getPayerFromPort(TariffBean bean) {
		List list = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.GET_PAYER_POL_POD_CUST, new Object[] { bean.getMloCode() });
			// bean.getPol(), bean.getPod(),
			for (Map row : rows) {
				TariffBean lQuotationBean = new TariffBean();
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (service.equals("ALL")  || service.contains("ADHOC")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.ports +" order by port_code asc");

				for (Map row : rows) {
					TariffBean bean = new TariffBean();
					bean.setId((String) row.get("port_code"));
					bean.setText((String) row.get("port_code"));
					bean.setPortCode((String) row.get("port_code"));
					lQuotationBean.add(bean);

				}
			} else {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.portPairQuery +" order by port_id asc", new Object[] { service });

				for (Map row : rows) {
					TariffBean bean = new TariffBean();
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
	public List<TariffBean> rateCheck(TariffBean quotationBean) {

		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
					+" inner join tariff_port_pair QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"	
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
				 if (userId.equalsIgnoreCase("E824")) {
						query = query + 
								" AND ( (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code in ('ADHOC1','GALEX','CIX','CSC','SGS')) "
								+ " and qpp.quotation_no like '%QO%') or (QPP.SECTOR is null and qpp.quotation_no like '%QT%'))  AND (QPP.POL in ('MYPKL','MYPKG') or QPP.POD in ('MYPKL','MYPKG')) ";
				 } else {
						query = query + 
								" AND ( (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') "
								+ " and qpp.quotation_no like '%QO%') or (QPP.SECTOR is null and qpp.quotation_no like '%QT%')) ";					 
				 }
			 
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
			//Sector based filter for Yuvaraj & M. Shanid
			if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E435") || userId.equalsIgnoreCase("E899")) {
				if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E899")) {
					query = query + " AND (case when Q.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
				} else {
					query = query + " AND (case when Q.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
				}
			}
			
			String portstr=userDetails.getUserPortStr(); 
			 if(agentId){
				 if (userId.equalsIgnoreCase("E672") || userId.equalsIgnoreCase("E864")) {
					 query= query+ " AND get_port_iso(QPP.POL) in ('INNSA')";
				 } else if (userId.equalsIgnoreCase("E972")) {
					 query= query+ " AND (qpp.pol in ("+portstr+") or QPP.SECTOR in ('AES'))";					 
				 } else {
					 query= query+ " AND qpp.pol in ("+portstr+")";					 
				 }
			 }
			 if (userId.equalsIgnoreCase("E672") || userId.equalsIgnoreCase("E864")) {
				 query= query+ " AND get_port_iso(QPP.POL) in ('INNSA')";
			 }

			 if (userId.equalsIgnoreCase("E824")) {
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
			
			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(TariffBean.class));
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	
	}	
	
	
	@Override
	public List<TariffBean> searchMRG(TariffBean quotationBean) {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String validCreated = quotationBean.getValidCreated();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String verify=quotationBean.getVerifyflag();
			String location="";
			location=userDetails.getCompanyCode();
			String query = "SELECT DISTINCT e.emp_id loginempid, qpp.mpp_id qpp_id, QPP.ACTIVE activeportpair,qpp.VALID_TILL,QPP.pol,QPP.pod,   Q.mrg_no quotationNo,to_char(Q.mrg_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill  " + 
					"FROM mrg_header Q " + 
					"inner join mrg_port_pair QPP on Q.mrg_no=QPP.mrg_no " + 
					"left join employee_master e on e.emp_id= ?  " + 
					"where  Q.mrg_no is not null  ";
			if(!isactive){
				query = query + " AND QPP.ACTIVE='N'";
			}else{
				query = query + " AND QPP.ACTIVE='Y'";
			}
//			//System.out.println(query);
			if(agentId){
				if (userId.equalsIgnoreCase("E681")) {
					query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"' or QPP.pol  in ('MYPKL','MYPKG'))";
				} else {
					query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				}
				if (userId.equalsIgnoreCase("E708") || userId.equalsIgnoreCase("E833") || userId.equalsIgnoreCase("E834") || userId.equalsIgnoreCase("E835")) {
					query = query + " and pol  in ("+userDetails.getUserPortStr()+")";
				}
			}
			
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(Q.mrg_no) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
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

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			
			if (!"".equals(validCreated) && validCreated != null) {
				query = query + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			

			query = query + " order by qpp.VALID_TILL  desc";

			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(TariffBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
		
	@Override
	public List<TariffBean> searchQuoation(TariffBean quotationBean) {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			String validCreated = quotationBean.getValidCreated();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String verify=quotationBean.getVerifyflag();
			String location="";
			location=userDetails.getCompanyCode();
			String query = "SELECT DISTINCT e.emp_id loginempid, qpp.tpp_id qpp_id, QPP.ACTIVE activeportpair,qpp.VALID_TILL,QPP.pol,QPP.pod,   Q.tariff_no quotationNo,to_char(Q.tariff_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill  " + 
					"FROM tariff_header Q " + 
					"inner join tariff_port_pair QPP on Q.tariff_no=QPP.tariff_no " + 
					"left join employee_master e on e.emp_id= ?  " + 
					"where  Q.tariff_NO is not null  ";
			if(!isactive){
				query = query + " AND QPP.ACTIVE='N'";
			}else{
				query = query + " AND QPP.ACTIVE='Y'";
			}
//			//System.out.println(query);
			if(agentId){
				if (userId.equalsIgnoreCase("E681")) {
					query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"' or QPP.pol  in ('MYPKL','MYPKG'))";
				} else {
					query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				}
				if (userId.equalsIgnoreCase("E708") || userId.equalsIgnoreCase("E833") || userId.equalsIgnoreCase("E834") || userId.equalsIgnoreCase("E835")) {
					query = query + " and pol  in ("+userDetails.getUserPortStr()+")";
				}
			}
			
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(Q.tariff_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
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

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			
			if (!"".equals(validCreated) && validCreated != null) {
				query = query + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			

			query = query + " order by qpp.VALID_TILL  desc";

			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(TariffBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
	@Override
	public List<Map<String, Object>> generateExcel(TariffBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
					+ "thcd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,thcm20,thcm40,thcm45,ri20,ri40,ri45,"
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
					+ "thctaod45,thctaom20,thctaom40,thctaom45,cgrsd20,cgrsd40,cgrsd45,cgrsm20,cgrsm40,cgrsm45,*   FROM QUOTATION Q"
					+" inner join tariff_port_pair QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"
					+" inner join quotationmlos_tues qcc on qcc.QUOTATION_NO= q.QUOTATION_NO and qpp.qpp_id=qcc.qpp_id"
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"
					+" inner join employee_master e on e.emp_id=? "
					+" left join sector_master on sector_master.sector_code= QPP.SECTOR  ";
					
			
			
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
				if (userId.equalsIgnoreCase("E685")) {
					wherecondition = wherecondition + " AND (  QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1')  or (QPP.pol  in ("+userDetails.getUserPortStr()+") or QPP.pod in ("+userDetails.getUserPortStr()+") or QPP.pot in ("+userDetails.getUserPortStr()+")))";
				} else {
					wherecondition = wherecondition + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1' or sector_code='SGS') ";
				}
			}
			
			
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){ 
				 wherecondition =wherecondition + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001'  or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				wherecondition = wherecondition + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			if(!checkData(sector).isEmpty()){
				wherecondition = wherecondition + " and null_or_empty(QPP.SECTOR )=false  AND QPP.SECTOR in ('"+sector+"')";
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
				wherecondition = wherecondition + " and nvl_tmpstmp(qpp.VALID_TILL,now()::timestamp without time zone) <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(qPP.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}
			if (!"".equals(validCreated) && validCreated != null) {
				wherecondition = wherecondition + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			if(userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E435") || userId.equalsIgnoreCase("E899")){				
				wherecondition = wherecondition + " and ((get_port_iso(QPP.POL) in ('AEJEA') and get_port_iso(QPP.POD) in ('IQUQR')) or (get_port_iso(QPP.POL) in ('IQUQR') and get_port_iso(QPP.POD) in ('AEJEA'))) ";				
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
	public List<Map<String, Object>> generateExcelThc(TariffBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
+ "thctaom20,thctaom40,thctaom45,* FROM QUOTATION Q inner join MLO_MASTER BA on Q.MLO_ID =BA.MLO_CODE "
+ "inner join tariff_port_pair QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO "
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
				 wherecondition =wherecondition + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001'  or sec_company_code ='C0028' or sec_company_code ='C0029')"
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
			if(userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E435") || userId.equalsIgnoreCase("E899")){				
				wherecondition = wherecondition + " and ((get_port_iso(QPP.POL) in ('AEJEA') and get_port_iso(QPP.POD) in ('IQUQR')) or (get_port_iso(QPP.POL) in ('IQUQR') and get_port_iso(QPP.POD) in ('AEJEA'))) ";				
			}
			System.out.println(query+wherecondition);

			
			  rows = jdbcTemplate.queryForList(query +wherecondition ,new Object[]{userId});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

	}
	
	
	@Override
	public List<Map<String, Object>> exportTariff(TariffBean quotationBean) {
		
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String validTo = quotationBean.getValidTo();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String location="";
			location=userDetails.getCompanyCode();
			String query = "  SELECT DISTINCT  qpp.tpp_id qpp_id, QPP.ACTIVE activeportpair,e.company_code loginuserlocation,qpp.VALID_TILL,QPP.pol,QPP.pod,  "
					+ "  Q.tariff_no quotationNo,to_char(Q.tariff_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT,  QPP.remarks remarks, TO_date(TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY'),'DD/MM/YYYY') validFrom,"
					+ "TO_date(TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY'),'DD/MM/YYYY') validTill  " + 
					" ,m20,m40,m45,d20,d40,d45,r20,r40,r45,imcom20,imcom40,imcom45,imcod20,imcod40,imcod45,imco51d20,imco51d40,   " + 
					"imco51d45,cbrd20,cbrd40,cbrd45,ewrim20,ewrim40,ewrim45,ewrid20,ewrid40,ewrid45,phcm20,phcm40,phcm45,phcd20,phcd40,phcd45,thcd20,thcd40,   " + 
					"thcd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,thcm20,thcm40,thcm45,ri20,ri40,ri45,   " + 
					"overweightd20,overweightd40,overweightd45,rated20,rated40,rated45,crsrd20,crsrd40,crsrd45,odod20,odod40,odod45,   " + 
					"tsthcm20,tsthcm40,tsthcm45,tsthcd20,tsthcd40,tsthcd45,crsrm20,crsrm40,crsrm45,mtmonid20,mtmonid40,mtmonid45,ecrsd20,ecrsd40,ecrsd45,   " + 
					"TO_CHAR(q.tariff_dt,'DD/MM/YYYY') quotation_dt, THCUMQd20, THCUMQRd20,  THCUMQRd45,  THCDOHd40,  THCDOHd45,     THCDOHd20, THCHMDd20,     "
					+ "  THCHMDd40, THCHMDd45, ecrsm20 ,ecrsm40 ,ecrsm45 ,bafd20,bafd40,bafd45,bafm20, bafm40, bafm45,overweightm20,overweightm40,overweightm45, ratem20,ratem40,ratem45,flexim20,flexim40, "
					+ "flexim45,odom20,odom40,odom45, imco51m20, imco51m40, imco51m45,   bbothcm20, bbothcm40, bbothcm45, bbothcd20, bbothcd40, bbothcd45, agfeem20,   " + 
					" agfeem40, agfeem45, agfeed20, agfeed40, agfeed45, tchrgm20, tchrgm40,    " + 
					"tchrgm45, tchrgd20, tchrgd40, tchrgd45, caim20, caim40, caim45, caid20,    " + 
					"caid40, caid45,lssd20,lssd40,lssd45,lssm20,lssm40,lssm45,   " + 
					"thcningbod20,thcningbod40,thcningbod45,thcningbom20,thcningbom40,thcningbom45,thctaod20,thctaod40,   " + 
					"thctaod45,thctaom20,thctaom40,thctaom45,cgrsd20,cgrsd40,cgrsd45,cgrsm20,cgrsm40,cgrsm45,mtmonim20,mtmonim40,mtmonim45,mtmonid20,mtmonid40,mtmonid45,ipaascm20,ipaascm40,ipaascm45,"
					+ "ipaascd20,ipaascd40,ipaascd45,*  FROM tariff_header Q  inner join tariff_port_pair QPP on Q.tariff_NO=QPP.tariff_NO  "
					+ "inner join tariff_port_charges qcc on qcc.tariff_NO= q.tariff_NO and qpp.tpp_id=qcc.tpp_id  left join employee_master e on e.emp_id=? ";
			
			
					
					String wherecondition=" where  Q.tariff_NO is not null";
					
					
			if(!isactive){
				wherecondition = wherecondition + " AND QPP.ACTIVE='N'";
			}else{
				wherecondition = wherecondition + " AND QPP.ACTIVE='Y'";
			}
			if(agentId){
				wherecondition = wherecondition + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			
			if (!"".equals(quotationNo) && quotationNo != null) {
				wherecondition = wherecondition + " AND upper(Q.tariff_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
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

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			System.out.println(query+wherecondition);

			  rows = jdbcTemplate.queryForList(query +wherecondition +" order by Q.tariff_no,qpp.tpp_id limit 5000",new Object[]{userId});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

		
		
	}

	@Override
	public List<TariffBean> selectQuoation(TariffBean quotationBean) {
		List<TariffBean> lQuotationBean = new ArrayList<>();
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			String sCurrentdate = sdf.format(new Date());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String sectorcompany=quotationBean.getSectorcompany();
			String quotType = quotationBean.getQuotationType();
			String location="";
			location=userDetails.getCompanyCode();
			String query = "with a as( " + 
					"    select  quotation_no,pol,pod,invoice_dt,sailing_dt from QuotwithInvoiceMatch  " + 
					"),aa as ( " + 
					"    select to_char(max(invoice_dt),'dd/mm/yyyy') invoicedt,pol,pod,quotation_no  from a group by pol,pod,quotation_no " + 
					"),ab as ( " + 
					"    select to_char(max(sailing_dt),'dd/mm/yyyy') sailingdt,pol,pod,quotation_no  from a group by pol,pod,quotation_no " + 
					"),b as ( " + 
					"    select distinct BA.MLO_SHORT_NAME mloName,QPP.SECTOR sectorname,QPP.POL,QPP.POD,Q.MLO_ID, Q.QUOTATION_NO quotationNo,Q.QUOTATION_DT,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,QPP.QPP_ID,QPP.shipper_id,pa.payer_short_name, q.CREATED_DT, " + 
					"    coalesce(substr(QPP.remarks,0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(QPP.remarks) ELSE strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)+1),'') remarks, " + 
					"    TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill ,QPP.VALID_TILL , (case WHEN strpos(substr(QPP.remarks, 1),'<>')=0 or QPP.remarks    is null THEN '' ELSE substr(QPP.remarks,strpos(substr(QPP.remarks, 1),'<>')) END) updation_history " + 
					"    FROM QUOTATION Q  " + 
					"    inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE  " + 
					"    inner join tariff_port_pair QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO  " + 
					"     inner join payer_master pa on    pa.payer_code= QPP.shipper_id   " + 
					"     left join sector_master on sector_master.sector_code= QPP.SECTOR    " + 
					"     WHERE QPP.ACTIVE='Y'   and Q.QUOTATION_NO like '%QO%'  ";
			
			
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
			query = query + ") " + 
					"select b.*,a1.invoicedt approveby,a2.sailingdt from b left join aa as a1 on a1.quotation_no=b.quotationNo and a1.pol=b.pol and a1.pod=b.pod "
					+ " left join ab as a2 on a2.quotation_no=b.quotationNo and a2.pol=b.pol and a2.pod=b.pod  order by   QUOTATION_DT desc";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});
//			 DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
//			   LocalDateTime now = LocalDateTime.now();  
//			   System.out.println(dtf.format(now));  
			for (Map row : rows) {
				TariffBean bean = new TariffBean();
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

				if (!location.equalsIgnoreCase("C0001")) {
					bean.setInvoiceDt(checkData(String.valueOf(row.get("sailingdt"))));

				}

				List jv = getJVQuotation(bean);
				if (jv.size() > 0) {
					bean.setJv(true);
				} else {
					bean.setJv(false);
				}

				lQuotationBean.add(bean);
			}
//			   now = LocalDateTime.now();  
//			   System.out.println(dtf.format(now));  

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
	
	public String generateMRGNo() {

		String quotationNoValue = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.MRGNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}
			
			int id = checkMRGExists(quotationNoValue) ;
			
			if(id>0){
				generateMRGNo();
			}
			

		} catch (Exception e) {
		 e.printStackTrace();
		}
		return quotationNoValue;
	}
	
	public int checkMRGExists(String quotationNoValue) {
		int id = 0;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		    id = jdbcTemplate.queryForObject(TariffQueryUtil.CHECK_MRG_EXISTS,new Object[]{quotationNoValue}, Integer.class);
		   
	}  catch (Exception e) {
		 e.printStackTrace();
		}
		return id;
	}

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.quotationNoQuery);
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		    id = jdbcTemplate.queryForObject(TariffQueryUtil.CHECK_QUOTATION_EXISTS,new Object[]{quotationNoValue}, Integer.class);
		   
	}  catch (Exception e) {
		 e.printStackTrace();
		}
		return id;
	}
	@Override
	public String saveQuotationHeader(TariffResultBean lQuotationBean) {
		String alertmsg = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (TariffBean bean : lQuotationBean.getlQuotationBean()) {
				String quotationNo = generateQuotationNo();
				oldquotation = bean.getQuotationNo();
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				String remarks = "<>C.D:" + strDate + "C.B:" + userId;
				jdbcTemplate.update(TariffQueryUtil.BULK_NEW_CREAT_QUOT, new Object[] { quotationNo,remarks, userId, bean.getQuotationNo() });
				jdbcTemplate.update(TariffQueryUtil.BULK_NEW_CREAT_QUOT_PORT_PAIR,
						new Object[] { quotationNo, bean.getStartDate(), bean.getEndDate(), bean.getQuotationNo(), bean.getQpp_id() });
				jdbcTemplate.update(TariffQueryUtil.BULK_NEW_CREAT_QUOT_CHARGE,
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
	public String updateExtendQuot(TariffResultBean lQuotationBean) {
		String alertmsg = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 
			for (TariffBean bean : lQuotationBean.getlQuotationBean()) {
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
						.update(TariffQueryUtil.BULK_MODIFICATION, new Object[] { bean.getEndDate(),remarks , bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});
		 			
						System.out.println(remarks +"  " +lQuotationBean.getComments());
						/*jdbcTemplate
						.update(QuotationQueryUtil.Update_BULK_Comment, new Object[] {  lQuotationBean.getComments(), bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});
					*/	
				    jdbcTemplate.update(TariffQueryUtil.UPDATE_REMARKS_BULK, new Object[] { remarks,userId , bean.getQuotationNo() });
			     
					}else{
						remarks=checkData(bean.getRemarks())+" ";
					jdbcTemplate
					.update(TariffQueryUtil.BULK_MODIFICATION_SIN, new Object[] { bean.getEndDate(),remarks, bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});
	 			
			    jdbcTemplate.update(TariffQueryUtil.UPDATE_REMARKS_BULK_SIN, new Object[] { remarks,userId , bean.getQuotationNo() });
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 

	String query ="select tariff_port_pair.terms_of_shipment,tariff_port_pair.sector,pol,pod,tariff_port_pair.shipper_id,mlo_id,"
			+ " quotation_type,voyage,vessel,"+
	" to_char(valid_from,'dd-mm-yyyy') valid_from,to_char(valid_till,'dd-mm-yyyy') valid_till,is_trans from quotation,tariff_port_pair"+ 
	" where quotation.quotation_no=tariff_port_pair.quotation_no and tariff_port_pair.quotation_no=?";
	if(qppid>0){
		query=query+" and tariff_port_pair.qpp_id="+qppid;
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
			wherecondition=" AND tariff_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validtill).isEmpty()){
			subValidTo=validtill;
		}
		
		wherecondition=wherecondition+" and quotation.quotation_no<>'"+quotation+"'";
		
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.QUOTATION_VALIDITY_SIN +wherecondition , new Object[] {  sector, pol,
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
	public synchronized List<TariffBean> saveMrgHeader(TariffBean lQuotationBean) throws Exception {

		String quotationNo = generateMRGNo();
		List<TariffBean> list = new ArrayList<>();
		try {
			String remarks = lQuotationBean.getRemarks();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			int id=checkQuoExists(quotationNo);
			if(id>0){
				saveMrgHeader(lQuotationBean);
			}
			lQuotationBean.setQuotationNo(quotationNo);
			
			jdbcTemplate.update(TariffQueryUtil.insertMRGHeaderQuery, new Object[] { quotationNo, userId});
			
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			remarks = " <> C.D:" + strDate + " C.B:" + userId;
			lQuotationBean.setQuotationNo(quotationNo);
			List<TariffPortPairBean> listport = saveMRGPortPair(lQuotationBean, quotationNo, remarks);
		 
			UserLog userLog = userlogDao.userLogForInsert(lQuotationBean, quotationNo, userId);
			auditLogDao.auditLogForInsert(lQuotationBean, userLog, null);

			String checkrateCom="";
			lQuotationBean.setCompareRQ(checkrateCom);
			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
			 
				throw e;
			 
		
		}
		list.add(lQuotationBean);
		return list;
	}

	
//	@Override
//	public TariffBean CheckMrg(TariffBean lQuotationBean) throws Exception {
//
//	    TariffBean response = new TariffBean();
//	    List<Integer> duplicateIndexes = new ArrayList<>();
//
//	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//
//	    try {
//	        ArrayList tableData = lQuotationBean.getCharges();
//
//	        for (int i = 0; i < tableData.size(); i++) {
//
//	            HashMap map = (HashMap) tableData.get(i);
//	            ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
//
//	            for (int j = 0; j < chargesDetails.size(); j++) {
//
//	                HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
//
//	                String subValidFrom = checkData((String) objchargesDetails.get("subValidfrom"));
//	                String subValidTo   = checkData((String) objchargesDetails.get("subValidTo"));
//
//	                int count = jdbcTemplate.queryForObject(TariffQueryUtil.checkMRGDuplicate,new Object[] {objchargesDetails.get("pol"), 
//							objchargesDetails.get("pod"),subValidTo, subValidFrom}, Integer.class);
//
//	                if (count > 0) {
//	                  
//	                    duplicateIndexes.add(j + 1);
//	                }
//	            }
//	        }
//
//	        if (!duplicateIndexes.isEmpty()) {
//	            response.setSuccess(false);
//	            response.setMessage("Your Entered charges in rows " + duplicateIndexes + " are already available. Please enter Unique values.");
//	            return response;
//	        } else {
//	            response.setSuccess(true);
//	        }
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        throw e;
//	    }
//
//	    return response;
//	}
	
//	@Override
//	public TariffBean CheckMrg(TariffBean lQuotationBean) throws Exception {
//
//	    TariffBean response = new TariffBean();
//	    List<String> duplicateDetails = new ArrayList<>();
//
//	    try {
//
//	        ArrayList tableData = lQuotationBean.getCharges();
//
//	        for (int i = 0; i < tableData.size(); i++) {
//
//	            HashMap map = (HashMap) tableData.get(i);
//	            ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
//
//	            for (int j = 0; j < chargesDetails.size(); j++) {
//
//	                HashMap obj = (HashMap) chargesDetails.get(j);
//
//	                String pol = (String) obj.get("pol");
//	                String pod = (String) obj.get("pod");
//	                String subValidFrom = checkData((String) obj.get("subValidfrom"));
//	                String subValidTo   = checkData((String) obj.get("subValidTo"));
//
//	                int count = jdbcTemplate.queryForObject(
//	                        TariffQueryUtil.checkMRGDuplicate,
//	                        new Object[]{pol, pod, subValidFrom, subValidTo},
//	                        Integer.class
//	                );
//
//	                if (count > 0) {
//
//	                    // Build a meaningful detail string:
//	                    String detail =
//	                            "POL: " + pol +
//	                            ", POD: " + pod +
//	                            ", Valid From: " + subValidFrom +
//	                            ", Valid Till: " + subValidTo;
//
//	                    duplicateDetails.add(detail);
//	                }
//	            }
//	        }
//
//	        if (!duplicateDetails.isEmpty()) {
//	            response.setSuccess(false);
//
//	            // Build final readable message
//	            StringBuilder msg = new StringBuilder();
//	            msg.append("Some charges you entered already exist:\n\n");
//
//	            for (String d : duplicateDetails) {
//	                msg.append("- ").append(d).append("\n");
//	            }
//
//	            msg.append("\nPlease enter unique charge values.");
//
//	            response.setMessage(msg.toString());
//	            return response;
//	        }
//
//	        response.setSuccess(true);
//	        return response;
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        throw e;
//	    }
//	}

	
	@Override
	 public TariffBean CheckMrg(TariffBean lQuotationBean) throws Exception {

	     TariffBean response = new TariffBean();
	     List<String> duplicateDetails = new ArrayList<>();

	     try {

	         ArrayList tableData = lQuotationBean.getCharges();

	         for (int i = 0; i < tableData.size(); i++) {

	             HashMap map = (HashMap) tableData.get(i);
	             ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");

	             for (int j = 0; j < chargesDetails.size(); j++) {

	                 HashMap obj = (HashMap) chargesDetails.get(j);

	                 String pol = (String) obj.get("pol");
	                 String pod = (String) obj.get("pod");
	                 String subValidFrom = checkData((String) obj.get("subValidfrom"));
	                 String subValidTo   = checkData((String) obj.get("subValidTo"));

	                 SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
	              Date validFromDate = dateFormat.parse(subValidFrom);
	              Date validTillDate = dateFormat.parse(subValidTo);
	  
	              java.sql.Timestamp validFromTimestamp = new java.sql.Timestamp(validFromDate.getTime());
	              java.sql.Timestamp validTillTimestamp = new java.sql.Timestamp(validTillDate.getTime());
	              
	                 int count = jdbcTemplate.queryForObject(
	                         TariffQueryUtil.checkMRGDuplicate,
	                         new Object[]{pol, pod, validTillTimestamp, validFromTimestamp, validFromTimestamp, validTillTimestamp},
	                         Integer.class
	                 );

	                 if (count > 0) {

	                     // Build a meaningful detail string:
	                     String detail =
	                             "POL: " + pol +
	                             ", POD: " + pod +
	                             ", Valid From: " + validFromDate +
	                             ", Valid Till: " + validTillDate;

	                     duplicateDetails.add(detail);
	                 }
	             }
	         }

	         if (!duplicateDetails.isEmpty()) {
	             response.setSuccess(false);

	             // Build final readable message
	             StringBuilder msg = new StringBuilder();
	             msg.append("Some charges you entered already exist:\n\n");

	             for (String d : duplicateDetails) {
	                 msg.append("- ").append(d).append("\n");
	             }

	             msg.append("\nPlease enter unique charge values.");

	             response.setMessage(msg.toString());
	             return response;
	         }

	         response.setSuccess(true);
	         return response;

	     } catch (Exception e) {
	         e.printStackTrace();
	         throw e;
	     }
	 }

	

	@Override
	public synchronized List<TariffBean> saveQuotationHeader(TariffBean lQuotationBean) throws Exception {

		String quotationNo = generateQuotationNo();
		List<TariffBean> list = new ArrayList<>();
		try {
			String remarks = lQuotationBean.getRemarks();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			int id=checkQuoExists(quotationNo);
			if(id>0){
				  saveQuotationHeader(lQuotationBean);
			}
			lQuotationBean.setQuotationNo(quotationNo);
			
			jdbcTemplate.update(TariffQueryUtil.insertQuotationQuery, new Object[] { quotationNo, userId});
			
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			remarks = " <> C.D:" + strDate + " C.B:" + userId;
			lQuotationBean.setQuotationNo(quotationNo);
			List<TariffPortPairBean> listport = saveQuotationPortPair(lQuotationBean, quotationNo, remarks);
		 
			UserLog userLog = userlogDao.userLogForInsert(lQuotationBean, quotationNo, userId);
			auditLogDao.auditLogForInsert(lQuotationBean, userLog, null);

			String checkrateCom="";
			lQuotationBean.setCompareRQ(checkrateCom);
			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
			 
				throw e;
			 
		
		}
		list.add(lQuotationBean);
		return list;
	}

	@Override
	public List<TariffBean> updateQuotationHeader(TariffBean lQuotationBean) throws Exception {

		String quotationNo = lQuotationBean.getQuotationNo();
		List<TariffBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String remarks = lQuotationBean.getRemarks();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId;
			remarks = " <> M.D:" + strDate + " M.B:" + userId;
			TariffBean oldobject = editAditLog(quotationNo);
			jdbcTemplate.update(TariffQueryUtil.updateQuotationQuery, new Object[] { issueDate,  userId,"Y", quotationNo });
	
			jdbcTemplate.update(TariffQueryUtil.deleteCharges, new Object[] { quotationNo });

			jdbcTemplate.update(TariffQueryUtil.deletePortPair, new Object[] { quotationNo });
			
			 
			 
			lQuotationBean.setQuotationNo(quotationNo);
			List<TariffPortPairBean> listport = saveQuotationPortPair(lQuotationBean, quotationNo, remarks);
		 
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
	
	
	@Override
	public List<TariffBean> updateMRGHeader(TariffBean lQuotationBean) throws Exception {

		String quotationNo = lQuotationBean.getQuotationNo();
		List<TariffBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String remarks = lQuotationBean.getRemarks();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId;
			remarks = " <> M.D:" + strDate + " M.B:" + userId;
			TariffBean oldobject = editAditLog(quotationNo);
			jdbcTemplate.update(TariffQueryUtil.updateMRGQuery, new Object[] { issueDate,  userId,"Y", quotationNo });
	
			jdbcTemplate.update(TariffQueryUtil.deleteMRGCharges, new Object[] { quotationNo });

			jdbcTemplate.update(TariffQueryUtil.deleteMRGPortPair, new Object[] { quotationNo });
			
			 
			 
			lQuotationBean.setQuotationNo(quotationNo);
			List<TariffPortPairBean> listport = saveMRGPortPair(lQuotationBean, quotationNo, remarks);
		 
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

	public List<TariffPortPairBean> saveQuotationPortPair(TariffBean lQuotationBean, String quotationNo, String remarks) throws Exception  {
		List<TariffPortPairBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			ArrayList tableData = lQuotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				TariffPortPairBean portpair = new TariffPortPairBean();
				
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					
				    k = jdbcTemplate.queryForObject(TariffQueryUtil.GET_PORT_PAIR_EXIST,new Object[]{lQuotationBean.getQuotationNo()}, Integer.class);
					
					List<tariffChargesBean> chargelist = new ArrayList<>();
					insertQuotationCharges(quotationNo, k + 1, handsonData, 1, chargelist,objchargesDetails);		
					
					String location = userDetails.getCompanyCode();
					System.out.println(location);
					insertQuotationPortPair(objchargesDetails, quotationNo, k + 1, remarks, portpair);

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
	
	public List<TariffPortPairBean> saveMRGPortPair(TariffBean lQuotationBean, String quotationNo, String remarks) throws Exception  {
		List<TariffPortPairBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			ArrayList tableData = lQuotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				TariffPortPairBean portpair = new TariffPortPairBean();
				
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					
				    k = jdbcTemplate.queryForObject(TariffQueryUtil.GET_MRG_PORT_PAIR_EXIST,new Object[]{lQuotationBean.getQuotationNo()}, Integer.class);
					
					List<tariffChargesBean> chargelist = new ArrayList<>();
					insertMRGCharges(quotationNo, k + 1, handsonData, 1, chargelist,objchargesDetails);		
					
					String location = userDetails.getCompanyCode();
					System.out.println(location);
					insertMRGPortPair(objchargesDetails, quotationNo, k + 1, remarks, portpair);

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
	
	private void insertMRGPortPair(HashMap quotationDetail, String quotationNo, int qppId, String remarks, TariffPortPairBean portpair) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			portpair = new TariffPortPairBean();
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
			
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(TariffQueryUtil.insertMRGPortPair, new Object[] { qppId, quotationNo, 
					(String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"), 
					subValidFrom,subValidTo});

			 
			portpair.setQppId(qppId);
			portpair.setSubValidfrom((String) quotationDetail.get("subValidfrom"));
			portpair.setSubValidTo((String) quotationDetail.get("subValidTo"));

			UserLog userLog = userlogDao.userLogForInsert(portpair, quotationNo, userId);
			auditLogDao.auditLogForInsert(portpair, userLog, null);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw e ;
		}
	}

	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId, String remarks, TariffPortPairBean portpair) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			portpair = new TariffPortPairBean();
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
			
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(TariffQueryUtil.insertQuotationPortPair, new Object[] { qppId, quotationNo, 
					(String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"), 
					subValidFrom,subValidTo});

			 
			portpair.setQppId(qppId);
			portpair.setSubValidfrom((String) quotationDetail.get("subValidfrom"));
			portpair.setSubValidTo((String) quotationDetail.get("subValidTo"));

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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			wherecondition=" AND tariff_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		
		wherecondition =wherecondition + ") ";
		
		
		jdbcTemplate.update(TariffQueryUtil.UPDATE_PREVIOUS_QUOTATION +wherecondition, new Object[] {quotationno,remarks, sector, pol,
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			wherecondition=" AND tariff_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		if(!checkData(quotationno).isEmpty()){
			wherecondition=wherecondition+" AND tariff_port_pair.quotation_no <>'"+quotationno+"'"   ;
		}
		wherecondition =wherecondition + " ";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.QUOTATION_VALIDITY_SIN +wherecondition, new Object[] {  sector, pol,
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
public String SINOldMRG(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
		String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String trans,boolean allinrate)
{
	String result="";
	try{
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			wherecondition=" AND mrg_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		if(!checkData(quotationno).isEmpty()){
			wherecondition=wherecondition+" AND mrg_port_pair.quotation_no <>'"+quotationno+"'"   ;
		}
		wherecondition =wherecondition + " ";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.MRG_VALIDITY_SIN +wherecondition, new Object[] {  sector, pol,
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			wherecondition=" AND tariff_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		if(!checkData(quotationno).isEmpty()){
			wherecondition=wherecondition+" AND tariff_port_pair.quotation_no <>'"+quotationno+"'"   ;
		}
		wherecondition =wherecondition + " ";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.QUOTATION_PAYER_SIN +wherecondition, new Object[] {  sector, pol,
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			wherecondition=" AND tariff_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		if(!checkData(quotationno).isEmpty()){
			wherecondition=wherecondition+" AND tariff_port_pair.quotation_no <>'"+quotationno+"'"   ;
		}
		String quot="";
		int qpp=0;
		wherecondition =wherecondition + " ";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.QUOTATION_PAYER_SIN +wherecondition, new Object[] {  sector, pol,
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
		 
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy"); 
		String wherecondition="";
		String sallinrate=allinrate ? "Y" : "N";
		if(checkData(quotationType).equals("ONEOFF")){
			wherecondition=wherecondition+" and vessel= '"+vessel+"'";
		}
		if(checkData(quotationType).equals("ONEOFF")){
			wherecondition=wherecondition+" and voyage= '"+voyage+"'";
		}
		 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.QUOTATION_VALIDITY +"'"+checkData(remarks).replace("'", "''")+"%'" +wherecondition,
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

private boolean insertMRGCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId,
		List<tariffChargesBean> chargelist,HashMap quotationDetail) throws Exception  {
	String surchargeCode = "";
	String surName = "";
	boolean flag = false;
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	try {

		for (int i = 0; i < handsonData.size(); i++) {
			tariffChargesBean bean = new tariffChargesBean();
			HashMap handMap = (HashMap) handsonData.get(i);

			surName = (String) handMap.get("Type");
			surchargeCode = findSurchargeCode(checkData(surName));

			if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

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
						
//						String bafPolCHK=(STRING) QUOTATIONDETAIL.GET("POL");
//						STRING BAFPodChk=(String) quotationDetail.get("pod");
						
						if( surchargeCode.equalsIgnoreCase("SC0011")   ){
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

					jdbcTemplate.update(TariffQueryUtil.insertMRGChargesQuery_New, new Object[] { quotationNumber, qppId, surchargeCode,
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
	
	
	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId,
			List<tariffChargesBean> chargelist,HashMap quotationDetail) throws Exception  {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			for (int i = 0; i < handsonData.size(); i++) {
				tariffChargesBean bean = new tariffChargesBean();
				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(checkData(surName));

				if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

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
							
//							String bafPolCHK=(STRING) QUOTATIONDETAIL.GET("POL");
//							STRING BAFPodChk=(String) quotationDetail.get("pod");
							
							if( surchargeCode.equalsIgnoreCase("SC0011")   ){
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

						jdbcTemplate.update(TariffQueryUtil.insertQuotationChargesQuery_New, new Object[] { quotationNumber, qppId, surchargeCode,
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
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.containerQuery);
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

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(TariffQueryUtil.insertQuotationChargesQueryTrans, new Object[] { quotationNumber, qppId, containerId,
					surchargeCode, quantityValue, transId });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void chargesInsert(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(TariffQueryUtil.insertQuotationChargesQuery, new Object[] { quotationNumber, qppId, containerId, surchargeCode,
					quantityValue });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	public TariffBean editAditLog(String quotation) {

		TariffBean lQuotationBean = new TariffBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {

				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
//				lQuotationBean.setMloCode(checkData((String) row.get("mlo_code")));
//				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
//				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
//				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
//				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
//				lQuotationBean.setTendershare(checkData(String.valueOf(row.get("tendor_share"))));
//				lQuotationBean.setTeus(checkData((String) row.get("teus")));
				List<TariffPortPairBean> list = new ArrayList<>();
				List<Map<String, Object>> rowports = jdbcTemplate.queryForList(TariffQueryUtil.fetchPortPairView, new Object[] { quotation });

				for (Map portrow : rowports) {
					List<tariffChargesBean> charges = new ArrayList<>();
					TariffPortPairBean lQuotationPortPairBean = new TariffPortPairBean();

					lQuotationPortPairBean.setQppId(Integer.parseInt(String.valueOf(portrow.get("tpp_id"))));
					lQuotationPortPairBean.setPod(checkData((String) portrow.get("pod")));
					lQuotationPortPairBean.setPol(checkData((String) portrow.get("pol")));
					lQuotationPortPairBean.setSubValidfrom(checkData((String) portrow.get("validfrom")));
					lQuotationPortPairBean.setSubValidTo(checkData((String) portrow.get("validtill")));
//					lQuotationPortPairBean.setService(checkData((String) portrow.get("sector")));
					// lQuotationPortPairBean.setRemarks(checkData((String)
					// portrow.get("remarks")));
//					lQuotationPortPairBean.setShipment(checkData((String) portrow.get("TERMS_OF_SHIPMENT")));
//					lQuotationPortPairBean.setPricingremarks(checkData(String.valueOf(row.get("pricing_remarks"))));
					List<Map<String, Object>> rowschar = jdbcTemplate.queryForList(TariffQueryUtil.GET_CHARGES_SUR, new Object[] { quotation,
							lQuotationPortPairBean.getQppId() });
					for (Map rowchar : rowschar) {
						tariffChargesBean lQuotationChargesBean = new tariffChargesBean();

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
	public List<TariffBean> editQuotationSummary(String quotation) {
		List<TariffBean> list = new ArrayList<>();
		TariffBean lQuotationBean = new TariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
			}
			editQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<TariffBean> editMRGSummary(String quotation) {
		List<TariffBean> list = new ArrayList<>();
		TariffBean lQuotationBean = new TariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchMRGHeader, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("mrg_dt")));
			}
			editMRGDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<TariffBean> editCRRMRGSummary(String newPol,String newPod,String newValidFrom,String newValidTo) {
		List<TariffBean> list = new ArrayList<>();
		TariffBean lQuotationBean = new TariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			String Mrg_number = jdbcTemplate.queryForObject(TariffQueryUtil.getMRGnumber,
				    new Object[] { newPol, newPod, newValidFrom, newValidTo }, String.class);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchCRRMRGHeader, new Object[] { Mrg_number });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(checkData(Mrg_number));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("mrg_dt")));
			}
			editCRRMRGDetails(Mrg_number, lQuotationBean,newPol, newPod, newValidFrom, newValidTo);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public List<TariffBean> saveAsQuotationSummary(String quotation) {
		List<TariffBean> list = new ArrayList<>();
		TariffBean lQuotationBean = new TariffBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchQuotHeader, new Object[] { quotation });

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
				lQuotationBean.setContainerTypeBilling(checkData(String.valueOf(row.get("container_type_billing"))));
				lQuotationBean.setTeus(checkData((String) row.get("teus")));
				lQuotationBean.setSubslot(checkData((String) row.get("sub_slot")));
				lQuotationBean.setPcsInvoice((Boolean)(row.get("pcsInvoice")));
			}
			saveAsQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	public void saveAsQuotationDetails(String quotation, TariffBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TariffBean> list = new ArrayList<>();
		try {
		 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchPortPairView + "  order by a.qpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TariffBean lQuotationBean = new TariffBean();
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
				lQuotationBean.setIpapayer(checkData(String.valueOf(row.get("ipa_payer"))));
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
				TariffBean be = new TariffBean();
				be.setChargesDetails(list);
				ArrayList<TariffBean> rowd = new ArrayList<>();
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

	public void editQuotationDetails(String quotation, TariffBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TariffBean> list = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchPortPairView + " and a.active='Y' order by a.tpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TariffBean lQuotationBean = new TariffBean();
				lQuotationBean.setMloCode(bean.getMloCode());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("tpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
//				lQuotationBean.setApproveby(checkInvoiceGenerated(quotation,lQuotationBean));
				
//				if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N"))  && !bean.getQuotationType().equals("TENDER") && bean.isVerify() && !userId.equals("E276") && !userId.equals("E046")){
//					lQuotationBean.setApproveby("Y");
//				}else if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N")) && bean.isVerify() && bean.getQuotationType().equals("TENDER")){
//					lQuotationBean.setApproveby("Y");
//				}
					

//				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));

				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(quotation, lQuotationBean, i);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				TariffBean be = new TariffBean();
				be.setChargesDetails(list);
				ArrayList<TariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	public void editCRRMRGDetails(String quotation, TariffBean bean,String newPol, String newPod,String  newValidFrom,String newValidTo) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TariffBean> list = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchCRRMRGPortPairView + " and a.active='Y' order by a.mpp_id", new Object[] { quotation,newPol, newPod, newValidFrom, newValidTo });
			int i = 0;
			for (Map row : rows) {

				TariffBean lQuotationBean = new TariffBean();
				lQuotationBean.setMloCode(bean.getMloCode());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("tpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
//				lQuotationBean.setApproveby(checkInvoiceGenerated(quotation,lQuotationBean));
				
//				if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N"))  && !bean.getQuotationType().equals("TENDER") && bean.isVerify() && !userId.equals("E276") && !userId.equals("E046")){
//					lQuotationBean.setApproveby("Y");
//				}else if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N")) && bean.isVerify() && bean.getQuotationType().equals("TENDER")){
//					lQuotationBean.setApproveby("Y");
//				}
					

//				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));

				//ArrayList hansonCRRMRG = new ArrayList();

				ArrayList hansonCRRMRG = editCRRMRGCharges(quotation, lQuotationBean, i);

				lQuotationBean.setHandson(hansonCRRMRG);

				list.add(lQuotationBean);
				TariffBean be = new TariffBean();
				be.setChargesDetails(list);
				ArrayList<TariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	public void editMRGDetails(String Mrg_number, TariffBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TariffBean> list = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchMRGPortPairView + " and a.active='Y' order by a.mpp_id", new Object[] { Mrg_number });
			int i = 0;
			for (Map row : rows) {

				TariffBean lQuotationBean = new TariffBean();
				lQuotationBean.setMloCode(bean.getMloCode());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("tpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
//				lQuotationBean.setApproveby(checkInvoiceGenerated(quotation,lQuotationBean));
				
//				if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N"))  && !bean.getQuotationType().equals("TENDER") && bean.isVerify() && !userId.equals("E276") && !userId.equals("E046")){
//					lQuotationBean.setApproveby("Y");
//				}else if((checkData(lQuotationBean.getApproveby()).isEmpty() || checkData(lQuotationBean.getApproveby()).equals("N")) && bean.isVerify() && bean.getQuotationType().equals("TENDER")){
//					lQuotationBean.setApproveby("Y");
//				}
					

//				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));

				ArrayList hadson = new ArrayList();

				ArrayList hanson = editMRGCharges(Mrg_number, lQuotationBean, i);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				TariffBean be = new TariffBean();
				be.setChargesDetails(list);
				ArrayList<TariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String quotation, TariffBean lQuotationBean, int chargedet) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSon(quotation, lQuotationBean, 1);

		return result;

	}
	
	private ArrayList editMRGCharges(String quotation, TariffBean lQuotationBean, int chargedet) {
		ArrayList result = new ArrayList();
		result = editMRGHandSon(quotation, lQuotationBean, 1);

		return result;

	}
	
	private ArrayList editCRRMRGCharges(String quotation, TariffBean lQuotationBean, int chargedet) {
		ArrayList result = new ArrayList();
		result = editCRRMRGHandSon(quotation, lQuotationBean, 1);

		return result;

	}

	@Override
	public List<TariffBean> getQuotationSummary(String quotation) {
		List<TariffBean> list = new ArrayList<>();
		TariffBean lQuotationBean = new TariffBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(quotation);
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lQuotationBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
//				if(!lQuotationBean.getOldQuotationNo().isEmpty()){
//					lQuotationBean.setCreatedby(checkData((String) row.get("ratereq_create_by")).isEmpty()?
//							checkData((String) row.get("CREATED_BY")):checkData((String) row.get("ratereq_create_by")));
//					lQuotationBean.setCreateddt(checkData((String) row.get("ratereq_create_dt")).isEmpty()?
//							checkData((String) row.get("CREATED_DT")):checkData((String) row.get("ratereq_create_dt")) );
//					lQuotationBean.setApprovedby(checkData((String) row.get("CREATED_BY")));
//					lQuotationBean.setApproveDate(checkData((String) row.get("CREATED_DT")));
//				}				
				lQuotationBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lQuotationBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));
			}
			getQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void getQuotationDetails(String quotation, TariffBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TariffBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.fetchPortPairView + "   order by a.tpp_id", new Object[] { quotation });

			for (Map row : rows) {

				TariffBean lQuotationBean = new TariffBean();
				lQuotationBean.setVessel(bean.getVessel());
				lQuotationBean.setVoyage(bean.getVoyage());
				lQuotationBean.setQuotationType(bean.getQuotationType());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("tpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
//				lQuotationBean.setRemarks(checkData((String) row.get("remarks")) + " " + checkData(String.valueOf(row.get("updation_history"))));
				ArrayList hanson = getQuotationHandSon(quotation, lQuotationBean);

//				List jvhanson = getJVQuotation(lQuotationBean);

				lQuotationBean.setHandson(hanson);

//				lQuotationBean.setJvQuot(jvhanson);

				list.add(lQuotationBean);
				TariffBean be = new TariffBean();
				be.setChargesDetails(list);
				ArrayList<TariffBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public ArrayList editQuotationHandSon(String quotation, TariffBean lQuotationBean, int transId) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TariffQueryUtil.GET_CHARGES_SUR,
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
	
	
	public ArrayList editMRGHandSon(String quotation, TariffBean lQuotationBean, int transId) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TariffQueryUtil.MRG_GET_CHARGES_SUR,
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
	
	public ArrayList editCRRMRGHandSon(String quotation, TariffBean lQuotationBean, int transId) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hansonCRRMRG = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TariffQueryUtil.MRG_GET_CHARGES_SUR,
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

				hansonCRRMRG.add(map);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hansonCRRMRG;
	}

	public ArrayList getQuotationHandSon(String quotation, TariffBean lQuotationBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TariffQueryUtil.GET_CHARGES_SUR,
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.quotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	
	private List<TariffFileBean> fetchFileName(String quotationNo) {

		List<TariffFileBean> quotCharges = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotationNo;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	TariffFileBean bean=new TariffFileBean();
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.editquotationChargesQuery, new Object[] { quotationNo });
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
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			TariffBean bean = editAditLog(quotation);
			jdbcTemplate.update(TariffQueryUtil.invalidportpair, new Object[] {  userId,quotation,Integer.parseInt(qppid) });
			
			UserLog userLog = userlogDao.userLogForDelete(bean, quotation, userId);
			auditLogDao.auditLogForDelete(bean, userLog, quotation);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	
	@Override
	public void deleteMRG(String quotation,String qppid) {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			TariffBean bean = editAditLog(quotation);
			jdbcTemplate.update(TariffQueryUtil.invalidportpairMRG, new Object[] {  userId,quotation,Integer.parseInt(qppid) });
			
			UserLog userLog = userlogDao.userLogForDelete(bean, quotation, userId);
			auditLogDao.auditLogForDelete(bean, userLog, quotation);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public String getcheckmloisexists(String mlo) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlocode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.Check_mlo_code, new Object[] { mlo });
		for (Map row : rows) {
			mlocode = String.valueOf(row.get("mlo_code"));
		}
		return mlocode;
	}

	@Override
	public String getcheckmlopayerexists(String mlo, String payer, String pol, String pod) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String payercode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.Check_mlo_Payer_code, new Object[] { checkData(mlo).trim(),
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.checkcurrency, new Object[] { currency });
		for (Map row : rows) {
			exrate = String.valueOf(row.get("CURRENCY_DEFAULT"));
		}

		return exrate;
	}

	public String getcheckServiceiscodeexists(String servicename) {
		String servicecode = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.checksectorcode, new Object[] { servicename });
		for (Map row : rows) {
			servicecode = String.valueOf(row.get("sector_code"));
		}

		return servicecode;
	}

	@Override
	public String getcheckServiceisexists(String servicename) {
		String servicecode = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.checksector, new Object[] { servicename,servicename });
		for (Map row : rows) {
			servicecode = String.valueOf(row.get("sector_code"));
		}

		return servicecode;
	}

	@Override
	public String getcheckportisexists(String sector, String portname) {
		String portcode = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if (sector.equals("ALL")  || sector.contains("ADHOC")) {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.checkport, new Object[] { portname });
			for (Map row : rows) {
				portcode = String.valueOf(row.get("port_code"));
			} 
		} else {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.CHECK_SECTOR_PORT_EXISTS, new Object[] {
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.checkport, new Object[] { portname });
		for (Map row : rows) {
			portcode = String.valueOf(row.get("port_code"));
		}

		return portcode;
	}

	@Override
	public String getchecksurchargeisexists(String surname) {
		String surcode = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.checksurcharge, new Object[] { surname });
		for (Map row : rows) {
			surcode = String.valueOf(row.get("sur_code"));
		}

		return surcode;
	}

	public String checkInvoiceGenerated(String quotation,TariffBean  lQuotationBean) {
		String approvedby = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.checkingquots, new Object[] { quotation, lQuotationBean.getPol(), lQuotationBean.getPod() });
		for (Map row : rows) {
			approvedby = checkData(String.valueOf(row.get("quotation_no")));
			lQuotationBean.setInvoiceDt(String.valueOf(row.get("invoicedt")));
			
		}

		return approvedby;
	}

	@Override
	public String getCustomerEmail(String mlocode) {
		String approvedby = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.CUSTOMER_EMAIL, new Object[] { mlocode });
		for (Map row : rows) {
			approvedby = checkData(String.valueOf(row.get("MLO_FINANCE_EMAIL")));
		}

		return approvedby;
	}

	@Override
	public List getPerviousQuotation(TariffBean bean) {
		List list = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = new ArrayList<>();
			if(!checkData(bean.getQuotationNo()).isEmpty()){
				  rows = jdbcTemplate.queryForList(TariffQueryUtil.GET_LAST_QUOTATION_EDIT ,
						new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(),bean.getQuotationNo(), bean.getPol(),
						  bean.getPod(), bean.getMloCode(),bean.getQuotationNo() });
			}else{
				 rows = jdbcTemplate.queryForList(TariffQueryUtil.GET_LAST_QUOTATION ,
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

	public List getJVQuotation(TariffBean bean) {
		List list = new ArrayList();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.GET_JV,
					new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(),bean.getValidFrom(),bean.getValidTill(),bean.getSectorCode()  });
			if(bean.getQuotationType()!=null) {
				if(bean.getQuotationType().equals("ONEOFF")){
					  rows = jdbcTemplate.queryForList(TariffQueryUtil.GET_JV_VOYAGE,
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.CHECK_PAYER, new Object[] { payername,payername});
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
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.CHECK_PAYER, new Object[] { payername,payername});
		for (Map row : rows) {
			payercode = checkData(String.valueOf(row.get("payer_code")));
		}
		 
		return payercode;
	}
	
	

	@Override
	public String getSubslotcode(String subslotCode) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String slotCode ="";
		try{
			int count = jdbcTemplate.queryForObject(TariffQueryUtil.subslotcount, new Object[] { subslotCode},Integer.class);
			if(count > 0){
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.subslotCode, new Object[] { subslotCode});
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
			 	jdbcTemplate.update(TariffQueryUtil.INSERT_FILES, new Object[] { quotationNumber, filename,path });
			 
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
			 	jdbcTemplate.update(TariffQueryUtil.UPDATE_VERIFY_QUOT, new Object[] { flag,userId,quotationNumber});
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
	public String rateQuotCom(String quotation) {
		String html="";
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(TariffQueryUtil.RATE_QUOT_COMP, new Object[] {quotation});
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(TariffQueryUtil.RATE_QUOT_COMP_SIN, new Object[] {quotation});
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
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(TariffQueryUtil.OF_RATE_QUOT_COMP_SIN, new Object[] {oldQuotationNo,oldqppid,newQuotationNo,newqppid});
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
	public List<TariffBean> getSlot() {
		List<TariffBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TariffQueryUtil.getSubSlot);

			for (Map row : rows) {
				TariffBean sbean = new TariffBean();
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
	public void insertTradeNotice(TradeNotice tradeNotes) {
 
		try {
	 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(
					TariffQueryUtil.INSERT_TRADE_LOG,
					new Object[] {tradeNotes.getSubject(),tradeNotes.getEmailId(),userId,tradeNotes.getMailcontent(),tradeNotes.getCustomer(),tradeNotes.getCustcategory()});

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	@Override
	public void insertTradeNotice1(TradeNotice tradeNotes) {
 
		try {
	 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(
					TariffQueryUtil.UPDATE_TRADE_LOG,
					new Object[] {Integer.parseInt(tradeNotes.getId())});

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	@Override
	public TradeNotice getMailContent(TradeNotice tradeNotes) {
// 		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);	
		TradeNotice bean =new TradeNotice();
		try{
		
		  bean = jdbcTemplate.queryForObject(TariffQueryUtil.GET_MAIL_CONTENT,new Object[]{Integer.parseInt(tradeNotes.getId())}, new BeanPropertyRowMapper<>(TradeNotice.class));
		
		}catch (Exception e) {
			e.printStackTrace();
		}
     	return bean;
	
	}
	
	@Override
	public List<TradeNotice> getTradeNotice() {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<TradeNotice>	list = jdbcTemplate.query(TariffQueryUtil.GET_TRADE_LOG,
				new BeanPropertyRowMapper<>(TradeNotice.class));
	return list;
	}
	
	@Override
	public TradeNotice getEmailList(String customer){
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);	
		TradeNotice bean =new TradeNotice();
		try{
		
		  bean = jdbcTemplate.queryForObject(TariffQueryUtil.GET_EMAIL_ID,new Object[]{customer}, new BeanPropertyRowMapper<>(TradeNotice.class));
		
		}catch (Exception e) {
			e.printStackTrace();
		}
     	return bean;
	}
	
	@Override
	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean flag = false;
		int id = 0;
		try {
			id = jdbcTemplate.queryForObject(TariffQueryUtil.CHECK_PAYER_LINK_EXISTS,new Object[]{ mloCode, payerCode, pol, fpod }, Integer.class);
			if (id > 0) {
				flag = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public void insertTradeNoticedraft(TradeNotice newtradeNotice) {
 
		try {
	 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(
					TariffQueryUtil.INSERT_TRADE_DRAFT_STATUS,
					new Object[] {newtradeNotice.getSubject(),newtradeNotice.getEmailId(),userId,newtradeNotice.getMailcontent(),newtradeNotice.getCustomer(),newtradeNotice.getCustcategory()});

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public List<String> generateExcelAllChargesZerovaluedCols(TariffBean quotationBean) {
		List<String > rows = new ArrayList<>();
		try {
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			String isactive = quotationBean.isIsactive()==true?"Y":"N";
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
			rows = jdbcTemplate.queryForList("SELECT fn_get_rpt_sum_zero_columns_prm(?, ?, ?, ?,	 ?,	 ?,	 ?,	?,	 ?,	 ?,	 ?,	 ?, ?, ?, ?, ?,	?,?)",
					new Object[] { quotationNo,isactive,location,servicecompany,custCategory,prmocst,sector,termsofshipment,pol,poliso,pod,podiso,mlo,validFrom,validTo,payer,validCreated,userId},(String.class));
			}
		catch(Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> generateExcelwoZerovaluedCols(TariffBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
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
			String query = "SELECT DISTINCT terms_of_shipment as termsofshipment,quotation_type,get_payer_shortname(qPP.shipper_id) payername,"
					+ " get_company_master_location(sec_company_code) sectorcompany,e.company_code loginuserlocation,"
					+ " case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end as approveby,BA.mlo_short_name mloName,QPP.pol,QPP.pod,QPP.SECTOR sector,  "
					+ " Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT,   "
					+ " coalesce(substr(coalesce(QPP.remarks,q.remarks),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(COALESCE(QPP.remarks,q.REMARKS)) "
					+ " ELSE strpos(substr(coalesce(QPP.remarks,Q.REMARKS), 1),'<>')-1 END)+1),'') remarks,TO_date(TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY'),'DD/MM/YYYY') validFrom,"
					+ " TO_date(TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY'),'DD/MM/YYYY') validTill ,  TO_CHAR(q.quotation_dt,'DD/MM/YYYY') quotation_dt, vessel,voyage,Q.sub_slot as subslot, "
					+ " qcc.m20,qcc.m40,qcc.m45,qcc.d20,qcc.d40,qcc.d45,qcc.r20,qcc.r40,qcc.imcom20,qcc.imcom40,qcc.imcom45,qcc.imcod20,qcc.imcod40,qcc.imcod45,qcc.imco51d20,qcc.imco51d40,qcc.imco51d45,"
					+ "qcc.cbrd20,qcc.cbrd40,qcc.cbrd45,qcc.ewrid20,qcc.ewrid40,qcc.ewrid45,qcc.phcm20,qcc.phcm40,qcc.phcm45,qcc.phcd20,qcc.phcd40,qcc.phcd45,qcc.thcm20,qcc.thcm40,qcc.thcm45,qcc.thcd20,"
					+ "qcc.thcd40,qcc.thcd45,qcc.flexid20,qcc.flexid40,qcc.flexid45,qcc.ri20,qcc.ri40,qcc.oog20,qcc.oog40,qcc.overweightd20,qcc.overweightd40,qcc.overweightd45,qcc.rated20,qcc.rated40,"
					+ "qcc.rated45,qcc.crsrd20,qcc.crsrd40,qcc.crsrd45,qcc.odod20,qcc.odod40,qcc.odod45,qcc.tsthcm20,qcc.tsthcm40,qcc.tsthcm45,qcc.tsthcd20,qcc.tsthcd40,qcc.tsthcd45,qcc.crsrm20,qcc.crsrm40,"
					+ "qcc.crsrm45,qcc.r45,qcc.oog45,qcc.mtmonid20,qcc.mtmonid40,qcc.mtmonid45,qcc.thcumqd20,qcc.thcumqrd20,qcc.thcumqrd45,qcc.thcdohd40,qcc.thcdohd45,qcc.thcdohd20,qcc.thchmdd20,qcc.thchmdd40,"
					+ "qcc.thchmdd45,qcc.ri45,qcc.ecrsd20,qcc.ecrsd40,qcc.ecrsd45,qcc.ecrsm20,qcc.ecrsm40,qcc.ecrsm45,qcc.bafd20,qcc.bafd40,qcc.bafd45,qcc.bafm20,qcc.bafm40,qcc.bafm45,qcc.overweightm20,"
					+ "qcc.overweightm40,qcc.overweightm45,qcc.ratem20,qcc.ratem40,qcc.ratem45,qcc.flexim20,qcc.flexim40,qcc.flexim45,qcc.odom20,qcc.odom40,qcc.odom45,qcc.imco51m20,qcc.imco51m40,"
					+ "qcc.imco51m45,qcc.thcumqrm20,qcc.thcumqrm40,qcc.thcumqrm45,qcc.thchmdm20,qcc.thchmdm40,qcc.thchmdm45,qcc.bbothcm20,qcc.bbothcm40,qcc.bbothcm45,qcc.bbothcd20,qcc.bbothcd40,"
					+ "qcc.bbothcd45,qcc.agfeem20,qcc.agfeem40,qcc.agfeem45,qcc.agfeed20,qcc.agfeed40,qcc.agfeed45,qcc.tchrgm20,qcc.tchrgm40,qcc.tchrgm45,qcc.tchrgd20,qcc.tchrgd40,qcc.tchrgd45,"
					+ "qcc.caim20,qcc.caim40,qcc.caim45,qcc.caid20,qcc.caid40,qcc.caid45,qcc.lssm20,qcc.lssm40,qcc.lssm45,qcc.lssd20,qcc.lssd40,qcc.lssd45,qcc.ewrim20,qcc.ewrim40,qcc.ewrim45,"
					+ "qcc.thcningbod20,qcc.thcningbod40,qcc.thcningbod45,qcc.thcningbom20,qcc.thcningbom40,qcc.thcningbom45,qcc.thctaod20,qcc.thctaod40,qcc.thctaod45,qcc.thctaom20,qcc.thctaom40,"
					+ "qcc.thctaom45,qcc.thcimm20,qcc.thcimm40,qcc.thcimm45,qcc.thcimd20,qcc.thcimd40,qcc.thcimd45,qcc.thcoogm20,qcc.thcoogm40,qcc.thcoogm45,qcc.thcoogd20,qcc.thcoogd40,qcc.thcoogd45,"
					+ "qcc.thcrfm20,qcc.thcrfm40,qcc.thcrfm45,qcc.thcrfd20,qcc.thcrfd40,qcc.thcrfd45,qcc.thctscmbm20,qcc.thctscmbm40,qcc.thctscmbm45,qcc.thctscmbd20,qcc.thctscmbd40,qcc.thctscmbd45,"
					+ "qcc.thcotinm20,qcc.thcotinm40,qcc.thcotinm45,qcc.thcotind20,qcc.thcotind40,qcc.thcotind45,qcc.thckazm20,qcc.thckazm40,qcc.thckazm45,qcc.thckazd20,qcc.thckazd40,qcc.thckazd45,"
					+ "qcc.thcimkazm20,qcc.thcimkazm40,qcc.thcimkazm45,qcc.thcimkazd20,qcc.thcimkazd40,qcc.thcimkazd45,qcc.thcrfkazm20,qcc.thcrfkazm40,qcc.thcrfkazm45,qcc.thcrfkazd20,qcc.thcrfkazd40,"
					+ "qcc.thcrfkazd45,qcc.thcoogkazm20,qcc.thcoogkazm40,qcc.thcoogkazm45,qcc.thcoogkazd20,qcc.thcoogkazd40,qcc.thcoogkazd45,qcc.thcotfrkazm20,qcc.thcotfrkazm40,qcc.thcotfrkazm45,qcc.thcotfrkazd20,"
					+ "qcc.thcotfrkazd40,qcc.thcotfrkazd45,qcc.thcsham20,qcc.thcsham40,qcc.thcsham45,qcc.thcshad20,qcc.thcshad40,qcc.thcshad45,qcc.thcdcbm20,qcc.thcdcbm40,qcc.thcdcbm45,qcc.thcdcbd20,qcc.thcdcbd40,"
					+ "qcc.thcdcbd45,qcc.thcxmnm20,qcc.thcxmnm40,qcc.thcxmnm45,qcc.thcxmnd20,qcc.thcxmnd40,qcc.thcxmnd45,qcc.thcimogm20,qcc.thcimogm40,qcc.thcimogm45,qcc.thcimogd20,qcc.thcimogd40,qcc.thcimogd45,"
					+ "qcc.thcrfimm20,qcc.thcrfimm40,qcc.thcrfimm45,qcc.thcrfimd20,qcc.thcrfimd40,qcc.thcrfimd45,qcc.cgrsm20,qcc.cgrsm40,qcc.cgrsm45,qcc.cgrsd20,qcc.cgrsd40,qcc.cgrsd45,qcc.tpam20,qcc.tpam40,"
					+ "qcc.tpam45,qcc.tpad20,qcc.tpad40,qcc.tpad45,qcc.ecrm20,qcc.ecrm40,qcc.ecrm45,qcc.ecrd20,qcc.ecrd40,qcc.ecrd45,qcc.crsd20,qcc.crsd40,qcc.crsd45,qcc.mtmonim20,qcc.mtmonim40,qcc.mtmonim45,"
					+ "qcc.ipaascm20,qcc.ipaascm40,qcc.ipaascm45,qcc.ipaascd20,qcc.ipaascd40,qcc.ipaascd45  FROM QUOTATION Q inner join MLO_MASTER BA on Q.MLO_ID =BA.MLO_CODE  "
					+ " inner join tariff_port_pair QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO   "
					+ " inner join quotationmlos_tues_rpt qcc on qcc.QUOTATION_NO= q.QUOTATION_NO and qpp.qpp_id=qcc.qpp_id  "
					+ " left join sector_master on sector_master.sector_code= QPP.SECTOR "
					+ " left join employee_master e on e.emp_id=?";
			
			
					System.out.println(isactive);
			// like 'QO%'
					
					
					String wherecondition=" where  Q.QUOTATION_NO is not null";
					
//					if( (type).equals("QT")){
//						wherecondition = wherecondition + " AND Q.QUOTATION_NO like '%QT%'";
//					}
					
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
			if(! (prmocst).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(Q.is_prmoc,'N')='"+prmocst+"'";
			}
			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") ) {
				 
				wherecondition = wherecondition + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
				 
			}
			
			
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") || userId.equals("E792") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E807"))){
				 wherecondition =wherecondition + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001'  or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				wherecondition = wherecondition + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			if(! (sector).isEmpty()){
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
			if(! (verify).isEmpty()){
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
			if(userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E435") || userId.equalsIgnoreCase("E899")){				
				wherecondition = wherecondition + " and ((get_port_iso(QPP.POL) in ('AEJEA') and get_port_iso(QPP.POD) in ('IQUQR')) or (get_port_iso(QPP.POL) in ('IQUQR') and get_port_iso(QPP.POD) in ('AEJEA'))) ";				
			}
			System.out.println(query+wherecondition);

			
			  rows = jdbcTemplate.queryForList(query +wherecondition ,new Object[]{userId});
		} catch ( Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

	}
	
	@Override
	public boolean isDateRangeOverlapping(String pol, String pod, String validFrom, String validTill) {

	    String sql = "SELECT COUNT(*) FROM mrg_port_pair "
	               + "WHERE pol = ? AND pod = ? "
	               + "AND (valid_from <= TO_DATE(?, 'DD/MM/YYYY') AND valid_till >= TO_DATE(?, 'DD/MM/YYYY'))";

	    Integer count = jdbcTemplate.queryForObject(
	            sql, Integer.class,
	            pol, pod,
	            validTill, validFrom
	    );

	    return count != null && count > 0;
	}

	
	
	
}
