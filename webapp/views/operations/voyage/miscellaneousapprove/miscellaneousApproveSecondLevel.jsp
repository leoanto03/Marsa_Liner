<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 70% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST" name="ProformaDtlBeanForm"
			novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label">Vessel</span>
							</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.vesselCode"
									id="vesselCode" name="vesselCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="vesselCode"
									validation="required"
									ng-disabled="miscellaneousApprove.vesselCode != '' ">
			            		</textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">Voyage</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.voyageCode"
									id="voyageCode" name="voyageCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Voyage"
									validation="required"
									ng-disabled="miscellaneousApprove.voyageCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Port Code</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.portCode" id="portCode"
									name="portCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Port Rotation"
									validation="required"
									ng-disabled="miscellaneousApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Expense Type</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.expenseCode"
									id="expenseCode" name="expenseCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Expense Type"
									validation="required"
									ng-disabled="miscellaneousApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Currency</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.currencyCode"
									id="currencyCode" name="currencyCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Currency"
									validation="required"
									ng-disabled="miscellaneousApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Exchange Rate</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.exchangeRate"
									id="exchangeRate" name="exchangeRate"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Exchange Rate"
									validation="required"
									ng-disabled="miscellaneousApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Expense Amount
								(Local)</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.tcAmount" id="tcAmount"
									name="tcAmount"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Expense TcAmount"
									validation="required"
									ng-disabled="miscellaneousApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Expense Amount
								(USD)</label>
							<div class="col-md-7">
								<textarea ng-model="miscellaneousApprove.bcAmount" id="bcAmount"
									name="bcAmount"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Expense Amount"
									validation="required"
									ng-disabled="miscellaneousApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Remarks (Second
								Level)<span style="color: red;">*</span>
							</label>
							<div class="col-md-7">
								<textarea data-ng-model="miscellaneousApprove.review"
									id="review" name="review"
									class="form-control custom-scroll width_100 textareath"
									rows="4" maxlength="800" friendly-name="Review">
			            </textarea>
							</div>
						</div>

						<!-- <div class="form-group">
							<label class="control-label col-md-4">Comments (Second
								Level)<span style="color: red;">*</span>
							</label>
							<div class="col-md-7">
								<textarea data-ng-model="miscellaneousApprove.command"
									id="command" name="command"
									class="form-control custom-scroll width_100 textareath"
									rows="4" maxlength="800" friendly-name="Commands">
			            </textarea>
							</div>
						</div> -->

					</fieldset>
				</div>

			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button type="button" class="btn btn-success btn-m"
							ng-click="approveSecondLevel(miscellaneousApprove)"
							style="background-color: blue; border-color: blue;">
							<i class="fa fa-save"></i>Second Level Approve
						</button>

						<button type="button" class="btn btn-danger btn-m"
							ng-click="rejectSecondLevel(miscellaneousApprove)"
							style="background-color: grey; border-color: blue;">
							<i class="fa fa-save"></i>Second Level Reject
						</button>

						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancelDialog()">
							<i class="fa fa-close"></i>Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

