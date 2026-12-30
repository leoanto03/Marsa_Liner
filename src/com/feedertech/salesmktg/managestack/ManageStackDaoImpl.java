package com.feedertech.salesmktg.managestack;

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
public class ManageStackDaoImpl implements ManageStackDao{

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;	
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<ManageStackBean> getList() {
		List<ManageStackBean> list = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			list = jdbcTemplate.query(ManageStackQueryUtil.list,
					new BeanPropertyRowMapper<>(
							ManageStackBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}




	@Override
	public Object save(ManageStackBean bean) throws Exception {
		Integer save = null;
		String empty="";
		
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			save = jdbcTemplate.update(ManageStackQueryUtil.save, new Object[] {bean.getStackName().toUpperCase(),bean.getStackDescription(),empty,empty,userDetails.getUserId(),bean.getActive()});
			UserLog userLog = userlogDao.userLogForInsert(bean, String.valueOf(save) , userDetails.getUserId());
			 auditLogDao.auditLogForInsert(bean, userLog, null);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return save;
	}




	@Override
	public int delete(String rowid) throws Exception {
		
		int value =0;
		int i= 0;		
		
		
		try{	
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ManageStackBean deletebean= edit(rowid);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			i = jdbcTemplate.queryForObject(ManageStackQueryUtil.checkbooking, new Object[] {rowid},Integer.class);
			if(i==0){
				value = jdbcTemplate.update(ManageStackQueryUtil.delete,rowid);
				UserLog userLog = userlogDao.userLogForDelete(deletebean, String.valueOf(value), userDetails.getUserId());
				auditLogDao.auditLogForDelete(deletebean, userLog, null);
			}else{
				value =2;
			}
			
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return value;
	}
	
	public ManageStackBean edit(String rowid){
		
		ManageStackBean bean = new ManageStackBean();
		
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			bean = jdbcTemplate.queryForObject(ManageStackQueryUtil.EDIT,new Object[]{rowid} , new BeanPropertyRowMapper<>(ManageStackBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}




	@Override
	public int checkStackname(String checkStackname) {
		int itemId = 0;
 		try {
 			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
 			
 			itemId = jdbcTemplate.queryForObject(ManageStackQueryUtil.checkStackname, new Object[] {checkStackname},Integer.class);
 			
 
 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
		return itemId;
	}




	@Override
	public int deactiveStack(String rowid, String method) {
		Integer save = null;
		String empty="";
		
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if(method.equalsIgnoreCase("DA")) {
			save = jdbcTemplate.update(ManageStackQueryUtil.deactive_stack, new Object[] {userDetails.getUserId(),rowid});
			}else {
				save = jdbcTemplate.update(ManageStackQueryUtil.active_stack, new Object[] {userDetails.getUserId(),rowid});
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return save;
	}
	
	
	
	
	
	

}
