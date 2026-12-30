package com.feedertech.Schedulers;

public class UserLogHistorySchedulerBean {

		private String userId;
		private String formName;
		private String identifier;
		private String logDesc;
		private String logDate;
		private String ipAddress;
		private String actiontype;
		
		
		public String getFormName() {
			return formName;
		}
		public void setFormName(String formName) {
			this.formName = formName;
		}
		public String getIdentifier() {
			return identifier;
		}
		public void setIdentifier(String identifier) {
			this.identifier = identifier;
		}
		public String getLogDesc() {
			return logDesc;
		}
		public void setLogDesc(String logDesc) {
			this.logDesc = logDesc;
		}
		public String getUserId() {
			return userId;
		}
		public void setUserId(String userId) {
			this.userId = userId;
		}
		public String getIpAddress() {
			return ipAddress;
		}
		public void setIpAddress(String ipAddress) {
			this.ipAddress = ipAddress;
		}
		public String getLogDate() {
			return logDate;
		}
		public void setLogDate(String logDate) {
			this.logDate = logDate;
		}
		public String getActionType() {
			return actiontype;
		}
		public void setActionType(String actiontype) {
			this.actiontype = actiontype;
		}

		
}
