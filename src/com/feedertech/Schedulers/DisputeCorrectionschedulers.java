package com.feedertech.Schedulers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionBean;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionDAO;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionResultBean;

@Component("disputeCorrection")
public class DisputeCorrectionschedulers {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	private DisputeCorrectionDAO objSoaCustomerDAO;
	
	public void runScheduleJob() throws Exception {
		
		DisputeCorrectionResultBean resultBean = new DisputeCorrectionResultBean();
		List<DisputeCorrectionBean> List = new ArrayList<>();
		
		try{
			String day = objSoaCustomerDAO.getWeekdays();
			
			if(!day.equalsIgnoreCase("friday") && !day.equalsIgnoreCase("saturday")){
				
				List<String> deptId = Arrays.asList("DP002", "DP013", "DP016","DP003","DP015","DP022","DP023","DP008");
				for(int i=0;i<deptId.size();i++){
					
						List = objSoaCustomerDAO.getListData(deptId.get(i));
						if(List.size() > 0){
							objSoaCustomerDAO.bulkMailCheck1(List);
						}
						
									
					}
				
			}else {
				System.out.println("Today is " + day);
			}
			
			

		}catch(Exception e){
			e.printStackTrace();
		}
		
		
	}

	

	

}
