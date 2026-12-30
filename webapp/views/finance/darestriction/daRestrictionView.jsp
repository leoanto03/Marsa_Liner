<style>
table.dataTable thead .sorting:after {
	content: "";
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
	{
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a>Control Screen</a></li>
				<li><a>Vendor Port Mapping</a></li>
				<li><a>View</a></li>
			</ol>
		</div>
		<div class="panel panel-default">
			<div class="panel-body">
				<form class="form-horizontal" name="portMapAddForm" role="form"
					novalidate>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> Vendor Name </label>
									<div class="col-md-3">
										<label class="form-label-control"
											ng-bind="vendorPortMap.vendorName"></label>
									</div>
									<label class="col-md-3 control-label"> Charges </label>
									<div class="col-md-3">
										<label class="form-label-control"
											ng-bind="vendorPortMap.mulPort"></label>
										</ui-select>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-danger" ng-click="cancel()" type="button">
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