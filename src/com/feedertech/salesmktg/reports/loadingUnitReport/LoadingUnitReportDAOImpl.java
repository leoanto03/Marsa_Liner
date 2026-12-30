package com.feedertech.salesmktg.reports.loadingUnitReport;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqDAO;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.reports.loadingavgreport.LoadingAvgReportQueryUtill;

@Repository
public class LoadingUnitReportDAOImpl implements LoadingUnitReportDAO {
	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(BunkerReportCostingDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	CustomerRateReqDAO objCustomerRateReqDAO;

	public String convertNullString(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	@Override
	public Integer getCountBunkerConsumptionDetails(String vessel2, String voyageID, String fromDate, String toDate) {
		Integer count = 0;
		try {

			String dynamicQury = "", condition = " where 1=1 ";

			if (fromDate != null && !"".equalsIgnoreCase(fromDate)) {

				condition += " and r_sailing_dt :: date >= to_date('" + fromDate + "', 'DD/MM/YYYY')";
			}

			if (toDate != null && !"".equalsIgnoreCase(toDate)) {

				condition += " and r_sailing_dt :: date  <= to_date('" + toDate + "', 'DD/MM/YYYY')";
			}

			dynamicQury = LoadingUnitReportQueryUtil.GET_COUNT + condition;
			count = jdbcTemplate.queryForObject(dynamicQury, Integer.class, vessel2, voyageID);

		} catch (DataAccessException e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPreviousVoyage", e);
		}
		return count;
	}

	@Override
	public List<Map<String, Object>> getBunkerConsumptionDetails(String vessel2, String voyageID, String fromDate,
			String toDate) {
		List<Map<String, Object>> rows1 = null;
		try {

			String dynamicQury = "", condition = " where 1=1 ";

			if (fromDate != null && !"".equalsIgnoreCase(fromDate)) {

				condition += " and r_sailing_dt :: date >= to_date('" + fromDate + "', 'DD/MM/YYYY')";
			}

			if (toDate != null && !"".equalsIgnoreCase(toDate)) {

				condition += " and r_sailing_dt :: date  <= to_date('" + toDate + "', 'DD/MM/YYYY')";
			}

			dynamicQury = LoadingUnitReportQueryUtil.GET_DATA + condition;

			rows1 = jdbcTemplate.queryForList(dynamicQury, new Object[] { vessel2, voyageID });

		} catch (DataAccessException e) {
			e.printStackTrace();
			// LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}

	@Override
	public LoadingUnitReportResultBean getSearchList(LoadingUnitReportBean objBean) {
		// TODO Auto-generated method stub
		LoadingUnitReportResultBean rBean = new LoadingUnitReportResultBean();
		List<LoadingUnitReportBean> objList = new ArrayList<LoadingUnitReportBean>();
		String pol = "";
		String pod = "";
		String[] pollist = null;
		String[] podlist = null;
		try {

			String[] vessel = objBean.getVoyageNo().split("-");

			if (objBean.getPol() != null && !"".equalsIgnoreCase(objBean.getPol())) {
				pollist = objBean.getPol().split("-");
				pol = pollist[1];
			}

			if (objBean.getPod() != null && !"".equalsIgnoreCase(objBean.getPod())) {
				podlist = objBean.getPod().split("-");
				pod = podlist[1];
			}

			objList = jdbcTemplate.query(LoadingUnitReportQueryUtil.GET_Search_List,
					new Object[] { vessel[0], objBean.getVoyageNo(), pol, pod },
					new BeanPropertyRowMapper<>(LoadingUnitReportBean.class));

			if (objList.size() > 0) {
				rBean.setSuccess(true);
				rBean.setRowList(objList);
			} else {
				rBean.setSuccess(false);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	@Transactional
	public LoadingUnitReportResultBean approveRR(String rrno) {
		// TODO Auto-generated method stub
		int accept = 0;
		ArrayList charges = new ArrayList();
		LoadingUnitReportResultBean rbean = new LoadingUnitReportResultBean();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			QuotationBean approvedbean = new QuotationBean();

			String custResponse = "ACCEPTED";
			String customer = "";

			try {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			} catch (Exception userex) {
				customer = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			}

			if (customer.equals("anonymousUser")) {
				jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { custResponse, rrno });
				jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_ALL_PORT_PAIR_RESPONSE,
						new Object[] { custResponse, rrno });

			} else {
				jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { custResponse, rrno });
				jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_ALL_PORT_PAIR_RESPONSE,
						new Object[] { custResponse, rrno });

			}

			List<QuotationBean> list = objCustomerRateReqDAO.getQuotationSummary(rrno);

			for (QuotationBean bean : list) {

				approvedbean = bean;
				approvedbean.setOldQuotationNo(rrno);

				for (int i = 0; i < bean.getCharges().size(); i++) {

					QuotationBean chargedetails = (QuotationBean) bean.getCharges().get(i);

					for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {

						QuotationBean details = (QuotationBean) chargedetails.getChargesDetails().get(c);

						if (checkData(details.getReqStatus()).equalsIgnoreCase(custResponse)) {

							if (checkData(details.getCreateNewQuot()).isEmpty()) {
								ObjectMapper m = new ObjectMapper();
								Map<String, Object> props = m.convertValue(details, Map.class);
								charges.add(props);
								accept++;
							}
						}
					}
				}
			}

			if (accept > 0) {

//				if (lQuotationBean.getReqStatus().equals("A")) {
				HashMap chargesDetails = new HashMap();
				chargesDetails.put("chargesDetails", charges);
				ArrayList charg = new ArrayList();
				charg.add(chargesDetails);
				approvedbean.setCharges(charg);

				LocalDateTime now = LocalDateTime.now();
				System.out.println("Current Date and Time: " + now);

				// If you want a custom format:
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
				String formattedDateTime = now.format(formatter);
				System.out.println("Formatted: " + formattedDateTime);

				approvedbean.setCustomerapprovedate(formattedDateTime);

				List<QuotationBean> resultlist = objCustomerRateReqDAO.saveQuotationHeader(approvedbean);
				rbean.setGeneratedQuote(resultlist.get(0).getQuotationNo());

				if (!rbean.getGeneratedQuote().equalsIgnoreCase("")) {
					rbean.setSuccess(true);
					rbean.setMessage("Approved and Quotation Generated Successfully - " + rbean.getGeneratedQuote());
				} else {
					rbean.setSuccess(false);
					rbean.setMessage("Error while generating the Quotation");
				}

//				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public LoadingUnitReportResultBean rejectRR(String rrno) {
		// TODO Auto-generated method stub
		LoadingUnitReportResultBean rbean = new LoadingUnitReportResultBean();
		int value = 0;

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String custResponse = "REJECTED";
			String customer = "";

			try {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			} catch (Exception userex) {
				customer = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			}

			if (customer.equals("anonymousUser")) {
				value = jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE,
						new Object[] { custResponse, rrno });
				value = jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_ALL_PORT_PAIR_RESPONSE,
						new Object[] { custResponse, rrno });

			} else {

				value = jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE,
						new Object[] { custResponse, rrno });
				value = jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_ALL_PORT_PAIR_RESPONSE,
						new Object[] { custResponse, rrno });

			}

			if (value > 0) {
				rbean.setSuccess(true);
				rbean.setMessage("Rate Request Rejected Successfully - " + rrno);
			} else {
				rbean.setSuccess(false);
				rbean.setMessage("Error while Rejecting the Rate Request");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}

	@Override
	public String uploadFile(List<LoadingUnitReportBean> summaryList, StringBuffer sb) {
		// TODO Auto-generated method stub
		String msg = "";
		int value = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			msg += sb.toString() + "\r\n";

			for (LoadingUnitReportBean bean : summaryList) {
				LoadingUnitReportResultBean rBean = new LoadingUnitReportResultBean();

				if (bean.getStatus().equalsIgnoreCase("A")) {

					rBean = approveRR(bean.getRaterequestno());
					msg += rBean.getMessage() + "\r\n";
					bean.setGeneratedQuote(rBean.getGeneratedQuote());
					bean.setStatus("ACCEPTED");

					// Insert into Reference Table for this Module

					value = jdbcTemplate.update(LoadingUnitReportQueryUtil.INSERT_REF_TABLE_APPROVE,
							new Object[] { bean.getVoyageNo(), bean.getPol(), bean.getPod(), bean.getFpod(),
									bean.getMlo(), bean.getBookdtlid(), bean.getM20(), bean.getM40(), bean.getM45(),
									bean.getD20(), bean.getD40(), bean.getD45(), bean.getR20(), bean.getR40(),
									bean.getTeus(), bean.getWeight(), bean.getRaterequestno(), bean.getOfmtwenty(),
									bean.getOfmforty(), bean.getOfdtwenty(), bean.getOfdforty(), bean.getRemarks(),
									bean.getStatus(), bean.getGeneratedQuote(), userDetails.getUserId() });

				} else if (bean.getStatus().equalsIgnoreCase("R")) {

					rBean = rejectRR(bean.getRaterequestno());
					msg += rBean.getMessage() + "\r\n";
					bean.setStatus("REJECTED");
					// Insert into Reference Table for this Module

					value = jdbcTemplate.update(LoadingUnitReportQueryUtil.INSERT_REF_TABLE_REJECT,
							new Object[] { bean.getVoyageNo(), bean.getPol(), bean.getPod(), bean.getFpod(),
									bean.getMlo(), bean.getBookdtlid(), bean.getM20(), bean.getM40(), bean.getM45(),
									bean.getD20(), bean.getD40(), bean.getD45(), bean.getR20(), bean.getR40(),
									bean.getTeus(), bean.getWeight(), bean.getRaterequestno(), bean.getOfmtwenty(),
									bean.getOfmforty(), bean.getOfdtwenty(), bean.getOfdforty(), bean.getRemarks(),
									bean.getStatus(), userDetails.getUserId() });

				} else {

					int count = 0;
					
					count = jdbcTemplate.queryForObject(LoadingUnitReportQueryUtil.getUpdateCount,
							new Object[] { bean.getRaterequestno() }, Integer.class);

					if (count < 3) {

						bean.setStatus("UPDATE-"+(count+1));
						
						int updataecount = 0;

						updataecount = jdbcTemplate.update(LoadingUnitReportQueryUtil.UPDATE_CUST_RATE_REQ_OF_CHARGES,
								new Object[] { bean.getOfmtwenty(), bean.getOfmforty(), bean.getOfdtwenty(),
										bean.getOfdforty(), bean.getRaterequestno(),
										bean.getRaterequestno(), bean.getPol(), bean.getPod() });
						
						if (updataecount > 0) {
							
						jdbcTemplate.update(LoadingUnitReportQueryUtil.UPDATE_CUST_RATE_REQ_REMARKS,
								new Object[] { bean.getRemarks(), bean.getRaterequestno(), bean.getPol(), bean.getPod()});
						
						} else { 
							
							// Based on Port ISO
							
							updataecount = jdbcTemplate.update(LoadingUnitReportQueryUtil.UPDATE_CUST_RATE_REQ_OF_CHARGES_ISO,
									new Object[] { bean.getOfmtwenty(), bean.getOfmforty(), bean.getOfdtwenty(),
											bean.getOfdforty(), bean.getRaterequestno(),
											bean.getRaterequestno(), bean.getPol(), bean.getPod() });
							
							jdbcTemplate.update(LoadingUnitReportQueryUtil.UPDATE_CUST_RATE_REQ_REMARKS_ISO,
									new Object[] { bean.getRemarks(), bean.getRaterequestno(), bean.getPol(), bean.getPod()});
							
						}
						
						value = jdbcTemplate.update(LoadingUnitReportQueryUtil.INSERT_REF_TABLE_UPDATE_1,
								new Object[] { bean.getVoyageNo(), bean.getPol(), bean.getPod(), bean.getFpod(),
										bean.getMlo(), bean.getBookdtlid(), bean.getM20(), bean.getM40(), bean.getM45(),
										bean.getD20(), bean.getD40(), bean.getD45(), bean.getR20(), bean.getR40(),
										bean.getTeus(), bean.getWeight(), bean.getRaterequestno(), bean.getOfmtwenty(),
										bean.getOfmforty(), bean.getOfdtwenty(), bean.getOfdforty(), bean.getRemarks(),
										bean.getStatus(), count+1, userDetails.getUserId(), userDetails.getUserId() });

					} 
				}
				
				value += value;

			}
			
			if(summaryList.size() == value) {
				msg += " uploaded successfully!";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return msg;
	}
}