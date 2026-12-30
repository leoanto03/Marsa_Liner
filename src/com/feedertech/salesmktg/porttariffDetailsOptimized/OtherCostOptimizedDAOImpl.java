package com.feedertech.salesmktg.porttariffDetailsOptimized;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;



@Repository
public class OtherCostOptimizedDAOImpl implements OtherCostOptimizedDAO  {
	
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
		
	//New Method of Values for Optimizing Time Consumption in Other Cost Items for Optimized Refresh Button.................................
	
	public List<OtherCostOptimizedBean> otherCostCalcOptimized(String vessel, String voyage) {
	    Estimates estimates = new Estimates();
	    List<OtherCostOptimizedBean> otherCost = new ArrayList<>();
	    DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
	    Estimates objEstimatesBean = new Estimates();

	    try {
	        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	        jdbcTemplate.execute("set datestyle to DMY");

	        // Initialize all cost lists
	        List<OtherCostDtlBean> termCostList = new ArrayList<>();
	        List<OtherCostDtlBean> IPACostList = new ArrayList<>();
	        List<OtherCostDtlBean> tallyCostList = new ArrayList<>();
	        List<OtherCostDtlBean> agencycrcCostList = new ArrayList<>();
	        List<OtherCostDtlBean> lashCostList = new ArrayList<>();
	        List<OtherCostDtlBean> ittChargeList = new ArrayList<>();
	        List<OtherCostDtlBean> lashUnlashChargeList = new ArrayList<>();
	        List<OtherCostDtlBean> dardanellesChargeList = new ArrayList<>();
	        List<OtherCostDtlBean> portChangeChargeList = new ArrayList<>();
	        List<OtherCostDtlBean> suezCanalTransitChargesList = new ArrayList<>();
	        List<OtherCostDtlBean> reStowCostList = new ArrayList<>();
	        List<OtherCostDtlBean> ittCostList = new ArrayList<>();
	        List<OtherCostDtlBean> stateAgentEmptyMonitoringList = new ArrayList<>();
	        List<OtherCostDtlBean> freightTaxList = new ArrayList<>();
	        List<OtherCostDtlBean> AgencyMonitoringFeeList = new ArrayList<>();
	        List<OtherCostDtlBean> miscportCostunList = new ArrayList<>();
	        List<OtherCostDtlBean> AQABAPortList = new ArrayList<>();

	        // Get common data upfront
	        boolean isPendingWPRClosed = checkWPRClosed(voyage);
	        List<Map<String, Object>> flsPortRows = jdbcTemplate.queryForList(OtherCostOptimizedQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[]{voyage});

	        // Cache sailing dates and exchange rates
	        Map<String, String> sailingDates = new HashMap<>();
	        Map<String, Double> exchangeRates = new HashMap<>();

	        // Cache port-specific data
	        // using with  .stream()
	        Map<String, Integer> portTeusCache = new HashMap<>();
	         Map<Object, Object> turkeyPortList = jdbcTemplate.queryForList(OtherCostOptimizedQueryUtil.GET_TURKEY_PORT_LIST, String.class)
	                .stream().collect(Collectors.toMap(p -> p, p -> Arrays.asList(p.split(","))));
	        
	      // using without  .stream()
//	        List<String> turkeyPortList = new ArrayList<>();	      
//	        turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST, String.class);

	        for (Map<String, Object> row : flsPortRows) {
	            String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
	            String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
	            String voyageClose = convertNullString(String.valueOf(row.get("voyageclose")));

	            // 1. Terminal Stevedore Cost
	            double termAmt = calculateTerminalStevedoreCost(jdbcTemplate, voyage, pol, polSeq, exchangeRates);
	            termCostList.add(createDtlBean("Terminal Stevedore", pol, polSeq, voyageClose, voyage, termAmt));

	            // 2. IPA Stevedoring Cost
	            double ipaAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.IPA_STEVEDORING_NEW, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            IPACostList.add(createDtlBean("IPA STEVEDORING Cost", pol, polSeq, voyageClose, voyage, ipaAmt));

	            // 3. Tally Cost
	            double tallyAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.TALLY_NEW, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            tallyCostList.add(createDtlBean("Tally", pol, polSeq, voyageClose, voyage, tallyAmt));

	            // 4. Agency CRC Cost
	            double agencyAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.AGENYC_CRC_NEW, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            agencycrcCostList.add(createDtlBean("Agency Crc", pol, polSeq, voyageClose, voyage, agencyAmt));

	            // 5. Lashing Cost
	            double lashingAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.LASHING_GALEX_CIX_NEW, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            lashCostList.add(createDtlBean("Lashing", pol, polSeq, voyageClose, voyage, lashingAmt));

	            // 6. ITT Charges
	            double ittAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_ITT_TOTAL_COUNT, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            ittChargeList.add(createDtlBean("Itt Charges", pol, polSeq, voyageClose, voyage, ittAmt));

	            // 7. Lashing/Unlashing Charges (Turkey ports)
	            double lashUnlashAmt = 0;
	            if (turkeyPortList.containsKey(pol.trim())) {
	                lashUnlashAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_TOTAL_CONTAINER_COUNT_FOR_SAPH, new Object[]{voyage, pol.trim()}, Double.class);
	            }
	            lashUnlashChargeList.add(createDtlBean("Lashing/Unlashing", pol, polSeq, voyageClose, voyage, lashUnlashAmt));

	            // 8. Dardanelles Charges (Turkey ports)
	            double dardanellesAmt = 0;
	            if (turkeyPortList.containsKey(pol.trim())) {
	                String vesselCode = voyage.split("-")[0];
	                dardanellesAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_TOTAL_DARDANELLES_AMOUNT, new Object[]{vesselCode.trim(), voyage.trim(), pol.trim(), polSeq.trim()}, Double.class);
	            }
	            dardanellesChargeList.add(createDtlBean("DARDANELLES", pol, polSeq, voyageClose, voyage, dardanellesAmt));

	            // 9. Port Change Charge (THLCH)
	            double portChangeChargeAmt = 0;
	            if (pol.trim().equalsIgnoreCase("THLCH")) {
	                portChangeChargeAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_TOTAL_FOR_PORT_CHANGE_CHARGE, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            }
	            portChangeChargeList.add(createDtlBean("Port Change Charge", pol, polSeq, voyageClose, voyage, portChangeChargeAmt));

	            // 10. Suez Canal Transit Charges
	            double suezCanalTransitAmt = 0;
	            if (pol.trim().equalsIgnoreCase("EGSUZ")) {
	                int departureCount = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES_DEPARTURE_COUNT, Integer.class, voyage.trim(), pol.trim(), polSeq.trim());

	                if (departureCount > 0) {
	                    suezCanalTransitAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	                }
	            }
	            suezCanalTransitChargesList.add(createDtlBean("Suez Canal Transhit Charges", pol, polSeq, voyageClose, voyage, suezCanalTransitAmt));

	            // 11. Restow Cost
	            double restowAmt = 0;
	            int restowMiscCount = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_RESTOW_COST_MISC_COUNT, Integer.class, voyage.trim(), pol.trim(), polSeq.trim());

	            if (restowMiscCount > 0) {
	                restowAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_RESTOW_COST_MISC, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            }
	            reStowCostList.add(createDtlBean("RE-STOW COST(Budgeted)", pol, polSeq, voyageClose, voyage, restowAmt));

	            // 12. ITT Cost
	            double ittCostAmt = 0;
	            int ittMiscCount = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_ITT_COST_MISC_COUNT, Integer.class, voyage.trim(), pol.trim(), polSeq.trim());

	            if (ittMiscCount > 0) {
	                ittCostAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_ITT_COST_MISC, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
	            }
	            ittCostList.add(createDtlBean("ITT COST(Budgeted)", pol, polSeq, voyageClose, voyage, ittCostAmt));

	            // 13. Freight Tax (THLCH)
	            if (pol.trim().equalsIgnoreCase("THLCH")) {
	                double freightTaxAmt = calculateFreightTax(jdbcTemplate, voyage);
	                freightTaxList.add(createDtlBean("Freight Tax", pol, polSeq, voyageClose, voyage, freightTaxAmt));
	            }

	            // 14. Agency Monitoring Fee
	            double agencyMonitoringAmt = 0;
	            int agencyMonitoringCount = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_AGENCYMONITORINGFEE_COUNT, new Object[]{voyage.trim(), pol.trim(), polSeq.trim()}, Integer.class);

	            if (agencyMonitoringCount > 0) {
	                agencyMonitoringAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_TOTAL_TUES_AGENCYMONITORINGFEE, new Object[]{voyage.trim(), pol.trim(), polSeq.trim()}, Double.class);
	            }
	            AgencyMonitoringFeeList.add(createDtlBean("Agency Monitoring Fee", pol, polSeq, voyageClose, voyage, agencyMonitoringAmt));

	            // 15. Misc Port Cost
	            double miscPortAmt = calculateMiscPortCost(jdbcTemplate, voyage, pol, polSeq);
	            miscportCostunList.add(createDtlBean("Misc Port Cost", pol, polSeq, voyageClose, voyage, miscPortAmt));

	            // 16. AQABA Cost (JOAQJ)
	            if (pol.trim().equalsIgnoreCase("JOAQJ")) {
	                double aqabaAmt = calculateAqabaCost(jdbcTemplate, voyage, pol);
	                AQABAPortList.add(createDtlBean("AQABA Cost", pol, polSeq, voyageClose, voyage, aqabaAmt));
	            }

	            // 17. State Agent Empty Monitoring (Iraq ports)
	            if (pol.trim().equalsIgnoreCase("ICT") || pol.trim().equalsIgnoreCase("IQBGT") || pol.trim().equalsIgnoreCase("UQR")) {
	                double stateAgentAmt = calculateStateAgentMonitoring(jdbcTemplate, voyage, pol, polSeq);
	                stateAgentEmptyMonitoringList.add(createDtlBean("STATE AGENT EMPTY MONITORING", pol, polSeq, voyageClose, voyage, stateAgentAmt));
	            }
	        }

	        // Convert all cost lists to CalcTariffBean and combine
	        convertAndAddCosts(otherCost, termCostList, "Terminal Stevedore", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, IPACostList, "IPA STEVEDORING Cost", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, tallyCostList, "Tally", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, agencycrcCostList, "Agency Crc", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, lashCostList, "Lashing", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, ittChargeList, "ITT CHARGES", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, lashUnlashChargeList, "LASHING/UNLASHING", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, dardanellesChargeList, "DARDANELLES", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, portChangeChargeList, "PORT CHANGE CHARGE", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, suezCanalTransitChargesList, "SUEZ CANAL TRANSIT CHARGES", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, reStowCostList, "RE-STOW COST(Budgeted)", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, ittCostList, "ITT COST(Budgeted)", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, freightTaxList, "Freight Tax", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, AgencyMonitoringFeeList, "Agency Monitoring Fee", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, miscportCostunList, "Misc Port Cost", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, AQABAPortList, "AQABA Cost", vessel, voyage, isPendingWPRClosed);
	        convertAndAddCosts(otherCost, stateAgentEmptyMonitoringList, "STATE AGENT EMPTY MONITORING", vessel, voyage, isPendingWPRClosed);

	        // Sort the combined list
	        otherCost.sort(Comparator.comparing(OtherCostOptimizedBean::getChargeType).thenComparing(OtherCostOptimizedBean::getPortSeq));

	        auditLogDao.auditLogForInsertList(new Object(), "F3642", "", "LIST");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return otherCost;
	}
	
	// Helper methods
		private OtherCostDtlBean createDtlBean(String costType, String port, String polSeq, String voyageClose, String voyage, double amount) {
			OtherCostDtlBean bean = new OtherCostDtlBean();
		    bean.setCostType(costType);
		    bean.setPort(port.trim());
		    bean.setAccountHeadCode("");
		    bean.setCurrency("USD");
		    bean.setVoyageclose(voyageClose);
		    bean.setExchangeRate(1);
		    bean.setBcAmount(amount);
		    bean.setTcAmount(amount);
		    bean.setBcAmountApproved(amount);
		    bean.setOtherRemarks(costType + " FOR - " + voyage);
		    bean.setPolSeq(Integer.parseInt(polSeq.trim()));
		    return bean;
		}

		private void convertAndAddCosts(List<OtherCostOptimizedBean> mainList, List<OtherCostDtlBean> sourceList, String chargeType, String vessel, String voyage, boolean isPendingWPRClosed) {
		    for (OtherCostDtlBean dtlBean : sourceList) {
		    	OtherCostOptimizedBean bean = new OtherCostOptimizedBean();
		        bean.setVesselName(vessel);
		        bean.setVoyage(voyage);
		        bean.setPort(dtlBean.getPort());
		        bean.setCalcUsd(dtlBean.getBcAmount());
		        bean.setVoyageclose(dtlBean.getVoyageclose());
		        bean.setPortSeq(dtlBean.getPolSeq());
		        bean.setChargeType(chargeType);
		        bean.setPendingWPRClosed(isPendingWPRClosed);
		        mainList.add(bean);
		    }
		}
		
		private String convertNullString(String value) {
			if (!value.equals("null") && value != null) {
				value = value.trim();
			} else {
				value = "0.0";
			}
			return value;
		}
		
		private double calculateTerminalStevedoreCost(JdbcTemplate jdbcTemplate, String voyage, String pol, String polSeq, Map<String, Double> exchangeRateCache) {
		    double termAmt = 0;
		    try {
		        int totalteus = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_TOTAL_MOVES, new Object[]{voyage, pol.trim(), polSeq.trim()}, Integer.class);

		        if (pol.trim().equalsIgnoreCase("ESBST")) {
		            if (totalteus < 80) {
		                String sailingDate = getSailingDate(jdbcTemplate, voyage, pol, polSeq);
		                Double exRate = exchangeRateCache.computeIfAbsent(sailingDate, date -> getExchangeRateWithSailed("EUR", date).getExchangeRate());
		                termAmt = 8045.36 / exRate;
		            } else {
		                termAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
		            }
		        } else if (pol.trim().equalsIgnoreCase("ESBCN")) {
		            if (totalteus < 50) {
		                String sailingDate = getSailingDate(jdbcTemplate, voyage, pol, polSeq);
		                Double exRate = exchangeRateCache.computeIfAbsent(sailingDate, date -> getExchangeRateWithSailed("EUR", date).getExchangeRate());
		                termAmt = 4719.50 / exRate;
		            } else {
		                termAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
		            }
		        } else if (pol.trim().equalsIgnoreCase("INCCU")) {
		            String sailingDate = getSailingDate(jdbcTemplate, voyage, pol, polSeq);
		            if (!sailingDate.isEmpty()) {
		                String vesselOptr = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_VSL_OPTR_BY_VGE, new Object[]{voyage.trim()}, String.class);
		                if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
		                    Double exRate = exchangeRateCache.computeIfAbsent(sailingDate, date -> getExchangeRateWithSailed("INR", date).getExchangeRate());
		                    termAmt = 9440.00 / exRate;
		                }
		            }
		        } else {
		            termAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[]{voyage, pol.trim(), polSeq.trim()}, Double.class);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return termAmt;
		}
		
		private String getSailingDate(JdbcTemplate jdbcTemplate, String voyage, String pol, String polSeq) {
		    List<Map<String, Object>> rows = jdbcTemplate.queryForList(OtherCostOptimizedQueryUtil.GET_SAILING_DATE, new Object[]{voyage, pol.trim(), Integer.parseInt(polSeq.trim())});
		    if (!rows.isEmpty()) {
		        return String.valueOf(rows.get(0).get("SAILING_DT"));
		    } else {
		        List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(OtherCostOptimizedQueryUtil.GET_ETA_DATE, new Object[]{voyage, pol.trim(), Integer.parseInt(polSeq.trim())});
		        if (!etaDtRow.isEmpty()) {
		            return String.valueOf(etaDtRow.get(0).get("ETA_DT"));
		        }
		    }
		    return "";
		}
		
		private double calculateFreightTax(JdbcTemplate jdbcTemplate, String voyage) {
		    double freightTaxAmt = 0;
		    try {
		        List<Map<String, Object>> rows = jdbcTemplate.queryForList(OtherCostOptimizedQueryUtil.GET_FreightTax_Teus, new Object[]{voyage});
		        double totalteus = 0.0;
		        for (Map<String, Object> row : rows) {
		            totalteus += Double.parseDouble(row.get("sector_wise_rate").toString());
		        }
		        String invoiceamt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_FreightTax_invoiceamt, new Object[]{voyage}, String.class);
		        double invoiceAmtDouble = Double.parseDouble(invoiceamt);
		        double totalAmount = totalteus + invoiceAmtDouble;
		        freightTaxAmt = (totalAmount * 1.5) / 100;
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return freightTaxAmt;
		}
		
		private double calculateMiscPortCost(JdbcTemplate jdbcTemplate, String voyage, String pol, String polSeq) {
		    double miscPortAmt = 0;
		    try {
		        String miscCountCheck = "with a as( with t1 as ( select departure_id, round((cost / exchange)::numeric) as amount from departure_des_detail " +
		                "where cost_type = 'MARSALINER Expenses' group by departure_id,cost,exchange ) " +
		                "select distinct hdr.voyage_no, hdr.port_id, hdr.port_sequence, coalesce(sum(amount),0) as total from vessel_departure_hdr hdr " +
		                "left join t1 on t1.departure_id = hdr.departure_id where hdr.voyage_no = '" + voyage.trim() + "' and hdr.port_id = '" +
		                pol.trim() + "' and hdr.port_sequence = '" + polSeq.trim() + "' " +
		                "group by hdr.voyage_no,hdr.port_id,hdr.port_sequence order by port_sequence ) " +
		                "select coalesce(a.total,0) as total from voyage_port vp left join a on a.voyage_no= vp.voyage_id and a.port_sequence::int = vp.port_sequence::int " +
		                "where is_next_voyage != 'Y' and voyage_id =  '" + voyage.trim() + "' and vp.from_port_id = '" + pol.trim() +
		                "' and vp.port_sequence::varchar = '" + polSeq.trim() + "'  order by vp.port_sequence::int";
		        Double miscCostChargeCount = jdbcTemplate.queryForObject(miscCountCheck, new Object[]{}, Double.class);
		        if (miscCostChargeCount > 0) {
		            String miscportcost = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_MISC_PORT_COST, new Object[]{voyage.trim(), pol.trim(), polSeq.trim()}, String.class);
		            miscPortAmt = Double.parseDouble(miscportcost);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return miscPortAmt;
		}
		
		private double calculateAqabaCost(JdbcTemplate jdbcTemplate, String voyage, String pol) {
		    double aqabaAmt = 0;
		    try {
		        int countAQABAPort = jdbcTemplate.queryForObject("select count(*) from get_Aqaba_port_RebateAmt(?,?)", new Object[]{voyage.trim(), pol.trim()}, Integer.class);
		        if (countAQABAPort > 0) {
		            aqabaAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_get_Aqaba_port_RebateAmt, new Object[]{voyage.trim(), pol.trim()}, Double.class);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return aqabaAmt;
		}
		
		private double calculateStateAgentMonitoring(JdbcTemplate jdbcTemplate, String voyage, String pol, String polSeq) {
		    double stateAgentAmt = 0;
		    try {
		        int stateAgentEmptyMonitoringCount = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COUNT, Integer.class, voyage.trim(), pol.trim(), polSeq.trim(), "IQD");
		        if (stateAgentEmptyMonitoringCount > 0) {
		            stateAgentAmt = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.GET_TOTAL_FOR_STATE_AGENT_EMPTY_MONITORING, new Object[]{voyage, pol.trim(), polSeq.trim(), "IQD"}, Double.class);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return stateAgentAmt;
		}
		
		@Override
		public DisbursementAccountingBean getExchangeRateWithSailed(String currencyCode, String sailedDate) {
			DisbursementAccountingBean objBean = new DisbursementAccountingBean();
			double dExchangeRate = 1.0;
			String exChange = "";
			Integer count = 0;
			try {
				if (sailedDate != null && !sailedDate.equalsIgnoreCase("")) {
					count = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.getExchangeRateCountSailed, new Object[] { currencyCode, sailedDate }, (Integer.class));
				}
				if (count != 0) {
					objBean = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.getExchangeRateWithSailed, new Object[] { currencyCode, sailedDate },
							new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
				} else {
					objBean = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.getExchangeRateWithOutSailed, new Object[] { currencyCode },
							new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
				}
				// objBean.setExchangeRate(Double.parseDouble(exChange.toString()));
				// objBean.setSuccess(true);
			} catch (DataAccessException e) {
				// objBean.setSuccess(false);
				//LOGGER.error("Error in Get currencyCode List", e);
			}
			return objBean;
		}
		
		@Override
		public boolean checkWPRClosed(String voyageId) {
			boolean isPendingWPRClosed = jdbcTemplate.queryForObject(OtherCostOptimizedQueryUtil.CHECK_WPR_VOYAGE_CLOSED, new Object[] { voyageId }, Boolean.class);
			return isPendingWPRClosed;
		}

}
