package com.feedertech.master.agencyAgreement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.apache.log4j.Logger;

import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
@Transactional
public class agencyAgreementDaoImpl implements agencyAgreementDao{
	private final static Logger LOGGER = Logger.getLogger(agencyAgreementDaoImpl.class);
 

	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Autowired
	DataSource dataSource;
	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public agencyAgreementResultBean getagentCode(String agentCode) {
		agencyAgreementResultBean searchList = new agencyAgreementResultBean();
		List<agencyAgreementResultBean> List = new ArrayList<agencyAgreementResultBean>();

		try {
			List = jdbcTemplate.query(agencyAgreementQueryUtil.getAgentBankList, new Object[] { agentCode },
					new BeanPropertyRowMapper<agencyAgreementResultBean>(agencyAgreementResultBean.class));
			searchList.setAgentBankList(List);
		} catch (Exception e) {

		}

		return searchList;
	}


	@Override
	public List<agencyAgreementBean> getagencyAgreementlist() {
		List<agencyAgreementBean> list = new ArrayList<agencyAgreementBean>();

 		try {
 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		 
			list = jdbcTemplate.query(agencyAgreementQueryUtil.List_Page,
					new BeanPropertyRowMapper<agencyAgreementBean>(agencyAgreementBean.class));
			 
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		return list;
	}


	@Override
	public agencyAgreementBean agencyAgreementSave(agencyAgreementBean bean) {
		
		try {
			int maxseq = jdbcTemplate.queryForObject(agencyAgreementQueryUtil.GET_MAX_SEQ, Integer.class);

			
			String agreementNumber = String.format("AGR%04d", maxseq+1);
	


			
		jdbcTemplate.update(agencyAgreementQueryUtil.INSERT_HDR, agreementNumber,bean.getAgent(),bean.getDisDate(),
				bean.getRegOffice(), bean.getFromLineNo(), parseOrZero(bean.getAgencyFee()), parseOrZero(bean.getLadenImports()), parseOrZero(bean.getConveyance()),
				parseOrZero(bean.getServiceCharge()), parseOrZero(bean.getEmptyImports()), parseOrZero(bean.getLadenExports()), parseOrZero(bean.getAgencyCommunication()),
				 parseOrZero(bean.getEmptyExports()),bean.getToLineNo(),bean.getTerritory(),bean.getBank());
		bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		return bean;
	}
	private int parseOrZero(String value) {
	    if (value == null || value.trim().isEmpty()) {
	        return 0;
	    }
	    return (int) Double.parseDouble(value);
	}


	@Override
	public boolean delete(String agentAgreementId) {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		Boolean isSuccess = false;
		agencyAgreementResultBean reportResultBean =new agencyAgreementResultBean();

		 

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
//			agencyAgreementBean oldbean = getedit(agentAgreementId); 
			jdbcTemplate.update(agencyAgreementQueryUtil.DELETE, agentAgreementId);
			//UserLog userLog = userlogDao.userLogForDelete(oldbean, agentAgreementId, userDetails.getUserId());

			
			isDeleted = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			reportResultBean.setSuccess(isSuccess);	
	    	LOGGER.error("Error in delete", e);
		}
		return isDeleted;
	}
	@Override
	public agencyAgreementBean getedit(String slotagreementnumber) {
	    // 1. Initialize an empty bean (to return null or empty if not found)
		agencyAgreementBean reportBean = null; 

	    try {
	        List<agencyAgreementBean> list = jdbcTemplate.query(
	        		agencyAgreementQueryUtil.EDIT,
	                new Object[] { slotagreementnumber },
	                new BeanPropertyRowMapper<agencyAgreementBean>(agencyAgreementBean.class)
	        );
	        if (list != null && list.size() > 0) {
	            reportBean = list.get(0);
	        }
	        
	    } catch (DataAccessException e) {
	        e.printStackTrace();
	        LOGGER.error("Error in edit", e);
	    }

	    return reportBean;
	}


	@Override
	public agencyAgreementBean update(agencyAgreementBean agencyAgreementBean) {
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			String dateStr = LocalDate.parse(agencyAgreementBean.getDisDate().substring(0, 10)).format(formatter);

			
		jdbcTemplate.update(agencyAgreementQueryUtil.UPDATE_HDR,agencyAgreementBean.getAgent(),dateStr,
				agencyAgreementBean.getRegOffice(), agencyAgreementBean.getFromLineNo(), parseOrZero(agencyAgreementBean.getAgencyFee()), parseOrZero(agencyAgreementBean.getLadenImports()), parseOrZero(agencyAgreementBean.getConveyance()),
				parseOrZero(agencyAgreementBean.getServiceCharge()), parseOrZero(agencyAgreementBean.getEmptyImports()), parseOrZero(agencyAgreementBean.getLadenExports()), parseOrZero(agencyAgreementBean.getAgencyCommunication()),
				 parseOrZero(agencyAgreementBean.getEmptyExports()),agencyAgreementBean.getToLineNo(),agencyAgreementBean.getTerritory(),agencyAgreementBean.getBank(),agencyAgreementBean.getAgentAgreementId());
		agencyAgreementBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		return agencyAgreementBean;
	}


	@Override
	public List<agencyAgreementBean> getagencyAgreementlistNVO() {
		List<agencyAgreementBean> list = new ArrayList<agencyAgreementBean>();

 		try {
 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		 
			list = jdbcTemplate.query(agencyAgreementQueryUtil.List_NVO_Page,
					new BeanPropertyRowMapper<agencyAgreementBean>(agencyAgreementBean.class));
			 
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		return list;
	}


	@Override
	public agencyAgreementBean agencyAgreementSaveNVO(agencyAgreementBean bean) {
		try {
			int maxseq = jdbcTemplate.queryForObject(agencyAgreementQueryUtil.GET_MAX_SEQ_NVO, Integer.class);

			
			String agreementNumber = String.format("AGNVO%04d", maxseq+1);
	


			
//			jdbcTemplate.update(agencyAgreementQueryUtil.INSERT_NVO_HDR,agreementNumber,bean.getAgent(),
//					bean.getDisDate(),bean.getRegOffice(),bean.getIncorporatedIn(),bean.getAgentActivities(),
//					bean.getLocalCurrency(),bean.getPrincipalActivities(),bean.getContainerDamage(),bean.getInlandPorts(),
//					bean.getContactPerson(),bean.getDesignation(),bean.getAddress(),bean.getEmail(),bean.getPhone(),
//					bean.getImportCommission(),bean.getExportCommission(),bean.getCrossTrade(),bean.getTransshipment(),bean.getDemurrageCommission(),bean.getReducedDetentionCommission());
			
			jdbcTemplate.update(agencyAgreementQueryUtil.INSERT_NVO_HDR, 
				    agreementNumber, bean.getAgent(), bean.getDisDate(), bean.getRegOffice(), 
				    bean.getIncorporatedIn(), bean.getAgentActivities(), bean.getLocalCurrency(), 
				    bean.getPrincipalActivities(), bean.getContainerDamage(), bean.getInlandPorts(),
				    bean.getContactPerson(), bean.getDesignation(), bean.getAddress(), 
				    bean.getEmail(), bean.getPhone(), // MISSING FIELDS
				    bean.getImportCommission(), bean.getExportCommission(), bean.getCrossTrade(), 
				    bean.getTransshipment(), bean.getDemurrageCommission(), bean.getReducedDetentionCommission(),
				    bean.getAgencyFee(), bean.getLadenExports(), bean.getLadenImports(),
				    bean.getEmptyExports(), bean.getEmptyImports(), bean.getAgencyCommunication(),
				    bean.getConveyance(), bean.getServiceCharge());

		bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		
		}
		return bean;
	}


//	@Override
//	public boolean deleteNVO(String agentAgreementId) {
//		boolean isDeleted = false;
//		Boolean isSuccess = false;
//		agencyAgreementResultBean reportResultBean =new agencyAgreementResultBean();
//
//		 
//
//		try {
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			
//			agencyAgreementBean oldbean = getedit(agentAgreementId); 
//			jdbcTemplate.update(agencyAgreementQueryUtil.DELETE_NVO, agentAgreementId);
//			UserLog userLog = userlogDao.userLogForDelete(oldbean, agentAgreementId, userDetails.getUserId());
//
//			
//			isDeleted = true;
//		} catch (DataAccessException e) {
//			e.printStackTrace();
//			isSuccess = false;
//			reportResultBean.setSuccess(isSuccess);	
//	    	LOGGER.error("Error in delete", e);
//		}
//		return isDeleted;
//	}
	
	@Override
	public boolean deleteNVO(String agentAgreementId) {
	    boolean isDeleted = false;
	    try {
	        
	        int rows = jdbcTemplate.update(agencyAgreementQueryUtil.DELETE_NVO, agentAgreementId);
	        
	        if (rows > 0) {
	            isDeleted = true;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return isDeleted;
	}


	@Override
	public agencyAgreementBean geteditNVO(String agentAgreementId) {
		agencyAgreementBean reportBean = null; 

	    try {
	        List<agencyAgreementBean> list = jdbcTemplate.query(
	        		agencyAgreementQueryUtil.EDIT_NVO,
	                new Object[] { agentAgreementId },
	                new BeanPropertyRowMapper<agencyAgreementBean>(agencyAgreementBean.class)
	        );
	        if (list != null && list.size() > 0) {
	            reportBean = list.get(0);
	        }
	        
	    } catch (DataAccessException e) {
	        e.printStackTrace();
	        LOGGER.error("Error in edit", e);
	    }

	    return reportBean;
	}



	
	@Override
	public agencyAgreementBean updateNVO(agencyAgreementBean bean) {
	    try {
	       
	        String dateStr = "";
	        if(bean.getDisDate() != null) {
	           
	            dateStr = bean.getDisDate().split("T")[0]; // "2024-04-22"
	            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	            dateStr = LocalDate.parse(dateStr, inputFormatter).format(outputFormatter);
	        }

	        int updatedRows = jdbcTemplate.update(agencyAgreementQueryUtil.UPDATE_NVO_HDR, 
	            bean.getAgent(), 
	            dateStr, 
	            bean.getRegOffice(), 
	            bean.getIncorporatedIn(), 
	            bean.getAgentActivities(), 
	            bean.getLocalCurrency(), 
	            bean.getPrincipalActivities(), 
	            bean.getContainerDamage(), 
	            bean.getInlandPorts(),
	            bean.getContactPerson(), 
	            bean.getDesignation(), 
	            bean.getAddress(), 
	            bean.getEmail(), 
	            bean.getPhone(),
	            bean.getImportCommission(), 
	            bean.getExportCommission(), 
	            bean.getCrossTrade(), 
	            bean.getTransshipment(), 
	            bean.getDemurrageCommission(),
	            bean.getReducedDetentionCommission(),
	            bean.getAgencyFee(), bean.getLadenExports(), bean.getLadenImports(),
	            bean.getEmptyExports(), bean.getEmptyImports(), bean.getAgencyCommunication(),
	            bean.getConveyance(), bean.getServiceCharge(),
	            bean.getAgentAgreementId() // ID must be the LAST parameter
	        );

	        if(updatedRows > 0) {
	            bean.setSuccess(true);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        bean.setSuccess(false);
	    }
	    return bean;
	}

	// 1. Dropdown List Method
	@Override
	public List<agencyAgreementResultBean> getAgentList() {
	    return jdbcTemplate.query(agencyAgreementQueryUtil.GET_AGENT_LIST, 
	           new BeanPropertyRowMapper<agencyAgreementResultBean>(agencyAgreementResultBean.class));
	}

	


}
