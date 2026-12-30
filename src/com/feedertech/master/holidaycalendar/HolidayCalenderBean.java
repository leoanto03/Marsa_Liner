package com.feedertech.master.holidaycalendar;

import java.util.List;
import java.util.Random;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "HOLIDAY_CALENDAR", formCode = "F3760")
public class HolidayCalenderBean {

	 
	private String activeFlag; 
	private String holidayId;
	private String fromDate;
	private String toDate;
	private String port;
	private String description;
	private String start;
	private String end;
	private String title;
	private String color;
	private String days;
	private String hours;
	private String minutes;
	private String tripDurn;
	private String filePath;
	private String officeFunction;
	private String option;
	private String modifiedDate;
	private String modifiedBy;
	private String bunkerId;
	
 
	public String getBunkerId() {
		return bunkerId;
	}


	public void setBunkerId(String bunkerId) {
		this.bunkerId = bunkerId;
	}


	@AuditLoggable(fieldName = "modified_date", displayName = "Modified Date")
	public String getModifiedDate() {
		return modifiedDate;
	}


	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	@AuditLoggable(fieldName = "modified_by", displayName = "Modified By")
	public String getModifiedBy() {
		return modifiedBy;
	}


	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	@AuditLoggable(fieldName = "option", displayName = "Option")

	public String getOption() {
		return option;
	}


	public void setOption(String option) {
		this.option = option;
	}

	@AuditLoggable(fieldName = "office_function", displayName = "Office Functioning")

	public String getOfficeFunction() {
		return officeFunction;
	}


	public void setOfficeFunction(String officeFunction) {
		this.officeFunction = officeFunction;
	}

	private String colorList[] = {"#f542d7"};

	public static String getRandomColor(String[] array) {
		int rnd = new Random().nextInt(array.length);
		return array[rnd];
	}
	
	
	public static List<HolidayCalenderBean> addColorAndDurationForDriver(List<HolidayCalenderBean> tripCal,boolean timeDisplay){
		HolidayCalenderBean cal = new HolidayCalenderBean();
		try{
			for (HolidayCalenderBean itr : tripCal) {
				if(itr.getActiveFlag().equals("N") && itr.getOfficeFunction().equals("N") && itr.getOption().equals("1")){
					itr.setColor("#FF0000"); 
				}else if(itr.getActiveFlag().equals("Y") && itr.getOfficeFunction().equals("N") && itr.getOption().equals("1")){
					itr.setColor("#42f560"); 
				}else if(itr.getActiveFlag().equals("N") && itr.getOfficeFunction().equals("Y") && itr.getOption().equals("1")){
					itr.setColor("#2a63bf"); 
				}else if(itr.getActiveFlag().equals("Y") && itr.getOfficeFunction().equals("Y") && itr.getOption().equals("1")){
					itr.setColor("#5a4583"); 
				}else if(itr.getActiveFlag().equals("Y") && itr.getOfficeFunction().equals("Y") && itr.getOption().equals("2")){
					itr.setColor("#FFAA33"); 
				}
				
				 if(timeDisplay){
					/* itr.setTripDurn(" - "+itr.getDays()+"D : "+itr.getHours()+"H : "+itr.getMinutes()+"M");
					 itr.setTitle("-"+itr.getTitle()+" "+itr.getTripDurn());*/
		            }else{
		            	itr.setTripDurn(" - "+itr.getDays()+"D");
		            	/*itr.setTitle(itr.getTitle()+" "+itr.getTripDurn());*/
		            	itr.setTitle(itr.getTitle());
		            }
				
				
				String s[] = itr.getStart().split(" ");
				String e[] = itr.getEnd().split(" ");
				itr.setStart(s[0]+"T"+"23:59:00");
				itr.setEnd(e[0]+"T"+"23:59:00");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return tripCal;
	}
	
	
	

	public String getFilePath() {
		return filePath;
	}


	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}


	public String getTripDurn() {
		return tripDurn;
	}


	public void setTripDurn(String tripDurn) {
		this.tripDurn = tripDurn;
	}


	public String getStart() {
		return start;
	}


	public void setStart(String start) {
		this.start = start;
	}


	public String getEnd() {
		return end;
	}


	public void setEnd(String end) {
		this.end = end;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	public String getDays() {
		return days;
	}


	public void setDays(String days) {
		this.days = days;
	}


	public String getHours() {
		return hours;
	}


	public void setHours(String hours) {
		this.hours = hours;
	}


	public String getMinutes() {
		return minutes;
	}


	public void setMinutes(String minutes) {
		this.minutes = minutes;
	}


	public String[] getColorList() {
		return colorList;
	}


	public void setColorList(String[] colorList) {
		this.colorList = colorList;
	}

	@AuditLoggable(fieldName = "holiday_id", displayName = "Holiday Id")

	public String getHolidayId() {
		return holidayId;
	}

	public void setHolidayId(String holidayId) {
		this.holidayId = holidayId;
	}
	
	@AuditLoggable(fieldName = "fromdate", displayName = "From Date")


	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	@AuditLoggable(fieldName = "todate", displayName = "To Date")

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	@AuditLoggable(fieldName = "port", displayName = "Port")

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	@AuditLoggable(fieldName = "description", displayName = "Description")

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	 
	@AuditLoggable(fieldName = "active_flag", displayName = "Port Functioning")

	public String getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(String activeFlag) {
		this.activeFlag = activeFlag;
	}
 
	 

}
