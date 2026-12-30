package com.feedertech.operations.StackcaReport;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;




@Repository
public class StackcaReportDaoImpl implements StackcaReportDao{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<StackcaReportBean> List() throws Exception {
		List<StackcaReportBean> list = new ArrayList<>();
		StackcaReportBean bean2 = new StackcaReportBean();
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
     
			list = jdbcTemplate.query(StackcaReportQueryUtil.CA_HDR_LIST ,
					new BeanPropertyRowMapper<>(StackcaReportBean.class));

   
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	
	
	@Override
	public List<StackcaReportBean> SubList() throws Exception {
		List<StackcaReportBean> sublist = new ArrayList<>();
		StackcaReportBean bean2 = new StackcaReportBean();
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
     
			sublist = jdbcTemplate.query(StackcaReportQueryUtil.CA_DTL_LIST ,
					new BeanPropertyRowMapper<>(StackcaReportBean.class));

   
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sublist;
	}
	

	@Override
	public List<StackcaReportBean> searchportDtl(StackcaReportBean objStackcaReportBean) throws Exception {
		List<StackcaReportBean> alLoadingSummaryBean = new ArrayList<>();
		//StackcaReportBean obj = null;
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
	
			if (objStackcaReportBean.getStackusage()!= null && !objStackcaReportBean.getStackusage().isEmpty()) {
		        whereCond = whereCond + " and stack_usage_id='" + objStackcaReportBean.getStackusage() + "'";
	      	}
			
			if (objStackcaReportBean.getPol() != null && !objStackcaReportBean.getPol().isEmpty()) {
		        whereCond = whereCond + " and pol='" + objStackcaReportBean.getPol()+ "'";
	        }

			if (objStackcaReportBean.getPod() != null && !objStackcaReportBean.getPod().isEmpty()) {
				whereCond = whereCond + " and pod='" + objStackcaReportBean.getPod()+ "'";
			}
			
			
			if (objStackcaReportBean.getCorrectionId() != null && !objStackcaReportBean.getCorrectionId().isEmpty()) {
				whereCond = whereCond + " and ca_hdr_no='" + objStackcaReportBean.getCorrectionId()+ "'";
			}
			
			if (objStackcaReportBean.getFromDate() != null && !objStackcaReportBean.getFromDate().isEmpty()) {
				whereCond = whereCond + " and requested_dt::date>=to_date('" + objStackcaReportBean.getFromDate() + "','dd/mm/yyyy')";
			}

			if (objStackcaReportBean.getToDate() != null && !objStackcaReportBean.getToDate().isEmpty()) {
				whereCond = whereCond + " and requested_dt::date <=to_date('" + objStackcaReportBean.getToDate() + "','dd/mm/yyyy')";
			}
			
			if (objStackcaReportBean.getStatus() != null  && !objStackcaReportBean.getStatus().equals("B") ){
				whereCond += " and status ='" + objStackcaReportBean.getStatus() + "'";
		} else {
				whereCond += " and status in ('B','A','R','P')";
		}
			
	    	String str = StackcaReportQueryUtil.SEARCH_LIST + whereCond;
			new BeanPropertyRowMapper<>(StackcaReportBean.class);
	    	
	    	List<Map<String, Object>> rows = jdbcTemplate.queryForList(str);
	    	StackcaReportBean obj = null;
	    	for (Map<String, Object> row : rows) {
	    		

				obj = new StackcaReportBean();
				obj.setCorrectionId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("correctionId"))));
				obj.setPol(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))));
				obj.setPod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pod"))));
				/*obj.setStatus(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("status"))));*/
				/*obj.setRequestdate(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("requestdate"))));*/
				obj.setStackinvoice(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("stackinvoice"))));
				obj.setStackusage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stackusage"))));
				
				obj.setRequestby(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("requestby"))));
				obj.setRequestdate(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("requestdate"))));
				obj.setRejectby(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejectby"))));
				obj.setRejecteddate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejecteddate"))));
				obj.setApprovedby(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("approvedby"))));
				
				
				obj.setSubList(false);
				List<StackcaReportBean> alList=jdbcTemplate.query(StackcaReportQueryUtil.CA_DTL_LIST, new Object[] { obj.getCorrectionId() },new BeanPropertyRowMapper<>(StackcaReportBean.class));
				//obj.setSubCorrectionReqList(new ArrayList<LoadingSummaryCorrectionBean>());
				obj.setSubCorrectionReqList(alList);
				alLoadingSummaryBean.add(obj);
		
	    	}
	    	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alLoadingSummaryBean;
	}
	
	
	
	
	
	public String search(StackcaReportBean objStackcaReportBean) throws SQLException {

		String whereCond = "";
		if (objStackcaReportBean.getStackusage()!= null && !objStackcaReportBean.getStackusage().isEmpty()) {
	        whereCond = whereCond + " and stack_usage_id='" + objStackcaReportBean.getStackusage() + "'";
      	}
		
		if (objStackcaReportBean.getPol() != null && !objStackcaReportBean.getPol().isEmpty()) {
	        whereCond = whereCond + " and pol='" + objStackcaReportBean.getPol()+ "'";
        }

		if (objStackcaReportBean.getPod() != null && !objStackcaReportBean.getPod().isEmpty()) {
			whereCond = whereCond + " and pod='" + objStackcaReportBean.getPod()+ "'";
		}
		
		
		if (objStackcaReportBean.getCorrectionId() != null && !objStackcaReportBean.getCorrectionId().isEmpty()) {
			whereCond = whereCond + " and ca_hdr_no='" + objStackcaReportBean.getCorrectionId()+ "'";
		}
		
		if (objStackcaReportBean.getFromDate() != null && !objStackcaReportBean.getFromDate().isEmpty()) {
			whereCond = whereCond + " and requested_dt::date>=to_date('" + objStackcaReportBean.getFromDate() + "','dd/mm/yyyy')";
		}

		if (objStackcaReportBean.getToDate() != null && !objStackcaReportBean.getToDate().isEmpty()) {
			whereCond = whereCond + " and requested_dt::date <=to_date('" + objStackcaReportBean.getToDate() + "','dd/mm/yyyy')";
		}
		
		return whereCond;
	}




	@Override
	public StackcaReportResultBean getVoyage() {
		
		StackcaReportResultBean resultBean = new StackcaReportResultBean();
		List<StackcaReportBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(StackcaReportQueryUtil.VoyageDropDown, new BeanPropertyRowMapper<>(StackcaReportBean.class));
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			/*//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure")*/;
			e1.printStackTrace();
		}

		return resultBean;
		
	}
	
	@Override
	public List<Map<String, Object>> invoiceAuditRpt(StackcaReportBean reffbean){
		List<Map<String, Object>> row = new ArrayList<Map<String,Object>>();
		try{
			String checkCond ="";
			String crossTabHdrs = jdbcTemplate.queryForObject(StackcaReportQueryUtil.get_dynamic_headers,new Object[]{reffbean.getVoycode(),reffbean.getServiceCode(),reffbean.getCustomerCode()},String.class);
			System.out.println(StackcaReportQueryUtil.report_query_1+crossTabHdrs+StackcaReportQueryUtil.report_query_final);
			
			if(reffbean.getVoycode() != null && !reffbean.getVoycode().isEmpty())
			{
				checkCond = checkCond +" and lo.VOYAGE_id='" + reffbean.getVoycode() + "'";
			}
			
			if(reffbean.getServiceCode() != null && !reffbean.getServiceCode().isEmpty())
			{
				checkCond = checkCond +" and voy.sector_id = '" + reffbean.getServiceCode() + "'";
			}
			
			if(reffbean.getCustomerCode() != null && !reffbean.getCustomerCode().isEmpty())
			{
				checkCond = checkCond +" and lo.mlo ='" + reffbean.getCustomerCode() + "'";
			}
			
			/*and lo.VOYAGE_id = '"+reffbean.getVoycode()+"' and voy.sector_id = '"+reffbean.getServiceCode()+"' and lo.mlo = '"+reffbean.getCustomerCode()+"' */
			String Where = " WHERE LO.APPROVED_BY IS NOT NULL " + checkCond + " ORDER BY VOYAGE_id,LO.pol,LO.pod,MLONAME,port_sequence), "
					+ " inv_dtl as (select * from crosstab($$ "
					+ " select bl_no, sur_id||'-'||container_type_id, amount_bc from (select * from of_invoice_dtl_rp('','"+reffbean.getVoycode()+"','"+reffbean.getServiceCode()+"','"+reffbean.getCustomerCode()+"') where qty!=0 and rate!=0 )res order by bl_no, sur_id||'-'||container_type_id$$, "
					+ " $$ "
					+ " select distinct sur_id||'-'||container_type_id from (select * from of_invoice_dtl_rp('','"+reffbean.getVoycode()+"','"+reffbean.getServiceCode()+"','"+reffbean.getCustomerCode()+"') where qty!=0 and rate!=0 )res order by sur_id||'-'||container_type_id$$) "
					+ " ct( bl text,";
			System.out.println(StackcaReportQueryUtil.report_query_1+Where+crossTabHdrs+StackcaReportQueryUtil.report_query_final);
			row = jdbcTemplate.queryForList(StackcaReportQueryUtil.report_query_1+Where+crossTabHdrs+StackcaReportQueryUtil.report_query_final);
 
		}catch(Exception e){
			e.printStackTrace();
		}
		return row;
	}

}	
