package com.feedertech.operation.report.voyageCosting;

import java.math.BigDecimal;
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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;

@Repository
public class VoyageCostingDAOImpl implements VoyageCostingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageCostingDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	

	@Override
	public VoyageCostingResultBean getvessel(String formCode) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		List<VoyageCosting> vesselList = new ArrayList<>();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				if (userId.equalsIgnoreCase("E730")) {
					vesselList = jdbcTemplate.query(VoyageCostingQueryUtil.GET_VESSEL_E730, new BeanPropertyRowMapper<>(
							VoyageCosting.class), formCode, userId);
				} else {
					vesselList = jdbcTemplate.query(VoyageCostingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(
							VoyageCosting.class), formCode, userId);
				}
			//vesselList = jdbcTemplate.query(VoyageCostingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<VoyageCosting>(VoyageCosting.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in getvessel", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}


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
	public VoyageCostingResultBean getvoyage(String vesselId) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		List<VoyageCosting> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(VoyageCostingQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<>(VoyageCosting.class),
					new Object[] { vesselId });
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in getvoyage", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public VoyageCostingResultBean getRvcRemarks(String voyage) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		List<VoyageCosting> voyageList = new ArrayList<>();
		try {
			
	 Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS, new BeanPropertyRowMapper<>(Estimates.class), voyage);
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			resultBean.setSectorCode(expectedDay.getSectorCode());
			resultBean.setSectorName(expectedDay.getSectorName());
			resultBean.setActivity(expectedDay.getActivity());
			resultBean.setVesselOperator(expectedDay.getVesselOperator()); 
			resultBean.setVessel(expectedDay.getVesselCode());
			resultBean.setVoyage(voyage);
			
		   Estimates expectedDay1 = jdbcTemplate.queryForObject(EstimatesQueryUtil.port_rotation, new BeanPropertyRowMapper<>(Estimates.class), voyage);
			
		   resultBean.setPortRotation(expectedDay1.getPortRotation());
		
			
			voyageList = jdbcTemplate.query(VoyageCostingQueryUtil.GET_VOYAGE_REMARKS, new BeanPropertyRowMapper<>(VoyageCosting.class),
					new Object[] { voyage });
			
			resultBean.setSummaryList(voyageList);
			resultBean.setMessage("success");
			resultBean.setSuccess(true);
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in getvoyage", e1);
			resultBean.setMessage("failure");
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	
	@Override
	public VoyageCostingResultBean updateRemarks(VoyageCosting objDisbursementInvoiceBean) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		try {
			
			int  checkVoyageCnt=0;

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountSummary, new Object[] { objDisbursementInvoiceBean.getVoyage() });
			for (Map row : rows) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (checkVoyageCnt > 0) {
				String deleteVoyage = " delete from voyage_costing_summary where voyage= '"+ objDisbursementInvoiceBean.getVoyage()+"'";
				jdbcTemplate.update(deleteVoyage);
			} 
		
			
			for(VoyageCosting bean1:objDisbursementInvoiceBean.getSummaryList()){
				
			jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCostingsummary, objDisbursementInvoiceBean.getVoyage(),bean1.getCostType(),bean1.getActual(),bean1.getProforma(),bean1.getDifference(),bean1.getRemark());
			
			}
			
			resultBean.setMessage("success");
			resultBean.setSuccess(true);
			
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in getvoyage", e1);
			resultBean.setMessage("failure");
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	@Override
	public VoyageCostingResultBean getvoyageListNew(String vesselId) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		List<VoyageCosting> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(VoyageCostingQueryUtil.GET_VOYAGENew, new BeanPropertyRowMapper<>(VoyageCosting.class),
					new Object[]{ vesselId ,vesselId});
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in getvoyage", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public List<VoyageCosting> excelExport(String voyage) throws CustomException {
		try {
			List<VoyageCosting> lVoyageCosting = jdbcTemplate.query(VoyageCostingQueryUtil.sGetPortCostingValues, new Object[] { voyage },
					new BeanPropertyRowMapper<>(VoyageCosting.class));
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
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetStatementOfFactsValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getStatementOfFactsValues", e);
		}
		return rows;
	}
	
	
	@Override
	public List getVoyageWiseCost(String fromDate,String  toDate, String service) {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getVoyageWiseCost, new Object[] { fromDate,toDate,service });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getStatementOfFactsValues", e);
		}
		return rows;
	}
	
	
	@Override
	public List getPortRotation(String fromDate,String  toDate, String service, String vessel, String voyage) {
		List<Map<String, Object>> rows = null;
		String whereCond = "";
		try {
			
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			if (vessel != null && vessel != "") {
					whereCond += " and vessel_name  =  (select vessel_name from vessel_master where vessel_code = '" + vessel + "') ";  
			}
			
			if (voyage != null && voyage != "") {
 					whereCond += " and voyage_no = '" + voyage + "' "; 
			}
			
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getPortRotation + whereCond, new Object[] { fromDate,toDate,service });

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
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getVoyageWiseCost_Proforma, new Object[] {voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getStatementOfFactsValues", e);
		}
		return rows;
	}
	
	@Override
	public List getConsumptionCost(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getConsumptionCost, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetRVDaysValues, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getoffhireDaysForCellComments, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetCharterOperationalValues, new Object[] { voyage });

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
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetCharterOperationalValues, new Object[] { voyage,type });
			 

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
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetCharterOperationalValuesProforma, new Object[] { voyage,type });
		 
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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetbunkerCostStockValues, new Object[] { voyage });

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

			List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountPortPerf, new Object[] { voyage });
			for (Map row1 : rows1) {
				checkPortPerfVoyageCnt = Integer.parseInt(String.valueOf(row1.get("cnt")));
			}

			if (checkPortPerfVoyageCnt > 0) {
				String deleteVoyage = " delete from voyage_details_port_performance where voyage_id= '"+voyage+"'";
				jdbcTemplate.update(deleteVoyage);
			} 
			
			String query1 = " set datestyle to DMY" ;
			jdbcTemplate.execute(query1); 
			
			
	int offHireCnt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.CHK_OFF_HIRE, new Object[] { voyage , voyage }, Integer.class);
	
	if(voyage.equalsIgnoreCase("PEARL-0001")){
		
		offHireCnt=0;
	}
			
	List<VoyageCosting> voyageCostingbean = new ArrayList<>();
	
	String query2 = " set datestyle to DMY" ;
	jdbcTemplate.execute(query2);
	
	if(offHireCnt == 0){

	voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtil.sgetPortPerformanceNCost, new Object[] { voyage,voyage,voyage },
			new BeanPropertyRowMapper<>(VoyageCosting.class));
	}else{
		
	 voyageCostingbean = jdbcTemplate.query( VoyageCostingQueryUtil.sgetPortPerformanceNCostOFH, new Object[] {voyage,voyage,voyage,voyage  },
				new BeanPropertyRowMapper<>(VoyageCosting.class));
	}
	
	int i=0;
	
	for(VoyageCosting obj:voyageCostingbean){
		
	i =jdbcTemplate.update(VoyageCostingQueryUtil.SAVE_PORT_PERFORMANCE,
			new Object[] { obj.getVoyage_id(),obj.getFrom_port_id(),obj.getVessel_arrived_harbour(),obj.getBerthed(),obj.getVessel_sailed(),
					obj.getUnberthed(),obj.getPob(),obj.getBerth_no(),obj.getPort_stay(),obj.getPort_dues(),obj.getAgency_charges(),
					obj.getMis_cost(),obj.getTotal1(),obj.getTotal_moves(),obj.getPort_sequence(),obj.getHours(),obj.getNo_of_cranes(),
					obj.getLoading_moves(),obj.getAgency_tariff(),obj.getPort_tariff(),obj.getThc_status(),obj.getThccost(),obj.getTsthc(),
					obj.getIpastevedoringcos() });
	}

	if(i>0)
	    rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_PORT_PERFORMANCE_STORED_VALUE, new Object[] { voyage });
			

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetTeusMtyLadenVal, new Object[] { voyage });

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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetVesseSailedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetVesseBerthedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetVesseArrivedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPobDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetVesseUnBerthedDt, new Object[] { voyage, port });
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoy, new Object[] { voyage });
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
	public String getPreviousPreVoyage(String voyage) throws CustomException {
		String previousVoyage = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPrePreviousVoy, new Object[] { voyage });
			for (Map row : rows) {
				previousVoyage = (String) row.get("PRE_VOYAGE");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousPreVoyage", e);
		}
		return previousVoyage;
	}

	@Override
	public List getVesselUtilizationValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetVesselUtilizationValues, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetremarks, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getremarks", e);
		}
		return rows;
	}

	@Override
	public List getPortCostingVal(String voyage) {
		List<Map<String, Object>> rows = null;
		VoyageCosting Bean = new VoyageCosting();
		try {
			/*if(!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(Bean.getPort()))){*/
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPortCostingVal, new Object[] { voyage });
			/*}else{
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPortCostingValPSA, new Object[] { voyage });
			}*/
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPortCostingVal", e);
		}
		return rows;
	}

	@Override
	public List calculateFoOPeningStock(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.scalculateFoOPeningStock, new Object[] { voyage, voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in calculateFoOPeningStock", e);
		}
		return rows;
	}

	@Override
	public List getPreviousPreFoValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousPreFoValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousPreFoValues", e);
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
			
			int supplyCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.sgetPreviousVoyFoValuesaseCount, new Object[] { fueltype,fueltype,voyage,bunkerType }, Integer.class);
			
			//MOHAMED ADDED DateReverseQuantitiesList 
			List<String> DateReverseQuantitiesList = new ArrayList<>();
			DateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_VOYAGE_LIST_FOR_QUANTITY_DATE_DESC, String.class);
			
			if (DateReverseQuantitiesList.contains(voyage)) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyFoValuesdesc, new Object[] { fueltype,fueltype,voyage,bunkerType  });
			} else if (supplyCount > 1) {
				//Without addeding order_no
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyFoValuesPurRefAsc, new Object[] { fueltype,fueltype,voyage,bunkerType  });
			} else {
				//With addeding order_no
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyFoValuesase, new Object[] { fueltype,fueltype,voyage,bunkerType  });
			}
	   

	   double foSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.sgetFoPreVoysum, new Object[] { voyage,bunkerType }, Double.class);
	   System.out.println("voyage fo before for:" + voyage);
	   String voy = voyage;
	   if (!"".equalsIgnoreCase(voy)) {
	    if (rows.size() == 0 || foSum == 0.0) {

	     for (int i = 0; i < 50; i++) {
	      List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyage, new Object[] { voy });

	      for (Map row : rows1) {
	       voy = String.valueOf(row.get("PRE_VOYAGE"));
	      }

	      System.out.println("voyage fo for:" + voy);
	      if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
				DateReverseQuantitiesList = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_VOYAGE_LIST_FOR_QUANTITY_DATE_DESC, String.class);
				
				if (DateReverseQuantitiesList.contains(voyage)) {
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyFoValuesdesc, new Object[] { fueltype,fueltype,voy,bunkerType  });
				} else if (supplyCount > 1) {
					//Without addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyFoValuesPurRefAsc, new Object[] { fueltype,fueltype,voy,bunkerType  });
				}
				else {
					//With addeding order_no
					rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyFoValuesase, new Object[] { fueltype,fueltype,voy,bunkerType  });
				}

	       foSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.sgetFoPreVoysum, new Object[] { voy,bunkerType }, Double.class);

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
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voyage,bunkerType });

			double goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.sgetGoPreVoySum, new Object[] { voyage,bunkerType }, Double.class);
			String voy = voyage;
			if (!"".equalsIgnoreCase(voy)) {
				if (rows.size() == 0 || goSum == 0.0) {

					for (int i = 0; i < 50; i++) {

						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyage, new Object[] { voy });

						for (Map row : rows1) {
							voy = String.valueOf(row.get("PRE_VOYAGE"));
						}

						System.out.println("voyage fo for:" + voy);
						if (!"".equalsIgnoreCase(convertNullString(voy)) && !voy.isEmpty()) {
							rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousVoyGoValues, new Object[] { fueltype,fueltype,voy,bunkerType });

							goSum = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.sgetGoPreVoySum, new Object[] { voy,bunkerType }, Double.class);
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
			e.printStackTrace();			
			//LOGGER.error("Error in getPreviousVoyGoValues", e);
		}
		return rows;
	}

	@Override
	public List getPreviousPreGoValues(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreviousPreGoValues, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousPreGoValues", e);
		}
		return rows;
	}

	

	@Override
	public List calculateGoOPeningStock(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.scalculateGoOPeningStock, new Object[] { voyage, voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in calculateFoOPeningStock", e);
		}
		return rows;
	}

	@Override
	public Double getPreVoyRateFo(String voyage) throws CustomException {
		Double FO_RATE = 0.0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreVoyRateFo, new Object[] { voyage });
			for (Map row : rows) {
				FO_RATE = ((BigDecimal) row.get("FO_RATE")).doubleValue();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreVoyRateFo", e);
		}
		return FO_RATE;
	}

	@Override
	public Double getFoRate(String voyage) throws CustomException {
		Double FO_RATE = 0.0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetforate, new Object[] { voyage });
			for (Map row : rows) {
				FO_RATE = ((BigDecimal) row.get("FO_RATE")).doubleValue();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getFoRate", e);
		}
		return FO_RATE;
	}

	@Override
	public Double getPreVoyRateGo(String voyage) throws CustomException {
		Double GO_RATE = 0.0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetPreVoyRateGo, new Object[] { voyage, voyage });
			for (Map row : rows) {
				GO_RATE = ((BigDecimal) row.get("DO_RATE")).doubleValue();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreVoyRateGo", e);
		}
		return GO_RATE;
	}

	@Override
	public Double getGoRate(String voyage) throws CustomException {
		Double GO_RATE = 0.0;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetGoRate, new Object[] { voyage });
			for (Map row : rows) {
				GO_RATE = ((BigDecimal) row.get("DO_RATE")).doubleValue();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getGoRate", e);
		}
		return GO_RATE;
	}

	@Override
	public List bunkerFoOPeningStock(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.foOPeningStock, new Object[] { voyage, voyage, voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerFoOPeningStock", e);
		}
		return rows;
	}

	@Override
	public List bunkerGoOPeningStock(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.goOPeningStock, new Object[] { voyage, voyage, voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerFoOPeningStock", e);
		}
		return rows;
	}

	@Override
	public List bunkerFoSupplied(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.foSupplied, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerFoSupplied", e);
		}
		return rows;
	}

	@Override
	public List bunkerGoSupplied(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.goSupplied, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in bunkerGoSupplied", e);
		}
		return rows;
	}

	@Override
	public List getSuppliedPresentVoyRateFo(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getSuppliedPresentVoyFo, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getSuppliedPresentVoyRateFo", e);
		}
		return rows;
	}

	@Override
	public List getSuppliedPresentVoyRateGo(String voyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getSuppliedPresentVoyGo, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getSuppliedPresentVoyRateGo", e);
		}
		return rows;
	}

	@Override
	public List bunkerCalcOPFoStock(String PreviousPrePrevoyage, String PreviousPrevoyage, String preVoyage) {
		List<Map<String, Object>> rows = null;
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.bunkerCalacOPFoStock, new Object[] { PreviousPrePrevoyage,PreviousPrevoyage, preVoyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.bunkerCalacOPGoStock, new Object[] { PreviousPrevoyage, preVoyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.bunkerCalcfoSupplied, new Object[] { fueltype,voyage,bunkerType });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.bunkerCalcgoSupplied, new Object[] { fueltype,voyage,bunkerType });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.bunkerfoSuppliedConsum, new Object[] {fueltype, voyage,bunkerType });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.bunkergoSuppliedConsum, new Object[] { fueltype, voyage,bunkerType  });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.singleInvoiceRevenueDetails, new Object[] { voyage });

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
			
			int offHireCnt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.CHK_OFF_HIRE, new Object[] { voyage , voyage }, Integer.class);
			
			if(offHireCnt == 0)
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.TS_THC_COST, new Object[] { voyage,voyage});
			else
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.OFH_TS_THC, new Object[] { voyage,voyage});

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.generalInvoiceRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.phcInvoiceRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.cnRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.dnRevenueDetails, new Object[] { voyage });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.jvRevenueDetails, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in jvRevenueDetails", e);
		}
		return rows;
	}

	@Override
	public List<PortTariffDetailsBean> getPortDetails(String voyageCode, String vesselCode) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();

		try {
			PortTariffDetailsBean bean = new PortTariffDetailsBean();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORTDETAILS,
					new Object[] { voyageCode,vesselCode, voyageCode });
			for (Map rowdetails : rows) {
				int i = 0;
				bean.setVesselCode(vesselCode);
				bean.setVoyageCode(voyageCode);
				bean.setPortCode(String.valueOf(rowdetails.get("from_port_id")));
				bean.setPortseq(String.valueOf(rowdetails.get("port_sequence")));
				bean.setSector(String.valueOf(rowdetails.get("sector_id")));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELIMP, new Object[] { vesselCode });
				PortTariffDetailsBean lbean = new PortTariffDetailsBean();

				String portCode = bean.getPortCode();
				String portseq = bean.getPortseq();
				lbean.setVesselCode(bean.getVesselCode());
				lbean.setVoyageCode(bean.getVoyageCode());
				lbean.setPortCode(bean.getPortCode());
				lbean.setPortseq(bean.getPortseq());
				lbean.setSector(bean.getSector());
				for (Map row : rows1) {
					lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
					lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
					lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));
					lbean.setRegtonnage(convertNullString(String.valueOf(row.get("Reg_ton"))));

				}

				String prevPort = "";
				String nextPort = "";
				List<Map<String, Object>> pervrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT,
						new Object[] { bean.getVoyageCode(), Integer.parseInt(bean.getPortseq()) - 1 });
				for (Map prev : pervrow) {
					prevPort = String.valueOf(prev.get("to_PORT"));
				}

				List<Map<String, Object>> nextrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT,
						new Object[] { bean.getVoyageCode(), Integer.parseInt(bean.getPortseq()) + 1 });
				for (Map next : nextrow) {
					nextPort = String.valueOf(next.get("to_PORT"));
				}

				if (!bean.getPortCode().equals("AEJE1") && !bean.getPortCode().equals("AEJE2") && !bean.getPortCode().equals("AEJE3")) {

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT,
							new Object[] { voyageCode, Integer.parseInt(portseq.trim()) });

					for (Map row : rows2) {
						System.out
								.println("TUG_BERTHING_HRS-->" + String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
						String tughr = isNumeric(
								convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"))) ? "1"
										: convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
						String untughr = isNumeric(
								convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0"))) ? "1"
										: convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0"));

						tughr = String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0");
						untughr = String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0");
						lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
						lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
						lbean.setDepartureDate(convertNullString(String.valueOf(row.get("DEPARTURE_DT"))));
						lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves")))));
						lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
						String totaltug = "";
						String totaluntug = "";
						if (bean.getPortCode().equals("KHF")) {
							totaltug = String.valueOf(
									Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs")))) * Double.parseDouble(tughr));
							totaluntug = String.valueOf(
									Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing")))) * Double.parseDouble(untughr));
						} else {
							totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
									* Math.round(Math.ceil(Double.parseDouble(tughr))));
							totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))))
									* Math.round(Math.ceil(Double.parseDouble(untughr))));
						}

						lbean.setTugBerthNo(totaltug);
						lbean.setTugUnberthNo(totaluntug);
						lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
						lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
						lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));
						lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));
						lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setTUGHRS(Double.parseDouble(totaltug) + Double.parseDouble(totaluntug));
						lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
						i++;
					}
				} else if (!prevPort.equals("JAL") && !prevPort.equals("JEB") && !prevPort.equals("JA3")) {
					String portseqence = "";
					String ports = "";
					List<Map<String, Object>> jabrows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_JABALI_PORTDETAILS,
							new Object[] { vesselCode, voyageCode, Integer.parseInt(bean.getPortseq()) });

					for (Map jabrowdetails : jabrows) {
						ports = String.valueOf(jabrowdetails.get("ports"));
						portseqence = String.valueOf(jabrowdetails.get("portseq"));

					}
					String allports[] = new String[10];
					String allportseq[] = new String[10];
					if (ports.indexOf(",") != ',') {
						allports = ports.split(",");
						allportseq = portseqence.split(",");
					} else {
						allports[0] = ports;
						allportseq[0] = portseqence;
					}
					double hatchcover = 0;
					double tughr = 0;
					double gearbox = 0;
					String departureDate = "";
					double tugBerthNo = 0.0;
					double tugunBerthNo = 0.0;

					for (int a = 0; a < allports.length; a++) {

						if (!allports[a].equals(bean.getPortCode()) && !allportseq[a].equals(bean.getPortseq())) {
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT,
									new Object[] { voyageCode, Integer.parseInt(allportseq[a]) });

							for (Map row : rows2) {

								if (a == 0) {
									tughr = Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
									tugBerthNo = Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								} else if (a == allports.length - 1) {
									tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
									tugunBerthNo = Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								}
								lbean.setDepartureDate(convertNullString(String.valueOf(row.get("DEPARTURE_DT"))));
								hatchcover = hatchcover + Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves"))));

								gearbox = gearbox + Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX"))));
								departureDate = convertNullString(String.valueOf(row.get("DEPARTURE_DT")));

								lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
								lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));
								lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
								lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));

								lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
								i++;

							}
						} else if (allports[a].equals(bean.getPortCode()) && allportseq[a].equals(bean.getPortseq())) {
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT,
									new Object[] { voyageCode, Integer.parseInt(portseq.trim()) });

							for (Map row : rows2) {

								lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
								lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
								lbean.setDepartureDate(convertNullString(String.valueOf(row.get("DEPARTURE_DT"))));
								departureDate = convertNullString(String.valueOf(row.get("DEPARTURE_DT")));
								hatchcover = hatchcover + Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves"))));
								// tughr = tughr +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
								// +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								gearbox = gearbox + Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX"))));
								tugBerthNo = tugBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								tugunBerthNo = tugunBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));

								if (a == 0) {
									tughr = Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
									tugBerthNo = Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								} else if (a == allports.length - 1) {
									tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
									tugunBerthNo = Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								}

								lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));

								lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));

								lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));

								lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
								i++;

							}
						}

					}
					System.out.println(lbean.getSector());
					lbean.setDepartureDate(departureDate);
					lbean.setHATCHCOVER(hatchcover);
					lbean.setGEARBOX(gearbox);
					System.out.println(tughr);
					lbean.setTUGHRS(tughr);
					lbean.setTugBerthNo(String.valueOf(tugBerthNo));
					lbean.setTugUnberthNo(String.valueOf(tugunBerthNo));

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.JABALI_TIME,
							new Object[] { lbean.getDepartureDate(), lbean.getBerthedDate(), lbean.getDepartureDate(), lbean.getArrivalDate() });

					for (Map row : rows2) {
						lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));

					}

				}

				lbean.setCurrency("USD");
				List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY,
						new Object[] { portCode.trim() });

				for (Map row : rows3) {
					lbean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
				}

				lbean.setExchangeRate(1.0);
				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
						new Object[] { lbean.getCurrency() });

				for (Map row : rows4) {
					lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row.get("VALUE")))));
				}

				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] { portCode.trim() });
				// lbean.setServicecount(0);
				for (Map row : rows5) {
					lbean.setServicecount(Integer.parseInt(String.valueOf(row.get("count")) == null || String.valueOf(row.get("count")).equals("null")
							? "0" : String.valueOf(row.get("count"))));
					lbean.setServiceTax(
							Integer.parseInt(String.valueOf(row.get("service_tax")) == null || String.valueOf(row.get("service_tax")).equals("null")
									? "0" : String.valueOf(row.get("service_tax"))));
				}

				if (i > 0) {

					lPortTariffDetailsBean.add(lbean);
				}

			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;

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

	@Override
	public List<Map<String, Object>> getCharterAmt(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getCharterAmt, new Object[] { voyage,voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterAmt", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getCharterAmtForCellComments(String voyage) throws CustomException {
		List<Map<String, Object>> rows = null;
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getCharterAmtForCellCommentsCHJV, new Object[] { voyage });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getCharterAmtForCellComments", e);
		}
		return rows;
	}

	
	
	@Override
	public boolean checkOffHire(String voyage) {
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rows1 = null;
		boolean onhire = false;
		try {
			
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.CheckvoyageInoffhire, new Object[] {  voyage });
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
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getCharterdiffDate, new Object[] { voyage, voyage });

			for (Map row : rows) {

				if (Double.parseDouble(String.valueOf(row.get("noOfDaysdiff"))) >= 1.0) {

					onhire = true;
				}
			}
		
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.CheckVslOPtrForOnhire, new Object[] { voyage, voyage });
				for (Map row : rows1) {
					if (Integer.parseInt(String.valueOf(row.get("cnt")))== 0) {
						onhire = true;
					}
				}
			}
			
			if(onhire == false){
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.CheckvoyageInOnhire, new Object[] {  voyage });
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

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}
			
			if("BT001".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireFOvalue, new Object[] { voyage });
			}
			else if("BT009".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireFOLSvalue, new Object[] { voyage });
			}
			else if("BT011".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireFOHSvalue, new Object[] { voyage });
			 }
			else if("BT012".equalsIgnoreCase(bunkerType )) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireFOVLSvalue, new Object[] { voyage });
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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireFoValuesWithRowNum, new Object[] { onHireVessel,completionDate });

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

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireGoValuesWithRowNum, new Object[] { onHireVessel,completionDate });

			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in sGetOnHireFoValuesWithRowNum", e);
		}
		return rows;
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

	@Override
	public List<Map<String, Object>> getonHireFoValuesvoyNull(String voyage) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {

			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireFoValues, new Object[] { onHireVessel });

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
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireFoValuesWithRowNum, new Object[] { onHireVessel,completionDate });
			}
			else if("BT009".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireFoValuesWithRowNumLS, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			}
			else if("BT011".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireFoValuesWithRowNumHS, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
			 }
			else if("BT012".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireFoValuesWithRowNumVLSFO, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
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
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireGoValuesWithRowNum, new Object[] { onHireVessel,completionDate });
			}
			else if("BT010".equalsIgnoreCase(bunkerType )) {
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireGoValuesWithRowNumLSMGO, new Object[] { fuelType,fuelType,onHireVessel,completionDate });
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

			rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getCharterCompComm, new Object[] { voyage, voyage });

			for (Map row1 : rows1) {

				commenceDt = String.valueOf(row1.get("COMMENCE_DATE"));
				commpletionDt = String.valueOf(row1.get("COMPLETION_DATE"));

			}
			if("BT002".equalsIgnoreCase(bunkerType)) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireGOvalue, new Object[] { voyage });
			}
			else if("BT010".equalsIgnoreCase(bunkerType)) {
				rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireGOLsvalue, new Object[] { voyage });
			}
		//	rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getonHireGOvalue, new Object[] { commpletionDt, commenceDt, onHireVessel });

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return rows1;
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
	public List<Map<String, Object>> getonHireGoValuesvoyNull(String voyage) {
		List<Map<String, Object>> rows = null;
		String[] parts = voyage.split("-");
		String onHireVessel = parts[0];
		try {
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sGetOnHireGoValues, new Object[] { onHireVessel });

			System.out.println("voyage fo :" + voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getThcUQRCost(String voyage) {
		List<Map<String, Object>> rows = new ArrayList<>();
		VoyageCosting Bean = new VoyageCosting();
		try {
			String portArr[] = Bean.getPort().trim().split("-");
			int iPortSeq = Integer.parseInt(portArr[0].trim());
			String sPortCode = portArr[1];
			/*if("PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(sPortCode)))
			rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_THC_AT_UQR_COST_PSA, new Object[] { voyage });
			else*/
				rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_THC_AT_UQR_COST, new Object[] { voyage });
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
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
			double kr, double loh,double Agamount,double Cbamount,double miscamount,double FOVLSCONS,double DOLSCON, double bunkerFOVLSRate, double bunkerFOHSRate, double bunkerGORate, double bunkerGOLSRate ) {

		try {
			
			int  checkVoyageCnt=0;

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCount, new Object[] { voyage });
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
					VoyageCostingQueryUtil.revenueAmount,
					new Object[] { voyage }, Double.class);

			System.out.println("commenceDate :" + commenceDate);
			System.out.println("completionDate :" + completionDate);

			jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCosting,
					vessel, voyage, hFo_Opening_Stock, hGo_Opening_Stock,
					fo_supply, go_supply, fOCONS, dOCON, hFo_Closing_Stock,
					hGo_Closing_Stock, charterHireCost, opeartionalCost,
					totFOConsumptionRate, totgOConsumptionRate, totFOVLSConsumptionRate,totgOLSConsumptionRate,maintotal,
					total, commenceDate, completionDate, revenue,
					JvCharterHire, charerHireCostPerDay, cl, awrp, ewri, kr,
					loh,Agamount,Cbamount,miscamount,FOVLSCONS,DOLSCON,bunkerFOVLSRate,bunkerFOHSRate,bunkerGORate,bunkerGOLSRate);

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}
	

	@Override
	public void insert_RVC_Review_Values(String vessel, String voyage, String commenceDate, String completionDate) {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			System.out.println("commenceDate :" + commenceDate);
			System.out.println("completionDate :" + completionDate);

			jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCosting_RVC_REVIEW, vessel, voyage,commenceDate, completionDate, userDetails.getUserId() );

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public void insertValuesSummary(String vessel, String voyage,VoyageCosting bean) {

		try {
			
			int  checkVoyageCnt=0;

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountSummary, new Object[] { voyage });
			for (Map row : rows) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (checkVoyageCnt > 0) {
				String deleteVoyage = " delete from voyage_costing_summary where voyage= '"+voyage+"'";
				jdbcTemplate.update(deleteVoyage);
			} 
		
			
			for(VoyageCosting bean1:bean.getSummaryList()){
				
			jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCostingsummary,voyage,bean1.getCostType(),bean1.getActual(),bean1.getProforma(),bean1.getActual()-bean1.getProforma(),bean1.getRemark());
			
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public VoyageCostingResultBean checkNextVoyageArrivalReport(String voyage) {
		VoyageCostingResultBean objVoyageCostingResultBean =new VoyageCostingResultBean();
		int	checkVoyageCnt =0;
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkNextVoyageArrivalReport, new Object[] {  voyage });
				for (Map row : rows) {
				 	checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
				 	if(checkVoyageCnt == 0){ 
						//String status = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.CHECK_CLOSE_STATUS, new Object[] { voyage }, String.class);
						Integer status = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.CHECK_CLOSE_STATUS, new Object[] { voyage }, Integer.class);
				 		//if(status.equalsIgnoreCase("Close")){
						
						if(status > 0){
					 		objVoyageCostingResultBean.setStatus(true);
				 		}else{
				 			objVoyageCostingResultBean.setStatus(false);	
				 			objVoyageCostingResultBean.setUserId(userDetails.getUserId());
				 		}
				 	}else if(checkVoyageCnt > 0){
				 		objVoyageCostingResultBean.setStatus(true);
				 	}
				}
				
		List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkTdrPendingPort, new Object[] {  voyage });	
		for (Map row : rows1) {
		 		objVoyageCostingResultBean.setTdrApproveStatus(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))));
		}
			
		}catch(DataAccessException e){
			//LOGGER.error("Error in checkNextVoyageArrivalReport", e);
		}
		 
		return objVoyageCostingResultBean;
	}

	@Override
	public VoyageCostingResultBean checkRVCReviewVoyageApproval(String voyage) {
		VoyageCostingResultBean objVoyageCostingResultBean =new VoyageCostingResultBean();
		int	checkVoyageCnt =0;
 		objVoyageCostingResultBean.setStatus(false);	
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
 			objVoyageCostingResultBean.setUserId(userDetails.getUserId());

			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkRVCReviewVoyageApproval, new Object[] {  voyage });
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
	public VoyageCostingResultBean getPendingWPRVoyageCosting(String voyage) {
		VoyageCostingResultBean objVoyageCostingResultBean =new VoyageCostingResultBean();
		VoyageCosting bean =new VoyageCosting();
		int	checkVoyageCnt =0;
		try{}catch(DataAccessException e){
			//LOGGER.error("Error in checkNextVoyageArrivalReport", e);
		}
		 
		return objVoyageCostingResultBean;
	}

	@Override
	public VoyageCostingResultBean checkTdrApproved(String voyage) {
		VoyageCostingResultBean objVoyageCostingResultBean =new VoyageCostingResultBean();
		 String port="";
		try{
			
		List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkTdrPendingPort, new Object[] {  voyage });	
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
			 lvoyageCosting = jdbcTemplate.queryForList(VoyageCostingQueryUtil.GET_INSURANCE_DETAILS, new Object[] { voyage });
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
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TERMINAL_STEVEDORE_CNNGB, new Object[] {  port, voyage, port, voyage, port, portSeq, voyage, port, port , voyage, port, portSeq, voyage, port, portSeq, voyage, port }, Double.class);
					
				}else{
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TERMINAL_STEVEDORE, new Object[] { port , voyage , port , portSeq, voyage , port , portSeq,voyage , port }, Double.class);	
				}*/
				
				
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[] {  voyage , port , portSeq }, Double.class);
			}
			else if("tally".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TALLY_NEW, new Object[] { voyage , port ,portSeq }, Double.class);	
			}
			else if("agency".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.AGENYC_CRC_NEW, new Object[] { voyage , port ,portSeq }, Double.class);	
			}
			else if("lashing".equalsIgnoreCase(cost)){
				/*int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_Galex_Cix, new Object[] {voyage},Integer.class);

				if(port.equalsIgnoreCase("KRPUS")){
					amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.LASHING, new Object[] { port , voyage , port ,portSeq, voyage , port ,portSeq,voyage , port }, Double.class);	
				}else{
					if(count>0){
						amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.LASHING_Galex_Cix, new Object[] { port , voyage , port ,portSeq, voyage , port ,portSeq, voyage , port,port }, Double.class);	
					}
				}*/
				
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.LASHING_GALEX_CIX_NEW, new Object[] {voyage , port ,portSeq}, Double.class);
			}
			else if("audit".equalsIgnoreCase(cost)){
				amount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.AUDIT_COST, new Object[] {  voyage }, Double.class);	
			}
			
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getChina port values", e);
		}
		return amount;
	}


	@Override
	public List<VoyageCosting> terminalStevedore(VoyageCosting objVoyageCosting) {
		
		List<VoyageCosting> searchList = new ArrayList<>();
		
		
		try{
			//searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1,new Object[]{voyageCode});
		
			searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1, new Object[] { objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(),objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(),objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			
					
		
		}catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
		return searchList;
	}
	
	@Override
	public List<VoyageCosting> terminalStevedore1(String voyageCode, String port) {
			
		List<VoyageCosting> searchList = new ArrayList<>();
		
		try{
			//searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1,new Object[]{voyageCode});
			
			searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE2(voyageCode,port),
					new BeanPropertyRowMapper<>(VoyageCosting.class));
					
		
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return searchList;
	}
	
	
	@Override
	public List<VoyageCosting> tallyList(VoyageCosting objVoyageCosting) {
		
		List<VoyageCosting> AgencyList = new ArrayList<>();
		List<VoyageCosting> AgencyList1 = new ArrayList<>();

		
		try{
			//searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1,new Object[]{voyageCode});
			
			
			AgencyList = jdbcTemplate.query(VoyageCostingQueryUtil.TALLYLIST, new Object[] { objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo() },
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			

			AgencyList1 = jdbcTemplate.query(VoyageCostingQueryUtil.TALLYLIST_KRPUS, new Object[] { objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo() },
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			AgencyList.addAll(AgencyList1);
			
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return AgencyList;
	}


	@Override
public List<VoyageCosting> agencycrc(VoyageCosting objVoyageCosting) {
		
		List<VoyageCosting> TallyList = new ArrayList<>();
		
		try{
			//searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1,new Object[]{voyageCode});
			
			TallyList = jdbcTemplate.query(VoyageCostingQueryUtil.AGENCYLIST, new Object[] { objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
		
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return TallyList;
	}
	
	@Override
public List<VoyageCosting> lashing(VoyageCosting objVoyageCosting) {
		
		List<VoyageCosting> lashing = new ArrayList<>();
		List<VoyageCosting> galexCix = new ArrayList<>();
		List<VoyageCosting> xiamen1001 = new ArrayList<>();

		
		try{
			//searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1,new Object[]{voyageCode});
			/*int count = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.KRPUS_count, new Object[] {objVoyageCosting.getVoyageNo()},Integer.class);
			
			if(count>0){*/
				
				lashing = jdbcTemplate.query(VoyageCostingQueryUtil.LASHING_Export_Excel, new Object[] {objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo() },
						new BeanPropertyRowMapper<>(VoyageCosting.class));
//			}else{
				
				int count1 = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_Galex_Cix, new Object[] {objVoyageCosting.getVoyageNo()},Integer.class);

				if(count1>0){
					
				galexCix = jdbcTemplate.query(VoyageCostingQueryUtil.LASHING_Galex_Cix_Export_Excel, new Object[] { objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo() },
							new BeanPropertyRowMapper<>(VoyageCosting.class));
					
				}else if(objVoyageCosting.getVoyageNo().equalsIgnoreCase("XIAM-1001")){
					
					xiamen1001 = jdbcTemplate.query(VoyageCostingQueryUtil.LASHING_Xiamen_1001_Export_Excel, new Object[] {  objVoyageCosting.getVoyageNo(), objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo() , objVoyageCosting.getVoyageNo()  },
							new BeanPropertyRowMapper<>(VoyageCosting.class));
					
				}
//			}
				
				lashing.addAll(galexCix);
				lashing.addAll(xiamen1001);

		
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return lashing;
	}
	
	@Override
	public String getNextVoyage(String voyage) throws CustomException {
		// TODO Auto-generated method stub
		String nxtVoyage = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.sgetNxtVoy, new Object[] { voyage });
			for (Map row : rows) {
				nxtVoyage = (String) row.get("next_voyage");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPreviousVoyage", e);
		}
		return nxtVoyage;
	
	}
	
	
	@Override
	public List<VoyageCosting> additionalChargelist(VoyageCosting objVoyageCosting) {
		
		List<VoyageCosting> additionalChargelist = new ArrayList<>();
		List<VoyageCosting> additionalChargelist1 = new ArrayList<>();

		
		try{
			//searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1,new Object[]{voyageCode});
			
			
			additionalChargelist = jdbcTemplate.query(VoyageCostingQueryUtil.Additional_Charge_Tally_KRPUS, new Object[] { objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			additionalChargelist1 = jdbcTemplate.query(VoyageCostingQueryUtil.Additional_Charge_Lashing_KRPUS, new Object[] { objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			additionalChargelist.addAll(additionalChargelist1);
			
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return additionalChargelist;
	}
	
	
	@Override
	public List<VoyageCosting> additionalChargelistChina(VoyageCosting objVoyageCosting) {
		
		List<VoyageCosting> additionalChargelist = new ArrayList<>();
		List<VoyageCosting> additionalChargelist1 = new ArrayList<>();
		List<VoyageCosting> additionalChargelist2 = new ArrayList<>();
		List<VoyageCosting> additionalChargelist3 = new ArrayList<>();
		List<VoyageCosting> additionalChargelist4 = new ArrayList<>();

		
		try{
			//searchList = jdbcTemplate.query(VoyageCostingQueryUtil.TERMINAL_STEVEDORE1,new Object[]{voyageCode});
			
			
			additionalChargelist = jdbcTemplate.query(VoyageCostingQueryUtil.Additional_Charge_Stevedore_CNSHA, new Object[] { objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			additionalChargelist1 = jdbcTemplate.query(VoyageCostingQueryUtil.Additional_Charge_Stevedore_CNXMN, new Object[] { objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			additionalChargelist2 = jdbcTemplate.query(VoyageCostingQueryUtil.Additional_Charge_Stevedore_CNDCB, new Object[] { objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			additionalChargelist3 = jdbcTemplate.query(VoyageCostingQueryUtil.Additional_Charge_Stevedore_CNTAO, new Object[] { objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			additionalChargelist4 = jdbcTemplate.query(VoyageCostingQueryUtil.Additional_Charge_Stevedore_CNNGB, new Object[] { objVoyageCosting.getVoyageNo()},
					new BeanPropertyRowMapper<>(VoyageCosting.class));
			
			
			
			additionalChargelist.addAll(additionalChargelist1);
			additionalChargelist.addAll(additionalChargelist2);
			additionalChargelist.addAll(additionalChargelist3);
			additionalChargelist.addAll(additionalChargelist4);
			
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return additionalChargelist;
	}

	@Override
	public String getVoyagePortRotation(String voyage) {
		String portRotation = "";
		try{
			portRotation = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.get_port_rotation, new Object[] { voyage }, String.class);
		}catch(DataAccessException e){
			e.printStackTrace();
		}
		return portRotation;
	}
	
	@Override
	public VoyageCostingResultBean updateRVCReviewHOD(VoyageCosting bean) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int  checkVoyageCnt=0;
			int  checkVoyageHODReviewed=0;
			List<Map<String, Object>>  rowAppr = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC, new Object[] { bean.getVoyageNo() });
			for (Map row : rowAppr) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}
			if (checkVoyageCnt > 0 ) {
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_review_command_HOD, new Object[] { bean.getVoyageNo() });
				for (Map row : rows) {
					checkVoyageHODReviewed = Integer.parseInt(String.valueOf(row.get("cnt")));
				}
				if (checkVoyageHODReviewed > 0) {
					resultBean.setMessage("HOD Review already sumitted for this voyage!");
					resultBean.setSuccess(false);
				} else {
					jdbcTemplate.update(VoyageCostingQueryUtil.updateVoyageCosting_RVC_review_command_HOD, bean.getReview(), bean.getCommand(),'Y', userDetails.getUserId(), bean.getVoyageNo() );
					sendMailforHODReview(bean);
					resultBean.setMessage("success");
					resultBean.setSuccess(true);
				}
			} else {
				List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_review_command_HOD, new Object[] { bean.getVoyageNo() });
				for (Map row : rows) {
					checkVoyageHODReviewed = Integer.parseInt(String.valueOf(row.get("cnt")));
				}
				if (checkVoyageHODReviewed > 0) {
					resultBean.setMessage("HOD Review already sumitted for this voyage!");
					resultBean.setSuccess(false);
				} else {
					jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCosting_RVC_review_command_HOD, bean.getVoyageNo(), bean.getPortRotation(), bean.getReview(), bean.getCommand(),'Y', userDetails.getUserId(), userDetails.getUserId());
					sendMailforHODReview(bean);
					resultBean.setMessage("success");
					resultBean.setSuccess(true);
				}
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in updateRVCReview", e1);
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	public boolean sendMailforHODReview(VoyageCosting bean) {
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
	public VoyageCostingResultBean updateRVCReviewCapt(VoyageCosting bean) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int  checkVoyageCnt=0;
			int  checkVoyageApprove=0;
			int  checkVoyageHODCount =0;
			int  checkVoyageManagerCount=0;
			List<Map<String, Object>>  rowAppr = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC, new Object[] { bean.getVoyageNo() });
			for (Map row : rowAppr) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}
			
			if (userDetails.getUserId().equalsIgnoreCase("M001") || userDetails.getUserId().equalsIgnoreCase("E046")) {
				if (checkVoyageCnt > 0 ) {
					int  checkVoyage=0;
					List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_review_command_Capt, new Object[] { bean.getVoyageNo() });
					for (Map row : rows1) {
						checkVoyage = Integer.parseInt(String.valueOf(row.get("cnt")));
					}
					if (checkVoyage > 0) {
						resultBean.setMessage("Manager Review already sumitted for this voyage!");
						resultBean.setSuccess(false);
					} else {
						jdbcTemplate.update(VoyageCostingQueryUtil.updateVoyageCosting_RVC_review_command_capt, bean.getReview(), bean.getCommand(),'Y', userDetails.getUserId(), bean.getVoyageNo() );
						resultBean.setMessage("success");
						resultBean.setSuccess(true);
					}
				} else {
					List<Map<String, Object>>  rows2 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_review_command_Capt, new Object[] { bean.getVoyageNo() });
					for (Map row : rows2) {
						checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
					}
					if (checkVoyageCnt > 0) {
						resultBean.setMessage("Manager Review already sumitted for this voyage!");
						resultBean.setSuccess(false);
					} else {
						jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCosting_RVC_review_command_capt, bean.getVoyageNo(), bean.getPortRotation(), bean.getReview(), bean.getCommand(),'Y', userDetails.getUserId(), userDetails.getUserId());
						resultBean.setMessage("success");
						resultBean.setSuccess(true);
					}				
				}
			} else {

				checkVoyageHODCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.checkCountRVC_review_command_HOD, new Object[] { bean.getVoyageNo() }, Integer.class);

				checkVoyageManagerCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.checkCountRVC_review_command_Capt, new Object[] { bean.getVoyageNo() }, Integer.class);

				if (checkVoyageCnt > 0 ) {
					if (checkVoyageManagerCount > 0) {
						resultBean.setMessage("Manager Review already sumitted for this voyage!");
						resultBean.setSuccess(false);
					} else if (checkVoyageHODCount == 0) {
						resultBean.setMessage("HOD Review not done for this voyage, please review!");
						resultBean.setSuccess(false);
					} else if (checkVoyageHODCount > 0 && checkVoyageManagerCount == 0) {
						jdbcTemplate.update(VoyageCostingQueryUtil.updateVoyageCosting_RVC_review_command_capt, bean.getReview(), bean.getCommand(),'Y', userDetails.getUserId(), bean.getVoyageNo() );
						resultBean.setMessage("success");
						resultBean.setSuccess(true);
					} else {
						resultBean.setMessage("Failed to submit!");
						resultBean.setSuccess(false);
					}
				} else {
					resultBean.setMessage("HOD Review not done for this voyage, please review!");
					resultBean.setSuccess(false);				
				/*
				List<Map<String, Object>>  rows2 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_review_command_Capt, new Object[] { bean.getVoyageNo() });
				for (Map row : rows2) {
					checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
				}
				if (checkVoyageCnt > 0) {
					resultBean.setMessage("Manager Command & Review already sumitted for this voyage!");
					resultBean.setSuccess(false);
				} else {
					jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCosting_RVC_review_command_capt, bean.getVoyageNo(), bean.getPortRotation(), bean.getReview(), bean.getCommand(),'Y', userDetails.getUserId(), userDetails.getUserId());
					resultBean.setMessage("success");
					resultBean.setSuccess(true);
				}
				*/
				}
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in updateRVCReviewCapt", e1);
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	@Override
	public VoyageCostingResultBean approveVoyage(VoyageCosting bean) {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			int  checkVoyageCnt=0;
			int  checkVoyageApprove=0;
			int  checkVoyageHODCount =0;
			int  checkVoyageManagerCount=0;
			List<Map<String, Object>>  rowAppr = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC, new Object[] { bean.getVoyageNo() });
			for (Map row : rowAppr) {
				checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}
			
			if (userDetails.getUserId().equalsIgnoreCase("M001") || userDetails.getUserId().equalsIgnoreCase("E046")) {
				if (checkVoyageCnt > 0 ) {
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_Approve, new Object[] { bean.getVoyageNo() });
					for (Map row : rows) {
						checkVoyageApprove = Integer.parseInt(String.valueOf(row.get("cnt")));
					}
					if (checkVoyageApprove > 0) {
						resultBean.setMessage("Already Approved for this voyage!");
						resultBean.setSuccess(false);
					} else {
						jdbcTemplate.update(VoyageCostingQueryUtil.updateVoyageCosting_RVC_Approve, 'Y', userDetails.getUserId(), bean.getVoyageNo());
						resultBean.setMessage("success");
						resultBean.setSuccess(true);
					}
				} else {
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_Approve, new Object[] { bean.getVoyageNo() });
					for (Map row : rows) {
						checkVoyageApprove = Integer.parseInt(String.valueOf(row.get("cnt")));
					}
					if (checkVoyageApprove > 0) {
						resultBean.setMessage("Already Approved for this voyage!");
						resultBean.setSuccess(false);
					} else {
						jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCosting_RVC_Approve, bean.getVoyageNo(), bean.getPortRotation(), 'Y', userDetails.getUserId(), userDetails.getUserId());
						resultBean.setMessage("success");
						resultBean.setSuccess(true);
					}
				}
			} else {
				if (checkVoyageCnt > 0 ) {
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_Approve, new Object[] { bean.getVoyageNo() });
					for (Map row : rows) {
						checkVoyageApprove = Integer.parseInt(String.valueOf(row.get("cnt")));
					}
					checkVoyageHODCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.checkCountRVC_review_command_HOD, new Object[] { bean.getVoyageNo() }, Integer.class);

					checkVoyageManagerCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.checkCountRVC_review_command_Capt, new Object[] { bean.getVoyageNo() }, Integer.class);

					if (checkVoyageApprove > 0) {
						resultBean.setMessage("Already Approved for this voyage!");
						resultBean.setSuccess(false);
					} else if (checkVoyageHODCount == 0) {
						resultBean.setMessage("HOD Review not done for this voyage, please review!");
						resultBean.setSuccess(false);
					} else if (checkVoyageManagerCount == 0) {
						resultBean.setMessage("Manager Review not done for this voyage, please review!");
						resultBean.setSuccess(false);
					} else if (checkVoyageHODCount > 0 && checkVoyageManagerCount > 0) {
						jdbcTemplate.update(VoyageCostingQueryUtil.updateVoyageCosting_RVC_Approve, 'Y', userDetails.getUserId(), bean.getVoyageNo());
						resultBean.setMessage("success");
						resultBean.setSuccess(true);
					}
				} else {
					resultBean.setMessage("HOD and Manager Review was not submitted for this voyage. You cannot review!");
					resultBean.setSuccess(false);
					/*
					List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.checkCountRVC_Approve, new Object[] { bean.getVoyageNo() });
					for (Map row : rows) {
						checkVoyageCnt = Integer.parseInt(String.valueOf(row.get("cnt")));
					}
					if (checkVoyageCnt > 0) {
						resultBean.setMessage("Already Approved for this voyage!");
						resultBean.setSuccess(false);
					} else {
						jdbcTemplate.update(VoyageCostingQueryUtil.insertVoyageCosting_RVC_Approve, bean.getVoyageNo(), bean.getPortRotation(), 'Y', userDetails.getUserId(), userDetails.getUserId());
						resultBean.setMessage("success");
						resultBean.setSuccess(true);
					}
					 */
				}
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			//LOGGER.error("Error in updateRVCReview", e1);
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	public VoyageCosting getrvcdetails(String voyage) {
		VoyageCosting bean = new VoyageCosting();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getRVCDetails, new Object[] { voyage, userDetails.getUserId() });
			for (Map row : rows) {
				bean.setRvcRegenDate(String.valueOf(row.get("cnt")));
			}
			List<Map<String, Object>>  rows1 = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getActualCompletionDate, new Object[] { voyage });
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
	public VoyageCosting getrvcdetailsReviewed(String voyage) {
		VoyageCosting bean = new VoyageCosting();
		try {
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getRVCDetailsReviewed, new Object[] { voyage });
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
		polList = jdbcTemplate.queryForList(VoyageCostingQueryUtil.getPOLList,String.class);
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
			 golsrate = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.getGOLSAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return golsrate;
	}

	@Override
	public double getAVTFOLSrate(String voyage) {
		// TODO Auto-generated method stub
		double folsrate = 0;
		try{
			folsrate = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.getFOLSAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return folsrate;
	}

	@Override
	public double getAVTFOrate(String voyage) {
		// TODO Auto-generated method stub
		double forate = 0;
		try{
			forate = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.getFOAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return forate;
	}

	@Override
	public double getAVTGOrate(String voyage) {
		// TODO Auto-generated method stub
		double gorate = 0;
		try{
			gorate = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.getGOAVTrate, new Object[] { voyage }, Double.class);
		}catch(Exception e){
			
		}
		return gorate;
	}


	@Override
	public VoyageCostingResultBean getChartValues(String fromDate, String toDate, String service, String vessel, String voyage) {
		VoyageCostingResultBean  resultBean = new VoyageCostingResultBean();
		List<VoyageCosting> searchList = new ArrayList<>();
		String query1 = "" ;
		String whereCond = "" ;
 		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			if (vessel != null && vessel != "") {
 					whereCond += " and vessel_name in (select vessel_name from  vessel_master where vessel_code = '" + vessel + "' ) "; 
			}
			
			if (voyage != null && voyage != "") {
 					whereCond += " and voyage_no = '" + voyage + "' "; 
			}
			
			query1 += "SELECT sector_id,avg(proforma) proforma,avg(performed) performed,avg(proformavs) proformavs,avg(actualvs) actualvs FROM vw_pending_wpr_performance_sailing_report_pr('" + fromDate + "', '" + toDate + "') where sector_id in  (select * from regexp_split_to_table('" + service + "',',')) " + whereCond + " group by sector_id";
 			System.out.println(query1);
			searchList = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(VoyageCosting.class));
			resultBean.setSearchChartList(searchList);
 
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getStatementOfFactsValues", e);
		}
		return resultBean ;
	}


	@Override
	public VoyageCostingResultBean getSearchValues(String fromDate, String toDate, String service, String vessel, String voyage) {
		VoyageCostingResultBean  resultBean = new VoyageCostingResultBean();
		List<VoyageCosting> searchList = new ArrayList<>();
		String query1 = "" ;
		String whereCond = "" ;
 		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			if (vessel != null && vessel != "") {
 					whereCond += " and vessel_name  =  (select vessel_name from vessel_master where vessel_code = '" + vessel + "') "; 
			}
			
			if (voyage != null && voyage != "") {
 					whereCond += " and voyage_no = '" + voyage + "' "; 
			}
			
			searchList = jdbcTemplate.query(VoyageCostingQueryUtil.getSearchPortRotation  + whereCond, new Object[] { fromDate,toDate,service },new BeanPropertyRowMapper<>(VoyageCosting.class));
 		
			 
			resultBean.setSearchChartList(searchList);
			
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F3660", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
 
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getStatementOfFactsValues", e);
		}
		return resultBean ;
	}
	
	@Override
	@Transactional
	public VoyageCostingResultBean getCostDetails(String voyageId) throws Exception {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		try {
			resultBean.setSuccess(false);
			List<VoyageCosting> CostDetails = new ArrayList<>();
			CostDetails = jdbcTemplate.query(VoyageCostingQueryUtil.GET_COST_DETAILS, new Object[] { voyageId }, new BeanPropertyRowMapper<>(VoyageCosting.class));
			resultBean.setCostList(CostDetails);
			resultBean.setSuccess(true);

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return resultBean;
	}
	
	
	@Override
	@Transactional
	public VoyageCostingResultBean getButtonUserRights() {
		VoyageCostingResultBean resultBean = new VoyageCostingResultBean();
		String draftRvcExportUsers = "";
		String voyageWithoutApproveRvcUsers = "";
		try {
			draftRvcExportUsers = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.DRAFT_RVC_EXPORT_USERS, String.class);
			voyageWithoutApproveRvcUsers = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.VOYAGE_WITHOUT_APPROVE_RVC_USERS, String.class);
			resultBean.setDraftRvcExportUsers(draftRvcExportUsers);
			resultBean.setVoyageWithoutApproveRvcUsers(voyageWithoutApproveRvcUsers);
			resultBean.setSuccess(true);

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public List<VoyageCosting> getRvcVoyageCloseList() {
		List<VoyageCosting> list = new ArrayList<>();
		list = jdbcTemplate.query(VoyageCostingQueryUtil.GET_RVC_VOYAGE_CLOSE_LIST, new BeanPropertyRowMapper<VoyageCosting>(VoyageCosting.class));
		return list;
	}
	
}