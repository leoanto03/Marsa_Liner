package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SfsRateServiceImpl implements SfsRateService {

	private static final Logger LOGGER = Logger.getLogger(SfsRateServiceImpl.class);

	/** Container columns compared against the floor, in display order. */
	private static final String[] GRID_COLUMNS = { "M20", "M40", "M45", "D20", "D40", "D45" };

	@Autowired
	private SfsRateDAO sfsRateDAO;

	@Override
	public SfsRateResultBean getList(SfsRateBean filter) {
		SfsRateResultBean result = new SfsRateResultBean();
		List<SfsRateBean> list = sfsRateDAO.getList(filter);
		result.setlSfsRateBean(list);
		result.setTotalCount(list.size());
		result.setSuccess(true);
		return result;
	}

	@Override
	public SfsRateResultBean getSfsRate(String sfsNo) {
		SfsRateResultBean result = new SfsRateResultBean();
		SfsRateBean bean = sfsRateDAO.getSfsRate(sfsNo);
		if (bean == null) {
			result.setSuccess(false);
			result.setMessage("SFS rate " + sfsNo + " not found.");
			return result;
		}
		result.getlSfsRateBean().add(bean);
		result.setSuccess(true);
		return result;
	}

	@Override
	public SfsRateResultBean save(SfsRateBean bean) throws Exception {
		SfsRateResultBean result = validate(bean, null);
		if (!result.isSuccess()) {
			return result;
		}
		String sfsNo = sfsRateDAO.saveSfsRate(bean);
		result.setMessage("SFS Rate " + sfsNo + " saved successfully.");
		bean.setSfsNo(sfsNo);
		result.getlSfsRateBean().add(bean);
		return result;
	}

	@Override
	public SfsRateResultBean update(SfsRateBean bean) throws Exception {
		SfsRateResultBean result = validate(bean, bean.getSfsNo());
		if (!result.isSuccess()) {
			return result;
		}
		String sfsNo = sfsRateDAO.updateSfsRate(bean);
		result.setMessage("SFS Rate " + sfsNo + " updated successfully.");
		result.getlSfsRateBean().add(bean);
		return result;
	}

	/**
	 * A rate sheet needs a customer and at least one complete port pair, and the
	 * same customer may not already have an overlapping sheet for that pair.
	 */
	private SfsRateResultBean validate(SfsRateBean bean, String excludeSfsNo) {
		SfsRateResultBean result = new SfsRateResultBean();
		result.setSuccess(true);

		if (isBlank(bean.getMloCode())) {
			result.setSuccess(false);
			result.setMessage("Please select the Customer.");
			return result;
		}
		if (bean.getPortPairs() == null || bean.getPortPairs().isEmpty()) {
			result.setSuccess(false);
			result.setMessage("Please add at least one POL / POD row.");
			return result;
		}

		for (SfsRatePortPairBean pair : bean.getPortPairs()) {
			if (isBlank(pair.getPol()) || isBlank(pair.getPod())
					|| isBlank(pair.getValidFrom()) || isBlank(pair.getValidTill())) {
				result.setSuccess(false);
				result.setMessage("POL, POD, Valid From and Valid Till are mandatory on every row.");
				return result;
			}
			int overlapping = sfsRateDAO.countOverlappingPortPair(excludeSfsNo, bean.getMloCode(), pair.getPol(),
					pair.getPod(), pair.getSector(), pair.getValidFrom(), pair.getValidTill());
			if (overlapping > 0) {
				result.setSuccess(false);
				result.setMessage("An SFS rate already exists for this customer on " + pair.getPol() + " - "
						+ pair.getPod() + " within the selected validity.");
				return result;
			}
		}
		return result;
	}

	@Override
	public SfsRateResultBean delete(String sfsNo) throws Exception {
		SfsRateResultBean result = new SfsRateResultBean();
		result.setSuccess(sfsRateDAO.deleteSfsRate(sfsNo));
		result.setMessage(result.isSuccess() ? "SFS Rate " + sfsNo + " deleted." : "Delete failed.");
		return result;
	}

	@Override
	public SfsRateResultBean deletePortPair(String sfsNo, long sppId) throws Exception {
		SfsRateResultBean result = new SfsRateResultBean();
		result.setSuccess(sfsRateDAO.deletePortPair(sfsNo, sppId));
		result.setMessage(result.isSuccess() ? "Row deleted." : "Delete failed.");
		return result;
	}

	@Override
	public SfsRateResultBean getMasterData() {
		SfsRateResultBean result = new SfsRateResultBean();
		result.setlPortList(sfsRateDAO.getPortList());
		result.setlMloList(sfsRateDAO.getMloList());
		result.setlSectorList(sfsRateDAO.getSectorList());
		result.setlSurcharge(sfsRateDAO.getSurchargeList());
		result.setSuccess(true);
		return result;
	}

	/* ================================================================ upload */

	@Override
	public SfsRateResultBean uploadFile(MultipartFile file, String ipAddress) {
		SfsRateResultBean result = new SfsRateResultBean();
		String fileName = file == null ? "" : file.getOriginalFilename();
		List<String> errors = new ArrayList<>();
		int rowCount = 0;
		int sheetCount = 0;

		try {
			if (file == null || file.isEmpty()) {
				return rejected(result, fileName, ipAddress, 0, 0,
						java.util.Collections.singletonList("No file was received."));
			}

			SfsRateUploadParser.ParseResult parsed = SfsRateUploadParser.parse(file.getInputStream(), fileName);
			rowCount = parsed.dataRowCount;
			errors.addAll(parsed.errors);

			// Group first so a lane is validated once, not once per charge head.
			List<SfsRateBean> sheets = SfsRateUploadParser.group(parsed.rows, errors);
			sheetCount = sheets.size();

			validateSheets(sheets, errors);

			if (!errors.isEmpty()) {
				return rejected(result, fileName, ipAddress, rowCount, sheetCount, errors);
			}

			// All-or-nothing: every sheet passed, so write them.
			List<String> created = new ArrayList<>();
			for (SfsRateBean sheet : sheets) {
				created.add(sfsRateDAO.saveSfsRate(sheet));
			}

			result.setSuccess(true);
			result.setMessage("Uploaded " + rowCount + " row" + (rowCount == 1 ? "" : "s") + " as "
					+ created.size() + " rate sheet" + (created.size() == 1 ? "" : "s") + ": " + joinList(created));
			result.setlSfsRateBean(sheets);
			sfsRateDAO.saveUploadLog(fileName, ipAddress, rowCount, sheetCount, "ACCEPTED", result.getMessage());
			return result;

		} catch (Exception e) {
			LOGGER.error("Error in uploadFile()", e);
			errors.add("The file could not be read. Check that it is a valid Excel file and try again.");
			return rejected(result, fileName, ipAddress, rowCount, sheetCount, errors);
		}
	}

	/**
	 * Resolves each customer and checks every lane, collecting problems rather
	 * than stopping at the first, so one upload reports everything wrong at once.
	 */
	private void validateSheets(List<SfsRateBean> sheets, List<String> errors) {
		for (SfsRateBean sheet : sheets) {
			String typed = sheet.getMloCode();
			String mloCode = sfsRateDAO.findMloCode(typed);
			if (isBlank(mloCode)) {
				errors.add("Customer \"" + typed + "\" is not in the system.");
				continue;
			}
			sheet.setMloCode(mloCode);

			for (SfsRatePortPairBean lane : sheet.getPortPairs()) {
				String where = typed + " " + lane.getPol() + " - " + lane.getPod();

				if (!sfsRateDAO.portExists(lane.getPol())) {
					errors.add(where + ": POL \"" + lane.getPol() + "\" is not in the system.");
				}
				if (!sfsRateDAO.portExists(lane.getPod())) {
					errors.add(where + ": POD \"" + lane.getPod() + "\" is not in the system.");
				}
				if (!isBlank(lane.getSector()) && !sfsRateDAO.sectorExists(lane.getSector())) {
					errors.add(where + ": sector \"" + lane.getSector() + "\" is not in the system.");
				}
				for (Map<String, Object> grid : lane.getHandson()) {
					String head = str(grid.get("Type"));
					if (!sfsRateDAO.surchargeExists(head)) {
						errors.add(where + ": charge head \"" + head + "\" is not in the system.");
					}
				}

				int clash = sfsRateDAO.countOverlappingPortPair(null, mloCode, lane.getPol(), lane.getPod(),
						lane.getSector(), lane.getValidFrom(), lane.getValidTill());
				if (clash > 0) {
					errors.add(where + (isBlank(lane.getSector()) ? "" : " on sector " + lane.getSector())
							+ ": an SFS rate is already on record for this customer within "
							+ lane.getValidFrom() + " to " + lane.getValidTill() + ".");
				}
			}
		}
	}

	private SfsRateResultBean rejected(SfsRateResultBean result, String fileName, String ipAddress, int rowCount,
			int sheetCount, List<String> errors) {
		result.setSuccess(false);
		result.setMessage("The file was not uploaded. " + errors.size() + " problem"
				+ (errors.size() == 1 ? "" : "s") + " found.");
		result.setlUploadError(errors);
		try {
			sfsRateDAO.saveUploadLog(fileName, ipAddress, rowCount, sheetCount, "REJECTED", joinList(errors));
		} catch (Exception e) {
			LOGGER.error("Error logging a rejected upload", e);
		}
		return result;
	}

	private static String joinList(List<String> values) {
		StringBuilder sb = new StringBuilder();
		for (String value : values) {
			if (sb.length() > 0) {
				sb.append("\n");
			}
			sb.append(value);
		}
		return sb.toString();
	}

	/* ====================================================== CRR integration */

	@Override
	public SfsRateResultBean getRateForCrr(String mloCode, String pol, String pod, String sector, String validFrom, String validTill) {
		SfsRateResultBean result = new SfsRateResultBean();
		SfsRatePortPairBean pair = sfsRateDAO.getRateForCrr(mloCode, pol, pod, sector, validFrom, validTill);
		if (pair == null) {
			result.setSuccess(false);
			result.setMessage("No SFS Rate filed for this Customer, POL, POD and validity.");
			return result;
		}
		SfsRateBean bean = new SfsRateBean();
		bean.setSfsNo(pair.getSfsNo());
		bean.setMloCode(mloCode);
		bean.getPortPairs().add(pair);
		result.getlSfsRateBean().add(bean);
		result.setSuccess(true);
		return result;
	}

	@Override
	public List<SfsRateViolationBean> checkFloor(String mloCode, String pol, String pod, String sector, String validFrom,
			String validTill, List<Map<String, Object>> enteredRows, int rowNo) {

		List<SfsRateViolationBean> violations = new ArrayList<>();

		SfsRatePortPairBean floor = sfsRateDAO.getRateForCrr(mloCode, pol, pod, sector, validFrom, validTill);
		if (floor == null || floor.getCharges().isEmpty()) {
			// Nothing filed for this customer and lane -- nothing to enforce.
			return violations;
		}

		for (SfsRateChargesBean charge : floor.getCharges()) {
			if ("NIL".equalsIgnoreCase(charge.getNilVal())) {
				continue;
			}

			Map<String, Object> entered = findRow(enteredRows, charge.getSurName());
			if (entered == null) {
				violations.add(violation(rowNo, floor, pol, pod, charge.getSurName(), "",
						0d, highestFloor(charge),
						"Charge head '" + charge.getSurName() + "' is filed in the SFS rate but is missing."));
				continue;
			}

			boolean enteredNil = "NIL".equalsIgnoreCase(str(entered.get("nilvalues")));

			for (String column : GRID_COLUMNS) {
				double floorRate = floorFor(charge, column);
				if (floorRate <= 0d) {
					continue;
				}
				double enteredRate = enteredNil ? 0d : rate(entered.get(column));
				if (enteredRate < floorRate) {
					violations.add(violation(rowNo, floor, pol, pod, charge.getSurName(), column,
							enteredRate, floorRate,
							charge.getSurName() + " " + column + " is " + trim(enteredRate)
									+ " against the SFS rate of " + trim(floorRate) + "."));
				}
			}
		}
		return violations;
	}

	@Override
	public SfsRateResultBean checkCrrRates(SfsRateCheckBean bean) {
		SfsRateResultBean result = new SfsRateResultBean();
		try {
			if (bean == null || isBlank(bean.getMloCode()) || bean.getLines() == null) {
				result.setSuccess(true);
				return result;
			}
			for (SfsRateCheckLineBean line : bean.getLines()) {
				if (isBlank(line.getPol()) || isBlank(line.getPod())
						|| isBlank(line.getValidFrom()) || isBlank(line.getValidTill())) {
					continue;
				}
				result.getlViolation().addAll(checkFloor(bean.getMloCode(), line.getPol(), line.getPod(), line.getSector(),
						line.getValidFrom(), line.getValidTill(), line.getHandson(), line.getRowNo()));
			}
			// success == "the rates clear the SFS floor"
			result.setSuccess(result.getlViolation().isEmpty());
			if (!result.isSuccess()) {
				result.setMessage("The rates entered are below the SFS rate filed for this customer.");
			}
		} catch (Exception e) {
			LOGGER.error("Error in checkCrrRates()", e);
			// Never block a save because the check itself failed.
			result.setSuccess(true);
		}
		return result;
	}

	/* ================================================================ utils */

	private SfsRateViolationBean violation(int rowNo, SfsRatePortPairBean floor, String pol, String pod,
			String surName, String containerType, double enteredRate, double floorRate, String reason) {
		SfsRateViolationBean violation = new SfsRateViolationBean();
		violation.setRowNo(rowNo);
		violation.setSfsNo(floor.getSfsNo());
		violation.setPol(pol);
		violation.setPod(pod);
		violation.setSurName(surName);
		violation.setContainerType(containerType);
		violation.setEnteredRate(enteredRate);
		violation.setFloorRate(floorRate);
		violation.setReason(reason);
		return violation;
	}

	private static Map<String, Object> findRow(List<Map<String, Object>> rows, String surName) {
		if (rows == null || surName == null) {
			return null;
		}
		for (Map<String, Object> row : rows) {
			if (surName.trim().equalsIgnoreCase(str(row.get("Type")))) {
				return row;
			}
		}
		return null;
	}

	private static double floorFor(SfsRateChargesBean charge, String column) {
		if ("M20".equals(column)) {
			return charge.getM20();
		}
		if ("M40".equals(column)) {
			return charge.getM40();
		}
		if ("M45".equals(column)) {
			return charge.getM45();
		}
		if ("D20".equals(column)) {
			return charge.getD20();
		}
		if ("D40".equals(column)) {
			return charge.getD40();
		}
		if ("D45".equals(column)) {
			return charge.getD45();
		}
		return 0d;
	}

	private static double highestFloor(SfsRateChargesBean charge) {
		double highest = 0d;
		for (String column : GRID_COLUMNS) {
			highest = Math.max(highest, floorFor(charge, column));
		}
		return highest;
	}

	private static boolean isBlank(String value) {
		return value == null || value.trim().isEmpty() || "null".equalsIgnoreCase(value.trim());
	}

	private static String str(Object value) {
		return value == null ? "" : String.valueOf(value).trim();
	}

	private static double rate(Object value) {
		String text = str(value);
		if (text.isEmpty() || "null".equalsIgnoreCase(text) || "NIL".equalsIgnoreCase(text)) {
			return 0d;
		}
		try {
			return Double.parseDouble(text);
		} catch (NumberFormatException e) {
			return 0d;
		}
	}

	private static String trim(double value) {
		return value == Math.floor(value) ? String.valueOf((long) value) : String.valueOf(value);
	}
}
