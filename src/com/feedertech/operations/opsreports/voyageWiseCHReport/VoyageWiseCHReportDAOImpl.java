package com.feedertech.operations.opsreports.voyageWiseCHReport;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class VoyageWiseCHReportDAOImpl implements VoyageWiseCHReportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<VoyageWiseCHReportBean> excelexport(String fromDate, String toDate, String service) {
		// TODO Auto-generated method stub
		List<VoyageWiseCHReportBean> listBean = new ArrayList<>();
		String whereCond = "";
		try {

			if (service != null && !service.isEmpty()) {
				whereCond += " v.sector_id in(" + service + ") ";
			}

			if (fromDate != null && !fromDate.isEmpty()) {

				if (whereCond.isEmpty()) {
					whereCond += " voy_commence_dt::date>=to_date('" + fromDate + "','dd/mm/yyyy') ";
				} else {
					whereCond += " and voy_commence_dt::date>=to_date('" + fromDate + "','dd/mm/yyyy') ";
				}

			}

			if (toDate != null && !toDate.isEmpty()) {
				whereCond += " and voy_commence_dt::date<=to_date('" + toDate + "','dd/mm/yyyy') ";
			}

			String listQuery = "SELECT  v.vessel_id vessel, fc.voyage_id voyage,v.sector_id sector, to_char(voy_commence_dt::timestamp,'dd/mm/yyyy hh24:mi') voyagecomdt,"
					+ " to_char(voy_completion_dt::timestamp,'dd/mm/yyyy hh24:mi') voyagecopdt, charter_hire_amount charterperday, to_char(voy_from_dt,'dd/MM/yyyy HH24:mi') fromdt,"
					+ " to_char(voy_to_dt,'dd/MM/yyyy HH24:mi') todt, days rvcharterdays, fullcharter_hire_amt totalcharter,"
					+ " coalesce((date_part('epoch'::text, vd.completiondate-vd.commencedate ) / 86400::double precision)::numeric(18,2),0) as rvdays "
					+ " FROM  voyage v "
					+ " join fn_chrtrhire_cost_split_Ch_Jv(v.voyage_id) fc on v.voyage_id=fc.voyage_id "
					+ " left join voyage_details vd on vd.voyage=fc.voyage_id " + " where " + whereCond
					+ " order by v.vessel_id ,voy_commence_dt";

			System.out.println(listQuery);

			listBean = jdbcTemplate.query(listQuery, new BeanPropertyRowMapper<>(VoyageWiseCHReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return listBean;
	}

}
