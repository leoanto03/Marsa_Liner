package com.feedertech.master.territorySales;

import java.util.List;

public class LocalDtlBean {

		private String customer;
		private String customerName;
		private String regionCode;
		private Integer rev;
		private Integer teus;
		private Integer rev1;
		private Integer teus1;
		private String pod;
		private List<LocalDtlBean> ratings;
		private String tsCode;
		private String id;
		private Double d20;
		private Double d40;
		private Double r40;
		
		 private List<ContainerDetailBean> containerDetails;
		
		//input parameters
		
	private Integer costtotrev;
		

		public Integer getCosttotrev() {
			return costtotrev;
		}
		public void setCosttotrev(Integer costtotrev) {
			this.costtotrev = costtotrev;
		}
		public Integer getCostr40() {
			return costr40;
		}
		public void setCostr40(Integer costr40) {
			this.costr40 = costr40;
		}
		public Integer getCostd40() {
			return costd40;
		}
		public void setCostd40(Integer costd40) {
			this.costd40 = costd40;
		}
		public Integer getCostd20() {
			return costd20;
		}
		public void setCostd20(Integer costd20) {
			this.costd20 = costd20;
		}

		private Integer costr40;
		private Integer costd40;
		private Integer costd20;
		
		private Integer d20teus;
		private Integer d40teus;
		private Integer r40teus;
		private Integer totteus;
		private Double totrev;
		private Double d20rev;
		private Double d40rev;
		private Double r40rev;
		private String territoryCode;
		private String territoryName;
		private Double totalteus;
		
		public Double getTotalteus() {
			return totalteus;
		}
		public void setTotalteus(Double totalteus) {
			this.totalteus = totalteus;
		}
		public String getTerritoryName() {
			return territoryName;
		}
		public void setTerritoryName(String territoryName) {
			this.territoryName = territoryName;
		}
		
		public Double getD20rev() {
			return d20rev;
		}
		public void setD20rev(Double d20rev) {
			this.d20rev = d20rev;
		}
		public Double getD40rev() {
			return d40rev;
		}
		public void setD40rev(Double d40rev) {
			this.d40rev = d40rev;
		}
		public Double getR40rev() {
			return r40rev;
		}
		public void setR40rev(Double r40rev) {
			this.r40rev = r40rev;
		}
	
		public String getRegionCode() {
			return regionCode;
		}
		public void setRegionCode(String regionCode) {
			this.regionCode = regionCode;
		}
		public Integer getD20teus() {
			return d20teus;
		}
		public void setD20teus(Integer d20teus) {
			this.d20teus = d20teus;
		}
		public Integer getD40teus() {
			return d40teus;
		}
		public void setD40teus(Integer d40teus) {
			this.d40teus = d40teus;
		}
		public Integer getR40teus() {
			return r40teus;
		}
		public void setR40teus(Integer r40teus) {
			this.r40teus = r40teus;
		}
		public Integer getTotteus() {
			return totteus;
		}
		public void setTotteus(Integer totteus) {
			this.totteus = totteus;
		}
		public Double getTotrev() {
			return totrev;
		}
		public void setTotrev(Double totrev) {
			this.totrev = totrev;
		}
		public Integer getRev1() {
			return rev1;
		}
		public void setRev1(Integer rev1) {
			this.rev1 = rev1;
		}
		public Integer getTeus1() {
			return teus1;
		}
		public void setTeus1(Integer teus1) {
			this.teus1 = teus1;
		}
		public String getCustomer() {
			return customer;
		}
		public void setCustomer(String customer) {
			this.customer = customer;
		}
		public Integer getRev() {
			return rev;
		}
		public void setRev(Integer rev) {
			this.rev = rev;
		}
		public Integer getTeus() {
			return teus;
		}
		public void setTeus(Integer teus) {
			this.teus = teus;
		}
		public String getPod() {
			return pod;
		}
		public void setPod(String pod) {
			this.pod = pod;
		}
		public List<LocalDtlBean> getRatings() {
			return ratings;
		}
		public void setRatings(List<LocalDtlBean> ratings) {
			this.ratings = ratings;
		}
		public String getTsCode() {
			return tsCode;
		}
		public void setTsCode(String tsCode) {
			this.tsCode = tsCode;
		}
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public Double getD20() {
			return d20;
		}
		public void setD20(Double d20) {
			this.d20 = d20;
		}
		public Double getD40() {
			return d40;
		}
		public void setD40(Double d40) {
			this.d40 = d40;
		}
		public Double getR40() {
			return r40;
		}
		public void setR40(Double r40) {
			this.r40 = r40;
		}
		
		private List<LocalDtlBean> territoryList;

		public List<LocalDtlBean> getTerritoryList() {
			return territoryList;
		}
		public void setTerritoryList(List<LocalDtlBean> territoryList) {
			this.territoryList = territoryList;
		}
		public List<ContainerDetailBean> getContainerDetails() {
			return containerDetails;
		}
		public void setContainerDetails(List<ContainerDetailBean> containerDetails) {
			this.containerDetails = containerDetails;
		}
		public String getTerritoryCode() {
			return territoryCode;
		}
		public void setTerritoryCode(String territoryCode) {
			this.territoryCode = territoryCode;
		}
		
		
}
