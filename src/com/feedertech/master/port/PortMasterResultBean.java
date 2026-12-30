package com.feedertech.master.port;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class PortMasterResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<PortMasterBean> objPortMaster;
	private List<PortMasterBean> objPortMasterExcel;
	private List<PortMasterBean> objcountryList;
	private List<PortMasterBean> objBerthList;
	private List<PortMasterBean> objDocksList;
	private List<PortMasterBean> portTerminalList;
	private List<SelectivityBean> schematypeList;
	private List<SelectivityBean> tabletypeList;
	private List<SelectivityBean> tableList;
	private String querycheck;
	private  List<Map<String, Object>>  lgllist;

	
	public List<SelectivityBean> getSchematypeList() {
		return schematypeList;
	}

	public void setSchematypeList(List<SelectivityBean> schematypeList) {
		this.schematypeList = schematypeList;
	}

	public List<SelectivityBean> getTabletypeList() {
		return tabletypeList;
	}

	public void setTabletypeList(List<SelectivityBean> tabletypeList) {
		this.tabletypeList = tabletypeList;
	}

	public List<SelectivityBean> getTableList() {
		return tableList;
	}

	public void setTableList(List<SelectivityBean> tableList) {
		this.tableList = tableList;
	}

	public String getQuerycheck() {
		return querycheck;
	}

	public void setQuerycheck(String querycheck) {
		this.querycheck = querycheck;
	}

	public List<Map<String, Object>> getLgllist() {
		return lgllist;
	}

	public void setLgllist(List<Map<String, Object>> lgllist) {
		this.lgllist = lgllist;
	}

	/** Query Editor: one entry per statement in the submitted script. */
	private List<SqlExecResultBean> statementResults;

	/** Query Editor: total rows affected by INSERT / UPDATE / DELETE. */
	private int rowsAffected;

	/** Query Editor: column names of the returned result set, in driver order. */
	private List<String> columnList;

	public List<SqlExecResultBean> getStatementResults() {
		return statementResults;
	}

	public void setStatementResults(List<SqlExecResultBean> statementResults) {
		this.statementResults = statementResults;
	}

	public int getRowsAffected() {
		return rowsAffected;
	}

	public void setRowsAffected(int rowsAffected) {
		this.rowsAffected = rowsAffected;
	}

	public List<String> getColumnList() {
		return columnList;
	}

	public void setColumnList(List<String> columnList) {
		this.columnList = columnList;
	}

	public List<PortMasterBean> getObjPortMaster() {
		return objPortMaster;
	}

	public void setObjPortMaster(List<PortMasterBean> objPortMaster) {
		this.objPortMaster = objPortMaster;
	}

	public List<PortMasterBean> getObjcountryList() {
		return objcountryList;
	}

	public void setObjcountryList(List<PortMasterBean> objcountryList) {
		this.objcountryList = objcountryList;
	}

	public List<PortMasterBean> getObjBerthList() {
		return objBerthList;
	}

	public void setObjBerthList(List<PortMasterBean> objBerthList) {
		this.objBerthList = objBerthList;
	}

	public List<PortMasterBean> getObjDocksList() {
		return objDocksList;
	}

	public void setObjDocksList(List<PortMasterBean> objDocksList) {
		this.objDocksList = objDocksList;
	}

	public List<PortMasterBean> getPortTerminalList() {
		return portTerminalList;
	}

	public void setPortTerminalList(List<PortMasterBean> portTerminalList) {
		this.portTerminalList = portTerminalList;
	}

	public List<PortMasterBean> getObjPortMasterExcel() {
		return objPortMasterExcel;
	}

	public void setObjPortMasterExcel(List<PortMasterBean> objPortMasterExcel) {
		this.objPortMasterExcel = objPortMasterExcel;
	}

}
