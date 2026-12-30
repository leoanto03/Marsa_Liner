package com.feedertech.danaos.purchase;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;

@Repository
public class PurchaseDAOImpl implements PurchaseDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@SuppressWarnings("deprecation")
	@Override
	public List<PurchaseBean> getpurchaseList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<PurchaseBean> lPurchaseInvoiceBean = jdbcTemplate.query(PurchaseQueryUtill.sGetpurchaselistValues,
					new BeanPropertyRowMapper<PurchaseBean>(PurchaseBean.class));
			return lPurchaseInvoiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {

			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0209","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		
		}
	}

	@Override
	public PurchaseBean viewData(String inCode) throws CustomException {
		PurchaseBean purchaseBean = new PurchaseBean();
		List dtlList = new ArrayList();

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { inCode };
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		purchaseBean = jdbcTemplate.queryForObject(PurchaseQueryUtill.viewQuery, params, types, new BeanPropertyRowMapper<PurchaseBean>(
				PurchaseBean.class));
		dtlList = viewDetail(inCode, purchaseBean);
		purchaseBean.setMyGrid(dtlList);
		System.out.println("total idscount=" + purchaseBean.getTotalDiscount());
		return purchaseBean;
	}

	public List viewDetail(String inCode, PurchaseBean purchaseBean) {

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { inCode };
		ArrayList dtlList = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		double totalDiscount = 0;
		double total = 0;

		List<Map<String, Object>> row = jdbcTemplate.queryForList(PurchaseQueryUtill.detailTableQuery, params, types);
		for (Map m : row) {

			PurchaseDetailBean lbean = new PurchaseDetailBean();
			lbean.setItem(CommonExcelUtils.checkEmptyString(String.valueOf(m.get("item"))));
			lbean.setProduct(CommonExcelUtils.checkEmptyString(String.valueOf(m.get("product"))));
			lbean.setDeliveryQuantity(Double.parseDouble(m.get("DELIVERD_QTY").toString()));
			lbean.setInvoiceQuantity(Double.parseDouble(m.get("INVOICE_QTY").toString()));
			lbean.setUnitPrice(Double.parseDouble(m.get("unitPrice").toString()));
			lbean.setDiscountPercent(Double.parseDouble(m.get("INVOICE_DISCOUNT").toString()));
			lbean.setDiscountAmount(Double.parseDouble(m.get("discountAmount").toString()));
			lbean.setAmount(Double.parseDouble(m.get("amount").toString()));
			lbean.setActualAmt(lbean.getAmount() - lbean.getDiscountAmount());
			System.out.println("discount amt=" + Double.parseDouble(m.get("discountAmount").toString()));
			total += Double.parseDouble(m.get("amount").toString());
			totalDiscount += Double.parseDouble(m.get("discountAmount").toString());
			dtlList.add(lbean);
		}

		purchaseBean.setPurTotal(total);
		purchaseBean.setTotalDiscount(totalDiscount);
		purchaseBean.setNetTotal(total - totalDiscount);
		return dtlList;
	}
}
