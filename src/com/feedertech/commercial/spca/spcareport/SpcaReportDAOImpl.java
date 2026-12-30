package com.feedertech.commercial.spca.spcareport;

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

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class SpcaReportDAOImpl implements SpcaReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SpcaReportDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SpcaReportBean> getVesselList() {
		List<SpcaReportBean> vesselLsit = new ArrayList<SpcaReportBean>();
		try {
			
			vesselLsit = jdbcTemplate.query(SpcaReportQueryUtil.GET_ACTIVE_VESSEL, new BeanPropertyRowMapper<SpcaReportBean>(SpcaReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<SpcaReportBean> getInActiveVesselList() {
		List<SpcaReportBean> vesselLsit = new ArrayList<SpcaReportBean>();
		try {
			
			vesselLsit = jdbcTemplate.query(SpcaReportQueryUtil.GET_INACTIVE_VESSEL, new BeanPropertyRowMapper<SpcaReportBean>(SpcaReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<SpcaReportBean> getVoyageList(String vesselCode) {
		List<SpcaReportBean> vesselLsit = new ArrayList<SpcaReportBean>();
		try {
			
			vesselLsit = jdbcTemplate.query(SpcaReportQueryUtil.GET_VOYAGE, new Object[] { vesselCode }, new BeanPropertyRowMapper<SpcaReportBean>(SpcaReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}
	
	@Override
	public SpcaReportResultBean getVoyageByVessel(String vesselCode) {
		SpcaReportResultBean spcaReportResultBean = new SpcaReportResultBean();
		List<SpcaReportBean> voyageList = new ArrayList<SpcaReportBean>();
		try {
			voyageList = jdbcTemplate.query(SpcaReportQueryUtil.GET_VOYAGE_BY_VESSEL, new Object[] { vesselCode }, new BeanPropertyRowMapper<SpcaReportBean>(SpcaReportBean.class));
			spcaReportResultBean.setVoyageList(voyageList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return spcaReportResultBean;
	}

	@Override
	public List<SpcaReportBean> getVoyageListEOSP(String vesselCode) {
		List<SpcaReportBean> vesselLsit = new ArrayList<SpcaReportBean>();
		try {
			
			vesselLsit = jdbcTemplate.query(SpcaReportQueryUtil.GET_VOYAGE_LIST, new Object[] { vesselCode }, new BeanPropertyRowMapper<SpcaReportBean>(SpcaReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<SpcaReportBeanDtl> getSPCAReportData(SpcaReportBean spcaReportBean) {
		List<SpcaReportBeanDtl> reportList = new ArrayList<SpcaReportBeanDtl>();
		try {
			String voyageNo = "";
			if (spcaReportBean.getVoyageNo().indexOf("-") != -1) {
				String voyageNoArr[] = spcaReportBean.getVoyageNo().split("-");
				voyageNo = voyageNoArr[1];
			}
			
			reportList = jdbcTemplate.query(SpcaReportQueryUtil.GET_SPCA_REPORT, new Object[] { spcaReportBean.getVesselCode(), voyageNo }, new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in repot", e);
		}
		return reportList;
	}

	@Override
	public List<SpcaReportBeanDtl> getAverageSPCAReportData(SpcaReportBean spcaReportBean) {

		ArrayList reportList = new ArrayList();
		List<SpcaReportBeanDtl> avgReportList = new ArrayList<SpcaReportBeanDtl>();
		List<SpcaReportBeanDtl> avgReportListAll = new ArrayList<SpcaReportBeanDtl>();
		try {
			
			List<SpcaReportBean> sectorList = new ArrayList<SpcaReportBean>();

			List<SpcaReportBean> sectorListAll = new ArrayList<SpcaReportBean>();
			// spcaReportBean.setVesselCode("SPF");
			// spcaReportBean.setVoyageNo("SPF-0078");
			List<SpcaReportBean> vesselLsit = getVoyageListEOSP(spcaReportBean.getVesselCode());

			loop: for (SpcaReportBean spcaReportBeanObj : vesselLsit) {
				/*
				 * if (spcaReportBeanObj.getVoyageNo().indexOf("-") != -1) { arr
				 * = spcaReportBeanObj.getVoyageNo().split("-"); }
				 */
				avgReportList = jdbcTemplate.query(SpcaReportQueryUtil.GET_SPCA_AVG_REPORT, new Object[] { spcaReportBean.getVesselCode(), spcaReportBeanObj.getVoyageNo(), spcaReportBeanObj.getVoyageNo() }, new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
				// sectorList =
				// jdbcTemplate.query(SpcaReportQueryUtil.GET_SECTOR, new
				// Object[] { spcaReportBeanObj.getVesselName() }, new
				// BeanPropertyRowMapper<SpcaReportBean>(SpcaReportBean.class));
				avgReportListAll.addAll(avgReportList);
				// sectorListAll.addAll(sectorList);
				if (spcaReportBeanObj.getVesselName().trim().equals(spcaReportBean.getVoyageNo())) {
					break loop;
				}

			}
			// reportList.add(avgReportListAll);
			// reportList.add(sectorListAll);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in repot", e);
		}
		return avgReportListAll;
	}

	@SuppressWarnings("deprecation")
	@Override
	public List<SpcaReportBeanDtl> doSearch(String voyage) {
		List<SpcaReportBeanDtl> alresult = new ArrayList<SpcaReportBeanDtl>();
		try{
			String[] parts = voyage.split("-");	
			String vesselCode = parts[0];
			String voyageCode = parts[1];
		jdbcTemplate.queryForList(SpcaReportQueryUtil.CALL_FUNCTION_SPCA,new Object[] { vesselCode,voyageCode  });
		alresult = jdbcTemplate.query(SpcaReportQueryUtil.Filter_list(0),new Object[] { vesselCode,voyageCode,vesselCode,vesselCode,voyageCode,vesselCode  }, new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
	} catch (Exception sqle) {
		sqle.printStackTrace();
	}
		try {
			auditLogDao.auditLogForInsertList("","F0228","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	return alresult;
	}

	@Override
	public void delete(String code) {
		
		jdbcTemplate.update(SpcaReportQueryUtil.delete, new Object[] { code });

	}

	public String checkNullString(String value) {
		try {
			value = value == null || value.equals("null") ? "0" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	@Override
	public List<SpcaReportBeanDtl> editDetails(String id) {

		String search  = "";
		String vessel ="";
		String voyage ="";
		List<SpcaReportBeanDtl> alresult = new ArrayList<SpcaReportBeanDtl>();
		try{
			List<Map<String, Object>> lvoyageCosting = jdbcTemplate.queryForList(SpcaReportQueryUtil.sgetvesselVoy, new Object[] {Integer.parseInt(id) });
			for (Map<String, Object> values : lvoyageCosting) {
				vessel = values.get("vessel").toString() ;
				voyage = values.get("voyage").toString() ;
			}
			jdbcTemplate.queryForList(SpcaReportQueryUtil.CALL_FUNCTION_SPCA,new Object[] { vessel,voyage });
		alresult = jdbcTemplate.query(SpcaReportQueryUtil.Filter_list(Integer.parseInt(id)),new Object[] { vessel,voyage,vessel,vessel,voyage,vessel  }, new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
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
	public boolean update(SpcaReportBeanDtl bean) {
		boolean exist = false;
		try {
			

			jdbcTemplate.update(
					SpcaReportQueryUtil.UPDATE_SPCA,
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

	@Override
	public boolean saveDept(SpcaReportBeanDtl bean) {
		boolean issucces = false;
		int value = 0;
		try {
			String   MSG_CONTENT ="DEP "+ bean.getVessel()+"-"+bean.getVoyageNo()+"/"+bean.getArrivalPort()+"/"+dateFormat(bean.getCompletedCargoOps())+"/"+
					bean.getFuelConsumedDuringPortStay()+"/"+bean.getBunkerSuppliedHfo()+" "+bean.getBunkerSuppliedMgo()+"/"+dateFormat(bean.getPob())+"/"+
					bean.getPobRobFo()+" "+bean.getPobRobGo()+"/"+dateFormat(bean.getUnberth())+"/"+bean.getUnberthedRobFo()+" "+bean.getUnberthedRobGo()+"/"+
					dateFormat(bean.getBospTime())+"/"+bean.getBospHfoRob()+"/"+bean.getBospMgoRob()+"/"+bean.getNextPort()+"/"+
					dateFormat(bean.getNpETA())+"/"+checkNullString(bean.getDistnceToGo())+"/"+bean.getDraftAft()+"-"+bean.getDraftFwd()+"/"+bean.getDwtOnSailing()+"/"+
					bean.getBallastOnBoard()+"/"+checkNullString(bean.getCragoWeightONBoard())+"/"+bean.getCargoWeightL()+"/"+bean.getAveperTeu()+"/"+
					bean.getStabilityGm()+" "+bean.getStabilityBm()+" "+bean.getStabilityTm()+"/"+bean.getReeferA()+"/"+bean.getReeferD()+"/"+
					bean.getReeferL()+"/"+bean.getReeferT()+"/"+bean.getUndescCargo()+"/"+bean.getNoOfTugsUnberthing()+" "+bean.getNoOfHoursUnberthing()+"/"+
					bean.getSteveDoreDamage()+"/"+bean.getHatchCoverMoves()+"/"+bean.getEconomicalSpeed()+"/"+bean.getVoyageNo()+"/"+bean.getDirection()+"/"+bean.getCargoWeightT();
			System.out.println("msg :"+MSG_CONTENT);
			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			value = jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			value =	jdbcTemplate.update(SpcaReportQueryUtil.sInsertSPcaDept,
					new Object[] {id, bean.getVessel(),bean.getVoyageNo().split("-")[1],bean.getDirection(),bean.getArrivalPort(),bean.getCompletedCargoOps(),Double.parseDouble(bean.getFuelConsumedDuringPortStay()),
					Double.parseDouble(bean.getBunkerSuppliedHfo()),Double.parseDouble(bean.getBunkerSuppliedMgo()),bean.getPob(),Double.parseDouble(bean.getPobRobFo()),Double.parseDouble(bean.getPobRobGo()),
					bean.getUnberth(),Double.parseDouble(bean.getUnberthedRobFo()),Double.parseDouble(bean.getUnberthedRobGo()),bean.getBospTime(), Double.parseDouble(bean.getBospHfoRob()),
					Double.parseDouble(bean.getBospMgoRob()),bean.getNextPort(),Double.parseDouble(bean.getDistnceToGo()),Double.parseDouble(bean.getDraftFwd()),Double.parseDouble(bean.getDraftAft()),bean.getDwtOnSailing(),
					Double.parseDouble(bean.getBallastOnBoard()),Double.parseDouble(bean.getCragoWeightONBoard()),Double.parseDouble(bean.getCargoWeightL()),Double.parseDouble(bean.getAveperTeu()),Integer.parseInt(bean.getCargoWeightT()),
					Integer.parseInt(bean.getReeferA()),Integer.parseInt(bean.getReeferD()),Integer.parseInt(bean.getReeferT()),Integer.parseInt(bean.getReeferL()),Double.parseDouble(bean.getUndescCargo()),
					Integer.parseInt(bean.getNoOfTugsUnberthing()),Double.parseDouble(bean.getNoOfHoursUnberthing()),Integer.parseInt(bean.getSteveDoreDamage()),Integer.parseInt(bean.getHatchCoverMoves()),
					Double.parseDouble(bean.getEconomicalSpeed()),bean.getNpETA(),Double.parseDouble(bean.getStabilityGm()),Double.parseDouble(bean.getStabilityBm()),Double.parseDouble(bean.getStabilityTm()),bean.getCountry(),
					bean.getGmt()});
			if (value != 0) {
				issucces = true;
			}
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;

		}
		return issucces;  
	}
	
	@Override
	public boolean saveArr(SpcaReportBeanDtl bean) {
		boolean issucces = false;
		int value = 0;
		try {
			String   MSG_CONTENT ="EOSP "+ bean.getVessel()+"-"+bean.getVoyageNo()+"/"+bean.getArrivalPort()+"/"+bean.getEosp()+"/"+bean.getDistanceCoveredPilot()
					+"/"+checkNullString(bean.getTimetakenPilot())+"/"+bean.getHfoRob()+"/"+bean.getMgoRob()+"/"+"0"+"/"+bean.getHfoConsump()
					+"/"+bean.getMgoConsump()+"/"+"0"+"/"+bean.getPilotBoardDateTime()+"/"+bean.gethFoRobPilotBoard()+"/"+bean.gethGoRobPilotBoard()
					+"/"+bean.getPilotArrivalBerth()+"/"+bean.getHfoRobArrivalBerth()+"/"+bean.getHgoRobArrivalBerth()+"/"+bean.getDrafAft()
					+"/"+bean.getDraftFwd()+"/"+bean.getAverageSpeed()+"/"+bean.getRpm()+"/"+bean.getSlip()+"/"+bean.getWindDirection()
					+"/"+bean.getWindForce()+"/"+bean.getSeaCondition()+"/"+bean.getVoyageNo()+"/"+bean.getDirection()+"/"+bean.getPitch();
			System.out.println("msg :"+MSG_CONTENT);	
			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			value = jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT,id,  MSG_CONTENT ) ;
			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			value =jdbcTemplate.update(SpcaReportQueryUtil.sInsertSPca,
					new Object[] { id,bean.getVessel(),bean.getVoyageNo().split("-")[1], bean.getDirection(),bean.getArrivalPort(),bean.getEosp(),Double.parseDouble(checkNullString(bean.getDistanceCover())),
					Double.parseDouble(bean.getTimetakenPilot()),Double.parseDouble(bean.getHfoRob()),Double.parseDouble(bean.getMgoRob()),Double.parseDouble(bean.getHfoConsump()),
					Double.parseDouble(bean.getMgoConsump()),bean.getPilotBoardDateTime(),Double.parseDouble(bean.gethFoRobPilotBoard()),Double.parseDouble(bean.gethGoRobPilotBoard()),
					bean.getSeaCondition(),bean.getPilotArrivalBerth(),Double.parseDouble(bean.getHfoRobArrivalBerth()),Double.parseDouble(bean.getHgoRobArrivalBerth()),
					Double.parseDouble(bean.getDrafAft()),Double.parseDouble(bean.getDraftFwd()),Double.parseDouble(bean.getAverageSpeed()),bean.getRpm(),bean.getPitch(),bean.getSlip(),bean.getWindDirection(),
					bean.getWindForce(),bean.getCountry(),bean.getGmt() });
			if (value != 0) {
				issucces = true;
			}
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;

		}
		return issucces;                                                                                                                      
	}

	private static String dateFormat(String date1) {
		String date = "";
		try {
		      date =date1.replace("/", "-").replace(":", "");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return date;
	}
		
		@Override
		public SpcaReportBeanDtl editArrOrDep(Integer Id,String type) {
			SpcaReportBeanDtl SpcaReportBeanDtl = new SpcaReportBeanDtl();
			try {
				if(type.equals("Arr"))
					SpcaReportBeanDtl = jdbcTemplate.queryForObject(SpcaReportQueryUtil.EDIT_ARRIVAL,new Object[] { Id  },new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
				else
					SpcaReportBeanDtl = jdbcTemplate.queryForObject(SpcaReportQueryUtil.EDIT_DEPT,new Object[] { Id  },new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
			}catch (Exception e) {
			    e.printStackTrace();
			}
			return SpcaReportBeanDtl;
		}
		
		@Override
		public boolean updateArr(SpcaReportBeanDtl bean) {
			boolean issucces = false;
			Integer value = 0,id = 0;
			try {
				if(bean.isSpcaError()){
					id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
					value =jdbcTemplate.update(SpcaReportQueryUtil.sInsertSPca,
							new Object[] { id,bean.getVessel(),bean.getVoyageNo(), bean.getDirection(),bean.getArrivalPort(),bean.getEosp(),Double.parseDouble(checkNullString(bean.getDistanceCover())),
							Double.parseDouble(bean.getTimetakenPilot()),Double.parseDouble(bean.getHfoRob()),Double.parseDouble(bean.getMgoRob()),Double.parseDouble(bean.getHfoConsump()),
							Double.parseDouble(bean.getMgoConsump()),bean.getPilotBoardDateTime(),Double.parseDouble(bean.gethFoRobPilotBoard()),Double.parseDouble(bean.gethGoRobPilotBoard()),
							bean.getSeaCondition(),bean.getPilotArrivalBerth(),Double.parseDouble(bean.getHfoRobArrivalBerth()),Double.parseDouble(bean.getHgoRobArrivalBerth()),
							Double.parseDouble(bean.getDrafAft()),Double.parseDouble(bean.getDraftFwd()),Double.parseDouble(bean.getAverageSpeed()),bean.getRpm(),bean.getPitch(),bean.getSlip(),bean.getWindDirection(),
							bean.getWindForce(),bean.getCountry(),bean.getGmt() });
					if(value != 0)
						value =jdbcTemplate.update(SpcaReportQueryUtil.UPDATE_INVALID_MSG,new Object[] {Integer.parseInt(bean.getId())});
				}else{
					value =jdbcTemplate.update(SpcaReportQueryUtil.UPDATE_ARRIVAL,
							new Object[] { bean.getVessel(),bean.getVoyageNo(), bean.getDirection(),bean.getArrivalPort(),bean.getEosp(),Double.parseDouble(checkNullString(bean.getDistanceCover())),
							Double.parseDouble(bean.getTimetakenPilot()),Double.parseDouble(bean.getHfoRob()),Double.parseDouble(bean.getMgoRob()),Double.parseDouble(bean.getHfoConsump()),
							Double.parseDouble(bean.getMgoConsump()),bean.getPilotBoardDateTime(),Double.parseDouble(bean.gethFoRobPilotBoard()),Double.parseDouble(bean.gethGoRobPilotBoard()),
							bean.getSeaCondition(),bean.getPilotArrivalBerth(),Double.parseDouble(bean.getHfoRobArrivalBerth()),Double.parseDouble(bean.getHgoRobArrivalBerth()),
							Double.parseDouble(bean.getDrafAft()),Double.parseDouble(bean.getDraftFwd()),Double.parseDouble(bean.getAverageSpeed()),bean.getRpm(),bean.getPitch(),bean.getSlip(),bean.getWindDirection(),
							bean.getWindForce(),bean.getCountry(),bean.getGmt(),Integer.parseInt(bean.getId()) });
				}
				if (value != 0) 
					issucces = true;
			} catch (Exception sqle) {
				  sqle.printStackTrace() ;
			}
			return issucces;                                                                                                                      
		}
		
		@Override
		public boolean updateDept(SpcaReportBeanDtl bean) {
			boolean issucces = false;
			Integer value = 0,id = 0;
			try {
				if(bean.isSpcaError()){
					id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
					value =	jdbcTemplate.update(SpcaReportQueryUtil.sInsertSPcaDept,
							new Object[] {id, bean.getVessel(),bean.getVoyageNo(),bean.getDirection(),bean.getArrivalPort(),bean.getCompletedCargoOps(),Double.parseDouble(bean.getFuelConsumedDuringPortStay()),
							Double.parseDouble(bean.getBunkerSuppliedHfo()),Double.parseDouble(bean.getBunkerSuppliedMgo()),bean.getPob(),Double.parseDouble(bean.getPobRobFo()),Double.parseDouble(bean.getPobRobGo()),
							bean.getUnberth(),Double.parseDouble(bean.getUnberthedRobFo()),Double.parseDouble(bean.getUnberthedRobGo()),bean.getBospTime(), Double.parseDouble(bean.getBospHfoRob()),
							Double.parseDouble(bean.getBospMgoRob()),bean.getNextPort(),Double.parseDouble(bean.getDistnceToGo()),Double.parseDouble(bean.getDraftFwd()),Double.parseDouble(bean.getDraftAft()),bean.getDwtOnSailing(),
							Double.parseDouble(bean.getBallastOnBoard()),Double.parseDouble(bean.getCragoWeightONBoard()),Double.parseDouble(bean.getCargoWeightL()),Double.parseDouble(bean.getAveperTeu()),Integer.parseInt(bean.getCargoWeightT()),
							Integer.parseInt(bean.getReeferA()),Integer.parseInt(bean.getReeferD()),Integer.parseInt(bean.getReeferT()),Integer.parseInt(bean.getReeferL()),Double.parseDouble(bean.getUndescCargo()),
							Integer.parseInt(bean.getNoOfTugsUnberthing()),Double.parseDouble(bean.getNoOfHoursUnberthing()),Integer.parseInt(bean.getSteveDoreDamage()),Integer.parseInt(bean.getHatchCoverMoves()),
							Double.parseDouble(bean.getEconomicalSpeed()),bean.getNpETA(),Double.parseDouble(bean.getStabilityGm()),Double.parseDouble(bean.getStabilityBm()),Double.parseDouble(bean.getStabilityTm()),bean.getCountry(),
							bean.getGmt()});
					if(value != 0)
						value =jdbcTemplate.update(SpcaReportQueryUtil.UPDATE_INVALID_MSG,new Object[] {Integer.parseInt(bean.getId())});
				}else{
					value =jdbcTemplate.update(SpcaReportQueryUtil.UPDATE_DEPT,
							new Object[] {  bean.getVessel(),bean.getVoyageNo(),bean.getDirection(),bean.getArrivalPort(),bean.getCompletedCargoOps(),Double.parseDouble(bean.getFuelConsumedDuringPortStay()),
						Double.parseDouble(bean.getBunkerSuppliedHfo()),Double.parseDouble(bean.getBunkerSuppliedMgo()),bean.getPob(),Double.parseDouble(bean.getPobRobFo()),Double.parseDouble(bean.getPobRobGo()),
						bean.getUnberth(),Double.parseDouble(bean.getUnberthedRobFo()),Double.parseDouble(bean.getUnberthedRobGo()),bean.getBospTime(), Double.parseDouble(bean.getBospHfoRob()),
						Double.parseDouble(bean.getBospMgoRob()),bean.getNextPort(),Double.parseDouble(bean.getDistnceToGo()),Double.parseDouble(bean.getDraftFwd()),Double.parseDouble(bean.getDraftAft()),bean.getDwtOnSailing(),
						Double.parseDouble(bean.getBallastOnBoard()),Double.parseDouble(bean.getCragoWeightONBoard()),Double.parseDouble(bean.getCargoWeightL()),Double.parseDouble(bean.getAveperTeu()),Integer.parseInt(bean.getCargoWeightT()),
						Integer.parseInt(bean.getReeferA()),Integer.parseInt(bean.getReeferD()),Integer.parseInt(bean.getReeferT()),Integer.parseInt(bean.getReeferL()),Double.parseDouble(bean.getUndescCargo()),
						Integer.parseInt(bean.getNoOfTugsUnberthing()),Double.parseDouble(bean.getNoOfHoursUnberthing()),Integer.parseInt(bean.getSteveDoreDamage()),Integer.parseInt(bean.getHatchCoverMoves()),
						Double.parseDouble(bean.getEconomicalSpeed()),bean.getNpETA(),Double.parseDouble(bean.getStabilityGm()),Double.parseDouble(bean.getStabilityBm()),Double.parseDouble(bean.getStabilityTm()),bean.getCountry(),
						bean.getGmt(),Integer.parseInt(bean.getId()) });
				}
				if (value != 0) 
					issucces = true;
			} catch (Exception sqle) {
				  sqle.printStackTrace() ;
			}
			return issucces;                                                                                                                      
		}
		
		@Override
		public List<SpcaReportBeanDtl> searchForError(String vessel,String voyage) {
			List<SpcaReportBeanDtl> searchList = new ArrayList<SpcaReportBeanDtl>();
			try{
				String[] parts = voyage.split("-");	
				String vesselCode = parts[0];
				String voyageCode = parts[1];
				searchList = jdbcTemplate.query(SpcaReportQueryUtil.INVALIDERROR,new Object[] { },new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
			} catch (Exception sqle) {
			sqle.printStackTrace();
			}
			return searchList;
		}
		
		@Override
		public SpcaReportBeanDtl editArrOrDepForInvalid(Integer Id,String type) {
			SpcaReportBeanDtl SpcaReportBeanDtl = new SpcaReportBeanDtl();
			try {
				if(type.equals("Arr"))
					SpcaReportBeanDtl = jdbcTemplate.queryForObject(SpcaReportQueryUtil.EDIT_ARR_INVALID,new Object[] { Id  },new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
				else
					SpcaReportBeanDtl = jdbcTemplate.queryForObject(SpcaReportQueryUtil.EDIT_DEP_INVALID,new Object[] { Id  },new BeanPropertyRowMapper<SpcaReportBeanDtl>(SpcaReportBeanDtl.class));
			}catch (Exception e) {
			    e.printStackTrace();
			}
			return SpcaReportBeanDtl;
		}

		@Override
		public List<Map<String, Object>> noonReport(SpcaReportBean spcaReportData) {
			List<Map<String, Object>> list = new ArrayList<Map<String,Object>>();
			try {
				list = jdbcTemplate.queryForList(SpcaReportQueryUtil.get_noon_detail,new Object[] { spcaReportData.getVoyageNo(),spcaReportData.getNoonDate()  } );
			}catch (Exception e) {
			    e.printStackTrace();
			}
			try {
				auditLogDao.auditLogForInsertList("","F0228","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return list;
		}
		
		

}
