package com.feedertech.schedule.thcaccountposting;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.Schedulers.SchedularSummary;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;

@Component("Tblpostingschedular")
public class TBLCostPosting {
	    
	public static String scheduleId;

	@Value("${scheduler.tbl.posting}")
	public void setScheduleId(String val) {
		TBLCostPosting.scheduleId = val;
	}
	
	@Autowired
	SchedularSummary schedularSummary;
	
    private static TBLCostPosting objTBLCostPosting = new TBLCostPosting();
	 Connection connection=null;
	 public String generateJournalNumber(String sCompanyCode) {

	  		String sCurrentYear = String.valueOf(Calendar.getInstance().get(
	  				Calendar.YEAR));
	  		sCurrentYear = sCurrentYear.substring(2);
	  		String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
	  		String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end  JOURNAL_NO  from  ( "
	  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,8,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


	  		String AUTO_GEN_PG_JOURNAL_NO ="SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),6,?)|| "
	  				+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
	  				+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";

	  		String sLocnName = "";
	  		String journalNo = "";
	  		try {
	  			System.out.println(sCompanyCode);
	  			PreparedStatement ps = connection
	  					.prepareStatement(GET_LOCATION_WITH_COMPANY_ID);
	  			ps.setString(1, sCompanyCode);
	  			ResultSet rs = ps.executeQuery();
	  			while (rs.next()) {
	  				sLocnName = rs.getString("LOCATION");
	  			}
	  			sLocnName = sLocnName.substring(0, 2);

	  			String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";

	  			if("C0028".equalsIgnoreCase(sCompanyCode)){
	  				sJVYearWithLike = "SJVT" + sCurrentYear + "%";
					sJVYear = "SJVT" + sCurrentYear;
	  			}else{
	  				sJVYearWithLike = "MJVT" + sCurrentYear + "%";
					sJVYear = "MJVT" + sCurrentYear;
	  			}
	  									 
	  				PreparedStatement ps1 = connection
	  						.prepareStatement(AUTO_GEN_PG_JOURNAL_NO);
	  				 ps1.setString(1,sJVYear);
	  				 ps1.setString(2,sJVYear);
	  				 ps1.setString(3,sJVYearWithLike);
	  				ResultSet rs1 = ps1.executeQuery();
	  				System.out.println(ps1.toString());
	  				while (rs1.next()) {
	  					journalNo = rs1.getString("JOURNAL_NO");
	  				}

	  			 

	  		} catch (Exception e) {
	  			e.printStackTrace();
	  		}
	  		return journalNo;

				 }
	 
	 public String getRefernceNo(String sCompanyCode, String journalNumber)   {
		   String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	   sCurrentYear = sCurrentYear.substring(2);
	  String refno = "";
	  String GET_OWNERS_COMPANY = "select company_code from owners_company";

		String GET_REF_NO_FEEDER = "select replace( 'MJVT'||" + sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT%" + sCurrentYear+"'";


		String GET_REF_NO_OWNERS ="select replace( 'OJVT'||" + sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT%" + sCurrentYear+"'";

	  try{
		  List<String> lOwnersCompany = new ArrayList<>();
	  PreparedStatement ps1=connection.prepareStatement(GET_OWNERS_COMPANY);

		ResultSet rs1=ps1.executeQuery();
		while(rs1.next()){
			  lOwnersCompany.add(rs1.getString("COMPANY_CODE"));
		}



	  if ("C0001".equalsIgnoreCase(sCompanyCode)) {

		  PreparedStatement ps=connection.prepareStatement(GET_REF_NO_FEEDER);

			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				refno =rs.getString("ref");
				}
	   System.out.println("GET_REF_NO_FEEDER"+ps.toString());
	  } else if (lOwnersCompany.contains(sCompanyCode)) {
		  PreparedStatement ps=connection.prepareStatement(GET_REF_NO_OWNERS);

			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				refno =rs.getString("ref");
			}
			System.out.println("GET_REF_NO_OWNERS"+ps.toString());
	  } else {
	   refno = journalNumber;
	  }
	  }catch(Exception e){
		  e.printStackTrace();
	  }
	  return refno;
	 }
	 private Connection getConnection()   {
		    String db = ConfigurationProps.DBConnection;
		    String user = ConfigurationProps.DBuserName;
		    String password = ConfigurationProps.DBpassword;
			 Connection conn=null;
			try {

				 conn = DriverManager.getConnection(db,user,password);
				 // conn = DriverManager.getConnection("jdbc:postgresql://213.42.28.68:5432/gfs_new", "postgres","Paragon@02");

			} catch (Exception e) {
				e.printStackTrace();
			}
			return conn;
		}
		public static void main(String [] a){
			try {

			 

				objTBLCostPosting.tblPosting();
				
				System.out.println("TBL posting started");
				

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	 public void tblPosting(){
			String schedularSeqId = null;
		
			try{
				DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
				StringBuffer sb = new StringBuffer();
				sb.append("<html><body>");
				sb.append("<div>Hi,</div><br>");
				sb.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">TBL Posting Scheduler Started.</div></body></html>");
				Email email = new Email();

				String toAdd = "support@paragondynamics.in, marsafeeders@gmail.com";
				String[] to = toAdd.split(",");

				String from = " appsupport@marsaocean.com";
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);

				email.setSubject("TBL COSTING SCHEDULER CONFIRMATION MAIL");
				email.setBodyHtml(sb.toString());

				if (!"".equals(from) && !"".equals(toAdd)) {
					try {
						MailUtility.sendMail(email, "");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				Date sdate = new Date();
				String currentdate=dateFormat.format(sdate);
				System.out.println(dateFormat.format(sdate));
				connection=	objTBLCostPosting.getConnection();
				PreparedStatement ps3=connection.prepareStatement(
						"delete from journalvoucher_hdr where  journal_no like '%JVT%'  and  journal_no not in (select journal_no from journalvoucher_dtl where  journal_no like '%JVT%'  )");				 
				ps3.executeUpdate();
				ps3.close();
				ps3=connection.prepareStatement("delete from journalvoucher_dtl where  journal_no like '%JVT%'  and  journal_no not in (select journal_no from journalvoucher_hdr where  journal_no like '%JVT%'  )");				 
				ps3.executeUpdate();
				ps3.close();
				
//				System.out.println("Start---");
				Schedulebackuptables sche=new Schedulebackuptables();
				sche.dropquery();
				sche.insertquery();
				TransJvPostingCYFO cyfo=new TransJvPostingCYFO();
				cyfo.getInvoiceRemainingDetails();
				 
				
				/*String schedularSeqId = null;
				ResultSet rsSeq=null;
				PreparedStatement pslSeq=connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq= pslSeq.executeQuery();
				while(rsSeq.next()){
					schedularSeqId = rsSeq.getString("scheduler_id");
				}*/
				
				 String ip ;
				 try(final DatagramSocket socket = new DatagramSocket()){
					  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
					  ip = socket.getLocalAddress().getHostAddress();
					}
				
				ResultSet rsSeqmanual = null;

				PreparedStatement pslSeqmanual = connection.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
				pslSeqmanual.setString(1, scheduleId);
				rsSeqmanual = pslSeqmanual.executeQuery();
				while (rsSeqmanual.next()) {
					schedularSeqId = rsSeqmanual.getString("scheduler_id");
					if (CommonUtil.returnEmptyForNull(schedularSeqId).contains("SC")) {
						schedularSeqId = null;
					}
				}
				ResultSet rsSeq = null;
				if (schedularSeqId == null) {

					PreparedStatement pslSeq = connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
					rsSeq = pslSeq.executeQuery();
					while (rsSeq.next()) {
						schedularSeqId = rsSeq.getString("scheduler_id");
					}
				}
				
				ResultSet rs=null;
				PreparedStatement psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "TBL Posting scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
//				System.out.println("PreparedStatement gps3 start & line no:272" + dateTimeFormat.format(new Date()));

					PreparedStatement gps3=connection.prepareStatement("with jv as (select journal_no from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%JVTS%' group by journal_no having sum(journal_credit) > 0)," + 
							"b as (" + 
							" select distinct invoice_no from trans_posting_with_thcphc_old_bk where     (invoice_no,voyage_id,curpol,curpod,account_head,round(debit::numeric,2),round(credit::numeric,2),si_company_code) not in (  select  substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1),journal_voyage,port,pod,  JOURNAL_ACCOUNT_HEAD,JOURNAL_DEBITusd,JOURNAL_CREDITusd,COMPANY  from JOURNALVOUCHER_DTL WHERE journal_account_head not in ('20080008','20080001','20080028') and journal_no like '%JVT%' and journal_no not like '%JVTS%' and substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1) in (select invoice_no from trans_posting_with_thcphc_old_bk)) and invoice_dt >= '2020-01-01'  )," + 
							" c as (" + 
							" select distinct invoice_no from jv_ts_port_cost_bk where   (invoice_no,voyage_id) not in   (select * from ( select distinct  substring(journal_narration,35, position('-' in substring(journal_narration,35,length(journal_narration)))-1) invoice_no,journal_voyage from journalvoucher_dtl where journal_no in (select journal_no from jv) and journal_no like '%JVTS%' and substring(journal_narration,35, position('-' in substring(journal_narration,35,length(journal_narration)))-1) like '%LO%' ) a order by invoice_no)   and loading_no not in (select loading_no from jvts_invoiced_loadings)  and invoice_no like '%LO%' and invoice_dt::date>=to_date('01/04/2024','dd/mm/YYYY') )," + 
							" d as (select * from b union select * from c)select * from d order by invoice_no "	
/*+ " union "
+ " select distinct invoice_no from jv_ts_port_cost_bk where   (invoice_no,voyage_id) not in (select * from ( select distinct  substring(journal_narration,35, 10) invoice_no,journal_voyage from journalvoucher_dtl where journal_no like '%MJVTS%' and substring(journal_narration,35, 10) like 'MIN%') a order by invoice_no ) "
+ " and invoice_no like 'MIN%' and invoice_dt>=to_date('01/01/2020','dd/mm/YYYY') "*/
/*+ " union "
+ " select distinct invoice_no from jv_ts_port_cost_bk where   (invoice_no,voyage_id)     in "
+ "(select * from (select distinct  substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1) invoice_no,journal_voyage from journalvoucher_dtl where journal_no like '%JVT%' and journal_no not like '%JVTS%' ) a order by invoice_no)"
+ " and systemnarration not in  (select   journal_narration from  journalvoucher_dtl where journal_no like '%JVTS%' order by invoice_no)"
+ " and invoice_dt <=current_date and invoice_dt>=to_date('01/07/2017','dd/mm/YYYY')"*/);//" in (select loading_id from loading_summary where approved_dt >= to_date('01/7/2016','dd/mm/yyyy') and approved_dt <= to_date('23/7/2016','dd/mm/yyyy') and flag::int>=2)");
//AND  EXTRACT(YEAR FROM invoice_dt)  >=EXTRACT(YEAR FROM current_date)
					ResultSet drs3=gps3.executeQuery();
					while(drs3.next()){
						String rinvoice_no=drs3.getString("invoice_no");
						
//				System.out.println("PreparedStatement ps Start & line no:299" + dateTimeFormat.format(new Date()));
 
				PreparedStatement ps=connection.prepareStatement("select distinct invoice_no,si_company_code,to_char(invoice_dt,'dd/mm/YYYY') invoice_dt ,loading_no,voyage_id,(select voyage_id from loading_summary where loading_id=loading_no limit 1) svoyage_id,flag,(select company_wise from voyage where voyage_id in (select voyage_id from loading_summary where loading_id=loading_no limit 1) limit 1) vcompany from trans_posting_with_thcphc_old_bk where invoice_no=? "
											+ "  and invoice_no not in ( select distinct invoice_no from trans_posting_with_thcphc_old_bk group by flag, invoice_no having abs( sum(coalesce(credit::numeric,0)) -  sum(coalesce(debit::numeric,0)) ) > 1 )"
											+ " and invoice_no not in ( select distinct invoice_no from trans_posting_with_thcphc_old_bk   group by flag, invoice_no having   sum(coalesce(credit::numeric,0))=0 or sum(coalesce(debit::numeric,0))=0 )  " 
						 					+ " union " + 
						 					"select distinct invoice_no,si_company_code,to_char(invoice_dt,'dd/mm/YYYY') invoice_dt ,loading_no,voyage_id,(select voyage_id from loading_summary where loading_id=loading_no limit 1) svoyage_id,1::text as flag,(select company_wise from voyage where voyage_id in (select voyage_id from loading_summary where loading_id=loading_no limit 1) limit 1) vcompany from jv_ts_port_cost_Bk where invoice_no like '%LO%' and invoice_no=? and invoice_dt::date>=to_date('01/04/2024','dd/mm/YYYY') "
						 					+ "  and invoice_no not in  ( select distinct invoice_no from jv_ts_port_cost_bk group by invoice_no  having abs( sum(coalesce(credit::numeric,0)) -  sum(coalesce(debit::numeric,0)) ) > 1) order by flag ") ;// and  invoice_no not in  (select substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1)    from journalvoucher_dtl  where journal_no like '%JVT%'  and substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1) =?) ");
				ps.setString(1,rinvoice_no);
				ps.setString(2,rinvoice_no);
				rs=ps.executeQuery();
				String invoiceflag = "";
				String jvno= "";
				while(rs.next()){
					if (!rs.getString("flag").equalsIgnoreCase(invoiceflag)) {
						
						jvno = generateJournalNumber(rs.getString("si_company_code"));
					}
					
					invoiceflag =rs.getString("flag");
					
					//String jvno=generateJournalNumber(rs.getString("si_company_code"));
					String ref=getRefernceNo(rs.getString("si_company_code"),jvno);
					System.out.println(jvno);					 
					String si_company_code=rs.getString("si_company_code");
					String loading_no=rs.getString("loading_no");
					String voyage_id=rs.getString("voyage_id");
					String invoice_dt=rs.getString("invoice_dt");
					String svoyage_id=rs.getString("svoyage_id");
					String vcompany=rs.getString("vcompany");
					
					String revinvoice_dt=invoice_dt;
					
					if(!rinvoice_no.contains("LO")){
						
//					System.out.println("PreparedStatement query Start & line no:334"+ dateTimeFormat.format(new Date()));
						
					String query="select count(*) countdata from JOURNALVOUCHER_dtl where journal_no like '%JVT%'  "
							+ " and journal_no not like '%JVTS%' "
							+ "  and journal_narration like 'T/S Transfer ENTRY%"+rinvoice_no+"%-%-"+rs.getString("flag")+"%' and journal_voyage=? and journal_no in (select journal_no from JOURNALVOUCHER_hdr where actual_posting_dt is not null)";
					
					if(rs.getString("flag").equals("1")){
						query="select count(*) countdata from JOURNALVOUCHER_dtl where journal_no like '%JVT%'  "
								+ " and journal_no not like '%JVTS%' "
								+ "  and journal_narration like 'T/S Transfer ENTRY%"+rinvoice_no+"%-%-"+rs.getString("flag")+"' and journal_voyage=? and journal_no in (select journal_no from JOURNALVOUCHER_hdr where actual_posting_dt is not null)";
			
					}
					PreparedStatement dps3=connection.prepareStatement(query);
					int countdata=0;
				 
					dps3.setString(1, voyage_id);
					//dps3.setString(2, invoice_dt); 		
				    ResultSet rps3=dps3.executeQuery();
					while(rps3.next()){
					 
						
						countdata=rps3.getInt("countdata");	
						
					}
					dps3.close();
					rps3.close();
					
				/*	int closedcount=0;
					  dps3=connection.prepareStatement("select count(*) closedcount from closing_account where (fromdate,todate) overlaps (to_date(?,'dd/mm/yyyy')-interval '1' day,to_date(?,'dd/mm/yyyy')+interval '1' day) and status='Closed' and company_code='C0001'");
					  dps3.setString(1, invoice_dt);
					  dps3.setString(2, invoice_dt);
					  rps3=dps3.executeQuery();
						while(rps3.next()){ 
							closedcount=rps3.getInt("closedcount"); 
						}
						dps3.close();
						rps3.close();*/
						
					if(countdata==0){ 
						String sql="select count(*) countdata from JOURNALVOUCHER_dtl where journal_no like '%JVT%'  "
								+ " and journal_no not like '%JVTS%' "
								+ "  and journal_narration like 'T/S Transfer ENTRY%"+rinvoice_no+"%-%-"+rs.getString("flag")+"%' and journal_voyage=? and journal_no in (select journal_no from JOURNALVOUCHER_hdr where  actual_posting_dt is not null)";
						
						 if(rs.getString("flag").equals("1")){
								query="select count(*) countdata from JOURNALVOUCHER_dtl where journal_no like '%JVT%'  "
										+ " and journal_no not like '%JVTS%' "
										+ "  and journal_narration like 'T/S Transfer ENTRY%"+rinvoice_no+"%-%-"+rs.getString("flag")+"' and journal_voyage=? and journal_no in (select journal_no from JOURNALVOUCHER_hdr where actual_posting_dt is not null)";
								
							}
						  dps3=connection.prepareStatement(sql);
						 
					 
						dps3.setString(1, voyage_id);
						//dps3.setString(2, invoice_dt); 		
					    rps3=dps3.executeQuery();
						while(rps3.next()){ 
							countdata=rps3.getInt("countdata"); 
						}
						dps3.close();
						rps3.close();
					 
					}
//					System.out.println("PreparedStatement query End & line no:391"+ dateTimeFormat.format(new Date())); 
					
						revinvoice_dt=currentdate;
						
//						System.out.println("jv No"+ jvno + "loading"+loading_no);
					 
					if(countdata==0){
						
						System.out.println("jv No  "+ jvno + "loading  "+loading_no);
						
//						System.out.println("PreparedStatement ps1 Start & line no:405"+ dateTimeFormat.format(new Date()));

						PreparedStatement ps1=connection.prepareStatement(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
								  " JOURNAL_CREATED_BY, "+
								  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no,actual_posting_dt) "+
								  " select ?,now() ,systemnarration,'M001',now(),si_company_code,?,invoice_dt from trans_posting_with_thcphc_old_Bk  where loading_no=? and si_company_code=? limit 1   "
								  );
						ps1.setString(1, jvno);
						//ps1.setString(2, revinvoice_dt);
						ps1.setString(2, ref);
						ps1.setString(3, loading_no);
						ps1.setString(4, si_company_code);
	
	
						ps1.executeUpdate();
						ps1.close();
						
//						System.out.println("PreparedStatement ps1 End & line no:417"+ dateTimeFormat.format(new Date()));
						
//						System.out.println("PreparedStatement ps2 Start & line no:423"+ dateTimeFormat.format(new Date()));
	
						PreparedStatement ps2=connection.prepareStatement("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
								+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
								+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE, "
								+ "		 COMPANY,ref_no,port,pod) "
								+ "     SELECT ?,account_head,currency,EXCHANGE_RATE,cast( DEBIT as double precision)*EXCHANGE_RATE,cast( CREDIT as double precision)*EXCHANGE_RATE,systemnarration, "
								+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
								+ "     cast( DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by loading_no asc) as rownum,customer,si_company_code,?,curpol,curpod from trans_posting_with_thcphc_old_Bk where loading_no=? "
								//+ "and si_company_code=?"
								  );
						ps2.setString(1, jvno);
						ps2.setString(2, ref);
						ps2.setString(3, loading_no);
						//ps2.setString(4, si_company_code);
						ps2.executeUpdate();
	
						ps2.close();
						
//						System.out.println("PreparedStatement ps2 End & line no:438"+ dateTimeFormat.format(new Date()));
						
						PreparedStatement intercompanyJV=connection.prepareStatement("select * from ins_inter_company_entries_for_jv(?)");
						intercompanyJV.setString(1, jvno);
						intercompanyJV.execute();
						intercompanyJV.close();
					}
					
				}
					
					
					 String costjvno=generateCostJournalNumber(rs.getString("vcompany"));
					String  sref=getCostRefernceNo(rs.getString("vcompany"),jvno);
					ResultSet rs1=null, rs11=null,rs31 =null,rs32 =null;
					int countcostdata=0, countcostdata1 =0;
					
//					System.out.println("PreparedStatement ps32 Start & line no:459"+ dateTimeFormat.format(new Date()));
					
					if(rinvoice_no.contains("LO")){
						PreparedStatement ps32=connection.prepareStatement("select  count(*) countdata from JOURNALVOUCHER_dtl"
								+ " where journal_narration like 'System T/S THC cost posting for  -"+rinvoice_no+"-%' "
										+ " and journal_voyage=? and journal_no in (select journal_no from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%MJVTS%' group by journal_no having sum(journal_credit) > 0) ");//created_date >=to_date('02/2017','mm/YYYY')
						ps32.setString(1, voyage_id);
						//ps32.setString(2, invoice_dt);
	 					rs1=ps32.executeQuery();
						
						while(rs1.next()){ 
							countcostdata=rs1.getInt("countdata");
	
						}
						ps32.close();
						rs1.close();
//						System.out.println("PreparedStatement ps32 End & line no:471"+ dateTimeFormat.format(new Date()));
						
//						System.out.println("PreparedStatement ps33 Start & line no:476"+ dateTimeFormat.format(new Date()));
					
						PreparedStatement ps33=connection.prepareStatement("select  count(*) countdata from JOURNALVOUCHER_dtl"
								+ " where journal_narration like 'System T/S THC cost posting for-"+rinvoice_no+"-%' "
										+ " and journal_voyage=? and journal_no in (select journal_no from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%MJVTS%' group by journal_no having sum(journal_credit) > 0) ");//created_date >=to_date('02/2017','mm/YYYY')
						ps33.setString(1, voyage_id);
						//ps33.setString(2, invoice_dt);
						rs11=ps33.executeQuery();					 
						while(rs11.next()){ 
							countcostdata1=rs11.getInt("countdata");

						}
						ps33.close();
						rs11.close();
						
//						System.out.println("PreparedStatement ps33 End & line no:487"+ dateTimeFormat.format(new Date()));
					}
						 
					if(!rinvoice_no.contains("LO")){
						
//						System.out.println("PreparedStatement ps332 Start & line no:496"+ dateTimeFormat.format(new Date()));
							
						PreparedStatement ps332=connection.prepareStatement("select  count(*) countdata from JOURNALVOUCHER_dtl"
								+ " where journal_narration like 'System T/S THC cost posting for%-"+rinvoice_no+"-%' "
										+ " and journal_voyage=?   and journal_no in (select journal_no from JOURNALVOUCHER_hdr where journal_voyage not in (select journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for -'||journal_voyage)) ");//created_date >=to_date('02/2017','mm/YYYY')
						ps332.setString(1, svoyage_id);
						//ps332.setString(2, invoice_dt);
	 					rs31=ps332.executeQuery();
						
						while(rs31.next()){ 
							countcostdata+=rs31.getInt("countdata");
	
						}
						ps332.close();
						rs31.close();
						
//						System.out.println("PreparedStatement ps332 End & line no:508"+ dateTimeFormat.format(new Date()));
						
//						System.out.println("PreparedStatement ps333 Start & line no:514"+ dateTimeFormat.format(new Date()));

                        PreparedStatement ps333=connection.prepareStatement("select  count(*) countdata from JOURNALVOUCHER_dtl"
								+ " where journal_narration like 'System T/S THC cost posting for  -"+loading_no+"-%' "
								+ " and journal_voyage=? and journal_no in (select journal_no from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%MJVTS%' group by journal_no having sum(journal_credit) > 0)");
							ps333.setString(1, svoyage_id);
							//ps333.setString(2, invoice_dt);
							rs32=ps333.executeQuery();					 
							while(rs32.next()){ 
								countcostdata1+=rs32.getInt("countdata");
	
							}
							ps333.close();
							rs32.close();
						 
					}
					
//					System.out.println("PreparedStatement ps333 End & line no:525"+ dateTimeFormat.format(new Date()));
					
					if(countcostdata==0 && countcostdata1 == 0){
						
					System.out.println("jv No  "+ jvno + "loading  "+loading_no);
						
//					System.out.println("PreparedStatement ps4 Start & line no:535"+ dateTimeFormat.format(new Date()));
					
					PreparedStatement ps4=connection.prepareStatement(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
							  " JOURNAL_CREATED_BY, "+
							  " JOURNAL_CREATED_DT, JOURNAL_MODIFIED_DT, JOURNAL_COMPANY_CODE,ref_no,actual_posting_dt) "+

				"select ?,now(),systemnarration1,'M001',now(),now(),'"+rs.getString("si_company_code")+"', ?,invoice_dt from (select loading_no,invoice_dt,systemnarration,systemnarration1,sum(lcost.debit), sum(lcost.credit),"+
				"		lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
				"	    lcost.account_head, lcost.sub_group_code, "+
				"	    lcost.exchange_rate, lcost.currency from  jv_ts_port_cost_Bk lcost where loading_no =  "+
				"  		?  and null_or_empty(systemnarration1) = false and ( systemnarration not in (select distinct journal_narration from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%JVTS%' "+
				" 		and substring(journal_narration,35, 8) like '%LO%' group by journal_narration having sum(journal_credit) > 0 ) OR systemnarration1 not in (select distinct journal_narration from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%JVTS%' "+
				"		and substring(journal_narration,35, 8) like '%LO%' group by journal_narration having sum(journal_credit) > 0) ) group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
				"	    lcost.account_head, lcost.sub_group_code, "+
				"	    lcost.exchange_rate, lcost.currency,systemnarration,systemnarration1, invoice_dt,loading_no) a where loading_no =? limit 1 "

							  );
					ps4.setString(1, costjvno);
				//	ps4.setString(2, revinvoice_dt);
					ps4.setString(2, sref);
					 	ps4.setString(3, loading_no);
					 	ps4.setString(4, loading_no);
					 	ps4.executeUpdate();
					 	ps4.close();
					 	
//					System.out.println("PreparedStatement ps4 End & line no:555"+ dateTimeFormat.format(new Date()));
					 	
//					System.out.println("PreparedStatement ps5 Start & line no:561"+ dateTimeFormat.format(new Date()));
					
					 	PreparedStatement ps5=connection.prepareStatement("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
								+ "			JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
								+ "			JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
								+ "		 	COMPANY,ref_no,port,port_sequence) "
								+ "     	SELECT ?,account_head,'USD',1,cast( DEBIT as double precision)*1,cast( CREDIT as double precision)*1,systemnarration1, "
								+ "     	voyage_id,vessel_id,sector_id,sub_group_code, "
								+ "     	cast(DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by voyage_id asc) as rownum,si_company_code,?,port1,portseq from "
								+ ""
								+ "  (select loading_no,sum(lcost.debit) debit, sum(lcost.credit) credit, "+
				" lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id, "+
				" lcost.account_head, lcost.sub_group_code,lcost.systemnarration,lcost.systemnarration1,port1,portseq "+
				" from  jv_ts_port_cost_Bk as lcost where loading_no =? and (systemnarration not in (select distinct journal_narration from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%JVTS%'"+
				" and substring(journal_narration,35, 8) like '%LO%' group by journal_narration having sum(journal_credit) > 0 ) or systemnarration1 not in (select distinct journal_narration from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%JVTS%' "+ 
				" and substring(journal_narration,35, 8) like '%LO%' group by journal_narration having sum(journal_credit) > 0 ) ) and null_or_empty(systemnarration1) = false "+
				" group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
				"lcost.account_head, lcost.sub_group_code,systemnarration,systemnarration1,loading_no,port1,portseq "+
				" ) jv_ts_port_cost "

							  );
					 	ps5.setString(1, costjvno);
					 	ps5.setString(2, sref);
					 	ps5.setString(3, loading_no);
					 	ps5.executeUpdate();
					 	ps5.close();
					 	
//					 	System.out.println("PreparedStatement ps5 End & line no:584"+ dateTimeFormat.format(new Date()));
					 	
			   // TS THC estimate breakup capture
					 	
//					 	System.out.println("PreparedStatement ps6 Start & line no:592"+ dateTimeFormat.format(new Date()));
					 	
						PreparedStatement ps6=connection.prepareStatement("INSERT INTO ts_thc_tariff_charge_amount( "
								+ "            loading_no,voyage, port, port_sequence, customer, system_narration, "
								+ "            bc_amount, tc_amount, created_by,created_date) "
								+ " "
								+ "select loading_no,voyage_id,port1,portseq ,customer,systemnarration1,credit,0 as debit,'M001'::text,now() "
								+ "from  jv_ts_port_cost_bk as lcost "
								+ " where loading_no =? and account_head ='20050017' and ( systemnarration not in (select distinct journal_narration "
								+ "from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%JVTS%'and substring(journal_narration,35, 8) like '%LO%' "
								+ "group by journal_narration having sum(journal_credit) > 0 ) OR systemnarration1 not in (select distinct journal_narration " 
								+ "from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%JVTS%'and substring(journal_narration,35, 8) like '%LO%' " 
								+ "group by journal_narration having sum(journal_credit) > 0 ) ) and null_or_empty(systemnarration1) = false");
				
						ps6.setString(1, loading_no);
						ps6.executeUpdate();
						ps6.close();
					 	
			   // End TS THC estimate breakup capture	 	
//						System.out.println("PreparedStatement ps6 End & line no:604"+ dateTimeFormat.format(new Date()));
						
					}
					 
				}
				ps.close();
//				System.out.println("PreparedStatement ps Ended & line no:612"+ dateTimeFormat.format(new Date()));
				}
//				System.out.println("PreparedStatement gps3 Ended & line no:612"+ dateTimeFormat.format(new Date()));
					 ps3=connection.prepareStatement(
							"delete from journalvoucher_hdr where  journal_no like '%JVT%'  and  journal_no not in (select journal_no from journalvoucher_dtl where  journal_no like '%JVT%'  )");				 
					ps3.executeUpdate();
					ps3.close();
					ps3=connection.prepareStatement("delete from journalvoucher_dtl where  journal_no like '%JVT%'  and  journal_no not in (select journal_no from journalvoucher_hdr where  journal_no like '%JVT%'  )");				 
					ps3.executeUpdate();
					ps3.close();

					psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
					psl.setString(1, scheduleId);
					psl.setString(2, "TBL Posting scheduler end");
					psl.setString(3, schedularSeqId);
					psl.setString(4, ip);
					psl.execute();
					
					psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
					psl.setString(1, scheduleId);
					psl.execute();
					connection.close();
					String msg ="Success";
					schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
				
				TransCost objTransCost=new TransCost();
				String date = null;

				objTransCost.createExceltomail(date);
			 	objTransCost.createReferencetomail(date);
			 	objTransCost.createTransFreightTrasdermail(date);

				StringBuffer sb1 = new StringBuffer();
				sb1.append("<html><body>");
				sb1.append("<div>Hi,</div><br>");
				sb1.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">TBL Posting Scheduler End Successfully.</div></body></html>");
				Email email1 = new Email();

				String toAdd1 = "support@paragondynamics.in, marsafeeders@gmail.com";
				String[] to1 = toAdd1.split(",");

				String from1 = "appsupport@marsaocean.com";
				email1.setFromEmailAddress(from1);
				email1.setToEmailAddress(to1);

				email1.setSubject("TBL COSTING SCHEDULER CONFIRMATION MAIL");
				email1.setBodyHtml(sb1.toString());

				if (!"".equals(from1) && !"".equals(toAdd1)) {
					try {
						MailUtility.sendMail(email1, "");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
			}catch(Exception e){
				System.out.println("ERROR");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
				TransModuleMailFormat.sendErrorMail(e.getMessage());
				
			}finally{
				try {
					connection.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			System.out.println("COMPLETED");
		}
	 
	 public String generateCostJournalNumber(String sCompanyCode) {

	    	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	    				   sCurrentYear = sCurrentYear.substring(2);
	    				  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
	    				String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end JOURNAL_NO  from  ( "
						  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,9,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


						  		String AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),7,?)|| "
						  				+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
						  				+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";
	    				  String sLocnName="";
	    				  String journalNo = "";
	    				  try{
	    					  System.out.println(sCompanyCode);
	    					PreparedStatement ps=connection.prepareStatement(GET_LOCATION_WITH_COMPANY_ID);
	    					ps.setString(1,sCompanyCode);
	    					ResultSet rs=ps.executeQuery();
	    					while(rs.next()){
	    						 sLocnName = rs.getString("LOCATION");
	    					}
	    					  sLocnName = sLocnName.substring(0, 2);



	    				  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";


	    				  if("C0028".equalsIgnoreCase(sCompanyCode)){
	    					  	sJVYearWithLike = "SJVTS" + sCurrentYear + "%";
		    					sJVYear = "SJVTS" + sCurrentYear;
	    		  			}else{
	    		  				sJVYearWithLike = "MJVTS" + sCurrentYear + "%";
		    					sJVYear = "MJVTS" + sCurrentYear;
	    		  			}
	    				 
	    										 
	    	  				PreparedStatement ps1 = connection
	    	  						.prepareStatement(AUTO_GEN_PG_JOURNAL_NO);
	    	  				 ps1.setString(1,sJVYear);
	    	  				 ps1.setString(2,sJVYear);
	    	  				 ps1.setString(3,sJVYearWithLike);
	    					ResultSet rs1=ps1.executeQuery();
	    					System.out.println(ps1.toString());
	    					while(rs1.next()){
	    						journalNo = rs1.getString("JOURNAL_NO");
	    					}


	    				   

	    				  } catch (Exception e) {
	    					  e.printStackTrace();
	    				  }
	    				  return journalNo;
	    				 }
	    				 public String getCostRefernceNo(String sCompanyCode, String journalNumber)   {

	    					 String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	    				   sCurrentYear = sCurrentYear.substring(2);
	    				  String refno = "";
	    				  String GET_OWNERS_COMPANY = "select company_code from owners_company";

	    					String GET_REF_NO_FEEDER = "select replace( 'MJVTS'||"+sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT"+sCurrentYear+"%'";


	    					String GET_REF_NO_OWNERS ="select replace( 'OJVTS'||"+sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT"+sCurrentYear+"%'";

	    				  try{
	    					  List<String> lOwnersCompany = new ArrayList<>();
	    				  PreparedStatement ps1=connection.prepareStatement(GET_OWNERS_COMPANY);

	    					ResultSet rs1=ps1.executeQuery();
	    					while(rs1.next()){
	    						  lOwnersCompany.add(rs1.getString("COMPANY_CODE"));
	    					}



	    				  if ("C0001".equalsIgnoreCase(sCompanyCode)) {

	    					  PreparedStatement ps=connection.prepareStatement(GET_REF_NO_FEEDER);

	    						ResultSet rs=ps.executeQuery();
	    						while(rs.next()){
	    							refno =rs.getString("ref");
	    							}

	    				  } else if (lOwnersCompany.contains(sCompanyCode)) {
	    					  PreparedStatement ps=connection.prepareStatement(GET_REF_NO_OWNERS);

	    						ResultSet rs=ps.executeQuery();
	    						while(rs.next()){
	    							refno =rs.getString("ref");
	    						}
	    				  } else {
	    				   refno = journalNumber;
	    				  }
	    				  }catch(Exception e){
	    					  e.printStackTrace();
	    				  }
	    				  return refno;
	    				 }
}
