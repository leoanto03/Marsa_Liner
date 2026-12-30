package com.feedertech.operations.loading.finalloadingsummary;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SlotMessageDTO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;

@Repository
public class FinalLoadingSummaryDAOImpl implements FinalLoadingSummaryDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinalLoadingSummaryDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	final String dxbViewQuery="SLOT_SUM_TOTAL_DXB_FLS";
	
	final String sinViewQuery="SLOT_SUM_TOTAL_SIN_FLS";
	
	/**
	 * Changes done on Slot Status Check
	 * Version 1.1 - Same Approach What in old -- > getSlotStatusView ,valuesToLoad
	 * Version 1.2 - Slot check approach changed, fetched on each row database hit compared with bean parameters  --->	getSlotStatusView1,valuesToLoad
	 * Version 1.3 - Level based approach,Reduced DB hits, condition based on old approach! but not implemented,  --->	levelbaseCode,valuesToLoadMap
	 * Version 1.4 - Code Optimized, Reduced DB hits, condition based on map scenario ,  --->	getSlotStatusViewV4,valuesToLoadMap
	 * Version 1.6 - Handled Same Mlo's
	 * Version 1.7 -Stack type checked null  
	 */
	/**
	 * id 0 ---> Belongs fls Loading details
	 * id 1 ----> Belongs fls Container Loading details
	 * id 2 ----> Belongs fls Trans-Container Loading details
	 * 
	 */
	@Override
	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String vessel, String voyage, String polName, 
			String podName, String slotAc, int id, String stack,String sid,FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<>();
		List<LoadingSummaryContainerBean> slotStatusDetails =null;
		List<LoadingSummaryContainerBean> slotTsStatusDetails =null;
		Map<String,String> containerMapForSameMlo =null;
		Map<String,ArrayList<LoadingSummaryContainerBean>> objMap=null;
		Map<String,ArrayList<LoadingSummaryContainerBean>> objSlotTSMap=null;
		String finalQuery = "",companyCode="",queryView="",fpod = "", subslot = "", mlo = "";
		
		try {
			
			fpod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getFpod());
			subslot = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSubslot());
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());
			
			
			if (id == 0) {
				finalQuery = finalViewQuery(voyage, polName, podName, slotAc, stack, fpod, subslot, mlo);
			} else if(id == 1) {
				finalQuery = finalViewQuery1(voyage, polName, podName, slotAc, stack, fpod, subslot, mlo);
			}else if(id == 2) {
				finalQuery = finalViewQueryTrans(voyage, polName, podName, slotAc, stack, fpod, subslot, mlo);
			}else if(id == 3) {
				finalQuery = finalViewQueryDF(voyage, polName, podName, slotAc, stack, fpod, subslot, mlo);
			}
			//System.out.println(finalQuery);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(finalQuery);
			
			if(sid.equals("0")){
				//Check Voyage Company
				List<Map<String,Object>> companySize=jdbcTemplate.queryForList(FinalLoadingSummaryQueryUtil.checkCompanyCode,voyage);
				if(companySize.size() > 0) {
					for(Map<String,Object> val :companySize){
						companyCode=CommonExcelUtils.checkEmptyString((String) val.get("SEC_COMPANY_CODE"));
					}
				}
				queryView = companyCode.matches("C0002|C0003|C0028|C0029|C0032") ? "slot_sum_total_sin_fls_new" : dxbViewQuery;
				String slotQuery=finalSlotStatusQuery(queryView,voyage, polName, podName, slotAc, stack, fpod, subslot, mlo);
				
				
				slotStatusDetails = jdbcTemplate.query(slotQuery,new BeanPropertyRowMapper<>(
						LoadingSummaryContainerBean.class));
				
				objMap=new HashMap<>();
				for(LoadingSummaryContainerBean objBean:slotStatusDetails){
					String sltkey=objBean.getPortSequence()+"~"+objBean.getPol()+"~"+objBean.getPod()+"~"+objBean.getFpod()+"~"+objBean.getMlo()
							+"~"+objBean.getSlotId()+"~"+CommonExcelUtils.checkEmptyStringSToHypen(objBean.getSubSlotId())+"~"+CommonExcelUtils.checkEmptyStringSToHypen(objBean.getStack());
					if(objMap.containsKey(sltkey)){
						objMap.get(sltkey).add(objBean);	
					}else{
						objMap.put(sltkey, new ArrayList<LoadingSummaryContainerBean>());
						objMap.get(sltkey).add(objBean);
					}
					
				}
				
				slotQuery=finalSlotTsQuery(voyage, polName, podName, slotAc, stack, fpod, subslot, mlo);
				
				
				slotTsStatusDetails = jdbcTemplate.query(slotQuery,new BeanPropertyRowMapper<>(
						LoadingSummaryContainerBean.class));
				
				objSlotTSMap=new HashMap<>();
				for(LoadingSummaryContainerBean objTsDtlBean:slotTsStatusDetails){
					String sltkey=objTsDtlBean.getPortSequence()+"~"+objTsDtlBean.getPol()+"~"+objTsDtlBean.getPod()+"~"+objTsDtlBean.getFpod()+"~"+objTsDtlBean.getMlo()
							+"~"+objTsDtlBean.getSlotId()+"~"+CommonExcelUtils.checkEmptyStringSToHypen(objTsDtlBean.getSubSlotId())+"~"+CommonExcelUtils.checkEmptyStringSToHypen(objTsDtlBean.getStack());
					if(objSlotTSMap.containsKey(sltkey)){
						objSlotTSMap.get(sltkey).add(objTsDtlBean);	
					}else{
						objSlotTSMap.put(sltkey, new ArrayList<LoadingSummaryContainerBean>());
						objSlotTSMap.get(sltkey).add(objTsDtlBean);
					}
					
				}
				containerMapForSameMlo =new HashMap<>();
				// Checking Same Mlo Available or Not
				String query=checkContainerMappingRecordsExist(voyage, polName, podName);
				//System.out.println(query);
				List<Map<String,Object>> sameRecordsMapExistorNot=jdbcTemplate.queryForList(query);
				for(Map<String,Object> sameRecordsToMapExistItr : sameRecordsMapExistorNot){
					
					String mlokey=String.valueOf(sameRecordsToMapExistItr.get("polseq")).trim()+"~"+(String)sameRecordsToMapExistItr.get("pol")+"~"+(String)sameRecordsToMapExistItr.get("podseq")
							+"~"+(String)sameRecordsToMapExistItr.get("POD")+"~"+(String)sameRecordsToMapExistItr.get("fpod")+"~"+(String)sameRecordsToMapExistItr.get("mlo")+"~"+(String)sameRecordsToMapExistItr.get("SLOT_CODE")+"~"+CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(sameRecordsToMapExistItr.get("SUBSLOT")))
							+"~"+CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(sameRecordsToMapExistItr.get("stack")));
					String mloval=String.valueOf(sameRecordsToMapExistItr.get("count"));
					containerMapForSameMlo.put(mlokey,mloval);
				}
			}
			

			if (rows.size() != 0) {
				alResultLoadingSummary = valuesToLoadMap(rows, id, vessel,sid,slotStatusDetails,companyCode,objMap,containerMapForSameMlo,queryView,objSlotTSMap);
			}
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F0076", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return alResultLoadingSummary;
	}

	private String finalViewQueryDF(String voyage, String polName, String podName, String slotAc, String stack,
			String fpod, String subslot, String mlo) {
		String viewQuery;
		String whereCond = "",whereCond1 = "" ,wherCond;
		whereCond = "voyage_id = '" + voyage + "'";
		whereCond1 = "d.voyage_id = '" + voyage + "'";
		wherCond = "l.voyage_id = '" + voyage + "'"; 
		
		if (!("").equals(mlo)) {
			whereCond += " and mlo in (get_cust_gen_code('" + mlo + "'))";
			whereCond1 += " and d.mlo in (get_cust_gen_code('" + mlo + "'))";
			wherCond += " and l.mlo in (get_cust_gen_code('" + mlo + "'))";
		}
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean agentId = userDetails.isAgent();
		 if(agentId){
			 whereCond += " and (pol IN (" + userDetails.getUserPortStr() + ") or  pod IN (" + userDetails.getUserPortStr() + "))";
			 whereCond1 += " and (d.pol IN (" + userDetails.getUserPortStr() + ") or  d.pod IN (" + userDetails.getUserPortStr() + "))";
			 wherCond += " and (l.pol IN (" + userDetails.getUserPortStr() + ") or l.pod IN (" + userDetails.getUserPortStr() + "))";
		 }
		
		viewQuery = "select * from ( (select bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT, "
				+ "   lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE, "
				+ "   lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40, "
				+ "   lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 ,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS,lo.TOTAL_WEIGHT::numeric(18,2) as TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS, "
				+ "   lo.WO_NO,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type,lo.INCHARGE,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName,case when null_or_empty(lo.SHIPMENT) then 'FI/FO' else lo.SHIPMENT end as SHIPMENT,lo.SHIPPER_id,lo.BL_GENERATED,lo.EXVOYAGE, "
				+ "   lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,lo.LOADING_DT,lo.flag, "
				+ "   (COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20,0) + COALESCE(lo.OOG20,0) + COALESCE(lo.RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , "
				+ "   (COALESCE(lo.M40, 0) +  COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40,0) + COALESCE(lo.OOG40,0) + COALESCE(lo.RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40, "
				+ "   to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.BILLING_TERMS, "
				+ "   lo.special,lo.EXVOYAGE from loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID "
				+ "   where lo.loading_id in( SELECT  d.loading_id FROM LOADING_SUMMARY d  Inner join "
				+ "   (WITH DATA AS(SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type  FROM LOADING_SUMMARY "
				+ "   where  approved_by is not null and flag::int  in (0,1) and "+ whereCond+"   ),   T as   (SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, "
				+ "    UNNEST(CASE WHEN string_to_array(stack_type, ',') <> '{}' then string_to_array(stack_type, ',') ELSE '{null}' END)as stack_type FROM DATA   ) "
				+ "   select pol, pod,  fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type, count(*)   from T "
				+ "   group by pol, pod, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type ) c on c.pol=d.pol and c.pod=d.pod and "
				+ "   (c.FPOD=d.FPOD or ( c.FPOD is null and d.FPOD is null ))  and "
				+ "   c.MLO=d.MLO and c.SLOT_CODE=d.SLOT_CODE  and c.SUBSLOT =d.SUBSLOT  and c.PORT_SEQUENCE=d.PORT_SEQUENCE "
				+ "   WHERE "+ whereCond1+" ) AND (Lower(lo.remarks) NOT LIKE '%bundle%' or lo.remarks::text is null or lo.remarks::text='') "
				+ "   and lo.bl_generated != 'C' and lo.approved_by is not null AND lo.approved_dt is not null and lo.billing_terms in ('DF','D/F') ) "
				+ "   UNION ALL "
				+ "   ( select bll.BL_NO,l.voyage_id,l.LOADING_ID,l.BOOK_DTL_ID,to_Char(l.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT, "
				+ "   l.MLO,get_company(l.mlo) as mlo_short_name,l.POL,trim(l.PORT_SEQUENCE) as PORT_SEQUENCE, "
				+ "   l.POD,l.POD_SEQ,l.FPOD,l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40, "
				+ "   l.DH40,l.RH40,l.DI20,l.DI40,l.DI45,l.MI20,l.MI40 ,l.ODO20,l.ODO40 ,l.OOGI20,l.OOGI40 ,l.FLEXI_20,l.FLEXI_40,l.NO_OF_TEUS,l.TOTAL_WEIGHT::numeric(18,2) as TOTAL_WEIGHT,l.OOG_SLOT_LOSS,l.REMARKS, "
				+ "   l.WO_NO,l.IMCO_20,l.IMCO_40	,l.STACK_type,l.INCHARGE,GET_PAYER_SHORTNAME(l.INVOICE_TO)  as invoicetoName,case when null_or_empty(l.SHIPMENT) then 'FI/FO' else l.SHIPMENT end as SHIPMENT,l.SHIPPER_id,l.BL_GENERATED,l.EXVOYAGE, "
				+ "   l.SLOT_CODE,get_company(l.SLOT_CODE) as slot_name ,l.LOADING_DT,l.flag, "
				+ "   (COALESCE(l.M20, 0) + COALESCE(l.D20, 0) + COALESCE(l.R20,0) + COALESCE(l.OOG20,0) + COALESCE(l.RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , "
				+ "   (COALESCE(l.M40, 0) +  COALESCE(l.M45, 0) + COALESCE(l.D40, 0) + COALESCE(l.D45, 0) + COALESCE(l.R40,0) + COALESCE(l.OOG40,0) + COALESCE(l.RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40, "
				+ "   to_char(l.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,l.SUBSLOT,get_company(l.SUBSLOT) as SUBSLOT_name,l.Total_Moves,l.BILLING_TERMS, "
				+ "   l.special,l.EXVOYAGE from loading_summary l LEFT JOIN BILL_OF_LADING_HDR bll on bll.loading_no=l.LOADING_ID "
				+ "   WHERE "+ wherCond+"  and lower(l.remarks) like '%bundle%' "
				+ "   and l.bl_generated != 'C' and l.approved_by is not null AND l.approved_dt is not null and l.billing_terms in ('DF','D/F') )) temp order by temp.sailing_dt,temp.PORT_SEQUENCE,temp.pol,temp.pod,to_date(temp.apprvdDate,'dd/MM/yyyy hh24:mi'),temp.mlo";
		
		System.out.println(viewQuery);
		
		return viewQuery;
	}

	private List<FinalLoadingSummaryContainerBean> getcontainerMapValues(LoadingSummaryContainerBean objBean, String vessel, String fpod) {
		FinalLoadingSummaryContainerBean objContainerBean = null;
		List<FinalLoadingSummaryContainerBean> alresult = new ArrayList<>();
		int i = 1;
		int j = 0;
		String query = "";

		try {
			int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,objBean.getBlNo());
			
			if (count == 0) {
				query = flsContainerMapQueryConstratint(vessel, objBean.getVoyage(), objBean.getMlo(), objBean.getPol(), objBean.getPod(),
						objBean.getSlotId(), objBean.getStack(), fpod, objBean.getPortSequence(),objBean.getSubSlotId());

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
				if (rows.size() > 0) {
					for (Map<String, Object> rowsToiterate : rows) {
						objContainerBean = new FinalLoadingSummaryContainerBean();
						objContainerBean.setContainerMap(false);
						objContainerBean.setSlNO(i++);
						objContainerBean.setLoadingId(objBean.getLoadingId());
						objContainerBean.setContainerno(String.valueOf(rowsToiterate.get("CONTAINER_NO")));
						objContainerBean.setSlotMsgDtlId(String.valueOf(rowsToiterate.get("SLOT_MSG_DTL_ID")));
						objContainerBean.setSlotMsgd(String.valueOf(rowsToiterate.get("SLOT_MSG_ID")));
						objContainerBean.setSlotSize(String.valueOf(rowsToiterate.get("SLOT_SIZE")));
						objContainerBean.setContainerClass(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("clas"))));
						objContainerBean.setContainerSetting(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("setting"))));
						objContainerBean.setContainertype(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("contr_type"))));
						objContainerBean.setSlotLoss(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("SLOT_LOSS"))));
						objContainerBean.setRemarks(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("remarks"))));
						objContainerBean.setTypeId(getContainerType(objContainerBean));
						objContainerBean.setPol(String.valueOf(rowsToiterate.get("POL")));
						objContainerBean.setPod(String.valueOf(rowsToiterate.get("POD")));
						objContainerBean.setFpod(String.valueOf(rowsToiterate.get("FPOD")));
						objContainerBean.setMlo(String.valueOf(rowsToiterate.get("mlo_shrt_name")));
						objContainerBean.setPolSeq(String.valueOf(rowsToiterate.get("POL_SEQ")));
						objContainerBean.setSlot(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("SLOT_NAME"))));
						objContainerBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("SubSLOT_NAME"))));
						objContainerBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("stack_type"))));
						
						objContainerBean.setRowCount(j++);
						alresult.add(objContainerBean);

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alresult;
	}


	private String finalViewQuery(String voyage, String polName, String podName, String slotAc, String stack, String fpod, String subslot, String mlo) {
		String viewQuery;
		String whereCond = "";
		whereCond = "lo.voyage_id = '" + voyage + "'";

		if (!("").equals(polName)) {
			whereCond += " and trim(lo.PORT_SEQUENCE) ||'-'||lo.pol IN (" + polName + ")";
		}
		if (!("").equals(podName)) {
			whereCond += " and trim(lo.POD_SEQ) ||'-'||lo.POD IN (" + podName + ")";
		}
		
		if (!("").equals(slotAc)) {
			whereCond += " and lo.SLOT_CODE ='" + slotAc + "'";
		}
		if (!("").equals(stack)) {
			whereCond += " and lo.STACK_TYPE ='" + stack + "'";
		}
		
		
		
		if (!("").equals(fpod)) {
			whereCond += " and lo.fpod in ('" + fpod + "')";
		}
		
		if (!("").equals(subslot)) {
			whereCond += " and lo.subslot ='" + subslot + "'";
		}
		
		if (!("").equals(mlo)) {
			whereCond += " and lo.mlo in ('" + mlo + "')";
		}
		
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean agentId = userDetails.isAgent();
		 if(agentId){			 
			 whereCond += " and (lo.pol IN (" + userDetails.getUserPortStr() + ") or lo.pod IN (" + userDetails.getUserPortStr() + "))";
		 }
		 
		/*
		 * viewQuery =
		 * "select bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40	,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type	,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_id	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,lo.LOADING_DT,lo.flag,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20,0) + COALESCE(lo.OOG20,0) + COALESCE(lo.RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , (COALESCE(lo.M40, 0) +  COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40,0) + COALESCE(lo.OOG40,0) + COALESCE(lo.RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40,to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.special,lo.EXVOYAGE ,(select port_iso_code from port_master where port_code=lo.pol) polIsoCode,	(select port_iso_code from port_master where port_code=lo.pod) podIsoCode ,	case when lo.pod = lo.fpod then '' else (select port_iso_code from port_master where port_code=lo.fpod) end as  fpodIsoCode from loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where "
		 * + whereCond +
		 * "AND lo.approved_by is not null AND lo.approved_dt is not null  order by lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.mlo"
		 * ;
		 */
		viewQuery = "SELECT bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt, 'dd/MM/yyyy hh24:mi') AS SAILING_DT, "
				+ " lo.MLO,get_company(lo.mlo) AS mlo_short_name,lo.POL	,lo.PORT_SEQUENCE ,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20 "
				+ " ,lo.M40	,lo.M45	,lo.D20	,lo.D40	,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40 "
				+ " ,lo.DI20	,lo.DI40,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 ,lo.FLEXI_20	,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT::numeric(18,2) as TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS "
				+ " ,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20	,lo.IMCO_40	,lo.STACK_type	,lo.INCHARGE	,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName ,case when null_or_empty(lo.SHIPMENT) then 'FI/FO' else lo.SHIPMENT end as SHIPMENT	,lo.SHIPPER_id "
				+ " ,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE	,get_company(lo.SLOT_CODE) AS slot_name	,lo.LOADING_DT	,lo.flag "
				+ " ,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0)) AS total20 "
				+ " ,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + COALESCE(lo.IMCO_40, 0)) AS TOTAL40 "
				+ " ,to_char(lo.approved_dt, 'dd/MM/yyyy hh24:mi') AS apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.BILLING_TERMS "
				+ " ,lo.Total_Moves	,lo.special	,(SELECT port_iso_code	FROM port_master	WHERE port_code = lo.pol	) polIsoCode "
				+ " ,(	SELECT port_iso_code		FROM port_master		WHERE port_code = lo.pod	) podIsoCode "
				+ " ,CASE WHEN lo.pod = lo.fpod	THEN ''	ELSE (SELECT port_iso_code	FROM port_master	WHERE port_code = lo.fpod	)	END AS fpodIsoCode,trd.pol as origianlPol,trd.fpod as origianlfpod "
				+ " FROM loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl ON bl.loading_no = lo.LOADING_ID LEFT JOIN BOOKING_REQUEST_DETAIL BRD ON BRD.BOOK_DTL_ID=lo.BOOK_DTL_ID LEFT JOIN TRANSHIPMENT_REQUEST_DETAIL TRD on BRD.TRANSHIPMENT_DTL_ID=TRD.TRANSHIPMENT_DTL_ID where "
				+ whereCond + "AND lo.approved_by is not null AND lo.approved_dt is not null  order by lo.sailing_dt,lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.approved_dt,lo.mlo";

		
		return viewQuery;
	}

	private String finalViewQuery1(String voyage, String polName, String podName,  String slotAc, String stack, String fpod, String subslot, String mlo) {
		String viewQuery;
		String whereCond = "",whereCond1 = "" ,wherCond;
		whereCond = "voyage_id = '" + voyage + "'";
		whereCond1 = "d.voyage_id = '" + voyage + "'";
		wherCond = "l.voyage_id = '" + voyage + "'"; 

		
		if (!("").equals(polName)) {
			whereCond += " and trim(PORT_SEQUENCE) ||'-'||pol IN (" + polName + ")";
			whereCond1 += " and trim(d.PORT_SEQUENCE) ||'-'||d.pol IN (" + polName + ")";
			wherCond += " and trim(l.PORT_SEQUENCE) ||'-'||l.pol IN (" + polName + ")";
		}
		if (!("").equals(podName)) {
			whereCond += " and trim(POD_SEQ) ||'-'||POD IN (" + podName + ")";
			whereCond1 += " and trim(d.POD_SEQ) ||'-'||d.POD IN (" + podName + ")";
			wherCond += " and trim(l.POD_SEQ) ||'-'||l.POD IN (" + podName + ")";
		}
		if (!("").equals(slotAc)) {
			whereCond += " and SLOT_CODE ='" + slotAc + "'";//+ "  and SLOT_CODE ='BA1000' " ;
			whereCond1 += " and d.SLOT_CODE ='" + slotAc + "'";//+ "  and d.SLOT_CODE ='BA1000' ";
			wherCond += " and l.SLOT_CODE ='" + slotAc + "'";//+ "  and l.SLOT_CODE ='BA1000' ";
		}else{
			whereCond +=  "  and SLOT_CODE ='BA1000' " ;
			whereCond1 +=  "  and d.SLOT_CODE ='BA1000' ";
			wherCond +=   "  and l.SLOT_CODE ='BA1000' ";
		}
		
		if (!("").equals(stack)) {
			whereCond += " and STACK_TYPE ='" + stack + "'";
			whereCond1 += " and d.STACK_TYPE ='" + stack + "'";
			wherCond += " and l.STACK_TYPE ='" + stack + "'";
		}
		
		if (!("").equals(fpod)) {
			whereCond += " and fpod in ('" + fpod + "')";
			whereCond1 += " and d.fpod in ('" + fpod + "')";
			wherCond += " and l.fpod in ('" + fpod + "')";
		}
		
		if (!("").equals(subslot)) {
			whereCond += " and subslot ='" + subslot + "'";
			whereCond1 += " and d.subslot ='" + subslot + "'";
			wherCond += " and l.subslot ='" + subslot + "'";
		}
		
		if (!("").equals(mlo)) {
			whereCond += " and mlo in ('" + mlo + "')";
			whereCond1 += " and d.mlo in ('" + mlo + "')";
			wherCond += " and l.mlo in ('" + mlo + "')";
		}
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean agentId = userDetails.isAgent();
		 if(agentId){
			 whereCond += " and (pol IN (" + userDetails.getUserPortStr() + ") or  pod IN (" + userDetails.getUserPortStr() + "))";
			 whereCond1 += " and (d.pol IN (" + userDetails.getUserPortStr() + ") or  d.pod IN (" + userDetails.getUserPortStr() + "))";
			 wherCond += " and (l.pol IN (" + userDetails.getUserPortStr() + ") or l.pod IN (" + userDetails.getUserPortStr() + "))";
		 }

		/*viewQuery = " select bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40	,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type	,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_id	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,lo.LOADING_DT,lo.flag,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20,0) + COALESCE(lo.OOG20,0) + COALESCE(lo.RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , (COALESCE(lo.M40, 0) +  COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40,0) + COALESCE(lo.OOG40,0) + COALESCE(lo.RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40,to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.special,lo.EXVOYAGE from loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where lo.loading_id in( "
				+ "	 SELECT  d.loading_id FROM LOADING_SUMMARY d  Inner join  ( "
				+ "  WITH DATA AS "
				+ "  ( "
				+ "    SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE, stack_type "
				+ "    FROM LOADING_SUMMARY "
				+ "    where  "
				+ whereCond
				+ "  ), "
				+ "  T as "
				+ "  ( "
				+"   SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE, "
	 			+"   case when stack_type is not null then(regexp_split_to_table(stack_type, ',')) else null end as stack_type FROM DATA " 
				+ "  ) "
				+ "  select pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE, stack_type, count(*) "
				+ "  from T "
				+ "  group by pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE, stack_type "
				+ "  having count(*) >1 "
				+ "     ) c on c.pol=d.pol and c.pod=d.pod and (c.FPOD=d.FPOD or ( c.FPOD is null and d.FPOD is null ))  and c.MLO=d.MLO and c.SLOT_CODE=d.SLOT_CODE and c.PORT_SEQUENCE=d.PORT_SEQUENCE  WHERE "
				+ whereCond1
				+ "		) and lo.bl_generated != 'C' and lo.approved_by is not null AND lo.approved_dt is not null order by lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.mlo ";*/
		
		
		viewQuery = "select * from ( (select bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT, "
				+ "   lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE, "
				+ "   lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40, "
				+ "   lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 ,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS,lo.TOTAL_WEIGHT::numeric(18,2) as TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS, "
				+ "   lo.WO_NO,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type,lo.INCHARGE,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName,case when null_or_empty(lo.SHIPMENT) then 'FI/FO' else lo.SHIPMENT end as SHIPMENT,lo.SHIPPER_id,lo.BL_GENERATED,lo.EXVOYAGE, "
				+ "   lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,lo.LOADING_DT,lo.flag, "
				+ "   (COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20,0) + COALESCE(lo.OOG20,0) + COALESCE(lo.RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , "
				+ "   (COALESCE(lo.M40, 0) +  COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40,0) + COALESCE(lo.OOG40,0) + COALESCE(lo.RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40, "
				+ "   to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.BILLING_TERMS, "
				+ "   lo.special,lo.EXVOYAGE from loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID "
				+ "   where lo.loading_id in( SELECT  d.loading_id FROM LOADING_SUMMARY d  Inner join "
				+ "   (WITH DATA AS(SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type  FROM LOADING_SUMMARY "
				+ "   where  approved_by is not null and flag::int  in (0,1) and "+ whereCond+"   ),   T as   (SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, "
				+ "    UNNEST(CASE WHEN string_to_array(stack_type, ',') <> '{}' then string_to_array(stack_type, ',') ELSE '{null}' END)as stack_type FROM DATA   ) "
				+ "   select pol, pod,  fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type, count(*)   from T "
				+ "   group by pol, pod, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type   having count(*) >1) c on c.pol=d.pol and c.pod=d.pod and "
				+ "   (c.FPOD=d.FPOD or ( c.FPOD is null and d.FPOD is null ))  and "
				+ "   c.MLO=d.MLO and c.SLOT_CODE=d.SLOT_CODE  and c.SUBSLOT =d.SUBSLOT  and c.PORT_SEQUENCE=d.PORT_SEQUENCE "
				+ "   WHERE "+ whereCond1+" ) AND (Lower(lo.remarks) NOT LIKE '%bundle%' or lo.remarks::text is null or lo.remarks::text='') "
				+ "   and lo.bl_generated != 'C' and lo.approved_by is not null AND lo.approved_dt is not null ) "
				+ "   UNION ALL "
				+ "   ( select bll.BL_NO,l.voyage_id,l.LOADING_ID,l.BOOK_DTL_ID,to_Char(l.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT, "
				+ "   l.MLO,get_company(l.mlo) as mlo_short_name,l.POL,trim(l.PORT_SEQUENCE) as PORT_SEQUENCE, "
				+ "   l.POD,l.POD_SEQ,l.FPOD,l.M20,l.M40,l.M45,l.D20,l.D40,l.D45,l.R20,l.R40,l.OOG20,l.OOG40,l.RI20,l.RI40,l.MH40, "
				+ "   l.DH40,l.RH40,l.DI20,l.DI40,l.DI45,l.MI20,l.MI40 ,l.ODO20,l.ODO40 ,l.OOGI20,l.OOGI40 ,l.FLEXI_20,l.FLEXI_40,l.NO_OF_TEUS,l.TOTAL_WEIGHT::numeric(18,2) as TOTAL_WEIGHT,l.OOG_SLOT_LOSS,l.REMARKS, "
				+ "   l.WO_NO,l.IMCO_20,l.IMCO_40	,l.STACK_type,l.INCHARGE,GET_PAYER_SHORTNAME(l.INVOICE_TO)  as invoicetoName,case when null_or_empty(l.SHIPMENT) then 'FI/FO' else l.SHIPMENT end as SHIPMENT,l.SHIPPER_id,l.BL_GENERATED,l.EXVOYAGE, "
				+ "   l.SLOT_CODE,get_company(l.SLOT_CODE) as slot_name ,l.LOADING_DT,l.flag, "
				+ "   (COALESCE(l.M20, 0) + COALESCE(l.D20, 0) + COALESCE(l.R20,0) + COALESCE(l.OOG20,0) + COALESCE(l.RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , "
				+ "   (COALESCE(l.M40, 0) +  COALESCE(l.M45, 0) + COALESCE(l.D40, 0) + COALESCE(l.D45, 0) + COALESCE(l.R40,0) + COALESCE(l.OOG40,0) + COALESCE(l.RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40, "
				+ "   to_char(l.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,l.SUBSLOT,get_company(l.SUBSLOT) as SUBSLOT_name,l.Total_Moves,l.BILLING_TERMS, "
				+ "   l.special,l.EXVOYAGE from loading_summary l LEFT JOIN BILL_OF_LADING_HDR bll on bll.loading_no=l.LOADING_ID "
				+ "   WHERE "+ wherCond+"  and lower(l.remarks) like '%bundle%' "
				+ "   and l.bl_generated != 'C' and l.approved_by is not null AND l.approved_dt is not null )) temp order by temp.sailing_dt,temp.PORT_SEQUENCE,temp.pol,temp.pod,to_date(temp.apprvdDate,'dd/MM/yyyy hh24:mi'),temp.mlo";
		
		System.out.println(viewQuery);
		
		return viewQuery;
	}

	@Override
	public List<LoadingSummaryBean> getSlotHeaderList(String voyage, String polName,String podName,  String slotAc,
			String stack,FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		ArrayList<LoadingSummaryBean> alResult = new ArrayList<>();
		String viewQuery = "";
		String whereCond = "",fpod = "", subslot = "", mlo = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

			fpod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getFpod());
			subslot = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSubslot());
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());
			
			whereCond = "lo.voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond += " and trim(lo.PORT_SEQUENCE) ||'-'||lo.pol IN (" + polName + ")";
			}
			if (!("").equals(podName)) {
				whereCond += " and trim(lo.POD_SEQ) ||'-'||lo.POD IN (" + podName + ")";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
			}
			if (!("").equals(stack)) {
				whereCond = whereCond + " and lo.STACK_TYPE ='" + stack + "'";
			}
			
			if (!("").equals(fpod)) {
				whereCond += " and lo.fpod in ('" + fpod + "')";
			}
			
			if (!("").equals(subslot)) {
				whereCond += " and lo.subslot ='" + subslot + "'";
			}
			
			if (!("").equals(mlo)) {
				whereCond += " and lo.mlo in ('" + mlo + "')";
			}

			viewQuery = "select distinct SLOT_CODE, get_company(SLOT_CODE) as slot_name  from loading_summary lo  where " + whereCond
					+ "AND lo.approved_by is not null AND lo.approved_dt is not null order by slot_name";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setSlotId(rows.get("SLOT_CODE").toString());
					objLoadingSummaryBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummaryBean.setColumn20("20'S");
					objLoadingSummaryBean.setColumn40("40'S");
					objLoadingSummaryBean.setColumntotal("Total Teus");
					objLoadingSummaryBean.setColumnWeight("Weight");
					objLoadingSummaryBean.setColumnSlotLoss("Slot Loss");
					alResult.add(objLoadingSummaryBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public List<LoadingSummarySlotBean> getViewSlotwithPortList(String voyage, String polName,String podName,
			String slotAc, String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		ArrayList<LoadingSummarySlotBean> alResultslotport = new ArrayList<>();
		String viewQuery = "";
		String whereCond = "",fpod = "", subslot = "", mlo = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {
			
			fpod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getFpod());
			subslot = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSubslot());
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());

			whereCond = "voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond += " and trim(PORT_SEQUENCE) ||'-'||pol IN (" + polName + ")";
			}
			if (!("").equals(podName)) {
				whereCond += " and trim(POD_SEQ) ||'-'||POD IN (" + podName + ")";
			}

			
			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
			}
			if (!("").equals(stack)) {
				whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
			}
			
			
			if (!("").equals(fpod)) {
				whereCond += " and fpod in ('" + fpod + "')";
			}
			
			if (!("").equals(subslot)) {
				whereCond += " and subslot ='" + subslot + "'";
			}
			
			if (!("").equals(mlo)) {
				whereCond += " and mlo in ('" + mlo + "')";
			}

			viewQuery = "select pol,pod,PORT_SEQUENCE,sum(total20) as finaltotal20,sum(total40) as finaltotal40,sum(weight) as finalweight,sum(totaltues) as finaltotal,sum(oogslotLoss) As finalSlotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null )temp  group by SLOT_CODE,pol,pod,PORT_SEQUENCE )temp1 group by pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE::integer,pol,pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")).trim());
					objLoadingSummarySlotBean.setFinaltotal20(Integer.parseInt(String.valueOf(rows.get("finaltotal20"))));
					objLoadingSummarySlotBean.setFinaltota40(Integer.parseInt(String.valueOf(rows.get("finaltotal40"))));
					objLoadingSummarySlotBean.setFinaltotalweight(Double.parseDouble(String.valueOf(rows.get("finalweight"))));
					objLoadingSummarySlotBean.setFinaltotaltues(Integer.parseInt(String.valueOf(rows.get("finaltotal"))));
					objLoadingSummarySlotBean.setFinalTotalSlotLoss(Integer.parseInt(String.valueOf(rows.get("finalSlotLoss"))));
					alResultslotport.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResultslotport;
	}

	@Override
	public List<LoadingSummarySlotBean> getSlotBasedTotalList(String voyage, String polName, String podName,
			String slotAc, String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		ArrayList<LoadingSummarySlotBean> alResult = new ArrayList<>();
		String viewQuery = "", whereCond = "",fpod = "", subslot = "", mlo = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {
			
			fpod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getFpod());
			subslot = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSubslot());
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());


			whereCond = "voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond += " and trim(PORT_SEQUENCE) ||'-'||pol IN (" + polName + ")";
			}
			if (!("").equals(podName)) {
				whereCond += " and trim(POD_SEQ) ||'-'||POD IN (" + podName + ")";
			}
			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
			}

			if (!("").equals(stack)) {
				whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
			}
			

			if (!("").equals(fpod)) {
				whereCond += " and fpod in ('" + fpod + "')";
			}
			
			if (!("").equals(subslot)) {
				whereCond += " and subslot ='" + subslot + "'";
			}
			
			if (!("").equals(mlo)) {
				whereCond += " and mlo in ('" + mlo + "')";
			}

			viewQuery = "select pol,pod,PORT_SEQUENCE, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null) temp group by SLOT_CODE,pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE,pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setSlotid(rows.get("SLOT_CODE").toString());
					objLoadingSummarySlotBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")).trim());
					objLoadingSummarySlotBean.setTotal20(Integer.parseInt(String.valueOf(rows.get("total20"))));
					objLoadingSummarySlotBean.setTota40(Integer.parseInt(String.valueOf(rows.get("total40"))));
					objLoadingSummarySlotBean.setTotalweight(Double.parseDouble(String.valueOf(rows.get("weight"))));
					objLoadingSummarySlotBean.setTotaltues(Integer.parseInt(String.valueOf(rows.get("totaltues"))));
					objLoadingSummarySlotBean.setTotalSlotLoss(Integer.parseInt(String.valueOf(rows.get("oogslotLoss"))));
					alResult.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public FinalLoadingSummaryBean fetchingActivityService(String voyage) {
		FinalLoadingSummaryBean objbean = null;
		try {

			objbean = jdbcTemplate.queryForObject(FinalLoadingSummaryQueryUtil.activityservice, new Object[] { voyage },
					new BeanPropertyRowMapper<>(FinalLoadingSummaryBean.class));
			objbean.setVoyage(voyage);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public List<LoadingSummaryBean> getViewLoadingSummaryDetailswithAudit(String voyage, String polName,String podName,
			String slotAc, String stack,FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		List<LoadingSummaryBean> alResultLoadingSummary = new ArrayList<>();
		String finalQuery = "",fpod = "", subslot = "", mlo = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

			fpod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getFpod());
			subslot = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSubslot());
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());
			
			finalQuery = finalViewQuery(voyage, polName, podName, slotAc, stack, fpod, subslot, mlo);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(finalQuery);
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setDefaultcheckBoxId(false);

					objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("voyage_id"))));
					objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));
					objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
					objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BOOK_DTL_ID"))));
					objLoadingSummaryBean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SAILING_DT"))));
					objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
					objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO_SHORT_NAME"))));
					objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
					objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_NAME"))));

					String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
					String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
					String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
					objLoadingSummaryBean.setPortSequence(polseq);
					objLoadingSummaryBean.setPol(poldtl);
					objLoadingSummaryBean.setPod(poddtl);
					objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
					objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

					objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
					objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
					objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
					objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
					objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
					objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
					objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
					objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
					objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
					objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
					objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
					objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
					objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
					objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
					objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
					objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
					objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
					
					objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
					
					objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
					objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
					
					objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
					objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
					objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
					objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
					
					
					objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
					objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
					objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSummaryBean
							.setTotalTues(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("NO_OF_TEUS")))));
					objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble((String.valueOf(row.get("TOTAL_WEIGHT")))));
					objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));

					objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
					objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INCHARGE"))));
					objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPMENT"))));
					objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flag"))));
					objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("shipper_id"))));
					objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
					objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));

					List<Map<String, Object>> totals = jdbcTemplate.queryForList(FinalLoadingSummaryQueryUtil.VIEW_LS_HISTORY,
							new Object[] { objLoadingSummaryBean.getLoadingId() });
					if (totals.size() > 0) {
						for (Map<String, Object> totalsToItearte : totals) {
							objLoadingSummaryBean.setApprovedBy(String.valueOf(totalsToItearte.get("APPROVED_BY")));
							objLoadingSummaryBean.setModifiedBy(String.valueOf(totalsToItearte.get("MODIFIED_BY")));
							objLoadingSummaryBean.setUnlockBy(String.valueOf(totalsToItearte.get("UNLOCK_BY")));
						}

					} else {
						objLoadingSummaryBean.setApprovedBy("-");
						objLoadingSummaryBean.setModifiedBy("-");
						objLoadingSummaryBean.setUnlockBy("-");
					}

					alResultLoadingSummary.add(objLoadingSummaryBean);
				}
				System.out.println("Success");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alResultLoadingSummary;
	}

	@Override
	public FinalLoadingSummaryResultBean getcontainerMapValues(FinalLoadingSummaryBean objBean) {
		FinalLoadingSummaryResultBean objFinalLoadingSummaryResultBean = new FinalLoadingSummaryResultBean();
		FinalLoadingSummaryContainerBean objContainerBean = null;
		List<FinalLoadingSummaryContainerBean> alresult = new ArrayList<>();
		int i = 1;
		String query = "";

		try {
			query = flsContainerMapQueryConstratint(objBean.getVesselId(), objBean.getVoyage(), objBean.getMloCode(), objBean.getPol(),
					objBean.getPod(), objBean.getSlotCode(), objBean.getStackType(), objBean.getFpod(), "",objBean.getSlotCode());

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			if (rows.size() > 0) {
				for (Map<String, Object> rowsToiterate : rows) {
					objContainerBean = new FinalLoadingSummaryContainerBean();
					objContainerBean.setContainerMap(false);
					objContainerBean.setSlNO(i++);
					objContainerBean.setLoadingId(String.valueOf(rowsToiterate.get("CONTAINER_NO")));
					objContainerBean.setContainerno(String.valueOf(rowsToiterate.get("CONTAINER_NO")));
					objContainerBean.setSlotMsgDtlId(String.valueOf(rowsToiterate.get("SLOT_MSG_DTL_ID")));
					objContainerBean.setSlotMsgd(String.valueOf(rowsToiterate.get("SLOT_MSG_ID")));
					objContainerBean.setSlotSize(String.valueOf(rowsToiterate.get("SLOT_SIZE")));
					objContainerBean.setContainerClass(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("clas"))));
					objContainerBean.setContainerSetting(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("setting"))));
					objContainerBean.setContainertype(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("contr_type"))));
					objContainerBean.setSlotLoss(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("SLOT_LOSS"))));
					objContainerBean.setTypeId(getContainerType(objContainerBean));
					objContainerBean.setPol(String.valueOf(rowsToiterate.get("POL")));
					objContainerBean.setPod(String.valueOf(rowsToiterate.get("POD")));
					objContainerBean.setFpod(String.valueOf(rowsToiterate.get("FPOD")));
					objContainerBean.setMlo(String.valueOf(rowsToiterate.get("mlo_shrt_name")));
					objContainerBean.setPolSeq(String.valueOf(rowsToiterate.get("POL_SEQ")));
					objContainerBean.setSlot(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("SLOT_NAME"))));
					objContainerBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("stack_type"))));
					objContainerBean.setRemarks(CommonExcelUtils.checkEmptyString(String.valueOf(rowsToiterate.get("remarks"))));
					alresult.add(objContainerBean);

				}
				objFinalLoadingSummaryResultBean.setSuccess(true);
				objFinalLoadingSummaryResultBean.setContainerMapValues(alresult);
			} else {
				objFinalLoadingSummaryResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFinalLoadingSummaryResultBean;
	}

	private String flsContainerMapQueryConstratint(String vesselId, String voyage, String mlo, String pol, String pod, String slot, String stack,
			String fpod, String polseq,String subslot) {
		String whereCondition = "";
		String query = "";
		try {
			whereCondition = "smh.VESSEL_ID='" + vesselId + "' and  smh.VOYAGE_NO ='" + voyage + "' and smd.MLO_CODE ='" + mlo + "' and smd.pol='"
					+ pol + "'  and smd.POL_SEQ ='" + polseq + "' and  smd.pod ='" + pod + "' and  bill_no is null and (smd.SLOT ='" + slot + "') and (smd.subslot='"+subslot+"')";

			/*if (!CommonExcelUtils.checkEmptyString(stack).equals("-")) {
				String arrayStack[] = stack.split(",");
				String appendStack = "";
				for (String val : arrayStack) {
					if (appendStack.equals(""))
						appendStack = "'" + val + "'";
					else
						appendStack += ",'" + val + "'";
				}

				whereCondition = whereCondition + " and (smd.STACK_TYPE in (" + appendStack + ") or smd.STACK_TYPE is null)";
			}*/
			
			
			if (!CommonExcelUtils.checkEmptyString(stack).equals("-")) {
				stack = stack.trim();
				if (stack.contains(",")) {
					stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");

				}
			}
			
			if (!CommonExcelUtils.checkEmptyString(stack).equals("-")) {
				whereCondition += " and smd.STACK_TYPE IN ('"+stack+"')";
			} else {
				whereCondition += " and (smd.STACK_TYPE is null or smd.STACK_TYPE ='' ) ";
			}
			
			if (!CommonExcelUtils.checkEmptyString(fpod).equals("-")) {
				whereCondition = whereCondition + " and (smd.fpod ='" + fpod + "' or smd.fpod is null ) ";
			} else {
				whereCondition = whereCondition + " and smd.fpod is null ";
			}

			query = "select smd.SLOT_MSG_DTL_ID,smd.SLOT_MSG_ID,smd.MLO_CODE,get_company(smd.MLO_CODE) as mlo_shrt_name,smd.slot,smd.CONTAINER_NO,smd.SLOT_SIZE,smd.STOWAGE,smd.remarks, "
					+ "WEIGHT,smd.POL,smd.POD,smd.FPOD,smd.POL_SEQ,  SIMCOMPANYNAME(smd.SLOT) as SLOT_NAME,SIMCOMPANYNAME(smd.subslot) as SubSLOT_NAME,smd.contr_type,smd.clas,smd.setting,smd.stack_type,smd.SLOT_LOSS  from slot_msg_hdr smh join  (( SELECT slot_msg_dtl.slot_msg_dtl_id, slot_msg_dtl.slot_msg_id," 
					+ " slot_msg_dtl.sl_no, slot_msg_dtl.mlo_code, slot_msg_dtl.slot, "
           + " slot_msg_dtl.container_no, slot_msg_dtl.slot_size, "
           + " slot_msg_dtl.status, slot_msg_dtl.stowage, slot_msg_dtl.weight, "
           + " slot_msg_dtl.pol, slot_msg_dtl.pod, slot_msg_dtl.fpod, "
           + " slot_msg_dtl.thru_bl, slot_msg_dtl.refer_temp, "
           + " slot_msg_dtl.imco_class, slot_msg_dtl.oog_un_no, slot_msg_dtl.oog_l, "
          + "  slot_msg_dtl.oog_w, slot_msg_dtl.oog_h, slot_msg_dtl.remarks, "
          + "  slot_msg_dtl.contr_type, slot_msg_dtl.clas, slot_msg_dtl.setting, "
           + " slot_msg_dtl.height, slot_msg_dtl.opt_port, "
          + "  slot_msg_dtl.fullorempty, slot_msg_dtl.mlo_shrt_name, "
          + "      CASE"
          + "          WHEN upper(replace(btrim(btrim(slot_msg_dtl.remarks::text), ' '::text), ' '::text, ''::text)) ~~ '%HALFHEIGHT%'::text THEN ''::character varying"
          + "          ELSE slot_msg_dtl.slot_loss"
           + "     END AS slot_loss, "
           + " slot_msg_dtl.pol_seq, slot_msg_dtl.is_dpa, slot_msg_dtl.stack_type, "
           + " slot_msg_dtl.bill_no, slot_msg_dtl.subslot, "
           + " slot_msg_dtl.modified_by, slot_msg_dtl.modified_date, "
            + "  slot_msg_dtl.book_dtl_id, slot_msg_dtl.is_trans, "
          + "  slot_msg_dtl.container_type, slot_msg_dtl.vgm, "
          + "  slot_msg_dtl.signing_party, slot_msg_dtl.weighing_method, "
          + "  slot_msg_dtl.ref_number, slot_msg_dtl.shipment_term"
          + " FROM slot_msg_dtl)) smd on smh.slot_msg_id=smd.slot_msg_id"
					+ " where " + whereCondition + " AND CONTR_TYPE IS NOT NULL and (smd.is_trans IS NULL OR smd.is_trans::text = ''::text OR smd.is_trans::text = 'N'::text)  order by smd.SLOT_SIZE,smd.STACK_TYPE ";

		} catch (Exception e) {
			e.printStackTrace();
		}
		return query;
	}

	public String getContainerType(FinalLoadingSummaryContainerBean obj) {
		String type = "-";
		try {

			int slotSize = Integer.parseInt(obj.getSlotSize());

			String slotType = obj.getContainertype();
			String slotLoss = obj.getSlotLoss();
			String setting = obj.getContainerSetting();
			String clas = obj.getContainerClass();
			String remarks= obj.getRemarks().toUpperCase();
			
			if (slotLoss != null) {

				if (slotLoss.trim().equals("0") || slotLoss.trim().equals("0.0") || slotLoss.trim().equals("")) {
					slotLoss = null;
				}
			}

			if (clas != null) {

				if (clas.trim().equals("0") || clas.trim().equals("0.0") || clas.trim().equals("")) {
					clas = null;
				}
			}

			// Size 20

			if (slotSize == 20) {

				if (slotType != null) {

					if (setting.equals("") &&  (slotLoss == null) && (slotType.trim().toUpperCase().equals("FULL"))){
						if(!remarks.contains("FLEXI")){
							type = "D20";
						}else if (remarks.contains("FLEXI")){
							type = "FLEXI20";	
						}
					}
						
					if (setting.equals("") && clas != null && slotType.trim().toUpperCase().equals("FULL") )
						type = "DI20";

					if (slotType.trim().toUpperCase().equals("MT"))
						type = "M20";
					
					if (setting.equals("") && clas != null && slotType.trim().toUpperCase().equals("MT") )
						type = "MI20";

					if(setting.equals("") && clas != null  && slotType.trim().toUpperCase().equals("FULL")){
						if(clas.equals("5.1"))
						type = "IM20";
					}
				}

				if (clas == null && !setting.equals(""))
					type = "R20";

				if (clas != null && !setting.equals(""))
					type = "RI20";

				if (slotLoss != null)
					type = "OOG20";

			}

			// Size 40

			if (slotSize == 40) {

				if (slotType != null) {

					if (setting.equals("") && (slotLoss == null) && slotType.trim().toUpperCase().equals("FULL")){
						if(!remarks.contains("FLEXI")){
							type = "D40";
						}else if(remarks.contains("FLEXI")){
							type = "FLEXI40";
						}
					}
						
						
					if (setting.equals("") && clas != null && slotType.trim().toUpperCase().equals("FULL"))
						type = "DI40";

					if (slotType.trim().toUpperCase().equals("MT"))
						type = "M40";

					if (setting.equals("") && clas != null && slotType.trim().toUpperCase().equals("MT") )
						type = "MI40";
					
					if(setting.equals("") && clas != null && slotType.trim().toUpperCase().equals("FULL")){
						if(clas.equals("5.1"))
						type = "IM40";
					}
				}

				if (clas == null && !setting.equals(""))
					type = "R40";

				if (clas != null && !setting.equals(""))
					type = "RI40";

				if (slotLoss != null)
					type = "OOG40";

			}

			// Size 45

			if (slotSize == 45) {

				if (slotType != null) {

					if ((setting == null || setting.equals("")) && (slotLoss == null) && slotType.trim().toUpperCase().equals("FULL"))
						type = "D45";
					
					if (setting.equals("") && clas != null && slotType.trim().toUpperCase().equals("FULL"))
						type = "DI45";

					if (slotType.trim().toUpperCase().equals("MT"))
						type = "M45";

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return type;
	}

	public double calculateTotalValues(String methdName, LoadingSummaryContainerBean objLoadingSummaryBean) {

		double value = 0;
		try {
			switch (methdName) {
			case "Total Empty":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Refer":
				value = objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40() + objLoadingSummaryBean.getR20()
						+ objLoadingSummaryBean.getR40();
				break;
			case "Total OogSlot":
				value = objLoadingSummaryBean.getOogslotLoss();
				break;
			case "Total Empty Moves":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Latent Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20() + objLoadingSummaryBean
						.getIm40());
				break;
			case "Total Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20()
						+ objLoadingSummaryBean.getIm40() + objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean
						.getM45());
				break;
			case "Total Teus":
				value = ((objLoadingSummaryBean.getOogslotLoss()) + (objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getD20()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getOOG20() + objLoadingSummaryBean.getrI20()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getIm20()))
						+ (2 * (objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45() + objLoadingSummaryBean.getD40()
								+ objLoadingSummaryBean.getD45() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getrI40()
								+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm40()));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return value;
	}

	@Override
	public boolean UpdateContainerInSlotMsgDtlTabl(String blNo, String slotmsgDtlId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isUpdate = false;
		//System.out.println(blNo+"  =  "+slotmsgDtlId);
		Map<String,SlotMessageDTO> oldSlotObjMap=new HashMap<>();
		try {
			
			String slotMSgdtlArray=slotmsgDtlId.replaceAll("'", "");
			String slotMSgdtlArray1[]=slotMSgdtlArray.trim().split(",");
			for(String slomsgId:slotMSgdtlArray1){
				SlotMessageDTO oldObject = jdbcTemplate.queryForObject(FinalLoadingSummaryQueryUtil.GET_FILTERED_SLOT_MESSAGE_DTL, new Object[] { slomsgId }, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
				oldSlotObjMap.put(slomsgId,oldObject);	
			}
			
			

			String sUpdateContainerQuery = "update slot_msg_dtl set bill_no ='" + blNo + "',MODIFIED_BY='"+userDetails.getUserId()+"',MODIFIED_DATE=NOW()  where SLOT_MSG_DTL_ID in (" + slotmsgDtlId + ")";
			int count = jdbcTemplate.update(sUpdateContainerQuery);
		
			if (count > 0) {
				isUpdate = true;
				for(String slomsgId:slotMSgdtlArray1){
					SlotMessageDTO newObject = jdbcTemplate.queryForObject(FinalLoadingSummaryQueryUtil.GET_FILTERED_SLOT_MESSAGE_DTL, new Object[] { slomsgId }, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
					if(oldSlotObjMap.containsKey(slomsgId)){
						UserLog userLog = userlogDao.userLogForUpdate(oldSlotObjMap.get(slomsgId), newObject, slomsgId, userDetails.getUserId());
						auditLogDao.auditLogForUpdate(oldSlotObjMap.get(slomsgId), newObject, userLog, slomsgId);	
					}
					
				}
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		return isUpdate;
	}

	@Override
	public List<LoadingSummaryContainerBean> getUtilizedTeus(String voyage, String polName, int polSequence, String podName, String slotAc,
			String stack) {
		List<LoadingSummaryContainerBean> alresult = null;
		String viewQuery;
		String whereCond = "";
		try {
			whereCond = "lo.voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				//whereCond = whereCond + " and lo.pol = '" + polName + "' and lo.PORT_SEQUENCE = '" + polSequence + "'";
				whereCond = whereCond + " and port_sequence ||'-'|| POL IN  (" + polName + ") ";
			}

			if (!("").equals(podName)) {
				//whereCond = whereCond + " and lo.pod ='" + podName + "'";
				whereCond = whereCond + "and lo.pod_seq ||'-'|| lo.pod IN  (" + podName + ")";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
			}
			if (!("").equals(stack)) {
				whereCond = whereCond + " and lo.STACK_TYPE ='" + stack + "'";
			}

			viewQuery = "select pol as pol, pod as pod, MLO_SHORT_NAME as slotName,no_of_teus as  utilizedTues, TOTAL_wEIGHT as  utilizedWeight  from loading_summary LO,MLO_MASTER M  where LO.SLOT_CODE = M.MLO_CODE and "
					+ whereCond + " ORDER BY  pol, pod, MLO_SHORT_NAME";

			alresult = jdbcTemplate.query(viewQuery, new BeanPropertyRowMapper<>(LoadingSummaryContainerBean.class));

			

		} catch (Exception e) {
			e.printStackTrace();

		}
		return alresult;
	}
	
	

	@Override
	public List<Map<String, Object>> checkUnlockDataOrNot(String vessel, String voyage, String polName, String podName,
			 String slotAc, String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		List<Map<String, Object>> alUnlockDetails = new ArrayList<>();
		String whereCond = "",fpod = "", subslot = "", mlo = "";
		try {

			fpod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getFpod());
			subslot = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSubslot());
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());
			
			whereCond = "voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond += " and trim(PORT_SEQUENCE) ||'-'||pol IN (" + polName + ")";
			}
			if (!("").equals(podName)) {
				whereCond += " and trim(POD_SEQ) ||'-'||POD IN (" + podName + ")";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
			}
			if (!("").equals(stack)) {
				whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
			}
			
			if (!("").equals(fpod)) {
				whereCond += " and ls.fpod in ('" + fpod + "')";
			}
			
			if (!("").equals(subslot)) {
				whereCond += " and ls.subslot ='" + subslot + "'";
			}
			
			if (!("").equals(mlo)) {
				whereCond += " and ls.mlo in ('" + mlo + "')";
			}

			String viewQuery = "select distinct to_char(unlock_dt,'dd/MM/yyyy hh24:mi') as unlockDt,em.EMP_NAME from loading_summary ls INNER JOIN EMPLOYEE_MASTER em on ls.unlock_by=em.emp_id where "
					+ whereCond + "AND unlock_by is not null AND unlock_dt is not null order by unlockDt asc";

			alUnlockDetails = jdbcTemplate.queryForList(viewQuery);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return alUnlockDetails;
	}
	

	private String checkValuesEqual(int slotContainerval,int loadingContainerval){
		String isCorrect= "";
		isCorrect = (slotContainerval == loadingContainerval) ? "Green" : "Red";
		return isCorrect;
	}
	
	private String checkValuesEqualDouble(double slotContainerval,double loadingContainerval){
		String isCorrect= "";
		double weightDiff = slotContainerval - loadingContainerval ;
		isCorrect = (weightDiff>-2 && weightDiff<2) ? "Green" : "Red";
		return isCorrect;
	}
	
	private String checkContainerMappingRecordsExist(String voyage, String polName, String podName) {
		String whereCond = "";
		whereCond = "voyage_id = '" + voyage + "'";
		
		
		if (!("").equals(polName)) {
			whereCond += " and trim(PORT_SEQUENCE) ||'-'||pol IN (" + polName + ")";
		}
		if (!("").equals(podName)) {
			whereCond += " and trim(POD_SEQ) ||'-'||POD IN (" + podName + ")";
		}

		return   "  WITH DATA AS  ( "
			+ "SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type   FROM LOADING_SUMMARY "
			+"  where approved_by is not null and flag::int  in (0,1) and	"
			+ whereCond 			 
   +" and ((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMco_20,0)+"
    +" oog_slot_loss ) + 2*(COALESCE(M40, 0) +"
    +"  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) +"
    +"   COALESCE(IMco_40,0) ))>0 "
			+" 	), "
			+"  T as " 
			+"  (  "
			+ "SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, "
			+ "  UNNEST(CASE WHEN string_to_array(stack_type, ',') <> '{}' then string_to_array(stack_type, ',') ELSE '{null}' END)as stack_type FROM DATA     ) "
			+ "select pol, pod, trim(POD_SEQ) as podseq, fpod, mlo, trim(port_sequence) as polseq,SLOT_CODE,SUBSLOT, "
			+ " COALESCE(stack_type,'-') as stack, count(*) as count  from T "
			+ "  group by pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack "
			+ "having count(*) >1";
	}



	private String finalSlotStatusQuery(String viewName,String voyage, String polName, String podName, String slotAc, String stack, String fpod, String subslot, String mlo) {
		String slotviewQuery;
		String whereCond = "";
		whereCond = "voyage = '" + voyage + "'";

		if (!("").equals(polName)) {
			whereCond += " and trim(POL_SEQ) ||'-'||POL IN (" + polName + ")";
		}
		if (!("").equals(podName)) {
			String podarray=podName.replaceAll("'", "");
			String pod1[]=podarray.split(",");
			podName="";
			for(String obj :pod1){
				podName += podName.equals("") ? "'"+obj.substring(obj.indexOf("-")+1) +"'" : ",'"+obj.substring(obj.indexOf("-")+1)+"'";
			}
			whereCond += " and POD IN (" + podName + ")";
		}
		
		if (!("").equals(slotAc)) {
			whereCond = whereCond + " and SLOT ='" + slotAc + "'";
		}
		if (!("").equals(stack)) {
			whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
		}
		
		if (!("").equals(fpod)) {
			whereCond += " and fpod in ('" + fpod + "')";
		}
		
		if (!("").equals(subslot)) {
			whereCond += " and subslot ='" + subslot + "'";
		}
		
		if (!("").equals(mlo)) {
			whereCond += " and mlo_code in ('" + mlo + "')";
		}
		
		slotviewQuery="SELECT POL as pol,trim(POL_SEQ) as portSequence,POD as pod,FPOD as fpod,COALESCE(MLO_CODE,'-') as mlo,SLOT as slotId,SUBSLOT as subSlotId, "
					+" COALESCE(BILL_NO,'-') as blNo,coalesce(NULLIF(STACK_TYPE,''),'-')as stack, SUM(M20) AS m20,SUM(M40) AS m40,SUM(D20) AS d20,SUM(D40) AS d40,SUM(R20) AS r20, "
					+" SUM(R40) AS r40,SUM(OOG20) AS OOG20,SUM(OOG40) AS OOG40,SUM(DI20) AS dI20,SUM(DI40) AS dI40,SUM(RI20) AS rI20,SUM(RI40) AS rI40 , "
					+" SUM(IM51_20) AS im20, SUM(IM51_40) AS im40, SUM(FLEXI_20) AS flexi20,SUM(FLEXI_40) AS flexi40,sum(mi20) as mI20,sum(mi40) as mI40,sum(weight)::numeric weight "
					+" FROM "+viewName+"  where  "+ whereCond 
					+" GROUP BY POL,POL_SEQ,POD,FPOD,MLO_CODE,SLOT,SUBSLOT,BILL_NO,coalesce(NULLIF(STACK_TYPE,''),'-') ORDER BY POL_SEQ";
		return slotviewQuery;
	}
	
	private String finalSlotTsQuery(String voyage, String polName, String podName, String slotAc, String stack, String fpod, String subslot, String mlo) {
		String slotviewQuery;
		String whereCond = "";
		whereCond = "voyage = '" + voyage + "'";

		if (!("").equals(polName)) {
			whereCond += " and trim(POL_SEQ) ||'-'||POL IN (" + polName + ")";
		}
		if (!("").equals(podName)) {
			String podarray=podName.replaceAll("'", "");
			String pod1[]=podarray.split(",");
			podName="";
			for(String obj :pod1){
				podName += podName.equals("") ? "'"+obj.substring(obj.indexOf("-")+1) +"'" : ",'"+obj.substring(obj.indexOf("-")+1)+"'";
			}
			whereCond += " and POD IN (" + podName + ")";
		}
		
		if (!("").equals(slotAc)) {
			whereCond = whereCond + " and SLOT ='" + slotAc + "'";
		}
		if (!("").equals(stack)) {
			whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
		}
		
		
		if (!("").equals(fpod)) {
			whereCond += " and fpod in ('" + fpod + "')";
		}
		
		if (!("").equals(subslot)) {
			whereCond += " and subslot ='" + subslot + "'";
		}
		
		if (!("").equals(mlo)) {
			whereCond += " and mlo_code in ('" + mlo + "')";
		}
		
		slotviewQuery="SELECT POL as pol,trim(POL_SEQ) as portSequence,POD as pod,FPOD as fpod,COALESCE(MLO_CODE,'-') as mlo,SLOT as slotId,SUBSLOT as subSlotId, "
					+" COALESCE(book_dtl_id,'-') as bookDetailId,COALESCE(STACK_TYPE,'-')as stack, SUM(M20) AS m20,SUM(M40) AS m40,SUM(D20) AS d20,SUM(D40) AS d40,SUM(R20) AS r20, "
					+" SUM(R40) AS r40,SUM(OOG20) AS OOG20,SUM(OOG40) AS OOG40,SUM(DI20) AS dI20,SUM(DI40) AS dI40,SUM(RI20) AS rI20,SUM(RI40) AS rI40 , "
					+" SUM(IM51_20) AS im20, SUM(IM51_40) AS im40, SUM(FLEXI_20) AS flexi20,SUM(FLEXI_40) AS flexi40,sum(mi20) as mI20,sum(mi40) as mI40,sum(weight)::numeric weight  "
					+" FROM slot_sum_total_fls_ts  where  "+ whereCond 
					+" GROUP BY POL,POL_SEQ,POD,FPOD,MLO_CODE,SLOT,SUBSLOT,book_dtl_id,STACK_TYPE ORDER BY POL_SEQ";
		return slotviewQuery;
	}
	
	@SuppressWarnings("deprecation")
	private List<LoadingSummaryContainerBean> valuesToLoadMap(List<Map<String, Object>> rows, int id, String vessel, 
			String sid, List<LoadingSummaryContainerBean> slotStatusDetails,
			String companyCode, Map<String, ArrayList<LoadingSummaryContainerBean>> objMap, 
			Map<String, String> containerMapForSameMlo,String queryName, Map<String, ArrayList<LoadingSummaryContainerBean>> objSlotTSMap) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<>();
		LoadingSummaryContainerBean objLoadingSummaryBean = null;
		System.out.println("FLS-Opening time ==============>"+CommonExcelUtils.getCurrentTimeStamp());
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("voyage_id"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));
				objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
				objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BOOK_DTL_ID"))));
				objLoadingSummaryBean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SAILING_DT"))));
				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO_SHORT_NAME"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_NAME"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));
				String fpod = objLoadingSummaryBean.getFpod();
				if (objLoadingSummaryBean.getPod().equalsIgnoreCase(objLoadingSummaryBean.getFpod())) {
					objLoadingSummaryBean.setFpod("-");
				}
				objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
				objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
				objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
				objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
				objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
				objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
				objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
				objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
				objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
				objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
				objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
				objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
				objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
				objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
				objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
				objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
				objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
				
				objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
				  
				objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
				objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
				
				objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
				objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
				objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
				objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
				
				objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
				objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
				objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
				objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
				objLoadingSummaryBean.setFlag(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("flag"))));
				objLoadingSummaryBean.setTotalTues(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("NO_OF_TEUS")))));
				objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble((String.valueOf(row.get("TOTAL_WEIGHT")))));
				objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPMENT"))));
				objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("REMARKS")))
						+ ((objLoadingSummaryBean.getShipment().equals("-")) ? "" : '-' + objLoadingSummaryBean.getShipment()));
				String remarks=CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("REMARKS"))).toLowerCase();
				objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("WO_NO"))));
				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("STACK_TYPE"))));
				objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INCHARGE"))));
				objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("invoicetoName"))));
				objLoadingSummaryBean.setApprvdBy(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("APPROVED_BY"))));
				objLoadingSummaryBean.setApprovedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("apprvdDate"))));
				objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPPER_ID"))));
				objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
				objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("SUBSLOT"))));
				objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("SUBSLOT_name"))));
				objLoadingSummaryBean.setTotalMoves(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("TOTAL_MOVES"))));
				objLoadingSummaryBean.setTotalEmpty(calculateTotalValues("Total Empty", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalRefer(calculateTotalValues("Total Refer", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotaloogSlot(calculateTotalValues("Total OogSlot", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalEmptyMoves(calculateTotalValues("Total Empty Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalLadenMoves(calculateTotalValues("Total Latent Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("special"))));
				objLoadingSummaryBean.setExvoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("EXVOYAGE"))));
				objLoadingSummaryBean.setPolIsoCode(CommonExcelUtils.checkEmptyString((String) (row.get("polIsoCode"))));
				objLoadingSummaryBean.setPodIsoCode(CommonExcelUtils.checkEmptyString((String) (row.get("podIsoCode"))));
				objLoadingSummaryBean.setFpodIsoCode(CommonExcelUtils.checkEmptyString((String) (row.get("fpodIsoCode"))));
				objLoadingSummaryBean.setOriginalPol(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("origianlPol"))));
				objLoadingSummaryBean.setOriginalPod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("origianlfpod"))));
				objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BILLING_TERMS"))));
				if(sid.equals("0")){
					//if (objLoadingSummaryBean.getFlag() >= 2 || objLoadingSummaryBean.getBookDetailId().equals("-")) {
					if (objLoadingSummaryBean.getBookDetailId().equals("-")) {
						objLoadingSummaryBean.setSlotStatusFlag(true);
					}else if(remarks.contains("bundle")){
						int count=0;
						if(objLoadingSummaryBean.getFlag() <=1){
							count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,objLoadingSummaryBean.getBlNo());	
						}if(objLoadingSummaryBean.getFlag() >= 2){
							count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBookDtlNoExist,objLoadingSummaryBean.getBookDetailId());
						}
						objLoadingSummaryBean.setSlotStatusFlag(count > 0 ? true :false);
					}else {
						if(objLoadingSummaryBean.getFlag() <=1){
							objLoadingSummaryBean.setSlotStatusFlag(getSlotStatusViewV4(objLoadingSummaryBean,
									fpod,slotStatusDetails,companyCode,objMap,containerMapForSameMlo,queryName));
						}else if(objLoadingSummaryBean.getFlag() >= 2){
							objLoadingSummaryBean.setSlotStatusFlag(getSlotStatusViewForTs(objLoadingSummaryBean,
									fpod,companyCode,objSlotTSMap,containerMapForSameMlo));
						}
					}
					if (id >= 1) {
						if (!objLoadingSummaryBean.isSlotStatusFlag()) {
								List<FinalLoadingSummaryContainerBean> alContResult = getcontainerMapValues(objLoadingSummaryBean, vessel, fpod);
								if (alContResult.size() > 0) {
									objLoadingSummaryBean.setFinalloadingSummarContBean(alContResult);
									objLoadingSummaryBean.setFlsContavailable(true);
								} else {
									objLoadingSummaryBean.setFinalloadingSummarContBean(new ArrayList<FinalLoadingSummaryContainerBean>());
									objLoadingSummaryBean.setFlsContavailable(false);
								}
						}
						
					}
				}
				alResultLoadingSummary.add(objLoadingSummaryBean);
			}
			if(id >= 1 && id != 3){
				int i=0;
				for(int index=0;index<alResultLoadingSummary.size();index++){
					if(index == 0){
						alResultLoadingSummary.get(index).setContainerPairID(i);
					}else{
						for(String currentStackVal : alResultLoadingSummary.get(index).getStack().split(",")) {
							for(String previousstackVal :alResultLoadingSummary.get(index-1).getStack().split(",")) {
							
							if(alResultLoadingSummary.get(index).getPol().equalsIgnoreCase(alResultLoadingSummary.get(index-1).getPol()) 
									&& alResultLoadingSummary.get(index).getPortSequence().equalsIgnoreCase(alResultLoadingSummary.get(index-1).getPortSequence())
									&& alResultLoadingSummary.get(index).getPodSequence().equalsIgnoreCase(alResultLoadingSummary.get(index-1).getPodSequence())
									&& alResultLoadingSummary.get(index).getPod().equalsIgnoreCase(alResultLoadingSummary.get(index-1).getPod())
									&& alResultLoadingSummary.get(index).getMlo().equalsIgnoreCase(alResultLoadingSummary.get(index-1).getMlo()) 
									&& alResultLoadingSummary.get(index).getSlotId().equalsIgnoreCase(alResultLoadingSummary.get(index-1).getSlotId())
									&& currentStackVal.equalsIgnoreCase(previousstackVal)){
									alResultLoadingSummary.get(index).setContainerPairID(alResultLoadingSummary.get(index-1).getContainerPairID());
									break;
								}else {
									i+=1;
									alResultLoadingSummary.get(index).setContainerPairID(i);	
									break;
								}
						}
					}
				}
			}
		}
			System.out.println("FLS-Closing time =======================>" +CommonExcelUtils.getCurrentTimeStamp());
	}
		return alResultLoadingSummary;

	}


	@SuppressWarnings("deprecation")
	private boolean getSlotStatusViewV4(LoadingSummaryContainerBean objloadingSummaryDtlValue, String fpod,
			List<LoadingSummaryContainerBean> slotStatusDetails,String companyCode, Map<String, ArrayList<LoadingSummaryContainerBean>> objMap,Map<String, String> sameRecordsToMapExistorNot,String queryNam) {
			boolean flag = false;
			String defaultFlag = "Red";
			int containerMapOrNot=1;
			if (objloadingSummaryDtlValue.getStack().contains(",")) {
				String stackarray[]=objloadingSummaryDtlValue.getStack().replaceAll("\\s", "").split(",");
				for(String stack :stackarray){
					String valuMloKey=objloadingSummaryDtlValue.getPortSequence()+"~"+objloadingSummaryDtlValue.getPol()+"~"+objloadingSummaryDtlValue.getPodSequence()
							+"~"+objloadingSummaryDtlValue.getPod()+"~"+fpod+"~"+objloadingSummaryDtlValue.getMlo()+"~"+objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()
							+"~"+stack;
					if(sameRecordsToMapExistorNot.containsKey(valuMloKey)){
						containerMapOrNot=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,objloadingSummaryDtlValue.getBlNo());
						break;
					}
				}
			}else{
				String valuMloKey=objloadingSummaryDtlValue.getPortSequence()+"~"+objloadingSummaryDtlValue.getPol()+"~"+objloadingSummaryDtlValue.getPodSequence()
						+"~"+objloadingSummaryDtlValue.getPod()+"~"+fpod+"~"+objloadingSummaryDtlValue.getMlo()+"~"+objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()
						+"~"+objloadingSummaryDtlValue.getStack();		
				if(sameRecordsToMapExistorNot.containsKey(valuMloKey)){
					containerMapOrNot=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,objloadingSummaryDtlValue.getBlNo());
				}
			}
			
			if(containerMapOrNot > 0){
			
			if (objloadingSummaryDtlValue.getStack().contains(",")) {
					String stackarray[] = objloadingSummaryDtlValue.getStack().replaceAll("\\s", "").split(",");
					int sm20 = 0, sm40 = 0, sd20 = 0, sd40 = 0, sr20 = 0, sr40 = 0;
					int soog20 = 0, soog40 = 0, sdi20 = 0, sdi40 = 0,sdi45 = 0, sri20 = 0, sri40 = 0, sim20 = 0, sim40 = 0, sflexi20 = 0, sflexi40 = 0,smi20=0,smi40=0;
					double sweight = 0.0;
					for (String stack : stackarray) {
						String loadingKey = objloadingSummaryDtlValue.getPortSequence() + "~" + objloadingSummaryDtlValue.getPol() + "~"
								+ objloadingSummaryDtlValue.getPod() + "~" + fpod + "~" + objloadingSummaryDtlValue.getMlo() + "~"
								+ objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()+"~" + stack;
						if (objMap.containsKey(loadingKey)) {
							ArrayList<LoadingSummaryContainerBean> alresult = objMap.get(loadingKey);
							for (LoadingSummaryContainerBean rowIterate : alresult) {
								if (rowIterate.getBlNo().equals(objloadingSummaryDtlValue.getBlNo())) {
									sm20 += rowIterate.getM20();
									sm40 += rowIterate.getM40();
									sd20 += rowIterate.getD20();
									sd40 += rowIterate.getD40();
									sr20 += rowIterate.getR20();
									sr40 += rowIterate.getR40();
									soog20 += rowIterate.getOOG20();
									soog40 += rowIterate.getOOG40();
									sdi20 += rowIterate.getdI20();
									sdi40 += rowIterate.getdI40();
									sdi45 += rowIterate.getdI45();
									sri20 += rowIterate.getrI20();
									sri40 += rowIterate.getrI40();
									sim20 += rowIterate.getIm20();
									sim40 += rowIterate.getIm40();
									sflexi20 += rowIterate.getFlexi20();
									sflexi40 += rowIterate.getFlexi40();
									smi20 +=rowIterate.getmI20();
									smi40 +=rowIterate.getmI40();
									sweight += rowIterate.getWeight();
								} else if (rowIterate.getBlNo().equals("-")) {
									sm20 += rowIterate.getM20();
									sm40 += rowIterate.getM40();
									sd20 += rowIterate.getD20();
									sd40 += rowIterate.getD40();
									sr20 += rowIterate.getR20();
									sr40 += rowIterate.getR40();
									soog20 += rowIterate.getOOG20();
									soog40 += rowIterate.getOOG40();
									sdi20 += rowIterate.getdI20();
									sdi40 += rowIterate.getdI40();
									sdi45 += rowIterate.getdI45();
									sri20 += rowIterate.getrI20();
									sri40 += rowIterate.getrI40();
									sim20 += rowIterate.getIm20();
									sim40 += rowIterate.getIm40();
									sflexi20 += rowIterate.getFlexi20();
									sflexi40 += rowIterate.getFlexi40();
									smi20 +=rowIterate.getmI20();
									smi40 +=rowIterate.getmI40();
									sweight += rowIterate.getWeight();
								}
							}
						} else {
							System.out.println("Key Not Exist Multi stack" + loadingKey);
						}
					}
					
					defaultFlag = checkValuesEqual(sm20, objloadingSummaryDtlValue.getM20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sm40, objloadingSummaryDtlValue.getM40()+objloadingSummaryDtlValue.getM45());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sd20, objloadingSummaryDtlValue.getD20());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = checkValuesEqual(sd40, objloadingSummaryDtlValue.getD40()+objloadingSummaryDtlValue.getD45());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = checkValuesEqual(sr20, objloadingSummaryDtlValue.getR20());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = checkValuesEqual(sr40, objloadingSummaryDtlValue.getR40());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = checkValuesEqual(soog20, objloadingSummaryDtlValue.getOOG20());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = checkValuesEqual(soog40, objloadingSummaryDtlValue.getOOG40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sdi20, objloadingSummaryDtlValue.getdI20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sdi40, objloadingSummaryDtlValue.getdI40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sri20, objloadingSummaryDtlValue.getrI20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sri40, objloadingSummaryDtlValue.getrI40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sim20, objloadingSummaryDtlValue.getIm20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
	
					defaultFlag = checkValuesEqual(sim40, objloadingSummaryDtlValue.getIm40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
	
					defaultFlag = checkValuesEqual(sflexi20, objloadingSummaryDtlValue.getFlexi20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(sflexi40, objloadingSummaryDtlValue.getFlexi40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(smi20, objloadingSummaryDtlValue.getmI20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = checkValuesEqual(smi40, objloadingSummaryDtlValue.getmI40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					
				///////weight based variance checked only for slot swap and dead freight activity type voyages/////
					String voyageActivity = getVoyageActivity(objloadingSummaryDtlValue.getVoyage());
					if(voyageActivity.toUpperCase().matches("A0004|A0009")){
						defaultFlag = checkValuesEqualDouble(sweight, objloadingSummaryDtlValue.getWeight());
						if (defaultFlag.equals("Red")) {
							return false;
						}
					}else{
						
					}
					

				} else {
					String loadingKey = objloadingSummaryDtlValue.getPortSequence() + "~" + objloadingSummaryDtlValue.getPol() + "~"
							+ objloadingSummaryDtlValue.getPod() + "~" + fpod + "~" + objloadingSummaryDtlValue.getMlo() + "~"
							+ objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()+ "~" + objloadingSummaryDtlValue.getStack();
					if (objMap.containsKey(loadingKey)) {
						ArrayList<LoadingSummaryContainerBean> alresult = objMap.get(loadingKey);
						for (LoadingSummaryContainerBean rowIterate : alresult) {
							if (rowIterate.getBlNo().equals(objloadingSummaryDtlValue.getBlNo())) {
								defaultFlag = copareTwovalues(rowIterate, objloadingSummaryDtlValue, companyCode);
								break;
							} else if (rowIterate.getBlNo().equals("-")) {
								defaultFlag = copareTwovalues(rowIterate, objloadingSummaryDtlValue, companyCode);
								break;
							}
						}
					} else {
						System.out.println("Key Not Exist" + loadingKey);
					}
				}
			}
			if(objloadingSummaryDtlValue.getTotalTues() == 0){
				String stack1="";
				if (!objloadingSummaryDtlValue.getStack().equals("-")) {
					stack1 = objloadingSummaryDtlValue.getStack().trim();
					if (objloadingSummaryDtlValue.getStack().contains(",")) {
						stack1 = objloadingSummaryDtlValue.getStack().trim().replaceAll(",", "','").replaceAll("\\s", "");

					}
				}

			if (!objloadingSummaryDtlValue.getStack().equals("-")) {
					stack1 = " STACK_TYPE IN ('" + stack1 + "')";
				} else {
					stack1 = " (STACK_TYPE is null or stack_type = '')";
				}
				String newQuery = "	SELECT COALESCE(SUM(M20 + M40 + D20 + D40 + R20 + R40 + OOG20 + OOG40 + DI20  + DI40 + RI20 + RI40 + IM51_20 +  IM51_40 ),0) AS total" 
						+ "  FROM " + queryNam + " where VOYAGE='" + objloadingSummaryDtlValue.getVoyage() + "' AND POL= '"
						+ objloadingSummaryDtlValue.getPol() + "' AND " + " POL_SEQ= '" + objloadingSummaryDtlValue.getPortSequence() + "' AND POD= '"
						+ objloadingSummaryDtlValue.getPod() + "' AND FPOD= '" + fpod + "'  AND SLOT= '" + objloadingSummaryDtlValue.getSlotId()
						+ "'  AND MLO_CODE= '" + objloadingSummaryDtlValue.getMlo() + "' AND " + stack1 + "  AND BILL_NO ='"
				+ objloadingSummaryDtlValue.getBlNo() + "'";
				int count1 = jdbcTemplate.queryForInt(newQuery);
//				if(count1 == 0){
//					 newQuery = "	SELECT COALESCE(SUM(M20 + M40 + D20 + D40 + R20 + R40 + OOG20 + OOG40 + DI20  + DI40 + RI20 + RI40 + IM51_20 +  IM51_40 ),0) AS total" 
//							+ "  FROM " + queryNam + " where VOYAGE='" + objloadingSummaryDtlValue.getVoyage() + "' AND POL= '"
//							+ objloadingSummaryDtlValue.getPol() + "' AND " + " POL_SEQ= '" + objloadingSummaryDtlValue.getPortSequence() + "' AND POD= '"
//							+ objloadingSummaryDtlValue.getPod() + "' AND FPOD= '" + fpod + "'  AND SLOT= '" + objloadingSummaryDtlValue.getSlotId()
//							+ "'  AND MLO_CODE= '" + objloadingSummaryDtlValue.getMlo() + "' AND " + stack1 + " AND BILL_NO  IS NULL";
//
//					 count1 = jdbcTemplate.queryForInt(newQuery);
//				}
				
				defaultFlag =count1 == 0  ? "Green" : "Red";
			}
	
			flag = defaultFlag.equals("Red") ? false : true;
			
		return flag;
	}

	@SuppressWarnings("deprecation")
	private boolean getSlotStatusViewForTs(LoadingSummaryContainerBean objloadingSummaryDtlValue, String fpod, String companyCode,
			Map<String, ArrayList<LoadingSummaryContainerBean>> objSlotTSMap, Map<String, String> sameRecordsToMapExistorNot) {
		boolean flag = false;
		String defaultFlag = "Red";
		int containerMapOrNot=1;
		if (objloadingSummaryDtlValue.getStack().contains(",")) {
			String stackarray[]=objloadingSummaryDtlValue.getStack().replaceAll("\\s", "").split(",");
			for(String stack :stackarray){
				String valuMloKey=objloadingSummaryDtlValue.getPortSequence()+"~"+objloadingSummaryDtlValue.getPol()+"~"+objloadingSummaryDtlValue.getPodSequence()
						+"~"+objloadingSummaryDtlValue.getPod()+"~"+fpod+"~"+objloadingSummaryDtlValue.getMlo()+"~"+objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()
						+"~"+stack;
				if(sameRecordsToMapExistorNot.containsKey(valuMloKey)){
					containerMapOrNot=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBookDtlNoExist,objloadingSummaryDtlValue.getBookDetailId());
					break;
				}
			}
		}else{
			String valuMloKey=objloadingSummaryDtlValue.getPortSequence()+"~"+objloadingSummaryDtlValue.getPol()+"~"+objloadingSummaryDtlValue.getPodSequence()
					+"~"+objloadingSummaryDtlValue.getPod()+"~"+fpod+"~"+objloadingSummaryDtlValue.getMlo()+"~"+objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()
					+"~"+objloadingSummaryDtlValue.getStack();		
			if(sameRecordsToMapExistorNot.containsKey(valuMloKey)){
				containerMapOrNot=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBookDtlNoExist,objloadingSummaryDtlValue.getBookDetailId());
			}
		}
		
		if(containerMapOrNot > 0){
		
		if (objloadingSummaryDtlValue.getStack().contains(",")) {
				String stackarray[] = objloadingSummaryDtlValue.getStack().replaceAll("\\s", "").split(",");
				int sm20 = 0, sm40 = 0, sd20 = 0, sd40 = 0, sr20 = 0, sr40 = 0;
				int soog20 = 0, soog40 = 0, sdi20 = 0, sdi40 = 0, sri20 = 0, sri40 = 0, sim20 = 0, sim40 = 0, sflexi20 = 0, sflexi40 = 0,smi20=0,smi40=0;
				for (String stack : stackarray) {
					String loadingKey = objloadingSummaryDtlValue.getPortSequence() + "~" + objloadingSummaryDtlValue.getPol() + "~"
							+ objloadingSummaryDtlValue.getPod() + "~" + fpod + "~" + objloadingSummaryDtlValue.getMlo() + "~"
							+ objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()+"~" + stack;
					if (objSlotTSMap.containsKey(loadingKey)) {
						ArrayList<LoadingSummaryContainerBean> alresult = objSlotTSMap.get(loadingKey);
						for (LoadingSummaryContainerBean rowIterate : alresult) {
							if (rowIterate.getBookDetailId().equals(objloadingSummaryDtlValue.getBookDetailId())) {
								sm20 += rowIterate.getM20();
								sm40 += rowIterate.getM40();
								sd20 += rowIterate.getD20();
								sd40 += rowIterate.getD40();
								sr20 += rowIterate.getR20();
								sr40 += rowIterate.getR40();
								soog20 += rowIterate.getOOG20();
								soog40 += rowIterate.getOOG40();
								sdi20 += rowIterate.getdI20();
								sdi40 += rowIterate.getdI40();
								sri20 += rowIterate.getrI20();
								sri40 += rowIterate.getrI40();
								sim20 += rowIterate.getIm20();
								sim40 += rowIterate.getIm40();
								sflexi20 += rowIterate.getFlexi20();
								sflexi40 += rowIterate.getFlexi40();
								smi20 +=rowIterate.getmI20();
								smi40 +=rowIterate.getmI40();
							} else if (CommonUtil.returnEmptyForNull(rowIterate.getBlNo()).equals("-")) {
								sm20 += rowIterate.getM20();
								sm40 += rowIterate.getM40();
								sd20 += rowIterate.getD20();
								sd40 += rowIterate.getD40();
								sr20 += rowIterate.getR20();
								sr40 += rowIterate.getR40();
								soog20 += rowIterate.getOOG20();
								soog40 += rowIterate.getOOG40();
								sdi20 += rowIterate.getdI20();
								sdi40 += rowIterate.getdI40();
								sri20 += rowIterate.getrI20();
								sri40 += rowIterate.getrI40();
								sim20 += rowIterate.getIm20();
								sim40 += rowIterate.getIm40();
								sflexi20 += rowIterate.getFlexi20();
								sflexi40 += rowIterate.getFlexi40();
								smi20 +=rowIterate.getmI20();
								smi40 +=rowIterate.getmI40();
							}
						}
					} else {
						System.out.println("Key Not Exist Multi stack" + loadingKey);
					}
				}
				
				defaultFlag = checkValuesEqual(sm20, objloadingSummaryDtlValue.getM20());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sm40, objloadingSummaryDtlValue.getM40()+objloadingSummaryDtlValue.getM45());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sd20, objloadingSummaryDtlValue.getD20());
				if (defaultFlag.equals("Red")) {
					return false;
				}

				defaultFlag = checkValuesEqual(sd40, objloadingSummaryDtlValue.getD40()+objloadingSummaryDtlValue.getD45());
				if (defaultFlag.equals("Red")) {
					return false;
				}

				defaultFlag = checkValuesEqual(sr20, objloadingSummaryDtlValue.getR20());
				if (defaultFlag.equals("Red")) {
					return false;
				}

				defaultFlag = checkValuesEqual(sr40, objloadingSummaryDtlValue.getR40());
				if (defaultFlag.equals("Red")) {
					return false;
				}

				defaultFlag = checkValuesEqual(soog20, objloadingSummaryDtlValue.getOOG20());
				if (defaultFlag.equals("Red")) {
					return false;
				}

				defaultFlag = checkValuesEqual(soog40, objloadingSummaryDtlValue.getOOG40());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sdi20, objloadingSummaryDtlValue.getdI20());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sdi40, objloadingSummaryDtlValue.getdI40());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sri20, objloadingSummaryDtlValue.getrI20());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sri40, objloadingSummaryDtlValue.getrI40());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sim20, objloadingSummaryDtlValue.getIm20());
				if (defaultFlag.equals("Red")) {
					return false;
				}

				defaultFlag = checkValuesEqual(sim40, objloadingSummaryDtlValue.getIm40());
				if (defaultFlag.equals("Red")) {
					return false;
				}

				defaultFlag = checkValuesEqual(sflexi20, objloadingSummaryDtlValue.getFlexi20());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(sflexi40, objloadingSummaryDtlValue.getFlexi40());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(smi20, objloadingSummaryDtlValue.getmI20());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				defaultFlag = checkValuesEqual(smi40, objloadingSummaryDtlValue.getmI40());
				if (defaultFlag.equals("Red")) {
					return false;
				}
				

			} else {
				String loadingKey = objloadingSummaryDtlValue.getPortSequence() + "~" + objloadingSummaryDtlValue.getPol() + "~"
						+ objloadingSummaryDtlValue.getPod() + "~" + fpod + "~" + objloadingSummaryDtlValue.getMlo() + "~"
						+ objloadingSummaryDtlValue.getSlotId()+"~"+objloadingSummaryDtlValue.getSubSlotId()+ "~" + objloadingSummaryDtlValue.getStack();
				if (objSlotTSMap.containsKey(loadingKey)) {
					ArrayList<LoadingSummaryContainerBean> alresult = objSlotTSMap.get(loadingKey);
					for (LoadingSummaryContainerBean rowIterate : alresult) {
						if (rowIterate.getBookDetailId().equals(objloadingSummaryDtlValue.getBookDetailId())) {
							defaultFlag = copareTwovalues(rowIterate, objloadingSummaryDtlValue, companyCode);
							break;
						} else if (rowIterate.getBookDetailId().equals("-")) {
							defaultFlag = copareTwovalues(rowIterate, objloadingSummaryDtlValue, companyCode);
							break;
						}
					}
				} else {
					System.out.println("Key Not Exist" + loadingKey);
				}
			}
		}
		flag = defaultFlag.equals("Red") ? false : true;
		
	return flag;

	}

	private String copareTwovalues(LoadingSummaryContainerBean rowIterate, LoadingSummaryContainerBean objloadingSummaryDtlValue,String company) {
		String defaultFlag="Red";
		defaultFlag=checkValuesEqual(rowIterate.getM20(),objloadingSummaryDtlValue.getM20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=checkValuesEqual(rowIterate.getM40(),objloadingSummaryDtlValue.getM40()+objloadingSummaryDtlValue.getM45());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=checkValuesEqual(rowIterate.getD20(),objloadingSummaryDtlValue.getD20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		defaultFlag=checkValuesEqual(rowIterate.getD40(),objloadingSummaryDtlValue.getD40()+objloadingSummaryDtlValue.getD45() );
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		
		defaultFlag=checkValuesEqual(rowIterate.getR20(),objloadingSummaryDtlValue.getR20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		defaultFlag=checkValuesEqual(rowIterate.getR40(),objloadingSummaryDtlValue.getR40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		defaultFlag=checkValuesEqual(rowIterate.getOOG20(),objloadingSummaryDtlValue.getOOG20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
	
		defaultFlag=checkValuesEqual(rowIterate.getOOG40(),objloadingSummaryDtlValue.getOOG40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=checkValuesEqual(rowIterate.getdI20(),objloadingSummaryDtlValue.getdI20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=checkValuesEqual(rowIterate.getdI40(),objloadingSummaryDtlValue.getdI40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=checkValuesEqual(rowIterate.getrI20(),objloadingSummaryDtlValue.getrI20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=checkValuesEqual(rowIterate.getrI40(),objloadingSummaryDtlValue.getrI40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=checkValuesEqual(rowIterate.getIm20(),objloadingSummaryDtlValue.getIm20());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}

		defaultFlag = checkValuesEqual(rowIterate.getIm40(), objloadingSummaryDtlValue.getIm40());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}

		defaultFlag = checkValuesEqual(rowIterate.getFlexi20(), objloadingSummaryDtlValue.getFlexi20());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}
		defaultFlag = checkValuesEqual(rowIterate.getFlexi40(), objloadingSummaryDtlValue.getFlexi40());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}
		defaultFlag = checkValuesEqual(rowIterate.getmI20(), objloadingSummaryDtlValue.getmI20());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}
		defaultFlag = checkValuesEqual(rowIterate.getmI40(), objloadingSummaryDtlValue.getmI40());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}
		
	///////weight based variance checked only for slot swap and dead freight activity type voyages/////
		String voyageActivity = getVoyageActivity(objloadingSummaryDtlValue.getVoyage());
		if(voyageActivity.toUpperCase().matches("A0004|A0009")){
			defaultFlag = checkValuesEqualDouble(rowIterate.getWeight(), objloadingSummaryDtlValue.getWeight());
			if (defaultFlag.equals("Red")) {
				return "Red";
			}
		}else{
		}
		
		return defaultFlag.equals("Red") ? "Red" : "Green";
	}

	private String finalViewQueryTrans(String voyage, String polName, String podName, String slotAc, String stack, String fpod, String subslot, String mlo) {
			String viewQuery;
			String whereCond = "";
			whereCond = "lo.voyage_id = '" + voyage + "'";
				if (!("").equals(polName)) {
					whereCond += " and trim(lo.PORT_SEQUENCE) ||'-'||lo.pol IN (" + polName + ")";
				}
				if (!("").equals(podName)) {
					whereCond += " and trim(lo.POD_SEQ) ||'-'||lo.POD IN (" + podName + ")";
				}
				
				if (!("").equals(slotAc)) {
					whereCond += " and lo.SLOT_CODE ='" + slotAc + "'";
				}
				if (!("").equals(stack)) {
					whereCond += " and lo.STACK_TYPE ='" + stack + "'";
				}
				
				
				if (!("").equals(fpod)) {
					whereCond += " and lo.fpod in ('" + fpod + "')";
				}
				
				if (!("").equals(subslot)) {
					whereCond += " and lo.subslot ='" + subslot + "'";
				}
				
				if (!("").equals(mlo)) {
					whereCond += " and lo.mlo in ('" + mlo + "')";
				}
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				boolean agentId = userDetails.isAgent();
				 if(agentId){
					 whereCond += " and (lo.pol IN (" + userDetails.getUserPortStr() + ") or  lo.pod IN (" + userDetails.getUserPortStr() + "))";
					  
				 }
				
				viewQuery = "SELECT bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt, 'dd/MM/yyyy hh24:mi') AS SAILING_DT, "
						+ " lo.MLO,get_company(lo.mlo) AS mlo_short_name,lo.POL	,lo.PORT_SEQUENCE ,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20 "
						+ " ,lo.M40	,lo.M45	,lo.D20	,lo.D40	,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40 "
						+ " ,lo.DI20	,lo.DI40,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 ,lo.FLEXI_20	,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT::numeric(18,2) as TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS "
						+ " ,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20	,lo.IMCO_40	,lo.STACK_type	,lo.INCHARGE	,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName ,case when null_or_empty(lo.SHIPMENT) then 'FI/FO' else lo.SHIPMENT end as SHIPMENT	,lo.SHIPPER_id "
						+ " ,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE	,get_company(lo.SLOT_CODE) AS slot_name	,lo.LOADING_DT	,lo.flag "
						+ " ,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0)) AS total20 "
						+ " ,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + COALESCE(lo.IMCO_40, 0)) AS TOTAL40 "
						+ " ,to_char(lo.approved_dt, 'dd/MM/yyyy hh24:mi') AS apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.BILLING_TERMS "
						+ " ,lo.Total_Moves	,lo.special	,(SELECT port_iso_code	FROM port_master	WHERE port_code = lo.pol	) polIsoCode "
						+ " ,(	SELECT port_iso_code		FROM port_master		WHERE port_code = lo.pod	) podIsoCode "
						+ " ,CASE WHEN lo.pod = lo.fpod	THEN ''	ELSE (SELECT port_iso_code	FROM port_master	WHERE port_code = lo.fpod	)	END AS fpodIsoCode,trd.pol as origianlPol,trd.fpod as origianlfpod "
						+ " FROM loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl ON bl.loading_no = lo.LOADING_ID LEFT JOIN BOOKING_REQUEST_DETAIL BRD ON BRD.BOOK_DTL_ID=lo.BOOK_DTL_ID LEFT JOIN TRANSHIPMENT_REQUEST_DETAIL TRD on BRD.TRANSHIPMENT_DTL_ID=TRD.TRANSHIPMENT_DTL_ID where "
						+ whereCond + "AND lo.approved_by is not null AND lo.approved_dt is not null and lo.flag::int > 1  order by lo.sailing_dt,lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.approved_dt,lo.mlo";
				
				System.out.println(viewQuery);

				
			return viewQuery;
	}

	@Override
	public boolean UpdateContainerDtlsTsSlotMsgDtl(String bookDetailId,String slotmsgDtlId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isUpdate = false;
		Map<String,SlotMessageDTO> oldSlotObjMap=new HashMap<>();
		try {
			
			String slotMSgdtlArray=slotmsgDtlId.replaceAll("'", "");
			String slotMSgdtlArray1[]=slotMSgdtlArray.trim().split(",");
			for(String slomsgId:slotMSgdtlArray1){
				SlotMessageDTO oldObject = jdbcTemplate.queryForObject(FinalLoadingSummaryQueryUtil.GET_FILTERED_SLOT_MESSAGE_DTL, new Object[] { slomsgId }, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
				oldSlotObjMap.put(slomsgId,oldObject);	
			}
			
			String sUpdateNullExistingDetails = "update slot_msg_dtl set book_dtl_id=null where book_dtl_id ='" + bookDetailId + "'";
			jdbcTemplate.update(sUpdateNullExistingDetails);

			String sUpdateContainerQuery = "update slot_msg_dtl set book_dtl_id ='" + bookDetailId + "',MODIFIED_BY='"+userDetails.getUserId()+"',MODIFIED_DATE=NOW()  where SLOT_MSG_DTL_ID in (" + slotmsgDtlId + ")";
			
			
			
			int count = jdbcTemplate.update(sUpdateContainerQuery);
			
			String sUpdateTransDischargeQuery = "UPDATE TRANS_DISCHARGE_LOAD SET  BOOK_DTL_ID =NULL,CURR_VOYAGE=NULL,CURR_ROTATION=NULL,CURR_VESSEL=NULL,CURR_PORTSEQ=NULL where  container_no||check_digit not in (select container_no from slot_msg_dtl where slot_msg_dtl_id in ("+slotmsgDtlId+")) and book_dtl_id ='" + bookDetailId + "'";
			
			int transcount = jdbcTemplate.update(sUpdateTransDischargeQuery);
		
			if (count > 0) {
				isUpdate = true;
				for(String slomsgId:slotMSgdtlArray1){
					SlotMessageDTO newObject = jdbcTemplate.queryForObject(FinalLoadingSummaryQueryUtil.GET_FILTERED_SLOT_MESSAGE_DTL, new Object[] { slomsgId }, new BeanPropertyRowMapper<>(SlotMessageDTO.class));
					if(oldSlotObjMap.containsKey(slomsgId)){
						UserLog userLog = userlogDao.userLogForUpdate(oldSlotObjMap.get(slomsgId), newObject, slomsgId, userDetails.getUserId());
						auditLogDao.auditLogForUpdate(oldSlotObjMap.get(slomsgId), newObject, userLog, slomsgId);	
					}
					
				}
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		return isUpdate;
	

	}

	@Override
	public boolean checkTSContainer(String voyage, String bookDetailId, String containerNo) {
		boolean validation = false;
		try {
		    String sUpdateTransDischargeQuery = "select count(*) from trans_discharge_load  where curr_voyage='"+voyage+"' and book_dtl_id='"+bookDetailId+"' and (container_no||check_digit) not in ("+containerNo+") "; 
			int countContainer = jdbcTemplate.queryForObject(sUpdateTransDischargeQuery, Integer.class);
			if (countContainer > 0) {
				validation = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return validation;
	}

	@Override
	public String getPolForAgent(String voyage, String portList) {
		List<Map<String, Object>> portRows = null;
		String port="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if(portList != null){
				if(!userDetails.isAgent()){
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX') and vt.voyage_id= '"+voyage+"')>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						portRows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyage });
					}else{
						String query = "and  ( from_port_id in (" + portList + ") ) ";
						portRows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyage });
					}
				}else{
					String query = "and  ( from_port_id in (" + portList + ") ) ";
					portRows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyage });
				}
			}else{
				portRows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_POD, new Object[] { voyage });	
			}
			for (Map<String,Object> row : portRows) {
				String from_port_id = String.valueOf(row.get("from_port_id"));
				String port_sequence = String.valueOf(row.get("port_sequence"));
				port += port.equals("") ? port_sequence + "-" + from_port_id : ","+port_sequence + "-" + from_port_id;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePortList", e);
		}
		return port.trim();

	}
	
	private String getVoyageActivity(String voyage ) {
		String activity = new String();
		try{
			activity = jdbcTemplate.queryForObject(FlsSlotVarianceQueryUtil.GET_VOYAGE_ACTIVITY, String.class,voyage);
		}catch(Exception e){
			e.printStackTrace();
		}
		return activity;
	}

	@Override
	public List<LoadingSummaryBean> getSlotHeaderListDF(String voyage, String pol, String pod, String slotAc,
			String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		ArrayList<LoadingSummaryBean> alResult = new ArrayList<>();
		String viewQuery = "";
		String whereCond = "", mlo = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());
			
			whereCond = "lo.voyage_id = '" + voyage + "'";
		
			if (!("").equals(mlo)) {
				whereCond += " and lo.mlo in (get_cust_gen_code('" + mlo + "'))";
			}

			viewQuery = "select distinct SLOT_CODE, get_company(SLOT_CODE) as slot_name  from loading_summary lo  where " + whereCond
					+ "AND lo.approved_by is not null AND lo.approved_dt is not null and lo.billing_terms in ('DF','D/F') order by slot_name";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setSlotId(rows.get("SLOT_CODE").toString());
					objLoadingSummaryBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummaryBean.setColumn20("20'S");
					objLoadingSummaryBean.setColumn40("40'S");
					objLoadingSummaryBean.setColumntotal("Total Teus");
					objLoadingSummaryBean.setColumnWeight("Weight");
					objLoadingSummaryBean.setColumnSlotLoss("Slot Loss");
					alResult.add(objLoadingSummaryBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public List<LoadingSummarySlotBean> getViewSlotwithPortListDF(String voyage, String pol, String pod, String slotAc,
			String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		ArrayList<LoadingSummarySlotBean> alResultslotport = new ArrayList<>();
		String viewQuery = "";
		String whereCond = "", mlo = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {
			
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());

			whereCond = "voyage_id = '" + voyage + "'";

			if (!("").equals(mlo)) {
				whereCond += " and mlo in (get_cust_gen_code('" + mlo + "'))";
			}

			viewQuery = "select pol,pod,PORT_SEQUENCE,sum(total20) as finaltotal20,sum(total40) as finaltotal40,sum(weight) as finalweight,sum(totaltues) as finaltotal,sum(oogslotLoss) As finalSlotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null and billing_terms in ('DF','D/F') )temp  group by SLOT_CODE,pol,pod,PORT_SEQUENCE )temp1 group by pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE::integer,pol,pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")).trim());
					objLoadingSummarySlotBean.setFinaltotal20(Integer.parseInt(String.valueOf(rows.get("finaltotal20"))));
					objLoadingSummarySlotBean.setFinaltota40(Integer.parseInt(String.valueOf(rows.get("finaltotal40"))));
					objLoadingSummarySlotBean.setFinaltotalweight(Double.parseDouble(String.valueOf(rows.get("finalweight"))));
					objLoadingSummarySlotBean.setFinaltotaltues(Integer.parseInt(String.valueOf(rows.get("finaltotal"))));
					objLoadingSummarySlotBean.setFinalTotalSlotLoss(Integer.parseInt(String.valueOf(rows.get("finalSlotLoss"))));
					alResultslotport.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResultslotport;
	}

	@Override
	public List<LoadingSummarySlotBean> getSlotBasedTotalListDF(String voyage, String pol, String pod, String slotAc,
			String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		ArrayList<LoadingSummarySlotBean> alResult = new ArrayList<>();
		String viewQuery = "", whereCond = "",fpod = "", subslot = "", mlo = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {
			
			mlo = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getMloshtname());

			whereCond = "voyage_id = '" + voyage + "'";
			
			if (!("").equals(mlo)) {
				whereCond += " and mlo in (get_cust_gen_code('" + mlo + "'))";
			}

			viewQuery = "select pol,pod,PORT_SEQUENCE, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null and billing_terms in ('DF','D/F')) temp group by SLOT_CODE,pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE,pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setSlotid(rows.get("SLOT_CODE").toString());
					objLoadingSummarySlotBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")).trim());
					objLoadingSummarySlotBean.setTotal20(Integer.parseInt(String.valueOf(rows.get("total20"))));
					objLoadingSummarySlotBean.setTota40(Integer.parseInt(String.valueOf(rows.get("total40"))));
					objLoadingSummarySlotBean.setTotalweight(Double.parseDouble(String.valueOf(rows.get("weight"))));
					objLoadingSummarySlotBean.setTotaltues(Integer.parseInt(String.valueOf(rows.get("totaltues"))));
					objLoadingSummarySlotBean.setTotalSlotLoss(Integer.parseInt(String.valueOf(rows.get("oogslotLoss"))));
					alResult.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public FinalLoadingSummaryAuditBean getRowAuditTrail(String loadingId) throws CustomException {
		FinalLoadingSummaryAuditBean objAuditBean = null;
		try {
			MapSqlParameterSource objParams = new MapSqlParameterSource();
			objParams.addValue("loadingId", loadingId);
			List<FinalLoadingSummaryAuditBean> alResult = namedParameterJdbcTemplate.query(
					FinalLoadingSummaryQueryUtil.GET_ROW_AUDIT_TRAIL, objParams,
					new BeanPropertyRowMapper<>(FinalLoadingSummaryAuditBean.class));
			if (!alResult.isEmpty()) {
				objAuditBean = alResult.get(0);
			}
		} catch (DataAccessException e) {
			throw new CustomException();
		}
		return objAuditBean;
	}
}
