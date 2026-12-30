package com.feedertech.salesmktg.allquotation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class AllQuotationDAOImpl implements AllQuotationDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AllQuotationDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<AllQuotationBean> getQuotation(String quotation) {

		List<AllQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String query1 =AllQuotationQueryUtil.GET_QUOTATION ;
			String query2 =AllQuotationQueryUtil.GET_RATEREQ ;
			String location="";			 
			location=userDetails.getCompanyCode();
			if(agentId){
				query1 = query1 + " AND created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				query2 = query2 + " AND created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			} 
			  
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query1 = query1 + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			 
			
			query1 =query1 + "  and  quotation_no like '%"
					+ checkData(quotation).toUpperCase().trim() + "%'   ";
			 
			query2 =query2 + "  and  quotation_no like '%"
					+ checkData(quotation).toUpperCase().trim() + "%'   ";
			
			String query ="select quotation_no quotationNo from ("+query1+" union "+query2+") a limit 10";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				AllQuotationBean bean = new AllQuotationBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	
		
	@Override
	public List<AllQuotationBean> searchQuoation(AllQuotationBean quotationBean) {
		List<AllQuotationBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
 			String validTo = quotationBean.getValidTo();
 			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
 			String location="";
			location=userDetails.getCompanyCode();
			String termsofshipment=quotationBean.getTermsofshipment();
			String query1 =  " select created_dt,quotation_type quotationType, q.quotation_no quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,mlo_id, b.mlo_short_name||'-'||b.mlo_name mloName,qpp.terms_of_shipment  termsofshipment, "+
					" pol,pod,case when qpp.quotation_no like '%QO%' then qpp.remarks else q.remarks end quotremarks,"+
					  " to_char(valid_from,'dd/mm/yyyy') validFrom,to_char(valid_till,'dd/mm/yyyy') validTill,'' as status from quotation q, quotation_port_pair qpp,"+
					"  mlo_master b where mlo_id = b.mlo_code  and q.quotation_no=qpp.quotation_no and q.active='Y' and qpp.active='Y'";
 
			String query2 =  " select  created_dt,quotation_type quotationType,q.quotation_no quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,mlo_id, b.mlo_short_name||'-'||b.mlo_name mloName,qpp.terms_of_shipment  termsofshipment, "+
					" pol,pod, case when qpp.quotation_no like '%RRT%' then q.remarks else qpp.remarks end   quotremarks,"+
					  " to_char(valid_from,'dd/mm/yyyy') validFrom,to_char(valid_till,'dd/mm/yyyy') validTill,qpp.STATUS as status from cust_rate_req q, cust_rate_req_port_pair qpp,"+
					"  mlo_master b where mlo_id = b.mlo_code  and q.quotation_no=qpp.quotation_no and q.active='Y' and  (qpp.active is null or qpp.active = '' or qpp.active != 'N' ) and qpp.STATUS  not like  'REJECTED' and q.quotation_no not in (select old_quotation_no from quotation where old_quotation_no is not null) ";
 
			String query ="";
		 
			//System.out.println(query);
			if(agentId){
				if(location.equals("C0028")){
					query = query + " and (Q.created_by in (select emp_id from employee_master where company_code ='"+location+"') or (qpp.sector is not null and qpp.sector!='' and qpp.sector in ('CIX','GALEX')) ) ";
				}else{
					query = query + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";					
				}
			}
			
			if(location.equals("C0028")){
				if (userId.equalsIgnoreCase("E685") || userId.equalsIgnoreCase("E753") || userId.equalsIgnoreCase("E754") || userId.equalsIgnoreCase("E829") || userId.equalsIgnoreCase("E830") || userId.equalsIgnoreCase("E1416") || userId.equalsIgnoreCase("E980") || userId.equalsIgnoreCase("E1141") || userId.equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401")) {
					query = query + " and (qpp.sector in ('CIX','GALEX','CSC','ADHOC (SIN)','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','FAS','COSMOS')) ";
				} else {
					query = query + " and (qpp.sector in ('CIX','GALEX')) ";					
				}
			}
			 
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				if(userId.matches("E016")){
					query = query + " and (qpp.sector is not null and qpp.sector!='' and qpp.sector in ('UAE-UMQ','BMS')) ";
				} else if (userId.matches("E364|E435|E899")) {
					if (userId.matches("E364|E899")) {
						query = query + " and (case when Q.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
					} else {
						query = query + " and (case when Q.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
					}
				} else{
					query1 = query1 + " and (is_private is null or is_private ='' or is_private ='N')";					
				}
				
			}
  
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				query = query + " AND upper(qpp.terms_of_shipment) like '" + termsofshipment.toUpperCase() + "'";
			}
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			 
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(QPP.POL) in ('" + poliso + "') ";
			}

			 
			 
			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND get_port_iso(QPP.POD) in ('" + podiso + "') ";
			}
			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL in ('" + pol + "')";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD in ('" + pod + "')";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND (upper(b.MLO_code) in ('"+mloshtname+"'))";//  LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			
			 
			 String finalquery="select *,coalesce(substr(quotremarks,0,(case WHEN"+
					  " strpos(substr(quotremarks, 1),'<>')=0 THEN "
					  + "length(quotremarks) "
					  + "ELSE strpos(substr(quotremarks, 1),'<>')-1 END)),'') as remarks  from ("+query1 +query +"union"+query2 +query +  ") a   " ;

			 if(checkData(query).isEmpty()){
				 finalquery= finalquery+" order by created_dt desc limit 100";
			 }else{
				 finalquery= finalquery+" order by  to_date(a.validTill,'dd/mm/yyyy') desc";
			 }
//			 System.out.println(finalquery);
			lQuotationBean = jdbcTemplate.query(finalquery ,new Object[]{}, new BeanPropertyRowMapper<>(AllQuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3569","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lQuotationBean;

	}
	@Override
	public List<Map<String, Object>> generateExcel(AllQuotationBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			boolean isactive = quotationBean.isIsactive();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId = userDetails.isAgent();
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
			String servicecompany=quotationBean.getSectorcompany();
			String type=quotationBean.getType();
			String location="";
			location=userDetails.getCompanyCode();
			String verify=quotationBean.getVerifyflag();
			String prmocst=quotationBean.isPrmoc()?"Y":"N";
			String validCreated = quotationBean.getValidCreated();
			String sector = quotationBean.getSector();
			String termsofshipment=quotationBean.getTermsofshipment();
			String query = " SELECT DISTINCT terms_of_shipment as termsofshipment,quotation_type,get_payer_shortname(qPP.shipper_id) payername,get_company_master_location(sec_company_code) sectorcompany,qpp.terms_of_shipment termsofshipment, qpp.qpp_id, QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end  as approveby,BA.mlo_short_name||'-'||BA.MLO_NAME mloName,qpp.VALID_TILL,QPP.pol,QPP.pod,QPP.SECTOR sector,  "
					+" Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt, q.CREATED_DT, "
					+" coalesce(substr(coalesce(QPP.remarks,q.remarks),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(COALESCE(QPP.remarks,q.REMARKS)) ELSE strpos(substr(coalesce(QPP.remarks,Q.REMARKS), 1),'<>')-1 END)+1),'') remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') validTill"
					+ " ,m20,m40,m45,d20,d40,d45,r20,r40,r45,imcom20,imcom40,imcom45,imcod20,imcod40,imcod45,imco51d20,imco51d40,"
					+ "imco51d45,cbrd20,cbrd40,cbrd45,ewrid20,ewrid40,ewrid45,phcm20,phcm40,phcm45,phcd20,phcd40,phcd45,thcd20,thcd40,"
					+ "thcd45,crsd20,crsd40,crsd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,thcm20,thcm40,thcm45,ri20,ri40,r45,overweightd20,overweightd40,overweightd45,rated20,rated40,rated45,crsrd20,crsrd40,crsrd45,odod20,odod40,odod45,tsthcm20,tsthcm40,tsthcm45,tsthcd20,tsthcd40,tsthcd45,crsrm20,crsrm40,crsrm45,TO_CHAR(q.quotation_dt,'DD/MM/YYYY') quotation_dt,Q.sub_slot as subslot  "
					+" FROM cust_rate_req Q"
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"
					+" inner join cust_rate_req_port_pair QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"
					+" inner join vw_crr_mlos_tues qcc on qcc.QUOTATION_NO= q.QUOTATION_NO and qpp.qpp_id=qcc.qpp_id"
					+" left join sector_master on sector_master.sector_code= QPP.SECTOR  "
					+" left join employee_master e on e.emp_id=? ";
			
			
					System.out.println(isactive);
			// like 'QO%'
					
					
					String wherecondition=" where  Q.QUOTATION_NO is not null";
					
					if(checkData(type).equals("QT")){
						wherecondition = wherecondition + " AND Q.QUOTATION_NO like 'QT%'";
					}
					
			if(!isactive){
				wherecondition = wherecondition + " AND QPP.ACTIVE='N'";
			}else{
				wherecondition = wherecondition + " AND QPP.ACTIVE='Y'";
			}
			if(agentId){
				if(location.equals("C0028")){
					wherecondition = wherecondition + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"' or (qpp.sector is not null and qpp.sector!='' and qpp.sector in ('CIX','GALEX')) )";
				}else{
					wherecondition = wherecondition + " AND Q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";					
				}
			}
			
			if(location.equals("C0028")){
				wherecondition = wherecondition + " and (qpp.sector in ('CIX','GALEX')) ";
			}
			
			if(!"".equals(servicecompany) && servicecompany != null){
				wherecondition = wherecondition + " AND sec_company_code='" + servicecompany + "' ";
			}
			if(!checkData(prmocst).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(Q.is_prmoc,'N')='"+prmocst+"'";
			}
//			if(!location.equalsIgnoreCase("C0001") && !agentId && !userId.equalsIgnoreCase("M001") ) {
//				 
//				wherecondition = wherecondition + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
//				 
//			}
			
			
			 if(location.equalsIgnoreCase("C0001") && !agentId && (userId.equals("E276") || userId.equals("E461") ||   userId.equals("E557") || userId.equals("E640") || userId.equals("E1447") || userId.equals("E792") || userId.equals("E807"))){
				 wherecondition =wherecondition + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (QPP.SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR ='') ";
			 }
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				wherecondition = wherecondition + " and (crr_is_private is null or crr_is_private ='' or crr_is_private ='N')";
				
			}
			if(!checkData(sector).isEmpty()){
				wherecondition = wherecondition + " AND QPP.SECTOR in ('"+sector+"')";
			}
			if (!"".equals(quotationNo) && quotationNo != null) {
				wherecondition = wherecondition + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(termsofshipment) && termsofshipment != null) {
				wherecondition = wherecondition + " AND upper(Qpp.terms_of_shipment) like '" + termsofshipment.toUpperCase() + "'";
			}
			if (!"".equals(poliso) && poliso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POL)='" + poliso + "' ";
			}
			if(!checkData(verify).isEmpty()){
				wherecondition = wherecondition + " AND null_or_empty(verify_flag,'N')='" + verify + "' ";
			}
			if (!"".equals(podiso) && podiso != null) {
				wherecondition = wherecondition + " AND get_port_iso(QPP.POD)='" + podiso + "' ";
			}
			if (!"".equals(pol) && pol != null) {
				wherecondition = wherecondition + " AND QPP.POL in ('" + pol + "')";
			}

			if (!"".equals(pod) && pod != null) {
				wherecondition = wherecondition + " AND QPP.POD in ('" + pod + "')";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				wherecondition = wherecondition + " AND mlo_code in ('"+mloshtname+"')";// (upper(BA.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				wherecondition = wherecondition + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				wherecondition = wherecondition + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				wherecondition = wherecondition + " and (upper(qPP.shipper_id)  LIKE  '%" + payer + "%' OR upper(q.shipper_id)  LIKE  '%" + payer + "%')";
			}
			if (!"".equals(validCreated) && validCreated != null) {
				wherecondition = wherecondition + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd-mm-yyyy')";
			}
			System.out.println(query+wherecondition);

			
			  rows = jdbcTemplate.queryForList(query +wherecondition +" limit 5000",new Object[]{userId});
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

	}
  
	


	
	public int checkIntegerData(String value) {
		int val=0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 :Integer.parseInt(value);
		} catch (Exception e) {

			return val;
		}

		return val;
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

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value =="null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}


 



	 

        
}
