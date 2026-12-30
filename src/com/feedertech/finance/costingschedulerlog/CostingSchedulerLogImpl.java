package com.feedertech.finance.costingschedulerlog;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CostingSchedulerLogImpl implements CostingSchedulerLog{
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public int addSchedulerStartLog(String schedulerName) {
		
		int schedulerId = 0;
		
		try {
			
		    schedulerId = jdbcTemplate.queryForObject(CostingSchedulerLogQueryUtil.ADD_START_LOG, new Object[] { schedulerName }, Integer.class);
		    
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ERROR WHILE INSERTING LOG");
		}
		return schedulerId;
	}

	@Override
	public void addVoyagesLog(int schedulerId, List<String> voyages) {
		
		try {
			
			Set<String> uniqueVoyages = new HashSet<>(voyages);
			
			jdbcTemplate.update(CostingSchedulerLogQueryUtil.UPDATE_SCHEDULER_VOYAGES, new Object[] { String.join(", ", uniqueVoyages), schedulerId });
			
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ERROR WHILE INSERTING VOYAGES LOG");
		}
		
	}

	@Override
	public void addSchedulerEndLog(int schedulerId) {
		
		try {
			
			jdbcTemplate.update(CostingSchedulerLogQueryUtil.UPDATE_END_LOG, new Object[] { schedulerId });
			
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ERROR WHILE INSERTING END LOG");
		}
		
	}

	@Override
	public void insertErrorLog(int schedulerId, String voyage, String port, String portSequence, String chargeType,
			Exception exception) {
		
		StringWriter sw = new StringWriter();
		exception.printStackTrace(new PrintWriter(sw));
		String errorMsg = sw.toString();
		
		try {
			
			jdbcTemplate.update(CostingSchedulerLogQueryUtil.ADD_ERROR_lOG, new Object[] { schedulerId, voyage, port, portSequence, chargeType, errorMsg });
			
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ERROR WHILE INSERTING ERROR LOG");
		}
		
	}

	@Override
	public void addSchedulerErrorLog(int schedulerId, Exception exception) {
		StringWriter sw = new StringWriter();
		exception.printStackTrace(new PrintWriter(sw));
		String errorMsg = sw.toString();
		
		try {
			
			jdbcTemplate.update(CostingSchedulerLogQueryUtil.ADD_SCHEDULER_ERROR_lOG, new Object[] { errorMsg, schedulerId });
			
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ERROR WHILE INSERTING SCHEDULER ERROR LOG");
		}
	}

}
