package com.feedertech.master.utilizationReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailDAO;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;

@Repository
@Transactional
public class UtilizationReportDaoImpl implements UtilizationReportDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	GeneralInvoiceDao generalInvoiceDao;
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;  
	 

	@Override
	public UtilizationReportResultBean searchForRef(UtilizationReportBean utilBean) {
		UtilizationReportResultBean resultBean = new UtilizationReportResultBean();
		List<UtilizationReportBean> searchList1 = new ArrayList<>();
		List<UtilizationReportBean> searchList = new ArrayList<>();
		try { 
			
//			if(utilBean.getService().equalsIgnoreCase("STS") && utilBean.getService().equalsIgnoreCase("UAE-UMQ")){
//				searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_STS_UTILIZATION,new Object[]{utilBean.getService(),utilBean.getFromDate(),
//						 utilBean.getToDate()},
//						 new BeanPropertyRowMapper<>(UtilizationReportBean.class));
//			}else{
			 searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_UTILIZATION_TEUS,new Object[]{utilBean.getService(),utilBean.getFromDate(),
					 utilBean.getToDate()},
					 new BeanPropertyRowMapper<>(UtilizationReportBean.class));
//			}
			
  			int i = 0;
			for (UtilizationReportBean bean : searchList1) {
				UtilizationReportBean result = new UtilizationReportBean(); 
			 
				result.setSector(bean.getSector());
				result.setVoyage(bean.getVoyage());
				result.setVessel(bean.getVessel());
				result.setSailingDate(bean.getSailingDate());
				result.setPol(bean.getPol());
				result.setPod(bean.getPod());
				result.setPolBound(bean.getPolBound());
				result.setPodBound(bean.getPodBound());
				result.setEbDischargeTeus(bean.getEbDischargeTeus());
				result.setWbDischargeTeus(bean.getWbDischargeTeus());
				result.setNbDischargeTeus(bean.getNbDischargeTeus());
				result.setSbDischargeTeus(bean.getSbDischargeTeus());
				
				result.setEbAllocationTeus(bean.getEbAllocationTeus());
				result.setWbAllocationTeus(bean.getWbAllocationTeus());
				result.setNbAllocationTeus(bean.getNbAllocationTeus());
				result.setSbAllocationTeus(bean.getSbAllocationTeus());
				
				result.setEbUtilizationTeus(bean.getEbUtilizationTeus());
				result.setWbUtilizationTeus(bean.getWbUtilizationTeus());
				result.setNbUtilizationTeus(bean.getNbUtilizationTeus());
				result.setSbUtilizationTeus(bean.getSbUtilizationTeus());
				 
				result.setEbDischargeTons(bean.getEbDischargeTons());
				result.setWbDischargeTons(bean.getWbDischargeTons());
				result.setNbDischargeTons(bean.getNbDischargeTons());
				result.setSbDischargeTons(bean.getSbDischargeTons());
				
				result.setEbAllocationTons(bean.getEbAllocationTons());
				result.setWbAllocationTons(bean.getWbAllocationTons());
				result.setNbAllocationTons(bean.getNbAllocationTons());
				result.setSbAllocationTons(bean.getSbAllocationTons());
				
				result.setEbUtilizationTons(bean.getEbUtilizationTons());
				result.setWbUtilizationTons(bean.getWbUtilizationTons());
				result.setNbUtilizationTons(bean.getNbUtilizationTons());
				result.setSbUtilizationTons(bean.getSbUtilizationTons());  
				 
				searchList.add(result);
				resultBean.setSearchList(searchList);
			}
			resultBean.setMessage("success");
		} catch (Exception e) {
 			resultBean.setMessage("failure");
 			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	
	@Override
	public UtilizationReportResultBean searchForRef1(UtilizationReportBean utilBean) {
		UtilizationReportResultBean resultBean = new UtilizationReportResultBean();
		List<UtilizationReportBean> searchList1 = new ArrayList<>();
		List<UtilizationReportBean> searchList = new ArrayList<>();
		try {
			 
			 searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_UTILIZATION_TONS,new Object[]{utilBean.getService(),utilBean.getFromDate(),
					 utilBean.getToDate()},
					 new BeanPropertyRowMapper<>(UtilizationReportBean.class));
 
 			for (UtilizationReportBean bean : searchList1) {
				UtilizationReportBean result = new UtilizationReportBean(); 
			 
				result.setSector(bean.getSector());
				result.setVoyage(bean.getVoyage());
				result.setVessel(bean.getVessel());
				result.setSailingDate(bean.getSailingDate());
				result.setPol(bean.getPol());
				result.setPod(bean.getPod());
				result.setPolBound(bean.getPolBound());
				result.setEbDischargeTons(bean.getEbDischargeTons());
				result.setWbDischargeTons(bean.getWbDischargeTons());
				result.setNbDischargeTons(bean.getNbDischargeTons());
				result.setSbDischargeTons(bean.getSbDischargeTons());
				
				result.setEbAllocationTons(bean.getEbAllocationTons());
				result.setWbAllocationTons(bean.getWbAllocationTons());
				result.setNbAllocationTons(bean.getNbAllocationTons());
				result.setSbAllocationTons(bean.getSbAllocationTons());
				
				result.setEbUtilizationTons(bean.getEbUtilizationTons());
				result.setWbUtilizationTons(bean.getWbUtilizationTons());
				result.setNbUtilizationTons(bean.getNbUtilizationTons());
				result.setSbUtilizationTons(bean.getSbUtilizationTons());  
				searchList.add(result);
				resultBean.setSearchListdata(searchList);
			}
			resultBean.setMessage("success");
		} catch (Exception e) {
 			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
  

	@Override
	public UtilizationReportResultBean getchartSearch(UtilizationReportBean vesselPerf) {
		UtilizationReportResultBean resultBean = new UtilizationReportResultBean();
		List<UtilizationReportBean> searchList1 = new ArrayList<>();
		List<UtilizationReportBean> searchList = new ArrayList<>();
		try { 
			 searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_UTILIZATION_TEUS,new Object[]{vesselPerf.getService(),vesselPerf.getFromDate(),
					 vesselPerf.getToDate()},
					 new BeanPropertyRowMapper<>(UtilizationReportBean.class));

			
  			int i = 0;
			for (UtilizationReportBean bean : searchList1) {
				UtilizationReportBean result = new UtilizationReportBean(); 
			 
				result.setSector(bean.getSector());
				result.setVoyage(bean.getVoyage());
				result.setVessel(bean.getVessel());
				result.setSailingDate(bean.getSailingDate());
				result.setPol(bean.getPol());
				result.setPod(bean.getPod());
				result.setPolBound(bean.getPolBound());
				result.setPodBound(bean.getPodBound());
				result.setEbDischargeTeus(bean.getEbDischargeTeus());
				result.setWbDischargeTeus(bean.getWbDischargeTeus());
				result.setNbDischargeTeus(bean.getNbDischargeTeus());
				result.setSbDischargeTeus(bean.getSbDischargeTeus());
				
				result.setEbAllocationTeus(bean.getEbAllocationTeus());
				result.setWbAllocationTeus(bean.getWbAllocationTeus());
				result.setNbAllocationTeus(bean.getNbAllocationTeus());
				result.setSbAllocationTeus(bean.getSbAllocationTeus());
				
				result.setEbUtilizationTeus(bean.getEbUtilizationTeus());
				result.setWbUtilizationTeus(bean.getWbUtilizationTeus());
				result.setNbUtilizationTeus(bean.getNbUtilizationTeus());
				result.setSbUtilizationTeus(bean.getSbUtilizationTeus());
				 
				result.setEbDischargeTons(bean.getEbDischargeTons());
				result.setWbDischargeTons(bean.getWbDischargeTons());
				result.setNbDischargeTons(bean.getNbDischargeTons());
				result.setSbDischargeTons(bean.getSbDischargeTons());
				
				result.setEbAllocationTons(bean.getEbAllocationTons());
				result.setWbAllocationTons(bean.getWbAllocationTons());
				result.setNbAllocationTons(bean.getNbAllocationTons());
				result.setSbAllocationTons(bean.getSbAllocationTons());
				
				result.setEbUtilizationTons(bean.getEbUtilizationTons());
				result.setWbUtilizationTons(bean.getWbUtilizationTons());
				result.setNbUtilizationTons(bean.getNbUtilizationTons());
				result.setSbUtilizationTons(bean.getSbUtilizationTons());  
				 
				searchList.add(result);
				resultBean.setSearchList(searchList);
			}
			
			List<UtilizationReportBean> last8WBVoyages = new ArrayList<>();
			List<UtilizationReportBean> last8EBVoyages = new ArrayList<>();
			List<UtilizationReportBean> last8SBVoyages = new ArrayList<>();
			List<UtilizationReportBean> last8NBVoyages = new ArrayList<>();
			int countWB = 0;
			int countEB = 0;
			int countSB = 0;
			int countNB = 0;

			for (int j = resultBean.getSearchList().size() - 1; j >= 0; j--) {
			    UtilizationReportBean bean = searchList.get(j);

			    if (bean.getPolBound() != null && bean.getPolBound().equals("WB") && countWB < 8) {
			        last8WBVoyages.add(bean);
			        countWB++;
			    } else if (bean.getPolBound() != null && bean.getPolBound().equals("EB") && countEB < 8) {
			        last8EBVoyages.add(bean);
			        countEB++;
			    } else if (bean.getPolBound() != null && bean.getPolBound().equals("SB") && countSB < 8) {
			        last8SBVoyages.add(bean);
			        countSB++;
			    } else if ( bean.getPolBound() != null && bean.getPolBound().equals("NB") && countNB < 8) {
			        last8NBVoyages.add(bean);
			        countNB++;
			    }

			    if (countWB >= 8 && countEB >= 8 && countSB >= 8 && countNB >= 8) {
			        break; // Stop iterating once you have collected 8 voyages for each polBound
			    }
			}
 
	         resultBean.setWbound(last8WBVoyages);
	         resultBean.setEbound(last8EBVoyages);
	         resultBean.setSbound(last8SBVoyages);
	         resultBean.setNbound(last8NBVoyages);
			resultBean.setMessage("success");
		} catch (Exception e) {
 			resultBean.setMessage("failure");
 			e.printStackTrace();
		}
		return resultBean;
	}

  
	@Override
	public UtilizationReportResultBean getdynamicPortvalues(UtilizationReportBean bean) {
		List<Map<String, Object>> rows1= new ArrayList<>();
	    List<Map<String, Object>> rows2= new ArrayList<>();
		List<Map<String, Object>> rows3= new ArrayList<>();
	    List<Map<String, Object>> rows4= new ArrayList<>();
 	    List<UtilizationReportBean> searchList1 = new ArrayList<>();
	    List<String> polBoundList = new ArrayList<>();
	    UtilizationReportResultBean rbean =  new UtilizationReportResultBean();
	    List<Map<String, Object>> emptyList = new ArrayList<>();
	    rbean.setNblist(emptyList); 
	     rbean.setSblist(emptyList);  
	     rbean.setWblist(emptyList);
	     rbean.setEblist(emptyList);
	    String name1 = "NORTH";
	    String name2 = "SOUTH"; 
	    String name3 = "WEST";
	    String name4 = "EAST"; 

	try {
		 searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_UTILIZATION_TEUS,new Object[]{bean.getService(),bean.getFromDate(),
				 bean.getToDate()},
				 new BeanPropertyRowMapper<>(UtilizationReportBean.class));
		 
		int value;

		 for (UtilizationReportBean bean1 : searchList1) {
			    String polBound = bean1.getPolBound();
			    polBoundList.add(polBound);
			}
		 if (polBoundList != null) {
				/*
				 * boolean hasOtherBounds = polBoundList.stream()
				 * .filter(Objects::nonNull) // Filter out null values
				 * .anyMatch(bound -> !bound.equals("NB") &&
				 * !bound.equals("SB"));
				 * 
				 * 
				 * 
				 * boolean hasOnlyWBOrEB = polBoundList.stream()
				 * .filter(Objects::nonNull) .allMatch(bound ->
				 * bound.equals("WB") || bound.equals("EB"));
				 * 
				 * if(hasOtherBounds != hasOnlyWBOrEB){ value = 0; }else{ value
				 * = 1; }
				 */



		 /*if (value == 0) {
		     UtilizationReportResultBean result = getdynamicPortvalues1(bean);
		     rbean.setNblist(result.getNblist()); 
		     rbean.setSblist(result.getSblist());  
		     rbean.setWblist(result.getWblist());
		     rbean.setEblist(result.getEblist());
		     rbean.setBoundNameOne(result.getBoundNameOne());
		     rbean.setBoundNameTwo(result.getBoundNameTwo());
		     rbean.setBoundNameThree(result.getBoundNameThree());
		     rbean.setBoundNameFour(result.getBoundNameFour());
		 } else if (polBoundList.contains("NB") && polBoundList.contains("SB")) {*/
		     String NBVALUES = jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_NB_VALUES,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
		     String SBVALUES = jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_SB_VALUES,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
		     rows1 = jdbcTemplate.queryForList(NBVALUES);
		     rows2 = jdbcTemplate.queryForList(SBVALUES);
		     rbean.setNblist(rows1); 
			 rbean.setSblist(rows2);  
			 rbean.setBoundNameOne(name1);
			 rbean.setBoundNameTwo(name2);
			 rbean.setBoundNameThree(name3);
			 rbean.setBoundNameFour(name4);
//		 } else if (polBoundList.contains("WB") && polBoundList.contains("EB")) {
		     String EBVALUES = jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_EB_VALUES,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
		     String WBVALUES = jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_WB_VALUES,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
		     rows3 = jdbcTemplate.queryForList(WBVALUES);
		     rows4 = jdbcTemplate.queryForList(EBVALUES);
		     rbean.setWblist(rows3); 
			 rbean.setEblist(rows4);
			 rbean.setBoundNameOne(name1);
			 rbean.setBoundNameTwo(name2);
			 rbean.setBoundNameThree(name3);
			 rbean.setBoundNameFour(name4);
//		 }
		 
		 
		 }
  

	 }
	
		 catch (Exception e) {
		 e.printStackTrace();
	 }
	return rbean;
 }



	@Override
	public UtilizationReportResultBean getdynamicPortvalues1(UtilizationReportBean bean) {
		
		List<Map<String, Object>> rows1 = new ArrayList<>();
	    List<Map<String, Object>> rows2 = new ArrayList<>();
	    List<Map<String, Object>> rows3 = new ArrayList<>();
	    List<Map<String, Object>> rows4 = new ArrayList<>();
   	    UtilizationReportResultBean rbean =  new UtilizationReportResultBean();
   	    List<Map<String, Object>> emptyList = new ArrayList<>();
	    rbean.setNblist(emptyList); 
	     rbean.setSblist(emptyList);  
	     rbean.setWblist(emptyList);
	     rbean.setEblist(emptyList);
	    String name1;
	    String name2;
	    String name3;
	    String name4;

	try { 
			if(bean.getService().equalsIgnoreCase("MPG")) {
				String NBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_MPG_NB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
				 String SBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_MPG_SB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
				 name1= "NORTH";
				 name2= "SOUTH";
				 rows1 = jdbcTemplate.queryForList(NBVALUES);
				 rows2 = jdbcTemplate.queryForList(SBVALUES);
		 
				 String EBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_MPG_EB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
				 String WBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_MPG_WB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
				 name3= "WEST";
				 name4= "EAST";
				 rows3 = jdbcTemplate.queryForList(WBVALUES);
				 rows4 = jdbcTemplate.queryForList(EBVALUES);
			}else {
			 String NBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_NB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
			 String SBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_SB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
			 name1= "NORTH";
			 name2= "SOUTH";
			 rows1 = jdbcTemplate.queryForList(NBVALUES);
			 rows2 = jdbcTemplate.queryForList(SBVALUES);
	 
			 String EBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_EB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
			 String WBVALUES =  jdbcTemplate.queryForObject(UtilizationReportQueryUtil.GET_WB_VALUES_ROB,new Object[] {bean.getService(),bean.getFromDate(),bean.getToDate()}, String.class);
			 name3= "WEST";
			 name4= "EAST";
			 rows3 = jdbcTemplate.queryForList(WBVALUES);
			 rows4 = jdbcTemplate.queryForList(EBVALUES);
			}
 
		 rbean.setNblist(rows1); 
		 rbean.setSblist(rows2);  
		 rbean.setWblist(rows3);
		 rbean.setEblist(rows4);
		 rbean.setBoundNameOne(name1);
		 rbean.setBoundNameTwo(name2);
		 rbean.setBoundNameThree(name3);
		 rbean.setBoundNameFour(name4);

	 }
	
		 catch (Exception e) {
		 e.printStackTrace();
	 }
	return rbean;
 }



	@Override
	public UtilizationReportResultBean getdynamicPortvalues2(UtilizationReportBean vesselPerf) {
		UtilizationReportResultBean resultBean = new UtilizationReportResultBean();
		List<UtilizationReportBean> searchList1 = new ArrayList<>();
		List<UtilizationReportBean> searchList = new ArrayList<>();
		try { 
			 searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_UTILIZATION_ONBOARD_DETAILS,new Object[]{vesselPerf.getService(),vesselPerf.getFromDate(),
					 vesselPerf.getToDate()},
					 new BeanPropertyRowMapper<>(UtilizationReportBean.class));

			
  			int i = 0;
			for (UtilizationReportBean bean : searchList1) {
				UtilizationReportBean result = new UtilizationReportBean(); 
			 
				 
				result.setVoyage(bean.getVoyage()); 
				result.setPol(bean.getPol()); 
				result.setSeq(bean.getSeq());
				result.setSailingDate(bean.getSailingDate()); 
				result.setLoadTeus(bean.getLoadTeus());
				result.setLoadTon(bean.getLoadTon());
				result.setDisTeus(bean.getDisTeus());
				result.setDisTon(bean.getDisTon());
				result.setOnbTeus(bean.getOnbTeus());
				
				result.setOnbTon(bean.getOnbTon());
				result.setAlloTeus(bean.getAlloTeus());
				result.setAlloTon(bean.getAlloTon());
				result.setUtiTeus(bean.getUtiTeus());
				
				result.setUtiTon(bean.getUtiTon());
				result.setDiffTeus(bean.getDiffTeus());
				result.setDiffTon(bean.getDiffTon());
				 
				searchList.add(result);
				resultBean.setVoyageData(searchList);
				resultBean.setMessage("success");
			} 
		
		} catch (Exception e) {
 			resultBean.setMessage("failure");
 			e.printStackTrace();
		}
		return resultBean;
	}



	@Override
	public UtilizationReportResultBean proformaVsActualSearch(UtilizationReportBean vesselPerf) {
		UtilizationReportResultBean resultBean = new UtilizationReportResultBean();
		List<UtilizationReportBean> searchList1 = new ArrayList<>();
		List<UtilizationReportBean> searchList = new ArrayList<>();
		try { 
			
			if(vesselPerf.getPortPair().isEmpty() && vesselPerf.getVoyageCode().isEmpty()){
				 searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_ProformaActual_voyageWise,new Object[]{vesselPerf.getVesselCode(),
						 vesselPerf.getFromDate(),vesselPerf.getToDate(), vesselPerf.getSector(), vesselPerf.getVoyageCode(), vesselPerf.getPortPair() },
						 new BeanPropertyRowMapper<>(UtilizationReportBean.class));
				 
				 for (UtilizationReportBean bean : searchList1) {
						UtilizationReportBean result = new UtilizationReportBean(); 
					 
						result.setVoyage(bean.getVoyage());
 						result.setActualspeed(bean.getActualspeed());
						result.setProformaspeed(bean.getProformaspeed());  
						searchList.add(result);
						resultBean.setSearchList(searchList);
					} 
				 
			}else{
				 searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_ProformaActual_portWise,new Object[]{vesselPerf.getVesselCode(),vesselPerf.getVoyageCode(),
						 vesselPerf.getFromDate(),vesselPerf.getToDate(), vesselPerf.getSector(),vesselPerf.getPortPair()},
						 new BeanPropertyRowMapper<>(UtilizationReportBean.class));
			
				 for (UtilizationReportBean bean : searchList1) {
						UtilizationReportBean result = new UtilizationReportBean(); 
					 
						result.setVoyage(bean.getVoyage());
						result.setPort(bean.getPort());
						result.setActualspeed(bean.getActualspeed());
						result.setProformaspeed(bean.getProformaspeed());  
						searchList.add(result);
						resultBean.setSearchListdata(searchList);
					} 
			}
			  
			
			 
			resultBean.setMessage("success");
		} catch (Exception e) {
 			resultBean.setMessage("failure");
 			e.printStackTrace();
		}
		return resultBean;
	}



	@Override
	public List<UtilizationReportBean> generateSpeedExcel(String sector, String vessel, String voyage, String fromDate, String toDate, String portPair) {
		List<UtilizationReportBean> searchList1 = new ArrayList<>();
		try {
			searchList1 = jdbcTemplate.query(UtilizationReportQueryUtil.GET_ProformaActual_portWise_report,new Object[]{vessel,voyage,
					fromDate,toDate, sector, portPair},
					 new BeanPropertyRowMapper<>(UtilizationReportBean.class));
		} catch (Exception e) {
 			e.printStackTrace();
		}
		return searchList1;
	}



	@Override
	public List<Map<String, Object>> getdynamicPortvaluesIMSWBPods(UtilizationReportBean bean) {
		List<Map<String, Object>> rows = null;
	try {
		 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.getPods,bean.getService(),bean.getFromDate(),bean.getToDate());
	 } catch (Exception e) {
		 e.printStackTrace();
	 }
	return rows;
 }
	
	@Override
	public List<Map<String, Object>> getdynamicPortvaluesIMSWBPols(UtilizationReportBean bean, String pod) {
		List<Map<String, Object>> rows = null;
	try {
		 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.getPols,bean.getService(),bean.getFromDate(),bean.getToDate(),pod);
	 } catch (Exception e) {
		 e.printStackTrace();
	 }
	return rows;
 }
	
	@Override
	public List<Map<String, Object>> getdynamicPortvaluesIMSWB(UtilizationReportBean bean, String pod) {
		List<Map<String, Object>> rows = null;
	try {
		 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.getWBList,bean.getService(),bean.getFromDate(),bean.getToDate(),pod);
	 } catch (Exception e) {
		 e.printStackTrace();
	 }
	return rows;
 }



	@Override
	public List<Map<String, Object>> getdynamicPortvaluesIMSEBPods(UtilizationReportBean bean) {
		List<Map<String, Object>> rows = null;
	try {
		 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.getEBPods,bean.getService(),bean.getFromDate(),bean.getToDate());
	 } catch (Exception e) {
		 e.printStackTrace();
	 }
	return rows;
 }



	@Override
	public List<Map<String, Object>> getdynamicPortvaluesIMSEBPols(UtilizationReportBean bean, String pod) {
		List<Map<String, Object>> rows = null;
	try {
		 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.getEBPols,bean.getService(),bean.getFromDate(),bean.getToDate(),pod);
	 } catch (Exception e) {
		 e.printStackTrace();
	 }
	return rows;
 }



	@Override
	public List<Map<String, Object>> getdynamicPortvaluesIMSEB(UtilizationReportBean bean, String pod) {
		List<Map<String, Object>> rows = null;
	try {
		 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.getEBList,bean.getService(),bean.getFromDate(),bean.getToDate(),pod);
	 } catch (Exception e) {
		 e.printStackTrace();
	 }
	return rows;
 }



	@Override
	public List<Map<String, Object>> getdynamicPortvaluesJJS(UtilizationReportBean bean) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rows = null;
		try {
			 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.GET_JJS_SUMMARY,bean.getService(),bean.getFromDate(),bean.getToDate());
		 } catch (Exception e) {
			 e.printStackTrace();
		 }
		return rows;
	}



	@Override
	public List<Map<String, Object>> getPortListJJS(UtilizationReportBean bean) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rows = null;
		try {
			 rows = jdbcTemplate.queryForList(UtilizationReportQueryUtil.GET_JJS_PORTLIST,bean.getService(),bean.getFromDate(),bean.getToDate());
		 } catch (Exception e) {
			 e.printStackTrace();
		 }
		return rows;
	}
	
}
