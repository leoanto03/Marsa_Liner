package com.feedertech.finance.controlscreen.documentinfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.port.PortMasterMsgUtil;

@Repository
public class DocumentInfoDAOImpl implements DocumentInfoDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DocumentInfoDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Override
	public DocumentInfoResultBean getLocationList() throws Exception {
		DocumentInfoResultBean resultBean = new DocumentInfoResultBean();
		List<SelectivityBean> locationList = new ArrayList<SelectivityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			locationList = jdbcTemplate.query(DocumentInfoQueryUtil.GetCompanyName, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			resultBean.setLocationList(locationList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public DocumentInfoBean getSearchList(DocumentInfoBean objInfoBean) throws Exception {
		String companyName = null;
		String Maximum = null;
		String Minimum = null;
		String Max = null;
		String Min = null;
		DocumentInfoBean objDocumentInfoBean = new DocumentInfoBean();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DocumentInfoQueryUtil.getCompanyName1, new Object[] { objInfoBean.getLocationName() });
			for (Map row : rows) {
				companyName = String.valueOf(row.get("LOCATION"));
			}

			Maximum = maximumDocument(Maximum, companyName, objInfoBean);

			Max = jdbcTemplate.queryForObject(Maximum, String.class);

			Minimum = minimumDocument(Minimum, companyName, objInfoBean);

			Min = jdbcTemplate.queryForObject(Minimum, String.class);

			if (Max != null && !Max.isEmpty() && Min != null && !Min.isEmpty()) {
				if (Max.equals(Min)) {
					objDocumentInfoBean.setMax("-");
					objDocumentInfoBean.setMin("-");
				} else {
					objDocumentInfoBean.setMax(Max);
					objDocumentInfoBean.setMin(Min);
				}

			} else {
				objDocumentInfoBean.setMax("-");
				objDocumentInfoBean.setMin("-");
			}

			objDocumentInfoBean.setDocumentTypeName(objInfoBean.getDocumentTypeCode());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in View List", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_ADD);
		}
		return objDocumentInfoBean;
	}

	private String minimumDocument(String Minimum, String companyName, DocumentInfoBean objInfoBean) {
		String userLoc = null;

		   if (objInfoBean.getDocumentTypeCode().equals("SI")) {	
			   
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIN";
			
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "DIN";
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
				   
			   }
					
		System.out.println("SU++" +Minimum);
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("GI")) {
			   
			   if( companyName.equals("SINGAPORE"))
						{
						 userLoc = "SIGI";
					
							Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,4,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
						}
					   else
					   {    
						   userLoc = "DGI";
							Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
									  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,4,'0') "+
									  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
									  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
						   
					   }
			   
			    
			}
		   if (objInfoBean.getDocumentTypeCode().equals("PHC")) {
			   
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIPHC";
			
					Minimum=" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,4,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,8)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {
				   
			   }
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("CN")) {
			   
			   
			   if( companyName.equals("SINGAPORE"))
						{
						 userLoc = "SICN";
					
							Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
						}
					   else
					   {    
						   userLoc = "DCN";
							Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
									  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
									  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
									  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
						   
					   }
			   
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("DN")) {
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIDR";
			
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "DDR";
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
				   
			   }
			      
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("BP")) {
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIBP";
			
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "BP";
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
				   
			   }  
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("BR")) {
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIBR";
			
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "BR";
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
				   
			   }  
					
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("CP")) {
			   
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SICP";
			
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "CP";
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
				   
			   }  
			    
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("CR")) {
			
			   if( companyName.equals("SINGAPORE"))
						{
						 userLoc = "SICR";
					
							Minimum =	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
						}
					   else
					   {    
						   userLoc = "CR";
							Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
									  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
									  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
									  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
						   
					   }  
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("JV")) {
			     
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIJV";
			
					Minimum =	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "JV";
					Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t"; 
					  System.out.println("Maximum + jv"+ Minimum);
				   
			   }  
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("LPO")) {
			   if( companyName.equals("SINGAPORE"))
				{
				
				   
				}
			   else
			   {
			   userLoc = "LPO";
			   Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
						  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
						  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
						  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
			   }
			}
		   if (objInfoBean.getDocumentTypeCode().equals("PIN")) {
			   
			   
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIPIN";
					
					Minimum=" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,8)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    

				   userLoc = "PIN";
				   Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				   
			   }     
			   
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("POR")) {

			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIPOR";
					
					Minimum=" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,8)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    

				   userLoc = "POR";
				   Minimum=	" SELECT CASE WHEN MIN(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MIN(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				   
			   }     
			       
					
			}
		   if (objInfoBean.getDocumentTypeCode().equals("AR")) {
			     
			}
			  return Minimum ;
	}
  private String maximumDocument(String Maximum, String companyName, DocumentInfoBean objInfoBean) {
		String userLoc = companyName.substring(0, 3).toUpperCase();
		System.out.println("USERLOC +++" +userLoc );
		   if (objInfoBean.getDocumentTypeCode().equals("SI")) {			
			   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SIN";
			
				 Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "DIN";
				   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
				   
			   }
		}
  if (objInfoBean.getDocumentTypeCode().equals("GI")) {
			   
			   if( companyName.equals("SINGAPORE"))
						{
						 userLoc = "SIGI";
					
						 Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,4,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
						}
					   else
					   {    
						   userLoc = "DGI";
						   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
									  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,4,'0') "+
									  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
									  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
						   
					   }
			   
			    
			}
           if (objInfoBean.getDocumentTypeCode().equals("PHC")) {
	   
	                         if( companyName.equals("SINGAPORE"))
		            {
		   userLoc = "SIPHC";
	
		   Maximum=" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',4,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,4,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,8)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	       {
		   
	       }
	                         
}
           
 if (objInfoBean.getDocumentTypeCode().equals("CN")) {
			   
			   
			   if( companyName.equals("SINGAPORE"))
						{
						 userLoc = "SICN";
					
						 Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
						}
					   else
					   {    
						   userLoc = "DCN";
						   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
									  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
									  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
									  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
						   
					   }
			   
					
	}
 if (objInfoBean.getDocumentTypeCode().equals("DN")) {
	   if( companyName.equals("SINGAPORE"))
		{
		 userLoc = "SIDR";
	
		 Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	   {    
		   userLoc = "DDR";
		   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
		   
	   }
	      
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("BP")) {
	   if( companyName.equals("SINGAPORE"))
		{
		 userLoc = "SIBP";
	
		 Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	   {    
		   userLoc = "BP";
		   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
		   
	   }  
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("BR")) {
	   if( companyName.equals("SINGAPORE"))
		{
		 userLoc = "SIBR";
	
		 Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	   {    
		   userLoc = "BR";
		   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
		   
	   }  
			
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("CP")) {
	   
	   if( companyName.equals("SINGAPORE"))
		{
		 userLoc = "SICP";
	
		 Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	   {    
		   userLoc = "CP";
		   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
		   
	   }  
	    
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("CR")) {
		
	   if( companyName.equals("SINGAPORE"))
				{
				 userLoc = "SICR";
			
				 Maximum =	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
				}
			   else
			   {    
				   userLoc = "CR";
				   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
							  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
							  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
							  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
				   
			   }  
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("JV")) {
     
	   if( companyName.equals("SINGAPORE"))
		{
		 userLoc = "SIJV";
	
		 Maximum =	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,7)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	   {    
		   userLoc = "JV";
		   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,5)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";   
		   System.out.println("Maximum + jv"+ Maximum);
		   
	   }  
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("LPO")) {
	   if( companyName.equals("SINGAPORE"))
		{
		
		   
		}
	   else
	   {
	   userLoc = "LPO";
	   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
				  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
				  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
				  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
	   }
	}
 if (objInfoBean.getDocumentTypeCode().equals("PIN")) {
	   
	   
	   if( companyName.equals("SINGAPORE"))
		{
		 userLoc = "SIPIN";
			
		 Maximum=" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,8)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	   {    

		   userLoc = "PIN";
		   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		   
	   }     
	   
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("POR")) {

	   if( companyName.equals("SINGAPORE"))
		{
		 userLoc = "SIPOR";
			
		 Maximum=" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
			  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
			  " END as particulars FROM (select SUBSTRING(particulars,8)::int as particulars "+
			  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		}
	   else
	   {    

		   userLoc = "POR";
		   Maximum=	" SELECT CASE WHEN MAX(particulars) IS NULL  THEN" + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad('1',5,'0') "+
					  " ELSE " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"'||lpad(MAX(particulars)::text,5,'0') "+
					  " END as particulars FROM (select SUBSTRING(particulars,6)::int as particulars "+
					  " from general_ledger where particulars like " + "'"+userLoc+Math.abs(Integer.parseInt(objInfoBean.getYear().substring(2)))+"%') t";
		   
	   }     
	       
			
	}
 if (objInfoBean.getDocumentTypeCode().equals("AR")) {
	     
	}
						return Maximum;
  }
}
