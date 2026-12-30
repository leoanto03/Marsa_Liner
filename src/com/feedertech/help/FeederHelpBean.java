package com.feedertech.help;

import java.util.List;

public class FeederHelpBean {
	private int faqSlNo;
	private String faqQuestion;
	private String faqAnswer;
	private String select;
	private String wikiReplyComments;
	private String refNo;
	private String date1;
	private String release;
	private String module;
	private String moduleName;
	private String reference;
	private String description;
	private String fileName;
	private String filePath;
	private List<FeederHelpBean> lBean;

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getDate1() {
		return date1;
	}

	public void setDate1(String date1) {
		this.date1 = date1;
	}

	public String getRelease() {
		return release;
	}

	public void setRelease(String release) {
		this.release = release;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<FeederHelpBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<FeederHelpBean> lBean) {
		this.lBean = lBean;
	}

	public int getFaqSlNo() {
		return faqSlNo;
	}

	public String getFaqQuestion() {
		return faqQuestion;
	}

	public String getFaqAnswer() {
		return faqAnswer;
	}

	public void setFaqSlNo(int faqSlNo) {
		this.faqSlNo = faqSlNo;
	}

	public void setFaqQuestion(String faqQuestion) {
		this.faqQuestion = faqQuestion;
	}

	public void setFaqAnswer(String faqAnswer) {
		this.faqAnswer = faqAnswer;
	}

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	public String getWikiReplyComments() {
		return wikiReplyComments;
	}

	public void setWikiReplyComments(String wikiReplyComments) {
		this.wikiReplyComments = wikiReplyComments;
	}

}
