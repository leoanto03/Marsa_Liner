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
		<%-- <%@include file="/views/templates/panel-header-form.jsp"%> --%>
		
		<div class="panel-heading font-bold" style="font-weight: bolder;">
					Regional Rate Request CONSOL Shipment</div>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="ratequotationForm" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						

					</fieldset>
					<fieldset> <span> Please confirm THC Charges should removed from Local Destination Charges...
						</span>
					</fieldset>
				</div>
				 
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success"
							ng-click=confirmConsol(rrrNo,saveFlag)
							type="button">
							<i class="fa fa-check  text"></i> Confirm
						</button>

						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="CancelConsol()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

