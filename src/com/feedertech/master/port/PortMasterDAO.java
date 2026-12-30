package com.feedertech.master.port;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface PortMasterDAO {

	public List<PortMasterBean> getPortMasterList() throws CustomException;

	public boolean updatePortMasterInfo(PortMasterBean objPortMasterDto, String userId) throws CustomException;

	public PortMasterResultBean getCountryInfo() throws CustomException;

	public boolean addDocksInfo(String docksName) throws CustomException;

	public boolean deleteDockeInfo(String docksId) throws CustomException;

	public boolean addBerthsInfo(String berthsName) throws CustomException;

	public boolean deleteBrethsInfo(String berthsId) throws CustomException;

	public PortMasterResultBean getDocksInfo() throws CustomException;

	public PortMasterResultBean getBerthsInfo() throws CustomException;

	public PortMasterBean getPortMasterInfo(String objPortMasterId) throws CustomException;

	public PortMasterBean getmulport(String objPortMasterId) throws CustomException;

	public boolean deletePortMasterInfo(String objPortMasterId) throws Exception;

	public List getPort() throws Exception;

	public List getPortTerminal() throws Exception;

	List<PortMasterBean> getPortMasterListExcel() throws CustomException;

	boolean addPortMasterInfo(PortMasterBean objPortMasInfo, String userId) throws CustomException;

	public PortMasterResultBean queryMasterInfo(PortMasterBean objPortMasterInfo, String userId);
	
	List<Map<String, Object>>  list(PortMasterBean portMasterBean);

	public PortMasterResultBean getOnloadVal();

	public PortMasterResultBean gettableList(String schematype, String tabletype);

	public PortMasterResultBean getdbscript(PortMasterBean bean);

	public PortMasterResultBean searchDbObject(String searchText);

	public PortMasterResultBean generateInsertScript(PortMasterBean bean);

}
