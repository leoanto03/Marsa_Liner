package com.feedertech.salesmktg.agentDirectory;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;


import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.csd.tdrmlo.TdrMloQueryUtil;



@Repository
public class AgentDirectoryDAOImpl implements AgentDirectoryDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @SuppressWarnings("deprecation")
    @Override
    public List<AgentDirectoryBean> findAgentsWithPagination(int limit, int offset) throws Exception {
        List<AgentDirectoryBean> agentList = new ArrayList<>();
        try {
            // Assuming AgentDirectoryQueryUtil.GET_AGENT_LIST is a SQL query string with placeholders for limit and offset
            String sql = AgentDirectoryQueryUtil.GET_AGENT_LIST ;
            agentList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(AgentDirectoryBean.class));
        } catch (DataAccessException e) {
            e.printStackTrace();
            throw new CustomException();
        }
        return agentList;
    }
    
    @Override
    public void saveAgents(List<AgentDirectoryBean> agentList) throws CustomException {
        try {
            String highestCode = getHighestAgentCode();
            int nextNumber = extractNumber(highestCode) + 1;

            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String createdBy = userDetails.getUserId();

            for (int i = 0; i < agentList.size(); i++) {
                AgentDirectoryBean agent = agentList.get(i);
                String agentCode = generateAgentCode(nextNumber + i);
                
                jdbcTemplate.update(AgentDirectoryQueryUtil.INSERT_AGENT_DIRECTORY,agentCode,agent.getPol(), agent.getCompanyName(),agent.getName(),
                        agent.getDesignation(), agent.getContactNumber(),agent.getEmailId(),agent.getRemarks(),createdBy);
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new CustomException("Error while uploading");
        }
    }
    
	@Override
	public String UpdateAgents(List<AgentDirectoryBean> agentList) throws Exception {
		String msg="";
		try {
			
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();

			for (int i = 0; i < agentList.size(); i++) {
				AgentDirectoryBean agent = agentList.get(i);
				Object[] params = new Object[] { agent.getPol(), agent.getCompanyName(), agent.getName() };
				int agentCodeCount = jdbcTemplate.queryForObject(AgentDirectoryQueryUtil.AgentExistsCount, params,Integer.class);
				
				if (agentCodeCount != 0) {
					String agentCode = jdbcTemplate.queryForObject(AgentDirectoryQueryUtil.AgentExists, params,String.class);
					jdbcTemplate.update(AgentDirectoryQueryUtil.UPDATE_AGENT_DIRECTORY, agent.getPol(),
							agent.getCompanyName(), agent.getName(), agent.getDesignation(), agent.getContactNumber(),
							agent.getEmailId(), agent.getRemarks(), createdBy, agentCode);
					msg=msg+ "Row - " + i + " - Overwrite File uploaded successfully";
				}else {
					msg=msg+ "Row - " + i + " - Provided details are not available in the system. File not uploaded or has been overwritten.";
				}
//				if (agentCodeCount==0) {
//					String agentcode = generateAgentCode(nextNumber + i);
//
//					jdbcTemplate.update(AgentDirectoryQueryUtil.INSERT_AGENT_DIRECTORY, agentcode, agent.getPol(),agent.getCompanyName(), agent.getName(), agent.getDesignation(), agent.getContactNumber(),
//							agent.getEmailId(), agent.getRemarks(), createdBy);
//				} else {
//					String agentCode = jdbcTemplate.queryForObject(AgentDirectoryQueryUtil.AgentExists, params,String.class);
//					jdbcTemplate.update(AgentDirectoryQueryUtil.UPDATE_AGENT_DIRECTORY, agent.getPol(),agent.getCompanyName(), agent.getName(), agent.getDesignation(), agent.getContactNumber(),
//							agent.getEmailId(), agent.getRemarks(), createdBy, agentCode);
//				}

			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException("Error while uploading");
		}
		return msg;
	}
    
    @Override
	public String getAgentExists(List<AgentDirectoryBean> agentList) throws Exception {
		String msg = "";
		int count = 0;
		try {

			for (int i = 0; i < agentList.size(); i++) {
				AgentDirectoryBean bean = agentList.get(i);
				Object[] params = new Object[] {bean.getPol(),bean.getCompanyName(),bean.getName()};

				count = jdbcTemplate.queryForObject(AgentDirectoryQueryUtil.AgentExistsCount, params, Integer.class);

				if (count != 0) {
					msg = msg + "Row - " + i + " - Details already available in the system...!";
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return msg;
	}

	

    
    private String getHighestAgentCode() {
        String sql = "SELECT MAX(agent_code) FROM agent_directory";
        return jdbcTemplate.queryForObject(sql, String.class);
    }

    private int extractNumber(String agentCode) {
        if (agentCode == null || !agentCode.startsWith("AGD")) {
            return 0;
        }
        return Integer.parseInt(agentCode.substring(3));
    }

    private String generateAgentCode(int number) {
        return String.format("AGD%05d", number);
    }

    @Override
    public void SaveuploadFile(MultipartFile file, String path) {
        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        try {
            // Save the file to the specified path
            File directory = new File(path).getParentFile();
            if (!directory.exists()) {
                directory.mkdirs();
            }

            File serverFile = new File(path);
            file.transferTo(serverFile);

            // Insert file metadata into the database
            String fileName = file.getOriginalFilename();
            jdbcTemplate.update(AgentDirectoryQueryUtil.INSERT_FILES, new Object[] { fileName, path, userDetails.getUserId() });

        } catch (IOException | DataAccessException e) {
            e.printStackTrace();
            // Handle the exception (e.g., log it, rethrow it, etc.)
        }
    }
	
	@Override
	public AgentDirectoryBean editAgent(String agentCode) throws CustomException {

		AgentDirectoryBean agentDirectoryBean = new AgentDirectoryBean();
		try {
			
			Object[] code = new Object[] { agentCode };
			agentDirectoryBean = jdbcTemplate.queryForObject(AgentDirectoryQueryUtil.AGENT_FOR_EDIT, code,
					new BeanPropertyRowMapper<>(AgentDirectoryBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentDirectoryBean;
	}
	
	@Override
	public AgentDirectoryResultBean updateAgent(AgentDirectoryBean agentDirectoryBean) {
		AgentDirectoryResultBean agentResultBean = new AgentDirectoryResultBean();
		
		try {
			
			 UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 
			 String modified_by = userDetails.getUserId();
			 LocalDateTime modified_at = LocalDateTime.now(); // Get the current timestamp

		        // Format the timestamp as a string if needed
			 	Timestamp modified_dt = Timestamp.valueOf(modified_at);
		        
			//Object[] params = new Object[] { agentDirectoryBean.getPol(),agentDirectoryBean.getCompanyName(), agentDirectoryBean.getName(), agentDirectoryBean.getDesignation(), agentDirectoryBean.getContactNumber(), agentDirectoryBean.getEmailId(), agentDirectoryBean.getRemarks(), agentDirectoryBean.getAgentCode()};

			jdbcTemplate.update(AgentDirectoryQueryUtil.UPDATE_AGENT_DIRECTORY, new Object[] { agentDirectoryBean.getPol(),agentDirectoryBean.getCompanyName(), agentDirectoryBean.getName(), agentDirectoryBean.getDesignation(), agentDirectoryBean.getContactNumber(), agentDirectoryBean.getEmailId(), agentDirectoryBean.getRemarks(),modified_by,modified_dt, agentDirectoryBean.getAgentCode()});
			agentResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentResultBean;
	}
	
	@Override
	public List<Map<String, Object>> generateExcelExport() {
		List<Map<String, Object>> rows = new ArrayList<>();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(AgentDirectoryQueryUtil.Excel);
		return rows;
	}
		
}

