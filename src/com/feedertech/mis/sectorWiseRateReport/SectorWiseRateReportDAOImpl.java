package com.feedertech.mis.sectorWiseRateReport;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SectorWiseRateReportDAOImpl implements SectorWiseRateReportDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<Map<String, Object>> generateExcel(SectorWiseRateReportBean objBean) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> resultList = null;
		String[] poll = null;
		String[] podd = null;
		String sector="", vessel="", voyage="", pol="", pod="", mlo="", fromdt="", todt="";
		try {
			
			if (objBean.getSector() != null && !objBean.getSector().isEmpty()) {
				sector = objBean.getSector();
			}
			
			if (objBean.getVesselId() != null && !objBean.getVesselId().isEmpty()) {
				vessel = objBean.getVesselId();
			}
			
			if (objBean.getVoyageNo() != null && !objBean.getVoyageNo().isEmpty()) {
				voyage = objBean.getVoyageNo();
			}
			
			if (objBean.getPol() != null && !objBean.getPol().isEmpty()) {
				poll = objBean.getPol().split("-");
				pol = poll[1]; 
			}
			
			if (objBean.getPod() != null && !objBean.getPod().isEmpty()) {
				podd = objBean.getPod().split("-");
				pod = podd[1];
			}
			
			if (objBean.getMlo() != null && !objBean.getMlo().isEmpty()) {
				mlo = objBean.getMlo();
			}
			
			if (objBean.getFromDate() != null && !objBean.getFromDate().isEmpty()) {
				fromdt = objBean.getFromDate();
			}
			
			if (objBean.getToDate() != null && !objBean.getToDate().isEmpty()) {
				todt = objBean.getToDate();
			}
			
			String Query = "select mloshortname, sector,string_agg(distinct split_part(voyage_id, '-', 1),',') vessel,string_agg(distinct voyage_id,',') voyage, pol, pod, ratem20 m20, "
					+ " rated20 d20, bafd20, bafm20, rater20 r20, valid_from validfrom,valid_till validtill "
					+ " from fn_quatity_rate_report_voy('" + sector + "','" + vessel + "','" + voyage + "','" + pol + "','" + pod + "','" + mlo + "','" + fromdt + "','" + todt + "') "
					+ " group by mloshortname, sector,pol, pod, ratem20, rated20, bafd20, bafm20, rater20, valid_from,valid_till"
					+ " order by mloshortname, pol, pod, valid_from, valid_till ";
			
			System.out.println(Query);
			
			resultList = jdbcTemplate.queryForList(Query);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultList;
	}

}
