
<style>
.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 33%;
	position: absolute;
	top: 20%;
	left: 507px;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>
<div class="wrapper-md">
	<div class="panel-body float-left padding-0" style="    width: 100%;">
		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12 ">
				<fieldset>
					<legend style="font-size: 96%;font-weight: bold;text-align: center;">CONFIRMATION</legend>
					 <div style="text-align: center;font-size: 108%;">Do you want to continue with a different POD ?</div>
				</fieldset>
					
					<br>
			</div>
			</div>
	    <div class="row">
		  <div class="col-sm-12 col-md-12 col-lg-12">
			 <div class="form-actions m-b-none">
				<button class="btn btn-success" type="button"ng-click="yes()">
				 <i class="fa fa-check"></i>Yes</button>
				<button class="btn btn-danger" ng-click="cancel()">
				 <i class="fa fa-close"></i>Cancel</button>
			</div>
		</div>
	</div>
  </div>	
</div>