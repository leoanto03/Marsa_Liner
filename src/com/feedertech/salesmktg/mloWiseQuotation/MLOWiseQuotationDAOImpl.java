package com.feedertech.salesmktg.mloWiseQuotation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelQueryUtil;

@Repository
public class MLOWiseQuotationDAOImpl implements MLOWiseQuotationDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(MLOWiseQuotationDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<MLOWiseQuotationBean> getMlowiseQuotation(MLOWiseQuotationBean bean) {
		List<MLOWiseQuotationBean> list = new ArrayList<MLOWiseQuotationBean>();
		try {
			String mlo = checkData(bean.getMlo());
			String validTo = checkData(bean.getValidTo());
			String validFrom = checkData(bean.getValidFrom());
			String pol = checkData(bean.getPol());
			String pod = checkData(bean.getPod());
			boolean isactive = bean.isIsactive();
			String payer = checkData(bean.getPayerCode());
			String quotationNo=checkData(bean.getQuotationNo());
			String wherecondition = "";

			if (!"".equals(mlo) && mlo != null) {
				wherecondition = wherecondition + " and q.mlo_id=GET_COMPANY_CODE('" + mlo + "')";
			}
			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and valid_till <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and VALID_FROM >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			 
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " and qp.pol in ('" + pol + "')";
			}
			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " and qp.pod  in ('" + pod + "')";
			}
			/*if(!isactive){
				wherecondition = wherecondition + " AND Q.ACTIVE='N'";
			}else{
				wherecondition = wherecondition + " AND Q.ACTIVE='Y'";
			}*/
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(qp.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}
			
			
			if (!"".equals(quotationNo) && quotationNo != null) {
				wherecondition = wherecondition + " and q.quotation_no='" + quotationNo + "'";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MLOWiseQuotationQueryUtil.GET_QUOTATION + " and q.QUOTATION_NO like '%QO%' "+wherecondition
					+ " order by q.QUOTATION_NO desc", new Object[] {});
			for (Map row : rows) {
				MLOWiseQuotationBean lbean = new MLOWiseQuotationBean();
				lbean.setQuoObj(getQuotationSummary(String.valueOf(row.get("QUOTATION_NO")), bean));
				list.add(lbean);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
			auditLogDao.auditLogForInsertList("","F0151","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<MLOWiseQuotationBean> getMlowiseTransQuotation(MLOWiseQuotationBean bean) {
		List<MLOWiseQuotationBean> list = new ArrayList<MLOWiseQuotationBean>();
		try {
			String mlo = checkData(bean.getMlo());
			String validTo = checkData(bean.getValidTo());
			String validFrom = checkData(bean.getValidFrom());
			String pol = checkData(bean.getPol());
			String pod = checkData(bean.getPod());
			boolean isactive = bean.isIsactive();
			String payer = checkData(bean.getPayerCode());
			String quotationNo=checkData(bean.getQuotationNo());
			String wherecondition = "";

			if (!"".equals(mlo) && mlo != null) {
				wherecondition = wherecondition + " and q.mlo_id=GET_COMPANY_CODE('" + mlo + "')";
			}
			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and valid_till <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and VALID_FROM >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			 
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " and qp.pol in ('" + pol + "')";
			}
			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " and qp.pod  in ('" + pod + "')";
			}
			/*if(!isactive){
				wherecondition = wherecondition + " AND Q.ACTIVE='N'";
			}else{
				wherecondition = wherecondition + " AND Q.ACTIVE='Y'";
			}*/
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(qp.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}
			
			
			if (!"".equals(quotationNo) && quotationNo != null) {
				wherecondition = wherecondition + " and q.quotation_no='" + quotationNo + "'";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MLOWiseQuotationQueryUtil.GET_QUOTATION + " and q.QUOTATION_NO like '%QT%'"+wherecondition
					+ " order by q.QUOTATION_NO desc", new Object[] {});
			for (Map row : rows) {
				MLOWiseQuotationBean lbean = new MLOWiseQuotationBean();
				lbean.setTsquoObj(getTransQuotationSummary(String.valueOf(row.get("QUOTATION_NO")), bean));
				list.add(lbean);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
			auditLogDao.auditLogForInsertList("","F0151","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return list;
	}
	
 
	public List<TransQuotSelBean> getTransQuotationSummary(String quotation, MLOWiseQuotationBean mbean) {
		List<TransQuotSelBean> list = new ArrayList<TransQuotSelBean>();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloCode(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")) + checkData((String) row.get("updation_history")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerCode(checkData((String) row.get("payer")));
				lTransQuotBean.setQuotationType((checkData((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setPayerAddress(checkData((String) row.get("payeraddress")));
				lTransQuotBean.setMloAddress(checkData((String) row.get("mloaddress")));
				lTransQuotBean.setOldQuotation(checkData((String) row.get("old_quotation_no")));
				lTransQuotBean.setMlo(checkData(String.valueOf(row.get("mlo_code"))));
				lTransQuotBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lTransQuotBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
				if(!lTransQuotBean.getOldQuotation().isEmpty()){
					lTransQuotBean.setCreatedby(checkData((String) row.get("ratereq_create_by")).isEmpty()?
							checkData((String) row.get("CREATED_BY")):checkData((String) row.get("ratereq_create_by")));
					lTransQuotBean.setCreateddt(checkData((String) row.get("ratereq_create_dt")).isEmpty()?
							checkData((String) row.get("CREATED_DT")):checkData((String) row.get("ratereq_create_dt")) );
					lTransQuotBean.setApprovedby(checkData((String) row.get("CREATED_BY")));
					lTransQuotBean.setApproveDate(checkData((String) row.get("CREATED_DT")));
				}	
				lTransQuotBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lTransQuotBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));
				lTransQuotBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("all_in_rate"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setIsprivate(Boolean.valueOf(checkData(String.valueOf(row.get("is_private"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setPhcPayer(checkData((String) row.get("phcpayername")));
				
			}
			getQuotationDetails(quotation, lTransQuotBean,mbean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	public void getQuotationDetails(String quotation, TransQuotSelBean bean, MLOWiseQuotationBean mbean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TransQuotSelBean> list = new ArrayList<TransQuotSelBean>();
		try {
			String validTo = checkData(mbean.getValidTo());
			String pol = checkData(mbean.getPol());
			String pod = checkData(mbean.getPod());
			String payer = checkData(mbean.getPayerCode());
			String validFrom = checkData(mbean.getValidFrom());
			String wherecondition = "";

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and valid_till <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " and a.pol in ('" + pol + "')";
			}
			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and VALID_FROM >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " and a.pod in ('" + pod + "')";
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.fetchPortPairView +wherecondition+"  order by a.qpp_id", new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lTransQuotBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lTransQuotBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lTransQuotBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lTransQuotBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lTransQuotBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lTransQuotBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));	
				ArrayList pot = getQuotationPot(quotation, lTransQuotBean);

				ArrayList hanson = quotationsumCharges(quotation, lTransQuotBean, i, pot);

				ArrayList head = headingCharges(quotation, lTransQuotBean, i, pot);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				lTransQuotBean.setHeading(head);

				list.add(lTransQuotBean);
				TransQuotSelBean be = new TransQuotSelBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotSelBean> rowd = new ArrayList<TransQuotSelBean>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	private ArrayList headingCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		String head = lTransQuotBean.getPol();
		result.add("TOTAL");
		if (pot.size() == 0) {
			head = lTransQuotBean.getPol() + "-" + lTransQuotBean.getPod();
		} else {
			HashMap map = (HashMap) pot.get(0);
			head = lTransQuotBean.getPol() + "-" + map.get("pot");
		}

		result.add(head);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			if (i == pot.size() - 1) {
				HashMap map = (HashMap) pot.get(i);
				head = map.get("pot") + "-" + lTransQuotBean.getPod();
			} else {
				HashMap map1 = (HashMap) pot.get(j - 1);
				HashMap map2 = (HashMap) pot.get(j);
				head = map1.get("pot") + "-" + map2.get("pot");
			}

			result.add(head);
		}

		return result;

	}
	private ArrayList quotationsumCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = getQuotationHandSon(quotation, lTransQuotBean);
		map.put("handsonresult" + chargedet, list);
		result.add(list);

		list = viewQuotationHandSon(quotation, lTransQuotBean, 1);
		// map.put("handson0" + chargedet, list);

		result.add(list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = viewQuotationHandSon(quotation, lTransQuotBean, i + 2);
			map.put("handson" + j + chargedet, list);
			result.add(list);
		}

		return result;

	}
	public ArrayList viewQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean, int transId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
			HashMap map = new HashMap();
			if (lTransQuotBean.getTermsofshipment().equals("FIFO")) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_CHARGES_SUR, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
						String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					hanson.add(map);
				}
			} else {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_CHARGES_FICY, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
								String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					hanson.add(map);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList getQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			List<Map<String, Object>> crows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationChargesQuery, new Object[] { quotation,
					lTransQuotBean.getQpp_id() });
			for (Map row : crows) {
				HashMap map = new HashMap();

				map = new HashMap();
				surname = (String) row.get("sur_name");
				if (checkData(String.valueOf(row.get("sur_name"))).equals("OF")) {
					surname = "TOTAL T/S THC AND OF";

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

					} else {
						map.put("Type", surname);
						map.put("M20", convertNullDouble(String.valueOf(row.get("M20"))));
						map.put("M40", convertNullDouble(String.valueOf(row.get("M40"))));
						map.put("M45", convertNullDouble(String.valueOf(row.get("M45"))));
						map.put("D45", convertNullDouble(String.valueOf(row.get("D45"))));
						map.put("D20", convertNullDouble(String.valueOf(row.get("D20"))));
						map.put("D40", convertNullDouble(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				} else {

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {

						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {

						map.put("Type", surname);
						map.put("M20", convertNullDouble(String.valueOf(row.get("M20"))));
						map.put("M40", convertNullDouble(String.valueOf(row.get("M40"))));
						map.put("M45", convertNullDouble(String.valueOf(row.get("M45"))));
						map.put("D45", convertNullDouble(String.valueOf(row.get("D45"))));
						map.put("D20", convertNullDouble(String.valueOf(row.get("D20"))));
						map.put("D40", convertNullDouble(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				}

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	public ArrayList getQuotationPot(String quotation, TransQuotSelBean lTransQuotBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList pot = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationPot,
					new Object[] { quotation, lTransQuotBean.getQpp_id() });
			for (Map row : rows) {
				HashMap map = new HashMap();
				map.put("pot", row.get("POT"));
				pot.add(map);
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return pot;
	}

	public List<QuotationBean> getQuotationSummary(String quotation, MLOWiseQuotationBean bean) {
		List<QuotationBean> list = new ArrayList<QuotationBean>();
		QuotationBean lQuotationBean = new QuotationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(quotation);
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setMloCode(checkData((String) row.get("mlo_short_name")) + "-" + checkData((String) row.get("mlo_name")));
				lQuotationBean.setCurrencyCode(checkData("USD"));
				lQuotationBean.setExchangeRate(checkData("1"));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setAddress(checkData((String) row.get("mloaddress")));
			}
			getQuotationDetails(quotation, lQuotationBean, bean);
			list.add(lQuotationBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void getQuotationDetails(String quotation, QuotationBean bean, MLOWiseQuotationBean mbean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<QuotationBean> list = new ArrayList<QuotationBean>();
		try {

			String validTo = checkData(mbean.getValidTo());
			String pol = checkData(mbean.getPol());
			String pod = checkData(mbean.getPod());
			String payer = checkData(mbean.getPayerCode());
			String validFrom = checkData(mbean.getValidFrom());
			String wherecondition = "";

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and valid_till <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " and a.pol in ('" + pol + "')";
			}
			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and VALID_FROM >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " and a.pod in ('" + pod + "')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(a.shipper_id)  LIKE  '%" + payer + "%'  )";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MLOWiseQuotationQueryUtil.fetchPortPairView + wherecondition
					+ " order by a.qpp_id", new Object[] { quotation });

			for (Map row : rows) {

				QuotationBean lQuotationBean = new QuotationBean();
				lQuotationBean.setQpp_id(Integer.parseInt(checkData(String.valueOf(row.get("qpp_id")))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector")));
				lQuotationBean.setSectorName(checkData((String) row.get("sector_name")));
				lQuotationBean.setPayerCode(checkData((String) row.get("payer")) + "-" + checkData((String) row.get("payername")));
				lQuotationBean.setPayment(checkData((String) row.get("location")));
				lQuotationBean.setTermsofshipment(checkData((String) row.get("TERMS_OF_SHIPMENT")));
				lQuotationBean.setAddress(checkData((String) row.get("payeraddress")));

				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				ArrayList hanson = getQuotationHandSon(quotation, lQuotationBean);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				QuotationBean be = new QuotationBean();
				be.setChargesDetails(list);
				ArrayList<QuotationBean> rowd = new ArrayList<QuotationBean>();
				rowd.add(be);
				bean.setCharges(rowd);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public ArrayList getQuotationHandSon(String quotation, QuotationBean lQuotationBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(QuotationQueryUtil.GET_CHARGES_SUR,
					new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();
				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));
				hanson.add(map);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	private HashMap fetchCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.quotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), String.valueOf(row.get("value")).trim());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	public String checkData(String value) {
		value = value == null || value.isEmpty() ? "" : value;
		return value;
	}
	public double getDoubleData(String value) {
		double val=0.0;
		try {

			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0: Double.parseDouble(value);

			 
		} catch (Exception e) {

			return 0.0;
		}

		return val;
	}
	private Double convertNullDouble(String value) {
		Double result = 0.0;
		try {
			if (!value.trim().equals("null") && value != null) {
				result = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return result;
		}
		return result;
	}
}
