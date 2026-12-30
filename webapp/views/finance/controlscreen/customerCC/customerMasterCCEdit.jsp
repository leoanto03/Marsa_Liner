<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<tabset justified="true" class="tab-container"> <tab
		heading="{{tabs[0].title}}">
	<div class="panel-body">
		<form class="form-horizontal" method="POST" name="CustomerMasterForm"
			novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-6">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label"> Customer Name
							</label>
							<div class="col-md-5">
								<label class="col-md-12 control-label">{{CustomerMasterData.customerName}}
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="control-label col-md-4"> Address
							</label>
							<div class="col-md-5">
								<label class="col-md-12 control-label">{{CustomerMasterData.address}}
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Country Name
							</label>
							<div class="col-md-5">
								<selectivity list="countryList"
									data-ng-model="CustomerMasterData.countryName"
									property="CustomerMasterData.countryName" id="countryName"
									object="countryName" name="countryName" validation="required"
									friendly-name="Country Name" form-name="CustomerMasterForm"
									disabled="true"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Currency
							</label>
							<div class="col-md-5">
								<selectivity list="currencyList"
									ng-model="CustomerMasterData.currency"
									property="CustomerMasterData.currency" id="currency"
									object="currency" name="currency" validation="required"
									friendly-name="Currency Name" form-name="CustomerMasterForm"
									disabled="true"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Payment Center
							</label>
							<div class="col-md-5">
								<selectivity list="paymentCenterList"
									ng-model="CustomerMasterData.paymentCenter"
									property="CustomerMasterData.paymentCenter" id="paymentCenter"
									object="paymentCenter" name="paymentCenter"
									friendly-name="Payment Center" 
									form-name="CustomerMasterForm" disabled="true"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Active</label>
							<div class="col-md-5">
								<div class="checkbox">
									<label class="i-checks"> <input type="checkbox"
										class="checkbox style-0" ng-disabled="true" name="active"
										ng-model="CustomerMasterData.active" ng-true-value="'Y'"
										ng-false-value="'N'"> <i></i>
									</label>
								</div>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-12 col-lg-6">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label"> Customer ShortName
							</label>
							<div class="col-md-5">
								<label class="col-md-12 control-label">{{CustomerMasterData.customerShortName}}
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Tel Office No </label>
							<div class="col-md-5">
								<label class="col-md-12 control-label">{{CustomerMasterData.telOfficeNum}}
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Telex No </label>
							<div class="col-md-5">
								<label class="col-md-12 control-label">{{CustomerMasterData.telexNum}}
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Exchange Rate </label>
							<div class="col-md-5">
								<label class="col-md-12 control-label">{{CustomerMasterData.exchangeRate}}
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Cr-Limit(USD)</label>
							<div class="col-md-5">
								<label class="col-md-12 control-label">{{CustomerMasterData.crLimit.telexNum}}
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Type Of Customer <span style="color: red;"></span></label>
							<div class="col-md-7">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.typeOfCustGrp" value="C"
										name="typeOfCustGrp" checked="checked"> <i></i> Credit
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.typeOfCustGrp" value="P"
										name="typeOfCustGrp" checked="checked"> <i></i> Prior
										Loading
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.typeOfCustGrp" value="D"
										name="typeOfCustGrp" checked="checked"> <i></i>
										Deposit Check
									</label>
								</div>
							</div>
						</div>
						<div class="form-group"
							ng-if="CustomerMasterData.typeOfCustGrp=='C'">
							<div class="col-md-6">
								<label class="col-md-7 control-label"> Credit Amount <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="text-right form-control input-sm"
										ng-disabled="disabled" placeholder="0.00" name="Credit Amount"
										ng-model="CustomerMasterData.creditLimitAmt">
								</div>
							</div>
							<div class="col-md-6">
								<label class="col-md-7 control-label"> Credit Days <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="text-right form-control input-sm"
										ng-disabled="disabled" placeholder="0.00" name="Credit Days"
										ng-model="CustomerMasterData.creditLimitDays">
								</div>
							</div>
						</div>
						<div class="form-group"
							ng-if="CustomerMasterData.typeOfCustGrp=='D'">
							<label class="col-md-4 control-label"> Deposit Amount <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									placeholder="0.00" name="Deposit Amount"
									ng-model="CustomerMasterData.depositAmt"
									message-id="depositAmt" id="depositAmt" validator="required"
									ng-disabled="disabled" valid-method="submit">
							</div>
						</div>
					</fieldset>
				</div>
			</div>
			
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-success"
							ng-click=saveData(CustomerMasterForm,CustomerMasterData,displayedCollection)
							type="button">
							<i class="fa fa-save"></i> Update
						</button>
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</form>
	</div>
	</tab>
	</tabset>
</div>

