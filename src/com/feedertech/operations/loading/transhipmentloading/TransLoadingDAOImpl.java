package com.feedertech.operations.loading.transhipmentloading;

import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.slotMessage.SlotMessageQueryUtil;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadQueryUtil;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.operations.loading.transSummary.TransSummaryBean;
import com.feedertech.operations.loading.transSummary.TransSummaryDAO;
import com.feedertech.operations.loading.transSummary.TransSummaryQueryUtil;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingDAO;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingQueryUtil;

@Repository
public class TransLoadingDAOImpl implements TransLoadingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransLoadingDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	TranshipmentBookingDAO transbookingDao;
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	TransSummaryDAO objTransSummaryDAO;

	@Autowired
	UserLogDAO userlogDao;
	@Override
	public List<TransLoadingBean> getPopUpValues() {

		List<TransLoadingBean> list = new ArrayList<>();
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_POPUP_DATA);
			for (Map row : rows) {
				TransLoadingBean objtransbean = new TransLoadingBean();
				objtransbean.setPol(checkStringData(String.valueOf(row.get("pol"))));
				objtransbean.setPod(checkStringData(String.valueOf(row.get("pod"))));
				objtransbean.setFpod(checkStringData(String.valueOf(row.get("fpod"))));
				list.add(objtransbean);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public String checkStringData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public String checkIntegerData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "0" : value;
		} catch (Exception e) {

			return "0";
		}

		return value;
	}

	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "0.0" : value;
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}

	@Override
	public TransLoadingResultBean getRequestData(String pol, String pod, String exvoyage) {
		TransLoadingResultBean result = new TransLoadingResultBean();
		List<TransLoadingBean> list = new ArrayList<>();
		String alertMsg = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String query = "";
			Object[] param;

			query = TransLoadingQueryUtil.GET_REQUEST_HANDSON_DATA;

			param = new Object[] { pol, pod };// , exvoyage

			List<Map<String, Object>> drows = jdbcTemplate.queryForList(query, param);

			for (Map drow : drows) {
				TransLoadingBean bean = new TransLoadingBean();

				bean.setSelect(false);

				bean.setTransDetailId(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))));

				bean.setBookingRequestId(checkStringData(String.valueOf(drow.get("BOOK_REQ_ID"))));
				bean.setBookingDetailId(checkStringData(String.valueOf(drow.get("BOOK_DTL_ID"))));

				bean.setExvoyageNo(checkStringData(String.valueOf(drow.get("EX_voyage"))));
				bean.setMlo(checkStringData(String.valueOf(drow.get("mlo"))));
				bean.setMloshort(checkStringData(String.valueOf(drow.get("mlo_short_name"))));
				bean.setPol(checkStringData(String.valueOf(drow.get("POL"))));
				bean.setPot1(checkStringData(String.valueOf(drow.get("POT1"))));
				bean.setPot2(checkStringData(String.valueOf(drow.get("POT2"))));
				bean.setPot3(checkStringData(String.valueOf(drow.get("POT3"))));
				bean.setPot4(checkStringData(String.valueOf(drow.get("POT4"))));
				bean.setFpod(checkStringData(String.valueOf(drow.get("FPOD"))));

				bean.setM20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M20")))));
				bean.setM40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M40")))));
				bean.setM45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M45")))));
				bean.setD20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D20")))));
				bean.setD40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D40")))));
				bean.setD45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D45")))));
				bean.setR20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R20")))));
				bean.setR40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R40")))));
				bean.setOog20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog20")))));
				bean.setOog40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog40")))));
				bean.setRi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri20")))));
				bean.setRi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri40")))));
				bean.setMh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mh40")))));
				bean.setDh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Dh40")))));
				bean.setRh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Rh40")))));
				bean.setDi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di20")))));
				bean.setDi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di40")))));
				bean.setMi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi20")))));
				bean.setMi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi40")))));
				bean.setFlexi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLEXI20")))));
				bean.setFlexi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLEXI20")))));
				bean.setIm5120(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("IM5120")))));
				bean.setIm5140(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("IM5140")))));
				bean.setSpecialrate(checkStringData(String.valueOf(drow.get("SPECIAL"))));

				bean.setWeight(Double.valueOf(checkDoubleData(String.valueOf(drow.get("weight")))));
				bean.setOogsl(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("oog_slot_loss")))));
				bean.setRemarks(checkStringData(String.valueOf(drow.get("remarks"))));
				int totalteus = 1 * (bean.getM20() + bean.getD20() + bean.getR20() + bean.getOog20() + bean.getRi20() + bean.getOogsl() + bean.getFlexi20() + bean.getIm5120()) + 2
						* (bean.getM40() + bean.getM45() + bean.getD40() + bean.getD45() + bean.getR40() + bean.getOog40() + bean.getRi40() + bean.getFlexi40() + bean.getIm5140());
				bean.setTotalTues(totalteus);

				bean.setReason("");

				bean.setStack(checkStringData(String.valueOf(drow.get("STACK"))));
				bean.setImCharge(checkStringData(String.valueOf(drow.get("IMCHARGE"))));
				bean.setInvoiceTo(checkStringData(String.valueOf(drow.get("INVOICE_TO"))));
				bean.setShipment(checkStringData(String.valueOf(drow.get("SHIPMENT"))));
				bean.setFlag01(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG01")))));
				bean.setFlag12(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG12")))));
				bean.setFlag23(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG23")))));
				bean.setFlag34(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG34")))));
				bean.setFlag4f(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG4F")))));
				bean.setSlot(checkStringData(String.valueOf(drow.get("slotcode"))));
				bean.setSubslot(checkStringData(String.valueOf(drow.get("subslot"))));

				String flsquery = "";
				if (checkIntegerData(String.valueOf(drow.get("FLAG12"))).equals("0")) {
					flsquery = TransLoadingQueryUtil.GET_TRANSH_APPROVE;
				} else {
					flsquery = TransLoadingQueryUtil.GET_LOADING_TRANS_APPROVE;
				}

//				System.out.println(flsquery + "-----" + checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))));
				List<Map<String, Object>> flscontainer = jdbcTemplate.queryForList(flsquery, new Object[] { checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))) });
				int count = 0;
				for (Map dconrow : flscontainer) {
					count = Integer.parseInt(String.valueOf(dconrow.get("countdta")));
				}
				alertMsg = "FLS Not approved for previous loading";
				if (count > 0) {
					list.add(bean);

				}

			}

			result.setTranshipmentLoading(list);
			if (list.size() > 0) {

				result.setMessage("");
				result.setSuccess(true);
			} else {
				result.setMessage(alertMsg);
				result.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}
 @Override
	public TransLoadingResultBean getSplitingData(String pol, String pod, String fpod, String exvoyage) {

		TransLoadingResultBean result = new TransLoadingResultBean();
		List<TransLoadingBean> list = new ArrayList<>();
		String alertMsg = "Data not available for port  " + pol + " " + pod;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String wherecondition = "";
			if (!checkStringData(pol).isEmpty()) {

				wherecondition = wherecondition + " and  pol in ('" + pol + "')";

			}

			if (!checkStringData(pod).isEmpty()) {

				wherecondition = wherecondition + " and  pod='" + pod + "'";

			}

			if (!checkStringData(fpod).isEmpty()) {

				wherecondition = wherecondition + " and  fpod='" + fpod + "'";

			}
			if (!checkStringData(exvoyage).isEmpty()) {

				wherecondition = wherecondition + " and  coalesce(fetch_trans_exvoyage_bytdl(transhipment_dtl_id,'" + exvoyage + "'),voyage_no)='" + exvoyage + "'";
				wherecondition = wherecondition + " and  slot='BA1000'";

			}else if(checkStringData(pol).contains("AEJE1") || checkStringData(pol).contains("AEJE2") || checkStringData(pol).contains("AEJE3")|| checkStringData(pol).contains("AEJE4") ){
				wherecondition = wherecondition + " and  slot<>'BA1000'  and sub_slot<>'BA1000'";
			}else{
				wherecondition = wherecondition + " and  slot='BA1000'";
			}
			
//System.out.println("TransLoadingQueryUtil.GET_POPUP_DATA_WHERE + wherecondition "+TransLoadingQueryUtil.GET_POPUP_DATA_WHERE + wherecondition );
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_POPUP_DATA_WHERE + wherecondition );

			for (Map row : rows) {
				String trandetId = String.valueOf(row.get("TRANSHIPMENT_DTL_ID"));
				String curflag = String.valueOf(row.get("curflag"));
 
				Object[] param;

				List<Map<String, Object>> drows = new ArrayList<> ();
				List<Map<String, Object>> findflag = jdbcTemplate.queryForList(TransLoadingQueryUtil.CHECK_LEG_DATA, new Object[] {trandetId});
				int currentflag=1;
				int currentexist=0;
				for (Map frow : findflag) {
					currentexist = Integer.parseInt(String.valueOf(frow.get("countdata")));
					currentflag = Integer.parseInt(String.valueOf(frow.get("flag")));
				}
				
				int sameisocode = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_FIND_ISO,new Object[]{pol,pod}, Integer.class);
				
//				String exvoyageNo = getExvoyage(trandetId);
				String exvoyageNo = exvoyage;
				
				if(sameisocode>0){
					if(currentflag==1){
						currentflag=2;
					}
					param = new Object[] { trandetId,trandetId ,trandetId, currentflag,trandetId, currentflag };
					drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_HANDSON_DATA, param);
					if(drows.size()==0){
						param = new Object[] {trandetId,trandetId};
						drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_TRANSHIPMENT_DATA, param);
					}
					
					
				}else{
					if(!checkStringData(exvoyageNo).isEmpty() && checkStringData(exvoyageNo).equals("ITT")){
						param = new Object[] { trandetId,trandetId, trandetId, currentflag,trandetId, currentflag };
						drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_HANDSON_DATA, param);
						if(drows.size()==0){
							param = new Object[] {trandetId,trandetId};
							drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_TRANSHIPMENT_DATA, param);
						}
					}else{
						
						param = new Object[] { trandetId,trandetId, trandetId, currentflag,trandetId, currentflag };
						drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_HANDSON_DATA, param);
						if(drows.size()==0){
							param = new Object[] {trandetId,trandetId, trandetId, currentflag,exvoyage,trandetId, currentflag,exvoyage };
							drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_HANDSON_DATA_NEWSPLIT, param);
							currentflag=currentflag+1;							
							if(drows.size()==0){
								param = new Object[] {trandetId,trandetId};
								drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_TRANSHIPMENT_DATA, param);
							}
						}
					}
				}
				
				 
					for (Map drow : drows) {

						TransLoadingBean bean = new TransLoadingBean();
						bean.setTranshipvoyage(checkStringData(String.valueOf(drow.get("transhipvoyage"))));
						bean.setCombineFlag(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_FLAG_COMBO"))));
						bean.setSelect(false);

						bean.setTransDetailId(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))));
						bean.setTranshipmentType(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_TYPE"))));

						bean.setBookingRequestId(checkStringData(String.valueOf(drow.get("BOOK_REQ_ID"))));
						bean.setBookReqDt(checkStringData(String.valueOf(drow.get("BOOK_REQ_DT"))));

						bean.setVoyageNo(String.valueOf(drow.get("VOYAGE_NO")));
						exvoyageNo = getExvoyage(trandetId);
						if (exvoyageNo != null && exvoyageNo != "") {
							bean.setExvoyageNo(checkStringData(exvoyageNo));
						} else
							bean.setExvoyageNo(checkStringData(bean.getVoyageNo()));

						bean.setMlo(checkStringData(String.valueOf(drow.get("mlo"))));
						bean.setMloshort(checkStringData(String.valueOf(drow.get("mloname"))));
						bean.setPol(checkStringData(String.valueOf(drow.get("POL"))));
						bean.setPot1(checkStringData(String.valueOf(drow.get("POT1"))));
						bean.setPot2(checkStringData(String.valueOf(drow.get("POT2"))));
						bean.setPot3(checkStringData(String.valueOf(drow.get("POT3"))));
						bean.setPot4(checkStringData(String.valueOf(drow.get("POT4"))));
						bean.setFpod(checkStringData(String.valueOf(drow.get("FPOD"))));
						bean.setPo1seq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("POLSEQ")))));
						bean.setSector(checkStringData(String.valueOf(drow.get("SECTOR_ID"))));
						bean.setM20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M20")))));
						bean.setM40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M40")))));
						bean.setM45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M45")))));
						bean.setD20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D20")))));
						bean.setD40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D40")))));
						bean.setD45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D45")))));
						bean.setR20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R20")))));
						bean.setR40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R40")))));
						bean.setOog20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog20")))));
						bean.setOog40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog40")))));
						bean.setRi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri20")))));
						bean.setRi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri40")))));
						bean.setMh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mh40")))));
						bean.setDh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Dh40")))));
						bean.setRh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Rh40")))));
						bean.setDi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di20")))));
						bean.setDi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di40")))));
						bean.setMi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi20")))));
						bean.setMi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi40")))));
						bean.setFlexi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLEXI20")))));
						bean.setFlexi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLEXI40")))));
						bean.setIm5120(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("IM5120")))));
						bean.setIm5140(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("IM5140")))));
						bean.setSpecialrate(checkStringData(String.valueOf(drow.get("tSPECIAL"))));
						bean.setBillingTerms(checkStringData(String.valueOf(drow.get("billing_terms"))));
						bean.setDi45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("DI45")))));
						bean.setOdo20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("ODO20")))));
						bean.setOdo40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("ODO40")))));
						bean.setOogi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("OOGI20")))));
						bean.setOogi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("OOGI40")))));
						bean.setWeight(Double.valueOf(checkDoubleData(String.valueOf(drow.get("weight")))));
						bean.setOogsl(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("oog_slot_loss")))));
				     	String 	remarks = getRemarks(trandetId);
						bean.setRemarks(checkStringData(String.valueOf(drow.get("remarks"))));
						if(!checkStringData(remarks).isEmpty()){
							bean.setRemarks(remarks);
						}
						
						bean.setStack(checkStringData(String.valueOf(drow.get("STACK"))));
						bean.setImCharge(checkStringData(String.valueOf(drow.get("IMCHARGE"))));
						bean.setInvoiceTo(checkStringData(String.valueOf(drow.get("INVOICE_TO"))));
						bean.setShipment(checkStringData(String.valueOf(drow.get("SHIPMENT"))));
						bean.setFlag01(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG01")))));
						bean.setFlag12(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG12")))));
						bean.setFlag23(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG23")))));
						bean.setFlag34(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG34")))));
						bean.setFlag4f(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG4F")))));
						bean.setSubslot(checkStringData(String.valueOf(drow.get("sub_slot"))));
						String special = checkStringData(String.valueOf(drow.get("tSPECIAL")));
						if (bean.getStack().isEmpty() &&  (checkStringData(pol).contains("JEA") )) {
							if(special.toUpperCase().equals("PRMOC")){
								bean.setStack("PRMOC");
							}else{
								bean.setStack(checkStringData(String.valueOf(drow.get("STACK"))));								
							}
						}

						int totalteus = 1
								* (bean.getM20() + bean.getD20() + bean.getR20() + bean.getOog20() + bean.getRi20() + bean.getOogsl() + bean.getFlexi20() + bean.getIm5120())
								+ 2
								* (bean.getM40() + bean.getM45() + bean.getD40() + bean.getD45() + bean.getR40() + bean.getOog40() + bean.getRi40() + bean.getFlexi40() + bean
										.getIm5140());
						bean.setTotalTues(totalteus);
						bean.setSlot(checkStringData(String.valueOf(drow.get("SLOT_AC"))));					

					int count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.PERVIOUS_LEG_APPROVE,new Object[]{ checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))) }, Integer.class);
						
					 
 
						bean.setFlsApprove("N");
						if (count > 0) {
							bean.setFlsApprove("Y");
						}
						if (bean.getExvoyageNo().equals("ITT")) {
							bean.setFlsApprove("Y");
						}
						 
						count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.CA_WAITING,new Object[]{ checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))) }, Integer.class);
						if (count > 0) {
							bean.setCaStatus("Y");
						}else {
							bean.setCaStatus("N");
						}
						
						exvoyageNo = getExvoyageWithoutITT(trandetId);
						if (!checkStringData(exvoyageNo).isEmpty()) {
							bean.setExvoyageNo(checkStringData(exvoyageNo));
						} else {
							bean.setExvoyageNo(checkStringData(bean.getVoyageNo()));
						}

						if(!checkStringData(exvoyage).isEmpty()){
							bean.setExvoyageNo(checkStringData(exvoyage));
						}
						bean.setFlag(currentflag);
						bean.setFlagname(curflag);
					//	if (bean.getFlsApprove().equals("Y")) {

												
							int counttransload = 0;
							if ((bean.getStack().equals("MARSALINER")  || bean.getStack().equals("TASS")  || bean.getStack().equals("VERESK")  || bean.getStack().equals("TGX") ) && !special.toUpperCase().equals("PRMOC") && ((pol.contains("JEA")  ) )
									&& !(pod.equals("AEJE1") || pod.equals("AEJE2") || pod.equals("AEJE3") )  && bean.getSubslot().equals("MARSALINER") && bean.getSlot().equals("BA1000")) {
								List<Map<String, Object>> row3 = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_TRANS_lOAD +" and get_company(null_or_empty(sub_slot,'BA1000')) =? group by line_code",
										new Object[] { bean.getExvoyageNo(),bean.getTransDetailId(), bean.getPol(), pol, pod,pod,pod, bean.getMlo(), exvoyage,bean.getExvoyageNo(),bean.getTransDetailId(),bean.getSubslot() });
								for (Map r3 : row3) {
									counttransload = Integer.valueOf(checkIntegerData(String.valueOf(r3.get("countdata"))));
									bean.setRotationno(checkStringData(String.valueOf(r3.get("rotationno")))); 
									bean.setStack(checkStringData(String.valueOf(drow.get("STACK"))));
//									System.out.println(checkStringData(String.valueOf(drow.get("STACK"))));
								}

								if (counttransload > 0 || ("T/S ON CUSTOMER ACCOUNT").equalsIgnoreCase(special) || (bean.getExvoyageNo()!=null && bean.getExvoyageNo().equals("MHAW-0004") ) ) {
									list.add(bean);
								/*	if(!checkStringData(pod).isEmpty() && (!pod.equals("AEJE1") && !pod.equals("AEJE2") && !pod.equals("AEJE3")) 
											&& !checkStringData(pol).isEmpty() && (pol.equals("AEJE1") || pol.equals("AEJE2") || pol.equals("AEJE3"))){
										if(list.size()==0){
											list.add(bean);
										}
									}else{
										list.add(bean);
									}*/
									
								} else {
									alertMsg = "T/S Discharge Load not uploaded .";
								}
							} else {
								
								list.add(bean);
								/*
								if(!checkStringData(pod).isEmpty() && (!pod.equals("AEJE1") && !pod.equals("AEJE2") && !pod.equals("AEJE3")) 
										&& !checkStringData(pol).isEmpty() && (pol.equals("AEJE1") || pol.equals("AEJE2") || pol.equals("AEJE3"))){
									if(list.size()==0){
										list.add(bean);
									}
								}else{
									list.add(bean);
								}*/
							}
							 
							
					//	} else {
						//	alertMsg = "FLS Not approved for previous leg";
					//	}
					}
				

			}

			result.setTranshipmentLoading(list);
			if (list.size() > 0) {

				result.setMessage("");
				result.setSuccess(true);
			} else {
				result.setMessage(alertMsg);
				result.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			result.setMessage("Unable to show data "+e.getMessage());
			result.setSuccess(false);
		}
		return result;

	}


	public TransLoadingResultBean getSplitingDataOLD(String pol, String pod, String fpod, String exvoyage) {
		TransLoadingResultBean result = new TransLoadingResultBean();
		List<TransLoadingBean> list = new ArrayList<>();
		String alertMsg = "Data not available for port  " + pol + " " + pod;
		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String wherecondition = "";
			if (!checkStringData(pol).isEmpty()) {

				wherecondition = wherecondition + " and  pol in ('" + pol + "')";

			}

			if (!checkStringData(pod).isEmpty()) {

				wherecondition = wherecondition + " and  pod='" + pod + "'";

			}

			if (!checkStringData(fpod).isEmpty()) {

				wherecondition = wherecondition + " and  fpod='" + fpod + "'";

			}
			if (!checkStringData(exvoyage).isEmpty()) {

				wherecondition = wherecondition + " and  coalesce(fetch_trans_exvoyage(transhipment_dtl_id),voyage_no)='" + exvoyage + "'";

			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_POPUP_DATA_WHERE + wherecondition);

			for (Map row : rows) {
				String trandetId = String.valueOf(row.get("TRANSHIPMENT_DTL_ID"));

				int count = 0;

				String query = "";
				Object[] param;

				String countQuery = "";

				query = TransLoadingQueryUtil.GET_HANDSON_DATA;
				countQuery = TransLoadingQueryUtil.GET_COUNT_CONTAINER;

				param = new Object[] { trandetId, trandetId, pol, pod };
				List<Map<String, Object>> countcontainer = jdbcTemplate.queryForList(countQuery, new Object[] { trandetId, trandetId, pol, pod });
				count = 0;
				for (Map dconrow : countcontainer) {
					count = Integer.parseInt(String.valueOf(dconrow.get("countdta")));
				}

				if (count == 0) {

					List<Map<String, Object>> drows = jdbcTemplate.queryForList(query, param);
					for (Map drow : drows) {

						TransLoadingBean bean = new TransLoadingBean();
						bean.setTranshipvoyage(checkStringData(String.valueOf(drow.get("transhipvoyage"))));
						bean.setCombineFlag(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_FLAG_COMBO"))));
						bean.setSelect(false);

						bean.setTransDetailId(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))));
						bean.setTranshipmentType(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_TYPE"))));

						bean.setBookingRequestId(checkStringData(String.valueOf(drow.get("BOOK_REQ_ID"))));
						bean.setBookReqDt(checkStringData(String.valueOf(drow.get("BOOK_REQ_DT"))));

						bean.setVoyageNo(String.valueOf(drow.get("VOYAGE_NO")));
						String exvoyageNo = getExvoyage(trandetId);
						if (exvoyageNo != null && exvoyageNo != "") {
							bean.setExvoyageNo(checkStringData(exvoyageNo));
						} else
							bean.setExvoyageNo(checkStringData(bean.getVoyageNo()));

						bean.setMlo(checkStringData(String.valueOf(drow.get("mlo"))));
						bean.setMloshort(checkStringData(String.valueOf(drow.get("mloname"))));
						bean.setPol(checkStringData(String.valueOf(drow.get("POL"))));
						bean.setPot1(checkStringData(String.valueOf(drow.get("POT1"))));
						bean.setPot2(checkStringData(String.valueOf(drow.get("POT2"))));
						bean.setPot3(checkStringData(String.valueOf(drow.get("POT3"))));
						bean.setPot4(checkStringData(String.valueOf(drow.get("POT4"))));
						bean.setFpod(checkStringData(String.valueOf(drow.get("FPOD"))));
						bean.setPo1seq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("POLSEQ")))));
						bean.setSector(checkStringData(String.valueOf(drow.get("SECTOR_ID"))));
						bean.setM20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M20")))));
						bean.setM40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M40")))));
						bean.setM45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M45")))));
						bean.setD20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D20")))));
						bean.setD40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D40")))));
						bean.setD45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D45")))));
						bean.setR20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R20")))));
						bean.setR40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R40")))));
						bean.setOog20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog20")))));
						bean.setOog40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog40")))));
						bean.setRi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri20")))));
						bean.setRi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri40")))));
						bean.setMh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mh40")))));
						bean.setDh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Dh40")))));
						bean.setRh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Rh40")))));
						bean.setDi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di20")))));
						bean.setDi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di40")))));
						bean.setMi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi20")))));
						bean.setMi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi40")))));
						bean.setFlexi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLEXI20")))));
						bean.setFlexi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLEXI20")))));
						bean.setIm5120(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("IM5120")))));
						bean.setIm5140(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("IM5140")))));
						bean.setSpecialrate(checkStringData(String.valueOf(drow.get("SPECIAL"))));

						bean.setDi45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("DI45")))));
						bean.setOdo20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("ODO20")))));
						bean.setOdo40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("ODO40")))));
						bean.setOogi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("OOGI20")))));
						bean.setOogi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("OOGI40")))));

						bean.setWeight(Double.valueOf(checkDoubleData(String.valueOf(drow.get("weight")))));
						bean.setOogsl(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("oog_slot_loss")))));
						bean.setRemarks(checkStringData(String.valueOf(drow.get("remarks"))));

						bean.setStack(checkStringData(String.valueOf(drow.get("STACK"))));
						bean.setImCharge(checkStringData(String.valueOf(drow.get("IMCHARGE"))));
						bean.setInvoiceTo(checkStringData(String.valueOf(drow.get("INVOICE_TO"))));
						bean.setShipment(checkStringData(String.valueOf(drow.get("SHIPMENT"))));
						bean.setFlag01(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG01")))));
						bean.setFlag12(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG12")))));
						bean.setFlag23(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG23")))));
						bean.setFlag34(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG34")))));
						bean.setFlag4f(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("FLAG4F")))));
						bean.setSubslot(checkStringData(String.valueOf(drow.get("sub_slot"))));

						if (bean.getStack().isEmpty() && (checkStringData(pol).contains("JEA")  )) {
							bean.setStack("VERESK");
						}

						int totalteus = 1
								* (bean.getM20() + bean.getD20() + bean.getR20() + bean.getOog20() + bean.getRi20() + bean.getOogsl() + bean.getFlexi20() + bean.getIm5120())
								+ 2
								* (bean.getM40() + bean.getM45() + bean.getD40() + bean.getD45() + bean.getR40() + bean.getOog40() + bean.getRi40() + bean.getFlexi40() + bean
										.getIm5140());
						bean.setTotalTues(totalteus);
						bean.setSlot(checkStringData(String.valueOf(drow.get("SLOT_AC"))));

						String flsquery = "";
						if (checkIntegerData(String.valueOf(drow.get("FLAG12"))).equals("0")) {
							flsquery = TransLoadingQueryUtil.GET_TRANSH_APPROVE;
						} else {
							flsquery = TransLoadingQueryUtil.GET_LOADING_TRANS_APPROVE;
						}

						List<Map<String, Object>> flscontainer = jdbcTemplate.queryForList(flsquery,
								new Object[] { checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"))) });
						count = 0;
						for (Map dconrow : flscontainer) {
							count = Integer.parseInt(String.valueOf(dconrow.get("countdta")));
						}
						bean.setFlsApprove("N");
						if (count > 0) {
							bean.setFlsApprove("Y");
						}
						if (bean.getExvoyageNo().equals("ITT")) {
							bean.setFlsApprove("Y");
						}
						exvoyageNo = getExvoyageWithoutITT(trandetId);
						if (exvoyageNo != null && exvoyageNo != "") {
							bean.setExvoyageNo(checkStringData(exvoyageNo));
						} else {
							bean.setExvoyageNo(checkStringData(bean.getVoyageNo()));
						}

						if (bean.getFlsApprove().equals("Y")) {

							String special = checkStringData(String.valueOf(drow.get("tSPECIAL")));
//							System.out.println("special" + special);
							int counttransload = 0;
							if ((bean.getStack().equals("MARSALINER") || bean.getStack().equals("TASS") || bean.getStack().equals("VERESK")  || bean.getStack().equals("TGX")) && !special.toUpperCase().equals("PRMOC") && (pol.contains("JEA")  )
									&& !(pod.contains("JEA")  )) {
								List<Map<String, Object>> row3 = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_TRANS_lOAD,
										new Object[] { bean.getPol(), pol, pod, bean.getMlo(), exvoyage });

								for (Map r3 : row3) {
									counttransload = Integer.valueOf(checkIntegerData(String.valueOf(r3.get("countdata"))));
								}

								if (counttransload > 0) {
									list.add(bean);
								} else {
									alertMsg = "T/S Discharge Load not uploaded .";
								}
							} else {
								list.add(bean);
							}

						} else {
							alertMsg = "FLS Not approved for previous Leg";
						}
					}
				}

			}

			result.setTranshipmentLoading(list);
			if (list.size() > 0) {

				result.setMessage("");
				result.setSuccess(true);
			} else {
				result.setMessage(alertMsg);
				result.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public String requestAllocation(TransLoadingResultBean objWholeData) {

		boolean isAdded = false;
		String pol = null, pod = null;
		StringBuffer br = new StringBuffer();
		int row;
		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {

			String vesselId = objTransLoadingHeader.getVesselId();
			String voyageId = objTransLoadingHeader.getVoyageId();
			String polSeq = objTransLoadingHeader.getPolSequence();
			String podSeq = objTransLoadingHeader.getPodSequence();
			pol = objTransLoadingHeader.getPol();
			pod = objTransLoadingHeader.getPod();

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (int i = 0; i < objTransLoadingbean.size(); i++) {

				TransLoadingBean bean = objTransLoadingbean.get(i);
				String bookingDetailId = generateBookingDetailNo(pol, pod);
				String mloName = bean.getMlo();
				if (mloName != null && mloName != "") {
					String bookingDate = bean.getBookReqDt();

					String bookingRequestNo = "";
					String transDetailId = bean.getTransDetailId();
					String transType = bean.getTranshipmentType();
					String mode = "A";
					String sectorCode = bean.getSector();
					int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { bookingRequestNo, bookingDate, null, null, null, transType, mode, userId };
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

					bookingRequestNo = generateBookingRequestNo();

					jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_HEADER, new Object[] { bookingRequestNo, vesselId, voyageId, sectorCode, transType, mode, userId });

					String slot = bean.getSlot();
					int m20 = bean.getM20();
					int m40 = bean.getM40();
					int m45 = bean.getM45();
					int d20 = bean.getD20();
					int d40 = bean.getD40();
					int d45 = bean.getD45();
					int r20 = bean.getR20();
					int r40 = bean.getR40();
					int oog20 = bean.getOog20();
					int oog40 = bean.getOog40();
					int ri20 = bean.getRi20();
					int ri40 = bean.getRi40();
					int mh40 = bean.getMh40();
					int dh40 = bean.getDh40();
					int rh40 = bean.getRh40();
					int di20 = bean.getDi20();
					int di40 = bean.getDi40();
					int mi20 = bean.getMi20();
					int mi40 = bean.getMi40();
					int flexi20 = bean.getFlexi20();
					int flexi40 = bean.getFlexi40();
					String special = bean.getSpecialrate();
					int totalTues = bean.getTotalTues();
					double weight = bean.getWeight();
					int oogsl = bean.getOogsl();
					String remarks = bean.getRemarks();
					int wo = bean.getWo();
					String woNum = String.valueOf(wo);
					int IM5120 = bean.getIm5120();
					int IM5140 = bean.getIm5140();
					String stack = bean.getStack();
					String inCharge = bean.getImCharge();
					String invoiceTo = bean.getInvoiceTo();
					String shipment = bean.getShipment();
					String exVoyage = bean.getExvoyageNo();
					String shipper;
					if ("BA1000".equals(slot))
						shipper = mloName;
					else
						shipper = slot;
					int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.INTEGER, Types.INTEGER, Types.VARCHAR };
					Object[] paramsDtl = new Object[] { bookingDetailId, transDetailId, bookingRequestNo, mloName, pol, pod, slot, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
							oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, totalTues, weight, oogsl, remarks + " Ex-voyage" + exVoyage, woNum, stack, inCharge,
							invoiceTo, shipment, "P", shipper, userId, polSeq, podSeq, exVoyage, flexi20, flexi40, IM5120, IM5140, special, bean.getFpod(), bean.getSubslot(),bean.getFlag(), bean.getDi45(), bean.getOdo20(),
							bean.getOdo40(), bean.getOogi20(), bean.getOogi40(),bean.getFlagname(),bean.getBillingTerms() };
					int rowDtlDir = jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_DETAIL, paramsDtl);

					int findcontainerchanges = 0;
					List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.FIND_BOOKING_CRE_ALL_CONTAINERS, new Object[] { bookingDetailId });

					for (Map drow : drows) {
						findcontainerchanges = Integer.parseInt(String.valueOf(drow.get("countdata")));
					}

					if (findcontainerchanges > 0) {
						if (i > 0) {
							br.append(",");
						}
						br.append(bookingDetailId);
					} else {
						String slothdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);
						String poliso = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO, new Object[] { pol }, String.class);
						String podiso = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO, new Object[] { pod }, String.class);
						String fpodiso = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO, new Object[] { bean.getFpod() }, String.class);

						String prevpoliso = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO, new Object[] { bean.getPol() }, String.class);
						String prevpodiso = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO, new Object[] { bean.getPot1() }, String.class);

						/*
						 * jdbcTemplate.update(INSERT_CONTAINER_DETAILS, new
						 * Object[] { rotation, poliso, podiso, exVoyage,
						 * bean.getVoyageNo(), voyageId, voyageId, bean.getPol()
						 * });
						 */
						String INSERT_INTO_SLOT_HDR = "INSERT INTO SLOT_MSG_HDR (SLOT_MSG_ID, SLOT_MSG_DT, VESSEL_ID, VOYAGE_NO, PORT, SAILING_DT,CREATED_BY, CREATED_DT)"
								+ " VALUES(" + "	'" + slothdr + "',now(),'" + vesselId + "','" + voyageId + "','" + pol + "',now(),'" + userId + "',now())";

						String INSERT_INTO_SLOT_DTL = "INSERT INTO SLOT_MSG_DTL (SLOT_MSG_DTL_ID, SLOT_MSG_ID, MLO_CODE,SLOT, STOWAGE, CONTAINER_NO, SLOT_SIZE, POL, POD, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
								+ "FPOD, REMARKS,POL_SEQ,SETTING,stack_type,is_dpa) select 'SMD'||to_char(SLOT_MSG_DTL_SEQ.nextval) ,?, ?,?, "
								+ "STOWAGE, CONTAINER_NO, SLOT_SIZE, ?, ?, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
								+ "?, REMARKS,?,SETTING,?,is_dpa from SLOT_MSG_DTL where SLOT_MSG_ID in (select SLOT_MSG_ID from SLOT_MSG_HDR where VOYAGE_NO=? and PORT=?) and mlo_code=? and pol=? and pod=? and POL_SEQ=?";

//						System.out.println("INSERT_INTO_SLOT_DTL" + INSERT_INTO_SLOT_DTL + "--" + slothdr + "," + poliso + "," + podiso + "," + polSeq + "," + voyageId + ","
//								+ bean.getPol() + "," + fpodiso);
						jdbcTemplate.update(INSERT_INTO_SLOT_HDR, new Object[] {});
						jdbcTemplate.update(INSERT_INTO_SLOT_DTL,
								new Object[] { slothdr, mloName, slot, poliso, podiso, fpodiso, polSeq, stack, bean.getTranshipvoyage(), bean.getPol(), mloName, prevpoliso,
										prevpodiso, bean.getPo1seq() });

					}

				}

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.FIND_FLAG, new Object[] { pol, pod, bean.getTransDetailId() });
				int count = 0;
				for (Map mrows : rows) {
					String trandetId = String.valueOf(mrows.get("TRANSHIPMENT_DTL_ID"));
					String flagId = String.valueOf(mrows.get("flag"));
					int flag = 1;
					if (flagId.equals("FLAG12")) {
						flag = 2;
					} else if (flagId.equals("FLAG23")) {
						flag = 3;
					} else if (flagId.equals("FLAG34")) {
						flag = 4;
					} else if (flagId.equals("FLAG4F")) {
						flag = 5;
					}
					jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BOOKING_DEATILS, new Object[] { flag, bookingDetailId });
					List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_COUNT_CONTAINER, new Object[] { trandetId, trandetId, pol, pod });

					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("countdta")));
					}
					if (count > 0) {
						String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + flagId + " = ?  where TRANSHIPMENT_DTL_ID = ?";
						jdbcTemplate.update(updateFlag, new Object[] { 1, trandetId });

					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		return br.toString();

	}

	public boolean sendMail(String values, String subject, String mail) {

		boolean result = false;
		try {
			Email email = new Email();
			String toAdd = mail; 

			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject(subject);
			email.setBodyHtml(values);

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;

	}

	@Override
	public String insertRequestAllocation(TransLoadingResultBean objWholeData) {

		boolean isAdded = false;
		String pol = null, pod = null;
		StringBuffer br = new StringBuffer();
		int row;
		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {

			String vesselId = objTransLoadingHeader.getVesselId();
			String voyageId = objTransLoadingHeader.getVoyageId();
			String polSeq = objTransLoadingHeader.getPolSequence();
			String podSeq = objTransLoadingHeader.getPodSequence();
			pol = objTransLoadingHeader.getPol();
			pod = objTransLoadingHeader.getPod();

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String userName = userDetails.getUsername();
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "REQUEST FROM T/S DESK FOR VESSEL ALLOCATION ASSIGNED BY " + userName
					+ " .</b></FONT></td></tr></TABLE><br> ");
			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b>"
					+ "</font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font>"
					+ "</TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXVOYAGE</b></font>" + "</TD> </tr>");

			for (int i = 0; i < objTransLoadingbean.size(); i++) {

				TransLoadingBean bean = objTransLoadingbean.get(i);
				String bookingDetailId = generateBookingDetailNo(pol, pod);
				String mloName = bean.getMlo();
				if (mloName != null && mloName != "") {
					String bookingDate = bean.getBookReqDt();

					String bookingRequestNo = "";
					String transDetailId = bean.getTransDetailId();
					String transType = bean.getTranshipmentType();
					String mode = "A";
					String sectorCode = bean.getSector();
					int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { bookingRequestNo, bookingDate, vesselId, voyageId, sectorCode, transType, mode, userId };
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

					bookingRequestNo = generateBookingRequestNo();

					jdbcTemplate.update(TransLoadingQueryUtil.INSERT_RQUEST_ALLOCATION, new Object[] { bookingRequestNo, vesselId, voyageId, sectorCode, transType, mode, userId });

					String slot = bean.getSlot();
					int m20 = bean.getM20();
					int m40 = bean.getM40();
					int m45 = bean.getM45();
					int d20 = bean.getD20();
					int d40 = bean.getD40();
					int d45 = bean.getD45();
					int r20 = bean.getR20();
					int r40 = bean.getR40();
					int oog20 = bean.getOog20();
					int oog40 = bean.getOog40();
					int ri20 = bean.getRi20();
					int ri40 = bean.getRi40();
					int mh40 = bean.getMh40();
					int dh40 = bean.getDh40();
					int rh40 = bean.getRh40();
					int di20 = bean.getDi20();
					int di40 = bean.getDi40();
					int mi20 = bean.getMi20();
					int mi40 = bean.getMi40();
					int flexi20 = bean.getFlexi20();
					int flexi40 = bean.getFlexi40();
					String special = bean.getSpecialrate();
					int totalTues = bean.getTotalTues();
					double weight = bean.getWeight();
					int oogsl = bean.getOogsl();
					String remarks = bean.getRemarks();
					int wo = bean.getWo();
					String woNum = String.valueOf(wo);
					int IM5120 = bean.getIm5120();
					int IM5140 = bean.getIm5140();
					String stack = bean.getStack();
					String inCharge = bean.getImCharge();
					String invoiceTo = bean.getInvoiceTo();
					String shipment = bean.getShipment();
					String exVoyage = bean.getExvoyageNo();
					String shipper;

					if (!checkStringData(pod).isEmpty() && checkStringData(pol).isEmpty()) {
						pol = bean.getPot1();
						if (!bean.getPot2().equals(pod) && !bean.getPot1().isEmpty() && checkStringData(pol).isEmpty()) {
							pol = bean.getPot1();
						} else if (!bean.getPot3().equals(pod) && !bean.getPot2().isEmpty() && checkStringData(pol).isEmpty()) {
							pol = bean.getPot2();
						} else if (!bean.getPot4().equals(pod) && !bean.getPot3().isEmpty() && checkStringData(pol).isEmpty()) {
							pol = bean.getPot3();
						} else if (!bean.getFpod().equals(pod) && !bean.getPot4().isEmpty() && checkStringData(pol).isEmpty()) {
							pol = bean.getPot4();
						}
					}
					if (!checkStringData(pol).isEmpty() && checkStringData(pod).isEmpty()) {
						pod = bean.getFpod();
						if (!bean.getPot1().equals(pol) && !bean.getPot2().isEmpty() && checkStringData(pod).isEmpty()) {
							pod = bean.getPot2();
						} else if (!bean.getPot2().equals(pol) && !bean.getPot3().isEmpty() && checkStringData(pod).isEmpty()) {
							pod = bean.getPot3();
						} else if (!bean.getPot3().equals(pol) && !bean.getPot4().isEmpty() && checkStringData(pod).isEmpty()) {
							pod = bean.getPot4();
						} else if (!bean.getPot4().equals(pol) && !bean.getFpod().isEmpty() && checkStringData(pod).isEmpty()) {
							pod = bean.getFpod();
						}
					}

					String expol = bean.getPol();

					if (!checkStringData(pol).isEmpty()) {
						if (!checkStringData(bean.getPot1()).equals(pol) && !checkStringData(bean.getPot1()).isEmpty()) {
							expol = bean.getPol();
						} else if (!checkStringData(bean.getPot2()).equals(pol) && !checkStringData(bean.getPot2()).isEmpty()) {
							expol = bean.getPot1();
						} else if (!checkStringData(bean.getPot3()).equals(pol) && !checkStringData(bean.getPot3()).isEmpty()) {
							expol = bean.getPot2();
						} else if (!checkStringData(bean.getPot4()).equals(pol) && !checkStringData(bean.getPot4()).isEmpty()) {
							expol = bean.getPot3();
						}
					}

					if ("BA1000".equals(slot))
						shipper = mloName;
					else
						shipper = slot;
					int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.INTEGER, Types.INTEGER, Types.VARCHAR };
					Object[] paramsDtl = new Object[] { bookingDetailId, transDetailId, bookingRequestNo, mloName, pol, pod, slot, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
							oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, totalTues, weight, oogsl, remarks + " TBL EX.VOY  " + exVoyage + " EX.POL " + expol,
							woNum, stack, inCharge, invoiceTo, shipment, "P", shipper, userId, polSeq, podSeq, exVoyage, flexi20, flexi40, IM5120, IM5140, special, bean.getFpod(),
							bean.getSubslot() };
					int rowDtlDir = jdbcTemplate.update(TransLoadingQueryUtil.INSERT_REQUEST_DETAIL, paramsDtl);

					int findcontainerchanges = 0;
					List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.FIND_BOOKING_REQ_ALL_CONTAINERS, new Object[] { bookingDetailId });

					for (Map drow : drows) {
						findcontainerchanges = Integer.parseInt(String.valueOf(drow.get("countdata")));
					}

					if (findcontainerchanges > 0) {
						if (i > 0) {
							br.append(",");
						}
						br.append(bookingDetailId);
					} else {
						String slothdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);
						String poliso = pol;// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
											// new Object[] { pol },
											// String.class);
						String podiso = pod;// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
											// new Object[] { pod },
											// String.class);
						String fpodiso = bean.getFpod();// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
														// new Object[] {
														// bean.getFpod() },
														// String.class);

						String prevpoliso = bean.getPol();// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
															// new Object[] {
															// bean.getPol()
															// },String.class);
						String prevpodiso = bean.getPot1();// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
															// new Object[] {
															// bean.getPot1() },
															// String.class);
						String INSERT_INTO_SLOT_HDR = "INSERT INTO REQUEST_ALLOCATE_SLOT_MSG_HDR (BOOK_DTL_ID,SLOT_MSG_ID, SLOT_MSG_DT, VESSEL_ID, VOYAGE_NO, PORT, SAILING_DT,CREATED_BY, CREATED_DT)"
								+ " VALUES("
								+ "'"
								+ bookingDetailId
								+ "',"
								+ "	'"
								+ slothdr
								+ "',now(),'"
								+ vesselId
								+ "','"
								+ voyageId
								+ "','"
								+ pol
								+ "',now(),'"
								+ userId
								+ "',now())";

						String INSERT_INTO_SLOT_DTL = "INSERT INTO REQUEST_ALLOCATE_SLOT_MSG_DTL (BOOK_DTL_ID,SLOT_MSG_DTL_ID, SLOT_MSG_ID, MLO_CODE,SLOT, STOWAGE, CONTAINER_NO, SLOT_SIZE, POL, POD, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
								+ "FPOD, REMARKS,POL_SEQ,SETTING,stack_type,is_dpa,subslot) select ?, 'SMD'||to_char(SLOT_MSG_DTL_SEQ.nextval) ,?, ?,?, "
								+ "STOWAGE, CONTAINER_NO, SLOT_SIZE, ?, ?, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
								+ "?, REMARKS,?,SETTING,?,is_dpa,SIMCOMPANYCODE(?) from SLOT_MSG_DTL where SLOT_MSG_ID in (select SLOT_MSG_ID from SLOT_MSG_HDR where VOYAGE_NO=? and PORT=?) and mlo_code=? and pol=? and pod=? and POL_SEQ=? and fpod=?";

//						System.out.println("INSERT_INTO_SLOT_DTL" + INSERT_INTO_SLOT_DTL + "--" + slothdr + "," + poliso + "," + podiso + "," + polSeq + "," + voyageId + ","
//								+ bean.getPol() + "," + fpodiso);
						jdbcTemplate.update(INSERT_INTO_SLOT_HDR, new Object[] {});
						jdbcTemplate.update(INSERT_INTO_SLOT_DTL, new Object[] { bookingDetailId, slothdr, mloName, slot, poliso, podiso, fpodiso, polSeq, stack,
								bean.getSubslot(), bean.getTranshipvoyage(), bean.getPol(), mloName, prevpoliso, prevpodiso, bean.getPo1seq(), bean.getFpod() });

					}
					/*
					 * sb.append("\n"); sb.append("\n"); sb.append("Customer :"
					 * + bean.getMloshort()); sb.append("\n"); sb.append("POT :"
					 * + pol); sb.append("\n"); sb.append("FPOD :" + pod);
					 * sb.append("\n"); sb.append("Ex-Voyage :" + exVoyage);
					 * sb.append("\n"); sb.append("Assign BY :" + userName);
					 * sb.append("\n");
					 */

					sb.append("<tr>");
					sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getMloshort() + "</font></TD>");
					sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + pol + "</font></TD>");
					sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + pod + "</font></TD>");
					sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + exVoyage + "</font></TD>");
					sb.append("</tr>");
				}

			}
			String subject = "REQUEST FROM T/S DESK FOR VESSEL ALLOCATION ";

	  

 //			sendMail(sb.toString(), subject, mails);

		} catch (Exception e) {
			e.printStackTrace();

		}

		return br.toString();

	}

	@Override
	public String reAssignRequest(TransLoadingResultBean objWholeData) {

		boolean isAdded = false;
		String pol = null, pod = null;
		StringBuffer br = new StringBuffer();
		int row;
		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {

			String vesselId = objTransLoadingHeader.getVesselId();
			String voyageId = objTransLoadingHeader.getVoyageId();
			String polSeq = objTransLoadingHeader.getPolSequence();
			String podSeq = objTransLoadingHeader.getPodSequence();
			pol = objTransLoadingHeader.getPol();
			pod = objTransLoadingHeader.getPod();

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "RE ASSIGN THE FOLLOWING BOOKING'S</b></FONT></td></tr></TABLE><br> ");
			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b>"
					+ "</font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font>"
					+ "</TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>REASON </b></font>" + "</TD> </tr>");

			for (int i = 0; i < objTransLoadingbean.size(); i++) {

				TransLoadingBean bean = objTransLoadingbean.get(i);

				String mloName = bean.getMlo();
				if (mloName != null && mloName != "") {
					String bookingDate = bean.getBookReqDt();

					jdbcTemplate.update(TransLoadingQueryUtil.DELETE_BOOK_HDR, new Object[] { bean.getBookingRequestId() });
					jdbcTemplate.update(TransLoadingQueryUtil.DELETE_BOOK_DTL, new Object[] { bean.getBookingRequestId(), bean.getBookingDetailId() });

					jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_TRANS_REASON, new Object[] { checkStringData(bean.getReason()), bean.getTransDetailId() });

				}

				sb.append("<tr>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getMloshort() + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + pol + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + pod + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getReason() + "</font></TD>");
				sb.append("</tr>");

			}
			String Subject = "REQUEST FROM CUSTOMER SERVICES FOR RE ASSIGN ";

 
		} catch (Exception e) {
			e.printStackTrace();

		}

		return br.toString();

	}

	@Override
	public String insertRequest(TransLoadingResultBean objWholeData) {

		boolean isAdded = false;
		String pol = null, pod = null, oldpod = null;
		StringBuffer br = new StringBuffer();
		int row;
		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {

			String vesselId = objTransLoadingHeader.getVesselId();
			String voyageId = objTransLoadingHeader.getVoyageId();
			String polSeq = objTransLoadingHeader.getPolSequence();
			String podSeq = objTransLoadingHeader.getPodSequence();
			pol = objTransLoadingHeader.getPol();
			pod = objTransLoadingHeader.getPod();
			oldpod = objTransLoadingHeader.getOldpod();
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "THE FOLLOWING BOOKING'S ASSIGNED SUCCESSFULLY</b></FONT></td></tr></TABLE><br> ");
			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>VESSEL</b></font></TD><TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>VOYAGE</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b>"
					+ "</font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font>"
					+ "</TD> <TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>ASSIGN BY</b></font>" + "</TD> </tr>");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String username = userDetails.getUsername();
			for (int i = 0; i < objTransLoadingbean.size(); i++) {

				TransLoadingBean bean = objTransLoadingbean.get(i);
				String bookingDetailId = generateBookingDetailNo(pol, pod);
				String mloName = bean.getMlo();
				if (mloName != null && mloName != "") {
					String bookingDate = bean.getBookReqDt();
					String stack = bean.getStack();

					String bookingRequestNo = "";
					String transDetailId = bean.getTransDetailId();
					String transType = bean.getTranshipmentType();
					String mode = "A";
					String sectorCode = bean.getSector();
					sectorCode = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_VOYAGE_SECTOR, new Object[] { voyageId }, String.class);
					int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
					Object[] params = new Object[] { bookingRequestNo, bookingDate, vesselId, voyageId, sectorCode, transType, mode, userId };
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { vesselId, voyageId });

					for (Map vrow : rows) {
						bookingRequestNo = checkStringData(String.valueOf(vrow.get("BOOK_REQ_ID")));
					}

					if (bookingRequestNo.isEmpty()) {
						bookingRequestNo = bean.getBookingRequestId();

						jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOK_HDR, new Object[] { vesselId, voyageId, sectorCode, bean.getBookingRequestId() });

					}

					int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
							Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.INTEGER, Types.INTEGER, Types.VARCHAR };
					Object[] paramsDtl = new Object[] { bookingDetailId, bookingRequestNo, pod, stack, userId, polSeq, podSeq, bean.getBookingRequestId(),
							bean.getBookingDetailId() };

					int rowDtlDir = jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOK_DTL, paramsDtl);

					jdbcTemplate.update(TransLoadingQueryUtil.DELETE_BOOK_HDR, new Object[] { bean.getBookingRequestId() });
					jdbcTemplate.update(TransLoadingQueryUtil.DELETE_BOOK_DTL, new Object[] { bean.getBookingRequestId(), bean.getBookingDetailId() });

					int findcontainerchanges = 0;
					List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.FIND_BOOKING_CRE_ALL_CONTAINERS, new Object[] { bookingDetailId });

					for (Map drow : drows) {
						findcontainerchanges = Integer.parseInt(String.valueOf(drow.get("countdata")));
					}

					if (findcontainerchanges > 0) {
						if (i > 0) {
							br.append(",");
						}
						br.append(bookingDetailId);
					} else {
						String slothdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);
						String poliso = pol;
						String podiso = pod;
						String fpodiso = bean.getFpod();

						String prevpoliso = bean.getPol();
						String prevpodiso = bean.getPot1();
						String slot = bean.getSlot();
						stack = bean.getStack();

						String INSERT_INTO_SLOT_HDR = "INSERT INTO SLOT_MSG_HDR (SLOT_MSG_ID, SLOT_MSG_DT, VESSEL_ID, VOYAGE_NO, PORT, SAILING_DT,CREATED_BY, CREATED_DT)"
								+ " VALUES(" + "	'" + slothdr + "',now(),'" + vesselId + "','" + voyageId + "','" + pol + "',now(),'" + userId + "',now())";
//						System.out.println(INSERT_INTO_SLOT_HDR);

						String INSERT_INTO_SLOT_DTL = "INSERT INTO SLOT_MSG_DTL (SLOT_MSG_DTL_ID, SLOT_MSG_ID, MLO_CODE,SLOT, STOWAGE, CONTAINER_NO, SLOT_SIZE, POL, POD, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
								+ "FPOD, REMARKS,POL_SEQ,SETTING,stack_type,is_dpa,subslot,book_dtl_id,is_trans) select 'SMD'||to_char(SLOT_MSG_DTL_SEQ.nextval) ,?, ?,?, "
								+ "STOWAGE, CONTAINER_NO, SLOT_SIZE, ?, ?, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
								+ "?, REMARKS,?,SETTING,?,is_dpa,?,?,'Y' from SLOT_MSG_DTL where SLOT_MSG_ID in (select SLOT_MSG_ID from SLOT_MSG_HDR where VOYAGE_NO=? and PORT=?) and mlo_code=? and pol=? and pod=? and POL_SEQ=? and FPOD=?";

//						System.out.println("INSERT_INTO_SLOT_DTL" + INSERT_INTO_SLOT_DTL + "--" + slothdr + "," + poliso + "," + podiso + "," + polSeq + "," + voyageId + ","
//								+ bean.getPol() + "," + fpodiso);
						jdbcTemplate.update(INSERT_INTO_SLOT_HDR, new Object[] {});
						jdbcTemplate.update(INSERT_INTO_SLOT_DTL, new Object[] { slothdr, mloName, slot, poliso, podiso, fpodiso, polSeq, stack, bean.getSubslot(),
								bookingDetailId, bean.getTranshipvoyage(), bean.getPol(), mloName, prevpoliso, prevpodiso, bean.getPo1seq(), fpodiso });

					}

				}

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.FIND_FLAG, new Object[] { pol, oldpod, bean.getTransDetailId() });

				int count = 0;
				for (Map mrows : rows) {
					String trandetId = String.valueOf(mrows.get("TRANSHIPMENT_DTL_ID"));
					String flagId = String.valueOf(mrows.get("flag"));
					int flag = 1;
					if (flagId.equals("FLAG12")) {
						flag = 2;
					} else if (flagId.equals("FLAG23")) {
						flag = 3;
					} else if (flagId.equals("FLAG34")) {
						flag = 4;
					} else if (flagId.equals("FLAG4F")) {
						flag = 5;
					}
					jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BOOKING_DEATILS, new Object[] { flag, bean.getBookingDetailId() });
					List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_COUNT_CONTAINER, new Object[] { trandetId, trandetId, pol, pod });

					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("countdta")));
					}
					if (count > 0) {
						String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + flagId + " = ?  where TRANSHIPMENT_DTL_ID = ?";
						jdbcTemplate.update(updateFlag, new Object[] { 1, trandetId });

					}

				}

				sb.append("<tr>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getMloshort() + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + vesselId + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + voyageId + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + pol + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + pod + "</font></TD>");
				sb.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + username + "</font></TD>");

				sb.append("</tr>");
			}
			String Subject = "ALLOCATION COMPLETED FOR POT " + pol + " ,FPOD " + pod;
	

			String mails = "support@paragondynamics.in";
			sendMail(sb.toString(), Subject, mails);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return br.toString();

	}

	@Override
	public String updateTrashipmentBooking(TransLoadingResultBean objWholeData) {
		String mes = "Data saved successfully";

		boolean isAdded = false;
		String pol = null, pod = null;
		StringBuffer br = new StringBuffer();
		int row;
		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {

			String vesselId = objTransLoadingHeader.getVesselId();
			String voyageId = objTransLoadingHeader.getVoyageId();
			String polSeq = objTransLoadingHeader.getPolSequence();
			String podSeq = objTransLoadingHeader.getPodSequence();
			pol = objTransLoadingHeader.getPol();
			pod = objTransLoadingHeader.getPod();

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (int i = 0; i < objTransLoadingbean.size(); i++) {

				TransLoadingBean bean = objTransLoadingbean.get(i);
				String bookingDetailId = generateBookingDetailNo(pol, pod);
				String mloName = bean.getMlo();
				String transDetailId = bean.getTransDetailId();
//				System.out.println("mloName" + mloName);
				if (mloName != null && mloName != "") {

					int count = 0;

					List<Map<String, Object>> loadrows = jdbcTemplate.queryForList(TransLoadingQueryUtil.CHECK_ASSIGN_VOYAGE, new Object[] { transDetailId });
					for (Map ldrow : loadrows) {
						count = Integer.parseInt(String.valueOf(ldrow.get("countdata")));
					}

					String refpod = "";
					String port_iso_code = "";
					String currport_iso_code = "";

					int flag23 = 0, flag34 = 0, flag4f = 0;
					int Flag23 = 6, Flag34 = 6, Flag4F = 6;
					String TranShipmentselect = "";
					List<Map<String, Object>> checkPOl = jdbcTemplate.queryForList(TransLoadingQueryUtil.CHECKING_POL, new Object[] { transDetailId });

					for (Map ldrow : checkPOl) {
						refpod = String.valueOf(ldrow.get("fpod"));
						port_iso_code = String.valueOf(ldrow.get("port_iso_code"));
						flag23 = Integer.parseInt(String.valueOf(ldrow.get("Flag23")));
						flag34 = Integer.parseInt(String.valueOf(ldrow.get("Flag34")));
						flag4f = Integer.parseInt(String.valueOf(ldrow.get("Flag4F")));
						TranShipmentselect = checkStringData(String.valueOf(ldrow.get("Flag4F"))).trim();
					}
					if (flag23 != 6) {
						Flag23 = flag23;
					}
					if (flag34 != 6) {
						Flag34 = flag34;
					}
					if (flag4f != 6) {
						Flag4F = flag4f;
					}

					String transhipmentSelect = "1";
					if (!checkStringData(bean.getPot1()).isEmpty() && !checkStringData(bean.getPot2()).isEmpty() && !checkStringData(bean.getPot3()).isEmpty()
							&& !checkStringData(bean.getPot4()).isEmpty()) {
						transhipmentSelect = "4";
					}

					else if (!checkStringData(bean.getPot1()).isEmpty() && !checkStringData(bean.getPot2()).isEmpty() && !checkStringData(bean.getPot3()).isEmpty()) {
						transhipmentSelect = "3";
					} else if (!checkStringData(bean.getPot1()).isEmpty() && !checkStringData(bean.getPot2()).isEmpty()) {
						transhipmentSelect = "2";
					}
//					System.out.println(bean.getFpod() + " " + refpod);
					if (!TranShipmentselect.equals(transhipmentSelect)) {

						if (transhipmentSelect.equals("3")) {
							Flag34 = 0;
						}
						if (transhipmentSelect.equals("2")) {
							Flag23 = 0;
						}
						if (transhipmentSelect.equals("4")) {
							Flag4F = 0;
						}

					}

					if (!refpod.equals(bean.getFpod())) {
						List<Map<String, Object>> checkPOlIso = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.PORT_ISO_CODE, new Object[] { bean.getFpod() });
						for (Map ldrow : checkPOlIso) {
							currport_iso_code = String.valueOf(ldrow.get("port_iso_code"));

						}

						if (port_iso_code.equals(currport_iso_code)) {

							int rowDtl = jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_TRANSHIPMENT_BOOKING_EXISTING,
									new Object[] { bean.getPot2(), bean.getPot3(), bean.getPot4(), bean.getFpod(), userId, transhipmentSelect,
											checkStringData(bean.getRemarks()) + " Transhipment changed Port rotation  from " + refpod + " to" + bean.getFpod(), Flag23, Flag34,
											Flag4F, transDetailId });
							int loadRowDtl = jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_LOADING_SUMMARY,
									new Object[] { bean.getPot2(), bean.getPot3(), bean.getPot4(), bean.getFpod(), userId,
											checkStringData(bean.getRemarks()) + "  Transhipment changed Port rotation  from " + refpod + " to" + bean.getFpod(), transDetailId });

							jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BILL_OF_LOADING, new Object[] { bean.getFpod(), transDetailId });

							int bookingRow = jdbcTemplate.update(TransLoadingQueryUtil.FIRST_LEG_BOOKING, new Object[] { bean.getFpod(),
									checkStringData(bean.getRemarks()) + "  Transhipment changed Port rotation  from " + refpod + " to" + bean.getFpod(), transDetailId });

							int slotrow = jdbcTemplate.update(TransLoadingQueryUtil.SLOT_CHANGE, new Object[] { checkStringData(bean.getFpod()),
									checkStringData(bean.getVoyageNo()), checkStringData(bean.getPol()), checkStringData(bean.getPol()), checkStringData(bean.getPot1()), refpod,
									mloName });

							slotrow = jdbcTemplate
									.update("UPDATE TRANS_DISCHARGE_LOAD SET DISTINATION_PORT='" + bean.getFpod() + "',MODIFIED_BY='" + userId + "',"
											+ "MODIFIED_DATE=now() WHERE AGENT_VOYAGE_NUMBER=? and ORIGIN_PORT=?  and  MLO=? and POT1=?"
											+ " and DISTINATION_PORT=?  and book_dtl_id is null", new Object[] { bean.getTranshipvoyage(), bean.getPol(), mloName, bean.getPot1(),
											refpod });

						} else {
							mes = mes + "<li>" + refpod + " and " + bean.getFpod() + " Port iso code  different system not allow to update</li>";

						}

					} else {
						int rowDtl = jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_TRANSHIPMENT_BOOKING_EXISTING, new Object[] { bean.getPot2(), bean.getPot3(), bean.getPot4(),
								bean.getFpod(), userId, transhipmentSelect, bean.getRemarks(), Flag23, Flag34, Flag4F, transDetailId });

						int loadRowDtl = jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_LOADING_SUMMARY,
								new Object[] { bean.getPot2(), bean.getPot3(), bean.getPot4(), bean.getFpod(), userId, bean.getRemarks(), transDetailId });

					}

				}

			}

			// }
		} catch (Exception e) {
			e.printStackTrace();
			mes = e.toString();
		}

		return mes;

	}

	@Override
	@Transactional
	public synchronized TransLoadingResultBean insertBookingEntry(TransLoadingResultBean objWholeData) throws Exception {
		boolean isAdded = false;
		String pol = null, pod = null;
		StringBuffer br = new StringBuffer();
		String   paramstr1 ="";
		int row;
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String sCurrentdate = sdf.format(new Date());
		TransLoadingResultBean rbean = new TransLoadingResultBean();

		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {

			String vesselId = objTransLoadingHeader.getVesselId();
			String voyageId = objTransLoadingHeader.getVoyageId();
			String polSeq = objTransLoadingHeader.getPolSequence();
			String podSeq = objTransLoadingHeader.getPodSequence();
			pol = objTransLoadingHeader.getPol();
			pod = objTransLoadingHeader.getPod();

			String rotationNo = "";

			List<Map<String, Object>> rotrows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_VOYAGE_ROTATION, new Object[] { voyageId, Integer.parseInt(polSeq) });

			for (Map vrow : rotrows) {
				rotationNo = checkStringData(String.valueOf(vrow.get("ROTATION_NO")));
			}

			

			int data =0;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String bookingRequestNo = "";

			String bookingDate = objTransLoadingbean.get(0).getBookReqDt();
			String transType = objTransLoadingbean.get(0).getTranshipmentType();
			String mode = "A";
			String sectorCode = "";
			String companywise = "";

			List<Map<String, Object>> secrows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_VOYAGE_SECTOR, new Object[] { voyageId });

			for (Map vrow : secrows) {
				sectorCode = checkStringData(String.valueOf(vrow.get("sector_id")));
				companywise = checkStringData(String.valueOf(vrow.get("company_wise")));
			}

//			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
//			Object[] params = new Object[] { bookingRequestNo, bookingDate, vesselId, voyageId, sectorCode, transType, mode, userId };
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { vesselId, voyageId });

			for (Map vrow : rows) {
				bookingRequestNo = checkStringData(String.valueOf(vrow.get("BOOK_REQ_ID")));
			}

			if (bookingRequestNo.isEmpty()) {
				bookingRequestNo = generateBookingRequestNo();

				jdbcTemplate
						.update(TransLoadingQueryUtil.INSERT_BOOKING_HEADER, new Object[] { bookingRequestNo, vesselId, voyageId, sectorCode, transType, mode, userId });

			}
			
			for (int i = 0; i < objTransLoadingbean.size(); i++) {

				TransLoadingBean bean = objTransLoadingbean.get(i);
				String bookingDetailId = generateBookingDetailNo(pol, pod);
				String mloName = bean.getMlo();
				String transDetailId = bean.getTransDetailId();
				int findcontainerchanges = 0;
				Integer tdlDupCnt = jdbcTemplate.queryForObject(TdrConvertQueryUtil.TS_Duplicate_count,new Object[] { transDetailId, pol,pod,bean.getFpod(),bean.getTotalTues(),bean.getWeight(),bookingRequestNo }, Integer.class);
				if(tdlDupCnt==0){
					if (mloName != null && mloName != "") {
						

						bookingDate = bean.getBookReqDt();
						transType = bean.getTranshipmentType();

						String slot = bean.getSlot();
						int m20 = bean.getM20();
						int m40 = bean.getM40();
						int m45 = bean.getM45();
						int d20 = bean.getD20();
						int d40 = bean.getD40();
						int d45 = bean.getD45();
						int r20 = bean.getR20();
						int r40 = bean.getR40();
						int oog20 = bean.getOog20();
						int oog40 = bean.getOog40();
						int ri20 = bean.getRi20();
						int ri40 = bean.getRi40();
						int mh40 = bean.getMh40();
						int dh40 = bean.getDh40();
						int rh40 = bean.getRh40();
						int di20 = bean.getDi20();
						int di40 = bean.getDi40();
						int mi20 = bean.getMi20();
						int mi40 = bean.getMi40();
						int flexi20 = bean.getFlexi20();
						int flexi40 = bean.getFlexi40();
						String special = bean.getSpecialrate();
						int totalTues = bean.getTotalTues();
						double weight = bean.getWeight();
						int oogsl = bean.getOogsl();
						String remarks = bean.getRemarks();
						int wo = bean.getWo();
						String woNum = String.valueOf(wo);
						int IM5120 = bean.getIm5120();
						int IM5140 = bean.getIm5140();
						String stack = bean.getStack();
						String inCharge = bean.getImCharge();
						String invoiceTo = bean.getInvoiceTo();
						String shipment = bean.getShipment();
						String exVoyage = bean.getExvoyageNo();
						int di45 = bean.getDi45();
						int odo20 = bean.getOdo20();
						int odo40 = bean.getOdo40();
						int oogi20 = bean.getOogi20();
						int oogi40 = bean.getOogi40();

						String shipper;
						if ("BA1000".equals(slot))
							shipper = mloName;
						else
							shipper = slot;

						String expol = bean.getPol();

						String exvoyageNo = getExvoyage(transDetailId);
					
						if (bean.getFlagname().equals("FLAG12")) {
							bean.setFlag(2);
						} else if (bean.getFlagname().equals("FLAG23")) {
							bean.setFlag(3);
						} else if (bean.getFlagname().equals("FLAG34")) {
							bean.setFlag(4);
						} else if (bean.getFlagname().equals("FLAG4F")) {
							bean.setFlag(5);
						}
					 
						if (voyageId.equals("ITT") || exvoyageNo.equals("ITT")) {
							bean.setFlag(bean.getFlag()-1);
						}
						
						if(bean.getFlag()==1){
							bean.setFlag(bean.getFlag()+1);
						}
						if (companywise.trim().equals("C0003") && checkStringData(shipment).isEmpty()) {
							shipment = "FIFO";
						}
						int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
								Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
								Types.INTEGER, Types.INTEGER, Types.VARCHAR };
						Object[] paramsDtl = new Object[] { bookingDetailId, transDetailId, bookingRequestNo, mloName, pol, pod, slot, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
								oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, totalTues, weight, oogsl, remarks + " TBL EX.VOY  " + exVoyage + " EX.POL " + expol,
								Integer.parseInt(checkIntegerData(woNum)), stack, inCharge, invoiceTo, shipment, "P", shipper, userId, Integer.parseInt(polSeq),
								Integer.parseInt(podSeq), exVoyage, flexi20, flexi40, IM5120, IM5140, special, bean.getFpod(), bean.getSubslot(),bean.getFlag(), bean.getDi45(), bean.getOdo20(),
								bean.getOdo40(), bean.getOogi20(), bean.getOogi40(),bean.getFlagname(),bean.getBillingTerms() };
						int rowDtlDir = jdbcTemplate.update(TransLoadingQueryUtil.INSERT_BOOKING_DETAIL, paramsDtl);
						
						
						UserLog userLog = userlogDao.userLogForInsert(bean, bookingDetailId+"-"+transDetailId, userId);
						auditLogDao.auditLogForInsert(bean, userLog, null);
						
						String poliso = pol;
						String podiso = pod;
						String fpodiso = bean.getFpod();

						String prevpoliso = bean.getPol();
						String prevpodiso = bean.getPot1();
						
						if((pol.matches("AEJE1|AEJE2|AEJE3|AEJE4")  ) && (checkStringData(stack).equals("MARSALINER") || checkStringData(stack).equals("TASS") || checkStringData(stack).equals("KCA") || checkStringData(stack).equals("VERESK") || checkStringData(stack).equals("PRMOC") || checkStringData(stack).equals("TGX") )
								&& "BA1000".equals(slot)){
						if (voyageId.equals("ITT")) {
							Integer tdlCnt = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_TDL_EXACT_COUNT,new Object[] { exVoyage, prevpoliso, mloName, pol, fpodiso,bean.getSubslot(),stack }, Integer.class);
							if(tdlCnt==(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40)){
								jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET pot1 ='" + pod + "',MODIFIED_BY='" + userId + "',"
										+ "MODIFIED_DATE=now() WHERE AGENT_VOYAGE_NUMBER=? and origin_port=?  and  MLO=? and (pot1::text) =  (?) and DISTINATION_PORT=?  and (book_dtl_id is null or book_dtl_id ='') and shipment_term='TBL'   and get_company(null_or_empty(sub_slot,'BA1000'))=? and line_code=?  ",
										new Object[] { exVoyage, prevpoliso, mloName, pol, fpodiso,bean.getSubslot(),stack });
							}else{
								jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET pot1 ='" + pod + "',MODIFIED_BY='" + userId + "',"
										+ "MODIFIED_DATE=now() WHERE AGENT_VOYAGE_NUMBER=? and origin_port=?  and  MLO=? and get_port_iso(pot1::text) =  get_port_iso(?) and DISTINATION_PORT=?  and (book_dtl_id is null or book_dtl_id ='') and shipment_term='TBL'   and get_company(null_or_empty(sub_slot,'BA1000'))=? and line_code=? ",
										new Object[] { exVoyage, prevpoliso, mloName, pol, fpodiso,bean.getSubslot(),stack });	
							}
						}
						
						if (!voyageId.equals("ITT")) {
							String agencycode="19447";
							if(checkStringData(stack).equals("TASS")){
								agencycode="T0093";
							}
							
							if(checkStringData(stack).equals("MARSALINER")){
								agencycode="46202";
							}
							
							if(checkStringData(stack).equals("KCA")){
								agencycode="V0002";
							}
							if(checkStringData(stack).equals("TGX")){
								agencycode="A0001";
							}
							if(checkStringData(stack).equals("MARSALINER") || checkStringData(stack).equals("TASS") || checkStringData(stack).equals("KCA") || checkStringData(stack).equals("VERESK") || checkStringData(stack).equals("PRMOC") || checkStringData(stack).equals("TGX") 
//											&& (checkStringData(pol).equals("KWSWK") || checkStringData(pol).equals("SADMM") 
//									|| checkStringData(pol).equals("BHBAH") || checkStringData(pol).equals("ADANI") || checkStringData(pol).equals("IMICT") || checkStringData(pol).equals("IJNPT") 
//									|| checkStringData(pol).equals("GTI") || checkStringData(pol).equals("NSIGT") || checkStringData(pol).equals("NSICT") || checkStringData(pol).equals("BMCT") 
//									|| checkStringData(pol).equals("ICT") || checkStringData(pol).equals("UQR") || checkStringData(pol).equals("BMT") || checkStringData(pol).equals("IQBGT") 
//									|| checkStringData(pol).equals("IQSJ") || checkStringData(pol).equals("INHZA"))
											){
							
								Integer tdlCnt = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_TDL_EXACT_COUNT,new Object[] { exVoyage, prevpoliso, mloName, pol, fpodiso,bean.getSubslot(),stack }, Integer.class);
								if(tdlCnt==(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40)){
									data = jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET BOOK_DTL_ID ='" + bookingDetailId + "',CURR_VESSEL='" + vesselId + "'," + "CURR_VOYAGE='"
											+ voyageId + "',CURR_ROTATION='" + rotationNo + "',MODIFIED_BY='" + userId + "',"
											+ "MODIFIED_DATE=now(),line_code='"+stack+"',voyage_agent_code='"+agencycode+"' WHERE AGENT_VOYAGE_NUMBER=? and origin_port=?  and  MLO=? and (pot1::text) =  (?) and DISTINATION_PORT=?  and (book_dtl_id is null or book_dtl_id ='') and shipment_term='TBL'  and get_company(null_or_empty(sub_slot,'BA1000'))=? and line_code=? ",
											new Object[] { exVoyage, prevpoliso, mloName, pol, fpodiso,bean.getSubslot(),stack });
								}else{
									data = jdbcTemplate.update("UPDATE TRANS_DISCHARGE_LOAD SET BOOK_DTL_ID ='" + bookingDetailId + "',CURR_VESSEL='" + vesselId + "'," + "CURR_VOYAGE='"
											+ voyageId + "',CURR_ROTATION='" + rotationNo + "',MODIFIED_BY='" + userId + "',"
											+ "MODIFIED_DATE=now(),line_code='"+stack+"',voyage_agent_code='"+agencycode+"' WHERE AGENT_VOYAGE_NUMBER=? and origin_port=?  and  MLO=? and get_port_iso(pot1::text) =  get_port_iso(?) and DISTINATION_PORT=?  and (book_dtl_id is null or book_dtl_id ='') and shipment_term='TBL'  and get_company(null_or_empty(sub_slot,'BA1000'))=? and line_code=? ",
											new Object[] { exVoyage, prevpoliso, mloName, pol, fpodiso,bean.getSubslot(),stack });
									if(br.indexOf(bookingDetailId)<0){
										if (i > 0) {
											br.append(",");
										}
										br.append(bookingDetailId);
									}
								}
							
							}
						}
						}
						

						
						List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.FIND_BOOKING_CRE_ALL_CONTAINERS, new Object[] { transDetailId,transDetailId});

						for (Map drow : drows) {
							findcontainerchanges = Integer.parseInt(String.valueOf(drow.get("countdata")));
						}
//						System.out.println(findcontainerchanges);
						
						/*if((pol.equals("AEJE1") || pol.equals("AEJE2") || pol.equals("AEJE3")) && checkStringData(stack).equals("VERESK")){
							findcontainerchanges=0;
						}*/

						if (findcontainerchanges > 0) {
							if (i > 0) {
								br.append(",");
							}
							if(br.indexOf(bookingDetailId)<0){
								br.append(bookingDetailId);	
							}
							
						} else {
							String bl_no=getBillNoForTrans(transDetailId);
							
							String slothdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);

							String INSERT_INTO_SLOT_HDR = "INSERT INTO SLOT_MSG_HDR (SLOT_MSG_ID, SLOT_MSG_DT, VESSEL_ID, VOYAGE_NO, PORT, SAILING_DT,CREATED_BY, CREATED_DT)"
									+ " VALUES(" + "	'" + slothdr + "',now(),'" + vesselId + "','" + voyageId + "','" + pol + "','" + sCurrentdate + "','" + userId + "',now())";
//							System.out.println(INSERT_INTO_SLOT_HDR);
							
							String checkslot="select count(*) from SLOT_MSG_DTL where SLOT_MSG_ID in "
									+ "(select SLOT_MSG_ID from SLOT_MSG_HDR where VOYAGE_NO=? and PORT=?)"
									+ " and mlo_code=? and pol=? and pod=? and POL_SEQ=? and  FPOD =? ";
							
							int dataexists = jdbcTemplate.queryForObject(checkslot,new Object[]{bean.getTranshipvoyage(), bean.getPol(), 
									mloName, prevpoliso, prevpodiso, String.valueOf(bean.getPo1seq()), fpodiso }, Integer.class);
							String INSERT_INTO_SLOT_DTL = "";
							if(dataexists>0){
								INSERT_INTO_SLOT_DTL = "INSERT INTO SLOT_MSG_DTL (SLOT_MSG_DTL_ID, SLOT_MSG_ID, MLO_CODE,SLOT, STOWAGE, CONTAINER_NO, SLOT_SIZE, POL, POD, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
										+ "FPOD, REMARKS,POL_SEQ,SETTING,stack_type,is_dpa,subslot,book_dtl_id,is_trans) select 'SMD'|| nextval('SLOT_MSG_DTL_SEQ') as seq  ,?, ?,?, "
										+ "STOWAGE, CONTAINER_NO, SLOT_SIZE, ?, ?, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
										+ "?, REMARKS,?,SETTING,?,'N',SIMCOMPANYCODE(?),?,'Y' from SLOT_MSG_DTL where SLOT_MSG_ID in "
										+ "(select SLOT_MSG_ID from SLOT_MSG_HDR where VOYAGE_NO=? and PORT=?)"
										+ " and mlo_code=? and pol=? and pod=? and POL_SEQ=? and FPOD=? and subslot=SIMCOMPANYCODE(?) and SLOT=?";
							}else{
								INSERT_INTO_SLOT_DTL = "INSERT INTO SLOT_MSG_DTL (SLOT_MSG_DTL_ID, SLOT_MSG_ID, MLO_CODE,SLOT, STOWAGE, CONTAINER_NO, SLOT_SIZE, POL, POD, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
										+ "FPOD, REMARKS,POL_SEQ,SETTING,stack_type,is_dpa,subslot,book_dtl_id,is_trans) select 'SMD'|| nextval('SLOT_MSG_DTL_SEQ') as seq  ,?, ?,?, "
										+ "STOWAGE, CONTAINER_NO, SLOT_SIZE, ?, ?, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
										+ "?, REMARKS,?,SETTING,?,'N',SIMCOMPANYCODE(?),?,'Y' from SLOT_MSG_DTL where SLOT_MSG_ID in "
										+ "(select SLOT_MSG_ID from SLOT_MSG_HDR where VOYAGE_NO=? and PORT=?)"
										+ " and mlo_code=? and pol=? and pod=? and POL_SEQ=? and get_port_iso(FPOD)=get_port_iso(?) and subslot=SIMCOMPANYCODE(?) and SLOT=?";
							}
							
							  
							
//							System.out.println("INSERT_INTO_SLOT_DTL" + INSERT_INTO_SLOT_DTL + "--" + slothdr + "," + poliso + "," + podiso + "," + polSeq + "," + voyageId + ","
//									+ bean.getPol() + "," + fpodiso+","+bean.getSubslot()+","+slot);
							if((pol.matches("AEJE1|AEJE2|AEJE3|AEJE4")  ) && (checkStringData(stack).equals("MARSALINER") || checkStringData(stack).equals("TASS") || checkStringData(stack).equals("VERESK") || checkStringData(stack).equals("TGX") )  ){
								INSERT_INTO_SLOT_DTL=INSERT_INTO_SLOT_DTL+"	and container_no in (select container_no||check_digit from trans_discharge_load where book_dtl_id='"+bookingDetailId+"')";
							
							}
							String bl_nocon="";
							if(!checkStringData(bl_no).isEmpty())
							{
								bl_nocon=" and container_no in (select container_no from slot_msg_dtl where bill_no='"+bl_no+"')";
							}
//							System.out.println(bl_nocon);
							jdbcTemplate.update(INSERT_INTO_SLOT_HDR, new Object[] {});
							jdbcTemplate.update(INSERT_INTO_SLOT_DTL+bl_nocon, new Object[] { slothdr, mloName, slot, poliso, podiso, fpodiso, polSeq, stack, bean.getSubslot(),
									bookingDetailId, bean.getTranshipvoyage(), bean.getPol(), mloName, prevpoliso, prevpodiso, String.valueOf(bean.getPo1seq()), fpodiso, bean.getSubslot(),slot});

							if((pol.matches("AEJE1|AEJE2|AEJE3|AEJE4")  ) && (checkStringData(stack).equals("MARSALINER") || checkStringData(stack).equals("TASS") || checkStringData(stack).equals("VERESK") || checkStringData(stack).equals("TGX") )){
							//	INSERT_INTO_SLOT_DTL=INSERT_INTO_SLOT_DTL+"	and container_no in (select container_no||check_digit from trans_discharge_load where book_dtl_id='"+bookingDetailId+"')";
								
								jdbcTemplate.update(TdrConvertQueryUtil.RE_UPDATE_DATA, new Object[] { voyageId, 
										pol,podiso, mloName });
							}
						}

					}
					if (voyageId.equals("ITT")) {					 
							jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BOOKING_DEATILS, new Object[] { bean.getFlag(), bookingDetailId });			
							String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + bean.getFlagname() + " = ?  where TRANSHIPMENT_DTL_ID = ?";
							jdbcTemplate.update(updateFlag, new Object[] {1, transDetailId });

					 
					}else{	
						int compcount=1;
						if (findcontainerchanges > 0) {
							compcount=0;
						}
						int partialassign = jdbcTemplate.queryForObject(TransLoadingQueryUtil.check_partial,new Object[]{bean.getFlag()+"" ,transDetailId}, Integer.class);
						if(partialassign!=0){
							compcount=0;
						}else{
							compcount=1;
						}
						jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BOOKING_DEATILS, new Object[] { bean.getFlag(), bookingDetailId });
						String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + bean.getFlagname() + " = ?  where TRANSHIPMENT_DTL_ID = ?";
						jdbcTemplate.update(updateFlag, new Object[] {compcount, transDetailId });
					 
						
						
					}
					if (data > 0) {
						try{
							data =  0;
							generateTransSummaryForMail(bookingDetailId);
						}catch(Exception e){
							e.printStackTrace();
						}
					}else if(!pol.contains("JEA") && !pod.contains("JEA")) {
						///For non JEA T/s cases///
						try {
							generateTransSummaryForMailNonTbl(bookingDetailId);
						}catch(Exception e){
							e.printStackTrace();
						}
					}
					StringBuffer sb1 = new StringBuffer();
					
					sb1.append("'"+bookingDetailId+"',");
					paramstr1 = sb1.toString();
					
					if (paramstr1.endsWith(",")) {
						paramstr1 = paramstr1.substring(0, paramstr1.length() - 1);
					}
				}
 
			}
			rbean.setLoadingIds(br.toString()); 
			rbean.setBookingdtlIdforSync(paramstr1.toString()); 

			// }
		} catch (Exception e) {
			e.printStackTrace();

		}

		return rbean;
	}

	public List<Map<String, Object>> getMailTransSummary(String columnname, String bookingdetail) {
		List<TransSummaryBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String wherecond = " AND " + columnname + " in (" + bookingdetail + ")";
			rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.GET_MAIL_DATA + wherecond+" order by tb.book_dtl_id desc ", new Object[] {});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	public List<Map<String, Object>> getMailTransSummaryNonTbl(String columnname, String bookingdetail) {
		List<TransSummaryBean> list = new ArrayList<>();
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String wherecond = "where  b.book_dtl_id=" + bookingdetail ;
			rows = jdbcTemplate.queryForList(TransSummaryQueryUtil.NON_TBL_TS_DATA + wherecond , new Object[] {});

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	public String  getBillNoForTrans(String transDetail) { 
		String blno="";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String query="select count(*) count,bill_no from slot_msg_dtl where bill_no in ( "
					+ "select bl_no from bill_of_lading_hdr where loading_no in "
					+ " (select loading_id from loading_summary where book_dtl_id in (select booking_req_dtl_id from transhipment_request_detail where transhipment_dtl_id =?))) "
					+ " group by bill_no";
			 
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {transDetail});
			for (Map row : rows) {
				blno=checkStringData(String.valueOf(row.get("bill_no")));
				int count=Integer.parseInt(String.valueOf(row.get("count")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return blno;
	}
	
	
	public String generateTransSummaryForMail(String loadId) throws Exception {
		StringBuffer sb = new StringBuffer();
		try {
			String desport = "";
			String originport = "";
			String pol = "";
			List<Map<String, Object>> rowdb = getMailTransSummary("T.BOOK_DTL_ID", "'" + loadId + "'");

			String data = TransModuleMailFormat.generateTransSummaryForMail(rowdb);
			sb.append("<html><body>");
			int i = 0;
			for (Map rows : rowdb) {
				if (i == 0) {

					String agentvoyage = checkStringData(String.valueOf(rows.get("AGENT_VOYAGE_NUMBER")));
					if (agentvoyage.indexOf("-") != -1) {
						String arr[] = agentvoyage.split("-");
						agentvoyage = arr[1];
					}

					String curragentvoyage = checkStringData(String.valueOf(rows.get("CURR_VOYAGE")));
					String currenctvessel = "";
					if (curragentvoyage.indexOf("-") != -1) {
						String arr[] = curragentvoyage.split("-");
						curragentvoyage = arr[1];
						currenctvessel = arr[0];
					}
					desport = checkStringData(String.valueOf(rows.get("DISTINATION_PORT")));
					originport = checkStringData(String.valueOf(rows.get("ORIGIN_PORT")));
					pol = checkStringData(String.valueOf(rows.get("outbound_pol")));
				}
			}

			String cust = originport + "','" + desport;
			String emailId = getAgentEmailId(cust);
			//String emailId = "arockiaraj@paragondynamics.in";
			
			  String bookingAgentEmail = objTransSummaryDAO.getBookingAgentEmailId("T.BOOK_DTL_ID",loadId);
			  
			  if(!bookingAgentEmail.equals("")){
				  emailId = emailId +","+ bookingAgentEmail; 
			  }
			  if("CICT".equals(originport) || "JCT".equals(originport) || "SAGT".equals(originport) 
					  || "CICT".equals(desport) || "JCT".equals(desport) || "SAGT".equals(desport)){
				  emailId = emailId +",oshadie@gfslanka.com"; 
			  }
			  
			  if(originport.startsWith("MY") || pol.startsWith("MY") || desport.startsWith("MY") ) {
					emailId = emailId+",appsupport@marsaocean.com";
				}
				else if(originport.startsWith("CN") || pol.startsWith("CN") || desport.startsWith("CN") ) {
					emailId = emailId+",appsupport@marsaocean.com";
				}
				else if(originport.startsWith("TH") || pol.startsWith("TH") || desport.startsWith("TH") ) {
					emailId = emailId+",appsupport@marsaocean.com";
				}
			  
			if(rowdb!=null && !rowdb.isEmpty()) {
				TransModuleMailFormat.sendMail(emailId, data);	
			}

		} catch (Exception e) {

			throw e;
		}

		return sb.toString();

	}
	
	public String generateTransSummaryForMailNonTbl(String loadId) throws Exception {
		StringBuffer sb = new StringBuffer();
		try {
			String desport = "",pol="";
			String originport = "";
			List<Map<String, Object>> rowdb = getMailTransSummaryNonTbl("T.BOOK_DTL_ID", "'" + loadId + "'");
			String data = TransModuleMailFormat.generateTransSummaryForMailNonTBL(rowdb);
			sb.append("<html><body>");
			int i = 0;
			for (Map rows : rowdb) {
				if (i == 0) {

					String agentvoyage = checkStringData(String.valueOf(rows.get("AGENT_VOYAGE_NUMBER")));
					if (agentvoyage.indexOf("-") != -1) {
						String arr[] = agentvoyage.split("-");
						agentvoyage = arr[1];
					}

					String curragentvoyage = checkStringData(String.valueOf(rows.get("CURR_VOYAGE")));
					String currenctvessel = "";
					if (curragentvoyage.indexOf("-") != -1) {
						String arr[] = curragentvoyage.split("-");
						curragentvoyage = arr[1];
						currenctvessel = arr[0];
					}
					desport = checkStringData(String.valueOf(rows.get("DISTINATION_PORT")));
					originport = checkStringData(String.valueOf(rows.get("ORIGIN_PORT")));
					pol = checkStringData(String.valueOf(rows.get("outbound_pol")));
				}
			}

			String cust = originport + "','" + desport+ "','" +pol;
			String emailId = "";
			
//			  String bookingAgentEmail = objTransSummaryDAO.getBookingAgentEmailId("T.BOOK_DTL_ID",loadId);
			  
//			  if(!bookingAgentEmail.equals("")){
//				  emailId = emailId +","+ bookingAgentEmail; 
//			  }
			if(originport.startsWith("MY") || pol.startsWith("MY") || desport.startsWith("MY") ) {
				emailId = emailId+",appsupport@marsaocean.com";
			}
			else if(originport.startsWith("CN") || pol.startsWith("CN") || desport.startsWith("CN") ) {
				emailId = emailId+",appsupport@marsaocean.com";
			}
			else if(originport.startsWith("TH") || pol.startsWith("TH") || desport.startsWith("TH") ) {
				emailId = emailId+",appsupport@marsaocean.com";
			}else {
				emailId = emailId+getAgentEmailId(cust);
			}
			  if("CICT".equals(originport) || "JCT".equals(originport) || "SAGT".equals(originport) 
					  || "CICT".equals(desport) || "JCT".equals(desport) || "SAGT".equals(desport)){
				  emailId = emailId +",appsupport@marsaocean.com"; 
			  }
			  
			  if(rowdb!=null && !rowdb.isEmpty()) {
				  TransModuleMailFormat.sendMail(emailId, data);
			  }

		} catch (Exception e) {

			throw e;
		}

		return sb.toString();

	}

	public String getAgentEmailId(String findemail) {
		String emails = "appsupport@marsaocean.com";
		try {
			String custemail = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_CUST_EMAIL + "('" + findemail + "')", new Object[] {});

			for (Map row : rows) {
				custemail = checkStringData(String.valueOf(row.get("MLO_FINANCE_EMAIL")));
			}
//			System.out.println("custemail" + custemail);

			if (!checkStringData(custemail).isEmpty()) {
				emails = emails + "," + custemail;
			}
//			System.out.println("emails" + emails);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return emails;
	}

	public boolean sendMail(String mail, String values) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = mail;

			if (!checkStringData(toAdd).isEmpty() && checkStringData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject("TRANSHIPMENT DETAILS");
			email.setBodyHtml(values);

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	@Override
	public List<TransLoadingBean> getRequestSlotMsgData(String bookingdtlId) {

		List<TransLoadingBean> list = new ArrayList<>();
		try {
			String[] data = new String[110];
			data[0] = bookingdtlId;
			if (bookingdtlId.indexOf(",") != -1) {
				data = bookingdtlId.split(",");
			}
//			System.out.println(bookingdtlId);
			for (int i = 0; i < data.length; i++) {
				if (!checkStringData(data[i]).isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//					System.out.println(TransLoadingQueryUtil.GET_REQUEST_DATA + "--" + data[i]);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_REQUEST_DATA, new Object[] { data[i] });
					for (Map<String, Object> drow : rows) {
						TransLoadingBean bean = new TransLoadingBean();
						bean.setVesselId(checkStringData(String.valueOf(drow.get("vesselId")).trim()));
						bean.setVoyageNo(checkStringData(String.valueOf(drow.get("voyageid")).trim()));
						bean.setMlo(checkStringData(String.valueOf(drow.get("MLO")).trim()));
						bean.setMloshort(checkStringData(String.valueOf(drow.get("mloshort")).trim()));
						bean.setPol(checkStringData(String.valueOf(drow.get("LPOL")).trim()));
						bean.setPod(checkStringData(String.valueOf(drow.get("LPOD")).trim()));
						bean.setFpod(checkStringData(String.valueOf(drow.get("LFPOD")).trim()));
						bean.setPo1seq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("POLSEQ")).trim())));
						bean.setM20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M20")))));
						bean.setM40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M40")))));
						bean.setM45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M45")))));
						bean.setD20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D20")))));
						bean.setD40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D40")))));
						bean.setD45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D45")))));
						bean.setR20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R20")))));
						bean.setR40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R40")))));
						bean.setOog20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog20")))));
						bean.setOog40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog40")))));
						bean.setRi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri20")))));
						bean.setRi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri40")))));
						bean.setMh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mh40")))));
						bean.setDh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Dh40")))));
						bean.setRh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Rh40")))));
						bean.setDi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di20")))));
						bean.setDi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di40")))));
						bean.setMi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi20")))));
						bean.setMi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi40")))));
						bean.setTotalTues(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("total_teus")))));
						bean.setStack(checkStringData(String.valueOf(drow.get("STACK")).trim()));
						bean.setSlot(checkStringData(String.valueOf(drow.get("SLOT")).trim()));
						bean.setTpol(checkStringData(String.valueOf(drow.get("firstpol")).trim()));
						bean.setTpod(checkStringData(String.valueOf(drow.get("firstpod")).trim()));
						bean.setTpolIso(checkStringData(String.valueOf(drow.get("firstpol")).trim()));
						bean.setTpodIso(checkStringData(String.valueOf(drow.get("firstpod")).trim()));
						bean.setTvesselId(checkStringData(String.valueOf(drow.get("firstvessel")).trim()));
						bean.setTvoygaeId(checkStringData(String.valueOf(drow.get("firstVoyage")).trim()));
						bean.setTpolseq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("firstpolseq")).trim())));
						bean.setTeus20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("tues20")).trim())));
						bean.setTeus40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("teus40")).trim())));
						bean.setTotalcontainers(bean.getTeus20() + bean.getTeus40());
						bean.setBookingDetailId(checkStringData(String.valueOf(data[i])));
						bean.setSubslot(checkStringData(String.valueOf(drow.get("subslot")).trim()));
						List<TransLoadingBean> slot = new ArrayList<>();
						List<Map<String, Object>> srows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_CONTAINER_DATA,
								new Object[] { bean.getTvesselId(), bean.getTvoygaeId(), checkStringData(String.valueOf(drow.get("firstpol")).trim()),
										checkStringData(String.valueOf(drow.get("firstpod")).trim()), checkStringData(String.valueOf(drow.get("firstfpod")).trim()), bean.getMlo(),
										bean.getTpolseq(),bean.getSlot(),bean.getSubslot() });

						for (Map<String, Object> sdrow : srows) {
							TransLoadingBean sbean = new TransLoadingBean();
							sbean.setContainerNo(checkStringData(String.valueOf(sdrow.get("CONTAINER_NO"))));
							sbean.setSize(checkStringData(String.valueOf(sdrow.get("SLOT_SIZE"))));
							sbean.setPol(checkStringData(String.valueOf(bean.getTpolIso())));
							sbean.setPod(checkStringData(String.valueOf(bean.getTpodIso())));
							sbean.setStack(checkStringData(String.valueOf(sdrow.get("STACK_TYPE"))));
							sbean.setMloshort(checkStringData(String.valueOf(bean.getMloshort())));

							slot.add(sbean);
						}
						if (slot.size() > 0) {
							bean.setSlotList(slot);

							list.add(bean);
						}

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	@Override
	public List<TransLoadingBean> getSlotMsgData(String bookingdtlId) {
		List<TransLoadingBean> list = new ArrayList<>();
		try {
			String[] data = new String[110];
			data[0] = bookingdtlId;
			if (bookingdtlId.indexOf(",") != -1) {
				data = bookingdtlId.split(",");
			}
//			System.out.println(bookingdtlId);
			for (int i = 0; i < data.length; i++) {
				if (!checkStringData(data[i]).isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//					System.out.println(TransLoadingQueryUtil.GET_BOOKING_DATA + "--" + data[i]);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_BOOKING_DATA, new Object[] { data[i] });
					for (Map<String, Object> drow : rows) {
						TransLoadingBean bean = new TransLoadingBean();
						bean.setVesselId(checkStringData(String.valueOf(drow.get("vesselId")).trim()));
						bean.setVoyageNo(checkStringData(String.valueOf(drow.get("voyageid")).trim()));
						bean.setMlo(checkStringData(String.valueOf(drow.get("MLO")).trim()));
						bean.setMloshort(checkStringData(String.valueOf(drow.get("mloshort")).trim()));
						bean.setPol(checkStringData(String.valueOf(drow.get("LPOL")).trim()));
						bean.setPod(checkStringData(String.valueOf(drow.get("LPOD")).trim()));
						bean.setFpod(checkStringData(String.valueOf(drow.get("LFPOD")).trim()));
						bean.setPo1seq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("POLSEQ")).trim())));
						bean.setM20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M20")))));
						bean.setM40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M40")))));
						bean.setM45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M45")))));
						bean.setD20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D20")))));
						bean.setD40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D40")))));
						bean.setD45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D45")))));
						bean.setR20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R20")))));
						bean.setR40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R40")))));
						bean.setOog20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog20")))));
						bean.setOog40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog40")))));
						bean.setRi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri20")))));
						bean.setRi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri40")))));
						bean.setMh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mh40")))));
						bean.setDh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Dh40")))));
						bean.setRh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Rh40")))));
						bean.setDi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di20")))));
						bean.setDi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di40")))));
						bean.setMi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi20")))));
						bean.setMi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi40")))));
						bean.setTotalTues(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("total_teus")))));
						bean.setStack(checkStringData(String.valueOf(drow.get("STACK")).trim()));
						bean.setSlot(checkStringData(String.valueOf(drow.get("SLOT")).trim()));
						bean.setTpol(checkStringData(String.valueOf(drow.get("firstpol")).trim()));
						bean.setTpod(checkStringData(String.valueOf(drow.get("firstpod")).trim()));
						bean.setTpolIso(checkStringData(String.valueOf(drow.get("firstpol")).trim()));
						bean.setTpodIso(checkStringData(String.valueOf(drow.get("firstpod")).trim()));
						bean.setTvesselId(checkStringData(String.valueOf(drow.get("firstvessel")).trim()));
						bean.setTvoygaeId(checkStringData(String.valueOf(drow.get("firstVoyage")).trim()));
						bean.setTpolseq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("firstpolseq")).trim())));
						bean.setTeus20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("tues20")).trim())));
						bean.setTeus40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("teus40")).trim())));
						bean.setSubslot(checkStringData(String.valueOf(drow.get("subslot")).trim()));
						bean.setRemarks(checkStringData(String.valueOf(drow.get("remarks")).trim()));
						bean.setTotalcontainers(bean.getTeus20() + bean.getTeus40());
						
						bean.setBookingDetailId(data[i]);
						List<TransLoadingBean> slot = new ArrayList<>();
						List<Map<String, Object>> srows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_CONTAINER_DATA,
								new Object[] { bean.getTvesselId(), bean.getTvoygaeId(), checkStringData(String.valueOf(drow.get("firstpol")).trim()),
										checkStringData(String.valueOf(drow.get("firstpod")).trim()), checkStringData(String.valueOf(drow.get("firstfpod")).trim()), bean.getMlo(),
										String.valueOf(bean.getTpolseq()),bean.getSlot(),bean.getSubslot() });
						if(srows!=null && srows.size()==0 ) {
							srows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_CONTAINER_DATA_ISO,
									new Object[] { bean.getTvesselId(), bean.getTvoygaeId(), checkStringData(String.valueOf(drow.get("firstpol")).trim()),
											checkStringData(String.valueOf(drow.get("firstpod")).trim()), checkStringData(String.valueOf(drow.get("firstfpod")).trim()), bean.getMlo(),
											String.valueOf(bean.getTpolseq()),bean.getSlot(),bean.getSubslot() });
//							if(srows!=null && srows.size()==0 && checkStringData(String.valueOf(drow.get("firstpod")).trim()).contains("JEA")) {
//								srows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_CONTAINER_DATA_JEA_ISO,
//										new Object[] { bean.getTvesselId(), bean.getTvoygaeId(), checkStringData(String.valueOf(drow.get("firstpol")).trim()),
//												checkStringData(String.valueOf(drow.get("firstpod")).trim()), checkStringData(String.valueOf(drow.get("firstfpod")).trim()), bean.getMlo(),
//												String.valueOf(bean.getTpolseq()),bean.getSlot(),bean.getSubslot() });
//							}
						}
						for (Map<String, Object> sdrow : srows) {
							TransLoadingBean sbean = new TransLoadingBean();
							sbean.setContainerNo(checkStringData(String.valueOf(sdrow.get("CONTAINER_NO"))));
							sbean.setSize(checkStringData(String.valueOf(sdrow.get("SLOT_SIZE"))));
							sbean.setPol(checkStringData(String.valueOf(drow.get("LPOL")).trim()));
							sbean.setPod(checkStringData(String.valueOf(drow.get("LPOD")).trim()));
							sbean.setStack(checkStringData(String.valueOf(drow.get("STACK")).trim()));
							sbean.setMloshort(checkStringData(String.valueOf(bean.getMloshort())));
							sbean.setId(checkStringData(String.valueOf(sdrow.get("slot_msg_dtl_id")).trim()));
//							System.out.println(sbean.getId());
							slot.add(sbean);
						}
						if (slot.size() > 0) {
							bean.setSlotList(slot);

							list.add(bean);
						}

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public List<TransLoadingBean> getHoldContainerData(String bookingdtlId) {
		List<TransLoadingBean> list = new ArrayList<>();
		try {
		 
// 					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
 					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_BOOKING_DATA, new Object[] { bookingdtlId });
					for (Map<String, Object> drow : rows) {
						TransLoadingBean bean = new TransLoadingBean();
						bean.setVesselId(checkStringData(String.valueOf(drow.get("vesselId")).trim()));
						bean.setVoyageNo(checkStringData(String.valueOf(drow.get("voyageid")).trim()));
						bean.setMlo(checkStringData(String.valueOf(drow.get("MLO")).trim()));
						bean.setMloshort(checkStringData(String.valueOf(drow.get("mloshort")).trim()));
						bean.setPol(checkStringData(String.valueOf(drow.get("LPOL")).trim()));
						bean.setPod(checkStringData(String.valueOf(drow.get("LPOD")).trim()));
						bean.setFpod(checkStringData(String.valueOf(drow.get("LFPOD")).trim()));
						bean.setPo1seq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("POLSEQ")).trim())));
						bean.setM20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M20")))));
						bean.setM40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M40")))));
						bean.setM45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("M45")))));
						bean.setD20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D20")))));
						bean.setD40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D40")))));
						bean.setD45(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("D45")))));
						bean.setR20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R20")))));
						bean.setR40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("R40")))));
						bean.setOog20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog20")))));
						bean.setOog40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Oog40")))));
						bean.setRi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri20")))));
						bean.setRi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Ri40")))));
						bean.setMh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mh40")))));
						bean.setDh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Dh40")))));
						bean.setRh40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Rh40")))));
						bean.setDi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di20")))));
						bean.setDi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Di40")))));
						bean.setMi20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi20")))));
						bean.setMi40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("Mi40")))));
						bean.setTotalTues(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("total_teus")))));
						bean.setStack(checkStringData(String.valueOf(drow.get("STACK")).trim()));
						bean.setSlot(checkStringData(String.valueOf(drow.get("SLOT")).trim()));
						bean.setTpol(checkStringData(String.valueOf(drow.get("firstpol")).trim()));
						bean.setTpod(checkStringData(String.valueOf(drow.get("firstpod")).trim()));
						bean.setTpolIso(checkStringData(String.valueOf(drow.get("firstpol")).trim()));
						bean.setTpodIso(checkStringData(String.valueOf(drow.get("firstpod")).trim()));
						bean.setTvesselId(checkStringData(String.valueOf(drow.get("firstvessel")).trim()));
						bean.setTvoygaeId(checkStringData(String.valueOf(drow.get("firstVoyage")).trim()));
						bean.setTpolseq(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("firstpolseq")).trim())));
						bean.setTeus20(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("tues20")).trim())));
						bean.setTeus40(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("teus40")).trim())));
						bean.setSubslot(checkStringData(String.valueOf(drow.get("subslot")).trim()));
						bean.setTransDetailId(checkStringData(String.valueOf(drow.get("TRANSHIPMENT_DTL_ID")).trim()));
						bean.setTransflag(checkStringData(String.valueOf(drow.get("trans_flag")).trim()));
						bean.setFlag12(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("flag12")).trim())));
						bean.setFlag23(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("flag23")).trim())));
						bean.setFlag34(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("flag34")).trim())));
						bean.setFlag4f(Integer.valueOf(checkIntegerData(String.valueOf(drow.get("flag4f")).trim())));
						int count=0;
						if(checkStringData(bean.getTransflag()).toUpperCase().equals("FLAG12") &&  bean.getFlag23()!=6){
							count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_NEXT_LEG,new Object[]{bean.getTransDetailId(),"FLAG23"}, Integer.class);
						}else if(checkStringData(bean.getTransflag()).toUpperCase().equals("FLAG12") &&  bean.getFlag34()!=6){
							count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_NEXT_LEG,new Object[]{bean.getTransDetailId(),"FLAG34"}, Integer.class);
						}else if(checkStringData(bean.getTransflag()).toUpperCase().equals("FLAG12") &&  bean.getFlag4f()!=6){
							count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_NEXT_LEG,new Object[]{bean.getTransDetailId(),"FLAG4F"}, Integer.class);
						}else if(checkStringData(bean.getTransflag()).toUpperCase().equals("FLAG23") &&  bean.getFlag34()!=6){
							count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_NEXT_LEG,new Object[]{bean.getTransDetailId(),"FLAG34"}, Integer.class);
						}else if(checkStringData(bean.getTransflag()).toUpperCase().equals("FLAG23") &&  bean.getFlag4f()!=6){
							count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_NEXT_LEG,new Object[]{bean.getTransDetailId(),"FLAG4F"}, Integer.class);
						}else if(checkStringData(bean.getTransflag()).toUpperCase().equals("FLAG34") &&  bean.getFlag4f()!=6){
							count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_NEXT_LEG,new Object[]{bean.getTransDetailId(),"FLAG4F"}, Integer.class);
						}
						bean.setNextvoyageAss(count);
						
						bean.setTotalcontainers(bean.getTeus20() + bean.getTeus40());
						
						bean.setBookingDetailId(bookingdtlId);
						List<TransLoadingBean> slot = new ArrayList<>();
						List<Map<String, Object>> srows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_CONTAINER_DATA_TO_HOLD,
								new Object[] {bookingdtlId});

						for (Map<String, Object> sdrow : srows) {
							TransLoadingBean sbean = new TransLoadingBean();
							sbean.setContainerNo(checkStringData(String.valueOf(sdrow.get("CONTAINER_NO"))));
							sbean.setSize(checkStringData(String.valueOf(sdrow.get("SLOT_SIZE"))));
							sbean.setPol(checkStringData(String.valueOf(drow.get("LPOL")).trim()));
							sbean.setPod(checkStringData(String.valueOf(drow.get("LPOD")).trim()));
							sbean.setStack(checkStringData(String.valueOf(drow.get("STACK")).trim()));
							sbean.setMloshort(checkStringData(String.valueOf(bean.getMloshort())));
							sbean.setId(checkStringData(String.valueOf(sdrow.get("slot_msg_dtl_id")).trim()));
//							System.out.println(sbean.getId());
							slot.add(sbean);
						}
						if (slot.size() > 1) {
							bean.setSlotList(slot);

							list.add(bean);
						}

					}
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	@Override
	@Transactional
	public boolean holdContainer(List<TransLoadingBean> list) {
		boolean result = false;
 		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (TransLoadingBean bean : list) {
				for (TransLoadingBean sbean : bean.getSlotList()) {
					if (sbean.isSelect()) {
						jdbcTemplate.update(TransLoadingQueryUtil.DELETE_SLOT_MSG,
								new Object[] {sbean.getId()});
					}
				}
				List<Map<String, Object>> srows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_COUNT_CONT_BL,
						new Object[] {bean.getBookingDetailId()});

				for (Map<String, Object> sdrow : srows) {
					jdbcTemplate.update(TransLoadingQueryUtil.UPDATE_BOOKING_CONTAINER,
							new Object[] {sdrow.get("d20"),sdrow.get("d40"),sdrow.get("di20"),sdrow.get("di40")
							,sdrow.get("di45"),sdrow.get("r20"),sdrow.get("r40"),sdrow.get("oog20"),sdrow.get("oog40"),sdrow.get("m20")
							,sdrow.get("m40"),sdrow.get("mi20"),sdrow.get("mi40"),sdrow.get("ri20"),sdrow.get("ri40"),sdrow.get("im51_20"),sdrow.get("im51_40")
							,sdrow.get("flexi_20"),sdrow.get("flexi_40"),bean.getBookingDetailId()});
				 
					String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + bean.getTransflag() + " = ?  where TRANSHIPMENT_DTL_ID = ?";
					jdbcTemplate.update(updateFlag, new Object[] {0, bean.getTransDetailId() });
				}  
				
				String sUpdateTransDischargeQuery = "UPDATE TRANS_DISCHARGE_LOAD SET  BOOK_DTL_ID =NULL,CURR_VOYAGE=NULL,CURR_ROTATION=NULL,CURR_VESSEL=NULL,CURR_PORTSEQ=NULL,hold_but=true where  container_no||check_digit not"
						+ " in (select container_no from slot_msg_dtl where book_dtl_id in ('"+bean.getBookingDetailId()+"')) and book_dtl_id ='" + bean.getBookingDetailId() + "'";
				jdbcTemplate.update(sUpdateTransDischargeQuery);
				
				jdbcTemplate.update("update transhipment_request_detail set hold_but =true where transhipment_dtl_id=?", new Object[] { bean.getTransDetailId() });
				 
				 
				
			} 
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	@Override
	public boolean insertSlotMsg(List<TransLoadingBean> list) {
		boolean result = false;
		String slotmesshdr = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (TransLoadingBean bean : list) {
				slotmesshdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);

				String pol = bean.getPol();// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
											// new Object[] { bean.getPol() },
											// String.class);
				String pod = bean.getPod();

				
				
				
						
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				String sCurrentdate = sdf.format(new Date());
				
				jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO, new Object[] { bean.getFpod() }, String.class);
				jdbcTemplate.update(TransLoadingQueryUtil.INSERT_SLOT_HDR, new Object[] { slotmesshdr, bean.getVesselId(), bean.getVoyageNo(), bean.getPol(),sCurrentdate, userId });
				StringBuffer sb = new StringBuffer();
				for (TransLoadingBean sbean : bean.getSlotList()) {
					if (sbean.isSelect()) {
						String detail = jdbcTemplate.queryForObject(SlotMessageQueryUtil.sGetAutoGenerateDetailNumber, String.class);

						jdbcTemplate.update(TransLoadingQueryUtil.INSERT_SLOT_DTL,
								new Object[] { slotmesshdr, bean.getMlo(), sbean.getContainerNo(),

								sbean.getSize(), pol, pod, bean.getFpod(), bean.getMloshort(), bean.getPo1seq(),bean.getStack(),bean.getSubslot(), bean.getBookingDetailId(),
								//sbean.getContainerNo(), bean.getMlo(), bean.getTpolIso(),bean.getTpodIso(), bean.getFpod(), sbean.getSize() ,sbean.getTvoygaeId()
								sbean.getId()
								});
						if(sb.length()==0){
							sb.append("'"+sbean.getContainerNo()+"'");
						}else{
							sb.append(",'"+sbean.getContainerNo()+"'");
						}
					}
				}
				
				String sUpdateTransDischargeQuery = "UPDATE TRANS_DISCHARGE_LOAD SET  BOOK_DTL_ID =NULL,CURR_VOYAGE=NULL,CURR_ROTATION=NULL,CURR_VESSEL=NULL,CURR_PORTSEQ=NULL where  container_no||check_digit not in ( "+sb.toString()+") and book_dtl_id ='" + bean.getBookingDetailId() + "'";
				jdbcTemplate.update(sUpdateTransDischargeQuery);
				sUpdateTransDischargeQuery = "UPDATE TRANS_DISCHARGE_LOAD SET  BOOK_DTL_ID ='"+bean.getBookingDetailId()+"'  where AGENT_VOYAGE_NUMBER='"+bean.getTvoygaeId()+"' and origin_port='"+bean.getTpol()+"'  and  MLO='"+bean.getMlo()+"' and (pot1::text) =  ('"+bean.getPol()+"') and DISTINATION_PORT='"+bean.getFpod()+"'   and shipment_term='TBL'  and  (null_or_empty(sub_slot,'BA1000'))='"+bean.getSubslot()+"' and container_no||check_digit  in ( "+sb.toString()+") ";
				jdbcTemplate.update(sUpdateTransDischargeQuery);
				sb = new StringBuffer();
			}
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean insertReqSlotMsg(List<TransLoadingBean> list) {
		boolean result = false;
		String slotmesshdr = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (TransLoadingBean bean : list) {
				slotmesshdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);

				String pol = bean.getPol();// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
											// new Object[] { bean.getPol() },
											// String.class);
				String pod = bean.getPod();// jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_PORT_ISO,
											// new Object[] { bean.getFpod() },
											// String.class);
				jdbcTemplate.update(TransLoadingQueryUtil.INSERT_REQ_SLOT_HDR,
						new Object[] { bean.getBookingDetailId(), slotmesshdr, bean.getVesselId(), bean.getVoyageNo(), bean.getPol(), userId });
				for (TransLoadingBean sbean : bean.getSlotList()) {
					if (sbean.isSelect()) {
						String detail = jdbcTemplate.queryForObject(SlotMessageQueryUtil.sGetAutoGenerateDetailNumber, String.class);

						jdbcTemplate.update(
								TransLoadingQueryUtil.INSERT_REQ_SLOT_DTL,
								new Object[] { bean.getBookingDetailId(), slotmesshdr, bean.getMlo(), sbean.getContainerNo(),

								sbean.getSize(), pol, pod, bean.getFpod(), bean.getMloshort(), bean.getPo1seq(), bean.getSubslot(), sbean.getContainerNo(), bean.getMlo(),
										bean.getTpolIso(), bean.getTpodIso(), bean.getFpod(), sbean.getSize() });

					}
				}
			}
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public TransLoadingResultBean getpopUpData() {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		TransLoadingBean objtransbean = new TransLoadingBean();
		// List<TransLoadingResultBean> objBookingSummaries = new
		HashMap<String, ArrayList<TransLoadingBean>> transhipLoadList = new HashMap<>();
		String pol = "", pod = "";

		try {
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objtransLoading;
	}

	private String getShortName(String mloCode) {
		String mloShortName = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TransLoadingQueryUtil.MLO_SHORTNAME, new Object[] { mloCode });
			mloShortName = (String) bookingReq.get("MLO_SHORT_NAME");
		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in retreiving short name", sqle);

		}
		return mloShortName;

	}

	@Override
	public TransLoadingResultBean getvessel(@RequestParam("pol") String pol, @RequestParam("pod") String pod) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> vesselList = new ArrayList<>();

		try {UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		if((pol.matches("AEJE1|AEJE2|AEJE3|AEJE4") ) && !userId.matches("E276|E435|E332|E569|M001|E046|E403|E367")){
		
			vesselList = jdbcTemplate.query(TransLoadingQueryUtil.GET_VESSEL + " and voyage_id not in (select voyage_id from loading_summary where approved_by is not null and approved_by<>'' and (port_sequence,voyage_id,pol) in (select max(port_sequence)::text,voyage_id,from_port_id from voyage_port where from_port_id ='" + pol + "' group by voyage_id,from_port_id)  ) and pol in ('" + pol + "') order by vessel_id", new BeanPropertyRowMapper<>(
					TransLoadingBean.class), new Object[] { pod });
			}else{
			vesselList = jdbcTemplate.query(TransLoadingQueryUtil.GET_VESSEL + "   and pol in ('" + pol + "') order by vessel_id", new BeanPropertyRowMapper<>(
					TransLoadingBean.class), new Object[] { pod });
			}
//			System.out.println("query" +  TransLoadingQueryUtil.GET_VESSEL);
			int count = jdbcTemplate.queryForObject(TransLoadingQueryUtil.CHECK_PORT_ISO_POL_POD, Integer.class, new Object[] { pol, pod });
//			System.out.println("query" +  TransLoadingQueryUtil.CHECK_PORT_ISO_POL_POD);
			if (count > 0 || ((pol.equals("MYPKG")|| pol.equals("MYPKL")) && (pod.equals("MYPKG")|| pod.equals("MYPKL"))) || ((pol.equals("ADANI")|| pol.equals("IMICT")) && (pod.equals("ADANI")|| pod.equals("IMICT")))) {
				TransLoadingBean bean = new TransLoadingBean();
				bean.setId("ITT");
				bean.setText("ITT");
				vesselList.add(bean);
			}

			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public TransLoadingResultBean getDataExists(String pol, String pod) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> vesselList = new ArrayList<>();

		try {
			List<Map<String, Object>> drows = jdbcTemplate.queryForList(TransLoadingQueryUtil.GET_PORT_SAME_ISO, new Object[] { pod, pod });
			for (Map drow : drows) {
				vesselList = jdbcTemplate.query(TransLoadingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(TransLoadingBean.class),
						new Object[] { pol, drow.get("PORT_CODE") });
				if (vesselList.size() > 0) {
					resultBean.setPod(checkStringData(String.valueOf(drow.get("PORT_CODE"))));
					resultBean.setMessage(pod + " Not Available.Voyage for " + drow.get("PORT_CODE") + " Available, Do you want to proceed?");
					resultBean.setSuccess(true);
					return resultBean;
				}
			}
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public TransLoadingResultBean getvoyage(String vesselId, String pol, String pod) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> voyageList = new ArrayList<>();
		try {

			if (checkStringData(vesselId).equals("ITT")) {
				TransLoadingBean bean = new TransLoadingBean();
				bean.setId("ITT");
				bean.setText("ITT");
				voyageList.add(bean);
			} else {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				if((pol.matches("AEJE1|AEJE2|AEJE3|AEJE4") )  && !userId.matches("E276|E435|E332|E569|M001|E046|E403|E367") ){
				
					voyageList = jdbcTemplate.query(TransLoadingQueryUtil.GET_VOYAGE + " and voyage_id not in (select voyage_id from loading_summary where approved_by is not null and approved_by<>'' and (port_sequence,voyage_id,pol) in (select max(pol_seq)::text,voyage_id,pol from voyage_POL_POD_SEQ where   pod = '" + pod + "'  and pol_seq<pod_seq    group by voyage_id,pol)    and pol in ('" + pol + "') ) and pod in ('" + pod + "') order by a.voyage_id",
							new BeanPropertyRowMapper<>(TransLoadingBean.class), new Object[] { vesselId, pod });

				}else{
					voyageList = jdbcTemplate.query(TransLoadingQueryUtil.GET_VOYAGE + " and pol in ('" + pol + "') order by a.voyage_id",
							new BeanPropertyRowMapper<>(TransLoadingBean.class), new Object[] { vesselId, pod });
				}
				 
			}

			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	public String getMloId(String mloName) {

		String mloId = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_mloid, new Object[] { mloName });
			mloId = (String) bookingReq.get("mlo_code");

		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in mloCode", sqle);

		}

		return mloId;

	}

	@Override
	public TransLoadingResultBean assignVoyage(TransLoadingResultBean objWholeData, List changedList) {
		String pol = null, pod = null;
		int polSeq = 0, podSeq = 0;
		int row;

		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objWholeData;

	}

	private String getExvoyage(String pol, String transDetailId) {

		String exVoyage = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TransLoadingQueryUtil.GET_EXVOYAGE, new Object[] { pol, transDetailId });
			exVoyage = (String) bookingReq.get("voyageNo");
		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in exvoyage", sqle);

		}
		return exVoyage;

	}

	private String getExvoyage(String transDetailId) {

		String exVoyage = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TransLoadingQueryUtil.PREVIOUS_VOYAGE_ITT, new Object[] { transDetailId, transDetailId });
			exVoyage = (String) bookingReq.get("voyage_no");
		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in exvoyage", sqle);

		}
		return exVoyage;

	}

	private String getExvoyageWithoutITT(String transDetailId) {

		String exVoyage = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TransLoadingQueryUtil.PREVIOUS_EX_VOYAGE, new Object[] {  transDetailId });
			exVoyage = (String) bookingReq.get("voyage_no");
		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in exvoyage", sqle);

		}
		return exVoyage;

	}
	
	private String getExvoyageWthOutITT(String transDetailId,int flag) {

		String exVoyage = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TransLoadingQueryUtil.GET_PREVIOUS_VOYAGE, new Object[] { transDetailId,flag, transDetailId,flag });
			exVoyage = (String) bookingReq.get("voyage_no");
		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in exvoyage", sqle);

		}
		return exVoyage;

	}
	
	private String getRemarks(String transDetailId) {

		String exVoyage = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(TransLoadingQueryUtil.GET_PREVIOUS_REMARKS, new Object[] { transDetailId, transDetailId });
			exVoyage = (String) bookingReq.get("remarks");
		} catch (EmptyResultDataAccessException e) {

		} catch (Exception sqle) {
			//LOGGER.error("Error in exvoyage", sqle);

		}
		return exVoyage;

	}

	private boolean updateTransBookingChangdData(TransLoadingResultBean objWholeData, List changedList) {
		boolean isUpdated = false;
		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		try {
			for (int i = 0; i < objTransLoadingbean.size(); i++) {
			}
		} catch (Exception e) {
			e.printStackTrace();
//			System.out.println("Exception " + e);
		}
		isUpdated = true;
		if (isUpdated) {
			createNewTranshipmentForChangedList(objWholeData, changedList);
		}

		return isUpdated;
	}

	private boolean createNewTranshipmentForChangedList(TransLoadingResultBean objWholeData, List changedList) {
		boolean isChangedListCreated = false;
		boolean isAdded = false;
		DateFormat formatter;
		int row = 0, rowDtl = 0;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		List<TransLoadingBean> objchangedListbean = changedList;
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {
		} catch (Exception e) {
			e.printStackTrace();
//			System.out.println("Exception " + e);
		}

		return isChangedListCreated;

	}

	private void updateFlag(String flagName, String transDetailId) {

		String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + flagName + " = ?  where TRANSHIPMENT_DTL_ID = ?";
		jdbcTemplate.update(updateFlag, 1, transDetailId);

	}

	private boolean TransBookingEntryaspolinBooking(TransLoadingResultBean objWholeData, String transhipmentDetailId) throws ParseException {
		boolean isAdded = false;
		String pol = null, pod = null;

		int row;
		List<TransLoadingBean> objTransLoadingbean = objWholeData.getTranshipmentLoading();
		TransLoadingHeaderBean objTransLoadingHeader = objWholeData.getTranshipmentLoadingHeader();
		try {
		} catch (Exception e) {
			e.printStackTrace();
//			System.out.println("Exception " + e);
		}

		return isAdded;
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

	public String getservicecode(String serviceName) {

		String sectorCode = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_SERVICECODE + "'" + serviceName + "'");
			sectorCode = (String) bookingReq.get("sector_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in serviceCode", sqle);
		}

		return sectorCode;

	}

	public String generateTranshipmentBookingNo() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_BOOKING_REQUEST_ROWID);
			bookingRequestNoValue = (String) bookingReq.get("BookingRequestId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentRequestId", sqle);
		}
		return bookingRequestNoValue;
	}

	public String generateTranshipmentBookingDtl() {

		String bookingRequestNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_TRANSHIPMENT_DETAIL_ROWID);
			bookingRequestNoValue = (String) bookingReq.get("bookingDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentRequestId", sqle);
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

	private String generateTransIdForNewTrans() {
		String transhipmentDetailNoValue = "";

		try {
			Map bookingReq = jdbcTemplate.queryForMap(TranshipmentBookingQueryUtil.GET_TRANS_ID_FOR_NEW_TRANS);

			transhipmentDetailNoValue = (String) bookingReq.get("transhipmentDetailId");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in transhipmentDetailId", sqle);
		}
		return transhipmentDetailNoValue;
	}

	@Override
	public TransLoadingResultBean getPodSeq(String voyageId, String pod) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> podSeqList = new ArrayList<>();
		try {

			if (checkStringData(voyageId).equals("ITT")) {
				TransLoadingBean podbean = new TransLoadingBean();
				podbean.setId(pod);
				podbean.setText(pod);
				podSeqList.add(podbean);
			} else {
				podSeqList = jdbcTemplate.query(TransLoadingQueryUtil.GET_PODSEQ + " and from_port_id in ('" + pod + "')", new BeanPropertyRowMapper<>(
						TransLoadingBean.class), new Object[] { voyageId });
			}

			resultBean.setPodSeqList(podSeqList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TransLoadingResultBean getSameIsoCodePort(String Port) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> podSeqList = new ArrayList<>();
		try {

			podSeqList = jdbcTemplate.query(TransLoadingQueryUtil.GET_ITTPORT, new BeanPropertyRowMapper<>(TransLoadingBean.class), new Object[] { Port });

			resultBean.setPodSeqList(podSeqList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TransLoadingResultBean getExVoyage() {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> podSeqList = new ArrayList<>();
		try {
			podSeqList = jdbcTemplate.query(TransLoadingQueryUtil.GET_EX_VOYAGE, new BeanPropertyRowMapper<>(TransLoadingBean.class), new Object[] {});
			resultBean.setPodSeqList(podSeqList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TransLoadingResultBean getPolSeq(String voyageId, String pol) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> polSeqList = new ArrayList<>();
		try {
			if (checkStringData(voyageId).equals("ITT")) {

				TransLoadingBean bean = new TransLoadingBean();
				bean.setId(pol);
				bean.setText(pol);
				
				polSeqList.add(bean);
  
			} else {
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				if((pol.matches("AEJE1|AEJE2|AEJE3|AEJE4") ) && !userId.matches("E276|E435|E332|E569|M001|E046|E403|E367")  ){
				
					polSeqList = jdbcTemplate.query(TransLoadingQueryUtil.GET_POLSEQ + " and (voyage_port.is_next_voyage IS NULL OR voyage_port.is_next_voyage = 'N'::bpchar OR voyage_port.is_next_voyage = ''::bpchar) and from_port_id in ('" + pol + "') and PORT_SEQUENCE not in (select port_sequence::int from loading_summary where approved_by is not null and approved_by<>'' and voyage_id='"+voyageId+"' and pol='"+pol+"')", new BeanPropertyRowMapper<>(
							TransLoadingBean.class), new Object[] { voyageId });
				}else{
					polSeqList = jdbcTemplate.query(TransLoadingQueryUtil.GET_POLSEQ + " and (voyage_port.is_next_voyage IS NULL OR voyage_port.is_next_voyage = 'N'::bpchar OR voyage_port.is_next_voyage = ''::bpchar) and from_port_id in ('" + pol + "') ", new BeanPropertyRowMapper<>(
							TransLoadingBean.class), new Object[] { voyageId });
				}
				
				
					
			}
		
			resultBean.setPolSeqList(polSeqList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TransLoadingResultBean getEtaEtdSeq(String voyageId, String pol, String polSequence) {
		TransLoadingResultBean resultBean = new TransLoadingResultBean();
		List<TransLoadingBean> etaetd = new ArrayList<>();
		try {
			if(!voyageId.equals("ITT")){
				
			
	                   int polseq =  Integer.valueOf(polSequence);
	                   etaetd = jdbcTemplate.query(TransLoadingQueryUtil.GET_POLSEQ_ETA + " and from_port_id in ('" + pol + "') ", new BeanPropertyRowMapper<>(
						TransLoadingBean.class), new Object[] { voyageId ,polseq });
			resultBean.setEtaetdlist(etaetd);
			resultBean.setMessage("success");
			}
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public TransLoadingResultBean getminvessel(TransLoadingResultBean objWholeData) 
	{TransLoadingResultBean obj  = new TransLoadingResultBean();
		List<TransLoadingBean> vesselList = objWholeData.getVesselListMin();
		List<TransLoadingBean> minsailList = objWholeData.getTranshipmentLoading();
		String exvoyage1 ="", testpol ="" , fromport = "" ;
		String polseq = "";
		for (TransLoadingBean lists : minsailList){			
			if(exvoyage1.equals(""))
			{
				exvoyage1 =  "'" + lists.getExvoyageNo() + "'" ;
			}
			
			else
			{
				exvoyage1 += ",'" + lists.getExvoyageNo() +"'";		
			}			
			if(testpol.equals(""))
			{ 
				testpol =  "'" + lists.getPol() +"'";
			}
			else
			{
				testpol += ",'" + lists.getPol() +"'";		
			}
			if(polseq.equals(""))
			{  
				polseq =  "'" + lists.getPo1seq() +"'";
			}
			else
			{
				polseq += ",'" + lists.getPo1seq() +"'";		
			}
			//polseq = lists.getPo1seq();
			
//			System.out.println("the value of sequence " + polseq);
			
		}
		TransLoadingBean objbean =  new TransLoadingBean();
		try
		{
		Map maxsailingDate = jdbcTemplate.queryForMap(TransLoadingQueryUtil.GET_MAX_SAIL + " where voyage_id  "
				+ "in ( " + exvoyage1 + " ) and  pol in (" + testpol + " ) "
			    + " and port_sequence in  (" + polseq + " ) order by  sailingDt  desc limit 1" );
		
		objbean.setPol((String.valueOf(maxsailingDate.get("prevpol"))));
		objbean.setVoyageNo((String.valueOf(maxsailingDate.get("voyageId"))));
	//	objbean.setPo1seq(Integer.valueOf((String) maxsailingDate.get("port_sequence")));
		int polwithSeq = Integer.valueOf(String.valueOf(maxsailingDate.get("port_sequence")));
		objbean.setPo1seq(polwithSeq);
//		System.out.println("polwithSeq finalll+++" + polwithSeq);
		
		}
		catch (EmptyResultDataAccessException e )
		{
			e.printStackTrace();
		}
		String vesselName = "";
		for (TransLoadingBean list : vesselList){
			if(vesselName.equals(""))
				vesselName = "'" + list.getId() + "'";
			else
				vesselName += ",'" + list.getId() +"'";			
		}
		
//		System.out.println("vesselNmae jayyyyy" + vesselName);
		String vesselId = objWholeData.getVesselId();
		String fromports = objWholeData.getFromPol();
	//calculate first
		Map MinimumData = jdbcTemplate.queryForMap(TransLoadingQueryUtil.GET_FIRST_MIN + "  where v.vessel_id in (" + vesselName + ")"
				 + " and vp.from_port_id= '" + fromports + "' )  as tt where tt.etd>"
				 + " (select distinct(sailing_dt) from loading_summary "
				 + " where voyage_id  =  ('" + objbean.getVoyageNo() + "')  and port_sequence = ('" + objbean.getPo1seq() + "') and pol = ('" + objbean.getPol() + "') limit 1)  order by etd asc limit 1" );
		obj.setMinEtd((String.valueOf(MinimumData.get("minEtd"))));
		obj.setMinVessel((String.valueOf(MinimumData.get("minVessel"))));
		obj.setMinVoyage((String.valueOf(MinimumData.get("minVoyage"))));
		
   //calculate first
		Integer isAvail = jdbcTemplate.queryForObject(TransLoadingQueryUtil.GET_MIN_ETA + " where v.vessel_id in (" + vesselName + ")"
		 + " and vp.from_port_id= '" + fromports + "' )  as tt where tt.etd>"
		 + " (select distinct(sailing_dt) from loading_summary  where voyage_id  =  ('" + objbean.getVoyageNo() + "') and port_sequence = ('" + objbean.getPo1seq() + "')  and  pol = ('" + objbean.getPol() + "') limit 1)) "
		 + " and vessel_id = '" + vesselId  + "'" , Integer.class);
		obj.setMinvaue(isAvail);
		obj.setVesselId(vesselId);

		return obj;
	}
}