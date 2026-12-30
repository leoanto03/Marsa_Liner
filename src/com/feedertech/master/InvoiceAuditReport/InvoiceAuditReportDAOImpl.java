package com.feedertech.master.InvoiceAuditReport;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class InvoiceAuditReportDAOImpl implements InvoiceAuditReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceAuditReportDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate JdbcTemplate;
	
	String whereCond = "";
	
	
	@Override
	public InvoiceAuditReportResultBean getInvoiceAuditReportList(String pathName ,String vessel,String voyage , String fromDate,String toDate, String auditName) {
		InvoiceAuditReportResultBean objAuditReportResultBean=new InvoiceAuditReportResultBean();
		try {
			if (auditName.equalsIgnoreCase("Consolidated View"))
			{
				whereCond = 	searchConsolidated(pathName,vessel,voyage,fromDate,toDate, auditName);
			}
			else
			{
			whereCond =     search(vessel,voyage,fromDate,toDate);
			}

		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try{
			List<InvoiceAuditReportBean> objBeanList =new ArrayList<InvoiceAuditReportBean>();
			switch(pathName){
			case "r1t" :
				 objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.rfcinfls + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r2t" :
				 objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.rfSurchargeinInv + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r3t" :
				 objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.ooginflsNoslotloss + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r4t" :
				 objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.oogSurchargeinInv + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
					break;
			case "r5t" :
				 objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.oogSurchargeinFLS + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
					break;
			case "r6t" :
				 objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.imcoInFls + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r7t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.imcoSurchareinInv + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r8t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.miDetails + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r9t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.gearChangesinInv + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r10t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.gearChangesinInvNotload + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r11t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.invoiceForGearChanges,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r12t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.imcoForCont + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r13t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.imcoinInvbtntloaded + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r14t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.imcoOthrCont + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r15t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.oogthcForAllcontainers,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r16t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.oogThcOtheCont + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r17t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.referForAllCont + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r18t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.referThcInvoiceBtNtLoad + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
			case "r19t" :
				objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.othrContainerInvoiceforRefThc + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
				break;
		    case "r20t" :
			objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.ReferIncoExcessBilled + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
			break;
	       case "r21t" :
		   objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.ReferIncoNotBilled+ whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
	       case "r22t" :
			   objBeanList=JdbcTemplate.query(InvoiceAuditReportQueryUtil.Consolidated_View + whereCond,new BeanPropertyRowMapper<InvoiceAuditReportBean>(InvoiceAuditReportBean.class) );
		    break;
	}
			objAuditReportResultBean.setlTransContainerDetailsBean(objBeanList);
			
			
		}catch(DataAccessException e){
			e.printStackTrace();
		}
		return objAuditReportResultBean;
	}

	

	public String searchConsolidated(String pathName, String vessel, String voyage, String fromDate,String toDate, String auditName) throws SQLException {
System.out.println("auditName++++++++++++++++++++"+auditName);
		String whereCond = "";
		System.out.println("Print the value of customer type");
		if (vessel != null && !vessel.isEmpty()) {
			whereCond += " and vessel  = '" + vessel + "'";
		}
		if (voyage != null && !voyage.isEmpty()) {
			whereCond += " and VOYAGE  = '" + voyage + "'";
		}

		if (fromDate != null && !fromDate.isEmpty()) {
			         
	
			whereCond += " and sailingDt >=  '" + fromDate + "'";
		}
		if (toDate!= null && !toDate.isEmpty()) {
			whereCond += " and sailingDt>=  '" + toDate + "'";
		}
		whereCond  = whereCond +  " ORDER BY   invoiceDt DESC";
       System.out.println("whereCond++++++console+++++++=" +whereCond);
		return whereCond;
	}
	public String search( String vessel, String voyage ,String fromDate ,String toDate ) throws SQLException {

		String whereCond = "";
		System.out.println("Print the value of customer type");
		if (vessel != null && !vessel.isEmpty()) {
			whereCond += " and vessel  = '" + vessel + "'";
		}
		if (voyage != null && !voyage.isEmpty()) {
			whereCond += " and VOYAGE  = '" + voyage + "'";
		}

		if (fromDate != null && !fromDate.isEmpty()) {
			whereCond += " and sailingDt >= to_date('" + fromDate + "','dd/mm/yyyy')";
		}
		if (toDate!= null && !toDate.isEmpty()) {
			whereCond += " and sailingDt  <= to_date('" + toDate + "','dd/mm/yyyy')";
		}
		whereCond  = whereCond +  " ORDER BY   invoiceDt DESC";
		 System.out.println("whereCond+++++++++++++=" +whereCond);
		return whereCond;
	}

	


}
