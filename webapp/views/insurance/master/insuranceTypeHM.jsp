<div class="panel-body">
 <form novalidate name="insformHM" method="POST" class="form-horizontal">
  <div class="row   book-widget-row">
   <div class="col-md-6">
    <div class="form-group">
     <label class="col-md-6 control-label">From Date</label>
     <div class="col-md-6">
      <ng-bs3-datepicker data-ng-model="insuranceMasterBean.insuranceTypeHMBean.fromDate" id="fromDateHM" name="fromDateHM" form-name="insformHM"
       data-ng-change="checkDatesHM(insuranceMasterBean.insuranceTypeHMBean)" 
        friendly-name="From Date" validation="required"/>
      
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label"><b>No. Of Days</b></label>
     <div class="col-md-6">
       <b>{{checkDates(insuranceMasterBean.insuranceTypeHMBean.toDate,insuranceMasterBean.insuranceTypeHMBean.fromDate)}}</b>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Broker</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceMasterBean.insuranceTypeHMBean.brokerCode"
       ng-options="broker.brokerCode as broker.brokerName for broker in brokerList" name="{{$index}}BrokerName"
       friendly-name="Broker" validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Value</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}Value"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.value" 
       data-ng-change="calculateHMPremiumValue(insuranceMasterBean.insuranceTypeHMBean)" 
       friendly-name="Value"  validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
      />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Increased Value
      <b>(IV)</b>
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right"  name="{{$index}}IncreasedValue"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.increasedValue" friendly-name="Increased Value" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateHMPremiumValue(insuranceMasterBean.insuranceTypeHMBean)" />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Rate for Value
      <b>(%)</b>
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}RateForValue"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.rateValue" friendly-name="Rate For Value" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateHMPremiumValue(insuranceMasterBean.insuranceTypeHMBean)" />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Rate for IV
      <b>(%)</b>
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}RateForIncreasedValue"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.rateIncreasedValue" 
       friendly-name="Rate For IV" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateHMPremiumValue(insuranceMasterBean.insuranceTypeHMBean)" />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Rate for War Risk
      <b>(%)</b>
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}RateForWarRisk"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.rateWarRisk" friendly-name="Rate For War Risk" validation="required"
      ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateHMPremiumValue(insuranceMasterBean.insuranceTypeHMBean)" />
     </div>
    </div>
    <div class="form-group">
					<label class="col-md-6 control-label">Calculation Type</label>
					<div class="col-md-6">
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" name="yearBasedCalcHm"
								ng-model="yearBasedCalcHm" value="Y"
								ng-click="daysFuncHM(365,insuranceMasterBean.insuranceTypeHMBean)">
								<i></i> 365 Days
							</label>
						</div>
						<div class="radio  radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" ng-model="yearBasedCalcHm" value="N"
								name="yearBasedCalcHm"
								ng-click="daysFuncHM(366,insuranceMasterBean.insuranceTypeHMBean)">
								<i></i> 366 Days
							</label>
						</div>
					</div>
				</div>
   </div>
   <!-- end !st Div -->
   <div class="col-md-6">
    <div class="form-group">
     <label class="col-md-6 control-label">To Date</label>
     <div class="col-md-6">
      <ng-bs3-datepicker data-ng-model="insuranceMasterBean.insuranceTypeHMBean.toDate" id="toDateHM" name="toDateHM" form-name="insformHM"
       data-ng-change="checkDatesHM(insuranceMasterBean.insuranceTypeHMBean.toDate,insuranceMasterBean.insuranceTypeHMBean.fromDate)" 
        friendly-name="To Date" validation="required"/>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Insurer</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceMasterBean.insuranceTypeHMBean.insurerCode"
       ng-options="insurer.insurerCode as insurer.insurerName for insurer in insurerList" name="{{$index}}InsurerName" 
       friendly-name="Insurer" validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Deductibles</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}Deductibles"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.deductibles" friendly-name="Deductibles" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"/>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">MDAD</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}MDAD"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.mdad" friendly-name="MDAD" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$" />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label"> Premium for Value</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}PremiumValue"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.premiumValue"  friendly-name="Premium Value" validation="required" readonly />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Premium for IV </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}PremiumIncreasedValue"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.premiumIncreasedValue" 
       friendly-name="Premium Increased Value" validation="required" readonly />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Premium for War Risk</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}PremiumWarRisk"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.premiumWarRisk"
       friendly-name="Premium for War Risk"  validation="required" readonly />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Total Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="{{$index}}Total"
       ng-model="insuranceMasterBean.insuranceTypeHMBean.total" friendly-name="Total Premium" 
       validation="required" readonly />
     </div>
    </div>
   </div>
  </div>
<!-- 		<div class="row   book-widget-row"> -->
<!-- 			<div class="col-md-6"> -->
<!-- 				<div class="form-group"> -->
<!-- 					<label class="col-md-6 control-label">Vessel Sold Date</label> -->
<!-- 					<div class="col-md-6"> -->
<!-- 						<ng-bs3-datepicker -->
<!-- 							data-ng-model="insuranceMasterBean.insuranceTypeHMBean.vesselSolddate" /> -->
<!-- 					</div> -->
<!-- 				</div> -->
<!-- 			</div> -->
<!-- 		</div> -->

		<div class="col-md-12">
			<span style="font-size: 14px; padding: 0; ">*Calculation</span><br> <span style="font-size: 14px; padding: 0; color: red;">*Premium Value = Value * (Rate For Value/100)</span> <br> <span style="font-size: 14px; padding: 0; color: red;">*Premium for IV = Increased Value * (Rate Of Increased Value/100)</span> <br>
			<br> <span style="font-size: 14px; padding: 0; color: red;">*Premium for War Risk = (Value + Increased Value) * (Rate Of War Risk/100)</span> <br>
		</div>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success"
						ng-click=saveHM(insuranceMasterBean,insformHM) type="submit">
						<i class="fa fa-save"></i> Save
					</button>
				</div>
			</div>
		</div>
	</form>
</div>