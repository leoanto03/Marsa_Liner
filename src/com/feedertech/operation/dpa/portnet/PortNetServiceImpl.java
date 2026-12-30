package com.feedertech.operation.dpa.portnet;

import java.io.File;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.EnumUtils;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.operations.loading.slotMessage.SlotMessageDAO;
import com.feedertech.salesmktg.bkgrequest.BookingConstants;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDAO;

@Transactional
@Service
public class PortNetServiceImpl implements PortNetService {

	@Autowired
	PortNetDAO objPortNetDAO;
	@Autowired
	SlotMessageDAO objSlotMessageDAO;
	
	@Autowired
	BookingRequestDAO bookingRequestDAO;

	@Override
	public List<CommonUtilityBean> getVoyage(String voyage) {
		return objPortNetDAO.getVoyage(voyage);
	}

	@Override
	public List<CommonUtilityBean> getVoyagePort(String voyage) {
		return objPortNetDAO.getVoyagePort(voyage);
	}

	@Override
	public HashMap<String, String> getPortMaster() {
		return objPortNetDAO.getPortMaster();
	}

	@Override
	public HashMap<String, String> getSlotAct() {
		return objPortNetDAO.getSlotAct();
	}

	@Override
	public HashMap<String, String> getSubSlotAct() {
		return objPortNetDAO.getSubSlotAct();
	}

	@Override
	public HashMap<String, String> getStack() {
		return objPortNetDAO.getStack();
	}

	@Override
	public HashMap<String, String> getPortNetData() {
		return objPortNetDAO.getPortNetData();
	}

	@Override
	public String getUploadFile(MultipartFile file, String filepath)  throws Exception{
		String alertMsg = "";

		try {

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;

			if (fileName.endsWith("xlsx")|| fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

//			System.out.println(file.getOriginalFilename());
			ArrayList portnetList = new ArrayList();

			HSSFRow vesselcode = (HSSFRow) sheet.getRow(0);
			String veselCode = "";
			String voyageCode = "";
			Cell vesselcodecel = vesselcode.getCell(1);
			if (vesselcodecel == null) {
				alertMsg = "Vessel is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (vesselcodecel.getCellType() == 1) {
				veselCode = checkNullValue(vesselcodecel.getStringCellValue()).trim();
			} else if (vesselcodecel.getCellType() == 0) {
				alertMsg = "Vessel Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Vessel Should Format is Wrong. Excel file cannot be uploaded.";
				return alertMsg;
			}

			HSSFRow voyagecode = (HSSFRow) sheet.getRow(1);

			Cell voyagecodecel = voyagecode.getCell(1);
			if (voyagecodecel == null) {
				alertMsg = "Voyage is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (voyagecodecel.getCellType() == 1) {
				voyageCode = checkNullValue(voyagecodecel.getStringCellValue()).trim();
			} else if (vesselcodecel.getCellType() == 0) {
				alertMsg = "Voyage Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Voyage Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			}

			boolean existvessel = objPortNetDAO.checkVesselVoyage(veselCode, voyageCode);

			if (!existvessel) {
				alertMsg = veselCode + "Vessel  or " + voyageCode + " Voyage Wrong . Excel file cannot be uploaded.";
				return alertMsg;
			}
			String salling = "";

			HSSFRow port = (HSSFRow) sheet.getRow(2);
			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/M/yyyy HH:mm:ss");
			Cell validto = port.getCell(8);
			// System.out.println("validto.getCellType()" +
			// validto.getDateCellValue());
			if (validto == null) {
				alertMsg = "Sailing Date is empty. " + "Excel file cannot be uploaded.";
				return alertMsg;
			} else if (validto.getCellType() == 1) {
				String cellValue = validto.getStringCellValue();
				try {
					SimpleDateFormat dateFormat = new SimpleDateFormat("dd/mm/yyyy HH:mm:ss");
					Date javaDate = dateFormat.parse(cellValue);
					salling = dateFormat.format(javaDate);
				} catch (Exception e) {
					alertMsg = " Sailing Date CELL Format Should be (dd/mm/yyyy) . " + "Excel file cannot be uploaded.";
					return alertMsg;
				}

			} else if (validto.getCellType() == 0) {
				salling = formatter.format(validto.getDateCellValue());
			} else {
				alertMsg = " Sailing Date terms CELL Format is Wrong. " + "Excel file cannot be uploaded.";
				return alertMsg;
			}

			ArrayList stackList = new ArrayList();
			HashMap<String, String> portMasterList = new HashMap<>();
			HashMap<String, String> slotactlist = new HashMap<>();
			HashMap<String, String> subslotactlist = new HashMap<>();
			HashMap<String, String> stackmap = new HashMap<>();
			HashMap<String, String> portNetdataMap = new HashMap<>();
			List<CommonUtilityBean> polseqList=new ArrayList<>();
			List<String> containerNoCheck = new ArrayList<>();
			List<String> containerNoList = new ArrayList<>();
			HashMap<String, String> mloMap = new HashMap<>();
			mloMap = bookingRequestDAO.getCustomer();
			portMasterList = getPortMaster();
			slotactlist = getSlotAct();
			stackmap = getStack();
			subslotactlist = getSubSlotAct();
			portNetdataMap = getPortNetData();
			polseqList =getVoyagePort(voyageCode);
			for (int rowCount = 5; rowCount <= sheet.getLastRowNum(); rowCount++) {

				PortNetBean portnetBean = new PortNetBean();

				portnetBean.setVoyage(voyageCode);

				portnetBean.setVessel(veselCode);

				portnetBean.setSailedDate(salling);

//				if (rowCount == 5) {
//					portMasterList = getPortMaster();
//					slotactlist = getSlotAct();
//					stackmap = getStack();
//					subslotactlist = getSubSlotAct();
//					portNetdataMap = getPortNetData();
//					polseqList =getVoyagePort(voyageCode);

//				}

				HSSFRow row = (HSSFRow) sheet.getRow(rowCount);
				if (row != null) {
					Cell stowage = row.getCell(0);
					if (stowage == null) {
						portnetBean.setStowage("");
					} else if (stowage.getCellType() == 1) {
						alertMsg =(rowCount+1 )+ " Stowage should be numeric. " + "Excel file cannot be uploaded.";
						return alertMsg;
					} else if (stowage.getCellType() == 0) {
						portnetBean.setStowage(checkNullValue(String.valueOf(stowage.getNumericCellValue())));
					}
					
					
					
						Cell mlo = row.getCell(1);
						if (mlo != null && !mlo.equals("") ) {
						if (mlo == null) {

							portnetBean.setMlo("");
							alertMsg =(rowCount+1 )+ " Mlo is empty. " + "Excel file cannot be uploaded.";
							return alertMsg;
						} else if (mlo.getCellType() == 1) {
							portnetBean.setMlo(checkNullValue(mlo.getStringCellValue()).trim());
							if (checkNullValue(mloMap.get(portnetBean.getMlo())).isEmpty()) {
								alertMsg =  (rowCount+1) + "-  MLO - " + portnetBean.getMlo()  + " not in system";
								return alertMsg;
							}
							if (portnetBean.getMlo().indexOf("/") != -1) {
								alertMsg = portnetBean.getMlo() + "Mlo is Wrong . " + "Excel file cannot be uploaded.";
								return alertMsg;
							}
						} else if (mlo.getCellType() == 0) {
							portnetBean.setMlo("");
							alertMsg = (rowCount+1 )+" Mlo Should be Text . " + "Excel file cannot be uploaded.";
							return alertMsg;

						} else {
							portnetBean.setMlo("");
							alertMsg = (rowCount+1 )+" MLO CELL Format is Wrong. " + "Excel file cannot be uploaded.";
							return alertMsg;

						}

						Cell slot = row.getCell(3);
						if (slot == null) {
							alertMsg = (rowCount+1 )+" Slot is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (slot != null && (slot.getCellType() == 3 || slot.getCellType() == 4 || slot.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" Slot CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (slot != null && slot.getCellType() == 1) {
							portnetBean.setSlotact(checkNullValue(slot.getStringCellValue()).trim());

							String slotexist = slotactlist.get(portnetBean.getSlotact());

							if (checkNullValue(slotexist).equals("") || checkNullValue(slotexist).isEmpty()) {
								alertMsg = portnetBean.getSlotact() + " Slot is Wrong . " + "Excel file cannot be uploaded.";
								return alertMsg;
							}

						} else if (slot != null && slot.getCellType() == 0) {
							alertMsg = (rowCount+1 )+" Slot CELL Format Should be String . " + "Excel file cannot be uploaded.";

							return alertMsg;
						}

						Cell subslot = row.getCell(4);
						if (subslot == null) {
							// alertMsg =
							// "SubSlot is empty. Excel file cannot be uploaded.";

							// return alertMsg;

						} else if (subslot != null && (subslot.getCellType() == 3 || subslot.getCellType() == 4 || subslot.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" SubSlot CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (subslot != null && subslot.getCellType() == 1) {
							portnetBean.setSubslot(checkNullValue(subslot.getStringCellValue()).trim());

							String slotexist = subslotactlist.get(portnetBean.getSubslot());

							if (checkNullValue(slotexist).equals("") || checkNullValue(slotexist).isEmpty()) {
								alertMsg = portnetBean.getSubslot() + " SubSlot is wrong . " + "Excel file cannot be uploaded.";
								return alertMsg;
							}

						} else if (subslot != null && subslot.getCellType() == 0) {
							alertMsg = (rowCount+1 )+" SubSlot CELL Format Should be String . " + "Excel file cannot be uploaded.";
							return alertMsg;
						}

						if (checkNullValue(portnetBean.getSubslot()).isEmpty()) {
							portnetBean.setSubslot(portnetBean.getSlotact());
						}

						Cell pol = row.getCell(9);
						if (pol == null) {
							alertMsg = (rowCount+1 )+" POL is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (pol != null && (pol.getCellType() == 3 || pol.getCellType() == 4 || pol.getCellType() == 5)) {
							alertMsg =(rowCount+1 )+ " POL CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (pol != null && pol.getCellType() == 1) {
							portnetBean.setPol(checkNullValue(pol.getStringCellValue()).trim());
							String polexist = portMasterList.get(portnetBean.getPol());

							if (checkNullValue(polexist).equals("") || checkNullValue(polexist).isEmpty()) {
								alertMsg = portnetBean.getPol() + " POL is wrong . " + "Excel file cannot be uploaded.";
								return alertMsg;
							}

						} else if (pol != null && pol.getCellType() == 0) {
							alertMsg = (rowCount+1 )+" POL CELL Format Should be String . " + "Excel file cannot be uploaded.";

							return alertMsg;
						}

						Cell stack = row.getCell(2);
						if (stack == null
								&& ((portnetBean.getPol().trim().toUpperCase().contains("JEA")) && portnetBean.getSlotact().trim().equalsIgnoreCase("MARSALINER"))) {
							alertMsg = (rowCount+1 )+"Stack is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (stack != null && (stack.getCellType() == 3 || stack.getCellType() == 4 || stack.getCellType() == 5)) {
							portnetBean.setStack("");
						} else if (stack != null && stack.getCellType() == 1) {
							portnetBean.setStack(checkNullValue(stack.getStringCellValue()).trim());
							String stackexist = stackmap.get(portnetBean.getStack());

							if (checkNullValue(stackexist).equals("") || checkNullValue(stackexist).isEmpty()) {
								stackList.add(portnetBean.getStack());
							}
						} else if (stack != null && stack.getCellType() == 0) {
							portnetBean.setStack("");
						}

						Cell container = row.getCell(5);
						
						if (container == null) {
							alertMsg = (rowCount+1 )+" Container No is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (container != null
								&& (container.getCellType() == 3 || container.getCellType() == 4 || container.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" Container No CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (container != null && container.getCellType() == 1) {

							boolean ans = containerNoCheck.contains(container.getStringCellValue().trim());

							if (!ans) {
								containerNoCheck.add(container.getStringCellValue().trim());
								portnetBean.setContainerNo(container.getStringCellValue().trim());
							} else {
								alertMsg = "Container No should Not be Duplicate. " + "Excel file cannot be uploaded";
								return alertMsg;
							}

							// New One-Duplicate Container Number Not Allowed.

						}else if (container != null && container.getCellType() == 0) {

							boolean ans = containerNoCheck.contains(container.getStringCellValue().trim());

							if (!ans) {
								containerNoCheck.add(container.getStringCellValue().trim());
								portnetBean.setContainerNo(container.getStringCellValue().trim());
							} else {
								alertMsg = "Container No should Not be Duplicate. " + "Excel file cannot be uploaded";
								return alertMsg;
							}

							// New One-Duplicate Container Number Not Allowed.

						}else if (container != null && container.getCellType() == 1) {
							portnetBean.setContainerNo(checkNullValue(container.getStringCellValue()).trim());

						} else if (container != null && container.getCellType() == 0) {

							portnetBean.setContainerNo(checkNullValue(String.valueOf(container.getNumericCellValue())).trim());
							// alertMsg =
							// " Container No CELL Format Should be String . " +
							// "Excel file cannot be uploaded.";

							// return alertMsg;
						}

						Cell size = row.getCell(6);
						if (size == null) {
							alertMsg = (rowCount+1 )+" Size is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (size != null && (size.getCellType() == 3 || size.getCellType() == 4 || size.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" Size CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (size != null && size.getCellType() == 1) {
							portnetBean.setSize(checkNullValue(size.getStringCellValue()).trim());
							int length = getLength(portnetBean.getSize());
							if (length > 2) {
								alertMsg = portnetBean.getSize() + " Size is Wrong. " + "Excel file cannot be uploaded.";
								return alertMsg;
							}
						} else if (size != null && size.getCellType() == 0) {
							portnetBean.setSize(checkNullValue(String.valueOf(size.getNumericCellValue())).trim());
							int length = getLength(portnetBean.getSize());
							if (length > 2) {
								alertMsg = portnetBean.getSize() + " Size is Wrong. " + "Excel file cannot be uploaded.";
								return alertMsg;
							}

						}
						
					

						Cell isocode = row.getCell(7);
						if (isocode == null) {
							alertMsg = (rowCount+1 )+" ISOCODE is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (isocode != null && (isocode.getCellType() == 3 || isocode.getCellType() == 4 || isocode.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" ISOCODE CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (isocode != null && isocode.getCellType() == 1) {
							portnetBean.setIsoCode(checkNullValue(isocode.getStringCellValue()).trim());
							int length = getLength(portnetBean.getIsoCode());

							if (length < 4) {
								alertMsg = portnetBean.getIsoCode() + " ISOCODE is Wrong. " + "Excel file cannot be uploaded.";
								return alertMsg;
							}
						} else if (isocode != null && isocode.getCellType() == 0) {
							portnetBean.setIsoCode(checkNullValue(String.valueOf(isocode.getNumericCellValue())).trim());
							int length = getLength(portnetBean.getIsoCode());

							if (length < 4) {
								alertMsg = portnetBean.getIsoCode() + " ISOCODE is Wrong. " + "Excel file cannot be uploaded.";
								return alertMsg;
							}

						}

						Cell type = row.getCell(8);
						if (type == null) {
							alertMsg = (rowCount+1 )+" Type is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (type != null && (type.getCellType() == 3 || type.getCellType() == 4 || type.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" Type CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (type != null && type.getCellType() == 1) {
							portnetBean.setContType(checkNullValue(type.getStringCellValue()).trim());

							if (!checkNullValue(portnetBean.getContType()).toUpperCase().equals("FULL") && !checkNullValue(portnetBean.getContType()).toUpperCase().equals("MT")) {
								alertMsg = (rowCount+1 )+ " "+portnetBean.getContType() + "  Type is Wrong . " + "Excel file cannot be uploaded.";
								return alertMsg;

							}
						} else if (type != null && type.getCellType() == 0) {
							alertMsg =(rowCount+1 )+ " Type CELL Format Should be text . " + "Excel file cannot be uploaded.";

							return alertMsg;

						}

						Cell polseq = row.getCell(10);
						if (polseq == null) {
							alertMsg = (rowCount+1 )+" Pol Seq is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (polseq != null && (polseq.getCellType() == 3 || polseq.getCellType() == 4 || polseq.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" Pol Seq CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (polseq != null && polseq.getCellType() == 1) {
							portnetBean.setPolseq(checkNullValue(polseq.getStringCellValue()).trim());

						} else if (polseq != null && polseq.getCellType() == 0) {

							portnetBean.setPolseq(checkNullValue(String.valueOf(polseq.getNumericCellValue())).trim());

						}
						 
						if(polseqList!=null){
							boolean isexists=false;
							String polseqcheck=checkNullInteger(portnetBean.getPolseq())+"-"+portnetBean.getPol();
							for(CommonUtilityBean bean:polseqList){
//								System.out.println(bean.getText()+"------"+polseqcheck);
								if(bean.getText().equals(polseqcheck)){
									isexists=true;
								}
							}
							if(!isexists){
								alertMsg = (rowCount+1 )+" : Pol Seq  is Wrong  . Excel file cannot be uploaded.";

								return alertMsg;
							}
							
						}
						
						Cell pod = row.getCell(11);
						if (pod == null) {
							alertMsg = (rowCount+1 )+" POD is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (pod != null
								&& (pod.getCellType() == 0 || pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" POD CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (pod != null && pod.getCellType() == 1) {
							portnetBean.setPod(checkNullValue(pod.getStringCellValue()).trim());
							String podexist = portMasterList.get(portnetBean.getPod());

							if (checkNullValue(podexist).equals("") || checkNullValue(podexist).isEmpty()) {
								alertMsg = portnetBean.getPod() + " POD not present in system . " + "Excel file cannot be uploaded.";
								return alertMsg;
							}

						}

						Cell podseq = row.getCell(12);
						if (podseq == null) {
							alertMsg = (rowCount+1 )+" Pod Seq is empty. Excel file cannot be uploaded.";

							return alertMsg;

						} else if (podseq != null && (podseq.getCellType() == 3 || podseq.getCellType() == 4 || podseq.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" Pod Seq CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (podseq != null && podseq.getCellType() == 1) {
							portnetBean.setPodseq(checkNullValue(podseq.getStringCellValue()).trim());

						} else if (podseq != null && podseq.getCellType() == 0) {

							portnetBean.setPodseq(checkNullValue(String.valueOf(podseq.getNumericCellValue())).trim());

						}
						if(polseqList!=null){
							boolean isexists=false;
							String polseqcheck=checkNullInteger(portnetBean.getPodseq())+"-"+portnetBean.getPod();
							for(CommonUtilityBean bean:polseqList){
								if(bean.getText().equals(polseqcheck)){
									isexists=true;
								}
							}
							if(!isexists){
								alertMsg = (rowCount+1 )+": Pod Seq  is Wrong  . Excel file cannot be uploaded.";

								return alertMsg;
							}
							
						}
						
						if(Integer.parseInt(portnetBean.getPodseq().replace(".0", "")) <= Integer.parseInt(portnetBean.getPolseq().replace(".0", ""))){
							alertMsg = (rowCount+1 )+" Pod seq is less than POL seq!";
							return alertMsg;
						}
						
						String portExist = portNetdataMap.get(getDoubleValue(checkNullValue(portnetBean.getPolseq())) + "-"
								+ checkNullValue(portnetBean.getVoyage()) + "-" + getDoubleValue(checkNullValue(portnetBean.getPodseq())));

						if (!checkNullValue(portExist).equals("") && !checkNullValue(portExist).isEmpty()) {
							alertMsg = "Already File has been uploaded.";

							return alertMsg;
						}
						
						Cell pot = row.getCell(13);
						if (pot == null) {

						} /*
						 * else if (pot != null && (pot.getCellType() == 0 ||
						 * pot.getCellType() == 3 || pot.getCellType() == 4 ||
						 * pot.getCellType() == 5)) { alertMsg =
						 * " POT CELL Format is Wrong. " +
						 * "Excel file cannot be uploaded.";
						 * 
						 * return alertMsg; }
						 */else if (pot != null && pot.getCellType() == 1) {
							portnetBean.setPot(checkNullValue(pot.getStringCellValue()).trim());
							if(checkNullValue(portnetBean.getPot()).isEmpty()){
							
							String potexist = portMasterList.get(portnetBean.getPot());

							if (checkNullValue(potexist).equals("") || checkNullValue(potexist).isEmpty()) {
								alertMsg = portnetBean.getPot() + " POT not present in system . " + "Excel file cannot be uploaded.";
								return alertMsg;
							}
							
							}
						}

						Cell fpod = row.getCell(14);
						if (fpod == null) {
							alertMsg = (rowCount+1 )+" FPOD is empty. Excel file cannot be uploaded.";

							return alertMsg;
						} else if (fpod != null
								&& (fpod.getCellType() == 0 || fpod.getCellType() == 3 || fpod.getCellType() == 4 || fpod.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" FPOD CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (fpod != null && fpod.getCellType() == 1) {
							portnetBean.setFpod(checkNullValue(fpod.getStringCellValue()).trim());
							String fpodexist = portMasterList.get(portnetBean.getFpod());

							if (checkNullValue(fpodexist).equals("") || checkNullValue(fpodexist).isEmpty()) {
								alertMsg = portnetBean.getFpod() + " FPOD not present in system . " + "Excel file cannot be uploaded.";
								return alertMsg;
							}

						}

						Cell weight = row.getCell(15);
						if (weight == null) {
							alertMsg = (rowCount+1 )+" Weight is empty. Excel file cannot be uploaded.";

							return alertMsg;
						} else if (weight != null && (weight.getCellType() == 3 || weight.getCellType() == 4 || weight.getCellType() == 5)) {
							alertMsg = (rowCount+1 )+" Weight CELL Format is Wrong. " + "Excel file cannot be uploaded.";

							return alertMsg;
						} else if (weight != null && weight.getCellType() == 1) {
							portnetBean.setWeight(checkNullValue(weight.getStringCellValue()).trim());
							if (!isNumeric(portnetBean.getWeight())) {
								alertMsg =(rowCount+1 )+ " Weight  CELL Format Should be NUMBER. Excel file cannot be uploaded.";

								return alertMsg;
							}

						} else if (weight != null && weight.getCellType() == 0) {
							portnetBean.setWeight(checkNullValue(String.valueOf(weight.getNumericCellValue())).trim());
						}

						Cell clas = row.getCell(16);
						if (clas == null) {

						} else if (clas != null && (clas.getCellType() == 3 || clas.getCellType() == 4 || clas.getCellType() == 5)) {

						} else if (clas != null && clas.getCellType() == 1) {
							portnetBean.setClas(checkNullValue(clas.getStringCellValue()).trim());

						} else if (clas != null && clas.getCellType() == 0) {
							portnetBean.setClas(checkNullValue(String.valueOf(clas.getNumericCellValue())).trim());
						}

						Cell setTemp = row.getCell(17);
						if (setTemp == null) {

						} else if (setTemp != null && (setTemp.getCellType() == 3 || setTemp.getCellType() == 4 || setTemp.getCellType() == 5)) {

						} else if (setTemp != null && setTemp.getCellType() == 1) {
							// -- Adding for Length check
							String value = checkNullValue(setTemp.getStringCellValue()).trim();
							if(value.length() > 10) {
								alertMsg = "Set Temperature shouldn't exceed 10 characters";
								return alertMsg;
							}
							portnetBean.setTemp(value);

						} else if (setTemp != null && setTemp.getCellType() == 0) {
							DataFormatter dataFormatter = new DataFormatter();
							String value = checkNullValue(dataFormatter.formatCellValue(setTemp)).trim();
							if(value.length() > 10) {
								alertMsg = "Set Temperature shouldn't exceed 10 characters";
								return alertMsg;
							}
							portnetBean.setTemp(value);
						}

						Cell slotloss = row.getCell(18);
						if (slotloss == null) {

						} else if (slotloss != null && (slotloss.getCellType() == 3 || slotloss.getCellType() == 4 || slotloss.getCellType() == 5)) {

						} else if (slotloss != null && slotloss.getCellType() == 1) {
							portnetBean.setSlotLoss(checkNullValue(slotloss.getStringCellValue()).trim());
//							System.out.println(slotloss.getStringCellValue());
							;
//							System.out.println(!checkNullValue(slotloss.getStringCellValue()).trim().equals("Y")
//									&& !isNumeric(checkNullValue(slotloss.getStringCellValue()).trim()));
							if (!checkNullValue(slotloss.getStringCellValue()).trim().equals("Y")
									&& !isNumeric(checkNullValue(slotloss.getStringCellValue()).trim())
									&& !checkNullValue(slotloss.getStringCellValue()).isEmpty()) {
								alertMsg = "Please add slotloss either number or 'Y' . Excel file cannot be uploaded.";

								return alertMsg;
							}

						} else if (slotloss != null && slotloss.getCellType() == 0) {
							portnetBean.setSlotLoss(checkNullValue(String.valueOf(slotloss.getNumericCellValue())).trim());
						}

						
						
						Cell remarks = row.getCell(19);
						if (remarks == null) {

						} else if (remarks != null && (remarks.getCellType() == 3 || remarks.getCellType() == 4 || remarks.getCellType() == 5)) {

						} else if (remarks != null && remarks.getCellType() == 1) {
							portnetBean.setRemarks(checkNullValue(remarks.getStringCellValue()).trim());

						} else if (remarks != null && remarks.getCellType() == 0) {
							portnetBean.setRemarks(checkNullValue(String.valueOf(remarks.getNumericCellValue())).trim());
						}
						
						
						Cell vgmweight = row.getCell(20);
						if (vgmweight == null) {

							alertMsg = (rowCount+1 )+" VGM is empty. Excel file cannot be uploaded.";

							return alertMsg;
							
						} else if (vgmweight != null && (vgmweight.getCellType() == 3 || vgmweight.getCellType() == 4 || vgmweight.getCellType() == 5)) {

						} else if (vgmweight != null && vgmweight.getCellType() == 1) {
							portnetBean.setVgm(checkNullValue(vgmweight.getStringCellValue()).trim());						  

						} else if (vgmweight != null && vgmweight.getCellType() == 0) {
							portnetBean.setVgm(checkNullValue(String.valueOf(vgmweight.getNumericCellValue())).trim());
						}else{
							alertMsg = (rowCount+1 )+" VGM is empty. Excel file cannot be uploaded.";

							return alertMsg;
						}
						
						Cell signingparty = row.getCell(21);
						if (signingparty == null) {

							//alertMsg = (rowCount+1 )+" Signing Party is empty. Excel file cannot be uploaded.";

							//return alertMsg;
							
						} else if (signingparty != null && (signingparty.getCellType() == 3 || signingparty.getCellType() == 4 || signingparty.getCellType() == 5)) {

						} else if (signingparty != null && signingparty.getCellType() == 1) {
							portnetBean.setSigning_Party(checkNullValue(signingparty.getStringCellValue()).trim());						  

						} else if (signingparty != null && signingparty.getCellType() == 0) {
							portnetBean.setSigning_Party(checkNullValue(String.valueOf(signingparty.getNumericCellValue())).trim());
						} 
						
						
						Cell weightmethod = row.getCell(22);
						if (weightmethod == null) {

							//alertMsg = (rowCount+1 )+" Signing Party is empty. Excel file cannot be uploaded.";

							//return alertMsg;
							
						} else if (weightmethod != null && (weightmethod.getCellType() == 3 || weightmethod.getCellType() == 4 || weightmethod.getCellType() == 5)) {

						} else if (weightmethod != null && weightmethod.getCellType() == 1) {
							portnetBean.setWeight_Method(checkNullValue(weightmethod.getStringCellValue()).trim());						  

						} else if (weightmethod != null && weightmethod.getCellType() == 0) {
							portnetBean.setWeight_Method(checkNullValue(String.valueOf(weightmethod.getNumericCellValue())).trim());
						} 
						
						if (container != null || portnetBean.getContainerNo() != null) {

							containerNoList = objPortNetDAO.getContainerNoList(portnetBean.getVoyage(), portnetBean.getPol(),
									Integer.parseInt(portnetBean.getPolseq().replace(".0", "")));

							System.out.println("Container no list size: " + containerNoList.size());
						}

						if (containerNoList.contains(portnetBean.getContainerNo().trim())) {
							alertMsg = "Row:" + (row.getRowNum() + 1) + " Container No.: " + portnetBean.getContainerNo() + " already uploaded for Voyage: "
									+ portnetBean.getVoyage() + ", POL : " + portnetBean.getPol() + " and POL Seq : " + Integer.parseInt(portnetBean.getPolseq().replace(".0", ""))
									+ ". Excel file cannot be uploaded.";
							return alertMsg;
						}
						
						
						Cell refnumber = row.getCell(23);
						if (refnumber == null) {

							//alertMsg = (rowCount+1 )+" Signing Party is empty. Excel file cannot be uploaded.";

							//return alertMsg;
							
						} else if (refnumber != null && (refnumber.getCellType() == 3 || refnumber.getCellType() == 4 || refnumber.getCellType() == 5)) {

						} else if (refnumber != null && refnumber.getCellType() == 1) {
							portnetBean.setRefNumber(checkNullValue(refnumber.getStringCellValue()).trim());						  

						} else if (refnumber != null && refnumber.getCellType() == 0) {
							portnetBean.setRefNumber(checkNullValue(String.valueOf(refnumber.getNumericCellValue())).trim());
						} 
						
						Cell shipmentterms = row.getCell(24);
						if (shipmentterms == null) {

							
						} else if (shipmentterms != null && (shipmentterms.getCellType() == 3 || shipmentterms.getCellType() == 4 || shipmentterms.getCellType() == 5)) {

						} else if (shipmentterms != null && shipmentterms.getCellType() == 1) {
							String shiptrm = checkNullValue(shipmentterms.getStringCellValue()).trim();
							if(shiptrm!=null && shiptrm.matches("FIFO|CY/FO|FI/CY|FI/HK|HK/FO|HK/CY|CY/HK|CY/CY|FI/TK|TK/FO|CY/TK|TK/CY|TBL")) {
								portnetBean.setShipmentterm(checkNullValue(shipmentterms.getStringCellValue()).trim());								
							}else {
								alertMsg = (rowCount+1 )+" - Shipment term "+shiptrm+" is invalid!";
								return alertMsg;
							}

						} else if (shipmentterms != null && shipmentterms.getCellType() == 0) {
						} 
						
						if((checkNullValue(portnetBean.getStack()).equalsIgnoreCase("TASS") || checkNullValue(portnetBean.getStack()).equalsIgnoreCase("VERESK") || checkNullValue(portnetBean.getStack()).equalsIgnoreCase("MARSALINER")) && checkNullValue(portnetBean.getShipmentterm()).isEmpty() && checkNullValue(portnetBean.getSlotact()).equals("MARSALINER")){
							alertMsg = (rowCount+1 )+" Please add shipment terms Ex:TBL,CYFO etc.";

							return alertMsg;
							
						}
						if(portnetBean.getStack()!=null && !portnetBean.getStack().isEmpty()&& (portnetBean.getStack().equalsIgnoreCase("TASS") || portnetBean.getStack().equalsIgnoreCase("VERESK") || portnetBean.getStack().equalsIgnoreCase("MARSALINER"))&& 
								(checkNullValue(portnetBean.getShipmentterm()).toUpperCase().equals("CYFO") || checkNullValue(portnetBean.getShipmentterm()).toUpperCase().equals("TBL")) ){
							List<String> transContNoList=new ArrayList<>();
							transContNoList=objSlotMessageDAO.getTransContainerNoList(voyageCode, portnetBean.getPol(),portnetBean.getFpod(), portnetBean.getMlo());
							if(transContNoList!=null && transContNoList.size()>0){						
							if(!transContNoList.contains(portnetBean.getContainerNo().trim())){
								alertMsg = "Row:"+ (rowCount+1 )+" Container No.: "+ portnetBean.getContainerNo()+"  Not available in T/s Discharge Load. Excel file cannot be uploaded.";
								return alertMsg;
							}
							
							}
							}
						
						Cell specialTerm = row.getCell(25);
						if (specialTerm == null) {
						} else if (specialTerm != null && (specialTerm.getCellType() == 3 || specialTerm.getCellType() == 4 || specialTerm.getCellType() == 5)) {
						} else if (specialTerm != null && specialTerm.getCellType() == 1) {
							if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
									BookingConstants.Special.getEnumByString(checkNullValue(specialTerm.getStringCellValue()).trim()))) {
									alertMsg = (rowCount+1 )+" - Special term "+checkNullValue(specialTerm.getStringCellValue()).trim()+" is invalid!";
									return alertMsg;
							}else {
								portnetBean.setSpecial(checkNullValue(specialTerm.getStringCellValue()).trim());	
							}
						} else if (specialTerm != null && specialTerm.getCellType() == 0) {
//							portnetBean.setSpecial(checkNullValue(String.valueOf(specialTerm.getNumericCellValue())).trim());
						}

						Cell unNo = row.getCell(26);
						if (unNo == null) {
						} else if (unNo != null && (unNo.getCellType() == 3 || unNo.getCellType() == 4 || unNo.getCellType() == 5)) {
						} else if (unNo != null && unNo.getCellType() == 1) {
							portnetBean.setUnNo(checkNullValue(unNo.getStringCellValue()).trim());
						} else if (unNo != null && unNo.getCellType() == 0) {
							portnetBean.setUnNo(checkNullValue(String.valueOf(unNo.getNumericCellValue())).trim());
						}
						portnetList.add(portnetBean);
					}

				}
			}

			if (stackList.size() > 0) {
				String stack = convertToString(stackList);
				alertMsg = stack + " Stack Not present in the system. ";
				return alertMsg;
			}

			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			filepath = ConfigurationProps.slotMessageFilesPath+"/DPA";
			String path = filepath+"/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			alertMsg = objPortNetDAO.insertPortNetData(portnetList, path);
//			System.out.println(portnetList);
		} catch (Exception e)

		{
			e.printStackTrace();
			alertMsg = "Unable to upload the file";
			throw e;
		}
		return alertMsg;
	}

	private String convertToString(ArrayList numbers) {
		StringBuilder builder = new StringBuilder();

		for (int i = 0; i < numbers.size(); i++) {
			if (builder.indexOf(numbers.get(i).toString()) == -1) {
				builder.append(numbers.get(i).toString());
				builder.append(",");
			}

		}
		// Remove last delimiter with setLength.
		builder.setLength(builder.length() - 1);
		return builder.toString();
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
	private int checkNullInteger(String value) {
		int v=0;
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				
			}else{
				v=Integer.parseInt(getDoubleValue(value.trim()));
			}
		} catch (Exception e) {			
			e.printStackTrace();
			return v;

		}
		return v;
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
	public List<PortNetBean> getGridPortNetData() {

		return objPortNetDAO.getGridPortNetData();
	}

	@Override
	public boolean deletePortNet(PortNetBean bean) {

		return objPortNetDAO.deletePortNet(bean);
	}

	@Override
	public List<PortNetBean> searchGridPortNetData(PortNetBean obj) {
		// TODO Auto-generated method stub
		return objPortNetDAO.searchGridPortNetData(obj);
	}
}
