package com.feedertech.mis.salesreport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SalesReportDAOImpl implements SalesReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SalesReportDAOImpl.class);

	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;

	@Override
	public List<SalesReportBean> getBocData() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.BOCS_DATA);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("BOCS_CODE")));
				bean.setText(String.valueOf(row.get("BOCS_CODE")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getVesselData(String formCode, String userId) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			System.out.println("kathir");
			System.out.println(formCode);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_VESSEL_DATA, new Object[] { formCode, userId });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("VESSEL_CODE")));
				bean.setText(String.valueOf(row.get("VESSEL_CODE")) + " - " + String.valueOf(row.get("VESSEL_NAME")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getIncomeAccountCode() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_INCOME_SUMMARY);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("ACCT_HEAD_CODE")));
				bean.setText(String.valueOf(row.get("ACCT_HEAD_NAME")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getExpenseAccountCode() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_EXPENSE_SUMMARY);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("ACCT_HEAD_CODE")));
				bean.setText(String.valueOf(row.get("ACCT_HEAD_NAME")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getVoyageData(String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_VOYAGE_DATA, new Object[] { vessel });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("VOYAGE_ID")));
				bean.setText(String.valueOf(row.get("VOYAGE_ID")));
				bean.setSector(String.valueOf(row.get("sector_id")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getCustomerData() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_CUSTOMER_DATA);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("MLO_CODE")));
				bean.setText(String.valueOf(row.get("MLO_SHORT_NAME")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getPortData() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_PORT_DATA);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("PORT_CODE")));
				bean.setText(String.valueOf(row.get("PORT_CODE")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getUserData() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_USER_DATA);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("EMP_ID")));
				bean.setText(String.valueOf(row.get("EMP_ID"))+"-"+String.valueOf(row.get("EMP_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getCompanyData() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_COMPANY_DATA);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("company_code")));
				bean.setText(String.valueOf(row.get("Location")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getSectorData() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_SECTOR_DATA);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("SECTOR_CODE")));
				bean.setText(String.valueOf(row.get("SECTOR_CODE")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getVendorData() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_SUPPLIER_DATA);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("vendor_name")));
				bean.setText(String.valueOf(row.get("vendor_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getSectorVoyageData(String sectorId) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_SECTOR_VOYAGE_DATA, new Object[] { sectorId });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("VOYAGE_ID")));
				bean.setText(String.valueOf(row.get("VOYAGE_ID")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getVesselSectorData(String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_SECTOR_VESSEL_DATA, new Object[] { vessel });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("SECTOR_Id")));
				bean.setText(String.valueOf(row.get("SECTOR_Id")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> geNoofMoveVoyage() {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_NO_OF_MOVES_VOYAGE);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setId(String.valueOf(row.get("voyage_id")));
				bean.setText(String.valueOf(row.get("voyage_id")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getBocCountData(String bocdata, String year, String sector) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondition = "";
			if (!convertNullString(year).isEmpty() && !convertNullString(year).equals("")) {
				wherecondition = wherecondition + " and year='" + year +"'";
			}

			if (!convertNullString(sector).isEmpty() && !convertNullString(sector).equals("")) {
				wherecondition = wherecondition + " and SECTOR_ID='" + sector + "'";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_BOCS_SECTOR_DATA + wherecondition + " order by year",
					new Object[] { bocdata });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("year")) + "-" + String.valueOf(row.get("SECTOR_ID")));
				bean.setLabel(String.valueOf(row.get("bocs_code")));
				bean.setCost(Double.parseDouble(String.valueOf(row.get("TOTAL_TEUS"))));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getActualProject(String vessel, String year, String sector) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondition = "";
			if (!convertNullString(sector).isEmpty() && !convertNullString(sector).equals("")) {
				wherecondition = wherecondition + " and sector_id='" + sector + "'";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_VESSEL_UTILIZATION + wherecondition
					+ "order by voyage_id", new Object[] { vessel, year, });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setVoyage(String.valueOf(row.get("voyage_id")));
				bean.setActualTeus(Double.parseDouble(String.valueOf(row.get("actualtue"))));
				bean.setProjectTeus(Double.parseDouble(String.valueOf(row.get("projectteus"))));
				bean.setProjectWeight(Double.parseDouble(String.valueOf(row.get("projectWeight"))));
				bean.setActualWeight(Double.parseDouble(String.valueOf(row.get("actualweight"))));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getCostofvoyage(String voyage) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_VOYAGE_COST, new Object[] { voyage });

			for (Map row : rows) {

				SalesReportBean bean = new SalesReportBean();
				bean.setVoyage(String.valueOf(row.get("voyage_id")));
				bean.setNoOfDays(Double.parseDouble(String.valueOf(row.get("NOOFDAYS"))));
				bean.setOffDays(Double.parseDouble(String.valueOf(row.get("OFFDAYS"))));
				bean.setCharterHireCost(Double.parseDouble(String.valueOf(row.get("CHARTER_HIRE_COST"))));
				bean.setFoCost(Double.parseDouble(String.valueOf(row.get("FO_COST"))));
				bean.setDoCost(Double.parseDouble(String.valueOf(row.get("DO_COST"))));
				bean.setPortAgencyCost(Double.parseDouble(String.valueOf(row.get("PORT_AGENCY_COST"))));
				bean.setLiabltyCost(Double.parseDouble(String.valueOf(row.get("LIABLTY_COST"))));
				bean.setAwrpCost(Double.parseDouble(String.valueOf(row.get("AWRP_COST"))));
				bean.setEwriCost(Double.parseDouble(String.valueOf(row.get("EWRI_COST"))));
				bean.setKrCost(Double.parseDouble(String.valueOf(row.get("KR_COST"))));
				bean.setLohCost(Double.parseDouble(String.valueOf(row.get("LOH_COST"))));
				bean.setArmedGuardCost(Double.parseDouble(String.valueOf(row.get("ARMED_GUARD_COST"))));
				bean.setCevCost(Double.parseDouble(String.valueOf(row.get("CEV_COST"))));

				list.add(bean);
			}
			if (list.size() == 0) {
				SalesReportBean bean = new SalesReportBean();

				bean.setNoOfDays(0);
				bean.setOffDays(0);
				bean.setCharterHireCost(0);
				bean.setFoCost(0);
				bean.setDoCost(0);
				bean.setPortAgencyCost(0);
				bean.setLiabltyCost(0);
				bean.setAwrpCost(0);
				bean.setEwriCost(0);
				bean.setKrCost(0);
				bean.setLohCost(0);
				bean.setArmedGuardCost(0);
				bean.setCevCost(0);

				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getVesselPunctual(String vessel, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_PUNT_PERC, new Object[] { vessel, year });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setPort(String.valueOf(row.get("port")));
				bean.setPercentsage(Double.parseDouble(String.valueOf(row.get("PERCENTAGE"))));

				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getBunkerPunctual(String supplier, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_BUNKER_PUNT, new Object[] { supplier, year });

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setPort(String.valueOf(row.get("SUPPLIED_PORT")));
				bean.setPercentsage(Double.parseDouble(String.valueOf(row.get("PERCENTAGE"))));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getChartHireCost(String vessel, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_CHART_HIRE_COST(vessel,year));

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(vessel);
				bean.setLabel(vessel);
				if(row.get("HIRE_COST") !=null)
				bean.setCost(Double.parseDouble(String.valueOf(row.get("HIRE_COST"))));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getBunkerCost(String month, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondition = "";
			String wherecondition1 = "";
			if (!year.isEmpty() && !year.equals("")) {

				if (wherecondition.isEmpty()) {
					wherecondition = " where year='" + year + "'";
				} else {
					wherecondition = wherecondition + " and year='" + year +"'";
				}

			}
			if (!month.isEmpty() && !month.equals("")) {
				if (wherecondition.isEmpty()) {
					wherecondition = " where month='" + month + "'";
				} else {
					wherecondition = wherecondition + " and month='" + month +"'";
				}

			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_BUNKER_COST + wherecondition);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("data")));
				bean.setLabel(String.valueOf(row.get("data")));
				bean.setCost(Double.parseDouble(String.valueOf(row.get("Amount"))));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getPortandAgentCost(String month, String year, String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		SalesReportBean portBean = new SalesReportBean();
		SalesReportBean agencyBean = new SalesReportBean();
		try {
			String wherecondition = "";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_PORT_AGENCY,new Object[]{vessel,year,month});

			for (Map row : rows) {
				portBean.setLabel("Port Cost");
				agencyBean.setLabel("Agency Cost");
				portBean.setCost(Double.parseDouble(String.valueOf(row.get("portCost"))));
				agencyBean.setCost(Double.parseDouble(String.valueOf(row.get("agencyCost"))));
			}
			list.add(portBean);
			list.add(agencyBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getMiscellaneCost(String month, String year, String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondition = "";

			if (!year.isEmpty() && !year.equals("")) {

				if (wherecondition.isEmpty()) {
					wherecondition = " where year='" + year + "'";
				} else {
					wherecondition = wherecondition + " and year='" + year + "'";
				}

			}
			if (!month.isEmpty() && !month.equals("")) {
				if (wherecondition.isEmpty()) {
					wherecondition = " where month='" + month + "'";
				} else {
					wherecondition = wherecondition + " and month='" + month + "'";
				}

			}

			if (!vessel.isEmpty() && !vessel.equals("")) {
				if (wherecondition.isEmpty()) {
					wherecondition = " where vessel='" + vessel + "'";
				} else {
					wherecondition = wherecondition + " and vName='" + vessel + "'";
				}

			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_MISCELLANEOUS_COST + wherecondition);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("port")));
				bean.setLabel(String.valueOf(row.get("port")));
				bean.setCost(Double.parseDouble(String.valueOf(row.get("Amount"))));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<SalesReportBean> getBunkerCOnsumption(String month, String year, String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondith = "where QUATITY <> 0";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and year='" + year + "'";
				}
			}
			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where month='" + month +"'";
				} else {
					wherecondith = wherecondith + " and month='" + month + "'";
				}
			}

			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where vessel_id='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and vessel_id='" + vessel + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(SalesReportQueryUtil.GET_BUNKER_CONSUMPTION + wherecondith + " order by month");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("MONTHNAME")) + "-" + String.valueOf(row.get("vessel_id")));
				bean.setLabel(String.valueOf(row.get("MONTHNAME")) + "-" + String.valueOf(row.get("vessel_id")));
				bean.setCost(Double.parseDouble(String.valueOf(row.get("QUATITY"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getPortStay(String month, String year, String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondith = " where Hours<>0";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and year='" + year +"'";
				}
			}
			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where month='" + month +"'";
				} else {
					wherecondith = wherecondith + " and month='" + month +"'";
				}
			}

			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where Vessel_ID='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and Vessel_ID='" + vessel + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_PORT_STAY + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf("MONTHNAME") + "-" + String.valueOf(row.get("Vessel_ID")));
				bean.setLabel(String.valueOf("MONTHNAME") + "-" + String.valueOf(row.get("Vessel_ID")));
				bean.setCost(Double.parseDouble(String.valueOf(row.get("Hours"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	private String convertNullString(String value) {
		try {
			if (!value.trim().equals("null") && value.trim() != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			// e.printStackTrace();
			value = "";

		}

		return value;
	}

	private String convertNullDouble(String value) {
		try {
			if (!value.trim().equals("null") && value.trim() != null) {
				value = value;
			} else {
				value = "0.0";
			}
		} catch (Exception e) {
			// e.printStackTrace();
			value = "0.0";

		}

		return value;
	}

	@Override
	public List<SalesReportBean> getBerthStay(String month, String year, String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondith = "";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where syear='" + year +"'";
				} else {
					wherecondith = wherecondith + " and syear='" + year +"'";
				}
			}
			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SMONTH='" + month +"'";
				} else {
					wherecondith = wherecondith + " and SMONTH='" + month +"'";
				}
			}

			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VName='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and VName='" + vessel + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_BERTH_STAY + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("MONTHNAME")) + "-" + String.valueOf(row.get("VName")));
				bean.setLabel(String.valueOf(row.get("MONTHNAME")) + "-" + String.valueOf(row.get("VName")));
				bean.setCost(Double.parseDouble(String.valueOf(row.get("BERTHSTAY"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getRoundVoyage(String month, String year, String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondith = "";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where eta_year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and eta_year='" + year +"'";
				}
			}
			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where eta_month='" + month +"'";
				} else {
					wherecondith = wherecondith + " and eta_month='" + month +"'";
				}
			}

			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and VESSEL_ID='" + vessel + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_ROUND_VOYAGE + wherecondith
					+ "group by eta_month,VESSEL_ID,eta_year");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("MONTHNAME")) + "-" + String.valueOf(row.get("VESSEL_ID")));
				bean.setLabel(String.valueOf(row.get("MONTHNAME")) + "-" + String.valueOf(row.get("VESSEL_ID")));

				bean.setCost(Double.parseDouble(convertNullDouble(String.valueOf(row.get("TOTALHR")))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getNoOfMoves(String voyage, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondith = "";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and year='" + year +"'";
				}
			}
			if (!convertNullString(voyage).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where voyage_id='" + voyage + "'";
				} else {
					wherecondith = wherecondith + " and voyage_id='" + voyage + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_NO_OF_MOVES + wherecondith);

			for (Map row : rows) {

				SalesReportBean bean = new SalesReportBean();
				bean.setPort(String.valueOf(row.get("Port_id")));
				bean.setActualTeus(Double.parseDouble(String.valueOf(row.get("TOTAL_MOVE"))));
				bean.setProjectTeus(Double.parseDouble(String.valueOf(row.get("Hours"))));

				list.add(bean);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getSpeed(String vessel, String sector, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String wherecondith = "";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where createdyear='" + year +"'";
				} else {
					wherecondith = wherecondith + " and createdyear='" + year +"'";
				}
			}
			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where vessel_name='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and  vessel_name='" + vessel + "'";
				}
			}

			if (!convertNullString(sector).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SECTOR_id='" + sector + "'";
				} else {
					wherecondith = wherecondith + " and  SECTOR_id='" + sector + "'";
				}
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_SPEED + wherecondith);

			for (Map row : rows) {

				SalesReportBean bean = new SalesReportBean();
				bean.setPort(String.valueOf(row.get("Port_id")));
				bean.setAvgspeed(Double.parseDouble(String.valueOf(row.get("avg_speed"))));
				bean.setMinspeed(Double.parseDouble(String.valueOf(row.get("min_speed"))));
				bean.setMaxspeed(Double.parseDouble(String.valueOf(row.get("max_speed"))));

				list.add(bean);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getBerthProd(String year, String vessel) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and  year='" + year +"'";
				}
			}
			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VNAME=" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and  VNAME='" + vessel + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_BERTH_PRODUCTIVITY + wherecondith + "ORDER BY VNAME");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("VNAME")));
				bean.setLabel(String.valueOf(row.get("VNAME")));

				bean.setCost(Double.parseDouble(String.valueOf(row.get("PRODUCTIVITY"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getCostPerTeu(String voyage, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {
			String wherecondith = "";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and year='" + year +"'";
				}
			}
			if (!convertNullString(voyage).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VOYAGE_ID='" + voyage + "'";
				} else {
					wherecondith = wherecondith + " and  VOYAGE_ID='" + voyage + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_COST_PER_TUES + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setSeries(String.valueOf(row.get("POL")));
				bean.setLabel(String.valueOf(row.get("POL")));

				bean.setCost(Double.parseDouble(String.valueOf(row.get("NO_OF_TEUS"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getPortToPortStay(String pol, String pod, String year, String customer) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and year='" + year +"'";
				}
			}

			if (!convertNullString(pol).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where pol='" + pol + "'";
				} else {
					wherecondith = wherecondith + " and  pol='" + pol + "'";
				}
			}

			if (!convertNullString(pod).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where pod='" + pod + "'";
				} else {
					wherecondith = wherecondith + " and  pod='" + pod + "'";
				}
			}

			if (!convertNullString(customer).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MLO_SHORT_NAME=GET_COMPANY('" + customer + "')";
				} else {
					wherecondith = wherecondith + " and  MLO_SHORT_NAME=GET_COMPANY('" + customer + "')";
				}
			}
			System.out.println(SalesReportQueryUtil.GET_PORT_TO_PORT_RATE + wherecondith + " group by MLO_SHORT_NAME,POL,POD,YEAR ");
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_PORT_TO_PORT_RATE + wherecondith
					+ " group by MLO_SHORT_NAME,POL,POD,YEAR ");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setCustomer(String.valueOf(row.get("MLO_SHORT_NAME")));
				bean.setRate(Double.parseDouble(String.valueOf(row.get("Rate"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getMloPortToPortStay(String customer, String pol, String pod, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";
			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and year='" + year +"'";
				}
			}

			if (!convertNullString(pol).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where pol='" + pol + "'";
				} else {
					wherecondith = wherecondith + " and  pol='" + pol + "'";
				}
			}

			if (!convertNullString(pod).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where pod='" + pod + "'";
				} else {
					wherecondith = wherecondith + " and  pod='" + pod + "'";
				}
			}

			if (!convertNullString(customer).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MLO_ID='" + customer + "'";
				} else {
					wherecondith = wherecondith + " and  MLO_ID='" + customer + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_PORT_TO_PORT_RATE + wherecondith
					+ " group by MLO_ID,MLO_SHORT_NAME,POL,POD,YEAR");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setCustomer(String.valueOf(row.get("MLO_SHORT_NAME")));
				bean.setRate(Double.parseDouble(String.valueOf(row.get("Rate"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getRateandTeus(String customer, String pol, String pod, String fromdate, String todate) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";
			if (!convertNullString(fromdate).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VALID_TILL >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
				} else {
					wherecondith = wherecondith + " and VALID_TILL >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
				}
			}

			if (!convertNullString(todate).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VALID_FROM <= " + "to_date('" + todate + "','dd-mm-yyyy')";
				} else {
					wherecondith = wherecondith + " and VALID_FROM <= " + "to_date('" + todate + "','dd-mm-yyyy')";
				}
			}

			if (!convertNullString(pol).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where pol='" + pol + "'";
				} else {
					wherecondith = wherecondith + " and  pol='" + pol + "'";
				}
			}

			if (!convertNullString(pod).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where pod='" + pod + "'";
				} else {
					wherecondith = wherecondith + " and  pod='" + pod + "'";
				}
			}

			if (!convertNullString(customer).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MLO='" + customer + "'";
				} else {
					wherecondith = wherecondith + " and  MLO='" + customer + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_RATE_VS_TEUS + wherecondith
					+ "  group by MLO,POL,POD,MLO_SHORT_NAME) as temp Order by RATE,MLO_SHORT_NAME");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setCustomer(String.valueOf(row.get("MLO_SHORT_NAME")));
				bean.setRate(Double.parseDouble(String.valueOf(row.get("Rate"))));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("TOTAL_TEUS"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getTeusUtilization(String vessel, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID='" + vessel + "'";
				}
			}

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where createdyear='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  createdyear='" + year + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_TUES_UTILIZATION + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setVoyage(String.valueOf(row.get("VOYAGE_ID")));
				bean.setTotalteus(Double.parseDouble(String.valueOf(row.get("TOT_TEUS"))));
				bean.setTeusutili(Double.parseDouble(String.valueOf(row.get("TEUS_UTILIZED"))));
				bean.setTotalweight(Double.parseDouble(String.valueOf(row.get("TOT_WEIGHT"))));
				bean.setWeightutili(Double.parseDouble(String.valueOf(row.get("WEIGHT_UTILIZED"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getEWUtilization(String vessel, String year, String direction) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID='" + vessel + "'";
				}
			}

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year=" + year;
				} else {
					wherecondith = wherecondith + " and  year='" + year+"'";
				}
			}

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where BOUND='" + direction + "'";
				} else {
					wherecondith = wherecondith + " and  BOUND='" + direction + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_EW_UTILIZATION + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setVoyage(String.valueOf(row.get("VOYAGE_ID")));
				bean.setTotalteus(Double.parseDouble(String.valueOf(row.get("TOT_TEUS"))));
				bean.setTeusutili(Double.parseDouble(String.valueOf(row.get("TEUS_UTILIZED"))));
				bean.setTotalweight(Double.parseDouble(String.valueOf(row.get("TOT_WEIGHT"))));
				bean.setWeightutili(Double.parseDouble(String.valueOf(row.get("WEIGHT_UTILIZED"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getCustomPerform(String company, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(company).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where COMPANY_ID='" + company + "'";
				} else {
					wherecondith = wherecondith + " and  COMPANY_ID='" + company + "'";
				}
			}

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and  year='" + year;
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_CUSTOMER_PERFORMANCE + wherecondith
					+ " group by year,COMPANY_ID,MLO");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setCustomer(String.valueOf(row.get("MLO")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("TOTAL"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getCustomSupport(String company, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(company).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where COMPANY_ID='" + company + "'";
				} else {
					wherecondith = wherecondith + " and  COMPANY_ID='" + company + "'";
				}
			}

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year +"'";
				} else {
					wherecondith = wherecondith + " and  year='" + year +"'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_CUSTOMER_SUPPORT + wherecondith
					+ "  group by year,COMPANY_ID,MLO");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setCustomer(String.valueOf(row.get("MLO")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("TOTAL"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getBillPerformance(String user, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(user).isEmpty()) {

				wherecondith = wherecondith + " and  CREATED_BY='" + user + "'";

			}

			if (!convertNullString(year).isEmpty()) {

				wherecondith = wherecondith + " and  year='" + year +"'";

			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_BILL_PERFORMANCE + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setYear(String.valueOf(row.get("month")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("DELAY"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getTdrPerformance(String company, String vessel, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where tdr_year='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  tdr_year='" + year + "'";
				}
			}

			if (!convertNullString(company).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where COMPANY='" + company + "'";
				} else {
					wherecondith = wherecondith + " and  COMPANY='" + company + "'";
				}
			}

			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID='" + vessel + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_TDR_PERFORMANCE + wherecondith
					+ " group by VESSEL_ID,POL,COMPANY,TDR_YEAR order by POL");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setYear(String.valueOf(row.get("POL")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("DAYS_DELAY_AVG"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getflsPerformance(String company, String vessel, String year) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where FLS_YEAR='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  FLS_YEAR='" + year + "'";
				}
			}

			if (!convertNullString(company).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where COMPANY='" + company + "'";
				} else {
					wherecondith = wherecondith + " and  COMPANY='" + company + "'";
				}
			}

			if (!convertNullString(vessel).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID='" + vessel + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID='" + vessel + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_TDR_PERFORMANCE + wherecondith
					+ " group by VESSEL_ID,POL,COMPANY,TDR_YEAR order by POL");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setPort(String.valueOf(row.get("POL")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("DAYS_DELAY_AVG"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getflsApprovalUnlock(String year, String month, String approval, String unlock) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  year='" + year + "'";
				}
			}

			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH='" + month + "'";
				} else {
					wherecondith = wherecondith + " and  MONTH='" + month + "'";
				}
			}

			if (!convertNullString(approval).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where APPROVED_BY='" + approval + "'";
				} else {
					wherecondith = wherecondith + " and  APPROVED_BY='" + approval + "'";
				}
			}

			if (!convertNullString(unlock).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where UNLOCK_BY='" + unlock + "'";
				} else {
					wherecondith = wherecondith + " and  UNLOCK_BY='" + unlock + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_FLS_APPROVE_UNLOCK + wherecondith
					+ " group by APPROVED_BY,YEAR,MONTH,UNLOCK_BY ");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setYear(String.valueOf(row.get("MONTH")) + "-" + String.valueOf(row.get("YEAR")));
				bean.setApprovalAmount(Double.parseDouble(String.valueOf(row.get("APPROVED"))));
				bean.setUnlockAmount(Double.parseDouble(String.valueOf(row.get("UNLOCK"))));

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getIncomeData(String year, String month, String account) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  year='" + year + "'";
				}
			}

			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH='" + month + "'";
				} else {
					wherecondith = wherecondith + " and  MONTH='" + month + "'";
				}
			}

			if (!convertNullString(account).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where ACCOUNT_NO='" + account + "'";
				} else {
					wherecondith = wherecondith + " and  ACCOUNT_NO='" + account + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_INCOMING_SUMM_PER + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setLabel(String.valueOf(row.get("CODE")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("TOTAL_AMOUNT"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getExPenseData(String year, String month, String account) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  year='" + year + "'";
				}
			}

			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH='" + month + "'";
				} else {
					wherecondith = wherecondith + " and  MONTH='" + month + "'";
				}
			}

			if (!convertNullString(account).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where ACCOUNT_NO='" + account + "'";
				} else {
					wherecondith = wherecondith + " and  ACCOUNT_NO='" + account + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_EXPENSE_SUMM_PER + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setLabel(String.valueOf(row.get("CODE")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("TOTAL_AMOUNT"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getScroing(String year, String month, String customer) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  year='" + year + "'";
				}
			}

			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH='" + month + "'";
				} else {
					wherecondith = wherecondith + " and  MONTH='" + month + "'";
				}
			}

			if (!convertNullString(customer).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where mlo=simcompanyname('" + customer + "')";
				} else {
					wherecondith = wherecondith + " and  mlo=simcompanyname('" + customer + "')";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_SCORING + wherecondith);

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setLabel("");
				bean.setTeusRanking(Double.parseDouble(String.valueOf(row.get("TEUS_RANK"))));
				bean.setTeusTotal(Double.parseDouble(String.valueOf(row.get("TEUS_TOTAL"))));
				bean.setIncomeRanking(Double.parseDouble(String.valueOf(row.get("INCOME_RANK"))));
				bean.setIncomeTotal(Double.parseDouble(String.valueOf(row.get("INCOME_TOTAL"))));
				bean.setOutstandRanking(Double.parseDouble(String.valueOf(row.get("OUTSTNG_AMT_RANK"))));
				bean.setOutstandTotal(Double.parseDouble(String.valueOf(row.get("OUTSTNG_AMT_TOTAL"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getTopTeus(String year, String month) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(year).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where year='" + year + "'";
				} else {
					wherecondith = wherecondith + " and  year='" + year + "'";
				}
			}

			if (!convertNullString(month).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH='" + month + "'";
				} else {
					wherecondith = wherecondith + " and  MONTH='" + month + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_TOP_TUES + wherecondith
					+ " order by NO_OF_TEUS desc) where rownum <= 10");

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setVoyage(String.valueOf(row.get("Voyage_id")));
				bean.setAmount(Double.parseDouble(String.valueOf(row.get("NO_OF_TEUS"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getFeetAvail(SalesReportBean ibean) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(ibean.getYear()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where Year='" + ibean.getYear() + "'";
				} else {
					wherecondith = wherecondith + " and  Year='" + ibean.getYear() + "'";
				}
			}

			if (!convertNullString(ibean.getMonth1()).isEmpty() && !convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH in (" + ibean.getMonth1() + "," + ibean.getMonth2() + ")";
				} else {
					wherecondith = wherecondith + " and  MONTH in (" + ibean.getMonth1() + "," + ibean.getMonth2() + ")";
				}
			} else if (!convertNullString(ibean.getMonth1()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH in (" + ibean.getMonth1() + ")";
				} else {
					wherecondith = wherecondith + " and  MONTH in (" + ibean.getMonth1() + ")";
				}
			} else if (!convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH in (" + ibean.getMonth2() + ")";
				} else {
					wherecondith = wherecondith + " and  MONTH in (" + ibean.getMonth2() + ")";
				}
			}

			if (!convertNullString(ibean.getSector()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SECTOR_ID ='" + ibean.getSector() + "'";
				} else {
					wherecondith = wherecondith + " and  SECTOR_ID ='" + ibean.getSector() + "'";
				}
			}

			if (!convertNullString(ibean.getVoyage()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where Voyage_ID ='" + ibean.getVoyage() + "'";
				} else {
					wherecondith = wherecondith + " and  Voyage_ID ='" + ibean.getVoyage() + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_FEET_AVAIL + wherecondith
					+ " Group by SECTOR_ID,Year,Month order by MONTH");
			int i = 0;
			double avg = 0.0;
			for (Map row : rows) {

				avg = avg + Double.parseDouble(String.valueOf(row.get("LOADED"))) * 100
						/ Double.parseDouble(String.valueOf(row.get("VESSEL_CAPACITY")));
				i++;
			}

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setLabel(String.valueOf(row.get("monthname")) + "-" + String.valueOf(row.get("Year")));
				bean.setAvgValue(Math.floor(Double.parseDouble(String.valueOf(row.get("LOADED"))) * 100
						/ Double.parseDouble(String.valueOf(row.get("VESSEL_CAPACITY")))));
				bean.setActualutili(Math.floor(avg));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getCapacityAvail(SalesReportBean ibean) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		int type=0;
		try {

			String wherecondith = "";
			if (!convertNullString(ibean.getYear()).isEmpty()) {
				type=1;
				if (wherecondith.isEmpty()) {
					wherecondith = " where SAILING_YEAR='" + ibean.getYear() + "'";
				} else {
					wherecondith = wherecondith + " and  SAILING_YEAR='" + ibean.getYear() + "'";
				}
			}

			if (!convertNullString(ibean.getMonth1()).isEmpty() && !convertNullString(ibean.getMonth2()).isEmpty()) {
				type=2;
				if (wherecondith.isEmpty()) {
					wherecondith = " where SAILING_MONTH in ('" + ibean.getMonth1() + "','" + ibean.getMonth2() + "')";
				} else {
					wherecondith = wherecondith + " and  SAILING_MONTH in ('" + ibean.getMonth1() + "','" + ibean.getMonth2() + "')";
				}
			} else if (!convertNullString(ibean.getMonth1()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SAILING_MONTH in ('" + ibean.getMonth1() + "')";
				} else {
					wherecondith = wherecondith + " and  SAILING_MONTH in ('" + ibean.getMonth1() + "')";
				}
			} else if (!convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SAILING_MONTH in ('" + ibean.getMonth2() + "')";
				} else {
					wherecondith = wherecondith + " and  SAILING_MONTH in ('" + ibean.getMonth2() + "')";
				}
			}

			if (!convertNullString(ibean.getVessel()).isEmpty()) {
				type=4;
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID  ='" + ibean.getVessel() + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID ='" + ibean.getVessel() + "'";
				}
			}
			if (!convertNullString(ibean.getSector()).isEmpty()) {
				type=3;
				if (wherecondith.isEmpty()) {
					wherecondith = " where SECTOR_ID ='" + ibean.getSector() + "'";
				} else {
					wherecondith = wherecondith + " and  SECTOR_ID ='" + ibean.getSector() + "'";
				}
			}

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_CAPACITY_AVAIL + wherecondith
					+ " group by VESSEL_ID,SECTOR_ID,VESSEL_CAPACITY,SAILING_YEAR,SAILING_MONTH");
			int i = 0;
			double avg = 0.0;
			for (Map row : rows) {

				avg = avg + Double.parseDouble(String.valueOf(row.get("LOADED"))) * 100
						/ Double.parseDouble(String.valueOf(row.get("VESSEL_CAPACITY")));
				i++;
			}

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setVessel(String.valueOf(row.get("VESSEL_ID")));
				bean.setSector(String.valueOf(row.get("SECTOR_ID")));
				bean.setLabel(String.valueOf(row.get("monthname")) + "-" + String.valueOf(row.get("Year")));
				bean.setAvgValue(Math.floor(Double.parseDouble(String.valueOf(row.get("LOADED"))) * 100
						/ Double.parseDouble(String.valueOf(row.get("VESSEL_CAPACITY")))));
				bean.setActualutili(Math.floor(avg));
				bean.setTypeID(type);
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getLadenAvail(SalesReportBean ibean) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(ibean.getYear()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where CREATEDYEAR='" + ibean.getYear() + "'";
				} else {
					wherecondith = wherecondith + " and  CREATEDYEAR='" + ibean.getYear() + "'";
				}
			}

			if (!convertNullString(ibean.getMonth1()).isEmpty() && !convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where CREATEDMONTH in ('" + ibean.getMonth1() + "','" + ibean.getMonth2() + "')";
				} else {
					wherecondith = wherecondith + " and  CREATEDMONTH in ('" + ibean.getMonth1() + "','" + ibean.getMonth2() + "')";
				}
			} else if (!convertNullString(ibean.getMonth1()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where CREATEDMONTH in ('" + ibean.getMonth1() + "')";
				} else {
					wherecondith = wherecondith + " and  MONTH in ('" + ibean.getMonth1() + "')";
				}
			} else if (!convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where CREATEDMONTH in ('" + ibean.getMonth2() + "')";
				} else {
					wherecondith = wherecondith + " and  CREATEDMONTH in ('" + ibean.getMonth2() + "')";
				}
			}

			if (!convertNullString(ibean.getSector()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SECTOR_ID ='" + ibean.getSector() + "'";
				} else {
					wherecondith = wherecondith + " and  SECTOR_ID ='" + ibean.getSector() + "'";
				}
			}

			if (!convertNullString(ibean.getVessel()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID  ='" + ibean.getVessel() + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID ='" + ibean.getVessel() + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_LADEN_AVAIL + wherecondith + " group by CREATEDYEAR,CREATEDMONTH");
			int i = 0;
			double avg = 0.0;
			for (Map row : rows) {

				avg = avg + Double.parseDouble(String.valueOf(row.get("THROUGHPUT_TEUS")));
				i++;
			}

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setLabel(String.valueOf(row.get("monthname")) + "-" + String.valueOf(row.get("CREATEDYEAR")));
				bean.setAvgValue(Math.floor(Double.parseDouble(String.valueOf(row.get("THROUGHPUT_TEUS")))));
				bean.setActualutili(Math.floor(avg));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SalesReportBean> getCostPerTeusMilaha(SalesReportBean ibean) {
		List<SalesReportBean> list = new ArrayList<SalesReportBean>();
		try {

			String wherecondith = "";

			if (!convertNullString(ibean.getYear()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where Year='" + ibean.getYear() + "'";
				} else {
					wherecondith = wherecondith + " and  Year='" + ibean.getYear() + "'";
				}
			}

			if (!convertNullString(ibean.getMonth1()).isEmpty() && !convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH in (" + ibean.getMonth1() + "," + ibean.getMonth2() + ")";
				} else {
					wherecondith = wherecondith + " and  MONTH in (" + ibean.getMonth1() + "," + ibean.getMonth2() + ")";
				}
			} else if (!convertNullString(ibean.getMonth1()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH in (" + ibean.getMonth1() + ")";
				} else {
					wherecondith = wherecondith + " and  MONTH in (" + ibean.getMonth1() + ")";
				}
			} else if (!convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where MONTH in (" + ibean.getMonth2() + ")";
				} else {
					wherecondith = wherecondith + " and  MONTH in (" + ibean.getMonth2() + ")";
				}
			}

			if (!convertNullString(ibean.getSector()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SECTOR_ID ='" + ibean.getSector() + "'";
				} else {
					wherecondith = wherecondith + " and  SECTOR_ID ='" + ibean.getSector() + "'";
				}
			}

			if (!convertNullString(ibean.getVessel()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID  ='" + ibean.getVessel() + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID ='" + ibean.getVessel() + "'";
				}
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesReportQueryUtil.GET_COST_PER_TEUS + wherecondith
					+ " Group by Year,Month order by MONTH");
			int i = 0;
			double avg = 0.0;
			for (Map row : rows) {

				avg = avg + Double.parseDouble(String.valueOf(row.get("INCOME"))) / Double.parseDouble(String.valueOf(row.get("NO_OF_TEUS")));
				i++;
			}

			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setLabel(String.valueOf(row.get("monthname")) + "-" + String.valueOf(row.get("Year")));
				bean.setAvgValue(Math.floor(Double.parseDouble(String.valueOf(row.get("INCOME")))
						/ Double.parseDouble(String.valueOf(row.get("NO_OF_TEUS")))));
				bean.setActualutili(Math.floor(avg));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}