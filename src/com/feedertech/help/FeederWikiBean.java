package com.feedertech.help;

public class FeederWikiBean {
	private int wikiSlNo;
	private String wikiTitle;
	private String wikiAnswer;
	private String select;
	private String wikiReplyComments;

	public int getWikiSlNo() {
		return wikiSlNo;
	}

	public String getWikiTitle() {
		return wikiTitle;
	}

	public String getWikiAnswer() {
		return wikiAnswer;
	}

	public void setWikiSlNo(int wikiSlNo) {
		this.wikiSlNo = wikiSlNo;
	}

	public void setWikiTitle(String wikiTitle) {
		this.wikiTitle = wikiTitle;
	}

	public void setWikiAnswer(String wikiAnswer) {
		this.wikiAnswer = wikiAnswer;
	}

	public String getSelect() {
		return select;
	}

	public String getWikiReplyComments() {
		return wikiReplyComments;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	public void setWikiReplyComments(String wikiReplyComments) {
		this.wikiReplyComments = wikiReplyComments;
	}

}
