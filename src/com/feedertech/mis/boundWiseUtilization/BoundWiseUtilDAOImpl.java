package com.feedertech.mis.boundWiseUtilization;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BoundWiseUtilDAOImpl implements BoundWiseUtilDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<Map<String, Object>> getEastList(BoundWiseUtilBean bean,String secSplit) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> EastList = new ArrayList<>();		
		try {
			
		String query = " set datestyle to DMY";
		jdbcTemplate.execute(query);
		
		String queryForEastBound = "select tvoyage,voyage,vessel,m.mlo_name as slotcode,compYear,compmonth,compweek,sector,teusalloc,weightalloc,"
					+ " SUBSTRING(aejea,0,POSITION('~' in aejea)) ::numeric aejea,SUBSTRING(aejea,POSITION('~' in aejea)+1)::numeric  aejeawgt,"
					+ " SUBSTRING(aekhl,0,POSITION('~' in aekhl)) ::numeric aekhl,SUBSTRING(aekhl,POSITION('~' in aekhl)+1)::numeric  aekhlwgt,"
					+ " SUBSTRING(omsoh,0,POSITION('~' in omsoh)) ::numeric omsoh,SUBSTRING(omsoh,POSITION('~' in omsoh)+1)::numeric  omsohwgt "
					+ " from fn_vsl_utilization_eb_direction('" + bean.getFromDate() + "', '" + bean.getToDate() + "', '" + secSplit + "') "
					+ " left join mlo_master m on slotcode = m.mlo_code  order by sector,voyage asc";
			
			 EastList = jdbcTemplate.queryForList(queryForEastBound);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return EastList;
	}

	@Override
	public List<Map<String, Object>> getWestList(BoundWiseUtilBean bean,String secSplit) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> WestList = new ArrayList<>();		
		try {
			
		String query = " set datestyle to DMY";
		jdbcTemplate.execute(query);
		
		String queryForWestBound = "select tvoyage,voyage,vessel,m.mlo_name as slotcode,compYear,compmonth,compweek,sector,teusalloc,weightalloc,"
				+ " SUBSTRING(inhza,0,POSITION('~' in inhza)) ::numeric inhza,SUBSTRING(inhza,POSITION('~' in inhza)+1)::numeric  inhzawgt,"
				+ " SUBSTRING(inmun,0,POSITION('~' in inmun)) ::numeric inmun,SUBSTRING(inmun,POSITION('~' in inmun)+1)::numeric  inmunwgt,"
				+ " SUBSTRING(innsa,0,POSITION('~' in innsa)) ::numeric innsa,SUBSTRING(innsa,POSITION('~' in innsa)+1)::numeric  innsawgt "
				+ " from fn_vsl_utilization_wb_direction('" + bean.getFromDate() + "', '" + bean.getToDate() + "', '" + secSplit + "') "
				+ " left join mlo_master m on slotcode = m.mlo_code order by sector,voyage asc";
			
		WestList = jdbcTemplate.queryForList(queryForWestBound);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return WestList;
	}

	@Override
	public List<Map<String, Object>> getEastAvgList(BoundWiseUtilBean bean, String secSplit) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> EastAvgList = new ArrayList<>();		
		try {
			
		String query = " set datestyle to DMY";
		jdbcTemplate.execute(query);
		
		String queryForEastBoundAVG = "Select sector,voyage,compmonth,compweek,sum(teusalloc) as totalTues,sum(weightalloc) as totalWeight,"
				+ " SUM(SUBSTRING(aejea,0,POSITION('~' in aejea)) ::numeric) teusJEA,SUM(SUBSTRING(aejea,POSITION('~' in aejea)+1)::numeric)  wgtJEA,"
				+ " SUM(SUBSTRING(aekhl,0,POSITION('~' in aekhl)) ::numeric) teusKHL,SUM(SUBSTRING(aekhl,POSITION('~' in aekhl)+1)::numeric)  wgtKHL,"
				+ " SUM(SUBSTRING(omsoh,0,POSITION('~' in omsoh)) ::numeric) teusSOH,SUM(SUBSTRING(omsoh,POSITION('~' in omsoh)+1)::numeric)  wgtSOH "
				+ " from fn_vsl_utilization_eb_direction('" + bean.getFromDate() + "', '" + bean.getToDate() + "', '" + secSplit + "') "
				+ "  group by voyage,compmonth,compweek,sector  order by sector,compweek asc ";
			
		EastAvgList = jdbcTemplate.queryForList(queryForEastBoundAVG);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return EastAvgList;
	}

	@Override
	public List<Map<String, Object>> getWestAvgList(BoundWiseUtilBean bean, String secSplit) {
		// TODO Auto-generated method stub
		List<Map<String, Object>> WestAvgList = new ArrayList<>();		
		try {
			
		String query = " set datestyle to DMY";
		jdbcTemplate.execute(query);
		
		String queryForWestBoundAVG = " Select sector,voyage,compmonth,compweek,sum(teusalloc) as totalTues,sum(weightalloc) as totalWeight,"
				+ " SUM(SUBSTRING(inhza,0,POSITION('~' in inhza)) ::numeric) teusHZA,SUM(SUBSTRING(inhza,POSITION('~' in inhza)+1)::numeric)  wgtHZA,"
				+ " SUM(SUBSTRING(inmun,0,POSITION('~' in inmun)) ::numeric) teusMUN,SUM(SUBSTRING(inmun,POSITION('~' in inmun)+1)::numeric)  wgtMUN,"
				+ " SUM(SUBSTRING(innsa,0,POSITION('~' in innsa)) ::numeric) teusNSA,SUM(SUBSTRING(innsa,POSITION('~' in innsa)+1)::numeric)  wgtNSA  "
				+ " from fn_vsl_utilization_wb_direction('" + bean.getFromDate() + "', '" + bean.getToDate() + "', '" + secSplit
				+ "') group by voyage,compmonth,compweek,sector  order by  sector,compweek asc ";
			
		WestAvgList = jdbcTemplate.queryForList(queryForWestBoundAVG);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return WestAvgList;
	}

	
	
}
