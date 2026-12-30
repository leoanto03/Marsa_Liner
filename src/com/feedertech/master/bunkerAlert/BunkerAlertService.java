package com.feedertech.master.bunkerAlert;

public interface BunkerAlertService {
	
	public boolean checkIsBunkerAcknowledged(String voyageId, String sectorId, String port, Integer portSequence) throws Exception;

	public void addBunkerPortAcknowledge(String voyageId, String sectorId, String port, Integer portSequence);

	public String getArrivalDateForPort(String voyageId, Integer portSequence);

	public String getAcknowledgeDate(String voyageId, String sectorId, String port, Integer portSequence);

}
