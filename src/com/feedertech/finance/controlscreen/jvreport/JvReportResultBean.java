package com.feedertech.finance.controlscreen.jvreport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;

public class JvReportResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<JvReportBean> lJvTariffBean;
	private List<JournalVoucherDTO>  listJournalVoucherDTO;
	private List ldata;
	private String filepath;
	
	

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public List<JvReportBean> getlJvTariffBean() {
		return lJvTariffBean;
	}

	public void setlJvTariffBean(List<JvReportBean> lJvTariffBean) {
		this.lJvTariffBean = lJvTariffBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<JournalVoucherDTO> getListJournalVoucherDTO() {
		return listJournalVoucherDTO;
	}

	public void setListJournalVoucherDTO(List<JournalVoucherDTO> listJournalVoucherDTO) {
		this.listJournalVoucherDTO = listJournalVoucherDTO;
	}

	 

}
