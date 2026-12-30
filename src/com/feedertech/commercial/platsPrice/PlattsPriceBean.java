/**
 *
 */
package com.feedertech.commercial.platsPrice;

import java.io.Serializable;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

/**
 * @author paragon
 *
 */
@AuditLoggableType(tableName = "plats_price", formCode = "F3462")

public class PlattsPriceBean implements Serializable {

 	private static final long serialVersionUID = 1L;
	private String plattsPriceRefId;
	private String finYear;
	private String plattsPriceRefNo;
	private String platsDate;

	private String fromDate;
	private String toDate;
	private String port;
	 private String meanIfo;
	private String meanIf;
	private String meanMgo;
	private String meanMdo;
	private String lowIfo;
	private String lowIf;
	private String lowMgo;
	private String lowMdo;
	private String highIfo;
	private String highIf;
	private String highMgo;
	private String highMdo;
	private Integer startpoint;
	private Integer endpoint;
	
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	
	public String getPlattsPriceRefId() {
		return plattsPriceRefId;
	}
	public void setPlattsPriceRefId(String plattsPriceRefId) {
		this.plattsPriceRefId = plattsPriceRefId;
	}
	
	@AuditLoggable(fieldName = "year", displayName = "Year")
	public String getFinYear() {
		return finYear;
	}
	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}
	public String getPlattsPriceRefNo() {
		return plattsPriceRefNo;
	}
	public void setPlattsPriceRefNo(String plattsPriceRefNo) {
		this.plattsPriceRefNo = plattsPriceRefNo;
	}
	
	@AuditLoggable(fieldName = "plats_date", displayName = "Plats Date")
	public String getPlatsDate() {
		return platsDate;
	}
	public void setPlatsDate(String platsDate) {
		this.platsDate = platsDate;
	}
	
	@AuditLoggable(fieldName = "plats_port", displayName = "Plats Port")
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	@AuditLoggable(fieldName = "mean IFO 380 CST", displayName = "Mean IFO 380 CST")
	public String getMeanIfo() {
		return meanIfo;
	}
	public void setMeanIfo(String meanIfo) {
		this.meanIfo = meanIfo;
	}
	@AuditLoggable(fieldName = "mean_ifo_180", displayName = "Mean IFO 180 CST")
	public String getMeanIf() {
		return meanIf;
	}
	public void setMeanIf(String meanIf) {
		this.meanIf = meanIf;
	}
	@AuditLoggable(fieldName = "mean_mgo", displayName = "Mean MGO")
	public String getMeanMgo() {
		return meanMgo;
	}
	public void setMeanMgo(String meanMgo) {
		this.meanMgo = meanMgo;
	}
	@AuditLoggable(fieldName = "mean_mdo", displayName = "Mean MDO")
	public String getMeanMdo() {
		return meanMdo;
	}
	public void setMeanMdo(String meanMdo) {
		this.meanMdo = meanMdo;
	}
	@AuditLoggable(fieldName = "low_ifo_380", displayName = "Low IFO 380 CST")
	public String getLowIfo() {
		return lowIfo;
	}
	public void setLowIfo(String lowIfo) {
		this.lowIfo = lowIfo;
	}
	@AuditLoggable(fieldName = "low_ifo_180", displayName = "Low IFO 180 CST")
	public String getLowIf() {
		return lowIf;
	}
	public void setLowIf(String lowIf) {
		this.lowIf = lowIf;
	}
	@AuditLoggable(fieldName = "low_mgo", displayName = "Low MGO")
	public String getLowMgo() {
		return lowMgo;
	}
	public void setLowMgo(String lowMgo) {
		this.lowMgo = lowMgo;
	}
	@AuditLoggable(fieldName = "low_mdo", displayName = "Low MDO")
	public String getLowMdo() {
		return lowMdo;
	}
	public void setLowMdo(String lowMdo) {
		this.lowMdo = lowMdo;
	}
	@AuditLoggable(fieldName = "high_ifo_380", displayName = "High IFO 380 CST")
	public String getHighIfo() {
		return highIfo;
	}
	public void setHighIfo(String highIfo) {
		this.highIfo = highIfo;
	}
	@AuditLoggable(fieldName = "high_ifo_180", displayName = "High IFO 180 CST")
	public String getHighIf() {
		return highIf;
	}
	public void setHighIf(String highIf) {
		this.highIf = highIf;
	}
	@AuditLoggable(fieldName = "high_mgo", displayName = "High MGO")
	public String getHighMgo() {
		return highMgo;
	}
	public void setHighMgo(String highMgo) {
		this.highMgo = highMgo;
	}
	@AuditLoggable(fieldName = "high_mdo", displayName = "High MDO")
	public String getHighMdo() {
		return highMdo;
	}
	public void setHighMdo(String highMdo) {
		this.highMdo = highMdo;
	}
	public Integer getStartpoint() {
		return startpoint;
	}
	public void setStartpoint(Integer startpoint) {
		this.startpoint = startpoint;
	}
	public Integer getEndpoint() {
		return endpoint;
	}
	public void setEndpoint(Integer endpoint) {
		this.endpoint = endpoint;
	}
	 

}
