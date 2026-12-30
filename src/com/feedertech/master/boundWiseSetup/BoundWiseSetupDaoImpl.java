package com.feedertech.master.boundWiseSetup;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;




@Repository
public class BoundWiseSetupDaoImpl implements BoundWiseSetupDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Autowired
	AuditLogDAO auditLogDao;
    
	@Override
	public BoundWiseSetupResultBean add(BoundWiseSetupBean boundwisesetupBean) {
		BoundWiseSetupResultBean ResultBean = new BoundWiseSetupResultBean();
		String poldir =boundwisesetupBean.getPoldir();
		try {
			
			 if(poldir.equals("WB")){
				 boundwisesetupBean.setPoddir("EB");
			 }else if (poldir.equals("EB")) {
				 boundwisesetupBean.setPoddir("WB");
			 }else if (poldir.equals("NB")) {
				 boundwisesetupBean.setPoddir("SB");
			 }else if (poldir.equals("SB")) {
				 boundwisesetupBean.setPoddir("NB");
			 }
			 String count = jdbcTemplate.queryForObject(BoundWiseSetupQureyUtil.count, String.class,new Object[] { boundwisesetupBean.getSector(),boundwisesetupBean.getPol(),boundwisesetupBean.getPod()});
			 if(count.equals("0")) {
			 String id = jdbcTemplate.queryForObject(BoundWiseSetupQureyUtil.id, String.class);

			jdbcTemplate.update(BoundWiseSetupQureyUtil.ADD, new Object[] { id,boundwisesetupBean.getSector(),boundwisesetupBean.getPol(),boundwisesetupBean.getPoldir(),boundwisesetupBean.getPod(),  boundwisesetupBean.getPoddir()});
			ResultBean.setSuccess(true);
			 }else {
				 ResultBean.setSuccess(false);
				 ResultBean.setMessage("Data Already exist");
			 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ResultBean;
	}
	
	@Override
    public List<BoundWiseSetupBean> list(int limit, int offset) throws Exception {
        List<BoundWiseSetupBean> List = new ArrayList<>();
        try {
            // Assuming AgentDirectoryQueryUtil.GET_AGENT_LIST is a SQL query string with placeholders for limit and offset
            String sql = BoundWiseSetupQureyUtil.GET_LIST ;
            List = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BoundWiseSetupBean.class));
            
            try {
				
				auditLogDao.auditLogForInsertList(new Object(),"F3831","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
        } catch (DataAccessException e) {
            e.printStackTrace();
            throw new CustomException();
        }
        return List;
    }
}

   
    