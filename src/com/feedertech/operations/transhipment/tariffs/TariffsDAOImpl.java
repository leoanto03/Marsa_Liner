package com.feedertech.operations.transhipment.tariffs;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;

@Repository
public class TariffsDAOImpl implements TariffsDAO{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	private TariffsBean tariffData;

	@Override
	public List getPort() throws CustomException {
		// TODO Auto-generated method stub
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<TariffsBean> portList = jdbcTemplate.query(TariffsQueryUtil.GetPort, new BeanPropertyRowMapper<>(TariffsBean.class));
			return portList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<TariffsBean> getlist(int limit, int offset) {
		// TODO Auto-generated method stub
		List<TariffsBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(TariffsQueryUtil.list , new BeanPropertyRowMapper<>(TariffsBean.class));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public TariffsResultBean add(TariffsBean tariffData) throws Exception {
		// TODO Auto-generated method stub
		TariffsResultBean bean = new TariffsResultBean();
		String costId = "";
		try {
			costId = jdbcTemplate.queryForObject(TariffsQueryUtil.getcostIDAutoIncrement, String.class);
			int i = jdbcTemplate.update(TariffsQueryUtil.add, costId ,tariffData.getPol(),tariffData.getM20(),tariffData.getM40(),tariffData.getM45(),tariffData.getD20(),tariffData.getD40(),tariffData.getD45(),tariffData.getR20(),tariffData.getR40(),tariffData.getOogr20(),tariffData.getOogr40(),tariffData.getImco20(),tariffData.getImco40(),tariffData.getFlexi20(),tariffData.getFlexi40(),tariffData.getDi20(),tariffData.getDi40(),tariffData.getPod(),tariffData.getStack(),tariffData.getShipment(),tariffData.getlType(),tariffData.getcType());
			if(i>0) {
				bean.setSuccess(true);
			}
		}catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
			}
	
		return bean;
	}

	@Override
	public TariffsBean update(TariffsBean tariffData) {
		// TODO Auto-generated method stub
		TariffsBean bean = new TariffsBean();
		String getCostId ="";
		try {
			getCostId = tariffData.getCostId();
			jdbcTemplate.update(TariffsQueryUtil.UPDATE,tariffData.getPol(),tariffData.getM20(),tariffData.getM40(),tariffData.getM45(),tariffData.getD20(),tariffData.getD40(),tariffData.getD45(),tariffData.getR20(),tariffData.getR40(),tariffData.getOogr20(),tariffData.getOogr40(),tariffData.getImco20(),tariffData.getImco40(),tariffData.getFlexi20(),tariffData.getFlexi40(),tariffData.getDi20(),tariffData.getDi40(),tariffData.getPod(),tariffData.getStack(),tariffData.getShipment(),tariffData.getlType(),tariffData.getcType(),getCostId);
		}catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
			
		}
		return bean;
	}

	@Override
	public TariffsBean getEdit(String tariffData) {
		// TODO Auto-generated method stub
		TariffsBean bean = new TariffsBean();
		try {
			bean = jdbcTemplate.queryForObject(TariffsQueryUtil.EDIT, new Object[] {tariffData}, new BeanPropertyRowMapper<>(TariffsBean.class));
		}catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public boolean delete(String tariffData) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;
		try {
			jdbcTemplate.update(TariffsQueryUtil.delete, tariffData);
			isdeleted = true;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
	
	
}
