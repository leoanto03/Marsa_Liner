package com.feedertech.finance.transaction.pendingproforma;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bksummary.BookingSummary;
import com.feedertech.salesmktg.proformainvoicerequest.ProformaBookingSummary;
import com.feedertech.salesmktg.proformainvoicerequest.ProformaBookingSummaryQueryUtil;

@Repository
public class PendingProformaSummaryDAOImpl implements PendingProformaSummaryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PendingProformaSummaryController.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	String whereCond;

	@Override
	public PendingProformaSummaryResultBean getVessel(String formCode, String userId) {
		// TODO Auto-generated method stub
		PendingProformaSummaryResultBean objBookingSummaries = new PendingProformaSummaryResultBean();
	List vesselList = new ArrayList();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
        	vesselList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
					formCode, userId);
			objBookingSummaries.setVesselList(vesselList);
			objBookingSummaries.setMessage("success");	
        }
       else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
        	
        	vesselList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.GET_VESSEL_SIN, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
					formCode, userId);
			objBookingSummaries.setVesselList(vesselList);
			objBookingSummaries.setMessage("success");
        	
        }
        else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//      	  Other than Dubai
      	  
        	vesselList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.GET_VESSEL_MY, new BeanPropertyRowMapper<>(ProformaBookingSummary.class),
					formCode, userId);
			objBookingSummaries.setVesselList(vesselList);
			objBookingSummaries.setMessage("success");
        }
      	
		
	} catch (Exception e) {
		//LOGGER.error("Error in ", e);
	}
	return objBookingSummaries;

	}

	@Override

		public List<PendingProformaSummary> getVoyageList(String vesselCode) {
			List<PendingProformaSummary> alResultVoyageList = new ArrayList<>();
			PendingProformaSummary objbean = null;
			try {

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				
				String Query = "";
				if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
					Query = PendingProformaSummaryQueryUtil.sGetCargoArrivalVoyageList;
				}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
					Query = PendingProformaSummaryQueryUtil.sGetCargoArrivalVoyageListSin;
				}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
					Query = PendingProformaSummaryQueryUtil.sGetCargoArrivalVoyageListMY;
				}
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode });
				
				for (Map<String, Object> row : rows) {
					objbean = new PendingProformaSummary();
					objbean.setId(String.valueOf(row.get("id")));
					objbean.setText(String.valueOf(row.get("text")));
					//objbean.setSectorName(String.valueOf(row.get("sectorName")));
					objbean.setSectorId(String.valueOf(row.get("sectorId")));
					 
					alResultVoyageList.add(objbean);

				}

			} catch (DataAccessException e) {
				//LOGGER.error("Error in getVoyageList", e);
			}
			return alResultVoyageList;
		}

	@Override
	public PendingProformaSummaryResultBean getslot() {
		
		
		PendingProformaSummaryResultBean resultBean = new PendingProformaSummaryResultBean();
			List slotList = new ArrayList();
			try {

				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				slotList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.GET_SLOT, new BeanPropertyRowMapper<>(PendingProformaSummary.class));
				resultBean.setSlotList(slotList);
				resultBean.setMessage("success");
			} catch (Exception e) {
				//LOGGER.error("Error in ", e);
				resultBean.setMessage("failure");
			}
			return resultBean;
		}

	@Override
	public PendingProformaSummaryResultBean getStack() {
		
		
		PendingProformaSummaryResultBean resultBean = new PendingProformaSummaryResultBean();
		List stackList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			stackList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.SELECT_STACK_TBL, new BeanPropertyRowMapper<>(PendingProformaSummary.class));
			resultBean.setStackList(stackList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	
		@Override
		public PendingProformaSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList) {
			PendingProformaSummaryResultBean objBookingSummaries = new PendingProformaSummaryResultBean();
			List podList = new ArrayList();
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				if (!isAgent) {
					podList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.GET_POL(null), new BeanPropertyRowMapper<>(PendingProformaSummary.class),
							new Object[] { voyageNo });
				} else if (!portList.equalsIgnoreCase(null)) {
					podList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.GET_POL(portList), new BeanPropertyRowMapper<>(
							BookingSummary.class), new Object[] { voyageNo });
				}

				objBookingSummaries.setPolList(podList);
				objBookingSummaries.setMessage("success");
			} catch (Exception e) {
				//LOGGER.error("Error in ", e);
			}
			return objBookingSummaries;
		}

		@Override
		public PendingProformaSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList) {
		
			PendingProformaSummaryResultBean objBookingSummaries = new PendingProformaSummaryResultBean();
				List podList = new ArrayList();
				try {
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

					if (!isAgent) {
						podList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_POD, new BeanPropertyRowMapper<>(PendingProformaSummary.class),
								new Object[] { voyageNo });
					} else if (!portList.equalsIgnoreCase(null)) {
						podList = jdbcTemplate.query(ProformaBookingSummaryQueryUtil.GET_POD, new BeanPropertyRowMapper<>(PendingProformaSummary.class),
								new Object[] { voyageNo });
					}
					objBookingSummaries.setPodList(podList);
					objBookingSummaries.setMessage("success");
				} catch (Exception e) {
					//LOGGER.error("Error in ", e);
				}
				return objBookingSummaries;
			}

		@Override
		public PendingProformaSummaryResultBean getBookingdtl() {
		
				
				
				PendingProformaSummaryResultBean objBean= new PendingProformaSummaryResultBean();
				List bookdtlList = new ArrayList();
				try {

					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					bookdtlList = jdbcTemplate.query(PendingProformaSummaryQueryUtil.SELECT_BOOK_DTL, new BeanPropertyRowMapper<>(PendingProformaSummary.class));
					objBean.setBookdtlList(bookdtlList);
					objBean.setMessage("success");
				} catch (Exception e) {
					//LOGGER.error("Error in ", e);
					objBean.setMessage("failure");
				}
				return objBean;
			}

		@Override
		public List<PendingProformaSummary> searchInvoiceDtl(PendingProformaSummary pendingProformaSummary) {

			List<PendingProformaSummary> invoiceDtlList = new ArrayList<>();
			try {
				String sql = PendingProformaSummaryQueryUtil.SEARCH_INVOICE_DTL_PAYMENT_CNTR;//SEARCH_INVOICE_DTL
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				String userCmp = userDetails.getCompanyCode();
			if (pendingProformaSummary.getVesselId() != null && !pendingProformaSummary.getVesselId().isEmpty()) {
					sql += " and vessel_id='" + pendingProformaSummary.getVesselId().trim() + "'";
				}
			
			    if (pendingProformaSummary.getBookDtlId() != null && !pendingProformaSummary.getBookDtlId().isEmpty()) {
				     sql += " and  bd.book_dtl_id='" + pendingProformaSummary.getBookDtlId().trim() + "'";
			    }
			
				if (pendingProformaSummary.getVoyageNo() != null && !pendingProformaSummary.getVoyageNo().isEmpty()) {
					sql += " and voyage_no='" + pendingProformaSummary.getVoyageNo().trim() + "'";
				}
				if (pendingProformaSummary.getPol() != null && !pendingProformaSummary.getPol().isEmpty()) {
					sql += " and pol='" + pendingProformaSummary.getPol().trim() + "'";
				}
				if (pendingProformaSummary.getPod() != null && !pendingProformaSummary.getPod().isEmpty()) {
					sql += " and pod='" + pendingProformaSummary.getPod().trim() + "'";
				}
				if (pendingProformaSummary.getMlo() != null && !pendingProformaSummary.getMlo().isEmpty()) {
					sql += " and mlo='" + pendingProformaSummary.getMlo().trim() + "'";
				}
				if (pendingProformaSummary.getSlot() != null && !pendingProformaSummary.getSlot().isEmpty()) {
					sql += " and slot='" + pendingProformaSummary.getSlot().trim() + "'";
				}
				if (pendingProformaSummary.getCreatedBy() != null && !pendingProformaSummary.getCreatedBy().isEmpty()) {
					sql += "and pir.created_by='" + pendingProformaSummary.getCreatedBy().trim() + "'";
				}
				
				/*if(!userId.equals("E108") && !userId.equalsIgnoreCase("E002") && 
						!userId.equalsIgnoreCase("E427") && 
						!userId.equalsIgnoreCase("E046")){
					sql = sql + " and a.quotation_no not in(select quotation_no from quotation where is_private='Y')";
				}*/
				
				
				/*if(!userCmp.equals("C0001")){
				
					if(userCmp.equals("C0028")){
						if(userId.equals("E685")){
							sql = sql + " and (a.ref_no like 'GSIN%' or v.sector_id in('CIX','GALEX','ADHOC') ) ";
						}else{
							sql = sql + " and (a.ref_no like 'GSIN%' ) ";
						}
					}else if(userCmp.equals("C0029")){
					sql = sql + " and a.ref_no like 'GMIN%' ";	
					}else{
					sql = sql + " and GET_VOYAGE_MKTG(bd.voyage) = '-' ";		
					}
					
				sql = sql + " and (a.SI_COMPANY_CODE = '"+userCmp+"' ";
				
				int chkPayCnt = jdbcTemplate.queryForObject("SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID WHERE form_code = 'F3588' and property_code = 'IA' and USER_ID=?", new Object[] {userId}, Integer.class);
				
				if(chkPayCnt>0){
					sql = sql + " or (a.SI_COMPANY_CODE in (select c.COMPANY_CODE from company_user c, user_rights_new u where user_id = '"+invoiceBean.getUserId()+"' and u.company_user_id = c.company_user_id and u.FORM_PROPERTY_ID='7725') or b.payment_country in (SELECT company_code FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID WHERE form_code = 'F3588' and property_code = 'IA' and USER_ID='"+userId+"'))) ";
				}else{
					sql = sql + " and a.SI_COMPANY_CODE in (select c.COMPANY_CODE from company_user c, user_rights_new u where user_id = '"+invoiceBean.getUserId()+"' and u.company_user_id = c.company_user_id and u.FORM_PROPERTY_ID='7725')) ";
				}
				
				}*/
				
				//SELECT count(*) FROM USER_RIGHTS_NEW URN LEFT JOIN FORM_PROPERTY FP ON FP.FORM_PROPERTY_ID = URN.FORM_PROPERTY_ID LEFT JOIN COMPANY_USER CU on CU.COMPANY_USER_ID = URN.COMPANY_USER_ID WHERE form_code = 'F3588' and property_code = 'IA' and USER_ID='M001'
				
				System.out.println("Pending Profoma Search = " + sql);
				invoiceDtlList = jdbcTemplate.query(sql, new Object[] {  }, new BeanPropertyRowMapper<>(
						PendingProformaSummary.class));
			} catch (Exception e) {
				e.printStackTrace();
			}
			return invoiceDtlList;
		
		}

		@Override
		public List<PendingProformaSummary> searchFreightDtl(PendingProformaSummary pendingProformaSummary) {
			
			List<PendingProformaSummary> invoiceDtlList = new ArrayList<>();
			try {
				String sql = "select * from vw_pro_invoice_main() where 1=1 ";
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				String userCmp = userDetails.getCompanyCode();
				
				//String query="select * from vw_pro_invoice_viewnew() ";
				
			if (pendingProformaSummary.getVesselId() != null && !pendingProformaSummary.getVesselId().isEmpty()) {
					sql += " and vesselId='" + pendingProformaSummary.getVesselId().trim() + "'";
				}
			
			    if (pendingProformaSummary.getVoyageNo() != null && !pendingProformaSummary.getVoyageNo().isEmpty()) {
				     sql += " and voyageNo='" + pendingProformaSummary.getVoyageNo().trim() + "'";
			    }
			
			  
				invoiceDtlList = jdbcTemplate.query(sql, new Object[] {}, new BeanPropertyRowMapper<>(PendingProformaSummary.class));
			}catch (DataAccessException e) {
				//LOGGER.error("Error in addCodeStandard", e);
			
		}
			return invoiceDtlList;
		}
		
		
}
		
		
		

		