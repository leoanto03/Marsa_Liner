package com.feedertech.common.excel.importexport;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import javax.servlet.ServletContext;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class XmlDomParserForExcel {
	public final static String CELL_TYPE_STRING = "String";
	public final static String CELL_TYPE_INTEGER = "Integer";
	public final static String CELL_TYPE_NUMERIC = "Numeric";
	public final static List<ExcelReportHeaderBean> getReportHeader(ServletContext context, String xmlName) throws Exception {

		String xmlPath = "excelImportConfig/" + xmlName;

		SAXParserFactory factory = SAXParserFactory.newInstance();
		SaxParseHandlerForExcel parseHandler = new SaxParseHandlerForExcel();
		try {
			SAXParser saxParser = factory.newSAXParser();
			saxParser.parse(new InputSource(context.getClassLoader().getResourceAsStream(xmlPath)), parseHandler);
		} catch (SAXException se) {
			se.printStackTrace();
		} catch (ParserConfigurationException pce) {
			pce.printStackTrace();
		} catch (IOException ie) {
			ie.printStackTrace();
		}
		return parseHandler.getHeaderDefinitons();
	}
}

class SaxParseHandlerForExcel extends DefaultHandler {
	private static final String TAG_EXCEL = "excel";
	private static final String TAG_COLUMNDEF = "columndef";
	private static final String TAG_COLUMNINDEX = "columnindex";
	private static final String TAG_PROPERTY = "property";
	private static final String TAG_CELLTYPE = "cell-type";
	private static final String TAG_ISMANDATORY = "ismandatory";

	private final Stack<String> tagsStack = new Stack<String>();
	private final StringBuilder tempVal = new StringBuilder();

	private List<ExcelReportHeaderBean> reportHeaderBeanList;
	private ExcelReportHeaderBean reportHeaderBean;

	@Override
	public void startElement(String uri, String localName, String qName, Attributes attributes) {
		pushTag(qName);
		tempVal.setLength(0);
		switch (qName) {
		case TAG_EXCEL:
			reportHeaderBeanList = new ArrayList<ExcelReportHeaderBean>();
			break;
		case TAG_COLUMNDEF:
			reportHeaderBean = new ExcelReportHeaderBean();
			break;
		}
	}

	@Override
	public void characters(char ch[], int start, int length) {
		tempVal.append(ch, start, length);
	}

	@Override
	public void endElement(String uri, String localName, String qName) {
		String tag = peekTag();
		if (!qName.equals(tag)) {
			throw new InternalError();
		}

		popTag();

		String value = tempVal.toString().trim();
		switch (tag) {

		case TAG_COLUMNINDEX:
			reportHeaderBean.setColumnIndex(Integer.parseInt(value));
			break;
		case TAG_PROPERTY:
			reportHeaderBean.setProperty(value);
			break;
		case TAG_CELLTYPE:
			reportHeaderBean.setCellType(value);
			break;
		case TAG_ISMANDATORY:
			reportHeaderBean.setIsMandatory(Boolean.parseBoolean(value));
			break;
		case TAG_COLUMNDEF:
			reportHeaderBeanList.add(reportHeaderBean);
			break;
		}
	}

	@Override
	public void startDocument() {
		pushTag("");
	}

	public List<ExcelReportHeaderBean> getHeaderDefinitons() {
		return reportHeaderBeanList;
	}

	private void pushTag(String tag) {
		tagsStack.push(tag);
	}

	private String popTag() {
		return tagsStack.pop();
	}

	private String peekTag() {
		return tagsStack.peek();
	}
}