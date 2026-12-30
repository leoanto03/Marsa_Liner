
<style>
.ngdialog-overlay {
	
}

.ngdialog {
	z-index: 1000;
}

.selectivity-backdrop {
	z-index: 0;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 50%;
	position: absolute;
	top: 20%;
	right: 5%;
	left: 5%;
	margin: 0 auto;
}

.multiselect-container {
	overflow-y: scroll;
	max-height: 200px;
}
</style>

<div class="panel panel-default panel-default-form"
	style="border: 0px solid Red">
	<div class="panel-heading panel-heading-form font-bold">
			<center class="control-label" style="font-size: 16px;">Are you sure to Approve?</center>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" name="provisionalAccPopList" role="form"
			novalidate method="post">
			
			<div class="form-group">
             <label   class="control-label col-md-3 bold">Date
             </label>
             <div class="col-md-7">
              <ng-bs3-datepicker
												data-ng-model="monitoringFee.monDate"
												id="monDate" name="monDate"
												form-name="Form"
												friendly-name="Date" validation="required" />
             </div>
            </div>
			
			
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success" type="button"
							ng-click="approveMonFee()">
							<i class="fa fa-save"></i> Yes
						</button>

						<button class="btn btn-danger" ng-click="cancelPopup1()"
							type="button">
							<i class="fa fa-close"></i> No
						</button>
					</div>
				</div>
			</div>
		</form>
	</div>
</div>