package com.feedertech.operation.report.schedulesimulator;

import java.util.List;

public interface ScheduleSimulatorDAO {

	ScheduleSimulatorResultBean search(ScheduleSimulatorBean vesselPerf);

	List<ScheduleSimulatorBean> getSectorBasedVessel(String sectorCode);

	ScheduleSimulatorBean add(ScheduleSimulatorBean vesselPerf);

	List<ScheduleSimulatorBean> add(int limit, int offset);

	ScheduleSimulatorBean getEdit(String proformaname);

	ScheduleSimulatorBean update(ScheduleSimulatorBean vesselPerf);

	boolean delete(String proformaname);

	ScheduleSimulatorResultBean gettimezone(ScheduleSimulatorBean vesselPerf);

	ScheduleSimulatorResultBean gettimezonecal(ScheduleSimulatorBean vesselPerf);

	ScheduleSimulatorResultBean gettimezone1(ScheduleSimulatorBean vesselPerf);

	ScheduleSimulatorResultBean gettimezonecal1(ScheduleSimulatorBean vesselPerf);

	ScheduleSimulatorBean getbunkerrate(String vesselCode);

	ScheduleSimulatorBean getautoincrement(String service);





	

	
}
