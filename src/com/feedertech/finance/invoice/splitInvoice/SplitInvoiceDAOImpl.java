package com.feedertech.finance.invoice.splitInvoice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SplitInvoiceDAOImpl implements SplitInvoiceDAO {

	@Autowired
	public JdbcTemplate jdbcTemplate;

	@Override
	public List<SplitInvoiceBean> getCustomerList() throws Exception {
		List<SplitInvoiceBean> customerList = new ArrayList<SplitInvoiceBean>();
		try {
			customerList = jdbcTemplate.query(SplitInvoiceQueryUtil.GET_CUSTOMER_LST, new BeanPropertyRowMapper<SplitInvoiceBean>(SplitInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customerList;
	}

	@Override
	public List<SplitInvoiceBean> getPortList() throws Exception {
		List<SplitInvoiceBean> portList = new ArrayList<SplitInvoiceBean>();
		try {
			portList = jdbcTemplate.query(SplitInvoiceQueryUtil.GET_PORT_LIST, new BeanPropertyRowMapper<SplitInvoiceBean>(SplitInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public List<SplitInvoiceBean> getSurchargeList(SplitInvoiceBean splitInvoiceBean) throws Exception {
		List<SplitInvoiceBean> surchargeList = new ArrayList<SplitInvoiceBean>();
		try {
			surchargeList = jdbcTemplate.query(SplitInvoiceQueryUtil.GET_SURCHARGE_LIST, new Object[] { splitInvoiceBean.getCustomerId() }, new BeanPropertyRowMapper<SplitInvoiceBean>(SplitInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return surchargeList;
	}

	@Override
	public List<SplitInvoiceBean> getVoyageList(SplitInvoiceBean splitInvoiceBean) throws Exception {
		List<SplitInvoiceBean> voyagList = new ArrayList<SplitInvoiceBean>();
		try {
			voyagList = jdbcTemplate.query(SplitInvoiceQueryUtil.GET_VOYAGE_LIST, new Object[] { splitInvoiceBean.getCustomerId() }, new BeanPropertyRowMapper<SplitInvoiceBean>(SplitInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyagList;
	}

	@Override
	public List<SplitInvoiceBean> getContainerList() throws Exception {
		List<SplitInvoiceBean> containerList = new ArrayList<SplitInvoiceBean>();
		try {
			containerList = jdbcTemplate.query(SplitInvoiceQueryUtil.GET_CONTAINER_LIST, new BeanPropertyRowMapper<SplitInvoiceBean>(SplitInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return containerList;
	}

	@Override
	public List<SplitInvoiceBean> getInvoiceList(SplitInvoiceBean splitInvoiceBean, List<SplitInvoiceBean> surChargeList) throws Exception {
		List<SplitInvoiceBean> invoiceList = new ArrayList<SplitInvoiceBean>();
		String surchargeCodes = "";
		String sql = "";
		/*
		 * if (surChargeList.size() > 0) { for (SplitInvoiceBean invoiceBean :
		 * surChargeList) { if (invoiceBean.getId() != null) { surchargeCodes +=
		 * "'" + invoiceBean.getId() + "',"; } } surchargeCodes =
		 * surchargeCodes.substring(0, surchargeCodes.length() - 1); }
		 */
		try {
			if (splitInvoiceBean.getCustomerId() != null && splitInvoiceBean.getSurcharge() != null && !splitInvoiceBean.getCustomerId().isEmpty() && !splitInvoiceBean.getSurcharge().isEmpty()) {
				invoiceList = jdbcTemplate.query(SplitInvoiceQueryUtil.GET_INVOICE_LIST, new Object[] { splitInvoiceBean.getCustomerId(), splitInvoiceBean.getSurcharge(), splitInvoiceBean.getVoyageId() }, new BeanPropertyRowMapper<SplitInvoiceBean>(SplitInvoiceBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceList;
	}

}
