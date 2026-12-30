package com.feedertech.operation.report.voyageCostingOptimized;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;

@Repository
public class VoyageCostingDAOImplOptmzd implements VoyageCostingDAOOptmzd {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageCostingDAOImpl.class);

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
	public List<VoyageCostingOptmzd> excelExport(String voyage) throws CustomException {
		try {
			List<VoyageCostingOptmzd> lVoyageCosting = jdbcTemplate.query(VoyageCostingQueryUtilOptmzd.sGetPortCostingValues, new Object[] { voyage },
					new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));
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
			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetStatementOfFactsValues, new Object[] { voyage });
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetStatementOfFactsValues_new, new Object[] { voyage, voyage });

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
			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getVoyageWiseCost_Proforma, new Object[] {voyage });
			/*rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getVoyageWiseCost_Proforma_NEW, new Object[] { voyage, voyage, voyage });*/
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getVoyageWiseCost_Proforma_NEW, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetRVDaysValues, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getoffhireDaysForCellComments, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetCharterOperationalValues, new Object[] { voyage });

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
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetCharterOperationalValues, new Object[] { voyage,type });
			 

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
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetCharterOperationalValuesProforma, new Object[] { voyage,type });
		 
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterOperationalValuesProform", e);
		}
		return lvoyageCosting;
	}

	@Override
	public List<Map<String, Object>> getInsuranceBreakup(String voyage, String type) {
		List<Map<String, Object>> breakup = null;
		try {
			breakup = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetInsuranceBreakup, new Object[] { voyage, type });
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return breakup;
	}

	@Override
	public List getbunkerCostStockValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetbunkerCostStockValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getbunkerCostStockValues", e);
		}
		return rows;
	}

	@Override
	public List getPortPerformanceCostValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			
			System.out.println("####NEW LOGIC Started####");
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query); 
			
			int  checkPortPerfVoyageCnt=0;

			List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.checkCountPortPerf, new Object[] { voyage });
			for (Map row1 : rows1) {
				checkPortPerfVoyageCnt = Integer.parseInt(String.valueOf(row1.get("cnt")));
			}

			if (checkPortPerfVoyageCnt > 0) {
				String deleteVoyage = " delete from voyage_details_port_performance where voyage_id= '"+voyage+"'";
				jdbcTemplate.update(deleteVoyage);
			} 
			
			String query1 = " set datestyle to DMY" ;
			jdbcTemplate.execute(query1); 
			
			
	int offHireCnt = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.CHK_OFF_HIRE, new Object[] { voyage , voyage }, Integer.class);
	
	if(voyage.equalsIgnoreCase("PEARL-0001")){
		
		offHireCnt=0;
	}
			
	List<VoyageCostingOptmzd> voyageCostingbean = new ArrayList<>();
	
	String query2 = " set datestyle to DMY" ;
	jdbcTemplate.execute(query2);
	
	if(offHireCnt == 0){

	/*voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.sgetPortPerformanceNCost, new Object[] { voyage,voyage,voyage },
			new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));*/
	voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.sgetPortPerformanceNCost, new Object[] { voyage },
				new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));
	}else{
		
	 /*voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.sgetPortPerformanceNCostOFH, new Object[] {voyage,voyage,voyage,voyage  },
				new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));*/
	voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.sgetPortPerformanceNCostOFH, new Object[] { voyage },
				new BeanPropertyRowMapper<>(VoyageCostingOptmzd.class));
	}
	
	int i=0;
	
	for(VoyageCostingOptmzd obj:voyageCostingbean){
		
	i =jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.SAVE_PORT_PERFORMANCE,
			new Object[] { 
                    obj.getVoyage_id(), obj.getFrom_port_id(), obj.getVessel_arrived_harbour(), obj.getBerthed(), obj.getVessel_sailed(),
                    obj.getUnberthed(), obj.getPob(), obj.getBerth_no(), obj.getPort_stay(), obj.getPort_dues(), obj.getAgency_charges(),
                    obj.getMis_cost(), obj.getTotal1(), obj.getTotal_moves(), obj.getPort_sequence(), obj.getHours(), obj.getNo_of_cranes(),
                    obj.getLoading_moves(), obj.getAgency_tariff(), obj.getPort_tariff(), obj.getThc_status(), obj.getThccost(), obj.getTsthc(),
                    obj.getIpastevedoringcos(), obj.getLo_total_moves(), obj.getLo_total_teus(),
                    obj.getVessel_pilot_station(), obj.getAnchored(), obj.getAnchored_away(), obj.getPilot_away(), obj.getEtd(),
                    obj.getCommenced_discharge(), obj.getCompleted_discharge(), obj.getCommenced_loading(), obj.getCompleted_loading(),
                    obj.getEta_next_port(), obj.getContacted_pilot_for_sail(), obj.getPob_for_sailing()
                });
	
//			new Object[] { obj.getVoyage_id(),obj.getFrom_port_id(),obj.getVessel_arrived_harbour(),obj.getBerthed(),obj.getVessel_sailed(),
//					obj.getUnberthed(),obj.getPob(),obj.getBerth_no(),obj.getPort_stay(),obj.getPort_dues(),obj.getAgency_charges(),
//					obj.getMis_cost(),obj.getTotal1(),obj.getTotal_moves(),obj.getPort_sequence(),obj.getHours(),obj.getNo_of_cranes(),
//					obj.getLoading_moves(),obj.getAgency_tariff(),obj.getPort_tariff(),obj.getThc_status(),obj.getThccost(),obj.getTsthc(),
//					obj.getIpastevedoringcos(), obj.getLo_total_moves(),obj.getLo_total_teus() });
	}

	if(i>0)
	    rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_PORT_PERFORMANCE_STORED_VALUE, new Object[] { voyage });
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortPerformanceCostValues", e);
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List getTeusMtyLadenVal(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetTeusMtyLadenVal, new Object[] { voyage });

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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetVesseSailedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetVesseBerthedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetVesseArrivedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPobDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetVesseUnBerthedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoy, new Object[] { voyage });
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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetVesselUtilizationValues, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetremarks, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getremarks", e);
		}
		return rows;
	}

	@Override
	public List getPortCostingVal(String voyage) {
		List<Map<String, Object>> rows = null;
		VoyageCostingOptmzd Bean = new VoyageCostingOptmzd();
		try {
			/*if(!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(Bean.getPort()))){*/
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPortCostingVal, new Object[] { voyage });
			/*}else{
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPortCostingValPSA, new Object[] { voyage });
			}*/
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPortCostingVal", e);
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
			
		int supplyCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyFoValuesaseCount, new Object[] { fueltype,fueltype,voyage,bunkerType }, Integer.class);
			
		List<String> DateReverseQuantitiesList = new ArrayList<>();
		//MOHAMED ADDED DateReverseQuantitiesList 
		DateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_VOYAGE_LIST_FOR_QUANTITY_DATE_DESC, String.class);

		if (DateReverseQuantitiesList.contains(voyage)) {
			//Without addeding order_no
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyFoValuesdesc, new Object[] { fueltype, fueltype, voyage, bunkerType });
		} else if (supplyCount > 1) {
			//Without addeding order_no
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyFoValuesPurRefAsc, new Object[] { fueltype,fueltype,voyage,bunkerType  });
		} else {
			//With addeding order_no
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyFoValuesasc, new Object[] { fueltype, fueltype, voyage, bunkerType });
		}
			

	   double foSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.sgetFoPreVoysum, new Object[] { voyage,bunkerType }, Double.class);
	   System.out.println("voyage fo before for:" + voyage);
	   String voy = voyage;
	   if (!"".equalsIgnoreCase(voy)) {
	    if (rows.size() == 0 || foSum == 0.0) {

	     for (int i = 0; i < 70; i++) {
	      List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyage, new Object[] { voy });

	      for (Map row : rows1) {
	       voy = String.valueOf(row.get("PRE_VOYAGE"));
	      }

	      System.out.println("voyage fo for:" + voy);
	      if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
	    	  DateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_VOYAGE_LIST_FOR_QUANTITY_DATE_DESC, String.class);

				if (DateReverseQuantitiesList.contains(voyage)) {
					// Without addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyFoValuesdesc, new Object[] { fueltype, fueltype, voy, bunkerType });
				} else if (supplyCount > 1) {
					//Without addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyFoValuesPurRefAsc, new Object[] { fueltype,fueltype,voy,bunkerType  });
				}  else {
					// With addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyFoValuesasc, new Object[] { fueltype, fueltype, voy, bunkerType });
				}

	       foSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.sgetFoPreVoysum, new Object[] { voy,bunkerType }, Double.class);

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
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voyage,bunkerType });

			double goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.sgetGoPreVoySum, new Object[] { voyage,bunkerType }, Double.class);
			String voy = voyage;
			if (!"".equalsIgnoreCase(voy)) {
				if (rows.size() == 0 || goSum == 0.0) {
					
					// ADDED BY SUNDAR FOR LAST 85 PREVIOUS PICKING FOR KTM VOYAGE ONLY (GO(LS) RATE NOT REFLECTING IN RVC)
					
					if(voyage.startsWith("KTM")) {
						
						for (int i = 0; i < 85; i++) {

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyage, new Object[] { voy });

							for (Map row : rows1) {
								voy = String.valueOf(row.get("PRE_VOYAGE"));
							}

							System.out.println("voyage fo for:" + voy);
							if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
								rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voy,bunkerType });

								goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.sgetGoPreVoySum, new Object[] { voy,bunkerType }, Double.class);
							} else if ("".equalsIgnoreCase(convertNullString(voy))) {
								i = 85;
							}
							if (rows.size() != 0 && goSum != 0.0) {
								i = 85;
							}

						}
						
					} else {
						
						for (int i = 0; i < 70; i++) {

							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyage, new Object[] { voy });

							for (Map row : rows1) {
								voy = String.valueOf(row.get("PRE_VOYAGE"));
							}

							System.out.println("voyage fo for:" + voy);
							if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
								rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voy,bunkerType });

								goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.sgetGoPreVoySum, new Object[] { voy,bunkerType }, Double.class);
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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerCalacOPFoStock, new Object[] { PreviousPrePrevoyage,PreviousPrevoyage, preVoyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerCalacOPFoVlsStock, new Object[] { PreviousPrePrevoyage,PreviousPrevoyage, preVoyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerCalacOPGoStock, new Object[] { PreviousPrevoyage, preVoyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerCalcfoSupplied, new Object[] { fueltype,voyage,bunkerType });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerCalcgoSupplied, new Object[] { fueltype,voyage,bunkerType });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerfoSuppliedConsum, new Object[] {fueltype, voyage,bunkerType });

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

			suppliedDateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_VOYAGE_LIST_FOR_SUPPLIED_QUANTITY_DATE_DESC, String.class);
			
			int supplyCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_SUPPLY_COUNT_GO_LS, new Object[] { voyage, bunkerType }, Integer.class);

			if (suppliedDateReverseQuantitiesList.contains(voyage)) {
				
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkergoSuppliedConsumAsc, new Object[] { fueltype, voyage,bunkerType });
				
			}else if (supplyCount > 1) {

				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkergoSuppliedConsumPurRefAsc, new Object[] { fueltype, voyage, bunkerType });

			} else {
				
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkergoSuppliedConsum, new Object[] { fueltype, voyage,bunkerType });
				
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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.singleInvoiceRevenueDetails, new Object[] { voyage });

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
			
			int offHireCnt = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.CHK_OFF_HIRE, new Object[] { voyage , voyage }, Integer.class);
			
			if(offHireCnt == 0)
//				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.TS_THC_COST, new Object[] { voyage,voyage});
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.TS_THC_COST, new Object[] { voyage });
			else
//				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.OFH_TS_THC, new Object[] { voyage,voyage});
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.OFH_TS_THC, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.generalInvoiceRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.phcInvoiceRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.cnRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.dnRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.jvRevenueDetails, new Object[] { voyage });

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
//			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmt, new Object[] { voyage,voyage });
//			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmt_NEW, new Object[] { voyage,voyage,voyage,voyage });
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
//			//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmtForCellCommentsCHJV, new Object[] { voyage });
//			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmtForCellCommentsCHJV_NEW, new Object[] { voyage });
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
				//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmt_NEW, new Object[] { voyage, voyage, voyage, voyage });
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmt_NEW_Operations, new Object[] { voyage, voyage, voyage, voyage });
			} else if (refId.equalsIgnoreCase("RVCOper")) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmt_NEW_Operations, new Object[] { voyage, voyage, voyage, voyage });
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
				//rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmtForCellCommentsCHJV_NEW, new Object[] { voyage });
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmtForCellCommentsCHJV_NEW_Operations, new Object[] { voyage });
			} else if (refId.equalsIgnoreCase("RVCOper")) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterAmtForCellCommentsCHJV_NEW_Operations, new Object[] { voyage });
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
			
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.CheckvoyageInoffhire, new Object[] {  voyage });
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
//			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterdiffDate, new Object[] { voyage, voyage });
//
//			for (Map row : rows) {
//
//				if (Double.parseDouble(String.valueOf(row.get("noOfDaysdiff"))) >= 1.0) {
//
//					onhire = true;
//				}
//			}
		
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.CheckVslOPtrForOnhire, new Object[] { voyage, voyage });
				for (Map row : rows1) {
					if (Integer.parseInt(String.valueOf(row.get("cnt")))== 0) {
						onhire = true;
					}
				}
			}
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.CheckvoyageInOnhire, new Object[] {  voyage });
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

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}
			
			if("BT001".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getonHireFOvalue, new Object[] { voyage });
			}
			else if("BT009".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getonHireFOLSvalue, new Object[] { voyage });
			}
			else if("BT011".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getonHireFOHSvalue, new Object[] { voyage });
			 }
			else if("BT012".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getonHireFOVLSvalue, new Object[] { voyage });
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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireFoValuesWithRowNum, new Object[] { onHireVessel,completionDate });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireGoValuesWithRowNum, new Object[] { onHireVessel,completionDate });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireFoValues, new Object[] { onHireVessel });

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
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireFoValuesWithRowNum, new Object[] { onHireVessel,completionDate });
			}
			else if("BT009".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireFoValuesWithRowNumLS, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			}
			else if("BT011".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireFoValuesWithRowNumHS, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			 }
			else if("BT012".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireFoValuesWithRowNumVLSFO, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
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
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireGoValuesWithRowNum, new Object[] { onHireVessel,completionDate });
			}
			else if("BT010".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sGetOnHireGoValuesWithRowNumLSMGO, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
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

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}
			if("BT002".equalsIgnoreCase(bunkerType)) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getonHireGOvalue, new Object[] { voyage });
			}
			else if("BT010".equalsIgnoreCase(bunkerType)) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getonHireGOLsvalue, new Object[] { voyage });
			}
		//	rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getonHireGOvalue, new Object[] { commpletionDt, commenceDt, onHireVessel });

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
			double reStowCostBudgetedTotal, double ittCostBudgetedTotal, double etsEmissionTradingSchemeTotal, double stateAgentEmptyMonitoringTotal, double reeferAllowanceCost, double tsCostPrivateVendorTotal) {

		try {
			
			int  checkVoyageCnt=0;

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.checkCount, new Object[] { voyage });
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

			revenue = jdbcTemplate.queryForObject(
					VoyageCostingQueryUtilOptmzd.revenueAmount,
					new Object[] { voyage }, Double.class);

			System.out.println("commenceDate :" + commenceDate);
			System.out.println("completionDate :" + completionDate);

			jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.insertVoyageCosting,
					vessel, voyage, hFo_Opening_Stock, hGo_Opening_Stock,
					fo_supply, go_supply, fOCONS, dOCON, hFo_Closing_Stock,
					hGo_Closing_Stock, charterHireCost, opeartionalCost,
					totFOConsumptionRate, totgOConsumptionRate, totFOVLSConsumptionRate,totgOLSConsumptionRate,maintotal,
					total, commenceDate, completionDate, revenue,
					JvCharterHire, charerHireCostPerDay, cl, awrp, ewri, kr,
					loh,Agamount,Cbamount,miscamount,FOVLSCONS,DOLSCON,bunkerFOVLSRate,bunkerFOHSRate,bunkerGORate,bunkerGOLSRate,
					ittTotal,bargingTotal,lashUnlashTotal,dardanellesTotal,portChangeChargeTotal,suezCanalTransitChargesTotal,reStowCostTotal,
					reeferCostTotal,hazardousSurchargeCostTotal,lashingUnlashingCostTotal,ittCostTotal,othersCostTotal,reStowCostBudgetedTotal,
					ittCostBudgetedTotal,etsEmissionTradingSchemeTotal,stateAgentEmptyMonitoringTotal, reeferAllowanceCost,tsCostPrivateVendorTotal);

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
				jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.insertVoyageCosting_RVC_REVIEW, vessel, voyage,commenceDate, completionDate, userDetails.getUserId() );
			} else {
				jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.insertVoyageCosting_RVC_REVIEW, vessel, voyage,commenceDate, completionDate, "M001" );
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public void insertValuesSummary(String vessel, String voyage,VoyageCostingOptmzd bean) {

		try {
			
			int  checkVoyageCnt=0;

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.checkCountSummary, new Object[] { voyage });
			for (Map row : rows) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (checkVoyageCnt > 0) {
				String deleteVoyage = " delete from voyage_costing_summary where voyage= '"+voyage+"'";
				jdbcTemplate.update(deleteVoyage);
			} 
			
			List<VoyageCostingOptmzd> summaryList = bean.getSummaryList();

			if (summaryList == null) {
			    summaryList = new ArrayList<>();
			}
		
			
			for(VoyageCostingOptmzd bean1:summaryList){
				
			jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.insertVoyageCostingsummary,voyage,bean1.getCostType(),bean1.getActual(),bean1.getProforma(),bean1.getActual()-bean1.getProforma(),bean1.getRemark());
			
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public VoyageCostingResultBeanOptmzd checkRVCReviewVoyageApproval(String voyage, String estimateParam) {
		VoyageCostingResultBeanOptmzd objVoyageCostingResultBean =new VoyageCostingResultBeanOptmzd();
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

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.checkRVCReviewVoyageApproval, new Object[] {  voyage });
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
	public VoyageCostingResultBeanOptmzd checkTdrApproved(String voyage) {
		VoyageCostingResultBeanOptmzd objVoyageCostingResultBean =new VoyageCostingResultBeanOptmzd();
		 String port="";
		try{
			
		List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.checkTdrPendingPort, new Object[] {  voyage });	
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
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_INSURANCE_DETAILS, new Object[] { voyage });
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
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.TERMINAL_STEVEDORE_CNNGB, new Object[] {  port, voyage, port, voyage, port, portSeq, voyage, port, port , voyage, port, portSeq, voyage, port, portSeq, voyage, port }, Double.class);
					
				}else{
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.TERMINAL_STEVEDORE, new Object[] { port , voyage , port , portSeq, voyage , port , portSeq,voyage , port }, Double.class);	
				}*/
				
				int count = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.TERMINAL_STEVEDORE_NEW_COUNT,
						new Object[] { voyage, port, portSeq }, Integer.class);

				if (count > 0) {
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.TERMINAL_STEVEDORE_NEW,
							new Object[] { voyage, port, portSeq }, Double.class);
				}
			}
			else if("tally".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.TALLY_NEW, new Object[] { voyage , port ,portSeq }, Double.class);	
			}
			else if("agency".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.AGENYC_CRC_NEW, new Object[] { voyage , port ,portSeq }, Double.class);	
			}
			else if("lashing".equalsIgnoreCase(cost)){
				/*int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_Galex_Cix, new Object[] {voyage},Integer.class);

				if(port.equalsIgnoreCase("KRPUS")){
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.LASHING, new Object[] { port , voyage , port ,portSeq, voyage , port ,portSeq,voyage , port }, Double.class);	
				}else{
					if(count>0){
						amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.LASHING_Galex_Cix, new Object[] { port , voyage , port ,portSeq, voyage , port ,portSeq, voyage , port,port }, Double.class);	
					}
				}*/
				
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.LASHING_GALEX_CIX_NEW, new Object[] {voyage , port ,portSeq}, Double.class);
			}
			else if("audit".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.AUDIT_COST, new Object[] {  voyage }, Double.class);	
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
			portRotation = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.get_port_rotation, new Object[] { voyage }, String.class);
		}catch(DataAccessException e){
			e.printStackTrace();
		}
		return portRotation;
	}
		
	public boolean sendMailforHODReview(VoyageCostingOptmzd bean) {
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
	public VoyageCostingOptmzd getrvcdetails(String voyage, String estimateParam) {
		VoyageCostingOptmzd bean = new VoyageCostingOptmzd();
		try {
			UserDetail userDetails = null;
			List<Map<String, Object>>  rows = null;
			if (estimateParam.equalsIgnoreCase("NO")) {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getRVCDetails, new Object[] { voyage, userDetails.getUserId() });
			} else {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getRVCDetails, new Object[] { voyage, "M001" });
			}
			for (Map row : rows) {
				bean.setRvcRegenDate(String.valueOf(row.get("cnt")));
			}
			List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getActualCompletionDate, new Object[] { voyage });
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
	public VoyageCostingOptmzd getrvcdetailsReviewed(String voyage) {
		VoyageCostingOptmzd bean = new VoyageCostingOptmzd();
		try {
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getRVCDetailsReviewed, new Object[] { voyage });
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
		polList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.getPOLList,String.class);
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
			 golsrate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.getGOLSAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return golsrate;
	}

	@Override
	public double getAVTFOLSrate(String voyage) {
		// TODO Auto-generated method stub
		double folsrate = 0;
		try{
			folsrate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.getFOLSAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return folsrate;
	}

	@Override
	public double getAVTFOrate(String voyage) {
		// TODO Auto-generated method stub
		double forate = 0;
		try{
			forate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.getFOAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return forate;
	}

	@Override
	public double getAVTGOrate(String voyage) {
		// TODO Auto-generated method stub
		double gorate = 0;
		try{
			gorate = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.getGOAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return gorate;
	}
	
	@Override
	public String getNextVoyage(String voyage) throws CustomException {
		// TODO Auto-generated method stub
		String nxtVoyage = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetNxtVoy, new Object[] { voyage });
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
			isadhoc = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.CHK_ADHOC_SERVICE, new Object[] { voyage }, Integer.class);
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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetbunkerCostStockValuesAdhoc, new Object[] { voyage });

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

			suppliedDateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_VOYAGE_LIST_FOR_SUPPLIED_QUANTITY_DATE_DESC, String.class);
			
			int supplyCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_SUPPLY_COUNT_FO_VLS, new Object[] { voyage, bunkerType }, Integer.class);

			if (suppliedDateReverseQuantitiesList.contains(voyage)) {
				
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerfoSuppliedConsumDescNdec, new Object[] { fuelType, voyage, bunkerType });
				
			} else if (supplyCount > 1) {

				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerfoSuppliedConsumPurRefAsc, new Object[] { fuelType, voyage, bunkerType });

			} else {

				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.bunkerfoSuppliedConsumDesc, new Object[] { fuelType, voyage, bunkerType });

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
			firstvoyage = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.getfirstVoyage,new Object[]{vesselCode}, String.class);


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

			miscTotal = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_MISC_COST_TOTAL, new Object[] { voyage.trim(), port.trim(), portSeq.trim() }, Double.class);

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
//	    	listbean = jdbcTemplate.query(VoyageCostingQueryUtilOptmzd.GET_INVOICE_DATA, new Object[] { voyage },
//					new BeanPropertyRowMapper<>(FrightTaxBrackupBean.class));
//
//	        resultBean.setInvoceamountList(listbean);
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	    return resultBean;
//	}


	@Override
	public VoyageCostingResultBeanOptmzd notuesinvoice(String voyage) {
	    VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();
	    List<FrightTaxBrackupBean> listbean = new ArrayList<>();
	    try {
	    	jdbcTemplate = new JdbcTemplate(dataSource);
	    	
	    	listbean = jdbcTemplate.query(VoyageCostingQueryUtilOptmzd.GET_NOTUESIN_DATA, new Object[] { voyage },
					new BeanPropertyRowMapper<>(FrightTaxBrackupBean.class));

	        resultBean.setNotuesinvoiceList(listbean);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return resultBean;
	}

	@Override
	public VoyageCostingResultBeanOptmzd DFView(String voyage) {
	    VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();
	    List<FrightTaxBrackupBean> listbean = new ArrayList<>();
	    try {
	    	jdbcTemplate = new JdbcTemplate(dataSource);
	    	
	    	listbean = jdbcTemplate.query(VoyageCostingQueryUtilOptmzd.GET_DF_DATA, new Object[] { voyage },
					new BeanPropertyRowMapper<>(FrightTaxBrackupBean.class));

	        resultBean.setDfList(listbean);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return resultBean;
	}

	@Override
	public VoyageCostingResultBeanOptmzd Rebatelist(String voyage) {
	    VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();
	    List<AqabaPortCalBreackupBean> importBlistbean = new ArrayList<>();
	    List<AqabaPortCalBreackupBean> exportBlistbean = new ArrayList<>();
	    List<AqabaPortCalBreackupBean> importClistbean = new ArrayList<>();
	    List<AqabaPortCalBreackupBean> exportClistbean = new ArrayList<>();
	    
	    List<AqabaPortCalBreackupBean> totallistbean = new ArrayList<>();
	    try {
	    	jdbcTemplate = new JdbcTemplate(dataSource);
	    	
	    	List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_IMPORT_B, new Object[] { voyage });
	    	double Total_Count_Im_B = 0.0;
	    	double Total_Jod_Im_B = 0.0;
	    	AqabaPortCalBreackupBean totalbean = new AqabaPortCalBreackupBean();
			for (Map row : rows) {
				AqabaPortCalBreackupBean bean = new AqabaPortCalBreackupBean();
				
				bean.setTypeImB((String) row.get("Type_Im_B"));
				
				BigDecimal countImB = (BigDecimal) row.get("Count_Im_B");
				Double countImBDouble = countImB.doubleValue();
				bean.setCountImB(countImBDouble);
				
				BigDecimal RateJODImB = (BigDecimal) row.get("Rate_JOD_Im_B");
				Double RateJODImBDouble = RateJODImB.doubleValue();
				bean.setRateJODImB(RateJODImBDouble);
				
				BigDecimal JODImB = (BigDecimal) row.get("JOD_Im_B");
				Double JODImBDouble = JODImB.doubleValue();
				bean.setJODImB(JODImBDouble);
				
				Total_Count_Im_B += (countImBDouble);
				Total_Jod_Im_B += (JODImBDouble);
				importBlistbean.add(bean);
			}
			
			totalbean.setImportCountB(Total_Count_Im_B);
			totalbean.setImportJodB(Total_Jod_Im_B);
	    	
			List<Map<String, Object>> row1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_EXPORT_B, new Object[] { voyage });
	    	double Total_Count_Ex_B = 0.0;
	    	double Total_Jod_Ex_B = 0.0;
			for (Map row : row1) {
				AqabaPortCalBreackupBean bean = new AqabaPortCalBreackupBean();
				
				bean.setTypeExB((String) row.get("Type_Ex_B"));
				
				BigDecimal countExB = (BigDecimal) row.get("Count_Ex_B");
				Double countExBDouble = countExB.doubleValue();
				bean.setCountExB(countExBDouble);
				
				
				BigDecimal RateJODExB = (BigDecimal) row.get("Rate_JOD_Ex_B");
				Double RateJODExBDouble = RateJODExB.doubleValue();
				bean.setRateJODExB(RateJODExBDouble);
				
				
				BigDecimal JODExB = (BigDecimal) row.get("JOD_Ex_B");
				Double JODExBDouble = JODExB.doubleValue();
				bean.setJODExB(JODExBDouble);
				
				Total_Count_Ex_B += (countExBDouble);
				Total_Jod_Ex_B += (JODExBDouble);
				
				exportBlistbean.add(bean);
			}
			
			totalbean.setExportCountB(Total_Count_Ex_B);
			totalbean.setExportJodB(Total_Jod_Ex_B);
			
			List<Map<String, Object>> row2 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_IMPORT_C, new Object[] { voyage });
	    	double Total_Count_Im_C = 0.0;
	    	double Total_Jod_Im_C = 0.0;
			for (Map row : row2) {
				AqabaPortCalBreackupBean bean = new AqabaPortCalBreackupBean();
				
				bean.setTypeImC((String) row.get("Type_Im_C"));
				
				BigDecimal CountImC = (BigDecimal) row.get("Count_Im_C");
				Double CountImCDouble = CountImC.doubleValue();
				bean.setCountImC(CountImCDouble);
				
				
				BigDecimal RateJODImC = (BigDecimal) row.get("Rate_JOD_Im_C");
				Double RateJODImCDouble = RateJODImC.doubleValue();
				bean.setRateJODImC(RateJODImCDouble);
				
				
				BigDecimal JODImC = (BigDecimal) row.get("JOD_Im_C");
				Double JODImCDouble = JODImC.doubleValue();
				bean.setJODImC(JODImCDouble);
				
				Total_Count_Im_C += (CountImCDouble);
				Total_Jod_Im_C += (JODImCDouble);
				
				importClistbean.add(bean);
			}
			
			totalbean.setImportCountC(Total_Count_Im_C);
			totalbean.setImportJodC(Total_Jod_Im_C);
			
			List<Map<String, Object>> row3 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_EXPORT_C, new Object[] { voyage });
	    	double Total_Count_Ex_C = 0.0;
	    	double Total_Jod_Ex_C = 0.0;
			for (Map row : row3) {
				AqabaPortCalBreackupBean bean = new AqabaPortCalBreackupBean();
				
				bean.setTypeExC((String) row.get("Type_Ex_C"));
				
				BigDecimal CountExC = (BigDecimal) row.get("Count_Ex_C");
				Double CountExCDouble = CountExC.doubleValue();
				bean.setCountExC(CountExCDouble);
				
				BigDecimal RateJODExC = (BigDecimal) row.get("Rate_JOD_Ex_C");
				Double RateJODExCDouble = RateJODExC.doubleValue();
				bean.setRateJODExC(RateJODExCDouble);
				
				BigDecimal JODExC = (BigDecimal) row.get("JOD_Ex_C");
				Double JODExCDouble = JODExC.doubleValue();
				bean.setJODExC(JODExCDouble);
				
				Total_Count_Ex_C += (CountExCDouble);
				Total_Jod_Ex_C += (JODExCDouble);
				
				exportClistbean.add(bean);
			}
			
			totalbean.setExportCountC(Total_Count_Ex_C);
			totalbean.setExportJodC(Total_Jod_Ex_C);
			
			
			// Rounding to 2 decimal places
			DecimalFormat df = new DecimalFormat("#.##");
			
			double TOTAL_JOD = Double.parseDouble(df.format(Total_Jod_Im_B+Total_Jod_Ex_B+Total_Jod_Im_C+Total_Jod_Ex_C));
			
			totalbean.setTotalJod(TOTAL_JOD);
			
			double CovertUsd = Double.parseDouble(df.format(TOTAL_JOD * 1.4));
			
			totalbean.setCovertUsd(CovertUsd);
			
			double Eligibility = Double.parseDouble(df.format(CovertUsd * 75 /100));
			
			totalbean.setEligibility(Eligibility);
			
			double Incometax = Double.parseDouble(df.format(Eligibility * 21/100));
			
			totalbean.setIncometax(Incometax);
			
			double NetRebate = Double.parseDouble(df.format(Eligibility - Incometax));
			
			totalbean.setNetRebate(NetRebate);
			
			totallistbean.add(totalbean);
	        resultBean.setImportBlist(importBlistbean);
	        resultBean.setExportBlist(exportBlistbean);
	        resultBean.setImportClist(importClistbean);
	        resultBean.setExportClist(exportClistbean);
	        resultBean.setTotalrebatelist(totallistbean);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return resultBean;
	}

	@Override
	public String getVoyageClosingDelayReason(String voyage) {
		String delayReason="";
		try {
		 delayReason = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_VOYAGE_CLOSING_DELAY_REASON, new Object[]{voyage}, String.class);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return delayReason;
	}
	
	
	@Override
	public VoyageCostingResultBeanOptmzd BunkerConsumtionlist(String voyage) {

		VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();

		List<BunkerConsumptionBean> bunkerComsumption_dlt = new ArrayList<>();
		List<BunkerConsumptionBean> distance_dlt = new ArrayList<>();
		List<BunkerConsumptionBean> current_reefer_loading = new ArrayList<>();
		List<BunkerConsumptionBean> current_reefer_discharge = new ArrayList<>();
		List<BunkerConsumptionBean> previous_reefer_discharge = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_DLT, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map<String, Object> row : rows) {

			    BunkerConsumptionBean bean = new BunkerConsumptionBean(); 

			    bean.setPort((String) row.get("port"));
			    bean.setStage((String) row.get("stage"));
			    bean.setArrival_departure_dt((String) row.get("arrival_departure_dt"));

			    bean.setVslfo_bunker_re_ar_dep(toDouble(row.get("vslfo_bunker_re_ar_dep")));
			    bean.setLsmgo_bunker_re_ar_dep(toDouble(row.get("lsmgo_bunker_re_ar_dep")));
			    bean.setVslfo_bunker_ar_dep(toDouble(row.get("vslfo_bunker_ar_dep")));
			    bean.setLsmgo_bunker_ar_dep(toDouble(row.get("lsmgo_bunker_ar_dep")));

			    bean.setFlag_bunker_consumption((boolean) row.get("flag_bunker_consumption"));
			    bean.setNext_voyage_flag((boolean) row.get("next_voyage_flag"));

			    bunkerComsumption_dlt.add(bean);
			}
			
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_DISTANCE_DLT, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows1) {
				BunkerConsumptionBean deatils = new BunkerConsumptionBean();

				deatils.setFrom_port_id((String) row.get("from_port_id"));
				deatils.setTo_port_id((String) row.get("to_port_id"));
				
				BigDecimal distance = (BigDecimal) row.get("distance");
				Double distanceDouble = distance.doubleValue();
				deatils.setDistance(distanceDouble);

				distance_dlt.add(deatils);
			}
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_CURRENT_REEFER_LOADING, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows2) {
				BunkerConsumptionBean deatils = new BunkerConsumptionBean();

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
			
			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_CURRENT_REEFER_DISCHARGE, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows3) {
				BunkerConsumptionBean deatils = new BunkerConsumptionBean();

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
			
			
			List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_PREVIOUS_REEFER_DISCHARGE, new Object[] { voyage });

			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
			for (Map row : rows4) {
				BunkerConsumptionBean deatils = new BunkerConsumptionBean();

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
			
			Pre_ROB = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_ROB,new Object[] {voyage},Double.class);
			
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
	
	private double toDouble(Object value) {
	    if (value == null) return 0.0;
	    if (value instanceof BigDecimal) return ((BigDecimal) value).doubleValue();
	    if (value instanceof Long) return ((Long) value).doubleValue();
	    if (value instanceof Integer) return ((Integer) value).doubleValue();
	    if (value instanceof Double) return (Double) value;
	    if (value instanceof String) {
	        try { return Double.parseDouble((String) value); } catch (NumberFormatException e) { return 0.0; }
	    }
	    return 0.0;
	}
	

//	@Override
//	public VoyageCostingResultBeanOptmzd BunkerConsumtionlist(String voyage) {
//
//		VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();
//
//		List<BunkerConsumptionBean> bunkerComsumption_dlt = new ArrayList<>();
//		List<BunkerConsumptionBean> distance_dlt = new ArrayList<>();
//		List<BunkerConsumptionBean> current_reefer_loading = new ArrayList<>();
//		List<BunkerConsumptionBean> current_reefer_discharge = new ArrayList<>();
//		List<BunkerConsumptionBean> previous_reefer_discharge = new ArrayList<>();
//
//		try {
//			jdbcTemplate = new JdbcTemplate(dataSource);
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_DLT, new Object[] { voyage });
//
//			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
//			for (Map row : rows) {
//				BunkerConsumptionBean deatils = new BunkerConsumptionBean();
//
//				deatils.setPort((String) row.get("port"));
//				deatils.setArrival_departure_dt((String) row.get("arrival_departure_dt"));
//				
//				deatils.setVessel_arrived_harbour_eosp((String) row.get("vessel_arrived_harbour_eosp"));
//	            deatils.setVessel_pilot_station((String) row.get("vessel_pilot_station"));
//	            deatils.setAnchored((String) row.get("anchored"));
//	            deatils.setAnchored_away((String) row.get("anchored_away"));
//	            deatils.setPilot_on_board((String) row.get("pilot_on_board"));
//	            deatils.setBerthed((String) row.get("berthed"));
//	            deatils.setPilot_away((String) row.get("pilot_away"));
//	            deatils.setContacted_pilot_for_sail((String) row.get("contacted_pilot_for_sail"));
//	            deatils.setPilot_on_board_sail((String) row.get("pilot_on_board_sail"));
//	            deatils.setUnberthed((String) row.get("unberthed"));
//	            deatils.setBosp((String) row.get("bosp"));
//
//				BigDecimal vslfo_bunker_re_ar_dep = (BigDecimal) row.get("vslfo_bunker_re_ar_dep");
//				Double vslfo_bunker_re_ar_depDouble = vslfo_bunker_re_ar_dep.doubleValue();
//				deatils.setVslfo_bunker_re_ar_dep(vslfo_bunker_re_ar_depDouble);
//
//				BigDecimal lsmgo_bunker_re_ar_dep = (BigDecimal) row.get("lsmgo_bunker_re_ar_dep");
//				Double lsmgo_bunker_re_ar_depDouble = lsmgo_bunker_re_ar_dep.doubleValue();
//				deatils.setLsmgo_bunker_re_ar_dep(lsmgo_bunker_re_ar_depDouble);
//
//				BigDecimal vslfo_bunker_ar_dep = (BigDecimal) row.get("vslfo_bunker_ar_dep");
//				Double vslfo_bunker_ar_depDouble = vslfo_bunker_ar_dep.doubleValue();
//				deatils.setVslfo_bunker_ar_dep(vslfo_bunker_ar_depDouble);
//
//				BigDecimal lsmgo_bunker_ar_dep = (BigDecimal) row.get("lsmgo_bunker_ar_dep");
//				Double lsmgo_bunker_ar_depDouble = lsmgo_bunker_ar_dep.doubleValue();
//				deatils.setLsmgo_bunker_ar_dep(lsmgo_bunker_ar_depDouble);
//
//				deatils.setFlag_bunker_consumption((boolean) row.get("flag_bunker_consumption"));
//				
//				deatils.setNext_voyage_flag((boolean) row.get("next_voyage_flag"));
//
//				bunkerComsumption_dlt.add(deatils);
//			}
//			
//			jdbcTemplate = new JdbcTemplate(dataSource);
//			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_DISTANCE_DLT, new Object[] { voyage });
//
//			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
//			for (Map row : rows1) {
//				BunkerConsumptionBean deatils = new BunkerConsumptionBean();
//
//				deatils.setFrom_port_id((String) row.get("from_port_id"));
//				deatils.setTo_port_id((String) row.get("to_port_id"));
//				
//				BigDecimal distance = (BigDecimal) row.get("distance");
//				Double distanceDouble = distance.doubleValue();
//				deatils.setDistance(distanceDouble);
//
//				distance_dlt.add(deatils);
//			}
//			
//			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_CURRENT_REEFER_LOADING, new Object[] { voyage });
//
//			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
//			for (Map row : rows2) {
//				BunkerConsumptionBean deatils = new BunkerConsumptionBean();
//
//				deatils.setPort((String) row.get("port"));
//				
//				
//				Object rfrsloadedObj = row.get("rfrsloaded");
//				
//				Double rfrsloadedDouble = 0.0;
//
//				if (rfrsloadedObj instanceof BigDecimal) {
//				    rfrsloadedDouble = ((BigDecimal) rfrsloadedObj).doubleValue();
//				} else if (rfrsloadedObj instanceof Long) {
//				    rfrsloadedDouble = ((Long) rfrsloadedObj).doubleValue();
//				} else if (rfrsloadedObj instanceof Integer) {
//				    rfrsloadedDouble = ((Integer) rfrsloadedObj).doubleValue();
//				}
//				
//				//BigDecimal rfrsloaded = (BigDecimal) row.get("rfrsloaded");
//				//Double rfrsloadedDouble = rfrsloaded.doubleValue();
//				deatils.setRfrsloaded(rfrsloadedDouble);
//
//				current_reefer_loading.add(deatils);
//			}
//			
//			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_CURRENT_REEFER_DISCHARGE, new Object[] { voyage });
//
//			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
//			for (Map row : rows3) {
//				BunkerConsumptionBean deatils = new BunkerConsumptionBean();
//
//				deatils.setPort((String) row.get("port"));
//				
//				Object rfrsdischargeObj = row.get("rfrsdischarge");
//				
//				Double rfrsdischargeDouble = 0.0;
//
//				if (rfrsdischargeObj instanceof BigDecimal) {
//					rfrsdischargeDouble = ((BigDecimal) rfrsdischargeObj).doubleValue();
//				} else if (rfrsdischargeObj instanceof Long) {
//					rfrsdischargeDouble = ((Long) rfrsdischargeObj).doubleValue();
//				} else if (rfrsdischargeObj instanceof Integer) {
//					rfrsdischargeDouble = ((Integer) rfrsdischargeObj).doubleValue();
//				}
//				
//				//BigDecimal rfrsdischarge = (BigDecimal) row.get("rfrsdischarge");
//				//Double rfrsdischargeDouble = rfrsdischarge.doubleValue();
//				deatils.setRfrsdischarge(rfrsdischargeDouble);
//
//				current_reefer_discharge.add(deatils);
//			}
//			
//			
//			List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_PREVIOUS_REEFER_DISCHARGE, new Object[] { voyage });
//
//			//select port,arrival_departure_dt,port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption from bunker_Consumption_Calc('KTM-0209');
//			for (Map row : rows4) {
//				BunkerConsumptionBean deatils = new BunkerConsumptionBean();
//
//				deatils.setPort((String) row.get("port"));
//				
//				
//
//				Object rfrsdischargeObj = row.get("rfrsdischarge");
//				
//				Double rfrsdischargeDouble = 0.0;
//
//				if (rfrsdischargeObj instanceof BigDecimal) {
//					rfrsdischargeDouble = ((BigDecimal) rfrsdischargeObj).doubleValue();
//				} else if (rfrsdischargeObj instanceof Long) {
//					rfrsdischargeDouble = ((Long) rfrsdischargeObj).doubleValue();
//				} else if (rfrsdischargeObj instanceof Integer) {
//					rfrsdischargeDouble = ((Integer) rfrsdischargeObj).doubleValue();
//				}
//				
//				//BigDecimal rfrsdischarge = (BigDecimal) row.get("rfrsdischarge");
//				//Double rfrsdischargeDouble = rfrsdischarge.doubleValue();
//				deatils.setRfrsdischarge(rfrsdischargeDouble);
//
//				previous_reefer_discharge.add(deatils);
//			}
//			
//			Double Pre_ROB =0.0;
//			
//			Pre_ROB = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.GET_BUNKER_CONSUMPTION_ROB,new Object[] {voyage},Double.class);
//			
//			resultBean.setBunkerComsumption_dlt(bunkerComsumption_dlt);
//			resultBean.setDistance_dlt(distance_dlt);
//			resultBean.setCurrent_reefer_loading(current_reefer_loading);
//			resultBean.setPre_rob(Pre_ROB);
//			resultBean.setCurrent_reefer_discharge(current_reefer_discharge);
//			resultBean.setPrevious_reefer_discharge(previous_reefer_discharge);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return resultBean;
//	}

	@Override
	public int checkIsRepoService(String voyage) {
		// TODO Auto-generated method stub
		int isrepo = 0;
		try{
			isrepo = jdbcTemplate.queryForObject(VoyageCostingQueryUtilOptmzd.CHK_REPO_SERVICE, new Object[] { voyage }, Integer.class);
		}catch(Exception e){
			e.printStackTrace();
			e.getStackTrace();
		}
		return isrepo;
	}
	

	
	/*
	 * @Override public List getVoyageWiseCostProformaa(String voyage) {
	 * 
	 * List<VoyageCostingResultBeanOptmzd> rows = null; try { String query =
	 * " set datestyle to DMY" ; jdbcTemplate.execute(query);
	 * 
	 * rows = jdbcTemplate.query(
	 * VoyageCostingQueryUtilOptmzd.getVoyageWiseCost_Proforma_NEW, new
	 * Object[]{voyage}, new
	 * BeanPropertyRowMapper<>(VoyageCostingResultBeanOptmzd.class) );
	 * 
	 * } catch (DataAccessException e) { e.printStackTrace();
	 * //LOGGER.error("Error in getStatementOfFactsValues", e); } return rows; }
	 * 
	 * @Override public List getVoyageWiseCostProformas(String voyage) {
	 * 
	 * List<VoyageCostingResultBeanOptmzd> rows = null; try { String query =
	 * " set datestyle to DMY" ; jdbcTemplate.execute(query);
	 * 
	 * rows = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.get_Proforma_NEW, new
	 * Object[]{voyage}, new
	 * BeanPropertyRowMapper<>(VoyageCostingResultBeanOptmzd.class) );
	 * 
	 * } catch (DataAccessException e) { e.printStackTrace();
	 * //LOGGER.error("Error in getStatementOfFactsValues", e); } return rows; }
	 * 
	 * @Override public List getPortDetails(String voyage) {
	 * 
	 * List<VoyageCostingResultBeanOptmzd> rows = null; try { String query =
	 * " set datestyle to DMY" ; jdbcTemplate.execute(query);
	 * 
	 * rows = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.get_Port_Details, new
	 * Object[]{voyage}, new
	 * BeanPropertyRowMapper<>(VoyageCostingResultBeanOptmzd.class) );
	 * 
	 * } catch (DataAccessException e) { e.printStackTrace();
	 * //LOGGER.error("Error in getStatementOfFactsValues", e); } return rows; }
	 * 
	 * public List getReviewDetails(String voyage) {
	 * 
	 * List<VoyageCostingResultBeanOptmzd> rows = null; try { String query =
	 * " set datestyle to DMY" ; jdbcTemplate.execute(query);
	 * 
	 * rows = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.get_Review_Details,
	 * new Object[]{voyage}, new
	 * BeanPropertyRowMapper<>(VoyageCostingResultBeanOptmzd.class) );
	 * 
	 * } catch (DataAccessException e) { e.printStackTrace();
	 * //LOGGER.error("Error in getStatementOfFactsValues", e); } return rows; }
	 * 
	 * public List getOffHireDetails(String voyage) {
	 * 
	 * List<VoyageCostingResultBeanOptmzd> rows = null; try { String query =
	 * " set datestyle to DMY" ; jdbcTemplate.execute(query);
	 * 
	 * rows = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.get_OffHire_Details,
	 * new Object[]{voyage}, new
	 * BeanPropertyRowMapper<>(VoyageCostingResultBeanOptmzd.class) );
	 * 
	 * } catch (DataAccessException e) { e.printStackTrace();
	 * //LOGGER.error("Error in getStatementOfFactsValues", e); } return rows; }
	 * 
	 * public List getOnHireDetails(String voyage) {
	 * 
	 * List<VoyageCostingResultBeanOptmzd> rows = null; try { String query =
	 * " set datestyle to DMY" ; jdbcTemplate.execute(query);
	 * 
	 * rows = jdbcTemplate.query( VoyageCostingQueryUtilOptmzd.get_OnHire_Details,
	 * new Object[]{voyage}, new
	 * BeanPropertyRowMapper<>(VoyageCostingResultBeanOptmzd.class) );
	 * 
	 * } catch (DataAccessException e) { e.printStackTrace();
	 * //LOGGER.error("Error in getStatementOfFactsValues", e); } return rows; }
	 */
	
	/**
	 * PostgreSQL numeric accepts NaN, so a Java NaN/Infinity double is persisted without complaint
	 * and then fails on every subsequent read with "Bad value for type BigDecimal : NaN" (the
	 * driver cannot turn numeric NaN into a BigDecimal). Never let a non-finite value reach a
	 * numeric column.
	 */
	private static double finiteOrZero(double value) {
		return (Double.isNaN(value) || Double.isInfinite(value)) ? 0.0 : value;
	}

	@Override
	public VoyageCostingResultBeanOptmzd portWiseBunkerConsumption_VSLFO_List(String voyage,double fovlsRate) {

		VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();

		List<BunkerConsumptionBean> portWiseBunkerConsumption_VSLFO = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_PORT_WISE_BUNKER_CONSUMPTION_VSLFO, new Object[] { voyage,fovlsRate });
			// Off-hire deduction per port (shared helpers, same for VSLFO and LSMGO); null when the off-hire details could not be loaded
			java.util.Map<String, List<Map<String, Object>>> bunkerOffHireByPort = loadBunkerOffHireByPort(voyage);

			for (Map row : rows5) {
				
				BunkerConsumptionBean deatils = new BunkerConsumptionBean();

				deatils.setPortcode((String) row.get("portcode"));
				
				deatils.setConsumption(
				    row.get("consumption") == null ? 0.0 :
				    ((Number) row.get("consumption")).doubleValue()
				);

				deatils.setFovlsRate(
				    row.get("fovlsrate") == null ? 0.0 :
				    ((Number) row.get("fovlsrate")).doubleValue()
				);

				deatils.setBunkerCost(
				    row.get("bunkercost") == null ? 0.0 :
				    ((Number) row.get("bunkercost")).doubleValue()
				);
				
				portWiseBunkerConsumption_VSLFO.add(deatils);
					applyBunkerOffHireDeduction(deatils, bunkerOffHireByPort, "VLSFO");
				
				jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.INSERT_VOYAGE_COSTING_BUNKER_CONSMPTION,
						voyage, "VSLFO", deatils.getPortcode(), finiteOrZero(deatils.getConsumption()),
						finiteOrZero(deatils.getFovlsRate()), finiteOrZero(deatils.getNetBunkerCost()));


			}
			logUnmatchedBunkerOffHire(voyage, bunkerOffHireByPort, portWiseBunkerConsumption_VSLFO, "VLSFO");
			resultBean.setPortWiseBunkerConsumption_VSLFO(portWiseBunkerConsumption_VSLFO);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public VoyageCostingResultBeanOptmzd portWiseBunkerConsumption_LSMGO_List(String voyage,double golsRate) {

		VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();

		List<BunkerConsumptionBean> portWiseBunkerConsumption_LSMGO = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_PORT_WISE_BUNKER_CONSUMPTION_LSMGO, new Object[] { voyage,golsRate });
			// Off-hire deduction per port (shared helpers, same for VSLFO and LSMGO); null when the off-hire details could not be loaded
			java.util.Map<String, List<Map<String, Object>>> bunkerOffHireByPort = loadBunkerOffHireByPort(voyage);

			for (Map row : rows5) {
				
				BunkerConsumptionBean deatils = new BunkerConsumptionBean();

				deatils.setPortcode((String) row.get("portcode"));
				
				deatils.setConsumption(
				    row.get("consumption") == null ? 0.0 :
				    ((Number) row.get("consumption")).doubleValue()
				);

				deatils.setGolsRate(
				    row.get("golsRate") == null ? 0.0 :
				    ((Number) row.get("golsRate")).doubleValue()
				);

				deatils.setBunkerCost(
				    row.get("bunkercost") == null ? 0.0 :
				    ((Number) row.get("bunkercost")).doubleValue()
				);
				
				portWiseBunkerConsumption_LSMGO.add(deatils);
					applyBunkerOffHireDeduction(deatils, bunkerOffHireByPort, "LSMGO");

				jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.INSERT_VOYAGE_COSTING_BUNKER_CONSMPTION,
						voyage, "LSMGO", deatils.getPortcode(), finiteOrZero(deatils.getConsumption()),
						finiteOrZero(deatils.getGolsRate()), finiteOrZero(deatils.getNetBunkerCost()));
				
			}
			logUnmatchedBunkerOffHire(voyage, bunkerOffHireByPort, portWiseBunkerConsumption_LSMGO, "LSMGO");
			resultBean.setPortWiseBunkerConsumption_LSMGO(portWiseBunkerConsumption_LSMGO);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	/**
	 * Port wise bunker cost tables (VSLFO / LSMGO): loads the off-hire records of the voyage once and groups them by
	 * port_id-port_seq (the same key as the port code of the tables). A record is counted once (off_hire_sl).
	 * Returns null when the records could not be loaded - the caller then deducts nothing and says so in the note.
	 */
	private java.util.Map<String, List<Map<String, Object>>> loadBunkerOffHireByPort(String voyage) {
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_OFF_HIRE_BUNKER_FOR_PORT_WISE, new Object[] { voyage });
			java.util.Map<String, List<Map<String, Object>>> byPort = new java.util.HashMap<String, List<Map<String, Object>>>();
			java.util.Set<String> seen = new java.util.HashSet<String>();
			for (Map<String, Object> r : rows) {
				if (!seen.add(String.valueOf(r.get("off_hire_sl")).trim())) {
					continue; // duplicate off-hire record, never counted twice
				}
				String key = String.valueOf(r.get("port_id")).trim() + "-" + String.valueOf(r.get("port_seq")).trim();
				List<Map<String, Object>> list = byPort.get(key);
				if (list == null) {
					list = new ArrayList<Map<String, Object>>();
					byPort.put(key, list);
				}
				list.add(r);
			}
			return byPort;
		} catch (Exception e) {
			e.printStackTrace(); // off-hire is optional for the tables, never break the report
			return null;
		}
	}

	/**
	 * One calculation for both fuels. fuel = "VLSFO" or "LSMGO".
	 * deduction (per record) = ROUND((from + received - to) x off-hire rate, 2), 0 when vessel returned = 'Y' (same as VIEW_VOY_OFF_DAYS)
	 * net bunker cost = bunker cost - deduction. The existing consumption / rate / bunker cost of the bean are not modified.
	 */
	private void applyBunkerOffHireDeduction(BunkerConsumptionBean bean, java.util.Map<String, List<Map<String, Object>>> byPort, String fuel) {
		double gross = bean.getBunkerCost();
		try {
			double totalQty = 0.0;
			double totalAmt = 0.0;
			StringBuilder note = new StringBuilder();
			DecimalFormat qtyFmt = new DecimalFormat("0.00");
			DecimalFormat amtFmt = new DecimalFormat("#,##0.00");
			String qtyKey = fuel.toLowerCase() + "_qty";
			String rateKey = fuel.toLowerCase() + "_rate";

			if (byPort == null) {
				bean.setBunkerOffHireNote("Off-hire details could not be loaded, so no off-hire deduction is applied for this port. Please check.");
			} else {
				String portKey = bean.getPortcode() == null ? "" : bean.getPortcode().trim();
				List<Map<String, Object>> records = byPort.get(portKey);
				int idx = 1;
				if (records != null) {
					for (Map<String, Object> r : records) {
						double qty = r.get(qtyKey) == null ? 0.0 : ((Number) r.get(qtyKey)).doubleValue();
						double rate = r.get(rateKey) == null ? 0.0 : ((Number) r.get(rateKey)).doubleValue();
						boolean returned = r.get("vesselreturned") != null && "Y".equalsIgnoreCase(String.valueOf(r.get("vesselreturned")).trim());
						double amt = returned ? 0.0 : java.math.BigDecimal.valueOf(qty).multiply(java.math.BigDecimal.valueOf(rate))
								.setScale(2, java.math.RoundingMode.HALF_UP).doubleValue();
						if (qty == 0.0 && amt == 0.0) {
							continue; // nothing of this fuel went off-hire in this record
						}
						totalQty += qty;
						totalAmt += amt;
						note.append(idx++).append(") Off-Hire Ref : ").append(r.get("off_hire_sl")).append("\n");
						note.append("    Vessel : ").append(r.get("vessel_name") == null ? r.get("vessel_id") : r.get("vessel_name")).append("\n");
						note.append("    Voyage : ").append(r.get("voyage_id")).append("\n");
						note.append("    Port   : ").append(r.get("port_id")).append(" (Port Seq ").append(r.get("port_seq")).append(")\n");
						note.append("    From   : ").append(r.get("off_hire_from")).append("\n");
						note.append("    To     : ").append(r.get("off_hire_to")).append("\n");
						note.append("    Reason : ").append(r.get("reasons_for_off_hire") == null ? "-" : r.get("reasons_for_off_hire")).append("\n");
						if (returned) {
							note.append("    Vessel returned = Yes, no bunker deduction\n");
						} else {
							note.append("    ").append(fuel).append(" : ").append(qtyFmt.format(qty)).append(" x ").append(amtFmt.format(rate))
									.append(" = ").append(amtFmt.format(amt)).append(" (From + Received - To) x Off-Hire Rate\n");
						}
					}
				}
				if (totalQty != 0.0 || totalAmt != 0.0) {
					note.append("-----------------------------------------\n");
					note.append("Off-Hire ").append(fuel).append(" Qty : ").append(qtyFmt.format(totalQty)).append("\n");
					note.append("Off-Hire Deduction : ").append(amtFmt.format(totalAmt)).append("\n");
					note.append("Net Bunker Cost = ").append(amtFmt.format(gross)).append(" - ").append(amtFmt.format(totalAmt))
							.append(" = ").append(amtFmt.format(gross - totalAmt));
					if (totalAmt > gross + 1e-9) {
						bean.setBunkerDeductionExceedsCost(true);
						note.insert(0, "WARNING: Off-hire deduction (" + amtFmt.format(totalAmt) + ") is more than the bunker cost ("
								+ amtFmt.format(gross) + ") for this port. Please check.\n\n");
					}
					bean.setBunkerOffHireNote(note.toString());
				}
			}
			bean.setBunkerOffHireQty(totalQty);
			bean.setBunkerOffHireDeduction(totalAmt);
			bean.setNetBunkerCost(gross - totalAmt);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setBunkerOffHireQty(0.0);
			bean.setBunkerOffHireDeduction(0.0);
			bean.setNetBunkerCost(gross);
		}
	}

	/** Off-hire fuel records whose port-seq matches no row of the table are not deducted anywhere: say so in the log. */
	private void logUnmatchedBunkerOffHire(String voyage, java.util.Map<String, List<Map<String, Object>>> byPort, List<BunkerConsumptionBean> beans, String fuel) {
		try {
			if (byPort == null) {
				return;
			}
			java.util.Set<String> ports = new java.util.HashSet<String>();
			for (BunkerConsumptionBean b : beans) {
				ports.add(b.getPortcode() == null ? "" : b.getPortcode().trim());
			}
			String qtyKey = fuel.toLowerCase() + "_qty";
			for (Map.Entry<String, List<Map<String, Object>>> e : byPort.entrySet()) {
				if (ports.contains(e.getKey())) {
					continue;
				}
				for (Map<String, Object> r : e.getValue()) {
					double qty = r.get(qtyKey) == null ? 0.0 : ((Number) r.get(qtyKey)).doubleValue();
					if (qty != 0.0) {
						System.out.println("PORT WISE BUNKER " + fuel + ": off-hire " + r.get("off_hire_sl") + " of voyage " + voyage + " for port-seq "
								+ e.getKey() + " matches no port row, so its deduction is not applied");
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void insertChRate(String voyage, double ch_rate_value ) {

		try {
			
			jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.INSERT_CH_RATE,
					voyage, finiteOrZero(ch_rate_value));

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public VoyageCostingResultBeanOptmzd portWise_Charter_Hire_Cost_List(String voyage) {

		VoyageCostingResultBeanOptmzd resultBean = new VoyageCostingResultBeanOptmzd();

		List<BunkerConsumptionBean> portWise_Charter_Hire_Cost = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_PORT_WISE_CHARTER_HIRE_COST, new Object[] { voyage });

			// Off-hire breakdown for the Port Wise Charter Hire Cost sheet: one query per voyage, grouped by port_id-port_seq
			java.util.Map<String, List<Map<String, Object>>> offHireByPort = new java.util.HashMap<String, List<Map<String, Object>>>();
			boolean offHireLoaded = true;
			try {
				List<Map<String, Object>> offHireRows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.GET_OFF_HIRE_FOR_PORT_WISE_CHARTER_HIRE, new Object[] { voyage });
				for (Map<String, Object> ohRow : offHireRows) {
					String ohKey = String.valueOf(ohRow.get("port_id")).trim() + "-" + String.valueOf(ohRow.get("port_seq")).trim();
					List<Map<String, Object>> ohList = offHireByPort.get(ohKey);
					if (ohList == null) {
						ohList = new ArrayList<Map<String, Object>>();
						offHireByPort.put(ohKey, ohList);
					}
					ohList.add(ohRow);
				}
			} catch (Exception ohEx) {
				offHireLoaded = false;
				ohEx.printStackTrace(); // off-hire is optional for the sheet, never break the report
			}
			java.util.Set<String> offHireMatchedKeys = new java.util.HashSet<String>();

			for (Map row : rows5) {
				
				BunkerConsumptionBean deatils = new BunkerConsumptionBean();

				deatils.setPortcode((String) row.get("portcode"));
				
				deatils.setArrival_date((String) row.get("arrival_date"));
				
				deatils.setDeparture_date((String) row.get("departure_date"));
				
				deatils.setDays(
				    row.get("days") == null ? 0.0 :
				    ((Number) row.get("days")).doubleValue()
				);

				deatils.setCh_rate(
				    row.get("ch_rate") == null ? 0.0 :
				    ((Number) row.get("ch_rate")).doubleValue()
				);

				deatils.setCh_cost(
				    row.get("ch_cost") == null ? 0.0 :
				    ((Number) row.get("ch_cost")).doubleValue()
				);
				
				portWise_Charter_Hire_Cost.add(deatils);
				
				// Off-hire breakdown first: RV days (existing) - off-hire days = actual days; actual cost = actual days x rate
				String portKey = deatils.getPortcode() == null ? "" : deatils.getPortcode().trim();
				if (offHireByPort.containsKey(portKey)) {
					offHireMatchedKeys.add(portKey);
				}
				applyOffHireBreakdown(deatils, offHireByPort.get(portKey), offHireLoaded);

				// Persist ACTUAL days and ACTUAL cost so the Estimates screen matches the RVC Excel
				// (without off-hire: actual days = existing days and actual cost = existing ch_cost, i.e. no change)
				jdbcTemplate.update(VoyageCostingQueryUtilOptmzd.INSERT_VOYAGE_COSTING_CHARTER_HIRE_COST,
						voyage, deatils.getPortcode(), deatils.getArrival_date(),deatils.getDeparture_date(),
						deatils.getActualDays(),deatils.getCh_rate(),deatils.getActualCost());

			}
			for (String ohKey : offHireByPort.keySet()) {
				if (!offHireMatchedKeys.contains(ohKey)) {
					System.out.println("PORT WISE CHARTER HIRE: off-hire of voyage " + voyage + " for port-seq " + ohKey
							+ " does not match any port row of the sheet, not included in OFF-HIRE DAYS");
				}
			}
			resultBean.setPortWiseCharterHireCost(portWise_Charter_Hire_Cost);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	/**
	 * Port Wise Charter Hire Cost sheet: RV days (existing days) - off-hire days = actual days; actual cost = actual days x rate.
	 * Off-hire days per record = (off_hire_to - off_hire_from) in days, same formula as view off_hire_time_tot.
	 * The existing bean days / ch_cost are not modified; actualDays / actualCost are what the caller persists and the sheet shows. Never throws.
	 */
	private void applyOffHireBreakdown(BunkerConsumptionBean bean, List<Map<String, Object>> records, boolean offHireLoaded) {
		try {
			double rvDays = bean.getDays();
			double offHireDays = 0.0;
			StringBuilder note = new StringBuilder();
			DecimalFormat dayFmt = new DecimalFormat("0.0000");
			DecimalFormat amtFmt = new DecimalFormat("#,##0.00");

			if (!offHireLoaded) {
				bean.setOffHireNote("Off-hire details could not be loaded, so no off-hire is deducted for this port. Please check.");
			} else if (records != null && !records.isEmpty()) {
				int idx = 1;
				for (Map<String, Object> r : records) {
					double d = r.get("off_hire_days") == null ? 0.0 : ((Number) r.get("off_hire_days")).doubleValue();
					offHireDays += d;
					note.append(idx++).append(") Off-Hire Ref : ").append(r.get("off_hire_sl")).append("\n");
					note.append("    Vessel : ").append(r.get("vessel_name") == null ? r.get("vessel_id") : r.get("vessel_name")).append("\n");
					note.append("    Voyage : ").append(r.get("voyage_id")).append("\n");
					note.append("    Port   : ").append(r.get("port_id")).append(" (Port Seq ").append(r.get("port_seq")).append(")\n");
					note.append("    From   : ").append(r.get("off_hire_from")).append("\n");
					note.append("    To     : ").append(r.get("off_hire_to")).append("\n");
					note.append("    Reason : ").append(r.get("reasons_for_off_hire") == null ? "-" : r.get("reasons_for_off_hire")).append("\n");
					note.append("    Days   : ").append(dayFmt.format(d)).append(" (To - From)\n");
				}
				note.append("-----------------------------------------\n");
				note.append("Off-Hire Days : ").append(dayFmt.format(offHireDays)).append("\n");
				note.append("Actual Days = RV Days ").append(dayFmt.format(rvDays)).append(" - Off-Hire ").append(dayFmt.format(offHireDays))
						.append(" = ").append(dayFmt.format(rvDays - offHireDays)).append("\n");
				note.append("Charter Hire Cost = ").append(dayFmt.format(rvDays - offHireDays)).append(" x ")
						.append(amtFmt.format(bean.getCh_rate())).append(" = ").append(amtFmt.format((rvDays - offHireDays) * bean.getCh_rate()));
				if (offHireDays > rvDays + 1e-9) {
					bean.setOffHireExceedsRvDays(true);
					note.insert(0, "WARNING: Off-hire days (" + dayFmt.format(offHireDays) + ") are longer than RV days ("
							+ dayFmt.format(rvDays) + ") for this port. Please check.\n\n");
				}
				bean.setOffHireNote(note.toString());
			}

			bean.setOffHireDays(offHireDays);
			bean.setActualDays(rvDays - offHireDays);
			bean.setActualCost((rvDays - offHireDays) * bean.getCh_rate());
		} catch (Exception e) {
			e.printStackTrace();
			bean.setOffHireDays(0.0);
			bean.setActualDays(bean.getDays());
			bean.setActualCost(bean.getCh_cost());
		}
	}

	@Override
	public String getVesselPilotStationDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetVesselPilotStationDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("vessel_pilot_station"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getAnchoredDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetAnchoredDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("anchored"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getAnchoredAwayDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetAnchoredAwayDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("anchored_away"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getPilotAwayDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPilotAwayDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("pilot_away"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getEtdDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetEtdDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("etd"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getCommencedDischargeDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetCommencedDischargeDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("commenced_discharge"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getCompletedDischargeDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetCompletedDischargeDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("completed_discharge"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getCommencedLoadingDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetCommencedLoadingDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("commenced_loading"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getCompletedLoadingDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetCompletedLoadingDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("completed_loading"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getEtaNextPortDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetEtaNextPortDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("eta_next_port"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getContactedPilotForSailDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetContactedPilotForSailDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("contacted_pilot_for_sail"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}

	@Override
	public String getPobForSailingDt(String voyage, String port) throws CustomException {
	    String dt = "";
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtilOptmzd.sgetPobForSailingDt, new Object[] { voyage, port });
	        for (Map row : rows) { dt = (String) row.get("pob_for_sailing"); }
	    } catch (DataAccessException e) { e.printStackTrace(); }
	    return dt;
	}
	
}