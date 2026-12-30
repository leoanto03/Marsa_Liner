package com.feedertech.salesmktg.dfMlo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DfMloDAOImpl implements DfMloDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public DfMloBean add(DfMloBean dgMloData) throws Exception {
		// TODO Auto-generated method stub
		DfMloBean bean = new DfMloBean();
		String dfId = "";

		try {

			List<DfMloDtlBean> alDetailList = dgMloData.getDgMloDetail();

			for (DfMloDtlBean objdf : alDetailList) {

				int i = jdbcTemplate.queryForObject(DfMloQueryUtil.CHECK, new Object[] { objdf.getCustomerName(), objdf.getSector(), objdf.getPort() }, Integer.class);

				if (i == 0) {
					dfId = jdbcTemplate.queryForObject(DfMloQueryUtil.getIDAutoIncrement, String.class);
					jdbcTemplate.update(DfMloQueryUtil.add, dfId, objdf.getCustomerName(), objdf.getSector(), objdf.getPort());
					bean.setSuccess(true);
				} else {
					dgMloData.setSuccess(false);
					dgMloData.setMessage("Already exisits in the system");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	@Override
	public List<DfMloBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		List<DfMloBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(DfMloQueryUtil.list, new BeanPropertyRowMapper<>(DfMloBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public DfMloDtlBean getEdit(String dfId) throws Exception {
		// TODO Auto-generated method stub
		DfMloDtlBean objBean = new DfMloDtlBean();
		DfMloBean bean = new DfMloBean();
		List<DfMloBean> lDfMloData = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DfMloQueryUtil.EDIT, new Object[] { dfId });
			for (Map<String, Object> row : rows) {
				bean = new DfMloBean();
				bean.setCustomerName((String) row.get("customerName"));
				bean.setSector((String) row.get("sector"));
				bean.setPort((String) row.get("port"));

				lDfMloData.add(bean);
			}
			bean.setSuccess(true);
			objBean.setlDfMloBean(lDfMloData);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public DfMloBean update(DfMloBean dgMloData) throws Exception {
		// TODO Auto-generated method stub
		DfMloBean bean = new DfMloBean();
		String getdfId = "";

		try {

			getdfId = dgMloData.getDfId();
			List<DfMloDtlBean> alDetailList = dgMloData.getDgMloDetail();
			for (DfMloDtlBean objdf : alDetailList) {
				jdbcTemplate.update(DfMloQueryUtil.UPDATE, objdf.getCustomerName(), objdf.getSector(), objdf.getPort(), getdfId);
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);

		}
		return bean;
	}

	@Override
	public boolean delete(String dgMloData) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			jdbcTemplate.update(DfMloQueryUtil.delete, dgMloData);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

}
