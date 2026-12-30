package com.feedertech.operations.transhipment.tariffs;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;


@AuditLoggableType( tableName = "TARIFFS_COST" , formCode = "F3696")
public class TariffsBean {
	
	
	private String costId;
	private String pol;
	private String pod;
	private float m20;
	private float m40;
	private float m45;
	private float d20;
	private float d40;
	private float d45;
	private float r20;
	private float r40;
	private float oogr20;
	private float oogr40;
	private float imco20;
	private float imco40;
	private float flexi20;
	private float flexi40;
	private float di20;
	private float di40;
	private String stack;
	private String shipment;
	private String lType;
	private String cType;
	private boolean success;
	private String message;
	public Object getTariffsBean;
	private List<TariffsBean> lTariffsBean;
	
	
	
	
	@AuditLoggable(fieldName = "STACK", displayName = "STACK")
	/**
	 * @return the stack
	 */
	public String getStack() {
		return stack;
	}
	/**
	 * @param stack the stack to set
	 */
	public void setStack(String stack) {
		this.stack = stack;
	}
	@AuditLoggable(fieldName = "SHIPMENT", displayName = "SHIPMENT")
	/**
	 * @return the shipment
	 */
	public String getShipment() {
		return shipment;
	}
	/**
	 * @param shipment the shipment to set
	 */
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}
	@AuditLoggable(fieldName = "LINETYPE", displayName = "LINE TYPE")
	/**
	 * @return the lType
	 */
	public String getlType() {
		return lType;
	}
	/**
	 * @param lType the lType to set
	 */
	public void setlType(String lType) {
		this.lType = lType;
	}
	@AuditLoggable(fieldName = "CONTAINERTYPE", displayName = "CONTAINER TYPE")
	/**
	 * @return the cType
	 */
	public String getcType() {
		return cType;
	}
	/**
	 * @param cType the cType to set
	 */
	public void setcType(String cType) {
		this.cType = cType;
	}
	@AuditLoggable(fieldName = "COST_ID", displayName = "COST ID")
	public String getCostId() {
		return costId;
	}
	public void setCostId(String costId) {
		this.costId = costId;
	}
	
	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	
	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public float getM20() {
		return m20;
	}
	public void setM20(float m20) {
		this.m20 = m20;
	}
	
	@AuditLoggable(fieldName = "M40", displayName = "M40")
	public float getM40() {
		return m40;
	}
	public void setM40(float m40) {
		this.m40 = m40;
	}
	
	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public float getM45() {
		return m45;
	}
	public void setM45(float m45) {
		this.m45 = m45;
	}
	
	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public float getD20() {
		return d20;
	}
	public void setD20(float d20) {
		this.d20 = d20;
	}
	
	@AuditLoggable(fieldName = "D40", displayName = "D40")
	public float getD40() {
		return d40;
	}
	public void setD40(float d40) {
		this.d40 = d40;
	}
	
	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public float getD45() {
		return d45;
	}
	public void setD45(float d45) {
		this.d45 = d45;
	}
	
	@AuditLoggable(fieldName = "R20", displayName = "R20")
	public float getR20() {
		return r20;
	}
	public void setR20(float r20) {
		this.r20 = r20;
	}
	
	@AuditLoggable(fieldName = "R40", displayName = "R40")
	public float getR40() {
		return r40;
	}
	public void setR40(float r40) {
		this.r40 = r40;
	}
	
	@AuditLoggable(fieldName = "OOGR20", displayName = "OOGR20")
	public float getOogr20() {
		return oogr20;
	}
	
	
	public void setOogr20(float oogr20) {
		this.oogr20 = oogr20;
	}
	
	
	@AuditLoggable(fieldName = "OOGR40", displayName = "OOGR40")
	public float getOogr40() {
		return oogr40;
	}
	
	
	public void setOogr40(float oogr40) {
		this.oogr40 = oogr40;
	}
	
	@AuditLoggable(fieldName = "IMCO20", displayName = "IMCO20")
	public float getImco20() {
		return imco20;
	}

	
	public void setImco20(float imco20) {
		this.imco20 = imco20;
	}
	
	@AuditLoggable(fieldName = "IMCO40", displayName = "IMCO40")
	public float getImco40() {
		return imco40;
	}
	public void setImco40(float imco40) {
		this.imco40 = imco40;
	}
	
	@AuditLoggable(fieldName = "FLEXI20", displayName = "FLEXI20")
	public float getFlexi20() {
		return flexi20;
	}
	public void setFlexi20(float flexi20) {
		this.flexi20 = flexi20;
	}
	
	@AuditLoggable(fieldName = "FLEXI40", displayName = "FLEXI40")
	public float getFlexi40() {
		return flexi40;
	}
	public void setFlexi40(float flexi40) {
		this.flexi40 = flexi40;
	}
	
	@AuditLoggable(fieldName = "DI20", displayName = "DI20")
	public float getDi20() {
		return di20;
	}
	public void setDi20(float di20) {
		this.di20 = di20;
	}
	
	@AuditLoggable(fieldName = "DI40", displayName = "DI40")
	public float getDi40() {
		return di40;
	}
	public void setDi40(float di40) {
		this.di40 = di40;
	}
	
	
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	
	
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
	public Object getGetTariffsBean() {
		return getTariffsBean;
	}
	public void setGetTariffsBean(Object getTariffsBean) {
		this.getTariffsBean = getTariffsBean;
	}
	
	
	public List<TariffsBean> getlTariffsBean() {
		return lTariffsBean;
	}
	public void setlTariffsBean(List<TariffsBean> lTariffsBean) {
		this.lTariffsBean = lTariffsBean;
	}
	
	
	
	
	
	
	

}
