package com.feedertech.master.bunkerAlert;

import java.sql.Types;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BunkerAlertDaoImpl implements BunkerAlertDao{
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public boolean checkIsBunkerAcknowledged(String voyageId, String sectorId, String port, Integer portSequence) throws Exception{
		boolean isAcknowledged = false;
		try {
			// isAcknowledged = jdbcTemplate.queryForObject(BunkerAlertQueryUtil.IS_BUNKER_ACKNOWLEDGED, new Object[] {voyageId, sectorId, port, portSequence}, new BeanPropertyRowMapper<>(Boolean.class));
			isAcknowledged = jdbcTemplate.queryForObject(BunkerAlertQueryUtil.IS_BUNKER_ACKNOWLEDGED, new Object[] {voyageId, sectorId, port, portSequence}, Boolean.class);

		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ADDED LOG : Error while getting acknowledge info");
			throw e;
		}
		return isAcknowledged;
	}

	@Override
	public void addBunkerPortAcknowledge(String voyageId, String sectorId, String port, Integer portSequence) {
		try {
			jdbcTemplate.update(BunkerAlertQueryUtil.ADD_BUNKER_PORT_ACKNOWLEDGE, new Object[] {voyageId, sectorId, port, portSequence, "rob"}, new int[] {Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR});
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ADDED LOG : Error while adding acknowledge info");
			throw e;
		}
	}

	@Override
	public String getArrivalDateForPort(String voyageId, Integer portSequence) {
		String arrivalDate = "";
		try {
			arrivalDate = jdbcTemplate.queryForObject(BunkerAlertQueryUtil.GET_ARRIVAL_DATE_FOR_PORT, new Object[] {voyageId, portSequence}, String.class);
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ADDED LOG : Error while getting arrival date information");
			throw e;
		}
		return arrivalDate;
	}

	@Override
	public String getAcknowledgeDate(String voyageId, String sectorId, String port, Integer portSequence) {
		String acknowledgeDate = "";
		try {
			acknowledgeDate = jdbcTemplate.queryForObject(BunkerAlertQueryUtil.GET_ACKNOWLEDGE_DATE, new Object[] {voyageId, sectorId, port, portSequence}, String.class);
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("ADDED LOG : Error while getting acknowledge date information");
			throw e;
		}
		return acknowledgeDate;
	}

}
