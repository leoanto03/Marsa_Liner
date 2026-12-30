package com.feedertech.operations.report.bunkerperconsump;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;

@Repository
public class BunkerPerVsConsumDAOImpl implements BunkerPerVsConsumDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerPerVsConsumDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public BunkerPerVsConsumResultBean getvessel() {
		BunkerPerVsConsumResultBean resultBean = new BunkerPerVsConsumResultBean();
		List<BunkerPerVsConsumBean> vesselList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vesselList = jdbcTemplate.query(BunkerPerVsConsumQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(
					BunkerPerVsConsumBean.class));
			resultBean.setlBunkerPerVsConsumBean(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in getvessel", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public List<BunkerPerVsConsumBean> getBunkerConsumption(String month, String year, String vessel, String voyage,String fuelType) {
		List<BunkerPerVsConsumBean> list = new ArrayList<>();
		try {
			String wherecondith = "where not null_or_empty(voyage)  ";
			if (!convertNullString(year).isEmpty()) {

				wherecondith = wherecondith + " and to_char(commencedate,'YYYY')='" + year+"'";

			}
			if (!convertNullString(voyage).isEmpty()) {

				wherecondith = wherecondith + " and voyage ='" + voyage + "'";

			}

			if (!convertNullString(month).isEmpty()) {

				wherecondith = wherecondith + " and to_char(commencedate,'MM')='" + month+"'";

			}

			if (!convertNullString(vessel).isEmpty()) {

				wherecondith = wherecondith + " and split_part(voyage,'-',1)='" + vessel + "'";

			}
			
			wherecondith =wherecondith + " and case when 'VLSFO'::text='"+fuelType+"' then  (coalesce(trunc(fovls_consumption::numeric,2),0) > 1 or coalesce(trunc(fovls_bunker_consumption_cost::numeric,2),0) > 0) "
					+ " when 'FO'::text='"+fuelType+"' then  (coalesce(trunc(fo_consumption::numeric,2),0) > 1 or coalesce(trunc(fo_bunker_consumption_cost::numeric,2),0) > 0) "
				    + "  when 'GO'::text='"+fuelType+"' then  (coalesce(trunc(go_consumption::numeric,2),0) > 1 or coalesce(trunc(go_bunker_consumption_cost::numeric,2),0) > 0) "
				    + "  when 'LSMGO'::text='"+fuelType+"' then  (coalesce(trunc(lsmgo_consumption::numeric,2),1) > 0 or coalesce(trunc(gols_bunker_consumption_cost::numeric,2),0) > 0) end ";
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerPerVsConsumQueryUtil.GET_BUNKER_CONSUMPTION  + wherecondith
					+ " order by to_char(commencedate,'MM')::int ");

			System.out.println("Bunker Consumption graph :"+ BunkerPerVsConsumQueryUtil.GET_BUNKER_CONSUMPTION  + wherecondith + " order by to_char(commencedate,'MM')::int ");
			for (Map row : rows) {

				BunkerPerVsConsumBean bean = new BunkerPerVsConsumBean();
				bean.setSeries(String.valueOf(row.get("month")) + "-" + String.valueOf(row.get("voyage")));
				bean.setLabel(String.valueOf(row.get("month")) + "-" + String.valueOf(row.get("voyage")));
				
				if("VLSFO".equalsIgnoreCase(fuelType)) {
				bean.setCost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("fovlscost")))));
				bean.setQuantity(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("fovlsqty")))));
				}
				else if ("FO".equalsIgnoreCase(fuelType)   ) {
					bean.setCost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("focost")))));
					bean.setQuantity(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("foqty")))));
				}
				else if ("GO".equalsIgnoreCase(fuelType) ) {
					bean.setCost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("gocost")))));
					bean.setQuantity(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("goqty")))));
				}
				else if ("LSMGO".equalsIgnoreCase(fuelType) ) {
					bean.setCost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("govlscost")))));
					bean.setQuantity(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("lsmgosqty")))));
				}
				list.add(bean);
			}
			
			try {
				auditLogDao.auditLogForInsertList("", "F0345", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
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

}