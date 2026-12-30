<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md" style="height: 200px;">
	<div class="panel-body padding-0">
		<legend>Freight Collection Approval</legend>
		<div class="row">

			<div class="col-sm-12 col-md-12 col-lg-12 ">
				<label class="col-md-5 control-label line-height-30 text-right">Approval
					Date<span style="color: red;"> *</span>
				</label>
				<div class="col-md-2">
					<div class="input-group input-append date" id="invoiceApprovedDate">
						<input type="text" class="form-control input-sm"
							name="approveDate" id="approvedDate"
							ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' disabled = "true" />
						<span class="input-group-addon add-on"> <span
							class="glyphicon glyphicon-calendar"></span>
						</span>
					</div>
				</div>
			</div>
		</div>



		<div class="row">
			<div class="col-sm-11 col-md-11 col-lg-11">
				<div class="form-actions m-b-none">
					<button class="btn btn-info" type="button" id="approveBtn" ng-disabled="mdaAccounting.isCheck"
						ng-click="confirmDialogAC()">OK</button>
					<button class="btn btn-danger" ng-click="cancel()">Cancel</button>
				</div>
			</div>
		</div>
	</div>
</div>