package com.feedertech.salesmktg.quotationforMlo;

import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;

@Repository
public class QuotationForMLOsDAOImpl implements QuotationForMLOsDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuotationForMLOsDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<Map<String, Object>> getQuotationFroMloLatestReport(QuotationForMLOsBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlo = bean.getMlo();
		String validTo = bean.getValidTo();
		String validFrom = bean.getValidFrom();
		String service = bean.getService();
		String payer = bean.getPayer();
		String pol = bean.getPol();
		String pod = bean.getPod();		
		String polIso = bean.getPolIso();
		String podIso = bean.getPodIso();	
		String customerType = bean.getCustomerType();	 
		String wherecon = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean agentId = userDetails.isAgent();
		String location=userDetails.getCompanyCode();		 
		String quotationType =bean.getQuotationType();
		
		if(agentId){
			wherecon = wherecon + " AND Q.created_by ='"+userId+"'";
		}else if(!location.equalsIgnoreCase("C0001") && (!userId.equalsIgnoreCase("E151") && !userId.equalsIgnoreCase("E322"))){
			wherecon = wherecon +  " AND "
			+ " ( (SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') and "
			+ "q.quotation_no like '%QO%') "
			+ "or (( SECTOR is null or SECTOR ='') and "
			+ "q.quotation_no like '%QT%'))";
		}else if(!location.equalsIgnoreCase("C0001") && (userId.equalsIgnoreCase("E151") || userId.equalsIgnoreCase("E322"))){
			wherecon = wherecon +  " AND "
			+ " ( ((SECTOR in (select sector_code from sector_master where sec_company_code ='C0003') or "
			+ "  (SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
						+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))) and "
			+ "q.quotation_no like '%QO%')"
			 	
			+ "or (( SECTOR is null or SECTOR ='') and "
			+ "q.quotation_no like '%QT%'))";
		}
		
		
		
		if(!userId.equalsIgnoreCase("M001") && 
				!userId.equalsIgnoreCase("E002") && 
				!userId.equalsIgnoreCase("E427") && 
				!userId.equalsIgnoreCase("E046")){
			
			wherecon = wherecon + " and (is_private is null or is_private ='' or is_private ='N')";
			
		}
		String servicehub=bean.getServicehub();
		 if(!servicehub.isEmpty() && servicehub != null){
			 wherecon = wherecon +  " AND "
						+ "  (SECTOR in (select sector_code from sector_master where sec_company_code ='"+servicehub+"' )) ";
		 }
		if (!pod.isEmpty() && pod != null) {

			pod = pod.contains(",") ? pod.replaceAll(",", "','") : pod;
			wherecon += " and POD in ('" + pod + "')";
		}
		if (!pol.isEmpty() && pol != null) {

			pol = pol.contains(",") ? pol.replaceAll(",", "','") : pol;
			wherecon += " and POL in ('" + pol + "')";
		}
		if (!mlo.isEmpty() && mlo != null && !mlo.equals("select")) {

			mlo = mlo.contains(",") ? mlo.replaceAll(",", "','") : mlo;

			wherecon += " and MLO_ID in ('" + getMLO(mlo) + "')";
		}if (!customerType.isEmpty() && customerType != null && !customerType.equals("select")) {
 

			wherecon += " and MLO_ID in ((select mlo_code from mlo_master where  company_type ='"+customerType+"'))";
		}
		
		if (!payer.isEmpty() && payer != null && !payer.equals("select")) {

			wherecon += " and SHIPPER_ID in ('" + getMLO(payer) + "')";
		}
		if (!service.isEmpty() && service != null && !service.equals("select")) {

			service = service.contains(",") ? service.replaceAll(",", "','") : service;
			wherecon += " and SECTOR in ('" + service + "')";

		}

		if (!"".equals(validFrom) && validFrom != null) {

			wherecon += " and VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";

		}
		
		
		if (!"".equals(validTo) && validTo != null && location.equalsIgnoreCase("C0001")) {

			wherecon += "  and VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";

		}else if (!"".equals(validTo) && validTo != null) {

			wherecon += "  and VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";

		}
		
		if (!"".equals(quotationType) && quotationType != null) {

			wherecon += "  and Quotation_type = '"+quotationType+"'";

		}
		if (!podIso.isEmpty() && podIso != null) {
			podIso = podIso.contains(",") ? podIso.replaceAll(",", "','") : podIso;
			wherecon += " and get_port_iso(POD) in ('" + podIso + "')";

		}
		if (!polIso.isEmpty() && polIso != null) {

			polIso = polIso.contains(",") ? polIso.replaceAll(",", "','") : polIso;

			wherecon += " and get_port_iso(POL) in ('" + polIso + "')";

		}
		String query=QuotationForMLOsQueryUtil.GET_QUOTATION_FOR_MLO + wherecon;
		if(!location.equalsIgnoreCase("C0001")){
			query=QuotationForMLOsQueryUtil.GET_QUOTATION_FOR_MLO_SIN + wherecon;
		}
		 
		//System.out.println(query);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

		try {
			auditLogDao.auditLogForInsertList("","F0229","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getQuotationFroMloLatestSubmit(QuotationForMLOsBean bean) {

		String mlo = bean.getMlo();
		String validTo = bean.getValidTo();
		String validFrom = bean.getValidFrom();
		String service = bean.getService();
		String payer = bean.getPayer();
		String pol = bean.getPol();
		String pod = bean.getPod();
		String polIso = bean.getPolIso();
		String podIso = bean.getPodIso();	
		String wherecondition = "";
		String wherecon = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean agentId= userDetails.isAgent();
		String location="";
		String quotationType=bean.getQuotationType();
		String customerType = bean.getCustomerType();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
	
		for (Map row : rows1) {
			location=checkData(String.valueOf(row.get("company_code"))).trim();			
		}
	/*	if(!location.equalsIgnoreCase("C0001")){
			wherecon = wherecon + " AND QUOTATION.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
		}*/

		if(!userId.equalsIgnoreCase("M001") && 
				!userId.equalsIgnoreCase("E002") && 
				!userId.equalsIgnoreCase("E427") && 
				!userId.equalsIgnoreCase("E046")){
			
			wherecon = wherecon + " and (is_private is null or is_private ='' or is_private ='N')";
			
		}
		if(!location.equalsIgnoreCase("C0001") && !location.equalsIgnoreCase("C0003")){
			wherecon = wherecon + " AND QUOTATION.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
		}
		
		if(!location.equalsIgnoreCase("C0001") && !userId.equals("M001") && (!userId.equalsIgnoreCase("E151") && !userId.equalsIgnoreCase("E322"))){
			if(!agentId){
				wherecon = wherecon + " AND "
						+ " ( (QUOTATION_PORT_PAIR.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') and "
						+ "QUOTATION_PORT_PAIR.quotation_no like '%QO%') "
						+ "or ((QUOTATION_PORT_PAIR.SECTOR is null or QUOTATION_PORT_PAIR.SECTOR ='') and "
						+ "QUOTATION_PORT_PAIR.quotation_no like '%QT%'))";
			}
		}else if(!location.equalsIgnoreCase("C0001") && (userId.equalsIgnoreCase("E151") || userId.equalsIgnoreCase("E322"))){
			wherecon = wherecon +  " AND "
			+ " ( ((SECTOR in (select sector_code from sector_master where sec_company_code ='C0003') or "
			+ "  ( SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
						+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))) and "
			+ "QUOTATION_PORT_PAIR.quotation_no like '%QO%')"
			 	
			+ "or (( SECTOR is null or SECTOR ='') and "
			+ "QUOTATION_PORT_PAIR.quotation_no like '%QT%'))";
		}
		String servicehub=bean.getServicehub();
		 if(!servicehub.isEmpty() && servicehub != null){
			 wherecon = wherecon +  " AND "
						+ "  (SECTOR in (select sector_code from sector_master where sec_company_code ='"+servicehub+"' )) ";
		 }
		if (!pod.isEmpty() && pod != null) {
			pod = pod.contains(",") ? pod.replaceAll(",", "','") : pod;

			wherecon += " and POD in ('" + pod + "')";

		}
		if (!pol.isEmpty() && pol != null) {

			pol = pol.contains(",") ? pol.replaceAll(",", "','") : pol;

			wherecon += " and POL in ('" + pol + "')";

		}
		if (!mlo.isEmpty() && mlo != null && !mlo.equals("select")) {

			mlo = mlo.contains(",") ? mlo.replaceAll(",", "','") : mlo;

			wherecon += " and QUOTATION.MLO_ID in ('" + getMLO(mlo) + "')";

		}
		if (customerType != null && !customerType.isEmpty() && !customerType.equals("select")) {
			 

			wherecon += " and MLO_ID in ((select mlo_code from mlo_master where  company_type ='"+customerType+"'))";
		}
		if (!payer.isEmpty() && payer != null && !payer.equals("select")) {

			wherecon += " and QUOTATION_PORT_PAIR.SHIPPER_ID in ('" + getMLO(payer) + "')";

		}
		if (!service.isEmpty() && service != null && !service.equals("select")) {

			String sector = service.contains(",") ? service.replaceAll(",", "','") : service;

			wherecon += " and QUOTATION_PORT_PAIR.SECTOR in ('" + sector + "')";

		}

		if (!"".equals(validFrom) && validFrom != null) {

			wherecon += " and VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";

		}
		if (!"".equals(validTo) && validTo != null && location.equalsIgnoreCase("C0001")) {

			wherecon += "  and VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";

		}else if (!"".equals(validTo) && validTo != null) {

			wherecon += "  and VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";

		}
		
		if (!"".equals(quotationType) && quotationType != null) {

			wherecon += "  and Quotation_type = '"+quotationType+"'";

		}
		if (!podIso.isEmpty() && podIso != null) {
			podIso = podIso.contains(",") ? podIso.replaceAll(",", "','") : podIso;
			wherecon += " and get_port_iso(POD) in ('" + podIso + "')";

		}
		if (!polIso.isEmpty() && polIso != null) {

			polIso = polIso.contains(",") ? polIso.replaceAll(",", "','") : polIso;

			wherecon += " and get_port_iso(POL) in ('" + polIso + "')";

		}
		String query=QuotationForMLOsQueryUtil.SUBMIT_QUOT + wherecon;
		if(!location.equalsIgnoreCase("C0001")){
			query=QuotationForMLOsQueryUtil.SUBMIT_QUOT_SIN + wherecon;
		}
		//System.out.println(query);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

		try {
			auditLogDao.auditLogForInsertList("","F0229","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getQuotationFroMloTodayReport(QuotationForMLOsBean bean) {

		String mlo = bean.getMlo();
		String validTo = bean.getValidTo();
		String validFrom = bean.getValidFrom();
		String service = bean.getService();
		String payer = bean.getPayer();
		String pol = bean.getPol();
		String pod = bean.getPod();
		String polIso = bean.getPolIso();
		String podIso = bean.getPodIso();	
		String wherecondition = "";
		String wherecon = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean agentId=userDetails.isAgent();
		String location="";
		String customerType = bean.getCustomerType();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
	
		for (Map row : rows1) {
			location=checkData(String.valueOf(row.get("company_code"))).trim();			
		}
	/*	if(!location.equalsIgnoreCase("C0001")){
			wherecon = wherecon + " AND QUOTATION.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
		}*/
		

		if(!userId.equalsIgnoreCase("M001") && 
				!userId.equalsIgnoreCase("E002") && 
				!userId.equalsIgnoreCase("E427") && 
				!userId.equalsIgnoreCase("E046")){
			
			wherecon = wherecon + " and (is_private is null or is_private ='' or is_private ='N')";
			
		}
		
		if(!location.equalsIgnoreCase("C0001") && !location.equalsIgnoreCase("C0003")){
			wherecon = wherecon + " AND QUOTATION.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
		}
		
		if(!location.equalsIgnoreCase("C0001") && !userId.equals("M001")  && (!userId.equalsIgnoreCase("E151") && !userId.equalsIgnoreCase("E322"))){
			if(!agentId){
				wherecon = wherecon+" AND "
				+ " ( (QUOTATION_PORT_PAIR.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') and "
				+ "QUOTATION_PORT_PAIR.quotation_no like '%QO%') "
				+ "or ((QUOTATION_PORT_PAIR.SECTOR is null or QUOTATION_PORT_PAIR.SECTOR ='') and "
				+ "QUOTATION_PORT_PAIR.quotation_no like '%QT%'))";
			}
		}else if(!location.equalsIgnoreCase("C0001") && (userId.equalsIgnoreCase("E151") || userId.equalsIgnoreCase("E322"))){
			wherecon = wherecon +  " AND "
			+ " ( ((SECTOR in (select sector_code from sector_master where sec_company_code ='C0003') or "
			+ "  (QUOTATION_PORT_PAIR.SECTOR in (select sector_code from sector_master where sec_company_code in ('C0001') "
						+ "and get_port_iso(pol)  in ('AEJEA','LKCMB') and get_port_iso(pod)  in ('AEJEA','LKCMB')))) and "
			+ "QUOTATION_PORT_PAIR.quotation_no like '%QO%')"
			 	
			+ "or (( SECTOR is null or SECTOR ='') and "
			+ "QUOTATION_PORT_PAIR.quotation_no like '%QT%'))";
		}
		String servicehub=bean.getServicehub();
		 if(!servicehub.isEmpty() && servicehub != null){
			 wherecon = wherecon +  " AND "
						+ "  (SECTOR in (select sector_code from sector_master where sec_company_code ='"+servicehub+"' )) ";
		 }
		if (!pod.isEmpty() && pod != null) {
			pod = pod.contains(",") ? pod.replaceAll(",", "','") : pod;
			wherecon += " and POD in ('" + pod + "')";

		}
		if (!pol.isEmpty() && pol != null) {

			pol = pol.contains(",") ? pol.replaceAll(",", "','") : pol;

			wherecon += " and POL in ('" + pol + "')";

		}
		if (!podIso.isEmpty() && podIso != null) {
			podIso = podIso.contains(",") ? podIso.replaceAll(",", "','") : podIso;
			wherecon += " and get_port_iso(POD) in ('" + podIso + "')";

		}
		if (!polIso.isEmpty() && polIso != null) {

			polIso = polIso.contains(",") ? polIso.replaceAll(",", "','") : polIso;

			wherecon += " and get_port_iso(POL) in ('" + polIso + "')";

		}
		
		if (!mlo.isEmpty() && mlo != null && !mlo.equals("select")) {

			mlo = mlo.contains(",") ? mlo.replaceAll(",", "','") : mlo;

			wherecon += " and QUOTATION.MLO_ID in ('" + getMLO(mlo) + "')";

		}
		if (customerType != null && !customerType.isEmpty() && !customerType.equals("select")) {
			 

			wherecon += " and MLO_ID in ((select mlo_code from mlo_master where  company_type ='"+customerType+"'))";
		}
		if (!payer.isEmpty() && payer != null && !payer.equals("select")) {

			wherecon += " and QUOTATION_PORT_PAIR.SHIPPER_ID in ('" + getMLO(payer) + "')";

		}
		if (!service.isEmpty() && service != null && !service.equals("select")) {
			service = service.contains(",") ? service.replaceAll(",", "','") : service;
			wherecon += " and SECTOR in ('" + service + "')";

		}

		if (!"".equals(validFrom) && validFrom != null) {

			wherecon += " and VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";

		}
		if (!"".equals(validTo) && validTo != null && location.equalsIgnoreCase("C0001")) {

			wherecon += "  and VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";

		}else if (!"".equals(validTo) && validTo != null) {

			wherecon += "  and VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";

		} else {

			wherecon += " and VALID_TILL >= " + "now()";

		}
		
		
		
		String query=QuotationForMLOsQueryUtil.SUBMIT_QUOT + wherecon;
		if(!location.equalsIgnoreCase("C0001")){
			query=QuotationForMLOsQueryUtil.SUBMIT_QUOT_SIN + wherecon;
		}
		//System.out.println(query);
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

		try {
			auditLogDao.auditLogForInsertList("","F0229","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rows;
	}

	public String getMLO(String slotac) {
		String sloAC = "";

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList("select mlo_short_name,mlo_code from mlo_master where mlo_code in ('" + slotac
				+ "')");
		int i = 0;
		for (Map row : rows) {
			if (i > 0)
				sloAC = sloAC + "','";

			sloAC = sloAC + row.get("mlo_code");
			i++;
		}

		return sloAC;
	}

	public String checkData(String value) {
		try{
		value = value == null || value.isEmpty() ? "" : value;
		}catch(Exception e){
			e.printStackTrace();
		}
		return value;
	}
}
