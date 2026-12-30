package com.feedertech.common.dao;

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

import com.feedertech.common.model.QuantityRateReportBean;
import com.feedertech.common.util.QuantityRateReportQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.transquot.TransQuotBean;

@Repository
public class QuantityRateReportDAOImpl implements QuantityRateReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuantityRateReportDAOImpl.class);

	@Autowired
	// @Qualifier("dataSource")
	DataSource dataSource;

	@Override
	public List getQuotation() {
		List lTransQuotBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuantityRateReportQueryUtil.GET_QUOTATION);

			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setQuotationNo((String) row.get("quotationNo"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List<QuantityRateReportBean> getQuatityRateList(QuantityRateReportBean bean) {
		List<QuantityRateReportBean> lQuantityRateReportBean = new ArrayList<QuantityRateReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String mlo = bean.getMloshtname();

			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String quotationNo = bean.getQuotationNo();
			String sector = bean.getSector();
			String shipment = bean.getShipmentterms();
			String wherecondi = "";
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("userId"+userId);
			String location="";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
		
			for (Map row : rows) {
				location=checkData(String.valueOf(row.get("company_code"))).trim();			
			}
			if(!location.equalsIgnoreCase("C0001")){
				if (wherecondi.isEmpty()) {
				//	wherecondi = " where created_by in (select emp_id from employee_master where company_code = '"+location+"')";
					wherecondi = " where  company_wise= 'C0003'";//SECTOR in (select sector_code from sector_master where sec_company_code ='C0003')";
				} else {
					//wherecondi = wherecondi + " and created_by in (select emp_id from employee_master where company_code ='"+location+"')";
					wherecondi = wherecondi + " and  company_wise= 'C0003'";//SECTOR in (select sector_code from sector_master where sec_company_code ='C0003')";
				}
				
			}
			

			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				if (wherecondi.isEmpty()) {
					wherecondi = " where (is_private is null or is_private ='' or is_private ='N')";
					
				} else {
					wherecondi = wherecondi + " and (is_private is null or is_private ='' or is_private ='N')";
				}
			 
				
			}

			if (!"".equals(mlo) && mlo != null) {
				if (wherecondi.isEmpty()) {
					wherecondi = " where SIMCOMPANYCODE(mloshortname) ='" + mlo + "'";
					
				} else {
					wherecondi = wherecondi + " and SIMCOMPANYCODE(mloshortname) ='" + mlo + "'";
				}
			}

			if (!"".equals(sector) && sector != null) {
				if (wherecondi.isEmpty()) {
					wherecondi = " where sector ='" + sector + "'";
					;
				} else {
					wherecondi = wherecondi + " and sector ='" + sector + "'";
				}
			}

			if (!"".equals(pol) && pol != null) {
				if (wherecondi.isEmpty()) {
					wherecondi = " where pol ='" + pol + "'";
					;
				} else {
					wherecondi = wherecondi + " and pol ='" + pol + "'";
				}

			}
			if (!"".equals(pod) && pod != null) {
				if (wherecondi.isEmpty()) {
					wherecondi = " where pod ='" + pod + "'";
					;
				} else {
					wherecondi = wherecondi + " and pod ='" + pod + "'";
				}

			}
			if (!"".equals(validFrom) && validFrom != null) {

				if (wherecondi.isEmpty()) {
					wherecondi = " where SAILING_DT >= to_date('" + validFrom + "','dd/mm/yyyy')";
				} else {
					wherecondi = wherecondi + "  and SAILING_DT >= to_date('" + validFrom + "','dd/mm/yyyy')";
				}

			}

			if (!"".equals(validTo) && validTo != null) {

				if (wherecondi.isEmpty()) {
					wherecondi = " where  SAILING_DT <= to_date('" + validTo + "','dd/mm/yyyy')";
				} else {

					wherecondi = wherecondi + "  and SAILING_DT <= to_date('" + validTo + "','dd/mm/yyyy')";
				}

			}
			if (!"".equals(shipment) && shipment != null) {

				if (wherecondi.isEmpty()) {
					wherecondi = " where  terms_of_shipment = '" + shipment + "'";
				} else {

					wherecondi = wherecondi + "  and  terms_of_shipment = '" + shipment + "'";
				}

			}
			String query=QuantityRateReportQueryUtil.QUATITY_VS_RATE_DUBAI + " " + wherecondi;
			if(!location.equalsIgnoreCase("C0001")){
				query=QuantityRateReportQueryUtil.QUATITY_VS_RATE_SIN + " " + wherecondi;
			}

//			//System.out.println(query);

			lQuantityRateReportBean = jdbcTemplate.query(query ,
					new BeanPropertyRowMapper<QuantityRateReportBean>(QuantityRateReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);

		}
		return lQuantityRateReportBean;
	}

	

	public List<QuantityRateReportBean> getQuatityRateList_old(QuantityRateReportBean bean) {
		List<QuantityRateReportBean> lQuantityRateReportBean = new ArrayList<QuantityRateReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String mlo = bean.getMloshtname();

			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String quotationNo = bean.getQuotationNo();
			String sector = bean.getSector();
			String wherecondi = "";
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("userId"+userId);
			String location="";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
		
			for (Map row : rows) {
				location=checkData(String.valueOf(row.get("company_code"))).trim();			
			}
		

			String GET_INVOICE_VALUES=QuantityRateReportQueryUtil.GET_INVOICE_VALUES;
			String GET_QUOTATION_DATA=QuantityRateReportQueryUtil.GET_QUOTATION_DATA;
			
			if(!location.equalsIgnoreCase("C0001")){
			
					GET_QUOTATION_DATA = GET_QUOTATION_DATA + " and created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				
				
			}
			if (!"".equals(mlo) && mlo != null) {
				
				GET_QUOTATION_DATA = GET_QUOTATION_DATA+ " and mlo_code='" + mlo + "'";
				
				
			}

			if (!"".equals(sector) && sector != null) {
				GET_QUOTATION_DATA = GET_QUOTATION_DATA+ " and sector='" + sector + "'";			
			}

			if (!"".equals(pol) && pol != null) {
				GET_QUOTATION_DATA = GET_QUOTATION_DATA+ " and pol='" + pol + "'";
				GET_INVOICE_VALUES = GET_INVOICE_VALUES+ " and pol='" + pol + "'";
			 

			}
			if (!"".equals(pod) && pod != null) {
				GET_QUOTATION_DATA = GET_QUOTATION_DATA+ " and pod='" + pod + "'";
				GET_INVOICE_VALUES = GET_INVOICE_VALUES+ " and pod='" + pod + "'";
			

			}
			if (!"".equals(validFrom) && validFrom != null) {
				GET_INVOICE_VALUES = GET_INVOICE_VALUES+ " and SAILING_DT >= to_date('" + validFrom + "','dd/mm/yyyy')";
				 

			}

			if (!"".equals(validTo) && validTo != null) {
				GET_INVOICE_VALUES = GET_INVOICE_VALUES+ " and SAILING_DT <= to_date('" + validTo + "','dd/mm/yyyy')";
			 

			}
String query ="select * from (  "+GET_INVOICE_VALUES+" GROUP  BY quotation_no, pol, pod,sailing_dt) "+
" a, (  "+GET_QUOTATION_DATA+") b where    b.quotationno = a.quotation_no "+
	               " AND a.pol = b.pol "+
	               " AND a.pod = b.pod";
			System.out.println(query+" order by mloshortname ");

			lQuantityRateReportBean = jdbcTemplate.query(query+" order by mloshortname ",
					new BeanPropertyRowMapper<QuantityRateReportBean>(QuantityRateReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);

		}
		return lQuantityRateReportBean;
	}

	private String checkData(String valueOf) {
		try{
			if(valueOf ==null || valueOf =="null" || valueOf.trim()==null){
				valueOf="";
			}
		}catch(Exception e){
			return "";
		}
		return valueOf;
	}
}
