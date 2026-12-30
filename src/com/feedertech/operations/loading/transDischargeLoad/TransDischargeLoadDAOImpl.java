package com.feedertech.operations.loading.transDischargeLoad;

import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.CompanyDetails.CompanyDetailsQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.operations.loading.transSummary.TransSummaryBean;
import com.feedertech.operations.loading.transSummary.TransSummaryQueryUtil;
import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingQueryUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.stackusage.StackUsageQueryUtil;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingQueryUtil;

@Repository
public class TransDischargeLoadDAOImpl implements TransDischargeLoadDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransDischargeLoadDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ServletContext servletContext;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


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
	
	private String getDoubleSplitValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				String a[]=text.split(".");
				if(a.length>0){
					decimalPlaces=a[0];
				}else{
					decimalPlaces = text;
				}
				
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	@Override
	public TransDischargeUploadAlertBean TSuploadFile(TransDischargeLoadBean bean, ArrayList detailList, String userId,String uploadType) {
		String alert = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		TransDischargeUploadAlertBean transDischAlert = new TransDischargeUploadAlertBean();
		try {

			List<String> transDisID = new ArrayList<>();
			for (int i = 0; i < detailList.size(); i++) {
				String ficyBookDtlId = "";
				String dtlid = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.GET_SEQ, String.class);

				TransDischargeLoadDtlBean slotdtl = (TransDischargeLoadDtlBean) detailList.get(i);
				
				int id = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.CHECK_CONTAINERS,new Object[]{checkData(slotdtl.getContainer_no()), getDoubleValue(checkData(slotdtl.getCheck_digit())),checkData(slotdtl.getRotation_number()),checkData(slotdtl.getLine_code()) },
						Integer.class);
//				if(checkData(slotdtl.getShipment_term()).equals("STACKUSAGE")){
//					 id = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.CHECK_CONTAINERS_STACK_USAGE,new Object[]{checkData(slotdtl.getContainer_no()),checkData(slotdtl.getRotation_number())	},
//								Integer.class);
//				}
			
				Boolean isInvoiceable = false;
				if(!uploadType.equalsIgnoreCase("CA")){
					isInvoiceable = jdbcTemplate.queryForObject("  with tdl as (select ?::text as rotation_number, upper( ?::text )  as container_nos   ), "
							+ " stk_inv_cnt as(select rot_number,replace(replace(upper(contnr_no ),'CA_',''),'DP_','')  as conr_nos from stack_usage_inv_cntr where new_invoice_allow ='N' group by  rot_number, contnr_no   ) "
							+ "  select case when count(*)>0 then false else true end status from tdl where (rotation_number,container_nos) in (select rot_number,conr_nos from stk_inv_cnt)  ", new Object[] { checkData(slotdtl.getRotation_number()),checkData(slotdtl.getContainer_no()) }, Boolean.class);
				}else{
					////For CA alone dup check removed////////
					isInvoiceable = true;
				}
				
				if(isInvoiceable!=null &&  isInvoiceable && id==0){
					////checked in new table also////
					id = 0;
				}else{
					id =1;
				}
				
				System.out.println(checkData(slotdtl.getLoad_rotation()));
				if(id==0){
				jdbcTemplate.update(
						TransDischargeLoadQueryUtil.INSERT_DTL,
						new Object[] { checkData(dtlid), checkData(slotdtl.getShipment_term()), checkData(slotdtl.getStack_usage()),
								checkData(slotdtl.getMlo()), checkData(slotdtl.getContainer_no()),
								getDoubleValue(checkData(slotdtl.getCheck_digit())), getDoubleValue(checkData(slotdtl.getIso_code())),
								checkData(slotdtl.getDesignation()), getDoubleValue(checkData(slotdtl.getStowage())), getDoubleSplitValue(checkData(slotdtl.getSeal_no())),
								checkData(slotdtl.getCont_code()), checkData(slotdtl.getOrigin_port()), checkData(slotdtl.getLoad_port()),
								checkData(slotdtl.getPot1()), checkData(slotdtl.getPot2()), checkData(slotdtl.getPot3()),
								checkData(slotdtl.getDistination_port()), checkData(slotdtl.getConsignee()), checkData(slotdtl.getTotal_weight()),
								checkData(slotdtl.getImco()),
								checkData(slotdtl.getUnno()), checkData(slotdtl.getImco_code_2()), checkData(slotdtl.getUnno_2()),
								checkData(slotdtl.getImco_code_3()), checkData(slotdtl.getUnno_3()),  
								checkData(slotdtl.getImco_code_4()), checkData(slotdtl.getUnno_4()),
								checkData(slotdtl.getImco_code_5()), checkData(slotdtl.getUnno_5()),
								checkData(slotdtl.getImco_code_6()), checkData(slotdtl.getUnno_6()), checkData(slotdtl.getReefer_set_temp()),
								checkData(slotdtl.getUnit_of_temp()), checkData(slotdtl.getOut_of_guage_ind()), checkData(slotdtl.getOver_height()),
								checkData(slotdtl.getOver_width_left()), checkData(slotdtl.getOver_width_right()),
								checkData(slotdtl.getOver_length_front()), checkData(slotdtl.getOver_length_back()),
								checkData(slotdtl.getBill_of_loading()), checkData(slotdtl.getShipper_name()),
								checkData(slotdtl.getShipper_adddress()), checkData(slotdtl.getConsignee_name()),
								checkData(slotdtl.getConsignee_address()), checkData(slotdtl.getNorify_name()),
								checkData(slotdtl.getNotify_address()), checkData(slotdtl.getMasrks_numer()), checkData(slotdtl.getCommodity_desc()),
								checkData(slotdtl.getTare_weight()), checkData(slotdtl.getSize_type()), checkData(slotdtl.getCargo_consign_weiht()),
								userId, checkData(slotdtl.getLine_code()), checkData(slotdtl.getVoyage_agent_code()),
								checkData(slotdtl.getVessel_name()), checkData(slotdtl.getAgent_voyage_number()),
								checkData(slotdtl.getPort_code_dis()), checkData(slotdtl.getExp_arrive_date()),
								checkData(slotdtl.getRotation_number()), checkData(slotdtl.getMess_type()), checkData(slotdtl.getNo_of_instalment()),
								checkData(bean.getFilename()), checkData(bean.getFilepath()), checkData(slotdtl.getLoad_vessel()),
								checkData(slotdtl.getLoad_rotation()), checkData(slotdtl.getRemarks()), checkData(slotdtl.getLoad_vessel()),
								checkData(slotdtl.getLoad_vessel()), checkData(slotdtl.getLoad_rotation()), checkData(slotdtl.getPayer_id()),
								checkData(slotdtl.getSub_slot()),checkData(slotdtl.getTs_thc_payer()),checkData(slotdtl.getMrn_No()),
								checkData(slotdtl.getAcknowledge()),checkData(slotdtl.getStackusgtype()).toUpperCase(),
								
								checkData(slotdtl.getOrigin_port_iso()), checkData(slotdtl.getLoad_port_iso()),
								checkData(slotdtl.getPot1_iso()), checkData(slotdtl.getPot2_iso()), checkData(slotdtl.getPot3_iso()),
								checkData(slotdtl.getDestination_port_iso()),checkData(slotdtl.getAgent_name())
								,checkData(slotdtl.getContact()),checkData(slotdtl.getAgent_email()),checkData(slotdtl.getBookingAgent()), checkData(slotdtl.getOutoflstcntr()) 
								, checkData(slotdtl.getSpecialRemarks())						
							
								

						});
				UserLog userLog = userlogDao.userLogForInsert(slotdtl, dtlid, userId);
				auditLogDao.auditLogForInsert(slotdtl, userLog, null);
				transDisID.add(dtlid);
				transDischAlert.setTransDisID(transDisID);
				if(checkData(slotdtl.getShipment_term()).equals("FICY") && checkData(slotdtl.getStack_usage()).isEmpty()){
					try{
							Integer ficyBookDtlIdCount= jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.GET_FICY_BOOK_DTL_WITHOUT_STCK_USG_COUNT, new Object[] {  checkData(slotdtl.getMlo()),checkData(slotdtl.getLoad_port()),checkData(slotdtl.getPot1()), checkData(slotdtl.getAgent_voyage_number()) },Integer.class);
							if(ficyBookDtlIdCount != 0) {
								ficyBookDtlId =jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.GET_FICY_BOOK_DTL_WITHOUT_STCK_USG, new Object[] { checkData(slotdtl.getMlo()),checkData(slotdtl.getLoad_port()),checkData(slotdtl.getPot1()), checkData(slotdtl.getAgent_voyage_number()) },String.class);
								jdbcTemplate.update(TransDischargeLoadQueryUtil.UPDATE_FICY_BOOK_DTL_ID ,new Object[] { ficyBookDtlId,dtlid   });
							}
							else {
								alert =alert +"<li>"+"This is FICY container "+ checkData(slotdtl.getContainer_no()) +" and First Leg Booking is not available to map in TDL</li>";
							}
						}catch(Exception e){
						e.printStackTrace();
					}
				}
				}else{
					alert =alert +"<li>"+checkData(slotdtl.getContainer_no()) +" Container already uploaded</li>";
				}

			}
			 if(alert.isEmpty()){
				 alert = "File uploaded successfully";	
			}
			 transDischAlert.setAlert(alert);
		} catch (Exception e) {
			e.printStackTrace();
			alert = "unable to save upload file" + e.getMessage();
		}
		return transDischAlert;
	}

	@Override
	public String bulkDelete(List<TransDischargeLoadDtlBean> list, String userId) {
		String alert = "";
		int count=0;
		try {
			StringBuffer sb = new StringBuffer();
			StringBuffer sb1 = new StringBuffer();
			for (int i = 0; i < list.size(); i++) {
				TransDischargeLoadDtlBean slotMessageDTO = list.get(i);
				System.out.println(userId+"----------"+slotMessageDTO.getCreated_by());
				if ( (slotMessageDTO.isSelect() == true && !userId.equals(slotMessageDTO.getCreated_by())) && !userId.equals("M001") ) {
					sb.append(slotMessageDTO.getContainer_no() + " , ");
				}
				if (slotMessageDTO.isSelect() == true && (userId.equals(slotMessageDTO.getCreated_by()) || userId.equals("M001") ) ) {
					Integer stackInvCount = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.TDL_STACK_INV_COUNT, new Object[] {  slotMessageDTO.getDis_load_id() },Integer.class); 
					if(stackInvCount!=null && stackInvCount==0){
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.CHECK_CURR, new Object[] {  slotMessageDTO.getDis_load_id()  });
						for (Map row : rows) {
							count = Integer.parseInt(checkData(String.valueOf(row.get("countdata"))));
						}
					
						if(count == 0){
							jdbcTemplate.update(TransDischargeLoadQueryUtil.DELETE_CONTAINERS, new Object[] { slotMessageDTO.getDis_load_id() });
						}else{
							
							
					/*	int	id = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.GET_LOADING,new Object[]{slotMessageDTO.getDis_load_id()}, Integer.class);
						
						if(id==0){
							
							String type="";
							int flag=0;
							String transdtlid="";
							List<Map<String, Object>> brows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_FLAG,new Object[]{slotMessageDTO.getDis_load_id()});
							for (Map row : brows) {
								type=String.valueOf(row.get("trans_flag"));
								flag=Integer.parseInt(String.valueOf(row.get("flag")));
								transdtlid=String.valueOf(row.get("TRANSHIPMENT_DTL_ID"));		
							}
							if(flag>1){
								String updatedata = " update TRANSHIPMENT_REQUEST_DETAIL set " + type + "=0  where TRANSHIPMENT_DTL_ID='" + transdtlid + "'";
								jdbcTemplate.update(updatedata);
							}
							

							jdbcTemplate.update(TransDischargeLoadQueryUtil.DELETE_BOOKING, new Object[] { slotMessageDTO.getDis_load_id() });
							
							jdbcTemplate.update(TransDischargeLoadQueryUtil.DELETE_STACK, new Object[] { slotMessageDTO.getDis_load_id() });
							
							
							jdbcTemplate.update(TransDischargeLoadQueryUtil.DELETE_CONTAINERS, new Object[] { slotMessageDTO.getDis_load_id() });
						}else{*/
							sb1.append(slotMessageDTO.getContainer_no() + " , ");
							
					//	}
							
							
							
							
						}
						UserLog userLog = userlogDao.userLogForDelete(slotMessageDTO, slotMessageDTO.getDis_load_id(), userId);
						auditLogDao.auditLogForDelete(slotMessageDTO, userLog, slotMessageDTO.getDis_load_id());

						alert = "Data Deleted Successfully";
					}else{
						sb1.append(slotMessageDTO.getContainer_no() + " , ");
					}
					
				}
			}
			if (!sb.toString().isEmpty()) {
				alert = sb.toString() + " No right to delete container.";
			}
			if (!sb1.toString().isEmpty()) {
				alert = sb1.toString() + " Containers already assigned.";
			}
		} catch (Exception e) {
			e.printStackTrace();
			alert = "Unable to delete" + e.getMessage();
		}
		return alert;
	}

	@Override
	public List<TransDischargeLoadDtlBean> getDischargeData(TransDischargeLoadBean ibean) {
		List<TransDischargeLoadDtlBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			String stack = checkData(ibean.getStack());
			String vesselname = checkData(ibean.getVessel_name());
			String voyagename = checkData(ibean.getAgent_voyage_number());
			String rotationnumber = checkData(ibean.getRotation_number());
			String containerNo = checkData(ibean.getContainerNo());
			String tvesselname = checkData(ibean.getTvessel_name());
			String tvoyagename = checkData(ibean.getTagent_voyage_number());
			
			String origin_port = checkData(ibean.getOrigin_port());
			String distination_port = checkData(ibean.getDistination_port());
			String linecode = checkData(ibean.getLine_code());

			String query = "";

			if (!checkData(stack).equals("")) {
				query += "  and line_code = '" + stack + "'";
			}
			
			if (!checkData(vesselname).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER like '" + vesselname + "%'";
			}
			if (!checkData(voyagename).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER='" + voyagename + "'";
			}
			
			if (!checkData(tvesselname).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER like '" + tvesselname + "%'";
			}
			if (!checkData(tvoyagename).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER='" + tvoyagename + "'";
			}

			if (!checkData(rotationnumber).equals("")) {
				query += "  and (trim(BOTH ' ' FROM trim(rotation_number))='" + rotationnumber + "'  or VOYPORT.rotation_no='" + rotationnumber + "' "
						+ " or load_rotation='"+rotationnumber+"')";
			}
			if (!checkData(containerNo).equals("")) {
				query += "  and CONTAINER_NO||CHECK_DIGIT like '%" + containerNo + "%'";
			}if (!checkData(distination_port).equals("")) {
				query += "  and distination_port like '" + distination_port + "'";
			}if (!checkData(origin_port).equals("")) {
				query += "  and origin_port like '%" + origin_port + "%'";
			}
			if (!checkData(linecode).equals("")) {
				query += "  and line_code like '" + linecode + "%'";
			}
			if (userId.equalsIgnoreCase("E682") || userId.equalsIgnoreCase("E740")) {
				query += "  and (distination_port in ('MYPKL','MYPKG') or origin_port in ('MYPKL','MYPKG') or LOAD_PORT in ('MYPKL','MYPKG') or POT1 in ('MYPKL','MYPKG') or POT2 in ('MYPKL','MYPKG') or POT3 in ('MYPKL','MYPKG'))  ";
			}
			if (userId.equalsIgnoreCase("E833")) {
				query += " and AGENT_VOYAGE_NUMBER in (select voyage_id from voyage  where sector_id in ('GALEX','CSC')) ";
			}
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(TransDischargeLoadQueryUtil.GET_DATA + query);
			list = jdbcTemplate.query(TransDischargeLoadQueryUtil.GET_DATA + query, new BeanPropertyRowMapper<>(
					TransDischargeLoadDtlBean.class));
		} catch (Exception e) {

		}
		return list;

	}

	@Override
	public String getcheckPlayerisexists(String payer) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlocode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.FIND_PAYER, new Object[] { payer });
		for (Map row : rows) {
			mlocode = checkData(String.valueOf(row.get("payer_code")));
		}
		return mlocode;
	}

	@Override
	public String getcheckSlotisexists(String subslot) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String mlocode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.getslotcode, new Object[] { subslot });
		for (Map row : rows) {
			mlocode = checkData(String.valueOf(row.get("mlo_code")));
		}
		return mlocode;
	}
	
	@Override
	public int checkTblexists(TransDischargeLoadDtlBean  bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int count = 0;
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_COUNT_TRANS, new Object[] { bean.getOrigin_port(),bean.getAgent_voyage_number(),
				bean.getMlo(),bean.getLoad_port(),bean.getPot1(),bean.getDistination_port(),bean.getVessel_name(),bean.getVessel_name(),bean.getSub_slot() });
		for (Map row : rows) {
			count = Integer.parseInt(checkData(String.valueOf(row.get("countdata"))));
		}
		return count;
	}
	
	@Override
	public int checkContainerexists(TransDischargeLoadDtlBean  bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int count = 0;
		String designation=checkData(bean.getDesignation()).equals("T/S")?"FULL":checkData(bean.getDesignation());
		String containerno=getDoubleValue(bean.getContainer_no()+bean.getCheck_digit());
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.CHECK_SLOT_MSG, new Object[] 
				{  bean.getAgent_voyage_number(),bean.getLoad_port(),bean.getPot1(),bean.getDistination_port(),
				bean.getMlo() });
		if(rows!=null && rows.size()>0){
			for (Map row : rows) {
				 if(checkData(String.valueOf(row.get("container_no"))).equals(containerno) && checkData(String.valueOf(row.get("contr_type"))).equals(designation)
						 && checkData(String.valueOf(row.get("slot_size"))).equals(checkData(bean.getSize_type()))){
					 count = 1;
				 }
			}
		}else{
			count=1;
		}
		
		return count;
	}
	
	@Override
	public int checkBlexists(TransDischargeLoadDtlBean  bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int count=0;
		String cuvoyage = "";
		String shipment = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.CHECK_BL, new Object[] { 
				bean.getBill_of_loading()  });
		for (Map row : rows) {
			cuvoyage = checkData(String.valueOf(row.get("AGENT_VOYAGE_NUMBER")));
			shipment = checkData(String.valueOf(row.get("shipment_term")));
			System.out.println(cuvoyage+"----"+bean.getAgent_voyage_number() +"---"+checkData(cuvoyage).equals(checkData(bean.getAgent_voyage_number())));
			if(!(checkData(cuvoyage).equals(checkData(bean.getAgent_voyage_number()))) || !(checkData(shipment).equals(checkData(bean.getShipment_term())))){
				count=1;
				bean.setVoyage_agent_code(cuvoyage);				
				bean.setShipment_term(shipment);
			}
		}
		return count;
	}
	

	@Override
	public int checkRotation(String voyageCode, String Port, String rotatNumber) throws Exception {
		int isVoyage = 0;
		try {
			isVoyage = jdbcTemplate.queryForInt(TransDischargeLoadQueryUtil.CHECK_ROTATION_NO, new Object[] { Port, rotatNumber, voyageCode });
			if(isVoyage==0){
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVoyage;
	}


	@Override
	public int checkRotationNextLeg(TransDischargeLoadDtlBean  bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int count = 0;
		try{
		String query=TransDischargeLoadQueryUtil.GET_ROTATION_EXIST;
		if(!checkData(bean.getPot2()).isEmpty()){
			
			query=query+" and transhipment_request_detail.pot2='"+bean.getPot2()+"'";
		}
		if(!checkData(bean.getPot3()).isEmpty()){
			
			query=query+" and transhipment_request_detail.pot3='"+bean.getPot3()+"'";
		} 
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { bean.getRotation_number(),bean.getPort_code_dis(),bean.getAgent_voyage_number(),
				bean.getLoad_port(),bean.getMlo(),bean.getDistination_port() });
		for (Map row : rows) {
			count = Integer.parseInt(checkData(String.valueOf(row.get("countdata"))));
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return count;
	}
	
	@Override
	public List<CommonUtilityBean> getDisRotationNo(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_ROTATION_NO, new Object[] { voyage });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId(checkData(String.valueOf(row.get("PORT_SEQUENCE"))));
				bean.setText(checkData(String.valueOf(row.get("rotation"))));
				bean.setRotationNo(checkData(String.valueOf(row.get("ROTATION_NO"))));
				bean.setPortCode(checkData(String.valueOf(row.get("FROM_PORT_ID"))));
				bean.setPortseq(checkData(String.valueOf(row.get("PORT_SEQUENCE"))));
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value.trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public TransSummaryResultBean assignCYfo(TransSummaryResultBean bean) {

		TransSummaryResultBean result = new TransSummaryResultBean();
		TransSummaryBean assignbean = bean.getTransbean();
		List<TransSummaryBean> lassignbean = bean.getTransSummaryBean();
		StringBuffer sb = new StringBuffer();
		try {

			int i = 0;
			String vessel = assignbean.getVessel();
			String voyage = assignbean.getVoyage();
			String ipol = assignbean.getPol();
			String ipod = assignbean.getPod();
			String polseq = "0", podseq = "0";
			String pol = "", pod = "", rotationNo = "";

			if (checkData(assignbean.getPol()).indexOf("-") != -1) {
				String[] polarr = assignbean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}
			if (checkData(assignbean.getPod()).indexOf("-") != -1) {
				String[] podarr = assignbean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}
			List<Map<String, Object>> rotrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_VOYAGE_ROTATION, new Object[] { voyage, Integer.parseInt(polseq) });
			for (Map vrow : rotrows) {
				rotationNo = checkData(String.valueOf(vrow.get("ROTATION_NO")));
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			for (TransSummaryBean list : lassignbean) {
				TransSummaryBean listbean = list;
				String mlo = listbean.getCustomer();
				String mloshort = listbean.getCustomershortname();
				String bookingRequestNo = "";
				String sectorCode = "";
				String transType = "BOOKING";
				String mode = "A";
				if (!checkData(mlo).isEmpty() && !checkData(mloshort).isEmpty()) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { vessel, voyage });
					for (Map vrow : rows) {
						bookingRequestNo = checkData(String.valueOf(vrow.get("BOOK_REQ_ID")));
					}
					if (bookingRequestNo.isEmpty()) {
						bookingRequestNo = generateBookingRequestNo();
						jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_HEADER, new Object[] { bookingRequestNo, vessel, voyage, sectorCode,
								transType, mode, userId });

					}
					String special = "";
					if (listbean.getStackusage().equals("Y")) {
						special = "Stack Usage";
					}
					String shipment = "CY/FO";
					int flag = 1;

					String remarks = listbean.getRemarks();
					Timestamp timeStampDate = new Timestamp(new Date().getTime());
					String bookingDetailId = generateBookingDetailNo(pol,pod);
					Object[] paramDtl = new Object[] { bookingDetailId, bookingRequestNo, listbean.getCustomer(), pol, pod, listbean.getPod(),
							"BA1000", listbean.getSubslot(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(),
							listbean.getD40(), listbean.getD45(), listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(),
							listbean.getRi20(), listbean.getRi40(), listbean.getMh40(), listbean.getDh40(), listbean.getRh40(), listbean.getDi20(),
							listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), 0, 0, listbean.getTotalteus(), listbean.getWeight(), 0,
							remarks, 0, listbean.getImc5120(), listbean.getImc5140(), "VERESK", null, listbean.getPayerid(), shipment, "P", flag,
							listbean.getCustomer(), userId, Integer.parseInt(polseq), Integer.parseInt(podseq), timeStampDate, special, null };
					jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramDtl);

					/*String loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);
					String query = "update BOOKING_REQUEST_DETAIL set APPROVED_BY = '" + userId
							+ "', APPROVED_DATE = now(), STATUS='P' where BOOK_DTL_ID = '" + bookingDetailId + "'";
					int value = jdbcTemplate.update(query);
					int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
							Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.DOUBLE, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] paramsDtl = new Object[] { loadingid, bookingDetailId, voyage, mlo, pol, Integer.parseInt(polseq), pod, podseq, listbean.getPod(),
							listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(), listbean.getD45(),
							listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(),
							listbean.getMh40(), listbean.getDh40(), listbean.getRh40(), listbean.getDi20(), listbean.getDi40(), listbean.getMi20(),
							listbean.getMi40(), 0, 0, listbean.getTotalteus(), listbean.getWeight(), 0, remarks, 0, listbean.getImc5120(),
							listbean.getImc5140(), "VERESK", null, listbean.getPayerid(), shipment, listbean.getCustomer(), "B", null, "BA1000",
							userId, flag, listbean.getSubslot(), special, 'N', null };

					value = jdbcTemplate.update(TransSummaryQueryUtil.SInsertCorrectionLoadingSummary, paramsDtl, typesDtl);
*/
					jdbcTemplate.update(TransDischargeLoadQueryUtil.UPDATE_SUMMARY + " WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "') ",
							new Object[] { voyage, vessel, rotationNo, userId, bookingDetailId, polseq });
					if (listbean.getStackusage().equals("Y")) {
						String stackUsageId = jdbcTemplate.queryForObject(StackUsageQueryUtil.getBillIdAutoIncrement, new Object[] {}, String.class);

						jdbcTemplate.update(
								TransSummaryQueryUtil.GET_STACK_USAGE,
								new Object[] { stackUsageId, listbean.getCustomer(), listbean.getVoyage(), voyage, listbean.getD20(),
										listbean.getD40(), listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(),
										listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(),
										listbean.getRi40(), userId, (listbean.getDi20()+listbean.getMi20()),(listbean.getDi40()+listbean.getMi40()), listbean.getImc5120(), listbean.getImc5140(), listbean.getPol(),
										listbean.getPod(), listbean.getPod() });

						jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET stack_usage_id ='" + stackUsageId + "',MODIFIED_BY='" + userId
								+ "',MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')");

					}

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
					String transhipmentSelect = "1";
					jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, new Object[] { trasnbookdtlId, transDtlId,
							transbookreqid, listbean.getCustomer(), pol, Integer.parseInt(polseq), pod, null, null, null, listbean.getPod(), listbean.getM20(),
							listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(), listbean.getD45(), listbean.getR20(),
							listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), listbean.getMh40(),
							listbean.getDh40(), listbean.getRh40(), listbean.getDi20(), listbean.getDi40(), 0, listbean.getMi20(), listbean.getMi40(),
							// DI45, OOGI20, OOGI40, FLEXI_20, FLEXI_40 have no getter on TransSummaryBean
							0, 0, 0, 0, 0, 0, listbean.getTotalteus(), listbean.getWeight(), 0, remarks, 0, listbean.getImc5120(), listbean.getImc5140(),
							"VERESK", null, listbean.getPayerid(), shipment, "P", listbean.getCustomer(), "1", "1", "I", Integer.parseInt(podseq), "nosplit", userId,
							1, 0, 6, 6, 6, "BA1000", bookingDetailId, special, listbean.getBillingTerms(), transhipmentSelect, null, listbean.getSubslot(),
							null });

					if (i != 0) {
						sb.append("',");
					}
					sb.append(list.getLoadId());

					i++;
					
					
					List<Map<String, Object>> rowdb = getMailTransSummary("T.DIS_LOAD_ID", "'" + list.getLoadId() + "'");
					String loaddat = TransModuleMailFormat.generateTransSummaryForMail(assignbean, rowdb);
					
					String cust = list.getCustomer() + "','" + list.getPod();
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

			}
			result.setCode(sb.toString());
			result.setSuccess(true);
			result.setMessage("Assign voyage successfully");
		} catch (Exception e) {
			result.setSuccess(false);
			result.setMessage("Unable to assign voyage" + e.getMessage());
			e.printStackTrace();
		}
		return result;



	}

	

	public List<Map<String, Object>> getMailTransSummary(String columnname, String bookingdetail) {
		List<TransSummaryBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String wherecond = " AND " + columnname + " in (" + bookingdetail + ")";

			System.out.println(TransSummaryQueryUtil.GET_MAIL_DATA);
			rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_MAIL_DATA + wherecond +" order by tb.book_dtl_id desc ", new Object[] {});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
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
	public TransSummaryResultBean assignFifo(TransSummaryResultBean bean) {
		TransSummaryResultBean result = new TransSummaryResultBean();
		TransSummaryBean assignbean = bean.getTransbean();
		List<TransSummaryBean> lassignbean = bean.getTransSummaryBean();
		StringBuffer sb = new StringBuffer();
		try {

			int i = 0;
			String vessel = assignbean.getVessel();
			String voyage = assignbean.getVoyage();
			String ipol = assignbean.getPol();
			String ipod = assignbean.getPod();
			String polseq = "0", podseq = "0";
			String pol = "", pod = "", rotationNo = "";

			if (checkData(assignbean.getPol()).indexOf("-") != -1) {
				String[] polarr = assignbean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}
			if (checkData(assignbean.getPod()).indexOf("-") != -1) {
				String[] podarr = assignbean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}
			List<Map<String, Object>> rotrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_VOYAGE_ROTATION, new Object[] { voyage, polseq });
			for (Map vrow : rotrows) {
				rotationNo = checkData(String.valueOf(vrow.get("ROTATION_NO")));
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			for (TransSummaryBean list : lassignbean) {
				TransSummaryBean listbean = list;
				String mlo = listbean.getCustomer();
				String mloshort = listbean.getCustomershortname();
				String bookingRequestNo = "";
				String sectorCode = "";
				String transType = "BOOKING";
				String mode = "A";
				if (!checkData(mlo).isEmpty() && !checkData(mloshort).isEmpty()) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { vessel, voyage });
					for (Map vrow : rows) {
						bookingRequestNo = checkData(String.valueOf(vrow.get("BOOK_REQ_ID")));
					}
					if (bookingRequestNo.isEmpty()) {
						bookingRequestNo = generateBookingRequestNo();
						jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_HEADER, new Object[] { bookingRequestNo, vessel, voyage, sectorCode,
								transType, mode, userId });

					}
					String special = "Stack Usage";
					String shipment = "FIFO";
					int flag = 0;
					if (!pod.equals(listbean.getPod())) {
						flag = 1;
					}
					String remarks = listbean.getRemarks();
					Timestamp timeStampDate = new Timestamp(new Date().getTime());
					String bookingDetailId = generateBookingDetailNo(pol,pod);
					Object[] paramDtl = new Object[] { bookingDetailId, bookingRequestNo, listbean.getCustomer(), pol, pod, listbean.getPod(),
							"BA1000", "BA1000", listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(),
							listbean.getD45(), listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(),
							listbean.getRi40(), listbean.getMh40(), listbean.getDh40(), listbean.getRh40(), listbean.getDi20(), listbean.getDi40(),
							listbean.getMi20(), listbean.getMi40(), 0, 0, listbean.getTotalteus(), listbean.getWeight(), 0, remarks, 0,
							listbean.getImc5120(), listbean.getImc5140(), "VERESK", null, null, shipment, "P", flag, listbean.getCustomer(), userId,
							polseq, podseq, timeStampDate, special, null };
					jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL, paramDtl);

					String loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);
					String query = "update BOOKING_REQUEST_DETAIL set APPROVED_BY = '" + userId
							+ "', APPROVED_DATE = now(), STATUS='P' where BOOK_DTL_ID = '" + bookingDetailId + "'";
					int value = jdbcTemplate.update(query);
					int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
							Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.DOUBLE, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] paramsDtl = new Object[] { loadingid, bookingDetailId, voyage, mlo, pol, polseq, pod, podseq, listbean.getPod(),
							listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(), listbean.getD45(),
							listbean.getR20(), listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(),
							listbean.getMh40(), listbean.getDh40(), listbean.getRh40(), listbean.getDi20(), listbean.getDi40(), listbean.getMi20(),
							listbean.getMi40(), 0, 0, listbean.getTotalteus(), listbean.getWeight(), 0, remarks, 0, listbean.getImc5120(),
							listbean.getImc5140(), "VERESK", null, null, shipment, listbean.getCustomer(), "B", null, "BA1000", userId, flag,
							"BA1000", special, 'N', null };

					value = jdbcTemplate.update(TransSummaryQueryUtil.SInsertCorrectionLoadingSummary, paramsDtl, typesDtl);

					jdbcTemplate.update(TransDischargeLoadQueryUtil.UPDATE_SUMMARY + " WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "') ",
							new Object[] { voyage, vessel, rotationNo, userId, bookingDetailId, polseq });

					String stackUsageId = jdbcTemplate.queryForObject(StackUsageQueryUtil.getBillIdAutoIncrement, new Object[] {}, String.class);

					jdbcTemplate.update(TransSummaryQueryUtil.GET_STACK_USAGE,
							new Object[] { stackUsageId, listbean.getCustomer(), listbean.getVoyage(), voyage, listbean.getD20(), listbean.getD40(),
									listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getR20(), listbean.getR40(),
									listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), userId, (listbean.getDi20()+listbean.getMi20()),(listbean.getDi40()+listbean.getMi40()), listbean.getImc5120(), listbean.getImc5140(), 
									listbean.getPol(), listbean.getPod(), listbean.getPod() });

					jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET stack_usage_id ='" + stackUsageId + "',MODIFIED_BY='" + userId
							+ "',MODIFIED_DATE=now() WHERE DIS_LOAD_ID IN ('" + listbean.getLoadId() + "')");

					if (!pod.equals(listbean.getPod())) {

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
						String transhipmentSelect = "1";
						jdbcTemplate.update(
								TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL,
								new Object[] { trasnbookdtlId, transDtlId, transbookreqid, listbean.getCustomer(), pol, polseq, pod, null, null,
										null, listbean.getPod(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(),
										listbean.getD40(), listbean.getD45(), listbean.getR20(), listbean.getR40(), listbean.getOog20(),
										listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), listbean.getMh40(), listbean.getDh40(),
										listbean.getRh40(), listbean.getDi20(), listbean.getDi40(), 0, listbean.getMi20(), listbean.getMi40(), 0, 0,
										// DI45, OOGI20, OOGI40, FLEXI_20, FLEXI_40 have no getter on TransSummaryBean
										0, 0, 0, 0,
										listbean.getTotalteus(), listbean.getWeight(), 0, remarks, 0, listbean.getImc5120(), listbean.getImc5140(),
										"VERESK", null, null, shipment, "P", listbean.getCustomer(), "1", "1", "I", podseq, "nosplit", userId, 1, 0,
										6, 6, 6, "BA1000", bookingDetailId, special, listbean.getBillingTerms(), transhipmentSelect, null, "BA1000",
										null });

					}

					if (i != 0) {
						sb.append("',");
					}
					sb.append(list.getLoadId());

					i++;
					
					List<Map<String, Object>> rowdb = getMailTransSummary("T.DIS_LOAD_ID", "'" + listbean.getLoadId() + "'");
					String loaddat = TransModuleMailFormat.generateTransSummaryForMail(assignbean, rowdb);
					String cust = list.getCustomer();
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

			}
			result.setCode(sb.toString());
			result.setSuccess(true);
			result.setMessage("Assign voyage successfully");
		} catch (Exception e) {
			result.setSuccess(false);
			result.setMessage("Unable to assign voyage" + e.getMessage());
		}
		return result;
	}
	
	
	public String getBookingAgentEmailId(String columnname,String transId) {
		
		String emails = "";
		
		try {
			
	    List<Map<String, Object>> erows = jdbcTemplate.queryForList(TransSummaryQueryUtil.get_booking_agent_mail+ " and "+columnname+" IN ('" + transId + "') ", new Object[] {});
		  for (Map row : erows) {
			  emails = checkData(String.valueOf(row.get("email")));
		  }
		
		  
		} catch (Exception e) {
			e.printStackTrace();
		}
		return emails;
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

	@Override
	public String getAgentEmailId(String findemail) {
		String emails = "appsupport@marsaocean.com";
		try {
			String custemail = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_CUST_EMAIL + "('" + findemail + "') ",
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

	@Override
	public List<TransDischargeLoadDtlBean> getDischargeDataNew(TransDischargeLoadBean ibean) {
		List<TransDischargeLoadDtlBean> list = new ArrayList<>();
		try {
			String vesselname = checkData(ibean.getVessel_name());
			String voyagename = checkData(ibean.getAgent_voyage_number());
			String rotationnumber = checkData(ibean.getRotation_number());
			String containerNo = checkData(ibean.getContainerNo());
			String tvesselname = checkData(ibean.getTvessel_name());
			String tvoyagename = checkData(ibean.getTagent_voyage_number());
			
			String origin_port = checkData(ibean.getOrigin_port());
			String distination_port = checkData(ibean.getDistination_port());

			String query = "";

			if (!checkData(vesselname).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER like '" + vesselname + "%'";
			}
			if (!checkData(voyagename).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER='" + voyagename + "'";
			}
			
			if (!checkData(tvesselname).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER like '" + tvesselname + "%'";
			}
			if (!checkData(tvoyagename).equals("")) {
				query += "  and AGENT_VOYAGE_NUMBER='" + tvoyagename + "'";
			}

			if (!checkData(rotationnumber).equals("")) {
				query += "  and (trim(BOTH ' ' FROM trim(rotation_number))='" + rotationnumber + "'  or VOYPORT.rotation_no='" + rotationnumber + "' "
						+ " or load_rotation='"+rotationnumber+"')";
			}
			if (!checkData(containerNo).equals("")) {
				query += "  and CONTAINER_NO||CHECK_DIGIT like '%" + containerNo + "%'";
			}if (!checkData(distination_port).equals("")) {
				query += "  and distination_port like '" + distination_port + "'";
			}if (!checkData(origin_port).equals("")) {
				query += "  and origin_port like '%" + origin_port + "%'";
			}

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(TransDischargeLoadQueryUtil.GET_DATA_NEW + query);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(userDetails.getUserId().equalsIgnoreCase("CST001")) {
			list = jdbcTemplate.query(TransDischargeLoadQueryUtil.GET_DATA_NEW + query, new BeanPropertyRowMapper<>(
					TransDischargeLoadDtlBean.class));
			}
			else {
				list = jdbcTemplate.query(TransDischargeLoadQueryUtil.GET_DATA_NEW_BY_CUSTOMER + query, new BeanPropertyRowMapper<>(
						TransDischargeLoadDtlBean.class));
			}
		} catch (Exception e) {

		}
		return list;

	}

	@Override
	public TransDischargeUploadAlertBean TSuploadFileNew(TransDischargeLoadBean bean, ArrayList detailList, String userId) {
		String alert = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		TransDischargeUploadAlertBean transDischAlert = new TransDischargeUploadAlertBean();
		try {

			List<String> transDisID = new ArrayList<>();
			for (int i = 0; i < detailList.size(); i++) {
				String dtlid = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.GET_SEQ, String.class);

				TransDischargeLoadDtlBean slotdtl = (TransDischargeLoadDtlBean) detailList.get(i);
				
				int id = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.CUSTOMER_CHECK_CONTAINERS,new Object[]{checkData(slotdtl.getContainer_no()),checkData(slotdtl.getVessel_name()), checkData(slotdtl.getAgent_voyage_number()),getDoubleValue(checkData(slotdtl.getCheck_digit())),checkData(slotdtl.getOrigin_port()),checkData(slotdtl.getShipment_term()),checkData(slotdtl.getLine_code())	},
						Integer.class);
				if(checkData(slotdtl.getShipment_term()).equals("STACKUSAGE")){
					 id = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.CUSTOMER_CHECK_CONTAINERS_STACK_USAGE,new Object[]{checkData(slotdtl.getContainer_no()),checkData(slotdtl.getRotation_number()),checkData(slotdtl.getLine_code())	},
								Integer.class);
				}
			
				System.out.println(checkData(slotdtl.getLoad_rotation()));
				if(id==0){
				jdbcTemplate.update(
						TransDischargeLoadQueryUtil.INSERT_DTL_NEW,
						new Object[] { checkData(dtlid), checkData(slotdtl.getShipment_term()), checkData(slotdtl.getStack_usage()),
								checkData(slotdtl.getMlo()), checkData(slotdtl.getContainer_no()),
								getDoubleValue(checkData(slotdtl.getCheck_digit())), getDoubleValue(checkData(slotdtl.getIso_code())),
								checkData(slotdtl.getDesignation()), getDoubleValue(checkData(slotdtl.getStowage())), getDoubleSplitValue(checkData(slotdtl.getSeal_no())),
								checkData(slotdtl.getCont_code()), checkData(slotdtl.getOrigin_port()), checkData(slotdtl.getLoad_port()),
								checkData(slotdtl.getPot1()), checkData(slotdtl.getPot2()), checkData(slotdtl.getPot3()),
								checkData(slotdtl.getDistination_port()), checkData(slotdtl.getConsignee()), checkData(slotdtl.getTotal_weight()),
								checkData(slotdtl.getImco()),
								checkData(slotdtl.getUnno()), checkData(slotdtl.getImco_code_2()), checkData(slotdtl.getUnno_2()),
								checkData(slotdtl.getImco_code_3()), checkData(slotdtl.getUnno_3()), 
								checkData(slotdtl.getImco_code_4()), checkData(slotdtl.getUnno_4()),
								checkData(slotdtl.getImco_code_5()), checkData(slotdtl.getUnno_5()),
								checkData(slotdtl.getImco_code_6()), checkData(slotdtl.getUnno_6()), checkData(slotdtl.getReefer_set_temp()),
								checkData(slotdtl.getUnit_of_temp()), checkData(slotdtl.getOut_of_guage_ind()), checkData(slotdtl.getOver_height()),
								checkData(slotdtl.getOver_width_left()), checkData(slotdtl.getOver_width_right()),
								checkData(slotdtl.getOver_length_front()), checkData(slotdtl.getOver_length_back()),
								checkData(slotdtl.getBill_of_loading()), checkData(slotdtl.getShipper_name()),
								checkData(slotdtl.getShipper_adddress()), checkData(slotdtl.getConsignee_name()),
								checkData(slotdtl.getConsignee_address()), checkData(slotdtl.getNorify_name()),
								checkData(slotdtl.getNotify_address()), checkData(slotdtl.getMasrks_numer()), checkData(slotdtl.getCommodity_desc()),
								checkData(slotdtl.getTare_weight()), checkData(slotdtl.getSize_type()), checkData(slotdtl.getCargo_consign_weiht()),
								userId, checkData(slotdtl.getLine_code()), checkData(slotdtl.getVoyage_agent_code()),
								checkData(slotdtl.getVessel_name()), checkData(slotdtl.getAgent_voyage_number()),
								checkData(slotdtl.getPort_code_dis()), checkData(slotdtl.getExp_arrive_date()),
								checkData(slotdtl.getRotation_number()), checkData(slotdtl.getMess_type()), checkData(slotdtl.getNo_of_instalment()),
								checkData(bean.getFilename()), checkData(bean.getFilepath()), checkData(slotdtl.getLoad_vessel()),
								checkData(slotdtl.getLoad_rotation()), checkData(slotdtl.getRemarks()), checkData(slotdtl.getLoad_vessel()),
								checkData(slotdtl.getLoad_vessel()), checkData(slotdtl.getLoad_rotation()), checkData(slotdtl.getPayer_id()),
								checkData(slotdtl.getSub_slot()),checkData(slotdtl.getTs_thc_payer()),checkData(slotdtl.getMrn_No()),
								checkData(slotdtl.getAcknowledge()),checkData(slotdtl.getStackusgtype()).toUpperCase(),
								
								checkData(slotdtl.getOrigin_port_iso()), checkData(slotdtl.getLoad_port_iso()),
								checkData(slotdtl.getPot1_iso()), checkData(slotdtl.getPot2_iso()), checkData(slotdtl.getPot3_iso()),
								checkData(slotdtl.getDestination_port_iso()),checkData(slotdtl.getAgent_name())
								,checkData(slotdtl.getContact()),checkData(slotdtl.getAgent_email()), checkData(slotdtl.getBookingAgent())
								
							
								

						});
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				transDisID.add(dtlid);
				transDischAlert.setTransDisID(transDisID);
				
				int[] types = new int[] { Types.VARCHAR };
				Object[] params = new Object[] { userDetails.getCompanyCode() };
				Map row = jdbcTemplate.queryForMap(CompanyDetailsQueryUtil.sEditCompanyDetails, params, types);
				
				TransModuleMailFormat.sendMailByFpodTransDischarge("appsupport@marsaocean.com", slotdtl.getPot3(),slotdtl,row.get("companyname").toString());
				//UserLog userLog = userlogDao.userLogForInsert(slotdtl, dtlid, userId);
				//auditLogDao.auditLogForInsert(slotdtl, userLog, null);
				}else{
					alert =alert +"<li>"+checkData(slotdtl.getContainer_no()) +" Container already uploaded</li>";
				}

			}
			 if(alert.isEmpty()){
				alert = "File uploaded successfully";	
			}
			 transDischAlert.setAlert(alert);
		} catch (Exception e) {
			e.printStackTrace();
			alert = "unable to save upload file" + e.getMessage();
		}
		return transDischAlert;
	}

	@Override
	public int checkTblexistsWithQty(TransDischargeLoadDtlBean bean) {
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int count = 0;
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_COUNT_TRANS_WTH_CNT_LOADING, new Object[] { bean.getOrigin_port(),bean.getAgent_voyage_number(),
					bean.getMlo(),bean.getLoad_port(),bean.getPot1(),bean.getDistination_port(),bean.getSub_slot(),bean.getM20(),
					bean.getM40(),bean.getM45(),bean.getD20(),bean.getD40(),bean.getD45(),bean.getOog20Tdl(),bean.getOog40Tdl() });
			for (Map row : rows) {
				count = Integer.parseInt(checkData(String.valueOf(row.get("countdata"))));
			}
			if(count==0){
				 rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_COUNT_TRANS_WTH_CNT, new Object[] { bean.getOrigin_port(),bean.getAgent_voyage_number(),
						bean.getMlo(),bean.getLoad_port(),bean.getPot1(),bean.getDistination_port(),bean.getVessel_name(),bean.getVessel_name(),bean.getSub_slot(),bean.getM20(),
						bean.getM40(),bean.getM45(),bean.getD20(),bean.getD40(),bean.getD45(),bean.getOog20Tdl(),bean.getOog40Tdl() });
				for (Map row : rows) {
					count = Integer.parseInt(checkData(String.valueOf(row.get("countdata"))));
				}
			}
		}catch(Exception e){
			e.printStackTrace();
			count=0;
		}
		return count;
	
	}
	
	@Override
	public int checkTblexistsWithQtyBundle(TransDischargeLoadDtlBean bean) {
		
		int count = 0;
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_COUNT_TRANS_WTH_CNT_LOADING_BUNDLE, new Object[] { bean.getContainer_no(), bean.getOrigin_port(),bean.getAgent_voyage_number(),
					bean.getMlo(),bean.getLoad_port(),bean.getPot1(),bean.getDistination_port(),bean.getSub_slot() });
			for (Map row : rows) {
				count = Integer.parseInt(checkData(String.valueOf(row.get("countdata"))));
			}
		}catch(Exception e){
			e.printStackTrace();
			count=0;
		}
		return count;
	
	}
	
	//Container Movement
			@Override
		public TransDischargeLoadResultBean insertContainerMoves(List list, String filename, String filepath) {
	 			TransDischargeLoadResultBean rsltbean = new TransDischargeLoadResultBean();
			// boolean isSuccess=false;
				List finalReturn=new ArrayList();
				List successMove=new ArrayList();
				List failMove=new ArrayList();
			String larr1 = "";
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//				for (int i = 0; i < list.size(); i++) {
//					String[] larr = (String[]) list.get(i);
	//
//					if ("LOAD".equalsIgnoreCase(larr[4]) || "DISCH".equalsIgnoreCase(larr[4])) {
//						int id = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.CHECK_CONTAINERS_CONTAINER_MOVES, new Object[] { larr[0], larr[9] }, Integer.class);
//						if (id != 0) {
//							larr1 = larr1 + " , " + larr[0] + " Container already uploaded";
//						}
//					} else {
//						larr1 = "Activity type should be LOAD or DISCH. Please check the format";
//					}
//				}
				if (larr1 != null && larr1.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						String[] larr = (String[]) list.get(i);
						if (!"".equals(larr[4])) {
						//if ("LOAD".equalsIgnoreCase(larr[4]) || "DISCH".equalsIgnoreCase(larr[4])) {
							int id = jdbcTemplate.queryForObject(TransDischargeLoadQueryUtil.CHECK_CONTAINERS_CONTAINER_MOVES, new Object[] { larr[0], larr[9], larr[2] }, Integer.class);
							if (id == 0) {
								jdbcTemplate.update(TransDischargeLoadQueryUtil.INSERT_CONTAINER_MOVE, new Object[] { larr[0], larr[1], larr[2], larr[3], larr[4], larr[5], larr[6],
										larr[7], larr[8], larr[9], larr[10], larr[11], larr[12], larr[14], larr[15], larr[16], larr[19], larr[20], larr[21], larr[22], larr[23],
										larr[24], filename, filepath, userDetails.getUserId() });
								successMove.add(larr);
							} else {
								if (larr1 != ""){
									larr1 = larr1 + " , " + larr[0] + " Container already uploaded";
//									larr1 = "Container already uploaded";
								}else{
									larr1 = larr[0] + " Container already uploaded";
//									larr1 = "Container already uploaded";
								}
								ArrayList lst=new ArrayList();
								lst.add("Container already uploaded");
								lst.add(larr[0]);
								lst.add(larr[9]);
								lst.add(larr[4]);
								failMove.add(lst);
							}
						} else {
							larr1 = "Activity type is Wrong";
							ArrayList lst=new ArrayList();
							lst.add("Container already uploaded");
							lst.add(larr[0]);
							lst.add(larr[9]);
							lst.add(larr[4]);
							lst.add(larr1);		
							failMove.add(lst);
						}
					}
				} else {
					larr1 = "File Cannot Be Uploaded ! \n" + larr1;
					System.out.println(larr1);
					
				}

				finalReturn.add(successMove);//0 for inserting 
				finalReturn.add(failMove);//1 for failed 

			} catch (Exception e) {
				e.printStackTrace();
				larr1 = "Unable to save upload file";
			}
			rsltbean.setExcelExport(finalReturn);
				return rsltbean;

		}
			
			@Override
			public List<ContainerMovesBean> getContainerMoves(ContainerMovesBean bean) {
				String wherecondi="";
				if(!checkData(bean.getRotation()).isEmpty()) {
					wherecondi=wherecondi+" and rotation='"+bean.getRotation()+"'";
				}
				/*if(!checkData(bean.getActivity_type()).isEmpty()) {
					wherecondi=wherecondi+" and activity_type='"+bean.getActivity_type()+"'";
				}*/
				
				if(!checkData(bean.getLine()).isEmpty()) {
					wherecondi=wherecondi+" and line='"+bean.getLine()+"'";
				}
				
				if(!checkData(bean.getDischdt()).isEmpty()) {
					wherecondi=wherecondi+" and dischdt>=to_date('"+bean.getDischdt()+"','dd/mm/yyyy')";
				}
				
				if(!checkData(bean.getLoadt_dt()).isEmpty()) {
					wherecondi=wherecondi+" and loadt_dt<=to_date('"+bean.getLoadt_dt()+"','dd/mm/yyyy')";
				}
				if(!checkData(bean.getContainer_no()).isEmpty()) {
					wherecondi=wherecondi+" and container_no='"+bean.getContainer_no()+"'";
				}
				
				if(!checkData(bean.getFpod()).isEmpty()) {
					wherecondi=wherecondi+" and fpod='"+bean.getFpod()+"'";
				}
				if(!checkData(bean.getShipment_term()).isEmpty()) {
					wherecondi=wherecondi+" and shipment_term='"+bean.getShipment_term()+"'";
				}
				if(checkData(wherecondi).isEmpty()) {
					wherecondi=wherecondi+ " order by container_no,createdDt desc limit 500 ";
				}else{
					wherecondi=wherecondi+ " order by createdDt,container_no desc";
				}
//				System.out.print(TransDischargeLoadQueryUtil.GET_CONTAINER_MOVE + wherecondi);
			List<ContainerMovesBean> list = jdbcTemplate.query(TransDischargeLoadQueryUtil.GET_CONTAINER_MOVE + wherecondi, new BeanPropertyRowMapper<>(
					ContainerMovesBean.class));
			
			return list;
			}
		

			@Override
			public void checkTGXLine(ArrayList detailList, String userId) {
				boolean condition = false;
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				String emailName = "";
				String emailId = "";
				emailName = jdbcTemplate.queryForObject("select emp_name from employee_master where emp_id='"+userId+"'", String.class);
				emailId = jdbcTemplate.queryForObject("select email_id from employee_master where emp_id='"+userId+"'", String.class);
				String date = jdbcTemplate.queryForObject("select to_char(current_date,'dd-mm-yy') ", String.class);
				StringBuffer st = new StringBuffer();
				st.append("<html><body>");
				st.append(
						"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='center' ><FONT face=Verdana size=2 color='RED'><b>"
								+ "The following containers are uploaded with 'TGX' stack and OOG & IMCO category.</b></FONT></td></tr></TABLE><br> ");

				st.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: skyblue;'>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LINE CODE</b></font></TD>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>SHIPMENT TERM</b></font></TD>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>OOG</b></font></TD>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>IMCO</b></font></TD>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>CONTAINER NO</b></font></TD>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DISCHARGE ROTATION</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ORIGIN PORT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOAD PORT</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DESTINATION PORT</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DESTINATION</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT1</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT2</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT3</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED BY</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
								+ "</TR>");
				final Email email = new Email();	
				try {
					for (int i = 0; i < detailList.size(); i++) {
						TransDischargeLoadDtlBean slotdtl = (TransDischargeLoadDtlBean) detailList.get(i);
						if (slotdtl.getLine_code() != null && !slotdtl.getLine_code().isEmpty() && slotdtl.getLine_code().equalsIgnoreCase("TGX")) {
							if ((slotdtl.getOut_of_guage_ind() != null && !slotdtl.getOut_of_guage_ind().isEmpty() && (slotdtl.getOut_of_guage_ind().equalsIgnoreCase("Y") 
									|| slotdtl.getOut_of_guage_ind().equalsIgnoreCase("YES"))) || ((slotdtl.getImco() != null && !slotdtl.getImco().isEmpty()) 
											|| (slotdtl.getImco_code_2() != null && !slotdtl.getImco_code_2().isEmpty()) 
											|| (slotdtl.getImco_code_3() != null && !slotdtl.getImco_code_3().isEmpty()) 
											|| (slotdtl.getImco_code_4() != null && !slotdtl.getImco_code_4().isEmpty()) 
											|| (slotdtl.getImco_code_5() != null && !slotdtl.getImco_code_5().isEmpty())  
											|| (slotdtl.getImco_code_6() != null && !slotdtl.getImco_code_6().isEmpty())) || (slotdtl.getDesignation().equalsIgnoreCase("MT") || slotdtl.getDesignation().equalsIgnoreCase("MTY"))) {
								if ("KWSWK".equals(slotdtl.getOrigin_port()) || "SADMM".equals(slotdtl.getOrigin_port()) || "BHBAH".equals(slotdtl.getOrigin_port())
								 || "ADANI".equals(slotdtl.getOrigin_port()) || "IMICT".equals(slotdtl.getOrigin_port())  || "IJNPT".equals(slotdtl.getOrigin_port())
								 || "GTI".equals(slotdtl.getOrigin_port())   || "NSIGT".equals(slotdtl.getOrigin_port()) || "NSICT".equals(slotdtl.getOrigin_port())
								 || "BMCT".equals(slotdtl.getOrigin_port())  || "ICT".equals(slotdtl.getOrigin_port())   || "UQR".equals(slotdtl.getOrigin_port())
								 || "BMT".equals(slotdtl.getOrigin_port())   || "IQBGT".equals(slotdtl.getOrigin_port()) || "IQSJ".equals(slotdtl.getOrigin_port())
								 || "INHZA".equals(slotdtl.getOrigin_port())) {
									String imcoValue = "";
									if (slotdtl.getImco() != null && !slotdtl.getImco().isEmpty()) {
										imcoValue = slotdtl.getImco();
									} else if (slotdtl.getImco_code_2() != null && !slotdtl.getImco_code_2().isEmpty()) {
										imcoValue = slotdtl.getImco_code_2();
									} else if (slotdtl.getImco_code_3() != null && !slotdtl.getImco_code_3().isEmpty()) {
										imcoValue = slotdtl.getImco_code_3();
									} else if (slotdtl.getImco_code_4() != null && !slotdtl.getImco_code_4().isEmpty()) {
										imcoValue = slotdtl.getImco_code_4();
									} else if (slotdtl.getImco_code_5() != null && !slotdtl.getImco_code_5().isEmpty()) {
										imcoValue = slotdtl.getImco_code_5();
									}    else {
										imcoValue = slotdtl.getImco_code_6();
									}
									st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" 
												+ slotdtl.getLine_code()
											+ "	</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getShipment_term()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ checkData(slotdtl.getOut_of_guage_ind())
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ checkData(imcoValue)
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getContainer_no()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getRotation_number()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getOrigin_port()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getLoad_port()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getDistination_port()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" 
												+ slotdtl.getDesignation()
											 + "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getPot1()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getPot2()
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ slotdtl.getPot3() 
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ userId +" - "+ emailName 
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
												+ date
											+"	</font></TD><TR>");
									condition = true;
								}
							}
						}
					}
					st.append("</table></body></html>");					

					email.setSubject("TDL upload_TGX with OOG/IMCO Report_"+date+"_"+userId+"_"+emailName);
					String from = "appsupport@marsaocean.com";
					 String toIds ="appsupport@marsaocean.com";
					String bccIds ="support@paragondynamics.in";
					String ccIds ="support@paragondynamics.in";
					 toIds = emailId +","+ toIds;
					String[] to = null;
					String[] ccId = null;
					String[] bccId = null;
					try {
						to = separtormailIds(toIds);
						ccId = separtormailIds(ccIds);
						bccId = separtormailIds(bccIds);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);
					email.setCcEmailAddress(ccId);
					email.setBccEmailAddress(bccId);
					email.setBodyHtml(st.toString());
					try {
						if (condition) {
						new Thread(new Runnable() {
							 @Override
							public void run() {
				           	try {
									MailUtility.sendMail(email, "");
				           		}catch(Exception e){
									e.printStackTrace();
								}
				        		
				            }
						}).start();
						}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
	

			public static String[] separtormailIds(String toAdd) throws Exception {

				String[] str = toAdd.split(",");
				return str;
			}
			
			@Override
			public int checkficycntrinfls(TransDischargeLoadDtlBean  bean) {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				int count = 0;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_COUNT_FICY_CNTR_IN_FLS, new Object[] { bean.getContainer_no() + bean.getCheck_digit(),bean.getOrigin_port(),bean.getPort_code_dis(), bean.getMlo(),bean.getAgent_voyage_number() });
				for (Map row : rows) {
					count = Integer.parseInt(checkData(String.valueOf(row.get("count"))));
				}
				return count;
			}
			
			
			@Override
			public List<TransDischargeLoadDtlBean> getContainer(TransDischargeLoadBean ibean) {
				List<TransDischargeLoadDtlBean> list = new ArrayList<>();
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				try {
					
					//String stack = checkData(ibean.getStack());
					String vesselname = checkData(ibean.getVessel());
					String voyagename = checkData(ibean.getVoyage());
					//String rotationnumber = checkData(ibean.getRotation_number());
					String containerNo = checkData(ibean.getContainerNo());
					//String tvesselname = checkData(ibean.getTvessel_name());
					//String tvoyagename = checkData(ibean.getTagent_voyage_number());
					
					String origin_port = checkData(ibean.getPol());
					//String distination_port = checkData(ibean.getDistination_port());
					//String linecode = checkData(ibean.getLine_code());

					String query = "";

					/*if (!checkData(stack).equals("")) {
						query += "  and line_code = '" + stack + "'";
					}*/
					
					if (!checkData(vesselname).equals("")) {
						query += "  and VESSEL like '" + vesselname + "%'";
					}
					if (!checkData(voyagename).equals("")) {
						query += "  and VOYAGE='" + voyagename + "'";
					}
					
					if (!checkData(containerNo).equals("")) {
						query += "  and CONTAINER_NO||CHECK_DIGIT like '%" + containerNo + "%'";
					}
					if (!checkData(origin_port).equals("")) {
						query += "  and origin_port like '%" + origin_port + "%'";
					}
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					System.out.println(TransDischargeLoadQueryUtil.FIND_CONTAINER + query);
					list = jdbcTemplate.query(TransDischargeLoadQueryUtil.FIND_CONTAINER , new Object[] { containerNo, voyagename,origin_port },
							new BeanPropertyRowMapper<>(
							TransDischargeLoadDtlBean.class));
					} catch (Exception e) {

				}
				return list;

			}
			
			
			public String checkNullValue(String value) {
				try {
					value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
				} catch (Exception e) {
					e.printStackTrace();
					return "";
				}

				return value;
			}
			
			@Override
			public List<SelectivityBean> getSurcharges() {
				List<SelectivityBean> SelectivityBean = new ArrayList<>();
				try {
					SelectivityBean = jdbcTemplate.query(TransDischargeLoadQueryUtil.getSurcharge, new BeanPropertyRowMapper<>(SelectivityBean.class));

				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error in getTransQuotList", e);
				}
				return SelectivityBean;
			}
			
			@Override
			public List<SelectivityBean> getshipmentTermlist() {
				List<SelectivityBean> SelectivityBean = new ArrayList<>();
				try {
					SelectivityBean = jdbcTemplate.query(TransDischargeLoadQueryUtil.getShipmentTerm, new BeanPropertyRowMapper<>(SelectivityBean.class));

				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error in getTransQuotList", e);
				}
				return SelectivityBean;
			}
			
			@Override
			public List<SelectivityBean> getFpodList() {
				List<SelectivityBean> SelectivityBean = new ArrayList<>();
				try {
					SelectivityBean = jdbcTemplate.query(TransDischargeLoadQueryUtil.cntMvFpod, new BeanPropertyRowMapper<>(SelectivityBean.class));

				} catch (Exception e) {
					e.printStackTrace();
					//LOGGER.error("Error in getTransQuotList", e);
				}
				return SelectivityBean;
			}
}
