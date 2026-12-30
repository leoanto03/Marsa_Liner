package com.feedertech.master.scheduler;

import java.lang.reflect.Method;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.dashboardscreen.DashboardDao;

@Service
public class SchedulerServiceImpl implements SchedulerService {

	@Autowired
	SchedulerDAO objschedulerDAO;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DashboardDao dashboardDao;
	
	@Value("${scheduleFirstId}")
	private String FirstId;
	
	@Override
	public List<SchedulerBean> getschedulerList() throws Exception {
		return objschedulerDAO.getschedulerList();
	}

/*	@Override
	public Boolean execute(SchedulerBean obj) {
		Boolean response=false;
		try{
			String[] className = obj.getMethodName().split("\\.");
			String aClass = className[0];
		    String aMethod = className[1];
		    Class params[] = {};
		    params[0] = String.class;
		    Object paramsObj[] = {};
		    String pslSeq=jdbcTemplate.queryForObject(SchedulerQueryUtil.Generate_Sch_seq_manual,String.class);
		    
		    Object[] obj1 = {pslSeq};
		    paramsObj = obj1;
		    Class thisClass = Class.forName(obj.getPackageName()+"."+aClass);
		    Object iClass = thisClass.newInstance();
		    Method thisMethod = thisClass.getDeclaredMethod(aMethod, params);
		    objschedulerDAO.UpdateLog(obj,"Manual Start",pslSeq);
		    thisMethod.invoke(iClass,  new String("pslSeq"));
		    response = true;
		    objschedulerDAO.UpdateLog(obj,"Manual End",pslSeq);
		    response = objschedulerDAO.UpdateTime(obj);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return response;
	}*/
	
	
	@Override
	public Boolean execute(SchedulerBean obj) {
		Boolean response=false;
		try{
			String[] className = obj.getMethodName().split("\\.");
			String aClass = className[0];
		    String aMethod = className[1];
		    Class params[] = {};
		    Object paramsObj[] = {};
		    
		    String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			 
		    String pslSeq=jdbcTemplate.queryForObject(SchedulerQueryUtil.Generate_Sch_seq_manual,String.class);
		    Class thisClass = Class.forName(obj.getPackageName()+"."+aClass);
		    Object iClass = thisClass.newInstance();
		    Method thisMethod = thisClass.getDeclaredMethod(aMethod, params);
		    objschedulerDAO.UpdateLog(obj,"Manual Start",pslSeq,ip);
		    thisMethod.invoke(iClass, paramsObj);
		    response = true;
		    objschedulerDAO.UpdateLog(obj,"Manual End",pslSeq,ip);
		    response = objschedulerDAO.UpdateTime(obj);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return response;
	}
	
	@Override
	public SchedulerBean getSchedulerBeanById(String schedulerId) {
		return objschedulerDAO.getSchedulerBeanById(schedulerId);
	}

	@Override
	public boolean updateScheduler(SchedulerBean schedulerBean) {
		return objschedulerDAO.updateScheduler(schedulerBean);
	}

}
