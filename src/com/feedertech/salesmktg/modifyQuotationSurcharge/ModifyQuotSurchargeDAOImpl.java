package com.feedertech.salesmktg.modifyQuotationSurcharge;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;

@Repository
public class ModifyQuotSurchargeDAOImpl implements ModifyQuotSurchargeDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ModifyQuotSurchargeDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<ModifyQuotSurchargeBean> getSurcharges() {
		List<ModifyQuotSurchargeBean> lGRIBean = new ArrayList<>();
		try {
			lGRIBean = jdbcTemplate.query(ModifyQuotSurchargeQueryUtil.getSurcharge, new BeanPropertyRowMapper<>(ModifyQuotSurchargeBean.class));

		} catch (Exception e) {
			//LOGGER.error("Error in getTransQuotList", e);
		}
		return lGRIBean;
	}

	@Override
	public ArrayList getquotationsRecords(ModifyQuotSurchargeBean bean) {
		ArrayList<ModifyQuotSurchargeBean> detailList = new ArrayList<>();
		String bulkeditquery1 = ModifyQuotSurchargeQueryUtil.GET_BULK_DATA;
		try {

			if (bean.getSector() != null && !bean.getSector().isEmpty()) {
				bean.setSector(bean.getSector().contains(",") ? bean.getSector().replaceAll(",", "','") : bean.getSector());
				bulkeditquery1 = bulkeditquery1 + " and sector  in( '" + bean.getSector() + "')";
			}
			
			if (bean.getPolIso() != null && !bean.getPolIso().isEmpty()) {
				bulkeditquery1 = bulkeditquery1 + " and get_port_iso(pol) ='" + bean.getPolIso() + "' ";
			}
			
			if (bean.getPol() != null && !bean.getPol().isEmpty()) {
				bean.setPol(bean.getPol().contains(",") ? bean.getPol().replaceAll(",", "','") : bean.getPol());
				bulkeditquery1 = bulkeditquery1 + " and pol  in( '" + bean.getPol() + "')";
			}
			
			if (bean.getPodIso() != null && !bean.getPodIso().isEmpty()) {
				bulkeditquery1 = bulkeditquery1 + " and get_port_iso(pod) ='" + bean.getPodIso() + "' ";
			}
			
			if (bean.getPod() != null && !bean.getPod().isEmpty()) {
				bean.setPod(bean.getPod().contains(",") ? bean.getPod().replaceAll(",", "','") : bean.getPod());
				bulkeditquery1 = bulkeditquery1 + " and pod in('" + bean.getPod() + "')";
			}
			
			if(bean.getQuotationType() !=null && !bean.getQuotationType().isEmpty() ) {
				bulkeditquery1 = bulkeditquery1 + " and h.quotation_type='" + bean.getQuotationType() + "' ";
			}
			
			if(bean.getCategory()!=null && !bean.getCategory().isEmpty() && (bean.getCust() ==null || bean.getCust().isEmpty()) ) {
				bulkeditquery1 = bulkeditquery1 + " and mlo_id in(select mlo_code from mlo_master smm where smm.mlo_category = '" + bean.getCategory() + "')";
			}
			
			if(bean.getCust() !=null && !bean.getCust().isEmpty()) {
				bean.setCust(bean.getCust().contains(",") ? bean.getCust().replaceAll(",", "','") : bean.getCust());
				bulkeditquery1 = bulkeditquery1 + " and mlo_code in('" + bean.getCust() + "')";
			}
			
			bulkeditquery1 = bulkeditquery1 + "  and H.active='Y' and  VALID_from::date= to_date(?,'dd/mm/yyyy')  and  VALID_TILL::date= to_date(?,'dd/mm/yyyy')  "
					+ " group by H.quotation_no,mlo_id,m.mlo_category,get_company(mlo_id) ,get_company(coalesce(D.shipper_id,H.shipper_id)) ,sector_code,sector_name,pol,pod,D.QPP_ID,d.valid_from,d.valid_till ) select * from a where surcharge not like '%"+bean.getSurcharge()+"%'";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(bulkeditquery1+" ORDER BY quotation_no DESC", new Object[] { bean.getValidFrom(),bean.getValidTo() });
			System.out.println(bulkeditquery1);
			for (Map row : rows) {
				ModifyQuotSurchargeBean quotation = new ModifyQuotSurchargeBean();
				quotation.setQuotationNo(String.valueOf(row.get("quotation_no")));
				String mlo_CODE = String.valueOf(row.get("mloname"));
				quotation.setMlo(mlo_CODE);
				quotation.setPayer(String.valueOf(row.get("payerName")));
				quotation.setValidfromDate(String.valueOf(row.get("validFrom")));
				quotation.setValidtillDate(String.valueOf(row.get("validTill")));
				quotation.setServiceCode(String.valueOf(row.get("sector_code")));
				quotation.setServiceName(String.valueOf(row.get("sector_name")));
				quotation.setPol(String.valueOf(row.get("pol")));
				quotation.setPod(String.valueOf(row.get("pod")));
				quotation.setQppid(String.valueOf(row.get("QPP_ID")));
				quotation.setSurcharge(bean.getSurcharge());

				detailList.add(quotation);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return detailList;
	}
	
	@Override
	public ArrayList getquotationsRecordsForModify(ModifyQuotSurchargeBean bean) {
		ArrayList<ModifyQuotSurchargeBean> detailList = new ArrayList<>();
		String bulkeditquery1 = ModifyQuotSurchargeQueryUtil.GET_BULK_DATA_FOR_MODIFY;
		try {

			if (bean.getSector() != null && !bean.getSector().isEmpty()) {
				bean.setSector(bean.getSector().contains(",") ? bean.getSector().replaceAll(",", "','") : bean.getSector());
				bulkeditquery1 = bulkeditquery1 + " and sector  in( '" + bean.getSector() + "')";
			}
			
			if (bean.getPolIso() != null && !bean.getPolIso().isEmpty()) {
				bulkeditquery1 = bulkeditquery1 + " and get_port_iso(pol) ='" + bean.getPolIso() + "' ";
			}
			
			if (bean.getPol() != null && !bean.getPol().isEmpty()) {
				bean.setPol(bean.getPol().contains(",") ? bean.getPol().replaceAll(",", "','") : bean.getPol());
				bulkeditquery1 = bulkeditquery1 + " and pol  in( '" + bean.getPol() + "')";
			}
			
			if (bean.getPodIso() != null && !bean.getPodIso().isEmpty()) {
				bulkeditquery1 = bulkeditquery1 + " and get_port_iso(pod) ='" + bean.getPodIso() + "' ";
			}
			
			if (bean.getPod() != null && !bean.getPod().isEmpty()) {
				bean.setPod(bean.getPod().contains(",") ? bean.getPod().replaceAll(",", "','") : bean.getPod());
				bulkeditquery1 = bulkeditquery1 + " and pod in('" + bean.getPod() + "')";
			}
			
			if(bean.getQuotationType() !=null && !bean.getQuotationType().isEmpty() ) {
				bulkeditquery1 = bulkeditquery1 + " and h.quotation_type='" + bean.getQuotationType() + "' ";
			}
			
			if(bean.getCategory()!=null && !bean.getCategory().isEmpty() && (bean.getCust() ==null || bean.getCust().isEmpty()) ) {
				bulkeditquery1 = bulkeditquery1 + " and mlo_code in(select mlo_code from mlo_master smm where smm.mlo_category = '" + bean.getCategory() + "')";
			}
			
			if(bean.getCust() !=null && !bean.getCust().isEmpty()) {
				bean.setCust(bean.getCust().contains(",") ? bean.getCust().replaceAll(",", "','") : bean.getCust());
				bulkeditquery1 = bulkeditquery1 + " and mlo_code in('" + bean.getCust() + "')";
			}
			
			bulkeditquery1 = bulkeditquery1 + "  and H.active='Y' and  VALID_from::date= to_date(?,'dd/mm/yyyy')  and  VALID_TILL::date= to_date(?,'dd/mm/yyyy')   ORDER BY h.quotation_no DESC";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(bulkeditquery1, new Object[] { bean.getSurcharge(),bean.getValidFrom(),bean.getValidTo() });
			System.out.println(bulkeditquery1);
			for (Map row : rows) {
				ModifyQuotSurchargeBean quotation = new ModifyQuotSurchargeBean();
				quotation.setQuotationNo(String.valueOf(row.get("quotation_no")));
				String mlo_CODE = String.valueOf(row.get("mloname"));
				quotation.setMlo(mlo_CODE);
				quotation.setPayer(String.valueOf(row.get("payerName")));
				quotation.setValidfromDate(String.valueOf(row.get("validFrom")));
				quotation.setValidtillDate(String.valueOf(row.get("validTill")));
				quotation.setServiceCode(String.valueOf(row.get("sector_code")));
				quotation.setServiceName(String.valueOf(row.get("sector_name")));
				quotation.setPol(String.valueOf(row.get("pol")));
				quotation.setPod(String.valueOf(row.get("pod")));
				quotation.setQppid(String.valueOf(row.get("QPP_ID")));
				quotation.setSurcharge(bean.getSurcharge());

				detailList.add(quotation);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return detailList;
	}
	
	@Override
	
	public ArrayList getDefaultList(ModifyQuotSurchargeBean bean) {
		ArrayList<ModifyQuotSurchargeBean> detailList = new ArrayList<>();
		String bulkeditquery1 = ModifyQuotSurchargeQueryUtil.GET_DEFAULT_LIST;
		try {
			if (bean.getSector() != null && !bean.getSector().isEmpty()) {
				bean.setSector(bean.getSector().contains(",") ? bean.getSector().replaceAll(",", "','") : bean.getSector());
				bulkeditquery1 = bulkeditquery1 + " and sector  in( '" + bean.getSector() + "')";
			}
			
			if (bean.getPolIso() != null && !bean.getPolIso().isEmpty()) {
				bulkeditquery1 = bulkeditquery1 + " and get_port_iso(pol) ='" + bean.getPolIso() + "' ";
			}
			
			if (bean.getPol() != null && !bean.getPol().isEmpty()) {
				bean.setPol(bean.getPol().contains(",") ? bean.getPol().replaceAll(",", "','") : bean.getPol());
				bulkeditquery1 = bulkeditquery1 + " and pol  in( '" + bean.getPol() + "')";
			}
			
			if (bean.getPodIso() != null && !bean.getPodIso().isEmpty()) {
				bulkeditquery1 = bulkeditquery1 + " and get_port_iso(pod) ='" + bean.getPodIso() + "' ";
			}
			
			if (bean.getPod() != null && !bean.getPod().isEmpty()) {
				bean.setPod(bean.getPod().contains(",") ? bean.getPod().replaceAll(",", "','") : bean.getPod());
				bulkeditquery1 = bulkeditquery1 + " and pod in('" + bean.getPod() + "')";
			}
			
			if(bean.getQuotationType() !=null && !bean.getQuotationType().isEmpty() ) {
				bulkeditquery1 = bulkeditquery1 + " and h.quotation_type='" + bean.getQuotationType() + "' ";
			}
			
			if(bean.getCategory()!=null && !bean.getCategory().isEmpty() && (bean.getCust() ==null || bean.getCust().isEmpty()) ) {
				bulkeditquery1 = bulkeditquery1 + " and mlo_code in(select mlo_code from mlo_master smm where smm.mlo_category = '" + bean.getCategory() + "')";
			}
			
			if(bean.getCust() !=null && !bean.getCust().isEmpty()) {
				bean.setCust(bean.getCust().contains(",") ? bean.getCust().replaceAll(",", "','") : bean.getCust());
				bulkeditquery1 = bulkeditquery1 + " and mlo_code in('" + bean.getCust() + "')";
			}
			bulkeditquery1 = bulkeditquery1 + " and H.active='Y'  and  VALID_from::date= to_date(?,'dd/mm/yyyy')  and  VALID_TILL::date= to_date(?,'dd/mm/yyyy')  group by pol,pod,Q.m20,Q.m40,Q.m45,Q.d20,Q.d40,Q.d45";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(bulkeditquery1, new Object[] { bean.getSurcharge(),bean.getValidFrom(),bean.getValidTo()  });
			System.out.println(bulkeditquery1);
			for (Map row : rows) {
				ModifyQuotSurchargeBean quotation = new ModifyQuotSurchargeBean();
				quotation.setQuotationNo(String.valueOf(row.get("quotationNo")));
				quotation.setPol(String.valueOf(row.get("pol")));
				quotation.setPod(String.valueOf(row.get("pod")));
				quotation.setM20(checkDoubleData(String.valueOf(row.get("m20"))));
				quotation.setM40(checkDoubleData(String.valueOf(row.get("m40"))));
				quotation.setM45(checkDoubleData(String.valueOf(row.get("m45"))));
				quotation.setD20(checkDoubleData(String.valueOf(row.get("d20"))));
				quotation.setD40(checkDoubleData(String.valueOf(row.get("d40"))));
				quotation.setD45(checkDoubleData(String.valueOf(row.get("d45"))));
				detailList.add(quotation);
			}
			
		} catch (Exception e) {
           e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0225","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return detailList;
	}

	@Transactional
	@Override
	public ModifyQuotSurchargeResultBean increaseQuotSurcharges(ModifyQuotSurchargeBean lbean) throws Exception{
		ModifyQuotSurchargeResultBean rsBean = new ModifyQuotSurchargeResultBean();
		rsBean.setSuccess(false);
		try {
			HashMap<String, String> container = getContainer();
			Set<String> keys = container.keySet();
			ArrayList list = lbean.getContainerCharges();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String quoteNo = "";
			for (int i = 1; i < list.size(); i++) {
				HashMap contMap = (HashMap) list.get(0);
				HashMap bean = (HashMap) list.get(i);
				quoteNo = quoteNo.isEmpty()? (String) bean.get("quotationNo"): quoteNo+","+bean.get("quotationNo");
			}
			Integer invCount=jdbcTemplate.queryForObject(ModifyQuotSurchargeQueryUtil.Check_inv_count,new Object[]{quoteNo },Integer.class);
			if(invCount==0) {
				for (int i = 1; i < list.size(); i++) {
					HashMap contMap = (HashMap) list.get(0);
					HashMap bean = (HashMap) list.get(i);
					int delete = jdbcTemplate.update(ModifyQuotSurchargeQueryUtil.DELETE_CHARGES, new Object[] { bean.get("quotationNo"), Integer.parseInt(String.valueOf(bean.get("qppid"))), bean.get("surcharge")});

					String validFrom = (String) contMap.get("validFrom");
					String validTo = (String) contMap.get("validTo");
					
					double quantityValue_M20 = checkDoubleData(String.valueOf(contMap.get("M20")).equals("NIL")?"-1":String.valueOf(contMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(contMap.get("M40")).equals("NIL")?"-1":String.valueOf(contMap.get("M40")));
					double quantityValue_M45 = checkDoubleData(String.valueOf(contMap.get("M45")).equals("NIL")?"-1":String.valueOf(contMap.get("M45")));
					double quantityValue_D20 = checkDoubleData(String.valueOf(contMap.get("D20")).equals("NIL")?"-1":String.valueOf(contMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(contMap.get("D40")).equals("NIL")?"-1":String.valueOf(contMap.get("D40")));
					double quantityValue_D45 = checkDoubleData(String.valueOf(contMap.get("D45")).equals("NIL")?"-1":String.valueOf(contMap.get("D45")));

					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;
					String remarksold=jdbcTemplate.queryForObject(ModifyQuotSurchargeQueryUtil.remarksOld,new Object[]{bean.get("quotationNo"),Integer.parseInt(String.valueOf(bean.get("qppid")))},String.class);
					String remarksnew=(String)contMap.get("remarks");
				    String finalremarks=remarksold.concat(remarksnew);  

					jdbcTemplate.update(QuotationQueryUtil.insertQuotationChargesQuery_New, new Object[] { bean.get("quotationNo"), Integer.parseInt(String.valueOf(bean.get("qppid"))), bean.get("surcharge"),
							quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
							quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
							quantityValue_RI40, Integer.parseInt(String.valueOf(bean.get("qppid"))), null});
					
					if (!userId.isEmpty()) {
						updatequotationvaliddates(userId, (String) bean.get("quotationNo"), Integer.parseInt(String.valueOf(bean.get("qppid"))),validFrom, validTo,finalremarks+contMap.get("dateOfModification"));
						jdbcTemplate.update(ModifyQuotSurchargeQueryUtil.Modify_quote_log, new Object[] { contMap.get("operation"),bean.get("quotationNo"), Integer.parseInt(String.valueOf(bean.get("qppid"))), bean.get("surcharge"),
								bean.get("quotationNo"), contMap.get("dateOfModification"),userId,remarksnew });
					}
				}
				rsBean.setSuccess(true);
			}else {
				String invoicedQuotes=jdbcTemplate.queryForObject(ModifyQuotSurchargeQueryUtil.get_invoiced_quotes,new Object[]{quoteNo },String.class);
				rsBean.setMessage("Following quotes are utilized for invoicing!\n\n"+invoicedQuotes);
				rsBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			rsBean.setSuccess(false);
			throw e;
		}
		return rsBean;
	}
	
	@Transactional
	@Override
	public ModifyQuotSurchargeResultBean grincreamentCreateNew(ModifyQuotSurchargeBean lbean) throws Exception{
		ModifyQuotSurchargeResultBean rsBean = new ModifyQuotSurchargeResultBean();
		rsBean.setSuccess(false);
		try {
			HashMap<String, String> container = getContainer();
			Set<String> keys = container.keySet();
			ArrayList list = lbean.getContainerCharges();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<ModifyQuotSurchargeBean> quotList = new ArrayList<>();
			ModifyQuotSurchargeBean nb = new ModifyQuotSurchargeBean();
			for (int i = 1; i < list.size(); i++) {
				nb = new ModifyQuotSurchargeBean();
				HashMap contMap = (HashMap) list.get(0);
				HashMap bean = (HashMap) list.get(i);
//				int delete = jdbcTemplate.update(ModifyQuotSurchargeQueryUtil.DELETE_CHARGES, new Object[] { bean.get("quotationNo"), Integer.parseInt(String.valueOf(bean.get("qppid"))), bean.get("surcharge")});
				String newQuoteNo =jdbcTemplate.queryForObject(ModifyQuotSurchargeQueryUtil.New_quote_creation_with_modified_Charge,new Object[]{bean.get("quotationNo"),Integer.parseInt(String.valueOf(bean.get("qppid"))),userId,bean.get("surcharge") },String.class);

				String validFrom = (String) contMap.get("validFrom");
				String validTo = (String) contMap.get("validTo");
				
				double quantityValue_M20 = checkDoubleData(String.valueOf(contMap.get("M20")).equals("NIL")?"-1":String.valueOf(contMap.get("M20")));
				double quantityValue_M40 = checkDoubleData(String.valueOf(contMap.get("M40")).equals("NIL")?"-1":String.valueOf(contMap.get("M40")));
				double quantityValue_M45 = checkDoubleData(String.valueOf(contMap.get("M45")).equals("NIL")?"-1":String.valueOf(contMap.get("M45")));
				double quantityValue_D20 = checkDoubleData(String.valueOf(contMap.get("D20")).equals("NIL")?"-1":String.valueOf(contMap.get("D20")));
				double quantityValue_D40 = checkDoubleData(String.valueOf(contMap.get("D40")).equals("NIL")?"-1":String.valueOf(contMap.get("D40")));
				double quantityValue_D45 = checkDoubleData(String.valueOf(contMap.get("D45")).equals("NIL")?"-1":String.valueOf(contMap.get("D45")));

				double quantityValue_OOG20 = 0.0;
				double quantityValue_OOG40 = 0.0;
				double quantityValue_R20 = 0.0;
				double quantityValue_R40 = 0.0;
				double quantityValue_RI20 = 0.0;
				double quantityValue_RI40 = 0.0;
				String remarksold=jdbcTemplate.queryForObject(ModifyQuotSurchargeQueryUtil.remarksOld,new Object[]{bean.get("quotationNo"),Integer.parseInt(String.valueOf(bean.get("qppid")))},String.class);
				String remarksnew=(String)contMap.get("remarks");
			    String finalremarks=remarksold.concat(remarksnew);  

				jdbcTemplate.update(QuotationQueryUtil.insertQuotationChargesQuery_New, new Object[] { newQuoteNo, Integer.parseInt(String.valueOf(bean.get("qppid"))), bean.get("surcharge"),
						quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
						quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
						quantityValue_RI40, Integer.parseInt(String.valueOf(bean.get("qppid"))), null});
				
				if (!userId.isEmpty()) {
					updatequotationvaliddates(userId, newQuoteNo, Integer.parseInt(String.valueOf(bean.get("qppid"))),validFrom, validTo,finalremarks+"~Modified");
					jdbcTemplate.update(ModifyQuotSurchargeQueryUtil.Modify_quote_log, new Object[] { contMap.get("operation"),bean.get("quotationNo"), Integer.parseInt(String.valueOf(bean.get("qppid"))) ,bean.get("surcharge"),
							newQuoteNo, contMap.get("dateOfModification"),userId,remarksnew });
				}
				nb.setOldQuotationNo(bean.get("quotationNo").toString());
				nb.setQuotationNo(newQuoteNo);
				quotList.add(nb);
			}
			rsBean.setSuccess(true);
			rsBean.setlGRIBean(quotList);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return rsBean;
	}
	
	public double checkDoubleData(String value) {
		double val=0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 :Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public void updatequotationvaliddates(String userId, String quotation, int qpp_id,String validFrom, String validTo,String finalremarks) {
		jdbcTemplate.update(ModifyQuotSurchargeQueryUtil.bulkupdatesquerysur, new Object[] { finalremarks,validFrom,validTo, quotation, qpp_id});

		jdbcTemplate.update(ModifyQuotSurchargeQueryUtil.updatesurwiseRemarks, new Object[] { userId, validTo, userId, quotation });
	}

	public HashMap<String, String> getContainer() {
		HashMap<String, String> map = new HashMap<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ModifyQuotSurchargeQueryUtil.containerQuery);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("container_type")), String.valueOf(row.get("container_type_id")));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return map;
	}
	
@Override
	public List<ModifyQuotSurchargeBean> getCustomerList(String category) {
		
		List<ModifyQuotSurchargeBean> lModifyQuotSurchargeBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ModifyQuotSurchargeQueryUtil.category, new Object[] { category });
			for (Map row : rows) {
				ModifyQuotSurchargeBean bean = new ModifyQuotSurchargeBean();
				bean.setId((String) row.get("mlo_code"));
				bean.setText((String) row.get("mlo_name"));
				bean.setMloname((String) row.get("mlo_name"));
				lModifyQuotSurchargeBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lModifyQuotSurchargeBean;
	}
	
}
