package com.feedertech.danaos.danaospurchaseinvoice;

import java.sql.Types;
import java.util.List;
import java.util.Map;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;

@Repository
public class DanaosPurchaseInvoiceDAOImpl implements DanaosPurchaseInvoiceDAO {

	private final static org.slf4j.Logger LOGGER = LoggerFactory.getLogger(DanaosPurchaseInvoiceDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<DanaosPurchaseInvoiceBean> getDanaosPurchaseInvoiceList(int limit, int offset) throws CustomException {
		// TODO Auto-generated method stub
		try {
			List<DanaosPurchaseInvoiceBean> lDanaosPurchaseInvoiceBeans = jdbcTemplate.query(DanaosPurchaseInvoiceQueryUtil.sGETPINLIST, new BeanPropertyRowMapper<DanaosPurchaseInvoiceBean>(DanaosPurchaseInvoiceBean.class));
			return lDanaosPurchaseInvoiceBeans;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				DanaosPurchaseInvoiceBean beanLog = new DanaosPurchaseInvoiceBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0194","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}	
		}

	}

	@Override
	public DanaosPurchaseInvoiceBean getDanaosPurchaseInvoiceList(String invoiceNO) {
		// TODO Auto-generated method stub
		DanaosPurchaseInvoiceBean danaosPurchaseInvoiceBean = new DanaosPurchaseInvoiceBean();
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { invoiceNO };
			String company = null;
			Map rowPin = jdbcTemplate.queryForMap(DanaosPurchaseInvoiceQueryUtil.sGETPINLISTVIEW, params, types);
			danaosPurchaseInvoiceBean.setInvoiceNo((String) rowPin.get("invoiceNo"));
			danaosPurchaseInvoiceBean.setDatePin((String) rowPin.get("datePin"));
			danaosPurchaseInvoiceBean.setSupplier((String) rowPin.get("supplier"));
			danaosPurchaseInvoiceBean.setPartyInvoiceNo((String) rowPin.get("partyInvoiceNo"));
			danaosPurchaseInvoiceBean.setPartyInvoiceDt((String) rowPin.get("partyInvoiceDt"));
			danaosPurchaseInvoiceBean.setPurchaseNo((String) rowPin.get("purchaseNo"));
			danaosPurchaseInvoiceBean.setDueDate((String) rowPin.get("dueDate"));
			danaosPurchaseInvoiceBean.setCurrency((String) rowPin.get("currency"));
			danaosPurchaseInvoiceBean.setExchangeRate(Double.parseDouble(rowPin.get("exchangeRate").toString()));
			danaosPurchaseInvoiceBean.setAmount(Double.parseDouble(rowPin.get("amount").toString()));
			danaosPurchaseInvoiceBean.setAmountUSD(Double.parseDouble(rowPin.get("amountUSD").toString()));
			String companyCode = (String) rowPin.get("companyCode");
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DanaosPurchaseInvoiceQueryUtil.sGetCompanyName, new Object[] { companyCode });
			for (Map row : rows) {
				company = (String) row.get("COMPANY_NAME");
			}
			danaosPurchaseInvoiceBean.setCompany(company);
			danaosPurchaseInvoiceBean.setDescription((String) rowPin.get("description"));
			danaosPurchaseInvoiceBean = viewDetail(invoiceNO, danaosPurchaseInvoiceBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return danaosPurchaseInvoiceBean;
	}

	private DanaosPurchaseInvoiceBean viewDetail(String invoiceNO, DanaosPurchaseInvoiceBean objDanaosPurchaseInvoiceBean) throws CustomException {
		// TODO Auto-generated method stub
		List<MigratedDanaosPinBean> lMigratedDanaosPinBean = null;
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { invoiceNO };
			double dTotalAmount = 0.0;
			double dTotalAmountUSD = 0.0;
			lMigratedDanaosPinBean = jdbcTemplate.query(DanaosPurchaseInvoiceQueryUtil.sGetMigratePINDetail, params, new BeanPropertyRowMapper<MigratedDanaosPinBean>(MigratedDanaosPinBean.class));
			for (MigratedDanaosPinBean objMigratedDanaosPinBean : lMigratedDanaosPinBean) {
				dTotalAmount += objMigratedDanaosPinBean.getAmt();
				dTotalAmountUSD += objMigratedDanaosPinBean.getAmtUSD();
			}
			objDanaosPurchaseInvoiceBean.setlMigratedDanaosPinBean(lMigratedDanaosPinBean);
			objDanaosPurchaseInvoiceBean.setTotalAmt(dTotalAmount);
			objDanaosPurchaseInvoiceBean.setTotalAmtUSD(dTotalAmountUSD);
			return objDanaosPurchaseInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

}
