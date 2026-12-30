package com.feedertech.salesmktg.bkgreport;

import java.util.List;

public class BookingReportBean {

	private String portSeq;
	private String pol;
	private String pod;
	private String podSeq;
	private Integer teus;
	private Double weight;
	private List<BookingReportBean> lsPodWiseDtls;
	private List<BookingReportBean> lsContWiseDtls;
	private String eta;
	
	private String columnName;
	private int twenty;
	private int forty;
	private int fortyfive;
	private int total;
	
	private int m20;
	private int m40;
	private int m45;
	private int laden20;
	private int laden40;
	private int laden45;
	private int oog20;
	private int oog40;
	private int oogsl; 
	private double  avgWgt;
	private int totMoves;
	private Integer allocTeus;
	private Double allocWeight;
	private Integer allocTotMoves;
	private String mlo;
	private String mloName;
	
	
	
	
	public String getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public Integer getTeus() {
		return teus;
	}
	public void setTeus(Integer teus) {
		this.teus = teus;
	}
	public Double getWeight() {
		return weight;
	}
	public void setWeight(Double weight) {
		this.weight = weight;
	}
	public String getPodSeq() {
		return podSeq;
	}
	public void setPodSeq(String podSeq) {
		this.podSeq = podSeq;
	}
	public List<BookingReportBean> getLsPodWiseDtls() {
		return lsPodWiseDtls;
	}
	public void setLsPodWiseDtls(List<BookingReportBean> lsPodWiseDtls) {
		this.lsPodWiseDtls = lsPodWiseDtls;
	}
	
	public List<BookingReportBean> getLsContWiseDtls() {
		return lsContWiseDtls;
	}
	public void setLsContWiseDtls(List<BookingReportBean> lsContWiseDtls) {
		this.lsContWiseDtls = lsContWiseDtls;
	}
	public String getEta() {
		return eta;
	}
	public void setEta(String eta) {
		this.eta = eta;
	}
	public String getColumnName() {
		return columnName;
	}
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}
	
	public int getTwenty() {
		return twenty;
	}
	public void setTwenty(int twenty) {
		this.twenty = twenty;
	}
	public int getForty() {
		return forty;
	}
	public void setForty(int forty) {
		this.forty = forty;
	}
	public int getFortyfive() {
		return fortyfive;
	}
	public void setFortyfive(int fortyfive) {
		this.fortyfive = fortyfive;
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	public int getM20() {
		return m20;
	}
	public void setM20(int m20) {
		this.m20 = m20;
	}
	public int getM40() {
		return m40;
	}
	public void setM40(int m40) {
		this.m40 = m40;
	}
	public int getM45() {
		return m45;
	}
	public void setM45(int m45) {
		this.m45 = m45;
	}
	
	public int getOog20() {
		return oog20;
	}
	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}
	public int getOog40() {
		return oog40;
	}
	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}
	
	public int getOogsl() {
		return oogsl;
	}
	public void setOogsl(int oogsl) {
		this.oogsl = oogsl;
	}
	public int getLaden20() {
		return laden20;
	}
	public void setLaden20(int laden20) {
		this.laden20 = laden20;
	}
	public int getLaden40() {
		return laden40;
	}
	public void setLaden40(int laden40) {
		this.laden40 = laden40;
	}
	public int getLaden45() {
		return laden45;
	}
	public void setLaden45(int laden45) {
		this.laden45 = laden45;
	}
	public double getAvgWgt() {
		return avgWgt;
	}
	public void setAvgWgt(double avgWgt) {
		this.avgWgt = avgWgt;
	}
	public int getTotMoves() {
		return totMoves;
	}
	public void setTotMoves(int totMoves) {
		this.totMoves = totMoves;
	}
	public Integer getAllocTeus() {
		return allocTeus;
	}
	public void setAllocTeus(Integer allocTeus) {
		this.allocTeus = allocTeus;
	}
	
	public Integer getAllocTotMoves() {
		return allocTotMoves;
	}
	public void setAllocTotMoves(Integer allocTotMoves) {
		this.allocTotMoves = allocTotMoves;
	}
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public Double getAllocWeight() {
		return allocWeight;
	}
	public void setAllocWeight(Double allocWeight) {
		this.allocWeight = allocWeight;
	}
	
	
	
}
