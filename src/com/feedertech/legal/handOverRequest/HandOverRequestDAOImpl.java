package com.feedertech.legal.handOverRequest;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

import jxl.common.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
@Repository
@Transactional
public class HandOverRequestDAOImpl implements HandOverRequestDAO{
	private final static Logger LOGGER = Logger.getLogger(HandOverRequestDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;

	

	@Override
	public HandOverRequestBean insert(HandOverRequestBean bean) {
	    HandOverRequestBean resultBean = new HandOverRequestBean();
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    String code="";

	    try {
	    	code= jdbcTemplate.queryForObject(HandOverRequestQueryUtil.insert_CODE, String.class);
	        int i = jdbcTemplate.update(HandOverRequestQueryUtil.insert, new Object[] {code,
	                bean.getPreActiveAgentId(), 
	                bean.getPreActivePort(),    
	                bean.getPreActiveCountry(), 
	                bean.getActiveAgentId(),  
	                bean.getActivePort(),      
	                bean.getActiveCountry(),   
	                bean.getRemarks(),         
	                bean.getReasonChange(),     
	                userDetails.getUserId()     
	        });

	        if(i > 0) {
	            resultBean.setIsSuccess(true);
	            resultBean.setHorCode(code);
	            resultBean.setMessage("Hand Over Request saved successfully.");
	        } else {
	            resultBean.setIsSuccess(false);
	            resultBean.setMessage("Failed to save Hand Over Request.");
	        }
	    } catch(Exception e) {
	        e.printStackTrace();
	        resultBean.setIsSuccess(false);
	        resultBean.setMessage("Error occurred while saving: " + e.getMessage());
	    }
	    return resultBean;
	}
	

	@Override
	public HandOverRequestBean sumbit(HandOverRequestBean bean) {
	    HandOverRequestBean resultBean = new HandOverRequestBean();
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {
	        int i = jdbcTemplate.update(HandOverRequestQueryUtil.submit, new Object[] { 
	                    bean.getPreActiveAgentId(), 
	                   // bean.getPreActiveAgent(),   
	                    bean.getPreActivePort(),    
	                    bean.getPreActiveCountry(), 
	                    bean.getActiveAgentId(),   
	                   // bean.getActiveAgent(),      
	                    bean.getActivePort(),      
	                    bean.getActiveCountry(),    
	                    bean.getRemarks(),          
	                    bean.getReasonChange(),  
	                  //  false,                     
	                    userDetails.getUserId(),    
	                    bean.getSno()               
	                });

	        if (i > 0) {
	            resultBean.setIsSuccess(true);
	            resultBean.setMessage("Hand Over Request submitted successfully.");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setIsSuccess(false);
	        resultBean.setMessage("Error: " + e.getMessage());
	    }
	    return resultBean;
	}
	
	
	
	
	
	
	/*
	 * @Override public HandOverRequestBean SaveDraft(HandOverRequestBean bean) {
	 * HandOverRequestBean resultBean = new HandOverRequestBean(); UserDetail
	 * userDetails = (UserDetail)
	 * SecurityContextHolder.getContext().getAuthentication().getPrincipal(); String
	 * code=""; List<HandOverRequestBean> atachList = new
	 * ArrayList<HandOverRequestBean>();
	 * 
	 * try { code= jdbcTemplate.queryForObject(HandOverRequestQueryUtil.insert_CODE,
	 * String.class); int i =
	 * jdbcTemplate.update(HandOverRequestQueryUtil.SaveDraft, new Object[] {code,
	 * bean.getPreActiveAgentId(), bean.getPreActivePort(),
	 * bean.getPreActiveCountry(), bean.getActiveAgentId(), bean.getActivePort(),
	 * bean.getActiveCountry(), bean.getRemarks(), bean.getReasonChange(),
	 * userDetails.getUserId() });
	 * 
	 * if (bean != null && bean.getHorCode() != null) { List<HandOverRequestBean>
	 * atachList = jdbcTemplate.query(HandOverRequestQueryUtil.GET_Attach_edit, new
	 * Object[] { bean.getHorCode() }, new
	 * BeanPropertyRowMapper<>(HandOverRequestBean.class) );
	 * bean.setFiles(atachList); }
	 * 
	 * if(i > 0) { resultBean.setIsSuccess(true); resultBean.setHorCode(code);
	 * resultBean.setMessage("Hand Over Request saved successfully."); } else {
	 * resultBean.setIsSuccess(false);
	 * resultBean.setMessage("Failed to save Hand Over Request."); } }
	 * catch(Exception e) { e.printStackTrace(); resultBean.setIsSuccess(false);
	 * resultBean.setMessage("Error occurred while saving: " + e.getMessage()); }
	 * return resultBean; }
	 */
	
	
	
	@Override
	public HandOverRequestBean SaveDraft(HandOverRequestBean bean) {
	    HandOverRequestBean resultBean = new HandOverRequestBean();
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	    String code = "";
	    
	    // 1. Declare it here
	    List<HandOverRequestBean> atachList = new ArrayList<HandOverRequestBean>();

	    try {
	        code = jdbcTemplate.queryForObject(HandOverRequestQueryUtil.insert_CODE, String.class);
	        int i = jdbcTemplate.update(HandOverRequestQueryUtil.SaveDraft, new Object[] {
	                code,
	                bean.getPreActiveAgentId(), 
	                bean.getPreActivePort(),    
	                bean.getPreActiveCountry(), 
	                bean.getActiveAgentId(),  
	                bean.getActivePort(),      
	                bean.getActiveCountry(),   
	                bean.getRemarks(),         
	                bean.getReasonChange(),     
	                userDetails.getUserId()     
	        });
	        
	       
	        if (bean.getFilename() != null && !bean.getFilename().isEmpty()) {
	            atachList = jdbcTemplate.query(HandOverRequestQueryUtil.Draft_Attach, 
	                new Object[] {code, bean.getFilename(),bean.getFilepath()}, 
	                new BeanPropertyRowMapper<>(HandOverRequestBean.class)
	            );
	            
	            resultBean.setFiles(atachList); 
	        }

	        if(i > 0) {
	            resultBean.setIsSuccess(true);
	            resultBean.setHorCode(code);
	            resultBean.setMessage("Hand Over Request saved successfully.");
	        } else {
	            resultBean.setIsSuccess(false);
	            resultBean.setMessage("Failed to save Hand Over Request.");
	        }
	    } catch(Exception e) {
	        e.printStackTrace();
	        resultBean.setIsSuccess(false);
	        resultBean.setMessage("Error occurred while saving: " + e.getMessage());
	    }
	    return resultBean;
	}
	
	
	
	/*
	 * @Override public HandOverRequestBean SaveDraft(HandOverRequestBean bean) {
	 * HandOverRequestBean resultBean = new HandOverRequestBean(); UserDetail
	 * userDetails = (UserDetail)
	 * SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	 * 
	 * try { // 1. If you need a generated code like GENERATE_CLAIM_CODE: // String
	 * String generatedCode =
	 * jdbcTemplate.queryForObject(HandOverRequestQueryUtil.GENERATE_CODE,
	 * String.class);
	 * 
	 * // 2. Insert Main Record (Header) int i =
	 * jdbcTemplate.update(HandOverRequestQueryUtil.SaveDraft,
	 * bean.getPreActiveAgentId(), bean.getPreActiveAgent(),
	 * bean.getPreActivePort(), bean.getPreActiveCountry(), bean.getActiveAgentId(),
	 * bean.getActiveAgent(), bean.getActivePort(), bean.getActiveCountry(),
	 * bean.getRemarks(), bean.getReasonChange(), bean.getStatus(), true,
	 * userDetails.getUserId());
	 * 
	 * if (bean.getReasonChangeList() != null) { for (HandOverRequestBean detail :
	 * bean.getReasonChangeList()) { } }
	 * 
	 * resultBean.setIsSuccess(true);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); resultBean.setIsSuccess(false);
	 * String error =
	 * String.valueOf(org.apache.commons.lang3.exception.ExceptionUtils.
	 * getRootCauseMessage(e)); resultBean.setMessage(error); } return resultBean; }
	 */
	

	@Override
	public List<HandOverRequestBean> getList() {
		List<HandOverRequestBean> list = new ArrayList<HandOverRequestBean>();
		try {
			list = jdbcTemplate.query(HandOverRequestQueryUtil.list,
					new BeanPropertyRowMapper<HandOverRequestBean>(HandOverRequestBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList", e);
		}

		return list;
	}
	

	@Override
	public HandOverRequestBean getEdit(Integer id) {
		HandOverRequestBean bean = new HandOverRequestBean();
		List<HandOverRequestBean> atachList = new ArrayList<HandOverRequestBean>();
		try {
			bean = jdbcTemplate.queryForObject(HandOverRequestQueryUtil.edit,

					new BeanPropertyRowMapper<>(HandOverRequestBean.class), id);
			if (bean != null && bean.getHorCode() != null) {
	            List<HandOverRequestBean> attachList = jdbcTemplate.query(HandOverRequestQueryUtil.GET_Attach_edit, 
	                new Object[] { bean.getHorCode() }, 
	                new BeanPropertyRowMapper<>(HandOverRequestBean.class)
	            );
	            bean.setFiles(attachList); 
	        }

		} catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList", e);
		}

		return bean;
	}
	

	@Override
	public HandOverRequestBean update(HandOverRequestBean bean) {
		HandOverRequestBean resultBean = new HandOverRequestBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		

		try {
			Integer id = bean.getSno();
			if (id == null) {
				resultBean.setIsSuccess(false);
				resultBean.setMessage("Error: Record ID is missing.");
				return resultBean;
			}
			
			Object[] params = new Object[] { bean.getHorCode(),bean.getPreActiveAgentId(),
					bean.getPreActivePort(), bean.getPreActiveCountry(), bean.getActiveAgentId(),
					 bean.getActivePort(), bean.getActiveCountry(), bean.getRemarks(),bean.getReasonChange(),
					userDetails.getUserId(), id };

			int rows = jdbcTemplate.update(HandOverRequestQueryUtil.update, params);

			if (rows > 0) {
				resultBean.setIsSuccess(true);
				resultBean.setHorCode(bean.getHorCode());
				resultBean.setMessage("Updated Successfully!");
			} else {
				resultBean.setIsSuccess(false);
				resultBean.setMessage("Update Failed - no record found.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setIsSuccess(false);
			resultBean.setMessage("Server Error: " + e.getMessage());
		}
		return resultBean;
	}

	
	@Override
	@Transactional
	public boolean delete(Integer id) {
	    try {
	        String horCode = jdbcTemplate.queryForObject(
	            "SELECT handoverrequest_code FROM hand_over_request WHERE hand_over_request_id = ?", 
	            new Object[]{id}, String.class);

	        if (horCode != null) {
	            jdbcTemplate.update(HandOverRequestQueryUtil.Delete_Attach_File, horCode);
	        }
	        int rows = jdbcTemplate.update(HandOverRequestQueryUtil.delete, id);
	        
	        return rows > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	@Override
	public HandOverRequestBean getView(Integer id) {
		HandOverRequestBean bean = new HandOverRequestBean();
		List<HandOverRequestBean> atachList = new ArrayList<HandOverRequestBean>();
		try {

			bean = jdbcTemplate.queryForObject(HandOverRequestQueryUtil.view,

					new BeanPropertyRowMapper<>(HandOverRequestBean.class), id);
			
			if (bean != null && bean.getHorCode() != null) {
	            List<HandOverRequestBean> attachList = jdbcTemplate.query(HandOverRequestQueryUtil.GET_Attach_List, 
	                new Object[] { bean.getHorCode() }, 
	                new BeanPropertyRowMapper<>(HandOverRequestBean.class)
	            );
	            bean.setFiles(attachList); 
	        }
		} catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in getKPIList", e);
		}

		return bean;
	}
	

	@Override
	public List<HandOverRequestBean> getPreActiveAgentList() {
		List<HandOverRequestBean> list = new ArrayList();
		HandOverRequestBean bean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(HandOverRequestQueryUtil.preActiveAgent);

			for (Map<String, Object> row : rows) {
				bean = new HandOverRequestBean();
				bean.setId(row.get("id").toString());
				bean.setText(row.get("text").toString());
				list.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in Getting Port list", e);

		}
		return list;
	}
	

	@Override
	public List<HandOverRequestBean> getActiveAgentList() {
		List<HandOverRequestBean> list = new ArrayList();
		HandOverRequestBean bean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(HandOverRequestQueryUtil.activeAgent);

			for (Map<String, Object> row : rows) {
				bean = new HandOverRequestBean();
				bean.setId(row.get("id").toString());
				bean.setText(row.get("text").toString());
				list.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in Getting Port list", e);

		}
		return list;
	}
	
	@Override
	public List<HandOverRequestBean> getReasonChangeList() {
		List<HandOverRequestBean> list = new ArrayList();
		HandOverRequestBean bean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(HandOverRequestQueryUtil.changeReason);

			for (Map<String, Object> row : rows) {
				bean = new HandOverRequestBean();
				bean.setId(row.get("reason_change_id").toString());
				bean.setText(row.get("reason_change_name").toString());
				list.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in Getting Port list", e);

		}
		return list;
	}
	
	

	@Override
	public HandOverRequestBean getPreActive(String preAgtId) {
		HandOverRequestBean bean = new HandOverRequestBean();
		try {
			bean = jdbcTemplate.queryForObject(HandOverRequestQueryUtil.GET_AGENT_DETAILS,
					new BeanPropertyRowMapper<>(HandOverRequestBean.class), preAgtId);
		} catch (EmptyResultDataAccessException e) {
			bean.setIsSuccess(false);
		}
		return bean;
	}
	

	@Override
	public HandOverRequestBean getActive(String agtId) {
		HandOverRequestBean bean = new HandOverRequestBean();
		try {
			bean = jdbcTemplate.queryForObject(HandOverRequestQueryUtil.GET_AGENT_DETAIL,
					new BeanPropertyRowMapper<>(HandOverRequestBean.class), agtId);
		} catch (EmptyResultDataAccessException e) {
			bean.setIsSuccess(false);
		}
		return bean;
	}
	

	@Override
	public HandOverRequestBean approve(HandOverRequestBean bean) {
		HandOverRequestBean resultBean = new HandOverRequestBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			int i = jdbcTemplate.update(HandOverRequestQueryUtil.APPROVE, "Completed", userDetails.getUserId(),
					bean.getSno());

			System.out.println(bean.getPreActiveAgentId());
			System.out.println(bean.getActiveAgentId());
			jdbcTemplate.update(HandOverRequestQueryUtil.UPDATE_AGENT_STATUS_ACTIVE, bean.getPreActiveAgent());
			
		    jdbcTemplate.update(HandOverRequestQueryUtil.UPDATE_AGENT_MASTER_REJECT, bean.getActiveAgent()); 
		     
		    List<HandOverRequestBean> files = jdbcTemplate.query(HandOverRequestQueryUtil.FILE_ATTACHMENT, 
		    	    new Object[] { bean.getHorCode() }, 
		    	    new BeanPropertyRowMapper<>(HandOverRequestBean.class));

		    resultBean.setFiles(files);		    			
			resultBean.setIsSuccess(true);
			resultBean.setMessage("Approved successfully");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setIsSuccess(false);
			resultBean.setMessage("Error: " + e.getMessage());
		}
		return resultBean;
	}
	

	@Override
	public HandOverRequestBean reject(HandOverRequestBean bean) {
	    HandOverRequestBean resultBean = new HandOverRequestBean();
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {

	        int i = jdbcTemplate.update(HandOverRequestQueryUtil.reject, "Rejected", userDetails.getUserId(), bean.getSno());
	        if (i > 0) {
	      
	        List<HandOverRequestBean> files = jdbcTemplate.query(HandOverRequestQueryUtil.FILE_ATTACHMENT_REJECT, 
	 		    	    new Object[] { bean.getHorCode() }, 
	 		    	    new BeanPropertyRowMapper<>(HandOverRequestBean.class));

	 		    resultBean.setFiles(files);
	            resultBean.setIsSuccess(true);
	            resultBean.setMessage("Rejected successfully");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setIsSuccess(false);
	        resultBean.setMessage("Error: " + e.getMessage());
	    }
	    return resultBean;
	}
	
	
	@Override
	public void insertFiles(String horCode, String filename, String path) {

		try {
			

			jdbcTemplate.update(HandOverRequestQueryUtil. Insert_Files, new Object[] { horCode, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}
	
	@Override
	public List<HandOverRequestBean> getCountryList() {
	    List<HandOverRequestBean> list = new ArrayList<>();
	    try {
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(HandOverRequestQueryUtil.countryList);
	        for (Map<String, Object> row : rows) {
	            HandOverRequestBean bean = new HandOverRequestBean();
	            bean.setId(row.get("id").toString());
	            bean.setText(row.get("text").toString());
	            list.add(bean);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}



}
