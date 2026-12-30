package com.feedertech.danaos.lpo;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Repository
public class DanaosLpoDAOImpl implements DanaosLpoDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DanaosLpoDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<DanaosLpoBean> getLpoList() throws CustomException {

		// List lpoList = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		/*
		 * List<Map<String, Object>> rows =
		 * jdbcTemplate.queryForList(LpoQueryUtil.listLpo); for (Map row : rows)
		 * { LpoBean lpoBean = new LpoBean(); System.out.println("queryyyyyy" +
		 * (String) row.get("delivery")); lpoBean.setLpoNo((String)
		 * row.get("lpoNo")); lpoBean.setLpoDate((String) row.get("lpoDate"));
		 * lpoBean.setVessel((String) row.get("vessel"));
		 * lpoBean.setDepartment((String) row.get("department"));
		 * lpoBean.setDelivery((String) row.get("delivery"));
		 * lpoBean.setDuedate((String) row.get("duedate"));
		 * lpoBean.setDeliverydate((String) row.get("deliverydate"));
		 * lpoBean.setSuplier((String) row.get("suplier"));
		 * lpoList.add(lpoBean);
		 */
		// }

		List<DanaosLpoBean> lpolist = jdbcTemplate.query(DanaosLpoQueryUtil.listLpo, new BeanPropertyRowMapper(DanaosLpoBean.class));
		System.out.println("listt" + lpolist);
	
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0208","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
	
		return lpolist;

	}

	@Override
	public DanaosLpoBean viewData(String lpoNo) throws CustomException {
		// TODO Auto-generated method stub
		DanaosLpoBean lpobean = new DanaosLpoBean();
		List arr = new ArrayList();

		arr = viewDetail(lpoNo, lpobean);
		lpobean.setlDetaillpo(arr);

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { lpoNo };
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		Map row = jdbcTemplate.queryForMap(DanaosLpoQueryUtil.viewQuery, params, types);

		lpobean.setLpoNo((String) row.get("lpoNo"));
		lpobean.setVessel((String) row.get("vessel"));
		lpobean.setDelivery((String) row.get("delivery"));
		lpobean.setEstdate((String) row.get("estdate"));
		lpobean.setEname((String) row.get("ename"));
		lpobean.setTnumber((String) row.get("tnumber"));
		lpobean.setVendor((String) row.get("vendor"));
		lpobean.setVendorAddress((String) row.get("a1") + (String) row.get("a2"));
		lpobean.setDesignation((String) row.get("designation"));
		lpobean.setAgent((String) row.get("agent"));
		lpobean.setAgentAddress("");
		lpobean.setReference((String) row.get("reference"));
		lpobean.setLpoDate((String) row.get("lpoDate"));
		lpobean.setDuedate((String) row.get("duedate"));
		lpobean.setDepartment((String) row.get("DEPARTMENT_NAME"));
		lpobean.setEmail("");

		return lpobean;
	}

	public List viewDetail(String lpoNo, DanaosLpoBean lpobean) {

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { lpoNo };
		ArrayList aa = new ArrayList();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		double totalcast = 0;
		double netdiscount = 0;
		List<Map<String, Object>> row = jdbcTemplate.queryForList(DanaosLpoQueryUtil.detailTableQuery, params, types);
		for (Map m : row) {
			DanaosLpoDetailBean lbean = new DanaosLpoDetailBean();
			System.out.println("iteeeeee" + (String) m.get("item"));

			lbean.setItem((String) m.get("item"));
			lbean.setPacking((String) m.get("packing"));
			lbean.setProduct((String) m.get("full"));
			lbean.setOrderQty(((BigDecimal) m.get("orderQty")).intValue());
			lbean.setUnitPrice((((BigDecimal) m.get("unitPrice")).doubleValue()));
			lbean.setDiscountPercent(((BigDecimal) m.get("discount")).doubleValue());
			lbean.setDiscountAmount(((BigDecimal) m.get("discountAmount")).doubleValue());
			double total = ((BigDecimal) m.get("orderQty")).intValue() * (((BigDecimal) m.get("unitPrice")).doubleValue());
			double net = (((BigDecimal) m.get("discountAmount")).doubleValue());
			netdiscount += net;

			totalcast += total;
			lbean.setCost(total);
			System.out.println("netDiscount" + net);
			lbean.setTotalcost(totalcast);
			aa.add(lbean);
		}
		System.out.println("tootalcost:" + totalcast);
		double netdiscountToal = totalcast - netdiscount;
		System.out.println("netdiscountttttt" + netdiscount);

		lpobean.setTotalcost(totalcast);
		lpobean.setNetdiscount(netdiscount);
		lpobean.setNetdiscountToal(netdiscountToal);

		return aa;

	}
}
