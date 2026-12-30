package com.feedertech.salesmktg.customerEmails;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.customer.CustomerMasterQueryUtil;

@Repository
public class CustomerEmailDAOImpl implements CustomerEmailDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@SuppressWarnings("deprecation")
	@Override
	public List<CustomerMasterBean> getCustomerList(int limit, int offset) throws Exception {
		List<CustomerMasterBean> lCustomerMasterBean = new ArrayList<>();
		try {
			lCustomerMasterBean = jdbcTemplate.query(CustomerEmailQueryUtil.GET_CUSTOMER_LIST, new BeanPropertyRowMapper<>(
					CustomerMasterBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCustomerMasterBean;

	}
	
	@SuppressWarnings("deprecation")
	@Override
	public List<CustomerMasterBean> getCustomerListNew(int limit, int offset) throws Exception {
		List<CustomerMasterBean> lCustomerMasterBean = new ArrayList<>();
		try {
			lCustomerMasterBean = jdbcTemplate.query(CustomerEmailQueryUtil.getCustomerListNew, new BeanPropertyRowMapper<>(
					CustomerMasterBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCustomerMasterBean;

	}

	@Override
	public List<SelectivityBean> getCustomerShortNames() throws Exception {
		List<SelectivityBean> selectivityBeanlist = new ArrayList<>();
		try {
			selectivityBeanlist = jdbcTemplate.query(CustomerEmailQueryUtil.GET_CUSTOMER_SHORTNAME_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return selectivityBeanlist;
	}

	@Override
	public CustomMasterBean editCustomer(String customerCode) throws CustomException {

		CustomMasterBean customMasterBean = new CustomMasterBean();
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { customerCode };
			customMasterBean = jdbcTemplate.queryForObject(CustomerEmailQueryUtil.SELECT_MLO_BY_ID, params, types,
					new BeanPropertyRowMapper<>(CustomMasterBean.class));
			if (customMasterBean.getCustomerType() != null) {
				//if (customMasterBean.getCustomerType().indexOf(",") != -1) {
					String custTypes[] = customMasterBean.getCustomerType().split(",");
					for (String type : custTypes) {
						if (type.trim().equalsIgnoreCase("S")) {
							customMasterBean.setShipper(true);
						}
						if (type.trim().equalsIgnoreCase("C")) {
							customMasterBean.setConsignee(true);
						}
						if (type.trim().equalsIgnoreCase("NP")) {
							customMasterBean.setNotifyParty(true);
						}
						if (type.trim().equalsIgnoreCase("AP")) {
							customMasterBean.setAgreementParty(true);
						}
						if (type.trim().equalsIgnoreCase("JP")) {
							customMasterBean.setjVPartner(true);
						}
					}
				//}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return customMasterBean;
	}

	@Override
	public CustomerEmailResultBean updateCustomer(CustomMasterBean customMasterBean) {
		CustomerEmailResultBean emailResultBean = new CustomerEmailResultBean();
		String mloType = "";
		try {
			if (customMasterBean.isShipper()) {
				if (mloType.equals(""))
					mloType = "S";
			}
			if (customMasterBean.isConsignee()) {
				if (mloType.equals(""))
					mloType = "C";
				else
					mloType = mloType + "," + "C";
			}
			if (customMasterBean.isNotifyParty()) {
				if (mloType.equals(""))
					mloType = "NP";
				else
					mloType = mloType + "," + "NP";
			}
			if (customMasterBean.isAgreementParty()) {
				if (mloType.equals(""))
					mloType = "AP";
				else
					mloType = mloType + "," + "AP";
			}
			if (customMasterBean.isjVPartner()) {
				if (mloType.equals(""))
					mloType = "JP";
				else
					mloType = mloType + "," + "JP";
			}
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR , Types.VARCHAR, Types.VARCHAR, Types.VARCHAR  };

			Object[] params = new Object[] { mloType, customMasterBean.getEmail(), customMasterBean.getBookingCntctPrsnEmail(),
					customMasterBean.getPricingCntctPrsnEmail(), customMasterBean.getOperationsCntctPrsnEmail(),
					customMasterBean.getFinanceCntctPrsnEmail(), customMasterBean.getFinanceAttn(),customMasterBean.getInvoiceEmailId(),customMasterBean.getArrivalnoticeEmail(),
					customMasterBean.getCustomerCode() };

			jdbcTemplate.update(CustomerEmailQueryUtil.UPDATE_MLO_QUERY, params, types);
			emailResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return emailResultBean;
	}
	
	@Override
	public List<Map<String, Object>> generateExcelExport() {
		List<Map<String, Object>> rows = new ArrayList<>();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(CustomerEmailQueryUtil.Excel);
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> generateExcelExportNew() {
		List<Map<String, Object>> rows = new ArrayList<>();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(CustomerEmailQueryUtil.Excel_NEW);
		return rows;
	}

}
