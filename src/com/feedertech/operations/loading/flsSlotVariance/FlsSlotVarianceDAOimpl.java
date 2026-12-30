package com.feedertech.operations.loading.flsSlotVariance;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryQueryUtil;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;

@Repository
public class FlsSlotVarianceDAOimpl extends Thread implements FlsSlotVarianceDAO  {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FlsSlotVarianceDAOimpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ThreadPoolTaskExecutor taskExecutor; 

	/* New Code Added for Slot Variance */

	@Override
	public List<FlsSlotVarianceSlotBean> getViewSlotVarianceSummary(String voyage, String pol, int polSequence, String pod, String slotAc, String customer) {
		ArrayList<FlsSlotVarianceSlotBean> alResult = new ArrayList<>();
		String viewQuery = "", whereCond = "";
		FlsSlotVarianceSlotBean objFlsSlotVarianceBean = null;
		int sNo = 1;
		try {
			
			jdbcTemplate.queryForList(FlsSlotVarianceQueryUtil.VERESK_VARIANCE_CHECK);
			System.out.println("FLS-SLOT-Opening time ==============>" + CommonExcelUtils.getCurrentTimeStamp());

			whereCond = " and lo.voyage_id = '" + voyage + "' ";

			if (!("").equals(pol)) {
				whereCond = whereCond + " and (concat(trim(lo.PORT_SEQUENCE),'-',trim(lo.pol)) in (" + pol + "))";
			}

			if (!("").equals(pod)) {
				whereCond = whereCond + " and lo.pod ='" + pod + "'";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
			}

			if (!("").equals(customer)) {
				whereCond = whereCond + " and lo.MLO ='" + customer + "'";
			}

			viewQuery = "select distinct bl.bl_no,lo.loading_id,lo.VOYAGE_ID,lo.MLO,lo.POL,lo.POD,lo.slot_code,lo.FPOD,lo.PORT_SEQUENCE,lo.stack_type,lo.special,lo.subslot from "
					+ " loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID  where lo.APPROVED_BY is not null and lo.no_of_teus > 0  and lo.BL_GENERATED !='C'  " + whereCond + " and Lower(lo.remarks) NOT LIKE '%bundle%' and bl.bl_no is not null order by lo.slot_code,lo.POL,lo.POD,lo.MLO ";
// and bl_no in ('BL0002972','BL0002991')
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			
			System.out.println("Variance search Query = "+viewQuery+" - result = "+rowsToIterate.size());
			
			int resCount = 1;
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {

					objFlsSlotVarianceBean = new FlsSlotVarianceSlotBean();

					int lim5120 = 0, lim5140 = 0 ,lflexi20 = 0 , lflexi40 = 0, lri20 = 0, lri40 = 0, ld20 = 0, ld40 = 0, ldi20 = 0, ldi40 = 0, lmi20 = 0, lmi40 = 0, lr20 = 0, lr40 = 0, lo20 = 0, lo40 = 0, lm20 = 0, lm40 = 0, lt20 = 0, lt40 = 0, ltotal = 0;
					int sim5120 = 0, sim5140 = 0 ,sflexi20 = 0, sflexi40 = 0, sri20 = 0, sri40 = 0, sd20 = 0, sd40 = 0, sdi20 = 0, sdi40 = 0, smi20 = 0, smi40 = 0, sr20 = 0, sr40 = 0, so20 = 0, so40 = 0, sm20 = 0, sm40 = 0, st20 = 0, st40 = 0, stotal = 0;
					int vim5120 = 0, vim5140 = 0 ,vflexi20 = 0 , vflexi40 = 0, vri20 = 0, vri40 = 0, vd20 = 0, vd40 = 0, vdi20 = 0, vdi40 = 0, vmi20 = 0, vmi40 = 0, vr20 = 0, vr40 = 0, vo20 = 0, vo40 = 0, vm20 = 0, vm40 = 0, vt20 = 0, vt40 = 0, vtotal = 0;
					double lweight = 0.0;
					double sweight = 0.0;
					double vweight = 0.0;
					
					String loadingId = rows.get("loading_id").toString();
					
					String blNo = "";
					
					if (rows.get("bl_no") != null)
					blNo = rows.get("bl_no").toString();
										
					String flsVoyage = rows.get("VOYAGE_ID").toString();
					String flsCust = rows.get("MLO").toString();
					String flsPol = rows.get("POL").toString();
					String flsPolSeq = rows.get("PORT_SEQUENCE").toString().trim();
					String flsPod = rows.get("POD").toString();
					String flsFpod = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("FPOD")));
					String flsSlot = rows.get("slot_code").toString();
					String flsSubSlot = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("subslot")));
					String flsStack = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("stack_type")));
					
					String voaygeActivity = getVoyageActivity(flsVoyage); 
					String checkForMapping = "select count(LOADING_ID) from (select bl.BL_NO,lo.voyage_id,lo.LOADING_ID from loading_summary lo " +
							" LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where " +
							" lo.loading_id in( SELECT  d.loading_id FROM LOADING_SUMMARY d  Inner join " +
							" (WITH DATA AS(SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type  FROM LOADING_SUMMARY " +
							"  where  voyage_id='"+flsVoyage+"'  ),   T as   (SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, " +
							"  UNNEST(CASE WHEN string_to_array(stack_type, ',') <> '{}' then string_to_array(stack_type, ',') ELSE '{null}' END)as stack_type FROM DATA   ) " +
							" select pol, pod,  fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type, count(*)   from T " +
							"  group by pol, pod, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type   having count(*) >1) c on c.pol=d.pol and c.pod=d.pod and " +
							"  (c.FPOD=d.FPOD or ( c.FPOD is null and d.FPOD is null ))  and c.MLO=d.MLO and c.SLOT_CODE=d.SLOT_CODE  " +

//							" and  null_or_empty(c.stack_type,null)=null_or_empty(d.stack_type,null) "+

						 "	 and   (c.stack_type= any(string_to_array(d.stack_type, ',') ) or ( c.stack_type is null and d.stack_type is null ) or ( c.stack_type ='' and d.stack_type  ='' ))  "+

							" and c.SUBSLOT =d.SUBSLOT  and c.PORT_SEQUENCE=d.PORT_SEQUENCE " +
							"  WHERE d.voyage_id ='"+flsVoyage+"' ) AND (Lower(lo.remarks) NOT LIKE '%bundle%' or lo.remarks::text is null or lo.remarks::text='') " +
							" and lo.bl_generated != 'C' and lo.approved_by is not null AND lo.approved_dt is not null) temp where temp.LOADING_ID = ? " ; 
					
					int mapCount = jdbcTemplate.queryForInt(checkForMapping,new Object[]{loadingId});
					int blCount = jdbcTemplate.queryForInt(InvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
					
					List<Map<String, Object>> rows2=new ArrayList<>();
					
					if(!flsStack.isEmpty()){
						objFlsSlotVarianceBean.setStack(flsStack);
						if(blCount > 0){
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
						}else{
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT,new Object[]{loadingId,flsStack});	
						}
					}else{
						if(blCount > 0){
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
						}else{
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_OUT_SLOT,new Object[]{loadingId});	
						}
					}
					
					System.out.println(resCount +" loadingId = "+loadingId+" Stack = "+flsStack+" blCount = "+blCount+" Query result = "+rows2.size() );
					resCount++;
					
					
					if (rows2.size() == 1) {
						for (Map<String, Object> rowsToItearte : rows2) {


							lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
							lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

							lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
							lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

							lo20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
							lo40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));
							
							ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
							ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));
							
							lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
							lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

							ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
							ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));
							
							lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
							lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));
							
							lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
							lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
							lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
							lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));
							lweight = Double.parseDouble(String.valueOf(rowsToItearte.get("weight")));

							sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
							sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

							sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
							sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

							sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
							sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

							so20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
							so40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

							sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
							sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

							sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
							sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));
							
							smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
							smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));
							
							
							sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
							sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
							sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
							sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));
							sweight = Double.parseDouble(String.valueOf(rowsToItearte.get("s_weight")));

							vd20 = ld20 - sd20;
							vd40 = ld40 - sd40;
							vdi20 = ldi20 - sdi20;
							vdi40 = ldi40 - sdi40;
							
							vmi20 = lmi20 - smi20;
							vmi40 = lmi40 - smi40;
							
							vr20 = lr20 - sr20;
							vr40 = lr40 - sr40;
							vo20 = lo20 - so20;
							vo40 = lo40 - so40;
							vm20 = lm20 - sm20;
							vm40 = lm40 - sm40;
							vri20 = lri20 - sri20;
							vri40 = lri40 - sri40;
							
							vim5120 = lim5120 - sim5120;
							vim5140 = lim5140 - sim5140;
							vflexi20 = lflexi20 - sflexi20;
							vflexi40 = lflexi40 - sflexi40;
							
							///////weight based variance checked only for slot swap and dead freight activity type voyages/////
							if(voaygeActivity.toUpperCase().matches("A0004|A0009")){
								vweight = lweight - sweight;
							}else{
								vweight = 0.0;
							}
							
//							lt20 = ld20 + ldi20 + lmi20 + lr20 + lo20 + lm20 + lri20 + lim5120 + lflexi20;
//							lt40 = ld40 + ldi40 + lmi40 + lr40 + lo40 + lm40 + lri40 + lim5140 + lflexi40; 
//							
//							st20 = sd20 + sdi20 + smi20 + sr20 + so20 + sm20 + sri20 + sim5120 + sflexi20;
//							st40 = sd40 + sdi40 + smi40 + sr40 + so40 + sm40 + sri40 + sim5140 + sflexi40;
							
							lt20 = ld20 + lm20 + lr20 + lo20;
							lt40 = ld40 + lm40 + lr40 + lo40; 
							
							st20 = sd20 + sm20 + sr20 + so20;
							st40 = sd40 + sm40 + sr40 + so40;
							
							vt20 = (lt20 - st20);
							vt40 = (lt40 - st40);
									
							

							if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || vo20 != 0 || vo40 != 0 || vm20 != 0
									|| vm40 != 0 || vri20 != 0 || vri40 != 0
									|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || vt20 != 0 || vt40 != 0 || !(vweight>-2 && vweight<2) ) {

								objFlsSlotVarianceBean.setsNo(sNo);
								sNo++;
								objFlsSlotVarianceBean.setPol(flsPol);
								objFlsSlotVarianceBean.setPod(flsPod);

								if (flsFpod != null) {
									objFlsSlotVarianceBean.setFpod(flsFpod);
								} else {
									objFlsSlotVarianceBean.setFpod("");
								}
								objFlsSlotVarianceBean.setSlot(getCustomerShortName(flsSlot));
								objFlsSlotVarianceBean.setSubSlot(getCustomerShortName(flsSubSlot));
								objFlsSlotVarianceBean.setCust(getCustomerShortName(flsCust));
								

								objFlsSlotVarianceBean.setLd20(ld20);
								objFlsSlotVarianceBean.setLd40(ld40);
								objFlsSlotVarianceBean.setLdi20(ldi20);
								objFlsSlotVarianceBean.setLdi40(ldi40);
								
								objFlsSlotVarianceBean.setLmi20(lmi20);
								objFlsSlotVarianceBean.setLmi40(lmi40);
								
								objFlsSlotVarianceBean.setLr20(lr20);
								objFlsSlotVarianceBean.setLr40(lr40);
								objFlsSlotVarianceBean.setLo20(lo20);
								objFlsSlotVarianceBean.setLo40(lo40);
								objFlsSlotVarianceBean.setLm20(lm20);
								objFlsSlotVarianceBean.setLm40(lm40);
								objFlsSlotVarianceBean.setLri20(lri20);
								objFlsSlotVarianceBean.setLri40(lri40);
								objFlsSlotVarianceBean.setLim5120(lim5120);
								objFlsSlotVarianceBean.setLim5140(lim5140);
								objFlsSlotVarianceBean.setLflexi20(lflexi20);
								objFlsSlotVarianceBean.setLflexi40(lflexi40);
								objFlsSlotVarianceBean.setLweight(lweight);

								objFlsSlotVarianceBean.setSd20(sd20);
								objFlsSlotVarianceBean.setSd40(sd40);
								objFlsSlotVarianceBean.setSdi20(sdi20);
								objFlsSlotVarianceBean.setSdi40(sdi40);
								
								objFlsSlotVarianceBean.setSmi20(smi20);
								objFlsSlotVarianceBean.setSmi40(smi40);
								
								objFlsSlotVarianceBean.setSr20(sr20);
								objFlsSlotVarianceBean.setSr40(sr40);
								objFlsSlotVarianceBean.setSo20(so20);
								objFlsSlotVarianceBean.setSo40(so40);
								objFlsSlotVarianceBean.setSm20(sm20);
								objFlsSlotVarianceBean.setSm40(sm40);
								objFlsSlotVarianceBean.setSri20(sri20);
								objFlsSlotVarianceBean.setSri40(sri40);
								objFlsSlotVarianceBean.setSim5120(sim5120);
								objFlsSlotVarianceBean.setSim5140(sim5140);
								objFlsSlotVarianceBean.setSflexi20(sflexi20);
								objFlsSlotVarianceBean.setSflexi40(sflexi40);
								objFlsSlotVarianceBean.setSweight(sweight);

								objFlsSlotVarianceBean.setVd20(vd20);
								objFlsSlotVarianceBean.setVd40(vd40);
								objFlsSlotVarianceBean.setVdi20(vdi20);
								objFlsSlotVarianceBean.setVdi40(vdi40);
								
								objFlsSlotVarianceBean.setVmi20(vmi20);
								objFlsSlotVarianceBean.setVmi40(vmi40);
								
								objFlsSlotVarianceBean.setVr20(vr20);
								objFlsSlotVarianceBean.setVr40(vr40);
								objFlsSlotVarianceBean.setVo20(vo20);
								objFlsSlotVarianceBean.setVo40(vo40);
								objFlsSlotVarianceBean.setVm20(vm20);
								objFlsSlotVarianceBean.setVm40(vm40);
								objFlsSlotVarianceBean.setVri20(vri20);
								objFlsSlotVarianceBean.setVri40(vri40);
								objFlsSlotVarianceBean.setVim5120(vim5120);
								objFlsSlotVarianceBean.setVim5140(vim5140);
								objFlsSlotVarianceBean.setVflexi20(vflexi20);
								objFlsSlotVarianceBean.setVflexi40(vflexi40);
								objFlsSlotVarianceBean.setVweight(vweight);

								objFlsSlotVarianceBean.setLt20(lt20);
								objFlsSlotVarianceBean.setLt40(lt40);
								objFlsSlotVarianceBean.setLtotal(ltotal);

								objFlsSlotVarianceBean.setSt20(st20);
								objFlsSlotVarianceBean.setSt40(st40);
								objFlsSlotVarianceBean.setStotal(stotal);

								objFlsSlotVarianceBean.setVt20(vt20);
								objFlsSlotVarianceBean.setVt40(vt40);
								objFlsSlotVarianceBean.setVtotal(vtotal);
								objFlsSlotVarianceBean.setBlNo(blNo);
								
								if(mapCount > 0){
								objFlsSlotVarianceBean.setNeedContMap("NEED");	
								}else{
								objFlsSlotVarianceBean.setNeedContMap("NO NEED");	
								}
								System.out.println("FLS slot var SL no = "+sNo);
								alResult.add(objFlsSlotVarianceBean);
								

							} 
						}
					}
					
					
				}
			}
			System.out.println("FLS-SLOT-Closing time ==============>" + CommonExcelUtils.getCurrentTimeStamp());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}
	
	@Override
	public List<FlsSlotVarianceSlotBean> SlotMessageVarianceCheck(String voyage, String pol, int polSequence, String pod, String slotAc, String customer) {
		ArrayList<FlsSlotVarianceSlotBean> alResult = new ArrayList<>();
		String viewQuery = "", whereCond = "";
		FlsSlotVarianceSlotBean objFlsSlotVarianceBean = null;
		int sNo = 1;
		try {
			
			jdbcTemplate.queryForList(FlsSlotVarianceQueryUtil.VERESK_VARIANCE_CHECK);
			System.out.println("FLS-SLOT-Opening time ==============>" + CommonExcelUtils.getCurrentTimeStamp());

			whereCond = " and lo.voyage_id = '" + voyage + "' ";

			if (!("").equals(pol)) {
				whereCond = whereCond + " and (concat(trim(lo.PORT_SEQUENCE),'-',trim(lo.pol)) in (" + pol + "))";
			}

			if (!("").equals(pod)) {
				whereCond = whereCond + " and lo.pod ='" + pod + "'";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
			}

			if (!("").equals(customer)) {
				whereCond = whereCond + " and lo.MLO ='" + customer + "'";
			}

			viewQuery = "select distinct bl.bl_no,lo.loading_id,lo.VOYAGE_ID,lo.MLO,lo.POL,lo.POD,lo.slot_code,lo.FPOD,lo.PORT_SEQUENCE,lo.stack_type,lo.special,lo.subslot from "
					+ " loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID  where lo.APPROVED_BY is not null and lo.no_of_teus > 0  and lo.BL_GENERATED !='C'  " + whereCond + " and Lower(lo.remarks) NOT LIKE '%bundle%'  order by lo.slot_code,lo.POL,lo.POD,lo.MLO ";
// and bl_no in ('BL0002972','BL0002991')
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			
			System.out.println("Variance search Query = "+viewQuery+" - result = "+rowsToIterate.size());
			
			int resCount = 1;
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {

					objFlsSlotVarianceBean = new FlsSlotVarianceSlotBean();

					int lim5120 = 0, lim5140 = 0 ,lflexi20 = 0 , lflexi40 = 0, lri20 = 0, lri40 = 0, ld20 = 0, ld40 = 0, ldi20 = 0, ldi40 = 0, lmi20 = 0, lmi40 = 0, lr20 = 0, lr40 = 0, lo20 = 0, lo40 = 0, lm20 = 0, lm40 = 0, lt20 = 0, lt40 = 0, ltotal = 0;
					int sim5120 = 0, sim5140 = 0 ,sflexi20 = 0, sflexi40 = 0, sri20 = 0, sri40 = 0, sd20 = 0, sd40 = 0, sdi20 = 0, sdi40 = 0, smi20 = 0, smi40 = 0, sr20 = 0, sr40 = 0, so20 = 0, so40 = 0, sm20 = 0, sm40 = 0, st20 = 0, st40 = 0, stotal = 0;
					int vim5120 = 0, vim5140 = 0 ,vflexi20 = 0 , vflexi40 = 0, vri20 = 0, vri40 = 0, vd20 = 0, vd40 = 0, vdi20 = 0, vdi40 = 0, vmi20 = 0, vmi40 = 0, vr20 = 0, vr40 = 0, vo20 = 0, vo40 = 0, vm20 = 0, vm40 = 0, vt20 = 0, vt40 = 0, vtotal = 0;
					double lweight = 0.0;
					double sweight = 0.0;
					double vweight = 0.0;
					
					String loadingId = rows.get("loading_id").toString();
					
					String blNo = "";
					
					if (rows.get("bl_no") != null)
					blNo = rows.get("bl_no").toString();
										
					String flsVoyage = rows.get("VOYAGE_ID").toString();
					String flsCust = rows.get("MLO").toString();
					String flsPol = rows.get("POL").toString();
					String flsPolSeq = rows.get("PORT_SEQUENCE").toString().trim();
					String flsPod = rows.get("POD").toString();
					String flsFpod = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("FPOD")));
					String flsSlot = rows.get("slot_code").toString();
					String flsSubSlot = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("subslot")));
					String flsStack = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("stack_type")));
					
					String voaygeActivity = getVoyageActivity(flsVoyage); 
					String checkForMapping = "select count(LOADING_ID) from (select bl.BL_NO,lo.voyage_id,lo.LOADING_ID from loading_summary lo " +
							" LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where " +
							" lo.loading_id in( SELECT  d.loading_id FROM LOADING_SUMMARY d  Inner join " +
							" (WITH DATA AS(SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type  FROM LOADING_SUMMARY " +
							"  where  voyage_id='"+flsVoyage+"'  ),   T as   (SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, " +
							"  UNNEST(CASE WHEN string_to_array(stack_type, ',') <> '{}' then string_to_array(stack_type, ',') ELSE '{null}' END)as stack_type FROM DATA   ) " +
							" select pol, pod,  fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type, count(*)   from T " +
							"  group by pol, pod, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type   having count(*) >1) c on c.pol=d.pol and c.pod=d.pod and " +
							"  (c.FPOD=d.FPOD or ( c.FPOD is null and d.FPOD is null ))  and c.MLO=d.MLO and c.SLOT_CODE=d.SLOT_CODE  " +

//							" and  null_or_empty(c.stack_type,null)=null_or_empty(d.stack_type,null) "+

						 "	 and   (c.stack_type= any(string_to_array(d.stack_type, ',') ) or ( c.stack_type is null and d.stack_type is null ) or ( c.stack_type ='' and d.stack_type  ='' ))  "+

							" and c.SUBSLOT =d.SUBSLOT  and c.PORT_SEQUENCE=d.PORT_SEQUENCE " +
							"  WHERE d.voyage_id ='"+flsVoyage+"' ) AND (Lower(lo.remarks) NOT LIKE '%bundle%' or lo.remarks::text is null or lo.remarks::text='') " +
							" and lo.bl_generated != 'C' and lo.approved_by is not null AND lo.approved_dt is not null) temp where temp.LOADING_ID = ? " ; 
					
					int mapCount = jdbcTemplate.queryForInt(checkForMapping,new Object[]{loadingId});
					int blCount = jdbcTemplate.queryForInt(InvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
					
					List<Map<String, Object>> rows2=new ArrayList<>();
					
					if(!flsStack.isEmpty()){
						objFlsSlotVarianceBean.setStack(flsStack);
						if(blCount > 0){
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
						}else{
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT,new Object[]{loadingId,flsStack});	
						}
					}else{
						if(blCount > 0){
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
						}else{
							rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_OUT_SLOT,new Object[]{loadingId});	
						}
					}
					
					System.out.println(resCount +" loadingId = "+loadingId+" Stack = "+flsStack+" blCount = "+blCount+" Query result = "+rows2.size() );
					resCount++;
					
					
					if (rows2.size() == 1) {
						for (Map<String, Object> rowsToItearte : rows2) {


							lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
							lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

							lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
							lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

							lo20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
							lo40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));
							
							ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
							ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));
							
							lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
							lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

							ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
							ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));
							
							lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
							lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));
							
							lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
							lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
							lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
							lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));
							lweight = Double.parseDouble(String.valueOf(rowsToItearte.get("weight")));

							sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
							sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

							sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
							sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

							sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
							sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

							so20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
							so40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

							sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
							sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

							sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
							sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));
							
							smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
							smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));
							
							
							sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
							sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
							sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
							sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));
							sweight = Double.parseDouble(String.valueOf(rowsToItearte.get("s_weight")));

							vd20 = ld20 - sd20;
							vd40 = ld40 - sd40;
							vdi20 = ldi20 - sdi20;
							vdi40 = ldi40 - sdi40;
							
							vmi20 = lmi20 - smi20;
							vmi40 = lmi40 - smi40;
							
							vr20 = lr20 - sr20;
							vr40 = lr40 - sr40;
							vo20 = lo20 - so20;
							vo40 = lo40 - so40;
							vm20 = lm20 - sm20;
							vm40 = lm40 - sm40;
							vri20 = lri20 - sri20;
							vri40 = lri40 - sri40;
							
							vim5120 = lim5120 - sim5120;
							vim5140 = lim5140 - sim5140;
							vflexi20 = lflexi20 - sflexi20;
							vflexi40 = lflexi40 - sflexi40;
							
							///////weight based variance checked only for slot swap and dead freight activity type voyages/////
							if(voaygeActivity.toUpperCase().matches("A0004|A0009")){
								vweight = lweight - sweight;
							}else{
								vweight = 0.0;
							}
							
//							lt20 = ld20 + ldi20 + lmi20 + lr20 + lo20 + lm20 + lri20 + lim5120 + lflexi20;
//							lt40 = ld40 + ldi40 + lmi40 + lr40 + lo40 + lm40 + lri40 + lim5140 + lflexi40; 
//							
//							st20 = sd20 + sdi20 + smi20 + sr20 + so20 + sm20 + sri20 + sim5120 + sflexi20;
//							st40 = sd40 + sdi40 + smi40 + sr40 + so40 + sm40 + sri40 + sim5140 + sflexi40;
							
							lt20 = ld20 + lm20 + lr20 + lo20;
							lt40 = ld40 + lm40 + lr40 + lo40; 
							
							st20 = sd20 + sm20 + sr20 + so20;
							st40 = sd40 + sm40 + sr40 + so40;
							
							vt20 = (lt20 - st20);
							vt40 = (lt40 - st40);
									
							

							if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || vo20 != 0 || vo40 != 0 || vm20 != 0
									|| vm40 != 0 || vri20 != 0 || vri40 != 0
									|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || vt20 != 0 || vt40 != 0 || !(vweight>-2 && vweight<2) ) {

								objFlsSlotVarianceBean.setsNo(sNo);
								sNo++;
								objFlsSlotVarianceBean.setPol(flsPol);
								objFlsSlotVarianceBean.setPod(flsPod);

								if (flsFpod != null) {
									objFlsSlotVarianceBean.setFpod(flsFpod);
								} else {
									objFlsSlotVarianceBean.setFpod("");
								}
								objFlsSlotVarianceBean.setSlot(getCustomerShortName(flsSlot));
								objFlsSlotVarianceBean.setSubSlot(getCustomerShortName(flsSubSlot));
								objFlsSlotVarianceBean.setCust(getCustomerShortName(flsCust));
								

								objFlsSlotVarianceBean.setLd20(ld20);
								objFlsSlotVarianceBean.setLd40(ld40);
								objFlsSlotVarianceBean.setLdi20(ldi20);
								objFlsSlotVarianceBean.setLdi40(ldi40);
								
								objFlsSlotVarianceBean.setLmi20(lmi20);
								objFlsSlotVarianceBean.setLmi40(lmi40);
								
								objFlsSlotVarianceBean.setLr20(lr20);
								objFlsSlotVarianceBean.setLr40(lr40);
								objFlsSlotVarianceBean.setLo20(lo20);
								objFlsSlotVarianceBean.setLo40(lo40);
								objFlsSlotVarianceBean.setLm20(lm20);
								objFlsSlotVarianceBean.setLm40(lm40);
								objFlsSlotVarianceBean.setLri20(lri20);
								objFlsSlotVarianceBean.setLri40(lri40);
								objFlsSlotVarianceBean.setLim5120(lim5120);
								objFlsSlotVarianceBean.setLim5140(lim5140);
								objFlsSlotVarianceBean.setLflexi20(lflexi20);
								objFlsSlotVarianceBean.setLflexi40(lflexi40);
								objFlsSlotVarianceBean.setLweight(lweight);

								objFlsSlotVarianceBean.setSd20(sd20);
								objFlsSlotVarianceBean.setSd40(sd40);
								objFlsSlotVarianceBean.setSdi20(sdi20);
								objFlsSlotVarianceBean.setSdi40(sdi40);
								
								objFlsSlotVarianceBean.setSmi20(smi20);
								objFlsSlotVarianceBean.setSmi40(smi40);
								
								objFlsSlotVarianceBean.setSr20(sr20);
								objFlsSlotVarianceBean.setSr40(sr40);
								objFlsSlotVarianceBean.setSo20(so20);
								objFlsSlotVarianceBean.setSo40(so40);
								objFlsSlotVarianceBean.setSm20(sm20);
								objFlsSlotVarianceBean.setSm40(sm40);
								objFlsSlotVarianceBean.setSri20(sri20);
								objFlsSlotVarianceBean.setSri40(sri40);
								objFlsSlotVarianceBean.setSim5120(sim5120);
								objFlsSlotVarianceBean.setSim5140(sim5140);
								objFlsSlotVarianceBean.setSflexi20(sflexi20);
								objFlsSlotVarianceBean.setSflexi40(sflexi40);
								objFlsSlotVarianceBean.setSweight(sweight);

								objFlsSlotVarianceBean.setVd20(vd20);
								objFlsSlotVarianceBean.setVd40(vd40);
								objFlsSlotVarianceBean.setVdi20(vdi20);
								objFlsSlotVarianceBean.setVdi40(vdi40);
								
								objFlsSlotVarianceBean.setVmi20(vmi20);
								objFlsSlotVarianceBean.setVmi40(vmi40);
								
								objFlsSlotVarianceBean.setVr20(vr20);
								objFlsSlotVarianceBean.setVr40(vr40);
								objFlsSlotVarianceBean.setVo20(vo20);
								objFlsSlotVarianceBean.setVo40(vo40);
								objFlsSlotVarianceBean.setVm20(vm20);
								objFlsSlotVarianceBean.setVm40(vm40);
								objFlsSlotVarianceBean.setVri20(vri20);
								objFlsSlotVarianceBean.setVri40(vri40);
								objFlsSlotVarianceBean.setVim5120(vim5120);
								objFlsSlotVarianceBean.setVim5140(vim5140);
								objFlsSlotVarianceBean.setVflexi20(vflexi20);
								objFlsSlotVarianceBean.setVflexi40(vflexi40);
								objFlsSlotVarianceBean.setVweight(vweight);

								objFlsSlotVarianceBean.setLt20(lt20);
								objFlsSlotVarianceBean.setLt40(lt40);
								objFlsSlotVarianceBean.setLtotal(ltotal);

								objFlsSlotVarianceBean.setSt20(st20);
								objFlsSlotVarianceBean.setSt40(st40);
								objFlsSlotVarianceBean.setStotal(stotal);

								objFlsSlotVarianceBean.setVt20(vt20);
								objFlsSlotVarianceBean.setVt40(vt40);
								objFlsSlotVarianceBean.setVtotal(vtotal);
								objFlsSlotVarianceBean.setBlNo(blNo);
								
								if(mapCount > 0){
								objFlsSlotVarianceBean.setNeedContMap("NEED");	
								}else{
								objFlsSlotVarianceBean.setNeedContMap("NO NEED");	
								}
								System.out.println("FLS slot var SL no = "+sNo);
								alResult.add(objFlsSlotVarianceBean);
								

							} 
						}
					}
					
					
				}
			}
			System.out.println("FLS-SLOT-Closing time ==============>" + CommonExcelUtils.getCurrentTimeStamp());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}
	
	@Override
	public List<FlsSlotVarianceSlotBean> getViewLsBookVarianceDetails(String voyage, String pol, String pod, String slotAc, String customer) {
		ArrayList<FlsSlotVarianceSlotBean> alResult = new ArrayList<>();
		String viewQuery = "", whereCond = "";
		FlsSlotVarianceSlotBean objFlsSlotVarianceBean = null;
		int sNo = 1;
		try {
			
//			jdbcTemplate.queryForList(FlsSlotVarianceQueryUtil.VERESK_VARIANCE_CHECK);
			System.out.println("FLS-SLOT-Opening time ==============>" + CommonExcelUtils.getCurrentTimeStamp());

			whereCond = " and lo.voyage_id = '" + voyage + "' ";

			if (!("").equals(pol )) {
				whereCond += " and trim(lo.PORT_SEQUENCE) ||'-'||lo.pol IN (" + pol + ")";
			}
			if (!("").equals(pod )) {
				whereCond += " and trim(lo.POD_SEQ) ||'-'||lo.POD IN (" + pod + ")";
			}
			
			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
			}

			if (!("").equals(customer)) {
				whereCond = whereCond + " and lo.MLO ='" + customer + "'";
			}

			viewQuery = "select distinct bl.bl_no,lo.loading_id,lo.VOYAGE_ID,lo.MLO,lo.POL,lo.POD,lo.slot_code,lo.FPOD,lo.PORT_SEQUENCE,lo.stack_type,lo.special,lo.subslot from "
					+ " loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID  where lo.APPROVED_BY is not null and lo.no_of_teus > 0   " + whereCond + "   order by lo.slot_code,lo.POL,lo.POD,lo.MLO ";
// and bl_no in ('BL0002972','BL0002991')
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			
			System.out.println("Variance search Query = "+viewQuery+" - result = "+rowsToIterate.size());
			
			int resCount = 1;
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {

					objFlsSlotVarianceBean = new FlsSlotVarianceSlotBean();

					int lim5120 = 0, lim5140 = 0 ,lflexi20 = 0 , lflexi40 = 0, lri20 = 0, lri40 = 0, ld20 = 0, ld40 = 0, ldi20 = 0, ldi40 = 0, lmi20 = 0, lmi40 = 0, lr20 = 0, lr40 = 0, lo20 = 0, lo40 = 0, lm20 = 0, lm40 = 0, lt20 = 0, lt40 = 0, ltotal = 0;
					int sim5120 = 0, sim5140 = 0 ,sflexi20 = 0, sflexi40 = 0, sri20 = 0, sri40 = 0, sd20 = 0, sd40 = 0, sdi20 = 0, sdi40 = 0, smi20 = 0, smi40 = 0, sr20 = 0, sr40 = 0, so20 = 0, so40 = 0, sm20 = 0, sm40 = 0, st20 = 0, st40 = 0, stotal = 0;
					int vim5120 = 0, vim5140 = 0 ,vflexi20 = 0 , vflexi40 = 0, vri20 = 0, vri40 = 0, vd20 = 0, vd40 = 0, vdi20 = 0, vdi40 = 0, vmi20 = 0, vmi40 = 0, vr20 = 0, vr40 = 0, vo20 = 0, vo40 = 0, vm20 = 0, vm40 = 0, vt20 = 0, vt40 = 0, vtotal = 0;
					double lweight = 0.0;
					double sweight = 0.0;
					double vweight = 0.0;
					
					String loadingId = rows.get("loading_id").toString();
					
					String blNo = "";
					
					if (rows.get("bl_no") != null)
					blNo = rows.get("bl_no").toString();
										
					String flsVoyage = rows.get("VOYAGE_ID").toString();
					String flsCust = rows.get("MLO").toString();
					String flsPol = rows.get("POL").toString();
					String flsPolSeq = rows.get("PORT_SEQUENCE").toString().trim();
					String flsPod = rows.get("POD").toString();
					String flsFpod = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("FPOD")));
					String flsSlot = rows.get("slot_code").toString();
					String flsSubSlot = rows.get("subslot").toString();
					String flsStack = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("stack_type")));
					
					String voaygeActivity = getVoyageActivity(flsVoyage); 
//					String checkForMapping = "select count(LOADING_ID) from (select bl.BL_NO,lo.voyage_id,lo.LOADING_ID from loading_summary lo " +
//							" LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where " +
//							" lo.loading_id in( SELECT  d.loading_id FROM LOADING_SUMMARY d  Inner join " +
//							" (WITH DATA AS(SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type  FROM LOADING_SUMMARY " +
//							"  where  voyage_id='"+flsVoyage+"'  ),   T as   (SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, " +
//							"  case when stack_type is not null then(regexp_split_to_table(stack_type, ',')) else null end as stack_type FROM DATA   ) " +
//							" select pol, pod,  fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type, count(*)   from T " +
//							"  group by pol, pod, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type   having count(*) >1) c on c.pol=d.pol and c.pod=d.pod and " +
//							"  (c.FPOD=d.FPOD or ( c.FPOD is null and d.FPOD is null ))  and c.MLO=d.MLO and c.SLOT_CODE=d.SLOT_CODE  " +
//
////							" and  null_or_empty(c.stack_type,null)=null_or_empty(d.stack_type,null) "+
//
//						 "	 and   (c.stack_type=d.stack_type or ( c.stack_type is null and d.stack_type is null ) or ( c.stack_type ='' and d.stack_type  ='' ))  "+
//
//							" and c.SUBSLOT =d.SUBSLOT  and c.PORT_SEQUENCE=d.PORT_SEQUENCE " +
//							"  WHERE d.voyage_id ='"+flsVoyage+"' ) AND (Lower(remarks) NOT LIKE '%bundle%' or remarks::text is null or remarks::text='') " +
//							" and lo.bl_generated != 'C' and lo.approved_by is not null AND lo.approved_dt is not null) temp where temp.LOADING_ID = ? " ; 
					
//					int mapCount = jdbcTemplate.queryForInt(checkForMapping,new Object[]{loadingId});
//					int blCount = jdbcTemplate.queryForInt(InvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
					
					List<Map<String, Object>> rows2=new ArrayList<>();
					
					rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_vs_BOOKING,new Object[]{loadingId});	
					
					resCount++;
					
					
					if (rows2.size() == 1) {
						for (Map<String, Object> rowsToItearte : rows2) {


							lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
							lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

							lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
							lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

							lo20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
							lo40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));
							
							ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
							ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));
							
							lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
							lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

							ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
							ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));
							
							lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
							lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));
							
							lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
							lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
							lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
							lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));
							lweight = Double.parseDouble(String.valueOf(rowsToItearte.get("weight")));

							sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
							sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

							sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
							sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

							sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
							sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

							so20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
							so40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

							sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
							sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

							sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
							sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));
							
							smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
							smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));
							
							
							sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
							sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
							sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
							sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));
							sweight = Double.parseDouble(String.valueOf(rowsToItearte.get("s_weight")));

							vd20 = ld20 - sd20;
							vd40 = ld40 - sd40;
							vdi20 = ldi20 - sdi20;
							vdi40 = ldi40 - sdi40;
							
							vmi20 = lmi20 - smi20;
							vmi40 = lmi40 - smi40;
							
							vr20 = lr20 - sr20;
							vr40 = lr40 - sr40;
							vo20 = lo20 - so20;
							vo40 = lo40 - so40;
							vm20 = lm20 - sm20;
							vm40 = lm40 - sm40;
							vri20 = lri20 - sri20;
							vri40 = lri40 - sri40;
							
							vim5120 = lim5120 - sim5120;
							vim5140 = lim5140 - sim5140;
							vflexi20 = lflexi20 - sflexi20;
							vflexi40 = lflexi40 - sflexi40;
							
							///////weight based variance checked only for slot swap and dead freight activity type voyages/////
							if(voaygeActivity.toUpperCase().matches("A0004|A0009")){
								vweight = lweight - sweight;
							}else{
								vweight = 0.0;
							}
							
							lt20 = ld20 + ldi20 + lmi20 + lr20 + lo20 + lm20 + lri20 + lim5120 + lflexi20;
							lt40 = ld40 + ldi40 + lmi40 + lr40 + lo40 + lm40 + lri40 + lim5140 + lflexi40; 
							
							st20 = sd20 + sdi20 + smi20 + sr20 + so20 + sm20 + sri20 + sim5120 + sflexi20;
							st40 = sd40 + sdi40 + smi40 + sr40 + so40 + sm40 + sri40 + sim5140 + sflexi40;
							
							vt20 = (lt20 - st20);
							vt40 = (lt40 - st40);
									
							

							if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || vo20 != 0 || vo40 != 0 || vm20 != 0
									|| vm40 != 0 || vri20 != 0 || vri40 != 0
									|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || vt20 != 0 || vt40 != 0 || !(vweight>-2 && vweight<2) ) {

								objFlsSlotVarianceBean.setsNo(sNo);
								sNo++;
								objFlsSlotVarianceBean.setPol(flsPol);
								objFlsSlotVarianceBean.setPod(flsPod);

								if (flsFpod != null) {
									objFlsSlotVarianceBean.setFpod(flsFpod);
								} else {
									objFlsSlotVarianceBean.setFpod("");
								}
								objFlsSlotVarianceBean.setSlot(getCustomerShortName(flsSlot));
								objFlsSlotVarianceBean.setSubSlot(getCustomerShortName(flsSubSlot));
								objFlsSlotVarianceBean.setCust(getCustomerShortName(flsCust));

								objFlsSlotVarianceBean.setLd20(ld20);
								objFlsSlotVarianceBean.setLd40(ld40);
								objFlsSlotVarianceBean.setLdi20(ldi20);
								objFlsSlotVarianceBean.setLdi40(ldi40);
								
								objFlsSlotVarianceBean.setLmi20(lmi20);
								objFlsSlotVarianceBean.setLmi40(lmi40);
								
								objFlsSlotVarianceBean.setLr20(lr20);
								objFlsSlotVarianceBean.setLr40(lr40);
								objFlsSlotVarianceBean.setLo20(lo20);
								objFlsSlotVarianceBean.setLo40(lo40);
								objFlsSlotVarianceBean.setLm20(lm20);
								objFlsSlotVarianceBean.setLm40(lm40);
								objFlsSlotVarianceBean.setLri20(lri20);
								objFlsSlotVarianceBean.setLri40(lri40);
								objFlsSlotVarianceBean.setLim5120(lim5120);
								objFlsSlotVarianceBean.setLim5140(lim5140);
								objFlsSlotVarianceBean.setLflexi20(lflexi20);
								objFlsSlotVarianceBean.setLflexi40(lflexi40);
								objFlsSlotVarianceBean.setLweight(lweight);

								objFlsSlotVarianceBean.setSd20(sd20);
								objFlsSlotVarianceBean.setSd40(sd40);
								objFlsSlotVarianceBean.setSdi20(sdi20);
								objFlsSlotVarianceBean.setSdi40(sdi40);
								
								objFlsSlotVarianceBean.setSmi20(smi20);
								objFlsSlotVarianceBean.setSmi40(smi40);
								
								objFlsSlotVarianceBean.setSr20(sr20);
								objFlsSlotVarianceBean.setSr40(sr40);
								objFlsSlotVarianceBean.setSo20(so20);
								objFlsSlotVarianceBean.setSo40(so40);
								objFlsSlotVarianceBean.setSm20(sm20);
								objFlsSlotVarianceBean.setSm40(sm40);
								objFlsSlotVarianceBean.setSri20(sri20);
								objFlsSlotVarianceBean.setSri40(sri40);
								objFlsSlotVarianceBean.setSim5120(sim5120);
								objFlsSlotVarianceBean.setSim5140(sim5140);
								objFlsSlotVarianceBean.setSflexi20(sflexi20);
								objFlsSlotVarianceBean.setSflexi40(sflexi40);
								objFlsSlotVarianceBean.setSweight(sweight);

								objFlsSlotVarianceBean.setVd20(vd20);
								objFlsSlotVarianceBean.setVd40(vd40);
								objFlsSlotVarianceBean.setVdi20(vdi20);
								objFlsSlotVarianceBean.setVdi40(vdi40);
								
								objFlsSlotVarianceBean.setVmi20(vmi20);
								objFlsSlotVarianceBean.setVmi40(vmi40);
								
								objFlsSlotVarianceBean.setVr20(vr20);
								objFlsSlotVarianceBean.setVr40(vr40);
								objFlsSlotVarianceBean.setVo20(vo20);
								objFlsSlotVarianceBean.setVo40(vo40);
								objFlsSlotVarianceBean.setVm20(vm20);
								objFlsSlotVarianceBean.setVm40(vm40);
								objFlsSlotVarianceBean.setVri20(vri20);
								objFlsSlotVarianceBean.setVri40(vri40);
								objFlsSlotVarianceBean.setVim5120(vim5120);
								objFlsSlotVarianceBean.setVim5140(vim5140);
								objFlsSlotVarianceBean.setVflexi20(vflexi20);
								objFlsSlotVarianceBean.setVflexi40(vflexi40);
								objFlsSlotVarianceBean.setVweight(vweight);

								objFlsSlotVarianceBean.setLt20(lt20);
								objFlsSlotVarianceBean.setLt40(lt40);
								objFlsSlotVarianceBean.setLtotal(ltotal);

								objFlsSlotVarianceBean.setSt20(st20);
								objFlsSlotVarianceBean.setSt40(st40);
								objFlsSlotVarianceBean.setStotal(stotal);

								objFlsSlotVarianceBean.setVt20(vt20);
								objFlsSlotVarianceBean.setVt40(vt40);
								objFlsSlotVarianceBean.setVtotal(vtotal);
								objFlsSlotVarianceBean.setBlNo(blNo);
								
//								if(mapCount > 0){
//								objFlsSlotVarianceBean.setNeedContMap("NEED");	
//								}else{
//								objFlsSlotVarianceBean.setNeedContMap("NO NEED");	
//								}
								System.out.println("FLS slot var SL no = "+sNo);
								alResult.add(objFlsSlotVarianceBean);
								

							} 
						}
					}
					
					
				}
			}
			System.out.println("FLS-SLOT-Closing time ==============>" + CommonExcelUtils.getCurrentTimeStamp());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}
	
	private String getCustomerShortName(String code) throws SQLException {
		String shortName = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FlsSlotVarianceQueryUtil.sGetCustomerShortName, new Object[] { code });
			for (Map<String, Object> row : rows) {

				shortName = row.get("MLO_SHORT_NAME").toString();
			}

		} catch (Exception e) {

		}
		return shortName;
	}

	/* Variance Refresh */
	
	@Override
	public boolean flsSlotVarianceRefresh() throws SQLException {
//		final UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		boolean isReturn = false;
//		final int count = taskExecutor.getActiveCount();
//		if(count == 0){
//		 taskExecutor.execute( new Runnable() {
//			 @Override
//			public void run() {
//            	try {
//					refreshInvoiceSlotVariance();
//					refreshInvoiceSlotVariance1(userDetails.getUserId());
//					
//					 jdbcTemplate.queryForList(FlsSlotVarianceQueryUtil.VERESK_VARIANCE_CHECK);
//				 
//					
//				} catch (SQLException e) {
//					e.printStackTrace();
//				}catch(Exception e1){
//					e1.printStackTrace();
//				}
//         		
//             }
//        });
//		 isReturn = true;
//		}else{
//			isReturn = false;
//		}
//		//afterRefresh();
//		
		return true;
	}
	
	public void refreshInvoiceSlotVariance() throws SQLException {
		System.out.println("First MEthod");
		Connection connection = null;
		connection = jdbcTemplate.getDataSource().getConnection();
		CallableStatement cs = connection.prepareCall("{call fls_varience_referesh()}");
		cs.execute();
		cs.close();
		connection.close();
	}

	public void refreshInvoiceSlotVariance1(String userId) throws SQLException {
		System.out.println("Second MEthod");
		Connection connection = null;
		connection = jdbcTemplate.getDataSource().getConnection();
		CallableStatement cs1 = connection.prepareCall("{call SLOT_VARIENCE_REFERESH()}");
		cs1.execute();
		cs1.close();

		int num = 0;
		PreparedStatement ps3 = connection.prepareStatement("select MAX(ROW_ID) from refersh_slot");
		ResultSet rsi = ps3.executeQuery();
		while (rsi.next()) {
			num = rsi.getInt(1);
		}
		rsi.close();
		num = num + 1;
		ps3.close();
		PreparedStatement ps = connection.prepareStatement("insert into refersh_slot (ROW_ID,REFERSH_DATE,REFERSH_BY) values ('" + num + "',NOW(),'" + userId + "')");
		ps.execute();
		ps.close();
		connection.close();
		System.out.println("Second Completed ------------>");
	}

	@Override
	public String getVesselName(String voyage) {
		String vesselName = "";
		try {

			Map<String, Object> rows = jdbcTemplate.queryForMap(LoadingSummaryQueryUtil.sGetVesselName, new Object[] { voyage });

			vesselName = rows.get("vessel_name").toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselName;
	}

	@Override
	public String getLastRefreshed() {
		String refreshed = "";
		refreshed = jdbcTemplate.queryForObject(FlsSlotVarianceQueryUtil.LAST_REFRESHED, String.class);
		return refreshed;
	}

	@Override
	public List<CommonUtilityBean> getMLO() {
		List<CommonUtilityBean> lCommonUtilityBean = jdbcTemplate.query(FlsSlotVarianceQueryUtil.MLO_MASTER, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		return lCommonUtilityBean;

	}

	@Override
	public boolean checkTaskExcuting() {
		final int count = taskExecutor.getActiveCount();
		return count == 0 ? true : false;
	}
	
	
	@Override
	public List<String> getVarianceDetails(String voyage, String polName,int id) {
		List<LoadingSummaryContainerBean> slotStatusDetails = null;
		Map<String, String> containerMapForSameMlo = null;
		Map<String, ArrayList<LoadingSummaryContainerBean>> slotWithkeyMap = null;
		String finalQuery = "", companyCode = "", queryView = "";
		List<String> alResult=new ArrayList<>();
		try {
			finalQuery = finalViewQuery(voyage, polName);
			List<LoadingSummaryContainerBean> approvedLoadingRows = jdbcTemplate.query(finalQuery, new BeanPropertyRowMapper<>(
					LoadingSummaryContainerBean.class));
			List<Map<String, Object>> companySize = jdbcTemplate.queryForList(FinalLoadingSummaryQueryUtil.checkCompanyCode, voyage);
			if (companySize.size() > 0) {
				for (Map<String, Object> val : companySize) {
					companyCode = CommonExcelUtils.checkEmptyString((String) val.get("SEC_COMPANY_CODE"));
				}
			}
			queryView = companyCode.matches("C0003|C0028") ? "slot_sum_total_sin_fls_new" : "SLOT_SUM_TOTAL_DXB_FLS";
			String slotQuery = finalSlotStatusQuery(queryView, voyage, polName);
			slotStatusDetails = jdbcTemplate.query(slotQuery, new BeanPropertyRowMapper<>(LoadingSummaryContainerBean.class));

			slotWithkeyMap = new HashMap<>();
			for (LoadingSummaryContainerBean objBean : slotStatusDetails) {
				String sltkey = objBean.getPortSequence() + "~" + objBean.getPol() + "~" + objBean.getPod() + "~" + objBean.getFpod() + "~" + objBean.getMlo() + "~"
						+ objBean.getSlotId() + "~" 
						+ CommonExcelUtils.checkEmptyStringSToHypen(objBean.getSubSlotId()) + "~"
						+ CommonExcelUtils.checkEmptyStringSToHypen(objBean.getStack());
				if (slotWithkeyMap.containsKey(sltkey)) {
					slotWithkeyMap.get(sltkey).add(objBean);
				} else {
					slotWithkeyMap.put(sltkey, new ArrayList<LoadingSummaryContainerBean>());
					slotWithkeyMap.get(sltkey).add(objBean);
				}

			}
			containerMapForSameMlo = new HashMap<>();
			// Checking Same Mlo Available or Not
			String query = checkContainerMappingRecordsExist(voyage, polName);
			List<Map<String, Object>> sameRecordsMapExistorNot = jdbcTemplate.queryForList(query);
			for (Map<String, Object> sameRecordsToMapExistItr : sameRecordsMapExistorNot) {

				String mlokey = String.valueOf(sameRecordsToMapExistItr.get("polseq")).trim() + "~" + (String) sameRecordsToMapExistItr.get("pol") + "~"
						+ (String) sameRecordsToMapExistItr.get("podseq") + "~" + (String) sameRecordsToMapExistItr.get("POD") + "~"
						+ (String) sameRecordsToMapExistItr.get("fpod") + "~" + (String) sameRecordsToMapExistItr.get("mlo") + "~"
						+ (String) sameRecordsToMapExistItr.get("SLOT_CODE") + "~"
						+ CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(sameRecordsToMapExistItr.get("SUBSLOT"))) + "~"
						+ CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(sameRecordsToMapExistItr.get("stack")));
				String mloval = String.valueOf(sameRecordsToMapExistItr.get("count"));
				containerMapForSameMlo.put(mlokey, mloval);
			}
			if (approvedLoadingRows.size() > 0) {
				alResult = valuesToLoadMap(approvedLoadingRows,companyCode, slotWithkeyMap,
						containerMapForSameMlo, queryView,id);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}
	
	@SuppressWarnings("deprecation")
	private List<String> valuesToLoadMap(List<LoadingSummaryContainerBean> approvedLoadingRows, String companyCode,
			Map<String, ArrayList<LoadingSummaryContainerBean>> slotWithkeyMap, Map<String, String> containerMapForSameMlo, String queryView,int id) {
		boolean isVariance = false;
		List<String> alVariance =new ArrayList<>();
		for (LoadingSummaryContainerBean objLoadingSummaryBean : approvedLoadingRows) {
			if (CommonExcelUtils.checkEmptyString(objLoadingSummaryBean.getREMARKS()).contains("bundle")) {
				int count = jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist, objLoadingSummaryBean.getBlNo());
				isVariance = count > 0 ? true : false;
			} else {
				isVariance = getSlotStatusView(objLoadingSummaryBean, companyCode, slotWithkeyMap, containerMapForSameMlo);
			}
			if (!isVariance) {
				String value=objLoadingSummaryBean.getLoadingId()+"~"+objLoadingSummaryBean.getVoyage()+"~"+objLoadingSummaryBean.getPortSequence().trim()+"-"+objLoadingSummaryBean.getPol()+"~"+objLoadingSummaryBean.getPodSequence()+"-"+objLoadingSummaryBean.getPod()+"~"+objLoadingSummaryBean.getMloName();
				alVariance.add(value);
				if(id == 0){
					break;
				}
			}
		}
		return alVariance;
	}
	
	@SuppressWarnings("deprecation")
	private boolean getSlotStatusView(LoadingSummaryContainerBean objloadingSummaryDtlValue,
			String companyCode, Map<String, ArrayList<LoadingSummaryContainerBean>> objMap,Map<String, String> sameRecordsToMapExistorNot) {
			boolean flag = false;
			String defaultFlag = "Red";
			int containerMapOrNot=1;
			if (CommonExcelUtils.checkEmptyStringSToHypen(objloadingSummaryDtlValue.getStack()).contains(",")) {
				String stackarray[]=objloadingSummaryDtlValue.getStack().replaceAll("\\s", "").split(",");
				for(String stack :stackarray){
					String valuMloKey=objloadingSummaryDtlValue.getPortSequence()+"~"+objloadingSummaryDtlValue.getPol()+"~"+objloadingSummaryDtlValue.getPodSequence()
							+"~"+objloadingSummaryDtlValue.getPod()+"~"+objloadingSummaryDtlValue.getFpod()+"~"+objloadingSummaryDtlValue.getMlo()+"~"+objloadingSummaryDtlValue.getSlotId()
							+"~"+objloadingSummaryDtlValue.getSubSlotId()
							+"~"+stack;
					if(sameRecordsToMapExistorNot.containsKey(valuMloKey)){
						containerMapOrNot=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,objloadingSummaryDtlValue.getBlNo());
						break;
					}
				}
			}else{
				String valuMloKey=objloadingSummaryDtlValue.getPortSequence()+"~"+objloadingSummaryDtlValue.getPol()+"~"+objloadingSummaryDtlValue.getPodSequence()
						+"~"+objloadingSummaryDtlValue.getPod()+"~"+objloadingSummaryDtlValue.getFpod()+"~"+objloadingSummaryDtlValue.getMlo()+"~"+objloadingSummaryDtlValue.getSlotId()
						+"~"+CommonExcelUtils.checkEmptyStringSToHypen(objloadingSummaryDtlValue.getSubSlotId())
						+"~"+CommonExcelUtils.checkEmptyStringSToHypen(objloadingSummaryDtlValue.getStack());
				if(sameRecordsToMapExistorNot.containsKey(valuMloKey)){
					containerMapOrNot=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,objloadingSummaryDtlValue.getBlNo());
				}
			}
			
			if(containerMapOrNot > 0){
			
			if (CommonExcelUtils.checkEmptyStringSToHypen(objloadingSummaryDtlValue.getStack()).contains(",")) {
					String stackarray[] = objloadingSummaryDtlValue.getStack().replaceAll("\\s", "").split(",");
					int sm20 = 0, sm40 = 0, sd20 = 0, sd40 = 0, sr20 = 0, sr40 = 0;
					int soog20 = 0, soog40 = 0, sdi20 = 0, sdi40 = 0, sri20 = 0, sri40 = 0, sim20 = 0, sim40 = 0, sflexi20 = 0, sflexi40 = 0;
					for (String stack : stackarray) {
						String loadingKey = objloadingSummaryDtlValue.getPortSequence() + "~" + objloadingSummaryDtlValue.getPol() + "~"
								+ objloadingSummaryDtlValue.getPod() + "~" + objloadingSummaryDtlValue.getFpod() + "~" + objloadingSummaryDtlValue.getMlo() + "~"
								+ objloadingSummaryDtlValue.getSlotId()
								+"~"+objloadingSummaryDtlValue.getSubSlotId()
								+"~" + stack;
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
									sri20 += rowIterate.getrI20();
									sri40 += rowIterate.getrI40();
									sim20 += rowIterate.getIm20();
									sim40 += rowIterate.getIm40();
									sflexi20 += rowIterate.getFlexi20();
									sflexi40 += rowIterate.getFlexi40();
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
									sri20 += rowIterate.getrI20();
									sri40 += rowIterate.getrI40();
									sim20 += rowIterate.getIm20();
									sim40 += rowIterate.getIm40();
									sflexi20 += rowIterate.getFlexi20();
									sflexi40 += rowIterate.getFlexi40();
								}
							}
						} else {
							System.out.println("Key Not Exist Multi stack" + loadingKey);
						}
					}
					
					defaultFlag = CommonExcelUtils.checkValuesEqual(sm20, objloadingSummaryDtlValue.getM20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sm40, objloadingSummaryDtlValue.getM40()+objloadingSummaryDtlValue.getM45());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sd20, objloadingSummaryDtlValue.getD20());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = CommonExcelUtils.checkValuesEqual(sd40, objloadingSummaryDtlValue.getD40()+objloadingSummaryDtlValue.getD45());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = CommonExcelUtils.checkValuesEqual(sr20, objloadingSummaryDtlValue.getR20());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = CommonExcelUtils.checkValuesEqual(sr40, objloadingSummaryDtlValue.getR40());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = CommonExcelUtils.checkValuesEqual(soog20, objloadingSummaryDtlValue.getOOG20());
					if (defaultFlag.equals("Red")) {
						return false;
					}

					defaultFlag = CommonExcelUtils.checkValuesEqual(soog40, objloadingSummaryDtlValue.getOOG40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sdi20, objloadingSummaryDtlValue.getdI20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sdi40, objloadingSummaryDtlValue.getdI40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sri20, objloadingSummaryDtlValue.getrI20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sri40, objloadingSummaryDtlValue.getrI40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sim20, objloadingSummaryDtlValue.getIm20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
	
					defaultFlag = CommonExcelUtils.checkValuesEqual(sim40, objloadingSummaryDtlValue.getIm40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
	
					defaultFlag = CommonExcelUtils.checkValuesEqual(sflexi20, objloadingSummaryDtlValue.getFlexi20());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					defaultFlag = CommonExcelUtils.checkValuesEqual(sflexi40, objloadingSummaryDtlValue.getFlexi40());
					if (defaultFlag.equals("Red")) {
						return false;
					}
					

				} else {
					String loadingKey = objloadingSummaryDtlValue.getPortSequence() + "~" + objloadingSummaryDtlValue.getPol() + "~"
							+ objloadingSummaryDtlValue.getPod() + "~" + objloadingSummaryDtlValue.getFpod() + "~" + objloadingSummaryDtlValue.getMlo() + "~"
							+ objloadingSummaryDtlValue.getSlotId()
							+"~"+CommonExcelUtils.checkEmptyStringSToHypen(objloadingSummaryDtlValue.getSubSlotId())
							+ "~" +CommonExcelUtils.checkEmptyStringSToHypen(objloadingSummaryDtlValue.getStack());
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
			flag = defaultFlag.equals("Red") ? false : true;
			
		return flag;
	}



	private String copareTwovalues(LoadingSummaryContainerBean rowIterate, LoadingSummaryContainerBean objloadingSummaryDtlValue,String company) {
		String defaultFlag="Red";
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getM20(),objloadingSummaryDtlValue.getM20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getM40(),objloadingSummaryDtlValue.getM40()+objloadingSummaryDtlValue.getM45());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getD20(),objloadingSummaryDtlValue.getD20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getD40(),objloadingSummaryDtlValue.getD40()+objloadingSummaryDtlValue.getD45() );
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getR20(),objloadingSummaryDtlValue.getR20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getR40(),objloadingSummaryDtlValue.getR40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getOOG20(),objloadingSummaryDtlValue.getOOG20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
	
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getOOG40(),objloadingSummaryDtlValue.getOOG40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getdI20(),objloadingSummaryDtlValue.getdI20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getdI40(),objloadingSummaryDtlValue.getdI40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getrI20(),objloadingSummaryDtlValue.getrI20());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getrI40(),objloadingSummaryDtlValue.getrI40());
		if(defaultFlag.equals("Red")){
			return "Red";
		}
		defaultFlag=CommonExcelUtils.checkValuesEqual(rowIterate.getIm20(),objloadingSummaryDtlValue.getIm20());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}

		defaultFlag = CommonExcelUtils.checkValuesEqual(rowIterate.getIm40(), objloadingSummaryDtlValue.getIm40());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}

		defaultFlag = CommonExcelUtils.checkValuesEqual(rowIterate.getFlexi20(), objloadingSummaryDtlValue.getFlexi20());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}
		defaultFlag = CommonExcelUtils.checkValuesEqual(rowIterate.getFlexi40(), objloadingSummaryDtlValue.getFlexi40());
		if (defaultFlag.equals("Red")) {
			return "Red";
		}
		
		return defaultFlag.equals("Red") ? "Red" : "Green";
	}

	
	private String finalViewQuery(String voyage, String polName) {
		String viewQuery;
		String whereCond = "";
		whereCond = "lo.voyage_id = '" + voyage + "'";

		if (!("").equals(polName)) {
			whereCond += " and trim(lo.PORT_SEQUENCE) ||'-'||lo.pol IN ('" + polName + "')";
		}
		viewQuery =  "SELECT lo.LOADING_ID as loadingId,bl.BL_NO as blNo,lo.voyage_id as voyage, lo.MLO as mlo,get_company(lo.mlo) AS mloName,lo.POL as pol,trim(lo.PORT_SEQUENCE) as portSequence,lo.POD as pod, "
				+ "trim(lo.POD_SEQ) as podSequence,lo.FPOD as fpod,lo.M20 as m20,lo.M40 as m40,lo.M45 as m45,lo.D20 as d20,lo.D40 as d40,lo.D45 as d45, "
				+ "lo.R20 as r20,lo.R40 as r40,lo.OOG20 as OOG20,lo.OOG40 as OOG40,lo.RI20 as rI20,lo.RI40 as rI40,lo.DI20 as dI20 ,lo.DI40 as dI40, "
				+ "lo.FLEXI_20 as flexi20,lo.FLEXI_40 as flexi40,lo.NO_OF_TEUS as totalTues,lo.OOG_SLOT_LOSS as oogslotLoss,lo.REMARKS as REMARKS,lo.IMCO_20 as im20,lo.IMCO_40 as im40,lo.STACK_type as stack, "
				+ "lo.SLOT_CODE as slotId,lo.flag,lo.BOOK_DTL_ID as bookDetailId,lo.SUBSLOT as subSlotId"
				+ " FROM loading_summary lo INNER JOIN BILL_OF_LADING_HDR bl ON bl.loading_no = lo.LOADING_ID "
				+ " where "
				+ whereCond  
				+ " and  lo.approved_by is not null AND lo.approved_dt is not null  order by lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.mlo";
				

		
		return viewQuery;
	}
	private String finalSlotStatusQuery(String viewName,String voyage, String polName) {
		String slotviewQuery;
		String whereCond = "";
		whereCond = "voyage = '" + voyage + "'";

		if (!("").equals(polName)) {
			whereCond += " and trim(POL_SEQ) ||'-'||POL IN ('" + polName + "')";
		}
		slotviewQuery="SELECT POL as pol,trim(POL_SEQ) as portSequence,POD as pod,FPOD as fpod,COALESCE(MLO_CODE,'-') as mlo,SLOT as slotId,SUBSLOT as subSlotId, "
					+" COALESCE(BILL_NO,'-') as blNo,COALESCE(STACK_TYPE,'-')as stack, SUM(M20) AS m20,SUM(M40) AS m40,SUM(D20) AS d20,SUM(D40) AS d40,SUM(R20) AS r20, "
					+" SUM(R40) AS r40,SUM(OOG20) AS OOG20,SUM(OOG40) AS OOG40,SUM(DI20) AS dI20,SUM(DI40) AS dI40,SUM(RI20) AS rI20,SUM(RI40) AS rI40 , "
					+" SUM(IM51_20) AS im20, SUM(IM51_40) AS im40, SUM(FLEXI_20) AS flexi20,SUM(FLEXI_40) AS flexi40 "
					+" FROM "+viewName+"  where  "+ whereCond 
					+" GROUP BY POL,POL_SEQ,POD,FPOD,MLO_CODE,SLOT,SUBSLOT,BILL_NO,STACK_TYPE ORDER BY POL_SEQ";
		return slotviewQuery;
	}
	private String checkContainerMappingRecordsExist(String voyage, String polName) {
		String whereCond = "";
		whereCond = "voyage_id = '" + voyage + "'";
		
		if (!("").equals(polName)) {
			whereCond += " and trim(PORT_SEQUENCE) ||'-'||pol IN ('" + polName + "')";
		}
		return   "  WITH DATA AS  ( "
			+ "SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type   FROM LOADING_SUMMARY "
			+"  where "
			+ whereCond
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
	
	private String getVoyageActivity(String voyage ) {
		String activity = new String();
		try{
			activity = jdbcTemplate.queryForObject(FlsSlotVarianceQueryUtil.GET_VOYAGE_ACTIVITY, String.class,voyage);
		}catch(Exception e){
			e.printStackTrace();
		}
		return activity;
	}
}