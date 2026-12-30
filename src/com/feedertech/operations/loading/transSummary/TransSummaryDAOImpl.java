package com.feedertech.operations.loading.transSummary;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.stackinvoice.StackInvoiceBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadQueryUtil;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeUploadAlertBean;
import com.feedertech.operations.loading.transhipmentLoadingSummary.TransshipmentLoadingSummaryQueryUtil;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingQueryUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.stackusage.StackUsageQueryUtil;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingQueryUtil;

@Repository
public class TransSummaryDAOImpl extends MailUtility implements TransSummaryDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransSummaryDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ServletContext servletContext;

	@Override
	public TransSummaryBean getEmailData() {
		TransSummaryBean bean = new TransSummaryBean();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_EMAILS, new Object[] {});

			for (Map row : rows) {
				bean.setEmail(checkNullValue(String.valueOf(row.get("emails"))));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<TransSummaryDtlBean> getDischargeData(TransSummaryBean bean) {
		List<TransSummaryDtlBean> list = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String stack = bean.getStack();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String stackusageidlist = bean.getStackusageidlist();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String customer = bean.getCustomer();
			String rotationnumber = checkData(bean.getRotation());
			String loadrotation = checkData(bean.getLoadrotation());
			String origin_port = checkData(bean.getOrigin_port());
			String distination_port = checkData(bean.getDistination_port());
			String tsdlfromdate = checkData(bean.getTsdlfromdate());
			String tsdltodate = checkData(bean.getTsdltodate());
			String linecode = checkData(bean.getLinecode());
			String wherecond = "";
			
			if (!checkNullValue(stackusageidlist).isEmpty()) {

				wherecond = wherecond + " and TRANS_DISCHARGE_LOAD.stack_usage_id   in ('" + stackusageidlist + "')";
				
				
			}
			
			if (!checkNullValue(stack).equals("")) {

				wherecond = wherecond + " AND line_code in('" + stack + "')";

			}
			
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {

				wherecond = wherecond + " AND LOAD_PORT in('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";

			}
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			
			if (!checkNullValue(linecode).equals("")) {
				wherecond = wherecond + " AND line_code in('" + linecode + "')";
			}
			
			if (!checkData(rotationnumber).equals("")) {
				wherecond = wherecond + "  and (trim(BOTH ' ' FROM trim(ROTATION_NUMBER))='" + rotationnumber + "')";
			}
			if (!checkData(loadrotation).equals("")) {
				wherecond = wherecond + "  and (trim(ROTATION_NO)=trim('" + loadrotation + "') or trim(load_ROTATION)=trim('" + loadrotation + "'))";
			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			if (!checkData(tsdlfromdate).equals("")) {
				wherecond = wherecond + " and exp_arrive_date::date>=to_date('"+tsdlfromdate+"','dd/mm/yyyy')";
			}
			if (!checkData(tsdltodate).equals("")) {
				wherecond = wherecond + " and exp_arrive_date::date<=to_date('"+tsdltodate+"','dd/mm/yyyy')";
			}
			
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}

			if (!checkNullValue(containerNo).equals("")) {

				wherecond = wherecond + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(customer).isEmpty()) {

				wherecond = wherecond + " and TRANS_DISCHARGE_LOAD.mlo  in ('" + customer + "')";
			}if (!checkNullValue(distination_port).equals("")) {
				wherecond += "  and distination_port like '" + distination_port + "'";
			}if (!checkNullValue(origin_port).equals("")) {
				wherecond += "  and origin_port like '%" + origin_port + "%'";
			}/*if (!checkNullValue(bean.getPod()).equals("")) {
				wherecond += "  and distination_port in( '" + bean.getPod() + "')";
			}if (!checkNullValue(bean.getPol()).equals("")) {
				wherecond += "  and origin_port like in('" + bean.getPol() + "')";
			}if (!checkNullValue(bean.getLoadrotation()).equals("")) {
				wherecond += "  and load_rotation like '%" + bean.getLoadrotation() + "%'";
			}if (!checkNullValue(bean.getPort_invoice_no()).equals("")) {
				wherecond += "  and rotation_number like '%" + bean.getPort_invoice_no() + "%'";
			}*/if (!checkNullValue(port).equals("")) {
				wherecond += "  and port_code_dis like '%" + port + "%'";
			}
			
if(bean.getMean()==true) {
//			System.out.println(TransSummaryQueryUtil.GET_CONTAINER_DETAIL + wherecond );
			list = jdbcTemplate.query(TransSummaryQueryUtil.GET_CONTAINER_DETAIL + wherecond , new BeanPropertyRowMapper<>(
					TransSummaryDtlBean.class));
}else {
//	System.out.println(TransSummaryQueryUtil.GET_CONTAINER_DETAIL + wherecond );
	list = jdbcTemplate.query(TransSummaryQueryUtil.GET_CONTAINER_DETAIL + wherecond , new BeanPropertyRowMapper<>(
			TransSummaryDtlBean.class));
}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public List<TransSummaryDtlBean> getTSDLReport(TransSummaryBean bean) {
		List<TransSummaryDtlBean> list = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String stackusageidlist = bean.getStackusageidlist();
			String pod = bean.getPod();
			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String customer = bean.getCustomer();
			String rotationnumber = checkData(bean.getRotation());
			String loadrotation = checkData(bean.getLoadrotation());
			String origin_port = checkData(bean.getOrigin_port());
			String distination_port = checkData(bean.getDistination_port());
			String tsdlfromdate = checkData(bean.getTsdlfromdate());
			String tsdltodate = checkData(bean.getTsdltodate());
			String linecode = bean.getLinecode();
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			
			if (!checkNullValue(stackusageidlist).isEmpty()) {

				wherecond = wherecond + " and TRANS_DISCHARGE_LOAD.stack_usage_id   in ('" + stackusageidlist + "')";
				
				
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {

				wherecond = wherecond + " AND LOAD_PORT in('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";

			}
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			
			if (!checkData(rotationnumber).equals("")) {
				wherecond = wherecond + "  and (trim(BOTH ' ' FROM trim(ROTATION_NUMBER))='" + rotationnumber + "')";
			}
			if (!checkData(loadrotation).equals("")) {
				wherecond = wherecond + "  and (trim(ROTATION_NO)=trim('" + loadrotation + "') or trim(load_ROTATION)=trim('" + loadrotation + "'))";
			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			if (!checkData(tsdlfromdate).equals("")) {
				wherecond = wherecond + " and exp_arrive_date::date>=to_date('"+tsdlfromdate+"','dd/mm/yyyy')";
			}
			if (!checkData(tsdltodate).equals("")) {
				wherecond = wherecond + " and exp_arrive_date::date<=to_date('"+tsdltodate+"','dd/mm/yyyy')";
			}
			
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}

			if (!checkNullValue(containerNo).equals("")) {

				wherecond = wherecond + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(linecode).equals("")) {

				wherecond = wherecond + " AND line_code in('" + linecode + "')";

			}
			if (!checkNullValue(customer).isEmpty()) {

				wherecond = wherecond + " and TRANS_DISCHARGE_LOAD.mlo  in ('" + customer + "')";
			}if (!checkNullValue(distination_port).equals("")) {
				wherecond += "  and distination_port like '" + distination_port + "'";
			}if (!checkNullValue(origin_port).equals("")) {
				wherecond += "  and origin_port like '%" + origin_port + "%'";
			}
			if (!checkNullValue(linecode).isEmpty() || !checkNullValue(linecode).equals("")) {
				wherecond = wherecond + " and TRANS_DISCHARGE_LOAD.line_code   in ('" + linecode + "')";
			}
			if (userId.equalsIgnoreCase("E833")) {
				wherecond = wherecond + " and AGENT_VOYAGE_NUMBER in (select voyage_id from voyage  where sector_id in ('GALEX','CSC')) ";
			}

//			System.out.println(TransSummaryQueryUtil.GET_TSDL_REPORT_DETAIL + wherecond);
			list = jdbcTemplate.query(TransSummaryQueryUtil.GET_TSDL_REPORT_DETAIL + wherecond, new BeanPropertyRowMapper<>(
					TransSummaryDtlBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	
	@Override
	public List<TransSummaryDtlBean> updateETA(TransSummaryResultBean bean) throws Exception {
		List<TransSummaryDtlBean> list = new ArrayList<>();
		
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			TransSummaryDtlBean sbean=bean.getTransDtlBean();
			jdbcTemplate.update(
					TransSummaryQueryUtil.UPDATE_ARRIVAL_DATE,
					new Object[] {sbean.getExp_arrive_date(),sbean.getAcknowledge(),sbean.getMrn_no(),userId,sbean.getRotation_number()});//sbean.getAgent_voyage_number(),
			
			jdbcTemplate.update(
					TransSummaryQueryUtil.UPDATE_ARRIVAL_STACKUSAGE,
					new Object[] {sbean.getStackusgtype(),userId,sbean.getTypeofactivity(),sbean.getDis_load_id()});//sbean.getAgent_voyage_number(),
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_STACK_USAGE_DETAIL, new Object[] {sbean.getDis_load_id()});

			//////////To avoid deletion and insertion of stack usages for ack,mrno,exp.arri.date amendment 16JUL2019///////////
//			for (Map row : rows) {
//				
//				if(checkNullValue(String.valueOf(row.get("stack_invoice_id"))).isEmpty()){
//					 jdbcTemplate.update(StackUsageQueryUtil.UPDATE_DATA_CONT_OTHER,new Object[]{String.valueOf(row.get("stack_usage_id"))});
//					 jdbcTemplate.update(StackUsageQueryUtil.DELPORT,new Object[]{String.valueOf(row.get("stack_usage_id"))});
//					 TransSummaryBean isbean = new TransSummaryBean();
//					 isbean.setShipmentterms("STACKUSAGE");
//					List<TransSummaryBean> slist = new ArrayList<>();
//					slist = getTransSummary(isbean,null);
//					insertStackUsage(slist, isbean);
//				}
//				 
//			}
			
			
			list=getDischargeData(bean.getTransbean());
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
		
	
	
	@Override
	public boolean updateActType(TransSummaryResultBean bean) throws Exception {
		boolean result=false;
		
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<TransSummaryDtlBean> lbean=bean.getTransSummaryDtlBean();
			int i=0;
			for(TransSummaryDtlBean sbean:lbean){

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_STACK_USAGE_DETAIL, new Object[] {sbean.getDis_load_id()});
				for (Map row : rows) {					
					if(checkNullValue(String.valueOf(row.get("stack_invoice_id"))).isEmpty()){
						jdbcTemplate.update( TransSummaryQueryUtil.UPDATE_ARRIVAL_STACKUSAGE, new Object[] {bean.getStackusage(),userId,bean.getActivityType(),sbean.getDis_load_id()});
					}
				}
//				for (Map row : rows) {			
//					if(checkNullValue(String.valueOf(row.get("stack_invoice_id"))).isEmpty()){
//						 jdbcTemplate.update(StackUsageQueryUtil.UPDATE_DATA_CONT_OTHER,new Object[]{String.valueOf(row.get("stack_usage_id"))});
//						 jdbcTemplate.update(StackUsageQueryUtil.DELPORT,new Object[]{String.valueOf(row.get("stack_usage_id"))});
//						 i++;
//					}
//				}
			}
			 
//			if(i>0){
//			
//			     	 TransSummaryBean isbean = new TransSummaryBean();
//					 isbean.setShipmentterms("STACKUSAGE");
//					List<TransSummaryBean> slist = new ArrayList<>();
//					slist = getTransSummary(isbean,null);
//					insertStackUsage(slist, isbean);
//				 
//					
//			}
		  
		
			result=true;
		
		}catch(Exception e){
			result=false;
		}
		return result;
	}

	private String getDoubleValue(String text) {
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

	public String checkNullValue(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	private int checkNullInteger(String value) {

		int t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				t = 0;
			} else {
				t = Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	private double checkNullDouble(String value) {

		double t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				t = 0;
			} else {
				t = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	@Override
	public List<Map<String, Object>> getExcelTransSummary(TransSummaryBean bean) {
		List<TransSummaryBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String rotation = bean.getRotation();
			System.out.println(rotation);
			String customer=bean.getCustomer();
			String origin_port = checkData(bean.getOrigin_port());
			String distination_port = checkData(bean.getDistination_port());
			String loadrotation = checkData(bean.getLoadrotation());
			String linecode = checkData(bean.getLinecode());
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				wherecond = wherecond + " AND LOAD_PORT in ('" + pol + "')";
			}
			if (!checkNullValue(pod).equals("")) {
				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";
			}
			if (!checkNullValue(port).equals("")) {
				wherecond = wherecond + " AND POT1 ='" + port + "'";
			}

			if (!checkNullValue(shipementterms).equals("")) {
				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			
			if (!checkNullValue(linecode).equals("")) {
				wherecond = wherecond + " AND line_code in('" + linecode + "')";
			}
			
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}

			if (!checkData(rotation).equals("")) {
				wherecond = wherecond +  "  and (trim(BOTH ' ' FROM trim(rotation_number))='" + rotation + "'  )";
			}
			if (!checkData(loadrotation).equals("")) {
				wherecond = wherecond +  "  and (trim(VOYPORT.rotation_no)=trim('" + loadrotation + "') or trim(load_ROTATION)=trim('" + loadrotation + "'))  ";
			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			if (!checkNullValue(customer).equals("")) {

				wherecond = wherecond + " AND trans_discharge_load.mlo in( '" + customer + "')";

			}
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}
			if (!checkData(distination_port).equals("")) {
				wherecond = wherecond +  "  and distination_port like '" + distination_port + "'";
			}if (!checkData(origin_port).equals("")) {
				wherecond = wherecond +  "  and origin_port like '%" + origin_port + "%'";
			}
			if (userId.equalsIgnoreCase("E833")) {
				wherecond = wherecond +  " and AGENT_VOYAGE_NUMBER in (select voyage_id from voyage  where sector_id in ('GALEX','CSC')) ";
			}
			/*if (wherecond.isEmpty()) {
				wherecond = " limit 100";
			}*/
//			wherecond =wherecond+" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Discharge')";
			wherecond =wherecond+" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Discharge') and (trans_discharge_load.reversed is null or trans_discharge_load.reversed='' or trans_discharge_load.reversed='N')";
			
			System.out
					.println(TransSummaryQueryUtil.GET_TBL_DETAILS
							+ wherecond
							+ "GROUP BY rotation_no,payer_id,sub_slot,STACK_USAGE,load_vessel,load_rotation,ROTATION_NUMBER,EXP_ARRIVE_DATE,SHIPMENT_TERM, TRANS_DISCHARGE_LOAD.MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER, CURR_ROTATION, CURR_VOYAGE,VOYPORT.ETA,PORT_CODE_DIS,total_weight )");
			rows = jdbcTemplate
					.queryForList(
							TransSummaryQueryUtil.GET_TBL_DETAILS
									+ wherecond
									+ " GROUP BY rotation_no,payer_id,sub_slot,STACK_USAGE,load_vessel,load_rotation,ROTATION_NUMBER,EXP_ARRIVE_DATE,SHIPMENT_TERM, TRANS_DISCHARGE_LOAD.MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER, CURR_ROTATION,CURR_VOYAGE,VOYPORT.ETA,PORT_CODE_DIS,total_weight ) A",
							new Object[] {});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getLoadTransSummary(TransSummaryBean bean) {
		List<TransSummaryBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String customer=bean.getCustomer();
			String rotation=bean.getRotation();
			String loadrotation = checkData(bean.getLoadrotation());
			String linecode = checkData(bean.getLinecode());
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				wherecond = wherecond + " AND LOAD_PORT in ('" + pol + "')";
			}
			if (!checkNullValue(pod).equals("")) {
				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";
			}
			if (!checkNullValue(port).equals("")) {
				wherecond = wherecond + " AND POT1 ='" + port + "'";
			}
			
			if (!checkNullValue(linecode).equals("")) {
				wherecond = wherecond + " AND line_code in('" + linecode + "')";
			}

			if (!checkNullValue(shipementterms).equals("")) {
				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
		
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			if (!checkData(rotation).equals("")) {
				wherecond = wherecond +  "  and (trim(BOTH ' ' FROM trim(rotation_number))='" + rotation + "')";
			}if (!checkData(loadrotation).equals("")) {
				wherecond = wherecond +  "  and (trim(VOYPORT.rotation_no)=trim('" + loadrotation + "') or trim(load_ROTATION)=trim('" + loadrotation + "') ) ";
			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}
			if (!checkNullValue(customer).equals("")) {

				wherecond = wherecond + " AND trans_discharge_load.mlo in ( '" + customer + "')";

			}
//			wherecond =wherecond+ " and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Load')";
			wherecond =wherecond+ " and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Load') and (trans_discharge_load.reversed is null or trans_discharge_load.reversed='' or trans_discharge_load.reversed='N')";
			
			/*if (wherecond.isEmpty()) {
				wherecond = " limit 100";
			}*/
			wherecond = wherecond + " AND TRANS_DISCHARGE_LOAD.CURR_VOYAGE is not null and   coalesce(trim(CURR_VOYAGE),'')<>''  ";

			System.out
					.println(TransSummaryQueryUtil.GET_TBL_DETAILS
							+ wherecond
							+ " GROUP BY rotation_no,payer_id,sub_slot,PORT_CODE_DIS,STACK_USAGE,load_vessel,load_rotation,ROTATION_NUMBER,EXP_ARRIVE_DATE,SHIPMENT_TERM, TRANS_DISCHARGE_LOAD.MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER, CURR_VOYAGE,CURR_ROTATION,VOYPORT.ETA,PORT_CODE_DIS,total_weight) a");
			rows = jdbcTemplate
					.queryForList(
							TransSummaryQueryUtil.GET_TBL_DETAILS
									+ wherecond
									+ " GROUP BY rotation_no,payer_id,sub_slot,PORT_CODE_DIS,STACK_USAGE,load_vessel,load_rotation,ROTATION_NUMBER,EXP_ARRIVE_DATE,SHIPMENT_TERM, TRANS_DISCHARGE_LOAD.MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,CURR_VOYAGE,CURR_ROTATION,VOYPORT.ETA,PORT_CODE_DIS,total_weight) a",
							new Object[] {});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getMailTransSummary(String columnname, String bookingdetail) {
		List<TransSummaryBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String wherecond = " AND " + columnname + " in (" + bookingdetail + ")";

//			System.out.println(TransSummaryQueryUtil.GET_MAIL_DATA);
			rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_MAIL_DATA + wherecond+" order by tb.book_dtl_id desc ", new Object[] {});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<TransSummaryBean> getTransSummary(TransSummaryBean bean,List<String> tdlLoadIdforSTACK) {
		List<TransSummaryBean> list = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();
			String datafrom = bean.getDatafrom();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String rotation=bean.getRotation();
			String loadrotation = checkData(bean.getLoadrotation());
//			String stackusage =bean.getStackusage();
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				wherecond = wherecond + " AND LOAD_PORT in ('" + pol + "')";
			}
			if (!checkNullValue(pod).equals("")) {
				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";
			}
			if (!checkNullValue(port).equals("")) {
				wherecond = wherecond + " AND POT1 ='" + port + "'";
			}
			if (!checkNullValue(containerNo).equals("")) {
				wherecond = wherecond + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).isEmpty()) {
				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')  ";
				if(shipementterms.equals("STACKUSAGE") || shipementterms.equals("FICY")){
					wherecond = wherecond + " and stack_usage='Y' and stack_usage_id is null and null_or_empty(reversed,'N')!='Y'  ";
				}
			} 

			if ((checkNullValue(shipementterms).equals("STACKUSAGE") || checkNullValue(shipementterms).equals("FICY")) ) {
				if(tdlLoadIdforSTACK!=null && tdlLoadIdforSTACK.size()>0 ){
					wherecond = wherecond + " and (dis_load_id  in (select unnest(string_to_array('"+StringUtils.join(tdlLoadIdforSTACK, ',')+"', ',')) )) ";
				}
				
				wherecond = wherecond + "  and  (STACK_USAGE_ID is null or  coalesce(trim(STACK_USAGE_ID),'')='')  ";
			} else {
				wherecond = wherecond + "    and (CURR_VOYAGE is null or  coalesce(trim(CURR_VOYAGE),'')='') ";
			}
			
//			if (checkNullValue(shipementterms).equals("STACKUSAGE") || checkNullValue(shipementterms).equals("FICY")) {
//				wherecond = wherecond + " and STACK_USAGE ='Y'  ";
//			}

			
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%' ";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%' ";

			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}if (!checkData(rotation).equals("")) {
				wherecond = wherecond +  "  and (trim(BOTH ' ' FROM trim(rotation_number))='" + rotation + "')";
			}if (!checkData(loadrotation).equals("")) {
				wherecond = wherecond +  "  and (load_rotation='" + loadrotation + "' or CURR_ROTATION='" + loadrotation + "')";
			}
			/*if (wherecond.isEmpty()) {
				wherecond = " limit 100";
			}*/
			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(
							TransSummaryQueryUtil.GET_TRANS_SUMMARY
									+ wherecond
									+ " GROUP BY STACK_USAGE,SHIPMENT_TERM, MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,"
									+ " LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,TRANS_DISCHARGE_LOAD.load_vessel,"
									+ "TRANS_DISCHARGE_LOAD.load_rotation,payer_id,sub_slot,exp_arrive_date,stackusg_type "
									+ "       " + "      ) a", new Object[] {});

//			System.out.println(TransSummaryQueryUtil.GET_TRANS_SUMMARY + wherecond
//					+ " GROUP BY STACK_USAGE,SHIPMENT_TERM, MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,LINE_CODE,"
//					+ " VESSEL_NAME,AGENT_VOYAGE_NUMBER,TRANS_DISCHARGE_LOAD.load_vessel,TRANS_DISCHARGE_LOAD.load_rotation,payer_id,sub_slot,exp_arrive_date,stackusg_type "
//					+ "       " + "      ) a");

			for (Map row : rows) {
				TransSummaryBean lbean = new TransSummaryBean();
				lbean.setCountcontainer(checkNullValue(String.valueOf(row.get("countcontainer"))));
				lbean.setStackusage(checkNullValue(String.valueOf(row.get("STACK_USAGE"))));
				lbean.setLoadId(checkNullValue(String.valueOf(row.get("DIS_LOAD_ID"))));
				lbean.setShipmentterms(checkNullValue(String.valueOf(row.get("SHIPMENT_TERM"))));
				lbean.setCustomershortname(checkNullValue(String.valueOf(row.get("MLOSHORTNAME"))));
				lbean.setCustomer(checkNullValue(String.valueOf(row.get("MLO"))));
				lbean.setOriginport(checkNullValue(String.valueOf(row.get("ORIGIN_PORT"))));
				lbean.setPol(checkNullValue(String.valueOf(row.get("LOAD_PORT"))));
				lbean.setPot1(checkNullValue(String.valueOf(row.get("pot1"))));
				lbean.setPot2(checkNullValue(String.valueOf(row.get("pot2"))));
				lbean.setPot3(checkNullValue(String.valueOf(row.get("pot3"))));
				lbean.setPod(checkNullValue(String.valueOf(row.get("DISTINATION_PORT"))));
				lbean.setLinecode(checkNullValue(String.valueOf(row.get("LINE_CODE"))));
				lbean.setVessel(checkNullValue(String.valueOf(row.get("VESSEL_NAME"))));
				lbean.setVoyage(checkNullValue(String.valueOf(row.get("AGENT_VOYAGE_NUMBER"))));
				lbean.setLoadvessel(checkNullValue(String.valueOf(row.get("load_vessel"))));
				lbean.setLoadrotation(checkNullValue(String.valueOf(row.get("load_rotation"))));
				lbean.setRemarks("  EX.VOY  " + checkNullValue(String.valueOf(row.get("AGENT_VOYAGE_NUMBER"))) + " EX.POL " + checkNullValue(String.valueOf(row.get("ORIGIN_PORT")))+"  "+checkNullValue(String.valueOf(row.get("remarks"))));
				lbean.setD20(checkNullInteger(String.valueOf(row.get("D20"))));
				lbean.setD40(checkNullInteger(String.valueOf(row.get("D40"))));
				lbean.setD45(checkNullInteger(String.valueOf(row.get("D45"))));
				lbean.setM20(checkNullInteger(String.valueOf(row.get("M20"))));
				lbean.setM40(checkNullInteger(String.valueOf(row.get("M40"))));
				lbean.setM45(checkNullInteger(String.valueOf(row.get("M45"))));
				lbean.setR20(checkNullInteger(String.valueOf(row.get("R20"))));
				lbean.setR40(checkNullInteger(String.valueOf(row.get("R40"))));
				lbean.setRi20(checkNullInteger(String.valueOf(row.get("RI20"))));
				lbean.setRi40(checkNullInteger(String.valueOf(row.get("RI40"))));
				lbean.setOog20(checkNullInteger(String.valueOf(row.get("OOG20"))));
				lbean.setOog40(checkNullInteger(String.valueOf(row.get("OOG40"))));

				lbean.setDi20(checkNullInteger(String.valueOf(row.get("DI20"))));
				lbean.setDi40(checkNullInteger(String.valueOf(row.get("DI40"))));

				lbean.setMi20(checkNullInteger(String.valueOf(row.get("MI20"))));
				lbean.setMi40(checkNullInteger(String.valueOf(row.get("MI40"))));

				lbean.setDh40(checkNullInteger(String.valueOf(row.get("DH40"))));
				lbean.setRh40(checkNullInteger(String.valueOf(row.get("RH40"))));
				lbean.setMh40(checkNullInteger(String.valueOf(row.get("MH40"))));

				lbean.setImc5120(checkNullInteger(String.valueOf(row.get("IMC5120"))));
				lbean.setImc5140(checkNullInteger(String.valueOf(row.get("IMC5140"))));

				lbean.setTotalteus(checkNullInteger(String.valueOf(row.get("TOTAL_TEUES"))));

				lbean.setWeight(checkNullDouble(String.valueOf(row.get("WEIGHT")))/10);
				lbean.setBookingDtl("");
				lbean.setBookingexits(0);
				lbean.setTransDtlId("");
				lbean.setLoadApprove("N");
				lbean.setExp_arrive_date(checkNullValue(String.valueOf(row.get("exp_arrive_date"))));
				
				lbean.setPayerid(checkNullValue(String.valueOf(row.get("payer_id"))));
				lbean.setSubslot(checkNullValue(String.valueOf(row.get("sub_slot"))).isEmpty()?"BA1000":checkNullValue(String.valueOf(row.get("sub_slot"))));
				if (lbean.getShipmentterms().toUpperCase().equals("TBL")) {
					List<Map<String, Object>> bookrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.CHECK_BOOKING, new Object[] {
							lbean.getPol(), lbean.getPot1(), lbean.getPod(), lbean.getCustomer(), lbean.getVoyage() });

					for (Map brow : bookrows) {
						lbean.setBookingDtl(checkNullValue(String.valueOf(brow.get("BOOKING_REQ_DTL_ID"))));
						lbean.setTransDtlId(checkNullValue(String.valueOf(brow.get("TRANSHIPMENT_DTL_ID"))));
						lbean.setBookingexits(1);
						int count = 0;
						System.out.println("book -" + lbean.getBookingDtl());
						List<Map<String, Object>> loading = jdbcTemplate.queryForList(TransSummaryQueryUtil.CHECK_LOADING_APPROVE,
								new Object[] { lbean.getBookingDtl() });

						for (Map cont : loading) {
							count = checkNullInteger(String.valueOf(cont.get("countdata")));
						}
						if (count > 0) {
							lbean.setLoadApprove("Y");
						} else {
							lbean.setLoadApprove("N");
						}

					}
				}

				list.add(lbean);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	

	@Override
	public String insertBooking(List<TransSummaryBean> list, TransSummaryBean bean, StringBuffer bookingIds) {
		String alertMsg = "";
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String ipol = bean.getPol();
			String ipod = bean.getPod();
			String polseq = "0", podseq = "0";
			String pol = "", pod = "";
			String email = bean.getEmail();

			if (checkNullValue(bean.getPol()).indexOf("-") != -1) {
				String[] polarr = bean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}

			if (checkNullValue(bean.getPod()).indexOf("-") != -1) {
				String[] podarr = bean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}

			if (checkNullValue(email).indexOf(",") != -1) {
				String[] emailarr = email.split(",");
				for (int i = 0; i < emailarr.length; i++) {
					int value = jdbcTemplate.update(TransSummaryQueryUtil.INSERT_EMAIL, new Object[] { checkNullValue(emailarr[i]) });
				}

			} else {
				int value = jdbcTemplate.update(TransSummaryQueryUtil.INSERT_EMAIL, new Object[] { checkNullValue(email) });
			}
			String rotationNo = "";

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			int j = 0;
			List<Map<String, Object>> rotrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_VOYAGE_ROTATION, new Object[] { voyage, polseq });

			for (Map vrow : rotrows) {
				rotationNo = checkNullValue(String.valueOf(vrow.get("ROTATION_NO")));
			}
			for (int i = 0; i < list.size(); i++) {
				TransSummaryBean listbean = list.get(i);
				String mlo = listbean.getCustomer();
				String mloshort = listbean.getCustomershortname();
				String bookingRequestNo = "";
				String sectorCode = "";
				String transType = "BOOKING";
				String mode = "A";

				if (!checkNullValue(mlo).isEmpty() && !checkNullValue(mloshort).isEmpty()) {
					String bookingDetailId = generateBookingDetailNo(pol, pod);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { vessel, voyage });

					for (Map vrow : rows) {
						bookingRequestNo = checkNullValue(String.valueOf(vrow.get("BOOK_REQ_ID")));
					}
					List<Map<String, Object>> secrows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_VOYAGE_SECTOR, new Object[] { voyage });

					for (Map vrow : secrows) {
						sectorCode = checkNullValue(String.valueOf(vrow.get("sector_id")));
					}
					if (bookingRequestNo.isEmpty()) {
						bookingRequestNo = generateBookingRequestNo();

						jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_HEADER, new Object[] { bookingRequestNo, vessel, voyage, sectorCode,
								transType, mode, userId });

					}

					String shipment = "";
					String special = "";
					if (listbean.getShipmentterms().equalsIgnoreCase("CYFO")) {
						shipment = "CY/FO";
					} else if (listbean.getShipmentterms().equalsIgnoreCase("FICY")) {
						shipment = "FI/CY";
					} else if (listbean.getShipmentterms().equalsIgnoreCase("FIFO")) {
						shipment = "FIFO";
					} else if (listbean.getShipmentterms().equalsIgnoreCase("CYTK")) {
						shipment = "CYTK";
					} else if (listbean.getShipmentterms().equalsIgnoreCase("STACKUSAGE")) {
						special = "Stack Usage";
					}
					
					if (listbean.getStackusage().equalsIgnoreCase("Y")) {
						special = "Stack Usage";
					}

					int flag = 0;

					if (listbean.getShipmentterms().equalsIgnoreCase("CYFO") || listbean.getShipmentterms().equalsIgnoreCase("FICY") || listbean.getShipmentterms().equalsIgnoreCase("CYTK") 
							|| !pod.equals(listbean.getPod())) {
						flag = 1;
					}

					/*
					 * List<Map<String, Object>> rowimco =
					 * jdbcTemplate.queryForList
					 * (TransSummaryQueryUtil.GET_OOG_IMCO_UNNO +
					 * " where DIS_LOAD_ID " + "in ('" + listbean.getLoadId() +
					 * "')", new Object[] {});
					 * 
					 * int imco = 0; int unno = 0; int oog = 0; for (Map rowmco
					 * : rowimco) { imco =
					 * checkNullInteger(String.valueOf(rowmco.get("imco")));
					 * unno =
					 * checkNullInteger(String.valueOf(rowmco.get("unno"))); oog
					 * = checkNullInteger(String.valueOf(rowmco.get("oog"))); }
					 */
					String remarks = listbean.getRemarks();

					/*
					 * " Ex Voyage: " + listbean.getVoyage() + " ORIGIN PORT: "
					 * + listbean.getPol() + " " + imco + "*" +
					 * listbean.getCountcontainer() + " IMCO " + unno + "*" +
					 * listbean.getCountcontainer() + " UNNO " + oog + "*" +
					 * listbean.getCountcontainer() + " OOG "
					 */

					Timestamp timeStampDate = new Timestamp(new Date().getTime());
					if (!listbean.getShipmentterms().equalsIgnoreCase("TBL")) {
						Object[] paramDtl = new Object[] { bookingDetailId, bookingRequestNo, listbean.getCustomer(), pol, pod, listbean.getPod(),
								"BA1000", "BA1000", listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(),
								listbean.getD45(), listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(),
								listbean.getRi20(), listbean.getRi40(), listbean.getMh40(), listbean.getDh40(), listbean.getRh40(),
								listbean.getDi20(), listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), 0, 0, listbean.getTotalteus(),
								listbean.getWeight(), 0, remarks, 0, listbean.getImc5120(), listbean.getImc5140(), "VERESK", null, null, shipment,
								"P", flag, listbean.getCustomer(), userId, polseq, podseq, timeStampDate, special, null };
						jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramDtl);

						String loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);

						if ((listbean.getShipmentterms().equalsIgnoreCase("CYFO") || listbean.getShipmentterms().equalsIgnoreCase("FICY") || listbean.getShipmentterms().equalsIgnoreCase("CYTK") || !pod
								.equals(listbean.getPod())) && !listbean.getShipmentterms().equalsIgnoreCase("TBL")) {

						}
						int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
								Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.DOUBLE, Types.INTEGER, Types.VARCHAR,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
						Object[] paramsDtl = new Object[] { loadingid, bookingDetailId, voyage, mlo, pol, polseq, pod, podseq, listbean.getPod(),
								listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(), listbean.getD45(),
								listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(),
								listbean.getRi40(), listbean.getMh40(), listbean.getDh40(), listbean.getRh40(), listbean.getDi20(),
								listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), 0, 0, listbean.getTotalteus(), listbean.getWeight(), 0,
								remarks, 0, listbean.getImc5120(), listbean.getImc5140(), "VERESK", null, null, shipment, listbean.getCustomer(),
								"B", null, "BA1000", userId, flag, "BA1000", special, 'N', null };

						int value = jdbcTemplate.update(TransSummaryQueryUtil.SInsertCorrectionLoadingSummary, paramsDtl, typesDtl);

						jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET BOOK_DTL_ID ='" + bookingDetailId + "',CURR_VESSEL='" + vessel + "',"
								+ "CURR_VOYAGE='" + voyage + "',CURR_ROTATION='" + rotationNo + "',MODIFIED_BY='" + userId + "'"
								+ ",MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')");

						String query = "update BOOKING_REQUEST_DETAIL set APPROVED_BY = '" + userId
								+ "', APPROVED_DATE = now(), STATUS='P' where BOOK_DTL_ID = '" + bookingDetailId + "'";
						value = jdbcTemplate.update(query);
						if (listbean.getStackusage().equalsIgnoreCase("Y")) {
							String stackUsageId = jdbcTemplate.queryForObject(StackUsageQueryUtil.getBillIdAutoIncrement, new Object[] {},
									String.class);

							jdbcTemplate.update(
									TransSummaryQueryUtil.GET_STACK_USAGE,
									new Object[] { stackUsageId, listbean.getCustomer(), listbean.getVoyage(), voyage, listbean.getD20(),
											listbean.getD40(), listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(),
											listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(),
											listbean.getRi40(), userId, (listbean.getDi20()+listbean.getMi20()),(listbean.getDi40()+listbean.getMi40()), listbean.getImc5120(), listbean.getImc5140(), listbean.getPol(),
											listbean.getPod(), listbean.getPod() });

							jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET stack_usage_id ='" + stackUsageId + "'" + " WHERE null_or_empty(stack_usage_id)=true and DIS_LOAD_ID IN ('"
									+ listbean.getLoadId() + "')");

						}

						if (i > 0) {
							bookingIds.append(",");
						}
						bookingIds.append("'" + bookingDetailId + "'");

						if ((listbean.getShipmentterms().equalsIgnoreCase("CYFO") || listbean.getShipmentterms().equalsIgnoreCase("FICY") || listbean.getShipmentterms().equalsIgnoreCase("CYTK") || !pod
								.equals(listbean.getPod())) && !listbean.getShipmentterms().equalsIgnoreCase("TBL")) {
							String transbookreqid = generateTranshipmentBookingNo();
							String transDtlId = generateTranshipmentDetailId();
							String trasnbookdtlId = generateTransBookingDetailNo();
							int rowCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.checkAvailVoyageforT, new Object[] { vessel, voyage },
									Integer.class);

							if (rowCount > 0) {
								transbookreqid = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getTRansReqId, new Object[] { vessel, voyage },
										String.class);
							} else {
								jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, new Object[] { transbookreqid,
										timeStampDate, vessel, voyage, sectorCode, "BA1000", "TRANSBOOKING", 4, "A", userId });

							}
							if (checkNullValue(listbean.getPot3()).equals(checkNullValue(listbean.getPod()))
									|| checkNullValue(listbean.getPot3()).equals(checkNullValue(listbean.getPot2()))) {
								listbean.setPot3("");
							}
							if (checkNullValue(listbean.getPot2()).equals(pod)) {
								listbean.setPot2("");
							}

							String transhipmentSelect = "1";

							if (!checkNullValue(pod).isEmpty() && !checkNullValue(listbean.getPot2()).isEmpty()
									&& !checkNullValue(listbean.getPot3()).isEmpty()) {
								transhipmentSelect = "3";
							} else if (!checkNullValue(pod).isEmpty() && !checkNullValue(listbean.getPot2()).isEmpty()) {
								transhipmentSelect = "2";
							}

							int Flag23 = 0, Flag34 = 0, Flag4F = 0;

							if (transhipmentSelect.equals("1")) {
								Flag23 = 6;
								Flag34 = 6;
								Flag4F = 6;
							} else if (transhipmentSelect.equals("2")) {
								Flag34 = 6;
								Flag4F = 6;
							} else if (transhipmentSelect.equals("3")) {
								Flag4F = 6;
							}

							jdbcTemplate.update(
									TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL,
									new Object[] { trasnbookdtlId, transDtlId, transbookreqid, listbean.getCustomer(), pol, polseq, pod,
											listbean.getPot2(), listbean.getPot3(), null, listbean.getPod(), listbean.getM20(), listbean.getM40(),
											listbean.getM45(), listbean.getD20(), listbean.getD40(), listbean.getD45(), listbean.getR20(),
											listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(),
											listbean.getMh40(), listbean.getDh40(), listbean.getRh40(), listbean.getDi20(), listbean.getDi40(),
											// DI45, OOGI20, OOGI40, FLEXI_20, FLEXI_40 have no getter on TransSummaryBean
											0, listbean.getMi20(), listbean.getMi40(), 0, 0, 0, 0, 0, 0,
											listbean.getTotalteus(), listbean.getWeight(), 0, remarks,
											0, listbean.getImc5120(), listbean.getImc5140(), "VERESK", null, null, shipment, "P",
											listbean.getCustomer(), "1", "1", "I", podseq, "nosplit", userId, 1, 0, Flag23, Flag34, Flag4F, "BA1000",
											bookingDetailId, special, listbean.getBillingTerms(), transhipmentSelect, null, "BA1000", null });

						}

					} else {

						Object[] paramsDtl = new Object[] { bookingDetailId, listbean.getTransDtlId(), bookingRequestNo, listbean.getCustomer(), pol,
								pod, "BA1000", listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(),
								listbean.getD45(), listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(),
								listbean.getRi20(), listbean.getRi40(), listbean.getMh40(), listbean.getDh40(), listbean.getRh40(),
								listbean.getDi20(), listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), listbean.getTotalteus(),
								listbean.getWeight(), 0, remarks, 0, "VERESK", null, null, shipment, "P", listbean.getCustomer(), userId, polseq,
								podseq, listbean.getVoyage(), 0, 0, listbean.getImc5120(), listbean.getImc5140(), special, listbean.getPod(), "MARSALINER" };
						int rowDtlDir = jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_DETAIL, paramsDtl);

						String loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);

						String query = "update BOOKING_REQUEST_DETAIL set APPROVED_BY = '" + userId
								+ "', APPROVED_DATE = now(), STATUS='P' where BOOK_DTL_ID = '" + bookingDetailId + "'";
						int valueu = jdbcTemplate.update(query);

						if (i > 0) {
							bookingIds.append(",");
						}
						bookingIds.append("'" + bookingDetailId + "'");
						jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET BOOK_DTL_ID ='" + bookingDetailId + "',CURR_VESSEL='" + vessel + "',"
								+ "CURR_VOYAGE='" + voyage + "',CURR_ROTATION='" + rotationNo + "',MODIFIED_BY='" + userId + "'"
								+ ",MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')");

						List<Map<String, Object>> rowss = jdbcTemplate.queryForList(TransLoadingQueryUtil.FIND_FLAG, new Object[] { pol, pod,
								listbean.getTransDtlId() });
						int count = 0;
						for (Map mrows : rowss) {
							String trandetId = String.valueOf(mrows.get("TRANSHIPMENT_DTL_ID"));
							String flagId = String.valueOf(mrows.get("flag"));
							flag = 1;
							if (flagId.equals("FLAG12")) {
								flag = 2;
							} else if (flagId.equals("FLAG23")) {
								flag = 3;
							} else if (flagId.equals("FLAG34")) {
								flag = 4;
							} else if (flagId.equals("FLAG4F")) {
								flag = 5;
							}
							int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
									Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.DOUBLE, Types.INTEGER, Types.VARCHAR,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
									Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
									Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };

							Object[] paramsDtsl = new Object[] { loadingid, bookingDetailId, voyage, mlo, pol, polseq, pod, podseq,
									listbean.getPod(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(),
									listbean.getD45(), listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(),
									listbean.getRi20(), listbean.getRi40(), listbean.getMh40(), listbean.getDh40(), listbean.getRh40(),
									listbean.getDi20(), listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), 0, 0, listbean.getTotalteus(),
									listbean.getWeight(), 0, remarks, 0, listbean.getImc5120(), listbean.getImc5140(), "VERESK", null, null,
									shipment, listbean.getCustomer(), "C", null, "BA1000", userId, flag, "BA1000", special, 'N', null };

							int value = jdbcTemplate.update(TransSummaryQueryUtil.SInsertCorrectionLoadingSummary, paramsDtsl);
							jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BOOKING_DEATILS, new Object[] { flag, bookingDetailId });
							List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_COUNT_CONTAINER, new Object[] {
									trandetId, trandetId, pol, pod });

							for (Map drow : drows) {
								count = Integer.parseInt(String.valueOf(drow.get("countdta")));
							}
							if (count > 0) {
								String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + flagId + " = ?  where TRANSHIPMENT_DTL_ID = ?";
								jdbcTemplate.update(updateFlag, new Object[] { 1, trandetId });

							}
						}

					}
					j++;
				}

			}

			alertMsg = "Booking created successfully";
		} catch (Exception e) {
			e.printStackTrace();
			alertMsg = "Unable insert booking. " + e.getMessage();
		}
		return alertMsg;
	}

	@Override
	public TransDischargeUploadAlertBean insertStackUsage(List<TransSummaryBean> list, TransSummaryBean bean) {
		String alertMsg = "";
		String stackUsageId = "";
		TransDischargeUploadAlertBean main = new TransDischargeUploadAlertBean();
		List<String> stackUsage = new ArrayList<>();
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String ipol = bean.getPol();
			String ipod = bean.getPod();
			String polseq = "0", podseq = "0";
			String pol = "", pod = "";
			String email = bean.getEmail();

			if (checkNullValue(bean.getPol()).indexOf("-") != -1) {
				String[] polarr = bean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}

			if (checkNullValue(bean.getPod()).indexOf("-") != -1) {
				String[] podarr = bean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			int j = 0;
			for (int i = 0; i < list.size(); i++) {
				TransSummaryBean listbean = list.get(i);
				stackUsageId = jdbcTemplate.queryForObject(StackUsageQueryUtil.getBillIdAutoIncrement, new Object[] {}, String.class);

				jdbcTemplate.update(
						TransSummaryQueryUtil.GET_STACK_USAGE,
						new Object[] { stackUsageId, listbean.getCustomer(), listbean.getVoyage(), listbean.getLoadvessel(), listbean.getD20(),
								listbean.getD40(), listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getR20(),
								listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), userId,
								(listbean.getDi20()+listbean.getMi20()),(listbean.getDi40()+listbean.getMi40()), listbean.getImc5120(), listbean.getImc5140(), listbean.getPol(), listbean.getPod(), listbean.getPod(),listbean.getExp_arrive_date() });

				jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET stack_usage_id ='" + stackUsageId + "',MODIFIED_BY='" + userId
						+ "',MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')");


				stackUsage.add(stackUsageId);
				
				List<Map<String, Object>> rowdb = getMailTransSummary("T.DIS_LOAD_ID", "'" + listbean.getLoadId() + "'");
				String loaddat = TransModuleMailFormat.generateTransSummaryForMail(bean, rowdb);
				String cust = listbean.getCustomer();
				String emailId = getAgentEmailId(cust);
				
				  String bookingAgentEmail = getBookingAgentEmailId("T.DIS_LOAD_ID",listbean.getLoadId());
				  
				  if(!bookingAgentEmail.equals("")){
					  emailId = emailId +","+ bookingAgentEmail; 
				  }

				  if("CICT".equals(listbean.getPol()) || "JCT".equals(listbean.getPol()) || "SAGT".equals(listbean.getPol()) 
						  || "CICT".equals(listbean.getPod()) || "JCT".equals(listbean.getPod()) || "SAGT".equals(listbean.getPod())){
					  emailId = emailId +",oshadie@gfslanka.com"; 
				  }
				TransModuleMailFormat.sendMail(emailId, loaddat);

			}
			alertMsg = "Stack usage Saved Successfully";
			main.setStackUsage(stackUsage);
		} catch (Exception e) {
			e.printStackTrace();

			alertMsg = "Unable to save Stack Usage" + e.getMessage();
		}
		main.setAlert(alertMsg);
		return main;
	}
	
	@Override
	public List<String> insertFICY(List<TransSummaryBean> list, TransSummaryBean bean) {
		String alertMsg = ""; String stackUsageId = "";

		List<String> stackUsage = new ArrayList<>();
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String ipol = bean.getPol();
			String ipod = bean.getPod();
			String polseq = "0", podseq = "0";
			String pol = "", pod = "";
			String email = bean.getEmail();

			if (checkNullValue(bean.getPol()).indexOf("-") != -1) {
				String[] polarr = bean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}

			if (checkNullValue(bean.getPod()).indexOf("-") != -1) {
				String[] podarr = bean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			int j = 0;
			for (int i = 0; i < list.size(); i++) {
				TransSummaryBean listbean = list.get(i);
				stackUsageId = jdbcTemplate.queryForObject(StackUsageQueryUtil.FICYAutoIncrement, new Object[] {}, String.class);

				jdbcTemplate.update(
						TransSummaryQueryUtil.GET_STACK_USAGE,
						new Object[] { stackUsageId, listbean.getCustomer(), listbean.getVoyage(), listbean.getLoadvessel(), listbean.getD20(),
								listbean.getD40(), listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getR20(),
								listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), userId,
								(listbean.getDi20()+listbean.getMi20()),(listbean.getDi40()+listbean.getMi40()), listbean.getImc5120(), listbean.getImc5140(), listbean.getPol(), listbean.getPod(), listbean.getPod(),listbean.getExp_arrive_date() });

				jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET stack_usage_id ='" + stackUsageId + "',MODIFIED_BY='" + userId
						+ "',MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')");



				stackUsage.add(stackUsageId);
				List<Map<String, Object>> rowdb = getMailTransSummary("T.DIS_LOAD_ID", "'" + listbean.getLoadId() + "'");
				String loaddat = TransModuleMailFormat.generateTransSummaryForMail(bean, rowdb);
				String cust = listbean.getCustomer();
				String emailId = getAgentEmailId(cust);
				
				  String bookingAgentEmail = getBookingAgentEmailId("T.DIS_LOAD_ID",listbean.getLoadId());
				  
				  if(!bookingAgentEmail.equals("")){
					  emailId = emailId +","+ bookingAgentEmail; 
				  }

				  if("CICT".equals(listbean.getPol()) || "JCT".equals(listbean.getPol()) || "SAGT".equals(listbean.getPol()) 
						  || "CICT".equals(listbean.getPod()) || "JCT".equals(listbean.getPod()) || "SAGT".equals(listbean.getPod())){
					  emailId = emailId +",oshadie@gfslanka.com"; 
				  }
				  
				  
				TransModuleMailFormat.sendMail(emailId, loaddat);

			}
			alertMsg = "FICY Saved Successfully";
		} catch (Exception e) {
			e.printStackTrace();

			alertMsg = "Unable to save FICY" + e.getMessage();
		}
		return stackUsage;
	}
	
	
	@Override
	public String getBookingAgentEmailId(String columnname,String transId) {
		
		String emails = "",emails1="";
		
		try {
			
	    List<Map<String, Object>> erows = jdbcTemplate.queryForList(TransSummaryQueryUtil.get_booking_agent_mail+ " and "+columnname+" IN ('" + transId + "') ", new Object[] {});
		  for (Map row : erows) {
			  emails = checkData(String.valueOf(row.get("email")));
		  }
		  
//		  erows = jdbcTemplate.queryForList(TransSummaryQueryUtil.get_booking_agent_mail_TDL+ " and "+columnname+" IN ('" + transId + "') ", new Object[] {});
//		  for (Map row : erows) {
//			  emails1 = checkData(String.valueOf(row.get("email")));
//		  }
//		  if(emails==null || emails.isEmpty()){
//			  emails=emails1;
//		  }else{
//			  emails=emails+","+emails1;
//		  }
		  
		} catch (Exception e) {
			e.printStackTrace();
		}
		return emails;
	}
	


	public String getAgentEmailId(String findemail) {
		String emails = "documentation@paragondynamics.in";
		try {
			String custemail = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_CUST_EMAIL + "('" + findemail + "')",
					new Object[] {});

			for (Map row : rows) {
				custemail = checkData(String.valueOf(row.get("MLO_FINANCE_EMAIL")));
			}
			System.out.println("custemail" + custemail);

			if (!checkData(custemail).isEmpty()) {
				emails = emails + "," + custemail;
			}
			System.out.println("emails" + emails);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return emails;
	}

	

	

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public String generateTransBookingDetailNo() {

		String TransbookingDetailNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_DTL_ID);

			TransbookingDetailNoValue = (String) bookingReq.get("transhipmentDtlId");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in vesselCode", sqle);

		}
		return TransbookingDetailNoValue;
	}

	public String generateTranshipmentBookingNo() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID);
			bookingRequestNoValue = (String) bookingReq.get("transhipmentHeaderId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentHeaderId", sqle);
		}
		return bookingRequestNoValue;
	}

	private String generateTranshipmentDetailId() {
		String transhipmentDetailNoValue = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GETTRANSHIPMENTDETAILID);

			transhipmentDetailNoValue = (String) bookingReq.get("transhipmentDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentDetailId", sqle);
		}

		return transhipmentDetailNoValue;
	}

	public String generateBookingRequestNo() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_BOOKING_REQUEST_ROWID);
			bookingRequestNoValue = (String) bookingReq.get("BookingRequestId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingRequestId", sqle);
		}
		return bookingRequestNoValue;
	}

	public String generateBookingDetailNo(String pol,String pod) {

		String bookingDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_BOOKING_DETAIL_ROWID,new Object[]{pol, pod});

			bookingDetailNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in bookingDetailId", sqle);
		}
		return bookingDetailNoValue;
	}

	@Override
	public List<TransSummaryDtlBean> getPendingAllocationData(TransSummaryBean bean) {
		List<TransSummaryDtlBean> list = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String customer=bean.getCustomer();
			String rotationnumber=bean.getRotation();
			String loadrotation=bean.getLoadrotation();
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			
			if (!checkNullValue(pol).equals("")) {

				wherecond = wherecond + " AND LOAD_PORT in('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";

			}

		

			if (!checkNullValue(containerNo).equals("")) {

				wherecond = wherecond + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}
			if (!checkNullValue(customer).equals("")) {

				wherecond = wherecond + " AND mlo in ('" + customer + "')";

			}	if (!checkData(rotationnumber).equals("")) {
				wherecond = wherecond + "  and trim(BOTH ' ' FROM trim(rotation_number))='" + rotationnumber + "'";
			}if (!checkData(loadrotation).equals("")) {
				wherecond = wherecond + "  and load_rotation='" + loadrotation + "'";
			}
			if (wherecond.isEmpty()) {
				wherecond = " limit 100";
			}
			list = jdbcTemplate.query(TransSummaryQueryUtil.GET_PENDING_CONTAINER_DETAIL + wherecond, new BeanPropertyRowMapper<>(
					TransSummaryDtlBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public TransSummaryResultBean exportCSVcheck(TransSummaryBean bean) {
		TransSummaryResultBean result =new TransSummaryResultBean();
		List<TransSummaryBean> list= new ArrayList<>();

		try {
			String query = "";
			if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
				query = TransSummaryQueryUtil.DISCHARGE_LIST_TERMINAL;
			} else {
				query = TransSummaryQueryUtil.DISCHARGE_LIST;
			}
			// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
			// bean.getVoyage() + "'";

			String vessel = checkNullValue(bean.getVessel());
			String voyage = checkNullValue(bean.getVoyage());
			String fromdate = bean.getFromdate();
			String todate = checkNullValue(bean.getTodate());
			String port = checkNullValue(bean.getPort());
			String containerNo = checkNullValue(bean.getContainerNo());
			String shipementterms = checkNullValue(bean.getShipmentterms());
			String pol = checkNullValue(bean.getPol());
			String pod = checkNullValue(bean.getPod());
			String crvessel = checkNullValue(bean.getCrvessel());
			String crvoyage = checkNullValue(bean.getCrvoyage());
			String tvessel = checkNullValue(bean.getTvessel());
			String tvoyage = checkNullValue(bean.getTvoyage());
			String rotation=checkNullValue(bean.getRotation());
			String loadrotation=checkNullValue(bean.getLoadrotation());
			String customer=checkNullValue(bean.getCustomer());
			String linecode=checkNullValue(bean.getLinecode());
			
			System.out.println(tvoyage);

			if (!checkNullValue(vessel).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				query = query + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {

				query = query + " AND LOAD_PORT in ('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				query = query + " AND DISTINATION_PORT in ('" + pod + "')";

			}

			if (!checkNullValue(containerNo).equals("")) {

				query = query + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				query = query + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(crvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				query = query + " AND no_of_instalment like '" + noofinstalment + "%'";

			}if (!checkNullValue(rotation).equals("")) {

				query = query + " AND (trim(BOTH ' ' FROM trim(rotation_number)) = '" + rotation + "')";

			}if (!checkNullValue(loadrotation).equals("")) {

				query = query + " AND (trim(rotation_no) = trim('" + loadrotation + "') or trim(load_rotation)=trim('" + loadrotation + "'))";

			}
			if (!checkNullValue(customer).equals("")) {

				query = query + " AND a.mlo in('"+customer+"')";

			}
			String mrnno=checkNullValue(bean.getMrnno());
			if (!checkNullValue(mrnno).equals("")) {

				query = query + " AND (a.mrn_no is null or a.mrn_no ='')";

			}
			
			if (!checkNullValue(linecode).equals("")) {

				query = query + " AND a.line_code in('"+linecode+"')";

			}
			
			query = query +" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Discharge') and (a.reversed is null or a.reversed='' or a.reversed='N') and A.STACKUSG_TYPE != 'EXPORT'";
			
//			System.out.println("CSV : " +query);
			/*
			 * if (!"".equalsIgnoreCase(checkNullValue(bean.getPol()))) { query
			 * = query + " and pol=TRIM('" + bean.getPol() + "')) "; }
			 */
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			//System.out.println(query);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query,new Object[]{userId});

		for (Map row : rows) {
			TransSummaryBean lbean = new TransSummaryBean();

				    if((row.get("SHIPMENT_TERM").equals("CYFO") || row.get("SHIPMENT_TERM").equals("TBL") || row.get("SHIPMENT_TERM").equals("STACKUSAGE") || row.get("SHIPMENT_TERM").equals("FICY")  || row.get("SHIPMENT_TERM").equals("CYTK")) ) { 
					String que = TransSummaryQueryUtil.checkcurrrotation;

					int str = jdbcTemplate.queryForObject(que,new Object[]{userId,row.get("ROTATION_NUMBER"),row.get("CONTAINER_NO"),row.get("Dis_load_id")},Integer.class);

					if(str>0) {
					
					
					lbean.setOUT_OF_GUAGE_IND((checkNullValue(String.valueOf(row.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y"));
					
					lbean.setOVER_HEIGHT(checkNullValue(String.valueOf(row.get("OVER_HEIGHT"))));
					
					lbean.setOVER_WIDTH_RIGHT(checkNullValue(String.valueOf(row.get("OVER_WIDTH_RIGHT"))));
					
					lbean.setOVER_WIDTH_LEFT(checkNullValue(String.valueOf(row.get("OVER_WIDTH_LEFT"))));
					
					lbean.setOVER_LENGTH_FRONT(checkNullValue(String.valueOf(row.get("OVER_LENGTH_FRONT"))));
					lbean.setOVER_LENGTH_BACK(checkNullValue(String.valueOf(row.get("OVER_LENGTH_BACK"))));
					lbean.setLOAD_ROTATION_NO(checkNullValue(String.valueOf(row.get("LOAD_ROTATION_NO"))));
					lbean.setTerminalid(checkNullValue(String.valueOf(row.get("terminalid"))));
					lbean.setTranshipment(checkNullValue(String.valueOf(row.get("transhipment"))));
					lbean.setContainer_category(checkNullValue(String.valueOf(row.get("containercategory"))));
					lbean.setRotation(checkNullValue(String.valueOf(row.get("ROTATION_NO"))));
					lbean.setRotation_no(checkNullValue(String.valueOf(row.get("ROTATION_NUMBER"))));
					lbean.setShipmentterms(checkNullValue(String.valueOf(row.get("SHIPMENT_TERM"))));
					lbean.setLoadId(checkNullValue(String.valueOf(row.get("Dis_load_id"))));
					lbean.setContainer_no(checkNullValue(String.valueOf(row.get("CONTAINER_NO"))));
					lbean.setLinecode(checkNullValue(String.valueOf(row.get("line_code"))));
					lbean.setCheck_digit(checkNullValue(String.valueOf(row.get("CHECK_DIGIT"))));
					
					lbean.setIso_code(checkNullValue(String.valueOf(row.get("ISO_CODE"))));
					
					lbean.setDesignation(checkNullValue(String.valueOf(row.get("DESIGNATION"))));
					
					lbean.setStackusage(checkNullValue(String.valueOf(row.get("STOWAGE"))));
					
					lbean.setSEAL_NO(checkNullValue(String.valueOf(row.get("SEAL_NO"))));
					lbean.setCONT_CODE(checkNullValue(String.valueOf(row.get("CONT_CODE"))));
					
					lbean.setOrigin_port(checkNullValue(String.valueOf(row.get("ORIGIN_PORT"))));
					
					lbean.setPol(checkNullValue(String.valueOf(row.get("POL_LOADING"))));
					
					lbean.setMAINPORT(checkNullValue(String.valueOf(row.get("MAINPORT"))));
					
					lbean.setDISTINATION_PORT(checkNullValue(String.valueOf(row.get("DISTINATION_PORT"))));
					
					lbean.setCONSIGNEE(checkNullValue(String.valueOf(row.get("CONSIGNEE"))));
					lbean.setTotal_weight(checkNullValue(String.valueOf(row.get("TOTAL_WEIGHT"))));
					
					lbean.setIMCO("" + row.get("IMCO"));
					
					lbean.setUNNO("" + row.get("UNNO"));
					
					lbean.setIMCO_CODE_2("" + row.get("IMCO_CODE_2"));
					
					lbean.setUNNO_2("" + row.get("UNNO_2"));
					
					lbean.setIMCO_CODE_3("" + row.get("IMCO_CODE_3"));
					
					lbean.setUNNO_3("" + row.get("UNNO_3"));
					
					lbean.setREEFER_SET_TEMP(checkNullValue(String.valueOf(row.get("REEFER_SET_TEMP"))));
					
					lbean.setUNIT_OF_TEMP(checkNullValue(String.valueOf(row.get("UNIT_OF_TEMP"))));

					list.add(lbean);
					
					
					}
				
				}
				    
				    
			}
				result.setTransSummaryBean(list);
						

		}
			 catch (Exception e) {
				e.printStackTrace();
			}
			return result;
		}
	
	@Override
	public boolean update1(TransSummaryBean bean) {
		boolean isSuccess = false;
		try {

	 jdbcTemplate.update(TransSummaryQueryUtil.update, new Object[] {bean.getLOAD_ROTATION_NO(),bean.getRotation_no()});

		isSuccess = true;

	} catch (DataAccessException e) {
		//LOGGER.error("Error in addCostCentre", e);

	}
		
		return isSuccess;
	}
	@Override
	public String exportCSVNew(TransSummaryBean bean, BufferedWriter writer) {
		String s=null;
		try {
		
	                    String query1 = "";
						if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
							query1 = TransSummaryQueryUtil.DISCHARGE_LIST_TERMINAL;
						} else {
							query1 = TransSummaryQueryUtil.DISCHARGE_LIST;
						}
						// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
						// bean.getVoyage() + "'";
						String vessel = checkNullValue(bean.getVessel());
						String voyage = checkNullValue(bean.getVoyage());
						String fromdate = bean.getFromdate();
						String todate = checkNullValue(bean.getTodate());
						String port = checkNullValue(bean.getPort());
						String containerNo = checkNullValue(bean.getContainerNo());
						String shipementterms = checkNullValue(bean.getShipmentterms());
						String pol = checkNullValue(bean.getPol());
						String pod = checkNullValue(bean.getPod());
						String crvessel = checkNullValue(bean.getCrvessel());
						String crvoyage = checkNullValue(bean.getCrvoyage());
						String tvessel = checkNullValue(bean.getTvessel());
						String tvoyage = checkNullValue(bean.getTvoyage());
						String rotation=checkNullValue(bean.getRotation());
						String loadrotation=checkNullValue(bean.getLoadrotation());
						String customer=checkNullValue(bean.getCustomer());
						String vessel1 = checkNullValue(bean.getVessel());
						String voyage1 = checkNullValue(bean.getVoyage());
						String fromdate1 = bean.getFromdate();
						String todate1 = checkNullValue(bean.getTodate());
						String port1 = checkNullValue(bean.getPort());
						String containerNo1 = checkNullValue(bean.getContainerNo());
						String shipementterms1 = checkNullValue(bean.getShipmentterms());
						String pol1 = checkNullValue(bean.getPol());
						String pod1 = checkNullValue(bean.getPod());
						String crvessel1 = checkNullValue(bean.getCrvessel());
						String crvoyage1 = checkNullValue(bean.getCrvoyage());
						String tvessel1 = checkNullValue(bean.getTvessel());
						String tvoyage1 = checkNullValue(bean.getTvoyage());
						String rotation1=checkNullValue(bean.getRotation());
						String loadrotation1=checkNullValue(bean.getLoadrotation());
						String customer1=checkNullValue(bean.getCustomer());
						String linecode=checkNullValue(bean.getLinecode());
						System.out.println(tvoyage1);

						if (!checkNullValue(vessel1).equals("")) {
							query1 = query1 + " AND AGENT_VOYAGE_NUMBER like '" + vessel1 + "%'";
						}
						if (!checkNullValue(voyage1).equals("")) {
							query1 = query1 + " AND AGENT_VOYAGE_NUMBER ='" + voyage1 + "'";
						}
						if (!checkNullValue(tvessel).equals("")) {
							query1 = query1 + " AND VESSEL_NAME like '" + tvessel + "%'";
						}
						if (!checkNullValue(tvoyage1).equals("")) {
							query1 = query1 + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage1 + "'";
						}
						if (!checkNullValue(pol).equals("")) {

							query1 = query1 + " AND LOAD_PORT in ('" + pol + "')";

						}
						if (!checkNullValue(pod1).equals("")) {

							query1 = query1 + " AND DISTINATION_PORT in ('" + pod1 + "')";

						}

						if (!checkNullValue(containerNo1).equals("")) {

							query1 = query1 + " and container_no||CHECK_DIGIT like '%" + containerNo1 + "%'";
						}
						if (!checkNullValue(shipementterms1).equals("")) {

							query1 = query1 + " and SHIPMENT_TERM  in ('" + shipementterms1 + "')";
						}
						if (!checkNullValue(crvessel).equals("")) {

							query1 = query1 + " AND CURR_VOYAGE like '" + crvessel + "%'";

						}
						
						if (!checkNullValue(linecode).equals("")) {

							query1 = query1 + " AND line_code in('" + linecode + "')";

						}
						if (!checkNullValue(crvoyage).equals("")) {

							query1 = query1 + " AND CURR_VOYAGE like '" + crvoyage + "%'";

						}
						String lvessel1=bean.getLvessel();
						String lvoyage1=bean.getLvoyage();
						String noofinstalment1=bean.getNoofinstalment();
						
						
						if (!checkNullValue(lvessel1).equals("")) {

							query1 = query1 + " AND CURR_VOYAGE like '" + lvessel1 + "%'";

						}
						if (!checkNullValue(lvoyage1).equals("")) {

							query1 = query1 + " AND CURR_VOYAGE like '" + lvoyage1 + "%'";

						}
						
						if (!checkNullValue(noofinstalment1).equals("")) {

							query1 = query1 + " AND no_of_instalment like '" + noofinstalment1 + "%'";

						}if (!checkNullValue(rotation1).equals("")) {

							query1 = query1 + " AND (trim(BOTH ' ' FROM trim(rotation_number)) = '" + rotation1 + "')";

						}if (!checkNullValue(loadrotation).equals("")) {

							query1 = query1 + " AND (trim(rotation_no) = trim('" + loadrotation + "') or trim(load_rotation)=trim('" + loadrotation + "'))";

						}
						if (!checkNullValue(customer).equals("")) {

							query1 = query1 + " AND a.mlo in('"+customer+"')";

						}
						String mrnno1=checkNullValue(bean.getMrnno());
						if (!checkNullValue(mrnno1).equals("")) {

							query1 = query1 + " AND (a.mrn_no is null or a.mrn_no ='')";

						}
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String userId = userDetails.getUserId();
						JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
						query1 = query1 +" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Discharge') and (a.reversed is null or a.reversed='' or a.reversed='N') and A.STACKUSG_TYPE != 'EXPORT'";
						
//						System.out.println("CSV : " +query1);
						
//						System.out.println(query1);
						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query1,new Object[]{userId});

						for (Map row1 : rows1) {

						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ROTATION_NUMBER")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("line_code")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CONTAINER_NO")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CHECK_DIGIT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ISO_CODE")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("DESIGNATION")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("STOWAGE")))));
						writer.append(',');

							if(row1.get("DESIGNATION").equals("T/S")) {
							if(row1.get("SEAL_NO")!=null && row1.get("SEAL_NO")!="") {
								if(s==null) {
									s="@"+String.valueOf(row1.get("CONTAINER_NO"));

								}else {
									s=s+","+String.valueOf(row1.get("CONTAINER_NO"));
									

								}
							}
						}else {
							s=s+","+String.valueOf(row1.get("CONTAINER_NO"));
						}
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("SEAL_NO")))));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CONT_CODE")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ORIGIN_PORT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("POL_LOADING")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("MAINPORT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("DISTINATION_PORT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CONSIGNEE")))));
						writer.append(",");
						writer.append(checkNullValue(String.valueOf(row1.get("TOTAL_WEIGHT"))));
						writer.append(",");
						writer.append("" + row1.get("IMCO"));
						writer.append(",");
						writer.append("" + row1.get("UNNO"));
						writer.append(",");
						writer.append("" + row1.get("IMCO_CODE_2"));
						writer.append(",");
						writer.append("" + row1.get("UNNO_2"));
						writer.append(",");
						writer.append("" + row1.get("IMCO_CODE_3"));
						writer.append(",");
						writer.append("" + row1.get("UNNO_3"));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("REEFER_SET_TEMP")))));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNIT_OF_TEMP")))));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y"));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_HEIGHT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_WIDTH_RIGHT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_WIDTH_LEFT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_LENGTH_FRONT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_LENGTH_BACK")))));
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("LOAD_ROTATION_NO")))));
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("total_weight")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("terminalid")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("transhipment")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("containercategory")))));
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ROTATION_NO")))));
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("IMCO_CODE_4")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNNO_4")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("IMCO_CODE_5")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNNO_5")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("IMCO_CODE_6")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNNO_6")))));
						writer.append('\n');
					jdbcTemplate.update(TransSummaryQueryUtil.DOWNLOAD_DATA,new Object[]{checkNullValue(String.valueOf(row1.get("dis_load_id"))),"Discharge List",userId});
					}
			
			
			} catch (Exception e) {
				e.printStackTrace();
			}
			return s;
		
		
	}
	@Override
	public String exportCSV(TransSummaryBean bean, BufferedWriter writer) {

		try {
			String query = "";
			if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
				query = TransSummaryQueryUtil.DISCHARGE_LIST_TERMINAL;
			} else {
				query = TransSummaryQueryUtil.DISCHARGE_LIST;
			}
			// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
			// bean.getVoyage() + "'";

			String vessel = checkNullValue(bean.getVessel());
			String voyage = checkNullValue(bean.getVoyage());
			String fromdate = bean.getFromdate();
			String todate = checkNullValue(bean.getTodate());
			String port = checkNullValue(bean.getPort());
			String containerNo = checkNullValue(bean.getContainerNo());
			String shipementterms = checkNullValue(bean.getShipmentterms());
			String pol = checkNullValue(bean.getPol());
			String pod = checkNullValue(bean.getPod());
			String crvessel = checkNullValue(bean.getCrvessel());
			String crvoyage = checkNullValue(bean.getCrvoyage());
			String tvessel = checkNullValue(bean.getTvessel());
			String tvoyage = checkNullValue(bean.getTvoyage());
			String rotation=checkNullValue(bean.getRotation());
			String loadrotation=checkNullValue(bean.getLoadrotation());
			String customer=checkNullValue(bean.getCustomer());
			
			System.out.println(tvoyage);

			if (!checkNullValue(vessel).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				query = query + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {

				query = query + " AND LOAD_PORT in ('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				query = query + " AND DISTINATION_PORT in ('" + pod + "')";

			}

			if (!checkNullValue(containerNo).equals("")) {

				query = query + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				query = query + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(crvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				query = query + " AND no_of_instalment like '" + noofinstalment + "%'";

			}if (!checkNullValue(rotation).equals("")) {

				query = query + " AND (trim(BOTH ' ' FROM trim(rotation_number)) = '" + rotation + "')";

			}if (!checkNullValue(loadrotation).equals("")) {

				query = query + " AND (trim(rotation_no) = trim('" + loadrotation + "') or trim(load_rotation)=trim('" + loadrotation + "'))";

			}
			if (!checkNullValue(customer).equals("")) {

				query = query + " AND a.mlo in('"+customer+"')";

			}
			String mrnno=checkNullValue(bean.getMrnno());
			if (!checkNullValue(mrnno).equals("")) {

				query = query + " AND (a.mrn_no is null or a.mrn_no ='')";

			}
			
			query = query +" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Discharge') and (a.reversed is null or a.reversed='' or a.reversed='N') and A.STACKUSG_TYPE != 'EXPORT'";
			
//			System.out.println("CSV : " +query);
			/*
			 * if (!"".equalsIgnoreCase(checkNullValue(bean.getPol()))) { query
			 * = query + " and pol=TRIM('" + bean.getPol() + "')) "; }
			 */
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			//System.out.println(query);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query,new Object[]{userId});

		for (Map row : rows) {
			int str1=0;
			String	que = TransSummaryQueryUtil.count;

			  if(row.get("SHIPMENT_TERM").equals("CYFO") || row.get("SHIPMENT_TERM").equals("TBL")  || row.get("SHIPMENT_TERM").equals("STACKUSAGE") || row.get("SHIPMENT_TERM").equals("FICY") || row.get("SHIPMENT_TERM").equals("CYTK"))  {

		str1 = jdbcTemplate.queryForObject(que,new Object[]{row.get("ROTATION_NUMBER"),row.get("SHIPMENT_TERM"),row.get("CONTAINER_NO")},Integer.class);
			  }
				if((row.get("SHIPMENT_TERM").equals("CYFO") || row.get("SHIPMENT_TERM").equals("TBL")  || row.get("SHIPMENT_TERM").equals("STACKUSAGE") || row.get("SHIPMENT_TERM").equals("FICY") || row.get("SHIPMENT_TERM").equals("CYTK"))  && str1>0) {

					String query1 = "";
					if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
						query1 = TransSummaryQueryUtil.DISCHARGE_LIST_TERMINAL1;
					} else {
						query1 = TransSummaryQueryUtil.DISCHARGE_LIST1;
					}
					// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
					// bean.getVoyage() + "'";

					String vessel1 = checkNullValue(bean.getVessel());
					String voyage1 = checkNullValue(bean.getVoyage());
					String fromdate1 = bean.getFromdate();
					String todate1 = checkNullValue(bean.getTodate());
					String port1 = checkNullValue(bean.getPort());
					String containerNo1 = checkNullValue(bean.getContainerNo());
					String shipementterms1 = checkNullValue(bean.getShipmentterms());
					String pol1 = checkNullValue(bean.getPol());
					String pod1 = checkNullValue(bean.getPod());
					String crvessel1 = checkNullValue(bean.getCrvessel());
					String crvoyage1 = checkNullValue(bean.getCrvoyage());
					String tvessel1 = checkNullValue(bean.getTvessel());
					String tvoyage1 = checkNullValue(bean.getTvoyage());
					String rotation1=checkNullValue(bean.getRotation());
					String loadrotation1=checkNullValue(bean.getLoadrotation());
					String customer1=checkNullValue(bean.getCustomer());
					
					System.out.println(tvoyage1);

					if (!checkNullValue(vessel1).equals("")) {
						query1 = query1 + " AND AGENT_VOYAGE_NUMBER like '" + vessel1 + "%'";
					}
					if (!checkNullValue(voyage1).equals("")) {
						query1 = query1 + " AND AGENT_VOYAGE_NUMBER ='" + voyage1 + "'";
					}
					if (!checkNullValue(tvessel).equals("")) {
						query1 = query1 + " AND VESSEL_NAME like '" + tvessel + "%'";
					}
					if (!checkNullValue(tvoyage1).equals("")) {
						query1 = query1 + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage1 + "'";
					}
					if (!checkNullValue(pol).equals("")) {

						query1 = query1 + " AND LOAD_PORT in ('" + pol + "')";

					}
					if (!checkNullValue(pod1).equals("")) {

						query1 = query1 + " AND DISTINATION_PORT in ('" + pod1 + "')";

					}

					if (!checkNullValue(containerNo1).equals("")) {

						query1 = query1 + " and container_no||CHECK_DIGIT like '%" + containerNo1 + "%'";
					}
					if (!checkNullValue(shipementterms1).equals("")) {

						query1 = query1 + " and SHIPMENT_TERM  in ('" + shipementterms1 + "')";
					}
					if (!checkNullValue(crvessel).equals("")) {

						query1 = query1 + " AND CURR_VOYAGE like '" + crvessel + "%'";

					}
					if (!checkNullValue(crvoyage).equals("")) {

						query1 = query1 + " AND CURR_VOYAGE like '" + crvoyage + "%'";

					}
					String lvessel1=bean.getLvessel();
					String lvoyage1=bean.getLvoyage();
					String noofinstalment1=bean.getNoofinstalment();
					
					
					if (!checkNullValue(lvessel1).equals("")) {

						query1 = query1 + " AND CURR_VOYAGE like '" + lvessel1 + "%'";

					}
					if (!checkNullValue(lvoyage1).equals("")) {

						query1 = query1 + " AND CURR_VOYAGE like '" + lvoyage1 + "%'";

					}
					
					if (!checkNullValue(noofinstalment1).equals("")) {

						query1 = query1 + " AND no_of_instalment like '" + noofinstalment1 + "%'";

					}if (!checkNullValue(rotation1).equals("")) {

						query1 = query1 + " AND (trim(BOTH ' ' FROM trim(rotation_number)) = '" + rotation1 + "')";

					}if (!checkNullValue(loadrotation).equals("")) {

						query1 = query1 + " AND (trim(rotation_no) = trim('" + loadrotation + "') or trim(load_rotation)=trim('" + loadrotation + "'))";

					}
					if (!checkNullValue(customer).equals("")) {

						query1 = query1 + " AND a.mlo in('"+customer+"')";

					}
					String mrnno1=checkNullValue(bean.getMrnno());
					if (!checkNullValue(mrnno1).equals("")) {

						query1 = query1 + " AND (a.mrn_no is null or a.mrn_no ='')";

					}
					
					query1 = query1 +" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Discharge') and (a.reversed is null or a.reversed='' or a.reversed='N') and A.STACKUSG_TYPE != 'EXPORT'";
					
//					System.out.println("CSV : " +query1);
//				System.out.println(query1);
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query1,new Object[]{userId});
					for (Map row1 : rows1) {

						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ROTATION_NUMBER")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("line_code")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CONTAINER_NO")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CHECK_DIGIT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ISO_CODE")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("DESIGNATION")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("STOWAGE")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("SEAL_NO")))));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CONT_CODE")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ORIGIN_PORT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("POL_LOADING")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("MAINPORT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("DISTINATION_PORT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("CONSIGNEE")))));
						writer.append(",");
						writer.append(checkNullValue(String.valueOf(row1.get("TOTAL_WEIGHT"))));
						writer.append(",");
						writer.append("" + row1.get("IMCO"));
						writer.append(",");
						writer.append("" + row1.get("UNNO"));
						writer.append(",");
						writer.append("" + row1.get("IMCO_CODE_2"));
						writer.append(",");
						writer.append("" + row1.get("UNNO_2"));
						writer.append(",");
						writer.append("" + row1.get("IMCO_CODE_3"));
						writer.append(",");
						writer.append("" + row1.get("UNNO_3"));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("REEFER_SET_TEMP")))));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNIT_OF_TEMP")))));
						writer.append(",");
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y"));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_HEIGHT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_WIDTH_RIGHT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_WIDTH_LEFT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_LENGTH_FRONT")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("OVER_LENGTH_BACK")))));
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("LOAD_ROTATION_NO")))));
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("total_weight")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("terminalid")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("transhipment")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("containercategory")))));
						writer.append(',');
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("ROTATION_NO")))));
						writer.append(',');
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("IMCO_CODE_4")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNNO_4")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("IMCO_CODE_5")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNNO_5")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("IMCO_CODE_6")))));
						writer.append(',');
						writer.append(getDoubleValue(checkNullValue(String.valueOf(row1.get("UNNO_6")))));
						writer.append('\n');
					jdbcTemplate.update(TransSummaryQueryUtil.DOWNLOAD_DATA,new Object[]{checkNullValue(String.valueOf(row1.get("dis_load_id"))),"Discharge List",userId});
					}
				
					break;
				}
			  
					
			else {

				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("ROTATION_NUMBER")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("line_code")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CONTAINER_NO")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CHECK_DIGIT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("ISO_CODE")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("DESIGNATION")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("STOWAGE")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("SEAL_NO")))));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CONT_CODE")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("ORIGIN_PORT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("POL_LOADING")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("MAINPORT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("DISTINATION_PORT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CONSIGNEE")))));
				writer.append(",");
				writer.append(checkNullValue(String.valueOf(row.get("TOTAL_WEIGHT"))));
				writer.append(",");
				writer.append("" + row.get("IMCO"));
				writer.append(",");
				writer.append("" + row.get("UNNO"));
				writer.append(",");
				writer.append("" + row.get("IMCO_CODE_2"));
				writer.append(",");
				writer.append("" + row.get("UNNO_2"));
				writer.append(",");
				writer.append("" + row.get("IMCO_CODE_3"));
				writer.append(",");
				writer.append("" + row.get("UNNO_3"));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("REEFER_SET_TEMP")))));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNIT_OF_TEMP")))));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y"));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_HEIGHT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_WIDTH_RIGHT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_WIDTH_LEFT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_LENGTH_FRONT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_LENGTH_BACK")))));
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("LOAD_ROTATION_NO")))));
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("total_weight")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("terminalid")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("transhipment")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("containercategory")))));
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("ROTATION_NO")))));
				writer.append(',');
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("IMCO_CODE_4")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNNO_4")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("IMCO_CODE_5")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNNO_5")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("IMCO_CODE_6")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNNO_6")))));
				writer.append('\n');
			jdbcTemplate.update(TransSummaryQueryUtil.DOWNLOAD_DATA,new Object[]{checkNullValue(String.valueOf(row.get("dis_load_id"))),"Discharge List",userId});
			}
				
		}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	
	}
	@Override
	public List<Map<String, Object>> traceDischargeFiling(TransSummaryBean bean) {
		List<Map<String, Object>> rows=new ArrayList<>();
		try {
			String query = "";
			if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
				query = TransSummaryQueryUtil.DISCHARGE_LIST_TERMINAL;
			} else {
				query = TransSummaryQueryUtil.DISCHARGE_LIST;
			}
			// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
			// bean.getVoyage() + "'";

			String vessel = checkNullValue(bean.getVessel());
			String voyage = checkNullValue(bean.getVoyage());
			String fromdate = bean.getFromdate();
			String todate = checkNullValue(bean.getTodate());
			String port = checkNullValue(bean.getPort());
			String containerNo = checkNullValue(bean.getContainerNo());
			String shipementterms = checkNullValue(bean.getShipmentterms());
			String pol = checkNullValue(bean.getPol());
			String pod = checkNullValue(bean.getPod());
			String crvessel = checkNullValue(bean.getCrvessel());
			String crvoyage = checkNullValue(bean.getCrvoyage());
			String tvessel = checkNullValue(bean.getTvessel());
			String tvoyage = checkNullValue(bean.getTvoyage());
			String rotation=checkNullValue(bean.getRotation());
			String loadrotation=checkNullValue(bean.getLoadrotation());
			String customer=checkNullValue(bean.getCustomer());
			System.out.println(tvoyage);

			if (!checkNullValue(vessel).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				query = query + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {

				query = query + " AND LOAD_PORT in ('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				query = query + " AND DISTINATION_PORT in ('" + pod + "')";

			}

			if (!checkNullValue(containerNo).equals("")) {

				query = query + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				query = query + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(crvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				query = query + " AND no_of_instalment like '" + noofinstalment + "%'";

			}if (!checkNullValue(rotation).equals("")) {

				query = query + " AND (trim(BOTH ' ' FROM trim(rotation_number)) = '" + rotation + "')";

			}if (!checkNullValue(loadrotation).equals("")) {

				query = query + " AND (trim(rotation_no) = trim('" + loadrotation + "') or trim(load_rotation)=trim('" + loadrotation + "'))";

			}
			if (!checkNullValue(customer).equals("")) {

				query = query + " AND a.mlo in('"+customer+"')";

			}
			query = query +" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Discharge')";
			
			/*
			 * if (!"".equalsIgnoreCase(checkNullValue(bean.getPol()))) { query
			 * = query + " and pol=TRIM('" + bean.getPol() + "')) "; }
			 */
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			//System.out.println(query);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 rows = jdbcTemplate.queryForList(query,new Object[]{userId});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}@Override
	public List<Map<String, Object>> traceLoadFiling(TransSummaryBean bean) {
		List<Map<String, Object>> rows=new ArrayList<>();
		try {

			String query = "";
			if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
				query = TransSummaryQueryUtil.LOAD_LIST_TERMINAL;
			} else {
				query = TransSummaryQueryUtil.LOAD_LIST;
			}
			// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
			// bean.getVoyage() + "'";

			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();

			String loadrotation=checkNullValue(bean.getLoadrotation());
			if (!checkNullValue(vessel).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			
			if (!checkNullValue(tvessel).equals("")) {
				query = query + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}

			if (!checkNullValue(pol).equals("")) {

				query = query + " AND LOAD_PORT in ('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				query = query + " AND DISTINATION_PORT in ('" + pod + "')";

			}

			if (!checkNullValue(containerNo).equals("")) {

				query = query + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				query = query + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(crvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			String rotation=bean.getRotation();
			String customer=bean.getCustomer();
			
			if (!checkNullValue(lvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				query = query + " AND no_of_instalment like '" + noofinstalment + "%'";

			}if (!checkNullValue(rotation).equals("")) {

				query = query + " AND (trim(BOTH ' ' FROM trim(rotation_number)) = '" + rotation + "')";

			}if (!checkNullValue(loadrotation).equals("")) {

				query = query + " AND (trim(rotation_no) = trim('" + loadrotation + "') or trim(load_rotation)=trim('" + loadrotation + "'))";

			}
			if (!checkNullValue(customer).equals("")) {

				query = query + " AND a.mlo in('"+customer+"')";

			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			//System.out.println(query);
			query = query +" and (null_or_empty(activity_type,'') ='' or null_or_empty(activity_type,'')='Load')";
			/*
			 * if (!"".equalsIgnoreCase(checkNullValue(bean.getPol()))) { query
			 * = query + " and pol=TRIM('" + bean.getPol() + "')) "; }
			 */
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 rows = jdbcTemplate.queryForList(query, new Object[] {userId});
		   
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
			
	@Override
	public String exportLoadListCSV(TransSummaryBean bean, FileWriter writer) {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String query = "";
			if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
				query = TransSummaryQueryUtil.LOAD_LIST_TERMINAL;
			} else {
				query = TransSummaryQueryUtil.LOAD_LIST;
			}
			// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
			// bean.getVoyage() + "'";

			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String linecode = bean.getLinecode();

			String loadrotation=checkNullValue(bean.getLoadrotation());
			if (!checkNullValue(vessel).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			
			if (!checkNullValue(tvessel).equals("")) {
				query = query + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				query = query + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}

			if (!checkNullValue(pol).equals("")) {

				query = query + " AND LOAD_PORT in ('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				query = query + " AND DISTINATION_PORT in ('" + pod + "')";

			}

			if (!checkNullValue(containerNo).equals("")) {

				query = query + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				query = query + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(crvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(linecode).equals("")) {

				query = query + " AND line_code in( '" + linecode + "')";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			String rotation=bean.getRotation();
			String customer=bean.getCustomer();
			
			if (!checkNullValue(lvessel).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				query = query + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				query = query + " AND no_of_instalment like '" + noofinstalment + "%'";

			}if (!checkNullValue(rotation).equals("")) {

				query = query + " AND (trim(BOTH ' ' FROM trim(rotation_number)) = '" + rotation + "')";

			}if (!checkNullValue(loadrotation).equals("")) {

				query = query + " AND (trim(rotation_no) = trim('" + loadrotation + "') or trim(load_rotation)=trim('" + loadrotation + "'))";

			}
			if (!checkNullValue(customer).equals("")) {

				query = query + " AND a.mlo in('"+customer+"')";

			}
			String mrnno=checkNullValue(bean.getMrnno());
			if (!checkNullValue(mrnno).equals("")) {

				query = query + " AND (a.mrn_no is null or a.mrn_no ='')";

			}
			//System.out.println(query);
			query = query +" AND (NULL_OR_EMPTY(ACTIVITY_TYPE,'') ='' OR NULL_OR_EMPTY(ACTIVITY_TYPE,'')='LOAD') AND (A.REVERSED IS NULL OR A.REVERSED='' OR A.REVERSED='N') ";
			/*
			 * if (!"".equalsIgnoreCase(checkNullValue(bean.getPol()))) { query
			 * = query + " and pol=TRIM('" + bean.getPol() + "')) "; }
			 */
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {userId});
			for (Map row : rows) {

				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("LOAD_ROTATION_NO")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("line_code")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CONTAINER_NO")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CHECK_DIGIT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("ISO_CODE")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("DESIGNATION")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("STOWAGE")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("SEAL_NO")))));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CONT_CODE")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("ORIGIN_PORT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("POT1")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("POT2")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("DISTINATION_PORT")))));
				writer.append(',');
				/*writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("DISTINATION_PORT")))));
				writer.append(',');*/
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("CONSIGNEE")))));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("TOTAL_WEIGHT")))));
				writer.append(",");
				writer.append("" + row.get("IMCO"));
				writer.append(",");
				writer.append("" + row.get("UNNO"));
				writer.append(",");
				writer.append("" + row.get("IMCO_CODE_2"));
				writer.append(",");
				writer.append("" + row.get("UNNO_2"));
				writer.append(",");
				writer.append("" + row.get("IMCO_CODE_3"));
				writer.append(",");
				writer.append("" + row.get("UNNO_3"));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("REEFER_SET_TEMP")))));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNIT_OF_TEMP")))));
				writer.append(",");
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y"));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_HEIGHT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_WIDTH_RIGHT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_WIDTH_LEFT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_LENGTH_FRONT")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("OVER_LENGTH_BACK")))));
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(',');
				//writer.append(',');
				//writer.append(',');
				//writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("LOAD_ROTATION_NO")))));
				//writer.append(',');
				writer.append(',');
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("total_weight")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("terminalid")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("transhipment")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("containercategory")))));
				writer.append(',');
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("ROTATION_NO")))));
				writer.append(',');
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("IMCO_CODE_4")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNNO_4")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("IMCO_CODE_5")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNNO_5")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("IMCO_CODE_6")))));
				writer.append(',');
				writer.append(getDoubleValue(checkNullValue(String.valueOf(row.get("UNNO_6")))));
				writer.append('\n');
				jdbcTemplate.update(TransSummaryQueryUtil.DOWNLOAD_DATA,new Object[]{checkNullValue(String.valueOf(row.get("dis_load_id"))),"Load List",userId});
			}
//			System.out.println(writer);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public String getmanifestFile(TransSummaryBean bean, FileWriter writer) {
		try {

			String query = "";
			if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
				query = TransSummaryQueryUtil.GET_MANI_DETAIL_TERMI;
			} else {
				query = TransSummaryQueryUtil.GET_MANI_DETAIL;
			}

			// query = query + " WHERE  AGENT_VOYAGE_NUMBER='" +
			// bean.getVoyage() + "'";

			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String rotation=checkNullValue(bean.getRotation());
			String loadrotation=checkNullValue(bean.getLoadrotation());
			String customer=bean.getCustomer();
			String linecode=bean.getLinecode();
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND (VESSEL_NAME like '" + vessel + "%' or VESSEL_NAME like (select vessel_name from vessel_master where vessel_code ='" + vessel + "'))";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			
			if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}

			if (!checkNullValue(pol).equals("")) {

				wherecond = wherecond + " AND LOAD_PORT in ('" + pol + "')";

			}
			if (!checkNullValue(pod).equals("")) {

				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";

			}

			if (!checkNullValue(containerNo).equals("")) {

				wherecond = wherecond + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).equals("")) {

				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')";
			}
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%'";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%'";

			}
			if (!checkNullValue(rotation).equals("") && !checkNullValue(rotation).isEmpty()) {
				
				wherecond = wherecond + " AND (trim(BOTH ' ' FROM trim(rotation_number)) like '" + rotation + "%')";

				//wherecond = wherecond + " AND (ROTATION_NUMBER = '" + checkNullValue(rotation) + "')";

			}
			if (!checkNullValue(loadrotation).equals("")) {

				wherecond = wherecond + " AND (load_rotation like '" + loadrotation + "%' or curr_rotation like '" + loadrotation + "%')";

			}
			
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}

			if (!checkNullValue(customer).equals("")) {

				wherecond = wherecond + " AND mlo in( '" + customer + "')";

			}
			if (!checkNullValue(linecode).equals("")) {

				wherecond = wherecond + " AND line_code in('" + linecode + "')";

			}
			String mrnno=checkNullValue(bean.getMrnno());
			if (!checkNullValue(mrnno).equals("")) {

				wherecond = wherecond + " AND (mrn_no is null or mrn_no ='')";

			}
			/*
			 * if (!"".equalsIgnoreCase(checkNullValue(bean.getPol()))) { query
			 * = query + " and pol=TRIM('" + bean.getPol() + "')) "; }
			 */
			String DpwSeq = jdbcTemplate.queryForObject(TransshipmentLoadingSummaryQueryUtil.SeqQry, String.class);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int contCount = 0;
			int BolCount = 0;
//			System.out.println( wherecond +" limit 1");
//			System.out.println(query + wherecond +" limit 1");
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query + wherecond +" limit 1", new Object[] {});
			for (Map row : rows) {

				String agentvoyage = checkNullValue(String.valueOf(row.get("AGENT_VOYAGE_NUMBER")));

				if (agentvoyage.indexOf("-") != -1) {
					String arr[] = agentvoyage.split("-");
					
					if(arr.length>1){
						agentvoyage = arr[1];
					}
					//agentvoyage = arr[1];
				}

				writer.append("\"VOY\",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("line_code"))) + "\"");
				writer.append(",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("VOYAGE_AGENT_CODE"))) + "\"");
				writer.append(",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("VESSEL_NAME"))) + "\"");
				writer.append(",");
				writer.append("\"" + agentvoyage + "\"");
				writer.append(",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("PORT_CODE_DIS"))) + "\"");
				writer.append(",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("EXP_ARRIVE_DATE"))) + "\"");
				writer.append(",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("ROTATION_NUMBER"))) + "\"");
				writer.append(",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("MESS_TYPE"))) + "\"");
				writer.append(",");
				writer.append("\"" + checkNullValue(String.valueOf(row.get("NO_OF_INSTALMENT"))) + "\"");
				writer.append(",");
				writer.append("\"" + DpwSeq + "\"");
				writer.append("\r\n");

				String bol = "";
				if (checkNullValue(bean.getTypeoffile()).equals("Terminal")) {
					bol = TransSummaryQueryUtil.GET_BOL_TERMINAL;
				} else {
					bol = TransSummaryQueryUtil.GET_BOL;
				}

				List<Map<String, Object>> bolrows = jdbcTemplate.queryForList(bol + wherecond
						+ " GROUP BY BILL_OF_LOADING ,LINE_CODE,  VOYAGE_AGENT_CODE , "
						+ "                ORIGIN_PORT,LOAD_PORT,DISTINATION_PORT,CONSIGNEE_NAME,CONSIGNEE_ADDRESS "
						+ ",SHIPPER_NAME,SHIPPER_ADDDRESS,CONSIGNEE_NAME,CONSIGNEE_ADDRESS,NORIFY_NAME,NOTIFY_ADDRESS,MASRKS_NUMER,COMMODITY_DESC ) a",
						new Object[] {});
//				System.out.println(bol + wherecond + " GROUP BY BILL_OF_LOADING ,LINE_CODE,  VOYAGE_AGENT_CODE , "
//						+ "                ORIGIN_PORT,LOAD_PORT,DISTINATION_PORT,CONSIGNEE_NAME,CONSIGNEE_ADDRESS "
//						+ ",SHIPPER_NAME,SHIPPER_ADDDRESS,CONSIGNEE_NAME,CONSIGNEE_ADDRESS,NORIFY_NAME,NOTIFY_ADDRESS,MASRKS_NUMER,COMMODITY_DESC ) a");
				for (Map bolrow : bolrows) {
					writer.append("\"BOL\",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("BILL_OF_LOADING"))) + "\"");
					writer.write(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("LINE_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("VOYAGE_AGENT_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("ORIGIN_PORT"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("LOAD_PORT"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(row.get("PORT_CODE_DIS"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("DISTINATION_PORT"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("DATE_OF_LOADING"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("MANIFES_REG_NO"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("TRADE_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("TRANSHIP_MODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("BOL_OWNER_NAME"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("BOL_OWNER_ADD"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CARGO_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CONS_CARGO_IND"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("STORAGE_REQ_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CONT_SER_TYPE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("COUNTRY_OF_ORGIN"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf("")) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf("")) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf("")) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf("")) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf("")) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf("")) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf("")) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("SHIPPER_NAME"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("SHIPPER_ADD"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("COUNTRY_OF_ORGIN"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CNEE_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CNEE_NAME"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CNEE_ADD"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY1CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY1NAME"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY1ADD"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY2CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY2NAME"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY2ADD"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY3CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY3NAME"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NOTIFY3ADD"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("MARKS_NUMBERS"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("COMMODITY_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("COMMODITY_DESCRIPTION"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("PACKAGES"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("PACKAGE_TYPE_CODE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("PACKAGE_TYPE"))) + "\"");
					writer.append(",");
					writer.append("\"\"");
					writer.append(",");
					writer.append("\"\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NO_OF_CONTAINERS"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NO_OF_TEUS"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("TOTAL_TARE_WEIGHT"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CARGO_CONSIGN_WEIHT"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CARGO_CONSIGN_WEIHT"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CARGO_VOLUME_CUBE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("TOTAL_QTY"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("FRIGHT_TONNE"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("NO_OF_PALLETS"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("SLAC_IND"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("CARR_COND"))) + "\"");
					writer.append(",");
					writer.append("\"" + checkNullValue(String.valueOf(bolrow.get("REMARKS"))) + "\"");
					writer.append("\r\n");

					String str = " and BILL_OF_LOADING ='" + checkNullValue(String.valueOf(bolrow.get("BILL_OF_LOADING"))) + "'"
							+ " and DIS_LOAD_ID in ('" + checkNullValue(String.valueOf(bolrow.get("DIS_LOAD_ID"))) + "')";

					List<Map<String, Object>> ctrrow = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_CONTAINER + wherecond + str
							+ " order by SEARIALNO", new Object[] {});
//					System.out.println(TransSummaryQueryUtil.GET_CONTAINER + wherecond + str + " order by SEARIALNO ");
					for (Map ctrow : ctrrow) {

						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("CTR"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("CONTAINER_NO"))) + "\"");
						writer.append(",");
						writer.append("\"" + getDoubleValue(checkNullValue(String.valueOf(ctrow.get("CHECK_DIGIT")))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("TARE_WEIGHT"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("SEAL_NO"))) + "\"");
						writer.append("\r\n");

						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("CON"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("SEARIALNO"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("MASRKS_NUMER"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("COMMODITY_DESC"))) + "\"");
						writer.append(",");
						String ds = checkNullValue(String.valueOf(ctrow.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y";
						writer.append("\"" + ds + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("COM_CODE"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("Package"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("PACKAGE_TYPE"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("PACKAGE_TYPE_CODE"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("NOPLALLETS"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("CARGO_CONSIGN_WEIHT"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("CONS_VOLUME_CUBE"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("GOODS_IND"))) + "\"");
						writer.append(",");
						writer.append("\"" + ctrow.get("IMCO") + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("nOOFdanggOODs"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("flshPOINT"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("REEFER_SET_TEMP"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("sTORAGE"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("REFG_REQ"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("MIN_TEMP_REFG"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("MAX_TEMP_REG"))) + "\"");
						writer.append(",");
						writer.append("\"" + checkNullValue(String.valueOf(ctrow.get("TEMP_UNT1"))) + "\"");

						writer.append("\r\n");
						contCount++;

					}
					BolCount++;
				}

			}
			writer.append("\"END\",\"" + contCount + "\",\"" + BolCount + "\",\"Marsa Ocean Manifest Version no:1\"");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String vessel) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_VOYAGE, new Object[] { vessel });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId(String.valueOf(row.get("voyage_id")));
				bean.setText(String.valueOf(row.get("voyagewithrota")));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public  List<String> insertStackUsageNew(List<TransSummaryBean> list, TransSummaryBean bean) {
		String alertMsg = "";

		List<String> stackUsage = new ArrayList<>();
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String ipol = bean.getPol();
			String ipod = bean.getPod();
			String polseq = "0", podseq = "0";
			String pol = "", pod = "";
			String email = bean.getEmail();

			if (checkNullValue(bean.getPol()).indexOf("-") != -1) {
				String[] polarr = bean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}

			if (checkNullValue(bean.getPod()).indexOf("-") != -1) {
				String[] podarr = bean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			int j = 0;
			for (int i = 0; i < list.size(); i++) {
				TransSummaryBean listbean = list.get(i);
				String stackUsageId = jdbcTemplate.queryForObject(StackUsageQueryUtil.getBillIdAutoIncrement, new Object[] {}, String.class);

				jdbcTemplate.update(
						TransSummaryQueryUtil.GET_STACK_USAGE_NEW,
						new Object[] { stackUsageId, listbean.getCustomer(), listbean.getVoyage(), listbean.getLoadvessel(), listbean.getD20(),
								listbean.getD40(), listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getR20(),
								listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), userId,
								(listbean.getDi20()+listbean.getMi20()),(listbean.getDi40()+listbean.getMi40()), listbean.getImc5120(), listbean.getImc5140(), listbean.getPol(), listbean.getPod(), listbean.getPod(),listbean.getExp_arrive_date() });

				jdbcTemplate.update("UPDATE customer_trans_discharge_load SET stack_usage_id ='" + stackUsageId + "',MODIFIED_BY='" + userId
						+ "',MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')");


				
				List<Map<String, Object>> rowdb = getMailTransSummary("T.DIS_LOAD_ID", "'" + listbean.getLoadId() + "'");
			//	String loaddat = TransModuleMailFormat.generateTransSummaryForMail(bean, rowdb);
				String cust = listbean.getCustomer();
				String emailId = getAgentEmailId(cust);
				TransModuleMailFormat.sendMailByFpod("appsupport@marsaocean.com",listbean.getPod(),listbean);

				stackUsage.add(stackUsageId);

			}
			alertMsg = "Stack usage Saved Successfully";
		} catch (Exception e) {
			e.printStackTrace();

			alertMsg = "Unable to save Stack Usage" + e.getMessage();
		}
		return stackUsage;
	}

	@Override
	public List<TransSummaryBean> getTransSummaryNew(TransSummaryBean bean) {
		List<TransSummaryBean> list = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String shipementterms = bean.getShipmentterms();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String crvessel = bean.getCrvessel();
			String crvoyage = bean.getCrvoyage();
			String datafrom = bean.getDatafrom();
			String tvessel = bean.getTvessel();
			String tvoyage = bean.getTvoyage();
			String rotation=bean.getRotation();
			String loadrotation = checkData(bean.getLoadrotation());
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + voyage + "'";
			}
			if (!checkNullValue(tvessel).equals("")) {
				wherecond = wherecond + " AND VESSEL_NAME like '" + tvessel + "%'";
			}
			if (!checkNullValue(tvoyage).equals("")) {
				wherecond = wherecond + " AND AGENT_VOYAGE_NUMBER ='" + tvoyage + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				wherecond = wherecond + " AND LOAD_PORT in ('" + pol + "')";
			}
			if (!checkNullValue(pod).equals("")) {
				wherecond = wherecond + " AND DISTINATION_PORT in ('" + pod + "')";
			}
			if (!checkNullValue(port).equals("")) {
				wherecond = wherecond + " AND POT1 ='" + port + "'";
			}
			if (!checkNullValue(containerNo).equals("")) {
				wherecond = wherecond + " and container_no||CHECK_DIGIT like '%" + containerNo + "%'";
			}
			if (!checkNullValue(shipementterms).isEmpty()) {
				wherecond = wherecond + " and SHIPMENT_TERM  in ('" + shipementterms + "')  ";
			} 

			if (checkNullValue(shipementterms).equals("STACKUSAGE") || checkNullValue(shipementterms).equals("FICY")) {
				wherecond = wherecond + "  and  (STACK_USAGE_ID is null or  coalesce(trim(STACK_USAGE_ID),'')='')  ";
			} else {
				wherecond = wherecond + "    and (CURR_VOYAGE is null or  coalesce(trim(CURR_VOYAGE),'')='') ";
			}

			
			if (!checkNullValue(crvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvessel + "%' ";

			}
			if (!checkNullValue(crvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + crvoyage + "%' ";

			}
			String lvessel=bean.getLvessel();
			String lvoyage=bean.getLvoyage();
			String noofinstalment=bean.getNoofinstalment();
			
			
			if (!checkNullValue(lvessel).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvessel + "%'";

			}
			if (!checkNullValue(lvoyage).equals("")) {

				wherecond = wherecond + " AND CURR_VOYAGE like '" + lvoyage + "%'";

			}
			
			if (!checkNullValue(noofinstalment).equals("")) {

				wherecond = wherecond + " AND no_of_instalment like '" + noofinstalment + "%'";

			}if (!checkData(rotation).equals("")) {
				wherecond = wherecond +  "  and (trim(BOTH ' ' FROM trim(rotation_number))='" + rotation + "')";
			}if (!checkData(loadrotation).equals("")) {
				wherecond = wherecond +  "  and (load_rotation='" + loadrotation + "' or CURR_ROTATION='" + loadrotation + "')";
			}
			/*if (wherecond.isEmpty()) {
				wherecond = " limit 100";
			}*/
			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(
							TransSummaryQueryUtil.GET_TRANS_SUMMARY_NEW
									+ wherecond
									+ " GROUP BY STACK_USAGE,SHIPMENT_TERM, MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,"
									+ " LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,customer_trans_discharge_load.load_vessel,"
									+ "customer_trans_discharge_load.load_rotation,payer_id,sub_slot,exp_arrive_date,stackusg_type "
									+ "       " + "      ) a", new Object[] {});

//			System.out.println(TransSummaryQueryUtil.GET_TRANS_SUMMARY_NEW + wherecond
//					+ " GROUP BY STACK_USAGE,SHIPMENT_TERM, MLO,ORIGIN_PORT,LOAD_PORT,POT1,POT2,POT3,DISTINATION_PORT,LINE_CODE,"
//					+ " VESSEL_NAME,AGENT_VOYAGE_NUMBER,TRANS_DISCHARGE_LOAD.load_vessel,TRANS_DISCHARGE_LOAD.load_rotation,payer_id,sub_slot,stackusg_type "
//					+ "       " + "      ) a");

			for (Map row : rows) {
				TransSummaryBean lbean = new TransSummaryBean();
				lbean.setCountcontainer(checkNullValue(String.valueOf(row.get("countcontainer"))));
				lbean.setStackusage(checkNullValue(String.valueOf(row.get("STACK_USAGE"))));
				lbean.setLoadId(checkNullValue(String.valueOf(row.get("DIS_LOAD_ID"))));
				lbean.setShipmentterms(checkNullValue(String.valueOf(row.get("SHIPMENT_TERM"))));
				lbean.setCustomershortname(checkNullValue(String.valueOf(row.get("MLOSHORTNAME"))));
				lbean.setCustomer(checkNullValue(String.valueOf(row.get("MLO"))));
				lbean.setOriginport(checkNullValue(String.valueOf(row.get("ORIGIN_PORT"))));
				lbean.setPol(checkNullValue(String.valueOf(row.get("LOAD_PORT"))));
				lbean.setPot1(checkNullValue(String.valueOf(row.get("pot1"))));
				lbean.setPot2(checkNullValue(String.valueOf(row.get("pot2"))));
				lbean.setPot3(checkNullValue(String.valueOf(row.get("pot3"))));
				lbean.setPod(checkNullValue(String.valueOf(row.get("DISTINATION_PORT"))));
				lbean.setLinecode(checkNullValue(String.valueOf(row.get("LINE_CODE"))));
				lbean.setVessel(checkNullValue(String.valueOf(row.get("VESSEL_NAME"))));
				lbean.setVoyage(checkNullValue(String.valueOf(row.get("AGENT_VOYAGE_NUMBER"))));
				lbean.setLoadvessel(checkNullValue(String.valueOf(row.get("load_vessel"))));
				lbean.setLoadrotation(checkNullValue(String.valueOf(row.get("load_rotation"))));
				lbean.setRemarks("  EX.VOY  " + checkNullValue(String.valueOf(row.get("AGENT_VOYAGE_NUMBER"))) + " EX.POL " + checkNullValue(String.valueOf(row.get("ORIGIN_PORT")))+"  "+checkNullValue(String.valueOf(row.get("remarks"))));
				lbean.setD20(checkNullInteger(String.valueOf(row.get("D20"))));
				lbean.setD40(checkNullInteger(String.valueOf(row.get("D40"))));
				lbean.setD45(checkNullInteger(String.valueOf(row.get("D45"))));
				lbean.setM20(checkNullInteger(String.valueOf(row.get("M20"))));
				lbean.setM40(checkNullInteger(String.valueOf(row.get("M40"))));
				lbean.setM45(checkNullInteger(String.valueOf(row.get("M45"))));
				lbean.setR20(checkNullInteger(String.valueOf(row.get("R20"))));
				lbean.setR40(checkNullInteger(String.valueOf(row.get("R40"))));
				lbean.setRi20(checkNullInteger(String.valueOf(row.get("RI20"))));
				lbean.setRi40(checkNullInteger(String.valueOf(row.get("RI40"))));
				lbean.setOog20(checkNullInteger(String.valueOf(row.get("OOG20"))));
				lbean.setOog40(checkNullInteger(String.valueOf(row.get("OOG40"))));

				lbean.setDi20(checkNullInteger(String.valueOf(row.get("DI20"))));
				lbean.setDi40(checkNullInteger(String.valueOf(row.get("DI40"))));

				lbean.setMi20(checkNullInteger(String.valueOf(row.get("MI20"))));
				lbean.setMi40(checkNullInteger(String.valueOf(row.get("MI40"))));

				lbean.setDh40(checkNullInteger(String.valueOf(row.get("DH40"))));
				lbean.setRh40(checkNullInteger(String.valueOf(row.get("RH40"))));
				lbean.setMh40(checkNullInteger(String.valueOf(row.get("MH40"))));

				lbean.setImc5120(checkNullInteger(String.valueOf(row.get("IMC5120"))));
				lbean.setImc5140(checkNullInteger(String.valueOf(row.get("IMC5140"))));

				lbean.setTotalteus(checkNullInteger(String.valueOf(row.get("TOTAL_TEUES"))));

				lbean.setWeight(checkNullDouble(String.valueOf(row.get("WEIGHT")))/10);
				lbean.setBookingDtl("");
				lbean.setBookingexits(0);
				lbean.setTransDtlId("");
				lbean.setLoadApprove("N");
				lbean.setExp_arrive_date(checkNullValue(String.valueOf(row.get("exp_arrive_date"))));
				
				lbean.setPayerid(checkNullValue(String.valueOf(row.get("payer_id"))));
				lbean.setSubslot(checkNullValue(String.valueOf(row.get("sub_slot"))).isEmpty()?"BA1000":checkNullValue(String.valueOf(row.get("sub_slot"))));
				if (lbean.getShipmentterms().toUpperCase().equals("TBL")) {
					List<Map<String, Object>> bookrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.CHECK_BOOKING, new Object[] {
							lbean.getPol(), lbean.getPot1(), lbean.getPod(), lbean.getCustomer(), lbean.getVoyage() });

					for (Map brow : bookrows) {
						lbean.setBookingDtl(checkNullValue(String.valueOf(brow.get("BOOKING_REQ_DTL_ID"))));
						lbean.setTransDtlId(checkNullValue(String.valueOf(brow.get("TRANSHIPMENT_DTL_ID"))));
						lbean.setBookingexits(1);
						int count = 0;
						System.out.println("book -" + lbean.getBookingDtl());
						List<Map<String, Object>> loading = jdbcTemplate.queryForList(TransSummaryQueryUtil.CHECK_LOADING_APPROVE,
								new Object[] { lbean.getBookingDtl() });

						for (Map cont : loading) {
							count = checkNullInteger(String.valueOf(cont.get("countdata")));
						}
						if (count > 0) {
							lbean.setLoadApprove("Y");
						} else {
							lbean.setLoadApprove("N");
						}

					}
				}

				list.add(lbean);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public String getMloEmailExist(String mlo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String email = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.Check_mlo_code, new Object[] { mlo });
		for (Map row : rows) {
			email = String.valueOf(row.get("email"));
		}
		return email;
	}
	
	@Override
	public StringBuffer getuploadstackCostAlertHeader() {
	
		StringBuffer st = new StringBuffer();
		st.append("<html><body>");
		st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "Stack Cost Not Available for the below entries</b></FONT></td></tr></TABLE><br> ");

		st.append(
				"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: yellow;'>"
						+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>SHIPMENT TERM</b></font></TD>"
						+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>STACK USAGE ID</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EX-VOYAGE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED BY</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>REASON</b></font></TD>"
						+ "</TR>");
		
		return st;	
	}
	
	@Override
	public TransDischargeUploadAlertBean checkstackCostforOthers(List<String> stackUsageId, List<String> transDisID) {
		///////////////////////
		////NOT CALLED/////////////////
		TransDischargeUploadAlertBean mailContents = new TransDischargeUploadAlertBean();
		StringBuffer st = new StringBuffer();
		String transDishID = "";
		try {
			for (String e : transDisID) {
				transDishID += e + "','";
			}
			transDishID = transDishID.substring(0, transDishID.length() - 3);
			List<StackInvoiceBean> lStackInvoiceBean = new ArrayList<>();

			String queryforCYFO = "select  stack_usage as stackUsage,shipment_term as shipmentTerm,coalesce(ts.stack_usage_id,'-') as stackUsageId,coalesce(simvesvoy(ts.vessel_name),'-') VesselCode, coalesce(ts.curr_voyage,'-') voyage,ts.agent_voyage_number as exvoyage, ts.load_port as pol, ts.pot1 as pod, ts.distination_port as fpod, "
					+ " concat(ts.mlo,' - ',cm.short_name) as customer, mm.mlo_name as SUBSLOT, ts.exp_arrive_date, ts.created_dt,concat(em.emp_id,' - ',em.emp_name) as CREATED_BY, "
					+ "CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.d20 END AS d20, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.m20 END AS m20, "
					+ "ts.imc5120 as imco_20, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.ri20 END AS ri20, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text "
					+ "THEN 0::bigint ELSE ts.r20 END AS r20, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.oog20 END AS oog20, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text "
					+ "THEN 0::bigint ELSE ts.d40 END AS d40, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.d45 END AS d45, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text "
					+ "THEN 0::bigint ELSE ts.m40 END AS m40, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.m45 END AS m45, ts.imc5140 as imco_40, CASE WHEN "
					+ "upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.ri40 END AS ri40, CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.oog40 END AS oog40, "
					+ "CASE WHEN upper(ts.line_code::text) = 'PRMOC'::text THEN 0::bigint ELSE ts.r40 END AS r40, COALESCE(sc.d20, 0::numeric) AS d20rate, COALESCE(sc.m20, 0::numeric) AS m20rate, "
					+ "COALESCE(sc.imco_20, 0::numeric) AS imco_20rate, COALESCE(sc.ri20, 0::numeric) AS ri20rate, COALESCE(sc.oog20, 0::numeric) AS oog20rate, COALESCE(sc.d40, 0::numeric) AS d40rate, "
					+ "COALESCE(sc.d45, 0::numeric) AS d45rate, COALESCE(sc.m40, 0::numeric) AS m40rate, COALESCE(sc.m45, 0::numeric) AS m45rate, COALESCE(sc.imco_40, 0::numeric) AS imco_40rate, "
					+ "COALESCE(sc.ri40, 0::numeric) AS ri40rate, COALESCE(sc.oog40, 0::numeric) AS oog40rate, COALESCE(sc.r20, 0::numeric) AS r20rate, COALESCE(sc.r40, 0::numeric) AS r40rate, sc.payer_id "
					+ "from vw_ts_discharge_load_for_stack_alert ts left JOIN mlo_master mm on mm.mlo_code=ts.sub_slot left JOIN customer_master cm on cm.cust_code=ts.mlo left JOIN employee_master em on em.emp_id=ts.created_by left JOIN stack_cost sc ON to_date(to_char(ts.exp_arrive_date::timestamp with time zone, 'dd/mm/yyyy'::text), 'dd/mm/yyyy'::text) >= "
					+ "to_date(to_char(sc.from_date, 'dd/mm/yyyy'::text), 'dd/mm/yyyy'::text) AND to_date(to_char(ts.exp_arrive_date::timestamp with time zone, 'dd/mm/yyyy'::text), 'dd/mm/yyyy'::text) "
					+ "<= to_date(to_char(sc.to_date, 'dd/mm/yyyy'::text), 'dd/mm/yyyy'::text) AND (sc.customer::text = ts.mlo::text OR ts.sub_slot IS NOT NULL AND ts.sub_slot::text <> ''::text "
					+ "AND (sc.payer_id::text IN ( SELECT subslot_payer_mapping.payer FROM subslot_payer_mapping WHERE (subslot_payer_mapping.subslot::text = ANY (ARRAY['C00925'::text, 'C01289'::text])) "
					+ "AND subslot_payer_mapping.subslot::text = ts.sub_slot::text))) AND (ts.payer_id::text = sc.payer_id::text OR ts.payer_id::text = ''::text OR ts.payer_id IS NULL) "
					+ " where ts.dis_load_id in ('" + transDishID.toUpperCase() + "');";
//			System.out.println(queryforCYFO);

			lStackInvoiceBean = jdbcTemplate.query(queryforCYFO, new Object[] {}, new BeanPropertyRowMapper<>(StackInvoiceBean.class));

			boolean isValid = true;
			boolean flag = false;
			boolean sector = false;
			if (lStackInvoiceBean.size() > 0) {
				for (StackInvoiceBean row : lStackInvoiceBean) {
					if (row.getShipmentTerm().equalsIgnoreCase("STACKUSAGE") || (row.getStackUsage().equalsIgnoreCase("Y") && !row.getShipmentTerm().equalsIgnoreCase("TBL"))) {
						isValid = true;
						if (CommonUtil.returnEmptyForNull(row.getStack_cost_id()).isEmpty()) {
							row.setReason("Stack Cost Not Available");
							isValid = false;
						} else if (row.getD20() != 0 && row.getD20RATE() == 0) {
							row.setReason("Stack Cost Not Available for D20");
							isValid = false;
						} else if (row.getD40() != 0 && row.getD40RATE() == 0) {
							row.setReason("Stack Cost Not Available for D40");
							isValid = false;
						} else if (row.getD45() != 0 && row.getD45RATE() == 0) {
							row.setReason("Stack Cost Not Available for D45");
							isValid = false;
						} else if (row.getM20() != 0 && row.getM20RATE() == 0) {
							row.setReason("Stack Cost Not Available for M20");
							isValid = false;
						} else if (row.getM40() != 0 && row.getM40RATE() == 0) {
							row.setReason("Stack Cost Not Available for M40");
							isValid = false;
						} else if (row.getM45() != 0 && row.getM45RATE() == 0) {
							row.setReason("Stack Cost Not Available for M45");
							isValid = false;
						} else if (row.getR20() != 0 && row.getR20RATE() == 0) {
							row.setReason("Stack Cost Not Available for R20");
							isValid = false;
						} else if (row.getR40() != 0 && row.getR40RATE() == 0) {
							row.setReason("Stack Cost Not Available for R40");
							isValid = false;
						} else if (row.getRi20() != 0 && row.getRi20RATE() == 0) {
							row.setReason("Stack Cost Not Available for Ri20");
							isValid = false;
						} else if (row.getRi40() != 0 && row.getRi40RATE() == 0) {
							row.setReason("Stack Cost Not Available for Ri40");
							isValid = false;
						} else if (row.getImco_20() != 0 && row.getImco_20RATE() == 0) {
							row.setReason("Stack Cost Not Available for Imco_20");
							isValid = false;
						} else if (row.getImco_40() != 0 && row.getImco_40RATE() == 0) {
							row.setReason("Stack Cost Not Available for Imco_40");
							isValid = false;
						} else if (row.getOog20() != 0 && row.getOog20RATE() == 0) {
							row.setReason("Stack Cost Not Available for Oog20");
							isValid = false;
						} else if (row.getOog40() != 0 && row.getOog40RATE() == 0) {
							row.setReason("Stack Cost Not Available for Oog40");
							isValid = false;
						}
						if (!isValid) {
							String checkHub = "";
							checkHub = "";
							st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getShipmentTerm()
									+ "</font><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getStackusageId()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getVesselcode()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getVoyage()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getExvoyage()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getPol()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getPod()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getFpod()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getCustomer()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getSubslot()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getCREATED_BY()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getCREATED_dt()
									+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + row.getReason() + "</font></TD></TR>");
							flag = true;
						}
					}
				}
			}
			mailContents.setValid(isValid);
			mailContents.setFlagforMail(flag);
		} catch (Exception e) {
			e.printStackTrace();
		}
		mailContents.setAlertMailBody(st.toString());
		return mailContents;
	}
	
	@Override
	public TransDischargeUploadAlertBean checkstackCost(List<String> stackUsageId,List<String> transDisID) {
		TransDischargeUploadAlertBean mailContents = new TransDischargeUploadAlertBean();
		StringBuffer st = new StringBuffer();
		
		String stackUsageId1 = "";
		 for (String e : stackUsageId) {  
			 stackUsageId1 += e + "','";
	      }
		 stackUsageId1 = stackUsageId1.substring(0,stackUsageId1.length() - 3);
		 
		List<StackInvoiceBean> lStackInvoiceBean = new ArrayList<>();
		String queryExc = "select shipment_term as shipmentTerm,stack_usage as stackUsage,s.stack_usage_id stackUsageId,concat(cusid,' - ',s.CUST_NAME) customer  ,PAYER_CURR_CODE currencyCode, CUST_NAME customer,coalesce(s.voyage_name,'-') voyage,"
				+ "coalesce(simvesvoy(voyage_name),'-') VesselCode, s.SLOT, s.SUBSLOT, s.STACK,s.POL,s.POD,s.FPOD, totalteus,concat(em.emp_id,' - ',em.emp_name) as CREATED_BY,"
				+ "get_payer_account(payer_code) payeraccountCode,coalesce(sector_id,'-') ServiceCode, to_char(s.CREATED_dt,'DD-MM-YYYY') CREATED_dt,D20,D40,D45,M20,M40,M45,R20,R40,OOG20,OOG40,"
				+ "RI20,RI40,IMCO_20,IMCO_40,R20RATE,R40RATE, D20RATE,D40RATE,D45RATE,M20RATE,M40RATE,M45RATE,OOG20RATE,OOG40RATE,RI20RATE,"
				+ "RI40RATE,IMCO_20RATE,IMCO_40RATE, ( (D20*D20RATE)+(D40*D40RATE)+(D45*D45RATE)+(M20*M20RATE)+(M40*M40RATE)+(M45*M45RATE)+(R20*(R20RATE))+"
				+ "(R40*(R40RATE))+(OOG20*(oog20rate)) +(OOG40*(oog40rate))+(RI20*(RI20RATE))+(RI40*(RI40RATE+D40RATE))+(IMCO_20*(IMCO_20RATE))+(IMCO_40*(IMCO_40RATE))) "
				+ "AS REV,ex_voyage_name exvoyage,stack_cost_id,bl_no bl,case when bl_no is null or bl_no ='' then 'false' else 'true' end blRelated,"
				+ "get_payer_shortname(stackpayer_id) payername,reverseapproval ,stackusg_type as stackActivityType,activity_type as costActivityType, "
				+ "(case when su.stack_usage_id is null then 'N' else 'Y' end) as flag from vw_stack_invoice_for_alert s   left join employee_master em on em.emp_id=s.CREATED_BY "
				+ " left join PAYER_MASTER p on p.payer_code=payer_id  "
				+ "left join voyage on voyage.voyage_id=ex_voyage_name   left join  (select stack_usage_id,discharge_dt from stack_usage) su on su.stack_usage_id = s.stack_usage_id "
				+ "and su.discharge_dt::date <='31-Dec-2018' where s.stack_usage_id is not null and stackusg_type not in ('NOT LANDED CONTAINERS')  AND upper(s.stack_usage_id) in ('" + stackUsageId1.toUpperCase() + "')";
//		System.out.println(queryExc);
		
		lStackInvoiceBean = jdbcTemplate.query(queryExc, new Object[] {}, new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		boolean isValid = true;
		boolean flag = false;
		boolean sector = false;
		if (lStackInvoiceBean.size()>0) {
		for (StackInvoiceBean row : lStackInvoiceBean) {
//			if ((row.getShipmentTerm().equalsIgnoreCase("STACKUSAGE") || row.getStackUsage().equalsIgnoreCase("Y"))) {
				isValid = true;
				if (CommonUtil.returnEmptyForNull(row.getStack_cost_id()).isEmpty()) {
					row.setReason("Stack Cost Not Available");
					isValid = false;
				} else if (row.getD20() != 0 && row.getD20RATE() == 0) {
					row.setReason("Stack Cost Not Available for D20");
					isValid = false;
				} else if (row.getD40() != 0 && row.getD40RATE() == 0) {
					row.setReason("Stack Cost Not Available for D40");
					isValid = false;
				} else if (row.getD45() != 0 && row.getD45RATE() == 0) {
					row.setReason("Stack Cost Not Available for D45");
					isValid = false;
				} else if (row.getM20() != 0 && row.getM20RATE() == 0) {
					row.setReason("Stack Cost Not Available for M20");
					isValid = false;
				} else if (row.getM40() != 0 && row.getM40RATE() == 0) {
					row.setReason("Stack Cost Not Available for M40");
					isValid = false;
				} else if (row.getM45() != 0 && row.getM45RATE() == 0) {
					row.setReason("Stack Cost Not Available for M45");
					isValid = false;
				} else if (row.getR20() != 0 && row.getR20RATE() == 0) {
					row.setReason("Stack Cost Not Available for R20");
					isValid = false;
				} else if (row.getR40() != 0 && row.getR40RATE() == 0) {
					row.setReason("Stack Cost Not Available for R40");
					isValid = false;
				} else if (row.getRi20() != 0 && row.getRi20RATE() == 0) {
					row.setReason("Stack Cost Not Available for Ri20");
					isValid = false;
				} else if (row.getRi40() != 0 && row.getRi40RATE() == 0) {
					row.setReason("Stack Cost Not Available for Ri40");
					isValid = false;
				} else if (row.getImco_20() != 0 && row.getImco_20RATE() == 0) {
					row.setReason("Stack Cost Not Available for Imco_20");
					isValid = false;
				} else if (row.getImco_40() != 0 && row.getImco_40RATE() == 0) {
					row.setReason("Stack Cost Not Available for Imco_40");
					isValid = false;
				} else if (row.getOog20() != 0 && row.getOog20RATE() == 0) {
					row.setReason("Stack Cost Not Available for Oog20");
					isValid = false;
				} else if (row.getOog40() != 0 && row.getOog40RATE() == 0) {
					row.setReason("Stack Cost Not Available for Oog40");
					isValid = false;
				}
			if (!isValid) {					
					String checkHub="";
						checkHub="";
						st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ row.getShipmentTerm()
								+ "</font><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getStackusageId()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getVesselcode()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getVoyage()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getExvoyage()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getPol()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getPod()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getFpod()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getCustomer()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getSubslot()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getCREATED_BY()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getCREATED_dt()
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
									+ row.getReason()
								+ "</font></TD></TR>");
						flag = true;
			}
//			}	
		}
	}
		mailContents.setValid(isValid);
		mailContents.setFlagforMail(flag);
		mailContents.setAlertMailBody(st.toString());
		return mailContents;	
	}
	
	@Override
	public boolean getuploadstackCostAlert(StringBuffer sendBody) {
		boolean condition = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		Email email = new Email();
		StringBuffer st = new StringBuffer();			
		st.append(sendBody);
		st.append("</table></body></html>");
	String from = "appsupport@marsaocean.com";
	String emailId = "";
	emailId = jdbcTemplate.queryForObject("select email_id from employee_master where login_flag='E' and emp_id='"+userId+"'", String.class);
	String bccIds ="support@paragondynamics.in";
	String toIds  ="appsupport@marsaocean.com";
	 if(!emailId.equalsIgnoreCase("")) {

		 toIds = emailId +","+ toIds;
	 }
	 else {

		 toIds = toIds;
	 }
	
	 email.setSubject("T/S Discharge Load without Stack Cost");

	String[] to = null;

	String[] bccId = null;
	try {
		to = separtormailIds(toIds);
		bccId = separtormailIds(bccIds);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	email.setFromEmailAddress(from);
	email.setToEmailAddress(to);
	email.setBccEmailAddress(bccId);
	email.setBodyHtml(st.toString());
	/*String[] bccMail = { "sgopes@gmail.com" };
	email.setBccEmailAddress(bccMail);*/
		try {
			sendMail(email, "");
			condition = true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	String finalstring="";
	for (int n = 0; n<to.length; n++) {
		finalstring += to[n]+",";
		}
	finalstring = finalstring.substring(0,finalstring.length()-1);
	System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);
	return condition;
	}
	

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}
	
	
	
	// insert via pdf
	@Override    
	public TransSummaryBean InsertPdf(List<TransSummaryBean> headerDataList) {        
		boolean isSuccess = false;  
		TransSummaryBean TransSummaryBean = new TransSummaryBean();
		
		try {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		for (TransSummaryBean bean : headerDataList) {
			int count = 0;
			count =  jdbcTemplate.queryForObject(TransSummaryQueryUtil.GET_DUPLICATE_INVOICE, new Object[] { bean.getPort_invoice_no(), bean.getRotation_no(), bean.getContainer_no()}, Integer.class);
			
			    if(count == 0){	
			    						
				jdbcTemplate.update(TransSummaryQueryUtil.INSERT_PDF_FILE, new Object[] { bean.getPort_invoice_no(), bean.getRotation_no(), bean.getContainer_no(),
						bean.getCheck_digit(), bean.getIso_code(), bean.getSize_type(), bean.getCharge_details(), bean.getContainer_category(),
						bean.getDesignation(), bean.getContainer_status(), userId });			
				isSuccess= true;
				TransSummaryBean.setSuccess(isSuccess);
				
			    }else{
			    	isSuccess= false;
					TransSummaryBean.setSuccess(isSuccess);
					TransSummaryBean.setPort_invoice_no(bean.getPort_invoice_no());
			    	
			    }
			    }
			
		} catch (Exception e) {  
				e.printStackTrace();  
			}  
		  
		return TransSummaryBean;  
	}
	
	/*
	@Override
	public List<TransSummaryBean> getList(TransSummaryBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<TransSummaryBean> objbean = new ArrayList<>();
		String whereCond = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String value = bean.getRotation();
			int length = value.length();
			
			if(length != 6){
				String rotationNo = jdbcTemplate.queryForObject(TransSummaryQueryUtil.GET_ROTATION_NO, new Object[] { bean.getRotation()}, String.class);
			
				String A ="select pit.container_no, pit.rotation_no,pit.charge_details, pit.check_digit, pit.size_type, "
						+ "pit.iso_code, pit.designation, "
						+ "CASE when null_or_empty(tdl.container_no)=true then 'Missing' else 'Excess' end  from port_invoice_tdl pit "
						+ "left join trans_discharge_load tdl "
						+ "on tdl.container_no = pit.container_no and "
						+ "tdl.designation = pit.designation and "
						+ "tdl.rotation_number = pit.rotation_no "
						+ "where null_or_empty(tdl.reversed)=true and pit.container_no not in(select container_no from trans_discharge_load) and pit.rotation_no in trim('" + rotationNo + "')";
				
				String B = "select tdl.container_no, tdl.rotation_number, tdl.check_digit as tdlCheckDigit, "
						+ "tdl.size_type as tdlSizeType, "
						+ "tdl.iso_code as tdlIsoCode, tdl.designation as tdlDesignation, "
						+ "CASE when null_or_empty(tdl.container_no)=true then 'Missing' else 'Excess' end  from trans_discharge_load tdl "
						+ "left join port_invoice_tdl pit"
						+ " on pit.container_no = tdl.container_no and "
						+ "pit.designation = tdl.designation and "
						+ "pit.rotation_no = tdl.rotation_number "
						+ "where  null_or_empty(tdl.reversed)=true and tdl.container_no not in(select container_no from port_invoice_tdl) and pit.rotation_no in trim('" + rotationNo + "')";
				
				
				String A = "with A as("
				+ "select pit.port_invoice_no, pit.container_no, pit.rotation_no,pit.charge_details, pit.check_digit, pit.size_type, "
				+ "pit.iso_code, pit.designation, "
				+ "CASE when null_or_empty(tdl.container_no)=true then 'Missing' else 'Excess' end  from port_invoice_tdl pit "
				+ "left join trans_discharge_load tdl "
				+ "on tdl.container_no = pit.container_no and "
				+ "tdl.designation = pit.designation and "
				+ "tdl.rotation_number = pit.rotation_no "
				+ "where null_or_empty(tdl.reversed)=true and pit.container_no not in(select container_no from trans_discharge_load) and pit.rotation_no in ('" + rotationNo + "')) , "
				+ "B as("
				+ "select tdl.container_no, tdl.rotation_number, tdl.check_digit as tdlCheckDigit, "
				+ "tdl.size_type as tdlSizeType, "
				+ "tdl.iso_code as tdlIsoCode, tdl.designation as tdlDesignation, "
				+ "CASE when null_or_empty(tdl.container_no)=true then 'Missing' else 'Excess' end  from trans_discharge_load tdl "
				+ "left join port_invoice_tdl pit"
				+ " on pit.container_no = tdl.container_no and "
				+ "pit.designation = tdl.designation and "
				+ "pit.rotation_no = tdl.rotation_number "
				+ "where  null_or_empty(tdl.reversed)=true and tdl.line_code = 'IWS' and tdl.container_no not in(select container_no from port_invoice_tdl) and pit.rotation_no in ('" + rotationNo + "')) , ";
				
				
				String B = A + TransSummaryQueryUtil.GET_PORT_INVOICE;
				
				List<TransSummaryBean> objbeans = jdbcTemplate.query(B,
						new BeanPropertyRowMapper<>(TransSummaryBean.class));
				
				objbean = (List<TransSummaryBean>) jdbcTemplate.queryForObject(TransSummaryQueryUtil.GET_PORT_INVOICE, new Object[] { bean.getPort_invoice_no() },
						new BeanPropertyRowMapper<>(TransSummaryBean.class));
				
				for(TransSummaryBean beans : objbeans){
					if(beans.getMisRotationNo().equalsIgnoreCase(rotationNo) || beans.getExcRotationNo().equalsIgnoreCase(rotationNo)){
						objbean.add(beans);
					}
				}
				
				
			}else{
				String A = "with A as("
						+ "select pit.port_invoice_no, pit.container_no, pit.rotation_no,pit.charge_details, pit.check_digit, pit.size_type, "
						+ "pit.iso_code, pit.designation, "
						+ "CASE when null_or_empty(tdl.container_no)=true then 'Missing' else 'Excess' end  from port_invoice_tdl pit "
						+ "left join trans_discharge_load tdl "
						+ "on tdl.container_no = pit.container_no and "
						+ "tdl.designation = pit.designation and "
						+ "tdl.rotation_number = pit.rotation_no "
						+ "where null_or_empty(tdl.reversed)=true and pit.container_no not in(select container_no from trans_discharge_load) and pit.rotation_no in ('" + bean.getRotation() + "')) , "
						+ "B as("
						+ "select tdl.container_no, tdl.rotation_number, tdl.check_digit as tdlCheckDigit, "
						+ "tdl.size_type as tdlSizeType, "
						+ "tdl.iso_code as tdlIsoCode, tdl.designation as tdlDesignation, "
						+ "CASE when null_or_empty(tdl.container_no)=true then 'Missing' else 'Excess' end  from trans_discharge_load tdl "
						+ "left join port_invoice_tdl pit"
						+ " on pit.container_no = tdl.container_no and "
						+ "pit.designation = tdl.designation and "
						+ "pit.rotation_no = tdl.rotation_number "
						+ "where  null_or_empty(tdl.reversed)=true and tdl.container_no not in(select container_no from port_invoice_tdl) and pit.rotation_no in ('" + bean.getRotation() + "')) , ";
						
						
						String B = A + TransSummaryQueryUtil.GET_PORT_INVOICE;
						
						List<TransSummaryBean> objbeans = jdbcTemplate.query(B,
								new BeanPropertyRowMapper<>(TransSummaryBean.class));
						
						
						for(TransSummaryBean beans : objbeans){
							if(beans.getMisRotationNo().equalsIgnoreCase(bean.getRotation()) || beans.getExcRotationNo().equalsIgnoreCase(bean.getRotation())){
								objbean.add(beans);
							}
						}
				
			}
			
			} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

*/	

	
	@Override
	public List<TransSummaryBean> getMissingList(TransSummaryBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<TransSummaryBean> objbean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			String value = bean.getRotation();
			int length = value.length();
			
			if(length != 6){
				String rotationNo = jdbcTemplate.queryForObject(TransSummaryQueryUtil.GET_ROTATION_NO, new Object[] { bean.getRotation()}, String.class);
			
			objbean =jdbcTemplate.query(TransSummaryQueryUtil.GET_MISSING_LIST, 
					new BeanPropertyRowMapper<>(TransSummaryBean.class), rotationNo, rotationNo, rotationNo);

			}else{
				objbean =jdbcTemplate.query(TransSummaryQueryUtil.GET_MISSING_LIST, 
						new BeanPropertyRowMapper<>(TransSummaryBean.class), bean.getRotation(), bean.getRotation(), bean.getRotation());
			}
			
				
			
			} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public List<TransSummaryBean> getExcessList(TransSummaryBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<TransSummaryBean> objbean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			String value = bean.getRotation();
			int length = value.length();
			
			if(length != 6){
				String rotationNo = jdbcTemplate.queryForObject(TransSummaryQueryUtil.GET_ROTATION_NO, new Object[] { bean.getRotation()}, String.class);
				objbean =jdbcTemplate.query(TransSummaryQueryUtil.GET_EXCESS_LIST, 
						new BeanPropertyRowMapper<>(TransSummaryBean.class), rotationNo, rotationNo, rotationNo);
				
			}
			else{
			objbean =jdbcTemplate.query(TransSummaryQueryUtil.GET_EXCESS_LIST, 
					new BeanPropertyRowMapper<>(TransSummaryBean.class), bean.getRotation(), bean.getRotation(), bean.getRotation());
			}
				
				
			
			} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}
	
	
	@Override
	public List<TransSummaryBean> getAvailableList(TransSummaryBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<TransSummaryBean> objbean = new ArrayList<>();
		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			objbean =jdbcTemplate.query(TransSummaryQueryUtil.GET_AVAILABLE_LIST, 
					new BeanPropertyRowMapper<>(TransSummaryBean.class), bean.getRotation());

				
				
			
			} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}
	
	
	@Override
	public TransSummaryBean checkPortRotation(TransSummaryBean bean) {
		TransSummaryBean TransSummaryBean = new TransSummaryBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			int count = 0;
			
			count = jdbcTemplate.queryForInt(TransSummaryQueryUtil.Check_valid_Port_or_Rotation, bean.getRotation(), bean.getRotation()); 

			if(count > 0){
				TransSummaryBean.setSuccess(true);
			}else{
				TransSummaryBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return TransSummaryBean;
	}
	
	@Override
	public List<TransSummaryBean> getStackusageid() {
		List<TransSummaryBean> stackusageidList = new ArrayList<>();
		try {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		stackusageidList = jdbcTemplate.query(TransSummaryQueryUtil.getStackusageidlist, new BeanPropertyRowMapper<>(TransSummaryBean.class));

		 
		
		
	}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		return stackusageidList;
	}
	

	
	

}
