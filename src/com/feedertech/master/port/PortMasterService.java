package com.feedertech.master.port;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PortMasterService {

	public List<PortMasterBean> getPortMasterList() throws Exception;

	public boolean addPortMasterInfo(PortMasterBean objPortMasterDto, String userId) throws CustomException;

	public boolean updatePortMasterInfo(PortMasterBean objPortMasterDto, String userId) throws CustomException;

	public PortMasterResultBean getCountryInfo() throws Exception;

	public boolean addDocksInfo(String docksName) throws CustomException;

	public boolean deleteDockeInfo(String docksId) throws CustomException;

	public boolean addBerthsInfo(String berthsName) throws CustomException;

	public boolean deleteBrethsInfo(String berthsId) throws CustomException;

	public PortMasterResultBean getDocksInfo() throws Exception;

	public PortMasterResultBean getBerthsInfo() throws Exception;

	public PortMasterBean getPortMasterInfo(String objPortMasterId) throws Exception;

	public PortMasterBean getmulport(String objPortMasterId) throws Exception;

	public boolean deletePortMasterInfo(String objPortMasterId) throws Exception;

	public List getPort() throws Exception;

	public List getPortTerminal() throws Exception;

	public List<PortMasterBean> getPortMasterListExcel() throws CustomException;

	public void excellexport(PortMasterResultBean objWholeData, String filepath, String fileNme);

	public PortMasterResultBean queryMasterInfo(PortMasterBean bean, String userId);

	public PortMasterResultBean exportQueryEditor(String exportFilesPath, PortMasterBean objWholeData);

	public PortMasterResultBean getOnloadVal();

	public PortMasterResultBean gettableList(String schematype, String tabletype);

	public PortMasterResultBean getdbscript(PortMasterBean bean);

	public PortMasterResultBean searchDbObject(String searchText);

	public PortMasterResultBean generateInsertScript(PortMasterBean bean);

}
