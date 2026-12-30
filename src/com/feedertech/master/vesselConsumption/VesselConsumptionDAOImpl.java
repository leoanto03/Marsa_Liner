package com.feedertech.master.vesselConsumption;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class VesselConsumptionDAOImpl implements VesselConsumptionDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

//	@Autowired
//	DataSource dataSource;

	@Override
	public VesselConsumptionBean add(VesselConsumptionBean databank) {
		VesselConsumptionBean bean = new VesselConsumptionBean();
		String spdId = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<VesselConsumptionBean> alDetailList = databank.getVesselConsumptionDet();
			
			jdbcTemplate.update(VesselConsumptionQueryUtil.addhdr, databank.getVesselCode(), databank.getMinSPeed(), databank.getMaxSPeed(),userDetails.getUserId());
			for (VesselConsumptionBean objdf : alDetailList) {

					jdbcTemplate.update(VesselConsumptionQueryUtil.adddetils, databank.getVesselCode(), objdf.getSpeed(), objdf.getMeCons(), objdf.getAuxCons());
					bean.setSuccess(true);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	@Override
	public List<VesselConsumptionBean> add(int limit, int offset) {
		List<VesselConsumptionBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(VesselConsumptionQueryUtil.VesselConslist, new BeanPropertyRowMapper<>(VesselConsumptionBean.class));
			
			try {
				auditLogDao.auditLogForInsertList("","F3758","vessel_consumption","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public VesselConsumptionBean getEdit(String vesselcode) {
		VesselConsumptionBean objBean = new VesselConsumptionBean();
		List<VesselConsumptionBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselConsumptionQueryUtil.EDIT, new Object[] { vesselcode });
			
			for(Map row:rows) {
				objBean.setVesselCode(row.get("vesselCode").toString());
				objBean.setMaxSPeed(Double.parseDouble(row.get("maxSPeed").toString()));
				objBean.setMinSPeed(Double.parseDouble(row.get("minSPeed").toString()));				
			}
			
			list = jdbcTemplate.query(VesselConsumptionQueryUtil.EDIT_DET, new Object[] { objBean.getVesselCode() }, new BeanPropertyRowMapper<>(VesselConsumptionBean.class));
			
			objBean.setVesselConsumptionDet(list);
			objBean.setSuccess(true);
			//objBean.setVesselBean(list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public VesselConsumptionBean update(VesselConsumptionBean databank) {
		VesselConsumptionBean bean = new VesselConsumptionBean();
		String getvesselcode = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			getvesselcode = databank.getVesselCode();
			jdbcTemplate.update(VesselConsumptionQueryUtil.updatedr, databank.getMinSPeed(),databank.getMaxSPeed(),getvesselcode,userDetails.getUserId());
			
			jdbcTemplate.update(VesselConsumptionQueryUtil.updatedl, getvesselcode);
			List<VesselConsumptionBean> alDetailList = databank.getVesselConsumptionDet();
			for (VesselConsumptionBean objdf : alDetailList) {
				jdbcTemplate.update(VesselConsumptionQueryUtil.UPDATE, getvesselcode, objdf.getSpeed(), objdf.getMeCons(), objdf.getAuxCons());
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
		jdbcTemplate.update(VesselConsumptionQueryUtil.updatedl, vesselCode);
		try {
			jdbcTemplate.update(VesselConsumptionQueryUtil.deletedr, vesselCode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

}
