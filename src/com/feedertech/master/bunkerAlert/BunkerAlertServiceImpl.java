package com.feedertech.master.bunkerAlert;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BunkerAlertServiceImpl implements BunkerAlertService {
	
	@Autowired
	private BunkerAlertDao bunkerAlertDao;

	@Override
	public boolean checkIsBunkerAcknowledged(String voyageId, String sectorId, String port, Integer portSequence) throws Exception {
		return bunkerAlertDao.checkIsBunkerAcknowledged(voyageId, sectorId, port, portSequence);
	}

	@Override
	public void addBunkerPortAcknowledge(String voyageId, String sectorId, String port, Integer portSequence) {
		bunkerAlertDao.addBunkerPortAcknowledge(voyageId, sectorId, port, portSequence);
	}

	@Override
	public String getArrivalDateForPort(String voyageId, Integer portSequence) {
		return bunkerAlertDao.getArrivalDateForPort(voyageId, portSequence);
	}

	@Override
	public String getAcknowledgeDate(String voyageId, String sectorId, String port, Integer portSequence) {
		return bunkerAlertDao.getAcknowledgeDate(voyageId, sectorId, port, portSequence);
	}

}
