package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;


@Component("LoadingApprovedWithoutQuotation")
public class LoadingApprovedWithoutQuotation extends MailUtility {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.LoadingApproved.WithoutQuotation}")
	public void setScheduleId(String val) {
		LoadingApprovedWithoutQuotation.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("LoadingApprovedWithoutQuotation ####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
			
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);
			
			/*String schedularSeqId = null;
			ResultSet rsSeq=null;
			PreparedStatement pslSeq=conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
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

			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Loading Approved Without Quotation scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			ResultSet rs = null;
			PreparedStatement pst = null;
			Statement stq = null;
			Statement stq1 = null;

			String query = "delete from temp_fls_quot_mail";
			stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			String query1 = "set datestyle to DMY";
						stq1 = conn.createStatement();
						stq1.executeUpdate(query1);
						stq1.close();

//						String flsquery =
//										" with ls as( "+
//												" select DISTINCT  bl_no,loading_id, vessel, voyage, service, pol, pod, fpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,mlo_code,Checkfpod,subSlot,shipment,no_of_teus    "+
//												"  from         "+
//												"  ( select  bl_no,l.loading_id, v.vessel_name as vessel,l.voyage_id voyage,l.pol,l.pod,l.fpod,      "+
//												"   mlo_short_name, l.mlo, TO_CHAR(l.sailing_dt,'DD/MM/YYYY') sailing_dt ,  sector_name AS service, emp_name,        "+
//												"   date_part('epoch',now() - l.approved_dt) / 60 / 60 / 24 AS days,  date_part('epoch',now() - l.approved_dt) / 60 / 60 AS hrs,   "+
//												"  ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,         "+
//												"  (case when l.FPOD <> l.pod then 'YES' else 'NO' end) as TS ,mlo_code,        "+
//												"  (case when l.FPOD <> l.pod then l.FPOD else l.pod end) as Checkfpod,get_company(l.SUBSLOT) as subSlot,l.shipment  ,l.no_of_teus    "+
//												"  FROM loading_summary l inner join  voyage vo on  l.voyage_id = vo.voyage_id  "+
//												" inner join  bill_of_lading_hdr bl on  bl.loading_no = loading_id "+
//												"  inner join vessel_master v on  vo.vessel_id = v.vessel_code  "+
//												"  inner join   mlo_master on mlo_code = l.mlo  "+
//												" inner join  sector_master s on  s.sector_code = vo.sector_id  "+
//												" inner join  employee_master e on l.created_by = e.emp_id  "+
//												"  WHERE s.SEC_COMPANY_CODE='C0003' and l.approved_dt is not null and l.slot_code = 'BA1000'  AND l.approved_dt::date >= now()::date-1    "+
//												"  AND l.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')) t "+
//												" ) ,qt as ( "+
//												" select qo.quotation_no,mlo_id,qp.pol,qp.pod,valid_from,valid_till from quotation qo  "+
//												" inner join quotation_port_pair qp on qo.quotation_no =qp.quotation_no and qo.active='Y'   "+
//												"  )    "+
//												" select bl_no,loading_id, vessel, voyage, service, ls.pol loading_pol, ls.pod loading_pod, ls.fpod loading_fpod, Checkfpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,subSlot,shipment,no_of_teus,  "+
//												" qt.* from ls left join qt on mlo_id=ls.mlo and qt.pol=ls.pol and qt.pod=ls.fpod and   ls.sailing_dt::date BETWEEN valid_from::date AND valid_till::date "+
//												" where qt.quotation_no is null  ORDER BY vessel, voyage, service, ls.pol, Checkfpod, mlo, emp_name  ";

//						String flsquery = "with ls as(   select DISTINCT  bl_no,loading_id, vessel, voyage, service, pol, pod, fpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,mlo_code,Checkfpod,subSlot,shipment,no_of_teus, sector_code       from            ( select  bl_no,l.loading_id, v.vessel_name as vessel,l.voyage_id voyage,l.pol,l.pod,l.fpod,          mlo_short_name, l.mlo, TO_CHAR(l.sailing_dt,'DD/MM/YYYY') sailing_dt ,  sector_name AS service, emp_name,            date_part('epoch',now() - l.approved_dt) / 60 / 60 / 24 AS days,  date_part('epoch',now() - l.approved_dt) / 60 / 60 AS hrs,      ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,            (case when l.FPOD <> l.pod then 'YES' else 'NO' end) as TS ,mlo_code,           (case when l.FPOD <> l.pod then l.FPOD else l.pod end) as Checkfpod,get_company(l.SUBSLOT) as subSlot,l.shipment  ,l.no_of_teus ,s.sector_code      FROM loading_summary l inner join  voyage vo on  l.voyage_id = vo.voyage_id    inner join  bill_of_lading_hdr bl on  bl.loading_no = loading_id    inner join vessel_master v on  vo.vessel_id = v.vessel_code     inner join   mlo_master on mlo_code = l.mlo    inner join  sector_master s on  s.sector_code = vo.sector_id    inner join  employee_master e on l.created_by = e.emp_id     WHERE s.SEC_COMPANY_CODE='C0003' and l.approved_dt is not null and l.slot_code = 'BA1000'  AND l.approved_dt::date >= now()::date-1       AND l.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')) t   ) ,qt as (   select qo.quotation_no,mlo_id,qp.pol,qp.pod,valid_from,valid_till from quotation qo    inner join quotation_port_pair qp on qo.quotation_no =qp.quotation_no and qo.active='Y'      ), "
//								+ " res as(      "
//								+ " select bl_no,loading_id, vessel, voyage, service, ls.pol loading_pol, ls.pod loading_pod, ls.fpod loading_fpod, Checkfpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,subSlot,shipment,no_of_teus,    qt.* from ls left join qt on mlo_id=ls.mlo and qt.pol=ls.pol and qt.pod=ls.fpod and   ls.sailing_dt::date BETWEEN valid_from::date AND valid_till::date   where ( (sector_code, get_port_iso(ls.pol), get_port_iso(ls.fpod)) not in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) and qt.quotation_no is null "  
//								+ " union   "
//								+ " select bl_no,loading_id, vessel, voyage, service, ls.pol loading_pol, ls.pod loading_pod, ls.fpod loading_fpod, Checkfpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,subSlot,shipment,no_of_teus,    qt.* from ls left join qt on mlo_id=ls.mlo and get_port_iso(qt.pol)=get_port_iso(ls.pol) and get_port_iso(qt.pod)=get_port_iso(ls.fpod) and   ls.sailing_dt::date BETWEEN valid_from::date AND valid_till::date   where ( (sector_code, get_port_iso(ls.pol), get_port_iso(ls.fpod))  in (select service_code,pol_iso,pod_iso from inv_quote_pick_iso   ) ) and qt.quotation_no is null )select * from res ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name " ;
						String flsquery = "with ls as(   select DISTINCT  bl_no,loading_id, vessel, voyage, service, pol, pod, fpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,mlo_code,Checkfpod,subSlot,shipment,no_of_teus, sector_code,String_agg(q,',') quotationNo       from            ( select  bl_no,l.loading_id, v.vessel_name as vessel,l.voyage_id voyage,l.pol,l.pod,l.fpod,          mlo_short_name, l.mlo, TO_CHAR(l.sailing_dt,'DD/MM/YYYY') sailing_dt ,  sector_name AS service, emp_name,            date_part('epoch',now() - l.approved_dt) / 60 / 60 / 24 AS days,  date_part('epoch',now() - l.approved_dt) / 60 / 60 AS hrs,      ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,            (case when l.FPOD <> l.pod then 'YES' else 'NO' end) as TS ,mlo_code,           (case when l.FPOD <> l.pod then l.FPOD else l.pod end) as Checkfpod,get_company(l.SUBSLOT) as subSlot,l.shipment  ,l.no_of_teus ,s.sector_code      FROM loading_summary l inner join  voyage vo on  l.voyage_id = vo.voyage_id    inner join  bill_of_lading_hdr bl on  bl.loading_no = loading_id    inner join vessel_master v on  vo.vessel_id = v.vessel_code     inner join   mlo_master on mlo_code = l.mlo    inner join  sector_master s on  s.sector_code = vo.sector_id    inner join  employee_master e on l.created_by = e.emp_id     WHERE s.SEC_COMPANY_CODE='C0003' and l.approved_dt is not null and l.slot_code = 'BA1000'  AND l.approved_dt::date >= now()::date-1       AND l.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')) t, lateral get_quote_by_loading(t.loading_id) q  group by bl_no,loading_id, vessel, voyage, service, pol, pod, fpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,mlo_code,Checkfpod,subSlot,shipment,no_of_teus, sector_code )   "
						+ "select bl_no,loading_id, vessel, voyage, service, ls.pol loading_pol, ls.pod loading_pod, ls.fpod loading_fpod, Checkfpod, mlo_short_name ,mlo, emp_name,  sailing_dt, voyage_hub, ts,subSlot,shipment,no_of_teus  from ls where null_or_empty(quotationNo)";
						String insertquery = "insert into temp_fls_quot_mail (loading_id,vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,sailing_date,fpod,ts,subslot,bl,shipment,teus)VALUES(?,?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?)";

						pst = conn.prepareStatement(flsquery);

						rs = pst.executeQuery();

						while (rs.next()) {
							PreparedStatement pstinsert = conn.prepareStatement(insertquery);
							pstinsert.setString(1, rs.getString("loading_id"));
							pstinsert.setString(2, rs.getString("vessel"));
							pstinsert.setString(3, rs.getString("voyage"));
							pstinsert.setString(4, rs.getString("service"));
							pstinsert.setString(5, rs.getString("loading_pol"));
							pstinsert.setString(6, rs.getString("loading_pod"));
							pstinsert.setString(7, rs.getString("mlo_short_name"));
							pstinsert.setString(8, rs.getString("voyage_hub"));
							pstinsert.setString(9, rs.getString("emp_name"));
							pstinsert.setString(10, rs.getString("sailing_dt"));
							pstinsert.setString(11, rs.getString("loading_fpod"));
							pstinsert.setString(12, rs.getString("TS"));
							pstinsert.setString(13, rs.getString("subslot"));
							pstinsert.setString(14, rs.getString("bl_no"));
							pstinsert.setString(15, rs.getString("shipment"));
							pstinsert.setString(16, rs.getString("no_of_teus"));
							pstinsert.execute();
							pstinsert.close();
						}
						pst.close();
						rs.close();

						Email email = new Email();
						PreparedStatement psEmail = null;
						ResultSet rsEmail = null;

						psEmail = conn.prepareStatement("select distinct voyage_hub from temp_fls_quot_mail");
						rsEmail = psEmail.executeQuery();

						while (rsEmail.next()) {
							StringBuffer st = new StringBuffer();
							st.append("<html><body>");
							st.append(
									"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
											+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
											+ "The following Loadings are Approved but quotation not yet created in the system</b></FONT></td></tr></TABLE><br> ");

							st.append(
									"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
											+ "<TR style='background-color: yellow;'>"
											+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>BL_NO</b></font></TD>"
											+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LOADING_ID</b></font></TD>"
											+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED_BY</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING_DATE</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE_HUB</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TS</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SHIPMENT_TERMS</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>TEUS</b></font></TD>"
											+ "</TR>");

							String finalquery = "SELECT distinct loading_id, vessel,voyage,pol,service,created_by,TO_CHAR(sailing_DATE,'DD/MM/YYYY') as CREATED_DATE,MLO,pod,voyage_hub,fpod,ts,subslot,bl,shipment,teus FROM temp_fls_quot_mail where voyage_hub = ? order by vessel,voyage,pol,pod,MLO,subslot";
							PreparedStatement pst3 = conn.prepareStatement(finalquery);
							pst3.setString(1, rsEmail.getString(1));
							ResultSet rs3 = pst3.executeQuery();
							boolean flag = false;
							while (rs3.next()) {
								st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("bl")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("loading_id")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("vessel")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("voyage")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("service")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("pol")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("pod")
											+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("fpod")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("MLO")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("subslot")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("created_by")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("CREATED_DATE")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("voyage_hub")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("ts")
										 + "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("shipment")
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ rs3.getString("teus")
										+ "</font></TD></TR>");
								flag = true;
								email.setSubject("Loadings Approved Without Valid Quotation ");
							}
							st.append("</table></body></html>");
							rs3.close();
							pst3.close();

							String from = "appsupport@marsaocean.com";
							
							String[] to ={"support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com"};
							
							email.setFromEmailAddress(from);
							email.setToEmailAddress(to);
							email.setBodyHtml(st.toString());
                           
							System.out.println("Flag is "+flag);
							if (flag == true) {
								sendMail(email, "");
							}
							
							String finalstring="";
							for (int i = 0; i<to.length; i++) {
								finalstring += to[i]+",";
								}
							finalstring = finalstring.substring(0,finalstring.length()-1);
							System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

			  			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
						" values (?,?,?,?,now()) ";

						 PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
						 pstInsert.setString(1, email.getSubject());
						 pstInsert.setString(2, email.getFromEmailAddress());
					     pstInsert.setString(3, finalstring);
						 pstInsert.setString(4, "N");
						 int affectedRows = pstInsert.executeUpdate();
						 System.out.println(affectedRows + " row(s) affected !!");
						 pstInsert.close();			 
							
						}
						rsEmail.close();
						psEmail.close();

						stq = conn.createStatement();
						stq.executeUpdate(query);
						stq.close();
						
						 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
							psl.setString(1, scheduleId);
							psl.setString(2, "Loading Approved Without Quotation scheduler end");
							psl.setString(3, schedularSeqId);
							psl.setString(4, ip);
							psl.execute();
							
							psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
							psl.setString(1, scheduleId);
							psl.execute();
							conn.close();
							String msg ="Success";
							schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
							
						System.out.println("LoadingApprovedWithoutQuotation ####COMPLETED####");
					} catch (Exception e) {
						System.out.println("LoadingApprovedWithoutQuotation ####ERROR####");
						e.printStackTrace();
						schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
						throw e;
					}finally{
						conn.close();
					}
	}


}
