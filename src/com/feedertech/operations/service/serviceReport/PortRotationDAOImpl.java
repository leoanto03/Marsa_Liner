package com.feedertech.operations.service.serviceReport;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class PortRotationDAOImpl implements PortRotationDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortRotationDAOImpl.class);

	@Autowired
	
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public PortRotationResultBean addDistance(PortRotationBean objDistanceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isSuccess = false;
		String servicecode = "";
		int serviceNo =0;
		PortRotationResultBean objservice = new PortRotationResultBean();
		
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			try{
			
			
			String createdBy = userDetails.getUserId();
			
//			if(objDistanceBean.getServiceCode() != null && objDistanceBean.getServiceCode() != ""){
//				servicecode = objDistanceBean.getServiceCode() ;
//				serviceNo =objDistanceBean.getServiceNo() ;
//			}else{
				 servicecode = jdbcTemplate.queryForObject(PortRotationQueryUtil.servicecode, String.class);
				 serviceNo =jdbcTemplate.queryForObject(PortRotationQueryUtil.serviceno, Integer.class);
			//}
			
			
            
           
            int	val = jdbcTemplate.queryForInt(PortRotationQueryUtil.sAddService,new Object[] {serviceNo,servicecode, objDistanceBean.getVesselId(),
            objDistanceBean.getServiceName(),objDistanceBean.getPortName(),objDistanceBean.getFuelCost(),objDistanceBean.getEwriCost(),
            objDistanceBean.getMiscCost(),objDistanceBean.getTotalCost(),objDistanceBean.getSlotperTeus(),objDistanceBean.getTtlportCost(),objDistanceBean.getMdtonPort(),objDistanceBean.getIfotonPort(),objDistanceBean.getRvcharterHire(), 
            objDistanceBean.getMgoport(),objDistanceBean.getIfoport(),objDistanceBean.getEffectivecapacity(),objDistanceBean.getPorttimeDays(),objDistanceBean.getDistanceIn(),objDistanceBean.getSpeed(),objDistanceBean.getLoa(),objDistanceBean.getDwt(),objDistanceBean.getGrt(),objDistanceBean.getAgencyFee(),objDistanceBean.getGuardCode(),objDistanceBean.getPostCost(),objDistanceBean.getCharterhireCost(),objDistanceBean.getBunkerCost(),
            objDistanceBean.getMdconsumptiontonport(),objDistanceBean.getIfoconsumptiontonSea(),objDistanceBean.getChireDays(),objDistanceBean.getMgosea(),objDistanceBean.getIfosea(),
            objDistanceBean.getNominalcapacity(),objDistanceBean.getSeatimeDays(),objDistanceBean.getBeam(),objDistanceBean.getDraft(),objDistanceBean.getReefer(),
            objDistanceBean.getNrt(),objDistanceBean.getVoyageDays(),objDistanceBean.getTeusUtilization(),createdBy,objDistanceBean.getMdrateperton(),objDistanceBean.getIforateperton(),objDistanceBean.getPortCons(),objDistanceBean.getSeaCons(),objDistanceBean.getTtlportCostmanual(),objDistanceBean.getClcover(), objDistanceBean.getCrewbonus(), objDistanceBean.getSuezcanaltool(), objDistanceBean.getDaradanellesnbsb(),objDistanceBean.getVesselconDraft()});
		    objservice.setSuccess(true);
		    objservice.setServiceNo(val);
		    objservice.setServiceCode(servicecode);
		    
		    int count = jdbcTemplate.queryForObject(PortRotationQueryUtil.service_count,new Object[] { objDistanceBean.getServiceName() }, Integer.class);
		    
		    if(count == 0){
		    	jdbcTemplate.update(PortRotationQueryUtil.service_save,new Object[] { objDistanceBean.getServiceName() });
		    	 objservice.setSuccess(true);
		    }
		    
			}catch(Exception e){
				isSuccess=false;
				objservice.setSuccess(false);
				e.printStackTrace();
			}
		} catch (Exception e) {
			//LOGGER.error("Error in addCostCentre", e);
			objservice.setSuccess(false);
			e.printStackTrace();
			

		}
		
		return objservice;
	}

	
	@Override
	public PortRotationResultBean updateService(PortRotationBean objDistanceBean) throws CustomException {
		boolean issuccess = false;
		PortRotationResultBean objrob = new PortRotationResultBean();
		int value = 0;
		
		try {
			String servicecode=objDistanceBean.getServiceCode();
			jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			PortRotationBean oldbeanlog = getserviceValues(String.valueOf(objDistanceBean.getServiceNo())); 
			
			value = jdbcTemplate.update(PortRotationQueryUtil.updateService, objDistanceBean.getVesselId(),
		            objDistanceBean.getServiceName(),objDistanceBean.getPortName(),objDistanceBean.getFuelCost(),objDistanceBean.getEwriCost(),
		            objDistanceBean.getMiscCost(),objDistanceBean.getTotalCost(),objDistanceBean.getSlotperTeus(),objDistanceBean.getTtlportCost(),objDistanceBean.getMdtonPort(),objDistanceBean.getIfotonPort(),objDistanceBean.getRvcharterHire(), 
		            objDistanceBean.getMgoport(),objDistanceBean.getIfoport(),objDistanceBean.getEffectivecapacity(),objDistanceBean.getPorttimeDays(),objDistanceBean.getDistanceIn(),objDistanceBean.getSpeed(),objDistanceBean.getLoa(),objDistanceBean.getDwt(),objDistanceBean.getGrt(),objDistanceBean.getAgencyFee(),objDistanceBean.getGuardCode(),objDistanceBean.getPostCost(),objDistanceBean.getCharterhireCost(),objDistanceBean.getBunkerCost(),
		            objDistanceBean.getMdconsumptiontonport(),objDistanceBean.getIfoconsumptiontonSea(),objDistanceBean.getChireDays(),objDistanceBean.getMgosea(),objDistanceBean.getIfosea(),
		            objDistanceBean.getNominalcapacity(),objDistanceBean.getSeatimeDays(),objDistanceBean.getBeam(),objDistanceBean.getDraft(),objDistanceBean.getReefer(),
		            objDistanceBean.getNrt(),objDistanceBean.getVoyageDays(),objDistanceBean.getTeusUtilization(),userDetails.getUserId(),objDistanceBean.getMdrateperton(),objDistanceBean.getIforateperton(),objDistanceBean.getPortCons(),objDistanceBean.getSeaCons(),objDistanceBean.getTtlportCostmanual(),objDistanceBean.getClcover(), objDistanceBean.getCrewbonus(), objDistanceBean.getSuezcanaltool(), objDistanceBean.getDaradanellesnbsb(),objDistanceBean.getVesselconDraft(), objDistanceBean.getServiceNo());
		
			objrob.setSuccess(true);
			objrob.setServiceNo(objDistanceBean.getServiceNo());
			objrob.setServiceCode(servicecode);
			
			int count = jdbcTemplate.queryForObject(PortRotationQueryUtil.service_count,new Object[] { objDistanceBean.getServiceName() }, Integer.class);
		    
		    if(count == 0){
		    	jdbcTemplate.update(PortRotationQueryUtil.service_save,new Object[] { objDistanceBean.getServiceName() });
		    	objrob.setSuccess(true);
		    }
			
			
		
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			
		}
		return objrob;

		
	}
	
	
	@Override
	public PortRotationBean getserviceValues(String sNo) throws CustomException {
		PortRotationBean objBean = new PortRotationBean();
		List<PortRotationBean> PortCodes = new ArrayList<>();
		List<PortRotationBean> proformadetails = new ArrayList<>();
		List<PortRotationBean> protcostdetails = new ArrayList<>();
		
		
		
		 objBean = jdbcTemplate.queryForObject(PortRotationQueryUtil.sEditService, new Object[] {  Integer.parseInt(sNo) },
				new BeanPropertyRowMapper<>(PortRotationBean.class));
	// String serviceCode = objBean.getServiceCode();
	 
	 PortCodes = jdbcTemplate.query(PortRotationQueryUtil.GET_PORT_DATILS, new Object[] { Integer.parseInt(sNo) },
				new BeanPropertyRowMapper<>(PortRotationBean.class));
	 
	 proformadetails = jdbcTemplate.query(PortRotationQueryUtil.GET_proformadetails_DATILS, new Object[] { Integer.parseInt(sNo) },
				new BeanPropertyRowMapper<>(PortRotationBean.class));
	 
	 protcostdetails = jdbcTemplate.query(PortRotationQueryUtil.GET_portcostdetails_DATILS, new Object[] { Integer.parseInt(sNo) },
				new BeanPropertyRowMapper<>(PortRotationBean.class));
	 
	 objBean.setPortcode(PortCodes);
	 objBean.setProformadetails(proformadetails);
	 objBean.setPortcostlist(protcostdetails);
		
		return objBean;
	}

	@Override
	public List<PortRotationBean> getServiceList(int limit, int offset) throws CustomException {
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<PortRotationBean> lServiceBean = jdbcTemplate.query(PortRotationQueryUtil.sGetServiceValues, new BeanPropertyRowMapper<>(PortRotationBean.class));
			auditLogDao.auditLogForInsertList(new Object(), "F0220", "", "LIST");
			return lServiceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean deleteRob(String robNo) throws CustomException {

		boolean issucces = false;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

//			String servicecode = jdbcTemplate
//					.queryForObject("Select vessel_service_code FROM project_declaration_details WHERE vessel_service_id = " + Integer.parseInt(robNo) + "", String.class);
			
//			int servicecodeCount = jdbcTemplate
//					.queryForObject("Select count(*) FROM project_declaration_details WHERE vessel_service_code = " + Integer.parseInt(robNo) + "", Integer.class);
//			if(servicecodeCount == 1) {
				jdbcTemplate.update("DELETE FROM port_details_project_declarations WHERE vessel_service_id = ?", Integer.parseInt(robNo));

				jdbcTemplate.update("DELETE FROM proforma_details_project_declarations WHERE vessel_service_id = ?", Integer.parseInt(robNo));

				jdbcTemplate.update("DELETE FROM Portcost_details_project_declarations WHERE vessel_service_id = ?", Integer.parseInt(robNo));
			//}

			jdbcTemplate.update(PortRotationQueryUtil.delete, Integer.parseInt(robNo));
			issucces = true;
		} catch (DataAccessException e) {
			// LOGGER.error("Error in Delete", e);
			e.printStackTrace();
		}
		return issucces;
	}

	
	


		@Override
		public PortRotationBean getvesseldetails(String vesselcode) throws CustomException {
			List<PortRotationBean> vessel_consumption = new ArrayList<>();
			PortRotationBean objBean = new PortRotationBean();
			try {
				String vessel_name ="";
				PortRotationBean objBean1 = new PortRotationBean();
				jdbcTemplate = new JdbcTemplate(dataSource);
				 
				objBean = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_VESSEL_DETAILS, new Object[] {vesselcode},new BeanPropertyRowMapper<>(PortRotationBean.class));
				
				vessel_consumption = jdbcTemplate.query(PortRotationQueryUtil.GET_vessel_consumption, new Object[] { vesselcode },
						new BeanPropertyRowMapper<>(PortRotationBean.class));
				
				vessel_name = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_VESSEL_NAME, new Object[] {vesselcode}, String.class);
				
				objBean1 = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PROJECTDC_DETAILS, new Object[] {vessel_name}, new BeanPropertyRowMapper<>(PortRotationBean.class));
				
				
				double ChireDays = objBean1.getChireDays();
				double ewriCost = objBean1.getEwriCost();
				double guardCode = objBean1.getGuardCode();
				double miscCost = objBean1.getMiscCost();
				
				objBean.setChireDays(ChireDays);
				objBean.setEwriCost(ewriCost);
				objBean.setGuardCode(guardCode);
				objBean.setMiscCost(miscCost);
				
				objBean.setGetvesselconsumption(vessel_consumption);
			}catch (Exception e) {
				e.printStackTrace();
			}
			
		
			return objBean;
		}


		@Override
		public PortRotationResultBean getport() throws Exception {
			
			PortRotationResultBean resultBean = new PortRotationResultBean();
			List<SelectivityBean> listbean = new ArrayList<>();
			try{
				jdbcTemplate = new JdbcTemplate(dataSource);
				listbean = jdbcTemplate.query(PortRotationQueryUtil.getport_DETAILS,new BeanPropertyRowMapper<>(SelectivityBean.class));
				resultBean.setGetPortlist(listbean);
				
			}catch(Exception e){
				e.printStackTrace();
			}
			
			return resultBean;
		}


		@Override
		public PortRotationResultBean getsector() throws Exception {
			
			PortRotationResultBean resultBean = new PortRotationResultBean();
			List<String> religionList = new ArrayList<>();
			try{
				jdbcTemplate = new JdbcTemplate(dataSource);
				List<Map<String, Object>> list = jdbcTemplate.queryForList(PortRotationQueryUtil.getsector_DETAILS);
				for (Map<String, Object> row : list) {
					if (row.get("service_dup_text") != null) {
						religionList.add(row.get("service_dup_text").toString());
					}
				}			
				
				resultBean.setListString(religionList);
				
				
			}catch(Exception e){
				e.printStackTrace();
			}
			
			return resultBean;
		}


		@Override
		public PortRotationResultBean editView(String dNo) throws Exception {
			
			PortRotationResultBean resultBean = new PortRotationResultBean();
			PortRotationBean bean = new PortRotationBean();
			List<PortRotationBean> listbean = new ArrayList<>();
			
			try{
				jdbcTemplate = new JdbcTemplate(dataSource);
				listbean = jdbcTemplate.query(PortRotationQueryUtil.detailedViewService, new BeanPropertyRowMapper<>(PortRotationBean.class),dNo);
				resultBean.setlServiceBean(listbean);
				
			}catch(Exception e){
				e.printStackTrace();
			}
			
			return resultBean;
		}


		@Override
		public PortRotationResultBean excelExport(String path, String dNo) throws Exception {
			
			return null;
		}


		@Override
		public PortRotationResultBean getprojectschedularDtl() throws Exception {
			
			PortRotationResultBean result = new PortRotationResultBean();
			List<PortRotationBean> listbean = new ArrayList<>();
			
			
			
			try{
				listbean = jdbcTemplate.query(PortRotationQueryUtil.project_schedular, new BeanPropertyRowMapper<>(PortRotationBean.class));
				result.setlServiceBean(listbean);
				
				
			}catch(Exception e){
				e.printStackTrace();
			}
			
			
			return result;
		}


		


		/*@Override
		public PortRotationResultBean editView(String dNo) throws Exception {
			PortRotationResultBean resultBean = new PortRotationResultBean();
			
			try{
				
			}catch(Exception e){
				e.printStackTrace();
			}
			
			
		}*/
		
		
	@Override
	public PortRotationResultBean getPortCostDetails(String portCodes) throws CustomException {
		PortRotationResultBean objBean = new PortRotationResultBean();
		List<PortRotationBean> listbean = new ArrayList<>();
		double portTariffTot = 0.0;
		final DecimalFormat dfNew = new DecimalFormat("0.00");
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortRotationQueryUtil.GET_PORT_LIST, new Object[] { portCodes.trim() });
			for (Map row : rows) {
				PortRotationBean bean = new PortRotationBean();
				String query = "set Datestyle to DMY";
				jdbcTemplate.execute(query);
				int countCheck = 0;
				double portTariff = 0.0;
				countCheck = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PORT_COST_COUNT, new Object[] { (String) row.get("regexp_split_to_table") }, Integer.class);
				if (countCheck > 0) {
					portTariff = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PORT_COST_AMOUNT, new Object[] { (String) row.get("regexp_split_to_table") }, Double.class);
				}else {
					portTariff =0;
				}
				bean.setPortCost(portTariff);
				bean.setPortName((String) row.get("regexp_split_to_table"));
				portTariffTot = portTariffTot + portTariff;
				listbean.add(bean);
			}
			objBean.setPortlist(listbean);
			objBean.setTtlportCost(Double.parseDouble(dfNew.format(portTariffTot)));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}


	@Override
	public PortRotationResultBean porjectView(int dNo , String port) {
		
		PortRotationResultBean resultBean = new PortRotationResultBean();
		PortRotationBean bean = new PortRotationBean();
		List<PortRotationBean> listbean = new ArrayList<>();
		List<PortRotationBean> listBean1 = new ArrayList<>();
		
		double portTariffTot = 0.0;
		final DecimalFormat dfNew = new DecimalFormat("0.00");
		
		try{
			jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortRotationQueryUtil.GET_PORT_COST_LIST, new Object[] { dNo });
			for (Map row : rows) {
				PortRotationBean bean1 = new PortRotationBean();
				String query = "set Datestyle to DMY";
				jdbcTemplate.execute(query);
				int countCheck = 0;
				double portTariff = 0.0;
				countCheck = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PORT_COST_COUNT1, new Object[] { (String) row.get("port"),dNo,(Integer) row.get("portcost_details_id") }, Integer.class);
				if (countCheck > 0) {
//					if(countCheck > 1) {
//						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortRotationQueryUtil.GET_PORT_COST_AMt_2, new Object[] {  (String) row.get("port"),dNo  });
//					}else {
						portTariff = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PORT_COST_AMOUNT1, new Object[] { (String) row.get("port"),dNo,(Integer) row.get("portcost_details_id") }, Double.class);
					//}
				}
				bean1.setPortCost(portTariff);
				bean1.setPortName((String) row.get("port"));
				portTariffTot = portTariffTot + portTariff;
				listbean.add(bean1);
			}
			resultBean.setPortlist(listbean);
			
			bean.setTtlportCost(Double.parseDouble(dfNew.format(portTariffTot)));
			listBean1.add(bean);
			resultBean.setListBean1(listBean1);
			
			listbean = jdbcTemplate.query(PortRotationQueryUtil.detailedService, new BeanPropertyRowMapper<>(PortRotationBean.class),dNo);
			resultBean.setlServiceBean(listbean);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return resultBean;
	}


	@Override
	public PortRotationResultBean porjectcost(int dNo) {
		
		PortRotationResultBean resultBean = new PortRotationResultBean();
		PortRotationBean bean = new PortRotationBean();
		List<PortRotationBean> listbean = new ArrayList<>();

		try{
			jdbcTemplate = new JdbcTemplate(dataSource);
			
			String vessel = "";
			
			vessel = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_VESSEL, new Object[] { dNo }, String.class);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortRotationQueryUtil.GET_voyage_list, new Object[] { vessel });
			double clamount = 0.0;
			double cbamount = 0.0;
			for (Map row : rows) {
				int clcount = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_CL_COUNT, new Object[] { (String) row.get("voyage_id") }, Integer.class);
				int cbcount = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_Crewbonus_COUNT, new Object[] { (String) row.get("voyage_id") }, Integer.class);
				if(clcount > 0 || cbcount> 0) {
					clamount =jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_CL_AMOUNT, new Object[] { (String) row.get("voyage_id") }, Integer.class);
					cbamount =jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_Crewbonus_AMOUNT, new Object[] { (String) row.get("voyage_id") }, Integer.class);
					if(clamount>0 || cbamount>0) {
						break;
					}
				}
			}
			bean.setClcover(clamount);
			bean.setCrewbonus(cbamount);
			listbean.add(bean);
			resultBean.setlServiceBean(listbean);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return resultBean;
	}


	@Override
	public PortRotationResultBean getgetvesseldetails() throws Exception {
		
		PortRotationResultBean resultBean = new PortRotationResultBean();
		List<String> religionList = new ArrayList<>();
		try{
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> list = jdbcTemplate.queryForList(PortRotationQueryUtil.getvessel_DETAILS);
			for (Map<String, Object> row : list) {
				if (row.get("vessel_code") != null) {
					religionList.add(row.get("vessel_code").toString());
				}
			}			
			
			resultBean.setListString(religionList);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return resultBean;
	}


	@Override
	public PortRotationResultBean getproformadetails(PortRotationBean proformadetails) {
		PortRotationResultBean rotationbean = new PortRotationResultBean();
		List<PortRotationBean> listbean = proformadetails.getPortfromto();
		List<PortRotationBean> listbean1 = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			for (PortRotationBean bean : listbean) {
				List<PortRotationBean> result = jdbcTemplate.query(PortRotationQueryUtil.GET_DISTANCE, new BeanPropertyRowMapper<>(PortRotationBean.class), bean.getFromport(),
						bean.getToport());
				if(result.isEmpty()) {
					result=jdbcTemplate.query(PortRotationQueryUtil.GET_DISTANCE1, new BeanPropertyRowMapper<>(PortRotationBean.class), bean.getFromport(),
							bean.getToport());
				}
				listbean1.addAll(result);
			}

			rotationbean.setlServiceBean(listbean1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rotationbean;
	}


	@Override
	public PortRotationResultBean getportdetails(PortRotationBean objDistanceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isSuccess = false;
		String servicecode = "";
		int serviceNo=0;
		PortRotationResultBean objservice = new PortRotationResultBean();
		
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			try{
			if(objDistanceBean.getServiceCode() != null && objDistanceBean.getServiceCode() != ""){
				servicecode = objDistanceBean.getServiceCode() ;
				
				serviceNo =objDistanceBean.getServiceNo() ;
			
				
			List<PortRotationBean> alDetailList = objDistanceBean.getPortCodes();
			
			
			String createdBy = userDetails.getUserId();
			int count = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PORTDETAILS_COUNT, new Object[] { serviceNo }, Integer.class);
			if (count > 0) {
				// Delete existing records
			    jdbcTemplate.update("DELETE FROM port_details_project_declarations WHERE vessel_service_id = ?", serviceNo);

			 // Insert new records
				for (PortRotationBean objdf : alDetailList) {

					jdbcTemplate.update(PortRotationQueryUtil.add_port_up_details,serviceNo, servicecode, objdf.getSequence(), objdf.getPort(), objdf.getNextvoyage(), createdBy);

				}
			} else {
				for (PortRotationBean objdf : alDetailList) {

					jdbcTemplate.update(PortRotationQueryUtil.add_port_details,serviceNo, servicecode, objdf.getSequence(), objdf.getPort(), objdf.getNextvoyage(), createdBy);

				}
			}
			
			objservice.setServiceCode(servicecode);
			}
		    
			}catch(DuplicateKeyException de){
				isSuccess=false;
				objservice.setSuccess(false);
				
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);
			e.printStackTrace();
			objservice.setSuccess(false);

		}
		
		return objservice;
	}


	@Override
	public PortRotationResultBean saveprofodetails(PortRotationBean objDistanceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isSuccess = false;
		String servicecode = "";
		int serviceNo =0;
		PortRotationResultBean objservice = new PortRotationResultBean();
		
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			try{
			if(objDistanceBean.getServiceCode() != null && objDistanceBean.getServiceCode() != ""){
				servicecode = objDistanceBean.getServiceCode() ;
				serviceNo =objDistanceBean.getServiceNo() ;
				
			List<PortRotationBean> alDetailList = objDistanceBean.getProformadetails();
			
			
			String createdBy = userDetails.getUserId();
			int count = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PROFODETAILS_COUNT, new Object[] { serviceNo }, Integer.class);
			if (count > 0) {
				// Delete existing records
			    jdbcTemplate.update("DELETE FROM proforma_details_project_declarations WHERE vessel_service_id = ?", serviceNo);

			 // Insert new records
				for (PortRotationBean objdf : alDetailList) {

					jdbcTemplate.update(PortRotationQueryUtil.add_pro_up_details,serviceNo, servicecode, objdf.getFromport(), objdf.getToport(),objdf.getDistance(), objdf.getSpeed(),objdf.getPortstay(),objdf.getSteaming_hour(), createdBy);

				}
			} else {
				for (PortRotationBean objdf : alDetailList) {

					jdbcTemplate.update(PortRotationQueryUtil.add_pro_details,serviceNo, servicecode, objdf.getFromport(), objdf.getToport(),objdf.getDistance(), objdf.getSpeed(),objdf.getPortstay(),objdf.getSteaming_hour(), createdBy);

				}
			}
			
			objservice.setServiceCode(servicecode);
			}
			}catch(DuplicateKeyException de){
				isSuccess=false;
				objservice.setSuccess(false);
				
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);
			e.printStackTrace();
			objservice.setSuccess(false);

		}
		
		return objservice;
	}


	@Override
	public PortRotationResultBean saveportcostlist(PortRotationBean objDistanceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isSuccess = false;
		String servicecode = "";
		int serviceNo = 0;
		PortRotationResultBean objservice = new PortRotationResultBean();
		
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			try{
			if(objDistanceBean.getServiceCode() != null && objDistanceBean.getServiceCode() != ""){
				servicecode = objDistanceBean.getServiceCode() ;
				serviceNo =objDistanceBean.getServiceNo() ;
				
			List<PortRotationBean> alDetailList = objDistanceBean.getPortcostlist();
			
			
			String createdBy = userDetails.getUserId();
			int count = jdbcTemplate.queryForObject(PortRotationQueryUtil.GET_PORTCOSTDETAILS_COUNT, new Object[] { serviceNo }, Integer.class);
			if (count > 0) {
				// Delete existing records
			    jdbcTemplate.update("DELETE FROM Portcost_details_project_declarations WHERE vessel_service_id = ?", serviceNo);

			 // Insert new records
				for (PortRotationBean objdf : alDetailList) {

					jdbcTemplate.update(PortRotationQueryUtil.add_portcost_up_details,serviceNo, servicecode, objdf.getPortName(),objdf.getPortCost(), objdf.getPortCostmanual(), createdBy);

				}
			} else {
				for (PortRotationBean objdf : alDetailList) {

					jdbcTemplate.update(PortRotationQueryUtil.add_portcost_details,serviceNo, servicecode, objdf.getPortName(), objdf.getPortCost(),objdf.getPortCostmanual(), createdBy);

				}
			}
			
			objservice.setServiceCode(servicecode);
			}
			}catch(DuplicateKeyException de){
				isSuccess=false;
				objservice.setSuccess(false);
				
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);
			e.printStackTrace();
			objservice.setSuccess(false);

		}
		
		return objservice;
	}

		
		
		
		



}
