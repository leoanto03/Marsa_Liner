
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
			<center class="control-label" style="font-size: 16px;">Are you sure to Reject?</center>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" name="provisionalAllocReject" role="form"
			novalidate method="post">
			<div class="row">
				<div class="col-sm-12 col-md-12">
					<div class="form-group">
						<label class="col-md-4 control-label">CC</label>
						<div class="col-md-6">
							<textarea class="input-sm form-control" rows="2" style="resize:none;" data-ng-model="reject.cc"></textarea>
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-4 control-label">Remarks <span style="color:red;">*</span></label>
						<div class="col-md-6">
							<textarea class="input-sm form-control" rows="4" style="resize:none;" data-ng-model="reject.remarks"></textarea>
						</div>
					</div>
				</div>
			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success" type="button"
							ng-click="updatePopup()">
							<i class="fa fa-save"></i> Yes
						</button>

						<button class="btn btn-danger" ng-click="cancelPopup()"
							type="button">
							<i class="fa fa-close"></i> No
						</button>
					</div>
				</div>
			</div>
		</form>
	</div>
</div>