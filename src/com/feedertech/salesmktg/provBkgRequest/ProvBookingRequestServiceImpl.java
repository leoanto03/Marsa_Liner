package com.feedertech.salesmktg.provBkgRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.EnumUtils;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bkgrequest.BookingConstants;
import com.feedertech.salesmktg.bkgrequest.BookingFilterBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDTO;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingDAO;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingHeader;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingResultBean;

@Service
public class ProvBookingRequestServiceImpl implements ProvBookingRequestService {

	@Autowired
	ProvBookingRequestDAO provBookingRequestDAO;

	@Autowired
	TranshipmentBookingDAO transhipmentDAO;

	@Override
	public List<ProvBookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return provBookingRequestDAO.getBookingRequestList(limit, offset, formCode, userId, userDetails.isAgent(), userDetails.getUserPortStr());
	}

	@Transactional
	@Override
	public ProvBookingRequestResultBean addBookingRequest(ProvBookingRequestDTO bookingRequestData) throws Exception {
		ProvBookingRequestResultBean objRequestResultBean = new ProvBookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean errorFlag = false;
		try {
			objRequestResultBean = getValidationRules(bookingRequestData);
			errorFlag = objRequestResultBean.isSuccess();
			if (errorFlag) {
				String bookingRequestNo = provBookingRequestDAO.getBookingId(bookingRequestData.getBookingRequestHeader().getVesselId(),
						bookingRequestData.getBookingRequestHeader().getVoyageNo());

				if (StringUtils.isEmpty(bookingRequestNo)) {
					objRequestResultBean = provBookingRequestDAO.addBookingRequest(bookingRequestData, userDetails.isAgent(),
							userDetails.getUserPortStr());
					objRequestResultBean.setSuccess(true);
				} else {
					bookingRequestData.getBookingRequestHeader().setBookingRequestNo(bookingRequestNo);
					objRequestResultBean.setSuccess(provBookingRequestDAO.updateBookingRequest(bookingRequestData));
					}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objRequestResultBean;
	}

	
	
	@Override
	@Transactional
	public boolean deleteBookingRequest(String bookingDetailId, String bookingRequestId) throws Exception {
		return provBookingRequestDAO.deleteBookingRequest(bookingDetailId, bookingRequestId);
	}

	@Override
	public ProvBookingRequestResultBean getvessel(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getvessel(formCode, userDetails.getUserId());
	}
	@Override
	public List getslot() {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getslot();
	}

	@Override
	public ProvBookingRequestResultBean getvoyage(String vesselId) {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getvoyage(vesselId);
	}

	@Override
	public List getpol(String voyageNo, boolean isAgent, String portList) {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getpol(voyageNo, isAgent, portList);
	}

	

	@Override
	public List getmlo() {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getmlo();
	}

	@Override
	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception {
		return provBookingRequestDAO.fetchvesselcapacity(pol, pod, voyageId);
	}

	@Override
	public List getstack() {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getstack();
	}

	@Override
	public List fetchpayerCode(String mloShortName) {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.fetchpayerCode(mloShortName);
	}

	@Override
	public ProvBookingRequestResultBean getMoves(ProvMovesBean movesObj) {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getMoves(movesObj);

	}

	@Override
	public String uploadFile(MultipartFile file, String actionFlag) {
		String alertMsg = "";
		boolean isOverWriteable = false;
		boolean isDeleted = false;
		try {

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			ProvBookingRequestHeader objBookingRequestHeader = new ProvBookingRequestHeader();
			String veselCode = "";
			String voyageCode = "";
			String sectorCode = "";
			HSSFRow vesselcode = (HSSFRow) sheet.getRow(0);
			Cell vesselcodecel = vesselcode.getCell(2);
			if (vesselcodecel == null) {
				alertMsg = "Vessel is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (vesselcodecel.getCellType() == 1) {
				veselCode = checkNullValue(vesselcodecel.getStringCellValue()).trim();
			} else if (vesselcodecel.getCellType() == 0) {
				alertMsg = "Vessel Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Vessel  Format is Wrong. Excel file cannot be uploaded.";
				System.out.println(alertMsg);
				return alertMsg;
			}
			HSSFRow voyagecode = (HSSFRow) sheet.getRow(1);
			Cell voyagecodecel = voyagecode.getCell(2);
			if (voyagecodecel == null) {
				alertMsg = "Voyage is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (voyagecodecel.getCellType() == 1) {
				voyageCode = checkNullValue(voyagecodecel.getStringCellValue()).trim();
			} else if (vesselcodecel.getCellType() == 0) {
				alertMsg = "Voyage Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Voyage  Format is Wrong. Excel file cannot be uploaded.";
				System.out.println(alertMsg);
				return alertMsg;
			}

			HSSFRow sectorcode = (HSSFRow) sheet.getRow(2);
			Cell sectorcodecel = sectorcode.getCell(2);
			if (sectorcodecel == null) {
				alertMsg = "Sector is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (sectorcodecel.getCellType() == 1) {
				sectorCode = checkNullValue(sectorcodecel.getStringCellValue()).trim();
			} else if (sectorcodecel.getCellType() == 0) {
				alertMsg = "Sector Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Sector  Format is Wrong. Excel file cannot be uploaded.";
				System.out.println(alertMsg);
				return alertMsg;
			}

			if (!provBookingRequestDAO.checkVslVoySer(veselCode, voyageCode, sectorCode)) {
				alertMsg = "Please check Vessel, Voyage and Service for validity and combination";
				return alertMsg;
			}

			objBookingRequestHeader.setVesselId(veselCode);
			objBookingRequestHeader.setVoyageNo(voyageCode);
			objBookingRequestHeader.setSectorId(sectorCode);

			HashMap<String, String> mloMap = new HashMap<>();
			HashMap<String, String> stackmap = new HashMap<>();
			HashMap<String, String> portmap = new HashMap<>();
			HashMap<String, String> seqmap = new HashMap<>();
			HashMap<String, String> portseqmap = new HashMap<>();
			HashMap<String, String> podPortmap = new HashMap<>();
			HashMap<String, String> podSeqmap = new HashMap<>();
			HashMap<String, String> podPortseqmap = new HashMap<>();
			HashMap<String, String> slot = new HashMap<>();
			List<HashMap<String, String>> polList = new ArrayList<>();
			List<HashMap<String, String>> podList = new ArrayList<>();
			mloMap = provBookingRequestDAO.getCustomer();
			stackmap = provBookingRequestDAO.getStack();
			polList = provBookingRequestDAO.getPort(veselCode, voyageCode);
			podList = provBookingRequestDAO.getPodPort(veselCode, voyageCode);
			if (polList.size() > 0) {
				portmap = polList.get(0);
				seqmap = polList.get(1);
				portseqmap = polList.get(2);
			}
			if (podList.size() > 0) {
				podPortmap = podList.get(0);
				podSeqmap = podList.get(1);
				podPortseqmap = podList.get(2);
			}
			slot = provBookingRequestDAO.getSlot();
			List<ProvBookingRequest> detailList = new ArrayList<>();
			for (int rowCount = 5; rowCount <= sheet.getLastRowNum(); rowCount++) {
				ProvBookingRequest bean = new ProvBookingRequest();
				HSSFRow row = (HSSFRow) sheet.getRow(rowCount);

				int rownnum = rowCount + 1;
				if (row != null) {

					Cell mlocell = row.getCell(0);

					if (mlocell == null) {
						alertMsg = "MLO is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (mlocell.getCellType() == 1) {
						String mlo = checkNullValue(mlocell.getStringCellValue()).trim();
						if (checkNullValue(mloMap.get(mlo)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + mlo + " MLO not in system");
							sb.append("<br>");
						}

						bean.setMlo(mlo);

					} else if (mlocell.getCellType() == 0) {
						alertMsg = "MLO Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "MLO  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					String polseq = "";
					String pol = "";
					Cell polcell = row.getCell(2);

					if (polcell == null) {
						alertMsg = "POL is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (polcell.getCellType() == 1) {
						pol = checkNullValue(polcell.getStringCellValue()).trim();
						if (checkNullValue(portmap.get(pol)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + pol + " POL not in system");
							sb.append("<br>");
						}

						bean.setPol(pol);

					} else if (polcell.getCellType() == 0) {
						alertMsg = "POL Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "POL  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell polseqcell = row.getCell(3);

					if (polseqcell == null) {
						alertMsg = "POL SEQ is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (polseqcell.getCellType() == 1) {
						polseq = checkNullValue(polseqcell.getStringCellValue()).trim();
						if (checkNullValue(seqmap.get(polseq)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + polseq + " POL SEQ not in system");
							sb.append("<br>");
						}

						bean.setPolSequence(Integer.parseInt(polseq));

					} else if (polseqcell.getCellType() == 0) {

						polseq = getDoubleValue(String.valueOf(polseqcell.getNumericCellValue()));
						if (checkNullValue(seqmap.get(polseq)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + polseq + " POL SEQ not in system");
							sb.append("<br>");
						}

						bean.setPolSequence(Integer.parseInt(polseq));

					} else {
						alertMsg = "POL SEQ  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					if (!pol.isEmpty() && !polseq.isEmpty()) {

						if (!checkNullValue(portseqmap.get(polseq)).trim().equalsIgnoreCase(pol.trim())) {
							sb.append("Row " + rownnum + "-" + pol + " Port Seq " + polseq + " is Wrong");
							sb.append("<br>");
						}

					}

					String podseq = "";
					String pod = "";
					Cell podcell = row.getCell(4);

					if (podcell == null) {
						alertMsg = "POD is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (podcell.getCellType() == 1) {
						pod = checkNullValue(podcell.getStringCellValue()).trim();
						if (checkNullValue(podPortmap.get(pod)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + pod + " POD not in system");
							sb.append("<br>");
						}

						bean.setPod(pod);

					} else if (podcell.getCellType() == 0) {
						alertMsg = "POD Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "POD  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell podseqcell = row.getCell(5);

					if (podseqcell == null) {
						alertMsg = "POD SEQ is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (podseqcell.getCellType() == 1) {

						podseq = getDoubleValue(checkNullValue(podseqcell.getStringCellValue()).trim());
						System.out.println(seqmap + "--" + podseq);
						if (checkNullValue(seqmap.get(podseq.trim())).isEmpty()) {
							sb.append("Row " + rownnum + "-" + podseq + " POD SEQ not in system");
							sb.append("<br>");
						}

						bean.setPodSequence(Integer.parseInt(podseq));

					} else if (podseqcell.getCellType() == 0) {

						podseq = getDoubleValue(String.valueOf(podseqcell.getNumericCellValue()));
						System.out.println(seqmap + "--" + podseq);
						if (checkNullValue(seqmap.get(podseq.trim())).isEmpty()) {
							sb.append("Row " + rownnum + "-" + podseq + " POL SEQ not in system");
							sb.append("<br>");
						}

						bean.setPodSequence(Integer.parseInt(podseq));
					} else {
						alertMsg = "POD SEQ  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (!pod.isEmpty() && !podseq.isEmpty()) {

						if (!checkNullValue(portseqmap.get(podseq)).trim().equalsIgnoreCase(pod.trim())) {
							sb.append("Row " + rownnum + "-" + pod + " Port Seq " + podseq + " is Wrong");
							sb.append("<br>");
						}

					}

					// POL SEQUENCE GREATER THAN POD VALIDATION
					if (!polseq.isEmpty() && !podseq.isEmpty()) {
						if (Integer.parseInt(polseq) > Integer.parseInt(podseq)) {
							sb.append("Row " + rownnum + "-" + pol + " Seq Shouldn't Greater than " + pod + " Seq");
							sb.append("<br>");
						}
					}

					Cell fpodcell = row.getCell(6);
					System.out.println();
					if (fpodcell == null) {
					} else if (fpodcell.getCellType() == 1) {
						String fpod = checkNullValue(fpodcell.getStringCellValue()).trim();

						bean.setFpod(fpod);

					} else if (fpodcell.getCellType() == 0) {
						alertMsg = "FPOD Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "FPOD  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell slotcell = row.getCell(7);
					if (slotcell == null) {
						alertMsg = "SLOT is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (slotcell.getCellType() == 1) {
						String slotname = checkNullValue(slotcell.getStringCellValue()).trim();

						if (checkNullValue(slot.get(slotname)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + slotname + " Slot not in system");
							sb.append("<br>");
						}

						bean.setSlot(slotname);

					} else if (slotcell.getCellType() == 0) {
						alertMsg = "SLOT Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "SLOT  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					if (checkNullValue(bean.getSlot()).equals("MARSALINER") || checkNullValue(bean.getSlot()).equalsIgnoreCase("MARSALINER")) {
						sb.append("Row " + rownnum + "-" + "MARSALINER Booking not allow to uplaod");
						sb.append("<br>");
					}
					Cell stackcell = row.getCell(1);

					if (stackcell == null
							&& ((checkNullValue(pol).trim().equalsIgnoreCase("JAL") || checkNullValue(pol).trim().equalsIgnoreCase("JEB") || checkNullValue(
									pol).trim().equalsIgnoreCase("JA3")) && checkNullValue(bean.getSlot()).trim().equalsIgnoreCase("MARSALINER"))) {
						alertMsg = "STACK is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (stackcell.getCellType() == 1) {
						String stack = checkNullValue(stackcell.getStringCellValue()).trim();

						if (stack.indexOf(",") != -1) {
							String[] stackarr = stack.split(",");
							for (int i = 0; i < stackarr.length; i++) {
								if (checkNullValue(stackmap.get(stackarr[i])).isEmpty()) {
									sb.append("Row " + rownnum + "-" + stackarr[i] + " STACK not in system");
								}
							}
						} else {
							if (checkNullValue(stackmap.get(stack)).isEmpty()) {
								sb.append("Row " + rownnum + "-" + stack + " STACK not in system");
							}
						}
						bean.setStack(stack);

					} else if (stackcell.getCellType() == 0) {
						alertMsg = "STACK Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "STACK  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					Cell subslotcell = row.getCell(8);

					if (subslotcell == null) {

					} else if (subslotcell.getCellType() == 1) {
						String subslotname = checkNullValue(subslotcell.getStringCellValue()).trim();

						if (checkNullValue(slot.get(subslotname)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + subslotname + " Slot not in system");
							sb.append("<br>");
						}

						bean.setSubslotShortCode(subslotname);

					} else if (subslotcell.getCellType() == 0) {
						alertMsg = "SUB SLOT Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "SUB SLOT  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell m20cell = row.getCell(9);

					if (m20cell == null) {
						bean.setM20(0);
					} else if (m20cell.getCellType() == 1) {
						bean.setM20(Integer.parseInt(m20cell.getStringCellValue()));
					} else if (m20cell.getCellType() == 0) {
						bean.setM20((int) m20cell.getNumericCellValue());
					} else {
						alertMsg = "M20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell m40cell = row.getCell(10);

					if (m40cell == null) {
						bean.setM40(0);
					} else if (m40cell.getCellType() == 1) {
						bean.setM40(Integer.parseInt(m40cell.getStringCellValue()));
					} else if (m40cell.getCellType() == 0) {
						bean.setM40((int) m40cell.getNumericCellValue());
					} else {
						alertMsg = "M40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell m45cell = row.getCell(11);

					if (m45cell == null) {
						bean.setM45(0);
					} else if (m45cell.getCellType() == 1) {
						bean.setM45(Integer.parseInt(m45cell.getStringCellValue()));
					} else if (m45cell.getCellType() == 0) {
						bean.setM45((int) m45cell.getNumericCellValue());
					} else {
						alertMsg = "M45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d20cell = row.getCell(12);

					if (d20cell == null) {
						bean.setD20(0);
					} else if (d20cell.getCellType() == 1) {
						bean.setD20(Integer.parseInt(d20cell.getStringCellValue()));
					} else if (d20cell.getCellType() == 0) {
						bean.setD20((int) d20cell.getNumericCellValue());
					} else {
						alertMsg = "D20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d40cell = row.getCell(13);

					if (d40cell == null) {
						bean.setD40(0);
					} else if (d40cell.getCellType() == 1) {
						bean.setD40(Integer.parseInt(d40cell.getStringCellValue()));
					} else if (d40cell.getCellType() == 0) {
						bean.setD40((int) d40cell.getNumericCellValue());
					} else {
						alertMsg = "D40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d45cell = row.getCell(14);

					if (d45cell == null) {
						bean.setD45(0);
					} else if (d45cell.getCellType() == 1) {
						bean.setD45(Integer.parseInt(d45cell.getStringCellValue()));
					} else if (d45cell.getCellType() == 0) {
						bean.setD45((int) d45cell.getNumericCellValue());
					} else {
						alertMsg = "D45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell r20cell = row.getCell(15);

					if (r20cell == null) {
						bean.setR20(0);
					} else if (r20cell.getCellType() == 1) {
						bean.setR20(Integer.parseInt(r20cell.getStringCellValue()));
					} else if (r20cell.getCellType() == 0) {
						bean.setR20((int) r20cell.getNumericCellValue());
					} else {
						alertMsg = "R20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell r40cell = row.getCell(16);

					if (r40cell == null) {
						bean.setR40(0);
					} else if (r40cell.getCellType() == 1) {
						bean.setR40(Integer.parseInt(r40cell.getStringCellValue()));
					} else if (r40cell.getCellType() == 0) {
						bean.setR40((int) r40cell.getNumericCellValue());
					} else {
						alertMsg = "R40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell oog20cell = row.getCell(17);

					if (oog20cell == null) {
						bean.setOog20(0);
					} else if (oog20cell.getCellType() == 1) {
						bean.setOog20(Integer.parseInt(oog20cell.getStringCellValue()));
					} else if (oog20cell.getCellType() == 0) {
						bean.setOog20((int) oog20cell.getNumericCellValue());
					} else {
						alertMsg = "OOG20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell oog40cell = row.getCell(18);

					if (oog40cell == null) {
						bean.setOog40(0);
					} else if (oog40cell.getCellType() == 1) {
						bean.setOog40(Integer.parseInt(oog40cell.getStringCellValue()));
					} else if (oog40cell.getCellType() == 0) {
						bean.setOog40((int) oog40cell.getNumericCellValue());
					} else {
						alertMsg = "OOG40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell ri20cell = row.getCell(19);

					if (ri20cell == null) {
						bean.setRi20(0);
					} else if (ri20cell.getCellType() == 1) {
						bean.setRi20(Integer.parseInt(ri20cell.getStringCellValue()));
					} else if (ri20cell.getCellType() == 0) {
						bean.setRi20((int) ri20cell.getNumericCellValue());
					} else {
						alertMsg = "RI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell ri40cell = row.getCell(20);

					if (ri40cell == null) {
						bean.setRi40(0);
					} else if (ri40cell.getCellType() == 1) {
						bean.setRi40(Integer.parseInt(ri40cell.getStringCellValue()));
					} else if (ri40cell.getCellType() == 0) {
						bean.setRi40((int) ri40cell.getNumericCellValue());
					} else {
						alertMsg = "RI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell mh40cell = row.getCell(21);

					if (mh40cell == null) {
						bean.setMh40(0);
					} else if (mh40cell.getCellType() == 1) {
						bean.setMh40(Integer.parseInt(mh40cell.getStringCellValue()));
					} else if (mh40cell.getCellType() == 0) {
						bean.setMh40((int) mh40cell.getNumericCellValue());
					} else {
						alertMsg = "MH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell dh40cell = row.getCell(22);

					if (dh40cell == null) {
						bean.setDh40(0);
					} else if (dh40cell.getCellType() == 1) {
						bean.setDh40(Integer.parseInt(dh40cell.getStringCellValue()));
					} else if (dh40cell.getCellType() == 0) {
						bean.setDh40((int) dh40cell.getNumericCellValue());
					} else {
						alertMsg = "DH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell rh40cell = row.getCell(23);

					if (rh40cell == null) {
						bean.setDh40(0);
					} else if (rh40cell.getCellType() == 1) {
						bean.setRh40(Integer.parseInt(rh40cell.getStringCellValue()));
					} else if (rh40cell.getCellType() == 0) {
						bean.setRh40((int) rh40cell.getNumericCellValue());
					} else {
						alertMsg = "RH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell di20cell = row.getCell(24);

					if (di20cell == null) {
						bean.setDi20(0);
					} else if (di20cell.getCellType() == 1) {
						bean.setDi20(Integer.parseInt(di20cell.getStringCellValue()));
					} else if (dh40cell.getCellType() == 0) {
						bean.setDi20((int) di20cell.getNumericCellValue());
					} else {
						alertMsg = "DI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell di40cell = row.getCell(25);

					if (di40cell == null) {
						bean.setDi40(0);
					} else if (di40cell.getCellType() == 1) {
						bean.setDi40(Integer.parseInt(di40cell.getStringCellValue()));
					} else if (di40cell.getCellType() == 0) {
						bean.setDi40((int) di40cell.getNumericCellValue());
					} else {
						alertMsg = "DI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell mi20cell = row.getCell(26);

					if (mi20cell == null) {
						bean.setMi20(0);
					} else if (mi20cell.getCellType() == 1) {
						bean.setMi20(Integer.parseInt(mi20cell.getStringCellValue()));
					} else if (dh40cell.getCellType() == 0) {
						bean.setMi20((int) mi20cell.getNumericCellValue());
					} else {
						alertMsg = "MI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell mi40cell = row.getCell(27);

					if (mi40cell == null) {
						bean.setMi40(0);
					} else if (mi40cell.getCellType() == 1) {
						bean.setMi40(Integer.parseInt(mi40cell.getStringCellValue()));
					} else if (mi40cell.getCellType() == 0) {
						bean.setMi40((int) mi40cell.getNumericCellValue());
					} else {
						alertMsg = "MI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell flexi20 = row.getCell(28);

					if (flexi20 == null) {
						bean.setFlexi20(0);
					} else if (flexi20.getCellType() == 1) {
						bean.setFlexi20(Integer.parseInt(flexi20.getStringCellValue()));
					} else if (flexi20.getCellType() == 0) {
						bean.setFlexi20((int) flexi20.getNumericCellValue());
					} else {
						alertMsg = "FLEXI_20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell flexi40 = row.getCell(29);

					if (flexi40 == null) {
						bean.setFlexi40(0);
					} else if (flexi40.getCellType() == 1) {
						bean.setFlexi40(Integer.parseInt(flexi40.getStringCellValue()));
					} else if (flexi40.getCellType() == 0) {
						bean.setFlexi40((int) flexi40.getNumericCellValue());
					} else {
						alertMsg = "FLEXI_40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell im51_20cell = row.getCell(30);
					// bean.setIm51(0);
					if (im51_20cell == null) {
						bean.setIm51_20(0);
					} else if (im51_20cell.getCellType() == 1) {
						bean.setIm51_20(Integer.parseInt(im51_20cell.getStringCellValue()));
					} else if (im51_20cell.getCellType() == 0) {
						bean.setIm51_20((int) im51_20cell.getNumericCellValue());
					} else {
						alertMsg = "IM51_20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell im51_40cell = row.getCell(31);
					// bean.setIm51(0);
					if (im51_40cell == null) {
						bean.setIm51_40(0);
					} else if (im51_40cell.getCellType() == 1) {
						bean.setIm51_40(Integer.parseInt(im51_40cell.getStringCellValue()));
					} else if (im51_40cell.getCellType() == 0) {
						bean.setIm51_40((int) im51_40cell.getNumericCellValue());
					} else {
						alertMsg = "IM51_40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell weightcell = row.getCell(33);
					if (weightcell == null) {
					} else if (weightcell.getCellType() == 1) {
						bean.setWeight(Integer.parseInt(weightcell.getStringCellValue()));
					} else if (weightcell.getCellType() == 0) {
						bean.setWeight((int) weightcell.getNumericCellValue());
					} else {
						alertMsg = "Weight  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					if ("HAP".equalsIgnoreCase(bean.getMlo()) && (bean.getWeight() == 0 || weightcell == null)) {
						alertMsg = "Weight is Empty for HAP Customer. Excel file cannot be uploaded.";
					}

					Cell slotlosscell = row.getCell(34);
					if (slotlosscell == null) {
						bean.setOogsl(0);
					} else if (slotlosscell.getCellType() == 1) {
						bean.setOogsl(Integer.parseInt(slotlosscell.getStringCellValue()));
					} else if (slotlosscell.getCellType() == 0) {
						bean.setOogsl((int) slotlosscell.getNumericCellValue());
					} else {
						alertMsg = "SLOT LOSS  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell remarkscell = row.getCell(35);
					if (remarkscell == null) {
					} else if (remarkscell.getCellType() == 1) {
						bean.setRemarks(checkNullValue(remarkscell.getStringCellValue()));
					} else if (remarkscell.getCellType() == 0) {
						alertMsg = "Remarks  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Remarks  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell wocell = row.getCell(36);
					if (wocell == null) {
					} else if (wocell.getCellType() == 1) {
						bean.setWo((checkNullValue(wocell.getStringCellValue())));
					} else if (wocell.getCellType() == 0) {
						bean.setWo(wocell.getStringCellValue());
					} else {
						alertMsg = "WO Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell invoiceTocell = row.getCell(37);
					if (invoiceTocell == null) {
					} else if (invoiceTocell.getCellType() == 1) {
						bean.setInvoiceTo(checkNullValue(invoiceTocell.getStringCellValue()));
					} else if (invoiceTocell.getCellType() == 0) {
						alertMsg = "INVOICE TO  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "INVOICE TO   Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell imchargeCell = row.getCell(38);
					if (imchargeCell == null) {
					} else if (imchargeCell.getCellType() == 1) {
						bean.setImCharge(checkNullValue(imchargeCell.getStringCellValue()));
					} else if (imchargeCell.getCellType() == 0) {
						alertMsg = "IM CHARGE Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "IM CHARGE  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell shipmentCell = row.getCell(39);
					if (shipmentCell == null) {
					} else if (shipmentCell.getCellType() == 1) {
						bean.setShipment(checkNullValue(shipmentCell.getStringCellValue()));
					} else if (shipmentCell.getCellType() == 0) {
						alertMsg = "SHIPMENT Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "SHIPMENT Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell specialCell = row.getCell(40);
					if (specialCell == null) {
					} else if (specialCell.getCellType() == 1) {
						bean.setSpecial(checkNullValue(specialCell.getStringCellValue()));
					} else if (specialCell.getCellType() == 0) {
						alertMsg = "SPECIAL Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "SPECIAL Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					detailList.add(bean);
				}

				objBookingRequestHeader.setDetailData(detailList);
			}

			if (sb.toString().isEmpty()) {

				for (int i = 0; i < detailList.size(); i++) {
					ProvBookingRequest req = detailList.get(i);
					if (checkNullValue(req.getSlot()).trim().equalsIgnoreCase("MARSALINER")
							&& (checkNullValue(req.getPol()).trim().equalsIgnoreCase("JAL")
									|| checkNullValue(req.getPol()).trim().equalsIgnoreCase("JEB") || checkNullValue(req.getPol()).trim()
									.equalsIgnoreCase("JA3")) && !checkNullValue(req.getPod()).trim().equalsIgnoreCase("DOH")
							&& !checkNullValue(req.getPod()).trim().equalsIgnoreCase("MGQ")
							&& !checkNullValue(req.getPod()).trim().equalsIgnoreCase("BBO")
							&& (!checkNullValue(req.getStack()).trim().equalsIgnoreCase("MARSALINER") || !checkNullValue(req.getStack()).trim().equalsIgnoreCase("TASS") || !checkNullValue(req.getStack()).trim().equalsIgnoreCase("VERESK"))
							&& !(checkNullValue(req.getRemarks()).toUpperCase().contains("SPECIAL RATE"))) {
						for (int j = 0; j < detailList.size(); j++) {

							ProvBookingRequest req1 = detailList.get(j);

							if (i != j) {

								if (checkNullValue(req.getMlo()).trim().equals(checkNullValue(req1.getMlo()).trim())
										&& checkNullValue(req.getSlot()).trim().equals(checkNullValue(req1.getSlot()).trim())
										&& checkNullValue(req.getPol()).trim().equals(checkNullValue(req1.getPol()).trim())
										&& checkNullValue(req.getPod()).trim().equals(checkNullValue(req1.getPod()).trim())
										&& checkNullValue(req.getStack()).trim().equals(checkNullValue(req1.getStack()).trim())
										&& checkNullValue(req.getFpod()).trim().equals(checkNullValue(req1.getFpod()).trim())
										&& /*
											 * req.getIm51() != req1.getIm51()
											 * &&
											 */!(checkNullValue(req.getRemarks()).toUpperCase().contains("SPECIAL RATE") || checkNullValue(
												req1.getRemarks()).toUpperCase().contains("SPECIAL RATE"))) {

									alertMsg = "For same POL,POD,Slot,Stack and Customer. Please enter only one row";

									return alertMsg;
								}
							}
						}
					}
				}
				if (actionFlag.equalsIgnoreCase("O")) {
					isOverWriteable = provBookingRequestDAO.isOverwriteable(objBookingRequestHeader);
				}
				if (actionFlag.equalsIgnoreCase("U") || (actionFlag.equalsIgnoreCase("O") && isOverWriteable)) {
					provBookingRequestDAO.InsertUploadData(objBookingRequestHeader, isOverWriteable);
					alertMsg = "Data uploaded successfully";
				} else {
					alertMsg = "Some bookings are already loaded for this voyage,so,shouldn't overwrite !.";
				}
			} else {
				alertMsg = sb.toString();
			}
		} catch (Exception e) {
			alertMsg = "Excel Not Uploaded !";
			e.printStackTrace();
		}
		return alertMsg;

	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	private int getLength(String text) {
		int decimalPlaces = 0;
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces).length();
			} else {
				decimalPlaces = text.length();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	public static boolean isNumeric(String str) {
		try {
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	@Override
	public List getpod(String voyageNo, boolean isAgent, String portList) {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getpod(voyageNo, isAgent, portList);
	}

	@Override
	public String getweight(String vessel, String sector) {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getweight(vessel, sector);
	}

	
	@Override
	public ProvBookingRequestResultBean deleteAllBookingRequest(ProvBookingRequestResultBean bookingRequestResultBean) {
		ProvBookingRequestResultBean bookResultBean = new ProvBookingRequestResultBean();
		List<ProvBookingRequest> bookingReqList = bookingRequestResultBean.getBookingRequest();
		String bookReqNo = bookingRequestResultBean.getBookingRequestHeader().getBookingRequestNo();
		for (ProvBookingRequest bookingRequest : bookingReqList) {
			try {
				if (!provBookingRequestDAO.deleteBookingRequest(bookingRequest.getBookingDetailId(), bookReqNo)) {
					StringBuffer bookingDeleteDesc = new StringBuffer();
					bookingDeleteDesc.append(bookingRequest.getMlo());
					bookingDeleteDesc.append(" - ");
					bookingDeleteDesc.append(bookingRequest.getPol());
					bookingDeleteDesc.append(" - ");
					bookingDeleteDesc.append(bookingRequest.getPod());
					bookingDeleteDesc.append(" - ");
					bookingDeleteDesc.append(bookingRequest.getFpod());
					bookResultBean.addTransMlo(bookingDeleteDesc.toString());
				} else {
					bookResultBean.addBookingRequest(bookingRequest);
				}
				bookResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
				bookResultBean.setSuccess(false);
			}
		}

		return bookResultBean;
	}

	@Override
	public BookingRequestResultBean updateBookingReqId(BookingRequestResultBean bookingRequestResultBean) {
		return provBookingRequestDAO.updateBookingReqId(bookingRequestResultBean);
	}
	
	@Override
	public ProvBookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter){
		return provBookingRequestDAO.getBookingBasedPol(bookingFilter);
	}

	@Override
	public ProvBookingRequestResultBean editBookingRequestPol(String bookingRequestId, boolean isAgent) throws CustomException {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.editBookingRequestPol(bookingRequestId, isAgent);
	}
	
	@SuppressWarnings("unchecked")
	public ProvBookingRequestResultBean getValidationRules(ProvBookingRequestDTO bookingRequestData) {
		TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
		ProvBookingRequestResultBean objRequestResultBean = new ProvBookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<String> errorList = new ArrayList<>();
		List<ProvBookingRequest> mloList = provBookingRequestDAO.getmlo();
		List<ProvBookingRequest> polList = provBookingRequestDAO.getpol(bookingRequestData.getBookingRequestHeader().getVoyageNo(), userDetails.isAgent(),
				userDetails.getUserPortStr());
		List<ProvBookingRequest> podList = provBookingRequestDAO.getpod(bookingRequestData.getBookingRequestHeader().getVoyageNo(), userDetails.isAgent(),
				userDetails.getUserPortStr());

		resultBean = transhipmentDAO.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());
		List<TranshipmentBookingHeader> fpodList = resultBean.getFpodList();
		List<ProvBookingRequest> slotList = provBookingRequestDAO.getslot();
		List<ProvBookingRequest> subSlotList = provBookingRequestDAO.getSubSlotList();
		List<ProvBookingRequest> stackLsit = provBookingRequestDAO.getstack();
		String error = "";
		boolean errorFlag = false;
		try {
			// Row Wise Iteration
			for (int index = 0; index < bookingRequestData.getBookingRequest().size(); index++) {
				int i = index + 1;
				error = "";
				boolean isAvailable = false, isSlot = false, isSubSlot = false, isStackLsit = false, isPol = false, ispod = false, isfpod = false;

				// Mlo
				ProvBookingRequest objBookingRequest = bookingRequestData.getBookingRequest().get(index);
				if (!StringUtils.isEmpty(objBookingRequest.getMlo())) {

					for (int mloid = 0; mloid < mloList.size(); mloid++) {
						if (objBookingRequest.getMlo().equalsIgnoreCase(String.valueOf(mloList.get(mloid)))) {
							isAvailable = true;
						}
					}
					if (!isAvailable)
						error += "Row :" + i + " Customer doesn't match <br>";

					// Slot and Sub SLot
					String subSlotShortName = objBookingRequest.getSubslotShortName() != null ? objBookingRequest.getSubslotShortName()
							: objBookingRequest.getSlotShortName();
					objBookingRequest.setSubslotShortName(subSlotShortName);
					for (int slotid = 0; slotid < slotList.size(); slotid++) {
						if (objBookingRequest.getSlotShortName().equalsIgnoreCase(slotList.get(slotid).getSlotShortName())) {
							isSlot = true;
						}
					}
					for (int subSlotid = 0; subSlotid < subSlotList.size(); subSlotid++) {
						if (objBookingRequest.getSubslotShortName().equalsIgnoreCase(subSlotList.get(subSlotid).getSlotShortName())) {
							isSubSlot = true;
						}
					}
					if (!isSlot)
						error += "Row :" + i + " Slot doesn't match <br>";

					if (!isSubSlot)
						error += "Row :" + i + " SubSlot doesn't match <br>";

					// Stack List
					// if data contra

					String stackCode = objBookingRequest.getStackCode() != null ? objBookingRequest.getStackCode().trim() : objBookingRequest
							.getStackCode();
					if (!StringUtils.isEmpty(stackCode)) {
						String[] availStack = objBookingRequest.getStackCode().split(",");
						for (String stack : availStack) {
							for (int stackid = 0; stackid < stackLsit.size(); stackid++) {
								if (stack.toUpperCase().equalsIgnoreCase(stackLsit.get(stackid).getStackCode())) {
									isStackLsit = true;
									break;
								} else {
									isStackLsit = false;
								}
							}
							if (!isStackLsit) {
								break;
							}
						}

					} else {
						String slot = objBookingRequest.getSlot() != null ? objBookingRequest.getSlot().trim() : objBookingRequest.getSlot();
						String polsplit[] = objBookingRequest.getPol().split("-");
						if ((polsplit[1].equalsIgnoreCase("AEJE1") || polsplit[1].equalsIgnoreCase("AEJE2") || polsplit[1].equalsIgnoreCase("AEJE3")  || polsplit[1].equalsIgnoreCase("AEJE4"))
								&& (slot == "MARSALINER")) {
							isStackLsit = true;
							error += "Row :" + i + " Stack Should be manadatory <br>";
						} else {
							isStackLsit = true;
						}
					}

					if (!isStackLsit)
						error += "Row :" + i + " Stack doesn't match <br>";

					// Pol List
					for (int polid = 0; polid < polList.size(); polid++) {
						if (objBookingRequest.getPol().equalsIgnoreCase(polList.get(polid).getPortCode())) {
							isPol = true;
						}
					}
					if (!isPol)
						error += "Row :" + i + " Pol doesn't match <br>";

					// Pod List
					for (int podid = 0; podid < podList.size(); podid++) {
						if (objBookingRequest.getPod().equalsIgnoreCase(podList.get(podid).getPortCode())) {
							ispod = true;
						}
					}
					if (!ispod)
						error += "Row :" + i + " Pod doesn't match <br>";

					// fPod List
					String fPod = objBookingRequest.getFpod() != null ? objBookingRequest.getFpod() : objBookingRequest.getPod();
					objBookingRequest.setFpod(fPod);
					for (int fpodid = 0; fpodid < fpodList.size(); fpodid++) {

						if (checkNullValue(objBookingRequest.getFpod()).equalsIgnoreCase(checkNullValue(fpodList.get(fpodid).getId()))) {
							isfpod = true;
						}
					}
					if (!isfpod)
						error += "Row :" + i + " Fpod doesn't match <br>";

					String mlo = objBookingRequest.getMlo();
					if ((objBookingRequest.getOog20() > 0 || objBookingRequest.getOog40() > 0) && objBookingRequest.getOogsl() == 0) {
						error += "Row :" + i + "Please enter  Slotloss value for" + mlo + "<br>";
					}
				
				/*	if (objBookingRequest.getWo() == 0
							&& (BookingConstants.Duplicatevalidation.HAP.equals(mlo) || BookingConstants.Duplicatevalidation.HAPAGDXB.equals(mlo))
							&& BookingConstants.Duplicatevalidation.SSF_SLOT.equals(trimStringToLowercase(objBookingRequest.getSlotShortName()))) {
						error += "Row :" + i + "Please enter  WO value for" + mlo + "<br>";
					}*/

				
					if (!StringUtils.isEmpty(objBookingRequest.getShipment())) {
						if (!EnumUtils.isValidEnum(BookingConstants.Shipment.class,
								BookingConstants.Shipment.getEnumByString(objBookingRequest.getShipment()))) {
							error += "Row :" + i + " Shipment doesn't match  for" + mlo + "<br>";
						}
					}

					if (!StringUtils.isEmpty(objBookingRequest.getSpecial())) {
						if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
								BookingConstants.Special.getEnumByString(objBookingRequest.getSpecial()))) {
							error += "Row :" + i + " Special doesn't match  for" + mlo + " <br>";
						}
					}
					
					if (!error.equalsIgnoreCase("")) {
						errorList.add(error);
					}
				}

				

			}
			if (errorList.size() > 0) {
				errorFlag = false;
				objRequestResultBean.setSuccess(false);
				objRequestResultBean.setErrorList(errorList);
			} else {
				errorFlag = true;
				objRequestResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objRequestResultBean;
	}

	public static String trimStringToLowercase(String s1) {
		if ((s1 == null || "".equals(s1) || "null".equals(s1))) {
			return "";
		} else {
			return s1.trim().toLowerCase();
		}
	}

	@Override
	public BookingRequestDTO getBookingForConform(BookingRequestDTO bRDTRequestDTO) {
		
		BookingRequestDTO bookingRequest = new BookingRequestDTO();
		bookingRequest.setUserId(bRDTRequestDTO.getUserId());
		BookingRequestHeader header = bRDTRequestDTO.getBookingRequestHeader();
		header.setBookingRequestNo(null);
		bookingRequest.setBookingRequestHeader(header);
		List<BookingRequest> bRequests = new ArrayList<>();
		for(int i=0;i<bRDTRequestDTO.getBookingRequest().size();i++){
			BookingRequest request = bRDTRequestDTO.getBookingRequest().get(i);
			request.setBookingDetailId(null);
			bRequests.add(request);
		}
		bookingRequest.setBookingRequest(bRequests);
		return bookingRequest;
	}

	@Override
	public String getBookingId(String vesselId, String voyageNo) {
		// TODO Auto-generated method stub
		return provBookingRequestDAO.getBookingId(vesselId,	voyageNo);
	}
}
