package com.feedertech.salesmktg.generalRateIncrease;

import java.util.ArrayList;
import java.util.HashMap;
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

@Repository
public class GRIDAOImpl implements GRIDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(GRIDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<GRIBean> getSurcharges() {
		List<GRIBean> lGRIBean = new ArrayList<GRIBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lGRIBean = jdbcTemplate.query(GRIQueryUtil.getSurcharge, new BeanPropertyRowMapper<GRIBean>(GRIBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return lGRIBean;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public ArrayList getquotationsRecords(GRIBean bean) {
		ArrayList<GRIBean> detailList = new ArrayList<GRIBean>();
		String bulkeditquery1 = GRIQueryUtil.GET_BULK_DATA;
		try {

			if (!checkData(bean.getSector()).isEmpty()) {
				bulkeditquery1 = bulkeditquery1 + " and sector  like'" + bean.getSector() + "%'";
			}
			if (!checkData(bean.getPol()).isEmpty()) {
				bean.setPol(bean.getPol().contains(",") ? bean.getPol().replaceAll(",", "','") : bean.getPol());
				bulkeditquery1 = bulkeditquery1 + " and pol  in( '" + bean.getPol() + "')";
			}
			if (!checkData(bean.getPod()).isEmpty()) {
				bean.setPod(bean.getPod().contains(",") ? bean.getPod().replaceAll(",", "','") : bean.getPod());
				bulkeditquery1 = bulkeditquery1 + " and pod in('" + bean.getPod() + "')";
			}
			if (!checkData(bean.getSurcharge()).isEmpty()) {

				bulkeditquery1 = bulkeditquery1 + " and surcharge_id ='" + bean.getSurcharge() + "'";
			}
			if (!checkData(bean.getValidTo()).isEmpty()) {

				bulkeditquery1 = bulkeditquery1 + " and  to_char(to_date(VALID_TILL,'dd/mm/yyyy'))<= to_date('" + bean.getValidTo()
						+ "','dd/mm/yyyy')";
			}
			if (!checkData(bean.getValidTo()).isEmpty()) {

				bulkeditquery1 = bulkeditquery1 + " and to_char(to_date(VALID_from,'dd/mm/yyyy'))>= to_date('" + bean.getValidFrom()
						+ "','dd/mm/yyyy')";
			}
			bulkeditquery1 = bulkeditquery1 + " and H.active='Y'  ORDER BY h.quotation_no DESC";

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(bulkeditquery1, new Object[] {});

			for (Map row : rows) {
				GRIBean quotation = new GRIBean();
				quotation.setQuotationNo(checkData(String.valueOf(row.get("quotation_no"))));
				String mlo_CODE = checkData(String.valueOf(row.get("mloname")));
				quotation.setMlo(mlo_CODE);
				quotation.setPayer(checkData(String.valueOf(row.get("payerName"))));
				quotation.setValidfromDate(checkData(String.valueOf(row.get("validFrom"))));
				quotation.setValidtillDate(checkData(String.valueOf(row.get("validTill"))));
				quotation.setServiceCode(checkData(String.valueOf(row.get("sector_code"))));
				quotation.setServiceName(checkData(String.valueOf(row.get("sector_name"))));
				quotation.setPol(checkData(String.valueOf(row.get("pol"))));
				quotation.setPod(checkData(String.valueOf(row.get("pod"))));
				quotation.setQppid(checkData(String.valueOf(row.get("QPP_ID"))));
				quotation.setSurcharge(checkData(String.valueOf(row.get("SUR_NAME"))));
				quotation.setSurchargeId(checkData(String.valueOf(row.get("SURCHARGE_ID"))));

				detailList.add(quotation);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0223","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return detailList;
	}

	@Override
	public void increaseQuotSurcharges(GRIBean lbean) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			HashMap<String, String> container = getContainer();

			ArrayList list = lbean.getContainerCharges();
			for (int i = 1; i < list.size(); i++) {
				HashMap contMap = (HashMap) list.get(0);

				HashMap bean = (HashMap) list.get(i);

				int update = jdbcTemplate.update(
						GRIQueryUtil.UPDATE_CHARGES,
						new Object[] { Double.parseDouble((String) contMap.get("M20")), Double.parseDouble((String) contMap.get("M40")), Double.parseDouble((String) contMap.get("M45")), Double.parseDouble((String) contMap.get("D20")),Double.parseDouble((String)  contMap.get("D40")),
								Double.parseDouble((String) contMap.get("D45")), bean.get("quotationNo"), Integer.parseInt((String)bean.get("qppid")), bean.get("surchargeId") });

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public HashMap<String, String> getContainer() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GRIQueryUtil.containerQuery);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("container_type")), String.valueOf(row.get("container_type_id")));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return map;
	}
}
