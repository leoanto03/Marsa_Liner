package com.feedertech.operations.loading.loadingWorkOrder;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;
	
	

@Repository
public class LoadingWorkorderDAOImpl implements LoadingWorkorderDAO {
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<LoadingWorkorderBean> getInbound() {
		List<LoadingWorkorderBean> list = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			list = jdbcTemplate.query(LoadingWorkorderQueryutil.LIST + "order by created_dt desc  limit 100 ",new BeanPropertyRowMapper<>(LoadingWorkorderBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			

		}

		return list;
	}

	@Override
	public List<LoadingWorkorderBean> search(LoadingWorkorderBean ObjPhcWorkorderBean) {
		List<LoadingWorkorderBean> list = new ArrayList<>();
		String whereCondition = "  ";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (ObjPhcWorkorderBean.getVessel()!=null && !ObjPhcWorkorderBean.getVessel().isEmpty()) {
				whereCondition += " and v.vessel_id='" +ObjPhcWorkorderBean.getVessel()+"'"; 
			}
			if (ObjPhcWorkorderBean.getVoyage()!=null && !ObjPhcWorkorderBean.getVoyage().isEmpty()) {
				whereCondition += " and l.voyage_id='" +ObjPhcWorkorderBean.getVoyage()+"'"; 
			}
			if (ObjPhcWorkorderBean.getPol()!=null && !ObjPhcWorkorderBean.getPol().isEmpty()) {
				whereCondition += " and concat(trim(l.port_sequence),'-',trim(l.pol))='" +ObjPhcWorkorderBean.getPol()+"'"; 				
			}
			if (ObjPhcWorkorderBean.getPod()!=null && !ObjPhcWorkorderBean.getPod().isEmpty()) {
				whereCondition += " and concat(trim(l.pod_seq),'-',trim(l.pod))='" +ObjPhcWorkorderBean.getPod()+"'"; 
			}
			if (ObjPhcWorkorderBean.getMlo()!=null && !ObjPhcWorkorderBean.getMlo().isEmpty()) {
				whereCondition += " and l.mlo='" +ObjPhcWorkorderBean.getMlo()+"'"; 
			}
			list = jdbcTemplate.query(LoadingWorkorderQueryutil.LIST +whereCondition+ " order by l.loading_id desc ",new BeanPropertyRowMapper<>(LoadingWorkorderBean.class));
	
			try {
				LoadingWorkorderBean beanLog = new LoadingWorkorderBean();
				auditLogDao.auditLogForInsertList("", "F3640", "", "Search");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public LoadingWorkorderBean update(LoadingWorkorderBean ObjPhcWorkorderBean) throws Exception {
		Boolean success = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int countCheck = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int i = 0;
			
			if ((jdbcTemplate.queryForObject(LoadingWorkorderQueryutil.check_cosco,
					new Object[] { ObjPhcWorkorderBean.getLoadingID() },
					Integer.class)) == 0) {

				countCheck = jdbcTemplate.queryForObject(LoadingWorkorderQueryutil.get_wo_no_exist_count,
						new Object[] { ObjPhcWorkorderBean.getWorkOrder(), ObjPhcWorkorderBean.getVoyage() },
						Integer.class);

			}
			
			if (countCheck == 0) {
				i = jdbcTemplate.update(LoadingWorkorderQueryutil.UPDATE_WORK_NO,
						new Object[] { ObjPhcWorkorderBean.getWorkOrder(), userDetails.getUserId(), ObjPhcWorkorderBean.getLoadingID() });
				if (i > 0) {
					success = true;
					ObjPhcWorkorderBean.setSuccess(success);
					UserLog userLog = userlogDao.userLogForInsert(ObjPhcWorkorderBean, ObjPhcWorkorderBean.getLoadingID().toString(), userDetails.getUserId().toString());
					auditLogDao.auditLogForInsert(ObjPhcWorkorderBean, userLog, null);
				}
			} else if (countCheck > 0) {
				String voyageNo = jdbcTemplate.queryForObject(LoadingWorkorderQueryutil.get_wo_no_exist_voyage,
						new Object[] { ObjPhcWorkorderBean.getWorkOrder(), ObjPhcWorkorderBean.getVoyage() }, String.class);
				ObjPhcWorkorderBean.setMessage("WO no already updated for voyage ("+voyageNo+"), please recheck!");
			}
			ObjPhcWorkorderBean.setSuccess(success);
		}catch (Exception e) {
			e.printStackTrace();
			success = false;
		
		}
		return ObjPhcWorkorderBean;

	}
}
