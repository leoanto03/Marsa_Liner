package com.feedertech.commercial.bunkerSupplier;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class BunkerSupplierDAOImpl implements BunkerSupplierDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public BunkerSupplierListBean getList() {
		// TODO Auto-generated method stub
		BunkerSupplierListBean lBean = new BunkerSupplierListBean();
		List<BunkerSupplierListBean> listSup = new ArrayList<>();
		try {
			
			listSup = jdbcTemplate.query(BunkerSupplierQueryUtil.getList, new BeanPropertyRowMapper<>(BunkerSupplierListBean.class));
			
			if(!listSup.isEmpty()) {
			lBean.setSupplierList(listSup);
			lBean.setSuccess(true);
			} else {
				lBean.setSuccess(false);
				lBean.setMessage("Empty List!");
			}
			try {
				auditLogDao.auditLogForInsertList("","F3804","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}catch(Exception e) {
			e.printStackTrace();
			lBean.setSuccess(false);
			lBean.setMessage("Error in fetching the List");
		}
		return lBean;
	}
	
	

}
