package com.feedertech.financial.collectionforecast;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.finance.reports.receivable.SOACustomerBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseBean;
import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseResultBean;

@Repository
 public class CollectionForecastDaoImpl implements CollectionForecastDao {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public CollectionForecastResultBean getcollectionForecastList(
			CollectionForecastResultBean List) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<String> customerList= new ArrayList<>();
		//customerList = List.getCusList();
		try {
			if(List.getSortBy()  == 2){
			customerList=getCustomerByAmount(List.getCusList(),List.getFromDate());
			}
			else{
				customerList= List.getCusList();
			}
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
//		if(List.getSortBy()  == 1){
//			customerList = List.getCusList();
//			}
//			else{
//				List<String> allCustList= jdbcTemplate.queryForList(CollectionForecastQueryUtill.Customer_List_By_OutStanding,(String.class));	
//				
//				for(String cust: allCustList){
//				 for(String cust1: List.getCusList()){
//					if(cust.equalsIgnoreCase(cust1)){
//						customerList.add(cust);
//					}
//				}
//				}
//			}
		
		 
		List<String> headerList = new ArrayList<>();
		String currentdate=List.getFromDate();
		/*headerList.add("Date");
		headerList.add("Total");
		headerList.addAll(customerList);*/
		String custName="";
		String accountHead="";
		int cuscount=1;
		for(int i=0;i<customerList.size();i++)
		{
			if(customerList.size() == 1){
			if(custName=="")
			{
				custName="'"+customerList.get(i)+"'";
				accountHead="acct_head_code='"+customerList.get(i)+"' desc ";
			}else{
				custName=custName+","+"'"+customerList.get(i)+"'";
				if(cuscount==customerList.size())
				{
					accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
				}else{
					accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
				}
			}
			cuscount++;
			}
			else{
				if(custName=="")
				{
					custName="'"+customerList.get(i)+"'";
					accountHead="acct_head_code='"+customerList.get(i)+"' desc ,";
				}else{
					custName=custName+","+"'"+customerList.get(i)+"'";
					if(cuscount==customerList.size())
					{
						accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
					}else{
						accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc, ";
					}
				}
				cuscount++;
				}
		}
	
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder
				.getContext().getAuthentication().getPrincipal();
		List<SOACustomerBean> dtlList = new ArrayList<>();
		List<Map<String, Double>> dataList = new ArrayList<>();
		CollectionForecastResultBean bean1 =new CollectionForecastResultBean();
		try {
			List<CollectionForecastBean> customerNameList = new ArrayList<>();
			
			
			
			customerNameList = jdbcTemplate.query(CollectionForecastQueryUtill.CUSTOMER_LIST(custName,accountHead),
					new BeanPropertyRowMapper<>(CollectionForecastBean.class)); 
			bean1.setCustomerNameList(customerNameList);
			List<String> dateList = new ArrayList<>();
			dateList = jdbcTemplate
					.queryForList(
							"select to_char(dateList,'dd/mm/yyyy') from generate_series(to_date('"+currentdate+"','dd/mm/yyyy') ,  to_date('"+currentdate+"','dd/mm/yyyy') + interval '30 day', '1 day'::interval) dateList order by dateList asc ",
							(String.class));
			
		
			
//			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//			LocalDate localDate = LocalDate.now();
//			System.out.println(dtf.format(localDate));
			for (String customer : customerList) {
				List<SOACustomerBean> lSoaCustomerHdrDtlList = new ArrayList<>();
				String dynamicQuery = CollectionForecastQueryUtill.CONSOLIDATED_SOA;
				lSoaCustomerHdrDtlList = jdbcTemplate.query(
						dynamicQuery,
						new Object[] { customer, "01/05/2018",
								currentdate,
								userDetails.getCompanyCode() },
						new BeanPropertyRowMapper<>(
								SOACustomerBean.class));
				
				List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
                String sDynamicQuery="select yr as year,wk as week,coalesce(ttl,0.0) as totalAmount, coalesce(CO30,0.0) as CO30,   coalesce(CO30PLUS,0.0) as CO30to45,   "
  +" coalesce(CO45,0.0)  as CO45to60, coalesce(CO60,0.0)  as CO60Plus, coalesce(remittance,0.0) as remittance,coalesce(advance,0.0) as advance,   "
+"  coalesce(adjusted_advance,0.0) as adjusted_advance,    coalesce(payment_days,0.0) as payment,    " 
 +"   coalesce(invoiced,0.0) as invoicing,coalesce(weekly,0.0) weekly from vw_customer_card_mlo(?,?,?,?) order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";
				lCorgList = jdbcTemplate.query(sDynamicQuery ,new Object[]{userDetails.getCompanyCode(),customer,null,8},
						new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
                double expectedDays=0;
                double remitPaymTot=0;
                double remitTot=0;
				for(CorgCustomerWiseBean objTem :lCorgList){
					remitPaymTot=remitPaymTot+objTem.getRemittance()*objTem.getPayment();
					remitTot=remitTot+objTem.getRemittance();
				}
				expectedDays=Math.round(remitPaymTot/remitTot);
				
				for (SOACustomerBean bean : lSoaCustomerHdrDtlList) {
					
					String expectedDate = jdbcTemplate.queryForObject(
							CollectionForecastQueryUtill.Get_Expected_Date(expectedDays),
							String.class, bean.getTransactionDate());
					bean.setExpectedDays(expectedDays);
					bean.setExceptedDate(expectedDate);
					dtlList.add(bean);
				}

			}
			List<CollectionForecastBean> detail1 =new ArrayList<>();
			List<CollectionForecastBean> singleCust =new ArrayList<>();
			
			Map<String, Double> totalMap = new HashMap<>();
			int custcount=0;
			for (String cust : customerList) {
				Map<String, Double> amtMap = new HashMap<>();
				for (String date : dateList) {
					double amountByDate=0.00;
					 SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					 SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy"); 
					for (SOACustomerBean soabean : dtlList) {
						if (soabean.getCustomerCode().equalsIgnoreCase(cust)) {
							 Date date1 = sdf.parse(soabean.getExceptedDate());
						        Date date2 = sdf.parse(date);
                          if(date2.compareTo(date1) > 0){
                        	  if(soabean.getExpectedDays() == 0){
                        		  amountByDate=0;  
                        	  }
                        	  else{
                        	  amountByDate=amountByDate+ soabean.getBalanceAmount();
                        	  }
                          }
						}
					}
					amtMap.put(date, amountByDate);
					
					if(totalMap.containsKey(date)){
						Double amut = totalMap.get(date) + amountByDate;
						totalMap.put(date, amut);
					}else{
						totalMap.put(date, amountByDate);
					}
					
				}
				
				/* private static HashMap sortByValues(HashMap amtMap) { 
				     //  List list = new LinkedList(map.entrySet());
				       List<Map<String, Double>> dataList = new ArrayList<Map<String,Double>>(amtMap.entrySet());
				       // Defined Custom Comparator here
				       Collections.sort(dataList, new Comparator() {
				            public int compare(Object o1, Object o2) {
				               return ((Comparable) ((Map.Entry) (o1)).getValue())
				                  .compareTo(((Map.Entry) (o2)).getValue());
				            }
				       });*/
		Map<String, Double> treeMap = new TreeMap<>(amtMap);
			     //   printMap(treeMap);
				dataList.add(treeMap);
			
				LinkedHashMap<String, Double> sortedMap = new LinkedHashMap<>();

//				treeMap.entrySet()
//			    .stream()
//			    .sorted(Map.Entry.comparingByValue())
//			    .forEachOrdered(x -> sortedMap.put(x.getKey(), x.getValue()));
			 
			System.out.println("Sorted Map   : " + sortedMap);
			
				
				for (Map.Entry<String,Double> entry : treeMap.entrySet()) 
				{
					CollectionForecastBean detail =new CollectionForecastBean();
					 DateFormat df = new SimpleDateFormat("dd/mm/yyyy");
					 
					 
					System.out.println("Key = " + entry.getKey() + ", Value = " + entry.getValue());
					detail.setFromDate(entry.getKey());
					detail.setAmount(entry.getValue());
					detail1.add(detail);
					if(customerList.get(0) == cust){
						singleCust.add(detail);
					}
				}
				
			}
			bean1.setAmtList(detail1);
			bean1.setTotalAmt(totalMap);
			bean1.setList(dataList);
			bean1.setSingleCustList(singleCust);
			bean1.setHeaderList(headerList);
			 
			
			List<String> customerOrderByList = new ArrayList<>();
			for(String customerCode : customerList){
			String 	customerName = jdbcTemplate
						.queryForObject(
								"select mlo_name as customer  from mlo_master where acct_head_code ='"+customerCode+"'",
								(String.class));
			customerOrderByList.add(customerName);
			}
			bean1.setCustomerList(customerOrderByList);

		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				SOACustomerBean beanLog = new SOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F3583","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean1;
	
		
		
	}
	
	 private  List<String> getCustomerByAmount(List<String> customerList,String currentdate) throws ParseException {		
		 String custName="";
			String accountHead="";
			List <String> returnCustList = new ArrayList<>();
			List<SOACustomerBean> dtlList = new ArrayList<>();
			List<CollectionForecastBean> cBeanList= new ArrayList<>();
			int cuscount=1;
			for(int i=0;i<customerList.size();i++)
			{
				if(customerList.size() == 1){
				if(custName=="")
				{
					custName="'"+customerList.get(i)+"'";
					accountHead="acct_head_code='"+customerList.get(i)+"' desc ";
				}else{
					custName=custName+","+"'"+customerList.get(i)+"'";
					if(cuscount==customerList.size())
					{
						accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
					}else{
						accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
					}
				}
				cuscount++;
				}
				else{
					if(custName=="")
					{
						custName="'"+customerList.get(i)+"'";
						accountHead="acct_head_code='"+customerList.get(i)+"' desc ,";
					}else{
						custName=custName+","+"'"+customerList.get(i)+"'";
						if(cuscount==customerList.size())
						{
							accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
						}else{
							accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc, ";
						}
					}
					cuscount++;
					}
			}
		
		
			
		 JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		 List<CollectionForecastBean> customerNameList = new ArrayList<>();
		 CollectionForecastResultBean bean1 =new CollectionForecastResultBean();
		 
		 customerNameList = jdbcTemplate.query(CollectionForecastQueryUtill.CUSTOMER_LIST(custName,accountHead),
				new BeanPropertyRowMapper<>(CollectionForecastBean.class)); 
		bean1.setCustomerNameList(customerNameList);
		List<String> dateList = new ArrayList<>();
		dateList = jdbcTemplate
				.queryForList(
						"select to_char(dateList,'dd/mm/yyyy') from generate_series(to_date('"+currentdate+"','dd/mm/yyyy') ,  to_date('"+currentdate+"','dd/mm/yyyy') + interval '30 day', '1 day'::interval) dateList order by dateList asc ",
						(String.class));
		
	
		
//		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//		LocalDate localDate = LocalDate.now();
//		System.out.println(dtf.format(localDate));
		for (String customer : customerList) {
			double totalAmount=0.00;
			List<SOACustomerBean> lSoaCustomerHdrDtlList = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder
					.getContext().getAuthentication().getPrincipal();
			
			String dynamicQuery = CollectionForecastQueryUtill.CONSOLIDATED_SOA;
			lSoaCustomerHdrDtlList = jdbcTemplate.query(
					dynamicQuery,
					new Object[] { customer, "01/05/2018",
							currentdate,
							userDetails.getCompanyCode() },
					new BeanPropertyRowMapper<>(
							SOACustomerBean.class));
			
			List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
         String sDynamicQuery="select yr as year,wk as week,coalesce(ttl,10.0) as totalAmount, coalesce(CO30,68.0) as CO30,   coalesce(CO30PLUS,30.0) as CO30to45,   "
+" coalesce(CO45,0.0)  as CO45to60, coalesce(CO60,0.0)  as CO60Plus, coalesce(remittance,30.0) as remittance,coalesce(advance,50.0) as advance,   "
+"  coalesce(adjusted_advance,0.0) as adjusted_advance,    coalesce(payment_days,0.0) as payment,    " 
+"   coalesce(invoiced,70.0) as invoicing,coalesce(weekly,0.0) weekly from vw_customer_card_mlo(?,?,?,?) order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";
			lCorgList = jdbcTemplate.query(sDynamicQuery ,new Object[]{userDetails.getCompanyCode(),customer,null,8},
					new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
         double expectedDays=0;
         double remitPaymTot=0;
         double remitTot=0;
			for(CorgCustomerWiseBean objTem :lCorgList){
				remitPaymTot=remitPaymTot+objTem.getRemittance()*objTem.getPayment();
				remitTot=remitTot+objTem.getRemittance();
			}
			expectedDays=Math.round(remitPaymTot/remitTot);
			
			for (SOACustomerBean bean : lSoaCustomerHdrDtlList) {
				
				String expectedDate = jdbcTemplate.queryForObject(
						CollectionForecastQueryUtill.Get_Expected_Date(expectedDays),
						String.class, bean.getTransactionDate());
				bean.setExpectedDays(expectedDays);
				bean.setExceptedDate(expectedDate);
				dtlList.add(bean);
			}
			List<CollectionForecastBean> detail1 =new ArrayList<>();
			List<CollectionForecastBean> singleCust =new ArrayList<>();
			
			Map<String, Double> totalMap = new HashMap<>();
			int custcount=0;
			//for (String cust : customerList) {
				double amountByDate=0.00;
				
				Map<String, Double> amtMap = new HashMap<>();
				for (String date : dateList) {
					
					 SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					 SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy"); 
					for (SOACustomerBean soabean : dtlList) {
						if (soabean.getCustomerCode().equalsIgnoreCase(customer)) {
							 Date date1 = sdf.parse(soabean.getExceptedDate());
						        Date date2 = sdf.parse(date);
                          if(date2.compareTo(date1) > 0){
                        	  if(soabean.getExpectedDays() == 0){
                        	  }
                        	  else{
                        	  amountByDate=amountByDate+ soabean.getBalanceAmount();
                        	  totalAmount=amountByDate+soabean.getBalanceAmount();
                        	  }
                          }
						}
					}
				
				}
			
			
			//}
			CollectionForecastBean cBean= new CollectionForecastBean(); 
			cBean.setCustomer(customer);
			cBean.setAmount(totalAmount);
			System.out.println(customer);
			System.out.println(totalAmount);
			cBeanList.add(cBean);
		}
		Collections.sort(cBeanList,new SortCollectionForeCast());
	
		for(int k=0;k < cBeanList.size();k++){
		returnCustList.add(cBeanList.get(k).getCustomer());
	}
		
		 
		return returnCustList;
		}
	 
	 public int compare(CollectionForecastBean e1, CollectionForecastBean e2) {
	        if(e1.getAmount() < e2.getAmount()){
	            return 1;
	        } else {
	            return -1;
	        }
	    }

	public static <K, V> void printMap(Map<K, V> map) {
	        for (Map.Entry<K, V> entry : map.entrySet()) {
	        	System.out.println("Key : " + entry.getKey() 
	    				+ " Value : " + entry.getValue());	        }
	 }
	
	//CustoerList
	@Override
	public CorgCustomerWiseResultBean getMLOList(Integer sortBy) {
		CorgCustomerWiseResultBean resultBean = new CorgCustomerWiseResultBean();
		List<String> mloList = new ArrayList<>();
		List<CorgCustomerWiseBean> CustomerList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder
				.getContext().getAuthentication().getPrincipal();
		List<SOACustomerBean> dtlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
 
			mloList = jdbcTemplate.queryForList(CollectionForecastQueryUtill.Customer_List,(String.class));
			 
			 
			
			String customerids="";
 			
			for(int i=0;i<mloList.size();i++)
			{
				if(customerids=="")
				{
					customerids="'"+mloList.get(i)+"'";
				}
				else{
					customerids=customerids+","+"'"+mloList.get(i)+"'";
				}
				
			}
		System.out.print(customerids);
 		CustomerList = jdbcTemplate.query(CollectionForecastQueryUtill.Customer(customerids), new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
  		resultBean.setCustomerList(CustomerList);
		
		
			
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}
	
		return resultBean;
	}
	
	
	@Override
	public CollectionForecastResultBean getPopupDtls(String custName1,String collectiondate) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<String> customerList= new ArrayList<>();
		List<SOACustomerBean> getDtls = new ArrayList<>();
		   DateFormat df3 = new SimpleDateFormat("dd/mm/yyyy");
		   Date date3 = new Date();
	        try {
				date3 = df3.parse(collectiondate);
			} catch (ParseException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
		     DateFormat df1 = new SimpleDateFormat("dd/mm/yyyy");
	        System.out.println(df1.format(date3)); 
	        
		CollectionForecastResultBean List = new CollectionForecastResultBean();
		List.setSortBy(1);
		String custAccheadcode = jdbcTemplate.queryForObject(
				CollectionForecastQueryUtill.GET_CUS_ACC_CODE,
				String.class, custName1);
	   List<String> custList=  new ArrayList<>();
	   custList.add(custAccheadcode);
		List.setFromDate(df1.format(date3));
		List.setCusList(custList);
		try {
			if(List.getSortBy()  == 2){
			customerList=getCustomerByAmount(List.getCusList(),List.getFromDate());
			}
			else{
				customerList= List.getCusList();
			}
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
//		if(List.getSortBy()  == 1){
//			customerList = List.getCusList();
//			}
//			else{
//				List<String> allCustList= jdbcTemplate.queryForList(CollectionForecastQueryUtill.Customer_List_By_OutStanding,(String.class));	
//				
//				for(String cust: allCustList){
//				 for(String cust1: List.getCusList()){
//					if(cust.equalsIgnoreCase(cust1)){
//						customerList.add(cust);
//					}
//				}
//				}
//			}
		
		 
		List<String> headerList = new ArrayList<>();
		String currentdate=List.getFromDate();
		/*headerList.add("Date");
		headerList.add("Total");
		headerList.addAll(customerList);*/
		String custName="";
		String accountHead="";
		int cuscount=1;
		for(int i=0;i<customerList.size();i++)
		{
			if(customerList.size() == 1){
			if(custName=="")
			{
				custName="'"+customerList.get(i)+"'";
				accountHead="acct_head_code='"+customerList.get(i)+"' desc ";
			}else{
				custName=custName+","+"'"+customerList.get(i)+"'";
				if(cuscount==customerList.size())
				{
					accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
				}else{
					accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
				}
			}
			cuscount++;
			}
			else{
				if(custName=="")
				{
					custName="'"+customerList.get(i)+"'";
					accountHead="acct_head_code='"+customerList.get(i)+"' desc ,";
				}else{
					custName=custName+","+"'"+customerList.get(i)+"'";
					if(cuscount==customerList.size())
					{
						accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc ";
					}else{
						accountHead=accountHead+"acct_head_code='"+customerList.get(i)+"' desc, ";
					}
				}
				cuscount++;
				}
		}
	
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder
				.getContext().getAuthentication().getPrincipal();
		List<SOACustomerBean> dtlList = new ArrayList<>();
		List<Map<String, Double>> dataList = new ArrayList<>();
		CollectionForecastResultBean bean1 =new CollectionForecastResultBean();
		try {
			List<CollectionForecastBean> customerNameList = new ArrayList<>();
			
			
			
			customerNameList = jdbcTemplate.query(CollectionForecastQueryUtill.CUSTOMER_LIST(custName,accountHead),
					new BeanPropertyRowMapper<>(CollectionForecastBean.class)); 
			bean1.setCustomerNameList(customerNameList);
			List<String> dateList = new ArrayList<>();
			 dateList.add(df1.format(date3));
			
		
			
		/*	DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/mm/yyyy");
			LocalDate localDate = LocalDate.now();
			System.out.println(dtf.format(localDate));*/
			for (String customer : customerList) {
				List<SOACustomerBean> lSoaCustomerHdrDtlList = new ArrayList<>();
				String dynamicQuery = CollectionForecastQueryUtill.CONSOLIDATED_SOA;
				lSoaCustomerHdrDtlList = jdbcTemplate.query(
						dynamicQuery,
						new Object[] { customer, "01/05/2018",
								currentdate,
								userDetails.getCompanyCode() },
						new BeanPropertyRowMapper<>(
								SOACustomerBean.class));
				
				List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
                String sDynamicQuery="select yr as year,wk as week,coalesce(ttl,0.0) as totalAmount, coalesce(CO30,0.0) as CO30,   coalesce(CO30PLUS,0.0) as CO30to45,   "
  +" coalesce(CO45,0.0)  as CO45to60, coalesce(CO60,0.0)  as CO60Plus, coalesce(remittance,0.0) as remittance,coalesce(advance,0.0) as advance,   "
+"  coalesce(adjusted_advance,0.0) as adjusted_advance,    coalesce(payment_days,0.0) as payment,    " 
 +"   coalesce(invoiced,0.0) as invoicing,coalesce(weekly,0.0) weekly from vw_customer_card_mlo(?,?,?,?) order by replace(yr::text||'-'||to_char(wk,'00'),' ','')";
				lCorgList = jdbcTemplate.query(sDynamicQuery ,new Object[]{"C0001",customer,null,8},
						new BeanPropertyRowMapper<>(CorgCustomerWiseBean.class));
                double expectedDays=0;
                double remitPaymTot=0;
                double remitTot=0;
				for(CorgCustomerWiseBean objTem :lCorgList){
					remitPaymTot=remitPaymTot+objTem.getRemittance()*objTem.getPayment();
					remitTot=remitTot+objTem.getRemittance();
				}
				expectedDays=Math.round(remitPaymTot/remitTot);
				
				for (SOACustomerBean bean : lSoaCustomerHdrDtlList) {
					
					String expectedDate = jdbcTemplate.queryForObject(
							CollectionForecastQueryUtill.Get_Expected_Date(expectedDays),
							String.class, bean.getTransactionDate());
					bean.setExpectedDays(expectedDays);
					bean.setExceptedDate(expectedDate);
					dtlList.add(bean);
				}

			}
 			
 			for (String cust : customerList) {
 				for (String date : dateList) {
 					 SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
					 SimpleDateFormat sdf2 = new SimpleDateFormat("dd/mm/yyyy"); 
					for (SOACustomerBean soabean : dtlList) {
						if (soabean.getCustomerCode().equalsIgnoreCase(cust)) {
							 Date date1 = sdf.parse(soabean.getExceptedDate());
						        Date date2 = sdf2.parse(date);
                          if(date2.compareTo(date1) > 0){
                        	  if(soabean.getExpectedDays() == 0){
                        	 
                        		  
                        	  }
                        	  else{
                        		  if(soabean.getBalanceAmount() > 0){
                        			  getDtls.add(soabean);
                        		  }
                        		
                        		  }
                          }
						}
					}
 					
				}
			 
			
			 
			}
			bean1.setSoaCustBean(getDtls);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean1;
	
		
		
	}
	
	@Override
	public List<CollectionForecastBean> getCustomer() {
		List<CollectionForecastBean> objBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CollectionForecastQueryUtill.customerList);

			for (Map row : rows) {
				CollectionForecastBean bean = new CollectionForecastBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				objBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return objBean;
	}
	
}

	
