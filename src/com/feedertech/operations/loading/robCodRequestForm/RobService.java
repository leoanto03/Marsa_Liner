package com.feedertech.operations.loading.robCodRequestForm;

import java.sql.SQLException;
import java.util.List;


public interface RobService {

	List<RobBean> getRobList(int limit, int offset) throws Exception;

	/*public RobResultBean getPort();*/

	public RobResultBean addDistance(RobBean objDistanceBean) throws Exception;

	public RobBean getrobValues(String robNo) throws Exception;

	public RobResultBean updateRob(RobBean objBean) throws Exception;

	public boolean deleteRob(String dNo) throws Exception;
	
    void insertFiles(String robId, String originalFilename, String filepath);

	public RobResultBean getdropdown() throws Exception;
	
	List<RobReportBean> requestForCorrection(RobReportBean obj) throws SQLException;


	public void excellexport(RobResultBean objWholeData, String filepath, RobReportBean objExCorrection);

	public boolean update_robInvoice(String robNo,String  invoiceNo);

	public RobResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList);
	

}
