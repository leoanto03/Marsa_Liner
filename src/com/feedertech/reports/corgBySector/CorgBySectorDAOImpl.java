package com.feedertech.reports.corgBySector;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.costcentre.CostcentreDAOImpl;

@Repository
public class CorgBySectorDAOImpl implements CorgBySectorDAO {

	@Autowired
	DataSource dataSource;	

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(CostcentreDAOImpl.class);

	@Override
	public CorgBySectorResultBean  getCorgBySectorList(CorgBySector  core) throws Exception{
		CorgBySectorResultBean objBean = new CorgBySectorResultBean();
		List<String> headerlist = new ArrayList<String>();
		List<Object> detaillist = new ArrayList<Object>();
		int i = 0;
		String sector = "";
		String company = null;
		try{
			 System.out.println("VIEW AND EXPORT -1");

//			EMPTY DATE - FLAG - FALSE
		//	List<Map<String, Object>>	lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.ContianerValue);
			if(!(core.getCompany().equals("")))
			{
		    company = core.getCompany();
		         if(core.getFromDate().equalsIgnoreCase("") && !core.getYear().equalsIgnoreCase("")){
			    sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY, new Object[]{company,Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),false,core.getFromDate(),core.getToDate()},String.class);	
			    System.out.println("ONLY WEEK  -  " + sector  );
			
		        }
		       else if (!core.getFromDate().equalsIgnoreCase("") && core.getYear().equalsIgnoreCase("")){
		    	   
				sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY, new Object[]{company,0,0,true,core.getFromDate(),core.getToDate()},String.class);	
				System.out.println(" ONLY DATE" + sector  );
				
			    }
		    }
			else
			{				
		    sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY, new Object[]{null,Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek())},String.class);
		    System.out.println("company is  null " + sector  );	
			}
			List<Map<String, Object>>	lCorgBySector;
			if(core.getCompany().equals("C0001") && core.getFromDate().equalsIgnoreCase("") ){
//				ONLY WEEK
				String dynamicQuery = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.DUBAI_COMPANY_Query,new Object[]{core.getReportType(),Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),false,core.getFromDate(),core.getToDate()},String.class);
				lCorgBySector = jdbcTemplate.queryForList(dynamicQuery, new Object[]{ });
			
				 System.out.println("ONLY WEEK dyn query" +dynamicQuery);
			        System.out.println("PARAM1 " +core.getReportType());
			        System.out.println("PARAM-YR " +Integer.parseInt(core.getYear()));
			        System.out.println("PARAM-WK " +Integer.parseInt(core.getWeek()));
			        System.out.println("PARAM4" +core.isCumulative());
			        System.out.println("PARAM5-CHK" +false);
			        System.out.println("PARAM6" +core.getFromDate());
			        System.out.println("PARAM7" +core.getToDate());
			
			}else if(core.getCompany().equals("C0001") && !core.getFromDate().equalsIgnoreCase("") && core.getYear().equalsIgnoreCase("")){
			
//				ONLY DATE
				String dynamicQuery = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.DUBAI_COMPANY_Query,new Object[]{core.getReportType(),null,null,core.isCumulative(),true,core.getFromDate(),core.getToDate()},String.class);
				lCorgBySector = jdbcTemplate.queryForList(dynamicQuery, new Object[]{ });
//				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY, new Object[]{core.getReportType(),null,null,core.isCumulative(),true,core.getFromDate(),core.getToDate()});
		        System.out.println("ONLY DATE dyn query" +dynamicQuery);
		        System.out.println("PARAM1" +core.getReportType());
		        System.out.println("PARAM2" +null);
		        System.out.println("PARAM3" +null);
		        System.out.println("PARAM4" +core.isCumulative());
		        System.out.println("PARAM5-CHK" +true);
		        System.out.println("PARAM6" +core.getFromDate());
		        System.out.println("PARAM7" +core.getToDate());
						
			}
			else{
				
			 lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.SIN_COMPANY, new Object[]{core.getReportType(),Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative()});
			}
			//List<Map<String, Object>>	lCorgBySector = jdbcTemplate.queryForList(sector);
			for (Map<String, Object> map : lCorgBySector) {
				List<Object> setaillist = new ArrayList<Object>();
						    for (Map.Entry<String, Object> entry : map.entrySet()) {
			    	String	key = entry.getKey();
			        Object value = entry.getValue();
			        if(!key.equals("customer")){
				        if(i==0){
				        	 headerlist.add(key.toUpperCase().replace("_", " "));
				        }
				        //setaillist.add(value);
				        try  
				        { 
				          if(value == null || value == "")
				        	  setaillist.add(value);
				          else{
					          float d = Float.parseFloat(value.toString());  
					          setaillist.add(Math.round(d));
				          }
				        }  
				        catch(NumberFormatException nfe)  
				        {  
				        	setaillist.add(value);
				        }  
				        
			        }
			    }
			    detaillist.add(setaillist);
			    i++;
			//summation of all
			    
			}		
	
			/*for (Map row : lCorgBySector) {
				CorgBySector exportDetail = new CorgBySector();
				exportDetail.setPayer_short_name((String) row.get("SURVEYOR_ENTRY_CODE"));
			}*/
			objBean.setHeader(headerlist);
			objBean.setDetail(detaillist);
		}catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				CorgBySector beanLog = new CorgBySector();
				auditLogDao.auditLogForInsertList(beanLog,"F3511","","CORG BY SECTOR");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}
	
	@Override
	public CorgBySectorResultBean  getcorgList(CorgBySector  core) throws Exception{
		CorgBySectorResultBean objBean = new CorgBySectorResultBean();
		List<String> headerlist = new ArrayList<String>();
		List<Object> detaillist = new ArrayList<Object>();
		int i = 0;
		String sector = "";
		String company = null;
		try{
			System.out.println("VIEW -2 ");	 
			  
		
			if(!(core.getCompany().equals("")))
				company = core.getCompany();
			
			List<Map<String, Object>>	lCorgBySector;
			if(core.getCompany().equals("C0001") && core.getFromDate().equalsIgnoreCase("") && !core.getYear().equalsIgnoreCase("")){
				
				
				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_BY_VOL, new Object[]{Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf(),false,core.getFromDate(),core.getToDate()});
				System.out.println("VIEW 2 ONLY WEEK - " + lCorgBySector  );
			
			}else if (core.getCompany().equals("C0001")  && !core.getFromDate().equalsIgnoreCase("") && core.getYear().equalsIgnoreCase("")){
		    	   
				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_BY_VOL, new Object[]{null,null,core.isCumulative(),core.getSsf(),true,core.getFromDate(),core.getToDate()});
				System.out.println("VIEW 2 ONLY DATE  - " + lCorgBySector  );
				
			 
			}else{
				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.SIN_COMPANY_BY_VOL, new Object[]{Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf()});
			}
			List<Object> setaillist1 = new ArrayList<Object>();

			//List<Map<String, Object>>	lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.CORG_PROFIT, company,Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()));
			for (Map<String, Object> map : lCorgBySector) {
				List<Object> setaillist = new ArrayList<Object>();
						    for (Map.Entry<String, Object> entry : map.entrySet()) {
			    	String	key = entry.getKey();
			        Object value = entry.getValue();
			        if(!key.equals("customer")){
				        if(i==0){
				        	 headerlist.add(key.toUpperCase().replace("_", " "));
				        }

				        if(!(value.equals("1. VOLUME")||value.equals("2. WEIGHT")||value.equals("3. REVENUE")||value.equals("4. EXPENSES")||value.equals("5. JV REVENUE")||value.equals("6. JV EXPENSES")))
				        	setaillist.add(Math.round(Float.parseFloat(value.toString())));
				        else
				        	setaillist.add(value);
				     
			        }
			    }
			    detaillist.add(setaillist);
			    i++;
			    
			   
			    
			}	
			 	
			objBean.setHeader(headerlist);
			objBean.setDetail(detaillist);
		}catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				CorgBySector beanLog = new CorgBySector();
				auditLogDao.auditLogForInsertList(beanLog,"F3511","","CORG by Sector-Volume,Weight&Profit");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}

	
	
	
	
	
	
	
	
	
	@Override
	public CorgBySectorResultBean  getcorgList1(CorgBySector  core) throws Exception{
		CorgBySectorResultBean objBean = new CorgBySectorResultBean();
		List<String> headerlist = new ArrayList<String>();
		List<Object> detaillist = new ArrayList<Object>();
		int i = 0;
		String sector = "";
		String company = null;
		try{
			System.out.println("EXPORT -2 ");	
		
			if(!(core.getCompany().equals("")))
				company = core.getCompany();
			
			List<Map<String, Object>>	lCorgBySector;
			
	         if(core.getCompany().equals("C0001") && core.getFromDate().equalsIgnoreCase("") && !core.getYear().equalsIgnoreCase("")){
	        	 	String dynamicQuery = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.DUBAI_COMPANY_BY_VOL1_Query,new Object[]{ Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf(),false,core.getFromDate(),core.getToDate()},String.class);
					lCorgBySector = jdbcTemplate.queryForList(dynamicQuery, new Object[]{ });
//					lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_BY_VOL1, new Object[]{Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf(),false,core.getFromDate(),core.getToDate(),Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf(),false,core.getFromDate(),core.getToDate(),Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf(),false,core.getFromDate(),core.getToDate()});

				System.out.println("EXPORT 2 ONLY WEEK - " + dynamicQuery  );
			
			}else if (core.getCompany().equals("C0001")  && !core.getFromDate().equalsIgnoreCase("") && core.getYear().equalsIgnoreCase("")){
		    	   
				String dynamicQuery = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.DUBAI_COMPANY_BY_VOL1_Query,new Object[]{ null,null,core.isCumulative(),core.getSsf(),true,core.getFromDate(),core.getToDate()},String.class);
				lCorgBySector = jdbcTemplate.queryForList(dynamicQuery, new Object[]{ });
//				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_BY_VOL1, new Object[]{null,null,core.isCumulative(),core.getSsf(),true,core.getFromDate(),core.getToDate(),null,null,core.isCumulative(),core.getSsf(),true,core.getFromDate(),core.getToDate(),null,null,core.isCumulative(),core.getSsf(),true,core.getFromDate(),core.getToDate()});
				System.out.println("EXPORT 2 ONLY DATE  - " + dynamicQuery  );
				
			 
			}else{
				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.SIN_COMPANY_BY_VOL1, new Object[]{Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf(),Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf(),Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()),core.isCumulative(),core.getSsf()});
			}
			List<Object> setaillist1 = new ArrayList<Object>();

			//List<Map<String, Object>>	lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.CORG_PROFIT, company,Integer.parseInt(core.getYear()),Integer.parseInt(core.getWeek()));
			for (Map<String, Object> map : lCorgBySector) {
				List<Object> setaillist = new ArrayList<Object>();
						    for (Map.Entry<String, Object> entry : map.entrySet()) {
			    	String	key = entry.getKey();
			        Object value = entry.getValue();
			        if(!key.equals("customer")){
				        if(i==0){
				        	 headerlist.add(key.toUpperCase().replace("_", " "));
				        }

				        if(!(value.equals("1. VOLUME")||value.equals("2. WEIGHT")||value.equals("3. REVENUE")||value.equals("4. EXPENSES")||value.equals("5. JV REVENUE")||value.equals("6. JV EXPENSES")||value.equals("7. PROFIT")))
				        	setaillist.add(Math.round(Float.parseFloat(value.toString())));
				        else
				        	setaillist.add(value);
				     
			        }
			    }
			    detaillist.add(setaillist);
			    i++;
			    
			   
			    
			//summation of all
			    
			}	
			/*for (Map row : lCorgBySector) {
				CorgBySector exportDetail = new CorgBySector();
				exportDetail.setPayer_short_name((String) row.get("SURVEYOR_ENTRY_CODE"));
			}*/
			objBean.setHeader(headerlist);
			objBean.setDetail(detaillist);
		}catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objBean;
	}
	
	@Override
	public CorgBySectorResultBean getqtyList(CorgBySector core) {
		CorgBySectorResultBean objBean = new CorgBySectorResultBean();
		List<String> headerlist = new ArrayList<String>();
		List<Object> detaillist = new ArrayList<Object>();
		int i = 0;
		String sector = "";
		String company = null;
		try {
			System.out.println("CORG BY SECTOR TEUS -VIEW");	
			// List<Map<String, Object>> lCorgBySector =
			// jdbcTemplate.queryForList(CorgBySectorQueryUtil.ContianerValue);
//			if (!(core.getCompany().equals(""))) {
//				
//				
//				company = core.getCompany();
//				
//				 if(core.getFromDate().equalsIgnoreCase("") && !core.getYear().equalsIgnoreCase("")){
//					   sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY_QTY,
//								new Object[] { company, Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()),false,core.getFromDate(),core.getToDate() }, String.class);					    
//					    System.out.println("SECTOR TEUS - VIEW_ONLY WEEK  -  " + sector  );
//					
//				        }
//				       else if (!core.getFromDate().equalsIgnoreCase("") && core.getYear().equalsIgnoreCase("")){
//				    	   
//				    	    sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY_QTY,
//									new Object[] { company, Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()),true,core.getFromDate(),core.getToDate() }, String.class);
//							System.out.println("SECTOR TEUS - VIEW_ONLY DATE" + sector);
//						
//				       }	
//				
//			
//			
//			
//			} else {
//				sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY_QTY,
//						new Object[] { null, Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()) }, String.class);
//				System.out.println("company is  null " + sector);
//			}
//			
			
			
			List<Map<String, Object>> lCorgBySector;
		
				
				 if(core.getCompany().equals("C0001") && core.getFromDate().equalsIgnoreCase("") && !core.getYear().equalsIgnoreCase("")){
						lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_QTY,
								new Object[] { core.getReportType(), Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()), core.isCumulative(),false,core.getFromDate(),core.getToDate() });
				    System.out.println("MAIN VIEW_SECTOR TEUS -  WEEK  -  " + lCorgBySector  );
					
				        }
				       else if (core.getCompany().equals("C0001") && !core.getFromDate().equalsIgnoreCase("") && core.getYear().equalsIgnoreCase("")){
				    		lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_QTY,
									new Object[] { core.getReportType(), null,null, core.isCumulative(),true,core.getFromDate(),core.getToDate() });
					   		System.out.println("MAIN VIEW_SECTOR TEUS -  DATE" + lCorgBySector);
						
				       }	
				
				 else {
				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.SIN_COMPANY,
						new Object[] { core.getReportType(), Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()), core.isCumulative() });
			}
		
			for (Map<String, Object> map : lCorgBySector) {
				List<Object> setaillist = new ArrayList<Object>();
				for (Map.Entry<String, Object> entry : map.entrySet()) {
					String key = entry.getKey();
					Object value = entry.getValue();
					if (!key.equals("customer")) {
						if (i == 0) {
							if(key.equals("igi") || key.equals("asx")  || key.equals("ccg") || key.equals("kds") || key.equals("upg")
									|| key.equals("jks") || key.equals("uae_umq") || key.equals("iwcs") || key.equals("sss")
									|| key.equals("pgs") || key.equals("cix") || key.equals("misc") || key.equals("os_amt")
									|| key.equals("bms") ||  key.equals("galex") ||key.equals("ndx"))
								headerlist.remove(key.toUpperCase().replace("_", " "));
							else  if(key.equals("igiqty") || key.equals("asxqty")  || key.equals("ccgqty") || key.equals("kdsqty") || key.equals("upgqty")
									|| key.equals("jksqty") || key.equals("uae_umqqty") ||  key.equals("iwcsqty") || key.equals("sssqty")
									|| key.equals("pgsqty") ||  key.equals("cixqty") || key.equals("miscqty") || key.equals("os_amtqty")
									|| key.equals("bmsqty") ||  key.equals("galexqty") ||key.equals("ndxqty")){
								headerlist.add(key.replace("qty", " ").toUpperCase());

							}else{
								headerlist.add(key.toUpperCase().replace("_", " "));

							}

						}
						// setaillist.add(value);
						try {
							if (key.equals("igiqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							} else if (key.equals("asxqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							else if (key.equals("ccgqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("kdsqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("upgqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("jksqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("uae_umqqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							else if (key.equals("coastalqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							else if (key.equals("iwcsqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("sssqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("pgsqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							//adding 3 services
							else if (key.equals("bmsqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("galexqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("ndxqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							////
							
							else if (key.equals("miscqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							
							else if (key.equals("cixqty")) {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
							}
							else if(key.equals("igi") || key.equals("asx")  || key.equals("ccg") || key.equals("kds") || key.equals("upg")
									|| key.equals("jks") || key.equals("uae_umq")  || key.equals("iwcs") || key.equals("sss")
									|| key.equals("pgs") || key.equals("cix") || key.equals("misc") || key.equals("os_amt") 
									|| key.equals("bms") || key.equals("galex") || key.equals("ndx")
									)
								
								setaillist.remove(value);
							
							
							else {
								if (value == null || value == "")
									setaillist.add(value);
								else {
									float d = Float.parseFloat(value.toString());
									setaillist.add(Math.round(d));
								}
								
							}
						} catch (NumberFormatException nfe) {
							setaillist.add(value);
						}

					}
				}
				detaillist.add(setaillist);
				i++;
				// summation of all

			}

			/*
			 * for (Map row : lCorgBySector) { CorgBySector exportDetail = new
			 * CorgBySector(); exportDetail.setPayer_short_name((String)
			 * row.get("SURVEYOR_ENTRY_CODE")); }
			 */
			objBean.setHeader(headerlist);
			objBean.setDetail(detaillist);
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
		}finally {
			try {
				CorgBySector beanLog = new CorgBySector();
				auditLogDao.auditLogForInsertList(beanLog,"F3567","","CORG BY SECTOR");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBean;
	}

	@Override
	public CorgBySectorResultBean getqtyForExcelList(CorgBySector core) {
		CorgBySectorResultBean objBean = new CorgBySectorResultBean();
		List<String> headerlist = new ArrayList<String>();
		List<Object> detaillist = new ArrayList<Object>();
		int i = 0;
		String sector = "";
		String company = null;
		try {
			System.out.println("EXPORT EXCEL CORG BY SECTOR TEUS"  );

			// List<Map<String, Object>> lCorgBySector =
			// jdbcTemplate.queryForList(CorgBySectorQueryUtil.ContianerValue);
//			if (!(core.getCompany().equals(""))) {
//				company = core.getCompany();
//				sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY_QTY,
//						new Object[] { company, Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()) }, String.class);
//				System.out.println("company is not null " + sector);
//			} else {
//				sector = jdbcTemplate.queryForObject(CorgBySectorQueryUtil.SECTOR_BY_COMPANY_QTY,
//						new Object[] { null, Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()) }, String.class);
//				System.out.println("company is  null " + sector);
//			}
			List<Map<String, Object>> lCorgBySector;
			
				

				 if(core.getCompany().equals("C0001") && core.getFromDate().equalsIgnoreCase("") && !core.getYear().equalsIgnoreCase("")){
						lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_QTY,
								new Object[] { core.getReportType(), Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()), core.isCumulative(),false,core.getFromDate(),core.getToDate() });
				    System.out.println("MAIN EXCEL_SECTOR TEUS -  WEEK  -  " + lCorgBySector  );
					
				        }
				       else if (core.getCompany().equals("C0001") && !core.getFromDate().equalsIgnoreCase("") && core.getYear().equalsIgnoreCase("")){
				    		lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.DUBAI_COMPANY_QTY,
									new Object[] { core.getReportType(), null,null, core.isCumulative(),true,core.getFromDate(),core.getToDate() });
					   		System.out.println("MAIN EXCEL_SECTOR TEUS -  DATE" + lCorgBySector);
						
				       }	
                  else {
				lCorgBySector = jdbcTemplate.queryForList(CorgBySectorQueryUtil.SIN_COMPANY,
						new Object[] { core.getReportType(), Integer.parseInt(core.getYear()), Integer.parseInt(core.getWeek()), core.isCumulative() });
			}
			// List<Map<String, Object>> lCorgBySector =
			// jdbcTemplate.queryForList(sector);
			for (Map<String, Object> map : lCorgBySector) {
				List<Object> setaillist = new ArrayList<Object>();
				for (Map.Entry<String, Object> entry : map.entrySet()) {
					String key = entry.getKey();
					Object value = entry.getValue();
					if (!key.equals("customer")) {
						if (i == 0) {
							headerlist.add(key.toUpperCase().replace("_", " "));
						}
						// setaillist.add(value);
						try {
							if (value == null || value == "")
								setaillist.add(value);
							else {
								float d = Float.parseFloat(value.toString());
								setaillist.add(Math.round(d));
							}
						} catch (NumberFormatException nfe) {
							setaillist.add(value);
						}

					}
				}
				detaillist.add(setaillist);
				i++;
				// summation of all

			}

			/*
			 * for (Map row : lCorgBySector) { CorgBySector exportDetail = new
			 * CorgBySector(); exportDetail.setPayer_short_name((String)
			 * row.get("SURVEYOR_ENTRY_CODE")); }
			 */
			objBean.setHeader(headerlist);
			objBean.setDetail(detaillist);
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
		}
		return objBean;
	}
	
}