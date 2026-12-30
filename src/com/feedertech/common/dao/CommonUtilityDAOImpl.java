package com.feedertech.common.dao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.AllocatedInvoiceListBean;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.finance.controlscreen.attributes.AttributeBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.transaction.pendingBL.PendingBlResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.quotation.TradeNotice;

@Repository
public class CommonUtilityDAOImpl implements CommonUtilityDAO {
	private final static Logger LOGGER = LoggerFactory.getLogger(CommonUtilityDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public  CommonUtilityBean getCompanyName() {
		 CommonUtilityBean lCommonUtilityBean = new  CommonUtilityBean();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location="";
			List<Map<String, Object>> rows12= jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
		
			for (Map row : rows12) {
				lCommonUtilityBean.setText(String.valueOf(row.get("company_code")));	
				lCommonUtilityBean.setId(userId);		
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List<SelectivityBean> getSpecialList() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = jdbcTemplate.query(CommonUtilityQueryUtil.gat_Quotation_specialList,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get specialList", e);
		}
		return list;
	}
	
	
	@Override
	public List<SelectivityBean> getcargotype() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = jdbcTemplate.query(CommonUtilityQueryUtil.gat_cargotype,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get specialList", e);
		}
		return list;
	}
	
	
	
	
	@Override
	public List<SelectivityBean> getServiceList() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = jdbcTemplate.query(CommonUtilityQueryUtil.gat_serviceList,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get specialList", e);
		}
		return list;
	}
	
	@Override
	public List<SelectivityBean> getTerritoryCodeList(String country) {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = jdbcTemplate.query(CommonUtilityQueryUtil.getTerritoryCodeList(country),
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get specialList", e);
		}
		return list;
	}
	
	
	@Override
	public List<SelectivityBean> getCustomerCateory() {
		List<SelectivityBean> lCommonUtilityBean = new ArrayList<SelectivityBean>();
		CommonUtilityBean bean = null;
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_customer_category_LIST,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List<SelectivityBean> getRegionList() {
		List<SelectivityBean> regionList = new ArrayList<SelectivityBean>();
		try {

			regionList = jdbcTemplate.query(CommonUtilityQueryUtil.Get_RegionList,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get regionList", e);
		}
		return regionList;
	}
	
	@Override
	public List<SelectivityBean> getcontainerTypeList() {
		List<SelectivityBean> containerTypeList = new ArrayList<SelectivityBean>();
		try {

			containerTypeList = jdbcTemplate.query(CommonUtilityQueryUtil.Get_containerTypeList,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get containerTypeList", e);
		}
		return containerTypeList;
	}
	
	@Override
	public List<CommonUtilityBean> getMLO() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.MLO_MASTER);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("MLO_NAME"));
				bean.setText((String) row.get("MLO_SHORT_NAME"));
				bean.setMloName((String) row.get("MLO_NAME"));
				bean.setMloShortName((String) row.get("MLO_SHORT_NAME"));
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	
	@Override
	public List<SelectivityBean> getcommodity() {

		List<SelectivityBean> customerList = new ArrayList<SelectivityBean>();
		try {

			customerList = jdbcTemplate.query(CommonUtilityQueryUtil.get_commodity,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			return customerList;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return customerList;

	}
	
	@Override
	public List getSector() {
		List lCommonUtilityBean = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String userid = userDetails.getUserId();
			if (userid.equals("E753") || userid.equals("E754") || userid.equals("E685") || userid.equals("E168") || userid.equals("E685") 
				|| userid.equals("E730") || userid.equals("E1151") || userid.equals("E751") || userid.equals("E829") 
				|| userid.equals("E830") || userid.equals("E980")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.service_with_user_wise);
				for (Map row : rows) {
					CommonUtilityBean bean = new CommonUtilityBean();
					bean.setId((String) row.get("sector_code"));
					bean.setText((String) row.get("sector_code") + " - " + (String) row.get("sector_name"));
					bean.setSectorCode((String) row.get("sector_code"));
					bean.setSectorName((String) row.get("sector_code") + " - " + (String) row.get("sector_name"));
					bean.setBaseCompany((String) row.get("sec_company_code"));
					lCommonUtilityBean.add(bean);

				}
			} else {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.serviceIdandName);
				for (Map row : rows) {
					CommonUtilityBean bean = new CommonUtilityBean();
					bean.setId((String) row.get("sector_code"));
					bean.setText((String) row.get("sector_code") + " - " + (String) row.get("sector_name"));
					bean.setSectorCode((String) row.get("sector_code"));
					bean.setSectorName((String) row.get("sector_code") + " - " + (String) row.get("sector_name"));
					bean.setBaseCompany((String) row.get("sec_company_code"));
					lCommonUtilityBean.add(bean);

				}
			}

		} catch (DataAccessException e) {
			// LOGGER.error("Error in getPort", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List getPort() {
		List lCommonUtilityBean = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			List<Map<String, Object>> rows;
			
			
			if(userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().trim().isEmpty() && !userDetails.getUserPortStr().equals("''")){
				rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_USER_PORT_LIST+" and port_code in ("+userDetails.getUserPortStr()+") order by port_code ");
			}else{
				rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_PORT_LIST);
			}
			
			

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				bean.setPortCode((String) row.get("port_code"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lCommonUtilityBean;
	}

	/**
	 * get Account Head Data from ACCOUNT_HEAD_MASTER tbl
	 */
	@Override
	public List<CommonUtilityBean> getAccountHeadData() {
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetAccountHeadList);

			for (Map row : rows) {
				bean = new CommonUtilityBean();
				bean.setText((String) row.get("ACCT_HEAD_NAME"));
				bean.setId((String) row.get("ACCT_HEAD_CODE"));
				bean.setAccountHeadName((String) row.get("ACCT_HEAD_NAME"));
				bean.setAccountHeadCode((String) row.get("ACCT_HEAD_CODE"));
				bean.setCurrencyCode((String) row.get("ACCT_CURRENCY"));
				double exgRate = (Double) row.get("EXCHANGE_RATE");
				bean.setExchangeRate(exgRate);

				lCommonUtilityBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getPhcContainers() {
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetPhcContainerList);

			for (Map row : rows) {
				bean = new CommonUtilityBean();
				bean.setText((String) row.get("CONTAINER_TYPE"));
				bean.setId((String) row.get("CONTAINER_TYPE"));
				lCommonUtilityBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
/*	@Override
	public List<CommonUtilityBean> getVoyageList(String vesselCode) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = "";
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
				Query = CommonUtilityQueryUtil.sGetVoyageListonVessel;
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				Query = CommonUtilityQueryUtil.sGetVoyageListonVesselSinUser;
			}
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { userId,vesselCode });
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				objbean.setSectorName(String.valueOf(row.get("sectorName")));
				objbean.setSectorId(String.valueOf(row.get("sectorId")));
				 
				alResultVoyageList.add(objbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return alResultVoyageList;
	}*/
	
	
	@Override
	public List<CommonUtilityBean> getVoyageList(String vesselCode) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			if (vesselCode.contains(",")) {
				String vesselArr[] = vesselCode.split(",");
				for(int i=0;i<vesselArr.length;i++) {
				if (i == 0) {
					vesselCode = "'" + vesselArr[i] + "'";
				} else {
					vesselCode += ",'" + vesselArr[i] + "'";
				}
				}
			}
			
			String Query = "";
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
				if (userDetails.getUserId().equalsIgnoreCase("E888")) {
					if (vesselCode.contains("'")) {
						Query = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and "
								+ "vessel_id in ("+ vesselCode +") AND voyage_id is not null  and sector_id ='UAE COASTAL' ORDER BY voyage_id";
					} else {
						Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageListSUPREETHA;
					}
				} else {
					if (vesselCode.contains("'")) {
						Query = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and "
								+ "vessel_id in ("+ vesselCode +") AND voyage_id is not null  ORDER BY voyage_id";
					} else {
						Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageList;
					}
				}
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				if (userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E743") || userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") ||  userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E829") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416") || userDetails.getUserId().equalsIgnoreCase("E980") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401")) {
					if (vesselCode.contains("'")) {
						Query = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr ,vm.vessel_name as vesselname  "
								+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id "
								+ " where sm.sector_active ='Y' and  vessel_id in ("+ vesselCode +") "
								+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
								+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA', 'MYPKG')) or "
								+ " from_port_id in (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) "
								+ " or to_port_id in  (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN'))  "
								+ " or (voy.vessel_id = 'NWIN') or (sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','COSMOS','ADHOC',"
								+ " 'COSMOS','SMX','FMS','FAD','FAM','FAS'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
					} else {
						Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageListSin_NEW_JEASON;		
					}
				} else {
					if (vesselCode.contains("'")) {
						Query = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname  "
								+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id "
								+ " where sm.sector_active ='Y' and vessel_id in ("+ vesselCode +") "
								+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
								+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA','MYPKG')) or "
								+ " (voy.vessel_id = 'NWIN') or (sector_id in('GALEX','AES','ADHOC (SIN)','SGS'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) "
								+ " union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
					} else {
						Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageListSin_NEW;
					}
											
				}
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				if (vesselCode.contains("'")) {
					Query = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname "
							+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id "
							+ " where sm.sector_active ='Y' and vessel_id in ("+ vesselCode +") "
							+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id "
							+ " where (from_port_id in ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU') or to_port_id in  ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU')  "
							+ " or null_or_empty(mktg_flag,'')='PKG-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
				} else {
					Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageListMY;
				}
			}
			
			List<Map<String, Object>> rows = null;
			
			if (vesselCode.contains("'")) {
				rows = jdbcTemplate.queryForList(Query);
			} else {
				rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode });
			}
			
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				//objbean.setSectorName(String.valueOf(row.get("sectorName")));
				objbean.setSectorId(String.valueOf(row.get("sectorId")));
				objbean.setCvslOptr(String.valueOf(row.get("cvslOptr"))); 
				objbean.setVesselname(String.valueOf(row.get("vesselname"))); 
				alResultVoyageList.add(objbean);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();;
		}
		return alResultVoyageList;
	
	
	}	
	
	@Override
	public List<CommonUtilityBean> getVoyageListcredit(String vesselCode) {
		
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = "";
			Query = CommonUtilityQueryUtil.sGetCreditvoyagelist;	
			
	List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode,vesselCode });
			
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVoyageList.add(objbean);
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error in getVoyageList", e);
			e.printStackTrace();;
		}
		return alResultVoyageList;
		}
	
	
	@Override
	public List<CommonUtilityBean> getVoyageList1(String vesselCode) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = "";
			Query = CommonUtilityQueryUtil.voyageListForThird;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode });
			
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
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
	public List<SelectivityBean> getOriginDestination() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = jdbcTemplate.query(CommonUtilityQueryUtil.PORT_LIST_ORIGIN_DEST,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get specialList", e);
		}
		return list;
	}
	
	
	@Override
	public List<SelectivityBean> getCustomer() {

		List<SelectivityBean> customerList = new ArrayList<SelectivityBean>();
		try {

			customerList = jdbcTemplate.query(CommonUtilityQueryUtil.get_Customer,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			return customerList;
		} catch (DataAccessException e) {
			e.printStackTrace();

		}
		return customerList;

	}
	
	
	@Override
	public List getPortCode() {
		List<SelectivityBean> port = new ArrayList<SelectivityBean>();
		try {

			// List<Map<String, Object>> rows =
			// jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_PORT_COST_LIST);
			// List<Map<String, Object>> rows =
			// jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_GATEWAY_PORT_LIST);
			port = jdbcTemplate.query(CommonUtilityQueryUtil.GET_GATEWAY_PORT_LIST,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return port;
	}
	
	@Override
	public List<SelectivityBean> getshipConsigneeList() {
		List<SelectivityBean> lCustomerList = new ArrayList<SelectivityBean>();
		try {

			lCustomerList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SHIPER_CONSIGNEE_LIST,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in getDesignationList", e);
		}
		return lCustomerList;
	}
	
	@Override
	public List<SelectivityBean> getPortByEmpAgn() {

		List<SelectivityBean> portList = new ArrayList<SelectivityBean>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (userDetails.getIsVendor() != null) {
				if (userDetails.getIsVendor().equalsIgnoreCase("Y")) {
					portList = jdbcTemplate.query(
							CommonUtilityQueryUtil.get_Port_By_Agent(userDetails.getUserPortStr()),
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
				} else {
					portList = jdbcTemplate.query(CommonUtilityQueryUtil.get_Port_By_Emp,
							new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

				}
			} else {
				portList = jdbcTemplate.query(CommonUtilityQueryUtil.get_Port_By_Emp,
						new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			}

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get customerList", e);
		}
		return portList;

	}
	
	@Override
	public List<CommonUtilityBean> getVoyageListByCompany(  String company) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = "";
			
			if (company.contains("C0032")) {
				Query = CommonUtilityQueryUtil.SafeenvoyageListByCompany;
                
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
				
				for (Map<String, Object> row : rows) {
					objbean = new CommonUtilityBean();
					objbean.setId(String.valueOf(row.get("id")));
					objbean.setText(String.valueOf(row.get("text")));
					alResultVoyageList.add(objbean);

				}
			}else {
				Query = CommonUtilityQueryUtil.voyageListByCompany;
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { company});
				
				for (Map<String, Object> row : rows) {
					objbean = new CommonUtilityBean();
					objbean.setId(String.valueOf(row.get("id")));
					objbean.setText(String.valueOf(row.get("text")));
					alResultVoyageList.add(objbean);

				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return alResultVoyageList;
	}
	
	@Override
	public List<CommonUtilityBean> getVoyageListByCompanyCredit(  String company) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = "";
			Query = CommonUtilityQueryUtil.voyageListByCompanycredit;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] {  company,company });
			
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVoyageList.add(objbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return alResultVoyageList;
	}
	
	@Override
	public List<CommonUtilityBean> getVoyageListByCompanyWithClosureExclude(  String company) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = "";
			
			if (company.contains("C0032")) {
				Query = CommonUtilityQueryUtil.SafeenvoyageListByCompanyWithClosureExclude;
                
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
				
				for (Map<String, Object> row : rows) {
					objbean = new CommonUtilityBean();
					objbean.setId(String.valueOf(row.get("id")));
					objbean.setText(String.valueOf(row.get("text")));
					alResultVoyageList.add(objbean);

				}
			}else {
				Query = CommonUtilityQueryUtil.voyageListByCompanyWithClosureExclude;
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { company});
				
				for (Map<String, Object> row : rows) {
					objbean = new CommonUtilityBean();
					objbean.setId(String.valueOf(row.get("id")));
					objbean.setText(String.valueOf(row.get("text")));
					alResultVoyageList.add(objbean);

				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return alResultVoyageList;
	}
	
	@Override
	public List<CommonUtilityBean> getVoyageListByVesselAndCompany(String vesselCode, String company) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String Query = "";
			Query = CommonUtilityQueryUtil.getVoyageListByVesselAndCompany;
			if ("C0029".equalsIgnoreCase(company) || "C0028".equalsIgnoreCase(company) || "C0032".equalsIgnoreCase(company) || "C0033".equalsIgnoreCase(company) ) {
				Query = "SELECT  voyage_id AS id,  voyage_id AS text,sector_id as sectorId  FROM  voyage  WHERE vessel_id=? and (company_wise=? or sector_id in (select sector_code from sector_master  where malaysia_sector='Y')) AND voyage_id is not null  ORDER BY voyage_id";
				/*if("C0029".equalsIgnoreCase(company) || "C0028".equalsIgnoreCase(company) || "C0032".equalsIgnoreCase(company) || "C0033".equalsIgnoreCase(company) ) {
					company="C0001";
				}*/
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode,company });
			
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				objbean.setSectorId(String.valueOf(row.get("sectorId")));
				alResultVoyageList.add(objbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageListByVesselAndCompany", e);
		}
		return alResultVoyageList;
	}
	
	
	@Override
	public List<CommonUtilityBean> getVoyageListforGalex(String vesselCode,String service,String startDate) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String querydmy = " set datestyle to DMY" ;
			jdbcTemplate.execute(querydmy);
			
			String Query = "";
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
				Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageList1;
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageListSin1;
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				Query = CommonUtilityQueryUtil.sGetCargoArrivalVoyageListMY1;
			}
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode,service,startDate });
			
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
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
	public List<CommonUtilityBean> getVoyageSectorList(String vesselCode) {
		List<CommonUtilityBean> alResultVoyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetVoyageListonVesselSector, new Object[] { userId,vesselCode });
			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				objbean.setSectorId(String.valueOf(row.get("sectorId")));
				alResultVoyageList.add(objbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return alResultVoyageList;
	}
	
	@Override
	public List<CommonUtilityBean> getSLot() {
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.getSlot);

			for (Map row : rows) {
				bean = new CommonUtilityBean();
				bean.setText((String) row.get("text"));
				bean.setId((String) row.get("id"));
				lCommonUtilityBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSLot", e);
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List<SelectivityBean> getYearList() {
		List<SelectivityBean> yearList = new ArrayList<SelectivityBean>();
 		try {
			
			yearList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_YEAR_LIST,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		 } catch (DataAccessException e) {
		e.printStackTrace();
		}
 		return yearList;
	}
	
	@Override
	public List<CommonUtilityBean> getSubSLot() {
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.getSubSlot);

			for (Map row : rows) {
				bean = new CommonUtilityBean();
				bean.setText((String) row.get("text"));
				bean.setId((String) row.get("id"));
				lCommonUtilityBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSLot", e);
		}
		return lCommonUtilityBean;
	}
	
	
	@Override
	public List<CommonUtilityBean> getSurchargePort() {
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUR_PORT,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeData() {
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.sGetSubAccountList,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeDataALL() { //GL
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.sGetSubAccountList_ALL,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}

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
	}

	@Override
	public List<CommonUtilityBean> getEmployeeList() {
		List<CommonUtilityBean> lEmployeeList = new ArrayList<>();
		try {

			lEmployeeList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_EMPLOYEE_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in lEmployeeList", e);
		}
		return lEmployeeList;
	}

	@Override
	public List<CommonUtilityBean> getPortList() {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAgent = userDetails.isAgent();
		try {
			
			if(userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().trim().isEmpty() && !userDetails.getUserPortStr().equals("''") && isAgent){
			lPortList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_USER_PORT+" and port_code in ("+userDetails.getUserPortStr()+") order by PORT_CODE asc", new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}else{
				if (userDetails.getUserId().equalsIgnoreCase("E668")) {
					lPortList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_PORT_FOR_AGENCY_DEPT, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				} else {
					lPortList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_PORT, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				}
			}
			
			auditLogDao.auditLogForInsertList(new Object(), "F3621", "", "LIST");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortList", e);
		}
		return lPortList;
	}
	
	@Override
	public List<CommonUtilityBean> getPortISO_portList() {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {

			lPortList = jdbcTemplate.query(CommonUtilityQueryUtil.getPortISO_portList, new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortISO_portList", e);
		}
		return lPortList;
	}
	
	@Override
	public List<CommonUtilityBean> getPortISoCodeList() {
		List<CommonUtilityBean> lPortList = new ArrayList<>();
		try {

			lPortList = jdbcTemplate.query(CommonUtilityQueryUtil.getPortISoCodeList, new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortISoCodeList", e);
		}
		return lPortList;
	}

	@Override
	public List<CommonUtilityBean> getDepartmentList() {
		List<CommonUtilityBean> lDepartmentList = new ArrayList<>();
		try {

			lDepartmentList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_DEPARTMENT_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getDepartmentList", e);
		}
		return lDepartmentList;
	}

	@Override
	public List<CommonUtilityBean> getAgentList() {
		List<CommonUtilityBean> lAgentList = new ArrayList<>();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (!"E294".equals(userId) || !"E1419".equals(userId)) {
				lAgentList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_AGENT_LIST,
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			} else {
				lAgentList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_AGENT_LIST_FOR_AGENT_LOGIN,
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAgentList", e);
		}
		return lAgentList;
	}

	@Override
	public List<CommonUtilityBean> getCountryList() {
		List<CommonUtilityBean> lCountryList = new ArrayList<>();
		try {

			lCountryList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_COUNTRY_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCountryList", e);
		}
		return lCountryList;
	}

	@Override
	public List<CommonUtilityBean> getDesignationList() {
		List<CommonUtilityBean> lDesignationList = new ArrayList<>();
		try {

			lDesignationList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_DESIGNATION_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getDesignationList", e);
		}
		return lDesignationList;
	}

	@Override
	public List<CommonUtilityBean> getCustomerList() {
		List<CommonUtilityBean> lCustomerList = new ArrayList<>();
		try {

			lCustomerList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_CUSTOMER_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getDesignationList", e);
		}
		return lCustomerList;
	}
	
	@Override
	public List<CommonUtilityBean> getQuotationList() {
		List<CommonUtilityBean> lQuotationList = new ArrayList<>();
		try {

			lQuotationList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_QUOTATION_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getDesignationList", e);
		}
		return lQuotationList;
	} 

	@Override
	public double getExchangeRate(String currencyCode) {
		double dExchangeRate = 1.0;
		try {
			dExchangeRate = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_EXCHANGE_RATE, Double.class, currencyCode, currencyCode);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return dExchangeRate;
	}

	@Override
	public double getDefaultExchangeRate(String currencyCode) {
		double dExchangeRate = 1.0;
		try {
			dExchangeRate = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET__DEFAULT_EXCHANGE_RATE, Double.class, currencyCode);
		} catch (DataAccessException e) {
			dExchangeRate = 1.0;
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return dExchangeRate;
	}
	
	@Override
	public double getDatebasedExchangeRate(String currencyCode,String invoicedate) {
		double dExchangeRate = 1.0;
		try { 
			dExchangeRate = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET__DATEBASED_EXCHANGE_RATE, Double.class, currencyCode,invoicedate);
		} catch (DataAccessException e) {
			dExchangeRate = 1.0;
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return dExchangeRate;
	}
	

	@Override
	public List<CommonUtilityBean> getVesselList() {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VESSEL_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return vesselList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselList;
	}
	
	@Override
	public List<CommonUtilityBean> getBargeVoyageList() {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_BARGE_VOYAGE_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return vesselList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselList;
	}
	
	@Override
	public List<CommonUtilityBean> getVesselListcredit() {
		List<CommonUtilityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VESSEL_LIST_CREDIT,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return vesselList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselList;
	}

	@Override
	public List<CommonUtilityBean> getSectorList() {
		List<CommonUtilityBean> sectorlist = new ArrayList<>();
		try {
			sectorlist = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SECTOR_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return sectorlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return sectorlist;
	}
	
	@Override
	public List<CommonUtilityBean> getSectorListCredit() {
		List<CommonUtilityBean> sectorlist = new ArrayList<>();
		try {
			sectorlist = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SECTOR_LIST_CREDIT,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return sectorlist;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return sectorlist;
	}
	

	@Override
	public List<CommonUtilityBean> getVoyageList() {
		List<CommonUtilityBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VOYAGE_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return voyageList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return voyageList;
	}

	@Override
	public List<CommonUtilityBean> getSupplierList() {
		List<CommonUtilityBean> supplierList = new ArrayList<>();
		try {
			supplierList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUPPLIER_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return supplierList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return supplierList;
	}

	@Override
	public List<CommonUtilityBean> getCompanyList() {
		List<CommonUtilityBean> companyList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			companyList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_COMPANY_LIST, new Object[] { userId },
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return companyList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return companyList;
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		String sCompanyCurrency = "";
		try {
			sCompanyCurrency = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_COMPANY_CURRENCY, new Object[] { sCompanyCode }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}

		return sCompanyCurrency;
	}

	@Override
	public List<CommonUtilityBean> getAccountSgList(String sSubGroupCode) {
		List<CommonUtilityBean> lAccountsSgList = new ArrayList<>();
		try {
			lAccountsSgList = jdbcTemplate.query(CommonUtilityQueryUtil.sGetAccountSgList, new Object[] { sSubGroupCode },
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GetlAttributeList", e);
		}
		return lAccountsSgList;
	}
//only payers
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtors() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
	//only payers
		@Override
		public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsALL() { //GL
			List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
			try {
				lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_ALL,
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));

			} catch (DataAccessException e) {
				//LOGGER.error("Error in getAccountHeadData", e);
			}
			return lCommonUtilityBean;
		}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeCreditors() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_CREDITORS,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeCreditorsALL() { //GL
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_CREDITORS_ALL,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public boolean checkUniqueNameExists(String value, String fieldName, String screenName) {
		boolean isSuccess = false;
		int count = 0;
		try {
			if (screenName.equalsIgnoreCase("currency")) {// CurrencyScreen
				if (fieldName.equalsIgnoreCase("currencyCode")) {
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_CURRENCY_CODE_EXISTS, new Object[] { value }, Integer.class);
					if (count > 0)
						isSuccess = true;
				} else if (fieldName.equalsIgnoreCase("currencyName")) {
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_CURRENCY_NAME_EXISTS, new Object[] { value }, Integer.class);
					if (count > 0)
						isSuccess = true;
				}
			} else if (screenName.equalsIgnoreCase("accountHeadMaster")) { // AccountHeadScreen
				if (fieldName.equalsIgnoreCase("accountHeadName")) {
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_ACCOUNT_HEAD_NAME_EXISTS, new Object[] { value }, Integer.class);
					if (count > 0)
						isSuccess = true;
				}
			} else if (screenName.equalsIgnoreCase("subGroupAcctMaster")) { // SubGroupAcctScreen
				if (fieldName.equalsIgnoreCase("subGroupName")) {
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_SUB_GROUP_ACCT_NAME_EXISTS, new Object[] { value },
							Integer.class);
					if (count > 0)
						isSuccess = true;
				}
			} else if (screenName.equalsIgnoreCase("customerMaster")) { // customerScreen
				if (fieldName.equalsIgnoreCase("customerName")) {
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_CUSTOMER_NAME_EXISTS, new Object[] { value }, Integer.class);
					if (count > 0)
						isSuccess = true;
				}
			} else if (screenName.equalsIgnoreCase("cashAndBankMaster")) { // CashAndBankScreen
				if (fieldName.equalsIgnoreCase("bankName")) {
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_CASHBANK_NAME_EXISTS, new Object[] { value }, Integer.class);
					if (count > 0)
						isSuccess = true;
				}
			} else if (screenName.equalsIgnoreCase("consigneeMaster")) { // consigneeMasterScreen
				if (fieldName.equalsIgnoreCase("consigneeName")) {
					System.out.println("fieldName:::::::::CONSIGNEE::::::::::::" + fieldName);
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_CONSIGNEE_NAME_EXISTS, new Object[] { value }, Integer.class);
					System.out.println("count:::::::::CONSIGNEE::::::::::::" + count);
					if (count > 0)
						isSuccess = true;
				}
			} else if (screenName.equalsIgnoreCase("leadMaster")) {
				if (fieldName.equalsIgnoreCase("leadName")) {
					count = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CHECK_LEAD_NAME_EXISTS, new Object[] { value }, Integer.class);
					if (count > 0)
						isSuccess = true;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<CommonUtilityBean> getCostCentreList() {
		List<CommonUtilityBean> lCostCenterList = new ArrayList<>();
		try {
			lCostCenterList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_COST_CENTRE_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GetlAttributeList", e);
		}
		return lCostCenterList;
	}

	@Override
	public List<AttributeBean> getSurveyorList() {
		List<AttributeBean> surveyorList = new ArrayList<>();
		try {
			surveyorList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SURVEYOR_LIST,
					new BeanPropertyRowMapper<>(AttributeBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return surveyorList;
	}

	@Override
	public List<CommonUtilityBean> getCompanyLocationList() {
		List<CommonUtilityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_COMPANY_LOCATION_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return companyList;
	}
	
	@Override
	public List<CommonUtilityBean> getCompanyLocationListForBunker() {
		List<CommonUtilityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(CommonUtilityQueryUtil.getCompanyLocationListForBunker,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get getCompanyLocationListForBunker", e);
		}
		return companyList;
	}

	@Override
	public List<CommonUtilityBean> getStaffListForAdvances(String companyCode) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			if (companyCode.equalsIgnoreCase("C0001")) {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_STAFF_LIST_FDR,new Object[]{},
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}else{
				lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_STAFF_LIST,new Object[]{companyCode},
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
	
	@Override
	public List<CommonUtilityBean> getStaffListForAdvancesALL(String companyCode) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			if (companyCode.equalsIgnoreCase("C0001")) {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_STAFF_LIST_FDR_ALL,new Object[]{},
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}else{
				lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_STAFF_LIST_ALL,new Object[]{companyCode},
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCP() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_CUSTOMER_ONLY,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
		


	}
	
	//getonlySupplier
	
	@Override
	public List<CommonUtilityBean> getonlySupplier() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.getonlySupplier,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	

	}

	@Override
	public List<CommonUtilityBean> getonlypayer() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.getonlyPayer,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	

	}
	
	@Override
	public List<CommonUtilityBean> getonlypayerForJV() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.jv_payer,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	

	}
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR1() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
		
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY1,
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
	
	
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if(userDetails.isAgent()){
				if ("E805".equals(userId)) {
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_PAYER_BASED_ON_AGENT_ELDHO,new Object[]{userId},
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));				
				} else {
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY,
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				}
			}else{
				if (!"E285".equals(userId)) {
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY,
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				} else {
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBACCOUNT_TRADE_DEBTORS_CUSTOMER_ONLY,
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				}
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List<CommonUtilityBean> getPayerGroup() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if(userDetails.isAgent()){
			 
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_PAYER_Group_BASED_ON_AGENT,new Object[]{userId},
						new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}else{
					lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_PAYER_Group,
							new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public CommonUtilityBean getVesselService(String sVoyageCode) {

		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_VESSEL_SERVICE, new Object[] {sVoyageCode,sVoyageCode},
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (Exception e) {
			//LOGGER.error("Error in getAccountHeadData", e);
			e.printStackTrace();
		}
		return objCommonUtilityBean;
	}
	
	@Override
	public CommonUtilityBean getVesselServiceCredit(String sVoyageCode) {

		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try {
			objCommonUtilityBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_VESSEL_SERVICE_CREDIT, new Object[] {sVoyageCode,sVoyageCode},
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (Exception e) {
			//LOGGER.error("Error in getAccountHeadData", e);
			e.printStackTrace();
		}
		return objCommonUtilityBean;
	}
	
	

	@Override
	public List<CommonUtilityBean> getassetList() {
		List<CommonUtilityBean> lAssetList = new ArrayList<>();
		try {
			lAssetList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_ASSET_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lAssetList;
	}

	@Override
	public List<CommonUtilityBean> getJvPartnerAccount() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_JV_PARTNER_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<PurchaseInvoiceListBean> getAgentAccountList() {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> acctDrpDwn = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.AGENT_ACCOUNT_ACCESS);
			for (Map row : rows) {
				PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
				bean.setId((String) row.get("accountHeadCode"));
				bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
				bean.setAccountHeadCode((String) row.get("accountHeadCode"));
				bean.setAccountHeadName((String) row.get("accountHeadName"));
				bean.setCurrency((String) row.get("currency"));
				if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
					bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
				}
				acctDrpDwn.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get agent account List", e);
		}
		return acctDrpDwn;
	}

	@Override
	public CommonUtilityBean getExchangeRateWithCurrency(String currencyCode) {
		CommonUtilityBean objBean = new CommonUtilityBean();
		double dExchangeRate = 1.0;
		try {
			objBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_EXCHANGE_RATE_WITH_CURR, new Object[]{currencyCode}, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			objBean.setSuccess(true);
		} catch (DataAccessException e) {
			objBean.setSuccess(false);
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return objBean;
	}

	
	@Override
	public CommonUtilityBean getExchangeRateWithCurrencyBySailingDate(String currencyCode, String sailingDate) {
		CommonUtilityBean objBean = new CommonUtilityBean();
		try {
			objBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_EXCHANGE_RATE_BY_SAILING_DATE, new Object[]{currencyCode,sailingDate}, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			objBean.setSuccess(true);
		} catch (DataAccessException e) {
			objBean.setSuccess(false);
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return objBean;
	}
	
	@Override
	public CommonUtilityBean getExchangeRateWithCurrencyByMaxDate(String currencyCode) {
		CommonUtilityBean objBean = new CommonUtilityBean();
		try {
			objBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_EXCHANGE_RATE_BY_MAX_DATE, new Object[]{currencyCode,currencyCode}, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			objBean.setSuccess(true);
		} catch (DataAccessException e) {
			objBean.setSuccess(false);
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return objBean;
	}

	
	@Override
	public List<CommonUtilityBean> getSectorBasedVessel(String sectorCode) {
		List<CommonUtilityBean> vesselList=new ArrayList<>();
		vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SERVICE_ON_VESSEL,new Object[]{sectorCode},new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return vesselList;
	}

	@Override
	public CommonUtilityBean getSupplierCurrency(String supplierCode) {
		CommonUtilityBean objBean = new CommonUtilityBean();
		
		try {
			objBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_SUPPLIER_CURRENCY, new Object[]{supplierCode}, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			objBean.setSuccess(true);
		} catch (DataAccessException e) {
			objBean.setSuccess(false);
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return objBean;
	}


	@Override
	public List<CommonUtilityBean> getSupplierListWthAcctCode() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUPPLIER_LIST_WITH_ACCOUNTCODE,
			new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return lCommonUtilityBean;
	}
	
	@Override
	public List<LoadingSummaryBean> getCustDropDownList() {
		List<LoadingSummaryBean> alResultVoyageList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.getCustomer);
			for (Map<String, Object> row : rows) {
				objbean = new LoadingSummaryBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVoyageList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSlotList", e);
		}

		return alResultVoyageList;
	}


	@Override
	public String getserviceBasedLocation(String voyageId) {
		String serviceLocation="";
		try{
			serviceLocation = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_SERVICE_LOCATION_NAME,new Object[] { voyageId },String.class);
		}catch(DataAccessException empty){
			serviceLocation = "";
		}
		return serviceLocation;
	}
	@Override
	public List<CommonUtilityBean> getSectorWiseCompany() {
		List<CommonUtilityBean>	lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_COMPANY_WISE_SECTOR,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getVessel() {
		List<CommonUtilityBean>	vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.vessel_list,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return vesselList;
	}

	@Override
	public List<CommonUtilityBean> getStaffList() {
		List<CommonUtilityBean>	staffList = jdbcTemplate.query(CommonUtilityQueryUtil.staff_list,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return staffList;
	}


	@Override
	public List<CommonUtilityBean> getVendorList() {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.vendor_list,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}
	
	@Override
	public List<CommonUtilityBean> getVendorListALL() { //Gl
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.vendor_list_ALL,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}
	
	@Override
	public List<CommonUtilityBean> getVatTypeList(String company) {
		List vendorList = new ArrayList();

		if(company.equalsIgnoreCase("C0029") || company.equalsIgnoreCase("C0033")){
		vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VAT_TYPE_MALAYSIAN,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}else{
			vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VAT_TYPE,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}
	return vendorList;
	}
	
	@Override
	public List<CommonUtilityBean> getVatPercList(String company) {
		List vendorList = new ArrayList();
		if(company.equalsIgnoreCase("C0029") || company.equalsIgnoreCase("C0033")){
		vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VAT_MALAIYSIAN_PERC,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}else{
	  vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VAT_PERC,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}
	return vendorList;
	}
	
	@Override
	public List<CommonUtilityBean> getVoyageService(String sServiceId) {
 
		List<CommonUtilityBean>	objCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VOYAGE_SERVICE, new Object[] { sServiceId },
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

	 
		return objCommonUtilityBean;
	}
	@Override
	public CommonUtilityBean getCost(String voyage) { 

		CommonUtilityBean objBean = new CommonUtilityBean();
		
		try {
			
			String GET_CHARTER_BUNKER_PORT_COST= " select null_or_empty(sum(charter_hire_cost::double precision),0) as charterhirecost,"
					+ "null_or_empty(sum(fo_bunker_consumption_cost::double precision),0) as bunkercost,null_or_empty((select sum(AMT_USD)"
					+ " from PORT_TARIFF_HDR where VOYAGE_ID in ("+voyage+")),0) as portcharges from voyage_details where  voyage  in ("+voyage+")";
			objBean = jdbcTemplate.queryForObject(GET_CHARTER_BUNKER_PORT_COST,   new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			objBean.setSuccess(true);
		} catch (DataAccessException e) {
			objBean.setSuccess(false);
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return objBean;
 
	}
	
	@Override
	public String getpayerToCode(String invoiceToShort) {

		try {
			if(invoiceToShort!=null && !CommonExcelUtils.isEmpty(invoiceToShort)){
				int i =0;
				i = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_invoiceCodeCount, new Object[] { invoiceToShort },Integer.class);
				
				if(i > 0){
					Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_invoiceCode, new Object[] { invoiceToShort });
					invoiceToShort = (String) bookingReq.get("invoiceTo");
					
				}else{
					invoiceToShort = "";
				}
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return invoiceToShort;

	}
	@Override
	public List<CommonUtilityBean> getVatAccountList() {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.VAT_ACCOUNT_LIST,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}


	@Override
	public List<CommonUtilityBean> getSubslotPayer() {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SUBSLOT_PAYER_MAP,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}
	
	@Override
	public String getCompanyByVoyage(String voyage) {
		String cmpny = "";
		try {
			if(voyage!=null && !CommonExcelUtils.isEmpty(voyage)){
				Map bookingReq = jdbcTemplate.queryForMap(CommonUtilityQueryUtil.GET_SECTOR, new Object[] { voyage });
				cmpny = (String) bookingReq.get("company_wise");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return cmpny;

	}
	
	@Override
	public List<CommonUtilityBean> getVatAccountListInv(String company,String currency) {
		List vendorList = new ArrayList();
		if((company.equalsIgnoreCase("C0029") && currency.equalsIgnoreCase("MYR")) || (company.equalsIgnoreCase("C0033") && currency.equalsIgnoreCase("MYR"))){
	vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.VAT_ACCOUNT_LIST_INV_MALASIYAN_CURRENCY,new Object[] { currency },
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}else{
	vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.VAT_ACCOUNT_LIST_INV,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}
	return vendorList;
	}
	
	
	@Override
	public List<CommonUtilityBean> getAccountHeadDataCN() {
		List lCommonUtilityBean = new ArrayList();
		CommonUtilityBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetAccountHeadListCN);

			for (Map row : rows) {
				bean = new CommonUtilityBean();
				bean.setText((String) row.get("ACCT_HEAD_NAME"));
				bean.setId((String) row.get("ACCT_HEAD_CODE"));
				bean.setAccountHeadName((String) row.get("ACCT_HEAD_NAME"));
				bean.setAccountHeadCode((String) row.get("ACCT_HEAD_CODE"));
				bean.setCurrencyCode((String) row.get("ACCT_CURRENCY"));
				double exgRate = (Double) row.get("EXCHANGE_RATE");
				bean.setExchangeRate(exgRate);

				lCommonUtilityBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}


	@Override
	public CommonUtilityBean getTrademailid(TradeNotice tradeNotice) {
		CommonUtilityBean bean = new CommonUtilityBean();
		try {
			String mailid="";
			String query="select array_to_string(array_agg(distinct null_or_empty(mail_id,'')), ',') as  mail_id from email_bank where 1=1 and mlo_active not in ('N') ";
			if(!checkData(tradeNotice.getCustcategory()).isEmpty()){
				query=query+" and customer_category in ('"+tradeNotice.getCustcategory()+"')";
			}if(!checkData(tradeNotice.getCustomer()).isEmpty()){
				query=query+" and customer_name  in ('"+tradeNotice.getCustomer()+"')";
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				mailid=	String.valueOf(row.get("mail_id"));
			}
			bean.setEmailid(checkData(mailid));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return bean;
	}
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value =="null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}


	@Override
	public List<CommonUtilityBean> getCompVoyageDash() {
		List<CommonUtilityBean>	list =new ArrayList<>();
		try {
			list = jdbcTemplate.query(CommonUtilityQueryUtil.GET_CLOSED_VOYAGES,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		
		} catch (Exception e) {
			e.printStackTrace();
 		}
		return list;
	}


	@Override
	public List<CommonUtilityBean> getVoyageListStack() {
		List<CommonUtilityBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VOYAGE_STACK_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			return voyageList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return voyageList;
	}


	@Override
	public List<CommonUtilityBean> tradecreditorslist() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.getonlySupplier,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountHeadData", e);
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public PendingBlResultBean getPortByVoyage(String voyageId) {
		PendingBlResultBean resultBean = new PendingBlResultBean();
		List<SelectivityBean> portList = new ArrayList<>();
		List<SelectivityBean> portList1 = new ArrayList<>();

		try {
			for (String svoyageId : voyageId.split(",")) {
				List<Map<String, Object>> rows;
					rows	 = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetPort, svoyageId);

				for (Map row : rows) {
					SelectivityBean objSelectivityBean = new SelectivityBean();
					objSelectivityBean.setId((String) row.get("id"));
					objSelectivityBean.setText((String) row.get("text"));
					portList.add(objSelectivityBean);
				}
				
				List<Map<String, Object>> rows1;
				rows1	 = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetVoyage, svoyageId);

			for (Map row1 : rows1) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId((String) row1.get("id"));
				objSelectivityBean.setText((String) row1.get("text"));
				portList1.add(objSelectivityBean);
			}
			}
			resultBean.setPortList(portList);
			resultBean.setVoyagebasedportList(portList1);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}
	
	@Override
	public PendingBlResultBean getPortByVoyageISO(String voyageId) {

	    PendingBlResultBean resultBean = new PendingBlResultBean();
	    List<SelectivityBean> portList = new ArrayList<>();

	    try {
	        for (String svoyageId : voyageId.split(",")) {

	            List<Map<String, Object>> rows =
	                jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetPortISOByVoyage, svoyageId);

	            for (Map row : rows) {
	                SelectivityBean obj = new SelectivityBean();
	                obj.setId((String) row.get("id"));
	                obj.setText((String) row.get("text"));
	                portList.add(obj);
	            }
	        }

	        resultBean.setPortList(portList);

	    } catch (Exception e) {
	    }

	    return resultBean;
	}
	
	
	@Override
	public CommonUtilityResultBean getPortByIso(String iso) {
		CommonUtilityResultBean resultBean = new CommonUtilityResultBean();
		List<SelectivityBean> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_PORT_BY_ISO, new BeanPropertyRowMapper<>(
					SelectivityBean.class),iso);
			resultBean.setSelectList(portList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public PendingBlResultBean getPortwithoutseqByVoyage(String voyageId) {
		PendingBlResultBean resultBean = new PendingBlResultBean();
		List<SelectivityBean> portList = new ArrayList<>();

		try {
			for (String svoyageId : voyageId.split(",")) {
				List<Map<String, Object>> rows;
					rows	 = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetPort_without_port_seq, svoyageId);

				for (Map row : rows) {
					SelectivityBean objSelectivityBean = new SelectivityBean();
					objSelectivityBean.setId((String) row.get("id"));
					objSelectivityBean.setText((String) row.get("text"));
					portList.add(objSelectivityBean);
				}
			}
			resultBean.setPortList(portList);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}
	
	@Override
	public PendingBlResultBean getPortwithoutseqByVoyageCredit(String voyageId) {
		PendingBlResultBean resultBean = new PendingBlResultBean();
		List<SelectivityBean> portList = new ArrayList<>();

		try { 
			for (String svoyageId : voyageId.split(",")) {
				List<Map<String, Object>> rows;
					rows	 = jdbcTemplate.queryForList(CommonUtilityQueryUtil.sGetPort_without_port_seq_credit, svoyageId,svoyageId);
 
				for (Map row : rows)  {
					SelectivityBean objSelectivityBean = new SelectivityBean();
					objSelectivityBean.setId((String) row.get("id"));
					objSelectivityBean.setText((String) row.get("text"));
					portList.add(objSelectivityBean);
				}
			}
			resultBean.setPortList(portList);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}
	
	

	@Override
	public List<CommonUtilityBean> getPayerByCode(String payerCode) {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(CommonUtilityQueryUtil.Payer_acct_hd_byCode,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class),payerCode);
	return vendorList;
	}
	
	@Override
	public List<SelectivityBean> getVslOptrList(){
		List<SelectivityBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(CommonUtilityQueryUtil.SELECT_VSL_OPTR, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mloList;
	}
	
	
@Override
public List<AllocatedInvoiceListBean> getAllocatedInvoicelist(AllocatedInvoiceListBean invoicelist) {
		
		List<AllocatedInvoiceListBean> listbean = new ArrayList<>();
		try{
			if (invoicelist.getInvoiceType() == 1){
			
			listbean = jdbcTemplate.query(CommonUtilityQueryUtil.Bank_Receipt,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(AllocatedInvoiceListBean.class));
			}
			else if(invoicelist.getInvoiceType() == 2){
				listbean = jdbcTemplate.query(CommonUtilityQueryUtil.Bank_Payment,new Object[] {invoicelist.getInvoiceNo()}, new BeanPropertyRowMapper<>(AllocatedInvoiceListBean.class));
			}
		 
				
		
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				AllocatedInvoiceListBean beanLog = new AllocatedInvoiceListBean();
				auditLogDao.auditLogForInsertList(beanLog,"F3646","","SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return listbean;
	}
	

@Override
public CommonUtilityBean reverseValidation(CommonUtilityBean commonUtilityBean){
	CommonUtilityBean bean = new CommonUtilityBean();
	try {
		String query="  select * from sp_reverse_voucher_validation ('"+commonUtilityBean.getVoucherno()+"','"+commonUtilityBean.getVoucherdt()+"','"+commonUtilityBean.getVouchertype()+"') ";
		 
		String val = jdbcTemplate.queryForObject(query,	String.class);
		bean.setSuccess(true);
	} catch (Exception e) {
		e.printStackTrace();
		if (e.getCause() != null) {
			String exce = e.getCause().toString();
			bean.setMessage(exce.replace("org.postgresql.util.PSQLException: ERROR:", " "));
			bean.setSuccess(false);
		}
	}
	return bean;
}
	
@Override
public List<CommonUtilityBean> getCompanyList(String formCode) {
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	List<CommonUtilityBean> lCompanyList = new ArrayList<>();
	try {
		lCompanyList = jdbcTemplate.query(CommonUtilityQueryUtil.GETCOMPANYUSERLIST, new Object[] { formCode, userId },
				new BeanPropertyRowMapper<>(CommonUtilityBean.class)); 

	} catch (DataAccessException e) {
		//LOGGER.error("Error in Port LIST", e);
	}
	return lCompanyList;
}

@Override
public List<CommonUtilityBean> getUserListByVouchersCreated( ) {
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	List<CommonUtilityBean> lUserList = new ArrayList<>();
	try {
		lUserList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_UserList_from_voucher, new Object[] { },
				new BeanPropertyRowMapper<>(CommonUtilityBean.class)); 

	} catch ( Exception e) {
		e.printStackTrace();
	}
	return lUserList;
}


@Override
public List<CommonUtilityBean> getVoucherTypeList() {
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	List<CommonUtilityBean> lVoucherList = new ArrayList<>();
	try {
		lVoucherList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_voucher_type_LIST, new Object[] {},
				new BeanPropertyRowMapper<>(CommonUtilityBean.class)); 

	} catch ( Exception e) {
		e.printStackTrace();
	}
	return lVoucherList;
}

@Override
public List<CommonUtilityBean> getDeptList() {
	List<CommonUtilityBean> lDeptList = new ArrayList<>();
	try {
		lDeptList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_DeptList, new Object[] {},
				new BeanPropertyRowMapper<>(CommonUtilityBean.class)); 

	} catch ( Exception e) {
		e.printStackTrace();
	}
	return lDeptList;
}

@Override
public CommonUtilityResultBean getUserEntryReport(CommonUtilityBean commonUtilityBean) {
	CommonUtilityResultBean objCommonUtilityResultBean = new CommonUtilityResultBean();
	List<CommonUtilityBean> tempList = new ArrayList<>();
	List<CommonUtilityBean> lformat1= new ArrayList<>();
	List<CommonUtilityBean> lformat2 = new ArrayList<>();
	try {
		
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Calendar cal = Calendar.getInstance();
        Date date = cal.getTime();
        String todaysdate = dateFormat.format(date);
         System.out.println("Today's date : " + todaysdate);
         
		if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commonUtilityBean.getCompanycode()))) {
			commonUtilityBean.setCompanycode("C0001");
		}
		if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commonUtilityBean.getFromDate()))) {
			commonUtilityBean.setFromDate(todaysdate);
		}
		if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commonUtilityBean.getToDate()))) {
			commonUtilityBean.setToDate(todaysdate);
		}
		
		tempList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_FORMAT1_DATA(commonUtilityBean), new Object[] {},
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		
		String preEmp="";
		Integer total=0;
		CommonUtilityBean objCommonUtilityBean=new CommonUtilityBean();
		for(CommonUtilityBean objlist:tempList) {
			
			if(!preEmp.equalsIgnoreCase(objlist.getCreatedby()) && !"".equalsIgnoreCase(preEmp)) {
 				objCommonUtilityBean=new CommonUtilityBean();
				objCommonUtilityBean.setVouchertype("Total");
				objCommonUtilityBean.setCreatedby(preEmp);
				objCommonUtilityBean.setVouchercount(total);
				
				total=0;
				lformat1.add(objCommonUtilityBean);
			}
			objCommonUtilityBean=new CommonUtilityBean();
			objCommonUtilityBean.setVouchertype(objlist.getVouchertype());
			objCommonUtilityBean.setCreatedby(objlist.getCreatedby());
			objCommonUtilityBean.setVouchercount(objlist.getVouchercount());
	 
			total=total+objlist.getVouchercount();
			preEmp=objlist.getCreatedby();
			 
			lformat1.add(objCommonUtilityBean);
		}
		objCommonUtilityBean=new CommonUtilityBean();
		objCommonUtilityBean.setVouchertype("Total");
		objCommonUtilityBean.setCreatedby(preEmp);
		objCommonUtilityBean.setVouchercount(total);
		
		total=0;
		lformat1.add(objCommonUtilityBean);
		
		lformat2 = jdbcTemplate.query(CommonUtilityQueryUtil.GET_FORMAT2_DATA(commonUtilityBean), new Object[] {},
				new BeanPropertyRowMapper<>(CommonUtilityBean.class)); 

		objCommonUtilityResultBean.setlCommonUtilityBean(lformat1);
		objCommonUtilityResultBean.setlCommonUtilityBean1(lformat2);
	} catch ( Exception e) {
		e.printStackTrace();
	}
	return objCommonUtilityResultBean;
}

	
@Override
public List<CommonUtilityBean> getVoyageListNew() {
	List<CommonUtilityBean> voyageList = new ArrayList<>();
	try {
		voyageList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VOYAGE_LIST_NEW,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return voyageList;
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Voyage List", e);
	}
	return voyageList;
}


@Override
public List<CommonUtilityBean> getBankAcct() {
	List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
	
	lCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_BANK_ACCOUNTCODE,
		new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return lCommonUtilityBean;
}


@Override
public List<CommonUtilityBean> getSectorByPort(String port) {
	List lCommonUtilityBean = new ArrayList();
	try {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.serviceIdandNameByPort,new Object[]{port});

		for (Map row : rows) {
			CommonUtilityBean bean = new CommonUtilityBean();
			bean.setId((String) row.get("sector_code"));
			bean.setText((String) row.get("sector_code")+"-"+(String) row.get("sector_name"));
			bean.setSectorCode((String) row.get("sector_code"));
			bean.setSectorName((String) row.get("sector_name"));
			bean.setBaseCompany((String) row.get("sec_company_code"));
			lCommonUtilityBean.add(bean);

		}

	} catch (DataAccessException e) {
		//LOGGER.error("Error in getPort", e);
	}
	return lCommonUtilityBean;
}

@Override
public List<SelectivityBean> getFormList(String form) {
	// TODO Auto-generated method stub
	List<SelectivityBean> lFormListt = new ArrayList();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	try {
		
		String Query = "select distinct form_name as text, form_url as id from form_master_new fmn left join form_property fp on fp.form_code = fmn.form_code "
				+ " where form_property_id in (select form_property_id from user_rights_new urn  left join company_user cu on cu.company_user_id =  urn.company_user_id "
				+ " where cu.user_id = '"+ userDetails.getUserId() +"') and form_name ilike '%"+form+"%' and is_active = 'Y' and is_parent not in ('Y') ";
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);

		for (Map row : rows) {
			SelectivityBean bean = new SelectivityBean();
			bean.setId((String) row.get("id"));
			bean.setText((String) row.get("text"));
			lFormListt.add(bean);

		}

	} catch (DataAccessException e) {
		e.printStackTrace();
		//LOGGER.error("Error in getPort", e);
	}
	return lFormListt;
}


@Override
public List<SelectivityBean> portPairListByVoyage(String voyageCode) {
	List<SelectivityBean> portPairList = new ArrayList<>();
	try {
		portPairList = jdbcTemplate.query(CommonUtilityQueryUtil.portPairList_by_voyage,new Object[] { voyageCode, voyageCode }, new BeanPropertyRowMapper<>(
				SelectivityBean.class));
	} catch (Exception e) {
		e.printStackTrace();
	}
	return portPairList;
}

@Override
public List<CommonUtilityBean> getVoyageServiceSwap(String service,String refId) {
	// TODO Auto-generated method stub
	List<CommonUtilityBean> objCommonUtilityBean = new ArrayList<>();
	try {
	
//		if(refId.equalsIgnoreCase("MARSALINER")) {
		objCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VOYAGE_SERVICE_SWAP_GFS, new Object[] { service,refId},
			new BeanPropertyRowMapper<>(CommonUtilityBean.class));
//		}else {
//			objCommonUtilityBean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_VOYAGE_SERVICE_SWAP_NONGFS, new Object[] { service },
//					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
//		}
	}catch(Exception e) {
		e.printStackTrace();
	}

	return objCommonUtilityBean;
}


@Override
public List<CommonUtilityBean> SectorBasedVesselSwap(String sectorCode) {
	List<CommonUtilityBean> vesselList=new ArrayList<>();
	vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_SERVICE_ON_VESSEL_SWAP,new Object[]{sectorCode},new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vesselList;
}


@Override
public List<CommonUtilityBean> getSectorForSwap(String swapId) {
	// TODO Auto-generated method stub
	List lCommonUtilityBean = new ArrayList();
	try {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.getSectorForSwapGFS,swapId);

		for (Map row : rows) {
			CommonUtilityBean bean = new CommonUtilityBean();
			bean.setId((String) row.get("gfs_sector"));
			bean.setText((String) row.get("gfs_sector")+"-"+(String) row.get("sector_name"));
			lCommonUtilityBean.add(bean);

		}

	} catch (DataAccessException e) {
		//LOGGER.error("Error in getPort", e);
	}
	return lCommonUtilityBean;
}


@Override
public List<CommonUtilityBean> getSectorForNONGFSSwap(String swapId) {
	// TODO Auto-generated method stub
	List lCommonUtilityBean = new ArrayList();
	try {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.getSectorForSwapNONGFS,swapId);

		for (Map row : rows) {
			CommonUtilityBean bean = new CommonUtilityBean();
			bean.setId((String) row.get("non_gfs_sector"));
			bean.setText((String) row.get("non_gfs_sector")+"-"+(String) row.get("sector_name"));
			lCommonUtilityBean.add(bean);

		}

	} catch (DataAccessException e) {
		//LOGGER.error("Error in getPort", e);
	}
	return lCommonUtilityBean;
}


@Override
public CommonUtilityBean getPayerCurrency(String payercode) {
	CommonUtilityBean objBean = new CommonUtilityBean();
	try {
		objBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.getPayerCurrency, new Object[]{payercode}, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		objBean.setSuccess(true);
	} catch (DataAccessException e) {
		objBean.setSuccess(false);
		//LOGGER.error("Error in Get currencyCode List", e);
	}
	return objBean;
}


@Override
public List<CommonUtilityBean> getBothVesselList() {
	List<CommonUtilityBean> vesselList = new ArrayList<>();
	try {
		vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_BOTH_VESSEL_LIST,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return vesselList;
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Voyage List", e);
	}
	return vesselList;
}

@Override
public List<CommonUtilityBean> getBothVesselListCompany(String CompanyCode) {
	List<CommonUtilityBean> vesselList = new ArrayList<>();
	try {
		if(CompanyCode.contains("C0032")){
		vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_BOTH_VESSEL_LIST,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}else{
			vesselList = jdbcTemplate.query(CommonUtilityQueryUtil.GET_BOTH_VESSEL_LIST_COMPANY,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}
		return vesselList;
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Voyage List", e);
	}
	return vesselList;
}


@Override
public List<CommonUtilityBean> getBothSectorList() {
	List<CommonUtilityBean> sectorlist = new ArrayList<>();
	try {
		sectorlist = jdbcTemplate.query(CommonUtilityQueryUtil.GET_BOTH_SECTOR_LIST,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return sectorlist;
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Voyage List", e);
	}
	return sectorlist;
}


@Override
public List<CommonUtilityBean> getSectorBasedVesselList(String service) {
	// TODO Auto-generated method stub
	List<CommonUtilityBean> llist = new ArrayList<>();
	try {
		llist = jdbcTemplate.query(CommonUtilityQueryUtil.getSectorBasedVesselList,new Object[] {service},
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	} catch(Exception e) {
		e.printStackTrace();
	}
	return llist;
}


@Override
public List getVesselBasedSlot(String vesselCode) {
	// TODO Auto-generated method stub
	List<CommonUtilityBean> llist = new ArrayList<>();
	try {

		if (vesselCode.contains("'")) {
			String query = "select distinct sa.mlo_code as id, m.mlo_short_name as text from vessel_service_master vsm inner join service_allocation sa on sa.service_id = vsm.service_id left join mlo_master m on m.mlo_code = sa.mlo_code where vsm.vessel_code in ("
					+ vesselCode + ")";
			llist = jdbcTemplate.query(query, new Object[] {}, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		} else {
			llist = jdbcTemplate.query(CommonUtilityQueryUtil.getVesselBasedSlot, new Object[] { vesselCode },
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		}
	} catch (Exception e) {
		e.printStackTrace();
	}
	return llist;
}

	@Override
	public List<String> saveUploadFiles(MultipartFile[] files,  String folderPath, boolean withTime) throws IOException {

		File folderPathFile = new File(folderPath);
		
		if (!folderPathFile.exists()) {
			folderPathFile.mkdirs();
		}
		
		List<String> fileNames = new ArrayList<>();

		for (MultipartFile file : files) {
			String fileName = file.getOriginalFilename().trim().replaceAll("[#@&;$:'\\\"\\\\(\\\\)]", "_");
			
			if(withTime) {
				fileName = includeTime(fileName);
			}
			
			fileNames.add(fileName);
			
			String filePath = folderPath + "/" + fileName;

			File outputFile = new File(filePath);
			FileOutputStream fos = new FileOutputStream(outputFile);
			fos.write(file.getBytes());
			fos.close();
		}
		
		return fileNames;
			
	}
	
	private String includeTime(String fileName) {
        
        int dotIndex = fileName.lastIndexOf('.');
        String baseName = (dotIndex == -1) ? fileName : fileName.substring(0, dotIndex);
        String extension = (dotIndex == -1) ? "" : fileName.substring(dotIndex);

        // Generate timestamp
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

        // Construct new file name
        fileName = baseName + "_" + timeStamp + extension;
        
        return fileName;
	}

	@Override
	public void deleteUploadFiles(String folderPath) {
		File file = new File(folderPath);
		try {
			FileUtils.deleteDirectory(file);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<SelectivityBean> getCommodityList() {
		List<SelectivityBean> commodityList = new ArrayList<SelectivityBean>();
		try {

			commodityList = jdbcTemplate.query(CommonUtilityQueryUtil.commodity_list,
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return commodityList;
	}

	@Override
	public double getLocalCurrencyExRate(String date) {

		double dExchangeRate = 0.0;
		try {
			dExchangeRate = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_LOCAL_CURR_RATE, Double.class, date);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return dExchangeRate;
	
		
	}

	@Override
	public List<CommonUtilityBean> getVATDateList() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT * FROM vw_vat_year_dw();");

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<SelectivityBean> getAccountCodeList() {

	    String query = "SELECT id, text FROM vw_account_head_list ORDER BY text";

	    return jdbcTemplate.query(query,new BeanPropertyRowMapper<>(SelectivityBean.class));
	}

	@Override
	public List<SelectivityBean> getAllSupplierList() {

	    String query = "SELECT id, text FROM vw_vendor_list ORDER BY text";

	    return jdbcTemplate.query(query,new BeanPropertyRowMapper<>(SelectivityBean.class));
	}
	
	@Override
	public List<SelectivityBean> getPayerList() {
	    return jdbcTemplate.query(
	    		CommonUtilityQueryUtil.PAYER_List,
	        new BeanPropertyRowMapper<>(SelectivityBean.class)
	    );
	}
}
