package com.feedertech.mis.utilization;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.dashboardscreen.AdministratorBean;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportBean;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportQueryUtil;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;

@Repository
public class UtilizationDaoImpl implements UtilizationDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<SelectivityBean> getLoadingVesselList() {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(UtilizationQueryUtil.SELECT_LOADING_VESSEL_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}

	@Override
	public ChartBean getVoyageList_new(String vesselId, String serviceId) {
		ChartBean chartBean = new ChartBean();
	
		
		List<AdministratorBean> voyageList = new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();

		String voyageId = "";
		try {
			voyageList = jdbcTemplate.query(UtilizationQueryUtil.SELECT_LOADING_VESSEL_VOYAGE_LIST_with_sector, new Object[] { vesselId,serviceId }, new BeanPropertyRowMapper<>(
					AdministratorBean.class));
			
			if(voyageList.isEmpty() && !vesselId.isEmpty()) {
				
			String query = "select distinct v.voyage_id voyage,ve.vessel_capacity,net_reg_ton as vesselWeight from loading_summary ls "
						+ "inner join voyage v on v.voyage_id = ls.voyage_id "
						+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
						+ "where ls.sailing_dt <= now() and ve.vessel_code in ("+vesselId+") and v.sector_id = '"+serviceId+"' " 
						+ "order by v.voyage_id desc ";
			
			voyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(AdministratorBean.class));
				
			}
			
			for (AdministratorBean voyageBean : voyageList) {
				
				voyageId = voyageBean.getVoyage();
				chartLabel.add(voyageId);
				
			}
			chartBean.setVoyageList(voyageList);
			chartBean.setChartLabel(chartLabel);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("", "F3605", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return chartBean;
		}
				
	@SuppressWarnings("deprecation")
	@Override
	public ChartBean getVesselPerformance(String vesselId,String slotId) {
		ChartBean chartBean = new ChartBean();
		String voyageId = "";
		double portUtils = 0,weightUtils=0;
		List<AdministratorBean> tempList = new ArrayList<>();
		List<AdministratorBean> voyageList = new ArrayList<>();
		List<AdministratorBean> portList = new ArrayList<>();
		List<Double> chartMeasures = new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();
		double totVoyageUtil = 0,totWeightUtil=0;
		int noOfVoyages = 0;
		DecimalFormat df = new DecimalFormat("#.##");
		int totRobFrEachVoyage = 0,finTotRobFrEachVoyage=0;
		double totRobWeightFrEachVoyage=0,finTotRobWeightFrEachVoy=0;
		try {
			voyageList = jdbcTemplate.query(UtilizationQueryUtil.SELECT_LOADING_VESSEL_VOYAGE_LIST, new Object[] { vesselId }, new BeanPropertyRowMapper<>(
					AdministratorBean.class));
			
			// Vessel as Multi Selectivity
			if(voyageList.isEmpty() && !vesselId.isEmpty()) {
				
				String query = "select distinct v.voyage_id voyage,ve.vessel_capacity,net_reg_ton as vesselWeight from loading_summary ls "
							+ "inner join voyage v on v.voyage_id = ls.voyage_id "
							+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
							+ "where ls.sailing_dt <= now() and ve.vessel_code in ("+vesselId+") " 
							+ "order by v.voyage_id desc ";
				
				voyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(AdministratorBean.class));
					
				}
			
			
			for (AdministratorBean voyageBean : voyageList) {
				
				/**
				 * Get Capacity based On Service
				 */
				chartBean.setInitVesselCapacity(voyageBean.getVesselCapacity());
				chartBean.setInitVesselWeight(voyageBean.getVesselWeight());
				List<Map<String,Object>> vesselCapaBasedVoya=jdbcTemplate.queryForList(UtilizationQueryUtil.GET_VESSEL_SERVICE_CAPACITY, new Object[] { voyageBean.getVoyage() });
				if(!vesselCapaBasedVoya.isEmpty()){
					for(Map<String,Object> valToIter:vesselCapaBasedVoya){
						voyageBean.setVesselCapacity(CommonExcelUtils.convertStringToDouble(String.valueOf(valToIter.get("total_capacity"))));
						voyageBean.setVesselWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(valToIter.get("total_weight"))));
						voyageBean.setServiceId(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(valToIter.get("sector_code"))));
					}
				}
				
				
				List<Map<String,Object>> serviceBasedVoya=null;
				if(!slotId.equals("0")){
					serviceBasedVoya=jdbcTemplate.queryForList(UtilizationQueryUtil.GET_SERVICE_ALLOCATION, new Object[] { vesselId,slotId });
					
					// Vessel and Slot as Multi Selectivity
					if(serviceBasedVoya.isEmpty() && (!vesselId.isEmpty() && !slotId.isEmpty())) {
					String Tquery = "SELECT SA.WEIGHT as slotallocweight,"
							+ " SA.TEUS as slotallocteus,SA.PERCENTAGE AS slotallocpercentage  "
							+ " FROM SERVICE_ALLOCATION SA  inner join vessel_service_master VSM  on SA.service_id=VSM.service_id where vessel_code in ("+vesselId+") and SA.MLO_CODE in ("+slotId+")  and  Alloc_type='V'   AND now()::Date"
							+ " BETWEEN SA.FROM_DATE AND SA.TO_DATE  ";
					
					serviceBasedVoya=jdbcTemplate.queryForList(Tquery);
					
					}
					
					
					if(!serviceBasedVoya.isEmpty()){
						for(Map<String,Object> valToIter:serviceBasedVoya){
							voyageBean.setAllocatedVesselCapacity(CommonExcelUtils.convertStringToDouble(String.valueOf(valToIter.get("slotallocteus"))));
							voyageBean.setAllocatedVesselWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(valToIter.get("slotallocweight"))));
						}
					}else{
						serviceBasedVoya=jdbcTemplate.queryForList(UtilizationQueryUtil.GET_VOYAGE_ALLOCATION, new Object[] { voyageBean.getVoyage(),slotId });
						
						// Slot as Multi Selectivity
						if(serviceBasedVoya.isEmpty() && !slotId.isEmpty()) {
						String Tquery = "SELECT VSA.WEIGHT as slotallocweight,  "
								+ " VSA.TOTAL_TUES AS slotallocteus,     VSA.PERCENTAGE AS slotallocpercentage 	"
								+ " FROM VOYAGE_SERVICE_ALLOCATION VSA   WHERE VOYAGE_ID = '"+voyageBean.getVoyage()+"' and CUSTOMER_CODE in ("+slotId+") "
								+ " AND now()::Date BETWEEN (VSA.FROM_DATE) AND (VSA.TO_DATE) and upper(VSA.Alloc_type)='V'  ";
						
						serviceBasedVoya=jdbcTemplate.queryForList(Tquery);
						
						}
						
						for(Map<String,Object> valToIter:serviceBasedVoya){
							voyageBean.setAllocatedVesselCapacity(CommonExcelUtils.convertStringToDouble(String.valueOf(valToIter.get("slotallocteus"))));
							voyageBean.setAllocatedVesselWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(valToIter.get("slotallocweight"))));
						}
					}
				}else{
					voyageBean.setAllocatedVesselCapacity(0.0);
					voyageBean.setAllocatedVesselWeight(0.0);
					voyageBean.setAllocatedVesselCapacityPerc(0.0);
					voyageBean.setAllocatedVesselWeightPerc(0.0);
				}
				
				
				List<Double> portChartMeasures = new ArrayList<>();
				List<String> portChartLabel = new ArrayList<>();
				voyageId = voyageBean.getVoyage();
				totRobFrEachVoyage = 0;
				finTotRobFrEachVoyage =0;
				finTotRobWeightFrEachVoy=0;
				try {
					Map<String,Object> robVoyageDetails = jdbcTemplate.queryForMap(UtilizationQueryUtil.GET_ROB_EACH_VOYAGE(voyageId,null,slotId));
					Collection<Object> Itrvalues=robVoyageDetails.values();
					totRobFrEachVoyage = CommonExcelUtils.convertStringToInt(String.valueOf(Itrvalues.toArray()[0]));
					totRobWeightFrEachVoyage =CommonExcelUtils.convertStringToDouble(String.valueOf(Itrvalues.toArray()[1]));
					
				} catch (EmptyResultDataAccessException em) {
					totRobFrEachVoyage = 0;
					totRobWeightFrEachVoyage =0;
				}
				finTotRobFrEachVoyage = totRobFrEachVoyage;
				finTotRobWeightFrEachVoy =totRobWeightFrEachVoyage;
				portList = jdbcTemplate.query(UtilizationQueryUtil.SELECT_PORT_LIST_NEW, new Object[] { voyageId }, new BeanPropertyRowMapper<>(
						AdministratorBean.class));
				int voyageCob = 0;
				double voyageWeight=0.0;
				for (AdministratorBean portBean : portList) {
					int totRobForEachPort=0;
					double totRobWeightForEachPort=0;
					double portPerc = 0;
					double weightPer = 0;
					try {
						AdministratorBean cobBean = jdbcTemplate.queryForObject(UtilizationQueryUtil.GET_COB(slotId), new Object[] { voyageId, voyageId, portBean.getPortSequence(),
								portBean.getPortSequence(), portBean.getPortSequence(), voyageId, voyageId, portBean.getPortSequence(), portBean.getPortSequence() },
								new BeanPropertyRowMapper<>(AdministratorBean.class));
						int robCheckCount=jdbcTemplate.queryForInt(UtilizationQueryUtil.CHECK_ROB_WISE,new Object[]{voyageId,portBean.getPol()});
						if(robCheckCount > 0){
							int portMinSeq=jdbcTemplate.queryForInt(UtilizationQueryUtil.GET_PORT_MIN_SEQ,new Object[]{voyageId,portBean.getPol()});
							if(portMinSeq == portBean.getPortSequence()){
								try {
									Map<String,Object> robVoyagePortDetails = jdbcTemplate.queryForMap(UtilizationQueryUtil.GET_ROB_EACH_VOYAGE(voyageId,portBean.getPol(),slotId));
									Collection<Object> portItrvalues=robVoyagePortDetails.values();
									totRobForEachPort = CommonExcelUtils.convertStringToInt(String.valueOf(portItrvalues.toArray()[0]));
									totRobWeightForEachPort =CommonExcelUtils.convertStringToDouble(String.valueOf(portItrvalues.toArray()[1]));
								} catch (EmptyResultDataAccessException em) {
									totRobForEachPort = 0;
									totRobWeightForEachPort =0;
								}
							}
						}
						finTotRobFrEachVoyage -=totRobForEachPort;
						finTotRobWeightFrEachVoy -=totRobWeightForEachPort;
						voyageCob = voyageCob + Math.abs(cobBean.getCount() + finTotRobFrEachVoyage);
						voyageWeight =voyageWeight + Math.abs(cobBean.getWeight() + finTotRobWeightFrEachVoy);
						portBean.setTeus(Math.round(Math.abs(cobBean.getCount() + finTotRobFrEachVoyage)));
						portBean.setWeight(Double.parseDouble(df.format(Math.abs(cobBean.getWeight() + finTotRobWeightFrEachVoy))));
						
						if(CommonExcelUtils.convertStringToDouble(String.valueOf(voyageBean.getAllocatedVesselCapacity())) > 0.0 && CommonExcelUtils.convertStringToDouble(String.valueOf(portBean.getTeus())) > 0.0){
							double portAllocPerc=calculateUtilization((finTotRobFrEachVoyage + cobBean.getCount()), voyageBean.getAllocatedVesselCapacity());
							portAllocPerc =Math.round(portAllocPerc * 100.0) / 100.0;
							portBean.setAllocatedVesselCapacityPerc(portAllocPerc);	
						}
						if(CommonExcelUtils.convertStringToDouble(String.valueOf(voyageBean.getAllocatedVesselWeight())) > 0.0 && CommonExcelUtils.convertStringToDouble(String.valueOf(portBean.getWeight())) > 0.0){
							double portAllocWeightPerc=calculateWeightUtilization(portBean.getWeight(),voyageBean.getAllocatedVesselWeight());
							portAllocWeightPerc =Math.round(portAllocWeightPerc * 100.0) / 100.0;
							portBean.setAllocatedVesselWeightPerc(portAllocWeightPerc);
							
						}
						
						if (cobBean.getCount() > 0 && voyageBean.getVesselCapacity() != null && voyageBean.getVesselCapacity() > 0) {
							portPerc = calculateUtilization((finTotRobFrEachVoyage + cobBean.getCount()), voyageBean.getVesselCapacity());
							portPerc = Math.round(portPerc * 100.0) / 100.0;
							portUtils += portPerc;
							portBean.setPercentage(portPerc);
							
							int portLoaded=jdbcTemplate.queryForInt(UtilizationQueryUtil.GET_PORT(slotId),new Object[] { voyageId, portBean.getPol(), portBean.getPortSequence()});
							portBean.setPortLoaded(portLoaded);
							portBean.setPortContribution(Math.round(calculateUtilization(portLoaded,voyageBean.getVesselCapacity())* 100.0) / 100.0);
						
							double emptyAvailableSpac=(voyageBean.getVesselCapacity() - (portBean.getTeus() - portLoaded));
							portBean.setPortEfficiency(Math.round(calculateUtilization(portLoaded,emptyAvailableSpac)* 100.0) / 100.0);
							
							weightPer=calculateWeightUtilization(portBean.getWeight(),voyageBean.getVesselWeight());
							weightPer = Math.round(weightPer * 100.0) / 100.0;
							weightUtils +=weightPer;
							portBean.setWeightPercentage(weightPer);
						}
					} catch (EmptyResultDataAccessException em) {
					}
					if (portUtils > 0 && portList.size() > 0) {
						totVoyageUtil += portUtils / portList.size();
						totWeightUtil +=weightUtils/portList.size();
						noOfVoyages++;
						portUtils = 0;
						weightUtils =0;
					}
					portChartLabel.add(portBean.getPol());
					portChartMeasures.add(portPerc);
				}
				voyageBean.setTeus(Math.round((float)voyageCob/portList.size()));
				voyageBean.setWeight(Double.parseDouble(df.format(Math.abs(voyageWeight/portList.size()))));
				voyageBean.setPortList(portList);
				if (totVoyageUtil > 0 && noOfVoyages > 0) {
					// double avg=totVoyageUtil/noOfVoyages;
					double avg = totVoyageUtil;
					chartMeasures.add(Double.parseDouble(df.format(avg)));
					voyageBean.setPercentage(Math.round(Double.parseDouble(df.format(avg)) * 100.0) / 100.0);
					voyageBean.setWeightPercentage(Math.round(Double.parseDouble(df.format(totWeightUtil)) * 100.0) / 100.0);
					//chartLabel.add(voyageId);
					noOfVoyages = 0;
					totVoyageUtil = 0;
				}
				chartLabel.add(voyageId);
				voyageBean.setPortChartLabel(portChartLabel);
				voyageBean.setPortChartMeasures(portChartMeasures);
				if(CommonExcelUtils.convertStringToDouble(String.valueOf(voyageBean.getAllocatedVesselCapacity())) > 0.0){
					voyageBean.setAllocatedVesselCapacityPerc(Double.parseDouble(df.format(Math.abs(voyageBean.getTeus()/voyageBean.getAllocatedVesselCapacity())*100)));	
				}
				if(CommonExcelUtils.convertStringToDouble(String.valueOf(voyageBean.getAllocatedVesselWeight())) > 0.0){
					voyageBean.setAllocatedVesselWeightPerc(Double.parseDouble(df.format(Math.abs(voyageBean.getWeight() /voyageBean.getAllocatedVesselWeight())*100)));
				}
				
				tempList.add(voyageBean);
				
			}
			chartBean.setVoyageList(tempList);
			chartBean.setChartLabel(chartLabel);
			chartBean.setChartMeasures(chartMeasures);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return chartBean;
	}

	public double calculateUtilization(int cob, double capacity) {
		return (cob / capacity) * 100;
	}
	
	public double calculateWeightUtilization(double weight1, double totWeight) {
		return (weight1 / totWeight) * 100;
	}

	@Override
	public ChartBean getPortWiseReportDetails(String voyageId, String port, int portSeq) {
		try{
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public List<SelectivityBean> getslotList() {
		List<SelectivityBean>  alSlotList=new ArrayList<>();
		SelectivityBean objbean=null;
		objbean = new SelectivityBean();
		objbean.setId("0");
		objbean.setText("All");
		alSlotList.add(objbean);
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getSlotAccounts);
		for (Map<String, Object> row : rows) {
			objbean = new SelectivityBean();
			objbean.setId(String.valueOf(row.get("id")));
			objbean.setText(String.valueOf(row.get("text")));
			alSlotList.add(objbean);
		}
		return alSlotList;
	}
	
	@Override
	public List<Map<String, Object>> getVoyagePortList(VesselArrivalReportBean vesselPerf) {
		List<Map<String, Object>> resultlist = null ;
		try {
			String query=VesselArrivalReportQueryUtil.GET_VOYAGE_PORT_DETAILS;
					/*if(vesselPerf.getVesselId()!=null && vesselPerf.getVesselId()!="") {
						query =query +" AND VOYAGE.VESSEL_ID = '"+vesselPerf.getVesselId()+"'";
					}if(vesselPerf.getVoyageId()!=null && vesselPerf.getVoyageId()!="") {
						query =query +" AND  VOYAGE.VOYAGE_ID = '"+vesselPerf.getVoyageId()+"'";
					} */
					
					query = query + " ORDER BY PORT_SEQUENCE";
					
	//				//System.out.println(query);
			  resultlist = jdbcTemplate.queryForList(query,new Object[] {vesselPerf.getVoyageId()});
				 
		} catch (Exception e) { 
		}
		return resultlist;
	}
	@Override
	public int getPODSEQ(VesselArrivalReportBean vesselPerf) {
	 int	portsequence = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_PORT_SEQ,new Object[] {vesselPerf.getVoyageId()} ,Integer.class);
		return portsequence;
	}
	
	 
	@Override
	public List<Map<String, Object>> getVoyageList(String vesselId,String voyageId) {
		List<Map<String, Object>> resultlist = null ;
		try {
			String query=VesselArrivalReportQueryUtil.GET_VOYAGE_DETAILS;
					if(vesselId!=null && vesselId!="") {
						if(!vesselId.contains(",") && !vesselId.contains("'")) {
						query =query +" AND VOYAGE.VESSEL_ID = '"+vesselId+"'";
						} else {
							query =query +" AND VOYAGE.VESSEL_ID in ("+vesselId+")";
						}
					}if(voyageId!=null && voyageId!="") {
						if(!voyageId.contains(",") && !voyageId.contains("'")) {
						query =query +" AND  VOYAGE.VOYAGE_ID = '"+voyageId+"'";
						} else {
							query =query +" AND  VOYAGE.VOYAGE_ID in ("+voyageId+")";
						}
					} 
					
					query = query + "ORDER BY VOYAGE_ID";
					
			  resultlist = jdbcTemplate.queryForList(query);
				 
		} catch (Exception e) { 
		}
		return resultlist;
	}
	
	@Override
	public Map<String, Object> getLoadingDetails( String vesselId,String voyageId,String slotId,List<Map<String, Object>> voyagePortList) {
		 Map<String, Object>  resultlist =   new  HashMap<>() ;
		try {
			for(Map<String, Object> portList:voyagePortList) {
				
				String seq =String.valueOf(portList.get("PORT_SEQUENCE"));
				String a[]=String.valueOf(portList.get("combin_column")).split(",");
				for(int i=0;i<a.length;i++) {
					seq =seq+","+checkIntegerData(a[i]);
				}
				for(Map<String, Object> portList1:voyagePortList) {
					
					String seq1 =String.valueOf(portList1.get("PORT_SEQUENCE"));
					String a1[]=String.valueOf(portList1.get("combin_column")).split(",");
					for(int i=0;i<a1.length;i++) {
						seq1 =seq1+","+checkIntegerData(a1[i]);
					}
					
					String query=VesselArrivalReportQueryUtil.GET_LOADING_DETAILS;
					 if(voyageId!=null && voyageId!="") {
						query =query +" AND    VOYAGE_ID='"+voyageId+"'";
					}  if(slotId!=null && slotId!="" && slotId!="0" && !slotId.equals("0")) {
						if(!slotId.contains(",") && !slotId.contains("'")) {
						query =query +" AND    SLOT_CODE='"+slotId+"'";
						} else {
							query =query +" AND    SLOT_CODE in ("+slotId+")";
						}
					}  
					
					query =query +" AND    PORT_SEQUENCE::int in ("+seq+") AND POD_SEQ ::int in ("+seq1+") ";
					
					query = query + "group by VOYAGE_ID  ";
					
					////System.out.println(query);
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query);
					
					  for (Map row2 : rows) {
						  resultlist.put(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+
								  String.valueOf(portList1.get("FROM_PORT_ID")).trim()+String.valueOf(portList1.get("PORT_SEQUENCE")).trim()+"Teus",
								  String.valueOf(row2.get("Teus")));
						  
						  resultlist.put(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+
								  String.valueOf(portList1.get("FROM_PORT_ID")).trim()+String.valueOf(portList1.get("PORT_SEQUENCE")).trim()+"WGT",
								  String.valueOf(row2.get("WGT")));
						  
						  resultlist.put(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+
								  String.valueOf(portList1.get("FROM_PORT_ID")).trim()+String.valueOf(portList1.get("PORT_SEQUENCE")).trim()+"REFFER",
								  String.valueOf(row2.get("Reffer")));
						  
						  resultlist.put(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+"TOTAL_TEUS",
								  checkDoubleData(String.valueOf(row2.get("Teus")))+checkDoubleData(String.valueOf(resultlist.get(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+"TOTAL_TEUS"))));
						  
						  resultlist.put(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+"TOTAL_WGT",
								  checkDoubleData(String.valueOf(row2.get("WGT")))+checkDoubleData(String.valueOf(resultlist.get(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+"TOTAL_WGT"))));
						  
						  resultlist.put(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+"TOTAL_REFFER",
								  checkDoubleData(String.valueOf(row2.get("Reffer")))+checkDoubleData(String.valueOf(resultlist.get(String.valueOf(portList.get("FROM_PORT_ID")).trim() +String.valueOf(portList.get("PORT_SEQUENCE")).trim()+"TOTAL_REFFER"))));
						
						  						  
						  resultlist.put(String.valueOf(portList1.get("FROM_PORT_ID")).trim() +String.valueOf(portList1.get("PORT_SEQUENCE")).trim()+"POD_TOTAL_TEUS",
								  checkDoubleData(String.valueOf(row2.get("Teus")))+checkDoubleData(String.valueOf(resultlist.get(String.valueOf(portList1.get("FROM_PORT_ID")).trim() +String.valueOf(portList1.get("PORT_SEQUENCE")).trim()+"POD_TOTAL_TEUS"))));
						  
						  resultlist.put(String.valueOf(portList1.get("FROM_PORT_ID")).trim() +String.valueOf(portList1.get("PORT_SEQUENCE")).trim()+"POD_TOTAL_WGT",
								  checkDoubleData(String.valueOf(row2.get("WGT")))+checkDoubleData(String.valueOf(resultlist.get(String.valueOf(portList1.get("FROM_PORT_ID")).trim() +String.valueOf(portList1.get("PORT_SEQUENCE")).trim()+"POD_TOTAL_WGT"))));
						
						  
						}
				
					
				}
				
				System.out.println("----------"+seq+"---------------");
			   	  
					  
					}
				 
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return resultlist;
		
	} 
	
	@Override
	public  Map<String, String>  getBookingDetails( String vesselId,String voyageId,String slotId) {
		 Map<String, String>  resultlist = new  HashMap<>();
		try {
			String query=VesselArrivalReportQueryUtil.GET_BOOOKING_DETAILS;
					 if(voyageId!=null && voyageId!="") {
						query =query +" AND    VOYAGE_NO='"+voyageId+"'";
					}  if(slotId!=null && slotId!="" && slotId!="0" && !slotId.equals("0")) {
						query =query +" AND    SLOT='"+slotId+"'";
					} 
					 
					
					query = query + "   group by VOYAGE_NO,POL,polseq ORDER BY POL,polseq";
					
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query);
					
			  for (Map row2 : rows) {
				  resultlist.put(String.valueOf(row2.get("POL")).trim()+String.valueOf(row2.get("polseq")).trim(),String.valueOf(row2.get("Teus"))+"-"+String.valueOf(row2.get("WEIGHT")));
				}
				 
		} catch (Exception e) { 
		}
		
		return resultlist;
	} 
	@Override
	public  Map<String, String>  getROBDetails( String vesselId,String voyageId,String slotId) {
		 Map<String, String>  resultlist = new  HashMap<>(); 
		try {
			String query=VesselArrivalReportQueryUtil.GET_ROB_CONTAINER;
					   if(slotId!=null && slotId!="" && slotId!="0" && !slotId.equals("0")) {
						   if(!slotId.contains(",") && !slotId.contains("'")) {
								query =query +" AND    SLOT_CODE='"+slotId+"'";
								} else {
									query =query +" AND    SLOT_CODE in ("+slotId+")";
								}
					} 
					 
					
					query = query + "   group by CURR_PORT_SEQUENCE,POD ";
					
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query,new Object[] {voyageId,voyageId});
					
			double totalteus =0.0,totalwgt =0.0;
			  for (Map row2 : rows) {
				  resultlist.put(String.valueOf(row2.get("POD")).trim()+String.valueOf(row2.get("CURR_PORT_SEQUENCE")).trim()+"Teus",
						  String.valueOf(row2.get("Teus")));
				  resultlist.put(String.valueOf(row2.get("POD")).trim()+String.valueOf(row2.get("CURR_PORT_SEQUENCE")).trim()+"WGT",
						  String.valueOf(row2.get("WGT")));
				  totalteus =totalteus + checkDoubleData(String.valueOf(row2.get("Teus")));
				  totalwgt =totalwgt + checkDoubleData(String.valueOf(row2.get("WGT")));
				}
			  resultlist.put("ROB_TOTAL_TEUS",String.valueOf(totalteus));
			  resultlist.put("ROB_TOTAL_WGT",String.valueOf(totalwgt)); 
			  
				 
		} catch (Exception e) { 
			e.printStackTrace();
		}
		
		return resultlist;
	} 
	
	@Override
	public List<Map<String, Object>> getSlotDetails(String vesselId,String voyageId,String slotId) {
		List<Map<String, Object>> resultlist = null ;
		try {
			String query=VesselArrivalReportQueryUtil.GET_SLOT_LIST;
					 if(voyageId!=null && voyageId!="") {
						 if(!voyageId.contains(",") && !voyageId.contains("'")) {
						query =query +" AND   VOYAGE_ID = '"+voyageId+"'";
						 } else {
							 query =query +" AND   VOYAGE_ID in ("+voyageId+")";
						 }
					}  if(slotId!=null && slotId!="" && slotId!="0" && !slotId.equals("0")) {
						if(!slotId.contains(",") && !slotId.contains("'")) {
							query =query +" AND    SLOT_CODE='"+slotId+"'";
							} else {
								query =query +" AND    SLOT_CODE in ("+slotId+")";
							}
					} 
					
					query = query + "   order by SLOT_CODE";
					
			  resultlist = jdbcTemplate.queryForList(query);
				 
		} catch (Exception e) { 
		}
		return resultlist;
	}
	
	@Override
	public String getSlotShortName(String slotId) {
		String slotname = "";
		try {
			String query="select string_agg(mlo_short_name,',') from mlo_master where mlo_code in (" + slotId + ")";
			slotname = jdbcTemplate.queryForObject(query,String.class);
		} catch (Exception e) { 
			e.printStackTrace();
		}
		return slotname;
	}
	
	@Override
	public Map<String, String> getTotalLoadingDetails( String vesselId,String voyageId,String slotId) {
		 Map<String, String>  resultlist =   new  HashMap<>() ;
		try {
			String query=VesselArrivalReportQueryUtil.GET_LOADING_DETAILS;
					 if(voyageId!=null && voyageId!="") {
						query =query +" AND    VOYAGE_ID='"+voyageId+"'";
					}  if(slotId!=null && slotId!="" && slotId!="0" && !slotId.equals("0")) {
						query =query +" AND    SLOT_CODE='"+slotId+"'";
					} 
					 
					
					query = query + "group by VOYAGE_ID,POL,PORT_SEQUENCE   ORDER BY PORT_SEQUENCE";
					
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query);
					
					  for (Map row2 : rows) {
						  resultlist.put(String.valueOf(row2.get("POL")).trim() +String.valueOf(row2.get("PORT_SEQUENCE")).trim(),String.valueOf(row2.get("Teus"))+"-"+String.valueOf(row2.get("WGT"))+"-"+String.valueOf(row2.get("Reffer"))+"-"+String.valueOf(row2.get("Refer_WGT")));
						}
				 
		} catch (Exception e) { 
		}
		
		return resultlist;
		
	} 
	public double checkDoubleData(String value) {
		double val = 0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 : Math.round(Double.parseDouble(value));
		} catch (Exception e) {

			return val;
		}

		return val;
	}
	public int checkIntegerData(String value) {
		int val = 0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 : Math.round(Integer.parseInt(value));
		} catch (Exception e) {

			return val;
		}

		return val;
	}
	@Override
	public List<Map<String, Object>> getVesselAllocationDetails(String voyageId, String slotId) {
		List<Map<String, Object>>  rows =   null ;
			try {
				String  query = VesselArrivalReportQueryUtil.GET_SERVICEALLOCATION;
				   
				   if(voyageId!=null && voyageId!="") {
					   query = query +" and service_id in (select service_id from "
						   		+ "VESSEL_SERVICE_MASTER where (sector_code,vessel_code) in (select sector_id,vessel_id from voyage where voyage_id = '"+voyageId+"'))  ";
					}  
				   
				   if(slotId!=null && slotId!="" && slotId!="0" && !slotId.equals("0")) {
					   if(!slotId.contains(",") && !slotId.contains("'")) {
							query =query +" AND    mlo_code='"+slotId+"'";
							} else {
								query =query +" AND    mlo_code in ("+slotId+")";
							}
				   }else if (slotId!=null && slotId!="" && slotId.equals("0")) {
					   ///  made to pick slot that are available in loadings ///
					   query =query +" AND    mlo_code in (select distinct slot_code from loading_summary where voyage_id= '"+voyageId+"') ";
				   } 
					
					rows = jdbcTemplate.queryForList(query);
					   
					   if(rows.size()==0) {
						   query=VesselArrivalReportQueryUtil.GET_ALLOCATION_DETAILS;
							if(voyageId!=null && voyageId!="") {
								query =query +" AND    voyage_id='"+voyageId+"'";
							}  
							
							if(slotId!=null && slotId!="" && slotId!="0" && !slotId.equals("0")) {
								query =query +" AND    customer_code in ('"+slotId+"')";
							}else if (slotId!=null && slotId!="" && slotId.equals("0")) {
								 ///  made to pick slot that are available in loadings ///
								query =query +" AND    customer_code in (select distinct slot_code from loading_summary where voyage_id= '"+voyageId+"') ";
							} 
							
							query = query + "group by voyage_id";
						   rows = jdbcTemplate.queryForList(query);
						   
					   }
						
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return rows;
	}

	@Override
	public List<Map<String, Object>> getLoadingSlot(String voyageId) {
		List<Map<String, Object>>  rows =   null ;
			try {
				String query=UtilizationQueryUtil.GET_SLOT;
				rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
						
						 
			} catch (Exception e) { 
			}
			
			return rows;
	}
	
	@Override
	public List<Map<String, Object>> getLoadingPorts(String voyageId,String port) {
		List<Map<String, Object>>  rows =   null ;
			try {
				String query=UtilizationQueryUtil.GET_EW_BOUND(port);
				rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
						
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return rows;
	}
	@Override
	public Map<String, Object> getLoadingTeus(String voyageId,String port) {
		 Map<String, Object>  resultlist =   new  HashMap<>() ; 
			try {
				String query=UtilizationQueryUtil.GET_LOADING_TEUS(port);
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
						
				for(Map<String, Object> row:rows) {
					 resultlist.put(String.valueOf(row.get("PORT")).trim() +String.valueOf(row.get("SLOT_CODE")).trim()+"TEUS",checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put(String.valueOf(row.get("PORT")).trim() +String.valueOf(row.get("SLOT_CODE")).trim()+"WGT",checkDoubleData(String.valueOf(row.get("WGT"))));
					 resultlist.put(String.valueOf(row.get("PORT")).trim() +"TOTALTEUS",
							 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("PORT")).trim()+"TOTALTEUS")))+checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put(String.valueOf(row.get("PORT")).trim()+"TOTALWGT",
							 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("PORT")).trim()+"TOTALWGT")))+checkDoubleData(String.valueOf(row.get("WGT"))));
				}
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return resultlist;
	}
	@Override
	public List<Map<String, Object>> getVoyageDesc(String voyageId) {
		List<Map<String, Object>>  rows =   null ;
			try {
				String query=UtilizationQueryUtil.GET_VOYAGE_DESC;
				rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
						
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return rows;
	}
	@Override
	public Map<String, Object>   getVesselAllocationSlotWiseDetails(String voyageId) {
		Map<String, Object>  resultlist =   new  HashMap<>() ;
		try {
				String query=UtilizationQueryUtil.GET_ALLOCATION_SLOT_WISE_DETAILS;
				query = query + " group by voyage_id,customer_code";
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
				if(rows.size()>0) {
				for(Map<String, Object> row:rows) {
					 resultlist.put(String.valueOf(row.get("customer_code")).trim()+"TEUS",checkDoubleData(String.valueOf(row.get("TOTAL_TUES"))));
					 resultlist.put(String.valueOf(row.get("customer_code")).trim() +"WGT",checkDoubleData(String.valueOf(row.get("Weight"))));
					 resultlist.put(String.valueOf(row.get("customer_code")).trim() +"TOTALTEUS",
							 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("customer_code")).trim() +"TOTALTEUS")))+checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put(String.valueOf(row.get("customer_code")).trim()+"TOTALWGT",
							 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("customer_code")).trim()+"TOTALWGT")))+checkDoubleData(String.valueOf(row.get("WGT"))));
				}
				}
				else {
					 query=UtilizationQueryUtil.GET_SERVICEALLOCATION; 
					 rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
							
					for(Map<String, Object> row:rows) {
						 resultlist.put(String.valueOf(row.get("mlo_code")).trim()+"TEUS",checkDoubleData(String.valueOf(row.get("teus"))));
						 resultlist.put(String.valueOf(row.get("mlo_code")).trim() +"WGT",checkDoubleData(String.valueOf(row.get("Weight"))));
						 resultlist.put(String.valueOf(row.get("mlo_code")).trim() +"NHSMOVES",checkDoubleData(String.valueOf(row.get("nhs_moves"))));
						 resultlist.put(String.valueOf(row.get("mlo_code")).trim() +"TOTALTEUS",
								 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("mlo_code")).trim() +"TOTALTEUS")))+checkDoubleData(String.valueOf(row.get("teus"))));
						 resultlist.put(String.valueOf(row.get("mlo_code")).trim()+"TOTALWGT",
								 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("mlo_code")).trim()+"TOTALWGT")))+checkDoubleData(String.valueOf(row.get("Weight"))));
					}
				}
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return resultlist;
	}
	
	@Override
	public Map<String, Object> getNhsLoadingTeus(String voyageId,String port) {
		 Map<String, Object>  resultlist =   new  HashMap<>() ; 
			try {
				String query=UtilizationQueryUtil.GET_NHS_LOADING_TEUS(port);
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
						
				for(Map<String, Object> row:rows) {
					 resultlist.put(String.valueOf(row.get("SLOT_CODE")).trim()+"TEUS",checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put(String.valueOf(row.get("SLOT_CODE")).trim()+"WGT",checkDoubleData(String.valueOf(row.get("WGT"))));
					 resultlist.put("TOTALTEUS",
							 checkDoubleData(String.valueOf(resultlist.get("TOTALTEUS")))+checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put("TOTALWGT",
							 checkDoubleData(String.valueOf(resultlist.get("TOTALWGT")))+checkDoubleData(String.valueOf(row.get("WGT"))));
				}
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return resultlist;
	}
	
	@Override
	public Map<String, Object> getNhsLoadingWithoutTeus(String voyageId,String port) {
		 Map<String, Object>  resultlist =   new  HashMap<>() ; 
			try {
				String query=UtilizationQueryUtil.GET_NHS_LOADING_WITHOUT_SLOT_TEUS(port);
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
						
				for(Map<String, Object> row:rows) {
					 resultlist.put("TEUS",checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put("WGT",checkDoubleData(String.valueOf(row.get("WGT"))));
				}
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return resultlist;
	}
	
	
	@Override
	public Map<String, Object>   getServiceAllocationSlotWiseDetails(String voyageId) {
		Map<String, Object>  resultlist =   new  HashMap<>() ;
		try {
				String query=UtilizationQueryUtil.GET_SERVICEALLOCATION; 
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query,new Object[] {voyageId});
						
				for(Map<String, Object> row:rows) {
					 resultlist.put(String.valueOf(row.get("mlo_code")).trim()+"TEUS",checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put(String.valueOf(row.get("mlo_code")).trim() +"WGT",checkDoubleData(String.valueOf(row.get("Weight"))));
					 resultlist.put(String.valueOf(row.get("mlo_code")).trim() +"NHSMOVES",checkDoubleData(String.valueOf(row.get("nhs_moves"))));
					 resultlist.put(String.valueOf(row.get("mlo_code")).trim() +"TOTALTEUS",
							 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("mlo_code")).trim() +"TOTALTEUS")))+checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put(String.valueOf(row.get("mlo_code")).trim()+"TOTALWGT",
							 checkDoubleData(String.valueOf(resultlist.get(String.valueOf(row.get("mlo_code")).trim()+"TOTALWGT")))+checkDoubleData(String.valueOf(row.get("Weight"))));
				}
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return resultlist;
	}
	
	@Override
	public List<Map<String, Object>> getServiceAllocationDetails(String voyageId) {
		List<Map<String, Object>> resultlist = new ArrayList<>();
		try {
			String query = VesselArrivalReportQueryUtil.GET_SERVICEALLOCATION;

			if (voyageId != null && voyageId != "") {
				query = query + " and service_id in (select service_id from " + "VESSEL_SERVICE_MASTER where sector_code in (select sector_id from voyage where voyage_id = '"
						+ voyageId + "'))  ";
			}
			resultlist = jdbcTemplate.queryForList(query);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultlist;
	}

	@Override
	public List<SelectivityBean> getServiceVoyageList(String serviceId) {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(UtilizationQueryUtil.SELECT_LOADING_VESSEL_SECTOR_LIST,new Object[] {serviceId}, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}
	@Override
	public List<VoyageBean> getAllVoyageList(String serviceId,String vesselId,String voyageId) {
		List<VoyageBean> vesselList = new ArrayList<>();
		try {
			String query = UtilizationQueryUtil.SELECT_LOADING_VESSEL_SECTOR_VOYAGE_LIST;
			if(serviceId !=null && !serviceId.isEmpty()) {
				query = query +" and v.sector_id = '"+serviceId+"'";
			}if(vesselId !=null && !vesselId.isEmpty()) {
				if(!vesselId.contains(",") && !vesselId.contains("'")) {
				query = query +" and ve.vessel_code = '"+vesselId+"'";
				}else {
					query = query +" and ve.vessel_code in ("+vesselId+")";
				}
			}if(voyageId !=null && !voyageId.isEmpty()) {
				if(!voyageId.contains(",") && !voyageId.contains("'")) {
					query = query +" and v.voyage_id = '"+voyageId+"'";
					}else {
						query = query +" and v.voyage_id in ("+voyageId+")";
					}
			}
			query = query +" order by v.voyage_id";
			//System.out.println(query);
			vesselList = jdbcTemplate.query(query,new Object[] {}, new BeanPropertyRowMapper<>(VoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}
 	@Override
	public List<VoyageBean> getJeaSohVoyageList(String serviceId,String vesselId,String voyageId) {
		List<VoyageBean> vesselList = new ArrayList<>();
		try {
			String query = "select distinct voyage_id from  loading_Summary where  get_port_iso(pod) ='OMSOH' and get_port_iso(pol) ='AEJEA'";
			if(serviceId !=null && !serviceId.isEmpty()) {
				query = query +" and voyage_id in (select voyage_id from voyage where sector_id = '"+serviceId+"')";
			}if(vesselId !=null && !vesselId.isEmpty()) {
				if(!vesselId.contains(",") && !vesselId.contains("'")) {
					query = query +" and voyage_id in (select voyage_id from voyage where vessel_id = '"+vesselId+"')";
					}else {
						query = query +" and voyage_id in (select voyage_id from voyage where vessel_id in ("+vesselId+"))";
					}
			}if(voyageId !=null && !voyageId.isEmpty()) {
				if(!voyageId.contains(",") && !voyageId.contains("'")) {
					query = query +" and voyage_id = '"+voyageId+"'";
					}else {
						query = query +" and voyage_id in ("+voyageId+")";
					}
			}
			query = query +" order by voyage_id";
			//System.out.println(query);
			vesselList = jdbcTemplate.query(query,new Object[] {}, new BeanPropertyRowMapper<>(VoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}
 	
	@Override
	public Map<String, Object> getJEASOHLoadingTeus(String voyageId) {
		 Map<String, Object>  resultlist =   new  HashMap<>() ; 
			try {
				String query=UtilizationQueryUtil.GET_JEA_SOH_DATA;
				if(voyageId !=null && !voyageId.isEmpty()) {
					query = query +" and voyage_id = '"+voyageId+"'";
				}
				query = query + " group by SLOT_CODE,sailing_dt) a group by SLOT_CODE, week  ";
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(query);
						
				for(Map<String, Object> row:rows) {
					 resultlist.put(String.valueOf(row.get("SLOT_CODE")).trim()+"TEUS",checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put(String.valueOf(row.get("SLOT_CODE")).trim()+"WGT",checkDoubleData(String.valueOf(row.get("WGT"))));
					 resultlist.put("TOTALTEUS",
							 checkDoubleData(String.valueOf(resultlist.get("TOTALTEUS")))+checkDoubleData(String.valueOf(row.get("teus"))));
					 resultlist.put("TOTALWGT",
							 checkDoubleData(String.valueOf(resultlist.get("TOTALWGT")))+checkDoubleData(String.valueOf(row.get("WGT"))));
					 resultlist.put("WEEK",String.valueOf(row.get("week")));
				}
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return resultlist;
	}
	
	
	@Override
	public List<Map<String, Object>> getEWAverage(String serviceId,String vesselId,String voyageId,String port) {
		List<Map<String, Object>>  rows =   null ;
			try {
				 	String query = UtilizationQueryUtil.GET_EW_AVERAGE(port);
						if(serviceId !=null && !serviceId.isEmpty()) {
							query = query +" and sector_id = '"+serviceId+"'";
						}
						/*
						 * if(vesselId !=null && !vesselId.isEmpty()) { query = query
						 * +" and vessel_id = '"+vesselId+"'"; }if(voyageId !=null &&
						 * !voyageId.isEmpty()) { query = query +" and voyage_id = '"+voyageId+"'"; }
						 */
						if(vesselId !=null && !vesselId.isEmpty()) {
							if(!vesselId.contains(",") && !vesselId.contains("'")) {
								query = query +" and vessel_id = '"+vesselId+"'";
								}else {
									query = query +" and vessel_id in ("+vesselId+")";
								}
						}if(voyageId !=null && !voyageId.isEmpty()) {
							if(!voyageId.contains(",") && !voyageId.contains("'")) {
								query = query +" and voyage_id = '"+voyageId+"'";
								}else {
									query = query +" and voyage_id in ("+voyageId+")";
								}
						}
						query = query +" group by voyage_id,vessel_id,sector_id , MM,M order by M,week";
				
				rows = jdbcTemplate.queryForList(query);
						
						 
			} catch (Exception e) { 
				e.printStackTrace();
			}
			
			return rows;
	}
		
}
