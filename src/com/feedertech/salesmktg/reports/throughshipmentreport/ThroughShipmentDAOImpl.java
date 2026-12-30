package com.feedertech.salesmktg.reports.throughshipmentreport;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.salesmktg.reports.loadingavgreport.AverageRevBean;
import com.feedertech.salesmktg.reports.loadingavgreport.LoadingAvgReportQueryUtill;

@Repository
public class ThroughShipmentDAOImpl implements ThroughShipmentDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<ThroughShipmentBean> getDetailsExcel(ThroughShipmentBean bean) {
		List<ThroughShipmentBean> rbean = new ArrayList<>();
		String query = "";
		try {
			query = ThroughShipmentQueryUtil.queryForExcel;

			if (!checkNullValue(bean.getVoyage()).isEmpty()) {
				query = query + " and (ls.voyage_id in ('" + bean.getVoyage().replace(",", "','")+ "') "
						+ "or ls1.voyage_id in ('" + bean.getVoyage().replace(",", "','")+ "')) ";
			}
			if (!checkNullValue(bean.getSector()).isEmpty()) {
				query = query + " and v.sector_id in ('" + bean.getSector().replace(",", "','")+ "')";
			}

			if (!checkNullValue(bean.getPol()).isEmpty()) {
				query = query + " and ls.pol in ('" + bean.getPol().replace(",", "','")+ "')";
			}

			if (!checkNullValue(bean.getFpod()).isEmpty()) {
				query = query + " and ls.fpod in ('" + bean.getFpod().replace(",", "','")
						+ "')";
			}

			if (!checkNullValue(bean.getValidFrom()).isEmpty()) {
				query = query + " and ls.sailing_dt::date >= " + " to_date('"+ bean.getValidFrom() + "','dd/mm/yyyy')";
			}

			if (!checkNullValue(bean.getValidTo()).isEmpty()) {
				query = query + " and ls.sailing_dt::date <= " + " to_date('"+ bean.getValidTo() + "','dd/mm/yyyy')";

			}
			
			if (!checkNullValue(bean.getMlo()).isEmpty()) {
				query = query + " and ls.mlo in ('" + bean.getMlo()+ "')";
			}

			query = query + " ),loadandquot as ("
					+ " select ld.*,qpp.terms_of_shipment termsofshipment, d20 as twenty, d40 as forty "
					+ " from loaddata ld join quotation_port_pair qpp on qpp.quotation_no = ld.quotation_no "
					+ " and qpp.pol = ld.pol and case when null_or_empty(qpp.pot) = false then qpp.pot = ld.firstlegpod else qpp.pod = ld.fpod end "
					+ " join trans_quot_container_charges tqcc on qpp.quotation_no = tqcc.quotation_no"
					+ "  where qpp.quotation_no in (select distinct quotation_no from loaddata) and surcharge_id = 'SC0001')"
					+ " select sailingdt,loadingno,firstlegloadingno,quotation_no quotationno, mlo_short_name mloshortname, pol, fpod, twenty, forty, termsofshipment,total20,total40,  "
					+ " totalweight, firstlegsec, firstlegves, firstlegvoy, firstlegpol, firstlegpod,schstartdate,tsport,schenddate,  secondlegsec, "
					+ " secondlegves, secondlegvoy, secondlegpol,secondlegschstartdate, secondlegpod,secondlegschenddate  from loadandquot ";

			System.out.println(query);
			rbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ThroughShipmentBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

}
