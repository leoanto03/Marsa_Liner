package com.feedertech.reports.finance.MisReport;

import java.io.ByteArrayOutputStream;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocListener;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service("misReportService")
public class MisReportServiceImpl implements MisReportService {

    @Autowired
    private MisReportDao misReportDao;

    // ── RGB colour constants ───────────────────────────────────────────────
    private static final byte[] C_DARK_BLUE  = {(byte)31,  (byte)73,  (byte)125};
    private static final byte[] C_NAVY_BLUE  = {(byte)0,   (byte)32,  (byte)96 };
    private static final byte[] C_LIGHT_BLUE = {(byte)189, (byte)215, (byte)238};
    private static final byte[] C_YELLOW     = {(byte)255, (byte)255, (byte)0  };
    private static final byte[] C_GREEN      = {(byte)0,   (byte)176, (byte)80 };
    private static final byte[] C_RED        = {(byte)255, (byte)0,   (byte)0  };
    private static final byte[] C_GREY       = {(byte)217, (byte)217, (byte)217};
    private static final byte[] C_WHITE      = {(byte)255, (byte)255, (byte)255};
    private static final byte[] C_BLACK      = {(byte)0,   (byte)0,   (byte)0  };
    // Client requirement 2 (2026-10-09): the yellow total / gross-profit bands on
    // the P&L sheets, and the solid-green vessel band on sheets 4 and 5, both
    // become light green. C_YELLOW is still used by provision() on sheets 7+.
    private static final byte[] C_LIGHT_GREEN = {(byte)198, (byte)239, (byte)206};
    private static final byte[] C_DARK_GREEN  = {(byte)55,  (byte)86,  (byte)35 };

    // ── iText PDF colours ─────────────────────────────────────────────────
    private static final BaseColor P_DARK_BLUE  = new BaseColor(31,  73,  125);
    private static final BaseColor P_NAVY       = new BaseColor(0,   32,  96 );
    private static final BaseColor P_LIGHT_BLUE = new BaseColor(189, 215, 238);
    private static final BaseColor P_YELLOW     = new BaseColor(255, 255, 0  );
    private static final BaseColor P_GREEN      = new BaseColor(0,   176, 80 );
    private static final BaseColor P_RED        = new BaseColor(255, 0,   0  );
    private static final BaseColor P_GREY       = new BaseColor(217, 217, 217);
    private static final BaseColor P_WHITE      = BaseColor.WHITE;
    private static final BaseColor P_BLACK      = BaseColor.BLACK;
    private static final BaseColor P_LIGHT_GREEN= new BaseColor(198, 239, 206);
    private static final BaseColor P_DARK_GREEN = new BaseColor(55,  86,  35 );

    // ======================================================================
    // Service interface methods
    // ======================================================================

    @Override
    public List<Map<String, Object>> getCompanyList() {
        return misReportDao.getCompanyList();
    }


    // ======================================================================
    // On-screen tabs (client requirement 1)
    //
    // The workbook builders below write POI cells directly, so none of the
    // sheets had a data-only form that a screen could render. These methods
    // return the same rows the builders consume, each tagged with the _style
    // the Excel builder would have applied, so the tabbed screen and the
    // workbook stay visually consistent from one source of truth.
    // ======================================================================

    private static final String[] SHEET_TITLES = {
        "",
        "Monthly profit & Loss Statement",
        "Comparative P&L FS PG-2",
        "Comparative P&L FS PG-3",
        "Notes to FS PG-4",
        "Notes to FS PG-5",
        "Notes to FS PG-6"
    };

    @Override
    public Map<String,Object> getSheetData(int sheet, String companyCode,
                                            String fromDate, String toDate) {
        Map<String,Object> out = new LinkedHashMap<String,Object>();
        out.put("sheet",    Integer.valueOf(sheet));
        out.put("title",    sheet >= 1 && sheet <= 6 ? SHEET_TITLES[sheet] : "");
        out.put("company",  resolveCompanyName(companyCode));
        out.put("fromDate", fromDate);
        out.put("toDate",   toDate);

        if (sheet == 1 || sheet == 6) {
            List<Map<String,Object>> src = misReportDao.getPlSingle(companyCode, fromDate, toDate);
            out.put("columns", cols(new String[][]{
                    {"notes","Notes","text"}, {"particulars","Particulars","text"},
                    {"aed","AED","num"},      {"usd","US $","num"}}));
            out.put("rows", sheet == 1 ? plSingleRows(src) : plNotesRows(src));

        } else if (sheet == 2 || sheet == 3) {
            List<Map<String,Object>> src = misReportDao.getPlMonthly(companyCode, fromDate, toDate);
            List<String> keys   = monthCols(src);
            List<String> labels = monthHeaderLabels(keys);
            out.put("columns", monthlyColumns(keys, labels));
            out.put("rows",    monthlyRows(src, keys, sheet));
            if (sheet == 3) {
                // second block of PG-3: voyages per vessel per month
                out.put("vesselRows", vesselMonthlyRows(
                        misReportDao.getVesselMonthly(fromDate, toDate), keys));
            }

        } else if (sheet == 4) {
            out.put("columns", cols(new String[][]{
                    {"sub_order","#","text"},  {"particulars","Particulars","text"},
                    {"rev_type","Type","text"},{"aed","AED","num"}, {"usd","US $","num"}}));
            out.put("rows", sheet4Rows(misReportDao.getSheet4(companyCode, fromDate, toDate)));

        } else if (sheet == 5) {
            out.put("columns", cols(new String[][]{
                    {"sub_order","#","text"}, {"particulars","Particulars","text"},
                    {"aed","AED","num"},      {"usd","US $","num"}}));
            out.put("rows", sheet5Rows(misReportDao.getSheet5(companyCode, fromDate, toDate)));
        }
        return out;
    }

    @Override
    public List<Map<String,Object>> getVesselVoyageStatus(String companyCode,
                                                           String fromDate, String toDate) {
        return misReportDao.getVesselVoyageStatus(companyCode, fromDate, toDate);
    }

    @Override
    public Map<String,Object> getVoyageBls(String voyageCode) {
        List<Map<String,Object>> src = misReportDao.getVoyageBlStatus(voyageCode);

        List<Map<String,Object>> rows = new ArrayList<Map<String,Object>>();
        int invoiced = 0, pending = 0;
        for (Map<String,Object> b : src) {
            Map<String,Object> row = new LinkedHashMap<String,Object>(b);
            row.put("bl_date", fmtDate(b.get("bl_date")));
            if (Boolean.TRUE.equals(b.get("is_pending"))) { pending++; } else { invoiced++; }
            rows.add(row);
        }

        Map<String,Object> out = new LinkedHashMap<String,Object>();
        out.put("voyageCode", voyageCode);
        out.put("rows",       rows);
        // counted here rather than on the screen so the popup header cannot
        // drift from the rows below it
        out.put("total",      Integer.valueOf(rows.size()));
        out.put("invoiced",   Integer.valueOf(invoiced));
        out.put("pending",    Integer.valueOf(pending));
        return out;
    }

    @Override
    public List<Map<String,Object>> getPlVoyages(String companyCode,
                                                  String fromDate, String toDate) {
        return misReportDao.getPlSingleVoyage(companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String,Object>> getSailingMonths(String companyCode) {
        return misReportDao.getSailingMonths(companyCode);
    }

    @Override
    public Map<String,Object> getVoyageProfitability(String companyCode, String vesselCode,
                                                      String voyageCode, String fromDate,
                                                      String toDate) {
        Map<String,Object> out = new LinkedHashMap<String,Object>();
        out.put("vesselCode", vesselCode);
        out.put("voyageCode", voyageCode);

        /*
         * The clicked row may be a whole IMR cycle. The Vessel/Voyage list
         * reports a cycle as ONE row - its main voyage, with the third-party
         * voyages combined in - and quotes TDR and Invoice counts for all of
         * them, so reporting only the clicked voyage here left tab 7 visibly
         * disagreeing with the list above it.
         *
         * fn_mis_cycle_voyages answers what the row covers, using the same swap
         * tables the list itself uses, and returns the voyage on its own when
         * it is not on a cycle - so there is no special case below.
         */
        List<Map<String,Object>> cycle = misReportDao.getCycleVoyages(voyageCode);
        if (cycle == null || cycle.isEmpty()) {
            cycle = new ArrayList<Map<String,Object>>();
            Map<String,Object> self = new LinkedHashMap<String,Object>();
            self.put("voyage_id", voyageCode);
            self.put("vessel_id", vesselCode);
            self.put("is_main",   Boolean.TRUE);
            self.put("cycle",     "");
            cycle.add(self);
        }

        // fetched once and reused for every voyage in the cycle
        Map<String,String> cnMap = misReportDao.getCreditNoteInvoiceMap();

        double tiu = 0, tia = 0, teu = 0, tea = 0;
        List<Map<String,Object>> rows = new ArrayList<Map<String,Object>>();
        List<String> covered   = new ArrayList<String>();
        String       cycleName = "";
        String       mainVoyage = voyageCode, mainVessel = vesselCode;
        int sl = 1;

        for (Map<String,Object> cv : cycle) {
            String vCode = str(cv,"voyage_id");
            String vVsl  = str(cv,"vessel_id");
            if (vCode == null || vCode.length() == 0) { continue; }
            if (cycleName.length() == 0) { cycleName = str(cv,"cycle"); }
            if (Boolean.TRUE.equals(cv.get("is_main"))) {
                mainVoyage = vCode;
                mainVessel = vVsl;
            }
            covered.add(vCode);

            List<Map<String,Object>> prof = netCreditNotes(
                    misReportDao.getProfitabilitySummaryWithoutDaterange(companyCode, vVsl, vCode),
                    cnMap);

            // sl_no runs across the whole cycle, sl_voy restarts at 1 for each
            // voyage in it, so a line can be cited either way
            int slv = 1;
            boolean firstOfVoyage = true;
            for (Map<String,Object> pr : prof) {
                String cust = str(pr,"customer"), sup = str(pr,"supplier");
                boolean isProv = (cust != null && cust.toUpperCase().contains("PROVISION"))
                              || (sup  != null && sup.toUpperCase().contains("PROVISION"));
                Map<String,Object> row = new LinkedHashMap<String,Object>(pr);
                row.put("sl_no",       Integer.valueOf(sl++));
                row.put("sl_voy",      Integer.valueOf(slv++));
                row.put("voucher_dt",  fmtDate(pr.get("voucher_dt")));
                row.put("_style",      isProv ? "provision" : "data");
                // rule above the first line of each voyage, so a merged cycle
                // reads as its parts rather than one undivided list
                if (firstOfVoyage) { row.put("_first", Boolean.TRUE); firstOfVoyage = false; }
                rows.add(row);
                tiu += toD(pr.get("income_usd"));  tia += toD(pr.get("income_aed"));
                teu += toD(pr.get("expense_usd")); tea += toD(pr.get("expense_aed"));
            }
        }
        out.put("rows", rows);
        out.put("cycle", cycleName);
        out.put("voyagesCovered", covered);
        // the Voyage Information block below describes one ship's trip, so it
        // stays with the main voyage - the same one the list takes Port Calls,
        // Rotation and Cost Validation from
        out.put("voyageCode", mainVoyage);
        out.put("vesselCode", mainVessel);

        Map<String,Object> tot = new LinkedHashMap<String,Object>();
        tot.put("income_usd", Double.valueOf(tiu)); tot.put("income_aed", Double.valueOf(tia));
        tot.put("expense_usd",Double.valueOf(teu)); tot.put("expense_aed",Double.valueOf(tea));
        tot.put("net_usd",    Double.valueOf(tiu - teu));
        tot.put("net_aed",    Double.valueOf(tia - tea));
        out.put("totals", tot);

        List<Map<String,Object>> vi = misReportDao.getVoyageInfo(mainVessel, mainVoyage, fromDate, toDate);
        if (!vi.isEmpty()) {
            Map<String,Object> v0 = vi.get(0);
            Map<String,Object> info = new LinkedHashMap<String,Object>();
            info.put("voyage_route",      str(v0,"voyage_route"));
            info.put("sailing_date",      fmtDate(v0.get("sailing_date")));
            info.put("voyage_total_days", str(v0,"voyage_total_days"));
            info.put("total_teus_loaded", str(v0,"total_teus_loaded"));
            info.put("full",              str(v0,"full"));
            info.put("empty",             str(v0,"empty"));
            info.put("bunker_fo",         str(v0,"bunker_consumption_fo"));
            info.put("bunker_do",         str(v0,"bunker_consumption_do"));
            out.put("voyageInfo", info);
        }
        return out;
    }

    /* ---------- row shaping, mirroring the Excel builders ---------------- */

    private List<Map<String,Object>> cols(String[][] defs) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        for (String[] d : defs) {
            Map<String,Object> c = new LinkedHashMap<String,Object>();
            c.put("key", d[0]); c.put("label", d[1]); c.put("type", d[2]);
            out.add(c);
        }
        return out;
    }

    private List<Map<String,Object>> monthlyColumns(List<String> keys, List<String> labels) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        Map<String,Object> first = new LinkedHashMap<String,Object>();
        first.put("key","particulars"); first.put("label","Particulars"); first.put("type","text");
        out.add(first);
        for (int i = 0; i < keys.size(); i++) {
            Map<String,Object> c = new LinkedHashMap<String,Object>();
            c.put("key", keys.get(i));
            c.put("label", labels.get(i));   // uppercase month, requirement 9
            c.put("type","num");
            out.add(c);
        }
        Map<String,Object> cum = new LinkedHashMap<String,Object>();
        cum.put("key","cumulative"); cum.put("label","Cumulative"); cum.put("type","num");
        out.add(cum);
        return out;
    }

    /** Same classification buildExSheet1 applies. */
    private List<Map<String,Object>> plSingleRows(List<Map<String,Object>> src) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        for (Map<String,Object> row : src) {
            String pt = str(row,"particulars");
            boolean tot = pt != null && pt.toLowerCase().startsWith("total");
            boolean gp  = pt != null && pt.toLowerCase().contains("gross profit");
            boolean sec = toInt(row,"sub_order") == 0 && !tot;
            out.add(styled(row, tot ? "total" : gp ? "gross" : sec ? "section" : "data"));
        }
        return out;
    }

    /** Same slice buildExSheet6 takes: main_order 4 up to and including 8, no gross profit. */
    private List<Map<String,Object>> plNotesRows(List<Map<String,Object>> src) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        boolean inRange = false;
        for (Map<String,Object> row : src) {
            int mo = toInt(row,"main_order");
            String pt = str(row,"particulars");
            if (mo == 4) inRange = true;
            if (!inRange) continue;
            if (pt != null && pt.toLowerCase().contains("gross profit")) continue;
            boolean tot = pt != null && pt.toLowerCase().startsWith("total");
            boolean sec = toInt(row,"sub_order") == 0 && !tot;
            out.add(styled(row, tot ? "total" : sec ? "section" : "data"));
            if (mo == 8) break;
        }
        Map<String,Object> note = new LinkedHashMap<String,Object>();
        note.put("particulars", "The exchange rate: 1 USD = 3.6725 AED");
        note.put("_style", "note");
        out.add(note);
        return out;
    }

    /** Sheet 2 takes every row; sheet 3 starts at the first main_order >= 8, as buildExSheet3 does. */
    private List<Map<String,Object>> monthlyRows(List<Map<String,Object>> src,
                                                  List<String> keys, int sheet) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        boolean started = (sheet == 2);
        for (Map<String,Object> row : src) {
            if (!started) {
                if (toInt(row,"main_order") < 8) continue;
                started = true;
            }
            String pt = str(row,"particulars");
            boolean tot = pt != null && pt.toLowerCase().startsWith("total");
            boolean net = pt != null && pt.toLowerCase().contains("net profit");
            boolean gp  = pt != null && pt.toLowerCase().contains("gross profit");
            boolean sec = toInt(row,"sub_order") == 0 && !tot;
            Map<String,Object> r = new LinkedHashMap<String,Object>();
            r.put("particulars", pt);
            for (String k : keys) r.put(k, row.get(k));
            r.put("cumulative", row.get("cumulative"));
            r.put("_style", tot || net ? "total" : gp ? "gross" : sec ? "section" : "data");
            out.add(r);
        }
        return out;
    }

    /** PG-3 voyage information block, plus the Total Voyage / Month row buildExSheet3 computes. */
    private List<Map<String,Object>> vesselMonthlyRows(List<Map<String,Object>> src,
                                                        List<String> keys) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        double[] sums = new double[keys.size()];
        double cumSum = 0;
        for (Map<String,Object> vrow : src) {
            Map<String,Object> r = new LinkedHashMap<String,Object>();
            r.put("particulars", str(vrow,"vessel_name"));
            for (int i = 0; i < keys.size(); i++) {
                Object v = vrow.get(keys.get(i));
                r.put(keys.get(i), v);
                sums[i] += toD(v);
            }
            r.put("cumulative", vrow.get("cumulative"));
            cumSum += toD(vrow.get("cumulative"));
            r.put("_style","data");
            out.add(r);
        }
        Map<String,Object> t = new LinkedHashMap<String,Object>();
        t.put("particulars","Total Voyage / Month");
        for (int i = 0; i < keys.size(); i++) t.put(keys.get(i), Double.valueOf(sums[i]));
        t.put("cumulative", Double.valueOf(cumSum));
        t.put("_style","total");
        out.add(t);
        return out;
    }

    /** Mirrors buildExSheet4: month band, REVENUE / COST OF REVENUE section, vessel band, data. */
    private List<Map<String,Object>> sheet4Rows(List<Map<String,Object>> src) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        String curMth = null, curSec = null, curVo = null;
        for (Map<String,Object> row : src) {
            String mth = str(row,"sailing_month_label");
            String mo  = str(row,"main_order"), vo = str(row,"vessel_order");
            if (!mth.equals(curMth)) {
                out.add(band("month", mth)); curMth = mth; curSec = null; curVo = null;
            }
            if (!mo.equals(curSec)) {
                // "group", not "section": on sheets 1/2/3/6 a section row is a real
                // P&L line that CARRIES AMOUNTS (Net Profit/(Loss), Profit before
                // Depreciation, ...). Only these synthesized caption rows span the
                // full width, so they need a style of their own.
                out.add(band("group", str(row,"rev_type"))); curSec = mo; curVo = null;
            }
            if (!vo.equals(curVo)) {
                out.add(band("vessel", str(row,"vessel_name"))); curVo = vo;
            }
            String pt = str(row,"particulars");
            boolean tot = pt != null && pt.toLowerCase().startsWith("total");
            out.add(styled(row, tot ? "total" : "data"));
        }
        return out;
    }

    /** Mirrors buildExSheet5: month band, vessel band, data, and the grand total last. */
    private List<Map<String,Object>> sheet5Rows(List<Map<String,Object>> src) {
        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        String curMth = null, curVo = null;
        for (Map<String,Object> row : src) {
            String mth = str(row,"sailing_month_label");
            String vo  = str(row,"vessel_order");
            String vn  = str(row,"vessel_name"), pt = str(row,"particulars");

            boolean grand = (pt == null || pt.trim().length() == 0)
                            && vn != null && vn.toLowerCase().startsWith("total");
            if (grand) {
                Map<String,Object> g = styled(row, "total");
                g.put("particulars", vn);
                out.add(g);
                continue;
            }
            if (!mth.equals(curMth)) {
                out.add(band("month", mth)); curMth = mth; curVo = null;
            }
            if (vo != null && !vo.equals(curVo)) {
                out.add(band("vessel", vn)); curVo = vo;
            }
            boolean tot = pt != null && pt.toLowerCase().startsWith("total");
            out.add(styled(row, tot ? "total" : "data"));
        }
        return out;
    }

    private Map<String,Object> band(String style, String label) {
        Map<String,Object> r = new LinkedHashMap<String,Object>();
        r.put("particulars", label);
        r.put("_style", style);
        return r;
    }

    private Map<String,Object> styled(Map<String,Object> row, String style) {
        Map<String,Object> r = new LinkedHashMap<String,Object>(row);
        r.put("_style", style);
        return r;
    }

    @Override
    public byte[] generateExcel(String companyCode, String fromDate, String toDate)
            throws Exception {

        String compName = resolveCompanyName(companyCode);

        List<Map<String, Object>> plSingle   = misReportDao.getPlSingle(companyCode, fromDate, toDate);
        List<Map<String, Object>> plMonthly  = misReportDao.getPlMonthly(companyCode, fromDate, toDate);
        List<Map<String, Object>> vesselMth  = misReportDao.getVesselMonthly(fromDate, toDate);
        List<Map<String, Object>> sheet4Data = misReportDao.getSheet4(companyCode, fromDate, toDate);
        List<Map<String, Object>> sheet5Data = misReportDao.getSheet5(companyCode, fromDate, toDate);
        List<Map<String, Object>> voyageList = misReportDao.getVoyageList(companyCode, fromDate, toDate);

        XSSFWorkbook wb = new XSSFWorkbook();

        buildExSheet1(wb, plSingle,   compName, fromDate, toDate);
        buildExSheet2(wb, plMonthly,  compName, fromDate, toDate);
        buildExSheet3(wb, plMonthly, vesselMth, compName, fromDate, toDate);
        buildExSheet4(wb, sheet4Data, compName, fromDate, toDate);
        buildExSheet5(wb, sheet5Data, compName, fromDate, toDate);
        buildExSheet6(wb, plSingle,   compName, fromDate, toDate);

        // Sheets FS PG-7, FS PG-8, FS PG-9, … — 2 voyages per sheet, dynamic
        // Credit note -> invoice map, fetched once (tens of rows) and reused for
        // every voyage sheet. Client requirement 8.
        Map<String, String> cnMap = misReportDao.getCreditNoteInvoiceMap();

        final int VOYAGES_PER_SHEET = 2;
        int sheetPageNo = 7;
        for (int i = 0; i < voyageList.size(); i += VOYAGES_PER_SHEET) {
            int toIdx = Math.min(i + VOYAGES_PER_SHEET, voyageList.size());
            List<Map<String, Object>> chunk = voyageList.subList(i, toIdx);
            String sheetTitle = "FS PG-" + sheetPageNo;
            buildExVoyageSheet(wb, sheetTitle, chunk, companyCode, compName, fromDate, toDate, cnMap);
            sheetPageNo++;
        }

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        wb.write(bos);
        bos.close();
        return bos.toByteArray();
    }

    @Override
    public byte[] generatePdf(String companyCode, String fromDate, String toDate)
            throws Exception {

        String compName = resolveCompanyName(companyCode);

        List<Map<String, Object>> plSingle   = misReportDao.getPlSingle(companyCode, fromDate, toDate);
        List<Map<String, Object>> plMonthly  = misReportDao.getPlMonthly(companyCode, fromDate, toDate);
        List<Map<String, Object>> vesselMth  = misReportDao.getVesselMonthly(fromDate, toDate);
        List<Map<String, Object>> sheet4Data = misReportDao.getSheet4(companyCode, fromDate, toDate);
        List<Map<String, Object>> sheet5Data = misReportDao.getSheet5(companyCode, fromDate, toDate);
        List<Map<String, Object>> voyageList = misReportDao.getVoyageList(companyCode, fromDate, toDate);

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        Document doc = new Document(PageSize.A3.rotate(), 20, 20, 40, 30);
        PdfWriter.getInstance(doc, bos);
        doc.open();

        buildPdfSheet1(doc, plSingle,   compName, fromDate, toDate);
        doc.newPage();
        buildPdfSheet2(doc, plMonthly,  compName, fromDate, toDate);
        doc.newPage();
        buildPdfSheet3(doc, plMonthly, vesselMth, compName, fromDate, toDate);
        doc.newPage();
        buildPdfSheet4(doc, sheet4Data, compName, fromDate, toDate);
        doc.newPage();
        buildPdfSheet5(doc, sheet5Data, compName, fromDate, toDate);
        doc.newPage();
        buildPdfSheet6(doc, plSingle,   compName, fromDate, toDate);
        doc.newPage();
        buildPdfVoyageSheets(doc, voyageList, companyCode, compName, fromDate, toDate,
                             misReportDao.getCreditNoteInvoiceMap());

        doc.close();
        return bos.toByteArray();
    }

    // ======================================================================
    // Excel – inner style factory
    // ======================================================================

    /** Creates all cell styles for one workbook. New instance per sheet-build call. */
    private final class ES {

        private final XSSFWorkbook wb;

        ES(XSSFWorkbook wb) { this.wb = wb; }

        // ── font ──────────────────────────────────────────────────────────
        XSSFFont font(byte[] rgb, boolean bold, int sz) {
            XSSFFont f = wb.createFont();
            f.setFontName("Calibri");
            f.setFontHeightInPoints((short) sz);
            f.setBold(bold);
            if (rgb != null) {
            	f.getCTFont().addNewColor().setRgb(rgb);
            }
            return f;
        }

        // ── base style ────────────────────────────────────────────────────
        XSSFCellStyle base(byte[] bgRgb, byte[] fgRgb, boolean bold, int sz,
                           HorizontalAlignment ha) {
            XSSFCellStyle s = wb.createCellStyle();
            if (bgRgb != null) {
                s.setFillForegroundColor(new XSSFColor(bgRgb));
                s.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            } else {
            	 s.setFillForegroundColor(new XSSFColor(new byte[]{(byte)255, (byte)255, (byte)255}));
                 s.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            }
            s.setFont(font(fgRgb, bold, sz));
            s.setAlignment(ha);
            s.setVerticalAlignment(VerticalAlignment.CENTER);
            s.setWrapText(true);
            border(s, BorderStyle.THIN, IndexedColors.GREY_25_PERCENT.getIndex());
            return s;
        }

        private void border(XSSFCellStyle s, BorderStyle bs, short color) {
            s.setBorderTop(bs);    s.setTopBorderColor(color);
            s.setBorderBottom(bs); s.setBottomBorderColor(color);
            s.setBorderLeft(bs);   s.setLeftBorderColor(color);
            s.setBorderRight(bs);  s.setRightBorderColor(color);
        }

        // ── named styles ──────────────────────────────────────────────────
        XSSFCellStyle hdrComp()  { return base(C_DARK_BLUE,  C_WHITE, true,  13, HorizontalAlignment.CENTER); }
        XSSFCellStyle hdrTitle() { return base(C_DARK_BLUE,  C_WHITE, true,  11, HorizontalAlignment.CENTER); }
        XSSFCellStyle hdrSub()   { return base(C_DARK_BLUE,  C_WHITE, false,  9, HorizontalAlignment.CENTER); }
        XSSFCellStyle colHdr()   { return base(C_DARK_BLUE,  C_WHITE, true,   9, HorizontalAlignment.LEFT);   }
        XSSFCellStyle colHdrC()  { XSSFCellStyle s=colHdr(); s.setAlignment(HorizontalAlignment.CENTER); return s; }
        XSSFCellStyle colHdrR()  { XSSFCellStyle s=colHdr(); s.setAlignment(HorizontalAlignment.RIGHT);  return s; }
        XSSFCellStyle section()  { return base(C_LIGHT_BLUE, C_DARK_BLUE, true,  9, HorizontalAlignment.LEFT); }
        XSSFCellStyle vessel()   { return base(C_LIGHT_GREEN, C_DARK_GREEN, true,  9, HorizontalAlignment.LEFT); }
        XSSFCellStyle voyHdr()   { return base(C_NAVY_BLUE,  C_WHITE,     true, 10, HorizontalAlignment.CENTER); }
        /** Sailing-month band on sheets 4 and 5 (client requirements 4 and 7). */
        XSSFCellStyle monthBand(){ return base(C_DARK_BLUE,  C_WHITE,     true, 10, HorizontalAlignment.LEFT); }
        XSSFCellStyle total()    { return base(C_LIGHT_GREEN, C_DARK_BLUE, true,  9, HorizontalAlignment.LEFT); }
        XSSFCellStyle gross()    { return base(C_LIGHT_GREEN, C_DARK_BLUE,     true,  9, HorizontalAlignment.LEFT); }
        XSSFCellStyle netProfit(){ return base(C_NAVY_BLUE,  C_WHITE,     true,  9, HorizontalAlignment.LEFT); }
        XSSFCellStyle provision(){ return base(C_YELLOW,     C_BLACK,     true,  8, HorizontalAlignment.LEFT); }
        XSSFCellStyle data()     { return base(null,         null,     false, 8, HorizontalAlignment.LEFT); }
        XSSFCellStyle noteCell() { XSSFCellStyle s=data(); s.setAlignment(HorizontalAlignment.CENTER); return s; }

        private String NUM_FMT = "#,##0.00;(#,##0.00);\"-\"";
        XSSFCellStyle numR()   { XSSFCellStyle s=data();     s.setAlignment(HorizontalAlignment.RIGHT); s.setDataFormat(wb.createDataFormat().getFormat(NUM_FMT)); return s; }
        XSSFCellStyle totalN() { XSSFCellStyle s=total();    s.setAlignment(HorizontalAlignment.RIGHT); s.setDataFormat(wb.createDataFormat().getFormat(NUM_FMT)); return s; }
        XSSFCellStyle negN()   { XSSFCellStyle s=base(C_RED,C_WHITE,true,9,HorizontalAlignment.RIGHT); s.setDataFormat(wb.createDataFormat().getFormat(NUM_FMT)); return s; }
        XSSFCellStyle provN()  { XSSFCellStyle s=provision();s.setAlignment(HorizontalAlignment.RIGHT); s.setDataFormat(wb.createDataFormat().getFormat(NUM_FMT)); return s; }
    }

    // ======================================================================
    // Excel helpers
    // ======================================================================

    private XSSFCell sc(XSSFRow row, int col, String val, XSSFCellStyle sty) {
        XSSFCell c = row.createCell(col);
        c.setCellValue(val == null ? "" : val);
        c.setCellStyle(sty);
        return c;
    }

    private XSSFCell nc(XSSFRow row, int col, Object val, XSSFCellStyle sty) {
        XSSFCell c = row.createCell(col);
        double d = 0;
        if (val instanceof Number)  d = ((Number) val).doubleValue();
        else if (val instanceof String) { try { d = Double.parseDouble((String)val); } catch(Exception e){} }
        c.setCellValue(d);
        c.setCellStyle(sty);
        return c;
    }

    private int companyHeader(XSSFSheet sh, ES es, String compName,
                               int startRow, int totalCols, String title, String subtitle) {
        int r = startRow;
        addMergedRow(sh, r++, compName,                        es.hdrComp(),  totalCols);
        addMergedRow(sh, r++, "Churchill Tower, Dubai, UAE",   es.hdrSub(),   totalCols);
        addMergedRow(sh, r++, title,                           es.hdrTitle(), totalCols);
        addMergedRow(sh, r++, subtitle,                        es.hdrSub(),   totalCols);
        sh.createRow(r++); // blank
        return r;
    }

    private void addMergedRow(XSSFSheet sh, int rowIdx, String val,
                               XSSFCellStyle sty, int totalCols) {
        XSSFRow row = sh.createRow(rowIdx);
        XSSFCell c = row.createCell(0);
        c.setCellValue(val);
        c.setCellStyle(sty);
        for (int i = 1; i < totalCols; i++) { XSSFCell cx = row.createCell(i); cx.setCellStyle(sty); }
        if (totalCols > 1) sh.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 0, totalCols - 1));
    }

    // ======================================================================
    // Excel Sheet 1 – Monthly P&L Statement
    // ======================================================================
    private void buildExSheet1(XSSFWorkbook wb, List<Map<String,Object>> rows,
                                String compName, String fromDate, String toDate) {
        XSSFSheet sh = wb.createSheet("Monthly profit & Loss Statement");
        ES es = new ES(wb);
        sh.setColumnWidth(0,  4*256); sh.setColumnWidth(1, 42*256);
        sh.setColumnWidth(2,  6*256); sh.setColumnWidth(3, 18*256); sh.setColumnWidth(4, 18*256);

        int r = companyHeader(sh, es, compName, 0, 5,
                "MONTHLY PROFIT AND LOSS STATEMENT", "For the period ended " + toDate);

        XSSFRow hr = sh.createRow(r++);
        sc(hr,0,"Notes",es.colHdr()); sc(hr,1,"Particulars",es.colHdr());
        sc(hr,2,"",es.colHdr()); sc(hr,3,"AED",es.colHdrR()); sc(hr,4,"US $",es.colHdrR());

        for (Map<String,Object> row : rows) {
            String pt  = str(row,"particulars");
            boolean tot = pt!=null && pt.toLowerCase().startsWith("total");
            boolean gp  = pt!=null && pt.toLowerCase().contains("gross profit");
            boolean sec = toInt(row,"sub_order")==0 && !tot;
            XSSFCellStyle ls = tot?es.total(): gp?es.gross(): sec?es.section():es.data();
            XSSFRow dr = sh.createRow(r++);
            sc(dr,0,str(row,"notes"),es.noteCell()); 
            sc(dr,1,pt,ls); sc(dr,2,"",ls);
            nc(dr,3,row.get("aed"), tot||gp?es.totalN():es.numR());
            nc(dr,4,row.get("usd"), tot||gp?es.totalN():es.numR());
        }
    }

    // ======================================================================
    // Excel Sheet 2 – Comparative P&L PG-2
    // ======================================================================
    private void buildExSheet2(XSSFWorkbook wb, List<Map<String,Object>> rows,
                                String compName, String fromDate, String toDate) {
        XSSFSheet sh = wb.createSheet("Comparative P&L FS PG-2");
        ES es = new ES(wb);
        List<String> months = monthCols(rows);
        int cols = months.size() + 2;
        sh.setColumnWidth(0, 40*256);
        for (int c=1;c<cols;c++) sh.setColumnWidth(c,14*256);

        int r = companyHeader(sh, es, compName, 0, cols,
                "COMPARATIVE PROFIT & LOSS ACCOUNT", "For the period ended " + toDate);

        XSSFRow h1=sh.createRow(r++); sc(h1,0,"Particulars",es.colHdr());
        List<String> monthLbls = monthHeaderLabels(months);
        for(int c=0;c<months.size();c++) sc(h1,c+1,monthLbls.get(c),es.colHdrC());
        sc(h1,cols-1,"Cumulative",es.colHdrC());

        XSSFRow h2=sh.createRow(r++); sc(h2,0,"",es.colHdr());
        for(int c=0;c<months.size();c++) sc(h2,c+1,"USD",es.colHdrC());
        sc(h2,cols-1,"USD",es.colHdrC());

        for (Map<String,Object> row : rows) {
            String pt = str(row,"particulars");
            boolean tot = pt!=null&&pt.toLowerCase().startsWith("total");
            boolean net = pt!=null&&pt.toLowerCase().contains("net profit");
            boolean gp  = pt!=null&&pt.toLowerCase().contains("gross profit");
            boolean sec = toInt(row,"sub_order")==0&&!tot;
            XSSFCellStyle ls = tot||net?es.total(): gp?es.gross(): sec?es.section():es.data();
            XSSFRow dr = sh.createRow(r++);
            sc(dr,0,pt,ls);
            for(int c=0;c<months.size();c++) {
                Object v=row.get(months.get(c)); if(v==null) v=row.get("m"+(c+1));
                nc(dr,c+1,v, tot||net||gp?es.totalN():es.numR());
            }
            nc(dr,cols-1,row.get("cumulative"), tot||net||gp?es.totalN():es.numR());
        }
    }

    // ======================================================================
    // Excel Sheet 3 – Comparative P&L PG-3 (Finance Charges + Voyage Info)
    // ======================================================================
    private void buildExSheet3(XSSFWorkbook wb, List<Map<String,Object>> plRows,
                                List<Map<String,Object>> vesselRows,
                                String compName, String fromDate, String toDate) {
        XSSFSheet sh = wb.createSheet("Comparative P&L FS PG-3");
        ES es = new ES(wb);
        List<String> months = monthCols(plRows);
        int cols = months.size()+2;
        sh.setColumnWidth(0,40*256);
        for(int c=1;c<cols;c++) sh.setColumnWidth(c,14*256);

        int r = companyHeader(sh, es, compName, 0, cols,
                "COMPARATIVE PROFIT & LOSS ACCOUNT", "For the period ended " + toDate);

        XSSFRow h1=sh.createRow(r++); sc(h1,0,"Particulars",es.colHdr());
        List<String> monthLbls = monthHeaderLabels(months);
        for(int c=0;c<months.size();c++) sc(h1,c+1,monthLbls.get(c),es.colHdrC());
        sc(h1,cols-1,"Cumulative",es.colHdrC());
        XSSFRow h2=sh.createRow(r++); sc(h2,0,"",es.colHdr());
        for(int c=0;c<months.size();c++) sc(h2,c+1,"USD",es.colHdrC());
        sc(h2,cols-1,"USD",es.colHdrC());

        boolean started = false;
        for (Map<String,Object> row : plRows) {
            int mo = toInt(row,"main_order");
            if (!started && mo < 8) continue;
            started = true;
            String pt = str(row,"particulars");
            boolean tot = pt!=null&&pt.toLowerCase().startsWith("total");
            boolean net = pt!=null&&pt.toLowerCase().contains("net profit");
            boolean sec = toInt(row,"sub_order")==0&&!tot;
            XSSFCellStyle ls = tot||net?es.total():sec?es.section():es.data();
            XSSFRow dr=sh.createRow(r++); sc(dr,0,pt,ls);
            for(int c=0;c<months.size();c++) nc(dr,c+1,row.get(months.get(c)),tot||net?es.totalN():es.numR());
            nc(dr,cols-1,row.get("cumulative"),tot||net?es.totalN():es.numR());
        }

        r+=2;
        XSSFRow vi=sh.createRow(r++); sc(vi,0,"Voyage Information",es.section());
        for(int c=1;c<cols;c++) sc(vi,c,"",es.section());

        for (Map<String,Object> vrow : vesselRows) {
            XSSFRow dr=sh.createRow(r++);
            sc(dr,0,str(vrow,"vessel_name"),es.data());
            for(int c=0;c<months.size();c++) nc(dr,c+1,vrow.get(months.get(c)),es.numR());
            nc(dr,cols-1,vrow.get("cumulative"),es.numR());
        }
//        XSSFRow tv=sh.createRow(r++); sc(tv,0,"Total Voyage / Month",es.total());
//        for(int c=1;c<cols;c++) nc(tv,c,null,es.totalN());
        XSSFRow tv = sh.createRow(r++);
        sc(tv, 0, "Total Voyage / Month", es.total());

        for (int c = 0; c < months.size(); c++) {
            double sum = 0.0;

            for (Map<String, Object> vrow : vesselRows) {
                Object val = vrow.get(months.get(c));
                if (val != null) {
                    sum += Double.parseDouble(val.toString());
                }
            }

            nc(tv, c + 1, sum, es.totalN());
        }

        // cumulative total
        double cumSum = 0.0;
        for (Map<String, Object> vrow : vesselRows) {
            Object val = vrow.get("cumulative");
            if (val != null) {
                cumSum += Double.parseDouble(val.toString());
            }
        }

        nc(tv, cols - 1, cumSum, es.totalN());
    }

    // ======================================================================
    // Excel Sheet 4 – Notes to FS PG-4
    // ======================================================================
    private void buildExSheet4(XSSFWorkbook wb, List<Map<String,Object>> rows,
                                String compName, String fromDate, String toDate) {
        XSSFSheet sh = wb.createSheet("Notes to FS PG-4");
        ES es = new ES(wb);
        sh.setColumnWidth(0,5*256); sh.setColumnWidth(1,35*256);
        sh.setColumnWidth(2,5*256); sh.setColumnWidth(3,18*256); sh.setColumnWidth(4,18*256);

        int r = companyHeader(sh, es, compName, 0, 5,
                "Notes to Financial Statements", "For the period ended " + toDate);
        sc(sh.createRow(r++),0,"Notes",es.data());
        XSSFRow chr=sh.createRow(r++);
        sc(chr,0,"",es.colHdr()); sc(chr,1,"",es.colHdr()); sc(chr,2,"",es.colHdr());
        sc(chr,3,"AED",es.colHdrR()); sc(chr,4,"US $",es.colHdrR());

        String curMth=null, curSec=null, curVo=null;
        for (Map<String,Object> row : rows) {
            String mth=str(row,"sailing_month_label");
            String mo=str(row,"main_order"), vo=str(row,"vessel_order");
            String vn=str(row,"vessel_name"), pt=str(row,"particulars");
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            // Sailing-month band (client requirements 4 and 7). A voyage belongs to
            // the month it sailed, taken from loading_summary.sailing_dt via
            // vw_mis_voyage_sailing_month.
            if (!mth.equals(curMth)) {
                XSSFRow mb=sh.createRow(r++);
                sc(mb,0,"",es.monthBand()); sc(mb,1,mth,es.monthBand());
                for(int c=2;c<=4;c++) sc(mb,c,"",es.monthBand());
                curMth=mth; curSec=null; curVo=null;
            }
            // REVENUE / COST OF REVENUE. Before the 2026-10-09 cost-group fix only
            // REVENUE could ever appear, so this row carried a fixed caption; now
            // that both sections exist it is labelled with the section itself.
            if (!mo.equals(curSec)) {
                XSSFRow mr=sh.createRow(r++);
                sc(mr,0,mo,es.section()); sc(mr,1,str(row,"rev_type"),es.section());
                for(int c=2;c<=4;c++) sc(mr,c,"",es.section());
                curSec=mo; curVo=null;
            }
            if (!vo.equals(curVo)) {
                XSSFRow vr=sh.createRow(r++);
                sc(vr,0,"",es.vessel()); sc(vr,1,vn,es.vessel());
                for(int c=2;c<=4;c++) sc(vr,c,"",es.vessel());
                curVo=vo;
            }
            XSSFRow dr=sh.createRow(r++);
            XSSFCellStyle ls=tot?es.total():es.data();
            sc(dr,0,str(row,"sub_order"),ls); sc(dr,1,pt,ls); sc(dr,2,str(row,"rev_type"),ls);
            nc(dr,3,row.get("aed"),tot?es.totalN():es.numR());
            nc(dr,4,row.get("usd"),tot?es.totalN():es.numR());
        }
    }

    // ======================================================================
    // Excel Sheet 5 – Notes to FS PG-5
    // ======================================================================
    private void buildExSheet5(XSSFWorkbook wb, List<Map<String,Object>> rows,
                                String compName, String fromDate, String toDate) {
        XSSFSheet sh = wb.createSheet("Notes to FS PG-5");
        ES es = new ES(wb);
        sh.setColumnWidth(0,5*256); sh.setColumnWidth(1,35*256);
        sh.setColumnWidth(2,18*256); sh.setColumnWidth(3,18*256);

        int r = companyHeader(sh, es, compName, 0, 4,
                "Notes to Financial Statements", "For the period ended " + toDate);
        sc(sh.createRow(r++),0,"Notes",es.data());
        XSSFRow exr=sh.createRow(r++);
        sc(exr,0,"",es.data()); 
        sc(exr,1,"",es.colHdrR());
        sc(exr,2,"AED",es.colHdrR());
        sc(exr,3,"US $",es.colHdrR()); 
       // sc(exr,3,"3.6725",es.data());

        String curMth=null, curVo=null;
        for (Map<String,Object> row : rows) {
            String mth=str(row,"sailing_month_label");
            String vo=str(row,"vessel_order");
            String vn=str(row,"vessel_name"), pt=str(row,"particulars");

            // The grand total arrives with sailing_month NULL, particulars NULL and
            // vessel_name 'Total Voyage profitability'. Render it as a single total
            // row instead of a vessel band followed by an unlabelled line.
            boolean grand = (pt==null || pt.trim().length()==0)
                            && vn!=null && vn.toLowerCase().startsWith("total");
            if (grand) {
                XSSFRow gr=sh.createRow(r++);
                sc(gr,0,"",es.total()); sc(gr,1,vn,es.total());
                nc(gr,2,row.get("aed"),es.totalN());
                nc(gr,3,row.get("usd"),es.totalN());
                continue;
            }

            if (!mth.equals(curMth)) {
                XSSFRow mb=sh.createRow(r++);
                sc(mb,0,"",es.monthBand()); sc(mb,1,mth,es.monthBand());
                sc(mb,2,"",es.monthBand()); sc(mb,3,"",es.monthBand());
                curMth=mth; curVo=null;
            }
            // Defect D2 fix (2026-10-09): the old code wrote the group row and then
            // continued the loop. Every row from the 5th-sheet function carries the
            // same main_order, so that branch fired on the FIRST data row and
            // silently swallowed the first voyage of the sheet. The band is now
            // written without consuming the row.
            if (vo!=null && !vo.equals(curVo)) {
                XSSFRow vr=sh.createRow(r++);
                sc(vr,0,"",es.vessel()); sc(vr,1,vn,es.vessel());
                sc(vr,2,"",es.vessel()); sc(vr,3,"",es.vessel());
                curVo=vo;
            }
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            XSSFRow dr=sh.createRow(r++); XSSFCellStyle ls=tot?es.total():es.data();
            sc(dr,0,str(row,"sub_order"),ls); sc(dr,1,pt,ls);
            nc(dr,2,row.get("aed"),tot?es.totalN():es.numR());
            nc(dr,3,row.get("usd"),tot?es.totalN():es.numR());
        }
    }

    // ======================================================================
    // Excel Sheet 6 – Notes to FS PG-6 (Other Income → Depreciation)
    // ======================================================================
    private void buildExSheet6(XSSFWorkbook wb, List<Map<String,Object>> rows,
                                String compName, String fromDate, String toDate) {
        XSSFSheet sh = wb.createSheet("Notes to FS PG-6");
        ES es = new ES(wb);
        sh.setColumnWidth(0,6*256); sh.setColumnWidth(1,42*256);
        sh.setColumnWidth(2,6*256); sh.setColumnWidth(3,18*256); sh.setColumnWidth(4,18*256);

        int r = companyHeader(sh, es, compName, 0, 5,
                "Notes to Financial Statements", "For the period ended " + toDate);
        sc(sh.createRow(r++),0,"Notes",es.data());
        XSSFRow chr=sh.createRow(r++);
        sc(chr,0,"",es.colHdr()); sc(chr,1,"",es.colHdr()); sc(chr,2,"",es.colHdr());
        sc(chr,3,"AED",es.colHdrR()); sc(chr,4,"US $",es.colHdrR());

        boolean inRange=false;
        for (Map<String,Object> row : rows) {
            String pt=str(row,"particulars"); int mo=toInt(row,"main_order");
            if (mo==4) inRange=true;
            if (!inRange) continue;
            if (pt!=null&&pt.toLowerCase().contains("gross profit")) continue;
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            boolean sec=toInt(row,"sub_order")==0&&!tot;
            XSSFCellStyle ls=tot?es.total():sec?es.section():es.data();
            XSSFRow dr=sh.createRow(r++);
            sc(dr,0,str(row,"notes"),ls); sc(dr,1,pt,ls); sc(dr,2,"",ls);
            nc(dr,3,row.get("aed"),tot?es.totalN():es.numR());
            nc(dr,4,row.get("usd"),tot?es.totalN():es.numR());
            if (mo==8) {
                r++;
                XSSFRow er=sh.createRow(r++);
                sc(er,0,"The exchange rate: 1 USD = 3.6725 AED",es.data());
                r++; sh.createRow(r++);
                sc(sh.createRow(r++),0,"For "+compName,es.data());
                r++;
                sc(sh.createRow(r++),0,"Authorised Signatory",es.data());
                break;
            }
        }
    }

    // ======================================================================
    // Excel Sheet 7, 8, 9, … – Voyage Profitability  (2 voyages per sheet)
    //
    // Receives a chunk of up to 2 voyages. Each voyage block is written
    // sequentially on the same sheet with a 2-row gap between them.
    // The caller (generateExcel) slices voyageList into chunks of 2 and
    // assigns sheet names FS PG-7, FS PG-8, FS PG-9, … automatically.
    // ======================================================================
    private void buildExVoyageSheet(XSSFWorkbook wb, String sheetName,
                                     List<Map<String,Object>> voyageList,
                                     String companyCode, String compName,
                                     String fromDate, String toDate,
                                     Map<String,String> cnMap) {
        XSSFSheet sh = wb.createSheet(sheetName);
        ES es = new ES(wb);
        int[] widths = {5,18,14,28,28,10,12,14,14,14,14};
        for(int c=0;c<widths.length;c++) sh.setColumnWidth(c,widths[c]*256);

        int r = companyHeader(sh, es, compName, 0, 11,
                "Voyage Profitability Report", "For the period ended "+toDate);

        for (Map<String,Object> voyage : voyageList) {
            String vc=str(voyage,"vessel_code"), voy=str(voyage,"voyage_code");

            XSSFRow vh=sh.createRow(r++);
            sc(vh,0,"VESSEL NAME : "+vc+"   VOYAGE : "+voy,es.voyHdr());
            for(int c=1;c<=10;c++) sc(vh,c,"",es.voyHdr());
            sh.addMergedRegion(new CellRangeAddress(r-1,r-1,0,10));

            XSSFRow hr=sh.createRow(r++);
            String[] hd={"Sl.No","Voucher No","Voucher Dt","Customer","Supplier",
                         "Vessel","Voyage","Income(USD)","Income(AED)","Expense(USD)","Expense(AED)"};
            for(int c=0;c<hd.length;c++) sc(hr,c,hd[c],c>6?es.colHdrR():es.colHdrC());

            List<Map<String,Object>> prof = netCreditNotes(
                    misReportDao.getProfitabilitySummaryWithoutDaterange(companyCode, vc, voy),
                    cnMap);
            double tiu=0,tia=0,teu=0,tea=0; int sl=1;

            for (Map<String,Object> pr : prof) {
                String cust=str(pr,"customer"), sup=str(pr,"supplier");
                boolean isProv=(cust!=null&&cust.toUpperCase().contains("PROVISION"))
                             ||(sup!=null&&sup.toUpperCase().contains("PROVISION"));
                XSSFCellStyle ds=isProv?es.provision():es.data();
                XSSFRow dr=sh.createRow(r++);
                sc(dr,0,String.valueOf(sl++),ds); sc(dr,1,str(pr,"voucher_no"),ds);
                sc(dr,2,fmtDate(pr.get("voucher_dt")),ds);
                sc(dr,3,cust,ds); sc(dr,4,sup,ds);
                sc(dr,5,str(pr,"vessel_code"),ds); sc(dr,6,str(pr,"voyage_code"),ds);
                nc(dr,7,pr.get("income_usd"),  isProv?es.provN():es.numR());
                nc(dr,8,pr.get("income_aed"),  isProv?es.provN():es.numR());
                nc(dr,9,pr.get("expense_usd"), isProv?es.provN():es.numR());
                nc(dr,10,pr.get("expense_aed"),isProv?es.provN():es.numR());
                tiu+=toD(pr.get("income_usd")); tia+=toD(pr.get("income_aed"));
                teu+=toD(pr.get("expense_usd"));tea+=toD(pr.get("expense_aed"));
            }

            XSSFRow tr=sh.createRow(r++);
            sc(tr,0,"",es.total()); sc(tr,1,"",es.total()); sc(tr,2,"",es.total());
            sc(tr,3,"TOTAL",es.total());
            for(int c=4;c<=6;c++) sc(tr,c,"",es.total());
            nc(tr,7,tiu,es.totalN()); nc(tr,8,tia,es.totalN());
            nc(tr,9,teu,es.totalN()); nc(tr,10,tea,es.totalN());

            double nu=tiu-teu, na=tia-tea;
            XSSFRow nr=sh.createRow(r++);
            sc(nr,0,"",es.netProfit()); sc(nr,1,"",es.netProfit()); sc(nr,2,"",es.netProfit());
            sc(nr,3,"NET PROFIT/LOSS",es.netProfit());
            for(int c=4;c<=6;c++) sc(nr,c,"",es.netProfit());
            nc(nr,7,nu, nu<0?es.negN():es.totalN()); nc(nr,8,na,na<0?es.negN():es.totalN());
            nc(nr,9,0.0,es.totalN()); nc(nr,10,0.0,es.totalN());

            List<Map<String,Object>> vi = misReportDao.getVoyageInfo(vc,voy,fromDate,toDate);
            if (!vi.isEmpty()) {
                Map<String,Object> vinfo=vi.get(0);
                r++;
                XSSFRow vdr=sh.createRow(r++);
                sc(vdr,0,"VOYAGE DETAILS",es.section());
                for(int c=1;c<=10;c++) sc(vdr,c,"",es.section());
                String[][] flds={
                    {"Voyage Route",      str(vinfo,"voyage_route")},
                    {"Sailing Date",      fmtDate(vinfo.get("sailing_date"))},
                    {"Voyage Total Days", str(vinfo,"voyage_total_days")},
                    {"Total TEUs Loaded", str(vinfo,"total_teus_loaded")+
                        " (FULL:"+str(vinfo,"full")+", EMPTY:"+str(vinfo,"empty")+")"},
                    {"Bunker Consumption","FO-"+str(vinfo,"bunker_consumption_fo")+
                        "  DO-"+str(vinfo,"bunker_consumption_do")}
                };
                for (String[] fld : flds) {
                    XSSFRow fr=sh.createRow(r++);
                    sc(fr,0,fld[0],es.data());
                    XSSFCell vc2=fr.createCell(1); vc2.setCellValue(fld[1]); vc2.setCellStyle(es.data());
                    sh.addMergedRegion(new CellRangeAddress(r-1,r-1,1,10));
                }
            }
            r+=2;
        }
    }

    // ======================================================================
    // PDF builders
    // ======================================================================

    private Font pf(String name, float sz, int style, BaseColor color) {
        return FontFactory.getFont(name, sz, style, color);
    }
    private PdfPCell pc(String txt, Font f, BaseColor bg, int align, int border) {
        PdfPCell c=new PdfPCell(new Phrase(txt==null?"":txt,f));
        c.setBackgroundColor(bg); c.setHorizontalAlignment(align);
        c.setBorder(border); c.setPadding(3); return c;
    }
    private void pdfHeader(Document doc, String compName, String title, String sub) throws Exception {
        Font fc=pf(FontFactory.HELVETICA_BOLD,13,Font.BOLD,P_WHITE);
        Font fa=pf(FontFactory.HELVETICA,10,Font.NORMAL,P_WHITE);
        Font ft=pf(FontFactory.HELVETICA_BOLD,11,Font.BOLD,P_WHITE);
        Font fs=pf(FontFactory.HELVETICA,9,Font.NORMAL,P_WHITE);
        PdfPTable t=new PdfPTable(1); t.setWidthPercentage(100);
        for(String[] x:new String[][]{{compName,""},{" Churchill Tower, Dubai, UAE",""},{title,""},{sub,""}}) {
            Font fx=(x==new String[]{compName,""})?fc:fs;
            PdfPCell c=new PdfPCell(new Phrase(x[0],x[0].equals(compName)?fc:x[0].equals(title)?ft:fa));
            c.setBackgroundColor(P_DARK_BLUE); c.setHorizontalAlignment(Element.ALIGN_CENTER);
            c.setPadding(3); c.setBorder(Rectangle.NO_BORDER); t.addCell(c);
        }
        doc.add(t); doc.add(new Paragraph(" "));
    }

    private void buildPdfSheet1(Document doc, List<Map<String,Object>> rows,
                                 String compName, String fromDate, String toDate) throws Exception {
        pdfHeader(doc,compName,"MONTHLY PROFIT AND LOSS STATEMENT","For the period ended "+toDate);
        Font fh=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_WHITE);
        Font fs=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_DARK_BLUE);
        Font fd=pf(FontFactory.HELVETICA,8,Font.NORMAL,P_BLACK);
        Font ft=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_DARK_BLUE);
        PdfPTable t=new PdfPTable(5); t.setWidthPercentage(100);
        t.setWidths(new float[]{4,40,6,18,18});
        for(String h:new String[]{"Notes","Particulars","","AED","US $"})
            t.addCell(pc(h,fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
        for(Map<String,Object> row:rows){
            String pt=str(row,"particulars");
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            boolean gp=pt!=null&&pt.toLowerCase().contains("gross profit");
            boolean sec=toInt(row,"sub_order")==0&&!tot;
            BaseColor bg=tot||gp?P_LIGHT_GREEN:sec?P_LIGHT_BLUE:P_WHITE;
            Font f=tot||gp?ft:sec?fs:fd;
            t.addCell(pc(str(row,"notes"),fd,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(pt,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc("",fd,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("aed")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("usd")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
        }
        doc.add(t);
    }

    private void buildPdfSheet2(Document doc, List<Map<String,Object>> rows,
                                 String compName, String fromDate, String toDate) throws Exception {
        pdfHeader(doc,compName,"COMPARATIVE PROFIT & LOSS ACCOUNT","For the period ended "+toDate);
        List<String> months=monthCols(rows);
        Font fh=pf(FontFactory.HELVETICA_BOLD,7,Font.BOLD,P_WHITE);
        Font fs=pf(FontFactory.HELVETICA_BOLD,7,Font.BOLD,P_DARK_BLUE);
        Font fd=pf(FontFactory.HELVETICA,7,Font.NORMAL,P_BLACK);
        Font ft=pf(FontFactory.HELVETICA_BOLD,7,Font.BOLD,P_DARK_BLUE);
        int cols=months.size()+2;
        float[] wts=new float[cols]; wts[0]=25; for(int i=1;i<cols;i++) wts[i]=10;
        PdfPTable t=new PdfPTable(cols); t.setWidthPercentage(100); t.setWidths(wts);
        t.addCell(pc("Particulars",fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
        for(String m:monthHeaderLabels(months)) t.addCell(pc(m,fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
        t.addCell(pc("Cumulative",fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
        /*for(Map<String,Object> row:rows){
            String pt=str(row,"particulars");
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            boolean net=pt!=null&&pt.toLowerCase().contains("net profit");
            boolean sec=toInt(row,"sub_order")==0&&!tot;
            BaseColor bg=tot||net?P_LIGHT_GREEN:sec?P_LIGHT_BLUE:P_WHITE;
            Font f=tot||net?ft:sec?fs:fd;
            t.addCell(pc(pt,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            for(int c=0;c<months.size();c++) t.addCell(pc(fmtNum(row.get("m"+(c+1))),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("cumulative")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
        }*/
        for(Map<String,Object> row:rows){
            String pt=str(row,"particulars");
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            boolean net=pt!=null&&pt.toLowerCase().contains("net profit");
            boolean sec=toInt(row,"sub_order")==0&&!tot;
            BaseColor bg=tot||net?P_LIGHT_GREEN:sec?P_LIGHT_BLUE:P_WHITE;
            Font f=tot||net?ft:sec?fs:fd;
            t.addCell(pc(pt,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            for(String m:months)   // ← use month key directly
                t.addCell(pc(fmtNum(row.get(m)),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("cumulative")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
        }
        doc.add(t);
    }

    private void buildPdfSheet3(Document doc, List<Map<String,Object>> plRows,
                                 List<Map<String,Object>> vesselRows,
                                 String compName, String fromDate, String toDate) throws Exception {
        buildPdfSheet2(doc,plRows,compName,fromDate,toDate);
        List<String> months=monthCols(plRows);
        Font fh=pf(FontFactory.HELVETICA_BOLD,7,Font.BOLD,P_WHITE);
        Font fd=pf(FontFactory.HELVETICA,7,Font.NORMAL,P_BLACK);
        int cols=months.size()+2;
        float[] wts=new float[cols]; wts[0]=25; for(int i=1;i<cols;i++) wts[i]=10;
        doc.add(new Paragraph(" "));
        PdfPTable vt=new PdfPTable(cols); vt.setWidthPercentage(100); vt.setWidths(wts);
        vt.addCell(pc("Voyage Information",fh,P_DARK_BLUE,Element.ALIGN_LEFT,Rectangle.BOX));
        for(int i=1;i<cols;i++) vt.addCell(pc("",fh,P_DARK_BLUE,Element.ALIGN_LEFT,Rectangle.BOX));
        for(Map<String,Object> vrow:vesselRows){
            vt.addCell(pc(str(vrow,"vessel_name"),fd,P_WHITE,Element.ALIGN_LEFT,Rectangle.BOX));
            for(int c=0;c<months.size();c++) vt.addCell(pc(fmtNum(vrow.get(months.get(c))),fd,P_WHITE,Element.ALIGN_RIGHT,Rectangle.BOX));
            vt.addCell(pc(fmtNum(vrow.get("cumulative")),fd,P_WHITE,Element.ALIGN_RIGHT,Rectangle.BOX));
        }
        doc.add(vt);
    }

    private void buildPdfSheet4(Document doc, List<Map<String,Object>> rows,
                                 String compName, String fromDate, String toDate) throws Exception {
        pdfHeader(doc,compName,"Notes to Financial Statements","For the period ended "+toDate);
        Font fh=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_WHITE);
        Font fv=pf(FontFactory.HELVETICA_BOLD,9,Font.BOLD,P_DARK_GREEN);
        Font fd=pf(FontFactory.HELVETICA,8,Font.NORMAL,P_BLACK);
        Font ft=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_DARK_BLUE);
        PdfPTable t=new PdfPTable(5); t.setWidthPercentage(70); t.setWidths(new float[]{5,35,5,18,18});
        Font fm=pf(FontFactory.HELVETICA_BOLD,9,Font.BOLD,P_WHITE);
        for(String h:new String[]{"","","","AED","US $"}) t.addCell(pc(h,fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
        String cv=null, cm=null;
        for(Map<String,Object> row:rows){
            String vn=str(row,"vessel_name"),pt=str(row,"particulars");
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            String mth=str(row,"sailing_month_label");
            if(!mth.equals(cm)){PdfPCell mc=pc(mth,fm,P_DARK_BLUE,Element.ALIGN_LEFT,Rectangle.BOX);mc.setColspan(5);t.addCell(mc);cm=mth;cv=null;}
            if(!vn.equals(cv)){PdfPCell c=pc(vn,fv,P_LIGHT_GREEN,Element.ALIGN_LEFT,Rectangle.BOX);c.setColspan(5);t.addCell(c);cv=vn;}
            BaseColor bg=tot?P_LIGHT_GREEN:P_WHITE; Font f=tot?ft:fd;
            t.addCell(pc(str(row,"sub_order"),f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(pt,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(str(row,"rev_type"),f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("aed")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("usd")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
        }
        doc.add(t);
    }

    private void buildPdfSheet5(Document doc, List<Map<String,Object>> rows,
                                 String compName, String fromDate, String toDate) throws Exception {
        pdfHeader(doc,compName,"Notes to Financial Statements","For the period ended "+toDate);
        Font fh=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_WHITE);
        Font fv=pf(FontFactory.HELVETICA_BOLD,9,Font.BOLD,P_DARK_GREEN);
        Font fd=pf(FontFactory.HELVETICA,8,Font.NORMAL,P_BLACK);
        Font ft=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_DARK_BLUE);
        PdfPTable t=new PdfPTable(4); t.setWidthPercentage(70); t.setWidths(new float[]{5,38,18,18});
        Font fm=pf(FontFactory.HELVETICA_BOLD,9,Font.BOLD,P_WHITE);
        for(String h:new String[]{"","","AED","US $"}) t.addCell(pc(h,fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
        String cv=null, cm=null;
        for(Map<String,Object> row:rows){
            String vn=str(row,"vessel_name"),pt=str(row,"particulars");
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            String mth=str(row,"sailing_month_label");
            if(mth.length()>0&&!mth.equals(cm)){PdfPCell mc=pc(mth,fm,P_DARK_BLUE,Element.ALIGN_LEFT,Rectangle.BOX);mc.setColspan(4);t.addCell(mc);cm=mth;cv=null;}
            if(vn!=null&&!vn.equals(cv)){PdfPCell c=pc(vn,fv,P_LIGHT_GREEN,Element.ALIGN_LEFT,Rectangle.BOX);c.setColspan(4);t.addCell(c);cv=vn;}
            BaseColor bg=tot?P_LIGHT_GREEN:P_WHITE; Font f=tot?ft:fd;
            t.addCell(pc(str(row,"sub_order"),f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(pt,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("aed")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("usd")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
        }
        doc.add(t);
    }

    private void buildPdfSheet6(Document doc, List<Map<String,Object>> rows,
                                 String compName, String fromDate, String toDate) throws Exception {
        pdfHeader(doc,compName,"Notes to Financial Statements","For the period ended "+toDate);
        Font fh=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_WHITE);
        Font fs=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_DARK_BLUE);
        Font fd=pf(FontFactory.HELVETICA,8,Font.NORMAL,P_BLACK);
        Font ft=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_DARK_BLUE);
        PdfPTable t=new PdfPTable(5); t.setWidthPercentage(70); t.setWidths(new float[]{5,40,5,18,18});
        for(String h:new String[]{"","","","AED","US $"}) t.addCell(pc(h,fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
        boolean ir=false;
        for(Map<String,Object> row:rows){
            String pt=str(row,"particulars"); int mo=toInt(row,"main_order");
            if(mo==4) ir=true; if(!ir) continue;
            if(pt!=null&&pt.toLowerCase().contains("gross profit")) continue;
            boolean tot=pt!=null&&pt.toLowerCase().startsWith("total");
            boolean sec=toInt(row,"sub_order")==0&&!tot;
            BaseColor bg=tot?P_LIGHT_GREEN:sec?P_LIGHT_BLUE:P_WHITE;
            Font f=tot?ft:sec?fs:fd;
            t.addCell(pc(str(row,"notes"),f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(pt,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc("",f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("aed")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(row.get("usd")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
            if(mo==8) break;
        }
        doc.add(t);
    }

    private void buildPdfVoyageSheets(Document doc, List<Map<String,Object>> voyageList,
                                       String companyCode, String compName,
                                       String fromDate, String toDate,
                                       Map<String,String> cnMap) throws Exception {
        for(Map<String,Object> voyage:voyageList){
            String vc=str(voyage,"vessel_code"),voy=str(voyage,"voyage_code");
            Font fh=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_WHITE);
            Font fd=pf(FontFactory.HELVETICA,7,Font.NORMAL,P_BLACK);
            Font ft=pf(FontFactory.HELVETICA_BOLD,7,Font.BOLD,P_DARK_BLUE);
            Font fn=pf(FontFactory.HELVETICA_BOLD,7,Font.BOLD,P_WHITE);
            PdfPTable vh=new PdfPTable(1); vh.setWidthPercentage(100);
            PdfPCell vc2=pc("VESSEL : "+vc+"  VOYAGE : "+voy,fh,P_NAVY,Element.ALIGN_CENTER,Rectangle.NO_BORDER);
            vh.addCell(vc2); doc.add(vh);
            PdfPTable t=new PdfPTable(11); t.setWidthPercentage(100);
            t.setWidths(new float[]{4,14,10,22,22,8,10,10,10,10,10});
            String[] hd={"Sl.No","Voucher No","Voucher Dt","Customer","Supplier","Vessel","Voyage","Income USD","Income AED","Expense USD","Expense AED"};
            for(String h:hd) t.addCell(pc(h,fh,P_DARK_BLUE,Element.ALIGN_CENTER,Rectangle.BOX));
            List<Map<String,Object>> prof=netCreditNotes(
                    misReportDao.getProfitabilitySummaryWithoutDaterange(companyCode,vc,voy), cnMap);
            double tiu=0,tia=0,teu=0,tea=0; int sl=1;
            for(Map<String,Object> pr:prof){
                String cust=str(pr,"customer"),sup=str(pr,"supplier");
                boolean ip=(cust!=null&&cust.toUpperCase().contains("PROVISION"))||(sup!=null&&sup.toUpperCase().contains("PROVISION"));
                BaseColor bg=ip?P_YELLOW:P_WHITE; Font f=ip?ft:fd;
                t.addCell(pc(String.valueOf(sl++),f,bg,Element.ALIGN_CENTER,Rectangle.BOX));
                t.addCell(pc(str(pr,"voucher_no"),f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
                t.addCell(pc(fmtDate(pr.get("voucher_dt")),f,bg,Element.ALIGN_CENTER,Rectangle.BOX));
                t.addCell(pc(cust,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
                t.addCell(pc(sup,f,bg,Element.ALIGN_LEFT,Rectangle.BOX));
                t.addCell(pc(str(pr,"vessel_code"),f,bg,Element.ALIGN_CENTER,Rectangle.BOX));
                t.addCell(pc(str(pr,"voyage_code"),f,bg,Element.ALIGN_CENTER,Rectangle.BOX));
                t.addCell(pc(fmtNum(pr.get("income_usd")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
                t.addCell(pc(fmtNum(pr.get("income_aed")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
                t.addCell(pc(fmtNum(pr.get("expense_usd")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
                t.addCell(pc(fmtNum(pr.get("expense_aed")),f,bg,Element.ALIGN_RIGHT,Rectangle.BOX));
                tiu+=toD(pr.get("income_usd"));tia+=toD(pr.get("income_aed"));
                teu+=toD(pr.get("expense_usd"));tea+=toD(pr.get("expense_aed"));
            }
            PdfPCell tl=pc("TOTAL",ft,P_GREY,Element.ALIGN_CENTER,Rectangle.BOX); tl.setColspan(7); t.addCell(tl);
            t.addCell(pc(fmtNum(tiu),ft,P_GREY,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(tia),ft,P_GREY,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(teu),ft,P_GREY,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(tea),ft,P_GREY,Element.ALIGN_RIGHT,Rectangle.BOX));
            double nu=tiu-teu,na=tia-tea;
            PdfPCell nl=pc("NET PROFIT/LOSS",fn,P_NAVY,Element.ALIGN_CENTER,Rectangle.BOX); nl.setColspan(7); t.addCell(nl);
            t.addCell(pc(fmtNum(nu),fn,nu<0?P_RED:P_GREEN,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc(fmtNum(na),fn,na<0?P_RED:P_GREEN,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc("-",fn,P_NAVY,Element.ALIGN_RIGHT,Rectangle.BOX));
            t.addCell(pc("-",fn,P_NAVY,Element.ALIGN_RIGHT,Rectangle.BOX));
            doc.add(t);
            List<Map<String,Object>> vi=misReportDao.getVoyageInfo(vc,voy,fromDate,toDate);
            if(!vi.isEmpty()){
                Map<String,Object> vi0=vi.get(0);
                doc.add(new Paragraph(" "));
                PdfPTable vdt=new PdfPTable(2); vdt.setWidthPercentage(80); vdt.setWidths(new float[]{25,75});
                Font fl=pf(FontFactory.HELVETICA_BOLD,8,Font.BOLD,P_BLACK);
                String[][] vf={{"Voyage Route",str(vi0,"voyage_route")},{"Sailing Date",fmtDate(vi0.get("sailing_date"))},
                    {"Voyage Total Days",str(vi0,"voyage_total_days")},
                    {"Total TEUs Loaded",str(vi0,"total_teus_loaded")+" (FULL:"+str(vi0,"full")+", EMPTY:"+str(vi0,"empty")+")"},
                    {"Bunker Consumption","FO-"+str(vi0,"bunker_consumption_fo")+"  DO-"+str(vi0,"bunker_consumption_do")}};
                for(String[] fld:vf){
                    vdt.addCell(pc(fld[0],fl,P_LIGHT_BLUE,Element.ALIGN_LEFT,Rectangle.BOX));
                    vdt.addCell(pc(fld[1],fd,P_WHITE,Element.ALIGN_LEFT,Rectangle.BOX));
                }
                doc.add(vdt);
            }
            doc.add(new Paragraph(" ")); doc.newPage();
        }
    }

    // ======================================================================
    // Utilities
    // ======================================================================

    /**
     * Client requirement 8: a credit note must not be shown on a line of its own.
     *
     * The voyage-profitability rows arrive one per general_ledger.particulars
     * (document number), so a credit note MCN... lands as its own row carrying a
     * negative income. Each CN row is folded here into the row of the invoice it
     * was raised against (creditnote_hdr.creditnote_invoice_no), and then dropped.
     *
     * Done in Java on purpose. The underlying function
     * fn_vye_profitability_summary_inv_wise_without_daterange is shared with the
     * Voyage Profitability report, which must keep reporting exactly as before, so
     * it is left untouched.
     *
     * A CN whose invoice is not on this voyage keeps its own line - there is
     * nothing to net it into. The same applies to standalone credit notes
     * (creditnote_hdr.without_inv_no = 'Y'), which never enter cnMap at all.
     *
     * Note the amounts move into the invoice's row, and therefore into the
     * invoice's date, which can differ from the date the CN was posted.
     */
    private List<Map<String,Object>> netCreditNotes(List<Map<String,Object>> prof,
                                                     Map<String,String> cnMap) {
        if (prof == null || prof.isEmpty() || cnMap == null || cnMap.isEmpty()) {
            return prof;
        }

        // first row per voucher number, in the order the function returned them
        Map<String, Map<String,Object>> byVoucher = new LinkedHashMap<String, Map<String,Object>>();
        for (Map<String,Object> row : prof) {
            String v = str(row, "voucher_no");
            if (v.length() > 0 && !byVoucher.containsKey(v)) {
                byVoucher.put(v, row);
            }
        }

        List<Map<String,Object>> out = new ArrayList<Map<String,Object>>();
        for (Map<String,Object> row : prof) {
            String invoiceNo = cnMap.get(str(row, "voucher_no"));
            Map<String,Object> target = invoiceNo == null ? null : byVoucher.get(invoiceNo);
            if (target != null && target != row) {
                addInto(target, row, "income_usd");
                addInto(target, row, "income_aed");
                addInto(target, row, "expense_usd");
                addInto(target, row, "expense_aed");
                continue;   // CN line dropped; its amounts now sit in the invoice row
            }
            out.add(row);
        }
        return out;
    }

    private void addInto(Map<String,Object> target, Map<String,Object> src, String key) {
        target.put(key, Double.valueOf(toD(target.get(key)) + toD(src.get(key))));
    }

    private String resolveCompanyName(String code) {
        for (Map<String,Object> r : misReportDao.getCompanyList()) {
            if (code.equals(str(r,"id"))) return str(r,"text");
        }
        return code;
    }

    /**
     * Display labels for the month columns of sheets 2 and 3 - client
     * requirement 9, "month should be in capital letters" (MAY, JUNE, ...).
     *
     * The keys themselves are deliberately left alone. They are the crosstab
     * column names produced by fn_mis_pl_monthly and
     * get_mis_vessel_monthly_report (TO_CHAR(last_day_of_month,'DD-Mon-YY'),
     * e.g. "31-May-26") and they double as the Map keys that monthCols() matches
     * and that every data row is read by, so renaming them in SQL would break
     * both sheets. Only the header text changes here.
     *
     * The year is appended only when the selected range spans more than one
     * calendar year, so a normal within-year range reads "MAY" exactly as the
     * client asked while a Dec-Jan range stays unambiguous.
     */
    private List<String> monthHeaderLabels(List<String> keys) {
        java.util.Set<String> years = new java.util.LinkedHashSet<String>();
        for (String k : keys) {
            String[] p = k.split("-");
            if (p.length == 3) years.add(p[2]);
        }
        boolean withYear = years.size() > 1;
        List<String> out = new ArrayList<String>();
        for (String k : keys) {
            String[] p = k.split("-");
            if (p.length != 3) { out.add(k.toUpperCase()); continue; }   // "m1" fallback
            String full = fullMonthName(p[1]);
            out.add(withYear ? full + "-" + p[2] : full);
        }
        return out;
    }

    private String fullMonthName(String mon) {
        String m = mon == null ? "" : mon.trim().toUpperCase();
        if (m.startsWith("JAN")) return "JANUARY";
        if (m.startsWith("FEB")) return "FEBRUARY";
        if (m.startsWith("MAR")) return "MARCH";
        if (m.startsWith("APR")) return "APRIL";
        if (m.startsWith("MAY")) return "MAY";
        if (m.startsWith("JUN")) return "JUNE";
        if (m.startsWith("JUL")) return "JULY";
        if (m.startsWith("AUG")) return "AUGUST";
        if (m.startsWith("SEP")) return "SEPTEMBER";
        if (m.startsWith("OCT")) return "OCTOBER";
        if (m.startsWith("NOV")) return "NOVEMBER";
        if (m.startsWith("DEC")) return "DECEMBER";
        return m;
    }

    private List<String> monthCols(List<Map<String,Object>> rows) {
        List<String> m=new ArrayList<String>();
        if(rows==null||rows.isEmpty()) return m;
        for(String k:rows.get(0).keySet()) {
            if(k.matches("\\d{2}-[A-Za-z]{3}-\\d{2}")||k.matches("m\\d+"))
                if(!m.contains(k)) m.add(k);
        }
        return m;
    }

    private String str(Map<String,Object> m, String k) {
        Object v=m.get(k); return v==null?"":v.toString();
    }
    private int toInt(Map<String,Object> m, String k) {
        Object v=m.get(k); if(v==null)return 0;
        if(v instanceof Number)return((Number)v).intValue();
        try{return Integer.parseInt(v.toString());}catch(Exception e){return 0;}
    }
    private double toD(Object v) {
        if(v==null)return 0; if(v instanceof Number)return((Number)v).doubleValue();
        try{return Double.parseDouble(v.toString());}catch(Exception e){return 0;}
    }
    private String fmtNum(Object v) {
        if(v==null)return"-"; double d=toD(v); if(d==0)return"-";
        NumberFormat nf=NumberFormat.getNumberInstance(Locale.US);
        nf.setMinimumFractionDigits(2); nf.setMaximumFractionDigits(2);
        return d<0?"("+nf.format(Math.abs(d))+")":nf.format(d);
    }
    private String fmtDate(Object v) {
        if(v==null)return"";
        if(v instanceof Date)return new SimpleDateFormat("dd-MM-yyyy").format((Date)v);
        return v.toString();
    }
}