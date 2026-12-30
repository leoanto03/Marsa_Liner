package com.feedertech.finance.compdatewiselist;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional

public class CompdatewieslistDAOImpl implements CompdatewieslistDAO {
	
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<CompdatewieslistBean> generateExcelReport(CompdatewieslistBean invoicelist) throws Exception {
	
		List<CompdatewieslistBean> listbean = new ArrayList<>();
		List<CompdatewieslistBean> listbean1 = new ArrayList<>();
		List<CompdatewieslistBean> listbean2 = new ArrayList<>();
		List<CompdatewieslistBean> listbean3 = new ArrayList<>();
		List<CompdatewieslistBean> listbean4 = new ArrayList<>();
		
		int type=0;
		try{
			if(invoicelist.getInvoiceType()==null){
				type=5;
				invoicelist.setInvoiceType(type);
			}
			   
			if(invoicelist.getFromDate()==null||invoicelist.getFromDate()==""&&invoicelist.getToDate()==null||invoicelist.getToDate()==""){
					 if (invoicelist.getInvoiceType()==1){
					
					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.purchaseinvoicecomplist,new Object[] {invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				else if(invoicelist.getInvoiceType() == 2){
//		        	Integer slsId= jdbcTemplate.queryForObject(SeaSalesInvoiceQueryUtil.GET_SLS_ID, new Object[] {invoiceDraft.getInvoiceNo()},Integer.class);

					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.purchasecreditnotecomplist,new Object[] {invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				else  if (invoicelist.getInvoiceType()== 3)
				{
					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.voyageprovisionalallocationcomplist,new Object[] {	invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
		
				}
				else  if (invoicelist.getInvoiceType()== 4){
				listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.journalvouachercomplist,new Object[] {invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				
				else  if (invoicelist.getInvoiceType()== 5){
					listbean1 = jdbcTemplate.query(CompdatewieslistQueryUtil.purchaseinvoicecomplist,new Object[] {	invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean2 = jdbcTemplate.query(CompdatewieslistQueryUtil.purchasecreditnotecomplist,new Object[] {	invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean3 = jdbcTemplate.query(CompdatewieslistQueryUtil.voyageprovisionalallocationcomplist,new Object[] {invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean4 = jdbcTemplate.query(CompdatewieslistQueryUtil.journalvouachercomplist,new Object[] {invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean.addAll(listbean1);
					listbean.addAll(listbean2);
					listbean.addAll(listbean3);
					listbean.addAll(listbean4);


					}
				
			}else if(invoicelist.getCompany()==null||invoicelist.getCompany()==""){
			
				if (invoicelist.getInvoiceType() == 1){
					
					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.purchaseinvoicelist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				else if(invoicelist.getInvoiceType() == 2){
//		        	Integer slsId= jdbcTemplate.queryForObject(SeaSalesInvoiceQueryUtil.GET_SLS_ID, new Object[] {invoiceDraft.getInvoiceNo()},Integer.class);

					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.purchasecreditnotelist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				else  if (invoicelist.getInvoiceType()== 3)
				{
					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.voyageprovisionalallocationlist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
		
				}
				else  if (invoicelist.getInvoiceType()== 4){
				listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.journalvouacherlist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				
				else  if (invoicelist.getInvoiceType()== 5){
					listbean1 = jdbcTemplate.query(CompdatewieslistQueryUtil.purchaseinvoicelist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean2 = jdbcTemplate.query(CompdatewieslistQueryUtil.purchasecreditnotelist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean3 = jdbcTemplate.query(CompdatewieslistQueryUtil.voyageprovisionalallocationlist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean4 = jdbcTemplate.query(CompdatewieslistQueryUtil.journalvouacherlist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean.addAll(listbean1);
					listbean.addAll(listbean2);
					listbean.addAll(listbean3);
					listbean.addAll(listbean4);


					}
				
			
			}else{
				
if (invoicelist.getInvoiceType() == 1){
					
					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.purchaseinvoicealllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				else if(invoicelist.getInvoiceType() == 2){
//		        	Integer slsId= jdbcTemplate.queryForObject(SeaSalesInvoiceQueryUtil.GET_SLS_ID, new Object[] {invoiceDraft.getInvoiceNo()},Integer.class);

					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.purchasecreditnotealllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				else  if (invoicelist.getInvoiceType()== 3)
				{
					listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.voyageprovisionalallocationalllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
		
				}
				else  if (invoicelist.getInvoiceType()== 4){
				listbean = jdbcTemplate.query(CompdatewieslistQueryUtil.journalvouacheralllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
				}
				
				else  if (invoicelist.getInvoiceType()== 5){
					listbean1 = jdbcTemplate.query(CompdatewieslistQueryUtil.purchaseinvoicealllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean2 = jdbcTemplate.query(CompdatewieslistQueryUtil.purchasecreditnotealllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean3 = jdbcTemplate.query(CompdatewieslistQueryUtil.voyageprovisionalallocationalllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean4 = jdbcTemplate.query(CompdatewieslistQueryUtil.journalvouacheralllist,new Object[] {invoicelist.getFromDate(),invoicelist.getToDate(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(CompdatewieslistBean.class));
					listbean.addAll(listbean1);
					listbean.addAll(listbean2);
					listbean.addAll(listbean3);
					listbean.addAll(listbean4);


					}
			}
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}

}
