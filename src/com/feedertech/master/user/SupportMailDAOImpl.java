package com.feedertech.master.user;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;

import microsoft.exchange.webservices.data.core.ExchangeService;
import microsoft.exchange.webservices.data.core.enumeration.misc.ExchangeVersion;
import microsoft.exchange.webservices.data.core.enumeration.property.WellKnownFolderName;
import microsoft.exchange.webservices.data.core.enumeration.search.SortDirection;
import microsoft.exchange.webservices.data.core.service.item.EmailMessage;
import microsoft.exchange.webservices.data.core.service.item.Item;
import microsoft.exchange.webservices.data.core.service.schema.ItemSchema;
import microsoft.exchange.webservices.data.credential.ExchangeCredentials;
import microsoft.exchange.webservices.data.credential.WebCredentials;
import microsoft.exchange.webservices.data.search.FindItemsResults;
import microsoft.exchange.webservices.data.search.ItemView;

@Repository
public class SupportMailDAOImpl implements SupportMailDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SupportMailDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;

	/*
	 * @Override public SupportMail getMail(String mailDate){ String[] arr =
	 * null; String split = "",emailId; String[] array;
	 * 
	 * SupportMail supportMail = new SupportMail();
	 * 
	 * // Properties props = new Properties(); //
	 * props.setProperty("mail.store.protocol", "imaps"); // // String host =
	 * "smtp.sendgrid.net";//or IP address // Properties props1 = new
	 * Properties(); // props1.put("mail.smtp.auth", "true"); //
	 * props1.put("mail.smtp.starttls.enable", "true"); //
	 * props1.put("mail.smtp.host", host); // props1.put("mail.smtp.port",
	 * "587");
	 * 
	 * try{ // Authenticator authenticator = new Authenticator() { // @Override
	 * // protected PasswordAuthentication getPasswordAuthentication() { //
	 * return new PasswordAuthentication("simaparagontest@gmail.com",
	 * "simadubai"); // } // };
	 * 
	 * ExchangeService service = new
	 * ExchangeService(ExchangeVersion.Exchange2010_SP2); service.setUrl(new
	 * URI("https://webmail.simatech.com/EWS/Exchange.asmx"));
	 * ExchangeCredentials credentials = new WebCredentials("support",
	 * "gopes$123"); service.setCredentials(credentials);
	 * System.out.println(service.getUrl()); Folder inbox = Folder.bind(service,
	 * WellKnownFolderName.Inbox);
	 * 
	 * 
	 * 
	 * // Session session = Session.getInstance(props, null); // Store store =
	 * session.getStore(); // store.connect("imap.gmail.com",
	 * "simaparagontest@gmail.com", "simadubai"); // Folder inbox =
	 * store.getFolder("INBOX"); // inbox.open(Folder.READ_WRITE);
	 * 
	 * // DateFormat formatter1; // formatter1 = new
	 * SimpleDateFormat("dd/MM/yyyy"); // Date date1 =
	 * formatter1.parse(mailDate); // Flags seen = new Flags(Flags.Flag.SEEN);
	 * // //FlagTerm unseenFlagTerm = new FlagTerm(seen, false); // //Message
	 * messages[] = inbox.search(unseenFlagTerm); // Message[] messages =
	 * inbox.getMessages(); // if (messages.length == 0) //
	 * System.out.println("No messages found."); // else{ // for (int j = 0; j <
	 * messages.length; j++) { // //messages[j].setFlag(Flags.Flag.SEEN, true);
	 * // String d = messages[j].getReceivedDate().toString(); // Date v_date =
	 * new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy",
	 * Locale.ENGLISH).parse(d); // DateFormat format = new
	 * SimpleDateFormat("dd/MM/yyyy"); // String receivedDate =
	 * format.format(v_date); // Date date = format.parse(receivedDate); // int
	 * i = date.compareTo(date1); // if(i == 0){ //
	 * messages[j].setFlag(Flags.Flag.SEEN, true); //
	 * System.out.println("mail count....."+messages.length); //
	 * System.out.println("UUUUUUUUUUU" +i); // // Address[] in =
	 * messages[j].getFrom(); // for (Address address : in) { //
	 * System.out.println("FROM:" + address.toString()); // arr =
	 * address.toString().split("\\<"); // } // /*split = arr[1]; // arr =
	 * split.split("\\>"); // emailId = arr[0];
	 */
	// Object content = messages[j].getContent();
	// List<String> arr2 = new ArrayList<String>();
	// if (content instanceof String)
	// {
	// System.out.println("split arr");
	// String body = (String)content;
	// System.out.println("SENT DATE:" + messages[j].getSentDate());
	// System.out.println("SUBJECT:" + messages[j].getSubject());
	// System.out.println("CONTENT:" + body);
	//
	// }
	// else if (content instanceof Multipart)
	// {
	// System.out.println("Multipart split arr");
	// Multipart mp = (Multipart) messages[j].getContent();
	// BodyPart bp = mp.getBodyPart(0);
	// System.out.println("SENT DATE:" + messages[j].getSentDate());
	// System.out.println("SUBJECT:" + messages[j].getSubject());
	// System.out.println("CONTENT:" + bp.getContent());
	// split = bp.getContent().toString();
	//
	// }
	// }
	//
	//
	// }
	// }
	// }catch (NoSuchProviderException e) {
	// System.out.println(e.toString());
	// System.exit(1);
	// } catch (MessagingException e) {
	// System.out.println(e.toString());
	// System.exit(2);
	// } catch (IOException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// } catch (ParseException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// }
	// return supportMail;

	// }

	@Override
	public boolean pushToDB() {
		boolean isSuccess = false;
		String receivedDate;
		Date rDate;
		Date mDate;
		int count = 1;
		String maxDate = "";
		String status = "O";
		try {
			ExchangeService service = new ExchangeService(ExchangeVersion.Exchange2010_SP2);
			service.setUrl(new URI(""));
			ExchangeCredentials credentials = new WebCredentials("support", "gopes$123");
			service.setCredentials(credentials);
			System.out.println(service.getUrl());

			ItemView view = new ItemView(500);
			view.getOrderBy().add(ItemSchema.DateTimeReceived, SortDirection.Descending);
			// view.set PropertySet(new PropertySet(BasePropertySet.IdOnly,
			// ItemSchema.Subject, ItemSchema.DateTimeReceived,
			// BasePropertySet.));
			FindItemsResults<Item> findResults = service.findItems(WellKnownFolderName.Inbox, view);
			for (Item item : findResults) {
				String d = item.getDateTimeReceived().toString();
				Date v_date = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH).parse(d);
				DateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				receivedDate = format1.format(v_date);
				String sender = ((EmailMessage) item).getSender().getName();
				rDate = format1.parse(receivedDate);

				if (count == 1) {
					count = 2;
					maxDate = jdbcTemplate.queryForObject(SupportMailQueryUtil.MAX_DATE, String.class);
				}
				mDate = format1.parse(maxDate);
				int i = rDate.compareTo(mDate);
				if (i > 0) {
					jdbcTemplate.update(SupportMailQueryUtil.INSERT_MAIL, new Object[] { receivedDate, item.getSubject().toString(), status, sender });
				}
			}
			isSuccess = true;
		} catch (Exception e) {

		}
		return isSuccess;
	}

	@Override
	public boolean getMail(SupportMail supportMail) {
		boolean isSuccess = false;
		List<SupportMailPop> list = new ArrayList<>();
		try {
			list = getList(supportMail);
			for (SupportMailPop obj : list) {
				String[] arr = obj.getMailDate1().split(" ");
				obj.setMailDate(arr[0]);
				obj.setMailTime(arr[1]);
			}
			isSuccess = true;
			excellexport(list, ConfigurationProps.exportFilesPath, null);

		} catch (Exception e) {

		}
		return isSuccess;
	}

	@Override
	public List<SupportMailPop> getList(SupportMail supportMail) {
		List<SupportMailPop> list = new ArrayList<>();
		String whereCond = "";
		try {
			if (supportMail.getIssueDate() != null && !supportMail.getIssueDate().isEmpty()) {
				whereCond = "where mail_date::date=to_date('" + supportMail.getIssueDate() + "','dd/mm/yyyy')";
			}
			if (supportMail.getAssignedTo() != "") {
				if (!whereCond.isEmpty())
					whereCond += " and assigned_to='" + supportMail.getAssignedTo() + "'";
				else
					whereCond += " where assigned_to='" + supportMail.getAssignedTo() + "'";
			}
			if (supportMail.getStatus() != "") {
				if (!whereCond.isEmpty())
					whereCond += " and status='" + supportMail.getStatus() + "'";
				else
					whereCond += " where status='" + supportMail.getStatus() + "'";
			}
			if (supportMail.getSender() != "") {
				if (!whereCond.isEmpty())
					whereCond += " and sender ilike '%" + supportMail.getSender() + "%'";
				else
					whereCond += " where sender ilike '%" + supportMail.getSender() + "%'";
			}
			// + INTERVAL '1 hour 30 min'
			String SELECT_LIST = "select to_char(mail_date,'dd/mm/yyyy hh:mi:ss') mailDate,to_char(mail_date,'dd/mm/yyyy hh:mi:ss') mailDate1, "
					+ "subject subject, "
					+ "case when issue_type='C' then 'Change' when issue_type='R1' then 'Request' when issue_type='B' then 'bug' when issue_type='I' then 'Internal Communication' "
					+ " when issue_type='A' then 'Amendment' when issue_type='R2' then 'Reply' when issue_type='R3' then 'Reminder'  else '' end as issueType, "
					+ "case when assigned_to='vijitha' then 'Vijitha' when assigned_to='dhivya' then 'Dhivya' when assigned_to='harsha' then 'Harsha' when assigned_to='sakthi' then 'Sakthi' when assigned_to='abbas' then 'Abbas' when assigned_to='bharath' then 'Bharath' when assigned_to='joseph' then 'Joseph' when assigned_to='muthu' then 'Muthu' when assigned_to='jayanthi' then 'Jayanthi' when assigned_to='anand' then 'Anand' when assigned_to='bhuvana' then 'Bhuvana' when assigned_to='gopi' then 'Gopi' when assigned_to='dr' then 'Dr.' when assigned_to='gowtham' then 'Gowtham'  when assigned_to='mani' then 'Mani' else '' end popAssignedTo, "
					+ "case when status='O' then 'Open' when status='N' then 'Not to be replied' when status='C' then 'Closed' when status='W' then 'Work In Progress' else '' end as popStatus, "
					+ "resolution resolution, " + "sender sender, " + "to_char(start_date,'dd/mm/yyyy') startDate,to_char(end_date,'dd/mm/yyyy') endDate, "
					+ "support_mail_id supportId " + "from support_mail " + whereCond + "order by mail_date desc";

			list = jdbcTemplate.query(SELECT_LIST, new BeanPropertyRowMapper<>(SupportMailPop.class));
			
			try {
				
				auditLogDao.auditLogForInsertList(new Object(),"F3514","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		} catch (Exception e) {

		}
		return list;
	}

	@Override
	public SupportMailPop getEditList(SupportMailPop supportMail) {
		SupportMailPop editList = new SupportMailPop();
		try {
			editList = jdbcTemplate.queryForObject(SupportMailQueryUtil.SELECT_LIST_EDIT, new Object[] { supportMail.getSupportId() }, new BeanPropertyRowMapper<>(
					SupportMailPop.class));
		} catch (Exception e) {

		}
		return editList;
	}

	@Override
	public boolean update(SupportMailPop supportMail) {
		boolean isSuccess = false;
		String startDate = null;
		String endDate = null;
		try {
			if (supportMail.getStartDate() != null && supportMail.getStartDate() != "")
				startDate = supportMail.getStartDate();
			if (supportMail.getEndDate() != null && supportMail.getEndDate() != "")
				endDate = supportMail.getEndDate();
			jdbcTemplate.update(SupportMailQueryUtil.UPDATE,
					new Object[] { supportMail.getIssueType(), supportMail.getPopAssignedTo(), supportMail.getPopStatus(), supportMail.getResolution(), startDate, endDate,
							supportMail.getSupportId() });
			isSuccess = true;
		} catch (Exception e) {

		}
		return isSuccess;
	}

	public void excellexport(List<SupportMailPop> objWholeData, String filepath, String fileNme) {

		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Support Mail");
			// setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "SupportMail";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void excelexport(List<SupportMailPop> objWholeData, String filepath, String fileNme) {

		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.YELLOW.index);
			font.setFontHeightInPoints((short) 15);
			font.setColor(HSSFColor.YELLOW.index);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);

			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Support Mail Summary");
			// setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSummaryHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "SupportMailSummary";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Support Mail");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row0 = excelsheet.createRow((short) 0);
			Row row = excelsheet.createRow((short) 1);
			row.setHeight((short) 700);
			// subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Time");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 2, 5));
			cell = row.createCell((short) 2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sender");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 6, 9));
			cell = row.createCell((short) 6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Subject");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 10, 11));
			cell = row.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Issue Type");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 12, 14));
			cell = row.createCell((short) 12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Assigned To");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 15, 16));
			cell = row.createCell((short) 15);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Status");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 17, 18));
			cell = row.createCell((short) 17);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Start Date");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 19, 20));
			cell = row.createCell((short) 19);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("End Date");

			excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 21, 23));
			cell = row.createCell((short) 21);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Resolution/Remarks");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSummaryHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row0 = excelsheet.createRow((short) 0);
			Row row = excelsheet.createRow((short) 1);
			row.setHeight((short) 700);
			// subHeaderStyle.setWrapText(true);

			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Bug");

			// excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 2, 5));
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Changes");

			// excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 6, 9));
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Request");

			// excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 12, 14));
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Amendment/User Mistake");

			// excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 15, 16));
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Internal Communication");

			// excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 17, 18));
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Reply Mail");

			// excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 19, 20));
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remainder");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, List<SupportMailPop> objWholeData, XSSFCellStyle subHeaderStyle) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 2;

			/*
			 * excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 2, 5));
			 * cell = row.createCell((short)2);
			 */
			for (int i = 0; i < objWholeData.size(); i++) {
				Row row = excelsheet.createRow((short) rCount);
				int count = 0;

				
				Integer Total =  Integer.parseInt(objWholeData.get(i).getBug() )+  Integer.parseInt(objWholeData.get(i).getChanges())+
						 Integer.parseInt(objWholeData.get(i).getRequest()) +  Integer.parseInt(	objWholeData.get(i).getAmendment())
						+ Integer.parseInt(objWholeData.get(i).getInternalCommunication())+ Integer.parseInt(objWholeData.get(i).getReply())+
						 Integer.parseInt(objWholeData.get(i).getRemainder());
						 
				
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getMailDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(Total);

				//excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 2, 5));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getBug());

				//excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 6, 9));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getChanges());

				//excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 10, 11));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getRequest());


				//excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 15, 16));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getAmendment());

				//excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 17, 18));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getInternalCommunication());

				//excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 19, 20));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getReply());

				//excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 21, 23));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objWholeData.get(i).getRemainder());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("SupportMail")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/SupportMail.xlsx";
		}

		System.out.println("file name");
		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			System.out.println(fileName);
			workbook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@Override
	public List<SupportMailPop> getSummaryList(SupportMail supportMail) {
		List<SupportMailPop> list = new ArrayList<>();
		String whereCond = "";
		try {
			if (supportMail.getFromDate() != null && !supportMail.getFromDate().isEmpty()) {
				whereCond = "where mail_date BETWEEN to_date('" + supportMail.getFromDate() + "','dd/mm/yyyy') AND to_date('" + supportMail.getToDate() + "','dd/mm/yyyy')+1 ";
			}

			String SELECT_LIST =

			"with dateseries as(select  mail_date::date as date " + "from support_mail  " + whereCond + "   group by date " + ") "
					+ "select distinct   date as  mailDate,(select count(*) from support_mail  where issue_type='C' and support_mail.mail_date::date =ds.date) Changes, "
					+ "(select count(*) from support_mail  where issue_type='R1' and support_mail.mail_date::date =ds.date)as  Request, "
					+ "(select count(*) from support_mail  where issue_type='R2' and support_mail.mail_date::date =ds.date) as Reply, "
					+ "(select count(*) from support_mail  where issue_type='R3' and support_mail.mail_date::date =ds.date) as Remainder, "
					+ "(select count(*) from support_mail  where issue_type='I' and support_mail.mail_date::date =ds.date) as InternalCommunication, "
					+ "(select count(*) from support_mail  where issue_type='B' and support_mail.mail_date::date =ds.date) as Bug, "
					+ "(select count(*) from support_mail  where issue_type='A' and support_mail.mail_date::date =ds.date) as Amendment " + " "
					+ "from  dateseries ds inner join support_mail sm on ds.date = sm.mail_date::date  order by date  asc  ";

			list = jdbcTemplate.query(SELECT_LIST, new BeanPropertyRowMapper<>(SupportMailPop.class));
			
			try {
				
				auditLogDao.auditLogForInsertList(new Object(),"F3539","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {

		}
		return list;
	}

	@Override
	public boolean getExcelExport(SupportMail supportMail) {
		boolean isSuccess = false;
		List<SupportMailPop> list = new ArrayList<>();
		SupportMailPop editList = new SupportMailPop();

		try {
			list = getSummaryList(supportMail);
			
			isSuccess = true;

			excelexport(list, ConfigurationProps.exportFilesPath, null);

		} catch (Exception e) {

		}
		return isSuccess;
	}

}
