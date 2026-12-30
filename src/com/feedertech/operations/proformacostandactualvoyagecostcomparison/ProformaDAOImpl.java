package com.feedertech.operations.proformacostandactualvoyagecostcomparison;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProformaDAOImpl implements ProformaDAO {

	@Autowired
	DataSource dataSource;

	@Override
	public List<ProformaBean> searchportDtl(ProformaBean bean) throws Exception {
		List<ProformaBean> searchList = new ArrayList<>();

		String whereCond = "";
		String fromDt = "";
		String toDt = "";

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			fromDt = bean.getFromDate();
			toDt = bean.getToDate();

			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				whereCond = whereCond + " vd.completiondate::date>=to_date('" + bean.getFromDate() + "','dd/mm/yyyy hh24:mi') ";
			}

			if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				whereCond = whereCond + " and vd.completiondate::date<=to_date('" + bean.getToDate() + "', 'dd/mm/yyyy hh24:mi') ";
			}

			whereCond = whereCond + "order by vd.completiondate";

			System.out.println("ADDED LOG : " + ProformaQueryUtil.list + whereCond);

			searchList = jdbcTemplate.query(ProformaQueryUtil.list + whereCond + "", new BeanPropertyRowMapper<>(ProformaBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return searchList;
	}

}
