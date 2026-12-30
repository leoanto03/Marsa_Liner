package com.feedertech.commercial.awrapproval;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.HMApproval.HMApprovalQueryUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportDaoImpl;


@Repository
public class AWRApprovalDAOImpl implements AWRApprovalDAO{
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired	
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public AWRApprovalResultBean getAWRPApprovalList(String selYear) {
		AWRApprovalResultBean hmApprovalResultBean=new AWRApprovalResultBean();
		List<AWRApprovalBean> lhmApproval = new ArrayList<AWRApprovalBean>();
		List<AWRApprovalBean> lhmApprovalTemp = new ArrayList<AWRApprovalBean>();
		List<AWRApprovalBean> awrpDtlList = new ArrayList<AWRApprovalBean>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			lhmApprovalTemp=jdbcTemplate.query(AWRApprovalQueryUtil.GET_HM_APPROVAL_LIST, new BeanPropertyRowMapper<AWRApprovalBean>(AWRApprovalBean.class),new Object[]{selYear});
			awrpDtlList=jdbcTemplate.query("select awrp_dtl_id as awrpDtlId, awrp_id as awrpId, insurance_type as insuranceTypeId, invoice_no as invoiceNo, to_char(due_date,'dd/mm/yyyy') as dueDate, quarter as quarter, actual_amount as amount, remarks as remarks, vessel_name as vesselName,year as year, purchase_invoice_no as pInvoiceNo, status as status, REPLACE(port, '''', '') as port, voyage_id as voyagel from awrp_approval_dtl where year =?", new BeanPropertyRowMapper<AWRApprovalBean>(AWRApprovalBean.class),new Object[]{selYear});
			for (AWRApprovalBean hMApproval:lhmApprovalTemp){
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
	public AWRApprovalResultBean getAWRPVslApprovalList(String selYear, String vslName, String voyage) {
		AWRApprovalResultBean hmApprovalResultBean=new AWRApprovalResultBean();
		List<AWRApprovalBean> lhmApproval = new ArrayList<AWRApprovalBean>();
		List<AWRApprovalBean> lhmApprovalTemp = new ArrayList<AWRApprovalBean>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			/*lhmApprovalTemp=jdbcTemplate.query("SELECT port as port FROM INSURANCE_TYPE_AWR awr join INSURANCE_MASTER im on im.INSURANCE_MASTER_ID=awr.INSURANCE_MASTER_ID join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ? and (port is not null or port != '')"+ " and vessel_name = ? ", new BeanPropertyRowMapper<AWRApprovalBean>(AWRApprovalBean.class),new Object[]{selYear,vslName});*/
/*			lhmApprovalTemp=jdbcTemplate.query(AWRApprovalQueryUtil.GET_PORT_VOYAGE, new BeanPropertyRowMapper<AWRApprovalBean>(AWRApprovalBean.class),new Object[]{selYear,vslName});
			for (AWRApprovalBean hMApproval:lhmApprovalTemp){
				vesselName=vesselName+hMApproval.getVesselName()+',';
				//totPremValue=totPremValue+hMApproval.getPremiumValue();	
			}*/
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AWRApprovalQueryUtil.GET_PORT_VOYAGE+"order by vp.voyage_id,vp.port_sequence ", new Object[] { vslName,selYear,voyage });
			// bean.getPol(), bean.getPod(),
			for (Map row : rows) {
				AWRApprovalBean hmApproval=new AWRApprovalBean();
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
	public AWRApprovalResultBean getAWRPVoyApprovalList(String vslName) {
		AWRApprovalResultBean hmApprovalResultBean=new AWRApprovalResultBean();
		List<AWRApprovalBean> lhmApproval = new ArrayList<AWRApprovalBean>();
		List<AWRApprovalBean> lhmApprovalTemp = new ArrayList<AWRApprovalBean>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			/*lhmApprovalTemp=jdbcTemplate.query("SELECT port as port FROM INSURANCE_TYPE_AWR awr join INSURANCE_MASTER im on im.INSURANCE_MASTER_ID=awr.INSURANCE_MASTER_ID join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ? and (port is not null or port != '')"+ " and vessel_name = ? ", new BeanPropertyRowMapper<AWRApprovalBean>(AWRApprovalBean.class),new Object[]{selYear,vslName});*/

			lhmApprovalTemp=jdbcTemplate.query("select vo.voyage_id as Voyagel  from vessel_master v  inner join voyage vo on v.vessel_code = vo.vessel_id  where lower(v.vessel_name) = lower(?)", new BeanPropertyRowMapper<AWRApprovalBean>(AWRApprovalBean.class),new Object[]{vslName});
			for (AWRApprovalBean hMApproval:lhmApprovalTemp){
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
	public AWRApprovalResultBean getAWRPDtlList(String selYear, String vslName, String voyage, String port) {
		AWRApprovalResultBean hmApprovalResultBean=new AWRApprovalResultBean();
		List<AWRApprovalBean> lhmApproval = new ArrayList<AWRApprovalBean>();
		List<AWRApprovalBean> lhmApprovalTemp = new ArrayList<AWRApprovalBean>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{System.out.println(port);
			lhmApprovalTemp=jdbcTemplate.query(AWRApprovalQueryUtil.GET_HM_APPROVAL_LIST+ " and (port is not null or port != '')"+ " and vessel_name = ? and port in ('"+port+"')", new BeanPropertyRowMapper<AWRApprovalBean>(AWRApprovalBean.class),new Object[]{selYear,vslName});
			String preAmt = jdbcTemplate.queryForObject("Select sum(PREMIUM)  as premiumValue FROM INSURANCE_TYPE_AWR awr  join INSURANCE_MASTER im on im.INSURANCE_MASTER_ID=awr.INSURANCE_MASTER_ID join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ? and port in ('"+port+"') and (port is not null or port != '')"+ " and vessel_name = ?", new Object[]{selYear,vslName}, String.class);
			lhmApprovalTemp.get(0).setVoyagel(voyage);
			lhmApprovalTemp.get(0).setPremiumValue(Double.parseDouble(preAmt));
			/*select v.vessel_code,vo.voyage_id,vo.voyage_id,vp.port_sequence,vp.from_port_id, vp.to_port_id,vah.vessel_arrived_harbour,vdr.departure_dt 
			from vessel_master v
			inner join voyage vo on v.vessel_code = vo.vessel_id 
			inner join voyage_port vp on vo.voyage_id = vp.voyage_id 
			inner join vessel_arrival_hdr vah on vah.voyage_id = vo.voyage_id and vah.to_port = vp.from_port_id and vp.port_sequence::bigint = vah.port_sequence::bigint
			inner join vessel_departure_hdr vdr on vdr.voyage_no = vo.voyage_id and vdr.port_id = vp.from_port_id and vp.port_sequence::bigint = vdr.port_sequence::bigint
			where lower(v.vessel_name) = lower('RUBY') order by vp.voyage_id,vp.port_sequence*/
			for (AWRApprovalBean hMApproval:lhmApprovalTemp){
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
	public AWRApprovalResultBean saveAWRPDetail(AWRApprovalBean AWRPApproval) {
		AWRApprovalResultBean resultBean = new AWRApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Integer AWRPAppId = null;
			try{
				AWRPAppId = jdbcTemplate.queryForInt("select awrp_id from awrp_approval_hdr where period=? and for_year=?", AWRPApproval.getPeriod(), AWRPApproval.getSelectedYear());
			}catch(EmptyResultDataAccessException ex){}
			System.out.println(AWRPApproval.getPeriod());
			if (AWRPAppId == null || AWRPAppId==0) {
				AWRPAppId = jdbcTemplate.queryForInt("INSERT INTO awrp_approval_hdr(period, for_year, created_by, created_dt) VALUES (?,?,?,now()) returning awrp_id", AWRPApproval.getPeriod(), AWRPApproval.getSelectedYear(), userDetails.getUserId());
			} 
				for (AWRApprovalBean AWRPApprovalDtl : AWRPApproval.getAwrpDetailList()) {
					if(AWRPApprovalDtl.isSelect()){
							if(AWRPApprovalDtl.getDueDate() != null || AWRPApprovalDtl.getInvoiceNo() != null || AWRPApprovalDtl.getAmount() != null){
								jdbcTemplate.update("INSERT INTO awrp_approval_dtl(awrp_id, insurance_type, quarter, invoice_no,due_date, cal_premium_amount,actual_amount, vessel_name, year,remarks, created_by, created_date, port, voyage_id,status) VALUES (?, ?, ?, ?, to_date(?,'dd/mm/yyyy'), ?, ?::numeric,  ?, ?::numeric,?,?,(to_char(now(),'DD/MM/YYYY')),?,?,?)",
																AWRPAppId, AWRPApprovalDtl.getInsuranceTypeId(), AWRPApprovalDtl.getQuarter(), AWRPApprovalDtl.getInvoiceNo(),AWRPApprovalDtl.getDueDate(), AWRPApprovalDtl.getPremiumValue(), AWRPApprovalDtl.getAmount(),AWRPApprovalDtl.getVesselName(),AWRPApproval.getSelectedYear(), AWRPApprovalDtl.getRemarks(), userDetails.getUserId(),AWRPApprovalDtl.getPort(),AWRPApprovalDtl.getVoyagel(),AWRPApprovalDtl.getStatus());
								System.out.println("INSERT_LOH_APPROVE_DTL");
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
	public AWRApprovalResultBean updateAWRPDetail(AWRApprovalBean AWRPApproval) {
		AWRApprovalResultBean resultBean = new AWRApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("UPDATE");
			for (AWRApprovalBean awrpApprovalDtl : AWRPApproval.getAwrpDetailList()) {System.out.println("UE");
				jdbcTemplate.update("UPDATE awrp_approval_dtl SET insurance_type=?, due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, vessel_name=?, remarks = ?,updated_by = ?, updated_date = now(), port = ?, voyage_id = ? WHERE awrp_dtl_id=?::bigint", 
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
	public AWRApprovalResultBean approveAWRPDetail(AWRApprovalBean AWRPApproval) {
		AWRApprovalResultBean resultBean = new AWRApprovalResultBean();
		try{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		
		for (AWRApprovalBean awrpApprovalDtl : AWRPApproval.getAwrpDetailList()) {
			//String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmIVBroker}, String.class);
			//System.out.println(agentName);
			//String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
			String agentAcctCode = "";
			String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
			//String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
			///String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);		
			String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
			String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);
			/*int iTempUD = jdbcTemplate.update("UPDATE awrp_approval_dtl SET insurance_type=?, due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, status='1', approved_by=?, approved_date=now(), vessel_name=?, purchase_invoice_no = ?, remarks = ? WHERE awrp_dtl_id=?::bigint", 
												awrpApprovalDtl.getInsuranceTypeId(), awrpApprovalDtl.getDueDate(),awrpApprovalDtl.getInvoiceNo(), awrpApprovalDtl.getAmount(), userDetails.getUserId(), awrpApprovalDtl.getVesselName(),sInvoice, awrpApprovalDtl.getRemarks(), awrpApprovalDtl.getAwrpDtlId());*/
			System.out.println(sInvoice);
			//int iTempUD = 0;
					
					/*jdbcTemplate.update("UPDATE awrp_approval_dtl SET insurance_type=?, due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, vessel_name=?, remarks = ?,approved_by = ?, approved_date = now(),purchase_invoice_no = ? WHERE awrp_dtl_id=?::bigint", 
					awrpApprovalDtl.getInsuranceTypeId(), awrpApprovalDtl.getDueDate(),awrpApprovalDtl.getInvoiceNo(), awrpApprovalDtl.getAmount(), awrpApprovalDtl.getVesselName(),awrpApprovalDtl.getRemarks(),userDetails.getUserId(),sInvoice, awrpApprovalDtl.getAwrpDtlId());
			*/
			int iTempUD = jdbcTemplate.update("UPDATE awrp_approval_dtl SET insurance_type=?,due_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, actual_amount=?::numeric, vessel_name=?, remarks = ?,approved_by = ?, approved_date = (to_char(now(),'DD/MM/YYYY')),status='1',purchase_invoice_no = ? WHERE awrp_dtl_id=?::bigint", 
					awrpApprovalDtl.getInsuranceTypeId(), awrpApprovalDtl.getDueDate(),awrpApprovalDtl.getInvoiceNo(), awrpApprovalDtl.getAmount(), awrpApprovalDtl.getVesselName(),awrpApprovalDtl.getRemarks(),userDetails.getUserId(),sInvoice, awrpApprovalDtl.getAwrpDtlId());
			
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
	public List<Map<String, Object>> exportAWRP(AWRApprovalBean AWRPApproval) {
		List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
		try{
		 rows = jdbcTemplate.queryForList(AWRApprovalQueryUtil.GET_INSURANCE_DATA, new Object[] { AWRPApproval.getSelectedYear()});
	 
		} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		 
	}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> exportAWRPDtl(Map result) {
		List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
		try{
			System.out.println(String.valueOf(result.get("vessel"))+" "+String.valueOf(result.get("insTypeID")));
		 rows = jdbcTemplate.queryForList("select  port,quarter,voyage_id,actual_amount,cal_premium_amount,invoice_no,remarks from awrp_approval_dtl where split_part(VOYAGE_ID, '-', 1)  = ? and insurance_type = ?", new Object[] { String.valueOf(result.get("vessel")),String.valueOf(result.get("insTypeID"))});
	 
		} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		 
	}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> exportAWRPGetPort(Map result) {
		List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
		try{
		 rows = jdbcTemplate.queryForList(AWRApprovalQueryUtil.GET_PORT_ROTATION+"order by vp.voyage_id,vp.port_sequence", new Object[] { String.valueOf(result.get("voyage_id"))});
	 
		} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		 
	}
		return rows;
	}
	

}
