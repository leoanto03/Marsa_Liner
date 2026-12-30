package com.feedertech.salesmktg.transshiftbooking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransShiftBookingServiceImpl implements TransShiftBookingService {

	@Autowired
	TransShiftBookingDAO objTransShiftBookingDAO;

}
