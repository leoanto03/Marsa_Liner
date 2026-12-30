package com.feedertech.finance.tax.vatreturn;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;

@Repository
public class VatReturnDAOImpl implements VatReturnDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VatReturnDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Override
	public VatReturnResultBean vatReturnPDFExport(String fromDate,String toDate) {
		
		VatReturnResultBean vatReturnResultBean =new VatReturnResultBean();
		
		return vatReturnResultBean;
	}


	@Override
	public VatReturnBean getVATAmountDetails(VatReturnBean vatReturnBean) {
		
		VatReturnBean returnBean = new VatReturnBean();
		
		if(vatReturnBean.getMonth() == null){
			vatReturnBean.setMonth("");
		}
		if(vatReturnBean.getFromDate() == null){
			vatReturnBean.setFromDate("");
		}
		if(vatReturnBean.getToDate() == null){
			vatReturnBean.setToDate("");
		}
		
		//VAT Sales other Outputs - Amount AED
		String stdRatedSuppilersAbuDhabiAED = "";
		String stdRatedSuppilersDubaiAED = "";
		String stdRatedSuppilersSharjahAED = "";
		String stdRatedSuppilersAjmanAED = "";
		String stdRatedSuppilersUmmAlQuwainAED = "";
		String stdRatedSuppilersFujairahAED = "";
		String stdRatedSuppilersOthersAED = "";
		String stdReverseChargeAED = "";
		String stdZeroChargeAED = "";
		String stdOutChargeAED ="";
		String supplierZeroAED ="";
		Double stdAEDamountTotal= 0.0;

		
		//VAT Sales other Outputs - VAT Amount
		String stdRatedSuppilersAbuDhabiVatAmount = "";
		String stdRatedSuppilersDubaiVatAmount = "";
		String stdRatedSuppilersSharjahVatAmount = "";
		String stdRatedSuppilersAjmanVatAmount = "";
		String stdRatedSuppilersUmmAlQuwainVatAmount = "";
		String stdRatedSuppilersFujairahVatAmount = "";
		String stdRatedSuppilersOthersVatAmount = "";
		String stdReverseChargeVatAmount = "";
		String stdZeroChargeVatAmount = "";
		String stdOutVatAmount = "";
		String supplierZeroVatAmount ="";
		Double stdVATamountTotal= 0.0;

		//VAT Expenses - Amount AED
		String stdRatedExpensesAED = "";
		String supplierReverseChargeProAED = "";
		Double stdExpensesAEDTotal= 0.0;
		
		//VAT Expenses - VAT Amount
		String stdRatedExpensesVatAmount = "";
		String supplierReverseChargeProVatAmount = "";
		String dynamicQuery ="";
		Double stdExpensesVATTotal= 0.0;
		
		returnBean.setType(vatReturnBean.getType());
		returnBean.setFromDate(vatReturnBean.getFromDate());
		returnBean.setMonth(vatReturnBean.getMonth());
		returnBean.setYear(vatReturnBean.getYear());
		returnBean.setToDate(vatReturnBean.getToDate());
		
		if(vatReturnBean.getType() == 1){
			
			dynamicQuery = " and to_char(invoice_dt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
			
		}else{
			
			dynamicQuery = " and invoice_dt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') ";
		}
		
		//VAT Sales other Outputs - Amount AED	
		stdRatedSuppilersAbuDhabiAED =   jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_AED_AMOUNT + dynamicQuery,new Object []{"AEKHL"},String.class);
		returnBean.setStdRatedSuppilersAbuDhabiAED(stdRatedSuppilersAbuDhabiAED);
		
		stdRatedSuppilersDubaiAED   =jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_AED_AMOUNT_DUBAI + dynamicQuery,String.class);
		returnBean.setStdRatedSuppilersDubaiAED(stdRatedSuppilersDubaiAED);
		
		stdRatedSuppilersSharjahAED =   jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_AED_AMOUNT + dynamicQuery,new Object []{"AESHJ"},String.class);
		returnBean.setStdRatedSuppilersSharjahAED(stdRatedSuppilersSharjahAED);
		
		stdRatedSuppilersAjmanAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_AED_AMOUNT+dynamicQuery,new Object []{"AEAJM"},String.class);
		returnBean.setStdRatedSuppilersAjmanAED(stdRatedSuppilersAjmanAED);
		
		stdRatedSuppilersUmmAlQuwainAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_AED_AMOUNT+dynamicQuery,new Object []{"AEQIW"},String.class);
		returnBean.setStdRatedSuppilersUmmAlQuwainAED(stdRatedSuppilersUmmAlQuwainAED);
		
	    stdRatedSuppilersFujairahAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_AED_AMOUNT+dynamicQuery,new Object []{"AEFUJ"},String.class);
	    returnBean.setStdRatedSuppilersFujairahAED(stdRatedSuppilersFujairahAED);
	    
	    stdRatedSuppilersOthersAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_AED_AMOUNT_PORT_NULL+dynamicQuery,String.class);
	    returnBean.setStdRatedSuppilersOthresAED(stdRatedSuppilersOthersAED);
	    
	    stdReverseChargeAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_RC_AED_AMOUNT +dynamicQuery,String.class);
	    stdReverseChargeAED = "0";
		returnBean.setStdReverseChargeAED(stdReverseChargeAED);
	 			
		stdZeroChargeAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_ZR_AED_AMOUNT +dynamicQuery,String.class);
	    returnBean.setStdZeroChargeAED(stdZeroChargeAED);
	    
	    stdOutChargeAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_OS_AED_AMOUNT +dynamicQuery,String.class);
	    returnBean.setStdOutAED(stdOutChargeAED);
		
	   //Others is not added here - row 1h shows 0.00 and those rows (port is null) are already inside the 1b Dubai figure
	   stdAEDamountTotal = stringNullCkeck(stdRatedSuppilersAbuDhabiAED) +  stringNullCkeck(stdRatedSuppilersDubaiAED) +  stringNullCkeck(stdRatedSuppilersSharjahAED) + stringNullCkeck(stdRatedSuppilersAjmanAED) + stringNullCkeck(stdRatedSuppilersUmmAlQuwainAED) + stringNullCkeck(stdRatedSuppilersFujairahAED) 
	    		+ stringNullCkeck(stdReverseChargeAED) + stringNullCkeck(stdZeroChargeAED) + stringNullCkeck(stdOutChargeAED);
	 		   
	    returnBean.setStdAEDamountTotal(stdAEDamountTotal);
	    
		//VAT Sales other Outputs - VAT Amount
	    stdRatedSuppilersAbuDhabiVatAmount =   jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_VAT_AMOUNT +dynamicQuery ,new Object []{"AEKHL"},String.class);
		returnBean.setStdRatedSuppilersAbuDhabiVatAmount(stdRatedSuppilersAbuDhabiVatAmount);
		
	    stdRatedSuppilersDubaiVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_DUBAI_VAT_AMOUNT + dynamicQuery,String.class);
	    returnBean.setStdRatedSuppilersDubaiVatAmount(stdRatedSuppilersDubaiVatAmount);
	    
	    stdRatedSuppilersSharjahVatAmount =   jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_VAT_AMOUNT+dynamicQuery,new Object []{"AESHJ"},String.class);
		returnBean.setStdRatedSuppilersSharjahVatAmount(stdRatedSuppilersSharjahVatAmount);
		
		stdRatedSuppilersAjmanVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_VAT_AMOUNT+dynamicQuery,new Object []{"AEAJM"},String.class);
		returnBean.setStdRatedSuppilersAjmanVatAmount(stdRatedSuppilersAjmanVatAmount);
		
		stdRatedSuppilersUmmAlQuwainVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_VAT_AMOUNT+dynamicQuery,new Object []{"AEQIW"},String.class);
		returnBean.setStdRatedSuppilersUmmAlQuwainVatAmount(stdRatedSuppilersUmmAlQuwainVatAmount);
		
		stdRatedSuppilersFujairahVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_VAT_AMOUNT+dynamicQuery,new Object []{"AEFUJ"},String.class);
	    returnBean.setStdRatedSuppilersFujairahVatAmount(stdRatedSuppilersFujairahVatAmount);
	    
	    stdRatedSuppilersOthersVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_VAT_AMOUNT_PORT_NULL+dynamicQuery,String.class);
	    returnBean.setStdRatedSuppilersOthersVatAmount(stdRatedSuppilersOthersVatAmount);
	    
	    stdReverseChargeVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_RC_VAT_AMOUNT +dynamicQuery,String.class);
	    stdReverseChargeVatAmount ="0";
		returnBean.setStdReverseChargeVatAmount(stdReverseChargeVatAmount);
		
		stdZeroChargeVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_ZR_VAT_AMOUNT +dynamicQuery,String.class);
	    returnBean.setStdZeroChargeVatAmount(stdZeroChargeVatAmount);
	    
	    stdOutVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_OS_VAT_AMOUNT +dynamicQuery,String.class);
	    returnBean.setStdOutVatAmount(stdOutVatAmount);
	    
	
	    //Others is not added here - row 1h shows 0.00 and those rows (port is null) are already inside the 1b Dubai figure
	    stdVATamountTotal = stringNullCkeck(stdRatedSuppilersAbuDhabiVatAmount) +   stringNullCkeck(stdRatedSuppilersDubaiVatAmount) + stringNullCkeck(stdRatedSuppilersSharjahVatAmount) + stringNullCkeck(stdRatedSuppilersAjmanVatAmount) + stringNullCkeck(stdRatedSuppilersUmmAlQuwainVatAmount) + stringNullCkeck(stdRatedSuppilersFujairahVatAmount) 
	    		+ stringNullCkeck(stdReverseChargeVatAmount) + stringNullCkeck(stdZeroChargeVatAmount) + stringNullCkeck(stdOutVatAmount);
	    returnBean.setStdVATamountTotal(stdVATamountTotal);

		
	    
		//VAT Expenses - Amount AED
	    
	     stdRatedExpensesAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_EXPENSE_AED_AMOUNT +dynamicQuery,String.class);
	     returnBean.setStdRatedExpensesAED(stdRatedExpensesAED);
	     
	     supplierReverseChargeProAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_RC_EXPENSE_AED_AMOUNT +dynamicQuery,String.class);
	     supplierReverseChargeProAED ="0";
	     returnBean.setSupplierReverseChargeProAED(supplierReverseChargeProAED);
	     
	     supplierZeroAED = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_RC_EXPENSE_AED_AMOUNT +dynamicQuery,String.class);
	     returnBean.setSupplierZreoRateAED(supplierZeroAED);
	     
	     stdExpensesAEDTotal = stringNullCkeck(stdRatedExpensesAED) +  stringNullCkeck(supplierReverseChargeProAED) +  stringNullCkeck(supplierZeroAED);
	     returnBean.setStdExpensesAEDTotal(stdExpensesAEDTotal);
	     
	     
		//VAT Expenses - VAT Amount
	     stdRatedExpensesVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_STANDARD_EXPENSE_VAT_AMOUNT +dynamicQuery,String.class);
	     returnBean.setStdRatedExpensesVatAmount(stdRatedExpensesVatAmount);
	     
	     supplierReverseChargeProVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_RC_EXPENSE_VAT_AMOUNT +dynamicQuery,String.class);
	     supplierReverseChargeProVatAmount ="0";
	     returnBean.setSupplierReverseChargeProVatAmount(supplierReverseChargeProVatAmount);
	     
	     
	     supplierZeroVatAmount = jdbcTemplate.queryForObject(VatReturnQueryUtil.GET_RC_EXPENSE_VAT_AMOUNT +dynamicQuery,String.class);
	     returnBean.setSupplierZreoRateVatAmount(supplierZeroVatAmount);
	     
	     stdExpensesVATTotal = stringNullCkeck(stdRatedExpensesVatAmount) +  stringNullCkeck(supplierReverseChargeProVatAmount) +  stringNullCkeck(supplierZeroVatAmount);
	     returnBean.setStdExpensesVATTotal(stdExpensesVATTotal);
		

		return returnBean;
		
	}
	
	
	public Double stringNullCkeck(String value)
	{
		Double returnValue = 0.0;
		if(value == null)
		{
			returnValue = 0.0;
		}
		else
		{
			returnValue=Double.parseDouble(value);
			
		}
		return returnValue;
	}


	@Override
	public List<SelectivityBean> getYearList() {
		List<SelectivityBean> vogayeList = new ArrayList<>();
		try {
			
			vogayeList = jdbcTemplate.query(VatReturnQueryUtil.getYearList, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		

		return vogayeList;
	}


	@Override
	public ArrayList<VatReturnBean> getSRAmount(VatReturnBean vatReturnBean, String param) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(invoice_dt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
				
			}else{
				
				dynamicQuery = " and invoice_dt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') ";
			}
			
			if(!param.equalsIgnoreCase("OTHERS"))
				list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_SR_AMOUNT_DTLS + dynamicQuery,new Object[]{param},new BeanPropertyRowMapper<>(VatReturnBean.class));
			else
				list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_SR_AMOUNT_DTLS_NO_PORT + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}


	@Override
	public ArrayList<VatReturnBean> getSRAmountJEA(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " where to_char(invoice_dt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
				
			}else{
				
				dynamicQuery = " where invoice_dt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_SR_AMOUNT_DTLS_JEA + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}


	@Override
	public ArrayList<VatReturnBean> getRCAmount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(invoice_dt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
				
			}else{
				
				dynamicQuery = " and invoice_dt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_RC_AMOUNT_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}


	@Override
	public ArrayList<VatReturnBean> getZRAmount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(invoice_dt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
				
			}else{
				
				dynamicQuery = " and invoice_dt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_ZR_AMOUNT_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}


	@Override
	public ArrayList<VatReturnBean> getOSAmount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(invoice_dt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
				
			}else{
				
				dynamicQuery = " and invoice_dt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_OS_AMOUNT_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}
	
	@Override
	public ArrayList<VatReturnBean> getSST0Amount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(invoice_dt1:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt1:: date, 'YYYY') IN ("+vatReturnBean.getYear()+") and si_company_code='"+vatReturnBean.getCompany()+"'";
				
			}else{
				
				dynamicQuery = " and invoice_dt1::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') and si_company_code='"+vatReturnBean.getCompany()+"' ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_SST0_AMOUNT_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}
	
	@Override
	public ArrayList<VatReturnBean> getSST6Amount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(invoice_dt1:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(invoice_dt1:: date, 'YYYY') IN ("+vatReturnBean.getYear()+") and si_company_code='"+vatReturnBean.getCompany()+"'";
				
			}else{
				
				dynamicQuery = " and invoice_dt1::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') and si_company_code='"+vatReturnBean.getCompany()+"' ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_SST6_AMOUNT_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}
	
	
	@Override
	public ArrayList<VatReturnBean> getSRExpAmount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(transactionDt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(transactionDt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+") ";
				
			}else{
				
				dynamicQuery = " and transactionDt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy') ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_SR_EXPENSE_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}


	@Override
	public ArrayList<VatReturnBean> getRCExpAmount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(transactionDt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(transactionDt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
				
			}else{
				
				dynamicQuery = " and transactionDt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy')  ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_RC_EXPENSE_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}
	

	@Override
	public ArrayList<VatReturnBean> getZRExpAmount(VatReturnBean vatReturnBean) {
		
		List<VatReturnBean> list1 = new ArrayList<>();
		
		try{
			
		
			if(vatReturnBean.getMonth() == null){
				vatReturnBean.setMonth("");
			}
			if(vatReturnBean.getFromDate() == null){
				vatReturnBean.setFromDate("");
			}
			if(vatReturnBean.getToDate() == null){
				vatReturnBean.setToDate("");
			}
			
			
			String dynamicQuery ="";
			
			if(vatReturnBean.getType() == 1){
				
				dynamicQuery = " and to_char(transactionDt:: date, 'MM') IN ("+vatReturnBean.getMonth()+") and to_char(transactionDt:: date, 'YYYY') IN ("+vatReturnBean.getYear()+")";
				
			}else{
				
				dynamicQuery = " and transactionDt::date between to_date('"+vatReturnBean.getFromDate()+"','dd/mm/yyyy') and to_date('"+vatReturnBean.getToDate()+"','dd/mm/yyy')  ";
			}
			
			list1 =  jdbcTemplate.query(VatReturnQueryUtil.GET_RC_EXPENSE_DTLS + dynamicQuery,new BeanPropertyRowMapper<>(VatReturnBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}	

		return (ArrayList<VatReturnBean>) list1;
		
	}
	
	    public String generateDocNo(String monthYear) {

	        // Extract year from "022026" → "2026"
	        String year   = monthYear.substring(2, 6);
	        String prefix = "VATR-" + year + "-";

	        // Find highest existing sequence for this year
	        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(doc_no, LENGTH(?) + 1) AS INTEGER)), 0) "
	                   + "FROM vat_hdr "
	                   + "WHERE doc_no LIKE ?";

	        int maxSeq = jdbcTemplate.queryForObject(
	                sql,
	                new Object[]{ prefix, prefix + "%" },
	                Integer.class
	        );

	        // Pad to 3 digits:  1 → "001"
	        return prefix + String.format("%03d", maxSeq + 1);
	    }


	    @Transactional
	    public String finalizeVatReturn(VatReturnBean bean) {

	        // 1. Generate doc number
	        String docNo = generateDocNo(bean.getMonthYear());

	        // 2. Insert VAT_HDR
	        insertVatHdr(docNo, bean);

	        // 3. Build all detail rows and batch insert
	        List<VatDetailBean> details = buildDetailRows(docNo, bean);
	        insertVatDetails(details);

	        return docNo;
	    }

	    // ──────────────────────────────────────────────────────────
	    //  INSERT VAT_HDR
	    // ──────────────────────────────────────────────────────────
	    private void insertVatHdr(String docNo, VatReturnBean bean) {

	        String sql = "INSERT INTO vat_hdr "
	                   + "(doc_no, company_code, month_year, output_vat, input_vat, "
	                   + " net_payable, payment_voucher, finalized_by, finalized_on, status) "
	                   + "VALUES (?, ?, ?, ?, ?, ?, NULL, ?, NOW(), 'ACTIVE')";

	        jdbcTemplate.update(sql,
	                docNo,
	                bean.getCompanyCode(),
	                bean.getMonthYear(),
	                bean.getStdVATamountTotal(),    // output_vat
	                bean.getStdExpensesVATTotal(),  // input_vat
	                parseBD(bean.getNetPayable()),           // net_payable
	                bean.getFinalizedBy()                    // finalized_by
	        );
	    }

	    // ──────────────────────────────────────────────────────────
	    //  INSERT VAT_DETAILS  (batch via JdbcTemplate)
	    // ──────────────────────────────────────────────────────────
	    private void insertVatDetails(final List<VatDetailBean> details) {

	        String sql = "INSERT INTO vat_details "
	                   + "(doc_no, section, row_ref, description, amount_aed, vat_amount, adjustment) "
	                   + "VALUES (?, ?, ?, ?, ?, ?, 0)";

	        jdbcTemplate.batchUpdate(sql, new BatchPreparedStatementSetter() {

	            @Override
	            public void setValues(PreparedStatement ps, int i) throws SQLException {
	                VatDetailBean d = details.get(i);
	                ps.setString    (1, d.getDocNo());
	                ps.setString    (2, d.getSection());
	                ps.setString    (3, d.getRowRef());
	                ps.setString    (4, d.getDescription());
	                ps.setBigDecimal(5, d.getAmountAed());
	                ps.setBigDecimal(6, d.getVatAmount());
	            }

	            @Override
	            public int getBatchSize() {
	                return details.size();
	            }
	        });
	    }

	    // ──────────────────────────────────────────────────────────
	    //  BUILD ALL DETAIL ROWS  (matches every UI row)
	    // ──────────────────────────────────────────────────────────
	    private List<VatDetailBean> buildDetailRows(String docNo, VatReturnBean b) {

	        List<VatDetailBean> list = new ArrayList<>();

	        // ── OUTPUT section ──────────────────────────────────
	        list.add(row(docNo, "OUTPUT", "1a", "Standard Supply - Abu Dhabi",
	                b.getStdRatedSuppilersAbuDhabiAED(),
	                b.getStdRatedSuppilersAbuDhabiVatAmount()));

	        list.add(row(docNo, "OUTPUT", "1b", "Standard Supply - Dubai",
	                b.getStdRatedSuppilersDubaiAED(),
	                b.getStdRatedSuppilersDubaiVatAmount()));

	        list.add(row(docNo, "OUTPUT", "1c", "Standard Supply - Sharjah",
	                b.getStdRatedSuppilersSharjahAED(),
	                b.getStdRatedSuppilersSharjahVatAmount()));

	        list.add(row(docNo, "OUTPUT", "1d", "Standard Supply - Ajman",
	                b.getStdRatedSuppilersAjmanAED(),
	                b.getStdRatedSuppilersAjmanVatAmount()));

	        list.add(row(docNo, "OUTPUT", "1e", "Standard Supply - U A Q",
	                b.getStdRatedSuppilersUmmAlQuwainAED(),
	                b.getStdRatedSuppilersUmmAlQuwainVatAmount()));

	        list.add(row(docNo, "OUTPUT", "1f", "Standard Supply - R A K",
	                "0", "0"));

	        list.add(row(docNo, "OUTPUT", "1g", "Standard Supply - Fujairah",
	                b.getStdRatedSuppilersFujairahAED(),
	                b.getStdRatedSuppilersFujairahVatAmount()));

	        list.add(row(docNo, "OUTPUT", "1h", "Standard Supply - Others",
	                b.getStdRatedSuppilersOthresAED(),
	                b.getStdRatedSuppilersOthersVatAmount()));

	        list.add(row(docNo, "OUTPUT", "2", "RCM Supplies",
	                b.getStdReverseChargeAED(),
	                b.getStdReverseChargeVatAmount()));

	        list.add(row(docNo, "OUTPUT", "3", "Zero Rated Supplies",
	                b.getStdZeroChargeAED(),
	                b.getStdZeroChargeVatAmount()));

	        list.add(row(docNo, "OUTPUT", "4", "Supplies to and in other GCC",
	                b.getStdOutAED(),
	                b.getStdOutVatAmount()));

	        list.add(row(docNo, "OUTPUT", "5",  "Exempt Supplies",        "0", "0"));
	        list.add(row(docNo, "OUTPUT", "6",  "Import VAT",             "0", "0"));
	        list.add(row(docNo, "OUTPUT", "7",  "Amendments/Corrections", "0", "0"));

	        // Output Total (row 8)
	        list.add(row(docNo, "OUTPUT", "8", "Output Total",
	                String.format("%.2f", b.getStdAEDamountTotal() != null ? b.getStdAEDamountTotal() : 0.0),
	                String.format("%.2f", b.getStdVATamountTotal() != null ? b.getStdVATamountTotal() : 0.0)));

	        // ── INPUT section ───────────────────────────────────
	        list.add(row(docNo, "INPUT", "9", "Standard Rated Expenses",
	                b.getStdRatedExpensesAED(),
	                b.getStdRatedExpensesVatAmount()));

	        list.add(row(docNo, "INPUT", "10", "RCM Supplies",
	                b.getSupplierReverseChargeProAED(),
	                b.getSupplierReverseChargeProVatAmount()));

	        list.add(row(docNo, "INPUT", "11", "Amendments/Corrections",
	                b.getSupplierZreoRateAED(),
	                b.getSupplierZreoRateVatAmount()));

	        // Input Total (row 12)
	        list.add(row(docNo, "INPUT", "12", "Input Total",
	                String.format("%.2f", b.getStdExpensesAEDTotal() != null ? b.getStdExpensesAEDTotal() : 0.0),
	                String.format("%.2f", b.getStdExpensesVATTotal() != null ? b.getStdExpensesVATTotal() : 0.0)));

	        // ── NET VAT DUE section ─────────────────────────────
	        list.add(row(docNo, "NET", "13", "Gross VAT Due",
	                "0", String.format("%.2f", b.getStdVATamountTotal() != null ? b.getStdVATamountTotal() : 0.0)));

	        list.add(row(docNo, "NET", "14", "Total Recoverable",
	                "0", String.format("%.2f", b.getStdExpensesVATTotal() != null ? b.getStdExpensesVATTotal() : 0.0)));

	        list.add(row(docNo, "NET", "15", "Net VAT due",
	                "0", b.getNetPayable()));

	        return list;
	    }

	    // ──────────────────────────────────────────────────────────
	    //  HELPERS
	    // ──────────────────────────────────────────────────────────
	    private VatDetailBean row(String docNo, String section, String rowRef,
	                               String desc, String amountAed, String vatAmount) {
	        VatDetailBean d = new VatDetailBean();
	        d.setDocNo      (docNo);
	        d.setSection    (section);
	        d.setRowRef     (rowRef);
	        d.setDescription(desc);
	        d.setAmountAed  (parseBD(amountAed));
	        d.setVatAmount  (parseBD(vatAmount));
	        return d;
	    }

	    private BigDecimal parseBD(String val) {
	        try {
	            if (val == null || val.trim().isEmpty()) return BigDecimal.ZERO;
	            return new BigDecimal(val.trim());
	        } catch (NumberFormatException e) {
	            return BigDecimal.ZERO;
	        }
	    }


		@Override
		public List<VatReturnBean> getVatReturnList() {
			
	        String sql = "SELECT doc_no, company_code, month_year, "
	                   + "       output_vat, input_vat, net_payable, "
	                   + "       payment_voucher, finalized_by, finalized_on, status "
	                   + "FROM   vat_hdr "
	                   + "WHERE  status = 'ACTIVE' "
	                   + "ORDER  BY finalized_on DESC";

	        return jdbcTemplate.query(sql,  new BeanPropertyRowMapper<>(VatReturnBean.class));
		}


		@Override
	    public int deleteVatReturn(String docNo) {
	        String sql = "UPDATE vat_hdr SET status = 'DELETED' WHERE doc_no = ?";
	        return jdbcTemplate.update(sql, docNo);
	    }


		@Override
	    public Map<String, Object> getVatReturnByDocNo(String docNo) {

	        Map<String, Object> result = new HashMap<String, Object>();

	        // ── Header ──────────────────────────────────────────
	        String hdrSql = "SELECT doc_no, company_code, month_year, "
	                      + "       output_vat, input_vat, net_payable, "
	                      + "       payment_voucher, get_empname(finalized_by) finalized_by, to_char(finalized_on,'dd/mm/yyyy') finalized_on, status "
	                      + "FROM   vat_hdr "
	                      + "WHERE  doc_no = ?";

	        VatReturnBean hdrBean = null;

	        List<Map<String, Object>> hdrRows = jdbcTemplate.queryForList(hdrSql, new Object[]{ docNo });
	        for (Map row : hdrRows) {
	            hdrBean = new VatReturnBean();
	            hdrBean.setDocNo         (objToStr(row.get("doc_no")));
	            hdrBean.setCompanyCode   (objToStr(row.get("company_code")));
	            hdrBean.setMonthYear     (objToStr(row.get("month_year")));
	            hdrBean.setOutputVat     (objToStr(row.get("output_vat")));
	            hdrBean.setInputVat      (objToStr(row.get("input_vat")));
	            hdrBean.setNetPayable    (objToStr(row.get("net_payable")));
	            hdrBean.setPaymentVoucher(objToStr(row.get("payment_voucher")));
	            hdrBean.setFinalizedBy   (objToStr(row.get("finalized_by")));
	            hdrBean.setFinalizedOn   (objToStr(row.get("finalized_on")));
	            hdrBean.setStatus        (objToStr(row.get("status")));
	        }

	        result.put("header", hdrBean);

	        // ── Details ─────────────────────────────────────────
	        String detailSql = "SELECT id, doc_no, section, row_ref, description, "
	                         + "       amount_aed, vat_amount, adjustment "
	                         + "FROM   vat_details "
	                         + "WHERE  doc_no = ? "
	                         + "ORDER  BY id ASC";

	        List<VatDetailBean> lVatDetailBean = new ArrayList<VatDetailBean>();

	        List<Map<String, Object>> detailRows = jdbcTemplate.queryForList(detailSql, new Object[]{ docNo });
	        for (Map row : detailRows) {
	            VatDetailBean d = new VatDetailBean();
	            d.setDocNo      (objToStr(row.get("doc_no")));
	            d.setSection    (objToStr(row.get("section")));
	            d.setRowRef     (objToStr(row.get("row_ref")));
	            d.setDescription(objToStr(row.get("description")));
	            d.setAmountAed  (objToBD (row.get("amount_aed")));
	            d.setVatAmount  (objToBD (row.get("vat_amount")));
	            d.setAdjustment (objToBD (row.get("adjustment")));
	            lVatDetailBean.add(d);
	        }

	        result.put("details", lVatDetailBean);

	        return result;
	    }
		
		
	    private String objToStr(Object obj) {
	        return obj != null ? obj.toString() : "";
	    }

	    private BigDecimal objToBD(Object obj) {
	        try {
	            return obj != null ? new BigDecimal(obj.toString()) : BigDecimal.ZERO;
	        } catch (NumberFormatException e) {
	            return BigDecimal.ZERO;
	        }
	    }

}
