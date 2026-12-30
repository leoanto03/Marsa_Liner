package com.feedertech.finance.invoice.df;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.dfPurchaseLoad.DFPurchaseLoadQueryutil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;


@Repository
public class DFDAOImpl implements DFDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Value("${file.upload.dfabsolutePath}")
	private String dfPath;
	
	
	@Override
	public List<DFBean> gettfListBean(String formCode, String userId) throws CustomException { 
		List<DFBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		try {
			System.out.println(formCode);
			rows = jdbcTemplate.queryForList(DFQueryutil.DFListQuery, new Object[] {});
			for (Map row : rows) {
				DFBean objtfBean = new DFBean();
				objtfBean.setVoyage_id((String) row.get("voyage_id"));
				objtfBean.setSector_id((String) row.get("sector_id"));
				
				objtfBean.setStartport((String) row.get("startport"));
				objtfBean.setMlo((String) row.get("mlo"));
				objtfBean.setSlot((String) row.get("slot"));
				objtfBean.setSubslot((String) row.get("subslot"));
				objtfBean.setDueDate((String) row.get("dueDate"));
				objtfBean.setSaildate((String) row.get("saildate"));
				objtfBean.setQuotation_no((String) row.get("quotation_no"));
				purInvLstListBean.add(objtfBean);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return purInvLstListBean;
	}
	
	@Override
	public List<SelectivityBean> getinvoiceNoList() {
		List<SelectivityBean> invoicenoList = new ArrayList<>();
		try {

			invoicenoList = jdbcTemplate.query(DFQueryutil.INVIOCENO_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return invoicenoList;
	}
	
	@Override
	public DFResultBean addtf(DFBean objLpoListBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		DFResultBean objResultBean = new DFResultBean();
		try {
		
			int iTemp = jdbcTemplate.update(DFQueryutil.DFAddQuery, new Object[] { objLpoListBean.getVoyage_id(), objLpoListBean.getSector_id(), objLpoListBean.getStartport(),
					objLpoListBean.getMlo(), objLpoListBean.getSlot(), objLpoListBean.getSubslot(),
					objLpoListBean.getSaildate(), objLpoListBean.getQuotation_no(),userDetails.getUserId(),objLpoListBean.getRemarks(),objLpoListBean.getInvoice_no() });

			if (iTemp > 0) {
				objResultBean.setSuccess(true);

			}

			
		} catch(DuplicateKeyException e){
			e.printStackTrace();
		}

		return objResultBean;

	}
	
	@Override
	public List<CommonUtilityBean> getvoyageList(String vessel) {
		// TODO Auto-generated method stub
		List<CommonUtilityBean> voyage = new ArrayList<>();
		try {
			voyage = jdbcTemplate.query(DFQueryutil.sGetVoyage,new Object[] {vessel},new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return voyage;
	}

	@Override
	public List<CommonUtilityBean> getPortByVoyage(String voyage) {
		// TODO Auto-generated method stub
		List<CommonUtilityBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(DFQueryutil.sGetPort,new Object[] {voyage},new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public DFResultBean getViewLoadingSummaryDetails(DFBean bean) {
		// TODO Auto-generated method stub
		DFResultBean beanNew = new DFResultBean();
		List<DFBean> beanList = new ArrayList<>();
		try {
			
			String wherecondi = "";
			
			if (!"".equals(bean.getSectorid()) && bean.getSectorid() != null) {

				wherecondi = wherecondi + " and a.sectorid = '" + bean.getSectorid() + "'";

			}

			if (!"".equals(bean.getVessel()) && bean.getVessel() != null) {

				wherecondi = wherecondi + " and a.vessel = '" + bean.getVessel() + "'";

			}

			if (!"".equals(bean.getVoyageid()) && bean.getVoyageid() != null) {

				wherecondi = wherecondi + " and a.voyageid ='" + bean.getVoyageid() + "'";

			}
			
//			if (!"".equals(bean.getPol()) && bean.getPol() != null) {
//
//				wherecondi = wherecondi + " and df.pol ='" + bean.getPol() + "'";
//
//			}
			
			if (!"".equals(bean.getMlo()) && bean.getMlo() != null) {

				wherecondi = wherecondi + " and a.mlo ='" + bean.getMlo() + "'";

			}
			
			if (!"".equals(bean.getSaildate()) && bean.getSaildate() != null) {

				wherecondi = wherecondi + " and a.dfsailingdate::date = to_date('" + bean.getSaildate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getFromDate()) && bean.getFromDate() != null) {

				wherecondi = wherecondi + " and a.dfsailingdate::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getToDate()) && bean.getToDate() != null) {

				wherecondi = wherecondi + " and a.dfsailingdate::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getWeek()) && bean.getWeek() != null) {

				wherecondi = wherecondi + " and a.dfsailingdate >= (select min(w_start_date) from week_date where week_no = '"+bean.getWeek()+"' and fin_year_id = to_char(a.dfsailingdate,'yyyy')) and a.dfsailingdate <= (select max(w_end_date) from week_date where week_no = '"+bean.getWeek()+"' and fin_year_id = to_char(a.dfsailingdate,'yyyy')) ";

			}
			
			if(bean.getRemarks().equalsIgnoreCase("Filter")) {
				System.out.println(DFQueryutil.VIEW_FIlter_LIST + " " + wherecondi);
				beanList = jdbcTemplate.query(DFQueryutil.VIEW_FIlter_LIST + " " + wherecondi ,new BeanPropertyRowMapper<>(DFBean.class));
				
			} else {
				System.out.println(DFQueryutil.VIEW_LIST);
				beanList = jdbcTemplate.query(DFQueryutil.VIEW_LIST,new BeanPropertyRowMapper<>(DFBean.class));
			}
						
//			if(bean.getInvoiced().equalsIgnoreCase("Y")) {
//			System.out.println(DFQueryutil.VIEW_LIST + " " + wherecondi + "order by quotation_no asc");
//			beanList = jdbcTemplate.query(DFQueryutil.VIEW_LIST + " " + wherecondi + "order by quotation_no asc",new BeanPropertyRowMapper<>(DFBean.class));
//			}else {
//				System.out.println(DFQueryutil.VIEW_LIST_non_invoiced + " " + wherecondi );
//				beanList = jdbcTemplate.query(DFQueryutil.VIEW_LIST_non_invoiced + " " + wherecondi,new BeanPropertyRowMapper<>(DFBean.class));
//			}
			beanNew.setTfList(beanList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}

	@Override
	public String getPayerName(String quotation_no,char refId) {
		// TODO Auto-generated method stub
		String custpayerName = "";
		try {
			if (refId == 'P') {
				List<Map<String, Object>> row = jdbcTemplate.queryForList(DFQueryutil.GetPayer, new Object[] { quotation_no });
				for (Map rows : row) {
					custpayerName = (String) rows.get("acct_head_code");
				}
			} else if (refId == 'C') {
				List<Map<String, Object>> row = jdbcTemplate.queryForList(DFQueryutil.GetMlo, new Object[] { quotation_no });
				for (Map rows : row) {
					custpayerName = (String) rows.get("mlo_code");
				}
			}
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return custpayerName;
	}

	@Override
	public DFResultBean viewLoading(DFBean bean) {
		// TODO Auto-generated method stub
		DFResultBean beanNew = new DFResultBean();
		List<DFBean> beanList = new ArrayList<>();
		List<DFBean> beanList1 = new ArrayList<>();
		List<DFBean> beanList2 = new ArrayList<>();
		List<DFBean> beanList3 = new ArrayList<>();
		List<DFBean> invList = new ArrayList<>();
		List<DFBean> invList1 = new ArrayList<>();
		List<DFBean> invList2 = new ArrayList<>();
		List<DFBean> invList3 = new ArrayList<>();
		List<DFBean> exinvList = new ArrayList<>();
		List<DFBean> exinvList1 = new ArrayList<>();
		List<DFBean> exinvList2 = new ArrayList<>();
		List<DFBean> exinvList3 = new ArrayList<>();
		String saildt1 = "",saildt2 = "", saildt3 = "", saildt4 = "";
		
		double amt = 0;
		
		try {
			
			System.out.println(DFQueryutil.VIEW_Load_LIST);
			
			if(bean.getSubslot().equalsIgnoreCase("BOX")){
				
				beanList = jdbcTemplate.query(DFQueryutil.VIEW_Load_LIST_BOX_SAGT_INIXE,new Object[] { bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
				
				beanList1 = jdbcTemplate.query(DFQueryutil.VIEW_Load_LIST_BOX_INIXE_SAGT,new Object[] { bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
				
				beanList2 = jdbcTemplate.query(DFQueryutil.VIEW_Load_LIST_BOX_SAGT_INCOK,new Object[] { bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
				
				beanList3 = jdbcTemplate.query(DFQueryutil.VIEW_Load_LIST_BOX_INCOK_SAGT,new Object[] { bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
				
				
				invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_JV_APPROVED_SAGT_INIXE,new Object[] { bean.getSubslot(),bean.getVoyageid()},new BeanPropertyRowMapper<>(DFBean.class));
				invList1 = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_JV_APPROVED_INIXE_SAGT,new Object[] { bean.getSubslot(),bean.getVoyageid()},new BeanPropertyRowMapper<>(DFBean.class));
				invList2 = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_JV_APPROVED_SAGT_INCOK,new Object[] { bean.getSubslot(),bean.getVoyageid()},new BeanPropertyRowMapper<>(DFBean.class));
				invList3 = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_JV_APPROVED_INCOK_SAGT,new Object[] { bean.getSubslot(),bean.getVoyageid()},new BeanPropertyRowMapper<>(DFBean.class));
				
				saildt1 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_SAGT_INIXE,new Object[] {bean.getVoyageid()}, String.class);
				saildt2 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_INIXE_SAGT,new Object[] {bean.getVoyageid()}, String.class);
				saildt3 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_SAGT_INCOK,new Object[] {bean.getVoyageid()}, String.class);
				saildt4 = jdbcTemplate.queryForObject(DFQueryutil.getsailDt_INCOK_SAGT,new Object[] {bean.getVoyageid()}, String.class);
				
				
//				"SAGT","INIXE"
				//provision - voyage / sector /validFrom /validTo
				if (invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_withSailDt_BOX_SAGT_INIXE, new Object[] {bean.getVoyageid(),bean.getVoyageid(),saildt1 },new BeanPropertyRowMapper<>(DFBean.class));
				}
				// Provision - sector / validFrom / validTo
				if (invList.isEmpty()) {
					invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2_withSailDt_BOX_SAGT_INIXE, new Object[] { bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(),saildt1},
							new BeanPropertyRowMapper<>(DFBean.class));
				}
				
				if(!invList.isEmpty()) {
				exinvList = jdbcTemplate.query(DFQueryutil.VIEW_EXC_LIST_SAGT_INIXE ,new Object[] {bean.getSubslot(),bean.getVoyageid(),invList.get(0).getQuotation_no()},new BeanPropertyRowMapper<>(DFBean.class));
				}
				
//				"INIXE","SAGT"
				//provision - voyage / sector /validFrom /validTo
				if (invList1.isEmpty()) {
					invList1 = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_withSailDt_BOX_INIXE_SAGT, new Object[] {bean.getVoyageid(),bean.getVoyageid(),saildt2 },new BeanPropertyRowMapper<>(DFBean.class));
				}
				// Provision - sector / validFrom / validTo
				if (invList1.isEmpty()) {
					invList1 = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2_withSailDt_BOX_INIXE_SAGT, new Object[] { bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(),saildt2},
							new BeanPropertyRowMapper<>(DFBean.class));
				}
				
				if (!invList1.isEmpty()) {
				exinvList1 = jdbcTemplate.query(DFQueryutil.VIEW_EXC_LIST_INIXE_SAGT ,new Object[] {bean.getSubslot(),bean.getVoyageid(),invList1.get(0).getQuotation_no()},new BeanPropertyRowMapper<>(DFBean.class));
				}
								
//				"SAGT","INCOK"
				//provision - voyage / sector /validFrom /validTo
				if (invList2.isEmpty()) {
					invList2 = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_withSailDt_BOX_SAGT_INCOK, new Object[] {bean.getVoyageid(),bean.getVoyageid(),saildt3 },new BeanPropertyRowMapper<>(DFBean.class));
				}
				// Provision - sector / validFrom / validTo
				if (invList2.isEmpty()) {
					invList2 = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2_withSailDt_BOX_SAGT_INCOK, new Object[] { bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(),saildt3},
							new BeanPropertyRowMapper<>(DFBean.class));
				}
				
				if (!invList2.isEmpty()) {
				exinvList2 = jdbcTemplate.query(DFQueryutil.VIEW_EXC_LIST_SAGT_INCOK ,new Object[] {bean.getSubslot(),bean.getVoyageid(),invList2.get(0).getQuotation_no()},new BeanPropertyRowMapper<>(DFBean.class));
				}
				
//				"INCOK","SAGT"				
				//provision - voyage / sector /validFrom /validTo
				if (invList3.isEmpty()) {
					invList3 = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_withSailDt_BOX_INCOK_SAGT, new Object[] {bean.getVoyageid(),bean.getVoyageid(),saildt4 },new BeanPropertyRowMapper<>(DFBean.class));
				}
				// Provision - sector / validFrom / validTo
				if (invList3.isEmpty()) {
					invList3 = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2_withSailDt_BOX_INCOK_SAGT, new Object[] { bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(),saildt4},
							new BeanPropertyRowMapper<>(DFBean.class));
				}
				
				if (!invList3.isEmpty()) {
				exinvList3 = jdbcTemplate.query(DFQueryutil.VIEW_EXC_LIST_INCOK_SAGT ,new Object[] {bean.getSubslot(),bean.getVoyageid(),invList3.get(0).getQuotation_no()},new BeanPropertyRowMapper<>(DFBean.class));
				}
				
//				System.out.println(invList.get(0).getQuotation_no());
//				for(int i=0;i<invList.size();i++) {
//				List<Map<String,Object>> row1 = jdbcTemplate.queryForList(DFQueryutil.VIEW_EXC_LIST,new Object[] {bean.getSubslot(),bean.getVoyageid(),invList.get(i).getQuotation_no()});
//				
//				for(Map row:row1) {
//					DFBean beanNew1 = new DFBean();
//					beanNew1.setQuotation_no(row.get("df_ex_quot_no").toString());
//					beanNew1.setProv_amount(Double.parseDouble(row.get("tot_excess_amt").toString()));
//					beanNew1.setExc_jv_number(row.get("jvno").toString());
//					
//					invList1.add(beanNew1);
//				}
//				}
				
				// When the list are empty '-' will be displayed.
				if(exinvList.isEmpty()) {
					DFBean checkBean = new DFBean();
					checkBean.setProv_amount(0);
					checkBean.setExc_jv_number("-");
					checkBean.setQuotation_no("");
					exinvList.add(checkBean);					
				}
				
				if(exinvList1.isEmpty()) {
					DFBean checkBean = new DFBean();
					checkBean.setProv_amount(0);
					checkBean.setExc_jv_number("-");
					checkBean.setQuotation_no("");
					exinvList1.add(checkBean);					
				}
				
				if(exinvList2.isEmpty()) {
					DFBean checkBean = new DFBean();
					checkBean.setProv_amount(0);
					checkBean.setExc_jv_number("-");
					checkBean.setQuotation_no("");
					exinvList2.add(checkBean);					
				}
				
				if(exinvList3.isEmpty()) {
					DFBean checkBean = new DFBean();
					checkBean.setProv_amount(0);
					checkBean.setExc_jv_number("-");
					checkBean.setQuotation_no("");
					exinvList3.add(checkBean);					
				}
				
			}else {
				
			beanList = jdbcTemplate.query(DFQueryutil.VIEW_Load_LIST,new Object[] { bean.getVoyageid(),bean.getCustomer() },new BeanPropertyRowMapper<>(DFBean.class));
			
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

			LocalDate minDate = beanList.stream()
				    .map((DFBean beanAF) -> LocalDate.parse(beanAF.getDfsailingdate(), formatter))
				    .min(Comparator.naturalOrder())
				    .orElse(null);
			
			String minDateStr = minDate.format(formatter);
			System.out.println("Minimum date as String: " + minDateStr);
			
			bean.setSaildate(minDateStr);
			beanNew.setUpdatedSailingDate(minDateStr);
			
			
			invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_JV_APPROVED,new Object[] { bean.getCustomer(),bean.getVoyageid()},new BeanPropertyRowMapper<>(DFBean.class));
			

			// quote - customer / voyage / sector /validFrom /validTo
//			if(invList.isEmpty()) {
//			invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_withSailDt,new Object[] { bean.getCustomer(),bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
//			}

            // quote - customer / voyage / sector
            if (invList.isEmpty()) {
             	invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST, new Object[] { bean.getCustomer(), bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
            }
			
		    //provision - customer / voyage / sector /validFrom /validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_withSailDt, new Object[] { bean.getCustomer(),bean.getVoyageid(),bean.getVoyageid(),bean.getSaildate() },new BeanPropertyRowMapper<>(DFBean.class));
			}
			// Provision - customer / sector / validFrom / validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_1_withSailDt,
						new Object[] { bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(), bean.getCustomer(), bean.getVoyageid(),bean.getSaildate() },
						new BeanPropertyRowMapper<>(DFBean.class));
			}
			// Provision - sector / validFrom / validTo
//			if (invList.isEmpty()) {
//				invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2_withSailDt, new Object[] { bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(),bean.getSaildate() },
//						new BeanPropertyRowMapper<>(DFBean.class));
//			}
			
			// provision - customer / voyage / sector
			if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST,new Object[] { bean.getCustomer(),bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
			}
			// quote - customer / sector
			if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_1,new Object[] { bean.getVoyageid(),bean.getVoyageid(),bean.getCustomer(),bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
			}
			// Provision - customer / sector
			if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_1,new Object[] { bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid(),bean.getCustomer(),bean.getVoyageid() },new BeanPropertyRowMapper<>(DFBean.class));
			}
			// quote - sector
//			if (invList.isEmpty()) {
//				invList = jdbcTemplate.query(DFQueryutil.VIEW_INV_LIST_2, new Object[] { bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid() }, new BeanPropertyRowMapper<>(DFBean.class));
//			}
//			// Provision - sector
//			if (invList.isEmpty()) {
//				invList = jdbcTemplate.query(DFQueryutil.VIEW_PRE_INV_LIST_2, new Object[] { bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid() }, new BeanPropertyRowMapper<>(DFBean.class));
//			}
			
			if(!invList.isEmpty()) {
			System.out.println(invList.get(0).getQuotation_no());
			List<Map<String,Object>> row1 = jdbcTemplate.queryForList(DFQueryutil.VIEW_EXC_LIST,new Object[] {bean.getCustomer(),bean.getVoyageid(),invList.get(0).getQuotation_no()});
			
			for(Map row:row1) {
				beanNew.setProvamt(Double.parseDouble(row.get("tot_excess_amt").toString()));
				beanNew.setExc_jv_number(row.get("jvno").toString());
				beanNew.setExc_quot(row.get("df_ex_quot_no").toString());
			}
			
			} else {
				beanNew.setErrors("Please check whether there is any provision or quote is available for the sector, customer, voyage and the validity which meets the Sailing date..!");
			}
			
			}
			
			if(beanNew.getErrors().isEmpty()) {
			beanNew.setTfList(beanList);
			beanNew.setTfList1(beanList1);
			beanNew.setTfList2(beanList2);
			beanNew.setTfList3(beanList3);
			beanNew.setInvList(invList);
			beanNew.setInvList1(invList1);
			beanNew.setInvList2(invList2);
			beanNew.setInvList3(invList3);
			

			beanNew.setExinvList(exinvList);
			beanNew.setExinvList1(exinvList1);
			beanNew.setExinvList2(exinvList2);
			beanNew.setExinvList3(exinvList3);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}

	@Override
	public DFResultBean dfJvInsert(DFBean objBean,String userId) {
		
		DFResultBean objResultBean = new DFResultBean();
		String journalNo = "";
		try {
			
			if (objBean.getQuotation_no() != null && !objBean.getQuotation_no().isEmpty() && ( objBean.getJv_number() == null || objBean.getJv_number().isEmpty() || objBean.getJv_number().equals("-") )) {
				DFResultBean objQuotResultBean = new DFResultBean();
				if (objBean.getSubslot().equalsIgnoreCase("BOX")) {

					String[] quotList = objBean.getQuotation_no().split(",");
					String[] draftApp = objBean.getDraftFlag().split(",");
					String[] changedAmt = objBean.getChangeDF().split(",");

					for (int i = 0; i < quotList.length; i++) {

						if (draftApp[i].equalsIgnoreCase("Y")) {
							objQuotResultBean = saveJVDraft(objBean, quotList[i], userId,changedAmt[i]);
						} else {
							objQuotResultBean = saveJV(objBean, quotList[i], userId);
						}
						
						if(journalNo.equals("")) {
						journalNo = objQuotResultBean.getJournalNo();
						}else {
							journalNo = journalNo +"/"+objQuotResultBean.getJournalNo();
						}
					}

				} else {
					
					if (objBean.getDraftFlag().equalsIgnoreCase("Y")) {
						objQuotResultBean = saveJVDraft(objBean, objBean.getQuotation_no(), userId,objBean.getChangeDF());
					} else {
						objQuotResultBean = saveJV(objBean, objBean.getQuotation_no(), userId);
					}
					
					if(objQuotResultBean.getJournalNo() == null) {
						journalNo = "";	
					}else {
					journalNo = objQuotResultBean.getJournalNo();
					}
					
				}
			} 
			
			
			if (objBean.getProv_amount() > 0) {
				DFResultBean objExcResultBean = new DFResultBean();
				if (objBean.getSubslot().equalsIgnoreCase("BOX")) {

					String[] quotList = objBean.getQuotation_no().split(",");
					String[] draftApp = objBean.getDraftFlag1().split(",");
					String[] changedAmt = objBean.getChangeExDf().split(",");

					for (int i = 0; i < quotList.length; i++) {
						
						if (draftApp[i].equalsIgnoreCase("Y")) {
							objExcResultBean = saveExcessJVDraft(objBean, quotList[i], userId,changedAmt[i]);
						} else {
							objExcResultBean = saveExcessJV(objBean, quotList[i], userId);
						}

						if (journalNo == null || journalNo.equals("")) {
							journalNo = objExcResultBean.getJournalNo();
						} else {
							journalNo = journalNo + "/" + objExcResultBean.getJournalNo();
						}

					}

				} else {

					if (objBean.getDraftFlag1().equalsIgnoreCase("Y")) {
						objExcResultBean = saveExcessJVDraft(objBean, objBean.getExc_quot(), userId,objBean.getChangeExDf());
					} else {
						objExcResultBean = saveExcessJV(objBean, objBean.getExc_quot(), userId);
					}
					
					if (journalNo.equals("")) {
						journalNo = objExcResultBean.getJournalNo();
					} else {
						journalNo = journalNo + "/" + objExcResultBean.getJournalNo();
					}
					
				}

			}
			
			if(journalNo.equals("")) { 
				objResultBean.setSuccess(false);
				objResultBean.setMessage("Zero amount JV posting is not allowed, if not Zero amount please check with Support Team!");
			}else {
			objResultBean.setJournalNo(journalNo);
			objResultBean.setSuccess(true);
			}

		} catch (Exception e) {
			if (e.getCause() != null) {
				String exce = e.getCause().toString();
				objResultBean.setMessage(exce.replace("org.postgresql.util.PSQLException: ERROR:", " "));
				objResultBean.setSuccess(false);
			}
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	private DFResultBean saveExcessJVDraft(DFBean objBean, String quotList, String userId, String changedAmt) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		int iJvHdr = 0;
		String sMessage="";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp="";
		String debitcomp="";
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		DFResultBean objResultBean = new DFResultBean();
		try {
			
			if (quotList.startsWith("DFP")) {

				objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df_Excess_prov,
						new Object[] { userId, objBean.getVoyageid(), quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df_Excess_prov_draft,
						new Object[] { changedAmt,changedAmt,userId, quotList,quotList, objBean.getVoyageid(), changedAmt, changedAmt, userId, quotList,quotList, objBean.getVoyageid() },
						new BeanPropertyRowMapper<>(JournalVoucherBean.class));

			} else {
				System.out.println(quotList);
				objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df_excess,
						new Object[] { userId, quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df_excess_draft,
						new Object[] { changedAmt, changedAmt, userId, quotList, objBean.getVoyageid(), changedAmt, changedAmt, userId, quotList, objBean.getVoyageid() },
						new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			}

			objJournalVoucher.setTables(lDtlList);
			objJournalVoucher.setDataOfIssue(objBean.getJvDate());

			for (JournalVoucherBean objJournalVoucherBean1 : objJournalVoucher.getTables()) {

				if (index == 0) {
					sCompanyCode = objJournalVoucherBean1.getCompanyCode();
					index++;
					
					
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean1.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { sCompanyCode });
						for (Map row : rowsdata) {
							debitcomp=String.valueOf(row.get("short_name"));
							if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
								debitaccount = String.valueOf(row.get("account_head"));
								debitnarration = String.valueOf(row.get("intra_name"));
							}
							else{
								objResultBean.setSuccess(false);
								sMessage="InterCompany account code is not mapped for "+debitcomp;
							}
							
						}
						
						
						
						
						List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { objJournalVoucherBean1.getCompanyCode() });
						for (Map row : rowsdata1) {
							creditcomp=String.valueOf(row.get("short_name"));
							if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
								creditaccount = String.valueOf(row.get("account_head"));
								creditnarration = String.valueOf(row.get("intra_name"));
							}else{
								objResultBean.setSuccess(false);
								sMessage="InterCompany account code is not mapped for "+ creditcomp;
								//objResultBean.setMessage(sMessage);
							}
						}
					}
				}
			
			}
			
			
			
			if(sMessage.equalsIgnoreCase("")){
			
			
			JournalVoucherBean objJournalVoucherBean = objJournalVoucher.getTables().get(0);
			
			if (objJournalVoucherBean.getJournalNo() == null || objJournalVoucherBean.getJournalNo().isEmpty()) {
				
			
				String journalNumber = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_DRAFT_NUMBER, String.class);
				objJournalVoucher.setJvNumber(journalNumber);
				System.out.println(" JV===>"+journalNumber);
				String sRefNo = getRefernceNo(objJournalVoucherBean.getCompanyCode(), journalNumber);
				String journalDate = objJournalVoucher.getDataOfIssue();
				objJournalVoucher.setRefNo(sRefNo);
				
				String autoFlag = "N";
				
				iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_DRAFT,
						new Object[] { journalNumber, journalDate, objJournalVoucher.getNarration(), userId, objJournalVoucherBean.getCompanyCode(), sRefNo, "D", autoFlag });

				if (iJvHdr > 0) {
					isSuccess = saveJournalVoucherDetailDraft(objJournalVoucher, userId);
					FileCopyThreadJV(objBean.getVoyageid(), journalNumber);
				}
				objResultBean.setJournalNo(journalNumber);
				objResultBean.setSuccess(true);
			
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_DF_JV,
						new Object[] { objJournalVoucher.getJvNumber(),objJournalVoucherBean.getBcDebitAmount(), objJournalVoucher.getJvDate(),quotList,quotList,objBean.getVoyageid()});
				
			}
			
			objResultBean.setMessage(sMessage);
			
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	private DFResultBean saveJVDraft(DFBean objBean, String quotList, String userId, String changedAmt) {
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		int iJvHdr = 0;
		String sMessage="";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp="";
		String debitcomp="";
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		DFResultBean objResultBean = new DFResultBean();
		try {
			
			if(quotList.startsWith("DFP")) {
				
				objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df_prov,
						new Object[] { userId,objBean.getVoyageid(),quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df_prov_draft,
						new Object[] { changedAmt,changedAmt,userId,objBean.getVoyageid(),quotList, changedAmt,changedAmt,userId,objBean.getVoyageid(),quotList },
						new BeanPropertyRowMapper<>(JournalVoucherBean.class));
				
			}else {
			
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df,
					new Object[] { userId,quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df_draft,
					new Object[] { changedAmt,changedAmt,userId,objBean.getVoyageid(), quotList, changedAmt,changedAmt,userId,objBean.getVoyageid(), quotList },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			
			}

			objJournalVoucher.setTables(lDtlList);
			objJournalVoucher.setDataOfIssue(objBean.getJvDate());
			
			for (JournalVoucherBean objJournalVoucherBean1 : objJournalVoucher.getTables()) {

				if (index == 0) {
					sCompanyCode = objJournalVoucherBean1.getCompanyCode();
					index++;
					
					
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean1.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { sCompanyCode });
						for (Map row : rowsdata) {
							debitcomp=String.valueOf(row.get("short_name"));
							if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
								debitaccount = String.valueOf(row.get("account_head"));
								debitnarration = String.valueOf(row.get("intra_name"));
							}
							else{
								objResultBean.setSuccess(false);
								sMessage="InterCompany account code is not mapped for "+debitcomp;
							}
							
						}
						
						
						
						
						List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { objJournalVoucherBean1.getCompanyCode() });
						for (Map row : rowsdata1) {
							creditcomp=String.valueOf(row.get("short_name"));
							if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
								creditaccount = String.valueOf(row.get("account_head"));
								creditnarration = String.valueOf(row.get("intra_name"));
							}else{
								objResultBean.setSuccess(false);
								sMessage="InterCompany account code is not mapped for "+ creditcomp;
								//objResultBean.setMessage(sMessage);
							}
						}
					}
				}
			
			}
			
			
			
			if (sMessage.equalsIgnoreCase("")) {

				JournalVoucherBean objJournalVoucherBean = objJournalVoucher.getTables().get(0);

				if (objJournalVoucherBean.getJournalNo() == null || objJournalVoucherBean.getJournalNo().isEmpty()) {

					if (objJournalVoucherBean.getBcDebitAmount() > 0 ) {

						String journalNumber = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_DRAFT_NUMBER, String.class);
						objJournalVoucher.setJvNumber(journalNumber);
						System.out.println(" JV===>" + journalNumber);
						String sRefNo = getRefernceNo(objJournalVoucherBean.getCompanyCode(), journalNumber);
						String journalDate = objJournalVoucher.getDataOfIssue();
						objJournalVoucher.setRefNo(sRefNo);

						String autoFlag = "N";

						iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_DRAFT, new Object[] { journalNumber, journalDate,
								objJournalVoucher.getNarration(), userId, objJournalVoucherBean.getCompanyCode(), sRefNo, "D", autoFlag });

						if (iJvHdr > 0) {
							isSuccess = saveJournalVoucherDetailDraft(objJournalVoucher, userId);
						}
						objResultBean.setJournalNo(journalNumber);
						objResultBean.setSuccess(true);

						if (objBean.getSubslot().equalsIgnoreCase("BOX")) {
							jdbcTemplate.update(DFQueryutil.insert_DF_JV_BOX, quotList, "BOX", objBean.getVoyageid(), journalNumber, userId,objJournalVoucher.getBoxpol(),objJournalVoucher.getBoxpod());
						} else {
							jdbcTemplate.update(DFQueryutil.insert_DF_JV, quotList, objBean.getCustomer(), objBean.getVoyageid(), journalNumber, userId);
						}

					}

					objResultBean.setMessage(sMessage);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return objResultBean;
	}

	private boolean saveJournalVoucherDetailDraft(JournalVoucherDTO objJournalVoucherData, String userId) {
		boolean flag = false;
		try {
			int count = 0;
			List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
			for (JournalVoucherBean objJournalVoucherBean : lJVDetailList) {
				

				String [] acctcode = objJournalVoucherBean.getAccountCode().split(" - ");
				
				String port = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.get_first_port, new Object[] {objJournalVoucherBean.getVoyageCode()}, String.class);
				
				int iTemp = jdbcTemplate.update(
						JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_DRAFT,
						new Object[] { objJournalVoucherData.getJvNumber(), acctcode[0], objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
								objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(), acctcode[0].substring(0, 4),
								objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(), count++, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), port, objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
								objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
								objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), "1",
								objJournalVoucherData.getRefNo(), objJournalVoucherBean.getAssetCode() });
				if (iTemp > 0) {
					flag = true;
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	
	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	private DFResultBean saveExcessJV(DFBean objBean, String quotList, String userId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		String sMessage="";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp="";
		String debitcomp="";
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		DFResultBean objResultBean = new DFResultBean();
		try {
			
			if (quotList.startsWith("DFP")) {

				objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df_Excess_prov,
						new Object[] { userId, objBean.getVoyageid(), quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df_Excess_prov,
						new Object[] { userId, quotList,quotList, objBean.getVoyageid(), userId, quotList, quotList, objBean.getVoyageid() },
						new BeanPropertyRowMapper<>(JournalVoucherBean.class));

			} else {
				System.out.println(quotList);
				objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df_excess,
						new Object[] { userId, quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df_excess,
						new Object[] { userId, quotList, objBean.getVoyageid(), userId, quotList, objBean.getVoyageid() },
						new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			}

			objJournalVoucher.setTables(lDtlList);
			objJournalVoucher.setDataOfIssue(objBean.getJvDate());

			for (JournalVoucherBean objJournalVoucherBean1 : objJournalVoucher.getTables()) {

				if (index == 0) {
					sCompanyCode = objJournalVoucherBean1.getCompanyCode();
					index++;

				} else {
					if (sCompanyCode.equals(objJournalVoucherBean1.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {

						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { sCompanyCode });
						for (Map row : rowsdata) {
							debitcomp = String.valueOf(row.get("short_name"));
							if (row.get("account_head") != null && !row.get("account_head").equals("")) {
								debitaccount = String.valueOf(row.get("account_head"));
								debitnarration = String.valueOf(row.get("intra_name"));
							} else {
								objResultBean.setSuccess(false);
								sMessage = "InterCompany account code is not mapped for " + debitcomp;
							}

						}

						List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { objJournalVoucherBean1.getCompanyCode() });
						for (Map row : rowsdata1) {
							creditcomp = String.valueOf(row.get("short_name"));
							if (row.get("account_head") != null && !row.get("account_head").equals("")) {
								creditaccount = String.valueOf(row.get("account_head"));
								creditnarration = String.valueOf(row.get("intra_name"));
							} else {
								objResultBean.setSuccess(false);
								sMessage = "InterCompany account code is not mapped for " + creditcomp;
								// objResultBean.setMessage(sMessage);
							}
						}
					}
				}

			}

			if (sMessage.equalsIgnoreCase("")) {

				System.out.println("Inside SAve");
				DateFormat formatter;
				int iJvHdr = 0;
				formatter = new SimpleDateFormat("dd/MM/yyyy");
				Date date = formatter.parse(
						CommonExcelUtils.checkEmptyString(objJournalVoucher.getJvDate()).equals("") ? objJournalVoucher.getDataOfIssue() : objJournalVoucher.getJvDate());
				SimpleDateFormat df = new SimpleDateFormat("yyyy");
				String jvYear = df.format(date);
				String jvDate = jvYear.substring(2);

				JournalVoucherBean objJournalVoucherBean = objJournalVoucher.getTables().get(0);
				
				if (objJournalVoucherBean.getJournalNo() == null || objJournalVoucherBean.getJournalNo().isEmpty()) {
					
				
				objJournalVoucher.setJvDate(
						CommonExcelUtils.checkEmptyString(objJournalVoucher.getJvDate()).equals("") ? objJournalVoucher.getDataOfIssue() : objJournalVoucher.getJvDate());
				String journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getJvDate());

				if (checkNullValue(objJournalVoucherBean.getCheckcc()).equalsIgnoreCase("true")) {
					journalNumber = generateJournalNumber_CC("C0003", objJournalVoucher.getJvDate());
					objJournalVoucherBean.setCompanyCode("C0003");
				} else {
					journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getJvDate());
				}

				objJournalVoucher.setJvNumber(journalNumber);
				String sRefNo = getRefernce(objJournalVoucherBean.getCompanyCode(), journalNumber, jvDate);
				String journalDate = objJournalVoucher.getJvDate();
				objJournalVoucher.setRefNo(sRefNo);

				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				Date dateJV = new Date();
				Date dateAftJV = new Date();

				String autoFlag = "N";

				String createdby = userId;

				if (objJournalVoucher.getTotalbcDebit() == objJournalVoucher.getTotalbcCredit()) {

					iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS, new Object[] { journalNumber, journalDate,
							objJournalVoucher.getNarration(), "M001", objJournalVoucherBean.getCompanyCode(), sRefNo, autoFlag, createdby});

					if (iJvHdr > 0) {
						System.out.println("Inside SAVE DETAIL");
						System.out.println(" Before ===> " + dateFormat.format(dateJV));

						System.out.println(" JV===>" + journalNumber);
						isSuccess = saveJournalVoucherDetailDF(objJournalVoucher, userId, objBean,quotList);

						System.out.println(" After ===> " + dateFormat.format(dateAftJV));

						FileCopyThreadJV(objBean.getVoyageid(), journalNumber);
					}
					
						objResultBean.setJournalNo("Excess Jv - " + journalNumber);
					
					objResultBean.setSuccess(true);
				} else {
					objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
				}

				objResultBean.setMessage(sMessage);
			}
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	private DFResultBean saveJV(DFBean objBean, String quotList, String userId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		String sMessage="";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp="";
		String debitcomp="";
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		DFResultBean objResultBean = new DFResultBean();
		try {
			
		if(quotList.startsWith("DFP")) {
			
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df_prov,
					new Object[] { userId,objBean.getVoyageid(),quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df_prov,
					new Object[] { userId,objBean.getVoyageid(),quotList, userId,objBean.getVoyageid(),quotList },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			
		}else {
		
		objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_for_df,
				new Object[] { userId,quotList }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

		lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_for_df,
				new Object[] { userId,objBean.getVoyageid(), quotList, userId,objBean.getVoyageid(), quotList },
				new BeanPropertyRowMapper<>(JournalVoucherBean.class));
		
		}

		objJournalVoucher.setTables(lDtlList);
		objJournalVoucher.setDataOfIssue(objBean.getJvDate());
		
		for (JournalVoucherBean objJournalVoucherBean1 : objJournalVoucher.getTables()) {

			if (index == 0) {
				sCompanyCode = objJournalVoucherBean1.getCompanyCode();
				index++;
				
				
			} else {
				if (sCompanyCode.equals(objJournalVoucherBean1.getCompanyCode())) {
					// sCompanyCode =
					// objJournalVoucherBean.getCompanyCode();
				} else {
					
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { sCompanyCode });
					for (Map row : rowsdata) {
						debitcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}
						else{
							objResultBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+debitcomp;
						}
						
					}
					
					
					
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objJournalVoucherBean1.getCompanyCode() });
					for (Map row : rowsdata1) {
						creditcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}else{
							objResultBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+ creditcomp;
							//objResultBean.setMessage(sMessage);
						}
					}
				}
			}
		
		}
		
		
		
		if(sMessage.equalsIgnoreCase("")){
		
		
		System.out.println("Inside SAve");
		DateFormat formatter;
		int iJvHdr = 0;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(CommonExcelUtils.checkEmptyString(objJournalVoucher.getJvDate()).equals("") ? objJournalVoucher.getDataOfIssue() : objJournalVoucher.getJvDate() );
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String jvYear = df.format(date);
		String jvDate = jvYear.substring(2);

		JournalVoucherBean objJournalVoucherBean = objJournalVoucher.getTables().get(0);
		
		if ((objJournalVoucherBean.getJournalNo() == null || objJournalVoucherBean.getJournalNo().isEmpty()) && objJournalVoucherBean.getBcDebitAmount() > 0 ) {

		objJournalVoucher.setJvDate(CommonExcelUtils.checkEmptyString(objJournalVoucher.getJvDate()).equals("") ? objJournalVoucher.getDataOfIssue() : objJournalVoucher.getJvDate());
		String journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getJvDate());

		if (checkNullValue(objJournalVoucherBean.getCheckcc()).equalsIgnoreCase("true")) {
			journalNumber = generateJournalNumber_CC("C0003", objJournalVoucher.getJvDate());
			objJournalVoucherBean.setCompanyCode("C0003");
		} else {
			journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getJvDate());
		}

		objJournalVoucher.setJvNumber(journalNumber);
		String sRefNo = getRefernce(objJournalVoucherBean.getCompanyCode(), journalNumber, jvDate);
		String journalDate = objJournalVoucher.getJvDate();
		objJournalVoucher.setRefNo(sRefNo);
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date dateJV = new Date();
		Date dateAftJV = new Date();
		String autoFlag = "N";		
		String createdby=userId;
		
		
			if (objJournalVoucher.getTotalbcDebit() == objJournalVoucher.getTotalbcCredit()) {

               iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS,
							new Object[] { journalNumber, journalDate, objJournalVoucher.getNarration(), "M001", objJournalVoucherBean.getCompanyCode(),
									sRefNo, autoFlag,createdby});
                	
               
				if (iJvHdr > 0) {
					System.out.println("Inside SAVE DETAIL");
					System.out.println(" Before ===> "+dateFormat.format(dateJV));

					System.out.println(" JV===>"+journalNumber);
					isSuccess = saveJournalVoucherDetail(objJournalVoucher, userId);
					
					
					System.out.println(" After ===> "+dateFormat.format(dateAftJV));

					// UserLog userLog =
					// userlogDao.userLogForInsert(objJournalVoucher,
					// journalNumber, userId);
					// auditLogDao.auditLogForInsert(objJournalVoucher,
					// userLog, null);
				}
				objResultBean.setJournalNo("DF - " + journalNumber);
				objResultBean.setSuccess(true);
				
				if(objBean.getSubslot().equalsIgnoreCase("BOX")) {
//				jdbcTemplate.update(DFQueryutil.insert_DF_JV,quotList,"BOX",objBean.getVoyageid(),journalNumber,userId);
				jdbcTemplate.update(DFQueryutil.insert_DF_JV_BOX, quotList, "BOX", objBean.getVoyageid(), journalNumber, userId,objJournalVoucher.getBoxpol(),objJournalVoucher.getBoxpod());
				}else {
					jdbcTemplate.update(DFQueryutil.insert_DF_JV,quotList,objBean.getCustomer(),objBean.getVoyageid(),journalNumber,userId);
				}
			} else {
				objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
		}
		
		
		objResultBean.setMessage(sMessage);
		}
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	private void FileCopyThreadJV(String voyageid, String journalNumber) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(DFQueryutil.getFileList, new Object[] { voyageid }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = dfPath + "/" + voyageid;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + journalNumber;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());

					com.google.common.io.Files.copy(original, destination);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { journalNumber, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			File directory = new File(originalPath);
			String[] flist = directory.list();
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}
			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	private boolean saveJournalVoucherDetail(JournalVoucherDTO objJournalVoucherData, String userId) {
		boolean flag = false;
		try {
			List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
			List<JournalVoucherBean> lJVIntraDetailList = new ArrayList<>();

			String sCompanyCode = "";
			int index = 0;
			boolean isInterCompanyTransaction = false;
			int iCounter = 0;
			for (JournalVoucherBean objJournalVoucherBean : lJVDetailList) {
				iCounter++;

				if (checkNullValue(objJournalVoucherBean.getCheckcc()).equalsIgnoreCase("true")) {
					objJournalVoucherBean.setCompanyCode("C0003");
				}
				
				if (index == 0) {
					sCompanyCode = objJournalVoucherBean.getCompanyCode();
					index++;
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						lJVIntraDetailList.add(objJournalVoucherBean);
						isInterCompanyTransaction = true;
					}
				}
				
				String [] acctcode = objJournalVoucherBean.getAccountCode().split(" - ");
				
				String port = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.get_first_port, new Object[] {objJournalVoucherBean.getVoyageCode()}, String.class);

				int iTemp = jdbcTemplate.update(
						JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objJournalVoucherData.getJvNumber(), acctcode[0], objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
								objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(), acctcode[0].substring(0, 4),
								objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(), iCounter, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), port, objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
								objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
								objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), "1",
								objJournalVoucherData.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType()});
				
				
				flag = true;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return flag;
	}

	private boolean saveJournalVoucherDetailDF(JournalVoucherDTO objJournalVoucherData, String userId, DFBean objBean, String quotList) {
		boolean flag = false;
		try {
			List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
			List<JournalVoucherBean> lJVIntraDetailList = new ArrayList<>();

			String sCompanyCode = "";
			int index = 0;
			boolean checkflag = false;
			boolean isInterCompanyTransaction = false;
			int iCounter = 0;
			for (JournalVoucherBean objJournalVoucherBean : lJVDetailList) {
				iCounter++;

				if (checkNullValue(objJournalVoucherBean.getCheckcc()).equalsIgnoreCase("true")) {
					objJournalVoucherBean.setCompanyCode("C0003");
				}
				
				if (index == 0) {
					sCompanyCode = objJournalVoucherBean.getCompanyCode();
					index++;
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						lJVIntraDetailList.add(objJournalVoucherBean);
						isInterCompanyTransaction = true;
					}
				}
				
				String [] acctcode = objJournalVoucherBean.getAccountCode().split(" - ");
				
				String port = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.get_first_port, new Object[] {objJournalVoucherBean.getVoyageCode()}, String.class);

				int iTemp = jdbcTemplate.update(
						JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objJournalVoucherData.getJvNumber(), acctcode[0], objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
								objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(), acctcode[0].substring(0, 4),
								objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(), iCounter, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), port, objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
								objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
								objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), "1",
								objJournalVoucherData.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType()});

				if(!checkflag) {
					jdbcTemplate.update(JournalVoucherQueryUtil.ADD_DF_JV,
							new Object[] { objJournalVoucherData.getJvNumber(),objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherData.getJvDate(),quotList,quotList,objBean.getVoyageid()});
					checkflag = true;	
				}
				
				flag = true;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return flag;
	}

	private String getRefernce(String companyCode, String journalNumber, String jvDate) {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(companyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(companyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	private String generateJournalNumber_CC(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			sJVYearWithLike = "MJVCC" + "%";
			sJVYear = "MJVCC" + recDate;
			sJVLocn = "MJVCC";
			sJVstartingNo = "MJVCC" + "00001";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_CC, new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
			for (Map row : rows) {
				journalNo = (String) row.get("JOURNAL_NO");
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	private String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				if(sLocnName.equalsIgnoreCase("SI")){
					sJVYearWithLike =  "GSIJV" + recDate + "%";
					sJVLocn =   "GSIJV";
					sJVYear =   "GSIJV" + recDate;
					sJVstartingNo = "GSIJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("CH")){
					sJVYearWithLike =  "GCHJV" + recDate + "%";
					sJVLocn =   "GCHJV";
					sJVYear =   "GCHJV" + recDate;
					sJVstartingNo = "GCHJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("MA")){
					sJVYearWithLike = "GMAJV" + recDate + "%";
					sJVLocn = "GMAJV";
					sJVYear = "GMAJV" + recDate;
					sJVstartingNo = "GMAJV" + recDate + "00001";
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				
				
			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	@Override
	public DFResultBean viewApprovedLoading() {
		// TODO Auto-generated method stub
		DFResultBean beanNew = new DFResultBean();
		List<DFBean> beanList = new ArrayList<>();
		try {

			System.out.println(DFQueryutil.VIEW_LIST);
			beanList = jdbcTemplate.query(DFQueryutil.VIEW_APPROVED_LISt, new BeanPropertyRowMapper<>(DFBean.class));

			beanNew.setTfList(beanList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}

	@Override
	public DFResultBean viewBOX(DFBean bean) {
		// TODO Auto-generated method stub
		DFResultBean beanNew = new DFResultBean();
		List<DFBean> beanList = new ArrayList<>();
		try {
			
			String wherecondi = "";
			
			if (!"".equals(bean.getSectorid()) && bean.getSectorid() != null) {

				wherecondi = wherecondi + " and v.sector_id = '" + bean.getSectorid() + "'";

			}

			if (!"".equals(bean.getVessel()) && bean.getVessel() != null) {

				wherecondi = wherecondi + " and v.vessel_id = '" + bean.getVessel() + "'";

			}

			if (!"".equals(bean.getVoyageid()) && bean.getVoyageid() != null) {

				wherecondi = wherecondi + " and ls.voyage_id ='" + bean.getVoyageid() + "'";

			}
			
//			if (!"".equals(bean.getPol()) && bean.getPol() != null) {
//
//				wherecondi = wherecondi + " and df.pol ='" + bean.getPol() + "'";
//
//			}
			
//			if (!"".equals(bean.getMlo()) && bean.getMlo() != null) {
//
//				wherecondi = wherecondi + " and ls.mlo ='" + bean.getMlo() + "'";
//
//			}
			
			if (!"".equals(bean.getSaildate()) && bean.getSaildate() != null) {

				wherecondi = wherecondi + " and sailing_dt::date = to_date('" + bean.getSaildate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getFromDate()) && bean.getFromDate() != null) {

				wherecondi = wherecondi + " and sailing_dt::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getToDate()) && bean.getToDate() != null) {

				wherecondi = wherecondi + " and sailing_dt::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getWeek()) && bean.getWeek() != null) {

				wherecondi = wherecondi + " and sailing_dt >= (select min(w_start_date) from week_date where week_no = '"+bean.getWeek()+"' and fin_year_id = to_char(sailing_dt,'yyyy')) and sailing_dt <= (select max(w_end_date) from week_date where week_no = '"+bean.getWeek()+"' and fin_year_id = to_char(sailing_dt,'yyyy')) ";

			}
			
			if(bean.getRemarks().equalsIgnoreCase("Filter")) {
				System.out.println(DFQueryutil.VIEW_FIlter_BOX_LIST + " " + wherecondi + " group by v.vessel_id,ls.voyage_id,v.sector_id order by v.vessel_id,ls.voyage_id ");
				beanList = jdbcTemplate.query(DFQueryutil.VIEW_FIlter_BOX_LIST + " " + wherecondi + " group by v.vessel_id,ls.voyage_id,v.sector_id order by v.vessel_id,ls.voyage_id " ,new BeanPropertyRowMapper<>(DFBean.class));
				
			} else {
				System.out.println(DFQueryutil.VIEW_Box_LIST);
				beanList = jdbcTemplate.query(DFQueryutil.VIEW_Box_LIST,new BeanPropertyRowMapper<>(DFBean.class));
			}
			
			beanNew.setTfBoxList(beanList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}

}
