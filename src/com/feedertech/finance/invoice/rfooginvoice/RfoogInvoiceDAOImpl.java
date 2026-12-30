package com.feedertech.finance.invoice.rfooginvoice;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;

@Repository
public class RfoogInvoiceDAOImpl implements RfoogInvoiceDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(RfoogInvoiceDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public RfoogInvoiceBean getStackData(RfoogInvoiceBean bean) throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<RfoogInvoiceBean> lStackUsageBean = jdbcTemplate.query(RfoogInvoiceQueryUtil.GET_CONTAINER_DETAILS, new Object[] { bean.getRotationno(),bean.getCustomer() },
					new BeanPropertyRowMapper<>(RfoogInvoiceBean.class));
			String dummy=lStackUsageBean.get(0).getRotationno();
	        bean.setRotationno(dummy);
			bean.setList(lStackUsageBean);
			return bean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}
	@Override
	public List<RfoogInvoiceBean> getPendingInvoiceList(RfoogInvoiceBean bean) {
		List<RfoogInvoiceBean> lStackInvoiceBean = new ArrayList<>();
		try {

			lStackInvoiceBean = jdbcTemplate.query(RfoogInvoiceQueryUtil.GET_PENDING_OOG_RF_INVOICE, new Object[] {bean.getRotationno(),bean.getCustomer() , null, bean.getChargetype()},
					new BeanPropertyRowMapper<>(RfoogInvoiceBean.class));

		} catch (DataAccessException e) {
			// //LOGGER.error("Error in getGeneralInvoiceList", e);
		}
		return lStackInvoiceBean;
	}

	@Override
	public List<RfoogInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) {
		List<RfoogInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			lGeneralInvoiceList = jdbcTemplate.query(RfoogInvoiceQueryUtil.GET_INVOICE_LIST, new BeanPropertyRowMapper<>(RfoogInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lGeneralInvoiceList;
	}

	@Override
	public PrintRfOOGInvoiceBean getRFOOGInvoiceDtl(String invoiceNo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		PrintRfOOGInvoiceBean invoiceHdr = null;
		List<RfoogInvoiceBean> chargeDtlList = null;
		List<RfoogInvoiceBean> conList = null;
		try {

			invoiceHdr = jdbcTemplate.queryForObject(RfoogInvoiceQueryUtil.SELECT_RFOOG_INVOICE_PRINT_HDR, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<PrintRfOOGInvoiceBean>(PrintRfOOGInvoiceBean.class));
			
			invoiceHdr.setTcAmountInWords(CommonUtil.currencyInWords(invoiceHdr.getTcamount(), invoiceHdr.getCurrency()));
			invoiceHdr.setBcAmountInWords(CommonUtil.currencyInWords(invoiceHdr.getBcamount(), invoiceHdr.getCompanycurrency()));

			chargeDtlList = jdbcTemplate.query(RfoogInvoiceQueryUtil.SELECT_RFOOG_INVOICE_CHARGE_DTL, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<RfoogInvoiceBean>(RfoogInvoiceBean.class));
			
			conList = jdbcTemplate.query(RfoogInvoiceQueryUtil.SELECT_RFOOG_INVOICE_CONTAINER_DTL, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<RfoogInvoiceBean>(RfoogInvoiceBean.class));
			
			invoiceHdr.setChargeDtlList(chargeDtlList);
			invoiceHdr.setConDtlList(conList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return invoiceHdr;
	}
	
	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		String paymentCountry = "";
		try {
			paymentCountry = jdbcTemplate.queryForObject(RfoogInvoiceQueryUtil.GETPAYE_COUNTRY, new Object[] { invoice }, String.class);
			System.out.println("paymentCountry" + paymentCountry);
			// paymentCountry =
			// String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}


	@Override
	public RfoogInvoiceResultBean add(RfoogInvoiceBean MiscChargesBean, String userId) throws CustomException {
		String rotationNo = MiscChargesBean.getRotationno();
		String customer = MiscChargesBean.getCustomer();
		String payer = MiscChargesBean.getPayer();
		String conttype = MiscChargesBean.getChargetype();
		RfoogInvoiceResultBean bean = new RfoogInvoiceResultBean();
		try {
			jdbcTemplate.execute(RfoogInvoiceQueryUtil.generateInvoice(rotationNo, customer, payer, conttype, userId));
			bean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bean;
	}

}
