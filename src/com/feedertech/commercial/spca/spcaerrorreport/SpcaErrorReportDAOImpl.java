package com.feedertech.commercial.spca.spcaerrorreport;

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

@Repository
public class SpcaErrorReportDAOImpl implements SpcaErrorReportDAO {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(SpcaErrorReportDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<SpcaErrorReportBean> getVesselList() {
		List<SpcaErrorReportBean> vesselLsit = new ArrayList<SpcaErrorReportBean>();
		try {
			
			vesselLsit = jdbcTemplate.query(SpcaErrorReportQueryUtil.GET_ACTIVE_VESSEL, new BeanPropertyRowMapper<SpcaErrorReportBean>(SpcaErrorReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}
	
	

	@Override
	public List<SpcaErrorReportBean> getVoyageList(String vesselCode) {
		List<SpcaErrorReportBean> vesselLsit = new ArrayList<SpcaErrorReportBean>();
		try {
			
			vesselLsit = jdbcTemplate.query(SpcaErrorReportQueryUtil.GET_VOYAGE, new Object[] { vesselCode }, new BeanPropertyRowMapper<SpcaErrorReportBean>(SpcaErrorReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@SuppressWarnings("deprecation")
	@Override
	public List<spcaErrorReportBeanDtl> doSearch(String voyage,String vessel) {
		List<spcaErrorReportBeanDtl> alresult = new ArrayList<spcaErrorReportBeanDtl>();
		try{
			String[] parts = voyage.split("-");	
			String vesselCode = parts[0];
			String voyageCode = parts[1];
			alresult =jdbcTemplate.query(SpcaErrorReportQueryUtil.CALL_FUNCTION_SPCA,new BeanPropertyRowMapper<spcaErrorReportBeanDtl>(spcaErrorReportBeanDtl.class));
		//alresult = jdbcTemplate.query(SpcaErrorReportQueryUtil.,new Object[] { vesselCode,voyageCode,vesselCode,vesselCode,voyageCode,vesselCode  }, new BeanPropertyRowMapper<spcaErrorReportBeanDtl>(spcaErrorReportBeanDtl.class));
	} catch (Exception sqle) {
		sqle.printStackTrace();
	}
	return alresult;
}

	@Override
	public void delete(String code) {
		
		jdbcTemplate.update(SpcaErrorReportQueryUtil.delete, new Object[] { code });

	}
	
	@Override
	public List<spcaErrorReportBeanDtl> editDetails(String id) {

		String search  = "";
		String vessel ="";
		String voyage ="";
		List<spcaErrorReportBeanDtl> alresult = new ArrayList<spcaErrorReportBeanDtl>();
		try{
			List<Map<String, Object>> lvoyageCosting = jdbcTemplate.queryForList(SpcaErrorReportQueryUtil.sgetvesselVoy, new Object[] {Integer.parseInt(id) });
			for (Map<String, Object> values : lvoyageCosting) {
				vessel = values.get("vessel").toString() ;
				voyage = values.get("voyage").toString() ;
			}
			jdbcTemplate.queryForList(SpcaErrorReportQueryUtil.CALL_FUNCTION_SPCA,new Object[] { vessel,voyage });
	//	alresult = jdbcTemplate.query(SpcaErrorReportQueryUtil.Filter_list(Integer.parseInt(id)),new Object[] { vessel,voyage,vessel,vessel,voyage,vessel  }, new BeanPropertyRowMapper<spcaErrorReportBeanDtl>(spcaErrorReportBeanDtl.class));
		if(alresult.size() >0){
			alresult.get(0).setVessel(vessel);
			alresult.get(0).setVoyageNo(voyage);
		}
		System.out.println(search);
		} catch (Exception sqle) {
		sqle.printStackTrace();

	}
	return alresult;
	}
	
	@Override
	public boolean saveDept(spcaErrorReportBeanDtl bean) {
		boolean issucces = false;
		int value = 0;
		int value1 = 0;
		try {
			
			//checkNullString
//dateFormat
			
		String   MSG_CONTENT ="DEP "+ bean.getVessel()+"-"+bean.getVoyageNo()+bean.getDirection()+"/"+bean.getArrivalPort()+"/"+dateFormat(bean.getCompletedCargoOps())+"/"+
					bean.getFuelConsumedDuringPortStay()+"/"+bean.getBunkerSuppliedHfo()+" "+bean.getBunkerSuppliedMgo()+"/"+dateFormat(bean.getPob())+"/"+
					bean.getPobRobFo()+" "+bean.getPobRobGo()+"/"+dateFormat(bean.getUnberth())+"/"+bean.getUnberthedRobFo()+" "+bean.getUnberthedRobGo()+"/"+
					dateFormat(bean.getBospTime())+"/"+bean.getBospHfoRob()+"/"+bean.getBospMgoRob()+"/"+dateFormat(bean.getPob())+"/"+bean.getNextPort()+"/"+
					dateFormat(bean.getNpETA())+"/"+checkNullString(bean.getDistnceToGo())+"/"+bean.getDraftAft()+"/"+bean.getDraftFwd()+"/"+bean.getDwtOnSailing()+"/"+
					bean.getBallastOnBoard()+"/"+checkNullString(bean.getCragoWeightONBoard())+"/"+bean.getCargoWeightL()+"/"+bean.getAveperTeu()+"/"+
					bean.getStabilityGm()+" "+bean.getStabilityBm()+" "+bean.getStabilityTm()+"/"+bean.getReeferA()+"/"+bean.getReeferD()+"/"+
					bean.getReeferL()+"/"+bean.getReeferT()+"/"+bean.getUndescCargo()+"/"+bean.getNoOfTugsUnberthing()+" "+bean.getNoOfHoursUnberthing()+"/"+
					bean.getSteveDoreDamage()+"/"+bean.getHatchCoverMoves()+"/"+bean.getEconomicalSpeed()+"/"+bean.getVoyageNo();
			 

			
			System.out.println("msg :"+MSG_CONTENT);
			value = jdbcTemplate.update(SpcaErrorReportQueryUtil.sInsertCM_MAIL_SUBJECT,   MSG_CONTENT ) ;

			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SpcaErrorReportQueryUtil.sgetGMT, new Object[] {bean.getArrivalPort() });

			Object  pilotDateTime= dateFormat(bean.getBospTime());
			String gmt="";
			String country ="";
			for (Map row : rows1) {
				gmt = row.get("gmt").toString();
				country = row.get("COUNTRY").toString();
				System.out.println("GMTDate :" + country +"/"+gmt );
			}
			
			//String getGMTDate = "  SELECT TO_CHAR(TO_DATE('" + pilotDateTime + "','DD-MM-YYYY hh24mi') + '"+gmt+"','DD-MM-YYYY hh24mi') as gmtDate FROM DUAL ";
			String getGMTDate = "select to_char(to_date('" + pilotDateTime + "','dd/mm/yyyy HH24MI') + interval '"+gmt+" hours' " +",'dd/mm/yyyy HH24MI') as gmtDate"; 

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(getGMTDate);

			String GMTDate="";
			for (Map row : rows2) {
				  GMTDate = row.get("gmtDate").toString();
				System.out.println("GMTDate :" + GMTDate);
			}
			 

			value1 =jdbcTemplate.update(SpcaErrorReportQueryUtil.sInsertSPcaDept,
					new Object[] { bean.getVessel(),bean.getVoyageNo(), dateFormat(bean.getBospTime()), bean.getNextPort(),country,
						 Double.parseDouble(checkNullString(bean.getDistanceCover())) ,GMTDate,Double.parseDouble(bean.getBunkerSuppliedHfo()),
						 Double.parseDouble(bean.getBunkerSuppliedMgo()),Double.parseDouble(bean.getBospHfoRob()),
						Double.parseDouble(checkNullString(bean.getBospMgoRob())),Double.parseDouble(checkNullString(bean.getWindForce())),
						Double.parseDouble(checkNullString(bean.getSeaCondition())),Double.parseDouble(checkNullString(bean.getReeferL())),
								Double.parseDouble(checkNullString(bean.getReeferD())),
						Double.parseDouble(checkNullString( bean.getReeferL())),Double.parseDouble(bean.getReeferT()),Double.parseDouble(bean.getDwtOnSailing()),
						Double.parseDouble(checkNullString(bean.getBallastOnBoard())),Double.parseDouble(checkNullString(bean.getCragoWeightONBoard())),
						Double.parseDouble(checkNullString( bean.getCargoWeightL())),Double.parseDouble(bean.getUndescCargo()),0,0,
						Double.parseDouble(checkNullString(bean.getDraftFwd())),Double.parseDouble(checkNullString(bean.getDraftAft())),"1"  });
 
			  
			if (value != 0) {
				issucces = true;
			}


		} catch (Exception sqle) {
			  sqle.printStackTrace() ;

		}
		return issucces;  
	}
	
	@Override
	public boolean saveArr(spcaErrorReportBeanDtl bean) {
		boolean issucces = false;
		int value = 0;
		int value1 = 0;
		try {
			
			
			 
		String   MSG_CONTENT ="EOSP "+ bean.getVessel()+"-"+bean.getVoyageNo()+bean.getDirection()+"/"+bean.getArrivalPort()+"/"+dateFormat(bean.getEosp())+"/"+
					bean.getDistanceCoveredPilot()+"/"+checkNullString(bean.getTimetakenPilot())+"/"+bean.getHfoRob()+"/"+bean.getMgoRob()+"/"+"0"+"/"+
					bean.getHfoConsump()+"/"+bean.getMgoConsump()+"/"+"0"+"/"+dateFormat(bean.getPilotBoardDateTime())+"/"+bean.gethFoRobPilotBoard()+"/"+bean.gethGoRobPilotBoard()+"/"+
					dateFormat(bean.getPilotArrivalBerth())+"/"+bean.getHfoRobArrivalBerth()+"/"+bean.getHgoRobArrivalBerth()+"/"+
					bean.getDrafAft()+"/"+bean.getDraftFwd()+"/"+bean.getAverageSpeed()+"/"+bean.getRpm()+"/"+bean.getSlip()+"/"+
					bean.getWindDirection()+"/"+bean.getWindForce()+"/"+bean.getSeaCondition()+"/"+bean.getVoyageNo();
			
			
			System.out.println("msg :"+MSG_CONTENT);
			value = jdbcTemplate.update(SpcaErrorReportQueryUtil.sInsertCM_MAIL_SUBJECT,  MSG_CONTENT ) ;

			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SpcaErrorReportQueryUtil.sgetGMT, new Object[] {bean.getArrivalPort() });

			Object  pilotDateTime= dateFormat(bean.getPilotArrivalBerth());
			String gmt="";
			String country ="";
			for (Map row : rows1) {
				gmt = row.get("gmt").toString();
				country = row.get("COUNTRY").toString();
				System.out.println("GMTDate :" + country +"/"+gmt );
			}
			
			
			String getGMTDate = "select to_char(to_date('" + pilotDateTime + "','dd/mm/yyyy HH24MI') + interval '"+gmt+" hours' " +",'dd/mm/yyyy HH24MI') as gmtDate"; 

			//String getGMTDate = "  SELECT TO_CHAR(TO_DATE('" + pilotDateTime + "','DD-MM-YYYY hh24mi') + '"+gmt+"','DD-MM-YYYY hh24mi') as gmtDate FROM DUAL ";
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(getGMTDate);

			String GMTDate="";
			for (Map row : rows2) {
				  GMTDate = row.get("gmtDate").toString();
				System.out.println("GMTDate :" + GMTDate);
			}
			 

			value1 =jdbcTemplate.update(SpcaErrorReportQueryUtil.sInsertSPca,
					new Object[] { bean.getVessel(),bean.getVoyageNo(), dateFormat(bean.getEosp()), bean.getArrivalPort(),country,
						  Double.parseDouble(checkNullString(bean.getDistanceCover())),GMTDate,Double.parseDouble(bean.getHfoRob()),
								  Double.parseDouble(bean.getMgoRob()),Double.parseDouble(bean.getWindForce()),bean.getSeaCondition(),
										  Double.parseDouble( bean.getDrafAft()),Double.parseDouble(bean.getDraftFwd()) });
 
 

			if (value != 0) {
				issucces = true;
			}


		} catch (Exception sqle) {
			  sqle.printStackTrace() ;

		}
		return issucces;                                                                                                                      
	}
	
	@Override
	public spcaErrorReportBeanDtl editArrOrDep(Integer Id,String type) {
		spcaErrorReportBeanDtl spcaErrorReportBeanDtl = new spcaErrorReportBeanDtl();
		try {
			if(type.equals("Arr"))
				spcaErrorReportBeanDtl = jdbcTemplate.queryForObject(SpcaErrorReportQueryUtil.EDIT_ARRIVAL,new Object[] { Id  },new BeanPropertyRowMapper<spcaErrorReportBeanDtl>(spcaErrorReportBeanDtl.class));
			else
				spcaErrorReportBeanDtl = jdbcTemplate.queryForObject(SpcaErrorReportQueryUtil.EDIT_DEPT,new Object[] { Id  },new BeanPropertyRowMapper<spcaErrorReportBeanDtl>(spcaErrorReportBeanDtl.class));
		}catch (Exception e) {
		    e.printStackTrace();
		}
		return spcaErrorReportBeanDtl;
	}
	
	
	
	@Override
	public boolean update(spcaErrorReportBeanDtl bean) {
		boolean exist = false;
		try {
			

			jdbcTemplate.update(
					SpcaErrorReportQueryUtil.UPDATE_SPCA,
					new Object[] { bean.getVessel(),  
							dateFormat(bean.getEospDeptDatetime()), 
							bean.getVoyageNo(), 
							bean.getReportType(), 
							bean.getArrivalPort(),
							bean.getCountry(),
							Double.parseDouble(checkNullString(bean.getDistanceCover())), 
							dateFormat(bean.getGmt()), 
							Double.parseDouble(checkNullString(bean.getBunkerFO())), 
							Double.parseDouble(checkNullString(bean.getBunkerGO())), 
							Double.parseDouble(checkNullString(bean.getEospFoDeptRob())),
							Double.parseDouble(checkNullString(bean.getEospGoDeptRob())),
							Double.parseDouble(checkNullString(bean.getWindForce())), 
							Double.parseDouble(checkNullString(bean.getSeaCondition())), 
							Double.parseDouble(checkNullString(bean.getReeferA())), 
							Double.parseDouble(checkNullString(bean.getReeferD())),
							Double.parseDouble(checkNullString(bean.getReeferL())), 
							Double.parseDouble(checkNullString(bean.getReeferT())), 
							Double.parseDouble(checkNullString(bean.getDwtOnSailing())),
							Double.parseDouble(checkNullString(bean.getBallastOnBoard())),
							Double.parseDouble(checkNullString(bean.getCragoWeightONBoard())),
							Double.parseDouble(checkNullString(bean.getCargoWeightL())),
							Double.parseDouble(checkNullString(bean.getUndescCargo())),
							Double.parseDouble(checkNullString(bean.getEospDraftFwd())),
							Double.parseDouble(checkNullString(bean.getEospDraftAft())),
							Double.parseDouble(checkNullString(bean.getDeptDraftFwd())),
							Double.parseDouble(checkNullString(bean.getDeptDraftAft())), 
							bean.getId() });
			
			
			

			
			exist = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return exist;

	}

	private String checkNullString(String distanceCover) {
		// TODO Auto-generated method stub
		return null;
	}

	private Object dateFormat(String eospDeptDatetime) {
		// TODO Auto-generated method stub
		return null;
	}
	
	

	
	
	 private static String dateFormat1(String date1) {
		  String date = "";
			try {
			      date =date1.replace("/", "-").replace(":", "");
			} catch (Exception e) {
			    e.printStackTrace();
			}

		return date;
	} 

	

}
