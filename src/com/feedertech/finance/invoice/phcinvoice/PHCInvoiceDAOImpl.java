package com.feedertech.finance.invoice.phcinvoice;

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
import org.springframework.util.StringUtils;

@Repository
public class PHCInvoiceDAOImpl implements PHCInvoiceDAO {

	public static final Logger logger = LoggerFactory.getLogger(PHCInvoiceDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public List getPHCList() {
		List lgetPHCList = new ArrayList();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lgetPHCList = jdbcTemplate.query(PHCInvoiceQueryUtil.getPHCList, new BeanPropertyRowMapper(PHCInvoiceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("error occured in phc invoice dao" + e);
		}

		return lgetPHCList;
	}

	@Override
	public List getPolList(String voyage) {
		List lgetPolList = new ArrayList();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lgetPolList = jdbcTemplate.query(PHCInvoiceQueryUtil.getPolList, new Object[] { voyage, voyage }, new BeanPropertyRowMapper<PHCInvoiceBean>(PHCInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("error occured in phc invoice dao" + e);

		}
		return lgetPolList;
	}

	@Override
	public List getMloList(PHCInvoiceBean objPHCInvoiceBean) {
		List lgetMloList = new ArrayList();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String pol = objPHCInvoiceBean.getPol();
			String voyageid = objPHCInvoiceBean.getVoyage();
			String pod = objPHCInvoiceBean.getPod();
			String pot = objPHCInvoiceBean.getPot();

			String getMloList = "SELECT MLO,MLO_NAME as mloName,BL_NO as blNo,BL_DATE as blDate,VOYAGE as voyage ,POL ,POD,LOADING_NO as loadingNo ,pot FROM (select mlo,mlo_name,bl_no,bl_date,voyage,pol,(case when fpod is null then pod else fpod end) as pod,loading_no,pot from " + " BILL_OF_LADING_HDR,mlo_master where mlo=mlo_code) "
					+ " where bl_no not in(select bl_no from phc_invoice_bl_dtl where (chk_flag is null or  chk_flag='N')) and bl_no not in (select bl_no from general_invoice_bl,generalinvoice_hdr where generalinvoice_hdr.GI_COMPANY_CODE='C0006' and generalinvoice_hdr.INVOICE_NO=general_invoice_bl.INVOICE_NO)";

			String getMloList1 = " SELECT MLO,MLO_NAME,BL_NO,BL_DATE,VOYAGE,POL,POD,LOADING_NO,pot FROM (select mlo,mlo_name,bl_no,bl_date,voyage,pol,(case when fpod is null then pod else fpod end) as pod, loading_no,pot from " + " BILL_OF_LADING_HDR,mlo_master where mlo=mlo_code) where bl_no "
					+ "not in(select bl_no from phc_invoice_bl_dtl where (chk_flag is null or  chk_flag='N')) and bl_no not in (select bl_no from general_invoice_bl,generalinvoice_hdr where generalinvoice_hdr.GI_COMPANY_CODE='C0006' and generalinvoice_hdr.INVOICE_NO=general_invoice_bl.INVOICE_NO)";

			if (!StringUtils.isEmpty(pol)) {
				getMloList = getMloList + " and pol ='" + pol + "'";

			}
			if (!StringUtils.isEmpty(pod)) {
				getMloList = getMloList + " and pod ='" + pod + "'";

			}
			if (!StringUtils.isEmpty(pot)) {
				getMloList = getMloList + " and pot ='" + pot + "'";

			}

			getMloList = getMloList + " and voyage ='" + voyageid + "'";

			getMloList1 = getMloList1 + " and voyage in (select EXVOYAGE from loading_new where voyage_id ='" + voyageid + "'" + " and pol ='" + pol + "' and pod ='" + pod + "' and fpod is not null) and pod='" + pod + "'";

			getMloList = getMloList + " UNION ALL " + getMloList1;

			lgetMloList = jdbcTemplate.query(getMloList, new BeanPropertyRowMapper(PHCInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("error occured in phc invoice dao" + e);

		}
		return lgetMloList;
	}

	@Override
	public List getCustomer(String mlo) {
		List lgetCustomer = new ArrayList();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lgetCustomer = jdbcTemplate.query(PHCInvoiceQueryUtil.getCustomer, new Object[] { mlo }, new BeanPropertyRowMapper(PHCInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("error occured in phc invoice dao" + e);

		}
		return lgetCustomer;
	}
}
