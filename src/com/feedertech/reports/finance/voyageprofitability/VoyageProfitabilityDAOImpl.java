package com.feedertech.reports.finance.voyageprofitability;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.reports.finance.profitandloss.ProfitAndLossBean;

@Repository
public class VoyageProfitabilityDAOImpl implements VoyageProfitabilityDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	
	@Override
	public VoyageProfitabilityResultBean getVoyageProfitabilityReport(VoyageProfitabilityBean voyageProfitabilityBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	    VoyageProfitabilityResultBean resultBean =new VoyageProfitabilityResultBean();
		try {

				 List<VoyageProfitabilityBean> list = jdbcTemplate.query(VoyageProfitabilityQueryUtil.GET_VOY_PROF_REPORT_DATA, new Object[] 
						 {voyageProfitabilityBean.getCompanyCode(),voyageProfitabilityBean.getVesselcode(),voyageProfitabilityBean.getVoyage(),voyageProfitabilityBean.getFromDate(),voyageProfitabilityBean.getToDate()},
						 new BeanPropertyRowMapper<>(VoyageProfitabilityBean.class));
				  resultBean.setVoyageProfitabilityList(list);
			  
				  String fromDate = "";
				  String toDate = "";
				  
		        List<Map<String, Object>> voyProfReport = jdbcTemplate.queryForList(
		        		VoyageProfitabilityQueryUtil.GET_VOY_DET,
		        		new Object[] {
                        		voyageProfitabilityBean.getVesselcode(),voyageProfitabilityBean.getVoyage(),fromDate,toDate
		                        });
		        
		        List<VoyageProfitabilityBean> voyageList = new ArrayList<>();
		        
		        for(Map<String, Object> row : voyProfReport) {
		        	VoyageProfitabilityBean bean = new VoyageProfitabilityBean();
		            
		        	// Basic Voyage Details
		            bean.setVoyage(row.get("port_rotation") != null ? row.get("port_rotation").toString() : "");
		            
		            // Sailing / Dates
		            bean.setSailingDate(row.get("completion_date") != null ? row.get("completion_date").toString() : "");
		            
		            // Commence Date (ETA maybe)
		            bean.setCommenceDate(row.get("commence_date") != null 
		                    ? row.get("commence_date").toString() : "");

		            // Proforma Days
		            bean.setProformaDays(row.get("proformadays") != null 
		                    ? row.get("proformadays").toString() : "0");
		            
		            // Total TEUs
		            bean.setTotalTeusLoaded(
		            	    (row.get("total_teus") != null ? row.get("total_teus").toString() : "0")
		            	    + " ( FULL : "
		            	    + (row.get("total_full") != null ? row.get("total_full").toString() : "0")
		            	    + ", EMPTY : "
		            	    + (row.get("total_empty") != null ? row.get("total_empty").toString() : "0")
		            	    + " )"
		            	);

		         // Bunker Consumption (Combine all fuel values if needed)
		            double totalBunker = 0.0;
		            double totalBunkerFO = 0.0;
		            double totalBunkerDO = 0.0;

		            if (row.get("total_focons") != null)
		            	totalBunkerFO += ((Number) row.get("total_focons")).doubleValue();

		            if (row.get("total_docon") != null)
		            	totalBunkerDO += ((Number) row.get("total_docon")).doubleValue();

		            if (row.get("total_folscons") != null)
		            	totalBunkerFO += ((Number) row.get("total_folscons")).doubleValue();

		            if (row.get("total_fohscons") != null)
		            	totalBunkerFO += ((Number) row.get("total_fohscons")).doubleValue();

		            if (row.get("total_fovlscons") != null)
		            	totalBunkerFO += ((Number) row.get("total_fovlscons")).doubleValue();

		            if (row.get("total_domgocons") != null)
		            	totalBunkerDO += ((Number) row.get("total_domgocons")).doubleValue();

		            totalBunkerFO = Math.round(totalBunkerFO * 100.0) / 100.0;
		            totalBunkerDO = Math.round(totalBunkerDO * 100.0) / 100.0;
		            
		            bean.setBunkerConsumption(String.valueOf("FO = " + totalBunkerFO + "       DO = " + totalBunkerDO));
		            
		            bean.setVoyageTotalDays((row.get("rv_days") != null
		                    ? row.get("rv_days").toString() : "0"));

		            // TEU / tonnage utilization (onboard-per-leg avg via voyage_rob_details)
		            populateUtilization(bean, voyageProfitabilityBean.getVoyage());

		            voyageList.add(bean);
		        }

		        resultBean.setVoyageList(voyageList);
			  resultBean.setSuccess(true);
			

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public VoyageProfitabilityResultBean viewSummary(VoyageProfitabilityBean voyageProfitabilityBean) {

	    VoyageProfitabilityResultBean resultBean =new VoyageProfitabilityResultBean();
		try {

				 List<VoyageProfitabilityBean> list = jdbcTemplate.query(VoyageProfitabilityQueryUtil.VIEW_SUMMARY, new Object[] 
						 {voyageProfitabilityBean.getCompanyCode(),voyageProfitabilityBean.getVesselcode(),voyageProfitabilityBean.getVoyage(),voyageProfitabilityBean.getFromDate(),voyageProfitabilityBean.getToDate()},
						 new BeanPropertyRowMapper<>(VoyageProfitabilityBean.class));
				  resultBean.setVoyageProfitabilityList(list);
			
				  String fromDate = "";
				  String toDate = "";
				  
				  List<Map<String, Object>> voyProfReport = jdbcTemplate.queryForList(
			        		VoyageProfitabilityQueryUtil.GET_VOY_DET,
			        		new Object[] {
	                        		voyageProfitabilityBean.getVesselcode(),voyageProfitabilityBean.getVoyage(),fromDate,toDate
			                        });
			        
			        List<VoyageProfitabilityBean> voyageList = new ArrayList<>();
			        
			        for(Map<String, Object> row : voyProfReport) {
			        	VoyageProfitabilityBean bean = new VoyageProfitabilityBean();
			            
			        	// Basic Voyage Details
			            bean.setVoyage(row.get("port_rotation") != null ? row.get("port_rotation").toString() : "");
			            
			            // Sailing / Dates
			            bean.setSailingDate(row.get("completion_date") != null ? row.get("completion_date").toString() : "");
			            
			            // Commence Date (ETA maybe)
			            bean.setCommenceDate(row.get("commence_date") != null 
			                    ? row.get("commence_date").toString() : "");

			            // Proforma Days
			            bean.setProformaDays(row.get("proformadays") != null 
			                    ? row.get("proformadays").toString() : "0");
			            
			            // Total TEUs
			            bean.setTotalTeusLoaded(
			            	    (row.get("total_teus") != null ? row.get("total_teus").toString() : "0")
			            	    + " ( FULL : "
			            	    + (row.get("total_full") != null ? row.get("total_full").toString() : "0")
			            	    + ", EMPTY : "
			            	    + (row.get("total_empty") != null ? row.get("total_empty").toString() : "0")
			            	    + " )"
			            	);

			            // Bunker Consumption (Combine all fuel values if needed)
			            double totalBunker = 0.0;
			            double totalBunkerFO = 0.0;
			            double totalBunkerDO = 0.0;

			            if (row.get("total_focons") != null)
			            	totalBunkerFO += ((Number) row.get("total_focons")).doubleValue();

			            if (row.get("total_docon") != null)
			            	totalBunkerDO += ((Number) row.get("total_docon")).doubleValue();

			            if (row.get("total_folscons") != null)
			            	totalBunkerFO += ((Number) row.get("total_folscons")).doubleValue();

			            if (row.get("total_fohscons") != null)
			            	totalBunkerFO += ((Number) row.get("total_fohscons")).doubleValue();

			            if (row.get("total_fovlscons") != null)
			            	totalBunkerFO += ((Number) row.get("total_fovlscons")).doubleValue();

			            if (row.get("total_domgocons") != null)
			            	totalBunkerDO += ((Number) row.get("total_domgocons")).doubleValue();

			            totalBunkerFO = Math.round(totalBunkerFO * 100.0) / 100.0;
			            totalBunkerDO = Math.round(totalBunkerDO * 100.0) / 100.0;
			            
			            bean.setBunkerConsumption(String.valueOf("FO = " + totalBunkerFO + "       DO = " + totalBunkerDO));


			            bean.setVoyageTotalDays((row.get("rv_days") != null
			            		? row.get("rv_days").toString() : "0"));

			            // TEU / tonnage utilization (onboard-per-leg avg via voyage_rob_details)
			            populateUtilization(bean, voyageProfitabilityBean.getVoyage());

			            voyageList.add(bean);
			        }

			        resultBean.setVoyageList(voyageList);
			  resultBean.setSuccess(true);
			

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	/**
	 * Populates TEU and tonnage utilization on the voyage-detail bean using the onboard
	 * quantities (robteus / robtons) from voyage_rob_details, averaged over the laden
	 * legs and divided by vessel nominal TEUs / DWT (see GET_VOY_UTILIZATION). Any
	 * failure or missing capacity leaves '-' so the report still renders.
	 */
	private void populateUtilization(VoyageProfitabilityBean bean, String voyage) {
		bean.setTeuUtilization("-");
		bean.setTonnageUtilization("-");
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(
					VoyageProfitabilityQueryUtil.GET_VOY_UTILIZATION, new Object[] { voyage });
			if (rows != null && !rows.isEmpty()) {
				Map<String, Object> r = rows.get(0);
				Object teuPct = r.get("teu_util_pct");
				Object tonPct = r.get("ton_util_pct");
				Object avgTeus = r.get("avg_onboard_teus");
				Object avgTons = r.get("avg_onboard_tons");
				if (teuPct != null) {
					bean.setTeuUtilization(teuPct + " %"
							+ (avgTeus != null ? " (" + avgTeus + " TEU avg onboard)" : ""));
				}
				if (tonPct != null) {
					bean.setTonnageUtilization(tonPct + " %"
							+ (avgTons != null ? " (" + avgTons + " MT avg onboard)" : ""));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
