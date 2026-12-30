package com.feedertech.salesmktg.ratematrixreport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class RateMatrixReportDAOImpl implements RateMatrixReportDAO {
	@Autowired
	DataSource dataSource;

	//private final static Logger LOGGER = LoggerFactory.getLogger(RateMatrixReportDAOImpl.class);

	@Override
	public List<RateMatrixReportBean> search(RateMatrixReportBean bean) {
		List<RateMatrixReportBean> list = new ArrayList<RateMatrixReportBean>();

		try {
			String customer = checkData(bean.getMlo());
			String pol = checkData(bean.getPol());
			String pod = checkData(bean.getPod());
			String category = checkData(bean.getCategory());
			String validFrom = checkData(bean.getValidFrom());
			String validTo = checkData(bean.getValidTo());
			String termsshipment = checkData(bean.getTermsofshipment());

			String ratequery = "";
			
			
			ratequery = "select quotation.QUOTATION_NO, POL, POD, COMPANY_NAME, PAYER, SECTOR, VIEW_QUOTATIONMLOS_OF_ALL.TERMS_OF_SHIPMENT,"
					+ "coalesce(OFM20,0) OFM20,coalesce(OFM40,0) OFM40, coalesce(OFR20,0) OFR20,coalesce(OFR40,0) OFR40,coalesce(OFD20,0) OFD20,coalesce(OFD40,0) OFD40,coalesce(IMCOD20,0) IMCOD20,coalesce(IMCOD40,0) IMCOD40,coalesce(CBRD20,0) CBRD20,"
					+ "coalesce(CBRD40,0) CBRD40,coalesce(CBRM20,0) CBRM20,coalesce(CBRM40,0) CBRM40,coalesce(OOGLDN20,0) OOGLDN20,coalesce(OOGLDN40,0) OOGLDN40,coalesce(EWRILDN20,0)  EWRILDN20,coalesce(EWRILDN40,0) EWRILDN40,coalesce(to_char(VALID_FROM,'dd/mm/yyyy'),'') VALID_FROM,"
					+ " coalesce(to_char(VALID_TILL,'dd/mm/yyyy'),'') VALID_TILL,quotation.ACTIVE, quotation.QUOTATION_DT, COMPANY_ID, CREDIT_CATEGORY, CATEGORY,coalesce(VIEW_QUOTATIONMLOS_OF_ALL.remarks,''),COMPANY_TYPE,thcd20,thcd40,thcm20,thcm40 "
					+ " from VIEW_QUOTATIONMLOS_OF_ALL,quotation where quotation.QUOTATION_NO=VIEW_QUOTATIONMLOS_OF_ALL.QUOTATION_NO and valid_till >= now()";
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location=userDetails.getCompanyCode();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			if(!location.equalsIgnoreCase("C0001")){
				ratequery = "select quotation.QUOTATION_NO, POL, POD, COMPANY_NAME, PAYER, SECTOR, VIEW_QUOTATIONMLOS_OF_ALL.TERMS_OF_SHIPMENT,"
						+ "coalesce(OFM20-thcm20,0) OFM20,coalesce(OFM40-thcm40,0) OFM40, coalesce(OFR20,0) OFR20,coalesce(OFR40,0) OFR40,coalesce(OFD20-thcd20,0) OFD20,coalesce(OFD40-thcd40,0) OFD40,coalesce(IMCOD20,0) IMCOD20,coalesce(IMCOD40,0) IMCOD40,coalesce(CBRD20,0) CBRD20,"
						+ "coalesce(CBRD40,0) CBRD40,coalesce(CBRM20,0) CBRM20,coalesce(CBRM40,0) CBRM40,coalesce(OOGLDN20,0) OOGLDN20,coalesce(OOGLDN40,0) OOGLDN40,coalesce(EWRILDN20,0)  EWRILDN20,coalesce(EWRILDN40,0) EWRILDN40,coalesce(to_char(VALID_FROM,'dd/mm/yyyy'),'') VALID_FROM,"
						+ " coalesce(to_char(VALID_TILL,'dd/mm/yyyy'),'') VALID_TILL,quotation.ACTIVE, quotation.QUOTATION_DT, COMPANY_ID, CREDIT_CATEGORY, CATEGORY,coalesce(VIEW_QUOTATIONMLOS_OF_ALL.remarks,''),COMPANY_TYPE,thcd20,thcd40,thcm20,thcm40 "
						+ " from VIEW_QUOTATIONMLOS_OF_ALL,quotation where quotation.QUOTATION_NO=VIEW_QUOTATIONMLOS_OF_ALL.QUOTATION_NO and valid_till >= now()";
				
			}
			 
			if(!location.equalsIgnoreCase("C0001")){
				ratequery = ratequery + " AND QUOTATION.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			if (!"".equals(customer)) {
				ratequery = ratequery + " and COMPANY_NAME like '" + customer + "%'";
			}
			if (!"".equals(pol)) {
				ratequery = ratequery + " and pol in('" + pol + "')";
			}
			if (!"".equals(pod)) {
				ratequery = ratequery + " and pod in('" + pod + "')";
			}
			if (!"".equals(category)) {
				ratequery = ratequery + " and category like '" + category + "%'";
			}
			if (!"".equals(category)) {
				ratequery = ratequery + " and category like '" + category + "%'";
			}

			if (!"".equals(termsshipment)) {
				ratequery = ratequery + " and VIEW_QUOTATIONMLOS_OF_ALL.TERMS_OF_SHIPMENT in (" + termsshipment + ")";
			}
			if (!"".equals(validFrom) && validFrom != null) {
				ratequery = ratequery + " and VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				ratequery = ratequery + " and VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if(
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				ratequery = ratequery + " and (QUOTATION.is_private is null or QUOTATION.is_private ='' or QUOTATION.is_private ='N')";
				
			}
			/*
			 * if (!"".equals(validFrom) && validFrom != null) { ratequery =
			 * ratequery + " and VALID_FROM >= " + "to_date('" + validFrom +
			 * "','dd-mm-yyyy')"; }
			 * 
			 * if (!"".equals(validTo) && validTo != null) { ratequery =
			 * ratequery + " and VALID_TILL <= " + "to_date('" + validTo +
			 * "','dd-mm-yyyy')"; }
			 */

			System.out.println(ratequery);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ratequery, new Object[] {});

			for (Map row : rows) {

				RateMatrixReportBean ratematrixrpt = new RateMatrixReportBean();
				ratematrixrpt.setQUOTATION_NO(checkData(String.valueOf(row.get("QUOTATION_NO"))));
				ratematrixrpt.setPol(checkData(String.valueOf(row.get("POL"))));
				ratematrixrpt.setPod(checkData(String.valueOf(row.get("POD"))));
				ratematrixrpt.setCOMPANY_NAME(checkData(String.valueOf(row.get("COMPANY_NAME"))));
				ratematrixrpt.setPAYER(checkData(String.valueOf(row.get("PAYER"))));
				ratematrixrpt.setOFM20(Double.parseDouble(String.valueOf(row.get("OFM20"))));
				ratematrixrpt.setOFM40(Double.parseDouble(String.valueOf(row.get("OFM40"))));
				ratematrixrpt.setOFR20(Double.parseDouble(String.valueOf(row.get("OFR20"))));
				ratematrixrpt.setOFR40(Double.parseDouble(String.valueOf(row.get("OFR40"))));
				ratematrixrpt.setOFD20(Double.parseDouble(String.valueOf(row.get("OFD20"))));
				ratematrixrpt.setOFD40(Double.parseDouble(String.valueOf(row.get("OFD40"))));
				ratematrixrpt.setIMCOD20(Double.parseDouble(String.valueOf(row.get("IMCOD20"))));
				ratematrixrpt.setIMCOD40(Double.parseDouble(String.valueOf(row.get("IMCOD40"))));
				ratematrixrpt.setCBRD20(Double.parseDouble(String.valueOf(row.get("CBRD20"))));
				ratematrixrpt.setCBRD40(Double.parseDouble(String.valueOf(row.get("CBRD40"))));
				ratematrixrpt.setCBRM20(Double.parseDouble(String.valueOf(row.get("CBRM20"))));
				ratematrixrpt.setCBRM40(Double.parseDouble(String.valueOf(row.get("CBRM40"))));
				ratematrixrpt.setOOGLDN20(Double.parseDouble(String.valueOf(row.get("OOGLDN20"))));
				ratematrixrpt.setOOGLDN40(Double.parseDouble(String.valueOf(row.get("OOGLDN40"))));

				ratematrixrpt.setEWRILDN20(Double.parseDouble(String.valueOf(row.get("EWRILDN20"))));
				ratematrixrpt.setEWRILDN40(Double.parseDouble(String.valueOf(row.get("EWRILDN40"))));

				ratematrixrpt.setVALID_FROM(checkData(String.valueOf(row.get("VALID_FROM"))));
				ratematrixrpt.setVALID_TILL(checkData(String.valueOf(row.get("VALID_TILL"))));
				ratematrixrpt.setCREDIT_CATEGORY(checkData(String.valueOf(row.get("CREDIT_CATEGORY"))));
				ratematrixrpt.setCategory(checkData(String.valueOf(row.get("CATEGORY"))));
				ratematrixrpt.setRemarks(checkData(String.valueOf(row.get("remarks"))));
				ratematrixrpt.setCUSTOMERTYPE(checkData(String.valueOf(row.get("COMPANY_TYPE"))));
				ratematrixrpt.setTermsofshipment(checkData(String.valueOf(row.get("TERMS_OF_SHIPMENT"))));
				
				ratematrixrpt.setThcD20(Double.parseDouble(String.valueOf(row.get("thcD20"))));
				ratematrixrpt.setThcD40(Double.parseDouble(String.valueOf(row.get("thcD40"))));
				ratematrixrpt.setThcM20(Double.parseDouble(String.valueOf(row.get("thcM20"))));
				ratematrixrpt.setThcM40(Double.parseDouble(String.valueOf(row.get("thcM40"))));
				list.add(ratematrixrpt);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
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
	public String getEmployeeEmailId(String userId) {
		String emailId = "support@paragondynamics.in";
		String query = "select email_id from employee_master where email_id is not null and emp_id ='" + userId + "'";

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});

		for (Map row : rows) {
			emailId = String.valueOf(row.get("email_id"));
		}
		return emailId;
	}

	@Override
	public List<RateMatrixReportBean> rateCompareList(RateMatrixReportBean bean) {
		List<RateMatrixReportBean> list = new ArrayList<RateMatrixReportBean>();

		try {
			String customer = checkData(bean.getMlo());
			String pol = checkData(bean.getPol());
			String pod = checkData(bean.getPod());
			String category = checkData(bean.getCategory());
			String validFrom = checkData(bean.getValidFrom());
			String validTo = checkData(bean.getValidTo());
			String termsshipment = checkData(bean.getTermsofshipment());

			String ratequery = "";
			ratequery = "select QUOTATION.QUOTATION_NO, POL, POD, COMPANY_NAME, PAYER, SECTOR,VIEW_QUOTATIONMLOS_OF_ALL.TERMS_OF_SHIPMENT, "
					+ "coalesce(OFM20,0) OFM20,coalesce(OFM40,0) OFM40, coalesce(OFR20,0) OFR20,coalesce(OFR40,0) OFR40,coalesce(OFD20,0) OFD20,coalesce(OFD40,0) OFD40,coalesce(IMCOD20,0) IMCOD20,coalesce(IMCOD40,0) IMCOD40,coalesce(CBRD20,0) CBRD20,"
					+ "coalesce(CBRD40,0) CBRD40,coalesce(CBRM20,0) CBRM20,coalesce(CBRM40,0) CBRM40,coalesce(OOGLDN20,0) OOGLDN20,coalesce(OOGLDN40,0) OOGLDN40,coalesce(EWRILDN20,0)  EWRILDN20,coalesce(EWRILDN40,0) EWRILDN40,coalesce(to_char(VALID_FROM,'dd/mm/yyyy'),'') VALID_FROM,"
					+ " coalesce(to_char(VALID_TILL,'dd/mm/yyyy'),'') VALID_TILL, quotation.ACTIVE, quotation.QUOTATION_DT, COMPANY_ID, CREDIT_CATEGORY, CATEGORY,coalesce(VIEW_QUOTATIONMLOS_OF_ALL.remarks,''),COMPANY_TYPE,thcd20,thcd40,thcm20,thcm40 "
					+ " from VIEW_QUOTATIONMLOS_OF_ALL,QUOTATION where QUOTATION.QUOTATION_NO=VIEW_QUOTATIONMLOS_OF_ALL.QUOTATION_NO and  valid_till >= to_date('01/01/2011','dd/mm/yyyy')";
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location=userDetails.getCompanyCode();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if(!location.equalsIgnoreCase("C0001")){
				ratequery = "select QUOTATION.QUOTATION_NO, POL, POD, COMPANY_NAME, PAYER, SECTOR,VIEW_QUOTATIONMLOS_OF_ALL.TERMS_OF_SHIPMENT, "
						+ "coalesce(OFM20-thcm20,0) OFM20,coalesce(OFM40-thcm40,0) OFM40, coalesce(OFR20,0) OFR20,coalesce(OFR40,0) OFR40,coalesce(OFD20-thcd20,0) OFD20,coalesce(OFD40-thcd40,0) OFD40,coalesce(IMCOD20,0) IMCOD20,coalesce(IMCOD40,0) IMCOD40,coalesce(CBRD20,0) CBRD20,"
						+ "coalesce(CBRD40,0) CBRD40,coalesce(CBRM20,0) CBRM20,coalesce(CBRM40,0) CBRM40,coalesce(OOGLDN20,0) OOGLDN20,coalesce(OOGLDN40,0) OOGLDN40,coalesce(EWRILDN20,0)  EWRILDN20,coalesce(EWRILDN40,0) EWRILDN40,coalesce(to_char(VALID_FROM,'dd/mm/yyyy'),'') VALID_FROM,"
						+ " coalesce(to_char(VALID_TILL,'dd/mm/yyyy'),'') VALID_TILL, quotation.ACTIVE, quotation.QUOTATION_DT, COMPANY_ID, CREDIT_CATEGORY, CATEGORY,coalesce(VIEW_QUOTATIONMLOS_OF_ALL.remarks,''),COMPANY_TYPE,thcd20,thcd40,thcm20,thcm40 "
						+ " from VIEW_QUOTATIONMLOS_OF_ALL,QUOTATION where QUOTATION.QUOTATION_NO=VIEW_QUOTATIONMLOS_OF_ALL.QUOTATION_NO and  valid_till >= to_date('01/01/2011','dd/mm/yyyy')";
				
			}
			if( 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				ratequery = ratequery + " and (QUOTATION.is_private is null or QUOTATION.is_private ='' or QUOTATION.is_private ='N')";
				
			}
			
			
			if(!location.equalsIgnoreCase("C0001")){
				ratequery = ratequery + " AND QUOTATION.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			if (!"".equals(customer)) {
				ratequery = ratequery + " and COMPANY_NAME like '" + customer + "%'";
			}
			if (!"".equals(pol)) {
				ratequery = ratequery + " and pol in('" + pol + "')";
			}
			if (!"".equals(pod)) {
				ratequery = ratequery + " and pod in('" + pod + "')";
			}
			if (!"".equals(category)) {
				ratequery = ratequery + " and category like '" + category + "%'";
			}
			if (!"".equals(validFrom) && validFrom != null) {
				ratequery = ratequery + " and VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				ratequery = ratequery + " and VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(termsshipment)) {
				ratequery = ratequery + " and VIEW_QUOTATIONMLOS_OF_ALL.TERMS_OF_SHIPMENT in (" + termsshipment + ")";
			}
			System.out.println(ratequery);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ratequery, new Object[] {});

			for (Map row : rows) {

				RateMatrixReportBean ratematrixrpt = new RateMatrixReportBean();
				ratematrixrpt.setQUOTATION_NO(checkData(String.valueOf(row.get("QUOTATION_NO"))));
				ratematrixrpt.setPol(checkData(String.valueOf(row.get("POL"))));
				ratematrixrpt.setPod(checkData(String.valueOf(row.get("POD"))));
				ratematrixrpt.setCOMPANY_NAME(checkData(String.valueOf(row.get("COMPANY_NAME"))));
				ratematrixrpt.setPAYER(checkData(String.valueOf(row.get("PAYER"))));
				ratematrixrpt.setOFM20(Double.parseDouble(String.valueOf(row.get("OFM20"))));
				ratematrixrpt.setOFM40(Double.parseDouble(String.valueOf(row.get("OFM40"))));
				ratematrixrpt.setOFR20(Double.parseDouble(String.valueOf(row.get("OFR20"))));
				ratematrixrpt.setOFR40(Double.parseDouble(String.valueOf(row.get("OFR40"))));
				ratematrixrpt.setOFD20(Double.parseDouble(String.valueOf(row.get("OFD20"))));
				ratematrixrpt.setOFD40(Double.parseDouble(String.valueOf(row.get("OFD40"))));
				ratematrixrpt.setIMCOD20(Double.parseDouble(String.valueOf(row.get("IMCOD20"))));
				ratematrixrpt.setIMCOD40(Double.parseDouble(String.valueOf(row.get("IMCOD40"))));
				ratematrixrpt.setCBRD20(Double.parseDouble(String.valueOf(row.get("CBRD20"))));
				ratematrixrpt.setCBRD40(Double.parseDouble(String.valueOf(row.get("CBRD40"))));
				ratematrixrpt.setCBRM20(Double.parseDouble(String.valueOf(row.get("CBRM20"))));
				ratematrixrpt.setCBRM40(Double.parseDouble(String.valueOf(row.get("CBRM40"))));
				ratematrixrpt.setOOGLDN20(Double.parseDouble(String.valueOf(row.get("OOGLDN20"))));
				ratematrixrpt.setOOGLDN40(Double.parseDouble(String.valueOf(row.get("OOGLDN40"))));

				ratematrixrpt.setEWRILDN20(Double.parseDouble(String.valueOf(row.get("EWRILDN20"))));
				ratematrixrpt.setEWRILDN40(Double.parseDouble(String.valueOf(row.get("EWRILDN40"))));

				ratematrixrpt.setVALID_FROM(checkData(String.valueOf(row.get("VALID_FROM"))));
				ratematrixrpt.setVALID_TILL(checkData(String.valueOf(row.get("VALID_TILL"))));
				ratematrixrpt.setCREDIT_CATEGORY(checkData(String.valueOf(row.get("CREDIT_CATEGORY"))));
				ratematrixrpt.setCategory(checkData(String.valueOf(row.get("CATEGORY"))));
				ratematrixrpt.setRemarks(checkData(String.valueOf(row.get("remarks"))));
				ratematrixrpt.setCUSTOMERTYPE(checkData(String.valueOf(row.get("COMPANY_TYPE"))));
				ratematrixrpt.setTermsofshipment(checkData(String.valueOf(row.get("TERMS_OF_SHIPMENT"))));
				ratematrixrpt.setThcD20(Double.parseDouble(String.valueOf(row.get("thcD20"))));
				ratematrixrpt.setThcD40(Double.parseDouble(String.valueOf(row.get("thcD40"))));
				ratematrixrpt.setThcM20(Double.parseDouble(String.valueOf(row.get("thcM20"))));
				ratematrixrpt.setThcM40(Double.parseDouble(String.valueOf(row.get("thcM40"))));
				list.add(ratematrixrpt);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}
