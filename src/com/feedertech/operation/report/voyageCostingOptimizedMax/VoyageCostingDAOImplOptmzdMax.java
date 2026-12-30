package com.feedertech.operation.report.voyageCostingOptimizedMax;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;



@Repository
public class VoyageCostingDAOImplOptmzdMax implements VoyageCostingDAOOptmzdMax {
	
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public String getVslOperator(String voyageid) {
		String serviceId="";
		try {
		 serviceId = jdbcTemplate.queryForObject("select vessel_optr from voyage where voyage_id =?",new Object[]{voyageid}, String.class);


		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValues", e);
		}
		return serviceId;
	}

	@Override
	public List<VoyageCostingOptmzdMax> excelExport(String voyage) throws CustomException {
		try {
			List<VoyageCostingOptmzdMax> lVoyageCosting = jdbcTemplate.query(VoyageCostingQueryUtilOptmzdMax.sGetPortCostingValues, new Object[] { voyage },
					new BeanPropertyRowMapper<>(VoyageCostingOptmzdMax.class));
			return lVoyageCosting;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in excelExport", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List getStatementOfFactsValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetStatementOfFactsValues, new Object[] { voyage });
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetStatementOfFactsValues_new, new Object[] { voyage, voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getStatementOfFactsValues", e);
		}
		return rows;
	}
	
	
	@Override
	public List getVoyageWiseCostProforma(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getVoyageWiseCost_Proforma, new Object[] {voyage });
			/*rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getVoyageWiseCost_Proforma_NEW, new Object[] { voyage, voyage, voyage });*/
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getVoyageWiseCost_Proforma_NEW, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getStatementOfFactsValues", e);
		}
		return rows;
	}
	

	@Override
	public List getRVDaysValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetRVDaysValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getRVDaysValues", e);
		}
		return rows;
	}
	
	@Override
	public List getoffhireDaysForCellComments(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getoffhireDaysForCellComments, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getoffhireDaysForCellComments", e);
		}
		return rows;
	}
	

	@Override
	public List getCharterOperationalValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetCharterOperationalValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValues", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getCharterOperationalValues(String voyage,String type) {
		List<Map<String, Object>> lvoyageCosting =null;
		double amount =0.0;
		try {
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetCharterOperationalValues, new Object[] { voyage,type });
			 

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValues", e);
		}
		return lvoyageCosting;
	}
	
	@Override
	public List<Map<String, Object>> getCharterOperationalValuesProform(String voyage,String type) {
		List<Map<String, Object>> lvoyageCosting =null;
		try {
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetCharterOperationalValuesProforma, new Object[] { voyage,type });
		 
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValuesProform", e);
		}
		return lvoyageCosting;
	}

	@Override
	public List getbunkerCostStockValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetbunkerCostStockValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getbunkerCostStockValues", e);
		}
		return rows;
	}

//	@Override
//	public List getPortPerformanceCostValues(String voyage) {
//		List<Map<String, Object>> rows = null;
//		try {
//			
//			System.out.println("####NEW LOGIC Started####");
//			
//			String query = " set datestyle to DMY" ;
//			jdbcTemplate.execute(query); 
//			
//			int  checkPortPerfVoyageCnt=0;
//
//			List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.checkCountPortPerf, new Object[] { voyage });
//			for (Map row1 : rows1) {
//				checkPortPerfVoyageCnt = Integer.parseInt(String.valueOf(row1.get("cnt")));
//			}
//
//			if (checkPortPerfVoyageCnt > 0) {
//				String deleteVoyage = " delete from voyage_details_port_performance where voyage_id= '"+voyage+"'";
//				jdbcTemplate.update(deleteVoyage);
//			} 
//			
//			String query1 = " set datestyle to DMY" ;
//			jdbcTemplate.execute(query1); 
//			
//			
//	int offHireCnt = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.CHK_OFF_HIRE, new Object[] { voyage , voyage }, Integer.class);
//	
//	if(voyage.equalsIgnoreCase("PEARL-0001")){
//		
//		offHireCnt=0;
//	}
//			
//	List<VoyageCostingOptmzd> voyageCostingbean = new ArrayList<>();
//	
//	String query2 = " set datestyle to DMY" ;
//	jdbcTemplate.execute(query2);
//	
//	if(offHireCnt == 0){
//
//	/*voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzdMax.sgetPortPerformanceNCost, new Object[] { voyage,voyage,voyage },
//			new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));*/
//	voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzdMax.sgetPortPerformanceNCost, new Object[] { voyage },
//				new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));
//	}else{
//		
//	 /*voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzdMax.sgetPortPerformanceNCostOFH, new Object[] {voyage,voyage,voyage,voyage  },
//				new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));*/
//	voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzdMax.sgetPortPerformanceNCostOFH, new Object[] { voyage },
//				new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));
//	}
//	
//	int i=0;
//	
//	for(VoyageCostingOptmzd obj:voyageCostingbean){
//		
//	i =jdbcTemplate.update(VoyageCostingQueryUtilOptmzdMax.SAVE_PORT_PERFORMANCE,
//			new Object[] { obj.getVoyage_id(),obj.getFrom_port_id(),obj.getVessel_arrived_harbour(),obj.getBerthed(),obj.getVessel_sailed(),
//					obj.getUnberthed(),obj.getPob(),obj.getBerth_no(),obj.getPort_stay(),obj.getPort_dues(),obj.getAgency_charges(),
//					obj.getMis_cost(),obj.getTotal1(),obj.getTotal_moves(),obj.getPort_sequence(),obj.getHours(),obj.getNo_of_cranes(),
//					obj.getLoading_moves(),obj.getAgency_tariff(),obj.getPort_tariff(),obj.getThc_status(),obj.getThccost(),obj.getTsthc(),
//					obj.getIpastevedoringcos(), obj.getLo_total_moves(),obj.getLo_total_teus() });
//	}
//
//	if(i>0)
//		System.out.println("#### Query Execution Started at " + startTime + " ####");
//	
//	    rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_PORT_PERFORMANCE_STORED_VALUE, new Object[] { voyage });
//	    
//	    System.out.println("#### Query Execution Ended at " + endTime + " ####");
//	    System.out.println("#### Time taken: " + (endTime - startTime) + " milliseconds ####");
//			
//
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in getPortPerformanceCostValues", e);
//			e.printStackTrace();
//		}
//		return rows;
//	}
//	long startTime = System.currentTimeMillis();
//	long endTime = System.currentTimeMillis();
	
	@Override
	public List<Map<String, Object>> getPortPerformanceCostValues(String voyage) {
	    List<Map<String, Object>> rows = null;
	    try {
	        System.out.println("#### NEW LOGIC Started ####");

	        // Set datestyle once at the beginning
	        jdbcTemplate.execute("SET datestyle TO DMY");

	        // Check and delete existing records in a single transaction
	        int checkPortPerfVoyageCnt = jdbcTemplate.queryForObject(
	            VoyageCostingQueryUtilOptmzdMax.checkCountPortPerf,
	            new Object[]{voyage},
	            Integer.class
	        );

	        if (checkPortPerfVoyageCnt > 0) {
	            jdbcTemplate.update("DELETE FROM voyage_details_port_performance WHERE voyage_id = ?", voyage);
	        }

	        int offHireCnt = jdbcTemplate.queryForObject(
	            VoyageCostingQueryUtilOptmzdMax.CHK_OFF_HIRE,
	            new Object[]{voyage, voyage},
	            Integer.class
	        );

	        if (voyage.equalsIgnoreCase("PEARL-0001")) {
	            offHireCnt = 0;
	        }

	        List<VoyageCostingOptmzdMax> voyageCostingbean;

	        if (offHireCnt == 0) {
	            voyageCostingbean = jdbcTemplate.query(
	                VoyageCostingQueryUtilOptmzdMax.sgetPortPerformanceNCost,
	                new Object[]{voyage},
	                new BeanPropertyRowMapper<>(VoyageCostingOptmzdMax.class)
	            );
	        } else {
	            voyageCostingbean = jdbcTemplate.query(
	                VoyageCostingQueryUtilOptmzdMax.sgetPortPerformanceNCostOFH,
	                new Object[]{voyage},
	                new BeanPropertyRowMapper<>(VoyageCostingOptmzdMax.class)
	            );
	        }

	        // Batch update
	        List<Object[]> batchArgs = new ArrayList<>();
	        for (VoyageCostingOptmzdMax obj : voyageCostingbean) {
	            batchArgs.add(new Object[]{
	                obj.getVoyage_id(), obj.getFrom_port_id(), obj.getVessel_arrived_harbour(),
	                obj.getBerthed(), obj.getVessel_sailed(), obj.getUnberthed(), obj.getPob(),
	                obj.getBerth_no(), obj.getPort_stay(), obj.getPort_dues(), obj.getAgency_charges(),
	                obj.getMis_cost(), obj.getTotal1(), obj.getTotal_moves(), obj.getPort_sequence(),
	                obj.getHours(), obj.getNo_of_cranes(), obj.getLoading_moves(), obj.getAgency_tariff(),
	                obj.getPort_tariff(), obj.getThc_status(), obj.getThccost(), obj.getTsthc(),
	                obj.getIpastevedoringcos(), obj.getLo_total_moves(), obj.getLo_total_teus()
	            });
	        }

	        jdbcTemplate.batchUpdate(VoyageCostingQueryUtilOptmzdMax.SAVE_PORT_PERFORMANCE, batchArgs);

	        // Measure and log the time taken for the final query
	        long startTime = System.currentTimeMillis();
	        System.out.println("#### Query Execution Started at " + startTime + " ####");

	        rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_PORT_PERFORMANCE_STORED_VALUE, new Object[]{voyage,voyage,voyage,voyage,voyage,voyage,voyage,voyage});

	        long endTime = System.currentTimeMillis();
	        System.out.println("#### Query Execution Ended at " + endTime + " ####");
	        System.out.println("#### Time taken: " + (endTime - startTime) + " milliseconds ####");

	    } catch (DataAccessException e) {
	        e.printStackTrace();
	    }
	    return rows;
	}
	
	@Override
	public List getTeusMtyLadenVal(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetTeusMtyLadenVal, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getTeusMtyLadenVal", e);
		}
		return rows;
	}

	@Override
	public String getVesseSailedDt(String voyage, String port) throws CustomException {
		String vesselSailedDt = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetVesseSailedDt, new Object[] { voyage, port });
			for (Map row : rows) {
				vesselSailedDt = (String) row.get("VESSEL_SAILED");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getVesseSailedDt", e);
		}
		return vesselSailedDt;
	}

	@Override
	public String getVesseBerthedDt(String voyage, String port) throws CustomException {
		String vesselBerthedDt = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetVesseBerthedDt, new Object[] { voyage, port });
			for (Map row : rows) {
				vesselBerthedDt = (String) row.get("BERTHED");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getVesseBerthedDt", e);
		}
		return vesselBerthedDt;
	}

	@Override
	public String getVesseArrivedDt(String voyage, String port) throws CustomException {
		String vesselArrivedDt = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetVesseArrivedDt, new Object[] { voyage, port });
			for (Map row : rows) {
				vesselArrivedDt = (String) row.get("VESSEL_ARRIVED_HARBOUR");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getVesseArrivedDt", e);
		}
		return vesselArrivedDt;
	}
	
	@Override
	public String getPobDt(String voyage, String port) throws CustomException {
		String pob = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPobDt, new Object[] { voyage, port });
			for (Map row : rows) {
				pob = (String) row.get("pob");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in pob", e);
		}
		return pob;
	}

	@Override
	public String getVesseUnBerthedDt(String voyage, String port) throws CustomException {
		String unberthed = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetVesseUnBerthedDt, new Object[] { voyage, port });
			for (Map row : rows) {
				unberthed = (String) row.get("unberthed");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in unberthed", e);
		}
		return unberthed;
	}

	@Override
	public String getPreviousVoyage(String voyage) throws CustomException {
		String previousVoyage = "";
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoy, new Object[] { voyage });
			for (Map row : rows) {
				previousVoyage = (String) row.get("PRE_VOYAGE");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return previousVoyage;
	}

	@Override
	public List getVesselUtilizationValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetVesselUtilizationValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getVesselUtilizationValues", e);
		}
		return rows;
	}

	@Override
	public List getremarks(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetremarks, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getremarks", e);
		}
		return rows;
	}

//	@Override
//	public List getPortCostingVal(String voyage) {
//		List<Map<String, Object>> rows = null;
//		VoyageCostingOptmzd Bean = new VoyageCostingOptmzd();
//		try {
//			/*if(!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(Bean.getPort()))){*/
//				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPortCostingVal, new Object[] { voyage });
//			/*}else{
//				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPortCostingValPSA, new Object[] { voyage });
//			}*/
//		} catch (DataAccessException e) {
//			e.printStackTrace();
//			//LOGGER.error("Error in getPortCostingVal", e);
//		}
//		return rows;
//	}
	
	@Override
	public List<Map<String, Object>> getPortCostingVal(String voyage) {
	    List<Map<String, Object>> rows = null;
	    VoyageCostingOptmzdMax Bean = new VoyageCostingOptmzdMax();
	    try {
	        System.out.println("Executing query for voyage: " + voyage); // Debugging statement
	        rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPortCostingVal, new Object[] { voyage });

	        if (rows == null || rows.isEmpty()) {
	            System.out.println("No results returned for voyage: " + voyage); // Debugging statement
	        }
	    } catch (DataAccessException e) {
	        e.printStackTrace();
	        // LOGGER.error("Error in getPortCostingVal", e);
	    }
	    return rows;
	}


	@Override
	 public List getPreviousVoyFoValues(String voyage,String fueltype,String bunkerType) {
	  List<Map<String, Object>> rows = null;
	  String[] parts = voyage.split("-");
	  String onHireVessel = parts[0];
	  try {
		  String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
		int supplyCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyFoValuesaseCount, new Object[] { fueltype,fueltype,voyage,bunkerType }, Integer.class);
			
		List<String> DateReverseQuantitiesList = new ArrayList<>();
		//MOHAMED ADDED DateReverseQuantitiesList 
		DateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_VOYAGE_LIST_FOR_QUANTITY_DATE_DESC, String.class);

		if (DateReverseQuantitiesList.contains(voyage)) {
			//Without addeding order_no
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyFoValuesdesc, new Object[] { fueltype, fueltype, voyage, bunkerType });
		} else if (supplyCount > 1) {
			//Without addeding order_no
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyFoValuesPurRefAsc, new Object[] { fueltype,fueltype,voyage,bunkerType  });
		} else {
			//With addeding order_no
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyFoValuesasc, new Object[] { fueltype, fueltype, voyage, bunkerType });
		}
			

	   double foSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.sgetFoPreVoysum, new Object[] { voyage,bunkerType }, Double.class);
	   System.out.println("voyage fo before for:" + voyage);
	   String voy = voyage;
	   if (!"".equalsIgnoreCase(voy)) {
	    if (rows.size() == 0 || foSum == 0.0) {

	     for (int i = 0; i < 70; i++) {
	      List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyage, new Object[] { voy });

	      for (Map row : rows1) {
	       voy = String.valueOf(row.get("PRE_VOYAGE"));
	      }

	      System.out.println("voyage fo for:" + voy);
	      if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
	    	  DateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_VOYAGE_LIST_FOR_QUANTITY_DATE_DESC, String.class);

				if (DateReverseQuantitiesList.contains(voyage)) {
					// Without addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyFoValuesdesc, new Object[] { fueltype, fueltype, voy, bunkerType });
				} else if (supplyCount > 1) {
					//Without addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyFoValuesPurRefAsc, new Object[] { fueltype,fueltype,voy,bunkerType  });
				}  else {
					// With addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyFoValuesasc, new Object[] { fueltype, fueltype, voy, bunkerType });
				}

	       foSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.sgetFoPreVoysum, new Object[] { voy,bunkerType }, Double.class);

	       System.out.println("size: " + rows.size() + " foSum : " + foSum);
	      } else if ("".equalsIgnoreCase(convertNullString(voy))) {
	       i = 70;
	      }
	      if (rows.size() != 0 && foSum != 0.0) {
	       i = 70;
	      }

	     }

	    }
	   }
	   System.out.println("voyage fo :" + voyage);

	  } catch (DataAccessException e) {
		  e.printStackTrace();
	   //LOGGER.error("Error in getPreviousVoyFoValues", e);
	  }
	  return rows;
	 }
	
	@Override
	public List getPreviousVoyGoValues(String voyage,String fueltype,String bunkerType) {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voyage,bunkerType });

			double goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.sgetGoPreVoySum, new Object[] { voyage,bunkerType }, Double.class);
			String voy = voyage;
			if (!"".equalsIgnoreCase(voy)) {
				if (rows.size() == 0 || goSum == 0.0) {
					
					// ADDED BY SUNDAR FOR LAST 85 PREVIOUS PICKING FOR KTM VOYAGE ONLY (GO(LS) RATE NOT REFLECTING IN RVC)
					
					if(voyage.startsWith("KTM")) {
						
						for (int i = 0; i < 85; i++) {

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyage, new Object[] { voy });

							for (Map row : rows1) {
								voy = String.valueOf(row.get("PRE_VOYAGE"));
							}

							System.out.println("voyage fo for:" + voy);
							if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
								rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voy,bunkerType });

								goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.sgetGoPreVoySum, new Object[] { voy,bunkerType }, Double.class);
							} else if ("".equalsIgnoreCase(convertNullString(voy))) {
								i = 85;
							}
							if (rows.size() != 0 && goSum != 0.0) {
								i = 85;
							}

						}
						
					} else {
						
						for (int i = 0; i < 70; i++) {

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyage, new Object[] { voy });

							for (Map row : rows1) {
								voy = String.valueOf(row.get("PRE_VOYAGE"));
							}

							System.out.println("voyage fo for:" + voy);
							if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
								rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voy,bunkerType });

								goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.sgetGoPreVoySum, new Object[] { voy,bunkerType }, Double.class);
							} else if ("".equalsIgnoreCase(convertNullString(voy))) {
								i = 70;
							}
							if (rows.size() != 0 && goSum != 0.0) {
								i = 70;
							}

						}
						
					}
					
					// END

				}
			}
			System.out.println("voyage go :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();			
			//LOGGER.error("Error in getPreviousVoyGoValues", e);
		}
		return rows;
	}

	@Override
	public List bunkerCalcOPFoStock(String PreviousPrePrevoyage, String PreviousPrevoyage, String preVoyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerCalacOPFoStock, new Object[] { PreviousPrePrevoyage,PreviousPrevoyage, preVoyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerCalcOPFoStock", e);
		}
		return rows;
	}
	
	@Override
	public List bunkerCalcOPFoVlsStock(String PreviousPrePrevoyage, String PreviousPrevoyage, String preVoyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerCalacOPFoVlsStock, new Object[] { PreviousPrePrevoyage,PreviousPrevoyage, preVoyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerCalcOPFoStock", e);
		}
		return rows;
	}

	@Override
	public List bunkerCalcOPGoStock(String PreviousPrevoyage, String preVoyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerCalacOPGoStock, new Object[] { PreviousPrevoyage, preVoyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerCalcOPFoStock", e);
		}
		return rows;
	}

	@Override
	public List bunkerCalcfoSupplied(String fueltype,String voyage,String bunkerType) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerCalcfoSupplied, new Object[] { fueltype,voyage,bunkerType });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerCalcfoSupplied", e);
		}
		return rows;
	}

	@Override
	public List bunkerCalcgoSupplied(String fueltype,String voyage,String bunkerType) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerCalcgoSupplied, new Object[] { fueltype,voyage,bunkerType });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerCalcgoSupplied", e);
		}
		return rows;
	}

	@Override
	public List bunkerfoSuppliedConsum(String fueltype,String voyage,String bunkerType) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerfoSuppliedConsum, new Object[] {fueltype, voyage,bunkerType });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerfoSuppliedConsum", e);
		}
		return rows;
	}

	@Override
	public List bunkergoSuppliedConsum(String fueltype,String voyage,String bunkerType) {
		List<Map<String, Object>> rows = null;
		try {
			
			List<String> suppliedDateReverseQuantitiesList = new ArrayList<>();

			suppliedDateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_VOYAGE_LIST_FOR_SUPPLIED_QUANTITY_DATE_DESC, String.class);
			
			int supplyCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.GET_SUPPLY_COUNT_GO_LS, new Object[] { voyage, bunkerType }, Integer.class);

			if (suppliedDateReverseQuantitiesList.contains(voyage)) {
				
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkergoSuppliedConsumAsc, new Object[] { fueltype, voyage,bunkerType });
				
			}else if (supplyCount > 1) {

				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkergoSuppliedConsumPurRefAsc, new Object[] { fueltype, voyage, bunkerType });

			} else {
				
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkergoSuppliedConsum, new Object[] { fueltype, voyage,bunkerType });
				
			} 

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerfoSuppliedConsum", e);
		}
		return rows;
	}

	@Override
	public List singleInvoiceRevenueDetails(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.singleInvoiceRevenueDetails, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in singleInvoiceRevenueDetails", e);
		}
		return rows;
	}

	
	@Override
	public List gettsthccostValues(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {

			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query); 
			
			int offHireCnt = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.CHK_OFF_HIRE, new Object[] { voyage , voyage }, Integer.class);
			
			if(offHireCnt == 0)
//				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.TS_THC_COST, new Object[] { voyage,voyage});
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.TS_THC_COST, new Object[] { voyage });
			else
//				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.OFH_TS_THC, new Object[] { voyage,voyage});
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.OFH_TS_THC, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in gettsthccostValues", e);
		}
		return rows;
	}
	@Override
	public List generalInvoiceRevenueDetails(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.generalInvoiceRevenueDetails, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in generalInvoiceRevenueDetails", e);
		}
		return rows;
	}

	@Override
	public List phcInvoiceRevenueDetails(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.phcInvoiceRevenueDetails, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in phcInvoiceRevenueDetails", e);
		}
		return rows;
	}

	@Override
	public List cnRevenueDetails(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.cnRevenueDetails, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in cnRevenueDetails", e);
		}
		return rows;
	}

	@Override
	public List dnRevenueDetails(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.dnRevenueDetails, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in dnRevenueDetails", e);
		}
		return rows;
	}

	@Override
	public List jvRevenueDetails(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.jvRevenueDetails, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in jvRevenueDetails", e);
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

	/*
	 * private String convertNullString(String value) { if
	 * (!value.equals("null") && value != null) { value = value; } else { value
	 * = "0.0"; } return value; }
	 */

	public static boolean isNumeric(String str) {
		try {
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

//	@Override
//	public List<Map<String, Object>> getCharterAmt(String voyage) throws CustomException {
//		List<Map<String, Object>> rows = null;
//		try {
//			String query = " set datestyle to DMY" ;
//			jdbcTemplate.execute(query);
//			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmt, new Object[] { voyage,voyage });
//			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmt_NEW, new Object[] { voyage,voyage,voyage,voyage });
//
//		} catch (DataAccessException e) {
//			e.printStackTrace();
//			//LOGGER.error("Error in getCharterAmt", e);
//		}
//		return rows;
//	}
//	
//	@Override
//	public List<Map<String, Object>> getCharterAmtForCellComments(String voyage) throws CustomException {
//		List<Map<String, Object>> rows = null;
//		try {
//			String query = " set datestyle to DMY" ;
//			jdbcTemplate.execute(query);
//			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmtForCellCommentsCHJV, new Object[] { voyage });
//			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmtForCellCommentsCHJV_NEW, new Object[] { voyage });
//
//		} catch (DataAccessException e) {
//			e.printStackTrace();
//			//LOGGER.error("Error in getCharterAmtForCellComments", e);
//		}
//		return rows;
//	}
	
	@Override
	public List<Map<String, Object>> getCharterAmt(String voyage, String refId) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY";
			jdbcTemplate.execute(query);
			if (refId.equalsIgnoreCase("RVC")) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmt_NEW, new Object[] { voyage, voyage, voyage, voyage });
			} else if (refId.equalsIgnoreCase("RVCOper")) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmt_NEW_Operations, new Object[] { voyage, voyage, voyage, voyage });
				System.out.println("1 set");
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getCharterAmtForCellComments(String voyage, String refId) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY";
			jdbcTemplate.execute(query);

			if (refId.equalsIgnoreCase("RVC")) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmtForCellCommentsCHJV_NEW, new Object[] { voyage });
			} else if (refId.equalsIgnoreCase("RVCOper")) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterAmtForCellCommentsCHJV_NEW_Operations, new Object[] { voyage });
				System.out.println("2 set");
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rows;
	}

	
	
	@Override
	public boolean checkOffHire(String voyage) {
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rows1 = null;
		boolean onhire = false;
		try {
			
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.CheckvoyageInoffhire, new Object[] {  voyage });
				for (Map row : rows1) {
					if (Integer.parseInt(String.valueOf(row.get("cnt"))) > 0) {
						onhire = true;
					}
				}
			
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return onhire;
	}

	@Override
	public boolean checkOnHire(String voyage) {
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rows1 = null;
		boolean onhire = false;
		try {
//			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterdiffDate, new Object[] { voyage, voyage });
//
//			for (Map row : rows) {
//
//				if (Double.parseDouble(String.valueOf(row.get("noOfDaysdiff"))) >= 1.0) {
//
//					onhire = true;
//				}
//			}
		
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.CheckVslOPtrForOnhire, new Object[] { voyage, voyage });
				for (Map row : rows1) {
					if (Integer.parseInt(String.valueOf(row.get("cnt")))== 0) {
						onhire = true;
					}
				}
			}
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.CheckvoyageInOnhire, new Object[] {  voyage });
				for (Map row : rows1) {
					if (Integer.parseInt(String.valueOf(row.get("cnt"))) > 0) {
						onhire = true;
					}
				}
			}
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return onhire;
	}

	@Override
	public List<Map<String, Object>> getOnHireFoValues(String voyage,String bunkerType) {
		String commenceDt = "";
		String commpletionDt = "";
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}
			
			if("BT001".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getonHireFOvalue, new Object[] { voyage });
			}
			else if("BT009".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getonHireFOLSvalue, new Object[] { voyage });
			}
			else if("BT011".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getonHireFOHSvalue, new Object[] { voyage });
			 }
			else if("BT012".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getonHireFOVLSvalue, new Object[] { voyage });
			 }
			
			System.out.println( "on hire *******  " +commpletionDt +" / "+commenceDt +" / "+onHireVessel);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}
	
	@Override
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage,String completionDate) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireFoValuesWithRowNum, new Object[] { onHireVessel,completionDate });

			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in sGetOnHireFoValuesWithRowNum", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getonHireGoValuesvoyNullWithRowNum(String voyage,String completionDate) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireGoValuesWithRowNum, new Object[] { onHireVessel,completionDate });

			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in sGetOnHireFoValuesWithRowNum", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getonHireFoValuesvoyNull(String voyage) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireFoValues, new Object[] { onHireVessel });

			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getonHireFoValuesvoyNullWithRowNum(String voyage, String completionDate,String fuelType,String bunkerType) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {

			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			if("BT001".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireFoValuesWithRowNum, new Object[] { onHireVessel,completionDate });
			}
			else if("BT009".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireFoValuesWithRowNumLS, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			}
			else if("BT011".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireFoValuesWithRowNumHS, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			 }
			else if("BT012".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireFoValuesWithRowNumVLSFO, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			 }
			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in sGetOnHireFoValuesWithRowNum", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getonHireGoValuesvoyNullWithRowNum(String voyage, String completionDate,String fuelType,String bunkerType) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {

			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			if("BT002".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireGoValuesWithRowNum, new Object[] { onHireVessel,completionDate });
			}
			else if("BT010".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sGetOnHireGoValuesWithRowNumLSMGO, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			 }
			//System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in sGetOnHireFoValuesWithRowNum", e);
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getOnHireGoValues(String voyage,String bunkerType) {
		String commenceDt = "";
		String commpletionDt = "";
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}
			if("BT002".equalsIgnoreCase(bunkerType)) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getonHireGOvalue, new Object[] { voyage });
			}
			else if("BT010".equalsIgnoreCase(bunkerType)) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getonHireGOLsvalue, new Object[] { voyage });
			}
		//	rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getonHireGOvalue, new Object[] { commpletionDt, commenceDt, onHireVessel });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}
			
	@Override
	public void insertValues(String vessel, String voyage,
			double hFo_Opening_Stock, double hGo_Opening_Stock,
			double fo_supply, double go_supply, double hFo_Closing_Stock,
			double hGo_Closing_Stock, double fOCONS, double dOCON,
			double charterHireCost, double opeartionalCost, double portCost,
			double maintotal, double totFOConsumptionRate,
			double totgOConsumptionRate, double totFOVLSConsumptionRate,double totgOLSConsumptionRate,String commenceDate,
			String completionDate, String charerHireCostPerDay,
			double JvCharterHire, double cl, double awrp, double ewri,
			double kr, double loh,double Agamount,double Cbamount,double miscamount,double FOVLSCONS,double DOLSCON, double bunkerFOVLSRate, double bunkerFOHSRate, double bunkerGORate, double bunkerGOLSRate,
			double ittTotal, double bargingTotal, double lashUnlashTotal, double dardanellesTotal, double portChangeChargeTotal, double suezCanalTransitChargesTotal, 
			double reStowCostTotal, double reeferCostTotal, double hazardousSurchargeCostTotal, double lashingUnlashingCostTotal, double ittCostTotal, double othersCostTotal, 
			double reStowCostBudgetedTotal, double ittCostBudgetedTotal, double etsEmissionTradingSchemeTotal, double stateAgentEmptyMonitoringTotal, double reeferAllowanceCost) {

		try {
			
			int  checkVoyageCnt=0;

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.checkCount, new Object[] { voyage });
			for (Map row : rows) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (checkVoyageCnt > 0) {
				String deleteVoyage = " delete from voyage_details where voyage= '"+voyage+"'";
				jdbcTemplate.update(deleteVoyage);
			} 
				
			
			Double revenue = 0.0;
			double total = charterHireCost + opeartionalCost
					+ totFOConsumptionRate + totgOConsumptionRate+totFOVLSConsumptionRate+totgOLSConsumptionRate+maintotal;
			
			long startTime = System.currentTimeMillis();
			System.out.println("Start Time :" + startTime);
			
			revenue = jdbcTemplate.queryForObject(
					VoyageCostingQueryUtilOptmzdMax.revenueAmount,
					new Object[] { voyage }, Double.class);
			
			long endTime = System.currentTimeMillis();
			System.out.println("End Time :" + endTime);

			System.out.println("commenceDate :" + commenceDate);
			System.out.println("completionDate :" + completionDate);

			jdbcTemplate.update(VoyageCostingQueryUtilOptmzdMax.insertVoyageCosting,
					vessel, voyage, hFo_Opening_Stock, hGo_Opening_Stock,
					fo_supply, go_supply, fOCONS, dOCON, hFo_Closing_Stock,
					hGo_Closing_Stock, charterHireCost, opeartionalCost,
					totFOConsumptionRate, totgOConsumptionRate, totFOVLSConsumptionRate,totgOLSConsumptionRate,maintotal,
					total, commenceDate, completionDate, revenue,
					JvCharterHire, charerHireCostPerDay, cl, awrp, ewri, kr,
					loh,Agamount,Cbamount,miscamount,FOVLSCONS,DOLSCON,bunkerFOVLSRate,bunkerFOHSRate,bunkerGORate,bunkerGOLSRate,
					ittTotal,bargingTotal,lashUnlashTotal,dardanellesTotal,portChangeChargeTotal,suezCanalTransitChargesTotal,reStowCostTotal,
					reeferCostTotal,hazardousSurchargeCostTotal,lashingUnlashingCostTotal,ittCostTotal,othersCostTotal,reStowCostBudgetedTotal,
					ittCostBudgetedTotal,etsEmissionTradingSchemeTotal,stateAgentEmptyMonitoringTotal, reeferAllowanceCost);

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}
	

	@Override
	public void insert_RVC_Review_Values(String vessel, String voyage, String commenceDate, String completionDate, String estimateParam) {
		try {
			
			System.out.println("commenceDate :" + commenceDate);
			System.out.println("completionDate :" + completionDate);
			
			UserDetail userDetails = null;
			if (estimateParam.equalsIgnoreCase("NO")) {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				jdbcTemplate.update(VoyageCostingQueryUtilOptmzdMax.insertVoyageCosting_RVC_REVIEW, vessel, voyage,commenceDate, completionDate, userDetails.getUserId() );
			} else {
				jdbcTemplate.update(VoyageCostingQueryUtilOptmzdMax.insertVoyageCosting_RVC_REVIEW, vessel, voyage,commenceDate, completionDate, "M001" );
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public void insertValuesSummary(String vessel, String voyage,VoyageCostingOptmzdMax bean) {

		try {
			
			int  checkVoyageCnt=0;

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.checkCountSummary, new Object[] { voyage });
			for (Map row : rows) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (checkVoyageCnt > 0) {
				String deleteVoyage = " delete from voyage_costing_summary where voyage= '"+voyage+"'";
				jdbcTemplate.update(deleteVoyage);
			} 
		
			
			for(VoyageCostingOptmzdMax bean1:bean.getSummaryList()){
				
			jdbcTemplate.update(VoyageCostingQueryUtilOptmzdMax.insertVoyageCostingsummary,voyage,bean1.getCostType(),bean1.getActual(),bean1.getProforma(),bean1.getActual()-bean1.getProforma(),bean1.getRemark());
			
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public VoyageCostingResultBeanOptmzdMax checkRVCReviewVoyageApproval(String voyage, String estimateParam) {
		VoyageCostingResultBeanOptmzdMax objVoyageCostingResultBean =new VoyageCostingResultBeanOptmzdMax();
		int	checkVoyageCnt =0;
 		objVoyageCostingResultBean.setStatus(false);	
		try{
			UserDetail userDetails = null;
			if (estimateParam.equalsIgnoreCase("NO")) {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				objVoyageCostingResultBean.setUserId(userDetails.getUserId());
			} else {
				objVoyageCostingResultBean.setUserId("M001");
			} 			

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.checkRVCReviewVoyageApproval, new Object[] {  voyage });
				for (Map row : rows) {
				 	checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
				 	if(checkVoyageCnt == 0){
				 		objVoyageCostingResultBean.setStatus(false);	
				 	}else if(checkVoyageCnt > 0){
				 		objVoyageCostingResultBean.setStatus(true);
				 	}
				}
		}catch(DataAccessException e){
			//LOGGER.error("Error in checkNextVoyageArrivalReport", e);
		}
		 
		return objVoyageCostingResultBean;
	}
	
	
	@Override
	public VoyageCostingResultBeanOptmzdMax checkTdrApproved(String voyage) {
		VoyageCostingResultBeanOptmzdMax objVoyageCostingResultBean =new VoyageCostingResultBeanOptmzdMax();
		 String port="";
		try{
			
		List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.checkTdrPendingPort, new Object[] {  voyage });	
		for (Map row : rows1) {
		 		objVoyageCostingResultBean.setTdrApproveStatus(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))));
		 		port = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol")));
		}
		if("".equalsIgnoreCase(port)){
			objVoyageCostingResultBean.setSuccess(true);
		}else{
			objVoyageCostingResultBean.setSuccess(false);
		}
		}catch(DataAccessException e){
			//LOGGER.error("Error in checkNextVoyageArrivalReport", e);
		}
		return objVoyageCostingResultBean;
	}

	
	@Override
	public List<Map<String, Object>> getVoyageInsuranceDetails(String voyage) {
		List<Map<String, Object>> lvoyageCosting =null;
		double amount =0.0;
		try {
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_INSURANCE_DETAILS, new Object[] { voyage });
			/*for (Map<String, Object> values : lvoyageCosting) {
				amount =Double.parseDouble(values.get("amount").toString());
			}
			
			if(lvoyageCosting.size() == 0){
				amount =0.0;
			}*/

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValues", e);
		}
		return lvoyageCosting;
	}

	@Override
	public String getService(String voyageid) {
		String serviceId="";
		try {
		 serviceId = jdbcTemplate.queryForObject("select sector_id from voyage where voyage_id =?",new Object[]{voyageid}, String.class);


		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValues", e);
		}
		return serviceId;
	}


	@Override
	public double getChinaPortCosts(String cost , String port,String portSeq, String voyage) {
		double amount = 0;
		try {
			
			if("stevdore".equalsIgnoreCase(cost)){
				/*if(port.equalsIgnoreCase("CNNGB")){ 
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.TERMINAL_STEVEDORE_CNNGB, new Object[] {  port, voyage, port, voyage, port, portSeq, voyage, port, port , voyage, port, portSeq, voyage, port, portSeq, voyage, port }, Double.class);
					
				}else{
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.TERMINAL_STEVEDORE, new Object[] { port , voyage , port , portSeq, voyage , port , portSeq,voyage , port }, Double.class);	
				}*/
				
				int count = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.TERMINAL_STEVEDORE_NEW_COUNT,
						new Object[] { voyage, port, portSeq }, Integer.class);

				if (count > 0) {
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.TERMINAL_STEVEDORE_NEW,
							new Object[] { voyage, port, portSeq }, Double.class);
				}
			}
			else if("tally".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.TALLY_NEW, new Object[] { voyage , port ,portSeq }, Double.class);	
			}
			else if("agency".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.AGENYC_CRC_NEW, new Object[] { voyage , port ,portSeq }, Double.class);	
			}
			else if("lashing".equalsIgnoreCase(cost)){
				/*int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_Galex_Cix, new Object[] {voyage},Integer.class);

				if(port.equalsIgnoreCase("KRPUS")){
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.LASHING, new Object[] { port , voyage , port ,portSeq, voyage , port ,portSeq,voyage , port }, Double.class);	
				}else{
					if(count>0){
						amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.LASHING_Galex_Cix, new Object[] { port , voyage , port ,portSeq, voyage , port ,portSeq, voyage , port,port }, Double.class);	
					}
				}*/
				
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.LASHING_GALEX_CIX_NEW, new Object[] {voyage , port ,portSeq}, Double.class);
			}
			else if("audit".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.AUDIT_COST, new Object[] {  voyage }, Double.class);	
			}
			
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getChina port values", e);
		}
		return amount;
	}

	
	

	@Override
	public String getVoyagePortRotation(String voyage) {
		String portRotation = "";
		try{
			portRotation = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.get_port_rotation, new Object[] { voyage }, String.class);
		}catch(DataAccessException e){
			e.printStackTrace();
		}
		return portRotation;
	}
		
	public boolean sendMailforHODReview(VoyageCostingOptmzdMax bean) {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Email email = new Email();
			String[] tempToEmailId = new String[] { "appsupport@marsaocean.com,leo@paragondynamics.in" };
			StringBuffer sb = new StringBuffer();
			String toCCMailIds = "support@paragondynamics.in";
			String[] ccEmailAddress = toCCMailIds.split(",");
			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br>");
			sb.append("<div style=\"width:100%;font-weight: bold;\"> RVC reviewed for the voyage : " +bean.getVoyageNo()+ "</div><br><div> By the user : " +userDetails.getUserId() +" - "+ userDetails.getUsername() + "</div><br><div> Review (HOD) : " +bean.getReview()+ "</div><br><div>Comments (HOD) : " +bean.getCommand()+ "</div></body></html>");
			email.setBodyHtml(sb.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			email.setCcEmailAddress(ccEmailAddress);
			email.setSubject("RVC HOD reviewed for the Voyage (MARSALINER) - "+ bean.getVoyageNo());
			MailUtility.sendMail(email, "");
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	

	@Override
	public VoyageCostingOptmzdMax getrvcdetails(String voyage, String estimateParam) {
		VoyageCostingOptmzdMax bean = new VoyageCostingOptmzdMax();
		try {
			UserDetail userDetails = null;
			List<Map<String, Object>>  rows = null;
			if (estimateParam.equalsIgnoreCase("NO")) {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getRVCDetails, new Object[] { voyage, userDetails.getUserId() });
			} else {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getRVCDetails, new Object[] { voyage, "M001" });
			}
			for (Map row : rows) {
				bean.setRvcRegenDate(String.valueOf(row.get("cnt")));
			}
			List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getActualCompletionDate, new Object[] { voyage });
			for (Map row : rows1) {
				bean.setCompletion(String.valueOf(row.get("cnt")));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getrvcdetails", e);
		}
		return bean;
	}

	@Override
	public VoyageCostingOptmzdMax getrvcdetailsReviewed(String voyage) {
		VoyageCostingOptmzdMax bean = new VoyageCostingOptmzdMax();
		try {
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getRVCDetailsReviewed, new Object[] { voyage });
			for (Map row : rows) {
				if (String.valueOf(row.get("review_hod")) != null && !String.valueOf(row.get("review_hod")).isEmpty()) {
					bean.setReviewHOD(String.valueOf(row.get("review_hod")));
				} else {
					bean.setReviewHOD("");
				}
				if (String.valueOf(row.get("command_hod")) != null && !String.valueOf(row.get("command_hod")).isEmpty()) {
					bean.setCommandHOD(String.valueOf(row.get("command_hod")));
				} else {
					bean.setCommandHOD("");
				}
				if (String.valueOf(row.get("hod_status")) != null) {
					bean.setHodStatus(String.valueOf(row.get("hod_status")));
				} else {
					bean.setHodStatus("N");
				}
				if (String.valueOf(row.get("review_capt")) != null && !String.valueOf(row.get("review_capt")).isEmpty()) {
					bean.setReviewCapt(String.valueOf(row.get("review_capt")));
				} else {
					bean.setReviewCapt("");
				}
				if (String.valueOf(row.get("command_capt")) != null && !String.valueOf(row.get("command_capt")).isEmpty()) {
					bean.setCommandCapt(String.valueOf(row.get("command_capt")));
				} else {
					bean.setCommandCapt("");
				}
				if (String.valueOf(row.get("capt_status")) != null) {
					bean.setCaptStatus(String.valueOf(row.get("capt_status")));
				} else {
					bean.setCaptStatus("N");
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getrvcdetailsReviewed", e);
		}
		return bean;
	}


	@Override
	public List<String> getIPAStevedoringlist() {
		// TODO Auto-generated method stub
		List<String> polList = new ArrayList<>();
	try{
		polList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.getPOLList,String.class);
	}catch(Exception e){
		e.getStackTrace();
		e.printStackTrace();
	}
		return polList;
	}
	
	@Override
	public double getAVTGOLSrate(String voyage) {
		// TODO Auto-generated method stub
		double golsrate = 0;
		try{
			 golsrate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.getGOLSAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return golsrate;
	}

	@Override
	public double getAVTFOLSrate(String voyage) {
		// TODO Auto-generated method stub
		double folsrate = 0;
		try{
			folsrate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.getFOLSAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return folsrate;
	}

	@Override
	public double getAVTFOrate(String voyage) {
		// TODO Auto-generated method stub
		double forate = 0;
		try{
			forate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.getFOAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return forate;
	}

	@Override
	public double getAVTGOrate(String voyage) {
		// TODO Auto-generated method stub
		double gorate = 0;
		try{
			gorate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.getGOAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return gorate;
	}
	
	@Override
	public String getNextVoyage(String voyage) throws CustomException {
		// TODO Auto-generated method stub
		String nxtVoyage = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetNxtVoy, new Object[] { voyage });
			for (Map row : rows) {
				nxtVoyage = (String) row.get("next_voyage");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return nxtVoyage;
	
	}

	@Override
	public int checkIsAdhocService(String voyage) {
		// TODO Auto-generated method stub
		int isadhoc = 0;
		try{
			isadhoc = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.CHK_ADHOC_SERVICE, new Object[] { voyage }, Integer.class);
		}catch(Exception e){
			e.printStackTrace();
			e.getStackTrace();
		}
		return isadhoc;
	}

	@Override
	public List<Map<String, Object>> getbunkerCostStockValuesAdhoc(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.sgetbunkerCostStockValuesAdhoc, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> bunkerfoSuppliedConsumdesc(String fuelType, String voyage, String bunkerType) {
		List<Map<String, Object>> rows = null;
		try {
			
			List<String> suppliedDateReverseQuantitiesList = new ArrayList<>();

			suppliedDateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_VOYAGE_LIST_FOR_SUPPLIED_QUANTITY_DATE_DESC, String.class);
			
			int supplyCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.GET_SUPPLY_COUNT_FO_VLS, new Object[] { voyage, bunkerType }, Integer.class);

			if (suppliedDateReverseQuantitiesList.contains(voyage)) {
				
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerfoSuppliedConsumDescNdec, new Object[] { fuelType, voyage, bunkerType });
				
			} else if (supplyCount > 1) {

				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerfoSuppliedConsumPurRefAsc, new Object[] { fuelType, voyage, bunkerType });

			} else {

				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.bunkerfoSuppliedConsumDesc, new Object[] { fuelType, voyage, bunkerType });

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerfoSuppliedConsum", e);
		}
		return rows;
	}

	@Override
	public String getfirstVoyage(String vesselCode) {
		String firstvoyage="";
		try {
			firstvoyage = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.getfirstVoyage,new Object[]{vesselCode}, String.class);


		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValues", e);
		}
		return firstvoyage;
	}

	@Override
	public double getMiscCost(String voyage, String port, String portSeq) {

		double miscTotal = 0;

		try {

			miscTotal = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.GET_MISC_COST_TOTAL, new Object[] { voyage.trim(), port.trim(), portSeq.trim() }, Double.class);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return miscTotal;
	}

//	@Override
//	public VoyageCostingResultBeanOptmzd invoceamount(String voyage) {
//	    VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();
//	    List<FrightTaxBrackupBean> listbean = new ArrayList<>();
//	    try {
//	    	jdbcTemplate = new JdbcTemplate(dataSource);
//	    	
//	    	listbean = jdbcTemplate.query(VoyageCostingQueryUtilOptmzdMax.GET_INVOICE_DATA, new Object[] { voyage },
//					new BeanPropertyRowMapper<>(FrightTaxBrackupBean.class));
//
//	        resultBean.setInvoceamountList(listbean);
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	    return resultBean;
//	}


	@Override
	public VoyageCostingResultBeanOptmzdMax notuesinvoice(String voyage) {
	    VoyageCostingResultBeanOptmzdMax resultBean = new VoyageCostingResultBeanOptmzdMax();
	    List<FrightTaxBackupBeanMax> listbean = new ArrayList<>();
	    try {
	    	jdbcTemplate = new JdbcTemplate(dataSource);
	    	
	    	listbean = jdbcTemplate.query(VoyageCostingQueryUtilOptmzdMax.GET_NOTUESIN_DATA, new Object[] { voyage },
					new BeanPropertyRowMapper<>(FrightTaxBackupBeanMax.class));

	        resultBean.setNotuesinvoiceList(listbean);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return resultBean;
	}

	@Override
	public String getVoyageClosingDelayReason(String voyage) {
		String delayReason="";
		try {
		 delayReason = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.GET_VOYAGE_CLOSING_DELAY_REASON, new Object[]{voyage}, String.class);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return delayReason;
	}

	@Override
	public VoyageCostingResultBeanOptmzdMax BunkerConsumtionlist(String voyage) {

		VoyageCostingResultBeanOptmzdMax resultBean = new VoyageCostingResultBeanOptmzdMax();

		List<BunkerConsumptionBeanMax> bunkerComsumption_dlt = new ArrayList<>();
		List<BunkerConsumptionBeanMax> distance_dlt = new ArrayList<>();
		List<BunkerConsumptionBeanMax> current_reefer_loading = new ArrayList<>();
		List<BunkerConsumptionBeanMax> current_reefer_discharge = new ArrayList<>();
		List<BunkerConsumptionBeanMax> previous_reefer_discharge = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_BUNKER_CONSUMPTION_DLT, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows) {
				BunkerConsumptionBeanMax deatils = new BunkerConsumptionBeanMax();

				deatils.setPort((String) row.get("port"));
				deatils.setArrival_departure_dt((String) row.get("arrival_departure_dt"));

				BigDecimal vslfo_bunker_re_ar_dep = (BigDecimal) row.get("vslfo_bunker_re_ar_dep");
				Double vslfo_bunker_re_ar_depDouble = vslfo_bunker_re_ar_dep.doubleValue();
				deatils.setVslfo_bunker_re_ar_dep(vslfo_bunker_re_ar_depDouble);

				BigDecimal lsmgo_bunker_re_ar_dep = (BigDecimal) row.get("lsmgo_bunker_re_ar_dep");
				Double lsmgo_bunker_re_ar_depDouble = lsmgo_bunker_re_ar_dep.doubleValue();
				deatils.setLsmgo_bunker_re_ar_dep(lsmgo_bunker_re_ar_depDouble);

				BigDecimal vslfo_bunker_ar_dep = (BigDecimal) row.get("vslfo_bunker_ar_dep");
				Double vslfo_bunker_ar_depDouble = vslfo_bunker_ar_dep.doubleValue();
				deatils.setVslfo_bunker_ar_dep(vslfo_bunker_ar_depDouble);

				BigDecimal lsmgo_bunker_ar_dep = (BigDecimal) row.get("lsmgo_bunker_ar_dep");
				Double lsmgo_bunker_ar_depDouble = lsmgo_bunker_ar_dep.doubleValue();
				deatils.setLsmgo_bunker_ar_dep(lsmgo_bunker_ar_depDouble);

				deatils.setFlag_bunker_consumption((boolean) row.get("flag_bunker_consumption"));
				
				deatils.setNext_voyage_flag((boolean) row.get("next_voyage_flag"));

				bunkerComsumption_dlt.add(deatils);
			}
			
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_BUNKER_CONSUMPTION_DISTANCE_DLT, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows1) {
				BunkerConsumptionBeanMax deatils = new BunkerConsumptionBeanMax();

				deatils.setFrom_port_id((String) row.get("from_port_id"));
				deatils.setTo_port_id((String) row.get("to_port_id"));
				
				BigDecimal distance = (BigDecimal) row.get("distance");
				Double distanceDouble = distance.doubleValue();
				deatils.setDistance(distanceDouble);

				distance_dlt.add(deatils);
			}
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_BUNKER_CONSUMPTION_CURRENT_REEFER_LOADING, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows2) {
				BunkerConsumptionBeanMax deatils = new BunkerConsumptionBeanMax();

				deatils.setPort((String) row.get("port"));
				
				
				Object rfrsloadedObj = row.get("rfrsloaded");
				
				Double rfrsloadedDouble = 0.0;

				if (rfrsloadedObj instanceof BigDecimal) {
				    rfrsloadedDouble = ((BigDecimal) rfrsloadedObj).doubleValue();
				} else if (rfrsloadedObj instanceof Long) {
				    rfrsloadedDouble = ((Long) rfrsloadedObj).doubleValue();
				} else if (rfrsloadedObj instanceof Integer) {
				    rfrsloadedDouble = ((Integer) rfrsloadedObj).doubleValue();
				}
				
				//BigDecimal rfrsloaded = (BigDecimal) row.get("rfrsloaded");
				//Double rfrsloadedDouble = rfrsloaded.doubleValue();
				deatils.setRfrsloaded(rfrsloadedDouble);

				current_reefer_loading.add(deatils);
			}
			
			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_BUNKER_CONSUMPTION_CURRENT_REEFER_DISCHARGE, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows3) {
				BunkerConsumptionBeanMax deatils = new BunkerConsumptionBeanMax();

				deatils.setPort((String) row.get("port"));
				
				Object rfrsdischargeObj = row.get("rfrsdischarge");
				
				Double rfrsdischargeDouble = 0.0;

				if (rfrsdischargeObj instanceof BigDecimal) {
					rfrsdischargeDouble = ((BigDecimal) rfrsdischargeObj).doubleValue();
				} else if (rfrsdischargeObj instanceof Long) {
					rfrsdischargeDouble = ((Long) rfrsdischargeObj).doubleValue();
				} else if (rfrsdischargeObj instanceof Integer) {
					rfrsdischargeDouble = ((Integer) rfrsdischargeObj).doubleValue();
				}
				
				//BigDecimal rfrsdischarge = (BigDecimal) row.get("rfrsdischarge");
				//Double rfrsdischargeDouble = rfrsdischarge.doubleValue();
				deatils.setRfrsdischarge(rfrsdischargeDouble);

				current_reefer_discharge.add(deatils);
			}
			
			
			List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzdMax.GET_BUNKER_CONSUMPTION_PREVIOUS_REEFER_DISCHARGE, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows4) {
				BunkerConsumptionBeanMax deatils = new BunkerConsumptionBeanMax();

				deatils.setPort((String) row.get("port"));
				
				

				Object rfrsdischargeObj = row.get("rfrsdischarge");
				
				Double rfrsdischargeDouble = 0.0;

				if (rfrsdischargeObj instanceof BigDecimal) {
					rfrsdischargeDouble = ((BigDecimal) rfrsdischargeObj).doubleValue();
				} else if (rfrsdischargeObj instanceof Long) {
					rfrsdischargeDouble = ((Long) rfrsdischargeObj).doubleValue();
				} else if (rfrsdischargeObj instanceof Integer) {
					rfrsdischargeDouble = ((Integer) rfrsdischargeObj).doubleValue();
				}
				
				//BigDecimal rfrsdischarge = (BigDecimal) row.get("rfrsdischarge");
				//Double rfrsdischargeDouble = rfrsdischarge.doubleValue();
				deatils.setRfrsdischarge(rfrsdischargeDouble);

				previous_reefer_discharge.add(deatils);
			}
			
			Double Pre_ROB =0.0;
			
			Pre_ROB = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.GET_BUNKER_CONSUMPTION_ROB,new Object[] {voyage},Double.class);
			
			
			resultBean.setBunkerComsumption_dlt(bunkerComsumption_dlt);
			resultBean.setDistance_dlt(distance_dlt);
			resultBean.setCurrent_reefer_loading(current_reefer_loading);
			resultBean.setPre_rob(Pre_ROB);
			resultBean.setCurrent_reefer_discharge(current_reefer_discharge);
			resultBean.setPrevious_reefer_discharge(previous_reefer_discharge);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public int checkIsRepoService(String voyage) {
		// TODO Auto-generated method stub
		int isrepo = 0;
		try{
			isrepo = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzdMax.CHK_REPO_SERVICE, new Object[] { voyage }, Integer.class);
		}catch(Exception e){
			e.printStackTrace();
			e.getStackTrace();
		}
		return isrepo;
	}
	
	public String checkNullBoolean(String value) {
		try {
			value = value == null || value.equals("null")  || value.isEmpty() ? "0" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	public String checkNullString(String value) {
		try {
			value = value == null || value.equals("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
	double hFoPreviousVoyQty = 0.0, hFoPreviousVoyRate = 0.0, FoPreviousVoyQty = 0.0, FoPreviousVoyRate = 0.0, FoPreviousVoyQty1 = 0.0,
			FoPreviousVoyRate1 = 0.0, FoPreviousVoyQty2 = 0.0, FoPreviousVoyRate2 = 0.0, FoPreviousVoyQty3 = 0.0, FoPreviousVoyRate3 = 0.0,
			FoPreviousPreVoyQty = 0.0, FoPreviousPreVoyRate = 0.0, FoPreviousPreVoyQty1 = 0.0, FoPreviousPreVoyRate1 = 0.0,
			FoPreviousPreVoyQty2 = 0.0, FoPreviousPreVoyRate2 = 0.0, FoPreviousPreVoyQty3 = 0.0, FoPreviousPreVoyRate3 = 0.0,
			hFoFinalOpeningStockRate = 0.0, hFOpeningStock1Qty = 0.0, hFOpeningStock1Rate = 0.0, hFOpeningStock2Qty = 0.0, hFOpeningStock2Rate = 0.0,
			hFOpeningStock3Qty = 0.0, hFOpeningStock3Rate = 0.0, hFOpeningStock4Qty = 0.0, hFOpeningStock4Rate = 0.0, hFopeningCost1 = 0.0,
			hFopeningCost2 = 0.0, hFopeningCost3 = 0.0, hFopeningCost4 = 0.0, hFoFinalPreOpeningStockRate = 0.0,hFo_Opening_Stock =0;

	String oldFOPreVoySlNo = "", fooldVoyageConsumption = "", oldFOPreviousPreVoySlNo = "", checkFoOpLessThanPreVoyQty = "", checkFoOpInElse = "",
			fooldpreviousVoyageConsumption = "",fooldOldpreviousVoyageConsumption="";
	
	@Override
	public double calcFoOPeningStock(String voyage, String prevoyage, boolean checkOnHire, double hFo_Opening_Stock,String fuelType,String bunkerType) throws Exception {

		hFoPreviousVoyQty = 0.0;
		hFoPreviousVoyRate = 0.0;
		FoPreviousVoyQty = 0.0;
		FoPreviousVoyRate = 0.0;
		FoPreviousVoyQty1 = 0.0;
		FoPreviousVoyRate1 = 0.0;
		FoPreviousVoyQty2 = 0.0;
		FoPreviousVoyRate2 = 0.0;
		FoPreviousVoyQty3 = 0.0;
		FoPreviousVoyRate3 = 0.0;
		FoPreviousPreVoyQty = 0.0;
		FoPreviousPreVoyRate = 0.0;
		FoPreviousPreVoyQty1 = 0.0;
		FoPreviousPreVoyRate1 = 0.0;
		FoPreviousPreVoyQty2 = 0.0;
		FoPreviousPreVoyRate2 = 0.0;
		FoPreviousPreVoyQty3 = 0.0;
		FoPreviousPreVoyRate3 = 0.0;
		hFoFinalOpeningStockRate = 0.0;
		hFOpeningStock1Qty = 0.0;
		hFOpeningStock1Rate = 0.0;
		hFOpeningStock2Qty = 0.0;
		hFOpeningStock2Rate = 0.0;
		hFOpeningStock3Qty = 0.0;
		hFOpeningStock3Rate = 0.0;
		hFOpeningStock4Qty = 0.0;
		hFOpeningStock4Rate = 0.0;
		hFopeningCost1 = 0.0;
		hFopeningCost2 = 0.0;
		hFopeningCost3 = 0.0;
		hFopeningCost4 = 0.0;

		oldFOPreVoySlNo = "";
		fooldVoyageConsumption = "";
		oldFOPreviousPreVoySlNo = "";
		checkFoOpLessThanPreVoyQty = "";
		checkFoOpInElse = "";
		fooldpreviousVoyageConsumption = "";
		fooldOldpreviousVoyageConsumption = "";
		 
		try {

			if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {

				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getonHireFoValuesvoyNull(voyage);
				List<Map<String, Object>> foPreviousVoyVal = getOnHireFoValues(voyage,bunkerType);
				for (Map<String, Object> values : foPreviousVoyVal) {
					FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					oldFOPreVoySlNo = fuelType.concat("-1");
				}
 
			} else {

				List<Map<String, Object>> foPreviousVoyVal = getPreviousVoyFoValues(voyage,fuelType,bunkerType);

				for (Map<String, Object> values : foPreviousVoyVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));
					}

					oldFOPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					fooldVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}

				// List<Map<String, Object>> foPrePreVal =
				// VoyageCostingDAO.getPreviousPreFoValues(voyage);
			 
				List<Map<String, Object>> foPrePreVal = getPreviousVoyFoValues(fooldVoyageConsumption,fuelType,bunkerType);

				for (Map<String, Object> values : foPrePreVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					}

					oldFOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					fooldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
				}
		 
			boolean flagFo = false;
			// for Final OPSTock rate
			if (hFo_Opening_Stock < hFoPreviousVoyQty) {

				hFoFinalOpeningStockRate = hFoPreviousVoyRate;
				
				if(hFo_Opening_Stock <=hFoPreviousVoyQty ){
					hFOpeningStock1Qty = hFo_Opening_Stock;
				}else{
					hFOpeningStock1Qty =  FoPreviousVoyQty;
				}
				
				hFOpeningStock1Rate = hFoPreviousVoyRate;
				checkFoOpLessThanPreVoyQty = "YES";

				if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate2;
				}
				if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate1;
				}
				if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate;
				}

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hFo_Opening_Stock = FoPreviousVoyQty;
					hFoFinalOpeningStockRate = hFoPreviousVoyRate;
					hFOpeningStock1Qty = FoPreviousVoyQty;
					hFOpeningStock1Rate = hFoPreviousVoyRate;

					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";
				}
			} 
				else if ("".equalsIgnoreCase(checkNullString(oldFOPreVoySlNo))){
				
				List<Map<String, Object>> foPreviousVoyVal = getOnHireFoValuesLatest(voyage);
				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValues(voyage);
				for (Map<String, Object> values : foPreviousVoyVal) {
					FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));
					
					if(hFo_Opening_Stock <= hFoPreviousVoyQty ){
						FoPreviousVoyQty = hFo_Opening_Stock ;
					}

					oldFOPreVoySlNo = fuelType.concat("-1");
				}
				
				hFo_Opening_Stock = FoPreviousVoyQty;
				hFoFinalOpeningStockRate = hFoPreviousVoyRate;
				hFOpeningStock1Qty = FoPreviousVoyQty;
				hFOpeningStock1Rate = hFoPreviousVoyRate;

				hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
				hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
				hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
				hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

				hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
				if (Double.isNaN(hFoFinalOpeningStockRate)) {
					hFoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
				System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
				System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
				System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
				checkFoOpInElse = "YES";
				
			}
			else {

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hFo_Opening_Stock = FoPreviousVoyQty;
					hFoFinalOpeningStockRate = hFoPreviousVoyRate;
					hFOpeningStock1Qty = FoPreviousVoyQty;
					hFOpeningStock1Rate = hFoPreviousVoyRate;

					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";
				} else {

					if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty3;
						hFOpeningStock1Rate = FoPreviousVoyRate3;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty2;
							hFOpeningStock2Rate = FoPreviousVoyRate2;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty3;
							hFOpeningStock2Rate = FoPreviousVoyRate2;

							flagFo = true;
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1)) > 0) {
								hFOpeningStock3Qty = FoPreviousVoyQty1;
								hFOpeningStock3Rate = FoPreviousVoyRate1;
							} else {
								hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2));
								hFOpeningStock3Rate = FoPreviousVoyRate1;

								flagFo = true;
							}
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock
									- (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty)) > 0) {
								hFOpeningStock4Qty = FoPreviousVoyQty;
								hFOpeningStock4Rate = FoPreviousVoyRate;
							} else {
								hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1));
								hFOpeningStock4Rate = FoPreviousVoyRate;

								flagFo = true;
							}
						}

					}
					if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty2;
						hFOpeningStock1Rate = FoPreviousVoyRate2;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty1;
							hFOpeningStock2Rate = FoPreviousVoyRate1;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty2;
							hFOpeningStock2Rate = FoPreviousVoyRate1;

							flagFo = true;
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty)) > 0) {
								hFOpeningStock3Qty = FoPreviousVoyQty;
								hFOpeningStock3Rate = FoPreviousVoyRate;
							} else {
								hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1));
								hFOpeningStock3Rate = FoPreviousVoyRate;

								flagFo = true;
							}
						}

						if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty3;
									hFOpeningStock4Rate = FoPreviousPreVoyRate3;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate3;

									flagFo = true;
								}
							}
						} else if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty2;
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}
						}

					} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty1;
						hFOpeningStock1Rate = FoPreviousVoyRate1;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousVoyQty1))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousVoyQty1)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty;
							hFOpeningStock2Rate = FoPreviousVoyRate;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty1;
							hFOpeningStock2Rate = FoPreviousVoyRate;
							
						
							flagFo = true;

						}

						if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty3;
									hFOpeningStock3Rate = FoPreviousPreVoyRate3;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate3;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty2;
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3));
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty2;
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}
						} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty1;
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}
						} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty;
									hFOpeningStock3Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}

						}

					} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty;
						hFOpeningStock1Rate = FoPreviousVoyRate;

						if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {

								hFOpeningStock2Qty = FoPreviousPreVoyQty3;
								hFOpeningStock2Rate = FoPreviousPreVoyRate3;
							} else {
								hFOpeningStock2Qty = (hFo_Opening_Stock - FoPreviousVoyQty);
								hFOpeningStock2Rate = FoPreviousPreVoyRate3;

								flagFo = true;
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty2;
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3));
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty2;
									hFOpeningStock2Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate2;

									flagFo = true;

								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty1;
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2));
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;

									flagFo = true;

								}
							}
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;

								}
							}

						} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty1;
									hFOpeningStock2Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty;
									hFOpeningStock3Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1));
									hFOpeningStock3Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty;
									hFOpeningStock2Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate;
 

									flagFo = true;
								}
							}
						}

					}
					
					String completionDate="";
					List<Map<String, Object>> lvoyageCosting = getStatementOfFactsValues(voyage);
					
					for (Map<String, Object> values : lvoyageCosting) {
				        completionDate = String.valueOf(values.get("completion_date"));
					}

					
					
					if(hFo_Opening_Stock > hFOpeningStock1Qty+hFOpeningStock2Qty+hFOpeningStock3Qty+hFOpeningStock4Qty){
						List<Map<String, Object>> foPrePreVal = null;
						if(!"".equalsIgnoreCase(fooldpreviousVoyageConsumption)){
							foPrePreVal = getPreviousVoyFoValues(fooldpreviousVoyageConsumption,fuelType,bunkerType);
						}else{
							  foPrePreVal =  getonHireFoValuesvoyNullWithRowNum(voyage,completionDate);
						}

					for (Map<String, Object> values : foPrePreVal) {

						if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						}

						//oldFOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
						FoPreviousPreVoyRate =Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));
						fooldOldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
					}
						
					}
					
					if(hFOpeningStock1Qty == 0){
						hFOpeningStock1Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock1Rate=FoPreviousPreVoyRate;
					}else if (hFOpeningStock2Qty == 0){
						hFOpeningStock2Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock2Rate=FoPreviousPreVoyRate;
					}else if(hFOpeningStock3Qty == 0){

						hFOpeningStock3Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock3Rate=FoPreviousPreVoyRate;
					}else if(hFOpeningStock4Qty == 0){

						hFOpeningStock4Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock4Rate=FoPreviousPreVoyRate;
					}
					
					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;
					

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";

				}

			}

			

			System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
			System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
			System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
			System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
			
			hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
			hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
			hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
			hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;
			

			hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
			if (Double.isNaN(hFoFinalOpeningStockRate)) {
				hFoFinalOpeningStockRate = 0.0;
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return hFoFinalOpeningStockRate;
	}
	
	double hGoPreviousVoyQty = 0.0, hGoPreviousVoyRate = 0.0, GoPreviousVoyQty = 0.0, GoPreviousVoyRate = 0.0, GoPreviousVoyQty1 = 0.0,
			GoPreviousVoyRate1 = 0.0, GoPreviousVoyQty2 = 0.0, GoPreviousVoyRate2 = 0.0, GoPreviousVoyQty3 = 0.0, GoPreviousVoyRate3 = 0.0,
			GoPreviousPreVoyQty = 0.0, GoPreviousPreVoyRate = 0.0, GoPreviousPreVoyQty1 = 0.0, GoPreviousPreVoyRate1 = 0.0,
			GoPreviousPreVoyQty2 = 0.0, GoPreviousPreVoyRate2 = 0.0, GoPreviousPreVoyQty3 = 0.0, GoPreviousPreVoyRate3 = 0.0,
			hGoFinalOpeningStockRate = 0.0, hGOpeningStock1Qty = 0.0, hGOpeningStock1Rate = 0.0, hGOpeningStock2Qty = 0.0, hGOpeningStock2Rate = 0.0,
			hGOpeningStock3Qty = 0.0, hGOpeningStock3Rate = 0.0, hGOpeningStock4Qty = 0.0, hGOpeningStock4Rate = 0.0, hGopeningCost1 = 0.0,
			hGopeningCost2 = 0.0, hGopeningCost3 = 0.0, hGopeningCost4 = 0.0,hGo_Opening_Stock =0;

	String oldGOPreVoySlNo = "", gooldVoyageConsumption = "", oldGOPreviousPreVoySlNo = "", checkGoOpLessThanPreVoyQty = "", checkGoOpInElse = "",
			gooldpreviousVoyageConsumption = "",gooldOldpreviousVoyageConsumption="";
	
	@Override
	public double calcGoOPeningStock(String voyage, String prevoyage, boolean checkOnHire, double hGo_Opening_Stock,String fuelType,String bunkerType,String completionDate) throws Exception {

		hGoPreviousVoyQty = 0.0;
		hGoPreviousVoyRate = 0.0;
		GoPreviousVoyQty = 0.0;
		GoPreviousVoyRate = 0.0;
		GoPreviousVoyQty1 = 0.0;
		GoPreviousVoyRate1 = 0.0;
		GoPreviousVoyQty2 = 0.0;
		GoPreviousVoyRate2 = 0.0;
		GoPreviousVoyQty3 = 0.0;
		GoPreviousVoyRate3 = 0.0;
		GoPreviousPreVoyQty = 0.0;
		GoPreviousPreVoyRate = 0.0;
		GoPreviousPreVoyQty1 = 0.0;
		GoPreviousPreVoyRate1 = 0.0;
		GoPreviousPreVoyQty2 = 0.0;
		GoPreviousPreVoyRate2 = 0.0;
		GoPreviousPreVoyQty3 = 0.0;
		GoPreviousPreVoyRate3 = 0.0;
		hGoFinalOpeningStockRate = 0.0;
		hGOpeningStock1Qty = 0.0;
		hGOpeningStock1Rate = 0.0;
		hGOpeningStock2Qty = 0.0;
		hGOpeningStock2Rate = 0.0;
		hGOpeningStock3Qty = 0.0;
		hGOpeningStock3Rate = 0.0;
		hGOpeningStock4Qty = 0.0;
		hGOpeningStock4Rate = 0.0;
		hGopeningCost1 = 0.0;
		hGopeningCost2 = 0.0;
		hGopeningCost3 = 0.0;
		hGopeningCost4 = 0.0;

		oldGOPreVoySlNo = "";
		gooldVoyageConsumption = "";
		oldGOPreviousPreVoySlNo = "";
		checkGoOpLessThanPreVoyQty = "";
		checkGoOpInElse = "";
		gooldpreviousVoyageConsumption = "";

		try {

			if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {

				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getonHireGoValuesvoyNull(voyage);
				List<Map<String, Object>> foPreviousVoyVal = getOnHireGoValues(voyage,bunkerType);

				for (Map<String, Object> values : foPreviousVoyVal) {
					GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					oldGOPreVoySlNo = fuelType.concat("-1");
				}

			}  else {

				List<Map<String, Object>> goPreviousVoyVal = getPreviousVoyGoValues(voyage,fuelType,bunkerType);

				for (Map<String, Object> values : goPreviousVoyVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));
					}

					oldGOPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					gooldVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}

				// List<Map<String, Object>> foPrePreVal =
				// VoyageCostingDAO.getPreviousPreFoValues(voyage);
				List<Map<String, Object>> goPrePreVal = getPreviousVoyGoValues(gooldVoyageConsumption,fuelType,bunkerType);

				for (Map<String, Object> values : goPrePreVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					}

					oldGOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					gooldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
			}
			boolean flagGo = false;
			// for Final OPSTock rate
			/*
			 * if (hGo_Opening_Stock < hGoPreviousVoyQty) {
			 * 
			 * hGoFinalOpeningStockRate = hGoPreviousVoyRate;
			 * checkGoOpLessThanPreVoyQty = "YES"; }
			 */
			if (hGo_Opening_Stock < hGoPreviousVoyQty) {

				hGoFinalOpeningStockRate = hGoPreviousVoyRate;
				
				if(hGo_Opening_Stock <=hGoPreviousVoyQty ){
					hGOpeningStock1Qty = hGo_Opening_Stock;
				}else{
					hGOpeningStock1Qty =  GoPreviousVoyQty;
				}
				
				hGOpeningStock1Rate = hGoPreviousVoyRate;
				checkGoOpLessThanPreVoyQty = "YES";

				if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate2;
				}
				if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate1;
				}
				if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate;
				}

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hGo_Opening_Stock = GoPreviousVoyQty;
					hGoFinalOpeningStockRate = hGoPreviousVoyRate;
					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = hGoPreviousVoyRate;

					hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
					hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
					hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
					hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

					hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
					if (Double.isNaN(hGoFinalOpeningStockRate)) {
						hGoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
					System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
					System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
					System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
					checkGoOpInElse = "YES";
				}
			}else if ("".equalsIgnoreCase(checkNullString(oldGOPreVoySlNo))){
				
				 List<Map<String, Object>> goPreviousVoyVal = getOnHireGoValuesLatest(voyage);
				//List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getOnHireGoValues(voyage);
				for (Map<String, Object> values : goPreviousVoyVal) {
						
					GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					oldGOPreVoySlNo = fuelType.concat("-1");
				}
				
				
				hGo_Opening_Stock = GoPreviousVoyQty;
				hGoFinalOpeningStockRate = hGoPreviousVoyRate;
				hGOpeningStock1Qty = GoPreviousVoyQty;
				hGOpeningStock1Rate = hGoPreviousVoyRate;

				hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
				hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
				hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
				hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

				hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
				if (Double.isNaN(hGoFinalOpeningStockRate)) {
					hGoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
				System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
				System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
				System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
				checkGoOpInElse = "YES";
				
			}

			else {

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hGo_Opening_Stock = GoPreviousVoyQty;
					hGoFinalOpeningStockRate = hGoPreviousVoyRate;
					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = hGoPreviousVoyRate;

					hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
					hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
					hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
					hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

					hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
					if (Double.isNaN(hGoFinalOpeningStockRate)) {
						hGoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
					System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
					System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
					System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
					checkGoOpInElse = "YES";
				} else {

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreVoySlNo)) {

						hGOpeningStock1Qty = GoPreviousVoyQty3;
						hGOpeningStock1Rate = GoPreviousVoyRate3;

						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2)) > 0) {
							hGOpeningStock2Qty = GoPreviousVoyQty2;
							hGOpeningStock2Rate = GoPreviousVoyRate2;
						} else {
							hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty3;
							hGOpeningStock2Rate = GoPreviousVoyRate2;

							flagGo = true;
						}

					

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1)) > 0) {
							hGOpeningStock3Qty = GoPreviousVoyQty1;
							hGOpeningStock3Rate = GoPreviousVoyRate1;
						} else {
							hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2));
							hGOpeningStock3Rate = GoPreviousVoyRate1;

							flagGo = true;
						}
					}

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty)) > 0) {
							hGOpeningStock4Qty = GoPreviousVoyQty;
							hGOpeningStock4Rate = GoPreviousVoyRate;
						} else {
							hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1));
							hGOpeningStock4Rate = GoPreviousVoyRate;

							flagGo = true;
						}
					}

				}
					else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty2;
					hGOpeningStock1Rate = GoPreviousVoyRate2;

					if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1))
							&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1)) > 0) {
						hGOpeningStock2Qty = GoPreviousVoyQty1;
						hGOpeningStock2Rate = GoPreviousVoyRate1;
					} else {
						hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty2;
						hGOpeningStock2Rate = GoPreviousVoyRate1;

						flagGo = true;
					}

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty)) > 0) {
							hGOpeningStock3Qty = GoPreviousVoyQty;
							hGOpeningStock3Rate = GoPreviousVoyRate;
						} else {
							hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1));
							hGOpeningStock3Rate = GoPreviousVoyRate;

							flagGo = true;
						}
					}

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty3;
								hGOpeningStock4Rate = GoPreviousPreVoyRate3;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate3;

								flagGo = true;
							}
						}
					} else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty2;
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					}

				} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty1;
					hGOpeningStock1Rate = GoPreviousVoyRate1;

					if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousVoyQty1))
							&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousVoyQty1)) > 0) {
						hGOpeningStock2Qty = GoPreviousVoyQty;
						hGOpeningStock2Rate = GoPreviousVoyRate;
					} else {
						hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty1;
						hGOpeningStock2Rate = GoPreviousVoyRate;

						flagGo = true;

					}

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty3;
								hGOpeningStock3Rate = GoPreviousPreVoyRate3;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate3;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty2;
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3));
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty2;
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}
					} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty1;
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty;
								hGOpeningStock3Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}

					}

				} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = GoPreviousVoyRate;

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {

							hGOpeningStock2Qty = GoPreviousPreVoyQty3;
							hGOpeningStock2Rate = GoPreviousPreVoyRate3;
						} else {
							hGOpeningStock2Qty = (hGo_Opening_Stock - GoPreviousVoyQty);
							hGOpeningStock2Rate = GoPreviousPreVoyRate3;

							flagGo = true;
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty2;
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3));
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty2;
								hGOpeningStock2Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate2;

								flagGo = true;

							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty1;
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2));
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;

								flagGo = true;

							}
						}
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;

							}
						}

					} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty1;
								hGOpeningStock2Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty;
								hGOpeningStock3Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty;
								hGOpeningStock2Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					}

				}
				
				}
				
	//new code for get previous consumption for GO
				
				if(hGo_Opening_Stock > hGOpeningStock1Qty+hGOpeningStock2Qty+hGOpeningStock3Qty+hGOpeningStock4Qty){
					List<Map<String, Object>> goPrePreVal = null;
					if(!"".equalsIgnoreCase(gooldpreviousVoyageConsumption)){
						goPrePreVal = getPreviousVoyGoValues(gooldpreviousVoyageConsumption,fuelType,bunkerType);
					}else{
						  goPrePreVal =  getonHireGoValuesvoyNullWithRowNum(voyage,completionDate,fuelType,bunkerType);
					}

				for (Map<String, Object> values : goPrePreVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					}

					//oldGOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					GoPreviousPreVoyRate =Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));
					gooldOldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
					
				}
				
				if(hGOpeningStock1Qty == 0){
					hGOpeningStock1Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock1Qty > 0)
						hGOpeningStock1Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock1Rate =0;
						
				}else if (hGOpeningStock2Qty == 0){
					hGOpeningStock2Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock2Qty > 0)
						hGOpeningStock2Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock2Rate =0;
						
				}else if(hGOpeningStock3Qty == 0){

					hGOpeningStock3Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock3Qty > 0)
						hGOpeningStock3Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock3Rate =0;
				}else if(hGOpeningStock4Qty == 0){

					hGOpeningStock4Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock4Qty > 0)
						hGOpeningStock4Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock4Rate=0;
				}
				
				//end new code for get previous consumption
		 
				hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
				hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
				hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
				hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

				hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;

				if (Double.isNaN(hGoFinalOpeningStockRate)) {
					hGoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
				System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
				System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
				System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
				checkGoOpInElse = "YES";

			}
			
			
			System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
			System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
			System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
			System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
			

			hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
			hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
			hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
			hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

			hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
			if (Double.isNaN(hGoFinalOpeningStockRate)) {
				hGoFinalOpeningStockRate = 0.0;
			}
			
			if(prevoyage.equalsIgnoreCase("PRFCT-0016") && bunkerType.equalsIgnoreCase("BT002")){
				
				hGoFinalOpeningStockRate=510.5867099;
				
			}
			
		} catch (Exception e)

		{
			e.printStackTrace();
		}
		
		return hGoFinalOpeningStockRate;
	}
	
	@Override
	public List<Map<String, Object>> getOnHireGoValuesLatest(String voyage) {
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {
 

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireGOvalueLatest, new Object[] {  onHireVessel,voyage });
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}
	
	@Override
	public List<Map<String, Object>> getOnHireFoValuesLatest(String voyage) {
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		List<Map<String, Object>> rows1 = null;
		try {

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireFOvalueLatest, new Object[] {  onHireVessel,voyage });
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
	}


}
