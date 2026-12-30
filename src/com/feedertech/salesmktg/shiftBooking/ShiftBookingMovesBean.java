package com.feedertech.salesmktg.shiftBooking;

import java.util.List;

public class ShiftBookingMovesBean {

	private List polListhands;
	private String voyageNo;
	private int totalMoves;

	
	public List getPolListhands() {
		return polListhands;
	}

	public void setPolListhands(List polListhands) {
		this.polListhands = polListhands;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public int getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(int totalMoves) {
		this.totalMoves = totalMoves;
	}

}
