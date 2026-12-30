package com.feedertech.finance.stackdischarge;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;
@Repository
public class StackDischargeDAOImpl implements StackDischargeDAO{
	@Autowired
	DataSource dataSource;
	@Override
	public List<StackDischargeBean> SearchList(StackDischargeBean bean) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<StackDischargeBean> list = new ArrayList<StackDischargeBean>();
		StackDischargeBean bean2 = new StackDischargeBean();
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(bean.getLineCode()== null && bean.getRotationNo()==null&&bean.getFromDate()== null && bean.getToDate()==null)
        {
			list = jdbcTemplate.query(StackDischargeQueryUtil.view_List ,
					new BeanPropertyRowMapper<StackDischargeBean>(StackDischargeBean.class));

        }else if(bean.getLineCode()== null && bean.getRotationNo()!=null&&bean.getFromDate()== null && bean.getToDate()==null){
			list = jdbcTemplate.query(StackDischargeQueryUtil.view_List2 ,new Object[] { bean.getRotationNo(), bean.getLineCode() },
					new BeanPropertyRowMapper<StackDischargeBean>(StackDischargeBean.class));
        }else {
			list = jdbcTemplate.query(StackDischargeQueryUtil.view_List1 ,new Object[] { bean.getRotationNo(), bean.getLineCode(),bean.getFromDate(),bean.getToDate()},
					new BeanPropertyRowMapper<StackDischargeBean>(StackDischargeBean.class));
        }
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public List<StackDischargeBean> List() throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<StackDischargeBean> list = new ArrayList<StackDischargeBean>();
		StackDischargeBean bean2 = new StackDischargeBean();
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
     
			list = jdbcTemplate.query(StackDischargeQueryUtil.view_List_new ,
					new BeanPropertyRowMapper<StackDischargeBean>(StackDischargeBean.class));

   
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
