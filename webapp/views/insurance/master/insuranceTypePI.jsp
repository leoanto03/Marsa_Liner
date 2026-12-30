<div class="panel-body">
 <form novalidate class="form-horizontal" name="insformPI" method="POST">
  <div class="row book-widget-row">
   <div class="col-md-6">
    <div class="form-group">
     <label class="col-md-6 control-label">Club</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceMasterBean.insuranceTypePIBean.clubCode"
       ng-options="club.clubCode as club.clubName for club in clubList" id="clubCodePI" name="clubCodePI" form-name="insformPI" friendly-name="Club" validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">From Date</label>
     <div class="col-md-6">
     <ng-bs3-datepicker data-ng-model="insuranceMasterBean.insuranceTypePIBean.fromDate" id="fromDateP" name="fromDateP" form-name="insformPI"
     data-ng-change="checkDatesPI(insuranceMasterBean.insuranceTypePIBean)"
        friendly-name="From Date" validation="required"/>
        
      <!-- <ng-bs3-datepicker data-ng-model="insuranceMasterBean.insuranceTypePIBean.fromDate" id="fromDate" name="fromDate"
       data-ng-change="checkDates(insuranceMasterBean.insuranceTypePIBean.toDate,insuranceMasterBean.insuranceTypePIBean.fromDate)" validation="required" friendly-name="From Date"/> -->
     </div>
    </div>
				<div class="form-group">
					<label class="col-md-6 control-label">No of Days</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" name="No of Days"
							ng-model="insuranceMasterBean.insuranceTypePIBean.noOfDays"
							readonly
							data-ng-change="calculatePIPremiumValue(insuranceMasterBean.insuranceTypePIBean)">
					</div>
				</div>
    <div class="form-group">
     <label class="col-md-6 control-label"> GRT </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm" friendly-name="GRT" name="GRT" ng-model="grt" readonly
       data-ng-change="calculatePIPremiumValue(insuranceMasterBean.insuranceTypePIBean)">
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label"> Rate(USD)</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Rate" name="rate" id="rate"
       ng-model="insuranceMasterBean.insuranceTypePIBean.rate" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculatePIPremiumValue(insuranceMasterBean.insuranceTypePIBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label"> XS Loss</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="XS Loss" friendly-name="XS Loss"
       ng-model="insuranceMasterBean.insuranceTypePIBean.xsLoss" validation="numeric_signed|required"
       data-ng-change="calculatePIPremiumValue(insuranceMasterBean.insuranceTypePIBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Adjustment</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="Adjustment" friendly-name="Adjustment"
       ng-model="insuranceMasterBean.insuranceTypePIBean.adjustment" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculatePIPremiumValue(insuranceMasterBean.insuranceTypePIBean)" >
     </div>
    </div>
				<div class="form-group">
					<label class="col-md-6 control-label">Calculation Type</label>
					<div class="col-md-6">
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" name="yearBasedCal"
								ng-model="yearBasedCalc" value="Y"
								ng-click="daysFuncPI(365,insuranceMasterBean.insuranceTypePIBean)">
								<i></i> 365 Days
							</label>
						</div>
						<div class="radio  radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" ng-model="yearBasedCalc" value="N"
								name="yearBasedCal"
								ng-click="daysFuncPI(366,insuranceMasterBean.insuranceTypePIBean)">
								<i></i> 366 Days
							</label>
						</div>
					</div>
				</div>
   </div>
   <!-- -end 1st Div -->
   <div class="col-md-6">
    <!-- To Date -->
    <div class="form-group">
     <label class="col-md-6 control-label">Broker</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceMasterBean.insuranceTypePIBean.brokerCode" form-name="insformPI"
       ng-options="broker.brokerCode as broker.brokerName for broker in brokerList" name="brokerCode" id="brokerCode" friendly-name="Broker"
       validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">To Date</label>
     <div class="col-md-6">
      <ng-bs3-datepicker data-ng-model="insuranceMasterBean.insuranceTypePIBean.toDate" id="toDateP" name="toDateP" form-name="insformPI"
		data-ng-change="checkDatesPI(insuranceMasterBean.insuranceTypePIBean)" friendly-name="To Date"
       validation="required"/>
     </div>
    </div>
    		<div class="form-group">
					<label class="col-md-6 control-label">Min No of Days</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							friendly-name="Min No of Days" name="Min No of Days"
							ng-model="insuranceMasterBean.insuranceTypePIBean.minNoOfDays"
							validation="integer|required"
							data-ng-change="calculatePIPremiumValue(insuranceMasterBean.insuranceTypePIBean)"
							ng-pattern-restrict="{{numExp}}">
					</div>
				</div>
    <!-- end TOdate -->
    <!-- end Premium Amt -->
    <div class="form-group">
     <label class="col-md-6 control-label"> P&I Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="P&I Premium" ng-model="insuranceMasterBean.insuranceTypePIBean.pniPremium"
       readonly>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">FD&D Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="FD&D Premium" name="FD&D Premium"
       ng-model="insuranceMasterBean.insuranceTypePIBean.fdndPremium" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculatePIPremiumValue(insuranceMasterBean.insuranceTypePIBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Total P&I + FD&D Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="Total P&I + FD&D Premium"
       ng-model="insuranceMasterBean.insuranceTypePIBean.totalFdndPniPremium" readonly>
     </div>
    </div>
   </div>
  </div>
  <br>
  <br>
  <!-- -end 2nd Div -->
<!--   <div class="row book-widget-row"> -->
<!--    <div class="col-md-12"> -->
<!--     <div class="form-group"> -->
<!--      <label class="col-md-12 control-label text-center bold">P&I DEDUCTIBLES</label> -->
<!--     </div> -->
<!--    </div> -->
<!--    <div class="col-md-6"> -->
<!--     <div class="form-group"> -->
<!--      <label class="col-md-6 control-label">Collision Claims</label> -->
<!--      <div class="col-md-6"> -->
<!--       <input type="text" class="form-control input-sm text-right" name="Collision Claims" friendly-name="Collision Claims" -->
<!--        data-ng-model="insuranceMasterBean.insuranceTypePIBean.collisionClaims" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"/> -->
<!--      </div> -->
<!--     </div> -->
<!--     <div class="form-group"> -->
<!--      <label class="col-md-6 control-label">Fixed & Floating Objects</label> -->
<!--      <div class="col-md-6"> -->
<!--       <input type="text" class="form-control input-sm text-right" friendly-name="Fixed & Floating Objects" name="Fixed & Floating Objects" -->
<!--        data-ng-model="insuranceMasterBean.insuranceTypePIBean.fixednfloatingObjects" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"/> -->
<!--      </div> -->
<!--     </div> -->
<!--     <div class="form-group"> -->
<!--      <label class="col-md-6 control-label">Cargo Claims</label> -->
<!--      <div class="col-md-6"> -->
<!--       <input type="text" class="form-control input-sm text-right" friendly-name="Cargo Claims" name="Cargo Claims" -->
<!--        data-ng-model="insuranceMasterBean.insuranceTypePIBean.cargoClaims" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"/> -->
<!--      </div> -->
<!--     </div> -->
<!--    </div> -->
<!--    <div class="col-md-6"> -->
<!--     <div class="form-group"> -->
<!--      <label class="col-md-6 control-label">Crew Claims</label> -->
<!--      <div class="col-md-6"> -->
<!--       <input type="text" class="form-control input-sm text-right" friendly-name="Crew Claims" name="Crew Claims" -->
<!--        data-ng-model="insuranceMasterBean.insuranceTypePIBean.crewClaims" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"/> -->
<!--      </div> -->
<!--     </div> -->
<!--     <div class="form-group"> -->
<!--      <label class="col-md-6 control-label">All other Claims</label> -->
<!--      <div class="col-md-6"> -->
<!--       <input type="text" class="form-control input-sm text-right" friendly-name="All Other Claims" name="All Other Claims" -->
<!--        data-ng-model="insuranceMasterBean.insuranceTypePIBean.allOtherClaims" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"/> -->
<!--      </div> -->
<!--     </div> -->
<!--    </div> -->
<!--   </div> -->
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button class="btn btn-success" ng-click=savePI(insuranceMasterBean,insformPI) type="submit">
      <i class="fa fa-save"></i>
      Save
     </button>
    </div>
   </div>
  </div>
 </form>
</div>