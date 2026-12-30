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
					Regional Rate Request</div>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="ratequotationForm" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						

					</fieldset>
					<fieldset><span> </span>
						<!-- <span style="color: blue;font-weight: bold;">{{customerName}}</span> -->
						<span style="color: blue;font-weight: bold;"> 
						  Rate is already available for same port pair.. </span>
						<!-- <span style="color: blue;font-weight: bold;">{{rrrNo}}</span>  -->
						<span style="color: blue;font-weight: bold;">  
						But Replacement RRR will allow for same Validity. Do you want to Continue?
						
						
						</span>
					</fieldset>
				</div>
				 
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success"
							ng-click="NovalidYes()"
							type="button">
							<i class="fa fa-check  text"></i> Yes
						</button>

						 <button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="NovalidNo()">
							<i class="fa fa-close"></i> No
						</button> 
					</div>
				</div>
			</div>
		</form>

	</div>
</div>
