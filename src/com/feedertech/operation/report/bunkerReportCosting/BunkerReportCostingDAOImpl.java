package com.feedertech.operation.report.bunkerReportCosting;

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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;

@Repository
public class BunkerReportCostingDAOImpl implements BunkerReportCostingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerReportCostingDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public BunkerReportCostingResultBean getvessel(String formCode) {
		BunkerReportCostingResultBean resultBean = new BunkerReportCostingResultBean();
		List<BunkerReportCosting> vesselList = new ArrayList<BunkerReportCosting>();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				vesselList = jdbcTemplate.query(BunkerReportCostingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<BunkerReportCosting>(
						BunkerReportCosting.class)); 
			//vesselList = jdbcTemplate.query(VoyageCostingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<VoyageCosting>(VoyageCosting.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in getvessel", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public BunkerReportCostingResultBean getvoyage(String vesselId) {
		BunkerReportCostingResultBean resultBean = new BunkerReportCostingResultBean();
		List<BunkerReportCosting> voyageList = new ArrayList<BunkerReportCosting>();
		try {
			voyageList = jdbcTemplate.query(BunkerReportCostingQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<BunkerReportCosting>(BunkerReportCosting.class),
					new Object[] { vesselId });
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in getvoyage", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public BunkerReportCostingResultBean getvoyageListNew(String vesselId) {
		BunkerReportCostingResultBean resultBean = new BunkerReportCostingResultBean();
		List<BunkerReportCosting> voyageList = new ArrayList<BunkerReportCosting>();
		try {
			voyageList = jdbcTemplate.query(BunkerReportCostingQueryUtil.GET_VOYAGENew, new BeanPropertyRowMapper<BunkerReportCosting>(BunkerReportCosting.class),
					new Object[]{ vesselId ,vesselId});
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in getvoyage", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public List getVoyageWise(String vessel) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetVoyageWiseList, new Object[] { vessel });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageWiseList", e);
		}
		return rows;
	}
	
	@Override
	public List getbunkerCostStockValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetbunkerCostStockValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getbunkerCostStockValues", e);
		}
		return rows;
	}
	
	@Override
	public String getPreviousVoyage(String voyage) throws CustomException {
		String previousVoyage = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetPreviousVoy, new Object[] { voyage });
			for (Map row : rows) {
				previousVoyage = (String) row.get("PRE_VOYAGE");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return previousVoyage;
	}
 
	@Override
	public boolean checkOnHire(String voyage) {
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rows1 = null;
		boolean onhire = false;
		try {
			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.getCharterdiffDate, new Object[] { voyage, voyage });

			for (Map row : rows) {

				if (Double.parseDouble(String.valueOf(row.get("noOfDaysdiff"))) >= 1.0) {

					onhire = true;
				}
			}
		
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.CheckVslOPtrForOnhire, new Object[] { voyage, voyage });
				for (Map row : rows1) {
					if (Integer.parseInt(String.valueOf(row.get("cnt")))== 0) {
						onhire = true;
					}
				}
			}
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.CheckvoyageInOnhire, new Object[] {  voyage });
				for (Map row : rows1) {
					if (Integer.parseInt(String.valueOf(row.get("cnt"))) > 0) {
						onhire = true;
					}
				}
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return onhire;
	}
	
	@Override
	public List<Map<String, Object>> getOnHireFoValues(String voyage) {
		String commenceDt = "";
		String commpletionDt = "";
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {

			rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}
			rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.getonHireFOvalue, new Object[] { voyage });
			//rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireFOvalue, new Object[] { commpletionDt, commenceDt, onHireVessel });
System.out.println( "on hire *******  " +commpletionDt +" / "+commenceDt +" / "+onHireVessel);
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}
	
	@Override
	 public List getPreviousVoyFoValues(String voyage) {
	  List<Map<String, Object>> rows = null;
	  String[] parts = voyage.split("-");
	  String onHireVessel = parts[0];
	  try {

	   rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetPreviousVoyFoValues, new Object[] { voyage  });

	   double foSum = jdbcTemplate.queryForObject(BunkerReportCostingQueryUtil.sgetFoPreVoysum, new Object[] { voyage }, Double.class);
	   System.out.println("voyage fo before for:" + voyage);
	   String voy = voyage;
	   if (!"".equalsIgnoreCase(voy)) {
	    if (rows.size() == 0 || foSum == 0.0) {

	     for (int i = 0; i < 50; i++) {
	      List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetPreviousVoyage, new Object[] { voy });

	      for (Map row : rows1) {
	       voy = String.valueOf(row.get("PRE_VOYAGE"));
	      }

	      System.out.println("voyage fo for:" + voy);
	      if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
	       rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetPreviousVoyFoValues, new Object[] { voy  });

	       foSum = jdbcTemplate.queryForObject(BunkerReportCostingQueryUtil.sgetFoPreVoysum, new Object[] { voy }, Double.class);

	       System.out.println("size: " + rows.size() + " foSum : " + foSum);
	      } else if ("".equalsIgnoreCase(convertNullString(voy))) {
	       i = 50;
	      }
	      if (rows.size() != 0 && foSum != 0.0) {
	       i = 50;
	      }

	     }

	    }
	   }
	   System.out.println("voyage fo :" + voyage);

	  } catch (DataAccessException e) {
	   //LOGGER.error("Error in getPreviousVoyFoValues", e);
	  }
	  return rows;
	 }
	
	public String convertNullString(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
	@Override
	public List<Map<String, Object>> getOnHireFoValuesLatest(String voyage) {
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {

			rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.getonHireFOvalueLatest, new Object[] {  onHireVessel,voyage });
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}

	@Override
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sGetOnHireFoValuesWithRowNum, new Object[] { onHireVessel });

			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in sGetOnHireFoValuesWithRowNum", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getOnHireGoValues(String voyage) {
		String commenceDt = "";
		String commpletionDt = "";
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {

			rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}

			rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.getonHireGOvalue, new Object[] { voyage });
		//	rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireGOvalue, new Object[] { commpletionDt, commenceDt, onHireVessel });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}
	
	@Override
	public List<Map<String, Object>> getonHireGoValuesvoyNull(String voyage) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {
			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sGetOnHireGoValues, new Object[] { onHireVessel });

			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public List getPreviousVoyGoValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetPreviousVoyGoValues, new Object[] { voyage });

			double goSum = jdbcTemplate.queryForObject(BunkerReportCostingQueryUtil.sgetGoPreVoySum, new Object[] { voyage }, Double.class);
			String voy = voyage;
			if (!"".equalsIgnoreCase(voy)) {
				if (rows.size() == 0 || goSum == 0.0) {

					for (int i = 0; i < 50; i++) {

						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetPreviousVoyage, new Object[] { voy });

						for (Map row : rows1) {
							voy = String.valueOf(row.get("PRE_VOYAGE"));
						}

						System.out.println("voyage fo for:" + voy);
						if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
							rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.sgetPreviousVoyGoValues, new Object[] { voy });

							goSum = jdbcTemplate.queryForObject(BunkerReportCostingQueryUtil.sgetGoPreVoySum, new Object[] { voy }, Double.class);
						} else if ("".equalsIgnoreCase(convertNullString(voy))) {
							i = 50;
						}
						if (rows.size() != 0 && goSum != 0.0) {
							i = 50;
						}

					}
				}
			}
			System.out.println("voyage go :" + voyage);

		} catch (DataAccessException e) {
			System.out.println("Error in getPreviousVoyGoValues=" + e);
			//LOGGER.error("Error in getPreviousVoyGoValues", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getOnHireGoValuesLatest(String voyage) {
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {
 

			rows1 = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.getonHireGOvalueLatest, new Object[] {  onHireVessel,voyage });
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}
	
	@Override
	public List bunkerCalcOPFoStock(String PreviousPrePrevoyage, String PreviousPrevoyage, String preVoyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.bunkerCalacOPFoStock, new Object[] { PreviousPrePrevoyage,PreviousPrevoyage, preVoyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in bunkerCalcOPFoStock", e);
		}
		return rows;
	}

	@Override
	public List bunkerCalcOPGoStock(String PreviousPrevoyage, String preVoyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.bunkerCalacOPGoStock, new Object[] { PreviousPrevoyage, preVoyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in bunkerCalcOPFoStock", e);
		}
		return rows;
	}
	
	@Override
	public List bunkerCalcfoSupplied(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.bunkerCalcfoSupplied, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in bunkerCalcfoSupplied", e);
		}
		return rows;
	}

	@Override
	public List bunkerCalcgoSupplied(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.bunkerCalcgoSupplied, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in bunkerCalcgoSupplied", e);
		}
		return rows;
	}
	
	@Override
	public List bunkerfoSuppliedConsum(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.bunkerfoSuppliedConsum, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in bunkerfoSuppliedConsum", e);
		}
		return rows;
	}
	
	@Override
	public List bunkergoSuppliedConsum(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(BunkerReportCostingQueryUtil.bunkergoSuppliedConsum, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in bunkerfoSuppliedConsum", e);
		}
		return rows;
	}

	@Override
	public BunkerReportCostingResultBean getServiceList() {
		BunkerReportCostingResultBean resultBean = new BunkerReportCostingResultBean();
		List<BunkerReportCosting> vesselList = new ArrayList<BunkerReportCosting>();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				vesselList = jdbcTemplate.query(BunkerReportCostingQueryUtil.ServiceList, new BeanPropertyRowMapper<BunkerReportCosting>(
						BunkerReportCosting.class)); 
			resultBean.setServiceList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in getvessel", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public Integer getCountBunkerConsumptionDetails(String vessel2, String sector, String fromDate, String toDate) {
		Integer count = 0;
		try {
			
			String dynamicQury ="", condition ="";
			
			if(fromDate != null && !"".equalsIgnoreCase(fromDate) ){
				
				condition +=" and commencedate :: date > to_date('"+fromDate+"', 'DD/MM/YYYY')";
			}
			
			if(toDate != null && !"".equalsIgnoreCase(toDate)){
				
				condition +=" and completiondate :: date  < to_date('"+toDate+"', 'DD/MM/YYYY')";
			}
 
			if(sector != null && !"".equalsIgnoreCase(sector) && !"undefined".equalsIgnoreCase(sector)  ){
				
				condition +=" and sector_id = '"+sector+"'";
			}
			
			if(vessel2 != null && !"".equalsIgnoreCase(vessel2) && !"undefined".equalsIgnoreCase(vessel2) ){
				
				condition +=" and vessel_code = '"+vessel2+"'";
			}

			jdbcTemplate.execute("SET datestyle = 'DMY';");
					
			dynamicQury = BunkerReportCostingQueryUtil.GET_COUNT_BUNKER_CONSUMPTION_WITH_VLSFO_LSMGO_NEW + condition ;
			count = jdbcTemplate.queryForObject(dynamicQury,Integer.class);

			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return count;
	}

	@Override
	public List<Map<String, Object>> getBunkerConsumptionDetails(String vessel2, String sector, String fromDate, String toDate) {
		List<Map<String, Object>> rows1 = null;
		try {
			
			String dynamicQury ="", condition ="";
			
			if(fromDate != null && !"".equalsIgnoreCase(fromDate) ){
				
				condition +=" and commencedate :: date > to_date('"+fromDate+"', 'DD/MM/YYYY')";
			}
			
			if(toDate != null && !"".equalsIgnoreCase(toDate)){
				
				condition +=" and completiondate :: date  < to_date('"+toDate+"', 'DD/MM/YYYY')";
			}
 
			if(sector != null && !"".equalsIgnoreCase(sector) && !"undefined".equalsIgnoreCase(sector)  ){
				
				condition +=" and sector_id = '"+sector+"'";
			}
			
			if(vessel2 != null && !"".equalsIgnoreCase(vessel2) && !"undefined".equalsIgnoreCase(vessel2) ){
				
				condition +=" and vessel_code = '"+vessel2+"'";
			}

			jdbcTemplate.execute("SET datestyle = 'DMY';");
					
			dynamicQury = BunkerReportCostingQueryUtil.GET_BUNKER_CONSUMPTION_WITH_VLSFO_LSMGO_NEW + condition +" order by vessel,completiondate::date asc ";

			rows1 = jdbcTemplate.queryForList(dynamicQury , new Object[] {});
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}
}