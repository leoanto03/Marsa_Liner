package com.feedertech.master.schedulertab;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
 
 public class SchedulertabResultBean extends BasicResultBean implements Serializable {

		private static final long serialVersionUID = 1L;

		private List<SchedulertabBean> lschedulertabBean;
		private List<SchedulertabBean> lschedulertab2Bean;
		private List<SchedulertabBean> lschedulertab3Bean;
		private List<SchedulertabBean> lschedulertab4Bean;

		public List<SchedulertabBean> getlschedulertabBean() {
			return lschedulertabBean;
		}

		public void setlschedulertabBean(List<SchedulertabBean> lschedulertabBean) {
			this.lschedulertabBean = lschedulertabBean;
		}		
		//Table 2
		
		public List<SchedulertabBean> getlschedulertab2Bean() {
			return lschedulertab2Bean;
		}

		public void setlschedulertab2Bean(List<SchedulertabBean> lschedulertab2Bean) {
			this.lschedulertab2Bean = lschedulertab2Bean;
		}		
		//Table 3
		
				public List<SchedulertabBean> getlschedulertab3Bean() {
					return lschedulertab3Bean;
				}

				public void setlschedulertab3Bean(List<SchedulertabBean> lschedulertab3Bean) {
					this.lschedulertab3Bean = lschedulertab3Bean;
				}		
				//Table 4
				
				public List<SchedulertabBean> getlschedulertab4Bean() {
					return lschedulertab4Bean;
				}

				public void setlschedulertab4Bean(List<SchedulertabBean> lschedulertab4Bean) {
					this.lschedulertab4Bean = lschedulertab4Bean;
				}		
		
	}

