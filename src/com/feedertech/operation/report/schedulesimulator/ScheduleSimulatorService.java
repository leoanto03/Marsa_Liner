package com.feedertech.operation.report.schedulesimulator;

import java.util.List;

public interface ScheduleSimulatorService {

	public ScheduleSimulatorResultBean search(ScheduleSimulatorBean vesselPerf);

	public void excellexport(ScheduleSimulatorBean vesselPerf, String exportFilesPath, String fileNme);

	public boolean sendtoMail(ScheduleSimulatorBean vesselPerf, String exportFilesPath);

	public List<ScheduleSimulatorBean> getSectorBasedVessel(String sectorCode);

	public ScheduleSimulatorBean add(ScheduleSimulatorBean vesselPerf);

	public List<ScheduleSimulatorBean> getList(int limit, int offset);

	public ScheduleSimulatorBean getEdit(String proformaname);

	public ScheduleSimulatorBean update(ScheduleSimulatorBean vesselPerf);

	public boolean delete(String proformaname);

	public ScheduleSimulatorResultBean gettimezone(ScheduleSimulatorBean vesselPerf);

	public ScheduleSimulatorResultBean gettimezonecal(ScheduleSimulatorBean vesselPerf);

	public ScheduleSimulatorResultBean gettimezone1(ScheduleSimulatorBean vesselPerf);

	public ScheduleSimulatorResultBean gettimezonecal1(ScheduleSimulatorBean vesselPerf);

	public void exportExcelsave(String proformaname, String exportFilesPath, String fileNme);

	public ScheduleSimulatorBean getbunkerrate(String vesselCode);

	public ScheduleSimulatorBean getautoincrement(String service);

	
	

}
