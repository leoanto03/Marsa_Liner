package com.feedertech.finance.controlscreen.tariffTicketRequest;

public class TariffTicketBean {
	private String tariffTicketNo;
	private TariffRequestBean tariffRequest;
	private TariffResponseBean tariffResponse;
	
	public String getTariffTicketNo() {
		return tariffTicketNo;
	}
	
	public void setTariffTicketNo(String tariffTicketNo) {
		this.tariffTicketNo = tariffTicketNo;
	}

	public TariffRequestBean getTariffRequest() {
		return tariffRequest;
	}

	public void setTariffRequest(TariffRequestBean tariffRequest) {
		this.tariffRequest = tariffRequest;
	}

	public TariffResponseBean getTariffResponse() {
		return tariffResponse;
	}

	public void setTariffResponse(TariffResponseBean tariffResponse) {
		this.tariffResponse = tariffResponse;
	}
	
}
