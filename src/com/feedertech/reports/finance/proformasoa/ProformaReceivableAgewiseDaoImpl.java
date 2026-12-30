package com.feedertech.reports.finance.proformasoa;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class ProformaReceivableAgewiseDaoImpl implements ProformaReceivableAgewiseDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProformaReceivableAgewiseDaoImpl.class);

	@Override
	public List<ProformaReceivableAgewiseBean> getReceivableAgewiseHdr(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList1 = new ArrayList<>();

		
		try {
			// code added
			String agentVendorCountry = "";

			if (objProformaReceivableAgewiseBean.isAgent()) {

				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objProformaReceivableAgewiseBean.getUserId());

				for (Map<String, Object> row3 : rows5) {

					if (row3.get("vendor_country_id") != null) {
						agentVendorCountry = row3.get("vendor_country_id").toString();
					}

				}

			}
			// code enden

			if (objProformaReceivableAgewiseBean.getFromDate() != null) {
				if (objProformaReceivableAgewiseBean.isAgent()) {

					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String[] userPort = userDetails.getUserPortList();
					String portList = "";
					for (int i = 0; i < userPort.length; i++) {
						portList += "'" + userPort[i] + "',";
					}
					if (portList != "") {
						portList += "''";
					}
					System.out.println("Port List==>" + portList);

					String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);

					System.out.println("Port Company==>" + portCompany);
					String isComapany = "COMPANYWISE";
					lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR + "  where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
							
							new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getFromDate(),portCompany },
							
							/*new Object[] { objProformaReceivableAgewiseBean.getToDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
									objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), portCompany },*/
							new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
				} else {

				
					if (objProformaReceivableAgewiseBean.getPaymentCenter() != null && !objProformaReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
						System.out.println("paymentcenter" + objProformaReceivableAgewiseBean.getPaymentCenter());
						String isComapany = "PAYMENTCENTERWISE";
						lReceivableAgewiseHdrList = jdbcTemplate.query(
								ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR + " where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
								new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getFromDate(),
										objProformaReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
						System.out.println(lReceivableAgewiseHdrList);

					} else {
						String isComapany = "COMPANYWISE";
						System.out.println("paymentcenter else" + objProformaReceivableAgewiseBean.getPaymentCenter());
						lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR,
								new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getFromDate() },
								new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));

					}
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}

	@Override
	public List<ProformaReceivableAgewiseBean> getReceivableAgewiseHdrPayer(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			if (objProformaReceivableAgewiseBean.getCompanyCode() != null && objProformaReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				
				if("F".equalsIgnoreCase(objProformaReceivableAgewiseBean.getExpFlag())){
					sDynamicQuery = ProformaReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_FDR;
				}else{
					sDynamicQuery = ProformaReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE;
				}
				
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCustomerCode(), objProformaReceivableAgewiseBean.getPayerCode(),
								objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ProformaReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				//sDynamicQuery = ProformaReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE;
				
				if("F".equalsIgnoreCase(objProformaReceivableAgewiseBean.getExpFlag())){
					sDynamicQuery = ProformaReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_FDR;
				}else{
					sDynamicQuery = ProformaReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE;
				}
				
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objProformaReceivableAgewiseBean.getPaymentCenter(), objProformaReceivableAgewiseBean.getCustomerCode(),
								objProformaReceivableAgewiseBean.getPayerCode(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getToDate() },
						new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
			/*
			 * if (userDetails.isAgent()) { sDynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
			 */

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}

	// @Override
	/*
	 * public List<ProformaReceivableAgewiseBean>
	 * getReceivableAgewiseHdrPayerSOA(ProformaReceivableAgewiseBean
	 * objProformaReceivableAgewiseBean) { List<ProformaReceivableAgewiseBean>
	 * lReceivableAgewiseHdrList = new ArrayList<ProformaReceivableAgewiseBean>();
	 * 
	 * 
	 * try { String
	 * sDynamicQuery=ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR_SOA;
	 * 
	 * 
	 * if(objProformaReceivableAgewiseBean.getCustomerCode() != null &&
	 * objProformaReceivableAgewiseBean.getCustomerCode() !=""){
	 * sDynamicQuery=sDynamicQuery+
	 * " AND PM.ACCT_HEAD_CODE='"+objProformaReceivableAgewiseBean
	 * .getCustomerCode()+"'"; }
	 * 
	 * 
	 * if((objProformaReceivableAgewiseBean.getFromDate() != null &&
	 * !objProformaReceivableAgewiseBean.getFromDate().isEmpty())&&
	 * (objProformaReceivableAgewiseBean.getToDate() != null &&
	 * !objProformaReceivableAgewiseBean.getToDate().isEmpty())){ sDynamicQuery
	 * =sDynamicQuery+ " and (INVOICE_DT::date >= to_date('" +
	 * objProformaReceivableAgewiseBean.getFromDate() + "','dd/mm/yyyy')"; sDynamicQuery
	 * =sDynamicQuery+ " and INVOICE_DT::date <= to_date('" +
	 * objProformaReceivableAgewiseBean.getToDate() + "','dd/mm/yyyy'))";
	 * 
	 * }else if (objProformaReceivableAgewiseBean.getFromDate() != null &&
	 * !objProformaReceivableAgewiseBean.getFromDate().isEmpty()) { sDynamicQuery
	 * =sDynamicQuery+ " and (INVOICE_DT::date >= to_date('" +
	 * objProformaReceivableAgewiseBean.getFromDate() + "','dd/mm/yyyy'))";
	 * 
	 * }else if (objProformaReceivableAgewiseBean.getToDate() != null &&
	 * !objProformaReceivableAgewiseBean.getToDate().isEmpty()) { sDynamicQuery
	 * =sDynamicQuery+ " and (INVOICE_DT::date <= to_date('" +
	 * objProformaReceivableAgewiseBean.getToDate() + "','dd/mm/yyyy'))"; } else {
	 * 
	 * objProformaReceivableAgewiseBean.setFromDate(new
	 * SimpleDateFormat("dd-MM-yyyy").format(new Date()));
	 * 
	 * }
	 * 
	 * 
	 * 
	 * UserDetail userDetails = (UserDetail)
	 * SecurityContextHolder.getContext().getAuthentication().getPrincipal(); if
	 * (userDetails.isAgent()) { sDynamicQuery +=
	 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
	 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
	 * 
	 * 
	 * sDynamicQuery = sDynamicQuery + " order by  PM.PAYER_NAME ";
	 * System.out.println(
	 * "*****************************************Receivable Ageiwse Quer*******************************"
	 * ); System.out.println(sDynamicQuery); System.out.println("FromDtae"
	 * +objProformaReceivableAgewiseBean.getFromDate()); if
	 * (objProformaReceivableAgewiseBean.getFromDate() != null){
	 * lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery, new
	 * Object[] { objProformaReceivableAgewiseBean.getFromDate(),
	 * objProformaReceivableAgewiseBean.getFromDate(),
	 * objProformaReceivableAgewiseBean.getFromDate(),
	 * objProformaReceivableAgewiseBean.getCompanyCode() }, new
	 * BeanPropertyRowMapper<ProformaReceivableAgewiseBean
	 * >(ProformaReceivableAgewiseBean.class)); }
	 * 
	 * 
	 * } catch (DataAccessException e) {
	 * //LOGGER.error("Error in Get Receivable Agewise hdr List", e); } return
	 * lReceivableAgewiseHdrList; }
	 */

	@Override
	public List<ProformaReceivableAgewiseBean> getArAgewiseDtl(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseDtlList = new ArrayList<>();
		System.out.println("HELLO");
		try {
			if (objProformaReceivableAgewiseBean.getFromDate() != null)
				lReceivableAgewiseDtlList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_DTL + " AND balance > 1 ",
						new Object[] { objProformaReceivableAgewiseBean.getCustomerCode(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
								objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode() }, new BeanPropertyRowMapper<>(
								ProformaReceivableAgewiseBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise Dtl List", e);
		}
		return lReceivableAgewiseDtlList;
	}

	@Override
	public List<ProformaReceivableAgewiseBean> getAccountReceivableList(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {

		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();

		lReceivableAgewiseHdrList = getReceivableAgewiseHdr(objProformaReceivableAgewiseBean);

		/*
		 * for (ProformaReceivableAgewiseBean objReceivableAgewiseTempBean :
		 * lReceivableAgewiseHdrList) {
		 * objReceivableAgewiseTempBean.setFromDate(
		 * objProformaReceivableAgewiseBean.getFromDate()); List<ProformaReceivableAgewiseBean>
		 * lReceivableAgewiseDtlList =
		 * getArAgewiseDtl(objReceivableAgewiseTempBean);
		 * objReceivableAgewiseTempBean
		 * .setAlReceivableAgewiseDtl(lReceivableAgewiseDtlList);
		 * lReceivableAgewiseList.add(objReceivableAgewiseTempBean);
		 * 
		 * }
		 */
		return lReceivableAgewiseHdrList;
	}

	@Override
	public ProformaReceivableAgewiseResultBean saveReceivableForeCasting(ProformaReceivableAgewiseResultBean agewiseResultBean) {
		ProformaReceivableAgewiseResultBean resultBean = new ProformaReceivableAgewiseResultBean();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			String actualDate = agewiseResultBean.getFromDate();

			SimpleDateFormat formDate = new SimpleDateFormat("dd/mm/yyyy");
			SimpleDateFormat sdfDestination = new SimpleDateFormat("yyyy-mm-dd");
			// parse the date into another format
			Date date = formDate.parse(actualDate);
			// String todayDate = formDate.format(new Date());
			String todayDate = sdfDestination.format(date); // option 2

			List<ProformaReceivableAgewiseBean> newList = new ArrayList<>();
			Map<String, Object> dbmap = this.getAgeewiseReceivableMonthWise(actualDate);
			for (ProformaReceivableAgewiseBean agewiseBean : agewiseResultBean.getlReceivableAgewiseHdrList()) {
				String x = agewiseBean.getCustomerCode() + '~' + agewiseBean.getCompany();
				if (dbmap.containsKey(x)) {
					if ((double) dbmap.get(x) != agewiseBean.getForeCastingAmt()) {

						newList.add(agewiseBean);
						// true
					}
				} else {
					if (agewiseBean.getForeCastingAmt() != 0.0) {
						newList.add(agewiseBean);
					}
				}
			}

			try {
				for (ProformaReceivableAgewiseBean agewiseBean2 : newList) {
					System.out.println("From date and companyCode");
					System.out.println(agewiseBean2.getCompany());
					int payerCount = jdbcTemplate.queryForObject(ProformaReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
							new Object[] { agewiseBean2.getCustomerCode(), agewiseBean2.getCompany() }, Integer.class);
					// int payerCount =
					// jdbcTemplate.queryForObject(ProformaReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
					// new Object[]{ agewiseBean.getCustomerCode(),
					// agewiseBean.getCompany()},Integer.class);

					// if (agewiseBean.getForeCastingAmt() > 0) {
					if (payerCount == 0) {
						if (agewiseBean2.getForeCastingAmt() > 0)
							jdbcTemplate.update(ProformaReceivableAgewiseQueryUtil.INSERT_RECEIVABLE_FORE_CASTING, agewiseBean2.getCustomerCode(), agewiseBean2.getCompany(),
									agewiseBean2.getForeCastingAmt(), createdBy, todayDate, null, null);
					} else {
						jdbcTemplate.update(ProformaReceivableAgewiseQueryUtil.UPDATE_RECEIVABLE_FORE_CASTING, agewiseBean2.getForeCastingAmt(), createdBy, todayDate,
								agewiseBean2.getCustomerCode(), agewiseBean2.getCompany());

					}
				}
				// }
				/*
				 * for (ProformaReceivableAgewiseBean agewiseBean :
				 * agewiseResultBean.getlReceivableAgewiseHdrList()) { int
				 * payerCount =
				 * jdbcTemplate.queryForObject(ProformaReceivableAgewiseQueryUtil
				 * .CHECK_PAYER_COMPANY, new Object[]{
				 * agewiseBean.getCustomerCode(),
				 * agewiseBean.getCompany()},Integer.class); if
				 * (agewiseBean.getForeCastingAmt() > 0) { if (payerCount == 0)
				 * { jdbcTemplate.update(ProformaReceivableAgewiseQueryUtil.
				 * INSERT_RECEIVABLE_FORE_CASTING,
				 * agewiseBean.getCustomerCode(), agewiseBean.getCompany(),
				 * agewiseBean.getForeCastingAmt()); } else {
				 * jdbcTemplate.update
				 * (ProformaReceivableAgewiseQueryUtil.UPDATE_RECEIVABLE_FORE_CASTING,
				 * agewiseBean.getForeCastingAmt(),
				 * agewiseBean.getCustomerCode(), agewiseBean.getCompany()); } }
				 * }
				 */
				resultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	private Map<String, Object> getAgeewiseReceivableMonthWise(String todayDate) {

		Map<String, Object> objFinal = new HashMap<>();

		List<Map<String, Object>> dbList = jdbcTemplate.queryForList(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_FORE_CASTING, new Object[] { todayDate });

		for (Map row : dbList) {
			{
				String company = (String) row.get("company_code");
				String payer = (String) row.get("payer_id");
				Double foreCastamt = (Double) row.get("forecast_amt");

				objFinal.put(payer + "~" + company, foreCastamt);

			}
		}

		return objFinal;

	}

	@Override
	public void upload(ArrayList<ProformaReceivableAgewiseBean> agewiseResultBean) {
		ProformaReceivableAgewiseResultBean resultBean = new ProformaReceivableAgewiseResultBean();
		String todayDate = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String createdBy = userDetails.getUserId();
		String actualDate = null;
		// String todayDate = formDate.format(new Date()); // option 2
		if (agewiseResultBean.size() > 0) {
			actualDate = agewiseResultBean.get(0).getFromDate();
			SimpleDateFormat formDate = new SimpleDateFormat("dd/mm/yyyy");
			SimpleDateFormat sdfDestination = new SimpleDateFormat("yyyy-mm-dd");
			// parse the date into another format
			Date date = null;
			try {
				date = formDate.parse(actualDate);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			// String todayDate = formDate.format(new Date());
			todayDate = sdfDestination.format(date); // option 2
		}
		List<ProformaReceivableAgewiseBean> newList = new ArrayList<>();
		Map<String, Object> dbmap = this.getAgeewiseReceivableMonthWise(actualDate);
		for (ProformaReceivableAgewiseBean agewiseBean : agewiseResultBean) {

			String x = agewiseBean.getCustomerCode() + '~' + agewiseBean.getCompanyCode();
			if (dbmap.containsKey(x)) {
				if ((double) dbmap.get(x) != agewiseBean.getForeCastingAmt()) {

					newList.add(agewiseBean);
					// true
				}
			} else {
				if (agewiseBean.getForeCastingAmt() != 0.0) {
					newList.add(agewiseBean);
				}
			}
		}

		try {
			for (ProformaReceivableAgewiseBean agewiseBean2 : newList) {
				System.out.println("Company Codes upload");
				System.out.println(agewiseBean2.getCompanyCode());
				int payerCount = jdbcTemplate.queryForObject(ProformaReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
						new Object[] { agewiseBean2.getCustomerCode(), agewiseBean2.getCompanyCode() }, Integer.class);
				// int payerCount =
				// jdbcTemplate.queryForObject(ProformaReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
				// new Object[]{ agewiseBean.getCustomerCode(),
				// agewiseBean.getCompanyCode()},Integer.class);

				// if (agewiseBean.getForeCastingAmt() > 0) {
				if (payerCount == 0) {
					if (agewiseBean2.getForeCastingAmt() > 0)
						jdbcTemplate.update(ProformaReceivableAgewiseQueryUtil.INSERT_RECEIVABLE_FORE_CASTING, agewiseBean2.getCustomerCode(), agewiseBean2.getCompanyCode(),
								agewiseBean2.getForeCastingAmt(), createdBy, todayDate, null, null);
				} else {
					jdbcTemplate.update(ProformaReceivableAgewiseQueryUtil.UPDATE_RECEIVABLE_FORE_CASTING, agewiseBean2.getForeCastingAmt(), createdBy, todayDate,
							agewiseBean2.getCustomerCode(), agewiseBean2.getCompanyCode());

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<ProformaReceivableAgewiseBean> getArAgewiseHdrForEntry(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();

		lReceivableAgewiseHdrList = getReceivableAgewiseHdrFormat3(objProformaReceivableAgewiseBean);
//
//		try {
//			String agentVendorCountry = "";
//
//			if (objProformaReceivableAgewiseBean.isAgent()) {
//
//				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objProformaReceivableAgewiseBean.getUserId());
//
//				for (Map<String, Object> row3 : rows5) {
//
//					if (row3.get("vendor_country_id") != null) {
//						agentVendorCountry = row3.get("vendor_country_id").toString();
//					}
//
//				}
//
//			}
//
//			if (objProformaReceivableAgewiseBean.getFromDate() != null) {
//
//				if (objProformaReceivableAgewiseBean.isAgent()) {
//					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//					String[] userPort = userDetails.getUserPortList();
//					String portList = "";
//					for (int i = 0; i < userPort.length; i++) {
//						portList += "'" + userPort[i] + "',";
//					}
//					if (portList != "") {
//						portList += "''";
//					}
//					System.out.println("Port List==>" + portList);
//
//					String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);
//
//					System.out.println("Port Company==>" + portCompany);
//
//					lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.PAYER_COUNTRY_ID = ? ",
//							new Object[] { objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
//									objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(),
//									objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCompanyCode(), portCompany },
//							new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
//
//				} else {
//
//					if (objProformaReceivableAgewiseBean.getPaymentCenter() != null && !objProformaReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
//						System.out.println("paymentcenter" + objProformaReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.payment_center_country = ? ",
//								new Object[] { objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCompanyCode(),
//										objProformaReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
//					} else {
//
//						System.out.println("paymentcenter else" + objProformaReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY,
//								new Object[] { objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCompanyCode() },
//								new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
//
//					}
//				}
//			}
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
//		}
		return lReceivableAgewiseHdrList;
	}
	
	@Override
	public List<ProformaReceivableAgewiseBean> getArAgewiseHdrForEntryProject(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		
		lReceivableAgewiseHdrList = getReceivableAgewiseHdrFormat3(objProformaReceivableAgewiseBean);

//		try {
//			String agentVendorCountry = "";
//
//			if (objProformaReceivableAgewiseBean.isAgent()) {
//
//				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objProformaReceivableAgewiseBean.getUserId());
//
//				for (Map<String, Object> row3 : rows5) {
//
//					if (row3.get("vendor_country_id") != null) {
//						agentVendorCountry = row3.get("vendor_country_id").toString();
//					}
//
//				}
//
//			}
//
//			if (objProformaReceivableAgewiseBean.getFromDate() != null) {
//
//				if (objProformaReceivableAgewiseBean.isAgent()) {
//					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//					String[] userPort = userDetails.getUserPortList();
//					String portList = "";
//					for (int i = 0; i < userPort.length; i++) {
//						portList += "'" + userPort[i] + "',";
//					}
//					if (portList != "") {
//						portList += "''";
//					}
//					System.out.println("Port List==>" + portList);
//
//					String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);
//
//					System.out.println("Port Company==>" + portCompany);
//
//					lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.PAYER_COUNTRY_ID = ? ",
//							new Object[] { objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
//									objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(),
//									objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCompanyCode(), portCompany },
//							new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
//
//				} else {
//
//					if (objProformaReceivableAgewiseBean.getPaymentCenter() != null && !objProformaReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
//						System.out.println("paymentcenter" + objProformaReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.payment_center_country = ? ",
//								new Object[] { objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCompanyCode(),
//										objProformaReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
//					} else {
//
//						System.out.println("paymentcenter else" + objProformaReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY,
//								new Object[] { objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(),
//										objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCompanyCode() },
//								new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
//
//					}
//				}
//			}
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
//		}
		return lReceivableAgewiseHdrList;
	}
	
	
	
	
	@Override
	public List<ProformaReceivableAgewiseBean> getReceivableAgewiseHdrFormat3(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		
	List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
	List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList1 = new ArrayList<>();

	try {
		// code added
		String agentVendorCountry = "";

		if (objProformaReceivableAgewiseBean.isAgent()) {

			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objProformaReceivableAgewiseBean.getUserId());

			for (Map<String, Object> row3 : rows5) {

				if (row3.get("vendor_country_id") != null) {
					agentVendorCountry = row3.get("vendor_country_id").toString();
				}

			}

		}
		// code enden

		if (objProformaReceivableAgewiseBean.getFromDate() != null) {
			if (objProformaReceivableAgewiseBean.isAgent()) {

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String[] userPort = userDetails.getUserPortList();
				String portList = "";
				for (int i = 0; i < userPort.length; i++) {
					portList += "'" + userPort[i] + "',";
				}
				if (portList != "") {
					portList += "''";
				}
				System.out.println("Port List==>" + portList);

				String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);

				System.out.println("Port Company==>" + portCompany);
				String isComapany = "COMPANYWISE";
				lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_EXPORT_FORMAT3 + "  where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
						
						new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getFromDate(),portCompany },
						
						/*new Object[] { objProformaReceivableAgewiseBean.getToDate(), objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getFromDate(),
								objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getCompanyCode(), portCompany },*/
						new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
			} else {

			
				if (objProformaReceivableAgewiseBean.getPaymentCenter() != null && !objProformaReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
					System.out.println("paymentcenter" + objProformaReceivableAgewiseBean.getPaymentCenter());
					String isComapany = "PAYMENTCENTERWISE";
					lReceivableAgewiseHdrList = jdbcTemplate.query(
							ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_EXPORT_FORMAT3 + " where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
							new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getFromDate(),
									objProformaReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
					System.out.println(lReceivableAgewiseHdrList);

				} else {
					String isComapany = "COMPANYWISE";
					System.out.println("paymentcenter else" + objProformaReceivableAgewiseBean.getPaymentCenter());
					lReceivableAgewiseHdrList = jdbcTemplate.query(ProformaReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_EXPORT_FORMAT3,
							new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getFromDate() },
							new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));

				}
			}

		}
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
	}
	return lReceivableAgewiseHdrList;
}
	@Override
	public List<ProformaReceivableAgewiseBean> getReceivableAgewiseHdrPayerAdrian(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			if (objProformaReceivableAgewiseBean.getCompanyCode() != null && objProformaReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				sDynamicQuery = ProformaReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_ADRIAN;
//				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
//						new Object[] { isComapany, objProformaReceivableAgewiseBean.getCompanyCode(), objProformaReceivableAgewiseBean.getCustomerCode(), objProformaReceivableAgewiseBean.getPayerCode(),
//								objProformaReceivableAgewiseBean.getFromDate(), objProformaReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
//								ProformaReceivableAgewiseBean.class));
				
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { objProformaReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ProformaReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				sDynamicQuery = ProformaReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_ADRIAN;
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] {objProformaReceivableAgewiseBean.getToDate() },
						new BeanPropertyRowMapper<>(ProformaReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
		

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}

}
