package com.feedertech.master.portAgentKpiEvaluation;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
@Repository
@Transactional
public class PortAgentKpiDAOImpl implements  PortAgentKpiDAO{
	
	private final static Logger LOGGER = Logger.getLogger(PortAgentKpiDAOImpl.class);
	 

	

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<SelectivityBean> getAgentList() {
	    List<SelectivityBean> list = new ArrayList<SelectivityBean>();
	    try {
	        list = jdbcTemplate.query(PortAgentKpiQueryUtil.agent_list, 
	               new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	@Override
	public List<PortAgentKpiBean> getSchemeList() {
		List<PortAgentKpiBean> schemeList = new ArrayList<PortAgentKpiBean>();

		try {
			
			schemeList = jdbcTemplate.query(PortAgentKpiQueryUtil.scheme_list,new BeanPropertyRowMapper<PortAgentKpiBean>(PortAgentKpiBean.class) );

		}catch(Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList",e);
		}
		
		return schemeList;
	}

	@Override
	public PortAgentKpiBean getKpiDetailsByScheme(String schemeCode) {
		// TODO Auto-generated method stub
		List<PortAgentKpiBean> details = new ArrayList<PortAgentKpiBean>();
		PortAgentKpiBean bean = new PortAgentKpiBean();
		try {
			details =  jdbcTemplate.query(PortAgentKpiQueryUtil.details_list,
					new Object[] { schemeCode }
			       ,new BeanPropertyRowMapper<PortAgentKpiBean>(PortAgentKpiBean.class));
			if (!details.isEmpty()) {
		       
		        bean.setEvalFreq(details.get(0).getEvalFreq());
		    }
			bean.setKpiRows(details);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public PortAgentKpiBean save(PortAgentKpiBean bean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			// 1. Check Duplicates
			int duplicate = jdbcTemplate.queryForObject(PortAgentKpiQueryUtil.check_duplicate,
					new Object[] { bean.getAgentCode(), bean.getSchemeCode(), bean.getFrequency() }, Integer.class);

			if (duplicate > 0) {
				bean.setMessage("Agent, Scheme, and Frequency already exist.");
				bean.setIsSuccess(false);
				return bean;
			} else {
				// 2. SAFE GRADE LOOKUP (Crash-proof logic)
				String interpretation = "N/A";
				String actionRequired = "N/A";
				try {
					Double scoreVal = (bean.getFinalScore() != null) ? bean.getFinalScore() : 0.0;
					
					// queryForList used instead of queryForMap to prevent "Result size 0" exception
					List<Map<String, Object>> gradeList = jdbcTemplate.queryForList(PortAgentKpiQueryUtil.score, scoreVal);
					
					if (!gradeList.isEmpty()) {
						interpretation = (String) gradeList.get(0).get("interpretation");
						actionRequired = (String) gradeList.get(0).get("action_required");
					}
				} catch (Exception e) {
					LOGGER.warn("Interpretation lookup failed for score: " + bean.getFinalScore());
				}

				bean.setInterpretation(interpretation);
				bean.setActionRequired(actionRequired);

				// 3. Generate Header ID
				String portcode = jdbcTemplate.queryForObject(PortAgentKpiQueryUtil.edit_id, new Object[] {}, String.class);
				bean.setPortcode(portcode);

				// 4. Insert Header
				jdbcTemplate.update(PortAgentKpiQueryUtil.insert_hdr, 
						bean.getAgentCode(), 
						bean.getSchemeCode(),
						userDetails.getUserId(), 
						bean.getEvalFreq(), 
						bean.getFrequency(), 
						bean.getPortcode(),
						bean.getInterpretation(), 
						bean.getActionRequired()
				);

				// 5. Insert Details
				if (bean.getKpiRows() != null) {
					for (PortAgentKpiBean row : bean.getKpiRows()) {
						String dtlId = jdbcTemplate.queryForObject(PortAgentKpiQueryUtil.dtl_id, new Object[] {}, String.class);
						
						jdbcTemplate.update(PortAgentKpiQueryUtil.insert_dtl, 
								row.getKpiCategoryId(), 
								row.getWeight(),
								row.getScore(), 
								row.getRemark(), 
								bean.getPortcode(), 
								dtlId
						);
					}
				}
				
				bean.setMessage("Saved Successfully!");
				bean.setIsSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setIsSuccess(false);
			bean.setMessage("Error occurred during Save: " + e.getMessage());
		}
		return bean;
	}

	@Override
	public List<PortAgentKpiBean> getList() {
		// TODO Auto-generated method stub
		List<PortAgentKpiBean> List = new ArrayList<PortAgentKpiBean>();

		try {
			
			List = jdbcTemplate.query(PortAgentKpiQueryUtil.list,new BeanPropertyRowMapper<PortAgentKpiBean>(PortAgentKpiBean.class) );
			
			

		}catch(Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList",e);
		}
		
		return List;
	}

	@Override
	public boolean getDelete(String agentCode) {
		// TODO Auto-generated method stub
		PortAgentKpiBean bean = new PortAgentKpiBean();
		
		
		boolean isSuccess = true;
 		
		try {
			
			  int dtl = jdbcTemplate.update(
			            PortAgentKpiQueryUtil.delete_dtl, agentCode
			        );

			        int hdr = jdbcTemplate.update(
			            PortAgentKpiQueryUtil.delete, agentCode
			        );
			        isSuccess = (hdr > 0);
 			
			
		}catch(Exception e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setIsSuccess(isSuccess);
			
		}
		return isSuccess;
	}

	
	
	
	@Override
	public PortAgentKpiBean getEdit(String id) {

	   
	    List<PortAgentKpiBean> hdrList =
	        jdbcTemplate.query(
	            PortAgentKpiQueryUtil.edit,
	            new BeanPropertyRowMapper<>(PortAgentKpiBean.class),
	            id
	        );

	    if (hdrList.isEmpty()) {
	        LOGGER.warn("No HDR record found for port_kpi_id: {}");
	        return null;
	    }

	    PortAgentKpiBean bean = hdrList.get(0);

	   
	    List<PortAgentKpiBean> dtlList =
	        jdbcTemplate.query(
	            PortAgentKpiQueryUtil.EDIT_DTL,
	            new BeanPropertyRowMapper<>(PortAgentKpiBean.class),
	            id
	        );

	    bean.setKpiRows(dtlList);

	    return bean;
	}

	@Override
	public PortAgentKpiBean update(PortAgentKpiBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String id = bean.getPortcode();

			// 1. SAFE GRADE LOOKUP for Update
			String interpretation = "N/A";
			String actionRequired = "N/A";
			try {
				Double scoreVal = (bean.getFinalScore() != null) ? bean.getFinalScore() : 0.0;
				List<Map<String, Object>> gradeList = jdbcTemplate.queryForList(PortAgentKpiQueryUtil.score, scoreVal);
				
				if (!gradeList.isEmpty()) {
					interpretation = (String) gradeList.get(0).get("interpretation");
					actionRequired = (String) gradeList.get(0).get("action_required");
				}
			} catch (Exception e) {
				LOGGER.warn("Interpretation lookup failed during update");
			}

			bean.setInterpretation(interpretation);
			bean.setActionRequired(actionRequired);

			// 2. Update Header
			int rows = jdbcTemplate.update(PortAgentKpiQueryUtil.update_hdr, 
					bean.getAgentCode(), 
					bean.getSchemeCode(),
					bean.getEvalFreq(), 
					bean.getFrequency(), 
					userDetails.getUserId(), 
					bean.getInterpretation(),
					bean.getActionRequired(), 
					id
			);

			// 3. Update Details
			if (bean.getKpiRows() != null) {
				for (PortAgentKpiBean row : bean.getKpiRows()) {
					jdbcTemplate.update(PortAgentKpiQueryUtil.update_dtl, 
							row.getWeight(), 
							row.getScore(),
							row.getRemark(), 
							id, 
							row.getKpiCategoryId()
					);
				}
			}

			if (rows > 0) {
				bean.setIsSuccess(true);
				bean.setMessage("Updated Successfully!");
			} else {
				bean.setIsSuccess(false);
				bean.setMessage("Update Failed! Record not found.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			bean.setIsSuccess(false);
			bean.setMessage("Error during Update: " + e.getMessage());
		}
		return bean;
	}

	@Override
	public PortAgentKpiBean getView(String id) {
		PortAgentKpiBean bean = new PortAgentKpiBean();
		try {
			List<PortAgentKpiBean> hdrList = jdbcTemplate.query(PortAgentKpiQueryUtil.view,
					new BeanPropertyRowMapper<>(PortAgentKpiBean.class), id);

			if (!hdrList.isEmpty()) {
				bean = hdrList.get(0);
				
				List<PortAgentKpiBean> dtlList = jdbcTemplate.query(PortAgentKpiQueryUtil.EDIT_DTL,
						new BeanPropertyRowMapper<>(PortAgentKpiBean.class), id);
				bean.setKpiRows(dtlList);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}



	



}
