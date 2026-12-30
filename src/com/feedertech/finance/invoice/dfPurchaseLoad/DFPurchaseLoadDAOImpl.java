package com.feedertech.finance.invoice.dfPurchaseLoad;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.invoice.df.DFQueryutil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.deadFreightProvision.DeadFreightProvisionResultBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;


@Repository
public class DFPurchaseLoadDAOImpl implements DFPurchaseLoadDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Value("${file.upload.dfpurabsolutePath}")
	private String dfPath;
	
	
	@Override
	public List<DFPurchaseLoadBean> gettfListBean(String formCode, String userId) throws CustomException { 
		List<DFPurchaseLoadBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		try {
			System.out.println(formCode);
			rows = jdbcTemplate.queryForList(DFPurchaseLoadQueryutil.DFListQuery, new Object[] {});
			for (Map row : rows) {
				DFPurchaseLoadBean objtfBean = new DFPurchaseLoadBean();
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

			invoicenoList = jdbcTemplate.query(DFPurchaseLoadQueryutil.INVIOCENO_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return invoicenoList;
	}
	
	@Override
	public DFPurchaseLoadResultBean addtf(DFPurchaseLoadBean objLpoListBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
		try {
		
			int iTemp = jdbcTemplate.update(DFPurchaseLoadQueryutil.DFAddQuery, new Object[] { objLpoListBean.getVoyage_id(), objLpoListBean.getSector_id(), objLpoListBean.getStartport(),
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
			voyage = jdbcTemplate.query(DFPurchaseLoadQueryutil.sGetVoyage,new Object[] {vessel},new BeanPropertyRowMapper<>(CommonUtilityBean.class));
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
			portList = jdbcTemplate.query(DFPurchaseLoadQueryutil.sGetPort,new Object[] {voyage},new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public DFPurchaseLoadResultBean getViewLoadingSummaryDetails(DFPurchaseLoadBean bean) {
		// TODO Auto-generated method stub
		DFPurchaseLoadResultBean beanNew = new DFPurchaseLoadResultBean();
		List<DFPurchaseLoadBean> beanList = new ArrayList<>();
		try {
			
			String wherecondi = "";
			
			if (!"".equals(bean.getSectorid()) && bean.getSectorid() != null) {

				wherecondi = wherecondi + " and v.sector_id = '" + bean.getSectorid() + "'";

			}

			if (!"".equals(bean.getVessel()) && bean.getVessel() != null) {

				wherecondi = wherecondi + " and v.vessel_id = '" + bean.getVessel() + "'";

			}

			if (!"".equals(bean.getVoyageid()) && bean.getVoyageid() != null) {

				wherecondi = wherecondi + " and v.voyage_id ='" + bean.getVoyageid() + "'";

			}
			
//			if (!"".equals(bean.getPol()) && bean.getPol() != null) {
//
//				wherecondi = wherecondi + " and df.pol ='" + bean.getPol() + "'";
//
//			}
			
			if (!"".equals(bean.getSupplier()) && bean.getSupplier() != null) {

				wherecondi = wherecondi + " vm.vendor_code'" + bean.getSupplier() + "'";

			}
			
			if (!"".equals(bean.getSaildate()) && bean.getSaildate() != null) {

				wherecondi = wherecondi + " and ls.sailing_dt::date = to_date('" + bean.getSaildate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getFromDate()) && bean.getFromDate() != null) {

				wherecondi = wherecondi + " and ls.sailing_dt::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getToDate()) && bean.getToDate() != null) {

				wherecondi = wherecondi + " and ls.sailing_dt::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(bean.getWeek()) && bean.getWeek() != null) {

				wherecondi = wherecondi + " and ls.sailing_dt >= (select min(w_start_date) from week_date where week_no = '"+bean.getWeek()+"' and fin_year_id = to_char(ls.sailing_dt,'yyyy')) and ls.sailing_dt <= (select max(w_end_date) from week_date where week_no = '"+bean.getWeek()+"' and fin_year_id = to_char(ls.sailing_dt,'yyyy')) ";

			}
			
			System.out.println(DFPurchaseLoadQueryutil.VIEW_LIST + " " + wherecondi + " group by v.voyage_id,vessel_id,sector_id,vm.vendor_name,vm.acct_head_code order by v.voyage_id,vm.vendor_name asc ");
			beanList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_LIST + " " + wherecondi + " group by v.voyage_id,vessel_id,sector_id,vm.vendor_name,vm.acct_head_code order by v.voyage_id,vm.vendor_name asc " ,new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			
//			if(bean.getInvoiced().equalsIgnoreCase("Y")) {
//			System.out.println(DFQueryutil.VIEW_LIST + " " + wherecondi + "order by quotation_no asc");
//			beanList = jdbcTemplate.query(DFQueryutil.VIEW_LIST + " " + wherecondi + "order by quotation_no asc",new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
//			}else {
//				System.out.println(DFQueryutil.VIEW_LIST_non_invoiced + " " + wherecondi );
//				beanList = jdbcTemplate.query(DFQueryutil.VIEW_LIST_non_invoiced + " " + wherecondi,new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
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
				List<Map<String, Object>> row = jdbcTemplate.queryForList(DFPurchaseLoadQueryutil.GetPayer, new Object[] { quotation_no });
				for (Map rows : row) {
					custpayerName = (String) rows.get("acct_head_code");
				}
			} else if (refId == 'C') {
				List<Map<String, Object>> row = jdbcTemplate.queryForList(DFPurchaseLoadQueryutil.GetMlo, new Object[] { quotation_no });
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
	public DFPurchaseLoadResultBean viewLoading(DFPurchaseLoadBean bean) {
		// TODO Auto-generated method stub
		DFPurchaseLoadResultBean beanNew = new DFPurchaseLoadResultBean();
		List<DFPurchaseLoadBean> beanList = new ArrayList<>();
		List<DFPurchaseLoadBean> invList = new ArrayList<>();
		double amt = 0;
		try {
			
			System.out.println(DFQueryutil.VIEW_Load_LIST);
			beanList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_Load_LIST,new Object[] { bean.getVoyageid(),bean.getSectorid(),bean.getSupplier() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			
			invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST_JV_APPROVED,new Object[] { bean.getSupplier(),bean.getVoyageid()},new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			
			// quote - customer / voyage / sector
			if (invList.isEmpty()) {
			invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST,new Object[] { bean.getSupplier(),bean.getVoyageid(),bean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			
			  //provision - customer / voyage / sector /validFrom /validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_withSailDt, new Object[] { bean.getSupplier(),bean.getVoyageid(),bean.getSectorid(),bean.getSaildate() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			// Provision - customer / sector / validFrom / validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_1_withSailDt,new Object[] {bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid(), bean.getSupplier(),bean.getSectorid(),bean.getSaildate() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			// Provision - sector / validFrom / validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_2_withSailDt, new Object[] { bean.getVoyageid(), bean.getVoyageid(), bean.getVoyageid(), bean.getSectorid(),bean.getSaildate() },
						new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}		
			
			// provision - customer / voyage / sector
			if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST,new Object[] { bean.getSupplier(),bean.getVoyageid(),bean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			// quote - customer / sector
			if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST_1,new Object[] { bean.getVoyageid(),bean.getVoyageid(),bean.getSupplier(),bean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			// Provision - customer / sector
			if(invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_1,new Object[] {bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid(), bean.getSupplier(),bean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			// quote - sector
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST_2, new Object[] { bean.getVoyageid(),bean.getVoyageid(),bean.getSectorid() }, new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			// Provision - sector
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_2, new Object[] { bean.getVoyageid(),bean.getVoyageid(),bean.getVoyageid(),bean.getSectorid() }, new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
			}
			
			List<Map<String,Object>> row1 = jdbcTemplate.queryForList(DFPurchaseLoadQueryutil.VIEW_EXC_LIST,new Object[] {bean.getSupplier(),bean.getVoyageid()});
			
			for(Map row:row1) {
				beanNew.setProvamt(Double.parseDouble(row.get("tot_excess_amt").toString()));
				beanNew.setExc_jv_number(row.get("jvno").toString());
			}
			
			beanNew.setTfList(beanList);
			beanNew.setInvList(invList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}

	@Override
	public DFPurchaseLoadResultBean dfJvprInsert(DFPurchaseLoadBean objBean, String userId) {
		
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
		String journalNo = "";
		
		try {
			
			

			if (objBean.getQuotation_no() != null && !objBean.getQuotation_no().isEmpty() && ( objBean.getJv_number() == null || objBean.getJv_number().isEmpty() || objBean.getJv_number().equals("-") )) {
				DFPurchaseLoadResultBean objQuotResultBean = new DFPurchaseLoadResultBean();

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
			
			
			if(objBean.getProv_amount() > 0){
				DFPurchaseLoadResultBean objExcResultBean = new DFPurchaseLoadResultBean();
				if (objBean.getDraftFlag1().equalsIgnoreCase("Y")) {
					objExcResultBean = saveExcessJVDraft(objBean, objBean.getQuotation_no(), userId,objBean.getChangeExDf());
				} else {
					objExcResultBean = saveExcessJV(objBean, objBean.getQuotation_no(), userId);
				}
				
				if (journalNo.equals("")) {
					journalNo = objExcResultBean.getJournalNo();
				} else {
					journalNo = journalNo + "/" + objExcResultBean.getJournalNo();
				}
			}
			
			if(journalNo.equals("")) { 
				objResultBean.setSuccess(false);
				objResultBean.setMessage("Journal No is Empty");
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
	
	private DFPurchaseLoadResultBean saveJVDraft(DFPurchaseLoadBean objBean, String quotList, String userId, String changedAmt) {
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
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
		try {
			
			if (objBean.getQuotation_no().startsWith("DFP")) {

				objJournalVoucher = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df_prov,
						new Object[] { userId, objBean.getVoyageid(), objBean.getQuotation_no() }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df_prov,
						new Object[] { userId, objBean.getVoyageid(), objBean.getQuotation_no(), userId, objBean.getVoyageid(), objBean.getQuotation_no() },
						new BeanPropertyRowMapper<>(JournalVoucherBean.class));

			} else {

				objJournalVoucher = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df, new Object[] { userId, objBean.getQuotation_no() },
						new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df,
						new Object[] { userId, objBean.getVoyageid(), objBean.getQuotation_no(), userId, objBean.getVoyageid(), objBean.getQuotation_no() },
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

					if (objJournalVoucherBean.getBcCreditAmount() > 0 ) {

						String journalNumber = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_DRAFT_NUMBER_JVPR, String.class);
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

						jdbcTemplate.update(DFPurchaseLoadQueryutil.insert_DF_JV, objBean.getQuotation_no(), objBean.getSupplier(), objBean.getVoyageid(), journalNumber,
								userId);
						

					}

					objResultBean.setMessage(sMessage);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return objResultBean;
	}

	private DFPurchaseLoadResultBean saveExcessJVDraft(DFPurchaseLoadBean objBean, String quotList, String userId, String changedAmt) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		int iJvHdr = 0;
		String sMessage = "";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp = "";
		String debitcomp = "";
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
		try {

			if (objBean.getQuotation_no().startsWith("DFP")) {

				objJournalVoucher = jdbcTemplate.queryForObject(
						DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df_Excess_prov,
						new Object[] { userId, objBean.getVoyageid(), objBean.getQuotation_no() },
						new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df_excess,
						new Object[] { userId, objBean.getQuotation_no(), objBean.getVoyageid(), userId,
								objBean.getQuotation_no(), objBean.getVoyageid() },
						new BeanPropertyRowMapper<>(JournalVoucherBean.class));

			} else {

				objJournalVoucher = jdbcTemplate.queryForObject(
						DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df_excess,
						new Object[] { userId, objBean.getQuotation_no() },
						new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

				lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df_excess,
						new Object[] { userId, objBean.getQuotation_no(), objBean.getVoyageid(), userId,
								objBean.getQuotation_no(), objBean.getVoyageid() },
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

				JournalVoucherBean objJournalVoucherBean = objJournalVoucher.getTables().get(0);

				if (objJournalVoucherBean.getJournalNo() == null || objJournalVoucherBean.getJournalNo().isEmpty()) {

					String journalNumber = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_DRAFT_NUMBER_JVPR, String.class);
					objJournalVoucher.setJvNumber(journalNumber);
					System.out.println(" JV===>" + journalNumber);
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

					jdbcTemplate.update(DFPurchaseLoadQueryutil.ADD_DF_purchase_JV,
							new Object[] { objJournalVoucher.getJvNumber(),objJournalVoucherBean.getBcDebitAmount() != 0?objJournalVoucherBean.getBcDebitAmount():objJournalVoucherBean.getBcCreditAmount(), objBean.getJvDate(),objBean.getSupplier(),objBean.getVoyageid()});

				}

				objResultBean.setMessage(sMessage);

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

	private DFPurchaseLoadResultBean saveExcessJV(DFPurchaseLoadBean objBean, String quotation_no, String userId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		String sMessage = "";
		String sMessageErr = "";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp = "";
		String debitcomp = "";
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
		DeadFreightProvisionResultBean rBean = new DeadFreightProvisionResultBean();
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		int flag = 0;
		int flag1 = 0;
		try {
			String Query = "select count(*) from df_purchase_excess_jv_posted where supplier = '"+objBean.getSupplier()+"' and voyage = '"+objBean.getVoyageid()+"' and null_or_empty(df_pur_jv_number) = false ";
			System.out.print(Query);
			flag1 = jdbcTemplate.queryForInt(Query);
			
			if(flag1 == 0) {
				
				if(objBean.getQuotation_no().startsWith("DFP")) {
					
					objJournalVoucher = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df_Excess_prov,
							new Object[] { userId,objBean.getVoyageid(),objBean.getQuotation_no() }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

					lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df_excess,
							new Object[] { userId,objBean.getQuotation_no(),objBean.getVoyageid(), userId,objBean.getQuotation_no(),objBean.getVoyageid()},
							new BeanPropertyRowMapper<>(JournalVoucherBean.class));
					
				}else {
			
			objJournalVoucher = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df_excess,
					new Object[] { userId, objBean.getQuotation_no() }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df_excess,
					new Object[] { userId,objBean.getQuotation_no(),objBean.getVoyageid(), userId,objBean.getQuotation_no(),objBean.getVoyageid()},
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
//		Date date = formatter.parse(objJournalVoucher.getDataOfIssue());
		Date date = formatter.parse(CommonExcelUtils.checkEmptyString(objJournalVoucher.getJvDate()).equals("") ? objJournalVoucher.getDataOfIssue() : objJournalVoucher.getJvDate() );
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String jvYear = df.format(date);
		String jvDate = jvYear.substring(2);

		JournalVoucherBean objJournalVoucherBean = objJournalVoucher.getTables().get(0);

//		String journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getDataOfIssue());
		objJournalVoucher.setJvDate(CommonExcelUtils.checkEmptyString(objJournalVoucher.getJvDate()).equals("") ? objJournalVoucher.getDataOfIssue() : objJournalVoucher.getJvDate());
		String journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getJvDate());

//		if(objJournalVoucherBean.getCheckcc()==null){
//			
//			journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getDataOfIssue());
//
//		}

		if (checkNullValue(objJournalVoucherBean.getCheckcc()).equalsIgnoreCase("true")) {

	//		journalNumber = generateJournalNumber_CC("C0003", objJournalVoucher.getDataOfIssue());
			journalNumber = generateJournalNumber_CC("C0003", objJournalVoucher.getJvDate());
			objJournalVoucherBean.setCompanyCode("C0003");
		
		} else {

//			journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucher.getDataOfIssue());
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
				    isSuccess = saveJournalVoucherDetailDF(objJournalVoucher, userId,objBean);
					
					
					System.out.println(" After ===> "+dateFormat.format(dateAftJV));
					
					FileCopyThreadJV(objBean.getVoyageid(),journalNumber);

				}
				if(objResultBean.getJournalNo() != null && !objResultBean.getJournalNo().isEmpty()) {
					objResultBean.setJournalNo(objResultBean.getJournalNo() + " / Excess Jv - " + journalNumber);
				}else {
				objResultBean.setJournalNo("Excess Jv - " + journalNumber);
				}
				objResultBean.setSuccess(true);
			} else {
				objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
		}
		
		
		objResultBean.setMessage(sMessage);
		}
			}else {
				if(!sMessageErr.equals("")) {
					sMessageErr += "/n Already JV is posted for this Excess Provision amount!";
					objResultBean.setMessage(sMessageErr);
				}else {
					objResultBean.setMessage("Already JV is posted for this Excess Provision amount!");
				}
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	private DFPurchaseLoadResultBean saveJV(DFPurchaseLoadBean objBean, String quotation_no, String userId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		String sMessage = "";
		String sMessageErr = "";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp = "";
		String debitcomp = "";
		DFPurchaseLoadResultBean objResultBean = new DFPurchaseLoadResultBean();
		DeadFreightProvisionResultBean rBean = new DeadFreightProvisionResultBean();
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		int flag = 0;
		int flag1 = 0;
		try {
//			if (objBean.getQuotation_no() != null && !objBean.getQuotation_no().isEmpty() && (objBean.getJv_number() == null || objBean.getJv_number().isEmpty())) {

				String Query = "select count(*) from df_purcahse_jv_posted where dfp_customer = '" + objBean.getSupplier() + "' and dfp_voyage = '" + objBean.getVoyageid()
						+ "' and quot_no = '" + objBean.getQuotation_no() + "' and null_or_empty(dfp_jv_no) = false";
				System.out.print(Query);
				flag = jdbcTemplate.queryForInt(Query);

				if (flag == 0) {

					if (objBean.getQuotation_no().startsWith("DFP")) {

						objJournalVoucher = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df_prov,
								new Object[] { userId, objBean.getVoyageid(), objBean.getQuotation_no() }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

						lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df_prov,
								new Object[] { userId, objBean.getVoyageid(), objBean.getQuotation_no(), userId, objBean.getVoyageid(), objBean.getQuotation_no() },
								new BeanPropertyRowMapper<>(JournalVoucherBean.class));

					} else {

						objJournalVoucher = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_HDR_for_df, new Object[] { userId, objBean.getQuotation_no() },
								new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

						lDtlList = jdbcTemplate.query(DFPurchaseLoadQueryutil.GET_JOURNAL_VOUCHER_DTL_for_df,
								new Object[] { userId, objBean.getVoyageid(), objBean.getQuotation_no(), userId, objBean.getVoyageid(), objBean.getQuotation_no() },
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
						
						if ((objJournalVoucherBean.getJournalNo() == null || objJournalVoucherBean.getJournalNo().isEmpty()) && objJournalVoucherBean.getBcCreditAmount() > 0 ) {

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
									objJournalVoucher.getNarration(), "M001", objJournalVoucherBean.getCompanyCode(), sRefNo, autoFlag, createdby });

							if (iJvHdr > 0) {
								System.out.println("Inside SAVE DETAIL");
								System.out.println(" Before ===> " + dateFormat.format(dateJV));

								System.out.println(" JV===>" + journalNumber);
								isSuccess = saveJournalVoucherDetail(objJournalVoucher, userId);

								System.out.println(" After ===> " + dateFormat.format(dateAftJV));

							}
							objResultBean.setJournalNo("DF - " + journalNumber);
							objResultBean.setSuccess(true);

							jdbcTemplate.update(DFPurchaseLoadQueryutil.insert_DF_JV, objBean.getQuotation_no(), objBean.getSupplier(), objBean.getVoyageid(), journalNumber,
									userId);
						} else {
							objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
						}

						objResultBean.setMessage(sMessage);
					}
					}
				} else {
					sMessageErr = "Already JV is posted for this Provision amount!";
					objResultBean.setMessage(sMessageErr);
				}

//			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	private void FileCopyThreadJV(String voyageid, String journalNumber) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(DFPurchaseLoadQueryutil.getFileList, new Object[] { voyageid }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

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
			int scount = 0;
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
				
				String Offhiredeductionscheck = " select count(*) as count from estimates_dtl where costtype='Other Cost' and VOYAGE_CODE = ? and acct_head_code='50000003' and journal_no is not null and journal_no !='' ";

				Integer charterOffHireDuplicateCount = jdbcTemplate.queryForObject(Offhiredeductionscheck, new Object[] { objJournalVoucherBean.getVoyageCode() }, Integer.class);
				
				if(scount == 0) {
					
					String estimateCode = "", vesselCode = "", sectorCode = "",
							chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

					List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(chkEstimate, new Object[] { objJournalVoucherBean.getVoyageCode()  });

					for (Map row : rows11) {
						estimateCode = row.get("estimate_code").toString();
						vesselCode = row.get("vessel_code").toString();
						sectorCode = row.get("sector_code").toString();
					}
					
					if(estimateCode != null && estimateCode != "") {
					
					String slquery = "select coalesce(max(sl_no),1) from estimates_dtl ed where estimatecode ='"+estimateCode+"'";
					
					int slno = jdbcTemplate.queryForObject(slquery,Integer.class);
					++slno;
					
					String updateQuery = " INSERT INTO estimates_dtl "
							+ " (estimatecode, costtype, charges, debit, credit, narration, journal_no, acct_head_code, sl_no, port, acct_head_code_cr,"
							+ " is_approved, voyage_code, port_sequence, sub_account_code, pod, pod_sequence, sub_account_code_dr, purchase_quot,"
							+ " journal_no1, approved_amount, loading_id) "
							+ " VALUES('"+estimateCode+"', 'Other Cost', "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+""
							+ ", '"+objJournalVoucherBean.getNarration()+"', '"+objJournalVoucherData.getJvNumber()+"', "
							+ " '50000003', "+slno+", '"+port+"', '20050003', 'Y', '"+objJournalVoucherBean.getVoyageCode()+"', 1, '', NULL, 0, '', NULL, NULL, 0.000, NULL)";
					
					jdbcTemplate.update(updateQuery);
					scount = 1;
					
				} else {
					
					Estimates estimatesObj = new Estimates();
					estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
					estimatesObj.setPortCode(port);
					estimatesObj.setPortSeq("1");
					estimatesObj.setEstimateCode(estimateCode);

					Estimates expectedDay = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.SELECT_EXPECTED_DAYS, new BeanPropertyRowMapper<>(Estimates.class),
							objJournalVoucherBean.getVoyageCode());
					String query = " set datestyle to DMY";
					jdbcTemplate.execute(query);
					estimatesObj.setSectorCode(expectedDay.getSectorCode());
					estimatesObj.setSectorName(expectedDay.getSectorName());
					estimatesObj.setExpectedRvDays(expectedDay.getExpectedRvDays());
					estimatesObj.setActivity(expectedDay.getActivity());
					estimatesObj.setVesselOperator(expectedDay.getVesselOperator());
					estimatesObj.setCompanyLocation(expectedDay.getCompanyLocation());
					estimatesObj.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
					estimatesObj.setVesselCode(expectedDay.getVesselCode());
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { objJournalVoucherBean.getVoyageCode() });
					for (Map row : rows) {
						if (row.get("total_no_voy_days") != null && !row.get("total_no_voy_days").toString().trim().isEmpty()) {
							double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
							if (actualRvDays > 0) {
								estimatesObj.setActualRvDays(roundTwoDecimals(actualRvDays));
							} else {
								estimatesObj.setActualRvDays(0);
							}
						} else {
							estimatesObj.setActualRvDays(0);
						}
						estimatesObj.setVoyCommenceDt(row.get("commence_date") == null ? "" : String.valueOf(row.get("commence_date")));
						estimatesObj.setVoyCompletionDt(row.get("completion_date") == null ? "" : String.valueOf(row.get("completion_date")));
						System.out.println("Commence date: " + estimatesObj.getVoyCommenceDt());

					}
					if (expectedDay.getExpectedRvDays() > 0) {
						estimatesObj.setExpectedRvDays(roundTwoDecimals(expectedDay.getExpectedRvDays()));
					} else {
						estimatesObj.setExpectedRvDays(0);
					}

					estimatesObj.setVoyageId(objJournalVoucherBean.getVoyageCode());
					estimatesObj.setCurrencyCode("USD");
					estimatesObj.setExchangeRate(1);
					estimatesObj.setCompanyCode(expectedDay.getCompanyCode().trim());

					SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//					if(count == 0) {
//						estimatesObj.setCreated_date(approveDate);
//					} else {
						estimatesObj.setCreated_date(dateFormat.format(new Date()));
//					}

					String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
							+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
							+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

					jdbcTemplate.update(insertEstimateQuery,
							new Object[] { estimateCode, estimatesObj.getVesselCode(), estimatesObj.getVoyageId(), estimatesObj.getSectorCode(),
									String.valueOf(estimatesObj.getExpectedRvDays()), String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
									"Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001", estimatesObj.getCompanyCode(), "P",
									"1" + "-" + estimatesObj.getPortCode().trim(), estimatesObj.getExchangeRate() });

					String slquery = "select coalesce(max(sl_no),1) from estimates_dtl ed where estimatecode ='" + estimateCode + "'";

					int slno = jdbcTemplate.queryForObject(slquery, Integer.class);
					++slno;
					
					String updateQuery = " INSERT INTO estimates_dtl "
							+ " (estimatecode, costtype, charges, debit, credit, narration, journal_no, acct_head_code, sl_no, port, acct_head_code_cr,"
							+ " is_approved, voyage_code, port_sequence, sub_account_code, pod, pod_sequence, sub_account_code_dr, purchase_quot,"
							+ " journal_no1, approved_amount, loading_id) "
							+ " VALUES('"+estimateCode+"', 'Other Cost', "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+""
							+ ", '"+objJournalVoucherBean.getNarration()+"', '"+objJournalVoucherData.getJvNumber()+"', "
							+ " '50000003', "+slno+", '"+port+"', '20050003', 'Y', '"+objJournalVoucherBean.getVoyageCode()+"', 1, '', NULL, 0, '', NULL, NULL, 0.000, NULL)";
					
					jdbcTemplate.update(updateQuery);
					scount = 1;
					
				}
				}
				
				
				
				
				flag = true;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return flag;
	}
	
	double roundTwoDecimals(double d) {
		DecimalFormat twoDForm = new DecimalFormat("#.##");
		return Double.valueOf(twoDForm.format(d));
	}

	private boolean saveJournalVoucherDetailDF(JournalVoucherDTO objJournalVoucherData, String userId, DFPurchaseLoadBean objBean) {
		boolean flag = false;
		try {
			List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
			List<JournalVoucherBean> lJVIntraDetailList = new ArrayList<>();

			String sCompanyCode = "";
			int index = 0;
			int scount =0;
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

				String Offhiredeductionscheck = " select count(*) as count from estimates_dtl where costtype='Other Cost' and VOYAGE_CODE = ? and acct_head_code='50000003' and journal_no is not null and journal_no !='' ";

				Integer charterOffHireDuplicateCount = jdbcTemplate.queryForObject(Offhiredeductionscheck, new Object[] { objJournalVoucherBean.getVoyageCode() }, Integer.class);
				
				if(scount == 0) {
					
					String estimateCode = "", vesselCode = "", sectorCode = "",
							chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

					List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(chkEstimate, new Object[] { objJournalVoucherBean.getVoyageCode()  });

					for (Map row : rows11) {
						estimateCode = row.get("estimate_code").toString();
						vesselCode = row.get("vessel_code").toString();
						sectorCode = row.get("sector_code").toString();
					}
					
					if(estimateCode != null && estimateCode != "") {
					
					String slquery = "select coalesce(max(sl_no),1) from estimates_dtl ed where estimatecode ='"+estimateCode+"'";
					
					int slno = jdbcTemplate.queryForObject(slquery,Integer.class);
					++slno;
					
					String updateQuery = " INSERT INTO estimates_dtl "
							+ " (estimatecode, costtype, charges, debit, credit, narration, journal_no, acct_head_code, sl_no, port, acct_head_code_cr,"
							+ " is_approved, voyage_code, port_sequence, sub_account_code, pod, pod_sequence, sub_account_code_dr, purchase_quot,"
							+ " journal_no1, approved_amount, loading_id) "
							+ " VALUES('"+estimateCode+"', 'Other Cost', "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+""
							+ ", '"+objJournalVoucherBean.getNarration()+"', '"+objJournalVoucherData.getJvNumber()+"', "
							+ " '50000003', "+slno+", '"+port+"', '20050003', 'Y', '"+objJournalVoucherBean.getVoyageCode()+"', 1, '', NULL, 0, '', NULL, NULL, 0.000, NULL)";
					
					jdbcTemplate.update(updateQuery);
					scount = 1;
					
				} else {
					
					Estimates estimatesObj = new Estimates();
					estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
					estimatesObj.setPortCode(port);
					estimatesObj.setPortSeq("1");
					estimatesObj.setEstimateCode(estimateCode);

					Estimates expectedDay = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.SELECT_EXPECTED_DAYS, new BeanPropertyRowMapper<>(Estimates.class),
							objJournalVoucherBean.getVoyageCode());
					String query = " set datestyle to DMY";
					jdbcTemplate.execute(query);
					estimatesObj.setSectorCode(expectedDay.getSectorCode());
					estimatesObj.setSectorName(expectedDay.getSectorName());
					estimatesObj.setExpectedRvDays(expectedDay.getExpectedRvDays());
					estimatesObj.setActivity(expectedDay.getActivity());
					estimatesObj.setVesselOperator(expectedDay.getVesselOperator());
					estimatesObj.setCompanyLocation(expectedDay.getCompanyLocation());
					estimatesObj.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
					estimatesObj.setVesselCode(expectedDay.getVesselCode());
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.SELECT_ACTUAL_DAYS, new Object[] { objJournalVoucherBean.getVoyageCode() });
					for (Map row : rows) {
						if (row.get("total_no_voy_days") != null && !row.get("total_no_voy_days").toString().trim().isEmpty()) {
							double actualRvDays = Double.parseDouble(row.get("total_no_voy_days").toString());
							if (actualRvDays > 0) {
								estimatesObj.setActualRvDays(roundTwoDecimals(actualRvDays));
							} else {
								estimatesObj.setActualRvDays(0);
							}
						} else {
							estimatesObj.setActualRvDays(0);
						}
						estimatesObj.setVoyCommenceDt(row.get("commence_date") == null ? "" : String.valueOf(row.get("commence_date")));
						estimatesObj.setVoyCompletionDt(row.get("completion_date") == null ? "" : String.valueOf(row.get("completion_date")));
						System.out.println("Commence date: " + estimatesObj.getVoyCommenceDt());

					}
					if (expectedDay.getExpectedRvDays() > 0) {
						estimatesObj.setExpectedRvDays(roundTwoDecimals(expectedDay.getExpectedRvDays()));
					} else {
						estimatesObj.setExpectedRvDays(0);
					}

					estimatesObj.setVoyageId(objJournalVoucherBean.getVoyageCode());
					estimatesObj.setCurrencyCode("USD");
					estimatesObj.setExchangeRate(1);
					estimatesObj.setCompanyCode(expectedDay.getCompanyCode().trim());

					SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//					if(count == 0) {
//						estimatesObj.setCreated_date(approveDate);
//					} else {
						estimatesObj.setCreated_date(dateFormat.format(new Date()));
//					}

					String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
							+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
							+ " values(?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";

					jdbcTemplate.update(insertEstimateQuery,
							new Object[] { estimateCode, estimatesObj.getVesselCode(), estimatesObj.getVoyageId(), estimatesObj.getSectorCode(),
									String.valueOf(estimatesObj.getExpectedRvDays()), String.valueOf(estimatesObj.getActualRvDays()), estimatesObj.getCurrencyCode(),
									"Estimate for the voyage - " + estimatesObj.getVoyageId(), "M001", estimatesObj.getCompanyCode(), "P",
									"1" + "-" + estimatesObj.getPortCode().trim(), estimatesObj.getExchangeRate() });

					String slquery = "select coalesce(max(sl_no),1) from estimates_dtl ed where estimatecode ='" + estimateCode + "'";

					int slno = jdbcTemplate.queryForObject(slquery, Integer.class);
					++slno;
					
					String updateQuery = " INSERT INTO estimates_dtl "
							+ " (estimatecode, costtype, charges, debit, credit, narration, journal_no, acct_head_code, sl_no, port, acct_head_code_cr,"
							+ " is_approved, voyage_code, port_sequence, sub_account_code, pod, pod_sequence, sub_account_code_dr, purchase_quot,"
							+ " journal_no1, approved_amount, loading_id) "
							+ " VALUES('"+estimateCode+"', 'Other Cost', "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+""
							+ ", '"+objJournalVoucherBean.getNarration()+"', '"+objJournalVoucherData.getJvNumber()+"', "
							+ " '50000003', "+slno+", '"+port+"', '20050003', 'Y', '"+objJournalVoucherBean.getVoyageCode()+"', 1, '', NULL, 0, '', NULL, NULL, 0.000, NULL)";
					
					jdbcTemplate.update(updateQuery);
					scount = 1;
					
				}
				}
				
				if(!checkflag) {
					jdbcTemplate.update(DFPurchaseLoadQueryutil.ADD_DF_purchase_JV,
							new Object[] { objJournalVoucherData.getJvNumber(),objJournalVoucherBean.getBcCreditAmount(), objJournalVoucherData.getJvDate(),objBean.getSupplier(),objBean.getVoyageid()});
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

public String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws Exception {

	String sLocnName = "";
	List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
	for (Map row : locnNameRows) {
		sLocnName = (String) row.get("LOCATION");
	}
	sLocnName = sLocnName.substring(0, 2);

	String journalNo = "";
	String sJVYearWithLike = "", sJVYear = "";
	String sCurrentYear = "";
	try {

		sCurrentYear = receiptDate;
		sCurrentYear = sCurrentYear.substring(8);

		if (!sLocnName.equalsIgnoreCase("DU")) {
			sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
			sJVYear = sLocnName + "MJVPR" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
			for (Map row : rows) {
				journalNo = (String) row.get("JOURNAL_NO");
				System.out.println("JournalNo:" + journalNo);
			}
		} else {
			sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
			sJVYear = "MJVPR" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
			for (Map row : rows) {
				journalNo = (String) row.get("JOURNAL_NO");
				System.out.println("JournalNo1:" + journalNo);
			}
		}

	} catch (DataAccessException e) {
	}
	return journalNo;
}

//private String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {
//
//	String sLocnName = "";
//	List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
//	for (Map row : locnNameRows) {
//		sLocnName = (String) row.get("location");
//	}
//	sLocnName = sLocnName.substring(0, 2);
//
//	String journalNo = "";
//	String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
//	try {
//		/*
//		 * String sCurrentYear =
//		 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
//		 * sCurrentYear = sCurrentYear.substring(2);
//		 */
//		DateFormat formatter;
//		formatter = new SimpleDateFormat("dd/MM/yyyy");
//		Date date = formatter.parse(receiptDate);
//		SimpleDateFormat df = new SimpleDateFormat("yyyy");
//		String receiptDateyear = df.format(date);
//		String recDate = receiptDateyear.substring(2);
//
//		if (!sLocnName.equalsIgnoreCase("DU")) {
//			if(sLocnName.equalsIgnoreCase("SI")){
//				sJVYearWithLike =  "GSIJV" + recDate + "%";
//				sJVLocn =   "GSIJV";
//				sJVYear =   "GSIJV" + recDate;
//				sJVstartingNo = "GSIJV" + recDate + "00001";	
//				
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn,
//						sJVYearWithLike });
//				for (Map row : rows) {
//					journalNo = (String) row.get("JOURNAL_NO");
//				}
//			}
//			else if(sLocnName.equalsIgnoreCase("CH")){
//				sJVYearWithLike =  "GCHJV" + recDate + "%";
//				sJVLocn =   "GCHJV";
//				sJVYear =   "GCHJV" + recDate;
//				sJVstartingNo = "GCHJV" + recDate + "00001";	
//				
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA, new Object[] { sJVstartingNo, sJVLocn,
//						sJVYearWithLike });
//				for (Map row : rows) {
//					journalNo = (String) row.get("JOURNAL_NO");
//				}
//			}
//			else if(sLocnName.equalsIgnoreCase("MA")){
//				sJVYearWithLike = "GMAJV" + recDate + "%";
//				sJVLocn = "GMAJV";
//				sJVYear = "GMAJV" + recDate;
//				sJVstartingNo = "GMAJV" + recDate + "00001";
//				
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA, new Object[] { sJVstartingNo, sJVLocn,
//						sJVYearWithLike });
//				for (Map row : rows) {
//					journalNo = (String) row.get("JOURNAL_NO");
//				}
//			}
//			
//			
//		} else {
//			sJVYearWithLike = "MJV" + recDate + "%";
//			sJVYear = "MJV" + recDate;
//			sJVLocn = "MJV";
//			sJVstartingNo = "MJV" + recDate + "00001";
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW, new Object[] { sJVstartingNo, sJVLocn,
//					sJVYearWithLike });
//			for (Map row : rows) {
//				journalNo = (String) row.get("JOURNAL_NO");
//			}
//		}
//
//	} catch (DataAccessException e) {
//	}
//	return journalNo;
//}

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
public List<Map<String, Object>> excessExport(DFPurchaseLoadBean objBean) {

	List<Map<String, Object>> row = null;
	List<DFPurchaseLoadBean> invList = new ArrayList<>();
	String Query = "";
	String quotNo = "";
	try {
			
		int count = 0;
		String flag = "";
		String flag1 = "";
		String exc_quotation = "";
		
			
			invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST_JV_APPROVED,new Object[] { objBean.getSupplier(),objBean.getVoyageid()},new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));

			if(!invList.isEmpty()) {
				flag = invList.get(0).getChargeflag();
				flag1 = invList.get(0).getChargeflag1();
				if(flag.equalsIgnoreCase("Y") || flag1.equalsIgnoreCase("Y")) {
					exc_quotation = invList.get(0).getQuotation_no();
				}					
			}
			
			            // quote - customer / voyage / sector
			if(invList.isEmpty()) {
						invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST,new Object[] { objBean.getSupplier(),objBean.getVoyageid(),objBean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
					
						if(!invList.isEmpty()) {
							flag = invList.get(0).getChargeflag();
							if(flag.equalsIgnoreCase("Y")) {
								exc_quotation = invList.get(0).getQuotation_no();
							}					
						}
			}
			
			  //provision - customer / voyage / sector /validFrom /validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_withSailDt, new Object[] { objBean.getSupplier(),objBean.getVoyageid(),objBean.getSectorid(),objBean.getSaildate() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
				
				if(!invList.isEmpty()) {
					flag = invList.get(0).getChargeflag();
					if(flag.equalsIgnoreCase("Y")) {
						exc_quotation = invList.get(0).getQuotation_no();
					}	
					}
			}
			// Provision - customer / sector / validFrom / validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_1_withSailDt,new Object[] {objBean.getVoyageid(),objBean.getVoyageid(),objBean.getVoyageid(), objBean.getSupplier(),objBean.getSectorid(),objBean.getSaildate() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
				
				if(!invList.isEmpty()) {
					flag = invList.get(0).getChargeflag();
					if(flag.equalsIgnoreCase("Y")) {
						exc_quotation = invList.get(0).getQuotation_no();
					}	
					}
			}
			// Provision - sector / validFrom / validTo
			if (invList.isEmpty()) {
				invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_2_withSailDt, new Object[] { objBean.getVoyageid(), objBean.getVoyageid(), objBean.getVoyageid(), objBean.getSectorid(),objBean.getSaildate() },
						new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
				
				if(!invList.isEmpty()) {
					flag = invList.get(0).getChargeflag();
					if(flag.equalsIgnoreCase("Y")) {
						exc_quotation = invList.get(0).getQuotation_no();
					}	
					}
				
			}	
			
												
						// provision - customer / voyage / sector
						if(invList.isEmpty()) {
							invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST,new Object[] { objBean.getSupplier(),objBean.getVoyageid(),objBean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
							
							if(!invList.isEmpty()) {
								flag = invList.get(0).getChargeflag();
								if(flag.equalsIgnoreCase("Y")) {
									exc_quotation = invList.get(0).getQuotation_no();
								}	
								}
						}
						// quote - customer / sector
						if(invList.isEmpty()) {
							invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST_1,new Object[] { objBean.getVoyageid(),objBean.getVoyageid(),objBean.getSupplier(),objBean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));

							if(!invList.isEmpty()) {
								flag = invList.get(0).getChargeflag();
								if(flag.equalsIgnoreCase("Y")) {
									exc_quotation = invList.get(0).getQuotation_no();
								}	
								}
						}
						// Provision - customer / sector
						if(invList.isEmpty()) {
							invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_1,new Object[] { objBean.getVoyageid(),objBean.getVoyageid(),objBean.getVoyageid(),objBean.getSupplier(),objBean.getSectorid() },new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
							
							if(!invList.isEmpty()) {
								flag = invList.get(0).getChargeflag();
								if(flag.equalsIgnoreCase("Y")) {
									exc_quotation = invList.get(0).getQuotation_no();
								}	
								}
						}
						// quote - sector
						if (invList.isEmpty()) {
							invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_INV_LIST_2, new Object[] { objBean.getVoyageid(),objBean.getVoyageid(),objBean.getSectorid() }, new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));
							
							if(!invList.isEmpty()) {
								flag = invList.get(0).getChargeflag();
								if(flag.equalsIgnoreCase("Y")) {
									exc_quotation = invList.get(0).getQuotation_no();
								}	
								}
						}
						// Provision - sector
						if (invList.isEmpty()) {
							invList = jdbcTemplate.query(DFPurchaseLoadQueryutil.VIEW_PRE_INV_LIST_2, new Object[] { objBean.getVoyageid(),objBean.getVoyageid(),objBean.getVoyageid(),objBean.getSectorid() }, new BeanPropertyRowMapper<>(DFPurchaseLoadBean.class));

							if(!invList.isEmpty()) {
								flag = invList.get(0).getChargeflag();
								if(flag.equalsIgnoreCase("Y")) {
									exc_quotation = invList.get(0).getQuotation_no();
								}	
								}
						}
			
			
			
			if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.exc_prov_quot,new Object[] { objBean.getSupplier(),objBean.getVoyageid(),objBean.getSectorid() },String.class);
				
			}
			
			if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.exc_quot_1,new Object[] { objBean.getSupplier(),objBean.getSectorid() },String.class);
				}
			
			
			if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.exc_prov_quot_1,new Object[] { objBean.getSupplier(),objBean.getSectorid() },String.class);
				
			} 
			
			if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.exc_quot_2,new Object[] { objBean.getSectorid() },String.class);
				
			} 
			
			if((exc_quotation.equals("-") || exc_quotation.equals(""))) {
					exc_quotation = jdbcTemplate.queryForObject(DFPurchaseLoadQueryutil.exc_prov_quot_2,new Object[] { objBean.getSectorid() },String.class);
				
			}
			
			
			
			
			for(DFPurchaseLoadBean rowct:invList) {
				quotNo = rowct.getQuotation_no();
				System.out.println("Report QuotNo : "+quotNo);
				objBean.setQuotation_no(quotNo);
			}
			
			objBean.setExc_quotation_no(exc_quotation);

			Query = "select * from vw_df_purchase_report_with_vp_new('" + objBean.getVoyageid() + "','" + objBean.getSupplier() + "','"+quotNo+"','"+exc_quotation+"') ";
			System.out.println(Query);
			
			row = jdbcTemplate.queryForList(Query);

	} catch (Exception e) {
		e.printStackTrace();
	}
	return row;
}

@Override
public DeadFreightProvisionResultBean getexcessDFInsertCount(String customer, String voyage, String quotNo) {
	// TODO Auto-generated method stub
	DeadFreightProvisionResultBean rBean = new DeadFreightProvisionResultBean();
	int flag = 0;
	try {
		String Query = "select count(*) from df_purchase_excess_jv_posted where supplier = '"+customer+"' and voyage = '"+voyage+"' and df_pur_quot = '"+quotNo+"'";
		System.out.print(Query);
		flag = jdbcTemplate.queryForInt(Query);
		
		if(flag>0) {
			rBean.setSuccess(true);
		}else {
			rBean.setSuccess(false);
		}
		
	}catch (Exception e) {
		e.printStackTrace();
	}
	return rBean;
}

@Override
public void updtaeForDFInv(double billExcess, double totamt, double surcharge, double totBillExcess,String excQuot, String customer, String voyage, String quotNo) {
	// TODO Auto-generated method stub
	int exNo = 0;
	try {
		List<Map<String,Object>> rows = jdbcTemplate.queryForList(DFPurchaseLoadQueryutil.getId,customer,voyage,quotNo);
		
		for(Map row:rows) {
			exNo = Integer.parseInt(row.get("df_un_no").toString());
		}
		
		jdbcTemplate.update(DFPurchaseLoadQueryutil.updateDFExcess,billExcess,totamt,surcharge,totBillExcess,excQuot,exNo,customer,voyage,quotNo);
		
	}catch(Exception e) {
		e.printStackTrace();
	}
}

@Override
public void insertForDFInv(String customer, String voyage, String quotNo, double billExcess, double totamt, double surcharge, double totBillExcess,String excQuot) {
	// TODO Auto-generated method stub
	String query = "";
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	try {
		
		query = "Insert into df_purchase_excess_jv_posted(supplier,voyage,df_pur_quot,bill_excess,excess_amt,surcharge_amt,tot_excess_amt,df_pur_exc_quot) "
				+ " values('"+customer +"','"+voyage +"','"+quotNo +"',"+billExcess+","+totamt+","+surcharge+","+totBillExcess+",'"+excQuot +"')";
		
		jdbcTemplate.update(query);
		
	}catch(Exception e) {
		e.printStackTrace();
	}
}

@Override
public String getPolList(DFPurchaseLoadBean objBean, String voyage, String supplier, String sector) {
	// TODO Auto-generated method stub
	String pols = "";
	String Query = "";
	try {

//			Query = " with a as ("
//					+ " select distinct pol from vw_df_purchase_report('" + voyage + "','" + supplier + "','" + objBean.getQuotation_no() + "','" + objBean.getExc_quotation_no() + "') where voyage in ('" + voyage + "') "
//					+ "union "
//					+ " select distinct pol from vw_df_purchase_report('" + voyage + "','" + supplier + "','" + objBean.getQuotation_no() + "','" + objBean.getExc_quotation_no() + "') "
//					+ ") select string_agg(from_port_id,',') pol from (select distinct from_port_id,port_sequence from voyage_port where voyage_id in ('" + voyage + "') and from_port_id in (select distinct pol from a) and is_next_voyage = 'N' order by port_sequence asc) b ";
			
		Query =" with a as ("
				+ "select port_sequence,from_port_id from voyage_port where voyage_id = '" + objBean.getVoyageid() + "' order by port_sequence asc "
				+ ") "
				+ " select string_agg(port_sequence||'-'||from_port_id,',') pol from a ";
		
			pols = jdbcTemplate.queryForObject(Query, String.class);
		

	} catch (Exception e) {
		e.printStackTrace();
	}
	return pols;
}

@Override
public void deleteFiles(String voyageid, String filename) {
	// TODO Auto-generated method stub
	try {
		jdbcTemplate.update(DFPurchaseLoadQueryutil.Delete_FILES, new Object[] { voyageid, filename });	
	} catch (Exception e) {
		e.printStackTrace();
	}
}

@Override
public void insertFiles(String voyageid, String filename, String pathGI) {
	// TODO Auto-generated method stub
	try {
		jdbcTemplate.update(DFPurchaseLoadQueryutil.INSERT_FILES, new Object[] { voyageid, filename, pathGI });			
	}catch(Exception e) {
		e.printStackTrace();
	}
	
}

}
