package com.feedertech.salesmktg.porttariffDetails;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelDAOImpl.Holiday;

public class PortTariffHolidayList {
	
	public static final DateTimeFormatter formatterWithTime = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	public static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public static final List<Holiday> HOLIDAYS_TT2500149 = Arrays.asList(
		    new Holiday(LocalDateTime.parse("30/04/2025 12:00", formatterWithTime), LocalDateTime.parse("02/05/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("21/05/2025 12:00", formatterWithTime), LocalDateTime.parse("23/05/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("25/09/2025 12:00", formatterWithTime), LocalDateTime.parse("27/09/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("13/10/2025 12:00", formatterWithTime), LocalDateTime.parse("15/10/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("29/11/2025 12:00", formatterWithTime), LocalDateTime.parse("01/12/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("25/06/2025 12:00", formatterWithTime), LocalDateTime.parse("27/06/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("28/03/2025 12:00", formatterWithTime), LocalDateTime.parse("30/03/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("29/03/2025 12:00", formatterWithTime), LocalDateTime.parse("31/03/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("30/03/2025 12:00", formatterWithTime), LocalDateTime.parse("01/04/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("31/03/2025 12:00", formatterWithTime), LocalDateTime.parse("02/04/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("01/04/2025 12:00", formatterWithTime), LocalDateTime.parse("03/04/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("02/04/2025 12:00", formatterWithTime), LocalDateTime.parse("04/04/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("03/04/2025 12:00", formatterWithTime), LocalDateTime.parse("05/04/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("04/04/2025 12:00", formatterWithTime), LocalDateTime.parse("06/04/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("04/06/2025 12:00", formatterWithTime), LocalDateTime.parse("06/06/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("05/06/2025 12:00", formatterWithTime), LocalDateTime.parse("07/06/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("06/06/2025 12:00", formatterWithTime), LocalDateTime.parse("08/06/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("07/06/2025 12:00", formatterWithTime), LocalDateTime.parse("09/06/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("08/06/2025 12:00", formatterWithTime), LocalDateTime.parse("10/06/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("09/06/2025 12:00", formatterWithTime), LocalDateTime.parse("11/06/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("10/06/2025 12:00", formatterWithTime), LocalDateTime.parse("12/06/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("11/06/2025 12:00", formatterWithTime), LocalDateTime.parse("13/06/2025 06:00", formatterWithTime)),
		    new Holiday(LocalDateTime.parse("12/06/2025 12:00", formatterWithTime), LocalDateTime.parse("14/06/2025 06:00", formatterWithTime)), new Holiday(LocalDateTime.parse("13/06/2025 12:00", formatterWithTime), LocalDateTime.parse("15/06/2025 06:00", formatterWithTime))
		);

}
