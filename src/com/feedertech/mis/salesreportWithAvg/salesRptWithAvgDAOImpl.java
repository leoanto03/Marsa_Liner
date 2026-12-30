package com.feedertech.mis.salesreportWithAvg;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class salesRptWithAvgDAOImpl implements salesRptWithAvgDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<SelectivityBean> getVoyageService(String service) {
		// TODO Auto-generated method stub
		List<SelectivityBean> tempList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String Query = "";
		try {
			
			if(userId.equals("E753") || userId.equals("E754") || userId.equals("E685")) {
				Query ="  SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr ,vm.vessel_name as vesselname  "
						+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id "
						+ " where sm.sector_active ='Y' AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
						+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA', 'MYPKG')) "
						+ " or from_port_id in (select port_code from port_master "
						+ " where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) "
						+ " or to_port_id in (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN'))  "
						+ " or (voy.vessel_id = 'NWIN') or "
						+ " (sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','ADHOC','COSMOS','SMX','FAM','FAD','FMS','FAS'))  "
						+ " or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' ) and sector_id in ("+service+") ORDER BY voyage_id " ;
			}else {
			 	Query = "select voyage_id as id, voyage_id as text from voyage where sector_id in ("+service+") order by voyage_id asc";
			}
			
				tempList = jdbcTemplate.query(Query,new BeanPropertyRowMapper<>(SelectivityBean.class));
			
		} catch(Exception e) {
			e.printStackTrace();	
		}
		return tempList;
	}

	@Override
	public List<SelectivityBean> getService() {
		// TODO Auto-generated method stub
		List<SelectivityBean> tempList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String Query = "";
		try {
			
			if(userId.equals("E753") || userId.equals("E754") || userId.equals("E685")) {
				
			 Query = " select sector_code as id, sector_code ||'-'|| sector_name  as text from sector_master where sector_active ='Y' and sector_code in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','ADHOC','COSMOS','SMX','FAM','FAD','FMS','FAS') order by sector_code asc";
			
			} else {
				
			 Query = " select sector_code as id, sector_code ||'-'|| sector_name  as text from sector_master where sector_active ='Y' order by sector_code asc";

			}
			
			tempList = jdbcTemplate.query(Query,new BeanPropertyRowMapper<>(SelectivityBean.class));
			
		} catch(Exception e) {
			e.printStackTrace();	
		}
		return tempList;
	}

	@Override
	public List<SelectivityBean> getVoyage() {
		// TODO Auto-generated method stub
		List<SelectivityBean> tempList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String Query = "";
		try {
			
			if(userId.equals("E753") || userId.equals("E754") || userId.equals("E685")) {
				Query ="  SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr ,vm.vessel_name as vesselname  "
						+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id "
						+ " where sm.sector_active ='Y' AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
						+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA', 'MYPKG')) "
						+ " or from_port_id in (select port_code from port_master "
						+ " where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) "
						+ " or to_port_id in (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN'))  "
						+ " or (voy.vessel_id = 'NWIN') or "
						+ " (sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','ADHOC','COSMOS','SMX','FAM','FAD','FMS','FAS'))  "
						+ " or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id " ;
			} else {
				Query = "select voyage_id as id, voyage_id as text from voyage order by voyage_id asc";
			}
			
			 tempList = jdbcTemplate.query(Query,new BeanPropertyRowMapper<>(SelectivityBean.class));
			
		} catch(Exception e) {
			e.printStackTrace();	
		}
		return tempList;
	}

	@Override
	public List<Map<String, Object>> excessExport(String service, String voyage, String slot, String subslot, String fromDate, String toDate) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rowlist = null;
		String Wherecond = "", Query1 = "";
		String [] voylist = voyage.replace("'","").split(",");
		try {
			
			if(fromDate != null && !fromDate.isEmpty() && toDate != null && !toDate.isEmpty()) {
				Wherecond += " and TO_DATE(sailing_dt, 'DD-MON-YYYY') BETWEEN TO_DATE('"+fromDate+"', 'DD-MM-YYYY') AND TO_DATE('"+toDate+"', 'DD-MM-YYYY') ";
			}else if(fromDate != null && !fromDate.isEmpty()) {
				Wherecond += " and TO_DATE(sailing_dt, 'DD-MON-YYYY') >= TO_DATE('"+fromDate+"', 'DD-MM-YYYY') ";
			}else if(toDate != null && !toDate.isEmpty()) {
				Wherecond += " and TO_DATE(sailing_dt, 'DD-MON-YYYY') <= TO_DATE('"+toDate+"', 'DD-MM-YYYY') ";
			} else {
				
			}
			
			if(slot != null && !slot.isEmpty()) {
				Wherecond += " and SLOP_CODE in (get_customer_short_name('"+slot+"')) ";
			}
			
			if(subslot != null && !subslot.isEmpty()) {
				Wherecond += " and subslot in (get_customer_short_name('"+subslot+"')) ";
			}
			
			String Query = "SELECT * FROM crosstab( "
					+ " $$  "
					+ " SELECT pol||'~'|| pod as port, category, value  "
					+ " FROM ( "
					+ " SELECT DISTINCT get_port_iso(pol) pol, get_port_iso(pod) pod, voyage_id || '_' || 'TEUS' AS category, (round(SUM(total_teus)))::TEXT AS value "
					+ " FROM vw_sales_rpt_new_feeder  "
					+ " WHERE  voyage_id in ("+voyage+") "
					+ Wherecond	+ " GROUP BY get_port_iso(pol), get_port_iso(pod), voyage_id "
					+ " UNION ALL "
					+ " SELECT DISTINCT get_port_iso(pol) pol, get_port_iso(pod) pod, voyage_id || '_' || 'WEIGHT' AS category, (round(SUM(weight)))::TEXT AS value "
					+ " FROM vw_sales_rpt_new_feeder  "
					+ " WHERE  voyage_id in ("+voyage+") "
					+ Wherecond + " GROUP BY get_port_iso(pol), get_port_iso(pod), voyage_id "
					+ " ) AS temp  "
					+ " ORDER BY pol, pod,category "
					+ " $$, "
					+ " $$  "
					+ " SELECT DISTINCT voyage || '_' || category  "
					+ " FROM ( "
					+ " SELECT voyage_id voyage, 'TEUS' AS category FROM vw_sales_rpt_new_feeder WHERE voyage_id IN ("+voyage+") "
					+ " UNION ALL "
					+ " SELECT voyage_id voyage, 'WEIGHT' AS category FROM vw_sales_rpt_new_feeder WHERE voyage_id IN ("+voyage+") "
					+ " ) AS voyage_categories "
					+ " $$ "
					+ ") AS ct ( "
					+ "    port TEXT,";
			
			for(int i=0;i<voylist.length;i++) {
				
				if(Query1.isEmpty()) {
				Query1 += voylist[i].replace("-", "_").replace(" ", "_")+"_TEUS TEXT , "+voylist[i].replace("-", "_").replace(" ", "_")+"_WEIGHT TEXT ";
				} else {
					Query1 += ", "+voylist[i].replace("-", "_").replace(" ", "_")+"_TEUS TEXT , "+voylist[i].replace("-", "_").replace(" ", "_")+"_WEIGHT TEXT ";
				}
			}
			
			Query = Query + Query1 + ");" ;
			System.out.println(Query);			
			
			rowlist = jdbcTemplate.queryForList(Query);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rowlist;
	}

	@Override
	public List<Map<String, Object>> getVesselAllocation(String service, String voyage,String slot) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rowlist = null;
		try {
			
			String Query = "with a as ( "
					+ "select vessel_id, sector_id from voyage where voyage_id in ("+voyage+") "
					+ ") "
					+ ", b as ( "
					+ "select sector_code sector,vessel_code vessel,coalesce(teus,0) teus,coalesce(weight,0) weight from vessel_service_master vsm left join service_allocation sa on sa.service_id = vsm.service_id and mlo_code = '"+slot+"' "
					+ ") "
					+ "select b.* from b inner join a on b.vessel = a.vessel_id and a.sector_id = b.sector ";
					
			rowlist = jdbcTemplate.queryForList(Query);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return rowlist;
	}

	@Override
	public String getShortName(String slot) {
		// TODO Auto-generated method stub
		String temp = "";
		try {
			temp = jdbcTemplate.queryForObject(salesRptWithAvgQueryUtil.getshortName, new Object [] {slot},String.class);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return temp;
	}

	@Override
	public String getSectorRotation(String service) {
		// TODO Auto-generated method stub
		String temp = "";
		try {
			
			String Query = "select string_agg(distinct port_desc,' ~ ') ports from sector_port sp join port_master pm on pm.port_code = sp.port_id where sector_id in ("+service+")";
			
			temp = jdbcTemplate.queryForObject(Query,String.class);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return temp;
	}
	
	

}
