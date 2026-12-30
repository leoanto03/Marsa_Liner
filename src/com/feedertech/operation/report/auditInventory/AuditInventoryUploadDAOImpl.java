package com.feedertech.operation.report.auditInventory;

import java.util.ArrayList;
import java.util.List;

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
import com.feedertech.operations.loading.transSummary.TransSummaryQueryUtil;

@Repository
public class AuditInventoryUploadDAOImpl implements AuditInventoryUploadDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AuditInventoryUploadDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Override
	public String insert(List<AuditInventoryUploadBean> list,String filename,String filepath) {
		String alert="Data uploaded successfully";
		 
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 
			 String userId=userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for(int i=0;i<list.size();i++)
			{
				AuditInventoryUploadBean bean=list.get(i);
				jdbcTemplate.update(AuditInventoryUploadQueryUtil.INSERT,new Object[]{bean.getDischarge_load(), bean.getUaeport(), 
						bean.getOriginport(), bean.getFinalport(), bean.getDischargeVessel(),bean.getDischarmonth(),  
						bean.getDischarDate(), bean.getCustomer(), bean.getShipmentTerms(), bean.getBreakdown(), bean.getLaden20(), bean.getLaden40(),  
						bean.getEmpty20(), bean.getEmpty40(), bean.getTotalmoves(), bean.getTotalteus(), bean.getDisinvoiceNo(), bean.getDisinvoiceAmt(),  
						bean.getConnvoyage(), bean.getConnmonth(),bean.getConnDate(), bean.getConninvoiceno(), bean.getConninvoiceAmt(),  bean.getTime() ,  
						bean.getSailingport(), bean.getEtapod(), bean.getDwelling_time(), bean.getAgeing_days(), bean.getFinal_day_storage(), 
						bean.getRemarks(), bean.getLoad_submit(), bean.getRemarks1(), userId,  filename,  
						filepath,bean.getConnrotation() });
		 			
			}
			
		} catch (Exception e) {
			 e.printStackTrace();
			 alert= "Unable to upload data "+e.getMessage();
		}
		return alert;
	}
	
	@Override
	public String insertConta(List<AuditInventoryContBean> list,String filename,String filepath) {
		String alert="";
		 
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 StringBuffer sb=new StringBuffer();
			 String userId=userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for(int i=0;i<list.size();i++)
			{
				AuditInventoryContBean bean=list.get(i);
				int id = jdbcTemplate.queryForObject(AuditInventoryUploadQueryUtil.CHECK_CONTAINERS,new Object[]{getDoubleValue(bean.getContainer_No()),getDoubleValue(bean.getDischarge_Rotation())},
						Integer.class);		
				System.out.println(getDoubleValue(bean.getContainer_No())+"--"+getDoubleValue(bean.getDischarge_Rotation())+id);
				if(id==0){
			
				jdbcTemplate.update(AuditInventoryUploadQueryUtil.INSERT_CONT,new Object[]{getDoubleValue(bean.getPort_Code()), getDoubleValue(bean.getTerminal_Id()), 
						getDoubleValue(bean.getAgent_Code()), getDoubleValue(bean.getLine_Code()), getDoubleValue(bean.getContainer_No()), 
					 getDoubleValue(bean.getIso_Code()), getDoubleValue(bean.getDesignation()), getDoubleValue(bean.getCategory()), getDoubleValue(bean.getCategory_Status()), bean.getDischarge_Date(), 
					getDoubleValue(bean.getDischarge_Rotation()), getDoubleValue(bean.getVessel_Name()), getDoubleValue(bean.getVoyage_No()), bean.getReturn_Date(), getDoubleValue(bean.getCurrent_Location()), 
					getDoubleValue(bean.getDays_Stored()), getDoubleValue(bean.getStop_Flag()), getDoubleValue(bean.getStop_Reason()), getDoubleValue(bean.getDamaged()), getDoubleValue(bean.getDamage_Reason()), 
					getDoubleValue(bean.getLoad_Rotation()), getDoubleValue(bean.getLoad_Vessel()), getDoubleValue(bean.getLoad_Voyage_No()), getDoubleValue(bean.getDischarge_Destination_Port()), 
				getDoubleValue(bean.getStatus()), getDoubleValue(bean.getReefer()), getDoubleValue(bean.getConsg()), getDoubleValue(bean.getLeakg()), getDoubleValue(bean.getOut_Of_List()), getDoubleValue(bean.getDoc_Type()), getDoubleValue(bean.getDoc_No()), 
				getDoubleValue(bean.getAgent_Bkg_RefNo()), getDoubleValue(bean.getSeal_No()), bean.getContr_Weight(), getDoubleValue(bean.getOut_Of_Gaug()), getDoubleValue(bean.getImco()), getDoubleValue(bean.getUn_No()), 
				getDoubleValue(bean.getImdg_PageNo()), getDoubleValue(bean.getPlan_Load_Rotation()), getDoubleValue(bean.getHeavy_Duty_Flag()),getDoubleValue(bean.getInspection_Status()), 
				bean.getVgm_Weight(),userId,filename,filepath });
				
				}else{
					sb.append(getDoubleValue(bean.getContainer_No()) +" Container already uploaded under discharge rotation No : "+getDoubleValue(bean.getDischarge_Rotation()));
					sb.append(" \n ");
					
				}
			}
			
			if(sb.toString().isEmpty()){
				alert="Data uploaded successfully";
			}else{
				alert=sb.toString();
			}
		} catch (Exception e) {
			 e.printStackTrace();
			 alert= "Unable to upload data "+e.getMessage();
		}
		return alert;
	}
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value.trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	@Override
	public List<AuditInventoryUploadBean> searchData(AuditInventoryUploadBean bean){
		List<AuditInventoryUploadBean> list=new ArrayList<AuditInventoryUploadBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			String wherecondition="";
			if(!checkData(bean.getDischargerotation()).isEmpty()){
				wherecondition =wherecondition+ " and  dischargerotation= '"+checkData(bean.getDischargerotation())+"'";
			}if(!checkData(bean.getDischargeVessel()).isEmpty()){
				wherecondition =wherecondition+ " and  dischargeVessel= '"+checkData(bean.getDischargeVessel())+"'";
			}
			if(!checkData(bean.getConnvoyage()).isEmpty()){
				wherecondition =wherecondition+ " and  connvoyage= '"+checkData(bean.getConnvoyage())+"'";
			}if(!checkData(bean.getConnrotation()).isEmpty()){
				wherecondition =wherecondition+ " and  connrotation= '"+checkData(bean.getConnrotation())+"'";
			}if(!checkData(bean.getCustomer()).isEmpty()){
				wherecondition =wherecondition+ " and  customer= '"+checkData(bean.getCustomer())+"'";
			}
			System.out.println(AuditInventoryUploadQueryUtil.GET_DATA +wherecondition);
			list = jdbcTemplate.query(AuditInventoryUploadQueryUtil.GET_DATA +wherecondition,
					new BeanPropertyRowMapper<AuditInventoryUploadBean>(AuditInventoryUploadBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<AuditInventoryUploadBean> availableData(AuditInventoryUploadBean bean){
		List<AuditInventoryUploadBean> list=new ArrayList<AuditInventoryUploadBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			String wherecondition="";
			if(!checkData(bean.getDischargerotation()).isEmpty()){
				wherecondition =wherecondition+ " and  dischargerotation= '"+checkData(bean.getDischargerotation())+"'";
			}if(!checkData(bean.getDischargeVessel()).isEmpty()){
				wherecondition =wherecondition+ " and  dischargeVessel= '"+checkData(bean.getDischargeVessel())+"'";
			}
			if(!checkData(bean.getConnvoyage()).isEmpty()){
				wherecondition =wherecondition+ " and  connvoyage= '"+checkData(bean.getConnvoyage())+"'";
			}if(!checkData(bean.getConnrotation()).isEmpty()){
				wherecondition =wherecondition+ " and  connrotation= '"+checkData(bean.getConnrotation())+"'";
			}if(!checkData(bean.getCustomer()).isEmpty()){
				wherecondition =wherecondition+ " and  customer= '"+checkData(bean.getCustomer())+"'";
			}
		 
			list = jdbcTemplate.query(AuditInventoryUploadQueryUtil.MATCHING_DATA +wherecondition,
					new BeanPropertyRowMapper<AuditInventoryUploadBean>(AuditInventoryUploadBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public List<AuditInventoryUploadBean> pendingData(AuditInventoryUploadBean bean){
		List<AuditInventoryUploadBean> list=new ArrayList<AuditInventoryUploadBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			String wherecondition="";
			if(!checkData(bean.getDischargerotation()).isEmpty()){
				wherecondition =wherecondition+ " and  dischargerotation= '"+checkData(bean.getDischargerotation())+"'";
			}if(!checkData(bean.getDischargeVessel()).isEmpty()){
				wherecondition =wherecondition+ " and  dischargeVessel= '"+checkData(bean.getDischargeVessel())+"'";
			}
			if(!checkData(bean.getConnvoyage()).isEmpty()){
				wherecondition =wherecondition+ " and  connvoyage= '"+checkData(bean.getConnvoyage())+"'";
			}if(!checkData(bean.getConnrotation()).isEmpty()){
				wherecondition =wherecondition+ " and  connrotation= '"+checkData(bean.getConnrotation())+"'";
			}if(!checkData(bean.getCustomer()).isEmpty()){
				wherecondition =wherecondition+ " and  customer= '"+checkData(bean.getCustomer())+"'";
			}
		 
			String query=AuditInventoryUploadQueryUtil.GET_DATA +wherecondition +" and id not in (select id from ("+AuditInventoryUploadQueryUtil.MATCHING_DATA +wherecondition +") a)";
			//System.out.println(query);
			list = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<AuditInventoryUploadBean>(AuditInventoryUploadBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public int checkTransEntry(String pol, String pod, String mlo, String exvoyage, String d20, String d40, String m20, String m40, String voyageno,String shipmentterms) {
		int count = 0;
		String wherecond="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
		    	wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + exvoyage + "%'";
			
			 
				wherecond = wherecond + " AND DISTINATION_PORT = '" + pod + "'";
			 
				wherecond = wherecond + " AND POT1 ='" + pol + "'";
			 
				wherecond = wherecond + " AND CURR_VOYAGE like '" + voyageno + "%'";
				
				wherecond = wherecond + " AND GET_COMPANY(MLO) = '" + mlo + "'";
				
				
				wherecond = wherecond + " AND SHIPMENT_TERM = '" + shipmentterms + "'";
				
				String query ="select count(*) from ("+TransSummaryQueryUtil.GET_TRANS_SUMMARY
									+ wherecond
									+ " GROUP BY STACK_USAGE,SHIPMENT_TERM, MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,"
									+ " LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,TRANS_DISCHARGE_LOAD.load_vessel,"
									+ "TRANS_DISCHARGE_LOAD.load_rotation,payer_id,sub_slot,exp_arrive_date ) a) B"  ;
				
			
				
			count = jdbcTemplate.queryForObject(query, new Object[] {   }, Integer.class);
			
			if(count ==0){
				wherecond="";
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + exvoyage + "%'";
				
				 
				wherecond = wherecond + " AND get_port_iso(DISTINATION_PORT) = get_port_iso('" + pod + "')";
			 
				wherecond = wherecond + " AND get_port_iso(POT1) =get_port_iso('" + pol + "')";
			 
				wherecond = wherecond + " AND CURR_VOYAGE like '" + voyageno + "%'";
				
				wherecond = wherecond + " AND GET_COMPANY(MLO) = '" + mlo + "'";
				
				
				wherecond = wherecond + " AND SHIPMENT_TERM = '" + shipmentterms + "'";
				
				 query ="select count(*) from ("+TransSummaryQueryUtil.GET_TRANS_SUMMARY
									+ wherecond
									+ " GROUP BY STACK_USAGE,SHIPMENT_TERM, MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,"
									+ " LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,TRANS_DISCHARGE_LOAD.load_vessel,"
									+ "TRANS_DISCHARGE_LOAD.load_rotation,payer_id,sub_slot,exp_arrive_date ) a) B"  ;
				 
				 count = jdbcTemplate.queryForObject(query, new Object[] {   }, Integer.class);
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return count;
	}
	@Override
	public int checkContainerPending(String containers) {
		int count = 0;	 
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		 	count = jdbcTemplate.queryForObject(AuditInventoryUploadQueryUtil.CHECK_CONTAINER, new Object[] { containers  }, Integer.class);
		  
		} catch (Exception e) {
			e.printStackTrace();

		}
		return count;
	}
	
	@Override
	public int getVoyage(String voyageCode) {
		int isVoyage = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			isVoyage = jdbcTemplate.queryForInt(AuditInventoryUploadQueryUtil.GET_VOYAGE, new Object[] { voyageCode });
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVoyage;
	}
	
	@Override
	public String bulkDelete(List<AuditInventoryUploadBean> list ) {
		String alert = "";
		int count=0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 
			 String userId=userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			StringBuffer sb = new StringBuffer();
			StringBuffer sb1 = new StringBuffer();
			for (int i = 0; i < list.size(); i++) {
				AuditInventoryUploadBean bean = list.get(i);
				 
				if (bean.isSelect() == true && !userId.equals(bean.getUploaded_by())) {
					sb.append(bean.getId() + " , ");
				}
				if (bean.isSelect() == true && userId.equals(bean.getUploaded_by())) {
					
		 
						jdbcTemplate.update(AuditInventoryUploadQueryUtil.DELETE_DATA, new Object[] { bean.getId() });
					 
					 

					alert = "Data Deleted Successfully";
				}
			}
			if (!sb.toString().isEmpty()) {
				alert = sb.toString() + " No right to delete container.";
			}
		 
		} catch (Exception e) {
			e.printStackTrace();
			alert = "Unable to delete" + e.getMessage();
		}
		return alert;
	}

	@Override
	public List<AuditInventoryContBean> searchcont(AuditInventoryContBean objWholeData) {

		List<AuditInventoryContBean> list=new ArrayList<AuditInventoryContBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			String wherecondition="";
			if(!checkData(objWholeData.getVoyage_No()).isEmpty()){
				wherecondition =wherecondition+ " and  voyage_No like '"+checkData(objWholeData.getVoyage_No())+"%'";
			}if(!checkData(objWholeData.getDischarge_Rotation()).isEmpty()){
				wherecondition =wherecondition+ " and  discharge_Rotation like '"+checkData(objWholeData.getDischarge_Rotation())+"%'";
			}
			if(!checkData(objWholeData.getLoad_Rotation()).isEmpty()){
				wherecondition =wherecondition+ " and  Load_Rotation like '"+checkData(objWholeData.getLoad_Rotation())+"%'";
			}if(!checkData(objWholeData.getLoad_Voyage_No()).isEmpty()){
				wherecondition =wherecondition+ " and  Load_Voyage_No like '"+checkData(objWholeData.getLoad_Voyage_No())+"%'";
			} 
			if(!checkData(objWholeData.getType()).isEmpty()){
				if(checkData(objWholeData.getType()).equals("pending")){
					wherecondition =wherecondition+ " and  type= 'pending'";	
				}else if(checkData(objWholeData.getType()).equals("matching")){
					wherecondition =wherecondition+ " and  type= 'matching'";	
				}
					
			}
			System.out.println(AuditInventoryUploadQueryUtil.GET_DATA_CONT +wherecondition);
			list = jdbcTemplate.query(AuditInventoryUploadQueryUtil.GET_DATA_CONT +wherecondition,
					new BeanPropertyRowMapper<AuditInventoryContBean>(AuditInventoryContBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	
	}

	private String getDoubleValue(String text) {
		try {
			text = text.trim() == null || text.trim().equals("null") || text.trim().isEmpty() ? "" : text.trim();
		} catch (Exception e) {

			text="";
		}
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}
}
