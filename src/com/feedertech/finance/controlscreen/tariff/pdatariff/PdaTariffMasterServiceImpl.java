package com.feedertech.finance.controlscreen.tariff.pdatariff;

import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.FileNameUtil;

@Service
public class PdaTariffMasterServiceImpl implements PdaTariffMasterService {

	private static final List<String> FILE_TYPES = Arrays.asList("portTariff", "calcExcel", "changes");
	private static final List<String> DOCUMENT_EXTENSIONS = Arrays.asList("pdf", "doc", "docx", "xls", "xlsx");

	@Autowired
	PdaTariffMasterDAO pdaTariffMasterDAO;

	@Override
	public List<PdaTariffMasterBean> getList(int limit, int offset) {
		return pdaTariffMasterDAO.getList(limit, offset);
	}

	@Override
	public PdaTariffMasterBean getById(int pdaTariffId) {
		return pdaTariffMasterDAO.getById(pdaTariffId);
	}

	@Override
	public List<SelectivityBean> getVessel() {
		return pdaTariffMasterDAO.getVessel();
	}

	@Override
	public List<SelectivityBean> getPort(String vesselCode) {
		return pdaTariffMasterDAO.getPort(vesselCode);
	}

	@Override
	public List<SelectivityBean> getCurrency() {
		return pdaTariffMasterDAO.getCurrency();
	}

	@Override
	public boolean delete(int pdaTariffId) {
		return pdaTariffMasterDAO.delete(pdaTariffId);
	}

	@Override
	public List<PdaTariffCostDetailBean> getCostType() {
		return pdaTariffMasterDAO.getCostType();
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveCostType(PdaTariffCostDetailBean costType) throws CustomException {
		String name = trim(costType.getCostTypeName()).replaceAll("\\s+", " ").toUpperCase();
		if (name.isEmpty()) {
			throw new CustomException("Cost Type Name is mandatory");
		}
		if (name.length() > 100 || trim(costType.getRemarks()).length() > 500) {
			throw new CustomException("Cost Type Name or Remarks is too long");
		}
		costType.setCostTypeName(name);
		costType.setRemarks(trim(costType.getRemarks()));
		costType.setIsActive("N".equals(costType.getIsActive()) ? "N" : "Y");
		pdaTariffMasterDAO.saveCostType(costType);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public int save(PdaTariffMasterBean bean) throws CustomException {
		// on edit only Valid To, cost rows and attachments may change; the rest is taken from the saved record
		if (bean.getPdaTariffId() != null && bean.getPdaTariffId() > 0) {
			PdaTariffMasterBean saved = pdaTariffMasterDAO.getById(bean.getPdaTariffId());
			bean.setVesselCode(saved.getVesselCode());
			bean.setPortCode(saved.getPortCode());
			bean.setTerminalCode(saved.getTerminalCode());
			bean.setCurrencyCode(saved.getCurrencyCode());
			bean.setValidityFrom(saved.getValidityFrom());
		}

		bean.setVesselCode(trim(bean.getVesselCode()));
		bean.setPortCode(trim(bean.getPortCode()));
		bean.setTerminalCode(trim(bean.getTerminalCode()).toUpperCase());

		bean.setCurrencyCode(trim(bean.getCurrencyCode()));

		// Terminal Code is optional; a blank one is stored as ''
		if (bean.getVesselCode().isEmpty() || bean.getPortCode().isEmpty()) {
			throw new CustomException("Vessel and Port are mandatory");
		}
		if (!pdaTariffMasterDAO.isCurrency(bean.getCurrencyCode())) {
			throw new CustomException("Select a currency");
		}
		if (bean.getTerminalCode().length() > 50) {
			throw new CustomException("Terminal Code is too long");
		}
		if (parseDate(bean.getValidityTo()).before(parseDate(bean.getValidityFrom()))) {
			throw new CustomException("Validity To cannot be before Validity From");
		}
		if (bean.getCostDetails() == null || bean.getCostDetails().isEmpty()) {
			throw new CustomException("Add at least one cost detail");
		}

		Set<Integer> costTypes = new HashSet<>();
		for (PdaTariffCostDetailBean detail : bean.getCostDetails()) {
			if (detail.getCostTypeId() == null) {
				throw new CustomException("Select a cost type in every row");
			}
			if (!costTypes.add(detail.getCostTypeId())) {
				throw new CustomException("The same cost type is added more than once");
			}
			if (detail.getAmount() == null) {
				detail.setAmount(BigDecimal.ZERO);
			}
			if (detail.getAmount().signum() < 0) {
				throw new CustomException("Amount cannot be negative");
			}
		}
		int pdaTariffId = pdaTariffMasterDAO.save(bean);
		// a blank name means the file was removed on screen; a newly chosen file is uploaded after this
		String[] fileNames = { bean.getPortTariffFileName(), bean.getCalcExcelFileName(), bean.getChangesFileName() };
		for (int i = 0; i < fileNames.length; i++) {
			if (trim(fileNames[i]).isEmpty()) {
				pdaTariffMasterDAO.updateFile(pdaTariffId, FILE_TYPES.get(i), null, null);
			}
		}
		return pdaTariffId;
	}

	/* Same as the Quotation upload: write the file into the record's folder, then store its name and path. */
	@Override
	public void saveFile(int pdaTariffId, String fileType, MultipartFile file) throws Exception {
		String fileName = FileNameUtil.sanitize(file.getOriginalFilename());
		String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
		if (!FILE_TYPES.contains(fileType) || !DOCUMENT_EXTENSIONS.contains(extension)) {
			throw new CustomException("File type not allowed: " + fileName);
		}

		String filePath = ConfigurationProps.uploadPath + "/pdaTariff/" + pdaTariffId + "/" + fileType;
		new File(filePath).mkdirs();
		try (FileOutputStream fos = new FileOutputStream(new File(filePath, fileName))) {
			fos.write(file.getBytes());
		}
		pdaTariffMasterDAO.updateFile(pdaTariffId, fileType, fileName, filePath);
	}

	private static String trim(String value) {
		return value == null ? "" : value.trim();
	}

	private static Date parseDate(String value) throws CustomException {
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		format.setLenient(false);
		try {
			return format.parse(trim(value));
		} catch (ParseException e) {
			throw new CustomException("Enter valid validity dates (dd/mm/yyyy)");
		}
	}
}
