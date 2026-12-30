package com.feedertech.mis.WWWReport;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.country.CommonMsgUtil;

@Repository
public class WWWReportDAOImpl implements WWWReportDAO{
	

	@Autowired
	DataSource dataSource;
	

	@Autowired
	JdbcTemplate jdbcTemplate;
	String whereCond;
	
	@Override
    
	public WWWReportResultBean addWWWReport( WWWReportBean wwwReport) throws CustomException {
		WWWReportResultBean objBean = new WWWReportResultBean();		
		try {
			List<WWWReportBean> lwwwReport =  wwwReport.getWwwReportList();
			for(WWWReportBean bean : lwwwReport)
			{	
		   long generateNo = getGene();
			String task1 = bean.getTask1id();
			String task2 =  bean.getTask2id();   
			int days =  bean.getDays();

			Object[] params = new Object[] {generateNo, task1, task2, days };
			int row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			if(row ==1)
			{
				lwwwReport = jdbcTemplate.query(WWWReportQueryUtil.GET_LIST, new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
			}
			
			objBean.setDisplaylist(lwwwReport);
			objBean.setSuccess(true);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}
	@Override
    
	public WWWReportResultBean update( WWWReportBean wwwReport) throws CustomException {
		WWWReportResultBean objBean = new WWWReportResultBean();		
		try {
			jdbcTemplate.update(WWWReportQueryUtil.DELETE_DEFINE_TIMELINE);
			List<WWWReportBean> lwwwReport =  wwwReport.getWwwReportList();
			for(WWWReportBean bean : lwwwReport)
			{	
		   long generateNo = getGene();
			String task1 = bean.getTask1id();
			String task2 =  bean.getTask2id();   
			int days =  bean.getDays();
			Object[] params = new Object[] {generateNo, task1, task2, days };
			int row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			if(row ==1)
			{
				lwwwReport = jdbcTemplate.query(WWWReportQueryUtil.GET_LIST, new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
			}
			
			objBean.setDisplaylist(lwwwReport);
			objBean.setSuccess(true);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}
	
	@Override
	public WWWReportResultBean getList() throws CustomException {
		WWWReportResultBean objBean = new WWWReportResultBean();
		List<WWWReportBean> lwwwReport = new ArrayList<WWWReportBean>();
		try {
				lwwwReport = jdbcTemplate.query(WWWReportQueryUtil.GET_LIST, new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
			objBean.setDisplaylist(lwwwReport);
			objBean.setSuccess(true);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		  return objBean;
	}
	
	public long getGene() {
		// Holds the serial no

		long val = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rowsubTpe = jdbcTemplate.queryForList(WWWReportQueryUtil.GENENO);
			for (Map row : rowsubTpe) {
				 val = (long) row.get("maxval");
				 System.out.println("val" +val);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return val;

	}

	@Override
	public WWWReportResultBean getMainReport(WWWReportBean wwwBean) {
		WWWReportResultBean resultBean =  new WWWReportResultBean();
		List<WWWReportBean> reportList = new ArrayList<WWWReportBean>();
		 String task = wwwBean.getTask();
		try {
		
			if (task!= null && task!= "")
			{
			if (task.equals("BOOKING"))
			{  
				 whereCond = search2(wwwBean);
				 String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("VOYAGRCREATION"))
			{  
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_VOYAGE + whereCond;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("LOADING"))
			{   
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_LOADING + whereCond;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("QUOTATION"))
			{   
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_QUOTATION + whereCond ;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("INVOICE"))
			{   
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_INVOICE + whereCond;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("REVENUE"))
			{   
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_REVENUE + whereCond ;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("DEPARTURE"))
			{ whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_DEPARTURE + whereCond ;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("BANK"))
			{   
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_BANK + whereCond;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("SOA"))
			{  
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_SOA + whereCond;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			if (task.equals("ESTIMATE"))
			{   
				whereCond = search2(wwwBean);
				String sql=WWWReportQueryUtil.GET_ESTIMATE + whereCond ;
				//String sql=WWWReportQueryUtil.GET_BOOKING + whereCond ;
				reportList = jdbcTemplate.query(sql,
						new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
				resultBean.setWwwReportList(reportList);
	
			}
			}
			else 
			{
	    whereCond = search1(wwwBean);
		//String sql=WWWReportQueryUtil.GET_REPORT + whereCond ; 
		String sql=WWWReportQueryUtil.GET_REPORT + whereCond  ;
		reportList = jdbcTemplate.query(sql,new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
		System.out.println("sql" +sql);
		resultBean.setWwwReportList(reportList);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	public String search2(WWWReportBean objBean) throws SQLException {
		String whereCond = "";
		 String empId = objBean.getUserId();
		System.out.println(objBean.getFromDate());
		
		System.out.println(objBean.getToDate());
		if((objBean.getFromDate() != null && !objBean.getFromDate().isEmpty())&&
				(objBean.getToDate() != null && !objBean.getToDate().isEmpty())){
			whereCond += " and sailingDate >= to_date('" + objBean.getFromDate() + "','dd/mm/yyyy')";
			whereCond += " and sailingDate <= to_date('" + objBean.getToDate() + "','dd/mm/yyyy')";
		}else if (objBean.getFromDate() != null && !objBean.getFromDate().isEmpty()) {
			whereCond += " and sailingDate >= to_date('" + objBean.getFromDate() + "','dd/mm/yyyy')";
		}else if (objBean.getToDate() != null && !objBean.getToDate().isEmpty()) {
			whereCond += " and sailingDate <= to_date('" + objBean.getToDate() + "','dd/mm/yyyy')";
		}
		if (empId!= null &&  empId!= "" && objBean.getTask().equals("VOYAGRCREATION"))
		{
			whereCond +=   " and (voyage_created_by = '" + empId + "')";
		}
		if (empId!= null && empId!= "" &&  objBean.getTask().equals("BOOKING"))
		{
			whereCond +=       " and (booking_created_by = '" + empId + "')";
					        
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (empId!= null && empId!= "" && objBean.getTask().equals("LOADING"))
		{
			whereCond +=       " and (loading_approved_by = '" + empId + "')";
					          
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (empId!= null && empId!= "" && objBean.getTask().equalsIgnoreCase("QUOTATION"))
			                                                        
		{
			whereCond +=       " and (quotation_created_by = '" + empId + "')";
					           
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (empId!= null && empId!= "" && objBean.getTask().equals("INVOICE"))
		{
			whereCond +=       " and (invoice_created_by = '" + empId + "')";
					          
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (empId!= null && empId!= "" && objBean.getTask().equals("REVENUE"))
		{
			whereCond +=       " and (rcc_created_by = '" + empId +"')";
					          
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (empId!= null && empId!= "" && objBean.getTask().equals("DEPARTURE"))
		{
			whereCond +=       " and (first_port_created_by = '" + empId + "' and last_port_created_by = '" + empId + "')";
					           
		}
		if (empId!= null && empId!= "" && objBean.getTask().equals("BANK"))
		{
			whereCond +=       " and (receipt_created_by = '" + empId + "')";
					         
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (empId!= null && empId!= "" && objBean.getTask().equals("SOA"))
		{
			whereCond +=       " and (voyage_created_by = '" + empId + "')";
					           
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (empId!= null && empId!= "" && objBean.getTask().equals("ESTIMATE"))
		{
			whereCond +=       " and (estimate_approved_by = '" + empId + "')";
					          
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		
		if (objBean.getVoyageNo()!= null &&  objBean.getVoyageNo()!= "")
		{
			whereCond += " and voyageNo = ('" + objBean.getVoyageNo() + "')";
		}
	   System.out.println("skd" + whereCond);
		return whereCond;
		}
	
	public String search1(WWWReportBean objBean) throws SQLException {
		String whereCond = "";
		 String empId = objBean.getUserId();
		System.out.println(objBean.getFromDate());
		
		System.out.println(objBean.getToDate());
		if((objBean.getFromDate() != null && !objBean.getFromDate().isEmpty())&&
				(objBean.getToDate() != null && !objBean.getToDate().isEmpty())){
			whereCond += " and sailingDate >= to_date('" + objBean.getFromDate() + "','dd/mm/yyyy')";
			whereCond += " and sailingDate <= to_date('" + objBean.getToDate() + "','dd/mm/yyyy')";
		}else if (objBean.getFromDate() != null && !objBean.getFromDate().isEmpty()) {
			whereCond += " and sailingDate >= to_date('" + objBean.getFromDate() + "','dd/mm/yyyy')";
		}else if (objBean.getToDate() != null && !objBean.getToDate().isEmpty()) {
			whereCond += " and sailingDate <= to_date('" + objBean.getToDate() + "','dd/mm/yyyy')";
		}
		if (empId!= null &&  empId!= "")
		{
			whereCond +=       " and (voyage_created_by = '" + empId + "' or "
					           + "  booking_created_by = '" +empId + "' or "
					           + "  loading_approved_by = '" +empId + "' or "
					           + "  invoice_created_by = '" +empId + "' or "
					           + "  quotation_created_by = '" + empId + "' or "
					           + "  receipt_created_by = '" +empId + "' or "
					           + "  first_port_created_by = '" + empId + "' or "
					           + "  last_port_created_by = '" +empId + "' or "
					           + " rcc_created_by = '" + empId + "' or "
					           + " estimate_approved_by =  '" + empId + "')";
			System.out.println("wher cond ++++++++++++++"  +whereCond );
		}
		if (objBean.getVoyageNo()!= null &&  objBean.getVoyageNo()!= "")
		{
			whereCond += " and voyageNo = ('" + objBean.getVoyageNo() + "')";
		}
		System.out.println("wher Cond" +whereCond );
		return whereCond;
	}

/*

	public WWWReportResultBean addWWWReport1(WWWReportResultBean bookingRequestData) {
		WWWReportResultBean objbean = new WWWReportResultBean();
		List<WWWReportBean> objData = bookingRequestData.getWwwReportList();
		String task1 = null , task2 = null; int days = 0;
		jdbcTemplate.update(WWWReportQueryUtil.DELETE_DEFINE_TIMELINE);
		for (int i = 0; i < objData.size(); i++) {
			int voyage = objData.get(i).getVoyage();
			int booking = objData.get(i).getBooking();
			int loading = objData.get(i).getLoading();
			int quotation = objData.get(i).getQuotation()	;
			int invoice = objData.get(i).getInvoice()	;
			int revenue = objData.get(i).getRevenue()	;
			int departure = objData.get(i).getDeparture();
			int bank = objData.get(i).getBank();
			int soa = objData.get(i).getSoa();
			int estimation = objData.get(i).getEstimation();	
			long generateNo = 0;
			String K1 , K2;
			
				 task1 = objData.get(i).getFromtask();	
				 days = voyage;
				 
				 task2 = "VOYAGE CREATION";
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 generateNo = getGene();
				 String key =  K1 +"_" +K2;
				 Object[] params = new Object[] {generateNo, task1,task2,days,key };
					int row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
		
			
				 task1 = objData.get(i).getFromtask();	
				 days = booking;
				 task2 = "BOOKING";	
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 generateNo = getGene();
				 String key1 =  K1 +"_" +K2;

				 params = new Object[] {generateNo, task1,task2,days,key1};
			     row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
			
				 task1 = objData.get(i).getFromtask();	
				 days = loading;
				 task2 = "LOADING SUMMARY";	
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 String key2 =  K1 +"_" +K2;
				 generateNo = getGene();
				  params = new Object[] {generateNo, task1,task2,days,key2 };
					 row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
		
				 task1 = objData.get(i).getFromtask();	
				 days = quotation;
				 task2 = "QUOTATION";	
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 generateNo = getGene();
				 String key3 =  K1 +"_" +K2;
				params = new Object[] {generateNo, task1,task2,days,key3 };
				 row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
			
				 task1 = objData.get(i).getFromtask();	
				 days = invoice;
				 task2 = "INVOICE GENERATION";
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 String key4 =  K1 +"_" +K2;
				 generateNo = getGene();
				  params = new Object[] {generateNo, task1,task2,days,key4 };
					 row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
			
				 task1 = objData.get(i).getFromtask();	
				 days = revenue;
				 task2 = "REVENUE COMPLETION CLOSURE";	
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 String key5 =  K1 +"_" +K2;
				 generateNo = getGene();
				 params = new Object[] {generateNo, task1,task2,days,key5 };
					 row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
			
				 task1 = objData.get(i).getFromtask();	
				 days = departure;
				 task2 = "DEPARTURE REPORT";
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 String key6 =  K1 +"_" +K2;
				 generateNo = getGene();
				params = new Object[] {generateNo, task1,task2,days,key6 };
					 row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
				 task1 = objData.get(i).getFromtask();	
				 days = bank;
				 task2 = "BANK RECEIPT";	
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 2);
				 generateNo = getGene();
				 String key7 =  K1 +"_" +K2;
				 params = new Object[] {generateNo, task1,task2,days,key7 };
				 row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
				 task1 = objData.get(i).getFromtask();	
				 days = soa;
				 task2 = "SOA SENT";	
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 2);
				 generateNo = getGene();
				 String key8 =  K1 +"_" +K2;
				params = new Object[] {generateNo, task1,task2,days,key8 };
				row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
				 task1 = objData.get(i).getFromtask();	
				 days = estimation;
				 K1 = task1.substring(0, 1);
				 K2 = task2.substring(0, 1);
				 task2 = "ESTIMATE SUBMISSION REPORT";	
				 generateNo = getGene();
				 String key9 =  K1 +"_" +K2;
				 params = new Object[] {generateNo, task1,task2,days,key9 };
				row = jdbcTemplate.update(WWWReportQueryUtil.INSERT_DEFINE_TIMELINE, params);
			
			
				objbean.setSuccess(true);
		
		}
		return objbean;
	}*/

/*	@Override
	public WWWReportResultBean editWWWReport() throws CustomException {
		WWWReportResultBean objBean = new WWWReportResultBean();
		List<WWWReportBean> lwwwReport = new ArrayList<WWWReportBean>();
		try {
				lwwwReport = jdbcTemplate.query(WWWReportQueryUtil.EDIT_DEFINE_TIMELINE, new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
			objBean.setDisplaylist(lwwwReport);
			objBean.setSuccess(true);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		  return objBean;

	}*/
	
	@Override
	public WWWReportResultBean editWWWReport() throws CustomException {
		WWWReportResultBean objBean = new WWWReportResultBean();
		try {
			List<WWWReportBean>	 wwwReportList =  jdbcTemplate.query(WWWReportQueryUtil.EDIT_DEFINE_TIMELINE, new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class));
			objBean.setWwwReportList(wwwReportList);
		} catch (Exception ex) {
			throw new CustomException(CommonMsgUtil.ERROR_EDIT);
		}
		return objBean;
	
	}


	@Override
	public WWWReportResultBean getVoyage() {
		WWWReportResultBean objBookingSummaries = new WWWReportResultBean();
		List voyageList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(WWWReportQueryUtil.GET_VOYAGE_jj, new BeanPropertyRowMapper<WWWReportBean>(WWWReportBean.class)
			 );
			objBookingSummaries.setVoyageList(voyageList);
			objBookingSummaries.setMessage("success");
		} catch (Exception e) {
			
		}
		return objBookingSummaries;

		
	}

	@Override
	public WWWReportResultBean addWWWReport(WWWReportResultBean bookingRequestData) {
		// TODO Auto-generated method stub
		return null;
	}



}

