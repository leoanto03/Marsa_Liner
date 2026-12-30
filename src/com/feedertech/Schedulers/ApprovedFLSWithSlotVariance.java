package com.feedertech.Schedulers;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceQueryUtil;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceSlotBean;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("ApprovedFLSWithSlotVariance")
public class ApprovedFLSWithSlotVariance extends MailUtility {

	
	@Autowired
	SchedularSummary schedularSummary; 
	
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
    public static final String DEFAULT_ENCODING = "UTF-8";
    static BASE64Encoder enc = new BASE64Encoder();
    static BASE64Decoder dec = new BASE64Decoder();
    
	public static String scheduleId;
	@Value("${scheduler.ApprovedFLSWithSlotVariance}")
	public void setScheduleId(String val) {
		ApprovedFLSWithSlotVariance.scheduleId = val;
	}


	public   void ApprovedFLSWithSlotVarianceScheduler() throws Exception {
		
	 	String db = ConfigurationProps.DBConnection;
	    String user = ConfigurationProps.DBuserName;
	    String password = ConfigurationProps.DBpassword;
		Connection conn = null;
		String schedularSeqId = null;
		PreparedStatement psl2 = null;
		try {
			
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);

			/*
			 * ResultSet rsSeqmanual = null;
			 * 
			 * PreparedStatement pslSeqmanual =
			 * conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			 * pslSeqmanual.setString(1, scheduleId); rsSeqmanual =
			 * pslSeqmanual.executeQuery(); while (rsSeqmanual.next()) {
			 * schedularSeqId = rsSeqmanual.getString("scheduler_id"); if
			 * (CommonUtil.returnEmptyForNull(schedularSeqId).contains("SC")) {
			 * schedularSeqId = null; } }
			 * 
			 * String ip ; try(final DatagramSocket socket = new
			 * DatagramSocket()){
			 * socket.connect(InetAddress.getByName("8.8.8.8"), 10002); ip =
			 * socket.getLocalAddress().getHostAddress(); }
			 * 
			 * 
			 * ResultSet rsSeq = null; if (schedularSeqId == null) {
			 * 
			 * PreparedStatement pslSeq =
			 * conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq); rsSeq
			 * = pslSeq.executeQuery(); while (rsSeq.next()) { schedularSeqId =
			 * rsSeq.getString("scheduler_id"); } }
			 * 
			 * //ResultSet rs=null; PreparedStatement
			 * psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			 * psl.setString(1, scheduleId); psl.setString(2,
			 * "Approved FLS Without Slot Variance Cleared scheduler start");
			 * psl.setString(3, schedularSeqId); psl.setString(4, ip);
			 * psl.execute();
			 */
			

			Email email = new Email();

			List<FlsSlotVarianceSlotBean> bean = getViewSlotVarianceSummary();
			
			StringBuffer st = new StringBuffer();
			
			Calendar calendar = Calendar.getInstance();
		    calendar.add(Calendar.HOUR, -2);
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
			System.out.println(formatter.format(calendar.getTime()));
			
			st.append("<html><body>");
			if (bean.size() > 0) {
				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ " The following Loadings are Approved within "+ formatter.format(calendar.getTime()) +" and still slot variance not cleared. </b></FONT></td></tr><br>"
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLACK'><b>Please note : Red colour loadings are old records and old records are considered from '01/01/2023'</b></FONT></td></tr>"
							+ "</TABLE><br> ");

				st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
										+ "<TR style='background-color: yellow;'>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LOADING_ID</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>BL_NO</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL SEQ</font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED DATE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED PERSON SYSTEM ID</font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED PERSON </b></font></TD>"
										+ "</TR>");
			}
			boolean flag = false;

			for (FlsSlotVarianceSlotBean innerBean : bean) {	
				flag = true;
				
				if(innerBean.isOldLoading()) {
					st.append("<TR style='background-color: #ff9999;'><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getVoyage()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getLoadingId()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getBlNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getPol()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getPolSeq()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getCust()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getApproved_date()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getEmpId()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getEmpName()
							+ "</font></TD></TR>");
				} else {
					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getVoyage()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getLoadingId()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getBlNo()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getPol()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getPolSeq()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getCust()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getApproved_date()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getEmpId()
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ innerBean.getEmpName()
							+ "</font></TD></TR>");
				}
			}
			if(!flag){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}

			st.append("</table></body></html>");					

			//String from = "appsupport@marsaocean.com";
			String from = "billingsupport@iwsline.com";
			String toIds="support@iwsline.com";
			
			
			//String toIds ="Rinto@iwsline.com,bmj@iwsline.com,acct@iwsline.com,acctp@iwsline.com,ops11@iwsline.com,ops5@iwsline.com,billing@iwsline.com,jinisha@iwsline.com";
//			//String toIds ="kishore@paragondynamics.in";
			//String ccIds ="support@iwsline.com";

			String[] to = separtormailIds(toIds);
			//String[] cc = separtormailIds(ccIds);

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			//email.setCcEmailAddress(cc);
			email.setBodyHtml(st.toString());
			email.setSubject("MARSALINER - Loadings Approved and Slot Variance not cleared from - "+formatter.format(calendar.getTime()));

			sendMail(email, "");
						
			/*
			 * psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			 * psl.setString(1, scheduleId); psl.setString(2,
			 * "Approved FLS Without Slot Variance Cleared scheduler end");
			 * psl.setString(3, schedularSeqId); psl.setString(4, ip);
			 * psl.execute();
			 * 
			 * psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			 * psl.setString(1, scheduleId); psl.execute();
			 * 
			 * conn.close();
			 */
			//String msg ="Success";
			//schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			psl2=conn.prepareStatement(SchedulerQueryUtil.Update_ERROR_Log);
			psl2.setString(1, "Success");
			psl2.setString(2, scheduleId);
			psl2.setString(3, schedularSeqId);
			psl2.execute();
			
		} catch (Exception e) {
			e.printStackTrace();
			psl2=conn.prepareStatement(SchedulerQueryUtil.Update_ERROR_Log);
			psl2.setString(1, e.toString());
			psl2.setString(2, scheduleId);
			psl2.setString(3, schedularSeqId);
			psl2.execute();
			throw e;
		}
		psl2.close();
	}

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
    public static String base64encode(String text) {
        try {
            return enc.encode(text.getBytes(DEFAULT_ENCODING));
        } catch (UnsupportedEncodingException e) {
            return null;
        }
    }//base64encode

    public static String base64decode(String text) {
        try {
            return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
        } catch (IOException e) {
            return null;
        }
    }//base64decode


	public List<FlsSlotVarianceSlotBean> getViewSlotVarianceSummary() {
		ArrayList<FlsSlotVarianceSlotBean> alResult = new ArrayList<>();
		String viewQuery = "", oldLoadings = "", whereCond = " and (lo.approved_dt BETWEEN NOW() - INTERVAL '4 HOURS' AND NOW()) ";
		FlsSlotVarianceSlotBean objFlsSlotVarianceBean = null;
		int sNo = 1;
		try {
			
			jdbcTemplate.queryForList(FlsSlotVarianceQueryUtil.VERESK_VARIANCE_CHECK);
			System.out.println("Approved FLS With SlotVariance time ==============>" + CommonExcelUtils.getCurrentTimeStamp());

			viewQuery = "select distinct false as oldStatus,bl.bl_no,lo.loading_id,lo.VOYAGE_ID,lo.MLO,lo.POL,lo.POD,lo.slot_code,lo.FPOD,lo.PORT_SEQUENCE,lo.stack_type,lo.special,lo.subslot,concat(to_char(lo.approved_dt::date,'dd-mm-yyyy'),' ',lo.approved_dt::time(0)) as approved_date,em.emp_id, em.emp_name from "
					+ " loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID LEFT JOIN employee_master em on em.emp_id=lo.approved_by where lo.APPROVED_BY is not null and lo.no_of_teus > 0 and lo.BL_GENERATED !='C' " + whereCond + " and case when Lower(lo.remarks) LIKE '%bundle%' and ((select count(*) from slot_msg_dtl  where bill_no=bl.bl_no )=0) then true else Lower(lo.remarks) NOT LIKE '%bundle%' end and bl.bl_no is not null order by lo.slot_code,lo.POL,lo.POD,lo.MLO ";

			oldLoadings = " select distinct true as oldStatus,bl.bl_no,lo.loading_id,lo.VOYAGE_ID,lo.MLO,lo.POL,lo.POD,lo.slot_code,lo.FPOD,lo.PORT_SEQUENCE,lo.stack_type,lo.special,lo.subslot,concat(to_char(lo.approved_dt::date,'dd-mm-yyyy'),' ',lo.approved_dt::time(0)) as approved_date,em.emp_id, em.emp_name from loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID LEFT JOIN employee_master em on em.emp_id=lo.approved_by where case when Lower(lo.remarks) LIKE '%bundle%' and ((select count(*) from slot_msg_dtl  where bill_no=bl.bl_no )=0) then true else Lower(lo.remarks) NOT LIKE '%bundle%' end and bl.bl_no is not null and lo.APPROVED_BY is not null and lo.no_of_teus > 0 and lo.BL_GENERATED !='C' and lo.approved_dt>='2023-01-01'  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) and bl.bl_no  not in (select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Not to be Invoiced%' union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Dead Freight%' union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'JV Loading%' union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'T/S Loading%' union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Swap Loading%')  and lo.slot_code = 'BA1000' and lo.loading_id not in (select loading_id from loading_summary where special in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP') or billing_terms in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP')) ";

			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			
			List<Map<String, Object>> rowsToIterateOld = jdbcTemplate.queryForList(oldLoadings);
			rowsToIterate.addAll(rowsToIterateOld);
			
			System.out.println("Variance search Query = "+viewQuery+" - result = "+rowsToIterate.size());
			
			int resCount = 1;
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {

					objFlsSlotVarianceBean = new FlsSlotVarianceSlotBean();

					int lim5120 = 0, lim5140 = 0 ,lflexi20 = 0 , lflexi40 = 0, lri20 = 0, lri40 = 0, ld20 = 0, ld40 = 0, ldi20 = 0, ldi40 = 0, lmi20 = 0, lmi40 = 0, lr20 = 0, lr40 = 0, lo20 = 0, lo40 = 0, lm20 = 0, lm40 = 0, lt20 = 0, lt40 = 0, ltotal = 0;
					int sim5120 = 0, sim5140 = 0 ,sflexi20 = 0, sflexi40 = 0, sri20 = 0, sri40 = 0, sd20 = 0, sd40 = 0, sdi20 = 0, sdi40 = 0, smi20 = 0, smi40 = 0, sr20 = 0, sr40 = 0, so20 = 0, so40 = 0, sm20 = 0, sm40 = 0, st20 = 0, st40 = 0, stotal = 0;
					int vim5120 = 0, vim5140 = 0 ,vflexi20 = 0 , vflexi40 = 0, vri20 = 0, vri40 = 0, vd20 = 0, vd40 = 0, vdi20 = 0, vdi40 = 0, vmi20 = 0, vmi40 = 0, vr20 = 0, vr40 = 0, vo20 = 0, vo40 = 0, vm20 = 0, vm40 = 0, vt20 = 0, vt40 = 0, vtotal = 0;

					String loadingId = rows.get("loading_id").toString();
					
					String blNo = "";
					String employeeID = "";
					String employeeName = "";
					
					if (rows.get("bl_no") != null)
					blNo = rows.get("bl_no").toString();
					employeeID = rows.get("emp_id").toString();
					employeeName = rows.get("emp_name").toString();
					
					String approveddate= rows.get("approved_date").toString();					
					String flsVoyage = rows.get("VOYAGE_ID").toString();
					String flsCust = rows.get("MLO").toString();
					String flsPol = rows.get("POL").toString();
					boolean oldLoaidngCheck = (boolean) rows.get("oldStatus");
					String flsPolSeq = rows.get("PORT_SEQUENCE").toString().trim();
					String flsPod = rows.get("POD").toString();
					String flsFpod = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("FPOD")));
					String flsSlot = rows.get("slot_code").toString();
					String flsSubSlot = rows.get("subslot").toString();
					String flsStack = CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("stack_type")));
					
					
					String checkForMapping = "select count(LOADING_ID) from (select bl.BL_NO,lo.voyage_id,lo.LOADING_ID from loading_summary lo " +
							" LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where " +
							" lo.loading_id in( SELECT  d.loading_id FROM LOADING_SUMMARY d  Inner join " +
							" (WITH DATA AS(SELECT loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type  FROM LOADING_SUMMARY " +
							"  where  voyage_id='"+flsVoyage+"'  ),   T as   (SELECT distinct loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, " +
							"  case when stack_type is not null then STRING_AGG(stack_type, ',') else null end as stack_type FROM DATA  group by loading_id, pol, pod, POD_SEQ, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT,stack_type ) " +
							" select pol, pod,  fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type, count(*)   from T " +
							"  group by pol, pod, fpod, mlo, port_sequence,SLOT_CODE,SUBSLOT, stack_type   having count(*) >1) c on c.pol=d.pol and c.pod=d.pod and " +
							"  (c.FPOD=d.FPOD or ( c.FPOD is null and d.FPOD is null ))  and c.MLO=d.MLO and c.SLOT_CODE=d.SLOT_CODE  " +
							" and c.SUBSLOT =d.SUBSLOT  and c.PORT_SEQUENCE=d.PORT_SEQUENCE " +
							"  WHERE d.voyage_id ='"+flsVoyage+"' ) AND (Lower(remarks) NOT LIKE '%bundle%' or remarks::text is null or remarks::text='') " +
							" and lo.bl_generated != 'C' and lo.approved_by is not null AND lo.approved_dt is not null) temp where temp.LOADING_ID = ? " ; 
					
					
					int mapCount = jdbcTemplate.queryForInt(checkForMapping,new Object[]{loadingId});
					int blCount = jdbcTemplate.queryForInt(InvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
					
					List<Map<String, Object>> rows2=new ArrayList<>();
					
					if(!flsStack.isEmpty()){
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
						boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from slot_msg_dtl "
								+ " where null_or_empty(status)=false and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows2.get(0).get("sltmsgdtlid"))},Boolean.class);
						if(isInvoicedSlotMsg==false){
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
							
							lt20 = ld20 + ldi20 + lmi20 + lr20 + lo20 + lm20 + lri20 + lim5120 + lflexi20;
							lt40 = ld40 + ldi40 + lmi40 + lr40 + lo40 + lm40 + lri40 + lim5140 + lflexi40; 
							
							st20 = sd20 + sdi20 + smi20 + sr20 + so20 + sm20 + sri20 + sim5120 + sflexi20;
							st40 = sd40 + sdi40 + smi40 + sr40 + so40 + sm40 + sri40 + sim5140 + sflexi40;
							
							vt20 = (lt20 - st20);
							vt40 = (lt40 - st40);
									
							

							if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || vo20 != 0 || vo40 != 0 || vm20 != 0
									|| vm40 != 0 || vri20 != 0 || vri40 != 0
									|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || vt20 != 0 || vt40 != 0) {

								objFlsSlotVarianceBean.setsNo(sNo);
								sNo++;
								objFlsSlotVarianceBean.setOldLoading(oldLoaidngCheck);
								objFlsSlotVarianceBean.setPol(flsPol);
								objFlsSlotVarianceBean.setPod(flsPod);
								objFlsSlotVarianceBean.setPolSeq(flsPolSeq);
								objFlsSlotVarianceBean.setVoyage(flsVoyage);
								objFlsSlotVarianceBean.setEmpId(employeeID);
								objFlsSlotVarianceBean.setEmpName(employeeName);
								objFlsSlotVarianceBean.setApproved_date(approveddate);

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

								objFlsSlotVarianceBean.setLt20(lt20);
								objFlsSlotVarianceBean.setLt40(lt40);
								objFlsSlotVarianceBean.setLtotal(ltotal);

								objFlsSlotVarianceBean.setSt20(st20);
								objFlsSlotVarianceBean.setSt40(st40);
								objFlsSlotVarianceBean.setStotal(stotal);

								objFlsSlotVarianceBean.setVt20(vt20);
								objFlsSlotVarianceBean.setVt40(vt40);
								objFlsSlotVarianceBean.setVtotal(vtotal);
								objFlsSlotVarianceBean.setLoadingId(loadingId);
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
			}
			System.out.println("Approved FLS With SlotVariance time ==============>" + CommonExcelUtils.getCurrentTimeStamp());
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
    
}
