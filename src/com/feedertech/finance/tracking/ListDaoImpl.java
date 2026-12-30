package com.feedertech.finance.tracking;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional


public class ListDaoImpl implements ListDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Override
	public List<ListBean> getList(ListBean invoicelist) throws Exception {
		
		
		
		List<ListBean> listbean = new ArrayList<>();
		try{
			if (invoicelist.getInvoiceType() == 1){
			
			listbean = jdbcTemplate.query(ListQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
			}
			else if(invoicelist.getInvoiceType() == 2){
//	        	Integer slsId= jdbcTemplate.queryForObject(SeaSalesInvoiceQueryUtil.GET_SLS_ID, new Object[] {invoiceDraft.getInvoiceNo()},Integer.class);

				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Payment,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
			}
			else  if (invoicelist.getInvoiceType()== 3)
			{
				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Payment,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
	
			}
			else  if (invoicelist.getInvoiceType()== 4){
			listbean = jdbcTemplate.query(ListQueryUtil.Bank_Payment,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
			}
			
			else  if (invoicelist.getInvoiceType()== 5){
				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
				}
			
			else  if (invoicelist.getInvoiceType()== 6){
				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
				}
			
			else  if (invoicelist.getInvoiceType()== 7){
				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
				}
			
			else  if (invoicelist.getInvoiceType()== 8){
				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
				}
			else  if (invoicelist.getInvoiceType()== 9){
				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
				}
			else  if (invoicelist.getInvoiceType()== 10){
				listbean = jdbcTemplate.query(ListQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(ListBean.class));
				}
				
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}
	@Override
	public List<ListBean> gllist(ListBean invoicelist) throws Exception {
		
		
		
		List<ListBean> listbean = new ArrayList<>();
		try{
			
			listbean = jdbcTemplate.query(ListQueryUtil.GL_LIST,new Object[] {invoicelist.getParticulars()}, new BeanPropertyRowMapper<>(ListBean.class));
			
	
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}
	
	@Override
	public List<ListBean> gllist1(ListBean invoicelist) throws Exception {
		
		
	
		List<ListBean> listbean = new ArrayList<>();
		try{
			
			listbean = jdbcTemplate.query(ListQueryUtil.GL_LIST_ALL_COLUMN,new Object[] {invoicelist.getParticulars1(),invoicelist.getFormdate(),invoicelist.getTodate()}, new BeanPropertyRowMapper<>(ListBean.class));
			
	
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}
	
	
}

