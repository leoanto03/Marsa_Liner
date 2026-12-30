package com.feedertech.salesmktg.transquot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelQueryUtil;

@Repository
public class TransQuotDAOImpl implements TransQuotDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransQuotDAOImpl.class);
//	@Autowired
//	@Qualifier("dataSource")
//	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<QuotationBean>();
		try {
			HashMap<String, List<QuotationBean>> map = new HashMap<>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());
			map.put("container", getContainer());
			map.put("accountheaddata", getAccountHeadData());

			lQuotationBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lQuotationBean;
	}

	public List getAccountHeadData() {
		List lTransQuotBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.GET_ACCOUNT_HEAD_DATA);
			for (Map row : rows) {
				TransQuotSelBean bean = new TransQuotSelBean();
				bean.setId((String) row.get("ACCT_HEAD_CODE"));
				bean.setText((String) row.get("ACCT_HEAD_NAME"));

				lTransQuotBean.add(bean);

			}
		} catch (Exception e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getPotPort() {
		List lTransQuotBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.POT_PORTS);

			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				bean.setPortCode((String) row.get("port_code"));
				bean.setPortName((String) row.get("port_name"));
				bean.setPortDesc((String) row.get("port_desc"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotBean> getTransQuotList(int limit, int offset) {
		List<TransQuotBean> lTransQuotBean = new ArrayList<>();
		try {
String query =TransQuotQueryUtil.GETCODESTANDARDALL;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String location="";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
		
			if (agentId) {
		        query = query + " AND crr.created_by = '" + userId + "'";
		    }
			
			for (Map row : rows) {
				location=checkData(String.valueOf(row.get("company_code"))).trim();			
			}
			if(!location.equalsIgnoreCase("C0001") && !location.equalsIgnoreCase("C0003")){
				if (userId.equalsIgnoreCase("E685")) {
					query = query + " AND (a.created_by in (select emp_id from employee_master where company_code ='"+location+"')  or (pol  in ("+userDetails.getUserPortStr()+") or pod in ("+userDetails.getUserPortStr()+") or pot  in ("+userDetails.getUserPortStr()+")) )";
				} else if (userId.equalsIgnoreCase("E753|E1352")) {
					query = query + " AND (a.created_by in (select emp_id from employee_master where company_code ='"+location+"')  or (pol  in (select trim(port_code) from port_master "
							+ "where port_status='Y' and country_id  in (select country_id from country_master  where country_name in ('China','Malaysia'))) or "
							+ "pod in (select trim(port_code) from port_master where port_status='Y' and country_id  in (select country_id from country_master  where country_name in ('China','Malaysia'))) "
							+ "or pot  in (select trim(port_code) from port_master where port_status='Y' and country_id  in (select country_id from country_master  where country_name in ('China','Malaysia')))) )";
				} else {
					query = query + " AND a.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				}
			}
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
		/*	if(location.equalsIgnoreCase("C0003")){
				if(!agentId){
					query = query + " AND (QPP.pol in ('PSA','MKPKG','CICT','JCT','SAGT') or QPP.pod in ('PSA','MKPKG','CICT','JCT','SAGT'))";
				}
			}*/
			//Sector based filter for Yuvaraj & M. Shanid
			if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E435") || userId.equalsIgnoreCase("E899")) {
				if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E899")) {
					query = query + " AND (case when a.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
				} else {
					query = query + " AND (case when a.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
				}
			}
			if (userId.equalsIgnoreCase("E708") || userId.equalsIgnoreCase("E833") || userId.equalsIgnoreCase("E834") || userId.equalsIgnoreCase("E835")) {
				query = query + " and pol  in ("+userDetails.getUserPortStr()+")";
			}
			query=query+" order by a.created_dt desc) a  limit 100 ";
			lTransQuotBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(TransQuotBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getTransQuotList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0148","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lTransQuotBean;
	}

	@Override
	public List getQuotation() {
		List lTransQuotBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.GET_QUOTATION);

			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getMloMaster() {
		List lTransQuotBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.getMLOName);
			int i = 0;
			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId("s" + i);
				bean.setText((String) row.get("MLO_Name"));
				bean.setMloName((String) row.get("MLO_Name"));
				bean.setMloCode((String) row.get("MLO_CODE"));
				bean.setMlo((String) row.get("MLO_SHORT_NAME"));
				bean.setPayerCode((String) row.get("PAYER_ID"));
				bean.setPayername((String) row.get("payer"));
				lTransQuotBean.add(bean);
				i++;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotBean> getVessel() {
		List<TransQuotBean> lTransQuotBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.VESSEL);
			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("vesselCode"));
				bean.setText((String) row.get("vesselCode") + "-" + (String) row.get("vesselName"));

				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotBean> getVoyage() {
		List<TransQuotBean> lTransQuotBean = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.VOYAGE);
			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVessel((String) row.get("vessel_id"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotBean> getVesselVoyage(String vessel) {
		List<TransQuotBean> lTransQuotBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.GET_VOYAGE + "where vessel_id in ('" + vessel
					+ "') order by voyage_id", new Object[] {});

			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVesselOptr((String) row.get("vessel_optr"));
				bean.setVessel(vessel);
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lTransQuotBean;
	}

	@Override
	public List getPort() {
		List lTransQuotBean = new ArrayList();
		try {

			String query = " select distinct port_code,port_name,port_desc,port_iso_code from port_master where upper(port_status)='Y' "; 

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 if(isagent){
				 query= query+ " and port_code in ("+portstr+") ";
			 }
			 String companyLocation=userDetails.getCompanyCode();
			 if(!isagent && (checkData(companyLocation).equals("C0003") ||  checkData(companyLocation).equals("C0017"))){
			 	 query= query+ " and port_code in (select distinct port_id from sector_master,sector_port where sector_port.sector_id=sector_master.sector_code and  sec_company_code ='C0003') and port_status ='Y'";
			 }
			 if (userDetails.getUserId().equalsIgnoreCase("E682") || userDetails.getUserId().equalsIgnoreCase("E740") || userDetails.getUserId().equalsIgnoreCase("E824")) {
				 query= query+ "and port_code in ('MYPKL','MYPKG') ";
			 }
			 query= query+ "  order by port_code asc";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				bean.setPortCode((String) row.get("port_code"));
				bean.setPortName((String) row.get("port_name"));
				bean.setPortDesc((String) row.get("port_desc"));
				bean.setPortIsoCode(checkData((String) row.get("port_iso_code")));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}
	
	@Override
	public List getPod() {
		List lTransQuotBean = new ArrayList();
		try {
			String query = " select distinct port_code,port_name,port_desc,port_iso_code from port_master where upper(port_status)='Y' "; 

			 query= query+ "  order by port_code asc";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				bean.setPortCode((String) row.get("port_code"));
				bean.setPortName((String) row.get("port_name"));
				bean.setPortDesc((String) row.get("port_desc"));
				bean.setPortIsoCode(checkData((String) row.get("port_iso_code")));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}
	@Override
	public List<CommonUtilityBean> getPortISoCodeList() {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {
			 

			String query = " select distinct port_iso_code as id,port_iso_code as text from port_master where upper(port_status)='Y' "; 

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 if(isagent){
				 query= query+ " and port_code in ("+portstr+") ";
			 }
			 String companyLocation=userDetails.getCompanyCode();
			 if(!isagent && (checkData(companyLocation).equals("C0003") ||  checkData(companyLocation).equals("C0017"))){
			 	 query= query+ " and port_code in (select distinct port_id from sector_master,sector_port where sector_port.sector_id=sector_master.sector_code and  sec_company_code ='C0003') and port_status ='Y'";
			 }
			 if (userDetails.getUserId().equalsIgnoreCase("E682") || userDetails.getUserId().equalsIgnoreCase("E740") || userDetails.getUserId().equalsIgnoreCase("E824")) {
				 query= query+ "and port_code in ('MYPKL','MYPKG') ";
			 }
			 query= query+ "  order by port_iso_code asc";

			lPortList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPort", e);
		}
		return lPortList;
	}

	@Override
	public List getSurcharge() {

		List lTransQuotBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.getSurcharge);

			for (Map row : rows) {

				lTransQuotBean.add(row.get("sur_name"));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getSurchargeDefault() {

		List lTransQuotBean1 = new ArrayList();
		List lTransQuotBean5 = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.getSurcharge_Defalut);
			HashMap map = new HashMap();

			for (Map row : rows) {
				map = new HashMap();
				map.put("Type", row.get("sur_name"));
				map.put("D20", 0.0);
				map.put("D40", 0.0);
				map.put("D45", 0.0);

				map.put("M20", 0.0);
				map.put("M40", 0.0);
				map.put("M45", 0.0);
				map.put("nilvalues", "");
				lTransQuotBean5.add(map);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return lTransQuotBean5;
	}

	@Override
	public List getSurchargeNOTDefault() {

		List lTransQuotBean1 = new ArrayList();
		List lTransQuotBean5 = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.getSurcharge_NDefalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("text", row.get("sur_name"));
				map.put("id", row.get("sur_code"));
				lTransQuotBean5.add(row.get("sur_name"));// row.get("sur_name")
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean5;
	}

	@Override
	public List getColumnType() {

		List lTransQuotBean = new ArrayList();
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotQueryUtil.containerQuery);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.getSurcharge);

			HashMap map = new HashMap();
			map.put("data", "Type");
			map.put("type", "text");
			map.put("readOnly", true);
			lTransQuotBean.add(map);

			for (Map row1 : rows1) {
				map = new HashMap();
				map.put("data", row1.get("container_type"));
				map.put("type", "numeric");
				map.put("format", "0.0");
				lTransQuotBean.add(map);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getContainer() {
		List lTransQuotBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.containerQuery);

			lTransQuotBean.add("TYPE OF CHARGES");
			for (Map row : rows) {

				lTransQuotBean.add(row.get("container_type"));

			}
			// lTransQuotBean.add("");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List getServicePort(String service) {
		List lTransQuotBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.portPairQuery, new Object[] { service });

			for (Map row : rows) {
				TransQuotBean bean = new TransQuotBean();
				bean.setId((String) row.get("port_id"));
				bean.setText((String) row.get("port_id"));
				bean.setPortCode((String) row.get("port_id"));
				lTransQuotBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lTransQuotBean;
	}

	@Override
	public List<TransQuotBean> searchTransQuot(TransQuotBean transQuotBean) {
		List<TransQuotBean> lTransQuotBean = new ArrayList<>();
		try {
			String quotationNo = transQuotBean.getQuotationNo();
			String mloshtname = transQuotBean.getMloshtname();
			String validFrom = transQuotBean.getValidFrom();
			String pod = transQuotBean.getPod();
			String pol = transQuotBean.getPol();
			String podiso = transQuotBean.getPodiso();
			String poliso = transQuotBean.getPoliso();
			String mlo = transQuotBean.getMlo();
			String validTo = transQuotBean.getValidTo();
			String validCreated = transQuotBean.getValidCreated();	
			String shipment = transQuotBean.getTermsofshipment();
			String verifyflag = transQuotBean.getVerifyflag();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			boolean isactive=transQuotBean.isIsactive();
			String prmocst=transQuotBean.isPrmoc()?"Y":"N";
			String custCategory=transQuotBean.getCustCategory();
			String location="";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
		
			for (Map row : rows) {
				location=checkData(String.valueOf(row.get("company_code"))).trim();			
			}
			String query =  "SELECT DISTINCT    q.quotation_type quotationType,e.emp_id loginempid, Q.is_prmoc  prmocst,null_or_empty(verify_flag,'N')  verifyflag,get_payer_shortname(null_or_empty(qpp.shipper_id , q.shipper_id)) payername,qpp.qpp_id,QPP.ACTIVE activeportpair,e.company_code loginuserlocation,case when q.approved_by is null or coalesce(q.approved_by,'')='' then 'N' else 'Y' end  as approveby,QPP.VALID_TILL,BA.MLO_NAME mloName,BA.mlo_category mloCategory,qpp.pol,qpp.pod, Q.QUOTATION_NO quotationNo,to_char(Q.QUOTATION_DT,'dd/mm/yyyy') quotatondt,coalesce(null_or_empty(Q.container_type,'-'),'-') as containerType,null_or_empty(Q.tendor_share,'0') as tendershare, "
					+ "q.CREATED_DT,coalesce(substr(coalesce(q.remarks,''),0,(case WHEN strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')=0 THEN length(coalesce(q.remarks,'')) "
					+ "ELSE strpos(substr(coalesce(QPP.remarks,q.REMARKS), 1),'<>')-1 END)),'')	 remarks,TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') validFrom,TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') "
					+ "validTill,qpp.terms_of_shipment as termsofshipment FROM QUOTATION Q  inner join cust_rate_req crr on crr.quotation_no=Q.old_quotation_no "
					+" inner join MLO_MASTER BA on Q.MLO_ID=BA.MLO_CODE"
					+" inner join QUOTATION_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO"
					 
					+" left join employee_master e on e.emp_id=? where  Q.QUOTATION_NO is not null   and Q.QUOTATION_NO LIKE '%QT%' ";
			
				
			if (agentId) {
			    query = query + " AND Q.created_by = '" + userId + "'";
			}
			
			if(!isactive){
				query = query + " AND QPP.ACTIVE='N'";
			}else{
				query = query + " AND QPP.ACTIVE='Y'";
			}
			
			if(!checkData(prmocst).isEmpty()){
				query = query + " AND null_or_empty(Q.is_prmoc,'N')='"+prmocst+"'";
			}
			
			
			if(!location.equalsIgnoreCase("C0001") && !location.equalsIgnoreCase("C0003")){
				if (userId.equalsIgnoreCase("E685")) {
					query = query + " AND (q.created_by in (select emp_id from employee_master where company_code ='"+location+"')  or (QPP.pol  in ("+userDetails.getUserPortStr()+") or QPP.pod  in ("+userDetails.getUserPortStr()+") or QPP.pot in ("+userDetails.getUserPortStr()+") ) )";
				} else if (userId.equalsIgnoreCase("E753|E1352")) {
					query = query + " AND (q.created_by in (select emp_id from employee_master where company_code ='"+location+"')  "
							+ "or (QPP.pol  in (select trim(port_code) from port_master where port_status='Y' and country_id  in (select country_id from country_master  where country_name in ('China','Malaysia'))) "
							+ "or QPP.pod  in (select trim(port_code) from port_master where port_status='Y' and country_id  in (select country_id from country_master  where country_name in ('China','Malaysia'))) "
							+ "or QPP.pot in (select trim(port_code) from port_master where port_status='Y' and country_id  in (select country_id from country_master  where country_name in ('China','Malaysia'))) ) )";
				} else {
					query = query + " AND q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
				}
			}
			
			if(!userId.equalsIgnoreCase("M001") && 
					!userId.equalsIgnoreCase("E002") && 
					!userId.equalsIgnoreCase("E427") && 
					!userId.equalsIgnoreCase("E046")){
				
				query = query + " and (is_private is null or is_private ='' or is_private ='N')";
				
			}
			
			/*if(location.equalsIgnoreCase("C0003")){
				if(!agentId){
					query = query + " AND (QPP.pol in ('PSA','MKPKG','CICT','JCT','SAGT') or QPP.pot in ('PSA','MKPKG','CICT','JCT','SAGT') or QPP.pod in ('PSA','MKPKG','CICT','JCT','SAGT'))";
				}
			}*/
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}
			if (!"".equals(custCategory) && custCategory != null) {
				query = query + " AND BA.mlo_category = '" + custCategory + "'";
			}
			if(!checkData(verifyflag).isEmpty()){
				query = query + " AND null_or_empty(verify_flag,'N')='" + verifyflag + "' ";
			}
			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL in ('" + pol + "') ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD in ('" + pod + "') ";
			}
			
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND get_port_iso(QPP.POL) in ('" + poliso + "') ";
			}

			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND get_port_iso(QPP.POD) in ('" + podiso + "') ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND (upper(BA.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%' or upper(BA.MLO_CODE) LIKE  '" + mloshtname.toUpperCase() + "')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
			}
			
			if (!"".equals(validCreated) && validCreated != null) {
				query = query + " and Q.CREATED_DT::date = " + "to_date('" + validCreated + "','dd/mm/yyyy')";
			}
			
			if (!"".equals(shipment) && shipment != null) {
				query = query + " AND upper(qpp.terms_of_shipment) LIKE  '" + shipment.toUpperCase() + "%'";
			}
			//Sector based filter for Yuvaraj & M. Shanid
			if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E435") || userId.equalsIgnoreCase("E899")) {
				if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E899")) {
					query = query + " AND (case when Q.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
				} else {
					query = query + " AND (case when Q.QUOTATION_NO like '%QT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
				}
			}
			if (userId.equalsIgnoreCase("E708") || userId.equalsIgnoreCase("E833") || userId.equalsIgnoreCase("E834") || userId.equalsIgnoreCase("E835")) {
				query = query + " and pol  in ("+userDetails.getUserPortStr()+")";
			}

			query = query + " order by qpp.VALID_TILL desc";
//			//System.out.println(query);
			lTransQuotBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(TransQuotBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lTransQuotBean;

	}

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	@Override
	public List<TransQuotBean> saveQuotationHeader(TransQuotBean lTransQuotBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = generateQuotationNo();
		System.out.println("--------------" + quotationNo);
		List<TransQuotBean> list = new ArrayList<>();
		try {
			String issueDate = lTransQuotBean.getDataOfIssue();
			String mloId = lTransQuotBean.getMloCode();
			String paymentTerms = lTransQuotBean.getPaymentTerms();
			String paymentMode = lTransQuotBean.getPaymentMode();
			String remarks = lTransQuotBean.getRemarks();
			String currencyCode = lTransQuotBean.getCurrencyCode();
			String exchangeRate = lTransQuotBean.getExchangeRate();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getPayerCode();
			String quotationType = lTransQuotBean.getQuotationType();
			String vessel = lTransQuotBean.getVessel();
			String voyage = lTransQuotBean.getVoyage();
			String oldQuotation = lTransQuotBean.getOldQuotation();

			jdbcTemplate.update(TransQuotQueryUtil.insertQuotationQuery, new Object[] { quotationNo, issueDate, mloId, paymentTerms, paymentMode,
					remarks, currencyCode, exchangeRate, userId, "Y", payerCode, quotationType, vessel, voyage, oldQuotation });
			saveQuotationPortPair(lTransQuotBean, quotationNo);

			lTransQuotBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(lTransQuotBean);
		return list;
	}

	@Override
	public List<TransQuotBean> updateQuotationHeader(TransQuotBean lTransQuotBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = lTransQuotBean.getQuotationNo();
		List<TransQuotBean> list = new ArrayList<>();
		try {
			String issueDate = lTransQuotBean.getDataOfIssue();
			String mloId = lTransQuotBean.getMloCode();
			String paymentTerms = lTransQuotBean.getPaymentTerms();
			String paymentMode = lTransQuotBean.getPaymentMode();
			String remarks = lTransQuotBean.getRemarks();
			String currencyCode = lTransQuotBean.getCurrencyCode();
			String exchangeRate = lTransQuotBean.getExchangeRate();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getPayerCode();
			String quotationType = lTransQuotBean.getQuotationType();
			String vessel = lTransQuotBean.getVessel();
			String voyage = lTransQuotBean.getVoyage();

			jdbcTemplate.update(TransQuotQueryUtil.updateQuotationQuery, new Object[] { issueDate, mloId, paymentTerms, paymentMode, remarks,
					currencyCode, exchangeRate, userId, "Y", payerCode, quotationType, vessel, voyage, quotationNo });

			jdbcTemplate.update(TransQuotQueryUtil.deletePOT, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotQueryUtil.deleteCharges, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotQueryUtil.deleteChargesTrans, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotQueryUtil.deletePortPair, new Object[] { quotationNo });
			jdbcTemplate.update(TransQuotQueryUtil.deleteService, new Object[] { quotationNo });

			saveQuotationPortPair(lTransQuotBean, quotationNo);

			lTransQuotBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(lTransQuotBean);
		return list;
	}

	public void saveQuotationPortPair(TransQuotBean lTransQuotBean, String quotationNo) {
		try {
			ArrayList tableData = lTransQuotBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");

				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList pot = (ArrayList) objchargesDetails.get("potList");
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson0" + j);
					ArrayList service = (ArrayList) objchargesDetails.get("service");
					boolean flag = insertQuotationCharges(quotationNo, k + 1, handsonData, 1);
					jdbcTemplate.update(TransQuotQueryUtil.insertQuotationServiceQuery, new Object[] { quotationNo, k + 1, service.get(0), 1 });
					ArrayList lflag = new ArrayList();
					lflag.add(flag);
					for (int p = 0; p < pot.size(); p++) {
						HashMap objpot = (HashMap) pot.get(p);
						insertQuotationPot(quotationNo, k + 1, (String) objpot.get("pot"));
						int s = p + 1;
						ArrayList handsonDatas = (ArrayList) objchargesDetails.get("handson" + s + j);

						flag = insertQuotationCharges(quotationNo, k + 1, handsonDatas, p + 2);
						jdbcTemplate.update(TransQuotQueryUtil.insertQuotationServiceQuery, new Object[] { quotationNo, k + 1, service.get(p + 1),
								p + 2 });
						lflag.add(flag);

					}
					System.out.println(lflag.contains(true));
					if (lflag.contains(true)) {

						insertQuotationPortPair(objchargesDetails, quotationNo, k + 1);
					}

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void insertQuotationPot(String quotationNo, int qppId, String pot) {

		String validFromDate = null;

		try {

			jdbcTemplate.update(TransQuotQueryUtil.insertQuotationPot, new Object[] { qppId, quotationNo, pot });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId) {

		String validFromDate = null;

		try {

			jdbcTemplate.update(
					TransQuotQueryUtil.insertQuotationPortPair,
					new Object[] { qppId, quotationNo, 1, (String) quotationDetail.get("pol"), (String) quotationDetail.get("fpod"),
							(String) quotationDetail.get("pot"), null, "SOC", (String) quotationDetail.get("subValidfrom"),
							(String) quotationDetail.get("subValidTo"), (String) quotationDetail.get("termsofshipment") });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);
				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.containerQuery);
					for (Map row : rows) {
						quantityValue = (Integer) handMap.get(row.get("container_type"));

						if ((quantityValue != 0.0)) {
							String containerId = String.valueOf(row.get("container_type_id"));
							flag = true;
							chargesInsert(quotationNumber, surchargeCode, containerId, quantityValue, qppId, transId);
						}

					}
				}

			}

		} catch (Exception se) {
			se.printStackTrace();
		}
		return flag;
	}

	private boolean insertQuotationChargesTrans(String quotationNumber, int qppId, ArrayList handsonData, int transId) {
		String surchargeCode = "";
		boolean flag = false;
		String surName = "";

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(surName);
				double quantityValue = 0.0;
				if (surName != null && surchargeCode.isEmpty()) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.containerQuery);
					for (Map row : rows) {
						quantityValue = (Integer) handMap.get(row.get("container_type"));

						if ((quantityValue != 0.0)) {
							String containerId = String.valueOf(row.get("container_type_id"));
							flag = true;
							chargesInsertTrans(quotationNumber, surName, containerId, quantityValue, qppId, transId);
						}

					}
				}

			}

		} catch (Exception se) {

		}
		return flag;
	}

	private void chargesInsertTrans(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {

			jdbcTemplate.update(TransQuotQueryUtil.insertQuotationChargesQueryTrans, new Object[] { quotationNumber, qppId, containerId,
					surchargeCode, quantityValue, transId });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void chargesInsert(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {
			jdbcTemplate.update(TransQuotQueryUtil.insertQuotationChargesQuery, new Object[] { quotationNumber, qppId, containerId, surchargeCode,
					quantityValue, transId });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}

	@Override
	public List<TransQuotBean> editQuotationSummary(String quotation) {
		List<TransQuotBean> list = new ArrayList<>();
		TransQuotBean lTransQuotBean = new TransQuotBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(checkData(quotation));
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloCode(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setPaymentTerms(checkData(String.valueOf(row.get("payment_terms"))));
				lTransQuotBean.setPaymentMode(checkData((String) row.get("payment_mode")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerCode(checkData((String) row.get("payer")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("TERMS_OF_SHIPMENT")));
				lTransQuotBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
			}
			editQuotationDetails(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public String checkData(String value) {
		value = value == null || value.isEmpty() ? "" : value;
		return value;
	}

	public void editQuotationDetails(String quotation, TransQuotBean bean) {
		ArrayList<TransQuotBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.fetchPortPairView, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TransQuotBean lTransQuotBean = new TransQuotBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setSectorCode(checkData((String) row.get("sector")));
				lTransQuotBean.setSectorName(checkData((String) row.get("sector_name")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				ArrayList pot = getQuotationPot(quotation, lTransQuotBean);
				ArrayList service = getQuotationService(quotation, lTransQuotBean);
				ArrayList hadson = new ArrayList();
				HashMap map = new HashMap();
				map.put("pot", checkData((String) row.get("transhipment")));
				System.out.println("pot.size()" + pot.size());
				if (pot.size() == 0) {
					pot.add(map);
				}

				ArrayList hanson = editCharges(quotation, lTransQuotBean, i, pot);
				lTransQuotBean.setServiceList(service);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				list.add(lTransQuotBean);
				TransQuotBean be = new TransQuotBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	private ArrayList editCharges(String quotation, TransQuotBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = editQuotationHandSon(quotation, lTransQuotBean, 1);
		map.put("handson0" + chargedet, list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = editQuotationHandSon(quotation, lTransQuotBean, i + 2);
			map.put("handson" + j + chargedet, list);
		}
		result.add(map);
		return result;

	}

	@Override
	public List<TransQuotBean> getQuotationSummary(String quotation) {
		List<TransQuotBean> list = new ArrayList<>();
		TransQuotBean lTransQuotBean = new TransQuotBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.fetchQuotHeader, new Object[] { quotation });

			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloName(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setMlo(checkData((String) row.get("mlo_code")));
				lTransQuotBean.setMlo(checkData((String) row.get("mlo_code")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerName(checkData((String) row.get("payer")));
				lTransQuotBean.setQuotationType(checkData(((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setVoyage(checkData((String) row.get("oldQuotation")));
				lTransQuotBean.setContainerType(checkData((String) row.get("containerType")));
				lTransQuotBean.setTendershare(checkData((String) row.get("tendershare")));

			}
			getQuotationDetails(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}

	public void getQuotationDetails(String quotation, TransQuotBean bean) {
		ArrayList<TransQuotBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.fetchPortPairView, new Object[] { quotation });

			for (Map row : rows) {

				TransQuotBean lTransQuotBean = new TransQuotBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod((String) row.get("pod"));
				lTransQuotBean.setPol((String) row.get("pol"));
				lTransQuotBean.setValidFrom((String) row.get("validfrom"));
				lTransQuotBean.setValidTill((String) row.get("validtill"));
				lTransQuotBean.setActive((String) row.get("active"));
				lTransQuotBean.setTermsofshipment((String) row.get("terms_of_shipment"));
				ArrayList pot = getQuotationPot(quotation, lTransQuotBean);
				HashMap map = new HashMap();
				map.put("pot", checkData((String) row.get("transhipment")));
				System.out.println("pot.size()" + pot.size());
				if (pot.size() == 0) {
					pot.add(map);
				}
				ArrayList hanson = getQuotationHandSon(quotation, lTransQuotBean);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				list.add(lTransQuotBean);
				TransQuotBean be = new TransQuotBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public ArrayList getQuotationPot(String quotation, TransQuotBean lTransQuotBean) {
		ArrayList pot = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.quotationPot,
					new Object[] { quotation, lTransQuotBean.getQpp_id() });
			for (Map row : rows) {
				HashMap map = new HashMap();
				map.put("pot", row.get("POT"));
				pot.add(map);
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return pot;
	}

	public ArrayList getQuotationService(String quotation, TransQuotBean lTransQuotBean) {
		ArrayList service = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.GetServiceQuotation, new Object[] { quotation,
					lTransQuotBean.getQpp_id() });
			for (Map row : rows) {
				service.add(row.get("service"));
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return service;
	}

	public ArrayList editQuotationHandSon(String quotation, TransQuotBean lTransQuotBean, int transId) {
		ArrayList hanson = new ArrayList();
		try {

			HashMap chargesMap = fetchEditCharges(quotation);

			String surname = "";

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotQueryUtil.containerQuery);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.getSurcharge_Defalut);
			for (Map row : rows) {
				HashMap map = new HashMap();
				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));

				for (Map row1 : rows1) {
					String keyvalue = lTransQuotBean.getQpp_id() + "$$" + surname + "$$" + row1.get("container_type_id") + "$$" + transId;

					if (chargesMap.containsKey(keyvalue)) {
						map.put(row1.get("container_type"), chargesMap.get(keyvalue));

					} else {
						map.put(row1.get("container_type"), new Double(0.0));
					}

				}
				hanson.add(map);
			}
			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(TransQuotQueryUtil.containerQuery);

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(TransQuotQueryUtil.editquotationChargQuery, new Object[] { quotation });
			for (Map row : rows2) {
				HashMap map = new HashMap();
				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));

				for (Map row1 : rows3) {
					String keyvalue = lTransQuotBean.getQpp_id() + "$$" + surname + "$$" + row1.get("container_type_id") + "$$" + transId;

					if (chargesMap.containsKey(keyvalue)) {
						map.put(row1.get("container_type"), chargesMap.get(keyvalue));

					} else {
						map.put(row1.get("container_type"), new Double(0.0));
					}

				}
				hanson.add(map);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList getQuotationHandSon(String quotation, TransQuotBean lTransQuotBean) {
		ArrayList hanson = new ArrayList();
		try {

			HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransQuotQueryUtil.containerQuery);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.getSurcharge);
			for (Map row : rows) {
				HashMap map = new HashMap();
				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));

				for (Map row1 : rows1) {
					String keyvalue = lTransQuotBean.getQpp_id() + "$$" + surname + "$$" + row1.get("container_type_id");

					if (chargesMap.containsKey(keyvalue)) {
						map.put(row1.get("container_type"), chargesMap.get(keyvalue));

					} else {
						map.put(row1.get("container_type"), new Double(0.0));
					}

				}
				hanson.add(map);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	private HashMap fetchCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.quotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	private HashMap fetchEditCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.editquotationChargesQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	private HashMap fetchChargesTran(String quotationNo) {

		HashMap quotCharges = new HashMap();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotQueryUtil.quotationChargesTranQuery, new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public void deleteQuotation(String quotation,String qppid) {
		jdbcTemplate.update(TransQuotQueryUtil.deletePOT, new Object[] { quotation });
		jdbcTemplate.update(TransQuotQueryUtil.deleteCharges, new Object[] { quotation });
		jdbcTemplate.update(TransQuotQueryUtil.deleteChargesTrans, new Object[] { quotation });
		jdbcTemplate.update(TransQuotQueryUtil.deletePortPair, new Object[] { quotation });
		jdbcTemplate.update(TransQuotQueryUtil.deleteService, new Object[] { quotation });
		jdbcTemplate.update(TransQuotQueryUtil.deleteQuotation, new Object[] { quotation });

	}

	@Override
	public TransQuotResultBean popupcontrolctrl(TransQuotBean quotationBean) throws CustomException {
		TransQuotResultBean bean = new TransQuotResultBean();
		try {
			if (quotationBean.getHoldRls().equals("H")) {
				quotationBean.setHoldrelease(true);
				jdbcTemplate.update(TransQuotQueryUtil.updatePop_Up, quotationBean.isHoldrelease(), quotationBean.getQuotationNo(),quotationBean.getQpp_id());
				bean.setMessage("Transhipment Quotation Hold Successfully");
				bean.setSuccess(true);
			} else if (quotationBean.getHoldRls().equals("R")) {
				quotationBean.setHoldrelease(false);
				jdbcTemplate.update(TransQuotQueryUtil.updatePop_Up, quotationBean.isHoldrelease(), quotationBean.getQuotationNo(),quotationBean.getQpp_id());
				bean.setMessage("Transhipment Quotation Release Successfully");
			bean.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

}
