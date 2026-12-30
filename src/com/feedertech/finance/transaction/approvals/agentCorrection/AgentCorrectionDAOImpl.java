package com.feedertech.finance.transaction.approvals.agentCorrection;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.mda.MDAAccountingUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.transaction.purchaseCreditNote.PuchaseCreditNoteDetailBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Repository
public class AgentCorrectionDAOImpl implements AgentCorrectionDAO {

	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;
	
	@Autowired
	CommonUtilityDAO objCommonUtilityDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	private PurchaseCreditNoteService objCreditNoteService;
	
	@Value("${export.files.absolutePath}")
	private String local;
	
	/*@Value("${export.files.serverPath}")
	private String server;*/
	//private final static Logger LOGGER = LoggerFactory.getLogger(AgentCorrectionController.class);

	// on clicking view report
	@Override
	public List<AgentCorrectionBean> getList1(AgentCorrectionBean agentCorrectionBean) {
		// TODO Auto-generated method stub
		List<AgentCorrectionBean> objSoaCustomerList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sDynamicQuery = "";
		String vendorCode ="";
		String whereCond = "";
		
		String claimEmp = "";
		List<Map<String,Object>> row = jdbcTemplate.queryForList(" select employeeid as employeeid from claim_approver_mapping where status = 'Y' and isActive = 'Y' ");
		  for (Map<String, Object> rows : row) {
			  if(!(rows.isEmpty())) {
				  if(claimEmp == "" || claimEmp.equalsIgnoreCase("")) {
			  			claimEmp = (rows.get("employeeid").toString()).trim();
			  		}else {
			  			claimEmp = claimEmp+","+(rows.get("employeeid").toString()).trim();
			  		}
			  }else {
		  		
			  }
		  }

		if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
			
			if(userDetails.getUserId().equalsIgnoreCase("E685")) {
				
				if(!agentCorrectionBean.getStatus().equalsIgnoreCase("All")){
					//vendorCode =jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_VENDOR_CODE,new Object[] {userDetails.getUserId()},String.class);
					if (agentCorrectionBean.getAgent() != null && !agentCorrectionBean.getAgent().isEmpty()) {
						whereCond = whereCond + " and vendor ='" + agentCorrectionBean.getAgent() + "'";
					}
					
					if (agentCorrectionBean.getStatus() != null && !agentCorrectionBean.getStatus().isEmpty()) {
						whereCond = whereCond + " and ac.status ='" + agentCorrectionBean.getStatus() + "'";
					}
					if (agentCorrectionBean.getFromDate() != null && !agentCorrectionBean.getFromDate().isEmpty()) {
						whereCond = whereCond + " and  date(created_on) >= to_date('" + agentCorrectionBean.getFromDate() + "','dd/mm/yyyy')";
					}
					if (agentCorrectionBean.getToDate() != null && !agentCorrectionBean.getToDate().isEmpty()) {
						whereCond = whereCond + " and date(created_on) <= to_date('" + agentCorrectionBean.getToDate() + "','dd/mm/yyyy')";
					}
			/*		
					if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
						whereCond = whereCond + " and month('" + agentCorrectionBean.getMonth() + "','mm')";
					}*/
					if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
						whereCond = whereCond + " and to_char(created_on,'mm')::int  ='" + agentCorrectionBean.getMonth() + "'";
					}
					
					if (agentCorrectionBean.getYear() != null && !agentCorrectionBean.getYear().isEmpty()) {
						whereCond = whereCond + " and to_char(created_on,'yyyy')::text like '" + agentCorrectionBean.getYear() +'%'+ "'";
					}
					
					if (agentCorrectionBean.getMsaMonth() != null && !agentCorrectionBean.getMsaMonth().isEmpty()) {
						whereCond = whereCond + " and mh.month ='" + agentCorrectionBean.getMsaMonth() + "'";
					}
					
					if (agentCorrectionBean.getMsaYear() != null && !agentCorrectionBean.getMsaYear().isEmpty()) {
						whereCond = whereCond + " and mh.year ='" + agentCorrectionBean.getMsaYear() + "'";
					}
					
					if (agentCorrectionBean.getDepartment() != null && !agentCorrectionBean.getDepartment().isEmpty()) {
					    whereCond += " AND dept_name = (SELECT DISTINCT dept_name FROM department_master dm WHERE dm.dept_code = '" + agentCorrectionBean.getDepartment() + "')";
					}
					
					if (agentCorrectionBean.getEmpnamesh() != null && !agentCorrectionBean.getEmpnamesh().isEmpty()) {
					    whereCond += " AND (apprej_level1_created_by = '" + agentCorrectionBean.getEmpnamesh() + "' OR apprej_level2_created_by = '" + agentCorrectionBean.getEmpnamesh() + "')";
					}
				
		/*			sDynamicQuery = "  where ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) order by agent_correction_id desc";
		*/
					
				//	sDynamicQuery = "  where ac.vendor ='" + vendorCode + "' order by agent_correction_id desc";

					objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + "where lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() + "') and ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) " + whereCond + "order by vm.vendor_name,ac.claim_id desc", new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
					
					}
					else
					{
						//vendorCode =jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_VENDOR_CODE,new Object[] {userDetails.getUserId()},String.class);
						if (agentCorrectionBean.getAgent() != null && !agentCorrectionBean.getAgent().isEmpty()) {
							whereCond = whereCond + " and vendor ='" + agentCorrectionBean.getAgent() + "'";
						}
						
					
						if (agentCorrectionBean.getFromDate() != null && !agentCorrectionBean.getFromDate().isEmpty()) {
							whereCond = whereCond + " and  date(created_on) >= to_date('" + agentCorrectionBean.getFromDate() + "','dd/mm/yyyy')";
						}
						if (agentCorrectionBean.getToDate() != null && !agentCorrectionBean.getToDate().isEmpty()) {
							whereCond = whereCond + " and date(created_on) <= to_date('" + agentCorrectionBean.getToDate() + "','dd/mm/yyyy')";
						}
				/*		
						if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
							whereCond = whereCond + " and month('" + agentCorrectionBean.getMonth() + "','mm')";
						}*/
						if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
							whereCond = whereCond + " and to_char(created_on,'mm')::int  ='" + agentCorrectionBean.getMonth() + "'";
						}
					
						if (agentCorrectionBean.getYear() != null && !agentCorrectionBean.getYear().isEmpty()) {
							whereCond = whereCond + " and to_char(created_on,'yyyy')::text like '" + agentCorrectionBean.getYear() +'%'+ "'";
						}
						
						if (agentCorrectionBean.getMsaMonth() != null && !agentCorrectionBean.getMsaMonth().isEmpty()) {
							whereCond = whereCond + " and mh.month ='" + agentCorrectionBean.getMsaMonth() + "'";
						}
						
						if (agentCorrectionBean.getMsaYear() != null && !agentCorrectionBean.getMsaYear().isEmpty()) {
							whereCond = whereCond + " and mh.year ='" + agentCorrectionBean.getMsaYear() + "'";
						}
						
						if (agentCorrectionBean.getDepartment() != null && !agentCorrectionBean.getDepartment().isEmpty()) {
						    whereCond += " AND dept_name = (SELECT DISTINCT dept_name FROM department_master dm WHERE dm.dept_code = '" + agentCorrectionBean.getDepartment() + "')";
						}
						
						if (agentCorrectionBean.getEmpnamesh() != null && !agentCorrectionBean.getEmpnamesh().isEmpty()) {
						    whereCond += " AND (apprej_level1_created_by = '" + agentCorrectionBean.getEmpnamesh() + "' OR apprej_level2_created_by = '" + agentCorrectionBean.getEmpnamesh() + "')";
						}
						
			/*			sDynamicQuery = "  where ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) order by agent_correction_id desc";
			*/
						
					//	sDynamicQuery = "  where ac.vendor ='" + vendorCode + "' order by agent_correction_id desc";

						objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + "where lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') and ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) " + whereCond + "order by vm.vendor_name,ac.claim_id desc", new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
						
						}
				
			} else {
				
			if(!agentCorrectionBean.getStatus().equalsIgnoreCase("All")){
			//vendorCode =jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_VENDOR_CODE,new Object[] {userDetails.getUserId()},String.class);
			if (agentCorrectionBean.getAgent() != null && !agentCorrectionBean.getAgent().isEmpty()) {
				whereCond = whereCond + " and vendor ='" + agentCorrectionBean.getAgent() + "'";
			}
			
			if (agentCorrectionBean.getStatus() != null && !agentCorrectionBean.getStatus().isEmpty()) {
				whereCond = whereCond + " and ac.status ='" + agentCorrectionBean.getStatus() + "'";
			}
			if (agentCorrectionBean.getFromDate() != null && !agentCorrectionBean.getFromDate().isEmpty()) {
				whereCond = whereCond + " and  date(created_on) >= to_date('" + agentCorrectionBean.getFromDate() + "','dd/mm/yyyy')";
			}
			if (agentCorrectionBean.getToDate() != null && !agentCorrectionBean.getToDate().isEmpty()) {
				whereCond = whereCond + " and date(created_on) <= to_date('" + agentCorrectionBean.getToDate() + "','dd/mm/yyyy')";
			}
	/*		
			if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
				whereCond = whereCond + " and month('" + agentCorrectionBean.getMonth() + "','mm')";
			}*/
			if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
				whereCond = whereCond + " and to_char(created_on,'mm')::int  ='" + agentCorrectionBean.getMonth() + "'";
			}
			
			if (agentCorrectionBean.getYear() != null && !agentCorrectionBean.getYear().isEmpty()) {
				whereCond = whereCond + " and to_char(created_on,'yyyy')::text like '" + agentCorrectionBean.getYear() +'%'+ "'";
			}
			
			if (agentCorrectionBean.getMsaMonth() != null && !agentCorrectionBean.getMsaMonth().isEmpty()) {
				whereCond = whereCond + " and mh.month ='" + agentCorrectionBean.getMsaMonth() + "'";
			}
			
			if (agentCorrectionBean.getMsaYear() != null && !agentCorrectionBean.getMsaYear().isEmpty()) {
				whereCond = whereCond + " and mh.year ='" + agentCorrectionBean.getMsaYear() + "'";
			}
			
			if (agentCorrectionBean.getDepartment() != null && !agentCorrectionBean.getDepartment().isEmpty()) {
			    whereCond += " AND dept_name = (SELECT DISTINCT dept_name FROM department_master dm WHERE dm.dept_code = '" + agentCorrectionBean.getDepartment() + "')";
			}
			
			if (agentCorrectionBean.getEmpnamesh() != null && !agentCorrectionBean.getEmpnamesh().isEmpty()) {
			    whereCond += " AND (apprej_level1_created_by = '" + agentCorrectionBean.getEmpnamesh() + "' OR apprej_level2_created_by = '" + agentCorrectionBean.getEmpnamesh() + "')";
			}
		
/*			sDynamicQuery = "  where ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) order by agent_correction_id desc";
*/
			
		//	sDynamicQuery = "  where ac.vendor ='" + vendorCode + "' order by agent_correction_id desc";

			objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + "where lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() + "') or lower(approved_by_l2) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() + "') or ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) " + whereCond + "order by vm.vendor_name,ac.claim_id desc", new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			
			}
			else
			{
				//vendorCode =jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_VENDOR_CODE,new Object[] {userDetails.getUserId()},String.class);
				if (agentCorrectionBean.getAgent() != null && !agentCorrectionBean.getAgent().isEmpty()) {
					whereCond = whereCond + " and vendor ='" + agentCorrectionBean.getAgent() + "'";
				}
				
			
				if (agentCorrectionBean.getFromDate() != null && !agentCorrectionBean.getFromDate().isEmpty()) {
					whereCond = whereCond + " and  date(created_on) >= to_date('" + agentCorrectionBean.getFromDate() + "','dd/mm/yyyy')";
				}
				if (agentCorrectionBean.getToDate() != null && !agentCorrectionBean.getToDate().isEmpty()) {
					whereCond = whereCond + " and date(created_on) <= to_date('" + agentCorrectionBean.getToDate() + "','dd/mm/yyyy')";
				}
		/*		
				if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
					whereCond = whereCond + " and month('" + agentCorrectionBean.getMonth() + "','mm')";
				}*/
				if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
					whereCond = whereCond + " and to_char(created_on,'mm')::int  ='" + agentCorrectionBean.getMonth() + "'";
				}
			
				if (agentCorrectionBean.getYear() != null && !agentCorrectionBean.getYear().isEmpty()) {
					whereCond = whereCond + " and to_char(created_on,'yyyy')::text like '" + agentCorrectionBean.getYear() +'%'+ "'";
				}
				
				if (agentCorrectionBean.getMsaMonth() != null && !agentCorrectionBean.getMsaMonth().isEmpty()) {
					whereCond = whereCond + " and mh.month ='" + agentCorrectionBean.getMsaMonth() + "'";
				}
				
				if (agentCorrectionBean.getMsaYear() != null && !agentCorrectionBean.getMsaYear().isEmpty()) {
					whereCond = whereCond + " and mh.year ='" + agentCorrectionBean.getMsaYear() + "'";
				}
				
				
				if (agentCorrectionBean.getDepartment() != null && !agentCorrectionBean.getDepartment().isEmpty()) {
				    whereCond += " AND dept_name = (SELECT DISTINCT dept_name FROM department_master dm WHERE dm.dept_code = '" + agentCorrectionBean.getDepartment() + "')";
				}
				
				if (agentCorrectionBean.getEmpnamesh() != null && !agentCorrectionBean.getEmpnamesh().isEmpty()) {
				    whereCond += " AND (apprej_level1_created_by = '" + agentCorrectionBean.getEmpnamesh() + "' OR apprej_level2_created_by = '" + agentCorrectionBean.getEmpnamesh() + "')";
				}
				
	/*			sDynamicQuery = "  where ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) order by agent_correction_id desc";
	*/
				
			//	sDynamicQuery = "  where ac.vendor ='" + vendorCode + "' order by agent_correction_id desc";

				objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + "where lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') or lower(approved_by_l2) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') or ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "' ) " + whereCond + "order by vm.vendor_name,ac.claim_id desc", new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
				
				}
		}
		} else {
			
			
			if(!agentCorrectionBean.getStatus().equalsIgnoreCase("All")){
			
			if (agentCorrectionBean.getAgent() != null && !agentCorrectionBean.getAgent().isEmpty()) {
				whereCond = whereCond + " and ac.vendor ='" + agentCorrectionBean.getAgent() + "'";
			}
			if (agentCorrectionBean.getStatus() != null && !agentCorrectionBean.getStatus().isEmpty()) {
				whereCond = whereCond + " and ac.status ='" + agentCorrectionBean.getStatus() + "'";
			}
			if (agentCorrectionBean.getFromDate() != null && !agentCorrectionBean.getFromDate().isEmpty()) {
				whereCond = whereCond + " and  date(created_on) >= to_date('" + agentCorrectionBean.getFromDate() + "','dd/mm/yyyy')";
			}
			if (agentCorrectionBean.getToDate() != null && !agentCorrectionBean.getToDate().isEmpty()) {
				whereCond = whereCond + " and date(created_on) <= to_date('" + agentCorrectionBean.getToDate() + "','dd/mm/yyyy')";
			}

			if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
				whereCond = whereCond + " and to_char(created_on,'mm')::int  ='" + agentCorrectionBean.getMonth() + "'";
			}
			
			if (agentCorrectionBean.getYear() != null && !agentCorrectionBean.getYear().isEmpty()) {
				whereCond = whereCond + " and to_char(created_on,'yyyy')::text like '" + agentCorrectionBean.getYear() +'%'+ "'";
			}
			if (agentCorrectionBean.getMsaMonth() != null && !agentCorrectionBean.getMsaMonth().isEmpty()) {
				whereCond = whereCond + " and mh.month ='" + agentCorrectionBean.getMsaMonth() + "'";
			}
			
			if (agentCorrectionBean.getMsaYear() != null && !agentCorrectionBean.getMsaYear().isEmpty()) {
				whereCond = whereCond + " and mh.year ='" + agentCorrectionBean.getMsaYear() + "'";
			}
			
			
			if (agentCorrectionBean.getDepartment() != null && !agentCorrectionBean.getDepartment().isEmpty()) {
			    whereCond += " AND dept_name = (SELECT DISTINCT dept_name FROM department_master dm WHERE dm.dept_code = '" + agentCorrectionBean.getDepartment() + "')";
			}
			
			if (agentCorrectionBean.getEmpnamesh() != null && !agentCorrectionBean.getEmpnamesh().isEmpty()) {
			    whereCond += " AND (apprej_level1_created_by = '" + agentCorrectionBean.getEmpnamesh() + "' OR apprej_level2_created_by = '" + agentCorrectionBean.getEmpnamesh() + "')";
			}
			
			objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST12 + whereCond + " order by vm.vendor_name,ac.claim_id desc", new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			
		}
			else{
				
				if (agentCorrectionBean.getAgent() != null && !agentCorrectionBean.getAgent().isEmpty()) {
					whereCond = whereCond + " and ac.vendor ='" + agentCorrectionBean.getAgent() + "'";
				}
				
				if (agentCorrectionBean.getFromDate() != null && !agentCorrectionBean.getFromDate().isEmpty()) {
					whereCond = whereCond + " and  date(created_on) >= to_date('" + agentCorrectionBean.getFromDate() + "','dd/mm/yyyy')";
				}
				if (agentCorrectionBean.getToDate() != null && !agentCorrectionBean.getToDate().isEmpty()) {
					whereCond = whereCond + " and date(created_on) <= to_date('" + agentCorrectionBean.getToDate() + "','dd/mm/yyyy')";
				}

				if (agentCorrectionBean.getMonth() != null && !agentCorrectionBean.getMonth().isEmpty()) {
					whereCond = whereCond + " and to_char(created_on,'mm')::int  ='" + agentCorrectionBean.getMonth() + "'";
				}
				
				if (agentCorrectionBean.getYear() != null && !agentCorrectionBean.getYear().isEmpty()) {
					whereCond = whereCond + " and to_char(created_on,'yyyy')::text like '" + agentCorrectionBean.getYear() +'%'+ "'";
				}
				
				if (agentCorrectionBean.getMsaMonth() != null && !agentCorrectionBean.getMsaMonth().isEmpty()) {
					whereCond = whereCond + " and mh.month ='" + agentCorrectionBean.getMsaMonth() + "'";
				}
				
				if (agentCorrectionBean.getMsaYear() != null && !agentCorrectionBean.getMsaYear().isEmpty()) {
					whereCond = whereCond + " and mh.year ='" + agentCorrectionBean.getMsaYear() + "'";
				}
				
				if (agentCorrectionBean.getDepartment() != null && !agentCorrectionBean.getDepartment().isEmpty()) {
				    whereCond += " AND dept_name = (SELECT DISTINCT dept_name FROM department_master dm WHERE dm.dept_code = '" + agentCorrectionBean.getDepartment() + "')";
				}
				
				if (agentCorrectionBean.getEmpnamesh() != null && !agentCorrectionBean.getEmpnamesh().isEmpty()) {
				    whereCond += " AND (apprej_level1_created_by = '" + agentCorrectionBean.getEmpnamesh() + "' OR apprej_level2_created_by = '" + agentCorrectionBean.getEmpnamesh() + "')";
				}
				
				objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST12 + whereCond + "       order by vm.vendor_name,ac.claim_id desc", new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
				
			}
		}
		
		if(objSoaCustomerList.size() > 0)
			objSoaCustomerList.get(0).setClaimEmplist(claimEmp);

		return objSoaCustomerList;
	}
	@Override
	public List<AgentCorrectionBean> getList() {
		// TODO Auto-generated method stub
		List<AgentCorrectionBean> objSoaCustomerList = new ArrayList<>();

		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String sDynamicQuery = "";
			String vendorCode ="";
			String sDynamicQueryApp="";
			String sDynamicQueryOPS = "";
			
			String claimEmp = "";
						List<Map<String,Object>> row = jdbcTemplate.queryForList(" select employeeid as employeeid from claim_approver_mapping where status = 'Y' and isActive = 'Y' ");
						  for (Map<String, Object> rows : row) {
							  if(!(rows.isEmpty())) {
								  if(claimEmp == "" || claimEmp.equalsIgnoreCase("")) {
							  			claimEmp = (rows.get("employeeid").toString()).trim();
							  		}else {
							  			claimEmp = claimEmp+","+(rows.get("employeeid").toString()).trim();
							  		}
							  }else {
						  		
							  }
						  }
						  //System.out.println(claimEmp);
			sDynamicQuery = "  where lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() + "') or lower(approved_by_l2) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') or ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "') and  ac.status='Pending' order by vm.vendor_name,ac.claim_id desc";
			sDynamicQueryApp = "where ac.status='Pending' and "
					//+ " lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') or lower(approved_by_l2) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') "
					+" (lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') or ( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') in (select regexp_split_to_table(lower(approved_by_l2),',') from agent_correction aac where aac.agent_correction_id = ac.agent_correction_id))"
							+ "and (level1_approval='Pending' or ac.level2_approval='Pending') order by ac.claim_id desc";
			sDynamicQueryOPS = " where dept_name = 'OPERATION' ";
			if (userDetails.isAgent()) {
				
				//vendorCode =jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_VENDOR_CODE,new Object[] {userDetails.getUserId()},String.class);
				
				//sDynamicQuery = "  where lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() + "') or lower(approved_by_l2) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') or ac.vendor in( select vendor_code from vendor_agent_mapping where emp_id ='" + userDetails.getUserId() + "') and  ac.status='Pending' order by vm.vendor_name,claim_id desc";
				
	
						  
			//	sDynamicQuery = "  where ac.vendor ='" + vendorCode + "' order by agent_correction_id desc";
	
				objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + sDynamicQuery, new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
				
			} 
			else if (userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
			//	sDynamicQueryApp ="where lower(approved_by) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() + "') or lower(approved_by_l2) in( select lower(email_id) from employee_master where   emp_id ='" + userDetails.getUserId() +"') or ac.vendor in( select vendor_code from vendor_agent_mapping where  emp_id ='" + userDetails.getUserId() +"')  and  ac.status='Pending' order by vm.vendor_name,claim_id desc";
				objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + sDynamicQuery,new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
//				userDetails.setAgent(true);
			}
			
			
			else if  (userDetails.getUserId().equalsIgnoreCase("M001")){
				objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + " where ac.created_on > now() - interval '2 months' order by ac.agent_correction_id desc",new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
				//objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST_NEW, new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			} 
			else if (userDetails.getUserId().equalsIgnoreCase("E582") || userDetails.getUserId().equalsIgnoreCase("E794") || userDetails.getUserId().equalsIgnoreCase("E046")) {
				objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + sDynamicQueryOPS,new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			}
			else {
				objSoaCustomerList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_LIST1 + sDynamicQueryApp,new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			}
			
			if(objSoaCustomerList.size() > 0)
				objSoaCustomerList.get(0).setClaimEmplist(claimEmp);
			auditLogDao.auditLogForInsertList(new Object(), "F3554", "", "LIST");
		}catch(Exception ex){
			ex.printStackTrace();
		}

		return objSoaCustomerList;
	}
	
	@Override
	public List<SelectivityBean> getAccountListDrpDwn() throws CustomException {
		// TODO Auto-generated method stub
		List<SelectivityBean> acctDrpDwn = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			acctDrpDwn = jdbcTemplate.query(AgentCorrectionQueryUtil.sGetSubGridAcctDtlDrpDwn, new BeanPropertyRowMapper<>(SelectivityBean.class));

			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
		return acctDrpDwn;
	}
	
	@Override
	public List<SelectivityBean> getSubAccountListDrpDwn() throws CustomException {
		// TODO Auto-generated method stub
		List<SelectivityBean> acctDrpDwn = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			acctDrpDwn = jdbcTemplate.query(AgentCorrectionQueryUtil.sGetSubAcctList, new BeanPropertyRowMapper<>(SelectivityBean.class));

			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
		return acctDrpDwn;
	}
	
	
	@Override
	public List<UserMasterBean> getUserList(String department,String claimId) throws Exception {
		List<UserMasterBean> lUserMasterBean = new ArrayList<>();
//		if (claimId != "") {
//			int claimId1 = Integer.parseInt(claimId);
//			 lUserMasterBean = this.jdbcTemplate.query(AgentCorrectionQueryUtil.GET_USER_LIST_CLAIM,new Object[] { department,claimId1 }, new BeanPropertyRowMapper<>(
//						UserMasterBean.class));
//		}
//		else {
		lUserMasterBean = this.jdbcTemplate.query(AgentCorrectionQueryUtil.GET_USER_LIST,new Object[] { department }, new BeanPropertyRowMapper<>(
					UserMasterBean.class));
		//}
		
		return lUserMasterBean;
	}
	
	@Override
	public List<UserMasterBean> getUserList1(String department) throws Exception {
		List<UserMasterBean> lUserMasterBean = this.jdbcTemplate.query(AgentCorrectionQueryUtil.GET_USER_LIST1,new Object[] { department }, new BeanPropertyRowMapper<>(
				UserMasterBean.class));		
		return lUserMasterBean;
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> lCompanyList = new ArrayList<>();
		try {
			// lCompanyList =
			// jdbcTemplate.query(DisputeCorrectionQueryUtil.GET_COMPANY_LIST,
			// new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCompanyList;
	}

	@Override
	public List<SelectivityBean> mailList() {
		List<SelectivityBean> lmailList = new ArrayList<>();

		try {

			lmailList = jdbcTemplate.query(AgentCorrectionQueryUtil.mail_List, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lmailList;
	}

	
	
	@Override
	public List<SelectivityBean> departmentList() {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();

		try {

			lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.Department_List, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}
	
	
	@Override
	public List<SelectivityBean> departmentList1() {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();

		try {

			lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.Department_List1, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}
	
	
	@Override
	public List<SelectivityBean> getEmpDtl(String empId, String department) {
		List<SelectivityBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		try {
			System.out.println(empId + department);
			lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.Emp_Mail_List,new Object[] {department, empId}, new BeanPropertyRowMapper<>(SelectivityBean.class));
			if(lSoaCustomerHdrDtlList.size() == 0) {
				lSoaCustomerHdrDtlList = jdbcTemplate.query("select email_id as id, email_id as text from employee_master e where e.emp_id = ?" ,new Object[] {empId}, new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}
	
	@Override
	public AgentCorrectionResultBean getUserDetail(String email) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
			
		try {
			System.out.println(email);
			String empUser = "";
			if (email== "") {
				email=null;
			}
			else {
				email=email;
			}
			empUser = jdbcTemplate.queryForObject("select emp_name as name from employee_master where emp_id in(select employeeId from claim_approver_mapping where approver_emailid like '%"+email+"%' and status = 'Y' and isActive = 'Y' and approver_level = 'L1' limit 1)", String.class);
			if(empUser.isEmpty() || empUser =="") {
				empUser = jdbcTemplate.queryForObject("select emp_name as name from employee_master where email_id like '%"+email+"%'", String.class);
			}
			agentCorrectionResultBean.setEmpId(empUser);
			System.out.println(empUser);
		} catch (Exception e) {
			
		}

		return agentCorrectionResultBean;

	}
	
	
	@Override
	public AgentCorrectionResultBean getUserDetaill(String email, String level) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
			System.out.println("email=>"+email+" level=>"+level);
		try {
			System.out.println(email);
			String empUser = "";
			empUser = jdbcTemplate.queryForObject("select emp_id as name from employee_master where emp_id in(select employeeId from claim_approver_mapping where approver_emailid like '%"+email+"%' and status = 'Y' and isActive = 'Y' and approver_level = '"+level+"' limit 1)", String.class);
			if(empUser.isEmpty() || empUser =="") {
				empUser = jdbcTemplate.queryForObject("select emp_id as name from employee_master where email_id like '%"+email+"%'", String.class);
			}
			agentCorrectionResultBean.setEmpId(empUser);
			System.out.println(empUser);
		} catch (Exception e) {
			
		}

		return agentCorrectionResultBean;

	}
	
	@Override
	public List<SelectivityBean> agentList() {
		List<SelectivityBean> agentList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
			agentList = jdbcTemplate.query(AgentCorrectionQueryUtil.agent_List, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
}else{
	agentList = jdbcTemplate.query(AgentCorrectionQueryUtil.agent_List1, new BeanPropertyRowMapper<>(SelectivityBean.class));

}
		} catch (Exception e) {
			e.printStackTrace();
 		}
		return agentList;
	}

	
	@Override
	public List<PurchaseInvoiceListBean> getSupplierCur(String supplierCode) throws CustomException {
		ArrayList<PurchaseInvoiceListBean> supplierCurList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSupplierCurrRateAgentCorrection, new Object[] { supplierCode });

			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceListBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceListBean.setExchangeRate(((BigDecimal) row.get("currDefault")).doubleValue());
				objPurchaseInvoiceListBean.setFromCurrency(((BigDecimal) row.get("fromCurr")).doubleValue());
				objPurchaseInvoiceListBean.setToCurrency(((BigDecimal) row.get("toCur")).doubleValue());
				objPurchaseInvoiceListBean.setIsAgent(((String) row.get("isAgent")));

				supplierCurList.add(objPurchaseInvoiceListBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Supplier Currency List");
		}
		return supplierCurList;
	}
	
	/*@Override
	public List<AgentCorrectionBean> getPort(String supplierCode,String voyageCode) {
		List<AgentCorrectionBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String companyCode = userDetails.getCompanyCode();
		try {
			if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().trim().isEmpty() || (userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029"))) {
			//lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.getPort, new Object[] {supplierCode,voyageCode}, new BeanPropertyRowMapper<>(SelectivityBean.class));
				lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.getPort(userDetails.getUserPortStr(),companyCode), new Object[] { voyageCode },
					new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}*/
	
	@Override
	public List<AgentCorrectionBean> getPort() {
		List<AgentCorrectionBean> lSoaCustomerHdrDtlList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String companyCode = userDetails.getCompanyCode();
		try {
			if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().trim().isEmpty() || (userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029"))) {
			//lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.getPort, new Object[] {supplierCode,voyageCode}, new BeanPropertyRowMapper<>(SelectivityBean.class));
				/*lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.getPort(userDetails.getUserPortStr(),companyCode), new Object[] { voyageCode },
					new BeanPropertyRowMapper<>(AgentCorrectionBean.class));*/
				
				lSoaCustomerHdrDtlList = jdbcTemplate.query(AgentCorrectionQueryUtil.getPort(userDetails.getUserPortStr(),companyCode) , new BeanPropertyRowMapper<>(AgentCorrectionBean.class));			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSoaCustomerHdrDtlList;
	}
	
	@Override
	public List<SelectivityBean> agentList1() {
		List<SelectivityBean> agentList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.isAgent()){
						agentList = jdbcTemplate.query(AgentCorrectionQueryUtil.agent_List, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(SelectivityBean.class));
			}else{
				agentList = jdbcTemplate.query(AgentCorrectionQueryUtil.agent_List1, new BeanPropertyRowMapper<>(SelectivityBean.class));

			} }catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

	@Override
	public AgentCorrectionResultBean save(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String claimId = "";
		claimId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.CLAIM_ID, String.class);

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		try {

			int count1 = 0;

			int count = 0;
			String approvedBy ="";
			count1 = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.COUNT_FOR_AGENT, new Object[] { agentCorrectionBean.getVoyageCode(), agentCorrectionBean.getAgent(),
					agentCorrectionBean.getClaimReason(), agentCorrectionBean.getTcAmount(), agentCorrectionBean.getCompanyCode() }, Integer.class);
			if (count1 <= 0) {
				try
				{
				if(!agentCorrectionBean.getApprovedBy().equals(null) && !agentCorrectionBean.getApprovedBy().equals("") )
				{
					approvedBy =  jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_APPROVED_BY_ID,new Object[] {agentCorrectionBean.getApprovedBy()} ,String.class);
				}
				}
				catch(EmptyResultDataAccessException e)
				{
					
				}

				if(approvedBy.equals(null) || approvedBy.equals(""))
				{
					approvedBy = agentCorrectionBean.getApprovedBy();
				}
				
				/*
				 * select vendor_short_name from vendor_master where vendor_code
				 * = vendor
				 */
				String vendorShortName = "";
				vendorShortName = jdbcTemplate.queryForObject("select vendor_short_name as vsn from vendor_master where vendor_code = ?", new Object[] { agentCorrectionBean.getAgent() }, String.class);
				String agentClaimId = "";
				if(vendorShortName.equalsIgnoreCase("OREY")){
					agentClaimId = jdbcTemplate.queryForObject("SELECT CASE WHEN MAX(agent_claim_id) IS NULL THEN '"+vendorShortName+"'||'0001' ELSE '"+vendorShortName+"'||lpad(cast(cast((right(MAX(agent_claim_id),4)) as int)+1 as text),4,'0') END FROM agent_correction where agent_claim_id like '"+vendorShortName+"%' and agent_claim_id not like 'OREYS%'", new Object[] {}, String.class);
				}else{
					agentClaimId = jdbcTemplate.queryForObject("SELECT CASE WHEN MAX(agent_claim_id) IS NULL THEN '"+vendorShortName+"'||'0001' ELSE '"+vendorShortName+"'||lpad(cast(cast((right(MAX(agent_claim_id),4)) as int)+1 as text),4,'0') END FROM agent_correction where agent_claim_id like '"+vendorShortName+"%'", new Object[] {}, String.class);
				}
				
				System.out.println(agentClaimId);
				
				String autoFlag = "N";
				if(agentCorrectionBean.getAutoFlag()!="" && agentCorrectionBean.getAutoFlag()!=null ) {
				String isActive = agentCorrectionBean.getAutoFlag();
				if (isActive.equals("true")) {
					autoFlag = "Y";
				} else {
					autoFlag = "N";
				}
				}
				
				String approverName = "";
				approverName = jdbcTemplate.queryForObject("select emp_id as employeeName from employee_master where email_id =? and status='Y'", new Object[] { agentCorrectionBean.getApprovedBy() }, String.class);
				
				//upload check 
				boolean uploadCheck=true;
//				Integer uploadCheckcnt=0;
//				
//				Integer agentId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_LAST_ID, Integer.class);
//				
//				uploadCheckcnt = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.FILE_CHECK_AGENT, new Object[] {agentId+1 }, Integer.class);
//				
//				if(uploadCheckcnt>0){
//					
//					uploadCheck=true;
//				}
				
				int agentCorrectionId = getmax().getAgentCorrectionId() + 1;
			    agentCorrectionResultBean.setAgentCorrectionId(agentCorrectionId);

				if(uploadCheck){
				
			     count = jdbcTemplate.update(
					AgentCorrectionQueryUtil.INSERT_AGENT_CORRECTION,
					new Object[] { agentCorrectionId, claimId, userDetails.getUserId(), agentCorrectionBean.getDepartment(), agentCorrectionBean.getCurrencyCode(),
							agentCorrectionBean.getApprovedBy(), agentCorrectionBean.getClaimReason(), agentCorrectionBean.getNatureOfExpenses(),
							agentCorrectionBean.getExchangeRate(), agentCorrectionBean.getTcAmount(), agentCorrectionBean.getBcAmount(), userDetails.getUserId(),
							agentCorrectionBean.getVesselCode(), agentCorrectionBean.getVoyageCode(), agentCorrectionBean.getApproveStatus(),agentCorrectionBean.getAgent(), agentClaimId, approverName,agentCorrectionBean.getPortCode(), 
							agentCorrectionBean.getVendorCode(),autoFlag,agentCorrectionBean.getCompanyCode(), agentCorrectionBean.getInvoiceNumber(), agentCorrectionBean.getInvoiceDate() });
			     
				}else{
					
					agentCorrectionResultBean.setSuccess(false);
					agentCorrectionResultBean.setMessage("Attachment is missing! Can't save the record");
				}
			}
//			Integer agentCorrectionId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_LAST_ID, Integer.class);
//			agentCorrectionResultBean.setAgentCorrectionId(agentCorrectionId);
			agentCorrectionResultBean.setClaimId(claimId);

			if (count > 0) {

				agentCorrectionResultBean.setSuccess(true);

			} else {
				agentCorrectionResultBean.setSuccess(false);
			}

		} catch (DuplicateKeyException e) {
			if(!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && 
					e.getMessage().contains("claim_id_unique")){
				agentCorrectionResultBean.setMessage("Claim id already exist.");
				agentCorrectionResultBean.setSuccess(false);

			}
		} catch (Exception e) {
			agentCorrectionResultBean.setMessage("Error while saving claims");
			agentCorrectionResultBean.setSuccess(false);
		}

		return agentCorrectionResultBean;

	}
	
	

	@Override
	public AgentCorrectionResultBean view(Integer agentCorrectionId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		List<AgentCorrectionBean> lBean = new ArrayList<>();
		List<AgentCorrectionBean> lBean2 = new ArrayList<>();
		List<AgentCorrectionBean> lBean3 = new ArrayList<>();
		AgentCorrectionBean agentCorrectionBean = new AgentCorrectionBean();
		List<String> ls = null;
		
		String mailHist = "";

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(
				AgentCorrectionBean.class));
		lBean = jdbcTemplate.query(AgentCorrectionQueryUtil.getlist,new BeanPropertyRowMapper<>(AgentCorrectionBean.class),agentCorrectionId);
		lBean2 = jdbcTemplate.query(AgentCorrectionQueryUtil.getlistl1,new BeanPropertyRowMapper<>(AgentCorrectionBean.class),agentCorrectionId);
		lBean3 = jdbcTemplate.query(AgentCorrectionQueryUtil.getlistl2,new BeanPropertyRowMapper<>(AgentCorrectionBean.class),agentCorrectionId);
		agentCorrectionBean.setlBean(lBean);
		agentCorrectionBean.setL1file(lBean2);
		agentCorrectionBean.setL2file(lBean3);
		if(!(agentCorrectionBean.getLevel1Uphist() == null || agentCorrectionBean.getLevel1Uphist().isEmpty() || agentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {
			mailHist = agentCorrectionBean.getLevel1Uphist();
		}
				String[] strarr = null;
				strarr = mailHist.split(",");
				for(String str:strarr){
					//ls.add(str);
				}
				agentCorrectionBean.setLlevel1Uphist(ls);
				ls = null;
				mailHist = "";
				if(!(agentCorrectionBean.getLevel2Uphist() == null || agentCorrectionBean.getLevel2Uphist().isEmpty() || agentCorrectionBean.getLevel2Uphist().equalsIgnoreCase(""))) {
					mailHist = agentCorrectionBean.getLevel2Uphist();
				}
				
				strarr = null;
				strarr = mailHist.split(",");
				for(String str:strarr){
					//ls.add(str);
				}
				agentCorrectionBean.setLoginid(userDetails.getUserId());
				agentCorrectionBean.setLoginEmail(userDetails.getEmail());
				//agentCorrectionBean.setLlevel2Uphist(ls);
		/*String filepath = ConfigurationProps.exportFilesPath;
		
		agentCorrectionBean.setFilePath(filepath+ "/" + agentCorrectionId);*/
				
				String claimEmp = "";
				List<Map<String,Object>> row = jdbcTemplate.queryForList(" select employeeid as employeeid from claim_approver_mapping where status = 'Y' and isActive = 'Y' ");
				  for (Map<String, Object> rows : row) {
					  if(!(rows.isEmpty())) {
						  if(claimEmp == "" || claimEmp.equalsIgnoreCase("")) {
					  			claimEmp = (rows.get("employeeid").toString()).trim();
					  		}else {
					  			claimEmp = claimEmp+","+(rows.get("employeeid").toString()).trim();
					  		}
					  }else {
				  		
					  }
				  }
				  agentCorrectionBean.setClaimEmplist(claimEmp);
				  
		agentCorrectionResultBean.setFiles(fetchFileName( agentCorrectionId ));
		agentCorrectionResultBean.setFilesl1(fetchFileNamel1( agentCorrectionId ));
		agentCorrectionResultBean.setFilesl2(fetchFileNamel2( agentCorrectionId ));
		agentCorrectionResultBean.setAgentCorrectionBean(agentCorrectionBean);

		return agentCorrectionResultBean;

	}
	

public List<QuotationFileBean> fetchFileName(int id) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		List<AgentCorrectionResultBean> files = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			files = jdbcTemplate.query(AgentCorrectionQueryUtil.getFilePath, new Object[]{id},new BeanPropertyRowMapper<>(AgentCorrectionResultBean.class));
			if(files != null)
			{
				
				for(int i=0;i<files.size();i++)
				{
					
						QuotationFileBean bean = new QuotationFileBean();
						
						if(id > 447)
							bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
						else
							bean.setFilepath(ConfigurationProps.exportFilesPath);
						
						bean.setFilename(files.get(i).getFilename());
						bean.setCorrectionId(String.valueOf(id));
						quotCharges.add(bean);

					}
				}
			
			
			/*String filepath = ConfigurationProps.exportFilesPath ;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath +  id + "/");
						bean.setRobCode(id);
						quotCharges.add(bean);

					}
				}
			}*/


	
			
 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	

public List<QuotationFileBean> fetchFileNamel1(int id) {

	List<QuotationFileBean> quotCharges = new ArrayList<>();
	List<AgentCorrectionResultBean> files = new ArrayList<>();
	try {
		jdbcTemplate = new JdbcTemplate(dataSource);
		files = jdbcTemplate.query(AgentCorrectionQueryUtil.getFilePathl1, new Object[]{id},new BeanPropertyRowMapper<>(AgentCorrectionResultBean.class));
		if(files != null)
		{
			
			for(int i=0;i<files.size();i++)
			{
				
					QuotationFileBean bean = new QuotationFileBean();
					
					if(id > 447)
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
					else
						bean.setFilepath(ConfigurationProps.exportFilesPath);
					
					bean.setFilename(files.get(i).getFilename());
					bean.setName(files.get(i).getFilename());
					bean.setCorrectionId(String.valueOf(id));
					bean.setAgentCorrectionId(String.valueOf(id));
					quotCharges.add(bean);

				}
			}
		
		
		/*String filepath = ConfigurationProps.exportFilesPath ;
		File folder = new File(filepath);
		if (folder.listFiles() != null) {
			for (File fileEntry : folder.listFiles()) {
				if (fileEntry.isDirectory()) {

				} else {
					QuotationFileBean bean = new QuotationFileBean();
					bean.setFilename(fileEntry.getName());
					bean.setFilepath(ConfigurationProps.exportFilesPath +  id + "/");
					bean.setRobCode(id);
					quotCharges.add(bean);

				}
			}
		}*/



		


	} catch (Exception e) {
		e.printStackTrace();
	}
	return quotCharges;
}

public List<QuotationFileBean> fetchFileNamel2(int id) {

	List<QuotationFileBean> quotCharges = new ArrayList<>();
	List<AgentCorrectionResultBean> files = new ArrayList<>();
	try {
		jdbcTemplate = new JdbcTemplate(dataSource);
		files = jdbcTemplate.query(AgentCorrectionQueryUtil.getFilePathl2, new Object[]{id},new BeanPropertyRowMapper<>(AgentCorrectionResultBean.class));
		if(files != null)
		{
			
			for(int i=0;i<files.size();i++)
			{
				
					QuotationFileBean bean = new QuotationFileBean();
					
					if(id > 447)
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
					else
						bean.setFilepath(ConfigurationProps.exportFilesPath);
					
					bean.setFilename(files.get(i).getFilename());
					bean.setName(files.get(i).getFilename());
					bean.setCorrectionId(String.valueOf(id));
					bean.setAgentCorrectionId(String.valueOf(id));
					quotCharges.add(bean);

				}
			}
		
		
		



		


	} catch (Exception e) {
		e.printStackTrace();
	}
	return quotCharges;
}

	@Override
	public AgentCorrectionResultBean sendMail(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean bean = new AgentCorrectionBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		Integer agentCorrectionId = agentCorrectionBean.getAgentCorrectionId();

		String agentClaim = "";
		String claimId = agentCorrectionBean.getClaimId();
		agentCorrectionBean.setAgentclaim(claimId);
		

		List<Map<String,Object>> row2 = jdbcTemplate.queryForList(" select agent_claim_id from agent_correction where   claim_id =? limit 1 "
				  , new Object[] { claimId });
		  for (Map<String, Object> rows : row2) {
			  if(!(rows.isEmpty())) {
					  agentClaim = (rows.get("agent_claim_id").toString()).trim();
			  }
		  }

		bean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(AgentCorrectionBean.class));

		agentCorrectionBean.setVesselName(bean.getVesselName());
		agentCorrectionBean.setVoyageName(bean.getVoyageName());

		String level = "";

		try {

			 String tenantId = (String) request.getAttribute("tenantid");

			try {

				String toMail = null;
				String agentName = "";
				String deptName = "";
				String url = "";
				String url1 = "";
				Email email = new Email();

				if (!agentCorrectionBean.getApprovedBy().isEmpty()) {

					
					deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { userDetails.getUserId() }, String.class);

					toMail = agentCorrectionBean.getApprovedBy();
					
					
					
					//If the first level and department head same
					
					String deptHeadIEmail = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] { agentCorrectionBean.getDepartment() },
							String.class);
					
					String[] depMail = deptHeadIEmail.split(",");
					boolean flag2Level = false;
					
					for(String mailId : depMail){
						
						if(mailId.trim().equalsIgnoreCase(toMail.trim())){
							//flag2Level =true;
						}
					}
					
					  //Code Added - Claim Approver Mapping 1 
					
						List<Map<String,Object>> row = jdbcTemplate.queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
					  for (Map<String, Object> rows : row) {
					  
					  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(toMail.trim())){ flag2Level =true; } }
					  
					  if(!(bean.getAgentCrtapprovedBy2()==null || bean.getAgentCrtapprovedBy2().isEmpty() || bean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						 // toMail = bean.getAgentCrtapprovedBy2();
						  if(bean.getAgentCrtapprovedBy2().trim().equalsIgnoreCase(toMail.trim())){
								flag2Level =true;
							}
					  }
					  
					  System.out.println("Claim Approver Mapping 1");
					 
					if(flag2Level){
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
						/*
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/approveLevel2?id=" + agentCorrectionId;
						url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/rejectLevel2?id=" + agentCorrectionId;
							*/
					}else{
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
						/*
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/approveLevel1?id=" + agentCorrectionId;
						url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/rejectLevel1?id=" + agentCorrectionId;
						*/

					}
					
					
					//To trigger manually.............
					
					/*url = request.getScheme() + "://80.227.247.14:8041/MARSALINER/app/agent/approveLevel2?id=" + agentCorrectionId;

					url1 = request.getScheme() + "://80.227.247.14:8041/MARSALINER/app/agent/rejectLevel2?id=" + agentCorrectionId;

					deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] {  userDetails.getUserId()}, String.class);

					//agentName ="EAST WIND SHIPPING PVT LTD";
							
					String deptHeadId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					String deptHeadIEmail = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] { agentCorrectionBean.getDepartment() },
							String.class);

					toMail = deptHeadIEmail;*/


				} else {
					url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
					/*
					url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/approveLevel2?id=" + agentCorrectionId;

					url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/rejectLevel2?id=" + agentCorrectionId;
					*/

					deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] {  userDetails.getUserId()}, String.class);

					String deptHeadId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					String deptHeadIEmail = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] { agentCorrectionBean.getDepartment() },
							String.class);

					//toMail = deptHeadIEmail;
					
					  //Code Added - Claim Approver Mapping 4 boolean
					  boolean flag2Level = false; 
					  String dptHedMail = "";
					  List<Map<String, Object>> row = jdbcTemplate.queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
					  
					  for (Map<String, Object> rows : row) {
					  System.out.println(rows.get("l2Mailid").toString());
					  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(agentCorrectionBean.getApprovedBy().trim()))
					  { flag2Level =true; } 
					  if(dptHedMail == "") {
						  dptHedMail = (rows.get("l2Mailid").toString()).trim();
					  }else { dptHedMail = dptHedMail + "," +
					  (rows.get("l2Mailid").toString()).trim(); } } 
					  
					/*
					 * toMail = toMail + "," + dptHedMail;
					 */
					  if(!(bean.getAgentCrtapprovedBy2()==null || bean.getAgentCrtapprovedBy2().isEmpty() || bean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						  toMail = bean.getAgentCrtapprovedBy2();
					  }else {
						  toMail = dptHedMail;
					  }			  
					 
					  
					 
				}
				
				String agentEmail = jdbcTemplate.queryForObject("select email_id  from employee_master where emp_id =?", new Object[] { userDetails.getUserId() },
						String.class);
				System.out.println("agentEmail"+agentEmail);
				
				toMail = toMail;

				String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] {  userDetails.getUserId() }, String.class);
				
				String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  bean.getAgent() }, String.class);

				String path = agentCorrectionBean.getFilePath();

				String sFromAddress = "";
				if (emailEmp == null || emailEmp == "") {

					sFromAddress = "support@paragondynamics.in";

				} else {
					sFromAddress = emailEmp;

				} 		
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = toMail.split(",");

				email.setToEmailAddress(toEmailIds);
				 
				String bccMail = "support@paragondynamics.in";
				 String[] bccEmailIds = bccMail.split(",");
				 email.setBccEmailAddress(bccEmailIds);
				System.out.println(url);
				email.setSubject(agentClaim+" - Claims for Unbudgeted Cost - " + " " + agentName + " - Level 1");
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Claims for Unbudgeted Cost Details for your Approval  - Level 1" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Department</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Currency</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</td>"
						+ "<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
						+ "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + claimId + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentClaim + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url);
				sTrHtml += "\">"
						+ approve
						+ "</a>"
						/*+ ""
						+ "</button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url1);
				sTrHtml += "\">" + reject + "</a></button>"
						+ ""*/
						+ "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> "
						+ ""
						+ "</td>";
				sTrHtml += "</tr> ";
				trTag = trTag + sTrHtml;

				sb.append(trTag);
				sb.append("</tbody>");
				sb.append("</table>");

				sb.append("</body>");

				sb.append("</table></body></html>");

				sb.append("<br>");
				sb.append("<div>Best Regards,</div>");
				String emp = agentName;
				sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

				email.setBodyHtml(sb.toString());
				
				System.out.println("sendMail  "+" toMail==>"+toMail+" sFromAddress==>"+sFromAddress+" bccMail==>"+"bccMail");

				if (agentCorrectionBean.getFilePath() != null) {

					Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });

					MailUtility.sendMail(email, path);
					 	//agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
					agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);
					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

				} else {

					MailUtility.sendMail(email, "");
					Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });

					 //	agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
					agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);

					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;

	}

	@Override
	public boolean update(AgentCorrectionBean objChequeDepositCollectionBean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			String autoFlag = "N";
			String isActive = objChequeDepositCollectionBean.getAutoFlag();
			if (isActive == "true") {
				autoFlag = "Y";
			} else {
				autoFlag = "N";
			}

			jdbcTemplate.update(AgentCorrectionQueryUtil.updateQuery, new Object[] { objChequeDepositCollectionBean.getRemarks(), objChequeDepositCollectionBean.getStatus(),
					userDetails.getUserId(), objChequeDepositCollectionBean.getDisputeId(), autoFlag });
			System.out.println("Closed");
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

		return true;

	}
	
	
	@Override
	public boolean updatelevel1(AgentCorrectionBean agentCorrectionBean) {
		AgentCorrectionBean oagentCorrectionBean = new AgentCorrectionBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String upload_L1 = agentCorrectionBean.getAttachmentL1();
		try {
			String updateHist = "";
			String mailDtl = "";
			String getNow = "";
			
			 
			getNow = jdbcTemplate.queryForObject("Select to_char(now(),'DD-MM-YYYY hh:mm') as now", String.class);
			
			
			oagentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() }, new BeanPropertyRowMapper<>(
					AgentCorrectionBean.class));
			
			mailDtl = userDetails.getUsername()+" redirected to "+ agentCorrectionBean.getApprovedBy() +" from "+ oagentCorrectionBean.getApprovedBy() + " on Date with " + getNow;
			//System.out.println(mailDtl);
			boolean atfirst = false;
			
			if(!(oagentCorrectionBean.getLevel1Uphist() == null || oagentCorrectionBean.getLevel1Uphist().isEmpty() || oagentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {				
				if(agentCorrectionBean.getApprovedBy().trim().equalsIgnoreCase(oagentCorrectionBean.getApprovedBy().trim())) {
					updateHist = oagentCorrectionBean.getLevel1Uphist();
				}else {
					updateHist = oagentCorrectionBean.getLevel1Uphist()+","+mailDtl;atfirst = true;
				}
			}else {
				if(agentCorrectionBean.getApprovedBy().trim().equalsIgnoreCase(oagentCorrectionBean.getApprovedBy().trim())) {
				}else {
					updateHist = mailDtl;atfirst = true;
				}
			}
			
			if(!(agentCorrectionBean.getAppr1remarks() == null || agentCorrectionBean.getAppr1remarks().trim().isEmpty() || agentCorrectionBean.getAppr1remarks().trim().equalsIgnoreCase("")) ) {
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel1Uphist() == null || oagentCorrectionBean.getLevel1Uphist().isEmpty() || oagentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getAppr1remarks() == null) {
						oagentCorrectionBean.setAppr1remarks(agentCorrectionBean.getAppr1remarks());
					}
					if(agentCorrectionBean.getAppr1remarks().trim().equalsIgnoreCase(oagentCorrectionBean.getAppr1remarks().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("comment")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("comment")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("comment")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("comment")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("comment")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("comment")) && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("comment")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("comment")) && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else {
							updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getAppr1remarks() == null) {
						oagentCorrectionBean.setAppr1remarks(agentCorrectionBean.getAppr1remarks());
					}
					if(agentCorrectionBean.getAppr1remarks().trim().equalsIgnoreCase(oagentCorrectionBean.getAppr1remarks().trim())) {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}
			
			
			String departName = jdbcTemplate.queryForObject("select dept_name from department_master where dept_code = ? ", new Object[] { agentCorrectionBean.getDepartment() }, String.class);
			
			if(!(agentCorrectionBean.getDepartment() == null || agentCorrectionBean.getDepartment().trim().isEmpty() || agentCorrectionBean.getDepartment().trim().equalsIgnoreCase("")) ) {
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel1Uphist() == null || oagentCorrectionBean.getLevel1Uphist().isEmpty() || oagentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getDepartment() == null) {
						oagentCorrectionBean.setDepartment(agentCorrectionBean.getDepartment());
					}
					if(agentCorrectionBean.getDepartment().trim().equalsIgnoreCase(oagentCorrectionBean.getDepartment().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Department")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Department")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Department")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Department")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Department")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Department as : "+departName;atfirst = true;
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Department")) && atfirst){
							updateHist = updateHist +" ----- Updated the Department as : "+departName;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Department")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Department as : "+departName;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Department")) && atfirst){
							updateHist = updateHist +" ----- Updated the Department as : "+departName;atfirst = true;
						}else {
							updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getDepartment() == null) {
						oagentCorrectionBean.setDepartment(agentCorrectionBean.getDepartment());
					}
					if(agentCorrectionBean.getDepartment().trim().equalsIgnoreCase(oagentCorrectionBean.getDepartment().trim())) {
						
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Department as : "+departName;atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Department as : "+departName;atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Department as : "+departName;atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}
			
			
			
			
			String employeeName1 = jdbcTemplate.queryForObject("select emp_name from employee_master where emp_id = ? ", new Object[] { agentCorrectionBean.getEmpLevel1() }, String.class);
			
			if(!(agentCorrectionBean.getEmpLevel1() == null || agentCorrectionBean.getEmpLevel1().trim().isEmpty() || agentCorrectionBean.getEmpLevel1().trim().equalsIgnoreCase("")) ) {
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel1Uphist() == null || oagentCorrectionBean.getLevel1Uphist().isEmpty() || oagentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getEmpLevel1() == null) {
						oagentCorrectionBean.setEmpLevel1(agentCorrectionBean.getEmpLevel1());
					}
					if(agentCorrectionBean.getEmpLevel1().trim().equalsIgnoreCase(oagentCorrectionBean.getEmpLevel1().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level1 Employee as : "+employeeName1;atfirst = true;
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && atfirst){
							updateHist = updateHist +" ----- Updated the Level1 Employee as : "+employeeName1;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level1 Employee as : "+employeeName1;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level1 Employee")) && atfirst){
							updateHist = updateHist +" ----- Updated the Level1 Employee as : "+employeeName1;atfirst = true;
						}else {
							updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getEmpLevel1() == null) {
						oagentCorrectionBean.setEmpLevel1(agentCorrectionBean.getEmpLevel1());
					}
					if(agentCorrectionBean.getEmpLevel1().trim().equalsIgnoreCase(oagentCorrectionBean.getEmpLevel1().trim())) {
						
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level1 Employee as : "+employeeName1;atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Level1 Employee as : "+employeeName1;atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Level1 Employee as : "+employeeName1;atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}
			
			
			
			
			
			
			
			
			if(!(agentCorrectionBean.getEmpLevel2() == null || agentCorrectionBean.getEmpLevel2().trim().isEmpty() || agentCorrectionBean.getEmpLevel2().trim().equalsIgnoreCase("")) ) {
				String employeeName2 = jdbcTemplate.queryForObject("select emp_name from employee_master where emp_id = ? ", new Object[] { agentCorrectionBean.getEmpLevel2() }, String.class);
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel1Uphist() == null || oagentCorrectionBean.getLevel1Uphist().isEmpty() || oagentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getEmpLevel2() == null) {
						oagentCorrectionBean.setEmpLevel2(agentCorrectionBean.getEmpLevel2());
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
					if(agentCorrectionBean.getEmpLevel2().trim().equalsIgnoreCase(oagentCorrectionBean.getEmpLevel2().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 Employee")) && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else {
							updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getEmpLevel2() == null) {
						oagentCorrectionBean.setEmpLevel2(agentCorrectionBean.getEmpLevel2());
					}
					if(agentCorrectionBean.getEmpLevel2().trim().equalsIgnoreCase(oagentCorrectionBean.getEmpLevel2().trim())) {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Level2 Employee as : "+employeeName2;atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}
			
			if(!(agentCorrectionBean.getEmpLevel2() == null || agentCorrectionBean.getEmpLevel2().trim().isEmpty() || agentCorrectionBean.getEmpLevel2().trim().equalsIgnoreCase("")) ) {
			if(!(agentCorrectionBean.getApprovedBy2() == null || agentCorrectionBean.getApprovedBy2().trim().isEmpty() || agentCorrectionBean.getApprovedBy2().trim().equalsIgnoreCase("")) ) {
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel1Uphist() == null || oagentCorrectionBean.getLevel1Uphist().isEmpty() || oagentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getAgentCrtapprovedBy2() == null) {
						oagentCorrectionBean.setAgentCrtapprovedBy2(agentCorrectionBean.getApprovedBy2()); 
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
					if(agentCorrectionBean.getApprovedBy2().trim().equalsIgnoreCase(oagentCorrectionBean.getAgentCrtapprovedBy2().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Level2 MailID")) && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else {
							updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getAgentCrtapprovedBy2() == null) {
						oagentCorrectionBean.setAgentCrtapprovedBy2(agentCorrectionBean.getApprovedBy2()); 
					}
					if(agentCorrectionBean.getApprovedBy2().trim().equalsIgnoreCase(oagentCorrectionBean.getAgentCrtapprovedBy2().trim())) {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Level2 MailID as : "+agentCorrectionBean.getApprovedBy2();atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}
			}
			
			if(!(agentCorrectionBean.getCostto() == null || agentCorrectionBean.getCostto().trim().isEmpty() || agentCorrectionBean.getCostto().trim().equalsIgnoreCase("")) ) {
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel1Uphist() == null || oagentCorrectionBean.getLevel1Uphist().isEmpty() || oagentCorrectionBean.getLevel1Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getCostto() == null) {
						oagentCorrectionBean.setCostto(agentCorrectionBean.getCostto());
					}
					if(agentCorrectionBean.getCostto().trim().equalsIgnoreCase(oagentCorrectionBean.getCostto().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Cost to")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Cost to")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Cost to")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Cost toe")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Cost to")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Cost to as : "+agentCorrectionBean.getCostto();atfirst = true;
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel1Uphist().contains("Cost to")) && atfirst){
							updateHist = updateHist +" ----- Updated the Cost to as : "+agentCorrectionBean.getCostto();atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Cost to")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Cost to as : "+agentCorrectionBean.getCostto();atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel1Uphist().contains("Cost to")) && atfirst){
							updateHist = updateHist +" ----- Updated the Cost to as : "+agentCorrectionBean.getCostto();atfirst = true;
						}else {
							updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getCostto() == null) {
						oagentCorrectionBean.setCostto(agentCorrectionBean.getCostto());
					}
					if(agentCorrectionBean.getCostto().trim().equalsIgnoreCase(oagentCorrectionBean.getCostto().trim())) {
						
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the Cost to as : "+agentCorrectionBean.getCostto();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the Cost to as : "+agentCorrectionBean.getCostto();atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the Cost to as : "+agentCorrectionBean.getCostto();atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}
			
			
			if(agentCorrectionBean.getEmpLevel2() == null || agentCorrectionBean.getEmpLevel2().isEmpty() || agentCorrectionBean.getEmpLevel2().equalsIgnoreCase("") ) {
				agentCorrectionBean.setApprovedBy2(agentCorrectionBean.getAgentCrtapprovedBy2());
			}
			
			
			System.out.println(updateHist);
 			System.out.println(agentCorrectionBean.getApprovedBy2());
 
			
			Date currentDate = new Date();
			String approverName = "";
			approverName =  jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_EMP_BY_ID,new Object[] {agentCorrectionBean.getAgentCorrectionId()} ,String.class);
			
			if(approverName.equalsIgnoreCase(agentCorrectionBean.getEmpLevel1())) {
				
				jdbcTemplate.update(AgentCorrectionQueryUtil.updateLevel1Approver, new Object[] { agentCorrectionBean.getEmpLevel1(), agentCorrectionBean.getApprovedBy(),
						agentCorrectionBean.getEmpLevel2(), agentCorrectionBean.getApprovedBy2(), agentCorrectionBean.getAppr1remarks(),
						agentCorrectionBean.getCostto(), userDetails.getUserId(), agentCorrectionBean.getDepartment(),updateHist,upload_L1,null, agentCorrectionBean.getAgentCorrectionId() });
				
			} else {
				
				jdbcTemplate.update(AgentCorrectionQueryUtil.updateLevel1Approver, new Object[] { agentCorrectionBean.getEmpLevel1(), agentCorrectionBean.getApprovedBy(),
						agentCorrectionBean.getEmpLevel2(), agentCorrectionBean.getApprovedBy2(), agentCorrectionBean.getAppr1remarks(),
						agentCorrectionBean.getCostto(), userDetails.getUserId(), agentCorrectionBean.getDepartment(),updateHist,upload_L1,currentDate, agentCorrectionBean.getAgentCorrectionId() });
			}
			
			
			
			//update agent_correction set approved_by = ?, apprej_level1_remarks = ?, costto = ?,modified_by=?, modified_on = now() where agent_correction_id = ?
			System.out.println("Closed");
			
			
			
			
			
			



			AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

			AgentCorrectionBean bean = new AgentCorrectionBean();



			Integer agentCorrectionId = agentCorrectionBean.getAgentCorrectionId();

			String agentClaim = agentCorrectionBean.getAgentclaim();
			String claimId = agentCorrectionBean.getClaimId();

			agentCorrectionBean.setAgentclaim(agentClaim);
			agentCorrectionBean.setClaimId(claimId);
			
			bean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(AgentCorrectionBean.class));

			agentCorrectionBean.setVesselName(bean.getVesselName());
			agentCorrectionBean.setVoyageName(bean.getVoyageName());

			String level = "Level 1";

			try {

				// String tenantId = (String) request.getAttribute("tenantid");

				try {

					String toMail = null;
					String agentName = "";
					String deptName = "";
					String url = "";
					String url1 = "";
					Email email = new Email();

					String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  bean.getAgent() }, String.class);
					
					String agentEmail = jdbcTemplate.queryForObject("select email_id  from employee_master where emp_id =?", new Object[] { agentCorrectionBean.getEmpid() },
							String.class);
					System.out.println("agentEmail"+agentEmail);	
					
					toMail = bean.getApprovedBy()+","+ agentEmail;

					String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] {  userDetails.getUserId() }, String.class);
					String path = agentCorrectionBean.getFilePath();

					String sFromAddress = "";
					if (emailEmp == null || emailEmp == "") {

						sFromAddress = "support@paragondynamics.in";

					} else {
						sFromAddress = emailEmp;
					}
	
					email.setFromEmailAddress(sFromAddress);
					String[] toEmailIds = toMail.split(",");

					email.setToEmailAddress(toEmailIds);
					
 
					String bccMail = "support@paragondynamics.in";
					 	String[] bccEmailIds = bccMail.split(",");
					 		email.setBccEmailAddress(bccEmailIds);
	System.out.println(url);
					email.setSubject("Claims for Unbudgeted Cost - " + " " + agentName);
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");
					
					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Claims for Unbudgeted Cost Details - Level 1 Update" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Department</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Currency</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</td>"
							+ "<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Approval MailId</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
							+ "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + claimId + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentClaim + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" >" + bean.getApprovedBy() 
							/*
							 * +
							 * "<button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\""
							 * ; sTrHtml = sTrHtml.concat(url); sTrHtml += "\">"
							 * + approve + "</a>"
							 */
							/*+ ""
							+ "</button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					sTrHtml = sTrHtml.concat(url1);
					sTrHtml += "\">" + reject + "</a></button>"
							+ ""*/
							+ "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> "
							+ ""
							+ "</td>";
					sTrHtml += "</tr> ";
					trTag = trTag + sTrHtml;
System.out.println(sTrHtml);
					sb.append(trTag);
					sb.append("</tbody>");
					sb.append("</table>");

					sb.append("</body>");

					sb.append("</table></body></html>");

					sb.append("<br>");
					sb.append("<div>Best Regards,</div>");
					String emp = agentName;
					sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

					email.setBodyHtml(sb.toString());
					
					System.out.println("sendMail  "+" toMail==>"+toMail+" sFromAddress==>"+sFromAddress+" bccMail==>"+"bccMail");

					if (agentCorrectionBean.getFilePath() != null) {

						//Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });
						MailUtility.sendMail(email, path);
						//agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
						//agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);
						//count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

					} else {

						MailUtility.sendMail(email, "");
						//Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });
						//agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
						//agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);

						//count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

					}

				} catch (Exception e) {
					e.printStackTrace();
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}
	
	
	
	@Override
	public AgentCorrectionResultBean sendMaill1(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean bean = new AgentCorrectionBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		Integer agentCorrectionId = agentCorrectionBean.getAgentCorrectionId();

		String agentClaim = agentCorrectionBean.getAgentclaim();
		String claimId = agentCorrectionBean.getClaimId();

		agentCorrectionBean.setAgentclaim(agentClaim);
		agentCorrectionBean.setClaimId(claimId);

		bean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(AgentCorrectionBean.class));

		agentCorrectionBean.setVesselName(bean.getVesselName());
		agentCorrectionBean.setVoyageName(bean.getVoyageName());

		String level = "";

		try {

			 String tenantId = (String) request.getAttribute("tenantid");

			try {

				String toMail = null;
				String agentName = "";
				String deptName = "";
				String url = "";
				String url1 = "";
				Email email = new Email();

				if (!agentCorrectionBean.getApprovedBy().isEmpty()) {

					
					deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);
					agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { userDetails.getUserId() }, String.class);
					toMail = agentCorrectionBean.getApprovedBy();
					
					
					boolean flag2Level = false;
						List<Map<String,Object>> row = jdbcTemplate.queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
						
					  for (Map<String, Object> rows : row) {					  
						  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(toMail.trim())){ flag2Level =true; } 
					  }
					  
					  if(!(bean.getAgentCrtapprovedBy2()==null || bean.getAgentCrtapprovedBy2().isEmpty() || bean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						  if(bean.getAgentCrtapprovedBy2().trim().equalsIgnoreCase(toMail.trim())){
								flag2Level =true;
							}
					  }
					  
					  System.out.println("Claim Approver Mapping 1");
					 
					if(flag2Level){
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
					}else{
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
					}
					


				} else {
					url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();


					deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);
					agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] {  userDetails.getUserId()}, String.class);
					String deptHeadId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD, new Object[] { agentCorrectionBean.getDepartment() }, String.class);
					String deptHeadIEmail = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					
					  //Code Added - Claim Approver Mapping 4 boolean
					  boolean flag2Level = false; 
					  String dptHedMail = "";
					  List<Map<String, Object>> row = jdbcTemplate.queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
					  
					  for (Map<String, Object> rows : row) {
					  System.out.println(rows.get("l2Mailid").toString());
					  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(agentCorrectionBean.getApprovedBy().trim()))
					  { flag2Level =true; } 
					  if(dptHedMail == "") {
						  dptHedMail = (rows.get("l2Mailid").toString()).trim();
					  }else { dptHedMail = dptHedMail + "," +
					  (rows.get("l2Mailid").toString()).trim(); } } 
					  
					/*
					 * toMail = toMail + "," + dptHedMail;
					 */
					  if(!(bean.getAgentCrtapprovedBy2()==null || bean.getAgentCrtapprovedBy2().isEmpty() || bean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						  toMail = bean.getAgentCrtapprovedBy2();
					  }else {
						  toMail = dptHedMail;
					  }			  
					 
					  
					 
				}
				String level1="";
				if(!(bean.getApprovedBy()==null || bean.getApprovedBy().isEmpty() || bean.getApprovedBy().equalsIgnoreCase(""))) {
					level1 = bean.getApprovedBy();
				  }
				
				toMail = level1+","+toMail;

				String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] {  userDetails.getUserId() }, String.class);
				
				String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  bean.getAgent() }, String.class);

				String path = agentCorrectionBean.getFilePath();

				String sFromAddress = "";
				if (emailEmp == null || emailEmp == "") {

					sFromAddress = "support@paragondynamics.in";

				} else {
					sFromAddress = emailEmp;

				}
				/*
				 * System.out.println("Claim Approver Mapping 4 toMail==>"
				 * +toMail +" " +agentCorrectionBean.getDepartment());
				 */			
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = null;
				String[] ccEmailAddress = null;
				String ccEmail = null;
				
				// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
				
				if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
					toMail = null;
					toMail = "appsupport@marsaocean.com";
					toEmailIds = toMail.split(",");
				} else {
					toEmailIds = toMail.split(",");
				}
				
				// END
				
				List<String> list = new ArrayList<>(Arrays.asList(toEmailIds));
				list.remove("appsupport@marsaocean.com");
				toEmailIds = list.toArray(new String[0]);

				email.setToEmailAddress(toEmailIds);
				
				 
				String bccMail = "support@paragondynamics.in";
				 String[] bccEmailIds = bccMail.split(",");
				 email.setBccEmailAddress(bccEmailIds);
				System.out.println(url);
				email.setSubject(agentClaim+" - Claims for Unbudgeted Cost - " + " " + agentName);
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");
				
				// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
				
				if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
					ccEmail = "appsupport@marsaocean.com";
					ccEmailAddress = ccEmail.split(",");
					email.setCcEmailAddress(ccEmailAddress);
				}

				if (ccEmail != null && !ccEmail.equalsIgnoreCase("")) {
					sb.append("<div>CC : sgopes@gmail.com," + ccEmail + "</div><br><br>");
				} else {
					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
				}
				
				// END

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Claims for Unbudgeted Cost Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Department</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Currency</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</td>"
						+ "<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
						+ "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + claimId + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentClaim + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url);
				sTrHtml += "\">"
						+ approve
						+ "</a>"
						/*+ ""
						+ "</button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url1);
				sTrHtml += "\">" + reject + "</a></button>"
						+ ""*/
						+ "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> "
						+ ""
						+ "</td>";
				sTrHtml += "</tr> ";
				trTag = trTag + sTrHtml;

				sb.append(trTag);
				sb.append("</tbody>");
				sb.append("</table>");

				sb.append("</body>");

				sb.append("</table></body></html>");

				sb.append("<br>");
				sb.append("<div>Best Regards,</div>");
				String emp = agentName;
				sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

				email.setBodyHtml(sb.toString());
				
				System.out.println("sendMail  "+" toMail==>"+toMail+" sFromAddress==>"+sFromAddress+" bccMail==>"+"bccMail");

				if (agentCorrectionBean.getFilePath() != null) {

					Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });

					MailUtility.sendMail(email, path);
					 //	agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
					agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);
					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

				} else {

					MailUtility.sendMail(email, "");
					Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });

					// agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
					agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);

					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;

	}
	
	
	
	@Override
	public boolean updatelevel2(AgentCorrectionBean agentCorrectionBean) {
		AgentCorrectionBean oagentCorrectionBean = new AgentCorrectionBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String updateHist = "";
			String mailHist = "";
			String mailDtl = "";
			String getNow = "";
			
			getNow = jdbcTemplate.queryForObject("Select to_char(now(),'DD-MM-YYYY hh:mm') as now", String.class);
			
			jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_LEVEL2_APPROVER, new Object[] { userDetails.getEmail(), agentCorrectionBean.getAgentCorrectionId() } );
			
			oagentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() }, new BeanPropertyRowMapper<>(
					AgentCorrectionBean.class));
			agentCorrectionBean.setApprovedBy2(oagentCorrectionBean.getApprovedBy2());
			
			//mailDtl = userDetails.getUserId()+"-"+userDetails.getUsername()+" updated mail Id "+oagentCorrectionBean.getApprovedBy2()+" to "+agentCorrectionBean.getApprovedBy2();
			mailDtl = userDetails.getUsername()+" redirected to "+ agentCorrectionBean.getApprovedBy2() +" from "+ oagentCorrectionBean.getApprovedBy2() + " on Date with " + getNow;
			boolean atfirst = false;
			/*
			 * if(!(oagentCorrectionBean.getLevel2Uphist() == null ||
			 * oagentCorrectionBean.getLevel2Uphist().isEmpty() ||
			 * oagentCorrectionBean.getLevel2Uphist().equalsIgnoreCase(""))) {
			 * mailHist = oagentCorrectionBean.getLevel2Uphist()+","+mailDtl;
			 * }else { mailHist = mailDtl; }
			 */
			
			if(!(oagentCorrectionBean.getLevel2Uphist() == null || oagentCorrectionBean.getLevel2Uphist().isEmpty() || oagentCorrectionBean.getLevel2Uphist().equalsIgnoreCase(""))) {				
				if(agentCorrectionBean.getApprovedBy2().trim().equalsIgnoreCase(oagentCorrectionBean.getApprovedBy2().trim())) {
					updateHist = oagentCorrectionBean.getLevel2Uphist();
				}else {
					updateHist = oagentCorrectionBean.getLevel2Uphist()+","+mailDtl;atfirst = true;
				}
			}else {
				if(agentCorrectionBean.getApprovedBy2().trim().equalsIgnoreCase(oagentCorrectionBean.getApprovedBy2().trim())) {
				}else {
					updateHist = mailDtl;atfirst = true;
				}
			}
			
			
			
			
			/*String employeeName = jdbcTemplate.queryForObject("select emp_name from employee_master where emp_id = ? ", new Object[] { agentCorrectionBean.getEmpLevel2() }, String.class);
			
			if(!(agentCorrectionBean.getEmpLevel2() == null || agentCorrectionBean.getEmpLevel2().trim().isEmpty() || agentCorrectionBean.getEmpLevel2().trim().equalsIgnoreCase("")) ) {
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel2Uphist() == null || oagentCorrectionBean.getLevel2Uphist().isEmpty() || oagentCorrectionBean.getLevel2Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getEmpLevel2() == null) {
						oagentCorrectionBean.setEmpLevel2(agentCorrectionBean.getEmpLevel2());
					}
					if(agentCorrectionBean.getEmpLevel2().trim().equalsIgnoreCase(oagentCorrectionBean.getEmpLevel2().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("employee")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("employee")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("employee")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("employee")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel2Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("employee")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the employee as : "+employeeName;atfirst = true;
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("employee")) && atfirst){
							updateHist = updateHist +" ----- Updated the employee as : "+employeeName;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("comment")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the employee as : "+employeeName;atfirst = true;
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("employee")) && atfirst){
							updateHist = updateHist +" ----- Updated the employee as : "+employeeName;atfirst = true;
						}else {
							updateHist = oagentCorrectionBean.getLevel2Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getEmpLevel2() == null) {
						oagentCorrectionBean.setEmpLevel2(agentCorrectionBean.getEmpLevel2());
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the employee as : "+agentCorrectionBean.getAppr2remarks();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the employee as : "+employeeName;atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the employee as : "+employeeName;atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
					if(agentCorrectionBean.getEmpLevel2().trim().equalsIgnoreCase(oagentCorrectionBean.getEmpLevel2().trim())) {
						
						
						
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the employee as : "+agentCorrectionBean.getAppr2remarks();atfirst = true;
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the employee as : "+employeeName;atfirst = true;
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the employee as : "+employeeName;atfirst = true;
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}*/
			
			if(!(agentCorrectionBean.getAppr2remarks() == null || agentCorrectionBean.getAppr2remarks().trim().isEmpty() || agentCorrectionBean.getAppr2remarks().trim().equalsIgnoreCase("")) ) {
				System.out.println("remark entered");
				if(!(oagentCorrectionBean.getLevel2Uphist() == null || oagentCorrectionBean.getLevel2Uphist().isEmpty() || oagentCorrectionBean.getLevel2Uphist().equalsIgnoreCase(""))) {
					System.out.println("oagentCorrectionBean has");
					if(oagentCorrectionBean.getAppr2remarks() == null) {
						if(oagentCorrectionBean.getAppr2remarks() == null && !agentCorrectionBean.getAppr2remarks().trim().equalsIgnoreCase("")) {
							if(updateHist!="" && !atfirst) {
								updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
							}else if(updateHist!="" && atfirst){
								updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
							}else if(updateHist==""){
								updateHist = userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
							}else {
								//updateHist = oagentCorrectionBean.getLevel1Uphist();
							}
							oagentCorrectionBean.setAppr2remarks(agentCorrectionBean.getAppr2remarks());
						}else {
						oagentCorrectionBean.setAppr2remarks(agentCorrectionBean.getAppr2remarks());
						}
					}
					if(agentCorrectionBean.getAppr2remarks().trim().equalsIgnoreCase(oagentCorrectionBean.getAppr2remarks().trim())) {
						System.out.println("remk eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("comment")) && !atfirst) {
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("comment")) && atfirst){
							//updateHist = updateHist +" \n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("comment")) && !atfirst){
							//updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("comment")) && atfirst){
							//updateHist = updateHist +"\n Updated the comment as : "+agentCorrectionBean.getAppr1remarks();
						}else {
							updateHist = oagentCorrectionBean.getLevel2Uphist();
						}
					}else {
						System.out.println("remk not eql");
						if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("comment")) && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else if(updateHist!="" && !(oagentCorrectionBean.getLevel2Uphist().contains("comment")) && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("comment")) && !atfirst){
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else if(updateHist!="" && (oagentCorrectionBean.getLevel2Uphist().contains("comment")) && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else {
							updateHist = oagentCorrectionBean.getLevel2Uphist();
						}
					}					
				}else {
					System.out.println("null");
					if(oagentCorrectionBean.getAppr2remarks() == null) {
						oagentCorrectionBean.setAppr2remarks(agentCorrectionBean.getAppr2remarks());
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
					if(agentCorrectionBean.getAppr2remarks().trim().equalsIgnoreCase(oagentCorrectionBean.getAppr2remarks().trim())) {
						
					}else {
						if(updateHist!="" && !atfirst) {
							updateHist = updateHist +","+userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else if(updateHist!="" && atfirst){
							updateHist = updateHist +" ----- Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else if(updateHist==""){
							updateHist = userDetails.getUsername()+" Updated the comment as : "+agentCorrectionBean.getAppr2remarks();
						}else {
							//updateHist = oagentCorrectionBean.getLevel1Uphist();
						}
					}
				}
			}
			
			
			System.out.println(mailHist);
			jdbcTemplate.update(AgentCorrectionQueryUtil.updateLevel2Approver, new Object[] { agentCorrectionBean.getEmpLevel2(), agentCorrectionBean.getApprovedBy2(), agentCorrectionBean.getAppr2remarks(),agentCorrectionBean.getAppr1remarks(),
					userDetails.getUserId(),updateHist,agentCorrectionBean.getCostto(),agentCorrectionBean.getAccountHeadCode(),agentCorrectionBean.getSubAccountCode(),agentCorrectionBean.getApproveDate(), agentCorrectionBean.getVesselCode(), agentCorrectionBean.getVoyageCode(), agentCorrectionBean.getAgentCorrectionId() });
			//update agent_correction set approved_by2 = ?, apprej_level2_remarks = ?, modified_by=?, modified_on = now() where agent_correction_id = ?
			System.out.println("Closed");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}
	
	
	
	
	@Override
	public AgentCorrectionResultBean sendMaill2(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean bean = new AgentCorrectionBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		Integer agentCorrectionId = agentCorrectionBean.getAgentCorrectionId();

		String agentClaim = agentCorrectionBean.getAgentclaim();
		String claimId = agentCorrectionBean.getClaimId();

		agentCorrectionBean.setAgentclaim(agentClaim);
		agentCorrectionBean.setClaimId(claimId);

		bean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(AgentCorrectionBean.class));

		agentCorrectionBean.setVesselName(bean.getVesselName());
		agentCorrectionBean.setVoyageName(bean.getVoyageName());

		String level = "";

		try {

			 String tenantId = (String) request.getAttribute("tenantid");

			try {

				String toMail = null;
				String agentName = "";
				String deptName = "";
				String url = "";
				String url1 = "";
				Email email = new Email();

				if (!agentCorrectionBean.getApprovedBy().isEmpty()) {

					
					deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);
					agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { userDetails.getUserId() }, String.class);
					toMail = agentCorrectionBean.getApprovedBy();
					
					
					boolean flag2Level = false;
						List<Map<String,Object>> row = jdbcTemplate.queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
						
					  for (Map<String, Object> rows : row) {					  
						  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(toMail.trim())){ flag2Level =true; } 
					  }
					  
					  if(!(bean.getAgentCrtapprovedBy2()==null || bean.getAgentCrtapprovedBy2().isEmpty() || bean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						  if(bean.getAgentCrtapprovedBy2().trim().equalsIgnoreCase(toMail.trim())){
								flag2Level =true;
							}
					  }
					  
					  System.out.println("Claim Approver Mapping 1");
					 
					if(flag2Level){
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
					}else{
						url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
					}
					


				} else {
					url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();


					deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);
					agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] {  userDetails.getUserId()}, String.class);
					String deptHeadId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD, new Object[] { agentCorrectionBean.getDepartment() }, String.class);
					String deptHeadIEmail = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					
					  //Code Added - Claim Approver Mapping 4 boolean
					  boolean flag2Level = false; 
					  String dptHedMail = "";
					  List<Map<String, Object>> row = jdbcTemplate.queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
					  
					  for (Map<String, Object> rows : row) {
					  System.out.println(rows.get("l2Mailid").toString());
					  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(agentCorrectionBean.getApprovedBy().trim()))
					  { flag2Level =true; } 
					  if(dptHedMail == "") {
						  dptHedMail = (rows.get("l2Mailid").toString()).trim();
					  }else { dptHedMail = dptHedMail + "," +
					  (rows.get("l2Mailid").toString()).trim(); } } 
					  
					/*
					 * toMail = toMail + "," + dptHedMail;
					 */
					  if(!(bean.getAgentCrtapprovedBy2()==null || bean.getAgentCrtapprovedBy2().isEmpty() || bean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						  toMail = bean.getAgentCrtapprovedBy2();
					  }else {
						  toMail = dptHedMail;
					  }			  
					 
					  
					 
				}
				//Code Added - Claim Approver Mapping 4 boolean
				  boolean flag2Level = false; 
				  String dptHedMail = "";
				  List<Map<String, Object>> row = jdbcTemplate.queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
				  , new Object[] { agentCorrectionBean.getDepartment() });
				  
				  
				  
				  for (Map<String, Object> rows : row) {
				  System.out.println(rows.get("l2Mailid").toString());
				  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(agentCorrectionBean.getApprovedBy().trim()))
				  { flag2Level =true; } 
				  if(dptHedMail == "") {
					  dptHedMail = (rows.get("l2Mailid").toString()).trim();
				  }else { dptHedMail = dptHedMail + "," +
				  (rows.get("l2Mailid").toString()).trim(); } } 
				  
				/*
				 * toMail = toMail + "," + dptHedMail;
				 */
				  if(!(bean.getAgentCrtapprovedBy2()==null || bean.getAgentCrtapprovedBy2().isEmpty() || bean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
					  toMail = bean.getAgentCrtapprovedBy2();
				  }else {
					  toMail = dptHedMail;
				  }	
				
				

				String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] {  userDetails.getUserId() }, String.class);
				String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  bean.getAgent() }, String.class);

				String path = agentCorrectionBean.getFilePath();

				String sFromAddress = "";
				if (emailEmp == null || emailEmp == "") {

					sFromAddress = "support@paragondynamics.in";

				} else {
					sFromAddress = emailEmp;

				}
				/*
				 * System.out.println("Claim Approver Mapping 4 toMail==>"
				 * +toMail +" " +agentCorrectionBean.getDepartment());
				 */			
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = null;
				String[] ccEmailAddress = null;
				String ccEmail = null;
				
				// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
				
				if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
					toMail = null;
					toMail = "appsupport@marsaocean.com";
					toEmailIds = toMail.split(",");
				} else {
					toEmailIds = toMail.split(",");
				}
				
				// END

				email.setToEmailAddress(toEmailIds);
				 
				String bccMail = "support@paragondynamics.in";
				 String[] bccEmailIds = bccMail.split(",");
				 email.setBccEmailAddress(bccEmailIds);
				System.out.println(url);
				email.setSubject(agentClaim + " - Claims for Unbudgeted Cost - " + " " + agentName);
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");
				
				// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
				
				if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
					ccEmail = "appsupport@marsaocean.com";
					ccEmailAddress = ccEmail.split(",");
					email.setCcEmailAddress(ccEmailAddress);
				}

				if (ccEmail != null && !ccEmail.equalsIgnoreCase("")) {
					sb.append("<div>CC : sgopes@gmail.com," + ccEmail + "</div><br><br>");
				} else {
					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
				}
				
				// END

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Claims for Unbudgeted Cost Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Department</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Currency</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</td>"
						+ "<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
						+ "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + claimId + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentClaim + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url);
				sTrHtml += "\">"
						+ approve
						+ "</a>"
						/*+ ""
						+ "</button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url1);
				sTrHtml += "\">" + reject + "</a></button>"
						+ ""*/
						+ "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> "
						+ ""
						+ "</td>";
				sTrHtml += "</tr> ";
				trTag = trTag + sTrHtml;

				sb.append(trTag);
				sb.append("</tbody>");
				sb.append("</table>");

				sb.append("</body>");

				sb.append("</table></body></html>");

				sb.append("<br>");
				sb.append("<div>Best Regards,</div>");
				String emp = agentName;
				sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

				email.setBodyHtml(sb.toString());
				
				System.out.println("sendMail  "+" toMail==>"+toMail+" sFromAddress==>"+sFromAddress+" bccMail==>"+"bccMail");

				if (agentCorrectionBean.getFilePath() != null) {

					Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });

					MailUtility.sendMail(email, path);
					 //	agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
					agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);
					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

				} else {

					MailUtility.sendMail(email, "");
					Integer count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_MAIL_STATUS, new Object[] { agentCorrectionId });

					// agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionId, toMail, level);
					agentCorrectionResultBean = sendMailForAgent(agentCorrectionBean, agentCorrectionId, toMail);

					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_STATUS, new Object[] { agentCorrectionId });

				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;

	}
	
	
	
	
	
	

	@Override
	public AgentCorrectionResultBean approveLevel1(Integer agentCorrectionId, HttpServletRequest request) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean agentCorrectionBean = new AgentCorrectionBean();
		System.out.println("agentCorrectionId==>"+agentCorrectionId);
		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(
				AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String status = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { agentCorrectionId }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				// String tenantId = (String) request.getAttribute("tenantid");

				try {
					/*
					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/approveLevel2?id=" + agentCorrectionId;

					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/rejectLevel2?id=" + agentCorrectionId;
					*/
					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
					
					String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { agentCorrectionBean.getEmpid() }, String.class);

					String deptHeadId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					String deptHeadIEmail = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] { agentCorrectionBean.getDepartment() },
							String.class);

					String toMail = null;
					
					  //Code Added - Claim Approver Mapping 2 boolean
					  boolean flag2Level = false; 
					  List<Map<String, Object>> row =
							  jdbcTemplate.
					  queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
					  for (Map<String, Object> rows : row) {
					  
					  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(agentCorrectionBean.getApprovedBy().trim())){ flag2Level =true; } } 
					  System.out.println("Code Added - Claim Approver Mapping 2");	
					  
					  if(!(agentCorrectionBean.getAgentCrtapprovedBy2()==null || agentCorrectionBean.getAgentCrtapprovedBy2().isEmpty() || agentCorrectionBean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						  if(agentCorrectionBean.getAgentCrtapprovedBy2().contains(agentCorrectionBean.getApprovedBy().trim())) {
							  flag2Level =true;
						  }
					  }
					  
					  
					 //deptHeadIEmail.contains(agentCorrectionBean.getApprovedBy()) ||
					if (flag2Level)
					{
						int count = 0;

						if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Pending")) {
							
							count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { agentCorrectionId });
							count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { agentCorrectionId });
							count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS, new Object[] { agentCorrectionId });

							// count=
							// jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING,
							// new Object[] {agentCorrectionId});
							agentCorrectionResultBean = sendMailToAgentForApprove2Info(agentCorrectionBean, agentCorrectionId);

						} else {

							if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

								agentCorrectionResultBean.setErrorMessage("Already Approved");
							} else {

								agentCorrectionResultBean.setErrorMessage("Already Rejected");
							}

						}
					}
					else if(agentCorrectionBean.getApprovedBy().equals(""))
					{
						int count = 0;

						if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Pending")) {
							
							count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { agentCorrectionId });
							count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { agentCorrectionId });
							count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS, new Object[] { agentCorrectionId });

							// count=
							// jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING,
							// new Object[] {agentCorrectionId});
							agentCorrectionResultBean = sendMailToAgentForApprove2Info(agentCorrectionBean, agentCorrectionId);

						} else {

							if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

								agentCorrectionResultBean.setErrorMessage("Already Approved");
							} else {

								agentCorrectionResultBean.setErrorMessage("Already Rejected");
							}

						}
					}
					else
					{
					Email email = new Email();

					//toMail = deptHeadIEmail;
						
						//Approval from 1ST LEVEL:- Email to the 1st& 2nd level approver and the agent, mentioning approval pending from 2nd level approver, with email ID 
						  //Code Added - Claim Approver Mapping 5 
							boolean flag2Level2 = false; String dptHedMail2 = "";
						  List<Map<String, Object>> row2 = jdbcTemplate. queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'" , new Object[] { agentCorrectionBean.getDepartment() }); 
						  for (Map<String, Object> rows : row2) {						  
							  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(agentCorrectionBean.getApprovedBy().trim()))
							  { flag2Level2 =true; } 
							  if(dptHedMail2 == ""){ 
								  dptHedMail2 = (rows.get("l2Mailid").toString()).trim(); 
							  }else {
								  dptHedMail2 = dptHedMail2 + "," + (rows.get("l2Mailid").toString()).trim(); 
								  } 
						  } 
						  
						 // toMail = toMail + ","+dptHedMail2; 
						  toMail = dptHedMail2; 
						  
						  if(!(agentCorrectionBean.getAgentCrtapprovedBy2()==null || agentCorrectionBean.getAgentCrtapprovedBy2().isEmpty() || agentCorrectionBean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
							  toMail = agentCorrectionBean.getAgentCrtapprovedBy2();
						  }else {
							  toMail = dptHedMail2;
						  } 
						  toMail = agentCorrectionBean.getApprovedBy();
 						  
						  System.out.println("Claim Approver Mapping 5 toMail ==> "+toMail);
						  

					String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
					String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);
					String sFromAddress = "";
					String path = agentCorrectionBean.getFilePath();
					if (emailEmp == null || emailEmp == "") {

						sFromAddress = "support@paragondynamics.in";

					} else {
						sFromAddress = emailEmp;

					}

					// String sFromAddress = "appsupport@marsaocean.com";

					email.setFromEmailAddress(sFromAddress);

					// String[] toEmailIds = {toMail};
					String[] toEmailIds = null;
					String[] ccEmailAddress = null;
					String ccEmail = null;
					
					// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
					
					if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
						toMail = null;
						toMail = "appsupport@marsaocean.com";
						toEmailIds = toMail.split(",");
					} else {
						toEmailIds = toMail.split(",");
					}
					
					// END
					
					email.setToEmailAddress(toEmailIds);

					
					 	String bccMail = "support@paragondynamics.in";
					 	 String[] bccEmailAddress = bccMail.split(",");
					 	 email.setBccEmailAddress(bccEmailAddress);
					 

					email.setSubject(agentCorrectionBean.getAgentclaim()+" - Claims for Unbudgeted Cost - " + " " + agentName + " - Second Level");
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");
					
                    // ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
					
					if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
						ccEmail = "appsupport@marsaocean.com";
						ccEmailAddress = ccEmail.split(",");
						email.setCcEmailAddress(ccEmailAddress);
					}

					if (ccEmail != null && !ccEmail.equalsIgnoreCase("")) {
						sb.append("<div>CC : sgopes@gmail.com," + ccEmail + "</div><br><br>");
					} else {
						sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
					}
					
					// END

					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Claims for Unbudgeted Cost Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Department</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Currency</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</td>"
							+ "<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
							+ "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					sTrHtml = sTrHtml.concat(url);
					sTrHtml += "\">"
							+ approve
							+ "</a></button>&nbsp;&nbsp;&nbsp;"
							/*
							+ "<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					sTrHtml = sTrHtml.concat(url1);
					sTrHtml += "\">" + reject + "</a></button>"
							*/
							+ "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

					sTrHtml += "</tr> ";
					trTag = trTag + sTrHtml;

					sb.append(trTag);
					sb.append("</tbody>");
					sb.append("</table>");

					sb.append("</body>");

					sb.append("</table></body></html>");

					sb.append("<br>");
					sb.append("<div>Best Regards,</div>");
					String emp = agentName;
					sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

					email.setBodyHtml(sb.toString());
					
					System.out.println("approveLevel1"+"sFromAddress==>"+sFromAddress+" toMail==>"+toMail+" bccMail==>"+"bccMail");

					if (agentCorrectionBean.getFilePath() == null) {

						MailUtility.sendMail(email, "");
						// agentCorrectionResultBean = sendCCMail(agentCorrectionBean,agentCorrectionId,toMail,level);
						 agentCorrectionResultBean =sendMailToAgentForApprove1Info(agentCorrectionBean,agentCorrectionId,toMail);

					} else {

						MailUtility.sendMail(email, path);
						// agentCorrectionResultBean = sendCCMail(agentCorrectionBean,agentCorrectionId,toMail,level);
						 agentCorrectionResultBean = sendMailToAgentForApprove1Info(agentCorrectionBean,agentCorrectionId,toMail);

					}

					int count = 0;
					count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { agentCorrectionId });
					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { agentCorrectionId });

					agentCorrectionResultBean.setSuccess(true);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				
			
			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean rejectLevel1(Integer agentCorrectionId, HttpServletRequest request) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean agentCorrectionBean = new AgentCorrectionBean();

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(
				AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			if (agentCorrectionBean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_REJECT_STATUS, new Object[] { agentCorrectionId });

				int count1 = 0;
				count1 = jdbcTemplate.update(AgentCorrectionQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { agentCorrectionId });
				agentCorrectionResultBean = sendMailToAgentForReject1Info(agentCorrectionBean, agentCorrectionId);

				if (count > 0) {
					agentCorrectionResultBean.setSuccess(true);

				} else {
					agentCorrectionResultBean.setSuccess(false);
				}
			} else {

				if (agentCorrectionBean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean approveLevel2(Integer agentCorrectionId, HttpServletRequest request) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean agentCorrectionBean = new AgentCorrectionBean();

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(
				AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			int count = 0;

			if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS, new Object[] { agentCorrectionId });
				count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { agentCorrectionId });
				// count=
				// jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING,
				// new Object[] {agentCorrectionId});
				agentCorrectionResultBean = sendMailToAgentForApprove2Info(agentCorrectionBean, agentCorrectionId);

			} else {

				if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}

			if (count > 0) {
				agentCorrectionResultBean.setSuccess(true);

			} else {
				agentCorrectionResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean rejectLevel2(Integer agentCorrectionId, HttpServletRequest request) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean agentCorrectionBean = new AgentCorrectionBean();

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(
				AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			int count1 = 0;
			if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count1 = jdbcTemplate.update(AgentCorrectionQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { agentCorrectionId });
				agentCorrectionResultBean = sendMailToAgentForReject2Info(agentCorrectionBean, agentCorrectionId);

			} else {

				if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}

			if (count1 > 0) {
				agentCorrectionResultBean.setSuccess(true);

			} else {
				agentCorrectionResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean getApproverName(Integer agentCorrectionId) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		AgentCorrectionBean agentCorrectionBean = new AgentCorrectionBean();

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<>(
				AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String deptHeadId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

			String approverName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.APPROVER_NAME, new Object[] { deptHeadId }, String.class);

			agentCorrectionResultBean.setApproverName(approverName);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean insertFiles(Integer agentCorrectionId, String filepath) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		try {

			int count = 0;

			count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_FILE, new Object[] { filepath, agentCorrectionId });

			if (count > 0) {

				agentCorrectionResultBean.setFilePath(filepath);
				agentCorrectionResultBean.setSuccess(true);

			} else {
				agentCorrectionResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}
	
	
	@Override
	public AgentCorrectionResultBean getmax() {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		try {

			Integer agentCorrectionId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_LAST_ID, Integer.class);
			
			agentCorrectionResultBean.setAgentCorrectionId(agentCorrectionId);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}
	
	
	

	@Override
	public AgentCorrectionResultBean insertFilescorrection(String id, List<String>  filename, String path) {
		String errorMsg="";
		AgentCorrectionResultBean resultBean = new AgentCorrectionResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Integer agentCorrectionId=0;
		try {
			
//			 agentCorrectionId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_LAST_ID, Integer.class);
			 agentCorrectionId = Integer.parseInt(id);
			 
			 System.out.println("inside file upload agent " +agentCorrectionId + " file"+filename+"agentCorrectionId"+agentCorrectionId+1);
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			// ADDED BY SUNDAR FOR PREVIOUS DUPLICATION REMOVED
			
//			int duplicateCount = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DUPLICATE_FILE_COUNT, new Object[] { String.valueOf(agentCorrectionId + 1) },
//					Integer.class);
//			
//			if(duplicateCount > 0) {
//				
//				jdbcTemplate.update(AgentCorrectionQueryUtil.DELETE_DUPLICATE_FILES, String.valueOf(agentCorrectionId + 1));
//				deleteSavedFile(String.valueOf(agentCorrectionId + 1));
//				
//			}
			
			// END
			
			for(String listName : filename){
				
			 	jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_FILES, new Object[] { agentCorrectionId,listName, path});
			
		    }
			 	
			 	resultBean.setSuccess(true);
			 
		}catch (Exception se) {
			se.printStackTrace();
			errorMsg=se.getMessage();
			throw se;
		}finally{
			
			if(errorMsg!=null && !errorMsg.equalsIgnoreCase("")){
				jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_FILES_LEVEL_LOG_SAVE, new Object[] { agentCorrectionId,String.join(", ", filename), path,userDetails.getUserId(),errorMsg});
			}else{
				
				errorMsg="Success";
			}
						
		}
		
		return resultBean;
		
	}

	// ADDED BY SUNDAR FOR DELETE SERVER FILES

	public void deleteSavedFile(String disbursementNo) {
		try {
			String filepath = local + "/" + disbursementNo;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {
					} else {
						fileEntry.delete();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// END
	
	private AgentCorrectionResultBean sendCCMail(AgentCorrectionBean agentCorrectionBean, Integer agentCorrectionId, String toMailId, String level) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

			String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { agentCorrectionBean.getEmpid() }, String.class);

			String toMail = null;
			Email email = new Email();

 			if (agentCorrectionBean.getLevel2Approval() != null && agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {
				toMail = "sgopes@gmail.com";

			} else {
				toMail = "sgopes@gmail.com";

			}

			// toMail = "jebajim1992@gmail.com";

			String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
			String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);

			String path = agentCorrectionBean.getFilePath();

			// String sFromAddress = emailEmp;
			String sFromAddress = "";
			if (emailEmp == null || emailEmp == "") {

				sFromAddress = "support@paragondynamics.in";

			} else {
				sFromAddress = emailEmp;

			}

			// String sFromAddress = "appsupport@marsaocean.com";

			email.setFromEmailAddress(sFromAddress);
			// String[] toEmailIds = {toMail};
			String[] toEmailIds = null;
			String[] ccEmailAddress = null;
			String ccEmail = null;
			
			// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
			
			if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
				toMail = null;
				toMail = "appsupport@marsaocean.com";
				toEmailIds = toMail.split(",");
			} else {
				toEmailIds = toMail.split(",");
			}
			
			// END
			
			email.setToEmailAddress(toEmailIds);

			/*
			 * String[] bccEmailAddress = sPayerMailId.split(",");
			 * email.setBccEmailAddress(bccEmailAddress);
			 */

			email.setSubject(agentCorrectionBean.getAgentclaim()+" - Claims for Unbudgeted Cost - " + " " + agentName + level);
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			sb.append("<div>From : " + sFromAddress + "</div><br>");

			sb.append("<div>To : " + toMailId + "</div><br>");
			
			// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
			
			if (agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
				ccEmail = "appsupport@marsaocean.com";
				ccEmailAddress = ccEmail.split(",");
				email.setCcEmailAddress(ccEmailAddress);
			}

			if (ccEmail != null && !ccEmail.equalsIgnoreCase("")) {
				sb.append("<div>CC : sgopes@gmail.com," + ccEmail + "</div><br><br>");
			} else {
				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
			}
			
			// END

			sb.append("<div>Hi,</div><br>");

			sb.append("<div style=\"width:100%\">Claims for Unbudgeted Cost Details for your Approval" + "</b></div><br><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" +  "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Department</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Currency</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"

					+ "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = agentName;
			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());

			String filePathhh = agentCorrectionBean.getFilePath();
			if (filePathhh == "" || agentCorrectionBean.getFilePath() == null) {

						MailUtility.sendMail(email, "");

			} else {

					MailUtility.sendMail(email, path);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	private AgentCorrectionResultBean sendMailForAgent(AgentCorrectionBean agentCorrectionBean, Integer agentCorrectionId, String toMailId) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

			String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] {agentCorrectionBean.getEmpid() }, String.class);

			String toMail = null;
			Email email = new Email();

			String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
			String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);


			String path = agentCorrectionBean.getFilePath();

			String sFromAddress = "";
			if (emailEmp == null || emailEmp == "") {

				sFromAddress = "support@paragondynamics.in";
				toMail = "support@paragondynamics.in";

			} else {
				sFromAddress = emailEmp;
				toMail = emailEmp;

			}
			

			email.setFromEmailAddress(sFromAddress);

			String[] toEmailIds = { toMail };
			email.setToEmailAddress(toEmailIds);

			email.setSubject(agentCorrectionBean.getAgentclaim()+" - Claims for Unbudgeted Cost - " + " " + agentName);
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			sb.append("<div>From : " + sFromAddress + "</div><br>");

			sb.append("<div>To : " + toMail + "</div><br>");

			sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

			sb.append("<div>Hi,</div><br>");

			sb.append("<div style=\"width:100%\">Claim Request Raised Successfully!" + "</b></div><br><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested by</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Department</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Voyage</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Currency</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\"> </th>"

					+ "</tr></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = "Marsa Ocean";
			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());

			String filePathhh = agentCorrectionBean.getFilePath();
			if (agentCorrectionBean.getFilePath() != null) {

				MailUtility.sendMail(email, path);

			} else {
				MailUtility.sendMail(email, "");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	private AgentCorrectionResultBean sendMailToAgentForApprove1Info(AgentCorrectionBean agentCorrectionBean, Integer agentCorrectionId, String toMailId) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

			String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
			String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);

			String toMail = null;
			Email email = new Email();

			String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean.getEmpid() }, String.class);

			String path = agentCorrectionBean.getFilePath();

			String sFromAddress = "";
			if (emailEmp == null || emailEmp == "") {

				sFromAddress = "support@paragondynamics.in";
				toMail = "support@paragondynamics.in";

			} else {
				sFromAddress = emailEmp;
				toMail = emailEmp;

			}
			// toMail = "jebajim1992@gmail.com";
			// toMail = "sgopes@gmail.com";

			email.setFromEmailAddress(sFromAddress);

			String[] toEmailIds = { toMail };
			email.setToEmailAddress(toEmailIds);
			
			// ADDED BY SUNDAR FOR EMAIL (Email ID - Unbudgeted Claim)

			String approvedAgent = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.FIRST_LEVEL_APPROVER_MAIL_ID, new Object[] { agentCorrectionBean.getAgentclaim() }, String.class);
			toMail = toMail + "," + approvedAgent;
			System.out.println("First Level Approver Id's : " + toMail);

			// END

			/*
			 * String[] bccEmailAddress = sPayerMailId.split(",");
			 * email.setBccEmailAddress(bccEmailAddress);
			 */

			email.setSubject(agentCorrectionBean.getAgentclaim()+" - Claims for Unbudgeted Cost - " + " " + agentName + " - First Level Approved");
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			sb.append("<div>From : " + sFromAddress + "</div><br>");

			sb.append("<div>To : " + toMail + "</div><br>");

			sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

			sb.append("<div>Hi,</div><br>");

			sb.append("<div style=\"width:100%\">Your claim request is approved" + "</b></div><br><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested By</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Department</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Voyage</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Currency</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\"> </th>"

					+ "</tr></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = "Marsa Ocean";
			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());

			String filePathhh = agentCorrectionBean.getFilePath();
			if (filePathhh == "" || agentCorrectionBean.getFilePath() == null) {

				MailUtility.sendMail(email, "");

			} else {

				MailUtility.sendMail(email, path);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	private AgentCorrectionResultBean sendMailToAgentForApprove2Info(AgentCorrectionBean agentCorrectionBean, Integer agentCorrectionId) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

			String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
			String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);

			String toMail = null;
			Email email = new Email();

			String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean.getEmpid() }, String.class);

			String path = agentCorrectionBean.getFilePath();

			String sFromAddress = "";
			if (emailEmp == null || emailEmp == "") {

				sFromAddress = "support@paragondynamics.in";
				toMail = "support@paragondynamics.in";

			} else {
				sFromAddress = emailEmp;
				toMail = emailEmp;

			}
			
			// ADDED BY SUNDAR FOR EMAIL (Email ID - Unbudgeted Claim)
			
			String claimAgent = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.CLAIMED_AGENT_MAIL_ID, new Object[] { agentCorrectionBean.getAgentclaim() }, String.class);
 			toMail = toMail + ",appsupport@marsaocean.com," + claimAgent;
 			System.out.println("Second Level Approver Id's : " + toMail);
			
			// END 

			email.setFromEmailAddress(sFromAddress);
			String[] toEmailIds = toMail.split(",");
			email.setToEmailAddress(toEmailIds);

			/*
			 * String[] bccEmailAddress = sPayerMailId.split(",");
			 * email.setBccEmailAddress(bccEmailAddress);
			 */

			email.setSubject(agentCorrectionBean.getAgentclaim()+" - Claims for Unbudgeted Cost - " + " " + agentName + " - Second Level Approved");
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			sb.append("<div>From : " + sFromAddress + "</div><br>");

			sb.append("<div>To : " + toMail + "</div><br>");

			sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

			sb.append("<div>Hi,</div><br>");

			sb.append("<div style=\"width:100%\">Your claim request is approved" + "</b></div><br><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested By</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Department</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Voyage</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Currency</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\"> </th>"

					+ "</tr></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = "Marsa Ocean";
			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());

			String filePathhh = agentCorrectionBean.getFilePath();
			
			System.out.println("sFromAddress==>"+sFromAddress+" toMail==>"+toMail+" bccMail==>");
			
			if (filePathhh == "" || agentCorrectionBean.getFilePath() == null) {

				MailUtility.sendMail(email, "");

			} else {

				MailUtility.sendMail(email, path);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	private AgentCorrectionResultBean sendMailToAgentForReject1Info(AgentCorrectionBean agentCorrectionBean, Integer agentCorrectionId) {
		AgentCorrectionBean agentCorrectionBean2 = new AgentCorrectionBean();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

			String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
			String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);

			String toMail = null;
			String ccMail = agentCorrectionBean.getApprovedBy(); 
			String bccMail  = "support@paragondynamics.in";
			
			Email email = new Email();
			
			//Rejection from 1ST LEVEL:- Email to the 1st level approver and the agent, mentioning the reason for rejection
			agentCorrectionBean2 = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() },
					new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			//Email to the 1st& 2nd level approver and the agent, mentioning the reason for rejection 

			String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean2.getEmpid() }, String.class);

			//String path = agentCorrectionBean.getFilePath();

			String sFromAddress = "";
			if (emailEmp == null || emailEmp == "") {

				sFromAddress = "support@paragondynamics.in";
				toMail = "support@paragondynamics.in";

			} else {
				sFromAddress = agentCorrectionBean2.getApprovedBy();
				toMail = emailEmp;

			}
			
			
			toMail = toMail+","+agentCorrectionBean2.getApprovedBy() + "," + agentCorrectionBean2.getCreatedByMail();
			
			
			
			
			System.out.println(toMail);
			

			email.setFromEmailAddress(sFromAddress);

			//String[] toEmailIds = { toMail };
			String[] toEmailIds = toMail.split(",");
			String[] ccEmailids = ccMail.split(",");
			String[] bccEmailids = bccMail.split(",");
			
			email.setToEmailAddress(toEmailIds);
			email.setCcEmailAddress(ccEmailids);
			 email.setBccEmailAddress(bccEmailids);
			

			email.setSubject(agentCorrectionBean.getAgentclaim() + " - Claims for Unbudgeted Cost - " + " " + agentName + " - First Level Rejected");
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			sb.append("<div>From : " + sFromAddress + "</div><br>");

			sb.append("<div>To : " + toMail + "</div><br>");

			sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

			sb.append("<div>Hi,</div><br>");

			sb.append("<div style=\"width:100%\">Your claim request is rejected" + "</b></div><br><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested By</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Department</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Voyage</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Currency</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</th>" 
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Reason for Rejection</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\"> </th>"

					+ "</tr></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean2.getApprovedRemarks() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = "Marsa Ocean";
			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());

			String filePathhh = agentCorrectionBean.getFilePath();
			
			System.out.println("  sendMailToAgentForReject1Info  "+"sFromAddress==>"+sFromAddress+" toMail==>"+toMail+" bccMail==>"+"bccMail");
			
			if (filePathhh == "" || agentCorrectionBean.getFilePath() == null) {

				MailUtility.sendMail(email, "");

			} else {

				MailUtility.sendMail(email, "");//MailUtility.sendMail(email, path);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	private AgentCorrectionResultBean sendMailToAgentForReject2Info(AgentCorrectionBean agentCorrectionBean, Integer agentCorrectionId) {
		
		AgentCorrectionBean agentCorrectionBean2 = new AgentCorrectionBean();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

			String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { agentCorrectionBean.getEmpid() }, String.class);

			String toMail = null;
			Email email = new Email();

			String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
			String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);

			String path = agentCorrectionBean.getFilePath();

			String sFromAddress = "";
			if (emailEmp == null || emailEmp == "") {

				sFromAddress = "support@paragondynamics.in";
				toMail = "support@paragondynamics.in";

			} else {
				sFromAddress = emailEmp;
				toMail = emailEmp;

			}
			// String sFromAddress = "appsupport@marsaocean.com";

			// toMail = "jebajim1992@gmail.com";
			// toMail = "sgopes@gmail.com";
			
			String claimAgent = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.CLAIMED_AGENT_MAIL_ID, new Object[] { agentCorrectionBean.getAgentclaim() }, String.class);
			
			agentCorrectionBean2 = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() },
					new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			//Email to the 1st& 2nd level approver and the agent, mentioning the reason for rejection
			String approvedBy2 = agentCorrectionBean2.getApprovedBy2();
			if(approvedBy2 == "" || agentCorrectionBean.getApprovedBy2() == null) {
				toMail = toMail+","+agentCorrectionBean2.getApprovedBy()+","+claimAgent+",appsupport@marsaocean.com";	
			} else {
				toMail = toMail+","+agentCorrectionBean2.getApprovedBy()+","+agentCorrectionBean2.getApprovedBy2()+","+claimAgent+",appsupport@marsaocean.com";
			}
						

			email.setFromEmailAddress(sFromAddress);
			//String[] toEmailIds = { toMail };			
			String[] toEmailIds = toMail.split(",");			
			
			email.setToEmailAddress(toEmailIds);

			/*
			 * String[] bccEmailAddress = sPayerMailId.split(",");
			 * email.setBccEmailAddress(bccEmailAddress);
			 */

			email.setSubject(agentCorrectionBean.getAgentclaim()+" - Claims for Unbudgeted Cost - " + " " + agentName + " - Second Level Rejected");
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");

			sb.append("<div>From : " + sFromAddress + "</div><br>");

			sb.append("<div>To : " + toMail + "</div><br>");

			sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

			sb.append("<div>Hi,</div><br>");

			sb.append("<div style=\"width:100%\">Your claim request is rejected" + "</b></div><br><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested By</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Department</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Voyage</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Currency</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</th>" 
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Reason for Rejection</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\"> </th>"

					+ "</tr></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean2.getAppr2remarks() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = "Marsa Ocean";
			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());

			String filePathhh = agentCorrectionBean.getFilePath();
			
			System.out.println("sendMailToAgentForReject2Info  "+"sFromAddress==>"+sFromAddress+" toMail==>"+toMail+" bccMail==>");
			if (filePathhh == "" || agentCorrectionBean.getFilePath() == null) {

				MailUtility.sendMail(email, "");

			} else {

				MailUtility.sendMail(email, path);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean updateAC(AgentCorrectionBean agentCorrectionBean) {
		
		AgentCorrectionResultBean ResultBean = new AgentCorrectionResultBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String approvedBy ="", approvedById = "";

			Date currentDate = new Date();
			String approverName = "";
			approverName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_EMP_BY_ID, new Object[] { agentCorrectionBean.getAgentCorrectionId() }, String.class);
			
			try
			{
			if(!agentCorrectionBean.getApprovedBy().equals(null) && !agentCorrectionBean.getApprovedBy().equals("") )
			{
				approvedBy =  jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_APPROVED_BY_ID,new Object[] {agentCorrectionBean.getApprovedBy()} ,String.class);
				
				approvedById =  jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_APPROVED_BY_EMP_ID,new Object[] {agentCorrectionBean.getApprovedBy()} ,String.class);
			}
			}
			catch(EmptyResultDataAccessException e)
			{
				
			}

			if(approvedBy.equals(null) || approvedBy.equals(""))
			{
				approvedBy = agentCorrectionBean.getApprovedBy();
			}
			
			//upload check 
			boolean uploadCheck=false;
			Integer uploadCheckcnt=0;
			
			
			uploadCheckcnt = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.FILE_CHECK_AGENT, new Object[] { agentCorrectionBean.getAgentCorrectionId() }, Integer.class);
			
			if(uploadCheckcnt>0){
				
				uploadCheck=true;
			}
			
			if(uploadCheck){
				
				if (approverName.equalsIgnoreCase(approvedById)) {

					jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_AGENT_CORRECTION,
							new Object[] { agentCorrectionBean.getDepartment(), agentCorrectionBean.getCurrencyCode(), agentCorrectionBean.getApprovedBy(),
									agentCorrectionBean.getEmpnamesh(), agentCorrectionBean.getClaimReason(), agentCorrectionBean.getNatureOfExpenses(),
									agentCorrectionBean.getExchangeRate(), agentCorrectionBean.getTcAmount(), agentCorrectionBean.getBcAmount(), userDetails.getUserId(),
									agentCorrectionBean.getVesselCode(), agentCorrectionBean.getVoyageCode(), agentCorrectionBean.getApproveStatus(),
									agentCorrectionBean.getVendorCode(), agentCorrectionBean.getCompanyCode(), agentCorrectionBean.getInvoiceNumber(), null, agentCorrectionBean.getInvoiceDate(),
									agentCorrectionBean.getAgentCorrectionId() });
					System.out.println("Closed");

				} else {

					jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_AGENT_CORRECTION,
							new Object[] { agentCorrectionBean.getDepartment(), agentCorrectionBean.getCurrencyCode(), agentCorrectionBean.getApprovedBy(),
									agentCorrectionBean.getEmpnamesh(), agentCorrectionBean.getClaimReason(), agentCorrectionBean.getNatureOfExpenses(),
									agentCorrectionBean.getExchangeRate(), agentCorrectionBean.getTcAmount(), agentCorrectionBean.getBcAmount(), userDetails.getUserId(),
									agentCorrectionBean.getVesselCode(), agentCorrectionBean.getVoyageCode(), agentCorrectionBean.getApproveStatus(),
									agentCorrectionBean.getVendorCode(), agentCorrectionBean.getCompanyCode(), agentCorrectionBean.getInvoiceNumber(), currentDate, agentCorrectionBean.getInvoiceDate(),
									agentCorrectionBean.getAgentCorrectionId() });
					System.out.println("First Level Redirected..");

				}
		
			ResultBean.setSuccess(true);
			ResultBean.setMessage("Claim Updated successfully!");
			
			}else{
				
				ResultBean.setSuccess(false);
				ResultBean.setMessage("Attachment is missing! Can't save the record");
			}
		} catch (Exception e) {
			e.printStackTrace();
			ResultBean.setSuccess(false);
		}

		return ResultBean;

	}

	@Override
	public AgentCorrectionResultBean rejectLevelManual(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		
		String remark1=agentCorrectionBean.getAppr1remarks();
		//String remark2=agentCorrectionBean.getAppr2remarks();
		String costTo=agentCorrectionBean.getCostto();

		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String approvedRemarks = agentCorrectionBean.getApprovedRemarks();

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() },
				new BeanPropertyRowMapper<>(AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {

			if (agentCorrectionBean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;
				int counted = 0;

				count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_REJECT_STATUS, new Object[] { agentCorrectionBean.getAgentCorrectionId() });
				counted = jdbcTemplate.update(AgentCorrectionQueryUtil.save_approved_status_level1, new Object[] { userDetails.getUserId(),agentCorrectionBean.getAgentCorrectionId()});//approvedRemarks,

				int count1 = 0;
				count1 = jdbcTemplate.update(AgentCorrectionQueryUtil.REJECT_STATUS_LEVEL1_NEW, new Object[] { remark1,costTo,agentCorrectionBean.getAgentCorrectionId() });
				agentCorrectionResultBean = sendMailToAgentForReject1Info(agentCorrectionBean, agentCorrectionBean.getAgentCorrectionId());

				if (count > 0) {
					agentCorrectionResultBean.setSuccess(true);

				} else {
					agentCorrectionResultBean.setSuccess(false);
				}
			} else {

				if (agentCorrectionBean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean approveLevelManual(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String approvedRemarks = agentCorrectionBean.getApprovedRemarks();
		String upload_L1 = agentCorrectionBean.getAttachmentL1();

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();

		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";
		
		

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() },
				new BeanPropertyRowMapper<>(AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {
			
			
			//First level upload check 
			boolean uploadCheck=false;
			Integer uploadCheckcnt=0;
			
			uploadCheckcnt = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.FILE_CHECK_LEVEL_1, new Object[] { agentCorrectionBean.getAgentCorrectionId() }, Integer.class);
			
			if(uploadCheckcnt>0){
				
				uploadCheck=true;
			}else if(upload_L1.equalsIgnoreCase("Y")){
				
				uploadCheck=true;
			}
			
			
			//if(uploadCheck){

			String status = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { agentCorrectionBean.getAgentCorrectionId() }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				// String tenantId = (String) request.getAttribute("tenantid");

				try {
					
					
					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/transaction/approvals/agentCorrection/approveclaim/" + agentCorrectionBean.getAgentCorrectionId();
					
					/*
					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/approveLevel2?id="
							+ agentCorrectionBean.getAgentCorrectionId();

					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/agent/rejectLevel2?id="
							+ agentCorrectionBean.getAgentCorrectionId();
					*/

					String deptName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_NAME, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					String agentName = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.AGENT_NAME, new Object[] { agentCorrectionBean.getEmpid() }, String.class);

					String deptHeadId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD, new Object[] { agentCorrectionBean.getDepartment() }, String.class);

					String deptHeadIEmail = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] { agentCorrectionBean.getDepartment() },
							String.class);

					String toMail = null;
					Email email = new Email();
					String[] ccEmailAddress = null;
					String ccEmail = null;
					
					
					
					//Approval from 1ST LEVEL:- Email to the 1st& 2nd level approver and the agent, mentioning approval pending from 2nd level approver, with email ID
					//Code Added - Claim Approver Mapping 3 
					boolean
					  flag2Level = false; String dptHedMail = "";
					  List<Map<String, Object>> row = jdbcTemplate.
					  queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2'  and status = 'Y' and isActive = 'Y'"
					  , new Object[] { agentCorrectionBean.getDepartment() });
					  for (Map<String, Object> rows : row) {					  
						  if((rows.get("l2Mailid").toString()).trim().equalsIgnoreCase(agentCorrectionBean.getApprovedBy().trim())){ flag2Level =true; } 
						  if(dptHedMail == "") { dptHedMail = (rows.get("l2Mailid").toString()).trim();}
						  else { dptHedMail = dptHedMail + "," +  (rows.get("l2Mailid").toString()).trim(); } 
					  }
					  //deptHeadIEmail = deptHeadIEmail + "," + dptHedMail;					  
					  
					  //toMail = deptHeadIEmail;
					  //toMail = dptHedMail;					  
					  if(!(agentCorrectionBean.getAgentCrtapprovedBy2()==null || agentCorrectionBean.getAgentCrtapprovedBy2().isEmpty() || agentCorrectionBean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
						  toMail = agentCorrectionBean.getAgentCrtapprovedBy2();
					  }else {
						  toMail = dptHedMail;
					  }	 
					  toMail = agentCorrectionBean.getApprovedBy();
					  
					  System.out.
					  println("Claim Approver Mapping 3 "+toMail);
					  

					String emailEmp = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.email, new Object[] { agentCorrectionBean.getEmpid() }, String.class);
					String agentNamev = jdbcTemplate.queryForObject("select vendor_name from vendor_master where vendor_code =?", new Object[] {  agentCorrectionBean.getAgent() }, String.class);
					String sFromAddress = "";
					String path = agentCorrectionBean.getFilePath();

					/*List<Map<String, Object>> rows = jdbcTemplate.queryForList(AgentCorrectionQueryUtil.FILE_List_Mail, agentCorrectionBean.getAgentCorrectionId());

					for (Map<String, Object> row : rows) {
						path.add(row.get("filepath").toString());
					}
*/
					if (emailEmp == null || emailEmp == "") {

						sFromAddress = "support@paragondynamics.in";

					} else {
						sFromAddress = emailEmp;

					}

					// String sFromAddress = "appsupport@marsaocean.com";

					email.setFromEmailAddress(sFromAddress);

					// String[] toEmailIds = {toMail};
					String[] toEmailIds = null;
					
					// ADDED BY SUNDAR FOR MAIL SENT DURING KARTHIK'S APPROVAL (MARSALINER - Unbudgeted expense approvals)
					
					 
						toEmailIds = toMail.split(",");
					 
					
					// END
					email.setToEmailAddress(toEmailIds);

					/*
					 * String[] bccEmailAddress = sPayerMailId.split(",");
					 * email.setBccEmailAddress(bccEmailAddress);
					 */
					
					 			String bccMail = "support@paragondynamics.in";
					 			 String[] bccEmailAddress = bccMail.split(",");
					  email.setBccEmailAddress(bccEmailAddress);

					email.setSubject(agentCorrectionBean.getAgentclaim()+" - Claims for Unbudgeted Cost - " + " " + agentName + " - Second Level");
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");
					
					// ADDED BY SUNDAR FOR CC EMAIL-ID AS PER KARTHIK'S ADVISE
					
					if(agentCorrectionBean.getApprovedBy().equalsIgnoreCase("appsupport@marsaocean.com")) {
						ccEmail = "appsupport@marsaocean.com";
						ccEmailAddress = ccEmail.split(",");
						email.setCcEmailAddress(ccEmailAddress);
					}
					
					if(ccEmail!=null && !ccEmail.equalsIgnoreCase("")) {
						sb.append("<div>CC : sgopes@gmail.com," + ccEmail + "</div><br><br>");
					}else {
						sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
					}
					
					// END

					sb.append("<div>Hi,</div><br>");
					
					sb.append("<div style=\"width:100%\">Claims for Unbudgeted Cost Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							//+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim No.</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent Claim</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Agent</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Department</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Claim Reason</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Nature of Expenses</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Currency</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Exchange Rate</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">TC Amount</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">BC Amount</td>"
							+ "<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
							+ "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getAgentclaim() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentNamev + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + deptName + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVesselName() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getVoyageName() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getClaimReason() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getNatureOfExpenses() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getCurrencyCode() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getExchangeRate() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getTcAmount() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentCorrectionBean.getBcAmount() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					sTrHtml = sTrHtml.concat(url);
					sTrHtml += "\">"
							+ approve
							+ "</a></button>&nbsp;&nbsp;&nbsp;"
							/*+ ""
							+ "<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					sTrHtml = sTrHtml.concat(url1);
					sTrHtml += "\">" + reject + "</a></button>"
							+ ""*/
							+ "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"></td>";

					sTrHtml += "</tr> ";
					trTag = trTag + sTrHtml;

					sb.append(trTag);
					sb.append("</tbody>");
					sb.append("</table>");

					sb.append("</body>");

					sb.append("</table></body></html>");

					sb.append("<br>");
					sb.append("<div>Best Regards,</div>");
					String emp = agentName;
					sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

					email.setBodyHtml(sb.toString());
					
					System.out.println("approveLevelManual  "+"sFromAddress==>"+sFromAddress+" toMail==>"+toMail+" bccMail==>"+"bccMail");
					try {
						if (path == "" || agentCorrectionBean.getFilePath() != null) {

							MailUtility.sendMail(email, path);
							 // agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionBean.getAgentCorrectionId(),toMail,level);
							  agentCorrectionResultBean = sendMailToAgentForApprove1Info(agentCorrectionBean, agentCorrectionBean.getAgentCorrectionId(),toMail);

						} else {

							MailUtility.sendMail(email, "");
							 	//agentCorrectionResultBean = sendCCMail(agentCorrectionBean, agentCorrectionBean.getAgentCorrectionId(),toMail,level);
							  agentCorrectionResultBean = sendMailToAgentForApprove1Info(agentCorrectionBean, agentCorrectionBean.getAgentCorrectionId(),toMail);

						}
					} catch (Exception e) {

					}
					int count = 0;
					int counted = 0;
					count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { agentCorrectionBean.getAgentCorrectionId() });
					count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { agentCorrectionBean.getAgentCorrectionId() });
					counted = jdbcTemplate.update(AgentCorrectionQueryUtil.save_approved_status_level1_new, new Object[] { userDetails.getUserId(),upload_L1,agentCorrectionBean.getAgentCorrectionId()});//approvedRemarks,
					agentCorrectionResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}
//		}
//		else{
//			
//			agentCorrectionResultBean.setSuccess(false);
//			agentCorrectionResultBean.setErrorMessage("Attachment is missing! Can't Approve the record");
//		}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}
	
	public String getDraftInvoiceNo(String Location) throws CustomException, ParseException {
		String invoiceNo = "";
		String sLocnName = Location.substring(0, 2);
		String  sPINLocnLike = "",sPINLocn="",sPINstartingNo="";
		try {
		if (!sLocnName.equalsIgnoreCase("DU")) {
				sPINstartingNo = sLocnName+"DPI00001";
				sPINLocn = sLocnName+"DPI";
				sPINLocnLike = sLocnName+"DPI%";
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_OTHERS,	new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike }, String.class);
		} else {
			sPINstartingNo = "DPI00001";
			sPINLocn = "DPI";
			sPINLocnLike = "DPI%";
			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_new, new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike },
					String.class);
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return invoiceNo;
	}
	
 
	@SuppressWarnings("deprecation")
	@Override
	public AgentCorrectionResultBean approveLevel2(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String approvedRemarks = agentCorrectionBean.getApprovedRemarksec();
		String upload_L1 = agentCorrectionBean.getAttachmentL1();
		int documentCount = 0;
	    String purchaseDraftNoForQuoationInsert = "";
		String invoiceNos = "";
		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		String accountHeadCode = agentCorrectionBean.getAccountHeadCode();
		String subAccountCode = agentCorrectionBean.getSubAccountCode();
		String approveDate = agentCorrectionBean.getApproveDate();
		String app2Remarks = agentCorrectionBean.getAppr2remarks();
		String vesselCode=agentCorrectionBean.getVesselCode1();
	     String voyageCode=agentCorrectionBean.getVoyageCode1();
	     String vendorCode =agentCorrectionBean.getVendorCode();
	     
		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() },
				new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
		
		if(!"".equalsIgnoreCase(agentCorrectionBean.getVendorCode()) && agentCorrectionBean.getVendorCode() != null)
			vendorCode = agentCorrectionBean.getVendorCode();

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());
		int i = 1;
		try {

			int count = 0;
			int counted = 0;

			if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS, new Object[] { agentCorrectionBean.getAgentCorrectionId() });
				count = jdbcTemplate.update(AgentCorrectionQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { agentCorrectionBean.getAgentCorrectionId() });
				counted = jdbcTemplate.update(AgentCorrectionQueryUtil.save_approved_status_level2_new, new Object[] { userDetails.getUserId(),upload_L1,agentCorrectionBean.getAgentCorrectionId()});//approvedRemarks,
				
				/*if (agentCorrectionBean.getAgent().equals("V00900") || agentCorrectionBean.getAgent().equals("V00936")) {
					counted = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_VESSEL_VOY_VEN, new Object[] { vesselCode,voyageCode,vendorCode, agentCorrectionBean.getAgentCorrectionId()});
				}else{*/
					counted = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_VESSEL_VOY, new Object[] { vesselCode,voyageCode,agentCorrectionBean.getAgentCorrectionId()});
				//}
				agentCorrectionResultBean = sendMailToAgentForApprove2Info(agentCorrectionBean, agentCorrectionBean.getAgentCorrectionId());

			} else {

				if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}
			
			System.out.println((agentCorrectionBean.getAccountHeadCode() != null && !"".equalsIgnoreCase(agentCorrectionBean.getAccountHeadCode()) )  + "---or--- "+ (!"".equalsIgnoreCase(accountHeadCode) && accountHeadCode != null ) );
			
			if ( (!"".equalsIgnoreCase(accountHeadCode) && accountHeadCode != null ) ) {
			//String purchaseDraftNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER, String.class);
				String Company="";
				if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(agentCorrectionBean.getCompanyCode()))) {
					Company=agentCorrectionBean.getCompanyCode();
				}else {
					Company="C0001";
				}
			String location = objPurchaseInvoiceDAO.getLocationForCompany(Company);
			String purchaseDraftNo = getDraftInvoiceNo(location);
			if (invoiceNos != "") {
				invoiceNos = invoiceNos + ',' + purchaseDraftNo;
			} else {
				invoiceNos = purchaseDraftNo;
			}
			if (agentCorrectionBean.getAccountHeadCode() == null || agentCorrectionBean.getAccountHeadCode() == "") {
				agentCorrectionBean.setAccountHeadCode(accountHeadCode);
			}else {
				agentCorrectionBean.setAccountHeadCode(agentCorrectionBean.getAccountHeadCode());
			}
			if (agentCorrectionBean.getSubAccountCode() == null || agentCorrectionBean.getSubAccountCode() == "") {
				agentCorrectionBean.setSubAccountCode(subAccountCode);
			}else {
				agentCorrectionBean.setSubAccountCode(agentCorrectionBean.getSubAccountCode());
			}
			if (agentCorrectionBean.getApproveDate() == null || agentCorrectionBean.getApproveDate() == "") {
				agentCorrectionBean.setApproveDate(approveDate);
			}else {
				agentCorrectionBean.setApproveDate(agentCorrectionBean.getApproveDate());
			}
			if (agentCorrectionBean.getAppr2remarks() == null || agentCorrectionBean.getAppr2remarks() == "") {
				agentCorrectionBean.setAppr2remarks(app2Remarks);
			}else {
				agentCorrectionBean.setAppr2remarks(agentCorrectionBean.getAppr2remarks());
			}
			String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(agentCorrectionBean.getCompanyCode(), purchaseDraftNo);
			
			String vendorAcct = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_VendorAcct_NUMBER,new Object[] { agentCorrectionBean.getAgent() }, String.class);
			
			if (i == 1) {
				
				int creditPeriod = 0;
				creditPeriod = jdbcTemplate.queryForInt(MDAAccountingUtil.getCreditTerms,  vendorAcct);
				String query = "select to_char(to_date('" + agentCorrectionBean.getApproveDate() + "'," + "'dd/mm/yyyy')+" + creditPeriod + ",'dd/mm/yyyy') as dates ";
				String DueDate = jdbcTemplate.queryForObject(query, String.class);
				
					int iTemp = jdbcTemplate.update(MDAAccountingUtil.INSERT_PURCHASE_INVOICE_HDR_TEMP2,
							new Object[] { purchaseDraftNo, agentCorrectionBean.getApproveDate(), DueDate, vendorAcct,
									agentCorrectionBean.getCurrencyCode(), agentCorrectionBean.getExchangeRate(),
									agentCorrectionBean.getAppr2remarks() + "-" + agentCorrectionBean.getAgentclaim(),
									agentCorrectionBean.getTcAmount(), agentCorrectionBean.getBcAmount(),
									agentCorrectionBean.getAgentclaim(),
									String.valueOf(agentCorrectionBean.getAgentCorrectionId()), Company.trim(),
									agentCorrectionBean.getSubAccountCode(), AccountsConstants.TRADE_CREDITORS_AH,
									AccountsConstants.TRADE_CREDITORS_SG, sRefNo, userDetails.getUserId(),
									agentCorrectionBean.getApproveDate(), (Company.trim().equalsIgnoreCase("C0028")) ? true : false });

			}
			
			double exgRate = agentCorrectionBean.getExchangeRate();
			if(Math.abs(agentCorrectionBean.getBcAmount()) > 0){
				exgRate = agentCorrectionBean.getTcAmount() / agentCorrectionBean.getBcAmount();
			}
			
			String dtlCurrency = agentCorrectionBean.getCurrencyCode();
			double dtlExchangeRate = exgRate;
			double dtlTcAmount = agentCorrectionBean.getTcAmount();
 
			if(!CommonUtil.returnEmptyForNull(agentCorrectionBean.getSubAccountCode()).equals("")) {
				dtlCurrency = objPurchaseInvoiceDAO.getSupplierCur(agentCorrectionBean.getSubAccountCode()).get(0).getCurrency(); 
				
				String currrentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
				dtlExchangeRate = objCommonUtilityDAO.getDatebasedExchangeRate(dtlCurrency, currrentDate);
				
				dtlTcAmount = agentCorrectionBean.getBcAmount() * dtlExchangeRate;
			}	
			
			String sectorId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_VOYAGE_SECTOR, new Object[] { agentCorrectionBean.getVoyageCode() }, String.class);
			
			int iTemp = jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_PURCHASE_INVOICE_DTL_TEMP, new Object[] { purchaseDraftNo, agentCorrectionBean.getAccountHeadCode(), agentCorrectionBean.getAppr2remarks()+"-"+agentCorrectionBean.getAgentclaim(),
					dtlCurrency, dtlExchangeRate, dtlTcAmount, agentCorrectionBean.getBcAmount(),vesselCode,voyageCode,
					agentCorrectionBean.getAccountHeadCode().substring(0, 4), i,agentCorrectionBean.getSubAccountCode(),agentCorrectionBean.getPortCode(), Company.trim(), sRefNo });
			
			jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_SECTOR_PIN_DETAIL, new Object[] { sectorId, purchaseDraftNo, i });

			System.out.println("MSA PIN APPROVE +"+purchaseDraftNo+"agent correction ID"+ agentCorrectionBean.getAgentCorrectionId());
			i++;
			purchaseDraftNoForQuoationInsert = purchaseDraftNo;
			}
			
			if (("Y".equalsIgnoreCase(agentCorrectionBean.getAutoFlag()) || "true".equalsIgnoreCase(agentCorrectionBean.getAutoFlag()) ) && (agentCorrectionBean.getAgent().equals("V00900") || agentCorrectionBean.getAgent().equals("V00936"))) {
				 InsertPurchaseInvoiceFromdisAcctAdd(agentCorrectionBean, agentCorrectionBean.getAgentclaim(),agentCorrectionBean.getAgentclaim(),voyageCode,vesselCode,vendorCode,app2Remarks,approveDate);
			}
			
           documentCount = jdbcTemplate.queryForObject(MDAAccountingUtil.getDocumentCount,new Object[] { agentCorrectionBean.getAgentclaim() }, Integer.class);
			
			if(documentCount>0) {
				List<Map<String, Object>> row = jdbcTemplate.queryForList(MDAAccountingUtil.GET_DOCUMENT_LIST, new Object[] { agentCorrectionBean.getAgentclaim() });
				
				for(Map docRow : row) {
					int iTemp = jdbcTemplate.update(MDAAccountingUtil.INSERT_QUOTATION_FILES, new Object[] {purchaseDraftNoForQuoationInsert,docRow.get("file_name"), docRow.get("file_path")});
				}

			}

			if (count > 0) {
				agentCorrectionResultBean.setSuccess(true);

			} else {
				agentCorrectionResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public AgentCorrectionResultBean rejectLevel2(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String approvedRemarks = agentCorrectionBean.getApprovedRemarksec();
		
		String remark2=agentCorrectionBean.getAppr2remarks();
		

		AgentCorrectionResultBean agentCorrectionResultBean = new AgentCorrectionResultBean();
		
		

		agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionBean.getAgentCorrectionId() },
				new BeanPropertyRowMapper<>(AgentCorrectionBean.class));

		agentCorrectionResultBean.setClaimId(agentCorrectionBean.getClaimId());

		try {
			int counted = 0;
			int count1 = 0;
			int count=0;
			if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Pending")) {
				count1 = jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_REJECT_STATUS, new Object[] { agentCorrectionBean.getAgentCorrectionId() });
				count1 = jdbcTemplate.update(AgentCorrectionQueryUtil.REJECT_STATUS_LEVEL2_NEW, new Object[] { remark2,agentCorrectionBean.getAgentCorrectionId() });
				agentCorrectionResultBean = sendMailToAgentForReject2Info(agentCorrectionBean, agentCorrectionBean.getAgentCorrectionId());
				counted = jdbcTemplate.update(AgentCorrectionQueryUtil.save_approved_status_level2, new Object[] { userDetails.getUserId(),agentCorrectionBean.getAgentCorrectionId()});//approvedRemarks,

			} else {

				if (agentCorrectionBean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					agentCorrectionResultBean.setErrorMessage("Already Approved");
				} else {

					agentCorrectionResultBean.setErrorMessage("Already Rejected");
				}

			}

			if (count1 > 0) {
				agentCorrectionResultBean.setSuccess(true);

			} else {
				agentCorrectionResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agentCorrectionResultBean;
	}

	@Override
	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths) {
		try {
			
			String quote = null;
			if(truckId.contains(",")){
				String[] quotearray = truckId.split(",");
				quote = quotearray[0];
			}else{
				 quote = truckId;
			}
			String fName = "";
			
			for(int i=0;i<filepaths.size();i++) { 
				 
					if(fName=="") { 
						fName="'"+filepaths.get(i)+"'"; 
						
						}else{ 
							fName=fName+","+"'"+filepaths.get(i)+"'"; 
							 }
					}
			System.out.println(fName);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			addDeleteFileLog(Integer.parseInt(quote), "/updateuploadfile");
				String delete_query="delete from unbudget_cost where agent_correction_id="+Integer.parseInt(quote)+" and file_name not in ("+fName+") and level not in ('L1')";
				int test = jdbcTemplate.update(delete_query);
				System.out.println(test);
				for(String listName : filename){
					jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_FILES, new Object[] { Integer.parseInt(quote),listName, path});
					
				}
				
			 	
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
	
	
	@Override
	public void updateFilesl1(String truckId, List<String> filename, String path, List<String> filepaths) {
		
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quote = null;
		String errorMsg = null;
		String fName = "";
		try {
			
		
			if(truckId.contains(",")){
				String[] quotearray = truckId.split(",");
				quote = quotearray[0];
			}else{
				 quote = truckId;
			}
		
			
			for(int i=0;i<filename.size();i++) { 
				 
					if(fName=="") { 
						System.out.println(filename.get(i));
						fName="'"+filename.get(i)+"'"; 
						
						}else{ 
							fName=fName+","+"'"+filename.get(i)+"'"; 
							 }
					}
			System.out.println("first level upload  "+quote+"----"+fName);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
				//String delete_query="delete from unbudget_cost where agent_correction_id='"+quote+"' and file_name not in ("+fName+") and level in ('L1')";
				if(fName!="") {
					//int test = jdbcTemplate.update(delete_query);
//					System.out.println(test);
				}
				
				
				
				for(String listName : filename){
					jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_FILES_LEVEL, new Object[] { Integer.parseInt(quote),listName, path});
				}
				
			 	
			 
		}catch (Exception se) {
			se.printStackTrace();
			errorMsg=se.getMessage();
			throw se;
			
		}finally{
			
			if(errorMsg!=null && !errorMsg.equalsIgnoreCase("")){
				
			}else{
				
				errorMsg="Success";
			}
			
			jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_FILES_LEVEL_LOG, new Object[] { quote,null, path,userDetails.getUserId(),errorMsg});
			
		}
		
	}
	

	
	@Override
	public void updateFilesl2(String truckId, List<String> filename, String path, List<String> filepaths) {
		
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quote = null;
		String errorMsg = null;
		String fName = "";
		try {
			
		
			if(truckId.contains(",")){
				String[] quotearray = truckId.split(",");
				quote = quotearray[0];
			}else{
				 quote = truckId;
			}
		
			
			for(int i=0;i<filename.size();i++) { 
				 
					if(fName=="") { 
						System.out.println(filename.get(i));
						fName="'"+filename.get(i)+"'"; 
						
						}else{ 
							fName=fName+","+"'"+filename.get(i)+"'"; 
							 }
					}
			System.out.println("Second level upload  "+quote+"----"+fName);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
				//String delete_query="delete from unbudget_cost where agent_correction_id='"+quote+"' and file_name not in ("+fName+") and level in ('L1')";
				if(fName!="") {
					//int test = jdbcTemplate.update(delete_query);
//					System.out.println(test);
				}
				
				
				
				for(String listName : filename){
					jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_FILES_LEVEL2, new Object[] { Integer.parseInt(quote),listName, path});
				}
				
			 	
			 
		}catch (Exception se) {
			se.printStackTrace();
			errorMsg=se.getMessage();
			throw se;
			
		}finally{
			
			if(errorMsg!=null && !errorMsg.equalsIgnoreCase("")){
				
			}else{
				
				errorMsg="Success";
			}
			
			jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_FILES_LEVEL_LOG2, new Object[] { quote,null, path,userDetails.getUserId(),errorMsg});
			
		}
		
	}
	

		
		@Override
		public List<SelectivityBean> getMailList(String department) {
			List<SelectivityBean> lmailList = new ArrayList<>();
			SelectivityBean SelectivityBean1 = new SelectivityBean();
			SelectivityBean SelectivityBean2 = new SelectivityBean();

			try {

				lmailList = jdbcTemplate.query(AgentCorrectionQueryUtil.mail_List_from_cam, new Object[] {department},
						new BeanPropertyRowMapper<>(SelectivityBean.class));//
				
				if(department.equalsIgnoreCase("DP015")){
				
				SelectivityBean2.setId("appsupport@marsaocean.com");
				SelectivityBean2.setText("appsupport@marsaocean.com");
				lmailList.add(SelectivityBean2);
			
				SelectivityBean1.setId("appsupport@marsaocean.com");
				SelectivityBean1.setText("appsupport@marsaocean.com");
				lmailList.add(SelectivityBean1);
				}
				
			
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lmailList;
		}
		
		@Override
		public String getDepMailId(String agentCorrectionId) {
			AgentCorrectionBean agentCorrectionBean = new AgentCorrectionBean();
		  String mailId ="";

			try {

				mailId = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.DEPT_HEAD_EMAIL, new Object[] {agentCorrectionId},
						String.class);
			
			  //Code Added - Claim Approver Mapping 6 
				String dptHedMail = "";
			  List<Map<String, Object>> row = jdbcTemplate.
			  queryForList("select approver_emailid as l2Mailid from claim_approver_mapping where department = ? and approver_level = 'L2' and status = 'Y' and isActive = 'Y'"
			  , new Object[] { agentCorrectionId }); 
			  for (Map<String, Object> rows : row) {
			  System.out.println(rows.get("l2Mailid").toString());
			  
			  if(dptHedMail == "") { dptHedMail = (rows.get("l2Mailid").toString()).trim(); }
			  else { dptHedMail = dptHedMail + "," + (rows.get("l2Mailid").toString()).trim(); } }
			  //mailId = mailId + "," + dptHedMail;
			  mailId = dptHedMail;
			  
			/*  
			  agentCorrectionBean = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DETAILS, new Object[] { agentCorrectionId },
						new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
			  
			if(!(agentCorrectionBean.getAgentCrtapprovedBy2()==null || agentCorrectionBean.getAgentCrtapprovedBy2().isEmpty() || agentCorrectionBean.getAgentCrtapprovedBy2().equalsIgnoreCase(""))) {
				mailId = agentCorrectionBean.getAgentCrtapprovedBy2()+',';
			  }else {
				  mailId = dptHedMail;
			  }	
			  */
			  
			  
			  
			  System.out.println("Claim Approver Mapping 6	" + mailId);
			 
			} catch (Exception e) {
				e.printStackTrace();
			}
			return mailId;
		}
	

	
	/*
	@Override
	public List<AttributeBean> getAttributesList(String sAccountCode) {
		List<AttributeBean> lAttributeList = new ArrayList<>();
		try {
			lAttributeList = jdbcTemplate.query(CommonUtilityQueryUtil.sGetAttributeList, new Object[] { sAccountCode },
					new BeanPropertyRowMapper<>(AttributeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GetlAttributeList", e);
		}
		return lAttributeList;
	}*/

	
	
	
	
		public String InsertPurchaseInvoiceFromdisAcctAdd(AgentCorrectionBean disbAcctBean, String PartyInvoiceNumber, String disbursementAcctCode, String voyageCode, String vesselCode, String vendorCode, String app2Remarks, String approveDate) {
			PurchaseCreditNoteBean purchaseCreditNoteBean = new PurchaseCreditNoteBean();
			String debitNoteNumber = null;

		try {

			purchaseCreditNoteBean.setDaAutoEntry(true);
			purchaseCreditNoteBean.setCompanyCode(disbAcctBean.getCompanyCode());
			purchaseCreditNoteBean.setCreditNoteDate(approveDate);
			purchaseCreditNoteBean.setAccountName("VGLO0005");
			purchaseCreditNoteBean.setInvoiceNo(PartyInvoiceNumber);
			purchaseCreditNoteBean.setInvoiceDate(approveDate);
			purchaseCreditNoteBean.setCurrencyCode(disbAcctBean.getCurrencyCode());
			purchaseCreditNoteBean.setExchangeRate(disbAcctBean.getExchangeRate());
			purchaseCreditNoteBean.setNarration("UnBudgeted Claim (" + disbursementAcctCode + ") - Auto transfer entry");
			purchaseCreditNoteBean.setVoyageId(voyageCode);
			purchaseCreditNoteBean.setCreditNoteNo(disbursementAcctCode);

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			if (disbAcctBean.getAgent().equals("V00936")) {
				purchaseCreditNoteBean.setCompanyCode("C0029");
				purchaseCreditNoteBean.setAcctName("VGLO0005");
			} else if (disbAcctBean.getAgent().equals("V00900")) {
				purchaseCreditNoteBean.setCompanyCode("C0028");
				purchaseCreditNoteBean.setAcctName("VGLO0005");

			}

			double GtotaltcAmnt = 0;
			double GtotalbcAmnt = 0;
			double totaltcAmnt = 0;
			double totalbcAmnt = 0;
			ArrayList<PuchaseCreditNoteDetailBean> List = new ArrayList<>();

			PuchaseCreditNoteDetailBean bean1 = new PuchaseCreditNoteDetailBean();

			if (disbAcctBean.getAgent().equals("V00936")) {
				purchaseCreditNoteBean.setCompanyCode("C0029");
				bean1.setCompany_id_dtl("C0029");
			} else if (disbAcctBean.getAgent().equals("V00900")) {
				purchaseCreditNoteBean.setCompanyCode("C0028");
				bean1.setCompany_id_dtl("C0028");

			}

			totaltcAmnt = 0;
			totalbcAmnt = 0;

			bean1.setCrdtlAccountHead("20010001");
			totaltcAmnt += disbAcctBean.getTcAmount();
			totalbcAmnt += disbAcctBean.getBcAmount();
			bean1.setSubAcctCode(vendorCode);

			bean1.setBcAmount(totalbcAmnt);
			bean1.setTcAmount(totaltcAmnt);
			bean1.setVesselCode(vesselCode);
			bean1.setVoyageCode(voyageCode);

			bean1.setCurrency(disbAcctBean.getCurrencyCode());
			bean1.setExchangeRate(disbAcctBean.getExchangeRate());

			bean1.setNarration(app2Remarks);

			if (bean1.getTcAmount() != 0 && bean1.getBcAmount() != 0) {
				bean1.setSlNo(1);
				List.add(bean1);

				GtotaltcAmnt = GtotaltcAmnt + bean1.getTcAmount();
				GtotalbcAmnt = GtotalbcAmnt + bean1.getBcAmount();

			}

			purchaseCreditNoteBean.setCredittables(List);

			purchaseCreditNoteBean.setBcAmount(GtotalbcAmnt);
			purchaseCreditNoteBean.setTcAmount(GtotaltcAmnt);

			objCreditNoteService.saveCRData(purchaseCreditNoteBean, userId, true);

		} catch (Exception e) {
				e.printStackTrace();
			}
			return "";
		}

	@Override
	public List<SelectivityBean> getAgentList(String companyCode) {
		List<SelectivityBean> lAgentList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.isAgent()){
				lAgentList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_AGENT_LIST_FOR_AGENT, new Object[] { companyCode.trim(), userDetails.getUserId() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			} else {
				lAgentList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_AGENT_LIST_FOR_ALL, new Object[] { companyCode.trim() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lAgentList;
	}
	
	@Override
	public List<AgentCorrectionBean> getFinanceUserList() throws CustomException {
		List<AgentCorrectionBean> supplierList = null;
		try {
			supplierList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_FINANCE_DEPT_LIST, new BeanPropertyRowMapper<>(AgentCorrectionBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return supplierList;
	}
	
	@Override
	public void claimFilesDeleteExists(int agentCorrctionId) {
		try {
			
			// ADDING LOG BEFORE DELETING FILES
			addDeleteFileLog(agentCorrctionId, "/saveuploadfile");
			
			int duplicateCount = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DUPLICATE_FILE_COUNT, new Object[] { agentCorrctionId }, Integer.class);
			if (duplicateCount > 0) {
				jdbcTemplate.update(AgentCorrectionQueryUtil.DELETE_DUPLICATE_FILES, agentCorrctionId);
				deleteSavedFile(String.valueOf(agentCorrctionId));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void addDeleteFileLog(int agentCorrectionId, String apiCall) {
		try {
			int filesCount = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_DUPLICATE_FILE_COUNT, new Object[] { agentCorrectionId }, Integer.class);
			if(filesCount == 0) {
				return;
			}
			
			int maxAgentCorrectionId = getmax().getAgentCorrectionId();
			List<AgentCorrectionBean> filesList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_ALL_FILES, new Object[] { agentCorrectionId }, new BeanPropertyRowMapper<AgentCorrectionBean>(AgentCorrectionBean.class));
			for(AgentCorrectionBean file : filesList) {
				jdbcTemplate.update(AgentCorrectionQueryUtil.INSERT_DELETE_FILE_LOG, new Object[] {
						agentCorrectionId, file.getFileName(), file.getFilePath(), maxAgentCorrectionId, file.getLevel(), apiCall
				});
			}
			
			String unbudgetFilePath = local + "/" + agentCorrectionId;
			String deleteLogFilePath = local + "/UNBUDGET_BACKUP_FILES/" + agentCorrectionId;
			copyFiles(unbudgetFilePath, deleteLogFilePath);
			
		} catch(Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE DELETING FILE..!");
			e.printStackTrace();
		}
	}
	
	public static void copyFiles(String sourceDir, String targetDir) {

		try {

			File sourceFolder = new File(sourceDir);
			File targetFolder = new File(targetDir);

			// Create target directory if it doesn't exist
			if (!targetFolder.exists()) {
				targetFolder.mkdirs();
			}

			// List all files in the source directory
			File[] files = sourceFolder.listFiles();
			if (files != null) {
				for (File file : files) {
					if (file.isFile()) {
						// Copy each file to the target directory
						File targetFile = new File(targetFolder, file.getName());
						try (InputStream is = new FileInputStream(file);
								OutputStream os = new FileOutputStream(targetFile)) {
							byte[] buffer = new byte[1024];
							int length;
							while ((length = is.read(buffer)) > 0) {
								os.write(buffer, 0, length);
							}
						}
					}
				}
			}

		} catch (Exception e) {
			System.out.println("ADDED LOG : ERROR WHILE COPY DELETING FILES");
			e.printStackTrace();
		}
	}
	
	@Override
	public List<SelectivityBean> getVesselList(String companyCode) {
		List<SelectivityBean> lgetVesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			lgetVesselList = jdbcTemplate.query(AgentCorrectionQueryUtil.GET_VESSEL_LIST_COMPANY_WISE,
					new Object[] { companyCode.trim() }, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lgetVesselList;
	}
	
	@Override
	public List<AgentCorrectionBean> filterSearchText(String searchText) {
		List<AgentCorrectionBean> filteredList = new ArrayList<>();
		filteredList = jdbcTemplate.query(AgentCorrectionQueryUtil.FILTER_CLAIMS, new Object[] { "%" + searchText + "%" }, new BeanPropertyRowMapper<AgentCorrectionBean>(AgentCorrectionBean.class));
		return filteredList;
	}
	
	@Override
	public void deleteClaim(String agentCorrectionId) {
		try {
			
			String folderPath = jdbcTemplate.queryForObject(AgentCorrectionQueryUtil.GET_FILE_PATH, new Object[] { agentCorrectionId }, String.class);
			if(folderPath == null) {
				folderPath = local + "/" + agentCorrectionId;
			}
			
			objCommonUtilityDAO.deleteUploadFiles(folderPath);
			
			jdbcTemplate.update(AgentCorrectionQueryUtil.DELETE_DUPLICATE_FILES, new Object[] { Integer.parseInt(agentCorrectionId) } );
			jdbcTemplate.update(AgentCorrectionQueryUtil.DELETE_CLAIM, new Object[] { Integer.parseInt(agentCorrectionId) });
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	

}