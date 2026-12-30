package com.feedertech.finance.phcinvoice;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;

public class PHCInvoiceQueryUtilNew {
	
	public final static String SELECT_PENDING_PHC_INVOICE(PHCFilterBean bean,String mode){
		String 	sql="";
		sql="  select bookdtlid,loadingNo,blNo,originalbl,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod,"
				+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment,blremarks as remarks,loadbillterms as billingTerms "
				+ " from view_phc_pending_list_test where blno is not null and blno not in (select bl_no from exclusion_bl ) ";
					if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
						sql+=" and voyageid='"+bean.getVoyage()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
						sql+=" and pol='"+bean.getPol()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
						sql+=" and pod='"+bean.getPod()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getCustomerCode()).isEmpty()){
						sql+=" and mloCode='"+bean.getCustomerCode()+"'";
					}
					if(mode.equalsIgnoreCase("A")){
						sql+=" and to_date(sailingdate,'dd/mm/yyyy')>=to_date('01/02/2019','dd/mm/yyyy')";
					}
			return sql;
	}
	
	public final static String GET_PENDING_PHC_INVOICE(PHCFilterBean bean,String blNo){
		String 	sql="";
		sql="  select bookdtlid,loadingNo,blNo,originalbl,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod,"
				+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment,blremarks as remarks "
				+ " from view_phc_pending_list_test where blno is not null and  blno not in ( SELECT phc_invoice_bl_dtl.bl_no FROM phc_invoice_bl_dtl) and blno not in(select bl_no from exclusion_bl) ";
					if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
						sql+=" and voyageid='"+bean.getVoyage()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
						sql+=" and pol='"+bean.getPol()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
						sql+=" and pod='"+bean.getPod()+"'";
					}
					if(!CommonUtil.returnEmptyForNull(blNo).isEmpty()){
						sql+=" and blno not in ("+blNo+")";
					}
					sql+= "order by blno";
			return sql;
	}
	
	public final static String GET_OUT_BOUND_DETAILS(PHCFilterBean bean){
		String sql="";
			sql="select voyage_no as voyageId,ft_mlo as mloCode,pol_seq as polSeq,pol_code as pol,"
					+ " pod_Sequence as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,COALESCE(bl,0) as docBl,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment as payment,payer_name as payer " 
					+ " from outbound_tans_local_dtl where ft_Slot_ac ='BA1000' and invoiced=0  ";
				
			if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
					sql+=" and voyage_no='"+bean.getVoyage()+"'";
				}
				if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
					sql+=" and pol_code='"+bean.getPol()+"'";
				}
				if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
					sql+=" and pod_code='"+bean.getPod()+"'";
				}
				if(!CommonUtil.returnEmptyForNull(bean.getCustomerCode()).isEmpty()){
					sql+=" and ft_mlo='"+bean.getCustomerCode()+"'";
				}
		
				sql +=" order by pol_seq,pod_Sequence";
		return sql;
	}
	
	public final static String GET_IN_BOUND_DETAILS(PHCFilterBean bean){
		String sql="";
		sql="select voyage_no as voyageId,ft_mlo_code as mloCode,pol_seq as polSeq,pol_code as pol,"
				+ " pod_Seq as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,ft_mlo as payer,COALESCE(bl,0) as docBl,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount ,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment as payment  " 
				+ " from inbound_tans_local_dtl where ft_Slot_ac ='BA1000' and  invoiced=0 and ft_mlo_code is not null ";
			
		if(!CommonUtil.returnEmptyForNull(bean.getVoyage()).isEmpty()){
				sql+=" and voyage_no='"+bean.getVoyage()+"'";
			}
			if(!CommonUtil.returnEmptyForNull(bean.getPol()).isEmpty()){
				sql+=" and pol_code='"+bean.getPol()+"'";
			}
			if(!CommonUtil.returnEmptyForNull(bean.getPod()).isEmpty()){
				sql+=" and pod_code='"+bean.getPod()+"'";
			}
			if(!CommonUtil.returnEmptyForNull(bean.getCustomerCode()).isEmpty()){
				sql+=" and ft_mlo_code='"+bean.getCustomerCode()+"'";
			}
	
			sql +=" order by pol_seq,pod_seq";
	return sql;
	}
	
	public final static String S_GET_OUT_BOUND_PHC_DTLS=" select VESSEL_NAME as vessel,voyage_no as voyage,mlo.mlo_name as customerName, otdb.FT_MLO as mlo,pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, "
			+" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40,mi20,mi40,imco_20 as imco20,imco_40 as imco40, "
			+" local_ts_ind as service ,shipment,bl as blCount,id as slNo,DFee_Amnt as doFee,do20,do40,to_char(otdb.created_date,'dd/mm/yyyy')  createdDate, lul_qty lulQty, lul_amount lulAmount from outbound_tans_local_dtl otdb inner join voyage v on otdb.voyage_no=v.voyage_id  "
			+" inner join vessel_master vm on otdb.vessel_id =vessel_code  "
			+" inner join mlo_master mlo on mlo.mlo_code=otdb.FT_MLO  "
			+" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? AND POD_CODE= ? AND pod_Sequence= ? AND FPOD_cODE=? AND FT_MLO= ? and invoiced=0";

	public final static String S_GET_IN_BOUND_PHC_DTLS=" select FT_MLO as payer, vESSEL_NAME as vessel,voyage_no as voyage, pol_CODE as pol,POD_CODE as pod,FPOD_cODE as fpod, " 
			+" case when pot_code is null or pot_code ='' then '-' else pot_code end as pot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,dh40,rh40,di20,di40,mi20,mi40,imco_20 as imco20,imco_40 as imco40,(M20 + D20 + R20+ OOG20 + RI20) as total20 ,(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40)  AS total40, " 
			+" local_ts_ind as service,shipment,bl as blCount,id as slNo,DFee_Amnt as doFee,do20,do40,to_char(itdb.created_date,'dd/mm/yyyy')  createdDate, lul_qty lulQty, lul_amount lulAmount from inbound_tans_local_dtl itdb "
			+" inner join voyage v on itdb.voyage_no=v.voyage_id	inner join vessel_master vm on itdb.vessel_id =vessel_code " 
			+" where voyage_no = ? and pol_CODE=? AND POL_SEQ= ? and POD_CODE= ? AND pod_Seq= ? AND FPOD_cODE=? AND FT_MLO_code =? and invoiced=0";
	
	public final static String CHECK_EXIST_PAYER="select count(*) from phc_invoice_bl_dtl where bl_no = ? and pyr_Code = ?";
	
	
	public final static String SELECT_PENDING_PHC_INVOICE(String bl){
		String 	sql="";
			sql=" select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,bl_no blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq, " 
				+"  mlo.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, "
				+"  ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40,(M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, " 
				+"  NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment,  "
				+"  l.flag as flag,COALESCE(REMARKS,'-') remarks ,sector_id as  sectorId ,v.company_wise as companyCode  "
				+"	FROM LOADING_SUMMARY l inner join bill_of_lading_hdr on loading_id=loading_no  inner join voyage v on l.voyage_id=v.voyage_id "  
				+"	inner join vessel_master on vessel_id =vessel_code "
				+"	inner join mlo_master mlo on mlo.mlo_code=l.mlo "
				+"	WHERE   l.approved_by is not null and"
				+ " bl_no='"+bl+"')  as t1  "; 
			return sql;
	}
	
	public final static String GET_2LEG_PHC_DTL(String bookdtlid){
		
		return "select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,bl_no blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq, "  
						+" mlo.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40, "
						+" ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40,ri20,ri40, (M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, "
						+" NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment, "  
						+" l.flag as flag,COALESCE(REMARKS,'-') remarks ,sector_id as  sectorId,v.company_wise as companyCode  "
						+" FROM LOADING_SUMMARY l left join bill_of_lading_hdr on loading_id=loading_no  inner join voyage v on l.voyage_id=v.voyage_id "   
						+" inner join vessel_master on vessel_id =vessel_code " 
						+" inner join mlo_master mlo on mlo.mlo_code=l.mlo "
						+" WHERE   l.approved_by is not null and  book_dtl_id = '"+bookdtlid+"')  as t1 ";
	}
	
	public final static String GET_SHIPMENT_TERMS="select l.shipment from BILL_OF_LADING_HDR b join loading_summary l on l.loading_id = b.loading_no where bl_no = ?";

	public final static String CHECK_EXIST_PAYER_TS = "select count(*) from phc_invoice_bl_dtl where bl_no = ? and pyr_Code = ? and voyage = ?";
	
	public final static String GET_LOADING_DET_BY_BL ="select book_dtl_id bookdtlid,loading_id loadingNo,bl_No blNo,voyage_Id voyageId,l.pol,port_Sequence::int as polSeq,l.pod,  pod_seq::int as podSeq,l.fpod,l.pot,l.mlo mloCode,sailing_Dt sailingDate,flag,shipment  from loading_summary l inner join bill_of_lading_hdr  bl on bl.loading_no=l.loading_id where bl_no  =? ";
	
	public final static String DELETE_PENDING_LIST = "delete from pending_phc_daily where bl=? ";
	
	public static final String Temp_PHC_Pending_List = "select sector sectorName,vessel vesselName,voyage voyageId,pol,pod,fpod,customer,sailing_date ,leg ,booking_id,loading_id loadingNo,bl blNo,shipment,status,reason_for_pending,bill_type payment,available,pod_eta as podEta From pending_phc_daily ";
	
	public final static String CHECK_INVOICED_BL_COUNT ="";
	
	public final static String GET_PayerName_BY_Payer_ID = "select payer_name from payer_master where payer_code=? ";


}

