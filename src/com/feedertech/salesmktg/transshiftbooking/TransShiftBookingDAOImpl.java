package com.feedertech.salesmktg.transshiftbooking;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TransShiftBookingDAOImpl implements TransShiftBookingDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransShiftBookingDAOImpl.class);

	@Autowired
	DataSource dataSource;

}