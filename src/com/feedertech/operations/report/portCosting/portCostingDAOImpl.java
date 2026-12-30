package com.feedertech.operations.report.portCosting;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class portCostingDAOImpl implements portCostingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortCostingController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public PortCostingResultBean getvessel(String formCode, String userId) {
		PortCostingResultBean resultBean = new PortCostingResultBean();
		List<PortCosting> vesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
//				if(userDetails.getUserId().equals("E1366")) {
//					vesselList = jdbcTemplate.query(PortCostingQueryUtil.GET_VESSEL_USER_AND_SECTOR, new BeanPropertyRowMapper<>(PortCosting.class), formCode,userId);
//					resultBean.setVesselList(vesselList);
//					resultBean.setMessage("success");	
//				}else {
				vesselList = jdbcTemplate.query(PortCostingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(PortCosting.class), formCode,userId);
				resultBean.setVesselList(vesselList);
				resultBean.setMessage("success");
//				}
			}
			else if (userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				if (userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E743") || userDetails.getUserId().equalsIgnoreCase("E751")  || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E829") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416") || userDetails.getUserId().equalsIgnoreCase("E980") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1352")) {
					vesselList = jdbcTemplate.query(PortCostingQueryUtil.GET_VESSEL_SIN_FDR_FOR_JEASON, new BeanPropertyRowMapper<>(PortCosting.class), formCode,
							userId);
				} else {
					vesselList = jdbcTemplate.query(PortCostingQueryUtil.GET_VESSEL_SIN_FDR, new BeanPropertyRowMapper<>(PortCosting.class), formCode,
							userId);
					}
				resultBean.setVesselList(vesselList);
				resultBean.setMessage("success");
			} else if (userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				
				vesselList = jdbcTemplate.query(PortCostingQueryUtil.GET_VESSEL_MY_FDR, new BeanPropertyRowMapper<>(PortCosting.class), formCode,
						userId);
				resultBean.setVesselList(vesselList);
				resultBean.setMessage("success");
			}
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
			e1.printStackTrace();
		}
		return resultBean;

	}

	@Override
	public PortCostingResultBean getvoyage(String vesselId) {
		PortCostingResultBean resultBean = new PortCostingResultBean();
		List<PortCosting> voyageList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		try {
			
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
			
				voyageList = jdbcTemplate.query(PortCostingQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<>(PortCosting.class),
						new Object[] { vesselId });
				
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
			
				voyageList = jdbcTemplate.query(PortCostingQueryUtil.GET_VOYAGE_SIN_USER, new BeanPropertyRowMapper<>(PortCosting.class),
						new Object[] { vesselId });
				
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
			
				voyageList = jdbcTemplate.query(PortCostingQueryUtil.GET_VOYAGE_MY_USER, new BeanPropertyRowMapper<>(PortCosting.class),
						new Object[] { vesselId });
				
			}
			

			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public List<PortCosting> excelExport(String voyage) throws CustomException {
		// TODO Auto-generated method stub
		try {
			List<PortCosting> lPortCosting = jdbcTemplate.query(PortCostingQueryUtil.sGetPortCostingValues, new Object[] { voyage },
					new BeanPropertyRowMapper<>(PortCosting.class));
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F0198", "", "Excel Report");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
			return lPortCosting;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

}