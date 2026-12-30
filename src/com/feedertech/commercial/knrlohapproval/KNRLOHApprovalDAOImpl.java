package com.feedertech.commercial.knrlohapproval;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.HMApproval.HMApprovalQueryUtil;
import com.feedertech.commercial.awrapproval.AWRApprovalQueryUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;


@Repository
public class KNRLOHApprovalDAOImpl implements KNRLOHApprovalDAO{
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired	
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public KNRLOHApprovalResultBean getAWRPApprovalList(String selYear) {
		KNRLOHApprovalResultBean hmApprovalResultBean=new KNRLOHApprovalResultBean();
		List<KNRLOHApprovalBean> lhmApproval = new ArrayList<>();
		List<KNRLOHApprovalBean> lhmApprovalTemp = new ArrayList<>();
		List<KNRLOHApprovalBean> awrpDtlList = new ArrayList<>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			lhmApprovalTemp=jdbcTemplate.query(KNRLOHApprovalQueryUtil.GET_HM_APPROVAL_LIST, new BeanPropertyRowMapper<>(KNRLOHApprovalBean.class),new Object[]{selYear});
			awrpDtlList=jdbcTemplate.query("select knrloh_dtl_id as awrpDtlId, knrloh_id as awrpId, insurance_type as insuranceTypeId, invoice_no as invoiceNo, to_char(due_date,'dd/mm/yyyy') as dueDate, quarter as quarter, actual_amount as amount, remarks as remarks, vessel_name as vesselName,year as year, purchase_invoice_no as pInvoiceNo, status as status, REPLACE(port, '''', '') as port from knrloh_approval_dtl where year =?", new BeanPropertyRowMapper<>(KNRLOHApprovalBean.class),new Object[]{selYear});
			for (KNRLOHApprovalBean hMApproval:lhmApprovalTemp){
				vesselName=vesselName+hMApproval.getVesselName()+',';
				totPremValue=totPremValue+hMApproval.getPremiumValue();	
			}
			//lhmApproval.addAll(lhmApprovalTemp);
			hmApprovalResultBean.setTotPremValue(String.valueOf(totPremValue));
			hmApprovalResultBean.setAwrApprovalList(lhmApprovalTemp);
			hmApprovalResultBean.setAwrDtlApprovalList(awrpDtlList);
			hmApprovalResultBean.setVesselName(vesselName);
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@Override
	public KNRLOHApprovalResultBean getAWRPVslApprovalList(String selYear, String vslName, String voyage) {
		KNRLOHApprovalResultBean hmApprovalResultBean=new KNRLOHApprovalResultBean();
		List<KNRLOHApprovalBean> lhmApproval = new ArrayList<>();
		List<KNRLOHApprovalBean> lhmApprovalTemp = new ArrayList<>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
/*			lhmApprovalTemp=jdbcTemplate.query("SELECT port as port FROM insurance_type_knrloh awr join INSURANCE_MASTER im on im.INSURANCE_MASTER_ID=awr.INSURANCE_MASTER_ID join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ? and (port is not null or port != '')"+ " and vessel_name = ? ", new BeanPropertyRowMapper<KNRLOHApprovalBean>(KNRLOHApprovalBean.class),new Object[]{selYear,vslName});
			for (KNRLOHApprovalBean hMApproval:lhmApprovalTemp){
				vesselName=vesselName+hMApproval.getVesselName()+',';
				//totPremValue=totPremValue+hMApproval.getPremiumValue();	
			}*/
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(KNRLOHApprovalQueryUtil.GET_PORT_VOYAGE+"order by vp.voyage_id,vp.port_sequence ", new Object[] { vslName,selYear,voyage });
			// bean.getPol(), bean.getPod(),
			for (Map row : rows) {
				KNRLOHApprovalBean hmApproval=new KNRLOHApprovalBean();
					hmApproval.setId(String.valueOf(row.get("pol")));
					hmApproval.setText(String.valueOf(row.get("pol")));
					hmApproval.setVoyagel(String.valueOf(row.get("voyageId")));
					hmApproval.setPortSeql(String.valueOf(row.get("portsequence")));
					hmApproval.setFromPortl(String.valueOf(row.get("pol")));
					hmApproval.setToPortl(String.valueOf(row.get("pod")));
					hmApproval.setArrivlDtl(String.valueOf(row.get("stdate")));
					hmApproval.setDepaDtl(String.valueOf(row.get("endate")));
				lhmApprovalTemp.add(hmApproval);
			}
			
			//lhmApproval.addAll(lhmApprovalTemp);
			hmApprovalResultBean.setTotPremValue(String.valueOf(totPremValue));
			hmApprovalResultBean.setAwrApprovalList(lhmApprovalTemp);
			hmApprovalResultBean.setVesselName(vesselName);
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@Override
	public KNRLOHApprovalResultBean getAWRPVoyApprovalList(String selYear, String vslName) {
		KNRLOHApprovalResultBean hmApprovalResultBean=new KNRLOHApprovalResultBean();
		List<KNRLOHApprovalBean> lhmApproval = new ArrayList<>();
		List<KNRLOHApprovalBean> lhmApprovalTemp = new ArrayList<>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			lhmApprovalTemp=jdbcTemplate.query("select vo.voyage_id as Voyagel  from vessel_master v  inner join voyage vo on v.vessel_code = vo.vessel_id  where lower(v.vessel_name) = lower(?)", new BeanPropertyRowMapper<>(KNRLOHApprovalBean.class),new Object[]{vslName});
			for (KNRLOHApprovalBean hMApproval:lhmApprovalTemp){
				vesselName=vesselName+hMApproval.getVesselName()+',';
				//totPremValue=totPremValue+hMApproval.getPremiumValue();	
			}
			//lhmApproval.addAll(lhmApprovalTemp);
			hmApprovalResultBean.setTotPremValue(String.valueOf(totPremValue));
			hmApprovalResultBean.setAwrApprovalList(lhmApprovalTemp);
			hmApprovalResultBean.setVesselName(vesselName);
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@Override
	public KNRLOHApprovalResultBean getAWRPDtlList(String selYear, String vslName,String voyage, String port) {
		KNRLOHApprovalResultBean hmApprovalResultBean=new KNRLOHApprovalResultBean();
		List<KNRLOHApprovalBean> lhmApproval = new ArrayList<>();
		List<KNRLOHApprovalBean> lhmApprovalTemp = new ArrayList<>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			System.out.println(port);
			lhmApprovalTemp=jdbcTemplate.query(KNRLOHApprovalQueryUtil.GET_HM_APPROVAL_LIST +" and (port is not null or port != '')"+ " and vessel_name = ? and port in ('"+port+"')", new BeanPropertyRowMapper<>(KNRLOHApprovalBean.class),new Object[]{selYear,vslName});
			String preAmt = jdbcTemplate.queryForObject("Select sum(TOTAL_PREMIUM)  as premiumValue FROM INSURANCE_TYPE_KNRLOH awr  join INSURANCE_MASTER im on im.INSURANCE_MASTER_ID=awr.INSURANCE_MASTER_ID join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ? and port in ('"+port+"') and (port is not null or port != '')"+ " and vessel_name = ?", new Object[]{selYear,vslName}, String.class);
			lhmApprovalTemp.get(0).setVoyagel(voyage);
			lhmApprovalTemp.get(0).setPremiumValue(Double.parseDouble(preAmt));
			for (KNRLOHApprovalBean hMApproval:lhmApprovalTemp){
				vesselName=vesselName+hMApproval.getVesselName()+',';
				totPremValue=totPremValue+hMApproval.getPremiumValue();	
			}
			//lhmApproval.addAll(lhmApprovalTemp);
			hmApprovalResultBean.setTotPremValue(String.valueOf(totPremValue));
			hmApprovalResultBean.setAwrApprovalList(lhmApprovalTemp);
			hmApprovalResultBean.setVesselName(vesselName);
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

	@Override
	public KNRLOHApprovalResultBean saveAWRPDetail(KNRLOHApprovalBean AWRPApproval) {
		KNRLOHApprovalResultBean resultBean = new KNRLOHApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Integer AWRPAppId = null;
			try{
				AWRPAppId = jdbcTemplate.queryForInt("select knrloh_id from knrloh_approval_hdr where period=? and for_year=?", AWRPApproval.getPeriod(), AWRPApproval.getSelectedYear());
			}catch(EmptyResultDataAccessException ex){}
			System.out.println(AWRPApproval.getPeriod());
			if (AWRPAppId == null || AWRPAppId==0) {
				AWRPAppId = jdbcTemplate.queryForInt("INSERT INTO knrloh_approval_hdr(period, for_year, created_by, created_dt) VALUES (?,?,?,now()) returning knrloh_id", AWRPApproval.getPeriod(), AWRPApproval.getSelectedYear(), userDetails.getUserId());
			} 
				for (KNRLOHApprovalBean AWRPApprovalDtl : AWRPApproval.getAwrpDetailList()) {
					if(AWRPApprovalDtl.isSelect()){
							if(AWRPApprovalDtl.getDueDate() != null || AWRPApprovalDtl.getInvoiceNo() != null || AWRPApprovalDtl.getAmount() != null){
								jdbcTemplate.update("INSERT INTO knrloh_approval_dtl(knrloh_id, insurance_type, quarter, invoice_no,due_date, cal_premium_amount,actual_amount, vessel_name, year,remarks, created_by, created_date,port,voyage_id,status) VALUES (?, ?, ?, ?, to_date(?,'dd/mm/yyyy'), ?, ?::numeric,  ?, ?::numeric,?,?,(to_char(now(),'DD/MM/YYYY')),?,?,?)",
																AWRPAppId, AWRPApprovalDtl.getInsuranceTypeId(), AWRPApprovalDtl.getQuarter(), AWRPApprovalDtl.getInvoiceNo(),AWRPApprovalDtl.getDueDate(), AWRPApprovalDtl.getPremiumValue(), AWRPApprovalDtl.getAmount(),AWRPApprovalDtl.getVesselName(),AWRPApproval.getSelectedYear(), AWRPApprovalDtl.getRemarks(), userDetails.getUserId(),AWRPApprovalDtl.getPort(),AWRPApprovalDtl.getVoyagel(),AWRPApprovalDtl.getStatus());
								System.out.println("INSERT knrloh_approval_dtl");
						}
						
						System.out.println("SAVE");
					}						
				}
			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	
	
	@Override
	public KNRLOHApprovalResultBean updateAWRPDetail(KNRLOHApprovalBean AWRPApproval) {
		KNRLOHApprovalResultBean resultBean = new KNRLOHApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("UPDATE");
			for (KNRLOHApprovalBean awrpApprovalDtl : AWRPApproval.getAwrpDetailList()) {System.out.println("UE");
				jdbcTemplate.update("UPDATE knrloh_approval_dtl SET insurance_type=?, due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, vessel_name=?, remarks = ?,updated_by = ?, updated_date = now(), port = ?, voyage_id =? WHERE knrloh_dtl_id=?::bigint", 
						awrpApprovalDtl.getInsuranceTypeId(), awrpApprovalDtl.getDueDate(),awrpApprovalDtl.getInvoiceNo(), awrpApprovalDtl.getAmount(), awrpApprovalDtl.getVesselName(),awrpApprovalDtl.getRemarks(),userDetails.getUserId(),awrpApprovalDtl.getPort(),awrpApprovalDtl.getVoyagel(), awrpApprovalDtl.getAwrpDtlId());
			}
			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	
	
	@Override
	public KNRLOHApprovalResultBean approveAWRPDetail(KNRLOHApprovalBean AWRPApproval) {
		KNRLOHApprovalResultBean resultBean = new KNRLOHApprovalResultBean();
		try{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		
		for (KNRLOHApprovalBean awrpApprovalDtl : AWRPApproval.getAwrpDetailList()) {
			//String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmIVBroker}, String.class);
			//System.out.println(agentName);
			//String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
			String agentAcctCode = "";
			String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
			System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
			//String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
			//String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);	
			
			String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
			String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);
			
			
			/*int iTempUD = jdbcTemplate.update("UPDATE awrp_approval_dtl SET insurance_type=?, due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, status='1', approved_by=?, approved_date=now(), vessel_name=?, purchase_invoice_no = ?, remarks = ? WHERE awrp_dtl_id=?::bigint", 
												awrpApprovalDtl.getInsuranceTypeId(), awrpApprovalDtl.getDueDate(),awrpApprovalDtl.getInvoiceNo(), awrpApprovalDtl.getAmount(), userDetails.getUserId(), awrpApprovalDtl.getVesselName(),sInvoice, awrpApprovalDtl.getRemarks(), awrpApprovalDtl.getAwrpDtlId());*/
			System.out.println(sInvoice);
			//int iTempUD = 0;
					
					/*jdbcTemplate.update("UPDATE awrp_approval_dtl SET insurance_type=?, due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, vessel_name=?, remarks = ?,approved_by = ?, approved_date = now(),purchase_invoice_no = ? WHERE awrp_dtl_id=?::bigint", 
					awrpApprovalDtl.getInsuranceTypeId(), awrpApprovalDtl.getDueDate(),awrpApprovalDtl.getInvoiceNo(), awrpApprovalDtl.getAmount(), awrpApprovalDtl.getVesselName(),awrpApprovalDtl.getRemarks(),userDetails.getUserId(),sInvoice, awrpApprovalDtl.getAwrpDtlId());
			*/
			int iTempUD = jdbcTemplate.update("UPDATE knrloh_approval_dtl SET insurance_type=?,due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, vessel_name=?, remarks = ?,approved_by = ?, approved_date = (to_char(now(),'DD/MM/YYYY')),status='1',purchase_invoice_no = ?,port = ?, voyage_id = ? WHERE knrloh_dtl_id=?::bigint", 
					awrpApprovalDtl.getInsuranceTypeId(), awrpApprovalDtl.getDueDate(),awrpApprovalDtl.getInvoiceNo(), awrpApprovalDtl.getAmount(), awrpApprovalDtl.getVesselName(),awrpApprovalDtl.getRemarks(),userDetails.getUserId(),sInvoice,awrpApprovalDtl.getPort(),awrpApprovalDtl.getVoyagel(), awrpApprovalDtl.getAwrpDtlId());
			
			if(iTempUD > 0){
				int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft_1,
						new Object[] {sInvoice,agentAcctCode,awrpApprovalDtl.getDueDate(),"USD",1,awrpApprovalDtl.getVesselName() + " - AWRP invoices",
									Double.parseDouble(awrpApprovalDtl.getAmount()),Double.parseDouble(awrpApprovalDtl.getAmount()),"",userDetails.getCompanyCode(),
										AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId,"D"});
			
				int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
						new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,awrpApprovalDtl.getVesselName() + " - AWRP invoices" ,"USD",1,
						Double.parseDouble(awrpApprovalDtl.getAmount()),Double.parseDouble(awrpApprovalDtl.getAmount()),
						AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,userDetails.getCompanyCode(),sRefNo});
			}
			System.out.println(sInvoice);

			resultBean.setSuccess(true);
			resultBean.setMessage("true");
		}
	} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		resultBean.setMessage("failure");
	}
		return resultBean;
	}
	
	@Override
	public List<Map<String, Object>> exportAWRP(KNRLOHApprovalBean AWRPApproval) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try{
		 rows = jdbcTemplate.queryForList(KNRLOHApprovalQueryUtil.GET_INSURANCE_DATA, new Object[] { AWRPApproval.getSelectedYear()});
	 
		} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		 
	}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> exportAWRPDtl(Map result) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try{
		 rows = jdbcTemplate.queryForList("select  port,quarter,voyage_id,actual_amount,cal_premium_amount,invoice_no,remarks from knrloh_approval_dtl where split_part(VOYAGE_ID, '-', 1) = ? and insurance_type = ?", new Object[] { String.valueOf(result.get("vessel")),String.valueOf(result.get("insTypeID"))});
	 
		} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		 
	}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> exportAWRPGetPort(Map result) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try{
		 rows = jdbcTemplate.queryForList(AWRApprovalQueryUtil.GET_PORT_ROTATION+"order by vp.voyage_id,vp.port_sequence", new Object[] { String.valueOf(result.get("voyage_id"))});
	 
		} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		 
	}
		return rows;
	}
	

}
