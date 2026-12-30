package com.feedertech.finance.transaction.cashflowledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class CashflowDaoImpl implements CashflowDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CashflowDaoImpl.class);

	@Resource
	private DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<CashflowBean> getList() {

		List<CashflowBean> list = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			list = jdbcTemplate.query(CashflowQueryutil.list, new BeanPropertyRowMapper<>(CashflowBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public List<CashflowBean> getListSearch(String fdate, String todate, String vendorCode) {
		List<CashflowBean> list = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String listSearch = CashflowQueryutil.listSearch;

			if (fdate == "" && todate == "" && vendorCode == "") {

				listSearch = listSearch + " order by cl.cashflowlegder_id desc";

			}else if (fdate != "" && todate != "" && vendorCode != "") {

				listSearch = listSearch + " where to_date(cl.legder_date,'dd/mm/yyyy') between to_date('" + fdate + "','dd/mm/yyyy') and to_date('" + todate
						+ "','dd/mm/yyyy') and cl.supplier='" + vendorCode + "' order by cl.cashflowlegder_id desc";

			}else if (fdate != "" && todate != "") {

				listSearch = listSearch + " where to_date(cl.legder_date,'dd/mm/yyyy') between to_date('" + fdate + "','dd/mm/yyyy') and to_date('" + todate
						+ "','dd/mm/yyyy')  order by cl.cashflowlegder_id desc";

			}else if (todate != "") {

				listSearch = listSearch + " where to_date(cl.legder_date,'dd/mm/yyyy') between now()::date and to_date('" + todate
						+ "','dd/mm/yyyy') order by cl.cashflowlegder_id desc";

			} else if (fdate != "") {

				listSearch = listSearch + " where to_date(cl.legder_date,'dd/mm/yyyy') between to_date('" + fdate + "','dd/mm/yyyy') and now()::date order by cl.cashflowlegder_id desc";

			} else if (vendorCode != "") {

				listSearch = listSearch + " where cl.supplier='" + vendorCode + "' order by cl.cashflowlegder_id desc";
			}

			list = jdbcTemplate.query(listSearch, new BeanPropertyRowMapper<>(CashflowBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public CashflowBean edit(int rowid) throws Exception {
		CashflowBean editbean = new CashflowBean();
		String test1 = "";
		String fueltype = "";

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Object[] params = new Object[] { rowid };
			editbean = jdbcTemplate.queryForObject(CashflowQueryutil.edit, new Object[] { rowid }, new BeanPropertyRowMapper<>(CashflowBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return editbean;
	}

	@Override
	public boolean update(CashflowBean update) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Integer update1 = null;
		boolean issucces = false;

		CashflowBean oldbean = edit(update.getRowId());

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			update1 = jdbcTemplate.update(
					CashflowQueryutil.update,
					new Object[] {update.getVoucherNo(),update.getDate(), update.getVendorCode(), update.getExpenseCode(), update.getPaymode(), update.getCheckNo(),
							update.getAmountUsd(), userDetails.getUserId(),update.getCompanyCode(), update.getRowId() });

			userlogDao.userLogForUpdate(oldbean, update, update.getRowId() + "", userDetails.getUserId());
			issucces = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return issucces;
	}

	@Override
	public boolean delete(int rowid) throws Exception {

		boolean issucces = false;
		int value = 0;

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			CashflowBean beanlog = edit(rowid);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(CashflowQueryutil.delete, rowid);
			userlogDao.userLogForDelete(beanlog, rowid + "", userDetails.getUserId());
			issucces = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return issucces;
	}

	@Override
	public Object save(CashflowBean bean) throws Exception {
		Integer save = null;
		String count;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String locationCode = "";
		CashflowBean beanlog = new CashflowBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String unique_code = jdbcTemplate.queryForObject(CashflowQueryutil.unique_code, String.class);
			save = jdbcTemplate.update(
					CashflowQueryutil.save,
					new Object[] { unique_code,bean.getVoucherNo(), bean.getDate(), bean.getVendorCode(), bean.getExpenseCode(), bean.getPaymode(), bean.getCheckNo(),
							bean.getAmountUsd(), userDetails.getUserId(),bean.getCompanyCode() });
			int fuelId = jdbcTemplate.queryForObject(CashflowQueryutil.SELECT_PREVIOUS_ID, Integer.class);
			userlogDao.userLogForInsert(bean, fuelId + "", userDetails.getUserId());

		} catch (DataAccessException e) {
			e.printStackTrace();

		}

		return save;
	}

	@Override
	public CashflowResultBean selectivity() throws Exception {

		CashflowResultBean resultbean = new CashflowResultBean();
		List<String> religionList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> list = jdbcTemplate.queryForList(CashflowQueryutil.expense_type);
			for (Map<String, Object> row : list) {
				if (row.get("expense_type") != null) {
					religionList.add(row.get("expense_type").toString());
				}
			}
			
			resultbean.setListString(religionList);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return resultbean;

	}
	@Override
	public CashflowBean exportCashflowBean(String exportFilesPath, String fdate, String todate, String vendorCode) {

		return null;
	}

	@Override
	public CashflowResultBean selectivity1() throws Exception {

		List<SelectivityBean> selectivity = new ArrayList<>();
		CashflowResultBean resultbean = new CashflowResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			selectivity = jdbcTemplate.query(CashflowQueryutil.supplier, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultbean.setSelectivitybean1(selectivity);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultbean;
	}
	
	@Override
	public CashflowResultBean paymentList() throws Exception {

		List<SelectivityBean> selectivity = new ArrayList<>();
		CashflowResultBean resultbean = new CashflowResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			selectivity = jdbcTemplate.query(CashflowQueryutil.payment_List, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultbean.setPaymentList(selectivity);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultbean;
	}

	@Override
	public List<CashflowBean> getPaymentDtls(String supplierCode) throws CustomException {
		ArrayList<CashflowBean> ListofPaymentDtls = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			ListofPaymentDtls = (ArrayList<CashflowBean>) jdbcTemplate.query(CashflowQueryutil.payment_Dtls, new Object[] { supplierCode,supplierCode },
					new BeanPropertyRowMapper<>(CashflowBean.class));
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Supplier Currency List");
		}
		return ListofPaymentDtls;
	}
	
	
	@Override
	public List<CashflowBean> getPaymentDtlsSupplier(String supplierCode,String voucherNo) throws CustomException {
		ArrayList<CashflowBean> ListofPaymentDtls = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			ListofPaymentDtls = (ArrayList<CashflowBean>) jdbcTemplate.query(CashflowQueryutil.payment_Dtls_SUPPLIER_CODE, new Object[] { supplierCode,voucherNo,supplierCode,voucherNo },
					new BeanPropertyRowMapper<>(CashflowBean.class));
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Supplier Currency List");
		}
		return ListofPaymentDtls;
	}
}
