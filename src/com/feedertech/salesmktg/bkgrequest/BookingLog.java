package com.feedertech.salesmktg.bkgrequest;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;

@Component
public class BookingLog {

	public void logBookingHeader(Object[] headerParams, int sucessCode, UserLogDAO userlogDao, AuditLogDAO auditLogDao) {
		if (sucessCode != 0 && headerParams.length == 8) {
			BookingRequestHeader requestHeader = new BookingRequestHeader();
			requestHeader.setBookingRequestNo(checkNullValue((String) headerParams[0]));
			requestHeader.setVesselId(checkNullValue((String) headerParams[1]));
			requestHeader.setVoyageNo(checkNullValue((String) headerParams[2]));
			requestHeader.setSectorId(checkNullValue((String) headerParams[3]));
			requestHeader.setTranshipmentType(checkNullValue((String) headerParams[4]));
			requestHeader.setMode(checkNullValue((String) headerParams[5]));
			String userId = (String) headerParams[6];
			requestHeader.setMoves((int) headerParams[7]);

			UserLog userLog = userlogDao.userLogForInsert(requestHeader, requestHeader.getBookingRequestNo(), userId);
			auditLogDao.auditLogForInsert(requestHeader, userLog, null);
		}

	}

	public void logBookingDetail(Object[] detailParams, int sucessCode, UserLogDAO userlogDao, AuditLogDAO auditLogDao) {
		if (sucessCode != 0 && detailParams.length == 55) {
			BookingRequest bookingRequest = new BookingRequest();
			bookingRequest.setBookingDetailId(checkNullValue((String) detailParams[0]));
			bookingRequest.setMlo(checkNullValue((String) detailParams[2]));
			bookingRequest.setPol(checkNullValue((String) detailParams[3]));
			bookingRequest.setPod(checkNullValue((String) detailParams[4]));
			bookingRequest.setFpod(checkNullValue((String) detailParams[5]));
			bookingRequest.setSlot(checkNullValue((String) detailParams[6]));
			bookingRequest.setSubslotShortCode(checkNullValue((String) detailParams[7]));
			bookingRequest.setM20((int) detailParams[8]);
			bookingRequest.setM40((int) detailParams[9]);
			bookingRequest.setM45((int) detailParams[10]);
			bookingRequest.setD20((int) detailParams[11]);
			bookingRequest.setD40((int) detailParams[12]);
			bookingRequest.setD45((int) detailParams[13]);
			bookingRequest.setR20((int) detailParams[14]);
			bookingRequest.setR40((int) detailParams[15]);
			bookingRequest.setOog20((int) detailParams[16]);
			bookingRequest.setOog40((int) detailParams[17]);
			bookingRequest.setRi20((int) detailParams[18]);
			bookingRequest.setRi40((int) detailParams[19]);
			bookingRequest.setMh40((int) detailParams[20]);
			bookingRequest.setDh40((int) detailParams[21]);
			bookingRequest.setRh40((int) detailParams[22]);
			bookingRequest.setDi20((int) detailParams[23]);
			bookingRequest.setDi40((int) detailParams[24]);
			bookingRequest.setDi45((int) detailParams[25]);
			bookingRequest.setMi20((int) detailParams[26]);
			bookingRequest.setMi40((int) detailParams[27]);
			bookingRequest.setOdo20((int) detailParams[28]);
			bookingRequest.setOdo40((int) detailParams[29]);
			bookingRequest.setOogi20((int) detailParams[30]);
			bookingRequest.setOogi40((int) detailParams[31]);
			bookingRequest.setFlexi20((int) detailParams[32]);
			bookingRequest.setFlexi40((int) detailParams[33]);
			bookingRequest.setTotTues((int) detailParams[34]);
			bookingRequest.setWeight((double) detailParams[35]);
			bookingRequest.setOogsl((int) detailParams[36]);
			bookingRequest.setRemarks(checkNullValue((String) detailParams[37]));
	/*		bookingRequest.setWo((int) detailParams[33]);*/
			bookingRequest.setWo(checkNullValue((String) detailParams[38]));
			bookingRequest.setIm51_20((int) detailParams[39]);
			bookingRequest.setIm51_40((int) detailParams[40]);
			bookingRequest.setStack(checkNullValue((String) detailParams[41]));
			bookingRequest.setImCharge(checkNullValue((String) detailParams[42]));
			bookingRequest.setInvoiceTo(checkNullValue((String) detailParams[43]));
			bookingRequest.setShipment(checkNullValue((String) detailParams[44]));
			String userId = (String) detailParams[48];
			bookingRequest.setPolSequence(((BigDecimal) detailParams[49]).intValue());
			bookingRequest.setPodSequence(((BigDecimal) detailParams[50]).intValue());
			bookingRequest.setSpecial(checkNullValue((String) detailParams[52]));
			bookingRequest.setBillingTerms(checkNullValue((String) detailParams[54]));

			UserLog userLog = userlogDao.userLogForInsert(bookingRequest, bookingRequest.getBookingDetailId(), userId);
			auditLogDao.auditLogForInsert(bookingRequest, userLog, null);
		}
	}
	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value==null || value.isEmpty() || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
			return t;
		}

		return value;
	}
	public void bookingRequestResultUpdate(List<BookingRequest> bookList, Object[] detailParams, int sucessCode, UserLogDAO userlogDao,
			AuditLogDAO auditLogDao) {
		if ((sucessCode != 0) && (detailParams.length == 53)) {
			BookingRequest bookingRequest = new BookingRequest();
			bookingRequest.setMlo(checkNullValue((String) detailParams[0]));
			bookingRequest.setPol(String.valueOf(((BigDecimal) detailParams[44]).intValue()) + "-" + (String) detailParams[1]);
			bookingRequest.setPod(String.valueOf(((BigDecimal) detailParams[45]).intValue()) + "-" + (String) detailParams[2]);
			bookingRequest.setSlot(checkNullValue((String) detailParams[3]));
			bookingRequest.setSubslotShortCode(checkNullValue(((String) detailParams[4])));
			bookingRequest.setFpod(checkNullValue((String) detailParams[5]));
			bookingRequest.setM20((int) detailParams[6]);
			bookingRequest.setM40((int) detailParams[7]);
			bookingRequest.setM45((int) detailParams[8]);
			bookingRequest.setD20((int) detailParams[9]);
			bookingRequest.setD40((int) detailParams[10]);
			bookingRequest.setD45((int) detailParams[11]);
			bookingRequest.setR20((int) detailParams[12]);
			bookingRequest.setR40((int) detailParams[13]);
			bookingRequest.setOog20((int) detailParams[14]);
			bookingRequest.setOog40((int) detailParams[15]);
			bookingRequest.setRi20((int) detailParams[16]);
			bookingRequest.setRi40((int) detailParams[17]);
			bookingRequest.setMh40((int) detailParams[18]);
			bookingRequest.setDh40((int) detailParams[19]);
			bookingRequest.setRh40((int) detailParams[20]);
			bookingRequest.setDi20((int) detailParams[21]);
			bookingRequest.setDi40((int) detailParams[22]);
			bookingRequest.setDi45((int) detailParams[23]);
			bookingRequest.setMi20((int) detailParams[24]);
			bookingRequest.setMi40((int) detailParams[25]);
			bookingRequest.setOdo20((int) detailParams[26]);
			bookingRequest.setOdo40((int) detailParams[27]);
			bookingRequest.setOogi20((int) detailParams[28]);
			bookingRequest.setOogi40((int) detailParams[29]);
			bookingRequest.setFlexi20((int) detailParams[30]);
			bookingRequest.setFlexi40((int) detailParams[31]);
			bookingRequest.setTotTues((int) detailParams[32]);
			bookingRequest.setWeight((double) detailParams[33]);
			bookingRequest.setOogsl((int) detailParams[34]);
			bookingRequest.setRemarks((String) detailParams[35]);
			bookingRequest.setWo( ((String) detailParams[36]));
			bookingRequest.setIm51_20((int) detailParams[37]);
			bookingRequest.setIm51_40((int) detailParams[38]);
			bookingRequest.setStackCode(checkNullValue((String) detailParams[39]));
			bookingRequest.setImCharge(checkNullValue((String) detailParams[40]));
			if (detailParams[41] !=null && (checkNullValue((String) detailParams[41]).length() > 0)) {
				bookingRequest.setInvoiceTo(checkNullValue(((String) detailParams[41]).replace(".", "")));
			}
			bookingRequest.setShipment(checkNullValue((String) detailParams[42]));
			bookingRequest.setPolSequence(((BigDecimal) detailParams[44]).intValue());
			bookingRequest.setPodSequence(((BigDecimal) detailParams[45]).intValue());
			bookingRequest.setSpecial(checkNullValue((String) detailParams[46]));
			String userId = (String) detailParams[47];
			bookingRequest.setBillingTerms(checkNullValue((String) detailParams[50]));
			bookingRequest.setBookingDetailId(checkNullValue(String.valueOf(detailParams[52])));

			int index = bookList.indexOf(bookingRequest);
			if (index > -1) {
				UserLog userLog = userlogDao.userLogForUpdate(bookList.get(index), bookingRequest, bookingRequest.getBookingDetailId(), userId);
				auditLogDao.auditLogForUpdate(bookList.get(index), bookingRequest, userLog, null);
			}
		}
	}
}
