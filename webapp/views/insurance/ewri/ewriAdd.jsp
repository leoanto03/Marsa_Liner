<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		style="border: 0px solid Red">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<!--  <div class="panel-body"> -->
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<div class="row book-widget-row">
				<div class="col-md-4">
					<label class="col-md-4 control-label"></label>
					<div class="col-md-8">
						<div class="form-group" ng-init="ewInType='D'">
							<div class="radio radio-inline" style="padding-left: 0px;">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" ng_model="ewInType" value="D"
									name="typeOfCustGrp" checked="checked"> <i></i> Date
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" ng_model="ewInType" value="V"
									name="typeOfCustGrp" checked="checked"> <i></i> Voyage
								</label>
							</div>
						</div>
					</div>
				</div>
				<div class="col-md-2">
					<select class="form-control input-sm" data-ng-model="selectedYear"
						ng-options="y for y in yearsListDrop"></select>
				</div>
				<div class="col-md-3">
					<div class="form-group">
						<label class="col-sm-4 control-label text-right">Vessel</label>
						<div class="col-sm-6">
							<selectivity list="vesselList" property="vesselCode"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-md-3">
					<div class="form-group">
						<label class="col-md-5 control-label">Voyage</label>
						<div class="col-md-7">
							<selectivity list="voyageList" property="voyageCode"></selectivity>
						</div>
					</div>
				</div>
			</div>
		</div>
		<br>
		<div class="row">
			<div class="col-md-12">
				<div class="col-sm-12">
					<div class="panel-body">
						<form novalidate name="ewriform" method="POST"
							class="form-horizontal">
							<div class="row   book-widget-row">
								<div class="col-md-6">
									<div class="form-group">
										<label class="col-md-6 control-label">From Date</label>
										<div class="col-md-6">
											<ng-bs3-datepicker
												data-ng-model="ewriMasterBean.insuranceTypeHMBean.fromDate"
												id="fromDateHM" name="fromDateHM" form-name="ewriform"
												data-ng-change="checkDates(ewriMasterBean.insuranceTypeHMBean.toDate,ewriMasterBean.insuranceTypeHMBean.fromDate)"
												friendly-name="From Date" validation="required" />

										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label"><b>No. Of
												Days</b></label>
										<div class="col-md-6">
											<b>{{checkDates(ewriMasterBean.insuranceTypeHMBean.toDate,ewriMasterBean.insuranceTypeHMBean.fromDate)}}</b>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Broker</label>
										<div class="col-md-6">
											<select class="form-control input-sm"
												ng-model="ewriMasterBean.insuranceTypeHMBean.brokerCode"
												ng-options="broker.brokerCode as broker.brokerName for broker in brokerList"
												name="{{$index}}BrokerName" friendly-name="Broker"
												validation="required"></select>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Insurer</label>
										<div class="col-md-6">
											<select class="form-control input-sm"
												ng-model="ewriMasterBean.insuranceTypeHMBean.insurerCode"
												ng-options="insurer.insurerCode as insurer.insurerName for insurer in insurerList"
												name="{{$index}}InsurerName" friendly-name="Insurer"
												validation="required"></select>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Calc. Type</label>
										<div class="col-md-6">
											<div class="form-group"
												ng-init="ewriMasterBean.insuranceTypeHMBean.calcType='F'">
												<div class="radio radio-inline" style="padding-left: 0px;">
													<label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="ewriMasterBean.insuranceTypeHMBean.calcType"
														value="F" name="typeOfCustGrp"  >
														<i></i> Formulate
													</label>
												</div>
												<div class="radio radio-inline">
													<label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="ewriMasterBean.insuranceTypeHMBean.calcType"
														value="L" name="typeOfCustGrp" >
														<i></i> Lumpsum
													</label>
												</div>
											</div>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Hull Value</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}Value"
												ng-model="ewriMasterBean.insuranceTypeHMBean.value"
												data-ng-change="calculateHMPremiumValue(ewriMasterBean.insuranceTypeHMBean)"
												friendly-name="Value" validation="required"
												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label"> Increased Value
											<b>(IV)</b>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}IncreasedValue"
												ng-model="ewriMasterBean.insuranceTypeHMBean.increasedValue"
												friendly-name="Increased Value" validation="required"
												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
												data-ng-change="calculateHMPremiumValue(ewriMasterBean.insuranceTypeHMBean)" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label"> LOH Value </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}IncreasedValue"
												ng-model="ewriMasterBean.insuranceTypeHMBean.lohValue"
												friendly-name="Increased Value" validation="required"
												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
												data-ng-change="calculateHMPremiumValue(ewriMasterBean.insuranceTypeHMBean)" />
										</div>
									</div>

								</div>
								<!-- end !st Div -->
								<div class="col-md-6">
									<div class="form-group">
										<label class="col-md-6 control-label">To Date</label>
										<div class="col-md-6">
											<ng-bs3-datepicker
												data-ng-model="ewriMasterBean.insuranceTypeHMBean.toDate"
												id="toDateHM" name="toDateHM" form-name="ewriform"
												data-ng-change="checkDates(ewriMasterBean.insuranceTypeHMBean.toDate,ewriMasterBean.insuranceTypeHMBean.fromDate)"
												friendly-name="To Date" validation="required" />
										</div>
									</div>
									<!-- 									<div class="form-group"> -->
									<!-- 										<label class="col-md-6 control-label">Deductibles</label> -->
									<!-- 										<div class="col-md-6"> -->
									<!-- 											<input type="text" class="form-control input-sm text-right" -->
									<!-- 												name="{{$index}}Deductibles" -->
									<!-- 												ng-model="ewriMasterBean.insuranceTypeHMBean.deductibles" -->
									<!-- 												friendly-name="Deductibles" validation="required" -->
									<!-- 												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$" /> -->
									<!-- 										</div> -->
									<!-- 									</div> -->
									<!-- 									<div class="form-group"> -->
									<!-- 										<label class="col-md-6 control-label">MDAD</label> -->
									<!-- 										<div class="col-md-6"> -->
									<!-- 											<input type="text" class="form-control input-sm text-right" -->
									<!-- 												name="{{$index}}MDAD" -->
									<!-- 												ng-model="ewriMasterBean.insuranceTypeHMBean.mdad" -->
									<!-- 												friendly-name="MDAD" validation="required" -->
									<!-- 												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$" /> -->
									<!-- 										</div> -->
									<!-- 									</div> -->

									<div class="form-group">
										<label class="col-md-6 control-label"> Rate for Hull
											Value <b>(%)</b>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}RateForValue"
												ng-model="ewriMasterBean.insuranceTypeHMBean.rateValue"
												friendly-name="Rate For Value" validation="required"
												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
												data-ng-change="calculateHMPremiumValue(ewriMasterBean.insuranceTypeHMBean)" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label"> Rate for IV <b>(%)</b>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}RateForIncreasedValue"
												ng-model="ewriMasterBean.insuranceTypeHMBean.rateIncreasedValue"
												friendly-name="Rate For IV" validation="required"
												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
												data-ng-change="calculateHMPremiumValue(ewriMasterBean.insuranceTypeHMBean)" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label"> Rate for LOH <b>(%)</b>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}RateForWarRisk"
												ng-model="ewriMasterBean.insuranceTypeHMBean.rateWarRisk"
												friendly-name="Rate For War Risk" validation="required"
												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
												data-ng-change="calculateHMPremiumValue(ewriMasterBean.insuranceTypeHMBean)" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label"> NCB <b>(30
												%)</b>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}NCB"
												ng-model="ewriMasterBean.insuranceTypeHMBean.ncb"
												friendly-name="NCB"
												ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
												data-ng-change="calculateHMPremiumValue(ewriMasterBean.insuranceTypeHMBean)" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label"> Premium for
											Value</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}PremiumValue"
												ng-model="ewriMasterBean.insuranceTypeHMBean.premiumValue"
												friendly-name="Premium Value" validation="required" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Premium for IV </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}PremiumIncreasedValue"
												ng-model="ewriMasterBean.insuranceTypeHMBean.premiumIncreasedValue"
												friendly-name="Premium Increased Value"
												validation="required" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Premium for LOH</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}PremiumWarRisk"
												ng-model="ewriMasterBean.insuranceTypeHMBean.premiumWarRisk"
												friendly-name="Premium for War Risk" validation="required" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Total Premium</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm text-right"
												name="{{$index}}Total"
												ng-model="ewriMasterBean.insuranceTypeHMBean.total"
												friendly-name="Total Premium" validation="required" />
										</div>
									</div>
								</div>
							</div>
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success"
											ng-click="saveEwri(ewriMasterBean,ewriform)" type="submit">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-danger"
											ng-click="redirectToState('app.insurance.ewri.list')"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
		<br> <br>
		<!-- 		<div class="form-actions"> -->
		<!-- 			<div class="row"> -->
		<!-- 				<div class="col-md-12"> -->
		<!-- 					<button class="btn btn-danger" -->
		<!-- 						ng-click="redirectToState('app.insurance.master.list')" -->
		<!-- 						type="button"> -->
		<!-- 						<i class="fa fa-close"></i> Cancel -->
		<!-- 					</button> -->
		<!-- 				</div> -->
		<!-- 			</div> -->
		<!-- 		</div> -->
	</div>
</div>
<!-- <div class="row"> -->
<!-- 	<div class="col-sm-12 col-md-12 col-lg-12"> -->
<!-- 		<span class="padding-left-10"> <a -->
<!-- 			class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> -->
<!-- 				Algorithm </a> -->
<!-- 		</span> -->
<!-- 	</div> -->
<!-- </div> -->
