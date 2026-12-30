package com.feedertech.reports.sailings;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class SailingsReportDAOImpl implements SailingsReportDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;
	private static final String SAILING_DATE_CONDITION = " and LOADING.SAILING_DT::date<=to_Date('";
	public static final String defaultCompCode= "C0000";
	private static final String DATE_FORMAT_CLAUSE = "','dd/mm/yyyy') ";
	private static final String fromDate = "fromDate";
	private static final String toDate = "toDate";

	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<SelectivityBean> companyList1 = new ArrayList<>();
			SelectivityBean selObj = new SelectivityBean();
			selObj.setId(defaultCompCode);
			selObj.setText("ALL");
			companyList1.add(selObj);
			List<SelectivityBean> companyList2 = jdbcTemplate.query(SailingsReportQueryUtil.GET_COMPANY_LIST,new Object[] {userId }, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
			companyList.addAll(companyList1);
			companyList.addAll(companyList2);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}

	@Override
	public List<SailingsReportBean> getSailingsReportOld(SailingsReportBean sailingsReportBean) {
		List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();
		try {
			String sailingCont = "  ";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				String userId = userDetails.getUserId();
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				sailingCont = sailingCont + " LOADING.COMPANY_CODE in ('" + Cmpny + "')   ";
			}
			
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& !sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				sailingCont = sailingCont + " LOADING.COMPANY_CODE='" + sailingsReportBean.getCompanyCode() + "'   ";
			}
			if (sailingsReportBean.getWeek() != null && !sailingsReportBean.getWeek().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks,(Object) new Object[] {sailingsReportBean.getWeek(),sailingsReportBean.getYear()});
				for (Map row : rows) {
					sailingsReportBean.setFromDate(row.get(fromDate).toString());
					sailingsReportBean.setToDate(row.get(toDate).toString());
				}
				String fromDate = sailingsReportBean.getFromDate();
				String toDate = sailingsReportBean.getToDate();
				sailingCont = sailingCont + " and LOADING.SAILING_DT::date>=to_Date('" + fromDate + DATE_FORMAT_CLAUSE;
				sailingCont = sailingCont + SAILING_DATE_CONDITION + toDate + DATE_FORMAT_CLAUSE;

			} else {
				if (sailingsReportBean.getFromDate() != null && !sailingsReportBean.getFromDate().isEmpty()) {
					sailingCont = sailingCont + " and  LOADING.SAILING_DT::date>=to_Date('" + sailingsReportBean.getFromDate().trim() + DATE_FORMAT_CLAUSE;
					if (sailingsReportBean.getToDate() != null && !sailingsReportBean.getToDate().isEmpty()) {
						sailingCont = sailingCont + SAILING_DATE_CONDITION + sailingsReportBean.getToDate().trim() + DATE_FORMAT_CLAUSE;
					}
				}

			}
			if(sailingsReportBean.getCompanyCode().equals("C0003")){
	//		sailingCont = sailingCont + " and LOADING.voy_third_party='T' and LOADING.activity_code <> 'A0004' and LOADING.activity_code <> 'A0014'  ORDER BY VOYAGE, POL,SAILINGDATE";
			sailingCont = sailingCont + " and LOADING.activity_code <> 'A0004' and LOADING.activity_code <> 'A0014'  ORDER BY week, VOYAGE, POL,SAILINGDATE";

			}else{
		//		sailingCont = sailingCont+" and (LOADING.voy_third_party ='T'  and LOADING.activity_code!='A0002' ) and (LOADING.sect_code not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','IG-1','CIX','GALEX','CSC','SGS','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or ((LOADING.SECTOR_NAME,LOADING.VESSEL_OPERATOR) in(select'UAE-UMQ'::text,'TEHEMA'::text) ) or (LOADING.activity_code='A0003') ) and (LOADING.sect_code not in('IWCS') ) and ((LOADING.sect_code,LOADING.activity_code) not in(select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text) ) ORDER BY VOYAGE, POL,SAILINGDATE";			
				sailingCont = sailingCont+" and ( LOADING.activity_code!='A0002' ) and (LOADING.sect_code not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','IG-1','CIX','GALEX','CSC','SGS','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or ((LOADING.SECTOR_NAME,LOADING.VESSEL_OPERATOR) in(select'UAE-UMQ'::text,'TEHEMA'::text) ) or (LOADING.activity_code='A0003') ) and (LOADING.sect_code not in('IWCS') ) and ((LOADING.sect_code,LOADING.activity_code) not in(select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text) ) ORDER BY week, VOYAGE, POL,SAILINGDATE";

			}
				sailingsReportBeanList = jdbcTemplate.query(SailingsReportQueryUtil.GET_SAILING_REPORT_LIST + sailingCont,
						new BeanPropertyRowMapper<>(SailingsReportBean.class));
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingsReportBeanList;
	}
	
	@Override
	public List<SailingsReportBean> getSailingsReport(SailingsReportBean sailingsReportBean) {
		List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();
		try {
			String sailingCont = "  ";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				String userId = userDetails.getUserId();
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				sailingCont = sailingCont + " LOADING.COMPANY_CODE in ('" + Cmpny + "')   ";
			}
			
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& !sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				sailingCont = sailingCont + " LOADING.COMPANY_CODE='" + sailingsReportBean.getCompanyCode() + "'   ";
			}
			if (sailingsReportBean.getWeek() != null && !sailingsReportBean.getWeek().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks,(Object) new Object[] {sailingsReportBean.getWeek(),sailingsReportBean.getYear()});
				for (Map row : rows) {
					sailingsReportBean.setFromDate(row.get(fromDate).toString());
					sailingsReportBean.setToDate(row.get(toDate).toString());
				}
				String fromDate = sailingsReportBean.getFromDate();
				String toDate = sailingsReportBean.getToDate();
				sailingCont = sailingCont + " and LOADING.SAILING_DT::date>=to_Date('" + fromDate + DATE_FORMAT_CLAUSE;
				sailingCont = sailingCont + SAILING_DATE_CONDITION + toDate + DATE_FORMAT_CLAUSE;

			} else {
				if (sailingsReportBean.getFromDate() != null && !sailingsReportBean.getFromDate().isEmpty()) {
					sailingCont = sailingCont + " and  LOADING.SAILING_DT::date>=to_Date('" + sailingsReportBean.getFromDate().trim() + DATE_FORMAT_CLAUSE;
					if (sailingsReportBean.getToDate() != null && !sailingsReportBean.getToDate().isEmpty()) {
						sailingCont = sailingCont + SAILING_DATE_CONDITION + sailingsReportBean.getToDate().trim() + DATE_FORMAT_CLAUSE;
					}
				}

			}
			if(sailingsReportBean.getCompanyCode().equals("C0003")){
		//	sailingCont = sailingCont + " and LOADING.voy_third_party='T' and LOADING.activity_code <> 'A0004' and LOADING.activity_code <> 'A0014'  ORDER BY VOYAGE, POL,SAILINGDATE";
				sailingCont = sailingCont + " and  LOADING.activity_code <> 'A0004' and LOADING.activity_code <> 'A0014'  ORDER BY week, VOYAGE, POL,SAILINGDATE";

			
			}else{
				// sailingCont = sailingCont+" and (LOADING.voy_third_party ='T'  and LOADING.activity_code!='A0002' ) and (LOADING.sect_code not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','IG-1','CIX','GALEX','CSC','SGS','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or ((LOADING.SECTOR_NAME,LOADING.VESSEL_OPERATOR) in(select'UAE-UMQ'::text,'TEHEMA'::text) ) or (LOADING.activity_code='A0003') ) and (LOADING.sect_code not in('IWCS') ) and ((LOADING.sect_code,LOADING.activity_code) not in(select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text )) ORDER BY VOYAGE, POL,SAILINGDATE";
				sailingCont = sailingCont+" and ( LOADING.activity_code!='A0002' ) and (LOADING.sect_code not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','IG-1','CIX','GALEX','CSC','SGS','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or ((LOADING.SECTOR_NAME,LOADING.VESSEL_OPERATOR) in(select'UAE-UMQ'::text,'TEHEMA'::text) ) or (LOADING.activity_code='A0003') ) and (LOADING.sect_code not in('IWCS') ) and ((LOADING.sect_code,LOADING.activity_code) not in(select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text )) ORDER BY week, VOYAGE, POL,SAILINGDATE";

				
			}
				sailingsReportBeanList = jdbcTemplate.query(SailingsReportQueryUtil.GET_SAILING_REPORT_LIST + sailingCont,
						new BeanPropertyRowMapper<>(SailingsReportBean.class));
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingsReportBeanList;
	}

	@Override
	public List<SailingsReportBean> getVoyageCompletionListOld(SailingsReportBean sailingsReportBean) {
		List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();
		try {
			String sailingCont = "  ";
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				String userId = userDetails.getUserId();
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				sailingCont = sailingCont + "  company_wise in ('" + Cmpny + "') and ";
			}
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& !sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				sailingCont = sailingCont + "  company_wise='" + sailingsReportBean.getCompanyCode() + "' and ";
			}
			if (sailingsReportBean.getWeek() != null && !sailingsReportBean.getWeek().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks, (Object)new Object[] {sailingsReportBean.getWeek(),sailingsReportBean.getYear()});
				for (Map row : rows) {
					sailingsReportBean.setFromDate(row.get(fromDate).toString());
					sailingsReportBean.setToDate(row.get(toDate).toString());
				}
				String fromDate = sailingsReportBean.getFromDate();
				String toDate = sailingsReportBean.getToDate();
				sailingCont = sailingCont + "  voyageCompletionDt::date>=to_Date('" + fromDate	+ DATE_FORMAT_CLAUSE;
				sailingCont = sailingCont + " and  voyageCompletionDt::date<=to_Date('" + toDate + DATE_FORMAT_CLAUSE;

			} else {
				if (sailingsReportBean.getFromDate() != null && !sailingsReportBean.getFromDate().isEmpty()) {
					sailingCont = sailingCont + " voyageCompletionDt::date>=to_Date('" + sailingsReportBean.getFromDate().trim()
							+ DATE_FORMAT_CLAUSE;
					if (sailingsReportBean.getToDate() != null && !sailingsReportBean.getToDate().isEmpty()) {
						sailingCont = sailingCont + " and voyageCompletionDt::date<=to_Date('" + sailingsReportBean.getToDate().trim()
								+ DATE_FORMAT_CLAUSE;
					}
				}

			}
				sailingCont = sailingCont + " ORDER BY  voyageCommenceDt,voyageCompletionDt";

				sailingsReportBeanList = jdbcTemplate.query(SailingsReportQueryUtil.GET_VOYAGE_COMPLETION_LIST_OLD_CRT + sailingCont,
						new BeanPropertyRowMapper<>(SailingsReportBean.class));
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingsReportBeanList;
	} 
	
	@Override
	public List<SailingsReportBean> getVoyageCompletionList(SailingsReportBean sailingsReportBean) {
		List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();
		try {
			String sailingCont = "  ";
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				String userId = userDetails.getUserId();
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				sailingCont = sailingCont + "  company_wise in ('" + Cmpny + "') and ";
			}
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& !sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
				sailingCont = sailingCont + "  company_wise='" + sailingsReportBean.getCompanyCode() + "' and ";
			}
			if (sailingsReportBean.getWeek() != null && !sailingsReportBean.getWeek().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks,(Object) new Object[] {sailingsReportBean.getWeek(),sailingsReportBean.getYear()});
				for (Map row : rows) {
					sailingsReportBean.setFromDate(row.get(fromDate).toString());
					sailingsReportBean.setToDate(row.get(toDate).toString());
				}
				String fromDate = sailingsReportBean.getFromDate();
				String toDate = sailingsReportBean.getToDate();
				sailingCont = sailingCont + "  voyageCompletionDt::date>=to_Date('" + fromDate	+ DATE_FORMAT_CLAUSE;
				sailingCont = sailingCont + " and  voyageCompletionDt::date<=to_Date('" + toDate + DATE_FORMAT_CLAUSE;

			} else {
				if (sailingsReportBean.getFromDate() != null && !sailingsReportBean.getFromDate().isEmpty()) {
					sailingCont = sailingCont + " voyageCompletionDt::date>=to_Date('" + sailingsReportBean.getFromDate().trim()
							+ DATE_FORMAT_CLAUSE;
					if (sailingsReportBean.getToDate() != null && !sailingsReportBean.getToDate().isEmpty()) {
						sailingCont = sailingCont + " and voyageCompletionDt::date<=to_Date('" + sailingsReportBean.getToDate().trim()
								+ DATE_FORMAT_CLAUSE;
					}
				}

			}
				sailingCont = sailingCont + " ORDER BY  voyageCommenceDt,voyageCompletionDt";

				sailingsReportBeanList = jdbcTemplate.query(SailingsReportQueryUtil.GET_VOYAGE_COMPLETION_LIST + sailingCont,
						new BeanPropertyRowMapper<>(SailingsReportBean.class));
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingsReportBeanList;
	} 
	
	@Override
	public List<SailingsReportBean> getVoyageCompletionList_sing(SailingsReportBean sailingsReportBean) {
		List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();
		try {
			String sailingCont = "";
			String company="";
			
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()) {
			    if (sailingsReportBean.getCompanyCode().equals(defaultCompCode)) {
			        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			        String userId = userDetails.getUserId();
			        String cmpny = jdbcTemplate.queryForObject(
			            SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, 
			            new Object[]{userId}, 
			            String.class
			        );
			        company = "   company_wise in ('" + cmpny + "') and ";
			    } else {
			        company = "   company_wise ='" + sailingsReportBean.getCompanyCode() + "' ";
			    }
			}
			
			if (sailingsReportBean.getWeek() != null && !sailingsReportBean.getWeek().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks, (Object) new Object[] {sailingsReportBean.getWeek(),sailingsReportBean.getYear()});
				for (Map row : rows) {
					sailingsReportBean.setFromDate(row.get(fromDate).toString());
					sailingsReportBean.setToDate(row.get(toDate).toString());
				}
				String fromDate = sailingsReportBean.getFromDate();
				String toDate = sailingsReportBean.getToDate();
				sailingCont = sailingCont + " where voyagecompletionDt::date>=to_Date('" + fromDate	+ DATE_FORMAT_CLAUSE;
				sailingCont = sailingCont + " and voyagecompletionDt::date<=to_Date('" + toDate + DATE_FORMAT_CLAUSE;
			} else {
				if (sailingsReportBean.getFromDate() != null && !sailingsReportBean.getFromDate().isEmpty()) {
					sailingCont = sailingCont + "  where voyagecompletionDt::date>=to_Date('" + sailingsReportBean.getFromDate().trim()
							+ DATE_FORMAT_CLAUSE;
					if (sailingsReportBean.getToDate() != null && !sailingsReportBean.getToDate().isEmpty()) {
						sailingCont = sailingCont + " and voyagecompletionDt::date<=to_Date('" + sailingsReportBean.getToDate().trim()
								+ DATE_FORMAT_CLAUSE;
					}
				}

			}
			
			String query1 = " set datestyle to DMY" ;
			jdbcTemplate.execute(query1);
			
			String query =" with voy as "+
					" ( "+
					" select vessel_id,voyage_id,sector_id,sch_start_date,sch_end_date,vessel_optr from voyage  where (third_party='S' or Activity_code='A0004' or Activity_code='A0014')  and " +company +
					" )  , commence as ( "+
					" select voyage_id,to_char(vessel_arrived_harbour,'DD/MM/YYYY' )  as voyageCommenceDt  from vessel_arrival_hdr where  voyage_id in (select voyage_id from voy ) and port_sequence::int=1 "+
					" ),arrival_pres_records as ( "+
					" select * from ( "+
					" select  vessel_id,voyage_id,sector_id,voyageCommenceDt,( select to_char(vessel_arrived_harbour,'DD/MM/YYYY' )  as voyagecompletionDt from vessel_arrival_hdr where  voyage_id in "+ 
					" ( select voyage_id from voyage where pre_voyage= a.voyage_id limit 1) and  port_sequence::int=1  ),vessel_optr "+
					" from voy a inner join commence using (voyage_id) order by a.voyage_id) t where  nullif(voyagecompletionDt,'') is not null  "+
					"  ),arrival_not_present_rec as "+
					" ( "+
					" select  vessel_id,voyage_id,sector_id,to_char(sch_start_date,'DD/MM/YYYY' ) voyageCommenceDt,to_char(sch_end_date,'DD/MM/YYYY' ) voyagecompletionDt,vessel_optr from voy  "+
					" where voyage_id not in (select voyage_id from arrival_pres_records ) "+
					" ), c as "+
					" ( "+
					" select vessel_id,voyage_id,sector_id,voyageCommenceDt,voyagecompletionDt,vessel_optr from arrival_pres_records union  "+
					" select vessel_id,voyage_id,sector_id,voyageCommenceDt,voyagecompletionDt,vessel_optr from arrival_not_present_rec "+
					" ) "+
					" select  voyage_id voyage,vessel_name vesselName,sector_id sectorName ,voyageCommenceDt voyageCommenceDt ,voyagecompletionDt voyageCompletionDt,'Completed' as voyageStatus,vessel_optr as vesselOperator  from c inner join vessel_master on vessel_id=vessel_code  "+ sailingCont + " ORDER BY  voyagecompletionDt::date"  ;
			
			sailingsReportBeanList = jdbcTemplate.query(query,	new BeanPropertyRowMapper<>(SailingsReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingsReportBeanList;
	}

	@Override
	public SailingsReportBean getWeek(String week,String year) throws CustomException {
		SailingsReportBean sailingsReportBean = new SailingsReportBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks, (Object) new Object[] {week,year});
			for (Map row : rows) {
				sailingsReportBean.setFromDate(row.get(fromDate).toString());
				sailingsReportBean.setToDate(row.get(toDate).toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return sailingsReportBean;
	}

}
