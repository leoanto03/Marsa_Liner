package com.feedertech.mis.stackrebill;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
@Repository

public class StackRebillDaoimpl implements StackRebillDao{
	
	@Autowired
	DataSource dataSource;
	@Override
	public List<StackRebillBean> getList(StackRebillBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<StackRebillBean> objbean = new ArrayList<StackRebillBean>();
		String whereCond = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (bean.getInvoice_no() != null && !bean.getInvoice_no().isEmpty()) {
				whereCond = whereCond + " and invoice_no ='" + bean.getInvoice_no() + "'";
			}
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				whereCond = whereCond + " and creditnote_date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')";
			}
			if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				whereCond = whereCond + " and creditnote_date <=to_date('" + bean.getToDate() + "','dd/mm/yyyy')";
			}

			objbean = jdbcTemplate.query(StackRebillQueryUtil.onloadlist + whereCond + " order by invoice_no desc ",
					new BeanPropertyRowMapper<StackRebillBean>(StackRebillBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}
	
	@Override
	public List<StackRebillBean> getPendingList(StackRebillBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<StackRebillBean> objbean = new ArrayList<StackRebillBean>();
		String whereCond = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	

			objbean = jdbcTemplate.query(StackRebillQueryUtil.pendinglist ,
					new BeanPropertyRowMapper<StackRebillBean>(StackRebillBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}
	
	@Override
	public boolean saveremarks(StackRebillResultBean bean,HttpServletRequest request,HttpServletResponse response)
	{
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean  result = false;
	//	String payerCd = bean.getPayerCode();
        //String payercode = "";
try
{  	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	
						int i = jdbcTemplate.update(StackRebillQueryUtil.INSERT, new Object[]{bean.getStack_usage_id(),bean.getRemarks()});
						if(i>0)
						{
							result = true;

						}
		
}
		catch(Exception e)
		{
			e.printStackTrace();
		}
			return result;
	}
}
