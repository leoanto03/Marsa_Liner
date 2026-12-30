package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

import java.util.ArrayList;
import java.util.List;

public interface GFSVesselCargoIncidentSummaryDAO {

	List<String> getCustomerList();

	List<GFSVesselCargoIncidentSummaryBean> getList(int limit, int offset);

	GFSVesselCargoIncidentSummaryResultBean save(GFSVesselCargoIncidentSummaryBean bean);

	GFSVesselCargoIncidentSummaryBean getBySlNo(int slno);

	boolean update(GFSVesselCargoIncidentSummaryBean bean);

	boolean delete(int slno);

	List<GFSVesselCargoIncidentSummaryBean> getFilterList(GFSVesselCargoIncidentSummaryFilterBean filterBean);

	int checkSector(String trim);

	int checkVessel(String trim);

	int checkVoyage(String trim);

	int checkPol(String trim);

	String uploadFile(ArrayList<GFSVesselCargoIncidentSummaryBean> incidentList);

	String getCustomerName(String trim);

	void insertFiles(int slno, String filename, String filepath);

}
