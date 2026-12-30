package com.feedertech.mis.WWWReport;


public class WWWReportQueryUtil {
	
	public final static String  GENENO = "select coalesce(max(Id )+1,1) as maxval from define_timeline_task";
	
	public final static String  GET_LIST = "select Id ,task1 task1id,task2 task2id, days  from define_timeline_task";
	public final static String  INSERT_DEFINE_TIMELINE = "insert into  define_timeline_task (Id,task1, task2, days) values (?, ?,?,?)";
	
/*	public final static String EDIT_DEFINE_TIMELINE = 
		         "  select  task1 fromtask,key,"+
		  	     "  sum(CASE WHEN task2='VOYAGE CREATION' then DAYS ELSE 0 END) VOYAGE,"+
		  	      " sum(CASE WHEN task2='BOOKING' then DAYS ELSE 0 END) BOOKING,"+
		          "  sum(CASE WHEN task2='LOADING SUMMARY' then DAYS ELSE 0 END) LOADING,"+
		          " sum(CASE WHEN task2='QUOTATION CREATION' then DAYS ELSE 0  END) QUOTATION,"+
		           " sum(CASE WHEN task2='INVOICE GENERATION' then DAYS ELSE 0  END) INVOICE,"+
		           " sum(CASE WHEN task2='REVENUE COMPLETION CLOSURE' then DAYS ELSE 0  END) revenue,"+
		           " sum(CASE WHEN task2='DEPARTURE REPORT' then DAYS ELSE 0  END) departure,"+
		           " sum(CASE WHEN task2='BANK RECEIPT' then DAYS ELSE 0  END) bank,"+
		           " sum(CASE WHEN task2='SOA SENT' then DAYS ELSE 0  END) soa,"+
		           "   sum(CASE WHEN task2='ESTIMATE SUBMISSION REPORT' then DAYS ELSE 0 END)   estimation"+
		           "    from (select * from define_timeline_task order by id)   define_timeline_task group by task1,key";
	*/
	public static String GET_VOYAGE_jj = "select voyage_id voyageNo ,voyage_id as id, voyage_id as text from voyage  order by voyage_id";
	/*public final static String EDIT_DEFINE_TIMELINE = 
	         "  select  task1 fromtask,"+
	  	     " sum(CASE WHEN task2='VOYAGE CREATION' then DAYS ELSE 0 END) VOYAGE,"+
	  	      " sum(CASE WHEN task2='BOOKING' then DAYS ELSE 0 END) BOOKING,"+
	          "  sum(CASE WHEN task2='LOADING SUMMARY' then DAYS ELSE 0 END) LOADING,"+
	          " sum(CASE WHEN task2='QUOTATION CREATION' then DAYS ELSE 0  END) QUOTATION,"+
	           " sum(CASE WHEN task2='INVOICE GENERATION' then DAYS ELSE 0  END) INVOICE,"+
	           " sum(CASE WHEN task2='REVENUE COMPLETION CLOSURE' then DAYS ELSE 0  END) revenue,"+
	           " sum(CASE WHEN task2='DEPARTURE REPORT' then DAYS ELSE 0  END) departure,"+
	           " sum(CASE WHEN task2='BANK RECEIPT' then DAYS ELSE 0  END) bank,"+
	           " sum(CASE WHEN task2='SOA SENT' then DAYS ELSE 0  END) soa,"+
	           "   sum(CASE WHEN task2='ESTIMATE SUBMISSION REPORT' then DAYS ELSE 0 END)   estimation"+
	           "    from (select * from define_timeline_task order by id)   define_timeline_task group by task1";*/
	public final static String EDIT_DEFINE_TIMELINE = "select Id ,task1 task1id,task2 task2id, days  from define_timeline_task";
	
	public final static String DELETE_DEFINE_TIMELINE="DELETE FROM define_timeline_task";
	public final static String GET_BOOKING = "select  sailingDate,  bookingNo , bookingCreatedBy,  bookingCreatedDt "
                                            + " from sum_www_report1 where  sailingDate is not null";
	public final static String GET_VOYAGE = "select  sailingDate,  voyageNo ,  voyageBy, voyageDt "
            + " from sum_www_report1 where  sailingDate is not null";
	public final static String GET_LOADING = "select  sailingDate,  loadedNo ," +
	"   loadedDate  ," +
	"    loadedBy " +
     " from sum_www_report1 where  sailingDate is not null ";
	public final static String GET_QUOTATION = "select  sailingDate,   quotationNo," +
	 "  quotationCreatedBy ," +
	 "  quotationDt  " +
     " from sum_www_report1 where  sailingDate is not null ";
	public final static String GET_INVOICE= "select  sailingDate,  invoiceNo ," +
	 "  invoiceDt," +
	 "   invoiceby" +
      " from sum_www_report1 where  sailingDate is not null ";
	public final static String GET_REVENUE = "select  sailingDate, rccDate  ," +
	 "  rccCreatedBy " +
       " from sum_www_report1 where  sailingDate is not null";
	public final static String GET_DEPARTURE = "select  sailingDate,  firstPortBy ," +
	  "  firstPortDate  ," +
	  "  lastPortBy ," +
	  "   lastPortDate " +
      " from sum_www_report1 where  sailingDate is not null ";
	public final static String GET_BANK = "select   sailingDate, "+
			 "  voucherNo  ," +
			 "  voucherDt ," +
			 " voucherBy  " +
             " from sum_www_report1 where  sailingDate is not null";
	public final static String GET_SOA = "";
/*	public final static String GET_SOA = "select sailing_dt,  book_dtl_id bookingNo , booking_created_by  bookingCreatedBy, book_req_dt bookingCreatedDt "
            + " from sum_www_report where  sailing_dt is not null limit 5";*/
	public final static String GET_ESTIMATE = "select  sailingDate , estimateApprovedBy ," +
	 "  estimateApprovedOn " +
     " from sum_www_report1 where  sailingDate is not null";
	
/*	public final static String GET_REPORT = 
	   "select sailing_dt sailingDate ," +	
        " (book_req_dt - voyage_created_date  ) as B_V ,"
       +" (loading_dt - book_req_dt) AS L_B, " +
      " (quotation_dt - loading_dt) AS Q_L, " +
      "  (invoice_dt - quotation_dt) AS I_Q, " +
      "  (rcc_created_date - invoice_dt) AS R_I, " +
      "  (voucher_dt -rcc_created_date) AS R_VO, " +
      "  (first_port_uploaded_time - voucher_dt) AS F_VO, " +
      "  (last_port_uploaded_time - first_port_uploaded_time ) AS L_F ," +
      "   (estimate_approved_on - last_port_uploaded_time) AS E_L, " +
	  " voyage_id  voyageNo ," +
	 " voyage_created_date voyageDt  ," +
	  " get_empname(voyage_created_by) voyageBy ," +
	  " book_dtl_id bookingNo ," +
	 " get_empname(booking_created_by)  bookingCreatedBy," +
	 " book_req_dt bookingCreatedDt ," +
	 " sailing_dt sailingDate," +
	 " loading_id loadedNo ," +
	"  loading_dt loadedDate  ," +
	"  get_empname(loading_approved_by)  loadedBy," +
	 " bl_no  ," +
	 " invoice_no invoiceNo ," +
	 " invoice_dt invoiceDt," +
	 " get_empname(invoice_created_by) invoiceby," +
	 " quotation_no  quotationNo," +
	 " get_empname(quotation_created_by) quotationCreatedBy ," +
	 " quotation_dt quotationDt  ," +
	 " voucher_no voucherNo  ," +
	 " voucher_dt voucherDt," +
	 " get_empname(receipt_created_by)  voucherBy  ," +
	 " get_empname(first_port_created_by) firstPortBy ," +
	  " first_port_uploaded_time firstPortDate  ," +
	  " get_empname(last_port_created_by)  lastPortBy ," +
	  " last_port_uploaded_time  lastPortDate ," +
	  "rcc_created_date rccDate  ," +
	 " get_empname(rcc_created_by) rccCreatedBy," +
	  " get_empname(estimate_approved_by) estimateApprovedBy ," +
	 " estimate_approved_on estimateApprovedOn" +
	 "  from sum_www_report where  sailing_dt is not null " ;
	
	*/
	public final static String GET_REPORT = "select sailingDate, B_V ,"    +                                                  
	" L_B,Q_L,I_Q, R_I, R_VO,F_VO,L_F, E_L,voyageNo,  voyageDt, voyageBy, bookingNo, " +
	" bookingCreatedBy,  "   +                                                                                                         
	" bookingCreatedDt,   "   +                                                                                                        
	" sailingDate,   "    +                                                                                                       
	" loadedNo ,    "    +                                                                                                      
	" loadedDate  , "   +                                                                                                          
	" loadedBy,    "  +                                                                                                        
	" bl_no  ,     "   +                                                                                                      
	" invoiceNo ,   "   +                                                                                                        
	" invoiceDt,   "    +                                                                                                       
	" invoiceby,   "   +                                                                                                        
	" quotationNo, "    +                                                                                                         
	" quotationCreatedBy ,  " +                                                                                                           
	" quotationDt  ,   "      +                                                                                                     
	" voucherNo  ,   "       +                                                                                                    
	" voucherDt,    "    +                                                                                                      
	" voucherBy  ,  "    +                                                                                                        
	" firstPortBy ,    "   +                                                                                                       
	" firstPortDate  ,   "    +                                                                                                       
	" lastPortBy ,   "      +                                                                                                     
	" lastPortDate ,   "    +                                                                                                       
	" rccDate  ,"   +                                                                                                           
	" rccCreatedBy,   "    +                                                                                                       
	" estimateApprovedBy ,   "  +                                                                                                         
	" estimateApprovedOn   "  +  
	" from sum_www_report1  "+
	" where sailingDate is not null";
	
	
/*	public final static String  INSERT_DEFINE_TIMELINE = "insert into  define_timeline_task (Id,task1,task2 ,days) values (?, ?,?,?)";*/

	}

	



