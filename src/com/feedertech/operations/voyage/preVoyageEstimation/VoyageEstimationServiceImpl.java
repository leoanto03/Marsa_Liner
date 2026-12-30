package com.feedertech.operations.voyage.preVoyageEstimation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Font;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingDAOOptmzd;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingResultBeanOptmzd;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageService;
import com.feedertech.operations.voyage.actualVoyage.VoyageProgressRollupBean;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class VoyageEstimationServiceImpl implements VoyageEstimationService {


	@Autowired VoyageEstimationDAO VoyEstimationDAO;

	/* Voyage Costing's own bunker consumption rows - the Bunker tab shows what its Excel shows */
	@Autowired VoyageCostingDAOOptmzd voyageCostingDAO;

	/* Ops. / Fin. Status for the list export - the Actual Voyages screen's own rollup */
	@Autowired ActualVoyageService actualVoyageService;
	
	@Override
	public Boolean isExist(String vesselCode, String voyageNo) {
		return VoyEstimationDAO.isExist(vesselCode, voyageNo);
	}
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public Boolean saveVoyEstimation(VoyageEstimationResultBean voyageEstimation) {
		return VoyEstimationDAO.saveVoyEstimation(voyageEstimation);
	}
	
	@Override
	public VoyageEstimationResultBean getList(VoyageEstimationResultBean bean) {
		
		return VoyEstimationDAO.getList(bean);
	}
	
	@Override
    public VoyageEstimationResultBean getEditData(String id) {
        return VoyEstimationDAO.getEditData(id);
    }
	
	@Override
    public VoyageEstimationResultBean getDeleteData(String id) {
        return VoyEstimationDAO.getDeleteData(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateVoyEstimation(VoyageEstimationResultBean resultBean) {
        return VoyEstimationDAO.updateVoyEstimation(resultBean);
    }

    /* Header, ports and legs are copied in one go - a half-made copy must never be left behind. */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public VoyageEstimationHeaderBean duplicateVoyEstimation(String sourceId) {
        return VoyEstimationDAO.duplicateVoyEstimation(sourceId);
    }

    /* Clearing the voyage's old Final and setting the new one must happen together. */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void finalizeVoyEstimation(String id) {
        VoyEstimationDAO.finalizeVoyEstimation(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveMgmtReview(String id, String status, String remarks) {
        VoyEstimationDAO.saveMgmtReview(id, status, remarks);
    }

    /*
     * The list as filtered on screen (the estimate ids the page sends, in its order), written in
     * the business's "COMPLETED VOY" sheet layout. Returns the file name under the export folder.
     */
    @Override
    public String exportList(List<String> estimateIds) throws Exception {
        Map<String, VoyageEstimationHeaderBean> byId = new LinkedHashMap<>();
        for (VoyageEstimationHeaderBean row : VoyEstimationDAO.getList(new VoyageEstimationResultBean()).getList()) {
            byId.put(row.getVoyageEstId(), row);
        }
        List<VoyageEstimationHeaderBean> rows = new ArrayList<>();
        List<String> voyageRefs = new ArrayList<>();
        for (String id : estimateIds) {
            VoyageEstimationHeaderBean row = byId.get(id);
            if (row == null) continue;
            rows.add(row);
            String ref = VoyageEstimationListExport.voyageRef(row);
            if (!voyageRefs.contains(ref)) voyageRefs.add(ref);
        }

        Map<String, VoyageProgressRollupBean> progress = new LinkedHashMap<>();
        if (!voyageRefs.isEmpty()) {
            for (VoyageProgressRollupBean p : actualVoyageService.getVoyageProgressRollup(voyageRefs)) {
                progress.put(p.getVoyageId(), p);
            }
        }

        UserDetail user = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String fileName = "Voyage_Forecast_Vs_Actual_" + user.getUserId() + ".xlsx";
        new VoyageEstimationListExport().write(ConfigurationProps.exportFilesPath + File.separator + fileName, rows, progress);
        return fileName;
    }

    /*
     * Bunker tab (02-Nov-2026): the stage rows (EOSP ... BOSP per port: date, received, ROB)
     * and the leg distances behind Voyage Costing's "Bunker Consumption" Excel. The screen
     * works out sea and port consumption from them with the same formulas as that sheet.
     */
    @Override
    public Map<String, Object> getRvcBunker(String voyage) {
        VoyageCostingResultBeanOptmzd rvc = voyageCostingDAO.BunkerConsumtionlist(voyage);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("success", true);
        result.put("rows", rvc.getBunkerComsumption_dlt());
        result.put("distances", rvc.getDistance_dlt());
        return result;
    }

    /* Row / column the matrix uses for cargo carried between ports the rotation never listed. */
    public static final String UNPLANNED_KEY = "OTHERS";

    /**
     * Sailed figures for the estimate, with every POL/POD pair resolved to a matrix key.
     *
     * A pair is matched on its raw terminal code first and on the ISO port code second, so
     * two terminals of one port (SARGT / SASCT -> SAJED) land on a single column instead of
     * being counted twice. Anything the rotation never listed goes to OTHERS rather than
     * being dropped - the actual totals have to tie to the voyage.
     */
    @Override
    public VoyageEstimationResultBean getActuals(String vesselCode, String voyageNo, String poc) {

        VoyageEstimationResultBean result = VoyEstimationDAO.getActuals(buildVoyageId(vesselCode, voyageNo));

        List<String> columns = splitPoc(poc);
        Map<String, String> isoOfColumn = VoyEstimationDAO.getPortIsoMap(columns);

        // ISO -> the earliest rotation column carrying it
        Map<String, String> columnOfIso = new LinkedHashMap<String, String>();
        for (String column : columns) {
            String iso = isoOfColumn.containsKey(column) ? isoOfColumn.get(column) : column;
            if (!columnOfIso.containsKey(iso)) {
                columnOfIso.put(iso, column);
            }
        }

        if (result.getActualLoading() != null) {
            for (VoyEstActualBean actual : result.getActualLoading()) {
                actual.setPolKey(resolveMatrixKey(actual.getPolRaw(), actual.getPolIso(), columns, columnOfIso));
                actual.setPodKey(resolveMatrixKey(actual.getPodRaw(), actual.getPodIso(), columns, columnOfIso));
            }
        }
        return result;
    }

    private String resolveMatrixKey(String rawCode, String isoCode, List<String> columns, Map<String, String> columnOfIso) {
        if (rawCode != null && columns.contains(rawCode.trim())) {
            return rawCode.trim();
        }
        if (isoCode != null && columnOfIso.containsKey(isoCode.trim())) {
            return columnOfIso.get(isoCode.trim());
        }
        return UNPLANNED_KEY;
    }

    /** loading_summary keys on MARI-2615; the estimate sometimes holds just 2615. */
    public static String buildVoyageId(String vesselCode, String voyageNo) {
        if (voyageNo == null || voyageNo.trim().isEmpty()) {
            return "";
        }
        String voyage = voyageNo.trim();
        if (voyage.indexOf('-') >= 0 || vesselCode == null || vesselCode.trim().isEmpty()) {
            return voyage;
        }
        return vesselCode.trim() + "-" + voyage;
    }

    /** Rotation ports, duplicates removed keeping the first call - the rule the matrix already uses. */
    private List<String> splitPoc(String poc) {
        List<String> columns = new ArrayList<String>();
        if (poc == null || poc.trim().isEmpty()) {
            return columns;
        }
        String[] parts = poc.split("-");
        for (int i = 0; i < parts.length; i++) {
            String code = parts[i].trim();
            if (!code.isEmpty() && !columns.contains(code)) {
                columns.add(code);
            }
        }
        return columns;
    }
    
    


    // Inside your VoyageEstimationServiceImpl...

    public void excelExport(VoyageEstimationResultBean data, String path, String imagePath) throws Exception {
        HSSFWorkbook workbook = new HSSFWorkbook();
        applySoftPalette(workbook);

        // Revenue lives on the matrix but is reported on sheet 1, so total it up first
        double[] revenue = totalMatrixRevenue(data.getMatrixData());

        // --- SHEET 1: VOYAGE COST - P&L ---
        createServiceCostSheet(workbook, data, revenue[0], revenue[1]);

        // --- SHEET 2: MODEL SHIP ---
        if (data.getMatrixData() != null && !data.getMatrixData().isEmpty()) {
            createModelShipPlSheet(workbook, data);
        }

        // Write to Disk
        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String fileName = path + "/VoyageEstimation.xls";
        FileOutputStream out = new FileOutputStream(new File(fileName));
        workbook.write(out);
        out.close();
    }

    // ==========================================
    // SHEET 1: SERVICE COST LOGIC
    // ==========================================

    /** Forecast [0] and actual [1] revenue across the whole matrix. */
    private double[] totalMatrixRevenue(List<VoyEstWorksheetBean> matrix) {
        double forecast = 0, actual = 0;
        if (matrix != null) {
            for (VoyEstWorksheetBean row : matrix) {
                if (row.getCells() == null) continue;
                for (String colCode : row.getCells().keySet()) {
                    if (colCode.equals(row.getPolCode())) continue;   // diagonal is never loaded
                    forecast += getMapValue(row.getCells(), colCode, "revenue");
                    actual += getMapValue(row.getCells(), colCode, "actRevenue");
                }
            }
        }
        return new double[] { forecast, actual };
    }

    private void createServiceCostSheet(HSSFWorkbook workbook, VoyageEstimationResultBean data,
                                        double revenueForecast, double revenueActual) {
        HSSFSheet sheet = workbook.createSheet("VOYAGE COST - P&L");

        HSSFCellStyle headerStyle = createColorHeaderStyle(workbook, HEADER_FILL, HSSFColor.WHITE.index);
        HSSFCellStyle subHeaderStyle = createColorHeaderStyle(workbook, SUB_HEADER_FILL, HEADER_TEXT);
        HSSFCellStyle labelStyle = createLabelStyle(workbook);
        HSSFCellStyle numberStyle = createNumberStyle(workbook, false);
        HSSFCellStyle footerStyle = createFooterStyle(workbook);

        int rowNum = 1;

        VoyageEstimationHeaderBean header = data.getHeader();
        List<PortDetailBean> ports = data.getPortDetails();

        if (header != null) {
            rowNum = createVesselDetailsSection(workbook, sheet, rowNum, header, labelStyle, numberStyle);
        }

        double totDistance = 0, totSeaDay = 0, totPortDay = 0, totPortCharge = 0, totEca = 0;
        double totWeather = 0, totSpeed = 0;
        double aDistance = 0, aSeaDay = 0, aPortDay = 0, aPortCharge = 0, aEca = 0;
        double aWeather = 0, aSpeed = 0;
        int avgCount = 0;

        if (ports != null) {
            for (int i = 0; i < ports.size(); i++) {
                PortDetailBean p = ports.get(i);
                totDistance += p.getDistance();
                totEca += p.getEca();
                totSeaDay += p.getSeadays();
                totPortDay += p.getPortdays();
                totPortCharge += p.getPortCharge();

                aDistance += p.getActDistance();
                aEca += p.getActEca();
                aSeaDay += p.getActSeadays();
                aPortDay += p.getActPortdays();
                aPortCharge += p.getActPortCharge();

                if (i > 0) {
                    totWeather += p.getWeather();
                    totSpeed += p.getSpeed();
                    aWeather += p.getActWeather();
                    aSpeed += p.getActSpeed();
                    avgCount++;
                }
            }
        }

        double avgWeather = avgCount > 0 ? (totWeather / avgCount) : 0;
        double avgSpeed = avgCount > 0 ? (totSpeed / avgCount) : 0;
        double avgActWeather = avgCount > 0 ? (aWeather / avgCount) : 0;
        double avgActSpeed = avgCount > 0 ? (aSpeed / avgCount) : 0;

        double[] proformaTotals = { totDistance, totEca, avgWeather, avgSpeed, totSeaDay, totPortDay, totPortCharge };
        double[] actualTotals = { aDistance, aEca, avgActWeather, avgActSpeed, aSeaDay, aPortDay, aPortCharge };

        rowNum = createPortDetailsSection(workbook, sheet, rowNum, ports, headerStyle, numberStyle, labelStyle, footerStyle,
                                          proformaTotals, actualTotals);
        rowNum += 2;

        if (header != null) {
            rowNum = createSideBySideSummary(workbook, sheet, rowNum, header, data.getSectorLegs(), ports,
                                             totSeaDay, totPortDay, totPortCharge, aSeaDay, aPortDay, aPortCharge,
                                             revenueForecast, revenueActual,
                                             headerStyle, subHeaderStyle, labelStyle, numberStyle);
        }

        for (int i = 1; i <= 15; i++) {
            sheet.autoSizeColumn(i);
        }
        sheet.setColumnWidth(13, 40 * 256);   // port remarks
    }

    private int createVesselDetailsSection(HSSFWorkbook workbook, HSSFSheet sheet, int rowNum, VoyageEstimationHeaderBean header,
                                           HSSFCellStyle labelStyle, HSSFCellStyle numStyle) {

        HSSFCellStyle[] varStyles = createVarianceStyles(workbook);
        HSSFCellStyle proformaStyle = createBandStyle(workbook, PROFORMA_COLOR, true);
        HSSFCellStyle actualStyle = createBandStyle(workbook, ACTUAL_COLOR, true);

        createCellWithStyle(sheet, rowNum, 1, "VESSEL NAME", labelStyle);
        createCellWithStyle(sheet, rowNum++, 2, header.getVesselCode() != null ? header.getVesselCode() : "", labelStyle);

        createCellWithStyle(sheet, rowNum, 1, "VOY", labelStyle);
        createCellWithStyle(sheet, rowNum++, 2, header.getVoyageNo() != null ? header.getVoyageNo() : "", labelStyle);

        createCellWithStyle(sheet, rowNum, 1, "POC", labelStyle);
        createCellWithStyle(sheet, rowNum++, 2, header.getPoc() != null ? header.getPoc() : "", labelStyle);

        createCellWithStyle(sheet, rowNum, 1, "R/V DAYS - Proforma", labelStyle);
        createCellWithStyle(sheet, rowNum, 2, String.format("%.2f", header.getRvdays()), proformaStyle);
        createCellWithStyle(sheet, rowNum++, 3, "Variance", labelStyle);

        createCellWithStyle(sheet, rowNum, 1, "R/V DAYS - Actuals", labelStyle);
        createCellWithStyle(sheet, rowNum, 2, String.format("%.2f", header.getActRvdays()), actualStyle);
        writeVariance(varStyles, sheet, rowNum++, 3, header.getRvdays() - header.getActRvdays(), "", 2);

        createCellWithStyle(sheet, rowNum, 1, "Charter hire", labelStyle);
        createCellWithStyle(sheet, rowNum++, 2, String.format("$%,.2f", header.getCharter_hire()), numStyle);

        createCellWithStyle(sheet, rowNum, 1, "Effective Teu @ 14 MT", labelStyle);
        createCellWithStyle(sheet, rowNum, 2, String.format("%.2f", header.getEff_teu()), numStyle);
        createCellWithStyle(sheet, rowNum, 3, String.format("%.2f", header.getEff_teu_weight()), numStyle);
        createCellWithStyle(sheet, rowNum++, 4, "Tons", labelStyle);

        return rowNum;
    }

    /**
     * Port details, a Proforma line and an Actual line per call, closing with
     * Total - Proforma / Total - Actual / Total - Variance.
     */
    private int createPortDetailsSection(HSSFWorkbook workbook, HSSFSheet sheet, int rowNum, List<PortDetailBean> ports,
                                         HSSFCellStyle headerStyle, HSSFCellStyle numStyle, HSSFCellStyle labelStyle, HSSFCellStyle footerStyle,
                                         double[] proformaTotals, double[] actualTotals) {

        HSSFCellStyle proformaStyle = createBandStyle(workbook, PROFORMA_COLOR, true);
        HSSFCellStyle proformaLabel = createBandStyle(workbook, PROFORMA_COLOR, false);
        HSSFCellStyle actualStyle = createBandStyle(workbook, ACTUAL_COLOR, true);
        HSSFCellStyle actualLabel = createBandStyle(workbook, ACTUAL_COLOR, false);
        HSSFCellStyle[] totalVarStyles = createVarianceStyles(workbook, TOTAL_FILL);
        HSSFCellStyle totalProformaStyle = createBandStyle(workbook, PROFORMA_COLOR, true, TOTAL_FILL);
        HSSFCellStyle totalActualStyle = createBandStyle(workbook, ACTUAL_COLOR, true, TOTAL_FILL);

        HSSFRow headerRow = getOrCreateRow(sheet, rowNum++);
        String[] columns = {"No", "Category", "Port Name", "Distance", "ECA", "Weather(%)", "Speed", "Sea day", "Port day", "Port charge", "Arrival", "Departure", "Ops Remarks"};

        for (int i = 0; i < columns.length; i++) {
            HSSFCell cell = headerRow.createCell(i + 1);
            cell.setCellValue(columns[i]);
            cell.setCellStyle(headerStyle);
        }

        if (ports != null) {
            int no = 1;
            for (PortDetailBean port : ports) {
                createCellWithStyle(sheet, rowNum, 1, String.valueOf(no), numStyle);
                createCellWithStyle(sheet, rowNum, 2, "Proforma", proformaLabel);
                createCellWithStyle(sheet, rowNum, 3, port.getPortName(), labelStyle);
                createCellWithStyle(sheet, rowNum, 4, String.format("%.2f", port.getDistance()), proformaStyle);
                createCellWithStyle(sheet, rowNum, 5, String.format("%.2f", port.getEca()), proformaStyle);
                createCellWithStyle(sheet, rowNum, 6, String.format("%.2f", port.getWeather()), proformaStyle);
                createCellWithStyle(sheet, rowNum, 7, String.format("%.2f", port.getSpeed()), proformaStyle);
                createCellWithStyle(sheet, rowNum, 8, String.format("%.2f", port.getSeadays()), proformaStyle);
                createCellWithStyle(sheet, rowNum, 9, String.format("%.2f", port.getPortdays()), proformaStyle);
                createCellWithStyle(sheet, rowNum, 10, String.format("$%,.2f", port.getPortCharge()), proformaStyle);
                createCellWithStyle(sheet, rowNum, 11, port.getArrival() != null ? port.getArrival() : "", proformaLabel);
                createCellWithStyle(sheet, rowNum, 12, port.getDeparture() != null ? port.getDeparture() : "", proformaLabel);
                // one remark per call, spanning its proforma and actual lines
                createMergedHeader(sheet, rowNum, 13, 13, port.getRemarks() != null ? port.getRemarks() : "", labelStyle, rowNum + 1, 13);
                rowNum++;

                createCellWithStyle(sheet, rowNum, 1, String.valueOf(no++), numStyle);
                createCellWithStyle(sheet, rowNum, 2, "Actual", actualLabel);
                createCellWithStyle(sheet, rowNum, 3, port.getPortName(), labelStyle);
                createCellWithStyle(sheet, rowNum, 4, String.format("%.2f", port.getActDistance()), actualStyle);
                createCellWithStyle(sheet, rowNum, 5, String.format("%.2f", port.getActEca()), actualStyle);
                createCellWithStyle(sheet, rowNum, 6, String.format("%.2f", port.getActWeather()), actualStyle);
                createCellWithStyle(sheet, rowNum, 7, String.format("%.2f", port.getActSpeed()), actualStyle);
                createCellWithStyle(sheet, rowNum, 8, String.format("%.2f", port.getActSeadays()), actualStyle);
                createCellWithStyle(sheet, rowNum, 9, String.format("%.2f", port.getActPortdays()), actualStyle);
                createCellWithStyle(sheet, rowNum, 10, String.format("$%,.2f", port.getActPortCharge()), actualStyle);
                createCellWithStyle(sheet, rowNum, 11, port.getActArrival() != null ? port.getActArrival() : "", actualLabel);
                createCellWithStyle(sheet, rowNum++, 12, port.getActDeparture() != null ? port.getActDeparture() : "", actualLabel);
            }
        }

        rowNum = writeTotalLine(sheet, rowNum, "Total - Proforma", proformaTotals, footerStyle, totalProformaStyle);
        rowNum = writeTotalLine(sheet, rowNum, "Total - Actual", actualTotals, footerStyle, totalActualStyle);

        // Variance - cost and time are favourable when the actual comes in under the plan
        createCellWithStyle(sheet, rowNum, 1, "Total - Var", footerStyle);
        createCellWithStyle(sheet, rowNum, 2, "", footerStyle);
        createCellWithStyle(sheet, rowNum, 3, "", footerStyle);
        for (int i = 0; i < proformaTotals.length; i++) {
            String suffix = (i == 2) ? "%" : "";
            String prefix = (i == 6) ? "$" : "";
            writeVariance(totalVarStyles, sheet, rowNum, 4 + i, proformaTotals[i] - actualTotals[i], prefix, 2, suffix);
        }
        createCellWithStyle(sheet, rowNum, 11, "", footerStyle);
        createCellWithStyle(sheet, rowNum, 12, "", footerStyle);
        createCellWithStyle(sheet, rowNum++, 13, "", footerStyle);

        return rowNum;
    }

    private int writeTotalLine(HSSFSheet sheet, int rowNum, String label, double[] totals,
                               HSSFCellStyle footerStyle, HSSFCellStyle bandStyle) {
        createCellWithStyle(sheet, rowNum, 1, label, footerStyle);
        createCellWithStyle(sheet, rowNum, 2, "", footerStyle);
        createCellWithStyle(sheet, rowNum, 3, "", footerStyle);
        createCellWithStyle(sheet, rowNum, 4, String.format("%,.2f", totals[0]), bandStyle);
        createCellWithStyle(sheet, rowNum, 5, String.format("%,.2f", totals[1]), bandStyle);
        createCellWithStyle(sheet, rowNum, 6, String.format("%.2f%%", totals[2]), bandStyle);
        createCellWithStyle(sheet, rowNum, 7, String.format("%.2f", totals[3]), bandStyle);
        createCellWithStyle(sheet, rowNum, 8, String.format("%.2f", totals[4]), bandStyle);
        createCellWithStyle(sheet, rowNum, 9, String.format("%.2f", totals[5]), bandStyle);
        createCellWithStyle(sheet, rowNum, 10, String.format("$%,.2f", totals[6]), bandStyle);
        createCellWithStyle(sheet, rowNum, 11, "", footerStyle);
        createCellWithStyle(sheet, rowNum, 12, "", footerStyle);
        createCellWithStyle(sheet, rowNum++, 13, "", footerStyle);
        return rowNum;
    }

    private int createSideBySideSummary(HSSFWorkbook workbook, HSSFSheet sheet, int rowNum, VoyageEstimationHeaderBean header,
                                        List<VoyageSectorLegBean> sectorLegs, List<PortDetailBean> ports,
                                        double totSeaDay, double totPortDay, double totPortCharge,
                                        double actSeaDay, double actPortDay, double actPortCharge,
                                        double revenueForecast, double revenueActual,
                                        HSSFCellStyle headerStyle, HSSFCellStyle subHeaderStyle, HSSFCellStyle labelStyle, HSSFCellStyle numStyle) {

        HSSFCellStyle[] varStyles = createVarianceStyles(workbook);
        HSSFCellStyle proformaStyle = createBandStyle(workbook, PROFORMA_COLOR, true);
        HSSFCellStyle proformaLabel = createBandStyle(workbook, PROFORMA_COLOR, false);
        HSSFCellStyle actualStyle = createBandStyle(workbook, ACTUAL_COLOR, true);
        HSSFCellStyle actualLabel = createBandStyle(workbook, ACTUAL_COLOR, false);

        double vlsfoCons = (header.getVlsoSea() * totSeaDay) + (header.getVlsoPort() * totPortDay);
        double mgoCons = (header.getMgoPort() * totPortDay);
        double bunkerCost = (vlsfoCons * header.getVlsoPrice()) + (mgoCons * header.getMgoPrice());
        double ttlHire = (header.getRvdays() * header.getCharter_hire());

        // Actuals come from the screen as displayed, so where the voyage has been costed the
        // workbook carries the same Voyage Costing bunker / hire figures the screen shows
        double vlsfoConsAct = header.getActVlsoCons();
        double mgoConsAct = header.getActMgoCons();
        double bunkerCostAct = header.getActBunkerCost();
        double ttlHireAct = header.getActTtlHire();

        // Actual port charge as the screen shows it: Costing page Port + Agency Cost + container
        // commission, or the keyed per-port total while the voyage is not costed yet
        double portChargeAct = header.getActPortChargeTotal();

        // same formula as the screen: port + bunker + EWRI + misc + others + hire
        double ttlExpense = totPortCharge + bunkerCost + header.getEwri() + header.getMisc() + header.getOtherCharge() + ttlHire;
        double ttlExpenseAct = portChargeAct + bunkerCostAct + header.getActEwri() + header.getActMisc() + header.getActOtherCharge() + ttlHireAct;

        double effTeu = header.getEff_teu();
        double slotCost = effTeu > 0 ? ttlExpense / effTeu : 0;
        double slotCostAct = effTeu > 0 ? ttlExpenseAct / effTeu : 0;

        // matrix actual revenue is already net of credit notes
        double creditNoteAct = header.getActCreditNote();
        double revenueGrossAct = revenueActual + creditNoteAct;

        int startRow = rowNum;

        createMergedHeader(sheet, startRow, 1, 3, "R/V Bunker Consumption", headerStyle);
        createCellWithStyle(sheet, startRow, 4, "Variance", headerStyle);

        createCellWithStyle(sheet, startRow + 1, 1, "VLSFO Cons. Proforma", proformaLabel);
        createCellWithStyle(sheet, startRow + 1, 2, String.format("%.2f", vlsfoCons), proformaStyle);
        createCellWithStyle(sheet, startRow + 1, 3, "MT", labelStyle);

        createCellWithStyle(sheet, startRow + 2, 1, "VLSFO Cons. Actuals", actualLabel);
        createCellWithStyle(sheet, startRow + 2, 2, String.format("%.2f", vlsfoConsAct), actualStyle);
        createCellWithStyle(sheet, startRow + 2, 3, "MT", labelStyle);
        writeVariance(varStyles, sheet, startRow + 2, 4, vlsfoCons - vlsfoConsAct, "", 2);

        createCellWithStyle(sheet, startRow + 3, 1, "MGO Cons. Proforma", proformaLabel);
        createCellWithStyle(sheet, startRow + 3, 2, String.format("%.2f", mgoCons), proformaStyle);
        createCellWithStyle(sheet, startRow + 3, 3, "MT", labelStyle);

        createCellWithStyle(sheet, startRow + 4, 1, "MGO Cons. Actuals", actualLabel);
        createCellWithStyle(sheet, startRow + 4, 2, String.format("%.2f", mgoConsAct), actualStyle);
        createCellWithStyle(sheet, startRow + 4, 3, "MT", labelStyle);
        writeVariance(varStyles, sheet, startRow + 4, 4, mgoCons - mgoConsAct, "", 2);

        createMergedHeader(sheet, startRow, 6, 9, "Bunker consumption and price (Leg & Port)", headerStyle);
        createCellWithStyle(sheet, startRow + 1, 6, "", subHeaderStyle);
        createCellWithStyle(sheet, startRow + 1, 7, "SEA", subHeaderStyle);
        createCellWithStyle(sheet, startRow + 1, 8, "PORT", subHeaderStyle);
        createCellWithStyle(sheet, startRow + 1, 9, "PRICE", subHeaderStyle);

        writeBunkerBand(varStyles, sheet, startRow + 2, "VLSFO", header.getVlsoSea(), header.getVlsoPort(), header.getVlsoPrice(),
                        header.getActVlsoSea(), header.getActVlsoPort(), header.getActVlsoPrice(),
                        proformaLabel, proformaStyle, actualLabel, actualStyle, labelStyle);

        writeBunkerBand(varStyles, sheet, startRow + 5, "MGO", header.getMgoSea(), header.getMgoPort(), header.getMgoPrice(),
                        header.getActMgoSea(), header.getActMgoPort(), header.getActMgoPrice(),
                        proformaLabel, proformaStyle, actualLabel, actualStyle, labelStyle);

        // the leg & port block runs to startRow + 7 (two grades x proforma/actual/variance)
        startRow += 9;

        createMergedHeader(sheet, startRow, 1, 3, "Cost - Summary", headerStyle);
        createCellWithStyle(sheet, startRow, 4, "Variance", headerStyle);

        String[] costLabels = {"Port Charge", "Bunker Cost", "EWRI", "Misc", "Others Charge", "TTL Hire(net)", "Total Cost", "Slot cost /Teu"};
        double[] costProforma = {totPortCharge, bunkerCost, header.getEwri(), header.getMisc(), header.getOtherCharge(), ttlHire, ttlExpense, slotCost};
        double[] costActual = {portChargeAct, bunkerCostAct, header.getActEwri(), header.getActMisc(), header.getActOtherCharge(), ttlHireAct, ttlExpenseAct, slotCostAct};

        int costRow = startRow + 1;
        for (int i = 0; i < costLabels.length; i++) {
            createCellWithStyle(sheet, costRow, 1, costLabels[i] + " - Proforma", proformaLabel);
            createCellWithStyle(sheet, costRow, 2, String.format("$%,.2f", costProforma[i]), proformaStyle);
            createCellWithStyle(sheet, costRow++, 3, "$", labelStyle);

            createCellWithStyle(sheet, costRow, 1, costLabels[i] + " - Actuals", actualLabel);
            createCellWithStyle(sheet, costRow, 2, String.format("$%,.2f", costActual[i]), actualStyle);
            createCellWithStyle(sheet, costRow, 3, "$", labelStyle);
            writeVariance(varStyles, sheet, costRow++, 4, costProforma[i] - costActual[i], "$", 2);
        }

        // P & L - revenue is favourable when the actual beats the forecast, so this
        // variance reads actual - forecast, the opposite way round to a cost.
        int plRow = costRow + 1;
        createMergedHeader(sheet, plRow, 1, 2, "P & L - Summary", headerStyle);
        createCellWithStyle(sheet, plRow++, 3, "Variance", headerStyle);

        createCellWithStyle(sheet, plRow, 1, "Revenue - Forecast", proformaLabel);
        createCellWithStyle(sheet, plRow++, 2, String.format("$%,.2f", revenueForecast), proformaStyle);

        createCellWithStyle(sheet, plRow, 1, "Revenue - Actuals", actualLabel);
        createCellWithStyle(sheet, plRow++, 2, String.format("$%,.2f", revenueGrossAct), actualStyle);

        createCellWithStyle(sheet, plRow, 1, "Less credit notes", actualLabel);
        createCellWithStyle(sheet, plRow++, 2, String.format("$%,.2f", -creditNoteAct), actualStyle);

        createCellWithStyle(sheet, plRow, 1, "Net revenue - Actuals", actualLabel);
        createCellWithStyle(sheet, plRow, 2, String.format("$%,.2f", revenueActual), actualStyle);
        writeVariance(varStyles, sheet, plRow++, 3, revenueActual - revenueForecast, "$", 2);

        double plForecast = revenueForecast - ttlExpense;
        double plActual = revenueActual - ttlExpenseAct;

        createCellWithStyle(sheet, plRow, 1, "P&L - Forecast", proformaLabel);
        createCellWithStyle(sheet, plRow++, 2, String.format("$%,.2f", plForecast), proformaStyle);

        createCellWithStyle(sheet, plRow, 1, "P&L - Actuals", actualLabel);
        createCellWithStyle(sheet, plRow, 2, String.format("$%,.2f", plActual), actualStyle);
        writeVariance(varStyles, sheet, plRow++, 3, plActual - plForecast, "$", 2);

        // GP ladder: break-even, the five target levels, then this forecast's own G.P
        // fixed ladder, as on the screen: 100,000 to 1,000,000 in steps of 100,000
        double[] gpLevels = new double[10];
        for (int g = 0; g < gpLevels.length; g++) {
            gpLevels[g] = (g + 1) * 100000d;
        }

        createMergedHeader(sheet, startRow, 6, 7, "GP & Slot cost", headerStyle);
        createCellWithStyle(sheet, startRow + 1, 6, "Target G.P", subHeaderStyle);
        createCellWithStyle(sheet, startRow + 1, 7, "R/V SLOT COST", subHeaderStyle);

        int gpRow = startRow + 2;
        createCellWithStyle(sheet, gpRow, 6, "Break-even (0)", labelStyle);
        createCellWithStyle(sheet, gpRow++, 7, String.format("%,.2f", slotCost), numStyle);
        for (double gp : gpLevels) {
            createCellWithStyle(sheet, gpRow, 6, String.format("%,.0f", gp), numStyle);
            createCellWithStyle(sheet, gpRow++, 7, String.format("%,.2f", effTeu > 0 ? (ttlExpense + gp) / effTeu : 0), numStyle);
        }
        createCellWithStyle(sheet, gpRow, 6, "This forecast: " + String.format("%,.0f", plForecast), labelStyle);
        createCellWithStyle(sheet, gpRow++, 7, String.format("%,.2f", effTeu > 0 ? revenueForecast / effTeu : 0), numStyle);

        int secRow = gpRow + 1;
        int maxSecCol = 6 + (sectorLegs != null ? sectorLegs.size() : 1);

        createMergedHeader(sheet, secRow, 6, maxSecCol, "Sectorial Percentage & Slot cost", headerStyle);

        createCellWithStyle(sheet, secRow + 1, 6, "Direction", labelStyle);
        createCellWithStyle(sheet, secRow + 2, 6, "Leg (POL - POD)", labelStyle);
        createCellWithStyle(sheet, secRow + 3, 6, "Percent", labelStyle);
        createCellWithStyle(sheet, secRow + 4, 6, "Min Slot rate for break", labelStyle);
        for (int g = 0; g < gpLevels.length; g++) {
            createCellWithStyle(sheet, secRow + 5 + g, 6, "Min Slot rate for " + String.format("%,.0f", gpLevels[g]) + " G.P", labelStyle);
        }

        if (sectorLegs != null) {
            int colIndex = 7;
            for (VoyageSectorLegBean leg : sectorLegs) {
                String dir = leg.getDirection() != null ? leg.getDirection() : "";
                String polName = (ports != null && leg.getPolIndex() != null && leg.getPolIndex() < ports.size()) ? ports.get(leg.getPolIndex()).getPortName() : "";
                String podName = (ports != null && leg.getPodIndex() != null && leg.getPodIndex() < ports.size()) ? ports.get(leg.getPodIndex()).getPortName() : "";

                createCellWithStyle(sheet, secRow + 1, colIndex, dir, labelStyle);
                createCellWithStyle(sheet, secRow + 2, colIndex, polName + " - " + podName, labelStyle);
                createCellWithStyle(sheet, secRow + 3, colIndex, leg.getCalculatedPercent() != null ? leg.getCalculatedPercent() : "", numStyle);
                createCellWithStyle(sheet, secRow + 4, colIndex, String.format("%.2f", leg.getMinSlotRateBreak()), numStyle);
                List<Double> rates = leg.getMinSlotRates();
                for (int g = 0; g < gpLevels.length; g++) {
                    double rate = (rates != null && g < rates.size() && rates.get(g) != null) ? rates.get(g) : 0;
                    createCellWithStyle(sheet, secRow + 5 + g, colIndex, String.format("%.2f", rate), numStyle);
                }
                colIndex++;
            }
        }

        return Math.max(plRow + 1, secRow + 5 + gpLevels.length);
    }

    /** One bunker grade: proforma line, actual line, variance line. */
    private void writeBunkerBand(HSSFCellStyle[] varStyles, HSSFSheet sheet, int row, String grade,
                                 double sea, double port, double price,
                                 double actSea, double actPort, double actPrice,
                                 HSSFCellStyle proformaLabel, HSSFCellStyle proformaStyle,
                                 HSSFCellStyle actualLabel, HSSFCellStyle actualStyle, HSSFCellStyle labelStyle) {

        createCellWithStyle(sheet, row, 6, grade + " - Proforma", proformaLabel);
        createCellWithStyle(sheet, row, 7, String.format("%.2f", sea), proformaStyle);
        createCellWithStyle(sheet, row, 8, String.format("%.2f", port), proformaStyle);
        createCellWithStyle(sheet, row, 9, String.format("%.2f", price), proformaStyle);

        createCellWithStyle(sheet, row + 1, 6, grade + " - Actuals", actualLabel);
        createCellWithStyle(sheet, row + 1, 7, String.format("%.2f", actSea), actualStyle);
        createCellWithStyle(sheet, row + 1, 8, String.format("%.2f", actPort), actualStyle);
        createCellWithStyle(sheet, row + 1, 9, String.format("%.2f", actPrice), actualStyle);

        createCellWithStyle(sheet, row + 2, 6, grade + " - Variance", labelStyle);
        writeVariance(varStyles, sheet, row + 2, 7, sea - actSea, "", 2);
        writeVariance(varStyles, sheet, row + 2, 8, port - actPort, "", 2);
        writeVariance(varStyles, sheet, row + 2, 9, price - actPrice, "", 2);
    }

    // ==========================================
    // SHEET 2: MODEL SHIP P&L LOGIC
    // ==========================================

    private void createModelShipPlSheet(HSSFWorkbook workbook, VoyageEstimationResultBean data) {
        HSSFSheet sheet = workbook.createSheet("MODEL SHIP");
        List<VoyEstWorksheetBean> matrix = data.getMatrixData();
        List<String> ports = matrix.stream().map(VoyEstWorksheetBean::getPolCode).collect(Collectors.toList());
        int numPorts = ports.size();

        // WPR export colours: navy heading, light-blue subheading, the POL's own column greyed out
        HSSFCellStyle blueHeader = createColorHeaderStyle(workbook, HEADER_FILL, HSSFColor.WHITE.index);
        HSSFCellStyle subHeader = createColorHeaderStyle(workbook, SUB_HEADER_FILL, HEADER_TEXT);
        HSSFCellStyle diagonalHeader = createColorHeaderStyle(workbook, DIAGONAL_HEADER_FILL, HSSFColor.WHITE.index);
        HSSFCellStyle grayFill = createColorHeaderStyle(workbook, GREY_FILL, HEADER_TEXT);

        HSSFCellStyle labelStyle = createLabelStyle(workbook);
        HSSFCellStyle numberStyle = createNumberStyle(workbook, true); // True to format as integer
        HSSFCellStyle percentLabel = createBandStyle(workbook, HEADER_TEXT, false);
        HSSFCellStyle percentStyle = createBandStyle(workbook, HEADER_TEXT, true);
        HSSFCellStyle[] varStyles = createVarianceStyles(workbook);
        HSSFCellStyle proformaStyle = createBandStyle(workbook, PROFORMA_COLOR, true);
        HSSFCellStyle proformaLabel = createBandStyle(workbook, PROFORMA_COLOR, false);
        HSSFCellStyle actualStyle = createBandStyle(workbook, ACTUAL_COLOR, true);
        HSSFCellStyle actualLabel = createBandStyle(workbook, ACTUAL_COLOR, false);
        HSSFCellStyle remarkStyle = createLabelStyle(workbook);
        remarkStyle.setWrapText(true);

        // the grand total block sits on a pale blue band
        HSSFCellStyle[] totalVarStyles = createVarianceStyles(workbook, TOTAL_FILL);
        HSSFCellStyle totalProformaStyle = createBandStyle(workbook, PROFORMA_COLOR, true, TOTAL_FILL);
        HSSFCellStyle totalProformaLabel = createBandStyle(workbook, PROFORMA_COLOR, false, TOTAL_FILL);
        HSSFCellStyle totalActualStyle = createBandStyle(workbook, ACTUAL_COLOR, true, TOTAL_FILL);
        HSSFCellStyle totalActualLabel = createBandStyle(workbook, ACTUAL_COLOR, false, TOTAL_FILL);
        HSSFCellStyle totalVarianceLabel = createBandStyle(workbook, HSSFColor.BLACK.index, false, TOTAL_FILL);

        int endColsStart = 2 + (numPorts * 4);
        int remarksCol = endColsStart + 3;      // Sales remarks
        int tradeRemarksCol = remarksCol + 1;

        // Top Information - merged across the table so autoSizeColumn leaves the STATUS column alone
        getOrCreateRow(sheet, 1).setHeightInPoints(24);
        createMergedHeader(sheet, 1, 1, endColsStart + 2,
                "TEUS: " + String.format("%.0f", data.getHeader().getEff_teu()) + "   TON: " + String.format("%.0f", data.getHeader().getEff_teu_weight()),
                createTitleStyle(workbook));

        int r = 3; // Starting row for grid blocks

        // Track grand totals
        double[] colTeus = new double[numPorts];
        double[] colTon = new double[numPorts];
        double[] colRev = new double[numPorts];
        double[] colActTeus = new double[numPorts];
        double[] colActTon = new double[numPorts];
        double[] colActRev = new double[numPorts];
        double grandTotalTeus = 0, grandTotalTon = 0, grandTotalRev = 0;
        double grandActTeus = 0, grandActTon = 0, grandActRev = 0;

        for (int rowIdx = 0; rowIdx < numPorts; rowIdx++) {
            VoyEstWorksheetBean rowBean = matrix.get(rowIdx);
            String rowCode = rowBean.getPolCode();
            Map<String, Map<String, Object>> cells = rowBean.getCells();

            double rowTotalTeus = 0, rowTotalTon = 0, rowTotalRev = 0;
            double rowActTeus = 0, rowActTon = 0, rowActRev = 0;

            // --- Row 0: MAIN HEADERS ---
            createMergedHeader(sheet, r, 0, 0, "POL/POD", blueHeader, r + 1, 0);
            createMergedHeader(sheet, r, 1, 1, "STATUS", blueHeader, r + 1, 1);

            for (int colIdx = 0; colIdx < numPorts; colIdx++) {
                int colStart = 2 + (colIdx * 4);
                boolean isDiagonal = ports.get(colIdx).equals(rowCode);
                createMergedHeader(sheet, r, colStart, colStart + 3, ports.get(colIdx), isDiagonal ? diagonalHeader : blueHeader, r, colStart + 3);
            }

            createMergedHeader(sheet, r, endColsStart, endColsStart + 1, "TOTAL LOADING", blueHeader, r, endColsStart + 1);
            createMergedHeader(sheet, r, endColsStart + 2, endColsStart + 2, "TOTAL REVENUE", blueHeader, r + 1, endColsStart + 2);
            createMergedHeader(sheet, r, remarksCol, remarksCol, "SALES REMARKS", blueHeader, r + 1, remarksCol);
            createMergedHeader(sheet, r, tradeRemarksCol, tradeRemarksCol, "TRADE REMARKS", blueHeader, r + 1, tradeRemarksCol);

            // --- Row 1: SUB HEADERS ---
            for (int colIdx = 0; colIdx < numPorts; colIdx++) {
                int cStart = 2 + (colIdx * 4);
                createCellWithStyle(sheet, r + 1, cStart, "TEUS", subHeader);
                createCellWithStyle(sheet, r + 1, cStart + 1, "TON", subHeader);
                createCellWithStyle(sheet, r + 1, cStart + 2, "RATE", subHeader);
                createCellWithStyle(sheet, r + 1, cStart + 3, "REVENUE", subHeader);
            }
            createCellWithStyle(sheet, r + 1, endColsStart, "TEUS", subHeader);
            createCellWithStyle(sheet, r + 1, endColsStart + 1, "TON", subHeader);

            // --- Row 2: PERCENT ---
            createMergedHeader(sheet, r + 2, 0, 0, rowCode, subHeader, r + 5, 0);
            createCellWithStyle(sheet, r + 2, 1, "PERCENT", percentLabel);

            for (int colIdx = 0; colIdx < numPorts; colIdx++) {
                int cStart = 2 + (colIdx * 4);
                String colCode = ports.get(colIdx);
                boolean isDiagonal = colCode.equals(rowCode);

                if (isDiagonal) {
                    for (int x = 0; x < 4; x++) createCellWithStyle(sheet, r + 2, cStart + x, "", grayFill);
                } else {
                    createCellWithStyle(sheet, r + 2, cStart, String.format("%.0f", getMapValue(cells, colCode, "teuPercent")), percentStyle);
                    createCellWithStyle(sheet, r + 2, cStart + 1, String.format("%.0f", getMapValue(cells, colCode, "tonPercent")), percentStyle);
                    createCellWithStyle(sheet, r + 2, cStart + 2, "", labelStyle);
                    createCellWithStyle(sheet, r + 2, cStart + 3, "", labelStyle);
                }
            }

            // --- Rows 3,4,5: FORECAST / ACTUALS / VARIANCE ---
            createCellWithStyle(sheet, r + 3, 1, "FORECAST", proformaLabel);
            createCellWithStyle(sheet, r + 4, 1, "ACTUALS", actualLabel);
            createCellWithStyle(sheet, r + 5, 1, "VARIANCE", labelStyle);

            for (int colIdx = 0; colIdx < numPorts; colIdx++) {
                int cStart = 2 + (colIdx * 4);
                String colCode = ports.get(colIdx);

                if (colCode.equals(rowCode)) {
                    for (int x = 0; x < 4; x++) {
                        createCellWithStyle(sheet, r + 3, cStart + x, "", grayFill);
                        createCellWithStyle(sheet, r + 4, cStart + x, "", grayFill);
                        createCellWithStyle(sheet, r + 5, cStart + x, "", grayFill);
                    }
                } else {
                    double t = getMapValue(cells, colCode, "teus");
                    double ton = getMapValue(cells, colCode, "ton");
                    double rate = getMapValue(cells, colCode, "rate");
                    double rev = getMapValue(cells, colCode, "revenue");

                    double at = getMapValue(cells, colCode, "actTeus");
                    double aton = getMapValue(cells, colCode, "actTon");
                    double arate = getMapValue(cells, colCode, "actRate");
                    double arev = getMapValue(cells, colCode, "actRevenue");

                    createCellWithStyle(sheet, r + 3, cStart, String.format("%.0f", t), proformaStyle);
                    createCellWithStyle(sheet, r + 3, cStart + 1, String.format("%.0f", ton), proformaStyle);
                    createCellWithStyle(sheet, r + 3, cStart + 2, String.format("%.0f", rate), proformaStyle);
                    createCellWithStyle(sheet, r + 3, cStart + 3, String.format("%,.0f", rev), proformaStyle);

                    createCellWithStyle(sheet, r + 4, cStart, String.format("%.0f", at), actualStyle);
                    createCellWithStyle(sheet, r + 4, cStart + 1, String.format("%.0f", aton), actualStyle);
                    createCellWithStyle(sheet, r + 4, cStart + 2, String.format("%.0f", arate), actualStyle);
                    createCellWithStyle(sheet, r + 4, cStart + 3, String.format("%,.0f", arev), actualStyle);

                    // lifting more than forecast is the good outcome, so actual - forecast
                    writeVariance(varStyles, sheet, r + 5, cStart, at - t, "", 0);
                    writeVariance(varStyles, sheet, r + 5, cStart + 1, aton - ton, "", 0);
                    writeVariance(varStyles, sheet, r + 5, cStart + 2, arate - rate, "", 0);
                    writeVariance(varStyles, sheet, r + 5, cStart + 3, arev - rev, "", 0);

                    rowTotalTeus += t; rowTotalTon += ton; rowTotalRev += rev;
                    colTeus[colIdx] += t; colTon[colIdx] += ton; colRev[colIdx] += rev;

                    rowActTeus += at; rowActTon += aton; rowActRev += arev;
                    colActTeus[colIdx] += at; colActTon[colIdx] += aton; colActRev[colIdx] += arev;
                }
            }

            grandTotalTeus += rowTotalTeus;
            grandTotalTon += rowTotalTon;
            grandTotalRev += rowTotalRev;
            grandActTeus += rowActTeus;
            grandActTon += rowActTon;
            grandActRev += rowActRev;

            createCellWithStyle(sheet, r + 3, endColsStart, String.format("%.0f", rowTotalTeus), proformaStyle);
            createCellWithStyle(sheet, r + 3, endColsStart + 1, String.format("%.0f", rowTotalTon), proformaStyle);
            createCellWithStyle(sheet, r + 3, endColsStart + 2, String.format("%,.0f", rowTotalRev), proformaStyle);

            createCellWithStyle(sheet, r + 4, endColsStart, String.format("%.0f", rowActTeus), actualStyle);
            createCellWithStyle(sheet, r + 4, endColsStart + 1, String.format("%.0f", rowActTon), actualStyle);
            createCellWithStyle(sheet, r + 4, endColsStart + 2, String.format("%,.0f", rowActRev), actualStyle);

            writeVariance(varStyles, sheet, r + 5, endColsStart, rowActTeus - rowTotalTeus, "", 0);
            writeVariance(varStyles, sheet, r + 5, endColsStart + 1, rowActTon - rowTotalTon, "", 0);
            writeVariance(varStyles, sheet, r + 5, endColsStart + 2, rowActRev - rowTotalRev, "", 0);

            // one Sales and one Trade remark per POL, each spanning the four bands
            createMergedHeader(sheet, r + 2, remarksCol, remarksCol,
                    rowBean.getRemarks() != null ? rowBean.getRemarks() : "", remarkStyle, r + 5, remarksCol);
            createMergedHeader(sheet, r + 2, tradeRemarksCol, tradeRemarksCol,
                    rowBean.getTradeRemarks() != null ? rowBean.getTradeRemarks() : "", remarkStyle, r + 5, tradeRemarksCol);

            r += 7; // Skip to next block
        }

        // --- FOOTER: GRAND TOTALS ROWS ---
        createMergedHeader(sheet, r, 0, 0, "TOTAL", blueHeader, r + 2, 0);
        createCellWithStyle(sheet, r, 1, "FORECAST", totalProformaLabel);
        createCellWithStyle(sheet, r + 1, 1, "ACTUALS", totalActualLabel);
        createCellWithStyle(sheet, r + 2, 1, "VARIANCE", totalVarianceLabel);

        for (int colIdx = 0; colIdx < numPorts; colIdx++) {
            int cStart = 2 + (colIdx * 4);
            double rate = colTeus[colIdx] > 0 ? (colRev[colIdx] / colTeus[colIdx]) : 0;
            double actRate = colActTeus[colIdx] > 0 ? (colActRev[colIdx] / colActTeus[colIdx]) : 0;

            createCellWithStyle(sheet, r, cStart, String.format("%.0f", colTeus[colIdx]), totalProformaStyle);
            createCellWithStyle(sheet, r, cStart + 1, String.format("%.0f", colTon[colIdx]), totalProformaStyle);
            createCellWithStyle(sheet, r, cStart + 2, String.format("%.0f", rate), totalProformaStyle);
            createCellWithStyle(sheet, r, cStart + 3, String.format("%,.0f", colRev[colIdx]), totalProformaStyle);

            createCellWithStyle(sheet, r + 1, cStart, String.format("%.0f", colActTeus[colIdx]), totalActualStyle);
            createCellWithStyle(sheet, r + 1, cStart + 1, String.format("%.0f", colActTon[colIdx]), totalActualStyle);
            createCellWithStyle(sheet, r + 1, cStart + 2, String.format("%.0f", actRate), totalActualStyle);
            createCellWithStyle(sheet, r + 1, cStart + 3, String.format("%,.0f", colActRev[colIdx]), totalActualStyle);

            writeVariance(totalVarStyles, sheet, r + 2, cStart, colActTeus[colIdx] - colTeus[colIdx], "", 0);
            writeVariance(totalVarStyles, sheet, r + 2, cStart + 1, colActTon[colIdx] - colTon[colIdx], "", 0);
            writeVariance(totalVarStyles, sheet, r + 2, cStart + 2, actRate - rate, "", 0);
            writeVariance(totalVarStyles, sheet, r + 2, cStart + 3, colActRev[colIdx] - colRev[colIdx], "", 0);
        }

        createCellWithStyle(sheet, r, endColsStart, String.format("%.0f", grandTotalTeus), totalProformaStyle);
        createCellWithStyle(sheet, r, endColsStart + 1, String.format("%.0f", grandTotalTon), totalProformaStyle);
        createCellWithStyle(sheet, r, endColsStart + 2, String.format("%,.0f", grandTotalRev), totalProformaStyle);

        createCellWithStyle(sheet, r + 1, endColsStart, String.format("%.0f", grandActTeus), totalActualStyle);
        createCellWithStyle(sheet, r + 1, endColsStart + 1, String.format("%.0f", grandActTon), totalActualStyle);
        createCellWithStyle(sheet, r + 1, endColsStart + 2, String.format("%,.0f", grandActRev), totalActualStyle);

        writeVariance(totalVarStyles, sheet, r + 2, endColsStart, grandActTeus - grandTotalTeus, "", 0);
        writeVariance(totalVarStyles, sheet, r + 2, endColsStart + 1, grandActTon - grandTotalTon, "", 0);
        writeVariance(totalVarStyles, sheet, r + 2, endColsStart + 2, grandActRev - grandTotalRev, "", 0);

        // TOTAL OPS COST / FORECASTED GROSS PROFIT now sit on the VOYAGE COST - P&L sheet

        for (int i = 0; i <= tradeRemarksCol; i++) {
            sheet.autoSizeColumn(i);
        }
        sheet.setColumnWidth(remarksCol, 45 * 256);
        sheet.setColumnWidth(tradeRemarksCol, 45 * 256);
    }

    private double getMapValue(Map<String, Map<String, Object>> cells, String colCode, String key) {
        if (cells == null || !cells.containsKey(colCode)) return 0;
        Map<String, Object> innerMap = cells.get(colCode);
        if (innerMap == null || !innerMap.containsKey(key)) return 0;
        
        Object val = innerMap.get(key);
        if (val instanceof Number) return ((Number) val).doubleValue();
        try {
            return Double.parseDouble(val.toString());
        } catch (Exception e) {
            return 0;
        }
    }

    // ==========================================
    // UTILITY / STYLING METHODS
    // ==========================================

    private HSSFRow getOrCreateRow(HSSFSheet sheet, int rowIndex) {
        HSSFRow row = sheet.getRow(rowIndex);
        if (row == null) row = sheet.createRow(rowIndex);
        return row;
    }

    private void createCellWithStyle(HSSFSheet sheet, int rowIndex, int colIndex, String value, HSSFCellStyle style) {
        HSSFRow row = getOrCreateRow(sheet, rowIndex);
        HSSFCell cell = row.createCell(colIndex);
        cell.setCellValue(value);
        cell.setCellStyle(style);
    }

    // Merges horizontal OR horizontal+vertical based on provided range
    private void createMergedHeader(HSSFSheet sheet, int r1, int c1, int c2, String text, HSSFCellStyle style, int r2, int c_end) {
        HSSFRow row = getOrCreateRow(sheet, r1);
        HSSFCell firstCell = row.createCell(c1);
        firstCell.setCellValue(text);
        firstCell.setCellStyle(style);
        
        // Apply borders across all cells in the merged region
        for (int rowIdx = r1; rowIdx <= r2; rowIdx++) {
            HSSFRow r = getOrCreateRow(sheet, rowIdx);
            for (int colIdx = c1; colIdx <= c_end; colIdx++) {
                if(rowIdx == r1 && colIdx == c1) continue; 
                r.createCell(colIdx).setCellStyle(style);
            }
        }
        if (r1 != r2 || c1 != c_end) {
            sheet.addMergedRegion(new CellRangeAddress(r1, r2, c1, c_end));
        }
    }
    
    // Original helper for horizontal-only merges
    private void createMergedHeader(HSSFSheet sheet, int rowNum, int colStart, int colEnd, String text, HSSFCellStyle style) {
        createMergedHeader(sheet, rowNum, colStart, colEnd, text, style, rowNum, colEnd);
    }

    private void applyBorders(HSSFCellStyle style) {
        style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
        style.setBorderTop(HSSFCellStyle.BORDER_THIN);
        style.setBorderRight(HSSFCellStyle.BORDER_THIN);
        style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
        style.setBottomBorderColor(BORDER_COLOR);
        style.setTopBorderColor(BORDER_COLOR);
        style.setRightBorderColor(BORDER_COLOR);
        style.setLeftBorderColor(BORDER_COLOR);
    }

    private HSSFCellStyle createColorHeaderStyle(HSSFWorkbook workbook, short bgColor, short fontColor) {
        HSSFCellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBoldweight(Font.BOLDWEIGHT_BOLD);
        font.setColor(fontColor);
        style.setFont(font);
        style.setFillForegroundColor(bgColor);
        style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
        style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
        applyBorders(style);
        return style;
    }

    /* Proforma prints blue, actuals lavender, variance green when favourable and red when not. */
    private static final short PROFORMA_COLOR = HSSFColor.BLUE.index;
    private static final short ACTUAL_COLOR = HSSFColor.LAVENDER.index;
    private static final short VAR_POS_COLOR = HSSFColor.GREEN.index;
    private static final short VAR_NEG_COLOR = HSSFColor.RED.index;

    /* Same scheme as the WPR export: navy heading with white text, light-blue subheading with navy text. */
    private static final short HEADER_TEXT = HSSFColor.DARK_BLUE.index;
    private static final short HEADER_FILL = HSSFColor.ROYAL_BLUE.index;
    private static final short SUB_HEADER_FILL = HSSFColor.CORNFLOWER_BLUE.index;
    private static final short DIAGONAL_HEADER_FILL = HSSFColor.BLUE_GREY.index;
    private static final short GREY_FILL = HSSFColor.GREY_25_PERCENT.index;
    private static final short TOTAL_FILL = HSSFColor.LIGHT_CORNFLOWER_BLUE.index;
    private static final short BORDER_COLOR = HSSFColor.GREY_40_PERCENT.index;

    /*
     * An .xls only has 56 indexed colours, so the softer shades are written over the slots above
     * for this workbook alone - the HSSFColor names no longer describe the exact shade.
     */
    private void applySoftPalette(HSSFWorkbook workbook) {
        HSSFPalette palette = workbook.getCustomPalette();
        tint(palette, PROFORMA_COLOR, 0x2E, 0x75, 0xB6);
        tint(palette, ACTUAL_COLOR, 0x8E, 0x7C, 0xC3);
        tint(palette, VAR_POS_COLOR, 0x54, 0x82, 0x35);
        tint(palette, VAR_NEG_COLOR, 0xC0, 0x50, 0x4D);
        tint(palette, HEADER_TEXT, 0x1F, 0x38, 0x64);
        tint(palette, HEADER_FILL, 0x26, 0x35, 0x48);
        tint(palette, SUB_HEADER_FILL, 0xD9, 0xE1, 0xF2);
        tint(palette, DIAGONAL_HEADER_FILL, 0x84, 0x97, 0xB0);
        tint(palette, GREY_FILL, 0xE7, 0xE6, 0xE6);
        tint(palette, TOTAL_FILL, 0xEE, 0xF3, 0xFA);
        tint(palette, BORDER_COLOR, 0xBF, 0xBF, 0xBF);
    }

    private void tint(HSSFPalette palette, short index, int red, int green, int blue) {
        palette.setColorAtIndex(index, (byte) red, (byte) green, (byte) blue);
    }

    private HSSFCellStyle createBandStyle(HSSFWorkbook workbook, short fontColor, boolean rightAligned) {
        HSSFCellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBoldweight(Font.BOLDWEIGHT_BOLD);
        font.setColor(fontColor);
        style.setFont(font);
        style.setAlignment(rightAligned ? HSSFCellStyle.ALIGN_RIGHT : HSSFCellStyle.ALIGN_LEFT);
        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
        applyBorders(style);
        return style;
    }

    private HSSFCellStyle createBandStyle(HSSFWorkbook workbook, short fontColor, boolean rightAligned, short fillColor) {
        HSSFCellStyle style = createBandStyle(workbook, fontColor, rightAligned);
        style.setFillForegroundColor(fillColor);
        style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
        return style;
    }

    /* [positive, negative, zero] - built once per section, HSSF only allows 4000 styles per book. */
    private HSSFCellStyle[] createVarianceStyles(HSSFWorkbook workbook) {
        return new HSSFCellStyle[] {
            createBandStyle(workbook, VAR_POS_COLOR, true),
            createBandStyle(workbook, VAR_NEG_COLOR, true),
            createBandStyle(workbook, HSSFColor.BLACK.index, true)
        };
    }

    private HSSFCellStyle[] createVarianceStyles(HSSFWorkbook workbook, short fillColor) {
        return new HSSFCellStyle[] {
            createBandStyle(workbook, VAR_POS_COLOR, true, fillColor),
            createBandStyle(workbook, VAR_NEG_COLOR, true, fillColor),
            createBandStyle(workbook, HSSFColor.BLACK.index, true, fillColor)
        };
    }

    private void writeVariance(HSSFCellStyle[] varStyles, HSSFSheet sheet, int rowIndex, int colIndex,
                               double value, String prefix, int decimals) {
        writeVariance(varStyles, sheet, rowIndex, colIndex, value, prefix, decimals, "");
    }

    private void writeVariance(HSSFCellStyle[] varStyles, HSSFSheet sheet, int rowIndex, int colIndex,
                               double value, String prefix, int decimals, String suffix) {
        HSSFCellStyle style = value > 0 ? varStyles[0] : (value < 0 ? varStyles[1] : varStyles[2]);
        String text = prefix + String.format("%,." + decimals + "f", value) + suffix;
        createCellWithStyle(sheet, rowIndex, colIndex, text, style);
    }

    /* Report banner - large navy text, no borders, like the WPR export title. */
    private HSSFCellStyle createTitleStyle(HSSFWorkbook workbook) {
        HSSFCellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBoldweight(Font.BOLDWEIGHT_BOLD);
        font.setColor(HEADER_TEXT);
        font.setFontHeightInPoints((short) 16);
        style.setFont(font);
        style.setAlignment(HSSFCellStyle.ALIGN_LEFT);
        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
        return style;
    }

    private HSSFCellStyle createLabelStyle(HSSFWorkbook workbook) {
        HSSFCellStyle style = workbook.createCellStyle();
        style.setAlignment(HSSFCellStyle.ALIGN_LEFT);
        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
        applyBorders(style);
        return style;
    }

    private HSSFCellStyle createNumberStyle(HSSFWorkbook workbook, boolean isInteger) {
        HSSFCellStyle style = workbook.createCellStyle();
        style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
        applyBorders(style);
        return style;
    }

    private HSSFCellStyle createFooterStyle(HSSFWorkbook workbook) {
        HSSFCellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBoldweight(Font.BOLDWEIGHT_BOLD);
        style.setFont(font);
        style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
        style.setFillForegroundColor(TOTAL_FILL);
        style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
        applyBorders(style);
        return style;
    }
    
	
}
