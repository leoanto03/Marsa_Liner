package com.feedertech.finance.invoice.invoiceConsolidation;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InvoiceConsolidationDAOImpl implements InvoiceConsolidationDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<InvioceConsolidationBean> getInvoiceDtlList() throws Exception {
		List<InvioceConsolidationBean> invoiceConsList = new ArrayList<InvioceConsolidationBean>();
		try {
			invoiceConsList = jdbcTemplate.query(InvoiceConsolidationQueryUtil.GET_INVOICE_DTL_LIST, new BeanPropertyRowMapper<InvioceConsolidationBean>(InvioceConsolidationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceConsList;
	}

	@Override
	public List<InvioceConsolidationBean> getVoyageList() throws Exception {
		List<InvioceConsolidationBean> voyageList = new ArrayList<InvioceConsolidationBean>();
		try {
			voyageList = jdbcTemplate.query(InvoiceConsolidationQueryUtil.GET_VOYAGE_LIST, new BeanPropertyRowMapper<InvioceConsolidationBean>(InvioceConsolidationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}

	@Override
	public List<InvioceConsolidationBean> getInvoiceNumbers() throws Exception {
		List<InvioceConsolidationBean> invoiceNumbers = new ArrayList<InvioceConsolidationBean>();
		try {
			invoiceNumbers = jdbcTemplate.query(InvoiceConsolidationQueryUtil.GET_INVOICE_NUMBERS, new BeanPropertyRowMapper<InvioceConsolidationBean>(InvioceConsolidationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceNumbers;
	}

	@Override
	public List<InvioceConsolidationBean> getCustomerList(InvioceConsolidationBean consolidationBean) throws Exception {
		List<InvioceConsolidationBean> cusomerList = new ArrayList<InvioceConsolidationBean>();
		try {
			if (consolidationBean.getVoyageId() != null && !consolidationBean.getVoyageId().isEmpty()) {
				cusomerList = jdbcTemplate.query(InvoiceConsolidationQueryUtil.GET_COMPANY_LIST, new Object[] { consolidationBean.getVoyageId() }, new BeanPropertyRowMapper<InvioceConsolidationBean>(InvioceConsolidationBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cusomerList;
	}

	@Override
	public List<InvioceConsolidationBean> getPortList(InvioceConsolidationBean consolidationBean) throws Exception {
		List<InvioceConsolidationBean> portList = new ArrayList<InvioceConsolidationBean>();
		try {
			if (consolidationBean.getVoyageId() != null && !consolidationBean.getVoyageId().isEmpty()) {
				portList = jdbcTemplate.query(InvoiceConsolidationQueryUtil.GET_PORT_LIST, new Object[] { consolidationBean.getVoyageId() }, new BeanPropertyRowMapper<InvioceConsolidationBean>(InvioceConsolidationBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public List<Object> getInvoiceConsList(InvioceConsolidationBean consolidationBean) throws Exception {
		List<Object> list = new ArrayList<Object>();
		List<InvioceConsolidationBean> invoiceConsList = new ArrayList<InvioceConsolidationBean>();
		InvioceConsolidationBean totalBean = new InvioceConsolidationBean();
		double totalAED = 0;
		double totalUSD = 0;
		try {
			if (consolidationBean.getVoyageId() != null && !consolidationBean.getVoyageId().isEmpty()) {
				String sql = InvoiceConsolidationQueryUtil.GET_INVOICE_CONS_LIST;
				if (consolidationBean.getCustomerId() != null && !consolidationBean.getCustomerId().isEmpty()) {
					sql += " AND VP.PAYER ='" + consolidationBean.getCustomerId() + "'";
				}
				if (consolidationBean.getPol() != null && !consolidationBean.getPol().isEmpty()) {
					sql += " AND HDR.POL ='" + consolidationBean.getPol() + "'";
				}
				if (consolidationBean.getPod() != null && !consolidationBean.getPod().isEmpty()) {
					sql += " AND HDR.POD ='" + consolidationBean.getPod() + "'";
				}
				if (consolidationBean.getMonth() != null && !consolidationBean.getMonth().isEmpty()) {
					sql += " AND TO_DATE(TO_CHAR(BLDTL.INVOICE_DT,'MM'),'MM') = TO_DATE('" + consolidationBean.getMonth() + "', 'MM') ";
				}
				if (consolidationBean.getFromDate() != null && !consolidationBean.getFromDate().isEmpty()) {
					sql += " AND TO_DATE(TO_CHAR(BLDTL.INVOICE_DT,'DD/MM/YYYY'), 'DD/MM/YYYY') >= TO_DATE('" + consolidationBean.getFromDate() + "', 'DD/MM/YYYY')";
				}
				if (consolidationBean.getToDate() != null && !consolidationBean.getToDate().isEmpty()) {
					sql += " AND TO_DATE(TO_CHAR(BLDTL.INVOICE_DT,'DD/MM/YYYY'), 'DD/MM/YYYY') <= TO_DATE('" + consolidationBean.getToDate() + "', 'DD/MM/YYYY')";
				}
				invoiceConsList = jdbcTemplate.query(sql, new Object[] { consolidationBean.getVoyageId() }, new BeanPropertyRowMapper<InvioceConsolidationBean>(InvioceConsolidationBean.class));
				for (InvioceConsolidationBean invioceConsolidationBean : invoiceConsList) {
					if (invioceConsolidationBean.getAmountAED() != null && !invioceConsolidationBean.getAmountAED().equals("")) {
						totalAED += invioceConsolidationBean.getAmountAED();
					}
					if (invioceConsolidationBean.getAmountUSD() != null && !invioceConsolidationBean.getAmountUSD().equals("")) {
						totalUSD += invioceConsolidationBean.getAmountUSD();
					}
					totalBean.setCustomerName(invioceConsolidationBean.getCustomerName());
				}
				totalBean.setTotAmountAED(totalAED);
				totalBean.setTotAountUSD(totalUSD);
				totalBean.setVoyageId(consolidationBean.getVoyageId());
				totalBean.setCurrentDate(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
				list.add(invoiceConsList);
				list.add(totalBean);
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return list;
	}

	@Override
	public List<InvoiceContainerBean> getInvoiceContainerDtl(InvioceConsolidationBean consolidationBean) throws Exception {
		List<InvoiceContainerBean> invoiceConatinerList = new ArrayList<InvoiceContainerBean>();
		try {

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceConatinerList;
	}
}
