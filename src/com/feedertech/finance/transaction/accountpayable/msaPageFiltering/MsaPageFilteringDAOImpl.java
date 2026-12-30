package com.feedertech.finance.transaction.accountpayable.msaPageFiltering;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;

@Repository
public class MsaPageFilteringDAOImpl implements MsaPageFilteringDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SelectivityBean> getCompanyListHole() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(MsaPageFilteringQueryUtil.SELECT_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}

	@Override
	public List getAgentList(String companyCode) {
		List<MsaPageFilteringBean> agentList = new ArrayList<>();
		MsaPageFilteringBean objbean = null;
		String Query = "";
		try {
			Query = MsaPageFilteringQueryUtil.SELECT_AGENT_LIST;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { companyCode });

			for (Map<String, Object> row : rows) {
				objbean = new MsaPageFilteringBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				agentList.add(objbean);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

}
