package com.feedertech.salesmktg.stackusage;

public class StackUsageQueryUtil {

	public static String VIEW_DATA = "select distinct to_char(coalesce(loading_summary.sailing_dt,sailing_date),'dd/MM/YYYY') sailingdt,trans_discharge_load.stackusg_type,dtl.invoice_no as invoiceno,get_payer_shortname(payer_id) payerName,STACK_USAGE.STACK_USAGE_ID stackUsageId,STACK_USAGE.pol,STACK_USAGE.pod,SIMCOMPANYNAME(STACK_USAGE.CUSTOMER) CUSTOMER ,STACK_USAGE.EX_VOYAGE_NAME exvoyage, coalesce(STACK_USAGE.D20,0) D20,coalesce(STACK_USAGE.D40,0) D40,coalesce(STACK_USAGE.D45,0) D45, coalesce(STACK_USAGE.M20,0) M20,coalesce(STACK_USAGE.M40,0) M40,coalesce(STACK_USAGE.M45,0) M45, "
+ "			coalesce(STACK_USAGE.R20,0) R20,coalesce(STACK_USAGE.R40,0) R40,coalesce(STACK_USAGE.OOG20,0) OOG20,coalesce(STACK_USAGE.OOG40,0) OOG40, coalesce(STACK_USAGE.RI20,0) RI20,coalesce(STACK_USAGE.RI40,0) RI40,coalesce(STACK_USAGE.IMCO_20,0) imco20,coalesce(STACK_USAGE.IMCO_40,0) imco40,coalesce(STACK_USAGE.IMCO51_20,0) imco5120,coalesce(STACK_USAGE.IMCO51_40,0) imco5140,  "
+ "			 case when stack_invoice_id is null or coalesce(stack_invoice_id,'') ='' or coalesce(trim(stack_invoice_id),'')='' then 'N' else 'Y' end stackInvoice,exp_arrive_date as dischargeDt,coalesce(GET_EMPNAME(STACK_USAGE.approved_by),'') approvedBy, to_char(coalesce(STACK_USAGE.approved_dt),'dd/MM/YYYY') approvedDt,case when stack_close is null or stack_close ='' then  'TO BE INVOICED' else stack_close end  stackclose,shipment_term shipmentterms, trans_discharge_load.stack_usage  as stackflag, "
+ "			 rotation_number rotationNo,string_agg( DISTINCT case when trans_discharge_load.shipment_term='STACKUSAGE' or trans_discharge_load.shipment_term='FICY'  then curr_rotation else rotation_no end,',')as  loadrotationno,null_or_empty(req_for_reverse,'N') requestforApproval, "
+ "			  case when(select count(*) from stack_usage_ca_hdr sch where (sch. status  ='A') and sch.stack_usage_id=STACK_USAGE.STACK_USAGE_ID)>0 then 'A'  when (select count(*) from stack_usage_ca_hdr sch where (sch. status  ='P') and sch.stack_usage_id=STACK_USAGE.STACK_USAGE_ID)=1 then 'P' when (select count(*) from stack_usage_ca_hdr sch where (sch. status  ='R') and sch.stack_usage_id=STACK_USAGE.STACK_USAGE_ID)=1 then 'R'  else 'N' end as caFlag   from STACK_USAGE "
+ "			 inner join (select distinct sailing_date,exp_arrive_date,shipment_term,stack_usage,rotation_number,stack_usage_id,book_dtl_id,curr_rotation,payer_id,stackusg_type from trans_discharge_load where exp_arrive_date is not null and exp_arrive_date<>'') trans_discharge_load on STACK_USAGE.stack_usage_id=trans_discharge_load.stack_usage_id "
+ "			 left join booking_request_detail on trans_discharge_load.book_dtl_id=booking_request_detail.book_dtl_id "
+ "			 left join loading_summary on trans_discharge_load.book_dtl_id=loading_summary.book_dtl_id "
+ "			 left join voyage_port vb on STACK_USAGE.VOYAGE_NAME=vb.voyage_id and vb.port_sequence=polseq "
+ "			 left join generalinvoice_dtl dtl on stack_invoice_id =dtl.invoice_no "
+ "			  where STACK_USAGE.STACK_USAGE_ID is not null ";
//+ " group by loading_summary.sailing_dt,dtl.invoice_no,get_payer_shortname(payer_id) ,STACK_USAGE.STACK_USAGE_ID,STACK_USAGE.pol,STACK_USAGE.pod,SIMCOMPANYNAME(STACK_USAGE.CUSTOMER) , STACK_USAGE.EX_VOYAGE_NAME , coalesce(STACK_USAGE.D20,0),coalesce(STACK_USAGE.D40,0),coalesce(STACK_USAGE.D45,0) , coalesce(STACK_USAGE.M20,0),coalesce(STACK_USAGE.M40,0) ,coalesce(STACK_USAGE.M45,0) , 			coalesce(STACK_USAGE.R20,0) ,coalesce(STACK_USAGE.R40,0) ,coalesce(STACK_USAGE.OOG20,0) ,coalesce(STACK_USAGE.OOG40,0) , "
//+ " coalesce(STACK_USAGE.RI20,0) ,coalesce(STACK_USAGE.RI40,0) ,coalesce(STACK_USAGE.IMCO_20,0) ,coalesce(STACK_USAGE.IMCO_40,0) ,sailing_date,exp_arrive_date,shipment_term,trans_discharge_load.stack_usage,rotation_number";
	
	public static String getCustomerList = "select MLO_CODE as customerCode,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as customer ,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as id,(MLO_MASTER.MLO_SHORT_NAME ||chr(45)||MLO_NAME) as text"
			+ " from MLO_MASTER order by MLO_MASTER.MLO_CODE";

	public static String getBillIdAutoIncrement = "select 'SU'|| nextval('STACK_USAGE_ID_SEQ') ";
	
	public static String FICYAutoIncrement = "select 'FC'|| nextval('ficy_id_seq') ";

	public static String INSERT_STACK_USAGE = "INSERT INTO STACK_USAGE (STACK_USAGE_ID,CUSTOMER,VOYAGE_NAME,EX_VOYAGE_NAME, D20,D40,D45, M20,M40,M45, R20,R40,OOG20,OOG40, RI20,RI40,created_by,created_dt,IMCO_20,IMCO_40)"
			+ " VALUES (?,?,?,?, ?,?,?, ?,?,?, ?,?,?,?, ?,?,?,now(),?,?)";

	public static String sUpdateStackUsage = "update STACK_USAGE set CUSTOMER=?,VOYAGE_NAME=?,EX_VOYAGE_NAME=?, D20=?,D40=?,D45=?, M20=?,M40=?,M45=?, R20=?,R40=?,OOG20=?,OOG40=?, RI20=?,RI40=?,MODIFIED_BY=?,MODIFIED_DT=now(),IMCO_20=?,IMCO_40=? where STACK_USAGE_ID=?";

	public static String EDIT_DATA = "select STACK_USAGE_ID stackUsageId,CUSTOMER mlo,VOYAGE_NAME nextvoyage,EX_VOYAGE_NAME exvoyage, D20,D40,D45, M20,M40,M45, R20,R40,OOG20,OOG40, RI20,RI40, IMCO_20 imco20,IMCO_40 imco40 from STACK_USAGE WHERE STACK_USAGE_ID =? ";


	public final static String DELPORT = "delete from STACK_USAGE where ((approved_by IS NULL OR approved_by = '') OR (stack_invoice_id IS NULL OR stack_invoice_id = '')) and STACK_USAGE_ID=?";

//	public final static String UPDATE_DIS_LOAD = "update TRANS_DISCHARGE_LOAD set curr_voyage=null ,STACK_USAGE_ID=null where STACK_USAGE_ID=?";

	public final static String GET_CONTAINER_DETAILS = "select CONTAINER_NO containerNo,CHECK_DIGIT checkdigit,DESIGNATION,ORIGIN_PORT originport,LOAD_PORT loadport,DISTINATION_PORT disport,OUT_OF_GUAGE_IND,IMCO,UNNO,Agent_voyage_number voyage,curr_voyage currvoyage,rotation_number rotationNo,load_rotation loadrotationno,STACK_USAGE_ID as stackUsageId,"
			+ " nvl((select apprreason from stack_auto_approval_chk_points where stack_usage_id =TRANS_DISCHARGE_LOAD.STACK_USAGE_ID and tdlcontainer_no =(TRANS_DISCHARGE_LOAD.CONTAINER_NO||TRANS_DISCHARGE_LOAD.CHECK_DIGIT) ),'Approved') apprReason from TRANS_DISCHARGE_LOAD where STACK_USAGE_ID=?";
	
	public final static String GET_UTILIZATION=" select ex_voyage_name exvoyage,simcompanyname(stack_usage.customer) customer, dtl.vessel,coalesce(dtl.voyage,voyage_name)  voyage,dtl.sector,d20,d40,d45,m20,m40,m45,r20,r40,oog20,oog40,ri20,ri40,imco_20,imco_40, "+
			" (d20+m20+r20+ri20+imco_20)+2*(d40+d45+m40+m45+r40+oog40+ri40+imco_40) total_teus,(d20+m20+r20+ri20+imco_20+d40+d45+m40+m45+r40+oog40+ri40+imco_40) total_moves,d20,m20,r20,ri20,imco_20,d40,d45,m40,m45,r40,oog40,ri40,imco_40,"+
			" m20 Empty_20 ,(m40+m45) empty_40,(d20+r20+ri20+imco_20) laden_20,(d40+d45+r40+oog40+ri40+imco_40) laden_40,stack_usage.pol,"+
			" stack_usage.pod,stack_usage.fpod,invoice_dt,coalesce(hdr.tc_amount,0) tc_amount,coalesce(hdr.bc_amount,0) bc_amount,stack_invoice_id stack_invoice_no "+
			" from stack_usage"
			+ " left join generalinvoice_dtl dtl on stack_invoice_id =dtl.invoice_no"
			+ " left join generalinvoice_hdr hdr on hdr.invoice_no=dtl.invoice_no and "+ 
			"   (dtl.invoice_no,hdr.bc_amount) not in (select creditnote_invoice_no,bc_amount from creditnote_hdr)  where stack_usage_id is not null ";
	
	public final static String STACK_VS_INVOICE="select voyage_id voyage,loadempty20,loadempty40, "
+ "	pol,pod,fpod,loadladen20,loadladen40,invoice_no invoiceno, "
+ "	totalloadcontainer loadtotalcontainer,sinbaamount invoicebcamount, "
+ "	sintcaamount invoicetcamount, "
+ "	simcompanyname(customer) customer,sailing_dt sailingDt,stack_usage_id,stackempty20,stackempty40,stackladen20,stackladen40, "
+ "	stacktotalcontainer stacktotalcontainer,stack_invoice_id stackinvoiceno,stackbcamount stackbcAmount,stacktcamount stacktcAmount,stackTotalTeus,invoiceTotalTeus "
+ "	 from VW_STACK_VS_INVOICE where voyage_id is not null ";
	
	public final static String CLOSE_STACK=" update stack_usage set stack_close=? where stack_usage_id=?";
	
	public final static String GET_CURR_DETAILS = "select distinct to_char(coalesce(loading_summary.sailing_dt,sailing_date),'dd/MM/YYYY') sailingdt,(select stack_invoice_id from stack_usage where stack_usage.stack_usage_id=TRANS_DISCHARGE_LOAD.stack_usage_id limit 1) stackInvoice,case when CURR_VOYAGE is null or CURR_VOYAGE ='' then load_vessel else CURR_VOYAGE end currvoyage ,case when curr_rotation is null or curr_rotation ='' then load_rotation else curr_rotation end  currrotation,STACK_USAGE_ID stackUsageId,(select case when stack_invoice_id <>'' and stack_invoice_id is not null"
			+ " then 'INVOICED' ELSE 'NON INVOICED' END from stack_usage where stack_usage.stack_usage_id=TRANS_DISCHARGE_LOAD.stack_usage_id) as type ,get_payer_shortname(payer_id) payerName from TRANS_DISCHARGE_LOAD left join loading_summary on loading_summary.book_dtl_id =TRANS_DISCHARGE_LOAD.book_dtl_id  where STACK_USAGE_ID=? and (shipment_term='STACKUSAGE' or shipment_term='FICY')";
	
	public final static String UPDATE_DATA="update   TRANS_DISCHARGE_LOAD  set load_vessel =?,load_rotation =?,CURR_VOYAGE =? ,curr_rotation=?,sailing_date=to_date(?,'dd/MM/YYYY') where STACK_USAGE_ID=?";
	
	public final static String UPDATE_STACK="update STACK_USAGE set  VOYAGE_NAME=? where STACK_USAGE_ID=?";
	
	public final static String APPROVE_STACK="update STACK_USAGE set  approved_by=?,approved_dt=now() where STACK_USAGE_ID=?";
	
	//public final static String UPDATE_DATA_CONT="update   TRANS_DISCHARGE_LOAD  set load_vessel =?,load_rotation =?,CURR_VOYAGE =? ,curr_rotation=?,modified_by=?,modified_date=now(),STACK_USAGE_ID=? where STACK_USAGE_ID=? and check_digit=? and container_no=? ";
	
	public final static String UPDATE_DATA_CONT="update   TRANS_DISCHARGE_LOAD  set load_vessel =?,load_rotation =?,CURR_VOYAGE =? ,curr_rotation=?,modified_by=?,modified_date=now() where STACK_USAGE_ID=? and check_digit=? and container_no=? ";

	public final static String UPDATE_GEN_HDR="update generalinvoice_hdr set vessel=null,voyage_code=?  where invoice_no =?";

			public final static String UPDATE_GEN_DTL="update generalinvoice_dtl set vessel=null,voyage=?  where invoice_no =?";
			
			public final static String GET_STACK_USAGE="select stack_invoice_id,stack_usage.stack_usage_id,simcompanyname(stack_usage.customer) customer,trans_discharge_load.load_port pol,stack_usage.pod,stack_usage.ex_voyage_name,stack_usage.voyage_name,req_for_reverse_reason from stack_usage left join trans_discharge_load  on trans_discharge_load.stack_usage_id=stack_usage.stack_usage_id  where stack_usage.stack_usage_id =? limit 1";
 
			public final static String REQ_FOR_REVERSAL="update STACK_USAGE set  req_for_reverse='Y',req_for_reverse_reason=? where STACK_USAGE_ID=?";
	
			public final static String REVERSAL_APPROVE_STACK="update STACK_USAGE set  reversal_approved_by=?,reversal_approved_dt=now() where STACK_USAGE_ID=?";
			public final static String UPDATE_DATA_CONT_OTHER="update   TRANS_DISCHARGE_LOAD  set STACK_USAGE_ID=null where STACK_USAGE_ID=? ";
			
			public final static String check_shipment="select distinct shipment_term from trans_discharge_load where stack_usage_id=? limit 1";
			
			public final static String get_stack_id="select distinct shipment_term from trans_discharge_load where stack_usage='Y' and container_no=? limit 1";
			
			public final static String get_stack_id_approve_status=" select distinct null_or_empty(su.stack_usage_id,'') as stack_usage_id from stack_usage su where null_or_empty(su.approved_by)=false and su.stack_usage_id in( select distinct stack_usage_id from trans_discharge_load where stack_usage='Y' and container_no=? and rotation_number=? limit 1)";
			
			public final static String get_stack_id_approve_status1=" select distinct su.stack_usage_id from stack_usage su where null_or_empty(su.approved_by)=true and su.stack_usage_id in( select distinct stack_usage_id from trans_discharge_load where stack_usage='Y' and container_no=? and rotation_number=? limit 1)";

			//public final static String updateList="update  trans_discharge_load  set check_digit = ?, agent_voyage_number = ?,rotation_number=?,curr_voyage=?,load_rotation =?,curr_rotation = ?, origin_port=?,load_port=?, pot1=?, pot2=?, distination_port=?,designation =?,modified_by=?,modified_date=now() where container_no=? and rotation_number=?";
			
			public final static String updateList="update trans_discharge_load set curr_voyage=?, load_rotation =?, curr_rotation = ?, modified_by=?, modified_date=now() where container_no=? and rotation_number=? and stack_usage='Y' and shipment_term in('STACKUSAGE','FICY')";

			
			public final static String updatelistCount="select count(*) from trans_discharge_load where container_no=? and rotation_number=? and shipment_term in('STACKUSAGE','FICY') and stack_usage='Y'";
			
			public final static String REASON_NOT_APPROVAL="SELECT STACK_USAGE_ID,trans_discharge_load.CONTAINER_NO containerNo,CHECK_DIGIT checkdigit,"
					+ "DESIGNATION,ORIGIN_PORT originport,LOAD_PORT loadport,DISTINATION_PORT disport,OUT_OF_GUAGE_IND,IMCO,UNNO,Agent_voyage_number voyage,"
					+ "curr_voyage currvoyage,rotation_number rotationNo,load_rotation loadrotationno,STACK_USAGE_ID as stackUsageId,"
					+ " container_moves.container_no movecontainerNo,container_moves.activity_type moveactivityType,container_moves.rotation moverotation"
					+ " ,case when container_moves.container_no is null or container_moves.container_no ='' then 'CONTAINER NO DOES NOT EXIST IN CONTAINER MOVES' else (case when container_moves.activity_type ='LOAD' and curr_rotation<>rotation then 'STACK USAGE LOAD ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION' "
					+ " when container_moves.activity_type ='DISH' and rotation_number<>rotation then 'STACK USAGE DISH ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION'  else '' end) end movereason  from trans_discharge_load" + 
					" left join container_moves on trans_discharge_load.container_no||trans_discharge_load.check_digit=container_moves.container_no " + 
				//	" and (case when container_moves.activity_type ='LOAD' then curr_rotation else rotation_number end  )=rotation  "+
					"where STACK_USAGE_ID=?";
			
			/*public final static String REASON_NOT_APPROVAL_str="  with tdl as(select string_agg( container_no,',')container_no from trans_discharge_load where stack_usage_id  = ? ) "
					+ " select movereason||' - '||(select container_no from tdl)||' - '||STACK_USAGE_ID from ( SELECT distinct STACK_USAGE_ID,  case when container_moves.container_no is null or container_moves.container_no ='' then 'CONTAINER NO DOES NOT EXIST IN CONTAINER MOVES' "
					+ " else (case when container_moves.activity_type ='LOAD' and curr_rotation<>rotation then 'STACK USAGE LOAD ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION'   when container_moves.activity_type ='DISH' and "
					+ " rotation_number<>rotation then 'STACK USAGE DISH ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION'  else '' end) end movereason  from trans_discharge_load  left join container_moves on trans_discharge_load.container_no||trans_discharge_load.check_digit=container_moves.container_no "
					+ " where STACK_USAGE_ID=?)tmp ";*/
			
			public final static String AUTO_APPROVAL="select * from stackusage_approval_test()";
			
			public static final String GET_STACK_USAGE_HDR = "  select stack_usage_id stackUsageId,simcompanyname(customer) customer,voyage_name voyage,pol,pod,fpod, discharge_dt  dischargeDt,stack_invoice_id   stackInvoice,(select string_agg(dis_load_id,',') from trans_discharge_load tdl where tdl.stack_usage_id=s.stack_usage_id) disLoadId from stack_usage s where s.stack_usage_id=? ";

			public static final String GET_DATA = "SELECT Stackusg_type stackusgtype,case when SHIPMENT_TERM='STACKUSAGE' or SHIPMENT_TERM='FICY'  then load_rotation else  VOYPORT.rotation_no end as load_rotation,SHIPMENT_TERM,  STACK_USAGE, SIMCOMPANYNAME(MLO) MLO,MLO as mloId,  CONTAINER_NO,  CHECK_DIGIT, "
					+ "  ISO_CODE,  DESIGNATION,  STOWAGE,  SEAL_NO,  CONT_CODE,  ORIGIN_PORT, "
					+ "  LOAD_PORT,  POT1,  POT2,  POT3,  DISTINATION_PORT,  CONSIGNEE,  TOTAL_WEIGHT, "
					+ "  IMCO,  UNNO,  IMCO_CODE_2,  UNNO_2,  IMCO_CODE_3,  UNNO_3,  REEFER_SET_TEMP, "
					+ "  UNIT_OF_TEMP,  OUT_OF_GUAGE_IND,  OVER_HEIGHT,  OVER_WIDTH_LEFT,  OVER_WIDTH_RIGHT,  OVER_LENGTH_FRONT, "
					+ "  OVER_LENGTH_BACK,  BILL_OF_LOADING,  SHIPPER_NAME,  SHIPPER_ADDDRESS,  CONSIGNEE_NAME,  CONSIGNEE_ADDRESS, "
					+ "  NORIFY_NAME,  NOTIFY_ADDRESS,  MASRKS_NUMER,  COMMODITY_DESC,  TARE_WEIGHT,  SIZE_TYPE,  CARGO_CONSIGN_WEIHT, "
					+ "  CREATED_DT,  CREATED_BY,  VOYAGE_AGENT_CODE,  VESSEL_NAME,  AGENT_VOYAGE_NUMBER,  PORT_CODE_DIS,  EXP_ARRIVE_DATE, "
					+ "  ROTATION_NUMBER,  MESS_TYPE,  NO_OF_INSTALMENT,  FILE_NAME,  FILEPATH,  DIS_LOAD_ID,  LINE_CODE,  BOOK_DTL_ID, "
					+ "  CURR_VOYAGE,  LOAD_VESSEL,     STACK_USAGE_ID,  REMARKS,  CURR_ROTATION,  MODIFIED_BY,  MODIFIED_DATE, "
					+ "  CURR_VESSEL,  CURR_PORTSEQ, case when PAYER_ID is null or PAYER_ID ='' then '' else SIMPAYERNAME(PAYER_ID) end PAYER_ID,PAYER_ID payerCode, "
					+ "  case when SUB_SLOT is null or SUB_SLOT ='' then '' else SIMCOMPANYNAME(SUB_SLOT) end  SUB_SLOT,mrn_no,case when ts_thc_payer is null or ts_thc_payer ='' then '' else SIMPAYERNAME(ts_thc_payer) end ts_thc_payer,ts_thc_payer thcPayerCode,acknowledge,agent_name,contact,agent_email FROM TRANS_DISCHARGE_LOAD  "
					+ "       LEFT JOIN (SELECT av.port_sequence, "
					+ "                                 av.from_port_id, "
					+ "                                 av.rotation_no, "
					+ "                                 av.eta, "
					+ "                                 av.voyage_id "
					+ "                          FROM   voyage_port av "
					+ "                                 INNER JOIN (SELECT Min(port_sequence) "
					+ "                                                    Port_sequence, "
					+ "                                                    voyage_id, "
					+ "                                                    from_port_id "
					+ "                                             FROM   voyage_port "
					+ "                                             GROUP  BY from_port_id, "
					+ "                                                       voyage_id) bv "
					+ "                                         ON bv.voyage_id = av.voyage_id "
					+ "                                            AND "
					+ "                                 av.from_port_id = bv.from_port_id "
					+ "                                            AND "
					+ "                                 av.port_sequence = bv.port_sequence) "
					+ "                         VOYPORT "
					+ "                      ON VOYPORT.voyage_id = curr_voyage "
					+ "                         AND from_port_id = trans_discharge_load.pot1 "
					+ "                         AND VOYPORT.rotation_no IS NOT NULL  where VESSEL_NAME is not null and STACK_USAGE_ID=? ";
			
			
			public static final String GENERATE_CA_NO = "select ? || lpad( (coalesce(max( substring(ca_hdr_no, 7)::int),0)+1)::text,5,'0') ca_hdr_no from stack_usage_ca_hdr  where ca_hdr_no like ? ";
			
			public static final String INSERT_CA_HDR = "insert into stack_usage_ca_hdr(ca_hdr_no,stack_usage_id,mlo,pol,pod,status,requested_by,requested_dt,stack_invoice,tdl_id,discharge_dt,reason) values(?,?,simcompanycode(upper(?)),?,?,?,?,now(),?,?,?,?) ";

			public static final String INSERT_CA_DTL = "INSERT INTO stack_usage_ca_dtl("
					+ "             ca_hdr_no, shipment_term, mlo, container_no, "
					+ "           check_digit, iso_code, designation, stowage, seal_no, cont_code, "
					+ "            origin_port, load_port, pot1, pot2, pot3, distination_port, consignee,"
					+ "            total_weight, imco, unno, imco_code_2, unno_2, imco_code_3, unno_3,"
					+ "            reefer_set_temp, unit_of_temp, out_of_guage_ind, over_height,"
					+ "            over_width_left, over_width_right, over_length_front, over_length_back,"
					+ "            bill_of_loading, shipper_name, shipper_adddress, consignee_name,"
					+ "            consignee_address, norify_name, notify_address, masrks_numer,"
					+ "            commodity_desc, tare_weight, size_type, cargo_consign_weiht,"
					+ "            voyage_agent_code, vessel_name, agent_voyage_number, port_code_dis,"
					+ "            exp_arrive_date, rotation_number, mess_type, no_of_instalment,"
					+ "            dis_load_id, line_code, remarks, sub_slot, payer_id, "
					+ "            ts_thc_payer, mrn_no, acknowledge, stackusg_type, "
					+ "            origin_port_iso, load_port_iso, pot1_iso, pot2_iso,"
					+ "            pot3_iso, destination_port_iso, agent_name, contact, agent_email,"
					+ "            book_agent,stack_usage)"
					+ "    VALUES ( ?, ?, simcompanycode(upper(?)), ?,"
					+ "            ?, ?, ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?,"
					+ "            ?, ?, ?, ?, ?,"
					+ "            ?, ?)";

			public static final String GET_STACK_CA_HDR = "SELECT stack_usage_ca_hdr_id stackCaId, ca_hdr_no caNo, stack_usage_id stackUsageId, simcompanyname(mlo) customer, pol, pod,   status, requested_by requestedBy, to_char(requested_dt,'dd/mm/yyyy') requestedDt , stack_invoice stackInvoice, tdl_id disLoadId, discharge_dt dischargeDt  FROM stack_usage_ca_hdr where status='P' and stack_usage_id=?";
			
			public static final String GET_CA_DTL = "  SELECT stack_usage_ca_dtl_id stackUsageCaDtlId,ca_hdr_no caNo,Stackusg_type stackusgtype,stack_usage , SHIPMENT_TERM, MLO MLO,MLO mloId,  CONTAINER_NO,  CHECK_DIGIT,   ISO_CODE,  DESIGNATION,  STOWAGE,  SEAL_NO,  CONT_CODE,  ORIGIN_PORT,   LOAD_PORT,  POT1,  POT2,  POT3,  DISTINATION_PORT,  CONSIGNEE,  TOTAL_WEIGHT,   IMCO,  UNNO,  IMCO_CODE_2,  UNNO_2,  IMCO_CODE_3,  UNNO_3,  REEFER_SET_TEMP,   UNIT_OF_TEMP,  OUT_OF_GUAGE_IND,  OVER_HEIGHT,  OVER_WIDTH_LEFT,  OVER_WIDTH_RIGHT,  OVER_LENGTH_FRONT,   OVER_LENGTH_BACK,  BILL_OF_LOADING,  SHIPPER_NAME,  SHIPPER_ADDDRESS,  CONSIGNEE_NAME,  CONSIGNEE_ADDRESS,   NORIFY_NAME,  NOTIFY_ADDRESS,  MASRKS_NUMER,  COMMODITY_DESC,  TARE_WEIGHT,  SIZE_TYPE,  CARGO_CONSIGN_WEIHT,      VOYAGE_AGENT_CODE,  VESSEL_NAME,  AGENT_VOYAGE_NUMBER,  PORT_CODE_DIS,  EXP_ARRIVE_DATE,   ROTATION_NUMBER,  MESS_TYPE,  NO_OF_INSTALMENT,     DIS_LOAD_ID,  LINE_CODE,         REMARKS,   PAYER_ID as PAYER_ID,  case when SUB_SLOT is null or SUB_SLOT ='' then '' else SIMCOMPANYNAME(SUB_SLOT) end  SUB_SLOT,mrn_no,ts_thc_payer ts_thc_payer,acknowledge,agent_name,contact,agent_email FROM stack_usage_ca_dtl       where   ca_hdr_no=? ";
			
			public static final String Approve_CA_HDR = "update stack_usage_ca_hdr set status='A',approved_by =?, approved_dt  =now()  where ca_hdr_no=? ";
			
			public static final String Reject_CA_HDR = "update stack_usage_ca_hdr set status='R',rejected_by=?,rejected_dt=now()  where ca_hdr_no=? ";
			
			public static final String OLD_TDL_REV_by_stack_id = "  update trans_discharge_load set container_no = 'RV_'||container_no, reversed  ='Y' where stack_usage_id = ? ";

			public static final String OLD_TDL_REV = "  update trans_discharge_load set container_no = ?||'CA_'||container_no, reversed  ='Y' where dis_load_id  in(select unnest(string_to_array(?, ',')))";
			
			public static final String OLD_STACK_REV = "  update stack_usage  set req_for_reverse  ='Y',req_for_reverse_reason=?, reversal_approved_by=? , reversal_approved_dt=now() where stack_usage_id=?";
			
			
			public static final String GET_CONTAINER_DETAILS_DELETE = "select CONTAINER_NO containerNo,CHECK_DIGIT checkdigit,DESIGNATION,ORIGIN_PORT originport,LOAD_PORT loadport, "
                                   +" DISTINATION_PORT disport,OUT_OF_GUAGE_IND,IMCO,UNNO,Agent_voyage_number voyage,curr_voyage currvoyage, "
                                    +" rotation_number rotationNo,load_rotation loadrotationno,STACK_USAGE_ID as stackUsageId, "
                                    +" book_dtl_id from TRANS_DISCHARGE_LOAD where STACK_USAGE_ID=? ";
			public static final String UPDATEBOOKING = "select count(*) from trans_discharge_load where STACK_USAGE_ID=? and  (book_dtl_id is not null or book_dtl_id !='')";
			
			public final static String DEL_TDL_CNTR_BY_SUSID ="delete from trans_discharge_load where stack_usage_id=?";
			
			public static final String GET_BOOKING_COUNT ="Select count(*) from TRANS_DISCHARGE_LOAD WHERE stack_usage_id=? and (book_dtl_id is not null or book_dtl_id != '')";

			public static final String GET_STACK_INV_COUNT = "Select count(*) from STACK_USAGE WHERE stack_usage_id=? AND ( (approved_by IS NOT NULL AND approved_by <> '')  OR (stack_invoice_id IS NOT NULL AND stack_invoice_id <> '') ) ";
			
			public static final String GET_CONTAINER ="select string_agg(container_no,',') from TRANS_DISCHARGE_LOAD WHERE stack_usage_id=?";
			
			public static final String GET_CNT_MOVE_COUNT = " with su as(select distinct STACK_USAGE.STACK_USAGE_ID stackUsageId,shipment_term shipmentterms,  rotation_number rotationNo, "
					+ "case when trans_discharge_load.shipment_term='STACKUSAGE' or trans_discharge_load.shipment_term='FICY'  then curr_rotation else rotation_no end loadrotationno,containercount from STACK_USAGE "
					+ "inner join (select distinct shipment_term,rotation_number,stack_usage_id,book_dtl_id,curr_rotation,count(*) containercount from trans_discharge_load where exp_arrive_date is not null and exp_arrive_date<>'' "
					+ "group by shipment_term,rotation_number,stack_usage_id,book_dtl_id,curr_rotation) trans_discharge_load on STACK_USAGE.stack_usage_id=trans_discharge_load.stack_usage_id left join voyage_port vb on STACK_USAGE.VOYAGE_NAME=vb.voyage_id "
					+ "where STACK_USAGE.STACK_USAGE_ID=? ), "
					+ "count as(  SELECT  STACK_USAGE_ID,containercount   from trans_discharge_load,container_moves,SU where trans_discharge_load.container_no||trans_discharge_load.check_digit=container_moves.container_no "
//					+ "and trans_discharge_load.iso_code=container_moves.size "
					+ "and SU.stackUsageId=trans_discharge_load.STACK_USAGE_ID  and  rotation_number   =rotation group by STACK_USAGE_ID,containercount having count(*)=containercount ) "
					+ "select count(*) from count ";
			
			public static final String stack_rot_count = "with tdl as(select stack_usage_id ,mlo,rotation_number,string_agg(replace(upper( container_no||check_digit),' ',''),'@') as container_nos from trans_discharge_load group by stack_usage_id ,mlo,rotation_number ), "
					+ " stck_cnt as( select tdl.rotation_number, string_agg(container_nos,'@') as cntno from stack_usage su inner join tdl on tdl.stack_usage_id =su.stack_usage_id where null_or_empty(su.reversal_approved_by)=true and "
					+ " ( tdl.rotation_number ) in(select tdl.rotation_number from stack_usage s1 join tdl on tdl.stack_usage_id=s1.stack_usage_id where s1.stack_usage_id = ? ) group by tdl.rotation_number), "
					+ " final as(select *,(select count(*) from (select unnest(string_to_array( cntno, '@')) )ct1)ct1, (select count(*) from (select distinct unnest(string_to_array( cntno, '@')) )ct1)disct1 from stck_cnt ) "
					+ " select case when ct1= disct1 then 1 else 0 end as cnt from final";
			
			/*public final static String REASON_NOT_APPROVAL_str="  with tdl as(select string_agg( container_no,',')container_no from trans_discharge_load where stack_usage_id  = ? and stack_usage = 'Y') "
					+ " select movereason||' - '||(select container_no from tdl)||' - '||STACK_USAGE_ID from ( SELECT distinct STACK_USAGE_ID,  case when container_moves.container_no is null or container_moves.container_no ='' then 'CONTAINER NO DOES NOT EXIST IN CONTAINER MOVES' "
					+ " else (case when curr_rotation<>rotation then 'STACK USAGE LOAD ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION'   when "
					+ " rotation_number<>rotation then 'STACK USAGE DISH ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION'  else '' end) end movereason  from trans_discharge_load  left join container_moves on trans_discharge_load.container_no||trans_discharge_load.check_digit=container_moves.container_no "
					+ " where STACK_USAGE_ID=?)tmp where tmp.movereason != '' and tmp.movereason is not null";*/
			
			public final static String REASON_NOT_APPROVAL_str="  with tdl as(select string_agg( container_no,',')container_no from trans_discharge_load where stack_usage_id  = ? and stack_usage = 'Y') "
					+ " select movereason||' - '||(select container_no from tdl)||' - '||STACK_USAGE_ID from ( SELECT distinct STACK_USAGE_ID,  case when container_moves.container_no is null or container_moves.container_no ='' then 'CONTAINER NO DOES NOT EXIST IN CONTAINER MOVES' "
					+ " else (case when container_moves.activity_type ='LOAD' and curr_rotation<>rotation then 'STACK USAGE LOAD ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION'   when container_moves.activity_type ='DISH' and "
					+ " rotation_number<>rotation then 'STACK USAGE DISH ROTATION NUMBER '||curr_rotation||' NOT MATCHING WITH CONT MOVE ROTATION'  else 'Check with Exception Report for the Cause of the issue' end) end movereason  from trans_discharge_load  left join container_moves on trans_discharge_load.container_no||trans_discharge_load.check_digit=container_moves.container_no "
					+ " where STACK_USAGE_ID=?)tmp where null_or_empty(tmp.movereason)=false and tmp.movereason is not null limit 1";
			
			public final static String GET_TDL_STK_CM = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer),pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.rotation_number from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and "
					+ "null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'),   cm as (select  rotation, activity_type, container_no from container_moves where created_date  ::date >=(now()-interval '40 day')::date ) "
					+ "select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move available!' end remarks  from cm left join  tdl on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no)   order by  stack_usage_id"; 
			
			public final static String GET_TDL_STK_CM_detail = "with tdl as (select su.stack_usage_id,su.discharge_dt,simcompanyname(su.customer),pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.rotation_number,mlo from stack_usage su join trans_discharge_load   		      tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'), "
					+ "		         cm as (select  rotation, activity_type, container_no from container_moves where created_date  ::date >=(now()-interval '40 day')::date ), "
					+ "			 finl as( select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move available!' end remarks  from tdl left join  cm on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no)   order by  stack_usage_id), "
					+ "			 stk_cnt as ( "
					+ "			 select stack_usage_id,discharge_dt,count(stack_usage_id) as tdlcount,simcompanyname(mlo) as mlo from  tdl group by stack_usage_id,discharge_dt,mlo), "
					+ "			 cm_cnt as (select stack_usage_id,count(stack_usage_id) as cmcount from finl where null_or_empty(container_no) =false group by stack_usage_id) "
					+ "			 select stk_cnt.stack_usage_id,stk_cnt.discharge_dt,tdlcount,null_or_empty(cmcount,0) cmcount,tdlcount-null_or_empty(cmcount,0) as unmatchedcnt,stk_cnt.mlo from stk_cnt left join cm_cnt on stk_cnt.stack_usage_id=cm_cnt.stack_usage_id where substring(stk_cnt.discharge_dt,8,10)::Integer > 2020 order by stack_usage_id,discharge_dt";

			public final static String GET_TDL_ONLY_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.rotation_number,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true  and tdl.stack_usage='Y' ), "   
					+" cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '40 day')::date)   "
					+" select *   from tdl where (tdl.tdlcontainer_no, tdl.rotation_number) not in(select container_no,rotation from cm ) order by stack_usage_id,rotation_number,tdlcontainer_no ";
			
			public final static String GET_CM_ONLY_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.rotation_number,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true  and tdl.stack_usage='Y' ), "   
					+" cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '40 day')::date)   "
					+" select distinct *   from cm where (container_no,rotation) not in(select tdl.tdlcontainer_no, tdl.rotation_number from tdl ) order by rotation,container_no";
			
			public final static String GET_VSL_MMTCH_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.rotation_number,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y' ), "
					+ "cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '40 day')::date)   select distinct *   from cm join tdl  on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no) where vessel!=vessel_name  order by  stack_usage_id,rotation,container_no";
			
			public final static String GET_CNTTYP_MMTCH_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.rotation_number,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'),  "
					+ "cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where created_date  ::date >=(now()-interval '40 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no) where (iso_code !=size or cont_type!=cntrtype)  order by  stack_usage_id,rotation,container_no";
			
			public final static String GET_WGHT_MMTCH_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.rotation_number,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,(total_weight::numeric /10) as total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'),  "
					+ "cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,COALESCE(NULLIF(CAST(NULLIF(weight, '') AS VARCHAR), ''), '0.0') " 
					+ " weight,vessel from container_moves where created_date  ::date >=(now()-interval '40 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no) where (weight::numeric!=total_weight::numeric)  order by  stack_usage_id,rotation,container_no";

			//Load start//
			
			public final static String GET_Load_TDL_STK_CM = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer),pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and \r" + 
					"					null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'),   cm as (select  rotation, activity_type, container_no from container_moves where activity_type='LOAD' and created_date  ::date >=(now()-interval '40 day')::date ) \r" + 
					"					select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move available!' end remarks  from cm left join  tdl on (cm.rotation = tdl.curr_rotation and tdl.tdlcontainer_no =cm.container_no)   order by  stack_usage_id"; 
			
			public final static String GET_Load_TDL_STK_CM_detail = "with tdl as (select su.stack_usage_id,su.discharge_dt,simcompanyname(su.customer),pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation,mlo from stack_usage su join trans_discharge_load   		      tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'), \r" + 
					"							         cm as (select  rotation, activity_type, container_no from container_moves where activity_type='LOAD' and created_date  ::date >=(now()-interval '40 day')::date ), \r" + 
					"								 finl as( select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move available!' end remarks  from tdl left join  cm on (cm.rotation = tdl.curr_rotation and tdl.tdlcontainer_no =cm.container_no)   order by  stack_usage_id), \r" + 
					"								 stk_cnt as ( \r" + 
					"								 select stack_usage_id,discharge_dt,count(stack_usage_id) as tdlcount,simcompanyname(mlo) as mlo from  tdl group by stack_usage_id,discharge_dt,mlo), \r" + 
					"								 cm_cnt as (select stack_usage_id,count(stack_usage_id) as cmcount from finl where null_or_empty(container_no) =false group by stack_usage_id) \r" + 
					"								 select stk_cnt.stack_usage_id,stk_cnt.discharge_dt,tdlcount,null_or_empty(cmcount,0) cmcount,tdlcount-null_or_empty(cmcount,0) as unmatchedcnt,stk_cnt.mlo from stk_cnt left join cm_cnt on stk_cnt.stack_usage_id=cm_cnt.stack_usage_id where substring(stk_cnt.discharge_dt,8,10)::Integer > 2020 order by stack_usage_id,discharge_dt";

			public final static String GET_Load_TDL_ONLY_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true  and tdl.stack_usage='Y' ),    \r" + 
					"					 cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where activity_type='LOAD' and created_date  ::date >=(now()-interval '40 day')::date)   \r" + 
					"					 select *   from tdl where (tdl.tdlcontainer_no, tdl.curr_rotation) not in(select container_no,rotation from cm ) order by stack_usage_id,curr_rotation,tdlcontainer_no ";
			
			public final static String GET_Load_CM_ONLY_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true  and tdl.stack_usage='Y' ),    \r" + 
					"					 cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where activity_type='LOAD' and created_date  ::date >=(now()-interval '40 day')::date)   \r" + 
					"					 select distinct *   from cm where (container_no,rotation) not in(select tdl.tdlcontainer_no, tdl.curr_rotation from tdl ) order by rotation,container_no";			
			
			public final static String GET_Load_VSL_MMTCH_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y' ), \r" + 
					"					cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where activity_type='LOAD' and created_date  ::date >=(now()-interval '40 day')::date)   select distinct *   from cm join tdl  on (cm.rotation = tdl.curr_rotation and tdl.tdlcontainer_no =cm.container_no) where vessel!=vessel_name  order by  stack_usage_id,rotation,container_no";
			
			public final static String GET_Load_CNTTYP_MMTCH_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'),  \r" + 
					"					cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where activity_type='LOAD' and created_date  ::date >=(now()-interval '40 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.curr_rotation and tdl.tdlcontainer_no =cm.container_no) where (iso_code !=size or cont_type!=cntrtype)  order by  stack_usage_id,rotation,container_no ";
			
			public final static String GET_Load_WGHT_MMTCH_detail = "with tdl as (select su.stack_usage_id,simcompanyname(su.customer) customer,pol,pod  ,tdl.container_no||tdl.check_digit as tdlcontainer_no,tdl.curr_rotation,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,(total_weight::numeric /10) as total_weight from stack_usage su join trans_discharge_load  tdl on tdl.stack_usage_id=su.stack_usage_id where null_or_empty(su.approved_by)=true and null_or_empty(su.stack_invoice_id)=true and tdl.stack_usage='Y'),  \r" + 
					"					cm as (select  size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,COALESCE(NULLIF(CAST(NULLIF(weight, '') AS VARCHAR), ''), '0.0') " + 
					" weight,vessel from container_moves where activity_type='LOAD' and created_date  ::date >=(now()-interval '40 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.curr_rotation and tdl.tdlcontainer_no =cm.container_no) where (weight::numeric!=total_weight::numeric)  order by  stack_usage_id,rotation,container_no";

			
			//LOad end//
			
			//TGX start//
			
			public final static String GET_TGX_TDL_STK_CM = "with tdl as (select rotation_number,line_code,simcompanyname(mlo),origin_port pol,port_code_dis pod,container_no||check_digit as tdlcontainer_no,agent_voyage_number from trans_discharge_load  where   null_or_empty(rotation_number)=false and shipment_term='TBL' and line_code='TGX'),   cm as (select  rotation, activity_type, container_no,substring(line,1,3) line from container_moves where line like 'TGX%' and created_date  ::date >=(now()-interval '100 day')::date ) " + 
					"					select *,case when null_or_empty(container_no)=true  then 'Container Move not found!' else 'Container Move available!' end remarks  from cm left join  tdl on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no and tdl.line_code=cm.line)   order by  cm.rotation,cm.container_no";


			public final static String GET_TGX_TDL_ONLY_detail = " with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TGX' and reversed is null ),   " + 
					"					 cm as (select substring(line,1,3) line ,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '100 day')::date)   " + 
					"					 select *   from tdl where (tdl.tdlcontainer_no, tdl.rotation_number, tdl.line_code) not in(select container_no,rotation,line from cm ) order by rotation_number,tdlcontainer_no";
			
			public final static String GET_TGX_CM_ONLY_detail = "with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TGX' and reversed is null ), " + 
					"					 cm as (select substring(line,1,3) line , size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TGX%' and  created_date  ::date >=(now()-interval '100 day')::date)   " + 
					"					 select distinct * from cm where (container_no,rotation,line) not in(select tdl.tdlcontainer_no, tdl.rotation_number,tdl.line_code from tdl ) order by rotation,container_no";
			
			public final static String GET_TGX_VSL_MMTCH_detail = " with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TGX' and reversed is null ), " + 
					"					cm as (select  substring(line,1,3) line, size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TGX%' and created_date  ::date >=(now()-interval '100 day')::date)   select distinct *   from cm join tdl  on (tdl.rotation_number = cm.rotation and tdl.tdlcontainer_no =cm.container_no and tdl.line_code = cm.line) where vessel!=vessel_name  order by  rotation,container_no";
			
			public final static String GET_TGX_CNTTYP_MMTCH_detail = "with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight,agent_voyage_number from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TGX' and reversed is null),  " + 
					"					cm as (select  substring(line,1,3) line,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TGX%' and created_date  ::date >=(now()-interval '100 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no and tdl.line_code =cm.line) where (iso_code !=size or cont_type!=cntrtype)  order by  rotation,container_no";
			
			public final static String GET_TGX_WGHT_MMTCH_detail = "with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,(total_weight::numeric /10) as total_weight,agent_voyage_number from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TGX' and reversed is null),  " + 
					"					cm as (select  substring(line,1,3) line,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TGX%' and created_date  ::date >=(now()-interval '100 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no and tdl.line_code=cm.line) where (weight::numeric!=total_weight::numeric)  order by  rotation,container_no";

			public final static String getTgxTdlCntMovesSummary = "select * from(select row_number() over() rno1,* from (with tdl as (select  rotation_number,line_code dischargeLine,simcompanyname(mlo),origin_port pol,port_code_dis pod,container_no||check_digit as tdlcontainer_no,exp_arrive_date discharge_dt,mlo dischargemlo,agent_voyage_number dischargeexvoyage,(total_weight::numeric /10) as dischargeTotalWeight from trans_discharge_load  where    null_or_empty(rotation_number)=false and line_code='TGX'  and null_or_empty(rotation_number)=false ), "
					+ " cm as (select  rotation, activity_type, container_no,substring(line,1,3) line from container_moves where activity_type='DISCH' and line like 'TGX%' and created_date  ::date >=(now()-interval '100 day')::date ), "
					+ " finl as( select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move availble!' end remarks  from tdl left join  cm on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no)   order by  rotation_number), "
					+ " stk_cnt as ( select rotation_number,discharge_dt,count(rotation_number) as tdlcount,simcompanyname(dischargemlo) as dischargemlo,dischargeexvoyage,dischargeTotalWeight,dischargeLine from  tdl group by rotation_number,discharge_dt,dischargemlo,dischargeexvoyage,dischargeTotalWeight,dischargeLine),  " 
					+ "								 cm_cnt as (select rotation_number,count(rotation_number) as cmcount from finl where null_or_empty(container_no) =false group by rotation_number) ,  " 
					+ "								 a as(select stk_cnt.rotation_number,stk_cnt.discharge_dt,tdlcount,null_or_empty(cmcount,0) cmcount,tdlcount-null_or_empty(cmcount,0) as unmatchedcnt,stk_cnt.dischargemlo,stk_cnt.dischargeexvoyage,to_char(coalesce(arrival.berthed),'dd/MM/YYYY') berthed,to_char(coalesce(dept.vessel_sailed),'dd/MM/YYYY') sailed,arrival.to_port arrivalPort,dept.port_id deptPort,stk_cnt.dischargeTotalWeight,stk_cnt.dischargeLine  from stk_cnt left join cm_cnt on stk_cnt.rotation_number=cm_cnt.rotation_number  " 
					+ "								 left join vessel_arrival_hdr arrival on arrival.voyage_id=stk_cnt.dischargeexvoyage  " 
					+ "								 left join vessel_departure_hdr dept on dept.voyage_no=stk_cnt.dischargeexvoyage)  " 
					+ "								 select * from a where arrivalPort like 'AEJE1%' and deptPort  like 'AEJE1%'  )t)yy  " 
					+ " FULL JOIN " 
					+ " (select row_number() over() rno2,* from  (with tdl1 as (select  curr_rotation,line_code loadLine,simcompanyname(mlo),origin_port pol,port_code_dis pod,container_no||check_digit as tdlcontainer_no,exp_arrive_date discharge_dt,mlo loadmlo,agent_voyage_number loadexvoyage,(total_weight::numeric /10) as LoadTotalWeight from trans_discharge_load  where   null_or_empty(rotation_number)=false and line_code='TGX' and null_or_empty(curr_rotation)=false),  " 
					+ "							         cm1 as (select  rotation, activity_type, container_no,substring(line,1,3) line from container_moves where activity_type='LOAD' and line like 'TGX%' and created_date  ::date >=(now()-interval '100 day')::date ),  " 
					+ "								 finl1 as( select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move availble!' end remarks  from tdl1 left join  cm1 on (cm1.rotation = tdl1.curr_rotation and tdl1.tdlcontainer_no =cm1.container_no)   order by  curr_rotation),  " 
					+ "								 stk_cnt1 as (  " 
					+ "								 select curr_rotation,discharge_dt,count(curr_rotation) as tdlcount1,simcompanyname(loadmlo) as loadmlo,loadexvoyage,LoadTotalWeight,loadLine from  tdl1 group by curr_rotation,discharge_dt,loadmlo,loadexvoyage,LoadTotalWeight,loadLine),  " 
					+ "								 cm_cnt1 as (select curr_rotation,count(curr_rotation) as cmcount1 from finl1 where null_or_empty(container_no) =false group by curr_rotation) ,  " 
					+ "								 a1 as(select distinct stk_cnt1.curr_rotation,stk_cnt1.discharge_dt,tdlcount1,null_or_empty(cmcount1,0) cmcount1,tdlcount1-null_or_empty(cmcount1,0) as unmatchedcnt1,stk_cnt1.loadmlo,stk_cnt1.loadexvoyage,to_char(coalesce(arrival1.berthed),'dd/MM/YYYY') berthed1,to_char(coalesce(dept1.vessel_sailed),'dd/MM/YYYY') sailed1,arrival1.to_port arrivalPort1,dept1.port_id deptPort1,stk_cnt1.LoadTotalWeight,stk_cnt1.loadLine from stk_cnt1 left join cm_cnt1 on stk_cnt1.curr_rotation=cm_cnt1.curr_rotation  " 
					+ "								 left join vessel_arrival_hdr arrival1 on arrival1.voyage_id=stk_cnt1.loadexvoyage  " 
					+ "								 left join vessel_departure_hdr dept1 on dept1.voyage_no=stk_cnt1.loadexvoyage )  " 
					+ "								 select * from a1 where arrivalPort1 like 'AEJE1%' and deptPort1  like 'AEJE1%'  " 
					+ "								 )t1)test  on rno1=rno2 ";
			
			//TGX end//
			
			//TASS start//
			
			public final static String GET_TASS_TDL_STK_CM = "with tdl as (select rotation_number,line_code,simcompanyname(mlo),origin_port pol,port_code_dis pod,container_no||check_digit as tdlcontainer_no,agent_voyage_number from trans_discharge_load  where   null_or_empty(rotation_number)=false and shipment_term='TBL' and line_code='TASS'),   cm as (select  rotation, activity_type, container_no,substring(line,1,3) line from container_moves where line like 'TASS%' and created_date  ::date >=(now()-interval '100 day')::date ) " + 
					"					select *,case when null_or_empty(container_no)=true  then 'Container Move not found!' else 'Container Move available!' end remarks  from cm left join  tdl on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no and tdl.line_code=cm.line)   order by  cm.rotation,cm.container_no";


			public final static String GET_TASS_TDL_ONLY_detail = " with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TASS' and reversed is null ),   " + 
					"					 cm as (select substring(line,1,3) line ,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where  created_date  ::date >=(now()-interval '100 day')::date)   " + 
					"					 select *   from tdl where (tdl.tdlcontainer_no, tdl.rotation_number, tdl.line_code) not in(select container_no,rotation,line from cm ) order by rotation_number,tdlcontainer_no";
			
			public final static String GET_TASS_CM_ONLY_detail = "with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TASS' and reversed is null ), " + 
					"					 cm as (select substring(line,1,3) line , size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TASS%' and  created_date  ::date >=(now()-interval '100 day')::date)   " + 
					"					 select distinct * from cm where (container_no,rotation,line) not in(select tdl.tdlcontainer_no, tdl.rotation_number,tdl.line_code from tdl ) order by rotation,container_no";
			
			public final static String GET_TASS_VSL_MMTCH_detail = " with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TASS' and reversed is null ), " + 
					"					cm as (select  substring(line,1,3) line, size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TASS%' and created_date  ::date >=(now()-interval '100 day')::date)   select distinct *   from cm join tdl  on (tdl.rotation_number = cm.rotation and tdl.tdlcontainer_no =cm.container_no and tdl.line_code = cm.line) where vessel!=vessel_name  order by  rotation,container_no";
			
			public final static String GET_TASS_CNTTYP_MMTCH_detail = "with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,total_weight,agent_voyage_number from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TASS' and reversed is null),  " + 
					"					cm as (select  substring(line,1,3) line,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TASS%' and created_date  ::date >=(now()-interval '100 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no and tdl.line_code =cm.line) where (iso_code !=size or cont_type!=cntrtype)  order by  rotation,container_no";
			
			public final static String GET_TASS_WGHT_MMTCH_detail = "with tdl as (select rotation_number,exp_arrive_date discharge_dt,simcompanyname(mlo) ,origin_port pol,port_code_dis pod  ,container_no||check_digit as tdlcontainer_no,line_code,vessel_name,case when designation='MT' then 'MT' when designation like '%T%' then 'FULL' else 'U' end cntrtype ,iso_code ,(total_weight::numeric /10) as total_weight,agent_voyage_number from  trans_discharge_load where     null_or_empty(rotation_number)=false and line_code='TASS' and reversed is null),  " + 
					"					cm as (select  substring(line,1,3) line,size ,case when cont_type like any(array['%T%','%F%','%E%']) then 'FULL'  when cont_type like 'M%' then 'MT' else 'UN' end cont_type,rotation, activity_type, container_no,pol,pod,fpod,weight,vessel from container_moves where line like 'TASS%' and created_date  ::date >=(now()-interval '100 day')::date )   select distinct *   from cm join tdl  on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no and tdl.line_code=cm.line) where (weight::numeric!=total_weight::numeric)  order by  rotation,container_no";

			public final static String getTassTdlCntMovesSummary = "select * from(select row_number() over() rno1,* from (with tdl as (select  rotation_number,line_code dischargeLine,simcompanyname(mlo),origin_port pol,port_code_dis pod,container_no||check_digit as tdlcontainer_no,exp_arrive_date discharge_dt,mlo dischargemlo,agent_voyage_number dischargeexvoyage,(total_weight::numeric /10) as dischargeTotalWeight from trans_discharge_load  where    null_or_empty(rotation_number)=false and line_code='TASS'  and null_or_empty(rotation_number)=false ), "
					+ " cm as (select  rotation, activity_type, container_no,substring(line,1,3) line from container_moves where activity_type='DISCH' and line like 'TASS%' and created_date  ::date >=(now()-interval '100 day')::date ), "
					+ " finl as( select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move availble!' end remarks  from tdl left join  cm on (cm.rotation = tdl.rotation_number and tdl.tdlcontainer_no =cm.container_no)   order by  rotation_number), "
					+ " stk_cnt as ( select rotation_number,discharge_dt,count(rotation_number) as tdlcount,simcompanyname(dischargemlo) as dischargemlo,dischargeexvoyage,dischargeTotalWeight,dischargeLine from  tdl group by rotation_number,discharge_dt,dischargemlo,dischargeexvoyage,dischargeTotalWeight,dischargeLine),  " 
					+ "								 cm_cnt as (select rotation_number,count(rotation_number) as cmcount from finl where null_or_empty(container_no) =false group by rotation_number) ,  " 
					+ "								 a as(select stk_cnt.rotation_number,stk_cnt.discharge_dt,tdlcount,null_or_empty(cmcount,0) cmcount,tdlcount-null_or_empty(cmcount,0) as unmatchedcnt,stk_cnt.dischargemlo,stk_cnt.dischargeexvoyage,to_char(coalesce(arrival.berthed),'dd/MM/YYYY') berthed,to_char(coalesce(dept.vessel_sailed),'dd/MM/YYYY') sailed,arrival.to_port arrivalPort,dept.port_id deptPort,stk_cnt.dischargeTotalWeight,stk_cnt.dischargeLine  from stk_cnt left join cm_cnt on stk_cnt.rotation_number=cm_cnt.rotation_number  " 
					+ "								 left join vessel_arrival_hdr arrival on arrival.voyage_id=stk_cnt.dischargeexvoyage  " 
					+ "								 left join vessel_departure_hdr dept on dept.voyage_no=stk_cnt.dischargeexvoyage)  " 
					+ "								 select * from a where arrivalPort like 'AEJE1%' and deptPort  like 'AEJE1%'  )t)yy  " 
					+ " FULL JOIN " 
					+ " (select row_number() over() rno2,* from  (with tdl1 as (select  curr_rotation,line_code loadLine,simcompanyname(mlo),origin_port pol,port_code_dis pod,container_no||check_digit as tdlcontainer_no,exp_arrive_date discharge_dt,mlo loadmlo,agent_voyage_number loadexvoyage,(total_weight::numeric /10) as LoadTotalWeight from trans_discharge_load  where   null_or_empty(rotation_number)=false and line_code='TASS' and null_or_empty(curr_rotation)=false),  " 
					+ "							         cm1 as (select  rotation, activity_type, container_no,substring(line,1,3) line from container_moves where activity_type='LOAD' and line like 'TASS%' and created_date  ::date >=(now()-interval '100 day')::date ),  " 
					+ "								 finl1 as( select *,case when null_or_empty(container_no)=true then 'Container Move not found!' else 'Container Move availble!' end remarks  from tdl1 left join  cm1 on (cm1.rotation = tdl1.curr_rotation and tdl1.tdlcontainer_no =cm1.container_no)   order by  curr_rotation),  " 
					+ "								 stk_cnt1 as (  " 
					+ "								 select curr_rotation,discharge_dt,count(curr_rotation) as tdlcount1,simcompanyname(loadmlo) as loadmlo,loadexvoyage,LoadTotalWeight,loadLine from  tdl1 group by curr_rotation,discharge_dt,loadmlo,loadexvoyage,LoadTotalWeight,loadLine),  " 
					+ "								 cm_cnt1 as (select curr_rotation,count(curr_rotation) as cmcount1 from finl1 where null_or_empty(container_no) =false group by curr_rotation) ,  " 
					+ "								 a1 as(select distinct stk_cnt1.curr_rotation,stk_cnt1.discharge_dt,tdlcount1,null_or_empty(cmcount1,0) cmcount1,tdlcount1-null_or_empty(cmcount1,0) as unmatchedcnt1,stk_cnt1.loadmlo,stk_cnt1.loadexvoyage,to_char(coalesce(arrival1.berthed),'dd/MM/YYYY') berthed1,to_char(coalesce(dept1.vessel_sailed),'dd/MM/YYYY') sailed1,arrival1.to_port arrivalPort1,dept1.port_id deptPort1,stk_cnt1.LoadTotalWeight,stk_cnt1.loadLine from stk_cnt1 left join cm_cnt1 on stk_cnt1.curr_rotation=cm_cnt1.curr_rotation  " 
					+ "								 left join vessel_arrival_hdr arrival1 on arrival1.voyage_id=stk_cnt1.loadexvoyage  " 
					+ "								 left join vessel_departure_hdr dept1 on dept1.voyage_no=stk_cnt1.loadexvoyage )  " 
					+ "								 select * from a1 where arrivalPort1 like 'AEJE1%' and deptPort1  like 'AEJE1%'  " 
					+ "								 )t1)test  on rno1=rno2 ";
			
			//TASS end//
			
			public final static String Delete_StackUsage_container ="select * from stackusage_updation(?,?)";
			
			public static final String GET_REF_LIST = "select distinct reference_no as id,reference_no as text from direct_misc_invoice_request order by reference_no asc ";
}