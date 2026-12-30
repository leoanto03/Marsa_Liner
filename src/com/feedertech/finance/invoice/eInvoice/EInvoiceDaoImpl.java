package com.feedertech.finance.invoice.eInvoice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.controlscreen.vendormaster.VendorMasterDTOBean;
import com.feedertech.finance.controlscreen.vendormaster.VendorMasterQueryUtil;
import com.feedertech.finance.controlscreen.vendormaster.VendorMasterResultBean;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class EInvoiceDaoImpl implements EInvoiceDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	EInvoiceGetDocumentDetailsProd eInvoiceGetDocumentDetailsProd;

	@Override
	public List getVendorlist() {

		List<EInvoiceBean> ObjVendorMasterList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ObjVendorMasterList = jdbcTemplate.query(EInvoiceQueryUtil.sGetVendorMasterList,
					new BeanPropertyRowMapper<>(EInvoiceBean.class));

			return ObjVendorMasterList;

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return ObjVendorMasterList;
	}

	@Override
	public List getPayerlist() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List getCountryCodeList() {
		List alCountryList = new ArrayList();
		EInvoiceBean objEInvoiceBean = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EInvoiceQueryUtil.getCountryCodeList);

			for (Map<String, Object> row : rows) {
				objEInvoiceBean = new EInvoiceBean();
				objEInvoiceBean.setId(row.get("id").toString());
				objEInvoiceBean.setText(row.get("text").toString());
				alCountryList.add(objEInvoiceBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alCountryList;
	}

	@Override
	public EInvoiceBean sgetEditVendorList(String vendorCode) {
		EInvoiceBean objVendorMasterDTOBean = new EInvoiceBean(); // ✅ initialize object

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map<String, Object> rows = jdbcTemplate.queryForMap(EInvoiceQueryUtil.sGetVendorMasterDetails, vendorCode);

			objVendorMasterDTOBean.setVendorCode((String) rows.get("vendorCode"));
			objVendorMasterDTOBean.setVendorName((String) rows.get("vendorname"));
			objVendorMasterDTOBean.setIdType((String) rows.get("idtype"));
			objVendorMasterDTOBean.setTypeID((String) rows.get("idtypedesc"));
			objVendorMasterDTOBean.setTinNumber((String) rows.get("tin"));
			objVendorMasterDTOBean.setCityName((String) rows.get("city_name"));
			objVendorMasterDTOBean.setPostalCode((String) rows.get("post_code"));
			objVendorMasterDTOBean.setCountryCode((String) rows.get("country_code")); // Confirm if this should really
																						// be
			objVendorMasterDTOBean.setSstNumber((String) rows.get("sst_number")); // post_code
			objVendorMasterDTOBean.setStateCode((String) rows.get("state_code"));
			objVendorMasterDTOBean.setPhno((String) rows.get("vendor_off_tel_num"));
			objVendorMasterDTOBean.setEmail((String) rows.get("vendor_email"));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objVendorMasterDTOBean;
	}

	@Override
	public EInvoiceResultBean updateVendor(EInvoiceBean objBean) {
		boolean isSuccess = false;

		EInvoiceResultBean rsltBean = new EInvoiceResultBean();
		rsltBean.setSuccess(false);
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String query = " Update VENDOR_MASTER set idtype=?,idtypedesc=?,tin=?,city_name=?,post_code=?,country_code=?,state_code=?,sst_number=?,vendor_off_tel_num=?,vendor_email=?   WHERE VENDOR_CODE =?";

			value = jdbcTemplate.update(query,
					new Object[] { objBean.getIdType(), objBean.getTypeID(), objBean.getTinNumber(),
							objBean.getCityName(), objBean.getPostalCode(), objBean.getCountryCode(),
							objBean.getStateCode(), objBean.getSstNumber(),objBean.getPhno(),objBean.getEmail(), objBean.getVendorCode() });
			if (value != 0) {
				isSuccess = true;
				rsltBean.setSuccess(true);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();

		}
		return rsltBean;
	}

	@Override
	public EInvoiceBean getEditPayerValues(String payer) {
		EInvoiceBean objVendorMasterDTOBean = new EInvoiceBean(); // ✅ initialize object

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map<String, Object> rows = jdbcTemplate.queryForMap(EInvoiceQueryUtil.sGetPayerMasterDetails, payer);

			objVendorMasterDTOBean.setPayerName((String) rows.get("payername"));
			objVendorMasterDTOBean.setPayercode((String) rows.get("payercode"));
			objVendorMasterDTOBean.setIdType((String) rows.get("idtype"));
			objVendorMasterDTOBean.setTypeID((String) rows.get("idtypedesc"));
			objVendorMasterDTOBean.setTinNumber((String) rows.get("tin"));
			objVendorMasterDTOBean.setCityName((String) rows.get("city_name"));
			objVendorMasterDTOBean.setPostalCode((String) rows.get("post_code"));
			objVendorMasterDTOBean.setCountryCode((String) rows.get("country_code")); // Confirm if this should really
																						// be
			objVendorMasterDTOBean.setSstNumber((String) rows.get("sst_number")); // post_code
			objVendorMasterDTOBean.setStateCode((String) rows.get("state_code"));
			objVendorMasterDTOBean.setPhno((String) rows.get("payer_off_tel_num"));
			objVendorMasterDTOBean.setEmail((String) rows.get("payer_email"));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objVendorMasterDTOBean;
	}

	@Override
	public EInvoiceResultBean updatePayer(EInvoiceBean objBean) {
		boolean isSuccess = false;

		EInvoiceResultBean rsltBean = new EInvoiceResultBean();
		rsltBean.setSuccess(false);
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String query = " Update payer_master set idtype=?,idtypedesc=?,tin=?,city_name=?,post_code=?,country_code=?,state_code=?,sst_number=?,payer_off_tel_num=?,payer_email=?   WHERE payer_code =?";

			value = jdbcTemplate.update(query,
					new Object[] { objBean.getIdType(), objBean.getTypeID(), objBean.getTinNumber(),
							objBean.getCityName(), objBean.getPostalCode(), objBean.getCountryCode(),
							objBean.getStateCode(), objBean.getSstNumber(),objBean.getPhno(),objBean.getEmail(), objBean.getPayercode() });
			if (value != 0) {
				isSuccess = true;
				rsltBean.setSuccess(true);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();

		}
		return rsltBean;
	}

	@Override
	public EInvoiceResultBean getDocumentDetailsAPIService() {
		EInvoiceResultBean finalBean = new EInvoiceResultBean();
		List<Map<String, Object>> rows;

		try {
			rows = jdbcTemplate.queryForList(EInvoiceQueryUtil.getList);

			for (Map<String, Object> row : rows) {
				String submissionUid1 = (String) row.get("prod_submissionuid");
				String uuid1 = (String) row.get("prod_uuid");
				String invoiceNo = (String) row.get("invoiceno");
				finalBean = eInvoiceGetDocumentDetailsProd.getDetailsServicecall(submissionUid1, uuid1, invoiceNo);
			}

//			for (Map<String, Object> row : rows) {
//				String submissionUid1 = (String) row.get("submissionuid");
//				String uuid1 = (String) row.get("uuid");
//				String invoiceNo = (String) row.get("invoiceno");
//				finalBean = eInvoiceGetDocumentDetailsProd.getDetailsServicecall(submissionUid1, uuid1, invoiceNo);
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return finalBean;
	}


}
