package com.feedertech.commercial.vesselcharteringdetail;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class VesselcharteringdetailDAOImpl  implements VesselcharteringdetailDAO  {

	 @Autowired 
	 JdbcTemplate jdbcTemplate;  
	 
	@Override
	public VesselcharteringdetailBean add(VesselcharteringdetailBean detailtab) {
		// TODO Auto-generated method stub 
		
		
		VesselcharteringdetailBean bean = new VesselcharteringdetailBean();
		String spdId = "";
		try {
			List<VesselcharteringdetailBean> alDetailList = detailtab.getDetailtab();
			
			jdbcTemplate.update(VesselcharteringdetailQueryUtil.addhdr, detailtab.getVesselCode());
			for (VesselcharteringdetailBean objdf : alDetailList) {

					jdbcTemplate.update(VesselcharteringdetailQueryUtil.adddetils, detailtab.getVesselCode(), objdf.getFromdate(), objdf.getTodate(), objdf.getCharterty());
					bean.setSuccess(true);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	@Override
	public VesselcharteringdetailBean getTenderList() {
		// TODO Auto-generated method stub  
		VesselcharteringdetailBean bean = new VesselcharteringdetailBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			bean.setDetailtab(jdbcTemplate.query(VesselcharteringdetailQueryUtil.GETVESSELCHARTERINGLIST, new BeanPropertyRowMapper<>(VesselcharteringdetailBean.class)));
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			e.printStackTrace();
			bean.setSuccess(false);
		}
		
		return bean;
	}

	@Override
	public VesselcharteringdetailBean edit(String charterid) {  
		// TODO Auto-generated method stub  
		VesselcharteringdetailBean  objBean = new VesselcharteringdetailBean();
		VesselcharteringdetailBean  bean = new VesselcharteringdetailBean();
		List<VesselcharteringdetailBean > detailtab= new ArrayList<>();  
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselcharteringdetailQueryUtil.EDIT, new Object[] {charterid});
			for (Map<String, Object> row : rows) {
				bean = new VesselcharteringdetailBean();
				bean.setVesselCode((String) row.get("vesselCode"));
				bean.setFromdate((String) row.get("fromdate"));
				bean.setTodate((String) row.get("todate"));
				bean.setCharterty((String) row.get("charterty"));
				detailtab.add(bean);
			}
			objBean.setSuccess(true);
			objBean.setDetailtab(detailtab);

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return objBean;
	}

	@Override
	public VesselcharteringdetailBean update(VesselcharteringdetailBean detailtab) {
		// TODO Auto-generated method stub 
		VesselcharteringdetailBean bean = new VesselcharteringdetailBean();
		String getvesselcode = "";

		try {

			getvesselcode = detailtab.getVesselCode();
			jdbcTemplate.update(VesselcharteringdetailQueryUtil.deletel, getvesselcode);
			List<VesselcharteringdetailBean> alDetailList = detailtab.getDetailtab();
			for (VesselcharteringdetailBean objdf : alDetailList) {

				jdbcTemplate.update(VesselcharteringdetailQueryUtil.adddetils, detailtab.getVesselCode(), objdf.getFromdate(), objdf.getTodate(), objdf.getCharterty());
				bean.setSuccess(true);
			
		}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);

		}
		
		return bean;                                                   
	}

	@Override
	public boolean delete(String vesselCode) {
		// TODO Auto-generated method stub  
		boolean isdeleted = false;
		
		try {
			jdbcTemplate.update(VesselcharteringdetailQueryUtil.deletel, vesselCode);
			jdbcTemplate.update(VesselcharteringdetailQueryUtil.deletedr, vesselCode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return false;
	}

}
