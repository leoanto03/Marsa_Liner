package com.feedertech.finance.asset.depreciationappreciation;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.ErrorMessage;

@Repository
public class DepreciationAppreciationDAOImpl implements DepreciationAppreciationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DepreciationAppreciationDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Resource
	private DataSource dataSource;

	@Override
	public List<DepreciationAppreciationBean> getDepreciationList() throws CustomException {

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<DepreciationAppreciationBean> depreciationAppreciationList = new ArrayList<DepreciationAppreciationBean>();
		depreciationAppreciationList = jdbcTemplate.query(DepreciationAppreciationQueryUtil.GET_LIST, new BeanPropertyRowMapper<DepreciationAppreciationBean>(DepreciationAppreciationBean.class));
		return depreciationAppreciationList;
	}

	@Override
	public boolean save(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException {
		System.err.println("save dao");
		boolean isSucc = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String endingDate = null;
			if (depreciationAppreciationBean.getMethodId() == 158 || depreciationAppreciationBean.getMethodId() == 160) {
				endingDate = depreciationAppreciationBean.getEndingDate();
			}
			int rowCount = jdbcTemplate.queryForObject(DepreciationAppreciationQueryUtil.getCheckCount, new Object[] { depreciationAppreciationBean.getItemCategoryId(), depreciationAppreciationBean.getValuationType() },Integer.class);

			if (rowCount < 1) {
				jdbcTemplate.update(DepreciationAppreciationQueryUtil.SAVE_DTL, new Object[] { depreciationAppreciationBean.getItemCategoryId(), depreciationAppreciationBean.getValuationType(), depreciationAppreciationBean.getComputationMethodId(), depreciationAppreciationBean.getMethodId(), depreciationAppreciationBean.getAggressiveFactor(), depreciationAppreciationBean.getNoOfDepreciation(), depreciationAppreciationBean.getPeriodLength(), endingDate });
				isSucc = true;
			} else {
				throw new CustomException(ErrorMessage.ITEM_ALREADY_EXISTS);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
		return isSucc;
	}

	@Override
	public DepreciationAppreciationResultBean getCategoryList() throws CustomException {
		DepreciationAppreciationResultBean depreciationAppreciationResultBean = new DepreciationAppreciationResultBean();

		List<DepreciationAppreciationBean> itemList = new ArrayList<DepreciationAppreciationBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			itemList = jdbcTemplate.query(DepreciationAppreciationQueryUtil.GET_ITEM_LIST, new Object[] { 15 }, new BeanPropertyRowMapper<DepreciationAppreciationBean>(DepreciationAppreciationBean.class));
			depreciationAppreciationResultBean.setItemList(itemList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
		return depreciationAppreciationResultBean;
	}

	@Override
	public DepreciationAppreciationBean geteditList(int id) throws CustomException {
		DepreciationAppreciationBean depreciationAppreciation = new DepreciationAppreciationBean();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			depreciationAppreciation = jdbcTemplate.queryForObject(DepreciationAppreciationQueryUtil.EDIT_LIST, new BeanPropertyRowMapper<DepreciationAppreciationBean>(DepreciationAppreciationBean.class), id);
		} catch (Exception e) {

		}
		return depreciationAppreciation;
	}

	@Override
	public DepreciationAppreciationResultBean getDropDownList() throws CustomException {
		DepreciationAppreciationResultBean resultBean = new DepreciationAppreciationResultBean();
		List<DepreciationAppreciationBean> appreComputationMethosList = new ArrayList<DepreciationAppreciationBean>();
		List<DepreciationAppreciationBean> depreComputationMethosList = new ArrayList<DepreciationAppreciationBean>();
		List<DepreciationAppreciationBean> appreMethodsList = new ArrayList<DepreciationAppreciationBean>();
		List<DepreciationAppreciationBean> depreMethodsList = new ArrayList<DepreciationAppreciationBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			appreComputationMethosList = jdbcTemplate.query(DepreciationAppreciationQueryUtil.GET_APPRE_COMPUTATION_METHOD, new Object[] { 64 }, new BeanPropertyRowMapper<DepreciationAppreciationBean>(DepreciationAppreciationBean.class));
			resultBean.setAppreComputationMethosList(appreComputationMethosList);
			depreComputationMethosList = jdbcTemplate.query(DepreciationAppreciationQueryUtil.GET_DEPRE_COMPUTATION_METHOD, new Object[] { 65 }, new BeanPropertyRowMapper<DepreciationAppreciationBean>(DepreciationAppreciationBean.class));
			resultBean.setDepreComputationMethosList(depreComputationMethosList);
			appreMethodsList = jdbcTemplate.query(DepreciationAppreciationQueryUtil.GET_APPRE_METHODS, new Object[] { 66 }, new BeanPropertyRowMapper<DepreciationAppreciationBean>(DepreciationAppreciationBean.class));
			resultBean.setAppreMethodsList(appreMethodsList);
			depreMethodsList = jdbcTemplate.query(DepreciationAppreciationQueryUtil.GET_DEPRE_METHODS, new Object[] { 67 }, new BeanPropertyRowMapper<DepreciationAppreciationBean>(DepreciationAppreciationBean.class));
			resultBean.setDepreMethodsList(depreMethodsList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
		return resultBean;
	}

	@Override
	public boolean update(DepreciationAppreciationBean depreciationAppreciationBean) throws CustomException {
		boolean isSucc = false;
		try {
			String endingDate = null;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (depreciationAppreciationBean.getMethodId() == 158 || depreciationAppreciationBean.getMethodId() == 160) {
				endingDate = depreciationAppreciationBean.getEndingDate();
			}
			jdbcTemplate.update(DepreciationAppreciationQueryUtil.UPDATE, new Object[] { depreciationAppreciationBean.getItemCategoryId(), depreciationAppreciationBean.getValuationType(), depreciationAppreciationBean.getComputationMethodId(), depreciationAppreciationBean.getMethodId(), depreciationAppreciationBean.getAggressiveFactor(), depreciationAppreciationBean.getNoOfDepreciation(), depreciationAppreciationBean.getPeriodLength(), endingDate, depreciationAppreciationBean.getDepreciationMethodsId() });

			isSucc = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
		return isSucc;
	}

	@Override
	public void getDelete(int id) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DepreciationAppreciationQueryUtil.Delete, id);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getEditList", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
	}

}
