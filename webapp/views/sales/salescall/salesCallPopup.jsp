<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 100px;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 40px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form">
		<div class="panel-heading font-bold" style="font-weight: bolder;margin-bottom: -6%;text-align: center;">CONFIRMATION</div>
	</div>
	
	<div class="panel-body">
		<form class="form-horizontal" method="POST" name="salescallForm" novalidate>
		   <div class="form-actions" style="margin-top: 4%;">
		   <div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					
					<fieldset><span>Call Date is empty. Do you still want to proceed?</span>
						
					</fieldset>
				</div>
				 
			</div>
			</div>
			
		   
		   <div class="form-actions" style="margin-top: 1%;">
		    <div class="row">
					<div class="col-md-12">

						<button class="btn btn-success" ng-click="Yes()"
						   type="button"><i class="fa fa-check  text"></i> Yes
						</button>

						<button class="btn btn-danger" type="reset" class="btn btn-success" 
						  ng-click="Noo()"> <i class="fa fa-close"></i> No
						</button>
						
					</div>
				</div>
			</div>
			
		</form>

	</div>
</div>
