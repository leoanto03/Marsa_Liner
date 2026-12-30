package com.feedertech.salesmktg.transshiftbooking;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.feedertech.finance.invoice.InvoiceController;

@Controller
@RequestMapping(value = "app/transhiftbooking")
public class TransShiftBookingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceController.class);

	@Autowired
	private TransShiftBookingService transShiftBookingService;

}