package com.feedertech.master.territorySales;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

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

import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.territory.TerritoryBean;
import com.feedertech.master.territory.TerritoryQueryUtil;
import com.feedertech.master.user.UserDetail;



@Repository
@Transactional
public class TerritorySalesDAOImp implements TerritorySalesDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(TerritorySalesDAOImp.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;

	
	@Override
	public TerritorySalesResultBean getList(TerritorySalesBean bean) {
		TerritorySalesResultBean resultbean = new TerritorySalesResultBean();
		List<TerritorySalesBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		TerritoryBean userbean = new TerritoryBean();
		
		try {
			
			if(bean.getLocation() == null) {
				bean.setLocation("");
			}
		
			if(bean.getPropertyCode().equalsIgnoreCase("AC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_AC_PORT,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId());
			
				bean.setLocation(userbean.getLocation());
			}
			else if(bean.getPropertyCode().equalsIgnoreCase("CC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_CC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId());				
				
				bean.setCountry(userbean.getCountry());
				
			}else if(bean.getPropertyCode().equalsIgnoreCase("RC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_RC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId(),userDetails.getUserId(),userDetails.getUserId());
				
				bean.setRegion(userbean.getRegion());
				
				
			}else if(bean.getPropertyCode().equalsIgnoreCase("LC")) {
				
				userbean = jdbcTemplate.queryForObject(TerritoryQueryUtil.GET_TERRITORY_USERRIGHTS_LIST_LC,
						new BeanPropertyRowMapper<TerritoryBean>(TerritoryBean.class),userDetails.getUserId());
				
				bean.setLocation(userbean.getLocation());
			}
			
			list = jdbcTemplate.query(TerritorySalesQueryUtil.LIST(bean),
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));		
				
				resultbean.setList(list);


		} catch (Exception e) {
			e.printStackTrace();
		}

		// TODO Auto-generated method stub
		return resultbean;
	}

	
	@Override
	public TerritorySalesBean insert(TerritorySalesBean bean) throws Exception {
		Boolean isSuccess = false;
		// TODO Auto-generated method stub
		TerritorySalesBean beanlist = new TerritorySalesBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String localNo="";				
			
			localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_no, String.class);
	
			String tsheadcode  = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.INSERT_HDR, new Object[] {localNo,
					bean.getRegion(),bean.getToRegion(),bean.getCountry(), bean.getTocountry(), bean.getYear(),bean.getMonth()
					,userDetails.getUserId(), bean.getTerritoryCode(),bean.getPolregion()}, String.class);
			
			bean.setTsCode(tsheadcode);
			
			/*int tsCode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.SELECT_DTL_COUNT, Integer.class,new Object[] {bean.getRegion(), bean.getToRegion(), bean.getCountry(), 
					bean.getTerritoryCode(), bean.getPol(), bean.getYear(), bean.getMonth()});  
			
			if(tsCode>0) {
				jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_OUTLOOK_DTL, bean.getTsCode());
			}*/
			
			 for (Map.Entry<String, List<LocalDtlBean>> outLookMap : bean.getOutLookMapForTerritory().entrySet()) {
				 for (int i=0; i<outLookMap.getValue().size(); i++ ) {
					 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
				 jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_DTL, bean.getTsCode(), outLookMap.getKey(), outLookMap.getValue().get(i).getPod(), outLookMap.getValue().get(i).getD20teus(),outLookMap.getValue().get(i).getD40teus(), 
						 outLookMap.getValue().get(i).getR40teus(), outLookMap.getValue().get(i).getTotteus(), outLookMap.getValue().get(i).getD20(), outLookMap.getValue().get(i).getD40(), outLookMap.getValue().get(i).getR40(),
						 outLookMap.getValue().get(i).getTotrev(), outLookMap.getValue().get(i).getCostd20(), outLookMap.getValue().get(i).getCostd40(), outLookMap.getValue().get(i).getCostr40(), outLookMap.getValue().get(i).getCosttotrev()); 
					 }
			 }
			}
			
			isSuccess = true;
			beanlist.setIsSuccess(isSuccess);
			}catch (DataAccessException e) {
				e.printStackTrace();
				isSuccess = false;
				beanlist.setMessage("Error in save :" + e.getMessage());
			}
			return beanlist;
		}

	/*for (LocalDtlBean dtl : bean.getLocalDtl()) {	
		
		for(LocalDtlBean dtlBean:dtl.getRatings()){
			
			int tsCode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.SELECT_DTL_COUNT, Integer.class,new Object[]
					{localNo,dtlBean.getPod(),dtl.getCustomer()});  
			
			if(tsCode>0) {
				
				if(dtlBean.getRev()!=null) {
					int i = jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_Rev,
							dtlBean.getRev(),localNo,dtlBean.getPod(), dtl.getCustomer());
				}if(dtlBean.getRev1()!=null) {
					int x = jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_Rev1,
							dtlBean.getRev1(),localNo,dtlBean.getPod(), dtl.getCustomer());
				}if(dtlBean.getTeus1()!=null) {
					int y = jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_Teus1,
							dtlBean.getTeus1(),localNo,dtlBean.getPod(), dtl.getCustomer());
				}
				
				
			}else {
				if(dtlBean.getRev()!=null || dtlBean.getTeus()!=null) {
					int i = jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_DTL,
							localNo,dtlBean.getPod(),
							dtlBean.getTeus(),dtlBean.getRev(), dtl.getCustomer());
				}
				
				
				
			}
			
		}
		
		

	}*/
	

	@Override
	public TerritorySalesResultBean getExcelDetails(TerritorySalesBean inputBean) {
		TerritorySalesResultBean resultbean = new TerritorySalesResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
		
			//Getting list page details 
			resultbean.setList(jdbcTemplate.query(TerritorySalesQueryUtil.LIST(inputBean),
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class)));
			
			List<Map<String,List<TerritorySalesBean>>> detailList = new ArrayList<>();
			
			for(TerritorySalesBean territorySalesBean:resultbean.getList()) {
				Map<String,List<TerritorySalesBean>>  detailListMap = new HashMap<>();
				
				detailListMap.put("podList", jdbcTemplate.query(TerritorySalesQueryUtil.POD_LISTExcel(inputBean),
						new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class)));
				
				List<TerritorySalesBean> bean = new ArrayList<>();
				bean.add(edit(territorySalesBean.getTsCode()));
				
				detailListMap.put("editList",bean);
				detailList.add(detailListMap);
				
			}
			resultbean.setExcelDataList(detailList);
			
			//String terrName = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_SALES_PERSON_NAME_BY_TERRITORY_CODE,String.class, new Object[] {inputBean.getTerritoryCode()});
			////System.out.println(terrName);
			
				
				// Old Excel Func
			
				/*
				 * String terrName = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.
				 * GET_SALES_PERSON_NAME_BY_TERRITORY_CODE,String.class, new Object[]
				 * {inputBean.getTerritoryCode()}); //System.out.println(terrName);
				 * 
				 * podList = jdbcTemplate.query(TerritorySalesQueryUtil.POD_LIST(inputBean), new
				 * BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class)); String
				 * podlist = "";
				 * 
				 * for(TerritorySalesBean territorySalesBeanPod:podList){
				 * 
				 * podlist += "\""+territorySalesBeanPod.getPod()+"\" character varying,"; }
				 * List rows =
				 * jdbcTemplate.queryForList(TerritorySalesQueryUtil.TEU_REV_LIST(inputBean,
				 * podlist.substring(0, podlist.length() - 1)));
				 * 
				 * resultbean.setPodList(podList); resultbean.setCustomerAndTeus(rows);
				 * resultbean.setCustomer(terrName);
				 */

		} catch (Exception e) {
			e.printStackTrace();
		}

		// TODO Auto-generated method stub
		return resultbean;
	}


	@Override
	public TerritorySalesBean edit(String blNo) throws Exception {
		TerritorySalesBean bean = new TerritorySalesBean();
		
		List<LocalDtlBean> lCommonUtilityBean = new ArrayList<LocalDtlBean>();
		HashMap<String, Object> map = new HashMap();
		List<TerritorySalesBean> AllocationList= new ArrayList<TerritorySalesBean>();
		
		try {
			bean = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.EDIT_HDR,
							new Object[] { blNo },
							new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
			
			lCommonUtilityBean = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_PORTWISE_EDIT,  
					new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), blNo);
			
			
			List<Map<String, Object>> podList = jdbcTemplate.queryForList(
					TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_POD_LIST_1, bean.getToRegion());
			
						 
			Map<String, List<LocalDtlBean>> outLookMap = new HashMap<>();
			List<LocalDtlBean> portList = null;
			for(LocalDtlBean dtlBean : lCommonUtilityBean) {
				if(outLookMap.containsKey(dtlBean.getCustomer())) {
					portList = outLookMap.get(dtlBean.getCustomer());
					portList.add(dtlBean);
				}else {
					portList = new ArrayList<LocalDtlBean>();
					portList.add(dtlBean);					
				}
				outLookMap.put(dtlBean.getCustomer(), portList);
			}
			
			  map.put("podList", podList);
			  map.put("outLookMap", outLookMap);
			  
			  ////Allocation
			    String Query = " select * from vw_get_territory_allocation_outlook('"+bean.getPolregion()+"','"+bean.getYear()+"','"+bean.getMonth()+"','"+bean.getTerritorycode()+"') ";
				
				String Query1 = " select * from vw_get_territory_outlook_otherreg('"+bean.getPolregion()+"','"+bean.getYear()+"','"+bean.getMonth()+"','"+bean.getTerritorycode()+"') ";
              
				String Query2 = " select * from vw_get_terr_allocation_outlook_variance('"+bean.getPolregion()+"','"+bean.getYear()+"','"+bean.getMonth()+"','"+bean.getTerritorycode()+"','"+""+"') ";

               //System.out.println(Query);
               //System.out.println(Query1);
               //System.out.println(Query2);
                 
               AllocationList = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_ALLOCATION,  
   					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class), bean.getPolregion(),bean.getYear(),bean.getMonth(),bean.getTerritoryCode(),bean.getToRegion());
              
				//List<TerritorySalesBean> AllocationList = jdbcTemplate.query(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				List<TerritorySalesBean> OtherRegionList = jdbcTemplate.query(Query1,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				List<TerritorySalesBean> VarianceList = jdbcTemplate.query(Query2,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));

				 Map<String, List<TerritorySalesBean>> outLookMapAllocation = new HashMap<>();
     			List<TerritorySalesBean> portList1 = null;
     			
				for(TerritorySalesBean objbean : AllocationList) {
    				if(outLookMapAllocation.containsKey(objbean.getTerrcode())) {
    					portList1 = outLookMapAllocation.get(objbean.getTerrcode());
    					portList1.add(objbean);
    				}else {
    					portList1 = new ArrayList<TerritorySalesBean>();
    					portList1.add(objbean);					
    				}
    				outLookMapAllocation.put(objbean.getTerrcode(), portList1);
    			}
    			
    			map.put("outLookMapAllocation", outLookMapAllocation);
    		    bean.setOutLookMapAllocation(outLookMapAllocation);
				//bean.setAllocationList(AllocationList);
				bean.setOtherRegionList(OtherRegionList);
				bean.setVarianceList(VarianceList);
				
			    bean.setOutLookMapForTerritory(outLookMap);
			    bean.setOutlookPodList(podList);

		}catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bean;
	}


	@Override
	public TerritorySalesBean update(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		Boolean isSuccess = false;
		TerritorySalesBean beanlist = new TerritorySalesBean();
	       UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
				int dlt = jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_DTL_ROW,bean.getTsCode());
				
			
				if (dlt>0) {
					
					 for (Map.Entry<String, List<LocalDtlBean>> outLookMap : bean.getOutLookMapForTerritory().entrySet()) {
						 for (int i=0; i<outLookMap.getValue().size(); i++ ) {
							 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
						 jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_DTL, bean.getTsCode(), outLookMap.getKey(), outLookMap.getValue().get(i).getPod(), outLookMap.getValue().get(i).getD20teus(),outLookMap.getValue().get(i).getD40teus(), 
								 outLookMap.getValue().get(i).getR40teus(), outLookMap.getValue().get(i).getTotteus(), outLookMap.getValue().get(i).getD20(), outLookMap.getValue().get(i).getD40(), outLookMap.getValue().get(i).getR40(),
								 outLookMap.getValue().get(i).getTotrev(), outLookMap.getValue().get(i).getCostd20(), outLookMap.getValue().get(i).getCostd40(), outLookMap.getValue().get(i).getCostr40(), outLookMap.getValue().get(i).getCosttotrev()); 
							 }
					 }
				}
					
			
			}
		
			UserLog userLog = userlogDao.userLogForUpdate(beanlist, bean, bean.getCode(), userDetails.getUserId());

			isSuccess = true;
			beanlist.setIsSuccess(isSuccess);
		}catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			beanlist.setMessage("Error in update :" + e.getMessage());
		}	
		return beanlist;
	}


	@Override
	public TerritorySalesBean delete(String no) {
		TerritorySalesBean bean = new TerritorySalesBean();
		 
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			int j= jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_DTL_ROW,no);
			int i= jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_HDR_ROW, no);
			UserLog userLog = userlogDao.userLogForDelete(bean,no,  userDetails.getUserId());
			isSuccess = true;
			bean.setIsSuccess(isSuccess);
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setIsSuccess(isSuccess);
			bean.setMessage("Error in Delete :" + e.getMessage());
		}
		return bean;
	}


	@Override
	public List<SelectivityBean> territoryList(String region) {
		List<SelectivityBean> territoryList = new ArrayList<>();
		try {
			String territoyQuery = "select territory_code as id,territory_code as text from territory  where region = '"+ region + "' and is_active=true ";
			//System.out.println("territoySalesQuery : " + territoyQuery);
			territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return territoryList;

	}


	@Override
	public HashMap getTerritoryPortCodePair(TerritorySalesBean tsbean) {
		List<LocalDtlBean> lCommonUtilityBean = new ArrayList<LocalDtlBean>();
		HashMap<String, Object> map = new HashMap();	
		try {
			
		
			if (tsbean.getMonthval().equals("1"))
				tsbean.setMonth("01");
    		else if  (tsbean.getMonthval().equals("2"))
    			tsbean.setMonth("02");
    		else if (tsbean.getMonthval().equals("3"))
    			tsbean.setMonth("03");
        	else if (tsbean.getMonthval().equals("4"))
        		tsbean.setMonth("04");
            else if (tsbean.getMonthval().equals("5"))
            	tsbean.setMonth("05");
            else if (tsbean.getMonthval().equals("6"))
            	tsbean.setMonth("06");
            else if (tsbean.getMonthval().equals("7"))
            	tsbean.setMonth("07");
            else if (tsbean.getMonthval().equals("8"))
            	tsbean.setMonth("08");
            else if (tsbean.getMonthval().equals("9"))
            	tsbean.setMonth("09");
            else if (tsbean.getMonthval().equals("10"))
            	tsbean.setMonth("10");
            else if (tsbean.getMonthval().equals("11"))
            	tsbean.setMonth("11");
            else if (tsbean.getMonthval().equals("12"))
            	tsbean.setMonth("12");
			
			/*Integer monthval = Integer.parseInt(tsbean.getMonthval()) + 1;
			if (monthval == 13) {
				monthval = 1;
			}
			String month = monthval.toString();*/
			int countRev = 0;
			  countRev = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.SELECT_REV_COUNT, Integer.class,new Object[] {tsbean.getPolregion(), tsbean.getYear(),tsbean.getMonth()}); 
			
			int countval = 0;
			countval = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.SELECT_DTL_COUNT, Integer.class,new Object[] {tsbean.getRegion(), tsbean.getToRegion(), tsbean.getCountry(), 
					tsbean.getTerritoryCode(), tsbean.getPolregion(), tsbean.getYear(),tsbean.getMonth()}); 
					
			lCommonUtilityBean = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_PORTWISE,  
					new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getPolregion(), tsbean.getTerritoryCode(), tsbean.getToRegion(), tsbean.getMonth(), tsbean.getYear());
			
			List<Map<String, Object>> podList = jdbcTemplate.queryForList(
					TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_POD_LIST_1, tsbean.getToRegion());
			
						 
			Map<String, List<LocalDtlBean>> outLookMap = new HashMap<>();
			List<LocalDtlBean> portList = null;
			for(LocalDtlBean dtlBean : lCommonUtilityBean) {
				if(outLookMap.containsKey(dtlBean.getCustomer())) {
					portList = outLookMap.get(dtlBean.getCustomer());
					portList.add(dtlBean);
				}else {
					portList = new ArrayList<LocalDtlBean>();
					portList.add(dtlBean);					
				}
				outLookMap.put(dtlBean.getCustomer(), portList);
			}
			/*List<LocalDtlBean> portList1 = null;
			outLookMap.put("Total", portList1);*/
			
			
			  map.put("podList", podList);
			  map.put("outLookMap", outLookMap);
			  map.put("count", countval);
			  map.put("countRev", countRev);
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in getPort", e);
		}
		return map;
	}

	
	@Override
	public List getTerritoryPortCode(String no) {
		List lCommonUtilityBean = new ArrayList();
		try {
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(
			"select port_code as id, concat(port_code,'-',port_desc) as text  from port_master where country_ID = ? order by port_code asc\r\n" + 
			""
					, no);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				bean.setPortCode((String) row.get("id"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			LOGGER.error("Error in getPort", e);
		}
		return lCommonUtilityBean;
	}
	
	
	
	
	
	@Override
	public List<TerritorySummaryReport> getTerritorSummaryReport(TerritorySalesBean tsbean) {

		List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		DecimalFormat df_obj = new DecimalFormat("#.###");

		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_territory_SummaryList,new Object [] {tsbean.getRegion(), tsbean.getCountry(), tsbean.getPolregionTs2(), tsbean.getTerritoryCode(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getCustCode());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
				if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
				if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd20()) + Double.parseDouble(summaryReport.getSEArd20()) + Double.parseDouble(summaryReport.getSArd20()) + Double.parseDouble(summaryReport.getMErd20()) + Double.parseDouble(summaryReport.getRSrd20()) + Double.parseDouble(summaryReport.getEArd20()) + Double.parseDouble(summaryReport.getMEDrd20()))));
					summaryReport.setTOTLrd40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd40h()) + Double.parseDouble(summaryReport.getSEArd40h()) + Double.parseDouble(summaryReport.getSArd40h()) + Double.parseDouble(summaryReport.getMErd40h()) + Double.parseDouble(summaryReport.getRSrd40h()) + Double.parseDouble(summaryReport.getEArd40h()) + Double.parseDouble(summaryReport.getMEDrd40h()))));
					summaryReport.setTOTLrr40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArr40h()) + Double.parseDouble(summaryReport.getSEArr40h()) + Double.parseDouble(summaryReport.getSArr40h()) + Double.parseDouble(summaryReport.getMErr40h()) + Double.parseDouble(summaryReport.getRSrr40h()) + Double.parseDouble(summaryReport.getEArr40h()) +Double.parseDouble(summaryReport.getMEDrr40h()))));
					summaryReport.setTOTLrusd(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArusd()) + Double.parseDouble(summaryReport.getSEArusd()) + Double.parseDouble(summaryReport.getSArusd()) + Double.parseDouble(summaryReport.getMErusd()) + Double.parseDouble(summaryReport.getRSrusd()) + Double.parseDouble(summaryReport.getEArusd()) + Double.parseDouble(summaryReport.getMEDrusd()))));
					
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	
	}
	
	
	@Override
	public List<TerritorySummaryReport> getLocationSummaryReport(TerritorySalesBean tsbean) {

		List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		DecimalFormat df_obj = new DecimalFormat("#.###");

		
		try {
			
			if(tsbean.getRegion() == null) {
				tsbean.setRegion("");
			}
			if(tsbean.getCountry() == null) {
				tsbean.setCountry("");
			}
			if(tsbean.getPolregion() == null) {
				tsbean.setPolregion("");
			}
			if(tsbean.getMonth() == null) {
				tsbean.setMonth("");
			}
			if(tsbean.getYear() == null) {
				tsbean.setYear("");
			}
			
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_Location_SummaryList,new Object[] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getPolregion(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getTerritorycode());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
                if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(String.valueOf(df_obj.format(Double.valueOf(summaryReport.getNArd20()) + Double.valueOf(summaryReport.getSEArd20()) + Double.valueOf(summaryReport.getSArd20()) + Double.valueOf(summaryReport.getMErd20()) + Double.valueOf(summaryReport.getRSrd20()) + Double.valueOf(summaryReport.getEArd20()) + Double.valueOf(summaryReport.getMEDrd20()))));
					summaryReport.setTOTLrd40h(String.valueOf(df_obj.format(Double.valueOf(summaryReport.getNArd40h()) + Double.valueOf(summaryReport.getSEArd40h()) + Double.valueOf(summaryReport.getSArd40h()) + Double.valueOf(summaryReport.getMErd40h()) + Double.valueOf(summaryReport.getRSrd40h()) + Double.valueOf(summaryReport.getEArd40h()) + Double.valueOf(summaryReport.getMEDrd40h()))));
					summaryReport.setTOTLrr40h(String.valueOf(df_obj.format(Double.valueOf(summaryReport.getNArr40h()) + Double.valueOf(summaryReport.getSEArr40h()) + Double.valueOf(summaryReport.getSArr40h()) + Double.valueOf(summaryReport.getMErr40h()) + Double.valueOf(summaryReport.getRSrr40h()) + Double.valueOf(summaryReport.getEArr40h()) +Double.valueOf(summaryReport.getMEDrr40h()))));
					summaryReport.setTOTLrusd(String.valueOf(df_obj.format(Double.valueOf(summaryReport.getNArusd()) + Double.valueOf(summaryReport.getSEArusd()) + Double.valueOf(summaryReport.getSArusd()) + Double.valueOf(summaryReport.getMErusd()) + Double.valueOf(summaryReport.getRSrusd()) + Double.valueOf(summaryReport.getEArusd()) + Double.valueOf(summaryReport.getMEDrusd()))));
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	
	}
	
	
	
	
	@Override
	public List<TerritorySummaryReport> getCountryTerritorySummaryReport(TerritorySalesBean tsbean) {

		List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_CountryTerritory_SummaryList,new Object [] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getPolcode());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
                if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(eastArr[4]);
					summaryReport.setTOTLrd40h(eastArr[5]);
					summaryReport.setTOTLrr40h(eastArr[6]);
					summaryReport.setTOTLrusd(eastArr[7]);
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	
	}
	
	
	@Override
	public List<TerritorySummaryReport> getCountryToRegionSummaryReport(TerritorySalesBean tsbean) {

		List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		DecimalFormat df_obj = new DecimalFormat("#.###");

		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_CountryToRegion_SummaryList,new Object[] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getCountry());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
                if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd20()) + Double.parseDouble(summaryReport.getSEArd20()) + Double.parseDouble(summaryReport.getSArd20()) + Double.parseDouble(summaryReport.getMErd20()) + Double.parseDouble(summaryReport.getRSrd20()) + Double.parseDouble(summaryReport.getEArd20()) + Double.parseDouble(summaryReport.getMEDrd20()))));
					summaryReport.setTOTLrd40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd40h()) + Double.parseDouble(summaryReport.getSEArd40h()) + Double.parseDouble(summaryReport.getSArd40h()) + Double.parseDouble(summaryReport.getMErd40h()) + Double.parseDouble(summaryReport.getRSrd40h()) + Double.parseDouble(summaryReport.getEArd40h()) + Double.parseDouble(summaryReport.getMEDrd40h()))));
					summaryReport.setTOTLrr40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArr40h()) + Double.parseDouble(summaryReport.getSEArr40h()) + Double.parseDouble(summaryReport.getSArr40h()) + Double.parseDouble(summaryReport.getMErr40h()) + Double.parseDouble(summaryReport.getRSrr40h()) + Double.parseDouble(summaryReport.getEArr40h()) +Double.parseDouble(summaryReport.getMEDrr40h()))));
					summaryReport.setTOTLrusd(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArusd()) + Double.parseDouble(summaryReport.getSEArusd()) + Double.parseDouble(summaryReport.getSArusd()) + Double.parseDouble(summaryReport.getMErusd()) + Double.parseDouble(summaryReport.getRSrusd()) + Double.parseDouble(summaryReport.getEArusd()) + Double.parseDouble(summaryReport.getMEDrusd()))));
					
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	
	}
	
	
	@Override
	public List<TerritorySummaryReport> getRegionToRegionSummaryReport(TerritorySalesBean tsbean) {

		List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		DecimalFormat df_obj = new DecimalFormat("#.###");

		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_RegionToRegion_SummaryList,new Object[] {tsbean.getRegion(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getRegioncode());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
				if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
                if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd20()) + Double.parseDouble(summaryReport.getSEArd20()) + Double.parseDouble(summaryReport.getSArd20()) + Double.parseDouble(summaryReport.getMErd20()) + Double.parseDouble(summaryReport.getRSrd20()) + Double.parseDouble(summaryReport.getEArd20()) + Double.parseDouble(summaryReport.getMEDrd20()))));
					summaryReport.setTOTLrd40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd40h()) + Double.parseDouble(summaryReport.getSEArd40h()) + Double.parseDouble(summaryReport.getSArd40h()) + Double.parseDouble(summaryReport.getMErd40h()) + Double.parseDouble(summaryReport.getRSrd40h()) + Double.parseDouble(summaryReport.getEArd40h()) + Double.parseDouble(summaryReport.getMEDrd40h()))));
					summaryReport.setTOTLrr40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArr40h()) + Double.parseDouble(summaryReport.getSEArr40h()) + Double.parseDouble(summaryReport.getSArr40h()) + Double.parseDouble(summaryReport.getMErr40h()) + Double.parseDouble(summaryReport.getRSrr40h()) + Double.parseDouble(summaryReport.getEArr40h()) +Double.parseDouble(summaryReport.getMEDrr40h()))));
					summaryReport.setTOTLrusd(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArusd()) + Double.parseDouble(summaryReport.getSEArusd()) + Double.parseDouble(summaryReport.getSArusd()) + Double.parseDouble(summaryReport.getMErusd()) + Double.parseDouble(summaryReport.getRSrusd()) + Double.parseDouble(summaryReport.getEArusd()) + Double.parseDouble(summaryReport.getMEDrusd()))));
					
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	
	}


	@Override
	public TerritorySalesResultBean getSummaryList(TerritorySalesBean bean) {
		TerritorySalesResultBean resultbean = new TerritorySalesResultBean();
		List<TerritorySalesBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
		
				list = jdbcTemplate.query(TerritorySalesQueryUtil.SUMMARYLIST(bean, userDetails.getUserId()),
						new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				
				List<Map<String,Object>> summaryList = new ArrayList<>();
				
				for(TerritorySalesBean territorySalesBean:list) {
					Map<String,Object> map=new HashMap<>();
					map.put("customer", territorySalesBean.getCustomer());
					String[] naStrMEArray = territorySalesBean.getNA().split("-");
					map.put("naTeus", naStrMEArray[0]);
					map.put("naRev", naStrMEArray[1]);
					String[] seaStrArray = territorySalesBean.getSEA().split("-");
					map.put("seaTeus", seaStrArray[0]);
					map.put("seaRev", seaStrArray[1]);
					String[] saStrArray = territorySalesBean.getSA().split("-");
					map.put("saTeus", saStrArray[0]);
					map.put("saRev", saStrArray[1]);
					String[] meStrArray = territorySalesBean.getME().split("-");
					map.put("meTeus", meStrArray[0]);
					map.put("meRev", meStrArray[1]);
					
					String[] rsStrArray = territorySalesBean.getRS().split("-");
					map.put("rsTeus", rsStrArray[0]);
					map.put("rsRev", rsStrArray[1]);
					String[] eaStrArray = territorySalesBean.getEA().split("-");
					map.put("eaTeus", eaStrArray[0]);
					map.put("eaRev", eaStrArray[1]);
					
					summaryList.add(map);
				}
				
				resultbean.setSummaryList(summaryList);


		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultbean;
	}
	
	
	@Override
	public LinkedHashMap getTerritorSummaryReport1(TerritorySalesBean tsbean) {
		
		
		/*List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_territory_SummaryList,new Object [] {tsbean.getRegionTs1(),
			 tsbean.getCountryTs1(), tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(),tsbean.getYearTs1(),tsbean.getMonthTs1()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			*/

		List<LocalDtlBean> lCommonUtilityBean = new ArrayList<LocalDtlBean>();
		List<LocalDtlBean> regionList = new ArrayList<LocalDtlBean>();
		
		HashMap<String, Object> map = new HashMap();	
		
		LinkedHashMap<String, Map<String, List<LocalDtlBean>>> mapnew = new LinkedHashMap();
		
		try {
			List<LocalDtlBean> lCommonUtilityBean1 = new ArrayList<LocalDtlBean>();
			List<LocalDtlBean> lCommonUtilityBean2 = new ArrayList<LocalDtlBean>();
			List<LocalDtlBean> lCommonUtilityBean3 = new ArrayList<LocalDtlBean>();
			List<LocalDtlBean> lCommonUtilityBean4 = new ArrayList<LocalDtlBean>();
			List<LocalDtlBean> lCommonUtilityBean5 = new ArrayList<LocalDtlBean>();
			List<LocalDtlBean> lCommonUtilityBean6 = new ArrayList<LocalDtlBean>();
			List<LocalDtlBean> lCommonUtilityBean7 = new ArrayList<LocalDtlBean>();
					
			
		
			try {
			//NA
			lCommonUtilityBean1 = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE,  
						new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getRegionTs1(), tsbean.getCountryTs1(),
						tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(), tsbean.getYearTs1(), tsbean.getMonthTs1(), "FA");

				
				
							 
				Map<String, List<LocalDtlBean>> outLookMap1 = new LinkedHashMap<>();
				List<LocalDtlBean> portList1 = null;
				for(LocalDtlBean dtlBean : lCommonUtilityBean1) {
					if(outLookMap1.containsKey(dtlBean.getCustomerName())) {
						portList1 = outLookMap1.get(dtlBean.getCustomerName());
						portList1.add(dtlBean);
					}else {
						portList1 = new ArrayList<LocalDtlBean>();
						portList1.add(dtlBean);					
					}
					outLookMap1.put(dtlBean.getCustomerName(), portList1);
				}
		
			
			for (Map.Entry<String, List<LocalDtlBean>> outLookMap : outLookMap1.entrySet()) {
				
			 	int sumd20teu = 0;
				int sumd40teu =0;
				int sumr40teu =0;
				int sumtotteu =0;
				
				Double sumd20rev =0.0;
				Double sumd40rev =0.0;
				Double sumr40rev =0.0;
				Double sumtotrev =0.0;
				for (int i=0; i<outLookMap.getValue().size(); i++ ) {
					
					 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {					 
						
						 
						 sumd20teu+= outLookMap.getValue().get(i).getD20teus();
						 sumd40teu+= outLookMap.getValue().get(i).getD40teus();
						 sumr40teu+= outLookMap.getValue().get(i).getR40teus();
						 sumtotteu+= outLookMap.getValue().get(i).getTotteus();
						 
						 sumd20rev+= outLookMap.getValue().get(i).getD20();
						 sumd40rev+= outLookMap.getValue().get(i).getD40();
						 sumr40rev+= outLookMap.getValue().get(i).getR40();
						 sumtotrev+= outLookMap.getValue().get(i).getTotrev();
						 
					 }else {
						 outLookMap.getValue().get(i).setD20teus(sumd20teu);
						 outLookMap.getValue().get(i).setD40teus(sumd40teu);
						 outLookMap.getValue().get(i).setR40teus(sumr40teu);
						 outLookMap.getValue().get(i).setTotteus(sumtotteu);
						 
						 outLookMap.getValue().get(i).setD20(sumd20rev);
						 outLookMap.getValue().get(i).setD40(sumd40rev);
						 outLookMap.getValue().get(i).setR40(sumr40rev);
						 outLookMap.getValue().get(i).setTotrev(sumtotrev);
					 }
			
			 }
				
			}

				
				
				  mapnew.put("outLookMap1", outLookMap1);
				
				  
				  
				  //SEA
				  lCommonUtilityBean2 = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE,  
							new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getRegionTs1(), tsbean.getCountryTs1(),
							tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(), tsbean.getYearTs1(), tsbean.getMonthTs1(), "SEA");

					
								 
					Map<String, List<LocalDtlBean>> outLookMap2 = new LinkedHashMap<>();
					List<LocalDtlBean> portList2 = null;
					for(LocalDtlBean dtlBean : lCommonUtilityBean2) {
						if(outLookMap2.containsKey(dtlBean.getCustomerName())) {
							portList2 = outLookMap2.get(dtlBean.getCustomerName());
							portList2.add(dtlBean);
						}else {
							portList2 = new ArrayList<LocalDtlBean>();
							portList2.add(dtlBean);					
						}
						outLookMap2.put(dtlBean.getCustomerName(), portList2);
					}
					
					
					
					
					for (Map.Entry<String, List<LocalDtlBean>> outLookMap : outLookMap2.entrySet()) {
						
						int SEAd20teu = 0;
						int SEAd40teu =0;
						int SEAr40teu =0;
						int SEAtotteu =0;
						
						Double SEAd20rev =0.0;
						Double SEAd40rev =0.0;
						Double SEAr40rev =0.0;
						Double SEAtotrev =0.0;
						
						
						for (int i=0; i<outLookMap.getValue().size(); i++ ) {
							 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
								 
								 SEAd20teu+= outLookMap.getValue().get(i).getD20teus();
								 SEAd40teu+= outLookMap.getValue().get(i).getD40teus();
								 SEAr40teu+= outLookMap.getValue().get(i).getR40teus();
								 SEAtotteu+= outLookMap.getValue().get(i).getTotteus();
								 
								 SEAd20rev+= outLookMap.getValue().get(i).getD20();
								 SEAd40rev+= outLookMap.getValue().get(i).getD40();
								 SEAr40rev+= outLookMap.getValue().get(i).getR40();
								 SEAtotrev+= outLookMap.getValue().get(i).getTotrev();
								 
							 }else {
								 outLookMap.getValue().get(i).setD20teus(SEAd20teu);
								 outLookMap.getValue().get(i).setD40teus(SEAd40teu);
								 outLookMap.getValue().get(i).setR40teus(SEAr40teu);
								 outLookMap.getValue().get(i).setTotteus(SEAtotteu);
								 
								 outLookMap.getValue().get(i).setD20(SEAd20rev);
								 outLookMap.getValue().get(i).setD40(SEAd40rev);
								 outLookMap.getValue().get(i).setR40(SEAr40rev);
								 outLookMap.getValue().get(i).setTotrev(SEAtotrev);
							 }
					
					 }
						
					}
					
					
					  mapnew.put("outLookMap2", outLookMap2);
					 
					  //SA
					  lCommonUtilityBean3 = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE,  
								new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getRegionTs1(), tsbean.getCountryTs1(),
								tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(), tsbean.getYearTs1(), tsbean.getMonthTs1(), "SA");

				
						
									 
						Map<String, List<LocalDtlBean>> outLookMap3 = new LinkedHashMap<>();
						List<LocalDtlBean> portList3 = null;
						for(LocalDtlBean dtlBean : lCommonUtilityBean3) {
							if(outLookMap3.containsKey(dtlBean.getCustomerName())) {
								portList3 = outLookMap3.get(dtlBean.getCustomerName());
								portList3.add(dtlBean);
							}else {
								portList3 = new ArrayList<LocalDtlBean>();
								portList3.add(dtlBean);					
							}
							outLookMap3.put(dtlBean.getCustomerName(), portList3);
						}
						
						
						
						
						for (Map.Entry<String, List<LocalDtlBean>> outLookMap : outLookMap3.entrySet()) {
							
							int SAd20teu = 0;
							int SAd40teu =0;
							int SAr40teu =0;
							int SAtotteu =0;
							
							Double SAd20rev =0.0;
							Double SAd40rev =0.0;
							Double SAr40rev =0.0;
							Double SAtotrev =0.0;
							
							
							for (int i=0; i<outLookMap.getValue().size(); i++ ) {
								 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
									 
									 SAd20teu+= outLookMap.getValue().get(i).getD20teus();
									 SAd40teu+= outLookMap.getValue().get(i).getD40teus();
									 SAr40teu+= outLookMap.getValue().get(i).getR40teus();
									 SAtotteu+= outLookMap.getValue().get(i).getTotteus();
									 
									 SAd20rev+= outLookMap.getValue().get(i).getD20();
									 SAd40rev+= outLookMap.getValue().get(i).getD40();
									 SAr40rev+= outLookMap.getValue().get(i).getR40();
									 SAtotrev+= outLookMap.getValue().get(i).getTotrev();
									 
								 }else {
									 outLookMap.getValue().get(i).setD20teus(SAd20teu);
									 outLookMap.getValue().get(i).setD40teus(SAd40teu);
									 outLookMap.getValue().get(i).setR40teus(SAr40teu);
									 outLookMap.getValue().get(i).setTotteus(SAtotteu);
									 
									 outLookMap.getValue().get(i).setD20(SAd20rev);
									 outLookMap.getValue().get(i).setD40(SAd40rev);
									 outLookMap.getValue().get(i).setR40(SAr40rev);
									 outLookMap.getValue().get(i).setTotrev(SAtotrev);
								 }
						
						 }
							
						}
						
						  mapnew.put("outLookMap3", outLookMap3);
						  
						//ME
						  lCommonUtilityBean4 = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE,  
									new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getRegionTs1(), tsbean.getCountryTs1(),
									tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(), tsbean.getYearTs1(), tsbean.getMonthTs1(), "ME");

					
							
										 
							Map<String, List<LocalDtlBean>> outLookMap4 = new LinkedHashMap<>();
							List<LocalDtlBean> portList4 = null;
							for(LocalDtlBean dtlBean : lCommonUtilityBean4) {
								if(outLookMap4.containsKey(dtlBean.getCustomerName())) {
									portList4 = outLookMap4.get(dtlBean.getCustomerName());
									portList4.add(dtlBean);
								}else {
									portList4 = new ArrayList<LocalDtlBean>();
									portList4.add(dtlBean);					
								}
								outLookMap4.put(dtlBean.getCustomerName(), portList4);
							}
							
							
							
							for (Map.Entry<String, List<LocalDtlBean>> outLookMap : outLookMap4.entrySet()) {
								
								int MEd20teu = 0;
								int MEd40teu =0;
								int MEr40teu =0;
								int MEtotteu =0;
								
								Double MEd20rev =0.0;
								Double MEd40rev =0.0;
								Double MEr40rev =0.0;
								Double MEtotrev =0.0;
								
								
								for (int i=0; i<outLookMap.getValue().size(); i++ ) {
									 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
										 
										 MEd20teu+= outLookMap.getValue().get(i).getD20teus();
										 MEd40teu+= outLookMap.getValue().get(i).getD40teus();
										 MEr40teu+= outLookMap.getValue().get(i).getR40teus();
										 MEtotteu+= outLookMap.getValue().get(i).getTotteus();
										 
										 MEd20rev+= outLookMap.getValue().get(i).getD20();
										 MEd40rev+= outLookMap.getValue().get(i).getD40();
										 MEr40rev+= outLookMap.getValue().get(i).getR40();
										 MEtotrev+= outLookMap.getValue().get(i).getTotrev();
										 
									 }else {
										 outLookMap.getValue().get(i).setD20teus(MEd20teu);
										 outLookMap.getValue().get(i).setD40teus(MEd40teu);
										 outLookMap.getValue().get(i).setR40teus(MEr40teu);
										 outLookMap.getValue().get(i).setTotteus(MEtotteu);
										 
										 outLookMap.getValue().get(i).setD20(MEd20rev);
										 outLookMap.getValue().get(i).setD40(MEd40rev);
										 outLookMap.getValue().get(i).setR40(MEr40rev);
										 outLookMap.getValue().get(i).setTotrev(MEtotrev);
									 }
							
							 }
								
							}
							
							  mapnew.put("outLookMap4", outLookMap4);
							
							  
							  
					//RS
							  lCommonUtilityBean5 = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE,  
										new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getRegionTs1(), tsbean.getCountryTs1(),
										tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(), tsbean.getYearTs1(), tsbean.getMonthTs1(), "RS");

								
											 
								Map<String, List<LocalDtlBean>> outLookMap5 = new LinkedHashMap<>();
								List<LocalDtlBean> portList5 = null;
								for(LocalDtlBean dtlBean : lCommonUtilityBean5) {
									if(outLookMap5.containsKey(dtlBean.getCustomerName())) {
										portList5 = outLookMap5.get(dtlBean.getCustomerName());
										portList5.add(dtlBean);
									}else {
										portList5 = new ArrayList<LocalDtlBean>();
										portList5.add(dtlBean);					
									}
									outLookMap5.put(dtlBean.getCustomerName(), portList5);
								}
								
								
								
								for (Map.Entry<String, List<LocalDtlBean>> outLookMap : outLookMap5.entrySet()) {
									
									
									int RSd20teu = 0;
									int RSd40teu =0;
									int RSr40teu =0;
									int RStotteu =0;
									
									Double RSd20rev =0.0;
									Double RSd40rev =0.0;
									Double RSr40rev =0.0;
									Double RStotrev =0.0;
									
									
									for (int i=0; i<outLookMap.getValue().size(); i++ ) {
										 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
											 
											 RSd20teu+= outLookMap.getValue().get(i).getD20teus();
											 RSd40teu+= outLookMap.getValue().get(i).getD40teus();
											 RSr40teu+= outLookMap.getValue().get(i).getR40teus();
											 RStotteu+= outLookMap.getValue().get(i).getTotteus();
											 
											 RSd20rev+= outLookMap.getValue().get(i).getD20();
											 RSd40rev+= outLookMap.getValue().get(i).getD40();
											 RSr40rev+= outLookMap.getValue().get(i).getR40();
											 RStotrev+= outLookMap.getValue().get(i).getTotrev();
											 
										 }else {
											 outLookMap.getValue().get(i).setD20teus(RSd20teu);
											 outLookMap.getValue().get(i).setD40teus(RSd40teu);
											 outLookMap.getValue().get(i).setR40teus(RSr40teu);
											 outLookMap.getValue().get(i).setTotteus(RStotteu);
											 
											 outLookMap.getValue().get(i).setD20(RSd20rev);
											 outLookMap.getValue().get(i).setD40(RSd40rev);
											 outLookMap.getValue().get(i).setR40(RSr40rev);
											 outLookMap.getValue().get(i).setTotrev(RStotrev);
										 }
								
								 }
									
								}
								
								
								
								  mapnew.put("outLookMap5", outLookMap5);
								
								  
					//EA
								  lCommonUtilityBean6 = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE,  
											new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getRegionTs1(), tsbean.getCountryTs1(),
											tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(), tsbean.getYearTs1(), tsbean.getMonthTs1(), "EA");

								
									
												 
									Map<String, List<LocalDtlBean>> outLookMap6 = new LinkedHashMap<>();
									List<LocalDtlBean> portList6 = null;
									List<LocalDtlBean> portListt = null;

									LocalDtlBean dtlBeantest =  new  LocalDtlBean ();
									
									for(LocalDtlBean dtlBean : lCommonUtilityBean6) {

										if(outLookMap6.containsKey(dtlBean.getCustomerName()) ) {
											portList6 = outLookMap6.get(dtlBean.getCustomerName());
											portList6.add(dtlBean);
										}else {
											portList6 = new ArrayList<LocalDtlBean>();
											portList6.add(dtlBean);					
										}
									
										outLookMap6.put(dtlBean.getCustomerName(), portList6);
									}
									
									
									
									for (Map.Entry<String, List<LocalDtlBean>> outLookMap : outLookMap6.entrySet()) {
										
										int EAd20teu = 0;
										int EAd40teu =0;
										int EAr40teu =0;
										int EAtotteu =0;
										
										Double EAd20rev =0.0;
										Double EAd40rev =0.0;
										Double EAr40rev =0.0;
										Double EAtotrev =0.0;
										
										
										for (int i=0; i<outLookMap.getValue().size(); i++ ) {
											 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
												 
												 EAd20teu+= outLookMap.getValue().get(i).getD20teus();
												 EAd40teu+= outLookMap.getValue().get(i).getD40teus();
												 EAr40teu+= outLookMap.getValue().get(i).getR40teus();
												 EAtotteu+= outLookMap.getValue().get(i).getTotteus();
												 
												 EAd20rev+= outLookMap.getValue().get(i).getD20();
												 EAd40rev+= outLookMap.getValue().get(i).getD40();
												 EAr40rev+= outLookMap.getValue().get(i).getR40();
												 EAtotrev+= outLookMap.getValue().get(i).getTotrev();
												 
											 }else {
												 outLookMap.getValue().get(i).setD20teus(EAd20teu);
												 outLookMap.getValue().get(i).setD40teus(EAd40teu);
												 outLookMap.getValue().get(i).setR40teus(EAr40teu);
												 outLookMap.getValue().get(i).setTotteus(EAtotteu);
												 
												 outLookMap.getValue().get(i).setD20(EAd20rev);
												 outLookMap.getValue().get(i).setD40(EAd40rev);
												 outLookMap.getValue().get(i).setR40(EAr40rev);
												 outLookMap.getValue().get(i).setTotrev(EAtotrev);
											 }
									
									 }
										
									}
									
									  mapnew.put("outLookMap6", outLookMap6);
									
									  
						//MED
									  
									  lCommonUtilityBean7 = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARYPORTWISE,  
												new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), tsbean.getRegionTs1(), tsbean.getCountryTs1(),
												tsbean.getPolregionTs1(), tsbean.getTerritoryCodeTs1(), tsbean.getYearTs1(), tsbean.getMonthTs1(), "MED");

										
										
													 
										Map<String, List<LocalDtlBean>> outLookMap7 = new LinkedHashMap<>();
										List<LocalDtlBean> portList7 = null;
										for(LocalDtlBean dtlBean : lCommonUtilityBean7) {
											if(outLookMap7.containsKey(dtlBean.getCustomerName())) {
												portList7 = outLookMap7.get(dtlBean.getCustomerName());
												portList7.add(dtlBean);
											}else {
												portList7 = new ArrayList<LocalDtlBean>();
												portList7.add(dtlBean);					
											}
											outLookMap7.put(dtlBean.getCustomerName(), portList7);
										}
										
										
										
										
										for (Map.Entry<String, List<LocalDtlBean>> outLookMap : outLookMap7.entrySet()) {
											
											int MEDd20teu = 0;
											int MEDd40teu =0;
											int MEDr40teu =0;
											int MEDtotteu =0;
											
											Double MEDd20rev =0.0;
											Double MEDd40rev =0.0;
											Double MEDr40rev =0.0;
											Double MEDtotrev =0.0;
											
											
											for (int i=0; i<outLookMap.getValue().size(); i++ ) {
												 if(!outLookMap.getValue().get(i).getPod().equalsIgnoreCase("TOTAL LOADING")) {
													 
													 MEDd20teu+= outLookMap.getValue().get(i).getD20teus();
													 MEDd40teu+= outLookMap.getValue().get(i).getD40teus();
													 MEDr40teu+= outLookMap.getValue().get(i).getR40teus();
													 MEDtotteu+= outLookMap.getValue().get(i).getTotteus();
													 
													 MEDd20rev+= outLookMap.getValue().get(i).getD20();
													 MEDd40rev+= outLookMap.getValue().get(i).getD40();
													 MEDr40rev+= outLookMap.getValue().get(i).getR40();
													 MEDtotrev+= outLookMap.getValue().get(i).getTotrev();
													 
												 }else {
													 outLookMap.getValue().get(i).setD20teus(MEDd20teu);
													 outLookMap.getValue().get(i).setD40teus(MEDd40teu);
													 outLookMap.getValue().get(i).setR40teus(MEDr40teu);
													 outLookMap.getValue().get(i).setTotteus(MEDtotteu);
													 
													 outLookMap.getValue().get(i).setD20(MEDd20rev);
													 outLookMap.getValue().get(i).setD40(MEDd40rev);
													 outLookMap.getValue().get(i).setR40(MEDr40rev);
													 outLookMap.getValue().get(i).setTotrev(MEDtotrev);
												 }
										
										 }
											
										}
										
										
										  mapnew.put("outLookMap7", outLookMap7);
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in getPort", e);
		}
		}
		catch (DataAccessException e) {
			LOGGER.error("Error in getPort", e);
		}
		
		return mapnew;
		
			
			
	}
	
	
///// Territory_summarry_EXPORT EXCEL
	@Override
	public List<TerritorySummaryReport> TerritorySummaryexportExcel(TerritorySalesBean inputBean) {
           List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_territory_SummaryList,new Object [] {inputBean.getRegion(), inputBean.getCountry(), inputBean.getPolregionTs2(), inputBean.getTerritoryCode(),inputBean.getYear(),inputBean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getCustCode());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
				if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
				if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(eastArr[4]);
					summaryReport.setTOTLrd40h(eastArr[5]);
					summaryReport.setTOTLrr40h(eastArr[6]);
					summaryReport.setTOTLrusd(eastArr[7]);
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	}
	
	  
	 ///// Location Summary Export excel 
	@Override
	public List<TerritorySummaryReport> LocationSummaryExportExcel (TerritorySalesBean tsbean) {

		List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		try {
			

			if(tsbean.getRegion() == null) {
				tsbean.setRegion("");
			}
			if(tsbean.getCountry() == null) {
				tsbean.setCountry("");
			}
			if(tsbean.getPolregion() == null) {
				tsbean.setPolregion("");
			}
			if(tsbean.getMonth() == null) {
				tsbean.setMonth("");
			}
			if(tsbean.getYear() == null) {
				tsbean.setYear("");
			}
			
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_Location_SummaryList,new Object[] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getPolregion(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getTerritorycode());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
				if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
				
                if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(eastArr[4]);
					summaryReport.setTOTLrd40h(eastArr[5]);
					summaryReport.setTOTLrr40h(eastArr[6]);
					summaryReport.setTOTLrusd(eastArr[7]);
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	
	}
	 

	/////  Country Territory Summary exportExcel
	@Override
	public List<TerritorySummaryReport> CountryTerritorySummaryexportExcel(TerritorySalesBean tsbean) {

          List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_CountryTerritory_SummaryList,new Object [] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getPolcode());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("-");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("-");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("-");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("-");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("-");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("-");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				
if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("-");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
                if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("-");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(eastArr[4]);
					summaryReport.setTOTLrd40h(eastArr[5]);
					summaryReport.setTOTLrr40h(eastArr[6]);
					summaryReport.setTOTLrusd(eastArr[7]);
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
	
	}
	
	
	/////  Country To Region Summary export Excel
	@Override
	public List<TerritorySummaryReport> CountryToRegionSummaryexportExcel(TerritorySalesBean tsbean) {
     
List<TerritorySummaryReport> summaryList = new ArrayList<>();
		
		try {
			
			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_CountryToRegion_SummaryList,new Object[] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getYear(),tsbean.getMonth()},
					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
			
			
			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
				summaryReport.setCustcode(territorySalesBean.getCountry());
				
				if(territorySalesBean.getEastafrica()!=null) {
					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
					summaryReport.setEAod20(eastArr[0]);
					summaryReport.setEAod40h(eastArr[1]);
					summaryReport.setEAor40h(eastArr[2]);
					summaryReport.setEAotues(eastArr[3]);
					
					summaryReport.setEArd20(eastArr[4]);
					summaryReport.setEArd40h(eastArr[5]);
					summaryReport.setEArr40h(eastArr[6]);
					summaryReport.setEArusd(eastArr[7]);
				}
				else {
					
					summaryReport.setEAod20("0");
					summaryReport.setEAod40h("0");
					summaryReport.setEAor40h("0");
					summaryReport.setEAotues("0");
					
					summaryReport.setEArd20("0");
					summaryReport.setEArd40h("0");
					summaryReport.setEArr40h("0");
					summaryReport.setEArusd("0");
				}
				
				if(territorySalesBean.getMiddleeast()!=null) {
					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
					summaryReport.setMEod20(eastArr[0]);
					summaryReport.setMEod40h(eastArr[1]);
					summaryReport.setMEor40h(eastArr[2]);
					summaryReport.setMEotues(eastArr[3]);
					
					summaryReport.setMErd20(eastArr[4]);
					summaryReport.setMErd40h(eastArr[5]);
					summaryReport.setMErr40h(eastArr[6]);
					summaryReport.setMErusd(eastArr[7]);
					
				}
				
				else {
					
					summaryReport.setMEod20("0");
					summaryReport.setMEod40h("0");
					summaryReport.setMEor40h("0");
					summaryReport.setMEotues("0");
					
					summaryReport.setMErd20("0");
					summaryReport.setMErd40h("0");
					summaryReport.setMErr40h("0");
					summaryReport.setMErusd("0");
				}
				
				
				if(territorySalesBean.getNorthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
					summaryReport.setNAod20(eastArr[0]);
					summaryReport.setNAod40h(eastArr[1]);
					summaryReport.setNAor40h(eastArr[2]);
					summaryReport.setNAotues(eastArr[3]);
					
					summaryReport.setNArd20(eastArr[4]);
					summaryReport.setNArd40h(eastArr[5]);
					summaryReport.setNArr40h(eastArr[6]);
					summaryReport.setNArusd(eastArr[7]);
					
				}
				else {
					
					summaryReport.setNAod20("0");
					summaryReport.setNAod40h("0");
					summaryReport.setNAor40h("0");
					summaryReport.setNAotues("0");
					
					summaryReport.setNArd20("0");
					summaryReport.setNArd40h("0");
					summaryReport.setNArr40h("0");
					summaryReport.setNArusd("0");
					
				}
				
				
				
				if(territorySalesBean.getRedsea()!= null) {
					
					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
					summaryReport.setRSod20(eastArr[0]);
					summaryReport.setRSod40h(eastArr[1]);
					summaryReport.setRSor40h(eastArr[2]);
					summaryReport.setRSotues(eastArr[3]);
					
					summaryReport.setRSrd20(eastArr[4]);
					summaryReport.setRSrd40h(eastArr[5]);
					summaryReport.setRSrr40h(eastArr[6]);
					summaryReport.setRSrusd(eastArr[7]);	
					
				}
				else {
					summaryReport.setRSod20("0");
					summaryReport.setRSod40h("0");
					summaryReport.setRSor40h("0");
					summaryReport.setRSotues("0");
					
					summaryReport.setRSrd20("0");
					summaryReport.setRSrd40h("0");
					summaryReport.setRSrr40h("0");
					summaryReport.setRSrusd("0");
					
				}
				
				
				if(territorySalesBean.getSouthasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
					summaryReport.setSAod20(eastArr[0]);
					summaryReport.setSAod40h(eastArr[1]);
					summaryReport.setSAor40h(eastArr[2]);
					summaryReport.setSAotues(eastArr[3]);
					
					summaryReport.setSArd20(eastArr[4]);
					summaryReport.setSArd40h(eastArr[5]);
					summaryReport.setSArr40h(eastArr[6]);
					summaryReport.setSArusd(eastArr[7]);
					
					
				}else {
					summaryReport.setSAod20("0");
					summaryReport.setSAod40h("0");
					summaryReport.setSAor40h("0");
					summaryReport.setSAotues("0");
					
					summaryReport.setSArd20("0");
					summaryReport.setSArd40h("0");
					summaryReport.setSArr40h("0");
					summaryReport.setSArusd("0");
					
					
				}
				if(territorySalesBean.getSoutheastasia()!= null) {
					
					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
					summaryReport.setSEAod20(eastArr[0]);
					summaryReport.setSEAod40h(eastArr[1]);
					summaryReport.setSEAor40h(eastArr[2]);
					summaryReport.setSEAotues(eastArr[3]);
					
					summaryReport.setSEArd20(eastArr[4]);
					summaryReport.setSEArd40h(eastArr[5]);
					summaryReport.setSEArr40h(eastArr[6]);
					summaryReport.setSEArusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setSEAod20("0");
					summaryReport.setSEAod40h("0");
					summaryReport.setSEAor40h("0");
					summaryReport.setSEAotues("0");
					
					summaryReport.setSEArd20("0");
					summaryReport.setSEArd40h("0");
					summaryReport.setSEArr40h("0");
					summaryReport.setSEArusd("0");
					
				}
				if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
                if(territorySalesBean.getTotalloading()!=null) {
					
					
					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
					summaryReport.setTOTLod20(eastArr[0]);
					summaryReport.setTOTLod40h(eastArr[1]);
					summaryReport.setTOTLor40h(eastArr[2]);
					summaryReport.setTOTLotues(eastArr[3]);
					
					summaryReport.setTOTLrd20(eastArr[4]);
					summaryReport.setTOTLrd40h(eastArr[5]);
					summaryReport.setTOTLrr40h(eastArr[6]);
					summaryReport.setTOTLrusd(eastArr[7]);
					
					
				}
				else {
					
					summaryReport.setTOTLod20("0");
					summaryReport.setTOTLod40h("0");
					summaryReport.setTOTLor40h("0");
					summaryReport.setTOTLotues("0");
					
					summaryReport.setTOTLrd20("0");
					summaryReport.setTOTLrd40h("0");
					summaryReport.setTOTLrr40h("0");
					summaryReport.setTOTLrusd("0");
					
				}
				

					
				summaryList.add(summaryReport);
			}
			
			
		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		
		return summaryList;
          
	
	}
	
	
          /////   Region To Region Summary export Excel
     @Override
     public List<TerritorySummaryReport> RegionToRegionexportExcelDAO(TerritorySalesBean tsbean) {
    	 List<TerritorySummaryReport> summaryList = new ArrayList<>();
 		
 		try {
 			
 			List<TerritorySalesBean> territorySummaryList = jdbcTemplate.query(TerritorySalesQueryUtil.get_RegionToRegion_SummaryList,new Object[] {tsbean.getRegion(),tsbean.getYear(),tsbean.getMonth()},
 					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
 			
 			
 			for(TerritorySalesBean territorySalesBean:territorySummaryList) {
 				TerritorySummaryReport summaryReport = new TerritorySummaryReport();
 				summaryReport.setCustcode(territorySalesBean.getRegioncode());
 				
 				if(territorySalesBean.getEastafrica()!=null) {
 					String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
 					summaryReport.setEAod20(eastArr[0]);
 					summaryReport.setEAod40h(eastArr[1]);
 					summaryReport.setEAor40h(eastArr[2]);
 					summaryReport.setEAotues(eastArr[3]);
 					
 					summaryReport.setEArd20(eastArr[4]);
 					summaryReport.setEArd40h(eastArr[5]);
 					summaryReport.setEArr40h(eastArr[6]);
 					summaryReport.setEArusd(eastArr[7]);
 				}
 				else {
 					
 					summaryReport.setEAod20("0");
 					summaryReport.setEAod40h("0");
 					summaryReport.setEAor40h("0");
 					summaryReport.setEAotues("0");
 					
 					summaryReport.setEArd20("0");
 					summaryReport.setEArd40h("0");
 					summaryReport.setEArr40h("0");
 					summaryReport.setEArusd("0");
 				}
 				
 				if(territorySalesBean.getMiddleeast()!=null) {
 					String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
 					summaryReport.setMEod20(eastArr[0]);
 					summaryReport.setMEod40h(eastArr[1]);
 					summaryReport.setMEor40h(eastArr[2]);
 					summaryReport.setMEotues(eastArr[3]);
 					
 					summaryReport.setMErd20(eastArr[4]);
 					summaryReport.setMErd40h(eastArr[5]);
 					summaryReport.setMErr40h(eastArr[6]);
 					summaryReport.setMErusd(eastArr[7]);
 					
 				}
 				
 				else {
 					
 					summaryReport.setMEod20("0");
 					summaryReport.setMEod40h("0");
 					summaryReport.setMEor40h("0");
 					summaryReport.setMEotues("0");
 					
 					summaryReport.setMErd20("0");
 					summaryReport.setMErd40h("0");
 					summaryReport.setMErr40h("0");
 					summaryReport.setMErusd("0");
 				}
 				
 				
 				if(territorySalesBean.getNorthasia()!= null) {
 					
 					String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
 					summaryReport.setNAod20(eastArr[0]);
 					summaryReport.setNAod40h(eastArr[1]);
 					summaryReport.setNAor40h(eastArr[2]);
 					summaryReport.setNAotues(eastArr[3]);
 					
 					summaryReport.setNArd20(eastArr[4]);
 					summaryReport.setNArd40h(eastArr[5]);
 					summaryReport.setNArr40h(eastArr[6]);
 					summaryReport.setNArusd(eastArr[7]);
 					
 				}
 				else {
 					
 					summaryReport.setNAod20("0");
 					summaryReport.setNAod40h("0");
 					summaryReport.setNAor40h("0");
 					summaryReport.setNAotues("0");
 					
 					summaryReport.setNArd20("0");
 					summaryReport.setNArd40h("0");
 					summaryReport.setNArr40h("0");
 					summaryReport.setNArusd("0");
 					
 				}
 				
 				
 				
 				if(territorySalesBean.getRedsea()!= null) {
 					
 					String[] eastArr = territorySalesBean.getRedsea().split("\\|");
 					summaryReport.setRSod20(eastArr[0]);
 					summaryReport.setRSod40h(eastArr[1]);
 					summaryReport.setRSor40h(eastArr[2]);
 					summaryReport.setRSotues(eastArr[3]);
 					
 					summaryReport.setRSrd20(eastArr[4]);
 					summaryReport.setRSrd40h(eastArr[5]);
 					summaryReport.setRSrr40h(eastArr[6]);
 					summaryReport.setRSrusd(eastArr[7]);	
 					
 				}
 				else {
 					summaryReport.setRSod20("0");
 					summaryReport.setRSod40h("0");
 					summaryReport.setRSor40h("0");
 					summaryReport.setRSotues("0");
 					
 					summaryReport.setRSrd20("0");
 					summaryReport.setRSrd40h("0");
 					summaryReport.setRSrr40h("0");
 					summaryReport.setRSrusd("0");
 					
 				}
 				
 				
 				if(territorySalesBean.getSouthasia()!= null) {
 					
 					String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
 					summaryReport.setSAod20(eastArr[0]);
 					summaryReport.setSAod40h(eastArr[1]);
 					summaryReport.setSAor40h(eastArr[2]);
 					summaryReport.setSAotues(eastArr[3]);
 					
 					summaryReport.setSArd20(eastArr[4]);
 					summaryReport.setSArd40h(eastArr[5]);
 					summaryReport.setSArr40h(eastArr[6]);
 					summaryReport.setSArusd(eastArr[7]);
 					
 					
 				}else {
 					summaryReport.setSAod20("0");
 					summaryReport.setSAod40h("0");
 					summaryReport.setSAor40h("0");
 					summaryReport.setSAotues("0");
 					
 					summaryReport.setSArd20("0");
 					summaryReport.setSArd40h("0");
 					summaryReport.setSArr40h("0");
 					summaryReport.setSArusd("0");
 					
 					
 				}
 				if(territorySalesBean.getSoutheastasia()!= null) {
 					
 					String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
 					summaryReport.setSEAod20(eastArr[0]);
 					summaryReport.setSEAod40h(eastArr[1]);
 					summaryReport.setSEAor40h(eastArr[2]);
 					summaryReport.setSEAotues(eastArr[3]);
 					
 					summaryReport.setSEArd20(eastArr[4]);
 					summaryReport.setSEArd40h(eastArr[5]);
 					summaryReport.setSEArr40h(eastArr[6]);
 					summaryReport.setSEArusd(eastArr[7]);	
 					
 				}
 				else {
 					
 					summaryReport.setSEAod20("0");
 					summaryReport.setSEAod40h("0");
 					summaryReport.setSEAor40h("0");
 					summaryReport.setSEAotues("0");
 					
 					summaryReport.setSEArd20("0");
 					summaryReport.setSEArd40h("0");
 					summaryReport.setSEArr40h("0");
 					summaryReport.setSEArusd("0");
 					
 				}
 				
 				if(territorySalesBean.getMediterrian()!= null) {
					
					String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
					summaryReport.setMEDod20(eastArr[0]);
					summaryReport.setMEDod40h(eastArr[1]);
					summaryReport.setMEDor40h(eastArr[2]);
					summaryReport.setMEDotues(eastArr[3]);
					
					summaryReport.setMEDrd20(eastArr[4]);
					summaryReport.setMEDrd40h(eastArr[5]);
					summaryReport.setMEDrr40h(eastArr[6]);
					summaryReport.setMEDrusd(eastArr[7]);	
					
				}
				else {
					
					summaryReport.setMEDod20("0");
					summaryReport.setMEDod40h("0");
					summaryReport.setMEDor40h("0");
					summaryReport.setMEDotues("0");
					
					summaryReport.setMEDrd20("0");
					summaryReport.setMEDrd40h("0");
					summaryReport.setMEDrr40h("0");
					summaryReport.setMEDrusd("0");
					
				}
                 if(territorySalesBean.getTotalloading()!=null) {
 					
 					
 					String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
 					summaryReport.setTOTLod20(eastArr[0]);
 					summaryReport.setTOTLod40h(eastArr[1]);
 					summaryReport.setTOTLor40h(eastArr[2]);
 					summaryReport.setTOTLotues(eastArr[3]);
 					
 					summaryReport.setTOTLrd20(eastArr[4]);
 					summaryReport.setTOTLrd40h(eastArr[5]);
 					summaryReport.setTOTLrr40h(eastArr[6]);
 					summaryReport.setTOTLrusd(eastArr[7]);
 					
 					
 				}
 				else {
 					
 					summaryReport.setTOTLod20("0");
 					summaryReport.setTOTLod40h("0");
 					summaryReport.setTOTLor40h("0");
 					summaryReport.setTOTLotues("0");
 					
 					summaryReport.setTOTLrd20("0");
 					summaryReport.setTOTLrd40h("0");
 					summaryReport.setTOTLrr40h("0");
 					summaryReport.setTOTLrusd("0");
 					
 				}
 				

 					
 				summaryList.add(summaryReport);
 			}
 			
 			
 		} catch (DataAccessException e) {
 			LOGGER.error("Error in Get customerList", e);
 		}
 		
 		return summaryList;

    }


	
	//<!------------------------Upload Territory Outlook Revenue starts------------------------------!>


		@Override
		public TerritoryRevenueBean insertRev1(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
			
			  
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_revno, String.class);
				
			if (bean.getLocalDtl().size() > 0) {
				
				Integer count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_COUNT, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, Integer.class);
				
				if (count > 0) {
					String terrcode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_CODE, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, String.class);
				    
					jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR,  userDetails.getUserId(), terrcode);
					
					//jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR_FILE,bean.getFromDate(), terrcode);
					
				}
				jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_HDR,localNo,  bean.getLocalDtl().get(0).getPol(),
			    bean.getLocalDtl().get(0).getOrgRegion(),bean.getLocalDtl().get(0).getOrgCountry(), bean.getLocalDtl().get(0).getDestRegion(), userDetails.getUserId(),bean.getFromDate(),bean.getToDate());
				
				
				for (TerritoryRevenueBean dtl : bean.getLocalDtl()) {					
				
				
					jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_DTL,localNo, dtl.getPod().trim(), dtl.getDestRegion(), 
					dtl.getOfd20(), dtl.getOfd40(), dtl.getOfr40(),userDetails.getUserId());					
				}
			}

				UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);
				if (bean.getLocalDtl().size() > 0) {
				    beanlist.setPol(bean.getLocalDtl().get(0).getPol());
				}
				if(bean.getLocalNo()!=null) {
					StringJoiner joiner = new StringJoiner(",");
					joiner.add(bean.getLocalNo()); 
					joiner.add(localNo); 
                    String text = joiner.toString();
                    beanlist.setLocalNo(text); 
                    
				}else {
					beanlist.setLocalNo(localNo);
				}
				
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				} 
				return beanlist;
		}


		@Override
		public TerritoryRevenueBean insertRev2(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_revno, String.class);
				
				
				
				if (bean.getLocalDtl().size() > 0) {
					
					
					Integer count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_COUNT, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, Integer.class);
					
					if (count > 0) {
						String terrcode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_CODE, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, String.class);
						
						jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR, userDetails.getUserId(), terrcode);
						
					}
					
					jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_HDR,localNo,  bean.getLocalDtl().get(0).getPol(), bean.getLocalDtl().get(0).getOrgRegion(), 
							bean.getLocalDtl().get(0).getOrgCountry(), bean.getLocalDtl().get(0).getDestRegion(), userDetails.getUserId(),bean.getFromDate(),bean.getToDate());
									
				
				for (TerritoryRevenueBean dtl : bean.getLocalDtl()) {
					
								
				jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_DTL,localNo,  dtl.getPod().trim(),dtl.getDestRegion(),dtl.getOfd20(), dtl.getOfd40(), dtl.getOfr40(),userDetails.getUserId());			
					
					}
				}
				UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);
				
				if (bean.getLocalDtl().size() > 0) {
				    beanlist.setPol(bean.getLocalDtl().get(0).getPol());
				}
				
				if(bean.getLocalNo()!=null) {
					StringJoiner joiner = new StringJoiner(",");
					joiner.add(bean.getLocalNo()); 
					joiner.add(localNo); 
                    String text = joiner.toString();
                    beanlist.setLocalNo(text);   
				}else {
					beanlist.setLocalNo(localNo);
				}
				
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
		}


		@Override
		public TerritoryRevenueBean insertRev3(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_revno, String.class);
				
				
				
				if (bean.getLocalDtl().size() > 0) {
					
					
					Integer count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_COUNT, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, Integer.class);
					
					if (count > 0) {
						String terrcode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_CODE, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, String.class);
						
						jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR,userDetails.getUserId(), terrcode);
						
					}
					
					jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_HDR,localNo,  bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getOrgRegion(),
					bean.getLocalDtl().get(0).getOrgCountry(), bean.getLocalDtl().get(0).getDestRegion(), userDetails.getUserId(),bean.getFromDate(),bean.getToDate());
					
				
				for (TerritoryRevenueBean dtl : bean.getLocalDtl()) {					
				
				
				jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_DTL,localNo,dtl.getPod().trim(),dtl.getDestRegion(),dtl.getOfd20(), dtl.getOfd40(), dtl.getOfr40(),userDetails.getUserId());			
					
					}
				}

				UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);
				
				if (bean.getLocalDtl().size() > 0) {
				    beanlist.setPol(bean.getLocalDtl().get(0).getPol());
				}
				
				if(bean.getLocalNo()!=null) {
					StringJoiner joiner = new StringJoiner(",");
					joiner.add(bean.getLocalNo()); 
					joiner.add(localNo); 
                    String text = joiner.toString();
                    beanlist.setLocalNo(text);     
				}else {
					beanlist.setLocalNo(localNo);
				}
				
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
		}


		@Override
		public TerritoryRevenueBean insertRev4(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_revno, String.class);
				
				
				
				if (bean.getLocalDtl().size() > 0) {
					
					
					Integer count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_COUNT, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, Integer.class);
					
					if (count > 0) {
						String terrcode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_CODE, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, String.class);
						
						jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR,userDetails.getUserId(), terrcode);
						
					}
					
					jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_HDR,localNo,  bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getOrgRegion(),
					bean.getLocalDtl().get(0).getOrgCountry(), bean.getLocalDtl().get(0).getDestRegion(), userDetails.getUserId(),bean.getFromDate(),bean.getToDate());
					
				
				for (TerritoryRevenueBean dtl : bean.getLocalDtl()) {					
				
				jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_DTL,localNo, dtl.getPod().trim(),dtl.getDestRegion(),dtl.getOfd20(), dtl.getOfd40(), dtl.getOfr40(),userDetails.getUserId());			
					
					}
				}
				UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);

				if (bean.getLocalDtl().size() > 0) {
				    beanlist.setPol(bean.getLocalDtl().get(0).getPol());
				}
				
				if(bean.getLocalNo()!=null) {
					StringJoiner joiner = new StringJoiner(",");
					joiner.add(bean.getLocalNo()); 
					joiner.add(localNo); 
                    String text = joiner.toString();
                    beanlist.setLocalNo(text);     
				}else {
					beanlist.setLocalNo(localNo);
				}
				
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
		}


		@Override
		public TerritoryRevenueBean insertRev5(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_revno, String.class);
				
				
				
				if (bean.getLocalDtl().size() > 0) {
					
					Integer count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_COUNT, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, Integer.class);
					
					if (count > 0) {
						String terrcode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_CODE, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, String.class);
						
						jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR, userDetails.getUserId(), terrcode);
						
					}
					
					jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_HDR,localNo,  bean.getLocalDtl().get(0).getPol(), bean.getLocalDtl().get(0).getOrgRegion(),
					bean.getLocalDtl().get(0).getOrgCountry(), bean.getLocalDtl().get(0).getDestRegion(), userDetails.getUserId(),bean.getFromDate(),bean.getToDate());
					
				for (TerritoryRevenueBean dtl : bean.getLocalDtl()) {					
				
				     jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_DTL,localNo,dtl.getPod().trim(),dtl.getDestRegion(),dtl.getOfd20(), dtl.getOfd40(), dtl.getOfr40(), userDetails.getUserId());			
					
					}
				}
				UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);

				if (bean.getLocalDtl().size() > 0) {
				    beanlist.setPol(bean.getLocalDtl().get(0).getPol());
				}
               
				if(bean.getLocalNo()!=null) {
					StringJoiner joiner = new StringJoiner(",");
					joiner.add(bean.getLocalNo()); 
					joiner.add(localNo); 
                    String text = joiner.toString();
                    beanlist.setLocalNo(text);     
				}else {
					beanlist.setLocalNo(localNo);
				}
				
				
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
		}


		@Override
		public TerritoryRevenueBean insertRev6(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_revno, String.class);
				
				
				
				if (bean.getLocalDtl().size() > 0) {
					
					
					Integer count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_COUNT, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, Integer.class);
					
					if (count > 0) {
						String terrcode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_CODE, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, String.class);
						
						jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR,  userDetails.getUserId(), terrcode);
						
					}
					
					
					jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_HDR,localNo,  bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getOrgRegion(), 
					bean.getLocalDtl().get(0).getOrgCountry(), bean.getLocalDtl().get(0).getDestRegion(), userDetails.getUserId(),bean.getFromDate(),bean.getToDate());
					
				for (TerritoryRevenueBean dtl : bean.getLocalDtl()) {				
				
				jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_DTL,localNo,  dtl.getPod().trim(),dtl.getDestRegion(),dtl.getOfd20(), dtl.getOfd40(), dtl.getOfr40(),userDetails.getUserId());			
					
					}
				}
				UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);

				if (bean.getLocalDtl().size() > 0) {
				    beanlist.setPol(bean.getLocalDtl().get(0).getPol());
				}
				
				if(bean.getLocalNo()!=null) {
					StringJoiner joiner = new StringJoiner(",");
					joiner.add(bean.getLocalNo()); 
					joiner.add(localNo); 
                    String text = joiner.toString();
                    beanlist.setLocalNo(text);     
					
				}else {
					beanlist.setLocalNo(localNo);
				}
				
				
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
		}

		
		@Override
		public TerritoryRevenueBean insertRev7(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.local_revno, String.class);
				
				
				
				if (bean.getLocalDtl().size() > 0) {
					
					
					Integer count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_COUNT, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, Integer.class);
					
					if (count > 0) {
						String terrcode = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_TERR_REV_CODE, new Object[] {bean.getLocalDtl().get(0).getPol(),bean.getLocalDtl().get(0).getDestRegion()}, String.class);
						
						jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_TERR_REV_HDR, userDetails.getUserId(), terrcode);
						
					}
					
					
					jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_HDR,localNo,  bean.getLocalDtl().get(0).getPol(), bean.getLocalDtl().get(0).getOrgRegion(), 
					bean.getLocalDtl().get(0).getOrgCountry(), bean.getLocalDtl().get(0).getDestRegion(), userDetails.getUserId(),bean.getFromDate(),bean.getToDate());
					
				for (TerritoryRevenueBean dtl : bean.getLocalDtl()) {				
				
				     jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_TERR_REV_DTL,localNo,dtl.getPod().trim(), dtl.getDestRegion(),dtl.getOfd20(), dtl.getOfd40(), dtl.getOfr40(), userDetails.getUserId());			
					
					}
				}
				UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);

				if (bean.getLocalDtl().size() > 0) {
				    beanlist.setPol(bean.getLocalDtl().get(0).getPol());
				}
				
				if(bean.getLocalNo()!=null) {
					StringJoiner joiner = new StringJoiner(",");
					joiner.add(bean.getLocalNo()); 
					joiner.add(localNo); 
                    String text = joiner.toString();
                    beanlist.setLocalNo(text);     
					
				}else {
					beanlist.setLocalNo(localNo);
				}
				
				
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
		}

		
		//<!--------------------------------Upload Territory Outlook Revenue ends------------------------------>
		

		@Override
		public TerritoryRevenueBean getTerritoryOutlookRevView(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			List<TerritoryRevenueBean> listval = new ArrayList<TerritoryRevenueBean>();
			TerritoryRevenueBean resbean = new TerritoryRevenueBean();
			try {
				
			 listval = jdbcTemplate.query(TerritorySalesQueryUtil.GET_REV_SEARCH_LIST,
						new Object[] { bean.getOrgRegion(), bean.getOrgCountry(), bean.getDestRegion(), bean.getPol(), bean.getPod() },						
						new BeanPropertyRowMapper<TerritoryRevenueBean>(TerritoryRevenueBean.class));
			 
			 resbean.setLocalDtl(listval);

			} catch (Exception e) {
				e.printStackTrace();
			}
			return resbean;
		}


		@Override
		public TerritoryRevenueBean updateRevOutlook(TerritoryRevenueBean bean) {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritoryRevenueBean beanlist = new TerritoryRevenueBean();
		       UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				for(TerritoryRevenueBean terrRev : bean.getLocalDtl()) {
					TerritoryRevenueBean outlook =new TerritoryRevenueBean();
				    String getPod=terrRev.getPod();
				   String[] splitPod= getPod.split("-");
				   String pod=splitPod[0].trim();
					
					outlook = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_D20R40D40,new BeanPropertyRowMapper<TerritoryRevenueBean>(TerritoryRevenueBean.class),
							new Object[] { terrRev.getPol(),pod });
					
					Double ofd20 = (double) 0;
					Double ofd40 = (double) 0;
					Double ofr40 = (double) 0;
					
					/*Double pold20 = (double) 0;
					Double pold40 = (double) 0;
					Double polr40 = (double) 0;
					
					Double podd20 = (double) 0;
					Double podd40 = (double) 0;
					Double podr40 = (double) 0;
					
					Double totd20 = (double) 0;
					Double totd40 = (double) 0;
					Double totr40 = (double) 0;*/
					
					if(String.valueOf(terrRev.getOfd20()) != null && !String.valueOf(terrRev.getOfd20()).isEmpty()) {
						ofd20 = Double.valueOf(terrRev.getOfd20());
					}
					if(String.valueOf(terrRev.getOfd40()) != null && !String.valueOf(terrRev.getOfd40()).isEmpty()) {
						ofd40 = Double.valueOf(terrRev.getOfd40());
					}
					if(String.valueOf(terrRev.getOfr40()) != null && !String.valueOf(terrRev.getOfr40()).isEmpty()) {
						ofr40 = Double.valueOf(terrRev.getOfr40());
					}
					
					
					Double oldOfd20 = (double) 0;
					Double oldOfd40 = (double) 0;
					Double oldOfr40 = (double) 0;
					/*
					Double oldPold20 = (double) 0;
					Double oldPold40 = (double) 0;
					Double oldPolr40 = (double) 0;
					
					Double oldPodd20 = (double) 0;
					Double oldPodd40 = (double) 0;
					Double oldPodr40 = (double) 0;
					
					Double oldTotd20 = (double) 0;
					Double oldTotd40 = (double) 0;
					Double oldTotr40 = (double) 0;*/
					
					if(outlook.getOldOfd20() != null && !String.valueOf(outlook.getOldOfd20()).isEmpty()) {
						oldOfd20 = Double.valueOf(outlook.getOldOfd20());
					}
					if(outlook.getOldOfd40() != null && !String.valueOf(outlook.getOldOfd40()).isEmpty()) {
						oldOfd40 = Double.valueOf(outlook.getOldOfd40());
					}
					if(outlook.getOldOfr40() != null && !String.valueOf(outlook.getOldOfr40()).isEmpty()) {
						oldOfr40 = Double.valueOf(outlook.getOldOfr40());
					}
										
					if(ofd20 != oldOfd20) {
						jdbcTemplate.update(TerritorySalesQueryUtil.update_ofd20, new Object[] {ofd20,pod, terrRev.getTerRev()});
					}
					if(ofd40 != oldOfd40) {
						jdbcTemplate.update(TerritorySalesQueryUtil.update_ofd40, new Object[] {ofd40,pod, terrRev.getTerRev()});
					}
					if(ofr40 != oldOfr40) {
						jdbcTemplate.update(TerritorySalesQueryUtil.update_ofr40, new Object[] {ofr40,pod, terrRev.getTerRev()});
					}
				}
				
				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);
			}catch (DataAccessException e) {
				e.printStackTrace();
				isSuccess = false;
				beanlist.setIsSuccess(isSuccess);
				beanlist.setMessage("Error in save :" + e.getMessage());
			}	
			return beanlist;
		}


		@Override
		public TerritoryRevenueBean insertFiles(String code, String originalFilename, String filepath,String pol,String seq,String fromDate,String toDate, String revMonth) {
			// TODO Auto-generated method stub
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			TerritoryRevenueBean bean = new TerritoryRevenueBean();
			try {
				
				jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_FILES, new Object[] {  code,originalFilename, filepath, userDetails.getUserId(),pol,seq,fromDate,toDate, revMonth });
				bean.setIsSuccess(true);
			} catch (Exception se) {
				se.printStackTrace();
				bean.setIsSuccess(false);
				throw se;
			}
			return bean;
		}
		
		@Override
		public List<TerritoryRevenueBean> getFileList() {

			List<TerritoryRevenueBean> bean = new ArrayList<TerritoryRevenueBean>();

			try {
				bean = jdbcTemplate.query(TerritorySalesQueryUtil.filelist,new BeanPropertyRowMapper<TerritoryRevenueBean>(TerritoryRevenueBean.class));

			} catch (Exception e) {
			    e.printStackTrace();

			}

			return bean;
		}
		
		
		@Override
		public List<TerritoryRevenueBean> getFileList1(TerritoryRevenueBean bean) {

			List<TerritoryRevenueBean> bean1 = new ArrayList<TerritoryRevenueBean>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
							
				
				if(bean.getPropCode().equalsIgnoreCase("CC")) {
					bean1 = jdbcTemplate.query(TerritorySalesQueryUtil.filelist_country,
							new BeanPropertyRowMapper<TerritoryRevenueBean>(TerritoryRevenueBean.class), new Object[] { bean.getValidFromDate(), bean.getValidToDate(), bean.getPol(),bean.getRegion(), bean.getCountry(),bean.getRevMonthLog(),bean.getTerrYear(),userDetails.getUserId()});
					
				}
				else if(bean.getPropCode().equalsIgnoreCase("AC")) {
					
					bean1 = jdbcTemplate.query(TerritorySalesQueryUtil.filelist_Agent,
							new BeanPropertyRowMapper<TerritoryRevenueBean>(TerritoryRevenueBean.class), new Object[] { bean.getValidFromDate(), bean.getValidToDate(), bean.getPol(),bean.getRegion(), bean.getCountry(),bean.getRevMonthLog(),bean.getTerrYear(),userDetails.getUserId()});
				}
                else if(bean.getPropCode().equalsIgnoreCase("RC")) {
                	bean1 = jdbcTemplate.query(TerritorySalesQueryUtil.filelist_Region,
							new BeanPropertyRowMapper<TerritoryRevenueBean>(TerritoryRevenueBean.class), new Object[] { bean.getValidFromDate(), bean.getValidToDate(), bean.getPol(),bean.getRegion(), bean.getCountry(),bean.getRevMonthLog(),bean.getTerrYear(),userDetails.getUserId()});
				}
							
				else {
				bean1 = jdbcTemplate.query(TerritorySalesQueryUtil.filelist1,
						new BeanPropertyRowMapper<TerritoryRevenueBean>(TerritoryRevenueBean.class), new Object[] {bean.getValidFromDate(), bean.getValidToDate(), bean.getPol(),bean.getRegion(), bean.getCountry(),bean.getRevMonthLog(),bean.getTerrYear()});
				
				}
			} catch (Exception e) {
			    e.printStackTrace();

			}

			return bean1;
		}
		
		
		
		@Override
		public TerritorySalesResultBean getTerritoryAllocationList(TerritorySalesBean bean) {
			TerritorySalesResultBean resultbean = new TerritorySalesResultBean();
			List<TerritorySalesBean> list = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
			
				 if(bean.getPropertyCode().equalsIgnoreCase("LC")) {
						
						list = jdbcTemplate.query(TerritorySalesQueryUtil.GET_LIST_LC,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class),bean.getPolregion());
					}
					else if(bean.getPropertyCode().equalsIgnoreCase("CC")) {
						
						list = jdbcTemplate.query(TerritorySalesQueryUtil.GET_LIST_CC,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class),userDetails.getUserId(), userDetails.getUserId(), userDetails.getUserId());

					}
					else if(bean.getPropertyCode().equalsIgnoreCase("AC")) {
						
						
						list = jdbcTemplate.query(TerritorySalesQueryUtil.GET_LIST_AC,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class),bean.getUserId(),bean.getUserId());

				    }
	                else if(bean.getPropertyCode().equalsIgnoreCase("RC")) {
						
						
						list = jdbcTemplate.query(TerritorySalesQueryUtil.GET_LIST_RC,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class),userDetails.getUserId(), userDetails.getUserId(), userDetails.getUserId());

				    }
					else {
						
						list = jdbcTemplate.query(TerritorySalesQueryUtil.GET_LIST,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
		
					}
					
					resultbean.setList(list);


			} catch (Exception e) {
				e.printStackTrace();
			}

			// TODO Auto-generated method stub
			return resultbean;
		}
		
		@Override
		public TerritorySalesResultBean getTerritorycodePair(TerritorySalesBean bean) {
			TerritorySalesResultBean resultbean = new TerritorySalesResultBean();
			List<TerritorySalesBean> list = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
			
				Integer Count = jdbcTemplate.queryForObject("select count(*) from territory_allocation_hdr where (null_or_empty('"+bean.getRegion()+"') or region ='"+bean.getRegion()+"') and (null_or_empty('"+bean.getMonth()+"') or month = '"+bean.getMonth()+"') and (null_or_empty('"+bean.getYear()+"') or year = '"+bean.getYear()+"') and (null_or_empty('"+bean.getCountry()+"') or country = '"+bean.getCountry()+"')and (null_or_empty('"+bean.getPolregion()+"') or pol = '"+bean.getPolregion()+"')",Integer.class);
				resultbean.setCount(Count);


			} catch (Exception e) {
				e.printStackTrace();
			}

			// TODO Auto-generated method stub
			return resultbean;
		}
		
		@Override
		public TerritorySalesBean viewOutlook(TerritorySalesBean no) throws Exception {
			TerritorySalesBean bean = new TerritorySalesBean();
			List<LocalDtlBean> territoryList = new ArrayList<>();

			try {
				
				
				String Query = "select * from territory_allocation_budget_dtl('"+no.getRegion()+"','"+no.getMonth()+"','"+no.getYear()+"','"+no.getCountry()+"','"+no.getPolregion()+"','"+no.getPodregion()+"')";
				
				
				/*String Query = "with t as ( select budget_code ,origin_country as country,concat(origin_country,'-',country_name) as countryName, pol, pod,"
						+ "	   case when con_type='D20' then round(dfteu_new,0) else 0 end as dfteuD20, "
						+ "	   case when con_type='D40H' then  round(dfteu_new,0) else 0  end as dfteuD40H, "
						+ "	   case when con_type='R40H' then  round(dfteu_new,0) else 0 end as dfteuR40H,"
					    + "	   case when con_type='D20' then round(revenue_new,0) else 0 end as revenueD20,"
						+ "	   case when con_type='D40H' then round(revenue_new,0) else 0 end as revenueD40H, "
						+ "	   case when con_type='R40H' then  round(revenue_new,0) else 0 end as revenueR40H "
					    + "  from budget_plan_dtl d join budget_plan_hdr on budget_plan =budget_code join country_master cm on country_code =origin_country "
						+ " where (null_or_empty('"+no.getRegion()+"') or region ='"+no.getRegion()+"') and (null_or_empty('"+no.getMonth()+"') or month = '"+no.getMonth()+"') "
						+ "   and (null_or_empty('"+no.getYear()+"') or year = '"+no.getYear()+"') "
						+ "   and (null_or_empty('"+no.getCountry()+"') or d.origin_country = '"+no.getCountry()+"')"
						+ "	  and (null_or_empty('"+no.getPolregion()+"') or d.pol = '"+no.getPolregion()+"') ) "
						+ " select string_agg(budget_code,',') as budgetCode,pol,country,countryName,sum(dfteuD20) dfteuD20, sum(dfteuD40H) dfteuD40H, sum(dfteuR40H) dfteuR40H,"
						+ " sum(revenueD20) revenueD20,sum(revenueD40H) revenueD40H, sum(revenueR40H) revenueR40H,sum(dfteuD20)+sum(dfteuD40H)+sum(dfteuR40H)  as totalTeus,sum(revenueD20)+sum(revenueD40H)+sum(revenueR40H)  as totalRev from t group by country,countryName,pol ";*/
						

				
				//System.out.println(Query);

						
				
				List<TerritorySalesBean> listBean = jdbcTemplate.query(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));

				String territoyQuery="";
				 territoyQuery = "select territory_code as territoryCode,\r\n" + 
				 		"                        concat(territory_code,'-',emp_name) as territoryName \r\n" + 
				 		"                 from territory \r\n" + 
				 		"                 join employee_master um on um.emp_id=territory_person  \r\n" + 
				 		"                 where location ~* '"+ no.getPolregion() + "' \r\n" + 
				 		"                 order by territory_code";
				//System.out.println("territoyQuery : " + territoyQuery);
				territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class));
				
//				if(territoryList.size()==0) {
//					 territoyQuery =" select territory_code as territorycode,concat(territory_code,'-',emp_name) as territoryName from territory join employee_master um on um.emp_id=territory_person  where country_code = '"+ no.getCountry() + "' order by territory_code";
//
//					//System.out.println("territoyQuery : " + territoyQuery);
//					territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class));
//						
//				}
				
				bean.setLocalDtls(listBean);
				bean.setTerritoryList(territoryList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		@Override
		public TerritorySalesBean getCount(TerritorySalesBean bean) throws Exception {
			TerritorySalesBean bean1 = new TerritorySalesBean();

			try {
				
				int polcount = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.POL_COUNT,new Object[] { bean.getRegion(), bean.getCountry(), bean.getYear(), bean.getMonth(),bean.getPolregion()},Integer.class);
				
				if(polcount>0) {
					bean.setIsSuccess(false);
					bean.setMessage(bean.getPolregion()+" is Already Exist..!! "+ "<br>" +" If you want to Add a New Record Please Remove the Exsiting Data.");
				}else {
				  int podcount = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.POD_COUNT,new Object[] { bean.getRegion(), bean.getCountry(), bean.getYear(), bean.getMonth(),bean.getPolregion(),bean.getPodregion()},Integer.class);
				
				  if(podcount>0) {
						bean.setIsSuccess(false);
						bean.setMessage(bean.getPolregion()+" and "+bean.getPodregion()+" is Already Exist..!! "+ "<br>" +" If you want to Add a New Record Please Remove the Exsiting Data.");
				   }else {
					   bean.setIsSuccess(true);  
				   }
				
				}
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		@Override
		public TerritorySalesBean getterritoryActList(TerritorySalesBean no) throws Exception {
			TerritorySalesBean bean = new TerritorySalesBean();
			List<LocalDtlBean> territoryList = new ArrayList<>();
			List<TerritorySalesBean> AllocationList= new ArrayList<TerritorySalesBean>();
			List<TerritorySalesBean> OtherRegionList= new ArrayList<TerritorySalesBean>();
			List<TerritorySalesBean> VarianceList= new ArrayList<TerritorySalesBean>();

			try {
				
				
				HashMap<String, Object> map = new HashMap();
				
				String Query = " select * from vw_get_territory_allocation_outlook('"+no.getPolregion()+"','"+no.getYear()+"','"+no.getMonth()+"','"+no.getTerritoryCode()+"') ";
				
				String Query1 = " select * from vw_get_territory_outlook_otherreg('"+no.getPolregion()+"','"+no.getYear()+"','"+no.getMonth()+"','"+no.getTerritoryCode()+"') ";
                
				String Query2 = " select * from vw_get_terr_allocation_outlook_variance('"+no.getPolregion()+"','"+no.getYear()+"','"+no.getMonth()+"','"+no.getTerritoryCode()+"','"+""+"') ";

                 //System.out.println(Query);
                 //System.out.println(Query1);
                 //System.out.println(Query2);
                 
                    AllocationList = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_ALLOCATION,  
        					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class), no.getPolregion(),no.getYear(),no.getMonth(),no.getTerritoryCode(),no.getToRegion());
                    
                    OtherRegionList = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_OTHER_REGION,  
           					new BeanPropertyRowMapper<>(TerritorySalesBean.class), no.getPolregion(),no.getYear(),no.getMonth(),no.getTerritoryCode());
                    
                    VarianceList = jdbcTemplate.query(TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_VARIANCE,  
           					new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class), no.getPolregion(),no.getYear(),no.getMonth(),no.getTerritoryCode(),"");
        			
                 Map<String, List<TerritorySalesBean>> outLookMapAllocation = new HashMap<>();
        			List<TerritorySalesBean> portList1 = null;
        			
        			for(TerritorySalesBean objbean : AllocationList) {
        				if(outLookMapAllocation.containsKey(objbean.getTerrcode())) {
        					portList1 = outLookMapAllocation.get(objbean.getTerrcode());
        					portList1.add(objbean);
        				}else {
        					portList1 = new ArrayList<TerritorySalesBean>();
        					portList1.add(objbean);					
        				}
        				outLookMapAllocation.put(objbean.getTerrcode(), portList1);
        			}
        			
        			  map.put("outLookMapAllocation", outLookMapAllocation);
        			  
        			
     				  
                    

				
				
        	    bean.setOutLookMapAllocation(outLookMapAllocation);
				//bean.setAllocationList(AllocationList);
				bean.setOtherRegionList(OtherRegionList);
				bean.setVarianceList(VarianceList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		
		
		@Override
		public List<LocalDtlBean> territoryList1(String pol) throws Exception {
			//TerritorySalesBean bean = new TerritorySalesBean();
			List<LocalDtlBean> territoryList = new ArrayList<>();

			try {
				
				String territoyQuery = "select territory_code as territorycode,concat(territory_code,'-',user_name) as territoryName from territory join user_master um on um.user_id=territory_person where location ~* '"+ pol + "' and is_active=true  order by territory_code";
				//System.out.println("territoyQuery : " + territoyQuery);
				territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class));
				
				//bean.setTerritoryList(territoryList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return territoryList;
		}
		
		
		@Override
		public List<LocalDtlBean> territoryListCountry(String countrycode) throws Exception {
			//TerritorySalesBean bean = new TerritorySalesBean();
			List<LocalDtlBean> territoryList = new ArrayList<>();

			try {
				
				String territoyQuery = "select territory_code as territorycode,concat(territory_code,'-',user_name) as territoryName from territory join user_master um on um.user_id=territory_person where country_code = '"+ countrycode + "' and is_active=true  order by territory_code";
				//System.out.println("territoyQuery : " + territoyQuery);
				territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class));
				
				//bean.setTerritoryList(territoryList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return territoryList;
		}
		
		@Override
		public TerritorySalesBean saveTerritory(TerritorySalesBean bean) throws Exception {
			Boolean isSuccess = false;
			// TODO Auto-generated method stub
			TerritorySalesBean beanlist = new TerritorySalesBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				String localNo="";				
				
				localNo=jdbcTemplate.queryForObject(TerritorySalesQueryUtil.TERRITORY_ALLOCATION_CODE, String.class);
		
				String tAheadcode  = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.INSERT_TERRITORY_ALLOCATION_HDR, new Object[] {localNo,bean.getRegion(),
						 bean.getCountry(),bean.getYear(),bean.getMonth(),bean.getBudgetCode(),userDetails.getUserId(),bean.getPolregion(),bean.getPodregion()}, String.class);
				
				bean.setTaCode(tAheadcode);
				
				
				
				 for (LocalDtlBean outLookMap : bean.getLocalDtl()) {
					 for (ContainerDetailBean container : outLookMap.getContainerDetails()) {
					        jdbcTemplate.update(
					            TerritorySalesQueryUtil.INSERT_TERRITORY_ALLOCATION_DTL,
					            bean.getTaCode(),
					            outLookMap.getTerritoryCode(),
					            container.getContainerType(),
					            container.getTeus()
					        );
					    } 
				          }
				
			    UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
			}
		
		@Override
		public TerritorySalesBean updatepreplanTerritory(TerritorySalesBean bean) throws Exception {
			Boolean isSuccess = false;
			// TODO Auto-generated method stub
			TerritorySalesBean beanlist = new TerritorySalesBean();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int dlt = jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_PreplanALLOCATION_DTL,bean.getTaCode(),bean.getTerritoryCode());


			try {
				
				
				
				 for (LocalDtlBean outLookMap : bean.getLocalDtl()) {
					 for (ContainerDetailBean container : outLookMap.getContainerDetails()) {
					        jdbcTemplate.update(
					            TerritorySalesQueryUtil.INSERT_preplanTerritor_ALLOCATION_DTL,
					            bean.getTaCode(),
					            outLookMap.getTerritoryCode(),
					            container.getContainerType(),
					            container.getTeus(),
					            container.getActual()
					            
					        );
					    } 
				          }
				
			    //UserLog userLog = userlogDao.userLogForInsert(beanlist, localNo, userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);
				}catch (DataAccessException e) {
					e.printStackTrace();
					isSuccess = false;
					beanlist.setMessage("Error in save :" + e.getMessage());
				}
				return beanlist;
			}

		

		@Override
		public TerritorySalesBean editAllocation(String taCode) throws Exception {
			   TerritorySalesBean bean = new TerritorySalesBean();
			
			List<LocalDtlBean> dtlList = new ArrayList<LocalDtlBean>();
			HashMap<String, Object> maps = new HashMap();
			
			try {
				bean = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_EDIT,new Object[] { taCode },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
				
				 List<Map<String,Object>> rows = jdbcTemplate.queryForList(
				            TerritorySalesQueryUtil.GET_EDIT_dtl, 
				            taCode
				        );

				Map<String, LocalDtlBean> map = new HashMap<>();

				for (Map<String,Object> row : rows) {
				    String territoryCode = (String) row.get("territory_code");
				    String territoryName = (String) row.get("territoryName");
				    String containerType = (String) row.get("container_type");
				    int teus = row.get("teus") != null ? ((Number) row.get("teus")).intValue() : 0;

				    LocalDtlBean localDtl = map.get(territoryCode);
				    if (localDtl == null) {
				        localDtl = new LocalDtlBean();
				        localDtl.setTerritoryCode(territoryCode);
				        localDtl.setTerritoryName(territoryName);
				        localDtl.setContainerDetails(new ArrayList<>());
				        map.put(territoryCode, localDtl);
				    }

				    ContainerDetailBean container = new ContainerDetailBean();
				    container.setContainerType(containerType);
				    container.setTeus(teus);

				    localDtl.getContainerDetails().add(container);
				}

				// Convert map values to list
				List<LocalDtlBean> localDtlList = new ArrayList<>(map.values());
				bean.setLocalDtl(localDtlList);

			}catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		
		@Override
		public TerritorySalesBean getTerritoryDetails(String taCode,String Territory_code) throws Exception {
			   TerritorySalesBean bean = new TerritorySalesBean();
			
			List<LocalDtlBean> dtlList = new ArrayList<LocalDtlBean>();
			HashMap<String, Object> maps = new HashMap();
			
			try {
				bean = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_EDIT,new Object[] { taCode },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
				
				 List<Map<String,Object>> rows = jdbcTemplate.queryForList(
				            TerritorySalesQueryUtil.GET_TERRITORY_dtl, 
				            taCode,Territory_code
				        );

				Map<String, LocalDtlBean> map = new HashMap<>();

				for (Map<String,Object> row : rows) {
				    String territoryCode = (String) row.get("territory_code");
				    String territoryName = (String) row.get("territoryName");
				    String containerType = (String) row.get("container_type");
				    int teus = row.get("teus") != null ? ((Number) row.get("teus")).intValue() : 0;

				    LocalDtlBean localDtl = map.get(territoryCode);
				    if (localDtl == null) {
				        localDtl = new LocalDtlBean();
				        localDtl.setTerritoryCode(territoryCode);
				        localDtl.setTerritoryName(territoryName);
				        localDtl.setContainerDetails(new ArrayList<>());
				        map.put(territoryCode, localDtl);
				    }

				    ContainerDetailBean container = new ContainerDetailBean();
				    container.setContainerType(containerType);
				    container.setTeus(teus);

				    localDtl.getContainerDetails().add(container);
				}

				// Convert map values to list
				List<LocalDtlBean> localDtlList = new ArrayList<>(map.values());
				bean.setLocalDtl(localDtlList);

			}catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}

		
		@Override
		public TerritorySalesBean preplanviewTerritoryDetails(String taCode,String Territory_code) throws Exception {
			   TerritorySalesBean bean = new TerritorySalesBean();
			
			List<LocalDtlBean> dtlList = new ArrayList<LocalDtlBean>();
			HashMap<String, Object> maps = new HashMap();
			
			try {
				bean = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_EDIT,new Object[] { taCode },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
				
				 List<Map<String,Object>> rows = jdbcTemplate.queryForList(
				            TerritorySalesQueryUtil.GET_PrePlanViewTERRITORY_dtl, 
				            taCode,Territory_code
				        );

				Map<String, LocalDtlBean> map = new HashMap<>();

				for (Map<String,Object> row : rows) {
				    String territoryCode = (String) row.get("territory_code");
				    String territoryName = (String) row.get("territoryName");
				    String containerType = (String) row.get("container_type");
				    int teus = row.get("teus") != null ? ((Number) row.get("teus")).intValue() : 0;

				    int actual = row.get("actual") != null ? ((Number) row.get("actual")).intValue() : 0;

				    LocalDtlBean localDtl = map.get(territoryCode);
				    if (localDtl == null) {
				        localDtl = new LocalDtlBean();
				        localDtl.setTerritoryCode(territoryCode);
				        localDtl.setTerritoryName(territoryName);
				        localDtl.setContainerDetails(new ArrayList<>());
				        map.put(territoryCode, localDtl);
				    }

				    ContainerDetailBean container = new ContainerDetailBean();
				    container.setContainerType(containerType);
				    container.setTeus(teus);
				    container.setActual(actual);

				    localDtl.getContainerDetails().add(container);
				}

				// Convert map values to list
				List<LocalDtlBean> localDtlList = new ArrayList<>(map.values());
				bean.setLocalDtl(localDtlList);

			}catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}

		
		@Override
		public TerritorySalesBean getTerritory_Allocation_code(String territoryCode) throws Exception {
			   TerritorySalesBean bean = new TerritorySalesBean();
			   
			   String sql = TerritorySalesQueryUtil.getTerritoryAllocation_code; 
		        bean.setTerritory_Allocation_code( jdbcTemplate.queryForObject(sql, new Object[]{territoryCode}, String.class));
			   
			   return bean;
		}
		

		@Override
		public TerritorySalesBean updateAllocation(TerritorySalesBean bean) throws Exception {
			// TODO Auto-generated method stub
			Boolean isSuccess = false;
			TerritorySalesBean beanlist = new TerritorySalesBean();
		       UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				
				
				    int hdr = jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_ALLOCATION_HDR,userDetails.getUserId(),bean.getTaCode());
				
					int dlt = jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_ALLOCATION_DTL,bean.getTaCode());
					
				
					if (hdr > 0) {
					    for (LocalDtlBean outLookMap : bean.getLocalDtl()) {
					        if (outLookMap.getContainerDetails() != null) {
					            for (ContainerDetailBean container : outLookMap.getContainerDetails()) {
					                jdbcTemplate.update(
					                    TerritorySalesQueryUtil.INSERT_TERRITORY_ALLOCATION_DTL,
					                    bean.getTaCode(),                   // TA Code
					                    outLookMap.getTerritoryCode(),      // Territory Code
					                    container.getContainerType(),       // e.g. D20, M40, etc.
					                    container.getTeus()                 // TEUS value
					                );
					            }
					        }
					    }
					}
			
				UserLog userLog = userlogDao.userLogForUpdate(beanlist, bean, bean.getTaCode(), userDetails.getUserId());

				isSuccess = true;
				beanlist.setIsSuccess(isSuccess);
			}catch (DataAccessException e) {
				e.printStackTrace();
				isSuccess = false;
				beanlist.setMessage("Error in update :" + e.getMessage());
			}	
			return beanlist;
		}
		
		@Override
		public List<TerritorySalesBean> getTerritoryAllocationReport(TerritorySalesBean tsbean) {
		   UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			List<TerritorySalesBean> listBean = new ArrayList<>();
			
			try {
				
				if(tsbean.getRegion() == null) {
					tsbean.setRegion("");
				}
				if(tsbean.getCountry() == null) {
					tsbean.setCountry("");
				}
				if(tsbean.getPolregion() == null) {
					tsbean.setPolregion("");
				}
				if(tsbean.getMonth() == null) {
					tsbean.setMonth("");
				}
				if(tsbean.getYear() == null) {
					tsbean.setYear("");
				}
				if(tsbean.getTerritorycode() == null) {
					tsbean.setTerritorycode("");
				}
				
			
		              String Query = "select * from vw_get_territory_allocation_report('"+tsbean.getRegion()+"','"+tsbean.getCountry()+"','"+tsbean.getPolregion()+"','"+tsbean.getTerritorycode()+"','"+tsbean.getYear()+"','"+tsbean.getMonth()+"')";
					  //System.out.println(Query);
		               listBean = jdbcTemplate.query(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
				
				
			

			} catch (DataAccessException e) {
				LOGGER.error("Error in Get customerList", e);
			}
			
			return listBean;
		
		}
		
		
		@Override
		public TerritorySalesBean getTerritoryAllocationAllReport(TerritorySalesBean tsbean) throws Exception {
			TerritorySalesBean bean = new TerritorySalesBean();
			List<TerritorySalesBean> AllocationList= new ArrayList<TerritorySalesBean>();
			
			//TerritorySalesBean AllocationListtotal= new TerritorySalesBean();
			

			try {
				
				
				HashMap<String, Object> map = new HashMap();
				
				if(tsbean.getRegion() == null) {
					tsbean.setRegion("");
				}
				if(tsbean.getCountry() == null) {
					tsbean.setCountry("");
				}
				if(tsbean.getPolregion() == null) {
					tsbean.setPolregion("");
				}
				if(tsbean.getMonth() == null) {
					tsbean.setMonth("");
				}
				if(tsbean.getYear() == null) {
					tsbean.setYear("");
				}
				if(tsbean.getTerritorycode() == null) {
					tsbean.setTerritorycode("");
				}
				
				List<Map<String, Object>> territoryList = jdbcTemplate.queryForList(TerritorySalesQueryUtil.GET_TERRITORY_CODE,tsbean.getRegion(),tsbean.getCountry(), tsbean.getPolregion(),tsbean.getTerritorycode(),tsbean.getYear(),tsbean.getMonth());
				
				 String Query = "select * from vw_get_territory_all_report('"+tsbean.getRegion()+"','"+tsbean.getCountry()+"','"+tsbean.getPolregion()+"','"+tsbean.getTerritorycode()+"','"+tsbean.getYear()+"','"+tsbean.getMonth()+"')";
				 //System.out.println(Query);
				 AllocationList = jdbcTemplate.query(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
	               
                  LinkedHashMap<String, List<TerritorySalesBean>> outLookMapAllocation = new LinkedHashMap<>();
                  LinkedHashMap<String, List<TerritorySalesBean>> outLookMapAllocationTotal = new LinkedHashMap<>();
        			List<TerritorySalesBean> portList1 = null;
        			
        			for(TerritorySalesBean objbean : AllocationList) {
        				if(outLookMapAllocation.containsKey(objbean.getPodcode())) {
        					portList1 = outLookMapAllocation.get(objbean.getPodcode());
        					portList1.add(objbean);
        				}else {
        					portList1 = new ArrayList<TerritorySalesBean>();
        					portList1.add(objbean);					
        				}
        				outLookMapAllocation.put(objbean.getPodcode(), portList1);
        			}
        			
//        			AllocationListtotal.setPolcode("");
//        			AllocationListtotal.setPodcode("TOTAL");
//        			AllocationListtotal.setLocalDtls(outLookMapAllocation.get("TOTAL"));
        			
        			outLookMapAllocationTotal.put("TOTAL", outLookMapAllocation.get("TOTAL"));
//        			
        		//	outLookMapAllocation.remove("TOTAL");
        			
        		map.put("territoryList", territoryList);	
        		map.put("outLookMapAllocation", outLookMapAllocation);
        		bean.setTerrAllocationAllReport(outLookMapAllocation);
        		bean.setTerritorycodeList(territoryList);
        	//	bean.setTerrAllocationAllTotalReport(outLookMapAllocationTotal);
        		//bean.terrAllocationAllTotalReport(AllocationListtotal);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		
		@Override
		public List<TerritorySalesBean> territory(String pol,String terrcode) throws Exception {
			//TerritorySalesBean bean = new TerritorySalesBean();
			List<TerritorySalesBean> territoryList = new ArrayList<>();

			try {
				
				String territoyQuery = "select territory_code as territorycode,concat(territory_code,'-',user_name) as territoryName from territory join user_master um on um.user_id=territory_person where location = '"+ pol + "' and (null_or_empty('"+terrcode+"') or territory_code='"+terrcode+"') and is_active=true  order by territory_code";
				//System.out.println("territoyQuery : " + territoyQuery);
				territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				
				//bean.setTerritoryList(territoryList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return territoryList;
		}
		
		@Override
		public TerritorySalesBean getTerritoryWiseReport(TerritorySalesBean tsbean) throws Exception {
			TerritorySalesBean bean = new TerritorySalesBean();
			List<TerritorySalesBean> AllocationList= new ArrayList<TerritorySalesBean>();
			

			try {
				
				if(tsbean.getRegion() == null) {
					tsbean.setRegion("");
				}
				if(tsbean.getCountry() == null) {
					tsbean.setCountry("");
				}
				if(tsbean.getPolregion() == null) {
					tsbean.setPolregion("");
				}
				if(tsbean.getMonth() == null) {
					tsbean.setMonth("");
				}
				if(tsbean.getYear() == null) {
					tsbean.setYear("");
				}
				if(tsbean.getTerritorycode() == null) {
					tsbean.setTerritorycode("");
				}
				
				
				 String Query = "select * from vw_get_territory_wise_report('"+tsbean.getRegion()+"','"+tsbean.getCountry()+"','"+tsbean.getPolregion()+"','"+tsbean.getTerrcode()+"','"+tsbean.getYear()+"','"+tsbean.getMonth()+"')";
				 //System.out.println(Query);
				 AllocationList = jdbcTemplate.query(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
	               
                 
        		bean.setTerritoryWiseReport(AllocationList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		
		@Override
		public TerritorySalesBean getTerritoryWiseReport1(TerritorySalesBean tsbean) throws Exception {
			TerritorySalesBean bean = new TerritorySalesBean();
			TerritorySalesBean bean1=  new TerritorySalesBean();
			List<TerritorySalesBean> territoryList= new ArrayList<TerritorySalesBean>();
			

			try {
				
				if(tsbean.getRegion() == null) {
					tsbean.setRegion("");
				}
				if(tsbean.getCountry() == null) {
					tsbean.setCountry("");
				}
				if(tsbean.getPolregion() == null) {
					tsbean.setPolregion("");
				}
				if(tsbean.getMonth() == null) {
					tsbean.setMonth("");
				}
				if(tsbean.getYear() == null) {
					tsbean.setYear("");
				}
				if(tsbean.getTerritorycode() == null) {
					tsbean.setTerritorycode("");
				}
				
				String territoyQuery = "select territory_code as territoryCode,concat(territory_code,'-',user_name) as territoryName from territory join user_master um on um.user_id=territory_person where location ~* '"+ tsbean.getPolregion() + "' and (null_or_empty('"+tsbean.getTerritorycode()+"') or territory_code='"+tsbean.getTerritorycode()+"') and is_active=true  order by territory_code";
				territoryList = jdbcTemplate.query(territoyQuery, new Object[] {},new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				
				for(TerritorySalesBean obj :territoryList) {
				  String Query = " select sum(d20teus) as d20teus,sum(d40teus) as d40teus,sum(r40teus) as r40teus,sum(totalTeus) as totalTeus,sum(dry20outlook) as dry20outlook,sum(dry40outlook) as dry40outlook,sum(reeferoutlook) as reeferoutlook , "
				  		+ " sum(teusoutlook) as teusoutlook from vw_get_territory_wise_report('"+tsbean.getRegion()+"','"+tsbean.getCountry()+"','"+tsbean.getPolregion()+"','"+obj.getTerritorycode()+"','"+tsbean.getYear()+"','"+tsbean.getMonth()+"')";
				  bean1 = jdbcTemplate.queryForObject(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				  //System.out.println(Query);
				  
				  obj.setD20teus(bean1.getD20teus());
				  obj.setD40teus(bean1.getD40teus());
				  obj.setR40teus(bean1.getR40teus());
				  obj.setTotalTeus(bean1.getTotalTeus());
				  
				  obj.setDry20outlook(bean1.getDry20outlook());
				  obj.setDry40outlook(bean1.getDry40outlook());
				  obj.setReeferoutlook(bean1.getReeferoutlook());
				  obj.setTeusoutlook(bean1.getTeusoutlook());
				}
				    
                 
        		bean.setTerritory(territoryList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		@Override
		public TerritorySalesBean getTerritoryWiseReportex(TerritorySalesBean tsbean,String terrcode) throws Exception {
			TerritorySalesBean bean = new TerritorySalesBean();
			List<TerritorySalesBean> AllocationList= new ArrayList<TerritorySalesBean>();
			

			try {
				
				if(tsbean.getRegion() == null) {
					tsbean.setRegion("");
				}
				if(tsbean.getCountry() == null) {
					tsbean.setCountry("");
				}
				if(tsbean.getPolregion() == null) {
					tsbean.setPolregion("");
				}
				if(tsbean.getMonth() == null) {
					tsbean.setMonth("");
				}
				if(tsbean.getYear() == null) {
					tsbean.setYear("");
				}
				if(tsbean.getTerritorycode() == null) {
					tsbean.setTerritorycode("");
				}
				
				
				String Query = "select * from vw_get_territory_wise_report('"+tsbean.getRegion()+"','"+tsbean.getCountry()+"','"+tsbean.getPolregion()+"','"+terrcode+"','"+tsbean.getYear()+"','"+tsbean.getMonth()+"')";
			    System.out.println(Query);
			    AllocationList = jdbcTemplate.query(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
		      
				  
               bean.setTerritoryWiseReport(AllocationList);
				
           }catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}
		
		
		/******************************************************/		
		
		@Override
		public List<TerritorySummaryReport> getLocationSummaryReport2(TerritorySalesBean tsbean) {

			List<TerritorySummaryReport> summaryList2 = new ArrayList<>();
			
			DecimalFormat df_obj = new DecimalFormat("#.###");
			
			try {
				
				if(tsbean.getRegion() == null) {
					tsbean.setRegion("");
				}
				if(tsbean.getCountry() == null) {
					tsbean.setCountry("");
				}
				if(tsbean.getPolregion() == null) {
					tsbean.setPolregion("");
				}
				if(tsbean.getMonth() == null) {
					tsbean.setMonth("");
				}
				if(tsbean.getYear() == null) {
					tsbean.setYear("");
				}
				
				
				List<TerritorySalesBean> territorySummaryList2 = jdbcTemplate.query(TerritorySalesQueryUtil.get_Location_SummaryList_2,new Object[] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getYear(),tsbean.getMonth()},
						new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				
				
				for(TerritorySalesBean territorySalesBean:territorySummaryList2) {
					TerritorySummaryReport summaryReport = new TerritorySummaryReport();
					summaryReport.setCustcode(territorySalesBean.getPol());
					
					if(territorySalesBean.getEastafrica()!=null) {
						String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
						summaryReport.setEAod20(eastArr[0]);
						summaryReport.setEAod40h(eastArr[1]);
						summaryReport.setEAor40h(eastArr[2]);
						summaryReport.setEAotues(eastArr[3]);
						
						summaryReport.setEArd20(eastArr[4]);
						summaryReport.setEArd40h(eastArr[5]);
						summaryReport.setEArr40h(eastArr[6]);
						summaryReport.setEArusd(eastArr[7]);
					}
					else {
						
						summaryReport.setEAod20("0");
						summaryReport.setEAod40h("0");
						summaryReport.setEAor40h("0");
						summaryReport.setEAotues("0");
						
						summaryReport.setEArd20("0");
						summaryReport.setEArd40h("0");
						summaryReport.setEArr40h("0");
						summaryReport.setEArusd("0");
					}
					
					if(territorySalesBean.getMiddleeast()!=null) {
						String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
						summaryReport.setMEod20(eastArr[0]);
						summaryReport.setMEod40h(eastArr[1]);
						summaryReport.setMEor40h(eastArr[2]);
						summaryReport.setMEotues(eastArr[3]);
						
						summaryReport.setMErd20(eastArr[4]);
						summaryReport.setMErd40h(eastArr[5]);
						summaryReport.setMErr40h(eastArr[6]);
						summaryReport.setMErusd(eastArr[7]);
						
					}
					
					else {
						
						summaryReport.setMEod20("0");
						summaryReport.setMEod40h("0");
						summaryReport.setMEor40h("0");
						summaryReport.setMEotues("0");
						
						summaryReport.setMErd20("0");
						summaryReport.setMErd40h("0");
						summaryReport.setMErr40h("0");
						summaryReport.setMErusd("0");
					}
					
					
					if(territorySalesBean.getNorthasia()!= null) {
						
						String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
						summaryReport.setNAod20(eastArr[0]);
						summaryReport.setNAod40h(eastArr[1]);
						summaryReport.setNAor40h(eastArr[2]);
						summaryReport.setNAotues(eastArr[3]);
						
						summaryReport.setNArd20(eastArr[4]);
						summaryReport.setNArd40h(eastArr[5]);
						summaryReport.setNArr40h(eastArr[6]);
						summaryReport.setNArusd(eastArr[7]);
						
					}
					else {
						
						summaryReport.setNAod20("0");
						summaryReport.setNAod40h("0");
						summaryReport.setNAor40h("0");
						summaryReport.setNAotues("0");
						
						summaryReport.setNArd20("0");
						summaryReport.setNArd40h("0");
						summaryReport.setNArr40h("0");
						summaryReport.setNArusd("0");
						
					}
					
					
					
					if(territorySalesBean.getRedsea()!= null) {
						
						String[] eastArr = territorySalesBean.getRedsea().split("\\|");
						summaryReport.setRSod20(eastArr[0]);
						summaryReport.setRSod40h(eastArr[1]);
						summaryReport.setRSor40h(eastArr[2]);
						summaryReport.setRSotues(eastArr[3]);
						
						summaryReport.setRSrd20(eastArr[4]);
						summaryReport.setRSrd40h(eastArr[5]);
						summaryReport.setRSrr40h(eastArr[6]);
						summaryReport.setRSrusd(eastArr[7]);	
						
					}
					else {
						summaryReport.setRSod20("0");
						summaryReport.setRSod40h("0");
						summaryReport.setRSor40h("0");
						summaryReport.setRSotues("0");
						
						summaryReport.setRSrd20("0");
						summaryReport.setRSrd40h("0");
						summaryReport.setRSrr40h("0");
						summaryReport.setRSrusd("0");
						
					}
					
					
					if(territorySalesBean.getSouthasia()!= null) {
						
						String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
						summaryReport.setSAod20(eastArr[0]);
						summaryReport.setSAod40h(eastArr[1]);
						summaryReport.setSAor40h(eastArr[2]);
						summaryReport.setSAotues(eastArr[3]);
						
						summaryReport.setSArd20(eastArr[4]);
						summaryReport.setSArd40h(eastArr[5]);
						summaryReport.setSArr40h(eastArr[6]);
						summaryReport.setSArusd(eastArr[7]);
						
						
					}else {
						summaryReport.setSAod20("0");
						summaryReport.setSAod40h("0");
						summaryReport.setSAor40h("0");
						summaryReport.setSAotues("0");
						
						summaryReport.setSArd20("0");
						summaryReport.setSArd40h("0");
						summaryReport.setSArr40h("0");
						summaryReport.setSArusd("0");
						
						
					}
					if(territorySalesBean.getSoutheastasia()!= null) {
						
						String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
						summaryReport.setSEAod20(eastArr[0]);
						summaryReport.setSEAod40h(eastArr[1]);
						summaryReport.setSEAor40h(eastArr[2]);
						summaryReport.setSEAotues(eastArr[3]);
						
						summaryReport.setSEArd20(eastArr[4]);
						summaryReport.setSEArd40h(eastArr[5]);
						summaryReport.setSEArr40h(eastArr[6]);
						summaryReport.setSEArusd(eastArr[7]);	
						
					}
					else {
						
						summaryReport.setSEAod20("0");
						summaryReport.setSEAod40h("0");
						summaryReport.setSEAor40h("0");
						summaryReport.setSEAotues("0");
						
						summaryReport.setSEArd20("0");
						summaryReport.setSEArd40h("0");
						summaryReport.setSEArr40h("0");
						summaryReport.setSEArusd("0");
						
					}
					
	if(territorySalesBean.getMediterrian()!= null) {
						
						String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
						summaryReport.setMEDod20(eastArr[0]);
						summaryReport.setMEDod40h(eastArr[1]);
						summaryReport.setMEDor40h(eastArr[2]);
						summaryReport.setMEDotues(eastArr[3]);
						
						summaryReport.setMEDrd20(eastArr[4]);
						summaryReport.setMEDrd40h(eastArr[5]);
						summaryReport.setMEDrr40h(eastArr[6]);
						summaryReport.setMEDrusd(eastArr[7]);	
						
					}
					else {
						
						summaryReport.setMEDod20("0");
						summaryReport.setMEDod40h("0");
						summaryReport.setMEDor40h("0");
						summaryReport.setMEDotues("0");
						
						summaryReport.setMEDrd20("0");
						summaryReport.setMEDrd40h("0");
						summaryReport.setMEDrr40h("0");
						summaryReport.setMEDrusd("0");
						
					}
	                if(territorySalesBean.getTotalloading()!=null) {
						
						
						String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
						summaryReport.setTOTLod20(eastArr[0]);
						summaryReport.setTOTLod40h(eastArr[1]);
						summaryReport.setTOTLor40h(eastArr[2]);
						summaryReport.setTOTLotues(eastArr[3]);
						
						summaryReport.setTOTLrd20(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd20()) + Double.parseDouble(summaryReport.getSEArd20()) + Double.parseDouble(summaryReport.getSArd20()) + Double.parseDouble(summaryReport.getMErd20()) + Double.parseDouble(summaryReport.getRSrd20()) + Double.parseDouble(summaryReport.getEArd20()) + Double.parseDouble(summaryReport.getMEDrd20()))));
						summaryReport.setTOTLrd40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArd40h()) + Double.parseDouble(summaryReport.getSEArd40h()) + Double.parseDouble(summaryReport.getSArd40h()) + Double.parseDouble(summaryReport.getMErd40h()) + Double.parseDouble(summaryReport.getRSrd40h()) + Double.parseDouble(summaryReport.getEArd40h()) + Double.parseDouble(summaryReport.getMEDrd40h()))));
						summaryReport.setTOTLrr40h(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArr40h()) + Double.parseDouble(summaryReport.getSEArr40h()) + Double.parseDouble(summaryReport.getSArr40h()) + Double.parseDouble(summaryReport.getMErr40h()) + Double.parseDouble(summaryReport.getRSrr40h()) + Double.parseDouble(summaryReport.getEArr40h()) +Double.parseDouble(summaryReport.getMEDrr40h()))));
						summaryReport.setTOTLrusd(String.valueOf(df_obj.format(Double.parseDouble(summaryReport.getNArusd()) + Double.parseDouble(summaryReport.getSEArusd()) + Double.parseDouble(summaryReport.getSArusd()) + Double.parseDouble(summaryReport.getMErusd()) + Double.parseDouble(summaryReport.getRSrusd()) + Double.parseDouble(summaryReport.getEArusd()) + Double.parseDouble(summaryReport.getMEDrusd()))));
						
						
						
					}
					else {
						
						summaryReport.setTOTLod20("0");
						summaryReport.setTOTLod40h("0");
						summaryReport.setTOTLor40h("0");
						summaryReport.setTOTLotues("0");
						
						summaryReport.setTOTLrd20("0");
						summaryReport.setTOTLrd40h("0");
						summaryReport.setTOTLrr40h("0");
						summaryReport.setTOTLrusd("0");
						
					}
					

						
					summaryList2.add(summaryReport);
				}
				
				
			} catch (DataAccessException e) {
				LOGGER.error("Error in Get customerList", e);
			}
			
			return summaryList2;
		
		}
		
		
		  
		 ///// Location Summary Export excel 
		@Override
		public List<TerritorySummaryReport> LocationSummaryExportExcel2 (TerritorySalesBean tsbean) {

			List<TerritorySummaryReport> summaryList2 = new ArrayList<>();
			
			try {
				

				if(tsbean.getRegion() == null) {
					tsbean.setRegion("");
				}
				if(tsbean.getCountry() == null) {
					tsbean.setCountry("");
				}
				if(tsbean.getPolregion() == null) {
					tsbean.setPolregion("");
				}
				if(tsbean.getMonth() == null) {
					tsbean.setMonth("");
				}
				if(tsbean.getYear() == null) {
					tsbean.setYear("");
				}
				
				
				List<TerritorySalesBean> territorySummaryList2 = jdbcTemplate.query(TerritorySalesQueryUtil.get_Location_SummaryList_2,new Object[] {tsbean.getRegion(),tsbean.getCountry(),tsbean.getYear(),tsbean.getMonth()},
						new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));
				
				
				for(TerritorySalesBean territorySalesBean:territorySummaryList2) {
					TerritorySummaryReport summaryReport = new TerritorySummaryReport();
					summaryReport.setCustcode(territorySalesBean.getPol());
					
					if(territorySalesBean.getEastafrica()!=null) {
						String[] eastArr = territorySalesBean.getEastafrica().split("\\|");
						summaryReport.setEAod20(eastArr[0]);
						summaryReport.setEAod40h(eastArr[1]);
						summaryReport.setEAor40h(eastArr[2]);
						summaryReport.setEAotues(eastArr[3]);
						
						summaryReport.setEArd20(eastArr[4]);
						summaryReport.setEArd40h(eastArr[5]);
						summaryReport.setEArr40h(eastArr[6]);
						summaryReport.setEArusd(eastArr[7]);
					}
					else {
						
						summaryReport.setEAod20("0");
						summaryReport.setEAod40h("0");
						summaryReport.setEAor40h("0");
						summaryReport.setEAotues("0");
						
						summaryReport.setEArd20("0");
						summaryReport.setEArd40h("0");
						summaryReport.setEArr40h("0");
						summaryReport.setEArusd("0");
					}
					
					if(territorySalesBean.getMiddleeast()!=null) {
						String[] eastArr = territorySalesBean.getMiddleeast().split("\\|");
						summaryReport.setMEod20(eastArr[0]);
						summaryReport.setMEod40h(eastArr[1]);
						summaryReport.setMEor40h(eastArr[2]);
						summaryReport.setMEotues(eastArr[3]);
						
						summaryReport.setMErd20(eastArr[4]);
						summaryReport.setMErd40h(eastArr[5]);
						summaryReport.setMErr40h(eastArr[6]);
						summaryReport.setMErusd(eastArr[7]);
						
					}
					
					else {
						
						summaryReport.setMEod20("0");
						summaryReport.setMEod40h("0");
						summaryReport.setMEor40h("0");
						summaryReport.setMEotues("0");
						
						summaryReport.setMErd20("0");
						summaryReport.setMErd40h("0");
						summaryReport.setMErr40h("0");
						summaryReport.setMErusd("0");
					}
					
					
					if(territorySalesBean.getNorthasia()!= null) {
						
						String[] eastArr = territorySalesBean.getNorthasia().split("\\|");
						summaryReport.setNAod20(eastArr[0]);
						summaryReport.setNAod40h(eastArr[1]);
						summaryReport.setNAor40h(eastArr[2]);
						summaryReport.setNAotues(eastArr[3]);
						
						summaryReport.setNArd20(eastArr[4]);
						summaryReport.setNArd40h(eastArr[5]);
						summaryReport.setNArr40h(eastArr[6]);
						summaryReport.setNArusd(eastArr[7]);
						
					}
					else {
						
						summaryReport.setNAod20("0");
						summaryReport.setNAod40h("0");
						summaryReport.setNAor40h("0");
						summaryReport.setNAotues("0");
						
						summaryReport.setNArd20("0");
						summaryReport.setNArd40h("0");
						summaryReport.setNArr40h("0");
						summaryReport.setNArusd("0");
						
					}
					
					
					
					if(territorySalesBean.getRedsea()!= null) {
						
						String[] eastArr = territorySalesBean.getRedsea().split("\\|");
						summaryReport.setRSod20(eastArr[0]);
						summaryReport.setRSod40h(eastArr[1]);
						summaryReport.setRSor40h(eastArr[2]);
						summaryReport.setRSotues(eastArr[3]);
						
						summaryReport.setRSrd20(eastArr[4]);
						summaryReport.setRSrd40h(eastArr[5]);
						summaryReport.setRSrr40h(eastArr[6]);
						summaryReport.setRSrusd(eastArr[7]);	
						
					}
					else {
						summaryReport.setRSod20("0");
						summaryReport.setRSod40h("0");
						summaryReport.setRSor40h("0");
						summaryReport.setRSotues("0");
						
						summaryReport.setRSrd20("0");
						summaryReport.setRSrd40h("0");
						summaryReport.setRSrr40h("0");
						summaryReport.setRSrusd("0");
						
					}
					
					
					if(territorySalesBean.getSouthasia()!= null) {
						
						String[] eastArr = territorySalesBean.getSouthasia().split("\\|");
						summaryReport.setSAod20(eastArr[0]);
						summaryReport.setSAod40h(eastArr[1]);
						summaryReport.setSAor40h(eastArr[2]);
						summaryReport.setSAotues(eastArr[3]);
						
						summaryReport.setSArd20(eastArr[4]);
						summaryReport.setSArd40h(eastArr[5]);
						summaryReport.setSArr40h(eastArr[6]);
						summaryReport.setSArusd(eastArr[7]);
						
						
					}else {
						summaryReport.setSAod20("0");
						summaryReport.setSAod40h("0");
						summaryReport.setSAor40h("0");
						summaryReport.setSAotues("0");
						
						summaryReport.setSArd20("0");
						summaryReport.setSArd40h("0");
						summaryReport.setSArr40h("0");
						summaryReport.setSArusd("0");
						
						
					}
					if(territorySalesBean.getSoutheastasia()!= null) {
						
						String[] eastArr = territorySalesBean.getSoutheastasia().split("\\|");
						summaryReport.setSEAod20(eastArr[0]);
						summaryReport.setSEAod40h(eastArr[1]);
						summaryReport.setSEAor40h(eastArr[2]);
						summaryReport.setSEAotues(eastArr[3]);
						
						summaryReport.setSEArd20(eastArr[4]);
						summaryReport.setSEArd40h(eastArr[5]);
						summaryReport.setSEArr40h(eastArr[6]);
						summaryReport.setSEArusd(eastArr[7]);	
						
					}
					else {
						
						summaryReport.setSEAod20("0");
						summaryReport.setSEAod40h("0");
						summaryReport.setSEAor40h("0");
						summaryReport.setSEAotues("0");
						
						summaryReport.setSEArd20("0");
						summaryReport.setSEArd40h("0");
						summaryReport.setSEArr40h("0");
						summaryReport.setSEArusd("0");
						
					}
					
					if(territorySalesBean.getMediterrian()!= null) {
						
						String[] eastArr = territorySalesBean.getMediterrian().split("\\|");
						summaryReport.setMEDod20(eastArr[0]);
						summaryReport.setMEDod40h(eastArr[1]);
						summaryReport.setMEDor40h(eastArr[2]);
						summaryReport.setMEDotues(eastArr[3]);
						
						summaryReport.setMEDrd20(eastArr[4]);
						summaryReport.setMEDrd40h(eastArr[5]);
						summaryReport.setMEDrr40h(eastArr[6]);
						summaryReport.setMEDrusd(eastArr[7]);	
						
					}
					else {
						
						summaryReport.setMEDod20("0");
						summaryReport.setMEDod40h("0");
						summaryReport.setMEDor40h("0");
						summaryReport.setMEDotues("0");
						
						summaryReport.setMEDrd20("0");
						summaryReport.setMEDrd40h("0");
						summaryReport.setMEDrr40h("0");
						summaryReport.setMEDrusd("0");
						
					}
					
	                if(territorySalesBean.getTotalloading()!=null) {
						
						
						String[] eastArr = territorySalesBean.getTotalloading().split("\\|");
						summaryReport.setTOTLod20(eastArr[0]);
						summaryReport.setTOTLod40h(eastArr[1]);
						summaryReport.setTOTLor40h(eastArr[2]);
						summaryReport.setTOTLotues(eastArr[3]);
						
						summaryReport.setTOTLrd20(eastArr[4]);
						summaryReport.setTOTLrd40h(eastArr[5]);
						summaryReport.setTOTLrr40h(eastArr[6]);
						summaryReport.setTOTLrusd(eastArr[7]);
						
						
					}
					else {
						
						summaryReport.setTOTLod20("0");
						summaryReport.setTOTLod40h("0");
						summaryReport.setTOTLor40h("0");
						summaryReport.setTOTLotues("0");
						
						summaryReport.setTOTLrd20("0");
						summaryReport.setTOTLrd40h("0");
						summaryReport.setTOTLrr40h("0");
						summaryReport.setTOTLrusd("0");
						
					}
					

						
					summaryList2.add(summaryReport);
				}
				
				
			} catch (DataAccessException e) {
				LOGGER.error("Error in Get customerList", e);
			}
			
			return summaryList2;
		
		}
		 
		
		

		@Override
		public TerritorySalesBean viewAllocation(String taCode) throws Exception {
			   TerritorySalesBean bean = new TerritorySalesBean();
			
			List<LocalDtlBean> dtlList = new ArrayList<LocalDtlBean>();
			List<TerritorySalesBean> listBean = new ArrayList<TerritorySalesBean>();
			HashMap<String, Object> map = new HashMap();
			
			try {
				
				bean = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_EDIT,new Object[] { taCode },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	

				
				dtlList = jdbcTemplate.query(TerritorySalesQueryUtil.GET_EDIT_dtl_view,new BeanPropertyRowMapper<LocalDtlBean>(LocalDtlBean.class), taCode);
				
				if(bean.getPodregion().equalsIgnoreCase("")) {
					listBean = jdbcTemplate.query(TerritorySalesQueryUtil.GET_EDIT_dtl_allocation,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class), bean.getPolregion(),bean.getYear(),bean.getMonth(),taCode);

				}else {
					listBean = jdbcTemplate.query(TerritorySalesQueryUtil.GET_EDIT_dtl_allocation_pod,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class), bean.getPolregion(),bean.getPodregion(),bean.getYear(),bean.getMonth(),taCode);

				}
                
				

				/*String Query = "with t as ( select budget_code ,origin_country as country,concat(origin_country,'-',country_name) as countryName, pol, pod,"
						+ "	   case when con_type='D20' then round(dfteu_new,0) else 0 end as dfteuD20, "
						+ "	   case when con_type='D40H' then  round(dfteu_new,0) else 0  end as dfteuD40H, "
						+ "	   case when con_type='R40H' then  round(dfteu_new,0) else 0 end as dfteuR40H,"
					    + "	   case when con_type='D20' then round(revenue_new,0) else 0 end as revenueD20,"
						+ "	   case when con_type='D40H' then round(revenue_new,0) else 0 end as revenueD40H, "
						+ "	   case when con_type='R40H' then  round(revenue_new,0) else 0 end as revenueR40H "
					    + "  from budget_plan_dtl d join budget_plan_hdr on budget_plan =budget_code join country_master cm on country_code =origin_country "
						+ " where (null_or_empty('"+bean.getRegion()+"') or region ='"+bean.getRegion()+"') and (null_or_empty('"+bean.getMonth()+"') or month = '"+bean.getMonth()+"') "
						+ "   and (null_or_empty('"+bean.getYear()+"') or year = '"+bean.getYear()+"') "
						+ "   and (null_or_empty('"+bean.getCountry()+"') or d.origin_country = '"+bean.getCountry()+"')"
						+ "	  and (null_or_empty('"+bean.getPolregion()+"') or d.pol = '"+bean.getPolregion()+"') ) "
						+ " select string_agg(budget_code,',') as budgetCode,pol,country,countryName,sum(dfteuD20) dfteuD20, sum(dfteuD40H) dfteuD40H, sum(dfteuR40H) dfteuR40H,"
						+ " sum(revenueD20) revenueD20,sum(revenueD40H) revenueD40H, sum(revenueR40H) revenueR40H,sum(dfteuD20)+sum(dfteuD40H)+sum(dfteuR40H)  as totalTeus,sum(revenueD20)+sum(revenueD40H)+sum(revenueR40H)  as totalRev from t group by country,countryName,pol ";*/
				
				String Query="";
				if(bean.getPodregion().equalsIgnoreCase("")) {
					Query= "select * from territory_allocation_budget_dtl_nonpod('"+bean.getRegion()+"','"+bean.getMonth()+"','"+bean.getYear()+"','"+bean.getCountry()+"','"+bean.getPolregion()+"')";
                }else{
					Query= "select * from territory_allocation_budget_dtl('"+bean.getRegion()+"','"+bean.getMonth()+"','"+bean.getYear()+"','"+bean.getCountry()+"','"+bean.getPolregion()+"','"+bean.getPodregion()+"')";
	            }

				//System.out.println(Query);

						
				
				List<TerritorySalesBean> listBean1 = jdbcTemplate.query(Query,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));

				bean.setTerritoryList(dtlList);
                bean.setLocalDtls(listBean);
                bean.setLocalTerrDtls(listBean1);


			}catch (DataAccessException e) {
				e.printStackTrace();
			}
			return bean;
		}


		@Override
		public int getFileUploadCount(String fromDate, String toDate, String pol) {
			// TODO Auto-generated method stub
			int count = 0;
			try {
				count = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_FILE_COUNT,Integer.class,fromDate, toDate, pol);
			}catch(Exception e) {
				e.printStackTrace();
			}
			return count;
		}


		@Override
		public TerritoryRevenueBean insertFilesNew(String code, String filename, String filepath, String pol, String seq, String fromDate, String toDate, String month) {
			// TODO Auto-generated method stub
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			TerritoryRevenueBean bean = new TerritoryRevenueBean();
			try {
				jdbcTemplate.update(TerritorySalesQueryUtil.UPDATE_FILES_FLAG, new Object[] { pol,fromDate,toDate });
				jdbcTemplate.update(TerritorySalesQueryUtil.INSERT_FILES, new Object[] {  code,filename, filepath, userDetails.getUserId(),pol,seq,fromDate,toDate,month });
				bean.setIsSuccess(true);
			} catch (Exception se) {
				se.printStackTrace();
				bean.setIsSuccess(false);
				throw se;
			}
			return bean;
		}


		
		@Override
		public TerritorySalesBean deleteTerritory(String taCode) {
			TerritorySalesBean agentBean =new TerritorySalesBean();
			Boolean isSuccess = false;
		   try {
				
				int value = 0;
				
				value = jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_TERRITORY_ALLOCATION_DDTL, taCode);
				value = jdbcTemplate.update(TerritorySalesQueryUtil.DELETE_TERRITORY_ALLOCATION_HDR, taCode);
				
				isSuccess = true;
				agentBean.setIsSuccess(isSuccess);
				
			} catch (DataAccessException e) {
				e.printStackTrace();
				LOGGER.error("Error in delete", e);
			}

			return agentBean;
		}


		@Override
		public TerritorySalesResultBean getPODListForExcel(TerritorySalesBean bean) {
			TerritorySalesResultBean resultbean = new TerritorySalesResultBean();
			
			
			List<TerritorySalesBean> finalList = new ArrayList<TerritorySalesBean>();
			
			
			
			String[] arr = {"Far East", "SOUTH EAST ASIA", "SOUTH ASIA", "MIDDLE EAST", "RED SEA", "EAST AFRICA", "MEDITERRANEAN"};
			String[] arr1 = {"FA", "SEA", "SA", "ME", "RS", "EA", "MED"};
			//String[] arr2 = {"FA","SEA","SA","ME","RS", "EA", "MED"};
			
			try {
				
				for(int i=0;i<arr1.length;i++) {
					TerritorySalesBean listbean = new TerritorySalesBean();
					List<TerritorySalesBean> podList = new ArrayList<TerritorySalesBean>();
					listbean.setRegion(arr[i]);
					listbean.setRegCode(arr1[i]);
				
					podList = jdbcTemplate.query( TerritorySalesQueryUtil.GET_TERRITORY_OUTLOOK_SUMMARY_POD_LIST,new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class), arr1[i]);
					
					listbean.setlTerritorySalesBean(podList);
					finalList.add(listbean);
				
				}	
				resultbean.setPodListForExcel(finalList);	
				
			}catch (DataAccessException e) {
				e.printStackTrace();
				LOGGER.error("Error in List", e);
			}
			return resultbean;
		}
		
  //Added 28/11/2023
		
		@Override
		public TerritorySalesBean requestSave(TerritorySalesBean bean) throws Exception {
			int id=0;
			TerritorySalesBean bean1 =new TerritorySalesBean();
			
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
                int count =  jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_COUNT, Integer.class,bean.getTsCode());
				
				if(count>0) {
	                
					jdbcTemplate.update(TerritorySalesQueryUtil.Update, bean.getTsCode());

				}

                id = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.Insert_Request_detail, Integer.class,bean.getTsCode(),userDetails.getUserId());

				if(id>0) {
					Email email1 = new Email();
					StringBuffer st = new StringBuffer();
					
					Date todaydate = new Date();
					SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
					
					bean1 = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_DETAIL,new Object[] { bean.getTsCode() },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	

					st.append("<html><body >");
                    st.append(" <FONT face=Verdana size=2 color='NAVY'> Dear "+ "Sir/Madam" + "\n, ");
                    st.append("<br>");
					st.append("<br>");
                    st.append("<FONT face=Verdana size=2 color='NAVY'>"+userDetails.getUsername()+"-"+userDetails.getUserId()+" has send request to edit Territory Outlook for Territory "+bean1.getTerritorycode()+"("+bean1.getLocation()+")"+", for the month of "+bean1.getMonth()+" "+bean1.getYear()+".");
                    st.append("<br>");
					st.append("<br>");
                    st.append("<br>");
					st.append("<span> Warm regards, </span> <br>");
					st.append("<span> Team swifly</span> <br>");
					st.append("</body></html>");
					
					String fromMailId = "appsupport@marsaocean.com";
					String toIds="";
					if(bean1.getRegion().equalsIgnoreCase("SEA") ||bean1.getRegion().equalsIgnoreCase("FA")) {
						 toIds = "appsupport@marsaocean.com";
					}else if(bean1.getRegion().equalsIgnoreCase("SA")) {
						 toIds = "appsupport@marsaocean.com";
					}else if(bean1.getRegion().equalsIgnoreCase("ME")) {
						 toIds = "appsupport@marsaocean.com";
					}else if(bean1.getRegion().equalsIgnoreCase("RS") ||bean1.getRegion().equalsIgnoreCase("MED")) {
						 toIds = "appsupport@marsaocean.com";
					}
					String ccIds = "support@paragondynamics.in";
					String bccIds = "appsupport@marsaocean.com";
					//String ccIds = "karthikav@paragondynamics.in";
					//String toIds = "karthikav@paragondynamics.in";
					
					String[] to = separtormailIds(toIds);
					String[] cc = separtormailIds(ccIds);
					String[] bcc = separtormailIds(bccIds);
					
					email1.setFromEmailAddress(fromMailId);
					email1.setToEmailAddress(to);
					email1.setCcEmailAddress(cc);
					email1.setBccEmailAddress(bcc);
					
					
					String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
					st.append("<br><br>");
					st.append("This is a system-generated mail.Please Do NOT reply to this mail ID.");
					st.append("<br><br><b>Warm kind regards, </b><br><b> Team swifly </b>");
					st.append("<br><br>");
					st.append("<img style='width:86px;height:33px;' src=" + logoImage + ">");
					
					email1.setBodyHtml(st.toString());
                    
					email1.setSubject("Request for Edit Territory OutLook");
					//MailUtility.sendMailRRR(email1, "");
					String frommail = String.join(",", fromMailId);
					 String tomail = String.join(",", to);
						String bccmail = String.join(",", bcc);
						String ccmail = String.join(",", cc);

						 String result =MailUtility.multiSmtpTDR(email1, "");
						 if(result.equalsIgnoreCase("")) {
								 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "Request for Edit Territory OutLook",userDetails.getUserId(),"Success",frommail,tomail,ccmail,bccmail,email1.getSubject(),email1.getBodyHtml(),"");

						 }else {
							    
							 
								 jdbcTemplate.update(CommonUtilityQueryUtil.SAVE_MAIL_DOCS, "Request for Edit Territory OutLook",userDetails.getUserId(),"Failed",frommail,tomail,ccmail,bccmail,email1.getSubject(),email1.getBodyHtml(),result);

						 }
				}
				
				if(id>0) {
					bean.setIsSuccess(true);	
				}else {
					bean.setIsSuccess(false);	
				}
			}catch (DataAccessException e) {
				e.printStackTrace();
				bean.setIsSuccess(false);
			}
			return bean;
		}
		
		
		public static String[] separtormailIds(String toAdd) throws Exception {

			String[] str = toAdd.split(",");
			return str;
		}
		
		@Override
		public TerritorySalesBean getRequestVerify(TerritorySalesBean bean) throws Exception {
			TerritorySalesBean bean1 =new TerritorySalesBean();
			
			try {
				
				int con =  jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_COUNT, Integer.class,bean.getTsCode());

			 if(con>0) {
				int count =  jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_COUNT1, Integer.class,bean.getTsCode());
				
				if(count>=1) {
					bean1 = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_REQUEST_DETAIL,new Object[] { bean.getTsCode() },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
					bean1.setIsSuccess(true); 	
				}else if(count==0) {
					Boolean Flag =  jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_EDIT_CHECK, Boolean.class,bean.getTsCode());
					if(Flag==true) {
						bean1 = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_REQUEST_DETAIL,new Object[] { bean.getTsCode() },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
						bean1.setIsSuccess(true); 
					}
				}else {
					bean1.setIsSuccess(false); 
				}
			 }
				
			}catch (DataAccessException e) {
				e.printStackTrace();
				bean1.setIsSuccess(false);
		    }
			return bean1;
		}
		
		@Override
		public TerritorySalesBean getRequestDetails(TerritorySalesBean bean) throws Exception {
			TerritorySalesBean bean1 =new TerritorySalesBean();
			
			try {
				
				bean1 = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_REQUEST_EDIT,new Object[] { bean.getTsCode() },new BeanPropertyRowMapper<TerritorySalesBean>(TerritorySalesBean.class));	
				bean1.setIsSuccess(true);
			}catch (DataAccessException e) {
				e.printStackTrace();
				bean1.setIsSuccess(false);
		    }
			return bean1;
		}
		
		@Override
		public TerritorySalesBean approve(TerritorySalesBean bean) throws Exception {
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				int i=jdbcTemplate.update(TerritorySalesQueryUtil.Update_approve_details,userDetails.getUserId(),bean.getTsCode());
				
				if(i>0) {
					bean.setIsSuccess(true);	
				}else {
					bean.setIsSuccess(false);	
				}
				
			}catch (DataAccessException e) {
				e.printStackTrace();
				bean.setIsSuccess(false);
			}
			return bean;
		}
		
		@Override
		public TerritorySalesBean editCheck(String tsCode) throws Exception {
			TerritorySalesBean bean1 =new TerritorySalesBean();
			
			try {
				
				Boolean Flag =  jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_EDIT_CHECK, Boolean.class,tsCode);

				if(Flag==true) {
				  bean1.setIsSuccess(true);	
				}else {
				  bean1.setIsSuccess(false);
				  bean1.setMessage("Cannot edit..! Approved time is out .Please send request for edit.");
				}
				
				
			}catch (DataAccessException e) {
				e.printStackTrace();
				bean1.setIsSuccess(false);
		    }
			return bean1;
		}
}
