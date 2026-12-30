package com.feedertech.finance.invoice.dfPendingPurchaseInvoice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfInvoice.copy.DfInvoiceBean;

@Repository
public class DfPendingPurchaseInvoiceDAOImpl implements DfPendingPurchaseInvoiceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DfInvoiceDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<DfPendingPurchaseInvoiceBean> dfPendingInvoiceGenerateNewlist() {
		List<DfPendingPurchaseInvoiceBean> lInvoiceBean = new ArrayList<>();
		try {
			
			String query="select quotation,vessel,voyage,vm.vendor_short_name||'-'||vm.vendor_name supplier,supplier acctCode,invoice,type,inv_amount,invoice_dt,dftype,"
					+" status,dfjvnumber,dfreversejv,case when type in ('DF','Provision') then 'DF' else 'Excess' end as showType from df_pur_gen_list_pend() left outer join vendor_master vm on vm.acct_head_code = supplier where voyage is not null and status in ('Pending') and inv_amount > 0 and dftype = '1' order by type,quotation";
			
		lInvoiceBean = jdbcTemplate.query(query, new Object[] {  },
					new BeanPropertyRowMapper<>(DfPendingPurchaseInvoiceBean.class));
			
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return lInvoiceBean;
	}

	@Override
	public DfPendingPurchaseGIBean getdfviewList(String quotation, String qType, String supplier, String voyage) {
		// TODO Auto-generated method stub
		DfPendingPurchaseGIBean objBean = new DfPendingPurchaseGIBean();
		List<DfPendingPurchaseGIBean> objList = new ArrayList<>();
		List<Map<String,Object>> rowlist = null;
		List<Map<String,Object>> rowlistDet = null;
		try {
			
			if(qType.equalsIgnoreCase("Excess")) {
				System.out.println(qType +" - "+ DfPendingPurchaseInvoiceQueryUtil.DF_LIST_HDR_Excess);
				rowlist = jdbcTemplate.queryForList(DfPendingPurchaseInvoiceQueryUtil.DF_LIST_HDR_Excess, new Object[] { quotation,supplier,voyage });
				rowlistDet = jdbcTemplate.queryForList(DfPendingPurchaseInvoiceQueryUtil.DF_LIST_DTL_Excess, new Object[] { quotation,supplier,voyage });
			} else if(qType.equalsIgnoreCase("Provision")) {
				System.out.println(qType +" - "+ DfPendingPurchaseInvoiceQueryUtil.DF_LIST_HDR_DFPROV);
				rowlist = jdbcTemplate.queryForList(DfPendingPurchaseInvoiceQueryUtil.DF_LIST_HDR_DFPROV, new Object[] { quotation,supplier,voyage });
				rowlistDet = jdbcTemplate.queryForList(DfPendingPurchaseInvoiceQueryUtil.DF_LIST_DTL_DFPROV, new Object[] { quotation,supplier,voyage });
			}
			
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
				objBean.setQuotType(qType);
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
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public List<ProvisionalAllocationBean> getAllocateCharges(String quotation, String qType, String supplier, String voyage) {
		// TODO Auto-generated method stub
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		try{
			
		if(qType.equalsIgnoreCase("Excess")) {
			
			String accthead = "50000003";
			chargesList = jdbcTemplate.query(DfPendingPurchaseInvoiceQueryUtil.GETALLOCATEDCHARGESLIST, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class),quotation,accthead,supplier,voyage,accthead,voyage,1);
			
		} else if(qType.equalsIgnoreCase("Provision")) {
			
			String accthead = "20050003";
			chargesList = jdbcTemplate.query(DfPendingPurchaseInvoiceQueryUtil.GETALLOCATEDCHARGESLIST_Prov, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class),quotation,accthead,supplier,voyage,accthead,voyage,1);
			
		}
		
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return chargesList;
	}

	@Override
	public DfPendingPurchaseInvoiceResultBean updatePiano(DfPendingPurchaseGIBean objBean) {
		// TODO Auto-generated method stub
		DfPendingPurchaseInvoiceResultBean rBean = new DfPendingPurchaseInvoiceResultBean();
		try {
			if(objBean.getQuotType().equalsIgnoreCase("Excess")) {
				System.out.println(objBean.getQuotType());
				jdbcTemplate.update(DfPendingPurchaseInvoiceQueryUtil.updatePIAExcess,objBean.getPiaNo(),objBean.getQuotNo());
			} else if(objBean.getQuotType().equalsIgnoreCase("Provision")) {
				System.out.println(objBean.getQuotType());
				jdbcTemplate.update(DfPendingPurchaseInvoiceQueryUtil.updatePIA,objBean.getPiaNo(),objBean.getQuotNo());
			}
			
			rBean.setSuccess(true);
		} catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public List<DfPendingPurchaseInvoiceBean> dfPendingInvoiceGeneratelist(DfInvoiceBean objBean) {
		List<DfPendingPurchaseInvoiceBean> lInvoiceBean = new ArrayList<>();
		try {
			
			String wherecon = "";
			
			if(objBean.getVessel() != null && !objBean.getVessel().isEmpty()) {
				wherecon = wherecon + " and vessel = '"+ objBean.getVessel() +"' ";
			}
			if(objBean.getVoyage() != null && !objBean.getVoyage().isEmpty()) {
				wherecon = wherecon + " and voyage = '"+ objBean.getVoyage() +"' ";
			}
			if(objBean.getCustomer() != null && !objBean.getCustomer().isEmpty()) {
				wherecon = wherecon + " and vm.vendor_code = get_vendor_code('"+ objBean.getCustomer() +"') ";
			}
			if(objBean.getStatus() != null && !objBean.getStatus().isEmpty()) {
				if(objBean.getStatus().equalsIgnoreCase("Pending")) {
				wherecon = wherecon + " and status in ('"+ objBean.getStatus() +"') ";
				} else if(objBean.getStatus().equalsIgnoreCase("Approved")) {
					wherecon = wherecon + " and status in ('"+ objBean.getStatus() +"') and invoice not in ('-') ";
				}else {
					wherecon = wherecon + " and status in ('Pending','Approved') ";
				}

			}
			
			String query = "select quotation,vessel,voyage,vm.vendor_short_name||'-'||vm.vendor_name supplier,supplier acctCode,invoice,type,inv_amount,invoice_dt,dftype,"
					+ " status,dfjvnumber,dfreversejv,case when type in ('DF','Provision') then 'DF' else 'Excess' end as showType "
					+ " from df_pur_gen_list_pend() left outer join vendor_master vm on vm.acct_head_code = supplier where voyage is not null "
					+ " and inv_amount > 0 "+ wherecon +" and dftype = '1' order by type,quotation asc";
			
			System.out.print(query);
			
			lInvoiceBean = jdbcTemplate.query(query, new Object[] {  }, new BeanPropertyRowMapper<>(DfPendingPurchaseInvoiceBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return lInvoiceBean;
	}
	

}