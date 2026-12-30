package com.feedertech.operation.report.schedulesimulator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class ScheduleSimulatorDAOImpl implements ScheduleSimulatorDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Value("${report.export.files.absolutePath}")
	private String customerPath;

	@Override
	public ScheduleSimulatorResultBean search(ScheduleSimulatorBean vesselPerf) {
		/* System.out.println("mail to call search"); */
		ScheduleSimulatorResultBean resultBean = new ScheduleSimulatorResultBean();
		List<ScheduleSimulatorBean> searchList = new ArrayList<>();
		List<ScheduleSimulatorCurBean> profamaList = new ArrayList<>();
		List<ScheduleSimulatorvesselconBean> vessel_consumption = new ArrayList<>();
		try {
			String query = "";
			String query1 = "";
			
			double totalPortStay = 0.0;
			double totalideltime = 0.0;
			double totalmoves = 0.0;
			double totalberth = 0.0;
			double totalbuffertime = 0.0;
			double totaldistance = 0.0;
			double totalProformaport = 0.0;
			double totalPlannedport = 0.0;
			double totalProformafuel = 0.0;
			double totalPlannedfuel = 0.0;
			double totalEstimatedadditional = 0.0;
			//double totalWindowhrs=0.0;

			double totalPortStay1 = 0.0;
			double totalideltime1 = 0.0;
			double totalmoves1 = 0.0;
			//double totalberth1 = 0.0;
			double totalbuffertime1 = 0.0;
			double totaldistance1 = 0.0;
			double totalProformaport1 = 0.0;
			double totalPlannedport1 = 0.0;
			double totalPlannedfuel1 = 0.0;
			double totalProformafuel1 = 0.0;
			double totalEstimatedadditional1 = 0.0;
			double totalWindowhrs1=0.0;
			
			double totalPortStay2 = 0.0;
			double totalideltime2 = 0.0;
			double totalmoves2 = 0.0;
			//double totalberth2 = 0.0;
			double totalbuffertime2 = 0.0;
			double totaldistance2 = 0.0;
			double totalProformaport2 = 0.0;
			double totalPlannedport2 = 0.0;
			double totalPlannedfuel2 = 0.0;
			double totalProformafuel2 = 0.0;
			double totalEstimatedadditional2 = 0.0;
			double totalWindowhrs2=0.0;
			
			String service = vesselPerf.getService().replaceAll("'", "");
			
			int validCount = 0;
			int validCount1 = 0;
			int validCount0=0;

			query += ScheduleSimulatorQueryUtil.GET_LIST_SEARCH;
			System.out.println(query);
			searchList = jdbcTemplate.query(query, new Object[] { vesselPerf.getVesselCode(),service }, new BeanPropertyRowMapper<>(ScheduleSimulatorBean.class));

			/*
			 * int i = 1; i =
			 * jdbcTemplate.queryForInt(ScheduleSimulatorQueryUtil.addconunt,
			 * vesselPerf.getProformaName()); if (i == 0) {
			 */
			query1 += ScheduleSimulatorQueryUtil.GET_CurLIST_SEARCH;
			System.out.println(query1);
			profamaList = jdbcTemplate.query(query1, new Object[] { vesselPerf.getVesselCode(),service }, new BeanPropertyRowMapper<>(ScheduleSimulatorCurBean.class));

			vessel_consumption = jdbcTemplate.query(ScheduleSimulatorQueryUtil.GET_vessel_consumption, new Object[] { vesselPerf.getVesselCode() },
					new BeanPropertyRowMapper<>(ScheduleSimulatorvesselconBean.class));
			/*
			 * } else { profamaList =
			 * jdbcTemplate.query(ScheduleSimulatorQueryUtil.
			 * GET_CurLIST_Save_Scearch, new Object[] {
			 * vesselPerf.getProformaName() }, new
			 * BeanPropertyRowMapper<>(ScheduleSimulatorCurBean.class)); }
			 */

			for (ScheduleSimulatorBean objScheduleSimulatorBean : searchList) {

				if (objScheduleSimulatorBean.getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {

					totalmoves = totalmoves + Double.parseDouble(objScheduleSimulatorBean.getMoves());

					totalPortStay = totalPortStay + Double.parseDouble(objScheduleSimulatorBean.getPortstay());

					totalberth = totalberth + Double.parseDouble(objScheduleSimulatorBean.getBerthProductivity());

					totalbuffertime = totalbuffertime + Double.parseDouble(objScheduleSimulatorBean.getBuffertime());

					totaldistance = totaldistance + Double.parseDouble(objScheduleSimulatorBean.getDistancetonextport());

					totalProformaport = totalProformaport + Double.parseDouble(String.valueOf(objScheduleSimulatorBean.getProformaport()));

					totalideltime = totalideltime + Double.parseDouble(objScheduleSimulatorBean.getIdletime());

					totalPlannedport = totalPlannedport + Double.parseDouble(objScheduleSimulatorBean.getPlannedport());

					totalProformafuel = totalProformafuel + Double.parseDouble(String.valueOf(objScheduleSimulatorBean.getProformafuel()));

					totalPlannedfuel = totalPlannedfuel + Double.parseDouble(objScheduleSimulatorBean.getPlannedfuel());

					totalEstimatedadditional = totalEstimatedadditional + Double.parseDouble(objScheduleSimulatorBean.getEstimatedadditional());

					validCount1++;
				}

			}
			// Calculate averages
			double averageProformaport = totalProformaport / validCount1;
			double averagePlannedport = totalPlannedport / validCount1;

			
			for (ScheduleSimulatorCurBean objScheduleSimulatorCurBean : profamaList) {

				if (objScheduleSimulatorCurBean.getSimulatorPreVoy().equalsIgnoreCase("-")) {

					totalmoves1 = totalmoves1 + Double.parseDouble(objScheduleSimulatorCurBean.getMoves());
					
					totalWindowhrs1 = totalWindowhrs1 + Double.parseDouble(objScheduleSimulatorCurBean.getWindow_hrs());

					totalPortStay1 = totalPortStay1 + Double.parseDouble(objScheduleSimulatorCurBean.getPortstay());

					//totalberth1 = totalberth1 + Double.parseDouble(objScheduleSimulatorCurBean.getBerthProductivity());

					totalbuffertime1 = totalbuffertime1 + Double.parseDouble(objScheduleSimulatorCurBean.getBuffertime());

					totaldistance1 = totaldistance1 + Double.parseDouble(objScheduleSimulatorCurBean.getDistancetonextport());

					totalProformaport1 = totalProformaport1 + Double.parseDouble(String.valueOf(objScheduleSimulatorCurBean.getProformaport()));

					totalPlannedport1 = totalPlannedport1 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedport());

					totalideltime1 = totalideltime1 + Double.parseDouble(objScheduleSimulatorCurBean.getIdletime());

					totalPlannedfuel1 = totalPlannedfuel1 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedfuel());

					totalProformafuel1 = totalProformafuel1 + Double.parseDouble(objScheduleSimulatorCurBean.getProformafuel());

					totalEstimatedadditional1 = totalEstimatedadditional1 + Double.parseDouble(objScheduleSimulatorCurBean.getEstimatedadditional());

					validCount0++;

				}
			}
			for (ScheduleSimulatorCurBean objScheduleSimulatorCurBean : profamaList) {
				
				if (objScheduleSimulatorCurBean.getSimulatorPreVoy().equalsIgnoreCase("+")) {

					totalmoves2 = totalmoves2 + Double.parseDouble(objScheduleSimulatorCurBean.getMoves());
					
					totalWindowhrs2 = totalWindowhrs2 + Double.parseDouble(objScheduleSimulatorCurBean.getWindow_hrs());

					totalPortStay2 = totalPortStay2 + Double.parseDouble(objScheduleSimulatorCurBean.getPortstay());

					//totalberth2 = totalberth2 + Double.parseDouble(objScheduleSimulatorCurBean.getBerthProductivity());

					totalbuffertime2 = totalbuffertime2 + Double.parseDouble(objScheduleSimulatorCurBean.getBuffertime());

					totaldistance2 = totaldistance2 + Double.parseDouble(objScheduleSimulatorCurBean.getDistancetonextport());

					totalProformaport2 = totalProformaport2 + Double.parseDouble(String.valueOf(objScheduleSimulatorCurBean.getProformaport()));

					totalPlannedport2 = totalPlannedport2 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedport());

					totalideltime2 = totalideltime2 + Double.parseDouble(objScheduleSimulatorCurBean.getIdletime());

					totalPlannedfuel2 = totalPlannedfuel2 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedfuel());

					totalProformafuel2 = totalProformafuel2 + Double.parseDouble(objScheduleSimulatorCurBean.getProformafuel());

					totalEstimatedadditional2 = totalEstimatedadditional2 + Double.parseDouble(objScheduleSimulatorCurBean.getEstimatedadditional());

					validCount++;

				}

			}

			// Calculate averages
			double averageProformaport1 = totalProformaport1 / validCount0;
			double averagePlannedport1 = totalPlannedport1 / validCount0;
			
			//Calculate BMPH
			double totalberth1 = totalmoves1 /totalWindowhrs1;
			
			double averageProformaport2 = totalProformaport2 / validCount;
			double averagePlannedport2 = totalPlannedport2 / validCount;
			
			//Calculate BMPH
			double totalberth2 = totalmoves2 /totalWindowhrs2;

			resultBean.setTotalEstimatedadditional(totalEstimatedadditional);
			resultBean.setAverageProformaport(averageProformaport);
			resultBean.setAveragePlannedport(averagePlannedport);

			resultBean.setTotalPlannedfuel(totalPlannedfuel);
			resultBean.setTotalProformafuel(totalProformafuel);
			resultBean.setTotalPlannedport(totalPlannedport);
			resultBean.setTotalProformaport(totalProformaport);
			resultBean.setTotaldistance(totaldistance);
			resultBean.setTotalbuffertime(totalbuffertime);
			resultBean.setTotalberth(totalberth);
			resultBean.setTotalmoves(totalmoves);
			resultBean.setTotalPortStay(totalPortStay);
			resultBean.setTotalideltime(totalideltime);

			resultBean.setAveragePlannedport1(averagePlannedport1);
			resultBean.setAverageProformaport1(averageProformaport1);
			resultBean.setTotalEstimatedadditional1(totalEstimatedadditional1);
			resultBean.setTotalProformafuel1(totalProformafuel1);
			resultBean.setTotalPlannedfuel1(totalPlannedfuel1);
			resultBean.setTotalPlannedport1(totalPlannedport1);
			resultBean.setTotalProformaport1(totalProformaport1);
			resultBean.setTotaldistance1(totaldistance1);
			resultBean.setTotalbuffertime1(totalbuffertime1);
			resultBean.setTotalberth1(totalberth1);
			resultBean.setTotalmoves1(totalmoves1);
			resultBean.setTotalPortStay1(totalPortStay1);
			resultBean.setTotalideltime1(totalideltime1);
			
			resultBean.setAveragePlannedport2(averagePlannedport2);
			resultBean.setAverageProformaport2(averageProformaport2);
			resultBean.setTotalEstimatedadditional2(totalEstimatedadditional2);
			resultBean.setTotalProformafuel2(totalProformafuel2);
			resultBean.setTotalPlannedfuel2(totalPlannedfuel2);
			resultBean.setTotalPlannedport2(totalPlannedport2);
			resultBean.setTotalProformaport2(totalProformaport2);
			resultBean.setTotaldistance2(totaldistance2);
			resultBean.setTotalbuffertime2(totalbuffertime2);
			resultBean.setTotalberth2(totalberth2);
			resultBean.setTotalmoves2(totalmoves2);
			resultBean.setTotalPortStay2(totalPortStay2);
			resultBean.setTotalideltime2(totalideltime2);
			
			resultBean.setGetvesselconsumption(vessel_consumption);
			resultBean.setSearchList(searchList);
			resultBean.setProfamaList(profamaList);

			resultBean.setMessage("success");
		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public List<ScheduleSimulatorBean> getSectorBasedVessel(String sectorCode) {
		List<ScheduleSimulatorBean> vesselList = new ArrayList<>();
		try {
			// vesselList =
			// jdbcTemplate.query(ScheduleSimulatorQueryUtil.GET_SERVICE_ON_VESSEL,new
			// Object[]{sectorCode},new
			// BeanPropertyRowMapper<>(ScheduleSimulatorBean.class));
			vesselList = jdbcTemplate.query(
					"select vm.Vessel_code as id,(vm.Vessel_code || '-' || vessel_name) as text from vessel_service_master  vsm INNER JOIN vessel_master vm on vsm.vessel_Code=vm.vessel_Code Where sector_Code in ("
							+ sectorCode + ") ",
					new Object[] {}, new BeanPropertyRowMapper<>(ScheduleSimulatorBean.class));

		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			// resultBean.setMessage("failure");
		}
		return vesselList;
	}

	@Override
	public ScheduleSimulatorBean add(ScheduleSimulatorBean vesselPerf) {
		ScheduleSimulatorBean Bean = new ScheduleSimulatorBean();

		// jdbcTemplate.update(ScheduleSimulatorQueryUtil.addhdr,
		// vesselPerf.getProformaName(),vesselPerf.getVesselCode(),
		// vesselPerf.getFuelPrice(),vesselPerf.getService());
		try {
			int i = 1;
			i = jdbcTemplate.queryForInt(ScheduleSimulatorQueryUtil.addconunt, vesselPerf.getProformaName());
			if (i == 0) {
				String serivce = vesselPerf.getService().replaceAll("'", "");
				jdbcTemplate.update(ScheduleSimulatorQueryUtil.addhdr, vesselPerf.getProformaName(), vesselPerf.getVesselCode(), vesselPerf.getFuelPrice(), serivce,
						vesselPerf.getVesselsminsp(), vesselPerf.getVesselsmaxsp(),vesselPerf.getRemarks());

				List<ScheduleSimulatorBean> alDetailList = vesselPerf.getScheduleSimulatorBeanDetail();

				List<ScheduleSimulatorCurBean> alDetailList1 = vesselPerf.getScheduleSimulatorBeanDetail1();

				String query = "";
				String query1 = "";

				query += ScheduleSimulatorQueryUtil.GET_LIST_INSERT;
				System.out.println(query);

				query1 += ScheduleSimulatorQueryUtil.GET_CurLIST_INSERT;
				System.out.println(query1);

				for (ScheduleSimulatorBean objScheduleSimulatorBean : alDetailList) {
					jdbcTemplate.update(query, vesselPerf.getVesselCode(), vesselPerf.getService().replaceAll("'", ""), objScheduleSimulatorBean.getVesselsminsp(),
							objScheduleSimulatorBean.getVesselsmaxsp(), vesselPerf.getProformaName(), vesselPerf.getFuelPrice(), objScheduleSimulatorBean.getVoyageCode(),
							objScheduleSimulatorBean.getPort(), objScheduleSimulatorBean.getTerminal(), objScheduleSimulatorBean.getEta(), objScheduleSimulatorBean.getIdletime(),
							objScheduleSimulatorBean.getPilottime(), objScheduleSimulatorBean.getEtb(), objScheduleSimulatorBean.getDelayvsproformaETB(),
							objScheduleSimulatorBean.getEtd(), objScheduleSimulatorBean.getDelayvsproformaETD(), objScheduleSimulatorBean.getMoves(),
							objScheduleSimulatorBean.getPortstay(), objScheduleSimulatorBean.getBerthProductivity(), objScheduleSimulatorBean.getPilottimeout(),
							objScheduleSimulatorBean.getBuffertime(), objScheduleSimulatorBean.getDistancetonextport(), objScheduleSimulatorBean.getProformaport(),
							objScheduleSimulatorBean.getPlannedport(), objScheduleSimulatorBean.getPlannedfuel(), objScheduleSimulatorBean.getProformafuel(),
							objScheduleSimulatorBean.getEstimatedadditional(), objScheduleSimulatorBean.getEstimatedfuelcost(), objScheduleSimulatorBean.getSimulatorPreVoy());
					Bean.setSuccess(true);

				}

				for (ScheduleSimulatorCurBean objScheduleSimulatorCurBean : alDetailList1) {
					jdbcTemplate.update(query1, vesselPerf.getVesselCode(), vesselPerf.getService().replaceAll("'", ""), objScheduleSimulatorCurBean.getVesselsminsp(),
							objScheduleSimulatorCurBean.getVesselsmaxsp(), vesselPerf.getProformaName(), vesselPerf.getFuelPrice(), objScheduleSimulatorCurBean.getVoyageCode(),
							objScheduleSimulatorCurBean.getPort(), objScheduleSimulatorCurBean.getTerminal(), objScheduleSimulatorCurBean.getEta(),
							objScheduleSimulatorCurBean.getIdletime(), objScheduleSimulatorCurBean.getPilottime(), objScheduleSimulatorCurBean.getEtb(),
							objScheduleSimulatorCurBean.getDelayvsproformaETB(), objScheduleSimulatorCurBean.getEtd(), objScheduleSimulatorCurBean.getDelayvsproformaETD(),
							objScheduleSimulatorCurBean.getMoves(), objScheduleSimulatorCurBean.getPortstay(), objScheduleSimulatorCurBean.getBerthProductivity(),
							objScheduleSimulatorCurBean.getPilottimeout(), objScheduleSimulatorCurBean.getBuffertime(), objScheduleSimulatorCurBean.getDistancetonextport(),
							objScheduleSimulatorCurBean.getProformaport(), objScheduleSimulatorCurBean.getPlannedport(), objScheduleSimulatorCurBean.getPlannedfuel(),
							objScheduleSimulatorCurBean.getProformafuel(), objScheduleSimulatorCurBean.getEstimatedadditional(), objScheduleSimulatorCurBean.getEstimatedfuelcost(),
							objScheduleSimulatorCurBean.getSimulatorPreVoy(), objScheduleSimulatorCurBean.getStreaming_hrs(), objScheduleSimulatorCurBean.getPilot_in_hrs(),
							objScheduleSimulatorCurBean.getPilot_out_hrs(), objScheduleSimulatorCurBean.getWindow_hrs(),objScheduleSimulatorCurBean.getStd(),objScheduleSimulatorCurBean.getDst(),objScheduleSimulatorCurBean.getDstStartDate(),objScheduleSimulatorCurBean.getDstEndDate());
					Bean.setSuccess(true);
				}
			} else {
				Bean.setMessage("Already exits in Profomaname");
			}

		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			Bean.setMessage("failure");
		}

		return Bean;
	}

	@Override
	public List<ScheduleSimulatorBean> add(int limit, int offset) {
		ScheduleSimulatorBean objBean = new ScheduleSimulatorBean();
		List<ScheduleSimulatorBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(ScheduleSimulatorQueryUtil.ScheduleSimulatorlist, new BeanPropertyRowMapper<>(ScheduleSimulatorBean.class));
			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(ScheduleSimulatorQueryUtil.
			 * GET_pro_act_value, new Object[] { objBean.getProformaName() });
			 * 
			 * for (Map row : rows) {
			 * objBean.setVesselCode(row.get("vesselCode").toString());
			 * objBean.setService(row.get("service").toString());
			 * objBean.setProformaName(row.get("proformaName").toString());
			 * objBean.setFuelPrice(row.get("fuelPrice").toString());
			 * objBean.setVesselsminsp((Integer) row.get("vesselsminsp"));
			 * objBean.setVesselsmaxsp((Integer) row.get("vesselsmaxsp")); }
			 */
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F3754", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public ScheduleSimulatorBean getEdit(String proformaname) {
		ScheduleSimulatorBean objBean = new ScheduleSimulatorBean();

		List<ScheduleSimulatorBean> searchList1 = new ArrayList<>();
		List<ScheduleSimulatorCurBean> profamaList1 = new ArrayList<>();
		List<ScheduleSimulatorvesselconBean> vessel_consumption = new ArrayList<>();
		try {

			double totalPortStay = 0.0;
			double totalideltime = 0.0;
			double totalmoves = 0.0;
			double totalberth = 0.0;
			double totalbuffertime = 0.0;
			double totaldistance = 0.0;
			double totalProformaport = 0.0;
			double totalPlannedport = 0.0;
			double totalProformafuel = 0.0;
			double totalPlannedfuel = 0.0;
			double totalEstimatedadditional = 0.0;
			double totalestimatedfuelcost = 0.0;

			double totalPortStay1 = 0.0;
			double totalideltime1 = 0.0;
			double totalmoves1 = 0.0;
			//double totalberth1 = 0.0;
			double totalbuffertime1 = 0.0;
			double totaldistance1 = 0.0;
			double totalProformaport1 = 0.0;
			double totalPlannedport1 = 0.0;
			double totalPlannedfuel1 = 0.0;
			double totalProformafuel1 = 0.0;
			double totalEstimatedadditional1 = 0.0;
			double totalestimatedfuelcost1 = 0.0;
			double totalWindowhrs1=0.0;
			
			double totalPortStay2 = 0.0;
			double totalideltime2 = 0.0;
			double totalmoves2 = 0.0;
			//double totalberth2 = 0.0;
			double totalbuffertime2 = 0.0;
			double totaldistance2 = 0.0;
			double totalProformaport2 = 0.0;
			double totalPlannedport2 = 0.0;
			double totalPlannedfuel2 = 0.0;
			double totalProformafuel2 = 0.0;
			double totalEstimatedadditional2 = 0.0;
			double totalWindowhrs2=0.0;
			
			int validCount = 0;
			int validCount1 = 0;
			int validCount0 = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ScheduleSimulatorQueryUtil.GET_header_Save_Scearch, new Object[] { proformaname });

			for (Map row : rows) {
				objBean.setVesselCode(row.get("vesselCode").toString());
				objBean.setService(row.get("service").toString());
				objBean.setProformaName(row.get("proformaName").toString());
				objBean.setFuelPrice(row.get("fuelPrice").toString());
				objBean.setVesselsminsp((Integer) row.get("vesselsminsp"));
				objBean.setVesselsmaxsp((Integer) row.get("vesselsmaxsp"));
				objBean.setRemarks(row.get("remarks").toString());
			}

			searchList1 = jdbcTemplate.query(ScheduleSimulatorQueryUtil.GET_ActLIST_Save_Scearch, new Object[] { objBean.getProformaName() },
					new BeanPropertyRowMapper<>(ScheduleSimulatorBean.class));

			profamaList1 = jdbcTemplate.query(ScheduleSimulatorQueryUtil.GET_CurLIST_Save_Scearch, new Object[] { objBean.getProformaName() },
					new BeanPropertyRowMapper<>(ScheduleSimulatorCurBean.class));
			
			String [] vessel = objBean.getVesselCode().split("-");
			vessel_consumption = jdbcTemplate.query(ScheduleSimulatorQueryUtil.GET_vessel_consumption, new Object[] { vessel[0] },
					new BeanPropertyRowMapper<>(ScheduleSimulatorvesselconBean.class));

			for (ScheduleSimulatorBean objScheduleSimulatorBean : searchList1) {

				if (objScheduleSimulatorBean.getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {

					totalmoves = totalmoves + Double.parseDouble(objScheduleSimulatorBean.getMoves());

					totalPortStay = totalPortStay + Double.parseDouble(objScheduleSimulatorBean.getPortstay());

					totalberth = totalberth + Double.parseDouble(objScheduleSimulatorBean.getBerthProductivity());

					totalbuffertime = totalbuffertime + Double.parseDouble(objScheduleSimulatorBean.getBuffertime());

					totaldistance = totaldistance + Double.parseDouble(objScheduleSimulatorBean.getDistancetonextport());

					totalProformaport = totalProformaport + Double.parseDouble(String.valueOf(objScheduleSimulatorBean.getProformaport()));

					totalideltime = totalideltime + Double.parseDouble(objScheduleSimulatorBean.getIdletime());

					totalPlannedport = totalPlannedport + Double.parseDouble(objScheduleSimulatorBean.getPlannedport());

					totalProformafuel = totalProformafuel + Double.parseDouble(objScheduleSimulatorBean.getProformafuel());

					totalPlannedfuel = totalPlannedfuel + Double.parseDouble(objScheduleSimulatorBean.getPlannedfuel());

					totalEstimatedadditional = totalEstimatedadditional + Double.parseDouble(objScheduleSimulatorBean.getEstimatedadditional());
					
					totalestimatedfuelcost = totalestimatedfuelcost + Double.parseDouble(objScheduleSimulatorBean.getEstimatedfuelcost());

					validCount1++;
				}

			}

			// Calculate averages
			double averageProformaport = totalProformaport / validCount1;
			double averagePlannedport = totalPlannedport / validCount1;
			
			for (ScheduleSimulatorCurBean objScheduleSimulatorCurBean : profamaList1) {

				if (objScheduleSimulatorCurBean.getSimulatorPreVoy().equalsIgnoreCase("-")) {

					totalmoves1 = totalmoves1 + Double.parseDouble(objScheduleSimulatorCurBean.getMoves());
					
					totalWindowhrs1 = totalWindowhrs1 + Double.parseDouble(objScheduleSimulatorCurBean.getWindow_hrs());

					totalPortStay1 = totalPortStay1 + Double.parseDouble(objScheduleSimulatorCurBean.getPortstay());

					//totalberth1 = totalberth1 + Double.parseDouble(objScheduleSimulatorCurBean.getBerthProductivity());

					totalbuffertime1 = totalbuffertime1 + Double.parseDouble(objScheduleSimulatorCurBean.getBuffertime());

					totaldistance1 = totaldistance1 + Double.parseDouble(objScheduleSimulatorCurBean.getDistancetonextport());

					totalProformaport1 = totalProformaport1 + Double.parseDouble(String.valueOf(objScheduleSimulatorCurBean.getProformaport()));

					totalPlannedport1 = totalPlannedport1 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedport());

					totalideltime1 = totalideltime1 + Double.parseDouble(objScheduleSimulatorCurBean.getIdletime());

					totalPlannedfuel1 = totalPlannedfuel1 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedfuel());

					totalProformafuel1 = totalProformafuel1 + Double.parseDouble(objScheduleSimulatorCurBean.getProformafuel());

					totalEstimatedadditional1 = totalEstimatedadditional1 + Double.parseDouble(objScheduleSimulatorCurBean.getEstimatedadditional());

					validCount0++;

				}
			}

			for (ScheduleSimulatorCurBean objScheduleSimulatorCurBean : profamaList1) {

				if (objScheduleSimulatorCurBean.getSimulatorPreVoy().equalsIgnoreCase("+")) {

					totalmoves2 = totalmoves2 + Double.parseDouble(objScheduleSimulatorCurBean.getMoves());
					
					totalWindowhrs2 = totalWindowhrs2 + Double.parseDouble(objScheduleSimulatorCurBean.getWindow_hrs());

					totalPortStay2 = totalPortStay2 + Double.parseDouble(objScheduleSimulatorCurBean.getPortstay());

					//totalberth2 = totalberth2 + Double.parseDouble(objScheduleSimulatorCurBean.getBerthProductivity());

					totalbuffertime2 = totalbuffertime2 + Double.parseDouble(objScheduleSimulatorCurBean.getBuffertime());

					totaldistance2 = totaldistance2 + Double.parseDouble(objScheduleSimulatorCurBean.getDistancetonextport());

					totalProformaport2 = totalProformaport2 + Double.parseDouble(String.valueOf(objScheduleSimulatorCurBean.getProformaport()));

					totalPlannedport2 = totalPlannedport2 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedport());

					totalideltime2 = totalideltime2 + Double.parseDouble(objScheduleSimulatorCurBean.getIdletime());

					totalPlannedfuel2 = totalPlannedfuel2 + Double.parseDouble(objScheduleSimulatorCurBean.getPlannedfuel());

					totalProformafuel2 = totalProformafuel2 + Double.parseDouble(objScheduleSimulatorCurBean.getProformafuel());

					totalEstimatedadditional2 = totalEstimatedadditional2 + Double.parseDouble(objScheduleSimulatorCurBean.getEstimatedadditional());

					validCount++;

				}

			}

			// Calculate averages
			double averageProformaport1 = totalProformaport1 / validCount0;
			double averagePlannedport1 = totalPlannedport1 / validCount0;
			
			//Calculate BMPH
			double totalberth1 = totalmoves1 /totalWindowhrs1;

			double averageProformaport2 = totalProformaport2 / validCount;
			double averagePlannedport2 = totalPlannedport2 / validCount;
			
			//Calculate BMPH
			double totalberth2 = totalmoves2 /totalWindowhrs2;

			objBean.setTotalEstimatedadditional(totalEstimatedadditional);
			objBean.setTotalPlannedfuel(totalPlannedfuel);
			objBean.setTotalProformafuel(totalProformafuel);
			objBean.setTotalPlannedport(totalPlannedport);
			objBean.setTotalProformaport(totalProformaport);
			objBean.setTotaldistance(totaldistance);
			objBean.setTotalbuffertime(totalbuffertime);
			objBean.setTotalberth(totalberth);
			objBean.setTotalmoves(totalmoves);
			objBean.setTotalPortStay(totalPortStay);
			objBean.setTotalideltime(totalideltime);
			objBean.setAverageProformaport(averageProformaport);
			objBean.setAveragePlannedport(averagePlannedport);
			objBean.setTotalEstimatedfuelcost(totalestimatedfuelcost);
			
			
			objBean.setTotalEstimatedfuelcost1(totalestimatedfuelcost1);
			objBean.setAveragePlannedport1(averagePlannedport1);
			objBean.setAverageProformaport1(averageProformaport1);
			objBean.setTotalEstimatedadditional1(totalEstimatedadditional1);
			objBean.setTotalProformafuel1(totalProformafuel1);
			objBean.setTotalPlannedfuel1(totalPlannedfuel1);
			objBean.setTotalPlannedport1(totalPlannedport1);
			objBean.setTotalProformaport1(totalProformaport1);
			objBean.setTotaldistance1(totaldistance1);
			objBean.setTotalbuffertime1(totalbuffertime1);
			objBean.setTotalberth1(totalberth1);
			objBean.setTotalmoves1(totalmoves1);
			objBean.setTotalPortStay1(totalPortStay1);
			objBean.setTotalideltime1(totalideltime1);
			
			objBean.setAveragePlannedport2(averagePlannedport2);
			objBean.setAverageProformaport2(averageProformaport2);
			objBean.setTotalEstimatedadditional2(totalEstimatedadditional2);
			objBean.setTotalProformafuel2(totalProformafuel2);
			objBean.setTotalPlannedfuel2(totalPlannedfuel2);
			objBean.setTotalPlannedport2(totalPlannedport2);
			objBean.setTotalProformaport2(totalProformaport2);
			objBean.setTotaldistance2(totaldistance2);
			objBean.setTotalbuffertime2(totalbuffertime2);
			objBean.setTotalberth2(totalberth2);
			objBean.setTotalmoves2(totalmoves2);
			objBean.setTotalPortStay2(totalPortStay2);
			objBean.setTotalideltime2(totalideltime2);
			
			objBean.setGetvesselconsumption(vessel_consumption);
			objBean.setSearchList(searchList1);
			objBean.setProfamaList(profamaList1);
			objBean.setMessage("success");
		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			objBean.setMessage("failure");
		}
		return objBean;
	}

	@Override
	public ScheduleSimulatorBean update(ScheduleSimulatorBean vesselPerf) {
		ScheduleSimulatorBean Bean = new ScheduleSimulatorBean();

		// jdbcTemplate.update(ScheduleSimulatorQueryUtil.addhdr,
		// vesselPerf.getProformaName(),vesselPerf.getVesselCode(),
		// vesselPerf.getFuelPrice(),vesselPerf.getService());
		try {

			jdbcTemplate.update(ScheduleSimulatorQueryUtil.updatehdr, vesselPerf.getProformaName(), vesselPerf.getFuelPrice(),vesselPerf.getRemarks(), vesselPerf.getProformaName());

			/*
			 * List<ScheduleSimulatorBean> alDetailList =
			 * vesselPerf.getScheduleSimulatorBeanDetail();
			 */
			jdbcTemplate.update(ScheduleSimulatorQueryUtil.deletedlpro, vesselPerf.getProformaName());
			List<ScheduleSimulatorCurBean> alDetailList1 = vesselPerf.getScheduleSimulatorBeanDetail1();

			// String query = "";
			String query1 = "";

			/*
			 * query += ScheduleSimulatorQueryUtil.GET_LIST_UPDATE;
			 * System.out.println(query);
			 */

			query1 += ScheduleSimulatorQueryUtil.GET_CurLIST_INSERT;
			System.out.println(query1);

			/*
			 * for (ScheduleSimulatorBean objScheduleSimulatorBean :
			 * alDetailList) { jdbcTemplate.update(query,
			 * objScheduleSimulatorBean.getVoyageCode(),
			 * objScheduleSimulatorBean.getPort(),
			 * objScheduleSimulatorBean.getTerminal(),
			 * objScheduleSimulatorBean.getEta(),
			 * objScheduleSimulatorBean.getIdletime(),
			 * objScheduleSimulatorBean.getPilottime(),
			 * objScheduleSimulatorBean.getEtb(),
			 * objScheduleSimulatorBean.getDelayvsproformaETB(),
			 * objScheduleSimulatorBean.getEtd(),
			 * objScheduleSimulatorBean.getDelayvsproformaETD(),
			 * objScheduleSimulatorBean.getMoves(),
			 * objScheduleSimulatorBean.getPortstay(),
			 * objScheduleSimulatorBean.getBerthProductivity(),
			 * objScheduleSimulatorBean.getPilottimeout(),
			 * objScheduleSimulatorBean.getBuffertime(),
			 * objScheduleSimulatorBean.getDistancetonextport(),
			 * objScheduleSimulatorBean.getProformaport(),
			 * objScheduleSimulatorBean.getPlannedport(),
			 * objScheduleSimulatorBean.getPlannedfuel(),
			 * objScheduleSimulatorBean.getProformafuel(),
			 * objScheduleSimulatorBean.getEstimatedadditional(),
			 * objScheduleSimulatorBean.getEstimatedfuelcost(),
			 * objScheduleSimulatorBean.getSimulatorPreVoy()
			 * ,vesselPerf.getProformaName()); Bean.setSuccess(true);
			 * 
			 * }
			 */

			for (ScheduleSimulatorCurBean objScheduleSimulatorCurBean : alDetailList1) {
				jdbcTemplate.update(query1, vesselPerf.getVesselCode(), vesselPerf.getService().replaceAll("'", ""), objScheduleSimulatorCurBean.getVesselsminsp(),
						objScheduleSimulatorCurBean.getVesselsmaxsp(), vesselPerf.getProformaName(), vesselPerf.getFuelPrice(), objScheduleSimulatorCurBean.getVoyageCode(),
						objScheduleSimulatorCurBean.getPort(), objScheduleSimulatorCurBean.getTerminal(), objScheduleSimulatorCurBean.getEta(),
						objScheduleSimulatorCurBean.getIdletime(), objScheduleSimulatorCurBean.getPilottime(), objScheduleSimulatorCurBean.getEtb(),
						objScheduleSimulatorCurBean.getDelayvsproformaETB(), objScheduleSimulatorCurBean.getEtd(), objScheduleSimulatorCurBean.getDelayvsproformaETD(),
						objScheduleSimulatorCurBean.getMoves(), objScheduleSimulatorCurBean.getPortstay(), objScheduleSimulatorCurBean.getBerthProductivity(),
						objScheduleSimulatorCurBean.getPilottimeout(), objScheduleSimulatorCurBean.getBuffertime(), objScheduleSimulatorCurBean.getDistancetonextport(),
						objScheduleSimulatorCurBean.getProformaport(), objScheduleSimulatorCurBean.getPlannedport(), objScheduleSimulatorCurBean.getPlannedfuel(),
						objScheduleSimulatorCurBean.getProformafuel(), objScheduleSimulatorCurBean.getEstimatedadditional(), objScheduleSimulatorCurBean.getEstimatedfuelcost(),
						objScheduleSimulatorCurBean.getSimulatorPreVoy(), objScheduleSimulatorCurBean.getStreaming_hrs(), objScheduleSimulatorCurBean.getPilot_in_hrs(),
						objScheduleSimulatorCurBean.getPilot_out_hrs(), objScheduleSimulatorCurBean.getWindow_hrs());
				Bean.setSuccess(true);
			}
			/*
			 * }else { Bean.setMessage("Already exits in Profomaname"); }
			 */
		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			Bean.setMessage("failure");
		}

		return Bean;
	}

	@Override
	public boolean delete(String proformaname) {
		boolean isdeleted = false;
		jdbcTemplate.update(ScheduleSimulatorQueryUtil.deletehr, proformaname);
		try {
			jdbcTemplate.update(ScheduleSimulatorQueryUtil.deletedlact, proformaname);
			jdbcTemplate.update(ScheduleSimulatorQueryUtil.deletedlpro, proformaname);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@Override
	public ScheduleSimulatorResultBean gettimezone(ScheduleSimulatorBean vesselPerf) {
		ScheduleSimulatorResultBean resultBean = new ScheduleSimulatorResultBean();
		List<TimezoneBean> timezone = new ArrayList<>();
		try {
			String query = "";
			String service = vesselPerf.getService().replaceAll("'", "");
			query += ScheduleSimulatorQueryUtil.GET_Time_list;
			System.out.println(query);
			timezone = jdbcTemplate.query(query, new Object[] { service }, new BeanPropertyRowMapper<>(TimezoneBean.class));
			resultBean.setTimezone(timezone);
	
			
			resultBean.setMessage("success");
		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ScheduleSimulatorResultBean gettimezonecal(ScheduleSimulatorBean vesselPerf) {
		ScheduleSimulatorResultBean resultBean = new ScheduleSimulatorResultBean();
		List<TimezoneBean> timezone = new ArrayList<>();
		try {
			String query = "";
			
			query += ScheduleSimulatorQueryUtil.GET_Time_cal;
			System.out.println(query);
			timezone = jdbcTemplate.query(query, new Object[] { vesselPerf.getQdate(),vesselPerf.getQdate(),vesselPerf.getQdate(),vesselPerf.getQdate(),vesselPerf.getService().replaceAll("'", "") }, new BeanPropertyRowMapper<>(TimezoneBean.class));
			
			resultBean.setTimezone(timezone);
			resultBean.setMessage("success");
		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ScheduleSimulatorResultBean gettimezone1(ScheduleSimulatorBean vesselPerf) {
		ScheduleSimulatorResultBean resultBean = new ScheduleSimulatorResultBean();
		
		List<TimezoneBean> timezone1 = new ArrayList<>();
		try {
			String query = "";
			String [] velservice = vesselPerf.getService().split("-");
			
			query += ScheduleSimulatorQueryUtil.GET_Time_list;

			timezone1 = jdbcTemplate.query(query, new Object[] { velservice[0]}, new BeanPropertyRowMapper<>(TimezoneBean.class));
			
			
			resultBean.setTimezone(timezone1);
						
			resultBean.setMessage("success");
		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ScheduleSimulatorResultBean gettimezonecal1(ScheduleSimulatorBean vesselPerf) {
		ScheduleSimulatorResultBean resultBean = new ScheduleSimulatorResultBean();
		List<TimezoneBean> timezone = new ArrayList<>();
		try {
			String query = "";
			String [] velservice = vesselPerf.getService().split("-");
			query += ScheduleSimulatorQueryUtil.GET_Time_cal;
			timezone = jdbcTemplate.query(query, new Object[] { vesselPerf.getQdate(),vesselPerf.getQdate(),vesselPerf.getQdate(),vesselPerf.getQdate(),velservice[0] }, new BeanPropertyRowMapper<>(TimezoneBean.class));
			
			resultBean.setTimezone(timezone);
			resultBean.setMessage("success");
		} catch (Exception e) {
			// LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ScheduleSimulatorBean getbunkerrate(String vesselCode) {

		ScheduleSimulatorBean objScheduleSimulatorBean = new ScheduleSimulatorBean();

		try {
			String bunker_rate_usd = "";
			String request_no="";
			String purchase_order_no="";
			String supplier_id="";
			String bunker_quot_id="";
			String bunker_type_id="";
			//int  bunkertotal = 0;
			String [] velservice = vesselCode.split("-");
			request_no = jdbcTemplate.queryForObject(ScheduleSimulatorQueryUtil.GET_request_no, new Object[] { velservice[0] }, String.class);
			purchase_order_no = jdbcTemplate.queryForObject(ScheduleSimulatorQueryUtil.GET_purchase_order_no, new Object[] { velservice[0] }, String.class);
			supplier_id = jdbcTemplate.queryForObject(ScheduleSimulatorQueryUtil.GET_supplier_id, new Object[] { velservice[0] }, String.class);
			
			bunker_type_id = jdbcTemplate.queryForObject(ScheduleSimulatorQueryUtil.GET_bunker_type_id, new Object[] {purchase_order_no}, String.class);
			
			bunker_quot_id = jdbcTemplate.queryForObject(ScheduleSimulatorQueryUtil.GET_bunker_quot_id, new Object[] {request_no,supplier_id}, String.class);
			
			bunker_rate_usd = jdbcTemplate.queryForObject(ScheduleSimulatorQueryUtil.GET_bunker_rate_usd, new Object[] {bunker_type_id,bunker_quot_id}, String.class);
			
			//List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ScheduleSimulatorQueryUtil.GET_bunker_quot_id, new Object[] { request_no });

//			for (Map<String, Object> row : rows1) {
//			    Object supplierQuotIdObj = row.get("bunker_quot_id");
//			    if (supplierQuotIdObj != null) {
//			        try {
//			            bunker_rate_usd = jdbcTemplate.queryForObject(ScheduleSimulatorQueryUtil.GET_bunker_rate_usd, new Object[] { supplierQuotIdObj }, String.class);
//			            bunkertotal = bunkertotal + Double.valueOf(bunker_rate_usd).intValue(); // Convert to int
//			            bunker_rate_usd = String.valueOf(bunkertotal);
//			        } catch (IncorrectResultSizeDataAccessException e) {
//			            // Handle the exception (e.g., log an error, throw a custom exception, etc.)
//			            // This exception may occur if there are multiple results for the given supplierQuotIdObj
//			            e.printStackTrace(); // You might want to log the exception or handle it in a more appropriate way
//			        }
//			    }
//			}
		    
		    List<Map<String, Object>> rows = jdbcTemplate.queryForList(ScheduleSimulatorQueryUtil.GET_Vessel_min_max, new Object[] { velservice[0] });

			for (Map row : rows) {
				BigDecimal minSpeedDecimal = (BigDecimal) row.get("vessel_min_speed");
			    BigDecimal maxSpeedDecimal = (BigDecimal) row.get("vessel_max_speed");

			    // Convert BigDecimal to Integer
			    Integer minSpeed = minSpeedDecimal.intValue();
			    Integer maxSpeed = maxSpeedDecimal.intValue();

			    // Set the values in your bean
			    objScheduleSimulatorBean.setVesselsmin(minSpeed);
			    objScheduleSimulatorBean.setVesselsmax(maxSpeed);;
			}

			objScheduleSimulatorBean.setBunkerrate(bunker_rate_usd);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objScheduleSimulatorBean;

	}

	@Override
	public ScheduleSimulatorBean getautoincrement(String service) {

		ScheduleSimulatorBean objScheduleSimulatorBean = new ScheduleSimulatorBean();

		try {
			
			String Query = jdbcTemplate.queryForObject(
			        "SELECT CASE WHEN MAX(proformaname) IS NULL THEN '" + service + "-00001' " +
			        "ELSE '" + service + "-' || " +
			        "lpad(cast(cast((SUBSTRING(MAX(proformaname), 5)) as int) + 1 as text), 5, '0') " +
			        "END AS proformaname FROM schedulesimulatorheader WHERE proformaname LIKE '" + service + "%'",
			        String.class);

		   
			objScheduleSimulatorBean.setProformaName(Query);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objScheduleSimulatorBean;

	}
}

/*
 * @Override public ScheduleSimulatorBean add(List<ScheduleSimulatorBean>
 * vesselPerf) { ScheduleSimulatorBean Bean = new ScheduleSimulatorBean();
 * String dfId = ""; try {
 * 
 * for (ScheduleSimulatorBean objdf : vesselPerf) {
 * 
 * jdbcTemplate.update(ScheduleSimulatorQueryUtil.add,
 * objdf.getProformaName(),objdf.getFuelPrice(),objdf.getVesselCode(),objdf.
 * getService(), objdf.getVoyageCode(), objdf.getPort(), objdf.getTerminal(),
 * objdf.getIdletime(),objdf.getEta(),objdf.getPilottime(),objdf.getEtb(),
 * objdf.getDelayvsproformaETB()
 * ,objdf.getEtd(),objdf.getDelayvsproformaETD(),objdf.getMoves(),objdf.
 * getPortstay(),objdf.getBerthProductivity(),objdf.getPilottimeout()
 * ,objdf.getBuffertime(),objdf.getDistancetonextport(),objdf.
 * getProformaport(),objdf.getPlannedport(),objdf.getVesselsminsp(),objdf.
 * getVesselsmaxsp() ,objdf.getProformafuel(),objdf.getPlannedfuel(),objdf.
 * getEstimatedadditional(),objdf.getEstimatedfuelcost());
 * Bean.setSuccess(true); } } catch (Exception e) { e.printStackTrace();
 * Bean.setSuccess(false); }
 * 
 * return Bean; }
 */

/*
 * @Override public List<Map<String, Object>> excellexport() { List<Map<String,
 * Object>> rows = new ArrayList<>(); // JdbcTemplate jdbcTemplate = new
 * JdbcTemplate(dataSource); try { rows =
 * jdbcTemplate.queryForList(ScheduleSimulatorQueryUtil.Exportexcel); }
 * catch(Exception e) { e.printStackTrace(); } return rows; }
 */
