<div class="panel-body">
	<form name="insformCL" method="POST" class="form-horizontal" novalidate>
		<div class="row book-widget-row">
			<div class="col-md-6">
				<div class="form-group">
					<label class="col-md-6 control-label">Club</label>
					<div class="col-md-6">
						<select class="form-control input-sm"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.clubCode"
							id="clubCode" name="clubCode"
							ng-options="club.clubCode as club.clubName for club in clubList"
							name="Club Name" friendly-name="Club Name" validation="required"></select>
					</div>
				</div>
				<!-- Club -->
				<div class="form-group">
					<label class="col-md-6 control-label">From Date</label>
					<div class="col-md-6">
						<ng-bs3-datepicker
							data-ng-model="insuranceMasterBean.insuranceTypeCLBean.fromDate"
							id="fromDateCL" name="fromDateCL"
							data-ng-change="checkDatesCL(insuranceMasterBean.insuranceTypeCLBean)"
							friendly-name="From Date" validation="required" />
						/>
					</div>
				</div>
				<!-- From Date -->
				<div class="form-group">
					<label class="col-md-6 control-label">No of Days</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" name="No of Days"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.noOfDays"
							readonly
							data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> GRT </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" name="GRT"
							ng-model="grt" readonly
							data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Rate for P&I <b>(USD)</b>
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm text-right"
							friendly-name="Rate for P&I" name="ratePNI" id="ratePNI"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.ratePNI"
							validation="required"
							data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)"
							ng-pattern-restrict="^\d+(?:\.\d{0,5})?$">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Rate for DTH/H&M <b>(USD)</b>
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm text-right"
							friendly-name="Rate for DTH H&M" name="rateDTHHNM"
							id="rateDTHHNM"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.rateDTHHNM"
							validation="required"
							data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)"
							ng-pattern-restrict="^\d+(?:\.\d{0,5})?$">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Value for FD&D</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm text-right"
							friendly-name="Value for FD&D" name="valueFDND" id="valueFDND"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.valueFDND"
							validation="required"
							data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)"
							ng-pattern-restrict="^\d+(?:\.\d{0,5})?$">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Bunker Premium</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm text-right"
							friendly-name="Value for Bunker" name="valueBunker"
							id="valueBunker"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.valueBunker"
							validation="required"
							data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)"
							ng-pattern-restrict="^\d+(?:\.\d{0,5})?$">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Calculation Type</label>
					<div class="col-md-6">
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" name="yearBasedCal"
								ng-model="yearBasedCalc" value="Y"
								ng-click="daysFunc(365,insuranceMasterBean.insuranceTypeCLBean)">
								<i></i> 365 Days
							</label>
						</div>
						<div class="radio  radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" ng-model="yearBasedCalc" value="N"
								name="yearBasedCal"
								ng-click="daysFunc(366,insuranceMasterBean.insuranceTypeCLBean)">
								<i></i> 366 Days
							</label>
						</div>
					</div>
				</div>
				<br>
				<div class="form-group">
					<label class="col-md-6 control-label">Redelivered Date</label>
					<div class="col-md-6">
						<ng-bs3-datepicker
							data-ng-model="insuranceMasterBean.insuranceTypeCLBean.returnDate"
							id="returnDateCL" name="returnDateCL"
							data-ng-change="checkCreditDatesCL(insuranceMasterBean.insuranceTypeCLBean)"
							friendly-name="Return From Date" />
						/>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">No of Days (Credit Note)</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" name="No of Days"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.noOfCreditDays"
							readonly
							data-ng-change="calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)">
					</div>
				</div>
				<!--  <div class="form-group">
     <label class="col-md-6 control-label">Value for Bunker</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Value for Bunker" name="valueBunker" id="valueBunker"
       ng-model="insuranceMasterBean.insuranceTypeCLBean.valueBunker" validation="required"
       data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$">
     </div>
    </div> -->
				<!--  <div class="form-group">
     <label class="col-md-6 control-label">
      Rate for Bunker
      <b>(USD)</b>
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Rate for Bunker" name="rateBunker" id="rateBunker"
       ng-model="insuranceMasterBean.insuranceTypeCLBean.rateBunker" validation="required"
       data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$">
     </div>
    </div> -->
			</div>
			<div class="col-md-6">
				<div class="form-group">
					<label class="col-md-6 control-label">Broker</label>
					<div class="col-md-6">
						<select class="form-control input-sm"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.brokerCode"
							ng-options="broker.brokerCode as broker.brokerName for broker in brokerList"
							name="brokerCodeCL" id="brokerCodeCL" friendly-name="Broker Name"
							validation="required"></select>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">To Date</label>
					<div class="col-md-6">
						<ng-bs3-datepicker
							data-ng-model="insuranceMasterBean.insuranceTypeCLBean.toDate"
							id="toDateCl" name="toDateCL"
							data-ng-change="checkDatesCL(insuranceMasterBean.insuranceTypeCLBean)"
							friendly-name="To Date" validation="required" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Min No of Days</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							friendly-name="Min No of Days" name="Min No of Days"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.minNoOfDays"
							validation="integer|required"
							data-ng-change="calculateCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean); calculateCreditCLPremiumValue(insuranceMasterBean.insuranceTypeCLBean)"
							ng-pattern-restrict="{{numExp}}">
					</div>
				</div>
				<!-- TOdate -->
				<div class="form-group">
					<label class="col-md-6 control-label">Premium for P&I</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Premium for P&I"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumPNI"
							readonly>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Premium for DTH/H&M</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Premium for DTH/H&M"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumDTHHNM"
							readonly>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Premium for FD&D</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Premium for FD&D"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumFDND"
							readonly>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Premium for Bunker</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Premium for Bunker"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumBunker"
							readonly>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Total Premium</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Total Premium"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.totalPremium"
							readonly>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">Per Day Premium</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Per Day Premium"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.perDayPremium"
							readonly>
					</div>
				</div>
				<br>
				<div class="form-group">
					<label class="col-md-6 control-label">P&I Credit Note</label>
					<div class="col-md-6">
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.premiumCreditPNI == null 
							|| insuranceMasterBean.insuranceTypeCLBean.premiumCreditPNI==0 
							|| insuranceMasterBean.insuranceTypeCLBean.premiumCreditPNI>0" type="text" class="form-control input-sm"
							name="Premium for P&I (Credit)"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumCreditPNI"
							readonly>
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.premiumCreditPNI != null 
							&& insuranceMasterBean.insuranceTypeCLBean.premiumCreditPNI<0" type="text" class="form-control input-sm"
							name="Premium for P&I (Credit)"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumCreditPNI"
							readonly style="color: red;">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">DTH/H&M Credit Note</label>
					<div class="col-md-6">
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.premiumCreditDTHHNM == null 
							|| insuranceMasterBean.insuranceTypeCLBean.premiumCreditDTHHNM==0 
							|| insuranceMasterBean.insuranceTypeCLBean.premiumCreditDTHHNM>0" type="text" class="form-control input-sm"
							name="Premium for DTH/H&M (Credit)"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumCreditDTHHNM"
							readonly>
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.premiumCreditDTHHNM != null 
							&& insuranceMasterBean.insuranceTypeCLBean.premiumCreditDTHHNM<0" type="text" class="form-control input-sm"
							name="Premium for DTH/H&M (Credit)"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumCreditDTHHNM"
							readonly style="color: red;">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">FD&D Credit Note</label>
					<div class="col-md-6">
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.premiumCreditFDND == null 
							|| insuranceMasterBean.insuranceTypeCLBean.premiumCreditFDND==0 
							|| insuranceMasterBean.insuranceTypeCLBean.premiumCreditFDND>0" type="text" class="form-control input-sm"
							name="Premium for FD&D (Credit)"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumCreditFDND"
							readonly>
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.premiumCreditFDND != null 
							&& insuranceMasterBean.insuranceTypeCLBean.premiumCreditFDND<0" type="text" class="form-control input-sm"
							name="Premium for FD&D (Credit)"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumCreditFDND"
							readonly style="color: red;">
					</div>
				</div>
				<!-- <div class="form-group">
					<label class="col-md-6 control-label">Bunker Credit Note</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Premium for Bunker (Credit)"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.premiumCreditBunker"
							readonly>
					</div>
				</div> -->
				<div class="form-group">
					<label class="col-md-6 control-label">Total Credit Note</label>
					<div class="col-md-6">
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.totalCreditPremium == null 
							|| insuranceMasterBean.insuranceTypeCLBean.totalCreditPremium==0 
							|| insuranceMasterBean.insuranceTypeCLBean.totalCreditPremium>0" type="text" class="form-control input-sm"
							name="Total Credit Note"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.totalCreditPremium"
							readonly>
						<input ng-if="insuranceMasterBean.insuranceTypeCLBean.totalCreditPremium != null 
							&& insuranceMasterBean.insuranceTypeCLBean.totalCreditPremium<0" type="text" class="form-control input-sm"
							name="Total Credit Note"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.totalCreditPremium"
							readonly style="color: red;">
					</div>
				</div>
				<!-- <div class="form-group">
					<label class="col-md-6 control-label">Per Day Credit Premium</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="Per Day Premium"
							ng-model="insuranceMasterBean.insuranceTypeCLBean.perDayCreditPremium"
							readonly>
					</div>
				</div> -->
			</div>
		</div>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success"
						ng-click=saveCL(insuranceMasterBean,insformCL) type="submit">
						<i class="fa fa-save"></i> Save
					</button>
				</div>
			</div>
		</div>
	</form>
</div>