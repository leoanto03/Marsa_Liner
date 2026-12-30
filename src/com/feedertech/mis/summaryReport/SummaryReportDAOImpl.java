package com.feedertech.mis.summaryReport;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

@Repository
public class SummaryReportDAOImpl implements SummaryReportDAO{
	


	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Override
	public List<SelectivityBean> getVesselList(SummaryReportBean summaryBean) {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(SummaryReportQueryUtil.GET_VESSEL_LIST,
					new Object[] { summaryBean.getFormCode(), summaryBean.getUserId() }, new BeanPropertyRowMapper<>(
							SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}

	@Override
	public List<SelectivityBean> getVoyageList(SummaryReportBean summaryBean) {
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(SummaryReportQueryUtil.GET_VOYAGE_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return voyageList;
	}

	
	@Override
	public List<SelectivityBean> getServiceList(SummaryReportBean summaryBean) {
		List<SelectivityBean> serviceList = new ArrayList<>();
		try {
			serviceList = jdbcTemplate.query(SummaryReportQueryUtil.GET_SERVICE_LIST, new Object[] { summaryBean.getCompanyCode() },
					new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public SummaryReportResultBean getMainReport(SummaryReportBean summaryBean) {
		SummaryReportResultBean resultBean=new SummaryReportResultBean();
		List<SummaryReportBean> mainReportExpenses = new ArrayList<>();
		List<SummaryReportBean> mainReportIncome = new ArrayList<>();
		double IsumOfCredit=0;double IsumOfDebit=0;double IsumOfTotal=0;
		double EsumOfCredit=0;double EsumOfDebit=0;double EsumOfTotal=0;
		DecimalFormat df = new DecimalFormat("#.##"); 

		try {
			mainReportExpenses = jdbcTemplate.query(SummaryReportQueryUtil.GET_MAIN_REPORT_EXPENSES(summaryBean),
					new BeanPropertyRowMapper<>(SummaryReportBean.class));
			for(SummaryReportBean bean : mainReportExpenses){
				if(bean.getUsdCredit()!=null)
					EsumOfCredit+=bean.getUsdCredit();
				if(bean.getUsdDebit()!=null)
					EsumOfDebit+=bean.getUsdDebit();
				if(bean.getTotal()!=null)
					EsumOfTotal+=bean.getTotal();
			}
			mainReportIncome = jdbcTemplate.query(SummaryReportQueryUtil.GET_MAIN_REPORT_INCOME(summaryBean),
					new BeanPropertyRowMapper<>(SummaryReportBean.class));
			for(SummaryReportBean bean : mainReportIncome){
				if(bean.getUsdCredit()!=null)
					IsumOfCredit+=bean.getUsdCredit();
				if(bean.getUsdDebit()!=null)
					IsumOfDebit+=bean.getUsdDebit();
				if(bean.getTotal()!=null)
					IsumOfTotal+=bean.getTotal();
			}
			
			resultBean.setMainReportExpenses(mainReportExpenses);
			resultBean.setMainReportIncome(mainReportIncome);
			resultBean.setIsumOfCredit(Double.valueOf(df.format(IsumOfCredit)));
			resultBean.setIsumOfDebit(Double.valueOf(df.format(IsumOfDebit)));
			resultBean.setIsumOfTotal(Double.valueOf(df.format(IsumOfTotal)));
			resultBean.setEsumOfCredit(Double.valueOf(df.format(EsumOfCredit)));
			resultBean.setEsumOfDebit(Double.valueOf(df.format(EsumOfDebit)));
			resultBean.setEsumOfTotal(Double.valueOf(df.format(EsumOfTotal)));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	@Override
	public List<SelectivityBean> getCompanyList(SummaryReportBean summaryBean) {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(SummaryReportQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}


}
