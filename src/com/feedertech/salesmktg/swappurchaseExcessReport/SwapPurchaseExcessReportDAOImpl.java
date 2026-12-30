package com.feedertech.salesmktg.swappurchaseExcessReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfPendingPurchaseInvoice.DfPendingPurchaseGIBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.salesmktg.swapdeclarationNew.SwapDeclarationQueryUtilNew;

@Repository
public class SwapPurchaseExcessReportDAOImpl implements SwapPurchaseExcessReportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;
	
	@Autowired
	JournalVoucherDAO jvDao;
	
	

	@Override
	public SwapPurchaseExcessReportResultBean getexcessSwapInvList() {
		// TODO Auto-generated method stub
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		List<SwapPurchaseExcessReportBean> lBean = new ArrayList<>();
		try {
			lBean = jdbcTemplate.query(SwapPurchaseExcessReportQueryUtil.getListForPartnersInvPendingExcessSwap,new BeanPropertyRowMapper<>(SwapPurchaseExcessReportBean.class));
			if(!lBean.isEmpty()) {
				rBean.setExcessList(lBean);
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}



	@Override
	public DfPendingPurchaseGIBean getdfviewList(String seaId, String swapId, String cyc) {
		// TODO Auto-generated method stub
		DfPendingPurchaseGIBean objBean = new DfPendingPurchaseGIBean();
		List<DfPendingPurchaseGIBean> objList = new ArrayList<>();
		List<Map<String,Object>> rowlist = null;
		List<Map<String,Object>> rowlistDet = null;
		try {

			int count = jdbcTemplate.queryForInt(SwapPurchaseExcessReportQueryUtil.get_Vendor_count,seaId,swapId,cyc);
			
			if(count>0) {
			
				rowlist = jdbcTemplate.queryForList(SwapPurchaseExcessReportQueryUtil.Swap_LIST_HDR_Excess, new Object[] { seaId,swapId,cyc });
				rowlistDet = jdbcTemplate.queryForList(SwapPurchaseExcessReportQueryUtil.swap_LIST_DTL_Excess, new Object[] { seaId,swapId,cyc });
			
			
			for(Map row:rowlist) {
				objBean.setCompany(row.get("company").toString());
				objBean.setCompanyName(row.get("companyName").toString());
				objBean.setPuchaseInvoiceDate(row.get("puchaseInvoiceDate").toString());
				objBean.setDueDate(row.get("dueDate").toString());
				objBean.setPartyInvoiceDate(row.get("partyInvoiceDate").toString());
				objBean.setPartyInvoiceNo(row.get("partyInvoiceNo").toString());
				objBean.setPuchaseInvoiceNo(row.get("purchaseNo").toString());
				objBean.setDescription(row.get("description").toString());
				objBean.setSupplier(row.get("supplier").toString());
				objBean.setSupplierName(row.get("supplierName").toString());
				objBean.setBcAmount(Double.parseDouble(row.get("bcAmount").toString()));
				objBean.setTcAmount(Double.parseDouble(row.get("tcAmount").toString()));

				objBean.setCurrency(row.get("currency").toString());
				objBean.setExchangeRate(row.get("exchangeRate").toString());
				objBean.setQuotType(row.get("quotType").toString());
				objBean.setQuotNo(row.get("quotNo").toString());
			}
			
			for(Map row:rowlistDet) {
				DfPendingPurchaseGIBean Bean = new DfPendingPurchaseGIBean();
				
				Bean.setAccountHeadCode(row.get("accountHeadCode").toString());
				Bean.setAccountHeadName(row.get("accountHeadName").toString());
				Bean.setNarration(row.get("narration").toString());
				Bean.setBcAmount(Double.parseDouble(row.get("bcAmount").toString()));
				Bean.setTcAmount(Double.parseDouble(row.get("tcAmount").toString()));
				Bean.setVoyageCode(row.get("voyagecode").toString());
				Bean.setCurrency(row.get("currency").toString());
				Bean.setExchangeRate(row.get("exchangeRate").toString());
				Bean.setEstAmount(Double.parseDouble(row.get("estAmount").toString()));
				Bean.setSysBcAmount(Double.parseDouble(row.get("sysBcAmount").toString()));
				Bean.setPortCode(row.get("portCode").toString());
				Bean.setRemarks(row.get("remarks").toString());
				Bean.setSubAccountCode(row.get("subAccountCode").toString());
				Bean.setCompanyCode(row.get("companyCode").toString());
				Bean.setCompanyName(row.get("companyName").toString());
				
				objList.add(Bean);
			}
			
			objBean.setPurchaseInvoiceDetail(objList);	
			objBean.setSuccess(true);
			} else {
				objBean.setSuccess(false);
				objBean.setMessage("Please check whether the Vendor is updated in the Swap Master!");
			}
			
			
		}catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
			objBean.setMessage(e.toString());
		}
		return objBean;
	}



	@Override
	public List<ProvisionalAllocationBean> getAllocateCharges(String seaId, String swapId, String cyc,String voyage) {
		// TODO Auto-generated method stub
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		try{
			
			String accthead = "50000003";
			chargesList = jdbcTemplate.query(SwapPurchaseExcessReportQueryUtil.GETALLOCATEDCHARGESLIST, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class),seaId,swapId,cyc,accthead,accthead,voyage,1);
		
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return chargesList;
	}



	@Override
	public SwapPurchaseExcessReportResultBean updatePiano(DfPendingPurchaseGIBean objBean) {
		// TODO Auto-generated method stub
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		try {

			int value = jdbcTemplate.update(SwapPurchaseExcessReportQueryUtil.updatePIAExcess, objBean.getPiaNo(), objBean.getQuotType(),objBean.getQuotNo());
			if (value > 0) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}



	@Override
	public List<SelectivityBean> getPartnersList() {
		// TODO Auto-generated method stub
		List<SelectivityBean> listSwap = new ArrayList<>();
		try {
			listSwap = jdbcTemplate.query(SwapDeclarationQueryUtilNew.getPartnersList, new BeanPropertyRowMapper(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listSwap;
	}



	@Override
	public SwapPurchaseExcessReportResultBean excessExport(SwapPurchaseExcessReportBean objBean) {
		// TODO Auto-generated method stub
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		List<SwapPurchaseExcessReportBean> lBean = new ArrayList<>();
		String WhereCon = "";
		try {
			
			if (objBean.getSwapDec() != null && !objBean.getSwapDec().isEmpty()) {
				WhereCon += " and sea.swap_id = '"+ objBean.getSwapDec() +"' "; 
			}

			if (objBean.getSupplier() != null && !objBean.getSupplier().isEmpty()) {
				WhereCon += " and sp.non_gfs_mapped_payer = '"+ objBean.getSupplier() +"' "; 
			}

			if (objBean.getFromdate() != null && !objBean.getFromdate().isEmpty()) {
				WhereCon += " and jh.journal_created_dt >= to_date('"+ objBean.getFromdate() +"','dd/mm/yyyy') "; 
			}

			if (objBean.getStatus() != null && !objBean.getStatus().isEmpty()) {
				if(!objBean.getStatus().equalsIgnoreCase("All")) {
				WhereCon += " and status = '"+ objBean.getStatus() +"' ";
				}
			}
			System.out.print(SwapPurchaseExcessReportQueryUtil.getExcelList+ WhereCon + " order by sea.swap_id, swap_cycle, swap_voyage");
			
			lBean = jdbcTemplate.query(SwapPurchaseExcessReportQueryUtil.getExcelList+ WhereCon + " order by sea.swap_id, swap_cycle, swap_voyage",new BeanPropertyRowMapper<>(SwapPurchaseExcessReportBean.class));
			
			if(!lBean.isEmpty()) {
				rBean.setExcessList(lBean);
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}



	@Override
	public SwapPurchaseExcessReportResultBean getSearchList(SwapPurchaseExcessReportBean objBean) {
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		List<SwapPurchaseExcessReportBean> lBean = new ArrayList<>();
		String WhereCon = "";
		try {
			
			if (objBean.getSwapDec() != null && !objBean.getSwapDec().isEmpty()) {
				WhereCon += " and sea.swap_id = '"+ objBean.getSwapDec() +"' "; 
			}

			if (objBean.getSupplier() != null && !objBean.getSupplier().isEmpty()) {
				WhereCon += " and sp.non_gfs_mapped_payer = '"+ objBean.getSupplier() +"' "; 
			}

			if (objBean.getFromdate() != null && !objBean.getFromdate().isEmpty()) {
				WhereCon += " and jh.journal_created_dt >= to_date('"+ objBean.getFromdate() +"','dd/mm/yyyy') "; 
			}

			if (objBean.getStatus() != null && !objBean.getStatus().isEmpty()) {
				if(!objBean.getStatus().equalsIgnoreCase("All")) {
				WhereCon += " and status = '"+ objBean.getStatus() +"' ";
				}
			}
			System.out.print(SwapPurchaseExcessReportQueryUtil.getExcelList+ WhereCon + " order by sea.swap_id, swap_cycle, swap_voyage");
			lBean = jdbcTemplate.query(SwapPurchaseExcessReportQueryUtil.getExcelList+ WhereCon + " order by sea.swap_id, swap_cycle, swap_voyage",new BeanPropertyRowMapper<>(SwapPurchaseExcessReportBean.class));
			
			if(!lBean.isEmpty()) {
				rBean.setExcessList(lBean);
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}
	
	

	
}
