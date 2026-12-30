package com.feedertech.finance.report.jointvoucher;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class JointVoucherReportDAOImpl implements JointVoucherReportDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(JointVoucherReportDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	JournalVoucherDAO objJournalVoucherDAO;
	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null") && value != null) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	public double checkDoubleData(String value) {
		double result = 0.0;
		try {

			result = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() || value.equals("NaN") ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return Double.parseDouble("0.0");
		}

		return result;
	}

	@Override
	public List<Map<String, Object>> portDetails(JointVoucherReportBean ibean) {
		List<Map<String, Object>> lJointVoucherReportBean = new ArrayList<Map<String, Object>>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			String voyage = checkNullValue(ibean.getVoyage());
			String sector= checkNullValue(ibean.getSector());

			String query = JointVoucherReportQueryUtil.GET_VOYAGE_DETAIL;
 
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and voyage_port.voyage_id in ('" + voyage + "') ";
			}if (!"".equals(sector) && sector != null) {
				query = query + " and sector_id in ('" + sector + "') ";
			}
			lJointVoucherReportBean =jdbcTemplate.queryForList( query + " order by port_sequence ", new Object[] {  });
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJointVoucherReportBean;

	}
	
	@Override
	public List<Map<String, Object>> portCost(String voyage) {
		List<Map<String, Object>> lJointVoucherReportBean = new ArrayList<Map<String, Object>>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 
			String query = JointVoucherReportQueryUtil.GET_COST;
   
		 
			lJointVoucherReportBean =jdbcTemplate.queryForList( query, new Object[] { voyage });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJointVoucherReportBean;

	}
	
	@Override
	public List<Map<String, Object>> othercostDetail() {
		List<Map<String, Object>> lJointVoucherReportBean = new ArrayList<Map<String, Object>>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 
			String query = JointVoucherReportQueryUtil.GET_OTHER_COST;
   
		 
			lJointVoucherReportBean =jdbcTemplate.queryForList( query, new Object[] {  });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJointVoucherReportBean;

	}
	
	
	@Override
	public Map<String, Double> othercostCharges(String voyage) {
		Map<String, Double> lJointVoucherReportBean = new HashMap<String, Double>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 
			String query = JointVoucherReportQueryUtil.GET_CHARGES_OTHERS;
   
		 
			List<Map<String, Object>> row =jdbcTemplate.queryForList( query, new Object[] { voyage });
			for (Map rowa : row) {
				lJointVoucherReportBean.put(String.valueOf(rowa.get("acct_head_code")),checkDoubleData(String.valueOf(rowa.get("charges"))));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJointVoucherReportBean;

	}
	
	@Override
	public List<Map<String, Object>> voyageslotDetails(JointVoucherReportBean ibean) {
		List<Map<String, Object>> lJointVoucherReportBean = new ArrayList<Map<String, Object>>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String slot = checkNullValue(ibean.getSlot());
			String voyage = checkNullValue(ibean.getVoyage());		
			String sector = checkNullValue(ibean.getSector());

			String query = JointVoucherReportQueryUtil.GET_VOYAGE;
 
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and voyage_id in ('" + voyage + "') ";
			}
			if (!"".equals(sector) && sector != null) {
				query = query + " and sector_id in ('" + sector + "') ";
			}if (!"".equals(slot) && slot != null) {
				query = query + " and vessel_optr = SIMCOMPANYCODE('" + slot + "') ";
			}
			lJointVoucherReportBean =jdbcTemplate.queryForList( query + " order by vessel_optr  ", new Object[] {  });
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJointVoucherReportBean;

	}

	@Override
	public List<Map<String, Object>> voyageDetails(JointVoucherReportBean ibean) {
		List<Map<String, Object>> lJointVoucherReportBean = new ArrayList<Map<String, Object>>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String slot = checkNullValue(ibean.getSlot());
			String voyage = checkNullValue(ibean.getVoyage());			
			String sector = checkNullValue(ibean.getSector());
			
			String query = JointVoucherReportQueryUtil.GET_VOYAGE_COSTING_DETAIL;
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and  voyage_id in ('" + voyage + "') ";
			}
			if (!"".equals(sector) && sector != null) {
				query = query + " and sector_id in ('" + sector + "') ";
			}if (!"".equals(slot) && slot != null) {
				query = query + " and vessel_optr = '" + slot + "' ";
			}
			//System.out.println(query);
			
			lJointVoucherReportBean =jdbcTemplate.queryForList( query + "  ", new Object[] {});
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJointVoucherReportBean;

	}
	@Override
	public List  jvallocationExcel(String voyage) {
 
	 List  list = new ArrayList();
	 try{
		 JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVoucherReportQueryUtil.JV_COST_CALCULATION,new Object[]{voyage});
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			
			for (Map row : rows) {
				double	totalsh=checkDoubleData(String.valueOf(row.get("totalcost")));
				
				
				 System.out.println();
				JournalVoucherDTO dto = new JournalVoucherDTO();
				
			 if(checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("MARSALINER")){
				 HashMap map=new HashMap();
				 map.put("slot",checkNullValue(String.valueOf(row.get("vessel_optr"))));
				 map.put("share",checkNullValue(String.valueOf(row.get("ssfjvshare"))));
				 map.put("total",totalsh);
				 list.add(map);
			 
				
					 
					
			 }else if(!checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("MARSALINER") ||
					 !checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("XPF") ||
					 !checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("TWF")){

				 HashMap map=new HashMap();
				 map.put("slot","MARSALINER");
				 map.put("share",checkNullValue(String.valueOf(row.get("ssfjvshare"))));
				 map.put("total",totalsh);
				 list.add(map);
				 
					 
					
			 
			 }
			 else{
				 String subgroupaccount="";
				 double partnershare=0.0;
				 if(checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("XPF")){
					 HashMap map=new HashMap();
					 map.put("slot",checkNullValue(String.valueOf(row.get("vessel_optr"))));
					 map.put("share",checkNullValue(String.valueOf(row.get("xcljvshare"))));
					 map.put("total",totalsh);
					 list.add(map); 
					 
			}else if(checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("TWF")){					 
					 
					 HashMap map=new HashMap();
					 map.put("slot",checkNullValue(String.valueOf(row.get("vessel_optr"))));
					 map.put("share",checkNullValue(String.valueOf(row.get("oeljvshare"))));
					 map.put("total",totalsh);
					 list.add(map); 
			}
							
			 }			
			
		 
		
	
}
			
			
		 
	 }catch(Exception e){
		 e.printStackTrace();
	
	 }
	 return list;
	}
	
	@Override
	public List<Map<String, Object>> cashflowDetails(JointVoucherReportBean ibean) {
		List<Map<String, Object>> lJointVoucherReportBean = new ArrayList<Map<String, Object>>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String slot = checkNullValue(ibean.getSlot());
			String voyage = checkNullValue(ibean.getVoyage());		
			String sector = checkNullValue(ibean.getSector());
			String jvtype = checkNullValue(ibean.getJvtype());

			String query = JointVoucherReportQueryUtil.GET_CASH_FLOW;
 
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and voyage_id in ('" + voyage + "') ";
			}
			if (!"".equals(sector) && sector != null) {
				query = query + " and sector_id in ('" + sector + "') ";
			} 
			lJointVoucherReportBean =jdbcTemplate.queryForList( query +" order by voyage_id", new Object[] {jvtype});
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lJointVoucherReportBean;

	}
	@Override
	public JointVoucherReportResultBean jvallocation(String voyage,double total,String jvDate) {
		JointVoucherReportResultBean bean=new JointVoucherReportResultBean();
	 String alert=" Jv Created successfully";
	 JournalVoucherResultBean rbean =new JournalVoucherResultBean();
	 try{
		 JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVoucherReportQueryUtil.JV_COST_CALCULATION,new Object[]{voyage});
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			
			for (Map row : rows) {
			double	totalsh=checkDoubleData(String.valueOf(row.get("totalcost"))); 
				if(checkNullValue(String.valueOf(row.get("xcljvshare"))).isEmpty() && checkNullValue(String.valueOf(row.get("oeljvshare"))).isEmpty()
						&& checkNullValue(String.valueOf(row.get("ssfjvshare"))).isEmpty()){
					alert ="Jv Share not available in system .";
					bean.setMessage(alert);
					bean.setSuccess(false);
					return bean;
				}else  {
					System.out.println(total);
					if(checkDoubleData(String.valueOf(total))!=0){
						totalsh=total;
					}
						int  count = jdbcTemplate.queryForObject(JointVoucherReportQueryUtil.JV_EXIST 
								 ,new Object[]{voyage}, Integer.class);
					 if(count==0){
							JournalVoucherDTO dto = new JournalVoucherDTO();
							List<JournalVoucherBean> list = new ArrayList<JournalVoucherBean>();
							if(checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("XPF") ||
									checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("TWF") ||
									checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("MARSALINER") ){
						 if(checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("MARSALINER")){
								JournalVoucherBean jvbean = new JournalVoucherBean();
								double share=totalsh/3;
								double xclshare=0;
								double oelshare=0;
								double ssfshare=0;
								if(checkDoubleData(String.valueOf(row.get("xcljvshare")))==33){
									xclshare=totalsh/3;
								}else{
									xclshare=totalsh*(checkDoubleData(String.valueOf(row.get("xcljvshare")))/100);
								}if(checkDoubleData(String.valueOf(row.get("oeljvshare")))==33){
									oelshare=totalsh/3;
								}else{
									oelshare=totalsh*(checkDoubleData(String.valueOf(row.get("oeljvshare")))/100);
								}if(checkDoubleData(String.valueOf(row.get("ssfjvshare")))==33){
									ssfshare=totalsh/3;
								}else{
									ssfshare=totalsh*(checkDoubleData(String.valueOf(row.get("ssfjvshare")))/100);
								}
								
								//ssfshare=oelshare+xclshare;
							 
								jvbean.setAccountCode("20010004");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(voyage);
								jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
								jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
								jvbean.setSubAccountCode(checkNullValue(String.valueOf(row.get("xclaccounthead"))));
								jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
								jvbean.setNarration("System JV Cost Allocation - "+ voyage );
								jvbean.setSlNo(1);
								
								jvbean.setTcDebitAmount(xclshare);
								jvbean.setTcCreditAmount(0);
								jvbean.setBcDebitAmount(xclshare);
								jvbean.setBcCreditAmount(0);

								list.add(jvbean);
								
								jvbean = new JournalVoucherBean();							 
								jvbean.setAccountCode("20010004");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(voyage);
								jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
								jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
								jvbean.setSubAccountCode(checkNullValue(String.valueOf(row.get("oelaccounthead"))));
								jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
								jvbean.setNarration("System JV Cost Allocation - "+ voyage );
								jvbean.setSlNo(2);							   
								jvbean.setTcDebitAmount(oelshare);
								jvbean.setTcCreditAmount(0);
								jvbean.setBcDebitAmount(oelshare);
								jvbean.setBcCreditAmount(0);

								list.add(jvbean);
								
								
								jvbean = new JournalVoucherBean();							 
								jvbean.setAccountCode("50070007");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(voyage);
								jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
								jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
								jvbean.setNarration("System JV Cost Allocation - "+ voyage );
								jvbean.setSlNo(3);		
								System.out.println(share*2);
								share=share*2;								 
								jvbean.setTcDebitAmount(0);
								jvbean.setTcCreditAmount(oelshare+xclshare);
								jvbean.setBcDebitAmount(0);
								jvbean.setBcCreditAmount(oelshare+xclshare);

								list.add(jvbean);
								
								SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
								String sCurrentdate = jvDate;
								dto.setDataOfIssue(sCurrentdate);
								dto.setNarration("System JV Cost Allocation - "+ voyage );
								dto.setTables(list);
								rbean=	objJournalVoucherDAO.saveJournalVoucherData(dto, userId);
								
						 }
						 else{
							 String subgroupaccount="";
							 double partnershare=0.0;
							 double ssfshare=0.0;
							 subgroupaccount= checkNullValue(String.valueOf(row.get("vesselaccounthead"))); 
							 if(checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("XPF")){
								 subgroupaccount= checkNullValue(String.valueOf(row.get("xclaccounthead")));
								 if(checkDoubleData(String.valueOf(row.get("xcljvshare")))==33){
									 partnershare=totalsh/3;
									}else{
										partnershare=totalsh*(checkDoubleData(String.valueOf(row.get("xcljvshare")))/100);
									}
							 }else if(checkNullValue(String.valueOf(row.get("vessel_optr"))).equalsIgnoreCase("TWF")){
								 subgroupaccount= checkNullValue(String.valueOf(row.get("oelaccounthead")));
								 if(checkDoubleData(String.valueOf(row.get("oeljvshare")))==33){
									 partnershare=totalsh/3;
									}else{
										partnershare=totalsh*(checkDoubleData(String.valueOf(row.get("oeljvshare")))/100);
									}
							 }
							
							 if(checkDoubleData(String.valueOf(row.get("ssfjvshare")))==33){
									ssfshare=totalsh/3;
								}else{
									ssfshare=totalsh*(checkDoubleData(String.valueOf(row.get("ssfjvshare")))/100);
								}
							 System.out.println("ssfshare"+ssfshare +"partnershare"+partnershare);
							// if(ssfshare<partnershare){
								 partnershare=ssfshare;
							// }
								
							 JournalVoucherBean jvbean = new JournalVoucherBean();							 
							 			 
								jvbean.setAccountCode("50070007");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(voyage);
								jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
								jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
								jvbean.setSubAccountCode("");
								jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
								jvbean.setNarration("System JV Cost Allocation - "+ voyage );
								jvbean.setSlNo(1);					
							 
								jvbean.setTcDebitAmount(partnershare);
								jvbean.setTcCreditAmount(0);
								jvbean.setBcDebitAmount(partnershare);
								jvbean.setBcCreditAmount(0);
								list.add(jvbean);
								
								jvbean = new JournalVoucherBean();							 
								jvbean.setAccountCode("20010004");
								jvbean.setCurrency("USD");
								jvbean.setExchangeRate(1);
								jvbean.setVoyageCode(voyage);
								jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
								jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
								jvbean.setSubAccountCode(subgroupaccount);
								jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
								jvbean.setNarration("System JV Cost Allocation - "+ voyage );
								jvbean.setSlNo(2);							   
								jvbean.setTcDebitAmount(0);
								jvbean.setTcCreditAmount(partnershare);
								jvbean.setBcDebitAmount(0);
								jvbean.setBcCreditAmount(partnershare);
								
								
								list.add(jvbean);
								
								SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
								String sCurrentdate = jvDate;
								dto.setDataOfIssue(sCurrentdate);
								dto.setNarration("System JV Cost Allocation - "+ voyage );
								dto.setTables(list);
								rbean=objJournalVoucherDAO.saveJournalVoucherData(dto, userId);

						 }
					 }else{
						 JournalVoucherBean jvbean = new JournalVoucherBean();
							double share=totalsh/3;
							double xclshare=0;
							double oelshare=0;
							double ssfshare=0;
							if(checkDoubleData(String.valueOf(row.get("xcljvshare")))==33){
								xclshare=totalsh/3;
							}else{
								xclshare=totalsh*(checkDoubleData(String.valueOf(row.get("xcljvshare")))/100);
							}if(checkDoubleData(String.valueOf(row.get("oeljvshare")))==33){
								oelshare=totalsh/3;
							}else{
								oelshare=totalsh*(checkDoubleData(String.valueOf(row.get("oeljvshare")))/100);
							}if(checkDoubleData(String.valueOf(row.get("ssfjvshare")))==33){
								ssfshare=totalsh/3;
							}else{
								ssfshare=totalsh*(checkDoubleData(String.valueOf(row.get("ssfjvshare")))/100);
							}
							
							//ssfshare=oelshare+xclshare;
						 
							jvbean.setAccountCode("20010004");
							jvbean.setCurrency("USD");
							jvbean.setExchangeRate(1);
							jvbean.setVoyageCode(voyage);
							jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
							jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
							jvbean.setSubAccountCode(checkNullValue(String.valueOf(row.get("xclaccounthead"))));
							jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
							jvbean.setNarration("System JV Cost Allocation - "+ voyage );
							jvbean.setSlNo(1);
							
							jvbean.setTcDebitAmount(xclshare);
							jvbean.setTcCreditAmount(0);
							jvbean.setBcDebitAmount(xclshare);
							jvbean.setBcCreditAmount(0);

							list.add(jvbean);
							
							jvbean = new JournalVoucherBean();							 
							jvbean.setAccountCode("20010004");
							jvbean.setCurrency("USD");
							jvbean.setExchangeRate(1);
							jvbean.setVoyageCode(voyage);
							jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
							jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
							jvbean.setSubAccountCode(checkNullValue(String.valueOf(row.get("oelaccounthead"))));
							jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
							jvbean.setNarration("System JV Cost Allocation - "+ voyage );
							jvbean.setSlNo(2);							   
							jvbean.setTcDebitAmount(oelshare);
							jvbean.setTcCreditAmount(0);
							jvbean.setBcDebitAmount(oelshare);
							jvbean.setBcCreditAmount(0);

							list.add(jvbean);
							
							
							jvbean = new JournalVoucherBean();							 
							jvbean.setAccountCode("50070007");
							jvbean.setCurrency("USD");
							jvbean.setExchangeRate(1);
							jvbean.setVoyageCode(voyage);
							jvbean.setVesselCode(checkNullValue(String.valueOf(row.get("vesselname"))));
							jvbean.setSectorCode(checkNullValue(String.valueOf(row.get("sector_id"))));
							jvbean.setSubAccountCode("");
							jvbean.setCompanyCode(checkNullValue(String.valueOf(row.get("companyId"))));
							jvbean.setNarration("System JV Cost Allocation - "+ voyage );
							jvbean.setSlNo(3);		
							System.out.println(share*2);
							share=share*2;								 
							jvbean.setTcDebitAmount(0);
							jvbean.setTcCreditAmount(oelshare+xclshare);
							jvbean.setBcDebitAmount(0);
							jvbean.setBcCreditAmount(oelshare+xclshare);

							list.add(jvbean);
							
						//	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
							String sCurrentdate = jvDate;
							dto.setDataOfIssue(sCurrentdate);
							dto.setNarration("System JV Cost Allocation - "+ voyage );
							dto.setTables(list);
							rbean=	objJournalVoucherDAO.saveJournalVoucherData(dto, userId);
							int iTemp = jdbcTemplate.update(JointVoucherReportQueryUtil.INSERT_JV,
									new Object[] {voyage,total });
						
							
					 }
						 
							System.out.println("Estimates JV Posting"+rbean.getJournalNo());
							int iTemp1 = jdbcTemplate.update(JointVoucherReportQueryUtil.UPDATE_JV_NO_IN_ESTIMATES,
									new Object[] {rbean.getJournalNo(),voyage.trim() });	

						
					 }else{
						 alert ="Jv Already exist for voyage ."+voyage;
							bean.setMessage(alert);
							bean.setSuccess(false);
							return bean;
						 
					 }
					
				}
			}
			bean.setMessage(rbean.getJournalNo()+ alert );
			bean.setCode(rbean.getJournalNo());
			bean.setSuccess(true);
			return bean;
	 }catch(Exception e){
		 e.printStackTrace();
		 alert =" Unable to generate JV "+ e.getMessage();
		 bean.setMessage(alert);
			bean.setSuccess(false);
			return bean;
	 }
	}


}