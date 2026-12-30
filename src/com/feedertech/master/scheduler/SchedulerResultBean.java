package com.feedertech.master.scheduler;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
 
 public class SchedulerResultBean extends BasicResultBean implements Serializable {

		private static final long serialVersionUID = 1L;

		private List<SchedulerBean> lschedulerBean;

		public List<SchedulerBean> getlschedulerBean() {
			return lschedulerBean;
		}

		public void setlschedulerBean(List<SchedulerBean> lschedulerBean) {
			this.lschedulerBean = lschedulerBean;
		}		
	}

